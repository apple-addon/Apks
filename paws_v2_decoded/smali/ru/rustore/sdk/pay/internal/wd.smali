.class public final Lru/rustore/sdk/pay/internal/wd;
.super Lkotlin/jvm/internal/Lambda;
.source "_"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# instance fields
.field public final synthetic a:Lru/rustore/sdk/pay/internal/xd;

.field public final synthetic b:Lru/rustore/sdk/pay/model/ProductPurchaseParams;

.field public final synthetic c:Lru/rustore/sdk/pay/internal/p$a;

.field public final synthetic d:Z


# direct methods
.method public constructor <init>(Lru/rustore/sdk/pay/internal/xd;Lru/rustore/sdk/pay/model/ProductPurchaseParams;Lru/rustore/sdk/pay/internal/p$a;Z)V
    .locals 0

    .line 1
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/wd;->a:Lru/rustore/sdk/pay/internal/xd;

    .line 2
    .line 3
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/wd;->b:Lru/rustore/sdk/pay/model/ProductPurchaseParams;

    .line 4
    .line 5
    iput-object p3, p0, Lru/rustore/sdk/pay/internal/wd;->c:Lru/rustore/sdk/pay/internal/p$a;

    .line 6
    .line 7
    iput-boolean p4, p0, Lru/rustore/sdk/pay/internal/wd;->d:Z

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
    .locals 13

    .line 1
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/wd;->a:Lru/rustore/sdk/pay/internal/xd;

    .line 2
    .line 3
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/xd;->b:Lru/rustore/sdk/pay/internal/m8;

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
    iget-object v2, p0, Lru/rustore/sdk/pay/internal/wd;->b:Lru/rustore/sdk/pay/model/ProductPurchaseParams;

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
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    iget-object v2, p0, Lru/rustore/sdk/pay/internal/wd;->a:Lru/rustore/sdk/pay/internal/xd;

    .line 36
    .line 37
    iget-object v3, p0, Lru/rustore/sdk/pay/internal/wd;->b:Lru/rustore/sdk/pay/model/ProductPurchaseParams;

    .line 38
    .line 39
    iget-object v4, p0, Lru/rustore/sdk/pay/internal/wd;->c:Lru/rustore/sdk/pay/internal/p$a;

    .line 40
    .line 41
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 42
    .line 43
    .line 44
    new-instance v2, Lorg/json/JSONObject;

    .line 45
    .line 46
    invoke-virtual {v3}, Lru/rustore/sdk/pay/model/ProductPurchaseParams;->getQuantity()Lru/rustore/sdk/pay/model/Quantity;

    .line 47
    .line 48
    .line 49
    move-result-object v5

    .line 50
    const/4 v6, 0x1

    .line 51
    if-eqz v5, :cond_0

    .line 52
    .line 53
    invoke-virtual {v5}, Lru/rustore/sdk/pay/model/Quantity;->getValue()I

    .line 54
    .line 55
    .line 56
    move-result v5

    .line 57
    goto :goto_0

    .line 58
    :cond_0
    const/4 v5, 0x1

    .line 59
    :goto_0
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 60
    .line 61
    .line 62
    move-result-object v5

    .line 63
    new-instance v7, Lkotlin/Pair;

    .line 64
    .line 65
    const-string v8, "quantity"

    .line 66
    .line 67
    invoke-direct {v7, v8, v5}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 68
    .line 69
    .line 70
    invoke-virtual {v3}, Lru/rustore/sdk/pay/model/ProductPurchaseParams;->getOrderId()Lru/rustore/sdk/pay/model/OrderId;

    .line 71
    .line 72
    .line 73
    move-result-object v5

    .line 74
    const/4 v8, 0x0

    .line 75
    if-eqz v5, :cond_1

    .line 76
    .line 77
    invoke-virtual {v5}, Lru/rustore/sdk/pay/model/OrderId;->getValue()Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object v5

    .line 81
    goto :goto_1

    .line 82
    :cond_1
    move-object v5, v8

    .line 83
    :goto_1
    new-instance v9, Lkotlin/Pair;

    .line 84
    .line 85
    const-string v10, "orderId"

    .line 86
    .line 87
    invoke-direct {v9, v10, v5}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 88
    .line 89
    .line 90
    invoke-virtual {v3}, Lru/rustore/sdk/pay/model/ProductPurchaseParams;->getDeveloperPayload()Lru/rustore/sdk/pay/model/DeveloperPayload;

    .line 91
    .line 92
    .line 93
    move-result-object v5

    .line 94
    if-eqz v5, :cond_2

    .line 95
    .line 96
    invoke-virtual {v5}, Lru/rustore/sdk/pay/model/DeveloperPayload;->getValue()Ljava/lang/String;

    .line 97
    .line 98
    .line 99
    move-result-object v5

    .line 100
    goto :goto_2

    .line 101
    :cond_2
    move-object v5, v8

    .line 102
    :goto_2
    new-instance v10, Lkotlin/Pair;

    .line 103
    .line 104
    const-string v11, "developerPayload"

    .line 105
    .line 106
    invoke-direct {v10, v11, v5}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 107
    .line 108
    .line 109
    invoke-virtual {v3}, Lru/rustore/sdk/pay/model/ProductPurchaseParams;->getAppUserId()Lru/rustore/sdk/pay/model/AppUserId;

    .line 110
    .line 111
    .line 112
    move-result-object v5

    .line 113
    if-eqz v5, :cond_3

    .line 114
    .line 115
    invoke-virtual {v5}, Lru/rustore/sdk/pay/model/AppUserId;->getValue()Ljava/lang/String;

    .line 116
    .line 117
    .line 118
    move-result-object v5

    .line 119
    goto :goto_3

    .line 120
    :cond_3
    move-object v5, v8

    .line 121
    :goto_3
    new-instance v11, Lkotlin/Pair;

    .line 122
    .line 123
    const-string v12, "appUserId"

    .line 124
    .line 125
    invoke-direct {v11, v12, v5}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 126
    .line 127
    .line 128
    invoke-virtual {v3}, Lru/rustore/sdk/pay/model/ProductPurchaseParams;->getAppUserEmail()Lru/rustore/sdk/pay/model/AppUserEmail;

    .line 129
    .line 130
    .line 131
    move-result-object v3

    .line 132
    if-eqz v3, :cond_4

    .line 133
    .line 134
    invoke-virtual {v3}, Lru/rustore/sdk/pay/model/AppUserEmail;->getValue()Ljava/lang/String;

    .line 135
    .line 136
    .line 137
    move-result-object v8

    .line 138
    :cond_4
    new-instance v3, Lkotlin/Pair;

    .line 139
    .line 140
    const-string v5, "appUserEmail"

    .line 141
    .line 142
    invoke-direct {v3, v5, v8}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 143
    .line 144
    .line 145
    instance-of v5, v4, Lru/rustore/sdk/pay/internal/p$a$a;

    .line 146
    .line 147
    if-eqz v5, :cond_5

    .line 148
    .line 149
    const-string v4, "ONE_STEP"

    .line 150
    .line 151
    goto :goto_4

    .line 152
    :cond_5
    instance-of v4, v4, Lru/rustore/sdk/pay/internal/p$a$b;

    .line 153
    .line 154
    if-eqz v4, :cond_7

    .line 155
    .line 156
    const-string v4, "TWO_STEP"

    .line 157
    .line 158
    :goto_4
    new-instance v5, Lkotlin/Pair;

    .line 159
    .line 160
    const-string v8, "preferredPurchaseType"

    .line 161
    .line 162
    invoke-direct {v5, v8, v4}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 163
    .line 164
    .line 165
    sget-object v4, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 166
    .line 167
    new-instance v8, Lkotlin/Pair;

    .line 168
    .line 169
    const-string v12, "acknowledgeSupported"

    .line 170
    .line 171
    invoke-direct {v8, v12, v4}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 172
    .line 173
    .line 174
    const/4 v4, 0x7

    .line 175
    new-array v4, v4, [Lkotlin/Pair;

    .line 176
    .line 177
    const/4 v12, 0x0

    .line 178
    aput-object v7, v4, v12

    .line 179
    .line 180
    aput-object v9, v4, v6

    .line 181
    .line 182
    const/4 v7, 0x2

    .line 183
    aput-object v10, v4, v7

    .line 184
    .line 185
    const/4 v7, 0x3

    .line 186
    aput-object v11, v4, v7

    .line 187
    .line 188
    const/4 v7, 0x4

    .line 189
    aput-object v3, v4, v7

    .line 190
    .line 191
    const/4 v3, 0x5

    .line 192
    aput-object v5, v4, v3

    .line 193
    .line 194
    const/4 v3, 0x6

    .line 195
    aput-object v8, v4, v3

    .line 196
    .line 197
    invoke-static {v4}, Lkotlin/collections/MapsKt;->Х([Lkotlin/Pair;)Ljava/util/Map;

    .line 198
    .line 199
    .line 200
    move-result-object v3

    .line 201
    invoke-direct {v2, v3}, Lorg/json/JSONObject;-><init>(Ljava/util/Map;)V

    .line 202
    .line 203
    .line 204
    invoke-virtual {v2}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    .line 205
    .line 206
    .line 207
    move-result-object v2

    .line 208
    const-string v3, "\\"

    .line 209
    .line 210
    const-string v4, ""

    .line 211
    .line 212
    invoke-static {v2, v3, v4}, Lkotlin/text/StringsKt;->d(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 213
    .line 214
    .line 215
    move-result-object v2

    .line 216
    iget-boolean v3, p0, Lru/rustore/sdk/pay/internal/wd;->d:Z

    .line 217
    .line 218
    new-instance v4, Lkotlin/collections/builders/MapBuilder;

    .line 219
    .line 220
    invoke-direct {v4}, Lkotlin/collections/builders/MapBuilder;-><init>()V

    .line 221
    .line 222
    .line 223
    if-eqz v0, :cond_6

    .line 224
    .line 225
    iget-object v0, v0, Lru/rustore/sdk/install/identifier/model/InstallationId;->В:Ljava/lang/String;

    .line 226
    .line 227
    const-string v5, "rustore-install-id"

    .line 228
    .line 229
    invoke-virtual {v4, v5, v0}, Lkotlin/collections/builders/MapBuilder;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 230
    .line 231
    .line 232
    move-result-object v0

    .line 233
    check-cast v0, Ljava/lang/String;

    .line 234
    .line 235
    :cond_6
    xor-int/lit8 v0, v3, 0x1

    .line 236
    .line 237
    invoke-static {v0}, Ljava/lang/String;->valueOf(Z)Ljava/lang/String;

    .line 238
    .line 239
    .line 240
    move-result-object v0

    .line 241
    const-string v3, "rustore-loyalty-disabled"

    .line 242
    .line 243
    invoke-virtual {v4, v3, v0}, Lkotlin/collections/builders/MapBuilder;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 244
    .line 245
    .line 246
    invoke-virtual {v4}, Lkotlin/collections/builders/MapBuilder;->build()Lkotlin/collections/builders/MapBuilder;

    .line 247
    .line 248
    .line 249
    move-result-object v0

    .line 250
    new-instance v3, Lru/rustore/sdk/pay/internal/ym$b;

    .line 251
    .line 252
    invoke-direct {v3, v1, v0, v2}, Lru/rustore/sdk/pay/internal/ym$b;-><init>(Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;)V

    .line 253
    .line 254
    .line 255
    return-object v3

    .line 256
    :cond_7
    new-instance v0, Lׅ/zm;

    .line 257
    .line 258
    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    .line 259
    .line 260
    .line 261
    throw v0
.end method
