package org.example.qiraapp.domain

import kotlinx.coroutines.flow.Flow
import org.example.qiraapp.domain.model.ChatMessage
import org.example.qiraapp.domain.model.Role
import org.example.qiraapp.domain.model.Status

interface ChatRepository {
    fun observeMessages(): Flow<List<ChatMessage>>
    suspend fun insert(role: Role, content: String, status: Status): Long
    suspend fun updateStatus(id: Long, status: Status)
    suspend fun delete(id: Long)
    suspend fun clear()
    suspend fun markInterruptedAsFailed() // 启动时把遗留 SENDING 置为 FAILED
}