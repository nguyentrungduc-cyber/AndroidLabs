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
    ├── students/                       ← Phần 3 (nâng cao): quản lý sinh viên
    │   ├── Student.kt
    │   ├── StudentDbHelper.kt          ← bảng students, MSSV là UNIQUE
    │   ├── StudentAdapter.kt           ← RecyclerView.Adapter + ViewHolder
    │   ├── StudentForm.kt              ← Dialog dùng chung cho Thêm / Sửa
    │   ├── StudentListActivity.kt      ← danh sách (CardView) + nút FAB thêm
    │   └── StudentDetailActivity.kt    ← xem chi tiết, Sửa, Xóa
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
| 1.2 | Quản lý Contact (CRUD + ListView + long click xóa) | ✅ |
| 2 | CSDL có sẵn trong assets (`qlsv.db`) | ✅ |
| 3 (nâng cao) | Quản lý sinh viên: RecyclerView + CardView + SQLite | ✅ thêm (Dialog), xem chi tiết, sửa, xóa |
| 4 | Room: Entity, DAO, Database, LiveData → hiển thị lên ListView | ✅ |

## Lưu ý

- Bài nâng cao: nhấn vào 1 sinh viên → màn chi tiết (truyền `id` qua Intent); danh sách tự load lại ở `onResume`. Thêm/sửa trùng MSSV sẽ báo lỗi ngay trong dialog.

- `qlsv.db` trong `assets/` là bản mẫu 3 dòng theo hình trong PDF (cột `MSSV`, `Lop`, `Hoten`).
  Có thể thay bằng file tự tạo bằng DB Browser for SQLite (nhớ **Write Changes**).
- Phần 2 chỉ copy DB lần đầu. Sửa `qlsv.db` xong phải **gỡ app** (hoặc Clear storage) rồi chạy lại.
- Xem file DB trên emulator: **App Inspection → Database Inspector**.
