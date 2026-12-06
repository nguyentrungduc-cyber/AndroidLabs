package vn.edu.uit.lab04.contacts

import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

class DatabaseHandler(context: Context) :
    SQLiteOpenHelper(context, DATABASE_NAME, null, DATABASE_VERSION) {

    companion object {
        private const val DATABASE_VERSION = 1
        private const val DATABASE_NAME = "contactsManager"
        private const val TABLE_CONTACTS = "contacts"
        private const val KEY_ID = "id"
        private const val KEY_NAME = "name"
        private const val KEY_PH_NO = "phone_number"
    }

    // Tạo bảng
    override fun onCreate(db: SQLiteDatabase) {
        val createContactsTable = ("CREATE TABLE " + TABLE_CONTACTS + "("
                + KEY_ID + " INTEGER PRIMARY KEY," + KEY_NAME + " TEXT,"
                + KEY_PH_NO + " TEXT" + ")")
        db.execSQL(createContactsTable)
    }

    // Nâng version: hủy bảng cũ, tạo lại
    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        db.execSQL("DROP TABLE IF EXISTS $TABLE_CONTACTS")
        onCreate(db)
    }

    // ===== Đề: "các hàm còn lại SV tự viết" – đang để trống để app vẫn chạy được =====

    /** Thêm contact mới. Gợi ý: ContentValues + writableDatabase.insert(...) */
    fun addContact(contact: Contact) {
        // TODO
    }

    /** Lấy 1 contact theo id. Gợi ý: readableDatabase.query(...) với điều kiện id = ? */
    fun getContact(id: Int): Contact? {
        // TODO
        return null
    }

    /** Lấy tất cả contact. Gợi ý: duyệt Cursor, mỗi dòng tạo 1 Contact. */
    fun getAllContacts(): List<Contact> {
        // TODO
        return emptyList()
    }

    /** Sửa contact, trả về số dòng bị ảnh hưởng. Gợi ý: update(...) */
    fun updateContact(contact: Contact): Int {
        // TODO
        return 0
    }

    /** Xóa contact. Gợi ý: delete(...) theo id */
    fun deleteContact(contact: Contact) {
        // TODO
    }
}
