package Aa;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.room2.PathRoomRemoteDataSource$fetchRoomResponseFlow$1", f = "PathRoomViewModel.kt", l = {148, 152, 156, 151}, m = "invokeSuspend")
public final class p extends p150gi.i implements p308oi.p<Qj.InterfaceC1833h<? super com.apple.android.music.mediaapi.repository.MediaApiResponse>, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Qj.InterfaceC1833h f410a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f411b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f412c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f413d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ java.util.Map<java.lang.String, java.lang.String> f414e;

    public p(java.lang.String r1, java.util.Map<java.lang.String, java.lang.String> r2, kotlin.coroutines.Continuation<? super Aa.p> r3) {
            r0 = this;
            r0.f413d = r1
            r0.f414e = r2
            r1 = 2
            r0.<init>(r1, r3)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
            r2 = this;
            Aa.p r0 = new Aa.p
            java.lang.String r1 = r2.f413d
            java.util.Map<java.lang.String, java.lang.String> r2 = r2.f414e
            r0.<init>(r1, r2, r4)
            r0.f412c = r3
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Qj.InterfaceC1833h<? super com.apple.android.music.mediaapi.repository.MediaApiResponse> r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Qj.h r1 = (Qj.InterfaceC1833h) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            Aa.p r0 = (Aa.p) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
            r8 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r8.f411b
            r2 = 4
            r3 = 3
            r4 = 2
            r5 = 1
            r6 = 0
            if (r1 == 0) goto L30
            if (r1 == r5) goto L2c
            if (r1 == r4) goto L24
            if (r1 == r3) goto L1c
            if (r1 != r2) goto L14
            goto L2c
        L14:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L1c:
            Qj.h r1 = r8.f410a
            java.lang.Object r3 = r8.f412c
            p020ai.r.b(r9)
            goto L6b
        L24:
            java.lang.Object r1 = r8.f412c
            Qj.h r1 = (Qj.InterfaceC1833h) r1
            p020ai.r.b(r9)
            goto L5a
        L2c:
            p020ai.r.b(r9)
            goto L78
        L30:
            p020ai.r.b(r9)
            java.lang.Object r9 = r8.f412c
            Qj.h r9 = (Qj.InterfaceC1833h) r9
            java.lang.String r1 = r8.f413d
            if (r1 != 0) goto L44
            r8.f411b = r5
            java.lang.Object r8 = r9.emit(r6, r8)
            if (r8 != r0) goto L78
            goto L77
        L44:
            com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder$Companion r5 = com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder.Companion
            w9.a r5 = r5.getMediaApiWithHTTPCache()
            r8.f412c = r9
            r8.f411b = r4
            java.util.Map<java.lang.String, java.lang.String> r4 = r8.f414e
            java.lang.Object r1 = r5.T(r8, r1, r4)
            if (r1 != r0) goto L57
            goto L77
        L57:
            r7 = r1
            r1 = r9
            r9 = r7
        L5a:
            r4 = r9
            com.apple.android.music.mediaapi.repository.MediaApiResponse r4 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r4
            r8.f412c = r9
            r8.f410a = r1
            r8.f411b = r3
            java.lang.Object r3 = C9.E.e(r4, r8)
            if (r3 != r0) goto L6a
            goto L77
        L6a:
            r3 = r9
        L6b:
            r8.f412c = r6
            r8.f410a = r6
            r8.f411b = r2
            java.lang.Object r8 = r1.emit(r3, r8)
            if (r8 != r0) goto L78
        L77:
            return r0
        L78:
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
    }
}
