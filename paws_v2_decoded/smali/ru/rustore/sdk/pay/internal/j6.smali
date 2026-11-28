.class public final Lru/rustore/sdk/pay/internal/j6;
.super Lkotlin/jvm/internal/Lambda;
.source "_"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# instance fields
.field public final synthetic a:Lru/rustore/sdk/pay/model/PurchaseId;

.field public final synthetic b:Lru/rustore/sdk/pay/internal/l6;

.field public final synthetic c:Ljava/util/List;

.field public final synthetic d:Lru/rustore/sdk/pay/internal/s3;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/pay/model/PurchaseId;Lru/rustore/sdk/pay/internal/l6;Ljava/util/List;Lru/rustore/sdk/pay/internal/s3;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/j6;->a:Lru/rustore/sdk/pay/model/PurchaseId;

    .line 2
    .line 3
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/j6;->b:Lru/rustore/sdk/pay/internal/l6;

    .line 4
    .line 5
    iput-object p3, p0, Lru/rustore/sdk/pay/internal/j6;->c:Ljava/util/List;

    .line 6
    .line 7
    iput-object p4, p0, Lru/rustore/sdk/pay/internal/j6;->d:Lru/rustore/sdk/pay/internal/s3;

    .line 8
    .line 9
    const/4 p1, 0x0

    .line 10
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/Lambda;-><init>(I)V

    .line 11
    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 7

    .line 1
    new-instance v0, Lru/rustore/sdk/pay/internal/ym$c;

    .line 2
    .line 3
    new-instance v1, Ljava/lang/StringBuilder;

    .line 4
    .line 5
    const-string v2, "v1/monetization/api/purchase/"

    .line 6
    .line 7
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    iget-object v2, p0, Lru/rustore/sdk/pay/internal/j6;->a:Lru/rustore/sdk/pay/model/PurchaseId;

    .line 11
    .line 12
    invoke-virtual {v2}, Lru/rustore/sdk/pay/model/PurchaseId;->getValue()Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v2

    .line 16
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 17
    .line 18
    .line 19
    const-string v2, "/discount"

    .line 20
    .line 21
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    iget-object v2, p0, Lru/rustore/sdk/pay/internal/j6;->b:Lru/rustore/sdk/pay/internal/l6;

    .line 29
    .line 30
    iget-object v3, p0, Lru/rustore/sdk/pay/internal/j6;->c:Ljava/util/List;

    .line 31
    .line 32
    iget-object v4, p0, Lru/rustore/sdk/pay/internal/j6;->d:Lru/rustore/sdk/pay/internal/s3;

    .line 33
    .line 34
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 35
    .line 36
    .line 37
    new-instance v2, Lkotlin/collections/builders/MapBuilder;

    .line 38
    .line 39
    invoke-direct {v2}, Lkotlin/collections/builders/MapBuilder;-><init>()V

    .line 40
    .line 41
    .line 42
    const-string v5, "selectedCoupons"

    .line 43
    .line 44
    invoke-virtual {v2, v5, v3}, Lkotlin/collections/builders/MapBuilder;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    if-eqz v4, :cond_0

    .line 48
    .line 49
    new-instance v3, Lorg/json/JSONObject;

    .line 50
    .line 51
    invoke-virtual {v4}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v4

    .line 55
    new-instance v5, Lkotlin/Pair;

    .line 56
    .line 57
    const-string v6, "state"

    .line 58
    .line 59
    invoke-direct {v5, v6, v4}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 60
    .line 61
    .line 62
    invoke-static {v5}, Lkotlin/collections/MapsKt;->х(Lkotlin/Pair;)Ljava/util/Map;

    .line 63
    .line 64
    .line 65
    move-result-object v4

    .line 66
    invoke-direct {v3, v4}, Lorg/json/JSONObject;-><init>(Ljava/util/Map;)V

    .line 67
    .line 68
    .line 69
    goto :goto_0

    .line 70
    :cond_0
    const/4 v3, 0x0

    .line 71
    :goto_0
    const-string v4, "bonuses"

    .line 72
    .line 73
    invoke-virtual {v2, v4, v3}, Lkotlin/collections/builders/MapBuilder;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 74
    .line 75
    .line 76
    invoke-virtual {v2}, Lkotlin/collections/builders/MapBuilder;->build()Lkotlin/collections/builders/MapBuilder;

    .line 77
    .line 78
    .line 79
    move-result-object v2

    .line 80
    new-instance v3, Lorg/json/JSONObject;

    .line 81
    .line 82
    invoke-direct {v3, v2}, Lorg/json/JSONObject;-><init>(Ljava/util/Map;)V

    .line 83
    .line 84
    .line 85
    invoke-virtual {v3}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    .line 86
    .line 87
    .line 88
    move-result-object v2

    .line 89
    invoke-direct {v0, v1, v2}, Lru/rustore/sdk/pay/internal/ym$c;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 90
    .line 91
    .line 92
    return-object v0
.end method
