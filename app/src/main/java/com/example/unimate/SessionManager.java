package com.example.unimate;

import android.content.Context;
import android.content.SharedPreferences;

/** Keeps the local demonstration login session in one place. */
public final class SessionManager {
    private static final String PREFS = "UniMateUser";

    private SessionManager() { }

    private static SharedPreferences prefs(Context context) {
        return context.getSharedPreferences(PREFS, Context.MODE_PRIVATE);
    }

    public static boolean isLoggedIn(Context context) {
        return prefs(context).getBoolean("isLoggedIn", false);
    }

    public static void setLoggedIn(Context context, boolean loggedIn) {
        prefs(context).edit().putBoolean("isLoggedIn", loggedIn).apply();
    }

    public static void logout(Context context) {
        setLoggedIn(context, false);
    }
}
