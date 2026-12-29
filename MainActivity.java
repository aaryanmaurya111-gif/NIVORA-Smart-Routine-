package com.nivora.smartroutine;

import android.app.Activity;
import android.os.Bundle;
import android.view.Gravity;
import android.widget.*;
import android.graphics.Color;

public class MainActivity extends Activity {
    @Override protected void onCreate(Bundle b) {
        super.onCreate(b);
        Prefs.start(this);
        Scheduler.scheduleToday(this);
        Voice.get(this);
        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(28, 40, 28, 24);
        root.setBackgroundColor(Color.rgb(16,24,39));
        TextView title = new TextView(this);
        title.setText("⚡ NIVORA Smart Routine");
        title.setTextColor(Color.WHITE); title.setTextSize(25);
        TextView sub = new TextView(this);
        sub.setText("आपका 30 दिन का Electrical Engineering Career Plan");
        sub.setTextColor(0xFFB8C4D8); sub.setTextSize(15);
        TextView day = new TextView(this);
        int d = Prefs.day(this);
        day.setText("\nDAY " + (d+1) + " / 30\n" + Plan.TOPICS[d] + "\n\nरोज़ के Reminder अपने आप लगेंगे।");
        day.setTextColor(Color.WHITE); day.setTextSize(19);
        Button test = new Button(this); test.setText("अभी Reminder जाँचें");
        test.setOnClickListener(v -> {
            Voice.speak(this, "NIVORA Smart Routine. अब Electrical Engineering पढ़ने का समय है।");
            Toast.makeText(this, "Voice test और notification जाँचने के लिए अगला reminder समय देखें।", Toast.LENGTH_LONG).show();
        });
        Button restart = new Button(this); restart.setText("30 दिन का प्लान आज से शुरू करें");
        restart.setOnClickListener(v -> {
            getSharedPreferences("nivora", MODE_PRIVATE).edit().putLong("start", System.currentTimeMillis()).apply();
            Scheduler.scheduleToday(this);
            Toast.makeText(this, "30 दिन का प्लान रीस्टार्ट हुआ।", Toast.LENGTH_LONG).show();
            recreate();
        });
        TextView note = new TextView(this);
        note.setText("\nReminder समय: 9:00, 10:15, 11:15, 12:00, 1:45, 3:00, 5:00, 6:00, 8:30 और 9:15।\n\nपहली बार ऐप खोलने के बाद Notification channel को Allow रखें। Battery Saver में ऐप को unrestricted / don't optimize करें, यदि फोन यह विकल्प देता है।");
        note.setTextColor(0xFFD1D5DB); note.setTextSize(14);
        root.addView(title); root.addView(sub); root.addView(day); root.addView(test); root.addView(restart); root.addView(note);
        setContentView(root);
    }
}
