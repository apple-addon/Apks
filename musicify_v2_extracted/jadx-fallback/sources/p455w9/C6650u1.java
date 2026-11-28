package p455w9;

/* JADX INFO: renamed from: w9.u1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.mediaapi.network.MediaApiImpl$getSyllableLyrics$apiCall$1", f = "MediaApiImpl.kt", l = {424, 425, 421}, m = "invokeSuspend")
public final class C6650u1 extends p150gi.i implements p308oi.l<kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaApiResponse>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public java.util.Map f81728a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public p495y9.i f81729b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public java.lang.Long f81730c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public java.lang.String f81731d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public java.lang.String f81732e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f81733f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ java.lang.String[] f81734g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ java.lang.String[] f81735h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ p455w9.Q f81736j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f81737k;

    public C6650u1(java.lang.String[] r1, java.lang.String[] r2, p455w9.Q r3, java.lang.String r4, kotlin.coroutines.Continuation<? super p455w9.C6650u1> r5) {
            r0 = this;
            r0.f81734g = r1
            r0.f81735h = r2
            r0.f81736j = r3
            r0.f81737k = r4
            r1 = 1
            r0.<init>(r1, r5)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(kotlin.coroutines.Continuation<?> r7) {
            r6 = this;
            w9.u1 r0 = new w9.u1
            w9.Q r3 = r6.f81736j
            java.lang.String r4 = r6.f81737k
            java.lang.String[] r1 = r6.f81734g
            java.lang.String[] r2 = r6.f81735h
            r5 = r7
            r0.<init>(r1, r2, r3, r4, r5)
            return r0
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaApiResponse> r1) {
            r0 = this;
            kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
            kotlin.coroutines.Continuation r0 = r0.create(r1)
            w9.u1 r0 = (p455w9.C6650u1) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r18) {
            r17 = this;
            r7 = r17
            fi.a r8 = p129fi.a.COROUTINE_SUSPENDED
            int r0 = r7.f81733f
            r1 = 3
            r2 = 2
            r3 = 1
            w9.Q r4 = r7.f81736j
            r5 = 0
            if (r0 == 0) goto L4a
            if (r0 == r3) goto L39
            if (r0 == r2) goto L23
            if (r0 != r1) goto L1b
            p020ai.r.b(r18)
            r0 = r18
            goto Le6
        L1b:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L23:
            java.lang.String r0 = r7.f81732e
            java.lang.String r2 = r7.f81731d
            java.lang.Long r3 = r7.f81730c
            y9.i r4 = r7.f81729b
            java.util.Map r6 = r7.f81728a
            java.util.Map r6 = (java.util.Map) r6
            p020ai.r.b(r18)
            r11 = r3
            r3 = r0
            r0 = r2
            r2 = r18
            goto Lca
        L39:
            java.lang.String r0 = r7.f81731d
            java.lang.Long r3 = r7.f81730c
            y9.i r6 = r7.f81729b
            java.util.Map r9 = r7.f81728a
            java.util.Map r9 = (java.util.Map) r9
            p020ai.r.b(r18)
            r11 = r3
            r3 = r18
            goto Lb0
        L4a:
            p020ai.r.b(r18)
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            java.lang.String[] r9 = r7.f81734g
            int r6 = r9.length
            if (r6 != 0) goto L58
            goto L68
        L58:
            r12 = 0
            r13 = 0
            java.lang.String r10 = ","
            r11 = 0
            r14 = 62
            java.lang.String r6 = p042bi.n.b0(r9, r10, r11, r12, r13, r14)
            java.lang.String r9 = "l[lyrics]"
            r0.put(r9, r6)
        L68:
            java.lang.String[] r6 = r7.f81735h
            if (r6 == 0) goto L89
            int r6 = r6.length
            if (r6 != 0) goto L70
            goto L89
        L70:
            java.lang.String r6 = "extend"
            java.lang.String r9 = "ttmlLocalizations"
            r0.put(r6, r9)
            r13 = 0
            r14 = 0
            java.lang.String[] r10 = r7.f81735h
            java.lang.String r11 = ","
            r12 = 0
            r15 = 62
            java.lang.String r6 = p042bi.n.b0(r10, r11, r12, r13, r14, r15)
            java.lang.String r9 = "l[script]"
            r0.put(r9, r6)
        L89:
            x9.P0 r6 = r4.f80942e
            if (r6 == 0) goto Le9
            long r9 = p455w9.Q.v0()
            java.lang.Long r11 = new java.lang.Long
            r11.<init>(r9)
            java.lang.String r9 = r4.E0()
            r7.f81728a = r0
            r7.f81729b = r6
            r7.f81730c = r11
            r7.f81731d = r9
            r7.f81733f = r3
            java.lang.Object r3 = r4.w0(r7)
            if (r3 != r8) goto Lab
            goto Le5
        Lab:
            r16 = r9
            r9 = r0
            r0 = r16
        Lb0:
            java.lang.String r3 = (java.lang.String) r3
            r10 = r9
            java.util.Map r10 = (java.util.Map) r10
            r7.f81728a = r10
            r7.f81729b = r6
            r7.f81730c = r11
            r7.f81731d = r0
            r7.f81732e = r3
            r7.f81733f = r2
            java.lang.Object r2 = r4.f0(r7)
            if (r2 != r8) goto Lc8
            goto Le5
        Lc8:
            r4 = r6
            r6 = r9
        Lca:
            java.lang.String r2 = (java.lang.String) r2
            r7.f81728a = r5
            r7.f81729b = r5
            r7.f81730c = r5
            r7.f81731d = r5
            r7.f81732e = r5
            r7.f81733f = r1
            java.lang.String r5 = r7.f81737k
            r1 = r2
            r2 = r0
            r0 = r4
            r4 = r1
            r1 = r11
            java.lang.Object r0 = r0.x(r1, r2, r3, r4, r5, r6, r7)
            if (r0 != r8) goto Le6
        Le5:
            return r8
        Le6:
            com.apple.android.music.mediaapi.repository.MediaApiResponse r0 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r0
            return r0
        Le9:
            return r5
    }
}
