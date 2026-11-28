package p516zb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.storeapi.requests.LookupPlaybackItemsRequestKt$lookupPlaybackItems$2", f = "LookupPlaybackItemsRequest.kt", l = {69}, m = "invokeSuspend")
public final class i extends p150gi.i implements p308oi.l<kotlin.coroutines.Continuation<? super com.apple.android.music.storeapi.modelprivate.Response>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f87325a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.util.List<java.lang.String> f87326b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f87327c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f87328d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f87329e;

    public i(java.util.List<java.lang.String> r1, boolean r2, java.lang.String r3, java.lang.String r4, kotlin.coroutines.Continuation<? super p516zb.i> r5) {
            r0 = this;
            r0.f87326b = r1
            r0.f87327c = r2
            r0.f87328d = r3
            r0.f87329e = r4
            r1 = 1
            r0.<init>(r1, r5)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(kotlin.coroutines.Continuation<?> r7) {
            r6 = this;
            zb.i r0 = new zb.i
            java.lang.String r3 = r6.f87328d
            java.lang.String r4 = r6.f87329e
            java.util.List<java.lang.String> r1 = r6.f87326b
            boolean r2 = r6.f87327c
            r5 = r7
            r0.<init>(r1, r2, r3, r4, r5)
            return r0
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(kotlin.coroutines.Continuation<? super com.apple.android.music.storeapi.modelprivate.Response> r1) {
            r0 = this;
            kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
            kotlin.coroutines.Continuation r0 = r0.create(r1)
            zb.i r0 = (p516zb.i) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
            r12 = this;
            r0 = 1
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r12.f87325a
            if (r2 == 0) goto L16
            if (r2 != r0) goto Le
            p020ai.r.b(r13)
            goto Le1
        Le:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r13)
            throw r12
        L16:
            p020ai.r.b(r13)
            java.util.List<java.lang.String> r13 = r12.f87326b
            r2 = r13
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            r5 = 0
            r6 = 0
            java.lang.String r3 = ","
            r4 = 0
            r7 = 62
            java.lang.String r13 = p042bi.v.j0(r2, r3, r4, r5, r6, r7)
            boolean r2 = r12.f87327c
            if (r2 == 0) goto L30
            java.lang.String r3 = "storeplatform-lookup-url"
            goto L32
        L30:
            java.lang.String r3 = "storeplatform-lookup-url-unpersonalized"
        L32:
            long r4 = java.lang.System.currentTimeMillis()
            r6 = 1000(0x3e8, float:1.401E-42)
            long r6 = (long) r6
            long r4 = r4 / r6
            java.lang.String r6 = r12.f87328d
            java.lang.String r7 = "caller"
            kotlin.jvm.internal.l.g(r6, r7)
            java.lang.String r8 = "itemIds"
            kotlin.jvm.internal.l.g(r13, r8)
            java.lang.String r8 = r12.f87329e
            java.lang.String r9 = "lookupType"
            kotlin.jvm.internal.l.g(r8, r9)
            lb.b r9 = D1.v.e()
            java.lang.String r9 = r9.k()
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r10.<init>()
            r10.append(r4)
            r10.append(r9)
            r10.append(r6)
            r10.append(r13)
            r10.append(r8)
            java.lang.String r9 = r10.toString()
            java.lang.String r9 = p516zb.j.a(r9)
            tb.c$a r10 = new tb.c$a
            r10.<init>()
            com.apple.android.music.storeapi.modelprivate.Request$Method r11 = com.apple.android.music.storeapi.modelprivate.Request.Method.GET
            r10.e(r11)
            r10.f76189a = r3
            java.lang.String r3 = "id"
            r10.g(r3, r13)
            java.lang.String r13 = "p"
            r10.g(r13, r8)
            r10.g(r7, r6)
            java.lang.String r13 = "version"
            java.lang.String r3 = "2"
            r10.g(r13, r3)
            r13 = r2 ^ 1
            com.apple.android.music.storeapi.modelprivate.Request$Builder r3 = r10.f76198j
            r3.includeDefaultCookies(r13)
            r13 = 0
            if (r2 == 0) goto L9d
            r4 = r13
            goto La3
        L9d:
            java.lang.String r6 = "X-JS-TIMESTAMP="
            java.lang.String r4 = C3.J.b(r4, r6)
        La3:
            if (r4 == 0) goto Lb4
            int r5 = r4.length()
            if (r5 <= 0) goto Lac
            goto Lad
        Lac:
            r4 = r13
        Lad:
            if (r4 == 0) goto Lb4
            r3.setPerRequestCookie(r4)
            kotlin.Unit r4 = kotlin.Unit.f62964a
        Lb4:
            if (r2 == 0) goto Lb8
            r2 = r13
            goto Lbe
        Lb8:
            java.lang.String r2 = "X-JS-SP-TOKEN="
            java.lang.String r2 = A.b.e(r2, r9)
        Lbe:
            if (r2 == 0) goto Lce
            int r4 = r2.length()
            if (r4 <= 0) goto Lc7
            r13 = r2
        Lc7:
            if (r13 == 0) goto Lce
            r3.setPerRequestCookie(r13)
            kotlin.Unit r13 = kotlin.Unit.f62964a
        Lce:
            r13 = 0
            r10.f76192d = r13
            r3.streamMode()
            tb.b r13 = r10.a()
            r12.f87325a = r0
            java.lang.Object r13 = p400tb.c.a(r13, r12)
            if (r13 != r1) goto Le1
            return r1
        Le1:
            tb.f r13 = (p400tb.f) r13
            H1.n.i(r13)
            B extends com.apple.android.music.storeapi.modelprivate.Response r12 = r13.f76211b
            return r12
    }
}
