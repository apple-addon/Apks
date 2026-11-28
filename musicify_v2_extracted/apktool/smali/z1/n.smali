.class public final Lz1/n;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lz1/n$b;
    }
.end annotation


# static fields
.field public static final a:Lz1/n$a;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lz1/n$a;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lz1/n;->a:Lz1/n$a;

    .line 7
    .line 8
    return-void
.end method

.method public static a(Ljava/lang/String;Lz1/S;I)Lz1/c;
    .locals 36

    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x2

    .line 3
    and-int/lit8 v2, p2, 0x2

    .line 4
    .line 5
    const/4 v3, 0x0

    .line 6
    if-eqz v2, :cond_0

    .line 7
    .line 8
    move-object v2, v3

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    move-object/from16 v2, p1

    .line 11
    .line 12
    :goto_0
    const-string v4, "<ContentHandlerReplacementTag />"

    .line 13
    .line 14
    move-object/from16 v5, p0

    .line 15
    .line 16
    invoke-static {v4, v5}, LA/b;->e(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v4

    .line 20
    sget-object v5, Lz1/n;->a:Lz1/n$a;

    .line 21
    .line 22
    const/16 v6, 0x3f

    .line 23
    .line 24
    invoke-static {v4, v6, v3, v5}, Landroid/text/Html;->fromHtml(Ljava/lang/String;ILandroid/text/Html$ImageGetter;Landroid/text/Html$TagHandler;)Landroid/text/Spanned;

    .line 25
    .line 26
    .line 27
    move-result-object v4

    .line 28
    new-instance v5, Lz1/c$b;

    .line 29
    .line 30
    invoke-interface {v4}, Ljava/lang/CharSequence;->length()I

    .line 31
    .line 32
    .line 33
    move-result v6

    .line 34
    invoke-direct {v5, v6}, Lz1/c$b;-><init>(I)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {v5, v4}, Lz1/c$b;->b(Ljava/lang/CharSequence;)V

    .line 38
    .line 39
    .line 40
    iget-object v6, v5, Lz1/c$b;->a:Ljava/lang/StringBuilder;

    .line 41
    .line 42
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->length()I

    .line 43
    .line 44
    .line 45
    move-result v6

    .line 46
    const-class v7, Ljava/lang/Object;

    .line 47
    .line 48
    const/4 v8, 0x0

    .line 49
    invoke-interface {v4, v8, v6, v7}, Landroid/text/Spanned;->getSpans(IILjava/lang/Class;)[Ljava/lang/Object;

    .line 50
    .line 51
    .line 52
    move-result-object v6

    .line 53
    array-length v7, v6

    .line 54
    move v9, v8

    .line 55
    :goto_1
    if-ge v9, v7, :cond_1f

    .line 56
    .line 57
    aget-object v10, v6, v9

    .line 58
    .line 59
    invoke-interface {v4, v10}, Landroid/text/Spanned;->getSpanStart(Ljava/lang/Object;)I

    .line 60
    .line 61
    .line 62
    move-result v11

    .line 63
    invoke-interface {v4, v10}, Landroid/text/Spanned;->getSpanEnd(Ljava/lang/Object;)I

    .line 64
    .line 65
    .line 66
    move-result v12

    .line 67
    invoke-static {v11, v12}, LNj/u0;->d(II)J

    .line 68
    .line 69
    .line 70
    move-result-wide v11

    .line 71
    sget v13, Lz1/W;->c:I

    .line 72
    .line 73
    const/16 v13, 0x20

    .line 74
    .line 75
    shr-long v13, v11, v13

    .line 76
    .line 77
    long-to-int v13, v13

    .line 78
    const-wide v14, 0xffffffffL

    .line 79
    .line 80
    .line 81
    .line 82
    .line 83
    and-long/2addr v11, v14

    .line 84
    long-to-int v11, v11

    .line 85
    instance-of v12, v10, Landroid/text/style/AbsoluteSizeSpan;

    .line 86
    .line 87
    if-nez v12, :cond_1e

    .line 88
    .line 89
    instance-of v12, v10, Landroid/text/style/AlignmentSpan;

    .line 90
    .line 91
    iget-object v14, v5, Lz1/c$b;->c:Ljava/util/ArrayList;

    .line 92
    .line 93
    const/16 v15, 0x8

    .line 94
    .line 95
    const/4 v8, 0x3

    .line 96
    if-eqz v12, :cond_5

    .line 97
    .line 98
    check-cast v10, Landroid/text/style/AlignmentSpan;

    .line 99
    .line 100
    invoke-interface {v10}, Landroid/text/style/AlignmentSpan;->getAlignment()Landroid/text/Layout$Alignment;

    .line 101
    .line 102
    .line 103
    move-result-object v10

    .line 104
    if-nez v10, :cond_1

    .line 105
    .line 106
    const/4 v10, -0x1

    .line 107
    goto :goto_2

    .line 108
    :cond_1
    sget-object v12, Lz1/n$b;->a:[I

    .line 109
    .line 110
    invoke-virtual {v10}, Ljava/lang/Enum;->ordinal()I

    .line 111
    .line 112
    .line 113
    move-result v10

    .line 114
    aget v10, v12, v10

    .line 115
    .line 116
    :goto_2
    if-eq v10, v0, :cond_3

    .line 117
    .line 118
    if-eq v10, v1, :cond_4

    .line 119
    .line 120
    if-eq v10, v8, :cond_2

    .line 121
    .line 122
    const/4 v8, 0x0

    .line 123
    goto :goto_3

    .line 124
    :cond_2
    const/4 v8, 0x6

    .line 125
    goto :goto_3

    .line 126
    :cond_3
    const/4 v8, 0x5

    .line 127
    :cond_4
    :goto_3
    new-instance v10, Lz1/y;

    .line 128
    .line 129
    const/16 v12, 0x1fe

    .line 130
    .line 131
    invoke-direct {v10, v8, v3, v12}, Lz1/y;-><init>(ILK1/m;I)V

    .line 132
    .line 133
    .line 134
    new-instance v8, Lz1/c$b$a;

    .line 135
    .line 136
    invoke-direct {v8, v10, v13, v11, v15}, Lz1/c$b$a;-><init>(Lz1/c$a;III)V

    .line 137
    .line 138
    .line 139
    invoke-virtual {v14, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 140
    .line 141
    .line 142
    :goto_4
    move-object v10, v3

    .line 143
    move-object/from16 p1, v4

    .line 144
    .line 145
    const/4 v4, 0x0

    .line 146
    goto/16 :goto_d

    .line 147
    .line 148
    :cond_5
    instance-of v12, v10, Lz1/g;

    .line 149
    .line 150
    if-eqz v12, :cond_6

    .line 151
    .line 152
    check-cast v10, Lz1/g;

    .line 153
    .line 154
    iget-object v8, v10, Lz1/g;->a:Ljava/lang/String;

    .line 155
    .line 156
    new-instance v12, Lz1/c$b$a;

    .line 157
    .line 158
    new-instance v15, Lz1/N;

    .line 159
    .line 160
    iget-object v10, v10, Lz1/g;->b:Ljava/lang/String;

    .line 161
    .line 162
    invoke-direct {v15, v10}, Lz1/N;-><init>(Ljava/lang/String;)V

    .line 163
    .line 164
    .line 165
    invoke-direct {v12, v15, v13, v11, v8}, Lz1/c$b$a;-><init>(Ljava/lang/Object;IILjava/lang/String;)V

    .line 166
    .line 167
    .line 168
    invoke-virtual {v14, v12}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 169
    .line 170
    .line 171
    goto :goto_4

    .line 172
    :cond_6
    instance-of v12, v10, Landroid/text/style/BackgroundColorSpan;

    .line 173
    .line 174
    if-eqz v12, :cond_7

    .line 175
    .line 176
    new-instance v16, Lz1/L;

    .line 177
    .line 178
    check-cast v10, Landroid/text/style/BackgroundColorSpan;

    .line 179
    .line 180
    invoke-virtual {v10}, Landroid/text/style/BackgroundColorSpan;->getBackgroundColor()I

    .line 181
    .line 182
    .line 183
    move-result v8

    .line 184
    invoke-static {v8}, LF3/m;->c(I)J

    .line 185
    .line 186
    .line 187
    move-result-wide v31

    .line 188
    const/16 v34, 0x0

    .line 189
    .line 190
    const v35, 0xf7ff

    .line 191
    .line 192
    .line 193
    const-wide/16 v17, 0x0

    .line 194
    .line 195
    const-wide/16 v19, 0x0

    .line 196
    .line 197
    const/16 v21, 0x0

    .line 198
    .line 199
    const/16 v22, 0x0

    .line 200
    .line 201
    const/16 v23, 0x0

    .line 202
    .line 203
    const/16 v24, 0x0

    .line 204
    .line 205
    const/16 v25, 0x0

    .line 206
    .line 207
    const-wide/16 v26, 0x0

    .line 208
    .line 209
    const/16 v28, 0x0

    .line 210
    .line 211
    const/16 v29, 0x0

    .line 212
    .line 213
    const/16 v30, 0x0

    .line 214
    .line 215
    const/16 v33, 0x0

    .line 216
    .line 217
    invoke-direct/range {v16 .. v35}, Lz1/L;-><init>(JJLD1/p;LD1/n;LD1/o;LD1/f;Ljava/lang/String;JLK1/a;LK1/l;LG1/c;JLK1/i;LV0/e0;I)V

    .line 218
    .line 219
    .line 220
    move-object/from16 v8, v16

    .line 221
    .line 222
    invoke-virtual {v5, v8, v13, v11}, Lz1/c$b;->a(Lz1/L;II)V

    .line 223
    .line 224
    .line 225
    goto :goto_4

    .line 226
    :cond_7
    instance-of v12, v10, Lz1/j;

    .line 227
    .line 228
    if-eqz v12, :cond_a

    .line 229
    .line 230
    sget-wide v16, Lz1/i;->g:J

    .line 231
    .line 232
    check-cast v10, Lz1/j;

    .line 233
    .line 234
    iget v8, v10, Lz1/j;->b:I

    .line 235
    .line 236
    invoke-static/range {v16 .. v17}, LO1/q;->g(J)V

    .line 237
    .line 238
    .line 239
    const-wide v18, 0xff00000000L

    .line 240
    .line 241
    .line 242
    .line 243
    .line 244
    move-object/from16 p1, v4

    .line 245
    .line 246
    and-long v3, v16, v18

    .line 247
    .line 248
    invoke-static/range {v16 .. v17}, LO1/p;->c(J)F

    .line 249
    .line 250
    .line 251
    move-result v12

    .line 252
    int-to-float v8, v8

    .line 253
    mul-float/2addr v12, v8

    .line 254
    invoke-static {v3, v4, v12}, LO1/q;->p(JF)J

    .line 255
    .line 256
    .line 257
    move-result-wide v3

    .line 258
    new-instance v8, Lz1/y;

    .line 259
    .line 260
    new-instance v12, LK1/m;

    .line 261
    .line 262
    invoke-direct {v12, v3, v4, v3, v4}, LK1/m;-><init>(JJ)V

    .line 263
    .line 264
    .line 265
    const/16 v3, 0x1f7

    .line 266
    .line 267
    const/4 v4, 0x0

    .line 268
    invoke-direct {v8, v4, v12, v3}, Lz1/y;-><init>(ILK1/m;I)V

    .line 269
    .line 270
    .line 271
    new-instance v3, Lz1/c$b$a;

    .line 272
    .line 273
    invoke-direct {v3, v8, v13, v11, v15}, Lz1/c$b$a;-><init>(Lz1/c$a;III)V

    .line 274
    .line 275
    .line 276
    invoke-virtual {v14, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 277
    .line 278
    .line 279
    new-instance v3, Lz1/c$b$a;

    .line 280
    .line 281
    iget-object v4, v10, Lz1/j;->a:Lz1/i;

    .line 282
    .line 283
    invoke-direct {v3, v4, v13, v11, v15}, Lz1/c$b$a;-><init>(Lz1/c$a;III)V

    .line 284
    .line 285
    .line 286
    invoke-virtual {v14, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 287
    .line 288
    .line 289
    :cond_8
    :goto_5
    const/4 v4, 0x0

    .line 290
    :cond_9
    :goto_6
    const/4 v10, 0x0

    .line 291
    goto/16 :goto_d

    .line 292
    .line 293
    :cond_a
    move-object/from16 p1, v4

    .line 294
    .line 295
    instance-of v3, v10, Landroid/text/style/ForegroundColorSpan;

    .line 296
    .line 297
    if-eqz v3, :cond_b

    .line 298
    .line 299
    new-instance v16, Lz1/L;

    .line 300
    .line 301
    check-cast v10, Landroid/text/style/ForegroundColorSpan;

    .line 302
    .line 303
    invoke-virtual {v10}, Landroid/text/style/ForegroundColorSpan;->getForegroundColor()I

    .line 304
    .line 305
    .line 306
    move-result v3

    .line 307
    invoke-static {v3}, LF3/m;->c(I)J

    .line 308
    .line 309
    .line 310
    move-result-wide v17

    .line 311
    const/16 v34, 0x0

    .line 312
    .line 313
    const v35, 0xfffe

    .line 314
    .line 315
    .line 316
    const-wide/16 v19, 0x0

    .line 317
    .line 318
    const/16 v21, 0x0

    .line 319
    .line 320
    const/16 v22, 0x0

    .line 321
    .line 322
    const/16 v23, 0x0

    .line 323
    .line 324
    const/16 v24, 0x0

    .line 325
    .line 326
    const/16 v25, 0x0

    .line 327
    .line 328
    const-wide/16 v26, 0x0

    .line 329
    .line 330
    const/16 v28, 0x0

    .line 331
    .line 332
    const/16 v29, 0x0

    .line 333
    .line 334
    const/16 v30, 0x0

    .line 335
    .line 336
    const-wide/16 v31, 0x0

    .line 337
    .line 338
    const/16 v33, 0x0

    .line 339
    .line 340
    invoke-direct/range {v16 .. v35}, Lz1/L;-><init>(JJLD1/p;LD1/n;LD1/o;LD1/f;Ljava/lang/String;JLK1/a;LK1/l;LG1/c;JLK1/i;LV0/e0;I)V

    .line 341
    .line 342
    .line 343
    move-object/from16 v3, v16

    .line 344
    .line 345
    invoke-virtual {v5, v3, v13, v11}, Lz1/c$b;->a(Lz1/L;II)V

    .line 346
    .line 347
    .line 348
    goto :goto_5

    .line 349
    :cond_b
    instance-of v3, v10, Landroid/text/style/RelativeSizeSpan;

    .line 350
    .line 351
    if-eqz v3, :cond_c

    .line 352
    .line 353
    new-instance v16, Lz1/L;

    .line 354
    .line 355
    check-cast v10, Landroid/text/style/RelativeSizeSpan;

    .line 356
    .line 357
    invoke-virtual {v10}, Landroid/text/style/RelativeSizeSpan;->getSizeChange()F

    .line 358
    .line 359
    .line 360
    move-result v3

    .line 361
    const-wide v14, 0x200000000L

    .line 362
    .line 363
    .line 364
    .line 365
    .line 366
    invoke-static {v14, v15, v3}, LO1/q;->p(JF)J

    .line 367
    .line 368
    .line 369
    move-result-wide v19

    .line 370
    const/16 v34, 0x0

    .line 371
    .line 372
    const v35, 0xfffd

    .line 373
    .line 374
    .line 375
    const-wide/16 v17, 0x0

    .line 376
    .line 377
    const/16 v21, 0x0

    .line 378
    .line 379
    const/16 v22, 0x0

    .line 380
    .line 381
    const/16 v23, 0x0

    .line 382
    .line 383
    const/16 v24, 0x0

    .line 384
    .line 385
    const/16 v25, 0x0

    .line 386
    .line 387
    const-wide/16 v26, 0x0

    .line 388
    .line 389
    const/16 v28, 0x0

    .line 390
    .line 391
    const/16 v29, 0x0

    .line 392
    .line 393
    const/16 v30, 0x0

    .line 394
    .line 395
    const-wide/16 v31, 0x0

    .line 396
    .line 397
    const/16 v33, 0x0

    .line 398
    .line 399
    invoke-direct/range {v16 .. v35}, Lz1/L;-><init>(JJLD1/p;LD1/n;LD1/o;LD1/f;Ljava/lang/String;JLK1/a;LK1/l;LG1/c;JLK1/i;LV0/e0;I)V

    .line 400
    .line 401
    .line 402
    move-object/from16 v3, v16

    .line 403
    .line 404
    invoke-virtual {v5, v3, v13, v11}, Lz1/c$b;->a(Lz1/L;II)V

    .line 405
    .line 406
    .line 407
    goto :goto_5

    .line 408
    :cond_c
    instance-of v3, v10, Landroid/text/style/StrikethroughSpan;

    .line 409
    .line 410
    if-eqz v3, :cond_d

    .line 411
    .line 412
    new-instance v16, Lz1/L;

    .line 413
    .line 414
    sget-object v33, LK1/i;->d:LK1/i;

    .line 415
    .line 416
    const/16 v34, 0x0

    .line 417
    .line 418
    const v35, 0xefff

    .line 419
    .line 420
    .line 421
    const-wide/16 v17, 0x0

    .line 422
    .line 423
    const-wide/16 v19, 0x0

    .line 424
    .line 425
    const/16 v21, 0x0

    .line 426
    .line 427
    const/16 v22, 0x0

    .line 428
    .line 429
    const/16 v23, 0x0

    .line 430
    .line 431
    const/16 v24, 0x0

    .line 432
    .line 433
    const/16 v25, 0x0

    .line 434
    .line 435
    const-wide/16 v26, 0x0

    .line 436
    .line 437
    const/16 v28, 0x0

    .line 438
    .line 439
    const/16 v29, 0x0

    .line 440
    .line 441
    const/16 v30, 0x0

    .line 442
    .line 443
    const-wide/16 v31, 0x0

    .line 444
    .line 445
    invoke-direct/range {v16 .. v35}, Lz1/L;-><init>(JJLD1/p;LD1/n;LD1/o;LD1/f;Ljava/lang/String;JLK1/a;LK1/l;LG1/c;JLK1/i;LV0/e0;I)V

    .line 446
    .line 447
    .line 448
    move-object/from16 v3, v16

    .line 449
    .line 450
    invoke-virtual {v5, v3, v13, v11}, Lz1/c$b;->a(Lz1/L;II)V

    .line 451
    .line 452
    .line 453
    goto/16 :goto_5

    .line 454
    .line 455
    :cond_d
    instance-of v3, v10, Landroid/text/style/StyleSpan;

    .line 456
    .line 457
    if-eqz v3, :cond_11

    .line 458
    .line 459
    check-cast v10, Landroid/text/style/StyleSpan;

    .line 460
    .line 461
    invoke-virtual {v10}, Landroid/text/style/StyleSpan;->getStyle()I

    .line 462
    .line 463
    .line 464
    move-result v3

    .line 465
    if-eq v3, v0, :cond_10

    .line 466
    .line 467
    if-eq v3, v1, :cond_f

    .line 468
    .line 469
    if-eq v3, v8, :cond_e

    .line 470
    .line 471
    const/4 v14, 0x0

    .line 472
    goto/16 :goto_7

    .line 473
    .line 474
    :cond_e
    new-instance v14, Lz1/L;

    .line 475
    .line 476
    sget-object v19, LD1/p;->f:LD1/p;

    .line 477
    .line 478
    new-instance v3, LD1/n;

    .line 479
    .line 480
    invoke-direct {v3, v0}, LD1/n;-><init>(I)V

    .line 481
    .line 482
    .line 483
    const/16 v31, 0x0

    .line 484
    .line 485
    const/16 v32, 0x0

    .line 486
    .line 487
    const-wide/16 v15, 0x0

    .line 488
    .line 489
    const-wide/16 v17, 0x0

    .line 490
    .line 491
    const/16 v21, 0x0

    .line 492
    .line 493
    const/16 v22, 0x0

    .line 494
    .line 495
    const/16 v23, 0x0

    .line 496
    .line 497
    const-wide/16 v24, 0x0

    .line 498
    .line 499
    const/16 v26, 0x0

    .line 500
    .line 501
    const/16 v27, 0x0

    .line 502
    .line 503
    const/16 v28, 0x0

    .line 504
    .line 505
    const-wide/16 v29, 0x0

    .line 506
    .line 507
    const v33, 0xfff3

    .line 508
    .line 509
    .line 510
    move-object/from16 v20, v3

    .line 511
    .line 512
    invoke-direct/range {v14 .. v33}, Lz1/L;-><init>(JJLD1/p;LD1/n;LD1/o;LD1/f;Ljava/lang/String;JLK1/a;LK1/l;LG1/c;JLK1/i;LV0/e0;I)V

    .line 513
    .line 514
    .line 515
    goto :goto_7

    .line 516
    :cond_f
    new-instance v15, Lz1/L;

    .line 517
    .line 518
    new-instance v3, LD1/n;

    .line 519
    .line 520
    invoke-direct {v3, v0}, LD1/n;-><init>(I)V

    .line 521
    .line 522
    .line 523
    const/16 v32, 0x0

    .line 524
    .line 525
    const/16 v33, 0x0

    .line 526
    .line 527
    const-wide/16 v16, 0x0

    .line 528
    .line 529
    const-wide/16 v18, 0x0

    .line 530
    .line 531
    const/16 v20, 0x0

    .line 532
    .line 533
    const/16 v22, 0x0

    .line 534
    .line 535
    const/16 v23, 0x0

    .line 536
    .line 537
    const/16 v24, 0x0

    .line 538
    .line 539
    const-wide/16 v25, 0x0

    .line 540
    .line 541
    const/16 v27, 0x0

    .line 542
    .line 543
    const/16 v28, 0x0

    .line 544
    .line 545
    const/16 v29, 0x0

    .line 546
    .line 547
    const-wide/16 v30, 0x0

    .line 548
    .line 549
    const v34, 0xfff7

    .line 550
    .line 551
    .line 552
    move-object/from16 v21, v3

    .line 553
    .line 554
    invoke-direct/range {v15 .. v34}, Lz1/L;-><init>(JJLD1/p;LD1/n;LD1/o;LD1/f;Ljava/lang/String;JLK1/a;LK1/l;LG1/c;JLK1/i;LV0/e0;I)V

    .line 555
    .line 556
    .line 557
    move-object v14, v15

    .line 558
    goto :goto_7

    .line 559
    :cond_10
    new-instance v16, Lz1/L;

    .line 560
    .line 561
    sget-object v21, LD1/p;->f:LD1/p;

    .line 562
    .line 563
    const/16 v33, 0x0

    .line 564
    .line 565
    const/16 v34, 0x0

    .line 566
    .line 567
    const-wide/16 v17, 0x0

    .line 568
    .line 569
    const-wide/16 v19, 0x0

    .line 570
    .line 571
    const/16 v22, 0x0

    .line 572
    .line 573
    const/16 v23, 0x0

    .line 574
    .line 575
    const/16 v24, 0x0

    .line 576
    .line 577
    const/16 v25, 0x0

    .line 578
    .line 579
    const-wide/16 v26, 0x0

    .line 580
    .line 581
    const/16 v28, 0x0

    .line 582
    .line 583
    const/16 v29, 0x0

    .line 584
    .line 585
    const/16 v30, 0x0

    .line 586
    .line 587
    const-wide/16 v31, 0x0

    .line 588
    .line 589
    const v35, 0xfffb

    .line 590
    .line 591
    .line 592
    invoke-direct/range {v16 .. v35}, Lz1/L;-><init>(JJLD1/p;LD1/n;LD1/o;LD1/f;Ljava/lang/String;JLK1/a;LK1/l;LG1/c;JLK1/i;LV0/e0;I)V

    .line 593
    .line 594
    .line 595
    move-object/from16 v14, v16

    .line 596
    .line 597
    :goto_7
    if-eqz v14, :cond_8

    .line 598
    .line 599
    invoke-virtual {v5, v14, v13, v11}, Lz1/c$b;->a(Lz1/L;II)V

    .line 600
    .line 601
    .line 602
    goto/16 :goto_5

    .line 603
    .line 604
    :cond_11
    instance-of v3, v10, Landroid/text/style/SubscriptSpan;

    .line 605
    .line 606
    if-eqz v3, :cond_12

    .line 607
    .line 608
    new-instance v16, Lz1/L;

    .line 609
    .line 610
    new-instance v3, LK1/a;

    .line 611
    .line 612
    const/high16 v4, -0x41000000    # -0.5f

    .line 613
    .line 614
    invoke-direct {v3, v4}, LK1/a;-><init>(F)V

    .line 615
    .line 616
    .line 617
    const/16 v34, 0x0

    .line 618
    .line 619
    const v35, 0xfeff

    .line 620
    .line 621
    .line 622
    const-wide/16 v17, 0x0

    .line 623
    .line 624
    const-wide/16 v19, 0x0

    .line 625
    .line 626
    const/16 v21, 0x0

    .line 627
    .line 628
    const/16 v22, 0x0

    .line 629
    .line 630
    const/16 v23, 0x0

    .line 631
    .line 632
    const/16 v24, 0x0

    .line 633
    .line 634
    const/16 v25, 0x0

    .line 635
    .line 636
    const-wide/16 v26, 0x0

    .line 637
    .line 638
    const/16 v29, 0x0

    .line 639
    .line 640
    const/16 v30, 0x0

    .line 641
    .line 642
    const-wide/16 v31, 0x0

    .line 643
    .line 644
    const/16 v33, 0x0

    .line 645
    .line 646
    move-object/from16 v28, v3

    .line 647
    .line 648
    invoke-direct/range {v16 .. v35}, Lz1/L;-><init>(JJLD1/p;LD1/n;LD1/o;LD1/f;Ljava/lang/String;JLK1/a;LK1/l;LG1/c;JLK1/i;LV0/e0;I)V

    .line 649
    .line 650
    .line 651
    move-object/from16 v3, v16

    .line 652
    .line 653
    invoke-virtual {v5, v3, v13, v11}, Lz1/c$b;->a(Lz1/L;II)V

    .line 654
    .line 655
    .line 656
    goto/16 :goto_5

    .line 657
    .line 658
    :cond_12
    instance-of v3, v10, Landroid/text/style/SuperscriptSpan;

    .line 659
    .line 660
    if-eqz v3, :cond_13

    .line 661
    .line 662
    new-instance v16, Lz1/L;

    .line 663
    .line 664
    new-instance v3, LK1/a;

    .line 665
    .line 666
    const/high16 v4, 0x3f000000    # 0.5f

    .line 667
    .line 668
    invoke-direct {v3, v4}, LK1/a;-><init>(F)V

    .line 669
    .line 670
    .line 671
    const/16 v34, 0x0

    .line 672
    .line 673
    const v35, 0xfeff

    .line 674
    .line 675
    .line 676
    const-wide/16 v17, 0x0

    .line 677
    .line 678
    const-wide/16 v19, 0x0

    .line 679
    .line 680
    const/16 v21, 0x0

    .line 681
    .line 682
    const/16 v22, 0x0

    .line 683
    .line 684
    const/16 v23, 0x0

    .line 685
    .line 686
    const/16 v24, 0x0

    .line 687
    .line 688
    const/16 v25, 0x0

    .line 689
    .line 690
    const-wide/16 v26, 0x0

    .line 691
    .line 692
    const/16 v29, 0x0

    .line 693
    .line 694
    const/16 v30, 0x0

    .line 695
    .line 696
    const-wide/16 v31, 0x0

    .line 697
    .line 698
    const/16 v33, 0x0

    .line 699
    .line 700
    move-object/from16 v28, v3

    .line 701
    .line 702
    invoke-direct/range {v16 .. v35}, Lz1/L;-><init>(JJLD1/p;LD1/n;LD1/o;LD1/f;Ljava/lang/String;JLK1/a;LK1/l;LG1/c;JLK1/i;LV0/e0;I)V

    .line 703
    .line 704
    .line 705
    move-object/from16 v3, v16

    .line 706
    .line 707
    invoke-virtual {v5, v3, v13, v11}, Lz1/c$b;->a(Lz1/L;II)V

    .line 708
    .line 709
    .line 710
    goto/16 :goto_5

    .line 711
    .line 712
    :cond_13
    instance-of v3, v10, Landroid/text/style/TypefaceSpan;

    .line 713
    .line 714
    if-eqz v3, :cond_1c

    .line 715
    .line 716
    check-cast v10, Landroid/text/style/TypefaceSpan;

    .line 717
    .line 718
    invoke-virtual {v10}, Landroid/text/style/TypefaceSpan;->getFamily()Ljava/lang/String;

    .line 719
    .line 720
    .line 721
    move-result-object v3

    .line 722
    sget-object v4, LD1/f;->e:LD1/r;

    .line 723
    .line 724
    iget-object v8, v4, LD1/r;->f:Ljava/lang/String;

    .line 725
    .line 726
    invoke-static {v3, v8}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 727
    .line 728
    .line 729
    move-result v8

    .line 730
    if-eqz v8, :cond_14

    .line 731
    .line 732
    :goto_8
    move-object/from16 v22, v4

    .line 733
    .line 734
    const/4 v4, 0x0

    .line 735
    goto :goto_c

    .line 736
    :cond_14
    sget-object v4, LD1/f;->d:LD1/r;

    .line 737
    .line 738
    iget-object v8, v4, LD1/r;->f:Ljava/lang/String;

    .line 739
    .line 740
    invoke-static {v3, v8}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 741
    .line 742
    .line 743
    move-result v8

    .line 744
    if-eqz v8, :cond_15

    .line 745
    .line 746
    goto :goto_8

    .line 747
    :cond_15
    sget-object v4, LD1/f;->b:LD1/r;

    .line 748
    .line 749
    iget-object v8, v4, LD1/r;->f:Ljava/lang/String;

    .line 750
    .line 751
    invoke-static {v3, v8}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 752
    .line 753
    .line 754
    move-result v8

    .line 755
    if-eqz v8, :cond_16

    .line 756
    .line 757
    goto :goto_8

    .line 758
    :cond_16
    sget-object v4, LD1/f;->c:LD1/r;

    .line 759
    .line 760
    iget-object v8, v4, LD1/r;->f:Ljava/lang/String;

    .line 761
    .line 762
    invoke-static {v3, v8}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 763
    .line 764
    .line 765
    move-result v3

    .line 766
    if-eqz v3, :cond_17

    .line 767
    .line 768
    goto :goto_8

    .line 769
    :cond_17
    invoke-virtual {v10}, Landroid/text/style/TypefaceSpan;->getFamily()Ljava/lang/String;

    .line 770
    .line 771
    .line 772
    move-result-object v3

    .line 773
    if-eqz v3, :cond_18

    .line 774
    .line 775
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    .line 776
    .line 777
    .line 778
    move-result v4

    .line 779
    if-nez v4, :cond_19

    .line 780
    .line 781
    :cond_18
    const/4 v4, 0x0

    .line 782
    goto :goto_a

    .line 783
    :cond_19
    const/4 v4, 0x0

    .line 784
    invoke-static {v3, v4}, Landroid/graphics/Typeface;->create(Ljava/lang/String;I)Landroid/graphics/Typeface;

    .line 785
    .line 786
    .line 787
    move-result-object v3

    .line 788
    sget-object v8, Landroid/graphics/Typeface;->DEFAULT:Landroid/graphics/Typeface;

    .line 789
    .line 790
    invoke-static {v3, v8}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 791
    .line 792
    .line 793
    move-result v10

    .line 794
    if-nez v10, :cond_1a

    .line 795
    .line 796
    invoke-static {v8, v4}, Landroid/graphics/Typeface;->create(Landroid/graphics/Typeface;I)Landroid/graphics/Typeface;

    .line 797
    .line 798
    .line 799
    move-result-object v8

    .line 800
    invoke-static {v3, v8}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 801
    .line 802
    .line 803
    move-result v8

    .line 804
    if-nez v8, :cond_1a

    .line 805
    .line 806
    goto :goto_9

    .line 807
    :cond_1a
    const/4 v3, 0x0

    .line 808
    :goto_9
    if-eqz v3, :cond_1b

    .line 809
    .line 810
    invoke-static {v3}, LD1/b;->b(Landroid/graphics/Typeface;)LD1/s;

    .line 811
    .line 812
    .line 813
    move-result-object v3

    .line 814
    goto :goto_b

    .line 815
    :cond_1b
    :goto_a
    const/4 v3, 0x0

    .line 816
    :goto_b
    move-object/from16 v22, v3

    .line 817
    .line 818
    :goto_c
    new-instance v14, Lz1/L;

    .line 819
    .line 820
    const/16 v31, 0x0

    .line 821
    .line 822
    const/16 v32, 0x0

    .line 823
    .line 824
    const-wide/16 v15, 0x0

    .line 825
    .line 826
    const-wide/16 v17, 0x0

    .line 827
    .line 828
    const/16 v19, 0x0

    .line 829
    .line 830
    const/16 v20, 0x0

    .line 831
    .line 832
    const/16 v21, 0x0

    .line 833
    .line 834
    const/16 v23, 0x0

    .line 835
    .line 836
    const-wide/16 v24, 0x0

    .line 837
    .line 838
    const/16 v26, 0x0

    .line 839
    .line 840
    const/16 v27, 0x0

    .line 841
    .line 842
    const/16 v28, 0x0

    .line 843
    .line 844
    const-wide/16 v29, 0x0

    .line 845
    .line 846
    const v33, 0xffdf

    .line 847
    .line 848
    .line 849
    invoke-direct/range {v14 .. v33}, Lz1/L;-><init>(JJLD1/p;LD1/n;LD1/o;LD1/f;Ljava/lang/String;JLK1/a;LK1/l;LG1/c;JLK1/i;LV0/e0;I)V

    .line 850
    .line 851
    .line 852
    invoke-virtual {v5, v14, v13, v11}, Lz1/c$b;->a(Lz1/L;II)V

    .line 853
    .line 854
    .line 855
    goto/16 :goto_6

    .line 856
    .line 857
    :cond_1c
    const/4 v4, 0x0

    .line 858
    instance-of v3, v10, Landroid/text/style/UnderlineSpan;

    .line 859
    .line 860
    if-eqz v3, :cond_1d

    .line 861
    .line 862
    new-instance v16, Lz1/L;

    .line 863
    .line 864
    sget-object v33, LK1/i;->c:LK1/i;

    .line 865
    .line 866
    const/16 v34, 0x0

    .line 867
    .line 868
    const v35, 0xefff

    .line 869
    .line 870
    .line 871
    const-wide/16 v17, 0x0

    .line 872
    .line 873
    const-wide/16 v19, 0x0

    .line 874
    .line 875
    const/16 v21, 0x0

    .line 876
    .line 877
    const/16 v22, 0x0

    .line 878
    .line 879
    const/16 v23, 0x0

    .line 880
    .line 881
    const/16 v24, 0x0

    .line 882
    .line 883
    const/16 v25, 0x0

    .line 884
    .line 885
    const-wide/16 v26, 0x0

    .line 886
    .line 887
    const/16 v28, 0x0

    .line 888
    .line 889
    const/16 v29, 0x0

    .line 890
    .line 891
    const/16 v30, 0x0

    .line 892
    .line 893
    const-wide/16 v31, 0x0

    .line 894
    .line 895
    invoke-direct/range {v16 .. v35}, Lz1/L;-><init>(JJLD1/p;LD1/n;LD1/o;LD1/f;Ljava/lang/String;JLK1/a;LK1/l;LG1/c;JLK1/i;LV0/e0;I)V

    .line 896
    .line 897
    .line 898
    move-object/from16 v3, v16

    .line 899
    .line 900
    invoke-virtual {v5, v3, v13, v11}, Lz1/c$b;->a(Lz1/L;II)V

    .line 901
    .line 902
    .line 903
    goto/16 :goto_6

    .line 904
    .line 905
    :cond_1d
    instance-of v3, v10, Landroid/text/style/URLSpan;

    .line 906
    .line 907
    if-eqz v3, :cond_9

    .line 908
    .line 909
    check-cast v10, Landroid/text/style/URLSpan;

    .line 910
    .line 911
    invoke-virtual {v10}, Landroid/text/style/URLSpan;->getURL()Ljava/lang/String;

    .line 912
    .line 913
    .line 914
    move-result-object v3

    .line 915
    if-eqz v3, :cond_9

    .line 916
    .line 917
    new-instance v8, Lz1/o$b;

    .line 918
    .line 919
    const/4 v10, 0x0

    .line 920
    invoke-direct {v8, v3, v2, v10}, Lz1/o$b;-><init>(Ljava/lang/String;Lz1/S;Lz1/p;)V

    .line 921
    .line 922
    .line 923
    new-instance v3, Lz1/c$b$a;

    .line 924
    .line 925
    invoke-direct {v3, v8, v13, v11, v15}, Lz1/c$b$a;-><init>(Lz1/c$a;III)V

    .line 926
    .line 927
    .line 928
    invoke-virtual {v14, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 929
    .line 930
    .line 931
    goto :goto_d

    .line 932
    :cond_1e
    move-object v10, v3

    .line 933
    move-object/from16 p1, v4

    .line 934
    .line 935
    move v4, v8

    .line 936
    :goto_d
    add-int/2addr v9, v0

    .line 937
    move v8, v4

    .line 938
    move-object v3, v10

    .line 939
    move-object/from16 v4, p1

    .line 940
    .line 941
    goto/16 :goto_1

    .line 942
    .line 943
    :cond_1f
    invoke-virtual {v5}, Lz1/c$b;->i()Lz1/c;

    .line 944
    .line 945
    .line 946
    move-result-object v0

    .line 947
    return-object v0
.end method
