package p455w9;

/* JADX INFO: renamed from: w9.f0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.mediaapi.network.MediaApiImpl$getEntity$5", f = "MediaApiImpl.kt", l = {377, 378, 374}, m = "invokeSuspend")
public final class C6605f0 extends p150gi.i implements p308oi.l<kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaApiResponse>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public p495y9.h f81356a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public java.lang.Long f81357b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public java.lang.String f81358c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public java.lang.String f81359d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f81360e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ p455w9.Q f81361f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f81362g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f81363h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f81364j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ java.util.Map<java.lang.String, java.lang.String> f81365k;

    public C6605f0(p455w9.Q r1, java.lang.String r2, java.lang.String r3, java.lang.String r4, java.util.Map<java.lang.String, java.lang.String> r5, kotlin.coroutines.Continuation<? super p455w9.C6605f0> r6) {
            r0 = this;
            r0.f81361f = r1
            r0.f81362g = r2
            r0.f81363h = r3
            r0.f81364j = r4
            r0.f81365k = r5
            r1 = 1
            r0.<init>(r1, r6)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(kotlin.coroutines.Continuation<?> r8) {
            r7 = this;
            w9.f0 r0 = new w9.f0
            java.lang.String r4 = r7.f81364j
            java.util.Map<java.lang.String, java.lang.String> r5 = r7.f81365k
            w9.Q r1 = r7.f81361f
            java.lang.String r2 = r7.f81362g
            java.lang.String r3 = r7.f81363h
            r6 = r8
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return r0
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaApiResponse> r1) {
            r0 = this;
            kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
            kotlin.coroutines.Continuation r0 = r0.create(r1)
            w9.f0 r0 = (p455w9.C6605f0) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
            r12 = this;
            fi.a r10 = p129fi.a.COROUTINE_SUSPENDED
            int r0 = r12.f81360e
            r1 = 3
            r2 = 2
            r3 = 1
            r4 = 0
            w9.Q r5 = r12.f81361f
            if (r0 == 0) goto L3c
            if (r0 == r3) goto L30
            if (r0 == r2) goto L20
            if (r0 != r1) goto L18
            p020ai.r.b(r13)
            r0 = r13
            goto L9f
        L18:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L20:
            java.lang.String r0 = r12.f81359d
            java.lang.String r2 = r12.f81358c
            java.lang.Long r3 = r12.f81357b
            y9.h r6 = r12.f81356a
            p020ai.r.b(r13)
            r8 = r3
            r3 = r0
            r0 = r2
            r2 = r13
            goto L75
        L30:
            java.lang.String r0 = r12.f81358c
            java.lang.Long r3 = r12.f81357b
            y9.h r6 = r12.f81356a
            p020ai.r.b(r13)
            r8 = r3
            r3 = r13
            goto L62
        L3c:
            p020ai.r.b(r13)
            x9.D r0 = r5.f80948k
            if (r0 == 0) goto La2
            long r6 = p455w9.Q.v0()
            java.lang.Long r8 = new java.lang.Long
            r8.<init>(r6)
            java.lang.String r6 = r5.E0()
            r12.f81356a = r0
            r12.f81357b = r8
            r12.f81358c = r6
            r12.f81360e = r3
            java.lang.Object r3 = r5.w0(r12)
            if (r3 != r10) goto L5f
            goto L9e
        L5f:
            r11 = r6
            r6 = r0
            r0 = r11
        L62:
            java.lang.String r3 = (java.lang.String) r3
            r12.f81356a = r6
            r12.f81357b = r8
            r12.f81358c = r0
            r12.f81359d = r3
            r12.f81360e = r2
            java.lang.Object r2 = r5.f0(r12)
            if (r2 != r10) goto L75
            goto L9e
        L75:
            java.lang.String r2 = (java.lang.String) r2
            gk.r r7 = p455w9.Q.f80937x
            r5.getClass()
            java.util.Map<java.lang.String, java.lang.String> r5 = r12.f81365k
            java.util.LinkedHashMap r5 = p455w9.Q.q0(r5)
            r12.f81356a = r4
            r12.f81357b = r4
            r12.f81358c = r4
            r12.f81359d = r4
            r12.f81360e = r1
            r4 = r2
            r2 = r0
            r0 = r6
            java.lang.String r6 = r12.f81363h
            java.lang.String r7 = r12.f81364j
            r1 = r8
            r8 = r5
            java.lang.String r5 = r12.f81362g
            r9 = r12
            java.lang.Object r0 = r0.d(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            if (r0 != r10) goto L9f
        L9e:
            return r10
        L9f:
            com.apple.android.music.mediaapi.repository.MediaApiResponse r0 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r0
            return r0
        La2:
            return r4
    }
}
