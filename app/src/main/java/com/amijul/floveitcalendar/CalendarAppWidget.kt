package com.amijul.floveitcalendar

import android.content.Context
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.DpSize
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.glance.GlanceId
import androidx.glance.GlanceModifier
import androidx.glance.GlanceTheme
import androidx.glance.action.clickable
import androidx.glance.appwidget.GlanceAppWidget
import androidx.glance.appwidget.SizeMode
import androidx.glance.appwidget.action.actionRunCallback
import androidx.glance.appwidget.provideContent
import androidx.glance.currentState
import androidx.glance.layout.Alignment
import androidx.glance.layout.Box
import androidx.glance.layout.Column
import androidx.glance.layout.Row
import androidx.glance.layout.Spacer
import androidx.glance.layout.fillMaxSize
import androidx.glance.layout.fillMaxWidth
import androidx.glance.layout.height
import androidx.glance.layout.padding
import androidx.glance.state.PreferencesGlanceStateDefinition
import androidx.glance.text.Text
import androidx.glance.text.TextStyle
import com.amijul.floveitcalendar.data.NextMonthAction
import com.amijul.floveitcalendar.data.PreMonthAction
import com.amijul.floveitcalendar.data.key.CalendarWidgetKeys
import com.amijul.floveitcalendar.presentation.component.MonthGridCompact
import com.amijul.floveitcalendar.presentation.component.WeekDaysRow
import java.time.LocalDate
import java.time.YearMonth
import java.time.format.TextStyle as JTextStyle
import java.util.Locale
import androidx.datastore.preferences.core.Preferences
import androidx.glance.LocalSize
import androidx.glance.background
import androidx.glance.color.ColorProvider
import androidx.glance.layout.width

class CalendarAppWidget : GlanceAppWidget() {

    // Responsive sizes using Compose’s DpSize
    override val sizeMode: SizeMode = SizeMode.Responsive(
        setOf(
            DpSize(160.dp, 120.dp),  // tiny
            DpSize(180.dp, 180.dp),  // small square
            DpSize(240.dp, 180.dp),  // wide small
            DpSize(300.dp, 240.dp),  // medium
            DpSize(360.dp, 300.dp),  // large
        )
    )

    override val stateDefinition = PreferencesGlanceStateDefinition

    override suspend fun provideGlance(context: Context, id: GlanceId) {
        provideContent {
            val size = LocalSize.current              // DpSize the launcher gave us
            val minSide = minOf(size.width, size.height).value
            val scale = (minSide / 180f).coerceIn(0.8f, 1.6f)

            // Derived responsive sizes
            val titleSize = (16 * scale).sp
            val chevronSize = (26 * scale).sp
            val gapSmall = (4 * scale).dp
            val gapLarge = (6 * scale).dp

            // sizes derived from scale
            val dayTextSize = (13 * scale).sp
            val cellHeight = (28 * scale).dp
            val todayBadge = (24 * scale).dp

            GlanceTheme {
                // Read persisted month/year; if none, default to "today"
                val prefs = currentState<Preferences>()
                val today = LocalDate.now()
                val year = prefs[CalendarWidgetKeys.YEAR] ?: today.year
                val month = prefs[CalendarWidgetKeys.MONTH] ?: today.monthValue
                val ym = YearMonth.of(year, month)

                Column(
                    modifier = GlanceModifier
                        .fillMaxSize()
                        .padding(8.dp),
                    verticalAlignment = Alignment.Top,
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {

                    Row(
                        modifier = GlanceModifier
                            .fillMaxWidth()
                           // .background(ColorProvider(Color(0xFFFFFFFF), Color(0xFFFFFFFF)))
                            .padding(horizontal = 4.dp),
                        verticalAlignment = Alignment.CenterVertically
                    )
                    {
                        Text(
                            text = "${ym.month.getDisplayName(JTextStyle.FULL, Locale.getDefault())} ${ym.year}",
                            style = TextStyle(
                                color = GlanceTheme.colors.onBackground,
                                fontSize = titleSize
                            ),
                            maxLines = 1,
                            modifier = GlanceModifier.defaultWeight()
                        )

                        Box(
                            modifier = GlanceModifier
                                .padding(horizontal = 6.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = "‹",
                                style = TextStyle(
                                    color = GlanceTheme.colors.primary,
                                    fontSize = chevronSize
                                ),
                                maxLines = 1,
                                modifier = GlanceModifier.clickable(actionRunCallback<PreMonthAction>())
                            )
                        }
                        Spacer(GlanceModifier.width(36.dp))
                        Box(
                            modifier = GlanceModifier
                                .padding(start = 2.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = "›",
                                style = TextStyle(
                                    color = GlanceTheme.colors.primary,
                                    fontSize = chevronSize
                                ),
                                maxLines = 1,
                                modifier = GlanceModifier.clickable(actionRunCallback<NextMonthAction>())
                            )
                        }
                    }

                    Spacer(GlanceModifier.height(gapLarge))
                    WeekDaysRow()
                    Spacer(GlanceModifier.height(gapSmall))
                    MonthGridCompact(
                        ym = ym,
                        dayTextSizeSp = dayTextSize,
                        cellHeight = cellHeight,
                        todayBadge = todayBadge
                    )


                }
            }
        }
    }
}
