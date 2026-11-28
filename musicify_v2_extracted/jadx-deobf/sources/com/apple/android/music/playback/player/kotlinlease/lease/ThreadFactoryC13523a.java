package com.apple.android.music.playback.player.kotlinlease.lease;

import java.util.concurrent.ThreadFactory;

/* JADX INFO: renamed from: com.apple.android.music.playback.player.kotlinlease.lease.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ThreadFactoryC13523a implements ThreadFactory {
    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        return PlaybackLeaseManagerImpl.forwardingLeaseExecutor$lambda$1(runnable);
    }
}
