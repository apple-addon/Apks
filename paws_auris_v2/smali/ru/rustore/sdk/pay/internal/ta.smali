.class public final Lru/rustore/sdk/pay/internal/ta;
.super Lkotlin/jvm/internal/Lambda;
.source "_"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Lru/rustore/sdk/pay/internal/ua;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/pay/internal/ua;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/ta;->a:Lru/rustore/sdk/pay/internal/ua;

    .line 2
    .line 3
    const/4 p1, 0x1

    .line 4
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/Lambda;-><init>(I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    .line 1
    check-cast p1, Lru/rustore/sdk/pay/internal/n9;

    .line 2
    .line 3
    const-string v0, "response"

    .line 4
    .line 5
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/ta;->a:Lru/rustore/sdk/pay/internal/ua;

    .line 9
    .line 10
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/ua;->b:Lru/rustore/sdk/pay/internal/va;

    .line 11
    .line 12
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/n9;->c:Ljava/lang/String;

    .line 13
    .line 14
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 15
    .line 16
    .line 17
    const-string v1, "jsonString"

    .line 18
    .line 19
    invoke-static {p1, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    new-instance v1, Lorg/json/JSONObject;

    .line 23
    .line 24
    invoke-direct {v1, p1}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    const-string p1, "body"

    .line 28
    .line 29
    invoke-virtual {v1, p1}, Lorg/json/JSONObject;->getJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    const-string v1, "paymentMethods"

    .line 34
    .line 35
    invoke-virtual {p1, v1}, Lorg/json/JSONObject;->getJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    const-string v2, "discount"

    .line 40
    .line 41
    invoke-virtual {p1, v2}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 42
    .line 43
    .line 44
    move-result-object v2

    .line 45
    iget-object v3, v0, Lru/rustore/sdk/pay/internal/va;->a:Lru/rustore/sdk/pay/internal/zb;

    .line 46
    .line 47
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 48
    .line 49
    .line 50
    const-string v4, "availablePaymentMethods"

    .line 51
    .line 52
    invoke-virtual {v1, v4}, Lorg/json/JSONObject;->getJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    .line 53
    .line 54
    .line 55
    move-result-object v4

    .line 56
    invoke-static {}, Lkotlin/collections/CollectionsKt;->у()Lkotlin/collections/builders/ListBuilder;

    .line 57
    .line 58
    .line 59
    move-result-object v5

    .line 60
    invoke-virtual {v4}, Lorg/json/JSONArray;->length()I

    .line 61
    .line 62
    .line 63
    move-result v6

    .line 64
    const/4 v7, 0x0

    .line 65
    :goto_0
    if-ge v7, v6, :cond_0

    .line 66
    .line 67
    iget-object v8, v3, Lru/rustore/sdk/pay/internal/zb;->a:Lru/rustore/sdk/pay/internal/rb;

    .line 68
    .line 69
    invoke-virtual {v4, v7}, Lorg/json/JSONArray;->getJSONObject(I)Lorg/json/JSONObject;

    .line 70
    .line 71
    .line 72
    move-result-object v9

    .line 73
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 74
    .line 75
    .line 76
    invoke-static {v9}, Lru/rustore/sdk/pay/internal/rb;->a(Lorg/json/JSONObject;)Lru/rustore/sdk/pay/internal/tb;

    .line 77
    .line 78
    .line 79
    move-result-object v8

    .line 80
    invoke-virtual {v5, v8}, Lkotlin/collections/builders/ListBuilder;->add(Ljava/lang/Object;)Z

    .line 81
    .line 82
    .line 83
    add-int/lit8 v7, v7, 0x1

    .line 84
    .line 85
    goto :goto_0

    .line 86
    :cond_0
    invoke-virtual {v5}, Lkotlin/collections/builders/ListBuilder;->build()Lkotlin/collections/builders/ListBuilder;

    .line 87
    .line 88
    .line 89
    move-result-object v4

    .line 90
    :try_start_0
    iget-object v3, v3, Lru/rustore/sdk/pay/internal/zb;->a:Lru/rustore/sdk/pay/internal/rb;

    .line 91
    .line 92
    const-string v5, "selectedPaymentMethod"

    .line 93
    .line 94
    invoke-virtual {v1, v5}, Lorg/json/JSONObject;->getJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 95
    .line 96
    .line 97
    move-result-object v1

    .line 98
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 99
    .line 100
    .line 101
    invoke-static {v1}, Lru/rustore/sdk/pay/internal/rb;->a(Lorg/json/JSONObject;)Lru/rustore/sdk/pay/internal/tb;

    .line 102
    .line 103
    .line 104
    move-result-object v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 105
    goto :goto_1

    .line 106
    :catchall_0
    move-exception v1

    .line 107
    invoke-static {v1}, Lkotlin/LazyKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    .line 108
    .line 109
    .line 110
    move-result-object v1

    .line 111
    :goto_1
    instance-of v3, v1, Lkotlin/Result$Failure;

    .line 112
    .line 113
    const/4 v5, 0x0

    .line 114
    if-eqz v3, :cond_1

    .line 115
    .line 116
    move-object v1, v5

    .line 117
    :cond_1
    check-cast v1, Lru/rustore/sdk/pay/internal/tb;

    .line 118
    .line 119
    new-instance v3, Lru/rustore/sdk/pay/internal/ac;

    .line 120
    .line 121
    invoke-direct {v3, v4, v1}, Lru/rustore/sdk/pay/internal/ac;-><init>(Ljava/util/List;Lru/rustore/sdk/pay/internal/tb;)V

    .line 122
    .line 123
    .line 124
    if-eqz v2, :cond_2

    .line 125
    .line 126
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/va;->b:Lru/rustore/sdk/pay/internal/r5;

    .line 127
    .line 128
    invoke-virtual {v0, v2}, Lru/rustore/sdk/pay/internal/r5;->a(Lorg/json/JSONObject;)Lru/rustore/sdk/pay/internal/s5;

    .line 129
    .line 130
    .line 131
    move-result-object v5

    .line 132
    :cond_2
    const-string v0, "pspConsentStatus"

    .line 133
    .line 134
    invoke-static {p1, v0}, Lru/rustore/sdk/pay/internal/r8;->a(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 135
    .line 136
    .line 137
    move-result-object p1

    .line 138
    new-instance v0, Lru/rustore/sdk/pay/internal/db;

    .line 139
    .line 140
    invoke-direct {v0, v3, v5, p1}, Lru/rustore/sdk/pay/internal/db;-><init>(Lru/rustore/sdk/pay/internal/ac;Lru/rustore/sdk/pay/internal/s5;Ljava/lang/String;)V

    .line 141
    .line 142
    .line 143
    return-object v0
.end method
