package com.example.collegealert

import android.content.Context
import org.json.JSONArray
import org.json.JSONObject

object EventStorage {
    private const val PREF_NAME = "college_alert_prefs"
    private const val KEY_EVENTS = "events_list"

    fun saveEvent(context: Context, event: Event) {
        val events = getAllEvents(context).toMutableList()
        events.add(event)
        persist(context, events)
    }

    fun deleteEvent(context: Context, event: Event) {
        val events = getAllEvents(context).toMutableList()
        events.removeAll { it.id == event.id }
        persist(context, events)
    }

    private fun persist(context: Context, events: List<Event>) {
        val jsonArray = JSONArray()
        for (e in events) {
            val obj = JSONObject()
            obj.put("id", e.id)
            obj.put("title", e.title)
            obj.put("location", e.location)
            obj.put("dateTime", e.dateTime)
            obj.put("category", e.category)
            jsonArray.put(obj)
        }
        val prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
        prefs.edit().putString(KEY_EVENTS, jsonArray.toString()).apply()
    }

    fun getAllEvents(context: Context): List<Event> {
        val prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
        val jsonString = prefs.getString(KEY_EVENTS, null) ?: return emptyList()
        val jsonArray = JSONArray(jsonString)
        val events = mutableListOf<Event>()
        for (i in 0 until jsonArray.length()) {
            val obj = jsonArray.getJSONObject(i)
            events.add(
                Event(
                    id = obj.getLong("id"),
                    title = obj.getString("title"),
                    location = obj.getString("location"),
                    dateTime = obj.getLong("dateTime"),
                    category = obj.optString("category", "General")
                )
            )
        }
        return events.sortedBy { it.dateTime }
    }
}