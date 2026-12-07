package mohamed.mgd.coilimageloading

import android.content.Context
import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImagePainter
import coil3.compose.rememberAsyncImagePainter
import coil3.request.ImageRequest
import coil3.request.crossfade
import coil3.request.transformations
import coil3.transform.CircleCropTransformation
import coil3.transform.RoundedCornersTransformation
import com.commit451.coiltransformations.BlurTransformation
import com.commit451.coiltransformations.GrayscaleTransformation
import mohamed.mgd.coilimageloading.ui.theme.CoilImageLoadingTheme

private const val TAG = "Mgd"

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {

            CoilImageLoadingTheme {
                Scaffold(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(16.dp)
                ) { innerPadding ->
                    Column(
                        modifier = Modifier
                            .safeDrawingPadding()
                            .fillMaxSize(),
                        verticalArrangement = Arrangement.Center,
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        CoilImage(
                            modifier = Modifier.padding(innerPadding),
                            "https://picsum.photos/536/354"
                        )

                    }
                }
            }
        }
    }
}

@Composable
fun CoilImage(
    modifier: Modifier = Modifier,
    imageUrl: String,
    context: Context = LocalContext.current
) {
    Box(
        modifier
            .fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        val painter = rememberAsyncImagePainter(
            model = ImageRequest.Builder(context)
                .data(imageUrl)
                //fade in 1 sec or use default crossfade(true)
                .crossfade(1000)
                .transformations(
                    //show gray scale
                    GrayscaleTransformation(),
                    RoundedCornersTransformation(radius = 50f),
                    // Or:        CircleCropTransformation()
                   // CircleCropTransformation(),
                    BlurTransformation(context),

                )
                .build(),
            // use color placeholder = ColorPainter(Color.LightGray) or local image like below
            placeholder = painterResource(R.drawable.ic_launcher_foreground),
            // use color error = ColorPainter(Color(0xFFFFCDD2)) or local image as below
            error = painterResource(R.drawable.ic_error),
            contentScale = ContentScale.FillWidth,
        )
        val painterState by painter.state.collectAsState()

        Image(
            modifier = Modifier.fillMaxSize(),
            painter = painter,
            contentDescription = "Logo Image"
        )

        when (painterState) {
            is AsyncImagePainter.State.Loading -> {
                CircularProgressIndicator()
            }

            is AsyncImagePainter.State.Error -> {
                Log.d(
                    TAG,
                    "CoilImage: ${(painterState as AsyncImagePainter.State.Error).result.throwable}"
                )

            }

            is AsyncImagePainter.State.Success -> {

                Log.d(
                    TAG,
                    "CoilImage: ${(painterState as AsyncImagePainter.State.Success).result.image}"
                )

            }

            else -> {
                Log.d(TAG, "CoilImage: ${(painterState as AsyncImagePainter.State.Empty)}")


            }
        }

    }
}

@Preview(showBackground = true)
@Composable
fun CoilImagePreview() {
    CoilImageLoadingTheme {
        CoilImage(imageUrl = "https://picsum.photos/200")
    }
}