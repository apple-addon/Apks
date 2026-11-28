package com.apple.mediaservices.amskit.webcontainers;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J,\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0086@¢\u0006\u0002\u0010\u0011J\u0016\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u0015R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0016"}, d2 = {"Lcom/apple/mediaservices/amskit/webcontainers/ISandboxedWebHandler;", "", "internal", "Lcom/apple/mediaservices/amskit/bindings/AndroidSandboxedWebHandler;", "<init>", "(Lcom/apple/mediaservices/amskit/bindings/AndroidSandboxedWebHandler;)V", "getInternal$AMSKit_fullRelease", "()Lcom/apple/mediaservices/amskit/bindings/AndroidSandboxedWebHandler;", "didReceiveAction", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "Lcom/apple/mediaservices/amskit/datastorage/AMSAny;", "view", "Lcom/apple/mediaservices/amskit/webcontainers/ISandboxedWebView;", "action", "", "body", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "(Lcom/apple/mediaservices/amskit/webcontainers/ISandboxedWebView;Ljava/lang/String;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "didRedirectToSchemeWithURL", "", "url", "Ljava/net/URL;", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ISandboxedWebHandler {
    private final com.apple.mediaservices.amskit.bindings.AndroidSandboxedWebHandler internal;

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.webcontainers.ISandboxedWebHandler$didReceiveAction$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @p150gi.e(c = "com.apple.mediaservices.amskit.webcontainers.ISandboxedWebHandler", f = "ISandboxedWebView.kt", l = {26}, m = "didReceiveAction")
    public static final class AnonymousClass1 extends p150gi.c {
        int label;
        /* synthetic */ java.lang.Object result;
        final /* synthetic */ com.apple.mediaservices.amskit.webcontainers.ISandboxedWebHandler this$0;

        public AnonymousClass1(com.apple.mediaservices.amskit.webcontainers.ISandboxedWebHandler r1, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.webcontainers.ISandboxedWebHandler.AnonymousClass1> r2) {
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
                com.apple.mediaservices.amskit.webcontainers.ISandboxedWebHandler r2 = r1.this$0
                r0 = 0
                java.lang.Object r1 = r2.didReceiveAction(r0, r0, r0, r1)
                return r1
        }
    }

    public ISandboxedWebHandler(com.apple.mediaservices.amskit.bindings.AndroidSandboxedWebHandler r2) {
            r1 = this;
            java.lang.String r0 = "internal"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.internal = r2
            return
    }

    public static /* synthetic */ com.apple.mediaservices.amskit.datastorage.AMSAny a(com.apple.mediaservices.amskit.datastorage.AMSAnyImpl r0) {
            com.apple.mediaservices.amskit.datastorage.AMSAny r0 = didReceiveAction$lambda$0(r0)
            return r0
    }

    private static final com.apple.mediaservices.amskit.datastorage.AMSAny didReceiveAction$lambda$0(com.apple.mediaservices.amskit.datastorage.AMSAnyImpl r0) {
            com.apple.mediaservices.amskit.datastorage.AMSAny r0 = r0.wrap()
            return r0
    }

    public final java.lang.Object didReceiveAction(com.apple.mediaservices.amskit.webcontainers.ISandboxedWebView r5, java.lang.String r6, com.apple.mediaservices.amskit.datastorage.AMSAnyMap r7, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.Expected<com.apple.mediaservices.amskit.datastorage.AMSAny>> r8) {
            r4 = this;
            boolean r0 = r8 instanceof com.apple.mediaservices.amskit.webcontainers.ISandboxedWebHandler.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r8
            com.apple.mediaservices.amskit.webcontainers.ISandboxedWebHandler$didReceiveAction$1 r0 = (com.apple.mediaservices.amskit.webcontainers.ISandboxedWebHandler.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.apple.mediaservices.amskit.webcontainers.ISandboxedWebHandler$didReceiveAction$1 r0 = new com.apple.mediaservices.amskit.webcontainers.ISandboxedWebHandler$didReceiveAction$1
            r0.<init>(r4, r8)
        L18:
            java.lang.Object r8 = r0.result
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            p020ai.r.b(r8)
            goto L4b
        L27:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L2f:
            p020ai.r.b(r8)
            com.apple.mediaservices.amskit.bindings.AndroidSandboxedWebHandler r8 = r4.internal
            com.apple.mediaservices.amskit.bindings.AndroidSandboxedWebView r5 = com.apple.mediaservices.amskit.webcontainers.ISandboxedWebViewKt.nativeWrapper(r5)
            com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl r7 = r7.getInternal$AMSKit_fullRelease()
            com.apple.mediaservices.amskit.bindings.AMSAnyImplTask r5 = r8.didReceiveAction(r5, r6, r7)
            com.apple.mediaservices.amskit.bindings.AndroidSandboxedWebHandler r4 = r4.internal
            r0.label = r3
            java.lang.Object r8 = r5.await(r4, r0)
            if (r8 != r1) goto L4b
            return r1
        L4b:
            com.apple.mediaservices.amskit.bindings.Expected r8 = (com.apple.mediaservices.amskit.bindings.Expected) r8
            Fj.o r4 = new Fj.o
            r5 = 9
            r4.<init>(r5)
            com.apple.mediaservices.amskit.bindings.Expected r4 = com.apple.mediaservices.amskit.bindings.ExpectedKt.map(r8, r4)
            return r4
    }

    public final void didRedirectToSchemeWithURL(com.apple.mediaservices.amskit.webcontainers.ISandboxedWebView r2, java.net.URL r3) {
            r1 = this;
            java.lang.String r0 = "view"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "url"
            kotlin.jvm.internal.l.g(r3, r0)
            com.apple.mediaservices.amskit.bindings.AndroidSandboxedWebHandler r1 = r1.internal
            com.apple.mediaservices.amskit.bindings.AndroidSandboxedWebView r2 = com.apple.mediaservices.amskit.webcontainers.ISandboxedWebViewKt.nativeWrapper(r2)
            com.apple.mediaservices.amskit.bindings.AMSURL r3 = com.apple.mediaservices.amskit.bindings.AMSURLKt.toAMSURL(r3)
            r1.didRedirectToSchemeWithURL(r2, r3)
            return
    }

    public final com.apple.mediaservices.amskit.bindings.AndroidSandboxedWebHandler getInternal$AMSKit_fullRelease() {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.AndroidSandboxedWebHandler r0 = r0.internal
            return r0
    }
}
