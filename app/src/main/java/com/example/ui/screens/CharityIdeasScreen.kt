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
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.MenuBook
import androidx.compose.material.icons.automirrored.rounded.OpenInNew
import androidx.compose.material.icons.outlined.BookmarkBorder
import androidx.compose.material.icons.rounded.Bookmark
import androidx.compose.material.icons.rounded.FormatQuote
import androidx.compose.material.icons.rounded.Share
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.R
import com.example.data.SadaqaContent
import com.example.model.CharityIdea
import com.example.model.SadaqaUiState
import com.example.ui.components.DisclaimerCard
import com.example.ui.theme.AntiqueGold
import com.example.ui.theme.EmeraldDeep
import com.example.ui.theme.EmeraldOutlineSubtle
import com.example.ui.theme.EmeraldSurface
import com.example.ui.theme.EmeraldSurfaceElevated
import com.example.ui.theme.EmeraldVoid
import com.example.ui.theme.GoldContainer
import com.example.ui.theme.OnGold
import com.example.ui.theme.SoftGold
import com.example.ui.theme.SoftSageText
import com.example.ui.theme.WarmIvory
import com.example.ui.util.openExternalUrl
import com.example.ui.util.shareText

@Composable
fun CharityIdeasScreen(
    uiState: SadaqaUiState,
    onToggleBookmark: (String) -> Unit,
    modifier: Modifier = Modifier,
) {
    val context = LocalContext.current
    val quranUrl = stringResource(R.string.quran_url)
    val hadithUrl = stringResource(R.string.hadith_source_url)
    val previewPainter = if (LocalInspectionMode.current) {
        painterResource(R.drawable.img_charity_banner)
    } else {
        null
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
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 680.dp),
                shape = MaterialTheme.shapes.large,
                color = EmeraldVoid,
                border = BorderStroke(1.dp, AntiqueGold.copy(alpha = 0.4f)),
            ) {
                Box(modifier = Modifier.fillMaxWidth()) {
                    AsyncImage(
                        model = R.drawable.img_charity_banner,
                        contentDescription = stringResource(R.string.charity_banner_cd),
                        placeholder = previewPainter,
                        error = previewPainter,
                        contentScale = ContentScale.Crop,
                        modifier = Modifier
                            .fillMaxWidth()
                            .aspectRatio(16f / 7.5f),
                    )
                    Box(
                        modifier = Modifier
                            .matchParentSize()
                            .background(
                                Brush.verticalGradient(
                                    listOf(
                                        EmeraldVoid.copy(alpha = 0.35f),
                                        EmeraldVoid.copy(alpha = 0.85f),
                                    ),
                                ),
                            ),
                    )
                    Column(
                        modifier = Modifier
                            .align(Alignment.Center)
                            .padding(20.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                    ) {
                        Text(
                            text = stringResource(R.string.charity_screen_title),
                            style = MaterialTheme.typography.headlineLarge,
                            color = WarmIvory,
                            textAlign = TextAlign.Center,
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = stringResource(R.string.charity_screen_subtitle),
                            style = MaterialTheme.typography.bodyMedium,
                            color = SoftGold,
                            textAlign = TextAlign.Center,
                        )
                    }
                }
            }
        }

        item {
            Box(modifier = Modifier.widthIn(max = 680.dp)) {
                DisclaimerCard()
            }
        }

        items(SadaqaContent.charityIdeas, key = { it.id }) { idea ->
            val isSaved = uiState.bookmarkedIdeaIds.contains(idea.id)
            Box(modifier = Modifier.widthIn(max = 680.dp)) {
                CharityIdeaCard(
                    idea = idea,
                    isBookmarked = isSaved,
                    onToggleBookmark = { onToggleBookmark(idea.id) },
                    onShare = {
                        shareText(
                            context,
                            "فكرة صدقة جارية: ${idea.title}\n\n${idea.description}\n\nعلى روح عبدالوهاب عبدالهادي العيسوي رحمه الله.",
                        )
                    },
                )
            }
        }

        item {
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 680.dp),
                shape = MaterialTheme.shapes.large,
                color = EmeraldSurface,
                border = BorderStroke(1.dp, EmeraldOutlineSubtle),
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = stringResource(R.string.charity_resources_title),
                        style = MaterialTheme.typography.titleMedium,
                        color = SoftGold,
                        modifier = Modifier.padding(horizontal = 4.dp, vertical = 4.dp),
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    ResourceLinkRow(
                        icon = Icons.AutoMirrored.Rounded.MenuBook,
                        label = stringResource(R.string.charity_quran_link),
                        onClick = { openExternalUrl(context, quranUrl) },
                    )
                    HorizontalDivider(
                        color = EmeraldOutlineSubtle,
                        modifier = Modifier.padding(vertical = 4.dp),
                    )
                    ResourceLinkRow(
                        icon = Icons.Rounded.FormatQuote,
                        label = stringResource(R.string.charity_hadith_link),
                        onClick = { openExternalUrl(context, hadithUrl) },
                    )
                }
            }
        }

        item {
            Spacer(modifier = Modifier.height(8.dp))
        }
    }
}

