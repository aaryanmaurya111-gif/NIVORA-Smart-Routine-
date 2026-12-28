package com.nivora.smartroutine;

import android.content.Context;
import android.content.SharedPreferences;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class Prefs {
    static SharedPreferences p(Context c) { return c.getSharedPreferences("nivora", Context.MODE_PRIVATE); }
    static long start(Context c) {
        long v = p(c).getLong("start", 0);
        if (v == 0) { v = System.currentTimeMillis(); p(c).edit().putLong("start", v).apply(); }
        return v;
    }
    static int day(Context c) {
        long diff = Math.max(0, System.currentTimeMillis() - start(c));
        return (int)((diff / 86400000L) % 30);
    }
    static String date(Context c) {
        return new SimpleDateFormat("dd MMM yyyy", Locale.getDefault()).format(new Date(start(c)));
    }
}
