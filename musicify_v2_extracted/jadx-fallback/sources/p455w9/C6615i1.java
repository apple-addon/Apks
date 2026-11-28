package p455w9;

/* JADX INFO: renamed from: w9.i1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.mediaapi.network.MediaApiImpl$getSeeAllRecommendation$2", f = "MediaApiImpl.kt", l = {666, 663}, m = "invokeSuspend")
public final class C6615i1 extends p150gi.i implements p308oi.l<kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaApiResponse>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public p474x9.C6787c1 f81444a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public java.lang.Long f81445b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public java.lang.String f81446c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f81447d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p455w9.Q f81448e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f81449f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ java.util.Map<java.lang.String, java.lang.String> f81450g;

    public C6615i1(java.lang.String r1, java.util.Map r2, kotlin.coroutines.Continuation r3, p455w9.Q r4) {
            r0 = this;
            r0.f81448e = r4
            r0.f81449f = r1
            r0.f81450g = r2
            r1 = 1
            r0.<init>(r1, r3)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(kotlin.coroutines.Continuation<?> r4) {
            r3 = this;
            w9.i1 r0 = new w9.i1
            java.lang.String r1 = r3.f81449f
            java.util.Map<java.lang.String, java.lang.String> r2 = r3.f81450g
            w9.Q r3 = r3.f81448e
            r0.<init>(r1, r2, r4, r3)
            return r0
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaApiResponse> r1) {
            r0 = this;
            kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
            kotlin.coroutines.Continuation r0 = r0.create(r1)
            w9.i1 r0 = (p455w9.C6615i1) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r14) {
            r13 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r13.f81447d
            r2 = 2
            r3 = 1
            r4 = 0
            w9.Q r5 = r13.f81448e
            if (r1 == 0) goto L27
            if (r1 == r3) goto L1b
            if (r1 != r2) goto L13
            p020ai.r.b(r14)
            goto L6d
        L13:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r14)
            throw r13
        L1b:
            java.lang.String r1 = r13.f81446c
            java.lang.Long r3 = r13.f81445b
            x9.c1 r6 = r13.f81444a
            p020ai.r.b(r14)
            r7 = r3
        L25:
            r8 = r1
            goto L4d
        L27:
            p020ai.r.b(r14)
            x9.c1 r6 = r5.f80943f
            if (r6 == 0) goto L70
            long r7 = p455w9.Q.v0()
            java.lang.Long r14 = new java.lang.Long
            r14.<init>(r7)
            java.lang.String r1 = r5.E0()
            r13.f81444a = r6
            r13.f81445b = r14
            r13.f81446c = r1
            r13.f81447d = r3
            java.lang.Object r3 = r5.w0(r13)
            if (r3 != r0) goto L4a
            goto L6c
        L4a:
            r7 = r14
            r14 = r3
            goto L25
        L4d:
            r9 = r14
            java.lang.String r9 = (java.lang.String) r9
            gk.r r14 = p455w9.Q.f80937x
            r5.getClass()
            java.util.Map<java.lang.String, java.lang.String> r14 = r13.f81450g
            java.util.LinkedHashMap r11 = p455w9.Q.q0(r14)
            r13.f81444a = r4
            r13.f81445b = r4
            r13.f81446c = r4
            r13.f81447d = r2
            java.lang.String r10 = r13.f81449f
            r12 = r13
            java.lang.Object r14 = r6.d(r7, r8, r9, r10, r11, r12)
            if (r14 != r0) goto L6d
        L6c:
            return r0
        L6d:
            com.apple.android.music.mediaapi.repository.MediaApiResponse r14 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r14
            return r14
        L70:
            return r4
    }
}
