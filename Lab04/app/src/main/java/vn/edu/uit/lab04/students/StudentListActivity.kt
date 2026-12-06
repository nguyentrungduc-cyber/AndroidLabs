package vn.edu.uit.lab04.students

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.floatingactionbutton.FloatingActionButton
import vn.edu.uit.lab04.R

/** Màn hình chính: danh sách sinh viên (RecyclerView + CardView) + nút thêm. */
class StudentListActivity : AppCompatActivity() {

    private lateinit var db: StudentDbHelper
    private lateinit var adapter: StudentAdapter
    private lateinit var tvEmpty: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_student_list)

        db = StudentDbHelper(this)
        tvEmpty = findViewById(R.id.tv_empty)

        // Nhấn vào 1 sinh viên → mở màn hình chi tiết, truyền id qua Intent
        adapter = StudentAdapter { student ->
            startActivity(
                Intent(this, StudentDetailActivity::class.java)
                    .putExtra(StudentDetailActivity.EXTRA_ID, student.id)
            )
        }
        findViewById<RecyclerView>(R.id.rv_students).apply {
            layoutManager = LinearLayoutManager(this@StudentListActivity)
            adapter = this@StudentListActivity.adapter
        }

        // Thêm sinh viên mới bằng Dialog
        findViewById<FloatingActionButton>(R.id.fab_add).setOnClickListener {
            StudentForm.show(this, null) { newStudent ->
                val ok = db.add(newStudent)
                if (ok) loadStudents()
                ok
            }
        }
    }

    // Quay về từ màn chi tiết (sau khi sửa/xóa) → load lại danh sách
    override fun onResume() {
        super.onResume()
        loadStudents()
    }

    private fun loadStudents() {
        val list = db.getAll()
        adapter.submit(list)
        tvEmpty.visibility = if (list.isEmpty()) View.VISIBLE else View.GONE
    }

    override fun onDestroy() {
        super.onDestroy()
        db.close()
    }
}
