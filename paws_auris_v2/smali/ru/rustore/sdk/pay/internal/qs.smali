.class public final Lru/rustore/sdk/pay/internal/qs;
.super Lkotlin/jvm/internal/Lambda;
.source "_"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# instance fields
.field public final synthetic a:Lru/rustore/sdk/pay/internal/rs;

.field public final synthetic b:Lru/rustore/sdk/pay/model/ProductPurchaseParams;

.field public final synthetic c:Z


# direct methods
.method public constructor <init>(Lru/rustore/sdk/pay/internal/rs;Lru/rustore/sdk/pay/model/ProductPurchaseParams;Z)V
    .locals 0

    .line 1
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/qs;->a:Lru/rustore/sdk/pay/internal/rs;

    .line 2
    .line 3
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/qs;->b:Lru/rustore/sdk/pay/model/ProductPurchaseParams;

    .line 4
    .line 5
    iput-boolean p3, p0, Lru/rustore/sdk/pay/internal/qs;->c:Z

    .line 6
    .line 7
    const/4 p1, 0x0

    .line 8
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/Lambda;-><init>(I)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 12

    .line 1
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/qs;->a:Lru/rustore/sdk/pay/internal/rs;

    .line 2
    .line 3
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/rs;->b:Lru/rustore/sdk/pay/internal/m8;

    .line 4
    .line 5
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/m8;->a:Lru/rustore/sdk/install/identifier/InstallIdentifierClient;

    .line 6
    .line 7
    invoke-virtual {v0}, Lru/rustore/sdk/install/identifier/InstallIdentifierClient;->getInstallationId()Lru/rustore/sdk/install/identifier/model/InstallationId;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    new-instance v1, Ljava/lang/StringBuilder;

    .line 12
    .line 13
    const-string v2, "api/v2/purchases/products/"

    .line 14
    .line 15
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    iget-object v2, p0, Lru/rustore/sdk/pay/internal/qs;->b:Lru/rustore/sdk/pay/model/ProductPurchaseParams;

    .line 19
    .line 20
    invoke-virtual {v2}, Lru/rustore/sdk/pay/model/ProductPurchaseParams;->getProductId()Lru/rustore/sdk/pay/model/ProductId;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    invoke-virtual {v2}, Lru/rustore/sdk/pay/model/ProductId;->getValue()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v2

    .line 28
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    const-string v2, "/twoStepPayment"

    .line 32
    .line 33
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    iget-object v2, p0, Lru/rustore/sdk/pay/internal/qs;->a:Lru/rustore/sdk/pay/internal/rs;

    .line 41
    .line 42
    iget-object v3, p0, Lru/rustore/sdk/pay/internal/qs;->b:Lru/rustore/sdk/pay/model/ProductPurchaseParams;

    .line 43
    .line 44
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 45
    .line 46
    .line 47
    new-instance v2, Lorg/json/JSONObject;

    .line 48
    .line 49
    invoke-virtual {v3}, Lru/rustore/sdk/pay/model/ProductPurchaseParams;->getQuantity()Lru/rustore/sdk/pay/model/Quantity;

    .line 50
    .line 51
    .line 52
    move-result-object v4

    .line 53
    const/4 v5, 0x1

    .line 54
    if-eqz v4, :cond_0

    .line 55
    .line 56
    invoke-virtual {v4}, Lru/rustore/sdk/pay/model/Quantity;->getValue()I

    .line 57
    .line 58
    .line 59
    move-result v4

    .line 60
    goto :goto_0

    .line 61
    :cond_0
    const/4 v4, 0x1

    .line 62
    :goto_0
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 63
    .line 64
    .line 65
    move-result-object v4

    .line 66
    new-instance v6, Lkotlin/Pair;

    .line 67
    .line 68
    const-string v7, "quantity"

    .line 69
    .line 70
    invoke-direct {v6, v7, v4}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 71
    .line 72
    .line 73
    invoke-virtual {v3}, Lru/rustore/sdk/pay/model/ProductPurchaseParams;->getOrderId()Lru/rustore/sdk/pay/model/OrderId;

    .line 74
    .line 75
    .line 76
    move-result-object v4

    .line 77
    const/4 v7, 0x0

    .line 78
    if-eqz v4, :cond_1

    .line 79
    .line 80
    invoke-virtual {v4}, Lru/rustore/sdk/pay/model/OrderId;->getValue()Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    move-result-object v4

    .line 84
    goto :goto_1

    .line 85
    :cond_1
    move-object v4, v7

    .line 86
    :goto_1
    new-instance v8, Lkotlin/Pair;

    .line 87
    .line 88
    const-string v9, "orderId"

    .line 89
    .line 90
    invoke-direct {v8, v9, v4}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 91
    .line 92
    .line 93
    invoke-virtual {v3}, Lru/rustore/sdk/pay/model/ProductPurchaseParams;->getDeveloperPayload()Lru/rustore/sdk/pay/model/DeveloperPayload;

    .line 94
    .line 95
    .line 96
    move-result-object v4

    .line 97
    if-eqz v4, :cond_2

    .line 98
    .line 99
    invoke-virtual {v4}, Lru/rustore/sdk/pay/model/DeveloperPayload;->getValue()Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    move-result-object v4

    .line 103
    goto :goto_2

    .line 104
    :cond_2
    move-object v4, v7

    .line 105
    :goto_2
    new-instance v9, Lkotlin/Pair;

    .line 106
    .line 107
    const-string v10, "developerPayload"

    .line 108
    .line 109
    invoke-direct {v9, v10, v4}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 110
    .line 111
    .line 112
    invoke-virtual {v3}, Lru/rustore/sdk/pay/model/ProductPurchaseParams;->getAppUserId()Lru/rustore/sdk/pay/model/AppUserId;

    .line 113
    .line 114
    .line 115
    move-result-object v4

    .line 116
    if-eqz v4, :cond_3

    .line 117
    .line 118
    invoke-virtual {v4}, Lru/rustore/sdk/pay/model/AppUserId;->getValue()Ljava/lang/String;

    .line 119
    .line 120
    .line 121
    move-result-object v4

    .line 122
    goto :goto_3

    .line 123
    :cond_3
    move-object v4, v7

    .line 124
    :goto_3
    new-instance v10, Lkotlin/Pair;

    .line 125
    .line 126
    const-string v11, "appUserId"

    .line 127
    .line 128
    invoke-direct {v10, v11, v4}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 129
    .line 130
    .line 131
    invoke-virtual {v3}, Lru/rustore/sdk/pay/model/ProductPurchaseParams;->getAppUserEmail()Lru/rustore/sdk/pay/model/AppUserEmail;

    .line 132
    .line 133
    .line 134
    move-result-object v3

    .line 135
    if-eqz v3, :cond_4

    .line 136
    .line 137
    invoke-virtual {v3}, Lru/rustore/sdk/pay/model/AppUserEmail;->getValue()Ljava/lang/String;

    .line 138
    .line 139
    .line 140
    move-result-object v7

    .line 141
    :cond_4
    new-instance v3, Lkotlin/Pair;

    .line 142
    .line 143
    const-string v4, "appUserEmail"

    .line 144
    .line 145
    invoke-direct {v3, v4, v7}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 146
    .line 147
    .line 148
    sget-object v4, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 149
    .line 150
    new-instance v7, Lkotlin/Pair;

    .line 151
    .line 152
    const-string v11, "acknowledgeSupported"

    .line 153
    .line 154
    invoke-direct {v7, v11, v4}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 155
    .line 156
    .line 157
    const/4 v4, 0x6

    .line 158
    new-array v4, v4, [Lkotlin/Pair;

    .line 159
    .line 160
    const/4 v11, 0x0

    .line 161
    aput-object v6, v4, v11

    .line 162
    .line 163
    aput-object v8, v4, v5

    .line 164
    .line 165
    const/4 v6, 0x2

    .line 166
    aput-object v9, v4, v6

    .line 167
    .line 168
    const/4 v6, 0x3

    .line 169
    aput-object v10, v4, v6

    .line 170
    .line 171
    const/4 v6, 0x4

    .line 172
    aput-object v3, v4, v6

    .line 173
    .line 174
    const/4 v3, 0x5

    .line 175
    aput-object v7, v4, v3

    .line 176
    .line 177
    invoke-static {v4}, Lkotlin/collections/MapsKt;->Х([Lkotlin/Pair;)Ljava/util/Map;

    .line 178
    .line 179
    .line 180
    move-result-object v3

    .line 181
    invoke-direct {v2, v3}, Lorg/json/JSONObject;-><init>(Ljava/util/Map;)V

    .line 182
    .line 183
    .line 184
    invoke-virtual {v2}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    .line 185
    .line 186
    .line 187
    move-result-object v2

    .line 188
    const-string v3, "\\"

    .line 189
    .line 190
    const-string v4, ""

    .line 191
    .line 192
    invoke-static {v2, v3, v4}, Lkotlin/text/StringsKt;->d(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 193
    .line 194
    .line 195
    move-result-object v2

    .line 196
    iget-boolean v3, p0, Lru/rustore/sdk/pay/internal/qs;->c:Z

    .line 197
    .line 198
    new-instance v4, Lkotlin/collections/builders/MapBuilder;

    .line 199
    .line 200
    invoke-direct {v4}, Lkotlin/collections/builders/MapBuilder;-><init>()V

    .line 201
    .line 202
    .line 203
    if-eqz v0, :cond_5

    .line 204
    .line 205
    iget-object v0, v0, Lru/rustore/sdk/install/identifier/model/InstallationId;->В:Ljava/lang/String;

    .line 206
    .line 207
    const-string v6, "rustore-install-id"

    .line 208
    .line 209
    invoke-virtual {v4, v6, v0}, Lkotlin/collections/builders/MapBuilder;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 210
    .line 211
    .line 212
    move-result-object v0

    .line 213
    check-cast v0, Ljava/lang/String;

    .line 214
    .line 215
    :cond_5
    xor-int/lit8 v0, v3, 0x1

    .line 216
    .line 217
    invoke-static {v0}, Ljava/lang/String;->valueOf(Z)Ljava/lang/String;

    .line 218
    .line 219
    .line 220
    move-result-object v0

    .line 221
    const-string v3, "rustore-loyalty-disabled"

    .line 222
    .line 223
    invoke-virtual {v4, v3, v0}, Lkotlin/collections/builders/MapBuilder;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 224
    .line 225
    .line 226
    invoke-virtual {v4}, Lkotlin/collections/builders/MapBuilder;->build()Lkotlin/collections/builders/MapBuilder;

    .line 227
    .line 228
    .line 229
    move-result-object v0

    .line 230
    new-instance v3, Lru/rustore/sdk/pay/internal/ym$b;

    .line 231
    .line 232
    invoke-direct {v3, v1, v0, v2}, Lru/rustore/sdk/pay/internal/ym$b;-><init>(Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;)V

    .line 233
    .line 234
    .line 235
    return-object v3
.end method
