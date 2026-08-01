package com.example.ghrce.utils

import android.content.Context
import com.example.ghrce.model.Version

object VersionManager {

    private const val PREF = "version"

    fun save(context: Context, version: Version) {
        val prefs = context.getSharedPreferences("app_version", Context.MODE_PRIVATE)
        prefs.edit()
            .putInt("notes_version", version.notes_version)
            .putInt("practical_version", version.practical_version)
            .putInt("pyq_version", version.pyq_version)
            .apply()
    }

    fun get(context: Context): Version {
        val prefs = context.getSharedPreferences("app_version", Context.MODE_PRIVATE)
        return Version(
            prefs.getInt("notes_version", 0),
            prefs.getInt("practical_version", 0),
            prefs.getInt("pyq_version", 0)
        )
    }

}