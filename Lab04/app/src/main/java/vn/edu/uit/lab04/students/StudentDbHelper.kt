package vn.edu.uit.lab04.students

import android.content.ContentValues
import android.content.Context
import android.database.Cursor
import android.database.sqlite.SQLiteConstraintException
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

class StudentDbHelper(context: Context) :
    SQLiteOpenHelper(context, DATABASE_NAME, null, DATABASE_VERSION) {

    companion object {
        private const val DATABASE_NAME = "students.db"
        private const val DATABASE_VERSION = 1
        private const val TABLE = "students"
        private const val COL_ID = "id"
        private const val COL_MSSV = "mssv"
        private const val COL_NAME = "name"
        private const val COL_LOP = "lop"
    }

    override fun onCreate(db: SQLiteDatabase) {
        // MSSV là duy nhất → thêm/sửa trùng MSSV sẽ bị từ chối
        db.execSQL(
            "CREATE TABLE $TABLE (" +
                    "$COL_ID INTEGER PRIMARY KEY AUTOINCREMENT," +
                    "$COL_MSSV TEXT NOT NULL UNIQUE," +
                    "$COL_NAME TEXT NOT NULL," +
                    "$COL_LOP TEXT)"
        )
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        db.execSQL("DROP TABLE IF EXISTS $TABLE")
        onCreate(db)
    }

    private fun toValues(s: Student) = ContentValues().apply {
        put(COL_MSSV, s.mssv)
        put(COL_NAME, s.name)
        put(COL_LOP, s.lop)
    }

    private fun Cursor.toStudent() = Student(
        id = getLong(getColumnIndexOrThrow(COL_ID)),
        mssv = getString(getColumnIndexOrThrow(COL_MSSV)),
        name = getString(getColumnIndexOrThrow(COL_NAME)),
        lop = getString(getColumnIndexOrThrow(COL_LOP)) ?: ""
    )

    /** Thêm sinh viên. Trả về false nếu MSSV đã tồn tại. */
    fun add(student: Student): Boolean =
        writableDatabase.insert(TABLE, null, toValues(student)) != -1L

    fun getAll(): List<Student> {
        val list = ArrayList<Student>()
        readableDatabase.query(TABLE, null, null, null, null, null, "$COL_NAME COLLATE NOCASE ASC")
            .use { c -> while (c.moveToNext()) list.add(c.toStudent()) }
        return list
    }

    fun get(id: Long): Student? =
        readableDatabase.query(TABLE, null, "$COL_ID = ?", arrayOf(id.toString()), null, null, null)
            .use { c -> if (c.moveToFirst()) c.toStudent() else null }

    /** Sửa sinh viên. Trả về false nếu MSSV mới trùng với người khác. */
    fun update(student: Student): Boolean = try {
        writableDatabase.update(TABLE, toValues(student), "$COL_ID = ?", arrayOf(student.id.toString())) > 0
    } catch (e: SQLiteConstraintException) {
        false
    }

    fun delete(id: Long): Boolean =
        writableDatabase.delete(TABLE, "$COL_ID = ?", arrayOf(id.toString())) > 0
}
