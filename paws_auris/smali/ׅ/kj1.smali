.class public final Lׅ/kj1;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public final A:Ljava/lang/String;

.field public final B:Z

.field public final X:Ljava/lang/String;

.field public final А:Z

.field public final В:Lׅ/mg1;

.field public final Х:Z

.field public final х:Z


# direct methods
.method public synthetic constructor <init>(Lׅ/mg1;ZLjava/lang/String;)V
    .locals 8

    const/4 v5, 0x0

    const/4 v6, 0x1

    const/4 v2, 0x1

    const/4 v7, 0x0

    move-object v0, p0

    move-object v1, p1

    move v3, p2

    move-object v4, p3

    .line 1
    invoke-direct/range {v0 .. v7}, Lׅ/kj1;-><init>(Lׅ/mg1;ZZLjava/lang/String;ZZLjava/lang/String;)V

    return-void
.end method

.method public constructor <init>(Lׅ/mg1;ZZLjava/lang/String;ZZLjava/lang/String;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Lׅ/kj1;->В:Lׅ/mg1;

    .line 4
    iput-boolean p2, p0, Lׅ/kj1;->B:Z

    .line 5
    iput-boolean p3, p0, Lׅ/kj1;->А:Z

    .line 6
    iput-object p4, p0, Lׅ/kj1;->A:Ljava/lang/String;

    .line 7
    iput-boolean p5, p0, Lׅ/kj1;->х:Z

    .line 8
    iput-boolean p6, p0, Lׅ/kj1;->Х:Z

    .line 9
    iput-object p7, p0, Lׅ/kj1;->X:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public final B(Landroid/content/Context;Landroid/database/sqlite/SQLiteDatabase;Lׅ/uo1;ZLׅ/ij1;)Landroid/database/Cursor;
    .locals 36

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move-object/from16 v12, p3

    .line 6
    .line 7
    iget-object v14, v12, Lׅ/uo1;->O:[Lׅ/lj1;

    .line 8
    .line 9
    iget-boolean v15, v12, Lׅ/em0;->Х:Z

    .line 10
    .line 11
    const/4 v2, -0x1

    .line 12
    iput v2, v12, Lׅ/em0;->Р:I

    .line 13
    .line 14
    invoke-virtual {v12}, Lׅ/uo1;->x()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v3

    .line 18
    const/4 v4, 0x0

    .line 19
    if-eqz v3, :cond_0

    .line 20
    .line 21
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    .line 22
    .line 23
    .line 24
    move-result v5

    .line 25
    if-nez v5, :cond_1

    .line 26
    .line 27
    :cond_0
    move-object v3, v4

    .line 28
    :cond_1
    const/4 v5, 0x2

    .line 29
    const/4 v6, 0x1

    .line 30
    if-nez v3, :cond_6

    .line 31
    .line 32
    if-nez p4, :cond_6

    .line 33
    .line 34
    iget-boolean v7, v0, Lׅ/kj1;->х:Z

    .line 35
    .line 36
    if-nez v7, :cond_6

    .line 37
    .line 38
    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    .line 39
    .line 40
    .line 41
    move-result-object v7

    .line 42
    if-eqz v7, :cond_5

    .line 43
    .line 44
    invoke-virtual {v7}, Ljava/util/Locale;->getLanguage()Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v7

    .line 48
    if-eqz v7, :cond_5

    .line 49
    .line 50
    invoke-virtual {v7}, Ljava/lang/String;->hashCode()I

    .line 51
    .line 52
    .line 53
    move-result v8

    .line 54
    const/16 v9, 0xd37

    .line 55
    .line 56
    if-eq v8, v9, :cond_4

    .line 57
    .line 58
    const/16 v9, 0xd64

    .line 59
    .line 60
    if-eq v8, v9, :cond_3

    .line 61
    .line 62
    const/16 v9, 0xf2e

    .line 63
    .line 64
    if-eq v8, v9, :cond_2

    .line 65
    .line 66
    goto :goto_0

    .line 67
    :cond_2
    const-string v8, "zh"

    .line 68
    .line 69
    invoke-virtual {v7, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 70
    .line 71
    .line 72
    move-result v7

    .line 73
    if-eqz v7, :cond_5

    .line 74
    .line 75
    goto :goto_1

    .line 76
    :cond_3
    const-string v8, "ko"

    .line 77
    .line 78
    invoke-virtual {v7, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 79
    .line 80
    .line 81
    move-result v7

    .line 82
    if-nez v7, :cond_6

    .line 83
    .line 84
    goto :goto_0

    .line 85
    :cond_4
    const-string v8, "ja"

    .line 86
    .line 87
    invoke-virtual {v7, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 88
    .line 89
    .line 90
    move-result v7

    .line 91
    if-nez v7, :cond_6

    .line 92
    .line 93
    :cond_5
    :goto_0
    const/4 v7, 0x2

    .line 94
    goto :goto_2

    .line 95
    :cond_6
    :goto_1
    const/4 v7, 0x1

    .line 96
    :goto_2
    invoke-virtual {v12}, Lׅ/uo1;->X()Ljava/lang/String;

    .line 97
    .line 98
    .line 99
    move-result-object v8

    .line 100
    if-eqz v8, :cond_d

    .line 101
    .line 102
    invoke-virtual {v8}, Ljava/lang/String;->length()I

    .line 103
    .line 104
    .line 105
    move-result v10

    .line 106
    sub-int/2addr v10, v6

    .line 107
    const/4 v11, 0x0

    .line 108
    const/16 v16, 0x0

    .line 109
    .line 110
    :goto_3
    if-gt v11, v10, :cond_c

    .line 111
    .line 112
    if-nez v16, :cond_7

    .line 113
    .line 114
    move v2, v11

    .line 115
    goto :goto_4

    .line 116
    :cond_7
    move v2, v10

    .line 117
    :goto_4
    invoke-virtual {v8, v2}, Ljava/lang/String;->charAt(I)C

    .line 118
    .line 119
    .line 120
    move-result v2

    .line 121
    const/16 v18, 0x0

    .line 122
    .line 123
    const/16 v9, 0x20

    .line 124
    .line 125
    invoke-static {v2, v9}, Lkotlin/jvm/internal/Intrinsics;->compare(II)I

    .line 126
    .line 127
    .line 128
    move-result v2

    .line 129
    if-gtz v2, :cond_8

    .line 130
    .line 131
    const/4 v2, 0x1

    .line 132
    goto :goto_5

    .line 133
    :cond_8
    const/4 v2, 0x0

    .line 134
    :goto_5
    if-nez v16, :cond_a

    .line 135
    .line 136
    if-nez v2, :cond_9

    .line 137
    .line 138
    const/4 v2, -0x1

    .line 139
    const/16 v16, 0x1

    .line 140
    .line 141
    goto :goto_3

    .line 142
    :cond_9
    add-int/lit8 v11, v11, 0x1

    .line 143
    .line 144
    :goto_6
    const/4 v2, -0x1

    .line 145
    goto :goto_3

    .line 146
    :cond_a
    if-nez v2, :cond_b

    .line 147
    .line 148
    goto :goto_7

    .line 149
    :cond_b
    add-int/lit8 v10, v10, -0x1

    .line 150
    .line 151
    goto :goto_6

    .line 152
    :cond_c
    const/16 v18, 0x0

    .line 153
    .line 154
    :goto_7
    add-int/2addr v10, v6

    .line 155
    invoke-virtual {v8, v11, v10}, Ljava/lang/String;->subSequence(II)Ljava/lang/CharSequence;

    .line 156
    .line 157
    .line 158
    move-result-object v2

    .line 159
    invoke-virtual {v2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 160
    .line 161
    .line 162
    move-result-object v2

    .line 163
    goto :goto_8

    .line 164
    :cond_d
    const/16 v18, 0x0

    .line 165
    .line 166
    move-object v2, v4

    .line 167
    :goto_8
    sget-object v8, Lׅ/ge;->А:[Ljava/lang/String;

    .line 168
    .line 169
    if-eqz v2, :cond_f

    .line 170
    .line 171
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 172
    .line 173
    .line 174
    move-result v9

    .line 175
    if-ge v9, v7, :cond_e

    .line 176
    .line 177
    goto :goto_9

    .line 178
    :cond_e
    move-object v7, v2

    .line 179
    goto/16 :goto_e

    .line 180
    .line 181
    :cond_f
    :goto_9
    iget-object v7, v0, Lׅ/kj1;->A:Ljava/lang/String;

    .line 182
    .line 183
    if-eqz v7, :cond_15

    .line 184
    .line 185
    if-nez v3, :cond_15

    .line 186
    .line 187
    if-eqz v2, :cond_10

    .line 188
    .line 189
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 190
    .line 191
    .line 192
    move-result v2

    .line 193
    if-nez v2, :cond_15

    .line 194
    .line 195
    :cond_10
    iput-object v4, v12, Lׅ/em0;->О:[Lׅ/dm0;

    .line 196
    .line 197
    iput-boolean v6, v12, Lׅ/uo1;->c:Z

    .line 198
    .line 199
    const-string v2, "term"

    .line 200
    .line 201
    const-string v3, "\'-3\' AS _id "

    .line 202
    .line 203
    iget-object v4, v0, Lׅ/kj1;->X:Ljava/lang/String;

    .line 204
    .line 205
    if-eqz v4, :cond_12

    .line 206
    .line 207
    invoke-virtual {v4}, Ljava/lang/String;->length()I

    .line 208
    .line 209
    .line 210
    move-result v9

    .line 211
    if-nez v9, :cond_11

    .line 212
    .line 213
    goto :goto_b

    .line 214
    :cond_11
    const/4 v9, 0x3

    .line 215
    new-array v9, v9, [Ljava/lang/String;

    .line 216
    .line 217
    aput-object v3, v9, v18

    .line 218
    .line 219
    aput-object v2, v9, v6

    .line 220
    .line 221
    aput-object v4, v9, v5

    .line 222
    .line 223
    :goto_a
    move-object/from16 v21, v9

    .line 224
    .line 225
    goto :goto_c

    .line 226
    :cond_12
    :goto_b
    new-array v9, v5, [Ljava/lang/String;

    .line 227
    .line 228
    aput-object v3, v9, v18

    .line 229
    .line 230
    aput-object v2, v9, v6

    .line 231
    .line 232
    goto :goto_a

    .line 233
    :goto_c
    const-string v26, "updated_at DESC"

    .line 234
    .line 235
    const-string v27, "16"

    .line 236
    .line 237
    const/16 v22, 0x0

    .line 238
    .line 239
    const/16 v23, 0x0

    .line 240
    .line 241
    const/16 v24, 0x0

    .line 242
    .line 243
    const/16 v25, 0x0

    .line 244
    .line 245
    move-object/from16 v19, p2

    .line 246
    .line 247
    move-object/from16 v20, v7

    .line 248
    .line 249
    invoke-virtual/range {v19 .. v27}, Landroid/database/sqlite/SQLiteDatabase;->query(Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Landroid/database/Cursor;

    .line 250
    .line 251
    .line 252
    move-result-object v2

    .line 253
    if-eqz v2, :cond_14

    .line 254
    .line 255
    invoke-interface {v2}, Landroid/database/Cursor;->getCount()I

    .line 256
    .line 257
    .line 258
    move-result v3

    .line 259
    if-nez v3, :cond_13

    .line 260
    .line 261
    goto :goto_d

    .line 262
    :cond_13
    new-instance v3, Landroid/database/MatrixCursor;

    .line 263
    .line 264
    invoke-direct {v3, v8}, Landroid/database/MatrixCursor;-><init>([Ljava/lang/String;)V

    .line 265
    .line 266
    .line 267
    const-wide/16 v7, -0x3

    .line 268
    .line 269
    invoke-static {v7, v8}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 270
    .line 271
    .line 272
    move-result-object v4

    .line 273
    const v7, 0x7f080151

    .line 274
    .line 275
    .line 276
    invoke-virtual {v1, v7}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 277
    .line 278
    .line 279
    move-result-object v1

    .line 280
    new-array v7, v5, [Ljava/lang/Object;

    .line 281
    .line 282
    aput-object v4, v7, v18

    .line 283
    .line 284
    aput-object v1, v7, v6

    .line 285
    .line 286
    invoke-virtual {v3, v7}, Landroid/database/MatrixCursor;->addRow([Ljava/lang/Object;)V

    .line 287
    .line 288
    .line 289
    new-instance v1, Landroid/database/MergeCursor;

    .line 290
    .line 291
    new-array v4, v5, [Landroid/database/Cursor;

    .line 292
    .line 293
    aput-object v2, v4, v18

    .line 294
    .line 295
    aput-object v3, v4, v6

    .line 296
    .line 297
    invoke-direct {v1, v4}, Landroid/database/MergeCursor;-><init>([Landroid/database/Cursor;)V

    .line 298
    .line 299
    .line 300
    return-object v1

    .line 301
    :cond_14
    :goto_d
    return-object v2

    .line 302
    :cond_15
    if-nez p4, :cond_16

    .line 303
    .line 304
    iput-object v4, v12, Lׅ/em0;->О:[Lׅ/dm0;

    .line 305
    .line 306
    return-object v4

    .line 307
    :cond_16
    move-object v7, v4

    .line 308
    :goto_e
    const-wide/16 v9, 0x0

    .line 309
    .line 310
    if-eqz v7, :cond_1b

    .line 311
    .line 312
    invoke-virtual {v7}, Ljava/lang/String;->length()I

    .line 313
    .line 314
    .line 315
    move-result v2

    .line 316
    if-nez v2, :cond_17

    .line 317
    .line 318
    goto :goto_10

    .line 319
    :cond_17
    sget-object v2, Lׅ/ls;->В:Ljava/util/regex/Pattern;

    .line 320
    .line 321
    invoke-virtual {v7}, Ljava/lang/String;->toString()Ljava/lang/String;

    .line 322
    .line 323
    .line 324
    move-result-object v11

    .line 325
    invoke-virtual {v2, v11}, Ljava/util/regex/Pattern;->split(Ljava/lang/CharSequence;)[Ljava/lang/String;

    .line 326
    .line 327
    .line 328
    move-result-object v2

    .line 329
    const/4 v5, 0x0

    .line 330
    const/4 v11, 0x0

    .line 331
    :goto_f
    array-length v6, v2

    .line 332
    if-ge v11, v6, :cond_19

    .line 333
    .line 334
    aget-object v6, v2, v11

    .line 335
    .line 336
    if-eqz v6, :cond_18

    .line 337
    .line 338
    invoke-virtual {v6}, Ljava/lang/String;->length()I

    .line 339
    .line 340
    .line 341
    move-result v6

    .line 342
    if-eqz v6, :cond_18

    .line 343
    .line 344
    add-int/lit8 v5, v5, 0x1

    .line 345
    .line 346
    :cond_18
    add-int/lit8 v11, v11, 0x1

    .line 347
    .line 348
    goto :goto_f

    .line 349
    :cond_19
    const/16 v2, 0x40

    .line 350
    .line 351
    if-le v5, v2, :cond_1b

    .line 352
    .line 353
    iput-object v4, v12, Lׅ/em0;->О:[Lׅ/dm0;

    .line 354
    .line 355
    iput-object v4, v12, Lׅ/uo1;->C:[I

    .line 356
    .line 357
    const/4 v2, 0x0

    .line 358
    iput-boolean v2, v12, Lׅ/uo1;->c:Z

    .line 359
    .line 360
    iput-object v4, v12, Lׅ/uo1;->С:Ljava/lang/String;

    .line 361
    .line 362
    if-eqz v15, :cond_1a

    .line 363
    .line 364
    iput-wide v9, v12, Lׅ/em0;->H:J

    .line 365
    .line 366
    :cond_1a
    return-object v4

    .line 367
    :cond_1b
    :goto_10
    const/4 v2, 0x0

    .line 368
    iget-object v5, v12, Lׅ/uo1;->O:[Lׅ/lj1;

    .line 369
    .line 370
    array-length v5, v5

    .line 371
    iget-object v6, v12, Lׅ/uo1;->о:[[Ljava/lang/String;

    .line 372
    .line 373
    new-instance v11, Ljava/util/ArrayList;

    .line 374
    .line 375
    invoke-direct {v11}, Ljava/util/ArrayList;-><init>()V

    .line 376
    .line 377
    .line 378
    move/from16 v18, v15

    .line 379
    .line 380
    new-instance v15, Ljava/util/ArrayList;

    .line 381
    .line 382
    invoke-direct {v15, v5}, Ljava/util/ArrayList;-><init>(I)V

    .line 383
    .line 384
    .line 385
    if-eqz v3, :cond_1c

    .line 386
    .line 387
    iget-object v2, v0, Lׅ/kj1;->В:Lׅ/mg1;

    .line 388
    .line 389
    iget-object v2, v2, Lׅ/mg1;->B:Landroid/net/Uri;

    .line 390
    .line 391
    invoke-virtual {v2}, Landroid/net/Uri;->buildUpon()Landroid/net/Uri$Builder;

    .line 392
    .line 393
    .line 394
    move-result-object v2

    .line 395
    invoke-virtual {v2, v3}, Landroid/net/Uri$Builder;->encodedPath(Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 396
    .line 397
    .line 398
    move-result-object v2

    .line 399
    invoke-virtual {v2}, Landroid/net/Uri$Builder;->build()Landroid/net/Uri;

    .line 400
    .line 401
    .line 402
    move-result-object v2

    .line 403
    move-object/from16 v27, v2

    .line 404
    .line 405
    goto :goto_11

    .line 406
    :cond_1c
    move-object/from16 v27, v4

    .line 407
    .line 408
    :goto_11
    array-length v2, v14

    .line 409
    move-object/from16 p4, v4

    .line 410
    .line 411
    move-object/from16 v30, p4

    .line 412
    .line 413
    move-object v3, v11

    .line 414
    move-object/from16 v28, v14

    .line 415
    .line 416
    const/4 v11, 0x0

    .line 417
    const/4 v14, 0x0

    .line 418
    const/16 v29, 0x0

    .line 419
    .line 420
    :goto_12
    if-ge v11, v2, :cond_2d

    .line 421
    .line 422
    move/from16 v21, v2

    .line 423
    .line 424
    aget-object v2, v28, v11

    .line 425
    .line 426
    move-object/from16 v22, v6

    .line 427
    .line 428
    aget-object v6, v22, v11

    .line 429
    .line 430
    if-eqz v27, :cond_1d

    .line 431
    .line 432
    move-object/from16 v23, v27

    .line 433
    .line 434
    goto :goto_13

    .line 435
    :cond_1d
    invoke-interface {v2}, Lׅ/lf1;->A0()Landroid/net/Uri;

    .line 436
    .line 437
    .line 438
    move-result-object v23

    .line 439
    :goto_13
    if-eqz v27, :cond_1e

    .line 440
    .line 441
    const/16 v24, 0x1

    .line 442
    .line 443
    :goto_14
    move/from16 v25, v5

    .line 444
    .line 445
    goto :goto_15

    .line 446
    :cond_1e
    const/16 v24, 0x0

    .line 447
    .line 448
    goto :goto_14

    .line 449
    :goto_15
    new-instance v5, Lׅ/ft0;

    .line 450
    .line 451
    const/16 v4, 0x18

    .line 452
    .line 453
    invoke-direct {v5, v4}, Lׅ/ft0;-><init>(I)V

    .line 454
    .line 455
    .line 456
    move-wide/from16 v31, v9

    .line 457
    .line 458
    new-instance v10, Lׅ/ng1;

    .line 459
    .line 460
    invoke-direct {v10}, Lׅ/ng1;-><init>()V

    .line 461
    .line 462
    .line 463
    new-instance v9, Ljava/util/ArrayList;

    .line 464
    .line 465
    invoke-direct {v9}, Ljava/util/ArrayList;-><init>()V

    .line 466
    .line 467
    .line 468
    move-object v4, v8

    .line 469
    new-instance v8, Ljava/lang/StringBuilder;

    .line 470
    .line 471
    invoke-direct {v8}, Ljava/lang/StringBuilder;-><init>()V

    .line 472
    .line 473
    .line 474
    move-object v13, v3

    .line 475
    move-object/from16 v35, v4

    .line 476
    .line 477
    move-object/from16 v34, v15

    .line 478
    .line 479
    move/from16 v32, v21

    .line 480
    .line 481
    move-object/from16 v17, v22

    .line 482
    .line 483
    move-object/from16 v4, v23

    .line 484
    .line 485
    move/from16 v33, v25

    .line 486
    .line 487
    const/4 v15, 0x0

    .line 488
    const/16 v16, 0x0

    .line 489
    .line 490
    const/16 v31, 0x1

    .line 491
    .line 492
    move-object/from16 v3, p2

    .line 493
    .line 494
    invoke-interface/range {v2 .. v12}, Lׅ/lj1;->w0(Landroid/database/sqlite/SQLiteDatabase;Landroid/net/Uri;Lׅ/ft0;[Ljava/lang/String;Ljava/lang/String;Ljava/lang/StringBuilder;Ljava/util/ArrayList;Lׅ/ng1;ILׅ/uo1;)[Ljava/lang/String;

    .line 495
    .line 496
    .line 497
    move-result-object v21

    .line 498
    move-object/from16 v19, v5

    .line 499
    .line 500
    if-nez v21, :cond_1f

    .line 501
    .line 502
    move-object/from16 v4, v16

    .line 503
    .line 504
    goto :goto_17

    .line 505
    :cond_1f
    if-nez v24, :cond_20

    .line 506
    .line 507
    invoke-interface {v2, v11}, Lׅ/lj1;->R(I)Ljava/lang/String;

    .line 508
    .line 509
    .line 510
    move-result-object v3

    .line 511
    iput-object v3, v10, Lׅ/ng1;->B:Ljava/lang/String;

    .line 512
    .line 513
    :cond_20
    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 514
    .line 515
    .line 516
    move-result-object v22

    .line 517
    invoke-virtual {v9}, Ljava/util/ArrayList;->size()I

    .line 518
    .line 519
    .line 520
    move-result v3

    .line 521
    if-lez v3, :cond_21

    .line 522
    .line 523
    new-array v3, v15, [Ljava/lang/String;

    .line 524
    .line 525
    invoke-virtual {v9, v3}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 526
    .line 527
    .line 528
    move-result-object v3

    .line 529
    move-object v4, v3

    .line 530
    check-cast v4, [Ljava/lang/String;

    .line 531
    .line 532
    move-object/from16 v23, v4

    .line 533
    .line 534
    goto :goto_16

    .line 535
    :cond_21
    move-object/from16 v23, v16

    .line 536
    .line 537
    :goto_16
    iget-object v3, v10, Lׅ/ng1;->B:Ljava/lang/String;

    .line 538
    .line 539
    iget-object v4, v10, Lׅ/ng1;->А:Ljava/lang/String;

    .line 540
    .line 541
    iget-object v5, v10, Lׅ/ng1;->В:Ljava/lang/String;

    .line 542
    .line 543
    move-object/from16 v20, p2

    .line 544
    .line 545
    move-object/from16 v25, v3

    .line 546
    .line 547
    move-object/from16 v26, v4

    .line 548
    .line 549
    move-object/from16 v24, v5

    .line 550
    .line 551
    invoke-static/range {v19 .. v26}, Lׅ/ft0;->s(Lׅ/ft0;Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Landroid/database/Cursor;

    .line 552
    .line 553
    .line 554
    move-result-object v4

    .line 555
    :goto_17
    if-eqz v4, :cond_2c

    .line 556
    .line 557
    invoke-interface {v4}, Landroid/database/Cursor;->getCount()I

    .line 558
    .line 559
    .line 560
    move-result v3

    .line 561
    if-lez v3, :cond_2b

    .line 562
    .line 563
    iget-boolean v5, v0, Lׅ/kj1;->B:Z

    .line 564
    .line 565
    if-eqz v5, :cond_22

    .line 566
    .line 567
    if-eqz v27, :cond_23

    .line 568
    .line 569
    iget-boolean v5, v0, Lׅ/kj1;->А:Z

    .line 570
    .line 571
    if-eqz v5, :cond_22

    .line 572
    .line 573
    if-gtz v11, :cond_23

    .line 574
    .line 575
    :cond_22
    move-object/from16 v5, v34

    .line 576
    .line 577
    move-object/from16 v9, v35

    .line 578
    .line 579
    const/4 v10, 0x2

    .line 580
    const/16 v26, 0x0

    .line 581
    .line 582
    goto :goto_18

    .line 583
    :cond_23
    new-instance v5, Lׅ/dm0;

    .line 584
    .line 585
    add-int/lit8 v6, v29, 0x1

    .line 586
    .line 587
    invoke-direct {v5, v14, v6}, Lׅ/dm0;-><init>(II)V

    .line 588
    .line 589
    .line 590
    invoke-virtual {v13, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 591
    .line 592
    .line 593
    invoke-interface {v2, v1, v11}, Lׅ/lj1;->B(Landroid/content/Context;I)Ljava/lang/String;

    .line 594
    .line 595
    .line 596
    move-result-object v5

    .line 597
    new-instance v8, Landroid/database/MatrixCursor;

    .line 598
    .line 599
    move-object/from16 v9, v35

    .line 600
    .line 601
    invoke-direct {v8, v9}, Landroid/database/MatrixCursor;-><init>([Ljava/lang/String;)V

    .line 602
    .line 603
    .line 604
    const/4 v10, 0x2

    .line 605
    const/16 v26, 0x0

    .line 606
    .line 607
    new-array v15, v10, [Ljava/lang/Object;

    .line 608
    .line 609
    const-string v19, "-2"

    .line 610
    .line 611
    aput-object v19, v15, v26

    .line 612
    .line 613
    aput-object v5, v15, v31

    .line 614
    .line 615
    invoke-virtual {v8, v15}, Landroid/database/MatrixCursor;->addRow([Ljava/lang/Object;)V

    .line 616
    .line 617
    .line 618
    move-object/from16 v5, v34

    .line 619
    .line 620
    invoke-virtual {v5, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 621
    .line 622
    .line 623
    move/from16 v29, v6

    .line 624
    .line 625
    const/4 v6, 0x1

    .line 626
    goto :goto_19

    .line 627
    :goto_18
    const/4 v6, 0x0

    .line 628
    :goto_19
    invoke-virtual {v5, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 629
    .line 630
    .line 631
    add-int v8, v14, v6

    .line 632
    .line 633
    if-eqz v18, :cond_25

    .line 634
    .line 635
    iget v15, v12, Lׅ/em0;->Р:I

    .line 636
    .line 637
    const/4 v10, -0x1

    .line 638
    if-ne v15, v10, :cond_25

    .line 639
    .line 640
    move v15, v11

    .line 641
    iget-wide v10, v12, Lׅ/em0;->H:J

    .line 642
    .line 643
    const-wide/16 v0, 0x0

    .line 644
    .line 645
    cmp-long v19, v10, v0

    .line 646
    .line 647
    if-eqz v19, :cond_24

    .line 648
    .line 649
    iget-object v10, v12, Lׅ/uo1;->o:[I

    .line 650
    .line 651
    if-eqz v10, :cond_24

    .line 652
    .line 653
    move v11, v15

    .line 654
    invoke-static {v10, v11}, Lkotlin/collections/ArraysKt;->A([II)Z

    .line 655
    .line 656
    .line 657
    move-result v10

    .line 658
    if-nez v10, :cond_25

    .line 659
    .line 660
    iget-wide v0, v12, Lׅ/em0;->H:J

    .line 661
    .line 662
    const/16 v24, -0x1

    .line 663
    .line 664
    const/16 v25, 0x0

    .line 665
    .line 666
    const/16 v22, -0x1

    .line 667
    .line 668
    const/16 v23, -0x1

    .line 669
    .line 670
    move-wide/from16 v20, v0

    .line 671
    .line 672
    move-object/from16 v19, v4

    .line 673
    .line 674
    invoke-static/range {v19 .. v25}, Lׅ/l2;->g(Landroid/database/Cursor;JIIIZ)I

    .line 675
    .line 676
    .line 677
    move-result v0

    .line 678
    const/4 v10, -0x1

    .line 679
    if-eq v0, v10, :cond_25

    .line 680
    .line 681
    add-int/2addr v0, v8

    .line 682
    iput v0, v12, Lׅ/em0;->Р:I

    .line 683
    .line 684
    goto :goto_1a

    .line 685
    :cond_24
    move v11, v15

    .line 686
    :cond_25
    :goto_1a
    if-eqz p5, :cond_26

    .line 687
    .line 688
    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 689
    .line 690
    .line 691
    move-result-object v0

    .line 692
    move-object/from16 v1, p5

    .line 693
    .line 694
    invoke-virtual {v1, v2, v4, v0}, Lׅ/ij1;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 695
    .line 696
    .line 697
    goto :goto_1b

    .line 698
    :cond_26
    move-object/from16 v1, p5

    .line 699
    .line 700
    :goto_1b
    add-int/2addr v6, v3

    .line 701
    add-int/2addr v6, v14

    .line 702
    invoke-interface {v2}, Lׅ/lj1;->G()I

    .line 703
    .line 704
    .line 705
    move-result v0

    .line 706
    if-eqz v0, :cond_2a

    .line 707
    .line 708
    if-nez v30, :cond_27

    .line 709
    .line 710
    new-instance v30, Landroid/util/TypedValue;

    .line 711
    .line 712
    invoke-direct/range {v30 .. v30}, Landroid/util/TypedValue;-><init>()V

    .line 713
    .line 714
    .line 715
    :cond_27
    move-object/from16 v2, v30

    .line 716
    .line 717
    invoke-virtual/range {p1 .. p1}, Landroid/content/Context;->getTheme()Landroid/content/res/Resources$Theme;

    .line 718
    .line 719
    .line 720
    move-result-object v3

    .line 721
    const/4 v8, 0x1

    .line 722
    invoke-virtual {v3, v0, v2, v8}, Landroid/content/res/Resources$Theme;->resolveAttribute(ILandroid/util/TypedValue;Z)Z

    .line 723
    .line 724
    .line 725
    move-result v0

    .line 726
    if-eqz v0, :cond_29

    .line 727
    .line 728
    iget v0, v2, Landroid/util/TypedValue;->resourceId:I

    .line 729
    .line 730
    if-eqz v0, :cond_29

    .line 731
    .line 732
    move/from16 v3, v33

    .line 733
    .line 734
    if-nez p4, :cond_28

    .line 735
    .line 736
    new-array v14, v3, [I

    .line 737
    .line 738
    goto :goto_1c

    .line 739
    :cond_28
    move-object/from16 v14, p4

    .line 740
    .line 741
    :goto_1c
    aput v0, v14, v11

    .line 742
    .line 743
    :goto_1d
    move-object/from16 v30, v2

    .line 744
    .line 745
    goto :goto_20

    .line 746
    :cond_29
    move/from16 v3, v33

    .line 747
    .line 748
    move-object/from16 v14, p4

    .line 749
    .line 750
    goto :goto_1d

    .line 751
    :cond_2a
    move/from16 v3, v33

    .line 752
    .line 753
    const/4 v8, 0x1

    .line 754
    goto :goto_1f

    .line 755
    :cond_2b
    move-object/from16 v1, p5

    .line 756
    .line 757
    move/from16 v3, v33

    .line 758
    .line 759
    move-object/from16 v5, v34

    .line 760
    .line 761
    move-object/from16 v9, v35

    .line 762
    .line 763
    const/4 v8, 0x1

    .line 764
    const/16 v26, 0x0

    .line 765
    .line 766
    invoke-interface {v4}, Landroid/database/Cursor;->close()V

    .line 767
    .line 768
    .line 769
    goto :goto_1e

    .line 770
    :cond_2c
    move-object/from16 v1, p5

    .line 771
    .line 772
    move/from16 v3, v33

    .line 773
    .line 774
    move-object/from16 v5, v34

    .line 775
    .line 776
    move-object/from16 v9, v35

    .line 777
    .line 778
    const/4 v8, 0x1

    .line 779
    const/16 v26, 0x0

    .line 780
    .line 781
    :goto_1e
    move v6, v14

    .line 782
    :goto_1f
    move-object/from16 v14, p4

    .line 783
    .line 784
    :goto_20
    add-int/lit8 v11, v11, 0x1

    .line 785
    .line 786
    move-object/from16 v0, p0

    .line 787
    .line 788
    move-object/from16 v1, p1

    .line 789
    .line 790
    move-object v15, v5

    .line 791
    move-object v8, v9

    .line 792
    move-object/from16 p4, v14

    .line 793
    .line 794
    move-object/from16 v4, v16

    .line 795
    .line 796
    move/from16 v2, v32

    .line 797
    .line 798
    const-wide/16 v9, 0x0

    .line 799
    .line 800
    move v5, v3

    .line 801
    move v14, v6

    .line 802
    move-object v3, v13

    .line 803
    move-object/from16 v6, v17

    .line 804
    .line 805
    goto/16 :goto_12

    .line 806
    .line 807
    :cond_2d
    move-object v13, v3

    .line 808
    move-object/from16 v16, v4

    .line 809
    .line 810
    move-object v5, v15

    .line 811
    const/16 v26, 0x0

    .line 812
    .line 813
    invoke-virtual {v5}, Ljava/util/ArrayList;->size()I

    .line 814
    .line 815
    .line 816
    move-result v0

    .line 817
    if-lez v0, :cond_2e

    .line 818
    .line 819
    new-instance v4, Landroid/database/MergeCursor;

    .line 820
    .line 821
    const/4 v15, 0x0

    .line 822
    new-array v0, v15, [Landroid/database/Cursor;

    .line 823
    .line 824
    invoke-virtual {v5, v0}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 825
    .line 826
    .line 827
    move-result-object v0

    .line 828
    check-cast v0, [Landroid/database/Cursor;

    .line 829
    .line 830
    invoke-direct {v4, v0}, Landroid/database/MergeCursor;-><init>([Landroid/database/Cursor;)V

    .line 831
    .line 832
    .line 833
    goto :goto_21

    .line 834
    :cond_2e
    const/4 v15, 0x0

    .line 835
    move-object/from16 v4, v16

    .line 836
    .line 837
    :goto_21
    invoke-virtual {v13}, Ljava/util/ArrayList;->size()I

    .line 838
    .line 839
    .line 840
    move-result v0

    .line 841
    if-lez v0, :cond_2f

    .line 842
    .line 843
    new-array v0, v15, [Lׅ/dm0;

    .line 844
    .line 845
    invoke-virtual {v13, v0}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 846
    .line 847
    .line 848
    move-result-object v0

    .line 849
    check-cast v0, [Lׅ/dm0;

    .line 850
    .line 851
    iput-object v0, v12, Lׅ/em0;->О:[Lׅ/dm0;

    .line 852
    .line 853
    :cond_2f
    move-object/from16 v14, p4

    .line 854
    .line 855
    iput-object v14, v12, Lׅ/uo1;->C:[I

    .line 856
    .line 857
    if-eqz v18, :cond_30

    .line 858
    .line 859
    iget v0, v12, Lׅ/em0;->Р:I

    .line 860
    .line 861
    const/4 v10, -0x1

    .line 862
    if-ne v0, v10, :cond_30

    .line 863
    .line 864
    const-wide/16 v0, 0x0

    .line 865
    .line 866
    iput-wide v0, v12, Lׅ/em0;->H:J

    .line 867
    .line 868
    :cond_30
    iput-object v7, v12, Lׅ/uo1;->С:Ljava/lang/String;

    .line 869
    .line 870
    return-object v4
.end method

.method public final А(Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;Ljava/lang/String;)V
    .locals 12

    .line 1
    const-string v0, "DELETE FROM "

    .line 2
    .line 3
    const-string v1, "SELECT COUNT(_id) FROM "

    .line 4
    .line 5
    invoke-virtual {p2}, Ljava/lang/String;->length()I

    .line 6
    .line 7
    .line 8
    move-result v2

    .line 9
    if-nez v2, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    iget-object v2, p0, Lׅ/kj1;->A:Ljava/lang/String;

    .line 13
    .line 14
    if-nez v2, :cond_1

    .line 15
    .line 16
    :goto_0
    return-void

    .line 17
    :cond_1
    iget-object v3, p0, Lׅ/kj1;->X:Ljava/lang/String;

    .line 18
    .line 19
    const/4 v4, 0x0

    .line 20
    const/4 v5, 0x1

    .line 21
    if-eqz p3, :cond_4

    .line 22
    .line 23
    invoke-virtual {p3}, Ljava/lang/String;->length()I

    .line 24
    .line 25
    .line 26
    move-result v6

    .line 27
    if-nez v6, :cond_2

    .line 28
    .line 29
    goto :goto_1

    .line 30
    :cond_2
    if-eqz v3, :cond_4

    .line 31
    .line 32
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    .line 33
    .line 34
    .line 35
    move-result v6

    .line 36
    if-nez v6, :cond_3

    .line 37
    .line 38
    goto :goto_1

    .line 39
    :cond_3
    const/4 v6, 0x1

    .line 40
    goto :goto_2

    .line 41
    :cond_4
    :goto_1
    const/4 v6, 0x0

    .line 42
    :goto_2
    if-eqz v6, :cond_5

    .line 43
    .line 44
    const-string v7, ", "

    .line 45
    .line 46
    const-string v8, "=?"

    .line 47
    .line 48
    invoke-static {v7, v3, v8}, Lׅ/fw1;->С(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object v3

    .line 52
    goto :goto_3

    .line 53
    :cond_5
    const-string v3, ""

    .line 54
    .line 55
    :goto_3
    iget-boolean v7, p0, Lׅ/kj1;->Х:Z

    .line 56
    .line 57
    if-eqz v7, :cond_6

    .line 58
    .line 59
    const-string v8, "WHERE ? LIKE term||\'%\' ESCAPE \'\\\' COLLATE NOCASE AND NOT(term LIKE ?||\'%\' ESCAPE \'\\\' COLLATE NOCASE)"

    .line 60
    .line 61
    goto :goto_4

    .line 62
    :cond_6
    const-string v8, "WHERE term=? COLLATE NOCASE"

    .line 63
    .line 64
    :goto_4
    new-instance v9, Ljava/lang/StringBuilder;

    .line 65
    .line 66
    const-string v10, "UPDATE "

    .line 67
    .line 68
    invoke-direct {v9, v10}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 69
    .line 70
    .line 71
    invoke-virtual {v9, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 72
    .line 73
    .line 74
    const-string v10, " SET term=?, updated_at=strftime(\'%s\',\'now\') "

    .line 75
    .line 76
    invoke-virtual {v9, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 77
    .line 78
    .line 79
    invoke-virtual {v9, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 80
    .line 81
    .line 82
    invoke-virtual {v9, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 83
    .line 84
    .line 85
    invoke-virtual {v9}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 86
    .line 87
    .line 88
    move-result-object v3

    .line 89
    invoke-static {p2}, Lׅ/l2;->Х(Ljava/lang/String;)Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    move-result-object v8

    .line 93
    :try_start_0
    invoke-virtual {p1, v3}, Landroid/database/sqlite/SQLiteDatabase;->compileStatement(Ljava/lang/String;)Landroid/database/sqlite/SQLiteStatement;

    .line 94
    .line 95
    .line 96
    move-result-object v3
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_8

    .line 97
    :try_start_1
    invoke-virtual {v3, v5, p2}, Landroid/database/sqlite/SQLiteProgram;->bindString(ILjava/lang/String;)V

    .line 98
    .line 99
    .line 100
    const/4 v9, 0x2

    .line 101
    if-eqz v6, :cond_7

    .line 102
    .line 103
    invoke-virtual {v3, v9, p3}, Landroid/database/sqlite/SQLiteProgram;->bindString(ILjava/lang/String;)V

    .line 104
    .line 105
    .line 106
    const/4 v10, 0x3

    .line 107
    goto :goto_5

    .line 108
    :catchall_0
    move-exception p2

    .line 109
    goto/16 :goto_c

    .line 110
    .line 111
    :cond_7
    const/4 v10, 0x2

    .line 112
    :goto_5
    add-int/lit8 v11, v10, 0x1

    .line 113
    .line 114
    invoke-virtual {v3, v10, v8}, Landroid/database/sqlite/SQLiteProgram;->bindString(ILjava/lang/String;)V

    .line 115
    .line 116
    .line 117
    if-eqz v7, :cond_8

    .line 118
    .line 119
    invoke-virtual {v3, v11, v8}, Landroid/database/sqlite/SQLiteProgram;->bindString(ILjava/lang/String;)V

    .line 120
    .line 121
    .line 122
    :cond_8
    invoke-virtual {p1}, Landroid/database/sqlite/SQLiteDatabase;->beginTransactionNonExclusive()V

    .line 123
    .line 124
    .line 125
    invoke-virtual {v3}, Landroid/database/sqlite/SQLiteStatement;->executeUpdateDelete()I

    .line 126
    .line 127
    .line 128
    move-result v10

    .line 129
    if-nez v10, :cond_d

    .line 130
    .line 131
    if-eqz v7, :cond_9

    .line 132
    .line 133
    new-instance v4, Ljava/lang/StringBuilder;

    .line 134
    .line 135
    invoke-direct {v4, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 136
    .line 137
    .line 138
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 139
    .line 140
    .line 141
    const-string v1, " WHERE term LIKE ?||\'%\' COLLATE NOCASE"

    .line 142
    .line 143
    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 144
    .line 145
    .line 146
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 147
    .line 148
    .line 149
    move-result-object v1

    .line 150
    invoke-virtual {p1, v1}, Landroid/database/sqlite/SQLiteDatabase;->compileStatement(Ljava/lang/String;)Landroid/database/sqlite/SQLiteStatement;

    .line 151
    .line 152
    .line 153
    move-result-object v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 154
    :try_start_2
    invoke-virtual {v1, v5, v8}, Landroid/database/sqlite/SQLiteProgram;->bindString(ILjava/lang/String;)V

    .line 155
    .line 156
    .line 157
    invoke-virtual {v1}, Landroid/database/sqlite/SQLiteStatement;->simpleQueryForLong()J

    .line 158
    .line 159
    .line 160
    move-result-wide v10
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 161
    long-to-int v4, v10

    .line 162
    :try_start_3
    invoke-interface {v1}, Ljava/io/Closeable;->close()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 163
    .line 164
    .line 165
    goto :goto_6

    .line 166
    :catchall_1
    move-exception p2

    .line 167
    :try_start_4
    throw p2
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 168
    :catchall_2
    move-exception p3

    .line 169
    :try_start_5
    invoke-static {v1, p2}, Lkotlin/io/CloseableKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 170
    .line 171
    .line 172
    throw p3
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 173
    :cond_9
    :goto_6
    if-nez v4, :cond_d

    .line 174
    .line 175
    const-string v1, "REPLACE INTO "

    .line 176
    .line 177
    if-eqz v6, :cond_a

    .line 178
    .line 179
    :try_start_6
    new-instance v4, Ljava/lang/StringBuilder;

    .line 180
    .line 181
    invoke-direct {v4, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 182
    .line 183
    .line 184
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 185
    .line 186
    .line 187
    const-string v1, " (term, updated_at, uri) VALUES (?, strftime(\'%s\',\'now\'), ?)"

    .line 188
    .line 189
    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 190
    .line 191
    .line 192
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 193
    .line 194
    .line 195
    move-result-object v1

    .line 196
    goto :goto_7

    .line 197
    :cond_a
    new-instance v4, Ljava/lang/StringBuilder;

    .line 198
    .line 199
    invoke-direct {v4, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 200
    .line 201
    .line 202
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 203
    .line 204
    .line 205
    const-string v1, " (term, updated_at) VALUES (?, strftime(\'%s\',\'now\'))"

    .line 206
    .line 207
    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 208
    .line 209
    .line 210
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 211
    .line 212
    .line 213
    move-result-object v1

    .line 214
    :goto_7
    invoke-virtual {p1, v1}, Landroid/database/sqlite/SQLiteDatabase;->compileStatement(Ljava/lang/String;)Landroid/database/sqlite/SQLiteStatement;

    .line 215
    .line 216
    .line 217
    move-result-object v1
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    .line 218
    :try_start_7
    invoke-virtual {v1, v5, p2}, Landroid/database/sqlite/SQLiteProgram;->bindString(ILjava/lang/String;)V

    .line 219
    .line 220
    .line 221
    if-eqz v6, :cond_b

    .line 222
    .line 223
    invoke-virtual {v1, v9, p3}, Landroid/database/sqlite/SQLiteProgram;->bindString(ILjava/lang/String;)V

    .line 224
    .line 225
    .line 226
    goto :goto_8

    .line 227
    :catchall_3
    move-exception p2

    .line 228
    goto :goto_a

    .line 229
    :cond_b
    :goto_8
    invoke-virtual {v1}, Landroid/database/sqlite/SQLiteStatement;->executeInsert()J

    .line 230
    .line 231
    .line 232
    move-result-wide p2

    .line 233
    const-wide/16 v4, 0x0

    .line 234
    .line 235
    cmp-long v6, p2, v4

    .line 236
    .line 237
    if-lez v6, :cond_c

    .line 238
    .line 239
    if-eqz v7, :cond_c

    .line 240
    .line 241
    new-instance p2, Ljava/lang/StringBuilder;

    .line 242
    .line 243
    invoke-direct {p2, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 244
    .line 245
    .line 246
    invoke-virtual {p2, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 247
    .line 248
    .line 249
    const-string p3, " WHERE _id NOT IN (SELECT _id FROM "

    .line 250
    .line 251
    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 252
    .line 253
    .line 254
    invoke-virtual {p2, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 255
    .line 256
    .line 257
    const-string p3, " ORDER BY updated_at DESC LIMIT 16)"

    .line 258
    .line 259
    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 260
    .line 261
    .line 262
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 263
    .line 264
    .line 265
    move-result-object p2

    .line 266
    invoke-virtual {p1, p2}, Landroid/database/sqlite/SQLiteDatabase;->compileStatement(Ljava/lang/String;)Landroid/database/sqlite/SQLiteStatement;

    .line 267
    .line 268
    .line 269
    move-result-object p2
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_3

    .line 270
    :try_start_8
    invoke-virtual {p2}, Landroid/database/sqlite/SQLiteStatement;->executeUpdateDelete()I
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_4

    .line 271
    .line 272
    .line 273
    :try_start_9
    invoke-interface {p2}, Ljava/io/Closeable;->close()V
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_3

    .line 274
    .line 275
    .line 276
    goto :goto_9

    .line 277
    :catchall_4
    move-exception p3

    .line 278
    :try_start_a
    throw p3
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_5

    .line 279
    :catchall_5
    move-exception v0

    .line 280
    :try_start_b
    invoke-static {p2, p3}, Lkotlin/io/CloseableKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 281
    .line 282
    .line 283
    throw v0
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_3

    .line 284
    :cond_c
    :goto_9
    :try_start_c
    invoke-interface {v1}, Ljava/io/Closeable;->close()V
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_0

    .line 285
    .line 286
    .line 287
    goto :goto_b

    .line 288
    :goto_a
    :try_start_d
    throw p2
    :try_end_d
    .catchall {:try_start_d .. :try_end_d} :catchall_6

    .line 289
    :catchall_6
    move-exception p3

    .line 290
    :try_start_e
    invoke-static {v1, p2}, Lkotlin/io/CloseableKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 291
    .line 292
    .line 293
    throw p3

    .line 294
    :cond_d
    :goto_b
    invoke-virtual {p1}, Landroid/database/sqlite/SQLiteDatabase;->setTransactionSuccessful()V
    :try_end_e
    .catchall {:try_start_e .. :try_end_e} :catchall_0

    .line 295
    .line 296
    .line 297
    :try_start_f
    invoke-interface {v3}, Ljava/io/Closeable;->close()V
    :try_end_f
    .catchall {:try_start_f .. :try_end_f} :catchall_8

    .line 298
    .line 299
    .line 300
    invoke-virtual {p1}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V

    .line 301
    .line 302
    .line 303
    return-void

    .line 304
    :goto_c
    :try_start_10
    throw p2
    :try_end_10
    .catchall {:try_start_10 .. :try_end_10} :catchall_7

    .line 305
    :catchall_7
    move-exception p3

    .line 306
    :try_start_11
    invoke-static {v3, p2}, Lkotlin/io/CloseableKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 307
    .line 308
    .line 309
    throw p3
    :try_end_11
    .catchall {:try_start_11 .. :try_end_11} :catchall_8

    .line 310
    :catchall_8
    invoke-virtual {p1}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V

    .line 311
    .line 312
    .line 313
    return-void
.end method

.method public final В(Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;Z)Z
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    iget-object v1, p0, Lׅ/kj1;->A:Ljava/lang/String;

    .line 3
    .line 4
    if-nez v1, :cond_0

    .line 5
    .line 6
    return v0

    .line 7
    :cond_0
    if-nez p2, :cond_1

    .line 8
    .line 9
    const-string p2, ""

    .line 10
    .line 11
    :cond_1
    const/4 v2, 0x1

    .line 12
    const-string v3, "DELETE FROM "

    .line 13
    .line 14
    if-eqz p3, :cond_2

    .line 15
    .line 16
    :try_start_0
    invoke-virtual {v3, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object p2

    .line 20
    invoke-virtual {p1, p2}, Landroid/database/sqlite/SQLiteDatabase;->compileStatement(Ljava/lang/String;)Landroid/database/sqlite/SQLiteStatement;

    .line 21
    .line 22
    .line 23
    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_3

    .line 24
    :try_start_1
    invoke-virtual {p1}, Landroid/database/sqlite/SQLiteStatement;->executeUpdateDelete()I

    .line 25
    .line 26
    .line 27
    move-result p2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 28
    :try_start_2
    invoke-interface {p1}, Ljava/io/Closeable;->close()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 29
    .line 30
    .line 31
    goto :goto_0

    .line 32
    :catchall_0
    nop

    .line 33
    goto :goto_0

    .line 34
    :catchall_1
    move-exception p2

    .line 35
    :try_start_3
    throw p2
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 36
    :catchall_2
    move-exception p3

    .line 37
    :try_start_4
    invoke-static {p1, p2}, Lkotlin/io/CloseableKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 38
    .line 39
    .line 40
    throw p3

    .line 41
    :catchall_3
    nop

    .line 42
    const/4 p2, 0x0

    .line 43
    goto :goto_0

    .line 44
    :cond_2
    new-instance p3, Ljava/lang/StringBuilder;

    .line 45
    .line 46
    invoke-direct {p3, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    invoke-virtual {p3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 50
    .line 51
    .line 52
    const-string v1, " WHERE term=?"

    .line 53
    .line 54
    invoke-virtual {p3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 55
    .line 56
    .line 57
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object p3

    .line 61
    invoke-virtual {p1, p3}, Landroid/database/sqlite/SQLiteDatabase;->compileStatement(Ljava/lang/String;)Landroid/database/sqlite/SQLiteStatement;

    .line 62
    .line 63
    .line 64
    move-result-object p1
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_3

    .line 65
    :try_start_5
    invoke-virtual {p1, v2, p2}, Landroid/database/sqlite/SQLiteProgram;->bindString(ILjava/lang/String;)V

    .line 66
    .line 67
    .line 68
    invoke-virtual {p1}, Landroid/database/sqlite/SQLiteStatement;->executeUpdateDelete()I

    .line 69
    .line 70
    .line 71
    move-result p2
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_4

    .line 72
    :try_start_6
    invoke-interface {p1}, Ljava/io/Closeable;->close()V
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    .line 73
    .line 74
    .line 75
    goto :goto_0

    .line 76
    :catchall_4
    move-exception p2

    .line 77
    :try_start_7
    throw p2
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_5

    .line 78
    :catchall_5
    move-exception p3

    .line 79
    :try_start_8
    invoke-static {p1, p2}, Lkotlin/io/CloseableKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 80
    .line 81
    .line 82
    throw p3
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_3

    .line 83
    :goto_0
    if-lez p2, :cond_3

    .line 84
    .line 85
    const/4 v0, 0x1

    .line 86
    :cond_3
    return v0
.end method
