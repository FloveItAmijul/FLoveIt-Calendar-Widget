package com.amijul.floveitcalendar.data

import android.content.Context
import androidx.glance.GlanceId
import androidx.glance.action.ActionParameters
import androidx.glance.appwidget.action.ActionCallback
import com.amijul.floveitcalendar.updateMonth

class NextMonthAction: ActionCallback {
    override suspend fun onAction(context: Context, glanceId: GlanceId, parameters: ActionParameters) {
        updateMonth(context, glanceId) { it.plusMonths(1)}
    }
}


