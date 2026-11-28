package com.apple.android.music.mediaapi.repository;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "Lcom/apple/android/music/mediaapi/models/internals/Relationship;", "<anonymous>", "(LNj/G;)Lcom/apple/android/music/mediaapi/models/internals/Relationship;"}, k = 3, mv = {2, 1, 0})
@p150gi.e(c = "com.apple.android.music.mediaapi.repository.MediaApiResponse$loadNextPageInternal$2$libraryTracksDeferred$1", f = "MediaApiResponse.kt", l = {}, m = "invokeSuspend")
public final class MediaApiResponse$loadNextPageInternal$2$libraryTracksDeferred$1 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.models.internals.Relationship>, java.lang.Object> {
    final /* synthetic */ com.apple.android.music.mediaapi.models.MediaEntity $it;
    int label;
    final /* synthetic */ com.apple.android.music.mediaapi.repository.MediaApiResponse this$0;

    public MediaApiResponse$loadNextPageInternal$2$libraryTracksDeferred$1(com.apple.android.music.mediaapi.repository.MediaApiResponse r1, com.apple.android.music.mediaapi.models.MediaEntity r2, kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaApiResponse$loadNextPageInternal$2$libraryTracksDeferred$1> r3) {
            r0 = this;
            r0.this$0 = r1
            r0.$it = r2
            r1 = 2
            r0.<init>(r1, r3)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
            r1 = this;
            com.apple.android.music.mediaapi.repository.MediaApiResponse$loadNextPageInternal$2$libraryTracksDeferred$1 r2 = new com.apple.android.music.mediaapi.repository.MediaApiResponse$loadNextPageInternal$2$libraryTracksDeferred$1
            com.apple.android.music.mediaapi.repository.MediaApiResponse r0 = r1.this$0
            com.apple.android.music.mediaapi.models.MediaEntity r1 = r1.$it
            r2.<init>(r0, r1, r3)
            return r2
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final java.lang.Object invoke2(Nj.G r1, kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.models.internals.Relationship> r2) {
            r0 = this;
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            com.apple.android.music.mediaapi.repository.MediaApiResponse$loadNextPageInternal$2$libraryTracksDeferred$1 r0 = (com.apple.android.music.mediaapi.repository.MediaApiResponse$loadNextPageInternal$2$libraryTracksDeferred$1) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p308oi.p
    public /* bridge */ /* synthetic */ java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.models.internals.Relationship> r2) {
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
            if (r0 != 0) goto L12
            p020ai.r.b(r2)
            com.apple.android.music.mediaapi.repository.MediaApiResponse r2 = r1.this$0
            com.apple.android.music.mediaapi.models.MediaEntity r1 = r1.$it
            com.apple.android.music.mediaapi.models.internals.Relationship r1 = com.apple.android.music.mediaapi.repository.MediaApiResponse.access$libraryTracksRelationshipPage(r2, r1)
            return r1
        L12:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r1
    }
}
