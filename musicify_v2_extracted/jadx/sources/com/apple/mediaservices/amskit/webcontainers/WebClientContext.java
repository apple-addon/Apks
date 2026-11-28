package com.apple.mediaservices.amskit.webcontainers;

import Nj.G;
import O.C1769p0;
import com.apple.mediaservices.amskit.AMSKit;
import com.apple.mediaservices.amskit.accounts.MediaAccount;
import com.apple.mediaservices.amskit.bag.Bag;
import com.apple.mediaservices.amskit.bag.BagImpl;
import com.apple.mediaservices.amskit.bindings.AMSURL;
import com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore;
import com.apple.mediaservices.amskit.bindings.Expected;
import com.apple.mediaservices.amskit.bindings.ExpectedKt;
import com.apple.mediaservices.amskit.bindings.IBag;
import com.apple.mediaservices.amskit.bindings.MediaAccountAdaptorTask;
import com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor;
import com.apple.mediaservices.amskit.datastorage.AMSAnyMap;
import com.apple.mediaservices.amskit.network.FinanceRequestHandlerAdaptor;
import com.apple.mediaservices.amskit.network.IHandlerAdaptor;
import java.net.URL;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B!\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001e\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u000b\u001a\u00020\nH\u0086@¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0016\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\rH\u0007¢\u0006\u0004\b\u0016\u0010\u0017J\u0016\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00130\fH\u0087@¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001a\u0010\u0007\u001a\u00020\u00068\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0007\u0010 \u001a\u0004\b!\u0010\"R\u0011\u0010\u000b\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\b#\u0010$R#\u0010*\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u00020'0&0%8F¢\u0006\u0006\u001a\u0004\b(\u0010)R\u0013\u0010.\u001a\u0004\u0018\u00010+8F¢\u0006\u0006\u001a\u0004\b,\u0010-R\u0011\u00101\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\b/\u00100R\u0013\u00105\u001a\u0004\u0018\u0001028F¢\u0006\u0006\u001a\u0004\b3\u00104R\u0011\u00107\u001a\u0002068F¢\u0006\u0006\u001a\u0004\b7\u00108R\u0011\u0010:\u001a\u0002068F¢\u0006\u0006\u001a\u0004\b9\u00108R\u0013\u0010=\u001a\u0004\u0018\u00010'8F¢\u0006\u0006\u001a\u0004\b;\u0010<R\u0011\u0010?\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\b>\u00100R\u0011\u0010A\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\b@\u00100R\u0011\u0010C\u001a\u0002068F¢\u0006\u0006\u001a\u0004\bB\u00108R\u0013\u0010E\u001a\u0004\u0018\u00010'8F¢\u0006\u0006\u001a\u0004\bD\u0010<R\u0011\u0010I\u001a\u00020F8F¢\u0006\u0006\u001a\u0004\bG\u0010HR\u001c\u0010N\u001a\n K*\u0004\u0018\u00010J0J8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bL\u0010MR\u0016\u0010R\u001a\u0004\u0018\u00010O8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bP\u0010Q¨\u0006S"}, d2 = {"Lcom/apple/mediaservices/amskit/webcontainers/WebClientContext;", "", "Lcom/apple/mediaservices/amskit/AMSKit;", "amsKit", "LNj/G;", "scope", "Lcom/apple/mediaservices/amskit/bindings/WebClientContext;", "internal", "<init>", "(Lcom/apple/mediaservices/amskit/AMSKit;LNj/G;Lcom/apple/mediaservices/amskit/bindings/WebClientContext;)V", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "account", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "Lcom/apple/mediaservices/amskit/accounts/MediaAccount;", "getAccountFromJSAccount", "(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/apple/mediaservices/amskit/webcontainers/WebJSDataProvider;", "getWebJSDataProvider", "()Lcom/apple/mediaservices/amskit/webcontainers/WebJSDataProvider;", "", "onPropertiesChanged", "()V", "makeJSAccountFromAccount", "(Lcom/apple/mediaservices/amskit/accounts/MediaAccount;)Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "reloadAccount", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/apple/mediaservices/amskit/AMSKit;", "getAmsKit", "()Lcom/apple/mediaservices/amskit/AMSKit;", "LNj/G;", "getScope", "()LNj/G;", "Lcom/apple/mediaservices/amskit/bindings/WebClientContext;", "getInternal$AMSKit_fullRelease", "()Lcom/apple/mediaservices/amskit/bindings/WebClientContext;", "getAccount", "()Lcom/apple/mediaservices/amskit/accounts/MediaAccount;", "LFj/i;", "Lkotlin/Pair;", "", "getHeaders", "()LFj/i;", "headers", "Lcom/apple/mediaservices/amskit/bag/Bag;", "getBag", "()Lcom/apple/mediaservices/amskit/bag/Bag;", "bag", "getClientOptions", "()Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "clientOptions", "Ljava/net/URL;", "getInitialURL", "()Ljava/net/URL;", "initialURL", "", "isBootstrapComplete", "()Z", "getLoadUsingPlatformWebView", "loadUsingPlatformWebView", "getLogKey", "()Ljava/lang/String;", "logKey", "getMetricsOverlay", "metricsOverlay", "getPerformanceMetricsOverlay", "performanceMetricsOverlay", "getReducedMemoryMode", "reducedMemoryMode", "getVersion", "version", "Lcom/apple/mediaservices/amskit/webcontainers/WebPageViewController;", "getWebPageViewController", "()Lcom/apple/mediaservices/amskit/webcontainers/WebPageViewController;", "webPageViewController", "Lcom/apple/mediaservices/amskit/network/IHandlerAdaptor;", "kotlin.jvm.PlatformType", "getNetworkHandler$AMSKit_fullRelease", "()Lcom/apple/mediaservices/amskit/network/IHandlerAdaptor;", "networkHandler", "Lcom/apple/mediaservices/amskit/network/FinanceRequestHandlerAdaptor;", "getFinanceRequestHandler$AMSKit_fullRelease", "()Lcom/apple/mediaservices/amskit/network/FinanceRequestHandlerAdaptor;", "financeRequestHandler", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class WebClientContext {
    private final AMSKit amsKit;
    private final com.apple.mediaservices.amskit.bindings.WebClientContext internal;
    private final G scope;

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.webcontainers.WebClientContext$getAccountFromJSAccount$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @p150gi.e(c = "com.apple.mediaservices.amskit.webcontainers.WebClientContext", f = "WebClientContext.kt", l = {74}, m = "getAccountFromJSAccount")
    public static final class AnonymousClass1 extends p150gi.c {
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WebClientContext.this.getAccountFromJSAccount(null, this);
        }
    }

    public WebClientContext(AMSKit amsKit, G scope, com.apple.mediaservices.amskit.bindings.WebClientContext internal) {
        kotlin.jvm.internal.l.g(amsKit, "amsKit");
        kotlin.jvm.internal.l.g(scope, "scope");
        kotlin.jvm.internal.l.g(internal, "internal");
        this.amsKit = amsKit;
        this.scope = scope;
        this.internal = internal;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MediaAccount getAccountFromJSAccount$lambda$1(MediaAccountAdaptor mediaAccountAdaptor) {
        kotlin.jvm.internal.l.d(mediaAccountAdaptor);
        return new MediaAccount(mediaAccountAdaptor);
    }

    public final MediaAccount getAccount() {
        MediaAccountAdaptor account = this.internal.getAccount();
        kotlin.jvm.internal.l.f(account, "getAccount(...)");
        return new MediaAccount(account);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object getAccountFromJSAccount(AMSAnyMap aMSAnyMap, Continuation<? super Expected<MediaAccount>> continuation) {
        AnonymousClass1 anonymousClass1;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i10 = anonymousClass1.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i10 - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object objAwait = anonymousClass1.result;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = anonymousClass1.label;
        if (i11 == 0) {
            r.b(objAwait);
            MediaAccountAdaptorTask accountFromJSAccount = this.internal.getAccountFromJSAccount(aMSAnyMap.getInternal());
            com.apple.mediaservices.amskit.bindings.WebClientContext webClientContext = this.internal;
            anonymousClass1.label = 1;
            objAwait = accountFromJSAccount.await(webClientContext, anonymousClass1);
            if (objAwait == aVar) {
                return aVar;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(objAwait);
        }
        return ExpectedKt.map((Expected) objAwait, new C1769p0(4));
    }

    public final AMSKit getAmsKit() {
        return this.amsKit;
    }

    public final Bag getBag() {
        IBag bag = this.internal.getBag();
        if (bag != null) {
            return new BagImpl(bag);
        }
        return null;
    }

    public final AMSAnyMap getClientOptions() {
        return this.internal.getClientOptions().wrap();
    }

    public final FinanceRequestHandlerAdaptor getFinanceRequestHandler$AMSKit_fullRelease() {
        FinanceRequestHandlerAdaptor iHandlerAsFinanceHandler = AppleMediaServicesCore.getIHandlerAsFinanceHandler(this.internal.getNetworkRequestHandler());
        if (iHandlerAsFinanceHandler.isNull()) {
            return null;
        }
        return iHandlerAsFinanceHandler;
    }

    public final Fj.i<Pair<String, String>> getHeaders() {
        return this.internal.getHeaders().asSequence();
    }

    public final URL getInitialURL() {
        AMSURL initialURL = this.internal.getInitialURL();
        if (initialURL != null) {
            return initialURL.toURL$AMSKit_fullRelease();
        }
        return null;
    }

    /* JADX INFO: renamed from: getInternal$AMSKit_fullRelease, reason: from getter */
    public final com.apple.mediaservices.amskit.bindings.WebClientContext getInternal() {
        return this.internal;
    }

    public final boolean getLoadUsingPlatformWebView() {
        return this.internal.getLoadUsingPlatformWebView();
    }

    public final String getLogKey() {
        return this.internal.getLogKey();
    }

    public final AMSAnyMap getMetricsOverlay() {
        return this.internal.getMetricsOverlay().wrap();
    }

    public final IHandlerAdaptor getNetworkHandler$AMSKit_fullRelease() {
        return this.internal.getNetworkRequestHandler();
    }

    public final AMSAnyMap getPerformanceMetricsOverlay() {
        return this.internal.getPerformanceMetricsOverlay().wrap();
    }

    public final boolean getReducedMemoryMode() {
        return this.internal.getReducedMemoryMode();
    }

    public final G getScope() {
        return this.scope;
    }

    public final String getVersion() {
        return this.internal.getVersion();
    }

    public final WebJSDataProvider getWebJSDataProvider() {
        com.apple.mediaservices.amskit.bindings.WebJSDataProvider webJSDataProvider = this.internal.getWebJSDataProvider();
        kotlin.jvm.internal.l.f(webJSDataProvider, "getWebJSDataProvider(...)");
        return new WebJSDataProvider(webJSDataProvider, this.amsKit, this.scope, this);
    }

    public final WebPageViewController getWebPageViewController() {
        com.apple.mediaservices.amskit.bindings.WebPageViewController webPage = this.internal.getWebPage();
        kotlin.jvm.internal.l.f(webPage, "getWebPage(...)");
        return new WebPageViewController(webPage);
    }

    public final boolean isBootstrapComplete() {
        return this.internal.getIsBootstrapComplete();
    }

    public final AMSAnyMap makeJSAccountFromAccount(MediaAccount account) {
        kotlin.jvm.internal.l.g(account, "account");
        return this.internal.makeJSAccountFromAccount(account.getInternal()).wrap();
    }

    public final void onPropertiesChanged() {
        this.internal.onPropertiesChanged();
    }

    public final Object reloadAccount(Continuation<? super Expected<Unit>> continuation) {
        return this.internal.reloadAccount().await(this.internal, continuation);
    }
}
