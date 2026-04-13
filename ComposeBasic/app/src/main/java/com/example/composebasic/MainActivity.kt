import android.os.Bundle
import android.util.Log

import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FabPosition
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import com.example.composebasic.ui.theme.ComposeBasicTheme
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.ui.unit.dp
import androidx.compose.ui.Alignment

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ComposeBasicTheme {
                Greeting(name = "Android")
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Scaffold(
        modifier = modifier.fillMaxSize(),
        topBar = {
            TopAppBar(
                title = {
                    Text("김라영 안드Compose 기본")
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color.Blue,
                    titleContentColor = Color.White
                )
            )
        },
        floatingActionButtonPosition = FabPosition.End,
        floatingActionButton = {
            FloatingActionButton(
                onClick = {}
            ) {
                Text("클릭")
            }
        }
    ) { innerPadding ->
        Text(
            text = "Hello $name!",
            modifier = Modifier.padding(innerPadding)
        )
    }
}

@Composable
fun MyComposableView() {
    // import androidx.compose.foundation.layout.Row 이거 해줘야 가져올 수 있음
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color.Green) //import androidx.compose.foundation.background
            .padding(16.dp), //import androidx.compose.ui.unit.dp
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text("hi")
        Text("hi")
        Text("hi")
    }
}

@Composable
fun GreetingPreview() {
    ComposeBasicTheme {
        Greeting("Rayoung")
    }
}