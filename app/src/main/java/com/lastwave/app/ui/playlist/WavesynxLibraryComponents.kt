package com.lastwave.app.ui.playlist

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.WindowInsetsSides
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.only
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ViewList
import androidx.compose.material.icons.rounded.Album
import androidx.compose.material.icons.rounded.Clear
import androidx.compose.material.icons.rounded.GridView
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.SwapVert
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import com.lastwave.app.R
import com.lastwave.app.data.playlist.SavedLibraryCollections.SavedLibraryAlbum
import com.lastwave.app.ui.common.ArtworkImage
import com.lastwave.app.ui.theme.LayerBackdrop
import com.lastwave.app.ui.theme.LiquidGlassPreset
import com.lastwave.app.ui.theme.LocalIsDarkTheme
import com.lastwave.app.ui.theme.WavesynxGlassSurface
import kotlin.math.roundToInt

/**
 * Library top bar matching the reference design:
 * - Left: Sorting icon
 * - Center: Interactive Liquid Glass segmented selector (Albums | Playlists)
 * - Right: Grid / List toggle
 */
@Composable
fun WavesynxLibraryHeader(
    pagerPosition: Float,
    isGridLayout: Boolean,
    sortMode: PlaylistSortMode,
    onSelectTab: (Int) -> Unit,
    onToggleLayout: () -> Unit,
    onSelectSortMode: (PlaylistSortMode) -> Unit,
    backdrop: LayerBackdrop? = null,
    modifier: Modifier = Modifier,
) {
    var sortExpanded by remember { mutableStateOf(false) }

    Row(
        modifier = modifier
            .fillMaxWidth()
            .windowInsetsPadding(WindowInsets.safeDrawing.only(WindowInsetsSides.Top + WindowInsetsSides.Horizontal))
            .padding(horizontal = 16.dp, vertical = 10.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween,
    ) {
        // Left: Sorting icon
        Box {
            WavesynxGlassSurface(
                modifier = Modifier
                    .size(44.dp)
                    .clickable { sortExpanded = true },
                shape = CircleShape,
                backdrop = backdrop,
                preset = LiquidGlassPreset.Header,
                elevation = 4.dp,
            ) {
                Icon(
                    imageVector = Icons.Rounded.SwapVert,
                    contentDescription = "Sort",
                    tint = MaterialTheme.colorScheme.onSurface,
                    modifier = Modifier
                        .size(20.dp)
                        .align(Alignment.Center),
                )
            }
            DropdownMenu(
                expanded = sortExpanded,
                onDismissRequest = { sortExpanded = false },
            ) {
                PlaylistSortMode.entries.forEach { mode ->
                    val label = when (mode) {
                        PlaylistSortMode.DATE_DESC -> stringResource(R.string.pl_sort_newest)
                        PlaylistSortMode.DATE_ASC -> stringResource(R.string.pl_sort_oldest)
                        PlaylistSortMode.NAME -> stringResource(R.string.pl_sort_name)
                        PlaylistSortMode.TRACK_COUNT -> stringResource(R.string.pl_sort_track_count)
                    }
                    DropdownMenuItem(
                        text = {
                            Text(
                                text = label,
                                fontWeight = if (mode == sortMode) FontWeight.Bold else FontWeight.Normal,
                                color = if (mode == sortMode) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurface,
                            )
                        },
                        onClick = {
                            sortExpanded = false
                            onSelectSortMode(mode)
                        },
                    )
                }
            }
        }

        // Center: Liquid Glass segmented selector (Albums | Playlists)
        LiquidGlassSegmentedSelector(
            labels = listOf(
                stringResource(R.string.library_albums),
                stringResource(R.string.library_playlists),
            ),
            pagerPosition = pagerPosition,
            onSelect = onSelectTab,
            backdrop = backdrop,
        )

        // Right: Grid / List toggle
        WavesynxGlassSurface(
            modifier = Modifier
                .size(44.dp)
                .clickable(onClick = onToggleLayout),
            shape = CircleShape,
            backdrop = backdrop,
            preset = LiquidGlassPreset.Header,
            elevation = 4.dp,
        ) {
            Icon(
                imageVector = if (isGridLayout) Icons.AutoMirrored.Rounded.ViewList else Icons.Rounded.GridView,
                contentDescription = if (isGridLayout) "List view" else "Grid view",
                tint = MaterialTheme.colorScheme.onSurface,
                modifier = Modifier
                    .size(20.dp)
                    .align(Alignment.Center),
            )
        }
    }
}

/**
 * Frosted Liquid Glass segmented capsule with a floating selected-state bubble
 * that tracks the user's finger interactively during horizontal swipes.
 */
@Composable
fun LiquidGlassSegmentedSelector(
    labels: List<String>,
    pagerPosition: Float,
    onSelect: (Int) -> Unit,
    backdrop: LayerBackdrop? = null,
    modifier: Modifier = Modifier,
) {
    val haptic = LocalHapticFeedback.current
    val isDark = LocalIsDarkTheme.current
    val clampedPos = pagerPosition.coerceIn(0f, (labels.size - 1).coerceAtLeast(0).toFloat())

    WavesynxGlassSurface(
        modifier = modifier
            .width(214.dp)
            .height(44.dp),
        shape = RoundedCornerShape(22.dp),
        backdrop = backdrop,
        preset = LiquidGlassPreset.Header,
        elevation = 6.dp,
        tintAlpha = if (isDark) 0.65f else 0.72f,
    ) {
        BoxWithConstraints(
            modifier = Modifier
                .fillMaxSize()
                .padding(4.dp),
        ) {
            val segmentWidth = maxWidth / labels.size.coerceAtLeast(1)
            val bubbleShape = RoundedCornerShape(18.dp)
            val bubbleColor = if (isDark) Color.White.copy(alpha = 0.18f) else Color.White.copy(alpha = 0.94f)
            val bubbleBorder = if (isDark) {
                Brush.verticalGradient(listOf(Color.White.copy(alpha = 0.35f), Color.White.copy(alpha = 0.12f)))
            } else {
                Brush.verticalGradient(listOf(Color.White, Color.White.copy(alpha = 0.7f)))
            }

            // Floating selected-state bubble following finger position
            Box(
                modifier = Modifier
                    .offset {
                        IntOffset(
                            x = (clampedPos * segmentWidth.toPx()).roundToInt(),
                            y = 0,
                        )
                    }
                    .width(segmentWidth)
                    .fillMaxHeight()
                    .shadow(
                        elevation = 4.dp,
                        shape = bubbleShape,
                        ambientColor = Color.Black.copy(alpha = 0.12f),
                    )
                    .clip(bubbleShape)
                    .background(bubbleColor)
                    .border(1.dp, bubbleBorder, bubbleShape),
            )

            Row(modifier = Modifier.fillMaxSize()) {
                labels.forEachIndexed { index, label ->
                    val distance = kotlin.math.abs(clampedPos - index).coerceIn(0f, 1f)
                    val isSelected = distance < 0.5f
                    val textColor by animateColorAsState(
                        targetValue = MaterialTheme.colorScheme.onSurface.copy(
                            alpha = 1f - distance * 0.45f,
                        ),
                        label = "segText_$index",
                    )
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .fillMaxHeight()
                            .clip(bubbleShape)
                            .clickable(
                                interactionSource = remember(index) { MutableInteractionSource() },
                                indication = null,
                                onClick = {
                                    haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                                    onSelect(index)
                                },
                            ),
                        contentAlignment = Alignment.Center,
                    ) {
                        Text(
                            text = label,
                            style = MaterialTheme.typography.labelLarge,
                            fontWeight = if (isSelected) FontWeight.SemiBold else FontWeight.Medium,
                            color = textColor,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun WavesynxLibrarySearchBar(
    query: String,
    onQueryChange: (String) -> Unit,
    backdrop: LayerBackdrop? = null,
    modifier: Modifier = Modifier,
) {
    WavesynxGlassSurface(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 24.dp, vertical = 4.dp)
            .height(46.dp),
        shape = RoundedCornerShape(23.dp),
        backdrop = backdrop,
        preset = LiquidGlassPreset.Header,
        elevation = 4.dp,
        tintAlpha = 0.85f,
    ) {
        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 16.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Icon(
                imageVector = Icons.Rounded.Search,
                contentDescription = stringResource(R.string.wave_widget_search),
                tint = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.size(18.dp),
            )
            Spacer(Modifier.width(10.dp))
            Box(
                modifier = Modifier.weight(1f),
                contentAlignment = Alignment.CenterStart,
            ) {
                if (query.isEmpty()) {
                    Text(
                        text = stringResource(R.string.library_search_hint),
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.75f),
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                    )
                }
                BasicTextField(
                    value = query,
                    onValueChange = onQueryChange,
                    singleLine = true,
                    textStyle = MaterialTheme.typography.bodyMedium.copy(
                        color = MaterialTheme.colorScheme.onSurface,
                    ),
                    cursorBrush = SolidColor(MaterialTheme.colorScheme.primary),
                    modifier = Modifier.fillMaxWidth(),
                )
            }
            if (query.isNotEmpty()) {
                IconButton(
                    onClick = { onQueryChange("") },
                    modifier = Modifier.size(28.dp),
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Clear,
                        contentDescription = stringResource(R.string.search_clear_cd),
                        tint = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.size(16.dp),
                    )
                }
            }
        }
    }
}

@Composable
fun WavesynxAlbumsContent(
    albums: List<SavedLibraryAlbum>,
    isGridLayout: Boolean,
    bottomPadding: PaddingValues,
    onOpenAlbum: (SavedLibraryAlbum) -> Unit,
) {
    if (albums.isEmpty()) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(bottomPadding),
            contentAlignment = Alignment.Center,
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(10.dp),
                modifier = Modifier.padding(32.dp),
            ) {
                Icon(
                    imageVector = Icons.Rounded.Album,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.5f),
                    modifier = Modifier.size(48.dp),
                )
                Text(
                    text = stringResource(R.string.library_albums),
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold,
                    color = MaterialTheme.colorScheme.onSurface,
                )
                Text(
                    text = stringResource(R.string.wave_widget_no_recent),
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
        }
        return
    }

    if (isGridLayout) {
        LazyVerticalGrid(
            columns = GridCells.Fixed(3),
            contentPadding = PaddingValues(
                start = 16.dp,
                end = 16.dp,
                top = 10.dp,
                bottom = bottomPadding.calculateBottomPadding(),
            ),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
            modifier = Modifier.fillMaxSize(),
        ) {
            items(albums, key = { "${it.title}|${it.artist}|${it.browseId.orEmpty()}" }) { album ->
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { onOpenAlbum(album) },
                    verticalArrangement = Arrangement.spacedBy(6.dp),
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .aspectRatio(1f)
                            .shadow(6.dp, RoundedCornerShape(16.dp), ambientColor = Color.Black.copy(alpha = 0.12f))
                            .clip(RoundedCornerShape(16.dp))
                            .background(MaterialTheme.colorScheme.surfaceContainerHigh),
                    ) {
                        ArtworkImage(
                            name = album.title,
                            artist = album.artist,
                            embeddedUrl = album.artworkUrl,
                            fallbackIcon = Icons.Rounded.Album,
                            modifier = Modifier.fillMaxSize(),
                        )
                    }
                    Text(
                        text = album.title,
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.SemiBold,
                        color = MaterialTheme.colorScheme.onSurface,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                    )
                    Text(
                        text = album.artist,
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                    )
                }
            }
        }
    } else {
        LazyColumn(
            contentPadding = PaddingValues(
                start = 16.dp,
                end = 16.dp,
                top = 8.dp,
                bottom = bottomPadding.calculateBottomPadding(),
            ),
            verticalArrangement = Arrangement.spacedBy(8.dp),
            modifier = Modifier.fillMaxSize(),
        ) {
            items(albums, key = { "${it.title}|${it.artist}|${it.browseId.orEmpty()}" }) { album ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(16.dp))
                        .background(MaterialTheme.colorScheme.surfaceContainer.copy(alpha = 0.65f))
                        .clickable { onOpenAlbum(album) }
                        .padding(10.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                ) {
                    Box(
                        modifier = Modifier
                            .size(56.dp)
                            .clip(RoundedCornerShape(12.dp))
                            .background(MaterialTheme.colorScheme.surfaceContainerHigh),
                    ) {
                        ArtworkImage(
                            name = album.title,
                            artist = album.artist,
                            embeddedUrl = album.artworkUrl,
                            fallbackIcon = Icons.Rounded.Album,
                            modifier = Modifier.fillMaxSize(),
                        )
                    }
                    Column(Modifier.weight(1f)) {
                        Text(
                            text = album.title,
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.SemiBold,
                            color = MaterialTheme.colorScheme.onSurface,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                        )
                        Text(
                            text = album.artist,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                        )
                    }
                }
            }
        }
    }
}
