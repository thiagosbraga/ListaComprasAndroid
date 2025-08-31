package com.example.shoppinglist

import android.app.Application
import com.example.shoppinglist.di.appModule
import org.koin.android.ext.koin.androidContext
import org.koin.android.ext.koin.androidLogger
import org.koin.core.context.startKoin
import org.koin.core.logger.Level

class MainApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        startKoin {
            androidLogger(Level.ERROR) // Use Level.DEBUG for more logs
            androidContext(this@MainApplication)
            modules(appModule)
        }
    }
}
