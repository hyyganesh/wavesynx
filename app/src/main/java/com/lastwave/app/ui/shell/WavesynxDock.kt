package com.lastwave.app.ui.shell

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.WindowInsetsSides
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.only
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.PlaylistPlay
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.Album
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Diamond
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.Layers
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.lastwave.app.R
import com.lastwave.app.ui.theme.LayerBackdrop
import com.lastwave.app.ui.theme.LiquidGlassPreset
import com.lastwave.app.ui.theme.LocalIsDarkTheme
import com.lastwave.app.ui.theme.WavesynxGlassSurface

/**
 * Three-part floating Liquid Glass navigation dock:
 * - Left: Separate circular Home glass button.
 * - Center: Wide frosted glass capsule with 3 evenly spaced icons that morphs
 *   smoothly between Dock A (Home: Library / Create / Premium) and
 *   Dock B (Library/Music: Library / Create / Now Playing).
 * - Right: Separate circular Search glass button.
 */
@Composable
internal fun WavesynxThreePartDock(
    selectedTab: MainTab,
    isLibraryMode: Boolean,
    hasActiveTrack: Boolean,
    backdrop: LayerBackdrop?,
    onSelectHome: () -> Unit,
    onSelectLibrary: () -> Unit,
    onSelectSearch: () -> Unit,
    onOpenCreate: () -> Unit,
    onOpenPremium: () -> Unit,
    onOpenNowPlaying: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val isDark = LocalIsDarkTheme.current
    val activeBlue = MaterialTheme.colorScheme.primary
    val inactiveIconTint = if (isDark) Color.White.copy(alpha = 0.88f) else Color(0xFF1F2937).copy(alpha = 0.72f)

    // Dock A is wider than Dock B and morphs smoothly with spring physics.
    val centerWidth by animateDpAsState(
        targetValue = if (isLibraryMode) 172.dp else 184.dp,
        animationSpec = spring(
            dampingRatio = Spring.DampingRatioLowBouncy,
            stiffness = Spring.StiffnessMediumLow,
        ),
        label = "dockCenterWidth",
    )

    Row(
        modifier = modifier
            .fillMaxWidth()
            .windowInsetsPadding(WindowInsets.safeDrawing.only(WindowInsetsSides.Bottom + WindowInsetsSides.Horizontal))
            .padding(bottom = 14.dp, start = 16.dp, end = 16.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp, Alignment.CenterHorizontally),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        // 1. LEFT ELEMENT — Independent circular Home glass button
        DockCircleButton(
            icon = Icons.Rounded.Home,
            contentDescription = stringResource(R.string.nav_feed),
            selected = selectedTab == MainTab.FEED,
            activeTint = activeBlue,
            inactiveTint = inactiveIconTint,
            backdrop = backdrop,
            onClick = onSelectHome,
        )

        // 2. CENTER ELEMENT — Independent frosted glass capsule (morphs Dock A <-> Dock B)
        WavesynxGlassSurface(
            modifier = Modifier
                .width(centerWidth)
                .height(56.dp),
            shape = RoundedCornerShape(28.dp),
            backdrop = backdrop,
            preset = LiquidGlassPreset.BottomNavigation,
            elevation = 12.dp,
        ) {
            val activeSlotIndex = when {
                !isLibraryMode && selectedTab == MainTab.PLAYLISTS -> 0
                isLibraryMode && selectedTab == MainTab.PLAYLISTS -> 0
                isLibraryMode && hasActiveTrack -> 2
                else -> -1
            }
            val indicatorSlotOffset by animateDpAsState(
                targetValue = when (activeSlotIndex) {
                    0 -> (-48).dp
                    2 -> 48.dp
                    else -> 0.dp
                },
                animationSpec = spring(
                    dampingRatio = Spring.DampingRatioLowBouncy,
                    stiffness = Spring.StiffnessMediumLow,
                ),
                label = "dockCapsuleActiveIndicator",
            )
            if (activeSlotIndex >= 0) {
                Box(
                    modifier = Modifier
                        .align(Alignment.Center)
                        .graphicsLayer { translationX = indicatorSlotOffset.toPx() }
                        .size(42.dp)
                        .clip(CircleShape)
                        .background(activeBlue.copy(alpha = 0.16f)),
                )
            }
            AnimatedContent(
                targetState = isLibraryMode,
                transitionSpec = {
                    (fadeIn() + scaleIn(initialScale = 0.9f)) togetherWith (fadeOut() + scaleOut(targetScale = 0.9f))
                },
                modifier = Modifier.align(Alignment.Center),
                label = "dockCenterMorph",
            ) { libraryDock ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .fillMaxHeight()
                        .padding(horizontal = 10.dp),
                    horizontalArrangement = Arrangement.SpaceEvenly,
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    if (!libraryDock) {
                        // DOCK A (HOME): Library | Create (+) | Premium (Diamond)
                        DockCapsuleIconButton(
                            icon = Icons.AutoMirrored.Rounded.PlaylistPlay,
                            contentDescription = stringResource(R.string.nav_playlists),
                            selected = selectedTab == MainTab.PLAYLISTS,
                            activeTint = activeBlue,
                            inactiveTint = inactiveIconTint,
                            onClick = onSelectLibrary,
                        )
                        DockCreatePillButton(
                            icon = Icons.Rounded.Add,
                            contentDescription = stringResource(R.string.nav_create),
                            tint = Color(0xFF0A1428),
                            onClick = onOpenCreate,
                        )
                        DockCapsuleIconButton(
                            icon = Icons.Rounded.Diamond,
                            contentDescription = stringResource(R.string.nav_premium),
                            selected = false,
                            activeTint = activeBlue,
                            inactiveTint = inactiveIconTint,
                            onClick = onOpenPremium,
                        )
                    } else {
                        // DOCK B (LIBRARY / MUSIC): Library (Layers) | Create (Sparkle) | Now Playing (Vinyl)
                        DockCapsuleIconButton(
                            icon = Icons.Rounded.Layers,
                            contentDescription = stringResource(R.string.nav_playlists),
                            selected = selectedTab == MainTab.PLAYLISTS,
                            activeTint = activeBlue,
                            inactiveTint = inactiveIconTint,
                            onClick = onSelectLibrary,
                        )
                        DockCreatePillButton(
                            icon = Icons.Rounded.AutoAwesome,
                            contentDescription = stringResource(R.string.nav_create),
                            tint = activeBlue,
                            onClick = onOpenCreate,
                        )
                        DockCapsuleIconButton(
                            icon = Icons.Rounded.Album,
                            contentDescription = stringResource(R.string.nav_now_playing),
                            selected = hasActiveTrack,
                            activeTint = activeBlue,
                            inactiveTint = inactiveIconTint,
                            onClick = onOpenNowPlaying,
                        )
                    }
                }
            }
        }

        // 3. RIGHT ELEMENT — Independent circular Search glass button
        DockCircleButton(
            icon = Icons.Rounded.Search,
            contentDescription = stringResource(R.string.nav_search),
            selected = selectedTab == MainTab.STATS,
            activeTint = activeBlue,
            inactiveTint = inactiveIconTint,
            backdrop = backdrop,
            onClick = onSelectSearch,
        )
    }
}

