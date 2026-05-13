package com.example.netflix

import com.google.android.material.bottomnavigation.BottomNavigationView
import android.content.Intent
import android.os.Bundle
import android.provider.MediaStore
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import android.widget.Toast
import androidx.core.net.toUri

class HomeActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_home)

        val btnMaps = findViewById<Button>(R.id.btnMaps)
        val btnCamera = findViewById<Button>(R.id.btnCamera)
        val btnShare = findViewById<Button>(R.id.btnShare)
        val btnNews = findViewById<Button>(R.id.btnNews)
        val btnSocial = findViewById<Button>(R.id.btnSocial)

        val bottomNav = findViewById<BottomNavigationView>(R.id.bottomNavigation)

        btnMaps.setOnClickListener {
            val intent = Intent(
                Intent.ACTION_VIEW,
                "geo:0,0?q=Jayapura".toUri()
            )
            startActivity(intent)
        }

        btnCamera.setOnClickListener {
            val intent = Intent(MediaStore.ACTION_IMAGE_CAPTURE)
            startActivity(intent)
        }

        btnShare.setOnClickListener {
            val intent = Intent(Intent.ACTION_SEND)
            intent.type = "text/plain"
            intent.putExtra(
                Intent.EXTRA_TEXT,
                "Halo, saya sedang memakai aplikasi Netflix Android."
            )
            startActivity(Intent.createChooser(intent, "Kirim teks melalui"))
        }

        btnNews.setOnClickListener {
            val intent = Intent(
                Intent.ACTION_VIEW,
                "https://news.google.com".toUri()
            )
            startActivity(intent)
        }

        btnSocial.setOnClickListener {
            val intent = Intent(
                Intent.ACTION_VIEW,
                "https://www.instagram.com".toUri()
            )
            startActivity(intent)
        }

        bottomNav.setOnItemSelectedListener {

            when (it.itemId) {

                R.id.navigation_home -> {
                    Toast.makeText(this, "Home", Toast.LENGTH_SHORT).show()
                    true
                }

                R.id.navigation_search -> {
                    Toast.makeText(this, "Search", Toast.LENGTH_SHORT).show()
                    true
                }

                R.id.navigation_download -> {
                    Toast.makeText(this, "Download", Toast.LENGTH_SHORT).show()
                    true
                }

                R.id.navigation_profile -> {
                    Toast.makeText(this, "Profile", Toast.LENGTH_SHORT).show()
                    true
                }

                else -> false
            }
        }
    }
}