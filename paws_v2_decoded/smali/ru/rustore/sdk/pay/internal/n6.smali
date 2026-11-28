.class public final Lru/rustore/sdk/pay/internal/n6;
.super Ljava/lang/Object;
.source "_"


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static a(Lru/rustore/sdk/pay/model/PurchaseId;Ljava/util/List;Lru/rustore/sdk/pay/internal/t3;)Lru/rustore/sdk/pay/internal/m6;
    .locals 2

    .line 1
    const-string v0, "purchaseId"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "targetSelectedCoupons"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "currentBonusesState"

    .line 12
    .line 13
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    new-instance v0, Lru/rustore/sdk/pay/internal/m6;

    .line 17
    .line 18
    instance-of v1, p2, Lru/rustore/sdk/pay/internal/t3$d;

    .line 19
    .line 20
    if-eqz v1, :cond_0

    .line 21
    .line 22
    sget-object p2, Lru/rustore/sdk/pay/internal/s3;->a:Lru/rustore/sdk/pay/internal/s3;

    .line 23
    .line 24
    goto :goto_1

    .line 25
    :cond_0
    instance-of v1, p2, Lru/rustore/sdk/pay/internal/t3$a;

    .line 26
    .line 27
    if-eqz v1, :cond_1

    .line 28
    .line 29
    sget-object p2, Lru/rustore/sdk/pay/internal/s3;->b:Lru/rustore/sdk/pay/internal/s3;

    .line 30
    .line 31
    goto :goto_1

    .line 32
    :cond_1
    instance-of v1, p2, Lru/rustore/sdk/pay/internal/t3$c;

    .line 33
    .line 34
    if-eqz v1, :cond_2

    .line 35
    .line 36
    const/4 p2, 0x1

    .line 37
    goto :goto_0

    .line 38
    :cond_2
    instance-of p2, p2, Lru/rustore/sdk/pay/internal/t3$b;

    .line 39
    .line 40
    :goto_0
    if-eqz p2, :cond_3

    .line 41
    .line 42
    const/4 p2, 0x0

    .line 43
    :goto_1
    invoke-direct {v0, p0, p1, p2}, Lru/rustore/sdk/pay/internal/m6;-><init>(Lru/rustore/sdk/pay/model/PurchaseId;Ljava/util/List;Lru/rustore/sdk/pay/internal/s3;)V

    .line 44
    .line 45
    .line 46
    return-object v0

    .line 47
    :cond_3
    new-instance p0, Lׅ/zm;

    .line 48
    .line 49
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 50
    .line 51
    .line 52
    throw p0
.end method
