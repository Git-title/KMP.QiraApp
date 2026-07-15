package org.example.qiraapp.presentation.chat

import org.example.qiraapp.domain.model.ChatMessage

data class ChatState(
    val messages: List<ChatMessage> = emptyList(),
    val input: String = "",
    val isLoadingHistory: Boolean = true,
) {
    val canSend: Boolean
        get() = input.isNotBlank()
}

sealed interface ChatIntent {
    data class InputChanged(val text: String) : ChatIntent
    data object Send : ChatIntent
    data class Retry(val messageId: Long) : ChatIntent
    data class Delete(val messageId: Long) : ChatIntent
    data object ClearHistory : ChatIntent
}

sealed interface ChatEffect {
    data object ScrollToBottom : ChatEffect
}
