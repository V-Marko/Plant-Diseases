package com.example.plantdiseases;

import android.content.Context;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;

public class Auth {

    public static boolean isLoggedIn(Context c) {
        return FirebaseAuth.getInstance().getCurrentUser() != null;
    }

    public static String getName(Context c) {
        FirebaseUser u = FirebaseAuth.getInstance().getCurrentUser();
        if (u == null) return "";
        String n = u.getDisplayName();
        return (n != null && !n.isEmpty()) ? n : u.getEmail();
    }

    public static void logout(Context c) {
        FirebaseAuth.getInstance().signOut();
    }
}