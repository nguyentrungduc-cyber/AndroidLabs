package vn.edu.uit.lab04.students

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import vn.edu.uit.lab04.R

/** Xem chi tiết 1 sinh viên + Sửa + Xóa. */
class StudentDetailActivity : AppCompatActivity() {

    companion object {
        const val EXTRA_ID = "student_id"
    }

    private lateinit var db: StudentDbHelper
    private var studentId = -1L

    private lateinit var tvName: TextView
    private lateinit var tvMssv: TextView
    private lateinit var tvLop: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_student_detail)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)   // nút ← trên ActionBar

        db = StudentDbHelper(this)
        studentId = intent.getLongExtra(EXTRA_ID, -1L)

        tvName = findViewById(R.id.tv_name)
        tvMssv = findViewById(R.id.tv_mssv)
        tvLop = findViewById(R.id.tv_lop)

        findViewById<Button>(R.id.btn_edit).setOnClickListener {
            val current = db.get(studentId) ?: return@setOnClickListener
            StudentForm.show(this, current) { updated ->
                val ok = db.update(updated)
                if (ok) bind()
                ok
            }
        }

        findViewById<Button>(R.id.btn_delete).setOnClickListener {
            val current = db.get(studentId) ?: return@setOnClickListener
            AlertDialog.Builder(this)
                .setTitle("Xóa sinh viên")
                .setMessage("Xóa ${current.name} (${current.mssv})?")
                .setPositiveButton("Xóa") { _, _ ->
                    db.delete(studentId)
                    Toast.makeText(this, "Đã xóa ${current.name}", Toast.LENGTH_SHORT).show()
                    finish()
                }
                .setNegativeButton("Hủy", null)
                .show()
        }

        bind()
    }

    private fun bind() {
        val s = db.get(studentId)
        if (s == null) {      // không tìm thấy (đã bị xóa) → thoát
            finish()
            return
        }
        tvName.text = s.name
        tvMssv.text = "MSSV: ${s.mssv}"
        tvLop.text = "Lớp: ${s.lop}"
    }

    override fun onSupportNavigateUp(): Boolean {
        finish()
        return true
    }

    override fun onDestroy() {
        super.onDestroy()
        db.close()
    }
}
