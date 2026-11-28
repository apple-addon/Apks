.class public final LHi/L;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:I

.field public final b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, LHi/L;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LHi/L;->b:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 23

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    const-string v1, "fqName"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    const/4 v3, 0x1

    .line 7
    const/4 v4, 0x0

    .line 8
    iget-object v5, v0, LHi/L;->b:Ljava/lang/Object;

    .line 9
    .line 10
    iget v0, v0, LHi/L;->a:I

    .line 11
    .line 12
    packed-switch v0, :pswitch_data_0

    .line 13
    .line 14
    .line 15
    move-object/from16 v0, p1

    .line 16
    .line 17
    check-cast v0, Ljava/lang/Number;

    .line 18
    .line 19
    invoke-virtual {v0}, Ljava/lang/Number;->intValue()I

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    check-cast v5, Ljava/util/List;

    .line 24
    .line 25
    invoke-interface {v5, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    return-object v4

    .line 29
    :pswitch_0
    move-object/from16 v0, p1

    .line 30
    .line 31
    check-cast v0, LVi/Z$a$a;

    .line 32
    .line 33
    const-string v1, "$this$function"

    .line 34
    .line 35
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    sget-object v1, LVi/Q;->b:LVi/h;

    .line 39
    .line 40
    filled-new-array {v1}, [LVi/h;

    .line 41
    .line 42
    .line 43
    move-result-object v1

    .line 44
    check-cast v5, Ljava/lang/String;

    .line 45
    .line 46
    invoke-virtual {v0, v5, v1}, LVi/Z$a$a;->a(Ljava/lang/String;[LVi/h;)V

    .line 47
    .line 48
    .line 49
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 50
    .line 51
    return-object v0

    .line 52
    :pswitch_1
    move-object/from16 v0, p1

    .line 53
    .line 54
    check-cast v0, Ldj/f;

    .line 55
    .line 56
    const-string v6, "name"

    .line 57
    .line 58
    invoke-static {v0, v6}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 59
    .line 60
    .line 61
    check-cast v5, LRi/L;

    .line 62
    .line 63
    iget-object v6, v5, LRi/L;->c:LRi/v;

    .line 64
    .line 65
    if-eqz v6, :cond_0

    .line 66
    .line 67
    iget-object v1, v6, LRi/L;->g:Ltj/h;

    .line 68
    .line 69
    invoke-interface {v1, v0}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 70
    .line 71
    .line 72
    move-result-object v0

    .line 73
    move-object v4, v0

    .line 74
    check-cast v4, LEi/U;

    .line 75
    .line 76
    goto/16 :goto_6

    .line 77
    .line 78
    :cond_0
    iget-object v6, v5, LRi/L;->e:Ltj/i;

    .line 79
    .line 80
    invoke-interface {v6}, Loi/a;->invoke()Ljava/lang/Object;

    .line 81
    .line 82
    .line 83
    move-result-object v6

    .line 84
    check-cast v6, LRi/c;

    .line 85
    .line 86
    invoke-interface {v6, v0}, LRi/c;->d(Ldj/f;)LUi/n;

    .line 87
    .line 88
    .line 89
    move-result-object v0

    .line 90
    if-eqz v0, :cond_d

    .line 91
    .line 92
    invoke-interface {v0}, LUi/n;->C()Z

    .line 93
    .line 94
    .line 95
    move-result v6

    .line 96
    if-nez v6, :cond_d

    .line 97
    .line 98
    new-instance v6, Lkotlin/jvm/internal/F;

    .line 99
    .line 100
    invoke-direct {v6}, Lkotlin/jvm/internal/F;-><init>()V

    .line 101
    .line 102
    .line 103
    invoke-interface {v0}, LUi/r;->isFinal()Z

    .line 104
    .line 105
    .line 106
    move-result v7

    .line 107
    xor-int/lit8 v12, v7, 0x1

    .line 108
    .line 109
    iget-object v7, v5, LRi/L;->b:LQi/i;

    .line 110
    .line 111
    invoke-static {v7, v0}, LD1/v;->i(LQi/i;LUi/d;)LQi/f;

    .line 112
    .line 113
    .line 114
    move-result-object v9

    .line 115
    invoke-virtual {v5}, LRi/L;->q()LEi/k;

    .line 116
    .line 117
    .line 118
    move-result-object v8

    .line 119
    sget-object v10, LEi/B;->FINAL:LEi/B;

    .line 120
    .line 121
    invoke-interface {v0}, LUi/r;->getVisibility()LEi/q0;

    .line 122
    .line 123
    .line 124
    move-result-object v11

    .line 125
    invoke-static {v11}, LNi/L;->a(LEi/q0;)LEi/r;

    .line 126
    .line 127
    .line 128
    move-result-object v11

    .line 129
    invoke-interface {v0}, LUi/s;->getName()Ldj/f;

    .line 130
    .line 131
    .line 132
    move-result-object v13

    .line 133
    iget-object v14, v7, LQi/i;->a:LQi/c;

    .line 134
    .line 135
    iget-object v15, v14, LQi/c;->j:LJi/k;

    .line 136
    .line 137
    invoke-virtual {v15, v0}, LJi/k;->a(LUi/l;)LJi/k$a;

    .line 138
    .line 139
    .line 140
    move-result-object v15

    .line 141
    invoke-interface {v0}, LUi/r;->isFinal()Z

    .line 142
    .line 143
    .line 144
    move-result v16

    .line 145
    if-eqz v16, :cond_1

    .line 146
    .line 147
    invoke-interface {v0}, LUi/r;->G()Z

    .line 148
    .line 149
    .line 150
    move-result v16

    .line 151
    if-eqz v16, :cond_1

    .line 152
    .line 153
    move/from16 v16, v3

    .line 154
    .line 155
    move-object v3, v14

    .line 156
    move-object v14, v15

    .line 157
    move/from16 v15, v16

    .line 158
    .line 159
    goto :goto_0

    .line 160
    :cond_1
    move/from16 v16, v3

    .line 161
    .line 162
    move-object v3, v14

    .line 163
    move-object v14, v15

    .line 164
    move v15, v2

    .line 165
    :goto_0
    invoke-static/range {v8 .. v15}, LPi/f;->T0(LEi/k;LQi/f;LEi/B;LEi/r;ZLdj/f;LTi/a;Z)LPi/f;

    .line 166
    .line 167
    .line 168
    move-result-object v8

    .line 169
    iput-object v8, v6, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 170
    .line 171
    invoke-virtual {v8, v4, v4, v4, v4}, LHi/T;->Q0(LHi/U;LHi/V;LHi/A;LHi/A;)V

    .line 172
    .line 173
    .line 174
    invoke-interface {v0}, LUi/n;->getType()LUi/w;

    .line 175
    .line 176
    .line 177
    move-result-object v8

    .line 178
    sget-object v9, Luj/l0;->COMMON:Luj/l0;

    .line 179
    .line 180
    const/4 v10, 0x7

    .line 181
    invoke-static {v9, v2, v4, v10}, Lcom/apple/android/music/library3/X0;->h(Luj/l0;ZLRi/V;I)LSi/a;

    .line 182
    .line 183
    .line 184
    move-result-object v9

    .line 185
    iget-object v10, v7, LQi/i;->d:LSi/d;

    .line 186
    .line 187
    invoke-virtual {v10, v8, v9}, LSi/d;->d(LUi/w;LSi/a;)Luj/z;

    .line 188
    .line 189
    .line 190
    move-result-object v18

    .line 191
    invoke-static/range {v18 .. v18}, LBi/m;->H(Luj/z;)Z

    .line 192
    .line 193
    .line 194
    move-result v8

    .line 195
    if-nez v8, :cond_2

    .line 196
    .line 197
    invoke-static/range {v18 .. v18}, LBi/m;->I(Luj/z;)Z

    .line 198
    .line 199
    .line 200
    move-result v8

    .line 201
    if-eqz v8, :cond_3

    .line 202
    .line 203
    :cond_2
    invoke-interface {v0}, LUi/r;->isFinal()Z

    .line 204
    .line 205
    .line 206
    move-result v8

    .line 207
    if-eqz v8, :cond_3

    .line 208
    .line 209
    invoke-interface {v0}, LUi/r;->G()Z

    .line 210
    .line 211
    .line 212
    :cond_3
    iget-object v8, v6, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 213
    .line 214
    move-object/from16 v17, v8

    .line 215
    .line 216
    check-cast v17, LHi/T;

    .line 217
    .line 218
    sget-object v19, Lbi/x;->a:Lbi/x;

    .line 219
    .line 220
    invoke-virtual {v5}, LRi/L;->p()LEi/X;

    .line 221
    .line 222
    .line 223
    move-result-object v20

    .line 224
    const/16 v21, 0x0

    .line 225
    .line 226
    move-object/from16 v22, v19

    .line 227
    .line 228
    invoke-virtual/range {v17 .. v22}, LHi/T;->S0(Luj/z;Ljava/util/List;LEi/X;LHi/W;Ljava/util/List;)V

    .line 229
    .line 230
    .line 231
    invoke-virtual {v5}, LRi/L;->q()LEi/k;

    .line 232
    .line 233
    .line 234
    move-result-object v8

    .line 235
    instance-of v9, v8, LEi/e;

    .line 236
    .line 237
    if-eqz v9, :cond_4

    .line 238
    .line 239
    check-cast v8, LEi/e;

    .line 240
    .line 241
    goto :goto_1

    .line 242
    :cond_4
    move-object v8, v4

    .line 243
    :goto_1
    if-eqz v8, :cond_5

    .line 244
    .line 245
    iget-object v9, v6, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 246
    .line 247
    check-cast v9, LHi/T;

    .line 248
    .line 249
    iget-object v10, v3, LQi/c;->x:Llj/d;

    .line 250
    .line 251
    invoke-interface {v10, v8, v9, v7}, Llj/d;->b(LEi/e;LHi/T;LQi/i;)LHi/T;

    .line 252
    .line 253
    .line 254
    move-result-object v7

    .line 255
    iput-object v7, v6, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 256
    .line 257
    :cond_5
    iget-object v7, v6, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 258
    .line 259
    move-object v8, v7

    .line 260
    check-cast v8, LEi/o0;

    .line 261
    .line 262
    check-cast v7, LHi/T;

    .line 263
    .line 264
    invoke-virtual {v7}, LHi/f0;->getType()Luj/z;

    .line 265
    .line 266
    .line 267
    move-result-object v7

    .line 268
    if-eqz v8, :cond_c

    .line 269
    .line 270
    if-eqz v7, :cond_b

    .line 271
    .line 272
    sget v9, Lgj/h;->a:I

    .line 273
    .line 274
    invoke-interface {v8}, LEi/o0;->N()Z

    .line 275
    .line 276
    .line 277
    move-result v9

    .line 278
    if-nez v9, :cond_9

    .line 279
    .line 280
    invoke-static {v7}, Lg1/c;->l(Luj/z;)Z

    .line 281
    .line 282
    .line 283
    move-result v9

    .line 284
    if-eqz v9, :cond_6

    .line 285
    .line 286
    goto :goto_3

    .line 287
    :cond_6
    invoke-static {v7}, Luj/m0;->b(Luj/z;)Z

    .line 288
    .line 289
    .line 290
    move-result v9

    .line 291
    if-eqz v9, :cond_7

    .line 292
    .line 293
    goto :goto_2

    .line 294
    :cond_7
    invoke-static {v8}, Lkj/d;->e(LEi/k;)LBi/m;

    .line 295
    .line 296
    .line 297
    move-result-object v8

    .line 298
    invoke-static {v7}, LBi/m;->H(Luj/z;)Z

    .line 299
    .line 300
    .line 301
    move-result v9

    .line 302
    if-nez v9, :cond_8

    .line 303
    .line 304
    sget-object v9, Lvj/d;->a:Lvj/o;

    .line 305
    .line 306
    invoke-virtual {v8}, LBi/m;->v()Luj/H;

    .line 307
    .line 308
    .line 309
    move-result-object v10

    .line 310
    invoke-virtual {v9, v10, v7}, Lvj/o;->c(Luj/z;Luj/z;)Z

    .line 311
    .line 312
    .line 313
    move-result v10

    .line 314
    if-nez v10, :cond_8

    .line 315
    .line 316
    const-string v10, "Number"

    .line 317
    .line 318
    invoke-virtual {v8, v10}, LBi/m;->k(Ljava/lang/String;)LEi/e;

    .line 319
    .line 320
    .line 321
    move-result-object v10

    .line 322
    invoke-interface {v10}, LEi/e;->m()Luj/H;

    .line 323
    .line 324
    .line 325
    move-result-object v10

    .line 326
    invoke-virtual {v9, v10, v7}, Lvj/o;->c(Luj/z;Luj/z;)Z

    .line 327
    .line 328
    .line 329
    move-result v10

    .line 330
    if-nez v10, :cond_8

    .line 331
    .line 332
    invoke-virtual {v8}, LBi/m;->e()Luj/H;

    .line 333
    .line 334
    .line 335
    move-result-object v8

    .line 336
    invoke-virtual {v9, v8, v7}, Lvj/o;->c(Luj/z;Luj/z;)Z

    .line 337
    .line 338
    .line 339
    move-result v8

    .line 340
    if-nez v8, :cond_8

    .line 341
    .line 342
    invoke-static {v7}, LBi/w;->a(Luj/z;)Z

    .line 343
    .line 344
    .line 345
    move-result v7

    .line 346
    if-eqz v7, :cond_9

    .line 347
    .line 348
    :cond_8
    :goto_2
    iget-object v7, v6, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 349
    .line 350
    check-cast v7, LHi/T;

    .line 351
    .line 352
    new-instance v8, LRi/D;

    .line 353
    .line 354
    invoke-direct {v8, v5, v0, v6}, LRi/D;-><init>(LRi/L;LUi/n;Lkotlin/jvm/internal/F;)V

    .line 355
    .line 356
    .line 357
    invoke-virtual {v7, v4, v8}, LHi/g0;->M0(Ltj/j;Loi/a;)V

    .line 358
    .line 359
    .line 360
    :cond_9
    :goto_3
    iget-object v0, v6, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 361
    .line 362
    check-cast v0, LEi/U;

    .line 363
    .line 364
    iget-object v3, v3, LQi/c;->g:LOi/j$a;

    .line 365
    .line 366
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 367
    .line 368
    .line 369
    if-eqz v0, :cond_a

    .line 370
    .line 371
    iget-object v0, v6, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 372
    .line 373
    move-object v4, v0

    .line 374
    check-cast v4, LEi/U;

    .line 375
    .line 376
    goto :goto_6

    .line 377
    :cond_a
    const/4 v0, 0x6

    .line 378
    const/4 v3, 0x3

    .line 379
    new-array v3, v3, [Ljava/lang/Object;

    .line 380
    .line 381
    packed-switch v0, :pswitch_data_1

    .line 382
    .line 383
    .line 384
    aput-object v1, v3, v2

    .line 385
    .line 386
    goto :goto_4

    .line 387
    :pswitch_2
    const-string v1, "javaClass"

    .line 388
    .line 389
    aput-object v1, v3, v2

    .line 390
    .line 391
    goto :goto_4

    .line 392
    :pswitch_3
    const-string v1, "field"

    .line 393
    .line 394
    aput-object v1, v3, v2

    .line 395
    .line 396
    goto :goto_4

    .line 397
    :pswitch_4
    const-string v1, "element"

    .line 398
    .line 399
    aput-object v1, v3, v2

    .line 400
    .line 401
    goto :goto_4

    .line 402
    :pswitch_5
    const-string v1, "descriptor"

    .line 403
    .line 404
    aput-object v1, v3, v2

    .line 405
    .line 406
    goto :goto_4

    .line 407
    :pswitch_6
    const-string v1, "member"

    .line 408
    .line 409
    aput-object v1, v3, v2

    .line 410
    .line 411
    :goto_4
    const-string v1, "kotlin/reflect/jvm/internal/impl/load/java/components/JavaResolverCache$1"

    .line 412
    .line 413
    aput-object v1, v3, v16

    .line 414
    .line 415
    const/4 v1, 0x2

    .line 416
    packed-switch v0, :pswitch_data_2

    .line 417
    .line 418
    .line 419
    const-string v0, "getClassResolvedFromSource"

    .line 420
    .line 421
    aput-object v0, v3, v1

    .line 422
    .line 423
    goto :goto_5

    .line 424
    :pswitch_7
    const-string v0, "recordClass"

    .line 425
    .line 426
    aput-object v0, v3, v1

    .line 427
    .line 428
    goto :goto_5

    .line 429
    :pswitch_8
    const-string v0, "recordField"

    .line 430
    .line 431
    aput-object v0, v3, v1

    .line 432
    .line 433
    goto :goto_5

    .line 434
    :pswitch_9
    const-string v0, "recordConstructor"

    .line 435
    .line 436
    aput-object v0, v3, v1

    .line 437
    .line 438
    goto :goto_5

    .line 439
    :pswitch_a
    const-string v0, "recordMethod"

    .line 440
    .line 441
    aput-object v0, v3, v1

    .line 442
    .line 443
    :goto_5
    const-string v0, "Argument for @NotNull parameter \'%s\' of %s.%s must not be null"

    .line 444
    .line 445
    invoke-static {v0, v3}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 446
    .line 447
    .line 448
    move-result-object v0

    .line 449
    new-instance v1, Ljava/lang/IllegalArgumentException;

    .line 450
    .line 451
    invoke-direct {v1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 452
    .line 453
    .line 454
    throw v1

    .line 455
    :cond_b
    const/16 v0, 0x43

    .line 456
    .line 457
    invoke-static {v0}, Lgj/h;->a(I)V

    .line 458
    .line 459
    .line 460
    throw v4

    .line 461
    :cond_c
    const/16 v0, 0x42

    .line 462
    .line 463
    invoke-static {v0}, Lgj/h;->a(I)V

    .line 464
    .line 465
    .line 466
    throw v4

    .line 467
    :cond_d
    :goto_6
    return-object v4

    .line 468
    :pswitch_b
    move-object/from16 v0, p1

    .line 469
    .line 470
    check-cast v0, Ldj/c;

    .line 471
    .line 472
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 473
    .line 474
    .line 475
    check-cast v5, LHi/N;

    .line 476
    .line 477
    iget-object v1, v5, LHi/N;->f:LHi/Q;

    .line 478
    .line 479
    iget-object v2, v5, LHi/N;->c:Ltj/c;

    .line 480
    .line 481
    invoke-interface {v1, v5, v0, v2}, LHi/Q;->a(LHi/N;Ldj/c;Ltj/c;)LHi/H;

    .line 482
    .line 483
    .line 484
    move-result-object v0

    .line 485
    return-object v0

    .line 486
    nop

    .line 487
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_b
        :pswitch_1
        :pswitch_0
    .end packed-switch

    .line 488
    .line 489
    .line 490
    .line 491
    .line 492
    .line 493
    .line 494
    .line 495
    .line 496
    .line 497
    :pswitch_data_1
    .packed-switch 0x1
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_5
        :pswitch_3
        :pswitch_5
        :pswitch_2
        :pswitch_5
    .end packed-switch

    .line 498
    .line 499
    .line 500
    .line 501
    .line 502
    .line 503
    .line 504
    .line 505
    .line 506
    .line 507
    .line 508
    .line 509
    .line 510
    .line 511
    .line 512
    .line 513
    .line 514
    .line 515
    .line 516
    .line 517
    :pswitch_data_2
    .packed-switch 0x1
        :pswitch_a
        :pswitch_a
        :pswitch_9
        :pswitch_9
        :pswitch_8
        :pswitch_8
        :pswitch_7
        :pswitch_7
    .end packed-switch
.end method
