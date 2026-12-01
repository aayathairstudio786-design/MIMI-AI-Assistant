package com.mimi.assistant.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.google.firebase.Firebase
import com.google.firebase.ai.ai
import com.google.firebase.ai.type.GenerativeBackend
import com.mimi.assistant.ui.components.OrbState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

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

    private val model = Firebase.ai(
        backend = GenerativeBackend.googleAI()
    ).generativeModel("gemini-3.5-flash")

    private val chat = model.startChat()

    fun send(text: String) {
        val clean = text.trim()
        if (clean.isEmpty()) return

        _state.update { s ->
            s.copy(
                messages = s.messages + ChatMessage(
                    nextId++, clean, fromUser = true
                )
            )
        }

        viewModelScope.launch {
            try {
                val response = chat.sendMessage(clean)
                val answer = response.text
                    ?.takeIf { it.isNotBlank() }
                    ?: "Sorry, I couldn't generate a response. Please try again."

                _state.update { s ->
                    s.copy(
                        messages = s.messages + ChatMessage(
                            nextId++, answer, fromUser = false
                        )
                    )
                }
            } catch (e: Exception) {
                _state.update { s ->
                    s.copy(
                        messages = s.messages + ChatMessage(
                            nextId++,
                            "Sorry, something went wrong: ${e.localizedMessage ?: "Please try again."}",
                            fromUser = false
                        )
                    )
                }
            }
        }
    }

    fun toggleMic() {
        _state.update { s ->
            s.copy(
                orb = if (s.orb == OrbState.Listening) {
                    OrbState.Idle
                } else {
                    OrbState.Listening
                }
            )
        }
    }
}
