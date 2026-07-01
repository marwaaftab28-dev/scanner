package com.example.scanner.data.local
import androidx.room.Entity
import androidx.room.PrimaryKey
@Entity(tableName = "history_table")
data class HistoryEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val title: String,
    val content: String,
    val date: String,
    val type: String
)
