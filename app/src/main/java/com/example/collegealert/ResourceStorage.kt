package com.example.collegealert

import android.content.Context
import org.json.JSONArray
import org.json.JSONObject

object ResourceStorage {
    private const val PREF_NAME = "college_alert_prefs"
    private const val KEY = "resources_list"

    fun save(context: Context, item: Resource) {
        val list = getAll(context).toMutableList()
        list.add(item)
        persist(context, list)
    }

    fun delete(context: Context, item: Resource) {
        val list = getAll(context).toMutableList()
        list.removeAll { it.id == item.id }
        persist(context, list)
    }

    private fun persist(context: Context, list: List<Resource>) {
        val arr = JSONArray()
        for (r in list) {
            val obj = JSONObject()
            obj.put("id", r.id)
            obj.put("title", r.title)
            obj.put("description", r.description)
            obj.put("link", r.link)
            arr.put(obj)
        }
        context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
            .edit().putString(KEY, arr.toString()).apply()
    }

    fun getAll(context: Context): List<Resource> {
        val json = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
            .getString(KEY, null) ?: return emptyList()
        val arr = JSONArray(json)
        val list = mutableListOf<Resource>()
        for (i in 0 until arr.length()) {
            val obj = arr.getJSONObject(i)
            list.add(
                Resource(
                    id = obj.getLong("id"),
                    title = obj.getString("title"),
                    description = obj.getString("description"),
                    link = obj.optString("link", "")
                )
            )
        }
        return list
    }
}