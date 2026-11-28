.class public final LSb/x2;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(Ljava/util/List;Ljava/io/Serializable;Loi/l;Lz0/n;I)V
    .locals 49
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "LSa/Q;",
            ">;",
            "Ljava/io/Serializable;",
            "Loi/l<",
            "-",
            "Ljava/io/Serializable;",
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
    move-object/from16 v1, p1

    .line 4
    .line 5
    move-object/from16 v2, p2

    .line 6
    .line 7
    const/4 v5, 0x2

    .line 8
    const-string v6, "selections"

    .line 9
    .line 10
    invoke-static {v0, v6}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    const-string v6, "selected"

    .line 14
    .line 15
    invoke-static {v1, v6}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    const-string v6, "onSelect"

    .line 19
    .line 20
    invoke-static {v2, v6}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    const v6, -0x446f70a2

    .line 24
    .line 25
    .line 26
    move-object/from16 v7, p3

    .line 27
    .line 28
    invoke-interface {v7, v6}, Lz0/n;->i(I)Lz0/q;

    .line 29
    .line 30
    .line 31
    move-result-object v11

    .line 32
    invoke-virtual {v11, v0}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 33
    .line 34
    .line 35
    move-result v6

    .line 36
    if-eqz v6, :cond_0

    .line 37
    .line 38
    const/4 v6, 0x4

    .line 39
    goto :goto_0

    .line 40
    :cond_0
    move v6, v5

    .line 41
    :goto_0
    or-int v6, p4, v6

    .line 42
    .line 43
    invoke-virtual {v11, v1}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 44
    .line 45
    .line 46
    move-result v7

    .line 47
    if-eqz v7, :cond_1

    .line 48
    .line 49
    const/16 v7, 0x20

    .line 50
    .line 51
    goto :goto_1

    .line 52
    :cond_1
    const/16 v7, 0x10

    .line 53
    .line 54
    :goto_1
    or-int/2addr v6, v7

    .line 55
    invoke-virtual {v11, v2}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 56
    .line 57
    .line 58
    move-result v7

    .line 59
    if-eqz v7, :cond_2

    .line 60
    .line 61
    const/16 v7, 0x100

    .line 62
    .line 63
    goto :goto_2

    .line 64
    :cond_2
    const/16 v7, 0x80

    .line 65
    .line 66
    :goto_2
    or-int/2addr v6, v7

    .line 67
    and-int/lit16 v7, v6, 0x93

    .line 68
    .line 69
    const/16 v9, 0x92

    .line 70
    .line 71
    if-ne v7, v9, :cond_4

    .line 72
    .line 73
    invoke-virtual {v11}, Lz0/q;->j()Z

    .line 74
    .line 75
    .line 76
    move-result v7

    .line 77
    if-nez v7, :cond_3

    .line 78
    .line 79
    goto :goto_3

    .line 80
    :cond_3
    invoke-virtual {v11}, Lz0/q;->I()V

    .line 81
    .line 82
    .line 83
    goto/16 :goto_13

    .line 84
    .line 85
    :cond_4
    :goto_3
    sget-object v7, LO0/i$a;->a:LO0/i$a;

    .line 86
    .line 87
    const v9, 0x7f0700e6

    .line 88
    .line 89
    .line 90
    invoke-static {v11, v9}, LE1/M;->f(Lz0/n;I)F

    .line 91
    .line 92
    .line 93
    move-result v9

    .line 94
    const/4 v10, 0x0

    .line 95
    invoke-static {v7, v9, v10, v5}, LS/O0;->h(LO0/i;FFI)LO0/i;

    .line 96
    .line 97
    .line 98
    move-result-object v9

    .line 99
    invoke-static {v9}, LBh/b;->g(LO0/i;)LO0/i;

    .line 100
    .line 101
    .line 102
    move-result-object v9

    .line 103
    sget-object v12, LS/e;->c:LS/e$l;

    .line 104
    .line 105
    sget-object v13, LO0/c$a;->m:LO0/e$a;

    .line 106
    .line 107
    const/4 v14, 0x0

    .line 108
    invoke-static {v12, v13, v11, v14}, LS/x;->a(LS/e$m;LO0/e$a;Lz0/n;I)LS/z;

    .line 109
    .line 110
    .line 111
    move-result-object v12

    .line 112
    iget-wide v14, v11, Lz0/q;->T:J

    .line 113
    .line 114
    invoke-static {v14, v15}, Ljava/lang/Long;->hashCode(J)I

    .line 115
    .line 116
    .line 117
    move-result v14

    .line 118
    invoke-virtual {v11}, Lz0/q;->T()Lz0/J0;

    .line 119
    .line 120
    .line 121
    move-result-object v15

    .line 122
    invoke-static {v9, v11}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 123
    .line 124
    .line 125
    move-result-object v9

    .line 126
    sget-object v16, Lo1/g;->I:Lo1/g$a;

    .line 127
    .line 128
    invoke-virtual/range {v16 .. v16}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 129
    .line 130
    .line 131
    const/16 v32, 0x1

    .line 132
    .line 133
    sget-object v4, Lo1/g$a;->b:Lo1/E$a;

    .line 134
    .line 135
    invoke-virtual {v11}, Lz0/q;->G()V

    .line 136
    .line 137
    .line 138
    iget-boolean v8, v11, Lz0/q;->S:Z

    .line 139
    .line 140
    if-eqz v8, :cond_5

    .line 141
    .line 142
    invoke-virtual {v11, v4}, Lz0/q;->H(Loi/a;)V

    .line 143
    .line 144
    .line 145
    goto :goto_4

    .line 146
    :cond_5
    invoke-virtual {v11}, Lz0/q;->r()V

    .line 147
    .line 148
    .line 149
    :goto_4
    sget-object v4, Lo1/g$a;->f:Lo1/g$a$c;

    .line 150
    .line 151
    invoke-static {v12, v4, v11}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 152
    .line 153
    .line 154
    sget-object v4, Lo1/g$a;->e:Lo1/g$a$e;

    .line 155
    .line 156
    invoke-static {v15, v4, v11}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 157
    .line 158
    .line 159
    invoke-static {v14}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 160
    .line 161
    .line 162
    move-result-object v4

    .line 163
    sget-object v8, Lo1/g$a;->g:Lo1/g$a$b;

    .line 164
    .line 165
    invoke-static {v11, v4, v8}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 166
    .line 167
    .line 168
    sget-object v4, Lo1/g$a;->h:Lo1/g$a$a;

    .line 169
    .line 170
    invoke-static {v11, v4}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 171
    .line 172
    .line 173
    sget-object v4, Lo1/g$a;->d:Lo1/g$a$d;

    .line 174
    .line 175
    invoke-static {v9, v4, v11}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 176
    .line 177
    .line 178
    const v4, -0x66aa33e5

    .line 179
    .line 180
    .line 181
    invoke-virtual {v11, v4}, Lz0/q;->P(I)V

    .line 182
    .line 183
    .line 184
    move-object v4, v0

    .line 185
    check-cast v4, Ljava/lang/Iterable;

    .line 186
    .line 187
    invoke-interface {v4}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 188
    .line 189
    .line 190
    move-result-object v4

    .line 191
    const/4 v8, 0x0

    .line 192
    :goto_5
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 193
    .line 194
    .line 195
    move-result v9

    .line 196
    if-eqz v9, :cond_13

    .line 197
    .line 198
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 199
    .line 200
    .line 201
    move-result-object v9

    .line 202
    add-int/lit8 v33, v8, 0x1

    .line 203
    .line 204
    if-ltz v8, :cond_12

    .line 205
    .line 206
    check-cast v9, LSa/Q;

    .line 207
    .line 208
    iget-object v12, v9, LSa/Q;->a:Ljava/io/Serializable;

    .line 209
    .line 210
    invoke-virtual {v1, v12}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 211
    .line 212
    .line 213
    move-result v18

    .line 214
    if-nez v8, :cond_6

    .line 215
    .line 216
    move/from16 v34, v32

    .line 217
    .line 218
    goto :goto_6

    .line 219
    :cond_6
    const/16 v34, 0x0

    .line 220
    .line 221
    :goto_6
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 222
    .line 223
    .line 224
    move-result v12

    .line 225
    add-int/lit8 v12, v12, -0x1

    .line 226
    .line 227
    if-ne v8, v12, :cond_7

    .line 228
    .line 229
    move/from16 v35, v32

    .line 230
    .line 231
    goto :goto_7

    .line 232
    :cond_7
    const/16 v35, 0x0

    .line 233
    .line 234
    :goto_7
    const/high16 v8, 0x3f800000    # 1.0f

    .line 235
    .line 236
    invoke-static {v7, v8}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 237
    .line 238
    .line 239
    move-result-object v12

    .line 240
    const v14, 0x7f070543

    .line 241
    .line 242
    .line 243
    invoke-static {v11, v14}, LE1/M;->f(Lz0/n;I)F

    .line 244
    .line 245
    .line 246
    move-result v14

    .line 247
    invoke-static {v12, v14, v10, v5}, LS/f1;->h(LO0/i;FFI)LO0/i;

    .line 248
    .line 249
    .line 250
    move-result-object v17

    .line 251
    new-instance v12, Lw1/l;

    .line 252
    .line 253
    const/4 v14, 0x3

    .line 254
    invoke-direct {v12, v14}, Lw1/l;-><init>(I)V

    .line 255
    .line 256
    .line 257
    const v14, -0x72055f

    .line 258
    .line 259
    .line 260
    invoke-virtual {v11, v14}, Lz0/q;->P(I)V

    .line 261
    .line 262
    .line 263
    and-int/lit16 v14, v6, 0x380

    .line 264
    .line 265
    const/16 v15, 0x100

    .line 266
    .line 267
    if-ne v14, v15, :cond_8

    .line 268
    .line 269
    move/from16 v14, v32

    .line 270
    .line 271
    goto :goto_8

    .line 272
    :cond_8
    const/4 v14, 0x0

    .line 273
    :goto_8
    invoke-virtual {v11, v9}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 274
    .line 275
    .line 276
    move-result v16

    .line 277
    or-int v14, v14, v16

    .line 278
    .line 279
    invoke-virtual {v11}, Lz0/q;->A()Ljava/lang/Object;

    .line 280
    .line 281
    .line 282
    move-result-object v10

    .line 283
    if-nez v14, :cond_9

    .line 284
    .line 285
    sget-object v14, Lz0/n$a;->a:Lz0/n$a$a;

    .line 286
    .line 287
    if-ne v10, v14, :cond_a

    .line 288
    .line 289
    :cond_9
    new-instance v10, LCk/E;

    .line 290
    .line 291
    invoke-direct {v10, v2, v5, v9}, LCk/E;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 292
    .line 293
    .line 294
    invoke-virtual {v11, v10}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 295
    .line 296
    .line 297
    :cond_a
    move-object/from16 v21, v10

    .line 298
    .line 299
    check-cast v21, Loi/a;

    .line 300
    .line 301
    const/4 v10, 0x0

    .line 302
    invoke-virtual {v11, v10}, Lz0/q;->Y(Z)V

    .line 303
    .line 304
    .line 305
    const/16 v22, 0xa

    .line 306
    .line 307
    const/16 v19, 0x0

    .line 308
    .line 309
    move-object/from16 v20, v12

    .line 310
    .line 311
    invoke-static/range {v17 .. v22}, LZ/c;->b(LO0/i;ZZLw1/l;Loi/a;I)LO0/i;

    .line 312
    .line 313
    .line 314
    move-result-object v10

    .line 315
    move/from16 v36, v18

    .line 316
    .line 317
    sget-object v12, LO0/c$a;->k:LO0/e$b;

    .line 318
    .line 319
    sget-object v14, LS/e;->a:LS/e$k;

    .line 320
    .line 321
    const/16 v5, 0x30

    .line 322
    .line 323
    invoke-static {v14, v12, v11, v5}, LS/Y0;->a(LS/e$e;LO0/e$b;Lz0/n;I)LS/a1;

    .line 324
    .line 325
    .line 326
    move-result-object v5

    .line 327
    move-object v12, v9

    .line 328
    iget-wide v8, v11, Lz0/q;->T:J

    .line 329
    .line 330
    invoke-static {v8, v9}, Ljava/lang/Long;->hashCode(J)I

    .line 331
    .line 332
    .line 333
    move-result v8

    .line 334
    invoke-virtual {v11}, Lz0/q;->T()Lz0/J0;

    .line 335
    .line 336
    .line 337
    move-result-object v9

    .line 338
    invoke-static {v10, v11}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 339
    .line 340
    .line 341
    move-result-object v10

    .line 342
    sget-object v17, Lo1/g;->I:Lo1/g$a;

    .line 343
    .line 344
    invoke-virtual/range {v17 .. v17}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 345
    .line 346
    .line 347
    move/from16 v17, v8

    .line 348
    .line 349
    sget-object v8, Lo1/g$a;->b:Lo1/E$a;

    .line 350
    .line 351
    invoke-virtual {v11}, Lz0/q;->G()V

    .line 352
    .line 353
    .line 354
    iget-boolean v14, v11, Lz0/q;->S:Z

    .line 355
    .line 356
    if-eqz v14, :cond_b

    .line 357
    .line 358
    invoke-virtual {v11, v8}, Lz0/q;->H(Loi/a;)V

    .line 359
    .line 360
    .line 361
    goto :goto_9

    .line 362
    :cond_b
    invoke-virtual {v11}, Lz0/q;->r()V

    .line 363
    .line 364
    .line 365
    :goto_9
    sget-object v14, Lo1/g$a;->f:Lo1/g$a$c;

    .line 366
    .line 367
    invoke-static {v5, v14, v11}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 368
    .line 369
    .line 370
    sget-object v5, Lo1/g$a;->e:Lo1/g$a$e;

    .line 371
    .line 372
    invoke-static {v9, v5, v11}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 373
    .line 374
    .line 375
    invoke-static/range {v17 .. v17}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 376
    .line 377
    .line 378
    move-result-object v9

    .line 379
    move-object/from16 v17, v12

    .line 380
    .line 381
    sget-object v12, Lo1/g$a;->g:Lo1/g$a$b;

    .line 382
    .line 383
    invoke-static {v11, v9, v12}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 384
    .line 385
    .line 386
    sget-object v9, Lo1/g$a;->h:Lo1/g$a$a;

    .line 387
    .line 388
    invoke-static {v11, v9}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 389
    .line 390
    .line 391
    sget-object v15, Lo1/g$a;->d:Lo1/g$a$d;

    .line 392
    .line 393
    invoke-static {v10, v15, v11}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 394
    .line 395
    .line 396
    move/from16 v37, v6

    .line 397
    .line 398
    move-object/from16 v18, v7

    .line 399
    .line 400
    const/high16 v10, 0x3f800000    # 1.0f

    .line 401
    .line 402
    float-to-double v6, v10

    .line 403
    const-wide/16 v20, 0x0

    .line 404
    .line 405
    cmpl-double v6, v6, v20

    .line 406
    .line 407
    if-lez v6, :cond_c

    .line 408
    .line 409
    goto :goto_a

    .line 410
    :cond_c
    const-string v6, "invalid weight; must be greater than zero"

    .line 411
    .line 412
    invoke-static {v6}, LT/a;->a(Ljava/lang/String;)V

    .line 413
    .line 414
    .line 415
    :goto_a
    new-instance v6, LS/x0;

    .line 416
    .line 417
    move/from16 v7, v32

    .line 418
    .line 419
    invoke-direct {v6, v10, v7}, LS/x0;-><init>(FZ)V

    .line 420
    .line 421
    .line 422
    sget-object v7, LS/e;->c:LS/e$l;

    .line 423
    .line 424
    const/4 v10, 0x0

    .line 425
    invoke-static {v7, v13, v11, v10}, LS/x;->a(LS/e$m;LO0/e$a;Lz0/n;I)LS/z;

    .line 426
    .line 427
    .line 428
    move-result-object v7

    .line 429
    iget-wide v0, v11, Lz0/q;->T:J

    .line 430
    .line 431
    invoke-static {v0, v1}, Ljava/lang/Long;->hashCode(J)I

    .line 432
    .line 433
    .line 434
    move-result v0

    .line 435
    invoke-virtual {v11}, Lz0/q;->T()Lz0/J0;

    .line 436
    .line 437
    .line 438
    move-result-object v1

    .line 439
    invoke-static {v6, v11}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 440
    .line 441
    .line 442
    move-result-object v6

    .line 443
    invoke-virtual {v11}, Lz0/q;->G()V

    .line 444
    .line 445
    .line 446
    iget-boolean v10, v11, Lz0/q;->S:Z

    .line 447
    .line 448
    if-eqz v10, :cond_d

    .line 449
    .line 450
    invoke-virtual {v11, v8}, Lz0/q;->H(Loi/a;)V

    .line 451
    .line 452
    .line 453
    goto :goto_b

    .line 454
    :cond_d
    invoke-virtual {v11}, Lz0/q;->r()V

    .line 455
    .line 456
    .line 457
    :goto_b
    invoke-static {v7, v14, v11}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 458
    .line 459
    .line 460
    invoke-static {v1, v5, v11}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 461
    .line 462
    .line 463
    invoke-static {v0, v11, v12, v11, v9}, LJ3/x;->f(ILz0/q;Lo1/g$a$b;Lz0/q;Lo1/g$a$a;)V

    .line 464
    .line 465
    .line 466
    invoke-static {v6, v15, v11}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 467
    .line 468
    .line 469
    sget-object v0, LRb/n;->d:Lz0/E1;

    .line 470
    .line 471
    invoke-virtual {v11, v0}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 472
    .line 473
    .line 474
    move-result-object v1

    .line 475
    check-cast v1, Lbc/a;

    .line 476
    .line 477
    iget-wide v6, v1, Lbc/a;->z:J

    .line 478
    .line 479
    sget-object v1, LRb/n;->e:Lz0/E1;

    .line 480
    .line 481
    invoke-virtual {v11, v1}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 482
    .line 483
    .line 484
    move-result-object v10

    .line 485
    check-cast v10, Lbc/g;

    .line 486
    .line 487
    iget-object v10, v10, Lbc/g;->l:Lg8/a;

    .line 488
    .line 489
    invoke-virtual {v10, v11}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 490
    .line 491
    .line 492
    move-result-object v27

    .line 493
    const/16 v26, 0x0

    .line 494
    .line 495
    const/16 v29, 0x0

    .line 496
    .line 497
    move-wide/from16 v20, v6

    .line 498
    .line 499
    move-object/from16 v10, v17

    .line 500
    .line 501
    iget-object v7, v10, LSa/Q;->b:Ljava/lang/String;

    .line 502
    .line 503
    move-object v6, v8

    .line 504
    const/4 v8, 0x0

    .line 505
    move-object/from16 v28, v11

    .line 506
    .line 507
    move-object/from16 v17, v12

    .line 508
    .line 509
    const-wide/16 v11, 0x0

    .line 510
    .line 511
    move-object/from16 v22, v13

    .line 512
    .line 513
    const/4 v13, 0x0

    .line 514
    move-object/from16 v23, v14

    .line 515
    .line 516
    const/4 v14, 0x0

    .line 517
    move-object/from16 v24, v15

    .line 518
    .line 519
    const/4 v15, 0x0

    .line 520
    move-object/from16 v30, v17

    .line 521
    .line 522
    const/16 v25, 0x0

    .line 523
    .line 524
    const-wide/16 v16, 0x0

    .line 525
    .line 526
    move-object/from16 v31, v18

    .line 527
    .line 528
    const/16 v18, 0x0

    .line 529
    .line 530
    const/16 v38, 0x100

    .line 531
    .line 532
    const/16 v19, 0x0

    .line 533
    .line 534
    move-object/from16 v40, v9

    .line 535
    .line 536
    move-object/from16 v39, v10

    .line 537
    .line 538
    move-wide/from16 v9, v20

    .line 539
    .line 540
    const-wide/16 v20, 0x0

    .line 541
    .line 542
    move-object/from16 v41, v22

    .line 543
    .line 544
    const/16 v22, 0x0

    .line 545
    .line 546
    move-object/from16 v42, v23

    .line 547
    .line 548
    const/16 v23, 0x0

    .line 549
    .line 550
    move-object/from16 v43, v24

    .line 551
    .line 552
    const/16 v24, 0x0

    .line 553
    .line 554
    move/from16 v44, v25

    .line 555
    .line 556
    const/16 v25, 0x0

    .line 557
    .line 558
    move-object/from16 v45, v30

    .line 559
    .line 560
    const/16 v30, 0x0

    .line 561
    .line 562
    move-object/from16 v46, v31

    .line 563
    .line 564
    const v31, 0x1fffa

    .line 565
    .line 566
    .line 567
    move-object/from16 v2, v39

    .line 568
    .line 569
    move-object/from16 v39, v4

    .line 570
    .line 571
    move-object v4, v6

    .line 572
    move-object v6, v2

    .line 573
    move-object/from16 v47, v40

    .line 574
    .line 575
    move-object/from16 v2, v42

    .line 576
    .line 577
    move-object/from16 v48, v43

    .line 578
    .line 579
    move-object/from16 v3, v45

    .line 580
    .line 581
    invoke-static/range {v7 .. v31}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 582
    .line 583
    .line 584
    move-object/from16 v11, v28

    .line 585
    .line 586
    const v7, -0xcd4949b

    .line 587
    .line 588
    .line 589
    invoke-virtual {v11, v7}, Lz0/q;->P(I)V

    .line 590
    .line 591
    .line 592
    iget-object v7, v6, LSa/Q;->c:Ljava/lang/String;

    .line 593
    .line 594
    if-nez v7, :cond_e

    .line 595
    .line 596
    :goto_c
    const/4 v10, 0x0

    .line 597
    goto :goto_d

    .line 598
    :cond_e
    invoke-virtual {v11, v1}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 599
    .line 600
    .line 601
    move-result-object v1

    .line 602
    check-cast v1, Lbc/g;

    .line 603
    .line 604
    iget-object v1, v1, Lbc/g;->q:Lg8/a;

    .line 605
    .line 606
    invoke-virtual {v1, v11}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 607
    .line 608
    .line 609
    move-result-object v27

    .line 610
    invoke-virtual {v11, v0}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 611
    .line 612
    .line 613
    move-result-object v1

    .line 614
    check-cast v1, Lbc/a;

    .line 615
    .line 616
    iget-wide v9, v1, Lbc/a;->A:J

    .line 617
    .line 618
    const/16 v26, 0x0

    .line 619
    .line 620
    const/16 v29, 0x0

    .line 621
    .line 622
    const/4 v8, 0x0

    .line 623
    move-object/from16 v28, v11

    .line 624
    .line 625
    const-wide/16 v11, 0x0

    .line 626
    .line 627
    const/4 v13, 0x0

    .line 628
    const/4 v14, 0x0

    .line 629
    const/4 v15, 0x0

    .line 630
    const-wide/16 v16, 0x0

    .line 631
    .line 632
    const/16 v18, 0x0

    .line 633
    .line 634
    const/16 v19, 0x0

    .line 635
    .line 636
    const-wide/16 v20, 0x0

    .line 637
    .line 638
    const/16 v22, 0x0

    .line 639
    .line 640
    const/16 v23, 0x0

    .line 641
    .line 642
    const/16 v24, 0x0

    .line 643
    .line 644
    const/16 v25, 0x0

    .line 645
    .line 646
    const/16 v30, 0x0

    .line 647
    .line 648
    const v31, 0x1fffa

    .line 649
    .line 650
    .line 651
    invoke-static/range {v7 .. v31}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 652
    .line 653
    .line 654
    move-object/from16 v11, v28

    .line 655
    .line 656
    sget-object v1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 657
    .line 658
    goto :goto_c

    .line 659
    :goto_d
    invoke-virtual {v11, v10}, Lz0/q;->Y(Z)V

    .line 660
    .line 661
    .line 662
    const/4 v7, 0x1

    .line 663
    invoke-virtual {v11, v7}, Lz0/q;->Y(Z)V

    .line 664
    .line 665
    .line 666
    const v1, 0x7f07050d

    .line 667
    .line 668
    .line 669
    invoke-static {v11, v1}, LE1/M;->f(Lz0/n;I)F

    .line 670
    .line 671
    .line 672
    move-result v13

    .line 673
    const/4 v15, 0x0

    .line 674
    const/16 v16, 0x0

    .line 675
    .line 676
    const/4 v14, 0x0

    .line 677
    const/16 v17, 0xe

    .line 678
    .line 679
    move-object/from16 v12, v46

    .line 680
    .line 681
    invoke-static/range {v12 .. v17}, LS/O0;->j(LO0/i;FFFFI)LO0/i;

    .line 682
    .line 683
    .line 684
    move-result-object v6

    .line 685
    sget-object v7, LO0/c$a;->a:LO0/e;

    .line 686
    .line 687
    const/4 v10, 0x0

    .line 688
    invoke-static {v7, v10}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 689
    .line 690
    .line 691
    move-result-object v7

    .line 692
    iget-wide v8, v11, Lz0/q;->T:J

    .line 693
    .line 694
    invoke-static {v8, v9}, Ljava/lang/Long;->hashCode(J)I

    .line 695
    .line 696
    .line 697
    move-result v8

    .line 698
    invoke-virtual {v11}, Lz0/q;->T()Lz0/J0;

    .line 699
    .line 700
    .line 701
    move-result-object v9

    .line 702
    invoke-static {v6, v11}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 703
    .line 704
    .line 705
    move-result-object v6

    .line 706
    invoke-virtual {v11}, Lz0/q;->G()V

    .line 707
    .line 708
    .line 709
    iget-boolean v10, v11, Lz0/q;->S:Z

    .line 710
    .line 711
    if-eqz v10, :cond_f

    .line 712
    .line 713
    invoke-virtual {v11, v4}, Lz0/q;->H(Loi/a;)V

    .line 714
    .line 715
    .line 716
    goto :goto_e

    .line 717
    :cond_f
    invoke-virtual {v11}, Lz0/q;->r()V

    .line 718
    .line 719
    .line 720
    :goto_e
    invoke-static {v7, v2, v11}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 721
    .line 722
    .line 723
    invoke-static {v9, v5, v11}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 724
    .line 725
    .line 726
    move-object/from16 v2, v47

    .line 727
    .line 728
    invoke-static {v8, v11, v3, v11, v2}, LJ3/x;->f(ILz0/q;Lo1/g$a$b;Lz0/q;Lo1/g$a$a;)V

    .line 729
    .line 730
    .line 731
    move-object/from16 v2, v48

    .line 732
    .line 733
    invoke-static {v6, v2, v11}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 734
    .line 735
    .line 736
    new-instance v13, Lw0/x3;

    .line 737
    .line 738
    invoke-virtual {v11, v0}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 739
    .line 740
    .line 741
    move-result-object v2

    .line 742
    check-cast v2, Lbc/a;

    .line 743
    .line 744
    iget-wide v14, v2, Lbc/a;->J:J

    .line 745
    .line 746
    invoke-virtual {v11, v0}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 747
    .line 748
    .line 749
    move-result-object v2

    .line 750
    check-cast v2, Lbc/a;

    .line 751
    .line 752
    iget-wide v2, v2, Lbc/a;->w:J

    .line 753
    .line 754
    invoke-virtual {v11, v0}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 755
    .line 756
    .line 757
    move-result-object v4

    .line 758
    check-cast v4, Lbc/a;

    .line 759
    .line 760
    iget-wide v4, v4, Lbc/a;->w:J

    .line 761
    .line 762
    invoke-virtual {v11, v0}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 763
    .line 764
    .line 765
    move-result-object v0

    .line 766
    check-cast v0, Lbc/a;

    .line 767
    .line 768
    iget-wide v6, v0, Lbc/a;->w:J

    .line 769
    .line 770
    move-wide/from16 v16, v2

    .line 771
    .line 772
    move-wide/from16 v18, v4

    .line 773
    .line 774
    move-wide/from16 v20, v6

    .line 775
    .line 776
    invoke-direct/range {v13 .. v21}, Lw0/x3;-><init>(JJJJ)V

    .line 777
    .line 778
    .line 779
    move-object v10, v13

    .line 780
    const v0, -0xcd4079a

    .line 781
    .line 782
    .line 783
    invoke-virtual {v11, v0}, Lz0/q;->P(I)V

    .line 784
    .line 785
    .line 786
    if-eqz v34, :cond_10

    .line 787
    .line 788
    const/4 v0, 0x0

    .line 789
    int-to-float v2, v0

    .line 790
    :goto_f
    move v14, v2

    .line 791
    goto :goto_10

    .line 792
    :cond_10
    const/4 v0, 0x0

    .line 793
    invoke-static {v11, v1}, LE1/M;->f(Lz0/n;I)F

    .line 794
    .line 795
    .line 796
    move-result v2

    .line 797
    goto :goto_f

    .line 798
    :goto_10
    invoke-virtual {v11, v0}, Lz0/q;->Y(Z)V

    .line 799
    .line 800
    .line 801
    const v2, -0xcd3dcbb

    .line 802
    .line 803
    .line 804
    invoke-virtual {v11, v2}, Lz0/q;->P(I)V

    .line 805
    .line 806
    .line 807
    if-eqz v35, :cond_11

    .line 808
    .line 809
    int-to-float v1, v0

    .line 810
    :goto_11
    move/from16 v16, v1

    .line 811
    .line 812
    goto :goto_12

    .line 813
    :cond_11
    invoke-static {v11, v1}, LE1/M;->f(Lz0/n;I)F

    .line 814
    .line 815
    .line 816
    move-result v1

    .line 817
    goto :goto_11

    .line 818
    :goto_12
    invoke-virtual {v11, v0}, Lz0/q;->Y(Z)V

    .line 819
    .line 820
    .line 821
    const/4 v13, 0x0

    .line 822
    const/4 v15, 0x0

    .line 823
    const/16 v17, 0x5

    .line 824
    .line 825
    invoke-static/range {v12 .. v17}, LS/O0;->j(LO0/i;FFFFI)LO0/i;

    .line 826
    .line 827
    .line 828
    move-result-object v8

    .line 829
    move-object/from16 v46, v12

    .line 830
    .line 831
    const/16 v13, 0x28

    .line 832
    .line 833
    const/4 v9, 0x0

    .line 834
    const/16 v12, 0x30

    .line 835
    .line 836
    move/from16 v7, v36

    .line 837
    .line 838
    invoke-static/range {v7 .. v13}, Lw0/z3;->a(ZLO0/i;ZLw0/x3;Lz0/n;II)V

    .line 839
    .line 840
    .line 841
    const/4 v7, 0x1

    .line 842
    invoke-virtual {v11, v7}, Lz0/q;->Y(Z)V

    .line 843
    .line 844
    .line 845
    invoke-virtual {v11, v7}, Lz0/q;->Y(Z)V

    .line 846
    .line 847
    .line 848
    move-object/from16 v0, p0

    .line 849
    .line 850
    move-object/from16 v1, p1

    .line 851
    .line 852
    move-object/from16 v2, p2

    .line 853
    .line 854
    move/from16 v32, v7

    .line 855
    .line 856
    move/from16 v8, v33

    .line 857
    .line 858
    move/from16 v6, v37

    .line 859
    .line 860
    move-object/from16 v4, v39

    .line 861
    .line 862
    move-object/from16 v13, v41

    .line 863
    .line 864
    move/from16 v10, v44

    .line 865
    .line 866
    move-object/from16 v7, v46

    .line 867
    .line 868
    const/4 v5, 0x2

    .line 869
    goto/16 :goto_5

    .line 870
    .line 871
    :cond_12
    invoke-static {}, Lbi/o;->z()V

    .line 872
    .line 873
    .line 874
    const/4 v0, 0x0

    .line 875
    throw v0

    .line 876
    :cond_13
    move/from16 v7, v32

    .line 877
    .line 878
    const/4 v10, 0x0

    .line 879
    invoke-virtual {v11, v10}, Lz0/q;->Y(Z)V

    .line 880
    .line 881
    .line 882
    invoke-virtual {v11, v7}, Lz0/q;->Y(Z)V

    .line 883
    .line 884
    .line 885
    :goto_13
    invoke-virtual {v11}, Lz0/q;->a0()Lz0/S0;

    .line 886
    .line 887
    .line 888
    move-result-object v0

    .line 889
    if-eqz v0, :cond_14

    .line 890
    .line 891
    new-instance v1, LSb/w2;

    .line 892
    .line 893
    move-object/from16 v2, p0

    .line 894
    .line 895
    move-object/from16 v3, p1

    .line 896
    .line 897
    move-object/from16 v4, p2

    .line 898
    .line 899
    move/from16 v5, p4

    .line 900
    .line 901
    invoke-direct {v1, v2, v3, v4, v5}, LSb/w2;-><init>(Ljava/util/List;Ljava/io/Serializable;Loi/l;I)V

    .line 902
    .line 903
    .line 904
    iput-object v1, v0, Lz0/S0;->d:Loi/p;

    .line 905
    .line 906
    :cond_14
    return-void
.end method
