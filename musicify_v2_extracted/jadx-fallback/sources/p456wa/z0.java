package p456wa;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.replayinapp.ReplayShareRemoteDataSource$fetchShareAssets$2", f = "ReplayShareViewModel.kt", l = {137}, m = "invokeSuspend")
public final class z0 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaApiResponse>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f82203a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f82204b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f82205c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f82206d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f82207e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f82208f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f82209g;

    public z0(java.lang.String r1, java.lang.String r2, java.lang.String r3, java.lang.String r4, java.lang.String r5, java.lang.String r6, kotlin.coroutines.Continuation<? super p456wa.z0> r7) {
            r0 = this;
            r0.f82204b = r1
            r0.f82205c = r2
            r0.f82206d = r3
            r0.f82207e = r4
            r0.f82208f = r5
            r0.f82209g = r6
            r1 = 2
            r0.<init>(r1, r7)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r9, kotlin.coroutines.Continuation<?> r10) {
            r8 = this;
            wa.z0 r0 = new wa.z0
            java.lang.String r5 = r8.f82208f
            java.lang.String r6 = r8.f82209g
            java.lang.String r1 = r8.f82204b
            java.lang.String r2 = r8.f82205c
            java.lang.String r3 = r8.f82206d
            java.lang.String r4 = r8.f82207e
            r7 = r10
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaApiResponse> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            wa.z0 r0 = (p456wa.z0) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
            r12 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r12.f82203a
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
            java.lang.StringBuilder r13 = new java.lang.StringBuilder
            java.lang.String r1 = "fetch share asset response: id: "
            r13.<init>(r1)
            java.lang.String r4 = r12.f82204b
            r13.append(r4)
            java.lang.String r1 = ", assetKind: "
            r13.append(r1)
            java.lang.String r1 = r12.f82205c
            r13.append(r1)
            java.lang.String r1 = ", backgroundColorScheme: "
            r13.append(r1)
            java.lang.String r1 = r12.f82206d
            r13.append(r1)
            java.lang.String r1 = ", colorTheme: "
            r13.append(r1)
            java.lang.String r1 = r12.f82207e
            r13.append(r1)
            java.lang.String r13 = r13.toString()
            java.lang.String r1 = "A0"
            com.google.android.exoplayer2.util.Log.d(r1, r13)
            com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder$Companion r13 = com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder.Companion
            w9.a r3 = r13.getMediaApiWithHTTPCache()
            r12.f82203a = r2
            bi.y r10 = p042bi.y.f36259a
            java.lang.String r8 = r12.f82209g
            java.lang.String r9 = r12.f82207e
            java.lang.String r5 = r12.f82205c
            java.lang.String r6 = r12.f82208f
            java.lang.String r7 = r12.f82206d
            r11 = r12
            java.lang.Object r12 = r3.n(r4, r5, r6, r7, r8, r9, r10, r11)
            if (r12 != r0) goto L67
            return r0
        L67:
            return r12
    }
}
