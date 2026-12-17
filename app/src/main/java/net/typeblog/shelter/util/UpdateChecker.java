package net.typeblog.shelter.util;

import android.app.Activity;
import android.app.DownloadManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.core.content.ContextCompat;

import net.typeblog.shelter.R;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.File;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

/**
 * Checks GitHub Releases for a newer signed build and installs it in place.
 */
public final class UpdateChecker {
    private static final String LATEST_URL =
            "https://api.github.com/repos/DkWorkProfileApp/work-profile/releases/latest";
    private static final String APK_NAME = "WorkProfile-update.apk";
    private static boolean sCheckedThisSession = false;

    private UpdateChecker() {}

    public static void checkOnLaunch(Activity activity) {
        if (sCheckedThisSession) return;
        sCheckedThisSession = true;
        check(activity, false);
    }

    public static void check(Activity activity, boolean userInitiated) {
        final Handler main = new Handler(Looper.getMainLooper());
        new Thread(() -> {
            try {
                HttpURLConnection conn = (HttpURLConnection) new URL(LATEST_URL).openConnection();
                conn.setConnectTimeout(8000);
                conn.setReadTimeout(8000);
                conn.setRequestProperty("Accept", "application/vnd.github+json");
                conn.setRequestProperty("User-Agent", "WorkProfile-Updater");
                if (conn.getResponseCode() != 200) throw new Exception("HTTP " + conn.getResponseCode());
                StringBuilder sb = new StringBuilder();
                try (BufferedReader r = new BufferedReader(new InputStreamReader(conn.getInputStream()))) {
                    String line;
                    while ((line = r.readLine()) != null) sb.append(line);
                }
                JSONObject release = new JSONObject(sb.toString());
                String latest = release.getString("tag_name").replaceFirst("^v", "");
                String notes = release.optString("body", "");
                String apkUrl = null;
                JSONArray assets = release.getJSONArray("assets");
                for (int i = 0; i < assets.length(); i++) {
                    JSONObject a = assets.getJSONObject(i);
                    if (a.getString("name").endsWith(".apk")) {
                        apkUrl = a.getString("browser_download_url");
                        break;
                    }
                }
                String current = activity.getPackageManager()
                        .getPackageInfo(activity.getPackageName(), 0).versionName;
                final String url = apkUrl;
                if (url != null && isNewer(latest, current)) {
                    main.post(() -> promptUpdate(activity, latest, notes, url));
                } else if (userInitiated) {
                    main.post(() -> Toast.makeText(activity, R.string.update_latest, Toast.LENGTH_SHORT).show());
                }
            } catch (Exception e) {
                if (userInitiated) {
                    main.post(() -> Toast.makeText(activity, R.string.update_check_failed, Toast.LENGTH_SHORT).show());
                }
            }
        }).start();
    }

    static boolean isNewer(String latest, String current) {
        if (current == null) return true;
        String[] a = latest.split("[^0-9]+");
        String[] b = current.split("[^0-9]+");
        int n = Math.max(a.length, b.length);
        for (int i = 0; i < n; i++) {
            int x = i < a.length && !a[i].isEmpty() ? Integer.parseInt(a[i]) : 0;
            int y = i < b.length && !b[i].isEmpty() ? Integer.parseInt(b[i]) : 0;
            if (x != y) return x > y;
        }
        return false;
    }

    private static void promptUpdate(Activity activity, String version, String notes, String url) {
        if (activity.isFinishing() || activity.isDestroyed()) return;
        String msg = activity.getString(R.string.update_available_msg, version);
        if (notes != null && !notes.trim().isEmpty()) msg += "\n\n" + notes.trim();
        new AlertDialog.Builder(activity)
                .setTitle(R.string.update_available_title)
                .setMessage(msg)
                .setPositiveButton(R.string.update_now, (d, w) -> startDownload(activity, url))
                .setNegativeButton(R.string.update_later, null)
                .show();
    }

    private static void startDownload(Activity activity, String url) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O
                && !activity.getPackageManager().canRequestPackageInstalls()) {
            Toast.makeText(activity, R.string.update_allow_install, Toast.LENGTH_LONG).show();
            activity.startActivity(new Intent(Settings.ACTION_MANAGE_UNKNOWN_APP_SOURCES,
                    Uri.parse("package:" + activity.getPackageName())));
            return;
        }
        Context app = activity.getApplicationContext();
        File old = new File(app.getExternalFilesDir(Environment.DIRECTORY_DOWNLOADS), APK_NAME);
        if (old.exists()) old.delete();

        DownloadManager dm = app.getSystemService(DownloadManager.class);
        DownloadManager.Request req = new DownloadManager.Request(Uri.parse(url))
                .setTitle(app.getString(R.string.app_name))
                .setDescription(app.getString(R.string.update_downloading))
                .setMimeType("application/vnd.android.package-archive")
                .setNotificationVisibility(DownloadManager.Request.VISIBILITY_VISIBLE_NOTIFY_COMPLETED)
                .setDestinationInExternalFilesDir(app, Environment.DIRECTORY_DOWNLOADS, APK_NAME);
        final long id = dm.enqueue(req);
        Toast.makeText(activity, R.string.update_downloading, Toast.LENGTH_SHORT).show();

        BroadcastReceiver receiver = new BroadcastReceiver() {
            @Override
            public void onReceive(Context ctx, Intent intent) {
                if (intent.getLongExtra(DownloadManager.EXTRA_DOWNLOAD_ID, -1) != id) return;
                ctx.unregisterReceiver(this);
                Uri apk = dm.getUriForDownloadedFile(id);
                if (apk == null) {
                    Toast.makeText(ctx, R.string.update_check_failed, Toast.LENGTH_SHORT).show();
                    return;
                }
                Intent install = new Intent(Intent.ACTION_VIEW)
                        .setDataAndType(apk, "application/vnd.android.package-archive")
                        .addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION | Intent.FLAG_ACTIVITY_NEW_TASK);
                ctx.startActivity(install);
            }
        };
        ContextCompat.registerReceiver(app, receiver,
                new IntentFilter(DownloadManager.ACTION_DOWNLOAD_COMPLETE),
                ContextCompat.RECEIVER_EXPORTED);
    }
}
