package com.amijul.floveitcalendar.presentation.component

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.glance.GlanceModifier
import androidx.glance.GlanceTheme
import androidx.glance.background
import androidx.glance.layout.Alignment
import androidx.glance.layout.Box
import androidx.glance.layout.Row
import androidx.glance.layout.fillMaxWidth
import androidx.glance.layout.padding
import androidx.glance.text.Text
import androidx.glance.text.TextAlign
import androidx.glance.text.TextStyle


@Composable
fun WeekDaysRow() {

    val days = listOf("Mon", "Tue", "Wed", "Thu", "Fri", "San", "Sun")

    Row(
        GlanceModifier.fillMaxWidth()
            .background(androidx.glance.color.ColorProvider(Color(0x0FF3EDED), Color(0x0DFFFFFF))),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        days.forEach { day ->

            Box(
                modifier = GlanceModifier
                    .defaultWeight()
                    .padding(vertical = 2.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = day,
                    style = TextStyle(
                        color = GlanceTheme.colors.onBackground,
                        textAlign = TextAlign.Center
                    ),
                    maxLines = 1,
                )
            }

        }
    }
}