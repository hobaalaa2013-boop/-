package com.example.ui

import androidx.activity.compose.BackHandler
import androidx.compose.animation.Crossfade
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.NavigationRailItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.model.SadaqaTab
import com.example.ui.screens.CharityIdeasScreen
import com.example.ui.screens.DuasScreen
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.TasbihScreen
import com.example.ui.theme.AntiqueGold
import com.example.ui.theme.EmeraldDeep
import com.example.ui.theme.EmeraldVoid
import com.example.ui.theme.GoldContainer
import com.example.ui.theme.MutedSageText
import com.example.ui.theme.SoftGold

@Composable
fun SadaqaApp(viewModel: SadaqaViewModel) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    var currentTab by rememberSaveable { mutableStateOf(SadaqaTab.Home) }

    BackHandler(enabled = currentTab != SadaqaTab.Home) {
        currentTab = SadaqaTab.Home
    }

    BoxWithConstraints(
        modifier = Modifier
            .fillMaxSize()
            .background(EmeraldDeep),
    ) {
        val useNavigationRail = maxWidth >= 600.dp

        if (useNavigationRail) {
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .windowInsetsPadding(WindowInsets.safeDrawing),
            ) {
                NavigationRail(
                    modifier = Modifier.fillMaxHeight(),
                    containerColor = EmeraldVoid,
                    contentColor = SoftGold,
                ) {
                    SadaqaTab.entries.forEach { tab ->
                        val selected = tab == currentTab
                        NavigationRailItem(
                            selected = selected,
                            onClick = { currentTab = tab },
                            modifier = Modifier.testTag("nav_${tab.route}"),
                            icon = {
                                Icon(
                                    imageVector = if (selected) tab.selectedIcon else tab.unselectedIcon,
                                    contentDescription = stringResource(tab.labelRes),
                                )
                            },
                            label = {
                                Text(
                                    text = stringResource(tab.labelRes),
                                    style = MaterialTheme.typography.labelSmall,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis,
                                )
                            },
                            colors = NavigationRailItemDefaults.colors(
                                selectedIconColor = AntiqueGold,
                                selectedTextColor = SoftGold,
                                unselectedIconColor = MutedSageText,
                                unselectedTextColor = MutedSageText,
                                indicatorColor = GoldContainer,
                            ),
                        )
                    }
                }
                Box(modifier = Modifier.weight(1f)) {
                    TabContent(
                        currentTab = currentTab,
                        uiState = uiState,
                        viewModel = viewModel,
                        onNavigateTab = { currentTab = it },
                    )
                }
            }
        } else {
            Scaffold(
                modifier = Modifier.fillMaxSize(),
                containerColor = EmeraldDeep,
                contentWindowInsets = WindowInsets.safeDrawing,
                bottomBar = {
                    NavigationBar(
                        containerColor = EmeraldVoid,
                        tonalElevation = 0.dp,
                        windowInsets = WindowInsets.navigationBars,
                    ) {
                        SadaqaTab.entries.forEach { tab ->
                            val selected = tab == currentTab
                            NavigationBarItem(
                                selected = selected,
                                onClick = { currentTab = tab },
                                modifier = Modifier.testTag("nav_${tab.route}"),
                                icon = {
                                    Icon(
                                        imageVector = if (selected) tab.selectedIcon else tab.unselectedIcon,
                                        contentDescription = stringResource(tab.labelRes),
                                    )
                                },
                                label = {
                                    Text(
                                        text = stringResource(tab.labelRes),
                                        style = MaterialTheme.typography.labelSmall,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis,
                                    )
                                },
                                colors = NavigationBarItemDefaults.colors(
                                    selectedIconColor = AntiqueGold,
                                    selectedTextColor = SoftGold,
                                    unselectedIconColor = MutedSageText,
                                    unselectedTextColor = MutedSageText,
                                    indicatorColor = GoldContainer,
                                ),
                            )
                        }
                    }
                },
            ) { innerPadding ->
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(innerPadding),
                ) {
                    TabContent(
                        currentTab = currentTab,
                        uiState = uiState,
                        viewModel = viewModel,
                        onNavigateTab = { currentTab = it },
                    )
                }
            }
        }
    }
}

@Composable
private fun TabContent(
    currentTab: SadaqaTab,
    uiState: com.example.model.SadaqaUiState,
    viewModel: SadaqaViewModel,
    onNavigateTab: (SadaqaTab) -> Unit,
) {
    Crossfade(
        targetState = currentTab,
        animationSpec = tween(durationMillis = 220),
        label = "tab_crossfade",
    ) { tab ->
        when (tab) {
            SadaqaTab.Home -> HomeScreen(
                uiState = uiState,
                onNavigateTab = onNavigateTab,
            )

            SadaqaTab.Duas -> DuasScreen(
                uiState = uiState,
                onSelectCategory = viewModel::selectDuaCategory,
                onIncrementDua = viewModel::incrementDuaCount,
                onResetDua = viewModel::resetDuaCount,
                onResetAllDuas = viewModel::resetAllDuas,
            )

            SadaqaTab.Tasbih -> TasbihScreen(
                uiState = uiState,
                onIncrement = viewModel::incrementTasbih,
                onSelectDhikr = viewModel::selectDhikr,
                onSelectTarget = viewModel::selectTasbihTarget,
                onToggleHaptics = viewModel::toggleHaptics,
                onResetRound = viewModel::resetTasbihRound,
                onResetAll = viewModel::resetTasbihAll,
            )

            SadaqaTab.Charity -> CharityIdeasScreen(
                uiState = uiState,
                onToggleBookmark = viewModel::toggleCharityBookmark,
            )
        }
    }
}
