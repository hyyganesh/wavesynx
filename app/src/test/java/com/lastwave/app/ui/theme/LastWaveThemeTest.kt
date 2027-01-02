package com.lastwave.app.ui.theme

import androidx.compose.ui.graphics.Color
import com.google.common.truth.Truth.assertThat
import org.junit.Test

class LastWaveThemeTest {

    @Test
    fun lastWaveDarkScheme_usesBrandColors() {
        val scheme = Md3SchemeBuilder.buildLastWaveDarkScheme(amoled = false)

        assertThat(scheme.primary).isEqualTo(Color.White)
        assertThat(scheme.onPrimary).isEqualTo(Color.Black)
        assertThat(scheme.surface).isEqualTo(Color.Black)
        assertThat(scheme.background).isEqualTo(Color.Black)
        assertThat(scheme.surfaceContainer).isEqualTo(Color(0xFF171717))
    }

    @Test
    fun lastWaveDarkScheme_amoled_pureBlackSurfaces() {
        val scheme = Md3SchemeBuilder.buildLastWaveDarkScheme(amoled = true)

        assertThat(scheme.primary).isEqualTo(Color.White)
        assertThat(scheme.onPrimary).isEqualTo(Color.Black)
        assertThat(scheme.background).isEqualTo(Color.Black)
        assertThat(scheme.surface).isEqualTo(Color.Black)
        assertThat(scheme.surfaceContainerLowest).isEqualTo(Color.Black)
        assertThat(scheme.surfaceContainerLow).isEqualTo(Color.Black)
    }

    @Test
    fun lastWaveLightScheme_usesBrandHighlights() {
        val scheme = Md3SchemeBuilder.buildLastWaveLightScheme()

        assertThat(scheme.primary).isEqualTo(Color.Black)
        assertThat(scheme.onPrimaryContainer).isEqualTo(Color.Black)
        assertThat(scheme.inversePrimary).isEqualTo(Color.White)
        assertThat(scheme.inverseSurface).isEqualTo(Color.Black)
    }
}
