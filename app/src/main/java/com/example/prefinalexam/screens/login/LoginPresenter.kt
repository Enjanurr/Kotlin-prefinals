package com.example.prefinalexam.screens.login

class LoginPresenter(
   var view : LoginContract.View,
    val model: LoginModel
    ): LoginContract.Presenter {
    override fun login(username: String, password: String) {
        if(!username.isNullOrEmpty() && !password.isNullOrEmpty()){

            if(model.validateCredentials(username,password)) {
                view.showSuccessMessage()
                view.showHomeScreen()
            }else{
                view.showInvalidCredentialsMessage()
            }

        }else{
            view.showEmptyMessage()
        }
    }

}
