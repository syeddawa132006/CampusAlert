package com.example.collegealert

import android.content.Context
import org.json.JSONArray
import org.json.JSONObject

object TimeTableStorage {
    private const val PREF_NAME = "college_alert_prefs"
    private const val KEY = "timetable_list"

    fun save(context: Context, entry: TimeTableEntry) {
        val list = getAll(context).toMutableList()
        list.add(entry)
        persist(context, list)
    }

    fun delete(context: Context, entry: TimeTableEntry) {
        val list = getAll(context).toMutableList()
        list.removeAll { it.id == entry.id }
        persist(context, list)
    }

    private fun persist(context: Context, list: List<TimeTableEntry>) {
        val arr = JSONArray()
        for (e in list) {
            val obj = JSONObject()
            obj.put("id", e.id)
            obj.put("day", e.day)
            obj.put("subject", e.subject)
            obj.put("room", e.room)
            obj.put("time", e.time)
            arr.put(obj)
        }
        context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
            .edit().putString(KEY, arr.toString()).apply()
    }

    fun getAll(context: Context): List<TimeTableEntry> {
        val json = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
            .getString(KEY, null) ?: return emptyList()
        val arr = JSONArray(json)
        val list = mutableListOf<TimeTableEntry>()
        for (i in 0 until arr.length()) {
            val obj = arr.getJSONObject(i)
            list.add(
                TimeTableEntry(
                    id = obj.getLong("id"),
                    day = obj.getString("day"),
                    subject = obj.getString("subject"),
                    room = obj.getString("room"),
                    time = obj.getString("time")
                )
            )
        }
        val dayOrder = listOf("Monday", "Tuesday", "Wednesday", "Thursday", "Friday", "Saturday", "Sunday")
        return list.sortedBy { dayOrder.indexOf(it.day) }
    }
}