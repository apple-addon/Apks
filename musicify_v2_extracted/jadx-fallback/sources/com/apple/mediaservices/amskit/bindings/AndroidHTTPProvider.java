package com.apple.mediaservices.amskit.bindings;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000b\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0014¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0014¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/apple/mediaservices/amskit/bindings/AndroidHTTPProvider;", "Lcom/apple/mediaservices/amskit/bindings/IAndroidHTTPProvider;", "Lcom/apple/mediaservices/amskit/network/IAndroidNetworkProvider;", "provider", "LNj/G;", "scope", "<init>", "(Lcom/apple/mediaservices/amskit/network/IAndroidNetworkProvider;LNj/G;)V", "Lcom/apple/mediaservices/amskit/bindings/IAndroidHTTPProvider$HTTPRequest;", "httpResponse", "Lcom/apple/mediaservices/amskit/bindings/IAndroidHTTPProvider$Callback;", "callback", "", "submitRequest", "(Lcom/apple/mediaservices/amskit/bindings/IAndroidHTTPProvider$HTTPRequest;Lcom/apple/mediaservices/amskit/bindings/IAndroidHTTPProvider$Callback;)V", "shutdown", "()V", "Lcom/apple/mediaservices/amskit/network/IAndroidNetworkProvider;", "getProvider", "()Lcom/apple/mediaservices/amskit/network/IAndroidNetworkProvider;", "LNj/G;", "getScope", "()LNj/G;", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AndroidHTTPProvider extends com.apple.mediaservices.amskit.bindings.IAndroidHTTPProvider {
    private final com.apple.mediaservices.amskit.network.IAndroidNetworkProvider provider;
    private final Nj.G scope;

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.bindings.AndroidHTTPProvider$submitRequest$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
    @p150gi.e(c = "com.apple.mediaservices.amskit.bindings.AndroidHTTPProvider$submitRequest$1", f = "AndroidHTTPProvider.kt", l = {23}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
        final /* synthetic */ com.apple.mediaservices.amskit.bindings.IAndroidHTTPProvider.Callback $callback;
        final /* synthetic */ com.apple.mediaservices.amskit.bindings.IAndroidHTTPProvider.HTTPRequest $httpResponse;
        int label;
        final /* synthetic */ com.apple.mediaservices.amskit.bindings.AndroidHTTPProvider this$0;

        public AnonymousClass1(com.apple.mediaservices.amskit.bindings.AndroidHTTPProvider r1, com.apple.mediaservices.amskit.bindings.IAndroidHTTPProvider.HTTPRequest r2, com.apple.mediaservices.amskit.bindings.IAndroidHTTPProvider.Callback r3, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.AndroidHTTPProvider.AnonymousClass1> r4) {
                r0 = this;
                r0.this$0 = r1
                r0.$httpResponse = r2
                r0.$callback = r3
                r1 = 2
                r0.<init>(r1, r4)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
                r2 = this;
                com.apple.mediaservices.amskit.bindings.AndroidHTTPProvider$submitRequest$1 r3 = new com.apple.mediaservices.amskit.bindings.AndroidHTTPProvider$submitRequest$1
                com.apple.mediaservices.amskit.bindings.AndroidHTTPProvider r0 = r2.this$0
                com.apple.mediaservices.amskit.bindings.IAndroidHTTPProvider$HTTPRequest r1 = r2.$httpResponse
                com.apple.mediaservices.amskit.bindings.IAndroidHTTPProvider$Callback r2 = r2.$callback
                r3.<init>(r0, r1, r2, r4)
                return r3
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final java.lang.Object invoke2(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.mediaservices.amskit.bindings.AndroidHTTPProvider$submitRequest$1 r0 = (com.apple.mediaservices.amskit.bindings.AndroidHTTPProvider.AnonymousClass1) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p308oi.p
        public /* bridge */ /* synthetic */ java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                java.lang.Object r0 = r0.invoke2(r1, r2)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r11) {
                r10 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r10.label
                r2 = 1
                if (r1 == 0) goto L1a
                if (r1 != r2) goto L12
                p020ai.r.b(r11)     // Catch: java.lang.Throwable -> Le
                r9 = r10
                goto L64
            Le:
                r0 = move-exception
                r11 = r0
                r9 = r10
                goto L72
            L12:
                java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
                r10.<init>(r11)
                throw r10
            L1a:
                p020ai.r.b(r11)
                com.apple.mediaservices.amskit.bindings.AndroidHTTPProvider r11 = r10.this$0     // Catch: java.lang.Throwable -> L6f
                Nj.G r11 = r11.getScope()     // Catch: java.lang.Throwable -> L6f
                Nj.H.f(r11)     // Catch: java.lang.Throwable -> L6f
                com.apple.mediaservices.amskit.bindings.AndroidHTTPProvider r11 = r10.this$0     // Catch: java.lang.Throwable -> L6f
                com.apple.mediaservices.amskit.network.IAndroidNetworkProvider r3 = r11.getProvider()     // Catch: java.lang.Throwable -> L6f
                com.apple.mediaservices.amskit.bindings.IAndroidHTTPProvider$HTTPRequest r11 = r10.$httpResponse     // Catch: java.lang.Throwable -> L6f
                java.lang.String r4 = r11.urlString()     // Catch: java.lang.Throwable -> L6f
                com.apple.mediaservices.amskit.bindings.IAndroidHTTPProvider$HTTPRequest r11 = r10.$httpResponse     // Catch: java.lang.Throwable -> L6f
                java.lang.Object r11 = r11.method()     // Catch: java.lang.Throwable -> L6f
                java.lang.String r1 = "null cannot be cast to non-null type com.apple.mediaservices.amskit.network.IAndroidNetworkProvider.HTTPMethod"
                kotlin.jvm.internal.l.e(r11, r1)     // Catch: java.lang.Throwable -> L6f
                r5 = r11
                com.apple.mediaservices.amskit.network.IAndroidNetworkProvider$HTTPMethod r5 = (com.apple.mediaservices.amskit.network.IAndroidNetworkProvider.HTTPMethod) r5     // Catch: java.lang.Throwable -> L6f
                com.apple.mediaservices.amskit.bindings.IAndroidHTTPProvider$HTTPRequest r11 = r10.$httpResponse     // Catch: java.lang.Throwable -> L6f
                java.lang.Object r11 = r11.headers()     // Catch: java.lang.Throwable -> L6f
                java.lang.String r1 = "null cannot be cast to non-null type kotlin.collections.Iterable<kotlin.Pair<kotlin.String, kotlin.String>>"
                kotlin.jvm.internal.l.e(r11, r1)     // Catch: java.lang.Throwable -> L6f
                r6 = r11
                java.lang.Iterable r6 = (java.lang.Iterable) r6     // Catch: java.lang.Throwable -> L6f
                com.apple.mediaservices.amskit.bindings.IAndroidHTTPProvider$HTTPRequest r11 = r10.$httpResponse     // Catch: java.lang.Throwable -> L6f
                byte[] r7 = r11.body()     // Catch: java.lang.Throwable -> L6f
                com.apple.mediaservices.amskit.bindings.IAndroidHTTPProvider$HTTPRequest r11 = r10.$httpResponse     // Catch: java.lang.Throwable -> L6f
                int r8 = r11.msTimeout()     // Catch: java.lang.Throwable -> L6f
                r10.label = r2     // Catch: java.lang.Throwable -> L6f
                r9 = r10
                java.lang.Object r11 = r3.submitRequest(r4, r5, r6, r7, r8, r9)     // Catch: java.lang.Throwable -> L6c
                if (r11 != r0) goto L64
                return r0
            L64:
                com.apple.mediaservices.amskit.network.IAndroidNetworkProvider$Response r11 = (com.apple.mediaservices.amskit.network.IAndroidNetworkProvider.Response) r11     // Catch: java.lang.Throwable -> L6c
                com.apple.mediaservices.amskit.bindings.IAndroidHTTPProvider$Callback r10 = r9.$callback     // Catch: java.lang.Throwable -> L6c
                r10.complete(r11)     // Catch: java.lang.Throwable -> L6c
                goto L77
            L6c:
                r0 = move-exception
            L6d:
                r11 = r0
                goto L72
            L6f:
                r0 = move-exception
                r9 = r10
                goto L6d
            L72:
                com.apple.mediaservices.amskit.bindings.IAndroidHTTPProvider$Callback r10 = r9.$callback     // Catch: java.lang.Throwable -> L84
                r10.completeExceptionally(r11)     // Catch: java.lang.Throwable -> L84
            L77:
                com.apple.mediaservices.amskit.bindings.IAndroidHTTPProvider$HTTPRequest r10 = r9.$httpResponse
                r10.close()
                com.apple.mediaservices.amskit.bindings.IAndroidHTTPProvider$Callback r10 = r9.$callback
                r10.close()
                kotlin.Unit r10 = kotlin.Unit.f62964a
                return r10
            L84:
                r0 = move-exception
                r10 = r0
                com.apple.mediaservices.amskit.bindings.IAndroidHTTPProvider$HTTPRequest r11 = r9.$httpResponse
                r11.close()
                com.apple.mediaservices.amskit.bindings.IAndroidHTTPProvider$Callback r11 = r9.$callback
                r11.close()
                throw r10
        }
    }

    public AndroidHTTPProvider(com.apple.mediaservices.amskit.network.IAndroidNetworkProvider r2, Nj.G r3) {
            r1 = this;
            java.lang.String r0 = "provider"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "scope"
            kotlin.jvm.internal.l.g(r3, r0)
            r1.<init>()
            r1.provider = r2
            r1.scope = r3
            return
    }

    public final com.apple.mediaservices.amskit.network.IAndroidNetworkProvider getProvider() {
            r0 = this;
            com.apple.mediaservices.amskit.network.IAndroidNetworkProvider r0 = r0.provider
            return r0
    }

    public final Nj.G getScope() {
            r0 = this;
            Nj.G r0 = r0.scope
            return r0
    }

    @Override // com.apple.mediaservices.amskit.bindings.IAndroidHTTPProvider
    public void shutdown() {
            r0 = this;
            com.apple.mediaservices.amskit.network.IAndroidNetworkProvider r0 = r0.provider
            r0.shutdown()
            return
    }

    @Override // com.apple.mediaservices.amskit.bindings.IAndroidHTTPProvider
    public void submitRequest(com.apple.mediaservices.amskit.bindings.IAndroidHTTPProvider.HTTPRequest r5, com.apple.mediaservices.amskit.bindings.IAndroidHTTPProvider.Callback r6) {
            r4 = this;
            java.lang.String r0 = "httpResponse"
            kotlin.jvm.internal.l.g(r5, r0)
            java.lang.String r0 = "callback"
            kotlin.jvm.internal.l.g(r6, r0)
            Nj.G r0 = r4.scope
            Nj.I r1 = Nj.I.UNDISPATCHED
            com.apple.mediaservices.amskit.bindings.AndroidHTTPProvider$submitRequest$1 r2 = new com.apple.mediaservices.amskit.bindings.AndroidHTTPProvider$submitRequest$1
            r3 = 0
            r2.<init>(r4, r5, r6, r3)
            r4 = 1
            Nj.C1699g.c(r0, r3, r1, r2, r4)
            return
    }
}
