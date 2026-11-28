package p456wa;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.replayinapp.ReplayInAppRemoteDataSource$fetchTabContentResponse$2", f = "ReplayInAppViewModel.kt", l = {338, 339}, m = "invokeSuspend")
public final class Q extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaApiResponse>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public java.lang.Object f81972a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f81973b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p456wa.B0 f81974c;

    public Q(p456wa.B0 r1, kotlin.coroutines.Continuation<? super p456wa.Q> r2) {
            r0 = this;
            r0.f81974c = r1
            r1 = 2
            r0.<init>(r1, r2)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
            r0 = this;
            wa.Q r1 = new wa.Q
            wa.B0 r0 = r0.f81974c
            r1.<init>(r0, r2)
            return r1
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaApiResponse> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            wa.Q r0 = (p456wa.Q) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r27) {
            r26 = this;
            r0 = r26
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f81973b
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L23
            if (r2 == r4) goto L1c
            if (r2 != r3) goto L14
            java.lang.Object r0 = r0.f81972a
            p020ai.r.b(r27)
            return r0
        L14:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L1c:
            p020ai.r.b(r27)
            r2 = r27
            goto L12d
        L23:
            p020ai.r.b(r27)
            wa.B0 r2 = r0.f81974c
            r2.getClass()
            java.lang.String r5 = r2.getId()
            java.util.HashMap r6 = new java.util.HashMap
            r6.<init>()
            boolean r7 = r2 instanceof p456wa.Q0
            java.lang.String r8 = "limit[achieved-milestones]"
            java.lang.String r9 = "limit[achieved-and-in-progress-milestones]"
            java.lang.String r10 = "meta"
            java.lang.String r11 = "12"
            java.lang.String r12 = "limit[top-artists]"
            java.lang.String r13 = "10"
            java.lang.String r14 = "limit[top-albums]"
            java.lang.String r15 = "views"
            if (r7 == 0) goto Lc6
            java.lang.Object r7 = p456wa.t0.f82179a
            wa.Q0 r2 = (p456wa.Q0) r2
            boolean r2 = r2.f81977c
            if (r2 == 0) goto L53
            java.lang.String r7 = "top-albums,top-album-by-month,top-artists,top-artist-by-month,top-playlists,top-songs,top-song-by-month,top-stations,top-genres,achieved-and-in-progress-milestones,year-summary-comparison"
            goto L55
        L53:
            java.lang.String r7 = "top-albums,top-album-by-month,top-artists,top-artist-by-month,top-playlists,top-songs,top-song-by-month,top-stations,top-genres,achieved-milestones,year-summary-comparison"
        L55:
            kotlin.Pair r3 = new kotlin.Pair
            r3.<init>(r15, r7)
            kotlin.Pair r7 = new kotlin.Pair
            r7.<init>(r14, r13)
            kotlin.Pair r14 = new kotlin.Pair
            r14.<init>(r12, r13)
            kotlin.Pair r12 = new kotlin.Pair
            java.lang.String r15 = "limit[top-playlists]"
            r12.<init>(r15, r13)
            kotlin.Pair r15 = new kotlin.Pair
            java.lang.String r4 = "limit[top-stations]"
            r15.<init>(r4, r13)
            kotlin.Pair r4 = new kotlin.Pair
            r27 = r2
            java.lang.String r2 = "limit[top-songs]"
            r4.<init>(r2, r11)
            kotlin.Pair r2 = new kotlin.Pair
            r16 = r3
            java.lang.String r3 = "limit[top-album-by-month]"
            r2.<init>(r3, r13)
            kotlin.Pair r3 = new kotlin.Pair
            r22 = r2
            java.lang.String r2 = "limit[top-artist-by-month]"
            r3.<init>(r2, r13)
            kotlin.Pair r2 = new kotlin.Pair
            r23 = r3
            java.lang.String r3 = "limit[top-song-by-month]"
            r2.<init>(r3, r11)
            kotlin.Pair r3 = new kotlin.Pair
            java.lang.String r11 = "highlightReel,replayPlaylist"
            r3.<init>(r10, r11)
            r24 = r2
            r25 = r3
            r21 = r4
            r17 = r7
            r19 = r12
            r18 = r14
            r20 = r15
            kotlin.Pair[] r2 = new kotlin.Pair[]{r16, r17, r18, r19, r20, r21, r22, r23, r24, r25}
            java.util.Map r2 = p042bi.H.s(r2)
            if (r27 == 0) goto Lba
            java.util.Map r3 = F9.d.a(r9, r13)
            goto Lbe
        Lba:
            java.util.Map r3 = F9.d.a(r8, r13)
        Lbe:
            java.util.LinkedHashMap r2 = p042bi.H.v(r2, r3)
            r6.putAll(r2)
            goto L118
        Lc6:
            boolean r3 = r2 instanceof p456wa.C6690m
            if (r3 == 0) goto L10f
            java.lang.Object r3 = p456wa.t0.f82179a
            wa.m r2 = (p456wa.C6690m) r2
            boolean r2 = r2.f82106c
            if (r2 == 0) goto Ld5
            java.lang.String r3 = "top-artists,top-songs-for-months,top-albums,achieved-and-in-progress-milestones"
            goto Ld7
        Ld5:
            java.lang.String r3 = "top-artists,top-songs-for-months,top-albums,achieved-milestones"
        Ld7:
            kotlin.Pair r4 = new kotlin.Pair
            r4.<init>(r15, r3)
            kotlin.Pair r3 = new kotlin.Pair
            r3.<init>(r14, r13)
            kotlin.Pair r7 = new kotlin.Pair
            r7.<init>(r12, r13)
            kotlin.Pair r12 = new kotlin.Pair
            java.lang.String r14 = "limit[top-songs-for-months]"
            r12.<init>(r14, r11)
            kotlin.Pair r11 = new kotlin.Pair
            java.lang.String r14 = "replayPlaylist"
            r11.<init>(r10, r14)
            kotlin.Pair[] r3 = new kotlin.Pair[]{r4, r3, r7, r12, r11}
            java.util.Map r3 = p042bi.H.s(r3)
            if (r2 == 0) goto L103
            java.util.Map r2 = F9.d.a(r9, r13)
            goto L107
        L103:
            java.util.Map r2 = F9.d.a(r8, r13)
        L107:
            java.util.LinkedHashMap r2 = p042bi.H.v(r3, r2)
            r6.putAll(r2)
            goto L118
        L10f:
            boolean r2 = r2 instanceof p456wa.C6666a
            if (r2 == 0) goto L13d
            java.lang.Object r2 = p456wa.t0.f82180b
            r6.putAll(r2)
        L118:
            java.lang.Object r2 = p456wa.t0.f82181c
            r6.putAll(r2)
            com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder$Companion r2 = com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder.Companion
            w9.a r2 = r2.getMediaApiWithHTTPCache()
            r3 = 1
            r0.f81973b = r3
            java.lang.Object r2 = r2.c(r5, r6, r0)
            if (r2 != r1) goto L12d
            goto L13b
        L12d:
            r3 = r2
            com.apple.android.music.mediaapi.repository.MediaApiResponse r3 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r3
            r0.f81972a = r2
            r4 = 2
            r0.f81973b = r4
            java.lang.Object r0 = C9.E.e(r3, r0)
            if (r0 != r1) goto L13c
        L13b:
            return r1
        L13c:
            return r2
        L13d:
            ai.n r0 = new ai.n
            r0.<init>()
            throw r0
    }
}
