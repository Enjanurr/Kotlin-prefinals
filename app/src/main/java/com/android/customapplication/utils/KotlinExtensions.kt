package com.android.customapplication.utils

import android.app.Activity
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast

fun Activity.getEditTextValue(id: Int): String {
    return (findViewById<EditText>(id)).text.toString()
}

fun Activity.setEditTextValue(id: Int, data: String) {
    return (findViewById<EditText>(id)).setText(data)
}

fun Activity.setTextValue(id: Int, data: String) {
    return (findViewById<TextView>(id)).setText(data)
}

fun Activity.disableEditText(id: Int) {
    (findViewById<EditText>(id)).isEnabled = false
}

fun Activity.enableEditText(id: Int) {
    (findViewById<EditText>(id)).isEnabled = true
}

fun Activity.showToast(message: String) {
    Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
}

