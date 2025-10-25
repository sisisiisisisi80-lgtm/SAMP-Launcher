package com.eightrp.launcher

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity

class LauncherActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Set the content view to the launcher layout (if applicable)
        // setContentView(R.layout.activity_launcher)

        // Start the InstallActivity or StartActivity based on your logic
        val intent = Intent(this, InstallActivity::class.java)
        startActivity(intent)
        finish()
    }
}