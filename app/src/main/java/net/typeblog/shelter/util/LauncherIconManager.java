package net.typeblog.shelter.util;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;

/**
 * Switches which launcher entry (name and icon) the app shows on the home screen.
 * Each style is an activity-alias in the manifest; exactly one is enabled at a time.
 */
public final class LauncherIconManager {
    public static final String STYLE_DEFAULT = "default";
    public static final String STYLE_CALCULATOR = "calculator";
    public static final String STYLE_NOTES = "notes";

    private static final String[] STYLES = {STYLE_DEFAULT, STYLE_CALCULATOR, STYLE_NOTES};
    private static final String[] ALIASES = {
            "net.typeblog.shelter.ui.LauncherDefault",
            "net.typeblog.shelter.ui.LauncherCalculator",
            "net.typeblog.shelter.ui.LauncherNotes"
    };

    private LauncherIconManager() {
    }

    private static ComponentName component(Context context, int index) {
        return new ComponentName(context.getPackageName(), ALIASES[index]);
    }

    /** Returns the style that is currently enabled. */
    public static String getCurrentStyle(Context context) {
        PackageManager pm = context.getPackageManager();
        for (int i = 0; i < ALIASES.length; i++) {
            if (pm.getComponentEnabledSetting(component(context, i))
                    == PackageManager.COMPONENT_ENABLED_STATE_ENABLED) {
                return STYLES[i];
            }
        }
        // The default alias is enabled by default in the manifest.
        return STYLE_DEFAULT;
    }

    /** Enables the requested style and disables the others. */
    public static void setStyle(Context context, String style) {
        int selected = 0;
        for (int i = 0; i < STYLES.length; i++) {
            if (STYLES[i].equals(style)) {
                selected = i;
            }
        }

        PackageManager pm = context.getPackageManager();
        // Enable the new entry first so the app never has zero launcher entries.
        pm.setComponentEnabledSetting(component(context, selected),
                PackageManager.COMPONENT_ENABLED_STATE_ENABLED, PackageManager.DONT_KILL_APP);
        for (int i = 0; i < ALIASES.length; i++) {
            if (i != selected) {
                pm.setComponentEnabledSetting(component(context, i),
                        PackageManager.COMPONENT_ENABLED_STATE_DISABLED, PackageManager.DONT_KILL_APP);
            }
        }
    }
}
