.class public final Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBarInternalState$Live;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBarInternalState;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBarInternalState;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Live"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0010\u000e\n\u0002\u0008\u0003\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\u0008\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u0008\u0010!\u001a\u00020\"H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0006\u0010\u0007R\u0014\u0010\u0008\u001a\u00020\t8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\n\u0010\u000bR\u0014\u0010\u000c\u001a\u00020\r8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u000c\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\u00108VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u0011\u0010\u0012R\u0014\u0010\u0013\u001a\u00020\r8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u0014\u0010\u000eR\u0014\u0010\u0015\u001a\u00020\r8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u0015\u0010\u000eR\u001a\u0010\u0016\u001a\u0008\u0012\u0004\u0012\u00020\u00180\u00178VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u0019\u0010\u001aR\u001a\u0010\u001b\u001a\u0008\u0012\u0004\u0012\u00020\u00180\u00178VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u001c\u0010\u001aR\u0014\u0010\u001d\u001a\u00020\u001e8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u001f\u0010 \u00a8\u0006#"
    }
    d2 = {
        "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBarInternalState$Live;",
        "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBarInternalState;",
        "bar",
        "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBar;",
        "<init>",
        "(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBar;)V",
        "getBar",
        "()Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBar;",
        "title",
        "",
        "getTitle",
        "()Ljava/lang/String;",
        "isVisualEffectViewHidden",
        "",
        "()Z",
        "style",
        "Lcom/apple/mediaservices/amskit/webcontainers/INavigationBar$Style;",
        "getStyle",
        "()Lcom/apple/mediaservices/amskit/webcontainers/INavigationBar$Style;",
        "prefersLargeTitles",
        "getPrefersLargeTitles",
        "isHidden",
        "leftItems",
        "",
        "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitBarButtonItem;",
        "getLeftItems",
        "()Ljava/util/List;",
        "rightItems",
        "getRightItems",
        "backgroundColor",
        "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitColor;",
        "getBackgroundColor",
        "()Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitColor;",
        "freeze",
        "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBarInternalState$Frozen;",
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
.field private final bar:Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBar;


# direct methods
.method public constructor <init>(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBar;)V
    .locals 1

    .line 1
    const-string v0, "bar"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBarInternalState$Live;->bar:Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBar;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public freeze()Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBarInternalState$Frozen;
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBarInternalState$Frozen;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBarInternalState$Live;->bar:Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBar;

    .line 4
    .line 5
    invoke-direct {v0, p0}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBarInternalState$Frozen;-><init>(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBar;)V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method

.method public getBackgroundColor()Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitColor;
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBarInternalState$Live;->bar:Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBar;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;->getBackgroundColor()Lcom/apple/mediaservices/amskit/webcontainers/IViewColor;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const-string v0, "null cannot be cast to non-null type com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitColor"

    .line 8
    .line 9
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    check-cast p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitColor;

    .line 13
    .line 14
    return-object p0
.end method

.method public final getBar()Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBar;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBarInternalState$Live;->bar:Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBar;

    .line 2
    .line 3
    return-object p0
.end method

.method public getLeftItems()Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitBarButtonItem;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBarInternalState$Live;->bar:Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBar;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBar;->getLeftItems()Lz0/t0;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-interface {p0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    check-cast p0, Ljava/util/List;

    .line 12
    .line 13
    return-object p0
.end method

.method public getPrefersLargeTitles()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBarInternalState$Live;->bar:Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBar;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBar;->getPrefersLargeTitlesState()Lz0/t0;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-interface {p0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    check-cast p0, Ljava/lang/Boolean;

    .line 12
    .line 13
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 14
    .line 15
    .line 16
    move-result p0

    .line 17
    return p0
.end method

.method public getRightItems()Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitBarButtonItem;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBarInternalState$Live;->bar:Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBar;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBar;->getRightItems()Lz0/t0;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-interface {p0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    check-cast p0, Ljava/util/List;

    .line 12
    .line 13
    return-object p0
.end method

.method public getStyle()Lcom/apple/mediaservices/amskit/webcontainers/INavigationBar$Style;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBarInternalState$Live;->bar:Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBar;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBar;->getStyleState()Lz0/t0;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-interface {p0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    check-cast p0, Lcom/apple/mediaservices/amskit/webcontainers/INavigationBar$Style;

    .line 12
    .line 13
    return-object p0
.end method

.method public getTitle()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBarInternalState$Live;->bar:Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBar;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBar;->getTitleState()Lz0/t0;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-interface {p0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    check-cast p0, Ljava/lang/String;

    .line 12
    .line 13
    return-object p0
.end method

.method public isHidden()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBarInternalState$Live;->bar:Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBar;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBar;->isHiddenState()Lz0/t0;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-interface {p0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    check-cast p0, Ljava/lang/Boolean;

    .line 12
    .line 13
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 14
    .line 15
    .line 16
    move-result p0

    .line 17
    return p0
.end method

.method public isVisualEffectViewHidden()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBarInternalState$Live;->bar:Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBar;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBar;->isVisualEffectViewHiddenState()Lz0/t0;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-interface {p0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    check-cast p0, Ljava/lang/Boolean;

    .line 12
    .line 13
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 14
    .line 15
    .line 16
    move-result p0

    .line 17
    return p0
.end method
