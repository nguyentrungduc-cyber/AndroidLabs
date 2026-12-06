package vn.edu.uit.lab04.phan2

import android.database.sqlite.SQLiteDatabase
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.ListView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import vn.edu.uit.lab04.R
import java.io.File
import java.io.FileOutputStream

/** Phần 2 (Database-first): copy qlsv.db từ assets vào /databases rồi mở lên dùng. */
class QlsvActivity : AppCompatActivity() {

    private val databaseName = "qlsv.db"
    private var database: SQLiteDatabase? = null

    private lateinit var lv: ListView
    private lateinit var mylist: ArrayList<String>
    private lateinit var myadapter: ArrayAdapter<String>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_qlsv)

        // Copy CSDL từ assets vào thư mục databases (chỉ khi chưa có)
        processCopy()

        // Mở CSDL trong ứng dụng lên
        database = openOrCreateDatabase(databaseName, MODE_PRIVATE, null)

        // Tạo ListView
        lv = findViewById(R.id.lv)
        mylist = ArrayList()
        myadapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, mylist)
        lv.adapter = myadapter

        // Truy vấn CSDL và cập nhật hiển thị lên ListView
        val c = database!!.query("qlsv", null, null, null, null, null, null)
        while (c.moveToNext()) {
            mylist.add(c.getString(0) + "-" + c.getString(1) + "-" + c.getString(2))
        }
        c.close()
        myadapter.notifyDataSetChanged()
    }

    private fun processCopy() {
        val dbFile = getDatabasePath(databaseName)
        if (!dbFile.exists()) {
            try {
                copyDataBaseFromAsset(dbFile)
                Toast.makeText(this, "Copying success from Assets folder", Toast.LENGTH_LONG).show()
            } catch (e: Exception) {
                Toast.makeText(this, e.toString(), Toast.LENGTH_LONG).show()
            }
        }
    }

    /** Copy file DB từ thư mục assets vào file DB mới tạo trong ứng dụng. */
    private fun copyDataBaseFromAsset(outFile: File) {
        // Kiểm tra nếu thư mục chưa có thì tạo mới
        outFile.parentFile?.mkdirs()
        assets.open(databaseName).use { input ->
            FileOutputStream(outFile).use { output ->
                input.copyTo(output)
            }
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        database?.close()
    }
}
