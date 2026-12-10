package com.example.collegealert

import android.content.Context
import org.json.JSONArray
import org.json.JSONObject

object ResultStorage {
    private const val PREF_NAME = "college_alert_prefs"
    private const val KEY = "results_list"

    fun save(context: Context, result: Result) {
        val list = getAll(context).toMutableList()
        list.add(result)
        persist(context, list)
    }

    fun delete(context: Context, result: Result) {
        val list = getAll(context).toMutableList()
        list.removeAll { it.id == result.id }
        persist(context, list)
    }

    private fun persist(context: Context, list: List<Result>) {
        val arr = JSONArray()
        for (r in list) {
            val obj = JSONObject()
            obj.put("id", r.id)
            obj.put("subject", r.subject)
            obj.put("marksObtained", r.marksObtained)
            obj.put("totalMarks", r.totalMarks)
            arr.put(obj)
        }
        context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
            .edit().putString(KEY, arr.toString()).apply()
    }

    fun getAll(context: Context): List<Result> {
        val json = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
            .getString(KEY, null) ?: return emptyList()
        val arr = JSONArray(json)
        val list = mutableListOf<Result>()
        for (i in 0 until arr.length()) {
            val obj = arr.getJSONObject(i)
            list.add(
                Result(
                    id = obj.getLong("id"),
                    subject = obj.getString("subject"),
                    marksObtained = obj.getInt("marksObtained"),
                    totalMarks = obj.getInt("totalMarks")
                )
            )
        }
        return list
    }
}