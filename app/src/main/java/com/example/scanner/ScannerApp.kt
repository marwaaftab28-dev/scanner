package com.example.scanner

import android.app.Application
import com.example.scanner.di.appModule
import com.example.scanner.di.databaseModule
import com.example.scanner.di.repositoryModule
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.startKoin

class ScannerApp : Application() {
    override fun onCreate() {
        super.onCreate()
        startKoin {
            androidContext(this@ScannerApp)
            modules(listOf(appModule, databaseModule, repositoryModule))
        }
    }
}
