package com.apple.android.music.collection.mediaapi.viewmodel;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel$getPlaylistData$1$2$2", f = "PlaylistViewModel.kt", l = {641}, m = "invokeSuspend")
public final class r extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f39639a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel f39640b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.mediaapi.repository.MediaApiResponse f39641c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd f39642d;

    public r(com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r1, com.apple.android.music.mediaapi.repository.MediaApiResponse r2, com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd r3, kotlin.coroutines.Continuation<? super com.apple.android.music.collection.mediaapi.viewmodel.r> r4) {
            r0 = this;
            r0.f39640b = r1
            r0.f39641c = r2
            r0.f39642d = r3
            r1 = 2
            r0.<init>(r1, r4)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
            r2 = this;
            com.apple.android.music.collection.mediaapi.viewmodel.r r3 = new com.apple.android.music.collection.mediaapi.viewmodel.r
            com.apple.android.music.mediaapi.repository.MediaApiResponse r0 = r2.f39641c
            com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd r1 = r2.f39642d
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r2 = r2.f39640b
            r3.<init>(r2, r0, r1, r4)
            return r3
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            com.apple.android.music.collection.mediaapi.viewmodel.r r0 = (com.apple.android.music.collection.mediaapi.viewmodel.r) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            r5 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r5.f39639a
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r2 = r5.f39640b
            com.apple.android.music.mediaapi.repository.MediaApiResponse r3 = r5.f39641c
            r4 = 1
            if (r1 == 0) goto L19
            if (r1 != r4) goto L11
            p020ai.r.b(r6)
            goto L36
        L11:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L19:
            p020ai.r.b(r6)
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel.access$getTAG$cp()
            com.apple.android.music.mediaapi.models.MediaEntity[] r6 = r3.getData()
            if (r6 == 0) goto L2c
            java.lang.Object r6 = p042bi.n.S(r6)
            com.apple.android.music.mediaapi.models.MediaEntity r6 = (com.apple.android.music.mediaapi.models.MediaEntity) r6
            goto L2d
        L2c:
            r6 = 0
        L2d:
            r5.f39639a = r4
            java.lang.Object r6 = com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel.access$fetchLibraryArtworksIfNeeded(r2, r6, r5)
            if (r6 != r0) goto L36
            return r0
        L36:
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel.access$getTAG$cp()
            java.util.concurrent.atomic.AtomicBoolean r6 = com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel.access$isCatalogSubmitted(r2)
            java.util.Objects.toString(r6)
            java.util.concurrent.atomic.AtomicBoolean r6 = com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel.access$isCatalogSubmitted(r2)
            boolean r6 = r6.get()
            if (r6 != 0) goto L53
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel.access$getTAG$cp()
            com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd r5 = r5.f39642d
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel.access$submitPlaylistResponse(r2, r3, r5)
            goto L60
        L53:
            java.lang.String r5 = com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel.access$getTAG$cp()
            java.lang.String r6 = "Skipping library response - catalog already submitted"
            int r5 = android.util.Log.d(r5, r6)
            Nj.K.c(r5)
        L60:
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
    }
}
