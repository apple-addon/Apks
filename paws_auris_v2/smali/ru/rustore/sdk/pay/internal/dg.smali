.class public final Lru/rustore/sdk/pay/internal/dg;
.super Lkotlin/jvm/internal/Lambda;
.source "_"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Lru/rustore/sdk/pay/internal/kg;

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:Lru/rustore/sdk/pay/internal/t;

.field public final synthetic d:Lru/rustore/sdk/pay/model/InvoiceId;

.field public final synthetic e:Lru/rustore/sdk/pay/internal/b5;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/pay/internal/kg;Ljava/lang/String;Lru/rustore/sdk/pay/internal/t;Lru/rustore/sdk/pay/model/InvoiceId;Lru/rustore/sdk/pay/internal/b5;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/dg;->a:Lru/rustore/sdk/pay/internal/kg;

    .line 2
    .line 3
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/dg;->b:Ljava/lang/String;

    .line 4
    .line 5
    iput-object p3, p0, Lru/rustore/sdk/pay/internal/dg;->c:Lru/rustore/sdk/pay/internal/t;

    .line 6
    .line 7
    iput-object p4, p0, Lru/rustore/sdk/pay/internal/dg;->d:Lru/rustore/sdk/pay/model/InvoiceId;

    .line 8
    .line 9
    iput-object p5, p0, Lru/rustore/sdk/pay/internal/dg;->e:Lru/rustore/sdk/pay/internal/b5;

    .line 10
    .line 11
    const/4 p1, 0x1

    .line 12
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/Lambda;-><init>(I)V

    .line 13
    .line 14
    .line 15
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .line 1
    check-cast p1, Lru/rustore/sdk/pay/internal/q5;

    .line 2
    .line 3
    const-string v0, "it"

    .line 4
    .line 5
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object p1, p0, Lru/rustore/sdk/pay/internal/dg;->a:Lru/rustore/sdk/pay/internal/kg;

    .line 9
    .line 10
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/kg;->c:Lru/rustore/sdk/pay/internal/sf;

    .line 11
    .line 12
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/dg;->b:Ljava/lang/String;

    .line 13
    .line 14
    iget-object v1, p0, Lru/rustore/sdk/pay/internal/dg;->c:Lru/rustore/sdk/pay/internal/t;

    .line 15
    .line 16
    iget-object v2, p0, Lru/rustore/sdk/pay/internal/dg;->d:Lru/rustore/sdk/pay/model/InvoiceId;

    .line 17
    .line 18
    iget-object v3, p0, Lru/rustore/sdk/pay/internal/dg;->e:Lru/rustore/sdk/pay/internal/b5;

    .line 19
    .line 20
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 21
    .line 22
    .line 23
    const-string v4, "couponId"

    .line 24
    .line 25
    invoke-static {v0, v4}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    const-string v4, "analyticsProductType"

    .line 29
    .line 30
    invoke-static {v1, v4}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    const-string v4, "invoiceId"

    .line 34
    .line 35
    invoke-static {v2, v4}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    const-string v5, "couponUseConditionType"

    .line 39
    .line 40
    invoke-static {v3, v5}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    new-instance v5, Lkotlin/collections/builders/MapBuilder;

    .line 44
    .line 45
    invoke-direct {v5}, Lkotlin/collections/builders/MapBuilder;-><init>()V

    .line 46
    .line 47
    .line 48
    iget-object v6, p1, Lru/rustore/sdk/pay/internal/sf;->a:Lru/rustore/sdk/pay/internal/g7;

    .line 49
    .line 50
    invoke-virtual {v6}, Lru/rustore/sdk/pay/internal/g7;->a()Ljava/util/Map;

    .line 51
    .line 52
    .line 53
    move-result-object v6

    .line 54
    invoke-virtual {v5, v6}, Lkotlin/collections/builders/MapBuilder;->putAll(Ljava/util/Map;)V

    .line 55
    .line 56
    .line 57
    const-string v6, "id_coupon"

    .line 58
    .line 59
    invoke-virtual {v5, v6, v0}, Lkotlin/collections/builders/MapBuilder;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    invoke-static {v3}, Lru/rustore/sdk/pay/internal/s;->a(Lru/rustore/sdk/pay/internal/b5;)Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object v0

    .line 66
    const-string v3, "coupon_type"

    .line 67
    .line 68
    invoke-virtual {v5, v3, v0}, Lkotlin/collections/builders/MapBuilder;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 69
    .line 70
    .line 71
    iget-object v0, v1, Lru/rustore/sdk/pay/internal/t;->a:Ljava/lang/String;

    .line 72
    .line 73
    const-string v1, "rustore_payment"

    .line 74
    .line 75
    invoke-static {v5, v1, v0, v2, v4}, Lru/rustore/sdk/pay/internal/rf;->a(Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Lru/rustore/sdk/pay/model/InvoiceId;Ljava/lang/String;)V

    .line 76
    .line 77
    .line 78
    invoke-virtual {v5}, Lkotlin/collections/builders/MapBuilder;->build()Lkotlin/collections/builders/MapBuilder;

    .line 79
    .line 80
    .line 81
    move-result-object v0

    .line 82
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/sf;->b:Lru/rustore/sdk/pay/internal/v;

    .line 83
    .line 84
    const-string v1, "paySheetCouponSheet.deselect"

    .line 85
    .line 86
    invoke-virtual {p1, v1, v0}, Lru/rustore/sdk/pay/internal/v;->a(Ljava/lang/String;Ljava/util/Map;)V

    .line 87
    .line 88
    .line 89
    sget-object p1, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    .line 90
    .line 91
    return-object p1
.end method
