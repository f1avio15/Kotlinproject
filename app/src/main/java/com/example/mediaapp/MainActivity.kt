package com.example.mediaapp


import android.net.Uri
import android.os.Bundle
import android.widget.VideoView
import androidx.activity.ComponentActivity
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import coil.compose.AsyncImage
import androidx.activity.compose.setContent

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            MediaScreen()
        }
    }
}

@Composable
fun MediaScreen() {

    // Image URL
    val imageUrl =
        "https://images.unsplash.com/photo-1506744038136-46273834b3fb"

    // Video URL
    val videoUrl =
        "https://www.learningcontainer.com/wp-content/uploads/2020/05/sample-mp4-file.mp4"

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        Surface(
            modifier = Modifier.fillMaxSize(),
            tonalElevation = 4.dp,
            shadowElevation = 6.dp
        ) {

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {

                // IMAGE
                AsyncImage(
                    model = imageUrl,
                    contentDescription = "Nature Image",
                    modifier = Modifier
                        .size(220.dp),
                    contentScale = ContentScale.Crop
                )

                Spacer(modifier = Modifier.height(20.dp))

                // VIDEO
                val context = LocalContext.current

                AndroidView(
                    factory = {
                        VideoView(context).apply {
                            setVideoURI(Uri.parse(videoUrl))
                            start()
                        }
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(220.dp)
                )

                Spacer(modifier = Modifier.height(20.dp))

                // DESCRIPTION TEXT
                Text(
                    text = "This video showcases a beautiful natural landscape " +
                            "with relaxing scenery and cinematic outdoor visuals. " +
                            "The image above complements the peaceful environment " +
                            "presented in the video.",
                    style = MaterialTheme.typography.bodyLarge
                )

                Spacer(modifier = Modifier.height(24.dp))

                // BUTTONS
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {

                    Button(
                        onClick = {
                            // Exit Screen Action
                        }
                    ) {
                        Text("Exit Screen")
                    }

                    Button(
                        onClick = {
                            // Export Details Action
                        }
                    ) {
                        Text("Export Details")
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun MediaScreenPreview() {
    MediaScreen()
}