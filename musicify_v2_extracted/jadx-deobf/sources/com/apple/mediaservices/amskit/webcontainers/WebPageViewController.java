package com.apple.mediaservices.amskit.webcontainers;

import com.apple.mediaservices.amskit.bindings.Expected;
import com.apple.mediaservices.amskit.network.HTTPRequest;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001c\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\u000f\u001a\u00020\u0010H\u0086@¢\u0006\u0002\u0010\u0011R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\b\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b¨\u0006\u0012"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/webcontainers/WebPageViewController;", "", "internal", "Lcom/apple/mediaservices/amskit/bindings/WebPageViewController;", "<init>", "(Lcom/apple/mediaservices/amskit/bindings/WebPageViewController;)V", "getInternal$AMSKit_fullRelease", "()Lcom/apple/mediaservices/amskit/bindings/WebPageViewController;", "webView", "Lcom/apple/mediaservices/amskit/webcontainers/IWebView;", "getWebView", "()Lcom/apple/mediaservices/amskit/webcontainers/IWebView;", "loadRequest", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "", "request", "Lcom/apple/mediaservices/amskit/network/HTTPRequest;", "(Lcom/apple/mediaservices/amskit/network/HTTPRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class WebPageViewController {
    private final com.apple.mediaservices.amskit.bindings.WebPageViewController internal;

    public WebPageViewController(com.apple.mediaservices.amskit.bindings.WebPageViewController internal) {
        C19981l.m26525g(internal, "internal");
        this.internal = internal;
    }

    /* JADX INFO: renamed from: getInternal$AMSKit_fullRelease, reason: from getter */
    public final com.apple.mediaservices.amskit.bindings.WebPageViewController getInternal() {
        return this.internal;
    }

    public final IWebView getWebView() {
        com.apple.mediaservices.amskit.bindings.IWebView webView = this.internal.getWebView();
        C19981l.m26524f(webView, "getWebView(...)");
        return IWebViewKt.unwrap(webView);
    }

    public final Object loadRequest(HTTPRequest hTTPRequest, Continuation<? super Expected<Unit>> continuation) {
        return this.internal.loadRequest(hTTPRequest.getInternal()).await(this.internal, continuation);
    }
}
