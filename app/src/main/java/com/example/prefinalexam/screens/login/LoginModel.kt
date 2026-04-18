package com.example.prefinalexam.screens.login

import com.example.prefinalexam.app.CustomApp

class LoginModel(val app: CustomApp) {
   fun validateCredentials(username:String,password:String):Boolean{
       return username.equals(app.username,false) && password.equals(app.password,false)
   }
}