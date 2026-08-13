package com.yoesuv.switchtheme

import android.app.Application
import com.yoesuv.switchtheme.utils.PreferencesHelper

class MyApp : Application() {
    companion object {
        lateinit var prefHelper: PreferencesHelper
            private set
    }

    override fun onCreate() {
        super.onCreate()
        prefHelper = PreferencesHelper(this)
    }
}
