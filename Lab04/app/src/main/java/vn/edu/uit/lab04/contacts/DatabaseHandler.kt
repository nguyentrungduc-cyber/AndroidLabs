package vn.edu.uit.lab04.contacts

import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper
import android.content.ContentValues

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
        val createContactsTable =
            ("CREATE TABLE " + TABLE_CONTACTS +
                    "("
                    + KEY_ID + " INTEGER PRIMARY KEY,"
                    + KEY_NAME + " TEXT,"
                    + KEY_PH_NO + " TEXT" + ")" +
                    "")
        db.execSQL(createContactsTable)
    }

    // Nâng version: hủy bảng cũ, tạo lại
    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        db.execSQL("DROP TABLE IF EXISTS $TABLE_CONTACTS")
        onCreate(db)
    }

    // ===== Đề: "các hàm còn lại SV tự viết" – đang để trống để app vẫn chạy được =====

    /** Thêm contact mới. Gợi ý: ContentValues + writableDatabase.insert(...) */
    fun addContact(contact: Contact): Long {

        // Vì class này ĐÃ KẾ THỪA SQLiteOpenHelper
        // nên nó sở hữu sẵn thuộc tính writableDatabase!
        val db = writableDatabase

        val values = ContentValues().apply {
            put(KEY_NAME, contact.name)
            put(KEY_PH_NO, contact.phoneNumber)
        }

        // Có kiểu dữ liệu là Long, và nó chứa ID của dòng vừa được thêm vào hoặc mã báo lỗi.
        val result = db.insert(TABLE_CONTACTS, null, values)
        // Không đóng db.close() ở đây để các lệnh tiếp theo vẫn đọc/ghi được
        return result
    }

    /** Lấy 1 contact theo id. Gợi ý: readableDatabase.query(...) với điều kiện id = ? */
    fun getContact(id: Int): Contact? {
        val db = readableDatabase

        /*
        db.query(
        tên_bảng,
        các_cột_muốn_lấy,
        điều_kiện_lọc,
        giá_trị_điều_kiện,
        GROUP BY,
        HAVING,
        ORDER BY
)
         */
        val cursor = db.query(
            TABLE_CONTACTS,
            arrayOf(KEY_ID, KEY_NAME, KEY_PH_NO),
            "$KEY_ID = ?", // điều kiện lọc
            arrayOf(id.toString()), // cung cấp giá trị thay cho dấu ?
            null, null, null
        )

        val contact = if (cursor.moveToFirst()) {
            Contact(
                id = cursor.getInt(cursor.getColumnIndexOrThrow(KEY_ID)),
                name = cursor.getString(cursor.getColumnIndexOrThrow(KEY_NAME)),
                phoneNumber = cursor.getString(cursor.getColumnIndexOrThrow(KEY_PH_NO))
            )
        } else {
            null
        }

        cursor.close() // Đóng cursor để giải phóng bộ nhớ (Rất tốt!)
        return contact
    }

    /** Lấy tất cả contact. Gợi ý: duyệt Cursor, mỗi dòng tạo 1 Contact. */
    fun getAllContacts(): List<Contact> {
        val contacts = mutableListOf<Contact>()
        val db = readableDatabase
        val cursor = db.rawQuery(
            "SELECT * FROM $TABLE_CONTACTS",
            null
        )

        while (cursor.moveToNext()) {
            contacts.add(
                Contact(
                    id = cursor.getInt(cursor.getColumnIndexOrThrow(KEY_ID)),
                    name = cursor.getString(cursor.getColumnIndexOrThrow(KEY_NAME)),
                    phoneNumber = cursor.getString(cursor.getColumnIndexOrThrow(KEY_PH_NO))
                )
            )
        }

        cursor.close()
        db.close()
        return contacts
    }

    /** Sửa contact, trả về số dòng bị ảnh hưởng. Gợi ý: update(...) */
    fun updateContact(contact: Contact): Int {
        val db = writableDatabase

        val values = ContentValues().apply {
            put(KEY_NAME, contact.name)
            put(KEY_PH_NO, contact.phoneNumber)
        }

        val rowsUpdated = db.update(
            TABLE_CONTACTS,
            values,
            "$KEY_ID = ?",
            arrayOf(contact.id.toString())
        )

        db.close()
        return rowsUpdated
    }

    fun deleteContact(id: Int): Int {
        val db = writableDatabase

        val rowsDeleted = db.delete(
            TABLE_CONTACTS,
            "$KEY_ID = ?",
            arrayOf(id.toString())
        )

        db.close()
        return rowsDeleted
    }
}
