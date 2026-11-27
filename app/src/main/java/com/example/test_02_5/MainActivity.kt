package com.example.test_02_5

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.test_02_5.ui.theme.Test_02_5Theme


// 任务数据类
data class Task(
    val name: String,
    var done: Boolean = false
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            Test_02_5Theme {
                TaskScreen()
            }
        }
    }
}

@Composable
fun TaskScreen() {
    // 输入框内容，用 remember 保存
    var inputText by remember { mutableStateOf("") }

    // 任务列表，用 remember 保存
    val tasks = remember {
        mutableStateListOf(
            Task("学习 Column 和 Row", true),
            Task("学习状态管理"),
            Task("完成 Compose 实验")
        )
    }

    // 计算已完成数量
    val doneCount = tasks.count { it.done }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        // 标题
        Text(
            text = "课程学习任务",
            color = Color(0xFFD32F2F),
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(16.dp))

        // 输入框 + 添加按钮
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.fillMaxWidth()
        ) {
            OutlinedTextField(
                value = inputText,
                onValueChange = { inputText = it },
                placeholder = { Text("请输入学习任务") },
                modifier = Modifier.weight(1f)
            )
            Spacer(modifier = Modifier.width(8.dp))
            Button(
                onClick = {
                    if (inputText.isNotBlank()) {
                        tasks.add(Task(inputText))
                        inputText = ""
                    }
                },
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFFD32F2F)
                )
            ) {
                Text("添加")
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // 完成计数
        Text(
            text = "已完成：$doneCount / ${tasks.size}",
            color = Color.Gray,
            fontSize = 14.sp
        )

        Spacer(modifier = Modifier.height(8.dp))

        // 任务列表
        LazyColumn {
            items(tasks) { task ->
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 8.dp)
                ) {
                    Checkbox(
                        checked = task.done,
                        onCheckedChange = { task.done = it }
                    )
                    Text(
                        text = task.name,
                        modifier = Modifier.weight(1f),
                        textDecoration = if (task.done)
                            TextDecoration.LineThrough else TextDecoration.None
                    )
                    TextButton(
                        onClick = { tasks.remove(task) },
                        colors = ButtonDefaults.textButtonColors(
                            contentColor = Color(0xFFD32F2F)
                        )
                    ) {
                        Text("删除")
                    }
                }
            }
        }
    }
}
