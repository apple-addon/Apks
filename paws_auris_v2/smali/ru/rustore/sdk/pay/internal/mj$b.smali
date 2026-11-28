.class public final Lru/rustore/sdk/pay/internal/mj$b;
.super Lkotlin/jvm/internal/Lambda;
.source "_"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lru/rustore/sdk/pay/internal/mj;->a(Lru/rustore/sdk/pay/internal/t;Lru/rustore/sdk/pay/model/InvoiceId;Lru/rustore/sdk/pay/model/PurchaseId;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lru/rustore/sdk/pay/internal/mj;

.field public final synthetic b:Lru/rustore/sdk/pay/internal/t;

.field public final synthetic c:Lru/rustore/sdk/pay/model/InvoiceId;

.field public final synthetic d:Lru/rustore/sdk/pay/model/PurchaseId;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/pay/internal/mj;Lru/rustore/sdk/pay/internal/t;Lru/rustore/sdk/pay/model/InvoiceId;Lru/rustore/sdk/pay/model/PurchaseId;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/mj$b;->a:Lru/rustore/sdk/pay/internal/mj;

    .line 2
    .line 3
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/mj$b;->b:Lru/rustore/sdk/pay/internal/t;

    .line 4
    .line 5
    iput-object p3, p0, Lru/rustore/sdk/pay/internal/mj$b;->c:Lru/rustore/sdk/pay/model/InvoiceId;

    .line 6
    .line 7
    iput-object p4, p0, Lru/rustore/sdk/pay/internal/mj$b;->d:Lru/rustore/sdk/pay/model/PurchaseId;

    .line 8
    .line 9
    const/4 p1, 0x1

    .line 10
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/Lambda;-><init>(I)V

    .line 11
    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .line 1
    check-cast p1, Lkotlin/Unit;

    .line 2
    .line 3
    const-string v0, "it"

    .line 4
    .line 5
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object p1, p0, Lru/rustore/sdk/pay/internal/mj$b;->a:Lru/rustore/sdk/pay/internal/mj;

    .line 9
    .line 10
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/mj;->a:Lru/rustore/sdk/pay/internal/cp;

    .line 11
    .line 12
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/hp;->Z2:Lkotlin/Lazy;

    .line 13
    .line 14
    invoke-interface {p1}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    check-cast p1, Lru/rustore/sdk/pay/internal/fj;

    .line 19
    .line 20
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/mj$b;->b:Lru/rustore/sdk/pay/internal/t;

    .line 21
    .line 22
    iget-object v1, p0, Lru/rustore/sdk/pay/internal/mj$b;->c:Lru/rustore/sdk/pay/model/InvoiceId;

    .line 23
    .line 24
    iget-object v2, p0, Lru/rustore/sdk/pay/internal/mj$b;->d:Lru/rustore/sdk/pay/model/PurchaseId;

    .line 25
    .line 26
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 27
    .line 28
    .line 29
    const-string v3, "analyticsProductType"

    .line 30
    .line 31
    invoke-static {v0, v3}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    const-string v3, "invoiceId"

    .line 35
    .line 36
    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    const-string v4, "purchaseId"

    .line 40
    .line 41
    invoke-static {v2, v4}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    new-instance v5, Lkotlin/collections/builders/MapBuilder;

    .line 45
    .line 46
    invoke-direct {v5}, Lkotlin/collections/builders/MapBuilder;-><init>()V

    .line 47
    .line 48
    .line 49
    iget-object v6, p1, Lru/rustore/sdk/pay/internal/fj;->a:Lru/rustore/sdk/pay/internal/g7;

    .line 50
    .line 51
    invoke-virtual {v6}, Lru/rustore/sdk/pay/internal/g7;->a()Ljava/util/Map;

    .line 52
    .line 53
    .line 54
    move-result-object v6

    .line 55
    invoke-virtual {v5, v6}, Lkotlin/collections/builders/MapBuilder;->putAll(Ljava/util/Map;)V

    .line 56
    .line 57
    .line 58
    iget-object v6, p1, Lru/rustore/sdk/pay/internal/fj;->a:Lru/rustore/sdk/pay/internal/g7;

    .line 59
    .line 60
    invoke-virtual {v6}, Lru/rustore/sdk/pay/internal/g7;->c()Ljava/util/Map;

    .line 61
    .line 62
    .line 63
    move-result-object v6

    .line 64
    invoke-virtual {v5, v6}, Lkotlin/collections/builders/MapBuilder;->putAll(Ljava/util/Map;)V

    .line 65
    .line 66
    .line 67
    iget-object v6, p1, Lru/rustore/sdk/pay/internal/fj;->a:Lru/rustore/sdk/pay/internal/g7;

    .line 68
    .line 69
    invoke-virtual {v6}, Lru/rustore/sdk/pay/internal/g7;->b()Ljava/util/Map;

    .line 70
    .line 71
    .line 72
    move-result-object v6

    .line 73
    invoke-virtual {v5, v6}, Lkotlin/collections/builders/MapBuilder;->putAll(Ljava/util/Map;)V

    .line 74
    .line 75
    .line 76
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/t;->a:Ljava/lang/String;

    .line 77
    .line 78
    const-string v6, "rustore_payment"

    .line 79
    .line 80
    invoke-static {v5, v6, v0, v1, v3}, Lru/rustore/sdk/pay/internal/rf;->a(Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Lru/rustore/sdk/pay/model/InvoiceId;Ljava/lang/String;)V

    .line 81
    .line 82
    .line 83
    invoke-virtual {v2}, Lru/rustore/sdk/pay/model/PurchaseId;->getValue()Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move-result-object v0

    .line 87
    invoke-virtual {v5, v4, v0}, Lkotlin/collections/builders/MapBuilder;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 88
    .line 89
    .line 90
    invoke-virtual {v5}, Lkotlin/collections/builders/MapBuilder;->build()Lkotlin/collections/builders/MapBuilder;

    .line 91
    .line 92
    .line 93
    move-result-object v0

    .line 94
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/fj;->b:Lru/rustore/sdk/pay/internal/v;

    .line 95
    .line 96
    const-string v1, "PAYMENTS_EXIT_TIMEOUT"

    .line 97
    .line 98
    invoke-virtual {p1, v1, v0}, Lru/rustore/sdk/pay/internal/v;->a(Ljava/lang/String;Ljava/util/Map;)V

    .line 99
    .line 100
    .line 101
    iget-object p1, p0, Lru/rustore/sdk/pay/internal/mj$b;->a:Lru/rustore/sdk/pay/internal/mj;

    .line 102
    .line 103
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/mj;->a:Lru/rustore/sdk/pay/internal/cp;

    .line 104
    .line 105
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/hp;->H2:Lkotlin/Lazy;

    .line 106
    .line 107
    invoke-interface {p1}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 108
    .line 109
    .line 110
    move-result-object p1

    .line 111
    check-cast p1, Lru/rustore/sdk/pay/internal/jj;

    .line 112
    .line 113
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/jj;->a:Lru/rustore/sdk/pay/internal/an;

    .line 114
    .line 115
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/an;->b:Lru/rustore/sdk/pay/internal/g8;

    .line 116
    .line 117
    if-eqz p1, :cond_0

    .line 118
    .line 119
    invoke-virtual {p1}, Lׅ/qh;->dismissAllowingStateLoss()V

    .line 120
    .line 121
    .line 122
    :cond_0
    sget-object p1, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    .line 123
    .line 124
    return-object p1
.end method
