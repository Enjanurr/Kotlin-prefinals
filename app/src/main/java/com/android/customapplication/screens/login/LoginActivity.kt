package com.android.customapplication.screens.login

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import com.android.customapplication.R
import com.android.customapplication.app.MyApplication
import com.android.customapplication.data.UserInfo
import com.android.customapplication.screens.dashboard.DashboardActivity
import com.android.customapplication.utils.getEditTextValue
import com.android.customapplication.utils.showToast

class LoginActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        val buttonLogin = findViewById<Button>(R.id.buttonLogin)
        buttonLogin.setOnClickListener {
            val username = getEditTextValue(R.id.edittextUsername)
            val password = getEditTextValue(R.id.edittextPassword)

            if (!username.isNullOrEmpty() && !password.isNullOrEmpty()) {
                val myApplication = application as MyApplication
                if (username.equals(myApplication.username, false)
                    && password.equals(myApplication.password, false)) {

                    val userInfo = UserInfo(username, password)
                    myApplication.setUserInfo(userInfo)

                    startActivity(Intent(this, DashboardActivity::class.java))

                    showToast("Login successful!")
                } else {
                    showToast("Login failed!")
                }
            } else {
                showToast("Fields must not be empty")
            }
        }

    }
}