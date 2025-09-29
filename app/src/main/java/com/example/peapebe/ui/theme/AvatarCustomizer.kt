package com.example.peapebe

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.peapebe.ui.theme.PeapebeTheme

@Composable
fun AvatarCustomizer(modifier: Modifier = Modifier) {
    var showGlasses by remember { mutableStateOf(false) }
    var showHair by remember { mutableStateOf(false) }
    var showMouth by remember { mutableStateOf(false) }
    var showHat by remember { mutableStateOf(false) }

    Column(
        modifier = modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Box(
            modifier = Modifier.size(150.dp),
            contentAlignment = Alignment.Center
        ) {
            Image(
                painter = painterResource(id = R.drawable.avatar),
                contentDescription = "Avatar",
                modifier = Modifier
                    .size(150.dp)
                    .clip(CircleShape)
            )

            if (showHat) {
                Image(
                    painter = painterResource(id = R.drawable.hat),
                    contentDescription = "Hat",
                    modifier = Modifier
                        .size(150.dp)
                        .offset(y = (-40).dp)
                )
            }

            if (showHair) {
                Image(
                    painter = painterResource(id = R.drawable.hair),
                    contentDescription = "Hair",
                    modifier = Modifier
                        .size(150.dp)
                        .offset(y = (-60).dp)
                )
            }

            if (showGlasses) {
                Image(
                    painter = painterResource(id = R.drawable.glasses),
                    contentDescription = "Glasses",
                    modifier = Modifier
                        .size(150.dp)
                        .offset(y = (-10).dp)
                )
            }

            if (showMouth) {
                Image(
                    painter = painterResource(id = R.drawable.mouth),
                    contentDescription = "Mouth",
                    modifier = Modifier
                        .size(150.dp)
                        .offset(y = (50).dp)
                )
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        Row {
            Button(onClick = { showGlasses = !showGlasses }) {
                Text(text = "Toggle Glasses")
            }
            Spacer(modifier = Modifier.width(8.dp))
            Button(onClick = { showHair = !showHair }) {
                Text(text = "Toggle Hair")
            }
            Spacer(modifier = Modifier.width(8.dp))
            Button(onClick = { showMouth = !showMouth }) {
                Text(text = "Toggle Mouth")
            }
            Spacer(modifier = Modifier.width(8.dp))
            Button(onClick = { showHat = !showHat }) {
                Text(text = "Toggle Hat")
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun AvatarCustomizerPreview() {
    PeapebeTheme {
        AvatarCustomizer()
    }
}
