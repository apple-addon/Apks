package com.apple.android.music.playback.drm.exceptions;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u001d\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/apple/android/music/playback/drm/exceptions/DrmProvisioningParameterException;", "Ljava/io/IOException;", "description", "", "throwable", "", "<init>", "(Ljava/lang/String;Ljava/lang/Throwable;)V", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DrmProvisioningParameterException extends java.io.IOException {
    public DrmProvisioningParameterException() {
            r2 = this;
            r0 = 0
            r1 = 3
            r2.<init>(r0, r0, r1, r0)
            return
    }

    public DrmProvisioningParameterException(java.lang.String r2, java.lang.Throwable r3) {
            r1 = this;
            java.lang.String r0 = "description"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>(r2, r3)
            return
    }

    public /* synthetic */ DrmProvisioningParameterException(java.lang.String r1, java.lang.Throwable r2, int r3, kotlin.jvm.internal.C5263g r4) {
            r0 = this;
            r4 = r3 & 1
            if (r4 == 0) goto L6
            java.lang.String r1 = ""
        L6:
            r3 = r3 & 2
            if (r3 == 0) goto Lb
            r2 = 0
        Lb:
            r0.<init>(r1, r2)
            return
    }
}
