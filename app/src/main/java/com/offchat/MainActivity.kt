package com.offchat

import android.bluetooth.BluetoothAdapter
import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import android.widget.Button
import android.widget.Toast

class MainActivity : AppCompatActivity() {

    private lateinit var bluetoothAdapter: BluetoothAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        bluetoothAdapter = BluetoothAdapter.getDefaultAdapter()  
        val chatButton: Button = findViewById(R.id.chat_button)

        chatButton.setOnClickListener {  
            if (bluetoothAdapter == null) {
                Toast.makeText(this, "Bluetooth is not supported on this device.", Toast.LENGTH_LONG).show()
            } else if (!bluetoothAdapter.isEnabled) {
                Toast.makeText(this, "Please enable Bluetooth.", Toast.LENGTH_SHORT).show()
                val enableBtIntent = Intent(BluetoothAdapter.ACTION_REQUEST_ENABLE)
                startActivityForResult(enableBtIntent, 1)
            } else {
                // Start Bluetooth chat activity
                startChat()
            }
        }
    }

    private fun startChat() {
        // TODO: Implement chat starting logic
        Toast.makeText(this, "Starting chat...", Toast.LENGTH_SHORT).show()
    }
}