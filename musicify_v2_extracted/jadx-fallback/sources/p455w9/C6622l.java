package p455w9;

/* JADX INFO: renamed from: w9.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.mediaapi.network.MediaApiImpl$changeStation$2", f = "MediaApiImpl.kt", l = {575, 572}, m = "invokeSuspend")
public final class C6622l extends p150gi.i implements p308oi.l<kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaApiResponse>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public jk.B f81498a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public p474x9.P0 f81499b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public java.lang.Long f81500c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public java.lang.String f81501d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f81502e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f81503f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ p455w9.Q f81504g;

    public C6622l(java.lang.String r1, kotlin.coroutines.Continuation r2, p455w9.Q r3) {
            r0 = this;
            r0.f81503f = r1
            r0.f81504g = r3
            r1 = 1
            r0.<init>(r1, r2)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(kotlin.coroutines.Continuation<?> r3) {
            r2 = this;
            w9.l r0 = new w9.l
            java.lang.String r1 = r2.f81503f
            w9.Q r2 = r2.f81504g
            r0.<init>(r1, r3, r2)
            return r0
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaApiResponse> r1) {
            r0 = this;
            kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
            kotlin.coroutines.Continuation r0 = r0.create(r1)
            w9.l r0 = (p455w9.C6622l) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r14) {
            r13 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r13.f81502e
            r2 = 2
            r3 = 1
            r4 = 0
            if (r1 == 0) goto L2a
            if (r1 == r3) goto L1a
            if (r1 != r2) goto L12
            p020ai.r.b(r14)
            goto Lc9
        L12:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r14)
            throw r13
        L1a:
            java.lang.String r1 = r13.f81501d
            java.lang.Long r3 = r13.f81500c
            x9.P0 r5 = r13.f81499b
            jk.B r6 = r13.f81498a
            p020ai.r.b(r14)
            r7 = r1
            r10 = r6
            r6 = r3
            goto Lb0
        L2a:
            p020ai.r.b(r14)
            kotlin.Pair r14 = new kotlin.Pair
            java.lang.String r1 = "id"
            java.lang.String r5 = r13.f81503f
            r14.<init>(r1, r5)
            kotlin.Pair r1 = new kotlin.Pair
            java.lang.String r5 = "type"
            java.lang.String r6 = "songs"
            r1.<init>(r5, r6)
            kotlin.Pair[] r14 = new kotlin.Pair[]{r14, r1}
            java.util.Map r14 = p042bi.H.s(r14)
            kotlin.Pair r1 = new kotlin.Pair
            java.lang.String r5 = "currentlyPlaying"
            r1.<init>(r5, r14)
            java.lang.Integer r14 = new java.lang.Integer
            r5 = 0
            r14.<init>(r5)
            kotlin.Pair r5 = new kotlin.Pair
            java.lang.String r6 = "weight"
            r5.<init>(r6, r14)
            kotlin.Pair[] r14 = new kotlin.Pair[]{r1, r5}
            java.util.Map r14 = p042bi.H.s(r14)
            gk.r r1 = p455w9.Q.f80937x
            ik.c r5 = r1.f58901b
            fk.L r6 = new fk.L
            fk.o0 r7 = fk.o0.f58340a
            kotlin.jvm.internal.H r8 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<java.lang.Object> r9 = java.lang.Object.class
            vi.d r8 = r8.b(r9)
            bk.c r5 = Eg.b.d(r5, r8)
            r6.<init>(r7, r5)
            java.lang.String r14 = r1.d(r6, r14)
            java.util.regex.Pattern r1 = jk.w.f61470e
            java.lang.String r1 = "application/json"
            jk.w r1 = jk.w.a.b(r1)
            jk.B r6 = jk.C.a.b(r14, r1)
            w9.Q r14 = r13.f81504g
            x9.P0 r5 = r14.f80942e
            if (r5 == 0) goto Lcc
            long r7 = p455w9.Q.v0()
            java.lang.Long r1 = new java.lang.Long
            r1.<init>(r7)
            java.lang.String r7 = r14.E0()
            r13.f81498a = r6
            r13.f81499b = r5
            r13.f81500c = r1
            r13.f81501d = r7
            r13.f81502e = r3
            java.lang.Object r14 = r14.w0(r13)
            if (r14 != r0) goto Lae
            goto Lc8
        Lae:
            r10 = r6
            r6 = r1
        Lb0:
            r8 = r14
            java.lang.String r8 = (java.lang.String) r8
            bi.y r11 = p042bi.y.f36259a
            r13.f81498a = r4
            r13.f81499b = r4
            r13.f81500c = r4
            r13.f81501d = r4
            r13.f81502e = r2
            java.lang.String r9 = r13.f81503f
            r12 = r13
            java.lang.Object r14 = r5.h(r6, r7, r8, r9, r10, r11, r12)
            if (r14 != r0) goto Lc9
        Lc8:
            return r0
        Lc9:
            com.apple.android.music.mediaapi.repository.MediaApiResponse r14 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r14
            return r14
        Lcc:
            return r4
    }
}
