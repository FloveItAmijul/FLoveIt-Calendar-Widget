package com.amijul.floveitcalendar.receiver

import androidx.glance.appwidget.GlanceAppWidget
import androidx.glance.appwidget.GlanceAppWidgetReceiver
import com.amijul.floveitcalendar.CalendarAppWidget

class CalendarAppWidgetReceiver: GlanceAppWidgetReceiver() {
    override val glanceAppWidget: GlanceAppWidget = CalendarAppWidget()
}