package p455w9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.mediaapi.network.MediaApiImpl$getEditorialGroupingByPlatform$2", f = "MediaApiImpl.kt", l = {990, 991, 987}, m = "invokeSuspend")
public final class Z extends p150gi.i implements p308oi.l<kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaApiResponse>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public p495y9.i f81214a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public java.lang.Long f81215b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public java.lang.String f81216c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public java.lang.String f81217d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f81218e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ p455w9.Q f81219f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f81220g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f81221h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ java.util.LinkedHashMap f81222j;

    public Z(p455w9.Q r1, java.lang.String r2, java.lang.String r3, java.util.LinkedHashMap r4, kotlin.coroutines.Continuation r5) {
            r0 = this;
            r0.f81219f = r1
            r0.f81220g = r2
            r0.f81221h = r3
            r0.f81222j = r4
            r1 = 1
            r0.<init>(r1, r5)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(kotlin.coroutines.Continuation<?> r7) {
            r6 = this;
            w9.Z r0 = new w9.Z
            java.util.LinkedHashMap r4 = r6.f81222j
            w9.Q r1 = r6.f81219f
            java.lang.String r2 = r6.f81220g
            java.lang.String r3 = r6.f81221h
            r5 = r7
            r0.<init>(r1, r2, r3, r4, r5)
            return r0
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaApiResponse> r1) {
            r0 = this;
            kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
            kotlin.coroutines.Continuation r0 = r0.create(r1)
            w9.Z r0 = (p455w9.Z) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
            r12 = this;
            fi.a r9 = p129fi.a.COROUTINE_SUSPENDED
            int r0 = r12.f81218e
            r1 = 3
            r2 = 2
            r3 = 1
            r4 = 0
            w9.Q r5 = r12.f81219f
            if (r0 == 0) goto L3c
            if (r0 == r3) goto L30
            if (r0 == r2) goto L20
            if (r0 != r1) goto L18
            p020ai.r.b(r13)
            r0 = r13
            goto L9c
        L18:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L20:
            java.lang.String r0 = r12.f81217d
            java.lang.String r2 = r12.f81216c
            java.lang.Long r3 = r12.f81215b
            y9.i r6 = r12.f81214a
            p020ai.r.b(r13)
            r10 = r3
            r3 = r0
            r0 = r2
            r2 = r13
            goto L75
        L30:
            java.lang.String r0 = r12.f81216c
            java.lang.Long r3 = r12.f81215b
            y9.i r6 = r12.f81214a
            p020ai.r.b(r13)
            r10 = r3
            r3 = r13
            goto L62
        L3c:
            p020ai.r.b(r13)
            x9.P0 r0 = r5.f80942e
            if (r0 == 0) goto L9f
            long r6 = p455w9.Q.v0()
            java.lang.Long r10 = new java.lang.Long
            r10.<init>(r6)
            java.lang.String r6 = r5.E0()
            r12.f81214a = r0
            r12.f81215b = r10
            r12.f81216c = r6
            r12.f81218e = r3
            java.lang.Object r3 = r5.w0(r12)
            if (r3 != r9) goto L5f
            goto L9b
        L5f:
            r11 = r6
            r6 = r0
            r0 = r11
        L62:
            java.lang.String r3 = (java.lang.String) r3
            r12.f81214a = r6
            r12.f81215b = r10
            r12.f81216c = r0
            r12.f81217d = r3
            r12.f81218e = r2
            java.lang.Object r2 = r5.f0(r12)
            if (r2 != r9) goto L75
            goto L9b
        L75:
            java.lang.String r2 = (java.lang.String) r2
            gk.r r7 = p455w9.Q.f80937x
            java.util.LinkedHashMap r7 = r12.f81222j
            r5.getClass()
            java.util.LinkedHashMap r7 = p455w9.Q.q0(r7)
            r12.f81214a = r4
            r12.f81215b = r4
            r12.f81216c = r4
            r12.f81217d = r4
            r12.f81218e = r1
            java.lang.String r5 = r12.f81220g
            r4 = r2
            r2 = r0
            r0 = r6
            java.lang.String r6 = r12.f81221h
            r8 = r12
            r1 = r10
            java.lang.Object r0 = r0.r(r1, r2, r3, r4, r5, r6, r7, r8)
            if (r0 != r9) goto L9c
        L9b:
            return r9
        L9c:
            com.apple.android.music.mediaapi.repository.MediaApiResponse r0 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r0
            return r0
        L9f:
            return r4
    }
}
