package com.mimi.assistant.ui

import androidx.lifecycle.ViewModel
import com.mimi.assistant.ui.components.OrbState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

data class ChatMessage(val id: Long, val text: String, val fromUser: Boolean)

data class UiState(
    val messages: List<ChatMessage> = listOf(
        ChatMessage(0, "Hi, I'm MIMI. Type a command or tap the mic.", fromUser = false)
    ),
    val orb: OrbState = OrbState.Idle
)

class MainViewModel : ViewModel() {
    private val _state = MutableStateFlow(UiState())
    val state: StateFlow<UiState> = _state.asStateFlow()

    private var nextId = 1L

    fun send(text: String) {
        val clean = text.trim()
        if (clean.isEmpty()) return
        _state.update { s ->
            s.copy(
                messages = s.messages +
                    ChatMessage(nextId++, clean, fromUser = true) +
                    ChatMessage(
                        nextId++,
                        "Received. The Gemini brain connects in Phase 2, so I can only acknowledge for now.",
                        fromUser = false
                    )
            )
        }
    }

    /** Phase 1 drives the orb only. Real speech recognition is wired in Phase 3. */
    fun toggleMic() {
        _state.update { s ->
            s.copy(orb = if (s.orb == OrbState.Listening) OrbState.Idle else OrbState.Listening)
        }
    }
}
