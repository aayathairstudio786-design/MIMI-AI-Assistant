package com.mimi.assistant.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.mimi.assistant.ui.UiState
import com.mimi.assistant.ui.components.InputBar
import com.mimi.assistant.ui.components.MessageBubble
import com.mimi.assistant.ui.components.OrbState
import com.mimi.assistant.ui.theme.TextHigh

@Composable
fun ChatScreen(ui: UiState, onSend: (String) -> Unit, onMic: () -> Unit) {
    var draft by rememberSaveable { mutableStateOf("") }
    val listState = rememberLazyListState()

    LaunchedEffect(ui.messages.size) {
        if (ui.messages.isNotEmpty()) listState.animateScrollToItem(ui.messages.lastIndex)
    }

    Column(
        Modifier
            .fillMaxSize()
            .padding(horizontal = 20.dp)
            .imePadding()
    ) {
        Text(
            "Chat",
            style = MaterialTheme.typography.titleMedium,
            color = TextHigh,
            modifier = Modifier.padding(top = 16.dp, bottom = 12.dp)
        )
        LazyColumn(
            state = listState,
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(ui.messages, key = { it.id }) { MessageBubble(it) }
        }
        InputBar(
            value = draft,
            onValueChange = { draft = it },
            onSend = {
                onSend(draft)
                draft = ""
            },
            onMic = onMic,
            micActive = ui.orb == OrbState.Listening,
            modifier = Modifier.padding(vertical = 10.dp)
        )
    }
}
