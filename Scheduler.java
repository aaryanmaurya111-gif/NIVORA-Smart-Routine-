package com.nivora.smartroutine;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import java.util.Calendar;

public class Scheduler {
    public static void scheduleNext(Context c) {
        Calendar now = Calendar.getInstance();
        Calendar next = null;
        for (String t : Plan.TIMES) {
            String[] a = t.split(":");
            Calendar x = Calendar.getInstance();
            x.set(Calendar.HOUR_OF_DAY, Integer.parseInt(a[0]));
            x.set(Calendar.MINUTE, Integer.parseInt(a[1]));
            x.set(Calendar.SECOND, 0);
            x.set(Calendar.MILLISECOND, 0);
            if (x.after(now)) { next = x; break; }
        }
        if (next == null) {
            next = Calendar.getInstance();
            next.add(Calendar.DAY_OF_YEAR, 1);
            next.set(Calendar.HOUR_OF_DAY, 9);
            next.set(Calendar.MINUTE, 0);
            next.set(Calendar.SECOND, 0);
            next.set(Calendar.MILLISECOND, 0);
        }
        int slot = 0;
        String hhmm = String.format(java.util.Locale.US, "%02d:%02d", next.get(Calendar.HOUR_OF_DAY), next.get(Calendar.MINUTE));
        for (int i=0;i<Plan.TIMES.length;i++) if (Plan.TIMES[i].equals(hhmm)) slot=i;
        Intent in = new Intent(c, AlarmReceiver.class);
        in.putExtra("slot", slot);
        PendingIntent pi = PendingIntent.getBroadcast(c, 101, in, PendingIntent.FLAG_UPDATE_CURRENT);
        AlarmManager am = (AlarmManager)c.getSystemService(Context.ALARM_SERVICE);
        if (am != null) am.setExactAndAllowWhileIdle(AlarmManager.RTC_WAKEUP, next.getTimeInMillis(), pi);
    }
    public static void scheduleToday(Context c) { scheduleNext(c); }
}
