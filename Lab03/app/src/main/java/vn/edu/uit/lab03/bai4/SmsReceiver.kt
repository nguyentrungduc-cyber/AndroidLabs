package vn.edu.uit.lab03.bai4

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.telephony.SmsMessage

/** Bài 4: đăng ký trong Manifest → app tắt vẫn nghe được tin "are you ok?". */
class SmsReceiver : BroadcastReceiver() {

    companion object {
        const val SMS_FORWARD_BROADCAST_RECEIVER = "sms_forward_broadcast_receiver"
        const val SMS_MESSAGE_ADDRESS_KEY = "sms_messages_key"
    }

    @Suppress("DEPRECATION")
    override fun onReceive(context: Context, intent: Intent) {
        val queryString = "are you ok?"

        val bundle = intent.extras ?: return
        val format = bundle.getString("format")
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
                // TODO (đề yêu cầu SV tự làm): MainActivity đã bị Stop/Destroy
                //  → start lại EmergencyActivity và truyền `addresses` qua Intent.
                //  Gợi ý: Intent mới + 2 flag CLEAR_TOP, NEW_TASK + putStringArrayListExtra(...)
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
