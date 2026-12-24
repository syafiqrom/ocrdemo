package com.example.ocrdemo

import android.app.Application
import com.google.firebase.database.FirebaseDatabase

class App : Application() {
    override fun onCreate() {
        super.onCreate()
        ThemeStore.apply(this)
        // Keeps unsent numbers on disk. Must run before any other database call.
        FirebaseDatabase.getInstance(BuildConfig.DB_URL).setPersistenceEnabled(true)
    }
}