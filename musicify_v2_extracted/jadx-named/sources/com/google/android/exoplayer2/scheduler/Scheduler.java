package com.google.android.exoplayer2.scheduler;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public interface Scheduler {
    boolean cancel();

    boolean schedule(Requirements requirements, String str, String str2);
}
