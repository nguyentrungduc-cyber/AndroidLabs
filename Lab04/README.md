# Lab 04 – SQLite & Room

## Cấu trúc

```
app/src/main/
├── assets/qlsv.db                      ← CSDL có sẵn (Phần 2)
└── java/vn/edu/uit/lab04/
    ├── MainActivity.kt                 ← menu điều hướng
    ├── phan1/                          ← Phần 1.1 (tham khảo)
    │   ├── DatabaseHelper.kt           ← SQLiteOpenHelper
    │   ├── DbAdapter.kt                ← mở/đóng, thêm, xóa, lấy user
    │   └── UsersActivity.kt
    ├── contacts/                       ← Phần 1.2 (thực hành)
    │   ├── Contact.kt
    │   ├── DatabaseHandler.kt          ← onCreate/onUpgrade có sẵn, CRUD để TODO
    │   └── ContactActivity.kt
    ├── phan2/QlsvActivity.kt           ← copy qlsv.db từ assets rồi query
    └── phan4/                          ← Room (viết bằng Java theo đề)
        ├── Contact.java                ← @Entity
        ├── ContactDao.java             ← @Dao
        ├── AppDatabase.java            ← Singleton
        └── RoomActivity.java
```

## Tiến độ

| Phần | Nội dung | Trạng thái |
|------|----------|------------|
| 1.1 | SQLiteOpenHelper + DbAdapter → ListView | ✅ |
| 1.2 | Quản lý Contact (CRUD + ListView + long click xóa) | ⏳ TODO |
| 2 | CSDL có sẵn trong assets (`qlsv.db`) | ✅ |
| 2.3 / 3 | Quản lý sinh viên: RecyclerView + CardView + SQLite (bài nâng cao) | ⏳ chưa làm |
| 4 | Room: Entity, DAO, Database, LiveData | ✅ khung theo PDF, còn TODO hiển thị kết quả |

## TODO theo đề (SV tự làm)

1. `DatabaseHandler.kt`: viết `addContact`, `getContact`, `getAllContacts`, `updateContact`, `deleteContact`.
2. `ContactActivity.kt`: hiện list Contact ra ListView; long click để xóa khỏi DB.
3. `RoomActivity.java`: đổ `contacts` (LiveData) lên danh sách để hiển thị kết quả.
4. Bài nâng cao (mục 2.3 / Phần 3): quản lý sinh viên với RecyclerView + CardView + SQLite.

## Lưu ý

- `qlsv.db` trong `assets/` là bản mẫu 3 dòng theo hình trong PDF (cột `MSSV`, `Lop`, `Hoten`).
  Có thể thay bằng file tự tạo bằng DB Browser for SQLite (nhớ **Write Changes**).
- Phần 2 chỉ copy DB lần đầu. Sửa `qlsv.db` xong phải **gỡ app** (hoặc Clear storage) rồi chạy lại.
- Xem file DB trên emulator: **App Inspection → Database Inspector**.
