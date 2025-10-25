package com.eightrp.launcher

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Set the content view to the main layout
        setContentView(R.layout.activity_main)

        // Start the InstallActivity
        val intent = Intent(this, InstallActivity::class.java)
        startActivity(intent)
        finish()
    }
}