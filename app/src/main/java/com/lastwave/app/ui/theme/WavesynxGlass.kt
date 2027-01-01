package com.lastwave.app.ui.theme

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
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.CornerBasedShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material.icons.rounded.ErrorOutline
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
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

/**
 * Distinctive minimalist luxury WAVESYNX wordmark used across headers and branding.
 */
@Composable
fun WavesynxWordmark(
    modifier: Modifier = Modifier,
    color: Color = MaterialTheme.colorScheme.primary,
    fontSize: Int = 20,
) {
    Text(
        text = "WAVESYNX",
        modifier = modifier,
        style = MaterialTheme.typography.titleLarge.copy(
            fontSize = fontSize.sp,
            letterSpacing = 2.6.sp,
            fontWeight = FontWeight.ExtraBold,
            brush = Brush.linearGradient(
                listOf(
                    Color(0xFFEDF5FF),
                    Color(0xFFC5D2DF),
                    color,
                ),
            ),
        ),
        maxLines = 1,
    )
}

/**
 * Frosted Liquid Glass surface with translucent background, fine specular border,
 * soft ambient shadow, and optional Kyant backdrop blur when available.
 */
@Composable
fun WavesynxGlassSurface(
    modifier: Modifier = Modifier,
    shape: CornerBasedShape = RoundedCornerShape(28.dp),
    backdrop: LayerBackdrop? = null,
    preset: LiquidGlassPreset = LiquidGlassPreset.BottomNavigation,
    elevation: Dp = 10.dp,
    tintAlpha: Float? = null,
    content: @Composable BoxScope.() -> Unit,
) {
    val isDark = LocalIsDarkTheme.current
    val useGlass = LocalLiquidGlass.current && backdrop != null && isLiquidGlassBackdropSupported()
    val baseFill = if (isDark) {
        Color(0xFF091A31).copy(alpha = tintAlpha ?: 0.72f)
    } else {
        Color.White.copy(alpha = tintAlpha ?: 0.76f)
    }
    val borderBrush = remember(isDark) {
        if (isDark) {
            Brush.verticalGradient(
                0f to Color.White.copy(alpha = 0.28f),
                0.5f to Color.White.copy(alpha = 0.10f),
                1f to Color.White.copy(alpha = 0.18f),
            )
        } else {
            Brush.verticalGradient(
                0f to Color.White.copy(alpha = 0.95f),
                0.5f to Color.White.copy(alpha = 0.55f),
                1f to Color.White.copy(alpha = 0.80f),
            )
        }
    }

    Box(
        modifier = modifier
            .shadow(
                elevation = elevation,
                shape = shape,
                ambientColor = Color.Black.copy(alpha = if (isDark) 0.45f else 0.14f),
                spotColor = Color.Black.copy(alpha = if (isDark) 0.45f else 0.14f),
            )
            .clip(shape)
            .then(
                if (useGlass) {
                    Modifier.liquidGlassChrome(
                        shape = shape,
                        enabled = true,
                        preset = preset,
                        backdrop = backdrop,
                    )
                } else {
                    Modifier.background(baseFill, shape)
                },
            )
            .border(width = 1.dp, brush = borderBrush, shape = shape),
        content = content,
    )
}

sealed interface LiquidActionState {
    data object Idle : LiquidActionState
    data class InProgress(val progress: Float, val label: String = "") : LiquidActionState
    data object Completed : LiquidActionState
    data class Failed(val message: String = "") : LiquidActionState
}

/**
 * Liquid Glass morphing action capsule for Download and Offline Backup.
 * Smoothly morphs from a compact circular glass button into a wide frosted
 * progress capsule, then into a success checkmark.
 */
