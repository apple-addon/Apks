.class public final Lru/rustore/sdk/pay/internal/td;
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

.method public static a(Ljava/lang/String;)Lru/rustore/sdk/pay/internal/sd;
    .locals 26

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    const-string v1, "jsonString"

    .line 4
    .line 5
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    new-instance v1, Lorg/json/JSONObject;

    .line 9
    .line 10
    invoke-direct {v1, v0}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    const-string v0, "body"

    .line 14
    .line 15
    invoke-virtual {v1, v0}, Lorg/json/JSONObject;->getJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    const-string v1, "product"

    .line 20
    .line 21
    invoke-virtual {v0, v1}, Lorg/json/JSONObject;->getJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    const-string v2, "meta"

    .line 26
    .line 27
    invoke-virtual {v0, v2}, Lorg/json/JSONObject;->getJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 28
    .line 29
    .line 30
    move-result-object v2

    .line 31
    const-string v3, "purchaseId"

    .line 32
    .line 33
    invoke-virtual {v0, v3}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v5

    .line 37
    const-string v3, "invoiceId"

    .line 38
    .line 39
    invoke-virtual {v0, v3}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v6

    .line 43
    const-string v3, "orderId"

    .line 44
    .line 45
    invoke-virtual {v0, v3}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    .line 46
    .line 47
    .line 48
    move-result v4

    .line 49
    if-eqz v4, :cond_0

    .line 50
    .line 51
    invoke-virtual {v0, v3}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v3

    .line 55
    goto :goto_0

    .line 56
    :cond_0
    const/4 v3, 0x0

    .line 57
    :goto_0
    const-string v4, "amount"

    .line 58
    .line 59
    const/4 v8, 0x0

    .line 60
    invoke-virtual {v0, v4, v8}, Lorg/json/JSONObject;->optInt(Ljava/lang/String;I)I

    .line 61
    .line 62
    .line 63
    move-result v9

    .line 64
    const-string v4, "amountLabel"

    .line 65
    .line 66
    invoke-virtual {v0, v4}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object v4

    .line 70
    const-string v10, "purchaseStatus"

    .line 71
    .line 72
    invoke-virtual {v0, v10}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    move-result-object v10

    .line 76
    const-string v11, "purchaseTime"

    .line 77
    .line 78
    invoke-virtual {v0, v11}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object v11

    .line 82
    const-string v12, "productType"

    .line 83
    .line 84
    invoke-virtual {v0, v12}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    move-result-object v12

    .line 88
    const-string v13, "purchaseType"

    .line 89
    .line 90
    invoke-virtual {v0, v13}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 91
    .line 92
    .line 93
    move-result-object v13

    .line 94
    const-string v14, "developerPayload"

    .line 95
    .line 96
    invoke-virtual {v0, v14}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    .line 97
    .line 98
    .line 99
    move-result v15

    .line 100
    if-eqz v15, :cond_1

    .line 101
    .line 102
    invoke-virtual {v0, v14}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 103
    .line 104
    .line 105
    move-result-object v14

    .line 106
    goto :goto_1

    .line 107
    :cond_1
    const/4 v14, 0x0

    .line 108
    :goto_1
    const-string v15, "quantity"

    .line 109
    .line 110
    invoke-virtual {v0, v15}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    .line 111
    .line 112
    .line 113
    move-result v15

    .line 114
    new-instance v0, Lru/rustore/sdk/pay/internal/pd;

    .line 115
    .line 116
    const-string v7, "id"

    .line 117
    .line 118
    invoke-virtual {v1, v7}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 119
    .line 120
    .line 121
    move-result-object v7

    .line 122
    const-string v8, "title"

    .line 123
    .line 124
    invoke-virtual {v1, v8}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 125
    .line 126
    .line 127
    move-result-object v8

    .line 128
    move-object/from16 v17, v3

    .line 129
    .line 130
    const-string v3, "imageUrl"

    .line 131
    .line 132
    invoke-virtual {v1, v3}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 133
    .line 134
    .line 135
    move-result-object v3

    .line 136
    move-object/from16 v18, v4

    .line 137
    .line 138
    const-string v4, "subscriptionTariffs"

    .line 139
    .line 140
    invoke-virtual {v1, v4}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    .line 141
    .line 142
    .line 143
    move-result v19

    .line 144
    if-eqz v19, :cond_2

    .line 145
    .line 146
    invoke-virtual {v1, v4}, Lorg/json/JSONObject;->isNull(Ljava/lang/String;)Z

    .line 147
    .line 148
    .line 149
    move-result v19

    .line 150
    if-eqz v19, :cond_3

    .line 151
    .line 152
    :cond_2
    move-object/from16 v19, v5

    .line 153
    .line 154
    move-object/from16 v20, v6

    .line 155
    .line 156
    move/from16 v23, v9

    .line 157
    .line 158
    move-object/from16 v24, v10

    .line 159
    .line 160
    move-object/from16 v25, v11

    .line 161
    .line 162
    goto :goto_3

    .line 163
    :cond_3
    invoke-virtual {v1, v4}, Lorg/json/JSONObject;->getJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    .line 164
    .line 165
    .line 166
    move-result-object v1

    .line 167
    invoke-static {}, Lkotlin/collections/CollectionsKt;->у()Lkotlin/collections/builders/ListBuilder;

    .line 168
    .line 169
    .line 170
    move-result-object v4

    .line 171
    move-object/from16 v19, v5

    .line 172
    .line 173
    invoke-virtual {v1}, Lorg/json/JSONArray;->length()I

    .line 174
    .line 175
    .line 176
    move-result v5

    .line 177
    move-object/from16 v20, v6

    .line 178
    .line 179
    const/4 v6, 0x0

    .line 180
    :goto_2
    if-ge v6, v5, :cond_4

    .line 181
    .line 182
    move/from16 p0, v5

    .line 183
    .line 184
    invoke-virtual {v1, v6}, Lorg/json/JSONArray;->getJSONObject(I)Lorg/json/JSONObject;

    .line 185
    .line 186
    .line 187
    move-result-object v5

    .line 188
    move-object/from16 v21, v1

    .line 189
    .line 190
    new-instance v1, Lru/rustore/sdk/pay/internal/zq;

    .line 191
    .line 192
    move/from16 v22, v6

    .line 193
    .line 194
    const-string v6, "price"

    .line 195
    .line 196
    invoke-virtual {v5, v6}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    .line 197
    .line 198
    .line 199
    move-result v6

    .line 200
    move/from16 v23, v9

    .line 201
    .line 202
    const-string v9, "periodType"

    .line 203
    .line 204
    invoke-virtual {v5, v9}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 205
    .line 206
    .line 207
    move-result-object v9

    .line 208
    move-object/from16 v24, v10

    .line 209
    .line 210
    const-string v10, "duration"

    .line 211
    .line 212
    invoke-virtual {v5, v10}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    .line 213
    .line 214
    .line 215
    move-result v10

    .line 216
    move-object/from16 v25, v11

    .line 217
    .line 218
    const-string v11, "tariffType"

    .line 219
    .line 220
    invoke-virtual {v5, v11}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 221
    .line 222
    .line 223
    move-result-object v5

    .line 224
    invoke-direct {v1, v6, v9, v10, v5}, Lru/rustore/sdk/pay/internal/zq;-><init>(ILjava/lang/String;ILjava/lang/String;)V

    .line 225
    .line 226
    .line 227
    invoke-virtual {v4, v1}, Lkotlin/collections/builders/ListBuilder;->add(Ljava/lang/Object;)Z

    .line 228
    .line 229
    .line 230
    add-int/lit8 v6, v22, 0x1

    .line 231
    .line 232
    move/from16 v5, p0

    .line 233
    .line 234
    move-object/from16 v1, v21

    .line 235
    .line 236
    move/from16 v9, v23

    .line 237
    .line 238
    move-object/from16 v10, v24

    .line 239
    .line 240
    move-object/from16 v11, v25

    .line 241
    .line 242
    goto :goto_2

    .line 243
    :cond_4
    move/from16 v23, v9

    .line 244
    .line 245
    move-object/from16 v24, v10

    .line 246
    .line 247
    move-object/from16 v25, v11

    .line 248
    .line 249
    invoke-virtual {v4}, Lkotlin/collections/builders/ListBuilder;->build()Lkotlin/collections/builders/ListBuilder;

    .line 250
    .line 251
    .line 252
    move-result-object v1

    .line 253
    goto :goto_4

    .line 254
    :goto_3
    const/4 v1, 0x0

    .line 255
    :goto_4
    invoke-direct {v0, v7, v8, v3, v1}, Lru/rustore/sdk/pay/internal/pd;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V

    .line 256
    .line 257
    .line 258
    new-instance v1, Lru/rustore/sdk/pay/internal/ug;

    .line 259
    .line 260
    const-string v3, "sandbox"

    .line 261
    .line 262
    invoke-virtual {v2, v3}, Lorg/json/JSONObject;->getBoolean(Ljava/lang/String;)Z

    .line 263
    .line 264
    .line 265
    move-result v3

    .line 266
    const-string v4, "whitelabel"

    .line 267
    .line 268
    const/4 v5, 0x0

    .line 269
    invoke-virtual {v2, v4, v5}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    .line 270
    .line 271
    .line 272
    move-result v4

    .line 273
    const-string v5, "paymentFlow"

    .line 274
    .line 275
    invoke-static {v2, v5}, Lru/rustore/sdk/pay/internal/r8;->a(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 276
    .line 277
    .line 278
    move-result-object v2

    .line 279
    invoke-direct {v1, v3, v4, v2}, Lru/rustore/sdk/pay/internal/ug;-><init>(ZZLjava/lang/String;)V

    .line 280
    .line 281
    .line 282
    new-instance v4, Lru/rustore/sdk/pay/internal/sd;

    .line 283
    .line 284
    move-object/from16 v16, v0

    .line 285
    .line 286
    move-object/from16 v7, v17

    .line 287
    .line 288
    move-object/from16 v8, v18

    .line 289
    .line 290
    move-object/from16 v5, v19

    .line 291
    .line 292
    move-object/from16 v6, v20

    .line 293
    .line 294
    move/from16 v9, v23

    .line 295
    .line 296
    move-object/from16 v10, v24

    .line 297
    .line 298
    move-object/from16 v11, v25

    .line 299
    .line 300
    move-object/from16 v17, v1

    .line 301
    .line 302
    invoke-direct/range {v4 .. v17}, Lru/rustore/sdk/pay/internal/sd;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILru/rustore/sdk/pay/internal/pd;Lru/rustore/sdk/pay/internal/ug;)V

    .line 303
    .line 304
    .line 305
    return-object v4
.end method
