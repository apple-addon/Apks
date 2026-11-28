.class public interface abstract Lcom/apple/mediaservices/amskit/webcontainers/IErrorView;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/apple/mediaservices/amskit/webcontainers/IView;


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0010\u000e\n\u0002\u0008\u000c\u0008f\u0018\u00002\u00020\u0001R&\u0010\t\u001a\u000c\u0012\u0004\u0012\u00020\u00030\u0002j\u0002`\u00048&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008\u0005\u0010\u0006\"\u0004\u0008\u0007\u0010\u0008R\u001c\u0010\u000f\u001a\u00020\n8&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008\u000b\u0010\u000c\"\u0004\u0008\r\u0010\u000eR\u001c\u0010\u0012\u001a\u00020\n8&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008\u0010\u0010\u000c\"\u0004\u0008\u0011\u0010\u000eR\u001c\u0010\u0015\u001a\u00020\n8&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008\u0013\u0010\u000c\"\u0004\u0008\u0014\u0010\u000e\u00f8\u0001\u0000\u0082\u0002\u0006\n\u0004\u0008!0\u0001\u00a8\u0006\u0016\u00c0\u0006\u0001"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/webcontainers/IErrorView;",
        "Lcom/apple/mediaservices/amskit/webcontainers/IView;",
        "Lkotlin/Function0;",
        "",
        "Lcom/apple/mediaservices/amskit/webcontainers/ViewAction;",
        "getButtonAction",
        "()Loi/a;",
        "setButtonAction",
        "(Loi/a;)V",
        "buttonAction",
        "",
        "getButtonTitle",
        "()Ljava/lang/String;",
        "setButtonTitle",
        "(Ljava/lang/String;)V",
        "buttonTitle",
        "getMessage",
        "setMessage",
        "message",
        "getTitle",
        "setTitle",
        "title",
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
.method public abstract getButtonAction()Loi/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end method

.method public abstract getButtonTitle()Ljava/lang/String;
.end method

.method public abstract getMessage()Ljava/lang/String;
.end method

.method public abstract getTitle()Ljava/lang/String;
.end method

.method public abstract setButtonAction(Loi/a;)V
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation
.end method

.method public abstract setButtonTitle(Ljava/lang/String;)V
.end method

.method public abstract setMessage(Ljava/lang/String;)V
.end method

.method public abstract setTitle(Ljava/lang/String;)V
.end method
