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
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.MusicNote
import androidx.compose.material.icons.rounded.Settings
import androidx.compose.material.icons.rounded.Star
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.mahsan.navarang.data.model.Song
import com.mahsan.navarang.ui.theme.AmberStar
import com.mahsan.navarang.ui.theme.CreamWarm
import com.mahsan.navarang.ui.theme.EmeraldGo
import com.mahsan.navarang.ui.theme.RosePrimary
import com.mahsan.navarang.ui.theme.SkySoft
import com.mahsan.navarang.ui.theme.SlateMuted
import com.mahsan.navarang.ui.theme.SlateText
import com.mahsan.navarang.viewmodel.NavaRangUiState

@Composable
fun HomeScreen(
    state: NavaRangUiState,
    onSelectDifficulty: (String) -> Unit,
    onOpenSong: (Song) -> Unit,
    onOpenFreePlay: () -> Unit,
    onOpenSettings: () -> Unit
) {
    val filteredSongs = if (state.selectedDifficulty == "all") {
        state.songs
    } else {
        state.songs.filter { it.difficulty.equals(state.selectedDifficulty, ignoreCase = true) }
    }

    val totalStars = state.prefs.completedSteps.size

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Brush.verticalGradient(listOf(SkySoft, CreamWarm)))
            .padding(horizontal = 20.dp, vertical = 12.dp)
    ) {
        // Top Header
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(text = "🌈", fontSize = 26.sp)
                Spacer(modifier = Modifier.width(8.dp))
                Column {
                    Text(
                        text = "نوارنگ — بلز رنگی من",
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Black,
                        color = SlateText
                    )
                    Text(
                        text = state.prefs.colorProfile.titleFa,
                        fontSize = 12.sp,
                        color = SlateMuted
                    )
                }
            }

            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Surface(
                    shape = RoundedCornerShape(50),
                    color = Color(0xFFFEF3C7)
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(Icons.Rounded.Star, contentDescription = null, tint = AmberStar)
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            text = "$totalStars ستاره",
                            fontWeight = FontWeight.Bold,
                            fontSize = 13.sp,
                            color = Color(0xFF92400E)
                        )
                    }
                }

                Button(
                    onClick = onOpenFreePlay,
                    shape = RoundedCornerShape(14.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = EmeraldGo),
                    contentPadding = PaddingValues(horizontal = 14.dp, vertical = 8.dp)
                ) {
                    Icon(Icons.Rounded.MusicNote, contentDescription = null)
                    Spacer(modifier = Modifier.width(4.dp))
                    Text("بازی آزاد", fontWeight = FontWeight.Bold, fontSize = 13.sp)
                }

                IconButton(onClick = onOpenSettings) {
                    Icon(Icons.Rounded.Settings, contentDescription = "تنظیمات", tint = SlateText)
                }
            }
        }

        Spacer(modifier = Modifier.height(10.dp))

        // Difficulty Filter Chips
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            listOf(
                "all" to "همه آهنگ‌ها",
                "easy" to "آسان",
                "medium" to "متوسط",
                "hard" to "پیشرفته"
            ).forEach { (key, label) ->
                FilterChip(
                    selected = state.selectedDifficulty == key,
                    onClick = { onSelectDifficulty(key) },
                    label = { Text(label, fontWeight = FontWeight.Bold, fontSize = 12.sp) }
                )
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        // Song Grid
        LazyVerticalGrid(
            columns = GridCells.Adaptive(minSize = 220.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier.fillMaxSize()
        ) {
            items(filteredSongs, key = { it.id }) { song ->
                val earned = song.steps.count { "${song.id}:${it.id}" in state.prefs.completedSteps }
                SongCard(
                    song = song,
                    earnedStars = earned,
                    onClick = { onOpenSong(song) }
                )
            }
        }
    }
}

@Composable
private fun SongCard(
    song: Song,
    earnedStars: Int,
    onClick: () -> Unit
) {
    val badgeColor = when (song.difficulty.lowercase()) {
        "easy" -> Color(0xFFDCFCE7) to Color(0xFF166534)
        "medium" -> Color(0xFFFEF3C7) to Color(0xFF92400E)
        else -> Color(0xFFFEE2E2) to Color(0xFF991B1B)
    }

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(20.dp))
            .background(Color.White)
            .border(1.5.dp, Color(0xFFE2E8F0), RoundedCornerShape(20.dp))
            .clickable(onClick = onClick)
            .padding(14.dp)
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(text = song.emoji, fontSize = 28.sp)
                Surface(shape = RoundedCornerShape(50), color = badgeColor.first) {
                    Text(
                        text = song.difficultyLabelFa,
                        color = badgeColor.second,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 3.dp)
                    )
                }
            }

            Text(
                text = song.title,
                fontSize = 16.sp,
                fontWeight = FontWeight.ExtraBold,
                color = SlateText
            )
            Text(
                text = song.subtitle,
                fontSize = 12.sp,
                color = SlateMuted,
                maxLines = 2
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "${song.steps.size} مرحله",
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold,
                    color = RosePrimary
                )
                Text(
                    text = "⭐ $earnedStars / ${song.steps.size}",
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                    color = AmberStar
                )
            }
        }
    }
}
