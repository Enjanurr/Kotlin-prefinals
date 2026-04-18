package com.example.prefinalexam.screens.login

class LoginContract {
    interface View{
    fun showSuccessMessage()
    fun showInvalidCredentialsMessage()
    fun showEmptyMessage()
    fun showHomeScreen()
    }
    interface Presenter{
     fun login(username:String, password:String)
    }
}