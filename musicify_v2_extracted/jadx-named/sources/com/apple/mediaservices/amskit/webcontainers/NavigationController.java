package com.apple.mediaservices.amskit.webcontainers;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\b\u001a\u00020\tJ\u001e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0087@¢\u0006\u0002\u0010\u0010R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/webcontainers/NavigationController;", "", "internal", "Lcom/apple/mediaservices/amskit/bindings/NavigationController;", "<init>", "(Lcom/apple/mediaservices/amskit/bindings/NavigationController;)V", "getInternal$AMSKit_fullRelease", "()Lcom/apple/mediaservices/amskit/bindings/NavigationController;", "getView", "Lcom/apple/mediaservices/amskit/webcontainers/IView;", "pushViewController", "", "webViewController", "Lcom/apple/mediaservices/amskit/webcontainers/WebViewController;", "animated", "", "(Lcom/apple/mediaservices/amskit/webcontainers/WebViewController;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class NavigationController {
    private final com.apple.mediaservices.amskit.bindings.NavigationController internal;

    public NavigationController(com.apple.mediaservices.amskit.bindings.NavigationController internal) {
        C19981l.m26525g(internal, "internal");
        this.internal = internal;
    }

    /* JADX INFO: renamed from: getInternal$AMSKit_fullRelease, reason: from getter */
    public final com.apple.mediaservices.amskit.bindings.NavigationController getInternal() {
        return this.internal;
    }

    public final IView getView() {
        com.apple.mediaservices.amskit.bindings.IView view = this.internal.getView();
        C19981l.m26524f(view, "getView(...)");
        return IViewKt.unwrap(view);
    }

    public final Object pushViewController(WebViewController webViewController, boolean z10, Continuation<? super Unit> continuation) {
        return this.internal.pushViewController(webViewController.getInternal(), z10).await(this.internal, continuation);
    }
}
