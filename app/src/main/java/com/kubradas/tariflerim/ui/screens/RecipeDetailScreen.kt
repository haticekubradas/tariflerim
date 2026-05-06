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
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.kubradas.tariflerim.data.RecipeEntity
import com.kubradas.tariflerim.data.RecipeRepository
import kotlinx.coroutines.launch

@Composable
fun RecipeDetailScreen(
    recipeId: Long,
    repo: RecipeRepository,
    onBack: () -> Unit,
    onDeleted: () -> Unit
) {
    val scope = rememberCoroutineScope()

    val loaded = remember { mutableStateOf<RecipeEntity?>(null) }
    val title = remember { mutableStateOf("") }
    val ingredients = remember { mutableStateOf("") }
    val instructions = remember { mutableStateOf("") }
    val prep = remember { mutableStateOf("") }
    val cook = remember { mutableStateOf("") }

    LaunchedEffect(recipeId) {
        val r = repo.get(recipeId)
        loaded.value = r
        if (r != null) {
            title.value = r.title
            ingredients.value = r.ingredients
            instructions.value = r.instructions
            prep.value = r.prepMinutes?.toString().orEmpty()
            cook.value = r.cookMinutes?.toString().orEmpty()
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(rememberScrollState())
    ) {
        Text(
            text = "Tarif Detayı",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold
        )

        if (loaded.value == null) {
            Text("Tarif bulunamadı.", modifier = Modifier.padding(top = 16.dp))
            Spacer(Modifier.height(12.dp))
            Button(onClick = onBack) { Text("Geri") }
            return
        }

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

        Text("Hazırlama (dk):")
        OutlinedTextField(
            value = prep.value,
            onValueChange = { prep.value = it },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(Modifier.height(12.dp))

        Text("Pişirme (dk):")
        OutlinedTextField(
            value = cook.value,
            onValueChange = { cook.value = it },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(Modifier.height(18.dp))

        Button(
            onClick = {
                val current = loaded.value ?: return@Button
                scope.launch {
                    repo.update(
                        current.copy(
                            title = title.value.trim(),
                            ingredients = ingredients.value.trim(),
                            instructions = instructions.value.trim(),
                            prepMinutes = prep.value.toIntOrNull(),
                            cookMinutes = cook.value.toIntOrNull()
                        )
                    )
                    onBack()
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Kaydet (Güncelle)")
        }

        TextButton(
            onClick = {
                val current = loaded.value ?: return@TextButton
                scope.launch {
                    repo.delete(current)
                    onDeleted()
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Tarifi Sil")
        }
    }
}