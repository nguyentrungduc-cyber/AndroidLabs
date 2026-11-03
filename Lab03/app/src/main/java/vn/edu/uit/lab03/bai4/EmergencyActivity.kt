package vn.edu.uit.lab03.bai4

import android.Manifest
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.content.IntentFilter
import android.content.SharedPreferences
import android.os.Build
import android.os.Bundle
import android.telephony.SmsManager
import android.view.View
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.LinearLayout
import android.widget.ListView
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.SwitchCompat
import androidx.core.content.ContextCompat
import vn.edu.uit.lab03.R
import java.util.concurrent.locks.ReentrantLock
import kotlin.concurrent.withLock

class EmergencyActivity : AppCompatActivity() {

    companion object {
        // SmsReceiver đọc biến này để biết Activity đang chạy hay đã bị tắt
        @Volatile
        var isRunning = false

        private const val AUTO_RESPONSE = "auto_response"
    }

    private val reentrantLock = ReentrantLock()
    private lateinit var swAutoResponse: SwitchCompat
    private lateinit var llButtons: LinearLayout
    private lateinit var btnSafe: Button
    private lateinit var btnMayday: Button
    private lateinit var lvMessages: ListView
    private lateinit var requesters: ArrayList<String>
    private lateinit var adapter: ArrayAdapter<String>
    private var broadcastReceiver: BroadcastReceiver? = null
    private lateinit var sharedPreferences: SharedPreferences

    private val requestPermissions =
        registerForActivityResult(ActivityResultContracts.RequestMultiplePermissions()) { }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_bai4)

        findViewsByIds()
        initVariables()
        handleOnClickListener()

        requestPermissions.launch(
            arrayOf(Manifest.permission.RECEIVE_SMS, Manifest.permission.SEND_SMS)
        )
    }

    private fun findViewsByIds() {
        swAutoResponse = findViewById(R.id.sw_auto_response)
        llButtons = findViewById(R.id.ll_buttons)
        lvMessages = findViewById(R.id.lv_messages)
        btnSafe = findViewById(R.id.btn_safe)
        btnMayday = findViewById(R.id.btn_mayday)
    }

    private fun initVariables() {
        sharedPreferences = getPreferences(Context.MODE_PRIVATE)
        requesters = ArrayList()
        adapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, requesters)
        lvMessages.adapter = adapter

        // Load lại trạng thái Auto Response của lần chạy trước
        val autoResponse = sharedPreferences.getBoolean(AUTO_RESPONSE, false)
        swAutoResponse.isChecked = autoResponse
        if (autoResponse) llButtons.visibility = View.GONE

        initBroadcastReceiver()

        // TODO (đề yêu cầu SV tự làm): lấy danh sách SĐT từ Intent đã start Activity
        //  (trường hợp app đang tắt) rồi gọi processReceiveAddresses(...) để xử lý.
    }

    private fun initBroadcastReceiver() {
        broadcastReceiver = object : BroadcastReceiver() {
            override fun onReceive(context: Context, intent: Intent) {
                val addresses =
                    intent.getStringArrayListExtra(SmsReceiver.SMS_MESSAGE_ADDRESS_KEY) ?: return
                processReceiveAddresses(addresses)
            }
        }
    }

    /** Cập nhật ListView; nếu bật Auto Response thì trả lời luôn. */
    fun processReceiveAddresses(addresses: ArrayList<String>) {
        for (address in addresses) {
            if (!requesters.contains(address)) {
                reentrantLock.withLock {
                    requesters.add(address)
                    adapter.notifyDataSetChanged()
                }
            }
            if (swAutoResponse.isChecked) respond(true)
        }
    }

    /** Trả lời 1 SĐT: xóa khỏi ListView rồi gửi SMS. */
    private fun respond(to: String, response: String) {
        reentrantLock.withLock {
            requesters.remove(to)
            adapter.notifyDataSetChanged()
        }
        sendSms(to, response)
    }

    /** Trả lời tất cả SĐT đang chờ. */
    fun respond(ok: Boolean) {
        val okString = getString(R.string.i_am_safe_and_well_worry_not)
        val notOkString = getString(R.string.tell_my_mother_i_love_her)
        val outputString = if (ok) okString else notOkString
        val requestersCopy = ArrayList(requesters)   // copy để vừa duyệt vừa xóa
        for (to in requestersCopy) respond(to, outputString)
    }

    @Suppress("DEPRECATION")
    private fun sendSms(to: String, text: String) {
        try {
            val sms = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
                getSystemService(SmsManager::class.java)
            } else {
                SmsManager.getDefault()
            }
            sms.sendTextMessage(to, null, text, null, null)
        } catch (e: SecurityException) {
            Toast.makeText(this, "Chưa có quyền SEND_SMS", Toast.LENGTH_SHORT).show()
        }
    }

    private fun handleOnClickListener() {
        btnSafe.setOnClickListener { respond(true) }
        btnMayday.setOnClickListener { respond(false) }

        swAutoResponse.setOnCheckedChangeListener { _, isChecked ->
            // Bật Auto Response → ẩn 2 nút trả lời
            llButtons.visibility = if (isChecked) View.GONE else View.VISIBLE
            // Lưu lại để lần chạy sau load lên
            sharedPreferences.edit().putBoolean(AUTO_RESPONSE, isChecked).apply()
        }
    }

    // Đăng ký/hủy receiver (đăng ký bằng code) theo vòng đời Activity
    override fun onStart() {
        super.onStart()
        isRunning = true
        if (broadcastReceiver == null) initBroadcastReceiver()
        ContextCompat.registerReceiver(
            this,
            broadcastReceiver,
            IntentFilter(SmsReceiver.SMS_FORWARD_BROADCAST_RECEIVER),
            ContextCompat.RECEIVER_NOT_EXPORTED
        )
    }

    override fun onStop() {
        super.onStop()
        isRunning = false
        broadcastReceiver?.let { unregisterReceiver(it) }
    }
}
