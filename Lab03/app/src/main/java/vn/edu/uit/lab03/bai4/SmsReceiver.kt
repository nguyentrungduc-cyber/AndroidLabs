package vn.edu.uit.lab03.bai4

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.telephony.SmsMessage

/** Bài 4: đăng ký trong Manifest → app tắt vẫn nghe được tin "are you ok?". */
class SmsReceiver : BroadcastReceiver() {

    companion object {
        // Tên sự kiện Broadcast nội bộ dùng để gửi dữ liệu từ SmsReceiver tới EmergencyActivity khi Activity đang mở.
        const val SMS_FORWARD_BROADCAST_RECEIVER = "sms_forward_broadcast_receiver"
        // Tên "Khóa" (Key) để đóng gói mảng danh sách số điện thoại (SĐT) vào Intent.
        const val SMS_MESSAGE_ADDRESS_KEY = "sms_messages_key"
    }

    @Suppress("DEPRECATION")
    override fun onReceive(context: Context, intent: Intent) {
        val queryString = "are you ok?"

        // Lấy Bundle chứa dữ liệu tin nhắn do hệ thống Android gửi kèm khi có SMS tới.
        val bundle = intent.extras ?: return

        // Định dạng của SMS
        val format = bundle.getString("format")

        // Mảng chứa các gói dữ liệu thô của tin nhắn SMS
        val pdus = bundle.get("pdus") as? Array<*> ?: return

        // Lập danh sách SĐT đã gửi tin có chứa keyword
        val addresses = ArrayList<String>()
        for (pdu in pdus) {
            val message = SmsMessage.createFromPdu(pdu as ByteArray, format)
            if (message.messageBody.lowercase().contains(queryString)) {
                addresses.add(message.originatingAddress ?: continue)
            }
        }

        if (addresses.isNotEmpty()) {
            if (!EmergencyActivity.isRunning) {
                // Start lại EmergencyActivity và truyền danh sách SĐT qua Intent
                val newIntent = Intent(context, EmergencyActivity::class.java).apply {
                    addFlags(Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TOP)
                    putStringArrayListExtra(SMS_MESSAGE_ADDRESS_KEY, addresses)
                }
                context.startActivity(newIntent)
            } else {
                // Activity đang chạy → forward danh sách cho receiver thứ 2 (đăng ký bằng code)
                val forward = Intent(SMS_FORWARD_BROADCAST_RECEIVER).apply {
                    setPackage(context.packageName)   // chỉ gửi trong nội bộ app
                    putStringArrayListExtra(SMS_MESSAGE_ADDRESS_KEY, addresses)
                }
                context.sendBroadcast(forward)
            }
        }
    }
}
