package com.yoesuv.switchtheme

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.app.AppCompatDelegate
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import com.yoesuv.switchtheme.databinding.ActivityMainBinding
import com.yoesuv.switchtheme.utils.insetsPadding

const val IS_DARK = "isDarkTheme"

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupToolbar()
        setupSwitch()
        setupButton()
        setupEdgeToEdge()
    }

    private fun setupToolbar() {
        setSupportActionBar(binding.toolbar)
        supportActionBar?.setDisplayShowTitleEnabled(false)
    }

    private fun setupSwitch() {
        val isDarkEnable = MyApp.prefHelper.getBoolean(IS_DARK)
        binding.switchTheme.isChecked = isDarkEnable
        setupDarkMode(isDarkEnable)
        binding.switchTheme.setOnCheckedChangeListener { _, isChecked ->
            setupDarkMode(isChecked)
        }
    }

    private fun setupButton() {
        binding.btnExit.setOnClickListener {
            MaterialAlertDialogBuilder(this, R.style.DialogTheme)
                .setTitle(R.string.exit)
                .setMessage(R.string.exit_message)
                .setPositiveButton(android.R.string.ok) { _, _ -> finish() }
                .setNegativeButton(android.R.string.cancel, null)
                .show()
        }
    }

    private fun setupDarkMode(isDarkMode: Boolean) {
        val night =
            if (isDarkMode) AppCompatDelegate.MODE_NIGHT_YES else AppCompatDelegate.MODE_NIGHT_NO
        AppCompatDelegate.setDefaultNightMode(night)
        MyApp.prefHelper.setBoolean(IS_DARK, isDarkMode)
    }

    private fun setupEdgeToEdge() {
        insetsPadding(binding.corMain, top = true)
    }
}
