package com.apple.mediaservices.amskit.webcontainers;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\u0019\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\nJ\u0016\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0007H\u0086@¢\u0006\u0002\u0010\u0010R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0011"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/webcontainers/AdaptorViewController;", "", "internal", "Lcom/apple/mediaservices/amskit/bindings/AdaptorViewController;", "<init>", "(Lcom/apple/mediaservices/amskit/bindings/AdaptorViewController;)V", "webViewController", "Lcom/apple/mediaservices/amskit/webcontainers/WebViewController;", "view", "Lcom/apple/mediaservices/amskit/webcontainers/IView;", "(Lcom/apple/mediaservices/amskit/webcontainers/WebViewController;Lcom/apple/mediaservices/amskit/webcontainers/IView;)V", "getInternal$AMSKit_fullRelease", "()Lcom/apple/mediaservices/amskit/bindings/AdaptorViewController;", "present", "", "viewController", "(Lcom/apple/mediaservices/amskit/webcontainers/WebViewController;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class AdaptorViewController {
    private final com.apple.mediaservices.amskit.bindings.AdaptorViewController internal;

    public AdaptorViewController(com.apple.mediaservices.amskit.bindings.AdaptorViewController internal) {
        C19981l.m26525g(internal, "internal");
        this.internal = internal;
    }

    /* JADX INFO: renamed from: getInternal$AMSKit_fullRelease, reason: from getter */
    public final com.apple.mediaservices.amskit.bindings.AdaptorViewController getInternal() {
        return this.internal;
    }

    public final Object present(WebViewController webViewController, Continuation<? super Unit> continuation) {
        return this.internal.presentViewController(webViewController.getInternal(), false).await(this.internal, continuation);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public AdaptorViewController(WebViewController webViewController, IView view) {
        C19981l.m26525g(webViewController, "webViewController");
        C19981l.m26525g(view, "view");
        com.apple.mediaservices.amskit.bindings.AdaptorViewController adaptorViewControllerMake = com.apple.mediaservices.amskit.bindings.AdaptorViewController.make(webViewController.getInternal(), IViewKt.viewNativeWrapper(view));
        C19981l.m26524f(adaptorViewControllerMake, "make(...)");
        this(adaptorViewControllerMake);
    }
}
