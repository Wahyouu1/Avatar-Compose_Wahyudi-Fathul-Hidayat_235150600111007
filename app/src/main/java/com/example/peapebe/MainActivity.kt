package com.example.peapebe

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import com.example.peapebe.ui.AvatarScreen
import com.example.peapebe.ui.theme.PeapebeTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            PeapebeTheme {
                Scaffold { innerPadding ->
                    // Pakai hanya top & bottom padding biar aman
                    AvatarScreen(
                        modifier = Modifier
                            .padding(
                                top = innerPadding.calculateTopPadding(),
                                bottom = innerPadding.calculateBottomPadding()
                            )
                    )
                }
            }
        }
    }
}
