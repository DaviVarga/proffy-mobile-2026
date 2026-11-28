package com.rafael.proffy.ui.home

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.SystemBarStyle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.updatePadding
import com.rafael.proffy.R
import com.rafael.proffy.databinding.ActivityHomeBinding
import com.rafael.proffy.ui.login.LoginActivity
import com.rafael.proffy.ui.teacherList.TeacherListActivity

class HomeActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge(statusBarStyle = SystemBarStyle.dark(android.graphics.Color.TRANSPARENT))

        val binding = ActivityHomeBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { view, insets ->
            val bars = insets.getInsets(
                WindowInsetsCompat.Type.systemBars() or WindowInsetsCompat.Type.displayCutout()
            )
            view.updatePadding(left = bars.left, right = bars.right, bottom = bars.bottom)
            binding.homeHeader.updatePadding(top = bars.top)
            insets
        }

        binding.studyCard.setOnClickListener {
            startActivity(Intent(this, TeacherListActivity::class.java))
        }
        binding.teachCard.setOnClickListener {
            Toast.makeText(this, R.string.home_teach_unavailable, Toast.LENGTH_SHORT).show()
        }
        binding.logoutButton.setOnClickListener {
            startActivity(Intent(this, LoginActivity::class.java))
            finish()
        }
    }
}
