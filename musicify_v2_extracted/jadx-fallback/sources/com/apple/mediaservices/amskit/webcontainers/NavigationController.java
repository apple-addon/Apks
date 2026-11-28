package com.apple.mediaservices.amskit.webcontainers;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\b\u001a\u00020\tJ\u001e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0087@¢\u0006\u0002\u0010\u0010R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/apple/mediaservices/amskit/webcontainers/NavigationController;", "", "internal", "Lcom/apple/mediaservices/amskit/bindings/NavigationController;", "<init>", "(Lcom/apple/mediaservices/amskit/bindings/NavigationController;)V", "getInternal$AMSKit_fullRelease", "()Lcom/apple/mediaservices/amskit/bindings/NavigationController;", "getView", "Lcom/apple/mediaservices/amskit/webcontainers/IView;", "pushViewController", "", "webViewController", "Lcom/apple/mediaservices/amskit/webcontainers/WebViewController;", "animated", "", "(Lcom/apple/mediaservices/amskit/webcontainers/WebViewController;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class NavigationController {
    private final com.apple.mediaservices.amskit.bindings.NavigationController internal;

    public NavigationController(com.apple.mediaservices.amskit.bindings.NavigationController r2) {
            r1 = this;
            java.lang.String r0 = "internal"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.internal = r2
            return
    }

    public final com.apple.mediaservices.amskit.bindings.NavigationController getInternal$AMSKit_fullRelease() {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.NavigationController r0 = r0.internal
            return r0
    }

    public final com.apple.mediaservices.amskit.webcontainers.IView getView() {
            r1 = this;
            com.apple.mediaservices.amskit.bindings.NavigationController r1 = r1.internal
            com.apple.mediaservices.amskit.bindings.IView r1 = r1.getView()
            java.lang.String r0 = "getView(...)"
            kotlin.jvm.internal.l.f(r1, r0)
            com.apple.mediaservices.amskit.webcontainers.IView r1 = com.apple.mediaservices.amskit.webcontainers.IViewKt.unwrap(r1)
            return r1
    }

    public final java.lang.Object pushViewController(com.apple.mediaservices.amskit.webcontainers.WebViewController r2, boolean r3, kotlin.coroutines.Continuation<? super kotlin.Unit> r4) {
            r1 = this;
            com.apple.mediaservices.amskit.bindings.NavigationController r0 = r1.internal
            com.apple.mediaservices.amskit.bindings.WebViewController r2 = r2.getInternal$AMSKit_fullRelease()
            com.apple.mediaservices.amskit.bindings.UnitGuaranteedTask r2 = r0.pushViewController(r2, r3)
            com.apple.mediaservices.amskit.bindings.NavigationController r1 = r1.internal
            java.lang.Object r1 = r2.await(r1, r4)
            return r1
    }
}
