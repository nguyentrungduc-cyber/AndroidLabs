package vn.edu.uit.lab05;

import android.os.Bundle;

public class DetailActivity extends Screen {
    @Override protected void onCreate(Bundle state) {
        super.onCreate(state);
        title("Chi tiết · UIT");
        button(root,"Quay lại",v -> finish());
    }
    @Override public void finish() {
        super.finish();
        overridePendingTransition(R.anim.enter_left,R.anim.exit_right);
    }
}