package com.google.android.exoplayer2.scheduler;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public interface Scheduler {
    boolean cancel();

    boolean schedule(com.google.android.exoplayer2.scheduler.Requirements r1, java.lang.String r2, java.lang.String r3);
}
