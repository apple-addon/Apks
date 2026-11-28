package com.google.android.exoplayer2.util;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public interface Clock {
    public static final com.google.android.exoplayer2.util.Clock DEFAULT = null;

    static {
            com.google.android.exoplayer2.util.SystemClock r0 = new com.google.android.exoplayer2.util.SystemClock
            r0.<init>()
            com.google.android.exoplayer2.util.Clock.DEFAULT = r0
            return
    }

    com.google.android.exoplayer2.util.HandlerWrapper createHandler(android.os.Looper r1, android.os.Handler.Callback r2);

    long elapsedRealtime();

    void sleep(long r1);

    long uptimeMillis();
}
