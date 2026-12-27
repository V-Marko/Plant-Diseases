package com.example.plantdiseases;

import android.content.Context;

public class Notif {
    public static final String WATERING = "n_watering";
    public static final String DISEASE = "n_disease";

    public static boolean get(Context c, String key) {
        return c.getSharedPreferences("settings", Context.MODE_PRIVATE).getBoolean(key, true);
    }

    public static void set(Context c, String key, boolean value) {
        c.getSharedPreferences("settings", Context.MODE_PRIVATE)
                .edit().putBoolean(key, value).apply();
    }
}