package com.example

import android.graphics.Color as AndroidColor
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CardGiftcard
import androidx.compose.material.icons.filled.FitnessCenter
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Shield
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.NavigationRailItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.credentials.CredentialManager
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.firebase.attemptAutoSignIn
import com.example.firebase.configureAppCheck
import com.example.ui.components.HeartsBottomSheet
import com.example.ui.components.RewardCelebrationDialog
import com.example.ui.components.ThinkTuroLogo
import com.example.ui.screens.AiCreatorEraScreen
import com.example.ui.screens.CertificateViewerScreen
import com.example.ui.screens.ChapterPlayerScreen
import com.example.ui.screens.FinalQuestScreen
import com.example.ui.screens.GraduationCeremonyScreen
import com.example.ui.screens.LeaguesScreen
import com.example.ui.screens.LearnPathScreen
import com.example.ui.screens.OnboardingScreen
import com.example.ui.screens.OpeningScreen
import com.example.ui.screens.PracticeHubScreen
import com.example.ui.screens.ProfileScreen
import com.example.ui.screens.QuestsScreen
import com.example.ui.screens.SettingsScreen
import com.example.ui.screens.UnitJumpQuizScreen
import com.example.ui.theme.DuoGrayBorder
import com.example.ui.theme.DuoSky
import com.example.ui.theme.DuoSkyTint
import com.example.ui.theme.InkMuted
import com.example.ui.theme.InkPrimary
import com.example.ui.theme.SurfaceWhite
import com.example.ui.theme.ThinkTuroTheme
import com.example.utils.TuroVoiceManager
import com.example.viewmodel.ThinkTuroViewModel

private const val ROUTE_ONBOARDING = "onboarding"
private const val ROUTE_MAIN = "main"
private const val ROUTE_CHAPTER = "chapter/{chapterId}"
private const val ROUTE_UNIT_JUMP = "unit_jump/{unitIndex}"
private const val ROUTE_SETTINGS = "settings"
private const val ROUTE_FINAL_QUEST = "final_quest"
private const val ROUTE_GRADUATION = "graduation"
private const val ROUTE_CERTIFICATE = "certificate"
private const val ROUTE_CREATOR_ERA = "creator_era"

private data class MainNavTab(
    val index: Int,
    val label: String,
    val icon: ImageVector,
    val testTag: String
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        configureAppCheck(this, intent)
        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.light(
                AndroidColor.TRANSPARENT,
                AndroidColor.TRANSPARENT
            ),
            navigationBarStyle = SystemBarStyle.light(
                AndroidColor.TRANSPARENT,
                AndroidColor.TRANSPARENT
            )
        )

        setContent {
            ThinkTuroTheme {
                ThinkTuroAppRoot()
            }
        }
    }

    override fun onStop() {
        super.onStop()
        TuroVoiceManager.stop()
    }

    override fun onDestroy() {
        TuroVoiceManager.shutdown()
        super.onDestroy()
    }
}

