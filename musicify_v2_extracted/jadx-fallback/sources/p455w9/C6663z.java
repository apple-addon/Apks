package p455w9;

/* JADX INFO: renamed from: w9.z, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.mediaapi.network.MediaApiImpl$fromUrl$apiCall$1", f = "MediaApiImpl.kt", l = {1071, 1071}, m = "invokeSuspend")
public final class C6663z extends p150gi.i implements p308oi.l<kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaApiResponse>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public p474x9.P0 f81833a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public java.lang.Long f81834b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public java.lang.String f81835c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f81836d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p455w9.Q f81837e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f81838f;

    public C6663z(java.lang.String r1, kotlin.coroutines.Continuation r2, p455w9.Q r3) {
            r0 = this;
            r0.f81837e = r3
            r0.f81838f = r1
            r1 = 1
            r0.<init>(r1, r2)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(kotlin.coroutines.Continuation<?> r3) {
            r2 = this;
            w9.z r0 = new w9.z
            w9.Q r1 = r2.f81837e
            java.lang.String r2 = r2.f81838f
            r0.<init>(r2, r3, r1)
            return r0
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaApiResponse> r1) {
            r0 = this;
            kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
            kotlin.coroutines.Continuation r0 = r0.create(r1)
            w9.z r0 = (p455w9.C6663z) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
            r11 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r11.f81836d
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
            java.lang.String r1 = r11.f81835c
            java.lang.Long r3 = r11.f81834b
            x9.P0 r5 = r11.f81833a
            p020ai.r.b(r12)
            r7 = r1
            r6 = r3
            goto L4c
        L25:
            p020ai.r.b(r12)
            w9.Q r12 = r11.f81837e
            x9.P0 r5 = r12.f80942e
            if (r5 == 0) goto L64
            long r6 = p455w9.Q.v0()
            java.lang.Long r1 = new java.lang.Long
            r1.<init>(r6)
            java.lang.String r6 = r12.E0()
            r11.f81833a = r5
            r11.f81834b = r1
            r11.f81835c = r6
            r11.f81836d = r3
            java.lang.Object r12 = r12.w0(r11)
            if (r12 != r0) goto L4a
            goto L60
        L4a:
            r7 = r6
            r6 = r1
        L4c:
            r8 = r12
            java.lang.String r8 = (java.lang.String) r8
            r11.f81833a = r4
            r11.f81834b = r4
            r11.f81835c = r4
            r11.f81836d = r2
            java.lang.String r9 = r11.f81838f
            r10 = r11
            java.lang.Object r12 = r5.e(r6, r7, r8, r9, r10)
            if (r12 != r0) goto L61
        L60:
            return r0
        L61:
            com.apple.android.music.mediaapi.repository.MediaApiResponse r12 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r12
            return r12
        L64:
            return r4
    }
}
