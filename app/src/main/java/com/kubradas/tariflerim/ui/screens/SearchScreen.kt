package com.kubradas.tariflerim.ui.screens



import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.kubradas.tariflerim.data.RecipeEntity
import com.kubradas.tariflerim.data.RecipeRepository

@Composable
fun SearchScreen(
    repo: RecipeRepository,
    onBack: () -> Unit
) {
    val query = remember { mutableStateOf("") }
    val results = remember { mutableStateOf<List<RecipeEntity>>(emptyList()) }

    LaunchedEffect(query.value) {
        results.value = if (query.value.isBlank()) emptyList() else repo.search(query.value.trim())
    }

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text(
            text = "Ara",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold
        )

        OutlinedTextField(
            value = query.value,
            onValueChange = { query.value = it },
            modifier = Modifier.padding(top = 12.dp).fillMaxSize(fraction = 0.2f),
            placeholder = { Text("Tarif ara") }
        )

        if (query.value.isNotBlank() && results.value.isEmpty()) {
            Text(
                text = "Aradığınız tarife ait sonuç bulunamadı.",
                modifier = Modifier.padding(top = 16.dp),
                style = MaterialTheme.typography.bodyLarge
            )
        } else if (results.value.isNotEmpty()) {
            Text(
                text = "Bulunan sonuç: ${results.value.size}",
                modifier = Modifier.padding(top = 16.dp),
                style = MaterialTheme.typography.bodyLarge
            )
            // İstersen aşağıda tarif başlıklarını listeleyebilirsin.
        }
    }
}
