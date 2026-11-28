package p455w9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.mediaapi.network.MediaApiImpl$getUserSocialProfile$apiCall$1", f = "MediaApiImpl.kt", l = {848, 845}, m = "invokeSuspend")
public final class A1 extends p150gi.i implements p308oi.l<kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaApiResponse>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public p474x9.Z1 f80592a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public java.lang.Long f80593b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public java.lang.String f80594c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f80595d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p455w9.Q f80596e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ java.util.LinkedHashMap f80597f;

    public A1(p455w9.Q r1, java.util.LinkedHashMap r2, kotlin.coroutines.Continuation r3) {
            r0 = this;
            r0.f80596e = r1
            r0.f80597f = r2
            r1 = 1
            r0.<init>(r1, r3)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(kotlin.coroutines.Continuation<?> r3) {
            r2 = this;
            w9.A1 r0 = new w9.A1
            java.util.LinkedHashMap r1 = r2.f80597f
            w9.Q r2 = r2.f80596e
            r0.<init>(r2, r1, r3)
            return r0
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaApiResponse> r1) {
            r0 = this;
            kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
            kotlin.coroutines.Continuation r0 = r0.create(r1)
            w9.A1 r0 = (p455w9.A1) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
            r12 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r12.f80595d
            r2 = 2
            r3 = 1
            r4 = 0
            w9.Q r5 = r12.f80596e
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
            java.lang.String r1 = r12.f80594c
            java.lang.Long r3 = r12.f80593b
            x9.Z1 r6 = r12.f80592a
            p020ai.r.b(r13)
            r7 = r3
        L25:
            r8 = r1
            goto L4d
        L27:
            p020ai.r.b(r13)
            x9.Z1 r6 = r5.l
            if (r6 == 0) goto L6e
            long r7 = p455w9.Q.v0()
            java.lang.Long r13 = new java.lang.Long
            r13.<init>(r7)
            java.lang.String r1 = r5.E0()
            r12.f80592a = r6
            r12.f80593b = r13
            r12.f80594c = r1
            r12.f80595d = r3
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
            java.util.LinkedHashMap r13 = r12.f80597f
            r5.getClass()
            java.util.LinkedHashMap r10 = p455w9.Q.q0(r13)
            r12.f80592a = r4
            r12.f80593b = r4
            r12.f80594c = r4
            r12.f80595d = r2
            r11 = r12
            java.lang.Object r13 = r6.a(r7, r8, r9, r10, r11)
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
