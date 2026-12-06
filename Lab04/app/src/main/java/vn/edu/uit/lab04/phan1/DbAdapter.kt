package vn.edu.uit.lab04.phan1

import android.content.ContentValues
import android.content.Context
import android.database.Cursor
import android.database.sqlite.SQLiteDatabase

/** Xử lý các thao tác với CSDL: mở/đóng, thêm, xóa, lấy user. */
class DbAdapter(private val context: Context) {
    companion object {
        const val KEY_ID = "_id"
        const val KEY_NAME = "name"
        private const val DATABASE_NAME = "Database_Demo"
        private const val DATABASE_TABLE = "users"
        private const val DATABASE_VERSION = 2
    }

    private var dbHelper: DatabaseHelper? = null // Khai báo tham chếu đến DatabaseHelper
    private var sqLiteDatabase: SQLiteDatabase? = null

    fun open(): DbAdapter {
        dbHelper = DatabaseHelper(context, DATABASE_NAME, null, DATABASE_VERSION)
        sqLiteDatabase = dbHelper!!.writableDatabase
        return this
    }

    fun close() {
        dbHelper?.close()
    }

    fun createUser(name: String): Long {
        val initialValues = ContentValues().apply { put(KEY_NAME, name) }
        return sqLiteDatabase!!.insert(DATABASE_TABLE, null, initialValues)
    }

    fun deleteUser(rowId: Long): Boolean =
        sqLiteDatabase!!.delete(DATABASE_TABLE, "$KEY_ID=$rowId", null) > 0

    fun deleteAllUsers(): Boolean =
        sqLiteDatabase!!.delete(DATABASE_TABLE, null, null) > 0

    fun getAllUsers(): Cursor =
        sqLiteDatabase!!.query(DATABASE_TABLE, arrayOf(KEY_ID, KEY_NAME), null, null, null, null, null)
}
