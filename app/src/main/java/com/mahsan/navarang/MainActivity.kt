package com.mahsan.navarang

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.unit.LayoutDirection
import androidx.lifecycle.viewmodel.compose.viewModel
import com.mahsan.navarang.ui.screens.FreePlayScreen
import com.mahsan.navarang.ui.screens.HomeScreen
import com.mahsan.navarang.ui.screens.PlayScreen
import com.mahsan.navarang.ui.screens.SettingsDialog
import com.mahsan.navarang.ui.theme.NavaRangTheme
import com.mahsan.navarang.viewmodel.AppScreen
import com.mahsan.navarang.viewmodel.NavaRangViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            NavaRangTheme {
                CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) {
                    val vm: NavaRangViewModel = viewModel()
                    val state by vm.uiState.collectAsState()
                    var showSettings by remember { mutableStateOf(false) }

                    when (state.screen) {
                        AppScreen.HOME -> HomeScreen(
                            state = state,
                            onSelectDifficulty = vm::selectDifficulty,
                            onOpenSong = vm::openSong,
                            onOpenFreePlay = vm::openFreePlay,
                            onOpenSettings = { showSettings = true }
                        )
                        AppScreen.PLAY -> PlayScreen(
                            state = state,
                            resolveBar = vm::resolveBar,
                            onBack = vm::goHome,
                            onSelectStep = vm::selectStep,
                            onToggleDemo = vm::toggleDemoPlayback,
                            onStartPractice = vm::startPractice,
                            onExitPractice = vm::exitPractice,
                            onSetSpeed = vm::setSpeed,
                            onToggleOctave = vm::toggleOctaveShift,
                            onBarTap = vm::onBarTapped,
                            onDismissCelebration = vm::dismissCelebration
                        )
                        AppScreen.FREE_PLAY -> FreePlayScreen(
                            state = state,
                            onBack = vm::goHome,
                            onBarTap = vm::onBarTapped
                        )
                    }

                    if (showSettings) {
                        SettingsDialog(
                            prefs = state.prefs,
                            onSelectProfile = vm::setColorProfile,
                            onToggleLetters = vm::toggleShowNoteLetters,
                            onToggleMute = vm::toggleMute,
                            onDismiss = { showSettings = false }
                        )
                    }
                }
            }
        }
    }
}
