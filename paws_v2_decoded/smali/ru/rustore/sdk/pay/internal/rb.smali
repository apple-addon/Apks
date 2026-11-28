.class public final Lru/rustore/sdk/pay/internal/rb;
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

.method public static a(Lorg/json/JSONObject;)Lru/rustore/sdk/pay/internal/tb;
    .locals 10

    .line 1
    const-string v0, "jsonObject"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v1, Lru/rustore/sdk/pay/internal/tb;

    .line 7
    .line 8
    const-string v0, "paymentMethod"

    .line 9
    .line 10
    invoke-virtual {p0, v0}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v2

    .line 14
    :try_start_0
    const-string v0, "bindingId"

    .line 15
    .line 16
    invoke-virtual {p0, v0}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v4

    .line 20
    const-string v0, "bankIcon"

    .line 21
    .line 22
    invoke-virtual {p0, v0}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v5

    .line 26
    const-string v0, "paymentSystemIcon"

    .line 27
    .line 28
    invoke-virtual {p0, v0}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v7

    .line 32
    const-string v0, "paymentSystem"

    .line 33
    .line 34
    invoke-static {p0, v0}, Lru/rustore/sdk/pay/internal/r8;->a(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v8

    .line 38
    const-string v0, "maskedNumber"

    .line 39
    .line 40
    invoke-static {p0, v0}, Lru/rustore/sdk/pay/internal/r8;->a(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v6

    .line 44
    const-string v0, "bankName"

    .line 45
    .line 46
    invoke-static {p0, v0}, Lru/rustore/sdk/pay/internal/r8;->a(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object v9

    .line 50
    new-instance v3, Lru/rustore/sdk/pay/internal/m3;

    .line 51
    .line 52
    invoke-direct/range {v3 .. v9}, Lru/rustore/sdk/pay/internal/m3;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 53
    .line 54
    .line 55
    goto :goto_0

    .line 56
    :catchall_0
    move-exception v0

    .line 57
    move-object p0, v0

    .line 58
    invoke-static {p0}, Lkotlin/LazyKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    .line 59
    .line 60
    .line 61
    move-result-object v3

    .line 62
    :goto_0
    instance-of p0, v3, Lkotlin/Result$Failure;

    .line 63
    .line 64
    if-eqz p0, :cond_0

    .line 65
    .line 66
    const/4 v3, 0x0

    .line 67
    :cond_0
    check-cast v3, Lru/rustore/sdk/pay/internal/m3;

    .line 68
    .line 69
    invoke-direct {v1, v2, v3}, Lru/rustore/sdk/pay/internal/tb;-><init>(Ljava/lang/String;Lru/rustore/sdk/pay/internal/m3;)V

    .line 70
    .line 71
    .line 72
    return-object v1
.end method
