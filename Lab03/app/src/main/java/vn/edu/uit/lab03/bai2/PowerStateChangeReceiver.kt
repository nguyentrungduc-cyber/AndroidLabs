package vn.edu.uit.lab03.bai2

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.widget.Toast
import vn.edu.uit.lab03.R

/** Bài 2: đăng ký trong AndroidManifest → app tắt vẫn có thể nhận. */
class PowerStateChangeReceiver : BroadcastReceiver() {

    override fun onReceive(context: Context?, intent: Intent?) {
        if (context == null || intent == null) return

        when (intent.action) {
            Intent.ACTION_POWER_CONNECTED ->
                Toast.makeText(context, context.getString(R.string.power_connected), Toast.LENGTH_LONG).show()
            Intent.ACTION_POWER_DISCONNECTED ->
                Toast.makeText(context, context.getString(R.string.power_disconnected), Toast.LENGTH_LONG).show()
        }
    }
}
