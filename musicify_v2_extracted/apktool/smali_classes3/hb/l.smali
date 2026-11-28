.class public final Lhb/l;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(Lib/d;Loi/a;Lz0/n;I)V
    .locals 40
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lib/d;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "Lz0/n;",
            "I)V"
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v2, p1

    .line 4
    .line 5
    move/from16 v14, p3

    .line 6
    .line 7
    const-string v1, "onPlayButtonClicked"

    .line 8
    .line 9
    invoke-static {v2, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    const v1, -0x39f28ac4

    .line 13
    .line 14
    .line 15
    move-object/from16 v3, p2

    .line 16
    .line 17
    invoke-interface {v3, v1}, Lz0/n;->i(I)Lz0/q;

    .line 18
    .line 19
    .line 20
    move-result-object v11

    .line 21
    invoke-virtual {v11, v0}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    if-eqz v1, :cond_0

    .line 26
    .line 27
    const/4 v1, 0x4

    .line 28
    goto :goto_0

    .line 29
    :cond_0
    const/4 v1, 0x2

    .line 30
    :goto_0
    or-int/2addr v1, v14

    .line 31
    invoke-virtual {v11, v2}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 32
    .line 33
    .line 34
    move-result v3

    .line 35
    if-eqz v3, :cond_1

    .line 36
    .line 37
    const/16 v3, 0x20

    .line 38
    .line 39
    goto :goto_1

    .line 40
    :cond_1
    const/16 v3, 0x10

    .line 41
    .line 42
    :goto_1
    or-int/2addr v1, v3

    .line 43
    and-int/lit8 v3, v1, 0x13

    .line 44
    .line 45
    const/16 v4, 0x12

    .line 46
    .line 47
    if-ne v3, v4, :cond_3

    .line 48
    .line 49
    invoke-virtual {v11}, Lz0/q;->j()Z

    .line 50
    .line 51
    .line 52
    move-result v3

    .line 53
    if-nez v3, :cond_2

    .line 54
    .line 55
    goto :goto_2

    .line 56
    :cond_2
    invoke-virtual {v11}, Lz0/q;->I()V

    .line 57
    .line 58
    .line 59
    goto/16 :goto_5

    .line 60
    .line 61
    :cond_3
    :goto_2
    sget-object v3, LRb/n;->c:Lz0/E1;

    .line 62
    .line 63
    invoke-virtual {v11, v3}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 64
    .line 65
    .line 66
    move-result-object v4

    .line 67
    check-cast v4, Lbc/l;

    .line 68
    .line 69
    iget v4, v4, Lbc/l;->F:F

    .line 70
    .line 71
    invoke-virtual {v11, v3}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 72
    .line 73
    .line 74
    move-result-object v3

    .line 75
    check-cast v3, Lbc/l;

    .line 76
    .line 77
    iget v3, v3, Lbc/l;->b:F

    .line 78
    .line 79
    sub-float v6, v4, v3

    .line 80
    .line 81
    sget-object v15, LO0/i$a;->a:LO0/i$a;

    .line 82
    .line 83
    sget v17, Lhb/k;->a:F

    .line 84
    .line 85
    const/16 v18, 0x0

    .line 86
    .line 87
    const/16 v19, 0x0

    .line 88
    .line 89
    const/16 v16, 0x0

    .line 90
    .line 91
    const/16 v20, 0xd

    .line 92
    .line 93
    invoke-static/range {v15 .. v20}, LS/O0;->j(LO0/i;FFFFI)LO0/i;

    .line 94
    .line 95
    .line 96
    move-result-object v3

    .line 97
    const/high16 v4, 0x3f800000    # 1.0f

    .line 98
    .line 99
    invoke-static {v3, v4}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 100
    .line 101
    .line 102
    move-result-object v3

    .line 103
    sget-object v5, LO0/c$a;->n:LO0/e$a;

    .line 104
    .line 105
    sget-object v7, LS/e;->c:LS/e$l;

    .line 106
    .line 107
    const/16 v8, 0x30

    .line 108
    .line 109
    invoke-static {v7, v5, v11, v8}, LS/x;->a(LS/e$m;LO0/e$a;Lz0/n;I)LS/z;

    .line 110
    .line 111
    .line 112
    move-result-object v5

    .line 113
    iget-wide v7, v11, Lz0/q;->T:J

    .line 114
    .line 115
    invoke-static {v7, v8}, Ljava/lang/Long;->hashCode(J)I

    .line 116
    .line 117
    .line 118
    move-result v7

    .line 119
    invoke-virtual {v11}, Lz0/q;->T()Lz0/J0;

    .line 120
    .line 121
    .line 122
    move-result-object v8

    .line 123
    invoke-static {v3, v11}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 124
    .line 125
    .line 126
    move-result-object v3

    .line 127
    sget-object v9, Lo1/g;->I:Lo1/g$a;

    .line 128
    .line 129
    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 130
    .line 131
    .line 132
    sget-object v9, Lo1/g$a;->b:Lo1/E$a;

    .line 133
    .line 134
    invoke-virtual {v11}, Lz0/q;->G()V

    .line 135
    .line 136
    .line 137
    iget-boolean v10, v11, Lz0/q;->S:Z

    .line 138
    .line 139
    if-eqz v10, :cond_4

    .line 140
    .line 141
    invoke-virtual {v11, v9}, Lz0/q;->H(Loi/a;)V

    .line 142
    .line 143
    .line 144
    goto :goto_3

    .line 145
    :cond_4
    invoke-virtual {v11}, Lz0/q;->r()V

    .line 146
    .line 147
    .line 148
    :goto_3
    sget-object v9, Lo1/g$a;->f:Lo1/g$a$c;

    .line 149
    .line 150
    invoke-static {v5, v9, v11}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 151
    .line 152
    .line 153
    sget-object v5, Lo1/g$a;->e:Lo1/g$a$e;

    .line 154
    .line 155
    invoke-static {v8, v5, v11}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 156
    .line 157
    .line 158
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 159
    .line 160
    .line 161
    move-result-object v5

    .line 162
    sget-object v7, Lo1/g$a;->g:Lo1/g$a$b;

    .line 163
    .line 164
    invoke-static {v11, v5, v7}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 165
    .line 166
    .line 167
    sget-object v5, Lo1/g$a;->h:Lo1/g$a$a;

    .line 168
    .line 169
    invoke-static {v11, v5}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 170
    .line 171
    .line 172
    sget-object v5, Lo1/g$a;->d:Lo1/g$a$d;

    .line 173
    .line 174
    invoke-static {v3, v5, v11}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 175
    .line 176
    .line 177
    const/4 v7, 0x0

    .line 178
    const/4 v9, 0x0

    .line 179
    const/16 v10, 0xa

    .line 180
    .line 181
    move v8, v6

    .line 182
    move-object v5, v15

    .line 183
    invoke-static/range {v5 .. v10}, LS/O0;->j(LO0/i;FFFFI)LO0/i;

    .line 184
    .line 185
    .line 186
    move-result-object v15

    .line 187
    sget-object v3, Lj7/a;->SPECIFIC_RECTANGLE:Lj7/a;

    .line 188
    .line 189
    invoke-virtual {v3}, Lj7/a;->a()Ljava/lang/String;

    .line 190
    .line 191
    .line 192
    move-result-object v21

    .line 193
    sget-object v3, LRb/n;->f:Lz0/E1;

    .line 194
    .line 195
    invoke-virtual {v11, v3}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 196
    .line 197
    .line 198
    move-result-object v3

    .line 199
    check-cast v3, Lbc/f;

    .line 200
    .line 201
    iget-object v3, v3, Lbc/f;->h:La0/g;

    .line 202
    .line 203
    const/16 v26, 0x0

    .line 204
    .line 205
    const/16 v28, 0xc00

    .line 206
    .line 207
    iget-object v7, v0, Lib/d;->a:Ljava/lang/String;

    .line 208
    .line 209
    const/16 v17, 0x0

    .line 210
    .line 211
    const/high16 v18, 0x3f800000    # 1.0f

    .line 212
    .line 213
    const/16 v20, 0x0

    .line 214
    .line 215
    iget-object v8, v0, Lib/d;->b:LV0/y;

    .line 216
    .line 217
    const/16 v23, 0x0

    .line 218
    .line 219
    const/16 v24, 0x0

    .line 220
    .line 221
    const v25, 0x7f08078a

    .line 222
    .line 223
    .line 224
    const/16 v29, 0x6

    .line 225
    .line 226
    const/16 v30, 0xb24

    .line 227
    .line 228
    move-object/from16 v19, v3

    .line 229
    .line 230
    move-object/from16 v16, v7

    .line 231
    .line 232
    move-object/from16 v22, v8

    .line 233
    .line 234
    move-object/from16 v27, v11

    .line 235
    .line 236
    invoke-static/range {v15 .. v30}, LSb/G1;->a(LO0/i;Ljava/lang/String;Landroid/graphics/Bitmap;FLV0/f0;ZLjava/lang/String;LV0/y;Ljava/lang/String;Lm1/k;ILoi/l;Lz0/n;III)V

    .line 237
    .line 238
    .line 239
    const v3, -0x71fdb69d

    .line 240
    .line 241
    .line 242
    invoke-virtual {v11, v3}, Lz0/q;->P(I)V

    .line 243
    .line 244
    .line 245
    const/4 v3, 0x3

    .line 246
    iget-object v7, v0, Lib/d;->c:Ljava/lang/String;

    .line 247
    .line 248
    if-nez v7, :cond_5

    .line 249
    .line 250
    goto :goto_4

    .line 251
    :cond_5
    sget v17, Lhb/k;->b:F

    .line 252
    .line 253
    const/16 v18, 0x0

    .line 254
    .line 255
    const/16 v19, 0x0

    .line 256
    .line 257
    const/16 v16, 0x0

    .line 258
    .line 259
    const/16 v20, 0xd

    .line 260
    .line 261
    move-object v15, v5

    .line 262
    invoke-static/range {v15 .. v20}, LS/O0;->j(LO0/i;FFFFI)LO0/i;

    .line 263
    .line 264
    .line 265
    move-result-object v16

    .line 266
    sget-object v8, LRb/n;->e:Lz0/E1;

    .line 267
    .line 268
    invoke-virtual {v11, v8}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 269
    .line 270
    .line 271
    move-result-object v8

    .line 272
    check-cast v8, Lbc/g;

    .line 273
    .line 274
    iget-object v8, v8, Lbc/g;->i:Lg8/a;

    .line 275
    .line 276
    invoke-virtual {v8, v11}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 277
    .line 278
    .line 279
    move-result-object v35

    .line 280
    sget-object v8, LRb/n;->d:Lz0/E1;

    .line 281
    .line 282
    invoke-virtual {v11, v8}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 283
    .line 284
    .line 285
    move-result-object v8

    .line 286
    check-cast v8, Lbc/a;

    .line 287
    .line 288
    iget-wide v8, v8, Lbc/a;->z:J

    .line 289
    .line 290
    new-instance v10, LK1/h;

    .line 291
    .line 292
    invoke-direct {v10, v3}, LK1/h;-><init>(I)V

    .line 293
    .line 294
    .line 295
    const/16 v34, 0x0

    .line 296
    .line 297
    const/16 v37, 0x30

    .line 298
    .line 299
    const-wide/16 v19, 0x0

    .line 300
    .line 301
    const/16 v21, 0x0

    .line 302
    .line 303
    const/16 v22, 0x0

    .line 304
    .line 305
    const/16 v23, 0x0

    .line 306
    .line 307
    const-wide/16 v24, 0x0

    .line 308
    .line 309
    const/16 v26, 0x0

    .line 310
    .line 311
    const-wide/16 v28, 0x0

    .line 312
    .line 313
    const/16 v30, 0x2

    .line 314
    .line 315
    const/16 v31, 0x0

    .line 316
    .line 317
    const/16 v32, 0x2

    .line 318
    .line 319
    const/16 v33, 0x0

    .line 320
    .line 321
    const/16 v38, 0x6180

    .line 322
    .line 323
    const v39, 0x1abf8

    .line 324
    .line 325
    .line 326
    move-object v15, v7

    .line 327
    move-wide/from16 v17, v8

    .line 328
    .line 329
    move-object/from16 v27, v10

    .line 330
    .line 331
    move-object/from16 v36, v11

    .line 332
    .line 333
    invoke-static/range {v15 .. v39}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 334
    .line 335
    .line 336
    :goto_4
    const/4 v7, 0x0

    .line 337
    invoke-virtual {v11, v7}, Lz0/q;->Y(Z)V

    .line 338
    .line 339
    .line 340
    sget v17, Lhb/k;->c:F

    .line 341
    .line 342
    const/16 v18, 0x0

    .line 343
    .line 344
    const/16 v19, 0x0

    .line 345
    .line 346
    const/16 v16, 0x0

    .line 347
    .line 348
    const/16 v20, 0xd

    .line 349
    .line 350
    move-object v15, v5

    .line 351
    invoke-static/range {v15 .. v20}, LS/O0;->j(LO0/i;FFFFI)LO0/i;

    .line 352
    .line 353
    .line 354
    move-result-object v16

    .line 355
    const v8, 0x37b88edb

    .line 356
    .line 357
    .line 358
    invoke-virtual {v11, v8}, Lz0/q;->P(I)V

    .line 359
    .line 360
    .line 361
    new-instance v8, Ljava/util/ArrayList;

    .line 362
    .line 363
    invoke-direct {v8}, Ljava/util/ArrayList;-><init>()V

    .line 364
    .line 365
    .line 366
    iget-object v9, v0, Lib/d;->d:Ljava/lang/String;

    .line 367
    .line 368
    if-eqz v9, :cond_6

    .line 369
    .line 370
    invoke-virtual {v8, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 371
    .line 372
    .line 373
    :cond_6
    iget-object v9, v0, Lib/d;->e:Ljava/lang/String;

    .line 374
    .line 375
    if-eqz v9, :cond_7

    .line 376
    .line 377
    invoke-virtual {v8, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 378
    .line 379
    .line 380
    :cond_7
    const/4 v12, 0x1

    .line 381
    iget-object v9, v0, Lib/d;->f:Ljava/util/Date;

    .line 382
    .line 383
    if-eqz v9, :cond_8

    .line 384
    .line 385
    sget-object v10, Lcom/apple/android/music/utils/i;->a:Lcom/apple/android/music/utils/i;

    .line 386
    .line 387
    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    .line 388
    .line 389
    .line 390
    move-result-object v10

    .line 391
    invoke-static {v12, v10}, Ljava/text/DateFormat;->getDateInstance(ILjava/util/Locale;)Ljava/text/DateFormat;

    .line 392
    .line 393
    .line 394
    move-result-object v10

    .line 395
    invoke-virtual {v10, v9}, Ljava/text/DateFormat;->format(Ljava/util/Date;)Ljava/lang/String;

    .line 396
    .line 397
    .line 398
    move-result-object v9

    .line 399
    const-string v10, "format(...)"

    .line 400
    .line 401
    invoke-static {v9, v10}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 402
    .line 403
    .line 404
    invoke-virtual {v8, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 405
    .line 406
    .line 407
    :cond_8
    sget-object v9, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->c:Lz0/J;

    .line 408
    .line 409
    invoke-virtual {v11, v9}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 410
    .line 411
    .line 412
    move-result-object v9

    .line 413
    check-cast v9, Landroid/content/res/Resources;

    .line 414
    .line 415
    const v10, 0x7f050016

    .line 416
    .line 417
    .line 418
    invoke-virtual {v9, v10}, Landroid/content/res/Resources;->getBoolean(I)Z

    .line 419
    .line 420
    .line 421
    move-result v9

    .line 422
    invoke-static {v9}, Landroid/text/BidiFormatter;->getInstance(Z)Landroid/text/BidiFormatter;

    .line 423
    .line 424
    .line 425
    move-result-object v9

    .line 426
    const/16 v20, 0x0

    .line 427
    .line 428
    const/16 v22, 0x3e

    .line 429
    .line 430
    const-string v18, " \u2022 "

    .line 431
    .line 432
    const/16 v19, 0x0

    .line 433
    .line 434
    const/16 v21, 0x0

    .line 435
    .line 436
    move-object/from16 v17, v8

    .line 437
    .line 438
    invoke-static/range {v17 .. v22}, Lbi/v;->j0(Ljava/lang/Iterable;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Loi/l;I)Ljava/lang/String;

    .line 439
    .line 440
    .line 441
    move-result-object v8

    .line 442
    invoke-virtual {v9, v8}, Landroid/text/BidiFormatter;->unicodeWrap(Ljava/lang/String;)Ljava/lang/String;

    .line 443
    .line 444
    .line 445
    move-result-object v15

    .line 446
    const-string v8, "unicodeWrap(...)"

    .line 447
    .line 448
    invoke-static {v15, v8}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 449
    .line 450
    .line 451
    invoke-virtual {v11, v7}, Lz0/q;->Y(Z)V

    .line 452
    .line 453
    .line 454
    sget-object v13, LRb/n;->e:Lz0/E1;

    .line 455
    .line 456
    invoke-virtual {v11, v13}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 457
    .line 458
    .line 459
    move-result-object v7

    .line 460
    check-cast v7, Lbc/g;

    .line 461
    .line 462
    iget-object v7, v7, Lbc/g;->l:Lg8/a;

    .line 463
    .line 464
    invoke-virtual {v7, v11}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 465
    .line 466
    .line 467
    move-result-object v35

    .line 468
    sget-object v7, LRb/n;->d:Lz0/E1;

    .line 469
    .line 470
    invoke-virtual {v11, v7}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 471
    .line 472
    .line 473
    move-result-object v7

    .line 474
    check-cast v7, Lbc/a;

    .line 475
    .line 476
    iget-wide v7, v7, Lbc/a;->A:J

    .line 477
    .line 478
    new-instance v9, LK1/h;

    .line 479
    .line 480
    invoke-direct {v9, v3}, LK1/h;-><init>(I)V

    .line 481
    .line 482
    .line 483
    const/16 v34, 0x0

    .line 484
    .line 485
    const/16 v37, 0x30

    .line 486
    .line 487
    const-wide/16 v19, 0x0

    .line 488
    .line 489
    const/16 v21, 0x0

    .line 490
    .line 491
    const/16 v22, 0x0

    .line 492
    .line 493
    const/16 v23, 0x0

    .line 494
    .line 495
    const-wide/16 v24, 0x0

    .line 496
    .line 497
    const/16 v26, 0x0

    .line 498
    .line 499
    const-wide/16 v28, 0x0

    .line 500
    .line 501
    const/16 v30, 0x2

    .line 502
    .line 503
    const/16 v31, 0x0

    .line 504
    .line 505
    const/16 v32, 0x3

    .line 506
    .line 507
    const/16 v33, 0x0

    .line 508
    .line 509
    const/16 v38, 0x6180

    .line 510
    .line 511
    const v39, 0x1abf8

    .line 512
    .line 513
    .line 514
    move-wide/from16 v17, v7

    .line 515
    .line 516
    move-object/from16 v27, v9

    .line 517
    .line 518
    move-object/from16 v36, v11

    .line 519
    .line 520
    invoke-static/range {v15 .. v39}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 521
    .line 522
    .line 523
    invoke-static {v5, v4}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 524
    .line 525
    .line 526
    move-result-object v5

    .line 527
    sget v7, Lhb/k;->d:F

    .line 528
    .line 529
    const/16 v10, 0x8

    .line 530
    .line 531
    const/4 v9, 0x0

    .line 532
    move v8, v6

    .line 533
    invoke-static/range {v5 .. v10}, LS/O0;->j(LO0/i;FFFFI)LO0/i;

    .line 534
    .line 535
    .line 536
    move-result-object v3

    .line 537
    const v4, 0x7f1407d1

    .line 538
    .line 539
    .line 540
    invoke-static {v11, v4}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 541
    .line 542
    .line 543
    move-result-object v4

    .line 544
    invoke-virtual {v11, v13}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 545
    .line 546
    .line 547
    move-result-object v5

    .line 548
    check-cast v5, Lbc/g;

    .line 549
    .line 550
    iget-object v9, v5, Lbc/g;->n:Lg8/a;

    .line 551
    .line 552
    const v5, 0x7f0803b6

    .line 553
    .line 554
    .line 555
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 556
    .line 557
    .line 558
    move-result-object v5

    .line 559
    and-int/lit8 v1, v1, 0x70

    .line 560
    .line 561
    const v6, 0xc00c00

    .line 562
    .line 563
    .line 564
    or-int/2addr v1, v6

    .line 565
    const-wide/16 v7, 0x0

    .line 566
    .line 567
    const/4 v10, 0x0

    .line 568
    move v13, v12

    .line 569
    move v12, v1

    .line 570
    move-object v1, v4

    .line 571
    move-object v4, v5

    .line 572
    const-wide/16 v5, 0x0

    .line 573
    .line 574
    move v15, v13

    .line 575
    const/16 v13, 0x30

    .line 576
    .line 577
    invoke-static/range {v1 .. v13}, LSb/u1;->a(Ljava/lang/String;Loi/a;LO0/i;Ljava/lang/Integer;JJLg8/a;ZLz0/n;II)V

    .line 578
    .line 579
    .line 580
    invoke-virtual {v11, v15}, Lz0/q;->Y(Z)V

    .line 581
    .line 582
    .line 583
    :goto_5
    invoke-virtual {v11}, Lz0/q;->a0()Lz0/S0;

    .line 584
    .line 585
    .line 586
    move-result-object v1

    .line 587
    if-eqz v1, :cond_9

    .line 588
    .line 589
    new-instance v3, Lcom/apple/android/music/common/fragment/d;

    .line 590
    .line 591
    invoke-direct {v3, v0, v2, v14}, Lcom/apple/android/music/common/fragment/d;-><init>(Lib/d;Loi/a;I)V

    .line 592
    .line 593
    .line 594
    iput-object v3, v1, Lz0/S0;->d:Loi/p;

    .line 595
    .line 596
    :cond_9
    return-void
.end method
