.class public final Lru/rustore/sdk/pay/internal/r5;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public final a:Lru/rustore/sdk/pay/internal/h5;

.field public final b:Lru/rustore/sdk/pay/internal/o3;

.field public final c:Lru/rustore/sdk/pay/internal/d6;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/pay/internal/h5;Lru/rustore/sdk/pay/internal/o3;Lru/rustore/sdk/pay/internal/d6;)V
    .locals 1

    .line 1
    const-string v0, "couponsDeserializer"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "bonusesDeserializer"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "discountInfoDeserializer"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 17
    .line 18
    .line 19
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/r5;->a:Lru/rustore/sdk/pay/internal/h5;

    .line 20
    .line 21
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/r5;->b:Lru/rustore/sdk/pay/internal/o3;

    .line 22
    .line 23
    iput-object p3, p0, Lru/rustore/sdk/pay/internal/r5;->c:Lru/rustore/sdk/pay/internal/d6;

    .line 24
    .line 25
    return-void
.end method


# virtual methods
.method public final a(Lorg/json/JSONObject;)Lru/rustore/sdk/pay/internal/s5;
    .locals 25

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    const-string v2, "discountJson"

    .line 6
    .line 7
    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    const-string v2, "coupons"

    .line 11
    .line 12
    invoke-virtual {v1, v2}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 13
    .line 14
    .line 15
    move-result-object v2

    .line 16
    const-string v3, "bonuses"

    .line 17
    .line 18
    invoke-virtual {v1, v3}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 19
    .line 20
    .line 21
    move-result-object v3

    .line 22
    const-string v4, "summary"

    .line 23
    .line 24
    invoke-virtual {v1, v4}, Lorg/json/JSONObject;->getJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    const-string v5, "state"

    .line 29
    .line 30
    if-eqz v2, :cond_2

    .line 31
    .line 32
    iget-object v6, v0, Lru/rustore/sdk/pay/internal/r5;->a:Lru/rustore/sdk/pay/internal/h5;

    .line 33
    .line 34
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 35
    .line 36
    .line 37
    new-instance v7, Lru/rustore/sdk/pay/internal/g5;

    .line 38
    .line 39
    iget-object v6, v6, Lru/rustore/sdk/pay/internal/h5;->a:Lru/rustore/sdk/pay/internal/q4;

    .line 40
    .line 41
    const-string v8, "available"

    .line 42
    .line 43
    invoke-virtual {v2, v8}, Lorg/json/JSONObject;->getJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    .line 44
    .line 45
    .line 46
    move-result-object v8

    .line 47
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 48
    .line 49
    .line 50
    invoke-static {}, Lkotlin/collections/CollectionsKt;->у()Lkotlin/collections/builders/ListBuilder;

    .line 51
    .line 52
    .line 53
    move-result-object v6

    .line 54
    invoke-virtual {v8}, Lorg/json/JSONArray;->length()I

    .line 55
    .line 56
    .line 57
    move-result v9

    .line 58
    const/4 v11, 0x0

    .line 59
    :goto_0
    const-string v12, "id"

    .line 60
    .line 61
    if-ge v11, v9, :cond_0

    .line 62
    .line 63
    invoke-virtual {v8, v11}, Lorg/json/JSONArray;->getJSONObject(I)Lorg/json/JSONObject;

    .line 64
    .line 65
    .line 66
    move-result-object v13

    .line 67
    const-string v14, "couponInterval"

    .line 68
    .line 69
    invoke-virtual {v13, v14}, Lorg/json/JSONObject;->getJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 70
    .line 71
    .line 72
    move-result-object v14

    .line 73
    new-instance v15, Lru/rustore/sdk/pay/internal/p4;

    .line 74
    .line 75
    invoke-virtual {v13, v12}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object v16

    .line 79
    const-string v12, "nominal"

    .line 80
    .line 81
    invoke-virtual {v13, v12}, Lorg/json/JSONObject;->getLong(Ljava/lang/String;)J

    .line 82
    .line 83
    .line 84
    move-result-wide v17

    .line 85
    const-string v12, "shortDescription"

    .line 86
    .line 87
    invoke-virtual {v13, v12}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    move-result-object v19

    .line 91
    new-instance v12, Lru/rustore/sdk/pay/internal/r4;

    .line 92
    .line 93
    const-string v4, "startDate"

    .line 94
    .line 95
    invoke-virtual {v14, v4}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 96
    .line 97
    .line 98
    move-result-object v4

    .line 99
    const-string v10, "endDate"

    .line 100
    .line 101
    invoke-virtual {v14, v10}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 102
    .line 103
    .line 104
    move-result-object v10

    .line 105
    invoke-direct {v12, v4, v10}, Lru/rustore/sdk/pay/internal/r4;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 106
    .line 107
    .line 108
    const-string v4, "status"

    .line 109
    .line 110
    invoke-virtual {v13, v4}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 111
    .line 112
    .line 113
    move-result-object v21

    .line 114
    const-string v4, "resolution"

    .line 115
    .line 116
    invoke-static {v13, v4}, Lru/rustore/sdk/pay/internal/r8;->a(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 117
    .line 118
    .line 119
    move-result-object v22

    .line 120
    const-string v4, "segment"

    .line 121
    .line 122
    invoke-virtual {v13, v4}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 123
    .line 124
    .line 125
    move-result-object v23

    .line 126
    const-string v4, "useConditionType"

    .line 127
    .line 128
    invoke-static {v13, v4}, Lru/rustore/sdk/pay/internal/r8;->a(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 129
    .line 130
    .line 131
    move-result-object v24

    .line 132
    move-object/from16 v20, v12

    .line 133
    .line 134
    invoke-direct/range {v15 .. v24}, Lru/rustore/sdk/pay/internal/p4;-><init>(Ljava/lang/String;JLjava/lang/String;Lru/rustore/sdk/pay/internal/r4;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 135
    .line 136
    .line 137
    invoke-virtual {v6, v15}, Lkotlin/collections/builders/ListBuilder;->add(Ljava/lang/Object;)Z

    .line 138
    .line 139
    .line 140
    add-int/lit8 v11, v11, 0x1

    .line 141
    .line 142
    goto :goto_0

    .line 143
    :cond_0
    invoke-virtual {v6}, Lkotlin/collections/builders/ListBuilder;->build()Lkotlin/collections/builders/ListBuilder;

    .line 144
    .line 145
    .line 146
    move-result-object v4

    .line 147
    const-string v6, "selected"

    .line 148
    .line 149
    invoke-virtual {v2, v6}, Lorg/json/JSONObject;->getJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    .line 150
    .line 151
    .line 152
    move-result-object v6

    .line 153
    invoke-static {}, Lkotlin/collections/CollectionsKt;->у()Lkotlin/collections/builders/ListBuilder;

    .line 154
    .line 155
    .line 156
    move-result-object v8

    .line 157
    invoke-virtual {v6}, Lorg/json/JSONArray;->length()I

    .line 158
    .line 159
    .line 160
    move-result v9

    .line 161
    const/4 v10, 0x0

    .line 162
    :goto_1
    if-ge v10, v9, :cond_1

    .line 163
    .line 164
    new-instance v11, Lru/rustore/sdk/pay/internal/bp;

    .line 165
    .line 166
    invoke-virtual {v6, v10}, Lorg/json/JSONArray;->getJSONObject(I)Lorg/json/JSONObject;

    .line 167
    .line 168
    .line 169
    move-result-object v13

    .line 170
    invoke-virtual {v13, v12}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 171
    .line 172
    .line 173
    move-result-object v13

    .line 174
    invoke-direct {v11, v13}, Lru/rustore/sdk/pay/internal/bp;-><init>(Ljava/lang/String;)V

    .line 175
    .line 176
    .line 177
    invoke-virtual {v8, v11}, Lkotlin/collections/builders/ListBuilder;->add(Ljava/lang/Object;)Z

    .line 178
    .line 179
    .line 180
    add-int/lit8 v10, v10, 0x1

    .line 181
    .line 182
    goto :goto_1

    .line 183
    :cond_1
    invoke-virtual {v8}, Lkotlin/collections/builders/ListBuilder;->build()Lkotlin/collections/builders/ListBuilder;

    .line 184
    .line 185
    .line 186
    move-result-object v6

    .line 187
    invoke-virtual {v2, v5}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 188
    .line 189
    .line 190
    move-result-object v2

    .line 191
    invoke-direct {v7, v4, v6, v2}, Lru/rustore/sdk/pay/internal/g5;-><init>(Ljava/util/List;Ljava/util/List;Ljava/lang/String;)V

    .line 192
    .line 193
    .line 194
    goto :goto_2

    .line 195
    :cond_2
    const/4 v7, 0x0

    .line 196
    :goto_2
    if-eqz v3, :cond_3

    .line 197
    .line 198
    iget-object v2, v0, Lru/rustore/sdk/pay/internal/r5;->b:Lru/rustore/sdk/pay/internal/o3;

    .line 199
    .line 200
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 201
    .line 202
    .line 203
    new-instance v8, Lru/rustore/sdk/pay/internal/p3;

    .line 204
    .line 205
    const-string v2, "availableBonuses"

    .line 206
    .line 207
    invoke-virtual {v3, v2}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    .line 208
    .line 209
    .line 210
    move-result v9

    .line 211
    invoke-virtual {v3, v5}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 212
    .line 213
    .line 214
    move-result-object v10

    .line 215
    const-string v2, "lockReason"

    .line 216
    .line 217
    invoke-static {v3, v2}, Lru/rustore/sdk/pay/internal/r8;->a(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 218
    .line 219
    .line 220
    move-result-object v11

    .line 221
    const-string v2, "accrualAmount"

    .line 222
    .line 223
    invoke-virtual {v3, v2}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    .line 224
    .line 225
    .line 226
    move-result v12

    .line 227
    const-string v2, "withdrawAmount"

    .line 228
    .line 229
    invoke-virtual {v3, v2}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    .line 230
    .line 231
    .line 232
    move-result v13

    .line 233
    const-string v2, "availableForWithdrawal"

    .line 234
    .line 235
    invoke-virtual {v3, v2}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    .line 236
    .line 237
    .line 238
    move-result v14

    .line 239
    invoke-direct/range {v8 .. v14}, Lru/rustore/sdk/pay/internal/p3;-><init>(ILjava/lang/String;Ljava/lang/String;III)V

    .line 240
    .line 241
    .line 242
    move-object v4, v8

    .line 243
    goto :goto_3

    .line 244
    :cond_3
    const/4 v4, 0x0

    .line 245
    :goto_3
    iget-object v2, v0, Lru/rustore/sdk/pay/internal/r5;->c:Lru/rustore/sdk/pay/internal/d6;

    .line 246
    .line 247
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 248
    .line 249
    .line 250
    new-instance v8, Lru/rustore/sdk/pay/internal/e6;

    .line 251
    .line 252
    const-string v2, "couponDiscount"

    .line 253
    .line 254
    invoke-virtual {v1, v2}, Lorg/json/JSONObject;->getLong(Ljava/lang/String;)J

    .line 255
    .line 256
    .line 257
    move-result-wide v9

    .line 258
    const-string v2, "bonusesDiscount"

    .line 259
    .line 260
    invoke-virtual {v1, v2}, Lorg/json/JSONObject;->getLong(Ljava/lang/String;)J

    .line 261
    .line 262
    .line 263
    move-result-wide v11

    .line 264
    const-string v2, "fullPrice"

    .line 265
    .line 266
    invoke-virtual {v1, v2}, Lorg/json/JSONObject;->getLong(Ljava/lang/String;)J

    .line 267
    .line 268
    .line 269
    move-result-wide v13

    .line 270
    const-string v2, "amountToPay"

    .line 271
    .line 272
    invoke-virtual {v1, v2}, Lorg/json/JSONObject;->getLong(Ljava/lang/String;)J

    .line 273
    .line 274
    .line 275
    move-result-wide v15

    .line 276
    const-string v2, "totalDiscount"

    .line 277
    .line 278
    invoke-virtual {v1, v2}, Lorg/json/JSONObject;->getLong(Ljava/lang/String;)J

    .line 279
    .line 280
    .line 281
    move-result-wide v17

    .line 282
    invoke-direct/range {v8 .. v18}, Lru/rustore/sdk/pay/internal/e6;-><init>(JJJJJ)V

    .line 283
    .line 284
    .line 285
    new-instance v1, Lru/rustore/sdk/pay/internal/s5;

    .line 286
    .line 287
    invoke-direct {v1, v7, v4, v8}, Lru/rustore/sdk/pay/internal/s5;-><init>(Lru/rustore/sdk/pay/internal/g5;Lru/rustore/sdk/pay/internal/p3;Lru/rustore/sdk/pay/internal/e6;)V

    .line 288
    .line 289
    .line 290
    return-object v1
.end method
