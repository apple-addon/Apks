.class public final Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError;
.super Ljava/lang/Exception;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError$ErrorCode;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\u0008\u000e\u0008\u0001\u0018\u00002\u00060\u0001j\u0002`\u0002:\u0001\u0014B1\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\u0008\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\u0008\u0002\u0010\u0008\u001a\u0004\u0018\u00010\u0007\u0012\u0008\u0008\u0002\u0010\t\u001a\u00020\u0005\u00a2\u0006\u0004\u0008\n\u0010\u000bJ\u000f\u0010\u000c\u001a\u00020\u0005H\u0007\u00a2\u0006\u0004\u0008\u000c\u0010\rR\u0017\u0010\u0004\u001a\u00020\u00038\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0004\u0010\u000e\u001a\u0004\u0008\u000f\u0010\u0010R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0006\u0010\u0011\u001a\u0004\u0008\u0012\u0010\u0013\u00a8\u0006\u0015"
    }
    d2 = {
        "Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError;",
        "Ljava/lang/Exception;",
        "Lkotlin/Exception;",
        "Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError$ErrorCode;",
        "errorCode",
        "",
        "carrierName",
        "",
        "e",
        "message",
        "<init>",
        "(Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError$ErrorCode;Ljava/lang/String;Ljava/lang/Throwable;Ljava/lang/String;)V",
        "getLocalizedErrorMessage",
        "(Lz0/n;I)Ljava/lang/String;",
        "Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError$ErrorCode;",
        "getErrorCode",
        "()Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError$ErrorCode;",
        "Ljava/lang/String;",
        "getCarrierName",
        "()Ljava/lang/String;",
        "ErrorCode",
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
.field private final carrierName:Ljava/lang/String;

.field private final errorCode:Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError$ErrorCode;


# direct methods
.method public constructor <init>(Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError$ErrorCode;Ljava/lang/String;Ljava/lang/Throwable;Ljava/lang/String;)V
    .locals 1

    const-string v0, "errorCode"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "message"

    invoke-static {p4, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 3
    invoke-direct {p0, p4, p3}, Ljava/lang/Exception;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 4
    iput-object p1, p0, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError;->errorCode:Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError$ErrorCode;

    .line 5
    iput-object p2, p0, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError;->carrierName:Ljava/lang/String;

    return-void
.end method

.method public synthetic constructor <init>(Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError$ErrorCode;Ljava/lang/String;Ljava/lang/Throwable;Ljava/lang/String;ILkotlin/jvm/internal/g;)V
    .locals 1

    and-int/lit8 p6, p5, 0x2

    const/4 v0, 0x0

    if-eqz p6, :cond_0

    move-object p2, v0

    :cond_0
    and-int/lit8 p6, p5, 0x4

    if-eqz p6, :cond_1

    move-object p3, v0

    :cond_1
    and-int/lit8 p5, p5, 0x8

    if-eqz p5, :cond_2

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p4

    .line 2
    :cond_2
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError;-><init>(Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError$ErrorCode;Ljava/lang/String;Ljava/lang/Throwable;Ljava/lang/String;)V

    return-void
.end method


# virtual methods
.method public final getCarrierName()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError;->carrierName:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getErrorCode()Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError$ErrorCode;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError;->errorCode:Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError$ErrorCode;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getLocalizedErrorMessage(Lz0/n;I)Ljava/lang/String;
    .locals 1

    .line 1
    const p2, -0x37efd3bb

    .line 2
    .line 3
    .line 4
    invoke-interface {p1, p2}, Lz0/n;->P(I)V

    .line 5
    .line 6
    .line 7
    iget-object p2, p0, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError;->errorCode:Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError$ErrorCode;

    .line 8
    .line 9
    sget-object v0, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->b:Lz0/E1;

    .line 10
    .line 11
    invoke-interface {p1, v0}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    check-cast v0, Landroid/content/Context;

    .line 16
    .line 17
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError;->carrierName:Ljava/lang/String;

    .line 18
    .line 19
    invoke-virtual {p2, v0, p0}, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError$ErrorCode;->getLocalizedErrorMessage$AMSUIKit_release(Landroid/content/Context;Ljava/lang/String;)Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    invoke-interface {p1}, Lz0/n;->J()V

    .line 24
    .line 25
    .line 26
    return-object p0
.end method
