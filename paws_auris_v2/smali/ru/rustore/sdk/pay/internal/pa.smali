.class public final Lru/rustore/sdk/pay/internal/pa;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public final a:Lru/rustore/sdk/pay/internal/ob;

.field public final b:Lru/rustore/sdk/pay/internal/ra;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/pay/internal/ob;Lru/rustore/sdk/pay/internal/ra;)V
    .locals 1

    .line 1
    const-string v0, "httpClient"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "deserializer"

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
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/pa;->a:Lru/rustore/sdk/pay/internal/ob;

    .line 15
    .line 16
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/pa;->b:Lru/rustore/sdk/pay/internal/ra;

    .line 17
    .line 18
    return-void
.end method

.method public static final a(Lru/rustore/sdk/pay/internal/pa;Lru/rustore/sdk/pay/internal/n9;)Lru/rustore/sdk/pay/internal/qa;
    .locals 6

    .line 1
    iget-object p0, p0, Lru/rustore/sdk/pay/internal/pa;->b:Lru/rustore/sdk/pay/internal/ra;

    .line 2
    .line 3
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/n9;->c:Ljava/lang/String;

    .line 4
    .line 5
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    .line 7
    .line 8
    const-string p0, "jsonString"

    .line 9
    .line 10
    invoke-static {p1, p0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    new-instance p0, Lorg/json/JSONObject;

    .line 14
    .line 15
    invoke-direct {p0, p1}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    const-string p1, "body"

    .line 19
    .line 20
    invoke-virtual {p0, p1}, Lorg/json/JSONObject;->getJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    new-instance v0, Lru/rustore/sdk/pay/internal/qa;

    .line 25
    .line 26
    const-string p1, "purchaseId"

    .line 27
    .line 28
    invoke-virtual {p0, p1}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    const-string p1, "invoiceId"

    .line 33
    .line 34
    invoke-virtual {p0, p1}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v2

    .line 38
    const-string p1, "paymentUrl"

    .line 39
    .line 40
    invoke-static {p0, p1}, Lru/rustore/sdk/pay/internal/r8;->a(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v3

    .line 44
    const-string p1, "purchaseStatus"

    .line 45
    .line 46
    invoke-virtual {p0, p1}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object v4

    .line 50
    const-string p1, "purchaseType"

    .line 51
    .line 52
    invoke-virtual {p0, p1}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object v5

    .line 56
    invoke-direct/range {v0 .. v5}, Lru/rustore/sdk/pay/internal/qa;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 57
    .line 58
    .line 59
    return-object v0
.end method
