package com.example.experiment9
import android.content.ActivityNotFoundException
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Button to open a webpage
        val btnOpenWebPage: Button = findViewById(R.id.btnOpenWebPage)
        btnOpenWebPage.setOnClickListener {
            val webPageIntent = Intent(Intent.ACTION_VIEW, Uri.parse("https://www.google.com"))
            startActivity(webPageIntent)
        }

        // Button to share text
        val btnShareText: Button = findViewById(R.id.btnShareText)
        btnShareText.setOnClickListener {
            val shareIntent = Intent(Intent.ACTION_SEND).apply {
                type = "text/plain"
                putExtra(Intent.EXTRA_TEXT, "Check out this amazing app!")
            }
            startActivity(Intent.createChooser(shareIntent, "Share via"))
        }

        // Button to send an email
        val btnSendEmail: Button = findViewById(R.id.btnSendEmail)
        btnSendEmail.setOnClickListener {
            val emailIntent = Intent(Intent.ACTION_SEND).apply {
                type = "message/rfc822" // Ensures email apps handle this
                putExtra(Intent.EXTRA_EMAIL, arrayOf("example@gmail.com")) // Replace with recipient's email
                putExtra(Intent.EXTRA_SUBJECT, "Hello from Kotlin App!")
                putExtra(Intent.EXTRA_TEXT, "This is the body of the email.")
            }

            try {
                startActivity(Intent.createChooser(emailIntent, "Choose an email client"))
            } catch (e: ActivityNotFoundException) {
                Toast.makeText(this, "No email clients installed.", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
