package p200j8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.concerts.ConcertRemoteDataSource$fetchArtistConcertRoom$1", f = "ConcertRemoteDataSource.kt", l = {83, 87, 87}, m = "invokeSuspend")
public final class n extends p150gi.i implements p308oi.p<Qj.InterfaceC1833h<? super com.apple.android.music.mediaapi.repository.MediaApiResponse>, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f60321a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f60322b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f60323c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f60324d;

    public n(java.lang.String r1, java.lang.String r2, kotlin.coroutines.Continuation<? super p200j8.n> r3) {
            r0 = this;
            r0.f60323c = r1
            r0.f60324d = r2
            r1 = 2
            r0.<init>(r1, r3)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
            r2 = this;
            j8.n r0 = new j8.n
            java.lang.String r1 = r2.f60323c
            java.lang.String r2 = r2.f60324d
            r0.<init>(r1, r2, r4)
            r0.f60322b = r3
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Qj.InterfaceC1833h<? super com.apple.android.music.mediaapi.repository.MediaApiResponse> r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Qj.h r1 = (Qj.InterfaceC1833h) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            j8.n r0 = (p200j8.n) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r19) {
            r18 = this;
            r0 = r18
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f60321a
            r3 = 0
            r4 = 3
            r5 = 2
            r6 = 1
            if (r2 == 0) goto L2b
            if (r2 == r6) goto L26
            if (r2 == r5) goto L1b
            if (r2 != r4) goto L13
            goto L26
        L13:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L1b:
            java.lang.Object r2 = r0.f60322b
            Qj.h r2 = (Qj.InterfaceC1833h) r2
            p020ai.r.b(r19)
            r5 = r19
            goto Lc4
        L26:
            p020ai.r.b(r19)
            goto Lcf
        L2b:
            p020ai.r.b(r19)
            java.lang.Object r2 = r0.f60322b
            Qj.h r2 = (Qj.InterfaceC1833h) r2
            java.lang.String r7 = r0.f60323c
            if (r7 != 0) goto L40
            r0.f60321a = r6
            java.lang.Object r0 = r2.emit(r3, r0)
            if (r0 != r1) goto Lcf
            goto Lce
        L40:
            java.lang.String r6 = "all-upcoming-concerts"
            java.lang.String[] r6 = new java.lang.String[]{r6}
            java.util.ArrayList r8 = p042bi.o.v(r6)
            kotlin.Pair r6 = new kotlin.Pair
            java.lang.String r9 = "platform"
            java.lang.String r10 = "android"
            r6.<init>(r9, r10)
            kotlin.Pair r9 = new kotlin.Pair
            java.lang.String r10 = "art[url]"
            java.lang.String r11 = "c,f"
            r9.<init>(r10, r11)
            kotlin.Pair r10 = new kotlin.Pair
            java.lang.String r11 = "extend[concerts]"
            java.lang.String r12 = "tickets,eventDataProviders"
            r10.<init>(r11, r12)
            java.lang.String r11 = "artists"
            java.lang.String r12 = "venues"
            java.lang.String[] r11 = new java.lang.String[]{r11, r12}
            java.util.List r11 = p042bi.o.t(r11)
            r12 = r11
            java.lang.Iterable r12 = (java.lang.Iterable) r12
            r15 = 0
            r17 = 62
            java.lang.String r13 = ","
            r14 = 0
            r16 = 0
            java.lang.String r11 = p042bi.v.j0(r12, r13, r14, r15, r16, r17)
            kotlin.Pair r12 = new kotlin.Pair
            java.lang.String r13 = "include[concerts]"
            r12.<init>(r13, r11)
            kotlin.Pair[] r6 = new kotlin.Pair[]{r6, r9, r10, r12}
            java.util.HashMap r6 = p042bi.H.r(r6)
            java.lang.String r9 = r0.f60324d
            if (r9 == 0) goto L9d
            java.lang.String r10 = "nearby-upcoming-concerts"
            r8.add(r10)
            java.lang.String r10 = "geoHashLocation"
            r6.put(r10, r9)
        L9d:
            r11 = 0
            r13 = 62
            java.lang.String r9 = ","
            r10 = 0
            r12 = 0
            java.lang.String r8 = p042bi.v.j0(r8, r9, r10, r11, r12, r13)
            java.lang.String r9 = "views"
            r6.put(r9, r8)
            com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder$Companion r8 = com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder.Companion
            w9.a r8 = r8.getMediaApiWithHTTPCache()
            com.apple.android.music.mediaapi.models.Type r9 = com.apple.android.music.mediaapi.models.Type.ARTISTS
            java.lang.String r9 = r9.getType()
            r0.f60322b = r2
            r0.f60321a = r5
            java.lang.Object r5 = r8.b0(r0, r9, r7, r6)
            if (r5 != r1) goto Lc4
            goto Lce
        Lc4:
            r0.f60322b = r3
            r0.f60321a = r4
            java.lang.Object r0 = r2.emit(r5, r0)
            if (r0 != r1) goto Lcf
        Lce:
            return r1
        Lcf:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }
}
