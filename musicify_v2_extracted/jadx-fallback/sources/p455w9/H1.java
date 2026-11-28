package p455w9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.mediaapi.network.MediaApiImpl$rawResponseFromUrl$apiCall$1", f = "MediaApiImpl.kt", l = {1064, 1064}, m = "invokeSuspend")
public final class H1 extends p150gi.i implements p308oi.l<kotlin.coroutines.Continuation<? super java.lang.String>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public p474x9.P0 f80751a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public java.lang.Long f80752b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public java.lang.String f80753c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f80754d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f80755e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ p455w9.Q f80756f;

    public H1(java.lang.String r1, kotlin.coroutines.Continuation r2, p455w9.Q r3) {
            r0 = this;
            r0.f80755e = r1
            r0.f80756f = r3
            r1 = 1
            r0.<init>(r1, r2)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(kotlin.coroutines.Continuation<?> r3) {
            r2 = this;
            w9.H1 r0 = new w9.H1
            java.lang.String r1 = r2.f80755e
            w9.Q r2 = r2.f80756f
            r0.<init>(r1, r3, r2)
            return r0
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(kotlin.coroutines.Continuation<? super java.lang.String> r1) {
            r0 = this;
            kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
            kotlin.coroutines.Continuation r0 = r0.create(r1)
            w9.H1 r0 = (p455w9.H1) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
            r11 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r11.f80754d
            r2 = 2
            r3 = 1
            r4 = 0
            if (r1 == 0) goto L25
            if (r1 == r3) goto L19
            if (r1 != r2) goto L11
            p020ai.r.b(r12)
            goto L61
        L11:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L19:
            java.lang.String r1 = r11.f80753c
            java.lang.Long r3 = r11.f80752b
            x9.P0 r5 = r11.f80751a
            p020ai.r.b(r12)
            r7 = r1
            r6 = r3
            goto L4c
        L25:
            p020ai.r.b(r12)
            w9.Q r12 = r11.f80756f
            x9.P0 r5 = r12.f80942e
            if (r5 == 0) goto L64
            long r6 = p455w9.Q.v0()
            java.lang.Long r1 = new java.lang.Long
            r1.<init>(r6)
            java.lang.String r6 = r12.E0()
            r11.f80751a = r5
            r11.f80752b = r1
            r11.f80753c = r6
            r11.f80754d = r3
            java.lang.Object r12 = r12.w0(r11)
            if (r12 != r0) goto L4a
            goto L60
        L4a:
            r7 = r6
            r6 = r1
        L4c:
            r8 = r12
            java.lang.String r8 = (java.lang.String) r8
            r11.f80751a = r4
            r11.f80752b = r4
            r11.f80753c = r4
            r11.f80754d = r2
            java.lang.String r9 = r11.f80755e
            r10 = r11
            java.lang.Object r12 = r5.j(r6, r7, r8, r9, r10)
            if (r12 != r0) goto L61
        L60:
            return r0
        L61:
            java.lang.String r12 = (java.lang.String) r12
            return r12
        L64:
            return r4
    }
}
