package vn.edu.uit.lab04

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import vn.edu.uit.lab04.contacts.ContactActivity
import vn.edu.uit.lab04.phan1.UsersActivity
import vn.edu.uit.lab04.phan2.QlsvActivity
import vn.edu.uit.lab04.phan4.RoomActivity
import vn.edu.uit.lab04.students.StudentListActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(48, 80, 48, 48)
        }
        root.addView(TextView(this).apply {
            text = "Lab 04 – SQLite & Room"
            textSize = 18f
            setPadding(0, 0, 0, 40)
        })

        data class Item(val label: String, val cls: Class<*>)
        val items = listOf(
            Item("Phần 1.1: SQLiteOpenHelper + DbAdapter (Users)", UsersActivity::class.java),
            Item("Phần 1.2: Quản lý Contact (DatabaseHandler)",     ContactActivity::class.java),
            Item("Phần 2: CSDL có sẵn trong assets (qlsv.db)",       QlsvActivity::class.java),
            Item("Phần 3: Quản lý sinh viên (nâng cao)",             StudentListActivity::class.java),
            Item("Phần 4: Room Database (Java)",                     RoomActivity::class.java),
        )
        items.forEach { item ->
            root.addView(Button(this).apply {
                text = item.label
                setOnClickListener { startActivity(Intent(this@MainActivity, item.cls)) }
            })
        }
        setContentView(root)
    }
}
