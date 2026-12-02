package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.MenuBook
import androidx.compose.material.icons.rounded.Science
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.model.AppLanguage
import com.example.model.BiText
import com.example.ui.components.FloatingXpOverlay
import com.example.ui.components.TopStatsBar
import com.example.ui.screens.HomeHubScreen
import com.example.ui.screens.Module1Screen
import com.example.ui.screens.Module2Screen
import com.example.ui.screens.Module3Screen
import com.example.ui.screens.QuickQuizScreen
import com.example.ui.screens.RevisionScreen
import com.example.ui.theme.ScienceQuestTheme
import com.example.viewmodel.ScienceViewModel

private object Routes {
    const val HUB = "hub"
    const val QUICK_QUIZ = "quick_quiz"
    const val REVISION = "revision"
    const val MODULE_1 = "module_1"
    const val MODULE_2 = "module_2"
    const val MODULE_3 = "module_3"
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val viewModel: ScienceViewModel = viewModel()
            val progress by viewModel.progress.collectAsStateWithLifecycle()
            val xpPopup by viewModel.xpPopup.collectAsStateWithLifecycle()
            val lang = progress.language
            val navController = rememberNavController()
            val navBackStackEntry by navController.currentBackStackEntryAsState()
            val currentRoute = navBackStackEntry?.destination?.route ?: Routes.HUB

            ScienceQuestTheme(isSinhala = lang == AppLanguage.SI) {
                Box(modifier = Modifier.fillMaxSize()) {
                    Scaffold(
                        modifier = Modifier.fillMaxSize(),
                        contentWindowInsets = WindowInsets.safeDrawing,
                        topBar = {
                            TopStatsBar(
                                progress = progress,
                                onEditName = { viewModel.updateStudentName(it) },
                                onToggleLanguage = { viewModel.toggleLanguage() },
                                onToggleSound = { viewModel.toggleSound() },
                                onResetProgress = { viewModel.resetProgress() },
                                modifier = Modifier.statusBarsPadding()
                            )
                        },
                        bottomBar = {
                            val showBottomNav = currentRoute in listOf(Routes.HUB, Routes.QUICK_QUIZ, Routes.REVISION)
                            if (showBottomNav) {
                                NavigationBar {
                                    NavigationBarItem(
                                        selected = currentRoute == Routes.HUB,
                                        onClick = {
                                            navController.navigate(Routes.HUB) {
                                                popUpTo(Routes.HUB) { inclusive = true }
                                                launchSingleTop = true
                                            }
                                        },
                                        icon = { Icon(Icons.Rounded.Science, contentDescription = "Modules") },
                                        label = { Text(BiText("Modules", "පාඩම්").get(lang)) },
                                        modifier = Modifier.testTag("nav_modules")
                                    )
                                    NavigationBarItem(
                                        selected = currentRoute == Routes.QUICK_QUIZ,
                                        onClick = {
                                            navController.navigate(Routes.QUICK_QUIZ) {
                                                popUpTo(Routes.HUB)
                                                launchSingleTop = true
                                            }
                                        },
                                        icon = { Icon(Icons.Rounded.AutoAwesome, contentDescription = "Mix Quiz") },
                                        label = { Text(BiText("Mix Quiz", "මිශ්‍ර ප්‍රශ්න").get(lang)) },
                                        modifier = Modifier.testTag("nav_quiz")
                                    )
                                    NavigationBarItem(
                                        selected = currentRoute == Routes.REVISION,
                                        onClick = {
                                            navController.navigate(Routes.REVISION) {
                                                popUpTo(Routes.HUB)
                                                launchSingleTop = true
                                            }
                                        },
                                        icon = { Icon(Icons.Rounded.MenuBook, contentDescription = "Revision") },
                                        label = { Text(BiText("Revision", "සාරාංශය").get(lang)) },
                                        modifier = Modifier.testTag("nav_revision")
                                    )
                                }
                            }
                        }
                    ) { innerPadding ->
                        Column(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(innerPadding)
                        ) {
                            NavHost(
                                navController = navController,
                                startDestination = Routes.HUB,
                                modifier = Modifier.fillMaxSize()
                            ) {
                                composable(Routes.HUB) {
                                    HomeHubScreen(
                                        progress = progress,
                                        onOpenModule = { modId ->
                                            val route = when (modId) {
                                                1 -> Routes.MODULE_1
                                                2 -> Routes.MODULE_2
                                                else -> Routes.MODULE_3
                                            }
                                            navController.navigate(route)
                                        },
                                        onOpenQuickChallenge = {
                                            navController.navigate(Routes.QUICK_QUIZ) {
                                                popUpTo(Routes.HUB)
                                                launchSingleTop = true
                                            }
                                        }
                                    )
                                }
                                composable(Routes.QUICK_QUIZ) {
                                    QuickQuizScreen(
                                        lang = lang,
                                        onAnswerResult = { firstTry -> viewModel.awardCorrect(firstTry) },
                                        onWrongAttempt = { viewModel.recordWrongAttempt() },
                                        onQuizCompleted = { pct ->
                                            viewModel.completeActivity("quick_quiz", null, pct)
                                        }
                                    )
                                }
                                composable(Routes.REVISION) {
                                    RevisionScreen(progress = progress)
                                }
                                composable(Routes.MODULE_1) {
                                    Module1Screen(
                                        lang = lang,
                                        onBack = { navController.popBackStack() },
                                        onAnswerResult = { firstTry -> viewModel.awardCorrect(firstTry) },
                                        onWrongAttempt = { viewModel.recordWrongAttempt() },
                                        onLabCompleted = { actId, pct ->
                                            viewModel.completeActivity(actId, 1, pct)
                                        }
                                    )
                                }
                                composable(Routes.MODULE_2) {
                                    Module2Screen(
                                        lang = lang,
                                        onBack = { navController.popBackStack() },
                                        onAnswerResult = { firstTry -> viewModel.awardCorrect(firstTry) },
                                        onWrongAttempt = { viewModel.recordWrongAttempt() },
                                        onLabCompleted = { actId, pct ->
                                            viewModel.completeActivity(actId, 2, pct)
                                        }
                                    )
                                }
                                composable(Routes.MODULE_3) {
                                    Module3Screen(
                                        lang = lang,
                                        onBack = { navController.popBackStack() },
                                        onAnswerResult = { firstTry -> viewModel.awardCorrect(firstTry) },
                                        onWrongAttempt = { viewModel.recordWrongAttempt() },
                                        onLabCompleted = { actId, pct ->
                                            viewModel.completeActivity(actId, 3, pct)
                                        }
                                    )
                                }
                            }
                        }
                    }

                    // Floating +10 XP celebration overlay
                    FloatingXpOverlay(
                        popup = xpPopup,
                        lang = lang,
                        modifier = Modifier
                            .align(Alignment.TopCenter)
                            .statusBarsPadding()
                            .padding(top = 96.dp)
                    )
                }
            }
        }
    }
}
