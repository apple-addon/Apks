.class public final Lru/rustore/sdk/pay/internal/i6;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public final a:Lru/rustore/sdk/pay/internal/i5;

.field public final b:Lru/rustore/sdk/pay/internal/r3;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/pay/internal/i5;Lru/rustore/sdk/pay/internal/r3;)V
    .locals 1

    .line 1
    const-string v0, "couponsMapper"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "bonusesMapper"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/i6;->a:Lru/rustore/sdk/pay/internal/i5;

    .line 15
    .line 16
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/i6;->b:Lru/rustore/sdk/pay/internal/r3;

    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public final a(Lru/rustore/sdk/pay/internal/s5;)Lru/rustore/sdk/pay/internal/q5;
    .locals 20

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
    new-instance v2, Lru/rustore/sdk/pay/internal/q5;

    .line 11
    .line 12
    iget-object v3, v0, Lru/rustore/sdk/pay/internal/i6;->a:Lru/rustore/sdk/pay/internal/i5;

    .line 13
    .line 14
    iget-object v4, v1, Lru/rustore/sdk/pay/internal/s5;->a:Lru/rustore/sdk/pay/internal/g5;

    .line 15
    .line 16
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 17
    .line 18
    .line 19
    if-eqz v4, :cond_13

    .line 20
    .line 21
    iget-object v6, v4, Lru/rustore/sdk/pay/internal/g5;->a:Ljava/util/List;

    .line 22
    .line 23
    if-eqz v6, :cond_13

    .line 24
    .line 25
    new-instance v7, Ljava/util/ArrayList;

    .line 26
    .line 27
    invoke-static {v6}, Lkotlin/collections/CollectionsKt;->x(Ljava/lang/Iterable;)I

    .line 28
    .line 29
    .line 30
    move-result v8

    .line 31
    invoke-direct {v7, v8}, Ljava/util/ArrayList;-><init>(I)V

    .line 32
    .line 33
    .line 34
    invoke-interface {v6}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 35
    .line 36
    .line 37
    move-result-object v6

    .line 38
    :goto_0
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    .line 39
    .line 40
    .line 41
    move-result v8

    .line 42
    if-eqz v8, :cond_14

    .line 43
    .line 44
    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object v8

    .line 48
    check-cast v8, Lru/rustore/sdk/pay/internal/p4;

    .line 49
    .line 50
    new-instance v9, Lru/rustore/sdk/pay/internal/n4;

    .line 51
    .line 52
    iget-object v10, v8, Lru/rustore/sdk/pay/internal/p4;->a:Ljava/lang/String;

    .line 53
    .line 54
    const-string v11, "value"

    .line 55
    .line 56
    invoke-static {v10, v11}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 57
    .line 58
    .line 59
    invoke-static {v10}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    .line 60
    .line 61
    .line 62
    move-result v12

    .line 63
    const-string v13, "Check failed."

    .line 64
    .line 65
    if-nez v12, :cond_12

    .line 66
    .line 67
    iget-wide v14, v8, Lru/rustore/sdk/pay/internal/p4;->b:J

    .line 68
    .line 69
    const-wide/16 v16, 0x0

    .line 70
    .line 71
    cmp-long v12, v14, v16

    .line 72
    .line 73
    if-lez v12, :cond_11

    .line 74
    .line 75
    iget-object v12, v3, Lru/rustore/sdk/pay/internal/i5;->a:Lru/rustore/sdk/pay/internal/o5;

    .line 76
    .line 77
    iget-object v13, v8, Lru/rustore/sdk/pay/internal/p4;->d:Lru/rustore/sdk/pay/internal/r4;

    .line 78
    .line 79
    iget-object v13, v13, Lru/rustore/sdk/pay/internal/r4;->a:Ljava/lang/String;

    .line 80
    .line 81
    invoke-virtual {v12}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 82
    .line 83
    .line 84
    invoke-static {v13}, Lru/rustore/sdk/pay/internal/o5;->a(Ljava/lang/String;)Ljava/util/Date;

    .line 85
    .line 86
    .line 87
    move-result-object v13

    .line 88
    iget-object v12, v3, Lru/rustore/sdk/pay/internal/i5;->a:Lru/rustore/sdk/pay/internal/o5;

    .line 89
    .line 90
    iget-object v5, v8, Lru/rustore/sdk/pay/internal/p4;->d:Lru/rustore/sdk/pay/internal/r4;

    .line 91
    .line 92
    iget-object v5, v5, Lru/rustore/sdk/pay/internal/r4;->b:Ljava/lang/String;

    .line 93
    .line 94
    invoke-virtual {v12}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 95
    .line 96
    .line 97
    invoke-static {v5}, Lru/rustore/sdk/pay/internal/o5;->a(Ljava/lang/String;)Ljava/util/Date;

    .line 98
    .line 99
    .line 100
    move-result-object v5

    .line 101
    iget-object v12, v3, Lru/rustore/sdk/pay/internal/i5;->b:Lru/rustore/sdk/pay/internal/y4;

    .line 102
    .line 103
    move-object/from16 v16, v5

    .line 104
    .line 105
    iget-object v5, v8, Lru/rustore/sdk/pay/internal/p4;->e:Ljava/lang/String;

    .line 106
    .line 107
    move-object/from16 v19, v6

    .line 108
    .line 109
    iget-object v6, v8, Lru/rustore/sdk/pay/internal/p4;->f:Ljava/lang/String;

    .line 110
    .line 111
    invoke-virtual {v12}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 112
    .line 113
    .line 114
    move-object/from16 v17, v9

    .line 115
    .line 116
    const-string v9, "status"

    .line 117
    .line 118
    invoke-static {v5, v9}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 119
    .line 120
    .line 121
    invoke-virtual {v5}, Ljava/lang/String;->hashCode()I

    .line 122
    .line 123
    .line 124
    move-result v9

    .line 125
    move-object/from16 v18, v10

    .line 126
    .line 127
    const v10, 0x36141b13

    .line 128
    .line 129
    .line 130
    if-eq v9, v10, :cond_4

    .line 131
    .line 132
    const v10, 0x72c27306

    .line 133
    .line 134
    .line 135
    if-eq v9, v10, :cond_3

    .line 136
    .line 137
    const v10, 0x76a8d56c

    .line 138
    .line 139
    .line 140
    if-ne v9, v10, :cond_10

    .line 141
    .line 142
    const-string v9, "CLOSED"

    .line 143
    .line 144
    invoke-virtual {v5, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 145
    .line 146
    .line 147
    move-result v9

    .line 148
    if-eqz v9, :cond_10

    .line 149
    .line 150
    if-eqz v6, :cond_2

    .line 151
    .line 152
    invoke-virtual {v6}, Ljava/lang/String;->hashCode()I

    .line 153
    .line 154
    .line 155
    move-result v5

    .line 156
    const v9, -0x3d7fc6cf

    .line 157
    .line 158
    .line 159
    if-eq v5, v9, :cond_1

    .line 160
    .line 161
    const v9, -0x233dccfb

    .line 162
    .line 163
    .line 164
    if-eq v5, v9, :cond_0

    .line 165
    .line 166
    const v9, 0x27e3bd

    .line 167
    .line 168
    .line 169
    if-ne v5, v9, :cond_2

    .line 170
    .line 171
    const-string v5, "USED"

    .line 172
    .line 173
    invoke-virtual {v6, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 174
    .line 175
    .line 176
    move-result v5

    .line 177
    if-eqz v5, :cond_2

    .line 178
    .line 179
    sget-object v5, Lru/rustore/sdk/pay/internal/s4;->a:Lru/rustore/sdk/pay/internal/s4;

    .line 180
    .line 181
    goto :goto_1

    .line 182
    :cond_0
    const-string v5, "EXPIRED"

    .line 183
    .line 184
    invoke-virtual {v6, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 185
    .line 186
    .line 187
    move-result v5

    .line 188
    if-eqz v5, :cond_2

    .line 189
    .line 190
    sget-object v5, Lru/rustore/sdk/pay/internal/s4;->b:Lru/rustore/sdk/pay/internal/s4;

    .line 191
    .line 192
    goto :goto_1

    .line 193
    :cond_1
    const-string v5, "CANCELLED"

    .line 194
    .line 195
    invoke-virtual {v6, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 196
    .line 197
    .line 198
    move-result v5

    .line 199
    if-eqz v5, :cond_2

    .line 200
    .line 201
    sget-object v5, Lru/rustore/sdk/pay/internal/s4;->c:Lru/rustore/sdk/pay/internal/s4;

    .line 202
    .line 203
    :goto_1
    new-instance v6, Lru/rustore/sdk/pay/internal/x4$b;

    .line 204
    .line 205
    invoke-direct {v6, v5}, Lru/rustore/sdk/pay/internal/x4$b;-><init>(Lru/rustore/sdk/pay/internal/s4;)V

    .line 206
    .line 207
    .line 208
    goto :goto_2

    .line 209
    :cond_2
    new-instance v1, Ljava/lang/IllegalArgumentException;

    .line 210
    .line 211
    const-string v2, "Unsupported resolution reason: "

    .line 212
    .line 213
    invoke-static {v2, v6}, Lׅ/hw1;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 214
    .line 215
    .line 216
    move-result-object v2

    .line 217
    invoke-direct {v1, v2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 218
    .line 219
    .line 220
    iget-object v2, v12, Lru/rustore/sdk/pay/internal/y4;->a:Lru/rustore/sdk/pay/internal/r9;

    .line 221
    .line 222
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 223
    .line 224
    .line 225
    iget-object v2, v2, Lru/rustore/sdk/pay/internal/r9;->a:Lׅ/f22;

    .line 226
    .line 227
    invoke-static {v2, v1}, Lׅ/f22;->В(Lׅ/f22;Ljava/lang/Throwable;)V

    .line 228
    .line 229
    .line 230
    throw v1

    .line 231
    :cond_3
    const-string v6, "ACTIVE"

    .line 232
    .line 233
    invoke-virtual {v5, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 234
    .line 235
    .line 236
    move-result v6

    .line 237
    if-eqz v6, :cond_10

    .line 238
    .line 239
    sget-object v6, Lru/rustore/sdk/pay/internal/x4$a;->a:Lru/rustore/sdk/pay/internal/x4$a;

    .line 240
    .line 241
    goto :goto_2

    .line 242
    :cond_4
    const-string v6, "PROCESSING"

    .line 243
    .line 244
    invoke-virtual {v5, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 245
    .line 246
    .line 247
    move-result v6

    .line 248
    if-eqz v6, :cond_10

    .line 249
    .line 250
    sget-object v6, Lru/rustore/sdk/pay/internal/x4$c;->a:Lru/rustore/sdk/pay/internal/x4$c;

    .line 251
    .line 252
    :goto_2
    iget-object v5, v8, Lru/rustore/sdk/pay/internal/p4;->c:Ljava/lang/String;

    .line 253
    .line 254
    invoke-static {v5, v11}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 255
    .line 256
    .line 257
    iget-object v9, v3, Lru/rustore/sdk/pay/internal/i5;->c:Lru/rustore/sdk/pay/internal/u4;

    .line 258
    .line 259
    iget-object v10, v8, Lru/rustore/sdk/pay/internal/p4;->g:Ljava/lang/String;

    .line 260
    .line 261
    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 262
    .line 263
    .line 264
    const-string v9, "segment"

    .line 265
    .line 266
    invoke-static {v10, v9}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 267
    .line 268
    .line 269
    invoke-virtual {v10}, Ljava/lang/String;->hashCode()I

    .line 270
    .line 271
    .line 272
    move-result v9

    .line 273
    const/16 v11, 0x5a

    .line 274
    .line 275
    if-eq v9, v11, :cond_d

    .line 276
    .line 277
    packed-switch v9, :pswitch_data_0

    .line 278
    .line 279
    .line 280
    goto/16 :goto_3

    .line 281
    .line 282
    :pswitch_0
    const-string v9, "H"

    .line 283
    .line 284
    invoke-virtual {v10, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 285
    .line 286
    .line 287
    move-result v9

    .line 288
    if-nez v9, :cond_5

    .line 289
    .line 290
    goto/16 :goto_3

    .line 291
    .line 292
    :cond_5
    sget-object v9, Lru/rustore/sdk/pay/internal/t4;->h:Lru/rustore/sdk/pay/internal/t4;

    .line 293
    .line 294
    goto/16 :goto_4

    .line 295
    .line 296
    :pswitch_1
    const-string v9, "G"

    .line 297
    .line 298
    invoke-virtual {v10, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 299
    .line 300
    .line 301
    move-result v9

    .line 302
    if-nez v9, :cond_6

    .line 303
    .line 304
    goto :goto_3

    .line 305
    :cond_6
    sget-object v9, Lru/rustore/sdk/pay/internal/t4;->g:Lru/rustore/sdk/pay/internal/t4;

    .line 306
    .line 307
    goto :goto_4

    .line 308
    :pswitch_2
    const-string v9, "F"

    .line 309
    .line 310
    invoke-virtual {v10, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 311
    .line 312
    .line 313
    move-result v9

    .line 314
    if-nez v9, :cond_7

    .line 315
    .line 316
    goto :goto_3

    .line 317
    :cond_7
    sget-object v9, Lru/rustore/sdk/pay/internal/t4;->f:Lru/rustore/sdk/pay/internal/t4;

    .line 318
    .line 319
    goto :goto_4

    .line 320
    :pswitch_3
    const-string v9, "E"

    .line 321
    .line 322
    invoke-virtual {v10, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 323
    .line 324
    .line 325
    move-result v9

    .line 326
    if-nez v9, :cond_8

    .line 327
    .line 328
    goto :goto_3

    .line 329
    :cond_8
    sget-object v9, Lru/rustore/sdk/pay/internal/t4;->e:Lru/rustore/sdk/pay/internal/t4;

    .line 330
    .line 331
    goto :goto_4

    .line 332
    :pswitch_4
    const-string v9, "D"

    .line 333
    .line 334
    invoke-virtual {v10, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 335
    .line 336
    .line 337
    move-result v9

    .line 338
    if-nez v9, :cond_9

    .line 339
    .line 340
    goto :goto_3

    .line 341
    :cond_9
    sget-object v9, Lru/rustore/sdk/pay/internal/t4;->d:Lru/rustore/sdk/pay/internal/t4;

    .line 342
    .line 343
    goto :goto_4

    .line 344
    :pswitch_5
    const-string v9, "C"

    .line 345
    .line 346
    invoke-virtual {v10, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 347
    .line 348
    .line 349
    move-result v9

    .line 350
    if-nez v9, :cond_a

    .line 351
    .line 352
    goto :goto_3

    .line 353
    :cond_a
    sget-object v9, Lru/rustore/sdk/pay/internal/t4;->c:Lru/rustore/sdk/pay/internal/t4;

    .line 354
    .line 355
    goto :goto_4

    .line 356
    :pswitch_6
    const-string v9, "B"

    .line 357
    .line 358
    invoke-virtual {v10, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 359
    .line 360
    .line 361
    move-result v9

    .line 362
    if-nez v9, :cond_b

    .line 363
    .line 364
    goto :goto_3

    .line 365
    :cond_b
    sget-object v9, Lru/rustore/sdk/pay/internal/t4;->b:Lru/rustore/sdk/pay/internal/t4;

    .line 366
    .line 367
    goto :goto_4

    .line 368
    :pswitch_7
    const-string v9, "A"

    .line 369
    .line 370
    invoke-virtual {v10, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 371
    .line 372
    .line 373
    move-result v9

    .line 374
    if-nez v9, :cond_c

    .line 375
    .line 376
    goto :goto_3

    .line 377
    :cond_c
    sget-object v9, Lru/rustore/sdk/pay/internal/t4;->a:Lru/rustore/sdk/pay/internal/t4;

    .line 378
    .line 379
    goto :goto_4

    .line 380
    :cond_d
    const-string v9, "Z"

    .line 381
    .line 382
    invoke-virtual {v10, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 383
    .line 384
    .line 385
    move-result v9

    .line 386
    if-eqz v9, :cond_e

    .line 387
    .line 388
    sget-object v9, Lru/rustore/sdk/pay/internal/t4;->i:Lru/rustore/sdk/pay/internal/t4;

    .line 389
    .line 390
    goto :goto_4

    .line 391
    :cond_e
    :goto_3
    sget-object v9, Lru/rustore/sdk/pay/internal/t4;->a:Lru/rustore/sdk/pay/internal/t4;

    .line 392
    .line 393
    :goto_4
    iget-object v10, v3, Lru/rustore/sdk/pay/internal/i5;->d:Lru/rustore/sdk/pay/internal/c5;

    .line 394
    .line 395
    iget-object v8, v8, Lru/rustore/sdk/pay/internal/p4;->h:Ljava/lang/String;

    .line 396
    .line 397
    invoke-virtual {v10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 398
    .line 399
    .line 400
    const-string v10, "FIRST_PURCHASE_ONLY"

    .line 401
    .line 402
    invoke-static {v8, v10}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 403
    .line 404
    .line 405
    move-result v8

    .line 406
    if-eqz v8, :cond_f

    .line 407
    .line 408
    sget-object v8, Lru/rustore/sdk/pay/internal/b5;->a:Lru/rustore/sdk/pay/internal/b5;

    .line 409
    .line 410
    :goto_5
    move-object/from16 v10, v17

    .line 411
    .line 412
    move-object/from16 v17, v9

    .line 413
    .line 414
    move-object v9, v10

    .line 415
    move-wide v11, v14

    .line 416
    move-object/from16 v14, v16

    .line 417
    .line 418
    move-object/from16 v10, v18

    .line 419
    .line 420
    move-object/from16 v16, v5

    .line 421
    .line 422
    move-object v15, v6

    .line 423
    move-object/from16 v18, v8

    .line 424
    .line 425
    goto :goto_6

    .line 426
    :cond_f
    sget-object v8, Lru/rustore/sdk/pay/internal/b5;->b:Lru/rustore/sdk/pay/internal/b5;

    .line 427
    .line 428
    goto :goto_5

    .line 429
    :goto_6
    invoke-direct/range {v9 .. v18}, Lru/rustore/sdk/pay/internal/n4;-><init>(Ljava/lang/String;JLjava/util/Date;Ljava/util/Date;Lru/rustore/sdk/pay/internal/x4;Ljava/lang/String;Lru/rustore/sdk/pay/internal/t4;Lru/rustore/sdk/pay/internal/b5;)V

    .line 430
    .line 431
    .line 432
    invoke-virtual {v7, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 433
    .line 434
    .line 435
    move-object/from16 v6, v19

    .line 436
    .line 437
    goto/16 :goto_0

    .line 438
    .line 439
    :cond_10
    new-instance v1, Ljava/lang/IllegalArgumentException;

    .line 440
    .line 441
    const-string v2, "Unsupported coupon status: "

    .line 442
    .line 443
    invoke-virtual {v2, v5}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 444
    .line 445
    .line 446
    move-result-object v2

    .line 447
    invoke-direct {v1, v2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 448
    .line 449
    .line 450
    iget-object v2, v12, Lru/rustore/sdk/pay/internal/y4;->a:Lru/rustore/sdk/pay/internal/r9;

    .line 451
    .line 452
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 453
    .line 454
    .line 455
    iget-object v2, v2, Lru/rustore/sdk/pay/internal/r9;->a:Lׅ/f22;

    .line 456
    .line 457
    invoke-static {v2, v1}, Lׅ/f22;->В(Lׅ/f22;Ljava/lang/Throwable;)V

    .line 458
    .line 459
    .line 460
    throw v1

    .line 461
    :cond_11
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 462
    .line 463
    invoke-direct {v1, v13}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 464
    .line 465
    .line 466
    throw v1

    .line 467
    :cond_12
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 468
    .line 469
    invoke-direct {v1, v13}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 470
    .line 471
    .line 472
    throw v1

    .line 473
    :cond_13
    const/4 v7, 0x0

    .line 474
    :cond_14
    if-eqz v4, :cond_15

    .line 475
    .line 476
    iget-object v3, v4, Lru/rustore/sdk/pay/internal/g5;->b:Ljava/util/List;

    .line 477
    .line 478
    if-eqz v3, :cond_15

    .line 479
    .line 480
    new-instance v5, Ljava/util/ArrayList;

    .line 481
    .line 482
    invoke-static {v3}, Lkotlin/collections/CollectionsKt;->x(Ljava/lang/Iterable;)I

    .line 483
    .line 484
    .line 485
    move-result v6

    .line 486
    invoke-direct {v5, v6}, Ljava/util/ArrayList;-><init>(I)V

    .line 487
    .line 488
    .line 489
    invoke-interface {v3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 490
    .line 491
    .line 492
    move-result-object v3

    .line 493
    :goto_7
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 494
    .line 495
    .line 496
    move-result v6

    .line 497
    if-eqz v6, :cond_16

    .line 498
    .line 499
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 500
    .line 501
    .line 502
    move-result-object v6

    .line 503
    check-cast v6, Lru/rustore/sdk/pay/internal/bp;

    .line 504
    .line 505
    new-instance v8, Lru/rustore/sdk/pay/internal/ap;

    .line 506
    .line 507
    iget-object v6, v6, Lru/rustore/sdk/pay/internal/bp;->a:Ljava/lang/String;

    .line 508
    .line 509
    invoke-direct {v8, v6}, Lru/rustore/sdk/pay/internal/ap;-><init>(Ljava/lang/String;)V

    .line 510
    .line 511
    .line 512
    invoke-virtual {v5, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 513
    .line 514
    .line 515
    goto :goto_7

    .line 516
    :cond_15
    const/4 v5, 0x0

    .line 517
    :cond_16
    if-eqz v7, :cond_1d

    .line 518
    .line 519
    invoke-interface {v7}, Ljava/util/Collection;->isEmpty()Z

    .line 520
    .line 521
    .line 522
    move-result v3

    .line 523
    if-eqz v3, :cond_17

    .line 524
    .line 525
    goto :goto_8

    .line 526
    :cond_17
    if-nez v5, :cond_18

    .line 527
    .line 528
    goto :goto_8

    .line 529
    :cond_18
    iget-object v3, v4, Lru/rustore/sdk/pay/internal/g5;->c:Ljava/lang/String;

    .line 530
    .line 531
    const-string v6, "LOCKED"

    .line 532
    .line 533
    invoke-static {v3, v6}, Lkotlin/text/StringsKt;->K(Ljava/lang/String;Ljava/lang/String;)Z

    .line 534
    .line 535
    .line 536
    move-result v3

    .line 537
    if-eqz v3, :cond_19

    .line 538
    .line 539
    invoke-interface {v5}, Ljava/util/List;->isEmpty()Z

    .line 540
    .line 541
    .line 542
    move-result v3

    .line 543
    if-eqz v3, :cond_19

    .line 544
    .line 545
    new-instance v3, Lru/rustore/sdk/pay/internal/e5$d;

    .line 546
    .line 547
    invoke-direct {v3, v7}, Lru/rustore/sdk/pay/internal/e5$d;-><init>(Ljava/util/ArrayList;)V

    .line 548
    .line 549
    .line 550
    goto :goto_9

    .line 551
    :cond_19
    iget-object v3, v4, Lru/rustore/sdk/pay/internal/g5;->c:Ljava/lang/String;

    .line 552
    .line 553
    invoke-static {v3, v6}, Lkotlin/text/StringsKt;->K(Ljava/lang/String;Ljava/lang/String;)Z

    .line 554
    .line 555
    .line 556
    move-result v3

    .line 557
    if-eqz v3, :cond_1a

    .line 558
    .line 559
    invoke-interface {v5}, Ljava/util/Collection;->isEmpty()Z

    .line 560
    .line 561
    .line 562
    move-result v3

    .line 563
    if-nez v3, :cond_1a

    .line 564
    .line 565
    new-instance v3, Lru/rustore/sdk/pay/internal/e5$b;

    .line 566
    .line 567
    invoke-direct {v3, v7, v5}, Lru/rustore/sdk/pay/internal/e5$b;-><init>(Ljava/util/ArrayList;Ljava/util/ArrayList;)V

    .line 568
    .line 569
    .line 570
    goto :goto_9

    .line 571
    :cond_1a
    iget-object v3, v4, Lru/rustore/sdk/pay/internal/g5;->c:Ljava/lang/String;

    .line 572
    .line 573
    const-string v6, "UNLOCKED"

    .line 574
    .line 575
    invoke-static {v3, v6}, Lkotlin/text/StringsKt;->K(Ljava/lang/String;Ljava/lang/String;)Z

    .line 576
    .line 577
    .line 578
    move-result v3

    .line 579
    if-eqz v3, :cond_1b

    .line 580
    .line 581
    invoke-interface {v5}, Ljava/util/List;->isEmpty()Z

    .line 582
    .line 583
    .line 584
    move-result v3

    .line 585
    if-eqz v3, :cond_1b

    .line 586
    .line 587
    new-instance v3, Lru/rustore/sdk/pay/internal/e5$c;

    .line 588
    .line 589
    invoke-direct {v3, v7}, Lru/rustore/sdk/pay/internal/e5$c;-><init>(Ljava/util/ArrayList;)V

    .line 590
    .line 591
    .line 592
    goto :goto_9

    .line 593
    :cond_1b
    iget-object v3, v4, Lru/rustore/sdk/pay/internal/g5;->c:Ljava/lang/String;

    .line 594
    .line 595
    invoke-static {v3, v6}, Lkotlin/text/StringsKt;->K(Ljava/lang/String;Ljava/lang/String;)Z

    .line 596
    .line 597
    .line 598
    move-result v3

    .line 599
    if-eqz v3, :cond_1c

    .line 600
    .line 601
    invoke-interface {v5}, Ljava/util/Collection;->isEmpty()Z

    .line 602
    .line 603
    .line 604
    move-result v3

    .line 605
    if-nez v3, :cond_1c

    .line 606
    .line 607
    new-instance v3, Lru/rustore/sdk/pay/internal/e5$a;

    .line 608
    .line 609
    invoke-direct {v3, v7, v5}, Lru/rustore/sdk/pay/internal/e5$a;-><init>(Ljava/util/ArrayList;Ljava/util/ArrayList;)V

    .line 610
    .line 611
    .line 612
    goto :goto_9

    .line 613
    :cond_1c
    sget-object v3, Lru/rustore/sdk/pay/internal/e5$e;->a:Lru/rustore/sdk/pay/internal/e5$e;

    .line 614
    .line 615
    goto :goto_9

    .line 616
    :cond_1d
    :goto_8
    sget-object v3, Lru/rustore/sdk/pay/internal/e5$e;->a:Lru/rustore/sdk/pay/internal/e5$e;

    .line 617
    .line 618
    :goto_9
    iget-object v4, v0, Lru/rustore/sdk/pay/internal/i6;->b:Lru/rustore/sdk/pay/internal/r3;

    .line 619
    .line 620
    iget-object v5, v1, Lru/rustore/sdk/pay/internal/s5;->b:Lru/rustore/sdk/pay/internal/p3;

    .line 621
    .line 622
    invoke-virtual {v4, v5}, Lru/rustore/sdk/pay/internal/r3;->b(Lru/rustore/sdk/pay/internal/p3;)Lru/rustore/sdk/pay/internal/n3;

    .line 623
    .line 624
    .line 625
    move-result-object v4

    .line 626
    new-instance v5, Lru/rustore/sdk/pay/internal/c6;

    .line 627
    .line 628
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/s5;->c:Lru/rustore/sdk/pay/internal/e6;

    .line 629
    .line 630
    iget-wide v6, v1, Lru/rustore/sdk/pay/internal/e6;->c:J

    .line 631
    .line 632
    iget-wide v8, v1, Lru/rustore/sdk/pay/internal/e6;->d:J

    .line 633
    .line 634
    iget-wide v10, v1, Lru/rustore/sdk/pay/internal/e6;->e:J

    .line 635
    .line 636
    iget-wide v12, v1, Lru/rustore/sdk/pay/internal/e6;->a:J

    .line 637
    .line 638
    iget-wide v14, v1, Lru/rustore/sdk/pay/internal/e6;->b:J

    .line 639
    .line 640
    invoke-direct/range {v5 .. v15}, Lru/rustore/sdk/pay/internal/c6;-><init>(JJJJJ)V

    .line 641
    .line 642
    .line 643
    invoke-direct {v2, v3, v4, v5}, Lru/rustore/sdk/pay/internal/q5;-><init>(Lru/rustore/sdk/pay/internal/e5;Lru/rustore/sdk/pay/internal/n3;Lru/rustore/sdk/pay/internal/c6;)V

    .line 644
    .line 645
    .line 646
    return-object v2

    .line 647
    :pswitch_data_0
    .packed-switch 0x41
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
