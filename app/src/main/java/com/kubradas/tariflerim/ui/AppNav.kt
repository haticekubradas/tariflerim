package com.kubradas.tariflerim.ui

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalContext
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import androidx.room.Room
import com.kubradas.tariflerim.data.AppDatabase
import com.kubradas.tariflerim.data.Category
import com.kubradas.tariflerim.data.RecipeRepository
import com.kubradas.tariflerim.ui.screens.AddRecipeScreen
import com.kubradas.tariflerim.ui.screens.CategoryScreen
import com.kubradas.tariflerim.ui.screens.HomeScreen
import com.kubradas.tariflerim.ui.screens.RecipeDetailScreen
import com.kubradas.tariflerim.ui.screens.SearchScreen

object Routes {
    const val HOME = "home"
    const val CATEGORY = "category/{categoryName}"
    const val ADD = "add/{categoryName}"
    const val SEARCH = "search"
    const val DETAIL = "detail/{recipeId}"
}

@Composable
fun AppNav() {
    val nav = rememberNavController()

    val context = LocalContext.current
    val db = remember {
        Room.databaseBuilder(
            context.applicationContext,
            AppDatabase::class.java,
            "tariflerim.db"
        ).build()
    }
    val repo = remember { RecipeRepository(db.recipeDao()) }

    NavHost(navController = nav, startDestination = Routes.HOME) {

        composable(Routes.HOME) {
            HomeScreen(
                onCategoryClick = { cat ->
                    nav.navigate("category/${cat.name}")
                },
                onSearchClick = { nav.navigate(Routes.SEARCH) }
            )
        }

        composable(
            route = Routes.CATEGORY,
            arguments = listOf(navArgument("categoryName") { type = NavType.StringType })
        ) { backStack ->
            val categoryName = backStack.arguments?.getString("categoryName")!!
            val cat = Category.fromName(categoryName)

            CategoryScreen(
                category = cat,
                repo = repo,
                onAddClick = { nav.navigate("add/${cat.name}") },
                onRecipeClick = { id -> nav.navigate("detail/$id") },
                onBack = { nav.popBackStack() }
            )
        }

        composable(
            route = Routes.ADD,
            arguments = listOf(navArgument("categoryName") { type = NavType.StringType })
        ) { backStack ->
            val categoryName = backStack.arguments?.getString("categoryName")!!
            val cat = Category.fromName(categoryName)

            AddRecipeScreen(
                category = cat,
                repo = repo,
                onSaved = { nav.popBackStack() },
                onBack = { nav.popBackStack() }
            )
        }

        composable(Routes.SEARCH) {
            SearchScreen(
                repo = repo,
                onBack = { nav.popBackStack() }
            )
        }

        composable(
            route = Routes.DETAIL,
            arguments = listOf(navArgument("recipeId") { type = NavType.LongType })
        ) { backStack ->
            val recipeId = backStack.arguments?.getLong("recipeId")!!

            RecipeDetailScreen(
                recipeId = recipeId,
                repo = repo,
                onBack = { nav.popBackStack() },
                onDeleted = { nav.popBackStack() }
            )
        }
    }
}