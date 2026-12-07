package vn.edu.uit.lab05;

import android.content.Intent;
import android.os.Bundle;
import android.view.Gravity;
import android.view.animation.*;
import android.widget.*;

public class MainActivity extends Screen {
    private TextView logo;
    private final String[] names = {"Fade In","Fade Out","Blink","Zoom In","Zoom Out","Rotate","Move","Slide Up","Bounce","Combine"};
    private final int[] resources = {R.anim.fade_in,R.anim.fade_out,R.anim.blink,R.anim.zoom_in,R.anim.zoom_out,R.anim.rotate,R.anim.move,R.anim.slide_up,R.anim.bounce,R.anim.combine};

    @Override protected void onCreate(Bundle state) {
        super.onCreate(state);
        if (state == null && !getPreferences(0).getBoolean("introduced", false)) {
            startActivity(new Intent(this, PagesActivity.class).putExtra("intro", true));
        }
        title("Lab 05 · Animation");
        FrameLayout stage = new FrameLayout(this);
        root.addView(stage, -1, dp(132));
        logo = new TextView(this);
        logo.setGravity(Gravity.CENTER);
        logo.setText("UIT");
        logo.setTextColor(-1);
        logo.setTextSize(23);
        logo.setBackgroundColor(0xff185e9b);
        logo.setContentDescription("UIT · Mở màn hình chi tiết");
        stage.addView(logo, new FrameLayout.LayoutParams(dp(58), dp(42), Gravity.START | Gravity.CENTER_VERTICAL));
        logo.setOnClickListener(v -> {
            startActivity(new Intent(this, DetailActivity.class));
            overridePendingTransition(R.anim.enter_right, R.anim.exit_left);
        });
        ScrollView scroll = new ScrollView(this);
        root.addView(scroll);
        LinearLayout menu = new LinearLayout(this);
        menu.setOrientation(LinearLayout.VERTICAL);
        scroll.addView(menu);
        button(menu,"Bài 4 · Vuốt hai trang",v -> startActivity(new Intent(this, PagesActivity.class)));
        button(menu,"Bài 5 · Danh sách",v -> startActivity(new Intent(this, ListActivity.class)));
        button(menu,"Bài 6 · Xem giới thiệu",v -> startActivity(new Intent(this, PagesActivity.class).putExtra("intro",true)));
        for (int i=0; i<names.length; i++) {
            final int effect = i;
            LinearLayout row = new LinearLayout(this);
            menu.addView(row);
            TextView name = new TextView(this);
            name.setText(names[i]);
            row.addView(name,new LinearLayout.LayoutParams(0,-2,1));
            button(row,"XML",v -> play(AnimationUtils.loadAnimation(this,resources[effect])));
            button(row,"Code",v -> play(buildEffect(effect)));
        }
    }
    private void play(Animation a) {
        logo.clearAnimation();
        a.setAnimationListener(new Animation.AnimationListener() {
            public void onAnimationStart(Animation a) {}
            public void onAnimationRepeat(Animation a) {}
            public void onAnimationEnd(Animation a) {
                Toast.makeText(MainActivity.this,"Animation Stopped",Toast.LENGTH_SHORT).show();
            }
        });
        logo.startAnimation(a);
    }
    private Animation zoom(float factor) {
        return new ScaleAnimation(1,factor,1,factor,Animation.RELATIVE_TO_SELF,.5f,Animation.RELATIVE_TO_SELF,.5f);
    }
    private Animation spin() {
        Animation a = new RotateAnimation(0,360,Animation.RELATIVE_TO_SELF,.5f,Animation.RELATIVE_TO_SELF,.5f);
        a.setRepeatCount(2);
        return a;
    }
    private Animation buildEffect(int i) {
        Animation a;
        int duration = 1000;
        switch (i) {
            case 0: a = new AlphaAnimation(0,1); break;
            case 1: a = new AlphaAnimation(1,0); break;
            case 2: a = new AlphaAnimation(0,1); duration=300;
                a.setRepeatCount(3); a.setRepeatMode(Animation.REVERSE); break;
            case 3: a = zoom(3); break;
            case 4: a = zoom(.5f); break;
            case 5: a = spin(); duration=600; break;
            case 6: a = new TranslateAnimation(Animation.RELATIVE_TO_PARENT,0,Animation.RELATIVE_TO_PARENT,.75f,0,0,0,0); duration=800; break;
            case 7: a = new ScaleAnimation(1,1,1,0); duration=500; break;
            case 8: a = new ScaleAnimation(1,1,0,1); duration=500; a.setInterpolator(new BounceInterpolator()); break;
            default:
                AnimationSet set = new AnimationSet(true);
                set.setInterpolator(new LinearInterpolator());
                Animation scale = zoom(3); scale.setDuration(4000); set.addAnimation(scale);
                Animation rotation = spin(); rotation.setDuration(500); set.addAnimation(rotation);
                set.setFillAfter(true);
                return set;
        }
        a.setDuration(duration);
        a.setFillAfter(i!=2 && i!=5);
        return a;
    }
}