@Composable
private fun ThinkTuroAppRoot() {
    val context = LocalContext.current
    val viewModel: ThinkTuroViewModel = viewModel(factory = ThinkTuroViewModel.factory(context))

    val isLoaded by viewModel.isLoaded.collectAsStateWithLifecycle()
    val player by viewModel.player.collectAsStateWithLifecycle()
    val firebaseUser by viewModel.firebaseUser.collectAsStateWithLifecycle()
    val syncState by viewModel.syncState.collectAsStateWithLifecycle()
    val leaderboard by viewModel.leaderboard.collectAsStateWithLifecycle()
    val celebration by viewModel.celebrationEvent.collectAsStateWithLifecycle()
    val uiNotice by viewModel.uiNotice.collectAsStateWithLifecycle()

    val snackbarHostState = remember { SnackbarHostState() }
    val credentialManager = remember(context) { CredentialManager.create(context) }

    LaunchedEffect(Unit) {
        attemptAutoSignIn(
            context = context,
            credentialManager = credentialManager,
            onAuthSuccess = {},
            onUnauthenticated = {},
            scope = this
        )
    }

    LaunchedEffect(uiNotice) {
        val msg = uiNotice ?: return@LaunchedEffect
        snackbarHostState.showSnackbar(msg)
        viewModel.clearNotice()
    }

    var showHeartsSheet by remember { mutableStateOf(false) }
    var pendingScrollToUnit by remember { mutableStateOf<Int?>(null) }

    if (!isLoaded) {
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            CircularProgressIndicator(color = DuoSky)
        }
        return
    }

    val currentUser = firebaseUser

    Box(modifier = Modifier.fillMaxSize()) {
        if (currentUser == null) {
            // Strict Auth Gate: Sign Up or Log In required (NO guest mode)
            OpeningScreen(
                reducedMotion = player.reducedMotion,
                onGoogleAuthSuccess = {}
            )
        } else {
            key(currentUser.uid) {
                val navController = rememberNavController()
                val startDestination = if (player.onboardingCompleted) ROUTE_MAIN else ROUTE_ONBOARDING

                LaunchedEffect(player.onboardingCompleted) {
                    val currentRoute = navController.currentBackStackEntry?.destination?.route
                    if (player.onboardingCompleted && currentRoute == ROUTE_ONBOARDING) {
                        navController.navigate(ROUTE_MAIN) {
                            popUpTo(ROUTE_ONBOARDING) { inclusive = true }
                        }
                    }
                }

                NavHost(
                    navController = navController,
                    startDestination = startDestination
                ) {
                    composable(ROUTE_ONBOARDING) {
                        OnboardingScreen(
                            initialDisplayName = currentUser.displayName?.takeIf { it.isNotBlank() } ?: "",
                            reducedMotion = player.reducedMotion,
                            onFinishOnboarding = { name, goal, level, interest, style, avatarId, accentId ->
                                viewModel.completeOnboarding(name, goal, level, interest, style, avatarId, accentId)
                                navController.navigate(ROUTE_MAIN) {
                                    popUpTo(ROUTE_ONBOARDING) { inclusive = true }
                                }
                            }
                        )
                    }

                    composable(ROUTE_MAIN) {
                        var selectedTab by rememberSaveable { mutableIntStateOf(0) }
                        val tabs = remember {
                            listOf(
                                MainNavTab(0, "Learn", Icons.Filled.Home, "nav_tab_home"),
                                MainNavTab(1, "Practice", Icons.Filled.FitnessCenter, "nav_tab_practice"),
                                MainNavTab(2, "Quests", Icons.Filled.CardGiftcard, "nav_tab_quests"),
                                MainNavTab(3, "Leagues", Icons.Filled.Shield, "nav_tab_leagues"),
                                MainNavTab(4, "Profile", Icons.Filled.Person, "nav_tab_profile")
                            )
                        }

                        BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
                            val useRail = maxWidth >= 700.dp

                            Scaffold(
                                containerColor = SurfaceWhite,
                                contentWindowInsets = WindowInsets.safeDrawing,
                                bottomBar = {
                                    if (!useRail) {
                                        Column {
                                            HorizontalDivider(thickness = 2.dp, color = DuoGrayBorder)
                                            NavigationBar(
                                                containerColor = SurfaceWhite,
                                                contentColor = InkPrimary,
                                                tonalElevation = 0.dp,
                                                windowInsets = WindowInsets.navigationBars
                                            ) {
                                                tabs.forEach { tab ->
                                                    NavigationBarItem(
                                                        selected = selectedTab == tab.index,
                                                        onClick = { selectedTab = tab.index },
                                                        modifier = Modifier.testTag(tab.testTag),
                                                        icon = {
                                                            Icon(
                                                                imageVector = tab.icon,
                                                                contentDescription = tab.label
                                                            )
                                                        },
                                                        label = {
                                                            Text(
                                                                text = tab.label,
                                                                fontSize = 11.sp,
                                                                fontWeight = if (selectedTab == tab.index) FontWeight.ExtraBold else FontWeight.Medium,
                                                                maxLines = 1,
                                                                softWrap = false,
                                                                overflow = TextOverflow.Ellipsis
                                                            )
                                                        },
                                                        colors = NavigationBarItemDefaults.colors(
                                                            selectedIconColor = DuoSky,
                                                            selectedTextColor = DuoSky,
                                                            indicatorColor = DuoSkyTint,
                                                            unselectedIconColor = InkMuted,
                                                            unselectedTextColor = InkMuted
                                                        )
                                                    )
                                                }
                                            }
                                        }
                                    }
                                }
                            ) { innerPadding ->
                                Box(
                                    modifier = Modifier
                                        .fillMaxSize()
                                        .padding(innerPadding)
                                ) {
                                    Row(modifier = Modifier.fillMaxSize()) {
                                        if (useRail) {
                                            NavigationRail(
                                                containerColor = SurfaceWhite,
                                                contentColor = InkPrimary,
                                                modifier = Modifier.fillMaxHeight(),
                                                header = {
                                                    ThinkTuroLogo(
                                                        size = 44.dp,
                                                        cornerRadius = 12.dp,
                                                        modifier = Modifier.padding(vertical = 10.dp)
                                                    )
                                                }
                                            ) {
                                                tabs.forEach { tab ->
                                                    NavigationRailItem(
                                                        selected = selectedTab == tab.index,
                                                        onClick = { selectedTab = tab.index },
                                                        modifier = Modifier.testTag(tab.testTag),
                                                        icon = {
                                                            Icon(
                                                                imageVector = tab.icon,
                                                                contentDescription = tab.label
                                                            )
                                                        },
                                                        label = { Text(tab.label) },
                                                        colors = NavigationRailItemDefaults.colors(
                                                            selectedIconColor = DuoSky,
                                                            selectedTextColor = DuoSky,
                                                            indicatorColor = DuoSkyTint,
                                                            unselectedIconColor = InkMuted,
                                                            unselectedTextColor = InkMuted
                                                        )
                                                    )
                                                }
                                            }
                                        }

                                        Box(modifier = Modifier.weight(1f).fillMaxSize()) {
                                            when (selectedTab) {
                                                0 -> LearnPathScreen(
                                                    player = player,
                                                    scrollToUnitIndex = pendingScrollToUnit,
                                                    onConsumedScrollToUnit = { pendingScrollToUnit = null },
                                                    onContinueChapter = { chId -> navController.navigate("chapter/$chId") },
                                                    onStartUnitJumpTest = { unitIdx -> navController.navigate("unit_jump/$unitIdx") },
                                                    onClaimDailyReward = { viewModel.claimDailyReward() },
                                                    onOpenHeartsSheet = { showHeartsSheet = true },
                                                    onOpenFinalQuest = { navController.navigate(ROUTE_FINAL_QUEST) },
                                                    onOpenGraduation = { navController.navigate(ROUTE_GRADUATION) },
                                                    onOpenCreatorEra = { navController.navigate(ROUTE_CREATOR_ERA) },
                                                    onShowLockedMessage = { msg -> viewModel.showNotice(msg) }
                                                )

                                                1 -> PracticeHubScreen(
                                                    player = player,
                                                    onPracticeMcqWin = { restoreHeart -> viewModel.recordPracticeMcqWin(restoreHeart) },
                                                    onLaunchChapterReplay = { chId -> navController.navigate("chapter/$chId") },
                                                    onOpenHeartsSheet = { showHeartsSheet = true }
                                                )

                                                2 -> QuestsScreen(
                                                    player = player,
                                                    onClaimQuest = { qId -> viewModel.claimQuestReward(qId) },
                                                    onUnlockOrEquipAccessory = { accId -> viewModel.unlockOrEquipAccessory(accId) },
                                                    onOpenHeartsSheet = { showHeartsSheet = true }
                                                )

                                                3 -> LeaguesScreen(
                                                    player = player,
                                                    leaderboard = leaderboard,
                                                    currentUid = currentUser.uid,
                                                    onOpenHeartsSheet = { showHeartsSheet = true }
                                                )

                                                else -> ProfileScreen(
                                                    player = player,
                                                    firebaseUser = currentUser,
                                                    syncState = syncState,
                                                    onUpdateIdentity = { n, av, acc -> viewModel.updateIdentity(n, av, acc) },
                                                    onOpenCertificate = { navController.navigate(ROUTE_CERTIFICATE) },
                                                    onOpenFinalQuest = { navController.navigate(ROUTE_FINAL_QUEST) },
                                                    onOpenCreatorEra = { navController.navigate(ROUTE_CREATOR_ERA) },
                                                    onOpenSettings = { navController.navigate(ROUTE_SETTINGS) },
                                                    onShowNotice = { msg -> viewModel.showNotice(msg) },
                                                    onOpenHeartsSheet = { showHeartsSheet = true }
                                                )
                                            }
                                        }
                                    }
                                }
                            }

                            if (showHeartsSheet) {
                                HeartsBottomSheet(
                                    hearts = player.hearts,
                                    gems = player.stardust,
                                    onPracticeToEarnHeart = { selectedTab = 1 },
                                    onRefillWithGems = { viewModel.refillHeartsWithStardust() },
                                    onDismiss = { showHeartsSheet = false }
                                )
                            }
                        }
                    }

                    composable(
                        route = ROUTE_CHAPTER,
                        arguments = listOf(navArgument("chapterId") { type = NavType.StringType })
                    ) { backStackEntry ->
                        val chapterId = backStackEntry.arguments?.getString("chapterId") ?: ""
                        ChapterPlayerScreen(
                            chapterId = chapterId,
                            player = player,
                            onActivityComplete = { actId, xp, wasPuzzle, wasMiniGame ->
                                viewModel.recordActivityCompletion(actId, xp, wasPuzzle, wasMiniGame)
                            },
                            onLoseHeart = { viewModel.loseHeart() },
                            onChapterComplete = { chId ->
                                viewModel.completeChapter(chId)
                            },
                            onBack = { navController.popBackStack() }
                        )
                    }

                    composable(
                        route = ROUTE_UNIT_JUMP,
                        arguments = listOf(navArgument("unitIndex") { type = NavType.IntType })
                    ) { backStackEntry ->
                        val unitIdx = backStackEntry.arguments?.getInt("unitIndex") ?: 0
                        UnitJumpQuizScreen(
                            unitIndex = unitIdx,
                            player = player,
                            onActivitySolved = { actId, xp ->
                                viewModel.recordActivityCompletion(actId, xp, wasPuzzle = true, wasMiniGame = false)
                            },
                            onUnlockUnit = { unlockedIdx ->
                                viewModel.jumpToUnit(unlockedIdx)
                                pendingScrollToUnit = unlockedIdx
                            },
                            onBack = { navController.popBackStack() }
                        )
                    }

                    composable(ROUTE_SETTINGS) {
                        SettingsScreen(
                            player = player,
                            firebaseUser = currentUser,
                            onUpdateSettings = { s, m, r, n, lang ->
                                viewModel.updateSettings(s, m, r, n, lang)
                            },
                            onSignOut = { cm ->
                                viewModel.signOut(cm) {}
                            },
                            onDeleteAccount = {
                                viewModel.deleteAccountAndReset {}
                            },
                            onShowNotice = { viewModel.showNotice(it) },
                            onBack = { navController.popBackStack() }
                        )
                    }

                    composable(ROUTE_FINAL_QUEST) {
                        FinalQuestScreen(
                            player = player,
                            onWaveSolved = { waveIdx ->
                                viewModel.recordActivityCompletion("final_wave_$waveIdx", 10, wasPuzzle = true, wasMiniGame = false)
                            },
                            onCompleteFinalQuest = { viewModel.completeFinalQuestAndGraduate() },
                            onGraduateSuccess = {
                                navController.navigate(ROUTE_GRADUATION) {
                                    popUpTo(ROUTE_FINAL_QUEST) { inclusive = true }
                                }
                            },
                            onBack = { navController.popBackStack() }
                        )
                    }

                    composable(ROUTE_GRADUATION) {
                        GraduationCeremonyScreen(
                            player = player,
                            onOpenCertificate = { navController.navigate(ROUTE_CERTIFICATE) },
                            onEnterCreatorEra = { navController.navigate(ROUTE_CREATOR_ERA) },
                            onBackHome = {
                                navController.navigate(ROUTE_MAIN) {
                                    popUpTo(ROUTE_MAIN) { inclusive = true }
                                }
                            }
                        )
                    }

                    composable(ROUTE_CERTIFICATE) {
                        CertificateViewerScreen(
                            player = player,
                            onShowNotice = { viewModel.showNotice(it) },
                            onBack = { navController.popBackStack() }
                        )
                    }

                    composable(ROUTE_CREATOR_ERA) {
                        AiCreatorEraScreen(
                            player = player,
                            onBack = { navController.popBackStack() }
                        )
                    }
                }
            }
        }

        SnackbarHost(
            hostState = snackbarHostState,
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .windowInsetsPadding(WindowInsets.navigationBars)
                .padding(bottom = 76.dp, start = 16.dp, end = 16.dp)
        )

        celebration?.let { event ->
            RewardCelebrationDialog(
                event = event,
                accessoryId = player.equippedAccessory,
                reducedMotion = player.reducedMotion,
                onDismiss = { viewModel.dismissCelebration() }
            )
        }
    }
}
