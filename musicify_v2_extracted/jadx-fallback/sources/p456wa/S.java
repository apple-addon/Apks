package p456wa;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.replayinapp.ReplayInAppRemoteDataSource$fetchTabResponse$2", f = "ReplayInAppViewModel.kt", l = {317}, m = "invokeSuspend")
public final class S extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaApiResponse>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f81980a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f81981b;

    public S(java.lang.String r1, kotlin.coroutines.Continuation<? super p456wa.S> r2) {
            r0 = this;
            r0.f81981b = r1
            r1 = 2
            r0.<init>(r1, r2)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
            r0 = this;
            wa.S r1 = new wa.S
            java.lang.String r0 = r0.f81981b
            r1.<init>(r0, r2)
            return r1
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaApiResponse> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            wa.S r0 = (p456wa.S) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
            r10 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r10.f81980a
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            p020ai.r.b(r11)
            return r11
        Ld:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L15:
            p020ai.r.b(r11)
            com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder$Companion r11 = com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder.Companion
            w9.a r11 = r11.getMediaApiWithHTTPCache()
            java.lang.Object r1 = p456wa.t0.f82179a
            java.lang.String r1 = r10.f81981b
            java.lang.String r3 = "year"
            kotlin.jvm.internal.l.g(r1, r3)
            kotlin.Pair r4 = new kotlin.Pair
            java.lang.String r5 = "fields[music-summaries]"
            java.lang.String r6 = "month,year,period,description,listenTimeInMinutes,name"
            r4.<init>(r5, r6)
            kotlin.Pair r5 = new kotlin.Pair
            r5.<init>(r3, r1)
            kotlin.Pair r6 = new kotlin.Pair
            java.lang.String r1 = "period"
            java.lang.String r3 = "month"
            r6.<init>(r1, r3)
            kotlin.Pair r7 = new kotlin.Pair
            java.lang.String r1 = "omit[resource]"
            java.lang.String r3 = "autos"
            r7.<init>(r1, r3)
            kotlin.Pair r8 = new kotlin.Pair
            java.lang.String r1 = "with"
            java.lang.String r3 = "emptyMonths"
            r8.<init>(r1, r3)
            java.lang.String r1 = p456wa.t0.a()
            kotlin.Pair r9 = new kotlin.Pair
            java.lang.String r3 = "timezone"
            r9.<init>(r3, r1)
            kotlin.Pair[] r1 = new kotlin.Pair[]{r4, r5, r6, r7, r8, r9}
            java.util.Map r1 = p042bi.H.s(r1)
            r10.f81980a = r2
            java.lang.Object r10 = r11.j(r1, r10)
            if (r10 != r0) goto L6c
            return r0
        L6c:
            return r10
    }
}
