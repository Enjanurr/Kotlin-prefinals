package com.android.customapplication.screens.dashboard

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.ArrayAdapter
import android.widget.ImageView
import android.widget.ListView
import android.widget.TextView
import com.android.customapplication.R
import com.android.customapplication.app.MyApplication
import com.android.customapplication.data.UserInfo
import com.android.customapplication.screens.profile.ProfileActivity
import com.android.customapplication.utils.setTextValue

class DashboardActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_dashboard)

        val myApplication = application as MyApplication

        setTextValue(R.id.textviewWelcome, "Welcome back ${myApplication.getUserInfo().username}!")

        (findViewById<ImageView>(R.id.imageviewProfile)).setOnClickListener {
            startActivity(Intent(this, ProfileActivity::class.java))
        }

        if (myApplication.getUserInfo().contacts.isEmpty()) {
            (findViewById<TextView>(R.id.textviewEmptyView)).visibility = View.VISIBLE
        } else {
            (findViewById<TextView>(R.id.textviewEmptyView)).visibility = View.GONE
        }

        val listView = findViewById<ListView>(R.id.listview)

        val adapterView = ArrayAdapter(
            this,
            android.R.layout.simple_list_item_1,
            myApplication.getUserInfo().contacts
        )

        myApplication.getUserInfo().contacts.isNotEmpty().let {
            listView.adapter = adapterView
        }

        (findViewById<ImageView>(R.id.imageviewAddContact)).setOnClickListener {
            val userInfo = UserInfo(
                "Contact ${myApplication.getUserInfo().contacts.size + 1}",
                "${myApplication.getUserInfo().contacts.size + 1}"
            )

            myApplication.getUserInfo().contacts.add(userInfo)

            adapterView.notifyDataSetChanged()

            (findViewById<TextView>(R.id.textviewEmptyView)).visibility = View.GONE

        }
    }
}