package com.mahsan.navarang.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.mahsan.navarang.data.model.BellBar
import com.mahsan.navarang.data.model.RahaInstrument
import com.mahsan.navarang.ui.components.BellzBoard
import com.mahsan.navarang.ui.theme.CreamWarm
import com.mahsan.navarang.ui.theme.SkySoft
import com.mahsan.navarang.ui.theme.SlateMuted
import com.mahsan.navarang.ui.theme.SlateText
import com.mahsan.navarang.viewmodel.NavaRangUiState

@Composable
fun FreePlayScreen(
    state: NavaRangUiState,
    onBack: () -> Unit,
    onBarTap: (BellBar) -> Unit
) {
    val lastBar = state.lastTappedBarId?.let { id -> RahaInstrument.bars.firstOrNull { it.id == id } }
    val lastLabel = lastBar?.let { state.prefs.colorProfile.styleFor(it.pitch).nameFa } ?: "روی هر رنگی که دوست داری بزن!"

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Brush.verticalGradient(listOf(SkySoft, CreamWarm)))
            .padding(14.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                IconButton(onClick = onBack) {
                    Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "بازگشت", tint = SlateText)
                }
                Text("🎹 بازی آزاد روی بلز", fontSize = 18.sp, fontWeight = FontWeight.Black, color = SlateText)
            }
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(text = "🔔 $lastLabel", fontSize = 14.sp, fontWeight = FontWeight.Bold, color = SlateMuted)
                Spacer(modifier = Modifier.width(8.dp))
            }
        }

        BellzBoard(
            colorProfile = state.prefs.colorProfile,
            highlightedBarId = state.lastTappedBarId,
            activeBarIds = null,
            showNoteLetters = state.prefs.showNoteLetters,
            onBarTap = onBarTap,
            modifier = Modifier.weight(1f)
        )
    }
}
