.class final Lcom/apple/mediaservices/amskit/webcontainers/INavigationBarWrapper;
.super Lcom/apple/mediaservices/amskit/bindings/AndroidNavigationBar;
.source "MusicApp"

# interfaces
.implements Lcom/apple/mediaservices/amskit/bindings/IViewBase;


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0005\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0010\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0008\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0005\u0010\u0006J\u0008\u0010\t\u001a\u00020\nH\u0016J\u0010\u0010\u000b\u001a\u00020\u000c2\u0006\u0010\r\u001a\u00020\nH\u0016J\u0018\u0010\u000e\u001a\u00020\u000c2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\u0008\u0010\u0013\u001a\u00020\u0014H\u0016J\u0010\u0010\u0015\u001a\u00020\u000c2\u0006\u0010\u0016\u001a\u00020\u0014H\u0016J\u0008\u0010\u0017\u001a\u00020\u0018H\u0016J\u0008\u0010\u0019\u001a\u00020\u001aH\u0016J\u0010\u0010\u001b\u001a\u00020\u000c2\u0006\u0010\u001c\u001a\u00020\u001aH\u0016J\u0010\u0010\u001d\u001a\u00020\u000c2\u0006\u0010\u001e\u001a\u00020\u001aH\u0016J\u0008\u0010\u001f\u001a\u00020\u001aH\u0016J\u0010\u0010 \u001a\u00020\u000c2\u0006\u0010!\u001a\u00020\"H\u0016J\u0008\u0010#\u001a\u00020\u000cH\u0016J\u0010\u0010$\u001a\u00020\u000c2\u0006\u0010!\u001a\u00020\"H\u0016J\u0008\u0010%\u001a\u00020&H\u0016J\u0010\u0010\'\u001a\u00020\n2\u0006\u0010(\u001a\u00020)H\u0016J\u0008\u0010*\u001a\u00020\nH\u0016J\u0008\u0010+\u001a\u00020,H\u0016J\u0010\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u00020)H\u0016J\u0018\u00100\u001a\u00020.2\u0006\u0010\u0003\u001a\u00020\"2\u0006\u0010/\u001a\u00020)H\u0016J\u0010\u00101\u001a\u00020\u000c2\u0006\u00102\u001a\u000203H\u0016J\u0008\u00104\u001a\u00020)H\u0016J\u0018\u00105\u001a\u00020\u000c2\u0006\u00106\u001a\u00020)2\u0006\u0010/\u001a\u00020)H\u0016J\u0008\u00107\u001a\u00020)H\u0016J\u0010\u00108\u001a\u00020\u000c2\u0006\u00109\u001a\u00020)H\u0016J\u0008\u0010:\u001a\u00020\u001aH\u0016J\u0010\u0010;\u001a\u00020\u000c2\u0006\u0010\u001e\u001a\u00020\u001aH\u0016J\u0008\u0010<\u001a\u00020\nH\u0016J\u0010\u0010=\u001a\u00020\u000c2\u0006\u0010>\u001a\u00020\nH\u0016J\u0008\u0010?\u001a\u00020)H\u0016J\u0010\u0010@\u001a\u00020\u000c2\u0006\u0010A\u001a\u00020)H\u0016J\u0010\u0010B\u001a\u00020\u000c2\u0006\u0010C\u001a\u00020DH\u0016J\u0010\u0010E\u001a\u00020\u000c2\u0006\u0010C\u001a\u00020DH\u0016J\u0010\u0010F\u001a\u00020\u000c2\u0006\u0010G\u001a\u00020\u001aH\u0016R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0007\u0010\u0008\u00a8\u0006H"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/webcontainers/INavigationBarWrapper;",
        "Lcom/apple/mediaservices/amskit/bindings/AndroidNavigationBar;",
        "Lcom/apple/mediaservices/amskit/bindings/IViewBase;",
        "view",
        "Lcom/apple/mediaservices/amskit/webcontainers/INavigationBar;",
        "<init>",
        "(Lcom/apple/mediaservices/amskit/webcontainers/INavigationBar;)V",
        "getView",
        "()Lcom/apple/mediaservices/amskit/webcontainers/INavigationBar;",
        "getAccessibilityIdentifier",
        "",
        "setAccessibilityIdentifier",
        "",
        "identifier",
        "setAlpha",
        "alpha",
        "",
        "animationDuration",
        "Lcom/apple/mediaservices/amskit/bindings/Chrono$Milliseconds;",
        "getBackgroundColor",
        "Lcom/apple/mediaservices/amskit/bindings/IViewColor;",
        "setBackgroundColor",
        "color",
        "getFrame",
        "Lcom/apple/mediaservices/amskit/bindings/ViewRect;",
        "getEdgesPropagatingSafeAreaInsetsToSubviews",
        "",
        "setEdgesPropagatingSafeAreaInsetsToSubviews",
        "edges",
        "setUserInterfaceStyle",
        "style",
        "getUserInterfaceStyle",
        "addSubview",
        "subview",
        "Lcom/apple/mediaservices/amskit/bindings/IView;",
        "removeFromSuperview",
        "bringSubviewToFront",
        "getJVMView",
        "Lcom/apple/mediaservices/amskit/bindings/AndroidViewUtils$Wrapper;",
        "getViewHierarchyString",
        "fromRoot",
        "",
        "debugDescription",
        "getWindow",
        "Lcom/apple/mediaservices/amskit/bindings/IWindow;",
        "dismiss",
        "Lcom/apple/mediaservices/amskit/bindings/UnitGuaranteedTask;",
        "animated",
        "present",
        "setBackAction",
        "action",
        "Lcom/apple/mediaservices/amskit/bindings/ViewAction;",
        "getIsHidden",
        "setIsHidden",
        "hidden",
        "getPrefersLargeTitles",
        "setPrefersLargeTitles",
        "large",
        "getStyle",
        "setStyle",
        "getTitle",
        "setTitle",
        "title",
        "getIsVisualEffectViewHidden",
        "setIsVisualEffectViewHidden",
        "value",
        "updateLeftBarButtonItems",
        "items",
        "Lcom/apple/mediaservices/amskit/bindings/IBarButtonItemVector;",
        "updateRightBarButtonItems",
        "swapTo",
        "animation",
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
.field private final view:Lcom/apple/mediaservices/amskit/webcontainers/INavigationBar;


