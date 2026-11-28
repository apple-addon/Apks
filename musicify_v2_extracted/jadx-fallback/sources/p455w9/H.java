package p455w9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.mediaapi.network.MediaApiImpl$getArtistDefaultPlayableContent$2", f = "MediaApiImpl.kt", l = {744, 745, 741}, m = "invokeSuspend")
public final class H extends p150gi.i implements p308oi.l<kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaApiResponse>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public p495y9.i f80738a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public java.lang.Long f80739b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public java.lang.String f80740c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public java.lang.String f80741d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f80742e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ p455w9.Q f80743f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f80744g;

    public H(java.lang.String r1, kotlin.coroutines.Continuation r2, p455w9.Q r3) {
            r0 = this;
            r0.f80743f = r3
            r0.f80744g = r1
            r1 = 1
            r0.<init>(r1, r2)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(kotlin.coroutines.Continuation<?> r3) {
            r2 = this;
            w9.H r0 = new w9.H
            w9.Q r1 = r2.f80743f
            java.lang.String r2 = r2.f80744g
            r0.<init>(r2, r3, r1)
            return r0
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaApiResponse> r1) {
            r0 = this;
            kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
            kotlin.coroutines.Continuation r0 = r0.create(r1)
            w9.H r0 = (p455w9.H) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
            r12 = this;
            fi.a r7 = p129fi.a.COROUTINE_SUSPENDED
            int r0 = r12.f80742e
            r1 = 3
            r2 = 2
            r3 = 1
            w9.Q r4 = r12.f80743f
            r5 = 0
            if (r0 == 0) goto L3c
            if (r0 == r3) goto L30
            if (r0 == r2) goto L20
            if (r0 != r1) goto L18
            p020ai.r.b(r13)
            r0 = r13
            goto L91
        L18:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L20:
            java.lang.String r0 = r12.f80741d
            java.lang.String r2 = r12.f80740c
            java.lang.Long r3 = r12.f80739b
            y9.i r4 = r12.f80738a
            p020ai.r.b(r13)
            r10 = r3
            r3 = r0
            r0 = r2
            r2 = r13
            goto L76
        L30:
            java.lang.String r0 = r12.f80740c
            java.lang.Long r3 = r12.f80739b
            y9.i r8 = r12.f80738a
            p020ai.r.b(r13)
            r10 = r3
            r3 = r13
            goto L62
        L3c:
            p020ai.r.b(r13)
            x9.P0 r0 = r4.f80942e
            if (r0 == 0) goto L94
            long r8 = p455w9.Q.v0()
            java.lang.Long r10 = new java.lang.Long
            r10.<init>(r8)
            java.lang.String r8 = r4.E0()
            r12.f80738a = r0
            r12.f80739b = r10
            r12.f80740c = r8
            r12.f80742e = r3
            java.lang.Object r3 = r4.w0(r12)
            if (r3 != r7) goto L5f
            goto L90
        L5f:
            r11 = r8
            r8 = r0
            r0 = r11
        L62:
            java.lang.String r3 = (java.lang.String) r3
            r12.f80738a = r8
            r12.f80739b = r10
            r12.f80740c = r0
            r12.f80741d = r3
            r12.f80742e = r2
            java.lang.Object r2 = r4.f0(r12)
            if (r2 != r7) goto L75
            goto L90
        L75:
            r4 = r8
        L76:
            java.lang.String r2 = (java.lang.String) r2
            r12.f80738a = r5
            r12.f80739b = r5
            r12.f80740c = r5
            r12.f80741d = r5
            r12.f80742e = r1
            java.lang.String r5 = r12.f80744g
            r1 = r2
            r2 = r0
            r0 = r4
            r4 = r1
            r6 = r12
            r1 = r10
            java.lang.Object r0 = r0.f(r1, r2, r3, r4, r5, r6)
            if (r0 != r7) goto L91
        L90:
            return r7
        L91:
            com.apple.android.music.mediaapi.repository.MediaApiResponse r0 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r0
            return r0
        L94:
            return r5
    }
}
