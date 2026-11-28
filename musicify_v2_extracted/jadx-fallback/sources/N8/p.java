package N8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.figarometrics.MetricsRxBridge$executeMetricsPost$1$1", f = "MetricsRxBridge.kt", l = {52}, m = "invokeSuspend")
public final class p extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f13305a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f13306b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f13307c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f13308d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ java.util.HashSet f13309e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Mh.a.C0120a f13310f;

    public p(java.lang.String r1, java.lang.String r2, boolean r3, java.util.HashSet r4, Mh.a.C0120a r5, kotlin.coroutines.Continuation r6) {
            r0 = this;
            r0.f13306b = r1
            r0.f13307c = r2
            r0.f13308d = r3
            r0.f13309e = r4
            r0.f13310f = r5
            r1 = 2
            r0.<init>(r1, r6)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r8, kotlin.coroutines.Continuation<?> r9) {
            r7 = this;
            N8.p r0 = new N8.p
            java.util.HashSet r4 = r7.f13309e
            Mh.a$a r5 = r7.f13310f
            java.lang.String r1 = r7.f13306b
            java.lang.String r2 = r7.f13307c
            boolean r3 = r7.f13308d
            r6 = r9
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            N8.p r0 = (N8.p) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            r6 = this;
            java.util.HashSet r0 = r6.f13309e
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r6.f13305a
            Mh.a$a r3 = r6.f13310f
            r4 = 1
            if (r2 == 0) goto L1b
            if (r2 != r4) goto L13
            p020ai.r.b(r7)     // Catch: java.lang.Exception -> L11
            goto L63
        L11:
            r6 = move-exception
            goto L71
        L13:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L1b:
            p020ai.r.b(r7)
            tb.c$a r7 = new tb.c$a     // Catch: java.lang.Exception -> L11
            r7.<init>()     // Catch: java.lang.Exception -> L11
            java.lang.String r2 = r6.f13306b     // Catch: java.lang.Exception -> L11
            r7.f(r2)     // Catch: java.lang.Exception -> L11
            com.apple.android.music.storeapi.modelprivate.Request$Method r2 = com.apple.android.music.storeapi.modelprivate.Request.Method.POST     // Catch: java.lang.Exception -> L11
            r7.e(r2)     // Catch: java.lang.Exception -> L11
            java.lang.String r2 = r6.f13307c     // Catch: java.lang.Exception -> L11
            java.nio.charset.Charset r5 = Gj.C1150b.f5517b     // Catch: java.lang.Exception -> L11
            byte[] r2 = r2.getBytes(r5)     // Catch: java.lang.Exception -> L11
            java.lang.String r5 = "getBytes(...)"
            kotlin.jvm.internal.l.f(r2, r5)     // Catch: java.lang.Exception -> L11
            r7.b(r2)     // Catch: java.lang.Exception -> L11
            java.lang.String r2 = "Content-Type"
            java.lang.String r5 = "application/json"
            r7.c(r2, r5)     // Catch: java.lang.Exception -> L11
            boolean r2 = r6.f13308d     // Catch: java.lang.Exception -> L11
            if (r2 == 0) goto L4e
            com.apple.android.music.storeapi.modelprivate.Request$Builder r2 = r7.f76198j     // Catch: java.lang.Exception -> L11
            r5 = 0
            r2.includeDefaultCookies(r5)     // Catch: java.lang.Exception -> L11
        L4e:
            boolean r2 = r0.isEmpty()     // Catch: java.lang.Exception -> L11
            if (r2 != 0) goto L56
            r7.f76197i = r0     // Catch: java.lang.Exception -> L11
        L56:
            tb.b r7 = r7.a()     // Catch: java.lang.Exception -> L11
            r6.f13305a = r4     // Catch: java.lang.Exception -> L11
            java.lang.Object r7 = p400tb.c.a(r7, r6)     // Catch: java.lang.Exception -> L11
            if (r7 != r1) goto L63
            return r1
        L63:
            tb.f r7 = (p400tb.f) r7     // Catch: java.lang.Exception -> L11
            boolean r6 = r3.e()     // Catch: java.lang.Exception -> L11
            if (r6 != 0) goto L80
            B extends com.apple.android.music.storeapi.modelprivate.Response r6 = r7.f76211b     // Catch: java.lang.Exception -> L11
            r3.a(r6)     // Catch: java.lang.Exception -> L11
            goto L80
        L71:
            boolean r7 = r3.e()
            if (r7 != 0) goto L80
            boolean r7 = r3.c(r6)
            if (r7 != 0) goto L80
            Vh.a.a(r6)
        L80:
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
    }
}
