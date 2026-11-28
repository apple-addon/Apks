package p200j8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.concerts.ConcertRemoteDataSource$fetchConcert$1", f = "ConcertRemoteDataSource.kt", l = {69, 73, 73}, m = "invokeSuspend")
public final class p extends p150gi.i implements p308oi.p<Qj.InterfaceC1833h<? super com.apple.android.music.mediaapi.repository.MediaApiResponse>, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f60327a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f60328b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f60329c;

    public p(java.lang.String r1, kotlin.coroutines.Continuation<? super p200j8.p> r2) {
            r0 = this;
            r0.f60329c = r1
            r1 = 2
            r0.<init>(r1, r2)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
            r1 = this;
            j8.p r0 = new j8.p
            java.lang.String r1 = r1.f60329c
            r0.<init>(r1, r3)
            r0.f60328b = r2
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Qj.InterfaceC1833h<? super com.apple.android.music.mediaapi.repository.MediaApiResponse> r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Qj.h r1 = (Qj.InterfaceC1833h) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            j8.p r0 = (p200j8.p) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r20) {
            r19 = this;
            r0 = r19
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f60327a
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
            java.lang.Object r2 = r0.f60328b
            Qj.h r2 = (Qj.InterfaceC1833h) r2
            p020ai.r.b(r20)
            r5 = r20
            goto Lcc
        L26:
            p020ai.r.b(r20)
            goto Ld7
        L2b:
            p020ai.r.b(r20)
            java.lang.Object r2 = r0.f60328b
            Qj.h r2 = (Qj.InterfaceC1833h) r2
            java.lang.String r7 = r0.f60329c
            if (r7 != 0) goto L40
            r0.f60327a = r6
            java.lang.Object r0 = r2.emit(r3, r0)
            if (r0 != r1) goto Ld7
            goto Ld6
        L40:
            kotlin.Pair r8 = new kotlin.Pair
            java.lang.String r6 = "platform"
            java.lang.String r9 = "android"
            r8.<init>(r6, r9)
            java.lang.String r6 = "playlists"
            java.lang.String r9 = "artists"
            java.lang.String r10 = "venues"
            java.lang.String[] r6 = new java.lang.String[]{r9, r10, r6}
            java.util.List r6 = p042bi.o.t(r6)
            r11 = r6
            java.lang.Iterable r11 = (java.lang.Iterable) r11
            r14 = 0
            r16 = 62
            java.lang.String r12 = ","
            r13 = 0
            r15 = 0
            java.lang.String r6 = p042bi.v.j0(r11, r12, r13, r14, r15, r16)
            kotlin.Pair r11 = new kotlin.Pair
            java.lang.String r12 = "include"
            r11.<init>(r12, r6)
            kotlin.Pair r6 = new kotlin.Pair
            java.lang.String r12 = "views"
            java.lang.String r13 = "more-upcoming-concerts"
            r6.<init>(r12, r13)
            r12 = r11
            kotlin.Pair r11 = new kotlin.Pair
            java.lang.String r13 = "extend"
            java.lang.String r14 = "tickets,eventDataProviders"
            r11.<init>(r13, r14)
            java.lang.String[] r9 = new java.lang.String[]{r9, r10}
            java.util.List r9 = p042bi.o.t(r9)
            r13 = r9
            java.lang.Iterable r13 = (java.lang.Iterable) r13
            r16 = 0
            r18 = 62
            java.lang.String r14 = ","
            r15 = 0
            r17 = 0
            java.lang.String r9 = p042bi.v.j0(r13, r14, r15, r16, r17, r18)
            r10 = r12
            kotlin.Pair r12 = new kotlin.Pair
            java.lang.String r13 = "include[concerts]"
            r12.<init>(r13, r9)
            kotlin.Pair r13 = new kotlin.Pair
            java.lang.String r9 = "include[artists]"
            java.lang.String r14 = "default-playable-content"
            r13.<init>(r9, r14)
            kotlin.Pair r14 = new kotlin.Pair
            java.lang.String r9 = "limit[more-upcoming-concerts]"
            java.lang.String r15 = "5"
            r14.<init>(r9, r15)
            r9 = r10
            r10 = r6
            kotlin.Pair[] r6 = new kotlin.Pair[]{r8, r9, r10, r11, r12, r13, r14}
            java.util.Map r6 = p042bi.H.s(r6)
            com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder$Companion r8 = com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder.Companion
            w9.a r8 = r8.getMediaApiWithHTTPCache()
            r0.f60328b = r2
            r0.f60327a = r5
            java.lang.Object r5 = r8.I(r0, r7, r6)
            if (r5 != r1) goto Lcc
            goto Ld6
        Lcc:
            r0.f60328b = r3
            r0.f60327a = r4
            java.lang.Object r0 = r2.emit(r5, r0)
            if (r0 != r1) goto Ld7
        Ld6:
            return r1
        Ld7:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }
}
