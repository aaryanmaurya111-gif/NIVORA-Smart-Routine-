package com.nivora.smartroutine;

import android.app.*;
import android.content.*;
import android.media.AudioManager;
import android.os.Build;
import android.os.Vibrator;

public class AlarmReceiver extends BroadcastReceiver {
    @Override public void onReceive(Context c, Intent intent) {
        int slot = intent.getIntExtra("slot", 0);
        int day = Prefs.day(c);
        String title = "NIVORA Smart Routine";
        String body = Plan.taskFor(slot, day);
        NotificationManager nm = (NotificationManager)c.getSystemService(Context.NOTIFICATION_SERVICE);
        if (Build.VERSION.SDK_INT >= 26) {
            NotificationChannel ch = new NotificationChannel("nivora_tasks", "Routine reminders", NotificationManager.IMPORTANCE_HIGH);
            ch.setDescription("Study and Electrical Engineering reminders");
            ch.enableVibration(true);
            nm.createNotificationChannel(ch);
        }
        Intent full = new Intent(c, AlertActivity.class);
        full.putExtra("slot", slot);
        full.putExtra("body", body);
        full.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TOP);
        PendingIntent fullPi = PendingIntent.getActivity(c, 200 + slot, full, PendingIntent.FLAG_UPDATE_CURRENT);
        Notification.Builder b = Build.VERSION.SDK_INT >= 26
            ? new Notification.Builder(c, "nivora_tasks") : new Notification.Builder(c);
        Notification n = b.setSmallIcon(android.R.drawable.ic_dialog_info)
            .setContentTitle(title).setContentText(body.replace("\n"," — "))
            .setStyle(new Notification.BigTextStyle().bigText(body))
            .setCategory(Notification.CATEGORY_ALARM).setPriority(Notification.PRIORITY_MAX)
            .setAutoCancel(true).setFullScreenIntent(fullPi, true).setContentIntent(fullPi).build();
        nm.notify(500 + slot, n);
        try {
            android.speech.tts.TextToSpeech tts = Voice.get(c);
            Voice.speak(c, body.replace("\n", ". "));
        } catch (Exception ignored) {}
        try {
            Vibrator v = (Vibrator)c.getSystemService(Context.VIBRATOR_SERVICE);
            if (v != null) v.vibrate(700);
        } catch (Exception ignored) {}
        Scheduler.scheduleNext(c);
    }
}
