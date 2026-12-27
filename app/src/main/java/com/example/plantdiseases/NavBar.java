package com.example.plantdiseases;

import android.app.Activity;
import android.content.Intent;
import android.view.Menu;
import android.widget.Toast;

import com.google.android.material.bottomnavigation.BottomNavigationView;

public class NavBar {

    /** Подключает нижнее меню. current — пункт текущего экрана. */
    public static void setup(Activity activity, int current) {
        BottomNavigationView nav = activity.findViewById(R.id.bottomNav);
        Menu menu = nav.getMenu();
        menu.findItem(R.id.nav_home).setTitle(Lang.get(activity, Lang.NAV_HOME));
        menu.findItem(R.id.nav_farms).setTitle(Lang.get(activity, Lang.NAV_FARMS));
        menu.findItem(R.id.nav_diag).setTitle(Lang.get(activity, Lang.NAV_DIAG));
        menu.findItem(R.id.nav_journal).setTitle(Lang.get(activity, Lang.NAV_JOURNAL));
        menu.findItem(R.id.nav_profile).setTitle(Lang.get(activity, Lang.NAV_PROFILE));
        menu.findItem(current).setChecked(true);

        nav.setOnItemSelectedListener(item -> {
            int id = item.getItemId();
            if (id == current) return true;

            if (id == R.id.nav_home) open(activity, MainActivity.class);
            else if (id == R.id.nav_farms) open(activity, FarmsActivity.class);
            else if (id == R.id.nav_profile) open(activity, ProfileActivity.class);
            else Toast.makeText(activity, Lang.get(activity, Lang.SOON), Toast.LENGTH_SHORT).show();
            return false; // подсветку ставит сам открытый экран
        });
    }

    private static void open(Activity from, Class<?> to) {
        Intent i = new Intent(from, to);
        i.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP
                | Intent.FLAG_ACTIVITY_NO_ANIMATION);
        from.startActivity(i);
        // Главная остаётся в стеке, остальные экраны закрываем, чтобы они не копились
        if (!(from instanceof MainActivity)) from.finish();
        from.overridePendingTransition(0, 0);
    }
}
