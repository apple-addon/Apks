package com.apple.android.music.playback.drm.network;

import com.apple.android.music.playback.player.MediaPlayerContext;
import com.apple.android.music.playback.player.mediasource.PlaybackLeaseManager;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t¨\u0006\n"}, m26487d2 = {"Lcom/apple/android/music/playback/drm/network/DrmNetworkingFactory;", "", "<init>", "()V", "create", "Lcom/apple/android/music/playback/drm/network/DrmNetworking;", "playerContext", "Lcom/apple/android/music/playback/player/MediaPlayerContext;", "leaseManager", "Lcom/apple/android/music/playback/player/mediasource/PlaybackLeaseManager;", "SV_MediaPlayback_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class DrmNetworkingFactory {
    public static final DrmNetworkingFactory INSTANCE = new DrmNetworkingFactory();

    private DrmNetworkingFactory() {
    }

    public final DrmNetworking create(MediaPlayerContext playerContext, PlaybackLeaseManager leaseManager) {
        C19981l.m26525g(playerContext, "playerContext");
        C19981l.m26525g(leaseManager, "leaseManager");
        return new PlayerDrmNetworking(playerContext);
    }
}
