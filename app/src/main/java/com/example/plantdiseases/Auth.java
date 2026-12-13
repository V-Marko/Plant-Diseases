package com.example.plantdiseases;

import android.content.Context;
import android.content.SharedPreferences;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;

public class Auth {

    private static final String USERS = "users";
    private static final String SESSION = "session";

    // true, если аккаунт создан
    public static boolean register(Context c, String name, String email, String password) {
        SharedPreferences sp = c.getSharedPreferences(USERS, Context.MODE_PRIVATE);
        String key = email.toLowerCase().trim();
        if (sp.contains(key)) return false;
        sp.edit().putString(key, name + "|" + hash(password)).apply();
        setSession(c, key);
        return true;
    }

    // true, если почта и пароль верны
    public static boolean login(Context c, String email, String password) {
        SharedPreferences sp = c.getSharedPreferences(USERS, Context.MODE_PRIVATE);
        String key = email.toLowerCase().trim();
        String saved = sp.getString(key, null);
        if (saved == null) return false;
        String savedHash = saved.substring(saved.lastIndexOf('|') + 1);
        if (!savedHash.equals(hash(password))) return false;
        setSession(c, key);
        return true;
    }

    public static boolean isLoggedIn(Context c) {
        return c.getSharedPreferences(SESSION, Context.MODE_PRIVATE).getString("email", null) != null;
    }

    public static String getName(Context c) {
        String email = c.getSharedPreferences(SESSION, Context.MODE_PRIVATE).getString("email", null);
        if (email == null) return "";
        String saved = c.getSharedPreferences(USERS, Context.MODE_PRIVATE).getString(email, "");
        int i = saved.lastIndexOf('|');
        return i > 0 ? saved.substring(0, i) : "";
    }

    public static void logout(Context c) {
        c.getSharedPreferences(SESSION, Context.MODE_PRIVATE).edit().clear().apply();
    }

    private static void setSession(Context c, String email) {
        c.getSharedPreferences(SESSION, Context.MODE_PRIVATE).edit().putString("email", email).apply();
    }

    private static String hash(String s) {
        try {
            byte[] d = MessageDigest.getInstance("SHA-256").digest(s.getBytes(StandardCharsets.UTF_8));
            StringBuilder sb = new StringBuilder();
            for (byte b : d) sb.append(String.format("%02x", b));
            return sb.toString();
        } catch (Exception e) {
            return s;
        }
    }
}