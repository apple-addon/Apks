.class final Lcom/apple/mediaservices/amskit/webcontainers/NavigationViewAdaptor;
.super Lcom/apple/mediaservices/amskit/bindings/AndroidNavigationView;
.source "MusicApp"

# interfaces
.implements Lcom/apple/mediaservices/amskit/bindings/IViewBase;


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000e\n\u0002\u0008\u0003\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0005\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0008\n\u0008\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u000f\u0010\n\u001a\u00020\tH\u0016\u00a2\u0006\u0004\u0008\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000c\u001a\u00020\tH\u0016\u00a2\u0006\u0004\u0008\u000e\u0010\u000fJ\u001f\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0016\u00a2\u0006\u0004\u0008\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0016\u00a2\u0006\u0004\u0008\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\u0016H\u0016\u00a2\u0006\u0004\u0008\u001a\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u001cH\u0016\u00a2\u0006\u0004\u0008\u001d\u0010\u001eJ\u000f\u0010 \u001a\u00020\u001fH\u0016\u00a2\u0006\u0004\u0008 \u0010!J\u0017\u0010#\u001a\u00020\r2\u0006\u0010\"\u001a\u00020\u001fH\u0016\u00a2\u0006\u0004\u0008#\u0010$J\u0017\u0010&\u001a\u00020\r2\u0006\u0010%\u001a\u00020\u001fH\u0016\u00a2\u0006\u0004\u0008&\u0010$J\u000f\u0010\'\u001a\u00020\u001fH\u0016\u00a2\u0006\u0004\u0008\'\u0010!J\u0017\u0010*\u001a\u00020\r2\u0006\u0010)\u001a\u00020(H\u0016\u00a2\u0006\u0004\u0008*\u0010+J\u000f\u0010,\u001a\u00020\rH\u0016\u00a2\u0006\u0004\u0008,\u0010-J\u000f\u0010/\u001a\u00020.H\u0016\u00a2\u0006\u0004\u0008/\u00100J\u0017\u00103\u001a\u00020\t2\u0006\u00102\u001a\u000201H\u0016\u00a2\u0006\u0004\u00083\u00104J\u000f\u00105\u001a\u00020\tH\u0016\u00a2\u0006\u0004\u00085\u0010\u000bJ\u000f\u00107\u001a\u000206H\u0016\u00a2\u0006\u0004\u00087\u00108J\u001f\u0010<\u001a\u00020;2\u0006\u00109\u001a\u00020(2\u0006\u0010:\u001a\u000201H\u0016\u00a2\u0006\u0004\u0008<\u0010=J\u0017\u0010>\u001a\u00020;2\u0006\u0010:\u001a\u000201H\u0016\u00a2\u0006\u0004\u0008>\u0010?J\u0017\u0010@\u001a\u00020\r2\u0006\u0010)\u001a\u00020(H\u0016\u00a2\u0006\u0004\u0008@\u0010+J\u001f\u0010B\u001a\u00020\r2\u0006\u00109\u001a\u00020(2\u0006\u0010A\u001a\u00020\u001fH\u0016\u00a2\u0006\u0004\u0008B\u0010CJ\u0019\u0010F\u001a\u00020\r2\u0008\u0010E\u001a\u0004\u0018\u00010DH\u0016\u00a2\u0006\u0004\u0008F\u0010GR\u001a\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0004\u0010H\u001a\u0004\u0008I\u0010JR\u0017\u0010\u0006\u001a\u00020\u00058\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0006\u0010K\u001a\u0004\u0008L\u0010M\u00a8\u0006N"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/webcontainers/NavigationViewAdaptor;",
        "Lcom/apple/mediaservices/amskit/bindings/AndroidNavigationView;",
        "Lcom/apple/mediaservices/amskit/bindings/IViewBase;",
        "Lcom/apple/mediaservices/amskit/webcontainers/INavigationView;",
        "view",
        "LNj/G;",
        "scope",
        "<init>",
        "(Lcom/apple/mediaservices/amskit/webcontainers/INavigationView;LNj/G;)V",
        "",
        "getAccessibilityIdentifier",
        "()Ljava/lang/String;",
        "identifier",
        "",
        "setAccessibilityIdentifier",
        "(Ljava/lang/String;)V",
        "",
        "alpha",
        "Lcom/apple/mediaservices/amskit/bindings/Chrono$Milliseconds;",
        "animationDuration",
        "setAlpha",
        "(DLcom/apple/mediaservices/amskit/bindings/Chrono$Milliseconds;)V",
        "Lcom/apple/mediaservices/amskit/bindings/IViewColor;",
        "getBackgroundColor",
        "()Lcom/apple/mediaservices/amskit/bindings/IViewColor;",
        "color",
        "setBackgroundColor",
        "(Lcom/apple/mediaservices/amskit/bindings/IViewColor;)V",
        "Lcom/apple/mediaservices/amskit/bindings/ViewRect;",
        "getFrame",
        "()Lcom/apple/mediaservices/amskit/bindings/ViewRect;",
        "",
        "getEdgesPropagatingSafeAreaInsetsToSubviews",
        "()B",
        "edges",
        "setEdgesPropagatingSafeAreaInsetsToSubviews",
        "(B)V",
        "style",
        "setUserInterfaceStyle",
        "getUserInterfaceStyle",
        "Lcom/apple/mediaservices/amskit/bindings/IView;",
        "subview",
        "addSubview",
        "(Lcom/apple/mediaservices/amskit/bindings/IView;)V",
        "removeFromSuperview",
        "()V",
        "Lcom/apple/mediaservices/amskit/bindings/AndroidViewUtils$Wrapper;",
        "getJVMView",
        "()Lcom/apple/mediaservices/amskit/bindings/AndroidViewUtils$Wrapper;",
        "",
        "fromRoot",
        "getViewHierarchyString",
        "(Z)Ljava/lang/String;",
        "debugDescription",
        "Lcom/apple/mediaservices/amskit/bindings/IWindow;",
        "getWindow",
        "()Lcom/apple/mediaservices/amskit/bindings/IWindow;",
        "v",
        "animated",
        "Lcom/apple/mediaservices/amskit/bindings/UnitGuaranteedTask;",
        "present",
        "(Lcom/apple/mediaservices/amskit/bindings/IView;Z)Lcom/apple/mediaservices/amskit/bindings/UnitGuaranteedTask;",
        "dismiss",
        "(Z)Lcom/apple/mediaservices/amskit/bindings/UnitGuaranteedTask;",
        "bringSubviewToFront",
        "animation",
        "swapTo",
        "(Lcom/apple/mediaservices/amskit/bindings/IView;B)V",
        "Lcom/apple/mediaservices/amskit/bindings/INavigationBar;",
        "bar",
        "setNavigationBar",
        "(Lcom/apple/mediaservices/amskit/bindings/INavigationBar;)V",
        "Lcom/apple/mediaservices/amskit/webcontainers/INavigationView;",
        "getView",
        "()Lcom/apple/mediaservices/amskit/webcontainers/INavigationView;",
        "LNj/G;",
        "getScope",
        "()LNj/G;",
        "AMSKit_fullRelease"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field private final scope:LNj/G;

