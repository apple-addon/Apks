package p455w9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.mediaapi.network.MediaApiImpl$getAutoPlay$2", f = "MediaApiImpl.kt", l = {511, 508}, m = "invokeSuspend")
public final class J extends p150gi.i implements p308oi.l<kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaApiAutoPlayResponse>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public jk.B f80784a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public p474x9.P0 f80785b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public java.lang.Long f80786c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public java.lang.String f80787d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f80788e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.mediaapi.models.AutoPlayRequestBody f80789f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ p455w9.Q f80790g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f80791h;

    public J(com.apple.android.music.mediaapi.models.AutoPlayRequestBody r1, p455w9.Q r2, java.util.Map<java.lang.String, java.lang.String> r3, kotlin.coroutines.Continuation<? super p455w9.J> r4) {
            r0 = this;
            r0.f80789f = r1
            r0.f80790g = r2
            r0.f80791h = r3
            r1 = 1
            r0.<init>(r1, r4)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(kotlin.coroutines.Continuation<?> r4) {
            r3 = this;
            w9.J r0 = new w9.J
            java.lang.Object r1 = r3.f80791h
            com.apple.android.music.mediaapi.models.AutoPlayRequestBody r2 = r3.f80789f
            w9.Q r3 = r3.f80790g
            r0.<init>(r2, r3, r1, r4)
            return r0
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaApiAutoPlayResponse> r1) {
            r0 = this;
            kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
            kotlin.coroutines.Continuation r0 = r0.create(r1)
            w9.J r0 = (p455w9.J) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r14) {
            r13 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r13.f80788e
            r2 = 2
            r3 = 1
            w9.Q r4 = r13.f80790g
            r5 = 0
            if (r1 == 0) goto L2b
            if (r1 == r3) goto L1c
            if (r1 != r2) goto L14
            p020ai.r.b(r14)
            goto L91
        L14:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r14)
            throw r13
        L1c:
            java.lang.String r1 = r13.f80787d
            java.lang.Long r3 = r13.f80786c
            x9.P0 r6 = r13.f80785b
            jk.B r7 = r13.f80784a
            p020ai.r.b(r14)
            r10 = r7
            r7 = r3
        L29:
            r8 = r1
            goto L71
        L2b:
            p020ai.r.b(r14)
            gk.r r14 = p455w9.Q.f80937x
            r14.getClass()
            com.apple.android.music.mediaapi.models.AutoPlayRequestBody$Companion r1 = com.apple.android.music.mediaapi.models.AutoPlayRequestBody.Companion
            bk.c r1 = r1.serializer()
            com.apple.android.music.mediaapi.models.AutoPlayRequestBody r6 = r13.f80789f
            java.lang.String r14 = r14.d(r1, r6)
            java.util.regex.Pattern r1 = jk.w.f61470e
            java.lang.String r1 = "application/json"
            jk.w r1 = jk.w.a.b(r1)
            jk.B r7 = jk.C.a.b(r14, r1)
            x9.P0 r6 = r4.f80942e
            if (r6 == 0) goto L94
            long r8 = p455w9.Q.v0()
            java.lang.Long r14 = new java.lang.Long
            r14.<init>(r8)
            java.lang.String r1 = r4.E0()
            r13.f80784a = r7
            r13.f80785b = r6
            r13.f80786c = r14
            r13.f80787d = r1
            r13.f80788e = r3
            java.lang.Object r3 = r4.w0(r13)
            if (r3 != r0) goto L6d
            goto L90
        L6d:
            r10 = r7
            r7 = r14
            r14 = r3
            goto L29
        L71:
            r9 = r14
            java.lang.String r9 = (java.lang.String) r9
            gk.r r14 = p455w9.Q.f80937x
            java.lang.Object r14 = r13.f80791h
            r4.getClass()
            java.util.LinkedHashMap r11 = p455w9.Q.q0(r14)
            r13.f80784a = r5
            r13.f80785b = r5
            r13.f80786c = r5
            r13.f80787d = r5
            r13.f80788e = r2
            r12 = r13
            java.lang.Object r14 = r6.A(r7, r8, r9, r10, r11, r12)
            if (r14 != r0) goto L91
        L90:
            return r0
        L91:
            com.apple.android.music.mediaapi.repository.MediaApiAutoPlayResponse r14 = (com.apple.android.music.mediaapi.repository.MediaApiAutoPlayResponse) r14
            return r14
        L94:
            return r5
    }
}