@Composable
fun WavesynxLiquidMorphButton(
    state: LiquidActionState,
    idleIcon: ImageVector,
    idleContentDescription: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    backdrop: LayerBackdrop? = null,
) {
    val haptic = LocalHapticFeedback.current
    val interactionSource = remember { MutableInteractionSource() }
    val pressed by interactionSource.collectIsPressedAsState()
    val scale by animateFloatAsState(
        targetValue = if (pressed) 0.93f else 1f,
        animationSpec = spring(dampingRatio = Spring.DampingRatioMediumBouncy, stiffness = Spring.StiffnessMedium),
        label = "morphScale",
    )
    val isExpanded = state is LiquidActionState.InProgress
    val targetWidth by animateDpAsState(
        targetValue = if (isExpanded) 144.dp else 44.dp,
        animationSpec = spring(dampingRatio = Spring.DampingRatioNoBouncy, stiffness = Spring.StiffnessMediumLow),
        label = "morphWidth",
    )
    val accentColor by animateColorAsState(
        targetValue = when (state) {
            is LiquidActionState.Completed -> Color(0xFF10B981)
            is LiquidActionState.Failed -> MaterialTheme.colorScheme.error
            else -> MaterialTheme.colorScheme.primary
        },
        label = "morphAccent",
    )

    WavesynxGlassSurface(
        modifier = modifier
            .width(targetWidth)
            .height(44.dp)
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
        shape = RoundedCornerShape(22.dp),
        backdrop = backdrop,
        elevation = 6.dp,
    ) {
        AnimatedContent(
            targetState = state,
            transitionSpec = {
                (fadeIn() + scaleIn(initialScale = 0.85f)) togetherWith (fadeOut() + scaleOut(targetScale = 0.85f))
            },
            modifier = Modifier.align(Alignment.Center),
            label = "morphContent",
        ) { current ->
            when (current) {
                is LiquidActionState.Idle -> {
                    Box(Modifier.size(44.dp), contentAlignment = Alignment.Center) {
                        Icon(
                            imageVector = idleIcon,
                            contentDescription = idleContentDescription,
                            tint = MaterialTheme.colorScheme.onSurface,
                            modifier = Modifier.size(20.dp),
                        )
                    }
                }
                is LiquidActionState.InProgress -> {
                    val clamped = current.progress.coerceIn(0f, 1f)
                    val animatedProgress by animateFloatAsState(
                        targetValue = clamped,
                        animationSpec = spring(stiffness = Spring.StiffnessLow),
                        label = "morphProgress",
                    )
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 12.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                    ) {
                        Box(
                            modifier = Modifier
                                .weight(1f)
                                .height(6.dp)
                                .clip(CircleShape)
                                .background(MaterialTheme.colorScheme.onSurface.copy(alpha = 0.12f)),
                        ) {
                            Box(
                                modifier = Modifier
                                    .fillMaxHeight()
                                    .fillMaxWidth(animatedProgress.coerceAtLeast(0.06f))
                                    .clip(CircleShape)
                                    .background(accentColor),
                            )
                        }
                        Text(
                            text = current.label.ifBlank { "${(clamped * 100).toInt()}%" },
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.SemiBold,
                            color = MaterialTheme.colorScheme.onSurface,
                        )
                    }
                }
                is LiquidActionState.Completed -> {
                    Box(
                        modifier = Modifier
                            .size(44.dp)
                            .background(accentColor.copy(alpha = 0.16f), CircleShape),
                        contentAlignment = Alignment.Center,
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Check,
                            contentDescription = "Completed",
                            tint = accentColor,
                            modifier = Modifier.size(20.dp),
                        )
                    }
                }
                is LiquidActionState.Failed -> {
                    Box(
                        modifier = Modifier
                            .size(44.dp)
                            .background(accentColor.copy(alpha = 0.14f), CircleShape),
                        contentAlignment = Alignment.Center,
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.ErrorOutline,
                            contentDescription = "Failed",
                            tint = accentColor,
                            modifier = Modifier.size(20.dp),
                        )
                    }
                }
            }
        }
    }
}
