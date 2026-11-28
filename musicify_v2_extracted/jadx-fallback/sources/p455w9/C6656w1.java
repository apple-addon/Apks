package p455w9;

/* JADX INFO: renamed from: w9.w1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.mediaapi.network.MediaApiImpl$getTransferProgress$2", f = "MediaApiImpl.kt", l = {1387, 1384}, m = "invokeSuspend")
public final class C6656w1 extends p150gi.i implements p308oi.l<kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.models.mli.MliProgress>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public p474x9.P0 f81776a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public java.lang.Long f81777b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public java.lang.String f81778c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f81779d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p455w9.Q f81780e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f81781f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ java.util.LinkedHashMap f81782g;

    public C6656w1(p455w9.Q r1, java.lang.String r2, java.util.LinkedHashMap r3, kotlin.coroutines.Continuation r4) {
            r0 = this;
            r0.f81780e = r1
            r0.f81781f = r2
            r0.f81782g = r3
            r1 = 1
            r0.<init>(r1, r4)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(kotlin.coroutines.Continuation<?> r4) {
            r3 = this;
            w9.w1 r0 = new w9.w1
            java.util.LinkedHashMap r1 = r3.f81782g
            w9.Q r2 = r3.f81780e
            java.lang.String r3 = r3.f81781f
            r0.<init>(r2, r3, r1, r4)
            return r0
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.models.mli.MliProgress> r1) {
            r0 = this;
            kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
            kotlin.coroutines.Continuation r0 = r0.create(r1)
            w9.w1 r0 = (p455w9.C6656w1) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
            r12 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r12.f81779d
            r2 = 2
            r3 = 1
            r4 = 0
            if (r1 == 0) goto L25
            if (r1 == r3) goto L19
            if (r1 != r2) goto L11
            p020ai.r.b(r13)
            goto L63
        L11:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r13)
            throw r12
        L19:
            java.lang.String r1 = r12.f81778c
            java.lang.Long r3 = r12.f81777b
            x9.P0 r5 = r12.f81776a
            p020ai.r.b(r13)
            r7 = r1
            r6 = r3
            goto L4c
        L25:
            p020ai.r.b(r13)
            w9.Q r13 = r12.f81780e
            x9.P0 r5 = r13.f80942e
            if (r5 == 0) goto L66
            long r6 = p455w9.Q.v0()
            java.lang.Long r1 = new java.lang.Long
            r1.<init>(r6)
            java.lang.String r6 = r13.E0()
            r12.f81776a = r5
            r12.f81777b = r1
            r12.f81778c = r6
            r12.f81779d = r3
            java.lang.Object r13 = r13.w0(r12)
            if (r13 != r0) goto L4a
            goto L62
        L4a:
            r7 = r6
            r6 = r1
        L4c:
            r8 = r13
            java.lang.String r8 = (java.lang.String) r8
            r12.f81776a = r4
            r12.f81777b = r4
            r12.f81778c = r4
            r12.f81779d = r2
            java.util.LinkedHashMap r10 = r12.f81782g
            java.lang.String r9 = r12.f81781f
            r11 = r12
            java.lang.Object r13 = r5.t(r6, r7, r8, r9, r10, r11)
            if (r13 != r0) goto L63
        L62:
            return r0
        L63:
            com.apple.android.music.mediaapi.models.mli.MliProgress r13 = (com.apple.android.music.mediaapi.models.mli.MliProgress) r13
            return r13
        L66:
            return r4
    }
}
