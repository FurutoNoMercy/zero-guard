package com.izcoo.zeroguard

import android.app.*
import android.content.Intent
import android.net.VpnService
import android.os.Build
import android.os.ParcelFileDescriptor

/**
 * VPN skeleton only. It deliberately does not route, inspect, or block traffic yet.
 * A production implementation needs a reviewed packet-processing engine, consent UX,
 * foreground notification, robust lifecycle handling, and security testing.
 */
class LocalVpnService : VpnService() {
    private var vpnInterface: ParcelFileDescriptor? = null

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        when (intent?.action) {
            ACTION_STOP -> stopVpn()
            ACTION_START -> startVpn()
        }
        return START_NOT_STICKY
    }

    private fun startVpn() {
        if (vpnInterface != null) return
        // Placeholder configuration. Establishing a VPN alone does not filter traffic.
        // Do not enable until a packet engine and foreground-service notification are implemented.
        stopSelf()
    }

    private fun stopVpn() {
        try { vpnInterface?.close() } catch (_: Exception) {}
        vpnInterface = null
        stopSelf()
    }

    override fun onDestroy() {
        try { vpnInterface?.close() } catch (_: Exception) {}
        vpnInterface = null
        super.onDestroy()
    }

    override fun onBind(intent: Intent?) = super.onBind(intent)

    companion object {
        const val ACTION_START = "com.izcoo.zeroguard.START"
        const val ACTION_STOP = "com.izcoo.zeroguard.STOP"
    }
}
