package com.example.school.compose

import android.app.Application
import android.util.Log

class App : Application() {
    override fun onCreate() {
        super.onCreate()
        FaceSdk.start(this) { ok, message -> Log.i("pickup-compose-app", "engine ready=$ok ($message)") }
    }
}
