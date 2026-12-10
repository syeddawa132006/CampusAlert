package com.example.collegealert

import android.content.Context
import org.json.JSONArray
import org.json.JSONObject

object AssignmentStorage {
    private const val PREF_NAME = "college_alert_prefs"
    private const val KEY = "assignments_list"

    fun save(context: Context, item: Assignment) {
        val list = getAll(context).toMutableList()
        list.add(item)
        persist(context, list)
    }

    fun delete(context: Context, item: Assignment) {
        val list = getAll(context).toMutableList()
        list.removeAll { it.id == item.id }
        persist(context, list)
    }

    fun toggleDone(context: Context, item: Assignment) {
        val list = getAll(context).toMutableList()
        val index = list.indexOfFirst { it.id == item.id }
        if (index != -1) {
            list[index] = list[index].copy(isDone = !list[index].isDone)
            persist(context, list)
        }
    }

    private fun persist(context: Context, list: List<Assignment>) {
        val arr = JSONArray()
        for (a in list) {
            val obj = JSONObject()
            obj.put("id", a.id)
            obj.put("title", a.title)
            obj.put("subject", a.subject)
            obj.put("dueDate", a.dueDate)
            obj.put("isDone", a.isDone)
            arr.put(obj)
        }
        context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
            .edit().putString(KEY, arr.toString()).apply()
    }

    fun getAll(context: Context): List<Assignment> {
        val json = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
            .getString(KEY, null) ?: return emptyList()
        val arr = JSONArray(json)
        val list = mutableListOf<Assignment>()
        for (i in 0 until arr.length()) {
            val obj = arr.getJSONObject(i)
            list.add(
                Assignment(
                    id = obj.getLong("id"),
                    title = obj.getString("title"),
                    subject = obj.getString("subject"),
                    dueDate = obj.getLong("dueDate"),
                    isDone = obj.optBoolean("isDone", false)
                )
            )
        }
        return list.sortedBy { it.dueDate }
    }
}