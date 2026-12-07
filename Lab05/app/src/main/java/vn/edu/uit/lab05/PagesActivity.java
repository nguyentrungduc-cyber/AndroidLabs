package vn.edu.uit.lab05;

import android.graphics.drawable.AnimatedVectorDrawable;
import android.os.Bundle;
import android.view.*;
import android.widget.*;
import androidx.fragment.app.Fragment;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;

public class PagesActivity extends Screen {
    private boolean intro;
    private ViewPager2 pager;
    @Override protected void onCreate(Bundle state) {
        super.onCreate(state);
        intro = getIntent().getBooleanExtra("intro",false);
        if (intro) button(root,"Bỏ qua",v -> complete());
        pager = new ViewPager2(this);
        pager.setId(R.id.pages);
        root.addView(pager,new LinearLayout.LayoutParams(-1,0,1));
        int count = intro ? 3 : 2;
        pager.setAdapter(new FragmentStateAdapter(this) {
            public int getItemCount() { return count; }
            public Fragment createFragment(int index) {
                Page page = new Page();
                Bundle args = new Bundle();
                args.putInt("index",index);
                args.putBoolean("intro",intro);
                page.setArguments(args);
                return page;
            }
        });
        pager.setPageTransformer((page,pos) -> page.setAlpha(1f - .45f*Math.min(1,Math.abs(pos))));
        ProgressBar progress = new ProgressBar(this,null,android.R.attr.progressBarStyleHorizontal);
        progress.setMax((count-1)*1000);
        root.addView(progress);
        pager.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback(){
            public void onPageScrolled(int position,float offset,int pixels) {
                progress.setProgress(Math.round((position+offset)*1000));
            }
        });
    }
    void complete() {
        getSharedPreferences("MainActivity",MODE_PRIVATE).edit().putBoolean("introduced",true).apply();
        finish();
        overridePendingTransition(android.R.anim.fade_in,android.R.anim.fade_out);
    }
    public static class Page extends Fragment {
        private boolean liked;
        @Override public View onCreateView(LayoutInflater inflater, ViewGroup parent, Bundle state) {
            PagesActivity host = (PagesActivity) requireActivity();
            int index = requireArguments().getInt("index");
            boolean intro = requireArguments().getBoolean("intro");
            LinearLayout box = new LinearLayout(host);
            box.setGravity(Gravity.CENTER);
            box.setOrientation(LinearLayout.VERTICAL);
            box.setBackgroundColor(new int[]{0xffe9f4fb,0xffeaf6f0,0xfffcf1e8}[index]);
            TextView title = new TextView(host);
            title.setTextSize(29);
            title.setText(intro ? new String[]{"Chuyển động","Tương tác","Sẵn sàng"}[index] : new String[]{"Trang thứ nhất","Trang thứ hai"}[index]);
            box.addView(title);
            TextView body = new TextView(host);
            body.setGravity(Gravity.CENTER);
            body.setText(intro ? new String[]{"Vuốt để khám phá các hiệu ứng.","Chạm vào trái tim để thích hoặc bỏ thích.","Mở bài thực hành Animation."}[index] : index==0 ? "Vuốt sang trái để tiếp tục." : "Vuốt sang phải để quay lại.");
            box.addView(body);
            if (intro && index==1) {
                ImageButton heart = new ImageButton(host);
                liked = state!=null && state.getBoolean("liked");
                heart.setImageResource(liked ? R.drawable.heart_selected : R.drawable.heart);
                heart.setContentDescription(liked ? "Bỏ thích" : "Thích");
                box.addView(heart);
                heart.setOnClickListener(v -> {
                    liked = !liked;
                    heart.setImageResource(liked ? R.drawable.like : R.drawable.unlike);
                    ((AnimatedVectorDrawable)heart.getDrawable()).start();
                    heart.setContentDescription(liked ? "Bỏ thích" : "Thích");
                });
            }
            if (intro && index==2) host.button(box,"Bắt đầu",v -> host.complete());
            return box;
        }
        @Override public void onResume() {
            super.onResume();
            LinearLayout box = (LinearLayout)requireView();
            for(int i=0;i<box.getChildCount();i++) {
                View child = box.getChildAt(i);
                child.animate().cancel();
                child.setAlpha(0);
                child.setTranslationY(24*getResources().getDisplayMetrics().density);
                child.animate().alpha(1).translationY(0).setStartDelay(i*100L).setDuration(300).start();
            }
        }
        @Override public void onSaveInstanceState(Bundle out) {
            super.onSaveInstanceState(out);
            out.putBoolean("liked",liked);
        }
    }
}