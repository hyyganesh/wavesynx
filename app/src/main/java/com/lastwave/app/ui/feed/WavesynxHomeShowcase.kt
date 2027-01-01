package com.lastwave.app.ui.feed

import androidx.compose.animation.Crossfade
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.WindowInsetsSides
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
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.MusicNote
import androidx.compose.material.icons.rounded.Notifications
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.lastwave.app.R
import com.lastwave.app.data.feed.FeedData
import com.lastwave.app.data.music.HomeShelfItem
import com.lastwave.app.playback.PlayableTrack
import com.lastwave.app.playback.toPlayableTrack
import com.lastwave.app.ui.common.ArtworkImage
import com.lastwave.app.ui.home.ProfileAvatar
import com.lastwave.app.ui.theme.LayerBackdrop
import com.lastwave.app.ui.theme.LiquidGlassPreset
import com.lastwave.app.ui.theme.WavesynxGlassSurface
import com.lastwave.app.ui.theme.WavesynxWordmark

/**
 * Exact WAVESYNX Top Navigation Bar layout:
 * - TOP LEFT: Separate circular frosted-glass Notification button with electric-blue badge
 * - CENTER: Independent horizontally centered WAVESYNX wordmark (Silver + Electric Blue)
 * - TOP RIGHT: Separate circular glossy Profile icon with reflective glass border & custom photo
 */
@Composable
fun WavesynxHomeTopBar(
    avatarUrl: String?,
    unreadNotifications: Int = 1,
    onOpenNotifications: () -> Unit,
    onOpenProfile: () -> Unit,
    backdrop: LayerBackdrop? = null,
    modifier: Modifier = Modifier,
) {
    val notifInteraction = remember { MutableInteractionSource() }
    val notifPressed by notifInteraction.collectIsPressedAsState()
    val notifScale by animateFloatAsState(
        targetValue = if (notifPressed) 0.90f else 1f,
        animationSpec = spring(dampingRatio = Spring.DampingRatioMediumBouncy, stiffness = Spring.StiffnessMedium),
        label = "notifScale",
    )

    val profileInteraction = remember { MutableInteractionSource() }
    val profilePressed by profileInteraction.collectIsPressedAsState()
    val profileScale by animateFloatAsState(
        targetValue = if (profilePressed) 0.90f else 1f,
        animationSpec = spring(dampingRatio = Spring.DampingRatioMediumBouncy, stiffness = Spring.StiffnessMedium),
        label = "profileScale",
    )

    Box(
        modifier = modifier
            .fillMaxWidth()
            .windowInsetsPadding(WindowInsets.safeDrawing.only(WindowInsetsSides.Top + WindowInsetsSides.Horizontal))
            .padding(horizontal = 16.dp, vertical = 10.dp)
            .height(52.dp),
    ) {
        // < TOP LEFT > NOTIFICATION (separate circular glass element)
        WavesynxGlassSurface(
            modifier = Modifier
                .align(Alignment.CenterStart)
                .size(46.dp)
                .graphicsLayer {
                    scaleX = notifScale
                    scaleY = notifScale
                }
                .clickable(
                    interactionSource = notifInteraction,
                    indication = null,
                    onClick = onOpenNotifications,
                ),
            shape = CircleShape,
            backdrop = backdrop,
            preset = LiquidGlassPreset.Header,
            elevation = 8.dp,
            tintAlpha = 0.78f,
        ) {
            Icon(
                imageVector = Icons.Rounded.Notifications,
                contentDescription = "Notifications",
                tint = Color(0xFFEDF5FF),
                modifier = Modifier
                    .size(21.dp)
                    .align(Alignment.Center),
            )
            if (unreadNotifications > 0) {
                Box(
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .offset(x = (-6).dp, y = 6.dp)
                        .size(10.dp)
                        .clip(CircleShape)
                        .background(Color(0xFF5CA9FF))
                        .border(1.5.dp, Color(0xFF061326), CircleShape),
                )
            }
        }

        // < CENTER > WAVESYNX (independent exact horizontal center)
        WavesynxWordmark(
            fontSize = 19,
            color = Color(0xFF5CA9FF),
            modifier = Modifier.align(Alignment.Center),
        )

        // < TOP RIGHT > GLOSSY USER PROFILE (separate circular reflective glass element)
        WavesynxGlassSurface(
            modifier = Modifier
                .align(Alignment.CenterEnd)
                .size(46.dp)
                .graphicsLayer {
                    scaleX = profileScale
                    scaleY = profileScale
                }
                .clickable(
                    interactionSource = profileInteraction,
                    indication = null,
                    onClick = onOpenProfile,
                ),
            shape = CircleShape,
            backdrop = backdrop,
            preset = LiquidGlassPreset.Header,
            elevation = 10.dp,
            tintAlpha = 0.82f,
        ) {
            Crossfade(
                targetState = avatarUrl,
                modifier = Modifier
                    .fillMaxSize()
                    .padding(3.dp)
                    .clip(CircleShape),
                label = "profileAvatarFade",
            ) { url ->
                ProfileAvatar(
                    avatarUrl = url,
                    modifier = Modifier.fillMaxSize(),
                )
            }
            // Glossy top-arc reflective highlight
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .clip(CircleShape)
                    .background(
                        Brush.verticalGradient(
                            0f to Color.White.copy(alpha = 0.28f),
                            0.42f to Color.Transparent,
                            1f to Color(0xFF5CA9FF).copy(alpha = 0.14f),
                        ),
                    )
                    .border(
                        width = 1.dp,
                        brush = Brush.verticalGradient(
                            listOf(
                                Color.White.copy(alpha = 0.65f),
                                Color(0xFF5CA9FF).copy(alpha = 0.35f),
                            ),
                        ),
                        shape = CircleShape,
                    ),
            )
        }
    }
}

