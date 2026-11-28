package com.apple.android.music.playback.player.cache;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u00172\u00020\u0001:\u0003\u0018\u0019\u0017B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u001a"}, d2 = {"Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager;", "", "Lcom/apple/android/music/playback/player/MediaPlayerContext;", "playerContext", "Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager$UpdatedListener;", "updateListener", "<init>", "(Lcom/apple/android/music/playback/player/MediaPlayerContext;Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager$UpdatedListener;)V", "Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager$Listener;", "listener", "Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager$Listener;", "Lcom/apple/android/music/playback/player/cache/MediaAssetCacheControl;", "cacheControl", "Lcom/apple/android/music/playback/player/cache/MediaAssetCacheControl;", "Lcom/apple/android/music/playback/player/cache/MediaAssetCache;", "mediaAssetCache", "Lcom/apple/android/music/playback/player/cache/MediaAssetCache;", "Lcom/apple/android/music/playback/player/cache/hls/MediaHlsAssetCache;", "mediaHlsAssetCache", "Lcom/apple/android/music/playback/player/cache/hls/MediaHlsAssetCache;", "LNj/r0;", "scanJob", "LNj/r0;", "Companion", "Listener", "UpdatedListener", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MediaAssetCacheManager {
    public static final com.apple.android.music.playback.player.cache.MediaAssetCacheManager.Companion Companion = null;
    public static final java.lang.String FILE_INFO_EXTENSION = ".nfo";
    public static final java.lang.String FILE_MP4_EXTENSION = ".mp4";
    public static final long FULLY_DOWNLOADED = -1;
    private static final java.lang.String TAG = "MediaAssetCacheManager";
    private static volatile com.apple.android.music.playback.player.cache.MediaAssetCacheManager instance;
    private final com.apple.android.music.playback.player.cache.MediaAssetCacheControl cacheControl;
    private final com.apple.android.music.playback.player.cache.MediaAssetCacheManager.Listener listener;
    private final com.apple.android.music.playback.player.cache.MediaAssetCache mediaAssetCache;
    private final com.apple.android.music.playback.player.cache.hls.MediaHlsAssetCache mediaHlsAssetCache;
    private Nj.InterfaceC1721r0 scanJob;


    /* JADX INFO: renamed from: com.apple.android.music.playback.player.cache.MediaAssetCacheManager$2, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
    @p150gi.e(c = "com.apple.android.music.playback.player.cache.MediaAssetCacheManager$2", f = "MediaAssetCacheManager.kt", l = {}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
        private /* synthetic */ java.lang.Object L$0;
        int label;
        final /* synthetic */ com.apple.android.music.playback.player.cache.MediaAssetCacheManager this$0;

        /* JADX INFO: renamed from: com.apple.android.music.playback.player.cache.MediaAssetCacheManager$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: MusicApp */
        @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
        @p150gi.e(c = "com.apple.android.music.playback.player.cache.MediaAssetCacheManager$2$1", f = "MediaAssetCacheManager.kt", l = {}, m = "invokeSuspend")
        public static final class AnonymousClass1 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
            int label;
            final /* synthetic */ com.apple.android.music.playback.player.cache.MediaAssetCacheManager this$0;

            public AnonymousClass1(com.apple.android.music.playback.player.cache.MediaAssetCacheManager r1, kotlin.coroutines.Continuation<? super com.apple.android.music.playback.player.cache.MediaAssetCacheManager.AnonymousClass2.AnonymousClass1> r2) {
                    r0 = this;
                    r0.this$0 = r1
                    r1 = 2
                    r0.<init>(r1, r2)
                    return
            }

            @Override // p150gi.a
            public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                    r0 = this;
                    com.apple.android.music.playback.player.cache.MediaAssetCacheManager$2$1 r1 = new com.apple.android.music.playback.player.cache.MediaAssetCacheManager$2$1
                    com.apple.android.music.playback.player.cache.MediaAssetCacheManager r0 = r0.this$0
                    r1.<init>(r0, r2)
                    return r1
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final java.lang.Object invoke2(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                    r0 = this;
                    kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                    com.apple.android.music.playback.player.cache.MediaAssetCacheManager$2$1 r0 = (com.apple.android.music.playback.player.cache.MediaAssetCacheManager.AnonymousClass2.AnonymousClass1) r0
                    kotlin.Unit r1 = kotlin.Unit.f62964a
                    java.lang.Object r0 = r0.invokeSuspend(r1)
                    return r0
            }

            @Override // p308oi.p
            public /* bridge */ /* synthetic */ java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                    r0 = this;
                    Nj.G r1 = (Nj.G) r1
                    kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                    java.lang.Object r0 = r0.invoke2(r1, r2)
                    return r0
            }

            @Override // p150gi.a
            public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                    r1 = this;
                    fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                    int r0 = r1.label
                    if (r0 != 0) goto L15
                    p020ai.r.b(r2)
                    com.apple.android.music.playback.player.cache.MediaAssetCacheManager r1 = r1.this$0
                    com.apple.android.music.playback.player.cache.hls.MediaHlsAssetCache r1 = com.apple.android.music.playback.player.cache.MediaAssetCacheManager.access$getMediaHlsAssetCache$p(r1)
                    r1.scanAssets()
                    kotlin.Unit r1 = kotlin.Unit.f62964a
                    return r1
                L15:
                    java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                    java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
                    r1.<init>(r2)
                    throw r1
            }
        }

        /* JADX INFO: renamed from: com.apple.android.music.playback.player.cache.MediaAssetCacheManager$2$2, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
        @p150gi.e(c = "com.apple.android.music.playback.player.cache.MediaAssetCacheManager$2$2", f = "MediaAssetCacheManager.kt", l = {}, m = "invokeSuspend")
        public static final class C05482 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
            int label;
            final /* synthetic */ com.apple.android.music.playback.player.cache.MediaAssetCacheManager this$0;

            public C05482(com.apple.android.music.playback.player.cache.MediaAssetCacheManager r1, kotlin.coroutines.Continuation<? super com.apple.android.music.playback.player.cache.MediaAssetCacheManager.AnonymousClass2.C05482> r2) {
                    r0 = this;
                    r0.this$0 = r1
                    r1 = 2
                    r0.<init>(r1, r2)
                    return
            }

            @Override // p150gi.a
            public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                    r0 = this;
                    com.apple.android.music.playback.player.cache.MediaAssetCacheManager$2$2 r1 = new com.apple.android.music.playback.player.cache.MediaAssetCacheManager$2$2
                    com.apple.android.music.playback.player.cache.MediaAssetCacheManager r0 = r0.this$0
                    r1.<init>(r0, r2)
                    return r1
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final java.lang.Object invoke2(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                    r0 = this;
                    kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                    com.apple.android.music.playback.player.cache.MediaAssetCacheManager$2$2 r0 = (com.apple.android.music.playback.player.cache.MediaAssetCacheManager.AnonymousClass2.C05482) r0
                    kotlin.Unit r1 = kotlin.Unit.f62964a
                    java.lang.Object r0 = r0.invokeSuspend(r1)
                    return r0
            }

            @Override // p308oi.p
            public /* bridge */ /* synthetic */ java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                    r0 = this;
                    Nj.G r1 = (Nj.G) r1
                    kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                    java.lang.Object r0 = r0.invoke2(r1, r2)
                    return r0
            }

            @Override // p150gi.a
            public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                    r1 = this;
                    fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                    int r0 = r1.label
                    if (r0 != 0) goto L15
                    p020ai.r.b(r2)
                    com.apple.android.music.playback.player.cache.MediaAssetCacheManager r1 = r1.this$0
                    com.apple.android.music.playback.player.cache.MediaAssetCache r1 = com.apple.android.music.playback.player.cache.MediaAssetCacheManager.access$getMediaAssetCache$p(r1)
                    r1.scanAssets()
                    kotlin.Unit r1 = kotlin.Unit.f62964a
                    return r1
                L15:
                    java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                    java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
                    r1.<init>(r2)
                    throw r1
            }
        }

        public AnonymousClass2(com.apple.android.music.playback.player.cache.MediaAssetCacheManager r1, kotlin.coroutines.Continuation<? super com.apple.android.music.playback.player.cache.MediaAssetCacheManager.AnonymousClass2> r2) {
                r0 = this;
                r0.this$0 = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                com.apple.android.music.playback.player.cache.MediaAssetCacheManager$2 r0 = new com.apple.android.music.playback.player.cache.MediaAssetCacheManager$2
                com.apple.android.music.playback.player.cache.MediaAssetCacheManager r1 = r1.this$0
                r0.<init>(r1, r3)
                r0.L$0 = r2
                return r0
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final java.lang.Object invoke2(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.playback.player.cache.MediaAssetCacheManager$2 r0 = (com.apple.android.music.playback.player.cache.MediaAssetCacheManager.AnonymousClass2) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p308oi.p
        public /* bridge */ /* synthetic */ java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                java.lang.Object r0 = r0.invoke2(r1, r2)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                r3 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r0 = r3.label
                if (r0 != 0) goto L26
                p020ai.r.b(r4)
                java.lang.Object r4 = r3.L$0
                Nj.G r4 = (Nj.G) r4
                com.apple.android.music.playback.player.cache.MediaAssetCacheManager$2$1 r0 = new com.apple.android.music.playback.player.cache.MediaAssetCacheManager$2$1
                com.apple.android.music.playback.player.cache.MediaAssetCacheManager r1 = r3.this$0
                r2 = 0
                r0.<init>(r1, r2)
                r1 = 3
                Nj.C1699g.c(r4, r2, r2, r0, r1)
                com.apple.android.music.playback.player.cache.MediaAssetCacheManager$2$2 r0 = new com.apple.android.music.playback.player.cache.MediaAssetCacheManager$2$2
                com.apple.android.music.playback.player.cache.MediaAssetCacheManager r3 = r3.this$0
                r0.<init>(r3, r2)
                Nj.C1699g.c(r4, r2, r2, r0, r1)
                kotlin.Unit r3 = kotlin.Unit.f62964a
                return r3
            L26:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                r3.<init>(r4)
                throw r3
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011J\u0006\u0010\u0012\u001a\u00020\rJ\u000e\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0007J\u0016\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u0005J\u000e\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u0007J\u0016\u0010\u0019\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u0018J\u0010\u0010\u001b\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0007H\u0007J\u0010\u0010\u001c\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0007H\u0007J&\u0010\u001d\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u001e\u001a\u00020\u00052\u0006\u0010\u001f\u001a\u00020\u00072\u0006\u0010 \u001a\u00020\u0007J.\u0010!\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u001e\u001a\u00020\u00052\u0006\u0010\u001f\u001a\u00020\u00072\u0006\u0010 \u001a\u00020\u00072\u0006\u0010\"\u001a\u00020\u0014J\u0018\u0010#\u001a\u0004\u0018\u00010$2\u0006\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u001e\u001a\u00020\u0005J\u0010\u0010%\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0015\u001a\u00020\u0007J\u0010\u0010&\u001a\u0004\u0018\u00010\u00052\u0006\u0010'\u001a\u00020(J$\u0010)\u001a\u0004\u0018\u00010(2\u0006\u0010\u0015\u001a\u00020\u00072\u0006\u0010*\u001a\u00020+2\b\u0010,\u001a\u0004\u0018\u00010\u0005H\u0007J\u0012\u0010-\u001a\u0004\u0018\u00010(2\u0006\u0010\u0015\u001a\u00020\u0007H\u0007J\u0012\u0010.\u001a\u0004\u0018\u00010$2\u0006\u0010/\u001a\u00020\u0005H\u0007J\u000e\u00100\u001a\u00020\r2\u0006\u0010/\u001a\u00020\u0005J\u0018\u00101\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00072\u0006\u00102\u001a\u00020+H\u0007J\u000e\u00101\u001a\u00020\u00142\u0006\u0010/\u001a\u00020\u0005J\u000e\u00103\u001a\u00020\r2\u0006\u0010/\u001a\u00020\u0005J \u00104\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u00072\u0006\u00105\u001a\u00020+2\b\u00106\u001a\u0004\u0018\u00010\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u00067"}, d2 = {"Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager$Companion;", "", "<init>", "()V", "TAG", "", "FULLY_DOWNLOADED", "", "FILE_MP4_EXTENSION", "FILE_INFO_EXTENSION", "instance", "Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager;", "initialize", "", "context", "Lcom/apple/android/music/playback/player/MediaPlayerContext;", "listener", "Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager$UpdatedListener;", "release", "removeAsset", "", "playbackStoreId", "flavor", "getHlsAssetData", "Lcom/apple/android/music/playback/player/cache/hls/MediaHlsAssetData;", "setHlsAssetData", "assetData", "isAssetCached", "hasFullHlsAsset", "isHlsChunkCached", "fileName", "byteStart", "byteEnd", "setHlsChunkCached", "reset", "getHlsAssetFile", "Ljava/io/File;", "getHlsAssetName", "addAssetInfo", "assetInfo", "Lcom/apple/android/music/playback/model/MediaAssetInfo;", "getAssetInfo", "protectionType", "", "minimumFlavorType", "getHlsAssetInfo", "getAssetFile", "key", "setAssetFullyCached", "hasFullAsset", "endpointType", "invalidateCache", "getCacheKey", "assetProtectionType", "assetFlavor", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

        public final java.lang.String addAssetInfo(com.apple.android.music.playback.model.MediaAssetInfo r1) {
                r0 = this;
                java.lang.String r0 = "assetInfo"
                kotlin.jvm.internal.l.g(r1, r0)
                com.apple.android.music.playback.player.cache.MediaAssetCacheManager r0 = com.apple.android.music.playback.player.cache.MediaAssetCacheManager.access$getInstance$cp()
                if (r0 == 0) goto L16
                com.apple.android.music.playback.player.cache.MediaAssetCache r0 = com.apple.android.music.playback.player.cache.MediaAssetCacheManager.access$getMediaAssetCache$p(r0)
                if (r0 == 0) goto L16
                java.lang.String r0 = r0.addEntry(r1)
                return r0
            L16:
                r0 = 0
                return r0
        }

        public final java.io.File getAssetFile(java.lang.String r1) {
                r0 = this;
                java.lang.String r0 = "key"
                kotlin.jvm.internal.l.g(r1, r0)
                com.apple.android.music.playback.player.cache.MediaAssetCacheManager r0 = com.apple.android.music.playback.player.cache.MediaAssetCacheManager.access$getInstance$cp()
                if (r0 == 0) goto L16
                com.apple.android.music.playback.player.cache.MediaAssetCache r0 = com.apple.android.music.playback.player.cache.MediaAssetCacheManager.access$getMediaAssetCache$p(r0)
                if (r0 == 0) goto L16
                java.io.File r0 = r0.getAssetFile(r1)
                return r0
            L16:
                r0 = 0
                return r0
        }

        public final com.apple.android.music.playback.model.MediaAssetInfo getAssetInfo(long r1, int r3, java.lang.String r4) {
                r0 = this;
                com.apple.android.music.playback.player.cache.MediaAssetCacheManager r0 = com.apple.android.music.playback.player.cache.MediaAssetCacheManager.access$getInstance$cp()
                if (r0 == 0) goto L11
                com.apple.android.music.playback.player.cache.MediaAssetCache r0 = com.apple.android.music.playback.player.cache.MediaAssetCacheManager.access$getMediaAssetCache$p(r0)
                if (r0 == 0) goto L11
                com.apple.android.music.playback.model.MediaAssetInfo r0 = r0.getAssetInfo(r1, r3, r4)
                return r0
            L11:
                r0 = 0
                return r0
        }

        public final java.lang.String getCacheKey(long r1, int r3, java.lang.String r4) {
                r0 = this;
                java.lang.String r0 = com.apple.android.music.playback.player.cache.MediaAssetCache.cacheKey(r1, r3, r4)
                java.lang.String r1 = "cacheKey(...)"
                kotlin.jvm.internal.l.f(r0, r1)
                return r0
        }

        public final com.apple.android.music.playback.player.cache.hls.MediaHlsAssetData getHlsAssetData(long r11) {
                r10 = this;
                com.apple.android.music.playback.player.cache.MediaAssetCacheManager r10 = com.apple.android.music.playback.player.cache.MediaAssetCacheManager.access$getInstance$cp()
                if (r10 == 0) goto L14
                com.apple.android.music.playback.player.cache.hls.MediaHlsAssetCache r10 = com.apple.android.music.playback.player.cache.MediaAssetCacheManager.access$getMediaHlsAssetCache$p(r10)
                if (r10 == 0) goto L14
                com.apple.android.music.playback.player.cache.hls.MediaHlsAssetData r10 = r10.getAssetData(r11)
                if (r10 != 0) goto L13
                goto L14
            L13:
                return r10
            L14:
                com.apple.android.music.playback.player.cache.hls.MediaHlsAssetData r0 = new com.apple.android.music.playback.player.cache.hls.MediaHlsAssetData
                r8 = 127(0x7f, float:1.78E-43)
                r9 = 0
                r1 = 0
                r2 = 0
                r3 = 0
                r4 = 0
                r5 = 0
                r6 = 0
                r7 = 0
                r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9)
                return r0
        }

        public final java.io.File getHlsAssetFile(long r1, java.lang.String r3) {
                r0 = this;
                java.lang.String r0 = "fileName"
                kotlin.jvm.internal.l.g(r3, r0)
                com.apple.android.music.playback.player.cache.MediaAssetCacheManager r0 = com.apple.android.music.playback.player.cache.MediaAssetCacheManager.access$getInstance$cp()
                if (r0 == 0) goto L16
                com.apple.android.music.playback.player.cache.hls.MediaHlsAssetCache r0 = com.apple.android.music.playback.player.cache.MediaAssetCacheManager.access$getMediaHlsAssetCache$p(r0)
                if (r0 == 0) goto L16
                java.io.File r0 = r0.getAssetFile(r1, r3)
                return r0
            L16:
                r0 = 0
                return r0
        }

        public final com.apple.android.music.playback.model.MediaAssetInfo getHlsAssetInfo(long r13) {
                r12 = this;
                r1 = 0
                com.apple.android.music.playback.player.cache.hls.MediaHlsAssetData r0 = r12.getHlsAssetData(r13)     // Catch: java.lang.Exception -> L4f
                r0.isValid()     // Catch: java.lang.Exception -> L4f
                r0.toString()     // Catch: java.lang.Exception -> L4f
                boolean r2 = r0.isValid()     // Catch: java.lang.Exception -> L4f
                if (r2 == 0) goto L54
                com.apple.android.music.playback.model.MediaAssetInfo r3 = new com.apple.android.music.playback.model.MediaAssetInfo     // Catch: java.lang.Exception -> L4f
                long r6 = r0.getAdamIdLong()     // Catch: java.lang.Exception -> L4f
                java.lang.String r8 = "HLS"
                int r9 = r0.getEndpointType()     // Catch: java.lang.Exception -> L4f
                com.apple.android.music.playback.model.MediaAssetInfo$MediaAssetInfoType r11 = com.apple.android.music.playback.model.MediaAssetInfo.MediaAssetInfoType.HLS_FAST_PATH     // Catch: java.lang.Exception -> L4f
                r10 = 7
                r4 = r13
                r3.<init>(r4, r6, r8, r9, r10, r11)     // Catch: java.lang.Exception -> L4f
                java.lang.String r13 = r0.getKeyCertUrl()     // Catch: java.lang.Exception -> L4f
                r3.setKeyCertUrl(r13)     // Catch: java.lang.Exception -> L4f
                java.lang.String r13 = r0.getKeyServerUrl()     // Catch: java.lang.Exception -> L4f
                r3.setKeyServerUrl(r13)     // Catch: java.lang.Exception -> L4f
                java.lang.String r13 = r0.getKeyServerProtocolType()     // Catch: java.lang.Exception -> L4f
                r3.setKeyServerProtocolType(r13)     // Catch: java.lang.Exception -> L4f
                java.lang.String r13 = r0.getManifest()     // Catch: java.lang.Exception -> L4f
                r3.setDownloadUrl(r13)     // Catch: java.lang.Exception -> L4f
                java.lang.String r12 = r12.getHlsAssetName(r4)     // Catch: java.lang.Exception -> L4f
                r3.setAssetDownloadName(r12)     // Catch: java.lang.Exception -> L4f
                java.lang.String r12 = r3.getAssetDownloadName()     // Catch: java.lang.Exception -> L4f
                if (r12 != 0) goto L4e
                return r1
            L4e:
                return r3
            L4f:
                r0 = move-exception
                r12 = r0
                r12.toString()
            L54:
                return r1
        }

        public final java.lang.String getHlsAssetName(long r1) {
                r0 = this;
                com.apple.android.music.playback.player.cache.MediaAssetCacheManager r0 = com.apple.android.music.playback.player.cache.MediaAssetCacheManager.access$getInstance$cp()
                if (r0 == 0) goto L11
                com.apple.android.music.playback.player.cache.hls.MediaHlsAssetCache r0 = com.apple.android.music.playback.player.cache.MediaAssetCacheManager.access$getMediaHlsAssetCache$p(r0)
                if (r0 == 0) goto L11
                java.lang.String r0 = r0.getAssetName(r1)
                return r0
            L11:
                r0 = 0
                return r0
        }

        public final boolean hasFullAsset(long r1, int r3) {
                r0 = this;
                com.apple.android.music.playback.player.cache.MediaAssetCacheManager r0 = com.apple.android.music.playback.player.cache.MediaAssetCacheManager.access$getInstance$cp()
                if (r0 == 0) goto L11
                com.apple.android.music.playback.player.cache.MediaAssetCache r0 = com.apple.android.music.playback.player.cache.MediaAssetCacheManager.access$getMediaAssetCache$p(r0)
                if (r0 == 0) goto L11
                boolean r0 = r0.isFullyCached(r1, r3)
                return r0
            L11:
                r0 = 0
                return r0
        }

        public final boolean hasFullAsset(java.lang.String r1) {
                r0 = this;
                java.lang.String r0 = "key"
                kotlin.jvm.internal.l.g(r1, r0)
                com.apple.android.music.playback.player.cache.MediaAssetCacheManager r0 = com.apple.android.music.playback.player.cache.MediaAssetCacheManager.access$getInstance$cp()
                if (r0 == 0) goto L16
                com.apple.android.music.playback.player.cache.MediaAssetCache r0 = com.apple.android.music.playback.player.cache.MediaAssetCacheManager.access$getMediaAssetCache$p(r0)
                if (r0 == 0) goto L16
                boolean r0 = r0.isFullyCached(r1)
                return r0
            L16:
                r0 = 0
                return r0
        }

        public final boolean hasFullHlsAsset(long r1) {
                r0 = this;
                com.apple.android.music.playback.player.cache.MediaAssetCacheManager r0 = com.apple.android.music.playback.player.cache.MediaAssetCacheManager.access$getInstance$cp()
                if (r0 == 0) goto L11
                com.apple.android.music.playback.player.cache.hls.MediaHlsAssetCache r0 = com.apple.android.music.playback.player.cache.MediaAssetCacheManager.access$getMediaHlsAssetCache$p(r0)
                if (r0 == 0) goto L11
                boolean r0 = r0.hasFullyCachedAsset(r1)
                return r0
            L11:
                r0 = 0
                return r0
        }

        public final void initialize(com.apple.android.music.playback.player.MediaPlayerContext r2, com.apple.android.music.playback.player.cache.MediaAssetCacheManager.UpdatedListener r3) {
                r1 = this;
                java.lang.String r0 = "context"
                kotlin.jvm.internal.l.g(r2, r0)
                java.lang.String r0 = "listener"
                kotlin.jvm.internal.l.g(r3, r0)
                com.apple.android.music.playback.player.cache.MediaAssetCacheManager r0 = com.apple.android.music.playback.player.cache.MediaAssetCacheManager.access$getInstance$cp()
                if (r0 == 0) goto L11
                return
            L11:
                monitor-enter(r1)
                com.apple.android.music.playback.player.cache.MediaAssetCacheManager r0 = com.apple.android.music.playback.player.cache.MediaAssetCacheManager.access$getInstance$cp()     // Catch: java.lang.Throwable -> L21
                if (r0 != 0) goto L23
                com.apple.android.music.playback.player.cache.MediaAssetCacheManager r0 = new com.apple.android.music.playback.player.cache.MediaAssetCacheManager     // Catch: java.lang.Throwable -> L21
                r0.<init>(r2, r3)     // Catch: java.lang.Throwable -> L21
                com.apple.android.music.playback.player.cache.MediaAssetCacheManager.access$setInstance$cp(r0)     // Catch: java.lang.Throwable -> L21
                goto L23
            L21:
                r2 = move-exception
                goto L27
            L23:
                kotlin.Unit r2 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L21
                monitor-exit(r1)
                return
            L27:
                monitor-exit(r1)
                throw r2
        }

        public final void invalidateCache(java.lang.String r1) {
                r0 = this;
                java.lang.String r0 = "key"
                kotlin.jvm.internal.l.g(r1, r0)
                com.apple.android.music.playback.player.cache.MediaAssetCacheManager r0 = com.apple.android.music.playback.player.cache.MediaAssetCacheManager.access$getInstance$cp()
                if (r0 == 0) goto L14
                com.apple.android.music.playback.player.cache.MediaAssetCache r0 = com.apple.android.music.playback.player.cache.MediaAssetCacheManager.access$getMediaAssetCache$p(r0)
                if (r0 == 0) goto L14
                r0.invalidateCache(r1)
            L14:
                return
        }

        public final boolean isAssetCached(long r1) {
                r0 = this;
                com.apple.android.music.playback.player.cache.MediaAssetCacheManager r0 = com.apple.android.music.playback.player.cache.MediaAssetCacheManager.access$getInstance$cp()
                if (r0 == 0) goto L11
                com.apple.android.music.playback.player.cache.MediaAssetCacheControl r0 = com.apple.android.music.playback.player.cache.MediaAssetCacheManager.access$getCacheControl$p(r0)
                if (r0 == 0) goto L11
                boolean r0 = r0.hasAsset(r1)
                return r0
            L11:
                r0 = 0
                return r0
        }

        public final boolean isHlsChunkCached(long r9, java.lang.String r11, long r12, long r14) {
                r8 = this;
                java.lang.String r8 = "fileName"
                kotlin.jvm.internal.l.g(r11, r8)
                com.apple.android.music.playback.player.cache.MediaAssetCacheManager r8 = com.apple.android.music.playback.player.cache.MediaAssetCacheManager.access$getInstance$cp()
                if (r8 == 0) goto L1a
                com.apple.android.music.playback.player.cache.hls.MediaHlsAssetCache r0 = com.apple.android.music.playback.player.cache.MediaAssetCacheManager.access$getMediaHlsAssetCache$p(r8)
                if (r0 == 0) goto L1a
                r1 = r9
                r3 = r11
                r4 = r12
                r6 = r14
                boolean r8 = r0.isChunkCached(r1, r3, r4, r6)
                return r8
            L1a:
                r8 = 0
                return r8
        }

        public final void release() {
                r1 = this;
                com.apple.android.music.playback.player.cache.MediaAssetCacheManager r1 = com.apple.android.music.playback.player.cache.MediaAssetCacheManager.access$getInstance$cp()
                if (r1 == 0) goto Lf
                com.apple.android.music.playback.player.cache.hls.MediaHlsAssetCache r1 = com.apple.android.music.playback.player.cache.MediaAssetCacheManager.access$getMediaHlsAssetCache$p(r1)
                if (r1 == 0) goto Lf
                r1.cancelScanAsset()
            Lf:
                com.apple.android.music.playback.player.cache.MediaAssetCacheManager r1 = com.apple.android.music.playback.player.cache.MediaAssetCacheManager.access$getInstance$cp()
                if (r1 == 0) goto L1e
                com.apple.android.music.playback.player.cache.MediaAssetCache r1 = com.apple.android.music.playback.player.cache.MediaAssetCacheManager.access$getMediaAssetCache$p(r1)
                if (r1 == 0) goto L1e
                r1.cancelScanAsset()
            L1e:
                com.apple.android.music.playback.player.cache.MediaAssetCacheManager r1 = com.apple.android.music.playback.player.cache.MediaAssetCacheManager.access$getInstance$cp()
                r0 = 0
                if (r1 == 0) goto L2e
                Nj.r0 r1 = com.apple.android.music.playback.player.cache.MediaAssetCacheManager.access$getScanJob$p(r1)
                if (r1 == 0) goto L2e
                r1.a(r0)
            L2e:
                com.apple.android.music.playback.player.cache.MediaAssetCacheManager$Companion$release$1 r1 = new com.apple.android.music.playback.player.cache.MediaAssetCacheManager$Companion$release$1
                r1.<init>(r0)
                Nj.C1699g.e(r1)
                com.apple.android.music.playback.player.cache.MediaAssetCacheManager r1 = com.apple.android.music.playback.player.cache.MediaAssetCacheManager.access$getInstance$cp()
                if (r1 == 0) goto L3f
                com.apple.android.music.playback.player.cache.MediaAssetCacheManager.access$setScanJob$p(r1, r0)
            L3f:
                return
        }

        public final boolean removeAsset(long r5) {
                r4 = this;
                java.lang.String[] r0 = com.apple.android.music.playback.model.MediaAssetFlavorType.AUDIO_FLAVORS_SORTED
                kotlin.jvm.internal.b r0 = D1.c.s(r0)
                r1 = 1
            L7:
                r2 = r1
            L8:
                boolean r3 = r0.hasNext()
                if (r3 == 0) goto L22
                java.lang.Object r3 = r0.next()
                java.lang.String r3 = (java.lang.String) r3
                if (r2 == 0) goto L20
                kotlin.jvm.internal.l.d(r3)
                boolean r2 = r4.removeAsset(r5, r3)
                if (r2 == 0) goto L20
                goto L7
            L20:
                r2 = 0
                goto L8
            L22:
                return r2
        }

        public final boolean removeAsset(long r2, java.lang.String r4) {
                r1 = this;
                java.lang.String r1 = "flavor"
                kotlin.jvm.internal.l.g(r4, r1)
                java.lang.String r1 = "HLS"
                boolean r1 = r4.equals(r1)
                r0 = 0
                if (r1 == 0) goto L20
                com.apple.android.music.playback.player.cache.MediaAssetCacheManager r1 = com.apple.android.music.playback.player.cache.MediaAssetCacheManager.access$getInstance$cp()
                if (r1 == 0) goto L1f
                com.apple.android.music.playback.player.cache.hls.MediaHlsAssetCache r1 = com.apple.android.music.playback.player.cache.MediaAssetCacheManager.access$getMediaHlsAssetCache$p(r1)
                if (r1 == 0) goto L1f
                boolean r1 = r1.evict(r2)
                return r1
            L1f:
                return r0
            L20:
                com.apple.android.music.playback.player.cache.MediaAssetCacheManager r1 = com.apple.android.music.playback.player.cache.MediaAssetCacheManager.access$getInstance$cp()
                if (r1 == 0) goto L31
                com.apple.android.music.playback.player.cache.MediaAssetCache r1 = com.apple.android.music.playback.player.cache.MediaAssetCacheManager.access$getMediaAssetCache$p(r1)
                if (r1 == 0) goto L31
                boolean r1 = r1.removeFlavorCached(r2, r4)
                return r1
            L31:
                return r0
        }

        public final void setAssetFullyCached(java.lang.String r1) {
                r0 = this;
                java.lang.String r0 = "key"
                kotlin.jvm.internal.l.g(r1, r0)
                com.apple.android.music.playback.player.cache.MediaAssetCacheManager r0 = com.apple.android.music.playback.player.cache.MediaAssetCacheManager.access$getInstance$cp()
                if (r0 == 0) goto L14
                com.apple.android.music.playback.player.cache.MediaAssetCache r0 = com.apple.android.music.playback.player.cache.MediaAssetCacheManager.access$getMediaAssetCache$p(r0)
                if (r0 == 0) goto L14
                r0.setFullyCached(r1)
            L14:
                return
        }

        public final void setHlsAssetData(long r1, com.apple.android.music.playback.player.cache.hls.MediaHlsAssetData r3) {
                r0 = this;
                java.lang.String r0 = "assetData"
                kotlin.jvm.internal.l.g(r3, r0)
                com.apple.android.music.playback.player.cache.MediaAssetCacheManager r0 = com.apple.android.music.playback.player.cache.MediaAssetCacheManager.access$getInstance$cp()
                if (r0 == 0) goto L14
                com.apple.android.music.playback.player.cache.hls.MediaHlsAssetCache r0 = com.apple.android.music.playback.player.cache.MediaAssetCacheManager.access$getMediaHlsAssetCache$p(r0)
                if (r0 == 0) goto L14
                r0.setAssetData(r1, r3)
            L14:
                return
        }

        public final void setHlsChunkCached(long r10, java.lang.String r12, long r13, long r15, boolean r17) {
                r9 = this;
                java.lang.String r9 = "fileName"
                kotlin.jvm.internal.l.g(r12, r9)
                com.apple.android.music.playback.player.cache.MediaAssetCacheManager r9 = com.apple.android.music.playback.player.cache.MediaAssetCacheManager.access$getInstance$cp()
                if (r9 == 0) goto L1a
                com.apple.android.music.playback.player.cache.hls.MediaHlsAssetCache r0 = com.apple.android.music.playback.player.cache.MediaAssetCacheManager.access$getMediaHlsAssetCache$p(r9)
                if (r0 == 0) goto L1a
                r1 = r10
                r3 = r12
                r4 = r13
                r6 = r15
                r8 = r17
                r0.setChunkCached(r1, r3, r4, r6, r8)
            L1a:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH&J \u0010\t\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0005H&J\u0018\u0010\r\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u000bH&J\"\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u00102\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0011\u001a\u00020\u000bH&J\u0018\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u000bH&J\u0018\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u000bH&J(\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0019\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u0005H&¨\u0006\u001b"}, d2 = {"Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager$Listener;", "", "onCacheDisabled", "", "isCacheAvailable", "", "touch", "key", "", "put", "value", "Ljava/io/File;", "isScan", "remove", "onAssetEvicted", "playbackStoreId", "", "oldFile", "isFullyCachedAsset", "mediaAssetInfo", "Lcom/apple/android/music/playback/model/MediaAssetInfo;", "assetFile", "getCachedAssetAudioQuality", "Lcom/apple/android/music/playback/model/AudioQuality;", "onMediaAssetCacheUpdated", "audioQuality", "cached", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface Listener {
        com.apple.android.music.playback.model.AudioQuality getCachedAssetAudioQuality(com.apple.android.music.playback.model.MediaAssetInfo r1, java.io.File r2);

        boolean isCacheAvailable();

        boolean isFullyCachedAsset(com.apple.android.music.playback.model.MediaAssetInfo r1, java.io.File r2);

        void onAssetEvicted(long r1, java.lang.String r3, java.io.File r4);

        void onCacheDisabled();

        void onMediaAssetCacheUpdated(com.apple.android.music.playback.model.MediaAssetInfo r1, com.apple.android.music.playback.model.AudioQuality r2, boolean r3, boolean r4);

        void put(java.lang.String r1, java.io.File r2, boolean r3);

        void remove(java.lang.String r1, java.io.File r2);

        void touch(java.lang.String r1);
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0000\bf\u0018\u00002\u00020\u0001J(\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH&J\u0012\u0010\u000b\u001a\u00020\u00032\b\u0010\f\u001a\u0004\u0018\u00010\rH&¨\u0006\u000e"}, d2 = {"Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager$UpdatedListener;", "", "onMediaAssetCacheUpdated", "", "mediaAssetInfo", "Lcom/apple/android/music/playback/model/MediaAssetInfo;", "audioQuality", "Lcom/apple/android/music/playback/model/AudioQuality;", "cached", "", "isScan", "onMediaAssetCacheScanCompleted", "cause", "", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface UpdatedListener {
        void onMediaAssetCacheScanCompleted(java.lang.Throwable r1);

        void onMediaAssetCacheUpdated(com.apple.android.music.playback.model.MediaAssetInfo r1, com.apple.android.music.playback.model.AudioQuality r2, boolean r3, boolean r4);
    }

    static {
            com.apple.android.music.playback.player.cache.MediaAssetCacheManager$Companion r0 = new com.apple.android.music.playback.player.cache.MediaAssetCacheManager$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.playback.player.cache.MediaAssetCacheManager.Companion = r0
            return
    }

    public MediaAssetCacheManager(com.apple.android.music.playback.player.MediaPlayerContext r4, com.apple.android.music.playback.player.cache.MediaAssetCacheManager.UpdatedListener r5) {
            r3 = this;
            java.lang.String r0 = "playerContext"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.String r0 = "updateListener"
            kotlin.jvm.internal.l.g(r5, r0)
            r3.<init>()
            com.apple.android.music.playback.player.cache.MediaAssetCacheControl r0 = new com.apple.android.music.playback.player.cache.MediaAssetCacheControl
            r0.<init>(r4)
            r3.cacheControl = r0
            com.apple.android.music.playback.player.cache.MediaAssetCache r1 = new com.apple.android.music.playback.player.cache.MediaAssetCache
            r1.<init>(r4)
            r3.mediaAssetCache = r1
            com.apple.android.music.playback.player.cache.hls.MediaHlsAssetCache r2 = new com.apple.android.music.playback.player.cache.hls.MediaHlsAssetCache
            r2.<init>(r4)
            r3.mediaHlsAssetCache = r2
            com.apple.android.music.playback.player.cache.MediaAssetCacheManager$1 r4 = new com.apple.android.music.playback.player.cache.MediaAssetCacheManager$1
            r4.<init>(r3, r5)
            r3.listener = r4
            r1.setListener(r4)
            r2.setListener(r4)
            r0.setListener(r4)
            Xj.c r4 = Nj.Y.f13596a
            Xj.b r4 = Xj.b.f26480b
            Uj.d r4 = Nj.H.a(r4)
            com.apple.android.music.playback.player.cache.MediaAssetCacheManager$2 r0 = new com.apple.android.music.playback.player.cache.MediaAssetCacheManager$2
            r1 = 0
            r0.<init>(r3, r1)
            r2 = 3
            Nj.J0 r4 = Nj.C1699g.c(r4, r1, r1, r0, r2)
            r3.scanJob = r4
            Vb.B r3 = new Vb.B
            r0 = 7
            r3.<init>(r5, r0)
            r4.G(r3)
            return
    }

    private static final kotlin.Unit _init_$lambda$0(com.apple.android.music.playback.player.cache.MediaAssetCacheManager.UpdatedListener r0, java.lang.Throwable r1) {
            java.util.Objects.toString(r1)
            r0.onMediaAssetCacheScanCompleted(r1)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }

    public static /* synthetic */ kotlin.Unit a(com.apple.android.music.playback.player.cache.MediaAssetCacheManager.UpdatedListener r0, java.lang.Throwable r1) {
            kotlin.Unit r0 = _init_$lambda$0(r0, r1)
            return r0
    }

    public static final /* synthetic */ com.apple.android.music.playback.player.cache.MediaAssetCacheControl access$getCacheControl$p(com.apple.android.music.playback.player.cache.MediaAssetCacheManager r0) {
            com.apple.android.music.playback.player.cache.MediaAssetCacheControl r0 = r0.cacheControl
            return r0
    }

    public static final /* synthetic */ com.apple.android.music.playback.player.cache.MediaAssetCacheManager access$getInstance$cp() {
            com.apple.android.music.playback.player.cache.MediaAssetCacheManager r0 = com.apple.android.music.playback.player.cache.MediaAssetCacheManager.instance
            return r0
    }

    public static final /* synthetic */ com.apple.android.music.playback.player.cache.MediaAssetCache access$getMediaAssetCache$p(com.apple.android.music.playback.player.cache.MediaAssetCacheManager r0) {
            com.apple.android.music.playback.player.cache.MediaAssetCache r0 = r0.mediaAssetCache
            return r0
    }

    public static final /* synthetic */ com.apple.android.music.playback.player.cache.hls.MediaHlsAssetCache access$getMediaHlsAssetCache$p(com.apple.android.music.playback.player.cache.MediaAssetCacheManager r0) {
            com.apple.android.music.playback.player.cache.hls.MediaHlsAssetCache r0 = r0.mediaHlsAssetCache
            return r0
    }

    public static final /* synthetic */ Nj.InterfaceC1721r0 access$getScanJob$p(com.apple.android.music.playback.player.cache.MediaAssetCacheManager r0) {
            Nj.r0 r0 = r0.scanJob
            return r0
    }

    public static final /* synthetic */ void access$setInstance$cp(com.apple.android.music.playback.player.cache.MediaAssetCacheManager r0) {
            com.apple.android.music.playback.player.cache.MediaAssetCacheManager.instance = r0
            return
    }

    public static final /* synthetic */ void access$setScanJob$p(com.apple.android.music.playback.player.cache.MediaAssetCacheManager r0, Nj.InterfaceC1721r0 r1) {
            r0.scanJob = r1
            return
    }

    public static final java.io.File getAssetFile(java.lang.String r1) {
            com.apple.android.music.playback.player.cache.MediaAssetCacheManager$Companion r0 = com.apple.android.music.playback.player.cache.MediaAssetCacheManager.Companion
            java.io.File r1 = r0.getAssetFile(r1)
            return r1
    }

    public static final com.apple.android.music.playback.model.MediaAssetInfo getAssetInfo(long r1, int r3, java.lang.String r4) {
            com.apple.android.music.playback.player.cache.MediaAssetCacheManager$Companion r0 = com.apple.android.music.playback.player.cache.MediaAssetCacheManager.Companion
            com.apple.android.music.playback.model.MediaAssetInfo r1 = r0.getAssetInfo(r1, r3, r4)
            return r1
    }

    public static final com.apple.android.music.playback.model.MediaAssetInfo getHlsAssetInfo(long r1) {
            com.apple.android.music.playback.player.cache.MediaAssetCacheManager$Companion r0 = com.apple.android.music.playback.player.cache.MediaAssetCacheManager.Companion
            com.apple.android.music.playback.model.MediaAssetInfo r1 = r0.getHlsAssetInfo(r1)
            return r1
    }

    public static final boolean hasFullAsset(long r1, int r3) {
            com.apple.android.music.playback.player.cache.MediaAssetCacheManager$Companion r0 = com.apple.android.music.playback.player.cache.MediaAssetCacheManager.Companion
            boolean r1 = r0.hasFullAsset(r1, r3)
            return r1
    }

    public static final boolean hasFullHlsAsset(long r1) {
            com.apple.android.music.playback.player.cache.MediaAssetCacheManager$Companion r0 = com.apple.android.music.playback.player.cache.MediaAssetCacheManager.Companion
            boolean r1 = r0.hasFullHlsAsset(r1)
            return r1
    }

    public static final boolean isAssetCached(long r1) {
            com.apple.android.music.playback.player.cache.MediaAssetCacheManager$Companion r0 = com.apple.android.music.playback.player.cache.MediaAssetCacheManager.Companion
            boolean r1 = r0.isAssetCached(r1)
            return r1
    }
}
