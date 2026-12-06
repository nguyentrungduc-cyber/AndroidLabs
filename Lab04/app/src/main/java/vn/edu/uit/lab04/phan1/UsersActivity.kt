package vn.edu.uit.lab04.phan1

import android.database.Cursor
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.ListView
import androidx.appcompat.app.AppCompatActivity
import vn.edu.uit.lab04.R

class UsersActivity : AppCompatActivity() {

    private lateinit var dbAdapter: DbAdapter
    private var cursor: Cursor? = null
    private lateinit var users: List<String>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_users)

        dbAdapter = DbAdapter(this)
        dbAdapter.open()
        dbAdapter.deleteAllUsers()
        for (i in 0 until 10) {
            dbAdapter.createUser("Nguyễn Văn An $i")
        }

        users = getData()
        showData()
    }

    private fun getData(): List<String> {
        val list = ArrayList<String>()
        cursor = dbAdapter.getAllUsers()
        cursor?.let { c ->
            val nameIndex = c.getColumnIndexOrThrow(DbAdapter.KEY_NAME)
            while (c.moveToNext()) {
                list.add(c.getString(nameIndex))
            }
        }
        return list
    }

    private fun showData() {
        val lvUser = findViewById<ListView>(R.id.lv_user)
        lvUser.adapter = ArrayAdapter(this, R.layout.item_user, users)
    }

    // Bước 5 của đề: đóng CSDL khi xong
    override fun onDestroy() {
        super.onDestroy()
        cursor?.close()
        dbAdapter.close()
    }
}
