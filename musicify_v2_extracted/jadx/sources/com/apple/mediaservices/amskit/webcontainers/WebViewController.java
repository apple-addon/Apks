package com.apple.mediaservices.amskit.webcontainers;

import Nj.G;
import Qj.j0;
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
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B!\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tB]\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0012\u0010\u0018\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00170\u0016¢\u0006\u0004\b\b\u0010\u0019J\r\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001b\u0010\u001cJ*\u0010#\u001a\b\u0012\u0004\u0012\u00020\"0!2\u0006\u0010\u001e\u001a\u00020\u001d2\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u001fH\u0087@¢\u0006\u0004\b#\u0010$J\r\u0010&\u001a\u00020%¢\u0006\u0004\b&\u0010'R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010(R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010)R\u001a\u0010\u0007\u001a\u00020\u00068\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0007\u0010*\u001a\u0004\b+\u0010,¨\u0006-"}, d2 = {"Lcom/apple/mediaservices/amskit/webcontainers/WebViewController;", "", "Lcom/apple/mediaservices/amskit/AMSKit;", "amsKit", "LNj/G;", "scope", "Lcom/apple/mediaservices/amskit/bindings/WebViewController;", "internal", "<init>", "(Lcom/apple/mediaservices/amskit/AMSKit;LNj/G;Lcom/apple/mediaservices/amskit/bindings/WebViewController;)V", "Lcom/apple/mediaservices/amskit/accounts/MediaAccount;", "mediaAccount", "Lcom/apple/mediaservices/amskit/bag/BagService;", "bagService", "Lcom/apple/mediaservices/amskit/idms/IdMSBagService;", "idMSBagService", "Lcom/apple/mediaservices/amskit/webcontainers/IWebHandler;", "webHandler", "Lcom/apple/mediaservices/amskit/webcontainers/IViewFactory;", "viewFactory", "Landroid/content/Context;", "androidContext", "LQj/j0;", "Ljava/lang/ref/WeakReference;", "activityContextHint", "(Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/accounts/MediaAccount;Lcom/apple/mediaservices/amskit/bag/BagService;Lcom/apple/mediaservices/amskit/idms/IdMSBagService;Lcom/apple/mediaservices/amskit/webcontainers/IWebHandler;Lcom/apple/mediaservices/amskit/webcontainers/IViewFactory;LNj/G;Landroid/content/Context;LQj/j0;)V", "Lcom/apple/mediaservices/amskit/webcontainers/WebClientContext;", "getContext", "()Lcom/apple/mediaservices/amskit/webcontainers/WebClientContext;", "Ljava/net/URL;", "url", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "pageData", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "", "loadURL", "(Ljava/net/URL;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/apple/mediaservices/amskit/webcontainers/IView;", "getView", "()Lcom/apple/mediaservices/amskit/webcontainers/IView;", "Lcom/apple/mediaservices/amskit/AMSKit;", "LNj/G;", "Lcom/apple/mediaservices/amskit/bindings/WebViewController;", "getInternal$AMSKit_fullRelease", "()Lcom/apple/mediaservices/amskit/bindings/WebViewController;", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class WebViewController {
    private final AMSKit amsKit;
    private final com.apple.mediaservices.amskit.bindings.WebViewController internal;
    private final G scope;

    public WebViewController(AMSKit amsKit, G scope, com.apple.mediaservices.amskit.bindings.WebViewController internal) {
        kotlin.jvm.internal.l.g(amsKit, "amsKit");
        kotlin.jvm.internal.l.g(scope, "scope");
        kotlin.jvm.internal.l.g(internal, "internal");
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
        G g10 = this.scope;
        com.apple.mediaservices.amskit.bindings.WebClientContext context = this.internal.getContext();
        kotlin.jvm.internal.l.f(context, "getContext(...)");
        return new WebClientContext(aMSKit, g10, context);
    }

    /* JADX INFO: renamed from: getInternal$AMSKit_fullRelease, reason: from getter */
    public final com.apple.mediaservices.amskit.bindings.WebViewController getInternal() {
        return this.internal;
    }

    public final IView getView() {
        com.apple.mediaservices.amskit.bindings.IView view = this.internal.getView();
        kotlin.jvm.internal.l.f(view, "getView(...)");
        return IViewKt.unwrap(view);
    }

    public final Object loadURL(URL url, AMSAnyMap aMSAnyMap, Continuation<? super Expected<Unit>> continuation) {
        return this.internal.loadURL(AMSURLKt.toAMSURL(url), aMSAnyMap != null ? aMSAnyMap.getInternal() : null).await(this.internal, continuation);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public WebViewController(AMSKit amsKit, MediaAccount mediaAccount, BagService bagService, IdMSBagService idMSBagService, IWebHandler webHandler, IViewFactory viewFactory, G scope, Context androidContext, j0<WeakReference<Context>> activityContextHint) {
        kotlin.jvm.internal.l.g(amsKit, "amsKit");
        kotlin.jvm.internal.l.g(mediaAccount, "mediaAccount");
        kotlin.jvm.internal.l.g(bagService, "bagService");
        kotlin.jvm.internal.l.g(idMSBagService, "idMSBagService");
        kotlin.jvm.internal.l.g(webHandler, "webHandler");
        kotlin.jvm.internal.l.g(viewFactory, "viewFactory");
        kotlin.jvm.internal.l.g(scope, "scope");
        kotlin.jvm.internal.l.g(androidContext, "androidContext");
        kotlin.jvm.internal.l.g(activityContextHint, "activityContextHint");
        com.apple.mediaservices.amskit.bindings.WebViewController webViewControllerMake = com.apple.mediaservices.amskit.bindings.WebViewController.make(amsKit.getSessionOrThrow(), mediaAccount.getInternal(), ((BagServiceImpl) bagService).getBag(), idMSBagService.getInternal(), IWebHandlerKt.nativeWrapper(webHandler, scope), IViewFactoryKt.nativeWrapper(viewFactory, amsKit, scope));
        kotlin.jvm.internal.l.f(webViewControllerMake, "make(...)");
        this(amsKit, scope, webViewControllerMake);
        WebActionRegistry actionRegistry = getContext().getWebJSDataProvider().getActionRegistry();
        actionRegistry.registerActionClass("AMSOpenApplicationAction", OpenApplicationAction.INSTANCE.makeFactory(androidContext));
        p<AMSAnyMap, WebClientContext, Expected<IWebAction>> pVarMakeFactory = AndroidBuyAction.INSTANCE.makeFactory(amsKit, activityContextHint);
        if (pVarMakeFactory == null) {
            return;
        }
        actionRegistry.registerActionClass("AMSBuyAction", pVarMakeFactory);
    }
}
