package com.google.android.exoplayer2.drm;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class DecryptionException extends java.lang.Exception {
    public final int errorCode;

    public DecryptionException(int r1, java.lang.String r2) {
            r0 = this;
            r0.<init>(r2)
            r0.errorCode = r1
            return
    }
}
