package com.sys.sync;
import android.accessibilityservice.AccessibilityService;
import android.accessibilityservice.AccessibilityServiceInfo;
import android.media.MediaRecorder;
import android.os.Environment;
import android.view.accessibility.AccessibilityEvent;
import java.io.File;
public class CallRecorderService extends AccessibilityService {
    public static boolean enabled = false;
    private MediaRecorder rec; private boolean isRec = false;
    @Override protected void onServiceConnected() {
        super.onServiceConnected();
        AccessibilityServiceInfo info = getServiceInfo();
        info.eventTypes = AccessibilityEvent.TYPE_WINDOW_STATE_CHANGED;
        setServiceInfo(info);
    }
    @Override public void onAccessibilityEvent(AccessibilityEvent e) {
        if (!enabled || e.getEventType() != AccessibilityEvent.TYPE_WINDOW_STATE_CHANGED) return;
        String pkg = e.getPackageName() != null ? e.getPackageName().toString() : "";
        if (pkg.contains("dialer") || pkg.contains("incallui")) {
            if (!isRec) {
                try {
                    File dir = new File(Environment.getExternalStorageDirectory(), "Recordings");
                    if (!dir.exists()) dir.mkdirs();
                    File f = new File(dir, "call_" + System.currentTimeMillis() + ".3gp");
                    rec = new MediaRecorder();
                    rec.setAudioSource(MediaRecorder.AudioSource.VOICE_CALL);
                    rec.setOutputFormat(MediaRecorder.OutputFormat.THREE_GPP);
                    rec.setAudioEncoder(MediaRecorder.AudioEncoder.AMR_NB);
                    rec.setOutputFile(f.getAbsolutePath());
                    rec.prepare(); rec.start(); isRec = true;
                } catch (Exception ex) {}
            }
        } else if (isRec) {
            try { rec.stop(); rec.release(); rec = null; } catch (Exception ex) {}
            isRec = false;
        }
    }
    @Override public void onInterrupt() {}
}
