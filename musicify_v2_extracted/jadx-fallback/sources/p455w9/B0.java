package p455w9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.mediaapi.network.MediaApiImpl$getPlaylistCollaboratorsView$2", f = "MediaApiImpl.kt", l = {554, 555, 551}, m = "invokeSuspend")
public final class B0 extends p150gi.i implements p308oi.l<kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaApiResponse>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public java.util.Map f80602a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public p495y9.i f80603b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public java.lang.Long f80604c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public java.lang.String f80605d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public java.lang.String f80606e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f80607f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f80608g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ p455w9.Q f80609h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f80610j;

    public B0(boolean r1, p455w9.Q r2, java.lang.String r3, kotlin.coroutines.Continuation<? super p455w9.B0> r4) {
            r0 = this;
            r0.f80608g = r1
            r0.f80609h = r2
            r0.f80610j = r3
            r1 = 1
            r0.<init>(r1, r4)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(kotlin.coroutines.Continuation<?> r4) {
            r3 = this;
            w9.B0 r0 = new w9.B0
            java.lang.String r1 = r3.f80610j
            boolean r2 = r3.f80608g
            w9.Q r3 = r3.f80609h
            r0.<init>(r2, r3, r1, r4)
            return r0
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaApiResponse> r1) {
            r0 = this;
            kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
            kotlin.coroutines.Continuation r0 = r0.create(r1)
            w9.B0 r0 = (p455w9.B0) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r14) {
            r13 = this;
            fi.a r8 = p129fi.a.COROUTINE_SUSPENDED
            int r0 = r13.f80607f
            r1 = 3
            r2 = 2
            r3 = 1
            w9.Q r4 = r13.f80609h
            r5 = 0
            if (r0 == 0) goto L45
            if (r0 == r3) goto L35
            if (r0 == r2) goto L20
            if (r0 != r1) goto L18
            p020ai.r.b(r14)
            r0 = r14
            goto Lcf
        L18:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L20:
            java.lang.String r0 = r13.f80606e
            java.lang.String r2 = r13.f80605d
            java.lang.Long r3 = r13.f80604c
            y9.i r4 = r13.f80603b
            java.util.Map r6 = r13.f80602a
            java.util.Map r6 = (java.util.Map) r6
            p020ai.r.b(r14)
            r11 = r3
            r3 = r0
            r0 = r2
            r2 = r14
            goto Lb2
        L35:
            java.lang.String r0 = r13.f80605d
            java.lang.Long r3 = r13.f80604c
            y9.i r6 = r13.f80603b
            java.util.Map r9 = r13.f80602a
            java.util.Map r9 = (java.util.Map) r9
            p020ai.r.b(r14)
            r11 = r3
            r3 = r14
            goto L98
        L45:
            p020ai.r.b(r14)
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            java.lang.String r6 = "views"
            java.lang.String r9 = "collaborators"
            r0.put(r6, r9)
            java.lang.String r6 = "with"
            java.lang.String r9 = "lightProfiles"
            r0.put(r6, r9)
            java.lang.String r6 = "limit[collaborators]"
            java.lang.String r9 = "100"
            r0.put(r6, r9)
            boolean r6 = r13.f80608g
            java.lang.String r9 = "extend"
            if (r6 == 0) goto L6e
            java.lang.String r6 = "followState,isOnboarded"
            r0.put(r9, r6)
            goto L73
        L6e:
            java.lang.String r6 = "isOnboarded"
            r0.put(r9, r6)
        L73:
            x9.P0 r6 = r4.f80942e
            if (r6 == 0) goto Ld2
            long r9 = p455w9.Q.v0()
            java.lang.Long r11 = new java.lang.Long
            r11.<init>(r9)
            java.lang.String r9 = r4.E0()
            r13.f80602a = r0
            r13.f80603b = r6
            r13.f80604c = r11
            r13.f80605d = r9
            r13.f80607f = r3
            java.lang.Object r3 = r4.w0(r13)
            if (r3 != r8) goto L95
            goto Lce
        L95:
            r12 = r9
            r9 = r0
            r0 = r12
        L98:
            java.lang.String r3 = (java.lang.String) r3
            r10 = r9
            java.util.Map r10 = (java.util.Map) r10
            r13.f80602a = r10
            r13.f80603b = r6
            r13.f80604c = r11
            r13.f80605d = r0
            r13.f80606e = r3
            r13.f80607f = r2
            java.lang.Object r2 = r4.f0(r13)
            if (r2 != r8) goto Lb0
            goto Lce
        Lb0:
            r4 = r6
            r6 = r9
        Lb2:
            java.lang.String r2 = (java.lang.String) r2
            r13.f80602a = r5
            r13.f80603b = r5
            r13.f80604c = r5
            r13.f80605d = r5
            r13.f80606e = r5
            r13.f80607f = r1
            java.lang.String r5 = r13.f80610j
            r1 = r2
            r2 = r0
            r0 = r4
            r4 = r1
            r7 = r13
            r1 = r11
            java.lang.Object r0 = r0.y(r1, r2, r3, r4, r5, r6, r7)
            if (r0 != r8) goto Lcf
        Lce:
            return r8
        Lcf:
            com.apple.android.music.mediaapi.repository.MediaApiResponse r0 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r0
            return r0
        Ld2:
            return r5
    }
}
