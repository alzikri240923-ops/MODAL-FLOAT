package com.modal.floatapp;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.Gravity;
import android.view.MotionEvent;
import android.view.View;
import android.widget.*;

public class MainActivity extends Activity {

    private FrameLayout root, floatingPanel;
    private TextView status, panelTitle;
    private boolean panelVisible = true;
    private int panelAlpha = 95;

    private final int BG = Color.rgb(11, 18, 32);
    private final int PANEL = Color.rgb(20, 31, 50);
    private final int BLUE = Color.rgb(59, 130, 246);
    private final int WHITE = Color.rgb(240, 245, 255);
    private final int MUTED = Color.rgb(148, 163, 184);

    @Override
    protected void onCreate(Bundle state) {
        super.onCreate(state);
        getWindow().setStatusBarColor(BG);
        getWindow().setNavigationBarColor(BG);
        buildUI();
    }

    private GradientDrawable shape(int color, int radius) {
        GradientDrawable d = new GradientDrawable();
        d.setColor(color);
        d.setCornerRadius(dp(radius));
        return d;
    }

    private int dp(float value) {
        return (int) (value * getResources().getDisplayMetrics().density + 0.5f);
    }

    private TextView text(String value, int size, int color, boolean bold) {
        TextView t = new TextView(this);
        t.setText(value);
        t.setTextSize(size);
        t.setTextColor(color);
        t.setGravity(Gravity.CENTER_VERTICAL);
        if (bold) t.setTypeface(Typeface.DEFAULT, Typeface.BOLD);
        return t;
    }

    private LinearLayout column() {
        LinearLayout l = new LinearLayout(this);
        l.setOrientation(LinearLayout.VERTICAL);
        return l;
    }

    private LinearLayout.LayoutParams lp(int w, int h) {
        return new LinearLayout.LayoutParams(
            w < 0 ? w : dp(w), h < 0 ? h : dp(h)
        );
    }

    private TextView button(String label) {
        TextView b = text(label, 13, WHITE, true);
        b.setGravity(Gravity.CENTER);
        b.setPadding(dp(12), dp(10), dp(12), dp(10));
        b.setBackground(shape(BLUE, 12));
        return b;
    }

