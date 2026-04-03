package com.android.customapplication.data

data class UserInfo (
    var username: String ?= "",
    var password: String ?= "",
) {
    var firstname: String = ""
    var lastname: String = ""

    var contacts = mutableListOf<UserInfo>()
}