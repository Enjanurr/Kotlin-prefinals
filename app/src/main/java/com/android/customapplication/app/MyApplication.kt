package com.android.customapplication.app

import android.app.Application
import android.util.Log
import com.android.customapplication.data.UserInfo

class MyApplication : Application() {

    val username = "admin"
    val password = "123456"

    private var userInfo = UserInfo()

    override fun onCreate() {
        super.onCreate()
        // Initialize here
        Log.e("MyApplicatoin", "onCreate() - initialize data here")
    }

    fun getUserInfo(): UserInfo = this.userInfo
    fun setUserInfo(userInfo: UserInfo) {
        this.userInfo = userInfo
    }
}