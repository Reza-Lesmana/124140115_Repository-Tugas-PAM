package com.itera.pam.p10

expect fun getGeminiApiKey(): String

const val GEMINI_MODEL = "gemini-2.5-flash"
const val GEMINI_BASE_URL =
    "https://generativelanguage.googleapis.com/v1beta/models"
