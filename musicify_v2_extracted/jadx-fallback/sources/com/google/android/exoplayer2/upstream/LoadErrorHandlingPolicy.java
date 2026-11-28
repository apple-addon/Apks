package com.google.android.exoplayer2.upstream;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public interface LoadErrorHandlingPolicy {
    long getBlacklistDurationMsFor(int r1, long r2, java.io.IOException r4, int r5);

    int getMinimumLoadableRetryCount(int r1);

    long getRetryDelayMsFor(int r1, long r2, java.io.IOException r4, int r5);
}
