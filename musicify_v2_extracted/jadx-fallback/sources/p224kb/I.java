package p224kb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.storeapi.adapters.StoreApiRxBridge$executeRawRequest$1$job$1", f = "StoreApiRxBridge.kt", l = {66}, m = "invokeSuspend")
public final class I extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f62684a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f62685b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f62686c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ java.util.HashMap f62687d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Mh.a.C0120a f62688e;

    public I(java.lang.String r1, java.lang.String r2, java.util.HashMap r3, Mh.a.C0120a r4, kotlin.coroutines.Continuation r5) {
            r0 = this;
            r0.f62685b = r1
            r0.f62686c = r2
            r0.f62687d = r3
            r0.f62688e = r4
            r1 = 2
            r0.<init>(r1, r5)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r7, kotlin.coroutines.Continuation<?> r8) {
            r6 = this;
            kb.I r0 = new kb.I
            Mh.a$a r4 = r6.f62688e
            java.lang.String r1 = r6.f62685b
            java.lang.String r2 = r6.f62686c
            java.util.HashMap r3 = r6.f62687d
            r5 = r8
            r0.<init>(r1, r2, r3, r4, r5)
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            kb.I r0 = (p224kb.I) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            r6 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r6.f62684a
            Mh.a$a r2 = r6.f62688e
            r3 = 1
            if (r1 == 0) goto L1b
            if (r1 != r3) goto L13
            p020ai.r.b(r7)     // Catch: java.lang.Exception -> L10 java.util.concurrent.CancellationException -> Lb7
            goto Lae
        L10:
            r6 = move-exception
            goto Lb4
        L13:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L1b:
            p020ai.r.b(r7)
            java.lang.String r7 = r6.f62685b     // Catch: java.lang.Exception -> L10 java.util.concurrent.CancellationException -> Lb7
            java.util.Locale r1 = java.util.Locale.ROOT     // Catch: java.lang.Exception -> L10 java.util.concurrent.CancellationException -> Lb7
            java.lang.String r7 = r7.toUpperCase(r1)     // Catch: java.lang.Exception -> L10 java.util.concurrent.CancellationException -> Lb7
            java.lang.String r1 = "toUpperCase(...)"
            kotlin.jvm.internal.l.f(r7, r1)     // Catch: java.lang.Exception -> L10 java.util.concurrent.CancellationException -> Lb7
            int r1 = r7.hashCode()     // Catch: java.lang.Exception -> L10 java.util.concurrent.CancellationException -> Lb7
            switch(r1) {
                case -531492226: goto L6f;
                case 79599: goto L63;
                case 2213344: goto L57;
                case 2461856: goto L4b;
                case 75900968: goto L3f;
                case 2012838315: goto L33;
                default: goto L32;
            }     // Catch: java.lang.Exception -> L10 java.util.concurrent.CancellationException -> Lb7
        L32:
            goto L77
        L33:
            java.lang.String r1 = "DELETE"
            boolean r7 = r7.equals(r1)     // Catch: java.lang.Exception -> L10 java.util.concurrent.CancellationException -> Lb7
            if (r7 != 0) goto L3c
            goto L77
        L3c:
            com.apple.android.music.storeapi.modelprivate.Request$Method r7 = com.apple.android.music.storeapi.modelprivate.Request.Method.Delete     // Catch: java.lang.Exception -> L10 java.util.concurrent.CancellationException -> Lb7
            goto L7c
        L3f:
            java.lang.String r1 = "PATCH"
            boolean r7 = r7.equals(r1)     // Catch: java.lang.Exception -> L10 java.util.concurrent.CancellationException -> Lb7
            if (r7 != 0) goto L48
            goto L77
        L48:
            com.apple.android.music.storeapi.modelprivate.Request$Method r7 = com.apple.android.music.storeapi.modelprivate.Request.Method.Patch     // Catch: java.lang.Exception -> L10 java.util.concurrent.CancellationException -> Lb7
            goto L7c
        L4b:
            java.lang.String r1 = "POST"
            boolean r7 = r7.equals(r1)     // Catch: java.lang.Exception -> L10 java.util.concurrent.CancellationException -> Lb7
            if (r7 != 0) goto L54
            goto L77
        L54:
            com.apple.android.music.storeapi.modelprivate.Request$Method r7 = com.apple.android.music.storeapi.modelprivate.Request.Method.POST     // Catch: java.lang.Exception -> L10 java.util.concurrent.CancellationException -> Lb7
            goto L7c
        L57:
            java.lang.String r1 = "HEAD"
            boolean r7 = r7.equals(r1)     // Catch: java.lang.Exception -> L10 java.util.concurrent.CancellationException -> Lb7
            if (r7 != 0) goto L60
            goto L77
        L60:
            com.apple.android.music.storeapi.modelprivate.Request$Method r7 = com.apple.android.music.storeapi.modelprivate.Request.Method.Head     // Catch: java.lang.Exception -> L10 java.util.concurrent.CancellationException -> Lb7
            goto L7c
        L63:
            java.lang.String r1 = "PUT"
            boolean r7 = r7.equals(r1)     // Catch: java.lang.Exception -> L10 java.util.concurrent.CancellationException -> Lb7
            if (r7 != 0) goto L6c
            goto L77
        L6c:
            com.apple.android.music.storeapi.modelprivate.Request$Method r7 = com.apple.android.music.storeapi.modelprivate.Request.Method.Put     // Catch: java.lang.Exception -> L10 java.util.concurrent.CancellationException -> Lb7
            goto L7c
        L6f:
            java.lang.String r1 = "OPTIONS"
            boolean r7 = r7.equals(r1)     // Catch: java.lang.Exception -> L10 java.util.concurrent.CancellationException -> Lb7
            if (r7 != 0) goto L7a
        L77:
            com.apple.android.music.storeapi.modelprivate.Request$Method r7 = com.apple.android.music.storeapi.modelprivate.Request.Method.GET     // Catch: java.lang.Exception -> L10 java.util.concurrent.CancellationException -> Lb7
            goto L7c
        L7a:
            com.apple.android.music.storeapi.modelprivate.Request$Method r7 = com.apple.android.music.storeapi.modelprivate.Request.Method.Options     // Catch: java.lang.Exception -> L10 java.util.concurrent.CancellationException -> Lb7
        L7c:
            com.apple.android.music.storeapi.modelprivate.Request$Builder r1 = new com.apple.android.music.storeapi.modelprivate.Request$Builder     // Catch: java.lang.Exception -> L10 java.util.concurrent.CancellationException -> Lb7
            r1.<init>()     // Catch: java.lang.Exception -> L10 java.util.concurrent.CancellationException -> Lb7
            java.lang.String r4 = r6.f62686c     // Catch: java.lang.Exception -> L10 java.util.concurrent.CancellationException -> Lb7
            android.net.Uri r4 = android.net.Uri.parse(r4)     // Catch: java.lang.Exception -> L10 java.util.concurrent.CancellationException -> Lb7
            java.lang.String r5 = "parse(...)"
            kotlin.jvm.internal.l.f(r4, r5)     // Catch: java.lang.Exception -> L10 java.util.concurrent.CancellationException -> Lb7
            com.apple.android.music.storeapi.modelprivate.Request$Builder r1 = r1.setUri(r4)     // Catch: java.lang.Exception -> L10 java.util.concurrent.CancellationException -> Lb7
            com.apple.android.music.storeapi.modelprivate.Request$Builder r7 = r1.setMethod(r7)     // Catch: java.lang.Exception -> L10 java.util.concurrent.CancellationException -> Lb7
            java.util.HashMap r1 = r6.f62687d
            if (r1 == 0) goto L9b
            r7.addHeaders(r1)     // Catch: java.lang.Exception -> L10 java.util.concurrent.CancellationException -> Lb7
        L9b:
            sb.d$b r1 = p382sb.d.f75574a     // Catch: java.lang.Exception -> L10 java.util.concurrent.CancellationException -> Lb7
            sb.c r1 = sb.d.a.a()     // Catch: java.lang.Exception -> L10 java.util.concurrent.CancellationException -> Lb7
            com.apple.android.music.storeapi.modelprivate.Request r7 = r7.build()     // Catch: java.lang.Exception -> L10 java.util.concurrent.CancellationException -> Lb7
            r6.f62684a = r3     // Catch: java.lang.Exception -> L10 java.util.concurrent.CancellationException -> Lb7
            java.lang.Object r7 = r1.a(r7, r6)     // Catch: java.lang.Exception -> L10 java.util.concurrent.CancellationException -> Lb7
            if (r7 != r0) goto Lae
            return r0
        Lae:
            com.apple.android.music.storeapi.modelprivate.Response r7 = (com.apple.android.music.storeapi.modelprivate.Response) r7     // Catch: java.lang.Exception -> L10 java.util.concurrent.CancellationException -> Lb7
            r2.a(r7)     // Catch: java.lang.Exception -> L10 java.util.concurrent.CancellationException -> Lb7
            goto Lb7
        Lb4:
            r2.c(r6)
        Lb7:
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
    }
}
