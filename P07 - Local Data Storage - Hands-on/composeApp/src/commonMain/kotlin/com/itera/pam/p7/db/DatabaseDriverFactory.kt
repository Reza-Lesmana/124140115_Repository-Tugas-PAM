package com.itera.pam.p7.db

import app.cash.sqldelight.db.SqlDriver
import app.cash.sqldelight.driver.jdbc.sqlite.JdbcSqliteDriver

actual class DatabaseDriverFactory {
    actual fun createDriver(): SqlDriver {
        // Driver JDBC SQLite menggunakan file catatan.db agar data
        // tetap tersimpan walaupun aplikasi desktop ditutup.
        // Schema diberikan saat driver dibuat agar tabel tersedia
        // ketika database pertama kali dibuat.

        return JdbcSqliteDriver(
            url = "jdbc:sqlite:catatan.db",
            schema = AppDatabase.Schema
        )
    }
}
