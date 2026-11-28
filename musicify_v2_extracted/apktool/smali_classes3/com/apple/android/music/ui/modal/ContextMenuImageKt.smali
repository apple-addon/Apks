.class public final Lcom/apple/android/music/ui/modal/ContextMenuImageKt;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(Lcom/apple/android/music/ui/modal/X;Lz0/n;I)V
    .locals 22

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    const-string v2, "contextMenuImageState"

    .line 4
    .line 5
    invoke-static {v0, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    const v2, 0x702d3e12

    .line 9
    .line 10
    .line 11
    move-object/from16 v3, p1

    .line 12
    .line 13
    invoke-interface {v3, v2}, Lz0/n;->i(I)Lz0/q;

    .line 14
    .line 15
    .line 16
    move-result-object v8

    .line 17
    invoke-virtual {v8, v0}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    move-result v2

    .line 21
    const/4 v3, 0x2

    .line 22
    if-eqz v2, :cond_0

    .line 23
    .line 24
    const/4 v2, 0x4

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    move v2, v3

    .line 27
    :goto_0
    or-int v2, p2, v2

    .line 28
    .line 29
    and-int/lit8 v2, v2, 0x3

    .line 30
    .line 31
    if-ne v2, v3, :cond_2

    .line 32
    .line 33
    invoke-virtual {v8}, Lz0/q;->j()Z

    .line 34
    .line 35
    .line 36
    move-result v2

    .line 37
    if-nez v2, :cond_1

    .line 38
    .line 39
    goto :goto_1

    .line 40
    :cond_1
    invoke-virtual {v8}, Lz0/q;->I()V

    .line 41
    .line 42
    .line 43
    goto/16 :goto_7

    .line 44
    .line 45
    :cond_2
    :goto_1
    const/4 v2, 0x0

    .line 46
    iget-object v3, v0, Lcom/apple/android/music/ui/modal/X;->a:Ljava/lang/Integer;

    .line 47
    .line 48
    iget-object v4, v0, Lcom/apple/android/music/ui/modal/X;->d:LO0/i;

    .line 49
    .line 50
    if-eqz v3, :cond_5

    .line 51
    .line 52
    const v5, -0x3bbe6cb9

    .line 53
    .line 54
    .line 55
    invoke-virtual {v8, v5}, Lz0/q;->P(I)V

    .line 56
    .line 57
    .line 58
    sget-object v5, Lp1/o0;->h:Lz0/E1;

    .line 59
    .line 60
    invoke-virtual {v8, v5}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 61
    .line 62
    .line 63
    move-result-object v5

    .line 64
    check-cast v5, LO1/c;

    .line 65
    .line 66
    invoke-interface {v5}, LO1/c;->y1()F

    .line 67
    .line 68
    .line 69
    move-result v5

    .line 70
    iget v6, v0, Lcom/apple/android/music/ui/modal/X;->f:F

    .line 71
    .line 72
    mul-float/2addr v6, v5

    .line 73
    invoke-static {v4, v6}, LS/f1;->n(LO0/i;F)LO0/i;

    .line 74
    .line 75
    .line 76
    move-result-object v4

    .line 77
    iget-object v5, v0, Lcom/apple/android/music/ui/modal/X;->i:Ljava/lang/Float;

    .line 78
    .line 79
    if-eqz v5, :cond_3

    .line 80
    .line 81
    invoke-virtual {v5}, Ljava/lang/Float;->floatValue()F

    .line 82
    .line 83
    .line 84
    move-result v5

    .line 85
    invoke-static {v4, v5, v2}, LS/J0;->a(LO0/i;FZ)LO0/i;

    .line 86
    .line 87
    .line 88
    move-result-object v4

    .line 89
    :cond_3
    move-object v5, v4

    .line 90
    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    .line 91
    .line 92
    .line 93
    move-result v3

    .line 94
    invoke-static {v3, v8, v2}, Lu1/c;->a(ILz0/n;I)LZ0/c;

    .line 95
    .line 96
    .line 97
    move-result-object v3

    .line 98
    const v4, -0x1ab349de

    .line 99
    .line 100
    .line 101
    invoke-virtual {v8, v4}, Lz0/q;->P(I)V

    .line 102
    .line 103
    .line 104
    sget-wide v6, LV0/y;->i:J

    .line 105
    .line 106
    iget-wide v9, v0, Lcom/apple/android/music/ui/modal/X;->e:J

    .line 107
    .line 108
    invoke-static {v9, v10, v6, v7}, LV0/y;->c(JJ)Z

    .line 109
    .line 110
    .line 111
    move-result v4

    .line 112
    if-eqz v4, :cond_4

    .line 113
    .line 114
    sget-object v4, LRb/n;->d:Lz0/E1;

    .line 115
    .line 116
    invoke-virtual {v8, v4}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 117
    .line 118
    .line 119
    move-result-object v4

    .line 120
    check-cast v4, Lbc/a;

    .line 121
    .line 122
    iget-wide v9, v4, Lbc/a;->J:J

    .line 123
    .line 124
    :cond_4
    move-wide v6, v9

    .line 125
    invoke-virtual {v8, v2}, Lz0/q;->Y(Z)V

    .line 126
    .line 127
    .line 128
    const/4 v10, 0x0

    .line 129
    const/4 v4, 0x0

    .line 130
    const/16 v9, 0x8

    .line 131
    .line 132
    invoke-static/range {v3 .. v10}, Lw0/R1;->b(LZ0/c;Ljava/lang/String;LO0/i;JLz0/n;II)V

    .line 133
    .line 134
    .line 135
    invoke-virtual {v8, v2}, Lz0/q;->Y(Z)V

    .line 136
    .line 137
    .line 138
    goto/16 :goto_7

    .line 139
    .line 140
    :cond_5
    sget-object v3, Lm1/k$a;->b:Lm1/k$a$e;

    .line 141
    .line 142
    iget-object v5, v0, Lcom/apple/android/music/ui/modal/X;->b:Ljava/lang/String;

    .line 143
    .line 144
    const/4 v6, 0x1

    .line 145
    const/4 v7, 0x0

    .line 146
    iget-object v9, v0, Lcom/apple/android/music/ui/modal/X;->h:Ljava/lang/String;

    .line 147
    .line 148
    iget-object v10, v0, Lcom/apple/android/music/ui/modal/X;->m:Lm1/k;

    .line 149
    .line 150
    if-eqz v5, :cond_7

    .line 151
    .line 152
    const v11, -0x3bb120e6

    .line 153
    .line 154
    .line 155
    invoke-virtual {v8, v11}, Lz0/q;->P(I)V

    .line 156
    .line 157
    .line 158
    new-instance v11, Li6/g$a;

    .line 159
    .line 160
    sget-object v12, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->b:Lz0/E1;

    .line 161
    .line 162
    invoke-virtual {v8, v12}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 163
    .line 164
    .line 165
    move-result-object v12

    .line 166
    check-cast v12, Landroid/content/Context;

    .line 167
    .line 168
    invoke-direct {v11, v12}, Li6/g$a;-><init>(Landroid/content/Context;)V

    .line 169
    .line 170
    .line 171
    iput-object v5, v11, Li6/g$a;->c:Ljava/lang/Object;

    .line 172
    .line 173
    invoke-virtual {v11, v6}, Li6/g$a;->b(Z)V

    .line 174
    .line 175
    .line 176
    const-string v5, "coil_crop_code"

    .line 177
    .line 178
    invoke-static {v11, v5, v9}, Li6/g$a;->d(Li6/g$a;Ljava/lang/String;Ljava/lang/Object;)V

    .line 179
    .line 180
    .line 181
    const-string v5, "coil_file_format"

    .line 182
    .line 183
    invoke-static {v11, v5, v7}, Li6/g$a;->d(Li6/g$a;Ljava/lang/String;Ljava/lang/Object;)V

    .line 184
    .line 185
    .line 186
    invoke-virtual {v11}, Li6/g$a;->a()Li6/g;

    .line 187
    .line 188
    .line 189
    move-result-object v5

    .line 190
    sget v6, Lcom/apple/android/music/ui/modal/Y;->a:F

    .line 191
    .line 192
    invoke-static {v4, v6}, LS/f1;->n(LO0/i;F)LO0/i;

    .line 193
    .line 194
    .line 195
    move-result-object v4

    .line 196
    if-nez v10, :cond_6

    .line 197
    .line 198
    move-object v6, v3

    .line 199
    goto :goto_2

    .line 200
    :cond_6
    move-object v6, v10

    .line 201
    :goto_2
    const/4 v7, 0x0

    .line 202
    const/16 v9, 0x30

    .line 203
    .line 204
    move-object v3, v5

    .line 205
    move-object v5, v4

    .line 206
    const/4 v4, 0x0

    .line 207
    const/16 v10, 0xea8

    .line 208
    .line 209
    invoke-static/range {v3 .. v10}, LY5/r;->b(Ljava/lang/Object;Ljava/lang/String;LO0/i;Lm1/k;LV0/r;Lz0/n;II)V

    .line 210
    .line 211
    .line 212
    invoke-virtual {v8, v2}, Lz0/q;->Y(Z)V

    .line 213
    .line 214
    .line 215
    goto/16 :goto_7

    .line 216
    .line 217
    :cond_7
    iget-object v5, v0, Lcom/apple/android/music/ui/modal/X;->c:Ljava/io/File;

    .line 218
    .line 219
    if-eqz v5, :cond_8

    .line 220
    .line 221
    const v3, -0x3ba46283

    .line 222
    .line 223
    .line 224
    invoke-virtual {v8, v3}, Lz0/q;->P(I)V

    .line 225
    .line 226
    .line 227
    sget v3, Lcom/apple/android/music/ui/modal/Y;->a:F

    .line 228
    .line 229
    invoke-static {v4, v3}, LS/f1;->n(LO0/i;F)LO0/i;

    .line 230
    .line 231
    .line 232
    move-result-object v3

    .line 233
    sget-object v7, Lm1/k$a;->a:Lm1/k$a$a;

    .line 234
    .line 235
    invoke-static {v5, v8}, LY5/s;->a(Ljava/lang/Object;Lz0/n;)LY5/b;

    .line 236
    .line 237
    .line 238
    move-result-object v4

    .line 239
    move-object v10, v8

    .line 240
    const/4 v8, 0x0

    .line 241
    const/4 v9, 0x0

    .line 242
    move-object v5, v3

    .line 243
    move-object v3, v4

    .line 244
    const/4 v4, 0x0

    .line 245
    const/4 v6, 0x0

    .line 246
    const/16 v11, 0x6030

    .line 247
    .line 248
    const/16 v12, 0x28

    .line 249
    .line 250
    invoke-static/range {v3 .. v12}, LK/A0;->a(LZ0/c;Ljava/lang/String;LO0/i;LO0/c;Lm1/k;FLV0/r;Lz0/n;II)V

    .line 251
    .line 252
    .line 253
    move-object v8, v10

    .line 254
    invoke-virtual {v8, v2}, Lz0/q;->Y(Z)V

    .line 255
    .line 256
    .line 257
    goto/16 :goto_7

    .line 258
    .line 259
    :cond_8
    const v4, -0x3b9d7727

    .line 260
    .line 261
    .line 262
    invoke-virtual {v8, v4}, Lz0/q;->P(I)V

    .line 263
    .line 264
    .line 265
    sget-object v4, Lq3/c;->a:Lz0/O0;

    .line 266
    .line 267
    invoke-virtual {v8, v4}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 268
    .line 269
    .line 270
    move-result-object v4

    .line 271
    check-cast v4, Landroidx/lifecycle/C;

    .line 272
    .line 273
    sget-object v5, Lcom/apple/android/music/common/N;->INSTANCE:Lcom/apple/android/music/common/N;

    .line 274
    .line 275
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 276
    .line 277
    .line 278
    iget-object v11, v0, Lcom/apple/android/music/ui/modal/X;->n:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 279
    .line 280
    invoke-static {v11}, Lcom/apple/android/music/common/N;->s(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/lang/String;

    .line 281
    .line 282
    .line 283
    move-result-object v12

    .line 284
    const v13, -0x1ab2657c

    .line 285
    .line 286
    .line 287
    invoke-virtual {v8, v13}, Lz0/q;->P(I)V

    .line 288
    .line 289
    .line 290
    invoke-virtual {v8}, Lz0/q;->A()Ljava/lang/Object;

    .line 291
    .line 292
    .line 293
    move-result-object v13

    .line 294
    sget-object v14, Lz0/n$a;->a:Lz0/n$a$a;

    .line 295
    .line 296
    if-ne v13, v14, :cond_9

    .line 297
    .line 298
    invoke-static {v12}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 299
    .line 300
    .line 301
    move-result-object v13

    .line 302
    invoke-virtual {v8, v13}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 303
    .line 304
    .line 305
    :cond_9
    check-cast v13, Lz0/t0;

    .line 306
    .line 307
    invoke-virtual {v8, v2}, Lz0/q;->Y(Z)V

    .line 308
    .line 309
    .line 310
    const v12, -0x1ab25d0e

    .line 311
    .line 312
    .line 313
    invoke-virtual {v8, v12}, Lz0/q;->P(I)V

    .line 314
    .line 315
    .line 316
    invoke-interface {v13}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 317
    .line 318
    .line 319
    move-result-object v12

    .line 320
    check-cast v12, Ljava/lang/String;

    .line 321
    .line 322
    if-eqz v12, :cond_a

    .line 323
    .line 324
    invoke-virtual {v12}, Ljava/lang/String;->length()I

    .line 325
    .line 326
    .line 327
    move-result v12

    .line 328
    if-nez v12, :cond_e

    .line 329
    .line 330
    :cond_a
    if-eqz v11, :cond_b

    .line 331
    .line 332
    invoke-virtual {v11, v7, v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->toCollectionItemView(Landroid/os/Bundle;Z)Lcom/apple/android/music/model/CollectionItemView;

    .line 333
    .line 334
    .line 335
    move-result-object v7

    .line 336
    :cond_b
    if-nez v7, :cond_c

    .line 337
    .line 338
    goto :goto_3

    .line 339
    :cond_c
    new-instance v12, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;

    .line 340
    .line 341
    invoke-direct {v12, v7}, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;-><init>(Lcom/apple/android/music/model/CollectionItemView;)V

    .line 342
    .line 343
    .line 344
    invoke-virtual {v5, v12}, Lcom/apple/android/music/common/N;->w(Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;)V

    .line 345
    .line 346
    .line 347
    invoke-virtual {v12}, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;->getLiveImageUrls()Landroidx/lifecycle/H;

    .line 348
    .line 349
    .line 350
    move-result-object v5

    .line 351
    const v7, -0x717824ad

    .line 352
    .line 353
    .line 354
    invoke-virtual {v8, v7}, Lz0/q;->P(I)V

    .line 355
    .line 356
    .line 357
    invoke-virtual {v8}, Lz0/q;->A()Ljava/lang/Object;

    .line 358
    .line 359
    .line 360
    move-result-object v7

    .line 361
    if-ne v7, v14, :cond_d

    .line 362
    .line 363
    new-instance v7, Lcom/apple/android/music/ui/modal/W;

    .line 364
    .line 365
    const/4 v14, 0x0

    .line 366
    invoke-direct {v7, v13, v14}, Lcom/apple/android/music/ui/modal/W;-><init>(Lz0/t0;I)V

    .line 367
    .line 368
    .line 369
    new-instance v14, Lcom/apple/android/music/ui/modal/ContextMenuImageKt$sam$androidx_lifecycle_Observer$0;

    .line 370
    .line 371
    invoke-direct {v14, v7}, Lcom/apple/android/music/ui/modal/ContextMenuImageKt$sam$androidx_lifecycle_Observer$0;-><init>(Loi/l;)V

    .line 372
    .line 373
    .line 374
    invoke-virtual {v8, v14}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 375
    .line 376
    .line 377
    move-object v7, v14

    .line 378
    :cond_d
    check-cast v7, Landroidx/lifecycle/K;

    .line 379
    .line 380
    invoke-virtual {v8, v2}, Lz0/q;->Y(Z)V

    .line 381
    .line 382
    .line 383
    invoke-virtual {v5, v4, v7}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 384
    .line 385
    .line 386
    invoke-virtual {v12}, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;->notifyInitialImageUrl()V

    .line 387
    .line 388
    .line 389
    :cond_e
    :goto_3
    invoke-virtual {v8, v2}, Lz0/q;->Y(Z)V

    .line 390
    .line 391
    .line 392
    invoke-interface {v13}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 393
    .line 394
    .line 395
    move-result-object v4

    .line 396
    check-cast v4, Ljava/lang/String;

    .line 397
    .line 398
    sget-object v4, LO0/i$a;->a:LO0/i$a;

    .line 399
    .line 400
    sget-object v5, LO0/c$a;->a:LO0/e;

    .line 401
    .line 402
    invoke-static {v5, v2}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 403
    .line 404
    .line 405
    move-result-object v5

    .line 406
    iget-wide v14, v8, Lz0/q;->T:J

    .line 407
    .line 408
    invoke-static {v14, v15}, Ljava/lang/Long;->hashCode(J)I

    .line 409
    .line 410
    .line 411
    move-result v7

    .line 412
    invoke-virtual {v8}, Lz0/q;->T()Lz0/J0;

    .line 413
    .line 414
    .line 415
    move-result-object v12

    .line 416
    invoke-static {v4, v8}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 417
    .line 418
    .line 419
    move-result-object v4

    .line 420
    sget-object v14, Lo1/g;->I:Lo1/g$a;

    .line 421
    .line 422
    invoke-virtual {v14}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 423
    .line 424
    .line 425
    sget-object v14, Lo1/g$a;->b:Lo1/E$a;

    .line 426
    .line 427
    invoke-virtual {v8}, Lz0/q;->G()V

    .line 428
    .line 429
    .line 430
    iget-boolean v15, v8, Lz0/q;->S:Z

    .line 431
    .line 432
    if-eqz v15, :cond_f

    .line 433
    .line 434
    invoke-virtual {v8, v14}, Lz0/q;->H(Loi/a;)V

    .line 435
    .line 436
    .line 437
    goto :goto_4

    .line 438
    :cond_f
    invoke-virtual {v8}, Lz0/q;->r()V

    .line 439
    .line 440
    .line 441
    :goto_4
    sget-object v14, Lo1/g$a;->f:Lo1/g$a$c;

    .line 442
    .line 443
    invoke-static {v5, v14, v8}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 444
    .line 445
    .line 446
    sget-object v5, Lo1/g$a;->e:Lo1/g$a$e;

    .line 447
    .line 448
    invoke-static {v12, v5, v8}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 449
    .line 450
    .line 451
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 452
    .line 453
    .line 454
    move-result-object v5

    .line 455
    sget-object v7, Lo1/g$a;->g:Lo1/g$a$b;

    .line 456
    .line 457
    invoke-static {v8, v5, v7}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 458
    .line 459
    .line 460
    sget-object v5, Lo1/g$a;->h:Lo1/g$a$a;

    .line 461
    .line 462
    invoke-static {v8, v5}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 463
    .line 464
    .line 465
    sget-object v5, Lo1/g$a;->d:Lo1/g$a$d;

    .line 466
    .line 467
    invoke-static {v4, v5, v8}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 468
    .line 469
    .line 470
    sget-object v4, LS/q;->a:LS/q;

    .line 471
    .line 472
    invoke-interface {v13}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 473
    .line 474
    .line 475
    move-result-object v5

    .line 476
    check-cast v5, Ljava/lang/String;

    .line 477
    .line 478
    if-nez v9, :cond_10

    .line 479
    .line 480
    sget-object v7, Lj7/a;->SPECIFIC_RECTANGLE:Lj7/a;

    .line 481
    .line 482
    invoke-virtual {v7}, Lj7/a;->a()Ljava/lang/String;

    .line 483
    .line 484
    .line 485
    move-result-object v9

    .line 486
    :cond_10
    if-nez v10, :cond_11

    .line 487
    .line 488
    goto :goto_5

    .line 489
    :cond_11
    move-object v3, v10

    .line 490
    :goto_5
    if-eqz v11, :cond_12

    .line 491
    .line 492
    invoke-static {v11}, Lcom/apple/android/music/utils/q0;->c(Lcom/apple/android/music/mediaapi/models/MediaEntity;)I

    .line 493
    .line 494
    .line 495
    move-result v7

    .line 496
    goto :goto_6

    .line 497
    :cond_12
    const v7, 0x7f08078a

    .line 498
    .line 499
    .line 500
    :goto_6
    invoke-static {v7, v8, v2}, Lu1/c;->a(ILz0/n;I)LZ0/c;

    .line 501
    .line 502
    .line 503
    move-result-object v13

    .line 504
    const/4 v15, 0x0

    .line 505
    const/16 v17, 0x0

    .line 506
    .line 507
    move-object v10, v8

    .line 508
    move-object v8, v3

    .line 509
    iget-object v3, v0, Lcom/apple/android/music/ui/modal/X;->d:LO0/i;

    .line 510
    .line 511
    move-object v7, v4

    .line 512
    const/4 v4, 0x0

    .line 513
    move-object v11, v7

    .line 514
    const/4 v7, 0x0

    .line 515
    move v12, v6

    .line 516
    move-object v6, v9

    .line 517
    const/4 v9, 0x0

    .line 518
    move-object/from16 v16, v10

    .line 519
    .line 520
    const/4 v10, 0x0

    .line 521
    move-object v14, v11

    .line 522
    const/4 v11, 0x3

    .line 523
    move/from16 v18, v12

    .line 524
    .line 525
    const/4 v12, 0x0

    .line 526
    move-object/from16 v19, v14

    .line 527
    .line 528
    const/4 v14, 0x0

    .line 529
    move/from16 v20, v18

    .line 530
    .line 531
    const/16 v18, 0x8

    .line 532
    .line 533
    move-object/from16 v21, v19

    .line 534
    .line 535
    const/16 v19, 0x1a52

    .line 536
    .line 537
    move-object/from16 v1, v21

    .line 538
    .line 539
    invoke-static/range {v3 .. v19}, LSb/F0;->a(LO0/i;FLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lm1/k;Landroid/graphics/drawable/ColorDrawable;LV0/B;ILjava/util/List;LZ0/c;LU0/f;Loi/l;Lz0/n;III)V

    .line 540
    .line 541
    .line 542
    move-object/from16 v8, v16

    .line 543
    .line 544
    const v3, -0x7177857c

    .line 545
    .line 546
    .line 547
    invoke-virtual {v8, v3}, Lz0/q;->P(I)V

    .line 548
    .line 549
    .line 550
    iget-boolean v3, v0, Lcom/apple/android/music/ui/modal/X;->k:Z

    .line 551
    .line 552
    if-eqz v3, :cond_13

    .line 553
    .line 554
    const v3, 0x7f08031f

    .line 555
    .line 556
    .line 557
    const/4 v4, 0x6

    .line 558
    invoke-static {v3, v8, v4}, Lu1/c;->a(ILz0/n;I)LZ0/c;

    .line 559
    .line 560
    .line 561
    move-result-object v3

    .line 562
    sget-object v4, LO0/c$a;->e:LO0/e;

    .line 563
    .line 564
    iget-object v5, v0, Lcom/apple/android/music/ui/modal/X;->l:LO0/i;

    .line 565
    .line 566
    invoke-virtual {v1, v5, v4}, LS/q;->a(LO0/i;LO0/e;)LO0/i;

    .line 567
    .line 568
    .line 569
    move-result-object v5

    .line 570
    const v1, 0x7f1407d1

    .line 571
    .line 572
    .line 573
    invoke-static {v8, v1}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 574
    .line 575
    .line 576
    move-result-object v4

    .line 577
    move-object v10, v8

    .line 578
    const/4 v8, 0x0

    .line 579
    const/4 v9, 0x0

    .line 580
    const/4 v6, 0x0

    .line 581
    const/4 v7, 0x0

    .line 582
    const/16 v11, 0x8

    .line 583
    .line 584
    const/16 v12, 0x78

    .line 585
    .line 586
    invoke-static/range {v3 .. v12}, LK/A0;->a(LZ0/c;Ljava/lang/String;LO0/i;LO0/c;Lm1/k;FLV0/r;Lz0/n;II)V

    .line 587
    .line 588
    .line 589
    move-object v8, v10

    .line 590
    :cond_13
    const/4 v12, 0x1

    .line 591
    invoke-static {v8, v2, v12, v2}, LF9/k;->g(Lz0/q;ZZZ)V

    .line 592
    .line 593
    .line 594
    :goto_7
    invoke-virtual {v8}, Lz0/q;->a0()Lz0/S0;

    .line 595
    .line 596
    .line 597
    move-result-object v1

    .line 598
    if-eqz v1, :cond_14

    .line 599
    .line 600
    new-instance v2, Lcom/apple/android/music/commerce/fragments/Z;

    .line 601
    .line 602
    const/4 v3, 0x2

    .line 603
    move/from16 v4, p2

    .line 604
    .line 605
    invoke-direct {v2, v4, v3, v0}, Lcom/apple/android/music/commerce/fragments/Z;-><init>(IILjava/lang/Object;)V

    .line 606
    .line 607
    .line 608
    iput-object v2, v1, Lz0/S0;->d:Loi/p;

    .line 609
    .line 610
    :cond_14
    return-void
.end method
