package p455w9;

/* JADX INFO: renamed from: w9.x0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.mediaapi.network.MediaApiImpl$getNextTracks$2", f = "MediaApiImpl.kt", l = {595, 592}, m = "invokeSuspend")
public final class C6658x0 extends p150gi.i implements p308oi.l<kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaApiResponse>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public java.util.LinkedHashMap f81790a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public jk.B f81791b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public p474x9.C6808j1 f81792c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public java.lang.Long f81793d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public java.lang.String f81794e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f81795f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ java.lang.Integer f81796g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ p455w9.Q f81797h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f81798j;

    public C6658x0(java.lang.Integer r1, p455w9.Q r2, java.lang.String r3, kotlin.coroutines.Continuation<? super p455w9.C6658x0> r4) {
            r0 = this;
            r0.f81796g = r1
            r0.f81797h = r2
            r0.f81798j = r3
            r1 = 1
            r0.<init>(r1, r4)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(kotlin.coroutines.Continuation<?> r4) {
            r3 = this;
            w9.x0 r0 = new w9.x0
            w9.Q r1 = r3.f81797h
            java.lang.String r2 = r3.f81798j
            java.lang.Integer r3 = r3.f81796g
            r0.<init>(r3, r1, r2, r4)
            return r0
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaApiResponse> r1) {
            r0 = this;
            kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
            kotlin.coroutines.Continuation r0 = r0.create(r1)
            w9.x0 r0 = (p455w9.C6658x0) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r14) {
            r13 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r13.f81795f
            r2 = 2
            r3 = 1
            r4 = 0
            if (r1 == 0) goto L2c
            if (r1 == r3) goto L1a
            if (r1 != r2) goto L12
            p020ai.r.b(r14)
            goto La8
        L12:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r14)
            throw r13
        L1a:
            java.lang.String r1 = r13.f81794e
            java.lang.Long r3 = r13.f81793d
            x9.j1 r5 = r13.f81792c
            jk.B r6 = r13.f81791b
            java.util.LinkedHashMap r7 = r13.f81790a
            p020ai.r.b(r14)
            r10 = r6
            r11 = r7
            r7 = r1
            r6 = r3
            goto L8f
        L2c:
            p020ai.r.b(r14)
            kotlin.Pair r14 = new kotlin.Pair
            java.lang.String r1 = "extend[albums]"
            java.lang.String r5 = "editorialVideo"
            r14.<init>(r1, r5)
            kotlin.Pair r1 = new kotlin.Pair
            java.lang.String r5 = "include[songs]"
            java.lang.String r6 = "albums"
            r1.<init>(r5, r6)
            kotlin.Pair[] r14 = new kotlin.Pair[]{r14, r1}
            java.util.LinkedHashMap r7 = p042bi.H.t(r14)
            java.lang.Integer r14 = r13.f81796g
            if (r14 == 0) goto L59
            java.lang.String r1 = "limit"
            java.lang.String r14 = r14.toString()
            java.lang.Object r14 = r7.put(r1, r14)
            java.lang.String r14 = (java.lang.String) r14
        L59:
            java.util.regex.Pattern r14 = jk.w.f61470e
            java.lang.String r14 = ""
            jk.w r1 = jk.w.a.b(r14)
            jk.B r6 = jk.C.a.b(r14, r1)
            w9.Q r14 = r13.f81797h
            x9.j1 r5 = r14.f80949m
            if (r5 == 0) goto Lab
            long r8 = p455w9.Q.v0()
            java.lang.Long r1 = new java.lang.Long
            r1.<init>(r8)
            java.lang.String r8 = r14.E0()
            r13.f81790a = r7
            r13.f81791b = r6
            r13.f81792c = r5
            r13.f81793d = r1
            r13.f81794e = r8
            r13.f81795f = r3
            java.lang.Object r14 = r14.w0(r13)
            if (r14 != r0) goto L8b
            goto La7
        L8b:
            r10 = r6
            r11 = r7
            r7 = r8
            r6 = r1
        L8f:
            r8 = r14
            java.lang.String r8 = (java.lang.String) r8
            r13.f81790a = r4
            r13.f81791b = r4
            r13.f81792c = r4
            r13.f81793d = r4
            r13.f81794e = r4
            r13.f81795f = r2
            java.lang.String r9 = r13.f81798j
            r12 = r13
            java.lang.Object r14 = r5.b(r6, r7, r8, r9, r10, r11, r12)
            if (r14 != r0) goto La8
        La7:
            return r0
        La8:
            com.apple.android.music.mediaapi.repository.MediaApiResponse r14 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r14
            return r14
        Lab:
            return r4
    }
}
