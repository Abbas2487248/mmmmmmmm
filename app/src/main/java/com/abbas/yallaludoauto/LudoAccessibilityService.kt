package com.abbas.yallaludoauto

import android.accessibilityservice.AccessibilityService
import android.view.accessibility.AccessibilityEvent

/** Starter service: intentionally passive; no game taps are issued in v0.1. */
class LudoAccessibilityService : AccessibilityService() {
    override fun onAccessibilityEvent(event: AccessibilityEvent?) { }
    override fun onInterrupt() { }
}