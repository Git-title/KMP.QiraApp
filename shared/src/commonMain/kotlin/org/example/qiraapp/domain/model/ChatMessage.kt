package org.example.qiraapp.domain.model

data class ChatMessage(
    val id: Long,
    val role: Role,
    val content: String,
    val status: Status,
    val createdAtMillis: Long = 0L,
) {
    val text: String get() = content
    val isFromUser: Boolean get() = role == Role.USER
    val isError: Boolean get() = status == Status.FAILED
}

enum class Role {
    USER,
    ASSISTANT,
}

enum class Status {
    SENDING,
    SENT,
    FAILED,
}
