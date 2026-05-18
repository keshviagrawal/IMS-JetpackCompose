package com.ims.prototype.data

import android.app.Application

class ImsApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        AppRepository.initialize(this)
    }
}
