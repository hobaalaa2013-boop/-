package com.example.model

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.AutoStories
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.TouchApp
import androidx.compose.material.icons.outlined.VolunteerActivism
import androidx.compose.material.icons.rounded.AutoStories
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.TouchApp
import androidx.compose.material.icons.rounded.VolunteerActivism
import androidx.compose.ui.graphics.vector.ImageVector
import com.example.R

enum class SadaqaTab(
    val route: String,
    val labelRes: Int,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector,
) {
    Home("home", R.string.nav_home, Icons.Rounded.Home, Icons.Outlined.Home),
    Duas("duas", R.string.nav_duas, Icons.Rounded.AutoStories, Icons.Outlined.AutoStories),
    Tasbih("tasbih", R.string.nav_tasbih, Icons.Rounded.TouchApp, Icons.Outlined.TouchApp),
    Charity("charity", R.string.nav_charity, Icons.Rounded.VolunteerActivism, Icons.Outlined.VolunteerActivism),
}

enum class DuaCategory(val labelRes: Int) {
    ALL(R.string.filter_all),
    DECEASED(R.string.filter_deceased),
    REMEMBRANCE(R.string.filter_morning_evening),
    ISTIGHFAR(R.string.filter_istighfar),
}

data class DuaItem(
    val id: String,
    val title: String,
    val text: String,
    val reference: String,
    val category: DuaCategory,
    val targetCount: Int,
)

data class DhikrPhrase(
    val id: String,
    val arabic: String,
    val virtue: String,
)

data class CharityIdea(
    val id: String,
    val title: String,
    val category: String,
    val description: String,
    val icon: ImageVector,
)

enum class TasbihTarget(val count: Int?) {
    THIRTY_THREE(33),
    NINETY_NINE(99),
    ONE_HUNDRED(100),
    OPEN(null),
}

data class SadaqaUiState(
    val isLoaded: Boolean = false,
    val selectedDuaCategory: DuaCategory = DuaCategory.ALL,
    val duaCounts: Map<String, Int> = emptyMap(),
    val tasbihCurrentCount: Int = 0,
    val tasbihTotalCount: Long = 0L,
    val tasbihRounds: Int = 0,
    val selectedDhikrIndex: Int = 0,
    val tasbihTarget: TasbihTarget = TasbihTarget.THIRTY_THREE,
    val hapticsEnabled: Boolean = true,
    val bookmarkedIdeaIds: Set<String> = emptySet(),
    val targetReachedBannerVisible: Boolean = false,
)
