package com.lastwave.app.ui.theme

import android.content.Context
import android.graphics.Typeface
import android.net.Uri
import android.provider.OpenableColumns
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.produceState
import androidx.compose.runtime.setValue
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontFamily
import java.io.DataInputStream
import java.io.File
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

/** Central custom `.ttf` / `.otf` typeface store backed by `noBackupFilesDir`. */
internal object LocalFontFile {
    private fun file(context: Context) = File(context.noBackupFilesDir, "local-typeface")
    private var loaded by mutableStateOf<FontFamily?>(null)

    private fun decode(source: File): FontFamily {
        DataInputStream(source.inputStream()).use {
            require(it.readInt() in listOf(0x00010000, 0x4f54544f, 0x74727565))
            val count = it.readUnsignedShort()
            require(count in 1..256 && source.length() >= 12L + 16L * count)
        }
        return FontFamily(androidx.compose.ui.text.font.Typeface(Typeface.createFromFile(source)))
    }

    fun exists(context: Context): Boolean = file(context).isFile

    suspend fun importFromUri(context: Context, uri: Uri): Result<String> = withContext(Dispatchers.IO) {
        runCatching {
            val appCtx = context.applicationContext
            val dest = file(appCtx)
            val temp = File(appCtx.noBackupFilesDir, "local-typeface.tmp")
            appCtx.contentResolver.openInputStream(uri)?.use { input ->
                temp.outputStream().use { output -> input.copyTo(output) }
            } ?: error("Unable to open selected font file")

            val family = decode(temp)
            if (dest.exists()) dest.delete()
            if (!temp.renameTo(dest)) {
                temp.copyTo(dest, overwrite = true)
                temp.delete()
            }
            loaded = family
            resolveDisplayName(appCtx, uri)
        }
    }

    suspend fun remove(context: Context) = withContext(Dispatchers.IO) {
        val dest = file(context.applicationContext)
        if (dest.exists()) dest.delete()
        loaded = null
    }

    private fun resolveDisplayName(context: Context, uri: Uri): String {
        context.contentResolver.query(uri, arrayOf(OpenableColumns.DISPLAY_NAME), null, null, null)?.use { cursor ->
            if (cursor.moveToFirst()) {
                val idx = cursor.getColumnIndex(OpenableColumns.DISPLAY_NAME)
                if (idx >= 0) {
                    val name = cursor.getString(idx)
                    if (!name.isNullOrBlank()) return name
                }
            }
        }
        return uri.lastPathSegment?.substringAfterLast('/')?.takeIf { it.isNotBlank() } ?: "CustomFont.ttf"
    }

    @Composable
    fun family(): FontFamily? {
        val context = LocalContext.current.applicationContext
        val cached = loaded
        if (cached != null) return cached
        val restored by produceState<FontFamily?>(null, context) {
            value = withContext(Dispatchers.IO) {
                runCatching { decode(file(context)) }.getOrNull()
            }
            if (loaded == null) loaded = value
        }
        return restored
    }
}
