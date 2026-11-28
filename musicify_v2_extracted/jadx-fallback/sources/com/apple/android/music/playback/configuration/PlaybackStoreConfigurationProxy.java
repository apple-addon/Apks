package com.apple.android.music.playback.configuration;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \b2\u00020\u0001:\u0001\bB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationProxy;", "", "playerContext", "Lcom/apple/android/music/playback/player/MediaPlayerContext;", "<init>", "(Lcom/apple/android/music/playback/player/MediaPlayerContext;)V", "getPlayerContext", "()Lcom/apple/android/music/playback/player/MediaPlayerContext;", "Companion", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PlaybackStoreConfigurationProxy {
    public static final com.apple.android.music.playback.configuration.PlaybackStoreConfigurationProxy.Companion Companion = null;
    private static com.apple.android.music.playback.configuration.PlaybackStoreConfigurationProxy playbackStoreConfigurationProxy;
    private final com.apple.android.music.playback.player.MediaPlayerContext playerContext;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\bR\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationProxy$Companion;", "", "<init>", "()V", "playbackStoreConfigurationProxy", "Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationProxy;", "with", "playerContext", "Lcom/apple/android/music/playback/player/MediaPlayerContext;", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
                r0 = this;
                r0.<init>()
                return
        }

        public /* synthetic */ Companion(kotlin.jvm.internal.C5263g r1) {
                r0 = this;
                r0.<init>()
                return
        }

        public final com.apple.android.music.playback.configuration.PlaybackStoreConfigurationProxy with(com.apple.android.music.playback.player.MediaPlayerContext r3) {
                r2 = this;
                java.lang.String r0 = "playerContext"
                kotlin.jvm.internal.l.g(r3, r0)
                com.apple.android.music.playback.configuration.PlaybackStoreConfigurationProxy r0 = com.apple.android.music.playback.configuration.PlaybackStoreConfigurationProxy.access$getPlaybackStoreConfigurationProxy$cp()
                if (r0 == 0) goto L13
                com.apple.android.music.playback.configuration.PlaybackStoreConfigurationProxy r2 = com.apple.android.music.playback.configuration.PlaybackStoreConfigurationProxy.access$getPlaybackStoreConfigurationProxy$cp()
                kotlin.jvm.internal.l.d(r2)
                return r2
            L13:
                monitor-enter(r2)
                com.apple.android.music.playback.configuration.PlaybackStoreConfigurationProxy r0 = com.apple.android.music.playback.configuration.PlaybackStoreConfigurationProxy.access$getPlaybackStoreConfigurationProxy$cp()     // Catch: java.lang.Throwable -> L2b
                if (r0 != 0) goto L2d
                com.apple.android.music.playback.configuration.PlaybackStoreConfigurationProxy r0 = new com.apple.android.music.playback.configuration.PlaybackStoreConfigurationProxy     // Catch: java.lang.Throwable -> L2b
                r1 = 0
                r0.<init>(r3, r1)     // Catch: java.lang.Throwable -> L2b
                com.apple.android.music.playback.configuration.PlaybackStoreConfigurationProxy.access$setPlaybackStoreConfigurationProxy$cp(r0)     // Catch: java.lang.Throwable -> L2b
                com.apple.android.music.playback.configuration.PlaybackStoreConfigurationProxy r3 = com.apple.android.music.playback.configuration.PlaybackStoreConfigurationProxy.access$getPlaybackStoreConfigurationProxy$cp()     // Catch: java.lang.Throwable -> L2b
                kotlin.jvm.internal.l.d(r3)     // Catch: java.lang.Throwable -> L2b
                goto L34
            L2b:
                r3 = move-exception
                goto L36
            L2d:
                com.apple.android.music.playback.configuration.PlaybackStoreConfigurationProxy r3 = com.apple.android.music.playback.configuration.PlaybackStoreConfigurationProxy.access$getPlaybackStoreConfigurationProxy$cp()     // Catch: java.lang.Throwable -> L2b
                kotlin.jvm.internal.l.d(r3)     // Catch: java.lang.Throwable -> L2b
            L34:
                monitor-exit(r2)
                return r3
            L36:
                monitor-exit(r2)
                throw r3
        }
    }

    static {
            com.apple.android.music.playback.configuration.PlaybackStoreConfigurationProxy$Companion r0 = new com.apple.android.music.playback.configuration.PlaybackStoreConfigurationProxy$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.playback.configuration.PlaybackStoreConfigurationProxy.Companion = r0
            return
    }

    private PlaybackStoreConfigurationProxy(com.apple.android.music.playback.player.MediaPlayerContext r1) {
            r0 = this;
            r0.<init>()
            r0.playerContext = r1
            return
    }

    public /* synthetic */ PlaybackStoreConfigurationProxy(com.apple.android.music.playback.player.MediaPlayerContext r1, kotlin.jvm.internal.C5263g r2) {
            r0 = this;
            r0.<init>(r1)
            return
    }

    public static final /* synthetic */ com.apple.android.music.playback.configuration.PlaybackStoreConfigurationProxy access$getPlaybackStoreConfigurationProxy$cp() {
            com.apple.android.music.playback.configuration.PlaybackStoreConfigurationProxy r0 = com.apple.android.music.playback.configuration.PlaybackStoreConfigurationProxy.playbackStoreConfigurationProxy
            return r0
    }

    public static final /* synthetic */ void access$setPlaybackStoreConfigurationProxy$cp(com.apple.android.music.playback.configuration.PlaybackStoreConfigurationProxy r0) {
            com.apple.android.music.playback.configuration.PlaybackStoreConfigurationProxy.playbackStoreConfigurationProxy = r0
            return
    }

    public final com.apple.android.music.playback.player.MediaPlayerContext getPlayerContext() {
            r0 = this;
            com.apple.android.music.playback.player.MediaPlayerContext r0 = r0.playerContext
            return r0
    }
}
