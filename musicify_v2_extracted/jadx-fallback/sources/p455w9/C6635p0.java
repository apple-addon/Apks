package p455w9;

/* JADX INFO: renamed from: w9.p0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.mediaapi.network.MediaApiImpl$getMusicSummaries$2", f = "MediaApiImpl.kt", l = {706, 703}, m = "invokeSuspend")
public final class C6635p0 extends p150gi.i implements p308oi.l<kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaApiResponse>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public p474x9.P0 f81597a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public java.lang.Long f81598b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public java.lang.String f81599c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f81600d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p455w9.Q f81601e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f81602f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ java.util.HashMap f81603g;

    public C6635p0(p455w9.Q r1, java.lang.String r2, java.util.HashMap r3, kotlin.coroutines.Continuation r4) {
            r0 = this;
            r0.f81601e = r1
            r0.f81602f = r2
            r0.f81603g = r3
            r1 = 1
            r0.<init>(r1, r4)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(kotlin.coroutines.Continuation<?> r4) {
            r3 = this;
            w9.p0 r0 = new w9.p0
            java.util.HashMap r1 = r3.f81603g
            w9.Q r2 = r3.f81601e
            java.lang.String r3 = r3.f81602f
            r0.<init>(r2, r3, r1, r4)
            return r0
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaApiResponse> r1) {
            r0 = this;
            kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
            kotlin.coroutines.Continuation r0 = r0.create(r1)
            w9.p0 r0 = (p455w9.C6635p0) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r14) {
            r13 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r13.f81600d
            r2 = 2
            r3 = 1
            r4 = 0
            w9.Q r5 = r13.f81601e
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
            java.lang.String r1 = r13.f81599c
            java.lang.Long r3 = r13.f81598b
            x9.P0 r6 = r13.f81597a
            p020ai.r.b(r14)
            r7 = r3
        L25:
            r8 = r1
            goto L4d
        L27:
            p020ai.r.b(r14)
            x9.P0 r6 = r5.f80942e
            if (r6 == 0) goto L70
            long r7 = p455w9.Q.v0()
            java.lang.Long r14 = new java.lang.Long
            r14.<init>(r7)
            java.lang.String r1 = r5.E0()
            r13.f81597a = r6
            r13.f81598b = r14
            r13.f81599c = r1
            r13.f81600d = r3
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
            java.util.HashMap r14 = r13.f81603g
            r5.getClass()
            java.util.LinkedHashMap r11 = p455w9.Q.q0(r14)
            r13.f81597a = r4
            r13.f81598b = r4
            r13.f81599c = r4
            r13.f81600d = r2
            java.lang.String r10 = r13.f81602f
            r12 = r13
            java.lang.Object r14 = r6.v(r7, r8, r9, r10, r11, r12)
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
