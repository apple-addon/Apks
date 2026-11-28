.class public final Lru/rustore/sdk/pay/internal/fj;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public final a:Lru/rustore/sdk/pay/internal/g7;

.field public final b:Lru/rustore/sdk/pay/internal/v;

.field public final c:Lru/rustore/sdk/pay/internal/xc;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/pay/internal/g7;Lru/rustore/sdk/pay/internal/v;Lru/rustore/sdk/pay/internal/xc;)V
    .locals 1

    .line 1
    const-string v0, "generalAnalyticsParametersFactory"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "analyticsSender"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "paymentTypeRepository"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 17
    .line 18
    .line 19
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/fj;->a:Lru/rustore/sdk/pay/internal/g7;

    .line 20
    .line 21
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/fj;->b:Lru/rustore/sdk/pay/internal/v;

    .line 22
    .line 23
    iput-object p3, p0, Lru/rustore/sdk/pay/internal/fj;->c:Lru/rustore/sdk/pay/internal/xc;

    .line 24
    .line 25
    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/String;Lru/rustore/sdk/pay/internal/b5;Lru/rustore/sdk/pay/internal/t;Lru/rustore/sdk/pay/model/InvoiceId;Lru/rustore/sdk/pay/model/PurchaseId;Lru/rustore/sdk/pay/model/OrderId;Lru/rustore/sdk/pay/model/Price;Lru/rustore/sdk/pay/model/Price;)V
    .locals 3

    .line 1
    new-instance v0, Lkotlin/collections/builders/MapBuilder;

    invoke-direct {v0}, Lkotlin/collections/builders/MapBuilder;-><init>()V

    .line 2
    iget-object v1, p0, Lru/rustore/sdk/pay/internal/fj;->a:Lru/rustore/sdk/pay/internal/g7;

    invoke-virtual {v1}, Lru/rustore/sdk/pay/internal/g7;->a()Ljava/util/Map;

    move-result-object v1

    .line 3
    invoke-virtual {v0, v1}, Lkotlin/collections/builders/MapBuilder;->putAll(Ljava/util/Map;)V

    .line 4
    iget-object v1, p0, Lru/rustore/sdk/pay/internal/fj;->a:Lru/rustore/sdk/pay/internal/g7;

    invoke-virtual {v1}, Lru/rustore/sdk/pay/internal/g7;->c()Ljava/util/Map;

    move-result-object v1

    invoke-virtual {v0, v1}, Lkotlin/collections/builders/MapBuilder;->putAll(Ljava/util/Map;)V

    .line 5
    iget-object v1, p0, Lru/rustore/sdk/pay/internal/fj;->a:Lru/rustore/sdk/pay/internal/g7;

    invoke-virtual {v1}, Lru/rustore/sdk/pay/internal/g7;->b()Ljava/util/Map;

    move-result-object v1

    invoke-virtual {v0, v1}, Lkotlin/collections/builders/MapBuilder;->putAll(Ljava/util/Map;)V

    .line 6
    iget-object p3, p3, Lru/rustore/sdk/pay/internal/t;->a:Ljava/lang/String;

    .line 7
    const-string v1, "rustore_payment"

    const-string v2, "invoiceId"

    invoke-static {v0, v1, p3, p4, v2}, Lru/rustore/sdk/pay/internal/rf;->a(Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Lru/rustore/sdk/pay/model/InvoiceId;Ljava/lang/String;)V

    .line 8
    invoke-virtual {p5}, Lru/rustore/sdk/pay/model/PurchaseId;->getValue()Ljava/lang/String;

    move-result-object p3

    const-string p4, "purchaseId"

    invoke-virtual {v0, p4, p3}, Lkotlin/collections/builders/MapBuilder;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 9
    invoke-virtual {p7}, Lru/rustore/sdk/pay/model/Price;->getValue()I

    move-result p3

    invoke-static {p3}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object p3

    const-string p4, "invoice_amount_current"

    invoke-virtual {v0, p4, p3}, Lkotlin/collections/builders/MapBuilder;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    invoke-virtual {p8}, Lru/rustore/sdk/pay/model/Price;->getValue()I

    move-result p3

    invoke-static {p3}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object p3

    const-string p4, "invoice_order_amount"

    invoke-virtual {v0, p4, p3}, Lkotlin/collections/builders/MapBuilder;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    if-eqz p1, :cond_0

    .line 11
    const-string p3, "id_coupon"

    invoke-virtual {v0, p3, p1}, Lkotlin/collections/builders/MapBuilder;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/String;

    :cond_0
    if-eqz p2, :cond_1

    .line 12
    invoke-static {p2}, Lru/rustore/sdk/pay/internal/s;->a(Lru/rustore/sdk/pay/internal/b5;)Ljava/lang/String;

    move-result-object p1

    const-string p2, "coupon_type"

    invoke-virtual {v0, p2, p1}, Lkotlin/collections/builders/MapBuilder;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/String;

    :cond_1
    if-eqz p6, :cond_2

    .line 13
    invoke-virtual {p6}, Lru/rustore/sdk/pay/model/OrderId;->getValue()Ljava/lang/String;

    move-result-object p1

    const-string p2, "orderId"

    invoke-virtual {v0, p2, p1}, Lkotlin/collections/builders/MapBuilder;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/String;

    .line 14
    :cond_2
    iget-object p1, p0, Lru/rustore/sdk/pay/internal/fj;->c:Lru/rustore/sdk/pay/internal/xc;

    .line 15
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/xc;->a:Lru/rustore/sdk/pay/internal/wc;

    .line 16
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/wc;->a:Lru/rustore/sdk/pay/internal/vc;

    .line 17
    instance-of p2, p1, Lru/rustore/sdk/pay/internal/vc$c;

    if-eqz p2, :cond_3

    const-string p1, "new_card"

    goto :goto_0

    .line 18
    :cond_3
    instance-of p2, p1, Lru/rustore/sdk/pay/internal/vc$f;

    if-eqz p2, :cond_4

    const-string p1, "sbp"

    goto :goto_0

    .line 19
    :cond_4
    instance-of p2, p1, Lru/rustore/sdk/pay/internal/vc$g;

    if-eqz p2, :cond_5

    const-string p1, "sbp_binding"

    goto :goto_0

    .line 20
    :cond_5
    instance-of p2, p1, Lru/rustore/sdk/pay/internal/vc$d;

    if-eqz p2, :cond_6

    const-string p1, "vk_id"

    goto :goto_0

    .line 21
    :cond_6
    instance-of p2, p1, Lru/rustore/sdk/pay/internal/vc$e;

    if-eqz p2, :cond_7

    const-string p1, "sberpay"

    goto :goto_0

    .line 22
    :cond_7
    instance-of p2, p1, Lru/rustore/sdk/pay/internal/vc$b;

    if-eqz p2, :cond_8

    const-string p1, "mobile"

    goto :goto_0

    .line 23
    :cond_8
    instance-of p2, p1, Lru/rustore/sdk/pay/internal/vc$a;

    if-eqz p2, :cond_9

    const-string p1, "erip"

    goto :goto_0

    :cond_9
    if-nez p1, :cond_b

    const/4 p1, 0x0

    :goto_0
    if-eqz p1, :cond_a

    .line 24
    const-string p2, "method_type"

    invoke-virtual {v0, p2, p1}, Lkotlin/collections/builders/MapBuilder;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 25
    :cond_a
    invoke-virtual {v0}, Lkotlin/collections/builders/MapBuilder;->build()Lkotlin/collections/builders/MapBuilder;

    move-result-object p1

    .line 26
    iget-object p2, p0, Lru/rustore/sdk/pay/internal/fj;->b:Lru/rustore/sdk/pay/internal/v;

    const-string p3, "paySheetPaymentSuccess"

    invoke-virtual {p2, p3, p1}, Lru/rustore/sdk/pay/internal/v;->a(Ljava/lang/String;Ljava/util/Map;)V

    return-void

    .line 27
    :cond_b
    new-instance p1, Lׅ/zm;

    .line 28
    invoke-direct {p1}, Ljava/lang/RuntimeException;-><init>()V

    .line 29
    throw p1