@Composable
private fun DockCircleButton(
    icon: ImageVector,
    contentDescription: String,
    selected: Boolean,
    activeTint: Color,
    inactiveTint: Color,
    backdrop: LayerBackdrop?,
    onClick: () -> Unit,
) {
    val haptic = LocalHapticFeedback.current
    val interactionSource = remember { MutableInteractionSource() }
    val pressed by interactionSource.collectIsPressedAsState()
    val scale by animateFloatAsState(
        targetValue = if (pressed) 0.90f else 1f,
        animationSpec = spring(dampingRatio = Spring.DampingRatioMediumBouncy, stiffness = Spring.StiffnessMedium),
        label = "circleScale",
    )
    val tint by animateColorAsState(
        targetValue = if (selected) activeTint else inactiveTint,
        label = "circleTint",
    )

    WavesynxGlassSurface(
        modifier = Modifier
            .size(56.dp)
            .graphicsLayer {
                scaleX = scale
                scaleY = scale
            }
            .clickable(
                interactionSource = interactionSource,
                indication = null,
                onClick = {
                    haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                    onClick()
                },
            ),
        shape = CircleShape,
        backdrop = backdrop,
        preset = LiquidGlassPreset.BottomNavigation,
        elevation = 12.dp,
    ) {
        Box(
            modifier = Modifier
                .size(42.dp)
                .align(Alignment.Center)
                .clip(CircleShape)
                .background(if (selected) activeTint.copy(alpha = 0.14f) else Color.Transparent),
            contentAlignment = Alignment.Center,
        ) {
            Icon(
                imageVector = icon,
                contentDescription = contentDescription,
                tint = tint,
                modifier = Modifier.size(24.dp),
            )
        }
    }
}

