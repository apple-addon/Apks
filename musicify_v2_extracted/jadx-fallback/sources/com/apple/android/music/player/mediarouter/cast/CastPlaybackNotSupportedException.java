package com.apple.android.music.player.mediarouter.cast;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class CastPlaybackNotSupportedException extends java.lang.Exception {
    public static final int REASON_CONTENT_NOT_SUPPORTED = 3;
    public static final int REASON_RADIO_NOT_SUPPORTED = 2;
    public static final int REASON_VIDEO_NOT_SUPPORTED = 1;
    private int reason;

    public CastPlaybackNotSupportedException(int r1) {
            r0 = this;
            r0.<init>()
            r0.reason = r1
            return
    }

    public int getReason() {
            r0 = this;
            int r0 = r0.reason
            return r0
    }
}
