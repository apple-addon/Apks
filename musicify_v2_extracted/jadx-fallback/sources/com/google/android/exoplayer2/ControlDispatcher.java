package com.google.android.exoplayer2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public interface ControlDispatcher {
    boolean dispatchSeekTo(com.google.android.exoplayer2.Player r1, int r2, long r3);

    boolean dispatchSetPlayWhenReady(com.google.android.exoplayer2.Player r1, boolean r2);

    boolean dispatchSetRepeatMode(com.google.android.exoplayer2.Player r1, int r2);

    boolean dispatchSetShuffleModeEnabled(com.google.android.exoplayer2.Player r1, boolean r2);

    boolean dispatchStop(com.google.android.exoplayer2.Player r1, boolean r2);
}
