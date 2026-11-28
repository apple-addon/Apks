package com.apple.android.music.playback.queue.radio.source;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;", "<anonymous>", "(LNj/G;)Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;"}, k = 3, mv = {2, 1, 0})
@p150gi.e(c = "com.apple.android.music.playback.queue.radio.source.AutoPlayQueueSourceImpl$fetchTracks$mediaApiResponse$1", f = "AutoPlayQueueSourceImpl.kt", l = {124}, m = "invokeSuspend")
public final class AutoPlayQueueSourceImpl$fetchTracks$mediaApiResponse$1 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaApiResponse>, java.lang.Object> {
    final /* synthetic */ kotlin.jvm.internal.D $numOfItemsToFetch;
    final /* synthetic */ java.lang.String $stationId;
    int label;

    public AutoPlayQueueSourceImpl$fetchTracks$mediaApiResponse$1(java.lang.String r1, kotlin.jvm.internal.D r2, kotlin.coroutines.Continuation<? super com.apple.android.music.playback.queue.radio.source.AutoPlayQueueSourceImpl$fetchTracks$mediaApiResponse$1> r3) {
            r0 = this;
            r0.$stationId = r1
            r0.$numOfItemsToFetch = r2
            r1 = 2
            r0.<init>(r1, r3)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
            r1 = this;
            com.apple.android.music.playback.queue.radio.source.AutoPlayQueueSourceImpl$fetchTracks$mediaApiResponse$1 r2 = new com.apple.android.music.playback.queue.radio.source.AutoPlayQueueSourceImpl$fetchTracks$mediaApiResponse$1
            java.lang.String r0 = r1.$stationId
            kotlin.jvm.internal.D r1 = r1.$numOfItemsToFetch
            r2.<init>(r0, r1, r3)
            return r2
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final java.lang.Object invoke2(Nj.G r1, kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaApiResponse> r2) {
            r0 = this;
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            com.apple.android.music.playback.queue.radio.source.AutoPlayQueueSourceImpl$fetchTracks$mediaApiResponse$1 r0 = (com.apple.android.music.playback.queue.radio.source.AutoPlayQueueSourceImpl$fetchTracks$mediaApiResponse$1) r0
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
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            r5 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r5.label
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            p020ai.r.b(r6)
            return r6
        Ld:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L15:
            p020ai.r.b(r6)
            w9.a r6 = E.a.h()
            java.lang.String r1 = r5.$stationId
            kotlin.jvm.internal.D r3 = r5.$numOfItemsToFetch
            int r3 = r3.f62967a
            java.lang.Integer r4 = new java.lang.Integer
            r4.<init>(r3)
            r5.label = r2
            w9.Q r6 = (p455w9.Q) r6
            java.lang.Object r5 = r6.y0(r1, r4, r5)
            if (r5 != r0) goto L32
            return r0
        L32:
            return r5
    }
}