private data class ShowcaseCardModel(
    val id: String,
    val category: String,
    val title: String,
    val subtitle: String,
    val artworkUrl: String?,
    val secondaryAvatars: List<String>,
    val onClick: () -> Unit,
)

/**
 * Curated discovery showcase at the top of Home using real dynamic data:
 * 1. EXCLUSIVE PLAYLIST (large cinematic cards)
 * 2. BLAST TODAY (circular artwork + overlapping avatars)
 * 3. PLAYLIST OF THE DAY (curated artwork cards)
 */
@Composable
fun WavesynxDiscoveryShowcase(
    feedData: FeedData,
    quickDial: List<PlayableTrack>,
    onOpenFeedPlaylist: (String) -> Unit,
    onOpenAlbum: (title: String, artist: String, browseId: String?) -> Unit,
    onPlayTrack: (PlayableTrack) -> Unit,
) {
    val shelfItems = remember(feedData) {
        feedData.nativeShelves.flatMap { shelf ->
            shelf.items.map { shelf.title to it }
        }
    }

    val exclusiveCards = remember(feedData, shelfItems) {
        val fromMixes = feedData.mixes.mapNotNull { mix ->
            val vid = mix.seed.videoId.takeIf { it.isNotBlank() } ?: return@mapNotNull null
            ShowcaseCardModel(
                id = "mix_${mix.title}_$vid",
                category = "EXCLUSIVE PLAYLIST",
                title = mix.title,
                subtitle = mix.seed.artist.ifBlank { "Curated frequency mix" },
                artworkUrl = mix.seed.artworkUrl,
                secondaryAvatars = emptyList(),
                onClick = { onOpenFeedPlaylist("RDAMVM$vid") },
            )
        }
        val fromPlaylists = shelfItems.mapNotNull { (shelfTitle, item) ->
            when (item) {
                is HomeShelfItem.Playlist -> ShowcaseCardModel(
                    id = "excl_pl_${item.playlist.id}",
                    category = shelfTitle.uppercase(),
                    title = item.playlist.title,
                    subtitle = item.playlist.author?.takeIf { it.isNotBlank() } ?: "Featured collection",
                    artworkUrl = item.playlist.artworkUrl,
                    secondaryAvatars = emptyList(),
                    onClick = { onOpenFeedPlaylist(item.playlist.id) },
                )
                else -> null
            }
        }
        (fromMixes + fromPlaylists).distinctBy { it.id }.take(8)
    }

    val blastCards = remember(feedData, quickDial, shelfItems) {
        val avatars = (feedData.topArtists.mapNotNull { it.artworkUrl } +
            quickDial.mapNotNull { it.artworkUrl }).distinct()
        val fromPlaylists = shelfItems.mapNotNull { (shelfTitle, item) ->
            when (item) {
                is HomeShelfItem.Playlist -> ShowcaseCardModel(
                    id = "blast_pl_${item.playlist.id}",
                    category = shelfTitle.uppercase(),
                    title = item.playlist.title,
                    subtitle = item.playlist.author?.takeIf { it.isNotBlank() } ?: "Trending now",
                    artworkUrl = item.playlist.artworkUrl,
                    secondaryAvatars = avatars.take(3),
                    onClick = { onOpenFeedPlaylist(item.playlist.id) },
                )
                else -> null
            }
        }
        val fromQuickDial = quickDial.take(6).map { track ->
            ShowcaseCardModel(
                id = "blast_tr_${track.videoId ?: track.title}",
                category = "QUICK PICK",
                title = track.title,
                subtitle = track.artist,
                artworkUrl = track.artworkUrl,
                secondaryAvatars = avatars.take(3),
                onClick = { onPlayTrack(track) },
            )
        }
        (fromPlaylists + fromQuickDial).distinctBy { it.id }.take(10)
    }

    val playlistOfDayCards = remember(feedData, shelfItems) {
        val fromFresh = feedData.freshFinds.map { track ->
            ShowcaseCardModel(
                id = "pod_ff_${track.videoId}_${track.title}",
                category = "Song",
                title = track.title,
                subtitle = track.artist,
                artworkUrl = track.artworkUrl,
                secondaryAvatars = emptyList(),
                onClick = { onPlayTrack(track.toPlayableTrack()) },
            )
        }
        val fromShelves = shelfItems.mapNotNull { (_, item) ->
            when (item) {
                is HomeShelfItem.Playlist -> ShowcaseCardModel(
                    id = "pod_pl_${item.playlist.id}",
                    category = if (item.itemType == "album") "Album" else "Playlist",
                    title = item.playlist.title,
                    subtitle = item.playlist.author?.takeIf { it.isNotBlank() } ?: "Curated for you",
                    artworkUrl = item.playlist.artworkUrl,
                    secondaryAvatars = emptyList(),
                    onClick = { onOpenFeedPlaylist(item.playlist.id) },
                )
                else -> null
            }
        }
        (fromFresh + fromShelves).distinctBy { it.id }.take(10)
    }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 6.dp, bottom = 8.dp),
        verticalArrangement = Arrangement.spacedBy(20.dp),
    ) {
        if (exclusiveCards.isNotEmpty()) {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Text(
                    text = stringResource(R.string.home_exclusive_playlist),
                    style = MaterialTheme.typography.labelMedium.copy(
                        letterSpacing = 1.2.sp,
                        fontWeight = FontWeight.SemiBold,
                    ),
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(horizontal = 20.dp),
                )
                LazyRow(
                    contentPadding = PaddingValues(horizontal = 20.dp),
                    horizontalArrangement = Arrangement.spacedBy(14.dp),
                ) {
                    items(exclusiveCards, key = { it.id }) { card ->
                        ExclusiveCinematicCard(card = card)
                    }
                }
            }
        }

        if (blastCards.isNotEmpty()) {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Text(
                    text = stringResource(R.string.home_blast_today),
                    style = MaterialTheme.typography.titleSmall.copy(
                        letterSpacing = 0.8.sp,
                        fontWeight = FontWeight.ExtraBold,
                    ),
                    color = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.padding(horizontal = 20.dp),
                )
                LazyRow(
                    contentPadding = PaddingValues(horizontal = 20.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                ) {
                    items(blastCards, key = { it.id }) { card ->
                        BlastTodayCard(card = card)
                    }
                }
            }
        }

        if (playlistOfDayCards.isNotEmpty()) {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Text(
                    text = stringResource(R.string.home_playlist_of_the_day),
                    style = MaterialTheme.typography.titleSmall.copy(
                        letterSpacing = 0.8.sp,
                        fontWeight = FontWeight.ExtraBold,
                    ),
                    color = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.padding(horizontal = 20.dp),
                )
                LazyRow(
                    contentPadding = PaddingValues(horizontal = 20.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                ) {
                    items(playlistOfDayCards, key = { it.id }) { card ->
                        PlaylistOfDayCard(card = card)
                    }
                }
            }
        }
    }
}

