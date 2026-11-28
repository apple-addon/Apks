package p455w9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.mediaapi.network.MediaApiImpl$getRadioGroupings$apiCall$1", f = "MediaApiImpl.kt", l = {946, 947, 943}, m = "invokeSuspend")
public final class F0 extends p150gi.i implements p308oi.l<kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaApiResponse>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public E8.g f80696a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public java.lang.Long f80697b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public java.lang.String f80698c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public java.lang.String f80699d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f80700e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ p455w9.Q f80701f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f80702g;

    public F0(p455w9.Q r1, java.util.Map<java.lang.String, java.lang.String> r2, kotlin.coroutines.Continuation<? super p455w9.F0> r3) {
            r0 = this;
            r0.f80701f = r1
            r0.f80702g = r2
            r1 = 1
            r0.<init>(r1, r3)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(kotlin.coroutines.Continuation<?> r3) {
            r2 = this;
            w9.F0 r0 = new w9.F0
            java.lang.Object r1 = r2.f80702g
            w9.Q r2 = r2.f80701f
            r0.<init>(r2, r1, r3)
            return r0
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaApiResponse> r1) {
            r0 = this;
            kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
            kotlin.coroutines.Continuation r0 = r0.create(r1)
            w9.F0 r0 = (p455w9.F0) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
            r12 = this;
            fi.a r7 = p129fi.a.COROUTINE_SUSPENDED
            int r0 = r12.f80700e
            r1 = 3
            r2 = 2
            r3 = 1
            r4 = 0
            w9.Q r5 = r12.f80701f
            if (r0 == 0) goto L3c
            if (r0 == r3) goto L30
            if (r0 == r2) goto L20
            if (r0 != r1) goto L18
            p020ai.r.b(r13)
            r0 = r13
            goto L98
        L18:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L20:
            java.lang.String r0 = r12.f80699d
            java.lang.String r2 = r12.f80698c
            java.lang.Long r3 = r12.f80697b
            E8.g r8 = r12.f80696a
            p020ai.r.b(r13)
            r10 = r3
            r3 = r0
            r0 = r2
            r2 = r13
            goto L75
        L30:
            java.lang.String r0 = r12.f80698c
            java.lang.Long r3 = r12.f80697b
            E8.g r8 = r12.f80696a
            p020ai.r.b(r13)
            r10 = r3
            r3 = r13
            goto L62
        L3c:
            p020ai.r.b(r13)
            E8.g r0 = r5.f80950n
            if (r0 == 0) goto L9b
            long r8 = p455w9.Q.v0()
            java.lang.Long r10 = new java.lang.Long
            r10.<init>(r8)
            java.lang.String r8 = r5.E0()
            r12.f80696a = r0
            r12.f80697b = r10
            r12.f80698c = r8
            r12.f80700e = r3
            java.lang.Object r3 = r5.w0(r12)
            if (r3 != r7) goto L5f
            goto L97
        L5f:
            r11 = r8
            r8 = r0
            r0 = r11
        L62:
            java.lang.String r3 = (java.lang.String) r3
            r12.f80696a = r8
            r12.f80697b = r10
            r12.f80698c = r0
            r12.f80699d = r3
            r12.f80700e = r2
            java.lang.Object r2 = r5.f0(r12)
            if (r2 != r7) goto L75
            goto L97
        L75:
            java.lang.String r2 = (java.lang.String) r2
            gk.r r9 = p455w9.Q.f80937x
            java.lang.Object r9 = r12.f80702g
            r5.getClass()
            java.util.LinkedHashMap r5 = p455w9.Q.q0(r9)
            r12.f80696a = r4
            r12.f80697b = r4
            r12.f80698c = r4
            r12.f80699d = r4
            r12.f80700e = r1
            r6 = r12
            r4 = r2
            r1 = r10
            r2 = r0
            r0 = r8
            java.lang.Object r0 = r0.f(r1, r2, r3, r4, r5, r6)
            if (r0 != r7) goto L98
        L97:
            return r7
        L98:
            com.apple.android.music.mediaapi.repository.MediaApiResponse r0 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r0
            return r0
        L9b:
            return r4
    }
}
