package com.example.shoppinglist.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.shoppinglist.ui.detail.ShoppingListDetailScreen
import com.example.shoppinglist.ui.lists.ShoppingListsScreen

object Routes {
    const val SHOPPING_LISTS = "shopping_lists"
    const val SHOPPING_LIST_DETAIL = "shopping_list_detail/{listId}/{listName}"

    fun shoppingListDetail(listId: Long, listName: String) = "shopping_list_detail/$listId/$listName"
}

@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = Routes.SHOPPING_LISTS) {
        composable(Routes.SHOPPING_LISTS) {
            ShoppingListsScreen(
                onNavigateToDetail = { id, name ->
                    navController.navigate(Routes.shoppingListDetail(id, name))
                }
            )
        }
        composable(
            route = Routes.SHOPPING_LIST_DETAIL,
            arguments = listOf(
                navArgument("listId") { type = NavType.LongType },
                navArgument("listName") { type = NavType.StringType }
            )
        ) {
            ShoppingListDetailScreen(
                onNavigateBack = { navController.popBackStack() }
            )
        }
    }
}
