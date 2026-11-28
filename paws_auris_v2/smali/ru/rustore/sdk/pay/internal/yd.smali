.class public final Lru/rustore/sdk/pay/internal/yd;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public final a:Lru/rustore/sdk/pay/internal/de;

.field public final b:Lru/rustore/sdk/pay/internal/aj;

.field public final c:Lru/rustore/sdk/pay/internal/tj;

.field public final d:Lru/rustore/sdk/pay/internal/uj;

.field public final e:Lru/rustore/sdk/pay/internal/fb;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/pay/internal/de;Lru/rustore/sdk/pay/internal/aj;Lru/rustore/sdk/pay/internal/tj;Lru/rustore/sdk/pay/internal/uj;Lru/rustore/sdk/pay/internal/fb;)V
    .locals 1

    .line 1
    const-string v0, "productTypeMapper"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "productInfoMapper"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "subscriptionInfoMapper"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string v0, "purchaseTypeMapper"

    .line 17
    .line 18
    invoke-static {p4, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    const-string v0, "paymentFlowMapper"

    .line 22
    .line 23
    invoke-static {p5, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 27
    .line 28
    .line 29
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/yd;->a:Lru/rustore/sdk/pay/internal/de;

    .line 30
    .line 31
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/yd;->b:Lru/rustore/sdk/pay/internal/aj;

    .line 32
    .line 33
    iput-object p3, p0, Lru/rustore/sdk/pay/internal/yd;->c:Lru/rustore/sdk/pay/internal/tj;

    .line 34
    .line 35
    iput-object p4, p0, Lru/rustore/sdk/pay/internal/yd;->d:Lru/rustore/sdk/pay/internal/uj;

    .line 36
    .line 37
    iput-object p5, p0, Lru/rustore/sdk/pay/internal/yd;->e:Lru/rustore/sdk/pay/internal/fb;

    .line 38
    .line 39
    return-void
.end method


# virtual methods
.method public final a(Lru/rustore/sdk/pay/internal/sd;)Lru/rustore/sdk/pay/internal/rd;
    .locals 25

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    const-string v2, "dto"

    .line 6
    .line 7
    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    iget-object v3, v0, Lru/rustore/sdk/pay/internal/yd;->a:Lru/rustore/sdk/pay/internal/de;

    .line 11
    .line 12
    iget-object v4, v1, Lru/rustore/sdk/pay/internal/sd;->h:Ljava/lang/String;

    .line 13
    .line 14
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 15
    .line 16
    .line 17
    invoke-static {v4}, Lru/rustore/sdk/pay/internal/de;->a(Ljava/lang/String;)Lru/rustore/sdk/pay/model/ProductType;

    .line 18
    .line 19
    .line 20
    move-result-object v11

    .line 21
    iget-object v3, v1, Lru/rustore/sdk/pay/internal/sd;->c:Ljava/lang/String;

    .line 22
    .line 23
    if-eqz v3, :cond_0

    .line 24
    .line 25
    new-instance v5, Lru/rustore/sdk/pay/model/OrderId;

    .line 26
    .line 27
    invoke-direct {v5, v3}, Lru/rustore/sdk/pay/model/OrderId;-><init>(Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    move-object v6, v5

    .line 31
    goto :goto_0

    .line 32
    :cond_0
    const/4 v6, 0x0

    .line 33
    :goto_0
    new-instance v7, Lru/rustore/sdk/pay/model/ProductId;

    .line 34
    .line 35
    iget-object v3, v1, Lru/rustore/sdk/pay/internal/sd;->l:Lru/rustore/sdk/pay/internal/pd;

    .line 36
    .line 37
    iget-object v3, v3, Lru/rustore/sdk/pay/internal/pd;->a:Ljava/lang/String;

    .line 38
    .line 39
    invoke-direct {v7, v3}, Lru/rustore/sdk/pay/model/ProductId;-><init>(Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    new-instance v8, Lru/rustore/sdk/pay/model/PurchaseId;

    .line 43
    .line 44
    iget-object v3, v1, Lru/rustore/sdk/pay/internal/sd;->a:Ljava/lang/String;

    .line 45
    .line 46
    invoke-direct {v8, v3}, Lru/rustore/sdk/pay/model/PurchaseId;-><init>(Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    new-instance v9, Lru/rustore/sdk/pay/model/InvoiceId;

    .line 50
    .line 51
    iget-object v3, v1, Lru/rustore/sdk/pay/internal/sd;->b:Ljava/lang/String;

    .line 52
    .line 53
    invoke-direct {v9, v3}, Lru/rustore/sdk/pay/model/InvoiceId;-><init>(Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    iget-object v3, v0, Lru/rustore/sdk/pay/internal/yd;->d:Lru/rustore/sdk/pay/internal/uj;

    .line 57
    .line 58
    iget-object v5, v1, Lru/rustore/sdk/pay/internal/sd;->i:Ljava/lang/String;

    .line 59
    .line 60
    invoke-virtual {v3, v5}, Lru/rustore/sdk/pay/internal/uj;->a(Ljava/lang/String;)Lru/rustore/sdk/pay/model/PurchaseType;

    .line 61
    .line 62
    .line 63
    move-result-object v10

    .line 64
    sget-object v3, Lru/rustore/sdk/pay/model/ProductType;->SUBSCRIPTION:Lru/rustore/sdk/pay/model/ProductType;

    .line 65
    .line 66
    if-ne v11, v3, :cond_13

    .line 67
    .line 68
    iget-object v3, v0, Lru/rustore/sdk/pay/internal/yd;->c:Lru/rustore/sdk/pay/internal/tj;

    .line 69
    .line 70
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 71
    .line 72
    .line 73
    new-instance v13, Lru/rustore/sdk/pay/model/Url;

    .line 74
    .line 75
    iget-object v5, v1, Lru/rustore/sdk/pay/internal/sd;->l:Lru/rustore/sdk/pay/internal/pd;

    .line 76
    .line 77
    iget-object v5, v5, Lru/rustore/sdk/pay/internal/pd;->c:Ljava/lang/String;

    .line 78
    .line 79
    invoke-direct {v13, v5}, Lru/rustore/sdk/pay/model/Url;-><init>(Ljava/lang/String;)V

    .line 80
    .line 81
    .line 82
    new-instance v14, Lru/rustore/sdk/pay/model/Title;

    .line 83
    .line 84
    iget-object v5, v1, Lru/rustore/sdk/pay/internal/sd;->l:Lru/rustore/sdk/pay/internal/pd;

    .line 85
    .line 86
    iget-object v5, v5, Lru/rustore/sdk/pay/internal/pd;->b:Ljava/lang/String;

    .line 87
    .line 88
    invoke-direct {v14, v5}, Lru/rustore/sdk/pay/model/Title;-><init>(Ljava/lang/String;)V

    .line 89
    .line 90
    .line 91
    new-instance v5, Lru/rustore/sdk/pay/model/Price;

    .line 92
    .line 93
    iget v12, v1, Lru/rustore/sdk/pay/internal/sd;->e:I

    .line 94
    .line 95
    invoke-direct {v5, v12}, Lru/rustore/sdk/pay/model/Price;-><init>(I)V

    .line 96
    .line 97
    .line 98
    new-instance v12, Lru/rustore/sdk/pay/model/Price;

    .line 99
    .line 100
    iget v15, v1, Lru/rustore/sdk/pay/internal/sd;->e:I

    .line 101
    .line 102
    invoke-direct {v12, v15}, Lru/rustore/sdk/pay/model/Price;-><init>(I)V

    .line 103
    .line 104
    .line 105
    new-instance v15, Lru/rustore/sdk/pay/model/AmountLabel;

    .line 106
    .line 107
    iget-object v4, v1, Lru/rustore/sdk/pay/internal/sd;->d:Ljava/lang/String;

    .line 108
    .line 109
    invoke-direct {v15, v4}, Lru/rustore/sdk/pay/model/AmountLabel;-><init>(Ljava/lang/String;)V

    .line 110
    .line 111
    .line 112
    iget-object v4, v3, Lru/rustore/sdk/pay/internal/tj;->a:Lru/rustore/sdk/pay/internal/xq;

    .line 113
    .line 114
    move-object/from16 v18, v5

    .line 115
    .line 116
    iget-object v5, v1, Lru/rustore/sdk/pay/internal/sd;->f:Ljava/lang/String;

    .line 117
    .line 118
    invoke-virtual {v4, v5}, Lru/rustore/sdk/pay/internal/xq;->a(Ljava/lang/String;)Lru/rustore/sdk/pay/model/SubscriptionPurchaseStatus;

    .line 119
    .line 120
    .line 121
    move-result-object v4

    .line 122
    new-instance v5, Lru/rustore/sdk/pay/model/Quantity;

    .line 123
    .line 124
    move-object/from16 v17, v4

    .line 125
    .line 126
    iget v4, v1, Lru/rustore/sdk/pay/internal/sd;->k:I

    .line 127
    .line 128
    invoke-direct {v5, v4}, Lru/rustore/sdk/pay/model/Quantity;-><init>(I)V

    .line 129
    .line 130
    .line 131
    iget-object v4, v1, Lru/rustore/sdk/pay/internal/sd;->l:Lru/rustore/sdk/pay/internal/pd;

    .line 132
    .line 133
    iget-object v4, v4, Lru/rustore/sdk/pay/internal/pd;->d:Ljava/util/List;

    .line 134
    .line 135
    if-eqz v4, :cond_12

    .line 136
    .line 137
    move-object/from16 v19, v4

    .line 138
    .line 139
    new-instance v4, Ljava/util/ArrayList;

    .line 140
    .line 141
    move-object/from16 v20, v5

    .line 142
    .line 143
    invoke-static/range {v19 .. v19}, Lkotlin/collections/CollectionsKt;->x(Ljava/lang/Iterable;)I

    .line 144
    .line 145
    .line 146
    move-result v5

    .line 147
    invoke-direct {v4, v5}, Ljava/util/ArrayList;-><init>(I)V

    .line 148
    .line 149
    .line 150
    invoke-interface/range {v19 .. v19}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 151
    .line 152
    .line 153
    move-result-object v5

    .line 154
    :goto_1
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 155
    .line 156
    .line 157
    move-result v19

    .line 158
    if-eqz v19, :cond_e

    .line 159
    .line 160
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 161
    .line 162
    .line 163
    move-result-object v19

    .line 164
    move-object/from16 v21, v5

    .line 165
    .line 166
    move-object/from16 v5, v19

    .line 167
    .line 168
    check-cast v5, Lru/rustore/sdk/pay/internal/zq;

    .line 169
    .line 170
    move-object/from16 v22, v6

    .line 171
    .line 172
    iget-object v6, v3, Lru/rustore/sdk/pay/internal/tj;->b:Lru/rustore/sdk/pay/internal/ar;

    .line 173
    .line 174
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 175
    .line 176
    .line 177
    invoke-static {v5, v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 178
    .line 179
    .line 180
    iget-object v6, v5, Lru/rustore/sdk/pay/internal/zq;->b:Ljava/lang/String;

    .line 181
    .line 182
    move-object/from16 v19, v2

    .line 183
    .line 184
    iget v2, v5, Lru/rustore/sdk/pay/internal/zq;->c:I

    .line 185
    .line 186
    move-object/from16 v23, v7

    .line 187
    .line 188
    invoke-virtual {v6}, Ljava/lang/String;->hashCode()I

    .line 189
    .line 190
    .line 191
    move-result v7

    .line 192
    move-object/from16 v24, v8

    .line 193
    .line 194
    const v8, 0x1077c

    .line 195
    .line 196
    .line 197
    if-eq v7, v8, :cond_5

    .line 198
    .line 199
    const v8, 0x29803d

    .line 200
    .line 201
    .line 202
    if-eq v7, v8, :cond_3

    .line 203
    .line 204
    const v8, 0x4622a60

    .line 205
    .line 206
    .line 207
    if-eq v7, v8, :cond_1

    .line 208
    .line 209
    goto :goto_2

    .line 210
    :cond_1
    const-string v7, "MONTH"

    .line 211
    .line 212
    invoke-virtual {v6, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 213
    .line 214
    .line 215
    move-result v6

    .line 216
    if-nez v6, :cond_2

    .line 217
    .line 218
    goto :goto_2

    .line 219
    :cond_2
    new-instance v6, Lru/rustore/sdk/pay/internal/vq$b;

    .line 220
    .line 221
    invoke-direct {v6, v2}, Lru/rustore/sdk/pay/internal/vq$b;-><init>(I)V

    .line 222
    .line 223
    .line 224
    goto :goto_3

    .line 225
    :cond_3
    const-string v7, "YEAR"

    .line 226
    .line 227
    invoke-virtual {v6, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 228
    .line 229
    .line 230
    move-result v6

    .line 231
    if-nez v6, :cond_4

    .line 232
    .line 233
    goto :goto_2

    .line 234
    :cond_4
    new-instance v6, Lru/rustore/sdk/pay/internal/vq$c;

    .line 235
    .line 236
    invoke-direct {v6, v2}, Lru/rustore/sdk/pay/internal/vq$c;-><init>(I)V

    .line 237
    .line 238
    .line 239
    goto :goto_3

    .line 240
    :cond_5
    const-string v7, "DAY"

    .line 241
    .line 242
    invoke-virtual {v6, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 243
    .line 244
    .line 245
    move-result v6

    .line 246
    if-nez v6, :cond_6

    .line 247
    .line 248
    :goto_2
    const/4 v6, 0x0

    .line 249
    goto :goto_3

    .line 250
    :cond_6
    new-instance v6, Lru/rustore/sdk/pay/internal/vq$a;

    .line 251
    .line 252
    invoke-direct {v6, v2}, Lru/rustore/sdk/pay/internal/vq$a;-><init>(I)V

    .line 253
    .line 254
    .line 255
    :goto_3
    if-nez v6, :cond_7

    .line 256
    .line 257
    sget-object v2, Lru/rustore/sdk/pay/internal/yq$d;->a:Lru/rustore/sdk/pay/internal/yq$d;

    .line 258
    .line 259
    goto :goto_6

    .line 260
    :cond_7
    new-instance v2, Lru/rustore/sdk/pay/model/Price;

    .line 261
    .line 262
    iget v7, v5, Lru/rustore/sdk/pay/internal/zq;->a:I

    .line 263
    .line 264
    invoke-direct {v2, v7}, Lru/rustore/sdk/pay/model/Price;-><init>(I)V

    .line 265
    .line 266
    .line 267
    iget-object v5, v5, Lru/rustore/sdk/pay/internal/zq;->d:Ljava/lang/String;

    .line 268
    .line 269
    invoke-virtual {v5}, Ljava/lang/String;->hashCode()I

    .line 270
    .line 271
    .line 272
    move-result v7

    .line 273
    const v8, 0x48dd0ef

    .line 274
    .line 275
    .line 276
    if-eq v7, v8, :cond_c

    .line 277
    .line 278
    const v8, 0x4b8cc42

    .line 279
    .line 280
    .line 281
    if-eq v7, v8, :cond_a

    .line 282
    .line 283
    const v8, 0x7ce30ebd

    .line 284
    .line 285
    .line 286
    if-eq v7, v8, :cond_8

    .line 287
    .line 288
    goto :goto_5

    .line 289
    :cond_8
    const-string v7, "STANDARD"

    .line 290
    .line 291
    invoke-virtual {v5, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 292
    .line 293
    .line 294
    move-result v5

    .line 295
    if-nez v5, :cond_9

    .line 296
    .line 297
    goto :goto_5

    .line 298
    :cond_9
    new-instance v5, Lru/rustore/sdk/pay/internal/yq$b;

    .line 299
    .line 300
    invoke-direct {v5, v2, v6}, Lru/rustore/sdk/pay/internal/yq$b;-><init>(Lru/rustore/sdk/pay/model/Price;Lru/rustore/sdk/pay/internal/vq;)V

    .line 301
    .line 302
    .line 303
    :goto_4
    move-object v2, v5

    .line 304
    goto :goto_6

    .line 305
    :cond_a
    const-string v7, "START"

    .line 306
    .line 307
    invoke-virtual {v5, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 308
    .line 309
    .line 310
    move-result v5

    .line 311
    if-nez v5, :cond_b

    .line 312
    .line 313
    goto :goto_5

    .line 314
    :cond_b
    new-instance v5, Lru/rustore/sdk/pay/internal/yq$c;

    .line 315
    .line 316
    invoke-direct {v5, v2, v6}, Lru/rustore/sdk/pay/internal/yq$c;-><init>(Lru/rustore/sdk/pay/model/Price;Lru/rustore/sdk/pay/internal/vq;)V

    .line 317
    .line 318
    .line 319
    goto :goto_4

    .line 320
    :cond_c
    const-string v7, "PROMO"

    .line 321
    .line 322
    invoke-virtual {v5, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 323
    .line 324
    .line 325
    move-result v5

    .line 326
    if-nez v5, :cond_d

    .line 327
    .line 328
    :goto_5
    sget-object v2, Lru/rustore/sdk/pay/internal/yq$d;->a:Lru/rustore/sdk/pay/internal/yq$d;

    .line 329
    .line 330
    goto :goto_6

    .line 331
    :cond_d
    new-instance v5, Lru/rustore/sdk/pay/internal/yq$a;

    .line 332
    .line 333
    invoke-direct {v5, v2, v6}, Lru/rustore/sdk/pay/internal/yq$a;-><init>(Lru/rustore/sdk/pay/model/Price;Lru/rustore/sdk/pay/internal/vq;)V

    .line 334
    .line 335
    .line 336
    goto :goto_4

    .line 337
    :goto_6
    invoke-virtual {v4, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 338
    .line 339
    .line 340
    move-object/from16 v2, v19

    .line 341
    .line 342
    move-object/from16 v5, v21

    .line 343
    .line 344
    move-object/from16 v6, v22

    .line 345
    .line 346
    move-object/from16 v7, v23

    .line 347
    .line 348
    move-object/from16 v8, v24

    .line 349
    .line 350
    goto/16 :goto_1

    .line 351
    .line 352
    :cond_e
    move-object/from16 v22, v6

    .line 353
    .line 354
    move-object/from16 v23, v7

    .line 355
    .line 356
    move-object/from16 v24, v8

    .line 357
    .line 358
    invoke-virtual {v4}, Ljava/util/ArrayList;->isEmpty()Z

    .line 359
    .line 360
    .line 361
    move-result v2

    .line 362
    if-eqz v2, :cond_f

    .line 363
    .line 364
    goto :goto_7

    .line 365
    :cond_f
    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    .line 366
    .line 367
    .line 368
    move-result v2

    .line 369
    const/4 v5, 0x0

    .line 370
    :cond_10
    if-ge v5, v2, :cond_11

    .line 371
    .line 372
    invoke-virtual {v4, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 373
    .line 374
    .line 375
    move-result-object v6

    .line 376
    add-int/lit8 v5, v5, 0x1

    .line 377
    .line 378
    check-cast v6, Lru/rustore/sdk/pay/internal/yq;

    .line 379
    .line 380
    instance-of v6, v6, Lru/rustore/sdk/pay/internal/yq$d;

    .line 381
    .line 382
    if-nez v6, :cond_10

    .line 383
    .line 384
    goto :goto_8

    .line 385
    :cond_11
    :goto_7
    const/4 v4, 0x0

    .line 386
    :goto_8
    if-eqz v4, :cond_12

    .line 387
    .line 388
    move-object/from16 v19, v12

    .line 389
    .line 390
    new-instance v12, Lru/rustore/sdk/pay/internal/wi$b;

    .line 391
    .line 392
    move-object/from16 v16, v17

    .line 393
    .line 394
    move-object/from16 v17, v20

    .line 395
    .line 396
    move-object/from16 v20, v4

    .line 397
    .line 398
    invoke-direct/range {v12 .. v20}, Lru/rustore/sdk/pay/internal/wi$b;-><init>(Lru/rustore/sdk/pay/model/Url;Lru/rustore/sdk/pay/model/Title;Lru/rustore/sdk/pay/model/AmountLabel;Lru/rustore/sdk/pay/model/SubscriptionPurchaseStatus;Lru/rustore/sdk/pay/model/Quantity;Lru/rustore/sdk/pay/model/Price;Lru/rustore/sdk/pay/model/Price;Ljava/util/ArrayList;)V

    .line 399
    .line 400
    .line 401
    goto :goto_9

    .line 402
    :cond_12
    new-instance v1, Ljava/lang/IllegalArgumentException;

    .line 403
    .line 404
    const-string v2, "Subscription tariffs is null or empty or unknown"

    .line 405
    .line 406
    invoke-direct {v1, v2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 407
    .line 408
    .line 409
    iget-object v2, v3, Lru/rustore/sdk/pay/internal/tj;->c:Lru/rustore/sdk/pay/internal/r9;

    .line 410
    .line 411
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 412
    .line 413
    .line 414
    iget-object v2, v2, Lru/rustore/sdk/pay/internal/r9;->a:Lׅ/f22;

    .line 415
    .line 416
    invoke-static {v2, v1}, Lׅ/f22;->В(Lׅ/f22;Ljava/lang/Throwable;)V

    .line 417
    .line 418
    .line 419
    throw v1

    .line 420
    :cond_13
    move-object/from16 v22, v6

    .line 421
    .line 422
    move-object/from16 v23, v7

    .line 423
    .line 424
    move-object/from16 v24, v8

    .line 425
    .line 426
    iget-object v2, v0, Lru/rustore/sdk/pay/internal/yd;->b:Lru/rustore/sdk/pay/internal/aj;

    .line 427
    .line 428
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 429
    .line 430
    .line 431
    iget-object v2, v2, Lru/rustore/sdk/pay/internal/aj;->a:Lru/rustore/sdk/pay/internal/ae;

    .line 432
    .line 433
    iget-object v3, v1, Lru/rustore/sdk/pay/internal/sd;->f:Ljava/lang/String;

    .line 434
    .line 435
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 436
    .line 437
    .line 438
    invoke-static {v3}, Lru/rustore/sdk/pay/internal/ae;->a(Ljava/lang/String;)Lru/rustore/sdk/pay/model/ProductPurchaseStatus;

    .line 439
    .line 440
    .line 441
    move-result-object v16

    .line 442
    new-instance v13, Lru/rustore/sdk/pay/model/Url;

    .line 443
    .line 444
    iget-object v2, v1, Lru/rustore/sdk/pay/internal/sd;->l:Lru/rustore/sdk/pay/internal/pd;

    .line 445
    .line 446
    iget-object v2, v2, Lru/rustore/sdk/pay/internal/pd;->c:Ljava/lang/String;

    .line 447
    .line 448
    invoke-direct {v13, v2}, Lru/rustore/sdk/pay/model/Url;-><init>(Ljava/lang/String;)V

    .line 449
    .line 450
    .line 451
    new-instance v14, Lru/rustore/sdk/pay/model/Title;

    .line 452
    .line 453
    iget-object v2, v1, Lru/rustore/sdk/pay/internal/sd;->l:Lru/rustore/sdk/pay/internal/pd;

    .line 454
    .line 455
    iget-object v2, v2, Lru/rustore/sdk/pay/internal/pd;->b:Ljava/lang/String;

    .line 456
    .line 457
    invoke-direct {v14, v2}, Lru/rustore/sdk/pay/model/Title;-><init>(Ljava/lang/String;)V

    .line 458
    .line 459
    .line 460
    new-instance v2, Lru/rustore/sdk/pay/model/Price;

    .line 461
    .line 462
    iget v3, v1, Lru/rustore/sdk/pay/internal/sd;->e:I

    .line 463
    .line 464
    invoke-direct {v2, v3}, Lru/rustore/sdk/pay/model/Price;-><init>(I)V

    .line 465
    .line 466
    .line 467
    new-instance v3, Lru/rustore/sdk/pay/model/Price;

    .line 468
    .line 469
    iget v4, v1, Lru/rustore/sdk/pay/internal/sd;->e:I

    .line 470
    .line 471
    invoke-direct {v3, v4}, Lru/rustore/sdk/pay/model/Price;-><init>(I)V

    .line 472
    .line 473
    .line 474
    new-instance v15, Lru/rustore/sdk/pay/model/AmountLabel;

    .line 475
    .line 476
    iget-object v4, v1, Lru/rustore/sdk/pay/internal/sd;->d:Ljava/lang/String;

    .line 477
    .line 478
    invoke-direct {v15, v4}, Lru/rustore/sdk/pay/model/AmountLabel;-><init>(Ljava/lang/String;)V

    .line 479
    .line 480
    .line 481
    new-instance v4, Lru/rustore/sdk/pay/model/Quantity;

    .line 482
    .line 483
    iget v5, v1, Lru/rustore/sdk/pay/internal/sd;->k:I

    .line 484
    .line 485
    invoke-direct {v4, v5}, Lru/rustore/sdk/pay/model/Quantity;-><init>(I)V

    .line 486
    .line 487
    .line 488
    new-instance v12, Lru/rustore/sdk/pay/internal/wi$a;

    .line 489
    .line 490
    move-object/from16 v18, v2

    .line 491
    .line 492
    move-object/from16 v19, v3

    .line 493
    .line 494
    move-object/from16 v17, v4

    .line 495
    .line 496
    invoke-direct/range {v12 .. v19}, Lru/rustore/sdk/pay/internal/wi$a;-><init>(Lru/rustore/sdk/pay/model/Url;Lru/rustore/sdk/pay/model/Title;Lru/rustore/sdk/pay/model/AmountLabel;Lru/rustore/sdk/pay/model/ProductPurchaseStatus;Lru/rustore/sdk/pay/model/Quantity;Lru/rustore/sdk/pay/model/Price;Lru/rustore/sdk/pay/model/Price;)V

    .line 497
    .line 498
    .line 499
    :goto_9
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/sd;->m:Lru/rustore/sdk/pay/internal/ug;

    .line 500
    .line 501
    iget-boolean v13, v1, Lru/rustore/sdk/pay/internal/ug;->a:Z

    .line 502
    .line 503
    iget-object v2, v0, Lru/rustore/sdk/pay/internal/yd;->e:Lru/rustore/sdk/pay/internal/fb;

    .line 504
    .line 505
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/ug;->c:Ljava/lang/String;

    .line 506
    .line 507
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 508
    .line 509
    .line 510
    const-string v2, "psp"

    .line 511
    .line 512
    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 513
    .line 514
    .line 515
    move-result v1

    .line 516
    if-eqz v1, :cond_14

    .line 517
    .line 518
    sget-object v1, Lru/rustore/sdk/pay/internal/eb;->a:Lru/rustore/sdk/pay/internal/eb;

    .line 519
    .line 520
    :goto_a
    move-object v14, v1

    .line 521
    goto :goto_b

    .line 522
    :cond_14
    sget-object v1, Lru/rustore/sdk/pay/internal/eb;->b:Lru/rustore/sdk/pay/internal/eb;

    .line 523
    .line 524
    goto :goto_a

    .line 525
    :goto_b
    new-instance v5, Lru/rustore/sdk/pay/internal/rd;

    .line 526
    .line 527
    move-object/from16 v6, v22

    .line 528
    .line 529
    move-object/from16 v7, v23

    .line 530
    .line 531
    move-object/from16 v8, v24

    .line 532
    .line 533
    invoke-direct/range {v5 .. v14}, Lru/rustore/sdk/pay/internal/rd;-><init>(Lru/rustore/sdk/pay/model/OrderId;Lru/rustore/sdk/pay/model/ProductId;Lru/rustore/sdk/pay/model/PurchaseId;Lru/rustore/sdk/pay/model/InvoiceId;Lru/rustore/sdk/pay/model/PurchaseType;Lru/rustore/sdk/pay/model/ProductType;Lru/rustore/sdk/pay/internal/wi;ZLru/rustore/sdk/pay/internal/eb;)V

    .line 534
    .line 535
    .line 536
    return-object v5
.end method
