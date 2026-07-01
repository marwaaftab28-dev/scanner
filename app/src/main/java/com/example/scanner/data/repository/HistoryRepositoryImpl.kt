package com.example.scanner.data.repository
import com.example.scanner.data.local.HistoryDao
import com.example.scanner.data.local.HistoryEntity
import com.example.scanner.domain.repository.HistoryRepository
import kotlinx.coroutines.flow.Flow

class HistoryRepositoryImpl(
    private val dao: HistoryDao
) : HistoryRepository {
    override fun getScanHistory(): Flow<List<HistoryEntity>> = dao.getHistoryByType("Scan")
    override fun getCreateHistory(): Flow<List<HistoryEntity>> = dao.getHistoryByType("Create")
    override fun getAllHistory(): Flow<List<HistoryEntity>> = dao.getAllHistory()
    override suspend fun insert(item: HistoryEntity) {
        dao.insertHistory(item)
    }
    override suspend fun delete(item: HistoryEntity) {
        dao.deleteHistory(item)
    }
    override suspend fun deleteAll() {
        dao.deleteAll()
    }
}
