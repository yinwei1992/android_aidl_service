package com.yw.app2.component

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.yw.app2.vm.HomeViewModel

@Composable
fun HomePage(viewModel: HomeViewModel= viewModel()) {

    val input = remember { mutableStateOf("") }

    // 获取当前Context
    val context = LocalContext.current

    LaunchedEffect(Unit){
        viewModel.bindService(context)
    }

    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // 文本
        Text(
            text = "收到的数据：${viewModel.message.value}",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(24.dp)) // 文本和按钮之间留空

        TextField(
            value = input.value,
            onValueChange = { input.value = it },
            placeholder = { Text("输入消息") }
        )
        Spacer(modifier = Modifier.height(24.dp))
        // 按钮
        Button(
            onClick = {
                viewModel.sendMessage(input.value)
            }
        ) {
            Text(text = "点击我")
        }
    }
}