# direct methods
.method public constructor <init>(Lcom/apple/mediaservices/amskit/webcontainers/INavigationBar;)V
    .locals 1

    .line 1
    const-string v0, "view"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/bindings/AndroidNavigationBar;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Lcom/apple/mediaservices/amskit/webcontainers/INavigationBarWrapper;->view:Lcom/apple/mediaservices/amskit/webcontainers/INavigationBar;

    .line 10
    .line 11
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

.method public getIsHidden()Z
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/webcontainers/INavigationBarWrapper;->getView()Lcom/apple/mediaservices/amskit/webcontainers/INavigationBar;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-interface {p0}, Lcom/apple/mediaservices/amskit/webcontainers/INavigationBar;->isHidden()Z

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0
.end method

.method public getIsVisualEffectViewHidden()Z
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/webcontainers/INavigationBarWrapper;->getView()Lcom/apple/mediaservices/amskit/webcontainers/INavigationBar;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-interface {p0}, Lcom/apple/mediaservices/amskit/webcontainers/INavigationBar;->isVisualEffectViewHidden()Z

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0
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

.method public getPrefersLargeTitles()Z
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/webcontainers/INavigationBarWrapper;->getView()Lcom/apple/mediaservices/amskit/webcontainers/INavigationBar;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-interface {p0}, Lcom/apple/mediaservices/amskit/webcontainers/INavigationBar;->getPrefersLargeTitles()Z

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0
.end method

.method public getStyle()B
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/webcontainers/INavigationBarWrapper;->getView()Lcom/apple/mediaservices/amskit/webcontainers/INavigationBar;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-interface {p0}, Lcom/apple/mediaservices/amskit/webcontainers/INavigationBar;->getStyle()Lcom/apple/mediaservices/amskit/webcontainers/INavigationBar$Style;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/webcontainers/INavigationBar$Style;->getInternal$AMSKit_fullRelease()B

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    return p0
.end method

.method public getTitle()Ljava/lang/String;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/webcontainers/INavigationBarWrapper;->getView()Lcom/apple/mediaservices/amskit/webcontainers/INavigationBar;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-interface {p0}, Lcom/apple/mediaservices/amskit/webcontainers/INavigationBar;->getTitle()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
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

.method public getView()Lcom/apple/mediaservices/amskit/webcontainers/INavigationBar;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/webcontainers/INavigationBarWrapper;->view:Lcom/apple/mediaservices/amskit/webcontainers/INavigationBar;

    return-object p0
.end method

.method public bridge synthetic getView()Lcom/apple/mediaservices/amskit/webcontainers/IView;
    .locals 0

    .line 2
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/webcontainers/INavigationBarWrapper;->getView()Lcom/apple/mediaservices/amskit/webcontainers/INavigationBar;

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
    const-string v0, "view"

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

.method public setBackAction(Lcom/apple/mediaservices/amskit/bindings/ViewAction;)V
    .locals 1

    .line 1
    const-string v0, "action"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/webcontainers/INavigationBarWrapper;->getView()Lcom/apple/mediaservices/amskit/webcontainers/INavigationBar;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    invoke-static {p1}, Lcom/apple/mediaservices/amskit/webcontainers/ViewActionKt;->wrap(Lcom/apple/mediaservices/amskit/bindings/ViewAction;)Lvi/g;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    check-cast p1, Loi/a;

    .line 15
    .line 16
    invoke-interface {p0, p1}, Lcom/apple/mediaservices/amskit/webcontainers/INavigationBar;->setBackAction(Loi/a;)V

    .line 17
    .line 18
    .line 19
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

