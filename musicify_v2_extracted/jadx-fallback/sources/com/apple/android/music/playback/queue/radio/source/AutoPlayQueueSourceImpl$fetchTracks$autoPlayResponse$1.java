package com.apple.android.music.playback.queue.radio.source;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "Lcom/apple/android/music/mediaapi/repository/MediaApiAutoPlayResponse;", "<anonymous>", "(LNj/G;)Lcom/apple/android/music/mediaapi/repository/MediaApiAutoPlayResponse;"}, k = 3, mv = {2, 1, 0})
@p150gi.e(c = "com.apple.android.music.playback.queue.radio.source.AutoPlayQueueSourceImpl$fetchTracks$autoPlayResponse$1", f = "AutoPlayQueueSourceImpl.kt", l = {146}, m = "invokeSuspend")
public final class AutoPlayQueueSourceImpl$fetchTracks$autoPlayResponse$1 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaApiAutoPlayResponse>, java.lang.Object> {
    final /* synthetic */ kotlin.jvm.internal.D $numOfItemsToFetch;
    final /* synthetic */ com.apple.android.music.mediaapi.models.AutoPlayRequestBody $requestData;
    int label;

    public AutoPlayQueueSourceImpl$fetchTracks$autoPlayResponse$1(com.apple.android.music.mediaapi.models.AutoPlayRequestBody r1, kotlin.jvm.internal.D r2, kotlin.coroutines.Continuation<? super com.apple.android.music.playback.queue.radio.source.AutoPlayQueueSourceImpl$fetchTracks$autoPlayResponse$1> r3) {
            r0 = this;
            r0.$requestData = r1
            r0.$numOfItemsToFetch = r2
            r1 = 2
            r0.<init>(r1, r3)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
            r1 = this;
            com.apple.android.music.playback.queue.radio.source.AutoPlayQueueSourceImpl$fetchTracks$autoPlayResponse$1 r2 = new com.apple.android.music.playback.queue.radio.source.AutoPlayQueueSourceImpl$fetchTracks$autoPlayResponse$1
            com.apple.android.music.mediaapi.models.AutoPlayRequestBody r0 = r1.$requestData
            kotlin.jvm.internal.D r1 = r1.$numOfItemsToFetch
            r2.<init>(r0, r1, r3)
            return r2
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final java.lang.Object invoke2(Nj.G r1, kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaApiAutoPlayResponse> r2) {
            r0 = this;
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            com.apple.android.music.playback.queue.radio.source.AutoPlayQueueSourceImpl$fetchTracks$autoPlayResponse$1 r0 = (com.apple.android.music.playback.queue.radio.source.AutoPlayQueueSourceImpl$fetchTracks$autoPlayResponse$1) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p308oi.p
    public /* bridge */ /* synthetic */ java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaApiAutoPlayResponse> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            java.lang.Object r0 = r0.invoke2(r1, r2)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
            r9 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r9.label
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            p020ai.r.b(r10)
            return r10
        Ld:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L15:
            p020ai.r.b(r10)
            w9.a r10 = E.a.h()
            com.apple.android.music.mediaapi.models.AutoPlayRequestBody r1 = r9.$requestData
            kotlin.Pair r3 = new kotlin.Pair
            java.lang.String r4 = "with"
            java.lang.String r5 = "tracks"
            r3.<init>(r4, r5)
            kotlin.jvm.internal.D r4 = r9.$numOfItemsToFetch
            int r4 = r4.f62967a
            java.lang.String r4 = java.lang.String.valueOf(r4)
            kotlin.Pair r5 = new kotlin.Pair
            java.lang.String r6 = "limit[results:tracks]"
            r5.<init>(r6, r4)
            kotlin.Pair r4 = new kotlin.Pair
            java.lang.String r6 = "extend[albums]"
            java.lang.String r7 = "editorialVideo"
            r4.<init>(r6, r7)
            kotlin.Pair r6 = new kotlin.Pair
            java.lang.String r7 = "include[songs]"
            java.lang.String r8 = "albums"
            r6.<init>(r7, r8)
            kotlin.Pair[] r3 = new kotlin.Pair[]{r3, r5, r4, r6}
            java.util.Map r3 = p042bi.H.s(r3)
            r9.label = r2
            w9.Q r10 = (p455w9.Q) r10
            java.io.Serializable r9 = r10.u0(r1, r3, r9)
            if (r9 != r0) goto L5b
            return r0
        L5b:
            return r9
    }
}
