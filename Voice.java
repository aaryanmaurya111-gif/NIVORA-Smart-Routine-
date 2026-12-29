package com.nivora.smartroutine;

import android.content.Context;
import android.speech.tts.TextToSpeech;
import java.util.Locale;

public class Voice {
    private static TextToSpeech tts;
    private static boolean ready = false;
    private static String pending = null;

    public static synchronized TextToSpeech get(Context c) {
        if (tts == null) {
            tts = new TextToSpeech(c.getApplicationContext(), status -> {
                if (status == TextToSpeech.SUCCESS) {
                    int r = tts.setLanguage(new Locale("hi", "IN"));
                    if (r == TextToSpeech.LANG_MISSING_DATA || r == TextToSpeech.LANG_NOT_SUPPORTED)
                        tts.setLanguage(Locale.getDefault());
                    ready = true;
                    if (pending != null) {
                        String msg = pending;
                        pending = null;
                        tts.speak(msg, TextToSpeech.QUEUE_FLUSH, null, "nivora_voice");
                    }
                }
            });
        }
        return tts;
    }

    public static synchronized void speak(Context c, String s) {
        get(c);
        if (ready) {
            tts.speak(s, TextToSpeech.QUEUE_FLUSH, null, "nivora_voice");
        } else {
            pending = s;
        }
    }
}
