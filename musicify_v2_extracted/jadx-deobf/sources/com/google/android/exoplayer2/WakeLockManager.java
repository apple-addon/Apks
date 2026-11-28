package com.google.android.exoplayer2;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.PowerManager;
import com.google.android.exoplayer2.util.Log;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
final class WakeLockManager {
    private static final String TAG = "WakeLockManager";
    private static final String WAKE_LOCK_TAG = "ExoPlayer:WakeLockManager";
    private boolean enabled;
    private final PowerManager powerManager;
    private boolean stayAwake;
    private PowerManager.WakeLock wakeLock;

    public WakeLockManager(Context context) {
        this.powerManager = (PowerManager) context.getSystemService("power");
    }

    @SuppressLint({"WakelockTimeout"})
    private void updateWakeLock() {
        PowerManager.WakeLock wakeLock = this.wakeLock;
        if (wakeLock != null) {
            if (!this.enabled) {
                if (wakeLock.isHeld()) {
                    this.wakeLock.release();
                }
            } else if (this.stayAwake && !wakeLock.isHeld()) {
                this.wakeLock.acquire();
            } else {
                if (this.stayAwake || !this.wakeLock.isHeld()) {
                    return;
                }
                this.wakeLock.release();
            }
        }
    }

    public void setEnabled(boolean z10) {
        if (z10 && this.wakeLock == null) {
            PowerManager powerManager = this.powerManager;
            if (powerManager == null) {
                Log.m20256w(TAG, "PowerManager was null, therefore the WakeLock was not created.");
                return;
            }
            this.wakeLock = powerManager.newWakeLock(1, WAKE_LOCK_TAG);
        }
        this.enabled = z10;
        updateWakeLock();
    }

    public void setStayAwake(boolean z10) {
        this.stayAwake = z10;
        updateWakeLock();
    }
}
