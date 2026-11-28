.class public final Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitViewFactory;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/apple/mediaservices/amskit/webcontainers/IViewFactory;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitViewFactory$WhenMappings;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u00ec\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0010\u0008\u0001\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u000e\u0010\u0008\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0006\u0012\u0012\u0010\n\u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u00020\t0\u0006\u0012\u0006\u0010\u000c\u001a\u00020\u000b\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0016\u00a2\u0006\u0004\u0008\u0012\u0010\u0013J-\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\u00142\u000c\u0010\u0018\u001a\u0008\u0012\u0004\u0012\u00020\u00170\u0016H\u0016\u00a2\u0006\u0004\u0008\u001a\u0010\u001bJ\u0017\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u001d\u001a\u00020\u001cH\u0016\u00a2\u0006\u0004\u0008\u001f\u0010 J/\u0010(\u001a\u00020\u001e2\u0006\u0010\"\u001a\u00020!2\u0006\u0010#\u001a\u00020!2\u0006\u0010$\u001a\u00020!2\u0006\u0010%\u001a\u00020!H\u0016\u00a2\u0006\u0004\u0008&\u0010\'J\u000f\u0010*\u001a\u00020)H\u0016\u00a2\u0006\u0004\u0008*\u0010+J\u000f\u0010-\u001a\u00020,H\u0016\u00a2\u0006\u0004\u0008-\u0010.J-\u00106\u001a\u00020,2\u0006\u00100\u001a\u00020/2\u0006\u00102\u001a\u0002012\u000c\u00105\u001a\u0008\u0012\u0004\u0012\u00020403H\u0016\u00a2\u0006\u0004\u00086\u00107J\'\u0010<\u001a\u00020;2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u00109\u001a\u0002082\u0006\u0010:\u001a\u00020\u0017H\u0016\u00a2\u0006\u0004\u0008<\u0010=J\u000f\u0010?\u001a\u00020>H\u0016\u00a2\u0006\u0004\u0008?\u0010@J\u000f\u0010B\u001a\u00020AH\u0016\u00a2\u0006\u0004\u0008B\u0010CJ\u0017\u0010E\u001a\u00020D2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016\u00a2\u0006\u0004\u0008E\u0010FJ7\u0010O\u001a\u00020N2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010H\u001a\u00020G2\u0006\u0010I\u001a\u00020\u00172\u0006\u0010K\u001a\u00020J2\u0006\u0010M\u001a\u00020LH\u0016\u00a2\u0006\u0004\u0008O\u0010PJ\u0017\u0010R\u001a\u00020Q2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016\u00a2\u0006\u0004\u0008R\u0010SJ\u0017\u0010U\u001a\u00020T2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016\u00a2\u0006\u0004\u0008U\u0010VJ\u0018\u0010Y\u001a\u00020X2\u0006\u0010W\u001a\u00020\u0019H\u0096@\u00a2\u0006\u0004\u0008Y\u0010ZR\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0003\u0010[\u001a\u0004\u0008\\\u0010]R\u0017\u0010\u0005\u001a\u00020\u00048\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0005\u0010^\u001a\u0004\u0008_\u0010`R\u001f\u0010\u0008\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00068\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0008\u0010a\u001a\u0004\u0008b\u0010cR#\u0010\n\u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u00020\t0\u00068\u0006\u00a2\u0006\u000c\n\u0004\u0008\n\u0010a\u001a\u0004\u0008d\u0010cR\u0017\u0010\u000c\u001a\u00020\u000b8\u0006\u00a2\u0006\u000c\n\u0004\u0008\u000c\u0010e\u001a\u0004\u0008f\u0010g\u00a8\u0006h"
    }
    d2 = {
        "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitViewFactory;",
        "Lcom/apple/mediaservices/amskit/webcontainers/IViewFactory;",
        "Landroid/content/Context;",
        "context",
        "LNj/G;",
        "scope",
        "LQj/j0;",
        "LV0/y;",
        "tintColorHint",
        "Ljava/lang/ref/WeakReference;",
        "activityContextHint",
        "Lcom/apple/mediaservices/amskit/bag/Bag;",
        "bag",
        "<init>",
        "(Landroid/content/Context;LNj/G;LQj/j0;LQj/j0;Lcom/apple/mediaservices/amskit/bag/Bag;)V",
        "Lcom/apple/mediaservices/amskit/webcontainers/IViewEvents;",
        "events",
        "Lcom/apple/mediaservices/amskit/webcontainers/IView;",
        "makeView",
        "(Lcom/apple/mediaservices/amskit/webcontainers/IViewEvents;)Lcom/apple/mediaservices/amskit/webcontainers/IView;",
        "Lcom/apple/mediaservices/amskit/webcontainers/WebClientContext;",
        "webClientContext",
        "",
        "",
        "scripts",
        "Lcom/apple/mediaservices/amskit/webcontainers/IWebView;",
        "makeWebView",
        "(Lcom/apple/mediaservices/amskit/webcontainers/IViewEvents;Lcom/apple/mediaservices/amskit/webcontainers/WebClientContext;Ljava/util/List;)Lcom/apple/mediaservices/amskit/webcontainers/IWebView;",
        "Lcom/apple/mediaservices/amskit/webcontainers/IViewColor$ColorName;",
        "name",
        "Lcom/apple/mediaservices/amskit/webcontainers/IViewColor;",
        "makeColorFromName",
        "(Lcom/apple/mediaservices/amskit/webcontainers/IViewColor$ColorName;)Lcom/apple/mediaservices/amskit/webcontainers/IViewColor;",
        "Lai/v;",
        "r",
        "g",
        "b",
        "a",
        "makeColorFromRGBA-bW95L_I",
        "(BBBB)Lcom/apple/mediaservices/amskit/webcontainers/IViewColor;",
        "makeColorFromRGBA",
        "Lcom/apple/mediaservices/amskit/webcontainers/IActivityIndicatorView;",
        "makeActivityIndicatorView",
        "()Lcom/apple/mediaservices/amskit/webcontainers/IActivityIndicatorView;",
        "Lcom/apple/mediaservices/amskit/webcontainers/IBarButtonItem;",
        "makeBackBarButtonItem",
        "()Lcom/apple/mediaservices/amskit/webcontainers/IBarButtonItem;",
        "Lcom/apple/mediaservices/amskit/webcontainers/WebButtonModel;",
        "button",
        "Lcom/apple/mediaservices/amskit/webcontainers/WebNavigationBarModel;",
        "navigationBar",
        "Lkotlin/Function0;",
        "",
        "action",
        "makeBarButtonItem",
        "(Lcom/apple/mediaservices/amskit/webcontainers/WebButtonModel;Lcom/apple/mediaservices/amskit/webcontainers/WebNavigationBarModel;Loi/a;)Lcom/apple/mediaservices/amskit/webcontainers/IBarButtonItem;",
        "Lcom/apple/mediaservices/amskit/webcontainers/ViewRect;",
        "frame",
        "title",
        "Lcom/apple/mediaservices/amskit/webcontainers/IErrorView;",
        "makeErrorView",
        "(Lcom/apple/mediaservices/amskit/webcontainers/IViewEvents;Lcom/apple/mediaservices/amskit/webcontainers/ViewRect;Ljava/lang/String;)Lcom/apple/mediaservices/amskit/webcontainers/IErrorView;",
        "Lcom/apple/mediaservices/amskit/webcontainers/IMessageLoadingView;",
        "makeMessageLoadingView",
        "()Lcom/apple/mediaservices/amskit/webcontainers/IMessageLoadingView;",
        "Lcom/apple/mediaservices/amskit/webcontainers/INavigationBar;",
        "makeNavigationBar",
        "()Lcom/apple/mediaservices/amskit/webcontainers/INavigationBar;",
        "Lcom/apple/mediaservices/amskit/webcontainers/INavigationView;",
        "makeNavigationView",
        "(Lcom/apple/mediaservices/amskit/webcontainers/IViewEvents;)Lcom/apple/mediaservices/amskit/webcontainers/INavigationView;",
        "Lcom/apple/mediaservices/amskit/webcontainers/WebAppearance;",
        "appearance",
        "scheme",
        "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;",
        "data",
        "Lcom/apple/mediaservices/amskit/webcontainers/ISandboxedWebHandler;",
        "handler",
        "Lcom/apple/mediaservices/amskit/webcontainers/ISandboxedWebView;",
        "makeSandboxedWebView",
        "(Lcom/apple/mediaservices/amskit/webcontainers/IViewEvents;Lcom/apple/mediaservices/amskit/webcontainers/WebAppearance;Ljava/lang/String;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;Lcom/apple/mediaservices/amskit/webcontainers/ISandboxedWebHandler;)Lcom/apple/mediaservices/amskit/webcontainers/ISandboxedWebView;",
        "Lcom/apple/mediaservices/amskit/webcontainers/IWebCameraReaderInfoView;",
        "makeWebCameraReaderInfoView",
        "(Lcom/apple/mediaservices/amskit/webcontainers/IViewEvents;)Lcom/apple/mediaservices/amskit/webcontainers/IWebCameraReaderInfoView;",
        "Lcom/apple/mediaservices/amskit/webcontainers/IWebContainerView;",
        "makeWebContainerView",
        "(Lcom/apple/mediaservices/amskit/webcontainers/IViewEvents;)Lcom/apple/mediaservices/amskit/webcontainers/IWebContainerView;",
        "view",
        "Lcom/apple/mediaservices/amskit/webcontainers/IWebSnapshotView;",
        "makeWebSnapshotView",
        "(Lcom/apple/mediaservices/amskit/webcontainers/IWebView;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "Landroid/content/Context;",
        "getContext",
        "()Landroid/content/Context;",
        "LNj/G;",
        "getScope",
        "()LNj/G;",
        "LQj/j0;",
        "getTintColorHint",
        "()LQj/j0;",
        "getActivityContextHint",
        "Lcom/apple/mediaservices/amskit/bag/Bag;",
        "getBag",
        "()Lcom/apple/mediaservices/amskit/bag/Bag;",
        "AMSUIKit_release"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final $stable:I = 0x8


# instance fields
.field private final activityContextHint:LQj/j0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/j0<",
            "Ljava/lang/ref/WeakReference<",
            "Landroid/content/Context;",
            ">;>;"
        }
    .end annotation
