package com.apple.android.music.collection.mediaapi.viewmodel;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.collection.mediaapi.viewmodel.AlbumViewModel$loadDataFromRepo$4$1$1", f = "AlbumViewModel.kt", l = {350}, m = "invokeSuspend")
public final class e extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f39617a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f39618b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.collection.mediaapi.viewmodel.AlbumViewModel f39619c;

    public e(java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity> r1, com.apple.android.music.collection.mediaapi.viewmodel.AlbumViewModel r2, kotlin.coroutines.Continuation<? super com.apple.android.music.collection.mediaapi.viewmodel.e> r3) {
            r0 = this;
            r0.f39618b = r1
            r0.f39619c = r2
            r1 = 2
            r0.<init>(r1, r3)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
            r1 = this;
            com.apple.android.music.collection.mediaapi.viewmodel.e r2 = new com.apple.android.music.collection.mediaapi.viewmodel.e
            java.lang.Object r0 = r1.f39618b
            com.apple.android.music.collection.mediaapi.viewmodel.AlbumViewModel r1 = r1.f39619c
            r2.<init>(r0, r1, r3)
            return r2
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            com.apple.android.music.collection.mediaapi.viewmodel.e r0 = (com.apple.android.music.collection.mediaapi.viewmodel.e) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r5) {
            r4 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r4.f39617a
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            p020ai.r.b(r5)     // Catch: java.lang.Exception -> L4d
            goto L49
        Ld:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L15:
            p020ai.r.b(r5)
            com.apple.android.music.collection.mediaapi.viewmodel.AlbumViewModel.access$getTAG$cp()
            java.lang.Object r5 = r4.f39618b
            r5.size()
            com.apple.android.medialibrary.library.MediaLibrary r5 = com.apple.android.medialibrary.library.a.d0()     // Catch: java.lang.Exception -> L4d
            if (r5 != 0) goto L29
            kotlin.Unit r4 = kotlin.Unit.f62964a     // Catch: java.lang.Exception -> L4d
            return r4
        L29:
            com.apple.android.music.collection.mediaapi.viewmodel.AlbumViewModel r1 = r4.f39619c     // Catch: java.lang.Exception -> L4d
            com.apple.android.music.mediaapi.models.Album r1 = r1.getData()     // Catch: java.lang.Exception -> L4d
            r3 = 0
            if (r1 == 0) goto L36
            com.apple.android.music.model.CollectionItemView r3 = com.apple.android.music.mediaapi.models.MediaEntity.toCollectionItemView$default(r1, r3, r2, r3)     // Catch: java.lang.Exception -> L4d
        L36:
            M6.d r1 = M6.d.a(r3)     // Catch: java.lang.Exception -> L4d
            com.apple.android.medialibrary.library.a r5 = (com.apple.android.medialibrary.library.a) r5     // Catch: java.lang.Exception -> L4d
            zh.m r5 = r5.u0(r1)     // Catch: java.lang.Exception -> L4d
            r4.f39617a = r2     // Catch: java.lang.Exception -> L4d
            java.lang.Object r5 = com.apple.android.music.utils.P0.a(r5, r4)     // Catch: java.lang.Exception -> L4d
            if (r5 != r0) goto L49
            return r0
        L49:
            kotlin.jvm.internal.l.d(r5)     // Catch: java.lang.Exception -> L4d
            goto L54
        L4d:
            r4 = move-exception
            com.apple.android.music.collection.mediaapi.viewmodel.AlbumViewModel.access$getTAG$cp()
            r4.getMessage()
        L54:
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
    }
}
