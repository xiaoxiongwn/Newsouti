package com.scanqa.app

import android.content.Context

object Prefs {
    private const val NAME = "scanqa_prefs"
    const val KEY_BASE = "base_url"
    const val KEY_API = "api_key"
    const val KEY_MODEL = "model"

    const val DEFAULT_BASE = "https://api.deepseek.com/v1"
    const val DEFAULT_MODEL = "deepseek-chat"

    private fun sp(ctx: Context) =
        ctx.getSharedPreferences(NAME, Context.MODE_PRIVATE)

    fun baseUrl(ctx: Context): String =
        sp(ctx).getString(KEY_BASE, DEFAULT_BASE).orEmpty().ifBlank { DEFAULT_BASE }

    fun apiKey(ctx: Context): String =
        sp(ctx).getString(KEY_API, "").orEmpty()

    fun model(ctx: Context): String =
        sp(ctx).getString(KEY_MODEL, DEFAULT_MODEL).orEmpty().ifBlank { DEFAULT_MODEL }

    fun save(ctx: Context, base: String, api: String, model: String) {
        sp(ctx).edit()
            .putString(KEY_BASE, base.trim())
            .putString(KEY_API, api.trim())
            .putString(KEY_MODEL, model.trim())
            .apply()
    }
}
