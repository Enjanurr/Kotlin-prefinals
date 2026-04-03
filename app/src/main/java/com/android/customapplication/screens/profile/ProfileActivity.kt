package com.android.customapplication.screens.profile

import android.app.Activity
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import com.android.customapplication.R
import com.android.customapplication.app.MyApplication
import com.android.customapplication.data.UserInfo
import com.android.customapplication.utils.disableEditText
import com.android.customapplication.utils.enableEditText
import com.android.customapplication.utils.getEditTextValue
import com.android.customapplication.utils.setEditTextValue

class ProfileActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_profile)

        val myApplication = application as MyApplication
        myApplication.getUserInfo().username?.let {
            setEditTextValue(R.id.edittextUsername, it)
        }

        myApplication.getUserInfo().password?.let {
            setEditTextValue(R.id.edittextPassword, it)
        }

        myApplication.getUserInfo().firstname?.let {
            setEditTextValue(R.id.edittextFirstname, it)
        }

        myApplication.getUserInfo().lastname?.let {
            setEditTextValue(R.id.edittextLastname, it)
        }

        val buttonEditSave = findViewById<Button>(R.id.buttonEditSave)
        buttonEditSave.setOnClickListener {
            if (buttonEditSave.text.toString().equals("Edit", true)) {
                buttonEditSave.setText("Save")
                enableEditText(R.id.edittextUsername)
                enableEditText(R.id.edittextPassword)
                enableEditText(R.id.edittextFirstname)
                enableEditText(R.id.edittextLastname)
            } else {
                buttonEditSave.setText("Edit")
                disableEditText(R.id.edittextUsername)
                disableEditText(R.id.edittextPassword)
                disableEditText(R.id.edittextFirstname)
                disableEditText(R.id.edittextLastname)

                val userInfo = UserInfo(getEditTextValue(R.id.edittextUsername),
                    getEditTextValue(R.id.edittextPassword)
                ).apply {
                    firstname =  getEditTextValue(R.id.edittextFirstname)
                    lastname =  getEditTextValue(R.id.edittextLastname)
                }

                myApplication.setUserInfo(userInfo)
            }
        }

    }
}