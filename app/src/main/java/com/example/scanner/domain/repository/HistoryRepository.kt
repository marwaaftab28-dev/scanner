package com.example.scanner.domain.repository

import com.example.scanner.domain.model.HistoryItem
import kotlinx.coroutines.flow.Flow
import com.example.scanner.data.local.HistoryEntity

interface HistoryRepository {

    fun getScanHistory(): Flow<List<HistoryEntity>>

    fun getCreateHistory(): Flow<List<HistoryEntity>>

    fun getAllHistory(): Flow<List<HistoryEntity>>

    suspend fun insert(item: HistoryEntity)

    suspend fun delete(item: HistoryEntity)

    suspend fun deleteAll()
}