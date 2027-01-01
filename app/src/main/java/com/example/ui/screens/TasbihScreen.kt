package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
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
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.RestartAlt
import androidx.compose.material.icons.rounded.Vibration
import androidx.compose.material.icons.rounded.VolumeOff
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.ripple
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.SadaqaContent
import com.example.model.SadaqaUiState
import com.example.model.TasbihTarget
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
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin

@Composable
fun TasbihScreen(
    uiState: SadaqaUiState,
    onIncrement: () -> Boolean,
    onSelectDhikr: (Int) -> Unit,
    onSelectTarget: (TasbihTarget) -> Unit,
    onToggleHaptics: () -> Unit,
    onResetRound: () -> Unit,
    onResetAll: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val haptics = LocalHapticFeedback.current
    var showResetDialog by remember { mutableStateOf(false) }

    val activePhrase = SadaqaContent.dhikrPhrases.getOrElse(uiState.selectedDhikrIndex) {
        SadaqaContent.dhikrPhrases.first()
    }
    val targetCount = uiState.tasbihTarget.count
    val rawProgress = if (targetCount != null && targetCount > 0) {
        uiState.tasbihCurrentCount.toFloat() / targetCount.toFloat()
    } else {
        (uiState.tasbihCurrentCount % 33) / 33f
    }
    val animatedProgress by animateFloatAsState(
        targetValue = rawProgress.coerceIn(0f, 1f),
        animationSpec = spring(stiffness = Spring.StiffnessMediumLow),
        label = "tasbih_progress",
    )

    val interactionSource = remember { MutableInteractionSource() }
    val isPressed by interactionSource.collectIsPressedAsState()
    val scale by animateFloatAsState(
        targetValue = if (isPressed) 0.95f else 1f,
        animationSpec = spring(dampingRatio = Spring.DampingRatioMediumBouncy, stiffness = Spring.StiffnessMedium),
        label = "tasbih_scale",
    )

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(listOf(EmeraldVoid, EmeraldDeep, EmeraldVoid)),
            ),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        item {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 680.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
            ) {
                Text(
                    text = stringResource(R.string.tasbih_screen_title),
                    style = MaterialTheme.typography.headlineLarge,
                    color = WarmIvory,
                )
                Row(verticalAlignment = Alignment.CenterVertically) {
                    IconButton(
                        onClick = onToggleHaptics,
                        modifier = Modifier.testTag("tasbih_haptics_toggle"),
                    ) {
                        Icon(
                            imageVector = if (uiState.hapticsEnabled) Icons.Rounded.Vibration else Icons.Rounded.VolumeOff,
                            contentDescription = stringResource(
                                if (uiState.hapticsEnabled) R.string.tasbih_haptics_on else R.string.tasbih_haptics_off,
                            ),
                            tint = if (uiState.hapticsEnabled) SoftGold else MutedSageText,
                        )
                    }
                    IconButton(
                        onClick = { showResetDialog = true },
                        modifier = Modifier.testTag("tasbih_reset_button"),
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.RestartAlt,
                            contentDescription = stringResource(R.string.tasbih_reset),
                            tint = SoftSageText,
                        )
                    }
                }
            }
        }

        item {
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 680.dp),
                shape = MaterialTheme.shapes.medium,
                color = GoldContainer.copy(alpha = 0.45f),
                border = BorderStroke(1.dp, AntiqueGold.copy(alpha = 0.35f)),
            ) {
                Text(
                    text = stringResource(R.string.tasbih_intention),
                    style = MaterialTheme.typography.bodySmall,
                    color = SoftGold,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 10.dp),
                )
            }
        }

        item {
            LazyRow(
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 680.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                itemsIndexed(SadaqaContent.dhikrPhrases) { index, phrase ->
                    val selected = index == uiState.selectedDhikrIndex
                    FilterChip(
                        selected = selected,
                        onClick = { onSelectDhikr(index) },
                        label = {
                            Text(
                                text = phrase.arabic,
                                style = MaterialTheme.typography.titleSmall,
                            )
                        },
                        modifier = Modifier
                            .height(48.dp)
                            .testTag("dhikr_chip_$index"),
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

        item {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 680.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp, Alignment.CenterHorizontally),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text(
                    text = stringResource(R.string.tasbih_target_label),
                    style = MaterialTheme.typography.labelLarge,
                    color = SoftSageText,
                )
                TasbihTarget.entries.forEach { target ->
                    val selected = target == uiState.tasbihTarget
                    val label = target.count?.toString() ?: stringResource(R.string.tasbih_target_open)
                    Surface(
                        modifier = Modifier
                            .height(48.dp)
                            .testTag("tasbih_target_${target.name.lowercase()}")
                            .clip(RoundedCornerShape(50))
                            .clickable { onSelectTarget(target) },
                        shape = RoundedCornerShape(50),
                        color = if (selected) EmeraldSurfaceElevated else EmeraldSurface,
                        border = BorderStroke(
                            width = 1.dp,
                            color = if (selected) AntiqueGold else EmeraldOutlineSubtle,
                        ),
                    ) {
                        Box(
                            modifier = Modifier.padding(horizontal = 16.dp),
                            contentAlignment = Alignment.Center,
                        ) {
                            Text(
                                text = label,
                                style = MaterialTheme.typography.labelLarge,
                                color = if (selected) SoftGold else SoftSageText,
                            )
                        }
                    }
                }
            }
        }

        item {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 680.dp)
                    .padding(vertical = 8.dp),
            ) {
                Box(
                    modifier = Modifier
                        .size(270.dp)
                        .scale(scale)
                        .testTag("tasbih_tap_circle")
                        .clip(CircleShape)
                        .clickable(
                            interactionSource = interactionSource,
                            indication = ripple(bounded = true, color = AntiqueGold),
                            onClick = {
                                val roundCompleted = onIncrement()
                                if (uiState.hapticsEnabled) {
                                    haptics.performHapticFeedback(
                                        if (roundCompleted) HapticFeedbackType.LongPress
                                        else HapticFeedbackType.TextHandleMove,
                                    )
                                }
                            },
                        ),
                    contentAlignment = Alignment.Center,
                ) {
                    TasbihProgressRing(
                        progress = animatedProgress,
                        modifier = Modifier.fillMaxSize(),
                    )
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        modifier = Modifier.padding(horizontal = 24.dp),
                    ) {
                        Text(
                            text = uiState.tasbihCurrentCount.toString(),
                            style = MaterialTheme.typography.displaySmall.copy(fontSize = 62.sp),
                            color = WarmIvory,
                        )
                        if (targetCount != null) {
                            Text(
                                text = "/ $targetCount",
                                style = MaterialTheme.typography.titleMedium,
                                color = SoftGold,
                            )
                        }
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = activePhrase.arabic,
                            style = MaterialTheme.typography.headlineMedium,
                            color = SoftGold,
                            textAlign = TextAlign.Center,
                        )
                    }
                }

                Spacer(modifier = Modifier.height(10.dp))
                Text(
                    text = activePhrase.virtue,
                    style = MaterialTheme.typography.bodySmall,
                    color = SoftSageText,
                    textAlign = TextAlign.Center,
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = stringResource(R.string.tasbih_tap_hint),
                    style = MaterialTheme.typography.labelSmall,
                    color = MutedSageText,
                    textAlign = TextAlign.Center,
                )

                AnimatedVisibility(
                    visible = uiState.targetReachedBannerVisible,
                    enter = fadeIn(),
                    exit = fadeOut(),
                ) {
                    Surface(
                        modifier = Modifier.padding(top = 12.dp),
                        shape = RoundedCornerShape(50),
                        color = SuccessJade.copy(alpha = 0.2f),
                        border = BorderStroke(1.dp, SuccessJade.copy(alpha = 0.6f)),
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.CheckCircle,
                                contentDescription = null,
                                tint = SuccessJade,
                                modifier = Modifier.size(18.dp),
                            )
                            Text(
                                text = stringResource(R.string.tasbih_target_reached),
                                style = MaterialTheme.typography.labelLarge,
                                color = SuccessJade,
                            )
                        }
                    }
                }
            }
        }

        item {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 680.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                TasbihStatCard(
                    value = uiState.tasbihRounds.toString(),
                    label = stringResource(R.string.tasbih_round_label),
                    modifier = Modifier.weight(1f),
                )
                TasbihStatCard(
                    value = uiState.tasbihTotalCount.toString(),
                    label = stringResource(R.string.tasbih_total_label),
                    modifier = Modifier.weight(1f),
                )
            }
        }
    }

    if (showResetDialog) {
        AlertDialog(
            onDismissRequest = { showResetDialog = false },
            containerColor = EmeraldSurfaceElevated,
            title = {
                Text(
                    text = stringResource(R.string.tasbih_reset_dialog_title),
                    style = MaterialTheme.typography.titleLarge,
                    color = WarmIvory,
                )
            },
            text = {
                Text(
                    text = stringResource(R.string.tasbih_reset_dialog_body),
                    style = MaterialTheme.typography.bodyMedium,
                    color = SoftSageText,
                )
            },
            confirmButton = {
                Button(
                    onClick = {
                        onResetRound()
                        showResetDialog = false
                    },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = AntiqueGold,
                        contentColor = OnGold,
                    ),
                ) {
                    Text(stringResource(R.string.tasbih_reset_confirm))
                }
            },
            dismissButton = {
                Row {
                    TextButton(
                        onClick = {
                            onResetAll()
                            showResetDialog = false
                        },
                    ) {
                        Text(
                            text = stringResource(R.string.tasbih_reset_all_confirm),
                            color = MaterialTheme.colorScheme.error,
                        )
                    }
                    TextButton(onClick = { showResetDialog = false }) {
                        Text(
                            text = stringResource(R.string.tasbih_cancel),
                            color = SoftSageText,
                        )
                    }
                }
            },
        )
    }
}

