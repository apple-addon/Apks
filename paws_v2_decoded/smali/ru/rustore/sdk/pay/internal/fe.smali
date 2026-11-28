.class public final Lru/rustore/sdk/pay/internal/fe;
.super Ljava/lang/Object;
.source "_"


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
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/fe;->a:Lru/rustore/sdk/pay/internal/g7;

    .line 15
    .line 16
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/fe;->b:Lru/rustore/sdk/pay/internal/v;

    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public final a(Lru/rustore/sdk/pay/internal/ue;Lru/rustore/sdk/pay/internal/t;Lru/rustore/sdk/pay/model/InvoiceId;Lru/rustore/sdk/pay/model/PurchaseId;)V
    .locals 3

    .line 1
    const-string v0, "consentStatus"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "purchaseId"

    .line 7
    .line 8
    invoke-static {p4, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    new-instance v1, Lkotlin/collections/builders/MapBuilder;

    .line 12
    .line 13
    invoke-direct {v1}, Lkotlin/collections/builders/MapBuilder;-><init>()V

    .line 14
    .line 15
    .line 16
    iget-object v2, p0, Lru/rustore/sdk/pay/internal/fe;->a:Lru/rustore/sdk/pay/internal/g7;

    .line 17
    .line 18
    invoke-virtual {v2}, Lru/rustore/sdk/pay/internal/g7;->a()Ljava/util/Map;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    invoke-virtual {v1, v2}, Lkotlin/collections/builders/MapBuilder;->putAll(Ljava/util/Map;)V

    .line 23
    .line 24
    .line 25
    sget-object v2, Lru/rustore/sdk/pay/internal/ue;->a:Lru/rustore/sdk/pay/internal/ue;

    .line 26
    .line 27
    if-ne p1, v2, :cond_0

    .line 28
    .line 29
    const-string p1, "agree"

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_0
    const-string p1, "not_now"

    .line 33
    .line 34
    :goto_0
    const-string v2, "consent_result"

    .line 35
    .line 36
    invoke-virtual {v1, v2, p1}, Lkotlin/collections/builders/MapBuilder;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    if-eqz p2, :cond_1

    .line 40
    .line 41
    iget-object p1, p2, Lru/rustore/sdk/pay/internal/t;->a:Ljava/lang/String;

    .line 42
    .line 43
    const-string p2, "rustore_payment"

    .line 44
    .line 45
    invoke-virtual {v1, p2, p1}, Lkotlin/collections/builders/MapBuilder;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    check-cast p1, Ljava/lang/String;

    .line 50
    .line 51
    :cond_1
    if-eqz p3, :cond_2

    .line 52
    .line 53
    invoke-virtual {p3}, Lru/rustore/sdk/pay/model/InvoiceId;->getValue()Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    if-eqz p1, :cond_2

    .line 58
    .line 59
    const-string p2, "invoiceId"

    .line 60
    .line 61
    invoke-virtual {v1, p2, p1}, Lkotlin/collections/builders/MapBuilder;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 62
    .line 63
    .line 64
    move-result-object p1

    .line 65
    check-cast p1, Ljava/lang/String;

    .line 66
    .line 67
    :cond_2
    invoke-virtual {p4}, Lru/rustore/sdk/pay/model/PurchaseId;->getValue()Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object p1

    .line 71
    invoke-virtual {v1, v0, p1}, Lkotlin/collections/builders/MapBuilder;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 72
    .line 73
    .line 74
    invoke-virtual {v1}, Lkotlin/collections/builders/MapBuilder;->build()Lkotlin/collections/builders/MapBuilder;

    .line 75
    .line 76
    .line 77
    move-result-object p1

    .line 78
    iget-object p2, p0, Lru/rustore/sdk/pay/internal/fe;->b:Lru/rustore/sdk/pay/internal/v;

    .line 79
    .line 80
    const-string p3, "PaySheetPaymentPSPConsentResult"

    .line 81
    .line 82
    invoke-virtual {p2, p3, p1}, Lru/rustore/sdk/pay/internal/v;->a(Ljava/lang/String;Ljava/util/Map;)V

    .line 83
    .line 84
    .line 85
    return-void
.end method
