package com.vs.resumeonfire

import android.content.Intent
import android.media.MediaPlayer
import android.os.Bundle
import android.view.View
import android.view.animation.AnimationUtils
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class LoginActivity : AppCompatActivity() {

    private lateinit var mainLoginView: View
    private lateinit var googleInputView: View
    private lateinit var phoneInputView: View

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        mainLoginView = findViewById(R.id.mainLoginView)
        googleInputView = findViewById(R.id.googleInputView)
        phoneInputView = findViewById(R.id.phoneInputView)

        val logoText = findViewById<TextView>(R.id.logoText)
        val titleText = findViewById<TextView>(R.id.titleText)
        val subtitleText = findViewById<TextView>(R.id.subtitleText)
        val googleBtn = findViewById<Button>(R.id.googleLoginBtn)
        val phoneBtn = findViewById<Button>(R.id.phoneLoginBtn)
        val emailBtn = findViewById<Button>(R.id.emailLoginBtn)

        // Google view elements
        val googleEmail = findViewById<EditText>(R.id.googleEmail)
        val googlePassword = findViewById<EditText>(R.id.googlePassword)
        val googleSubmitBtn = findViewById<Button>(R.id.googleSubmitBtn)

        // Phone view elements
        val phoneNumber = findViewById<EditText>(R.id.phoneNumber)
        val otpInput = findViewById<EditText>(R.id.otpInput)
        val phoneSubmitBtn = findViewById<Button>(R.id.phoneSubmitBtn)

        // Initial state for animation
        val initialViews = listOf(logoText, titleText, subtitleText, googleBtn, phoneBtn, emailBtn)
        initialViews.forEach { it.visibility = View.INVISIBLE }

        // Start animations
        logoText.post {
            animateView(logoText, 0)
            animateView(titleText, 200)
            animateView(subtitleText, 400)
            animateView(googleBtn, 600)
            animateView(phoneBtn, 800)
            animateView(emailBtn, 1000)
        }

        googleBtn.setOnClickListener {
            showView(googleInputView)
        }

        phoneBtn.setOnClickListener {
            showView(phoneInputView)
        }

        googleSubmitBtn.setOnClickListener {
            val email = googleEmail.text.toString()
            val pass = googlePassword.text.toString()
            if (email.contains("@") && pass.length >= 6) {
                navigateToMain()
            } else {
                Toast.makeText(this, "Enter correct ID and Password (min 6 chars)", Toast.LENGTH_SHORT).show()
            }
        }

        var isOtpSent = false
        phoneSubmitBtn.setOnClickListener {
            val phone = phoneNumber.text.toString()
            if (!isOtpSent) {
                if (phone.length == 10) {
                    otpInput.visibility = View.VISIBLE
                    phoneSubmitBtn.text = "Login"
                    isOtpSent = true
                    Toast.makeText(this, "OTP sent to $phone", Toast.LENGTH_SHORT).show()
                } else {
                    Toast.makeText(this, "Enter a valid 10-digit number", Toast.LENGTH_SHORT).show()
                }
            } else {
                val otp = otpInput.text.toString()
                if (otp.length == 6) {
                    navigateToMain()
                } else {
                    Toast.makeText(this, "Enter 6-digit OTP", Toast.LENGTH_SHORT).show()
                }
            }
        }
        
        emailBtn.setOnClickListener {
            Toast.makeText(this, "Email login coming soon...", Toast.LENGTH_SHORT).show()
        }
    }

    private fun showView(targetView: View) {
        val fadeOut = AnimationUtils.loadAnimation(this, android.R.anim.fade_out)
        val fadeIn = AnimationUtils.loadAnimation(this, android.R.anim.fade_in)

        mainLoginView.startAnimation(fadeOut)
        mainLoginView.visibility = View.GONE

        targetView.visibility = View.VISIBLE
        targetView.startAnimation(fadeIn)
    }

    override fun onBackPressed() {
        if (googleInputView.visibility == View.VISIBLE || phoneInputView.visibility == View.VISIBLE) {
            googleInputView.visibility = View.GONE
            phoneInputView.visibility = View.GONE
            mainLoginView.visibility = View.VISIBLE
            mainLoginView.startAnimation(AnimationUtils.loadAnimation(this, android.R.anim.fade_in))
        } else {
            super.onBackPressed()
        }
    }

    private fun navigateToMain() {
        playSound()
        startActivity(Intent(this, MainActivity::class.java))
        finish()
    }

    private fun playSound() {
        try {
            val mediaPlayer = MediaPlayer.create(this, R.raw.login_sound)
            mediaPlayer?.setOnCompletionListener { it.release() }
            mediaPlayer?.start()
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    private fun animateView(view: View, delay: Long) {
        view.postDelayed({
            view.visibility = View.VISIBLE
            val animation = AnimationUtils.loadAnimation(this, android.R.anim.fade_in)
            animation.duration = 800
            view.startAnimation(animation)
            view.translationY = 50f
            view.animate().translationY(0f).setDuration(800).start()
        }, delay)
    }
}
