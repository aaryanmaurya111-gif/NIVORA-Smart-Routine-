package com.nivora.smartroutine;

import android.app.Activity;
import android.os.Bundle;
import android.view.*;
import android.widget.*;
import android.content.Intent;

public class AlertActivity extends Activity {
    @Override protected void onCreate(Bundle b) {
        super.onCreate(b);
        getWindow().addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON |
            WindowManager.LayoutParams.FLAG_SHOW_WHEN_LOCKED |
            WindowManager.LayoutParams.FLAG_TURN_SCREEN_ON |
            WindowManager.LayoutParams.FLAG_DISMISS_KEYGUARD);
        int slot = getIntent().getIntExtra("slot", 0);
        String body = getIntent().getStringExtra("body");
        if (body == null) body = Plan.taskFor(slot, Prefs.day(this));
        LinearLayout box = new LinearLayout(this);
        box.setOrientation(LinearLayout.VERTICAL);
        box.setPadding(36, 70, 36, 36);
        box.setGravity(Gravity.CENTER);
        box.setBackgroundColor(0xFF101827);
        TextView brand = new TextView(this);
        brand.setText("⚡ NIVORA SMART ROUTINE");
        brand.setTextColor(0xFF8B9CFF);
        brand.setTextSize(19);
        TextView msg = new TextView(this);
        msg.setText(body);
        msg.setTextColor(0xFFFFFFFF);
        msg.setTextSize(23);
        msg.setGravity(Gravity.CENTER);
        msg.setPadding(0, 40, 0, 40);
        Button done = new Button(this);
        done.setText("समझ गया — Done");
        done.setOnClickListener(v -> finish());
        Button later = new Button(this);
        later.setText("10 मिनट बाद याद दिलाएँ");
        later.setOnClickListener(v -> {
            android.app.AlarmManager am = (android.app.AlarmManager)getSystemService(ALARM_SERVICE);
            Intent in = new Intent(this, AlarmReceiver.class);
            in.putExtra("slot", slot);
            android.app.PendingIntent pi = android.app.PendingIntent.getBroadcast(this, 900+slot, in, android.app.PendingIntent.FLAG_UPDATE_CURRENT);
            am.setExactAndAllowWhileIdle(android.app.AlarmManager.RTC_WAKEUP, System.currentTimeMillis()+600000, pi);
            finish();
        });
        box.addView(brand); box.addView(msg); box.addView(done); box.addView(later);
        setContentView(box);
        Voice.speak(this, body.replace("\n",". "));
    }
}
