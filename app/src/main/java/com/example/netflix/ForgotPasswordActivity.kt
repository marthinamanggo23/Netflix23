package com.example.netflix

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class ForgotPasswordActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_forgot_password)

        val email = findViewById<EditText>(R.id.etEmailForgot)
        val btnReset = findViewById<Button>(R.id.btnResetPassword)

        btnReset.setOnClickListener {
            if (email.text.toString().trim().isEmpty()) {
                Toast.makeText(this, "Masukkan email", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(this, "Link reset password dikirim", Toast.LENGTH_SHORT).show()
                finish()
            }
        }
    }
}