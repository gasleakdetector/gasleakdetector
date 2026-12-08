/*
 * Copyright 2026 Phuc An
 * Licensed under the Apache License, Version 2.0
 *
 * Project : Gas Leak Detector
 * Author  : Phuc An <pan2512811@gmail.com>
 * Email   : pan2512811@gmail.com
 * GitHub  : https://github.com/gasleakdetector/gasleakdetector
 * Modified: 2026-06-19
 */
package com.gasleakdetector.util;

import android.content.Context;
import androidx.appcompat.app.AppCompatDelegate;
import com.gasleakdetector.data.prefs.SharedPrefs;

public class ThemeUtil {

    /* Theme IDs stored in SharedPrefs. */
    public static final int THEME_DEFAULT = 0;
    public static final int THEME_DARK    = 1;
    public static final int THEME_LIGHT   = 2;

    private ThemeUtil() {}

    public static void applyTheme(Context context) {
        applyTheme(new SharedPrefs(context).getTheme());
    }

    public static void applyTheme(int themeId) {
        switch (themeId) {
            case THEME_LIGHT:
                AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO);
                break;
            case THEME_DARK:
                AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_YES);
                break;
            case THEME_DEFAULT:
            default:
                AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_FOLLOW_SYSTEM);
                break;
        }
    }
}