@Composable
private fun ExclusiveCinematicCard(card: ShowcaseCardModel) {
    Column(
        modifier = Modifier
            .width(276.dp)
            .clickable(onClick = card.onClick),
        verticalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        Column(modifier = Modifier.padding(horizontal = 2.dp)) {
            Text(
                text = card.title,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurface,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
            Text(
                text = card.subtitle,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
        }
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(162.dp)
                .shadow(10.dp, RoundedCornerShape(24.dp), ambientColor = Color.Black.copy(alpha = 0.14f))
                .clip(RoundedCornerShape(24.dp))
                .background(MaterialTheme.colorScheme.surfaceContainerHigh),
        ) {
            ArtworkImage(
                name = card.title,
                artist = card.subtitle,
                embeddedUrl = card.artworkUrl,
                fallbackIcon = Icons.Rounded.MusicNote,
                modifier = Modifier.fillMaxSize(),
            )
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        Brush.verticalGradient(
                            0f to Color.Black.copy(alpha = 0.15f),
                            0.5f to Color.Transparent,
                            1f to Color.Black.copy(alpha = 0.65f),
                        ),
                    ),
            )
            Text(
                text = card.title,
                style = MaterialTheme.typography.labelLarge,
                fontWeight = FontWeight.SemiBold,
                color = Color.White,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier
                    .align(Alignment.TopStart)
                    .padding(14.dp),
            )
            Text(
                text = card.subtitle,
                style = MaterialTheme.typography.bodySmall,
                color = Color.White.copy(alpha = 0.88f),
                maxLines = 2,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier
                    .align(Alignment.BottomStart)
                    .padding(start = 14.dp, end = 64.dp, bottom = 14.dp),
            )
            Box(
                modifier = Modifier
                    .align(Alignment.BottomEnd)
                    .padding(12.dp)
                    .size(40.dp)
                    .clip(CircleShape)
                    .background(Color.White.copy(alpha = 0.24f))
                    .border(1.dp, Color.White.copy(alpha = 0.45f), CircleShape),
                contentAlignment = Alignment.Center,
            ) {
                Icon(
                    imageVector = Icons.Rounded.PlayArrow,
                    contentDescription = "Play",
                    tint = Color.White,
                    modifier = Modifier.size(22.dp),
                )
            }
        }
    }
}

