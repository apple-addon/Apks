.class public final Lcom/apple/android/music/commerce/model/AMPurchase$PurchaseResult;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/commerce/model/AMPurchase;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "PurchaseResult"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0010\u0008\n\u0002\u0008\u0006\n\u0002\u0010\u000b\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0005\u0010\u0006\u001a\u0004\u0008\u0007\u0010\u0008\"\u0004\u0008\t\u0010\nR*\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000c\u0018\u00010\u000b8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\r\u0010\u000e\u001a\u0004\u0008\u000f\u0010\u0010\"\u0004\u0008\u0011\u0010\u0012R$\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0014\u0010\u0015\u001a\u0004\u0008\u0016\u0010\u0017\"\u0004\u0008\u0018\u0010\u0019R\"\u0010\u001b\u001a\u00020\u001a8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u001b\u0010\u001c\u001a\u0004\u0008\u001b\u0010\u001d\"\u0004\u0008\u001e\u0010\u001fR*\u0010!\u001a\n\u0012\u0004\u0012\u00020 \u0018\u00010\u000b8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008!\u0010\u000e\u001a\u0004\u0008\"\u0010\u0010\"\u0004\u0008#\u0010\u0012\u00a8\u0006$"
    }
    d2 = {
        "Lcom/apple/android/music/commerce/model/AMPurchase$PurchaseResult;",
        "",
        "<init>",
        "()V",
        "Lcom/apple/android/music/commerce/model/AMBillingResult;",
        "billingResult",
        "Lcom/apple/android/music/commerce/model/AMBillingResult;",
        "getBillingResult",
        "()Lcom/apple/android/music/commerce/model/AMBillingResult;",
        "setBillingResult",
        "(Lcom/apple/android/music/commerce/model/AMBillingResult;)V",
        "",
        "Lcom/apple/android/music/commerce/model/AMPurchase;",
        "purchaseList",
        "Ljava/util/List;",
        "getPurchaseList",
        "()Ljava/util/List;",
        "setPurchaseList",
        "(Ljava/util/List;)V",
        "",
        "responseCode",
        "Ljava/lang/Integer;",
        "getResponseCode",
        "()Ljava/lang/Integer;",
        "setResponseCode",
        "(Ljava/lang/Integer;)V",
        "",
        "isPurchaseHistory",
        "Z",
        "()Z",
        "setPurchaseHistory",
        "(Z)V",
        "Ls6/l;",
        "purchaseHistoryRecordList",
        "getPurchaseHistoryRecordList",
        "setPurchaseHistoryRecordList",
        "SV_MediaApi_release"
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
.field private billingResult:Lcom/apple/android/music/commerce/model/AMBillingResult;

.field private isPurchaseHistory:Z

.field private purchaseHistoryRecordList:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "+",
            "Ls6/l;",
            ">;"
        }
    .end annotation
.end field

.field private purchaseList:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/apple/android/music/commerce/model/AMPurchase;",
            ">;"
        }
    .end annotation
.end field

.field private responseCode:Ljava/lang/Integer;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final getBillingResult()Lcom/apple/android/music/commerce/model/AMBillingResult;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/commerce/model/AMPurchase$PurchaseResult;->billingResult:Lcom/apple/android/music/commerce/model/AMBillingResult;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getPurchaseHistoryRecordList()Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ls6/l;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/commerce/model/AMPurchase$PurchaseResult;->purchaseHistoryRecordList:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getPurchaseList()Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/apple/android/music/commerce/model/AMPurchase;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/commerce/model/AMPurchase$PurchaseResult;->purchaseList:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getResponseCode()Ljava/lang/Integer;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/commerce/model/AMPurchase$PurchaseResult;->responseCode:Ljava/lang/Integer;

    .line 2
    .line 3
    return-object p0
.end method

.method public final isPurchaseHistory()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/commerce/model/AMPurchase$PurchaseResult;->isPurchaseHistory:Z

    .line 2
    .line 3
    return p0
.end method

.method public final setBillingResult(Lcom/apple/android/music/commerce/model/AMBillingResult;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/commerce/model/AMPurchase$PurchaseResult;->billingResult:Lcom/apple/android/music/commerce/model/AMBillingResult;

    .line 2
    .line 3
    return-void
.end method

.method public final setPurchaseHistory(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/commerce/model/AMPurchase$PurchaseResult;->isPurchaseHistory:Z

    .line 2
    .line 3
    return-void
.end method

.method public final setPurchaseHistoryRecordList(Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "+",
            "Ls6/l;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/commerce/model/AMPurchase$PurchaseResult;->purchaseHistoryRecordList:Ljava/util/List;

    .line 2
    .line 3
    return-void
.end method

.method public final setPurchaseList(Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/apple/android/music/commerce/model/AMPurchase;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/commerce/model/AMPurchase$PurchaseResult;->purchaseList:Ljava/util/List;

    .line 2
    .line 3
    return-void
.end method

.method public final setResponseCode(Ljava/lang/Integer;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/commerce/model/AMPurchase$PurchaseResult;->responseCode:Ljava/lang/Integer;

    .line 2
    .line 3
    return-void
.end method
