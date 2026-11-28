package p200j8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.concerts.ConcertRemoteDataSource$fetchConcertHubRoomResponse$2", f = "ConcertRemoteDataSource.kt", l = {60}, m = "invokeSuspend")
public final class r extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaApiConcertHubResultsResponse>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f60336a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f60337b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f60338c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ java.util.Map<java.lang.String, java.lang.String> f60339d;

    public r(java.util.Map r1, java.lang.String r2, java.lang.String r3, kotlin.coroutines.Continuation r4) {
            r0 = this;
            r0.f60337b = r2
            r0.f60338c = r3
            r0.f60339d = r1
            r1 = 2
            r0.<init>(r1, r4)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
            r2 = this;
            j8.r r3 = new j8.r
            java.lang.String r0 = r2.f60338c
            java.util.Map<java.lang.String, java.lang.String> r1 = r2.f60339d
            java.lang.String r2 = r2.f60337b
            r3.<init>(r1, r2, r0, r4)
            return r3
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaApiConcertHubResultsResponse> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            j8.r r0 = (p200j8.r) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
            r12 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r12.f60336a
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            p020ai.r.b(r13)
            return r13
        Ld:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r13)
            throw r12
        L15:
            p020ai.r.b(r13)
            java.util.Map<java.lang.String, java.lang.String> r13 = r12.f60339d
            java.util.LinkedHashMap r13 = p042bi.H.B(r13)
            java.lang.String r1 = r12.f60338c
            java.lang.String r3 = "containerId"
            kotlin.jvm.internal.l.g(r1, r3)
            kotlin.Pair r4 = new kotlin.Pair
            java.lang.String r3 = "platform"
            java.lang.String r5 = "android"
            r4.<init>(r3, r5)
            kotlin.Pair r5 = new kotlin.Pair
            java.lang.String r3 = "art[url]"
            java.lang.String r6 = "c,f"
            r5.<init>(r3, r6)
            java.lang.String r3 = "artists"
            java.lang.String r6 = "venues"
            java.lang.String[] r3 = new java.lang.String[]{r3, r6}
            java.util.List r3 = p042bi.o.t(r3)
            r6 = r3
            java.lang.Iterable r6 = (java.lang.Iterable) r6
            r9 = 0
            r11 = 62
            java.lang.String r7 = ","
            r8 = 0
            r10 = 0
            java.lang.String r3 = p042bi.v.j0(r6, r7, r8, r9, r10, r11)
            kotlin.Pair r6 = new kotlin.Pair
            java.lang.String r7 = "include[concerts]"
            r6.<init>(r7, r3)
            kotlin.Pair r7 = new kotlin.Pair
            java.lang.String r3 = "extend[concerts]"
            java.lang.String r8 = "tickets,eventDataProviders,editorialArtwork,editorialVideo"
            r7.<init>(r3, r8)
            kotlin.Pair r8 = new kotlin.Pair
            java.lang.String r3 = "extend[artists]"
            java.lang.String r9 = "hero"
            r8.<init>(r3, r9)
            kotlin.Pair r9 = new kotlin.Pair
            java.lang.String r3 = "containers"
            r9.<init>(r3, r1)
            kotlin.Pair[] r1 = new kotlin.Pair[]{r4, r5, r6, r7, r8, r9}
            java.util.HashMap r1 = p042bi.H.r(r1)
            java.lang.String r3 = r12.f60337b
            if (r3 == 0) goto L82
            java.lang.String r4 = "geoHashLocation"
            r1.put(r4, r3)
        L82:
            r13.putAll(r1)
            com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder$Companion r1 = com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder.Companion
            w9.a r1 = r1.getMediaApiWithHTTPCache()
            r12.f60336a = r2
            java.lang.Object r12 = r1.l0(r13, r12)
            if (r12 != r0) goto L94
            return r0
        L94:
            return r12
    }
}
