package com.apple.mediaservices.amskit.network;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0016\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJL\u0010\u0017\u001a\u00020\u00162\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0018\u0010\u0011\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0\u00100\u000f2\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0096@¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0019R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001a¨\u0006\u001b"}, d2 = {"Lcom/apple/mediaservices/amskit/network/AMSOKHTTPNetworkProvider;", "Lcom/apple/mediaservices/amskit/network/IAndroidNetworkProvider;", "Landroid/content/Context;", "context", "Ljk/y;", "client", "<init>", "(Landroid/content/Context;Ljk/y;)V", "", "shutdown", "()V", "", "urlString", "Lcom/apple/mediaservices/amskit/network/IAndroidNetworkProvider$HTTPMethod;", "method", "", "Lkotlin/Pair;", "headers", "", "body", "", "msTimeout", "Lcom/apple/mediaservices/amskit/network/IAndroidNetworkProvider$Response;", "submitRequest", "(Ljava/lang/String;Lcom/apple/mediaservices/amskit/network/IAndroidNetworkProvider$HTTPMethod;Ljava/lang/Iterable;[BILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroid/content/Context;", "Ljk/y;", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class AMSOKHTTPNetworkProvider implements com.apple.mediaservices.amskit.network.IAndroidNetworkProvider {
    private final jk.y client;
    private final android.content.Context context;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0 = null;

        static {
                com.apple.mediaservices.amskit.network.IAndroidNetworkProvider$HTTPMethod[] r0 = com.apple.mediaservices.amskit.network.IAndroidNetworkProvider.HTTPMethod.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.apple.mediaservices.amskit.network.IAndroidNetworkProvider$HTTPMethod r1 = com.apple.mediaservices.amskit.network.IAndroidNetworkProvider.HTTPMethod.Connect     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                com.apple.mediaservices.amskit.network.IAndroidNetworkProvider$HTTPMethod r1 = com.apple.mediaservices.amskit.network.IAndroidNetworkProvider.HTTPMethod.Delete     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                com.apple.mediaservices.amskit.network.IAndroidNetworkProvider$HTTPMethod r1 = com.apple.mediaservices.amskit.network.IAndroidNetworkProvider.HTTPMethod.Get     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                com.apple.mediaservices.amskit.network.IAndroidNetworkProvider$HTTPMethod r1 = com.apple.mediaservices.amskit.network.IAndroidNetworkProvider.HTTPMethod.Head     // Catch: java.lang.NoSuchFieldError -> L2b
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L2b
                r2 = 4
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L2b
            L2b:
                com.apple.mediaservices.amskit.network.IAndroidNetworkProvider$HTTPMethod r1 = com.apple.mediaservices.amskit.network.IAndroidNetworkProvider.HTTPMethod.Options     // Catch: java.lang.NoSuchFieldError -> L34
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L34
                r2 = 5
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L34
            L34:
                com.apple.mediaservices.amskit.network.IAndroidNetworkProvider$HTTPMethod r1 = com.apple.mediaservices.amskit.network.IAndroidNetworkProvider.HTTPMethod.Patch     // Catch: java.lang.NoSuchFieldError -> L3d
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L3d
                r2 = 6
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L3d
            L3d:
                com.apple.mediaservices.amskit.network.IAndroidNetworkProvider$HTTPMethod r1 = com.apple.mediaservices.amskit.network.IAndroidNetworkProvider.HTTPMethod.Post     // Catch: java.lang.NoSuchFieldError -> L46
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L46
                r2 = 7
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L46
            L46:
                com.apple.mediaservices.amskit.network.IAndroidNetworkProvider$HTTPMethod r1 = com.apple.mediaservices.amskit.network.IAndroidNetworkProvider.HTTPMethod.Put     // Catch: java.lang.NoSuchFieldError -> L50
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L50
                r2 = 8
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L50
            L50:
                com.apple.mediaservices.amskit.network.IAndroidNetworkProvider$HTTPMethod r1 = com.apple.mediaservices.amskit.network.IAndroidNetworkProvider.HTTPMethod.Trace     // Catch: java.lang.NoSuchFieldError -> L5a
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L5a
                r2 = 9
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L5a
            L5a:
                com.apple.mediaservices.amskit.network.AMSOKHTTPNetworkProvider.WhenMappings.$EnumSwitchMapping$0 = r0
                return
        }
    }

    public AMSOKHTTPNetworkProvider(android.content.Context r2, jk.y r3) {
            r1 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "client"
            kotlin.jvm.internal.l.g(r3, r0)
            r1.<init>()
            r1.context = r2
            r1.client = r3
            return
    }

    public AMSOKHTTPNetworkProvider(android.content.Context r1, jk.y r2, int r3, kotlin.jvm.internal.C5263g r4) {
            r0 = this;
            r3 = r3 & 2
            if (r3 == 0) goto L25
            jk.y$a r2 = new jk.y$a
            r2.<init>()
            javax.net.ssl.HostnameVerifier r3 = com.apple.mediaservices.amskit.network.AMSOKHTTPNetworkProviderKt.getCustomHostnameVerifier()
            java.lang.String r4 = "hostnameVerifier"
            kotlin.jvm.internal.l.g(r3, r4)
            javax.net.ssl.HostnameVerifier r4 = r2.f61542u
            boolean r4 = r3.equals(r4)
            if (r4 != 0) goto L1d
            r4 = 0
            r2.f61522C = r4
        L1d:
            r2.f61542u = r3
            jk.y r3 = new jk.y
            r3.<init>(r2)
            r2 = r3
        L25:
            r0.<init>(r1, r2)
            return
    }

    public static final /* synthetic */ jk.y access$getClient$p(com.apple.mediaservices.amskit.network.AMSOKHTTPNetworkProvider r0) {
            jk.y r0 = r0.client
            return r0
    }

    public static final /* synthetic */ android.content.Context access$getContext$p(com.apple.mediaservices.amskit.network.AMSOKHTTPNetworkProvider r0) {
            android.content.Context r0 = r0.context
            return r0
    }

    public static java.lang.Object submitRequest$suspendImpl(com.apple.mediaservices.amskit.network.AMSOKHTTPNetworkProvider r9, java.lang.String r10, com.apple.mediaservices.amskit.network.IAndroidNetworkProvider.HTTPMethod r11, java.lang.Iterable<kotlin.Pair<java.lang.String, java.lang.String>> r12, byte[] r13, int r14, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.network.IAndroidNetworkProvider.Response> r15) throws java.lang.Exception {
            Nj.l r0 = new Nj.l
            kotlin.coroutines.Continuation r15 = com.apple.android.music.library3.W.c(r15)
            r1 = 1
            r0.<init>(r1, r15)
            r0.s()
            jk.A$a r15 = new jk.A$a
            r15.<init>()
            r15.h(r10)
            java.util.Iterator r10 = r12.iterator()
        L19:
            boolean r12 = r10.hasNext()
            if (r12 == 0) goto L35
            java.lang.Object r12 = r10.next()
            kotlin.Pair r12 = (kotlin.Pair) r12
            java.lang.Object r1 = r12.component1()
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Object r12 = r12.component2()
            java.lang.String r12 = (java.lang.String) r12
            r15.a(r1, r12)
            goto L19
        L35:
            int[] r10 = com.apple.mediaservices.amskit.network.AMSOKHTTPNetworkProvider.WhenMappings.$EnumSwitchMapping$0
            int r11 = r11.ordinal()
            r10 = r10[r11]
            switch(r10) {
                case 1: goto L5e;
                case 2: goto L5b;
                case 3: goto L58;
                case 4: goto L55;
                case 5: goto L52;
                case 6: goto L4f;
                case 7: goto L4c;
                case 8: goto L49;
                case 9: goto L46;
                default: goto L40;
            }
        L40:
            ai.n r9 = new ai.n
            r9.<init>()
            throw r9
        L46:
            java.lang.String r10 = "TRACE"
            goto L60
        L49:
            java.lang.String r10 = "PUT"
            goto L60
        L4c:
            java.lang.String r10 = "POST"
            goto L60
        L4f:
            java.lang.String r10 = "PATCH"
            goto L60
        L52:
            java.lang.String r10 = "OPTIONS"
            goto L60
        L55:
            java.lang.String r10 = "HEAD"
            goto L60
        L58:
            java.lang.String r10 = "GET"
            goto L60
        L5b:
            java.lang.String r10 = "DELETE"
            goto L60
        L5e:
            java.lang.String r10 = "CONNECT"
        L60:
            r11 = 0
            r12 = 0
            if (r13 == 0) goto L72
            int r1 = r13.length
            int r2 = r13.length
            long r3 = (long) r2
            long r5 = (long) r11
            long r7 = (long) r1
            kk.b.c(r3, r5, r7)
            jk.B r2 = new jk.B
            r2.<init>(r1, r12, r13)
            r12 = r2
        L72:
            r15.f(r10, r12)
            com.apple.mediaservices.amskit.network.AMSOKHTTPMetricsListener r10 = new com.apple.mediaservices.amskit.network.AMSOKHTTPMetricsListener
            r10.<init>()
            jk.y r12 = access$getClient$p(r9)
            jk.y$a r12 = r12.b()
            long r13 = (long) r14
            java.util.concurrent.TimeUnit r1 = java.util.concurrent.TimeUnit.MILLISECONDS
            java.lang.String r2 = "unit"
            kotlin.jvm.internal.l.g(r1, r2)
            java.lang.String r2 = "timeout"
            int r2 = kk.b.b(r2, r13, r1)
            r12.f61544x = r2
            r12.b(r13, r1)
            r12.c(r13, r1)
            r12.a(r13, r1)
            J4.R2 r13 = new J4.R2
            r13.<init>(r10)
            r12.f61527e = r13
            r12.f61530h = r11
            jk.y r11 = new jk.y
            r11.<init>(r12)
            jk.A r12 = r15.b()
            nk.e r11 = r11.a(r12)
            com.apple.mediaservices.amskit.network.AMSOKHTTPNetworkProvider$submitRequest$2$1 r12 = new com.apple.mediaservices.amskit.network.AMSOKHTTPNetworkProvider$submitRequest$2$1
            r12.<init>(r11)
            r0.u(r12)
            com.apple.mediaservices.amskit.network.AMSOKHTTPNetworkProvider$submitRequest$2$2 r12 = new com.apple.mediaservices.amskit.network.AMSOKHTTPNetworkProvider$submitRequest$2$2
            r12.<init>(r10, r9, r0)
            r11.z0(r12)
            java.lang.Object r9 = r0.r()
            fi.a r10 = p129fi.a.COROUTINE_SUSPENDED
            return r9
    }

    @Override // com.apple.mediaservices.amskit.network.IAndroidNetworkProvider
    public void shutdown() {
            r3 = this;
            jk.y r0 = r3.client
            jk.n r0 = r0.f61503a
            monitor-enter(r0)
            java.util.ArrayDeque<nk.e$a> r1 = r0.f61433b     // Catch: java.lang.Throwable -> L1d
            java.util.Iterator r1 = r1.iterator()     // Catch: java.lang.Throwable -> L1d
        Lb:
            boolean r2 = r1.hasNext()     // Catch: java.lang.Throwable -> L1d
            if (r2 == 0) goto L1f
            java.lang.Object r2 = r1.next()     // Catch: java.lang.Throwable -> L1d
            nk.e$a r2 = (nk.e.a) r2     // Catch: java.lang.Throwable -> L1d
            nk.e r2 = r2.f66201c     // Catch: java.lang.Throwable -> L1d
            r2.cancel()     // Catch: java.lang.Throwable -> L1d
            goto Lb
        L1d:
            r3 = move-exception
            goto L5c
        L1f:
            java.util.ArrayDeque<nk.e$a> r1 = r0.f61434c     // Catch: java.lang.Throwable -> L1d
            java.util.Iterator r1 = r1.iterator()     // Catch: java.lang.Throwable -> L1d
        L25:
            boolean r2 = r1.hasNext()     // Catch: java.lang.Throwable -> L1d
            if (r2 == 0) goto L37
            java.lang.Object r2 = r1.next()     // Catch: java.lang.Throwable -> L1d
            nk.e$a r2 = (nk.e.a) r2     // Catch: java.lang.Throwable -> L1d
            nk.e r2 = r2.f66201c     // Catch: java.lang.Throwable -> L1d
            r2.cancel()     // Catch: java.lang.Throwable -> L1d
            goto L25
        L37:
            java.util.ArrayDeque<nk.e> r1 = r0.f61435d     // Catch: java.lang.Throwable -> L1d
            java.util.Iterator r1 = r1.iterator()     // Catch: java.lang.Throwable -> L1d
        L3d:
            boolean r2 = r1.hasNext()     // Catch: java.lang.Throwable -> L1d
            if (r2 == 0) goto L4d
            java.lang.Object r2 = r1.next()     // Catch: java.lang.Throwable -> L1d
            nk.e r2 = (nk.e) r2     // Catch: java.lang.Throwable -> L1d
            r2.cancel()     // Catch: java.lang.Throwable -> L1d
            goto L3d
        L4d:
            monitor-exit(r0)
            jk.y r3 = r3.client
            jk.n r3 = r3.f61503a
            java.util.concurrent.ExecutorService r3 = r3.a()
            java.util.concurrent.ThreadPoolExecutor r3 = (java.util.concurrent.ThreadPoolExecutor) r3
            r3.shutdown()
            return
        L5c:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L1d
            throw r3
    }

    @Override // com.apple.mediaservices.amskit.network.IAndroidNetworkProvider
    public java.lang.Object submitRequest(java.lang.String r1, com.apple.mediaservices.amskit.network.IAndroidNetworkProvider.HTTPMethod r2, java.lang.Iterable<kotlin.Pair<java.lang.String, java.lang.String>> r3, byte[] r4, int r5, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.network.IAndroidNetworkProvider.Response> r6) throws java.lang.Exception {
            r0 = this;
            java.lang.Object r0 = submitRequest$suspendImpl(r0, r1, r2, r3, r4, r5, r6)
            return r0
    }
}
