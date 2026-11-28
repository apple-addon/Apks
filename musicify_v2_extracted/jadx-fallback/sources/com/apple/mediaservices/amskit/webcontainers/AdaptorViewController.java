package com.apple.mediaservices.amskit.webcontainers;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\u0019\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\nJ\u0016\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0007H\u0086@¢\u0006\u0002\u0010\u0010R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0011"}, d2 = {"Lcom/apple/mediaservices/amskit/webcontainers/AdaptorViewController;", "", "internal", "Lcom/apple/mediaservices/amskit/bindings/AdaptorViewController;", "<init>", "(Lcom/apple/mediaservices/amskit/bindings/AdaptorViewController;)V", "webViewController", "Lcom/apple/mediaservices/amskit/webcontainers/WebViewController;", "view", "Lcom/apple/mediaservices/amskit/webcontainers/IView;", "(Lcom/apple/mediaservices/amskit/webcontainers/WebViewController;Lcom/apple/mediaservices/amskit/webcontainers/IView;)V", "getInternal$AMSKit_fullRelease", "()Lcom/apple/mediaservices/amskit/bindings/AdaptorViewController;", "present", "", "viewController", "(Lcom/apple/mediaservices/amskit/webcontainers/WebViewController;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AdaptorViewController {
    private final com.apple.mediaservices.amskit.bindings.AdaptorViewController internal;

    public AdaptorViewController(com.apple.mediaservices.amskit.bindings.AdaptorViewController r2) {
            r1 = this;
            java.lang.String r0 = "internal"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.internal = r2
            return
    }

    public AdaptorViewController(com.apple.mediaservices.amskit.webcontainers.WebViewController r2, com.apple.mediaservices.amskit.webcontainers.IView r3) {
            r1 = this;
            java.lang.String r0 = "webViewController"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "view"
            kotlin.jvm.internal.l.g(r3, r0)
            com.apple.mediaservices.amskit.bindings.WebViewController r2 = r2.getInternal$AMSKit_fullRelease()
            com.apple.mediaservices.amskit.bindings.AndroidView r3 = com.apple.mediaservices.amskit.webcontainers.IViewKt.viewNativeWrapper(r3)
            com.apple.mediaservices.amskit.bindings.AdaptorViewController r2 = com.apple.mediaservices.amskit.bindings.AdaptorViewController.make(r2, r3)
            java.lang.String r3 = "make(...)"
            kotlin.jvm.internal.l.f(r2, r3)
            r1.<init>(r2)
            return
    }

    public final com.apple.mediaservices.amskit.bindings.AdaptorViewController getInternal$AMSKit_fullRelease() {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.AdaptorViewController r0 = r0.internal
            return r0
    }

    public final java.lang.Object present(com.apple.mediaservices.amskit.webcontainers.WebViewController r3, kotlin.coroutines.Continuation<? super kotlin.Unit> r4) {
            r2 = this;
            com.apple.mediaservices.amskit.bindings.AdaptorViewController r0 = r2.internal
            com.apple.mediaservices.amskit.bindings.WebViewController r3 = r3.getInternal$AMSKit_fullRelease()
            r1 = 0
            com.apple.mediaservices.amskit.bindings.UnitGuaranteedTask r3 = r0.presentViewController(r3, r1)
            com.apple.mediaservices.amskit.bindings.AdaptorViewController r2 = r2.internal
            java.lang.Object r2 = r3.await(r2, r4)
            return r2
    }
}
