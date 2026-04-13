package com.example.week5_composeui

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import com.example.week5_composeui.ui.theme.Week5_ComposeUITheme
import model.TodoItem
import androidx.compose.material3.ExperimentalMaterial3Api

class MainActivity : ComponentActivity() {
    val todoList = listOf(
        TodoItem("운동하기", true),
        TodoItem("영어 공부", false),
        TodoItem("물 2L 마시기", false),
        TodoItem("코딩 1시간", true),
        TodoItem("일찍 자기", true)
    )
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Week5_ComposeUITheme {
                TodoAppScaffold(todoList = todoList)
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TodoAppScaffold(modifier: Modifier = Modifier.fillMaxSize(), todoList: List<TodoItem>) {
    // Scaffold -> Compose 화면의 기본 틀 (즉, 화면 뼈대를 잡아줌)
    // topBar: 화면 맨 위 바
    // topBottom: 화면 맨 아래 바
    // floatingActionButton: 둥둥 떠 있는 추가 버튼
    // content: 실제 본문 화면 -> 여기서는 TodoScreenContent
    Scaffold(modifier = modifier, topBar = {
        // 이렇게 Text하나만 쓰는 것도 가능한데 앱바 처럼 보이지는 않음-> 상단바의 높이, 배경색, 정렬, Material 스타일을 자동으로 적용해주지 않음
        //Text("Todo List")
        TopAppBar(
            title = { Text("Todo List") },
            colors = TopAppBarDefaults.topAppBarColors(
                containerColor = MaterialTheme.colorScheme.primary,
                titleContentColor = Color.Green
            )
        )
    }) { innerPadding -> innerPadding
        TodoScreenContent(modifier = Modifier.padding(innerPadding), todoList = todoList)
    }
}

@Composable
fun TodoScreenContent(modifier: Modifier, todoList: List<TodoItem>) {
    Column(modifier = modifier) {
        Text("할 일 목록")
        todoList.forEach { todoItem ->
            TodoRow(todoItem = todoItem)
        }
    }
}

@Composable
// modifier: Modifier = Modifier에서 = Modifier는 아무 꾸밈 없는 빈 Modifier
// 넣는 이유: Compose에서는 바깥에서 레이아웃/패딩/크기 같은 걸 조절할 수 있게 하려고 거의 관례처럼 modifier를 매개변수로 받음
fun TodoRow(todoItem: TodoItem, modifier: Modifier = Modifier) {
    Row {
        // Text(todoItem.isDone ? "✅" : "❌") -> ? :삼항 연산자 없음
        Text(if (todoItem.isDone) "✅" else "❌")
        Text(todoItem.title)
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    Week5_ComposeUITheme {
        TodoRow(TodoItem(title = "Test", isDone = true))
    }
}