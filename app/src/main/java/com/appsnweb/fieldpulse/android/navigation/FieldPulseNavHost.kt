package com.appsnweb.fieldpulse.android.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.appsnweb.fieldpulse.android.core.navigation.LoginRoute
import com.appsnweb.fieldpulse.android.core.navigation.RegisterRoute
import com.appsnweb.fieldpulse.android.core.navigation.TaskListRoute
import com.appsnweb.fieldpulse.android.feature.auth.presentation.LoginScreen
import com.appsnweb.fieldpulse.android.feature.auth.presentation.RegisterScreen

@Composable
fun FieldPulseNavHost(
    navController: NavHostController = rememberNavController()
) {
    NavHost(
        navController = navController,
        startDestination = LoginRoute
    ) {
        composable<LoginRoute> {
            LoginScreen(
                onNavigateToRegister = {
                    navController.navigate(RegisterRoute)
                },
                onLoginSuccess = {
                    navController.navigate(TaskListRoute) {
                        popUpTo(LoginRoute) { inclusive = true }
                    }
                }
            )
        }

        composable<RegisterRoute> {
            RegisterScreen(
                onNavigateToLogin = {
                    navController.popBackStack()
                },
                onRegisterSuccess = {
                    navController.navigate(TaskListRoute) {
                        popUpTo(LoginRoute) { inclusive = true }
                    }
                }
            )
        }

        composable<TaskListRoute> {
            // Placeholder until feature:tasks is ready
        }
    }
}