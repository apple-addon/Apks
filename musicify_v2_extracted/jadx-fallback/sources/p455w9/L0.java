package p455w9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.mediaapi.network.MediaApiImpl$getRecentlyPlayedTracks$2", f = "MediaApiImpl.kt", l = {485, 482}, m = "invokeSuspend")
public final class L0 extends p150gi.i implements p308oi.l<kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaApiResponse>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public p474x9.P0 f80838a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public java.lang.Long f80839b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public java.lang.String f80840c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f80841d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p455w9.Q f80842e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f80843f;

    public L0(p455w9.Q r1, java.util.Map<java.lang.String, java.lang.String> r2, kotlin.coroutines.Continuation<? super p455w9.L0> r3) {
            r0 = this;
            r0.f80842e = r1
            r0.f80843f = r2
            r1 = 1
            r0.<init>(r1, r3)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(kotlin.coroutines.Continuation<?> r3) {
            r2 = this;
            w9.L0 r0 = new w9.L0
            java.lang.Object r1 = r2.f80843f
            w9.Q r2 = r2.f80842e
            r0.<init>(r2, r1, r3)
            return r0
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaApiResponse> r1) {
            r0 = this;
            kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
            kotlin.coroutines.Continuation r0 = r0.create(r1)
            w9.L0 r0 = (p455w9.L0) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
            r12 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r12.f80841d
            r2 = 2
            r3 = 1
            r4 = 0
            w9.Q r5 = r12.f80842e
            if (r1 == 0) goto L27
            if (r1 == r3) goto L1b
            if (r1 != r2) goto L13
            p020ai.r.b(r13)
            goto L6b
        L13:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r13)
            throw r12
        L1b:
            java.lang.String r1 = r12.f80840c
            java.lang.Long r3 = r12.f80839b
            x9.P0 r6 = r12.f80838a
            p020ai.r.b(r13)
            r7 = r3
        L25:
            r8 = r1
            goto L4d
        L27:
            p020ai.r.b(r13)
            x9.P0 r6 = r5.f80942e
            if (r6 == 0) goto L6e
            long r7 = p455w9.Q.v0()
            java.lang.Long r13 = new java.lang.Long
            r13.<init>(r7)
            java.lang.String r1 = r5.E0()
            r12.f80838a = r6
            r12.f80839b = r13
            r12.f80840c = r1
            r12.f80841d = r3
            java.lang.Object r3 = r5.w0(r12)
            if (r3 != r0) goto L4a
            goto L6a
        L4a:
            r7 = r13
            r13 = r3
            goto L25
        L4d:
            r9 = r13
            java.lang.String r9 = (java.lang.String) r9
            gk.r r13 = p455w9.Q.f80937x
            java.lang.Object r13 = r12.f80843f
            r5.getClass()
            java.util.LinkedHashMap r10 = p455w9.Q.q0(r13)
            r12.f80838a = r4
            r12.f80839b = r4
            r12.f80840c = r4
            r12.f80841d = r2
            r11 = r12
            java.lang.Object r13 = r6.n(r7, r8, r9, r10, r11)
            if (r13 != r0) goto L6b
        L6a:
            return r0
        L6b:
            com.apple.android.music.mediaapi.repository.MediaApiResponse r13 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r13
            return r13
        L6e:
            return r4
    }
}
