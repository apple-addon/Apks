package com.apple.android.music.playback.player.kotlinlease.lease;

import kotlin.Metadata;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005¨\u0006\u0006"}, m26487d2 = {"Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseRequestExecutorFactory;", "", "<init>", "()V", "create", "Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseRequestExecutor;", "SV_MediaPlayback_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class LeaseRequestExecutorFactory {
    public static final LeaseRequestExecutorFactory INSTANCE = new LeaseRequestExecutorFactory();

    private LeaseRequestExecutorFactory() {
    }

    public final LeaseRequestExecutor create() {
        return new DefaultLeaseRequestExecutor();
    }
}
