package com.apple.mediaservices.amskit.webcontainers;

import android.content.Context;
import com.apple.mediaservices.amskit.AMSKit;
import com.apple.mediaservices.amskit.accounts.MediaAccount;
import com.apple.mediaservices.amskit.bag.BagService;
import com.apple.mediaservices.amskit.bag.BagServiceImpl;
import com.apple.mediaservices.amskit.bindings.AMSURLKt;
import com.apple.mediaservices.amskit.bindings.Expected;
import com.apple.mediaservices.amskit.datastorage.AMSAnyMap;
import com.apple.mediaservices.amskit.idms.IdMSBagService;
import com.apple.mediaservices.amskit.webcontainers.action.AndroidBuyAction;
import com.apple.mediaservices.amskit.webcontainers.action.OpenApplicationAction;
import java.lang.ref.WeakReference;
import java.net.URL;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p292Nj.InterfaceC4052G;
import p355Qj.InterfaceC4871j0;
import p803oi.InterfaceC21237p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B!\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tB]\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0012\u0010\u0018\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00170\u0016¢\u0006\u0004\b\b\u0010\u0019J\r\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001b\u0010\u001cJ*\u0010#\u001a\b\u0012\u0004\u0012\u00020\"0!2\u0006\u0010\u001e\u001a\u00020\u001d2\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u001fH\u0087@¢\u0006\u0004\b#\u0010$J\r\u0010&\u001a\u00020%¢\u0006\u0004\b&\u0010'R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010(R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010)R\u001a\u0010\u0007\u001a\u00020\u00068\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0007\u0010*\u001a\u0004\b+\u0010,¨\u0006-"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/webcontainers/WebViewController;", "", "Lcom/apple/mediaservices/amskit/AMSKit;", "amsKit", "LNj/G;", "scope", "Lcom/apple/mediaservices/amskit/bindings/WebViewController;", "internal", "<init>", "(Lcom/apple/mediaservices/amskit/AMSKit;LNj/G;Lcom/apple/mediaservices/amskit/bindings/WebViewController;)V", "Lcom/apple/mediaservices/amskit/accounts/MediaAccount;", "mediaAccount", "Lcom/apple/mediaservices/amskit/bag/BagService;", "bagService", "Lcom/apple/mediaservices/amskit/idms/IdMSBagService;", "idMSBagService", "Lcom/apple/mediaservices/amskit/webcontainers/IWebHandler;", "webHandler", "Lcom/apple/mediaservices/amskit/webcontainers/IViewFactory;", "viewFactory", "Landroid/content/Context;", "androidContext", "LQj/j0;", "Ljava/lang/ref/WeakReference;", "activityContextHint", "(Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/accounts/MediaAccount;Lcom/apple/mediaservices/amskit/bag/BagService;Lcom/apple/mediaservices/amskit/idms/IdMSBagService;Lcom/apple/mediaservices/amskit/webcontainers/IWebHandler;Lcom/apple/mediaservices/amskit/webcontainers/IViewFactory;LNj/G;Landroid/content/Context;LQj/j0;)V", "Lcom/apple/mediaservices/amskit/webcontainers/WebClientContext;", "getContext", "()Lcom/apple/mediaservices/amskit/webcontainers/WebClientContext;", "Ljava/net/URL;", "url", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "pageData", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "", "loadURL", "(Ljava/net/URL;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/apple/mediaservices/amskit/webcontainers/IView;", "getView", "()Lcom/apple/mediaservices/amskit/webcontainers/IView;", "Lcom/apple/mediaservices/amskit/AMSKit;", "LNj/G;", "Lcom/apple/mediaservices/amskit/bindings/WebViewController;", "getInternal$AMSKit_fullRelease", "()Lcom/apple/mediaservices/amskit/bindings/WebViewController;", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class WebViewController {
    private final AMSKit amsKit;
    private final com.apple.mediaservices.amskit.bindings.WebViewController internal;
    private final InterfaceC4052G scope;

    public WebViewController(AMSKit amsKit, InterfaceC4052G scope, com.apple.mediaservices.amskit.bindings.WebViewController internal) {
        C19981l.m26525g(amsKit, "amsKit");
        C19981l.m26525g(scope, "scope");
        C19981l.m26525g(internal, "internal");
        this.amsKit = amsKit;
        this.scope = scope;
        this.internal = internal;
    }

    public static /* synthetic */ Object loadURL$default(WebViewController webViewController, URL url, AMSAnyMap aMSAnyMap, Continuation continuation, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            aMSAnyMap = null;
        }
        return webViewController.loadURL(url, aMSAnyMap, continuation);
    }

    public final WebClientContext getContext() {
        AMSKit aMSKit = this.amsKit;
        InterfaceC4052G interfaceC4052G = this.scope;
        com.apple.mediaservices.amskit.bindings.WebClientContext context = this.internal.getContext();
        C19981l.m26524f(context, "getContext(...)");
        return new WebClientContext(aMSKit, interfaceC4052G, context);
    }

    /* JADX INFO: renamed from: getInternal$AMSKit_fullRelease, reason: from getter */
    public final com.apple.mediaservices.amskit.bindings.WebViewController getInternal() {
        return this.internal;
    }

    public final IView getView() {
        com.apple.mediaservices.amskit.bindings.IView view = this.internal.getView();
        C19981l.m26524f(view, "getView(...)");
        return IViewKt.unwrap(view);
    }

    public final Object loadURL(URL url, AMSAnyMap aMSAnyMap, Continuation<? super Expected<Unit>> continuation) {
        return this.internal.loadURL(AMSURLKt.toAMSURL(url), aMSAnyMap != null ? aMSAnyMap.getInternal() : null).await(this.internal, continuation);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public WebViewController(AMSKit amsKit, MediaAccount mediaAccount, BagService bagService, IdMSBagService idMSBagService, IWebHandler webHandler, IViewFactory viewFactory, InterfaceC4052G scope, Context androidContext, InterfaceC4871j0<WeakReference<Context>> activityContextHint) {
        C19981l.m26525g(amsKit, "amsKit");
        C19981l.m26525g(mediaAccount, "mediaAccount");
        C19981l.m26525g(bagService, "bagService");
        C19981l.m26525g(idMSBagService, "idMSBagService");
        C19981l.m26525g(webHandler, "webHandler");
        C19981l.m26525g(viewFactory, "viewFactory");
        C19981l.m26525g(scope, "scope");
        C19981l.m26525g(androidContext, "androidContext");
        C19981l.m26525g(activityContextHint, "activityContextHint");
        com.apple.mediaservices.amskit.bindings.WebViewController webViewControllerMake = com.apple.mediaservices.amskit.bindings.WebViewController.make(amsKit.getSessionOrThrow(), mediaAccount.getInternal(), ((BagServiceImpl) bagService).getBag(), idMSBagService.getInternal(), IWebHandlerKt.nativeWrapper(webHandler, scope), IViewFactoryKt.nativeWrapper(viewFactory, amsKit, scope));
        C19981l.m26524f(webViewControllerMake, "make(...)");
        this(amsKit, scope, webViewControllerMake);
        WebActionRegistry actionRegistry = getContext().getWebJSDataProvider().getActionRegistry();
        actionRegistry.registerActionClass("AMSOpenApplicationAction", OpenApplicationAction.INSTANCE.makeFactory(androidContext));
        InterfaceC21237p<AMSAnyMap, WebClientContext, Expected<IWebAction>> interfaceC21237pMakeFactory = AndroidBuyAction.INSTANCE.makeFactory(amsKit, activityContextHint);
        if (interfaceC21237pMakeFactory == null) {
            return;
        }
        actionRegistry.registerActionClass("AMSBuyAction", interfaceC21237pMakeFactory);
    }
}
