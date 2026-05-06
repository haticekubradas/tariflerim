package com.kubradas.tariflerim.ui.screens


import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.kubradas.tariflerim.data.Category
import com.kubradas.tariflerim.data.RecipeEntity
import com.kubradas.tariflerim.data.RecipeRepository
import kotlinx.coroutines.launch

@Composable
fun AddRecipeScreen(
    category: Category,
    repo: RecipeRepository,
    onSaved: () -> Unit,
    onBack: () -> Unit
) {
    val scope = rememberCoroutineScope()

    val title = remember { mutableStateOf("") }
    val ingredients = remember { mutableStateOf("") }
    val instructions = remember { mutableStateOf("") }
    val prep = remember { mutableStateOf("") }
    val cook = remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(rememberScrollState())
    ) {
        Text(
            text = "Yeni Tarif Ekle",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold
        )

        Spacer(Modifier.height(12.dp))

        Text("Tarif Adı:")
        OutlinedTextField(
            value = title.value,
            onValueChange = { title.value = it },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(Modifier.height(12.dp))

        Text("Malzemeler:")
        OutlinedTextField(
            value = ingredients.value,
            onValueChange = { ingredients.value = it },
            modifier = Modifier.fillMaxWidth().height(140.dp)
        )

        Spacer(Modifier.height(12.dp))

        Text("Hazırlanış:")
        OutlinedTextField(
            value = instructions.value,
            onValueChange = { instructions.value = it },
            modifier = Modifier.fillMaxWidth().height(160.dp)
        )

        Spacer(Modifier.height(12.dp))

        Text("Hazırlama: (dk)")
        OutlinedTextField(
            value = prep.value,
            onValueChange = { prep.value = it },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(Modifier.height(12.dp))

        Text("Pişirme: (dk)")
        OutlinedTextField(
            value = cook.value,
            onValueChange = { cook.value = it },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(Modifier.height(18.dp))

        Button(
            onClick = {
                scope.launch {
                    repo.add(
                        RecipeEntity(
                            categoryName = category.name,
                            title = title.value.trim(),
                            ingredients = ingredients.value.trim(),
                            instructions = instructions.value.trim(),
                            prepMinutes = prep.value.toIntOrNull(),
                            cookMinutes = cook.value.toIntOrNull()
                        )
                    )
                    onSaved()
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Kaydet")
        }
    }
}