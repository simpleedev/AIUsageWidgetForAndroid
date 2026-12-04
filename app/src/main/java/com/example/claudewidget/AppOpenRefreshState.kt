package com.example.claudewidget

import androidx.lifecycle.ViewModel

/** Survives activity recreation so rotation does not request another app-open refresh. */
class AppOpenRefreshState : ViewModel() {
    var refreshOnStart = true
}
