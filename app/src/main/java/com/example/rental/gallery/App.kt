package com.example.rental.gallery

import android.app.Application
import android.util.Log

class App : Application() {
    override fun onCreate() {
        super.onCreate()
        FaceSdk.start(this) { ok, message -> Log.i("renter-roster", "engine ready=$ok ($message)") }
    }
}
