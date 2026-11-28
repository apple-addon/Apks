package com.apple.mediaservices.amskit.webcontainers;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B!\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tB]\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0012\u0010\u0018\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00170\u0016¢\u0006\u0004\b\b\u0010\u0019J\r\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001b\u0010\u001cJ*\u0010#\u001a\b\u0012\u0004\u0012\u00020\"0!2\u0006\u0010\u001e\u001a\u00020\u001d2\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u001fH\u0087@¢\u0006\u0004\b#\u0010$J\r\u0010&\u001a\u00020%¢\u0006\u0004\b&\u0010'R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010(R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010)R\u001a\u0010\u0007\u001a\u00020\u00068\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0007\u0010*\u001a\u0004\b+\u0010,¨\u0006-"}, d2 = {"Lcom/apple/mediaservices/amskit/webcontainers/WebViewController;", "", "Lcom/apple/mediaservices/amskit/AMSKit;", "amsKit", "LNj/G;", "scope", "Lcom/apple/mediaservices/amskit/bindings/WebViewController;", "internal", "<init>", "(Lcom/apple/mediaservices/amskit/AMSKit;LNj/G;Lcom/apple/mediaservices/amskit/bindings/WebViewController;)V", "Lcom/apple/mediaservices/amskit/accounts/MediaAccount;", "mediaAccount", "Lcom/apple/mediaservices/amskit/bag/BagService;", "bagService", "Lcom/apple/mediaservices/amskit/idms/IdMSBagService;", "idMSBagService", "Lcom/apple/mediaservices/amskit/webcontainers/IWebHandler;", "webHandler", "Lcom/apple/mediaservices/amskit/webcontainers/IViewFactory;", "viewFactory", "Landroid/content/Context;", "androidContext", "LQj/j0;", "Ljava/lang/ref/WeakReference;", "activityContextHint", "(Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/accounts/MediaAccount;Lcom/apple/mediaservices/amskit/bag/BagService;Lcom/apple/mediaservices/amskit/idms/IdMSBagService;Lcom/apple/mediaservices/amskit/webcontainers/IWebHandler;Lcom/apple/mediaservices/amskit/webcontainers/IViewFactory;LNj/G;Landroid/content/Context;LQj/j0;)V", "Lcom/apple/mediaservices/amskit/webcontainers/WebClientContext;", "getContext", "()Lcom/apple/mediaservices/amskit/webcontainers/WebClientContext;", "Ljava/net/URL;", "url", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "pageData", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "", "loadURL", "(Ljava/net/URL;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/apple/mediaservices/amskit/webcontainers/IView;", "getView", "()Lcom/apple/mediaservices/amskit/webcontainers/IView;", "Lcom/apple/mediaservices/amskit/AMSKit;", "LNj/G;", "Lcom/apple/mediaservices/amskit/bindings/WebViewController;", "getInternal$AMSKit_fullRelease", "()Lcom/apple/mediaservices/amskit/bindings/WebViewController;", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class WebViewController {
    private final com.apple.mediaservices.amskit.AMSKit amsKit;
    private final com.apple.mediaservices.amskit.bindings.WebViewController internal;
    private final Nj.G scope;

    public WebViewController(com.apple.mediaservices.amskit.AMSKit r2, Nj.G r3, com.apple.mediaservices.amskit.bindings.WebViewController r4) {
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

    public WebViewController(com.apple.mediaservices.amskit.AMSKit r14, com.apple.mediaservices.amskit.accounts.MediaAccount r15, com.apple.mediaservices.amskit.bag.BagService r16, com.apple.mediaservices.amskit.idms.IdMSBagService r17, com.apple.mediaservices.amskit.webcontainers.IWebHandler r18, com.apple.mediaservices.amskit.webcontainers.IViewFactory r19, Nj.G r20, android.content.Context r21, Qj.j0<java.lang.ref.WeakReference<android.content.Context>> r22) {
            r13 = this;
            r0 = r16
            r1 = r18
            r2 = r19
            r3 = r20
            r4 = r21
            r5 = r22
            java.lang.String r6 = "amsKit"
            kotlin.jvm.internal.l.g(r14, r6)
            java.lang.String r6 = "mediaAccount"
            kotlin.jvm.internal.l.g(r15, r6)
            java.lang.String r6 = "bagService"
            kotlin.jvm.internal.l.g(r0, r6)
            java.lang.String r6 = "idMSBagService"
            r8 = r17
            kotlin.jvm.internal.l.g(r8, r6)
            java.lang.String r6 = "webHandler"
            kotlin.jvm.internal.l.g(r1, r6)
            java.lang.String r6 = "viewFactory"
            kotlin.jvm.internal.l.g(r2, r6)
            java.lang.String r6 = "scope"
            kotlin.jvm.internal.l.g(r3, r6)
            java.lang.String r6 = "androidContext"
            kotlin.jvm.internal.l.g(r4, r6)
            java.lang.String r6 = "activityContextHint"
            kotlin.jvm.internal.l.g(r5, r6)
            com.apple.mediaservices.amskit.bindings.Session r7 = r14.getSessionOrThrow()
            com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor r6 = r15.getInternal$AMSKit_fullRelease()
            com.apple.mediaservices.amskit.bag.BagServiceImpl r0 = (com.apple.mediaservices.amskit.bag.BagServiceImpl) r0
            com.apple.mediaservices.amskit.bindings.BagService r9 = r0.getBag()
            com.apple.mediaservices.amskit.bindings.IdMSBagService r10 = r8.getInternal$AMSKit_fullRelease()
            com.apple.mediaservices.amskit.bindings.IWebHandler r11 = com.apple.mediaservices.amskit.webcontainers.IWebHandlerKt.nativeWrapper(r1, r3)
            com.apple.mediaservices.amskit.bindings.AndroidViewFactory r12 = com.apple.mediaservices.amskit.webcontainers.IViewFactoryKt.nativeWrapper(r2, r14, r3)
            r8 = r6
            com.apple.mediaservices.amskit.bindings.WebViewController r0 = com.apple.mediaservices.amskit.bindings.WebViewController.make(r7, r8, r9, r10, r11, r12)
            java.lang.String r1 = "make(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            r13.<init>(r14, r3, r0)
            com.apple.mediaservices.amskit.webcontainers.WebClientContext r13 = r13.getContext()
            com.apple.mediaservices.amskit.webcontainers.WebJSDataProvider r13 = r13.getWebJSDataProvider()
            com.apple.mediaservices.amskit.webcontainers.WebActionRegistry r13 = r13.getActionRegistry()
            com.apple.mediaservices.amskit.webcontainers.action.OpenApplicationAction$Companion r0 = com.apple.mediaservices.amskit.webcontainers.action.OpenApplicationAction.Companion
            oi.p r0 = r0.makeFactory(r4)
            java.lang.String r1 = "AMSOpenApplicationAction"
            r13.registerActionClass(r1, r0)
            com.apple.mediaservices.amskit.webcontainers.action.AndroidBuyAction r0 = com.apple.mediaservices.amskit.webcontainers.action.AndroidBuyAction.INSTANCE
            oi.p r14 = r0.makeFactory(r14, r5)
            if (r14 != 0) goto L82
            return
        L82:
            java.lang.String r0 = "AMSBuyAction"
            r13.registerActionClass(r0, r14)
            return
    }

    public static /* synthetic */ java.lang.Object loadURL$default(com.apple.mediaservices.amskit.webcontainers.WebViewController r0, java.net.URL r1, com.apple.mediaservices.amskit.datastorage.AMSAnyMap r2, kotlin.coroutines.Continuation r3, int r4, java.lang.Object r5) {
            r4 = r4 & 2
            if (r4 == 0) goto L5
            r2 = 0
        L5:
            java.lang.Object r0 = r0.loadURL(r1, r2, r3)
            return r0
    }

    public final com.apple.mediaservices.amskit.webcontainers.WebClientContext getContext() {
            r4 = this;
            com.apple.mediaservices.amskit.webcontainers.WebClientContext r0 = new com.apple.mediaservices.amskit.webcontainers.WebClientContext
            com.apple.mediaservices.amskit.AMSKit r1 = r4.amsKit
            Nj.G r2 = r4.scope
            com.apple.mediaservices.amskit.bindings.WebViewController r4 = r4.internal
            com.apple.mediaservices.amskit.bindings.WebClientContext r4 = r4.getContext()
            java.lang.String r3 = "getContext(...)"
            kotlin.jvm.internal.l.f(r4, r3)
            r0.<init>(r1, r2, r4)
            return r0
    }

    public final com.apple.mediaservices.amskit.bindings.WebViewController getInternal$AMSKit_fullRelease() {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.WebViewController r0 = r0.internal
            return r0
    }

    public final com.apple.mediaservices.amskit.webcontainers.IView getView() {
            r1 = this;
            com.apple.mediaservices.amskit.bindings.WebViewController r1 = r1.internal
            com.apple.mediaservices.amskit.bindings.IView r1 = r1.getView()
            java.lang.String r0 = "getView(...)"
            kotlin.jvm.internal.l.f(r1, r0)
            com.apple.mediaservices.amskit.webcontainers.IView r1 = com.apple.mediaservices.amskit.webcontainers.IViewKt.unwrap(r1)
            return r1
    }

    public final java.lang.Object loadURL(java.net.URL r2, com.apple.mediaservices.amskit.datastorage.AMSAnyMap r3, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.Expected<kotlin.Unit>> r4) {
            r1 = this;
            com.apple.mediaservices.amskit.bindings.WebViewController r0 = r1.internal
            com.apple.mediaservices.amskit.bindings.AMSURL r2 = com.apple.mediaservices.amskit.bindings.AMSURLKt.toAMSURL(r2)
            if (r3 == 0) goto Ld
            com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl r3 = r3.getInternal$AMSKit_fullRelease()
            goto Le
        Ld:
            r3 = 0
        Le:
            com.apple.mediaservices.amskit.bindings.UnitTask r2 = r0.loadURL(r2, r3)
            com.apple.mediaservices.amskit.bindings.WebViewController r1 = r1.internal
            java.lang.Object r1 = r2.await(r1, r4)
            return r1
    }
}
