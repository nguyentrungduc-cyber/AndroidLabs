package vn.edu.uit.lab04.students

data class Student(
    val id: Long = 0,        // 0 = chưa lưu, SQLite tự sinh khi insert
    val mssv: String,
    val name: String,
    val lop: String
)
