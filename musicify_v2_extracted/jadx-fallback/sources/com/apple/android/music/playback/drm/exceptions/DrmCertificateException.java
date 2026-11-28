package com.apple.android.music.playback.drm.exceptions;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\t\u0018\u00002\u00020\u0001B'\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/apple/android/music/playback/drm/exceptions/DrmCertificateException;", "Ljava/io/IOException;", "errorCode", "", "description", "", "errorCause", "", "<init>", "(ILjava/lang/String;Ljava/lang/Throwable;)V", "getErrorCode", "()I", "getDescription", "()Ljava/lang/String;", "getErrorCause", "()Ljava/lang/Throwable;", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DrmCertificateException extends java.io.IOException {
    private final java.lang.String description;
    private final java.lang.Throwable errorCause;
    private final int errorCode;

    public DrmCertificateException() {
            r6 = this;
            r4 = 7
            r5 = 0
            r1 = 0
            r2 = 0
            r3 = 0
            r0 = r6
            r0.<init>(r1, r2, r3, r4, r5)
            return
    }

    public DrmCertificateException(int r2, java.lang.String r3, java.lang.Throwable r4) {
            r1 = this;
            java.lang.String r0 = "description"
            kotlin.jvm.internal.l.g(r3, r0)
            r1.<init>(r3, r4)
            r1.errorCode = r2
            r1.description = r3
            r1.errorCause = r4
            return
    }

    public /* synthetic */ DrmCertificateException(int r1, java.lang.String r2, java.lang.Throwable r3, int r4, kotlin.jvm.internal.C5263g r5) {
            r0 = this;
            r5 = r4 & 1
            if (r5 == 0) goto L5
            r1 = 0
        L5:
            r5 = r4 & 2
            if (r5 == 0) goto Lb
            java.lang.String r2 = ""
        Lb:
            r4 = r4 & 4
            if (r4 == 0) goto L10
            r3 = 0
        L10:
            r0.<init>(r1, r2, r3)
            return
    }

    public final java.lang.String getDescription() {
            r0 = this;
            java.lang.String r0 = r0.description
            return r0
    }

    public final java.lang.Throwable getErrorCause() {
            r0 = this;
            java.lang.Throwable r0 = r0.errorCause
            return r0
    }

    public final int getErrorCode() {
            r0 = this;
            int r0 = r0.errorCode
            return r0
    }
}
