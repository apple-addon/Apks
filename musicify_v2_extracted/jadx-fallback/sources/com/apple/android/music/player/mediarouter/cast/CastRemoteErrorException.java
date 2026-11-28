package com.apple.android.music.player.mediarouter.cast;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class CastRemoteErrorException extends java.lang.Exception {
    private int errorCode;
    private java.lang.String message;

    public CastRemoteErrorException(java.lang.String r1, int r2) {
            r0 = this;
            r0.<init>()
            r0.message = r1
            r0.errorCode = r2
            return
    }

    public int getErrorCode() {
            r0 = this;
            int r0 = r0.errorCode
            return r0
    }

    @Override // java.lang.Throwable
    public java.lang.String getMessage() {
            r0 = this;
            java.lang.String r0 = r0.message
            return r0
    }
}
