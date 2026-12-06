package vn.edu.uit.lab04.phan4;

import android.os.Bundle;
import android.util.Log;

import androidx.appcompat.app.AppCompatActivity;

import java.util.concurrent.Executors;

import vn.edu.uit.lab04.R;

public class RoomActivity extends AppCompatActivity {

    private ContactDao contactDao;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_room);

        AppDatabase db = AppDatabase.getInstance(this);
        contactDao = db.contactDao();

        // 1. Lắng nghe dữ liệu (tự động cập nhật mỗi khi có thay đổi)
        contactDao.getAllContacts().observe(this, contacts -> {
            Log.d("RoomDB", "Số lượng contact: " + contacts.size());

            // TODO (đề: "hoàn thiện bài này và hiển thị kết quả"):
            //  đổ danh sách `contacts` lên ListView (R.id.lv_contacts) hoặc RecyclerView.
        });

        // 2. Thêm dữ liệu (Room không cho thao tác DB trên Main Thread → chạy luồng phụ)
        findViewById(R.id.btn_add).setOnClickListener(v -> {
            String name = "User Room";
            String phone = "0123456";

            Executors.newSingleThreadExecutor().execute(() ->
                    contactDao.insert(new Contact(name, phone)));
        });
    }
}
