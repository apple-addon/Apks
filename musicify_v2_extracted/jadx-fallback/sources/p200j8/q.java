package p200j8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.concerts.ConcertRemoteDataSource$fetchConcertHubResponse$2", f = "ConcertRemoteDataSource.kt", l = {40}, m = "invokeSuspend")
public final class q extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaApiConcertHubResultsResponse>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f60330a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f60331b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ kotlin.Pair<java.lang.String, java.lang.String> f60332c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ java.util.Set<java.lang.String> f60333d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ java.util.Set<java.lang.String> f60334e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f60335f;

    public q(java.lang.String r1, kotlin.Pair<java.lang.String, java.lang.String> r2, java.util.Set<java.lang.String> r3, java.util.Set<java.lang.String> r4, int r5, kotlin.coroutines.Continuation<? super p200j8.q> r6) {
            r0 = this;
            r0.f60331b = r1
            r0.f60332c = r2
            r0.f60333d = r3
            r0.f60334e = r4
            r0.f60335f = r5
            r1 = 2
            r0.<init>(r1, r6)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r8, kotlin.coroutines.Continuation<?> r9) {
            r7 = this;
            j8.q r0 = new j8.q
            java.util.Set<java.lang.String> r4 = r7.f60334e
            int r5 = r7.f60335f
            java.lang.String r1 = r7.f60331b
            kotlin.Pair<java.lang.String, java.lang.String> r2 = r7.f60332c
            java.util.Set<java.lang.String> r3 = r7.f60333d
            r6 = r9
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaApiConcertHubResultsResponse> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            j8.q r0 = (p200j8.q) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r14) {
            r13 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r13.f60330a
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            p020ai.r.b(r14)
            return r14
        Ld:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r14)
            throw r13
        L15:
            p020ai.r.b(r14)
            kotlin.Pair<java.lang.String, java.lang.String> r14 = r13.f60332c
            if (r14 == 0) goto L22
            java.lang.Object r1 = r14.getFirst()
            java.lang.String r1 = (java.lang.String) r1
        L22:
            if (r14 == 0) goto L2a
            java.lang.Object r1 = r14.getSecond()
            java.lang.String r1 = (java.lang.String) r1
        L2a:
            java.util.Set<java.lang.String> r1 = r13.f60333d
            java.util.Objects.toString(r1)
            java.util.Set<java.lang.String> r3 = r13.f60334e
            java.lang.Iterable r3 = (java.lang.Iterable) r3
            java.util.Set r4 = p042bi.v.Q0(r3)
            kotlin.Pair r5 = new kotlin.Pair
            java.lang.String r3 = "platform"
            java.lang.String r6 = "android"
            r5.<init>(r3, r6)
            kotlin.Pair r6 = new kotlin.Pair
            java.lang.String r3 = "art[url]"
            java.lang.String r7 = "c,f"
            r6.<init>(r3, r7)
            java.lang.String r3 = "artists"
            java.lang.String r7 = "venues"
            java.lang.String[] r3 = new java.lang.String[]{r3, r7}
            java.util.List r3 = p042bi.o.t(r3)
            r7 = r3
            java.lang.Iterable r7 = (java.lang.Iterable) r7
            r10 = 0
            r12 = 62
            java.lang.String r8 = ","
            r9 = 0
            r11 = 0
            java.lang.String r3 = p042bi.v.j0(r7, r8, r9, r10, r11, r12)
            kotlin.Pair r7 = new kotlin.Pair
            java.lang.String r8 = "include[concerts]"
            r7.<init>(r8, r3)
            kotlin.Pair r8 = new kotlin.Pair
            java.lang.String r3 = "extend[concerts]"
            java.lang.String r9 = "tickets,eventDataProviders,editorialArtwork,editorialVideo"
            r8.<init>(r3, r9)
            kotlin.Pair r9 = new kotlin.Pair
            java.lang.String r3 = "extend[artists]"
            java.lang.String r10 = "hero"
            r9.<init>(r3, r10)
            int r3 = r13.f60335f
            java.lang.String r10 = java.lang.String.valueOf(r3)
            r11 = r10
            kotlin.Pair r10 = new kotlin.Pair
            java.lang.String r12 = "limit[concerts-this-week]"
            r10.<init>(r12, r11)
            java.lang.String r3 = java.lang.String.valueOf(r3)
            kotlin.Pair r11 = new kotlin.Pair
            java.lang.String r12 = "limit[concerts-next-week]"
            r11.<init>(r12, r3)
            kotlin.Pair[] r3 = new kotlin.Pair[]{r5, r6, r7, r8, r9, r10, r11}
            java.util.HashMap r3 = p042bi.H.r(r3)
            java.lang.String r5 = r13.f60331b
            java.lang.String r6 = "geoHashLocation"
            r3.put(r6, r5)
            if (r14 == 0) goto Ld7
            java.lang.Object r5 = r14.getFirst()
            java.lang.Object r14 = r14.getSecond()
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            r6.append(r5)
            java.lang.String r5 = ".."
            r6.append(r5)
            r6.append(r14)
            java.lang.String r14 = r6.toString()
            java.lang.String r5 = "filter[date]"
            r3.put(r5, r14)
            java.lang.String r14 = "concerts-this-week"
            r4.remove(r14)
            java.lang.String r14 = "concerts-next-week"
            r4.remove(r14)
            java.lang.String r14 = "more-upcoming-concerts"
            r4.remove(r14)
            goto Ldc
        Ld7:
            java.lang.String r14 = "all-upcoming-concerts"
            r4.remove(r14)
        Ldc:
            r14 = r1
            java.util.Collection r14 = (java.util.Collection) r14
            boolean r14 = r14.isEmpty()
            if (r14 == 0) goto Le6
            goto Lf9
        Le6:
            r5 = r1
            java.lang.Iterable r5 = (java.lang.Iterable) r5
            r8 = 0
            r10 = 62
            java.lang.String r6 = ","
            r7 = 0
            r9 = 0
            java.lang.String r14 = p042bi.v.j0(r5, r6, r7, r8, r9, r10)
            java.lang.String r1 = "filter[genre]"
            r3.put(r1, r14)
        Lf9:
            r7 = 0
            r9 = 62
            java.lang.String r5 = ","
            r6 = 0
            r8 = 0
            java.lang.String r14 = p042bi.v.j0(r4, r5, r6, r7, r8, r9)
            java.lang.String r1 = "containers"
            r3.put(r1, r14)
            com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder$Companion r14 = com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder.Companion
            w9.a r14 = r14.getMediaApiWithHTTPCache()
            r13.f60330a = r2
            java.lang.Object r13 = r14.l0(r3, r13)
            if (r13 != r0) goto L118
            return r0
        L118:
            return r13
    }
}
