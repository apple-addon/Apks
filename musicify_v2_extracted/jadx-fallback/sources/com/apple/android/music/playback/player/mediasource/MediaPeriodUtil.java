package com.apple.android.music.playback.player.mediasource;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class MediaPeriodUtil {
    public MediaPeriodUtil() {
            r0 = this;
            r0.<init>()
            return
    }

    public static long getPeriodUid(com.google.android.exoplayer2.source.MediaSource.MediaPeriodId r2) {
            java.lang.Object r2 = r2.periodUid     // Catch: java.lang.Exception -> L9
            java.lang.Long r2 = (java.lang.Long) r2     // Catch: java.lang.Exception -> L9
            long r0 = r2.longValue()     // Catch: java.lang.Exception -> L9
            return r0
        L9:
            r2 = move-exception
            r2.toString()
            r0 = -1
            return r0
    }
}
