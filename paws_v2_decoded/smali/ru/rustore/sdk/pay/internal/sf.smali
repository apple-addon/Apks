.class public final Lru/rustore/sdk/pay/internal/sf;
.super Ljava/lang/Object;
.source "_"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lru/rustore/sdk/pay/internal/sf$a;
    }
.end annotation


# instance fields
.field public final a:Lru/rustore/sdk/pay/internal/g7;

.field public final b:Lru/rustore/sdk/pay/internal/v;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/pay/internal/g7;Lru/rustore/sdk/pay/internal/v;)V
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
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/sf;->a:Lru/rustore/sdk/pay/internal/g7;

    .line 15
    .line 16
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/sf;->b:Lru/rustore/sdk/pay/internal/v;

    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/String;Lru/rustore/sdk/pay/internal/t;Lru/rustore/sdk/pay/model/InvoiceId;Lru/rustore/sdk/pay/model/PurchaseId;Ljava/util/ArrayList;Lru/rustore/sdk/pay/internal/b5;)V
    .locals 16

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move-object/from16 v2, p2

    move-object/from16 v3, p3

    move-object/from16 v4, p5

    const-string v5, "analyticsProductType"

    invoke-static {v2, v5}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v5, "invoiceId"

    invoke-static {v3, v5}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v6, "purchaseId"

    move-object/from16 v7, p4

    invoke-static {v7, v6}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v8, "paymentMethods"

    invoke-static {v4, v8}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 64
    invoke-static {v4}, Lkotlin/collections/CollectionsKt;->h(Ljava/util/ArrayList;)Ljava/util/Set;

    move-result-object v9

    .line 65
    sget-object v13, Lru/rustore/sdk/pay/internal/tf;->a:Lru/rustore/sdk/pay/internal/tf;

    const/4 v12, 0x0

    const/16 v14, 0x1f

    const/4 v10, 0x0

    const/4 v11, 0x0

    invoke-static/range {v9 .. v14}, Lkotlin/collections/CollectionsKt;->р(Ljava/util/Collection;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;I)Ljava/lang/String;

    move-result-object v9

    .line 66
    new-instance v10, Ljava/util/ArrayList;

    invoke-direct {v10}, Ljava/util/ArrayList;-><init>()V

    .line 67
    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    move-result v11

    const/4 v12, 0x0

    :cond_0
    :goto_0
    if-ge v12, v11, :cond_1

    invoke-virtual {v4, v12}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v13

    add-int/lit8 v12, v12, 0x1

    check-cast v13, Lru/rustore/sdk/pay/internal/qb;

    .line 68
    instance-of v14, v13, Lru/rustore/sdk/pay/internal/qb$h;

    if-eqz v14, :cond_0

    .line 69
    check-cast v13, Lru/rustore/sdk/pay/internal/qb$h;

    .line 70
    iget-object v13, v13, Lru/rustore/sdk/pay/internal/qb$h;->c:Lru/rustore/sdk/pay/internal/vn;

    .line 71
    iget-object v13, v13, Lru/rustore/sdk/pay/internal/vn;->a:Ljava/lang/String;

    .line 72
    invoke-virtual {v10, v13}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_1
    const/4 v14, 0x0

    const/16 v15, 0x3f

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    .line 73
    invoke-static/range {v10 .. v15}, Lkotlin/collections/CollectionsKt;->р(Ljava/util/Collection;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;I)Ljava/lang/String;

    move-result-object v4

    .line 74
    new-instance v10, Lkotlin/collections/builders/MapBuilder;

    invoke-direct {v10}, Lkotlin/collections/builders/MapBuilder;-><init>()V

    .line 75
    iget-object v11, v0, Lru/rustore/sdk/pay/internal/sf;->a:Lru/rustore/sdk/pay/internal/g7;

    invoke-virtual {v11}, Lru/rustore/sdk/pay/internal/g7;->a()Ljava/util/Map;

    move-result-object v11

    .line 76
    invoke-virtual {v10, v11}, Lkotlin/collections/builders/MapBuilder;->putAll(Ljava/util/Map;)V

    if-eqz v1, :cond_2

    .line 77
    const-string v11, "id_coupon"

    invoke-virtual {v10, v11, v1}, Lkotlin/collections/builders/MapBuilder;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    :cond_2
    if-eqz p6, :cond_3

    .line 78
    invoke-static/range {p6 .. p6}, Lru/rustore/sdk/pay/internal/s;->a(Lru/rustore/sdk/pay/internal/b5;)Ljava/lang/String;

    move-result-object v1

    const-string v11, "coupon_type"

    invoke-virtual {v10, v11, v1}, Lkotlin/collections/builders/MapBuilder;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    .line 79
    :cond_3
    iget-object v1, v2, Lru/rustore/sdk/pay/internal/t;->a:Ljava/lang/String;

    .line 80
    const-string v2, "rustore_payment"

    invoke-static {v10, v2, v1, v3, v5}, Lru/rustore/sdk/pay/internal/rf;->a(Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Lru/rustore/sdk/pay/model/InvoiceId;Ljava/lang/String;)V

    .line 81
    invoke-virtual {v7}, Lru/rustore/sdk/pay/model/PurchaseId;->getValue()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v10, v6, v1}, Lkotlin/collections/builders/MapBuilder;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 82
    invoke-virtual {v10, v8, v9}, Lkotlin/collections/builders/MapBuilder;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 83
    invoke-static {v4}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    move-result v1

    if-nez v1, :cond_4

    .line 84
    const-string v1, "sbp_saved_bank_names"

    invoke-virtual {v10, v1, v4}, Lkotlin/collections/builders/MapBuilder;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 85
    :cond_4
    invoke-virtual {v10}, Lkotlin/collections/builders/MapBuilder;->build()Lkotlin/collections/builders/MapBuilder;

    move-result-object v1

    .line 86
    iget-object v2, v0, Lru/rustore/sdk/pay/internal/sf;->b:Lru/rustore/sdk/pay/internal/v;

    const-string v3, "PaySheetPaymentAvailableMethods"

    invoke-virtual {v2, v3, v1}, Lru/rustore/sdk/pay/internal/v;->a(Ljava/lang/String;Ljava/util/Map;)V

    return-void
