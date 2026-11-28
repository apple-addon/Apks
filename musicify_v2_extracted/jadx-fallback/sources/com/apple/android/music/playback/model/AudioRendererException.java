package com.apple.android.music.playback.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class AudioRendererException extends java.lang.Exception {
    private final int componentErrorCode;
    private final int errorCode;

    public AudioRendererException(java.lang.String r1, int r2, int r3) {
            r0 = this;
            r0.<init>(r1)
            r0.errorCode = r2
            r0.componentErrorCode = r3
            return
    }

    public int getComponentErrorCode() {
            r0 = this;
            int r0 = r0.componentErrorCode
            return r0
    }

    public int getErrorCode() {
            r0 = this;
            int r0 = r0.errorCode
            return r0
    }
}
