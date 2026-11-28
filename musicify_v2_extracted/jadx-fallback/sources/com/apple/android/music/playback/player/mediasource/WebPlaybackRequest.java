package com.apple.android.music.playback.player.mediasource;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B/\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0014\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nB/\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\u0007\u0012\u0014\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\fJ\r\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ)\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0010\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0011\u001a\u00020\r¢\u0006\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0016\u001a\n \u0015*\u0004\u0018\u00010\u00070\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0018\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0017R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0019R\u0014\u0010\u001b\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR$\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010 ¨\u0006!"}, d2 = {"Lcom/apple/android/music/playback/player/mediasource/WebPlaybackRequest;", "", "Landroid/content/Context;", "context", "", "playbackStoreId", "", "", "additionalParameters", "<init>", "(Landroid/content/Context;JLjava/util/Map;)V", "cloudLibraryUniversalId", "(Landroid/content/Context;Ljava/lang/String;Ljava/util/Map;)V", "", "run", "()I", "adamId", "endpointType", "Lcom/apple/android/music/playback/model/MediaAssetInfo;", "assetInfoForFlavor", "(JLjava/lang/String;I)Lcom/apple/android/music/playback/model/MediaAssetInfo;", "kotlin.jvm.PlatformType", "TAG", "Ljava/lang/String;", "id", "Landroid/content/Context;", "Lw9/a;", "mMediaApi", "Lw9/a;", "Lcom/apple/android/music/mediaapi/repository/MediaApiPlayAssetsResponse;", "mediaApiPlayAssetResponse", "Lcom/apple/android/music/mediaapi/repository/MediaApiPlayAssetsResponse;", "Ljava/util/Map;", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class WebPlaybackRequest {
    private final java.lang.String TAG;
    private java.util.Map<java.lang.String, java.lang.String> additionalParameters;
    private final android.content.Context context;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private final java.lang.String f45754id;
    private final p455w9.InterfaceC6589a mMediaApi;
    private com.apple.android.music.mediaapi.repository.MediaApiPlayAssetsResponse mediaApiPlayAssetResponse;

    /* JADX INFO: renamed from: com.apple.android.music.playback.player.mediasource.WebPlaybackRequest$run$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)I"}, k = 3, mv = {2, 1, 0})
    @p150gi.e(c = "com.apple.android.music.playback.player.mediasource.WebPlaybackRequest$run$1", f = "WebPlaybackRequest.kt", l = {50}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super java.lang.Integer>, java.lang.Object> {
        java.lang.Object L$0;
        int label;
        final /* synthetic */ com.apple.android.music.playback.player.mediasource.WebPlaybackRequest this$0;

        public AnonymousClass1(com.apple.android.music.playback.player.mediasource.WebPlaybackRequest r1, kotlin.coroutines.Continuation<? super com.apple.android.music.playback.player.mediasource.WebPlaybackRequest.AnonymousClass1> r2) {
                r0 = this;
                r0.this$0 = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.android.music.playback.player.mediasource.WebPlaybackRequest$run$1 r1 = new com.apple.android.music.playback.player.mediasource.WebPlaybackRequest$run$1
                com.apple.android.music.playback.player.mediasource.WebPlaybackRequest r0 = r0.this$0
                r1.<init>(r0, r2)
                return r1
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final java.lang.Object invoke2(Nj.G r1, kotlin.coroutines.Continuation<? super java.lang.Integer> r2) {
                r0 = this;
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.playback.player.mediasource.WebPlaybackRequest$run$1 r0 = (com.apple.android.music.playback.player.mediasource.WebPlaybackRequest.AnonymousClass1) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p308oi.p
        public /* bridge */ /* synthetic */ java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super java.lang.Integer> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                java.lang.Object r0 = r0.invoke2(r1, r2)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r9) {
                r8 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r8.label
                r2 = 1
                if (r1 == 0) goto L19
                if (r1 != r2) goto L11
                java.lang.Object r0 = r8.L$0
                com.apple.android.music.playback.player.mediasource.WebPlaybackRequest r0 = (com.apple.android.music.playback.player.mediasource.WebPlaybackRequest) r0
                p020ai.r.b(r9)
                goto L77
            L11:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
                r8.<init>(r9)
                throw r8
            L19:
                kotlin.jvm.internal.F r9 = J3.C1367y.a(r9)
                com.apple.android.music.playback.player.mediasource.WebPlaybackRequest r1 = r8.this$0
                java.lang.String r1 = com.apple.android.music.playback.player.mediasource.WebPlaybackRequest.access$getId$p(r1)
                kotlin.Pair r3 = new kotlin.Pair
                java.lang.String r4 = "id"
                r3.<init>(r4, r1)
                kotlin.Pair r1 = new kotlin.Pair
                java.lang.String r4 = "kind"
                java.lang.String r5 = "song"
                r1.<init>(r4, r5)
                kotlin.Pair r4 = new kotlin.Pair
                java.lang.String r5 = "hlsEncryption"
                java.lang.String r6 = "CBC"
                r4.<init>(r5, r6)
                kotlin.Pair r5 = new kotlin.Pair
                java.lang.String r6 = "hlsProfile"
                java.lang.String r7 = "enhancedHls"
                r5.<init>(r6, r7)
                kotlin.Pair[] r1 = new kotlin.Pair[]{r3, r1, r4, r5}
                java.util.Map r1 = p042bi.H.s(r1)
                r9.f62969a = r1
                com.apple.android.music.playback.player.mediasource.WebPlaybackRequest r1 = r8.this$0
                java.util.Map r1 = com.apple.android.music.playback.player.mediasource.WebPlaybackRequest.access$getAdditionalParameters$p(r1)
                if (r1 == 0) goto L61
                T r3 = r9.f62969a
                java.util.Map r3 = (java.util.Map) r3
                java.util.LinkedHashMap r1 = p042bi.H.v(r1, r3)
                r9.f62969a = r1
            L61:
                com.apple.android.music.playback.player.mediasource.WebPlaybackRequest r1 = r8.this$0
                w9.a r3 = com.apple.android.music.playback.player.mediasource.WebPlaybackRequest.access$getMMediaApi$p(r1)
                T r9 = r9.f62969a
                java.util.Map r9 = (java.util.Map) r9
                r8.L$0 = r1
                r8.label = r2
                java.lang.Object r9 = r3.m0(r9, r8)
                if (r9 != r0) goto L76
                return r0
            L76:
                r0 = r1
            L77:
                com.apple.android.music.mediaapi.repository.MediaApiPlayAssetsResponse r9 = (com.apple.android.music.mediaapi.repository.MediaApiPlayAssetsResponse) r9
                com.apple.android.music.playback.player.mediasource.WebPlaybackRequest.access$setMediaApiPlayAssetResponse$p(r0, r9)
                com.apple.android.music.playback.player.mediasource.WebPlaybackRequest r9 = r8.this$0
                java.lang.String r9 = com.apple.android.music.playback.player.mediasource.WebPlaybackRequest.access$getTAG$p(r9)
                gk.r r0 = p474x9.C6790d1.a.f83405a
                com.apple.android.music.playback.player.mediasource.WebPlaybackRequest r8 = r8.this$0
                com.apple.android.music.mediaapi.repository.MediaApiPlayAssetsResponse r8 = com.apple.android.music.playback.player.mediasource.WebPlaybackRequest.access$getMediaApiPlayAssetResponse$p(r8)
                ik.c r1 = r0.f58901b
                kotlin.jvm.internal.H r2 = kotlin.jvm.internal.G.f62970a
                java.lang.Class<com.apple.android.music.mediaapi.repository.MediaApiPlayAssetsResponse> r3 = com.apple.android.music.mediaapi.repository.MediaApiPlayAssetsResponse.class
                vi.d r2 = r2.b(r3)
                bk.c r1 = Eg.b.d(r1, r2)
                bk.c r1 = p066ck.a.b(r1)
                java.lang.String r8 = r0.d(r1, r8)
                java.lang.String r0 = "run() fetched play assets response is "
                java.lang.String r8 = r0.concat(r8)
                int r8 = android.util.Log.d(r9, r8)
                java.lang.Integer r9 = new java.lang.Integer
                r9.<init>(r8)
                return r9
        }
    }

    public WebPlaybackRequest(android.content.Context r2, long r3, java.util.Map<java.lang.String, java.lang.String> r5) {
            r1 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            java.lang.String r0 = "WebPlaybackRequest"
            r1.TAG = r0
            r1.context = r2
            java.lang.String r2 = java.lang.String.valueOf(r3)
            r1.f45754id = r2
            r1.additionalParameters = r5
            com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder$Companion r2 = com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder.Companion
            w9.a r2 = r2.getMediaApiWithHTTPCache()
            r1.mMediaApi = r2
            return
    }

    public WebPlaybackRequest(android.content.Context r2, java.lang.String r3, java.util.Map<java.lang.String, java.lang.String> r4) {
            r1 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "cloudLibraryUniversalId"
            kotlin.jvm.internal.l.g(r3, r0)
            r1.<init>()
            java.lang.String r0 = "WebPlaybackRequest"
            r1.TAG = r0
            r1.context = r2
            r1.f45754id = r3
            r1.additionalParameters = r4
            com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder$Companion r2 = com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder.Companion
            w9.a r2 = r2.getMediaApiWithHTTPCache()
            r1.mMediaApi = r2
            return
    }

    public static final /* synthetic */ java.util.Map access$getAdditionalParameters$p(com.apple.android.music.playback.player.mediasource.WebPlaybackRequest r0) {
            java.util.Map<java.lang.String, java.lang.String> r0 = r0.additionalParameters
            return r0
    }

    public static final /* synthetic */ java.lang.String access$getId$p(com.apple.android.music.playback.player.mediasource.WebPlaybackRequest r0) {
            java.lang.String r0 = r0.f45754id
            return r0
    }

    public static final /* synthetic */ p455w9.InterfaceC6589a access$getMMediaApi$p(com.apple.android.music.playback.player.mediasource.WebPlaybackRequest r0) {
            w9.a r0 = r0.mMediaApi
            return r0
    }

    public static final /* synthetic */ com.apple.android.music.mediaapi.repository.MediaApiPlayAssetsResponse access$getMediaApiPlayAssetResponse$p(com.apple.android.music.playback.player.mediasource.WebPlaybackRequest r0) {
            com.apple.android.music.mediaapi.repository.MediaApiPlayAssetsResponse r0 = r0.mediaApiPlayAssetResponse
            return r0
    }

    public static final /* synthetic */ java.lang.String access$getTAG$p(com.apple.android.music.playback.player.mediasource.WebPlaybackRequest r0) {
            java.lang.String r0 = r0.TAG
            return r0
    }

    public static final /* synthetic */ void access$setMediaApiPlayAssetResponse$p(com.apple.android.music.playback.player.mediasource.WebPlaybackRequest r0, com.apple.android.music.mediaapi.repository.MediaApiPlayAssetsResponse r1) {
            r0.mediaApiPlayAssetResponse = r1
            return
    }

    public final com.apple.android.music.playback.model.MediaAssetInfo assetInfoForFlavor(long r13, java.lang.String r15, int r16) {
            r12 = this;
            com.apple.android.music.mediaapi.repository.MediaApiPlayAssetsResponse r12 = r12.mediaApiPlayAssetResponse
            r0 = 0
            r1 = 0
            if (r12 == 0) goto L19
            com.apple.android.music.mediaapi.models.internals.PlayAssetResult r12 = r12.getResults()
            if (r12 == 0) goto L19
            com.apple.android.music.mediaapi.models.internals.PlayAsset[] r12 = r12.getAssets()
            if (r12 == 0) goto L19
            java.lang.Object r12 = p042bi.n.W(r0, r12)
            com.apple.android.music.mediaapi.models.internals.PlayAsset r12 = (com.apple.android.music.mediaapi.models.internals.PlayAsset) r12
            goto L1a
        L19:
            r12 = r1
        L1a:
            if (r12 != 0) goto L1d
            return r1
        L1d:
            if (r15 == 0) goto L2b
            java.lang.Long r1 = Gj.v.r(r15)
            if (r1 == 0) goto L2b
            long r1 = r1.longValue()
        L29:
            r6 = r1
            goto L2e
        L2b:
            r1 = 0
            goto L29
        L2e:
            r12.toString()
            java.lang.String r1 = r12.getUrl()
            java.lang.String r2 = ""
            if (r1 == 0) goto L76
            java.lang.String r3 = ".m3u8"
            boolean r0 = Gj.w.x(r1, r3, r0)
            r1 = 1
            if (r0 != r1) goto L76
            com.apple.android.music.playback.model.MediaAssetInfo r3 = new com.apple.android.music.playback.model.MediaAssetInfo
            com.apple.android.music.playback.model.MediaAssetInfo$MediaAssetInfoType r11 = com.apple.android.music.playback.model.MediaAssetInfo.MediaAssetInfoType.HLS_SUBPLAYBACK_DISPATCH
            java.lang.String r8 = "HLS"
            r10 = 7
            r4 = r13
            r9 = r16
            r3.<init>(r4, r6, r8, r9, r10, r11)
            java.lang.String r13 = r12.getFairPlayKeyCertificateUrl()
            if (r13 != 0) goto L57
            java.lang.String r13 = "https://s.mzstatic.com/skdtool_2021_certbundle.bin"
        L57:
            r3.setKeyCertUrl(r13)
            java.lang.String r13 = r12.getKeyServerUrl()
            if (r13 != 0) goto L62
            java.lang.String r13 = "https://play.itunes.apple.com/WebObjects/MZPlay.woa/music/fps"
        L62:
            r3.setKeyServerUrl(r13)
            java.lang.String r12 = r12.getUrl()
            if (r12 != 0) goto L6c
            goto L6d
        L6c:
            r2 = r12
        L6d:
            r3.setDownloadUrl(r2)
            java.lang.String r12 = "simplified"
            r3.setKeyServerProtocolType(r12)
            return r3
        L76:
            com.apple.android.music.playback.model.MediaAssetInfo r3 = new com.apple.android.music.playback.model.MediaAssetInfo
            com.apple.android.music.playback.model.MediaAssetInfo$MediaAssetInfoType r11 = com.apple.android.music.playback.model.MediaAssetInfo.MediaAssetInfoType.PROGRESSIVE_DOWNLOAD
            java.lang.String r8 = "LW"
            r10 = 1
            r4 = r13
            r9 = r16
            r3.<init>(r4, r6, r8, r9, r10, r11)
            java.lang.String r12 = r12.getUrl()
            if (r12 != 0) goto L8a
            goto L8b
        L8a:
            r2 = r12
        L8b:
            r3.setDownloadUrl(r2)
            return r3
    }

    public final int run() {
            r2 = this;
            com.apple.android.music.playback.player.mediasource.WebPlaybackRequest$run$1 r0 = new com.apple.android.music.playback.player.mediasource.WebPlaybackRequest$run$1
            r1 = 0
            r0.<init>(r2, r1)
            ei.f r2 = p108ei.f.f57341a
            java.lang.Object r2 = Nj.C1699g.d(r2, r0)
            java.lang.Number r2 = (java.lang.Number) r2
            int r2 = r2.intValue()
            return r2
    }
}
