.class public final Lhh/a;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static a(Ljava/lang/String;Leh/a;IILjava/util/EnumMap;)Lfh/b;
    .locals 42
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LE8/i;
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move-object/from16 v4, p4

    .line 6
    .line 7
    const/16 v6, 0x8

    .line 8
    .line 9
    const/4 v7, 0x3

    .line 10
    const/4 v9, 0x4

    .line 11
    invoke-virtual {v0}, Ljava/lang/String;->isEmpty()Z

    .line 12
    .line 13
    .line 14
    move-result v11

    .line 15
    if-nez v11, :cond_86

    .line 16
    .line 17
    sget-object v11, Leh/a;->QR_CODE:Leh/a;

    .line 18
    .line 19
    if-ne v1, v11, :cond_85

    .line 20
    .line 21
    if-ltz p2, :cond_84

    .line 22
    .line 23
    if-ltz p3, :cond_84

    .line 24
    .line 25
    sget-object v1, Lih/a;->L:Lih/a;

    .line 26
    .line 27
    sget-object v11, Leh/b;->ERROR_CORRECTION:Leh/b;

    .line 28
    .line 29
    invoke-virtual {v4, v11}, Ljava/util/EnumMap;->containsKey(Ljava/lang/Object;)Z

    .line 30
    .line 31
    .line 32
    move-result v12

    .line 33
    if-eqz v12, :cond_0

    .line 34
    .line 35
    invoke-virtual {v4, v11}, Ljava/util/EnumMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    invoke-static {v1}, Lih/a;->valueOf(Ljava/lang/String;)Lih/a;

    .line 44
    .line 45
    .line 46
    move-result-object v1

    .line 47
    :cond_0
    sget-object v11, Leh/b;->MARGIN:Leh/b;

    .line 48
    .line 49
    invoke-virtual {v4, v11}, Ljava/util/EnumMap;->containsKey(Ljava/lang/Object;)Z

    .line 50
    .line 51
    .line 52
    move-result v12

    .line 53
    if-eqz v12, :cond_1

    .line 54
    .line 55
    invoke-virtual {v4, v11}, Ljava/util/EnumMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    move-result-object v11

    .line 59
    invoke-virtual {v11}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object v11

    .line 63
    invoke-static {v11}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 64
    .line 65
    .line 66
    move-result v11

    .line 67
    goto :goto_0

    .line 68
    :cond_1
    move v11, v9

    .line 69
    :goto_0
    sget-object v12, Ljh/c;->a:[I

    .line 70
    .line 71
    sget-object v12, Leh/b;->GS1_FORMAT:Leh/b;

    .line 72
    .line 73
    invoke-virtual {v4, v12}, Ljava/util/EnumMap;->containsKey(Ljava/lang/Object;)Z

    .line 74
    .line 75
    .line 76
    move-result v13

    .line 77
    const/4 v14, 0x0

    .line 78
    if-eqz v13, :cond_2

    .line 79
    .line 80
    invoke-virtual {v4, v12}, Ljava/util/EnumMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 81
    .line 82
    .line 83
    move-result-object v12

    .line 84
    invoke-virtual {v12}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    move-result-object v12

    .line 88
    invoke-static {v12}, Ljava/lang/Boolean;->parseBoolean(Ljava/lang/String;)Z

    .line 89
    .line 90
    .line 91
    move-result v12

    .line 92
    if-eqz v12, :cond_2

    .line 93
    .line 94
    const/4 v12, 0x1

    .line 95
    goto :goto_1

    .line 96
    :cond_2
    move v12, v14

    .line 97
    :goto_1
    sget-object v13, Leh/b;->QR_COMPACT:Leh/b;

    .line 98
    .line 99
    invoke-virtual {v4, v13}, Ljava/util/EnumMap;->containsKey(Ljava/lang/Object;)Z

    .line 100
    .line 101
    .line 102
    move-result v15

    .line 103
    if-eqz v15, :cond_3

    .line 104
    .line 105
    invoke-virtual {v4, v13}, Ljava/util/EnumMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 106
    .line 107
    .line 108
    move-result-object v13

    .line 109
    invoke-virtual {v13}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 110
    .line 111
    .line 112
    move-result-object v13

    .line 113
    invoke-static {v13}, Ljava/lang/Boolean;->parseBoolean(Ljava/lang/String;)Z

    .line 114
    .line 115
    .line 116
    move-result v13

    .line 117
    if-eqz v13, :cond_3

    .line 118
    .line 119
    const/4 v13, 0x1

    .line 120
    goto :goto_2

    .line 121
    :cond_3
    move v13, v14

    .line 122
    :goto_2
    sget-object v15, Leh/b;->CHARACTER_SET:Leh/b;

    .line 123
    .line 124
    invoke-virtual {v4, v15}, Ljava/util/EnumMap;->containsKey(Ljava/lang/Object;)Z

    .line 125
    .line 126
    .line 127
    move-result v16

    .line 128
    const/16 v17, 0x2

    .line 129
    .line 130
    sget-object v8, Ljh/c;->b:Ljava/nio/charset/Charset;

    .line 131
    .line 132
    if-eqz v16, :cond_4

    .line 133
    .line 134
    invoke-virtual {v4, v15}, Ljava/util/EnumMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 135
    .line 136
    .line 137
    move-result-object v15

    .line 138
    invoke-virtual {v15}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 139
    .line 140
    .line 141
    move-result-object v15

    .line 142
    invoke-static {v15}, Ljava/nio/charset/Charset;->forName(Ljava/lang/String;)Ljava/nio/charset/Charset;

    .line 143
    .line 144
    .line 145
    move-result-object v15

    .line 146
    :goto_3
    const/16 v18, 0x1

    .line 147
    .line 148
    goto :goto_4

    .line 149
    :cond_4
    move-object v15, v8

    .line 150
    goto :goto_3

    .line 151
    :goto_4
    const v19, 0x7fffffff

    .line 152
    .line 153
    .line 154
    if-eqz v13, :cond_d

    .line 155
    .line 156
    invoke-virtual {v15, v8}, Ljava/nio/charset/Charset;->equals(Ljava/lang/Object;)Z

    .line 157
    .line 158
    .line 159
    move-result v8

    .line 160
    if-eqz v8, :cond_5

    .line 161
    .line 162
    const/4 v15, 0x0

    .line 163
    :cond_5
    new-instance v8, Ljh/e;

    .line 164
    .line 165
    invoke-direct {v8, v0, v15, v12, v1}, Ljh/e;-><init>(Ljava/lang/String;Ljava/nio/charset/Charset;ZLih/a;)V

    .line 166
    .line 167
    .line 168
    sget-object v0, Ljh/e$d;->SMALL:Ljh/e$d;

    .line 169
    .line 170
    invoke-static {v0}, Ljh/e;->e(Ljh/e$d;)Lih/c;

    .line 171
    .line 172
    .line 173
    move-result-object v0

    .line 174
    sget-object v12, Ljh/e$d;->MEDIUM:Ljh/e$d;

    .line 175
    .line 176
    invoke-static {v12}, Ljh/e;->e(Ljh/e$d;)Lih/c;

    .line 177
    .line 178
    .line 179
    move-result-object v12

    .line 180
    sget-object v13, Ljh/e$d;->LARGE:Ljh/e$d;

    .line 181
    .line 182
    invoke-static {v13}, Ljh/e;->e(Ljh/e$d;)Lih/c;

    .line 183
    .line 184
    .line 185
    move-result-object v13

    .line 186
    filled-new-array {v0, v12, v13}, [Lih/c;

    .line 187
    .line 188
    .line 189
    move-result-object v0

    .line 190
    aget-object v12, v0, v14

    .line 191
    .line 192
    invoke-virtual {v8, v12}, Ljh/e;->d(Lih/c;)Ljh/e$c;

    .line 193
    .line 194
    .line 195
    move-result-object v12

    .line 196
    aget-object v13, v0, v18

    .line 197
    .line 198
    invoke-virtual {v8, v13}, Ljh/e;->d(Lih/c;)Ljh/e$c;

    .line 199
    .line 200
    .line 201
    move-result-object v13

    .line 202
    aget-object v15, v0, v17

    .line 203
    .line 204
    invoke-virtual {v8, v15}, Ljh/e;->d(Lih/c;)Ljh/e$c;

    .line 205
    .line 206
    .line 207
    move-result-object v15

    .line 208
    filled-new-array {v12, v13, v15}, [Ljh/e$c;

    .line 209
    .line 210
    .line 211
    move-result-object v12

    .line 212
    move v13, v14

    .line 213
    move/from16 v14, v19

    .line 214
    .line 215
    const/4 v15, -0x1

    .line 216
    :goto_5
    if-ge v13, v7, :cond_7

    .line 217
    .line 218
    move/from16 v20, v7

    .line 219
    .line 220
    aget-object v7, v12, v13

    .line 221
    .line 222
    iget-object v5, v7, Ljh/e$c;->b:Lih/c;

    .line 223
    .line 224
    invoke-virtual {v7, v5}, Ljh/e$c;->a(Lih/c;)I

    .line 225
    .line 226
    .line 227
    move-result v5

    .line 228
    aget-object v7, v0, v13

    .line 229
    .line 230
    iget-object v10, v8, Ljh/e;->d:Lih/a;

    .line 231
    .line 232
    invoke-static {v5, v7, v10}, Ljh/c;->c(ILih/c;Lih/a;)Z

    .line 233
    .line 234
    .line 235
    move-result v7

    .line 236
    if-eqz v7, :cond_6

    .line 237
    .line 238
    if-ge v5, v14, :cond_6

    .line 239
    .line 240
    move v14, v5

    .line 241
    move v15, v13

    .line 242
    :cond_6
    add-int/lit8 v13, v13, 0x1

    .line 243
    .line 244
    move/from16 v7, v20

    .line 245
    .line 246
    goto :goto_5

    .line 247
    :cond_7
    move/from16 v20, v7

    .line 248
    .line 249
    if-ltz v15, :cond_c

    .line 250
    .line 251
    aget-object v0, v12, v15

    .line 252
    .line 253
    new-instance v5, Lfh/a;

    .line 254
    .line 255
    invoke-direct {v5}, Lfh/a;-><init>()V

    .line 256
    .line 257
    .line 258
    iget-object v7, v0, Ljh/e$c;->a:Ljava/util/ArrayList;

    .line 259
    .line 260
    invoke-virtual {v7}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 261
    .line 262
    .line 263
    move-result-object v7

    .line 264
    :cond_8
    :goto_6
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    .line 265
    .line 266
    .line 267
    move-result v8

    .line 268
    if-eqz v8, :cond_b

    .line 269
    .line 270
    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 271
    .line 272
    .line 273
    move-result-object v8

    .line 274
    check-cast v8, Ljh/e$c$a;

    .line 275
    .line 276
    iget-object v10, v8, Ljh/e$c$a;->a:Lih/b;

    .line 277
    .line 278
    invoke-virtual {v10}, Lih/b;->a()I

    .line 279
    .line 280
    .line 281
    move-result v12

    .line 282
    invoke-virtual {v5, v12, v9}, Lfh/a;->b(II)V

    .line 283
    .line 284
    .line 285
    iget-object v12, v8, Ljh/e$c$a;->e:Ljh/e$c;

    .line 286
    .line 287
    iget v13, v8, Ljh/e$c$a;->d:I

    .line 288
    .line 289
    if-lez v13, :cond_9

    .line 290
    .line 291
    invoke-virtual {v8}, Ljh/e$c$a;->a()I

    .line 292
    .line 293
    .line 294
    move-result v14

    .line 295
    iget-object v15, v12, Ljh/e$c;->b:Lih/c;

    .line 296
    .line 297
    invoke-virtual {v10, v15}, Lih/b;->e(Lih/c;)I

    .line 298
    .line 299
    .line 300
    move-result v15

    .line 301
    invoke-virtual {v5, v14, v15}, Lfh/a;->b(II)V

    .line 302
    .line 303
    .line 304
    :cond_9
    sget-object v14, Lih/b;->ECI:Lih/b;

    .line 305
    .line 306
    iget v15, v8, Ljh/e$c$a;->c:I

    .line 307
    .line 308
    if-ne v10, v14, :cond_a

    .line 309
    .line 310
    iget-object v8, v12, Ljh/e$c;->c:Ljh/e;

    .line 311
    .line 312
    iget-object v8, v8, Ljh/e;->c:Lfh/d;

    .line 313
    .line 314
    iget-object v8, v8, Lfh/d;->a:[Ljava/nio/charset/CharsetEncoder;

    .line 315
    .line 316
    aget-object v8, v8, v15

    .line 317
    .line 318
    invoke-virtual {v8}, Ljava/nio/charset/CharsetEncoder;->charset()Ljava/nio/charset/Charset;

    .line 319
    .line 320
    .line 321
    move-result-object v8

    .line 322
    invoke-static {v8}, Lfh/c;->a(Ljava/nio/charset/Charset;)Lfh/c;

    .line 323
    .line 324
    .line 325
    move-result-object v8

    .line 326
    invoke-virtual {v8}, Lfh/c;->g()I

    .line 327
    .line 328
    .line 329
    move-result v8

    .line 330
    invoke-virtual {v5, v8, v6}, Lfh/a;->b(II)V

    .line 331
    .line 332
    .line 333
    goto :goto_6

    .line 334
    :cond_a
    if-lez v13, :cond_8

    .line 335
    .line 336
    iget-object v14, v12, Ljh/e$c;->c:Ljh/e;

    .line 337
    .line 338
    iget-object v14, v14, Ljh/e;->a:Ljava/lang/String;

    .line 339
    .line 340
    iget v8, v8, Ljh/e$c$a;->b:I

    .line 341
    .line 342
    add-int/2addr v13, v8

    .line 343
    invoke-virtual {v14, v8, v13}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 344
    .line 345
    .line 346
    move-result-object v8

    .line 347
    iget-object v12, v12, Ljh/e$c;->c:Ljh/e;

    .line 348
    .line 349
    iget-object v12, v12, Ljh/e;->c:Lfh/d;

    .line 350
    .line 351
    iget-object v12, v12, Lfh/d;->a:[Ljava/nio/charset/CharsetEncoder;

    .line 352
    .line 353
    aget-object v12, v12, v15

    .line 354
    .line 355
    invoke-virtual {v12}, Ljava/nio/charset/CharsetEncoder;->charset()Ljava/nio/charset/Charset;

    .line 356
    .line 357
    .line 358
    move-result-object v12

    .line 359
    invoke-static {v8, v10, v5, v12}, Ljh/c;->a(Ljava/lang/String;Lih/b;Lfh/a;Ljava/nio/charset/Charset;)V

    .line 360
    .line 361
    .line 362
    goto :goto_6

    .line 363
    :cond_b
    iget-object v0, v0, Ljh/e$c;->b:Lih/c;

    .line 364
    .line 365
    move/from16 v16, v6

    .line 366
    .line 367
    goto/16 :goto_12

    .line 368
    .line 369
    :cond_c
    new-instance v0, LE8/i;

    .line 370
    .line 371
    const-string v1, "Data too big for any version"

    .line 372
    .line 373
    invoke-direct {v0, v1}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 374
    .line 375
    .line 376
    throw v0

    .line 377
    :cond_d
    move/from16 v20, v7

    .line 378
    .line 379
    sget-object v5, Lfh/e;->b:Ljava/nio/charset/Charset;

    .line 380
    .line 381
    invoke-virtual {v5, v15}, Ljava/nio/charset/Charset;->equals(Ljava/lang/Object;)Z

    .line 382
    .line 383
    .line 384
    move-result v5

    .line 385
    if-eqz v5, :cond_e

    .line 386
    .line 387
    invoke-static {v0}, Ljh/c;->b(Ljava/lang/String;)Z

    .line 388
    .line 389
    .line 390
    move-result v5

    .line 391
    if-eqz v5, :cond_e

    .line 392
    .line 393
    sget-object v5, Lih/b;->KANJI:Lih/b;

    .line 394
    .line 395
    goto :goto_b

    .line 396
    :cond_e
    const/4 v5, 0x0

    .line 397
    const/4 v7, 0x0

    .line 398
    const/4 v8, 0x0

    .line 399
    :goto_7
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 400
    .line 401
    .line 402
    move-result v10

    .line 403
    if-ge v5, v10, :cond_12

    .line 404
    .line 405
    invoke-virtual {v0, v5}, Ljava/lang/String;->charAt(I)C

    .line 406
    .line 407
    .line 408
    move-result v10

    .line 409
    const/16 v13, 0x30

    .line 410
    .line 411
    if-lt v10, v13, :cond_f

    .line 412
    .line 413
    const/16 v13, 0x39

    .line 414
    .line 415
    if-gt v10, v13, :cond_f

    .line 416
    .line 417
    move/from16 v8, v18

    .line 418
    .line 419
    goto :goto_a

    .line 420
    :cond_f
    const/16 v7, 0x60

    .line 421
    .line 422
    if-ge v10, v7, :cond_10

    .line 423
    .line 424
    sget-object v7, Ljh/c;->a:[I

    .line 425
    .line 426
    aget v7, v7, v10

    .line 427
    .line 428
    :goto_8
    const/4 v10, -0x1

    .line 429
    goto :goto_9

    .line 430
    :cond_10
    const/4 v7, -0x1

    .line 431
    goto :goto_8

    .line 432
    :goto_9
    if-eq v7, v10, :cond_11

    .line 433
    .line 434
    move/from16 v7, v18

    .line 435
    .line 436
    :goto_a
    add-int/lit8 v5, v5, 0x1

    .line 437
    .line 438
    goto :goto_7

    .line 439
    :cond_11
    sget-object v5, Lih/b;->BYTE:Lih/b;

    .line 440
    .line 441
    goto :goto_b

    .line 442
    :cond_12
    if-eqz v7, :cond_13

    .line 443
    .line 444
    sget-object v5, Lih/b;->ALPHANUMERIC:Lih/b;

    .line 445
    .line 446
    goto :goto_b

    .line 447
    :cond_13
    if-eqz v8, :cond_14

    .line 448
    .line 449
    sget-object v5, Lih/b;->NUMERIC:Lih/b;

    .line 450
    .line 451
    goto :goto_b

    .line 452
    :cond_14
    sget-object v5, Lih/b;->BYTE:Lih/b;

    .line 453
    .line 454
    :goto_b
    new-instance v7, Lfh/a;

    .line 455
    .line 456
    invoke-direct {v7}, Lfh/a;-><init>()V

    .line 457
    .line 458
    .line 459
    sget-object v8, Lih/b;->BYTE:Lih/b;

    .line 460
    .line 461
    if-ne v5, v8, :cond_15

    .line 462
    .line 463
    if-eqz v16, :cond_15

    .line 464
    .line 465
    invoke-static {v15}, Lfh/c;->a(Ljava/nio/charset/Charset;)Lfh/c;

    .line 466
    .line 467
    .line 468
    move-result-object v10

    .line 469
    if-eqz v10, :cond_15

    .line 470
    .line 471
    sget-object v13, Lih/b;->ECI:Lih/b;

    .line 472
    .line 473
    invoke-virtual {v13}, Lih/b;->a()I

    .line 474
    .line 475
    .line 476
    move-result v13

    .line 477
    invoke-virtual {v7, v13, v9}, Lfh/a;->b(II)V

    .line 478
    .line 479
    .line 480
    invoke-virtual {v10}, Lfh/c;->g()I

    .line 481
    .line 482
    .line 483
    move-result v10

    .line 484
    invoke-virtual {v7, v10, v6}, Lfh/a;->b(II)V

    .line 485
    .line 486
    .line 487
    :cond_15
    if-eqz v12, :cond_16

    .line 488
    .line 489
    sget-object v10, Lih/b;->FNC1_FIRST_POSITION:Lih/b;

    .line 490
    .line 491
    invoke-virtual {v10}, Lih/b;->a()I

    .line 492
    .line 493
    .line 494
    move-result v10

    .line 495
    invoke-virtual {v7, v10, v9}, Lfh/a;->b(II)V

    .line 496
    .line 497
    .line 498
    :cond_16
    invoke-virtual {v5}, Lih/b;->a()I

    .line 499
    .line 500
    .line 501
    move-result v10

    .line 502
    invoke-virtual {v7, v10, v9}, Lfh/a;->b(II)V

    .line 503
    .line 504
    .line 505
    new-instance v10, Lfh/a;

    .line 506
    .line 507
    invoke-direct {v10}, Lfh/a;-><init>()V

    .line 508
    .line 509
    .line 510
    invoke-static {v0, v5, v10, v15}, Ljh/c;->a(Ljava/lang/String;Lih/b;Lfh/a;Ljava/nio/charset/Charset;)V

    .line 511
    .line 512
    .line 513
    sget-object v12, Leh/b;->QR_VERSION:Leh/b;

    .line 514
    .line 515
    invoke-virtual {v4, v12}, Ljava/util/EnumMap;->containsKey(Ljava/lang/Object;)Z

    .line 516
    .line 517
    .line 518
    move-result v13

    .line 519
    if-eqz v13, :cond_18

    .line 520
    .line 521
    invoke-virtual {v4, v12}, Ljava/util/EnumMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 522
    .line 523
    .line 524
    move-result-object v12

    .line 525
    invoke-virtual {v12}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 526
    .line 527
    .line 528
    move-result-object v12

    .line 529
    invoke-static {v12}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 530
    .line 531
    .line 532
    move-result v12

    .line 533
    invoke-static {v12}, Lih/c;->a(I)Lih/c;

    .line 534
    .line 535
    .line 536
    move-result-object v12

    .line 537
    iget v13, v7, Lfh/a;->b:I

    .line 538
    .line 539
    invoke-virtual {v5, v12}, Lih/b;->e(Lih/c;)I

    .line 540
    .line 541
    .line 542
    move-result v14

    .line 543
    add-int/2addr v14, v13

    .line 544
    iget v13, v10, Lfh/a;->b:I

    .line 545
    .line 546
    add-int/2addr v14, v13

    .line 547
    invoke-static {v14, v12, v1}, Ljh/c;->c(ILih/c;Lih/a;)Z

    .line 548
    .line 549
    .line 550
    move-result v13

    .line 551
    if-eqz v13, :cond_17

    .line 552
    .line 553
    goto :goto_e

    .line 554
    :cond_17
    new-instance v0, LE8/i;

    .line 555
    .line 556
    const-string v1, "Data too big for requested version"

    .line 557
    .line 558
    invoke-direct {v0, v1}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 559
    .line 560
    .line 561
    throw v0

    .line 562
    :cond_18
    invoke-static/range {v18 .. v18}, Lih/c;->a(I)Lih/c;

    .line 563
    .line 564
    .line 565
    move-result-object v12

    .line 566
    iget v13, v7, Lfh/a;->b:I

    .line 567
    .line 568
    invoke-virtual {v5, v12}, Lih/b;->e(Lih/c;)I

    .line 569
    .line 570
    .line 571
    move-result v12

    .line 572
    add-int/2addr v12, v13

    .line 573
    iget v13, v10, Lfh/a;->b:I

    .line 574
    .line 575
    add-int/2addr v12, v13

    .line 576
    move/from16 v13, v18

    .line 577
    .line 578
    :goto_c
    const-string v14, "Data too big"

    .line 579
    .line 580
    const/16 v15, 0x28

    .line 581
    .line 582
    if-gt v13, v15, :cond_83

    .line 583
    .line 584
    invoke-static {v13}, Lih/c;->a(I)Lih/c;

    .line 585
    .line 586
    .line 587
    move-result-object v15

    .line 588
    invoke-static {v12, v15, v1}, Ljh/c;->c(ILih/c;Lih/a;)Z

    .line 589
    .line 590
    .line 591
    move-result v16

    .line 592
    if-eqz v16, :cond_82

    .line 593
    .line 594
    iget v12, v7, Lfh/a;->b:I

    .line 595
    .line 596
    invoke-virtual {v5, v15}, Lih/b;->e(Lih/c;)I

    .line 597
    .line 598
    .line 599
    move-result v13

    .line 600
    add-int/2addr v13, v12

    .line 601
    iget v12, v10, Lfh/a;->b:I

    .line 602
    .line 603
    add-int/2addr v13, v12

    .line 604
    move/from16 v12, v18

    .line 605
    .line 606
    const/16 v15, 0x28

    .line 607
    .line 608
    :goto_d
    if-gt v12, v15, :cond_81

    .line 609
    .line 610
    invoke-static {v12}, Lih/c;->a(I)Lih/c;

    .line 611
    .line 612
    .line 613
    move-result-object v15

    .line 614
    invoke-static {v13, v15, v1}, Ljh/c;->c(ILih/c;Lih/a;)Z

    .line 615
    .line 616
    .line 617
    move-result v16

    .line 618
    if-eqz v16, :cond_80

    .line 619
    .line 620
    move-object v12, v15

    .line 621
    :goto_e
    new-instance v13, Lfh/a;

    .line 622
    .line 623
    invoke-direct {v13}, Lfh/a;-><init>()V

    .line 624
    .line 625
    .line 626
    iget v14, v7, Lfh/a;->b:I

    .line 627
    .line 628
    iget v15, v13, Lfh/a;->b:I

    .line 629
    .line 630
    add-int/2addr v15, v14

    .line 631
    invoke-virtual {v13, v15}, Lfh/a;->c(I)V

    .line 632
    .line 633
    .line 634
    const/4 v15, 0x0

    .line 635
    :goto_f
    if-ge v15, v14, :cond_19

    .line 636
    .line 637
    move/from16 v16, v6

    .line 638
    .line 639
    invoke-virtual {v7, v15}, Lfh/a;->e(I)Z

    .line 640
    .line 641
    .line 642
    move-result v6

    .line 643
    invoke-virtual {v13, v6}, Lfh/a;->a(Z)V

    .line 644
    .line 645
    .line 646
    add-int/lit8 v15, v15, 0x1

    .line 647
    .line 648
    move/from16 v6, v16

    .line 649
    .line 650
    goto :goto_f

    .line 651
    :cond_19
    move/from16 v16, v6

    .line 652
    .line 653
    if-ne v5, v8, :cond_1a

    .line 654
    .line 655
    invoke-virtual {v10}, Lfh/a;->f()I

    .line 656
    .line 657
    .line 658
    move-result v0

    .line 659
    goto :goto_10

    .line 660
    :cond_1a
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 661
    .line 662
    .line 663
    move-result v0

    .line 664
    :goto_10
    invoke-virtual {v5, v12}, Lih/b;->e(Lih/c;)I

    .line 665
    .line 666
    .line 667
    move-result v5

    .line 668
    shl-int v6, v18, v5

    .line 669
    .line 670
    if-ge v0, v6, :cond_7f

    .line 671
    .line 672
    invoke-virtual {v13, v0, v5}, Lfh/a;->b(II)V

    .line 673
    .line 674
    .line 675
    iget v0, v10, Lfh/a;->b:I

    .line 676
    .line 677
    iget v5, v13, Lfh/a;->b:I

    .line 678
    .line 679
    add-int/2addr v5, v0

    .line 680
    invoke-virtual {v13, v5}, Lfh/a;->c(I)V

    .line 681
    .line 682
    .line 683
    const/4 v5, 0x0

    .line 684
    :goto_11
    if-ge v5, v0, :cond_1b

    .line 685
    .line 686
    invoke-virtual {v10, v5}, Lfh/a;->e(I)Z

    .line 687
    .line 688
    .line 689
    move-result v6

    .line 690
    invoke-virtual {v13, v6}, Lfh/a;->a(Z)V

    .line 691
    .line 692
    .line 693
    add-int/lit8 v5, v5, 0x1

    .line 694
    .line 695
    goto :goto_11

    .line 696
    :cond_1b
    move-object v0, v12

    .line 697
    move-object v5, v13

    .line 698
    :goto_12
    iget-object v6, v0, Lih/c;->b:[Lih/c$b;

    .line 699
    .line 700
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 701
    .line 702
    .line 703
    move-result v7

    .line 704
    aget-object v6, v6, v7

    .line 705
    .line 706
    iget-object v7, v6, Lih/c$b;->b:[Lih/c$a;

    .line 707
    .line 708
    array-length v8, v7

    .line 709
    const/4 v10, 0x0

    .line 710
    const/4 v12, 0x0

    .line 711
    :goto_13
    if-ge v10, v8, :cond_1c

    .line 712
    .line 713
    aget-object v13, v7, v10

    .line 714
    .line 715
    iget v13, v13, Lih/c$a;->a:I

    .line 716
    .line 717
    add-int/2addr v12, v13

    .line 718
    add-int/lit8 v10, v10, 0x1

    .line 719
    .line 720
    goto :goto_13

    .line 721
    :cond_1c
    iget v7, v6, Lih/c$b;->a:I

    .line 722
    .line 723
    mul-int/2addr v12, v7

    .line 724
    iget v7, v0, Lih/c;->c:I

    .line 725
    .line 726
    sub-int v8, v7, v12

    .line 727
    .line 728
    mul-int/lit8 v10, v8, 0x8

    .line 729
    .line 730
    iget v12, v5, Lfh/a;->b:I

    .line 731
    .line 732
    if-gt v12, v10, :cond_7e

    .line 733
    .line 734
    const/4 v12, 0x0

    .line 735
    :goto_14
    if-ge v12, v9, :cond_1d

    .line 736
    .line 737
    iget v13, v5, Lfh/a;->b:I

    .line 738
    .line 739
    if-ge v13, v10, :cond_1d

    .line 740
    .line 741
    const/4 v13, 0x0

    .line 742
    invoke-virtual {v5, v13}, Lfh/a;->a(Z)V

    .line 743
    .line 744
    .line 745
    add-int/lit8 v12, v12, 0x1

    .line 746
    .line 747
    goto :goto_14

    .line 748
    :cond_1d
    const/4 v13, 0x0

    .line 749
    iget v12, v5, Lfh/a;->b:I

    .line 750
    .line 751
    and-int/lit8 v12, v12, 0x7

    .line 752
    .line 753
    if-lez v12, :cond_1e

    .line 754
    .line 755
    move/from16 v14, v16

    .line 756
    .line 757
    :goto_15
    if-ge v12, v14, :cond_1e

    .line 758
    .line 759
    invoke-virtual {v5, v13}, Lfh/a;->a(Z)V

    .line 760
    .line 761
    .line 762
    add-int/lit8 v12, v12, 0x1

    .line 763
    .line 764
    const/4 v13, 0x0

    .line 765
    const/16 v14, 0x8

    .line 766
    .line 767
    goto :goto_15

    .line 768
    :cond_1e
    invoke-virtual {v5}, Lfh/a;->f()I

    .line 769
    .line 770
    .line 771
    move-result v12

    .line 772
    sub-int v12, v8, v12

    .line 773
    .line 774
    const/4 v13, 0x0

    .line 775
    :goto_16
    if-ge v13, v12, :cond_20

    .line 776
    .line 777
    and-int/lit8 v15, v13, 0x1

    .line 778
    .line 779
    if-nez v15, :cond_1f

    .line 780
    .line 781
    const/16 v14, 0xec

    .line 782
    .line 783
    :goto_17
    const/16 v15, 0x8

    .line 784
    .line 785
    goto :goto_18

    .line 786
    :cond_1f
    const/16 v14, 0x11

    .line 787
    .line 788
    goto :goto_17

    .line 789
    :goto_18
    invoke-virtual {v5, v14, v15}, Lfh/a;->b(II)V

    .line 790
    .line 791
    .line 792
    add-int/lit8 v13, v13, 0x1

    .line 793
    .line 794
    goto :goto_16

    .line 795
    :cond_20
    iget v12, v5, Lfh/a;->b:I

    .line 796
    .line 797
    if-ne v12, v10, :cond_7d

    .line 798
    .line 799
    iget-object v6, v6, Lih/c$b;->b:[Lih/c$a;

    .line 800
    .line 801
    array-length v10, v6

    .line 802
    const/4 v12, 0x0

    .line 803
    const/4 v13, 0x0

    .line 804
    :goto_19
    if-ge v12, v10, :cond_21

    .line 805
    .line 806
    aget-object v15, v6, v12

    .line 807
    .line 808
    iget v15, v15, Lih/c$a;->a:I

    .line 809
    .line 810
    add-int/2addr v13, v15

    .line 811
    add-int/lit8 v12, v12, 0x1

    .line 812
    .line 813
    goto :goto_19

    .line 814
    :cond_21
    invoke-virtual {v5}, Lfh/a;->f()I

    .line 815
    .line 816
    .line 817
    move-result v6

    .line 818
    if-ne v6, v8, :cond_7c

    .line 819
    .line 820
    new-instance v6, Ljava/util/ArrayList;

    .line 821
    .line 822
    invoke-direct {v6, v13}, Ljava/util/ArrayList;-><init>(I)V

    .line 823
    .line 824
    .line 825
    move/from16 v23, v9

    .line 826
    .line 827
    const/4 v9, 0x0

    .line 828
    const/4 v10, 0x0

    .line 829
    const/4 v12, 0x0

    .line 830
    const/4 v15, 0x0

    .line 831
    :goto_1a
    if-ge v10, v13, :cond_47

    .line 832
    .line 833
    move/from16 v24, v11

    .line 834
    .line 835
    move/from16 v14, v18

    .line 836
    .line 837
    const/16 p0, 0x11

    .line 838
    .line 839
    new-array v11, v14, [I

    .line 840
    .line 841
    move-object/from16 v25, v11

    .line 842
    .line 843
    new-array v11, v14, [I

    .line 844
    .line 845
    if-ge v10, v13, :cond_46

    .line 846
    .line 847
    rem-int v26, v7, v13

    .line 848
    .line 849
    move/from16 v18, v14

    .line 850
    .line 851
    sub-int v14, v13, v26

    .line 852
    .line 853
    div-int v27, v7, v13

    .line 854
    .line 855
    add-int/lit8 v28, v27, 0x1

    .line 856
    .line 857
    div-int v29, v8, v13

    .line 858
    .line 859
    add-int/lit8 v30, v29, 0x1

    .line 860
    .line 861
    move-object/from16 v31, v11

    .line 862
    .line 863
    sub-int v11, v27, v29

    .line 864
    .line 865
    sub-int v3, v28, v30

    .line 866
    .line 867
    if-ne v11, v3, :cond_45

    .line 868
    .line 869
    move/from16 v27, v3

    .line 870
    .line 871
    add-int v3, v14, v26

    .line 872
    .line 873
    if-ne v13, v3, :cond_44

    .line 874
    .line 875
    add-int v3, v29, v11

    .line 876
    .line 877
    mul-int/2addr v3, v14

    .line 878
    add-int v28, v30, v27

    .line 879
    .line 880
    mul-int v28, v28, v26

    .line 881
    .line 882
    add-int v3, v28, v3

    .line 883
    .line 884
    if-ne v7, v3, :cond_43

    .line 885
    .line 886
    if-ge v10, v14, :cond_22

    .line 887
    .line 888
    const/4 v3, 0x0

    .line 889
    aput v29, v25, v3

    .line 890
    .line 891
    aput v11, v31, v3

    .line 892
    .line 893
    goto :goto_1b

    .line 894
    :cond_22
    const/4 v3, 0x0

    .line 895
    aput v30, v25, v3

    .line 896
    .line 897
    aput v27, v31, v3

    .line 898
    .line 899
    :goto_1b
    aget v11, v25, v3

    .line 900
    .line 901
    new-array v3, v11, [B

    .line 902
    .line 903
    const/16 v14, 0x8

    .line 904
    .line 905
    mul-int/lit8 v16, v12, 0x8

    .line 906
    .line 907
    const/4 v14, 0x0

    .line 908
    :goto_1c
    if-ge v14, v11, :cond_25

    .line 909
    .line 910
    move/from16 v27, v10

    .line 911
    .line 912
    move/from16 v26, v13

    .line 913
    .line 914
    move/from16 v28, v14

    .line 915
    .line 916
    move/from16 v14, v16

    .line 917
    .line 918
    const/4 v10, 0x0

    .line 919
    const/4 v13, 0x0

    .line 920
    :goto_1d
    const/16 v2, 0x8

    .line 921
    .line 922
    if-ge v10, v2, :cond_24

    .line 923
    .line 924
    invoke-virtual {v5, v14}, Lfh/a;->e(I)Z

    .line 925
    .line 926
    .line 927
    move-result v2

    .line 928
    if-eqz v2, :cond_23

    .line 929
    .line 930
    rsub-int/lit8 v2, v10, 0x7

    .line 931
    .line 932
    const/16 v18, 0x1

    .line 933
    .line 934
    shl-int v2, v18, v2

    .line 935
    .line 936
    or-int/2addr v2, v13

    .line 937
    move v13, v2

    .line 938
    goto :goto_1e

    .line 939
    :cond_23
    const/16 v18, 0x1

    .line 940
    .line 941
    :goto_1e
    add-int/lit8 v14, v14, 0x1

    .line 942
    .line 943
    add-int/lit8 v10, v10, 0x1

    .line 944
    .line 945
    goto :goto_1d

    .line 946
    :cond_24
    const/16 v18, 0x1

    .line 947
    .line 948
    int-to-byte v2, v13

    .line 949
    aput-byte v2, v3, v28

    .line 950
    .line 951
    add-int/lit8 v2, v28, 0x1

    .line 952
    .line 953
    move/from16 v16, v14

    .line 954
    .line 955
    move/from16 v13, v26

    .line 956
    .line 957
    move/from16 v10, v27

    .line 958
    .line 959
    move v14, v2

    .line 960
    goto :goto_1c

    .line 961
    :cond_25
    move/from16 v27, v10

    .line 962
    .line 963
    move/from16 v26, v13

    .line 964
    .line 965
    const/4 v13, 0x0

    .line 966
    aget v2, v31, v13

    .line 967
    .line 968
    add-int v10, v11, v2

    .line 969
    .line 970
    new-array v13, v10, [I

    .line 971
    .line 972
    const/4 v14, 0x0

    .line 973
    :goto_1f
    if-ge v14, v11, :cond_26

    .line 974
    .line 975
    move/from16 v28, v10

    .line 976
    .line 977
    aget-byte v10, v3, v14

    .line 978
    .line 979
    and-int/lit16 v10, v10, 0xff

    .line 980
    .line 981
    aput v10, v13, v14

    .line 982
    .line 983
    const/4 v10, 0x1

    .line 984
    add-int/2addr v14, v10

    .line 985
    move/from16 v10, v28

    .line 986
    .line 987
    goto :goto_1f

    .line 988
    :cond_26
    move/from16 v28, v10

    .line 989
    .line 990
    const/4 v10, 0x1

    .line 991
    sget-object v14, Lgh/a;->g:Lgh/a;

    .line 992
    .line 993
    move/from16 v18, v10

    .line 994
    .line 995
    new-instance v10, Ljava/util/ArrayList;

    .line 996
    .line 997
    invoke-direct {v10}, Ljava/util/ArrayList;-><init>()V

    .line 998
    .line 999
    .line 1000
    move-object/from16 v29, v5

    .line 1001
    .line 1002
    new-instance v5, Lgh/b;

    .line 1003
    .line 1004
    move-object/from16 v30, v1

    .line 1005
    .line 1006
    filled-new-array/range {v18 .. v18}, [I

    .line 1007
    .line 1008
    .line 1009
    move-result-object v1

    .line 1010
    invoke-direct {v5, v14, v1}, Lgh/b;-><init>(Lgh/a;[I)V

    .line 1011
    .line 1012
    .line 1013
    invoke-virtual {v10, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 1014
    .line 1015
    .line 1016
    if-eqz v2, :cond_42

    .line 1017
    .line 1018
    sub-int v1, v28, v2

    .line 1019
    .line 1020
    if-lez v1, :cond_41

    .line 1021
    .line 1022
    invoke-virtual {v10}, Ljava/util/ArrayList;->size()I

    .line 1023
    .line 1024
    .line 1025
    move-result v5

    .line 1026
    const-string v4, "GenericGFPolys do not have same GenericGF field"

    .line 1027
    .line 1028
    if-lt v2, v5, :cond_2f

    .line 1029
    .line 1030
    move/from16 v5, v18

    .line 1031
    .line 1032
    invoke-static {v5, v10}, LJ3/c;->b(ILjava/util/ArrayList;)Ljava/lang/Object;

    .line 1033
    .line 1034
    .line 1035
    move-result-object v18

    .line 1036
    check-cast v18, Lgh/b;

    .line 1037
    .line 1038
    invoke-virtual {v10}, Ljava/util/ArrayList;->size()I

    .line 1039
    .line 1040
    .line 1041
    move-result v28

    .line 1042
    move-object/from16 v31, v18

    .line 1043
    .line 1044
    move/from16 v18, v5

    .line 1045
    .line 1046
    move/from16 v5, v28

    .line 1047
    .line 1048
    :goto_20
    if-gt v5, v2, :cond_2f

    .line 1049
    .line 1050
    add-int/lit8 v28, v5, -0x1

    .line 1051
    .line 1052
    move/from16 v32, v5

    .line 1053
    .line 1054
    iget v5, v14, Lgh/a;->f:I

    .line 1055
    .line 1056
    add-int v28, v28, v5

    .line 1057
    .line 1058
    iget-object v5, v14, Lgh/a;->a:[I

    .line 1059
    .line 1060
    aget v5, v5, v28

    .line 1061
    .line 1062
    move-object/from16 v28, v0

    .line 1063
    .line 1064
    move/from16 v0, v18

    .line 1065
    .line 1066
    filled-new-array {v0, v5}, [I

    .line 1067
    .line 1068
    .line 1069
    move-result-object v5

    .line 1070
    move/from16 v18, v0

    .line 1071
    .line 1072
    const/4 v0, 0x0

    .line 1073
    aget v33, v5, v0

    .line 1074
    .line 1075
    if-nez v33, :cond_29

    .line 1076
    .line 1077
    move/from16 p1, v0

    .line 1078
    .line 1079
    move/from16 v33, v7

    .line 1080
    .line 1081
    move/from16 v7, v17

    .line 1082
    .line 1083
    move/from16 v0, v18

    .line 1084
    .line 1085
    :goto_21
    if-ge v0, v7, :cond_27

    .line 1086
    .line 1087
    aget v17, v5, v0

    .line 1088
    .line 1089
    if-nez v17, :cond_27

    .line 1090
    .line 1091
    add-int/lit8 v0, v0, 0x1

    .line 1092
    .line 1093
    const/16 v18, 0x1

    .line 1094
    .line 1095
    goto :goto_21

    .line 1096
    :cond_27
    if-ne v0, v7, :cond_28

    .line 1097
    .line 1098
    filled-new-array/range {p1 .. p1}, [I

    .line 1099
    .line 1100
    .line 1101
    move-result-object v5

    .line 1102
    move/from16 v34, v8

    .line 1103
    .line 1104
    move/from16 v35, v12

    .line 1105
    .line 1106
    move/from16 v12, p1

    .line 1107
    .line 1108
    goto :goto_22

    .line 1109
    :cond_28
    move/from16 v17, v7

    .line 1110
    .line 1111
    rsub-int/lit8 v7, v0, 0x2

    .line 1112
    .line 1113
    move/from16 v34, v8

    .line 1114
    .line 1115
    new-array v8, v7, [I

    .line 1116
    .line 1117
    move/from16 v35, v12

    .line 1118
    .line 1119
    move/from16 v12, p1

    .line 1120
    .line 1121
    invoke-static {v5, v0, v8, v12, v7}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 1122
    .line 1123
    .line 1124
    move-object v5, v8

    .line 1125
    goto :goto_22

    .line 1126
    :cond_29
    move/from16 v33, v7

    .line 1127
    .line 1128
    move/from16 v34, v8

    .line 1129
    .line 1130
    move/from16 v35, v12

    .line 1131
    .line 1132
    move v12, v0

    .line 1133
    :goto_22
    invoke-virtual/range {v31 .. v31}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1134
    .line 1135
    .line 1136
    move-object/from16 v0, v31

    .line 1137
    .line 1138
    iget-object v7, v0, Lgh/b;->a:Lgh/a;

    .line 1139
    .line 1140
    invoke-virtual {v7, v14}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 1141
    .line 1142
    .line 1143
    move-result v8

    .line 1144
    if-eqz v8, :cond_2e

    .line 1145
    .line 1146
    invoke-virtual {v0}, Lgh/b;->c()Z

    .line 1147
    .line 1148
    .line 1149
    move-result v8

    .line 1150
    if-nez v8, :cond_2a

    .line 1151
    .line 1152
    aget v8, v5, v12

    .line 1153
    .line 1154
    if-nez v8, :cond_2b

    .line 1155
    .line 1156
    :cond_2a
    const/16 v18, 0x1

    .line 1157
    .line 1158
    goto :goto_25

    .line 1159
    :cond_2b
    iget-object v0, v0, Lgh/b;->b:[I

    .line 1160
    .line 1161
    array-length v8, v0

    .line 1162
    array-length v12, v5

    .line 1163
    add-int v31, v8, v12

    .line 1164
    .line 1165
    move-object/from16 v36, v0

    .line 1166
    .line 1167
    const/16 v18, 0x1

    .line 1168
    .line 1169
    add-int/lit8 v0, v31, -0x1

    .line 1170
    .line 1171
    new-array v0, v0, [I

    .line 1172
    .line 1173
    move-object/from16 v31, v5

    .line 1174
    .line 1175
    const/4 v5, 0x0

    .line 1176
    :goto_23
    if-ge v5, v8, :cond_2d

    .line 1177
    .line 1178
    move/from16 v37, v5

    .line 1179
    .line 1180
    aget v5, v36, v37

    .line 1181
    .line 1182
    move/from16 v38, v8

    .line 1183
    .line 1184
    const/4 v8, 0x0

    .line 1185
    :goto_24
    if-ge v8, v12, :cond_2c

    .line 1186
    .line 1187
    add-int v39, v37, v8

    .line 1188
    .line 1189
    aget v40, v0, v39

    .line 1190
    .line 1191
    move/from16 v41, v8

    .line 1192
    .line 1193
    aget v8, v31, v41

    .line 1194
    .line 1195
    invoke-virtual {v7, v5, v8}, Lgh/a;->a(II)I

    .line 1196
    .line 1197
    .line 1198
    move-result v8

    .line 1199
    xor-int v8, v40, v8

    .line 1200
    .line 1201
    aput v8, v0, v39

    .line 1202
    .line 1203
    const/16 v18, 0x1

    .line 1204
    .line 1205
    add-int/lit8 v8, v41, 0x1

    .line 1206
    .line 1207
    goto :goto_24

    .line 1208
    :cond_2c
    const/16 v18, 0x1

    .line 1209
    .line 1210
    add-int/lit8 v5, v37, 0x1

    .line 1211
    .line 1212
    move/from16 v8, v38

    .line 1213
    .line 1214
    goto :goto_23

    .line 1215
    :cond_2d
    const/16 v18, 0x1

    .line 1216
    .line 1217
    new-instance v5, Lgh/b;

    .line 1218
    .line 1219
    invoke-direct {v5, v7, v0}, Lgh/b;-><init>(Lgh/a;[I)V

    .line 1220
    .line 1221
    .line 1222
    move-object v0, v5

    .line 1223
    goto :goto_26

    .line 1224
    :goto_25
    iget-object v0, v7, Lgh/a;->c:Lgh/b;

    .line 1225
    .line 1226
    :goto_26
    invoke-virtual {v10, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 1227
    .line 1228
    .line 1229
    add-int/lit8 v5, v32, 0x1

    .line 1230
    .line 1231
    move-object/from16 v31, v0

    .line 1232
    .line 1233
    move-object/from16 v0, v28

    .line 1234
    .line 1235
    move/from16 v7, v33

    .line 1236
    .line 1237
    move/from16 v8, v34

    .line 1238
    .line 1239
    move/from16 v12, v35

    .line 1240
    .line 1241
    const/16 v17, 0x2

    .line 1242
    .line 1243
    const/16 v18, 0x1

    .line 1244
    .line 1245
    goto/16 :goto_20

    .line 1246
    .line 1247
    :cond_2e
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 1248
    .line 1249
    invoke-direct {v0, v4}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 1250
    .line 1251
    .line 1252
    throw v0

    .line 1253
    :cond_2f
    move-object/from16 v28, v0

    .line 1254
    .line 1255
    move/from16 v33, v7

    .line 1256
    .line 1257
    move/from16 v34, v8

    .line 1258
    .line 1259
    move/from16 v35, v12

    .line 1260
    .line 1261
    invoke-virtual {v10, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 1262
    .line 1263
    .line 1264
    move-result-object v0

    .line 1265
    check-cast v0, Lgh/b;

    .line 1266
    .line 1267
    new-array v5, v1, [I

    .line 1268
    .line 1269
    const/4 v12, 0x0

    .line 1270
    invoke-static {v13, v12, v5, v12, v1}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 1271
    .line 1272
    .line 1273
    if-eqz v1, :cond_40

    .line 1274
    .line 1275
    const/4 v10, 0x1

    .line 1276
    if-le v1, v10, :cond_32

    .line 1277
    .line 1278
    aget v7, v5, v12

    .line 1279
    .line 1280
    if-nez v7, :cond_32

    .line 1281
    .line 1282
    move v7, v10

    .line 1283
    :goto_27
    if-ge v7, v1, :cond_30

    .line 1284
    .line 1285
    aget v8, v5, v7

    .line 1286
    .line 1287
    if-nez v8, :cond_30

    .line 1288
    .line 1289
    add-int/2addr v7, v10

    .line 1290
    goto :goto_27

    .line 1291
    :cond_30
    if-ne v7, v1, :cond_31

    .line 1292
    .line 1293
    filled-new-array {v12}, [I

    .line 1294
    .line 1295
    .line 1296
    move-result-object v5

    .line 1297
    goto :goto_28

    .line 1298
    :cond_31
    sub-int v8, v1, v7

    .line 1299
    .line 1300
    new-array v10, v8, [I

    .line 1301
    .line 1302
    invoke-static {v5, v7, v10, v12, v8}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 1303
    .line 1304
    .line 1305
    move-object v5, v10

    .line 1306
    :cond_32
    :goto_28
    if-ltz v2, :cond_3f

    .line 1307
    .line 1308
    array-length v7, v5

    .line 1309
    add-int v8, v7, v2

    .line 1310
    .line 1311
    new-array v8, v8, [I

    .line 1312
    .line 1313
    const/4 v10, 0x0

    .line 1314
    :goto_29
    if-ge v10, v7, :cond_33

    .line 1315
    .line 1316
    aget v12, v5, v10

    .line 1317
    .line 1318
    move/from16 v31, v1

    .line 1319
    .line 1320
    const/4 v1, 0x1

    .line 1321
    invoke-virtual {v14, v12, v1}, Lgh/a;->a(II)I

    .line 1322
    .line 1323
    .line 1324
    move-result v12

    .line 1325
    aput v12, v8, v10

    .line 1326
    .line 1327
    add-int/2addr v10, v1

    .line 1328
    move/from16 v1, v31

    .line 1329
    .line 1330
    goto :goto_29

    .line 1331
    :cond_33
    move/from16 v31, v1

    .line 1332
    .line 1333
    new-instance v1, Lgh/b;

    .line 1334
    .line 1335
    invoke-direct {v1, v14, v8}, Lgh/b;-><init>(Lgh/a;[I)V

    .line 1336
    .line 1337
    .line 1338
    iget-object v5, v0, Lgh/b;->a:Lgh/a;

    .line 1339
    .line 1340
    invoke-virtual {v14, v5}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 1341
    .line 1342
    .line 1343
    move-result v5

    .line 1344
    if-eqz v5, :cond_3e

    .line 1345
    .line 1346
    invoke-virtual {v0}, Lgh/b;->c()Z

    .line 1347
    .line 1348
    .line 1349
    move-result v4

    .line 1350
    if-nez v4, :cond_3d

    .line 1351
    .line 1352
    invoke-virtual {v0}, Lgh/b;->b()I

    .line 1353
    .line 1354
    .line 1355
    move-result v4

    .line 1356
    iget-object v5, v0, Lgh/b;->b:[I

    .line 1357
    .line 1358
    array-length v7, v5

    .line 1359
    const/16 v18, 0x1

    .line 1360
    .line 1361
    add-int/lit8 v7, v7, -0x1

    .line 1362
    .line 1363
    sub-int/2addr v7, v4

    .line 1364
    aget v4, v5, v7

    .line 1365
    .line 1366
    if-eqz v4, :cond_3c

    .line 1367
    .line 1368
    iget-object v7, v14, Lgh/a;->b:[I

    .line 1369
    .line 1370
    aget v4, v7, v4

    .line 1371
    .line 1372
    iget v7, v14, Lgh/a;->d:I

    .line 1373
    .line 1374
    sub-int/2addr v7, v4

    .line 1375
    add-int/lit8 v7, v7, -0x1

    .line 1376
    .line 1377
    iget-object v4, v14, Lgh/a;->a:[I

    .line 1378
    .line 1379
    aget v4, v4, v7

    .line 1380
    .line 1381
    iget-object v7, v14, Lgh/a;->c:Lgh/b;

    .line 1382
    .line 1383
    move-object v8, v7

    .line 1384
    :goto_2a
    invoke-virtual {v1}, Lgh/b;->b()I

    .line 1385
    .line 1386
    .line 1387
    move-result v10

    .line 1388
    invoke-virtual {v0}, Lgh/b;->b()I

    .line 1389
    .line 1390
    .line 1391
    move-result v12

    .line 1392
    if-lt v10, v12, :cond_39

    .line 1393
    .line 1394
    invoke-virtual {v1}, Lgh/b;->c()Z

    .line 1395
    .line 1396
    .line 1397
    move-result v10

    .line 1398
    if-nez v10, :cond_39

    .line 1399
    .line 1400
    invoke-virtual {v1}, Lgh/b;->b()I

    .line 1401
    .line 1402
    .line 1403
    move-result v10

    .line 1404
    invoke-virtual {v0}, Lgh/b;->b()I

    .line 1405
    .line 1406
    .line 1407
    move-result v12

    .line 1408
    sub-int/2addr v10, v12

    .line 1409
    invoke-virtual {v1}, Lgh/b;->b()I

    .line 1410
    .line 1411
    .line 1412
    move-result v12

    .line 1413
    move-object/from16 v32, v7

    .line 1414
    .line 1415
    iget-object v7, v1, Lgh/b;->b:[I

    .line 1416
    .line 1417
    move/from16 v36, v10

    .line 1418
    .line 1419
    array-length v10, v7

    .line 1420
    const/16 v18, 0x1

    .line 1421
    .line 1422
    add-int/lit8 v10, v10, -0x1

    .line 1423
    .line 1424
    sub-int/2addr v10, v12

    .line 1425
    aget v7, v7, v10

    .line 1426
    .line 1427
    invoke-virtual {v14, v7, v4}, Lgh/a;->a(II)I

    .line 1428
    .line 1429
    .line 1430
    move-result v7

    .line 1431
    if-ltz v36, :cond_38

    .line 1432
    .line 1433
    iget-object v10, v0, Lgh/b;->a:Lgh/a;

    .line 1434
    .line 1435
    if-nez v7, :cond_34

    .line 1436
    .line 1437
    iget-object v10, v10, Lgh/a;->c:Lgh/b;

    .line 1438
    .line 1439
    move-object/from16 v37, v0

    .line 1440
    .line 1441
    move/from16 v38, v4

    .line 1442
    .line 1443
    const/16 v18, 0x1

    .line 1444
    .line 1445
    goto :goto_2c

    .line 1446
    :cond_34
    array-length v12, v5

    .line 1447
    move-object/from16 v37, v0

    .line 1448
    .line 1449
    add-int v0, v12, v36

    .line 1450
    .line 1451
    new-array v0, v0, [I

    .line 1452
    .line 1453
    move/from16 v38, v4

    .line 1454
    .line 1455
    const/4 v4, 0x0

    .line 1456
    :goto_2b
    if-ge v4, v12, :cond_35

    .line 1457
    .line 1458
    move/from16 v39, v4

    .line 1459
    .line 1460
    aget v4, v5, v39

    .line 1461
    .line 1462
    invoke-virtual {v10, v4, v7}, Lgh/a;->a(II)I

    .line 1463
    .line 1464
    .line 1465
    move-result v4

    .line 1466
    aput v4, v0, v39

    .line 1467
    .line 1468
    const/16 v18, 0x1

    .line 1469
    .line 1470
    add-int/lit8 v4, v39, 0x1

    .line 1471
    .line 1472
    goto :goto_2b

    .line 1473
    :cond_35
    const/16 v18, 0x1

    .line 1474
    .line 1475
    new-instance v4, Lgh/b;

    .line 1476
    .line 1477
    invoke-direct {v4, v10, v0}, Lgh/b;-><init>(Lgh/a;[I)V

    .line 1478
    .line 1479
    .line 1480
    move-object v10, v4

    .line 1481
    :goto_2c
    if-ltz v36, :cond_37

    .line 1482
    .line 1483
    if-nez v7, :cond_36

    .line 1484
    .line 1485
    move-object/from16 v4, v32

    .line 1486
    .line 1487
    goto :goto_2d

    .line 1488
    :cond_36
    add-int/lit8 v0, v36, 0x1

    .line 1489
    .line 1490
    new-array v0, v0, [I

    .line 1491
    .line 1492
    const/4 v12, 0x0

    .line 1493
    aput v7, v0, v12

    .line 1494
    .line 1495
    new-instance v4, Lgh/b;

    .line 1496
    .line 1497
    invoke-direct {v4, v14, v0}, Lgh/b;-><init>(Lgh/a;[I)V

    .line 1498
    .line 1499
    .line 1500
    :goto_2d
    invoke-virtual {v8, v4}, Lgh/b;->a(Lgh/b;)Lgh/b;

    .line 1501
    .line 1502
    .line 1503
    move-result-object v8

    .line 1504
    invoke-virtual {v1, v10}, Lgh/b;->a(Lgh/b;)Lgh/b;

    .line 1505
    .line 1506
    .line 1507
    move-result-object v1

    .line 1508
    move-object/from16 v7, v32

    .line 1509
    .line 1510
    move-object/from16 v0, v37

    .line 1511
    .line 1512
    move/from16 v4, v38

    .line 1513
    .line 1514
    goto/16 :goto_2a

    .line 1515
    .line 1516
    :cond_37
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 1517
    .line 1518
    invoke-direct {v0}, Ljava/lang/IllegalArgumentException;-><init>()V

    .line 1519
    .line 1520
    .line 1521
    throw v0

    .line 1522
    :cond_38
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 1523
    .line 1524
    invoke-direct {v0}, Ljava/lang/IllegalArgumentException;-><init>()V

    .line 1525
    .line 1526
    .line 1527
    throw v0

    .line 1528
    :cond_39
    filled-new-array {v8, v1}, [Lgh/b;

    .line 1529
    .line 1530
    .line 1531
    move-result-object v0

    .line 1532
    const/16 v18, 0x1

    .line 1533
    .line 1534
    aget-object v0, v0, v18

    .line 1535
    .line 1536
    iget-object v0, v0, Lgh/b;->b:[I

    .line 1537
    .line 1538
    array-length v1, v0

    .line 1539
    sub-int v1, v2, v1

    .line 1540
    .line 1541
    const/4 v4, 0x0

    .line 1542
    :goto_2e
    if-ge v4, v1, :cond_3a

    .line 1543
    .line 1544
    add-int v5, v31, v4

    .line 1545
    .line 1546
    const/4 v12, 0x0

    .line 1547
    aput v12, v13, v5

    .line 1548
    .line 1549
    add-int/lit8 v4, v4, 0x1

    .line 1550
    .line 1551
    const/16 v18, 0x1

    .line 1552
    .line 1553
    goto :goto_2e

    .line 1554
    :cond_3a
    const/4 v12, 0x0

    .line 1555
    add-int v1, v31, v1

    .line 1556
    .line 1557
    array-length v4, v0

    .line 1558
    invoke-static {v0, v12, v13, v1, v4}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 1559
    .line 1560
    .line 1561
    new-array v0, v2, [B

    .line 1562
    .line 1563
    const/4 v1, 0x0

    .line 1564
    :goto_2f
    if-ge v1, v2, :cond_3b

    .line 1565
    .line 1566
    add-int v4, v11, v1

    .line 1567
    .line 1568
    aget v4, v13, v4

    .line 1569
    .line 1570
    int-to-byte v4, v4

    .line 1571
    aput-byte v4, v0, v1

    .line 1572
    .line 1573
    const/16 v18, 0x1

    .line 1574
    .line 1575
    add-int/lit8 v1, v1, 0x1

    .line 1576
    .line 1577
    goto :goto_2f

    .line 1578
    :cond_3b
    const/16 v18, 0x1

    .line 1579
    .line 1580
    new-instance v1, Ljh/a;

    .line 1581
    .line 1582
    invoke-direct {v1, v3, v0}, Ljh/a;-><init>([B[B)V

    .line 1583
    .line 1584
    .line 1585
    invoke-virtual {v6, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 1586
    .line 1587
    .line 1588
    invoke-static {v15, v11}, Ljava/lang/Math;->max(II)I

    .line 1589
    .line 1590
    .line 1591
    move-result v15

    .line 1592
    invoke-static {v9, v2}, Ljava/lang/Math;->max(II)I

    .line 1593
    .line 1594
    .line 1595
    move-result v9

    .line 1596
    const/4 v12, 0x0

    .line 1597
    aget v0, v25, v12

    .line 1598
    .line 1599
    add-int v12, v35, v0

    .line 1600
    .line 1601
    add-int/lit8 v10, v27, 0x1

    .line 1602
    .line 1603
    move-object/from16 v4, p4

    .line 1604
    .line 1605
    move/from16 v11, v24

    .line 1606
    .line 1607
    move/from16 v13, v26

    .line 1608
    .line 1609
    move-object/from16 v0, v28

    .line 1610
    .line 1611
    move-object/from16 v5, v29

    .line 1612
    .line 1613
    move-object/from16 v1, v30

    .line 1614
    .line 1615
    move/from16 v7, v33

    .line 1616
    .line 1617
    move/from16 v8, v34

    .line 1618
    .line 1619
    const/16 v17, 0x2

    .line 1620
    .line 1621
    const/16 v18, 0x1

    .line 1622
    .line 1623
    goto/16 :goto_1a

    .line 1624
    .line 1625
    :cond_3c
    new-instance v0, Ljava/lang/ArithmeticException;

    .line 1626
    .line 1627
    invoke-direct {v0}, Ljava/lang/ArithmeticException;-><init>()V

    .line 1628
    .line 1629
    .line 1630
    throw v0

    .line 1631
    :cond_3d
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 1632
    .line 1633
    const-string v1, "Divide by 0"

    .line 1634
    .line 1635
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 1636
    .line 1637
    .line 1638
    throw v0

    .line 1639
    :cond_3e
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 1640
    .line 1641
    invoke-direct {v0, v4}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 1642
    .line 1643
    .line 1644
    throw v0

    .line 1645
    :cond_3f
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 1646
    .line 1647
    invoke-direct {v0}, Ljava/lang/IllegalArgumentException;-><init>()V

    .line 1648
    .line 1649
    .line 1650
    throw v0

    .line 1651
    :cond_40
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 1652
    .line 1653
    invoke-direct {v0}, Ljava/lang/IllegalArgumentException;-><init>()V

    .line 1654
    .line 1655
    .line 1656
    throw v0

    .line 1657
    :cond_41
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 1658
    .line 1659
    const-string v1, "No data bytes provided"

    .line 1660
    .line 1661
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 1662
    .line 1663
    .line 1664
    throw v0

    .line 1665
    :cond_42
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 1666
    .line 1667
    const-string v1, "No error correction bytes"

    .line 1668
    .line 1669
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 1670
    .line 1671
    .line 1672
    throw v0

    .line 1673
    :cond_43
    new-instance v0, LE8/i;

    .line 1674
    .line 1675
    const-string v1, "Total bytes mismatch"

    .line 1676
    .line 1677
    invoke-direct {v0, v1}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 1678
    .line 1679
    .line 1680
    throw v0

    .line 1681
    :cond_44
    new-instance v0, LE8/i;

    .line 1682
    .line 1683
    const-string v1, "RS blocks mismatch"

    .line 1684
    .line 1685
    invoke-direct {v0, v1}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 1686
    .line 1687
    .line 1688
    throw v0

    .line 1689
    :cond_45
    new-instance v0, LE8/i;

    .line 1690
    .line 1691
    const-string v1, "EC bytes mismatch"

    .line 1692
    .line 1693
    invoke-direct {v0, v1}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 1694
    .line 1695
    .line 1696
    throw v0

    .line 1697
    :cond_46
    new-instance v0, LE8/i;

    .line 1698
    .line 1699
    const-string v1, "Block ID too large"

    .line 1700
    .line 1701
    invoke-direct {v0, v1}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 1702
    .line 1703
    .line 1704
    throw v0

    .line 1705
    :cond_47
    move-object/from16 v28, v0

    .line 1706
    .line 1707
    move-object/from16 v30, v1

    .line 1708
    .line 1709
    move/from16 v33, v7

    .line 1710
    .line 1711
    move v7, v8

    .line 1712
    move/from16 v24, v11

    .line 1713
    .line 1714
    const/16 p0, 0x11

    .line 1715
    .line 1716
    if-ne v7, v12, :cond_7b

    .line 1717
    .line 1718
    new-instance v0, Lfh/a;

    .line 1719
    .line 1720
    invoke-direct {v0}, Lfh/a;-><init>()V

    .line 1721
    .line 1722
    .line 1723
    const/4 v13, 0x0

    .line 1724
    :goto_30
    if-ge v13, v15, :cond_4a

    .line 1725
    .line 1726
    invoke-virtual {v6}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 1727
    .line 1728
    .line 1729
    move-result-object v1

    .line 1730
    :cond_48
    :goto_31
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 1731
    .line 1732
    .line 1733
    move-result v2

    .line 1734
    if-eqz v2, :cond_49

    .line 1735
    .line 1736
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 1737
    .line 1738
    .line 1739
    move-result-object v2

    .line 1740
    check-cast v2, Ljh/a;

    .line 1741
    .line 1742
    iget-object v2, v2, Ljh/a;->a:[B

    .line 1743
    .line 1744
    array-length v3, v2

    .line 1745
    if-ge v13, v3, :cond_48

    .line 1746
    .line 1747
    aget-byte v2, v2, v13

    .line 1748
    .line 1749
    const/16 v14, 0x8

    .line 1750
    .line 1751
    invoke-virtual {v0, v2, v14}, Lfh/a;->b(II)V

    .line 1752
    .line 1753
    .line 1754
    goto :goto_31

    .line 1755
    :cond_49
    const/16 v18, 0x1

    .line 1756
    .line 1757
    add-int/lit8 v13, v13, 0x1

    .line 1758
    .line 1759
    goto :goto_30

    .line 1760
    :cond_4a
    const/4 v13, 0x0

    .line 1761
    :goto_32
    if-ge v13, v9, :cond_4d

    .line 1762
    .line 1763
    invoke-virtual {v6}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 1764
    .line 1765
    .line 1766
    move-result-object v1

    .line 1767
    :cond_4b
    :goto_33
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 1768
    .line 1769
    .line 1770
    move-result v2

    .line 1771
    if-eqz v2, :cond_4c

    .line 1772
    .line 1773
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 1774
    .line 1775
    .line 1776
    move-result-object v2

    .line 1777
    check-cast v2, Ljh/a;

    .line 1778
    .line 1779
    iget-object v2, v2, Ljh/a;->b:[B

    .line 1780
    .line 1781
    array-length v3, v2

    .line 1782
    if-ge v13, v3, :cond_4b

    .line 1783
    .line 1784
    aget-byte v2, v2, v13

    .line 1785
    .line 1786
    const/16 v14, 0x8

    .line 1787
    .line 1788
    invoke-virtual {v0, v2, v14}, Lfh/a;->b(II)V

    .line 1789
    .line 1790
    .line 1791
    goto :goto_33

    .line 1792
    :cond_4c
    const/16 v18, 0x1

    .line 1793
    .line 1794
    add-int/lit8 v13, v13, 0x1

    .line 1795
    .line 1796
    goto :goto_32

    .line 1797
    :cond_4d
    invoke-virtual {v0}, Lfh/a;->f()I

    .line 1798
    .line 1799
    .line 1800
    move-result v1

    .line 1801
    move/from16 v2, v33

    .line 1802
    .line 1803
    if-ne v2, v1, :cond_7a

    .line 1804
    .line 1805
    move-object/from16 v12, v28

    .line 1806
    .line 1807
    iget v1, v12, Lih/c;->a:I

    .line 1808
    .line 1809
    mul-int/lit8 v1, v1, 0x4

    .line 1810
    .line 1811
    add-int/lit8 v1, v1, 0x11

    .line 1812
    .line 1813
    new-instance v2, Ljh/b;

    .line 1814
    .line 1815
    invoke-direct {v2, v1, v1}, Ljh/b;-><init>(II)V

    .line 1816
    .line 1817
    .line 1818
    sget-object v1, Leh/b;->QR_MASK_PATTERN:Leh/b;

    .line 1819
    .line 1820
    move-object/from16 v4, p4

    .line 1821
    .line 1822
    invoke-virtual {v4, v1}, Ljava/util/EnumMap;->containsKey(Ljava/lang/Object;)Z

    .line 1823
    .line 1824
    .line 1825
    move-result v3

    .line 1826
    if-eqz v3, :cond_4f

    .line 1827
    .line 1828
    invoke-virtual {v4, v1}, Ljava/util/EnumMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 1829
    .line 1830
    .line 1831
    move-result-object v1

    .line 1832
    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 1833
    .line 1834
    .line 1835
    move-result-object v1

    .line 1836
    invoke-static {v1}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 1837
    .line 1838
    .line 1839
    move-result v10

    .line 1840
    if-ltz v10, :cond_4e

    .line 1841
    .line 1842
    const/16 v14, 0x8

    .line 1843
    .line 1844
    if-ge v10, v14, :cond_4e

    .line 1845
    .line 1846
    const/4 v1, 0x1

    .line 1847
    goto :goto_34

    .line 1848
    :cond_4e
    const/4 v1, 0x0

    .line 1849
    :goto_34
    if-eqz v1, :cond_4f

    .line 1850
    .line 1851
    goto :goto_35

    .line 1852
    :cond_4f
    const/4 v10, -0x1

    .line 1853
    :goto_35
    iget v1, v2, Ljh/b;->b:I

    .line 1854
    .line 1855
    iget v3, v2, Ljh/b;->c:I

    .line 1856
    .line 1857
    const/4 v6, -0x1

    .line 1858
    if-ne v10, v6, :cond_70

    .line 1859
    .line 1860
    move v10, v6

    .line 1861
    move/from16 v4, v19

    .line 1862
    .line 1863
    const/4 v13, 0x0

    .line 1864
    :goto_36
    const/16 v15, 0x8

    .line 1865
    .line 1866
    if-ge v13, v15, :cond_70

    .line 1867
    .line 1868
    move-object/from16 v9, v30

    .line 1869
    .line 1870
    invoke-static {v0, v9, v12, v13, v2}, Ljh/d;->a(Lfh/a;Lih/a;Lih/c;ILjh/b;)V

    .line 1871
    .line 1872
    .line 1873
    const/4 v14, 0x1

    .line 1874
    invoke-static {v2, v14}, LO1/q;->f(Ljh/b;Z)I

    .line 1875
    .line 1876
    .line 1877
    move-result v5

    .line 1878
    const/4 v11, 0x0

    .line 1879
    invoke-static {v2, v11}, LO1/q;->f(Ljh/b;Z)I

    .line 1880
    .line 1881
    .line 1882
    move-result v6

    .line 1883
    add-int/2addr v6, v5

    .line 1884
    move v5, v11

    .line 1885
    move v7, v5

    .line 1886
    :goto_37
    add-int/lit8 v8, v3, -0x1

    .line 1887
    .line 1888
    iget-object v11, v2, Ljh/b;->a:[[B

    .line 1889
    .line 1890
    if-ge v5, v8, :cond_52

    .line 1891
    .line 1892
    aget-object v8, v11, v5

    .line 1893
    .line 1894
    move/from16 v18, v14

    .line 1895
    .line 1896
    const/4 v14, 0x0

    .line 1897
    :goto_38
    add-int/lit8 v15, v1, -0x1

    .line 1898
    .line 1899
    if-ge v14, v15, :cond_51

    .line 1900
    .line 1901
    aget-byte v15, v8, v14

    .line 1902
    .line 1903
    add-int/lit8 v19, v14, 0x1

    .line 1904
    .line 1905
    move/from16 v22, v5

    .line 1906
    .line 1907
    aget-byte v5, v8, v19

    .line 1908
    .line 1909
    if-ne v15, v5, :cond_50

    .line 1910
    .line 1911
    add-int/lit8 v5, v22, 0x1

    .line 1912
    .line 1913
    aget-object v5, v11, v5

    .line 1914
    .line 1915
    aget-byte v14, v5, v14

    .line 1916
    .line 1917
    if-ne v15, v14, :cond_50

    .line 1918
    .line 1919
    aget-byte v5, v5, v19

    .line 1920
    .line 1921
    if-ne v15, v5, :cond_50

    .line 1922
    .line 1923
    add-int/lit8 v7, v7, 0x1

    .line 1924
    .line 1925
    :cond_50
    move/from16 v14, v19

    .line 1926
    .line 1927
    move/from16 v5, v22

    .line 1928
    .line 1929
    goto :goto_38

    .line 1930
    :cond_51
    move/from16 v22, v5

    .line 1931
    .line 1932
    add-int/lit8 v5, v22, 0x1

    .line 1933
    .line 1934
    const/4 v11, 0x0

    .line 1935
    const/4 v14, 0x1

    .line 1936
    const/16 v15, 0x8

    .line 1937
    .line 1938
    goto :goto_37

    .line 1939
    :cond_52
    mul-int/lit8 v7, v7, 0x3

    .line 1940
    .line 1941
    add-int/2addr v7, v6

    .line 1942
    const/4 v5, 0x0

    .line 1943
    const/4 v6, 0x0

    .line 1944
    :goto_39
    if-ge v5, v3, :cond_6b

    .line 1945
    .line 1946
    const/4 v8, 0x0

    .line 1947
    :goto_3a
    if-ge v8, v1, :cond_6a

    .line 1948
    .line 1949
    aget-object v14, v11, v5

    .line 1950
    .line 1951
    add-int/lit8 v15, v8, 0x6

    .line 1952
    .line 1953
    move/from16 p0, v6

    .line 1954
    .line 1955
    if-ge v15, v1, :cond_5c

    .line 1956
    .line 1957
    aget-byte v6, v14, v8

    .line 1958
    .line 1959
    move/from16 p4, v7

    .line 1960
    .line 1961
    const/4 v7, 0x1

    .line 1962
    if-ne v6, v7, :cond_5d

    .line 1963
    .line 1964
    add-int/lit8 v6, v8, 0x1

    .line 1965
    .line 1966
    aget-byte v6, v14, v6

    .line 1967
    .line 1968
    if-nez v6, :cond_5d

    .line 1969
    .line 1970
    const/16 v17, 0x2

    .line 1971
    .line 1972
    add-int/lit8 v6, v8, 0x2

    .line 1973
    .line 1974
    aget-byte v6, v14, v6

    .line 1975
    .line 1976
    if-ne v6, v7, :cond_5d

    .line 1977
    .line 1978
    add-int/lit8 v6, v8, 0x3

    .line 1979
    .line 1980
    aget-byte v6, v14, v6

    .line 1981
    .line 1982
    if-ne v6, v7, :cond_5d

    .line 1983
    .line 1984
    add-int/lit8 v6, v8, 0x4

    .line 1985
    .line 1986
    aget-byte v6, v14, v6

    .line 1987
    .line 1988
    if-ne v6, v7, :cond_5d

    .line 1989
    .line 1990
    add-int/lit8 v6, v8, 0x5

    .line 1991
    .line 1992
    aget-byte v6, v14, v6

    .line 1993
    .line 1994
    if-nez v6, :cond_5d

    .line 1995
    .line 1996
    aget-byte v6, v14, v15

    .line 1997
    .line 1998
    if-ne v6, v7, :cond_5d

    .line 1999
    .line 2000
    add-int/lit8 v6, v8, -0x4

    .line 2001
    .line 2002
    if-ltz v6, :cond_56

    .line 2003
    .line 2004
    array-length v15, v14

    .line 2005
    if-ge v15, v8, :cond_53

    .line 2006
    .line 2007
    goto :goto_3c

    .line 2008
    :cond_53
    :goto_3b
    if-ge v6, v8, :cond_55

    .line 2009
    .line 2010
    aget-byte v15, v14, v6

    .line 2011
    .line 2012
    if-ne v15, v7, :cond_54

    .line 2013
    .line 2014
    goto :goto_3c

    .line 2015
    :cond_54
    add-int/2addr v6, v7

    .line 2016
    goto :goto_3b

    .line 2017
    :cond_55
    const/4 v6, 0x1

    .line 2018
    goto :goto_3d

    .line 2019
    :cond_56
    :goto_3c
    const/4 v6, 0x0

    .line 2020
    :goto_3d
    if-nez v6, :cond_5b

    .line 2021
    .line 2022
    add-int/lit8 v6, v8, 0x7

    .line 2023
    .line 2024
    add-int/lit8 v7, v8, 0xb

    .line 2025
    .line 2026
    if-ltz v6, :cond_57

    .line 2027
    .line 2028
    array-length v15, v14

    .line 2029
    if-ge v15, v7, :cond_58

    .line 2030
    .line 2031
    :cond_57
    const/4 v6, 0x1

    .line 2032
    goto :goto_3f

    .line 2033
    :cond_58
    :goto_3e
    if-ge v6, v7, :cond_5a

    .line 2034
    .line 2035
    aget-byte v15, v14, v6

    .line 2036
    .line 2037
    move/from16 v19, v6

    .line 2038
    .line 2039
    const/4 v6, 0x1

    .line 2040
    if-ne v15, v6, :cond_59

    .line 2041
    .line 2042
    goto :goto_3f

    .line 2043
    :cond_59
    add-int/lit8 v15, v19, 0x1

    .line 2044
    .line 2045
    move v6, v15

    .line 2046
    goto :goto_3e

    .line 2047
    :cond_5a
    const/4 v6, 0x1

    .line 2048
    move/from16 v18, v6

    .line 2049
    .line 2050
    goto :goto_40

    .line 2051
    :goto_3f
    const/16 v18, 0x0

    .line 2052
    .line 2053
    :goto_40
    if-eqz v18, :cond_5d

    .line 2054
    .line 2055
    goto :goto_41

    .line 2056
    :cond_5b
    const/4 v6, 0x1

    .line 2057
    :goto_41
    add-int/lit8 v7, p0, 0x1

    .line 2058
    .line 2059
    move v6, v7

    .line 2060
    goto :goto_42

    .line 2061
    :cond_5c
    move/from16 p4, v7

    .line 2062
    .line 2063
    :cond_5d
    move/from16 v6, p0

    .line 2064
    .line 2065
    :goto_42
    add-int/lit8 v7, v5, 0x6

    .line 2066
    .line 2067
    if-ge v7, v3, :cond_68

    .line 2068
    .line 2069
    aget-object v14, v11, v5

    .line 2070
    .line 2071
    aget-byte v14, v14, v8

    .line 2072
    .line 2073
    const/4 v15, 0x1

    .line 2074
    if-ne v14, v15, :cond_67

    .line 2075
    .line 2076
    add-int/lit8 v14, v5, 0x1

    .line 2077
    .line 2078
    aget-object v14, v11, v14

    .line 2079
    .line 2080
    aget-byte v14, v14, v8

    .line 2081
    .line 2082
    if-nez v14, :cond_67

    .line 2083
    .line 2084
    const/16 v17, 0x2

    .line 2085
    .line 2086
    add-int/lit8 v14, v5, 0x2

    .line 2087
    .line 2088
    aget-object v14, v11, v14

    .line 2089
    .line 2090
    aget-byte v14, v14, v8

    .line 2091
    .line 2092
    if-ne v14, v15, :cond_67

    .line 2093
    .line 2094
    add-int/lit8 v14, v5, 0x3

    .line 2095
    .line 2096
    aget-object v14, v11, v14

    .line 2097
    .line 2098
    aget-byte v14, v14, v8

    .line 2099
    .line 2100
    if-ne v14, v15, :cond_67

    .line 2101
    .line 2102
    add-int/lit8 v14, v5, 0x4

    .line 2103
    .line 2104
    aget-object v14, v11, v14

    .line 2105
    .line 2106
    aget-byte v14, v14, v8

    .line 2107
    .line 2108
    if-ne v14, v15, :cond_67

    .line 2109
    .line 2110
    add-int/lit8 v14, v5, 0x5

    .line 2111
    .line 2112
    aget-object v14, v11, v14

    .line 2113
    .line 2114
    aget-byte v14, v14, v8

    .line 2115
    .line 2116
    if-nez v14, :cond_67

    .line 2117
    .line 2118
    aget-object v7, v11, v7

    .line 2119
    .line 2120
    aget-byte v7, v7, v8

    .line 2121
    .line 2122
    if-ne v7, v15, :cond_67

    .line 2123
    .line 2124
    add-int/lit8 v7, v5, -0x4

    .line 2125
    .line 2126
    if-ltz v7, :cond_5f

    .line 2127
    .line 2128
    array-length v14, v11

    .line 2129
    if-ge v14, v5, :cond_5e

    .line 2130
    .line 2131
    goto :goto_44

    .line 2132
    :cond_5e
    :goto_43
    if-ge v7, v5, :cond_61

    .line 2133
    .line 2134
    aget-object v14, v11, v7

    .line 2135
    .line 2136
    aget-byte v14, v14, v8

    .line 2137
    .line 2138
    if-ne v14, v15, :cond_60

    .line 2139
    .line 2140
    :cond_5f
    :goto_44
    const/4 v7, 0x0

    .line 2141
    goto :goto_45

    .line 2142
    :cond_60
    add-int/2addr v7, v15

    .line 2143
    goto :goto_43

    .line 2144
    :cond_61
    const/4 v7, 0x1

    .line 2145
    :goto_45
    if-nez v7, :cond_66

    .line 2146
    .line 2147
    add-int/lit8 v7, v5, 0x7

    .line 2148
    .line 2149
    add-int/lit8 v14, v5, 0xb

    .line 2150
    .line 2151
    if-ltz v7, :cond_62

    .line 2152
    .line 2153
    array-length v15, v11

    .line 2154
    if-ge v15, v14, :cond_63

    .line 2155
    .line 2156
    :cond_62
    move/from16 v19, v5

    .line 2157
    .line 2158
    const/4 v5, 0x1

    .line 2159
    goto :goto_47

    .line 2160
    :cond_63
    :goto_46
    if-ge v7, v14, :cond_65

    .line 2161
    .line 2162
    aget-object v15, v11, v7

    .line 2163
    .line 2164
    aget-byte v15, v15, v8

    .line 2165
    .line 2166
    move/from16 v19, v5

    .line 2167
    .line 2168
    const/4 v5, 0x1

    .line 2169
    if-ne v15, v5, :cond_64

    .line 2170
    .line 2171
    :goto_47
    const/16 v18, 0x0

    .line 2172
    .line 2173
    goto :goto_48

    .line 2174
    :cond_64
    add-int/2addr v7, v5

    .line 2175
    move/from16 v5, v19

    .line 2176
    .line 2177
    goto :goto_46

    .line 2178
    :cond_65
    move/from16 v19, v5

    .line 2179
    .line 2180
    const/4 v5, 0x1

    .line 2181
    move/from16 v18, v5

    .line 2182
    .line 2183
    :goto_48
    if-eqz v18, :cond_69

    .line 2184
    .line 2185
    goto :goto_49

    .line 2186
    :cond_66
    move/from16 v19, v5

    .line 2187
    .line 2188
    const/4 v5, 0x1

    .line 2189
    :goto_49
    add-int/2addr v6, v5

    .line 2190
    goto :goto_4a

    .line 2191
    :cond_67
    move/from16 v19, v5

    .line 2192
    .line 2193
    move v5, v15

    .line 2194
    goto :goto_4a

    .line 2195
    :cond_68
    move/from16 v19, v5

    .line 2196
    .line 2197
    const/4 v5, 0x1

    .line 2198
    :cond_69
    :goto_4a
    add-int/2addr v8, v5

    .line 2199
    move/from16 v7, p4

    .line 2200
    .line 2201
    move/from16 v5, v19

    .line 2202
    .line 2203
    goto/16 :goto_3a

    .line 2204
    .line 2205
    :cond_6a
    move/from16 v19, v5

    .line 2206
    .line 2207
    move/from16 p0, v6

    .line 2208
    .line 2209
    move/from16 p4, v7

    .line 2210
    .line 2211
    const/4 v5, 0x1

    .line 2212
    add-int/lit8 v6, v19, 0x1

    .line 2213
    .line 2214
    move v5, v6

    .line 2215
    move/from16 v6, p0

    .line 2216
    .line 2217
    goto/16 :goto_39

    .line 2218
    .line 2219
    :cond_6b
    move/from16 p4, v7

    .line 2220
    .line 2221
    const/16 v21, 0x28

    .line 2222
    .line 2223
    mul-int/lit8 v6, v6, 0x28

    .line 2224
    .line 2225
    add-int v6, v6, p4

    .line 2226
    .line 2227
    const/4 v5, 0x0

    .line 2228
    const/4 v7, 0x0

    .line 2229
    :goto_4b
    if-ge v5, v3, :cond_6e

    .line 2230
    .line 2231
    aget-object v8, v11, v5

    .line 2232
    .line 2233
    const/4 v14, 0x0

    .line 2234
    :goto_4c
    if-ge v14, v1, :cond_6d

    .line 2235
    .line 2236
    aget-byte v15, v8, v14

    .line 2237
    .line 2238
    move/from16 v19, v5

    .line 2239
    .line 2240
    const/4 v5, 0x1

    .line 2241
    if-ne v15, v5, :cond_6c

    .line 2242
    .line 2243
    add-int/2addr v7, v5

    .line 2244
    :cond_6c
    add-int/2addr v14, v5

    .line 2245
    move/from16 v5, v19

    .line 2246
    .line 2247
    goto :goto_4c

    .line 2248
    :cond_6d
    move/from16 v19, v5

    .line 2249
    .line 2250
    const/4 v5, 0x1

    .line 2251
    add-int/lit8 v8, v19, 0x1

    .line 2252
    .line 2253
    move v5, v8

    .line 2254
    goto :goto_4b

    .line 2255
    :cond_6e
    mul-int v5, v3, v1

    .line 2256
    .line 2257
    const/16 v17, 0x2

    .line 2258
    .line 2259
    mul-int/lit8 v7, v7, 0x2

    .line 2260
    .line 2261
    sub-int/2addr v7, v5

    .line 2262
    invoke-static {v7}, Ljava/lang/Math;->abs(I)I

    .line 2263
    .line 2264
    .line 2265
    move-result v7

    .line 2266
    mul-int/lit8 v7, v7, 0xa

    .line 2267
    .line 2268
    div-int/2addr v7, v5

    .line 2269
    mul-int/lit8 v7, v7, 0xa

    .line 2270
    .line 2271
    add-int/2addr v7, v6

    .line 2272
    if-ge v7, v4, :cond_6f

    .line 2273
    .line 2274
    move v4, v7

    .line 2275
    move v10, v13

    .line 2276
    :cond_6f
    const/16 v18, 0x1

    .line 2277
    .line 2278
    add-int/lit8 v13, v13, 0x1

    .line 2279
    .line 2280
    move-object/from16 v30, v9

    .line 2281
    .line 2282
    goto/16 :goto_36

    .line 2283
    .line 2284
    :cond_70
    move-object/from16 v9, v30

    .line 2285
    .line 2286
    invoke-static {v0, v9, v12, v10, v2}, Ljh/d;->a(Lfh/a;Lih/a;Lih/c;ILjh/b;)V

    .line 2287
    .line 2288
    .line 2289
    const/16 v17, 0x2

    .line 2290
    .line 2291
    mul-int/lit8 v11, v24, 0x2

    .line 2292
    .line 2293
    add-int v0, v1, v11

    .line 2294
    .line 2295
    add-int/2addr v11, v3

    .line 2296
    move/from16 v15, p2

    .line 2297
    .line 2298
    invoke-static {v15, v0}, Ljava/lang/Math;->max(II)I

    .line 2299
    .line 2300
    .line 2301
    move-result v4

    .line 2302
    move/from16 v5, p3

    .line 2303
    .line 2304
    invoke-static {v5, v11}, Ljava/lang/Math;->max(II)I

    .line 2305
    .line 2306
    .line 2307
    move-result v5

    .line 2308
    div-int v0, v4, v0

    .line 2309
    .line 2310
    div-int v6, v5, v11

    .line 2311
    .line 2312
    invoke-static {v0, v6}, Ljava/lang/Math;->min(II)I

    .line 2313
    .line 2314
    .line 2315
    move-result v0

    .line 2316
    mul-int v6, v1, v0

    .line 2317
    .line 2318
    sub-int v6, v4, v6

    .line 2319
    .line 2320
    div-int/lit8 v6, v6, 0x2

    .line 2321
    .line 2322
    mul-int v7, v3, v0

    .line 2323
    .line 2324
    sub-int v7, v5, v7

    .line 2325
    .line 2326
    div-int/lit8 v7, v7, 0x2

    .line 2327
    .line 2328
    new-instance v8, Lfh/b;

    .line 2329
    .line 2330
    invoke-direct {v8}, Ljava/lang/Object;-><init>()V

    .line 2331
    .line 2332
    .line 2333
    const/4 v14, 0x1

    .line 2334
    if-lt v4, v14, :cond_79

    .line 2335
    .line 2336
    if-lt v5, v14, :cond_79

    .line 2337
    .line 2338
    iput v4, v8, Lfh/b;->a:I

    .line 2339
    .line 2340
    iput v5, v8, Lfh/b;->b:I

    .line 2341
    .line 2342
    add-int/lit8 v4, v4, 0x1f

    .line 2343
    .line 2344
    div-int/lit8 v4, v4, 0x20

    .line 2345
    .line 2346
    iput v4, v8, Lfh/b;->c:I

    .line 2347
    .line 2348
    mul-int/2addr v4, v5

    .line 2349
    new-array v4, v4, [I

    .line 2350
    .line 2351
    iput-object v4, v8, Lfh/b;->d:[I

    .line 2352
    .line 2353
    const/4 v13, 0x0

    .line 2354
    :goto_4d
    if-ge v13, v3, :cond_78

    .line 2355
    .line 2356
    move v5, v6

    .line 2357
    const/4 v4, 0x0

    .line 2358
    :goto_4e
    if-ge v4, v1, :cond_77

    .line 2359
    .line 2360
    invoke-virtual {v2, v4, v13}, Ljh/b;->a(II)B

    .line 2361
    .line 2362
    .line 2363
    move-result v9

    .line 2364
    const/4 v14, 0x1

    .line 2365
    if-ne v9, v14, :cond_76

    .line 2366
    .line 2367
    if-ltz v7, :cond_75

    .line 2368
    .line 2369
    if-ltz v5, :cond_75

    .line 2370
    .line 2371
    if-lt v0, v14, :cond_74

    .line 2372
    .line 2373
    if-lt v0, v14, :cond_74

    .line 2374
    .line 2375
    add-int v9, v5, v0

    .line 2376
    .line 2377
    add-int v10, v7, v0

    .line 2378
    .line 2379
    iget v11, v8, Lfh/b;->b:I

    .line 2380
    .line 2381
    if-gt v10, v11, :cond_73

    .line 2382
    .line 2383
    iget v11, v8, Lfh/b;->a:I

    .line 2384
    .line 2385
    if-gt v9, v11, :cond_73

    .line 2386
    .line 2387
    move v11, v7

    .line 2388
    :goto_4f
    if-ge v11, v10, :cond_72

    .line 2389
    .line 2390
    iget v12, v8, Lfh/b;->c:I

    .line 2391
    .line 2392
    mul-int/2addr v12, v11

    .line 2393
    move v14, v5

    .line 2394
    :goto_50
    if-ge v14, v9, :cond_71

    .line 2395
    .line 2396
    div-int/lit8 v15, v14, 0x20

    .line 2397
    .line 2398
    add-int/2addr v15, v12

    .line 2399
    move/from16 p0, v0

    .line 2400
    .line 2401
    iget-object v0, v8, Lfh/b;->d:[I

    .line 2402
    .line 2403
    aget v16, v0, v15

    .line 2404
    .line 2405
    and-int/lit8 v17, v14, 0x1f

    .line 2406
    .line 2407
    const/16 v18, 0x1

    .line 2408
    .line 2409
    shl-int v17, v18, v17

    .line 2410
    .line 2411
    or-int v16, v16, v17

    .line 2412
    .line 2413
    aput v16, v0, v15

    .line 2414
    .line 2415
    add-int/lit8 v14, v14, 0x1

    .line 2416
    .line 2417
    move/from16 v0, p0

    .line 2418
    .line 2419
    goto :goto_50

    .line 2420
    :cond_71
    move/from16 p0, v0

    .line 2421
    .line 2422
    const/16 v18, 0x1

    .line 2423
    .line 2424
    add-int/lit8 v11, v11, 0x1

    .line 2425
    .line 2426
    goto :goto_4f

    .line 2427
    :cond_72
    const/16 v18, 0x1

    .line 2428
    .line 2429
    :goto_51
    move/from16 p0, v0

    .line 2430
    .line 2431
    goto :goto_52

    .line 2432
    :cond_73
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 2433
    .line 2434
    const-string v1, "The region must fit inside the matrix"

    .line 2435
    .line 2436
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 2437
    .line 2438
    .line 2439
    throw v0

    .line 2440
    :cond_74
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 2441
    .line 2442
    const-string v1, "Height and width must be at least 1"

    .line 2443
    .line 2444
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 2445
    .line 2446
    .line 2447
    throw v0

    .line 2448
    :cond_75
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 2449
    .line 2450
    const-string v1, "Left and top must be nonnegative"

    .line 2451
    .line 2452
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 2453
    .line 2454
    .line 2455
    throw v0

    .line 2456
    :cond_76
    move/from16 v18, v14

    .line 2457
    .line 2458
    goto :goto_51

    .line 2459
    :goto_52
    add-int/lit8 v4, v4, 0x1

    .line 2460
    .line 2461
    add-int v5, v5, p0

    .line 2462
    .line 2463
    move/from16 v0, p0

    .line 2464
    .line 2465
    goto :goto_4e

    .line 2466
    :cond_77
    move/from16 p0, v0

    .line 2467
    .line 2468
    const/16 v18, 0x1

    .line 2469
    .line 2470
    add-int/lit8 v13, v13, 0x1

    .line 2471
    .line 2472
    add-int v7, v7, p0

    .line 2473
    .line 2474
    goto :goto_4d

    .line 2475
    :cond_78
    return-object v8

    .line 2476
    :cond_79
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 2477
    .line 2478
    const-string v1, "Both dimensions must be greater than 0"

    .line 2479
    .line 2480
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 2481
    .line 2482
    .line 2483
    throw v0

    .line 2484
    :cond_7a
    new-instance v1, LE8/i;

    .line 2485
    .line 2486
    const-string v3, "Interleaving error: "

    .line 2487
    .line 2488
    const-string v4, " and "

    .line 2489
    .line 2490
    invoke-static {v2, v3, v4}, LJ3/e;->c(ILjava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 2491
    .line 2492
    .line 2493
    move-result-object v2

    .line 2494
    invoke-virtual {v0}, Lfh/a;->f()I

    .line 2495
    .line 2496
    .line 2497
    move-result v0

    .line 2498
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 2499
    .line 2500
    .line 2501
    const-string v0, " differ."

    .line 2502
    .line 2503
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 2504
    .line 2505
    .line 2506
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 2507
    .line 2508
    .line 2509
    move-result-object v0

    .line 2510
    invoke-direct {v1, v0}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 2511
    .line 2512
    .line 2513
    throw v1

    .line 2514
    :cond_7b
    new-instance v0, LE8/i;

    .line 2515
    .line 2516
    const-string v1, "Data bytes does not match offset"

    .line 2517
    .line 2518
    invoke-direct {v0, v1}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 2519
    .line 2520
    .line 2521
    throw v0

    .line 2522
    :cond_7c
    new-instance v0, LE8/i;

    .line 2523
    .line 2524
    const-string v1, "Number of bits and data bytes does not match"

    .line 2525
    .line 2526
    invoke-direct {v0, v1}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 2527
    .line 2528
    .line 2529
    throw v0

    .line 2530
    :cond_7d
    new-instance v0, LE8/i;

    .line 2531
    .line 2532
    const-string v1, "Bits size does not equal capacity"

    .line 2533
    .line 2534
    invoke-direct {v0, v1}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 2535
    .line 2536
    .line 2537
    throw v0

    .line 2538
    :cond_7e
    move-object/from16 v29, v5

    .line 2539
    .line 2540
    new-instance v0, LE8/i;

    .line 2541
    .line 2542
    new-instance v1, Ljava/lang/StringBuilder;

    .line 2543
    .line 2544
    const-string v2, "data bits cannot fit in the QR Code"

    .line 2545
    .line 2546
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 2547
    .line 2548
    .line 2549
    move-object/from16 v13, v29

    .line 2550
    .line 2551
    iget v2, v13, Lfh/a;->b:I

    .line 2552
    .line 2553
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 2554
    .line 2555
    .line 2556
    const-string v2, " > "

    .line 2557
    .line 2558
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 2559
    .line 2560
    .line 2561
    invoke-virtual {v1, v10}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 2562
    .line 2563
    .line 2564
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 2565
    .line 2566
    .line 2567
    move-result-object v1

    .line 2568
    invoke-direct {v0, v1}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 2569
    .line 2570
    .line 2571
    throw v0

    .line 2572
    :cond_7f
    new-instance v1, LE8/i;

    .line 2573
    .line 2574
    new-instance v2, Ljava/lang/StringBuilder;

    .line 2575
    .line 2576
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 2577
    .line 2578
    .line 2579
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 2580
    .line 2581
    .line 2582
    const-string v0, " is bigger than "

    .line 2583
    .line 2584
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 2585
    .line 2586
    .line 2587
    const/16 v18, 0x1

    .line 2588
    .line 2589
    add-int/lit8 v6, v6, -0x1

    .line 2590
    .line 2591
    invoke-virtual {v2, v6}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 2592
    .line 2593
    .line 2594
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 2595
    .line 2596
    .line 2597
    move-result-object v0

    .line 2598
    invoke-direct {v1, v0}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 2599
    .line 2600
    .line 2601
    throw v1

    .line 2602
    :cond_80
    move/from16 v15, p2

    .line 2603
    .line 2604
    move/from16 v3, p3

    .line 2605
    .line 2606
    move/from16 v23, v9

    .line 2607
    .line 2608
    move/from16 v24, v11

    .line 2609
    .line 2610
    const/4 v6, -0x1

    .line 2611
    const/16 v21, 0x28

    .line 2612
    .line 2613
    move-object v9, v1

    .line 2614
    add-int/lit8 v12, v12, 0x1

    .line 2615
    .line 2616
    move/from16 v15, v21

    .line 2617
    .line 2618
    move/from16 v9, v23

    .line 2619
    .line 2620
    const/16 v6, 0x8

    .line 2621
    .line 2622
    goto/16 :goto_d

    .line 2623
    .line 2624
    :cond_81
    new-instance v0, LE8/i;

    .line 2625
    .line 2626
    invoke-direct {v0, v14}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 2627
    .line 2628
    .line 2629
    throw v0

    .line 2630
    :cond_82
    move/from16 v15, p2

    .line 2631
    .line 2632
    move/from16 v3, p3

    .line 2633
    .line 2634
    move/from16 v23, v9

    .line 2635
    .line 2636
    move/from16 v24, v11

    .line 2637
    .line 2638
    const/4 v6, -0x1

    .line 2639
    const/16 v21, 0x28

    .line 2640
    .line 2641
    move-object v9, v1

    .line 2642
    add-int/lit8 v13, v13, 0x1

    .line 2643
    .line 2644
    move/from16 v9, v23

    .line 2645
    .line 2646
    const/16 v6, 0x8

    .line 2647
    .line 2648
    goto/16 :goto_c

    .line 2649
    .line 2650
    :cond_83
    new-instance v0, LE8/i;

    .line 2651
    .line 2652
    invoke-direct {v0, v14}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 2653
    .line 2654
    .line 2655
    throw v0

    .line 2656
    :cond_84
    move/from16 v15, p2

    .line 2657
    .line 2658
    move/from16 v3, p3

    .line 2659
    .line 2660
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 2661
    .line 2662
    new-instance v1, Ljava/lang/StringBuilder;

    .line 2663
    .line 2664
    const-string v2, "Requested dimensions are too small: "

    .line 2665
    .line 2666
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 2667
    .line 2668
    .line 2669
    invoke-virtual {v1, v15}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 2670
    .line 2671
    .line 2672
    const/16 v2, 0x78

    .line 2673
    .line 2674
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 2675
    .line 2676
    .line 2677
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 2678
    .line 2679
    .line 2680
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 2681
    .line 2682
    .line 2683
    move-result-object v1

    .line 2684
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 2685
    .line 2686
    .line 2687
    throw v0

    .line 2688
    :cond_85
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 2689
    .line 2690
    new-instance v2, Ljava/lang/StringBuilder;

    .line 2691
    .line 2692
    const-string v3, "Can only encode QR_CODE, but got "

    .line 2693
    .line 2694
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 2695
    .line 2696
    .line 2697
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 2698
    .line 2699
    .line 2700
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 2701
    .line 2702
    .line 2703
    move-result-object v1

    .line 2704
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 2705
    .line 2706
    .line 2707
    throw v0

    .line 2708
    :cond_86
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 2709
    .line 2710
    const-string v1, "Found empty contents"

    .line 2711
    .line 2712
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 2713
    .line 2714
    .line 2715
    throw v0
.end method
