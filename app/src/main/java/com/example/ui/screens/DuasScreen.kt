package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.ContentCopy
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material.icons.rounded.RestartAlt
import androidx.compose.material.icons.rounded.Share
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.SadaqaContent
import com.example.model.DuaCategory
import com.example.model.DuaItem
import com.example.model.SadaqaUiState
import com.example.ui.theme.AntiqueGold
import com.example.ui.theme.EmeraldDeep
import com.example.ui.theme.EmeraldOutlineSubtle
import com.example.ui.theme.EmeraldSurface
import com.example.ui.theme.EmeraldSurfaceElevated
import com.example.ui.theme.EmeraldVoid
import com.example.ui.theme.GoldContainer
import com.example.ui.theme.MutedSageText
import com.example.ui.theme.OnGold
import com.example.ui.theme.SoftGold
import com.example.ui.theme.SoftSageText
import com.example.ui.theme.SuccessJade
import com.example.ui.theme.WarmIvory
import com.example.ui.util.copyToClipboard
import com.example.ui.util.shareText

@Composable
fun DuasScreen(
    uiState: SadaqaUiState,
    onSelectCategory: (DuaCategory) -> Unit,
    onIncrementDua: (String, Int) -> Unit,
    onResetDua: (String) -> Unit,
    onResetAllDuas: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val context = LocalContext.current
    val haptics = LocalHapticFeedback.current

    val filteredDuas = remember(uiState.selectedDuaCategory) {
        if (uiState.selectedDuaCategory == DuaCategory.ALL) {
            SadaqaContent.duas
        } else {
            SadaqaContent.duas.filter { it.category == uiState.selectedDuaCategory }
        }
    }

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .background(Brush.verticalGradient(listOf(EmeraldVoid, EmeraldDeep))),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(14.dp),
    ) {
        item {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 680.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = stringResource(R.string.duas_screen_title),
                        style = MaterialTheme.typography.headlineLarge,
                        color = WarmIvory,
                    )
                    Text(
                        text = stringResource(R.string.duas_screen_subtitle),
                        style = MaterialTheme.typography.bodySmall,
                        color = SoftSageText,
                    )
                }
                IconButton(
                    onClick = onResetAllDuas,
                    modifier = Modifier.testTag("reset_all_duas_button"),
                ) {
                    Icon(
                        imageVector = Icons.Rounded.RestartAlt,
                        contentDescription = stringResource(R.string.reset_all_duas),
                        tint = SoftGold,
                    )
                }
            }
        }

        item {
            LazyRow(
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 680.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                items(DuaCategory.entries) { category ->
                    val selected = category == uiState.selectedDuaCategory
                    FilterChip(
                        selected = selected,
                        onClick = { onSelectCategory(category) },
                        label = {
                            Text(
                                text = stringResource(category.labelRes),
                                style = MaterialTheme.typography.labelLarge,
                            )
                        },
                        modifier = Modifier
                            .height(48.dp)
                            .testTag("dua_filter_${category.name.lowercase()}"),
                        colors = FilterChipDefaults.filterChipColors(
                            containerColor = EmeraldSurface,
                            labelColor = SoftSageText,
                            selectedContainerColor = AntiqueGold,
                            selectedLabelColor = OnGold,
                        ),
                        border = FilterChipDefaults.filterChipBorder(
                            enabled = true,
                            selected = selected,
                            borderColor = EmeraldOutlineSubtle,
                            selectedBorderColor = AntiqueGold,
                        ),
                    )
                }
            }
        }

        items(filteredDuas, key = { it.id }) { dua ->
            val currentCount = uiState.duaCounts[dua.id] ?: 0
            Box(modifier = Modifier.widthIn(max = 680.dp)) {
                DuaCard(
                    dua = dua,
                    currentCount = currentCount,
                    onIncrement = {
                        if (uiState.hapticsEnabled) {
                            haptics.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                        }
                        onIncrementDua(dua.id, dua.targetCount)
                    },
                    onReset = { onResetDua(dua.id) },
                    onCopy = { copyToClipboard(context, dua.title, "${dua.text}\n(${dua.reference})") },
                    onShare = { shareText(context, "${dua.title}\n\n${dua.text}\n\n(${dua.reference})") },
                )
            }
        }

        item {
            Spacer(modifier = Modifier.height(8.dp))
        }
    }
}

