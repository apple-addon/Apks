.class public final Lru/rustore/sdk/pay/model/RuStorePaymentException$ProductPurchaseException;
.super Lru/rustore/sdk/pay/model/RuStorePaymentException;
.source "_"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lru/rustore/sdk/pay/model/RuStorePaymentException;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "ProductPurchaseException"
.end annotation


# instance fields
.field private final cause:Ljava/lang/Throwable;

.field private final invoiceId:Lru/rustore/sdk/pay/model/InvoiceId;

.field private final orderId:Lru/rustore/sdk/pay/model/OrderId;

.field private final productId:Lru/rustore/sdk/pay/model/ProductId;

.field private final productType:Lru/rustore/sdk/pay/model/ProductType;

.field private final purchaseId:Lru/rustore/sdk/pay/model/PurchaseId;

.field private final purchaseType:Lru/rustore/sdk/pay/model/PurchaseType;

.field private final quantity:Lru/rustore/sdk/pay/model/Quantity;

.field private final sandbox:Ljava/lang/Boolean;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/pay/model/OrderId;Lru/rustore/sdk/pay/model/PurchaseId;Lru/rustore/sdk/pay/model/ProductId;Lru/rustore/sdk/pay/model/InvoiceId;Lru/rustore/sdk/pay/model/Quantity;Lru/rustore/sdk/pay/model/PurchaseType;Ljava/lang/Boolean;Lru/rustore/sdk/pay/model/ProductType;Ljava/lang/Throwable;)V
    .locals 2

    .line 1
    const-string v0, "cause"

    .line 2
    .line 3
    invoke-static {p9, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "Error purchase product"

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    invoke-direct {p0, v0, p9, v1}, Lru/rustore/sdk/pay/model/RuStorePaymentException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 10
    .line 11
    .line 12
    iput-object p1, p0, Lru/rustore/sdk/pay/model/RuStorePaymentException$ProductPurchaseException;->orderId:Lru/rustore/sdk/pay/model/OrderId;

    .line 13
    .line 14
    iput-object p2, p0, Lru/rustore/sdk/pay/model/RuStorePaymentException$ProductPurchaseException;->purchaseId:Lru/rustore/sdk/pay/model/PurchaseId;

    .line 15
    .line 16
    iput-object p3, p0, Lru/rustore/sdk/pay/model/RuStorePaymentException$ProductPurchaseException;->productId:Lru/rustore/sdk/pay/model/ProductId;

    .line 17
    .line 18
    iput-object p4, p0, Lru/rustore/sdk/pay/model/RuStorePaymentException$ProductPurchaseException;->invoiceId:Lru/rustore/sdk/pay/model/InvoiceId;

    .line 19
    .line 20
    iput-object p5, p0, Lru/rustore/sdk/pay/model/RuStorePaymentException$ProductPurchaseException;->quantity:Lru/rustore/sdk/pay/model/Quantity;

    .line 21
    .line 22
    iput-object p6, p0, Lru/rustore/sdk/pay/model/RuStorePaymentException$ProductPurchaseException;->purchaseType:Lru/rustore/sdk/pay/model/PurchaseType;

    .line 23
    .line 24
    iput-object p7, p0, Lru/rustore/sdk/pay/model/RuStorePaymentException$ProductPurchaseException;->sandbox:Ljava/lang/Boolean;

    .line 25
    .line 26
    iput-object p8, p0, Lru/rustore/sdk/pay/model/RuStorePaymentException$ProductPurchaseException;->productType:Lru/rustore/sdk/pay/model/ProductType;

    .line 27
    .line 28
    iput-object p9, p0, Lru/rustore/sdk/pay/model/RuStorePaymentException$ProductPurchaseException;->cause:Ljava/lang/Throwable;

    .line 29
    .line 30
    return-void
.end method


# virtual methods
.method public equals(Ljava/lang/Object;)Z
    .locals 0

    .line 1
    instance-of p1, p1, Lru/rustore/sdk/pay/model/RuStorePaymentException$ProductPurchaseException;

    .line 2
    .line 3
    return p1
.end method

.method public getCause()Ljava/lang/Throwable;
    .locals 1

    .line 1
    iget-object v0, p0, Lru/rustore/sdk/pay/model/RuStorePaymentException$ProductPurchaseException;->cause:Ljava/lang/Throwable;

    .line 2
    .line 3
    return-object v0
.end method

.method public final getInvoiceId()Lru/rustore/sdk/pay/model/InvoiceId;
    .locals 1

    .line 1
    iget-object v0, p0, Lru/rustore/sdk/pay/model/RuStorePaymentException$ProductPurchaseException;->invoiceId:Lru/rustore/sdk/pay/model/InvoiceId;

    .line 2
    .line 3
    return-object v0
.end method

.method public final getOrderId()Lru/rustore/sdk/pay/model/OrderId;
    .locals 1

    .line 1
    iget-object v0, p0, Lru/rustore/sdk/pay/model/RuStorePaymentException$ProductPurchaseException;->orderId:Lru/rustore/sdk/pay/model/OrderId;

    .line 2
    .line 3
    return-object v0
.end method

.method public final getProductId()Lru/rustore/sdk/pay/model/ProductId;
    .locals 1

    .line 1
    iget-object v0, p0, Lru/rustore/sdk/pay/model/RuStorePaymentException$ProductPurchaseException;->productId:Lru/rustore/sdk/pay/model/ProductId;

    .line 2
    .line 3
    return-object v0
.end method

.method public final getProductType()Lru/rustore/sdk/pay/model/ProductType;
    .locals 1

    .line 1
    iget-object v0, p0, Lru/rustore/sdk/pay/model/RuStorePaymentException$ProductPurchaseException;->productType:Lru/rustore/sdk/pay/model/ProductType;

    .line 2
    .line 3
    return-object v0
.end method

.method public final getPurchaseId()Lru/rustore/sdk/pay/model/PurchaseId;
    .locals 1

    .line 1
    iget-object v0, p0, Lru/rustore/sdk/pay/model/RuStorePaymentException$ProductPurchaseException;->purchaseId:Lru/rustore/sdk/pay/model/PurchaseId;

    .line 2
    .line 3
    return-object v0
.end method

.method public final getPurchaseType()Lru/rustore/sdk/pay/model/PurchaseType;
    .locals 1

    .line 1
    iget-object v0, p0, Lru/rustore/sdk/pay/model/RuStorePaymentException$ProductPurchaseException;->purchaseType:Lru/rustore/sdk/pay/model/PurchaseType;

    .line 2
    .line 3
    return-object v0
.end method

.method public final getQuantity()Lru/rustore/sdk/pay/model/Quantity;
    .locals 1

    .line 1
    iget-object v0, p0, Lru/rustore/sdk/pay/model/RuStorePaymentException$ProductPurchaseException;->quantity:Lru/rustore/sdk/pay/model/Quantity;

    .line 2
    .line 3
    return-object v0
.end method

.method public final getSandbox()Ljava/lang/Boolean;
    .locals 1

    .line 1
    iget-object v0, p0, Lru/rustore/sdk/pay/model/RuStorePaymentException$ProductPurchaseException;->sandbox:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-object v0
.end method

.method public hashCode()I
    .locals 1

    .line 1
    const-class v0, Lru/rustore/sdk/pay/model/RuStorePaymentException$ProductPurchaseException;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method