.end field

.field private final bag:Lcom/apple/mediaservices/amskit/bag/Bag;

.field private final context:Landroid/content/Context;

.field private final scope:LNj/G;

.field private final tintColorHint:LQj/j0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/j0<",
            "LV0/y;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroid/content/Context;LNj/G;LQj/j0;LQj/j0;Lcom/apple/mediaservices/amskit/bag/Bag;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "LNj/G;",
            "LQj/j0<",
            "LV0/y;",
            ">;",
            "LQj/j0<",
            "Ljava/lang/ref/WeakReference<",
            "Landroid/content/Context;",
            ">;>;",
            "Lcom/apple/mediaservices/amskit/bag/Bag;",
            ")V"
        }
    .end annotation

    .line 1
    const-string v0, "context"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "scope"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "tintColorHint"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string v0, "activityContextHint"

    .line 17
    .line 18
    invoke-static {p4, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    const-string v0, "bag"

    .line 22
    .line 23
    invoke-static {p5, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 27
    .line 28
    .line 29
    iput-object p1, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitViewFactory;->context:Landroid/content/Context;

    .line 30
    .line 31
    iput-object p2, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitViewFactory;->scope:LNj/G;

    .line 32
    .line 33
    iput-object p3, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitViewFactory;->tintColorHint:LQj/j0;

    .line 34
    .line 35
    iput-object p4, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitViewFactory;->activityContextHint:LQj/j0;

    .line 36
    .line 37
    iput-object p5, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitViewFactory;->bag:Lcom/apple/mediaservices/amskit/bag/Bag;

    .line 38
    .line 39
    return-void
.end method


# virtual methods
.method public final getActivityContextHint()LQj/j0;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LQj/j0<",
            "Ljava/lang/ref/WeakReference<",
            "Landroid/content/Context;",
            ">;>;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitViewFactory;->activityContextHint:LQj/j0;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getBag()Lcom/apple/mediaservices/amskit/bag/Bag;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitViewFactory;->bag:Lcom/apple/mediaservices/amskit/bag/Bag;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getContext()Landroid/content/Context;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitViewFactory;->context:Landroid/content/Context;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getScope()LNj/G;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitViewFactory;->scope:LNj/G;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getTintColorHint()LQj/j0;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LQj/j0<",
            "LV0/y;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitViewFactory;->tintColorHint:LQj/j0;

    .line 2
    .line 3
    return-object p0
.end method

.method public makeActivityIndicatorView()Lcom/apple/mediaservices/amskit/webcontainers/IActivityIndicatorView;
    .locals 0

    .line 1
    new-instance p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitActivityIndicatorView;

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitActivityIndicatorView;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;->toString()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    return-object p0
.end method

.method public makeBackBarButtonItem()Lcom/apple/mediaservices/amskit/webcontainers/IBarButtonItem;
    .locals 1

    .line 1
    new-instance p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitBarButtonItem;

    .line 2
    .line 3
    sget-object v0, Lcom/apple/mediaservices/amsuikit/utils/SFSymbolDrawables;->INSTANCE:Lcom/apple/mediaservices/amsuikit/utils/SFSymbolDrawables;

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/apple/mediaservices/amsuikit/utils/SFSymbolDrawables;->getChevronBackward()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-direct {p0, v0}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitBarButtonItem;-><init>(Ljava/lang/Integer;)V

    .line 14
    .line 15
    .line 16
    const-string v0, "Back"

    .line 17
    .line 18
    invoke-virtual {p0, v0}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitBarButtonItem;->setAccessibilityLabel(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {p0}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitBarButtonItem;->toString()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    return-object p0
.end method

.method public makeBarButtonItem(Lcom/apple/mediaservices/amskit/webcontainers/WebButtonModel;Lcom/apple/mediaservices/amskit/webcontainers/WebNavigationBarModel;Loi/a;)Lcom/apple/mediaservices/amskit/webcontainers/IBarButtonItem;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amskit/webcontainers/WebButtonModel;",
            "Lcom/apple/mediaservices/amskit/webcontainers/WebNavigationBarModel;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;)",
            "Lcom/apple/mediaservices/amskit/webcontainers/IBarButtonItem;"
        }
    .end annotation

    .line 1
    const-string p0, "button"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p0, "navigationBar"

    .line 7
    .line 8
    invoke-static {p2, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string p0, "action"

    .line 12
    .line 13
    invoke-static {p3, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/webcontainers/WebButtonModel;->getStyle()Lcom/apple/mediaservices/amskit/webcontainers/WebButtonModel$Style;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/webcontainers/WebButtonModel;->getSystemImageName()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object p2

    .line 24
    sget-object v0, Lcom/apple/mediaservices/amsuikit/utils/SFSymbolDrawables;->INSTANCE:Lcom/apple/mediaservices/amsuikit/utils/SFSymbolDrawables;

    .line 25
    .line 26
    invoke-virtual {v0, p2}, Lcom/apple/mediaservices/amsuikit/utils/SFSymbolDrawables;->fromString$AMSUIKit_release(Ljava/lang/String;)Ljava/lang/Integer;

    .line 27
    .line 28
    .line 29
    move-result-object p2

    .line 30
    if-nez p2, :cond_0

    .line 31
    .line 32
    sget-object p2, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitViewFactory$WhenMappings;->$EnumSwitchMapping$0:[I

    .line 33
    .line 34
    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    .line 35
    .line 36
    .line 37
    move-result v1

    .line 38
    aget p2, p2, v1

    .line 39
    .line 40
    packed-switch p2, :pswitch_data_0

    .line 41
    .line 42
    .line 43
    new-instance p0, Lai/n;

    .line 44
    .line 45
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 46
    .line 47
    .line 48
    throw p0

    .line 49
    :pswitch_0
    const/4 p2, 0x0

    .line 50
    goto :goto_0

    .line 51
    :pswitch_1
    invoke-virtual {v0}, Lcom/apple/mediaservices/amsuikit/utils/SFSymbolDrawables;->getXmark()I

    .line 52
    .line 53
    .line 54
    move-result p2

    .line 55
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 56
    .line 57
    .line 58
    move-result-object p2

    .line 59
    :cond_0
    :goto_0
    new-instance v0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitBarButtonItem;

    .line 60
    .line 61
    invoke-direct {v0, p2}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitBarButtonItem;-><init>(Ljava/lang/Integer;)V

    .line 62
    .line 63
    .line 64
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/webcontainers/WebButtonModel;->getTitle()Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object p2

    .line 68
    invoke-virtual {v0, p2}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitBarButtonItem;->setTitle(Ljava/lang/String;)V

    .line 69
    .line 70
    .line 71
    invoke-virtual {v0, p3}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitBarButtonItem;->setAction(Loi/a;)V

    .line 72
    .line 73
    .line 74
    invoke-virtual {v0, p0}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitBarButtonItem;->setStyle(Lcom/apple/mediaservices/amskit/webcontainers/WebButtonModel$Style;)V

    .line 75
    .line 76
    .line 77
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/webcontainers/WebButtonModel;->isBold()Z

    .line 78
    .line 79
    .line 80
    move-result p0

    .line 81
    invoke-virtual {v0, p0}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitBarButtonItem;->setBold(Z)V

    .line 82
    .line 83
    .line 84
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/webcontainers/WebButtonModel;->isEnabled()Z

    .line 85
    .line 86
    .line 87
    move-result p0

    .line 88
    invoke-virtual {v0, p0}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitBarButtonItem;->setEnabled(Z)V

    .line 89
    .line 90
    .line 91
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/webcontainers/WebButtonModel;->getAccessibilityLabel()Ljava/lang/String;

    .line 92
    .line 93
    .line 94
    move-result-object p0

    .line 95
    invoke-virtual {v0, p0}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitBarButtonItem;->setAccessibilityLabel(Ljava/lang/String;)V

    .line 96
    .line 97
    .line 98
    invoke-virtual {v0}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitBarButtonItem;->toString()Ljava/lang/String;

    .line 99
    .line 100
    .line 101
    return-object v0

    .line 102
    nop

    .line 103
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
    .end packed-switch
.end method

.method public makeColorFromName(Lcom/apple/mediaservices/amskit/webcontainers/IViewColor$ColorName;)Lcom/apple/mediaservices/amskit/webcontainers/IViewColor;
    .locals 0

    .line 1
    const-string p0, "name"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitColor$Name;

    .line 7
    .line 8
    invoke-direct {p0, p1}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitColor$Name;-><init>(Lcom/apple/mediaservices/amskit/webcontainers/IViewColor$ColorName;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitColor$Name;->toString()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    return-object p0
.end method

.method public makeColorFromRGBA-bW95L_I(BBBB)Lcom/apple/mediaservices/amskit/webcontainers/IViewColor;
    .locals 0

    .line 1
    new-instance p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitColor$Color;

    .line 2
    .line 3
    and-int/lit16 p1, p1, 0xff

    .line 4
    .line 5
    and-int/lit16 p2, p2, 0xff

    .line 6
    .line 7
    and-int/lit16 p3, p3, 0xff

    .line 8
    .line 9
    and-int/lit16 p4, p4, 0xff

    .line 10
    .line 11
    invoke-static {p1, p2, p3, p4}, LF3/m;->d(IIII)J

    .line 12
    .line 13
    .line 14
    move-result-wide p1

    .line 15
    const/4 p3, 0x0

    .line 16
    invoke-direct {p0, p1, p2, p3}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitColor$Color;-><init>(JLkotlin/jvm/internal/g;)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {p0}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitColor$Color;->toString()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    return-object p0
.end method

.method public makeErrorView(Lcom/apple/mediaservices/amskit/webcontainers/IViewEvents;Lcom/apple/mediaservices/amskit/webcontainers/ViewRect;Ljava/lang/String;)Lcom/apple/mediaservices/amskit/webcontainers/IErrorView;
    .locals 0

    .line 1
    const-string p0, "events"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p0, "frame"

    .line 7
    .line 8
    invoke-static {p2, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string p0, "title"

    .line 12
    .line 13
    invoke-static {p3, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    new-instance p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitErrorView;

    .line 17
    .line 18
    invoke-direct {p0, p1, p2, p3}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitErrorView;-><init>(Lcom/apple/mediaservices/amskit/webcontainers/IViewEvents;Lcom/apple/mediaservices/amskit/webcontainers/ViewRect;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {p0}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;->toString()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    return-object p0
.end method

.method public makeMessageLoadingView()Lcom/apple/mediaservices/amskit/webcontainers/IMessageLoadingView;
    .locals 0

    .line 1
    new-instance p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitMessageLoadingView;

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitMessageLoadingView;-><init>()V

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public makeNavigationBar()Lcom/apple/mediaservices/amskit/webcontainers/INavigationBar;
    .locals 0

    .line 1
    new-instance p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBar;

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBar;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;->toString()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    return-object p0
.end method

.method public makeNavigationView(Lcom/apple/mediaservices/amskit/webcontainers/IViewEvents;)Lcom/apple/mediaservices/amskit/webcontainers/INavigationView;
    .locals 0

    .line 1
    const-string p0, "events"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationView;

    .line 7
    .line 8
    invoke-direct {p0, p1}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationView;-><init>(Lcom/apple/mediaservices/amskit/webcontainers/IViewEvents;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;->toString()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    return-object p0
.end method

.method public makeSandboxedWebView(Lcom/apple/mediaservices/amskit/webcontainers/IViewEvents;Lcom/apple/mediaservices/amskit/webcontainers/WebAppearance;Ljava/lang/String;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;Lcom/apple/mediaservices/amskit/webcontainers/ISandboxedWebHandler;)Lcom/apple/mediaservices/amskit/webcontainers/ISandboxedWebView;
    .locals 6

    .line 1
    const-string p0, "events"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p0, "appearance"

    .line 7
    .line 8
    invoke-static {p2, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string p0, "scheme"

    .line 12
    .line 13
    invoke-static {p3, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string p0, "data"

    .line 17
    .line 18
    invoke-static {p4, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    const-string p0, "handler"

    .line 22
    .line 23
    invoke-static {p5, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    new-instance v0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitSandboxedWebView;

    .line 27
    .line 28
    move-object v1, p1

    .line 29
    move-object v2, p2

    .line 30
    move-object v3, p3

    .line 31
    move-object v4, p4

    .line 32
    move-object v5, p5

    .line 33
    invoke-direct/range {v0 .. v5}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitSandboxedWebView;-><init>(Lcom/apple/mediaservices/amskit/webcontainers/IViewEvents;Lcom/apple/mediaservices/amskit/webcontainers/WebAppearance;Ljava/lang/String;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;Lcom/apple/mediaservices/amskit/webcontainers/ISandboxedWebHandler;)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {v0}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;->toString()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    return-object v0
.end method

.method public makeView(Lcom/apple/mediaservices/amskit/webcontainers/IViewEvents;)Lcom/apple/mediaservices/amskit/webcontainers/IView;
    .locals 6

    .line 1
    const-string p0, "events"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;

    .line 7
    .line 8
    const/4 v4, 0x3

    .line 9
    const/4 v5, 0x0

    .line 10
    const/4 v1, 0x0

    .line 11
    const/4 v2, 0x0

    .line 12
    move-object v3, p1

    .line 13
    invoke-direct/range {v0 .. v5}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;-><init>(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitColor;Lcom/apple/mediaservices/amskit/webcontainers/ViewRect;Lcom/apple/mediaservices/amskit/webcontainers/IViewEvents;ILkotlin/jvm/internal/g;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {v0}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;->toString()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    return-object v0
.end method

.method public makeWebCameraReaderInfoView(Lcom/apple/mediaservices/amskit/webcontainers/IViewEvents;)Lcom/apple/mediaservices/amskit/webcontainers/IWebCameraReaderInfoView;
    .locals 0

    .line 1
    const-string p0, "events"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitWebCameraReaderInfoView;

    .line 7
    .line 8
    invoke-direct {p0, p1}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitWebCameraReaderInfoView;-><init>(Lcom/apple/mediaservices/amskit/webcontainers/IViewEvents;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;->toString()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    return-object p0
.end method

.method public makeWebContainerView(Lcom/apple/mediaservices/amskit/webcontainers/IViewEvents;)Lcom/apple/mediaservices/amskit/webcontainers/IWebContainerView;
    .locals 0

    .line 1
    const-string p0, "events"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitWebContainerView;

    .line 7
    .line 8
    invoke-direct {p0, p1}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitWebContainerView;-><init>(Lcom/apple/mediaservices/amskit/webcontainers/IViewEvents;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;->toString()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    return-object p0
.end method

.method public makeWebSnapshotView(Lcom/apple/mediaservices/amskit/webcontainers/IWebView;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amskit/webcontainers/IWebView;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/mediaservices/amskit/webcontainers/IWebSnapshotView;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p2, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitViewFactory$makeWebSnapshotView$1;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitViewFactory$makeWebSnapshotView$1;

    .line 7
    .line 8
    iget v1, v0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitViewFactory$makeWebSnapshotView$1;->label:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitViewFactory$makeWebSnapshotView$1;->label:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitViewFactory$makeWebSnapshotView$1;

    .line 21
    .line 22
    invoke-direct {v0, p0, p2}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitViewFactory$makeWebSnapshotView$1;-><init>(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitViewFactory;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p2, v0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitViewFactory$makeWebSnapshotView$1;->result:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitViewFactory$makeWebSnapshotView$1;->label:I

    .line 30
    .line 31
    const/4 v3, 0x1

    .line 32
    if-eqz v2, :cond_2

    .line 33
    .line 34
    if-ne v2, v3, :cond_1

    .line 35
    .line 36
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 37
    .line 38
    .line 39
    goto :goto_1

    .line 40
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 41
    .line 42
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 43
    .line 44
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    throw p0

    .line 48
    :cond_2
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 49
    .line 50
    .line 51
    instance-of p2, p1, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitWebView;

    .line 52
    .line 53
    if-eqz p2, :cond_4

    .line 54
    .line 55
    sget-object p2, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitWebSnapshotView;->Companion:Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitWebSnapshotView$Companion;

    .line 56
    .line 57
    check-cast p1, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;

    .line 58
    .line 59
    iput v3, v0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitViewFactory$makeWebSnapshotView$1;->label:I

    .line 60
    .line 61
    invoke-virtual {p2, p1, v0}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitWebSnapshotView$Companion;->findUIKitImageView(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 62
    .line 63
    .line 64
    move-result-object p2

    .line 65
    if-ne p2, v1, :cond_3

    .line 66
    .line 67
    return-object v1

    .line 68
    :cond_3
    :goto_1
    check-cast p2, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitImageView;

    .line 69
    .line 70
    new-instance p1, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitWebSnapshotView;

    .line 71
    .line 72
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitViewFactory;->scope:LNj/G;

    .line 73
    .line 74
    invoke-direct {p1, p0, p2}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitWebSnapshotView;-><init>(LNj/G;Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitImageView;)V

    .line 75
    .line 76
    .line 77
    invoke-virtual {p1}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;->toString()Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    return-object p1

    .line 81
    :cond_4
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 82
    .line 83
    const-string p1, "Failed requirement."

    .line 84
    .line 85
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 86
    .line 87
    .line 88
    throw p0
.end method

.method public makeWebView(Lcom/apple/mediaservices/amskit/webcontainers/IViewEvents;Lcom/apple/mediaservices/amskit/webcontainers/WebClientContext;Ljava/util/List;)Lcom/apple/mediaservices/amskit/webcontainers/IWebView;
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amskit/webcontainers/IViewEvents;",
            "Lcom/apple/mediaservices/amskit/webcontainers/WebClientContext;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)",
            "Lcom/apple/mediaservices/amskit/webcontainers/IWebView;"
        }
    .end annotation

    .line 1
    const-string v0, "events"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "webClientContext"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "scripts"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    sget-object v1, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitWebView;->Companion:Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitWebView$Companion;

    .line 17
    .line 18
    iget-object v2, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitViewFactory;->context:Landroid/content/Context;

    .line 19
    .line 20
    iget-object v3, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitViewFactory;->scope:LNj/G;

    .line 21
    .line 22
    iget-object v6, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitViewFactory;->tintColorHint:LQj/j0;

    .line 23
    .line 24
    iget-object v7, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitViewFactory;->activityContextHint:LQj/j0;

    .line 25
    .line 26
    iget-object v8, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitViewFactory;->bag:Lcom/apple/mediaservices/amskit/bag/Bag;

    .line 27
    .line 28
    move-object v9, p1

    .line 29
    move-object v4, p2

    .line 30
    move-object v5, p3

    .line 31
    invoke-virtual/range {v1 .. v9}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitWebView$Companion;->invoke(Landroid/content/Context;LNj/G;Lcom/apple/mediaservices/amskit/webcontainers/WebClientContext;Ljava/util/List;LQj/j0;LQj/j0;Lcom/apple/mediaservices/amskit/bag/Bag;Lcom/apple/mediaservices/amskit/webcontainers/IViewEvents;)Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitWebView;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    invoke-static {p0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    return-object p0
.end method
