package com.abbas.yallaludoauto

import android.accessibilityservice.AccessibilityServiceInfo
import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.provider.Settings
import android.view.Gravity
import android.view.View
import android.view.accessibility.AccessibilityManager
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    private lateinit var status: TextView
    override fun onCreate(savedInstanceState: Bundle?) { super.onCreate(savedInstanceState); buildScreen() }
    override fun onResume() { super.onResume(); if (::status.isInitialized) refreshStatus() }

    private fun buildScreen() {
        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL; gravity = Gravity.CENTER_HORIZONTAL
            setPadding(28, 48, 28, 28); layoutDirection = View.LAYOUT_DIRECTION_RTL
        }
        layout.addView(TextView(this).apply { text = "Yalla Ludo Auto"; textSize = 27f; gravity = Gravity.CENTER })
        layout.addView(TextView(this).apply { text = "الإصدار التجريبي 0.1 — Classic 1 ضد 1"; textSize = 16f; gravity = Gravity.CENTER; setPadding(0,14,0,28) })
        status = TextView(this).apply { textSize = 17f; gravity = Gravity.CENTER; setPadding(0,10,0,24) }
        layout.addView(status)
        layout.addView(Button(this).apply { text = "تفعيل خدمة التحكم"; setOnClickListener { startActivity(Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS)) } })
        layout.addView(Button(this).apply { text = "فحص الخدمة"; setOnClickListener { refreshStatus() } })
        layout.addView(TextView(this).apply {
            text = "هذه نسخة تأسيسية: تفحص خدمة التحكم فقط. لا تنفذ نقرات ولا تلعب تلقائياً بعد. سنضيف قراءة اللوحة والنرد بعد معايرة صور فعلية من اللعبة."
            textSize = 14f; setPadding(0,28,0,0); gravity = Gravity.CENTER
        })
        setContentView(layout); refreshStatus()
    }
    private fun refreshStatus() {
        val manager = getSystemService(Context.ACCESSIBILITY_SERVICE) as AccessibilityManager
        val enabled = manager.getEnabledAccessibilityServiceList(AccessibilityServiceInfo.FEEDBACK_ALL_MASK)
            .any { it.resolveInfo.serviceInfo.packageName == packageName }
        status.text = if (enabled) "حالة الخدمة: مفعّلة ✓" else "حالة الخدمة: غير مفعّلة"
    }
}