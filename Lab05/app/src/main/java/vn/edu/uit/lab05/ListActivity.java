package vn.edu.uit.lab05;

import android.os.Bundle;
import android.text.*;
import android.transition.AutoTransition;
import android.transition.TransitionManager;
import android.view.*;
import android.widget.*;
import androidx.recyclerview.widget.*;
import androidx.recyclerview.widget.ListAdapter;
import java.util.*;

public class ListActivity extends Screen {
    private final ArrayList<Integer> items = new ArrayList<>();
    private final HashSet<Integer> expanded = new HashSet<>();
    private int next;
    private boolean descending;
    private EditText filter;
    private Rows rows;

    @Override protected void onCreate(Bundle state) {
        super.onCreate(state);
        title("Danh sách hồ sơ");
        if (state == null) {
            for(int i=1;i<=6;i++) items.add(i);
            next = 7;
        } else {
            items.addAll(state.getIntegerArrayList("items"));
            expanded.addAll(state.getIntegerArrayList("expanded"));
            next = state.getInt("next");
            descending = state.getBoolean("descending");
        }
        filter = new EditText(this);
        filter.setSingleLine();
        filter.setHint("Lọc theo số hồ sơ");
        root.addView(filter);
        if (state!=null) filter.setText(state.getString("filter"));
        LinearLayout actions = new LinearLayout(this);
        root.addView(actions);
        button(actions,"Thêm",v -> { items.add(next++); filter.setText(""); refresh(); });
        button(actions,"Đảo thứ tự",v -> { descending=!descending; refresh(); });
        RecyclerView list = new RecyclerView(this);
        list.setLayoutManager(new LinearLayoutManager(this));
        DefaultItemAnimator motion = new DefaultItemAnimator();
        motion.setAddDuration(260);
        motion.setRemoveDuration(220);
        motion.setMoveDuration(300);
        list.setItemAnimator(motion);
        rows = new Rows();
        list.setAdapter(rows);
        root.addView(list,-1,-1);
        filter.addTextChangedListener(new TextWatcher(){
            public void beforeTextChanged(CharSequence s,int start,int count,int after) {}
            public void onTextChanged(CharSequence s,int start,int before,int count) { refresh(); }
            public void afterTextChanged(Editable e) {}
        });
        refresh();
    }
    private void refresh() {
        ArrayList<Integer> visible = new ArrayList<>();
        String query = filter.getText().toString().trim();
        for (Integer id : items) if (id.toString().contains(query)) visible.add(id);
        if (descending) Collections.reverse(visible);
        rows.submitList(visible);
    }
    @Override protected void onSaveInstanceState(Bundle out) {
        super.onSaveInstanceState(out);
        out.putIntegerArrayList("items",items);
        out.putIntegerArrayList("expanded",new ArrayList<>(expanded));
        out.putInt("next",next);
        out.putBoolean("descending",descending);
        out.putString("filter",filter.getText().toString());
    }
    private class Rows extends ListAdapter<Integer,Row> {
        Rows() {
            super(new DiffUtil.ItemCallback<Integer>(){
                public boolean areItemsTheSame(Integer a,Integer b){ return a.equals(b); }
                public boolean areContentsTheSame(Integer a,Integer b){ return a.equals(b); }
            });
        }
        public Row onCreateViewHolder(ViewGroup parent,int type) {
            return new Row(new LinearLayout(ListActivity.this));
        }
        public void onBindViewHolder(Row holder,int position) { holder.bind(getItem(position)); }
    }
    private class Row extends RecyclerView.ViewHolder {
        final LinearLayout box;
        final TextView name,detail;
        final Button arrow,remove;
        int id;
        Row(LinearLayout layout) {
            super(layout);
            box=layout;
            box.setOrientation(LinearLayout.VERTICAL);
            box.setLayoutParams(new RecyclerView.LayoutParams(-1,-2));
            LinearLayout line = new LinearLayout(ListActivity.this);
            box.addView(line);
            name = new TextView(ListActivity.this);
            line.addView(name,new LinearLayout.LayoutParams(0,-2,1));
            arrow = button(line,"⌄",v -> toggle());
            remove = button(line,"Xóa",v -> {
                if (!items.remove(Integer.valueOf(id))) return;
                removeFromDisplay();
            });
            detail = new TextView(ListActivity.this);
            detail.setPadding(dp(12),dp(12),dp(12),dp(16));
            box.addView(detail);
        }
        void removeFromDisplay() {
            remove.setEnabled(false);
            expanded.remove(id);
            refresh();
        }
        void bind(int value) {
            id=value;
            name.setText("Hồ sơ "+id);
            detail.setText("Mã hồ sơ: "+id+" · Nhóm thực hành NT118");
            remove.setEnabled(true);
            boolean open = expanded.contains(id);
            arrow.animate().cancel();
            arrow.setRotation(open ? 180 : 0);
            arrow.setContentDescription(open ? "Thu gọn" : "Xem thêm");
            detail.setVisibility(open ? View.VISIBLE : View.GONE);
        }
        void toggle() {
            boolean open = !expanded.remove(id);
            if(open) expanded.add(id);
            TransitionManager.beginDelayedTransition(box,new AutoTransition().setDuration(240));
            detail.setVisibility(open ? View.VISIBLE : View.GONE);
            arrow.animate().rotation(open ? 180 : 0).setDuration(240).start();
            arrow.setContentDescription(open ? "Thu gọn" : "Xem thêm");
        }
    }
}