    private void buildUI() {
        root = new FrameLayout(this);
        root.setBackgroundColor(BG);

        LinearLayout page = column();
        page.setPadding(dp(22), dp(20), dp(22), dp(20));

        TextView brand = text("MODAL FLOAT", 25, WHITE, true);
        page.addView(brand, lp(-1, 42));

        TextView subtitle = text("ANDROID FLOATING CONTROL PANEL", 10, MUTED, true);
        page.addView(subtitle, lp(-1, 25));

        View line = new View(this);
        line.setBackgroundColor(Color.rgb(38, 55, 78));
        LinearLayout.LayoutParams lineLp = lp(-1, 1);
        lineLp.topMargin = dp(16);
        lineLp.bottomMargin = dp(20);
        page.addView(line, lineLp);

        TextView heading = text("CONTROL CENTER", 17, WHITE, true);
        page.addView(heading, lp(-1, 35));

        TextView description = text(
            "Kelola panel kontrol MODAL FLOAT.",
            13, MUTED, false
        );
        page.addView(description, lp(-1, 30));

        LinearLayout card = column();
        card.setPadding(dp(16), dp(15), dp(16), dp(15));
        card.setBackground(shape(PANEL, 18));

        TextView cardTitle = text("Floating panel", 16, WHITE, true);
        card.addView(cardTitle, lp(-1, 32));

        status = text("STATUS: ACTIVE", 12,
            Color.rgb(74, 222, 128), true);
        card.addView(status, lp(-1, 30));

        TextView toggle = button("HIDE / SHOW PANEL");
        LinearLayout.LayoutParams toggleLp = lp(-1, 46);
        toggleLp.topMargin = dp(12);
        card.addView(toggle, toggleLp);

        toggle.setOnClickListener(v -> {
            panelVisible = !panelVisible;
            floatingPanel.setVisibility(
                panelVisible ? View.VISIBLE : View.GONE
            );
            status.setText(panelVisible
                ? "STATUS: ACTIVE" : "STATUS: HIDDEN");
            status.setTextColor(panelVisible
                ? Color.rgb(74, 222, 128) : MUTED);
        });

        LinearLayout.LayoutParams cardLp = lp(-1, -2);
        cardLp.topMargin = dp(20);
        page.addView(card, cardLp);

        TextView alphaTitle = text("PANEL TRANSPARENCY", 13, WHITE, true);
        LinearLayout.LayoutParams alphaLp = lp(-1, 35);
        alphaLp.topMargin = dp(22);
        page.addView(alphaTitle, alphaLp);

        SeekBar seek = new SeekBar(this);
        seek.setMax(100);
        seek.setProgress(panelAlpha);
        page.addView(seek, lp(-1, 45));
        seek.setProgressTintList(
            android.content.res.ColorStateList.valueOf(BLUE)
        );
        seek.setThumbTintList(
            android.content.res.ColorStateList.valueOf(WHITE)
        );
        seek.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            public void onProgressChanged(SeekBar s, int p, boolean user) {
                panelAlpha = p;
                floatingPanel.setAlpha(0.35f + (p / 100f) * 0.65f);
            }
            public void onStartTrackingTouch(SeekBar s) {}
            public void onStopTrackingTouch(SeekBar s) {}
        });

        TextView note = text(
            "MODAL FLOAT • Standalone Android utility",
            11, MUTED, false
        );
        LinearLayout.LayoutParams noteLp = lp(-1, 45);
        noteLp.topMargin = dp(28);
        page.addView(note, noteLp);

        root.addView(page, new FrameLayout.LayoutParams(
            -1, -1
        ));

        createFloatingPanel();

        setContentView(root);
    }

    private void createFloatingPanel() {
        floatingPanel = new FrameLayout(this);
        floatingPanel.setBackground(shape(
            Color.rgb(25, 43, 68), 18
        ));
        floatingPanel.setElevation(dp(12));
        floatingPanel.setPadding(dp(14), dp(10), dp(14), dp(12));

        LinearLayout content = column();

        LinearLayout header = new LinearLayout(this);
        header.setGravity(Gravity.CENTER_VERTICAL);

        panelTitle = text("MF  •  QUICK PANEL", 12, WHITE, true);
        header.addView(panelTitle,
            new LinearLayout.LayoutParams(0, dp(34), 1));

        TextView close = text("×", 24, WHITE, true);
        close.setGravity(Gravity.CENTER);
        header.addView(close, lp(35, 34));
        close.setOnClickListener(v -> {
            panelVisible = false;
            floatingPanel.setVisibility(View.GONE);
            status.setText("STATUS: HIDDEN");
            status.setTextColor(MUTED);
        });

        content.addView(header, lp(-1, 36));

        View divider = new View(this);
        divider.setBackgroundColor(Color.rgb(59, 82, 112));
        content.addView(divider, lp(-1, 1));

        TextView info = text("Your floating workspace is ready.",
            11, MUTED, false);
        content.addView(info, lp(-1, 36));

        TextView action = button("CONTROL ACTIVE");
        content.addView(action, lp(-1, 38));

        action.setOnClickListener(v -> {
            boolean active = action.getText().toString().equals("CONTROL ACTIVE");
            action.setText(active ? "CONTROL PAUSED" : "CONTROL ACTIVE");
            action.setBackground(shape(
                active ? Color.rgb(71, 85, 105) : BLUE, 12
            ));
        });

        floatingPanel.addView(content);

        FrameLayout.LayoutParams params = new FrameLayout.LayoutParams(
            dp(250), dp(145), Gravity.TOP | Gravity.END
        );
        params.setMargins(0, dp(115), dp(16), 0);
        root.addView(floatingPanel, params);

        floatingPanel.setOnTouchListener(new View.OnTouchListener() {
            float startX, startY, viewX, viewY;

            public boolean onTouch(View v, MotionEvent event) {
                switch (event.getAction()) {
                    case MotionEvent.ACTION_DOWN:
                        startX = event.getRawX();
                        startY = event.getRawY();
                        viewX = v.getX();
                        viewY = v.getY();
                        return true;

                    case MotionEvent.ACTION_MOVE:
                        float nx = viewX + event.getRawX() - startX;
                        float ny = viewY + event.getRawY() - startY;
                        nx = Math.max(0, Math.min(nx, root.getWidth() - v.getWidth()));
                        ny = Math.max(0, Math.min(ny, root.getHeight() - v.getHeight()));
                        v.setX(nx);
                        v.setY(ny);
                        return true;
                }
                return true;
            }
        });
    }
}
