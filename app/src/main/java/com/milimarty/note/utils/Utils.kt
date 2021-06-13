package com.milimarty.note.utils

import android.content.Context
import android.content.res.Configuration
import android.util.TypedValue
import java.util.*

object Utils {
    fun dpToPx(dip: Float, context: Context) = TypedValue.applyDimension(
        TypedValue.COMPLEX_UNIT_DIP,
        dip,
        context.resources.displayMetrics
    )

    /**
     * use to change app language
     */
    fun changeAppLanguage(context: Context, language: String): Context? {
        var _context = context
        val locale = Locale(language)
        Locale.setDefault(locale)
        val res = _context.resources
        val config = Configuration(res.configuration)
        config.setLocale(locale)
        _context = _context.createConfigurationContext(config)
        return _context
    }
}