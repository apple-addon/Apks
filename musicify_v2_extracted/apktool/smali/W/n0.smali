.class public final LW/n0;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:F

.field public static final b:F

.field public static final c:F


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const/16 v0, 0x9c4

    .line 2
    .line 3
    int-to-float v0, v0

    .line 4
    sput v0, LW/n0;->a:F

    .line 5
    .line 6
    const/16 v0, 0x5dc

    .line 7
    .line 8
    int-to-float v0, v0

    .line 9
    sput v0, LW/n0;->b:F

    .line 10
    .line 11
    const/16 v0, 0x32

    .line 12
    .line 13
    int-to-float v0, v0

    .line 14
    sput v0, LW/n0;->c:F

    .line 15
    .line 16
    return-void
.end method

.method public static final a(LW/j0;IILO1/c;Lgi/c;)Ljava/lang/Object;
    .locals 27

    .line 1
    move/from16 v1, p1

    .line 2
    .line 3
    move-object/from16 v0, p3

    .line 4
    .line 5
    move-object/from16 v2, p4

    .line 6
    .line 7
    instance-of v3, v2, LW/m0;

    .line 8
    .line 9
    if-eqz v3, :cond_0

    .line 10
    .line 11
    move-object v3, v2

    .line 12
    check-cast v3, LW/m0;

    .line 13
    .line 14
    iget v4, v3, LW/m0;->x:I

    .line 15
    .line 16
    const/high16 v5, -0x80000000

    .line 17
    .line 18
    and-int v6, v4, v5

    .line 19
    .line 20
    if-eqz v6, :cond_0

    .line 21
    .line 22
    sub-int/2addr v4, v5

    .line 23
    iput v4, v3, LW/m0;->x:I

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    new-instance v3, LW/m0;

    .line 27
    .line 28
    invoke-direct {v3, v2}, Lgi/c;-><init>(Lkotlin/coroutines/Continuation;)V

    .line 29
    .line 30
    .line 31
    :goto_0
    iget-object v2, v3, LW/m0;->l:Ljava/lang/Object;

    .line 32
    .line 33
    sget-object v4, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 34
    .line 35
    iget v5, v3, LW/m0;->x:I

    .line 36
    .line 37
    const/16 v6, 0x1e

    .line 38
    .line 39
    const/4 v7, 0x0

    .line 40
    const/4 v8, 0x2

    .line 41
    const/4 v10, 0x1

    .line 42
    if-eqz v5, :cond_3

    .line 43
    .line 44
    if-eq v5, v10, :cond_2

    .line 45
    .line 46
    if-ne v5, v8, :cond_1

    .line 47
    .line 48
    iget v0, v3, LW/m0;->e:I

    .line 49
    .line 50
    iget-object v1, v3, LW/m0;->a:LW/j0;

    .line 51
    .line 52
    invoke-static {v2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 53
    .line 54
    .line 55
    goto/16 :goto_d

    .line 56
    .line 57
    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 58
    .line 59
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 60
    .line 61
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 62
    .line 63
    .line 64
    throw v0

    .line 65
    :cond_2
    iget v0, v3, LW/m0;->g:I

    .line 66
    .line 67
    iget v1, v3, LW/m0;->k:F

    .line 68
    .line 69
    iget v5, v3, LW/m0;->j:F

    .line 70
    .line 71
    iget v11, v3, LW/m0;->h:F

    .line 72
    .line 73
    iget v12, v3, LW/m0;->f:I

    .line 74
    .line 75
    iget v13, v3, LW/m0;->e:I

    .line 76
    .line 77
    iget-object v14, v3, LW/m0;->d:Lkotlin/jvm/internal/D;

    .line 78
    .line 79
    iget-object v15, v3, LW/m0;->c:Lkotlin/jvm/internal/F;

    .line 80
    .line 81
    iget-object v9, v3, LW/m0;->b:Lkotlin/jvm/internal/B;

    .line 82
    .line 83
    iget-object v8, v3, LW/m0;->a:LW/j0;

    .line 84
    .line 85
    :try_start_0
    invoke-static {v2}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch LW/h; {:try_start_0 .. :try_end_0} :catch_0

    .line 86
    .line 87
    .line 88
    move v6, v5

    .line 89
    move/from16 v25, v12

    .line 90
    .line 91
    move v2, v13

    .line 92
    move-object v12, v14

    .line 93
    move-object v5, v3

    .line 94
    move v3, v1

    .line 95
    move-object v1, v8

    .line 96
    move-object v8, v9

    .line 97
    move-object v9, v15

    .line 98
    goto/16 :goto_7

    .line 99
    .line 100
    :catch_0
    move-exception v0

    .line 101
    move v6, v13

    .line 102
    goto/16 :goto_a

    .line 103
    .line 104
    :cond_3
    invoke-static {v2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 105
    .line 106
    .line 107
    int-to-float v2, v1

    .line 108
    cmpl-float v2, v2, v7

    .line 109
    .line 110
    if-ltz v2, :cond_4

    .line 111
    .line 112
    goto :goto_1

    .line 113
    :cond_4
    const-string v2, "Index should be non-negative"

    .line 114
    .line 115
    invoke-static {v2}, LR/d;->a(Ljava/lang/String;)V

    .line 116
    .line 117
    .line 118
    :goto_1
    :try_start_1
    sget v2, LW/n0;->a:F

    .line 119
    .line 120
    invoke-interface {v0, v2}, LO1/c;->A1(F)F

    .line 121
    .line 122
    .line 123
    move-result v2

    .line 124
    sget v5, LW/n0;->b:F

    .line 125
    .line 126
    invoke-interface {v0, v5}, LO1/c;->A1(F)F

    .line 127
    .line 128
    .line 129
    move-result v5

    .line 130
    sget v8, LW/n0;->c:F

    .line 131
    .line 132
    invoke-interface {v0, v8}, LO1/c;->A1(F)F

    .line 133
    .line 134
    .line 135
    move-result v0

    .line 136
    new-instance v8, Lkotlin/jvm/internal/B;

    .line 137
    .line 138
    invoke-direct {v8}, Lkotlin/jvm/internal/B;-><init>()V

    .line 139
    .line 140
    .line 141
    iput-boolean v10, v8, Lkotlin/jvm/internal/B;->a:Z

    .line 142
    .line 143
    new-instance v9, Lkotlin/jvm/internal/F;

    .line 144
    .line 145
    invoke-direct {v9}, Lkotlin/jvm/internal/F;-><init>()V

    .line 146
    .line 147
    .line 148
    invoke-static {v7, v7, v6}, LGj/p;->b(FFI)LI/n;

    .line 149
    .line 150
    .line 151
    move-result-object v11

    .line 152
    iput-object v11, v9, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 153
    .line 154
    invoke-static/range {p0 .. p1}, LW/n0;->c(LW/j0;I)Z

    .line 155
    .line 156
    .line 157
    move-result v11

    .line 158
    if-nez v11, :cond_c

    .line 159
    .line 160
    invoke-interface/range {p0 .. p0}, LW/j0;->u()I

    .line 161
    .line 162
    .line 163
    move-result v11

    .line 164
    if-le v1, v11, :cond_5

    .line 165
    .line 166
    move v11, v10

    .line 167
    goto :goto_2

    .line 168
    :cond_5
    const/4 v11, 0x0

    .line 169
    :goto_2
    new-instance v12, Lkotlin/jvm/internal/D;

    .line 170
    .line 171
    invoke-direct {v12}, Lkotlin/jvm/internal/D;-><init>()V

    .line 172
    .line 173
    .line 174
    iput v10, v12, Lkotlin/jvm/internal/D;->a:I
    :try_end_1
    .catch LW/h; {:try_start_1 .. :try_end_1} :catch_8

    .line 175
    .line 176
    move/from16 v25, p2

    .line 177
    .line 178
    move/from16 v23, v5

    .line 179
    .line 180
    move-object v5, v3

    .line 181
    move v3, v0

    .line 182
    move v0, v11

    .line 183
    move v11, v2

    .line 184
    move v2, v1

    .line 185
    move-object/from16 v1, p0

    .line 186
    .line 187
    :goto_3
    move-object/from16 v24, v12

    .line 188
    .line 189
    :try_start_2
    iget-boolean v12, v8, Lkotlin/jvm/internal/B;->a:Z

    .line 190
    .line 191
    if-eqz v12, :cond_f

    .line 192
    .line 193
    invoke-interface {v1}, LW/j0;->getItemCount()I

    .line 194
    .line 195
    .line 196
    move-result v12
    :try_end_2
    .catch LW/h; {:try_start_2 .. :try_end_2} :catch_6

    .line 197
    if-lez v12, :cond_f

    .line 198
    .line 199
    :try_start_3
    invoke-interface {v1, v2}, LW/j0;->b(I)I

    .line 200
    .line 201
    .line 202
    move-result v12
    :try_end_3
    .catch LW/h; {:try_start_3 .. :try_end_3} :catch_7

    .line 203
    :try_start_4
    invoke-static {v12}, Ljava/lang/Math;->abs(I)I

    .line 204
    .line 205
    .line 206
    move-result v13
    :try_end_4
    .catch LW/h; {:try_start_4 .. :try_end_4} :catch_6

    .line 207
    int-to-float v13, v13

    .line 208
    cmpg-float v13, v13, v11

    .line 209
    .line 210
    if-gez v13, :cond_7

    .line 211
    .line 212
    int-to-float v12, v12

    .line 213
    :try_start_5
    invoke-static {v12}, Ljava/lang/Math;->abs(F)F

    .line 214
    .line 215
    .line 216
    move-result v12

    .line 217
    invoke-static {v12, v3}, Ljava/lang/Math;->max(FF)F

    .line 218
    .line 219
    .line 220
    move-result v12
    :try_end_5
    .catch LW/h; {:try_start_5 .. :try_end_5} :catch_1

    .line 221
    if-eqz v0, :cond_6

    .line 222
    .line 223
    goto :goto_4

    .line 224
    :cond_6
    neg-float v12, v12

    .line 225
    goto :goto_4

    .line 226
    :catch_1
    move-exception v0

    .line 227
    move-object v8, v1

    .line 228
    move v6, v2

    .line 229
    move-object v3, v5

    .line 230
    goto/16 :goto_a

    .line 231
    .line 232
    :cond_7
    if-eqz v0, :cond_8

    .line 233
    .line 234
    move v12, v11

    .line 235
    goto :goto_4

    .line 236
    :cond_8
    neg-float v12, v11

    .line 237
    :goto_4
    :try_start_6
    iget-object v13, v9, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 238
    .line 239
    check-cast v13, LI/n;

    .line 240
    .line 241
    invoke-static {v13, v7, v7, v6}, LGj/p;->e(LI/n;FFI)LI/n;

    .line 242
    .line 243
    .line 244
    move-result-object v13

    .line 245
    iput-object v13, v9, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 246
    .line 247
    new-instance v20, Lkotlin/jvm/internal/C;

    .line 248
    .line 249
    invoke-direct/range {v20 .. v20}, Lkotlin/jvm/internal/C;-><init>()V

    .line 250
    .line 251
    .line 252
    iget-object v13, v9, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 253
    .line 254
    check-cast v13, LI/n;
    :try_end_6
    .catch LW/h; {:try_start_6 .. :try_end_6} :catch_6

    .line 255
    .line 256
    :try_start_7
    new-instance v14, Ljava/lang/Float;

    .line 257
    .line 258
    invoke-direct {v14, v12}, Ljava/lang/Float;-><init>(F)V
    :try_end_7
    .catch LW/h; {:try_start_7 .. :try_end_7} :catch_7

    .line 259
    .line 260
    .line 261
    :try_start_8
    iget-object v15, v9, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 262
    .line 263
    check-cast v15, LI/n;

    .line 264
    .line 265
    invoke-virtual {v15}, LI/n;->d()Ljava/lang/Object;

    .line 266
    .line 267
    .line 268
    move-result-object v15

    .line 269
    check-cast v15, Ljava/lang/Number;

    .line 270
    .line 271
    invoke-virtual {v15}, Ljava/lang/Number;->floatValue()F

    .line 272
    .line 273
    .line 274
    move-result v15

    .line 275
    cmpg-float v15, v15, v7

    .line 276
    .line 277
    if-nez v15, :cond_9

    .line 278
    .line 279
    move v15, v10

    .line 280
    goto :goto_5

    .line 281
    :cond_9
    const/4 v15, 0x0

    .line 282
    :goto_5
    xor-int/2addr v15, v10

    .line 283
    if-eqz v0, :cond_a

    .line 284
    .line 285
    move/from16 v22, v10

    .line 286
    .line 287
    goto :goto_6

    .line 288
    :cond_a
    const/16 v22, 0x0

    .line 289
    .line 290
    :goto_6
    new-instance v16, LW/k0;
    :try_end_8
    .catch LW/h; {:try_start_8 .. :try_end_8} :catch_6

    .line 291
    .line 292
    move-object/from16 v17, v1

    .line 293
    .line 294
    move/from16 v18, v2

    .line 295
    .line 296
    move-object/from16 v21, v8

    .line 297
    .line 298
    move-object/from16 v26, v9

    .line 299
    .line 300
    move/from16 v19, v12

    .line 301
    .line 302
    :try_start_9
    invoke-direct/range {v16 .. v26}, LW/k0;-><init>(LW/j0;IFLkotlin/jvm/internal/C;Lkotlin/jvm/internal/B;ZFLkotlin/jvm/internal/D;ILkotlin/jvm/internal/F;)V
    :try_end_9
    .catch LW/h; {:try_start_9 .. :try_end_9} :catch_5

    .line 303
    .line 304
    .line 305
    move-object/from16 v8, v17

    .line 306
    .line 307
    move/from16 v6, v18

    .line 308
    .line 309
    move-object/from16 v9, v21

    .line 310
    .line 311
    move/from16 v1, v23

    .line 312
    .line 313
    move-object/from16 v12, v24

    .line 314
    .line 315
    move/from16 v7, v25

    .line 316
    .line 317
    move-object/from16 v2, v26

    .line 318
    .line 319
    :try_start_a
    iput-object v8, v5, LW/m0;->a:LW/j0;

    .line 320
    .line 321
    iput-object v9, v5, LW/m0;->b:Lkotlin/jvm/internal/B;

    .line 322
    .line 323
    iput-object v2, v5, LW/m0;->c:Lkotlin/jvm/internal/F;

    .line 324
    .line 325
    iput-object v12, v5, LW/m0;->d:Lkotlin/jvm/internal/D;
    :try_end_a
    .catch LW/h; {:try_start_a .. :try_end_a} :catch_4

    .line 326
    .line 327
    :try_start_b
    iput v6, v5, LW/m0;->e:I

    .line 328
    .line 329
    iput v7, v5, LW/m0;->f:I

    .line 330
    .line 331
    iput v11, v5, LW/m0;->h:F

    .line 332
    .line 333
    iput v1, v5, LW/m0;->j:F

    .line 334
    .line 335
    iput v3, v5, LW/m0;->k:F

    .line 336
    .line 337
    iput v0, v5, LW/m0;->g:I

    .line 338
    .line 339
    iput v10, v5, LW/m0;->x:I
    :try_end_b
    .catch LW/h; {:try_start_b .. :try_end_b} :catch_3

    .line 340
    .line 341
    const/16 v18, 0x0

    .line 342
    .line 343
    const/16 v22, 0x2

    .line 344
    .line 345
    move-object/from16 v21, v5

    .line 346
    .line 347
    move-object/from16 v17, v14

    .line 348
    .line 349
    move/from16 v19, v15

    .line 350
    .line 351
    move-object/from16 v20, v16

    .line 352
    .line 353
    move-object/from16 v16, v13

    .line 354
    .line 355
    :try_start_c
    invoke-static/range {v16 .. v22}, LI/v0;->f(LI/n;Ljava/lang/Float;LI/l;ZLoi/l;Lgi/c;I)Ljava/lang/Object;

    .line 356
    .line 357
    .line 358
    move-result-object v5
    :try_end_c
    .catch LW/h; {:try_start_c .. :try_end_c} :catch_2

    .line 359
    if-ne v5, v4, :cond_b

    .line 360
    .line 361
    goto/16 :goto_c

    .line 362
    .line 363
    :cond_b
    move v5, v6

    .line 364
    move v6, v1

    .line 365
    move-object v1, v8

    .line 366
    move-object v8, v9

    .line 367
    move-object v9, v2

    .line 368
    move v2, v5

    .line 369
    move/from16 v25, v7

    .line 370
    .line 371
    move-object/from16 v5, v21

    .line 372
    .line 373
    :goto_7
    :try_start_d
    iget v7, v12, Lkotlin/jvm/internal/D;->a:I

    .line 374
    .line 375
    add-int/2addr v7, v10

    .line 376
    iput v7, v12, Lkotlin/jvm/internal/D;->a:I
    :try_end_d
    .catch LW/h; {:try_start_d .. :try_end_d} :catch_1

    .line 377
    .line 378
    move/from16 v23, v6

    .line 379
    .line 380
    const/16 v6, 0x1e

    .line 381
    .line 382
    const/4 v7, 0x0

    .line 383
    goto/16 :goto_3

    .line 384
    .line 385
    :catch_2
    move-exception v0

    .line 386
    :goto_8
    move-object/from16 v3, v21

    .line 387
    .line 388
    goto :goto_a

    .line 389
    :catch_3
    move-exception v0

    .line 390
    :goto_9
    move-object/from16 v21, v5

    .line 391
    .line 392
    goto :goto_8

    .line 393
    :catch_4
    move-exception v0

    .line 394
    goto :goto_9

    .line 395
    :catch_5
    move-exception v0

    .line 396
    move-object/from16 v21, v5

    .line 397
    .line 398
    move-object/from16 v8, v17

    .line 399
    .line 400
    move/from16 v6, v18

    .line 401
    .line 402
    goto :goto_8

    .line 403
    :catch_6
    move-exception v0

    .line 404
    move-object v8, v1

    .line 405
    move v6, v2

    .line 406
    goto :goto_9

    .line 407
    :catch_7
    move-exception v0

    .line 408
    move-object v8, v1

    .line 409
    move v6, v2

    .line 410
    goto :goto_9

    .line 411
    :catch_8
    move-exception v0

    .line 412
    move-object/from16 v8, p0

    .line 413
    .line 414
    move v6, v1

    .line 415
    goto :goto_a

    .line 416
    :cond_c
    :try_start_e
    invoke-interface/range {p0 .. p1}, LW/j0;->b(I)I

    .line 417
    .line 418
    .line 419
    move-result v0

    .line 420
    new-instance v2, LW/h;

    .line 421
    .line 422
    iget-object v5, v9, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 423
    .line 424
    check-cast v5, LI/n;

    .line 425
    .line 426
    invoke-direct {v2, v0, v5}, LW/h;-><init>(ILI/n;)V

    .line 427
    .line 428
    .line 429
    throw v2
    :try_end_e
    .catch LW/h; {:try_start_e .. :try_end_e} :catch_8

    .line 430
    :goto_a
    iget-object v1, v0, LW/h;->b:LI/n;

    .line 431
    .line 432
    const/16 v2, 0x1e

    .line 433
    .line 434
    const/4 v5, 0x0

    .line 435
    invoke-static {v1, v5, v5, v2}, LGj/p;->e(LI/n;FFI)LI/n;

    .line 436
    .line 437
    .line 438
    move-result-object v16

    .line 439
    iget v0, v0, LW/h;->a:I

    .line 440
    .line 441
    int-to-float v0, v0

    .line 442
    new-instance v1, Lkotlin/jvm/internal/C;

    .line 443
    .line 444
    invoke-direct {v1}, Lkotlin/jvm/internal/C;-><init>()V

    .line 445
    .line 446
    .line 447
    new-instance v2, Ljava/lang/Float;

    .line 448
    .line 449
    invoke-direct {v2, v0}, Ljava/lang/Float;-><init>(F)V

    .line 450
    .line 451
    .line 452
    invoke-virtual/range {v16 .. v16}, LI/n;->d()Ljava/lang/Object;

    .line 453
    .line 454
    .line 455
    move-result-object v5

    .line 456
    check-cast v5, Ljava/lang/Number;

    .line 457
    .line 458
    invoke-virtual {v5}, Ljava/lang/Number;->floatValue()F

    .line 459
    .line 460
    .line 461
    move-result v5

    .line 462
    const/16 v24, 0x0

    .line 463
    .line 464
    cmpg-float v5, v5, v24

    .line 465
    .line 466
    if-nez v5, :cond_d

    .line 467
    .line 468
    move v9, v10

    .line 469
    goto :goto_b

    .line 470
    :cond_d
    const/4 v9, 0x0

    .line 471
    :goto_b
    xor-int/lit8 v19, v9, 0x1

    .line 472
    .line 473
    new-instance v5, LW/l0;

    .line 474
    .line 475
    invoke-direct {v5, v0, v1, v8}, LW/l0;-><init>(FLkotlin/jvm/internal/C;LW/j0;)V

    .line 476
    .line 477
    .line 478
    iput-object v8, v3, LW/m0;->a:LW/j0;

    .line 479
    .line 480
    const/4 v0, 0x0

    .line 481
    iput-object v0, v3, LW/m0;->b:Lkotlin/jvm/internal/B;

    .line 482
    .line 483
    iput-object v0, v3, LW/m0;->c:Lkotlin/jvm/internal/F;

    .line 484
    .line 485
    iput-object v0, v3, LW/m0;->d:Lkotlin/jvm/internal/D;

    .line 486
    .line 487
    iput v6, v3, LW/m0;->e:I

    .line 488
    .line 489
    const/4 v1, 0x2

    .line 490
    iput v1, v3, LW/m0;->x:I

    .line 491
    .line 492
    const/16 v18, 0x0

    .line 493
    .line 494
    const/16 v22, 0x2

    .line 495
    .line 496
    move-object/from16 v17, v2

    .line 497
    .line 498
    move-object/from16 v21, v3

    .line 499
    .line 500
    move-object/from16 v20, v5

    .line 501
    .line 502
    invoke-static/range {v16 .. v22}, LI/v0;->f(LI/n;Ljava/lang/Float;LI/l;ZLoi/l;Lgi/c;I)Ljava/lang/Object;

    .line 503
    .line 504
    .line 505
    move-result-object v0

    .line 506
    if-ne v0, v4, :cond_e

    .line 507
    .line 508
    :goto_c
    return-object v4

    .line 509
    :cond_e
    move v0, v6

    .line 510
    move-object v1, v8

    .line 511
    :goto_d
    invoke-interface {v1, v0}, LW/j0;->d(I)V

    .line 512
    .line 513
    .line 514
    :cond_f
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 515
    .line 516
    return-object v0
.end method

.method public static final b(ZLW/j0;I)Z
    .locals 0

    .line 1
    if-eqz p0, :cond_1

    .line 2
    .line 3
    invoke-interface {p1}, LW/j0;->u()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    if-le p0, p2, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    invoke-interface {p1}, LW/j0;->u()I

    .line 11
    .line 12
    .line 13
    move-result p0

    .line 14
    if-ne p0, p2, :cond_3

    .line 15
    .line 16
    invoke-interface {p1}, LW/j0;->t()I

    .line 17
    .line 18
    .line 19
    move-result p0

    .line 20
    if-lez p0, :cond_3

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_1
    invoke-interface {p1}, LW/j0;->u()I

    .line 24
    .line 25
    .line 26
    move-result p0

    .line 27
    if-ge p0, p2, :cond_2

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_2
    invoke-interface {p1}, LW/j0;->u()I

    .line 31
    .line 32
    .line 33
    move-result p0

    .line 34
    if-ne p0, p2, :cond_3

    .line 35
    .line 36
    invoke-interface {p1}, LW/j0;->t()I

    .line 37
    .line 38
    .line 39
    move-result p0

    .line 40
    if-gez p0, :cond_3

    .line 41
    .line 42
    :goto_0
    const/4 p0, 0x1

    .line 43
    return p0

    .line 44
    :cond_3
    const/4 p0, 0x0

    .line 45
    return p0
.end method

.method public static final c(LW/j0;I)Z
    .locals 2

    .line 1
    invoke-interface {p0}, LW/j0;->u()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-interface {p0}, LW/j0;->a()I

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    const/4 v1, 0x0

    .line 10
    if-gt p1, p0, :cond_0

    .line 11
    .line 12
    if-gt v0, p1, :cond_0

    .line 13
    .line 14
    const/4 p0, 0x1

    .line 15
    return p0

    .line 16
    :cond_0
    return v1
.end method
