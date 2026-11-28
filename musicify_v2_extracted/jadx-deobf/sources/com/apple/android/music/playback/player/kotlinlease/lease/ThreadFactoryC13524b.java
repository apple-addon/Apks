package com.apple.android.music.playback.player.kotlinlease.lease;

import java.util.concurrent.ThreadFactory;

/* JADX INFO: renamed from: com.apple.android.music.playback.player.kotlinlease.lease.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ThreadFactoryC13524b implements ThreadFactory {
    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        return PlaybackLeaseManagerImpl.leaseExecutor$lambda$3(runnable);
    }
}
