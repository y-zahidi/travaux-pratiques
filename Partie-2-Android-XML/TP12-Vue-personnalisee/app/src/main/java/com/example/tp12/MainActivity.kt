package com.example.tp12

import android.os.Bundle
import android.view.View
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    private lateinit var progression: ProgressView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val root = findViewById<View>(R.id.root)
        val left = root.paddingLeft
        val top = root.paddingTop
        val right = root.paddingRight
        val bottom = root.paddingBottom
        ViewCompat.setOnApplyWindowInsetsListener(root) { v, insets ->
            val bars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(left + bars.left, top + bars.top, right + bars.right, bottom + bars.bottom)
            insets
        }
        ViewCompat.requestApplyInsets(root)

        progression = findViewById(R.id.progressView)
        progression.progression = savedInstanceState?.getInt(KEY_PROGRESSION) ?: 0

        findViewById<Button>(R.id.btnAugmenter).setOnClickListener {
            progression.progression = progression.progression + 10
        }
        findViewById<Button>(R.id.btnReset).setOnClickListener {
            progression.progression = 0
        }
    }

    override fun onSaveInstanceState(outState: Bundle) {
        outState.putInt(KEY_PROGRESSION, progression.progression)
        super.onSaveInstanceState(outState)
    }

    companion object {
        private const val KEY_PROGRESSION = "progression"
    }
}
