package com.example.artspace

import androidx.compose.ui.graphics.Color
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.CornerSize
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Shapes
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.artspace.ui.theme.ArtSpaceTheme

data class Artwork(
    @DrawableRes val image: Int,
    @StringRes val title: Int,
    @StringRes val artist: Int
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ArtSpaceTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = Color(0xFFF8D38D)
                ) {
                    ArtSpace()
                }
            }
        }
    }
}

fun getArtworkByIndex(index: Int): Artwork {
    val listArt = listOf<Artwork>(
        Artwork(R.drawable.osennij_pejzazh, R.string.oseniy_peyzash, R.string.Shishkin),
        Artwork(R.drawable.mona_lisa, R.string.mona_lisa_title, R.string.Leonardo),
        Artwork(R.drawable.levitan1, R.string.levitan_title, R.string.Levitan),
        Artwork(R.drawable.zvezdnaya_noch, R.string.van_gog_title, R.string.Vangog),
        Artwork(R.drawable.natyurmort, R.string.naturmort, R.string.Baltasar)
    )
    return listArt[index - 1]
}


@Composable
fun Painting(
    @DrawableRes image: Int,
    @StringRes title: Int,
    @StringRes artist: Int,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Image(
            painter = painterResource(image),
            contentDescription = stringResource(title) + ", " + stringResource(artist),
            modifier = Modifier
                .padding(bottom = 30.dp)
                .height(350.dp)
                .fillMaxWidth(0.8f)
                .padding(horizontal = 16.dp),
            contentScale = ContentScale.Fit
        )

        Surface(
            color = Color(0xFF856230).copy(alpha = 0.3f),
            modifier = Modifier
                .fillMaxWidth()
                .heightIn(min = 80.dp)
                .padding(horizontal = 16.dp),
            shape = Shapes().small
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                horizontalAlignment = Alignment.Start
            ) {
                Text(
                    text = stringResource(title),
                    fontWeight = FontWeight.Bold,
                    fontSize = 18.sp
                )
                Text(
                    text = stringResource(artist),
                    fontStyle = FontStyle.Italic,
                    fontSize = 14.sp
                )
            }
        }
    }
}


@Composable
fun ArtSpace() {
    var statePaint by remember { mutableIntStateOf(1) }
    val artwork = getArtworkByIndex(statePaint)
    Column {
        Box(modifier = Modifier.fillMaxWidth()) {
            Image(
                painter = painterResource(R.drawable.theme),
                contentDescription = null,
                alpha = 0.8f,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(80.dp),
                contentScale = ContentScale.Crop
            )
            Text(
                text = "ArtSpace",
                fontSize = 30.sp,
                modifier = Modifier
                    .padding(24.dp)
                    .align(Alignment.TopCenter),
                fontStyle = FontStyle.Italic,
                fontWeight = FontWeight.Bold
            )
        }
        Spacer(modifier = Modifier.height(50.dp))
        Painting(
            image = artwork.image,
            title = artwork.title,
            artist = artwork.artist,
            modifier = Modifier.weight(1f)
        )

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 32.dp, vertical = 24.dp),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.Bottom
        ) {
            Button(
                onClick = {
                    statePaint = if (statePaint == 1) 5 else statePaint - 1
                },
                modifier = Modifier
                    .weight(1f)
                    .height(48.dp)
                    .padding(end = 8.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF866230),
                    contentColor = Color.White
                ),
                shape = Shapes().medium.copy(
                    topEnd = CornerSize(0.dp),
                    bottomEnd = CornerSize(0.dp)
                )
            ) {
                Text("Previous")
            }

            Button(
                onClick = {
                    statePaint = if (statePaint == 5) 1 else statePaint + 1
                },
                modifier = Modifier
                    .weight(1f)
                    .height(48.dp)
                    .padding(start = 8.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF866230),
                    contentColor = Color.White
                ),
                shape = Shapes().medium.copy(
                    topStart = CornerSize(0.dp),
                    bottomStart = CornerSize(0.dp)
                )
            ) {
                Text("Next")
            }
        }
    }
}

@Preview
@Composable
fun PreviewArt() {
    ArtSpaceTheme {
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = Color(0xFFF8D38D)
        ) {
            ArtSpace()
        }
    }
}
