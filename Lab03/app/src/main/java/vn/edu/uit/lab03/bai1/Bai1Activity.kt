package vn.edu.uit.lab03.bai1

import android.Manifest
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.content.IntentFilter
import android.content.pm.PackageManager
import android.os.Bundle
import android.telephony.SmsMessage
import android.widget.TextView
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import vn.edu.uit.lab03.R

/** Bài 1: BroadcastReceiver đăng ký bằng code → chỉ nghe được khi Activity còn hiển thị. */
class Bai1Activity : AppCompatActivity() {

    // Đóng vai trò lắng nghe sự kiện từ hệ thống Android
    // Bài 1 sử dụng cơ chế Dynamic BroadcastReceiver can bien de goi onStart() và huy o onStop()
    // Tránh rò rỉ bộ nhớ (Memory Leak)
    private var broadcastReceiver: BroadcastReceiver? = null

    // Chỉ nghe duy nhất sự kiện có tin nhắn SMS mới đến.
    private lateinit var filter: IntentFilter

    // RECEIVE_SMS là quyền nguy hiểm → phải xin lúc chạy (thay cho bước bật tay trong Settings)
    private val requestSmsPermission =
        registerForActivityResult(ActivityResultContracts.RequestPermission()) { granted ->
            if (!granted) {
                Toast.makeText(this, "Cần cấp quyền RECEIVE_SMS để nhận tin nhắn", Toast.LENGTH_LONG).show()
            }
        }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_bai1)

        initBroadcastReceiver()

        if (ContextCompat.checkSelfPermission(this, Manifest.permission.RECEIVE_SMS)
            != PackageManager.PERMISSION_GRANTED
        ) {
            requestSmsPermission.launch(Manifest.permission.RECEIVE_SMS)
        }
    }

    private fun initBroadcastReceiver() {
        // Lọc: chỉ nghe broadcast "có tin nhắn đến"
        filter = IntentFilter("android.provider.Telephony.SMS_RECEIVED")

        broadcastReceiver = object : BroadcastReceiver() {
            override fun onReceive(context: Context, intent: Intent) {
                processReceive(context, intent)
            }
        }
    }

    // Đề dùng onResume/onStop; dùng onStart/onStop cho cặp đăng ký/hủy luôn khớp nhau
    override fun onStart() {
        super.onStart()
        if (broadcastReceiver == null) initBroadcastReceiver()
        ContextCompat.registerReceiver(
            this, broadcastReceiver, filter, ContextCompat.RECEIVER_EXPORTED
        )
    }

    override fun onStop() {
        super.onStop()
        broadcastReceiver?.let { unregisterReceiver(it) }
    }

    @Suppress("DEPRECATION")
    private fun processReceive(context: Context, intent: Intent) {
        Toast.makeText(context, getString(R.string.you_have_a_new_message), Toast.LENGTH_LONG).show()

        val tvContent = findViewById<TextView>(R.id.tv_content)

        val bundle = intent.extras ?: return
        val format = bundle.getString("format")
        // "pdus" là key chứa mảng các tin nhắn nhận cùng lúc
        val pdus = bundle.get("pdus") as? Array<*> ?: return

        val sms = StringBuilder()
        for (pdu in pdus) {
            val smsMsg = SmsMessage.createFromPdu(pdu as ByteArray, format)
            sms.append(smsMsg.displayOriginatingAddress)   // SĐT gửi
                .append(":\n")
                .append(smsMsg.messageBody)                // nội dung
                .append("\n")
        }
        tvContent.text = sms.toString()
    }
}