.end method

.method public final a(Lru/rustore/sdk/pay/internal/t;Lru/rustore/sdk/pay/model/InvoiceId;Ljava/lang/String;)V
    .locals 3

    const-string v0, "analyticsProductType"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "invoiceId"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    new-instance v1, Lkotlin/collections/builders/MapBuilder;

    invoke-direct {v1}, Lkotlin/collections/builders/MapBuilder;-><init>()V

    .line 2
    iget-object v2, p0, Lru/rustore/sdk/pay/internal/sf;->a:Lru/rustore/sdk/pay/internal/g7;

    invoke-virtual {v2}, Lru/rustore/sdk/pay/internal/g7;->a()Ljava/util/Map;

    move-result-object v2

    .line 3
    invoke-virtual {v1, v2}, Lkotlin/collections/builders/MapBuilder;->putAll(Ljava/util/Map;)V

    .line 4
    iget-object v2, p0, Lru/rustore/sdk/pay/internal/sf;->a:Lru/rustore/sdk/pay/internal/g7;

    invoke-virtual {v2}, Lru/rustore/sdk/pay/internal/g7;->c()Ljava/util/Map;

    move-result-object v2

    invoke-virtual {v1, v2}, Lkotlin/collections/builders/MapBuilder;->putAll(Ljava/util/Map;)V

    .line 5
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/t;->a:Ljava/lang/String;

    .line 6
    const-string v2, "rustore_payment"

    invoke-static {v1, v2, p1, p2, v0}, Lru/rustore/sdk/pay/internal/rf;->a(Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Lru/rustore/sdk/pay/model/InvoiceId;Ljava/lang/String;)V

    if-nez p3, :cond_0

    .line 7
    const-string p3, ""

    :cond_0
    const-string p1, "error_message"

    invoke-virtual {v1, p1, p3}, Lkotlin/collections/builders/MapBuilder;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    invoke-virtual {v1}, Lkotlin/collections/builders/MapBuilder;->build()Lkotlin/collections/builders/MapBuilder;

    move-result-object p1

    .line 9
    iget-object p2, p0, Lru/rustore/sdk/pay/internal/sf;->b:Lru/rustore/sdk/pay/internal/v;

    const-string p3, "paySheetCouponSheet.error"

    invoke-virtual {p2, p3, p1}, Lru/rustore/sdk/pay/internal/v;->a(Ljava/lang/String;Ljava/util/Map;)V

    return-void
