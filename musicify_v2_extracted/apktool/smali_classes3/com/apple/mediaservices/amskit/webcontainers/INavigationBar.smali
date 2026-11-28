.class public interface abstract Lcom/apple/mediaservices/amskit/webcontainers/INavigationBar;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/apple/mediaservices/amskit/webcontainers/IView;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/mediaservices/amskit/webcontainers/INavigationBar$Style;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000b\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0010\u000e\n\u0002\u0008\u0007\u0008f\u0018\u00002\u00020\u0001:\u0001(J!\u0010\u0006\u001a\u00020\u00032\u0010\u0010\u0005\u001a\u000c\u0012\u0004\u0012\u00020\u00030\u0002j\u0002`\u0004H&\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J\u001d\u0010\u000b\u001a\u00020\u00032\u000c\u0010\n\u001a\u0008\u0012\u0004\u0012\u00020\t0\u0008H&\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ\u001d\u0010\r\u001a\u00020\u00032\u000c\u0010\n\u001a\u0008\u0012\u0004\u0012\u00020\t0\u0008H&\u00a2\u0006\u0004\u0008\r\u0010\u000cJ\u0017\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u000eH&\u00a2\u0006\u0004\u0008\u0010\u0010\u0011R\u001c\u0010\u0013\u001a\u00020\u00128&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008\u0013\u0010\u0014\"\u0004\u0008\u0015\u0010\u0016R\u001c\u0010\u0019\u001a\u00020\u00128&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008\u0017\u0010\u0014\"\u0004\u0008\u0018\u0010\u0016R\u001c\u0010\u001f\u001a\u00020\u001a8&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008\u001b\u0010\u001c\"\u0004\u0008\u001d\u0010\u001eR\u001c\u0010 \u001a\u00020\u00128&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008 \u0010\u0014\"\u0004\u0008!\u0010\u0016R\u001c\u0010\'\u001a\u00020\"8&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008#\u0010$\"\u0004\u0008%\u0010&\u00f8\u0001\u0000\u0082\u0002\u0006\n\u0004\u0008!0\u0001\u00a8\u0006)\u00c0\u0006\u0001"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/webcontainers/INavigationBar;",
        "Lcom/apple/mediaservices/amskit/webcontainers/IView;",
        "Lkotlin/Function0;",
        "",
        "Lcom/apple/mediaservices/amskit/webcontainers/ViewAction;",
        "action",
        "setBackAction",
        "(Loi/a;)V",
        "",
        "Lcom/apple/mediaservices/amskit/webcontainers/IBarButtonItem;",
        "items",
        "updateLeftBarButtonItems",
        "(Ljava/util/List;)V",
        "updateRightBarButtonItems",
        "Lcom/apple/mediaservices/amskit/webcontainers/ViewAnimation;",
        "animation",
        "swapTo",
        "(Lcom/apple/mediaservices/amskit/webcontainers/ViewAnimation;)V",
        "",
        "isHidden",
        "()Z",
        "setHidden",
        "(Z)V",
        "getPrefersLargeTitles",
        "setPrefersLargeTitles",
        "prefersLargeTitles",
        "Lcom/apple/mediaservices/amskit/webcontainers/INavigationBar$Style;",
        "getStyle",
        "()Lcom/apple/mediaservices/amskit/webcontainers/INavigationBar$Style;",
        "setStyle",
        "(Lcom/apple/mediaservices/amskit/webcontainers/INavigationBar$Style;)V",
        "style",
        "isVisualEffectViewHidden",
        "setVisualEffectViewHidden",
        "",
        "getTitle",
        "()Ljava/lang/String;",
        "setTitle",
        "(Ljava/lang/String;)V",
        "title",
        "Style",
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
.method public abstract getPrefersLargeTitles()Z
.end method

.method public abstract getStyle()Lcom/apple/mediaservices/amskit/webcontainers/INavigationBar$Style;
.end method

.method public abstract getTitle()Ljava/lang/String;
.end method

.method public abstract isHidden()Z
.end method

.method public abstract isVisualEffectViewHidden()Z
.end method

.method public abstract setBackAction(Loi/a;)V
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation
.end method

.method public abstract setHidden(Z)V
.end method

.method public abstract setPrefersLargeTitles(Z)V
.end method

.method public abstract setStyle(Lcom/apple/mediaservices/amskit/webcontainers/INavigationBar$Style;)V
.end method

.method public abstract setTitle(Ljava/lang/String;)V
.end method

.method public abstract setVisualEffectViewHidden(Z)V
.end method

.method public abstract swapTo(Lcom/apple/mediaservices/amskit/webcontainers/ViewAnimation;)V
.end method

.method public abstract updateLeftBarButtonItems(Ljava/util/List;)V
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "+",
            "Lcom/apple/mediaservices/amskit/webcontainers/IBarButtonItem;",
            ">;)V"
        }
    .end annotation
.end method

.method public abstract updateRightBarButtonItems(Ljava/util/List;)V
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "+",
            "Lcom/apple/mediaservices/amskit/webcontainers/IBarButtonItem;",
            ">;)V"
        }
    .end annotation
.end method
