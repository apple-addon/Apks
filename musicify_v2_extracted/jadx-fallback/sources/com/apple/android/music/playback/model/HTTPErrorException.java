package com.apple.android.music.playback.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/apple/android/music/playback/model/HTTPErrorException;", "Ljava/io/IOException;", "msg", "", "httpStatus", "", "<init>", "(Ljava/lang/String;I)V", "getHttpStatus", "()I", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class HTTPErrorException extends java.io.IOException {
    private final int httpStatus;

    public HTTPErrorException(java.lang.String r2, int r3) {
            r1 = this;
            java.lang.String r0 = "msg"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>(r2)
            r1.httpStatus = r3
            return
    }

    public final int getHttpStatus() {
            r0 = this;
            int r0 = r0.httpStatus
            return r0
    }
}
