package com.izcoo.zeroguard

import android.app.Activity
import android.content.Intent
import android.net.VpnService
import android.os.Bundle
import android.widget.*
import androidx.activity.ComponentActivity
import androidx.activity.result.contract.ActivityResultContracts
import java.security.MessageDigest

class MainActivity : ComponentActivity() {
    private lateinit var status: TextView
    private val vpnConsent = registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
        if (result.resultCode == Activity.RESULT_OK) {
            startService(Intent(this, LocalVpnService::class.java).setAction(LocalVpnService.ACTION_START))
            status.text = "VPN consent diberikan; prototype belum memfilter koneksi"
        } else status.text = "Izin VPN belum diberikan"
    }
    private val pickFile = registerForActivityResult(ActivityResultContracts.OpenDocument()) { uri ->
        if (uri == null) return@registerForActivityResult
        try {
            contentResolver.openInputStream(uri)?.use { stream ->
                val digest = MessageDigest.getInstance("SHA-256")
                val buf = ByteArray(8192)
                while (true) {
                    val n = stream.read(buf)
                    if (n <= 0) break
                    digest.update(buf, 0, n)
                }
                val hash = digest.digest().joinToString("") { "%02x".format(it) }
                status.text = "File berhasil dibaca. SHA-256: $hash\nBelum dipindai terhadap basis data malware."
            }
        } catch (e: Exception) {
            status.text = "Tidak dapat membaca file: ${e.message}"
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(48, 64, 48, 32)
            setBackgroundColor(0xFF071426.toInt())
        }
        fun text(value: String, size: Float = 16f) = TextView(this).apply {
            text = value; textSize = size; setTextColor(0xFFEAF2FF.toInt())
            setPadding(0, 12, 0, 12)
        }
        layout.addView(text("ZERO GUARD", 28f))
        layout.addView(text("Security companion • Prototype"))
        status = text("Status: perlindungan belum aktif")
        layout.addView(status)
        val network = Button(this).apply {
            text = "Aktifkan Network Protect"
            setOnClickListener {
                val intent = VpnService.prepare(this@MainActivity)
                if (intent == null) {
                    startService(Intent(this@MainActivity, LocalVpnService::class.java).setAction(LocalVpnService.ACTION_START))
                    status.text = "VPN consent diberikan; prototype belum memfilter koneksi"
                } else vpnConsent.launch(intent)
            }
        }
        layout.addView(network)
        layout.addView(Button(this).apply {
            text = "Matikan Network Protect"
            setOnClickListener {
                startService(Intent(this@MainActivity, LocalVpnService::class.java).setAction(LocalVpnService.ACTION_STOP))
                status.text = "Network Protect: nonaktif"
            }
        })
        layout.addView(Button(this).apply {
            text = "Pilih file/APK untuk pemeriksaan dasar"
            setOnClickListener { pickFile.launch(arrayOf("*/*")) }
        })
        layout.addView(text("Catatan: ini starter prototype. VPN belum memfilter atau memblokir koneksi; pemeriksaan file hanya menghitung hash SHA-256, bukan mendeteksi malware."))
        setContentView(ScrollView(this).apply { addView(layout) })
    }
}
