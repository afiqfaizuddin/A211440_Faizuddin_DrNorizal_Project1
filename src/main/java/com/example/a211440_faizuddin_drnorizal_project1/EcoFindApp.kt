package com.example.a211440_faizuddin_drnorizal_project1

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.a211440_faizuddin_drnorizal_project1.EcoFindScreen

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EcoFindApp(
    ecoFindViewModel: EcoFindViewModel = viewModel()
) {

    val navController = rememberNavController()

    val userData = ecoFindViewModel.userData

    val navBackStackEntry by
    navController.currentBackStackEntryAsState()

    val currentRoute = navBackStackEntry?.destination?.route

    fun navigateToTab(route: String) {
        navController.navigate(route) {
            popUpTo(navController.graph.findStartDestination().id) {
                saveState = true
            }
            launchSingleTop = true
            restoreState = true
        }
    }

    fun navigateToPage(route: String) {
        navController.navigate(route) {
            launchSingleTop = true
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Row(
                    modifier = Modifier
                        .fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {

                    Image(
                        painter = painterResource(id = R.drawable.eco_leaf),
                        contentDescription = "EcoFind leaf logo",
                        modifier = Modifier.size(58.dp),
                        contentScale = ContentScale.Fit
                    )


                    Column(
                        modifier = Modifier
                            .weight(1f)
                            .padding(start = 10.dp)
                    ) {
                        Text(
                            "EcoFind",
                            fontSize = 29.sp,
                            fontWeight = FontWeight.Bold,
                            fontFamily = MaterialTheme.typography.titleLarge.fontFamily,
                            color = MaterialTheme.colorScheme.primary
                        )
                        Text(
                            "Find. Recycle. Sustain.",
                            fontSize = 15.sp,
                            fontWeight = FontWeight.SemiBold,
                            fontFamily = MaterialTheme.typography.titleSmall.fontFamily,
                            color = MaterialTheme.colorScheme.primary
                        )
                    }
                } },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.inversePrimary
                )
            )
        },
        bottomBar = {

            NavigationBar {

                NavigationBarItem(
                    selected = currentRoute == Screen.HOME,
                    onClick = {
                        navController.popBackStack(Screen.HOME, inclusive = false)
                    },
                    icon = { Text("🏠") },
                    label = { Text("Home") }
                )


                NavigationBarItem(
                    selected = currentRoute == Screen.VALUE,
                    onClick = {
                        navController.navigate(Screen.VALUE) {
                            popUpTo(
                                navController.graph.findStartDestination().id
                            ) {
                                saveState = true
                            }
                            launchSingleTop = true
                            restoreState = true
                        }
                    },
                    icon = { Text("♻️") },
                    label = { Text("Recycle") }
                )


                NavigationBarItem(
                    selected = currentRoute == Screen.PROFILE,
                    onClick = {
                        navController.navigate(Screen.PROFILE) {
                            popUpTo(
                                navController.graph.findStartDestination().id
                            ) {
                                saveState = true
                            }
                            launchSingleTop = true
                            restoreState = true
                        }
                    },
                    icon = { Text("👤") },
                    label = { Text("Profile") }
                )
            }
        }

    ) { innerPadding ->

        NavHost(
            navController = navController,
            startDestination = Screen.HOME,
            modifier = Modifier.padding(innerPadding)
        ) {

            composable(Screen.HOME) {
                EcoFindScreen(
                    userData = userData,
                    onFindCentres = { navigateToPage(Screen.CENTRES) },
                    onGuide = { navigateToTab(Screen.GUIDE) },
                    onRecyclingValue = { navigateToPage(Screen.VALUE) },
                    onReportIssue = { navigateToPage(Screen.REPORT) }
                )
            }

            composable(Screen.CENTRES) {
                FindCentresScreen(userData = userData, viewModel = ecoFindViewModel)
            }

            composable(Screen.VALUE) {
                RecyclingValueScreen(viewModel = ecoFindViewModel)
            }

            composable(Screen.REPORT) {
                ReportIssueScreen(viewModel = ecoFindViewModel)
            }

            composable(Screen.GUIDE) {
                RecyclingGuideScreen()
            }

            composable(Screen.PROFILE) {
                ProfileScreen(userData = userData, viewModel = ecoFindViewModel)
            }
        }
    }
}
