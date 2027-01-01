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
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.MenuBook
import androidx.compose.material.icons.automirrored.rounded.OpenInNew
import androidx.compose.material.icons.rounded.AutoStories
import androidx.compose.material.icons.rounded.FormatQuote
import androidx.compose.material.icons.rounded.Share
import androidx.compose.material.icons.rounded.TouchApp
import androidx.compose.material.icons.rounded.VolunteerActivism
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.R
import com.example.data.SadaqaContent
import com.example.model.SadaqaTab
import com.example.model.SadaqaUiState
import com.example.ui.components.DisclaimerCard
import com.example.ui.components.IslamicOrnamentDivider
import com.example.ui.theme.AntiqueGold
import com.example.ui.theme.EmeraldDeep
import com.example.ui.theme.EmeraldOutline
import com.example.ui.theme.EmeraldOutlineSubtle
import com.example.ui.theme.EmeraldSurface
import com.example.ui.theme.EmeraldSurfaceElevated
import com.example.ui.theme.EmeraldVoid
import com.example.ui.theme.GoldContainer
import com.example.ui.theme.MutedSageText
import com.example.ui.theme.OnGold
import com.example.ui.theme.SoftGold
import com.example.ui.theme.SoftSageText
import com.example.ui.theme.WarmIvory
import com.example.ui.util.openExternalUrl
import com.example.ui.util.shareText

@Composable
fun HomeScreen(
    uiState: SadaqaUiState,
    onNavigateTab: (SadaqaTab) -> Unit,
    modifier: Modifier = Modifier,
) {
    val context = LocalContext.current
    val quranUrl = stringResource(R.string.quran_url)
    val hadithUrl = stringResource(R.string.hadith_source_url)
    val shareAppMessage = stringResource(R.string.share_app_message)
    val hadithText = stringResource(R.string.hadith_text)
    val hadithSource = stringResource(R.string.hadith_source)

    val completedDuasCount = SadaqaContent.duas.count { dua ->
        (uiState.duaCounts[dua.id] ?: 0) >= dua.targetCount
    }

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(EmeraldVoid, EmeraldDeep, EmeraldDeep),
                ),
            ),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        item {
            Box(modifier = Modifier.widthIn(max = 680.dp)) {
                HeroMemorialCard()
            }
        }

        item {
            Box(modifier = Modifier.widthIn(max = 680.dp)) {
                StatsStripCard(
                    totalTasbih = uiState.tasbihTotalCount,
                    completedDuas = completedDuasCount,
                    totalDuas = SadaqaContent.duas.size,
                    savedIdeas = uiState.bookmarkedIdeaIds.size,
                )
            }
        }

        item {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 680.dp),
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 4.dp, vertical = 4.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Text(
                        text = stringResource(R.string.section_quick_actions),
                        style = MaterialTheme.typography.titleMedium,
                        color = SoftGold,
                    )
                    Spacer(modifier = Modifier.width(12.dp))
                    HorizontalDivider(
                        modifier = Modifier.weight(1f),
                        color = EmeraldOutlineSubtle,
                    )
                }
                Spacer(modifier = Modifier.height(10.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                ) {
                    QuickActionTile(
                        title = stringResource(R.string.action_quran_title),
                        subtitle = stringResource(R.string.action_quran_subtitle),
                        icon = Icons.AutoMirrored.Rounded.MenuBook,
                        isPrimary = true,
                        modifier = Modifier
                            .weight(1f)
                            .testTag("action_open_quran"),
                        onClick = { openExternalUrl(context, quranUrl) },
                    )
                    QuickActionTile(
                        title = stringResource(R.string.action_duas_title),
                        subtitle = stringResource(R.string.action_duas_subtitle),
                        icon = Icons.Rounded.AutoStories,
                        modifier = Modifier
                            .weight(1f)
                            .testTag("action_open_duas"),
                        onClick = { onNavigateTab(SadaqaTab.Duas) },
                    )
                }
                Spacer(modifier = Modifier.height(12.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                ) {
                    QuickActionTile(
                        title = stringResource(R.string.action_tasbih_title),
                        subtitle = stringResource(R.string.action_tasbih_subtitle),
                        icon = Icons.Rounded.TouchApp,
                        modifier = Modifier
                            .weight(1f)
                            .testTag("action_open_tasbih"),
                        onClick = { onNavigateTab(SadaqaTab.Tasbih) },
                    )
                    QuickActionTile(
                        title = stringResource(R.string.action_charity_title),
                        subtitle = stringResource(R.string.action_charity_subtitle),
                        icon = Icons.Rounded.VolunteerActivism,
                        modifier = Modifier
                            .weight(1f)
                            .testTag("action_open_charity"),
                        onClick = { onNavigateTab(SadaqaTab.Charity) },
                    )
                }
            }
        }

        item {
            Box(modifier = Modifier.widthIn(max = 680.dp)) {
                ShareAppBannerCard(
                    onClick = { shareText(context, shareAppMessage) },
                )
            }
        }

        item {
            Box(modifier = Modifier.widthIn(max = 680.dp)) {
                HadithFeatureCard(
                    onOpenSource = { openExternalUrl(context, hadithUrl) },
                    onShareHadith = {
                        shareText(context, "«$hadithText»\n($hadithSource)\n\n$hadithUrl")
                    },
                )
            }
        }

        item {
            Box(modifier = Modifier.widthIn(max = 680.dp)) {
                DisclaimerCard()
            }
        }

        item {
            Spacer(modifier = Modifier.height(8.dp))
        }
    }
}

