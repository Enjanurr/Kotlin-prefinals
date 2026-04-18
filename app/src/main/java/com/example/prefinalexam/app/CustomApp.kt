package com.example.prefinalexam.app

import android.app.Application
import android.util.Log

class CustomApp : Application(){

    val username = "test"
    val password = "1234"
    override fun onCreate() {
        super.onCreate()
        Log.e("Custom app","Oncreate is called")
    }
}