package p224kb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.storeapi.adapters.StoreApiRxBridge$executeWebViewRequest$1$job$1", f = "StoreApiRxBridge.kt", l = {121}, m = "invokeSuspend")
public final class J extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f62689a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f62690b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.util.HashMap f62691c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Mh.a.C0120a f62692d;

    public J(java.lang.String r1, java.util.HashMap r2, Mh.a.C0120a r3, kotlin.coroutines.Continuation r4) {
            r0 = this;
            r0.f62690b = r1
            r0.f62691c = r2
            r0.f62692d = r3
            r1 = 2
            r0.<init>(r1, r4)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
            r2 = this;
            kb.J r3 = new kb.J
            Mh.a$a r0 = r2.f62692d
            java.util.HashMap r1 = r2.f62691c
            java.lang.String r2 = r2.f62690b
            r3.<init>(r2, r1, r0, r4)
            return r3
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            kb.J r0 = (p224kb.J) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            r5 = this;
            java.lang.String r0 = "HEAD"
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r5.f62689a
            Mh.a$a r3 = r5.f62692d
            r4 = 1
            if (r2 == 0) goto L1d
            if (r2 != r4) goto L15
            p020ai.r.b(r6)     // Catch: java.lang.Exception -> L12 java.util.concurrent.CancellationException -> La8
            goto L9f
        L12:
            r5 = move-exception
            goto La5
        L15:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L1d:
            p020ai.r.b(r6)
            java.util.Locale r6 = java.util.Locale.ROOT     // Catch: java.lang.Exception -> L12 java.util.concurrent.CancellationException -> La8
            java.lang.String r6 = r0.toUpperCase(r6)     // Catch: java.lang.Exception -> L12 java.util.concurrent.CancellationException -> La8
            java.lang.String r2 = "toUpperCase(...)"
            kotlin.jvm.internal.l.f(r6, r2)     // Catch: java.lang.Exception -> L12 java.util.concurrent.CancellationException -> La8
            int r2 = r6.hashCode()     // Catch: java.lang.Exception -> L12 java.util.concurrent.CancellationException -> La8
            switch(r2) {
                case -531492226: goto L6d;
                case 79599: goto L61;
                case 2213344: goto L57;
                case 2461856: goto L4b;
                case 75900968: goto L3f;
                case 2012838315: goto L33;
                default: goto L32;
            }     // Catch: java.lang.Exception -> L12 java.util.concurrent.CancellationException -> La8
        L32:
            goto L75
        L33:
            java.lang.String r0 = "DELETE"
            boolean r6 = r6.equals(r0)     // Catch: java.lang.Exception -> L12 java.util.concurrent.CancellationException -> La8
            if (r6 != 0) goto L3c
            goto L75
        L3c:
            com.apple.android.music.storeapi.modelprivate.Request$Method r6 = com.apple.android.music.storeapi.modelprivate.Request.Method.Delete     // Catch: java.lang.Exception -> L12 java.util.concurrent.CancellationException -> La8
            goto L7a
        L3f:
            java.lang.String r0 = "PATCH"
            boolean r6 = r6.equals(r0)     // Catch: java.lang.Exception -> L12 java.util.concurrent.CancellationException -> La8
            if (r6 != 0) goto L48
            goto L75
        L48:
            com.apple.android.music.storeapi.modelprivate.Request$Method r6 = com.apple.android.music.storeapi.modelprivate.Request.Method.Patch     // Catch: java.lang.Exception -> L12 java.util.concurrent.CancellationException -> La8
            goto L7a
        L4b:
            java.lang.String r0 = "POST"
            boolean r6 = r6.equals(r0)     // Catch: java.lang.Exception -> L12 java.util.concurrent.CancellationException -> La8
            if (r6 != 0) goto L54
            goto L75
        L54:
            com.apple.android.music.storeapi.modelprivate.Request$Method r6 = com.apple.android.music.storeapi.modelprivate.Request.Method.POST     // Catch: java.lang.Exception -> L12 java.util.concurrent.CancellationException -> La8
            goto L7a
        L57:
            boolean r6 = r6.equals(r0)     // Catch: java.lang.Exception -> L12 java.util.concurrent.CancellationException -> La8
            if (r6 != 0) goto L5e
            goto L75
        L5e:
            com.apple.android.music.storeapi.modelprivate.Request$Method r6 = com.apple.android.music.storeapi.modelprivate.Request.Method.Head     // Catch: java.lang.Exception -> L12 java.util.concurrent.CancellationException -> La8
            goto L7a
        L61:
            java.lang.String r0 = "PUT"
            boolean r6 = r6.equals(r0)     // Catch: java.lang.Exception -> L12 java.util.concurrent.CancellationException -> La8
            if (r6 != 0) goto L6a
            goto L75
        L6a:
            com.apple.android.music.storeapi.modelprivate.Request$Method r6 = com.apple.android.music.storeapi.modelprivate.Request.Method.Put     // Catch: java.lang.Exception -> L12 java.util.concurrent.CancellationException -> La8
            goto L7a
        L6d:
            java.lang.String r0 = "OPTIONS"
            boolean r6 = r6.equals(r0)     // Catch: java.lang.Exception -> L12 java.util.concurrent.CancellationException -> La8
            if (r6 != 0) goto L78
        L75:
            com.apple.android.music.storeapi.modelprivate.Request$Method r6 = com.apple.android.music.storeapi.modelprivate.Request.Method.GET     // Catch: java.lang.Exception -> L12 java.util.concurrent.CancellationException -> La8
            goto L7a
        L78:
            com.apple.android.music.storeapi.modelprivate.Request$Method r6 = com.apple.android.music.storeapi.modelprivate.Request.Method.Options     // Catch: java.lang.Exception -> L12 java.util.concurrent.CancellationException -> La8
        L7a:
            tb.c$a r0 = new tb.c$a     // Catch: java.lang.Exception -> L12 java.util.concurrent.CancellationException -> La8
            r0.<init>()     // Catch: java.lang.Exception -> L12 java.util.concurrent.CancellationException -> La8
            r0.e(r6)     // Catch: java.lang.Exception -> L12 java.util.concurrent.CancellationException -> La8
            java.lang.String r6 = r5.f62690b     // Catch: java.lang.Exception -> L12 java.util.concurrent.CancellationException -> La8
            r0.f(r6)     // Catch: java.lang.Exception -> L12 java.util.concurrent.CancellationException -> La8
            com.apple.android.music.storeapi.modelprivate.Request$Builder r6 = r0.f76198j     // Catch: java.lang.Exception -> L12 java.util.concurrent.CancellationException -> La8
            r2 = 0
            r6.followRedirects(r2)     // Catch: java.lang.Exception -> L12 java.util.concurrent.CancellationException -> La8
            java.util.HashMap r6 = r5.f62691c     // Catch: java.lang.Exception -> L12 java.util.concurrent.CancellationException -> La8
            r0.d(r6)     // Catch: java.lang.Exception -> L12 java.util.concurrent.CancellationException -> La8
            tb.b r6 = r0.a()     // Catch: java.lang.Exception -> L12 java.util.concurrent.CancellationException -> La8
            r5.f62689a = r4     // Catch: java.lang.Exception -> L12 java.util.concurrent.CancellationException -> La8
            java.lang.Object r6 = p400tb.c.a(r6, r5)     // Catch: java.lang.Exception -> L12 java.util.concurrent.CancellationException -> La8
            if (r6 != r1) goto L9f
            return r1
        L9f:
            tb.f r6 = (p400tb.f) r6     // Catch: java.lang.Exception -> L12 java.util.concurrent.CancellationException -> La8
            r3.a(r6)     // Catch: java.lang.Exception -> L12 java.util.concurrent.CancellationException -> La8
            goto La8
        La5:
            r3.c(r5)
        La8:
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
    }
}