.end method

.method public final a(Lru/rustore/sdk/pay/internal/t;Lru/rustore/sdk/pay/model/InvoiceId;Lru/rustore/sdk/pay/model/PurchaseId;)V
    .locals 4

    const-string v0, "analyticsProductType"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "invoiceId"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v1, "purchaseId"

    invoke-static {p3, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    new-instance v2, Lkotlin/collections/builders/MapBuilder;

    invoke-direct {v2}, Lkotlin/collections/builders/MapBuilder;-><init>()V

    .line 11
    iget-object v3, p0, Lru/rustore/sdk/pay/internal/sf;->a:Lru/rustore/sdk/pay/internal/g7;

    invoke-virtual {v3}, Lru/rustore/sdk/pay/internal/g7;->a()Ljava/util/Map;

    move-result-object v3

    .line 12
    invoke-virtual {v2, v3}, Lkotlin/collections/builders/MapBuilder;->putAll(Ljava/util/Map;)V

    .line 13
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/t;->a:Ljava/lang/String;

    .line 14
    const-string v3, "rustore_payment"

    invoke-static {v2, v3, p1, p2, v0}, Lru/rustore/sdk/pay/internal/rf;->a(Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Lru/rustore/sdk/pay/model/InvoiceId;Ljava/lang/String;)V

    .line 15
    invoke-virtual {p3}, Lru/rustore/sdk/pay/model/PurchaseId;->getValue()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v2, v1, p1}, Lkotlin/collections/builders/MapBuilder;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 16
    invoke-virtual {v2}, Lkotlin/collections/builders/MapBuilder;->build()Lkotlin/collections/builders/MapBuilder;

    move-result-object p1

    .line 17
    iget-object p2, p0, Lru/rustore/sdk/pay/internal/sf;->b:Lru/rustore/sdk/pay/internal/v;

    const-string p3, "paySheetPaymentDetails.open"

    invoke-virtual {p2, p3, p1}, Lru/rustore/sdk/pay/internal/v;->a(Ljava/lang/String;Ljava/util/Map;)V

    return-void
.end method

