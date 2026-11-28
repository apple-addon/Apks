package com.apple.android.music.mediaapi.repository;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;", "<anonymous>", "(LNj/G;)Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;"}, k = 3, mv = {2, 1, 0})
@p150gi.e(c = "com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl$searchStoreWithSocial$1$socialSearchResponse$1", f = "MediaApiSearchSessionImpl.kt", l = {156}, m = "invokeSuspend")
public final class MediaApiSearchSessionImpl$searchStoreWithSocial$1$socialSearchResponse$1 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaApiSearchResultsResponse>, java.lang.Object> {
    final /* synthetic */ java.lang.String $searchTerm;
    final /* synthetic */ java.util.Map<java.lang.String, java.lang.String> $socialQueryParams;
    long J$0;
    int label;
    final /* synthetic */ com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl this$0;

    public MediaApiSearchSessionImpl$searchStoreWithSocial$1$socialSearchResponse$1(com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl r1, java.lang.String r2, java.util.Map<java.lang.String, java.lang.String> r3, kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl$searchStoreWithSocial$1$socialSearchResponse$1> r4) {
            r0 = this;
            r0.this$0 = r1
            r0.$searchTerm = r2
            r0.$socialQueryParams = r3
            r1 = 2
            r0.<init>(r1, r4)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
            r2 = this;
            com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl$searchStoreWithSocial$1$socialSearchResponse$1 r3 = new com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl$searchStoreWithSocial$1$socialSearchResponse$1
            com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl r0 = r2.this$0
            java.lang.String r1 = r2.$searchTerm
            java.util.Map<java.lang.String, java.lang.String> r2 = r2.$socialQueryParams
            r3.<init>(r0, r1, r2, r4)
            return r3
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final java.lang.Object invoke2(Nj.G r1, kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaApiSearchResultsResponse> r2) {
            r0 = this;
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl$searchStoreWithSocial$1$socialSearchResponse$1 r0 = (com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl$searchStoreWithSocial$1$socialSearchResponse$1) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p308oi.p
    public /* bridge */ /* synthetic */ java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaApiSearchResultsResponse> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            java.lang.Object r0 = r0.invoke2(r1, r2)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            r6 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r6.label
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            p020ai.r.b(r7)
            goto L45
        Ld:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L15:
            p020ai.r.b(r7)
            long r3 = java.lang.System.currentTimeMillis()
            boolean r7 = A.b.g()
            if (r7 == 0) goto L48
            com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl r7 = r6.this$0
            s9.c r7 = com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl.access$getMediaApiSharedPreferences$p(r7)
            if (r7 == 0) goto L48
            boolean r7 = r7.d()
            if (r7 != r2) goto L48
            com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl r7 = r6.this$0
            w9.a r7 = com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl.access$getMediaApi$p(r7)
            java.lang.String r1 = r6.$searchTerm
            java.util.Map<java.lang.String, java.lang.String> r5 = r6.$socialQueryParams
            r6.J$0 = r3
            r6.label = r2
            java.lang.Object r7 = r7.e0(r6, r1, r5)
            if (r7 != r0) goto L45
            return r0
        L45:
            com.apple.android.music.mediaapi.repository.MediaApiSearchResultsResponse r7 = (com.apple.android.music.mediaapi.repository.MediaApiSearchResultsResponse) r7
            goto L49
        L48:
            r7 = 0
        L49:
            com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl.access$getTAG$cp()
            java.lang.System.currentTimeMillis()
            java.lang.Thread r6 = java.lang.Thread.currentThread()
            r6.getName()
            return r7
    }
}
