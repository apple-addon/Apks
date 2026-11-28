package com.apple.android.music.playback.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class ErrorConditionException extends java.io.IOException {
    private int errorCode;
    private boolean ignorableForPlayback;

    public ErrorConditionException(java.lang.String r2, int r3) {
            r1 = this;
            r0 = 0
            r1.<init>(r2, r3, r0)
            return
    }

    public ErrorConditionException(java.lang.String r1, int r2, boolean r3) {
            r0 = this;
            r0.<init>(r1)
            r0.errorCode = r2
            r0.ignorableForPlayback = r3
            return
    }

    public int getErrorCode() {
            r0 = this;
            int r0 = r0.errorCode
            return r0
    }

    public boolean ignorableForPlayback() {
            r0 = this;
            boolean r0 = r0.ignorableForPlayback
            return r0
    }
}
