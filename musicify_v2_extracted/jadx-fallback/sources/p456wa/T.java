package p456wa;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.replayinapp.ReplayInAppRemoteDataSource$fetchYearMenuResponse$1", f = "ReplayInAppViewModel.kt", l = {310, 310}, m = "invokeSuspend")
public final class T extends p150gi.i implements p308oi.p<Qj.InterfaceC1833h<? super com.apple.android.music.mediaapi.repository.MediaApiResponse>, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f81982a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f81983b;

    public T() {
            r0 = this;
            r0 = 0
            throw r0
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
            r1 = this;
            wa.T r1 = new wa.T
            r0 = 2
            r1.<init>(r0, r3)
            r1.f81983b = r2
            return r1
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Qj.InterfaceC1833h<? super com.apple.android.music.mediaapi.repository.MediaApiResponse> r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Qj.h r1 = (Qj.InterfaceC1833h) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            wa.T r0 = (p456wa.T) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            r5 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r5.f81982a
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L20
            if (r1 == r3) goto L18
            if (r1 != r2) goto L10
            p020ai.r.b(r6)
            goto L47
        L10:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L18:
            java.lang.Object r1 = r5.f81983b
            Qj.h r1 = (Qj.InterfaceC1833h) r1
            p020ai.r.b(r6)
            goto L3b
        L20:
            p020ai.r.b(r6)
            java.lang.Object r6 = r5.f81983b
            r1 = r6
            Qj.h r1 = (Qj.InterfaceC1833h) r1
            com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder$Companion r6 = com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder.Companion
            w9.a r6 = r6.getMediaApiWithHTTPCache()
            java.lang.Object r4 = p456wa.t0.f82179a
            r5.f81983b = r1
            r5.f81982a = r3
            java.lang.Object r6 = r6.j(r4, r5)
            if (r6 != r0) goto L3b
            goto L46
        L3b:
            r3 = 0
            r5.f81983b = r3
            r5.f81982a = r2
            java.lang.Object r5 = r1.emit(r6, r5)
            if (r5 != r0) goto L47
        L46:
            return r0
        L47:
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
    }
}
