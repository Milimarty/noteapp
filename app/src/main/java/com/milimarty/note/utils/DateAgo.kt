package com.milimarty.note.utils

import android.content.Context
import android.util.Log
import com.milimarty.note.R
import dagger.hilt.android.qualifiers.ApplicationContext
import java.text.ParseException
import java.util.*
import java.util.concurrent.TimeUnit
import javax.inject.Inject

object DateAgo {
    fun calculateLastSeen(pasTime: Date,context:Context): String {
        try {
            val nowTime = Date()
            val dateDiff: Long = nowTime.time - pasTime.time
            val second: Long = TimeUnit.MILLISECONDS.toSeconds(dateDiff)
            val minute: Long = TimeUnit.MILLISECONDS.toMinutes(dateDiff)
            val hour: Long = TimeUnit.MILLISECONDS.toHours(dateDiff)
            val day: Long = TimeUnit.MILLISECONDS.toDays(dateDiff)
            return when {
                second == 0L ->{
                    context.getString(R.string.now)
                }
                second < 60 -> {
                     "$second ${context.getString(R.string.second_ago)}"
                }
                minute < 60 -> {
                     "$minute ${context.getString(R.string.minute_ago)}"
                }
                hour < 24 -> {
                    "$hour ${context.getString(R.string.hour_ago)}"
                }
                day >= 7 -> {
                     when {
                        day > 360 -> {
                            "${(day / 360)} ${context.getString(R.string.year_ago)}"
                        }
                        day > 30 -> {
                            "${(day / 30)} ${context.getString(R.string.month_ago)}"

                        }
                        else -> {
                            "${(day / 7)} ${context.getString(R.string.week_ago)}"
                        }
                    }
                }
                day < 7 -> {
                     "$day ${context.getString(R.string.day_ago)}"
                }
                else -> ""
            }
        } catch (e: ParseException) {
            e.printStackTrace()
            Log.d("DATE_AGO", e.message.toString())
            return ""
        }

    }
}