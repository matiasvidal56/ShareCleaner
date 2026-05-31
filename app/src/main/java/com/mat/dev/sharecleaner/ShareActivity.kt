package com.mat.dev.sharecleaner

import android.content.ComponentName
import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.mat.dev.urlcleaner.core.UrlCleaner

class ShareActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Initialize the URL cleaner engine
        UrlCleaner.init(this)

        if (intent?.action == Intent.ACTION_SEND) {
            val sharedText = intent.getStringExtra(Intent.EXTRA_TEXT) ?: ""

            if (sharedText.isNotBlank()) {
                // Now UrlCleaner.clean returns a CleanResult object
                val result = UrlCleaner.clean(sharedText)

                // Use the sanitized URL from the result
                startReShareIntent(result.url)
            }
        }

        // Finish the activity to remain invisible to the user
        finish()
    }

    private fun startReShareIntent(cleanText: String) {
        val sendIntent = Intent().apply {
            action = Intent.ACTION_SEND
            putExtra(Intent.EXTRA_TEXT, cleanText)
            type = "text/plain"
        }

        // Title for the share chooser
        val chooser = Intent.createChooser(sendIntent, "Share Clean Link")

        // Exclude this app from the chooser to prevent an infinite sharing loop
        val selfComponent = ComponentName(packageName, this.javaClass.name)
        chooser.putExtra(Intent.EXTRA_EXCLUDE_COMPONENTS, arrayOf(selfComponent))

        // Important: Use FLAG_ACTIVITY_NEW_TASK because we are calling finish() immediately
        chooser.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        startActivity(chooser)
    }
}