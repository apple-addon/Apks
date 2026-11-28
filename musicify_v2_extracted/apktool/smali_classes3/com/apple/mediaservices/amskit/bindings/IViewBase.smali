.class public interface abstract Lcom/apple/mediaservices/amskit/bindings/IViewBase;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000e\n\u0002\u0008\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0005\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0008`\u0018\u00002\u00020\u0001J\u0008\u0010\u0006\u001a\u00020\u0007H\u0016J\u0008\u0010\u0008\u001a\u00020\u0007H\u0016J\u0010\u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u0010\u0010\u000c\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0007H\u0016J\u0018\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\u0008\u0010\u0014\u001a\u00020\u0015H\u0016J\u0010\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\u0015H\u0016J\u0008\u0010\u0018\u001a\u00020\u0019H\u0016J\u0008\u0010\u001a\u001a\u00020\u001bH\u0016J\u0010\u0010\u001c\u001a\u00020\r2\u0006\u0010\u001d\u001a\u00020\u001bH\u0016J\u0010\u0010\u001e\u001a\u00020\r2\u0006\u0010\u001f\u001a\u00020\u001bH\u0016J\u0008\u0010 \u001a\u00020\u001bH\u0016J\u0010\u0010!\u001a\u00020\r2\u0006\u0010\"\u001a\u00020#H\u0016J\u0008\u0010$\u001a\u00020\rH\u0016J\u0010\u0010%\u001a\u00020\r2\u0006\u0010\"\u001a\u00020#H\u0016J\u0008\u0010&\u001a\u00020\'H\u0016J\u0008\u0010(\u001a\u00020)H\u0016J\u0018\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020#2\u0006\u0010-\u001a\u00020\u000bH\u0016J\u0010\u0010.\u001a\u00020+2\u0006\u0010-\u001a\u00020\u000bH\u0016R\u0014\u0010\u0002\u001a\u00020\u00038VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u0004\u0010\u0005\u00f8\u0001\u0000\u0082\u0002\u0006\n\u0004\u0008!0\u0001\u00a8\u0006/\u00c0\u0006\u0001"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/bindings/IViewBase;",
        "",
        "view",
        "Lcom/apple/mediaservices/amskit/webcontainers/IView;",
        "getView",
        "()Lcom/apple/mediaservices/amskit/webcontainers/IView;",
        "getAccessibilityIdentifierImpl",
        "",
        "debugDescriptionImpl",
        "getViewHierarchyStringImpl",
        "fromRoot",
        "",
        "setAccessibilityIdentifierImpl",
        "",
        "identifier",
        "setAlphaImpl",
        "alpha",
        "",
        "animationDuration",
        "Lcom/apple/mediaservices/amskit/bindings/Chrono$Milliseconds;",
        "getBackgroundColorImpl",
        "Lcom/apple/mediaservices/amskit/bindings/IViewColor;",
        "setBackgroundColorImpl",
        "color",
        "getFrameImpl",
        "Lcom/apple/mediaservices/amskit/bindings/ViewRect;",
        "getEdgesPropagatingSafeAreaInsetsToSubviewsImpl",
        "",
        "setEdgesPropagatingSafeAreaInsetsToSubviewsImpl",
        "edges",
        "setUserInterfaceStyleImpl",
        "style",
        "getUserInterfaceStyleImpl",
        "addSubviewImpl",
        "subview",
        "Lcom/apple/mediaservices/amskit/bindings/IView;",
        "removeFromSuperviewImpl",
        "bringSubviewToFrontImpl",
        "getJVMViewImpl",
        "Lcom/apple/mediaservices/amskit/bindings/AndroidViewUtils$Wrapper;",
        "getWindowImpl",
        "Lcom/apple/mediaservices/amskit/bindings/IWindow;",
        "presentImpl",
        "Lcom/apple/mediaservices/amskit/bindings/UnitGuaranteedTask;",
        "v",
        "animated",
        "dismissImpl",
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


# virtual methods
.method public addSubviewImpl(Lcom/apple/mediaservices/amskit/bindings/IView;)V
    .locals 1

    .line 1
    const-string v0, "subview"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-interface {p0}, Lcom/apple/mediaservices/amskit/bindings/IViewBase;->getView()Lcom/apple/mediaservices/amskit/webcontainers/IView;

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
    invoke-interface {p0, p1}, Lcom/apple/mediaservices/amskit/webcontainers/IView;->addSubview(Lcom/apple/mediaservices/amskit/webcontainers/IView;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public bringSubviewToFrontImpl(Lcom/apple/mediaservices/amskit/bindings/IView;)V
    .locals 1

    .line 1
    const-string v0, "subview"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-interface {p0}, Lcom/apple/mediaservices/amskit/bindings/IViewBase;->getView()Lcom/apple/mediaservices/amskit/webcontainers/IView;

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
    invoke-interface {p0, p1}, Lcom/apple/mediaservices/amskit/webcontainers/IView;->bringSubviewToFront(Lcom/apple/mediaservices/amskit/webcontainers/IView;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public debugDescriptionImpl()Ljava/lang/String;
    .locals 0

    .line 1
    invoke-interface {p0}, Lcom/apple/mediaservices/amskit/bindings/IViewBase;->getView()Lcom/apple/mediaservices/amskit/webcontainers/IView;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public dismissImpl(Z)Lcom/apple/mediaservices/amskit/bindings/UnitGuaranteedTask;
    .locals 0

    .line 1
    invoke-interface {p0}, Lcom/apple/mediaservices/amskit/bindings/IViewBase;->getView()Lcom/apple/mediaservices/amskit/webcontainers/IView;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-interface {p0, p1}, Lcom/apple/mediaservices/amskit/webcontainers/IView;->dismiss(Z)V

    .line 6
    .line 7
    .line 8
    invoke-static {}, Lcom/apple/mediaservices/amskit/bindings/UnitGuaranteedTask$Completable;->make()Lcom/apple/mediaservices/amskit/bindings/UnitGuaranteedTask$Completable;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/UnitGuaranteedTask$Completable;->complete()V

    .line 13
    .line 14
    .line 15
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/UnitGuaranteedTask$Completable;->takeTask()Lcom/apple/mediaservices/amskit/bindings/UnitGuaranteedTask;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    const-string p1, "takeTask(...)"

    .line 20
    .line 21
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    return-object p0
.end method

.method public getAccessibilityIdentifierImpl()Ljava/lang/String;
    .locals 0

    .line 1
    invoke-interface {p0}, Lcom/apple/mediaservices/amskit/bindings/IViewBase;->getView()Lcom/apple/mediaservices/amskit/webcontainers/IView;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-interface {p0}, Lcom/apple/mediaservices/amskit/webcontainers/IView;->getAccessibilityIdentifier()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public getBackgroundColorImpl()Lcom/apple/mediaservices/amskit/bindings/IViewColor;
    .locals 0

    .line 1
    invoke-interface {p0}, Lcom/apple/mediaservices/amskit/bindings/IViewBase;->getView()Lcom/apple/mediaservices/amskit/webcontainers/IView;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-interface {p0}, Lcom/apple/mediaservices/amskit/webcontainers/IView;->getBackgroundColor()Lcom/apple/mediaservices/amskit/webcontainers/IViewColor;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    invoke-static {p0}, Lcom/apple/mediaservices/amskit/webcontainers/IViewColorKt;->nativeWrapper(Lcom/apple/mediaservices/amskit/webcontainers/IViewColor;)Lcom/apple/mediaservices/amskit/bindings/IViewColor;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0
.end method

.method public getEdgesPropagatingSafeAreaInsetsToSubviewsImpl()B
    .locals 2

    .line 1
    invoke-interface {p0}, Lcom/apple/mediaservices/amskit/bindings/IViewBase;->getView()Lcom/apple/mediaservices/amskit/webcontainers/IView;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-interface {p0}, Lcom/apple/mediaservices/amskit/webcontainers/IView;->getEdgesPropagatingSafeAreaInsetsToSubviews()Ljava/util/EnumSet;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    invoke-virtual {p0}, Ljava/util/AbstractCollection;->iterator()Ljava/util/Iterator;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    const-string v0, "iterator(...)"

    .line 14
    .line 15
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    const/4 v0, 0x0

    .line 19
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 20
    .line 21
    .line 22
    move-result v1

    .line 23
    if-eqz v1, :cond_0

    .line 24
    .line 25
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    check-cast v1, Lcom/apple/mediaservices/amskit/webcontainers/ViewRectEdges;

    .line 30
    .line 31
    invoke-virtual {v1}, Lcom/apple/mediaservices/amskit/webcontainers/ViewRectEdges;->getValue$AMSKit_fullRelease()B

    .line 32
    .line 33
    .line 34
    move-result v1

    .line 35
    add-int/2addr v0, v1

    .line 36
    goto :goto_0

    .line 37
    :cond_0
    int-to-byte p0, v0

    .line 38
    return p0
.end method

.method public getFrameImpl()Lcom/apple/mediaservices/amskit/bindings/ViewRect;
    .locals 0

    .line 1
    invoke-interface {p0}, Lcom/apple/mediaservices/amskit/bindings/IViewBase;->getView()Lcom/apple/mediaservices/amskit/webcontainers/IView;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-interface {p0}, Lcom/apple/mediaservices/amskit/webcontainers/IView;->getFrame()Lcom/apple/mediaservices/amskit/webcontainers/ViewRect;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    invoke-static {p0}, Lcom/apple/mediaservices/amskit/webcontainers/ViewUnitsKt;->nativeWrapper(Lcom/apple/mediaservices/amskit/webcontainers/ViewRect;)Lcom/apple/mediaservices/amskit/bindings/ViewRect;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0
.end method

.method public getJVMViewImpl()Lcom/apple/mediaservices/amskit/bindings/AndroidViewUtils$Wrapper;
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/mediaservices/amskit/bindings/AndroidViewUtils$Wrapper;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/mediaservices/amskit/bindings/IViewBase;->getView()Lcom/apple/mediaservices/amskit/webcontainers/IView;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-direct {v0, p0}, Lcom/apple/mediaservices/amskit/bindings/AndroidViewUtils$Wrapper;-><init>(Lcom/apple/mediaservices/amskit/webcontainers/IView;)V

    .line 8
    .line 9
    .line 10
    return-object v0
.end method

.method public getUserInterfaceStyleImpl()B
    .locals 0

    .line 1
    invoke-interface {p0}, Lcom/apple/mediaservices/amskit/bindings/IViewBase;->getView()Lcom/apple/mediaservices/amskit/webcontainers/IView;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-interface {p0}, Lcom/apple/mediaservices/amskit/webcontainers/IView;->getUserInterfaceStyle()Lcom/apple/mediaservices/amskit/webcontainers/UserInterfaceStyle;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/webcontainers/UserInterfaceStyle;->getValue()B

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    return p0
.end method

.method public getView()Lcom/apple/mediaservices/amskit/webcontainers/IView;
    .locals 1

    .line 1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 2
    .line 3
    const-string v0, "not implemented"

    .line 4
    .line 5
    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    throw p0
.end method

.method public getViewHierarchyStringImpl(Z)Ljava/lang/String;
    .locals 0

    .line 1
    invoke-interface {p0}, Lcom/apple/mediaservices/amskit/bindings/IViewBase;->getView()Lcom/apple/mediaservices/amskit/webcontainers/IView;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-interface {p0, p1}, Lcom/apple/mediaservices/amskit/webcontainers/IView;->getViewHierarchyString(Z)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public getWindowImpl()Lcom/apple/mediaservices/amskit/bindings/IWindow;
    .locals 0

    .line 1
    invoke-interface {p0}, Lcom/apple/mediaservices/amskit/bindings/IViewBase;->getView()Lcom/apple/mediaservices/amskit/webcontainers/IView;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-interface {p0}, Lcom/apple/mediaservices/amskit/webcontainers/IView;->getWindow()Lcom/apple/mediaservices/amskit/webcontainers/IWindow;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    invoke-static {p0}, Lcom/apple/mediaservices/amskit/webcontainers/IWindowKt;->nativeWrapper(Lcom/apple/mediaservices/amskit/webcontainers/IWindow;)Lcom/apple/mediaservices/amskit/bindings/AndroidWindow;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0
.end method

.method public presentImpl(Lcom/apple/mediaservices/amskit/bindings/IView;Z)Lcom/apple/mediaservices/amskit/bindings/UnitGuaranteedTask;
    .locals 1

    .line 1
    const-string v0, "v"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-interface {p0}, Lcom/apple/mediaservices/amskit/bindings/IViewBase;->getView()Lcom/apple/mediaservices/amskit/webcontainers/IView;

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
    invoke-interface {p0, p1, p2}, Lcom/apple/mediaservices/amskit/webcontainers/IView;->present(Lcom/apple/mediaservices/amskit/webcontainers/IView;Z)V

    .line 15
    .line 16
    .line 17
    invoke-static {}, Lcom/apple/mediaservices/amskit/bindings/UnitGuaranteedTask$Completable;->make()Lcom/apple/mediaservices/amskit/bindings/UnitGuaranteedTask$Completable;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/UnitGuaranteedTask$Completable;->complete()V

    .line 22
    .line 23
    .line 24
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/UnitGuaranteedTask$Completable;->takeTask()Lcom/apple/mediaservices/amskit/bindings/UnitGuaranteedTask;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    const-string p1, "takeTask(...)"

    .line 29
    .line 30
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    return-object p0
.end method

.method public removeFromSuperviewImpl()V
    .locals 0

    .line 1
    invoke-interface {p0}, Lcom/apple/mediaservices/amskit/bindings/IViewBase;->getView()Lcom/apple/mediaservices/amskit/webcontainers/IView;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-interface {p0}, Lcom/apple/mediaservices/amskit/webcontainers/IView;->removeFromSuperview()V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public setAccessibilityIdentifierImpl(Ljava/lang/String;)V
    .locals 1

    .line 1
    const-string v0, "identifier"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-interface {p0}, Lcom/apple/mediaservices/amskit/bindings/IViewBase;->getView()Lcom/apple/mediaservices/amskit/webcontainers/IView;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    invoke-interface {p0, p1}, Lcom/apple/mediaservices/amskit/webcontainers/IView;->setAccessibilityIdentifier(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public setAlphaImpl(DLcom/apple/mediaservices/amskit/bindings/Chrono$Milliseconds;)V
    .locals 2

    .line 1
    const-string v0, "animationDuration"

    .line 2
    .line 3
    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-interface {p0}, Lcom/apple/mediaservices/amskit/bindings/IViewBase;->getView()Lcom/apple/mediaservices/amskit/webcontainers/IView;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    sget v0, LHj/a;->d:I

    .line 11
    .line 12
    invoke-virtual {p3}, Lcom/apple/mediaservices/amskit/bindings/Chrono$Milliseconds;->count()J

    .line 13
    .line 14
    .line 15
    move-result-wide v0

    .line 16
    sget-object p3, LHj/c;->MILLISECONDS:LHj/c;

    .line 17
    .line 18
    invoke-static {v0, v1, p3}, LGj/a;->v(JLHj/c;)J

    .line 19
    .line 20
    .line 21
    move-result-wide v0

    .line 22
    invoke-interface {p0, p1, p2, v0, v1}, Lcom/apple/mediaservices/amskit/webcontainers/IView;->setAlpha-HG0u8IE(DJ)V

    .line 23
    .line 24
    .line 25
    return-void
.end method

.method public setBackgroundColorImpl(Lcom/apple/mediaservices/amskit/bindings/IViewColor;)V
    .locals 1

    .line 1
    const-string v0, "color"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-interface {p0}, Lcom/apple/mediaservices/amskit/bindings/IViewBase;->getView()Lcom/apple/mediaservices/amskit/webcontainers/IView;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    invoke-static {p1}, Lcom/apple/mediaservices/amskit/webcontainers/IViewColorKt;->unwrap(Lcom/apple/mediaservices/amskit/bindings/IViewColor;)Lcom/apple/mediaservices/amskit/webcontainers/IViewColor;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    invoke-interface {p0, p1}, Lcom/apple/mediaservices/amskit/webcontainers/IView;->setBackgroundColor(Lcom/apple/mediaservices/amskit/webcontainers/IViewColor;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public setEdgesPropagatingSafeAreaInsetsToSubviewsImpl(B)V
    .locals 4

    .line 1
    const-class v0, Lcom/apple/mediaservices/amskit/webcontainers/ViewRectEdges;

    .line 2
    .line 3
    invoke-static {v0}, Ljava/util/EnumSet;->noneOf(Ljava/lang/Class;)Ljava/util/EnumSet;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-static {}, Lcom/apple/mediaservices/amskit/webcontainers/ViewRectEdges;->getEntries()Lhi/a;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    :cond_0
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 16
    .line 17
    .line 18
    move-result v2

    .line 19
    if-eqz v2, :cond_1

    .line 20
    .line 21
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    check-cast v2, Lcom/apple/mediaservices/amskit/webcontainers/ViewRectEdges;

    .line 26
    .line 27
    invoke-virtual {v2}, Lcom/apple/mediaservices/amskit/webcontainers/ViewRectEdges;->getValue$AMSKit_fullRelease()B

    .line 28
    .line 29
    .line 30
    move-result v3

    .line 31
    and-int/2addr v3, p1

    .line 32
    int-to-byte v3, v3

    .line 33
    if-eqz v3, :cond_0

    .line 34
    .line 35
    invoke-virtual {v0, v2}, Ljava/util/AbstractCollection;->add(Ljava/lang/Object;)Z

    .line 36
    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_1
    invoke-interface {p0}, Lcom/apple/mediaservices/amskit/bindings/IViewBase;->getView()Lcom/apple/mediaservices/amskit/webcontainers/IView;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    invoke-static {v0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 44
    .line 45
    .line 46
    invoke-interface {p0, v0}, Lcom/apple/mediaservices/amskit/webcontainers/IView;->setEdgesPropagatingSafeAreaInsetsToSubviews(Ljava/util/EnumSet;)V

    .line 47
    .line 48
    .line 49
    return-void
.end method

.method public setUserInterfaceStyleImpl(B)V
    .locals 1

    .line 1
    invoke-interface {p0}, Lcom/apple/mediaservices/amskit/bindings/IViewBase;->getView()Lcom/apple/mediaservices/amskit/webcontainers/IView;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    sget-object v0, Lcom/apple/mediaservices/amskit/webcontainers/UserInterfaceStyle;->Companion:Lcom/apple/mediaservices/amskit/webcontainers/UserInterfaceStyle$Companion;

    .line 6
    .line 7
    invoke-virtual {v0, p1}, Lcom/apple/mediaservices/amskit/webcontainers/UserInterfaceStyle$Companion;->fromByte(B)Lcom/apple/mediaservices/amskit/webcontainers/UserInterfaceStyle;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-interface {p0, p1}, Lcom/apple/mediaservices/amskit/webcontainers/IView;->setUserInterfaceStyle(Lcom/apple/mediaservices/amskit/webcontainers/UserInterfaceStyle;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method
