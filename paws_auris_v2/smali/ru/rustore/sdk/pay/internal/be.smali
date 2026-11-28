.class public final Lru/rustore/sdk/pay/internal/be;
.super Lkotlin/jvm/internal/Lambda;
.source "_"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Lru/rustore/sdk/pay/internal/ce;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/pay/internal/ce;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/be;->a:Lru/rustore/sdk/pay/internal/ce;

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
    .locals 19

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    check-cast v0, Ljava/util/List;

    .line 4
    .line 5
    const-string v1, "products"

    .line 6
    .line 7
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    move-object/from16 v1, p0

    .line 11
    .line 12
    iget-object v2, v1, Lru/rustore/sdk/pay/internal/be;->a:Lru/rustore/sdk/pay/internal/ce;

    .line 13
    .line 14
    iget-object v2, v2, Lru/rustore/sdk/pay/internal/ce;->b:Lru/rustore/sdk/pay/internal/qd;

    .line 15
    .line 16
    new-instance v3, Ljava/util/ArrayList;

    .line 17
    .line 18
    invoke-static {v0}, Lkotlin/collections/CollectionsKt;->x(Ljava/lang/Iterable;)I

    .line 19
    .line 20
    .line 21
    move-result v4

    .line 22
    invoke-direct {v3, v4}, Ljava/util/ArrayList;-><init>(I)V

    .line 23
    .line 24
    .line 25
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 30
    .line 31
    .line 32
    move-result v4

    .line 33
    if-eqz v4, :cond_c

    .line 34
    .line 35
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object v4

    .line 39
    check-cast v4, Lru/rustore/sdk/pay/internal/jd;

    .line 40
    .line 41
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 42
    .line 43
    .line 44
    const-string v5, "dto"

    .line 45
    .line 46
    invoke-static {v4, v5}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    new-instance v7, Lru/rustore/sdk/pay/model/ProductId;

    .line 50
    .line 51
    iget-object v5, v4, Lru/rustore/sdk/pay/internal/jd;->a:Ljava/lang/String;

    .line 52
    .line 53
    invoke-direct {v7, v5}, Lru/rustore/sdk/pay/model/ProductId;-><init>(Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    iget-object v5, v2, Lru/rustore/sdk/pay/internal/qd;->a:Lru/rustore/sdk/pay/internal/de;

    .line 57
    .line 58
    iget-object v6, v4, Lru/rustore/sdk/pay/internal/jd;->b:Ljava/lang/String;

    .line 59
    .line 60
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 61
    .line 62
    .line 63
    invoke-static {v6}, Lru/rustore/sdk/pay/internal/de;->a(Ljava/lang/String;)Lru/rustore/sdk/pay/model/ProductType;

    .line 64
    .line 65
    .line 66
    move-result-object v8

    .line 67
    new-instance v9, Lru/rustore/sdk/pay/model/AmountLabel;

    .line 68
    .line 69
    iget-object v5, v4, Lru/rustore/sdk/pay/internal/jd;->c:Ljava/lang/String;

    .line 70
    .line 71
    invoke-direct {v9, v5}, Lru/rustore/sdk/pay/model/AmountLabel;-><init>(Ljava/lang/String;)V

    .line 72
    .line 73
    .line 74
    iget-object v5, v4, Lru/rustore/sdk/pay/internal/jd;->d:Ljava/lang/Integer;

    .line 75
    .line 76
    const/4 v6, 0x0

    .line 77
    if-eqz v5, :cond_0

    .line 78
    .line 79
    invoke-virtual {v5}, Ljava/lang/Number;->intValue()I

    .line 80
    .line 81
    .line 82
    move-result v5

    .line 83
    new-instance v10, Lru/rustore/sdk/pay/model/Price;

    .line 84
    .line 85
    invoke-direct {v10, v5}, Lru/rustore/sdk/pay/model/Price;-><init>(I)V

    .line 86
    .line 87
    .line 88
    goto :goto_1

    .line 89
    :cond_0
    move-object v10, v6

    .line 90
    :goto_1
    new-instance v11, Lru/rustore/sdk/pay/model/Currency;

    .line 91
    .line 92
    iget-object v5, v4, Lru/rustore/sdk/pay/internal/jd;->e:Ljava/lang/String;

    .line 93
    .line 94
    invoke-direct {v11, v5}, Lru/rustore/sdk/pay/model/Currency;-><init>(Ljava/lang/String;)V

    .line 95
    .line 96
    .line 97
    new-instance v12, Lru/rustore/sdk/pay/model/Url;

    .line 98
    .line 99
    iget-object v5, v4, Lru/rustore/sdk/pay/internal/jd;->f:Ljava/lang/String;

    .line 100
    .line 101
    invoke-direct {v12, v5}, Lru/rustore/sdk/pay/model/Url;-><init>(Ljava/lang/String;)V

    .line 102
    .line 103
    .line 104
    iget-object v5, v4, Lru/rustore/sdk/pay/internal/jd;->g:Ljava/lang/String;

    .line 105
    .line 106
    if-eqz v5, :cond_1

    .line 107
    .line 108
    new-instance v13, Lru/rustore/sdk/pay/model/Url;

    .line 109
    .line 110
    invoke-direct {v13, v5}, Lru/rustore/sdk/pay/model/Url;-><init>(Ljava/lang/String;)V

    .line 111
    .line 112
    .line 113
    goto :goto_2

    .line 114
    :cond_1
    move-object v13, v6

    .line 115
    :goto_2
    new-instance v14, Lru/rustore/sdk/pay/model/Title;

    .line 116
    .line 117
    iget-object v5, v4, Lru/rustore/sdk/pay/internal/jd;->h:Ljava/lang/String;

    .line 118
    .line 119
    invoke-direct {v14, v5}, Lru/rustore/sdk/pay/model/Title;-><init>(Ljava/lang/String;)V

    .line 120
    .line 121
    .line 122
    iget-object v5, v4, Lru/rustore/sdk/pay/internal/jd;->i:Ljava/lang/String;

    .line 123
    .line 124
    if-eqz v5, :cond_2

    .line 125
    .line 126
    new-instance v15, Lru/rustore/sdk/pay/model/Description;

    .line 127
    .line 128
    invoke-direct {v15, v5}, Lru/rustore/sdk/pay/model/Description;-><init>(Ljava/lang/String;)V

    .line 129
    .line 130
    .line 131
    goto :goto_3

    .line 132
    :cond_2
    move-object v15, v6

    .line 133
    :goto_3
    iget-object v4, v4, Lru/rustore/sdk/pay/internal/jd;->j:Lru/rustore/sdk/pay/internal/sq;

    .line 134
    .line 135
    if-eqz v4, :cond_b

    .line 136
    .line 137
    iget-object v5, v2, Lru/rustore/sdk/pay/internal/qd;->b:Lru/rustore/sdk/pay/internal/tq;

    .line 138
    .line 139
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 140
    .line 141
    .line 142
    iget-object v4, v4, Lru/rustore/sdk/pay/internal/sq;->a:Ljava/util/ArrayList;

    .line 143
    .line 144
    new-instance v5, Ljava/util/ArrayList;

    .line 145
    .line 146
    invoke-static {v4}, Lkotlin/collections/CollectionsKt;->x(Ljava/lang/Iterable;)I

    .line 147
    .line 148
    .line 149
    move-result v6

    .line 150
    invoke-direct {v5, v6}, Ljava/util/ArrayList;-><init>(I)V

    .line 151
    .line 152
    .line 153
    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    .line 154
    .line 155
    .line 156
    move-result v6

    .line 157
    const/16 v16, 0x0

    .line 158
    .line 159
    move-object/from16 p1, v0

    .line 160
    .line 161
    const/4 v0, 0x0

    .line 162
    :goto_4
    if-ge v0, v6, :cond_a

    .line 163
    .line 164
    invoke-virtual {v4, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 165
    .line 166
    .line 167
    move-result-object v16

    .line 168
    add-int/lit8 v0, v0, 0x1

    .line 169
    .line 170
    move/from16 v17, v0

    .line 171
    .line 172
    move-object/from16 v0, v16

    .line 173
    .line 174
    check-cast v0, Lru/rustore/sdk/pay/internal/uq;

    .line 175
    .line 176
    iget-object v1, v0, Lru/rustore/sdk/pay/internal/uq;->a:Ljava/lang/String;

    .line 177
    .line 178
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 179
    .line 180
    .line 181
    move-result v16

    .line 182
    sparse-switch v16, :sswitch_data_0

    .line 183
    .line 184
    .line 185
    goto/16 :goto_6

    .line 186
    .line 187
    :sswitch_0
    move-object/from16 v18, v2

    .line 188
    .line 189
    const-string v2, "STANDARD"

    .line 190
    .line 191
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 192
    .line 193
    .line 194
    move-result v1

    .line 195
    if-eqz v1, :cond_9

    .line 196
    .line 197
    new-instance v1, Lru/rustore/sdk/pay/model/MainPeriod;

    .line 198
    .line 199
    iget-object v2, v0, Lru/rustore/sdk/pay/internal/uq;->b:Ljava/lang/String;

    .line 200
    .line 201
    move-object/from16 v16, v4

    .line 202
    .line 203
    iget-object v4, v0, Lru/rustore/sdk/pay/internal/uq;->c:Ljava/lang/String;

    .line 204
    .line 205
    if-eqz v4, :cond_4

    .line 206
    .line 207
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/uq;->d:Ljava/lang/Integer;

    .line 208
    .line 209
    if-eqz v0, :cond_3

    .line 210
    .line 211
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 212
    .line 213
    .line 214
    move-result v0

    .line 215
    invoke-direct {v1, v2, v4, v0}, Lru/rustore/sdk/pay/model/MainPeriod;-><init>(Ljava/lang/String;Ljava/lang/String;I)V

    .line 216
    .line 217
    .line 218
    goto/16 :goto_5

    .line 219
    .line 220
    :cond_3
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 221
    .line 222
    const-string v1, "Price is required for MAIN period"

    .line 223
    .line 224
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 225
    .line 226
    .line 227
    throw v0

    .line 228
    :cond_4
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 229
    .line 230
    const-string v1, "Currency is required for MAIN period"

    .line 231
    .line 232
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 233
    .line 234
    .line 235
    throw v0

    .line 236
    :sswitch_1
    move-object/from16 v18, v2

    .line 237
    .line 238
    move-object/from16 v16, v4

    .line 239
    .line 240
    const-string v2, "START"

    .line 241
    .line 242
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 243
    .line 244
    .line 245
    move-result v1

    .line 246
    if-eqz v1, :cond_9

    .line 247
    .line 248
    new-instance v1, Lru/rustore/sdk/pay/model/PromoPeriod;

    .line 249
    .line 250
    iget-object v2, v0, Lru/rustore/sdk/pay/internal/uq;->b:Ljava/lang/String;

    .line 251
    .line 252
    iget-object v4, v0, Lru/rustore/sdk/pay/internal/uq;->c:Ljava/lang/String;

    .line 253
    .line 254
    if-eqz v4, :cond_6

    .line 255
    .line 256
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/uq;->d:Ljava/lang/Integer;

    .line 257
    .line 258
    if-eqz v0, :cond_5

    .line 259
    .line 260
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 261
    .line 262
    .line 263
    move-result v0

    .line 264
    invoke-direct {v1, v2, v4, v0}, Lru/rustore/sdk/pay/model/PromoPeriod;-><init>(Ljava/lang/String;Ljava/lang/String;I)V

    .line 265
    .line 266
    .line 267
    goto :goto_5

    .line 268
    :cond_5
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 269
    .line 270
    const-string v1, "Price is required for PROMO period"

    .line 271
    .line 272
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 273
    .line 274
    .line 275
    throw v0

    .line 276
    :cond_6
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 277
    .line 278
    const-string v1, "Currency is required for PROMO period"

    .line 279
    .line 280
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 281
    .line 282
    .line 283
    throw v0

    .line 284
    :sswitch_2
    move-object/from16 v18, v2

    .line 285
    .line 286
    move-object/from16 v16, v4

    .line 287
    .line 288
    const-string v2, "PROMO"

    .line 289
    .line 290
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 291
    .line 292
    .line 293
    move-result v1

    .line 294
    if-eqz v1, :cond_9

    .line 295
    .line 296
    new-instance v1, Lru/rustore/sdk/pay/model/TrialPeriod;

    .line 297
    .line 298
    iget-object v2, v0, Lru/rustore/sdk/pay/internal/uq;->b:Ljava/lang/String;

    .line 299
    .line 300
    iget-object v4, v0, Lru/rustore/sdk/pay/internal/uq;->c:Ljava/lang/String;

    .line 301
    .line 302
    if-eqz v4, :cond_8

    .line 303
    .line 304
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/uq;->d:Ljava/lang/Integer;

    .line 305
    .line 306
    if-eqz v0, :cond_7

    .line 307
    .line 308
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 309
    .line 310
    .line 311
    move-result v0

    .line 312
    invoke-direct {v1, v2, v4, v0}, Lru/rustore/sdk/pay/model/TrialPeriod;-><init>(Ljava/lang/String;Ljava/lang/String;I)V

    .line 313
    .line 314
    .line 315
    goto :goto_5

    .line 316
    :cond_7
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 317
    .line 318
    const-string v1, "Price is required for TRIAL period"

    .line 319
    .line 320
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 321
    .line 322
    .line 323
    throw v0

    .line 324
    :cond_8
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 325
    .line 326
    const-string v1, "Currency is required for TRIAL period"

    .line 327
    .line 328
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 329
    .line 330
    .line 331
    throw v0

    .line 332
    :sswitch_3
    move-object/from16 v18, v2

    .line 333
    .line 334
    move-object/from16 v16, v4

    .line 335
    .line 336
    const-string v2, "GRACE"

    .line 337
    .line 338
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 339
    .line 340
    .line 341
    move-result v1

    .line 342
    if-eqz v1, :cond_9

    .line 343
    .line 344
    new-instance v1, Lru/rustore/sdk/pay/model/GracePeriod;

    .line 345
    .line 346
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/uq;->b:Ljava/lang/String;

    .line 347
    .line 348
    invoke-direct {v1, v0}, Lru/rustore/sdk/pay/model/GracePeriod;-><init>(Ljava/lang/String;)V

    .line 349
    .line 350
    .line 351
    goto :goto_5

    .line 352
    :sswitch_4
    move-object/from16 v18, v2

    .line 353
    .line 354
    move-object/from16 v16, v4

    .line 355
    .line 356
    const-string v2, "HOLD"

    .line 357
    .line 358
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 359
    .line 360
    .line 361
    move-result v1

    .line 362
    if-eqz v1, :cond_9

    .line 363
    .line 364
    new-instance v1, Lru/rustore/sdk/pay/model/HoldPeriod;

    .line 365
    .line 366
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/uq;->b:Ljava/lang/String;

    .line 367
    .line 368
    invoke-direct {v1, v0}, Lru/rustore/sdk/pay/model/HoldPeriod;-><init>(Ljava/lang/String;)V

    .line 369
    .line 370
    .line 371
    :goto_5
    invoke-virtual {v5, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 372
    .line 373
    .line 374
    move-object/from16 v1, p0

    .line 375
    .line 376
    move-object/from16 v4, v16

    .line 377
    .line 378
    move/from16 v0, v17

    .line 379
    .line 380
    move-object/from16 v2, v18

    .line 381
    .line 382
    goto/16 :goto_4

    .line 383
    .line 384
    :cond_9
    :goto_6
    new-instance v1, Ljava/lang/IllegalArgumentException;

    .line 385
    .line 386
    new-instance v2, Ljava/lang/StringBuilder;

    .line 387
    .line 388
    const-string v3, "Unknown period type: "

    .line 389
    .line 390
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 391
    .line 392
    .line 393
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/uq;->a:Ljava/lang/String;

    .line 394
    .line 395
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 396
    .line 397
    .line 398
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 399
    .line 400
    .line 401
    move-result-object v0

    .line 402
    invoke-direct {v1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 403
    .line 404
    .line 405
    throw v1

    .line 406
    :cond_a
    move-object/from16 v18, v2

    .line 407
    .line 408
    new-instance v6, Lru/rustore/sdk/pay/model/SubscriptionInfo;

    .line 409
    .line 410
    invoke-direct {v6, v5}, Lru/rustore/sdk/pay/model/SubscriptionInfo;-><init>(Ljava/util/List;)V

    .line 411
    .line 412
    .line 413
    :goto_7
    move-object/from16 v16, v6

    .line 414
    .line 415
    goto :goto_8

    .line 416
    :cond_b
    move-object/from16 p1, v0

    .line 417
    .line 418
    move-object/from16 v18, v2

    .line 419
    .line 420
    goto :goto_7

    .line 421
    :goto_8
    new-instance v6, Lru/rustore/sdk/pay/model/Product;

    .line 422
    .line 423
    invoke-direct/range {v6 .. v16}, Lru/rustore/sdk/pay/model/Product;-><init>(Lru/rustore/sdk/pay/model/ProductId;Lru/rustore/sdk/pay/model/ProductType;Lru/rustore/sdk/pay/model/AmountLabel;Lru/rustore/sdk/pay/model/Price;Lru/rustore/sdk/pay/model/Currency;Lru/rustore/sdk/pay/model/Url;Lru/rustore/sdk/pay/model/Url;Lru/rustore/sdk/pay/model/Title;Lru/rustore/sdk/pay/model/Description;Lru/rustore/sdk/pay/model/SubscriptionInfo;)V

    .line 424
    .line 425
    .line 426
    invoke-virtual {v3, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 427
    .line 428
    .line 429
    move-object/from16 v1, p0

    .line 430
    .line 431
    move-object/from16 v0, p1

    .line 432
    .line 433
    move-object/from16 v2, v18

    .line 434
    .line 435
    goto/16 :goto_0

    .line 436
    .line 437
    :cond_c
    return-object v3

    .line 438
    nop

    .line 439
    :sswitch_data_0
    .sparse-switch
        0x21ecbf -> :sswitch_4
        0x40ec798 -> :sswitch_3
        0x48dd0ef -> :sswitch_2
        0x4b8cc42 -> :sswitch_1
        0x7ce30ebd -> :sswitch_0
    .end sparse-switch
.end method
