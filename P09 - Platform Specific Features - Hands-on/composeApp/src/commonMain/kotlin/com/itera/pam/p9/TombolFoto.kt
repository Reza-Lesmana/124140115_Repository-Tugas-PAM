
package com.itera.pam.p9

import android.Manifest
import android.app.Activity
import android.content.Intent
import android.net.Uri
import android.provider.Settings
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.platform.LocalContext
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat
import android.content.pm.PackageManager

@Composable
fun TombolFoto(
    onFoto: (android.graphics.Bitmap?) -> Unit
) {
    val context = LocalContext.current
    var pernahMeminta by remember { mutableStateOf(false) }
    var izinDitolakPermanen by remember { mutableStateOf(false) }
    var pesan by remember { mutableStateOf("") }

    val kameraLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.TakePicturePreview()
    ) { bitmap ->
        onFoto(bitmap)
    }

    val izinLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) { diberikan ->
        if (diberikan) {
            izinDitolakPermanen = false
            pesan = "izin kamera diberikan"
            kameraLauncher.launch()
        } else {
            val activity = context as? Activity
            izinDitolakPermanen = pernahMeminta &&
                    activity != null &&
                    !ActivityCompat.shouldShowRequestPermissionRationale(
                        activity,
                        Manifest.permission.CAMERA
                    )

            pesan = if (izinDitolakPermanen) {
                "izin ditolak permanen, aktifkan melalui pengaturan aplikasi"
            } else {
                "izin kamera ditolak, foto belum dapat diambil"
            }
        }
    }

    Column {
        Button(
            onClick = {
                val sudahDiizinkan =
                    ContextCompat.checkSelfPermission(
                        context,
                        Manifest.permission.CAMERA
                    ) == PackageManager.PERMISSION_GRANTED

                if (sudahDiizinkan) {
                    kameraLauncher.launch()
                } else {
                    pernahMeminta = true
                    izinLauncher.launch(Manifest.permission.CAMERA)
                }
            }
        ) {
            Text("Ambil Foto Bukti")
        }

        if (pesan.isNotBlank()) {
            Text(pesan)
        }

        if (izinDitolakPermanen) {
            Button(
                onClick = {
                    val intent = Intent(
                        Settings.ACTION_APPLICATION_DETAILS_SETTINGS,
                        Uri.fromParts("package", context.packageName, null)
                    )
                    context.startActivity(intent)
                }
            ) {
                Text("Buka Pengaturan")
            }
        }
    }
}
