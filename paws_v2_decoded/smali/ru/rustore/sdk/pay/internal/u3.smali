.class public final Lru/rustore/sdk/pay/internal/u3;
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

.method public static a(Lru/rustore/sdk/pay/internal/t3;Z)Lru/rustore/sdk/pay/internal/s3;
    .locals 2

    .line 1
    const-string v0, "bonusesState"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    instance-of v0, p0, Lru/rustore/sdk/pay/internal/t3$d;

    .line 7
    .line 8
    const/4 v1, 0x1

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    const/4 v0, 0x1

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    instance-of v0, p0, Lru/rustore/sdk/pay/internal/t3$a;

    .line 14
    .line 15
    :goto_0
    if-eqz v0, :cond_1

    .line 16
    .line 17
    goto :goto_2

    .line 18
    :cond_1
    instance-of v0, p0, Lru/rustore/sdk/pay/internal/t3$c;

    .line 19
    .line 20
    if-eqz v0, :cond_2

    .line 21
    .line 22
    goto :goto_1

    .line 23
    :cond_2
    instance-of v1, p0, Lru/rustore/sdk/pay/internal/t3$b;

    .line 24
    .line 25
    :goto_1
    if-eqz v1, :cond_3

    .line 26
    .line 27
    const/4 p0, 0x0

    .line 28
    return-object p0

    .line 29
    :cond_3
    :goto_2
    if-eqz p1, :cond_4

    .line 30
    .line 31
    sget-object p0, Lru/rustore/sdk/pay/internal/s3;->a:Lru/rustore/sdk/pay/internal/s3;

    .line 32
    .line 33
    return-object p0

    .line 34
    :cond_4
    sget-object p0, Lru/rustore/sdk/pay/internal/s3;->b:Lru/rustore/sdk/pay/internal/s3;

    .line 35
    .line 36
    return-object p0
.end method
