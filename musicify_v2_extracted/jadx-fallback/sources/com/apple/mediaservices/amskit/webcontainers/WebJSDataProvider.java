package com.apple.mediaservices.amskit.webcontainers;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0011\u0018\u00002\u00020\u0001B)\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0001¢\u0006\u0004\b\t\u0010\nJ\r\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ&\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0087@¢\u0006\u0004\b\u0014\u0010\u0015J\u001e\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u00122\u0006\u0010\u000f\u001a\u00020\u000eH\u0087@¢\u0006\u0004\b\u0017\u0010\u0018J\u0016\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012H\u0087@¢\u0006\u0004\b\u0019\u0010\u001aR\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001a\u0010\u0005\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010!\u001a\u0004\b\"\u0010#R\u0017\u0010\b\u001a\u00020\u00018\u0006¢\u0006\f\n\u0004\b\b\u0010$\u001a\u0004\b%\u0010&¨\u0006'"}, d2 = {"Lcom/apple/mediaservices/amskit/webcontainers/WebJSDataProvider;", "", "Lcom/apple/mediaservices/amskit/bindings/WebJSDataProvider;", "internal", "Lcom/apple/mediaservices/amskit/AMSKit;", "amsKit", "LNj/G;", "scope", "owner", "<init>", "(Lcom/apple/mediaservices/amskit/bindings/WebJSDataProvider;Lcom/apple/mediaservices/amskit/AMSKit;LNj/G;Ljava/lang/Object;)V", "Lcom/apple/mediaservices/amskit/webcontainers/WebActionRegistry;", "getActionRegistry", "()Lcom/apple/mediaservices/amskit/webcontainers/WebActionRegistry;", "", "message", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "options", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "", "postEvent", "(Ljava/lang/String;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "postMessage", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "syncProperties", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/apple/mediaservices/amskit/bindings/WebJSDataProvider;", "getInternal$AMSKit_fullRelease", "()Lcom/apple/mediaservices/amskit/bindings/WebJSDataProvider;", "Lcom/apple/mediaservices/amskit/AMSKit;", "getAmsKit$AMSKit_fullRelease", "()Lcom/apple/mediaservices/amskit/AMSKit;", "LNj/G;", "getScope", "()LNj/G;", "Ljava/lang/Object;", "getOwner", "()Ljava/lang/Object;", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class WebJSDataProvider {
    private final com.apple.mediaservices.amskit.AMSKit amsKit;
    private final com.apple.mediaservices.amskit.bindings.WebJSDataProvider internal;
    private final java.lang.Object owner;
    private final Nj.G scope;

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.webcontainers.WebJSDataProvider$postEvent$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @p150gi.e(c = "com.apple.mediaservices.amskit.webcontainers.WebJSDataProvider", f = "WebJSDataProvider.kt", l = {26}, m = "postEvent")
    public static final class AnonymousClass1 extends p150gi.c {
        java.lang.Object L$0;
        java.lang.Object L$1;
        int label;
        /* synthetic */ java.lang.Object result;
        final /* synthetic */ com.apple.mediaservices.amskit.webcontainers.WebJSDataProvider this$0;

        public AnonymousClass1(com.apple.mediaservices.amskit.webcontainers.WebJSDataProvider r1, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.webcontainers.WebJSDataProvider.AnonymousClass1> r2) {
                r0 = this;
                r0.this$0 = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                r1.result = r2
                int r2 = r1.label
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 | r0
                r1.label = r2
                com.apple.mediaservices.amskit.webcontainers.WebJSDataProvider r2 = r1.this$0
                r0 = 0
                java.lang.Object r1 = r2.postEvent(r0, r0, r1)
                return r1
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.webcontainers.WebJSDataProvider$postMessage$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @p150gi.e(c = "com.apple.mediaservices.amskit.webcontainers.WebJSDataProvider", f = "WebJSDataProvider.kt", l = {31}, m = "postMessage")
    public static final class C42611 extends p150gi.c {
        int label;
        /* synthetic */ java.lang.Object result;
        final /* synthetic */ com.apple.mediaservices.amskit.webcontainers.WebJSDataProvider this$0;

        public C42611(com.apple.mediaservices.amskit.webcontainers.WebJSDataProvider r1, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.webcontainers.WebJSDataProvider.C42611> r2) {
                r0 = this;
                r0.this$0 = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                r1.result = r2
                int r2 = r1.label
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 | r0
                r1.label = r2
                com.apple.mediaservices.amskit.webcontainers.WebJSDataProvider r2 = r1.this$0
                r0 = 0
                java.lang.Object r1 = r2.postMessage(r0, r1)
                return r1
        }
    }

    public WebJSDataProvider(com.apple.mediaservices.amskit.bindings.WebJSDataProvider r2, com.apple.mediaservices.amskit.AMSKit r3, Nj.G r4, java.lang.Object r5) {
            r1 = this;
            java.lang.String r0 = "internal"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "amsKit"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "scope"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.String r0 = "owner"
            kotlin.jvm.internal.l.g(r5, r0)
            r1.<init>()
            r1.internal = r2
            r1.amsKit = r3
            r1.scope = r4
            r1.owner = r5
            return
    }

    public static /* synthetic */ byte[] a(com.apple.mediaservices.amskit.bindings.DataBuffer r0) {
            byte[] r0 = postMessage$lambda$1(r0)
            return r0
    }

    private static final byte[] postMessage$lambda$1(com.apple.mediaservices.amskit.bindings.DataBuffer r0) {
            byte[] r0 = r0.getData()
            return r0
    }

    public final com.apple.mediaservices.amskit.webcontainers.WebActionRegistry getActionRegistry() {
            r5 = this;
            com.apple.mediaservices.amskit.webcontainers.WebActionRegistry r0 = new com.apple.mediaservices.amskit.webcontainers.WebActionRegistry
            com.apple.mediaservices.amskit.AMSKit r1 = r5.amsKit
            Nj.G r2 = r5.scope
            com.apple.mediaservices.amskit.bindings.WebJSDataProvider r3 = r5.internal
            com.apple.mediaservices.amskit.bindings.WebActionRegistry r3 = r3.getActionRegistry()
            java.lang.String r4 = "getActionRegistry(...)"
            kotlin.jvm.internal.l.f(r3, r4)
            r0.<init>(r1, r2, r3, r5)
            return r0
    }

    public final com.apple.mediaservices.amskit.AMSKit getAmsKit$AMSKit_fullRelease() {
            r0 = this;
            com.apple.mediaservices.amskit.AMSKit r0 = r0.amsKit
            return r0
    }

    public final com.apple.mediaservices.amskit.bindings.WebJSDataProvider getInternal$AMSKit_fullRelease() {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.WebJSDataProvider r0 = r0.internal
            return r0
    }

    public final java.lang.Object getOwner() {
            r0 = this;
            java.lang.Object r0 = r0.owner
            return r0
    }

    public final Nj.G getScope() {
            r0 = this;
            Nj.G r0 = r0.scope
            return r0
    }

    public final java.lang.Object postEvent(java.lang.String r6, com.apple.mediaservices.amskit.datastorage.AMSAnyMap r7, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.Expected<kotlin.Unit>> r8) {
            r5 = this;
            boolean r0 = r8 instanceof com.apple.mediaservices.amskit.webcontainers.WebJSDataProvider.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r8
            com.apple.mediaservices.amskit.webcontainers.WebJSDataProvider$postEvent$1 r0 = (com.apple.mediaservices.amskit.webcontainers.WebJSDataProvider.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.apple.mediaservices.amskit.webcontainers.WebJSDataProvider$postEvent$1 r0 = new com.apple.mediaservices.amskit.webcontainers.WebJSDataProvider$postEvent$1
            r0.<init>(r5, r8)
        L18:
            java.lang.Object r8 = r0.result
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L3a
            if (r2 != r3) goto L32
            java.lang.Object r5 = r0.L$1
            java.lang.AutoCloseable r5 = (java.lang.AutoCloseable) r5
            java.lang.Object r6 = r0.L$0
            java.lang.AutoCloseable r6 = (java.lang.AutoCloseable) r6
            p020ai.r.b(r8)     // Catch: java.lang.Throwable -> L30
            goto L69
        L30:
            r7 = move-exception
            goto L74
        L32:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L3a:
            p020ai.r.b(r8)
            com.apple.mediaservices.amskit.bindings.StringView$Companion r8 = com.apple.mediaservices.amskit.bindings.StringView.Companion
            org.bytedeco.javacpp.BytePointer r8 = new org.bytedeco.javacpp.BytePointer
            r8.<init>(r6)
            com.apple.mediaservices.amskit.bindings.StringView r2 = new com.apple.mediaservices.amskit.bindings.StringView     // Catch: java.lang.Throwable -> L7f
            int r6 = r6.length()     // Catch: java.lang.Throwable -> L7f
            r2.<init>(r8, r6, r4)     // Catch: java.lang.Throwable -> L7f
            com.apple.mediaservices.amskit.bindings.WebJSDataProvider r6 = r5.internal     // Catch: java.lang.Throwable -> L77
            com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl r7 = r7.getInternal$AMSKit_fullRelease()     // Catch: java.lang.Throwable -> L77
            com.apple.mediaservices.amskit.bindings.UnitTask r6 = r6.postEvent(r2, r7)     // Catch: java.lang.Throwable -> L77
            com.apple.mediaservices.amskit.bindings.WebJSDataProvider r5 = r5.internal     // Catch: java.lang.Throwable -> L77
            r0.L$0 = r8     // Catch: java.lang.Throwable -> L77
            r0.L$1 = r2     // Catch: java.lang.Throwable -> L77
            r0.label = r3     // Catch: java.lang.Throwable -> L77
            java.lang.Object r5 = r6.await(r5, r0)     // Catch: java.lang.Throwable -> L77
            if (r5 != r1) goto L66
            return r1
        L66:
            r6 = r8
            r8 = r5
            r5 = r2
        L69:
            com.apple.mediaservices.amskit.bindings.Expected r8 = (com.apple.mediaservices.amskit.bindings.Expected) r8     // Catch: java.lang.Throwable -> L30
            N5.b0.b(r5, r4)     // Catch: java.lang.Throwable -> L72
            N5.b0.b(r6, r4)
            return r8
        L72:
            r5 = move-exception
            goto L81
        L74:
            r2 = r5
            r8 = r6
            goto L79
        L77:
            r5 = move-exception
            r7 = r5
        L79:
            throw r7     // Catch: java.lang.Throwable -> L7a
        L7a:
            r5 = move-exception
            N5.b0.b(r2, r7)     // Catch: java.lang.Throwable -> L7f
            throw r5     // Catch: java.lang.Throwable -> L7f
        L7f:
            r5 = move-exception
            r6 = r8
        L81:
            throw r5     // Catch: java.lang.Throwable -> L82
        L82:
            r7 = move-exception
            N5.b0.b(r6, r5)
            throw r7
    }

    public final java.lang.Object postMessage(java.lang.String r5, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.Expected<byte[]>> r6) {
            r4 = this;
            boolean r0 = r6 instanceof com.apple.mediaservices.amskit.webcontainers.WebJSDataProvider.C42611
            if (r0 == 0) goto L13
            r0 = r6
            com.apple.mediaservices.amskit.webcontainers.WebJSDataProvider$postMessage$1 r0 = (com.apple.mediaservices.amskit.webcontainers.WebJSDataProvider.C42611) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.apple.mediaservices.amskit.webcontainers.WebJSDataProvider$postMessage$1 r0 = new com.apple.mediaservices.amskit.webcontainers.WebJSDataProvider$postMessage$1
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.result
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            p020ai.r.b(r6)
            goto L48
        L27:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L2f:
            p020ai.r.b(r6)
            com.apple.mediaservices.amskit.bindings.WebJSDataProvider r6 = r4.internal
            com.apple.mediaservices.amskit.bindings.DataBuffer r2 = new com.apple.mediaservices.amskit.bindings.DataBuffer
            r2.<init>(r5)
            com.apple.mediaservices.amskit.bindings.DataBufferTask r5 = r6.postMessage(r2)
            com.apple.mediaservices.amskit.bindings.WebJSDataProvider r4 = r4.internal
            r0.label = r3
            java.lang.Object r6 = r5.await(r4, r0)
            if (r6 != r1) goto L48
            return r1
        L48:
            com.apple.mediaservices.amskit.bindings.Expected r6 = (com.apple.mediaservices.amskit.bindings.Expected) r6
            I.J0 r4 = new I.J0
            r5 = 6
            r4.<init>(r5)
            com.apple.mediaservices.amskit.bindings.Expected r4 = com.apple.mediaservices.amskit.bindings.ExpectedKt.map(r6, r4)
            return r4
    }

    public final java.lang.Object syncProperties(kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.Expected<kotlin.Unit>> r2) {
            r1 = this;
            com.apple.mediaservices.amskit.bindings.WebJSDataProvider r0 = r1.internal
            com.apple.mediaservices.amskit.bindings.UnitTask r0 = r0.syncProperties()
            com.apple.mediaservices.amskit.bindings.WebJSDataProvider r1 = r1.internal
            java.lang.Object r1 = r0.await(r1, r2)
            return r1
    }
}
