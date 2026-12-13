package com.mahsan.navarang.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Star
import androidx.compose.material.icons.rounded.Stop
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.mahsan.navarang.data.model.BellBar
import com.mahsan.navarang.data.model.Pitch
import com.mahsan.navarang.ui.components.BellzBoard
import com.mahsan.navarang.ui.theme.AmberStar
import com.mahsan.navarang.ui.theme.CreamWarm
import com.mahsan.navarang.ui.theme.EmeraldGo
import com.mahsan.navarang.ui.theme.RosePrimary
import com.mahsan.navarang.ui.theme.SkySoft
import com.mahsan.navarang.ui.theme.SlateMuted
import com.mahsan.navarang.ui.theme.SlateText
import com.mahsan.navarang.viewmodel.NavaRangUiState
import com.mahsan.navarang.viewmodel.PlaySpeed

@Composable
fun PlayScreen(
    state: NavaRangUiState,
    resolveBar: (String, Int, Int) -> BellBar?,
    onBack: () -> Unit,
    onSelectStep: (Int) -> Unit,
    onToggleDemo: () -> Unit,
    onStartPractice: () -> Unit,
    onExitPractice: () -> Unit,
    onSetSpeed: (PlaySpeed) -> Unit,
    onToggleOctave: () -> Unit,
    onBarTap: (BellBar) -> Unit,
    onDismissCelebration: () -> Unit
) {
    val song = state.currentSong ?: return
    val step = song.steps.getOrNull(state.currentStepIndex) ?: return
    val activeBarIds = step.notes.mapNotNull { resolveBar(it.pitch, it.octave, state.octaveShift)?.id }.toSet()

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Brush.verticalGradient(listOf(SkySoft, CreamWarm)))
            .padding(horizontal = 14.dp, vertical = 8.dp)
    ) {
        Column(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            // Top Controls Bar
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "بازگشت", tint = SlateText)
                    }
                    Text(text = "${song.emoji} ${song.title}", fontSize = 17.sp, fontWeight = FontWeight.Black, color = SlateText)
                }

                // Step Pills
                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    song.steps.forEachIndexed { idx, s ->
                        val isSelected = idx == state.currentStepIndex
                        val done = "${song.id}:${s.id}" in state.prefs.completedSteps
                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = if (isSelected) RosePrimary else Color.White,
                            modifier = Modifier
                                .border(1.dp, if (isSelected) RosePrimary else Color(0xFFCBD5E1), RoundedCornerShape(12.dp))
                                .clickable { onSelectStep(idx) }
                        ) {
                            Text(
                                text = "مرحله ${s.id}" + if (done) " ⭐" else "",
                                color = if (isSelected) Color.White else SlateText,
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
                            )
                        }
                    }
                }

                // Demo + Practice Actions
                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    Button(
                        onClick = onToggleDemo,
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = if (state.isPlayingDemo) RosePrimary else EmeraldGo),
                        contentPadding = PaddingValues(horizontal = 12.dp, vertical = 6.dp)
                    ) {
                        Icon(if (state.isPlayingDemo) Icons.Rounded.Stop else Icons.Rounded.PlayArrow, contentDescription = null)
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(if (state.isPlayingDemo) "توقف" else "برام بزن", fontSize = 12.sp, fontWeight = FontWeight.Bold)
                    }

                    Button(
                        onClick = if (state.practiceMode) onExitPractice else onStartPractice,
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = AmberStar, contentColor = SlateText),
                        contentPadding = PaddingValues(horizontal = 12.dp, vertical = 6.dp)
                    ) {
                        Icon(Icons.Rounded.Star, contentDescription = null)
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(if (state.practiceMode) "پایان تمرین" else "نوبت منه!", fontSize = 12.sp, fontWeight = FontWeight.ExtraBold)
                    }
                }
            }

            // Note Strip + Speed/Octave Strip
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(16.dp))
                    .background(Color.White)
                    .border(1.dp, Color(0xFFE2E8F0), RoundedCornerShape(16.dp))
                    .padding(horizontal = 12.dp, vertical = 8.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = state.practiceFeedback ?: "${step.title} — ${step.hint}",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold,
                        color = if (state.practiceMode) Color(0xFFB45309) else SlateMuted
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        itemsIndexed(step.notes) { idx, songNote ->
                            val pitch = Pitch.fromSymbol(songNote.pitch) ?: Pitch.C
                            val style = state.prefs.colorProfile.styleFor(pitch)
                            val isActive = state.activeNoteIndex == idx
                            val isDone = state.practiceMode && idx < state.practiceNoteIndex
                            val isLong = songNote.beats >= 2.0

                            Box(
                                modifier = Modifier
                                    .width(if (isLong) 74.dp else 54.dp)
                                    .height(40.dp)
                                    .alpha(if (isDone) 0.4f else 1f)
                                    .clip(RoundedCornerShape(12.dp))
                                    .background(style.fill)
                                    .then(
                                        if (isActive) {
                                            Modifier.border(3.dp, Color(0xFFFACC15), RoundedCornerShape(12.dp))
                                        } else {
                                            Modifier.border(1.dp, style.border, RoundedCornerShape(12.dp))
                                        }
                                    )
                                    .clickable {
                                        resolveBar(songNote.pitch, songNote.octave, state.octaveShift)?.let(onBarTap)
                                    },
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = style.nameFa + if (isLong) " ••" else "",
                                    color = style.content,
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.ExtraBold
                                )
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.width(10.dp))

                // Speed & Octave compact controls
                Column(
                    horizontalAlignment = Alignment.End,
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                        PlaySpeed.entries.forEach { sp ->
                            val sel = state.speed == sp
                            Surface(
                                shape = RoundedCornerShape(8.dp),
                                color = if (sel) Color(0xFFFFE4E6) else Color(0xFFF1F5F9),
                                modifier = Modifier.clickable { onSetSpeed(sp) }
                            ) {
                                Text(
                                    text = sp.labelFa,
                                    fontSize = 10.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = if (sel) RosePrimary else SlateMuted,
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                                )
                            }
                        }
                    }
                    Surface(
                        shape = RoundedCornerShape(8.dp),
                        color = Color(0xFFE0F2FE),
                        modifier = Modifier.clickable(onClick = onToggleOctave)
                    ) {
                        Text(
                            text = if (state.octaveShift == 0) "ردیف: تیغه‌های بزرگ‌تر" else "ردیف: تیغه‌های کوچک‌تر",
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF0369A1),
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                        )
                    }
                }
            }

            // Interactive Raha 2-Octave Bellz (takes remaining height)
            BellzBoard(
                colorProfile = state.prefs.colorProfile,
                highlightedBarId = state.highlightedBarId,
                activeBarIds = activeBarIds,
                showNoteLetters = state.prefs.showNoteLetters,
                onBarTap = onBarTap,
                modifier = Modifier.weight(1f)
            )
        }

        // Celebration Toast Overlay
        state.celebrationMessage?.let { msg ->
            Surface(
                shape = RoundedCornerShape(20.dp),
                color = SlateText,
                shadowElevation = 10.dp,
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .padding(bottom = 16.dp)
                    .border(2.dp, AmberStar, RoundedCornerShape(20.dp))
                    .clickable(onClick = onDismissCelebration)
            ) {
                Text(
                    text = "🎉 $msg",
                    color = Color.White,
                    fontWeight = FontWeight.ExtraBold,
                    fontSize = 15.sp,
                    modifier = Modifier.padding(horizontal = 20.dp, vertical = 12.dp)
                )
            }
        }
    }
}
