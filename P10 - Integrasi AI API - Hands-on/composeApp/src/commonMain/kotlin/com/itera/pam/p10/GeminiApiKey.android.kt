package com.itera.pam.p10

actual fun getGeminiApiKey(): String {
    return BuildConfig.GEMINI_API_KEY
}
