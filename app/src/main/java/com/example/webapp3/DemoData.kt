package com.example.webapp3

import android.app.Application

import com.example.webapp3.data.local.DemoDataDatabase
import com.example.webapp3.data.repository.GpsRepository
import com.example.webapp3.data.session.SessionManager
import com.example.webapp3.data.local.FileStorageManager
import com.example.webapp3.data.repository.AudioRepository
import com.example.webapp3.data.repository.MediaRepository
class DemoData : Application() {

    val database     by lazy { DemoDataDatabase.getInstance(this) }
    val fileStorage  by lazy { FileStorageManager(this) }
    val sessionManager by lazy { SessionManager(this) }

    val gpsRepository by lazy {
        GpsRepository(database.gpsGoogleDao(), database.gpsSensorsDao())
    }
    val mediaRepository by lazy {
        MediaRepository(database.mediaDao(), fileStorage)
    }
    val audioRepository by lazy {
        AudioRepository(database.audioDao(), fileStorage)
    }
}