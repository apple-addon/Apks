.class public final Lru/rustore/sdk/pay/internal/iq;
.super Lkotlin/jvm/internal/Lambda;
.source "_"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# instance fields
.field public final synthetic a:Lru/rustore/sdk/pay/internal/lq;

.field public final synthetic b:Lru/rustore/sdk/pay/internal/n9;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/pay/internal/lq;Lru/rustore/sdk/pay/internal/n9;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/iq;->a:Lru/rustore/sdk/pay/internal/lq;

    .line 2
    .line 3
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/iq;->b:Lru/rustore/sdk/pay/internal/n9;

    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/Lambda;-><init>(I)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 6

    .line 1
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/iq;->a:Lru/rustore/sdk/pay/internal/lq;

    .line 2
    .line 3
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/lq;->b:Lru/rustore/sdk/pay/internal/gq;

    .line 4
    .line 5
    iget-object v1, p0, Lru/rustore/sdk/pay/internal/iq;->b:Lru/rustore/sdk/pay/internal/n9;

    .line 6
    .line 7
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/n9;->c:Ljava/lang/String;

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    .line 11
    .line 12
    const-string v0, "jsonString"

    .line 13
    .line 14
    invoke-static {v1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    new-instance v0, Lorg/json/JSONObject;

    .line 18
    .line 19
    invoke-direct {v0, v1}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    new-instance v1, Lru/rustore/sdk/pay/internal/hq;

    .line 23
    .line 24
    const-string v2, "signatureKeyId"

    .line 25
    .line 26
    invoke-virtual {v0, v2}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v2

    .line 30
    const-string v3, "signature"

    .line 31
    .line 32
    invoke-virtual {v0, v3}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v3

    .line 36
    const-string v4, "body"

    .line 37
    .line 38
    invoke-virtual {v0, v4}, Lorg/json/JSONObject;->get(Ljava/lang/String;)Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    const-string v4, "\\/"

    .line 47
    .line 48
    const-string v5, "/"

    .line 49
    .line 50
    invoke-static {v0, v4, v5}, Lkotlin/text/StringsKt;->d(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    invoke-direct {v1, v2, v3, v0}, Lru/rustore/sdk/pay/internal/hq;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    return-object v1
.end method
