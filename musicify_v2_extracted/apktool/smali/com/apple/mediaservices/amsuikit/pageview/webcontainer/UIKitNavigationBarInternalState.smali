.class interface abstract Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBarInternalState;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBarInternalState$Frozen;,
        Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBarInternalState$Live;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u0003\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\u0008r\u0018\u00002\u00020\u0001:\u0002\u001d\u001eJ\u0008\u0010\u001b\u001a\u00020\u001cH&R\u0012\u0010\u0002\u001a\u00020\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0007X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u0006\u0010\u0008R\u0012\u0010\t\u001a\u00020\nX\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u000b\u0010\u000cR\u0012\u0010\r\u001a\u00020\u0007X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u000e\u0010\u0008R\u0012\u0010\u000f\u001a\u00020\u0007X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u000f\u0010\u0008R\u0018\u0010\u0010\u001a\u0008\u0012\u0004\u0012\u00020\u00120\u0011X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u0013\u0010\u0014R\u0018\u0010\u0015\u001a\u0008\u0012\u0004\u0012\u00020\u00120\u0011X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u0016\u0010\u0014R\u0012\u0010\u0017\u001a\u00020\u0018X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u0019\u0010\u001a\u0082\u0001\u0002\u001c\u001f\u00a8\u0006 "
    }
    d2 = {
        "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBarInternalState;",
        "",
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
        "Frozen",
        "Live",
        "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBarInternalState$Live;",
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


# virtual methods
.method public abstract freeze()Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBarInternalState$Frozen;
.end method

.method public abstract getBackgroundColor()Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitColor;
.end method

.method public abstract getLeftItems()Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitBarButtonItem;",
            ">;"
        }
    .end annotation
.end method

.method public abstract getPrefersLargeTitles()Z
.end method

.method public abstract getRightItems()Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitBarButtonItem;",
            ">;"
        }
    .end annotation
.end method

.method public abstract getStyle()Lcom/apple/mediaservices/amskit/webcontainers/INavigationBar$Style;
.end method

.method public abstract getTitle()Ljava/lang/String;
.end method

.method public abstract isHidden()Z
.end method

.method public abstract isVisualEffectViewHidden()Z
.end method
