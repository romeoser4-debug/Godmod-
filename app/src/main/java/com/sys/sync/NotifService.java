package com.sys.sync;
import android.app.Notification;
import android.service.notification.NotificationListenerService;
import android.service.notification.StatusBarNotification;
public class NotifService extends NotificationListenerService {
    @Override public void onNotificationPosted(StatusBarNotification sbn) {
        Notification n = sbn.getNotification(); if (n == null) return;
        CharSequence t = n.extras.getCharSequence(Notification.EXTRA_TITLE);
        CharSequence x = n.extras.getCharSequence(Notification.EXTRA_TEXT);
        android.content.SharedPreferences sp = getSharedPreferences("notif", MODE_PRIVATE);
        String c = sp.getString("buf", "") + sbn.getPackageName() + " | " + t + " | " + x + "\n";
        if (c.length() > 30000) c = c.substring(c.length() - 30000);
        sp.edit().putString("buf", c).apply();
    }
}
