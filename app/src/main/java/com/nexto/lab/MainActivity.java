package com.nexto.lab;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.view.Gravity;
import android.widget.*;

public class MainActivity extends Activity {
    LinearLayout page;
    int bg = Color.rgb(15,18,23), panel = Color.rgb(27,32,40), green = Color.rgb(57,217,138);
    public void onCreate(Bundle b) { super.onCreate(b); showHome(); }
    TextView label(String s, int size) {
        TextView t = new TextView(this); t.setText(s); t.setTextColor(Color.WHITE);
        t.setTextSize(size); t.setPadding(4,10,4,10); return t;
    }
    void showHome() {
        ScrollView scroll = new ScrollView(this);
        page = new LinearLayout(this); page.setOrientation(1); page.setPadding(20,24,20,20); page.setBackgroundColor(bg);
        scroll.addView(page); setContentView(scroll);
        TextView title = label("N E X T O", 28); title.setGravity(Gravity.CENTER); title.setTextColor(green); page.addView(title);
        TextView sub = label("ANDROID LAB  •  OFFLINE DEMO", 12); sub.setGravity(Gravity.CENTER); page.addView(sub);
        addSection("VISUAL");
        addSwitch("ESP / WH — demo overlay", true);
        addSwitch("Box ESP — test dummy", true);
        addSwitch("Skeleton ESP — test dummy", false);
        addSwitch("Snaplines — test dummy", false);
        addSection("AIM LAB");
        addSwitch("Aim Assist Demo", false);
        addSection("CUSTOMIZATION");
        addSwitch("Skin Changer Demo", false);
        addSection("LAB TOOLS");
        addSwitch("Wallbang Lab — visual simulation", false);
        addSwitch("Anti-Cheat Monitor", true);
        Button log = new Button(this); log.setText("VIEW EVENT LOG"); page.addView(log);
        TextView events = label("Lab started\nOffline test environment ready", 13); events.setVisibility(android.view.View.GONE); page.addView(events);
        log.setOnClickListener(v -> events.setVisibility(events.getVisibility()==android.view.View.VISIBLE?android.view.View.GONE:android.view.View.VISIBLE));
        Button reset = new Button(this); reset.setText("RESET LAB"); page.addView(reset);
        reset.setOnClickListener(v -> showHome());
        TextView note = label("Standalone training sandbox. Does not connect to or modify Standoff 2 or other games.", 12);
        note.setTextColor(Color.LTGRAY); page.addView(note);
    }
    void addSection(String s) {
        TextView t=label(s,14); t.setTextColor(green); t.setBackgroundColor(panel); t.setPadding(12,12,12,12); page.addView(t);
    }
    void addSwitch(String s, boolean on) {
        Switch sw = new Switch(this); sw.setText(s); sw.setTextColor(Color.WHITE); sw.setTextSize(14);
        sw.setPadding(8,10,8,10); sw.setChecked(on); page.addView(sw);
    }
}
