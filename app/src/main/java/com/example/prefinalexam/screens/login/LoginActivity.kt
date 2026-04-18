package com.example.prefinalexam.screens.login

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import com.example.prefinalexam.R
import com.example.prefinalexam.app.CustomApp
import com.example.prefinalexam.screens.home.HomeActivity
import com.example.prefinalexam.utils.getEditTextValue
import com.example.prefinalexam.utils.showToast

class LoginActivity : Activity() , LoginContract.View{
    // LoginActivity inherits Activity and implements the View interface from MVP contract

    lateinit var loginPresenter:LoginPresenter
    // declares the Presenter reference (initialized later inside onCreate)

    override fun onCreate(savedInstanceState: Bundle?) {
        // lifecycle method called when the Activity is first created

        super.onCreate(savedInstanceState)
        // calls parent Activity's onCreate to properly initialize Android lifecycle

        setContentView(R.layout.activity_login)
        // connects this Activity to its XML layout UI

        loginPresenter = LoginPresenter(this,LoginModel(application as CustomApp)) // load the Presenter functions
     // creates Presenter object and injects View (this Activity) and Model dependencies


        val buttonLogin = findViewById<Button>(R.id.buttonLogin) // get the button

        buttonLogin.setOnClickListener {
            val username = getEditTextValue(R.id.edittextUsername)  // get the username with utils
            val password = getEditTextValue(R.id.edittextPassword)  // get the password with utils

            loginPresenter.login(username,password)          // check if correct
        }
    }

    override fun showHomeScreen() {
        startActivity(Intent(this,HomeActivity::class.java))
        finish()
    }
    
    override fun showSuccessMessage() {
        showToast("Login Successful")
    }

    override fun showInvalidCredentialsMessage() {
        showToast("Invalid credentials")
    }

    override fun showEmptyMessage() {
        showToast("Fields must not be empty")
    }
}