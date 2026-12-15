package com.example.oneuiwidget

import android.appwidget.AppWidgetManager
import android.appwidget.AppWidgetProvider
import android.content.Context
import android.widget.RemoteViews

class WeatherWidgetProvider : AppWidgetProvider() {
    override fun onUpdate(
        context: Context,
        appWidgetManager: AppWidgetManager,
        appWidgetIds: IntArray
    ) {
        for (appWidgetId in appWidgetIds) {
            val views = RemoteViews(context.packageName, R.layout.widget_weather)
            views.setTextViewText(R.id.temp, "29°")
            views.setTextViewText(R.id.weatherIcon, "⛅")
            views.setTextViewText(R.id.uvText, "UV extremo hoje")
            views.setTextViewText(R.id.location, "📍 Anicuns")
            appWidgetManager.updateAppWidget(appWidgetId, views)
        }
    }
}