@Composable
private fun HeroMemorialCard() {
    val previewPainter = if (LocalInspectionMode.current) {
        painterResource(R.drawable.img_hero_sanctuary)
    } else {
        null
    }

    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.large,
        color = EmeraldVoid,
        border = BorderStroke(1.dp, AntiqueGold.copy(alpha = 0.45f)),
        tonalElevation = 4.dp,
    ) {
        Box(modifier = Modifier.fillMaxWidth()) {
            AsyncImage(
                model = R.drawable.img_hero_sanctuary,
                contentDescription = stringResource(R.string.hero_banner_cd),
                placeholder = previewPainter,
                error = previewPainter,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .fillMaxWidth()
                    .aspectRatio(16f / 10.5f),
            )
            Box(
                modifier = Modifier
                    .matchParentSize()
                    .background(
                        Brush.verticalGradient(
                            colors = listOf(
                                EmeraldVoid.copy(alpha = 0.35f),
                                EmeraldVoid.copy(alpha = 0.78f),
                                EmeraldVoid.copy(alpha = 0.96f),
                            ),
                        ),
                    ),
            )
            Column(
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 20.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {
                Surface(
                    color = GoldContainer.copy(alpha = 0.9f),
                    shape = RoundedCornerShape(50),
                    border = BorderStroke(1.dp, AntiqueGold.copy(alpha = 0.6f)),
                ) {
                    Text(
                        text = "${stringResource(R.string.app_name)}  •  ${stringResource(R.string.app_subtitle)}",
                        style = MaterialTheme.typography.labelMedium,
                        color = SoftGold,
                        modifier = Modifier.padding(horizontal = 14.dp, vertical = 6.dp),
                    )
                }
                Spacer(modifier = Modifier.height(10.dp))
                Text(
                    text = stringResource(R.string.deceased_name),
                    style = MaterialTheme.typography.displaySmall,
                    color = WarmIvory,
                    textAlign = TextAlign.Center,
                )
                Spacer(modifier = Modifier.height(8.dp))
                IslamicOrnamentDivider(modifier = Modifier.fillMaxWidth(0.75f))
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = stringResource(R.string.hero_dua_short),
                    style = MaterialTheme.typography.bodyLarge,
                    color = SoftGold.copy(alpha = 0.95f),
                    textAlign = TextAlign.Center,
                )
            }
        }
    }
}

@Composable
private fun StatsStripCard(
    totalTasbih: Long,
    completedDuas: Int,
    totalDuas: Int,
    savedIdeas: Int,
) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.medium,
        color = EmeraldSurface,
        border = BorderStroke(1.dp, EmeraldOutlineSubtle),
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 14.dp, horizontal = 8.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            StatColumn(
                value = totalTasbih.toString(),
                label = stringResource(R.string.stats_total_tasbih),
                modifier = Modifier.weight(1f),
            )
            VerticalHairline()
            StatColumn(
                value = "$completedDuas/$totalDuas",
                label = stringResource(R.string.stats_completed_duas),
                modifier = Modifier.weight(1f),
            )
            VerticalHairline()
            StatColumn(
                value = savedIdeas.toString(),
                label = stringResource(R.string.stats_saved_ideas),
                modifier = Modifier.weight(1f),
            )
        }
    }
}

@Composable
private fun StatColumn(value: String, label: String, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier.padding(horizontal = 4.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Text(
            text = value,
            style = MaterialTheme.typography.headlineSmall,
            color = AntiqueGold,
            maxLines = 1,
        )
        Spacer(modifier = Modifier.height(2.dp))
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall,
            color = SoftSageText,
            textAlign = TextAlign.Center,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
        )
    }
}

@Composable
private fun VerticalHairline() {
    Box(
        modifier = Modifier
            .width(1.dp)
            .height(34.dp)
            .background(EmeraldOutlineSubtle),
    )
}

