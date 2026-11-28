package p455w9;

/* JADX INFO: renamed from: w9.b0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.mediaapi.network.MediaApiImpl$getEntities$2", f = "MediaApiImpl.kt", l = {446, 447, 443}, m = "invokeSuspend")
public final class C6593b0 extends p150gi.i implements p308oi.l<kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaApiResponse>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public p495y9.h f81257a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public java.lang.Long f81258b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public java.lang.String f81259c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public java.lang.String f81260d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f81261e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ p455w9.Q f81262f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f81263g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ java.util.List<java.lang.String> f81264h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ java.util.Map<java.lang.String, java.lang.String> f81265j;

    public C6593b0(p455w9.Q r1, java.lang.String r2, java.util.List<java.lang.String> r3, java.util.Map<java.lang.String, java.lang.String> r4, kotlin.coroutines.Continuation<? super p455w9.C6593b0> r5) {
            r0 = this;
            r0.f81262f = r1
            r0.f81263g = r2
            r0.f81264h = r3
            r0.f81265j = r4
            r1 = 1
            r0.<init>(r1, r5)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(kotlin.coroutines.Continuation<?> r7) {
            r6 = this;
            w9.b0 r0 = new w9.b0
            java.util.List<java.lang.String> r3 = r6.f81264h
            java.util.Map<java.lang.String, java.lang.String> r4 = r6.f81265j
            w9.Q r1 = r6.f81262f
            java.lang.String r2 = r6.f81263g
            r5 = r7
            r0.<init>(r1, r2, r3, r4, r5)
            return r0
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaApiResponse> r1) {
            r0 = this;
            kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
            kotlin.coroutines.Continuation r0 = r0.create(r1)
            w9.b0 r0 = (p455w9.C6593b0) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r19) {
            r18 = this;
            r8 = r18
            fi.a r9 = p129fi.a.COROUTINE_SUSPENDED
            int r0 = r8.f81261e
            r1 = 3
            r2 = 2
            r3 = 1
            r4 = 0
            w9.Q r5 = r8.f81262f
            if (r0 == 0) goto L41
            if (r0 == r3) goto L34
            if (r0 == r2) goto L23
            if (r0 != r1) goto L1b
            p020ai.r.b(r19)
            r0 = r19
            goto Lb2
        L1b:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L23:
            java.lang.String r0 = r8.f81260d
            java.lang.String r2 = r8.f81259c
            java.lang.Long r3 = r8.f81258b
            y9.h r6 = r8.f81257a
            p020ai.r.b(r19)
            r10 = r3
            r3 = r0
            r0 = r2
            r2 = r19
            goto L7c
        L34:
            java.lang.String r0 = r8.f81259c
            java.lang.Long r3 = r8.f81258b
            y9.h r6 = r8.f81257a
            p020ai.r.b(r19)
            r10 = r3
            r3 = r19
            goto L69
        L41:
            p020ai.r.b(r19)
            x9.D r0 = r5.f80948k
            if (r0 == 0) goto Lb5
            long r6 = p455w9.Q.v0()
            java.lang.Long r10 = new java.lang.Long
            r10.<init>(r6)
            java.lang.String r6 = r5.E0()
            r8.f81257a = r0
            r8.f81258b = r10
            r8.f81259c = r6
            r8.f81261e = r3
            java.lang.Object r3 = r5.w0(r8)
            if (r3 != r9) goto L64
            goto Lb1
        L64:
            r17 = r6
            r6 = r0
            r0 = r17
        L69:
            java.lang.String r3 = (java.lang.String) r3
            r8.f81257a = r6
            r8.f81258b = r10
            r8.f81259c = r0
            r8.f81260d = r3
            r8.f81261e = r2
            java.lang.Object r2 = r5.f0(r8)
            if (r2 != r9) goto L7c
            goto Lb1
        L7c:
            java.lang.String r2 = (java.lang.String) r2
            java.util.List<java.lang.String> r7 = r8.f81264h
            r11 = r7
            java.lang.Iterable r11 = (java.lang.Iterable) r11
            r14 = 0
            r15 = 0
            java.lang.String r12 = ","
            r13 = 0
            r16 = 62
            java.lang.String r7 = p042bi.v.j0(r11, r12, r13, r14, r15, r16)
            gk.r r11 = p455w9.Q.f80937x
            r5.getClass()
            java.util.Map<java.lang.String, java.lang.String> r5 = r8.f81265j
            java.util.LinkedHashMap r5 = p455w9.Q.q0(r5)
            r8.f81257a = r4
            r8.f81258b = r4
            r8.f81259c = r4
            r8.f81260d = r4
            r8.f81261e = r1
            r4 = r2
            r2 = r0
            r0 = r6
            r6 = r7
            r7 = r5
            java.lang.String r5 = r8.f81263g
            r1 = r10
            java.lang.Object r0 = r0.c(r1, r2, r3, r4, r5, r6, r7, r8)
            if (r0 != r9) goto Lb2
        Lb1:
            return r9
        Lb2:
            com.apple.android.music.mediaapi.repository.MediaApiResponse r0 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r0
            return r0
        Lb5:
            return r4
    }
}
