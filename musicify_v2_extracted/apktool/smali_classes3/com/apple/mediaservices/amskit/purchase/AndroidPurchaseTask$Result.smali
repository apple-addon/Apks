.class public final Lcom/apple/mediaservices/amskit/purchase/AndroidPurchaseTask$Result;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/mediaservices/amskit/purchase/AndroidPurchaseTask;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Result"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u0018\u00002\u00020\u0001B\u0013\u0008\u0000\u0012\u0008\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0004\u0008\u0004\u0010\u0005R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0006\u0010\u0007\u00a8\u0006\u0008"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/purchase/AndroidPurchaseTask$Result;",
        "",
        "account",
        "Lcom/apple/mediaservices/amskit/accounts/MediaAccount;",
        "<init>",
        "(Lcom/apple/mediaservices/amskit/accounts/MediaAccount;)V",
        "getAccount",
        "()Lcom/apple/mediaservices/amskit/accounts/MediaAccount;",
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
.field private final account:Lcom/apple/mediaservices/amskit/accounts/MediaAccount;


# direct methods
.method public constructor <init>(Lcom/apple/mediaservices/amskit/accounts/MediaAccount;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/mediaservices/amskit/purchase/AndroidPurchaseTask$Result;->account:Lcom/apple/mediaservices/amskit/accounts/MediaAccount;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final getAccount()Lcom/apple/mediaservices/amskit/accounts/MediaAccount;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/purchase/AndroidPurchaseTask$Result;->account:Lcom/apple/mediaservices/amskit/accounts/MediaAccount;

    .line 2
    .line 3
    return-object p0
.end method
