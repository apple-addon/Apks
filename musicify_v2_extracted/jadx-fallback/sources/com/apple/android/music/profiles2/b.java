package com.apple.android.music.profiles2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.profiles2.ArtistViewModel$fetchDefaultPlayableContent$1$1$1", f = "ArtistViewModel.kt", l = {}, m = "invokeSuspend")
public final class b extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f47944a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.profiles2.ArtistViewModel f47945b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.mediaapi.repository.MediaApiResponse f47946c;

    public b(java.lang.String r1, com.apple.android.music.profiles2.ArtistViewModel r2, com.apple.android.music.mediaapi.repository.MediaApiResponse r3, kotlin.coroutines.Continuation<? super com.apple.android.music.profiles2.b> r4) {
            r0 = this;
            r0.f47944a = r1
            r0.f47945b = r2
            r0.f47946c = r3
            r1 = 2
            r0.<init>(r1, r4)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
            r2 = this;
            com.apple.android.music.profiles2.b r3 = new com.apple.android.music.profiles2.b
            com.apple.android.music.profiles2.ArtistViewModel r0 = r2.f47945b
            com.apple.android.music.mediaapi.repository.MediaApiResponse r1 = r2.f47946c
            java.lang.String r2 = r2.f47944a
            r3.<init>(r2, r0, r1, r4)
            return r3
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            com.apple.android.music.profiles2.b r0 = (com.apple.android.music.profiles2.b) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r3) {
            r2 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            p020ai.r.b(r3)
            java.lang.String r3 = r2.f47944a
            com.apple.android.music.profiles2.ArtistViewModel r0 = r2.f47945b
            java.lang.String r1 = com.apple.android.music.profiles2.ArtistViewModel.access$getLastSeenArtistId$p(r0)
            boolean r3 = kotlin.jvm.internal.l.c(r3, r1)
            if (r3 != 0) goto L16
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
        L16:
            Qj.j0 r3 = com.apple.android.music.profiles2.ArtistViewModel.access$get_defaultPlayableContent$p(r0)
            com.apple.android.music.mediaapi.repository.MediaApiResponse r2 = r2.f47946c
            com.apple.android.music.mediaapi.models.MediaEntity[] r2 = r2.getData()
            if (r2 == 0) goto L47
            java.lang.Object r2 = p042bi.n.S(r2)
            com.apple.android.music.mediaapi.models.MediaEntity r2 = (com.apple.android.music.mediaapi.models.MediaEntity) r2
            if (r2 == 0) goto L47
            java.util.Map r2 = r2.getRelationships()
            if (r2 == 0) goto L47
            java.lang.String r1 = "default-playable-content"
            java.lang.Object r2 = r2.get(r1)
            com.apple.android.music.mediaapi.models.internals.Relationship r2 = (com.apple.android.music.mediaapi.models.internals.Relationship) r2
            if (r2 == 0) goto L47
            com.apple.android.music.mediaapi.models.MediaEntity[] r2 = r2.getEntities()
            if (r2 == 0) goto L47
            java.lang.Object r2 = p042bi.n.S(r2)
            com.apple.android.music.mediaapi.models.MediaEntity r2 = (com.apple.android.music.mediaapi.models.MediaEntity) r2
            goto L48
        L47:
            r2 = 0
        L48:
            r3.setValue(r2)
            r2 = 1
            com.apple.android.music.profiles2.ArtistViewModel.access$setDefaultPlayableContentFetched$p(r0, r2)
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
    }
}
