package vn.edu.uit.lab04.students

import android.content.Context
import android.content.DialogInterface
import android.view.LayoutInflater
import android.widget.EditText
import androidx.appcompat.app.AlertDialog
import vn.edu.uit.lab04.R

/** Dialog dùng chung cho Thêm (student = null) và Sửa (student != null). */
object StudentForm {

    /**
     * onSave trả về true nếu lưu thành công (dialog sẽ đóng),
     * false nếu thất bại (vd. trùng MSSV) → dialog giữ nguyên để người dùng sửa lại.
     */
    fun show(context: Context, student: Student?, onSave: (Student) -> Boolean) {
        val view = LayoutInflater.from(context).inflate(R.layout.dialog_student, null)
        val etMssv = view.findViewById<EditText>(R.id.et_mssv)
        val etName = view.findViewById<EditText>(R.id.et_name)
        val etLop = view.findViewById<EditText>(R.id.et_lop)

        student?.let {
            etMssv.setText(it.mssv)
            etName.setText(it.name)
            etLop.setText(it.lop)
        }

        val dialog = AlertDialog.Builder(context)
            .setTitle(if (student == null) "Thêm sinh viên" else "Sửa sinh viên")
            .setView(view)
            .setPositiveButton("Lưu", null)   // gán listener sau để kiểm soát việc đóng dialog
            .setNegativeButton("Hủy", null)
            .create()

        dialog.setOnShowListener {
            dialog.getButton(DialogInterface.BUTTON_POSITIVE).setOnClickListener {
                val mssv = etMssv.text.toString().trim()
                val name = etName.text.toString().trim()
                val lop = etLop.text.toString().trim()

                if (mssv.isEmpty()) { etMssv.error = "Nhập MSSV"; return@setOnClickListener }
                if (name.isEmpty()) { etName.error = "Nhập họ tên"; return@setOnClickListener }

                val saved = onSave(Student(student?.id ?: 0L, mssv, name, lop))
                if (saved) dialog.dismiss() else etMssv.error = "MSSV đã tồn tại"
            }
        }
        dialog.show()
    }
}
