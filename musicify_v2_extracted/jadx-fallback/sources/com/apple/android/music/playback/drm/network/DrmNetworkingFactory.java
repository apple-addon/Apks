package com.apple.android.music.playback.drm.network;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t¨\u0006\n"}, d2 = {"Lcom/apple/android/music/playback/drm/network/DrmNetworkingFactory;", "", "<init>", "()V", "create", "Lcom/apple/android/music/playback/drm/network/DrmNetworking;", "playerContext", "Lcom/apple/android/music/playback/player/MediaPlayerContext;", "leaseManager", "Lcom/apple/android/music/playback/player/mediasource/PlaybackLeaseManager;", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DrmNetworkingFactory {
    public static final com.apple.android.music.playback.drm.network.DrmNetworkingFactory INSTANCE = null;

    static {
            com.apple.android.music.playback.drm.network.DrmNetworkingFactory r0 = new com.apple.android.music.playback.drm.network.DrmNetworkingFactory
            r0.<init>()
            com.apple.android.music.playback.drm.network.DrmNetworkingFactory.INSTANCE = r0
            return
    }

    private DrmNetworkingFactory() {
            r0 = this;
            r0.<init>()
            return
    }

    public final com.apple.android.music.playback.drm.network.DrmNetworking create(com.apple.android.music.playback.player.MediaPlayerContext r1, com.apple.android.music.playback.player.mediasource.PlaybackLeaseManager r2) {
            r0 = this;
            java.lang.String r0 = "playerContext"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "leaseManager"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.android.music.playback.drm.network.PlayerDrmNetworking r0 = new com.apple.android.music.playback.drm.network.PlayerDrmNetworking
            r0.<init>(r1)
            return r0
    }
}
