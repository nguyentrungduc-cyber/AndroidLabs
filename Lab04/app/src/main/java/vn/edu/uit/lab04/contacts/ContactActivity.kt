package vn.edu.uit.lab04.contacts

import android.os.Bundle
import android.util.Log
import androidx.appcompat.app.AppCompatActivity
import vn.edu.uit.lab04.R

class ContactActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_contact)

        val db = DatabaseHandler(this)

        // CRUD Operations – Inserting Contacts
        Log.d("Insert: ", "Inserting ..")
        db.addContact(Contact("Ravi", "9100000000"))
        db.addContact(Contact("Srinivas", "9199999999"))
        db.addContact(Contact("Tommy", "9522222222"))
        db.addContact(Contact("Karthik", "9533333333"))

        // Reading all contacts
        Log.e("Reading: ", "Reading all contacts..")
        val contacts = db.getAllContacts()

        for (cn in contacts) {
            val log = "Id: ${cn.id} ,Name: ${cn.name} ,Phone: ${cn.phoneNumber}"
            Log.e("Name: ", log)
        }

        // TODO (đề yêu cầu SV tự làm):
        //  1) Hiển thị list Contact ra ListView (R.id.lv_contacts) bằng adapter.
        //  2) Nhấn giữ lâu (long click) 1 contact → xóa khỏi Database rồi cập nhật lại list.
    }
}