.end method

.method public final a(Lru/rustore/sdk/pay/internal/t;Lru/rustore/sdk/pay/model/InvoiceId;Lru/rustore/sdk/pay/model/PurchaseId;)V
    .locals 2

    .line 30
    new-instance v0, Lkotlin/collections/builders/MapBuilder;

    invoke-direct {v0}, Lkotlin/collections/builders/MapBuilder;-><init>()V

    .line 31
    iget-object v1, p0, Lru/rustore/sdk/pay/internal/fj;->a:Lru/rustore/sdk/pay/internal/g7;

    invoke-virtual {v1}, Lru/rustore/sdk/pay/internal/g7;->a()Ljava/util/Map;

    move-result-object v1

    .line 32
    invoke-virtual {v0, v1}, Lkotlin/collections/builders/MapBuilder;->putAll(Ljava/util/Map;)V

    if-eqz p1, :cond_0

    .line 33
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/t;->a:Ljava/lang/String;

    .line 34
    const-string v1, "rustore_payment"

    invoke-virtual {v0, v1, p1}, Lkotlin/collections/builders/MapBuilder;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/String;

    :cond_0
    if-eqz p2, :cond_1

    .line 35
    invoke-virtual {p2}, Lru/rustore/sdk/pay/model/InvoiceId;->getValue()Ljava/lang/String;

    move-result-object p1

    const-string p2, "invoiceId"

    invoke-virtual {v0, p2, p1}, Lkotlin/collections/builders/MapBuilder;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/String;

    :cond_1
    if-eqz p3, :cond_2

    .line 36
    invoke-virtual {p3}, Lru/rustore/sdk/pay/model/PurchaseId;->getValue()Ljava/lang/String;

    move-result-object p1

    const-string p2, "purchaseId"

    invoke-virtual {v0, p2, p1}, Lkotlin/collections/builders/MapBuilder;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 37
    :cond_2
    invoke-virtual {v0}, Lkotlin/collections/builders/MapBuilder;->build()Lkotlin/collections/builders/MapBuilder;

    move-result-object p1

    .line 38
    iget-object p2, p0, Lru/rustore/sdk/pay/internal/fj;->b:Lru/rustore/sdk/pay/internal/v;

    const-string p3, "paySheetAccount.click"

    invoke-virtual {p2, p3, p1}, Lru/rustore/sdk/pay/internal/v;->a(Ljava/lang/String;Ljava/util/Map;)V

    return-void
