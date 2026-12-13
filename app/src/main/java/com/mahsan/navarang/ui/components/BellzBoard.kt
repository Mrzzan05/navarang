package com.mahsan.navarang.ui.components

import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.mahsan.navarang.data.model.BellBar
import com.mahsan.navarang.data.model.ColorProfile
import com.mahsan.navarang.data.model.RahaInstrument

@Composable
fun BellzBoard(
    colorProfile: ColorProfile,
    highlightedBarId: Int?,
    activeBarIds: Set<Int>?,
    showNoteLetters: Boolean,
    onBarTap: (BellBar) -> Unit,
    modifier: Modifier = Modifier
) {
    val infiniteTransition = rememberInfiniteTransition(label = "pulse")
    val pulseScale by infiniteTransition.animateFloat(
        initialValue = 1.0f,
        targetValue = 1.06f,
        animationSpec = infiniteRepeatable(
            animation = tween(550),
            repeatMode = RepeatMode.Reverse
        ),
        label = "pulseScale"
    )

    // Physically Left-to-Right: biggest bar (C1) on the left, smallest bar (C3) on the right
    CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Ltr) {
        Box(
            modifier = modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(22.dp))
                .background(
                    Brush.linearGradient(
                        listOf(Color(0xFFC62828), Color(0xFFB71C1C), Color(0xFF8E0000))
                    )
                )
                .padding(horizontal = 10.dp, vertical = 10.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxSize(),
                horizontalArrangement = Arrangement.spacedBy(5.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                RahaInstrument.bars.forEach { bar ->
                    val style = colorProfile.styleFor(bar.pitch)
                    val isTarget = highlightedBarId == bar.id
                    val isDimmed = activeBarIds != null && bar.id !in activeBarIds && !isTarget
                    val targetAlpha by animateFloatAsState(
                        targetValue = if (isDimmed) 0.35f else 1f,
                        label = "barAlpha"
                    )

                    Column(
                        modifier = Modifier
                            .weight(1f)
                            .fillMaxHeight(),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .fillMaxHeight(bar.heightFraction)
                                .scale(if (isTarget) pulseScale else 1f)
                                .alpha(targetAlpha)
                                .clip(RoundedCornerShape(10.dp))
                                .background(style.fill)
                                .then(
                                    if (isTarget) {
                                        Modifier.border(3.dp, Color(0xFFFACC15), RoundedCornerShape(10.dp))
                                    } else {
                                        Modifier.border(1.dp, style.border, RoundedCornerShape(10.dp))
                                    }
                                )
                                .clickable(
                                    interactionSource = remember { MutableInteractionSource() },
                                    indication = null
                                ) { onBarTap(bar) }
                                .padding(vertical = 6.dp, horizontal = 2.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Column(
                                modifier = Modifier.fillMaxSize(),
                                horizontalAlignment = Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.SpaceBetween
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(7.dp)
                                        .clip(CircleShape)
                                        .background(Color(0xFF7F1D1D).copy(alpha = 0.7f))
                                )

                                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                    if (isTarget) {
                                        Text(text = "★", fontSize = 12.sp, color = Color(0xFFFACC15))
                                    }
                                    Text(
                                        text = style.nameFa,
                                        color = style.content,
                                        fontSize = 9.sp,
                                        fontWeight = FontWeight.ExtraBold,
                                        textAlign = TextAlign.Center,
                                        maxLines = 2,
                                        lineHeight = 11.sp
                                    )
                                    if (showNoteLetters) {
                                        Spacer(modifier = Modifier.height(2.dp))
                                        Text(
                                            text = bar.pitch.symbol,
                                            color = style.content.copy(alpha = 0.85f),
                                            fontSize = 9.sp,
                                            fontWeight = FontWeight.Bold
                                        )
                                    }
                                }

                                Box(
                                    modifier = Modifier
                                        .size(5.dp)
                                        .clip(CircleShape)
                                        .background(Color.Black.copy(alpha = 0.22f))
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
