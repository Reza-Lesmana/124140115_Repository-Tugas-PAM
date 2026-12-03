package com.itera.pam.p10

actual fun getGeminiApiKey(): String {
    return System.getenv("GEMINI_API_KEY").orEmpty()
}
