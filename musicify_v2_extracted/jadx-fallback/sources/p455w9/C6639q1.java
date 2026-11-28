package p455w9;

/* JADX INFO: renamed from: w9.q1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.mediaapi.network.MediaApiImpl$getSocialSearchResults$2", f = "MediaApiImpl.kt", l = {1148, 1149, 1145}, m = "invokeSuspend")
public final class C6639q1 extends p150gi.i implements p308oi.l<kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaApiSearchResultsResponse>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public p495y9.i f81631a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public java.lang.Long f81632b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public java.lang.String f81633c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public java.lang.String f81634d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f81635e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ p455w9.Q f81636f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f81637g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ java.util.Map<java.lang.String, java.lang.String> f81638h;

    public C6639q1(java.lang.String r1, java.util.Map r2, kotlin.coroutines.Continuation r3, p455w9.Q r4) {
            r0 = this;
            r0.f81636f = r4
            r0.f81637g = r1
            r0.f81638h = r2
            r1 = 1
            r0.<init>(r1, r3)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(kotlin.coroutines.Continuation<?> r4) {
            r3 = this;
            w9.q1 r0 = new w9.q1
            java.lang.String r1 = r3.f81637g
            java.util.Map<java.lang.String, java.lang.String> r2 = r3.f81638h
            w9.Q r3 = r3.f81636f
            r0.<init>(r1, r2, r4, r3)
            return r0
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaApiSearchResultsResponse> r1) {
            r0 = this;
            kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
            kotlin.coroutines.Continuation r0 = r0.create(r1)
            w9.q1 r0 = (p455w9.C6639q1) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
            r12 = this;
            fi.a r8 = p129fi.a.COROUTINE_SUSPENDED
            int r0 = r12.f81635e
            r1 = 3
            r2 = 2
            r3 = 1
            r4 = 0
            w9.Q r5 = r12.f81636f
            if (r0 == 0) goto L3e
            if (r0 == r3) goto L31
            if (r0 == r2) goto L20
            if (r0 != r1) goto L18
            p020ai.r.b(r13)
            r0 = r13
            goto L9d
        L18:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L20:
            java.lang.String r0 = r12.f81634d
            java.lang.String r2 = r12.f81633c
            java.lang.Long r3 = r12.f81632b
            y9.i r6 = r12.f81631a
            p020ai.r.b(r13)
            r9 = r6
            r6 = r3
            r3 = r0
            r0 = r2
            r2 = r13
            goto L77
        L31:
            java.lang.String r0 = r12.f81633c
            java.lang.Long r3 = r12.f81632b
            y9.i r6 = r12.f81631a
            p020ai.r.b(r13)
            r9 = r6
            r6 = r3
            r3 = r13
            goto L64
        L3e:
            p020ai.r.b(r13)
            x9.P0 r0 = r5.f80942e
            if (r0 == 0) goto La0
            long r9 = p455w9.Q.v0()
            java.lang.Long r6 = new java.lang.Long
            r6.<init>(r9)
            java.lang.String r9 = r5.E0()
            r12.f81631a = r0
            r12.f81632b = r6
            r12.f81633c = r9
            r12.f81635e = r3
            java.lang.Object r3 = r5.w0(r12)
            if (r3 != r8) goto L61
            goto L9c
        L61:
            r11 = r9
            r9 = r0
            r0 = r11
        L64:
            java.lang.String r3 = (java.lang.String) r3
            r12.f81631a = r9
            r12.f81632b = r6
            r12.f81633c = r0
            r12.f81634d = r3
            r12.f81635e = r2
            java.lang.Object r2 = r5.f0(r12)
            if (r2 != r8) goto L77
            goto L9c
        L77:
            java.lang.String r2 = (java.lang.String) r2
            gk.r r10 = p455w9.Q.f80937x
            r5.getClass()
            java.util.Map<java.lang.String, java.lang.String> r5 = r12.f81638h
            java.util.LinkedHashMap r5 = p455w9.Q.q0(r5)
            r12.f81631a = r4
            r12.f81632b = r4
            r12.f81633c = r4
            r12.f81634d = r4
            r12.f81635e = r1
            r1 = r6
            r6 = r5
            java.lang.String r5 = r12.f81637g
            r7 = r12
            r4 = r2
            r2 = r0
            r0 = r9
            java.lang.Object r0 = r0.k(r1, r2, r3, r4, r5, r6, r7)
            if (r0 != r8) goto L9d
        L9c:
            return r8
        L9d:
            com.apple.android.music.mediaapi.repository.MediaApiSearchResultsResponse r0 = (com.apple.android.music.mediaapi.repository.MediaApiSearchResultsResponse) r0
            return r0
        La0:
            return r4
    }
}
