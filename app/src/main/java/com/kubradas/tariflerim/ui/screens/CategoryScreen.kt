package com.kubradas.tariflerim.ui.screens



import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.kubradas.tariflerim.data.Category
import com.kubradas.tariflerim.data.RecipeEntity
import com.kubradas.tariflerim.data.RecipeRepository
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.ElevatedCard

@Composable
fun CategoryScreen(
    category: Category,
    repo: RecipeRepository,
    onAddClick: () -> Unit,
    onRecipeClick: (Long) -> Unit,
    onBack: () -> Unit
) {
    val recipesState = remember { mutableStateOf<List<RecipeEntity>>(emptyList()) }

    LaunchedEffect(category) {
        recipesState.value = repo.byCategory(category)
    }

    Box(modifier = Modifier.fillMaxSize()) {

        Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
            Text(
                text = category.title,
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold
            )

            if (recipesState.value.isEmpty()) {
                Text(
                    text = "Bu kategoriye ait tarif bulunamadı.",
                    modifier = Modifier.padding(top = 16.dp),
                    style = MaterialTheme.typography.bodyLarge
                )
            } else {
                LazyColumn(
                    modifier = Modifier.padding(top = 16.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    items(recipesState.value, key = { it.id }) { r ->
                        ElevatedCard(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable { onRecipeClick(r.id) }
                        ) {
                            Column(Modifier.padding(14.dp)) {
                                Text(r.title, fontWeight = FontWeight.Bold)
                                val timeText = buildString {
                                    if (r.prepMinutes != null) append("Hazırlama: ${r.prepMinutes} dk  ")
                                    if (r.cookMinutes != null) append("Pişirme: ${r.cookMinutes} dk")
                                }.trim()
                                if (timeText.isNotEmpty()) {
                                    Text(timeText, style = MaterialTheme.typography.bodySmall)
                                }
                            }
                        }
                    }
                }
            }
        }

        FloatingActionButton(
            onClick = onAddClick,
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(16.dp)
        ) {
            Icon(Icons.Filled.Add, contentDescription = "Yeni Tarif Ekle")
        }
    }
}