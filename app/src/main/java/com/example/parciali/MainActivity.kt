package com.example.parciali

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.parciali.ui.UserDetailScreen
import com.example.parciali.ui.UserListScreen
import com.example.parciali.ui.UserViewModel


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Surface {
                    val nav = rememberNavController()
                    val vm: UserViewModel = viewModel()

                    NavHost(navController = nav, startDestination = "list") {
                        composable("list") {
                            UserListScreen(
                                state = vm.uiState,
                                users = vm.filteredUsers,
                                filters = vm.filters,
                                onQueryChange = vm::updateQuery,
                                onFieldChange = vm::updateField,
                                onUserClick = { user -> nav.navigate("detail/${user.id}") },
                                onRetry = { vm.loadUsers() }
                            )
                        }

                        composable(
                            route = "detail/{userId}",
                            arguments = listOf(navArgument("userId") { type = NavType.IntType })
                        ) { backStackEntry ->
                            val userId = backStackEntry.arguments?.getInt("userId") ?: -1
                            val user = vm.findById(userId)
                            UserDetailScreen(user = user, onBack = { nav.popBackStack() })
                        }
                    }
                }
            }
        }
    }
}