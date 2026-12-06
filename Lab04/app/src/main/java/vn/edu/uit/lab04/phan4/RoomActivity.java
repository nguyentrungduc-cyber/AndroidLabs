package vn.edu.uit.lab04.phan4;

import android.os.Bundle;
import android.util.Log;
import android.widget.ArrayAdapter;
import android.widget.ListView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executors;

import vn.edu.uit.lab04.R;

public class RoomActivity extends AppCompatActivity {

    private ContactDao contactDao;
    private final List<String> items = new ArrayList<>();
    private ArrayAdapter<String> adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_room);

        AppDatabase db = AppDatabase.getInstance(this);
        contactDao = db.contactDao();

        ListView lvContacts = findViewById(R.id.lv_contacts);
        adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, items);
        lvContacts.setAdapter(adapter);

        // 1. Lắng nghe dữ liệu (tự động cập nhật mỗi khi có thay đổi)
        contactDao.getAllContacts().observe(this, contacts -> {
            Log.d("RoomDB", "Số lượng contact: " + contacts.size());

            // Hiển thị kết quả: không cần gọi lại query, LiveData tự đẩy dữ liệu mới về
            items.clear();
            for (Contact c : contacts) {
                items.add(c.getId() + " - " + c.getName() + " - " + c.getPhoneNumber());
            }
            adapter.notifyDataSetChanged();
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