.field private final view:Lcom/apple/mediaservices/amskit/webcontainers/INavigationView;


# direct methods
.method public constructor <init>(Lcom/apple/mediaservices/amskit/webcontainers/INavigationView;LNj/G;)V
    .locals 1

    .line 1
    const-string v0, "view"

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
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/bindings/AndroidNavigationView;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object p1, p0, Lcom/apple/mediaservices/amskit/webcontainers/NavigationViewAdaptor;->view:Lcom/apple/mediaservices/amskit/webcontainers/INavigationView;

    .line 15
    .line 16
    iput-object p2, p0, Lcom/apple/mediaservices/amskit/webcontainers/NavigationViewAdaptor;->scope:LNj/G;

    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public addSubview(Lcom/apple/mediaservices/amskit/bindings/IView;)V
    .locals 1

    .line 1
    const-string v0, "subview"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-interface {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/IViewBase;->addSubviewImpl(Lcom/apple/mediaservices/amskit/bindings/IView;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public bringSubviewToFront(Lcom/apple/mediaservices/amskit/bindings/IView;)V
    .locals 1

    .line 1
    const-string v0, "subview"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-interface {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/IViewBase;->bringSubviewToFrontImpl(Lcom/apple/mediaservices/amskit/bindings/IView;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public debugDescription()Ljava/lang/String;
    .locals 0

    .line 1
    invoke-interface {p0}, Lcom/apple/mediaservices/amskit/bindings/IViewBase;->debugDescriptionImpl()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public dismiss(Z)Lcom/apple/mediaservices/amskit/bindings/UnitGuaranteedTask;
    .locals 0

    .line 1
    invoke-interface {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/IViewBase;->dismissImpl(Z)Lcom/apple/mediaservices/amskit/bindings/UnitGuaranteedTask;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public getAccessibilityIdentifier()Ljava/lang/String;
    .locals 0

    .line 1
    invoke-interface {p0}, Lcom/apple/mediaservices/amskit/bindings/IViewBase;->getAccessibilityIdentifierImpl()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public getBackgroundColor()Lcom/apple/mediaservices/amskit/bindings/IViewColor;
    .locals 0

    .line 1
    invoke-interface {p0}, Lcom/apple/mediaservices/amskit/bindings/IViewBase;->getBackgroundColorImpl()Lcom/apple/mediaservices/amskit/bindings/IViewColor;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public getEdgesPropagatingSafeAreaInsetsToSubviews()B
    .locals 0

    .line 1
    invoke-interface {p0}, Lcom/apple/mediaservices/amskit/bindings/IViewBase;->getEdgesPropagatingSafeAreaInsetsToSubviewsImpl()B

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public getFrame()Lcom/apple/mediaservices/amskit/bindings/ViewRect;
    .locals 0

    .line 1
    invoke-interface {p0}, Lcom/apple/mediaservices/amskit/bindings/IViewBase;->getFrameImpl()Lcom/apple/mediaservices/amskit/bindings/ViewRect;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public getJVMView()Lcom/apple/mediaservices/amskit/bindings/AndroidViewUtils$Wrapper;
    .locals 0

    .line 1
    invoke-interface {p0}, Lcom/apple/mediaservices/amskit/bindings/IViewBase;->getJVMViewImpl()Lcom/apple/mediaservices/amskit/bindings/AndroidViewUtils$Wrapper;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public final getScope()LNj/G;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/webcontainers/NavigationViewAdaptor;->scope:LNj/G;

    .line 2
    .line 3
    return-object p0
.end method

.method public getUserInterfaceStyle()B
    .locals 0

    .line 1
    invoke-interface {p0}, Lcom/apple/mediaservices/amskit/bindings/IViewBase;->getUserInterfaceStyleImpl()B

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public getView()Lcom/apple/mediaservices/amskit/webcontainers/INavigationView;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/webcontainers/NavigationViewAdaptor;->view:Lcom/apple/mediaservices/amskit/webcontainers/INavigationView;

    return-object p0
.end method

.method public bridge synthetic getView()Lcom/apple/mediaservices/amskit/webcontainers/IView;
    .locals 0

    .line 2
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/webcontainers/NavigationViewAdaptor;->getView()Lcom/apple/mediaservices/amskit/webcontainers/INavigationView;

    move-result-object p0

    return-object p0
.end method

.method public getViewHierarchyString(Z)Ljava/lang/String;
    .locals 0

    .line 1
    invoke-interface {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/IViewBase;->getViewHierarchyStringImpl(Z)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public getWindow()Lcom/apple/mediaservices/amskit/bindings/IWindow;
    .locals 0

    .line 1
    invoke-interface {p0}, Lcom/apple/mediaservices/amskit/bindings/IViewBase;->getWindowImpl()Lcom/apple/mediaservices/amskit/bindings/IWindow;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public present(Lcom/apple/mediaservices/amskit/bindings/IView;Z)Lcom/apple/mediaservices/amskit/bindings/UnitGuaranteedTask;
    .locals 1

    .line 1
    const-string v0, "v"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-interface {p0, p1, p2}, Lcom/apple/mediaservices/amskit/bindings/IViewBase;->presentImpl(Lcom/apple/mediaservices/amskit/bindings/IView;Z)Lcom/apple/mediaservices/amskit/bindings/UnitGuaranteedTask;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method

.method public removeFromSuperview()V
    .locals 0

    .line 1
    invoke-interface {p0}, Lcom/apple/mediaservices/amskit/bindings/IViewBase;->removeFromSuperviewImpl()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public setAccessibilityIdentifier(Ljava/lang/String;)V
    .locals 1

    .line 1
    const-string v0, "identifier"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-interface {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/IViewBase;->setAccessibilityIdentifierImpl(Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public setAlpha(DLcom/apple/mediaservices/amskit/bindings/Chrono$Milliseconds;)V
    .locals 1

    .line 1
    const-string v0, "animationDuration"

    .line 2
    .line 3
    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-interface {p0, p1, p2, p3}, Lcom/apple/mediaservices/amskit/bindings/IViewBase;->setAlphaImpl(DLcom/apple/mediaservices/amskit/bindings/Chrono$Milliseconds;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public setBackgroundColor(Lcom/apple/mediaservices/amskit/bindings/IViewColor;)V
    .locals 1

    .line 1
    const-string v0, "color"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-interface {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/IViewBase;->setBackgroundColorImpl(Lcom/apple/mediaservices/amskit/bindings/IViewColor;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public setEdgesPropagatingSafeAreaInsetsToSubviews(B)V
    .locals 0

    .line 1
    invoke-interface {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/IViewBase;->setEdgesPropagatingSafeAreaInsetsToSubviewsImpl(B)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public setNavigationBar(Lcom/apple/mediaservices/amskit/bindings/INavigationBar;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/webcontainers/NavigationViewAdaptor;->getView()Lcom/apple/mediaservices/amskit/webcontainers/INavigationView;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    invoke-static {p1}, Lcom/apple/mediaservices/amskit/webcontainers/INavigationBarKt;->unwrap(Lcom/apple/mediaservices/amskit/bindings/INavigationBar;)Lcom/apple/mediaservices/amskit/webcontainers/INavigationBar;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 p1, 0x0

    .line 13
    :goto_0
    invoke-interface {p0, p1}, Lcom/apple/mediaservices/amskit/webcontainers/INavigationView;->setNavigationBar(Lcom/apple/mediaservices/amskit/webcontainers/INavigationBar;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public setUserInterfaceStyle(B)V
    .locals 0

    .line 1
    invoke-interface {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/IViewBase;->setUserInterfaceStyleImpl(B)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public swapTo(Lcom/apple/mediaservices/amskit/bindings/IView;B)V
    .locals 1

    .line 1
    const-string v0, "v"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/webcontainers/NavigationViewAdaptor;->getView()Lcom/apple/mediaservices/amskit/webcontainers/INavigationView;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    invoke-static {p1}, Lcom/apple/mediaservices/amskit/webcontainers/IViewKt;->unwrap(Lcom/apple/mediaservices/amskit/bindings/IView;)Lcom/apple/mediaservices/amskit/webcontainers/IView;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    sget-object v0, Lcom/apple/mediaservices/amskit/webcontainers/ViewAnimation;->Companion:Lcom/apple/mediaservices/amskit/webcontainers/ViewAnimation$Companion;

    .line 15
    .line 16
    invoke-virtual {v0, p2}, Lcom/apple/mediaservices/amskit/webcontainers/ViewAnimation$Companion;->fromByte(B)Lcom/apple/mediaservices/amskit/webcontainers/ViewAnimation;

    .line 17
    .line 18
    .line 19
    move-result-object p2

    .line 20
    invoke-interface {p0, p1, p2}, Lcom/apple/mediaservices/amskit/webcontainers/INavigationView;->swapTo(Lcom/apple/mediaservices/amskit/webcontainers/IView;Lcom/apple/mediaservices/amskit/webcontainers/ViewAnimation;)V

    .line 21
    .line 22
    .line 23
    return-void
.end method