.method public final a(Lru/rustore/sdk/pay/internal/t;Lru/rustore/sdk/pay/model/InvoiceId;Lru/rustore/sdk/pay/model/PurchaseId;Lru/rustore/sdk/pay/internal/qb;)V
    .locals 4

    const-string v0, "analyticsProductType"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "invoiceId"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v1, "purchaseId"

    invoke-static {p3, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v2, "paymentMethod"

    invoke-static {p4, v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 18
    new-instance v2, Lkotlin/collections/builders/MapBuilder;

    invoke-direct {v2}, Lkotlin/collections/builders/MapBuilder;-><init>()V

    .line 19
    iget-object v3, p0, Lru/rustore/sdk/pay/internal/sf;->a:Lru/rustore/sdk/pay/internal/g7;

    invoke-virtual {v3}, Lru/rustore/sdk/pay/internal/g7;->a()Ljava/util/Map;

    move-result-object v3

    .line 20
    invoke-virtual {v2, v3}, Lkotlin/collections/builders/MapBuilder;->putAll(Ljava/util/Map;)V

    .line 21
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/t;->a:Ljava/lang/String;

    .line 22
    const-string v3, "rustore_payment"

    invoke-static {v2, v3, p1, p2, v0}, Lru/rustore/sdk/pay/internal/rf;->a(Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Lru/rustore/sdk/pay/model/InvoiceId;Ljava/lang/String;)V

    .line 23
    invoke-virtual {p3}, Lru/rustore/sdk/pay/model/PurchaseId;->getValue()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v2, v1, p1}, Lkotlin/collections/builders/MapBuilder;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 24
    invoke-static {p4}, Lru/rustore/sdk/pay/internal/s;->a(Lru/rustore/sdk/pay/internal/qb;)Ljava/lang/String;

    move-result-object p1

    const-string p2, "method_type"

    invoke-virtual {v2, p2, p1}, Lkotlin/collections/builders/MapBuilder;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 25
    instance-of p1, p4, Lru/rustore/sdk/pay/internal/qb$h;

    if-eqz p1, :cond_0

    .line 26
    check-cast p4, Lru/rustore/sdk/pay/internal/qb$h;

    .line 27
    iget-object p1, p4, Lru/rustore/sdk/pay/internal/qb$h;->c:Lru/rustore/sdk/pay/internal/vn;

    .line 28
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/vn;->a:Ljava/lang/String;

    .line 29
    const-string p2, "selectedBankName"

    invoke-virtual {v2, p2, p1}, Lkotlin/collections/builders/MapBuilder;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 30
    :cond_0
    invoke-virtual {v2}, Lkotlin/collections/builders/MapBuilder;->build()Lkotlin/collections/builders/MapBuilder;

    move-result-object p1

    .line 31
    iget-object p2, p0, Lru/rustore/sdk/pay/internal/sf;->b:Lru/rustore/sdk/pay/internal/v;

    const-string p3, "PaySheetPaymentMethodSelect"

    invoke-virtual {p2, p3, p1}, Lru/rustore/sdk/pay/internal/v;->a(Ljava/lang/String;Ljava/util/Map;)V

    return-void
.end method

.method public final a(Lru/rustore/sdk/pay/internal/t;Lru/rustore/sdk/pay/model/InvoiceId;Lru/rustore/sdk/pay/model/PurchaseId;Lru/rustore/sdk/pay/internal/qb;Lru/rustore/sdk/pay/internal/b5;)V
    .locals 4

    const-string v0, "analyticsProductType"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "invoiceId"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v1, "purchaseId"

    invoke-static {p3, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v2, "paymentMethod"

    invoke-static {p4, v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 32
    new-instance v2, Lkotlin/collections/builders/MapBuilder;

    invoke-direct {v2}, Lkotlin/collections/builders/MapBuilder;-><init>()V

    .line 33
    iget-object v3, p0, Lru/rustore/sdk/pay/internal/sf;->a:Lru/rustore/sdk/pay/internal/g7;

    invoke-virtual {v3}, Lru/rustore/sdk/pay/internal/g7;->a()Ljava/util/Map;

    move-result-object v3

    .line 34
    invoke-virtual {v2, v3}, Lkotlin/collections/builders/MapBuilder;->putAll(Ljava/util/Map;)V

    .line 35
    iget-object v3, p0, Lru/rustore/sdk/pay/internal/sf;->a:Lru/rustore/sdk/pay/internal/g7;

    invoke-virtual {v3}, Lru/rustore/sdk/pay/internal/g7;->c()Ljava/util/Map;

    move-result-object v3

    invoke-virtual {v2, v3}, Lkotlin/collections/builders/MapBuilder;->putAll(Ljava/util/Map;)V

    .line 36
    iget-object v3, p0, Lru/rustore/sdk/pay/internal/sf;->a:Lru/rustore/sdk/pay/internal/g7;

    invoke-virtual {v3}, Lru/rustore/sdk/pay/internal/g7;->b()Ljava/util/Map;

    move-result-object v3

    invoke-virtual {v2, v3}, Lkotlin/collections/builders/MapBuilder;->putAll(Ljava/util/Map;)V

    .line 37
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/t;->a:Ljava/lang/String;

    .line 38
    const-string v3, "rustore_payment"

    invoke-static {v2, v3, p1, p2, v0}, Lru/rustore/sdk/pay/internal/rf;->a(Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Lru/rustore/sdk/pay/model/InvoiceId;Ljava/lang/String;)V

    .line 39
    invoke-virtual {p3}, Lru/rustore/sdk/pay/model/PurchaseId;->getValue()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v2, v1, p1}, Lkotlin/collections/builders/MapBuilder;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 40
    invoke-static {p4}, Lru/rustore/sdk/pay/internal/s;->a(Lru/rustore/sdk/pay/internal/qb;)Ljava/lang/String;

    move-result-object p1

    const-string p2, "method_type"

    invoke-virtual {v2, p2, p1}, Lkotlin/collections/builders/MapBuilder;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 41
    instance-of p1, p4, Lru/rustore/sdk/pay/internal/qb$h;

    if-eqz p1, :cond_0

    .line 42
    check-cast p4, Lru/rustore/sdk/pay/internal/qb$h;

    .line 43
    iget-object p1, p4, Lru/rustore/sdk/pay/internal/qb$h;->c:Lru/rustore/sdk/pay/internal/vn;

    .line 44
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/vn;->a:Ljava/lang/String;

    .line 45
    const-string p2, "selectedBankName"

    invoke-virtual {v2, p2, p1}, Lkotlin/collections/builders/MapBuilder;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_0
    if-eqz p5, :cond_1

    .line 46
    invoke-static {p5}, Lru/rustore/sdk/pay/internal/s;->a(Lru/rustore/sdk/pay/internal/b5;)Ljava/lang/String;

    move-result-object p1

    const-string p2, "coupon_type"

    invoke-virtual {v2, p2, p1}, Lkotlin/collections/builders/MapBuilder;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 47
    :cond_1
    invoke-virtual {v2}, Lkotlin/collections/builders/MapBuilder;->build()Lkotlin/collections/builders/MapBuilder;

    move-result-object p1

    .line 48
    iget-object p2, p0, Lru/rustore/sdk/pay/internal/sf;->b:Lru/rustore/sdk/pay/internal/v;

    const-string p3, "PaySheetPaymentProceed"

    invoke-virtual {p2, p3, p1}, Lru/rustore/sdk/pay/internal/v;->a(Ljava/lang/String;Ljava/util/Map;)V

    return-void
.end method

.method public final a(Lru/rustore/sdk/pay/model/PurchaseType;Lru/rustore/sdk/pay/internal/t;Lru/rustore/sdk/pay/model/InvoiceId;Lru/rustore/sdk/pay/model/PurchaseId;)V
    .locals 4

    const-string v0, "purchaseType"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "analyticsProductType"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "invoiceId"

    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v1, "purchaseId"

    invoke-static {p4, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 49
    new-instance v2, Lkotlin/collections/builders/MapBuilder;

    invoke-direct {v2}, Lkotlin/collections/builders/MapBuilder;-><init>()V

    .line 50
    iget-object v3, p0, Lru/rustore/sdk/pay/internal/sf;->a:Lru/rustore/sdk/pay/internal/g7;

    invoke-virtual {v3}, Lru/rustore/sdk/pay/internal/g7;->a()Ljava/util/Map;

    move-result-object v3

    .line 51
    invoke-virtual {v2, v3}, Lkotlin/collections/builders/MapBuilder;->putAll(Ljava/util/Map;)V

    .line 52
    iget-object p2, p2, Lru/rustore/sdk/pay/internal/t;->a:Ljava/lang/String;

    .line 53
    const-string v3, "rustore_payment"

    invoke-static {v2, v3, p2, p3, v0}, Lru/rustore/sdk/pay/internal/rf;->a(Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Lru/rustore/sdk/pay/model/InvoiceId;Ljava/lang/String;)V

    .line 54
    invoke-virtual {p4}, Lru/rustore/sdk/pay/model/PurchaseId;->getValue()Ljava/lang/String;

    move-result-object p2

    invoke-virtual {v2, v1, p2}, Lkotlin/collections/builders/MapBuilder;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 55
    sget-object p2, Lru/rustore/sdk/pay/internal/sf$a;->a:[I

    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    move-result p1

    aget p1, p2, p1

    const/4 p2, 0x1

    if-eq p1, p2, :cond_2

    const/4 p2, 0x2

    if-eq p1, p2, :cond_1

    const/4 p2, 0x3

    if-ne p1, p2, :cond_0

    .line 56
    const-string p1, "0"

    goto :goto_0

    :cond_0
    new-instance p1, Lׅ/zm;

    .line 57
    invoke-direct {p1}, Ljava/lang/RuntimeException;-><init>()V

    .line 58
    throw p1

    .line 59
    :cond_1
    const-string p1, "2"

    goto :goto_0

    .line 60
    :cond_2
    const-string p1, "1"

    .line 61
    :goto_0
    const-string p2, "purchase_type_result"

    invoke-virtual {v2, p2, p1}, Lkotlin/collections/builders/MapBuilder;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 62
    invoke-virtual {v2}, Lkotlin/collections/builders/MapBuilder;->build()Lkotlin/collections/builders/MapBuilder;

    move-result-object p1

    .line 63
    iget-object p2, p0, Lru/rustore/sdk/pay/internal/sf;->b:Lru/rustore/sdk/pay/internal/v;

    const-string p3, "paySheet.purchaseProduct.result"

    invoke-virtual {p2, p3, p1}, Lru/rustore/sdk/pay/internal/v;->a(Ljava/lang/String;Ljava/util/Map;)V

    return-void
.end method
