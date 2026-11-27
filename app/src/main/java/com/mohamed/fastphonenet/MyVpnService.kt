package com.mohamed.fastphonenet

import android.content.Intent
import android.net.VpnService
import android.os.ParcelFileDescriptor

class MyVpnService : VpnService() {

    private var vpnInterface: ParcelFileDescriptor? = null

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        val dns1 = intent?.getStringExtra("DNS1") ?: "1.1.1.1"
        val dns2 = intent?.getStringExtra("DNS2") ?: "8.8.8.8"

        try {
            vpnInterface?.close()
        } catch (e: Exception) {}

        try {
            val builder = Builder()
            builder.setSession("Fast PhoneNet DNS")
            builder.addAddress("10.0.0.2", 32)
            builder.addDnsServer(dns1)
            builder.addDnsServer(dns2)
            builder.addRoute("0.0.0.0", 0)
            vpnInterface = builder.establish()
        } catch (e: Exception) {
            e.printStackTrace()
        }

        return START_STICKY
    }

    override fun onDestroy() {
        try {
            vpnInterface?.close()
        } catch (e: Exception) {}
        vpnInterface = null
        super.onDestroy()
    }
}
