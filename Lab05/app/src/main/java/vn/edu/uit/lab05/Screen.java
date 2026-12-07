package vn.edu.uit.lab05;

import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.widget.*;
import androidx.fragment.app.FragmentActivity;

public class Screen extends FragmentActivity {
    LinearLayout root;
    int dp(float n) { return Math.round(getResources().getDisplayMetrics().density * n); }
    @Override protected void onCreate(Bundle state) {
        super.onCreate(state);
        root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(dp(16), dp(12), dp(16), dp(12));
        setContentView(root);
    }
    TextView title(String text) {
        TextView label = new TextView(this);
        label.setText(text);
        label.setTextSize(24);
        root.addView(label);
        return label;
    }
    Button button(LinearLayout box, String text, View.OnClickListener action) {
        Button button = new Button(this);
        button.setText(text);
        box.addView(button);
        button.setOnClickListener(action);
        return button;
    }
}