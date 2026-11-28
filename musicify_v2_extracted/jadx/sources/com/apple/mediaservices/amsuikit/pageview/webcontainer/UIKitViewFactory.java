package com.apple.mediaservices.amsuikit.pageview.webcontainer;

import Qj.j0;
import V0.C2558y;
import android.content.Context;
import com.apple.android.music.mediaapi.models.RadioStation;
import com.apple.android.music.playback.BR;
import com.apple.mediaservices.amskit.bag.Bag;
import com.apple.mediaservices.amskit.datastorage.AMSAnyMap;
import com.apple.mediaservices.amskit.webcontainers.IActivityIndicatorView;
import com.apple.mediaservices.amskit.webcontainers.IBarButtonItem;
import com.apple.mediaservices.amskit.webcontainers.IErrorView;
import com.apple.mediaservices.amskit.webcontainers.IMessageLoadingView;
import com.apple.mediaservices.amskit.webcontainers.INavigationBar;
import com.apple.mediaservices.amskit.webcontainers.INavigationView;
import com.apple.mediaservices.amskit.webcontainers.ISandboxedWebHandler;
import com.apple.mediaservices.amskit.webcontainers.ISandboxedWebView;
import com.apple.mediaservices.amskit.webcontainers.IView;
import com.apple.mediaservices.amskit.webcontainers.IViewColor;
import com.apple.mediaservices.amskit.webcontainers.IViewEvents;
import com.apple.mediaservices.amskit.webcontainers.IViewFactory;
import com.apple.mediaservices.amskit.webcontainers.IWebCameraReaderInfoView;
import com.apple.mediaservices.amskit.webcontainers.IWebContainerView;
import com.apple.mediaservices.amskit.webcontainers.IWebSnapshotView;
import com.apple.mediaservices.amskit.webcontainers.IWebView;
import com.apple.mediaservices.amskit.webcontainers.ViewRect;
import com.apple.mediaservices.amskit.webcontainers.WebAppearance;
import com.apple.mediaservices.amskit.webcontainers.WebButtonModel;
import com.apple.mediaservices.amskit.webcontainers.WebClientContext;
import com.apple.mediaservices.amskit.webcontainers.WebNavigationBarModel;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import com.apple.mediaservices.amsuikit.utils.SFSymbolDrawables;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000ì\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0001\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u000e\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0006\u0012\u0012\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\t0\u0006\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J-\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\u00142\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001f\u0010 J/\u0010(\u001a\u00020\u001e2\u0006\u0010\"\u001a\u00020!2\u0006\u0010#\u001a\u00020!2\u0006\u0010$\u001a\u00020!2\u0006\u0010%\u001a\u00020!H\u0016¢\u0006\u0004\b&\u0010'J\u000f\u0010*\u001a\u00020)H\u0016¢\u0006\u0004\b*\u0010+J\u000f\u0010-\u001a\u00020,H\u0016¢\u0006\u0004\b-\u0010.J-\u00106\u001a\u00020,2\u0006\u00100\u001a\u00020/2\u0006\u00102\u001a\u0002012\f\u00105\u001a\b\u0012\u0004\u0012\u00020403H\u0016¢\u0006\u0004\b6\u00107J'\u0010<\u001a\u00020;2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u00109\u001a\u0002082\u0006\u0010:\u001a\u00020\u0017H\u0016¢\u0006\u0004\b<\u0010=J\u000f\u0010?\u001a\u00020>H\u0016¢\u0006\u0004\b?\u0010@J\u000f\u0010B\u001a\u00020AH\u0016¢\u0006\u0004\bB\u0010CJ\u0017\u0010E\u001a\u00020D2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\bE\u0010FJ7\u0010O\u001a\u00020N2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010H\u001a\u00020G2\u0006\u0010I\u001a\u00020\u00172\u0006\u0010K\u001a\u00020J2\u0006\u0010M\u001a\u00020LH\u0016¢\u0006\u0004\bO\u0010PJ\u0017\u0010R\u001a\u00020Q2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\bR\u0010SJ\u0017\u0010U\u001a\u00020T2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\bU\u0010VJ\u0018\u0010Y\u001a\u00020X2\u0006\u0010W\u001a\u00020\u0019H\u0096@¢\u0006\u0004\bY\u0010ZR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010[\u001a\u0004\b\\\u0010]R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010^\u001a\u0004\b_\u0010`R\u001f\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010a\u001a\u0004\bb\u0010cR#\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\t0\u00068\u0006¢\u0006\f\n\u0004\b\n\u0010a\u001a\u0004\bd\u0010cR\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010e\u001a\u0004\bf\u0010g¨\u0006h"}, d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitViewFactory;", "Lcom/apple/mediaservices/amskit/webcontainers/IViewFactory;", "Landroid/content/Context;", "context", "LNj/G;", "scope", "LQj/j0;", "LV0/y;", "tintColorHint", "Ljava/lang/ref/WeakReference;", "activityContextHint", "Lcom/apple/mediaservices/amskit/bag/Bag;", "bag", "<init>", "(Landroid/content/Context;LNj/G;LQj/j0;LQj/j0;Lcom/apple/mediaservices/amskit/bag/Bag;)V", "Lcom/apple/mediaservices/amskit/webcontainers/IViewEvents;", RadioStation.Relationship.EVENTS, "Lcom/apple/mediaservices/amskit/webcontainers/IView;", "makeView", "(Lcom/apple/mediaservices/amskit/webcontainers/IViewEvents;)Lcom/apple/mediaservices/amskit/webcontainers/IView;", "Lcom/apple/mediaservices/amskit/webcontainers/WebClientContext;", "webClientContext", "", "", "scripts", "Lcom/apple/mediaservices/amskit/webcontainers/IWebView;", "makeWebView", "(Lcom/apple/mediaservices/amskit/webcontainers/IViewEvents;Lcom/apple/mediaservices/amskit/webcontainers/WebClientContext;Ljava/util/List;)Lcom/apple/mediaservices/amskit/webcontainers/IWebView;", "Lcom/apple/mediaservices/amskit/webcontainers/IViewColor$ColorName;", "name", "Lcom/apple/mediaservices/amskit/webcontainers/IViewColor;", "makeColorFromName", "(Lcom/apple/mediaservices/amskit/webcontainers/IViewColor$ColorName;)Lcom/apple/mediaservices/amskit/webcontainers/IViewColor;", "Lai/v;", "r", "g", "b", CarrierLinkQueryParameters.ADAM_ID, "makeColorFromRGBA-bW95L_I", "(BBBB)Lcom/apple/mediaservices/amskit/webcontainers/IViewColor;", "makeColorFromRGBA", "Lcom/apple/mediaservices/amskit/webcontainers/IActivityIndicatorView;", "makeActivityIndicatorView", "()Lcom/apple/mediaservices/amskit/webcontainers/IActivityIndicatorView;", "Lcom/apple/mediaservices/amskit/webcontainers/IBarButtonItem;", "makeBackBarButtonItem", "()Lcom/apple/mediaservices/amskit/webcontainers/IBarButtonItem;", "Lcom/apple/mediaservices/amskit/webcontainers/WebButtonModel;", com.apple.android.music.metrics.b.ACTION_CONTEXT_BUTTON, "Lcom/apple/mediaservices/amskit/webcontainers/WebNavigationBarModel;", "navigationBar", "Lkotlin/Function0;", "", "action", "makeBarButtonItem", "(Lcom/apple/mediaservices/amskit/webcontainers/WebButtonModel;Lcom/apple/mediaservices/amskit/webcontainers/WebNavigationBarModel;Loi/a;)Lcom/apple/mediaservices/amskit/webcontainers/IBarButtonItem;", "Lcom/apple/mediaservices/amskit/webcontainers/ViewRect;", "frame", "title", "Lcom/apple/mediaservices/amskit/webcontainers/IErrorView;", "makeErrorView", "(Lcom/apple/mediaservices/amskit/webcontainers/IViewEvents;Lcom/apple/mediaservices/amskit/webcontainers/ViewRect;Ljava/lang/String;)Lcom/apple/mediaservices/amskit/webcontainers/IErrorView;", "Lcom/apple/mediaservices/amskit/webcontainers/IMessageLoadingView;", "makeMessageLoadingView", "()Lcom/apple/mediaservices/amskit/webcontainers/IMessageLoadingView;", "Lcom/apple/mediaservices/amskit/webcontainers/INavigationBar;", "makeNavigationBar", "()Lcom/apple/mediaservices/amskit/webcontainers/INavigationBar;", "Lcom/apple/mediaservices/amskit/webcontainers/INavigationView;", "makeNavigationView", "(Lcom/apple/mediaservices/amskit/webcontainers/IViewEvents;)Lcom/apple/mediaservices/amskit/webcontainers/INavigationView;", "Lcom/apple/mediaservices/amskit/webcontainers/WebAppearance;", "appearance", "scheme", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "data", "Lcom/apple/mediaservices/amskit/webcontainers/ISandboxedWebHandler;", "handler", "Lcom/apple/mediaservices/amskit/webcontainers/ISandboxedWebView;", "makeSandboxedWebView", "(Lcom/apple/mediaservices/amskit/webcontainers/IViewEvents;Lcom/apple/mediaservices/amskit/webcontainers/WebAppearance;Ljava/lang/String;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;Lcom/apple/mediaservices/amskit/webcontainers/ISandboxedWebHandler;)Lcom/apple/mediaservices/amskit/webcontainers/ISandboxedWebView;", "Lcom/apple/mediaservices/amskit/webcontainers/IWebCameraReaderInfoView;", "makeWebCameraReaderInfoView", "(Lcom/apple/mediaservices/amskit/webcontainers/IViewEvents;)Lcom/apple/mediaservices/amskit/webcontainers/IWebCameraReaderInfoView;", "Lcom/apple/mediaservices/amskit/webcontainers/IWebContainerView;", "makeWebContainerView", "(Lcom/apple/mediaservices/amskit/webcontainers/IViewEvents;)Lcom/apple/mediaservices/amskit/webcontainers/IWebContainerView;", "view", "Lcom/apple/mediaservices/amskit/webcontainers/IWebSnapshotView;", "makeWebSnapshotView", "(Lcom/apple/mediaservices/amskit/webcontainers/IWebView;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "LNj/G;", "getScope", "()LNj/G;", "LQj/j0;", "getTintColorHint", "()LQj/j0;", "getActivityContextHint", "Lcom/apple/mediaservices/amskit/bag/Bag;", "getBag", "()Lcom/apple/mediaservices/amskit/bag/Bag;", "AMSUIKit_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UIKitViewFactory implements IViewFactory {
    public static final int $stable = 8;
    private final j0<WeakReference<Context>> activityContextHint;
    private final Bag bag;
    private final Context context;
    private final Nj.G scope;
    private final j0<C2558y> tintColorHint;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[WebButtonModel.Style.values().length];
            try {
                iArr[WebButtonModel.Style.Cancel.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[WebButtonModel.Style.Dismiss.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[WebButtonModel.Style.DismissCompact.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[WebButtonModel.Style.Default.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[WebButtonModel.Style.Destructive.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[WebButtonModel.Style.Payment.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[WebButtonModel.Style.Help.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[WebButtonModel.Style.Primary.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[WebButtonModel.Style.Secondary.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitViewFactory$makeWebSnapshotView$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @p150gi.e(c = "com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitViewFactory", f = "UIKitViewFactory.kt", l = {BR.imageHeight}, m = "makeWebSnapshotView")
    public static final class AnonymousClass1 extends p150gi.c {
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return UIKitViewFactory.this.makeWebSnapshotView(null, this);
        }
    }

    public UIKitViewFactory(Context context, Nj.G scope, j0<C2558y> tintColorHint, j0<WeakReference<Context>> activityContextHint, Bag bag) {
        kotlin.jvm.internal.l.g(context, "context");
        kotlin.jvm.internal.l.g(scope, "scope");
        kotlin.jvm.internal.l.g(tintColorHint, "tintColorHint");
        kotlin.jvm.internal.l.g(activityContextHint, "activityContextHint");
        kotlin.jvm.internal.l.g(bag, "bag");
        this.context = context;
        this.scope = scope;
        this.tintColorHint = tintColorHint;
        this.activityContextHint = activityContextHint;
        this.bag = bag;
    }

    public final j0<WeakReference<Context>> getActivityContextHint() {
        return this.activityContextHint;
    }

    public final Bag getBag() {
        return this.bag;
    }

    public final Context getContext() {
        return this.context;
    }

    public final Nj.G getScope() {
        return this.scope;
    }

    public final j0<C2558y> getTintColorHint() {
        return this.tintColorHint;
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.IViewFactory
    public IActivityIndicatorView makeActivityIndicatorView() {
        UIKitActivityIndicatorView uIKitActivityIndicatorView = new UIKitActivityIndicatorView();
        uIKitActivityIndicatorView.toString();
        return uIKitActivityIndicatorView;
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.IViewFactory
    public IBarButtonItem makeBackBarButtonItem() {
        UIKitBarButtonItem uIKitBarButtonItem = new UIKitBarButtonItem(Integer.valueOf(SFSymbolDrawables.INSTANCE.getChevronBackward()));
        uIKitBarButtonItem.setAccessibilityLabel("Back");
        uIKitBarButtonItem.toString();
        return uIKitBarButtonItem;
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.IViewFactory
    public IBarButtonItem makeBarButtonItem(WebButtonModel button, WebNavigationBarModel navigationBar, p308oi.a<Unit> action) {
        kotlin.jvm.internal.l.g(button, "button");
        kotlin.jvm.internal.l.g(navigationBar, "navigationBar");
        kotlin.jvm.internal.l.g(action, "action");
        WebButtonModel.Style style = button.getStyle();
        String systemImageName = button.getSystemImageName();
        SFSymbolDrawables sFSymbolDrawables = SFSymbolDrawables.INSTANCE;
        Integer numFromString$AMSUIKit_release = sFSymbolDrawables.fromString$AMSUIKit_release(systemImageName);
        if (numFromString$AMSUIKit_release == null) {
            switch (WhenMappings.$EnumSwitchMapping$0[style.ordinal()]) {
                case 1:
                case 2:
                case 3:
                    numFromString$AMSUIKit_release = Integer.valueOf(sFSymbolDrawables.getXmark());
                    break;
                case 4:
                case 5:
                case 6:
                case 7:
                case 8:
                case 9:
                    numFromString$AMSUIKit_release = null;
                    break;
                default:
                    throw new p020ai.n();
            }
        }
        UIKitBarButtonItem uIKitBarButtonItem = new UIKitBarButtonItem(numFromString$AMSUIKit_release);
        uIKitBarButtonItem.setTitle(button.getTitle());
        uIKitBarButtonItem.setAction(action);
        uIKitBarButtonItem.setStyle(style);
        uIKitBarButtonItem.setBold(button.getIsBold());
        uIKitBarButtonItem.setEnabled(button.getIsEnabled());
        uIKitBarButtonItem.setAccessibilityLabel(button.getAccessibilityLabel());
        uIKitBarButtonItem.toString();
        return uIKitBarButtonItem;
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.IViewFactory
    public IViewColor makeColorFromName(IViewColor.ColorName name) {
        kotlin.jvm.internal.l.g(name, "name");
        UIKitColor.Name name2 = new UIKitColor.Name(name);
        name2.toString();
        return name2;
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.IViewFactory
    /* JADX INFO: renamed from: makeColorFromRGBA-bW95L_I */
    public IViewColor mo366makeColorFromRGBAbW95L_I(byte r10, byte g10, byte b10, byte a10) {
        UIKitColor.Color color = new UIKitColor.Color(F3.m.d(r10 & 255, g10 & 255, b10 & 255, a10 & 255), null);
        color.toString();
        return color;
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.IViewFactory
    public IErrorView makeErrorView(IViewEvents events, ViewRect frame, String title) {
        kotlin.jvm.internal.l.g(events, "events");
        kotlin.jvm.internal.l.g(frame, "frame");
        kotlin.jvm.internal.l.g(title, "title");
        UIKitErrorView uIKitErrorView = new UIKitErrorView(events, frame, title);
        uIKitErrorView.toString();
        return uIKitErrorView;
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.IViewFactory
    public IMessageLoadingView makeMessageLoadingView() {
        return new UIKitMessageLoadingView();
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.IViewFactory
    public INavigationBar makeNavigationBar() {
        UIKitNavigationBar uIKitNavigationBar = new UIKitNavigationBar();
        uIKitNavigationBar.toString();
        return uIKitNavigationBar;
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.IViewFactory
    public INavigationView makeNavigationView(IViewEvents events) {
        kotlin.jvm.internal.l.g(events, "events");
        UIKitNavigationView uIKitNavigationView = new UIKitNavigationView(events);
        uIKitNavigationView.toString();
        return uIKitNavigationView;
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.IViewFactory
    public ISandboxedWebView makeSandboxedWebView(IViewEvents events, WebAppearance appearance, String scheme, AMSAnyMap data, ISandboxedWebHandler handler) {
        kotlin.jvm.internal.l.g(events, "events");
        kotlin.jvm.internal.l.g(appearance, "appearance");
        kotlin.jvm.internal.l.g(scheme, "scheme");
        kotlin.jvm.internal.l.g(data, "data");
        kotlin.jvm.internal.l.g(handler, "handler");
        UIKitSandboxedWebView uIKitSandboxedWebView = new UIKitSandboxedWebView(events, appearance, scheme, data, handler);
        uIKitSandboxedWebView.toString();
        return uIKitSandboxedWebView;
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.IViewFactory
    public IView makeView(IViewEvents events) {
        kotlin.jvm.internal.l.g(events, "events");
        UIKitView uIKitView = new UIKitView(null, null, events, 3, null);
        uIKitView.toString();
        return uIKitView;
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.IViewFactory
    public IWebCameraReaderInfoView makeWebCameraReaderInfoView(IViewEvents events) {
        kotlin.jvm.internal.l.g(events, "events");
        UIKitWebCameraReaderInfoView uIKitWebCameraReaderInfoView = new UIKitWebCameraReaderInfoView(events);
        uIKitWebCameraReaderInfoView.toString();
        return uIKitWebCameraReaderInfoView;
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.IViewFactory
    public IWebContainerView makeWebContainerView(IViewEvents events) {
        kotlin.jvm.internal.l.g(events, "events");
        UIKitWebContainerView uIKitWebContainerView = new UIKitWebContainerView(events);
        uIKitWebContainerView.toString();
        return uIKitWebContainerView;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.apple.mediaservices.amskit.webcontainers.IViewFactory
    public Object makeWebSnapshotView(IWebView iWebView, Continuation<? super IWebSnapshotView> continuation) {
        AnonymousClass1 anonymousClass1;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i10 = anonymousClass1.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i10 - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object objFindUIKitImageView = anonymousClass1.result;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = anonymousClass1.label;
        if (i11 == 0) {
            p020ai.r.b(objFindUIKitImageView);
            if (!(iWebView instanceof UIKitWebView)) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            anonymousClass1.label = 1;
            objFindUIKitImageView = UIKitWebSnapshotView.INSTANCE.findUIKitImageView((UIKitView) iWebView, anonymousClass1);
            if (objFindUIKitImageView == aVar) {
                return aVar;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p020ai.r.b(objFindUIKitImageView);
        }
        UIKitWebSnapshotView uIKitWebSnapshotView = new UIKitWebSnapshotView(this.scope, (UIKitImageView) objFindUIKitImageView);
        uIKitWebSnapshotView.toString();
        return uIKitWebSnapshotView;
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.IViewFactory
    public IWebView makeWebView(IViewEvents events, WebClientContext webClientContext, List<String> scripts) {
        kotlin.jvm.internal.l.g(events, "events");
        kotlin.jvm.internal.l.g(webClientContext, "webClientContext");
        kotlin.jvm.internal.l.g(scripts, "scripts");
        UIKitWebView uIKitWebViewInvoke = UIKitWebView.INSTANCE.invoke(this.context, this.scope, webClientContext, scripts, this.tintColorHint, this.activityContextHint, this.bag, events);
        Objects.toString(uIKitWebViewInvoke);
        return uIKitWebViewInvoke;
    }
}
