package com.example.peapebe.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.tooling.preview.Preview
import com.example.peapebe.R

@Composable
fun AvatarScreen(modifier: Modifier = Modifier) {
    var showHair by remember { mutableStateOf(false) }
    var showMouth by remember { mutableStateOf(false) }
    var showGlasses by remember { mutableStateOf(false) }
    var showHat by remember { mutableStateOf(false) }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Box(
            modifier = Modifier.size(520.dp),
            contentAlignment = Alignment.Center
        ) {
            Image(
                painter = painterResource(id = R.drawable.avatar),
                contentDescription = "Avatar Base",
                modifier = Modifier
                    .size(250.dp)
                    .clip(CircleShape)
            )

            if (showHair) {
                Image(
                    painter = painterResource(id = R.drawable.hair),
                    contentDescription = "Hair",
                    modifier = Modifier
                        .size(300.dp)
                        .offset(x = 5.dp, y = 8.dp)
                )
            }

            if (showHat) {
                Image(
                    painter = painterResource(id = R.drawable.hat),
                    contentDescription = "Hat",
                    modifier = Modifier
                        .size(230.dp)
                        .offset(x = -12.dp, y = -110.dp)
                )
            }

            if (showGlasses) {
                Image(
                    painter = painterResource(id = R.drawable.glasses),
                    contentDescription = "Glasses",
                    modifier = Modifier
                        .size(100.dp)
                        .offset(y = -20.dp)
                )
            }

            if (showMouth) {
                Image(
                    painter = painterResource(id = R.drawable.mouth),
                    contentDescription = "Mouth",
                    modifier = Modifier
                        .size(43.dp)
                        .offset(x = -1.dp, y = 27.dp)
                )
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Checkbox(checked = showHair, onCheckedChange = { showHair = it })
                Text(text = "Hair")
            }
            Row(verticalAlignment = Alignment.CenterVertically) {
                Checkbox(checked = showMouth, onCheckedChange = { showMouth = it })
                Text(text = "Mouth")
            }
            Row(verticalAlignment = Alignment.CenterVertically) {
                Checkbox(checked = showGlasses, onCheckedChange = { showGlasses = it })
                Text(text = "Glasses")
            }
            Row(verticalAlignment = Alignment.CenterVertically) {
                Checkbox(checked = showHat, onCheckedChange = { showHat = it })
                Text(text = "Hat")
            }
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun AvatarScreenPreview() {
    AvatarScreen()
}