.method public setIsHidden(ZZ)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/webcontainers/INavigationBarWrapper;->getView()Lcom/apple/mediaservices/amskit/webcontainers/INavigationBar;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-interface {p0, p1}, Lcom/apple/mediaservices/amskit/webcontainers/INavigationBar;->setHidden(Z)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public setIsVisualEffectViewHidden(Z)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/webcontainers/INavigationBarWrapper;->getView()Lcom/apple/mediaservices/amskit/webcontainers/INavigationBar;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-interface {p0, p1}, Lcom/apple/mediaservices/amskit/webcontainers/INavigationBar;->setVisualEffectViewHidden(Z)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public setPrefersLargeTitles(Z)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/webcontainers/INavigationBarWrapper;->getView()Lcom/apple/mediaservices/amskit/webcontainers/INavigationBar;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-interface {p0, p1}, Lcom/apple/mediaservices/amskit/webcontainers/INavigationBar;->setPrefersLargeTitles(Z)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public setStyle(B)V
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/webcontainers/INavigationBarWrapper;->getView()Lcom/apple/mediaservices/amskit/webcontainers/INavigationBar;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    sget-object v0, Lcom/apple/mediaservices/amskit/webcontainers/INavigationBar$Style;->Companion:Lcom/apple/mediaservices/amskit/webcontainers/INavigationBar$Style$Companion;

    .line 6
    .line 7
    invoke-virtual {v0, p1}, Lcom/apple/mediaservices/amskit/webcontainers/INavigationBar$Style$Companion;->fromByte$AMSKit_fullRelease(B)Lcom/apple/mediaservices/amskit/webcontainers/INavigationBar$Style;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-interface {p0, p1}, Lcom/apple/mediaservices/amskit/webcontainers/INavigationBar;->setStyle(Lcom/apple/mediaservices/amskit/webcontainers/INavigationBar$Style;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public setTitle(Ljava/lang/String;)V
    .locals 1

    .line 1
    const-string v0, "title"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/webcontainers/INavigationBarWrapper;->getView()Lcom/apple/mediaservices/amskit/webcontainers/INavigationBar;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    invoke-interface {p0, p1}, Lcom/apple/mediaservices/amskit/webcontainers/INavigationBar;->setTitle(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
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

.method public swapTo(B)V
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/webcontainers/INavigationBarWrapper;->getView()Lcom/apple/mediaservices/amskit/webcontainers/INavigationBar;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    sget-object v0, Lcom/apple/mediaservices/amskit/webcontainers/ViewAnimation;->Companion:Lcom/apple/mediaservices/amskit/webcontainers/ViewAnimation$Companion;

    .line 6
    .line 7
    invoke-virtual {v0, p1}, Lcom/apple/mediaservices/amskit/webcontainers/ViewAnimation$Companion;->fromByte(B)Lcom/apple/mediaservices/amskit/webcontainers/ViewAnimation;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-interface {p0, p1}, Lcom/apple/mediaservices/amskit/webcontainers/INavigationBar;->swapTo(Lcom/apple/mediaservices/amskit/webcontainers/ViewAnimation;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public updateLeftBarButtonItems(Lcom/apple/mediaservices/amskit/bindings/IBarButtonItemVector;)V
    .locals 1

    .line 1
    const-string v0, "items"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/webcontainers/INavigationBarWrapper;->getView()Lcom/apple/mediaservices/amskit/webcontainers/INavigationBar;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    invoke-static {p1}, Lcom/apple/mediaservices/amskit/webcontainers/INavigationBarKt;->access$unwrap(Lcom/apple/mediaservices/amskit/bindings/IBarButtonItemVector;)Ljava/util/List;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    invoke-interface {p0, p1}, Lcom/apple/mediaservices/amskit/webcontainers/INavigationBar;->updateLeftBarButtonItems(Ljava/util/List;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public updateRightBarButtonItems(Lcom/apple/mediaservices/amskit/bindings/IBarButtonItemVector;)V
    .locals 1

    .line 1
    const-string v0, "items"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/webcontainers/INavigationBarWrapper;->getView()Lcom/apple/mediaservices/amskit/webcontainers/INavigationBar;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    invoke-static {p1}, Lcom/apple/mediaservices/amskit/webcontainers/INavigationBarKt;->access$unwrap(Lcom/apple/mediaservices/amskit/bindings/IBarButtonItemVector;)Ljava/util/List;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    invoke-interface {p0, p1}, Lcom/apple/mediaservices/amskit/webcontainers/INavigationBar;->updateRightBarButtonItems(Ljava/util/List;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method
