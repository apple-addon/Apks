package com.apple.android.music.playback.player.kotlinlease.lease;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class b implements java.util.concurrent.ThreadFactory {
    @Override // java.util.concurrent.ThreadFactory
    public final java.lang.Thread newThread(java.lang.Runnable r1) {
            r0 = this;
            java.lang.Thread r0 = com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseManagerImpl.c(r1)
            return r0
    }
}
