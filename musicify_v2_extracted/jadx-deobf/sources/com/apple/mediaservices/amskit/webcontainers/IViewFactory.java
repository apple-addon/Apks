package com.apple.mediaservices.amskit.webcontainers;

import com.apple.android.music.mediaapi.models.RadioStation;
import com.apple.android.music.metrics.EnumC13331b;
import com.apple.mediaservices.amskit.datastorage.AMSAnyMap;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p803oi.InterfaceC21222a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000È\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J-\u0010\r\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00072\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tH&¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000fH&¢\u0006\u0004\b\u0012\u0010\u0013J/\u0010\u001b\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u0014H&¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001d\u001a\u00020\u001cH&¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010 \u001a\u00020\u001fH&¢\u0006\u0004\b \u0010!J-\u0010)\u001a\u00020\u001f2\u0006\u0010#\u001a\u00020\"2\u0006\u0010%\u001a\u00020$2\f\u0010(\u001a\b\u0012\u0004\u0012\u00020'0&H&¢\u0006\u0004\b)\u0010*J'\u0010/\u001a\u00020.2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010,\u001a\u00020+2\u0006\u0010-\u001a\u00020\nH&¢\u0006\u0004\b/\u00100J\u000f\u00102\u001a\u000201H&¢\u0006\u0004\b2\u00103J\u000f\u00105\u001a\u000204H&¢\u0006\u0004\b5\u00106J\u0017\u00108\u001a\u0002072\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b8\u00109J7\u0010B\u001a\u00020A2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010;\u001a\u00020:2\u0006\u0010<\u001a\u00020\n2\u0006\u0010>\u001a\u00020=2\u0006\u0010@\u001a\u00020?H&¢\u0006\u0004\bB\u0010CJ\u0017\u0010E\u001a\u00020D2\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\bE\u0010FJ\u0017\u0010H\u001a\u00020G2\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\bH\u0010IJ\u0018\u0010L\u001a\u00020K2\u0006\u0010J\u001a\u00020\fH¦@¢\u0006\u0004\bL\u0010Mø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006NÀ\u0006\u0001"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/webcontainers/IViewFactory;", "", "Lcom/apple/mediaservices/amskit/webcontainers/IViewEvents;", RadioStation.Relationship.EVENTS, "Lcom/apple/mediaservices/amskit/webcontainers/IView;", "makeView", "(Lcom/apple/mediaservices/amskit/webcontainers/IViewEvents;)Lcom/apple/mediaservices/amskit/webcontainers/IView;", "Lcom/apple/mediaservices/amskit/webcontainers/WebClientContext;", "webClientContext", "", "", "scripts", "Lcom/apple/mediaservices/amskit/webcontainers/IWebView;", "makeWebView", "(Lcom/apple/mediaservices/amskit/webcontainers/IViewEvents;Lcom/apple/mediaservices/amskit/webcontainers/WebClientContext;Ljava/util/List;)Lcom/apple/mediaservices/amskit/webcontainers/IWebView;", "Lcom/apple/mediaservices/amskit/webcontainers/IViewColor$ColorName;", "name", "Lcom/apple/mediaservices/amskit/webcontainers/IViewColor;", "makeColorFromName", "(Lcom/apple/mediaservices/amskit/webcontainers/IViewColor$ColorName;)Lcom/apple/mediaservices/amskit/webcontainers/IViewColor;", "Lai/v;", "r", "g", "b", CarrierLinkQueryParameters.ADAM_ID, "makeColorFromRGBA-bW95L_I", "(BBBB)Lcom/apple/mediaservices/amskit/webcontainers/IViewColor;", "makeColorFromRGBA", "Lcom/apple/mediaservices/amskit/webcontainers/IActivityIndicatorView;", "makeActivityIndicatorView", "()Lcom/apple/mediaservices/amskit/webcontainers/IActivityIndicatorView;", "Lcom/apple/mediaservices/amskit/webcontainers/IBarButtonItem;", "makeBackBarButtonItem", "()Lcom/apple/mediaservices/amskit/webcontainers/IBarButtonItem;", "Lcom/apple/mediaservices/amskit/webcontainers/WebButtonModel;", EnumC13331b.ACTION_CONTEXT_BUTTON, "Lcom/apple/mediaservices/amskit/webcontainers/WebNavigationBarModel;", "navigationBar", "Lkotlin/Function0;", "", "action", "makeBarButtonItem", "(Lcom/apple/mediaservices/amskit/webcontainers/WebButtonModel;Lcom/apple/mediaservices/amskit/webcontainers/WebNavigationBarModel;Loi/a;)Lcom/apple/mediaservices/amskit/webcontainers/IBarButtonItem;", "Lcom/apple/mediaservices/amskit/webcontainers/ViewRect;", "frame", "title", "Lcom/apple/mediaservices/amskit/webcontainers/IErrorView;", "makeErrorView", "(Lcom/apple/mediaservices/amskit/webcontainers/IViewEvents;Lcom/apple/mediaservices/amskit/webcontainers/ViewRect;Ljava/lang/String;)Lcom/apple/mediaservices/amskit/webcontainers/IErrorView;", "Lcom/apple/mediaservices/amskit/webcontainers/IMessageLoadingView;", "makeMessageLoadingView", "()Lcom/apple/mediaservices/amskit/webcontainers/IMessageLoadingView;", "Lcom/apple/mediaservices/amskit/webcontainers/INavigationBar;", "makeNavigationBar", "()Lcom/apple/mediaservices/amskit/webcontainers/INavigationBar;", "Lcom/apple/mediaservices/amskit/webcontainers/INavigationView;", "makeNavigationView", "(Lcom/apple/mediaservices/amskit/webcontainers/IViewEvents;)Lcom/apple/mediaservices/amskit/webcontainers/INavigationView;", "Lcom/apple/mediaservices/amskit/webcontainers/WebAppearance;", "appearance", "scheme", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "data", "Lcom/apple/mediaservices/amskit/webcontainers/ISandboxedWebHandler;", "handler", "Lcom/apple/mediaservices/amskit/webcontainers/ISandboxedWebView;", "makeSandboxedWebView", "(Lcom/apple/mediaservices/amskit/webcontainers/IViewEvents;Lcom/apple/mediaservices/amskit/webcontainers/WebAppearance;Ljava/lang/String;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;Lcom/apple/mediaservices/amskit/webcontainers/ISandboxedWebHandler;)Lcom/apple/mediaservices/amskit/webcontainers/ISandboxedWebView;", "Lcom/apple/mediaservices/amskit/webcontainers/IWebCameraReaderInfoView;", "makeWebCameraReaderInfoView", "(Lcom/apple/mediaservices/amskit/webcontainers/IViewEvents;)Lcom/apple/mediaservices/amskit/webcontainers/IWebCameraReaderInfoView;", "Lcom/apple/mediaservices/amskit/webcontainers/IWebContainerView;", "makeWebContainerView", "(Lcom/apple/mediaservices/amskit/webcontainers/IViewEvents;)Lcom/apple/mediaservices/amskit/webcontainers/IWebContainerView;", "view", "Lcom/apple/mediaservices/amskit/webcontainers/IWebSnapshotView;", "makeWebSnapshotView", "(Lcom/apple/mediaservices/amskit/webcontainers/IWebView;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public interface IViewFactory {
    IActivityIndicatorView makeActivityIndicatorView();

    IBarButtonItem makeBackBarButtonItem();

    IBarButtonItem makeBarButtonItem(WebButtonModel button, WebNavigationBarModel navigationBar, InterfaceC21222a<Unit> action);

    IViewColor makeColorFromName(IViewColor.ColorName name);

    /* JADX INFO: renamed from: makeColorFromRGBA-bW95L_I, reason: not valid java name */
    IViewColor mo32671makeColorFromRGBAbW95L_I(byte r10, byte g10, byte b10, byte a10);

    IErrorView makeErrorView(IViewEvents events, ViewRect frame, String title);

    IMessageLoadingView makeMessageLoadingView();

    INavigationBar makeNavigationBar();

    INavigationView makeNavigationView(IViewEvents events);

    ISandboxedWebView makeSandboxedWebView(IViewEvents events, WebAppearance appearance, String scheme, AMSAnyMap data, ISandboxedWebHandler handler);

    IView makeView(IViewEvents events);

    IWebCameraReaderInfoView makeWebCameraReaderInfoView(IViewEvents events);

    IWebContainerView makeWebContainerView(IViewEvents events);

    Object makeWebSnapshotView(IWebView iWebView, Continuation<? super IWebSnapshotView> continuation);

    IWebView makeWebView(IViewEvents events, WebClientContext webClientContext, List<String> scripts);
}
