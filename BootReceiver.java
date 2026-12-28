package com.nivora.smartroutine;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

public class BootReceiver extends BroadcastReceiver {
    @Override public void onReceive(Context c, Intent i) {
        Prefs.start(c);
        Scheduler.scheduleToday(c);
    }
}
