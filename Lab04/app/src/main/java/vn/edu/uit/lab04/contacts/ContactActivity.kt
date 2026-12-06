package vn.edu.uit.lab04.contacts

import android.os.Bundle
import android.util.Log
import android.widget.ArrayAdapter
import android.widget.ListView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import vn.edu.uit.lab04.R

class ContactActivity : AppCompatActivity() {

    private lateinit var db: DatabaseHandler
    private lateinit var adapter: ArrayAdapter<String>

    // Dữ liệu thật (có id) và dữ liệu hiển thị (chuỗi) luôn cùng thứ tự → dùng chung position
    private var contacts: List<Contact> = emptyList()
    private val items = ArrayList<String>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_contact)

        db = DatabaseHandler(this)

        // Chỉ thêm dữ liệu mẫu khi bảng còn trống, tránh mỗi lần mở lại bị nhân đôi
        if (db.getAllContacts().isEmpty()) {
            Log.d("Insert: ", "Inserting ..")
            db.addContact(Contact("Ravi", "9100000000"))
            db.addContact(Contact("Srinivas", "9199999999"))
            db.addContact(Contact("Tommy", "9522222222"))
            db.addContact(Contact("Karthik", "9533333333"))
        }

        // Hiển thị list Contact ra ListView
        val lvContacts = findViewById<ListView>(R.id.lv_contacts)
        adapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, items)
        lvContacts.adapter = adapter

        // Nhấn giữ lâu (long click) → xóa contact khỏi Database rồi cập nhật lại list
        lvContacts.setOnItemLongClickListener { _, _, position, _ ->
            val contact = contacts[position]
            db.deleteContact(contact.id)
            Toast.makeText(this, "Đã xóa ${contact.name}", Toast.LENGTH_SHORT).show()
            loadContacts()
            true   // đã xử lý sự kiện, không gọi thêm click thường
        }

        loadContacts()
    }

    /** Đọc lại toàn bộ contact từ DB, ghi log và cập nhật ListView. */
    private fun loadContacts() {
        Log.e("Reading: ", "Reading all contacts..")
        contacts = db.getAllContacts()

        items.clear()
        for (cn in contacts) {
            Log.e("Name: ", "Id: ${cn.id} ,Name: ${cn.name} ,Phone: ${cn.phoneNumber}")
            items.add("${cn.name} - ${cn.phoneNumber}")
        }
        adapter.notifyDataSetChanged()
    }

    override fun onDestroy() {
        super.onDestroy()
        db.close()
    }
}
