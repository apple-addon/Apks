package com.google.android.exoplayer2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class DefaultControlDispatcher implements com.google.android.exoplayer2.ControlDispatcher {
    public DefaultControlDispatcher() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // com.google.android.exoplayer2.ControlDispatcher
    public boolean dispatchSeekTo(com.google.android.exoplayer2.Player r1, int r2, long r3) {
            r0 = this;
            r1.seekTo(r2, r3)
            r0 = 1
            return r0
    }

    @Override // com.google.android.exoplayer2.ControlDispatcher
    public boolean dispatchSetPlayWhenReady(com.google.android.exoplayer2.Player r1, boolean r2) {
            r0 = this;
            r1.setPlayWhenReady(r2)
            r0 = 1
            return r0
    }

    @Override // com.google.android.exoplayer2.ControlDispatcher
    public boolean dispatchSetRepeatMode(com.google.android.exoplayer2.Player r1, int r2) {
            r0 = this;
            r1.setRepeatMode(r2)
            r0 = 1
            return r0
    }

    @Override // com.google.android.exoplayer2.ControlDispatcher
    public boolean dispatchSetShuffleModeEnabled(com.google.android.exoplayer2.Player r1, boolean r2) {
            r0 = this;
            r1.setShuffleModeEnabled(r2)
            r0 = 1
            return r0
    }

    @Override // com.google.android.exoplayer2.ControlDispatcher
    public boolean dispatchStop(com.google.android.exoplayer2.Player r1, boolean r2) {
            r0 = this;
            r1.stop(r2)
            r0 = 1
            return r0
    }
}
