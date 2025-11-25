import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.coinbaxe.pro.ui.theme.CoinbaxeTheme

/**
 * This is the main entry point of your application.
 */
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CoinbaxeTheme {
                // Scaffold provides a standard layout structure for the app screen.
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    // MainScreenContent is the composable that defines your UI.
                    MainScreenContent(
                        name = "Coinbaxe Pro",
                        // This padding is provided by Scaffold to avoid system UI elements.
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

/**
 * A composable function that defines the content of your main screen.
 */
@Composable
fun MainScreenContent(name: java.lang.String, modifier: Modifier = Modifier) {
    androidx.compose.foundation.layout.Column(
        modifier = modifier.fillMaxSize(),
        verticalArrangement = androidx.compose.foundation.layout.Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(text = "Hello $name!")

        // A button that will intentionally crash the app for testing purposes.
        Button(onClick = {
            throw RuntimeException("Test Crash") // This forces a crash
        }) {
            Text("Test Crash")
        }
    }
}

/**
 * A preview function that allows Android Studio to render the UI without running the app.
 */
@Preview(showBackground = true)
@Composable
private fun MainScreenContentPreview() {
    CoinbaxeTheme {
        MainScreenContent("Coinbaxe Pro")
    }
}