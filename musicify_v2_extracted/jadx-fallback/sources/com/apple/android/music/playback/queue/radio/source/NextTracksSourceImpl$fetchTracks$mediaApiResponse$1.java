package com.apple.android.music.playback.queue.radio.source;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;", "<anonymous>", "(LNj/G;)Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;"}, k = 3, mv = {2, 1, 0})
@p150gi.e(c = "com.apple.android.music.playback.queue.radio.source.NextTracksSourceImpl$fetchTracks$mediaApiResponse$1", f = "NextTracksSourceImpl.kt", l = {78, 83}, m = "invokeSuspend")
public final class NextTracksSourceImpl$fetchTracks$mediaApiResponse$1 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaApiResponse>, java.lang.Object> {
    final /* synthetic */ boolean $continuePlayback;
    final /* synthetic */ kotlin.jvm.internal.F<java.lang.Integer> $requestCount;
    final /* synthetic */ java.lang.String $requestStationId;
    final /* synthetic */ kotlin.jvm.internal.F<java.lang.String> $stationIdToFetch;
    int label;

    public NextTracksSourceImpl$fetchTracks$mediaApiResponse$1(boolean r1, java.lang.String r2, kotlin.jvm.internal.F<java.lang.String> r3, kotlin.jvm.internal.F<java.lang.Integer> r4, kotlin.coroutines.Continuation<? super com.apple.android.music.playback.queue.radio.source.NextTracksSourceImpl$fetchTracks$mediaApiResponse$1> r5) {
            r0 = this;
            r0.$continuePlayback = r1
            r0.$requestStationId = r2
            r0.$stationIdToFetch = r3
            r0.$requestCount = r4
            r1 = 2
            r0.<init>(r1, r5)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r7, kotlin.coroutines.Continuation<?> r8) {
            r6 = this;
            com.apple.android.music.playback.queue.radio.source.NextTracksSourceImpl$fetchTracks$mediaApiResponse$1 r0 = new com.apple.android.music.playback.queue.radio.source.NextTracksSourceImpl$fetchTracks$mediaApiResponse$1
            boolean r1 = r6.$continuePlayback
            java.lang.String r2 = r6.$requestStationId
            kotlin.jvm.internal.F<java.lang.String> r3 = r6.$stationIdToFetch
            kotlin.jvm.internal.F<java.lang.Integer> r4 = r6.$requestCount
            r5 = r8
            r0.<init>(r1, r2, r3, r4, r5)
            return r0
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final java.lang.Object invoke2(Nj.G r1, kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaApiResponse> r2) {
            r0 = this;
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            com.apple.android.music.playback.queue.radio.source.NextTracksSourceImpl$fetchTracks$mediaApiResponse$1 r0 = (com.apple.android.music.playback.queue.radio.source.NextTracksSourceImpl$fetchTracks$mediaApiResponse$1) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p308oi.p
    public /* bridge */ /* synthetic */ java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaApiResponse> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            java.lang.Object r0 = r0.invoke2(r1, r2)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r5) {
            r4 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r4.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L1c
            if (r1 == r3) goto L18
            if (r1 != r2) goto L10
            p020ai.r.b(r5)
            return r5
        L10:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L18:
            p020ai.r.b(r5)
            goto L34
        L1c:
            p020ai.r.b(r5)
            boolean r5 = r4.$continuePlayback
            if (r5 != 0) goto L50
            w9.a r5 = E.a.h()
            java.lang.String r1 = r4.$requestStationId
            r4.label = r3
            w9.Q r5 = (p455w9.Q) r5
            java.lang.Object r5 = r5.s0(r1, r4)
            if (r5 != r0) goto L34
            goto L6a
        L34:
            com.apple.android.music.mediaapi.repository.MediaApiResponse r5 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r5
            if (r5 == 0) goto L50
            com.apple.android.music.mediaapi.models.MediaEntity[] r5 = r5.getData()
            if (r5 == 0) goto L50
            java.lang.Object r5 = p042bi.n.Q(r5)
            com.apple.android.music.mediaapi.models.MediaEntity r5 = (com.apple.android.music.mediaapi.models.MediaEntity) r5
            if (r5 == 0) goto L50
            java.lang.String r5 = r5.getId()
            if (r5 == 0) goto L50
            kotlin.jvm.internal.F<java.lang.String> r1 = r4.$stationIdToFetch
            r1.f62969a = r5
        L50:
            w9.a r5 = E.a.h()
            kotlin.jvm.internal.F<java.lang.String> r1 = r4.$stationIdToFetch
            T r1 = r1.f62969a
            java.lang.String r1 = (java.lang.String) r1
            kotlin.jvm.internal.F<java.lang.Integer> r3 = r4.$requestCount
            T r3 = r3.f62969a
            java.lang.Integer r3 = (java.lang.Integer) r3
            r4.label = r2
            w9.Q r5 = (p455w9.Q) r5
            java.lang.Object r4 = r5.y0(r1, r3, r4)
            if (r4 != r0) goto L6b
        L6a:
            return r0
        L6b:
            return r4
    }
}
