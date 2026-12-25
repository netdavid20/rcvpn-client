package com.rtcvpn.client

import android.content.Intent
import android.net.VpnService
import android.os.ParcelFileDescriptor

object VpnServiceHelper {
    fun stop(ctx: android.content.Context) {
        ctx.stopService(Intent(ctx, VpnService::class.java))
    }
}

class VpnService : VpnService() {
    private var tun: ParcelFileDescriptor? = null
    private var running = false

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        val apkPhone = intent?.getStringExtra("apk_phone") ?: ""
        val serverPhone = intent?.getStringExtra("server_phone") ?: ""
        Thread {
            try {
                val builder = Builder()
                    .addAddress("10.8.0.2", 32)
                    .addRoute("0.0.0.0", 0)
                    .addDnsServer("8.8.8.8")
                    .setSession("RTCVPN")
                tun = builder.establish()
                running = true
                // Aquí va la conexión XMPP + WebRTC al server
                // Por ahora el túnel queda abierto esperando el protocolo v2
                while (running) { Thread.sleep(1000) }
            } catch (e: Exception) { e.printStackTrace() }
        }.start()
        return START_STICKY
    }

    override fun onDestroy() {
        running = false
        try { tun?.close() } catch (e: Exception) {}
        super.onDestroy()
    }
}
