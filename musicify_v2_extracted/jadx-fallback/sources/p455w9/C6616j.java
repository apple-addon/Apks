package p455w9;

/* JADX INFO: renamed from: w9.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.mediaapi.network.MediaApiImpl$cancelFollowRequests$apiCall$1", f = "MediaApiImpl.kt", l = {915, 915}, m = "invokeSuspend")
public final class C6616j extends p150gi.i implements p308oi.l<kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaApiResponse>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public p474x9.Z1 f81451a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public java.lang.Long f81452b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public java.lang.String f81453c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f81454d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p455w9.Q f81455e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ java.util.List<java.lang.String> f81456f;

    public C6616j(p455w9.Q r1, java.util.List<java.lang.String> r2, kotlin.coroutines.Continuation<? super p455w9.C6616j> r3) {
            r0 = this;
            r0.f81455e = r1
            r0.f81456f = r2
            r1 = 1
            r0.<init>(r1, r3)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(kotlin.coroutines.Continuation<?> r3) {
            r2 = this;
            w9.j r0 = new w9.j
            w9.Q r1 = r2.f81455e
            java.util.List<java.lang.String> r2 = r2.f81456f
            r0.<init>(r1, r2, r3)
            return r0
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaApiResponse> r1) {
            r0 = this;
            kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
            kotlin.coroutines.Continuation r0 = r0.create(r1)
            w9.j r0 = (p455w9.C6616j) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
            r12 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r12.f81454d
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
            java.lang.String r1 = r12.f81453c
            java.lang.Long r3 = r12.f81452b
            x9.Z1 r5 = r12.f81451a
            p020ai.r.b(r13)
            r7 = r1
            r6 = r3
            goto L4c
        L25:
            p020ai.r.b(r13)
            w9.Q r13 = r12.f81455e
            x9.Z1 r5 = r13.l
            if (r5 == 0) goto L66
            long r6 = p455w9.Q.v0()
            java.lang.Long r1 = new java.lang.Long
            r1.<init>(r6)
            java.lang.String r6 = r13.E0()
            r12.f81451a = r5
            r12.f81452b = r1
            r12.f81453c = r6
            r12.f81454d = r3
            java.lang.Object r13 = r13.w0(r12)
            if (r13 != r0) goto L4a
            goto L62
        L4a:
            r7 = r6
            r6 = r1
        L4c:
            r8 = r13
            java.lang.String r8 = (java.lang.String) r8
            r12.f81451a = r4
            r12.f81452b = r4
            r12.f81453c = r4
            r12.f81454d = r2
            java.lang.String r9 = "application/json"
            java.util.List<java.lang.String> r10 = r12.f81456f
            r11 = r12
            java.lang.Object r13 = r5.d(r6, r7, r8, r9, r10, r11)
            if (r13 != r0) goto L63
        L62:
            return r0
        L63:
            com.apple.android.music.mediaapi.repository.MediaApiResponse r13 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r13
            return r13
        L66:
            return r4
    }
}
