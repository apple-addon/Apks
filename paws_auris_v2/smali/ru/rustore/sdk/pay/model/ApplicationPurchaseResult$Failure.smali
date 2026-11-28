.class public final Lru/rustore/sdk/pay/model/ApplicationPurchaseResult$Failure;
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
    name = "Failure"
.end annotation


# instance fields
.field private final cause:Ljava/lang/Throwable;

.field private final invoiceId:Lru/rustore/sdk/pay/model/InvoiceId;

.field private final purchaseId:Lru/rustore/sdk/pay/model/PurchaseId;

.field private final purchaseType:Lru/rustore/sdk/pay/model/PurchaseType;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/pay/model/PurchaseId;Lru/rustore/sdk/pay/model/InvoiceId;Lru/rustore/sdk/pay/model/PurchaseType;Ljava/lang/Throwable;)V
    .locals 1

    .line 1
    const-string v0, "cause"

    .line 2
    .line 3
    invoke-static {p4, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Lru/rustore/sdk/pay/model/ApplicationPurchaseResult$Failure;->purchaseId:Lru/rustore/sdk/pay/model/PurchaseId;

    .line 10
    .line 11
    iput-object p2, p0, Lru/rustore/sdk/pay/model/ApplicationPurchaseResult$Failure;->invoiceId:Lru/rustore/sdk/pay/model/InvoiceId;

    .line 12
    .line 13
    iput-object p3, p0, Lru/rustore/sdk/pay/model/ApplicationPurchaseResult$Failure;->purchaseType:Lru/rustore/sdk/pay/model/PurchaseType;

    .line 14
    .line 15
    iput-object p4, p0, Lru/rustore/sdk/pay/model/ApplicationPurchaseResult$Failure;->cause:Ljava/lang/Throwable;

    .line 16
    .line 17
    return-void
.end method


# virtual methods
.method public final getCause()Ljava/lang/Throwable;
    .locals 1

    .line 1
    iget-object v0, p0, Lru/rustore/sdk/pay/model/ApplicationPurchaseResult$Failure;->cause:Ljava/lang/Throwable;

    .line 2
    .line 3
    return-object v0
.end method

.method public final getInvoiceId()Lru/rustore/sdk/pay/model/InvoiceId;
    .locals 1

    .line 1
    iget-object v0, p0, Lru/rustore/sdk/pay/model/ApplicationPurchaseResult$Failure;->invoiceId:Lru/rustore/sdk/pay/model/InvoiceId;

    .line 2
    .line 3
    return-object v0
.end method

.method public final getPurchaseId()Lru/rustore/sdk/pay/model/PurchaseId;
    .locals 1

    .line 1
    iget-object v0, p0, Lru/rustore/sdk/pay/model/ApplicationPurchaseResult$Failure;->purchaseId:Lru/rustore/sdk/pay/model/PurchaseId;

    .line 2
    .line 3
    return-object v0
.end method

.method public final getPurchaseType()Lru/rustore/sdk/pay/model/PurchaseType;
    .locals 1

    .line 1
    iget-object v0, p0, Lru/rustore/sdk/pay/model/ApplicationPurchaseResult$Failure;->purchaseType:Lru/rustore/sdk/pay/model/PurchaseType;

    .line 2
    .line 3
    return-object v0
.end method
