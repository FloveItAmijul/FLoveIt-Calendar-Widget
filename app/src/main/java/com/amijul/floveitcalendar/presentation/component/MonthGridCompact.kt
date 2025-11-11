package com.amijul.floveitcalendar.presentation.component

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.glance.GlanceModifier
import androidx.glance.GlanceTheme
import androidx.glance.appwidget.cornerRadius
import androidx.glance.background
import androidx.glance.layout.Alignment
import androidx.glance.layout.Box
import androidx.glance.layout.Column
import androidx.glance.layout.Row
import androidx.glance.layout.fillMaxWidth
import androidx.glance.layout.height
import androidx.glance.layout.padding
import androidx.glance.layout.size
import androidx.glance.text.Text
import androidx.glance.text.TextAlign
import androidx.glance.text.TextStyle
import androidx.glance.unit.ColorProvider
import java.time.DayOfWeek
import java.time.LocalDate
import java.time.YearMonth

@Composable
fun MonthGridCompact(
    ym: YearMonth,
    dayTextSizeSp: TextUnit,
    cellHeight: Dp,
    todayBadge: Dp
) {
    val firstOfMonth = ym.atDay(1)
    val monday = DayOfWeek.MONDAY.value
    val shift = ((firstOfMonth.dayOfWeek.value - monday) + 7) % 7
    val daysInMonth = ym.lengthOfMonth()
    val totalCells = ((shift + daysInMonth + 6) / 7) * 7

    val today = LocalDate.now()

    Column(GlanceModifier.fillMaxWidth()
        .background(androidx.glance.color.ColorProvider(Color(0x12F3EDED), Color(0x11FFFFFF)))

    ) {
        repeat(totalCells / 7) { row ->
            Row(GlanceModifier.fillMaxWidth()) {
                repeat(7) { col ->
                    val idx = row * 7 + col
                    val dayNum = idx - shift + 1
                    val inMonth = dayNum in 1..daysInMonth
                    val cellDate = if (inMonth) ym.atDay(dayNum) else null
                    val isToday = cellDate == today

                    Box(
                        modifier = GlanceModifier
                            //.padding(vertical = 4.dp)
                            .defaultWeight()
                            .height(cellHeight),
                        contentAlignment = Alignment.Center
                    ) {
                        if (!inMonth) {
                            // outside current month → empty cell
                            Text(
                                text = "",
                                style = TextStyle(
                                    color = GlanceTheme.colors.onBackground,
                                    textAlign = TextAlign.Center
                                ),
                                maxLines = 1
                            )
                        } else if (isToday) {
                            // TODAY → draw as a filled circular badge
                            Box(
                                // square box + big corner radius ≈ circle
                                modifier = GlanceModifier
                                    .size(todayBadge)
                                    // Some Glance versions support cornerRadius; if your IDE offers it, uncomment:
                                    .cornerRadius((todayBadge.value / 2f).dp)
                                    .background(GlanceTheme.colors.primary),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = dayNum.toString(),
                                    style = TextStyle(
                                        color = GlanceTheme.colors.onPrimary,
                                        textAlign = TextAlign.Center,
                                        fontSize = dayTextSizeSp
                                    ),
                                    maxLines = 1
                                )
                            }
                        } else {
                            // normal in-month day
                            Text(
                                text = dayNum.toString(),
                                style = TextStyle(
                                    color = GlanceTheme.colors.onBackground,
                                    textAlign = TextAlign.Center,
                                    fontSize = dayTextSizeSp
                                ),
                                maxLines = 1
                            )
                        }
                    }
                }
            }
        }
    }
}