@Composable
private fun BlastTodayCard(card: ShowcaseCardModel) {
    Surface(
        shape = RoundedCornerShape(24.dp),
        color = MaterialTheme.colorScheme.surfaceContainer,
        modifier = Modifier
            .width(172.dp)
            .clickable(onClick = card.onClick),
    ) {
        Column(
            modifier = Modifier.padding(14.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Box(
                modifier = Modifier.size(104.dp),
                contentAlignment = Alignment.Center,
            ) {
                Box(
                    modifier = Modifier
                        .size(92.dp)
                        .shadow(6.dp, CircleShape, ambientColor = Color.Black.copy(alpha = 0.14f))
                        .clip(CircleShape)
                        .background(MaterialTheme.colorScheme.surfaceContainerHigh),
                ) {
                    ArtworkImage(
                        name = card.title,
                        artist = card.subtitle,
                        embeddedUrl = card.artworkUrl,
                        fallbackIcon = Icons.Rounded.MusicNote,
                        modifier = Modifier.fillMaxSize(),
                    )
                }
                if (card.secondaryAvatars.isNotEmpty()) {
                    Row(
                        modifier = Modifier.align(Alignment.BottomEnd),
                        horizontalArrangement = Arrangement.spacedBy((-8).dp),
                    ) {
                        card.secondaryAvatars.take(2).forEach { avatarUrl ->
                            AsyncImage(
                                model = avatarUrl,
                                contentDescription = null,
                                contentScale = ContentScale.Crop,
                                modifier = Modifier
                                    .size(26.dp)
                                    .clip(CircleShape)
                                    .border(1.5.dp, MaterialTheme.colorScheme.surface, CircleShape),
                            )
                        }
                    }
                }
            }
            Spacer(Modifier.height(10.dp))
            Text(
                text = card.category,
                style = MaterialTheme.typography.labelSmall.copy(letterSpacing = 0.8.sp),
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
            Spacer(Modifier.height(2.dp))
            Text(
                text = card.title,
                style = MaterialTheme.typography.titleSmall,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurface,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
            Text(
                text = card.subtitle,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
        }
    }
}

@Composable
private fun PlaylistOfDayCard(card: ShowcaseCardModel) {
    Column(
        modifier = Modifier
            .width(164.dp)
            .clickable(onClick = card.onClick),
        verticalArrangement = Arrangement.spacedBy(6.dp),
    ) {
        Box(
            modifier = Modifier
                .size(164.dp)
                .shadow(8.dp, RoundedCornerShape(22.dp), ambientColor = Color.Black.copy(alpha = 0.12f))
                .clip(RoundedCornerShape(22.dp))
                .background(MaterialTheme.colorScheme.surfaceContainerHigh),
        ) {
            ArtworkImage(
                name = card.title,
                artist = card.subtitle,
                embeddedUrl = card.artworkUrl,
                fallbackIcon = Icons.Rounded.MusicNote,
                modifier = Modifier.fillMaxSize(),
            )
            Surface(
                shape = CircleShape,
                color = Color.Black.copy(alpha = 0.42f),
                modifier = Modifier
                    .align(Alignment.TopStart)
                    .padding(10.dp),
            ) {
                Text(
                    text = card.category,
                    style = MaterialTheme.typography.labelSmall,
                    color = Color.White,
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                )
            }
        }
        Text(
            text = card.title,
            style = MaterialTheme.typography.titleSmall,
            fontWeight = FontWeight.SemiBold,
            color = MaterialTheme.colorScheme.onSurface,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
        )
        Text(
            text = card.subtitle,
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
        )
    }
}