@Composable
private fun DuaCard(
    dua: DuaItem,
    currentCount: Int,
    onIncrement: () -> Unit,
    onReset: () -> Unit,
    onCopy: () -> Unit,
    onShare: () -> Unit,
) {
    val isComplete = currentCount >= dua.targetCount
    val isPersonal = dua.id == "dua_deceased_personal"
    val progress = (currentCount.toFloat() / dua.targetCount.toFloat()).coerceIn(0f, 1f)

    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.large,
        color = if (isPersonal) GoldContainer.copy(alpha = 0.52f) else EmeraldSurface,
        border = BorderStroke(
            width = if (isPersonal || isComplete) 1.2.dp else 1.dp,
            color = when {
                isComplete -> SuccessJade.copy(alpha = 0.65f)
                isPersonal -> AntiqueGold.copy(alpha = 0.6f)
                else -> EmeraldOutlineSubtle
            },
        ),
    ) {
        Column(modifier = Modifier.padding(18.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
            ) {
                Text(
                    text = dua.title,
                    style = MaterialTheme.typography.titleMedium,
                    color = if (isPersonal) SoftGold else WarmIvory,
                    modifier = Modifier.weight(1f),
                )
                if (isComplete) {
                    Icon(
                        imageVector = Icons.Rounded.CheckCircle,
                        contentDescription = stringResource(R.string.dua_completed),
                        tint = SuccessJade,
                        modifier = Modifier.size(22.dp),
                    )
                }
            }
            Spacer(modifier = Modifier.height(10.dp))
            Text(
                text = dua.text,
                style = MaterialTheme.typography.bodyLarge,
                color = WarmIvory,
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = dua.reference,
                style = MaterialTheme.typography.bodySmall,
                color = MutedSageText,
            )
            Spacer(modifier = Modifier.height(12.dp))
            LinearProgressIndicator(
                progress = { progress },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(5.dp)
                    .clip(RoundedCornerShape(50)),
                color = if (isComplete) SuccessJade else AntiqueGold,
                trackColor = EmeraldSurfaceElevated,
            )
            Spacer(modifier = Modifier.height(12.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
            ) {
                Surface(
                    modifier = Modifier
                        .height(48.dp)
                        .testTag("dua_count_${dua.id}")
                        .clip(RoundedCornerShape(50))
                        .clickable(enabled = !isComplete, onClick = onIncrement),
                    shape = RoundedCornerShape(50),
                    color = if (isComplete) SuccessJade.copy(alpha = 0.2f) else AntiqueGold,
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 18.dp),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Text(
                            text = if (isComplete) {
                                stringResource(R.string.dua_completed)
                            } else {
                                "${stringResource(R.string.dua_tap_to_count)}  •  ${
                                    stringResource(
                                        R.string.dua_repeat_progress,
                                        currentCount,
                                        dua.targetCount,
                                    )
                                }"
                            },
                            style = MaterialTheme.typography.labelLarge,
                            color = if (isComplete) SuccessJade else OnGold,
                        )
                    }
                }

                Row(verticalAlignment = Alignment.CenterVertically) {
                    if (currentCount > 0) {
                        IconButton(onClick = onReset) {
                            Icon(
                                imageVector = Icons.Rounded.Refresh,
                                contentDescription = stringResource(R.string.dua_reset_cd),
                                tint = SoftSageText,
                                modifier = Modifier.size(20.dp),
                            )
                        }
                    }
                    IconButton(onClick = onCopy) {
                        Icon(
                            imageVector = Icons.Rounded.ContentCopy,
                            contentDescription = stringResource(R.string.dua_copy_cd),
                            tint = SoftSageText,
                            modifier = Modifier.size(20.dp),
                        )
                    }
                    IconButton(onClick = onShare) {
                        Icon(
                            imageVector = Icons.Rounded.Share,
                            contentDescription = stringResource(R.string.dua_share_cd),
                            tint = SoftGold,
                            modifier = Modifier.size(20.dp),
                        )
                    }
                }
            }
        }
    }
}
