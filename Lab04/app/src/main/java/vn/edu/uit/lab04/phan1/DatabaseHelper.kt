package vn.edu.uit.lab04.phan1

import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

/** Quản lý việc tạo CSDL và version của CSDL. */
class DatabaseHelper(
    context: Context,
    name: String,
    factory: SQLiteDatabase.CursorFactory?,
    version: Int
) : SQLiteOpenHelper(context, name, factory, version) {

    companion object {
        private const val DATABASE_CREATE =
            "create table users (_id integer primary key autoincrement, name text not null);"
    }

    override fun onCreate(db: SQLiteDatabase) {
        db.execSQL(DATABASE_CREATE)
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        // Version đổi → hủy bảng cũ, tạo lại
        db.execSQL("DROP TABLE IF EXISTS users")
        onCreate(db)
    }
}
