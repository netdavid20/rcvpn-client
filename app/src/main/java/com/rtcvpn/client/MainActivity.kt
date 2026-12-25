package com.rtcvpn.client

import android.content.Intent
import android.net.VpnService
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    private lateinit var phoneInput: EditText
    private lateinit var serverInput: EditText
    private lateinit var statusText: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        phoneInput = findViewById(R.id.phoneInput)
        serverInput = findViewById(R.id.serverInput)
        statusText = findViewById(R.id.statusText)

        findViewById<Button>(R.id.connectBtn).setOnClickListener {
            val intent = VpnService.prepare(this)
            if (intent != null) {
                startActivityForResult(intent, 100)
            } else {
                onActivityResult(100, RESULT_OK, null)
            }
        }
        findViewById<Button>(R.id.disconnectBtn).setOnClickListener {
            VpnServiceHelper.stop(this)
            statusText.text = "Desconectado"
        }
    }

    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        if (requestCode == 100 && resultCode == RESULT_OK) {
            val intent = Intent(this, VpnService::class.java)
            intent.putExtra("apk_phone", phoneInput.text.toString())
            intent.putExtra("server_phone", serverInput.text.toString())
            startService(intent)
            statusText.text = "Conectando a ${serverInput.text}..."
        }
    }
}
