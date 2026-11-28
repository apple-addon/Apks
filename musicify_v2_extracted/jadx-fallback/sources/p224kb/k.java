package p224kb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.storeapi.adapters.LookupRxBridge$lookupItemsByIdInternal$1$job$1", f = "LookupRxBridge.kt", l = {117}, m = "invokeSuspend")
public final class k extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f62740a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.util.Collection<java.lang.String> f62741b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f62742c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Mh.a.C0120a f62743d;

    public k(java.util.Collection r1, java.lang.String r2, Mh.a.C0120a r3, kotlin.coroutines.Continuation r4) {
            r0 = this;
            r0.f62741b = r1
            r0.f62742c = r2
            r0.f62743d = r3
            r1 = 2
            r0.<init>(r1, r4)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
            r2 = this;
            kb.k r3 = new kb.k
            Mh.a$a r0 = r2.f62743d
            java.util.Collection<java.lang.String> r1 = r2.f62741b
            java.lang.String r2 = r2.f62742c
            r3.<init>(r1, r2, r0, r4)
            return r3
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            kb.k r0 = (p224kb.k) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            r5 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r5.f62740a
            Mh.a$a r2 = r5.f62743d
            java.lang.String r3 = r5.f62742c
            r4 = 1
            if (r1 == 0) goto L1b
            if (r1 != r4) goto L13
            p020ai.r.b(r6)     // Catch: java.lang.Exception -> L11 java.util.concurrent.CancellationException -> L74
            goto L34
        L11:
            r5 = move-exception
            goto L71
        L13:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L1b:
            p020ai.r.b(r6)
            D1.v.e()     // Catch: java.lang.Exception -> L11 java.util.concurrent.CancellationException -> L74
            java.util.Collection<java.lang.String> r6 = r5.f62741b     // Catch: java.lang.Exception -> L11 java.util.concurrent.CancellationException -> L74
            java.lang.Iterable r6 = (java.lang.Iterable) r6     // Catch: java.lang.Exception -> L11 java.util.concurrent.CancellationException -> L74
            java.util.List r6 = p042bi.v.M0(r6)     // Catch: java.lang.Exception -> L11 java.util.concurrent.CancellationException -> L74
            r5.f62740a = r4     // Catch: java.lang.Exception -> L11 java.util.concurrent.CancellationException -> L74
            r1 = 8
            java.lang.Object r6 = p516zb.j.b(r6, r3, r5, r1)     // Catch: java.lang.Exception -> L11 java.util.concurrent.CancellationException -> L74
            if (r6 != r0) goto L34
            return r0
        L34:
            com.apple.android.music.storeapi.modelprivate.Response r6 = (com.apple.android.music.storeapi.modelprivate.Response) r6     // Catch: java.lang.Exception -> L11 java.util.concurrent.CancellationException -> L74
            if (r6 == 0) goto L3d
            java.io.InputStream r5 = r6.bodyAsInputStream()     // Catch: java.lang.Exception -> L11 java.util.concurrent.CancellationException -> L74
            goto L3e
        L3d:
            r5 = 0
        L3e:
            bi.y r6 = p042bi.y.f36259a
            if (r5 != 0) goto L48
            r2.a(r6)     // Catch: java.lang.Exception -> L11 java.util.concurrent.CancellationException -> L74
            kotlin.Unit r5 = kotlin.Unit.f62964a     // Catch: java.lang.Exception -> L11 java.util.concurrent.CancellationException -> L74
            return r5
        L48:
            com.google.gson.Gson r0 = p224kb.l.a(r3)     // Catch: java.lang.Throwable -> L6a
            java.io.InputStreamReader r1 = new java.io.InputStreamReader     // Catch: java.lang.Throwable -> L6a
            java.lang.String r3 = "UTF-8"
            r1.<init>(r5, r3)     // Catch: java.lang.Throwable -> L6a
            java.lang.Class<com.apple.android.music.model.BaseStorePlatformResponse> r3 = com.apple.android.music.model.BaseStorePlatformResponse.class
            java.lang.Object r0 = r0.fromJson(r1, r3)     // Catch: java.lang.Throwable -> L6a
            com.apple.android.music.model.BaseStorePlatformResponse r0 = (com.apple.android.music.model.BaseStorePlatformResponse) r0     // Catch: java.lang.Throwable -> L6a
            java.util.Map r0 = r0.getStorePlatformData()     // Catch: java.lang.Throwable -> L6a
            if (r0 != 0) goto L62
            goto L63
        L62:
            r6 = r0
        L63:
            r5.close()     // Catch: java.lang.Exception -> L11 java.util.concurrent.CancellationException -> L74
            r2.a(r6)     // Catch: java.lang.Exception -> L11 java.util.concurrent.CancellationException -> L74
            goto L74
        L6a:
            r6 = move-exception
            throw r6     // Catch: java.lang.Throwable -> L6c
        L6c:
            r0 = move-exception
            Bd.c.g(r5, r6)     // Catch: java.lang.Exception -> L11 java.util.concurrent.CancellationException -> L74
            throw r0     // Catch: java.lang.Exception -> L11 java.util.concurrent.CancellationException -> L74
        L71:
            r2.c(r5)
        L74:
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
    }
}
