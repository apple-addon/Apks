.class public final synthetic Lmh/L;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:J

.field public final synthetic b:Lkotlin/jvm/internal/C;

.field public final synthetic c:Lmh/M;

.field public final synthetic d:LV0/v;

.field public final synthetic e:Landroid/content/Context;


# direct methods
.method public synthetic constructor <init>(JLkotlin/jvm/internal/C;Lmh/M;LV0/v;Landroid/content/Context;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-wide p1, p0, Lmh/L;->a:J

    .line 5
    .line 6
    iput-object p3, p0, Lmh/L;->b:Lkotlin/jvm/internal/C;

    .line 7
    .line 8
    iput-object p4, p0, Lmh/L;->c:Lmh/M;

    .line 9
    .line 10
    iput-object p5, p0, Lmh/L;->d:LV0/v;

    .line 11
    .line 12
    iput-object p6, p0, Lmh/L;->e:Landroid/content/Context;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 28

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    check-cast v1, LX0/e;

    .line 6
    .line 7
    const-string v2, "$this$record"

    .line 8
    .line 9
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    iget-wide v8, v0, Lmh/L;->a:J

    .line 13
    .line 14
    const-wide v10, -0x7fffffff80000000L    # -1.0609978955E-314

    .line 15
    .line 16
    .line 17
    .line 18
    .line 19
    xor-long v2, v8, v10

    .line 20
    .line 21
    invoke-interface {v1}, LX0/e;->c()J

    .line 22
    .line 23
    .line 24
    move-result-wide v4

    .line 25
    iget-object v6, v0, Lmh/L;->b:Lkotlin/jvm/internal/C;

    .line 26
    .line 27
    iget v6, v6, Lkotlin/jvm/internal/C;->a:F

    .line 28
    .line 29
    invoke-static {v4, v5, v6}, LU0/f;->f(JF)J

    .line 30
    .line 31
    .line 32
    move-result-wide v4

    .line 33
    iget-object v12, v0, Lmh/L;->c:Lmh/M;

    .line 34
    .line 35
    iget-object v6, v12, Lmh/M;->a:Lmh/k;

    .line 36
    .line 37
    invoke-static {v6}, Lmh/m;->i(Lmh/k;)Z

    .line 38
    .line 39
    .line 40
    move-result v6

    .line 41
    new-instance v7, LFj/n;

    .line 42
    .line 43
    const/16 v13, 0xa

    .line 44
    .line 45
    invoke-direct {v7, v12, v13}, LFj/n;-><init>(Ljava/lang/Object;I)V

    .line 46
    .line 47
    .line 48
    invoke-static/range {v1 .. v7}, Lmh/d;->b(LX0/e;JJZLoi/l;)V

    .line 49
    .line 50
    .line 51
    invoke-interface {v1}, LX0/e;->c()J

    .line 52
    .line 53
    .line 54
    move-result-wide v4

    .line 55
    const/16 v6, 0x20

    .line 56
    .line 57
    shr-long v13, v8, v6

    .line 58
    .line 59
    long-to-int v7, v13

    .line 60
    invoke-static {v7}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 61
    .line 62
    .line 63
    move-result v7

    .line 64
    const/4 v13, 0x0

    .line 65
    invoke-static {v7, v13}, Ljava/lang/Math;->max(FF)F

    .line 66
    .line 67
    .line 68
    move-result v7

    .line 69
    const/4 v14, 0x2

    .line 70
    int-to-float v14, v14

    .line 71
    mul-float/2addr v7, v14

    .line 72
    const-wide v15, 0xffffffffL

    .line 73
    .line 74
    .line 75
    .line 76
    .line 77
    move/from16 p1, v6

    .line 78
    .line 79
    move/from16 v17, v7

    .line 80
    .line 81
    and-long v6, v8, v15

    .line 82
    .line 83
    long-to-int v6, v6

    .line 84
    invoke-static {v6}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 85
    .line 86
    .line 87
    move-result v6

    .line 88
    invoke-static {v6, v13}, Ljava/lang/Math;->max(FF)F

    .line 89
    .line 90
    .line 91
    move-result v6

    .line 92
    mul-float/2addr v6, v14

    .line 93
    move-wide/from16 v18, v10

    .line 94
    .line 95
    shr-long v10, v4, p1

    .line 96
    .line 97
    long-to-int v7, v10

    .line 98
    invoke-static {v7}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 99
    .line 100
    .line 101
    move-result v7

    .line 102
    add-float v7, v7, v17

    .line 103
    .line 104
    and-long/2addr v4, v15

    .line 105
    long-to-int v4, v4

    .line 106
    invoke-static {v4}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 107
    .line 108
    .line 109
    move-result v4

    .line 110
    add-float/2addr v4, v6

    .line 111
    invoke-static {v7}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 112
    .line 113
    .line 114
    move-result v5

    .line 115
    int-to-long v5, v5

    .line 116
    invoke-static {v4}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 117
    .line 118
    .line 119
    move-result v4

    .line 120
    int-to-long v10, v4

    .line 121
    shl-long v4, v5, p1

    .line 122
    .line 123
    and-long v6, v10, v15

    .line 124
    .line 125
    or-long/2addr v6, v4

    .line 126
    iget-object v4, v12, Lmh/M;->a:Lmh/k;

    .line 127
    .line 128
    invoke-static {v4}, Lmh/m;->g(Lmh/k;)F

    .line 129
    .line 130
    .line 131
    move-result v5

    .line 132
    cmpl-float v10, v5, v13

    .line 133
    .line 134
    const-wide v20, 0x7f8000007f800000L    # 1.404448428688076E306

    .line 135
    .line 136
    .line 137
    .line 138
    .line 139
    const-wide v22, 0x100000001L

    .line 140
    .line 141
    .line 142
    .line 143
    .line 144
    const-wide/16 v13, 0x0

    .line 145
    .line 146
    if-lez v10, :cond_1

    .line 147
    .line 148
    and-long v10, v2, v20

    .line 149
    .line 150
    xor-long v10, v10, v20

    .line 151
    .line 152
    sub-long v10, v10, v22

    .line 153
    .line 154
    and-long v10, v10, v18

    .line 155
    .line 156
    cmp-long v10, v10, v13

    .line 157
    .line 158
    iget-object v11, v0, Lmh/L;->e:Landroid/content/Context;

    .line 159
    .line 160
    move-wide/from16 v24, v15

    .line 161
    .line 162
    if-nez v10, :cond_0

    .line 163
    .line 164
    invoke-static {v2, v3, v13, v14}, LU0/c;->b(JJ)Z

    .line 165
    .line 166
    .line 167
    move-result v10

    .line 168
    if-nez v10, :cond_0

    .line 169
    .line 170
    shr-long v13, v2, p1

    .line 171
    .line 172
    long-to-int v10, v13

    .line 173
    invoke-static {v10}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 174
    .line 175
    .line 176
    move-result v10

    .line 177
    and-long v13, v2, v24

    .line 178
    .line 179
    long-to-int v13, v13

    .line 180
    invoke-static {v13}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 181
    .line 182
    .line 183
    move-result v13

    .line 184
    invoke-interface {v1}, LX0/e;->E1()LX0/a$b;

    .line 185
    .line 186
    .line 187
    move-result-object v14

    .line 188
    iget-object v14, v14, LX0/a$b;->a:LX0/b;

    .line 189
    .line 190
    invoke-virtual {v14, v10, v13}, LX0/b;->a(FF)V

    .line 191
    .line 192
    .line 193
    :try_start_0
    sget-object v14, Lmh/C;->a:LE5/b;

    .line 194
    .line 195
    invoke-static {v14}, Lmh/C;->a(LE5/b;)LV0/W;

    .line 196
    .line 197
    .line 198
    move-result-object v15
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_3

    .line 199
    :try_start_1
    invoke-interface {v15}, LV0/W;->h()V

    .line 200
    .line 201
    .line 202
    invoke-static {v5, v11}, Lmh/J;->c(FLandroid/content/Context;)Landroid/graphics/Bitmap;

    .line 203
    .line 204
    .line 205
    move-result-object v5

    .line 206
    new-instance v11, Landroid/graphics/BitmapShader;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 207
    .line 208
    move-object/from16 v26, v1

    .line 209
    .line 210
    :try_start_2
    sget-object v1, Landroid/graphics/Shader$TileMode;->REPEAT:Landroid/graphics/Shader$TileMode;

    .line 211
    .line 212
    invoke-direct {v11, v5, v1, v1}, Landroid/graphics/BitmapShader;-><init>(Landroid/graphics/Bitmap;Landroid/graphics/Shader$TileMode;Landroid/graphics/Shader$TileMode;)V

    .line 213
    .line 214
    .line 215
    invoke-interface {v15, v11}, LV0/W;->f(Landroid/graphics/Shader;)V

    .line 216
    .line 217
    .line 218
    const/16 v1, 0x9

    .line 219
    .line 220
    invoke-interface {v15, v1}, LV0/W;->e(I)V

    .line 221
    .line 222
    .line 223
    invoke-interface/range {v26 .. v26}, LX0/e;->E1()LX0/a$b;

    .line 224
    .line 225
    .line 226
    move-result-object v1

    .line 227
    invoke-virtual {v1}, LX0/a$b;->a()LV0/x;

    .line 228
    .line 229
    .line 230
    move-result-object v1

    .line 231
    move-object/from16 v27, v4

    .line 232
    .line 233
    const-wide/16 v4, 0x0

    .line 234
    .line 235
    invoke-static {v4, v5, v6, v7}, LL0/a;->e(JJ)LU0/d;

    .line 236
    .line 237
    .line 238
    move-result-object v11

    .line 239
    invoke-interface {v1, v11, v15}, LV0/x;->s(LU0/d;LV0/W;)V

    .line 240
    .line 241
    .line 242
    sget-object v1, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 243
    .line 244
    :try_start_3
    invoke-interface {v15}, LV0/W;->d()Landroid/graphics/Paint;

    .line 245
    .line 246
    .line 247
    move-result-object v1

    .line 248
    invoke-virtual {v1}, Landroid/graphics/Paint;->reset()V

    .line 249
    .line 250
    .line 251
    invoke-virtual {v14, v15}, LE5/b;->a(LV0/W;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 252
    .line 253
    .line 254
    invoke-interface/range {v26 .. v26}, LX0/e;->E1()LX0/a$b;

    .line 255
    .line 256
    .line 257
    move-result-object v1

    .line 258
    iget-object v1, v1, LX0/a$b;->a:LX0/b;

    .line 259
    .line 260
    neg-float v4, v10

    .line 261
    neg-float v5, v13

    .line 262
    invoke-virtual {v1, v4, v5}, LX0/b;->a(FF)V

    .line 263
    .line 264
    .line 265
    goto/16 :goto_2

    .line 266
    .line 267
    :catchall_0
    move-exception v0

    .line 268
    goto :goto_0

    .line 269
    :catchall_1
    move-exception v0

    .line 270
    move-object/from16 v26, v1

    .line 271
    .line 272
    :goto_0
    :try_start_4
    invoke-interface {v15}, LV0/W;->d()Landroid/graphics/Paint;

    .line 273
    .line 274
    .line 275
    move-result-object v1

    .line 276
    invoke-virtual {v1}, Landroid/graphics/Paint;->reset()V

    .line 277
    .line 278
    .line 279
    invoke-virtual {v14, v15}, LE5/b;->a(LV0/W;)V

    .line 280
    .line 281
    .line 282
    throw v0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 283
    :catchall_2
    move-exception v0

    .line 284
    goto :goto_1

    .line 285
    :catchall_3
    move-exception v0

    .line 286
    move-object/from16 v26, v1

    .line 287
    .line 288
    :goto_1
    invoke-interface/range {v26 .. v26}, LX0/e;->E1()LX0/a$b;

    .line 289
    .line 290
    .line 291
    move-result-object v1

    .line 292
    iget-object v1, v1, LX0/a$b;->a:LX0/b;

    .line 293
    .line 294
    neg-float v2, v10

    .line 295
    neg-float v3, v13

    .line 296
    invoke-virtual {v1, v2, v3}, LX0/b;->a(FF)V

    .line 297
    .line 298
    .line 299
    throw v0

    .line 300
    :cond_0
    move-object/from16 v26, v1

    .line 301
    .line 302
    move-object/from16 v27, v4

    .line 303
    .line 304
    sget-object v1, Lmh/C;->a:LE5/b;

    .line 305
    .line 306
    invoke-static {v1}, Lmh/C;->a(LE5/b;)LV0/W;

    .line 307
    .line 308
    .line 309
    move-result-object v4

    .line 310
    :try_start_5
    invoke-interface {v4}, LV0/W;->h()V

    .line 311
    .line 312
    .line 313
    invoke-static {v5, v11}, Lmh/J;->c(FLandroid/content/Context;)Landroid/graphics/Bitmap;

    .line 314
    .line 315
    .line 316
    move-result-object v5

    .line 317
    new-instance v10, Landroid/graphics/BitmapShader;

    .line 318
    .line 319
    sget-object v11, Landroid/graphics/Shader$TileMode;->REPEAT:Landroid/graphics/Shader$TileMode;

    .line 320
    .line 321
    invoke-direct {v10, v5, v11, v11}, Landroid/graphics/BitmapShader;-><init>(Landroid/graphics/Bitmap;Landroid/graphics/Shader$TileMode;Landroid/graphics/Shader$TileMode;)V

    .line 322
    .line 323
    .line 324
    invoke-interface {v4, v10}, LV0/W;->f(Landroid/graphics/Shader;)V

    .line 325
    .line 326
    .line 327
    const/16 v5, 0x9

    .line 328
    .line 329
    invoke-interface {v4, v5}, LV0/W;->e(I)V

    .line 330
    .line 331
    .line 332
    invoke-interface/range {v26 .. v26}, LX0/e;->E1()LX0/a$b;

    .line 333
    .line 334
    .line 335
    move-result-object v5

    .line 336
    invoke-virtual {v5}, LX0/a$b;->a()LV0/x;

    .line 337
    .line 338
    .line 339
    move-result-object v5

    .line 340
    const-wide/16 v10, 0x0

    .line 341
    .line 342
    invoke-static {v10, v11, v6, v7}, LL0/a;->e(JJ)LU0/d;

    .line 343
    .line 344
    .line 345
    move-result-object v13

    .line 346
    invoke-interface {v5, v13, v4}, LV0/x;->s(LU0/d;LV0/W;)V

    .line 347
    .line 348
    .line 349
    sget-object v5, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_4

    .line 350
    .line 351
    invoke-interface {v4}, LV0/W;->d()Landroid/graphics/Paint;

    .line 352
    .line 353
    .line 354
    move-result-object v5

    .line 355
    invoke-virtual {v5}, Landroid/graphics/Paint;->reset()V

    .line 356
    .line 357
    .line 358
    invoke-virtual {v1, v4}, LE5/b;->a(LV0/W;)V

    .line 359
    .line 360
    .line 361
    goto :goto_2

    .line 362
    :catchall_4
    move-exception v0

    .line 363
    invoke-interface {v4}, LV0/W;->d()Landroid/graphics/Paint;

    .line 364
    .line 365
    .line 366
    move-result-object v2

    .line 367
    invoke-virtual {v2}, Landroid/graphics/Paint;->reset()V

    .line 368
    .line 369
    .line 370
    invoke-virtual {v1, v4}, LE5/b;->a(LV0/W;)V

    .line 371
    .line 372
    .line 373
    throw v0

    .line 374
    :cond_1
    move-object/from16 v26, v1

    .line 375
    .line 376
    move-object/from16 v27, v4

    .line 377
    .line 378
    move-wide/from16 v24, v15

    .line 379
    .line 380
    :goto_2
    and-long v4, v2, v20

    .line 381
    .line 382
    xor-long v4, v4, v20

    .line 383
    .line 384
    sub-long v4, v4, v22

    .line 385
    .line 386
    and-long v4, v4, v18

    .line 387
    .line 388
    const-wide/16 v10, 0x0

    .line 389
    .line 390
    cmp-long v1, v4, v10

    .line 391
    .line 392
    iget-object v0, v0, Lmh/L;->d:LV0/v;

    .line 393
    .line 394
    if-nez v1, :cond_3

    .line 395
    .line 396
    invoke-static {v2, v3, v10, v11}, LU0/c;->b(JJ)Z

    .line 397
    .line 398
    .line 399
    move-result v1

    .line 400
    if-nez v1, :cond_3

    .line 401
    .line 402
    shr-long v4, v2, p1

    .line 403
    .line 404
    long-to-int v1, v4

    .line 405
    invoke-static {v1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 406
    .line 407
    .line 408
    move-result v10

    .line 409
    and-long v1, v2, v24

    .line 410
    .line 411
    long-to-int v1, v1

    .line 412
    invoke-static {v1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 413
    .line 414
    .line 415
    move-result v11

    .line 416
    invoke-interface/range {v26 .. v26}, LX0/e;->E1()LX0/a$b;

    .line 417
    .line 418
    .line 419
    move-result-object v1

    .line 420
    iget-object v1, v1, LX0/a$b;->a:LX0/b;

    .line 421
    .line 422
    invoke-virtual {v1, v10, v11}, LX0/b;->a(FF)V

    .line 423
    .line 424
    .line 425
    :try_start_6
    invoke-static/range {v27 .. v27}, Lmh/m;->h(Lmh/k;)Ljava/util/List;

    .line 426
    .line 427
    .line 428
    move-result-object v1

    .line 429
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 430
    .line 431
    .line 432
    move-result-object v13

    .line 433
    :goto_3
    invoke-interface {v13}, Ljava/util/Iterator;->hasNext()Z

    .line 434
    .line 435
    .line 436
    move-result v1

    .line 437
    if-eqz v1, :cond_2

    .line 438
    .line 439
    invoke-interface {v13}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 440
    .line 441
    .line 442
    move-result-object v1

    .line 443
    move-object v2, v1

    .line 444
    check-cast v2, Lmh/z;

    .line 445
    .line 446
    iget-object v3, v12, Lmh/M;->a:Lmh/k;
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_6

    .line 447
    .line 448
    move-wide v4, v8

    .line 449
    move-object/from16 v1, v26

    .line 450
    .line 451
    move-object v8, v0

    .line 452
    :try_start_7
    invoke-static/range {v1 .. v8}, Lmh/d;->c(LX0/e;Lmh/z;Lo1/h;JJLV0/v;)V
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_5

    .line 453
    .line 454
    .line 455
    move-object/from16 v26, v1

    .line 456
    .line 457
    move-object v0, v8

    .line 458
    move-wide v8, v4

    .line 459
    goto :goto_3

    .line 460
    :catchall_5
    move-exception v0

    .line 461
    goto :goto_4

    .line 462
    :catchall_6
    move-exception v0

    .line 463
    move-object/from16 v1, v26

    .line 464
    .line 465
    goto :goto_4

    .line 466
    :cond_2
    move-object v8, v0

    .line 467
    move-object/from16 v1, v26

    .line 468
    .line 469
    invoke-interface {v1}, LX0/e;->E1()LX0/a$b;

    .line 470
    .line 471
    .line 472
    move-result-object v0

    .line 473
    iget-object v0, v0, LX0/a$b;->a:LX0/b;

    .line 474
    .line 475
    neg-float v2, v10

    .line 476
    neg-float v3, v11

    .line 477
    invoke-virtual {v0, v2, v3}, LX0/b;->a(FF)V

    .line 478
    .line 479
    .line 480
    goto :goto_6

    .line 481
    :goto_4
    invoke-interface {v1}, LX0/e;->E1()LX0/a$b;

    .line 482
    .line 483
    .line 484
    move-result-object v1

    .line 485
    iget-object v1, v1, LX0/a$b;->a:LX0/b;

    .line 486
    .line 487
    neg-float v2, v10

    .line 488
    neg-float v3, v11

    .line 489
    invoke-virtual {v1, v2, v3}, LX0/b;->a(FF)V

    .line 490
    .line 491
    .line 492
    throw v0

    .line 493
    :cond_3
    move-wide v4, v8

    .line 494
    move-object/from16 v1, v26

    .line 495
    .line 496
    move-object v8, v0

    .line 497
    invoke-static/range {v27 .. v27}, Lmh/m;->h(Lmh/k;)Ljava/util/List;

    .line 498
    .line 499
    .line 500
    move-result-object v0

    .line 501
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 502
    .line 503
    .line 504
    move-result-object v0

    .line 505
    :goto_5
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 506
    .line 507
    .line 508
    move-result v2

    .line 509
    if-eqz v2, :cond_4

    .line 510
    .line 511
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 512
    .line 513
    .line 514
    move-result-object v2

    .line 515
    check-cast v2, Lmh/z;

    .line 516
    .line 517
    iget-object v3, v12, Lmh/M;->a:Lmh/k;

    .line 518
    .line 519
    invoke-static/range {v1 .. v8}, Lmh/d;->c(LX0/e;Lmh/z;Lo1/h;JJLV0/v;)V

    .line 520
    .line 521
    .line 522
    goto :goto_5

    .line 523
    :cond_4
    :goto_6
    if-eqz v8, :cond_5

    .line 524
    .line 525
    invoke-interface {v1}, LX0/e;->c()J

    .line 526
    .line 527
    .line 528
    move-result-wide v5

    .line 529
    const/4 v9, 0x0

    .line 530
    const/4 v10, 0x6

    .line 531
    const-wide/16 v3, 0x0

    .line 532
    .line 533
    const/4 v7, 0x0

    .line 534
    move-object v2, v8

    .line 535
    const/4 v8, 0x0

    .line 536
    const/16 v11, 0x3a

    .line 537
    .line 538
    invoke-static/range {v1 .. v11}, LX0/e;->J1(LX0/e;LV0/v;JJFLX0/f;LV0/z;II)V

    .line 539
    .line 540
    .line 541
    :cond_5
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 542
    .line 543
    return-object v0
.end method
