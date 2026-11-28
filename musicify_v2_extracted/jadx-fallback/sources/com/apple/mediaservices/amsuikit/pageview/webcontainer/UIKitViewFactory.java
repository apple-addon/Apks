package com.apple.mediaservices.amsuikit.pageview.webcontainer;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000ì\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0001\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u000e\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0006\u0012\u0012\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\t0\u0006\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J-\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\u00142\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001f\u0010 J/\u0010(\u001a\u00020\u001e2\u0006\u0010\"\u001a\u00020!2\u0006\u0010#\u001a\u00020!2\u0006\u0010$\u001a\u00020!2\u0006\u0010%\u001a\u00020!H\u0016¢\u0006\u0004\b&\u0010'J\u000f\u0010*\u001a\u00020)H\u0016¢\u0006\u0004\b*\u0010+J\u000f\u0010-\u001a\u00020,H\u0016¢\u0006\u0004\b-\u0010.J-\u00106\u001a\u00020,2\u0006\u00100\u001a\u00020/2\u0006\u00102\u001a\u0002012\f\u00105\u001a\b\u0012\u0004\u0012\u00020403H\u0016¢\u0006\u0004\b6\u00107J'\u0010<\u001a\u00020;2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u00109\u001a\u0002082\u0006\u0010:\u001a\u00020\u0017H\u0016¢\u0006\u0004\b<\u0010=J\u000f\u0010?\u001a\u00020>H\u0016¢\u0006\u0004\b?\u0010@J\u000f\u0010B\u001a\u00020AH\u0016¢\u0006\u0004\bB\u0010CJ\u0017\u0010E\u001a\u00020D2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\bE\u0010FJ7\u0010O\u001a\u00020N2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010H\u001a\u00020G2\u0006\u0010I\u001a\u00020\u00172\u0006\u0010K\u001a\u00020J2\u0006\u0010M\u001a\u00020LH\u0016¢\u0006\u0004\bO\u0010PJ\u0017\u0010R\u001a\u00020Q2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\bR\u0010SJ\u0017\u0010U\u001a\u00020T2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\bU\u0010VJ\u0018\u0010Y\u001a\u00020X2\u0006\u0010W\u001a\u00020\u0019H\u0096@¢\u0006\u0004\bY\u0010ZR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010[\u001a\u0004\b\\\u0010]R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010^\u001a\u0004\b_\u0010`R\u001f\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010a\u001a\u0004\bb\u0010cR#\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\t0\u00068\u0006¢\u0006\f\n\u0004\b\n\u0010a\u001a\u0004\bd\u0010cR\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010e\u001a\u0004\bf\u0010g¨\u0006h"}, d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitViewFactory;", "Lcom/apple/mediaservices/amskit/webcontainers/IViewFactory;", "Landroid/content/Context;", "context", "LNj/G;", "scope", "LQj/j0;", "LV0/y;", "tintColorHint", "Ljava/lang/ref/WeakReference;", "activityContextHint", "Lcom/apple/mediaservices/amskit/bag/Bag;", "bag", "<init>", "(Landroid/content/Context;LNj/G;LQj/j0;LQj/j0;Lcom/apple/mediaservices/amskit/bag/Bag;)V", "Lcom/apple/mediaservices/amskit/webcontainers/IViewEvents;", "events", "Lcom/apple/mediaservices/amskit/webcontainers/IView;", "makeView", "(Lcom/apple/mediaservices/amskit/webcontainers/IViewEvents;)Lcom/apple/mediaservices/amskit/webcontainers/IView;", "Lcom/apple/mediaservices/amskit/webcontainers/WebClientContext;", "webClientContext", "", "", "scripts", "Lcom/apple/mediaservices/amskit/webcontainers/IWebView;", "makeWebView", "(Lcom/apple/mediaservices/amskit/webcontainers/IViewEvents;Lcom/apple/mediaservices/amskit/webcontainers/WebClientContext;Ljava/util/List;)Lcom/apple/mediaservices/amskit/webcontainers/IWebView;", "Lcom/apple/mediaservices/amskit/webcontainers/IViewColor$ColorName;", "name", "Lcom/apple/mediaservices/amskit/webcontainers/IViewColor;", "makeColorFromName", "(Lcom/apple/mediaservices/amskit/webcontainers/IViewColor$ColorName;)Lcom/apple/mediaservices/amskit/webcontainers/IViewColor;", "Lai/v;", "r", "g", "b", "a", "makeColorFromRGBA-bW95L_I", "(BBBB)Lcom/apple/mediaservices/amskit/webcontainers/IViewColor;", "makeColorFromRGBA", "Lcom/apple/mediaservices/amskit/webcontainers/IActivityIndicatorView;", "makeActivityIndicatorView", "()Lcom/apple/mediaservices/amskit/webcontainers/IActivityIndicatorView;", "Lcom/apple/mediaservices/amskit/webcontainers/IBarButtonItem;", "makeBackBarButtonItem", "()Lcom/apple/mediaservices/amskit/webcontainers/IBarButtonItem;", "Lcom/apple/mediaservices/amskit/webcontainers/WebButtonModel;", "button", "Lcom/apple/mediaservices/amskit/webcontainers/WebNavigationBarModel;", "navigationBar", "Lkotlin/Function0;", "", "action", "makeBarButtonItem", "(Lcom/apple/mediaservices/amskit/webcontainers/WebButtonModel;Lcom/apple/mediaservices/amskit/webcontainers/WebNavigationBarModel;Loi/a;)Lcom/apple/mediaservices/amskit/webcontainers/IBarButtonItem;", "Lcom/apple/mediaservices/amskit/webcontainers/ViewRect;", "frame", "title", "Lcom/apple/mediaservices/amskit/webcontainers/IErrorView;", "makeErrorView", "(Lcom/apple/mediaservices/amskit/webcontainers/IViewEvents;Lcom/apple/mediaservices/amskit/webcontainers/ViewRect;Ljava/lang/String;)Lcom/apple/mediaservices/amskit/webcontainers/IErrorView;", "Lcom/apple/mediaservices/amskit/webcontainers/IMessageLoadingView;", "makeMessageLoadingView", "()Lcom/apple/mediaservices/amskit/webcontainers/IMessageLoadingView;", "Lcom/apple/mediaservices/amskit/webcontainers/INavigationBar;", "makeNavigationBar", "()Lcom/apple/mediaservices/amskit/webcontainers/INavigationBar;", "Lcom/apple/mediaservices/amskit/webcontainers/INavigationView;", "makeNavigationView", "(Lcom/apple/mediaservices/amskit/webcontainers/IViewEvents;)Lcom/apple/mediaservices/amskit/webcontainers/INavigationView;", "Lcom/apple/mediaservices/amskit/webcontainers/WebAppearance;", "appearance", "scheme", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "data", "Lcom/apple/mediaservices/amskit/webcontainers/ISandboxedWebHandler;", "handler", "Lcom/apple/mediaservices/amskit/webcontainers/ISandboxedWebView;", "makeSandboxedWebView", "(Lcom/apple/mediaservices/amskit/webcontainers/IViewEvents;Lcom/apple/mediaservices/amskit/webcontainers/WebAppearance;Ljava/lang/String;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;Lcom/apple/mediaservices/amskit/webcontainers/ISandboxedWebHandler;)Lcom/apple/mediaservices/amskit/webcontainers/ISandboxedWebView;", "Lcom/apple/mediaservices/amskit/webcontainers/IWebCameraReaderInfoView;", "makeWebCameraReaderInfoView", "(Lcom/apple/mediaservices/amskit/webcontainers/IViewEvents;)Lcom/apple/mediaservices/amskit/webcontainers/IWebCameraReaderInfoView;", "Lcom/apple/mediaservices/amskit/webcontainers/IWebContainerView;", "makeWebContainerView", "(Lcom/apple/mediaservices/amskit/webcontainers/IViewEvents;)Lcom/apple/mediaservices/amskit/webcontainers/IWebContainerView;", "view", "Lcom/apple/mediaservices/amskit/webcontainers/IWebSnapshotView;", "makeWebSnapshotView", "(Lcom/apple/mediaservices/amskit/webcontainers/IWebView;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "LNj/G;", "getScope", "()LNj/G;", "LQj/j0;", "getTintColorHint", "()LQj/j0;", "getActivityContextHint", "Lcom/apple/mediaservices/amskit/bag/Bag;", "getBag", "()Lcom/apple/mediaservices/amskit/bag/Bag;", "AMSUIKit_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UIKitViewFactory implements com.apple.mediaservices.amskit.webcontainers.IViewFactory {
    public static final int $stable = 8;
    private final Qj.j0<java.lang.ref.WeakReference<android.content.Context>> activityContextHint;
    private final com.apple.mediaservices.amskit.bag.Bag bag;
    private final android.content.Context context;
    private final Nj.G scope;
    private final Qj.j0<V0.C2558y> tintColorHint;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0 = null;

        static {
                com.apple.mediaservices.amskit.webcontainers.WebButtonModel$Style[] r0 = com.apple.mediaservices.amskit.webcontainers.WebButtonModel.Style.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.apple.mediaservices.amskit.webcontainers.WebButtonModel$Style r1 = com.apple.mediaservices.amskit.webcontainers.WebButtonModel.Style.Cancel     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                com.apple.mediaservices.amskit.webcontainers.WebButtonModel$Style r1 = com.apple.mediaservices.amskit.webcontainers.WebButtonModel.Style.Dismiss     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                com.apple.mediaservices.amskit.webcontainers.WebButtonModel$Style r1 = com.apple.mediaservices.amskit.webcontainers.WebButtonModel.Style.DismissCompact     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                com.apple.mediaservices.amskit.webcontainers.WebButtonModel$Style r1 = com.apple.mediaservices.amskit.webcontainers.WebButtonModel.Style.Default     // Catch: java.lang.NoSuchFieldError -> L2b
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L2b
                r2 = 4
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L2b
            L2b:
                com.apple.mediaservices.amskit.webcontainers.WebButtonModel$Style r1 = com.apple.mediaservices.amskit.webcontainers.WebButtonModel.Style.Destructive     // Catch: java.lang.NoSuchFieldError -> L34
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L34
                r2 = 5
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L34
            L34:
                com.apple.mediaservices.amskit.webcontainers.WebButtonModel$Style r1 = com.apple.mediaservices.amskit.webcontainers.WebButtonModel.Style.Payment     // Catch: java.lang.NoSuchFieldError -> L3d
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L3d
                r2 = 6
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L3d
            L3d:
                com.apple.mediaservices.amskit.webcontainers.WebButtonModel$Style r1 = com.apple.mediaservices.amskit.webcontainers.WebButtonModel.Style.Help     // Catch: java.lang.NoSuchFieldError -> L46
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L46
                r2 = 7
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L46
            L46:
                com.apple.mediaservices.amskit.webcontainers.WebButtonModel$Style r1 = com.apple.mediaservices.amskit.webcontainers.WebButtonModel.Style.Primary     // Catch: java.lang.NoSuchFieldError -> L50
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L50
                r2 = 8
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L50
            L50:
                com.apple.mediaservices.amskit.webcontainers.WebButtonModel$Style r1 = com.apple.mediaservices.amskit.webcontainers.WebButtonModel.Style.Secondary     // Catch: java.lang.NoSuchFieldError -> L5a
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L5a
                r2 = 9
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L5a
            L5a:
                com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitViewFactory.WhenMappings.$EnumSwitchMapping$0 = r0
                return
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitViewFactory$makeWebSnapshotView$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @p150gi.e(c = "com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitViewFactory", f = "UIKitViewFactory.kt", l = {187}, m = "makeWebSnapshotView")
    public static final class AnonymousClass1 extends p150gi.c {
        int label;
        /* synthetic */ java.lang.Object result;
        final /* synthetic */ com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitViewFactory this$0;

        public AnonymousClass1(com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitViewFactory r1, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitViewFactory.AnonymousClass1> r2) {
                r0 = this;
                r0.this$0 = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                r1.result = r2
                int r2 = r1.label
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 | r0
                r1.label = r2
                com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitViewFactory r2 = r1.this$0
                r0 = 0
                java.lang.Object r1 = r2.makeWebSnapshotView(r0, r1)
                return r1
        }
    }

    public UIKitViewFactory(android.content.Context r2, Nj.G r3, Qj.j0<V0.C2558y> r4, Qj.j0<java.lang.ref.WeakReference<android.content.Context>> r5, com.apple.mediaservices.amskit.bag.Bag r6) {
            r1 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "scope"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "tintColorHint"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.String r0 = "activityContextHint"
            kotlin.jvm.internal.l.g(r5, r0)
            java.lang.String r0 = "bag"
            kotlin.jvm.internal.l.g(r6, r0)
            r1.<init>()
            r1.context = r2
            r1.scope = r3
            r1.tintColorHint = r4
            r1.activityContextHint = r5
            r1.bag = r6
            return
    }

    public final Qj.j0<java.lang.ref.WeakReference<android.content.Context>> getActivityContextHint() {
            r0 = this;
            Qj.j0<java.lang.ref.WeakReference<android.content.Context>> r0 = r0.activityContextHint
            return r0
    }

    public final com.apple.mediaservices.amskit.bag.Bag getBag() {
            r0 = this;
            com.apple.mediaservices.amskit.bag.Bag r0 = r0.bag
            return r0
    }

    public final android.content.Context getContext() {
            r0 = this;
            android.content.Context r0 = r0.context
            return r0
    }

    public final Nj.G getScope() {
            r0 = this;
            Nj.G r0 = r0.scope
            return r0
    }

    public final Qj.j0<V0.C2558y> getTintColorHint() {
            r0 = this;
            Qj.j0<V0.y> r0 = r0.tintColorHint
            return r0
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.IViewFactory
    public com.apple.mediaservices.amskit.webcontainers.IActivityIndicatorView makeActivityIndicatorView() {
            r0 = this;
            com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitActivityIndicatorView r0 = new com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitActivityIndicatorView
            r0.<init>()
            r0.toString()
            return r0
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.IViewFactory
    public com.apple.mediaservices.amskit.webcontainers.IBarButtonItem makeBackBarButtonItem() {
            r1 = this;
            com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitBarButtonItem r1 = new com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitBarButtonItem
            com.apple.mediaservices.amsuikit.utils.SFSymbolDrawables r0 = com.apple.mediaservices.amsuikit.utils.SFSymbolDrawables.INSTANCE
            int r0 = r0.getChevronBackward()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r1.<init>(r0)
            java.lang.String r0 = "Back"
            r1.setAccessibilityLabel(r0)
            r1.toString()
            return r1
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.IViewFactory
    public com.apple.mediaservices.amskit.webcontainers.IBarButtonItem makeBarButtonItem(com.apple.mediaservices.amskit.webcontainers.WebButtonModel r3, com.apple.mediaservices.amskit.webcontainers.WebNavigationBarModel r4, p308oi.a<kotlin.Unit> r5) {
            r2 = this;
            java.lang.String r2 = "button"
            kotlin.jvm.internal.l.g(r3, r2)
            java.lang.String r2 = "navigationBar"
            kotlin.jvm.internal.l.g(r4, r2)
            java.lang.String r2 = "action"
            kotlin.jvm.internal.l.g(r5, r2)
            com.apple.mediaservices.amskit.webcontainers.WebButtonModel$Style r2 = r3.getStyle()
            java.lang.String r4 = r3.getSystemImageName()
            com.apple.mediaservices.amsuikit.utils.SFSymbolDrawables r0 = com.apple.mediaservices.amsuikit.utils.SFSymbolDrawables.INSTANCE
            java.lang.Integer r4 = r0.fromString$AMSUIKit_release(r4)
            if (r4 != 0) goto L3a
            int[] r4 = com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitViewFactory.WhenMappings.$EnumSwitchMapping$0
            int r1 = r2.ordinal()
            r4 = r4[r1]
            switch(r4) {
                case 1: goto L32;
                case 2: goto L32;
                case 3: goto L32;
                case 4: goto L30;
                case 5: goto L30;
                case 6: goto L30;
                case 7: goto L30;
                case 8: goto L30;
                case 9: goto L30;
                default: goto L2a;
            }
        L2a:
            ai.n r2 = new ai.n
            r2.<init>()
            throw r2
        L30:
            r4 = 0
            goto L3a
        L32:
            int r4 = r0.getXmark()
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
        L3a:
            com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitBarButtonItem r0 = new com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitBarButtonItem
            r0.<init>(r4)
            java.lang.String r4 = r3.getTitle()
            r0.setTitle(r4)
            r0.setAction(r5)
            r0.setStyle(r2)
            boolean r2 = r3.isBold()
            r0.setBold(r2)
            boolean r2 = r3.isEnabled()
            r0.setEnabled(r2)
            java.lang.String r2 = r3.getAccessibilityLabel()
            r0.setAccessibilityLabel(r2)
            r0.toString()
            return r0
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.IViewFactory
    public com.apple.mediaservices.amskit.webcontainers.IViewColor makeColorFromName(com.apple.mediaservices.amskit.webcontainers.IViewColor.ColorName r1) {
            r0 = this;
            java.lang.String r0 = "name"
            kotlin.jvm.internal.l.g(r1, r0)
            com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitColor$Name r0 = new com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitColor$Name
            r0.<init>(r1)
            r0.toString()
            return r0
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.IViewFactory
    /* JADX INFO: renamed from: makeColorFromRGBA-bW95L_I */
    public com.apple.mediaservices.amskit.webcontainers.IViewColor mo366makeColorFromRGBAbW95L_I(byte r1, byte r2, byte r3, byte r4) {
            r0 = this;
            com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitColor$Color r0 = new com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitColor$Color
            r1 = r1 & 255(0xff, float:3.57E-43)
            r2 = r2 & 255(0xff, float:3.57E-43)
            r3 = r3 & 255(0xff, float:3.57E-43)
            r4 = r4 & 255(0xff, float:3.57E-43)
            long r1 = F3.m.d(r1, r2, r3, r4)
            r3 = 0
            r0.<init>(r1, r3)
            r0.toString()
            return r0
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.IViewFactory
    public com.apple.mediaservices.amskit.webcontainers.IErrorView makeErrorView(com.apple.mediaservices.amskit.webcontainers.IViewEvents r1, com.apple.mediaservices.amskit.webcontainers.ViewRect r2, java.lang.String r3) {
            r0 = this;
            java.lang.String r0 = "events"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "frame"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "title"
            kotlin.jvm.internal.l.g(r3, r0)
            com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitErrorView r0 = new com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitErrorView
            r0.<init>(r1, r2, r3)
            r0.toString()
            return r0
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.IViewFactory
    public com.apple.mediaservices.amskit.webcontainers.IMessageLoadingView makeMessageLoadingView() {
            r0 = this;
            com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitMessageLoadingView r0 = new com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitMessageLoadingView
            r0.<init>()
            return r0
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.IViewFactory
    public com.apple.mediaservices.amskit.webcontainers.INavigationBar makeNavigationBar() {
            r0 = this;
            com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationBar r0 = new com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationBar
            r0.<init>()
            r0.toString()
            return r0
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.IViewFactory
    public com.apple.mediaservices.amskit.webcontainers.INavigationView makeNavigationView(com.apple.mediaservices.amskit.webcontainers.IViewEvents r1) {
            r0 = this;
            java.lang.String r0 = "events"
            kotlin.jvm.internal.l.g(r1, r0)
            com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationView r0 = new com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationView
            r0.<init>(r1)
            r0.toString()
            return r0
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.IViewFactory
    public com.apple.mediaservices.amskit.webcontainers.ISandboxedWebView makeSandboxedWebView(com.apple.mediaservices.amskit.webcontainers.IViewEvents r7, com.apple.mediaservices.amskit.webcontainers.WebAppearance r8, java.lang.String r9, com.apple.mediaservices.amskit.datastorage.AMSAnyMap r10, com.apple.mediaservices.amskit.webcontainers.ISandboxedWebHandler r11) {
            r6 = this;
            java.lang.String r6 = "events"
            kotlin.jvm.internal.l.g(r7, r6)
            java.lang.String r6 = "appearance"
            kotlin.jvm.internal.l.g(r8, r6)
            java.lang.String r6 = "scheme"
            kotlin.jvm.internal.l.g(r9, r6)
            java.lang.String r6 = "data"
            kotlin.jvm.internal.l.g(r10, r6)
            java.lang.String r6 = "handler"
            kotlin.jvm.internal.l.g(r11, r6)
            com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitSandboxedWebView r0 = new com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitSandboxedWebView
            r1 = r7
            r2 = r8
            r3 = r9
            r4 = r10
            r5 = r11
            r0.<init>(r1, r2, r3, r4, r5)
            r0.toString()
            return r0
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.IViewFactory
    public com.apple.mediaservices.amskit.webcontainers.IView makeView(com.apple.mediaservices.amskit.webcontainers.IViewEvents r7) {
            r6 = this;
            java.lang.String r6 = "events"
            kotlin.jvm.internal.l.g(r7, r6)
            com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView r0 = new com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView
            r4 = 3
            r5 = 0
            r1 = 0
            r2 = 0
            r3 = r7
            r0.<init>(r1, r2, r3, r4, r5)
            r0.toString()
            return r0
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.IViewFactory
    public com.apple.mediaservices.amskit.webcontainers.IWebCameraReaderInfoView makeWebCameraReaderInfoView(com.apple.mediaservices.amskit.webcontainers.IViewEvents r1) {
            r0 = this;
            java.lang.String r0 = "events"
            kotlin.jvm.internal.l.g(r1, r0)
            com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebCameraReaderInfoView r0 = new com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebCameraReaderInfoView
            r0.<init>(r1)
            r0.toString()
            return r0
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.IViewFactory
    public com.apple.mediaservices.amskit.webcontainers.IWebContainerView makeWebContainerView(com.apple.mediaservices.amskit.webcontainers.IViewEvents r1) {
            r0 = this;
            java.lang.String r0 = "events"
            kotlin.jvm.internal.l.g(r1, r0)
            com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebContainerView r0 = new com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebContainerView
            r0.<init>(r1)
            r0.toString()
            return r0
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.IViewFactory
    public java.lang.Object makeWebSnapshotView(com.apple.mediaservices.amskit.webcontainers.IWebView r5, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.webcontainers.IWebSnapshotView> r6) {
            r4 = this;
            boolean r0 = r6 instanceof com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitViewFactory.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r6
            com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitViewFactory$makeWebSnapshotView$1 r0 = (com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitViewFactory.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitViewFactory$makeWebSnapshotView$1 r0 = new com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitViewFactory$makeWebSnapshotView$1
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.result
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            p020ai.r.b(r6)
            goto L43
        L27:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L2f:
            p020ai.r.b(r6)
            boolean r6 = r5 instanceof com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView
            if (r6 == 0) goto L50
            com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebSnapshotView$Companion r6 = com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebSnapshotView.Companion
            com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView r5 = (com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView) r5
            r0.label = r3
            java.lang.Object r6 = r6.findUIKitImageView(r5, r0)
            if (r6 != r1) goto L43
            return r1
        L43:
            com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitImageView r6 = (com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitImageView) r6
            com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebSnapshotView r5 = new com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebSnapshotView
            Nj.G r4 = r4.scope
            r5.<init>(r4, r6)
            r5.toString()
            return r5
        L50:
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
            java.lang.String r5 = "Failed requirement."
            r4.<init>(r5)
            throw r4
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.IViewFactory
    public com.apple.mediaservices.amskit.webcontainers.IWebView makeWebView(com.apple.mediaservices.amskit.webcontainers.IViewEvents r11, com.apple.mediaservices.amskit.webcontainers.WebClientContext r12, java.util.List<java.lang.String> r13) {
            r10 = this;
            java.lang.String r0 = "events"
            kotlin.jvm.internal.l.g(r11, r0)
            java.lang.String r0 = "webClientContext"
            kotlin.jvm.internal.l.g(r12, r0)
            java.lang.String r0 = "scripts"
            kotlin.jvm.internal.l.g(r13, r0)
            com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView$Companion r1 = com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView.Companion
            android.content.Context r2 = r10.context
            Nj.G r3 = r10.scope
            Qj.j0<V0.y> r6 = r10.tintColorHint
            Qj.j0<java.lang.ref.WeakReference<android.content.Context>> r7 = r10.activityContextHint
            com.apple.mediaservices.amskit.bag.Bag r8 = r10.bag
            r9 = r11
            r4 = r12
            r5 = r13
            com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView r10 = r1.invoke(r2, r3, r4, r5, r6, r7, r8, r9)
            java.util.Objects.toString(r10)
            return r10
    }
}
