.class public final Lru/rustore/sdk/pay/model/ApplicationPurchaseResult$Cancelled;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lru/rustore/sdk/pay/model/ApplicationPurchaseResult;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lru/rustore/sdk/pay/model/ApplicationPurchaseResult;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Cancelled"
.end annotation


# instance fields
.field private final purchaseId:Lru/rustore/sdk/pay/model/PurchaseId;

.field private final purchaseType:Lru/rustore/sdk/pay/model/PurchaseType;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/pay/model/PurchaseId;Lru/rustore/sdk/pay/model/PurchaseType;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lru/rustore/sdk/pay/model/ApplicationPurchaseResult$Cancelled;->purchaseId:Lru/rustore/sdk/pay/model/PurchaseId;

    .line 5
    .line 6
    iput-object p2, p0, Lru/rustore/sdk/pay/model/ApplicationPurchaseResult$Cancelled;->purchaseType:Lru/rustore/sdk/pay/model/PurchaseType;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final getPurchaseId()Lru/rustore/sdk/pay/model/PurchaseId;
    .locals 1

    .line 1
    iget-object v0, p0, Lru/rustore/sdk/pay/model/ApplicationPurchaseResult$Cancelled;->purchaseId:Lru/rustore/sdk/pay/model/PurchaseId;

    .line 2
    .line 3
    return-object v0
.end method

.method public final getPurchaseType()Lru/rustore/sdk/pay/model/PurchaseType;
    .locals 1

    .line 1
    iget-object v0, p0, Lru/rustore/sdk/pay/model/ApplicationPurchaseResult$Cancelled;->purchaseType:Lru/rustore/sdk/pay/model/PurchaseType;

    .line 2
    .line 3
    return-object v0
.end method
