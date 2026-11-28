package p455w9;

/* JADX INFO: renamed from: w9.t0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.mediaapi.network.MediaApiImpl$getMusicSummariesShareAsset$2", f = "MediaApiImpl.kt", l = {725, 722}, m = "invokeSuspend")
public final class C6646t0 extends p150gi.i implements p308oi.l<kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaApiResponse>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public p474x9.P0 f81690a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public java.lang.Long f81691b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public java.lang.String f81692c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f81693d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p455w9.Q f81694e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f81695f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f81696g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f81697h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f81698j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f81699k;
    public final /* synthetic */ java.lang.String l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final /* synthetic */ java.util.Map<java.lang.String, java.lang.String> f81700x;

    public C6646t0(p455w9.Q r1, java.lang.String r2, java.lang.String r3, java.lang.String r4, java.lang.String r5, java.lang.String r6, java.lang.String r7, java.util.Map<java.lang.String, java.lang.String> r8, kotlin.coroutines.Continuation<? super p455w9.C6646t0> r9) {
            r0 = this;
            r0.f81694e = r1
            r0.f81695f = r2
            r0.f81696g = r3
            r0.f81697h = r4
            r0.f81698j = r5
            r0.f81699k = r6
            r0.l = r7
            r0.f81700x = r8
            r1 = 1
            r0.<init>(r1, r9)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(kotlin.coroutines.Continuation<?> r11) {
            r10 = this;
            w9.t0 r0 = new w9.t0
            java.lang.String r7 = r10.l
            java.util.Map<java.lang.String, java.lang.String> r8 = r10.f81700x
            w9.Q r1 = r10.f81694e
            java.lang.String r2 = r10.f81695f
            java.lang.String r3 = r10.f81696g
            java.lang.String r4 = r10.f81697h
            java.lang.String r5 = r10.f81698j
            java.lang.String r6 = r10.f81699k
            r9 = r11
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            return r0
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaApiResponse> r1) {
            r0 = this;
            kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
            kotlin.coroutines.Continuation r0 = r0.create(r1)
            w9.t0 r0 = (p455w9.C6646t0) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
            r14 = this;
            fi.a r12 = p129fi.a.COROUTINE_SUSPENDED
            int r0 = r14.f81693d
            r1 = 2
            r2 = 1
            r3 = 0
            w9.Q r4 = r14.f81694e
            if (r0 == 0) goto L2a
            if (r0 == r2) goto L1d
            if (r0 != r1) goto L15
            p020ai.r.b(r15)
            r0 = r15
            goto L7e
        L15:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L1d:
            java.lang.String r0 = r14.f81692c
            java.lang.Long r2 = r14.f81691b
            x9.P0 r5 = r14.f81690a
            p020ai.r.b(r15)
            r6 = r5
            r5 = r2
            r2 = r15
            goto L51
        L2a:
            p020ai.r.b(r15)
            x9.P0 r5 = r4.f80942e
            if (r5 == 0) goto L81
            long r6 = p455w9.Q.v0()
            java.lang.Long r0 = new java.lang.Long
            r0.<init>(r6)
            java.lang.String r6 = r4.E0()
            r14.f81690a = r5
            r14.f81691b = r0
            r14.f81692c = r6
            r14.f81693d = r2
            java.lang.Object r2 = r4.w0(r14)
            if (r2 != r12) goto L4d
            goto L7d
        L4d:
            r13 = r5
            r5 = r0
            r0 = r6
            r6 = r13
        L51:
            java.lang.String r2 = (java.lang.String) r2
            gk.r r7 = p455w9.Q.f80937x
            r4.getClass()
            java.util.Map<java.lang.String, java.lang.String> r4 = r14.f81700x
            java.util.LinkedHashMap r10 = p455w9.Q.q0(r4)
            r14.f81690a = r3
            r14.f81691b = r3
            r14.f81692c = r3
            r14.f81693d = r1
            java.lang.String r8 = r14.f81699k
            java.lang.String r9 = r14.l
            java.lang.String r4 = r14.f81695f
            r1 = r5
            java.lang.String r5 = r14.f81696g
            r3 = r2
            r2 = r0
            r0 = r6
            java.lang.String r6 = r14.f81697h
            java.lang.String r7 = r14.f81698j
            r11 = r14
            java.lang.Object r0 = r0.i(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            if (r0 != r12) goto L7e
        L7d:
            return r12
        L7e:
            com.apple.android.music.mediaapi.repository.MediaApiResponse r0 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r0
            return r0
        L81:
            return r3
    }
}
