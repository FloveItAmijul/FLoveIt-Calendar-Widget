package com.amijul.floveitcalendar

import android.content.Context
import androidx.glance.GlanceId
import androidx.glance.appwidget.state.updateAppWidgetState
import com.amijul.floveitcalendar.data.key.CalendarWidgetKeys
import java.time.LocalDate
import java.time.YearMonth



suspend fun updateMonth(
    context: Context,
    glanceId: GlanceId,
    transform: (YearMonth) -> YearMonth
) {
    val current = readCurrentMonth(context, glanceId)
    val updated = transform(current)
    updateAppWidgetState(context, glanceId) { prefs ->
        prefs[CalendarWidgetKeys.YEAR] = updated.year
        prefs[CalendarWidgetKeys.MONTH] = updated.monthValue
    }
    // Trigger UI refresh
    CalendarAppWidget().update(context, glanceId)
}

private suspend fun readCurrentMonth(context: Context, glanceId: GlanceId): YearMonth {
    var yearMonth = YearMonth.from(LocalDate.now())
    updateAppWidgetState(context, glanceId) { prefs -> // read-modify-write scope is required
        val y = prefs[CalendarWidgetKeys.YEAR] ?: yearMonth.year
        val m = prefs[CalendarWidgetKeys.MONTH] ?: yearMonth.monthValue
        yearMonth = YearMonth.of(y, m)
        // write back (no change) to ensure keys exist after first tap
        prefs[CalendarWidgetKeys.YEAR] = y
        prefs[CalendarWidgetKeys.MONTH] = m
    }
    return yearMonth
}