package com.zhaevik.ai

import androidx.compose.runtime.Composable
import com.zhaevik.ai.ui.chat.ChatScreen
import com.zhaevik.ai.ui.chat.ChatViewModel

@Composable
fun MainNavigation(viewModel: ChatViewModel? = null) {
    if (viewModel != null) {
        ChatScreen(viewModel = viewModel)
    } else {
        ChatScreen()
    }
}
