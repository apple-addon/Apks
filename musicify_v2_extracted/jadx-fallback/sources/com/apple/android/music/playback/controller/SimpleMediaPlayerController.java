package com.apple.android.music.playback.controller;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000[\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\b\n*\u0001>\b\u0007\u0018\u0000 F2\u00020\u0001:\u0001FB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\t\b\u0016¢\u0006\u0004\b\u0004\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\u0006J\u001d\u0010\u0010\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\n¢\u0006\u0004\b\u0012\u0010\u0006J\r\u0010\u0013\u001a\u00020\n¢\u0006\u0004\b\u0013\u0010\u0006J\r\u0010\u0014\u001a\u00020\n¢\u0006\u0004\b\u0014\u0010\u0006J\r\u0010\u0015\u001a\u00020\n¢\u0006\u0004\b\u0015\u0010\u0006J\r\u0010\u0016\u001a\u00020\n¢\u0006\u0004\b\u0016\u0010\u0006J\r\u0010\u0017\u001a\u00020\u000e¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001a\u0010\u001bJ\r\u0010\u001c\u001a\u00020\u0019¢\u0006\u0004\b\u001c\u0010\u001bJ\u0015\u0010\u001e\u001a\u00020\n2\u0006\u0010\u001d\u001a\u00020\u0019¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010\"\u001a\u00020\n2\b\u0010!\u001a\u0004\u0018\u00010 ¢\u0006\u0004\b\"\u0010#J\u001d\u0010'\u001a\u00020\n2\u0006\u0010%\u001a\u00020$2\u0006\u0010&\u001a\u00020$¢\u0006\u0004\b'\u0010(J\r\u0010)\u001a\u00020$¢\u0006\u0004\b)\u0010*J\u0015\u0010,\u001a\u00020\n2\u0006\u0010+\u001a\u00020$¢\u0006\u0004\b,\u0010-J\u0015\u0010/\u001a\u00020\n2\u0006\u0010.\u001a\u00020\u000e¢\u0006\u0004\b/\u00100J\u0015\u00101\u001a\u00020\n2\u0006\u0010.\u001a\u00020\u000e¢\u0006\u0004\b1\u00100J\u0015\u00104\u001a\u00020\n2\u0006\u00103\u001a\u000202¢\u0006\u0004\b4\u00105J\u0015\u00106\u001a\u00020\n2\u0006\u00103\u001a\u000202¢\u0006\u0004\b6\u00105R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u00107\u001a\u0004\b8\u00109R\u0014\u0010=\u001a\u00020:8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010<R\u0014\u0010?\u001a\u00020>8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010@R\u0014\u0010A\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010BR\u0016\u0010C\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u0010DR\u0016\u0010E\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010D¨\u0006G"}, d2 = {"Lcom/apple/android/music/playback/controller/SimpleMediaPlayerController;", "", "Lcom/apple/android/music/playback/player/MediaPlayerContext;", "playerContext", "<init>", "(Lcom/apple/android/music/playback/player/MediaPlayerContext;)V", "()V", "Landroidx/media3/exoplayer/ExoPlayer;", "createPlayer", "()Landroidx/media3/exoplayer/ExoPlayer;", "", "updateTrackSelectionParams", "", "uri", "", "playWhenReady", "prepare", "(Ljava/lang/String;Z)V", "play", "pause", "stop", "reset", "release", "isPlaying", "()Z", "", "getCurrentPosition", "()J", "getDuration", "position", "seekTo", "(J)V", "Landroid/view/Surface;", "surface", "setVideoOutputSurface", "(Landroid/view/Surface;)V", "", "width", "height", "setMaxVideoSize", "(II)V", "getRepeatMode", "()I", "mode", "setRepeatMode", "(I)V", "enable", "enableVideoTrack", "(Z)V", "enableAudioTrack", "Lz3/F$c;", "listener", "addListener", "(Lz3/F$c;)V", "removeListener", "Lcom/apple/android/music/playback/player/MediaPlayerContext;", "getPlayerContext", "()Lcom/apple/android/music/playback/player/MediaPlayerContext;", "LG3/r;", "cache$1", "LG3/r;", "cache", "com/apple/android/music/playback/controller/SimpleMediaPlayerController$tracksChangedListener$1", "tracksChangedListener", "Lcom/apple/android/music/playback/controller/SimpleMediaPlayerController$tracksChangedListener$1;", "player", "Landroidx/media3/exoplayer/ExoPlayer;", "enableVideo", "Z", "enableAudio", "Companion", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SimpleMediaPlayerController {
    public static final com.apple.android.music.playback.controller.SimpleMediaPlayerController.Companion Companion = null;
    private static final long MAX_CACHE_SIZE = 104857600;
    private static final java.lang.String TAG = null;
    private static volatile G3.r cache;
    private static volatile E3.b databaseProvider;
    private final G3.r cache$1;
    private boolean enableAudio;
    private boolean enableVideo;
    private final androidx.media3.exoplayer.ExoPlayer player;
    private final com.apple.android.music.playback.player.MediaPlayerContext playerContext;
    private final com.apple.android.music.playback.controller.SimpleMediaPlayerController$tracksChangedListener$1 tracksChangedListener;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\rR\u001c\u0010\u0010\u001a\n \u000f*\u0004\u0018\u00010\u000e0\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0018\u0010\u0017\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lcom/apple/android/music/playback/controller/SimpleMediaPlayerController$Companion;", "", "<init>", "()V", "Landroid/content/Context;", "context", "LE3/b;", "getDatabaseProvider", "(Landroid/content/Context;)LE3/b;", "Lcom/apple/android/music/playback/player/MediaPlayerContext;", "playerContext", "LG3/r;", "getCache", "(Lcom/apple/android/music/playback/player/MediaPlayerContext;)LG3/r;", "", "kotlin.jvm.PlatformType", "TAG", "Ljava/lang/String;", "", "MAX_CACHE_SIZE", "J", "databaseProvider", "LE3/b;", "cache", "LG3/r;", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

        public static final /* synthetic */ G3.r access$getCache(com.apple.android.music.playback.controller.SimpleMediaPlayerController.Companion r0, com.apple.android.music.playback.player.MediaPlayerContext r1) {
                G3.r r0 = r0.getCache(r1)
                return r0
        }

        private final G3.r getCache(com.apple.android.music.playback.player.MediaPlayerContext r6) {
                r5 = this;
                G3.r r0 = com.apple.android.music.playback.controller.SimpleMediaPlayerController.access$getCache$cp()
                if (r0 != 0) goto L6f
                monitor-enter(r5)
                G3.r r0 = com.apple.android.music.playback.controller.SimpleMediaPlayerController.access$getCache$cp()     // Catch: java.lang.Throwable -> L1b
                if (r0 != 0) goto L6b
                com.apple.android.music.playback.controller.SimpleMediaPlayerController$Companion r0 = com.apple.android.music.playback.controller.SimpleMediaPlayerController.Companion     // Catch: java.lang.Throwable -> L1b
                java.io.File r1 = r6.getAssetCacheDirectory()     // Catch: java.lang.Throwable -> L1b
                r2 = 0
                if (r1 == 0) goto L1d
                java.lang.String r1 = r1.getParent()     // Catch: java.lang.Throwable -> L1b
                goto L1e
            L1b:
                r6 = move-exception
                goto L6d
            L1d:
                r1 = r2
            L1e:
                if (r1 == 0) goto L60
                java.io.File r1 = new java.io.File     // Catch: java.lang.Throwable -> L1b
                java.io.File r3 = r6.getAssetCacheDirectory()     // Catch: java.lang.Throwable -> L1b
                if (r3 == 0) goto L2c
                java.lang.String r2 = r3.getParent()     // Catch: java.lang.Throwable -> L1b
            L2c:
                java.lang.String r3 = java.io.File.separator     // Catch: java.lang.Throwable -> L1b
                java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L1b
                r4.<init>()     // Catch: java.lang.Throwable -> L1b
                r4.append(r2)     // Catch: java.lang.Throwable -> L1b
                r4.append(r3)     // Catch: java.lang.Throwable -> L1b
                java.lang.String r2 = "simple_playback_cache"
                r4.append(r2)     // Catch: java.lang.Throwable -> L1b
                java.lang.String r2 = r4.toString()     // Catch: java.lang.Throwable -> L1b
                r1.<init>(r2)     // Catch: java.lang.Throwable -> L1b
                android.content.Context r6 = r6.getApplicationContext()     // Catch: java.lang.Throwable -> L1b
                java.lang.String r2 = "getApplicationContext(...)"
                kotlin.jvm.internal.l.f(r6, r2)     // Catch: java.lang.Throwable -> L1b
                E3.b r6 = r0.getDatabaseProvider(r6)     // Catch: java.lang.Throwable -> L1b
                G3.r r0 = new G3.r     // Catch: java.lang.Throwable -> L1b
                G3.o r2 = new G3.o     // Catch: java.lang.Throwable -> L1b
                r2.<init>()     // Catch: java.lang.Throwable -> L1b
                r0.<init>(r1, r2, r6)     // Catch: java.lang.Throwable -> L1b
                com.apple.android.music.playback.controller.SimpleMediaPlayerController.access$setCache$cp(r0)     // Catch: java.lang.Throwable -> L1b
                goto L6b
            L60:
                com.apple.android.music.playback.controller.SimpleMediaPlayerController.access$getTAG$cp()     // Catch: java.lang.Throwable -> L1b
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L1b
                java.lang.String r0 = "context cache directory is null or has no parent, cannot create playback cache."
                r6.<init>(r0)     // Catch: java.lang.Throwable -> L1b
                throw r6     // Catch: java.lang.Throwable -> L1b
            L6b:
                monitor-exit(r5)
                return r0
            L6d:
                monitor-exit(r5)
                throw r6
            L6f:
                return r0
        }

        private final E3.b getDatabaseProvider(android.content.Context r5) {
                r4 = this;
                E3.b r0 = com.apple.android.music.playback.controller.SimpleMediaPlayerController.access$getDatabaseProvider$cp()
                if (r0 != 0) goto L24
                monitor-enter(r4)
                E3.b r0 = com.apple.android.music.playback.controller.SimpleMediaPlayerController.access$getDatabaseProvider$cp()     // Catch: java.lang.Throwable -> L1e
                if (r0 != 0) goto L20
                E3.b r0 = new E3.b     // Catch: java.lang.Throwable -> L1e
                android.content.Context r5 = r5.getApplicationContext()     // Catch: java.lang.Throwable -> L1e
                java.lang.String r1 = "exoplayer_internal.db"
                r2 = 0
                r3 = 1
                r0.<init>(r5, r1, r2, r3)     // Catch: java.lang.Throwable -> L1e
                com.apple.android.music.playback.controller.SimpleMediaPlayerController.access$setDatabaseProvider$cp(r0)     // Catch: java.lang.Throwable -> L1e
                goto L20
            L1e:
                r5 = move-exception
                goto L22
            L20:
                monitor-exit(r4)
                return r0
            L22:
                monitor-exit(r4)
                throw r5
            L24:
                return r0
        }
    }

    static {
            com.apple.android.music.playback.controller.SimpleMediaPlayerController$Companion r0 = new com.apple.android.music.playback.controller.SimpleMediaPlayerController$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.playback.controller.SimpleMediaPlayerController.Companion = r0
            java.lang.String r0 = "SimpleMediaPlayerController"
            com.apple.android.music.playback.controller.SimpleMediaPlayerController.TAG = r0
            return
    }

    public SimpleMediaPlayerController() {
            r2 = this;
            com.apple.android.music.playback.player.MediaPlayerContext r0 = com.apple.android.music.playback.player.MediaPlayerContextFactory.createPlayerContext()
            java.lang.String r1 = "createPlayerContext(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            r2.<init>(r0)
            return
    }

    public SimpleMediaPlayerController(com.apple.android.music.playback.player.MediaPlayerContext r2) {
            r1 = this;
            java.lang.String r0 = "playerContext"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.playerContext = r2
            com.apple.android.music.playback.controller.SimpleMediaPlayerController$Companion r0 = com.apple.android.music.playback.controller.SimpleMediaPlayerController.Companion
            G3.r r2 = com.apple.android.music.playback.controller.SimpleMediaPlayerController.Companion.access$getCache(r0, r2)
            r1.cache$1 = r2
            com.apple.android.music.playback.controller.SimpleMediaPlayerController$tracksChangedListener$1 r2 = new com.apple.android.music.playback.controller.SimpleMediaPlayerController$tracksChangedListener$1
            r2.<init>()
            r1.tracksChangedListener = r2
            androidx.media3.exoplayer.ExoPlayer r2 = r1.createPlayer()
            r1.player = r2
            r2 = 1
            r1.enableVideo = r2
            r1.enableAudio = r2
            return
    }

    public static final /* synthetic */ G3.r access$getCache$cp() {
            G3.r r0 = com.apple.android.music.playback.controller.SimpleMediaPlayerController.cache
            return r0
    }

    public static final /* synthetic */ E3.b access$getDatabaseProvider$cp() {
            E3.b r0 = com.apple.android.music.playback.controller.SimpleMediaPlayerController.databaseProvider
            return r0
    }

    public static final /* synthetic */ java.lang.String access$getTAG$cp() {
            java.lang.String r0 = com.apple.android.music.playback.controller.SimpleMediaPlayerController.TAG
            return r0
    }

    public static final /* synthetic */ void access$setCache$cp(G3.r r0) {
            com.apple.android.music.playback.controller.SimpleMediaPlayerController.cache = r0
            return
    }

    public static final /* synthetic */ void access$setDatabaseProvider$cp(E3.b r0) {
            com.apple.android.music.playback.controller.SimpleMediaPlayerController.databaseProvider = r0
            return
    }

    private final androidx.media3.exoplayer.ExoPlayer createPlayer() {
            r4 = this;
            F3.p$a r0 = new F3.p$a
            r0.<init>()
            G3.c$a r1 = new G3.c$a
            r1.<init>()
            F3.s$a r2 = new F3.s$a
            r2.<init>()
            r1.f4572b = r2
            G3.r r2 = r4.cache$1
            r1.f4571a = r2
            r1.f4573c = r0
            r0 = 2
            r1.f4574d = r0
            androidx.media3.exoplayer.ExoPlayer$b r0 = new androidx.media3.exoplayer.ExoPlayer$b
            com.apple.android.music.playback.player.MediaPlayerContext r2 = r4.playerContext
            android.content.Context r2 = r2.getApplicationContext()
            r0.<init>(r2)
            R3.n r2 = new R3.n
            Z3.k r3 = new Z3.k
            r3.<init>()
            r2.<init>(r1, r3)
            boolean r1 = r0.f31615A
            r3 = 1
            r1 = r1 ^ r3
            F3.m.y(r1)
            I3.l r1 = new I3.l
            r1.<init>(r2)
            r0.f31621d = r1
            boolean r1 = r0.f31615A
            r1 = r1 ^ r3
            F3.m.y(r1)
            r0.f31615A = r3
            androidx.media3.exoplayer.c r1 = new androidx.media3.exoplayer.c
            r1.<init>(r0)
            com.apple.android.music.playback.controller.SimpleMediaPlayerController$tracksChangedListener$1 r4 = r4.tracksChangedListener
            r1.Y(r4)
            return r1
    }

    private final void updateTrackSelectionParams() {
            r5 = this;
            androidx.media3.exoplayer.ExoPlayer r0 = r5.player
            z3.P r1 = r0.H()
            z3.P$b r1 = r1.a()
            boolean r2 = r5.enableVideo
            r3 = 1
            r2 = r2 ^ r3
            r4 = 2
            z3.P$b r1 = r1.h(r4, r2)
            boolean r5 = r5.enableAudio
            r5 = r5 ^ r3
            z3.P$b r5 = r1.h(r3, r5)
            z3.P r5 = r5.b()
            r0.M(r5)
            return
    }

    public final void addListener(z3.F.c r2) {
            r1 = this;
            java.lang.String r0 = "listener"
            kotlin.jvm.internal.l.g(r2, r0)
            androidx.media3.exoplayer.ExoPlayer r1 = r1.player
            r1.Y(r2)
            return
    }

    public final void enableAudioTrack(boolean r1) {
            r0 = this;
            r0.enableAudio = r1
            r0.updateTrackSelectionParams()
            return
    }

    public final void enableVideoTrack(boolean r1) {
            r0 = this;
            r0.enableVideo = r1
            r0.updateTrackSelectionParams()
            return
    }

    public final long getCurrentPosition() {
            r2 = this;
            androidx.media3.exoplayer.ExoPlayer r2 = r2.player
            long r0 = r2.getCurrentPosition()
            return r0
    }

    public final long getDuration() {
            r2 = this;
            androidx.media3.exoplayer.ExoPlayer r2 = r2.player
            long r0 = r2.getDuration()
            return r0
    }

    public final com.apple.android.music.playback.player.MediaPlayerContext getPlayerContext() {
            r0 = this;
            com.apple.android.music.playback.player.MediaPlayerContext r0 = r0.playerContext
            return r0
    }

    public final int getRepeatMode() {
            r0 = this;
            androidx.media3.exoplayer.ExoPlayer r0 = r0.player
            int r0 = r0.getRepeatMode()
            return r0
    }

    public final boolean isPlaying() {
            r0 = this;
            androidx.media3.exoplayer.ExoPlayer r0 = r0.player
            boolean r0 = r0.isPlaying()
            return r0
    }

    public final void pause() {
            r0 = this;
            androidx.media3.exoplayer.ExoPlayer r0 = r0.player
            r0.pause()
            return
    }

    public final void play() {
            r0 = this;
            androidx.media3.exoplayer.ExoPlayer r0 = r0.player
            r0.play()
            return
    }

    public final void prepare(java.lang.String r2, boolean r3) {
            r1 = this;
            java.lang.String r0 = "uri"
            kotlin.jvm.internal.l.g(r2, r0)
            z3.w r2 = p509z3.C7059w.c(r2)
            androidx.media3.exoplayer.ExoPlayer r0 = r1.player
            r0.r(r2)
            androidx.media3.exoplayer.ExoPlayer r2 = r1.player
            r2.setPlayWhenReady(r3)
            androidx.media3.exoplayer.ExoPlayer r1 = r1.player
            r1.prepare()
            return
    }

    public final void release() {
            r0 = this;
            androidx.media3.exoplayer.ExoPlayer r0 = r0.player
            r0.release()
            return
    }

    public final void removeListener(z3.F.c r2) {
            r1 = this;
            java.lang.String r0 = "listener"
            kotlin.jvm.internal.l.g(r2, r0)
            androidx.media3.exoplayer.ExoPlayer r1 = r1.player
            r1.m(r2)
            return
    }

    public final void reset() {
            r1 = this;
            androidx.media3.exoplayer.ExoPlayer r0 = r1.player
            r0.stop()
            androidx.media3.exoplayer.ExoPlayer r1 = r1.player
            r1.l()
            return
    }

    public final void seekTo(long r1) {
            r0 = this;
            androidx.media3.exoplayer.ExoPlayer r0 = r0.player
            r0.seekTo(r1)
            return
    }

    public final void setMaxVideoSize(int r2, int r3) {
            r1 = this;
            androidx.media3.exoplayer.ExoPlayer r1 = r1.player
            z3.P r0 = r1.H()
            z3.P$b r0 = r0.a()
            z3.P$b r2 = r0.g(r2, r3)
            z3.P r2 = r2.b()
            r1.M(r2)
            return
    }

    public final void setRepeatMode(int r1) {
            r0 = this;
            androidx.media3.exoplayer.ExoPlayer r0 = r0.player
            r0.setRepeatMode(r1)
            return
    }

    public final void setVideoOutputSurface(android.view.Surface r1) {
            r0 = this;
            androidx.media3.exoplayer.ExoPlayer r0 = r0.player
            r0.setVideoSurface(r1)
            return
    }

    public final void stop() {
            r0 = this;
            androidx.media3.exoplayer.ExoPlayer r0 = r0.player
            r0.stop()
            return
    }
}