@Composable
private fun QuickActionTile(
    title: String,
    subtitle: String,
    icon: ImageVector,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    isPrimary: Boolean = false,
) {
    Surface(
        modifier = modifier
            .clip(MaterialTheme.shapes.medium)
            .clickable(onClick = onClick),
        shape = MaterialTheme.shapes.medium,
        color = if (isPrimary) GoldContainer else EmeraldSurface,
        border = BorderStroke(
            width = 1.dp,
            color = if (isPrimary) AntiqueGold.copy(alpha = 0.55f) else EmeraldOutlineSubtle,
        ),
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
        ) {
            Box(
                modifier = Modifier
                    .size(44.dp)
                    .background(
                        color = if (isPrimary) AntiqueGold else EmeraldSurfaceElevated,
                        shape = CircleShape,
                    ),
                contentAlignment = Alignment.Center,
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = if (isPrimary) OnGold else SoftGold,
                    modifier = Modifier.size(22.dp),
                )
            }
            Spacer(modifier = Modifier.height(12.dp))
            Text(
                text = title,
                style = MaterialTheme.typography.titleMedium,
                color = WarmIvory,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = subtitle,
                style = MaterialTheme.typography.bodySmall,
                color = if (isPrimary) SoftGold.copy(alpha = 0.88f) else MutedSageText,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis,
            )
        }
    }
}

@Composable
private fun ShareAppBannerCard(onClick: () -> Unit) {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .testTag("share_app_button")
            .clip(MaterialTheme.shapes.medium)
            .clickable(onClick = onClick),
        shape = MaterialTheme.shapes.medium,
        color = AntiqueGold,
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp, vertical = 14.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.weight(1f),
            ) {
                Box(
                    modifier = Modifier
                        .size(40.dp)
                        .background(OnGold.copy(alpha = 0.12f), CircleShape),
                    contentAlignment = Alignment.Center,
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Share,
                        contentDescription = null,
                        tint = OnGold,
                        modifier = Modifier.size(20.dp),
                    )
                }
                Spacer(modifier = Modifier.width(12.dp))
                Column {
                    Text(
                        text = stringResource(R.string.action_share_app),
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = OnGold,
                    )
                    Text(
                        text = stringResource(R.string.action_share_app_subtitle),
                        style = MaterialTheme.typography.bodySmall,
                        color = OnGold.copy(alpha = 0.78f),
                    )
                }
            }
        }
    }
}

@Composable
private fun HadithFeatureCard(
    onOpenSource: () -> Unit,
    onShareHadith: () -> Unit,
) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.large,
        color = EmeraldSurface,
        border = BorderStroke(1.dp, AntiqueGold.copy(alpha = 0.35f)),
    ) {
        Column(modifier = Modifier.padding(20.dp)) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                Icon(
                    imageVector = Icons.Rounded.FormatQuote,
                    contentDescription = null,
                    tint = AntiqueGold,
                    modifier = Modifier.size(22.dp),
                )
                Text(
                    text = stringResource(R.string.hadith_label),
                    style = MaterialTheme.typography.titleSmall,
                    color = SoftGold,
                )
            }
            Spacer(modifier = Modifier.height(12.dp))
            Text(
                text = "«${stringResource(R.string.hadith_text)}»",
                style = MaterialTheme.typography.headlineMedium,
                color = WarmIvory,
            )
            Spacer(modifier = Modifier.height(10.dp))
            Text(
                text = stringResource(R.string.hadith_source),
                style = MaterialTheme.typography.labelMedium,
                color = SoftGold.copy(alpha = 0.9f),
            )
            Spacer(modifier = Modifier.height(16.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                OutlinedButton(
                    onClick = onOpenSource,
                    modifier = Modifier
                        .weight(1f)
                        .height(48.dp)
                        .testTag("hadith_source_button"),
                    border = BorderStroke(1.dp, EmeraldOutline),
                    colors = ButtonDefaults.outlinedButtonColors(contentColor = SoftGold),
                    shape = MaterialTheme.shapes.small,
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Rounded.OpenInNew,
                        contentDescription = null,
                        modifier = Modifier.size(18.dp),
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = stringResource(R.string.hadith_open_source),
                        style = MaterialTheme.typography.labelLarge,
                        maxLines = 1,
                    )
                }
                OutlinedButton(
                    onClick = onShareHadith,
                    modifier = Modifier
                        .weight(1f)
                        .height(48.dp)
                        .testTag("hadith_share_button"),
                    border = BorderStroke(1.dp, AntiqueGold.copy(alpha = 0.55f)),
                    colors = ButtonDefaults.outlinedButtonColors(contentColor = WarmIvory),
                    shape = MaterialTheme.shapes.small,
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Share,
                        contentDescription = null,
                        modifier = Modifier.size(18.dp),
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = stringResource(R.string.hadith_share),
                        style = MaterialTheme.typography.labelLarge,
                        maxLines = 1,
                    )
                }
            }
        }
    }
}