@Composable
private fun TasbihProgressRing(
    progress: Float,
    modifier: Modifier = Modifier,
) {
    Canvas(modifier = modifier) {
        val strokeWidth = 10.dp.toPx()
        val inset = strokeWidth + 10.dp.toPx()
        val diameter = size.minDimension - inset * 2
        val topLeft = Offset((size.width - diameter) / 2f, (size.height - diameter) / 2f)
        val arcSize = Size(diameter, diameter)
        val cx = size.width / 2f
        val cy = size.height / 2f

        // Soft glowing inner sanctuary disk
        drawCircle(
            brush = Brush.radialGradient(
                colors = listOf(
                    EmeraldSurfaceElevated,
                    EmeraldSurface,
                    EmeraldVoid,
                ),
                center = Offset(cx, cy),
                radius = diameter / 2f,
            ),
            radius = diameter / 2f - 8.dp.toPx(),
            center = Offset(cx, cy),
        )

        // Subtle outer bead ticks (33 beads)
        val beadRadius = size.minDimension / 2f - 4.dp.toPx()
        for (i in 0 until 33) {
            val angleDeg = -90.0 + (i * (360.0 / 33.0))
            val rad = angleDeg * PI / 180.0
            val bx = cx + (beadRadius * cos(rad)).toFloat()
            val by = cy + (beadRadius * sin(rad)).toFloat()
            val isLit = (i.toFloat() / 33f) < progress
            drawCircle(
                color = if (isLit) SoftGold else EmeraldOutlineSubtle,
                radius = if (isLit) 2.8.dp.toPx() else 1.8.dp.toPx(),
                center = Offset(bx, by),
            )
        }

        // Background track ring
        drawArc(
            color = EmeraldOutlineSubtle,
            startAngle = -90f,
            sweepAngle = 360f,
            useCenter = false,
            topLeft = topLeft,
            size = arcSize,
            style = Stroke(width = strokeWidth, cap = StrokeCap.Round),
        )

        // Active golden progress arc
        if (progress > 0f) {
            drawArc(
                brush = Brush.sweepGradient(
                    colors = listOf(AntiqueGold, SoftGold, AntiqueGold),
                    center = Offset(cx, cy),
                ),
                startAngle = -90f,
                sweepAngle = 360f * progress,
                useCenter = false,
                topLeft = topLeft,
                size = arcSize,
                style = Stroke(width = strokeWidth, cap = StrokeCap.Round),
            )
        }
    }
}

@Composable
private fun TasbihStatCard(
    value: String,
    label: String,
    modifier: Modifier = Modifier,
) {
    Surface(
        modifier = modifier,
        shape = MaterialTheme.shapes.medium,
        color = EmeraldSurface,
        border = BorderStroke(1.dp, EmeraldOutlineSubtle),
    ) {
        Column(
            modifier = Modifier.padding(vertical = 14.dp, horizontal = 12.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Text(
                text = value,
                style = MaterialTheme.typography.headlineSmall,
                color = AntiqueGold,
            )
            Spacer(modifier = Modifier.height(2.dp))
            Text(
                text = label,
                style = MaterialTheme.typography.labelMedium,
                color = SoftSageText,
            )
        }
    }
}
