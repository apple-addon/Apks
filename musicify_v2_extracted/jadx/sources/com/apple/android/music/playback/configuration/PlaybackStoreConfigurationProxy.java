package com.apple.android.music.playback.configuration;

import com.apple.android.music.playback.player.MediaPlayerContext;
import kotlin.Metadata;
import kotlin.jvm.internal.C5263g;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \b2\u00020\u0001:\u0001\bB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationProxy;", "", "playerContext", "Lcom/apple/android/music/playback/player/MediaPlayerContext;", "<init>", "(Lcom/apple/android/music/playback/player/MediaPlayerContext;)V", "getPlayerContext", "()Lcom/apple/android/music/playback/player/MediaPlayerContext;", "Companion", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PlaybackStoreConfigurationProxy {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static PlaybackStoreConfigurationProxy playbackStoreConfigurationProxy;
    private final MediaPlayerContext playerContext;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\bR\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationProxy$Companion;", "", "<init>", "()V", "playbackStoreConfigurationProxy", "Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationProxy;", "with", "playerContext", "Lcom/apple/android/music/playback/player/MediaPlayerContext;", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C5263g c5263g) {
            this();
        }

        public final PlaybackStoreConfigurationProxy with(MediaPlayerContext playerContext) {
            PlaybackStoreConfigurationProxy playbackStoreConfigurationProxy;
            l.g(playerContext, "playerContext");
            if (PlaybackStoreConfigurationProxy.playbackStoreConfigurationProxy != null) {
                PlaybackStoreConfigurationProxy playbackStoreConfigurationProxy2 = PlaybackStoreConfigurationProxy.playbackStoreConfigurationProxy;
                l.d(playbackStoreConfigurationProxy2);
                return playbackStoreConfigurationProxy2;
            }
            synchronized (this) {
                try {
                    if (PlaybackStoreConfigurationProxy.playbackStoreConfigurationProxy == null) {
                        PlaybackStoreConfigurationProxy.playbackStoreConfigurationProxy = new PlaybackStoreConfigurationProxy(playerContext, null);
                        playbackStoreConfigurationProxy = PlaybackStoreConfigurationProxy.playbackStoreConfigurationProxy;
                        l.d(playbackStoreConfigurationProxy);
                    } else {
                        playbackStoreConfigurationProxy = PlaybackStoreConfigurationProxy.playbackStoreConfigurationProxy;
                        l.d(playbackStoreConfigurationProxy);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return playbackStoreConfigurationProxy;
        }

        private Companion() {
        }
    }

    public /* synthetic */ PlaybackStoreConfigurationProxy(MediaPlayerContext mediaPlayerContext, C5263g c5263g) {
        this(mediaPlayerContext);
    }

    public final MediaPlayerContext getPlayerContext() {
        return this.playerContext;
    }

    private PlaybackStoreConfigurationProxy(MediaPlayerContext mediaPlayerContext) {
        this.playerContext = mediaPlayerContext;
    }
}
