package vn.edu.uit.lab03

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import vn.edu.uit.lab03.bai1.Bai1Activity
import vn.edu.uit.lab03.bai4.EmergencyActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(48, 80, 48, 48)
        }

        root.addView(TextView(this).apply {
            text = "Lab 03 – Broadcast Receiver"
            textSize = 18f
            setPadding(0, 0, 0, 40)
        })

        data class Item(val label: String, val cls: Class<*>)
        val items = listOf(
            Item("Bài 1: Nhận tin nhắn (đăng ký bằng code)", Bai1Activity::class.java),
            Item("Bài 4: Trả lời tin nhắn khẩn cấp",          EmergencyActivity::class.java),
        )
        items.forEach { item ->
            root.addView(Button(this).apply {
                text = item.label
                setOnClickListener { startActivity(Intent(this@MainActivity, item.cls)) }
            })
        }

        // Bài 2 không có màn hình riêng: receiver nằm trong Manifest
        root.addView(TextView(this).apply {
            text = "Bài 2: không có màn hình – mở app 1 lần rồi cắm/rút sạc để thấy Toast."
            setPadding(0, 40, 0, 0)
        })

        setContentView(root)
    }
}
