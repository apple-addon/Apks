.class public final Lru/rustore/sdk/pay/internal/e;
.super Lkotlin/jvm/internal/Lambda;
.source "_"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# instance fields
.field public final synthetic a:Lru/rustore/sdk/pay/model/PurchaseId;

.field public final synthetic b:Lru/rustore/sdk/pay/internal/g;

.field public final synthetic c:Lru/rustore/sdk/pay/model/AcknowledgementState;

.field public final synthetic d:Lru/rustore/sdk/pay/model/DeveloperPayload;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/pay/model/PurchaseId;Lru/rustore/sdk/pay/internal/g;Lru/rustore/sdk/pay/model/AcknowledgementState;Lru/rustore/sdk/pay/model/DeveloperPayload;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/e;->a:Lru/rustore/sdk/pay/model/PurchaseId;

    .line 2
    .line 3
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/e;->b:Lru/rustore/sdk/pay/internal/g;

    .line 4
    .line 5
    iput-object p3, p0, Lru/rustore/sdk/pay/internal/e;->c:Lru/rustore/sdk/pay/model/AcknowledgementState;

    .line 6
    .line 7
    iput-object p4, p0, Lru/rustore/sdk/pay/internal/e;->d:Lru/rustore/sdk/pay/model/DeveloperPayload;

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
    .locals 6

    .line 1
    new-instance v0, Lru/rustore/sdk/pay/internal/ym$c;

    .line 2
    .line 3
    new-instance v1, Ljava/lang/StringBuilder;

    .line 4
    .line 5
    const-string v2, "api/v1/purchases/"

    .line 6
    .line 7
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    iget-object v2, p0, Lru/rustore/sdk/pay/internal/e;->a:Lru/rustore/sdk/pay/model/PurchaseId;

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
    const-string v2, "/acknowledge"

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
    iget-object v2, p0, Lru/rustore/sdk/pay/internal/e;->b:Lru/rustore/sdk/pay/internal/g;

    .line 29
    .line 30
    iget-object v3, p0, Lru/rustore/sdk/pay/internal/e;->c:Lru/rustore/sdk/pay/model/AcknowledgementState;

    .line 31
    .line 32
    iget-object v4, p0, Lru/rustore/sdk/pay/internal/e;->d:Lru/rustore/sdk/pay/model/DeveloperPayload;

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
    invoke-virtual {v3}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v3

    .line 46
    const-string v5, "acknowledgementState"

    .line 47
    .line 48
    invoke-virtual {v2, v5, v3}, Lkotlin/collections/builders/MapBuilder;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    if-eqz v4, :cond_0

    .line 52
    .line 53
    invoke-virtual {v4}, Lru/rustore/sdk/pay/model/DeveloperPayload;->getValue()Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object v3

    .line 57
    goto :goto_0

    .line 58
    :cond_0
    const/4 v3, 0x0

    .line 59
    :goto_0
    const-string v4, "developerPayload"

    .line 60
    .line 61
    invoke-virtual {v2, v4, v3}, Lkotlin/collections/builders/MapBuilder;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 62
    .line 63
    .line 64
    invoke-virtual {v2}, Lkotlin/collections/builders/MapBuilder;->build()Lkotlin/collections/builders/MapBuilder;

    .line 65
    .line 66
    .line 67
    move-result-object v2

    .line 68
    new-instance v3, Lorg/json/JSONObject;

    .line 69
    .line 70
    invoke-direct {v3, v2}, Lorg/json/JSONObject;-><init>(Ljava/util/Map;)V

    .line 71
    .line 72
    .line 73
    invoke-virtual {v3}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object v2

    .line 77
    invoke-direct {v0, v1, v2}, Lru/rustore/sdk/pay/internal/ym$c;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 78
    .line 79
    .line 80
    return-object v0
.end method
