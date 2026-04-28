package com.vs.resumeonfire

import android.content.Intent
import android.media.MediaPlayer
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.app.AppCompatDelegate
import java.util.Locale

class MainActivity : AppCompatActivity() {

    lateinit var resumeInput: EditText
    lateinit var targetRole: EditText
    lateinit var output: TextView
    lateinit var toneGroup: RadioGroup
    lateinit var roastBtn: Button
    lateinit var settingsBtn: ImageButton

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        resumeInput = findViewById(R.id.resumeInput)
        targetRole = findViewById(R.id.targetRole)
        output = findViewById(R.id.output)
        toneGroup = findViewById(R.id.toneGroup)
        roastBtn = findViewById(R.id.roastBtn)
        settingsBtn = findViewById(R.id.settingsBtn)

        settingsBtn.setOnClickListener { view ->
            val popup = PopupMenu(this, view)
            popup.menu.add("Toggle Theme")
            popup.menu.add("Logout")
            
            popup.setOnMenuItemClickListener { item ->
                when (item.title) {
                    "Toggle Theme" -> {
                        val currentMode = AppCompatDelegate.getDefaultNightMode()
                        if (currentMode == AppCompatDelegate.MODE_NIGHT_YES) {
                            AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO)
                        } else {
                            AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_YES)
                        }
                    }
                    "Logout" -> {
                        playSound()
                        startActivity(Intent(this, LoginActivity::class.java))
                        finish()
                    }
                }
                true
            }
            popup.show()
        }

        roastBtn.setOnClickListener {
            val resume = resumeInput.text.toString()
            val role = targetRole.text.toString()
            val toneId = toneGroup.checkedRadioButtonId

            if (resume.isEmpty()) {
                output.text = "Paste your resume first. If you even have one."
                return@setOnClickListener
            }

            val tone = when (toneId) {
                R.id.savage -> "savage"
                R.id.pro -> "pro"
                else -> "balanced"
            }

            val result = roastResume(resume, role, tone)
            output.text = result
        }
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

    private fun roastResume(resume: String, role: String, tone: String): String {
        val resumeLower = resume.lowercase(Locale.ROOT)
        val roleLower = role.lowercase(Locale.ROOT)
        
        // Dynamic roast based on content
        val categoryRoast = when {
            resumeLower.contains("student") || resumeLower.contains("intern") -> {
                if (tone == "savage") "You're an intern, not a CEO. Stop acting like your coffee-making skills changed the world. Your 'experience' section is shorter than your attention span. A recruiter will spend 0.2 seconds on this before hitting delete."
                else "Focus more on what you learned during your internships rather than just listing tasks."
            }
            resumeLower.contains("java") || resumeLower.contains("kotlin") || resumeLower.contains("python") || resumeLower.contains("developer") -> {
                if (tone == "savage") "Oh, another 'Software Engineer'? How original. Your tech stack is as dry as this resume. Where are the actual projects? All I see is a list of buzzwords you probably googled 5 minutes ago. You're basically a professional CTRL+C CTRL+V artist."
                else "Great tech stack, but try to highlight the scale of the systems you worked on."
            }
            resumeLower.contains("manager") || resumeLower.contains("lead") -> {
                if (tone == "savage") "Manager? More like 'Professional Meeting Attender'. This resume is 90% corporate fluff and 0% actual work. You 'led a team'? They probably did all the work while you took credit. I can smell the lack of technical skills through the screen."
                else "Strong leadership signals, but could use more specific team-size and budget metrics."
            }
            resumeLower.contains("sales") || resumeLower.contains("marketing") -> {
                if (tone == "savage") "You're in sales but I don't see any dollar signs? Did you actually sell anything or just talk about it? This resume is a 'pitch' that's failing miserably. I wouldn't trust you to sell a glass of water to a man in the desert."
                else "Sales resumes need more numbers. Tell us about your quotas and conversion rates."
            }
            else -> {
                if (tone == "savage") "This resume is so boring it's legally a sedative. It says everything and nothing at the same time. It's the visual equivalent of a beige wall. You're not applying for a job, you're applying for a one-way trip to the 'Not Interested' pile."
                else "Your resume is clear, but it lacks that 'wow' factor that makes recruiters stop scrolling."
            }
        }

        val specificAdvice = when {
            resume.length < 200 -> {
                if (tone == "savage") "This is too short. Are you applying for a job or writing a tweet? Even your lack of effort has a lack of effort."
                else "This is too short. Try to add more details about your achievements."
            }
            !resume.contains("%") && !resume.contains("$") -> {
                if (tone == "savage") "No numbers? How do we know you actually did anything? You're just 'doing stuff' and 'participating'. Participation trophies don't get you jobs."
                else "Quantify your impact! Use numbers and percentages to show your results."
            }
            resumeLower.contains("responsible for") -> {
                if (tone == "savage") "Stop saying 'responsible for'. You were 'responsible for' not getting fired, and you're barely managing that. Use active verbs, if you even know what an action looks like."
                else "Use action verbs like 'Spearheaded' or 'Optimized' instead of 'responsible for'."
            }
            else -> {
                if (tone == "savage") "Your formatting is a crime against humanity. I've seen ransom notes that look more professional than this."
                else "Try to tailor this more specifically to the ${if (role.isEmpty()) "target role" else role}."
            }
        }

        val roastHeader = when (tone) {
            "savage" -> "💀 THE BRUTAL REALITY CHECK:"
            "pro" -> "💼 PROFESSIONAL FEEDBACK:"
            else -> "🔥 THE ROAST:"
        }

        val depressingClosing = if (tone == "savage") {
            "\n\n📉 REALITY CHECK:\nAt this rate, you're not just 'between jobs', you're 'between miracles'. Maybe consider a career in being a cautionary tale?"
        } else {
            ""
        }

        // MORE DYNAMIC IMPROVED VERSION
        val dynamicImprovements = StringBuilder()
        
        when {
            resumeLower.contains("kotlin") || resumeLower.contains("android") -> {
                dynamicImprovements.append("• Refactored legacy codebase to Kotlin, reducing crashes by 20% and improving app performance.\n")
                dynamicImprovements.append("• Implemented Jetpack Compose to modernize the UI, resulting in a 30% faster feature delivery.")
            }
            resumeLower.contains("python") || resumeLower.contains("backend") -> {
                dynamicImprovements.append("• Built scalable REST APIs using FastAPI, handling 10k+ requests per second with <100ms latency.\n")
                dynamicImprovements.append("• Optimized SQL queries, reducing database load by 40% and saving $2k/month in cloud costs.")
            }
            resumeLower.contains("manager") || resumeLower.contains("lead") -> {
                dynamicImprovements.append("• Spearheaded a cross-functional team of 8 to deliver a high-priority product 1 month ahead of schedule.\n")
                dynamicImprovements.append("• Mentored 3 junior developers, leading to their promotion within 6 months.")
            }
            resumeLower.contains("sales") || resumeLower.contains("marketing") -> {
                dynamicImprovements.append("• Exceeded sales quota by 150% for 4 consecutive quarters, generating $500k in new revenue.\n")
                dynamicImprovements.append("• Optimized ad spend on Google Ads, increasing ROI by 25% while maintaining the same budget.")
            }
            resumeLower.contains("student") || resumeLower.contains("intern") -> {
                dynamicImprovements.append("• Developed an automated script that saved the team 5 hours of manual work every week.\n")
                dynamicImprovements.append("• Collaborated with senior engineers to resolve 20+ critical bugs during the summer internship.")
            }
            else -> {
                dynamicImprovements.append("• Spearheaded a key project that resulted in a 15% increase in efficiency across the department.\n")
                dynamicImprovements.append("• Optimized internal processes, reducing turnaround time by 2 days for major deliverables.")
            }
        }

        val roleSpecificTip = if (role.isNotEmpty()) {
            "\n- Since you're targeting **$role**, emphasize your ${if (roleLower.contains("developer")) "technical projects" else "key wins"} related to it."
        } else {
            ""
        }

        val improved = """
$roastHeader
$categoryRoast
$specificAdvice$depressingClosing

✅ IF YOU ACTUALLY WANT A JOB, TRY THIS:
${dynamicImprovements.toString()}

💡 PRO TIPS:
- Use the 'X-Y-Z' formula: Accomplished [X] as measured by [Y], by doing [Z].
- Remove vague terms like 'passionate', 'hardworking', or 'team player'.$roleSpecificTip

🎯 Target Role: ${if (role.isEmpty()) "Not specified" else role}
        """.trimIndent()

        return improved
    }
}