.end method

.method public final a(Lru/rustore/sdk/pay/internal/t;Lru/rustore/sdk/pay/model/InvoiceId;Lru/rustore/sdk/pay/model/PurchaseId;Ljava/lang/String;Ljava/lang/String;)V
    .locals 2

    const-string v0, "errorType"

    invoke-static {p5, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 39
    new-instance v0, Lkotlin/collections/builders/MapBuilder;

    invoke-direct {v0}, Lkotlin/collections/builders/MapBuilder;-><init>()V

    .line 40
    iget-object v1, p0, Lru/rustore/sdk/pay/internal/fj;->a:Lru/rustore/sdk/pay/internal/g7;

    invoke-virtual {v1}, Lru/rustore/sdk/pay/internal/g7;->a()Ljava/util/Map;

    move-result-object v1

    .line 41
    invoke-virtual {v0, v1}, Lkotlin/collections/builders/MapBuilder;->putAll(Ljava/util/Map;)V

    .line 42
    iget-object v1, p0, Lru/rustore/sdk/pay/internal/fj;->a:Lru/rustore/sdk/pay/internal/g7;

    invoke-virtual {v1}, Lru/rustore/sdk/pay/internal/g7;->c()Ljava/util/Map;

    move-result-object v1

    invoke-virtual {v0, v1}, Lkotlin/collections/builders/MapBuilder;->putAll(Ljava/util/Map;)V

    .line 43
    iget-object v1, p0, Lru/rustore/sdk/pay/internal/fj;->a:Lru/rustore/sdk/pay/internal/g7;

    invoke-virtual {v1}, Lru/rustore/sdk/pay/internal/g7;->b()Ljava/util/Map;

    move-result-object v1

    invoke-virtual {v0, v1}, Lkotlin/collections/builders/MapBuilder;->putAll(Ljava/util/Map;)V

    if-nez p4, :cond_0

    .line 44
    const-string p4, ""

    :cond_0
    const-string v1, "error_message"

    invoke-virtual {v0, v1, p4}, Lkotlin/collections/builders/MapBuilder;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 45
    const-string p4, "error_type"

    invoke-virtual {v0, p4, p5}, Lkotlin/collections/builders/MapBuilder;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    if-eqz p1, :cond_1

    .line 46
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/t;->a:Ljava/lang/String;

    if-eqz p1, :cond_1

    .line 47
    const-string p4, "rustore_payment"

    invoke-virtual {v0, p4, p1}, Lkotlin/collections/builders/MapBuilder;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/String;

    :cond_1
    if-eqz p2, :cond_2

    .line 48
    invoke-virtual {p2}, Lru/rustore/sdk/pay/model/InvoiceId;->getValue()Ljava/lang/String;

    move-result-object p1

    if-eqz p1, :cond_2

    const-string p2, "invoiceId"

    invoke-virtual {v0, p2, p1}, Lkotlin/collections/builders/MapBuilder;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/String;

    :cond_2
    if-eqz p3, :cond_3

    .line 49
    invoke-virtual {p3}, Lru/rustore/sdk/pay/model/PurchaseId;->getValue()Ljava/lang/String;

    move-result-object p1

    if-eqz p1, :cond_3

    const-string p2, "purchaseId"

    invoke-virtual {v0, p2, p1}, Lkotlin/collections/builders/MapBuilder;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 50
    :cond_3
    invoke-virtual {v0}, Lkotlin/collections/builders/MapBuilder;->build()Lkotlin/collections/builders/MapBuilder;

    move-result-object p1

    .line 51
    iget-object p2, p0, Lru/rustore/sdk/pay/internal/fj;->b:Lru/rustore/sdk/pay/internal/v;

    const-string p3, "paySheetError"

    invoke-virtual {p2, p3, p1}, Lru/rustore/sdk/pay/internal/v;->a(Ljava/lang/String;Ljava/util/Map;)V

    return-void
.end method

.method public final b(Lru/rustore/sdk/pay/internal/t;Lru/rustore/sdk/pay/model/InvoiceId;Lru/rustore/sdk/pay/model/PurchaseId;)V
    .locals 2

    .line 1
    new-instance v0, Lkotlin/collections/builders/MapBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Lkotlin/collections/builders/MapBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Lru/rustore/sdk/pay/internal/fj;->a:Lru/rustore/sdk/pay/internal/g7;

    .line 7
    .line 8
    invoke-virtual {v1}, Lru/rustore/sdk/pay/internal/g7;->a()Ljava/util/Map;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    invoke-virtual {v0, v1}, Lkotlin/collections/builders/MapBuilder;->putAll(Ljava/util/Map;)V

    .line 13
    .line 14
    .line 15
    if-eqz p1, :cond_0

    .line 16
    .line 17
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/t;->a:Ljava/lang/String;

    .line 18
    .line 19
    if-eqz p1, :cond_0

    .line 20
    .line 21
    const-string v1, "rustore_payment"

    .line 22
    .line 23
    invoke-virtual {v0, v1, p1}, Lkotlin/collections/builders/MapBuilder;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    check-cast p1, Ljava/lang/String;

    .line 28
    .line 29
    :cond_0
    if-eqz p2, :cond_1

    .line 30
    .line 31
    invoke-virtual {p2}, Lru/rustore/sdk/pay/model/InvoiceId;->getValue()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    if-eqz p1, :cond_1

    .line 36
    .line 37
    const-string p2, "invoiceId"

    .line 38
    .line 39
    invoke-virtual {v0, p2, p1}, Lkotlin/collections/builders/MapBuilder;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    check-cast p1, Ljava/lang/String;

    .line 44
    .line 45
    :cond_1
    if-eqz p3, :cond_2

    .line 46
    .line 47
    invoke-virtual {p3}, Lru/rustore/sdk/pay/model/PurchaseId;->getValue()Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    if-eqz p1, :cond_2

    .line 52
    .line 53
    const-string p2, "purchaseId"

    .line 54
    .line 55
    invoke-virtual {v0, p2, p1}, Lkotlin/collections/builders/MapBuilder;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    :cond_2
    invoke-virtual {v0}, Lkotlin/collections/builders/MapBuilder;->build()Lkotlin/collections/builders/MapBuilder;

    .line 59
    .line 60
    .line 61
    move-result-object p1

    .line 62
    iget-object p2, p0, Lru/rustore/sdk/pay/internal/fj;->b:Lru/rustore/sdk/pay/internal/v;

    .line 63
    .line 64
    const-string p3, "PaySheetPaymentAgain"

    .line 65
    .line 66
    invoke-virtual {p2, p3, p1}, Lru/rustore/sdk/pay/internal/v;->a(Ljava/lang/String;Ljava/util/Map;)V

    .line 67
    .line 68
    .line 69
    return-void
.end method
