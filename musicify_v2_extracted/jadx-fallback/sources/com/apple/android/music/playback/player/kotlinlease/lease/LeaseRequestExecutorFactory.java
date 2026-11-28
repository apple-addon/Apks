package com.apple.android.music.playback.player.kotlinlease.lease;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005¨\u0006\u0006"}, d2 = {"Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseRequestExecutorFactory;", "", "<init>", "()V", "create", "Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseRequestExecutor;", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class LeaseRequestExecutorFactory {
    public static final com.apple.android.music.playback.player.kotlinlease.lease.LeaseRequestExecutorFactory INSTANCE = null;

    static {
            com.apple.android.music.playback.player.kotlinlease.lease.LeaseRequestExecutorFactory r0 = new com.apple.android.music.playback.player.kotlinlease.lease.LeaseRequestExecutorFactory
            r0.<init>()
            com.apple.android.music.playback.player.kotlinlease.lease.LeaseRequestExecutorFactory.INSTANCE = r0
            return
    }

    private LeaseRequestExecutorFactory() {
            r0 = this;
            r0.<init>()
            return
    }

    public final com.apple.android.music.playback.player.kotlinlease.lease.LeaseRequestExecutor create() {
            r0 = this;
            com.apple.android.music.playback.player.kotlinlease.lease.DefaultLeaseRequestExecutor r0 = new com.apple.android.music.playback.player.kotlinlease.lease.DefaultLeaseRequestExecutor
            r0.<init>()
            return r0
    }
}
