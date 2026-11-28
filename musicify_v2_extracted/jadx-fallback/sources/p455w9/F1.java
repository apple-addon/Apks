package p455w9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.mediaapi.network.MediaApiImpl$queryIntelligencePlaylist$2", f = "MediaApiImpl.kt", l = {1468, 1465}, m = "invokeSuspend")
public final class F1 extends p150gi.i implements p308oi.l<kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.models.anthem.AnthemResponse>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public p474x9.C6791e f80703a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public java.lang.Long f80704b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public java.lang.String f80705c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f80706d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p455w9.Q f80707e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f80708f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ p064ci.c f80709g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ jk.B f80710h;

    public F1(p455w9.Q r1, java.lang.String r2, p064ci.c r3, jk.B r4, kotlin.coroutines.Continuation r5) {
            r0 = this;
            r0.f80707e = r1
            r0.f80708f = r2
            r0.f80709g = r3
            r0.f80710h = r4
            r1 = 1
            r0.<init>(r1, r5)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(kotlin.coroutines.Continuation<?> r7) {
            r6 = this;
            w9.F1 r0 = new w9.F1
            w9.Q r1 = r6.f80707e
            java.lang.String r2 = r6.f80708f
            ci.c r3 = r6.f80709g
            jk.B r4 = r6.f80710h
            r5 = r7
            r0.<init>(r1, r2, r3, r4, r5)
            return r0
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.models.anthem.AnthemResponse> r1) {
            r0 = this;
            kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
            kotlin.coroutines.Continuation r0 = r0.create(r1)
            w9.F1 r0 = (p455w9.F1) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
            r14 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r14.f80706d
            r2 = 2
            r3 = 1
            r4 = 0
            if (r1 == 0) goto L25
            if (r1 == r3) goto L19
            if (r1 != r2) goto L11
            p020ai.r.b(r15)
            goto L67
        L11:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            java.lang.String r15 = "call to 'resume' before 'invoke' with coroutine"
            r14.<init>(r15)
            throw r14
        L19:
            java.lang.String r1 = r14.f80705c
            java.lang.Long r3 = r14.f80704b
            x9.e r5 = r14.f80703a
            p020ai.r.b(r15)
            r7 = r1
            r6 = r3
            goto L4c
        L25:
            p020ai.r.b(r15)
            w9.Q r15 = r14.f80707e
            x9.e r5 = r15.f80952p
            if (r5 == 0) goto L6a
            long r6 = p455w9.Q.v0()
            java.lang.Long r1 = new java.lang.Long
            r1.<init>(r6)
            java.lang.String r6 = r15.E0()
            r14.f80703a = r5
            r14.f80704b = r1
            r14.f80705c = r6
            r14.f80706d = r3
            java.lang.Object r15 = r15.w0(r14)
            if (r15 != r0) goto L4a
            goto L66
        L4a:
            r7 = r6
            r6 = r1
        L4c:
            r8 = r15
            java.lang.String r8 = (java.lang.String) r8
            r14.f80703a = r4
            r14.f80704b = r4
            r14.f80705c = r4
            r14.f80706d = r2
            jk.B r11 = r14.f80710h
            r13 = 3968(0xf80, float:5.56E-42)
            java.lang.String r9 = r14.f80708f
            ci.c r10 = r14.f80709g
            r12 = r14
            java.lang.Object r15 = y9.g.a.a(r5, r6, r7, r8, r9, r10, r11, r12, r13)
            if (r15 != r0) goto L67
        L66:
            return r0
        L67:
            com.apple.android.music.mediaapi.models.anthem.AnthemResponse r15 = (com.apple.android.music.mediaapi.models.anthem.AnthemResponse) r15
            return r15
        L6a:
            return r4
    }
}
