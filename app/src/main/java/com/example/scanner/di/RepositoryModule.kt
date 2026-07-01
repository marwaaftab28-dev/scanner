package com.example.scanner.di
import com.example.scanner.data.repository.HistoryRepositoryImpl
import com.example.scanner.domain.repository.HistoryRepository
import org.koin.dsl.module
val repositoryModule = module {
    single<HistoryRepository> { HistoryRepositoryImpl(get()) }
}