@Composable
private fun CharityIdeaCard(
    idea: CharityIdea,
    isBookmarked: Boolean,
    onToggleBookmark: () -> Unit,
    onShare: () -> Unit,
) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.large,
        color = if (isBookmarked) GoldContainer.copy(alpha = 0.42f) else EmeraldSurface,
        border = BorderStroke(
            width = 1.dp,
            color = if (isBookmarked) AntiqueGold.copy(alpha = 0.55f) else EmeraldOutlineSubtle,
        ),
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Box(
                    modifier = Modifier
                        .size(46.dp)
                        .background(
                            color = if (isBookmarked) AntiqueGold else EmeraldSurfaceElevated,
                            shape = CircleShape,
                        ),
                    contentAlignment = Alignment.Center,
                ) {
                    Icon(
                        imageVector = idea.icon,
                        contentDescription = null,
                        tint = if (isBookmarked) OnGold else SoftGold,
                        modifier = Modifier.size(22.dp),
                    )
                }
                Spacer(modifier = Modifier.width(12.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = idea.title,
                        style = MaterialTheme.typography.titleMedium,
                        color = WarmIvory,
                    )
                    Surface(
                        color = EmeraldSurfaceElevated,
                        shape = RoundedCornerShape(50),
                        modifier = Modifier.padding(top = 4.dp),
                    ) {
                        Text(
                            text = idea.category,
                            style = MaterialTheme.typography.labelSmall,
                            color = SoftGold,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 2.dp),
                        )
                    }
                }
            }
            Spacer(modifier = Modifier.height(10.dp))
            Text(
                text = idea.description,
                style = MaterialTheme.typography.bodyMedium,
                color = SoftSageText,
            )
            Spacer(modifier = Modifier.height(10.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
            ) {
                Surface(
                    modifier = Modifier
                        .height(48.dp)
                        .testTag("bookmark_idea_${idea.id}")
                        .clip(RoundedCornerShape(50))
                        .clickable(onClick = onToggleBookmark),
                    shape = RoundedCornerShape(50),
                    color = if (isBookmarked) AntiqueGold else EmeraldSurfaceElevated,
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 16.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                    ) {
                        Icon(
                            imageVector = if (isBookmarked) Icons.Rounded.Bookmark else Icons.Outlined.BookmarkBorder,
                            contentDescription = null,
                            tint = if (isBookmarked) OnGold else SoftGold,
                            modifier = Modifier.size(18.dp),
                        )
                        Text(
                            text = stringResource(
                                if (isBookmarked) R.string.charity_bookmark_saved else R.string.charity_bookmark_add,
                            ),
                            style = MaterialTheme.typography.labelLarge,
                            color = if (isBookmarked) OnGold else WarmIvory,
                        )
                    }
                }

                IconButton(onClick = onShare) {
                    Icon(
                        imageVector = Icons.Rounded.Share,
                        contentDescription = stringResource(R.string.charity_share_cd),
                        tint = SoftGold,
                        modifier = Modifier.size(20.dp),
                    )
                }
            }
        }
    }
}

@Composable
private fun ResourceLinkRow(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    label: String,
    onClick: () -> Unit,
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(52.dp)
            .clip(MaterialTheme.shapes.small)
            .clickable(onClick = onClick)
            .padding(horizontal = 8.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween,
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier.weight(1f),
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = SoftGold,
                modifier = Modifier.size(20.dp),
            )
            Text(
                text = label,
                style = MaterialTheme.typography.titleSmall,
                color = WarmIvory,
            )
        }
        Icon(
            imageVector = Icons.AutoMirrored.Rounded.OpenInNew,
            contentDescription = null,
            tint = SoftSageText,
            modifier = Modifier.size(18.dp),
        )
    }
}
