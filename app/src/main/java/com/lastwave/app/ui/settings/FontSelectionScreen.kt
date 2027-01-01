package com.lastwave.app.ui.settings

import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material.icons.rounded.Delete
import androidx.compose.material.icons.rounded.FolderOpen
import androidx.compose.material.icons.rounded.RestartAlt
import androidx.compose.material.icons.rounded.TextFields
import androidx.compose.material3.Button
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Slider
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.lastwave.app.R
import com.lastwave.app.data.local.AppFont
import com.lastwave.app.ui.skin.SkinCard
import com.lastwave.app.ui.skin.SkinCornerShape
import com.lastwave.app.ui.theme.LocalFontFile
import com.lastwave.app.ui.theme.appFontPreviewFamily
import kotlin.math.roundToInt
import kotlinx.coroutines.launch

@OptIn(ExperimentalLayoutApi::class)
@Composable
internal fun TypographySettingsPage(
    currentFont: AppFont,
    fontScale: Float,
    fontWeightLevel: Int,
    customFontName: String,
    onSelectFont: (AppFont) -> Unit,
    onFontScaleChange: (Float) -> Unit,
    onFontWeightLevelChange: (Int) -> Unit,
    onCustomFontImported: (String) -> Unit,
    onCustomFontRemoved: () -> Unit,
    onResetTypography: () -> Unit,
) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val localFamily = LocalFontFile.family()
    var hasLocalFile by remember(localFamily, customFontName) {
        mutableStateOf(localFamily != null || LocalFontFile.exists(context))
    }

    val fontPicker = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.OpenDocument(),
    ) { uri ->
        if (uri == null) return@rememberLauncherForActivityResult
        scope.launch {
            LocalFontFile.importFromUri(context, uri)
                .onSuccess { importedName ->
                    hasLocalFile = true
                    onCustomFontImported(importedName)
                    onSelectFont(AppFont.LOCAL)
                    Toast.makeText(
                        context,
                        context.getString(R.string.typography_import_success, importedName),
                        Toast.LENGTH_SHORT,
                    ).show()
                }
                .onFailure {
                    Toast.makeText(
                        context,
                        context.getString(R.string.typography_import_error),
                        Toast.LENGTH_SHORT,
                    ).show()
                }
        }
    }

    val activePreviewFamily = if (currentFont == AppFont.LOCAL) {
        localFamily ?: MaterialTheme.typography.bodyLarge.fontFamily
    } else {
        appFontPreviewFamily(currentFont)
    }

    val previewWeight = when (fontWeightLevel) {
        1 -> FontWeight.Medium
        2 -> FontWeight.SemiBold
        3 -> FontWeight.Bold
        else -> FontWeight.Normal
    }

    Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
        // 1. Live Font Preview Card
        SectionLabel(stringResource(R.string.typography_preview_label))
        SkinCard(
            shape = CardOuterShape,
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainer),
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.28f)),
            modifier = Modifier.fillMaxWidth(),
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(18.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp),
            ) {
                Text(
                    text = stringResource(R.string.typography_preview_title),
                    style = MaterialTheme.typography.headlineSmall.copy(
                        fontFamily = activePreviewFamily,
                        fontSize = (22f * fontScale).sp,
                        fontWeight = if (fontWeightLevel >= 2) FontWeight.ExtraBold else FontWeight.Bold,
                    ),
                    color = MaterialTheme.colorScheme.onSurface,
                )
                Text(
                    text = stringResource(R.string.typography_preview_artist),
                    style = MaterialTheme.typography.labelLarge.copy(
                        fontFamily = activePreviewFamily,
                        fontSize = (13f * fontScale).sp,
                        fontWeight = previewWeight,
                    ),
                    color = MaterialTheme.colorScheme.primary,
                )
                Spacer(Modifier.height(2.dp))
                Text(
                    text = stringResource(R.string.typography_preview_body),
                    style = MaterialTheme.typography.bodyMedium.copy(
                        fontFamily = activePreviewFamily,
                        fontSize = (14f * fontScale).sp,
                        lineHeight = (20f * fontScale).sp,
                        fontWeight = previewWeight,
                    ),
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
        }

        // 2. Font Size Slider & Font Weight Selection
        SectionLabel(stringResource(R.string.typography_font_size))
        SkinCard(
            shape = CardOuterShape,
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainer),
            modifier = Modifier.fillMaxWidth(),
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Text(
                        text = stringResource(R.string.typography_font_size),
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.SemiBold,
                    )
                    Text(
                        text = "${(fontScale * 100f).roundToInt()}%",
                        style = MaterialTheme.typography.labelLarge,
                        color = MaterialTheme.colorScheme.primary,
                        fontWeight = FontWeight.Bold,
                    )
                }
                Slider(
                    value = fontScale,
                    onValueChange = onFontScaleChange,
                    valueRange = 0.85f..1.30f,
                    steps = 8,
                )

                HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.35f))

                Text(
                    text = stringResource(R.string.typography_font_weight),
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.SemiBold,
                )
                val weights = listOf(0 to "Regular", 1 to "Medium", 2 to "SemiBold", 3 to "Bold")
                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp),
                ) {
                    weights.forEach { (level, label) ->
                        FilterChip(
                            selected = fontWeightLevel == level,
                            onClick = { onFontWeightLevelChange(level) },
                            label = { Text(label) },
                        )
                    }
                }
            }
        }

        // 3. Custom Font Import (.ttf / .otf)
        SectionLabel(stringResource(R.string.typography_custom_font))
        SkinCard(
            shape = CardOuterShape,
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainer),
            modifier = Modifier.fillMaxWidth(),
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Rounded.TextFields,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(22.dp),
                    )
                    Spacer(Modifier.width(10.dp))
                    Text(
                        text = if (hasLocalFile) {
                            val name = customFontName.ifBlank { "Custom Font" }
                            stringResource(R.string.typography_imported_name, name)
                        } else {
                            stringResource(R.string.typography_no_custom_font)
                        },
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurface,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                    )
                }
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                ) {
                    Button(
                        onClick = {
                            fontPicker.launch(
                                arrayOf(
                                    "font/ttf",
                                    "font/otf",
                                    "application/x-font-ttf",
                                    "application/x-font-otf",
                                    "application/octet-stream",
                                ),
                            )
                        },
                        modifier = Modifier.weight(1f),
                        shape = CircleShape,
                    ) {
                        Icon(Icons.Rounded.FolderOpen, contentDescription = null, modifier = Modifier.size(16.dp))
                        Spacer(Modifier.width(8.dp))
                        Text(stringResource(R.string.typography_import_font), maxLines = 1)
                    }
                    if (hasLocalFile) {
                        OutlinedButton(
                            onClick = {
                                scope.launch {
                                    LocalFontFile.remove(context)
                                    hasLocalFile = false
                                    onCustomFontRemoved()
                                    if (currentFont == AppFont.LOCAL) {
                                        onSelectFont(AppFont.GOOGLE_SANS_FLEX)
                                    }
                                }
                            },
                            shape = CircleShape,
                        ) {
                            Icon(Icons.Rounded.Delete, contentDescription = null, modifier = Modifier.size(16.dp))
                            Spacer(Modifier.width(6.dp))
                            Text(stringResource(R.string.typography_remove_font), maxLines = 1)
                        }
                    }
                }
            }
        }

        // 4. Font Family List
        SectionLabel(stringResource(R.string.typography_font_family))
        SkinCard(
            shape = CardOuterShape,
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainer),
            modifier = Modifier.fillMaxWidth(),
        ) {
            Column(modifier = Modifier.fillMaxWidth()) {
                val visibleFonts = AppFont.entries.filter { it != AppFont.LOCAL || hasLocalFile }
                visibleFonts.forEachIndexed { index, font ->
                    val selected = font == currentFont
                    val rowFamily = if (font == AppFont.LOCAL) localFamily else appFontPreviewFamily(font)
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { onSelectFont(font) }
                            .background(
                                if (selected) MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.25f)
                                else MaterialTheme.colorScheme.surfaceContainer,
                            )
                            .padding(horizontal = 16.dp, vertical = 14.dp),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = if (font == AppFont.LOCAL && customFontName.isNotBlank()) {
                                    "Custom · $customFontName"
                                } else {
                                    font.displayName
                                },
                                style = MaterialTheme.typography.bodyLarge.copy(
                                    fontFamily = rowFamily,
                                    fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium,
                                ),
                                color = MaterialTheme.colorScheme.onSurface,
                            )
                        }
                        if (selected) {
                            Box(
                                modifier = Modifier
                                    .size(24.dp)
                                    .clip(CircleShape)
                                    .background(MaterialTheme.colorScheme.primary),
                                contentAlignment = Alignment.Center,
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.Check,
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.onPrimary,
                                    modifier = Modifier.size(14.dp),
                                )
                            }
                        }
                    }
                    if (index < visibleFonts.lastIndex) {
                        HorizontalDivider(
                            color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.25f),
                            modifier = Modifier.padding(horizontal = 16.dp),
                        )
                    }
                }
            }
        }

        // 5. Reset Typography Settings
        TextButton(
            onClick = {
                onResetTypography()
                Toast.makeText(context, context.getString(R.string.typography_reset_done), Toast.LENGTH_SHORT).show()
            },
            modifier = Modifier.align(Alignment.CenterHorizontally),
        ) {
            Icon(Icons.Rounded.RestartAlt, contentDescription = null, modifier = Modifier.size(18.dp))
            Spacer(Modifier.width(8.dp))
            Text(stringResource(R.string.typography_reset))
        }
    }
}
