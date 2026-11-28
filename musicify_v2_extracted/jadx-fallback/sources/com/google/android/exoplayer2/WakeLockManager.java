package com.google.android.exoplayer2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
final class WakeLockManager {
    private static final java.lang.String TAG = "WakeLockManager";
    private static final java.lang.String WAKE_LOCK_TAG = "ExoPlayer:WakeLockManager";
    private boolean enabled;
    private final android.os.PowerManager powerManager;
    private boolean stayAwake;
    private android.os.PowerManager.WakeLock wakeLock;

    public WakeLockManager(android.content.Context r2) {
            r1 = this;
            r1.<init>()
            java.lang.String r0 = "power"
            java.lang.Object r2 = r2.getSystemService(r0)
            android.os.PowerManager r2 = (android.os.PowerManager) r2
            r1.powerManager = r2
            return
    }

    @android.annotation.SuppressLint({"WakelockTimeout"})
    private void updateWakeLock() {
            r2 = this;
            android.os.PowerManager$WakeLock r0 = r2.wakeLock
            if (r0 == 0) goto L35
            boolean r1 = r2.enabled
            if (r1 == 0) goto L2a
            boolean r1 = r2.stayAwake
            if (r1 == 0) goto L18
            boolean r0 = r0.isHeld()
            if (r0 != 0) goto L18
            android.os.PowerManager$WakeLock r2 = r2.wakeLock
            r2.acquire()
            return
        L18:
            boolean r0 = r2.stayAwake
            if (r0 != 0) goto L35
            android.os.PowerManager$WakeLock r0 = r2.wakeLock
            boolean r0 = r0.isHeld()
            if (r0 == 0) goto L35
            android.os.PowerManager$WakeLock r2 = r2.wakeLock
            r2.release()
            return
        L2a:
            boolean r0 = r0.isHeld()
            if (r0 == 0) goto L35
            android.os.PowerManager$WakeLock r2 = r2.wakeLock
            r2.release()
        L35:
            return
    }

    public void setEnabled(boolean r4) {
            r3 = this;
            if (r4 == 0) goto L1b
            android.os.PowerManager$WakeLock r0 = r3.wakeLock
            if (r0 != 0) goto L1b
            android.os.PowerManager r0 = r3.powerManager
            if (r0 != 0) goto L12
            java.lang.String r3 = "WakeLockManager"
            java.lang.String r4 = "PowerManager was null, therefore the WakeLock was not created."
            com.google.android.exoplayer2.util.Log.w(r3, r4)
            return
        L12:
            r1 = 1
            java.lang.String r2 = "ExoPlayer:WakeLockManager"
            android.os.PowerManager$WakeLock r0 = r0.newWakeLock(r1, r2)
            r3.wakeLock = r0
        L1b:
            r3.enabled = r4
            r3.updateWakeLock()
            return
    }

    public void setStayAwake(boolean r1) {
            r0 = this;
            r0.stayAwake = r1
            r0.updateWakeLock()
            return
    }
}
