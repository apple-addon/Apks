package com.apple.mediaservices.amskit.webcontainers;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B!\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001e\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u000b\u001a\u00020\nH\u0086@¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0016\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\rH\u0007¢\u0006\u0004\b\u0016\u0010\u0017J\u0016\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00130\fH\u0087@¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001a\u0010\u0007\u001a\u00020\u00068\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0007\u0010 \u001a\u0004\b!\u0010\"R\u0011\u0010\u000b\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\b#\u0010$R#\u0010*\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u00020'0&0%8F¢\u0006\u0006\u001a\u0004\b(\u0010)R\u0013\u0010.\u001a\u0004\u0018\u00010+8F¢\u0006\u0006\u001a\u0004\b,\u0010-R\u0011\u00101\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\b/\u00100R\u0013\u00105\u001a\u0004\u0018\u0001028F¢\u0006\u0006\u001a\u0004\b3\u00104R\u0011\u00107\u001a\u0002068F¢\u0006\u0006\u001a\u0004\b7\u00108R\u0011\u0010:\u001a\u0002068F¢\u0006\u0006\u001a\u0004\b9\u00108R\u0013\u0010=\u001a\u0004\u0018\u00010'8F¢\u0006\u0006\u001a\u0004\b;\u0010<R\u0011\u0010?\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\b>\u00100R\u0011\u0010A\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\b@\u00100R\u0011\u0010C\u001a\u0002068F¢\u0006\u0006\u001a\u0004\bB\u00108R\u0013\u0010E\u001a\u0004\u0018\u00010'8F¢\u0006\u0006\u001a\u0004\bD\u0010<R\u0011\u0010I\u001a\u00020F8F¢\u0006\u0006\u001a\u0004\bG\u0010HR\u001c\u0010N\u001a\n K*\u0004\u0018\u00010J0J8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bL\u0010MR\u0016\u0010R\u001a\u0004\u0018\u00010O8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bP\u0010Q¨\u0006S"}, d2 = {"Lcom/apple/mediaservices/amskit/webcontainers/WebClientContext;", "", "Lcom/apple/mediaservices/amskit/AMSKit;", "amsKit", "LNj/G;", "scope", "Lcom/apple/mediaservices/amskit/bindings/WebClientContext;", "internal", "<init>", "(Lcom/apple/mediaservices/amskit/AMSKit;LNj/G;Lcom/apple/mediaservices/amskit/bindings/WebClientContext;)V", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "account", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "Lcom/apple/mediaservices/amskit/accounts/MediaAccount;", "getAccountFromJSAccount", "(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/apple/mediaservices/amskit/webcontainers/WebJSDataProvider;", "getWebJSDataProvider", "()Lcom/apple/mediaservices/amskit/webcontainers/WebJSDataProvider;", "", "onPropertiesChanged", "()V", "makeJSAccountFromAccount", "(Lcom/apple/mediaservices/amskit/accounts/MediaAccount;)Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "reloadAccount", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/apple/mediaservices/amskit/AMSKit;", "getAmsKit", "()Lcom/apple/mediaservices/amskit/AMSKit;", "LNj/G;", "getScope", "()LNj/G;", "Lcom/apple/mediaservices/amskit/bindings/WebClientContext;", "getInternal$AMSKit_fullRelease", "()Lcom/apple/mediaservices/amskit/bindings/WebClientContext;", "getAccount", "()Lcom/apple/mediaservices/amskit/accounts/MediaAccount;", "LFj/i;", "Lkotlin/Pair;", "", "getHeaders", "()LFj/i;", "headers", "Lcom/apple/mediaservices/amskit/bag/Bag;", "getBag", "()Lcom/apple/mediaservices/amskit/bag/Bag;", "bag", "getClientOptions", "()Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "clientOptions", "Ljava/net/URL;", "getInitialURL", "()Ljava/net/URL;", "initialURL", "", "isBootstrapComplete", "()Z", "getLoadUsingPlatformWebView", "loadUsingPlatformWebView", "getLogKey", "()Ljava/lang/String;", "logKey", "getMetricsOverlay", "metricsOverlay", "getPerformanceMetricsOverlay", "performanceMetricsOverlay", "getReducedMemoryMode", "reducedMemoryMode", "getVersion", "version", "Lcom/apple/mediaservices/amskit/webcontainers/WebPageViewController;", "getWebPageViewController", "()Lcom/apple/mediaservices/amskit/webcontainers/WebPageViewController;", "webPageViewController", "Lcom/apple/mediaservices/amskit/network/IHandlerAdaptor;", "kotlin.jvm.PlatformType", "getNetworkHandler$AMSKit_fullRelease", "()Lcom/apple/mediaservices/amskit/network/IHandlerAdaptor;", "networkHandler", "Lcom/apple/mediaservices/amskit/network/FinanceRequestHandlerAdaptor;", "getFinanceRequestHandler$AMSKit_fullRelease", "()Lcom/apple/mediaservices/amskit/network/FinanceRequestHandlerAdaptor;", "financeRequestHandler", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class WebClientContext {
    private final com.apple.mediaservices.amskit.AMSKit amsKit;
    private final com.apple.mediaservices.amskit.bindings.WebClientContext internal;
    private final Nj.G scope;

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.webcontainers.WebClientContext$getAccountFromJSAccount$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @p150gi.e(c = "com.apple.mediaservices.amskit.webcontainers.WebClientContext", f = "WebClientContext.kt", l = {74}, m = "getAccountFromJSAccount")
    public static final class AnonymousClass1 extends p150gi.c {
        int label;
        /* synthetic */ java.lang.Object result;
        final /* synthetic */ com.apple.mediaservices.amskit.webcontainers.WebClientContext this$0;

        public AnonymousClass1(com.apple.mediaservices.amskit.webcontainers.WebClientContext r1, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.webcontainers.WebClientContext.AnonymousClass1> r2) {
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
                com.apple.mediaservices.amskit.webcontainers.WebClientContext r2 = r1.this$0
                r0 = 0
                java.lang.Object r1 = r2.getAccountFromJSAccount(r0, r1)
                return r1
        }
    }

    public WebClientContext(com.apple.mediaservices.amskit.AMSKit r2, Nj.G r3, com.apple.mediaservices.amskit.bindings.WebClientContext r4) {
            r1 = this;
            java.lang.String r0 = "amsKit"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "scope"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "internal"
            kotlin.jvm.internal.l.g(r4, r0)
            r1.<init>()
            r1.amsKit = r2
            r1.scope = r3
            r1.internal = r4
            return
    }

    public static /* synthetic */ com.apple.mediaservices.amskit.accounts.MediaAccount a(com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor r0) {
            com.apple.mediaservices.amskit.accounts.MediaAccount r0 = getAccountFromJSAccount$lambda$1(r0)
            return r0
    }

    private static final com.apple.mediaservices.amskit.accounts.MediaAccount getAccountFromJSAccount$lambda$1(com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor r1) {
            com.apple.mediaservices.amskit.accounts.MediaAccount r0 = new com.apple.mediaservices.amskit.accounts.MediaAccount
            kotlin.jvm.internal.l.d(r1)
            r0.<init>(r1)
            return r0
    }

    public final com.apple.mediaservices.amskit.accounts.MediaAccount getAccount() {
            r2 = this;
            com.apple.mediaservices.amskit.accounts.MediaAccount r0 = new com.apple.mediaservices.amskit.accounts.MediaAccount
            com.apple.mediaservices.amskit.bindings.WebClientContext r2 = r2.internal
            com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor r2 = r2.getAccount()
            java.lang.String r1 = "getAccount(...)"
            kotlin.jvm.internal.l.f(r2, r1)
            r0.<init>(r2)
            return r0
    }

    public final java.lang.Object getAccountFromJSAccount(com.apple.mediaservices.amskit.datastorage.AMSAnyMap r5, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.Expected<com.apple.mediaservices.amskit.accounts.MediaAccount>> r6) {
            r4 = this;
            boolean r0 = r6 instanceof com.apple.mediaservices.amskit.webcontainers.WebClientContext.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r6
            com.apple.mediaservices.amskit.webcontainers.WebClientContext$getAccountFromJSAccount$1 r0 = (com.apple.mediaservices.amskit.webcontainers.WebClientContext.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.apple.mediaservices.amskit.webcontainers.WebClientContext$getAccountFromJSAccount$1 r0 = new com.apple.mediaservices.amskit.webcontainers.WebClientContext$getAccountFromJSAccount$1
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.result
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            p020ai.r.b(r6)
            goto L47
        L27:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L2f:
            p020ai.r.b(r6)
            com.apple.mediaservices.amskit.bindings.WebClientContext r6 = r4.internal
            com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl r5 = r5.getInternal$AMSKit_fullRelease()
            com.apple.mediaservices.amskit.bindings.MediaAccountAdaptorTask r5 = r6.getAccountFromJSAccount(r5)
            com.apple.mediaservices.amskit.bindings.WebClientContext r4 = r4.internal
            r0.label = r3
            java.lang.Object r6 = r5.await(r4, r0)
            if (r6 != r1) goto L47
            return r1
        L47:
            com.apple.mediaservices.amskit.bindings.Expected r6 = (com.apple.mediaservices.amskit.bindings.Expected) r6
            O.p0 r4 = new O.p0
            r5 = 4
            r4.<init>(r5)
            com.apple.mediaservices.amskit.bindings.Expected r4 = com.apple.mediaservices.amskit.bindings.ExpectedKt.map(r6, r4)
            return r4
    }

    public final com.apple.mediaservices.amskit.AMSKit getAmsKit() {
            r0 = this;
            com.apple.mediaservices.amskit.AMSKit r0 = r0.amsKit
            return r0
    }

    public final com.apple.mediaservices.amskit.bag.Bag getBag() {
            r1 = this;
            com.apple.mediaservices.amskit.bindings.WebClientContext r1 = r1.internal
            com.apple.mediaservices.amskit.bindings.IBag r1 = r1.getBag()
            if (r1 == 0) goto Le
            com.apple.mediaservices.amskit.bag.BagImpl r0 = new com.apple.mediaservices.amskit.bag.BagImpl
            r0.<init>(r1)
            return r0
        Le:
            r1 = 0
            return r1
    }

    public final com.apple.mediaservices.amskit.datastorage.AMSAnyMap getClientOptions() {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.WebClientContext r0 = r0.internal
            com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl r0 = r0.getClientOptions()
            com.apple.mediaservices.amskit.datastorage.AMSAnyMap r0 = r0.wrap()
            return r0
    }

    public final com.apple.mediaservices.amskit.network.FinanceRequestHandlerAdaptor getFinanceRequestHandler$AMSKit_fullRelease() {
            r1 = this;
            com.apple.mediaservices.amskit.bindings.WebClientContext r1 = r1.internal
            com.apple.mediaservices.amskit.network.IHandlerAdaptor r1 = r1.getNetworkRequestHandler()
            com.apple.mediaservices.amskit.network.FinanceRequestHandlerAdaptor r1 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.getIHandlerAsFinanceHandler(r1)
            boolean r0 = r1.isNull()
            if (r0 != 0) goto L11
            return r1
        L11:
            r1 = 0
            return r1
    }

    public final Fj.i<kotlin.Pair<java.lang.String, java.lang.String>> getHeaders() {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.WebClientContext r0 = r0.internal
            com.apple.mediaservices.amskit.bindings.IHTTPHeaderMap r0 = r0.getHeaders()
            Fj.i r0 = r0.asSequence()
            return r0
    }

    public final java.net.URL getInitialURL() {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.WebClientContext r0 = r0.internal
            com.apple.mediaservices.amskit.bindings.AMSURL r0 = r0.getInitialURL()
            if (r0 == 0) goto Ld
            java.net.URL r0 = r0.toURL$AMSKit_fullRelease()
            return r0
        Ld:
            r0 = 0
            return r0
    }

    public final com.apple.mediaservices.amskit.bindings.WebClientContext getInternal$AMSKit_fullRelease() {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.WebClientContext r0 = r0.internal
            return r0
    }

    public final boolean getLoadUsingPlatformWebView() {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.WebClientContext r0 = r0.internal
            boolean r0 = r0.getLoadUsingPlatformWebView()
            return r0
    }

    public final java.lang.String getLogKey() {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.WebClientContext r0 = r0.internal
            java.lang.String r0 = r0.getLogKey()
            return r0
    }

    public final com.apple.mediaservices.amskit.datastorage.AMSAnyMap getMetricsOverlay() {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.WebClientContext r0 = r0.internal
            com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl r0 = r0.getMetricsOverlay()
            com.apple.mediaservices.amskit.datastorage.AMSAnyMap r0 = r0.wrap()
            return r0
    }

    public final com.apple.mediaservices.amskit.network.IHandlerAdaptor getNetworkHandler$AMSKit_fullRelease() {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.WebClientContext r0 = r0.internal
            com.apple.mediaservices.amskit.network.IHandlerAdaptor r0 = r0.getNetworkRequestHandler()
            return r0
    }

    public final com.apple.mediaservices.amskit.datastorage.AMSAnyMap getPerformanceMetricsOverlay() {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.WebClientContext r0 = r0.internal
            com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl r0 = r0.getPerformanceMetricsOverlay()
            com.apple.mediaservices.amskit.datastorage.AMSAnyMap r0 = r0.wrap()
            return r0
    }

    public final boolean getReducedMemoryMode() {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.WebClientContext r0 = r0.internal
            boolean r0 = r0.getReducedMemoryMode()
            return r0
    }

    public final Nj.G getScope() {
            r0 = this;
            Nj.G r0 = r0.scope
            return r0
    }

    public final java.lang.String getVersion() {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.WebClientContext r0 = r0.internal
            java.lang.String r0 = r0.getVersion()
            return r0
    }

    public final com.apple.mediaservices.amskit.webcontainers.WebJSDataProvider getWebJSDataProvider() {
            r4 = this;
            com.apple.mediaservices.amskit.webcontainers.WebJSDataProvider r0 = new com.apple.mediaservices.amskit.webcontainers.WebJSDataProvider
            com.apple.mediaservices.amskit.bindings.WebClientContext r1 = r4.internal
            com.apple.mediaservices.amskit.bindings.WebJSDataProvider r1 = r1.getWebJSDataProvider()
            java.lang.String r2 = "getWebJSDataProvider(...)"
            kotlin.jvm.internal.l.f(r1, r2)
            com.apple.mediaservices.amskit.AMSKit r2 = r4.amsKit
            Nj.G r3 = r4.scope
            r0.<init>(r1, r2, r3, r4)
            return r0
    }

    public final com.apple.mediaservices.amskit.webcontainers.WebPageViewController getWebPageViewController() {
            r2 = this;
            com.apple.mediaservices.amskit.webcontainers.WebPageViewController r0 = new com.apple.mediaservices.amskit.webcontainers.WebPageViewController
            com.apple.mediaservices.amskit.bindings.WebClientContext r2 = r2.internal
            com.apple.mediaservices.amskit.bindings.WebPageViewController r2 = r2.getWebPage()
            java.lang.String r1 = "getWebPage(...)"
            kotlin.jvm.internal.l.f(r2, r1)
            r0.<init>(r2)
            return r0
    }

    public final boolean isBootstrapComplete() {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.WebClientContext r0 = r0.internal
            boolean r0 = r0.getIsBootstrapComplete()
            return r0
    }

    public final com.apple.mediaservices.amskit.datastorage.AMSAnyMap makeJSAccountFromAccount(com.apple.mediaservices.amskit.accounts.MediaAccount r2) {
            r1 = this;
            java.lang.String r0 = "account"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.mediaservices.amskit.bindings.WebClientContext r1 = r1.internal
            com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor r2 = r2.getInternal$AMSKit_fullRelease()
            com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl r1 = r1.makeJSAccountFromAccount(r2)
            com.apple.mediaservices.amskit.datastorage.AMSAnyMap r1 = r1.wrap()
            return r1
    }

    public final void onPropertiesChanged() {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.WebClientContext r0 = r0.internal
            r0.onPropertiesChanged()
            return
    }

    public final java.lang.Object reloadAccount(kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.Expected<kotlin.Unit>> r2) {
            r1 = this;
            com.apple.mediaservices.amskit.bindings.WebClientContext r0 = r1.internal
            com.apple.mediaservices.amskit.bindings.UnitTask r0 = r0.reloadAccount()
            com.apple.mediaservices.amskit.bindings.WebClientContext r1 = r1.internal
            java.lang.Object r1 = r0.await(r1, r2)
            return r1
    }
}
