package com.apple.android.music.playback.controller;

import android.content.Context;
import android.view.Surface;
import androidx.media3.exoplayer.C9200c;
import androidx.media3.exoplayer.ExoPlayer;
import bi.C10083v;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.playback.player.MediaPlayerContext;
import com.apple.android.music.playback.player.MediaPlayerContextFactory;
import com.apple.android.music.playback.queue.LookupType;
import com.google.android.exoplayer2.database.ExoDatabaseProvider;
import java.io.File;
import java.util.Comparator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p025B3.C0231c;
import p047C3.C0519d0;
import p091E3.C0996b;
import p112F3.C1255m;
import p112F3.C1258p;
import p112F3.C1261s;
import p133G3.C1488c;
import p133G3.C1500o;
import p133G3.C1503r;
import p360R3.C4991n;
import p413Tf.InterfaceC6476r;
import p434Uf.AbstractC6765E;
import p521Z3.C8197k;
import p987z3.AbstractC25712M;
import p987z3.C25703D;
import p987z3.C25704E;
import p987z3.C25715P;
import p987z3.C25716Q;
import p987z3.C25721W;
import p987z3.C25727f;
import p987z3.C25736o;
import p987z3.C25739r;
import p987z3.C25744w;
import p987z3.C25746y;
import p987z3.C25747z;
import p987z3.InterfaceC25705F;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000[\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\b\n*\u0001>\b\u0007\u0018\u0000 F2\u00020\u0001:\u0001FB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\t\b\u0016¢\u0006\u0004\b\u0004\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\u0006J\u001d\u0010\u0010\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\n¢\u0006\u0004\b\u0012\u0010\u0006J\r\u0010\u0013\u001a\u00020\n¢\u0006\u0004\b\u0013\u0010\u0006J\r\u0010\u0014\u001a\u00020\n¢\u0006\u0004\b\u0014\u0010\u0006J\r\u0010\u0015\u001a\u00020\n¢\u0006\u0004\b\u0015\u0010\u0006J\r\u0010\u0016\u001a\u00020\n¢\u0006\u0004\b\u0016\u0010\u0006J\r\u0010\u0017\u001a\u00020\u000e¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001a\u0010\u001bJ\r\u0010\u001c\u001a\u00020\u0019¢\u0006\u0004\b\u001c\u0010\u001bJ\u0015\u0010\u001e\u001a\u00020\n2\u0006\u0010\u001d\u001a\u00020\u0019¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010\"\u001a\u00020\n2\b\u0010!\u001a\u0004\u0018\u00010 ¢\u0006\u0004\b\"\u0010#J\u001d\u0010'\u001a\u00020\n2\u0006\u0010%\u001a\u00020$2\u0006\u0010&\u001a\u00020$¢\u0006\u0004\b'\u0010(J\r\u0010)\u001a\u00020$¢\u0006\u0004\b)\u0010*J\u0015\u0010,\u001a\u00020\n2\u0006\u0010+\u001a\u00020$¢\u0006\u0004\b,\u0010-J\u0015\u0010/\u001a\u00020\n2\u0006\u0010.\u001a\u00020\u000e¢\u0006\u0004\b/\u00100J\u0015\u00101\u001a\u00020\n2\u0006\u0010.\u001a\u00020\u000e¢\u0006\u0004\b1\u00100J\u0015\u00104\u001a\u00020\n2\u0006\u00103\u001a\u000202¢\u0006\u0004\b4\u00105J\u0015\u00106\u001a\u00020\n2\u0006\u00103\u001a\u000202¢\u0006\u0004\b6\u00105R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u00107\u001a\u0004\b8\u00109R\u0014\u0010=\u001a\u00020:8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010<R\u0014\u0010?\u001a\u00020>8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010@R\u0014\u0010A\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010BR\u0016\u0010C\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u0010DR\u0016\u0010E\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010D¨\u0006G"}, m26487d2 = {"Lcom/apple/android/music/playback/controller/SimpleMediaPlayerController;", "", "Lcom/apple/android/music/playback/player/MediaPlayerContext;", "playerContext", "<init>", "(Lcom/apple/android/music/playback/player/MediaPlayerContext;)V", "()V", "Landroidx/media3/exoplayer/ExoPlayer;", "createPlayer", "()Landroidx/media3/exoplayer/ExoPlayer;", "", "updateTrackSelectionParams", "", "uri", "", "playWhenReady", "prepare", "(Ljava/lang/String;Z)V", LookupType.PLAYBACK, "pause", "stop", "reset", "release", "isPlaying", "()Z", "", "getCurrentPosition", "()J", "getDuration", "position", "seekTo", "(J)V", "Landroid/view/Surface;", "surface", "setVideoOutputSurface", "(Landroid/view/Surface;)V", "", "width", "height", "setMaxVideoSize", "(II)V", "getRepeatMode", "()I", "mode", "setRepeatMode", "(I)V", "enable", "enableVideoTrack", "(Z)V", "enableAudioTrack", "Lz3/F$c;", "listener", "addListener", "(Lz3/F$c;)V", "removeListener", "Lcom/apple/android/music/playback/player/MediaPlayerContext;", "getPlayerContext", "()Lcom/apple/android/music/playback/player/MediaPlayerContext;", "LG3/r;", "cache$1", "LG3/r;", "cache", "com/apple/android/music/playback/controller/SimpleMediaPlayerController$tracksChangedListener$1", "tracksChangedListener", "Lcom/apple/android/music/playback/controller/SimpleMediaPlayerController$tracksChangedListener$1;", "player", "Landroidx/media3/exoplayer/ExoPlayer;", "enableVideo", "Z", "enableAudio", "Companion", "SV_MediaPlayback_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class SimpleMediaPlayerController {
    private static final long MAX_CACHE_SIZE = 104857600;
    private static volatile C1503r cache;
    private static volatile C0996b databaseProvider;

    /* JADX INFO: renamed from: cache$1, reason: from kotlin metadata */
    private final C1503r cache;
    private boolean enableAudio;
    private boolean enableVideo;
    private final ExoPlayer player;
    private final MediaPlayerContext playerContext;
    private final SimpleMediaPlayerController$tracksChangedListener$1 tracksChangedListener;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String TAG = "SimpleMediaPlayerController";

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\rR\u001c\u0010\u0010\u001a\n \u000f*\u0004\u0018\u00010\u000e0\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0018\u0010\u0017\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, m26487d2 = {"Lcom/apple/android/music/playback/controller/SimpleMediaPlayerController$Companion;", "", "<init>", "()V", "Landroid/content/Context;", "context", "LE3/b;", "getDatabaseProvider", "(Landroid/content/Context;)LE3/b;", "Lcom/apple/android/music/playback/player/MediaPlayerContext;", "playerContext", "LG3/r;", "getCache", "(Lcom/apple/android/music/playback/player/MediaPlayerContext;)LG3/r;", "", "kotlin.jvm.PlatformType", "TAG", "Ljava/lang/String;", "", "MAX_CACHE_SIZE", "J", "databaseProvider", "LE3/b;", "cache", "LG3/r;", "SV_MediaPlayback_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final C1503r getCache(MediaPlayerContext playerContext) {
            C1503r c1503r;
            C1503r c1503r2 = SimpleMediaPlayerController.cache;
            if (c1503r2 != null) {
                return c1503r2;
            }
            synchronized (this) {
                try {
                    c1503r = SimpleMediaPlayerController.cache;
                    if (c1503r == null) {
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
                        C19981l.m26524f(applicationContext, "getApplicationContext(...)");
                        c1503r = new C1503r(file, new C1500o(), companion.getDatabaseProvider(applicationContext));
                        SimpleMediaPlayerController.cache = c1503r;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return c1503r;
        }

        private final C0996b getDatabaseProvider(Context context) {
            C0996b c0996b;
            C0996b c0996b2 = SimpleMediaPlayerController.databaseProvider;
            if (c0996b2 != null) {
                return c0996b2;
            }
            synchronized (this) {
                c0996b = SimpleMediaPlayerController.databaseProvider;
                if (c0996b == null) {
                    c0996b = new C0996b(context.getApplicationContext(), ExoDatabaseProvider.DATABASE_NAME, null, 1);
                    SimpleMediaPlayerController.databaseProvider = c0996b;
                }
            }
            return c0996b;
        }

        private Companion() {
        }
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [com.apple.android.music.playback.controller.SimpleMediaPlayerController$tracksChangedListener$1] */
    public SimpleMediaPlayerController(MediaPlayerContext playerContext) {
        C19981l.m26525g(playerContext, "playerContext");
        this.playerContext = playerContext;
        this.cache = INSTANCE.getCache(playerContext);
        this.tracksChangedListener = new InterfaceC25705F.c() { // from class: com.apple.android.music.playback.controller.SimpleMediaPlayerController$tracksChangedListener$1
            @Override // p987z3.InterfaceC25705F.c
            public /* bridge */ /* synthetic */ void onCues(C0231c c0231c) {
            }

            @Override // p987z3.InterfaceC25705F.c
            @Deprecated
            public /* bridge */ /* synthetic */ void onPositionDiscontinuity(int i10) {
            }

            @Override // p987z3.InterfaceC25705F.c
            public void onTracksChanged(C25716Q tracks) {
                C19981l.m26525g(tracks, "tracks");
                AbstractC6765E<C25716Q.a> abstractC6765E = tracks.f88602a;
                if (abstractC6765E.isEmpty()) {
                    return;
                }
                String unused = SimpleMediaPlayerController.TAG;
                for (C25716Q.a aVar : C10083v.m14418E0(abstractC6765E, new Comparator() { // from class: com.apple.android.music.playback.controller.SimpleMediaPlayerController$tracksChangedListener$1$onTracksChanged$$inlined$sortedBy$1
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // java.util.Comparator
                    public final int compare(T t9, T t10) {
                        return C13017o.m16732g(Integer.valueOf(((C25716Q.a) t9).f88608b.f88474c), Integer.valueOf(((C25716Q.a) t10).f88608b.f88474c));
                    }
                })) {
                    String unused2 = SimpleMediaPlayerController.TAG;
                    C0519d0.m959D(aVar.f88608b.f88474c);
                    for (int i10 = 0; i10 < aVar.f88607a; i10++) {
                        C25739r c25739r = aVar.f88608b.f88475d[i10];
                        C19981l.m26524f(c25739r, "getTrackFormat(...)");
                        boolean z10 = aVar.f88611e[i10];
                        int i11 = aVar.f88610d[i10];
                        String unused3 = SimpleMediaPlayerController.TAG;
                        C25739r.m32154c(c25739r);
                    }
                }
            }

            @Override // p987z3.InterfaceC25705F.c
            @Deprecated
            public /* bridge */ /* synthetic */ void onCues(List list) {
            }

            @Override // p987z3.InterfaceC25705F.c
            public /* bridge */ /* synthetic */ void onPositionDiscontinuity(InterfaceC25705F.d dVar, InterfaceC25705F.d dVar2, int i10) {
            }

            @Override // p987z3.InterfaceC25705F.c
            public /* bridge */ /* synthetic */ void onRenderedFirstFrame() {
            }

            @Override // p987z3.InterfaceC25705F.c
            public /* bridge */ /* synthetic */ void onAudioAttributesChanged(C25727f c25727f) {
            }

            @Override // p987z3.InterfaceC25705F.c
            public /* bridge */ /* synthetic */ void onAudioSessionIdChanged(int i10) {
            }

            @Override // p987z3.InterfaceC25705F.c
            public /* bridge */ /* synthetic */ void onAvailableCommandsChanged(InterfaceC25705F.a aVar) {
            }

            @Override // p987z3.InterfaceC25705F.c
            public /* bridge */ /* synthetic */ void onDeviceInfoChanged(C25736o c25736o) {
            }

            @Override // p987z3.InterfaceC25705F.c
            public /* bridge */ /* synthetic */ void onIsLoadingChanged(boolean z10) {
            }

            @Override // p987z3.InterfaceC25705F.c
            public /* bridge */ /* synthetic */ void onIsPlayingChanged(boolean z10) {
            }

            @Override // p987z3.InterfaceC25705F.c
            @Deprecated
            public /* bridge */ /* synthetic */ void onLoadingChanged(boolean z10) {
            }

            @Override // p987z3.InterfaceC25705F.c
            public /* bridge */ /* synthetic */ void onMaxSeekToPreviousPositionChanged(long j10) {
            }

            @Override // p987z3.InterfaceC25705F.c
            public /* bridge */ /* synthetic */ void onMediaMetadataChanged(C25746y c25746y) {
            }

            @Override // p987z3.InterfaceC25705F.c
            public /* bridge */ /* synthetic */ void onMetadata(C25747z c25747z) {
            }

            @Override // p987z3.InterfaceC25705F.c
            public /* bridge */ /* synthetic */ void onPlaybackParametersChanged(C25704E c25704e) {
            }

            @Override // p987z3.InterfaceC25705F.c
            public /* bridge */ /* synthetic */ void onPlaybackStateChanged(int i10) {
            }

            @Override // p987z3.InterfaceC25705F.c
            public /* bridge */ /* synthetic */ void onPlaybackSuppressionReasonChanged(int i10) {
            }

            @Override // p987z3.InterfaceC25705F.c
            public /* bridge */ /* synthetic */ void onPlayerError(C25703D c25703d) {
            }

            @Override // p987z3.InterfaceC25705F.c
            public /* bridge */ /* synthetic */ void onPlayerErrorChanged(C25703D c25703d) {
            }

            @Override // p987z3.InterfaceC25705F.c
            public /* bridge */ /* synthetic */ void onPlaylistMetadataChanged(C25746y c25746y) {
            }

            @Override // p987z3.InterfaceC25705F.c
            public /* bridge */ /* synthetic */ void onRepeatModeChanged(int i10) {
            }

            @Override // p987z3.InterfaceC25705F.c
            public /* bridge */ /* synthetic */ void onSeekBackIncrementChanged(long j10) {
            }

            @Override // p987z3.InterfaceC25705F.c
            public /* bridge */ /* synthetic */ void onSeekForwardIncrementChanged(long j10) {
            }

            @Override // p987z3.InterfaceC25705F.c
            public /* bridge */ /* synthetic */ void onShuffleModeEnabledChanged(boolean z10) {
            }

            @Override // p987z3.InterfaceC25705F.c
            public /* bridge */ /* synthetic */ void onSkipSilenceEnabledChanged(boolean z10) {
            }

            @Override // p987z3.InterfaceC25705F.c
            public /* bridge */ /* synthetic */ void onTrackSelectionParametersChanged(C25715P c25715p) {
            }

            @Override // p987z3.InterfaceC25705F.c
            public /* bridge */ /* synthetic */ void onVideoSizeChanged(C25721W c25721w) {
            }

            @Override // p987z3.InterfaceC25705F.c
            public /* bridge */ /* synthetic */ void onVolumeChanged(float f10) {
            }

            @Override // p987z3.InterfaceC25705F.c
            public /* bridge */ /* synthetic */ void onDeviceVolumeChanged(int i10, boolean z10) {
            }

            @Override // p987z3.InterfaceC25705F.c
            public /* bridge */ /* synthetic */ void onEvents(InterfaceC25705F interfaceC25705F, InterfaceC25705F.b bVar) {
            }

            @Override // p987z3.InterfaceC25705F.c
            public /* bridge */ /* synthetic */ void onMediaItemTransition(C25744w c25744w, int i10) {
            }

            @Override // p987z3.InterfaceC25705F.c
            public /* bridge */ /* synthetic */ void onPlayWhenReadyChanged(boolean z10, int i10) {
            }

            @Override // p987z3.InterfaceC25705F.c
            @Deprecated
            public /* bridge */ /* synthetic */ void onPlayerStateChanged(boolean z10, int i10) {
            }

            @Override // p987z3.InterfaceC25705F.c
            public /* bridge */ /* synthetic */ void onSurfaceSizeChanged(int i10, int i11) {
            }

            @Override // p987z3.InterfaceC25705F.c
            public /* bridge */ /* synthetic */ void onTimelineChanged(AbstractC25712M abstractC25712M, int i10) {
            }
        };
        this.player = createPlayer();
        this.enableVideo = true;
        this.enableAudio = true;
    }

    private final ExoPlayer createPlayer() {
        C1258p.a aVar = new C1258p.a();
        C1488c.a aVar2 = new C1488c.a();
        aVar2.f4593b = new C1261s.a();
        aVar2.f4592a = this.cache;
        aVar2.f4594c = aVar;
        aVar2.f4595d = 2;
        ExoPlayer.C9196b c9196b = new ExoPlayer.C9196b(this.playerContext.getApplicationContext());
        final C4991n c4991n = new C4991n(aVar2, new C8197k());
        C1255m.m2211y(!c9196b.f32080A);
        c9196b.f32086d = new InterfaceC6476r() { // from class: I3.l
            @Override // p413Tf.InterfaceC6476r
            public final Object get() {
                return c4991n;
            }
        };
        C1255m.m2211y(!c9196b.f32080A);
        c9196b.f32080A = true;
        C9200c c9200c = new C9200c(c9196b);
        c9200c.mo4094Y(this.tracksChangedListener);
        return c9200c;
    }

    private final void updateTrackSelectionParams() {
        ExoPlayer exoPlayer = this.player;
        exoPlayer.mo4082M(exoPlayer.mo4077H().mo8944a().mo8951h(2, !this.enableVideo).mo8951h(1, !this.enableAudio).mo8947b());
    }

    public final void addListener(InterfaceC25705F.c listener) {
        C19981l.m26525g(listener, "listener");
        this.player.mo4094Y(listener);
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
        C19981l.m26525g(uri, "uri");
        this.player.mo4129r(C25744w.m32160c(uri));
        this.player.setPlayWhenReady(playWhenReady);
        this.player.prepare();
    }

    public final void release() {
        this.player.release();
    }

    public final void removeListener(InterfaceC25705F.c listener) {
        C19981l.m26525g(listener, "listener");
        this.player.mo4120m(listener);
    }

    public final void reset() {
        this.player.stop();
        this.player.mo4118l();
    }

    public final void seekTo(long position) {
        this.player.seekTo(position);
    }

    public final void setMaxVideoSize(int width, int height) {
        ExoPlayer exoPlayer = this.player;
        exoPlayer.mo4082M(exoPlayer.mo4077H().mo8944a().mo8950g(width, height).mo8947b());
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
        C19981l.m26524f(mediaPlayerContextCreatePlayerContext, "createPlayerContext(...)");
        this(mediaPlayerContextCreatePlayerContext);
    }
}
