package com.apple.mediaservices.amskit.webcontainers;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001c\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\u000f\u001a\u00020\u0010H\u0086@¢\u0006\u0002\u0010\u0011R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\b\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b¨\u0006\u0012"}, d2 = {"Lcom/apple/mediaservices/amskit/webcontainers/WebPageViewController;", "", "internal", "Lcom/apple/mediaservices/amskit/bindings/WebPageViewController;", "<init>", "(Lcom/apple/mediaservices/amskit/bindings/WebPageViewController;)V", "getInternal$AMSKit_fullRelease", "()Lcom/apple/mediaservices/amskit/bindings/WebPageViewController;", "webView", "Lcom/apple/mediaservices/amskit/webcontainers/IWebView;", "getWebView", "()Lcom/apple/mediaservices/amskit/webcontainers/IWebView;", "loadRequest", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "", "request", "Lcom/apple/mediaservices/amskit/network/HTTPRequest;", "(Lcom/apple/mediaservices/amskit/network/HTTPRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class WebPageViewController {
    private final com.apple.mediaservices.amskit.bindings.WebPageViewController internal;

    public WebPageViewController(com.apple.mediaservices.amskit.bindings.WebPageViewController r2) {
            r1 = this;
            java.lang.String r0 = "internal"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.internal = r2
            return
    }

    public final com.apple.mediaservices.amskit.bindings.WebPageViewController getInternal$AMSKit_fullRelease() {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.WebPageViewController r0 = r0.internal
            return r0
    }

    public final com.apple.mediaservices.amskit.webcontainers.IWebView getWebView() {
            r1 = this;
            com.apple.mediaservices.amskit.bindings.WebPageViewController r1 = r1.internal
            com.apple.mediaservices.amskit.bindings.IWebView r1 = r1.getWebView()
            java.lang.String r0 = "getWebView(...)"
            kotlin.jvm.internal.l.f(r1, r0)
            com.apple.mediaservices.amskit.webcontainers.IWebView r1 = com.apple.mediaservices.amskit.webcontainers.IWebViewKt.unwrap(r1)
            return r1
    }

    public final java.lang.Object loadRequest(com.apple.mediaservices.amskit.network.HTTPRequest r2, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.Expected<kotlin.Unit>> r3) {
            r1 = this;
            com.apple.mediaservices.amskit.bindings.WebPageViewController r0 = r1.internal
            com.apple.mediaservices.amskit.bindings.HTTPRequest r2 = r2.getInternal$AMSKit_fullRelease()
            com.apple.mediaservices.amskit.bindings.UnitTask r2 = r0.loadRequest(r2)
            com.apple.mediaservices.amskit.bindings.WebPageViewController r1 = r1.internal
            java.lang.Object r1 = r2.await(r1, r3)
            return r1
    }
}
