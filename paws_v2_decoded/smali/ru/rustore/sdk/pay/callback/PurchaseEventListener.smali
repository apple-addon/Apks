.class public interface abstract Lru/rustore/sdk/pay/callback/PurchaseEventListener;
.super Ljava/lang/Object;
.source "_"


# virtual methods
.method public abstract onPaymentCompleted(Lru/rustore/sdk/pay/model/PurchaseId;Lru/rustore/sdk/pay/model/InvoiceId;)V
.end method

.method public abstract onPaymentFailed(Lru/rustore/sdk/pay/model/PurchaseId;Lru/rustore/sdk/pay/model/InvoiceId;)V
.end method

.method public abstract onPaymentStarted(Lru/rustore/sdk/pay/model/PurchaseId;Lru/rustore/sdk/pay/model/InvoiceId;)V
.end method

.method public abstract onPurchaseCancelled(Lru/rustore/sdk/pay/model/PurchaseId;Lru/rustore/sdk/pay/model/InvoiceId;)V
.end method

.method public abstract onPurchaseCreated(Lru/rustore/sdk/pay/model/PurchaseId;Lru/rustore/sdk/pay/model/InvoiceId;)V
.end method
