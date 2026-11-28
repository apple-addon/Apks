.class public final Lru/rustore/sdk/pay/internal/hd;
.super Lkotlin/jvm/internal/Lambda;
.source "_"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Lru/rustore/sdk/pay/internal/id;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/pay/internal/id;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/hd;->a:Lru/rustore/sdk/pay/internal/id;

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
    .locals 26

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    check-cast v0, Lru/rustore/sdk/pay/internal/n9;

    .line 4
    .line 5
    const-string v1, "response"

    .line 6
    .line 7
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    move-object/from16 v1, p0

    .line 11
    .line 12
    iget-object v2, v1, Lru/rustore/sdk/pay/internal/hd;->a:Lru/rustore/sdk/pay/internal/id;

    .line 13
    .line 14
    iget-object v2, v2, Lru/rustore/sdk/pay/internal/id;->b:Lru/rustore/sdk/pay/internal/kd;

    .line 15
    .line 16
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/n9;->c:Ljava/lang/String;

    .line 17
    .line 18
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 19
    .line 20
    .line 21
    const-string v2, "jsonString"

    .line 22
    .line 23
    invoke-static {v0, v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    invoke-static {}, Lkotlin/collections/CollectionsKt;->у()Lkotlin/collections/builders/ListBuilder;

    .line 27
    .line 28
    .line 29
    move-result-object v2

    .line 30
    new-instance v3, Lorg/json/JSONObject;

    .line 31
    .line 32
    invoke-direct {v3, v0}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    const-string v0, "body"

    .line 36
    .line 37
    invoke-virtual {v3, v0}, Lorg/json/JSONObject;->getJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    invoke-virtual {v0}, Lorg/json/JSONArray;->length()I

    .line 42
    .line 43
    .line 44
    move-result v3

    .line 45
    const/4 v5, 0x0

    .line 46
    :goto_0
    if-ge v5, v3, :cond_5

    .line 47
    .line 48
    invoke-virtual {v0, v5}, Lorg/json/JSONArray;->getJSONObject(I)Lorg/json/JSONObject;

    .line 49
    .line 50
    .line 51
    move-result-object v6

    .line 52
    const-string v7, "productId"

    .line 53
    .line 54
    invoke-virtual {v6, v7}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object v9

    .line 58
    const-string v7, "type"

    .line 59
    .line 60
    invoke-virtual {v6, v7}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object v10

    .line 64
    const-string v7, "amountLabel"

    .line 65
    .line 66
    invoke-virtual {v6, v7}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object v11

    .line 70
    const-string v7, "price"

    .line 71
    .line 72
    invoke-virtual {v6, v7}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    .line 73
    .line 74
    .line 75
    move-result v8

    .line 76
    if-eqz v8, :cond_0

    .line 77
    .line 78
    invoke-virtual {v6, v7}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    .line 79
    .line 80
    .line 81
    move-result v8

    .line 82
    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 83
    .line 84
    .line 85
    move-result-object v8

    .line 86
    goto :goto_1

    .line 87
    :cond_0
    const/4 v8, 0x0

    .line 88
    :goto_1
    const-string v13, "currency"

    .line 89
    .line 90
    invoke-virtual {v6, v13}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 91
    .line 92
    .line 93
    move-result-object v14

    .line 94
    const-string v15, "imageUrl"

    .line 95
    .line 96
    invoke-virtual {v6, v15}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 97
    .line 98
    .line 99
    move-result-object v15

    .line 100
    const-string v4, "promoImageUrl"

    .line 101
    .line 102
    invoke-static {v6, v4}, Lru/rustore/sdk/pay/internal/r8;->a(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 103
    .line 104
    .line 105
    move-result-object v4

    .line 106
    const-string v12, "title"

    .line 107
    .line 108
    invoke-virtual {v6, v12}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 109
    .line 110
    .line 111
    move-result-object v12

    .line 112
    move-object/from16 v19, v0

    .line 113
    .line 114
    const-string v0, "description"

    .line 115
    .line 116
    invoke-static {v6, v0}, Lru/rustore/sdk/pay/internal/r8;->a(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 117
    .line 118
    .line 119
    move-result-object v17

    .line 120
    const-string v0, "subscriptionInfo"

    .line 121
    .line 122
    invoke-virtual {v6, v0}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    .line 123
    .line 124
    .line 125
    move-result v18

    .line 126
    if-eqz v18, :cond_1

    .line 127
    .line 128
    invoke-virtual {v6, v0}, Lorg/json/JSONObject;->isNull(Ljava/lang/String;)Z

    .line 129
    .line 130
    .line 131
    move-result v18

    .line 132
    if-nez v18, :cond_1

    .line 133
    .line 134
    invoke-virtual {v6, v0}, Lorg/json/JSONObject;->getJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 135
    .line 136
    .line 137
    move-result-object v0

    .line 138
    goto :goto_2

    .line 139
    :cond_1
    const/4 v0, 0x0

    .line 140
    :goto_2
    if-eqz v0, :cond_4

    .line 141
    .line 142
    const-string v6, "periods"

    .line 143
    .line 144
    invoke-virtual {v0, v6}, Lorg/json/JSONObject;->getJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    .line 145
    .line 146
    .line 147
    move-result-object v0

    .line 148
    new-instance v6, Ljava/util/ArrayList;

    .line 149
    .line 150
    invoke-direct {v6}, Ljava/util/ArrayList;-><init>()V

    .line 151
    .line 152
    .line 153
    invoke-virtual {v0}, Lorg/json/JSONArray;->length()I

    .line 154
    .line 155
    .line 156
    move-result v1

    .line 157
    move/from16 v20, v3

    .line 158
    .line 159
    const/4 v3, 0x0

    .line 160
    :goto_3
    if-ge v3, v1, :cond_3

    .line 161
    .line 162
    move/from16 v18, v1

    .line 163
    .line 164
    invoke-virtual {v0, v3}, Lorg/json/JSONArray;->getJSONObject(I)Lorg/json/JSONObject;

    .line 165
    .line 166
    .line 167
    move-result-object v1

    .line 168
    move-object/from16 v21, v0

    .line 169
    .line 170
    new-instance v0, Lru/rustore/sdk/pay/internal/uq;

    .line 171
    .line 172
    move/from16 v22, v3

    .line 173
    .line 174
    const-string v3, "period"

    .line 175
    .line 176
    invoke-virtual {v1, v3}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 177
    .line 178
    .line 179
    move-result-object v3

    .line 180
    move-object/from16 v23, v4

    .line 181
    .line 182
    const-string v4, "duration"

    .line 183
    .line 184
    invoke-virtual {v1, v4}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 185
    .line 186
    .line 187
    move-result-object v4

    .line 188
    move/from16 v24, v5

    .line 189
    .line 190
    invoke-static {v1, v13}, Lru/rustore/sdk/pay/internal/r8;->a(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 191
    .line 192
    .line 193
    move-result-object v5

    .line 194
    invoke-virtual {v1, v7}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    .line 195
    .line 196
    .line 197
    move-result v25

    .line 198
    if-eqz v25, :cond_2

    .line 199
    .line 200
    invoke-virtual {v1, v7}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    .line 201
    .line 202
    .line 203
    move-result v1

    .line 204
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 205
    .line 206
    .line 207
    move-result-object v1

    .line 208
    goto :goto_4

    .line 209
    :cond_2
    const/4 v1, 0x0

    .line 210
    :goto_4
    invoke-direct {v0, v3, v4, v5, v1}, Lru/rustore/sdk/pay/internal/uq;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)V

    .line 211
    .line 212
    .line 213
    invoke-virtual {v6, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 214
    .line 215
    .line 216
    add-int/lit8 v3, v22, 0x1

    .line 217
    .line 218
    move/from16 v1, v18

    .line 219
    .line 220
    move-object/from16 v0, v21

    .line 221
    .line 222
    move-object/from16 v4, v23

    .line 223
    .line 224
    move/from16 v5, v24

    .line 225
    .line 226
    goto :goto_3

    .line 227
    :cond_3
    move-object/from16 v23, v4

    .line 228
    .line 229
    move/from16 v24, v5

    .line 230
    .line 231
    new-instance v0, Lru/rustore/sdk/pay/internal/sq;

    .line 232
    .line 233
    invoke-direct {v0, v6}, Lru/rustore/sdk/pay/internal/sq;-><init>(Ljava/util/ArrayList;)V

    .line 234
    .line 235
    .line 236
    move-object/from16 v18, v0

    .line 237
    .line 238
    :goto_5
    move-object/from16 v16, v12

    .line 239
    .line 240
    move-object v12, v8

    .line 241
    goto :goto_6

    .line 242
    :cond_4
    move/from16 v20, v3

    .line 243
    .line 244
    move-object/from16 v23, v4

    .line 245
    .line 246
    move/from16 v24, v5

    .line 247
    .line 248
    const/16 v18, 0x0

    .line 249
    .line 250
    goto :goto_5

    .line 251
    :goto_6
    new-instance v8, Lru/rustore/sdk/pay/internal/jd;

    .line 252
    .line 253
    move-object v13, v14

    .line 254
    move-object v14, v15

    .line 255
    move-object/from16 v15, v23

    .line 256
    .line 257
    invoke-direct/range {v8 .. v18}, Lru/rustore/sdk/pay/internal/jd;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lru/rustore/sdk/pay/internal/sq;)V

    .line 258
    .line 259
    .line 260
    invoke-virtual {v2, v8}, Lkotlin/collections/builders/ListBuilder;->add(Ljava/lang/Object;)Z

    .line 261
    .line 262
    .line 263
    add-int/lit8 v5, v24, 0x1

    .line 264
    .line 265
    move-object/from16 v1, p0

    .line 266
    .line 267
    move-object/from16 v0, v19

    .line 268
    .line 269
    move/from16 v3, v20

    .line 270
    .line 271
    goto/16 :goto_0

    .line 272
    .line 273
    :cond_5
    invoke-virtual {v2}, Lkotlin/collections/builders/ListBuilder;->build()Lkotlin/collections/builders/ListBuilder;

    .line 274
    .line 275
    .line 276
    move-result-object v0

    .line 277
    return-object v0
.end method
