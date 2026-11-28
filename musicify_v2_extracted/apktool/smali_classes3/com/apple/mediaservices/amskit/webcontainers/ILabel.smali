.class public interface abstract Lcom/apple/mediaservices/amskit/webcontainers/ILabel;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/apple/mediaservices/amskit/webcontainers/IControl;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/mediaservices/amskit/webcontainers/ILabel$TextAlignment;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0006\u0008f\u0018\u00002\u00020\u0001:\u0001\u000eR\u0018\u0010\u0002\u001a\u00020\u0003X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008\u0004\u0010\u0005\"\u0004\u0008\u0006\u0010\u0007R\u0018\u0010\u0008\u001a\u00020\tX\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008\n\u0010\u000b\"\u0004\u0008\u000c\u0010\r\u00f8\u0001\u0000\u0082\u0002\u0006\n\u0004\u0008!0\u0001\u00a8\u0006\u000f\u00c0\u0006\u0001"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/webcontainers/ILabel;",
        "Lcom/apple/mediaservices/amskit/webcontainers/IControl;",
        "text",
        "",
        "getText",
        "()Ljava/lang/String;",
        "setText",
        "(Ljava/lang/String;)V",
        "textAlignment",
        "Lcom/apple/mediaservices/amskit/webcontainers/ILabel$TextAlignment;",
        "getTextAlignment",
        "()Lcom/apple/mediaservices/amskit/webcontainers/ILabel$TextAlignment;",
        "setTextAlignment",
        "(Lcom/apple/mediaservices/amskit/webcontainers/ILabel$TextAlignment;)V",
        "TextAlignment",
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
.method public abstract getText()Ljava/lang/String;
.end method

.method public abstract getTextAlignment()Lcom/apple/mediaservices/amskit/webcontainers/ILabel$TextAlignment;
.end method

.method public abstract setText(Ljava/lang/String;)V
.end method

.method public abstract setTextAlignment(Lcom/apple/mediaservices/amskit/webcontainers/ILabel$TextAlignment;)V
.end method
