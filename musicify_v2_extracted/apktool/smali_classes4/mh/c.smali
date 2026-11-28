.class public final synthetic Lmh/c;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:Lmh/k;

.field public final synthetic b:F

.field public final synthetic c:J


# direct methods
.method public synthetic constructor <init>(Lmh/k;FJ)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lmh/c;->a:Lmh/k;

    .line 5
    .line 6
    iput p2, p0, Lmh/c;->b:F

    .line 7
    .line 8
    iput-wide p3, p0, Lmh/c;->c:J

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 33

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget v1, v0, Lmh/c;->b:F

    .line 4
    .line 5
    iget-wide v2, v0, Lmh/c;->c:J

    .line 6
    .line 7
    move-object/from16 v4, p1

    .line 8
    .line 9
    check-cast v4, LX0/e;

    .line 10
    .line 11
    const-string v5, "$this$record"

    .line 12
    .line 13
    invoke-static {v4, v5}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    iget-object v0, v0, Lmh/c;->a:Lmh/k;

    .line 17
    .line 18
    invoke-static {v0}, Lmh/m;->d(Lmh/k;)J

    .line 19
    .line 20
    .line 21
    move-result-wide v5

    .line 22
    const-wide/16 v7, 0x10

    .line 23
    .line 24
    cmp-long v7, v5, v7

    .line 25
    .line 26
    if-eqz v7, :cond_0

    .line 27
    .line 28
    const/4 v11, 0x0

    .line 29
    const/4 v12, 0x0

    .line 30
    const-wide/16 v7, 0x0

    .line 31
    .line 32
    const-wide/16 v9, 0x0

    .line 33
    .line 34
    const/16 v13, 0x7e

    .line 35
    .line 36
    invoke-static/range {v4 .. v13}, LX0/e;->u1(LX0/e;JJJFII)V

    .line 37
    .line 38
    .line 39
    :cond_0
    invoke-interface {v4}, LX0/e;->E1()LX0/a$b;

    .line 40
    .line 41
    .line 42
    move-result-object v5

    .line 43
    invoke-virtual {v5}, LX0/a$b;->d()J

    .line 44
    .line 45
    .line 46
    move-result-wide v6

    .line 47
    invoke-virtual {v5}, LX0/a$b;->a()LV0/x;

    .line 48
    .line 49
    .line 50
    move-result-object v8

    .line 51
    invoke-interface {v8}, LV0/x;->save()V

    .line 52
    .line 53
    .line 54
    :try_start_0
    iget-object v8, v5, LX0/a$b;->a:LX0/b;

    .line 55
    .line 56
    const-wide/16 v9, 0x0

    .line 57
    .line 58
    invoke-virtual {v8, v1, v1, v9, v10}, LX0/b;->b(FFJ)V

    .line 59
    .line 60
    .line 61
    iget-wide v11, v0, Lmh/k;->W:J

    .line 62
    .line 63
    invoke-static {v2, v3, v11, v12}, LU0/c;->e(JJ)J

    .line 64
    .line 65
    .line 66
    move-result-wide v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_3

    .line 67
    const-wide v11, 0x7f8000007f800000L    # 1.404448428688076E306

    .line 68
    .line 69
    .line 70
    .line 71
    .line 72
    and-long v13, v1, v11

    .line 73
    .line 74
    xor-long/2addr v13, v11

    .line 75
    const-wide v15, 0x100000001L

    .line 76
    .line 77
    .line 78
    .line 79
    .line 80
    sub-long/2addr v13, v15

    .line 81
    const-wide v17, -0x7fffffff80000000L    # -1.0609978955E-314

    .line 82
    .line 83
    .line 84
    .line 85
    .line 86
    and-long v13, v13, v17

    .line 87
    .line 88
    cmp-long v3, v13, v9

    .line 89
    .line 90
    const-wide v19, 0x7fffffff7fffffffL

    .line 91
    .line 92
    .line 93
    .line 94
    .line 95
    const-string v8, "Modifier.haze nodes can not draw Modifier.hazeChild nodes. This should not happen if you are providing correct values for zIndex on Modifier.haze. Alternatively you can use can `canDrawArea` to to filter out parent areas."

    .line 96
    .line 97
    const-wide v21, 0xffffffffL

    .line 98
    .line 99
    .line 100
    .line 101
    .line 102
    const/16 v23, 0x20

    .line 103
    .line 104
    const/16 v24, 0x0

    .line 105
    .line 106
    if-nez v3, :cond_e

    .line 107
    .line 108
    :try_start_1
    invoke-static {v1, v2, v9, v10}, LU0/c;->b(JJ)Z

    .line 109
    .line 110
    .line 111
    move-result v3

    .line 112
    if-nez v3, :cond_e

    .line 113
    .line 114
    move-wide/from16 p0, v11

    .line 115
    .line 116
    shr-long v11, v1, v23

    .line 117
    .line 118
    long-to-int v3, v11

    .line 119
    invoke-static {v3}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 120
    .line 121
    .line 122
    move-result v3

    .line 123
    and-long v1, v1, v21

    .line 124
    .line 125
    long-to-int v1, v1

    .line 126
    invoke-static {v1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 127
    .line 128
    .line 129
    move-result v1

    .line 130
    invoke-interface {v4}, LX0/e;->E1()LX0/a$b;

    .line 131
    .line 132
    .line 133
    move-result-object v2

    .line 134
    iget-object v2, v2, LX0/a$b;->a:LX0/b;

    .line 135
    .line 136
    invoke-virtual {v2, v3, v1}, LX0/b;->a(FF)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_3

    .line 137
    .line 138
    .line 139
    :try_start_2
    iget-object v0, v0, Lmh/k;->k0:Ljava/util/List;

    .line 140
    .line 141
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 142
    .line 143
    .line 144
    move-result-object v0

    .line 145
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 146
    .line 147
    .line 148
    move-result v2

    .line 149
    if-eqz v2, :cond_d

    .line 150
    .line 151
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 152
    .line 153
    .line 154
    move-result-object v2

    .line 155
    check-cast v2, Lmh/g;

    .line 156
    .line 157
    iget-boolean v11, v2, Lmh/g;->g:Z

    .line 158
    .line 159
    if-nez v11, :cond_c

    .line 160
    .line 161
    invoke-static {}, LM0/g$a;->a()LM0/g;

    .line 162
    .line 163
    .line 164
    move-result-object v11

    .line 165
    if-eqz v11, :cond_1

    .line 166
    .line 167
    invoke-virtual {v11}, LM0/g;->e()Loi/l;

    .line 168
    .line 169
    .line 170
    move-result-object v12

    .line 171
    :goto_1
    const-wide v25, 0x7fc000007fc00000L    # 2.247117487993712E307

    .line 172
    .line 173
    .line 174
    .line 175
    .line 176
    goto :goto_2

    .line 177
    :catchall_0
    move-exception v0

    .line 178
    goto/16 :goto_9

    .line 179
    .line 180
    :cond_1
    move-object/from16 v12, v24

    .line 181
    .line 182
    goto :goto_1

    .line 183
    :goto_2
    invoke-static {v11}, LM0/g$a;->b(LM0/g;)LM0/g;

    .line 184
    .line 185
    .line 186
    move-result-object v13
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 187
    :try_start_3
    invoke-virtual {v2}, Lmh/g;->b()J

    .line 188
    .line 189
    .line 190
    move-result-wide v27
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 191
    and-long v29, v27, v19

    .line 192
    .line 193
    cmp-long v14, v29, v25

    .line 194
    .line 195
    if-eqz v14, :cond_2

    .line 196
    .line 197
    move-wide/from16 v31, v27

    .line 198
    .line 199
    move-wide/from16 v27, v9

    .line 200
    .line 201
    move-wide/from16 v9, v31

    .line 202
    .line 203
    goto :goto_3

    .line 204
    :cond_2
    move-wide/from16 v27, v9

    .line 205
    .line 206
    :goto_3
    :try_start_4
    invoke-static {v11, v13, v12}, LM0/g$a;->d(LM0/g;LM0/g;Loi/l;)V

    .line 207
    .line 208
    .line 209
    and-long v11, v9, p0

    .line 210
    .line 211
    xor-long v11, v11, p0

    .line 212
    .line 213
    sub-long/2addr v11, v15

    .line 214
    and-long v11, v11, v17

    .line 215
    .line 216
    cmp-long v11, v11, v27

    .line 217
    .line 218
    if-nez v11, :cond_7

    .line 219
    .line 220
    move-wide/from16 v11, v27

    .line 221
    .line 222
    invoke-static {v9, v10, v11, v12}, LU0/c;->b(JJ)Z

    .line 223
    .line 224
    .line 225
    move-result v13

    .line 226
    if-nez v13, :cond_7

    .line 227
    .line 228
    shr-long v11, v9, v23

    .line 229
    .line 230
    long-to-int v11, v11

    .line 231
    invoke-static {v11}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 232
    .line 233
    .line 234
    move-result v11

    .line 235
    and-long v9, v9, v21

    .line 236
    .line 237
    long-to-int v9, v9

    .line 238
    invoke-static {v9}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 239
    .line 240
    .line 241
    move-result v9

    .line 242
    invoke-interface {v4}, LX0/e;->E1()LX0/a$b;

    .line 243
    .line 244
    .line 245
    move-result-object v10

    .line 246
    iget-object v10, v10, LX0/a$b;->a:LX0/b;

    .line 247
    .line 248
    invoke-virtual {v10, v11, v9}, LX0/b;->a(FF)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 249
    .line 250
    .line 251
    :try_start_5
    invoke-virtual {v2}, Lmh/g;->a()LY0/e;

    .line 252
    .line 253
    .line 254
    move-result-object v2

    .line 255
    if-eqz v2, :cond_4

    .line 256
    .line 257
    iget-boolean v10, v2, LY0/e;->s:Z

    .line 258
    .line 259
    if-nez v10, :cond_3

    .line 260
    .line 261
    goto :goto_4

    .line 262
    :cond_3
    move-object/from16 v2, v24

    .line 263
    .line 264
    :goto_4
    if-eqz v2, :cond_4

    .line 265
    .line 266
    iget-wide v12, v2, LY0/e;->u:J

    .line 267
    .line 268
    move-wide/from16 v29, v12

    .line 269
    .line 270
    shr-long v12, v29, v23

    .line 271
    .line 272
    long-to-int v10, v12

    .line 273
    if-lez v10, :cond_4

    .line 274
    .line 275
    and-long v12, v29, v21

    .line 276
    .line 277
    long-to-int v10, v12

    .line 278
    if-gtz v10, :cond_5

    .line 279
    .line 280
    :cond_4
    move-object/from16 v2, v24

    .line 281
    .line 282
    :cond_5
    if-eqz v2, :cond_6

    .line 283
    .line 284
    invoke-static {v4, v2}, LY0/g;->a(LX0/e;LY0/e;)V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    .line 285
    .line 286
    .line 287
    goto :goto_5

    .line 288
    :catchall_1
    move-exception v0

    .line 289
    goto :goto_6

    .line 290
    :cond_6
    :goto_5
    :try_start_6
    invoke-interface {v4}, LX0/e;->E1()LX0/a$b;

    .line 291
    .line 292
    .line 293
    move-result-object v2

    .line 294
    iget-object v2, v2, LX0/a$b;->a:LX0/b;

    .line 295
    .line 296
    neg-float v10, v11

    .line 297
    neg-float v9, v9

    .line 298
    invoke-virtual {v2, v10, v9}, LX0/b;->a(FF)V

    .line 299
    .line 300
    .line 301
    goto :goto_8

    .line 302
    :goto_6
    invoke-interface {v4}, LX0/e;->E1()LX0/a$b;

    .line 303
    .line 304
    .line 305
    move-result-object v2

    .line 306
    iget-object v2, v2, LX0/a$b;->a:LX0/b;

    .line 307
    .line 308
    neg-float v8, v11

    .line 309
    neg-float v9, v9

    .line 310
    invoke-virtual {v2, v8, v9}, LX0/b;->a(FF)V

    .line 311
    .line 312
    .line 313
    throw v0

    .line 314
    :cond_7
    invoke-virtual {v2}, Lmh/g;->a()LY0/e;

    .line 315
    .line 316
    .line 317
    move-result-object v2

    .line 318
    if-eqz v2, :cond_9

    .line 319
    .line 320
    iget-boolean v9, v2, LY0/e;->s:Z

    .line 321
    .line 322
    if-nez v9, :cond_8

    .line 323
    .line 324
    goto :goto_7

    .line 325
    :cond_8
    move-object/from16 v2, v24

    .line 326
    .line 327
    :goto_7
    if-eqz v2, :cond_9

    .line 328
    .line 329
    iget-wide v9, v2, LY0/e;->u:J

    .line 330
    .line 331
    shr-long v11, v9, v23

    .line 332
    .line 333
    long-to-int v11, v11

    .line 334
    if-lez v11, :cond_9

    .line 335
    .line 336
    and-long v9, v9, v21

    .line 337
    .line 338
    long-to-int v9, v9

    .line 339
    if-gtz v9, :cond_a

    .line 340
    .line 341
    :cond_9
    move-object/from16 v2, v24

    .line 342
    .line 343
    :cond_a
    if-eqz v2, :cond_b

    .line 344
    .line 345
    invoke-static {v4, v2}, LY0/g;->a(LX0/e;LY0/e;)V

    .line 346
    .line 347
    .line 348
    :cond_b
    :goto_8
    const-wide/16 v9, 0x0

    .line 349
    .line 350
    goto/16 :goto_0

    .line 351
    .line 352
    :catchall_2
    move-exception v0

    .line 353
    invoke-static {v11, v13, v12}, LM0/g$a;->d(LM0/g;LM0/g;Loi/l;)V

    .line 354
    .line 355
    .line 356
    throw v0

    .line 357
    :cond_c
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 358
    .line 359
    invoke-direct {v0, v8}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 360
    .line 361
    .line 362
    throw v0
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    .line 363
    :cond_d
    :try_start_7
    invoke-interface {v4}, LX0/e;->E1()LX0/a$b;

    .line 364
    .line 365
    .line 366
    move-result-object v0

    .line 367
    iget-object v0, v0, LX0/a$b;->a:LX0/b;

    .line 368
    .line 369
    neg-float v2, v3

    .line 370
    neg-float v1, v1

    .line 371
    invoke-virtual {v0, v2, v1}, LX0/b;->a(FF)V

    .line 372
    .line 373
    .line 374
    goto/16 :goto_11

    .line 375
    .line 376
    :catchall_3
    move-exception v0

    .line 377
    goto/16 :goto_12

    .line 378
    .line 379
    :goto_9
    invoke-interface {v4}, LX0/e;->E1()LX0/a$b;

    .line 380
    .line 381
    .line 382
    move-result-object v2

    .line 383
    iget-object v2, v2, LX0/a$b;->a:LX0/b;

    .line 384
    .line 385
    neg-float v3, v3

    .line 386
    neg-float v1, v1

    .line 387
    invoke-virtual {v2, v3, v1}, LX0/b;->a(FF)V

    .line 388
    .line 389
    .line 390
    throw v0

    .line 391
    :cond_e
    move-wide/from16 p0, v11

    .line 392
    .line 393
    const-wide v25, 0x7fc000007fc00000L    # 2.247117487993712E307

    .line 394
    .line 395
    .line 396
    .line 397
    .line 398
    iget-object v0, v0, Lmh/k;->k0:Ljava/util/List;

    .line 399
    .line 400
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 401
    .line 402
    .line 403
    move-result-object v0

    .line 404
    :cond_f
    :goto_a
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 405
    .line 406
    .line 407
    move-result v1

    .line 408
    if-eqz v1, :cond_1b

    .line 409
    .line 410
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 411
    .line 412
    .line 413
    move-result-object v1

    .line 414
    check-cast v1, Lmh/g;

    .line 415
    .line 416
    iget-boolean v2, v1, Lmh/g;->g:Z

    .line 417
    .line 418
    if-nez v2, :cond_1a

    .line 419
    .line 420
    invoke-static {}, LM0/g$a;->a()LM0/g;

    .line 421
    .line 422
    .line 423
    move-result-object v2

    .line 424
    if-eqz v2, :cond_10

    .line 425
    .line 426
    invoke-virtual {v2}, LM0/g;->e()Loi/l;

    .line 427
    .line 428
    .line 429
    move-result-object v3

    .line 430
    goto :goto_b

    .line 431
    :cond_10
    move-object/from16 v3, v24

    .line 432
    .line 433
    :goto_b
    invoke-static {v2}, LM0/g$a;->b(LM0/g;)LM0/g;

    .line 434
    .line 435
    .line 436
    move-result-object v9
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_3

    .line 437
    :try_start_8
    invoke-virtual {v1}, Lmh/g;->b()J

    .line 438
    .line 439
    .line 440
    move-result-wide v11
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_5

    .line 441
    and-long v13, v11, v19

    .line 442
    .line 443
    cmp-long v10, v13, v25

    .line 444
    .line 445
    if-eqz v10, :cond_11

    .line 446
    .line 447
    goto :goto_c

    .line 448
    :cond_11
    const-wide/16 v11, 0x0

    .line 449
    .line 450
    :goto_c
    :try_start_9
    invoke-static {v2, v9, v3}, LM0/g$a;->d(LM0/g;LM0/g;Loi/l;)V

    .line 451
    .line 452
    .line 453
    and-long v2, v11, p0

    .line 454
    .line 455
    xor-long v2, v2, p0

    .line 456
    .line 457
    sub-long/2addr v2, v15

    .line 458
    and-long v2, v2, v17

    .line 459
    .line 460
    const-wide/16 v9, 0x0

    .line 461
    .line 462
    cmp-long v2, v2, v9

    .line 463
    .line 464
    if-nez v2, :cond_16

    .line 465
    .line 466
    invoke-static {v11, v12, v9, v10}, LU0/c;->b(JJ)Z

    .line 467
    .line 468
    .line 469
    move-result v2

    .line 470
    if-nez v2, :cond_16

    .line 471
    .line 472
    shr-long v2, v11, v23

    .line 473
    .line 474
    long-to-int v2, v2

    .line 475
    invoke-static {v2}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 476
    .line 477
    .line 478
    move-result v2

    .line 479
    and-long v11, v11, v21

    .line 480
    .line 481
    long-to-int v3, v11

    .line 482
    invoke-static {v3}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 483
    .line 484
    .line 485
    move-result v3

    .line 486
    invoke-interface {v4}, LX0/e;->E1()LX0/a$b;

    .line 487
    .line 488
    .line 489
    move-result-object v11

    .line 490
    iget-object v11, v11, LX0/a$b;->a:LX0/b;

    .line 491
    .line 492
    invoke-virtual {v11, v2, v3}, LX0/b;->a(FF)V
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_3

    .line 493
    .line 494
    .line 495
    :try_start_a
    invoke-virtual {v1}, Lmh/g;->a()LY0/e;

    .line 496
    .line 497
    .line 498
    move-result-object v1

    .line 499
    if-eqz v1, :cond_13

    .line 500
    .line 501
    iget-boolean v11, v1, LY0/e;->s:Z

    .line 502
    .line 503
    if-nez v11, :cond_12

    .line 504
    .line 505
    goto :goto_d

    .line 506
    :cond_12
    move-object/from16 v1, v24

    .line 507
    .line 508
    :goto_d
    if-eqz v1, :cond_13

    .line 509
    .line 510
    iget-wide v11, v1, LY0/e;->u:J

    .line 511
    .line 512
    shr-long v13, v11, v23

    .line 513
    .line 514
    long-to-int v13, v13

    .line 515
    if-lez v13, :cond_13

    .line 516
    .line 517
    and-long v11, v11, v21

    .line 518
    .line 519
    long-to-int v11, v11

    .line 520
    if-gtz v11, :cond_14

    .line 521
    .line 522
    :cond_13
    move-object/from16 v1, v24

    .line 523
    .line 524
    :cond_14
    if-eqz v1, :cond_15

    .line 525
    .line 526
    invoke-static {v4, v1}, LY0/g;->a(LX0/e;LY0/e;)V
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_4

    .line 527
    .line 528
    .line 529
    goto :goto_e

    .line 530
    :catchall_4
    move-exception v0

    .line 531
    goto :goto_f

    .line 532
    :cond_15
    :goto_e
    :try_start_b
    invoke-interface {v4}, LX0/e;->E1()LX0/a$b;

    .line 533
    .line 534
    .line 535
    move-result-object v1

    .line 536
    iget-object v1, v1, LX0/a$b;->a:LX0/b;

    .line 537
    .line 538
    neg-float v2, v2

    .line 539
    neg-float v3, v3

    .line 540
    invoke-virtual {v1, v2, v3}, LX0/b;->a(FF)V

    .line 541
    .line 542
    .line 543
    goto/16 :goto_a

    .line 544
    .line 545
    :goto_f
    invoke-interface {v4}, LX0/e;->E1()LX0/a$b;

    .line 546
    .line 547
    .line 548
    move-result-object v1

    .line 549
    iget-object v1, v1, LX0/a$b;->a:LX0/b;

    .line 550
    .line 551
    neg-float v2, v2

    .line 552
    neg-float v3, v3

    .line 553
    invoke-virtual {v1, v2, v3}, LX0/b;->a(FF)V

    .line 554
    .line 555
    .line 556
    throw v0

    .line 557
    :cond_16
    invoke-virtual {v1}, Lmh/g;->a()LY0/e;

    .line 558
    .line 559
    .line 560
    move-result-object v1

    .line 561
    if-eqz v1, :cond_18

    .line 562
    .line 563
    iget-boolean v2, v1, LY0/e;->s:Z

    .line 564
    .line 565
    if-nez v2, :cond_17

    .line 566
    .line 567
    goto :goto_10

    .line 568
    :cond_17
    move-object/from16 v1, v24

    .line 569
    .line 570
    :goto_10
    if-eqz v1, :cond_18

    .line 571
    .line 572
    iget-wide v2, v1, LY0/e;->u:J

    .line 573
    .line 574
    shr-long v11, v2, v23

    .line 575
    .line 576
    long-to-int v11, v11

    .line 577
    if-lez v11, :cond_18

    .line 578
    .line 579
    and-long v2, v2, v21

    .line 580
    .line 581
    long-to-int v2, v2

    .line 582
    if-gtz v2, :cond_19

    .line 583
    .line 584
    :cond_18
    move-object/from16 v1, v24

    .line 585
    .line 586
    :cond_19
    if-eqz v1, :cond_f

    .line 587
    .line 588
    invoke-static {v4, v1}, LY0/g;->a(LX0/e;LY0/e;)V

    .line 589
    .line 590
    .line 591
    goto/16 :goto_a

    .line 592
    .line 593
    :catchall_5
    move-exception v0

    .line 594
    invoke-static {v2, v9, v3}, LM0/g$a;->d(LM0/g;LM0/g;Loi/l;)V

    .line 595
    .line 596
    .line 597
    throw v0

    .line 598
    :cond_1a
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 599
    .line 600
    invoke-direct {v0, v8}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 601
    .line 602
    .line 603
    throw v0
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_3

    .line 604
    :cond_1b
    :goto_11
    invoke-static {v5, v6, v7}, LH/a;->i(LX0/a$b;J)V

    .line 605
    .line 606
    .line 607
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 608
    .line 609
    return-object v0

    .line 610
    :goto_12
    invoke-static {v5, v6, v7}, LH/a;->i(LX0/a$b;J)V

    .line 611
    .line 612
    .line 613
    throw v0
.end method
