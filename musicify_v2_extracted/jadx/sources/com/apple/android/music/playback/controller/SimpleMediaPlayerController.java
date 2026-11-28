package com.apple.android.music.playback.controller;

import B3.c;
import C3.d0;
import E3.b;
import F3.m;
import F3.p;
import F3.s;
import G3.o;
import G3.r;
import R3.C1864n;
import Uf.E;
import Z3.C2803k;
import android.content.Context;
import android.view.Surface;
import androidx.media3.exoplayer.ExoPlayer;
import com.apple.android.music.playback.player.MediaPlayerContext;
import com.apple.android.music.playback.player.MediaPlayerContextFactory;
import com.apple.android.music.playback.queue.LookupType;
import com.google.android.exoplayer2.database.ExoDatabaseProvider;
import java.io.File;
import java.util.Comparator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.C5263g;
import kotlin.jvm.internal.l;
import p042bi.v;
import p509z3.C7043f;
import p509z3.C7052o;
import p509z3.C7059w;
import p509z3.D;
import p509z3.F;
import p509z3.M;
import p509z3.P;
import p509z3.Q;
import p509z3.W;
import p509z3.y;
import p509z3.z;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000[\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\b\n*\u0001>\b\u0007\u0018\u0000 F2\u00020\u0001:\u0001FB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\t\b\u0016¢\u0006\u0004\b\u0004\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\u0006J\u001d\u0010\u0010\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\n¢\u0006\u0004\b\u0012\u0010\u0006J\r\u0010\u0013\u001a\u00020\n¢\u0006\u0004\b\u0013\u0010\u0006J\r\u0010\u0014\u001a\u00020\n¢\u0006\u0004\b\u0014\u0010\u0006J\r\u0010\u0015\u001a\u00020\n¢\u0006\u0004\b\u0015\u0010\u0006J\r\u0010\u0016\u001a\u00020\n¢\u0006\u0004\b\u0016\u0010\u0006J\r\u0010\u0017\u001a\u00020\u000e¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001a\u0010\u001bJ\r\u0010\u001c\u001a\u00020\u0019¢\u0006\u0004\b\u001c\u0010\u001bJ\u0015\u0010\u001e\u001a\u00020\n2\u0006\u0010\u001d\u001a\u00020\u0019¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010\"\u001a\u00020\n2\b\u0010!\u001a\u0004\u0018\u00010 ¢\u0006\u0004\b\"\u0010#J\u001d\u0010'\u001a\u00020\n2\u0006\u0010%\u001a\u00020$2\u0006\u0010&\u001a\u00020$¢\u0006\u0004\b'\u0010(J\r\u0010)\u001a\u00020$¢\u0006\u0004\b)\u0010*J\u0015\u0010,\u001a\u00020\n2\u0006\u0010+\u001a\u00020$¢\u0006\u0004\b,\u0010-J\u0015\u0010/\u001a\u00020\n2\u0006\u0010.\u001a\u00020\u000e¢\u0006\u0004\b/\u00100J\u0015\u00101\u001a\u00020\n2\u0006\u0010.\u001a\u00020\u000e¢\u0006\u0004\b1\u00100J\u0015\u00104\u001a\u00020\n2\u0006\u00103\u001a\u000202¢\u0006\u0004\b4\u00105J\u0015\u00106\u001a\u00020\n2\u0006\u00103\u001a\u000202¢\u0006\u0004\b6\u00105R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u00107\u001a\u0004\b8\u00109R\u0014\u0010=\u001a\u00020:8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010<R\u0014\u0010?\u001a\u00020>8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010@R\u0014\u0010A\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010BR\u0016\u0010C\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u0010DR\u0016\u0010E\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010D¨\u0006G"}, d2 = {"Lcom/apple/android/music/playback/controller/SimpleMediaPlayerController;", "", "Lcom/apple/android/music/playback/player/MediaPlayerContext;", "playerContext", "<init>", "(Lcom/apple/android/music/playback/player/MediaPlayerContext;)V", "()V", "Landroidx/media3/exoplayer/ExoPlayer;", "createPlayer", "()Landroidx/media3/exoplayer/ExoPlayer;", "", "updateTrackSelectionParams", "", "uri", "", "playWhenReady", "prepare", "(Ljava/lang/String;Z)V", LookupType.PLAYBACK, "pause", "stop", "reset", "release", "isPlaying", "()Z", "", "getCurrentPosition", "()J", "getDuration", "position", "seekTo", "(J)V", "Landroid/view/Surface;", "surface", "setVideoOutputSurface", "(Landroid/view/Surface;)V", "", "width", "height", "setMaxVideoSize", "(II)V", "getRepeatMode", "()I", "mode", "setRepeatMode", "(I)V", "enable", "enableVideoTrack", "(Z)V", "enableAudioTrack", "Lz3/F$c;", "listener", "addListener", "(Lz3/F$c;)V", "removeListener", "Lcom/apple/android/music/playback/player/MediaPlayerContext;", "getPlayerContext", "()Lcom/apple/android/music/playback/player/MediaPlayerContext;", "LG3/r;", "cache$1", "LG3/r;", "cache", "com/apple/android/music/playback/controller/SimpleMediaPlayerController$tracksChangedListener$1", "tracksChangedListener", "Lcom/apple/android/music/playback/controller/SimpleMediaPlayerController$tracksChangedListener$1;", "player", "Landroidx/media3/exoplayer/ExoPlayer;", "enableVideo", "Z", "enableAudio", "Companion", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SimpleMediaPlayerController {
    private static final long MAX_CACHE_SIZE = 104857600;
    private static volatile r cache;
    private static volatile b databaseProvider;

    /* JADX INFO: renamed from: cache$1, reason: from kotlin metadata */
    private final r cache;
    private boolean enableAudio;
    private boolean enableVideo;
    private final ExoPlayer player;
    private final MediaPlayerContext playerContext;
    private final SimpleMediaPlayerController$tracksChangedListener$1 tracksChangedListener;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String TAG = "SimpleMediaPlayerController";

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\rR\u001c\u0010\u0010\u001a\n \u000f*\u0004\u0018\u00010\u000e0\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0018\u0010\u0017\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lcom/apple/android/music/playback/controller/SimpleMediaPlayerController$Companion;", "", "<init>", "()V", "Landroid/content/Context;", "context", "LE3/b;", "getDatabaseProvider", "(Landroid/content/Context;)LE3/b;", "Lcom/apple/android/music/playback/player/MediaPlayerContext;", "playerContext", "LG3/r;", "getCache", "(Lcom/apple/android/music/playback/player/MediaPlayerContext;)LG3/r;", "", "kotlin.jvm.PlatformType", "TAG", "Ljava/lang/String;", "", "MAX_CACHE_SIZE", "J", "databaseProvider", "LE3/b;", "cache", "LG3/r;", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C5263g c5263g) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final r getCache(MediaPlayerContext playerContext) {
            r rVar;
            r rVar2 = SimpleMediaPlayerController.cache;
            if (rVar2 != null) {
                return rVar2;
            }
            synchronized (this) {
                try {
                    rVar = SimpleMediaPlayerController.cache;
                    if (rVar == null) {
                        Companion companion = SimpleMediaPlayerController.INSTANCE;
                        File assetCacheDirectory = playerContext.getAssetCacheDirectory();
                        if ((assetCacheDirectory != null ? assetCacheDirectory.getParent() : null) == null) {
                            String unused = SimpleMediaPlayerController.TAG;
                            throw new IllegalStateException("context cache directory is null or has no parent, cannot create playback cache.");
                        }
                        File assetCacheDirectory2 = playerContext.getAssetCacheDirectory();
                        String parent = assetCacheDirectory2 != null ? assetCacheDirectory2.getParent() : null;
                        File file = new File(parent + File.separator + "simple_playback_cache");
                        Context applicationContext = playerContext.getApplicationContext();
                        l.f(applicationContext, "getApplicationContext(...)");
                        rVar = new r(file, new o(), companion.getDatabaseProvider(applicationContext));
                        SimpleMediaPlayerController.cache = rVar;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return rVar;
        }

        private final b getDatabaseProvider(Context context) {
            b bVar;
            b bVar2 = SimpleMediaPlayerController.databaseProvider;
            if (bVar2 != null) {
                return bVar2;
            }
            synchronized (this) {
                bVar = SimpleMediaPlayerController.databaseProvider;
                if (bVar == null) {
                    bVar = new b(context.getApplicationContext(), ExoDatabaseProvider.DATABASE_NAME, null, 1);
                    SimpleMediaPlayerController.databaseProvider = bVar;
                }
            }
            return bVar;
        }

        private Companion() {
        }
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [com.apple.android.music.playback.controller.SimpleMediaPlayerController$tracksChangedListener$1] */
    public SimpleMediaPlayerController(MediaPlayerContext playerContext) {
        l.g(playerContext, "playerContext");
        this.playerContext = playerContext;
        this.cache = INSTANCE.getCache(playerContext);
        this.tracksChangedListener = new F.c() { // from class: com.apple.android.music.playback.controller.SimpleMediaPlayerController$tracksChangedListener$1
            @Override // z3.F.c
            public /* bridge */ /* synthetic */ void onCues(c cVar) {
            }

            @Override // z3.F.c
            @Deprecated
            public /* bridge */ /* synthetic */ void onPositionDiscontinuity(int i10) {
            }

            @Override // z3.F.c
            public void onTracksChanged(Q tracks) {
                l.g(tracks, "tracks");
                E<Q.a> e10 = tracks.f86676a;
                if (e10.isEmpty()) {
                    return;
                }
                String unused = SimpleMediaPlayerController.TAG;
                for (Q.a aVar : v.E0(e10, new Comparator() { // from class: com.apple.android.music.playback.controller.SimpleMediaPlayerController$tracksChangedListener$1$onTracksChanged$$inlined$sortedBy$1
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // java.util.Comparator
                    public final int compare(T t9, T t10) {
                        return com.apple.android.music.library3.librarypin.o.g(Integer.valueOf(((Q.a) t9).f86682b.f86552c), Integer.valueOf(((Q.a) t10).f86682b.f86552c));
                    }
                })) {
                    String unused2 = SimpleMediaPlayerController.TAG;
                    d0.D(aVar.f86682b.f86552c);
                    for (int i10 = 0; i10 < aVar.f86681a; i10++) {
                        p509z3.r rVar = aVar.f86682b.f86553d[i10];
                        l.f(rVar, "getTrackFormat(...)");
                        boolean z10 = aVar.f86685e[i10];
                        int i11 = aVar.f86684d[i10];
                        String unused3 = SimpleMediaPlayerController.TAG;
                        p509z3.r.c(rVar);
                    }
                }
            }

            @Override // z3.F.c
            @Deprecated
            public /* bridge */ /* synthetic */ void onCues(List list) {
            }

            @Override // z3.F.c
            public /* bridge */ /* synthetic */ void onPositionDiscontinuity(F.d dVar, F.d dVar2, int i10) {
            }

            @Override // z3.F.c
            public /* bridge */ /* synthetic */ void onRenderedFirstFrame() {
            }

            @Override // z3.F.c
            public /* bridge */ /* synthetic */ void onAudioAttributesChanged(C7043f c7043f) {
            }

            @Override // z3.F.c
            public /* bridge */ /* synthetic */ void onAudioSessionIdChanged(int i10) {
            }

            @Override // z3.F.c
            public /* bridge */ /* synthetic */ void onAvailableCommandsChanged(F.a aVar) {
            }

            @Override // z3.F.c
            public /* bridge */ /* synthetic */ void onDeviceInfoChanged(C7052o c7052o) {
            }

            @Override // z3.F.c
            public /* bridge */ /* synthetic */ void onIsLoadingChanged(boolean z10) {
            }

            @Override // z3.F.c
            public /* bridge */ /* synthetic */ void onIsPlayingChanged(boolean z10) {
            }

            @Override // z3.F.c
            @Deprecated
            public /* bridge */ /* synthetic */ void onLoadingChanged(boolean z10) {
            }

            @Override // z3.F.c
            public /* bridge */ /* synthetic */ void onMaxSeekToPreviousPositionChanged(long j10) {
            }

            @Override // z3.F.c
            public /* bridge */ /* synthetic */ void onMediaMetadataChanged(y yVar) {
            }

            @Override // z3.F.c
            public /* bridge */ /* synthetic */ void onMetadata(z zVar) {
            }

            @Override // z3.F.c
            public /* bridge */ /* synthetic */ void onPlaybackParametersChanged(p509z3.E e10) {
            }

            @Override // z3.F.c
            public /* bridge */ /* synthetic */ void onPlaybackStateChanged(int i10) {
            }

            @Override // z3.F.c
            public /* bridge */ /* synthetic */ void onPlaybackSuppressionReasonChanged(int i10) {
            }

            @Override // z3.F.c
            public /* bridge */ /* synthetic */ void onPlayerError(D d10) {
            }

            @Override // z3.F.c
            public /* bridge */ /* synthetic */ void onPlayerErrorChanged(D d10) {
            }

            @Override // z3.F.c
            public /* bridge */ /* synthetic */ void onPlaylistMetadataChanged(y yVar) {
            }

            @Override // z3.F.c
            public /* bridge */ /* synthetic */ void onRepeatModeChanged(int i10) {
            }

            @Override // z3.F.c
            public /* bridge */ /* synthetic */ void onSeekBackIncrementChanged(long j10) {
            }

            @Override // z3.F.c
            public /* bridge */ /* synthetic */ void onSeekForwardIncrementChanged(long j10) {
            }

            @Override // z3.F.c
            public /* bridge */ /* synthetic */ void onShuffleModeEnabledChanged(boolean z10) {
            }

            @Override // z3.F.c
            public /* bridge */ /* synthetic */ void onSkipSilenceEnabledChanged(boolean z10) {
            }

            @Override // z3.F.c
            public /* bridge */ /* synthetic */ void onTrackSelectionParametersChanged(P p8) {
            }

            @Override // z3.F.c
            public /* bridge */ /* synthetic */ void onVideoSizeChanged(W w) {
            }

            @Override // z3.F.c
            public /* bridge */ /* synthetic */ void onVolumeChanged(float f10) {
            }

            @Override // z3.F.c
            public /* bridge */ /* synthetic */ void onDeviceVolumeChanged(int i10, boolean z10) {
            }

            @Override // z3.F.c
            public /* bridge */ /* synthetic */ void onEvents(F f10, F.b bVar) {
            }

            @Override // z3.F.c
            public /* bridge */ /* synthetic */ void onMediaItemTransition(C7059w c7059w, int i10) {
            }

            @Override // z3.F.c
            public /* bridge */ /* synthetic */ void onPlayWhenReadyChanged(boolean z10, int i10) {
            }

            @Override // z3.F.c
            @Deprecated
            public /* bridge */ /* synthetic */ void onPlayerStateChanged(boolean z10, int i10) {
            }

            @Override // z3.F.c
            public /* bridge */ /* synthetic */ void onSurfaceSizeChanged(int i10, int i11) {
            }

            @Override // z3.F.c
            public /* bridge */ /* synthetic */ void onTimelineChanged(M m10, int i10) {
            }
        };
        this.player = createPlayer();
        this.enableVideo = true;
        this.enableAudio = true;
    }

    private final ExoPlayer createPlayer() {
        p.a aVar = new p.a();
        G3.c.a aVar2 = new G3.c.a();
        aVar2.f4572b = new s.a();
        aVar2.f4571a = this.cache;
        aVar2.f4573c = aVar;
        aVar2.f4574d = 2;
        ExoPlayer.b bVar = new ExoPlayer.b(this.playerContext.getApplicationContext());
        final C1864n c1864n = new C1864n(aVar2, new C2803k());
        m.y(!bVar.f31615A);
        bVar.f31621d = new Tf.r() { // from class: I3.l
            @Override // Tf.r
            public final Object get() {
                return c1864n;
            }
        };
        m.y(!bVar.f31615A);
        bVar.f31615A = true;
        androidx.media3.exoplayer.c cVar = new androidx.media3.exoplayer.c(bVar);
        cVar.Y(this.tracksChangedListener);
        return cVar;
    }

    private final void updateTrackSelectionParams() {
        ExoPlayer exoPlayer = this.player;
        exoPlayer.M(exoPlayer.H().a().h(2, !this.enableVideo).h(1, !this.enableAudio).b());
    }

    public final void addListener(F.c listener) {
        l.g(listener, "listener");
        this.player.Y(listener);
    }

    public final void enableAudioTrack(boolean enable) {
        this.enableAudio = enable;
        updateTrackSelectionParams();
    }

    public final void enableVideoTrack(boolean enable) {
        this.enableVideo = enable;
        updateTrackSelectionParams();
    }

    public final long getCurrentPosition() {
        return this.player.getCurrentPosition();
    }

    public final long getDuration() {
        return this.player.getDuration();
    }

    public final MediaPlayerContext getPlayerContext() {
        return this.playerContext;
    }

    public final int getRepeatMode() {
        return this.player.getRepeatMode();
    }

    public final boolean isPlaying() {
        return this.player.isPlaying();
    }

    public final void pause() {
        this.player.pause();
    }

    public final void play() {
        this.player.play();
    }

    public final void prepare(String uri, boolean playWhenReady) {
        l.g(uri, "uri");
        this.player.r(C7059w.c(uri));
        this.player.setPlayWhenReady(playWhenReady);
        this.player.prepare();
    }

    public final void release() {
        this.player.release();
    }

    public final void removeListener(F.c listener) {
        l.g(listener, "listener");
        this.player.m(listener);
    }

    public final void reset() {
        this.player.stop();
        this.player.l();
    }

    public final void seekTo(long position) {
        this.player.seekTo(position);
    }

    public final void setMaxVideoSize(int width, int height) {
        ExoPlayer exoPlayer = this.player;
        exoPlayer.M(exoPlayer.H().a().g(width, height).b());
    }

    public final void setRepeatMode(int mode) {
        this.player.setRepeatMode(mode);
    }

    public final void setVideoOutputSurface(Surface surface) {
        this.player.setVideoSurface(surface);
    }

    public final void stop() {
        this.player.stop();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public SimpleMediaPlayerController() {
        MediaPlayerContext mediaPlayerContextCreatePlayerContext = MediaPlayerContextFactory.createPlayerContext();
        l.f(mediaPlayerContextCreatePlayerContext, "createPlayerContext(...)");
        this(mediaPlayerContextCreatePlayerContext);
    }
}