@Composable
private fun DockCapsuleIconButton(
    icon: ImageVector,
    contentDescription: String,
    selected: Boolean,
    activeTint: Color,
    inactiveTint: Color,
    onClick: () -> Unit,
) {
    val haptic = LocalHapticFeedback.current
    val interactionSource = remember { MutableInteractionSource() }
    val pressed by interactionSource.collectIsPressedAsState()
    val scale by animateFloatAsState(
        targetValue = if (pressed) 0.88f else 1f,
        animationSpec = spring(dampingRatio = Spring.DampingRatioMediumBouncy, stiffness = Spring.StiffnessMedium),
        label = "capsuleIconScale",
    )
    val tint by animateColorAsState(
        targetValue = if (selected) activeTint else inactiveTint,
        label = "capsuleIconTint",
    )

    Box(
        modifier = Modifier
            .size(42.dp)
            .graphicsLayer {
                scaleX = scale
                scaleY = scale
            }
            .clip(CircleShape)
            .background(if (selected) activeTint.copy(alpha = 0.12f) else Color.Transparent)
            .clickable(
                interactionSource = interactionSource,
                indication = null,
                onClick = {
                    haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                    onClick()
                },
            ),
        contentAlignment = Alignment.Center,
    ) {
        Icon(
            imageVector = icon,
            contentDescription = contentDescription,
            tint = tint,
            modifier = Modifier.size(22.dp),
        )
    }
}

@Composable
private fun DockCreatePillButton(
    icon: ImageVector,
    contentDescription: String,
    tint: Color,
    onClick: () -> Unit,
) {
    val haptic = LocalHapticFeedback.current
    val interactionSource = remember { MutableInteractionSource() }
    val pressed by interactionSource.collectIsPressedAsState()
    val scale by animateFloatAsState(
        targetValue = if (pressed) 0.88f else 1f,
        animationSpec = spring(dampingRatio = Spring.DampingRatioMediumBouncy, stiffness = Spring.StiffnessMedium),
        label = "createPillScale",
    )

    Box(
        modifier = Modifier
            .size(40.dp)
            .graphicsLayer {
                scaleX = scale
                scaleY = scale
            }
            .shadow(4.dp, CircleShape, ambientColor = Color.Black.copy(alpha = 0.18f))
            .clip(CircleShape)
            .background(Color.White)
            .clickable(
                interactionSource = interactionSource,
                indication = null,
                onClick = {
                    haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                    onClick()
                },
            ),
        contentAlignment = Alignment.Center,
    ) {
        Icon(
            imageVector = icon,
            contentDescription = contentDescription,
            tint = tint,
            modifier = Modifier.size(22.dp),
        )
    }
}
