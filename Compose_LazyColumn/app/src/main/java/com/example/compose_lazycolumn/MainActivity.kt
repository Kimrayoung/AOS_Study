package com.example.randomuserlist
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import com.example.compose_lazycolumn.ui.theme.Compose_LazyColumnTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Compose_LazyColumnTheme {
                ContentView()
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MyAppBar() {
    TopAppBar(
        title = {
            Text(
                text = stringResource(id = R.string.my_app_name),
                fontWeight = FontWeight.Black
            )
        },
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = MaterialTheme.colorScheme.primary,
            titleContentColor = MaterialTheme.colorScheme.onPrimary
        )
    )
}

@Composable
fun ContentView() {
    Surface( // Compose에서 배경색, 모양, elevation 같은 머티리얼 스타일을 적용할 수 있는 컨테이너(바깥에서 전체 화면을 감싸면서 배경색을 주고, Material 테마 스타일을 적용)
        modifier = Modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.background
    ) {
        Scaffold( // Surface안의 화면 구조
            containerColor = Color.White,
            topBar = { MyAppBar() }
        ) { innerPadding ->
            Text("안녕하세요")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun DefaultPreview() {
    Compose_LazyColumnTheme {
        ContentView()
    }
}