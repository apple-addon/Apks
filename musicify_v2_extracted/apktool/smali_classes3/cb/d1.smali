.class public final Lcb/d1;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(Lab/b;ZLoi/a;Lz0/n;I)V
    .locals 46
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lab/b;",
            "Z",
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
    move/from16 v1, p1

    .line 4
    .line 5
    move-object/from16 v2, p2

    .line 6
    .line 7
    const v4, 0x4dc919b6

    .line 8
    .line 9
    .line 10
    move-object/from16 v5, p3

    .line 11
    .line 12
    invoke-interface {v5, v4}, Lz0/n;->i(I)Lz0/q;

    .line 13
    .line 14
    .line 15
    move-result-object v10

    .line 16
    invoke-virtual {v10, v0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 17
    .line 18
    .line 19
    move-result v4

    .line 20
    if-eqz v4, :cond_0

    .line 21
    .line 22
    const/4 v4, 0x4

    .line 23
    goto :goto_0

    .line 24
    :cond_0
    const/4 v4, 0x2

    .line 25
    :goto_0
    or-int v4, p4, v4

    .line 26
    .line 27
    invoke-virtual {v10, v1}, Lz0/q;->c(Z)Z

    .line 28
    .line 29
    .line 30
    move-result v5

    .line 31
    if-eqz v5, :cond_1

    .line 32
    .line 33
    const/16 v5, 0x20

    .line 34
    .line 35
    goto :goto_1

    .line 36
    :cond_1
    const/16 v5, 0x10

    .line 37
    .line 38
    :goto_1
    or-int/2addr v4, v5

    .line 39
    invoke-virtual {v10, v2}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 40
    .line 41
    .line 42
    move-result v5

    .line 43
    if-eqz v5, :cond_2

    .line 44
    .line 45
    const/16 v5, 0x100

    .line 46
    .line 47
    goto :goto_2

    .line 48
    :cond_2
    const/16 v5, 0x80

    .line 49
    .line 50
    :goto_2
    or-int/2addr v4, v5

    .line 51
    and-int/lit16 v5, v4, 0x93

    .line 52
    .line 53
    const/16 v7, 0x92

    .line 54
    .line 55
    if-ne v5, v7, :cond_4

    .line 56
    .line 57
    invoke-virtual {v10}, Lz0/q;->j()Z

    .line 58
    .line 59
    .line 60
    move-result v5

    .line 61
    if-nez v5, :cond_3

    .line 62
    .line 63
    goto :goto_3

    .line 64
    :cond_3
    invoke-virtual {v10}, Lz0/q;->I()V

    .line 65
    .line 66
    .line 67
    goto/16 :goto_e

    .line 68
    .line 69
    :cond_4
    :goto_3
    sget-object v14, LO0/i$a;->a:LO0/i$a;

    .line 70
    .line 71
    sget-object v15, LS/e;->c:LS/e$l;

    .line 72
    .line 73
    sget-object v5, LO0/c$a;->m:LO0/e$a;

    .line 74
    .line 75
    const/4 v7, 0x0

    .line 76
    invoke-static {v15, v5, v10, v7}, LS/x;->a(LS/e$m;LO0/e$a;Lz0/n;I)LS/z;

    .line 77
    .line 78
    .line 79
    move-result-object v8

    .line 80
    iget-wide v11, v10, Lz0/q;->T:J

    .line 81
    .line 82
    invoke-static {v11, v12}, Ljava/lang/Long;->hashCode(J)I

    .line 83
    .line 84
    .line 85
    move-result v9

    .line 86
    invoke-virtual {v10}, Lz0/q;->T()Lz0/J0;

    .line 87
    .line 88
    .line 89
    move-result-object v11

    .line 90
    invoke-static {v14, v10}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 91
    .line 92
    .line 93
    move-result-object v12

    .line 94
    sget-object v16, Lo1/g;->I:Lo1/g$a;

    .line 95
    .line 96
    invoke-virtual/range {v16 .. v16}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 97
    .line 98
    .line 99
    sget-object v13, Lo1/g$a;->b:Lo1/E$a;

    .line 100
    .line 101
    invoke-virtual {v10}, Lz0/q;->G()V

    .line 102
    .line 103
    .line 104
    iget-boolean v7, v10, Lz0/q;->S:Z

    .line 105
    .line 106
    if-eqz v7, :cond_5

    .line 107
    .line 108
    invoke-virtual {v10, v13}, Lz0/q;->H(Loi/a;)V

    .line 109
    .line 110
    .line 111
    goto :goto_4

    .line 112
    :cond_5
    invoke-virtual {v10}, Lz0/q;->r()V

    .line 113
    .line 114
    .line 115
    :goto_4
    sget-object v7, Lo1/g$a;->f:Lo1/g$a$c;

    .line 116
    .line 117
    invoke-static {v8, v7, v10}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 118
    .line 119
    .line 120
    sget-object v8, Lo1/g$a;->e:Lo1/g$a$e;

    .line 121
    .line 122
    invoke-static {v11, v8, v10}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 123
    .line 124
    .line 125
    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 126
    .line 127
    .line 128
    move-result-object v9

    .line 129
    sget-object v11, Lo1/g$a;->g:Lo1/g$a$b;

    .line 130
    .line 131
    invoke-static {v10, v9, v11}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 132
    .line 133
    .line 134
    sget-object v9, Lo1/g$a;->h:Lo1/g$a$a;

    .line 135
    .line 136
    invoke-static {v10, v9}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 137
    .line 138
    .line 139
    sget-object v6, Lo1/g$a;->d:Lo1/g$a$d;

    .line 140
    .line 141
    invoke-static {v12, v6, v10}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 142
    .line 143
    .line 144
    const/high16 v12, 0x3f800000    # 1.0f

    .line 145
    .line 146
    invoke-static {v14, v12}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 147
    .line 148
    .line 149
    move-result-object v18

    .line 150
    const v12, 0x40a1dbf6

    .line 151
    .line 152
    .line 153
    invoke-virtual {v10, v12}, Lz0/q;->P(I)V

    .line 154
    .line 155
    .line 156
    and-int/lit16 v4, v4, 0x380

    .line 157
    .line 158
    const/16 v12, 0x100

    .line 159
    .line 160
    if-ne v4, v12, :cond_6

    .line 161
    .line 162
    const/4 v4, 0x1

    .line 163
    goto :goto_5

    .line 164
    :cond_6
    const/4 v4, 0x0

    .line 165
    :goto_5
    invoke-virtual {v10}, Lz0/q;->A()Ljava/lang/Object;

    .line 166
    .line 167
    .line 168
    move-result-object v12

    .line 169
    if-nez v4, :cond_7

    .line 170
    .line 171
    sget-object v4, Lz0/n$a;->a:Lz0/n$a$a;

    .line 172
    .line 173
    if-ne v12, v4, :cond_8

    .line 174
    .line 175
    :cond_7
    new-instance v12, LSb/W3;

    .line 176
    .line 177
    const/4 v4, 0x1

    .line 178
    invoke-direct {v12, v4, v2}, LSb/W3;-><init>(ILoi/a;)V

    .line 179
    .line 180
    .line 181
    invoke-virtual {v10, v12}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 182
    .line 183
    .line 184
    :cond_8
    move-object/from16 v22, v12

    .line 185
    .line 186
    check-cast v22, Loi/a;

    .line 187
    .line 188
    const/4 v4, 0x0

    .line 189
    invoke-virtual {v10, v4}, Lz0/q;->Y(Z)V

    .line 190
    .line 191
    .line 192
    const/16 v20, 0x0

    .line 193
    .line 194
    const/16 v21, 0x0

    .line 195
    .line 196
    const/16 v19, 0x0

    .line 197
    .line 198
    const/16 v23, 0xf

    .line 199
    .line 200
    invoke-static/range {v18 .. v23}, LK/U;->c(LO0/i;ZLjava/lang/String;Lw1/l;Loi/a;I)LO0/i;

    .line 201
    .line 202
    .line 203
    move-result-object v4

    .line 204
    const v12, 0x7f0703c3

    .line 205
    .line 206
    .line 207
    move-object/from16 v17, v5

    .line 208
    .line 209
    invoke-static {v10, v12}, LE1/M;->f(Lz0/n;I)F

    .line 210
    .line 211
    .line 212
    move-result v5

    .line 213
    sget v12, Lcb/C;->e:F

    .line 214
    .line 215
    invoke-static {v4, v5, v12}, LS/O0;->g(LO0/i;FF)LO0/i;

    .line 216
    .line 217
    .line 218
    move-result-object v4

    .line 219
    sget-object v5, LO0/c$a;->k:LO0/e$b;

    .line 220
    .line 221
    sget-object v12, LS/e;->a:LS/e$k;

    .line 222
    .line 223
    const/16 v1, 0x30

    .line 224
    .line 225
    invoke-static {v12, v5, v10, v1}, LS/Y0;->a(LS/e$e;LO0/e$b;Lz0/n;I)LS/a1;

    .line 226
    .line 227
    .line 228
    move-result-object v1

    .line 229
    iget-wide v2, v10, Lz0/q;->T:J

    .line 230
    .line 231
    invoke-static {v2, v3}, Ljava/lang/Long;->hashCode(J)I

    .line 232
    .line 233
    .line 234
    move-result v2

    .line 235
    invoke-virtual {v10}, Lz0/q;->T()Lz0/J0;

    .line 236
    .line 237
    .line 238
    move-result-object v3

    .line 239
    invoke-static {v4, v10}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 240
    .line 241
    .line 242
    move-result-object v4

    .line 243
    invoke-virtual {v10}, Lz0/q;->G()V

    .line 244
    .line 245
    .line 246
    iget-boolean v5, v10, Lz0/q;->S:Z

    .line 247
    .line 248
    if-eqz v5, :cond_9

    .line 249
    .line 250
    invoke-virtual {v10, v13}, Lz0/q;->H(Loi/a;)V

    .line 251
    .line 252
    .line 253
    goto :goto_6

    .line 254
    :cond_9
    invoke-virtual {v10}, Lz0/q;->r()V

    .line 255
    .line 256
    .line 257
    :goto_6
    invoke-static {v1, v7, v10}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 258
    .line 259
    .line 260
    invoke-static {v3, v8, v10}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 261
    .line 262
    .line 263
    invoke-static {v2, v10, v11, v10, v9}, LJ3/x;->f(ILz0/q;Lo1/g$a$b;Lz0/q;Lo1/g$a$a;)V

    .line 264
    .line 265
    .line 266
    invoke-static {v4, v6, v10}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 267
    .line 268
    .line 269
    sget v1, Lcb/C;->d:F

    .line 270
    .line 271
    invoke-static {v14, v1}, LS/f1;->n(LO0/i;F)LO0/i;

    .line 272
    .line 273
    .line 274
    move-result-object v2

    .line 275
    sget-object v3, LRb/n;->f:Lz0/E1;

    .line 276
    .line 277
    invoke-virtual {v10, v3}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 278
    .line 279
    .line 280
    move-result-object v3

    .line 281
    check-cast v3, Lbc/f;

    .line 282
    .line 283
    iget-object v3, v3, Lbc/f;->f:La0/g;

    .line 284
    .line 285
    invoke-static {v2, v3}, LKf/f;->f(LO0/i;LV0/f0;)LO0/i;

    .line 286
    .line 287
    .line 288
    move-result-object v2

    .line 289
    sget-object v3, LRb/n;->d:Lz0/E1;

    .line 290
    .line 291
    invoke-virtual {v10, v3}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 292
    .line 293
    .line 294
    move-result-object v4

    .line 295
    check-cast v4, Lbc/a;

    .line 296
    .line 297
    iget-wide v4, v4, Lbc/a;->x:J

    .line 298
    .line 299
    sget-object v12, LV0/a0;->a:LV0/a0$a;

    .line 300
    .line 301
    invoke-static {v2, v4, v5, v12}, LK/w;->b(LO0/i;JLV0/f0;)LO0/i;

    .line 302
    .line 303
    .line 304
    move-result-object v2

    .line 305
    sget-object v4, LO0/c$a;->a:LO0/e;

    .line 306
    .line 307
    const/4 v5, 0x0

    .line 308
    invoke-static {v4, v5}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 309
    .line 310
    .line 311
    move-result-object v4

    .line 312
    move-object v12, v6

    .line 313
    iget-wide v5, v10, Lz0/q;->T:J

    .line 314
    .line 315
    invoke-static {v5, v6}, Ljava/lang/Long;->hashCode(J)I

    .line 316
    .line 317
    .line 318
    move-result v5

    .line 319
    invoke-virtual {v10}, Lz0/q;->T()Lz0/J0;

    .line 320
    .line 321
    .line 322
    move-result-object v6

    .line 323
    invoke-static {v2, v10}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 324
    .line 325
    .line 326
    move-result-object v2

    .line 327
    invoke-virtual {v10}, Lz0/q;->G()V

    .line 328
    .line 329
    .line 330
    move/from16 v30, v1

    .line 331
    .line 332
    iget-boolean v1, v10, Lz0/q;->S:Z

    .line 333
    .line 334
    if-eqz v1, :cond_a

    .line 335
    .line 336
    invoke-virtual {v10, v13}, Lz0/q;->H(Loi/a;)V

    .line 337
    .line 338
    .line 339
    goto :goto_7

    .line 340
    :cond_a
    invoke-virtual {v10}, Lz0/q;->r()V

    .line 341
    .line 342
    .line 343
    :goto_7
    invoke-static {v4, v7, v10}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 344
    .line 345
    .line 346
    invoke-static {v6, v8, v10}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 347
    .line 348
    .line 349
    invoke-static {v5, v10, v11, v10, v9}, LJ3/x;->f(ILz0/q;Lo1/g$a$b;Lz0/q;Lo1/g$a$a;)V

    .line 350
    .line 351
    .line 352
    invoke-static {v2, v12, v10}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 353
    .line 354
    .line 355
    const v1, 0x585908e8

    .line 356
    .line 357
    .line 358
    invoke-virtual {v10, v1}, Lz0/q;->P(I)V

    .line 359
    .line 360
    .line 361
    iget-object v5, v0, Lab/b;->d:Ljava/lang/String;

    .line 362
    .line 363
    if-eqz v5, :cond_b

    .line 364
    .line 365
    move-object v1, v8

    .line 366
    sget-object v8, Lm1/k$a;->a:Lm1/k$a$a;

    .line 367
    .line 368
    move-object v4, v7

    .line 369
    const/high16 v2, 0x3f800000    # 1.0f

    .line 370
    .line 371
    invoke-static {v14, v2}, LS/f1;->d(LO0/i;F)LO0/i;

    .line 372
    .line 373
    .line 374
    move-result-object v7

    .line 375
    move-object v6, v9

    .line 376
    const/4 v9, 0x0

    .line 377
    move-object/from16 v19, v11

    .line 378
    .line 379
    const v11, 0x1801b0

    .line 380
    .line 381
    .line 382
    move-object/from16 v20, v6

    .line 383
    .line 384
    const/4 v6, 0x0

    .line 385
    move-object/from16 v21, v12

    .line 386
    .line 387
    const/16 v12, 0xfb8

    .line 388
    .line 389
    move-object v2, v4

    .line 390
    move-object/from16 v16, v14

    .line 391
    .line 392
    move-object/from16 v31, v19

    .line 393
    .line 394
    move-object/from16 v32, v20

    .line 395
    .line 396
    move-object/from16 v33, v21

    .line 397
    .line 398
    const/4 v4, 0x0

    .line 399
    move-object v14, v1

    .line 400
    move-object/from16 v1, v17

    .line 401
    .line 402
    invoke-static/range {v5 .. v12}, LY5/r;->b(Ljava/lang/Object;Ljava/lang/String;LO0/i;Lm1/k;LV0/r;Lz0/n;II)V

    .line 403
    .line 404
    .line 405
    goto :goto_8

    .line 406
    :cond_b
    move-object v2, v7

    .line 407
    move-object/from16 v32, v9

    .line 408
    .line 409
    move-object/from16 v31, v11

    .line 410
    .line 411
    move-object/from16 v33, v12

    .line 412
    .line 413
    move-object/from16 v16, v14

    .line 414
    .line 415
    move-object/from16 v1, v17

    .line 416
    .line 417
    const/4 v4, 0x0

    .line 418
    move-object v14, v8

    .line 419
    :goto_8
    invoke-virtual {v10, v4}, Lz0/q;->Y(Z)V

    .line 420
    .line 421
    .line 422
    const/4 v5, 0x1

    .line 423
    invoke-virtual {v10, v5}, Lz0/q;->Y(Z)V

    .line 424
    .line 425
    .line 426
    const/high16 v6, 0x3f800000    # 1.0f

    .line 427
    .line 428
    float-to-double v7, v6

    .line 429
    const-wide/16 v11, 0x0

    .line 430
    .line 431
    cmpl-double v7, v7, v11

    .line 432
    .line 433
    if-lez v7, :cond_c

    .line 434
    .line 435
    goto :goto_9

    .line 436
    :cond_c
    const-string v7, "invalid weight; must be greater than zero"

    .line 437
    .line 438
    invoke-static {v7}, LT/a;->a(Ljava/lang/String;)V

    .line 439
    .line 440
    .line 441
    :goto_9
    new-instance v7, LS/x0;

    .line 442
    .line 443
    invoke-direct {v7, v6, v5}, LS/x0;-><init>(FZ)V

    .line 444
    .line 445
    .line 446
    const v6, 0x7f0700e6

    .line 447
    .line 448
    .line 449
    invoke-static {v10, v6}, LE1/M;->f(Lz0/n;I)F

    .line 450
    .line 451
    .line 452
    move-result v8

    .line 453
    const/4 v9, 0x0

    .line 454
    const/4 v11, 0x2

    .line 455
    invoke-static {v7, v8, v9, v11}, LS/O0;->h(LO0/i;FFI)LO0/i;

    .line 456
    .line 457
    .line 458
    move-result-object v7

    .line 459
    invoke-static {v15, v1, v10, v4}, LS/x;->a(LS/e$m;LO0/e$a;Lz0/n;I)LS/z;

    .line 460
    .line 461
    .line 462
    move-result-object v1

    .line 463
    iget-wide v8, v10, Lz0/q;->T:J

    .line 464
    .line 465
    invoke-static {v8, v9}, Ljava/lang/Long;->hashCode(J)I

    .line 466
    .line 467
    .line 468
    move-result v8

    .line 469
    invoke-virtual {v10}, Lz0/q;->T()Lz0/J0;

    .line 470
    .line 471
    .line 472
    move-result-object v9

    .line 473
    invoke-static {v7, v10}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 474
    .line 475
    .line 476
    move-result-object v7

    .line 477
    invoke-virtual {v10}, Lz0/q;->G()V

    .line 478
    .line 479
    .line 480
    iget-boolean v11, v10, Lz0/q;->S:Z

    .line 481
    .line 482
    if-eqz v11, :cond_d

    .line 483
    .line 484
    invoke-virtual {v10, v13}, Lz0/q;->H(Loi/a;)V

    .line 485
    .line 486
    .line 487
    goto :goto_a

    .line 488
    :cond_d
    invoke-virtual {v10}, Lz0/q;->r()V

    .line 489
    .line 490
    .line 491
    :goto_a
    invoke-static {v1, v2, v10}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 492
    .line 493
    .line 494
    invoke-static {v9, v14, v10}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 495
    .line 496
    .line 497
    move-object/from16 v1, v31

    .line 498
    .line 499
    move-object/from16 v9, v32

    .line 500
    .line 501
    invoke-static {v8, v10, v1, v10, v9}, LJ3/x;->f(ILz0/q;Lo1/g$a$b;Lz0/q;Lo1/g$a$a;)V

    .line 502
    .line 503
    .line 504
    move-object/from16 v8, v33

    .line 505
    .line 506
    invoke-static {v7, v8, v10}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 507
    .line 508
    .line 509
    sget-object v7, LRb/n;->e:Lz0/E1;

    .line 510
    .line 511
    invoke-virtual {v10, v7}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 512
    .line 513
    .line 514
    move-result-object v11

    .line 515
    check-cast v11, Lbc/g;

    .line 516
    .line 517
    iget-object v11, v11, Lbc/g;->q:Lg8/a;

    .line 518
    .line 519
    invoke-virtual {v11, v10}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 520
    .line 521
    .line 522
    move-result-object v25

    .line 523
    invoke-virtual {v10, v3}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 524
    .line 525
    .line 526
    move-result-object v11

    .line 527
    check-cast v11, Lbc/a;

    .line 528
    .line 529
    iget-wide v11, v11, Lbc/a;->z:J

    .line 530
    .line 531
    move/from16 v35, v5

    .line 532
    .line 533
    iget-object v5, v0, Lab/b;->b:Ljava/lang/String;

    .line 534
    .line 535
    const/16 v24, 0x0

    .line 536
    .line 537
    const/16 v27, 0x0

    .line 538
    .line 539
    move v15, v6

    .line 540
    const/4 v6, 0x0

    .line 541
    move-object/from16 v32, v9

    .line 542
    .line 543
    move-object/from16 v26, v10

    .line 544
    .line 545
    const-wide/16 v9, 0x0

    .line 546
    .line 547
    move-object/from16 v17, v7

    .line 548
    .line 549
    move-wide/from16 v44, v11

    .line 550
    .line 551
    move-object v12, v8

    .line 552
    move-wide/from16 v7, v44

    .line 553
    .line 554
    const/4 v11, 0x0

    .line 555
    move-object/from16 v33, v12

    .line 556
    .line 557
    const/4 v12, 0x0

    .line 558
    move-object/from16 v18, v13

    .line 559
    .line 560
    const/4 v13, 0x0

    .line 561
    move-object/from16 v19, v14

    .line 562
    .line 563
    move/from16 v20, v15

    .line 564
    .line 565
    const-wide/16 v14, 0x0

    .line 566
    .line 567
    move-object/from16 v21, v16

    .line 568
    .line 569
    const/16 v16, 0x0

    .line 570
    .line 571
    move-object/from16 v22, v17

    .line 572
    .line 573
    const/16 v17, 0x0

    .line 574
    .line 575
    move-object/from16 v23, v18

    .line 576
    .line 577
    move-object/from16 v28, v19

    .line 578
    .line 579
    const-wide/16 v18, 0x0

    .line 580
    .line 581
    move/from16 v29, v20

    .line 582
    .line 583
    const/16 v20, 0x2

    .line 584
    .line 585
    move-object/from16 v31, v21

    .line 586
    .line 587
    const/16 v21, 0x0

    .line 588
    .line 589
    move-object/from16 v34, v22

    .line 590
    .line 591
    const/16 v22, 0x1

    .line 592
    .line 593
    move-object/from16 v36, v23

    .line 594
    .line 595
    const/16 v23, 0x0

    .line 596
    .line 597
    move-object/from16 v37, v28

    .line 598
    .line 599
    const/16 v28, 0x6180

    .line 600
    .line 601
    move/from16 v38, v29

    .line 602
    .line 603
    const v29, 0x1affa

    .line 604
    .line 605
    .line 606
    move-object/from16 v39, v31

    .line 607
    .line 608
    move-object/from16 v42, v32

    .line 609
    .line 610
    move-object/from16 v43, v33

    .line 611
    .line 612
    move-object/from16 v4, v34

    .line 613
    .line 614
    move-object/from16 v40, v36

    .line 615
    .line 616
    move-object/from16 v41, v37

    .line 617
    .line 618
    invoke-static/range {v5 .. v29}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 619
    .line 620
    .line 621
    move-object/from16 v10, v26

    .line 622
    .line 623
    const v5, 0x585974c6

    .line 624
    .line 625
    .line 626
    invoke-virtual {v10, v5}, Lz0/q;->P(I)V

    .line 627
    .line 628
    .line 629
    iget-object v5, v0, Lab/b;->c:Ljava/lang/String;

    .line 630
    .line 631
    if-eqz v5, :cond_f

    .line 632
    .line 633
    invoke-virtual {v5}, Ljava/lang/String;->length()I

    .line 634
    .line 635
    .line 636
    move-result v5

    .line 637
    if-nez v5, :cond_e

    .line 638
    .line 639
    goto :goto_b

    .line 640
    :cond_e
    invoke-virtual {v10, v4}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 641
    .line 642
    .line 643
    move-result-object v4

    .line 644
    check-cast v4, Lbc/g;

    .line 645
    .line 646
    iget-object v4, v4, Lbc/g;->w:Lg8/a;

    .line 647
    .line 648
    invoke-virtual {v4, v10}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 649
    .line 650
    .line 651
    move-result-object v25

    .line 652
    invoke-virtual {v10, v3}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 653
    .line 654
    .line 655
    move-result-object v4

    .line 656
    check-cast v4, Lbc/a;

    .line 657
    .line 658
    iget-wide v7, v4, Lbc/a;->A:J

    .line 659
    .line 660
    const/16 v24, 0x0

    .line 661
    .line 662
    const/16 v27, 0x0

    .line 663
    .line 664
    iget-object v5, v0, Lab/b;->c:Ljava/lang/String;

    .line 665
    .line 666
    const/4 v6, 0x0

    .line 667
    move-object/from16 v26, v10

    .line 668
    .line 669
    const-wide/16 v9, 0x0

    .line 670
    .line 671
    const/4 v11, 0x0

    .line 672
    const/4 v12, 0x0

    .line 673
    const/4 v13, 0x0

    .line 674
    const-wide/16 v14, 0x0

    .line 675
    .line 676
    const/16 v16, 0x0

    .line 677
    .line 678
    const/16 v17, 0x0

    .line 679
    .line 680
    const-wide/16 v18, 0x0

    .line 681
    .line 682
    const/16 v20, 0x2

    .line 683
    .line 684
    const/16 v21, 0x0

    .line 685
    .line 686
    const/16 v22, 0x1

    .line 687
    .line 688
    const/16 v23, 0x0

    .line 689
    .line 690
    const/16 v28, 0x6180

    .line 691
    .line 692
    const v29, 0x1affa

    .line 693
    .line 694
    .line 695
    invoke-static/range {v5 .. v29}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 696
    .line 697
    .line 698
    move-object/from16 v10, v26

    .line 699
    .line 700
    :cond_f
    :goto_b
    const/4 v4, 0x0

    .line 701
    invoke-virtual {v10, v4}, Lz0/q;->Y(Z)V

    .line 702
    .line 703
    .line 704
    const/4 v4, 0x1

    .line 705
    invoke-virtual {v10, v4}, Lz0/q;->Y(Z)V

    .line 706
    .line 707
    .line 708
    invoke-virtual {v10, v3}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 709
    .line 710
    .line 711
    move-result-object v5

    .line 712
    check-cast v5, Lbc/a;

    .line 713
    .line 714
    iget-wide v5, v5, Lbc/a;->z:J

    .line 715
    .line 716
    sget v7, Lcb/C;->f:F

    .line 717
    .line 718
    move-object/from16 v14, v39

    .line 719
    .line 720
    invoke-static {v14, v7}, LS/f1;->n(LO0/i;F)LO0/i;

    .line 721
    .line 722
    .line 723
    move-result-object v7

    .line 724
    if-eqz p1, :cond_10

    .line 725
    .line 726
    sget-object v8, La0/h;->a:La0/g;

    .line 727
    .line 728
    invoke-static {v14, v5, v6, v8}, LK/w;->b(LO0/i;JLV0/f0;)LO0/i;

    .line 729
    .line 730
    .line 731
    move-result-object v5

    .line 732
    goto :goto_c

    .line 733
    :cond_10
    sget v8, Lcb/C;->h:F

    .line 734
    .line 735
    sget-object v9, La0/h;->a:La0/g;

    .line 736
    .line 737
    invoke-static {v8, v5, v6, v14, v9}, LK/E;->a(FJLO0/i;LV0/f0;)LO0/i;

    .line 738
    .line 739
    .line 740
    move-result-object v5

    .line 741
    :goto_c
    invoke-interface {v7, v5}, LO0/i;->d1(LO0/i;)LO0/i;

    .line 742
    .line 743
    .line 744
    move-result-object v5

    .line 745
    sget-object v6, LO0/c$a;->e:LO0/e;

    .line 746
    .line 747
    const/4 v7, 0x0

    .line 748
    invoke-static {v6, v7}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 749
    .line 750
    .line 751
    move-result-object v6

    .line 752
    iget-wide v7, v10, Lz0/q;->T:J

    .line 753
    .line 754
    invoke-static {v7, v8}, Ljava/lang/Long;->hashCode(J)I

    .line 755
    .line 756
    .line 757
    move-result v7

    .line 758
    invoke-virtual {v10}, Lz0/q;->T()Lz0/J0;

    .line 759
    .line 760
    .line 761
    move-result-object v8

    .line 762
    invoke-static {v5, v10}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 763
    .line 764
    .line 765
    move-result-object v5

    .line 766
    invoke-virtual {v10}, Lz0/q;->G()V

    .line 767
    .line 768
    .line 769
    iget-boolean v9, v10, Lz0/q;->S:Z

    .line 770
    .line 771
    if-eqz v9, :cond_11

    .line 772
    .line 773
    move-object/from16 v9, v40

    .line 774
    .line 775
    invoke-virtual {v10, v9}, Lz0/q;->H(Loi/a;)V

    .line 776
    .line 777
    .line 778
    goto :goto_d

    .line 779
    :cond_11
    invoke-virtual {v10}, Lz0/q;->r()V

    .line 780
    .line 781
    .line 782
    :goto_d
    invoke-static {v6, v2, v10}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 783
    .line 784
    .line 785
    move-object/from16 v2, v41

    .line 786
    .line 787
    invoke-static {v8, v2, v10}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 788
    .line 789
    .line 790
    move-object/from16 v6, v42

    .line 791
    .line 792
    invoke-static {v7, v10, v1, v10, v6}, LJ3/x;->f(ILz0/q;Lo1/g$a$b;Lz0/q;Lo1/g$a$a;)V

    .line 793
    .line 794
    .line 795
    move-object/from16 v12, v43

    .line 796
    .line 797
    invoke-static {v5, v12, v10}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 798
    .line 799
    .line 800
    const v1, 0x5859ed46

    .line 801
    .line 802
    .line 803
    invoke-virtual {v10, v1}, Lz0/q;->P(I)V

    .line 804
    .line 805
    .line 806
    if-eqz p1, :cond_12

    .line 807
    .line 808
    invoke-static {}, Ls0/a;->a()Lb1/d;

    .line 809
    .line 810
    .line 811
    move-result-object v5

    .line 812
    invoke-virtual {v10, v3}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 813
    .line 814
    .line 815
    move-result-object v1

    .line 816
    check-cast v1, Lbc/a;

    .line 817
    .line 818
    iget-wide v8, v1, Lbc/a;->p:J

    .line 819
    .line 820
    sget v1, Lcb/C;->g:F

    .line 821
    .line 822
    invoke-static {v14, v1}, LS/f1;->n(LO0/i;F)LO0/i;

    .line 823
    .line 824
    .line 825
    move-result-object v7

    .line 826
    const/4 v12, 0x0

    .line 827
    const/4 v6, 0x0

    .line 828
    const/16 v11, 0x1b0

    .line 829
    .line 830
    invoke-static/range {v5 .. v12}, Lw0/R1;->c(Lb1/d;Ljava/lang/String;LO0/i;JLz0/n;II)V

    .line 831
    .line 832
    .line 833
    :cond_12
    const/4 v5, 0x0

    .line 834
    invoke-virtual {v10, v5}, Lz0/q;->Y(Z)V

    .line 835
    .line 836
    .line 837
    invoke-virtual {v10, v4}, Lz0/q;->Y(Z)V

    .line 838
    .line 839
    .line 840
    invoke-virtual {v10, v4}, Lz0/q;->Y(Z)V

    .line 841
    .line 842
    .line 843
    invoke-virtual {v10, v3}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 844
    .line 845
    .line 846
    move-result-object v1

    .line 847
    check-cast v1, Lbc/a;

    .line 848
    .line 849
    iget-wide v7, v1, Lbc/a;->G:J

    .line 850
    .line 851
    const v1, 0x7f0703c3

    .line 852
    .line 853
    .line 854
    invoke-static {v10, v1}, LE1/M;->f(Lz0/n;I)F

    .line 855
    .line 856
    .line 857
    move-result v1

    .line 858
    add-float v1, v1, v30

    .line 859
    .line 860
    const v15, 0x7f0700e6

    .line 861
    .line 862
    .line 863
    invoke-static {v10, v15}, LE1/M;->f(Lz0/n;I)F

    .line 864
    .line 865
    .line 866
    move-result v2

    .line 867
    add-float v15, v2, v1

    .line 868
    .line 869
    const/16 v17, 0x0

    .line 870
    .line 871
    const/16 v18, 0x0

    .line 872
    .line 873
    const/16 v16, 0x0

    .line 874
    .line 875
    const/16 v19, 0xe

    .line 876
    .line 877
    invoke-static/range {v14 .. v19}, LS/O0;->j(LO0/i;FFFFI)LO0/i;

    .line 878
    .line 879
    .line 880
    move-result-object v5

    .line 881
    const/4 v11, 0x2

    .line 882
    const/4 v6, 0x0

    .line 883
    move-object/from16 v26, v10

    .line 884
    .line 885
    const/4 v10, 0x0

    .line 886
    move-object/from16 v9, v26

    .line 887
    .line 888
    invoke-static/range {v5 .. v11}, Lw0/C1;->a(LO0/i;FJLz0/n;II)V

    .line 889
    .line 890
    .line 891
    move-object v10, v9

    .line 892
    invoke-virtual {v10, v4}, Lz0/q;->Y(Z)V

    .line 893
    .line 894
    .line 895
    :goto_e
    invoke-virtual {v10}, Lz0/q;->a0()Lz0/S0;

    .line 896
    .line 897
    .line 898
    move-result-object v1

    .line 899
    if-eqz v1, :cond_13

    .line 900
    .line 901
    new-instance v2, Lcb/c1;

    .line 902
    .line 903
    move/from16 v3, p1

    .line 904
    .line 905
    move-object/from16 v4, p2

    .line 906
    .line 907
    move/from16 v5, p4

    .line 908
    .line 909
    invoke-direct {v2, v0, v3, v4, v5}, Lcb/c1;-><init>(Lab/b;ZLoi/a;I)V

    .line 910
    .line 911
    .line 912
    iput-object v2, v1, Lz0/S0;->d:Loi/p;

    .line 913
    .line 914
    :cond_13
    return-void
.end method

.method public static final b(ILO0/i;Loi/a;Lz0/n;)V
    .locals 41

    .line 1
    move-object/from16 v1, p1

    .line 2
    .line 3
    move-object/from16 v2, p2

    .line 4
    .line 5
    const v3, 0x58745564

    .line 6
    .line 7
    .line 8
    move-object/from16 v4, p3

    .line 9
    .line 10
    invoke-interface {v4, v3}, Lz0/n;->i(I)Lz0/q;

    .line 11
    .line 12
    .line 13
    move-result-object v3

    .line 14
    and-int/lit8 v4, p0, 0x6

    .line 15
    .line 16
    const/4 v5, 0x4

    .line 17
    if-nez v4, :cond_1

    .line 18
    .line 19
    invoke-virtual {v3, v2}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 20
    .line 21
    .line 22
    move-result v4

    .line 23
    if-eqz v4, :cond_0

    .line 24
    .line 25
    move v4, v5

    .line 26
    goto :goto_0

    .line 27
    :cond_0
    const/4 v4, 0x2

    .line 28
    :goto_0
    or-int v4, p0, v4

    .line 29
    .line 30
    goto :goto_1

    .line 31
    :cond_1
    move/from16 v4, p0

    .line 32
    .line 33
    :goto_1
    and-int/lit8 v6, p0, 0x30

    .line 34
    .line 35
    if-nez v6, :cond_3

    .line 36
    .line 37
    invoke-virtual {v3, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 38
    .line 39
    .line 40
    move-result v6

    .line 41
    if-eqz v6, :cond_2

    .line 42
    .line 43
    const/16 v6, 0x20

    .line 44
    .line 45
    goto :goto_2

    .line 46
    :cond_2
    const/16 v6, 0x10

    .line 47
    .line 48
    :goto_2
    or-int/2addr v4, v6

    .line 49
    :cond_3
    move/from16 v29, v4

    .line 50
    .line 51
    and-int/lit8 v4, v29, 0x13

    .line 52
    .line 53
    const/16 v6, 0x12

    .line 54
    .line 55
    if-ne v4, v6, :cond_5

    .line 56
    .line 57
    invoke-virtual {v3}, Lz0/q;->j()Z

    .line 58
    .line 59
    .line 60
    move-result v4

    .line 61
    if-nez v4, :cond_4

    .line 62
    .line 63
    goto :goto_3

    .line 64
    :cond_4
    invoke-virtual {v3}, Lz0/q;->I()V

    .line 65
    .line 66
    .line 67
    move-object v4, v3

    .line 68
    goto/16 :goto_9

    .line 69
    .line 70
    :cond_5
    :goto_3
    const v4, 0x7f0701cf

    .line 71
    .line 72
    .line 73
    invoke-static {v3, v4}, LE1/M;->f(Lz0/n;I)F

    .line 74
    .line 75
    .line 76
    move-result v4

    .line 77
    invoke-static {v1, v4}, LS/O0;->f(LO0/i;F)LO0/i;

    .line 78
    .line 79
    .line 80
    move-result-object v4

    .line 81
    sget-object v6, LO0/c$a;->n:LO0/e$a;

    .line 82
    .line 83
    sget-object v7, LS/e;->c:LS/e$l;

    .line 84
    .line 85
    const/16 v8, 0x30

    .line 86
    .line 87
    invoke-static {v7, v6, v3, v8}, LS/x;->a(LS/e$m;LO0/e$a;Lz0/n;I)LS/z;

    .line 88
    .line 89
    .line 90
    move-result-object v6

    .line 91
    iget-wide v7, v3, Lz0/q;->T:J

    .line 92
    .line 93
    invoke-static {v7, v8}, Ljava/lang/Long;->hashCode(J)I

    .line 94
    .line 95
    .line 96
    move-result v7

    .line 97
    invoke-virtual {v3}, Lz0/q;->T()Lz0/J0;

    .line 98
    .line 99
    .line 100
    move-result-object v8

    .line 101
    invoke-static {v4, v3}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 102
    .line 103
    .line 104
    move-result-object v4

    .line 105
    sget-object v9, Lo1/g;->I:Lo1/g$a;

    .line 106
    .line 107
    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 108
    .line 109
    .line 110
    sget-object v9, Lo1/g$a;->b:Lo1/E$a;

    .line 111
    .line 112
    invoke-virtual {v3}, Lz0/q;->G()V

    .line 113
    .line 114
    .line 115
    iget-boolean v10, v3, Lz0/q;->S:Z

    .line 116
    .line 117
    if-eqz v10, :cond_6

    .line 118
    .line 119
    invoke-virtual {v3, v9}, Lz0/q;->H(Loi/a;)V

    .line 120
    .line 121
    .line 122
    goto :goto_4

    .line 123
    :cond_6
    invoke-virtual {v3}, Lz0/q;->r()V

    .line 124
    .line 125
    .line 126
    :goto_4
    sget-object v9, Lo1/g$a;->f:Lo1/g$a$c;

    .line 127
    .line 128
    invoke-static {v6, v9, v3}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 129
    .line 130
    .line 131
    sget-object v6, Lo1/g$a;->e:Lo1/g$a$e;

    .line 132
    .line 133
    invoke-static {v8, v6, v3}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 134
    .line 135
    .line 136
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 137
    .line 138
    .line 139
    move-result-object v6

    .line 140
    sget-object v7, Lo1/g$a;->g:Lo1/g$a$b;

    .line 141
    .line 142
    invoke-static {v3, v6, v7}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 143
    .line 144
    .line 145
    sget-object v6, Lo1/g$a;->h:Lo1/g$a$a;

    .line 146
    .line 147
    invoke-static {v3, v6}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 148
    .line 149
    .line 150
    sget-object v6, Lo1/g$a;->d:Lo1/g$a$d;

    .line 151
    .line 152
    invoke-static {v4, v6, v3}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 153
    .line 154
    .line 155
    sget-object v7, LO0/i$a;->a:LO0/i$a;

    .line 156
    .line 157
    const/high16 v4, 0x3f800000    # 1.0f

    .line 158
    .line 159
    float-to-double v8, v4

    .line 160
    const-wide/16 v30, 0x0

    .line 161
    .line 162
    cmpl-double v6, v8, v30

    .line 163
    .line 164
    const-string v32, "invalid weight; must be greater than zero"

    .line 165
    .line 166
    if-lez v6, :cond_7

    .line 167
    .line 168
    goto :goto_5

    .line 169
    :cond_7
    invoke-static/range {v32 .. v32}, LT/a;->a(Ljava/lang/String;)V

    .line 170
    .line 171
    .line 172
    :goto_5
    new-instance v6, LS/x0;

    .line 173
    .line 174
    const v33, 0x7f7fffff    # Float.MAX_VALUE

    .line 175
    .line 176
    .line 177
    cmpl-float v8, v4, v33

    .line 178
    .line 179
    if-lez v8, :cond_8

    .line 180
    .line 181
    move/from16 v8, v33

    .line 182
    .line 183
    goto :goto_6

    .line 184
    :cond_8
    move v8, v4

    .line 185
    :goto_6
    const/4 v9, 0x1

    .line 186
    invoke-direct {v6, v8, v9}, LS/x0;-><init>(FZ)V

    .line 187
    .line 188
    .line 189
    invoke-static {v6, v3}, LE1/M;->c(LO0/i;Lz0/n;)V

    .line 190
    .line 191
    .line 192
    const v6, 0x7f140bbd

    .line 193
    .line 194
    .line 195
    invoke-static {v3, v6}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 196
    .line 197
    .line 198
    move-result-object v6

    .line 199
    sget-object v8, LRb/n;->e:Lz0/E1;

    .line 200
    .line 201
    invoke-virtual {v3, v8}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 202
    .line 203
    .line 204
    move-result-object v10

    .line 205
    check-cast v10, Lbc/g;

    .line 206
    .line 207
    iget-object v10, v10, Lbc/g;->f:Lg8/a;

    .line 208
    .line 209
    invoke-virtual {v10, v3}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 210
    .line 211
    .line 212
    move-result-object v24

    .line 213
    sget-object v10, LRb/n;->d:Lz0/E1;

    .line 214
    .line 215
    invoke-virtual {v3, v10}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 216
    .line 217
    .line 218
    move-result-object v11

    .line 219
    check-cast v11, Lbc/a;

    .line 220
    .line 221
    iget-wide v11, v11, Lbc/a;->z:J

    .line 222
    .line 223
    const/16 v23, 0x0

    .line 224
    .line 225
    const/16 v26, 0x0

    .line 226
    .line 227
    move v13, v5

    .line 228
    const/4 v5, 0x0

    .line 229
    move-object v15, v8

    .line 230
    move v14, v9

    .line 231
    const-wide/16 v8, 0x0

    .line 232
    .line 233
    move-object/from16 v16, v10

    .line 234
    .line 235
    const/4 v10, 0x0

    .line 236
    move/from16 v17, v4

    .line 237
    .line 238
    move-object v4, v6

    .line 239
    move-wide/from16 v39, v11

    .line 240
    .line 241
    move-object v12, v7

    .line 242
    move-wide/from16 v6, v39

    .line 243
    .line 244
    const/4 v11, 0x0

    .line 245
    move-object/from16 v18, v12

    .line 246
    .line 247
    const/4 v12, 0x0

    .line 248
    move/from16 v19, v13

    .line 249
    .line 250
    move/from16 v20, v14

    .line 251
    .line 252
    const-wide/16 v13, 0x0

    .line 253
    .line 254
    move-object/from16 v21, v15

    .line 255
    .line 256
    const/4 v15, 0x0

    .line 257
    move-object/from16 v22, v16

    .line 258
    .line 259
    const/16 v16, 0x0

    .line 260
    .line 261
    move/from16 v27, v17

    .line 262
    .line 263
    move-object/from16 v25, v18

    .line 264
    .line 265
    const-wide/16 v17, 0x0

    .line 266
    .line 267
    move/from16 v28, v19

    .line 268
    .line 269
    const/16 v19, 0x0

    .line 270
    .line 271
    move/from16 v34, v20

    .line 272
    .line 273
    const/16 v20, 0x0

    .line 274
    .line 275
    move-object/from16 v35, v21

    .line 276
    .line 277
    const/16 v21, 0x0

    .line 278
    .line 279
    move-object/from16 v36, v22

    .line 280
    .line 281
    const/16 v22, 0x0

    .line 282
    .line 283
    move/from16 v37, v27

    .line 284
    .line 285
    const/16 v27, 0x0

    .line 286
    .line 287
    move/from16 v38, v28

    .line 288
    .line 289
    const v28, 0x1fffa

    .line 290
    .line 291
    .line 292
    move-object/from16 v0, v25

    .line 293
    .line 294
    move-object/from16 v25, v3

    .line 295
    .line 296
    move-object v3, v0

    .line 297
    move-object/from16 v0, v35

    .line 298
    .line 299
    move-object/from16 v1, v36

    .line 300
    .line 301
    invoke-static/range {v4 .. v28}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 302
    .line 303
    .line 304
    move-object/from16 v4, v25

    .line 305
    .line 306
    const v5, 0x7f0701f4

    .line 307
    .line 308
    .line 309
    invoke-static {v4, v5}, LE1/M;->f(Lz0/n;I)F

    .line 310
    .line 311
    .line 312
    move-result v6

    .line 313
    invoke-static {v3, v6}, LS/f1;->f(LO0/i;F)LO0/i;

    .line 314
    .line 315
    .line 316
    move-result-object v6

    .line 317
    invoke-static {v6, v4}, LE1/M;->c(LO0/i;Lz0/n;)V

    .line 318
    .line 319
    .line 320
    const v6, 0x7f140bbc

    .line 321
    .line 322
    .line 323
    invoke-static {v4, v6}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 324
    .line 325
    .line 326
    move-result-object v6

    .line 327
    invoke-virtual {v4, v0}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 328
    .line 329
    .line 330
    move-result-object v7

    .line 331
    check-cast v7, Lbc/g;

    .line 332
    .line 333
    iget-object v7, v7, Lbc/g;->t:Lg8/a;

    .line 334
    .line 335
    invoke-virtual {v7, v4}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 336
    .line 337
    .line 338
    move-result-object v24

    .line 339
    invoke-virtual {v4, v1}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 340
    .line 341
    .line 342
    move-result-object v1

    .line 343
    check-cast v1, Lbc/a;

    .line 344
    .line 345
    iget-wide v7, v1, Lbc/a;->A:J

    .line 346
    .line 347
    const/16 v23, 0x0

    .line 348
    .line 349
    const/16 v26, 0x0

    .line 350
    .line 351
    move v1, v5

    .line 352
    const/4 v5, 0x0

    .line 353
    move-object/from16 v25, v4

    .line 354
    .line 355
    move-object v4, v6

    .line 356
    move-wide v6, v7

    .line 357
    const-wide/16 v8, 0x0

    .line 358
    .line 359
    const/4 v10, 0x0

    .line 360
    const/4 v11, 0x0

    .line 361
    const/4 v12, 0x0

    .line 362
    const-wide/16 v13, 0x0

    .line 363
    .line 364
    const/4 v15, 0x0

    .line 365
    const/16 v16, 0x0

    .line 366
    .line 367
    const-wide/16 v17, 0x0

    .line 368
    .line 369
    const/16 v19, 0x0

    .line 370
    .line 371
    const/16 v20, 0x0

    .line 372
    .line 373
    const/16 v21, 0x0

    .line 374
    .line 375
    const/16 v22, 0x0

    .line 376
    .line 377
    const/16 v27, 0x0

    .line 378
    .line 379
    const v28, 0x1fffa

    .line 380
    .line 381
    .line 382
    invoke-static/range {v4 .. v28}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 383
    .line 384
    .line 385
    move-object/from16 v4, v25

    .line 386
    .line 387
    invoke-static {v4, v1}, LE1/M;->f(Lz0/n;I)F

    .line 388
    .line 389
    .line 390
    move-result v1

    .line 391
    invoke-static {v3, v1}, LS/f1;->f(LO0/i;F)LO0/i;

    .line 392
    .line 393
    .line 394
    move-result-object v1

    .line 395
    invoke-static {v1, v4}, LE1/M;->c(LO0/i;Lz0/n;)V

    .line 396
    .line 397
    .line 398
    const v1, 0x7f140385

    .line 399
    .line 400
    .line 401
    invoke-static {v4, v1}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 402
    .line 403
    .line 404
    move-result-object v1

    .line 405
    invoke-virtual {v4, v0}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 406
    .line 407
    .line 408
    move-result-object v0

    .line 409
    check-cast v0, Lbc/g;

    .line 410
    .line 411
    iget-object v0, v0, Lbc/g;->t:Lg8/a;

    .line 412
    .line 413
    invoke-virtual {v0, v4}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 414
    .line 415
    .line 416
    move-result-object v24

    .line 417
    const v0, 0x7f060081

    .line 418
    .line 419
    .line 420
    invoke-static {v4, v0}, Lu1/a;->a(Lz0/n;I)J

    .line 421
    .line 422
    .line 423
    move-result-wide v5

    .line 424
    const v0, -0x1d002f59

    .line 425
    .line 426
    .line 427
    invoke-virtual {v4, v0}, Lz0/q;->P(I)V

    .line 428
    .line 429
    .line 430
    and-int/lit8 v0, v29, 0xe

    .line 431
    .line 432
    const/4 v9, 0x0

    .line 433
    const/4 v13, 0x4

    .line 434
    if-ne v0, v13, :cond_9

    .line 435
    .line 436
    const/4 v0, 0x1

    .line 437
    goto :goto_7

    .line 438
    :cond_9
    move v0, v9

    .line 439
    :goto_7
    invoke-virtual {v4}, Lz0/q;->A()Ljava/lang/Object;

    .line 440
    .line 441
    .line 442
    move-result-object v7

    .line 443
    if-nez v0, :cond_a

    .line 444
    .line 445
    sget-object v0, Lz0/n$a;->a:Lz0/n$a$a;

    .line 446
    .line 447
    if-ne v7, v0, :cond_b

    .line 448
    .line 449
    :cond_a
    new-instance v7, Lcb/a1;

    .line 450
    .line 451
    const/4 v0, 0x0

    .line 452
    invoke-direct {v7, v0, v2}, Lcb/a1;-><init>(ILoi/a;)V

    .line 453
    .line 454
    .line 455
    invoke-virtual {v4, v7}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 456
    .line 457
    .line 458
    :cond_b
    move-object v11, v7

    .line 459
    check-cast v11, Loi/a;

    .line 460
    .line 461
    invoke-virtual {v4, v9}, Lz0/q;->Y(Z)V

    .line 462
    .line 463
    .line 464
    const/4 v9, 0x0

    .line 465
    const/4 v10, 0x0

    .line 466
    const/4 v8, 0x0

    .line 467
    const/16 v12, 0xf

    .line 468
    .line 469
    move-object v7, v3

    .line 470
    invoke-static/range {v7 .. v12}, LK/U;->c(LO0/i;ZLjava/lang/String;Lw1/l;Loi/a;I)LO0/i;

    .line 471
    .line 472
    .line 473
    move-result-object v0

    .line 474
    const/16 v23, 0x0

    .line 475
    .line 476
    const/16 v26, 0x0

    .line 477
    .line 478
    const-wide/16 v8, 0x0

    .line 479
    .line 480
    const/4 v11, 0x0

    .line 481
    const/4 v12, 0x0

    .line 482
    const-wide/16 v13, 0x0

    .line 483
    .line 484
    const/4 v15, 0x0

    .line 485
    const/16 v16, 0x0

    .line 486
    .line 487
    const-wide/16 v17, 0x0

    .line 488
    .line 489
    const/16 v19, 0x0

    .line 490
    .line 491
    const/16 v20, 0x0

    .line 492
    .line 493
    const/16 v21, 0x0

    .line 494
    .line 495
    const/16 v22, 0x0

    .line 496
    .line 497
    const/16 v27, 0x0

    .line 498
    .line 499
    const v28, 0x1fff8

    .line 500
    .line 501
    .line 502
    move-object/from16 v25, v4

    .line 503
    .line 504
    move-wide v6, v5

    .line 505
    move-object v5, v0

    .line 506
    move-object v4, v1

    .line 507
    invoke-static/range {v4 .. v28}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 508
    .line 509
    .line 510
    move-object/from16 v4, v25

    .line 511
    .line 512
    const/high16 v0, 0x3f800000    # 1.0f

    .line 513
    .line 514
    float-to-double v5, v0

    .line 515
    cmpl-double v1, v5, v30

    .line 516
    .line 517
    if-lez v1, :cond_c

    .line 518
    .line 519
    goto :goto_8

    .line 520
    :cond_c
    invoke-static/range {v32 .. v32}, LT/a;->a(Ljava/lang/String;)V

    .line 521
    .line 522
    .line 523
    :goto_8
    new-instance v1, LS/x0;

    .line 524
    .line 525
    cmpl-float v3, v0, v33

    .line 526
    .line 527
    if-lez v3, :cond_d

    .line 528
    .line 529
    move/from16 v0, v33

    .line 530
    .line 531
    :cond_d
    const/4 v14, 0x1

    .line 532
    invoke-direct {v1, v0, v14}, LS/x0;-><init>(FZ)V

    .line 533
    .line 534
    .line 535
    invoke-static {v1, v4}, LE1/M;->c(LO0/i;Lz0/n;)V

    .line 536
    .line 537
    .line 538
    invoke-virtual {v4, v14}, Lz0/q;->Y(Z)V

    .line 539
    .line 540
    .line 541
    :goto_9
    invoke-virtual {v4}, Lz0/q;->a0()Lz0/S0;

    .line 542
    .line 543
    .line 544
    move-result-object v0

    .line 545
    if-eqz v0, :cond_e

    .line 546
    .line 547
    new-instance v1, Lcb/b1;

    .line 548
    .line 549
    move/from16 v3, p0

    .line 550
    .line 551
    move-object/from16 v4, p1

    .line 552
    .line 553
    invoke-direct {v1, v2, v4, v3}, Lcb/b1;-><init>(Loi/a;LO0/i;I)V

    .line 554
    .line 555
    .line 556
    iput-object v1, v0, Lz0/S0;->d:Loi/p;

    .line 557
    .line 558
    :cond_e
    return-void
.end method

.method public static final c(Ljava/util/List;Ljava/util/Set;Ljava/lang/String;ZZLoi/a;Loi/a;Loi/l;Loi/a;Loi/a;Lz0/n;I)V
    .locals 52
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lab/b;",
            ">;",
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;",
            "Ljava/lang/String;",
            "ZZ",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "Loi/l<",
            "-",
            "Ljava/lang/String;",
            "Lkotlin/Unit;",
            ">;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "Lz0/n;",
            "I)V"
        }
    .end annotation

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v2, p1

    .line 4
    .line 5
    move-object/from16 v3, p2

    .line 6
    .line 7
    move/from16 v4, p3

    .line 8
    .line 9
    move/from16 v5, p4

    .line 10
    .line 11
    move-object/from16 v6, p5

    .line 12
    .line 13
    move-object/from16 v0, p6

    .line 14
    .line 15
    move-object/from16 v7, p7

    .line 16
    .line 17
    move-object/from16 v8, p8

    .line 18
    .line 19
    move-object/from16 v9, p9

    .line 20
    .line 21
    const-string v14, "playlists"

    .line 22
    .line 23
    invoke-static {v1, v14}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    const-string v14, "checkAllLabel"

    .line 27
    .line 28
    invoke-static {v3, v14}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    const-string v14, "onBackClick"

    .line 32
    .line 33
    invoke-static {v6, v14}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    const-string v14, "onCheckAllToggle"

    .line 37
    .line 38
    invoke-static {v0, v14}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    const-string v14, "onTogglePlaylist"

    .line 42
    .line 43
    invoke-static {v7, v14}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    const-string v14, "onNextClick"

    .line 47
    .line 48
    invoke-static {v8, v14}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    const-string v14, "onRetry"

    .line 52
    .line 53
    invoke-static {v9, v14}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    const v14, -0x43cc8f6d

    .line 57
    .line 58
    .line 59
    move-object/from16 v15, p10

    .line 60
    .line 61
    invoke-interface {v15, v14}, Lz0/n;->i(I)Lz0/q;

    .line 62
    .line 63
    .line 64
    move-result-object v14

    .line 65
    invoke-virtual {v14, v1}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 66
    .line 67
    .line 68
    move-result v15

    .line 69
    if-eqz v15, :cond_0

    .line 70
    .line 71
    const/4 v15, 0x4

    .line 72
    goto :goto_0

    .line 73
    :cond_0
    const/4 v15, 0x2

    .line 74
    :goto_0
    or-int v15, p11, v15

    .line 75
    .line 76
    invoke-virtual {v14, v2}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 77
    .line 78
    .line 79
    move-result v16

    .line 80
    if-eqz v16, :cond_1

    .line 81
    .line 82
    const/16 v16, 0x20

    .line 83
    .line 84
    goto :goto_1

    .line 85
    :cond_1
    const/16 v16, 0x10

    .line 86
    .line 87
    :goto_1
    or-int v15, v15, v16

    .line 88
    .line 89
    invoke-virtual {v14, v3}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 90
    .line 91
    .line 92
    move-result v16

    .line 93
    if-eqz v16, :cond_2

    .line 94
    .line 95
    const/16 v16, 0x100

    .line 96
    .line 97
    goto :goto_2

    .line 98
    :cond_2
    const/16 v16, 0x80

    .line 99
    .line 100
    :goto_2
    or-int v15, v15, v16

    .line 101
    .line 102
    invoke-virtual {v14, v4}, Lz0/q;->c(Z)Z

    .line 103
    .line 104
    .line 105
    move-result v16

    .line 106
    if-eqz v16, :cond_3

    .line 107
    .line 108
    const/16 v16, 0x800

    .line 109
    .line 110
    goto :goto_3

    .line 111
    :cond_3
    const/16 v16, 0x400

    .line 112
    .line 113
    :goto_3
    or-int v15, v15, v16

    .line 114
    .line 115
    invoke-virtual {v14, v5}, Lz0/q;->c(Z)Z

    .line 116
    .line 117
    .line 118
    move-result v16

    .line 119
    if-eqz v16, :cond_4

    .line 120
    .line 121
    const/16 v16, 0x4000

    .line 122
    .line 123
    goto :goto_4

    .line 124
    :cond_4
    const/16 v16, 0x2000

    .line 125
    .line 126
    :goto_4
    or-int v15, v15, v16

    .line 127
    .line 128
    invoke-virtual {v14, v6}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 129
    .line 130
    .line 131
    move-result v16

    .line 132
    if-eqz v16, :cond_5

    .line 133
    .line 134
    const/high16 v16, 0x20000

    .line 135
    .line 136
    goto :goto_5

    .line 137
    :cond_5
    const/high16 v16, 0x10000

    .line 138
    .line 139
    :goto_5
    or-int v15, v15, v16

    .line 140
    .line 141
    invoke-virtual {v14, v0}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 142
    .line 143
    .line 144
    move-result v16

    .line 145
    if-eqz v16, :cond_6

    .line 146
    .line 147
    const/high16 v16, 0x100000

    .line 148
    .line 149
    goto :goto_6

    .line 150
    :cond_6
    const/high16 v16, 0x80000

    .line 151
    .line 152
    :goto_6
    or-int v15, v15, v16

    .line 153
    .line 154
    invoke-virtual {v14, v7}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 155
    .line 156
    .line 157
    move-result v16

    .line 158
    if-eqz v16, :cond_7

    .line 159
    .line 160
    const/high16 v16, 0x800000

    .line 161
    .line 162
    goto :goto_7

    .line 163
    :cond_7
    const/high16 v16, 0x400000

    .line 164
    .line 165
    :goto_7
    or-int v15, v15, v16

    .line 166
    .line 167
    invoke-virtual {v14, v8}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 168
    .line 169
    .line 170
    move-result v16

    .line 171
    if-eqz v16, :cond_8

    .line 172
    .line 173
    const/high16 v16, 0x4000000

    .line 174
    .line 175
    goto :goto_8

    .line 176
    :cond_8
    const/high16 v16, 0x2000000

    .line 177
    .line 178
    :goto_8
    or-int v15, v15, v16

    .line 179
    .line 180
    invoke-virtual {v14, v9}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 181
    .line 182
    .line 183
    move-result v16

    .line 184
    if-eqz v16, :cond_9

    .line 185
    .line 186
    const/high16 v16, 0x20000000

    .line 187
    .line 188
    goto :goto_9

    .line 189
    :cond_9
    const/high16 v16, 0x10000000

    .line 190
    .line 191
    :goto_9
    or-int v40, v15, v16

    .line 192
    .line 193
    const v15, 0x12492493

    .line 194
    .line 195
    .line 196
    and-int v15, v40, v15

    .line 197
    .line 198
    const v10, 0x12492492

    .line 199
    .line 200
    .line 201
    if-ne v15, v10, :cond_b

    .line 202
    .line 203
    invoke-virtual {v14}, Lz0/q;->j()Z

    .line 204
    .line 205
    .line 206
    move-result v10

    .line 207
    if-nez v10, :cond_a

    .line 208
    .line 209
    goto :goto_a

    .line 210
    :cond_a
    invoke-virtual {v14}, Lz0/q;->I()V

    .line 211
    .line 212
    .line 213
    move-object v5, v7

    .line 214
    move-object v12, v14

    .line 215
    goto/16 :goto_21

    .line 216
    .line 217
    :cond_b
    :goto_a
    sget-object v10, LO0/i$a;->a:LO0/i$a;

    .line 218
    .line 219
    const/high16 v15, 0x3f800000    # 1.0f

    .line 220
    .line 221
    invoke-static {v10, v15}, LS/f1;->d(LO0/i;F)LO0/i;

    .line 222
    .line 223
    .line 224
    move-result-object v11

    .line 225
    sget-object v12, LO0/c$a;->a:LO0/e;

    .line 226
    .line 227
    const/4 v15, 0x0

    .line 228
    invoke-static {v12, v15}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 229
    .line 230
    .line 231
    move-result-object v12

    .line 232
    iget-wide v4, v14, Lz0/q;->T:J

    .line 233
    .line 234
    invoke-static {v4, v5}, Ljava/lang/Long;->hashCode(J)I

    .line 235
    .line 236
    .line 237
    move-result v4

    .line 238
    invoke-virtual {v14}, Lz0/q;->T()Lz0/J0;

    .line 239
    .line 240
    .line 241
    move-result-object v5

    .line 242
    invoke-static {v11, v14}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 243
    .line 244
    .line 245
    move-result-object v11

    .line 246
    sget-object v22, Lo1/g;->I:Lo1/g$a;

    .line 247
    .line 248
    invoke-virtual/range {v22 .. v22}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 249
    .line 250
    .line 251
    sget-object v15, Lo1/g$a;->b:Lo1/E$a;

    .line 252
    .line 253
    invoke-virtual {v14}, Lz0/q;->G()V

    .line 254
    .line 255
    .line 256
    iget-boolean v13, v14, Lz0/q;->S:Z

    .line 257
    .line 258
    if-eqz v13, :cond_c

    .line 259
    .line 260
    invoke-virtual {v14, v15}, Lz0/q;->H(Loi/a;)V

    .line 261
    .line 262
    .line 263
    goto :goto_b

    .line 264
    :cond_c
    invoke-virtual {v14}, Lz0/q;->r()V

    .line 265
    .line 266
    .line 267
    :goto_b
    sget-object v13, Lo1/g$a;->f:Lo1/g$a$c;

    .line 268
    .line 269
    invoke-static {v12, v13, v14}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 270
    .line 271
    .line 272
    sget-object v12, Lo1/g$a;->e:Lo1/g$a$e;

    .line 273
    .line 274
    invoke-static {v5, v12, v14}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 275
    .line 276
    .line 277
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 278
    .line 279
    .line 280
    move-result-object v4

    .line 281
    sget-object v5, Lo1/g$a;->g:Lo1/g$a$b;

    .line 282
    .line 283
    invoke-static {v14, v4, v5}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 284
    .line 285
    .line 286
    sget-object v4, Lo1/g$a;->h:Lo1/g$a$a;

    .line 287
    .line 288
    invoke-static {v14, v4}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 289
    .line 290
    .line 291
    sget-object v0, Lo1/g$a;->d:Lo1/g$a$d;

    .line 292
    .line 293
    invoke-static {v11, v0, v14}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 294
    .line 295
    .line 296
    const/high16 v11, 0x3f800000    # 1.0f

    .line 297
    .line 298
    invoke-static {v10, v11}, LS/f1;->d(LO0/i;F)LO0/i;

    .line 299
    .line 300
    .line 301
    move-result-object v24

    .line 302
    sget-object v11, LS/w1;->x:Ljava/util/WeakHashMap;

    .line 303
    .line 304
    invoke-static {v14}, LS/w1$a;->c(Lz0/n;)LS/w1;

    .line 305
    .line 306
    .line 307
    move-result-object v11

    .line 308
    iget-object v11, v11, LS/w1;->g:LS/b;

    .line 309
    .line 310
    invoke-static {v11, v14}, LS/x1;->b(LS/t1;Lz0/n;)LS/m0;

    .line 311
    .line 312
    .line 313
    move-result-object v11

    .line 314
    invoke-virtual {v11}, LS/m0;->a()F

    .line 315
    .line 316
    .line 317
    move-result v28

    .line 318
    const/16 v26, 0x0

    .line 319
    .line 320
    const/16 v27, 0x0

    .line 321
    .line 322
    const/16 v25, 0x0

    .line 323
    .line 324
    const/16 v29, 0x7

    .line 325
    .line 326
    invoke-static/range {v24 .. v29}, LS/O0;->j(LO0/i;FFFFI)LO0/i;

    .line 327
    .line 328
    .line 329
    move-result-object v11

    .line 330
    sget-object v6, LS/e;->c:LS/e$l;

    .line 331
    .line 332
    sget-object v7, LO0/c$a;->m:LO0/e$a;

    .line 333
    .line 334
    const/4 v8, 0x0

    .line 335
    invoke-static {v6, v7, v14, v8}, LS/x;->a(LS/e$m;LO0/e$a;Lz0/n;I)LS/z;

    .line 336
    .line 337
    .line 338
    move-result-object v6

    .line 339
    iget-wide v8, v14, Lz0/q;->T:J

    .line 340
    .line 341
    invoke-static {v8, v9}, Ljava/lang/Long;->hashCode(J)I

    .line 342
    .line 343
    .line 344
    move-result v7

    .line 345
    invoke-virtual {v14}, Lz0/q;->T()Lz0/J0;

    .line 346
    .line 347
    .line 348
    move-result-object v8

    .line 349
    invoke-static {v11, v14}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 350
    .line 351
    .line 352
    move-result-object v9

    .line 353
    invoke-virtual {v14}, Lz0/q;->G()V

    .line 354
    .line 355
    .line 356
    iget-boolean v11, v14, Lz0/q;->S:Z

    .line 357
    .line 358
    if-eqz v11, :cond_d

    .line 359
    .line 360
    invoke-virtual {v14, v15}, Lz0/q;->H(Loi/a;)V

    .line 361
    .line 362
    .line 363
    goto :goto_c

    .line 364
    :cond_d
    invoke-virtual {v14}, Lz0/q;->r()V

    .line 365
    .line 366
    .line 367
    :goto_c
    invoke-static {v6, v13, v14}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 368
    .line 369
    .line 370
    invoke-static {v8, v12, v14}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 371
    .line 372
    .line 373
    invoke-static {v7, v14, v5, v14, v4}, LJ3/x;->f(ILz0/q;Lo1/g$a$b;Lz0/q;Lo1/g$a$a;)V

    .line 374
    .line 375
    .line 376
    invoke-static {v9, v0, v14}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 377
    .line 378
    .line 379
    const/high16 v11, 0x3f800000    # 1.0f

    .line 380
    .line 381
    invoke-static {v10, v11}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 382
    .line 383
    .line 384
    move-result-object v6

    .line 385
    sget-object v7, LO0/c$a;->k:LO0/e$b;

    .line 386
    .line 387
    sget-object v8, LS/e;->a:LS/e$k;

    .line 388
    .line 389
    const/16 v9, 0x30

    .line 390
    .line 391
    invoke-static {v8, v7, v14, v9}, LS/Y0;->a(LS/e$e;LO0/e$b;Lz0/n;I)LS/a1;

    .line 392
    .line 393
    .line 394
    move-result-object v7

    .line 395
    iget-wide v8, v14, Lz0/q;->T:J

    .line 396
    .line 397
    invoke-static {v8, v9}, Ljava/lang/Long;->hashCode(J)I

    .line 398
    .line 399
    .line 400
    move-result v8

    .line 401
    invoke-virtual {v14}, Lz0/q;->T()Lz0/J0;

    .line 402
    .line 403
    .line 404
    move-result-object v9

    .line 405
    invoke-static {v6, v14}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 406
    .line 407
    .line 408
    move-result-object v6

    .line 409
    invoke-virtual {v14}, Lz0/q;->G()V

    .line 410
    .line 411
    .line 412
    iget-boolean v11, v14, Lz0/q;->S:Z

    .line 413
    .line 414
    if-eqz v11, :cond_e

    .line 415
    .line 416
    invoke-virtual {v14, v15}, Lz0/q;->H(Loi/a;)V

    .line 417
    .line 418
    .line 419
    goto :goto_d

    .line 420
    :cond_e
    invoke-virtual {v14}, Lz0/q;->r()V

    .line 421
    .line 422
    .line 423
    :goto_d
    invoke-static {v7, v13, v14}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 424
    .line 425
    .line 426
    invoke-static {v9, v12, v14}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 427
    .line 428
    .line 429
    invoke-static {v8, v14, v5, v14, v4}, LJ3/x;->f(ILz0/q;Lo1/g$a$b;Lz0/q;Lo1/g$a$a;)V

    .line 430
    .line 431
    .line 432
    invoke-static {v6, v0, v14}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 433
    .line 434
    .line 435
    sget-object v6, LBa/C;->a:LBa/C;

    .line 436
    .line 437
    sget v7, Lcb/C;->a:F

    .line 438
    .line 439
    new-instance v8, LS/T0;

    .line 440
    .line 441
    invoke-direct {v8, v7, v7, v7, v7}, LS/T0;-><init>(FFFF)V

    .line 442
    .line 443
    .line 444
    sget-object v7, LRb/n;->c:Lz0/E1;

    .line 445
    .line 446
    invoke-virtual {v14, v7}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 447
    .line 448
    .line 449
    move-result-object v9

    .line 450
    check-cast v9, Lbc/l;

    .line 451
    .line 452
    iget v9, v9, Lbc/l;->t:F

    .line 453
    .line 454
    invoke-static {v10, v9}, LS/f1;->n(LO0/i;F)LO0/i;

    .line 455
    .line 456
    .line 457
    move-result-object v9

    .line 458
    const v11, 0x7f140778

    .line 459
    .line 460
    .line 461
    invoke-static {v14, v11}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 462
    .line 463
    .line 464
    move-result-object v11

    .line 465
    move-object/from16 v24, v10

    .line 466
    .line 467
    invoke-static {}, Lr0/a;->a()Lb1/d;

    .line 468
    .line 469
    .line 470
    move-result-object v10

    .line 471
    const/high16 v25, 0x70000

    .line 472
    .line 473
    and-int v25, v40, v25

    .line 474
    .line 475
    const v26, 0x180030

    .line 476
    .line 477
    .line 478
    or-int v25, v25, v26

    .line 479
    .line 480
    move-object/from16 v26, v15

    .line 481
    .line 482
    const/16 v15, 0x10

    .line 483
    .line 484
    move-object/from16 v27, v7

    .line 485
    .line 486
    move-object v7, v9

    .line 487
    move-object v9, v11

    .line 488
    const/4 v11, 0x0

    .line 489
    move-object/from16 v41, v0

    .line 490
    .line 491
    move-object/from16 v45, v12

    .line 492
    .line 493
    move-object/from16 v44, v13

    .line 494
    .line 495
    move-object v13, v14

    .line 496
    move-object/from16 v42, v24

    .line 497
    .line 498
    move/from16 v14, v25

    .line 499
    .line 500
    move-object/from16 v43, v26

    .line 501
    .line 502
    move-object/from16 v46, v27

    .line 503
    .line 504
    const/high16 v0, 0x3f800000    # 1.0f

    .line 505
    .line 506
    move-object/from16 v12, p5

    .line 507
    .line 508
    invoke-virtual/range {v6 .. v15}, LBa/C;->f(LO0/i;LS/R0;Ljava/lang/String;Lb1/d;LV0/y;Loi/a;Lz0/n;II)V

    .line 509
    .line 510
    .line 511
    move-object v12, v13

    .line 512
    float-to-double v7, v0

    .line 513
    const-wide/16 v47, 0x0

    .line 514
    .line 515
    cmpl-double v7, v7, v47

    .line 516
    .line 517
    const-string v49, "invalid weight; must be greater than zero"

    .line 518
    .line 519
    if-lez v7, :cond_f

    .line 520
    .line 521
    goto :goto_e

    .line 522
    :cond_f
    invoke-static/range {v49 .. v49}, LT/a;->a(Ljava/lang/String;)V

    .line 523
    .line 524
    .line 525
    :goto_e
    new-instance v7, LS/x0;

    .line 526
    .line 527
    const/4 v8, 0x1

    .line 528
    invoke-direct {v7, v0, v8}, LS/x0;-><init>(FZ)V

    .line 529
    .line 530
    .line 531
    invoke-static {v7, v12}, LE1/M;->c(LO0/i;Lz0/n;)V

    .line 532
    .line 533
    .line 534
    const/16 v7, 0x10

    .line 535
    .line 536
    int-to-float v7, v7

    .line 537
    const/16 v8, 0xb

    .line 538
    .line 539
    const/4 v15, 0x0

    .line 540
    invoke-static {v15, v15, v7, v15, v8}, LS/O0;->b(FFFFI)LS/T0;

    .line 541
    .line 542
    .line 543
    move-result-object v8

    .line 544
    move-object/from16 v7, v46

    .line 545
    .line 546
    invoke-virtual {v12, v7}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 547
    .line 548
    .line 549
    move-result-object v7

    .line 550
    check-cast v7, Lbc/l;

    .line 551
    .line 552
    iget v7, v7, Lbc/l;->t:F

    .line 553
    .line 554
    move-object/from16 v9, v42

    .line 555
    .line 556
    const/4 v10, 0x1

    .line 557
    invoke-static {v9, v15, v7, v10}, LS/f1;->b(LO0/i;FFI)LO0/i;

    .line 558
    .line 559
    .line 560
    move-result-object v7

    .line 561
    new-instance v11, Lcb/d1$a;

    .line 562
    .line 563
    invoke-direct {v11, v3}, Lcb/d1$a;-><init>(Ljava/lang/String;)V

    .line 564
    .line 565
    .line 566
    const v13, 0xecca842

    .line 567
    .line 568
    .line 569
    invoke-static {v13, v10, v11, v12}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 570
    .line 571
    .line 572
    move-result-object v11

    .line 573
    shr-int/lit8 v13, v40, 0xc

    .line 574
    .line 575
    and-int/lit16 v13, v13, 0x380

    .line 576
    .line 577
    const v14, 0x36030

    .line 578
    .line 579
    .line 580
    or-int/2addr v13, v14

    .line 581
    const/16 v14, 0x8

    .line 582
    .line 583
    move/from16 v20, v10

    .line 584
    .line 585
    const/4 v10, 0x0

    .line 586
    move-object v3, v9

    .line 587
    move/from16 v15, v20

    .line 588
    .line 589
    move-object/from16 v9, p6

    .line 590
    .line 591
    invoke-virtual/range {v6 .. v14}, LBa/C;->e(LO0/i;LS/R0;Loi/a;LV0/y;LH0/h;Lz0/n;II)V

    .line 592
    .line 593
    .line 594
    invoke-virtual {v12, v15}, Lz0/q;->Y(Z)V

    .line 595
    .line 596
    .line 597
    const v6, 0x7f1401ac

    .line 598
    .line 599
    .line 600
    invoke-static {v12, v6}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 601
    .line 602
    .line 603
    move-result-object v15

    .line 604
    sget-object v6, LRb/n;->e:Lz0/E1;

    .line 605
    .line 606
    invoke-virtual {v12, v6}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 607
    .line 608
    .line 609
    move-result-object v7

    .line 610
    check-cast v7, Lbc/g;

    .line 611
    .line 612
    iget-object v7, v7, Lbc/g;->b:Lg8/a;

    .line 613
    .line 614
    invoke-virtual {v7, v12}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 615
    .line 616
    .line 617
    move-result-object v35

    .line 618
    sget-object v7, LRb/n;->d:Lz0/E1;

    .line 619
    .line 620
    invoke-virtual {v12, v7}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 621
    .line 622
    .line 623
    move-result-object v8

    .line 624
    check-cast v8, Lbc/a;

    .line 625
    .line 626
    iget-wide v8, v8, Lbc/a;->z:J

    .line 627
    .line 628
    invoke-static {v3, v0}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 629
    .line 630
    .line 631
    move-result-object v17

    .line 632
    const v10, 0x7f0703c3

    .line 633
    .line 634
    .line 635
    invoke-static {v12, v10}, LE1/M;->f(Lz0/n;I)F

    .line 636
    .line 637
    .line 638
    move-result v18

    .line 639
    invoke-static {v12, v10}, LE1/M;->f(Lz0/n;I)F

    .line 640
    .line 641
    .line 642
    move-result v20

    .line 643
    sget v21, Lcb/C;->c:F

    .line 644
    .line 645
    const/16 v22, 0x2

    .line 646
    .line 647
    const/16 v19, 0x0

    .line 648
    .line 649
    invoke-static/range {v17 .. v22}, LS/O0;->j(LO0/i;FFFFI)LO0/i;

    .line 650
    .line 651
    .line 652
    move-result-object v10

    .line 653
    const/16 v34, 0x0

    .line 654
    .line 655
    const/16 v37, 0x0

    .line 656
    .line 657
    const-wide/16 v19, 0x0

    .line 658
    .line 659
    const/16 v21, 0x0

    .line 660
    .line 661
    const/16 v22, 0x0

    .line 662
    .line 663
    const/16 v23, 0x0

    .line 664
    .line 665
    const-wide/16 v24, 0x0

    .line 666
    .line 667
    const/16 v26, 0x0

    .line 668
    .line 669
    const/16 v27, 0x0

    .line 670
    .line 671
    const-wide/16 v28, 0x0

    .line 672
    .line 673
    const/16 v30, 0x0

    .line 674
    .line 675
    const/16 v31, 0x0

    .line 676
    .line 677
    const/16 v32, 0x0

    .line 678
    .line 679
    const/16 v33, 0x0

    .line 680
    .line 681
    const/16 v38, 0x0

    .line 682
    .line 683
    const v39, 0x1fff8

    .line 684
    .line 685
    .line 686
    move-wide/from16 v17, v8

    .line 687
    .line 688
    move-object/from16 v16, v10

    .line 689
    .line 690
    move-object/from16 v36, v12

    .line 691
    .line 692
    const/4 v8, 0x0

    .line 693
    invoke-static/range {v15 .. v39}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 694
    .line 695
    .line 696
    sget-object v9, Lz0/n$a;->a:Lz0/n$a$a;

    .line 697
    .line 698
    const v15, 0x7f7fffff    # Float.MAX_VALUE

    .line 699
    .line 700
    .line 701
    const/16 v10, 0xe

    .line 702
    .line 703
    if-eqz p4, :cond_12

    .line 704
    .line 705
    const v8, 0x7cf5fd6f

    .line 706
    .line 707
    .line 708
    invoke-virtual {v12, v8}, Lz0/q;->P(I)V

    .line 709
    .line 710
    .line 711
    float-to-double v13, v0

    .line 712
    cmpl-double v8, v13, v47

    .line 713
    .line 714
    if-lez v8, :cond_10

    .line 715
    .line 716
    goto :goto_f

    .line 717
    :cond_10
    invoke-static/range {v49 .. v49}, LT/a;->a(Ljava/lang/String;)V

    .line 718
    .line 719
    .line 720
    :goto_f
    new-instance v8, LS/x0;

    .line 721
    .line 722
    cmpl-float v11, v0, v15

    .line 723
    .line 724
    if-lez v11, :cond_11

    .line 725
    .line 726
    :goto_10
    const/4 v11, 0x1

    .line 727
    goto :goto_11

    .line 728
    :cond_11
    move v15, v0

    .line 729
    goto :goto_10

    .line 730
    :goto_11
    invoke-direct {v8, v15, v11}, LS/x0;-><init>(FZ)V

    .line 731
    .line 732
    .line 733
    invoke-static {v8, v0}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 734
    .line 735
    .line 736
    move-result-object v8

    .line 737
    shr-int/lit8 v11, v40, 0x1b

    .line 738
    .line 739
    and-int/2addr v10, v11

    .line 740
    move-object/from16 v11, p9

    .line 741
    .line 742
    invoke-static {v10, v8, v11, v12}, Lcb/d1;->b(ILO0/i;Loi/a;Lz0/n;)V

    .line 743
    .line 744
    .line 745
    const/4 v13, 0x0

    .line 746
    invoke-virtual {v12, v13}, Lz0/q;->Y(Z)V

    .line 747
    .line 748
    .line 749
    move-object/from16 v29, v4

    .line 750
    .line 751
    move-object/from16 v28, v5

    .line 752
    .line 753
    move-object/from16 v5, p7

    .line 754
    .line 755
    goto/16 :goto_1d

    .line 756
    .line 757
    :cond_12
    move-object/from16 v11, p9

    .line 758
    .line 759
    const/4 v13, 0x0

    .line 760
    const v14, 0x7cfa4cd7

    .line 761
    .line 762
    .line 763
    invoke-virtual {v12, v14}, Lz0/q;->P(I)V

    .line 764
    .line 765
    .line 766
    move/from16 v16, v15

    .line 767
    .line 768
    const/4 v14, 0x3

    .line 769
    invoke-static {v13, v12, v14}, LU/O;->a(ILz0/n;I)LU/L;

    .line 770
    .line 771
    .line 772
    move-result-object v15

    .line 773
    const v14, 0x1cce4990

    .line 774
    .line 775
    .line 776
    invoke-virtual {v12, v14}, Lz0/q;->P(I)V

    .line 777
    .line 778
    .line 779
    invoke-virtual {v12}, Lz0/q;->A()Ljava/lang/Object;

    .line 780
    .line 781
    .line 782
    move-result-object v14

    .line 783
    if-ne v14, v9, :cond_13

    .line 784
    .line 785
    new-instance v14, LF7/f;

    .line 786
    .line 787
    move/from16 v27, v0

    .line 788
    .line 789
    const/4 v0, 0x7

    .line 790
    invoke-direct {v14, v15, v0}, LF7/f;-><init>(Ljava/lang/Object;I)V

    .line 791
    .line 792
    .line 793
    invoke-static {v14}, LC4/f;->f(Loi/a;)Lz0/M;

    .line 794
    .line 795
    .line 796
    move-result-object v14

    .line 797
    invoke-virtual {v12, v14}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 798
    .line 799
    .line 800
    goto :goto_12

    .line 801
    :cond_13
    move/from16 v27, v0

    .line 802
    .line 803
    const/4 v0, 0x7

    .line 804
    :goto_12
    check-cast v14, Lz0/D1;

    .line 805
    .line 806
    invoke-virtual {v12, v13}, Lz0/q;->Y(Z)V

    .line 807
    .line 808
    .line 809
    invoke-interface {v14}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 810
    .line 811
    .line 812
    move-result-object v18

    .line 813
    check-cast v18, Ljava/lang/Boolean;

    .line 814
    .line 815
    invoke-virtual/range {v18 .. v18}, Ljava/lang/Boolean;->booleanValue()Z

    .line 816
    .line 817
    .line 818
    move-result v0

    .line 819
    const v13, 0x1cce6786

    .line 820
    .line 821
    .line 822
    invoke-virtual {v12, v13}, Lz0/q;->P(I)V

    .line 823
    .line 824
    .line 825
    invoke-virtual {v12, v0}, Lz0/q;->c(Z)Z

    .line 826
    .line 827
    .line 828
    move-result v0

    .line 829
    invoke-virtual {v12}, Lz0/q;->A()Ljava/lang/Object;

    .line 830
    .line 831
    .line 832
    move-result-object v13

    .line 833
    if-nez v0, :cond_15

    .line 834
    .line 835
    if-ne v13, v9, :cond_14

    .line 836
    .line 837
    goto :goto_13

    .line 838
    :cond_14
    move-object/from16 v29, v4

    .line 839
    .line 840
    move-object/from16 v28, v5

    .line 841
    .line 842
    goto/16 :goto_16

    .line 843
    .line 844
    :cond_15
    :goto_13
    invoke-interface {v14}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 845
    .line 846
    .line 847
    move-result-object v0

    .line 848
    check-cast v0, Ljava/lang/Boolean;

    .line 849
    .line 850
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 851
    .line 852
    .line 853
    move-result v0

    .line 854
    if-eqz v0, :cond_16

    .line 855
    .line 856
    invoke-static {v8}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 857
    .line 858
    .line 859
    move-result-object v0

    .line 860
    const v18, 0x3f59999a    # 0.85f

    .line 861
    .line 862
    .line 863
    sget-wide v13, LV0/y;->h:J

    .line 864
    .line 865
    new-instance v8, LV0/y;

    .line 866
    .line 867
    invoke-direct {v8, v13, v14}, LV0/y;-><init>(J)V

    .line 868
    .line 869
    .line 870
    new-instance v10, Lkotlin/Pair;

    .line 871
    .line 872
    invoke-direct {v10, v0, v8}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 873
    .line 874
    .line 875
    const v0, 0x3da3d70a    # 0.08f

    .line 876
    .line 877
    .line 878
    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 879
    .line 880
    .line 881
    move-result-object v0

    .line 882
    move-object/from16 v29, v4

    .line 883
    .line 884
    move-object/from16 v28, v5

    .line 885
    .line 886
    sget-wide v4, LV0/y;->b:J

    .line 887
    .line 888
    new-instance v8, LV0/y;

    .line 889
    .line 890
    invoke-direct {v8, v4, v5}, LV0/y;-><init>(J)V

    .line 891
    .line 892
    .line 893
    new-instance v11, Lkotlin/Pair;

    .line 894
    .line 895
    invoke-direct {v11, v0, v8}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 896
    .line 897
    .line 898
    invoke-static/range {v18 .. v18}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 899
    .line 900
    .line 901
    move-result-object v0

    .line 902
    new-instance v8, LV0/y;

    .line 903
    .line 904
    invoke-direct {v8, v4, v5}, LV0/y;-><init>(J)V

    .line 905
    .line 906
    .line 907
    new-instance v4, Lkotlin/Pair;

    .line 908
    .line 909
    invoke-direct {v4, v0, v8}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 910
    .line 911
    .line 912
    invoke-static/range {v27 .. v27}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 913
    .line 914
    .line 915
    move-result-object v0

    .line 916
    new-instance v5, LV0/y;

    .line 917
    .line 918
    invoke-direct {v5, v13, v14}, LV0/y;-><init>(J)V

    .line 919
    .line 920
    .line 921
    new-instance v8, Lkotlin/Pair;

    .line 922
    .line 923
    invoke-direct {v8, v0, v5}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 924
    .line 925
    .line 926
    filled-new-array {v10, v11, v4, v8}, [Lkotlin/Pair;

    .line 927
    .line 928
    .line 929
    move-result-object v0

    .line 930
    const/16 v4, 0xe

    .line 931
    .line 932
    const/4 v8, 0x0

    .line 933
    invoke-static {v0, v8, v8, v4}, LV0/v$a;->h([Lkotlin/Pair;FFI)LV0/S;

    .line 934
    .line 935
    .line 936
    move-result-object v0

    .line 937
    :goto_14
    move-object v13, v0

    .line 938
    goto :goto_15

    .line 939
    :cond_16
    move-object/from16 v29, v4

    .line 940
    .line 941
    move-object/from16 v28, v5

    .line 942
    .line 943
    const v18, 0x3f59999a    # 0.85f

    .line 944
    .line 945
    .line 946
    invoke-static {v8}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 947
    .line 948
    .line 949
    move-result-object v0

    .line 950
    sget-wide v4, LV0/y;->b:J

    .line 951
    .line 952
    new-instance v8, LV0/y;

    .line 953
    .line 954
    invoke-direct {v8, v4, v5}, LV0/y;-><init>(J)V

    .line 955
    .line 956
    .line 957
    new-instance v10, Lkotlin/Pair;

    .line 958
    .line 959
    invoke-direct {v10, v0, v8}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 960
    .line 961
    .line 962
    invoke-static/range {v18 .. v18}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 963
    .line 964
    .line 965
    move-result-object v0

    .line 966
    new-instance v8, LV0/y;

    .line 967
    .line 968
    invoke-direct {v8, v4, v5}, LV0/y;-><init>(J)V

    .line 969
    .line 970
    .line 971
    new-instance v4, Lkotlin/Pair;

    .line 972
    .line 973
    invoke-direct {v4, v0, v8}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 974
    .line 975
    .line 976
    invoke-static/range {v27 .. v27}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 977
    .line 978
    .line 979
    move-result-object v0

    .line 980
    sget-wide v13, LV0/y;->h:J

    .line 981
    .line 982
    new-instance v5, LV0/y;

    .line 983
    .line 984
    invoke-direct {v5, v13, v14}, LV0/y;-><init>(J)V

    .line 985
    .line 986
    .line 987
    new-instance v8, Lkotlin/Pair;

    .line 988
    .line 989
    invoke-direct {v8, v0, v5}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 990
    .line 991
    .line 992
    filled-new-array {v10, v4, v8}, [Lkotlin/Pair;

    .line 993
    .line 994
    .line 995
    move-result-object v0

    .line 996
    const/16 v4, 0xe

    .line 997
    .line 998
    const/4 v8, 0x0

    .line 999
    invoke-static {v0, v8, v8, v4}, LV0/v$a;->h([Lkotlin/Pair;FFI)LV0/S;

    .line 1000
    .line 1001
    .line 1002
    move-result-object v0

    .line 1003
    goto :goto_14

    .line 1004
    :goto_15
    invoke-virtual {v12, v13}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 1005
    .line 1006
    .line 1007
    :goto_16
    check-cast v13, LV0/v;

    .line 1008
    .line 1009
    const/4 v0, 0x0

    .line 1010
    invoke-virtual {v12, v0}, Lz0/q;->Y(Z)V

    .line 1011
    .line 1012
    .line 1013
    const/16 v0, 0x20

    .line 1014
    .line 1015
    int-to-float v0, v0

    .line 1016
    const/4 v4, 0x7

    .line 1017
    invoke-static {v8, v8, v8, v0, v4}, LS/O0;->b(FFFFI)LS/T0;

    .line 1018
    .line 1019
    .line 1020
    move-result-object v0

    .line 1021
    move/from16 v11, v27

    .line 1022
    .line 1023
    float-to-double v4, v11

    .line 1024
    cmpl-double v4, v4, v47

    .line 1025
    .line 1026
    if-lez v4, :cond_17

    .line 1027
    .line 1028
    goto :goto_17

    .line 1029
    :cond_17
    invoke-static/range {v49 .. v49}, LT/a;->a(Ljava/lang/String;)V

    .line 1030
    .line 1031
    .line 1032
    :goto_17
    new-instance v4, LS/x0;

    .line 1033
    .line 1034
    cmpl-float v5, v11, v16

    .line 1035
    .line 1036
    if-lez v5, :cond_18

    .line 1037
    .line 1038
    move/from16 v5, v16

    .line 1039
    .line 1040
    :goto_18
    const/4 v8, 0x1

    .line 1041
    goto :goto_19

    .line 1042
    :cond_18
    const/high16 v5, 0x3f800000    # 1.0f

    .line 1043
    .line 1044
    goto :goto_18

    .line 1045
    :goto_19
    invoke-direct {v4, v5, v8}, LS/x0;-><init>(FZ)V

    .line 1046
    .line 1047
    .line 1048
    const/16 v23, 0x0

    .line 1049
    .line 1050
    const/16 v24, 0x0

    .line 1051
    .line 1052
    const/16 v19, 0x0

    .line 1053
    .line 1054
    const/16 v20, 0x0

    .line 1055
    .line 1056
    const/16 v21, 0x0

    .line 1057
    .line 1058
    const/16 v22, 0x0

    .line 1059
    .line 1060
    const v25, 0x6ffff

    .line 1061
    .line 1062
    .line 1063
    move-object/from16 v18, v4

    .line 1064
    .line 1065
    invoke-static/range {v18 .. v25}, LV0/L;->c(LO0/i;FFFFLV0/f0;ZI)LO0/i;

    .line 1066
    .line 1067
    .line 1068
    move-result-object v4

    .line 1069
    const v5, 0x1ccedfc9

    .line 1070
    .line 1071
    .line 1072
    invoke-virtual {v12, v5}, Lz0/q;->P(I)V

    .line 1073
    .line 1074
    .line 1075
    invoke-virtual {v12, v13}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 1076
    .line 1077
    .line 1078
    move-result v5

    .line 1079
    invoke-virtual {v12}, Lz0/q;->A()Ljava/lang/Object;

    .line 1080
    .line 1081
    .line 1082
    move-result-object v8

    .line 1083
    if-nez v5, :cond_19

    .line 1084
    .line 1085
    if-ne v8, v9, :cond_1a

    .line 1086
    .line 1087
    :cond_19
    new-instance v8, LI/E0;

    .line 1088
    .line 1089
    const/4 v14, 0x3

    .line 1090
    invoke-direct {v8, v13, v14}, LI/E0;-><init>(Ljava/lang/Object;I)V

    .line 1091
    .line 1092
    .line 1093
    invoke-virtual {v12, v8}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 1094
    .line 1095
    .line 1096
    :cond_1a
    check-cast v8, Loi/l;

    .line 1097
    .line 1098
    const/4 v13, 0x0

    .line 1099
    invoke-virtual {v12, v13}, Lz0/q;->Y(Z)V

    .line 1100
    .line 1101
    .line 1102
    invoke-static {v4, v8}, LS0/l;->c(LO0/i;Loi/l;)LO0/i;

    .line 1103
    .line 1104
    .line 1105
    move-result-object v4

    .line 1106
    const v5, 0x1ccef641

    .line 1107
    .line 1108
    .line 1109
    invoke-virtual {v12, v5}, Lz0/q;->P(I)V

    .line 1110
    .line 1111
    .line 1112
    invoke-virtual {v12, v1}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 1113
    .line 1114
    .line 1115
    move-result v5

    .line 1116
    invoke-virtual {v12, v2}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 1117
    .line 1118
    .line 1119
    move-result v8

    .line 1120
    or-int/2addr v5, v8

    .line 1121
    const/high16 v8, 0x1c00000

    .line 1122
    .line 1123
    and-int v8, v40, v8

    .line 1124
    .line 1125
    const/high16 v10, 0x800000

    .line 1126
    .line 1127
    if-ne v8, v10, :cond_1b

    .line 1128
    .line 1129
    const/4 v8, 0x1

    .line 1130
    goto :goto_1a

    .line 1131
    :cond_1b
    const/4 v8, 0x0

    .line 1132
    :goto_1a
    or-int/2addr v5, v8

    .line 1133
    invoke-virtual {v12}, Lz0/q;->A()Ljava/lang/Object;

    .line 1134
    .line 1135
    .line 1136
    move-result-object v8

    .line 1137
    if-nez v5, :cond_1d

    .line 1138
    .line 1139
    if-ne v8, v9, :cond_1c

    .line 1140
    .line 1141
    goto :goto_1b

    .line 1142
    :cond_1c
    move-object/from16 v5, p7

    .line 1143
    .line 1144
    goto :goto_1c

    .line 1145
    :cond_1d
    :goto_1b
    new-instance v8, La9/j;

    .line 1146
    .line 1147
    move-object/from16 v5, p7

    .line 1148
    .line 1149
    const/4 v10, 0x1

    .line 1150
    invoke-direct {v8, v1, v2, v5, v10}, La9/j;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 1151
    .line 1152
    .line 1153
    invoke-virtual {v12, v8}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 1154
    .line 1155
    .line 1156
    :goto_1c
    move-object/from16 v23, v8

    .line 1157
    .line 1158
    check-cast v23, Loi/l;

    .line 1159
    .line 1160
    const/4 v13, 0x0

    .line 1161
    invoke-virtual {v12, v13}, Lz0/q;->Y(Z)V

    .line 1162
    .line 1163
    .line 1164
    const/16 v21, 0x0

    .line 1165
    .line 1166
    const/16 v22, 0x0

    .line 1167
    .line 1168
    const/16 v18, 0x0

    .line 1169
    .line 1170
    const/16 v19, 0x0

    .line 1171
    .line 1172
    const/16 v20, 0x0

    .line 1173
    .line 1174
    const/16 v25, 0x180

    .line 1175
    .line 1176
    const/16 v26, 0x1f8

    .line 1177
    .line 1178
    move-object/from16 v17, v0

    .line 1179
    .line 1180
    move-object/from16 v24, v12

    .line 1181
    .line 1182
    move-object/from16 v16, v15

    .line 1183
    .line 1184
    move-object v15, v4

    .line 1185
    invoke-static/range {v15 .. v26}, LU/c;->a(LO0/i;LU/L;LS/T0;LS/e$m;LO0/e$a;LO/C;ZLK/X0;Loi/l;Lz0/n;II)V

    .line 1186
    .line 1187
    .line 1188
    invoke-virtual {v12, v13}, Lz0/q;->Y(Z)V

    .line 1189
    .line 1190
    .line 1191
    :goto_1d
    const v0, 0x7f14046c

    .line 1192
    .line 1193
    .line 1194
    invoke-static {v12, v0}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 1195
    .line 1196
    .line 1197
    move-result-object v0

    .line 1198
    invoke-virtual {v12, v7}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 1199
    .line 1200
    .line 1201
    move-result-object v4

    .line 1202
    check-cast v4, Lbc/a;

    .line 1203
    .line 1204
    iget-wide v10, v4, Lbc/a;->J:J

    .line 1205
    .line 1206
    invoke-virtual {v12, v6}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 1207
    .line 1208
    .line 1209
    move-result-object v4

    .line 1210
    check-cast v4, Lbc/g;

    .line 1211
    .line 1212
    iget-object v14, v4, Lbc/g;->l:Lg8/a;

    .line 1213
    .line 1214
    invoke-virtual {v12, v7}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 1215
    .line 1216
    .line 1217
    move-result-object v4

    .line 1218
    check-cast v4, Lbc/a;

    .line 1219
    .line 1220
    iget-wide v6, v4, Lbc/a;->l:J

    .line 1221
    .line 1222
    const v4, 0x7f0700e6

    .line 1223
    .line 1224
    .line 1225
    invoke-static {v12, v4}, LE1/M;->f(Lz0/n;I)F

    .line 1226
    .line 1227
    .line 1228
    move-result v4

    .line 1229
    invoke-static {v3, v4}, LS/O0;->f(LO0/i;F)LO0/i;

    .line 1230
    .line 1231
    .line 1232
    move-result-object v4

    .line 1233
    const/high16 v8, 0x3f800000    # 1.0f

    .line 1234
    .line 1235
    invoke-static {v4, v8}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 1236
    .line 1237
    .line 1238
    move-result-object v4

    .line 1239
    shr-int/lit8 v8, v40, 0x15

    .line 1240
    .line 1241
    and-int/lit8 v17, v8, 0x70

    .line 1242
    .line 1243
    move-object v8, v9

    .line 1244
    const/4 v9, 0x0

    .line 1245
    const/4 v15, 0x0

    .line 1246
    const/16 v18, 0x88

    .line 1247
    .line 1248
    move-object/from16 v16, v8

    .line 1249
    .line 1250
    move-object v8, v4

    .line 1251
    move-object/from16 v4, v16

    .line 1252
    .line 1253
    move-object/from16 v16, v12

    .line 1254
    .line 1255
    move-wide/from16 v50, v6

    .line 1256
    .line 1257
    move-object/from16 v7, p8

    .line 1258
    .line 1259
    move-object v6, v0

    .line 1260
    move v0, v13

    .line 1261
    move-wide v12, v10

    .line 1262
    move-wide/from16 v10, v50

    .line 1263
    .line 1264
    invoke-static/range {v6 .. v18}, LSb/u1;->a(Ljava/lang/String;Loi/a;LO0/i;Ljava/lang/Integer;JJLg8/a;ZLz0/n;II)V

    .line 1265
    .line 1266
    .line 1267
    move-object/from16 v12, v16

    .line 1268
    .line 1269
    const/4 v8, 0x1

    .line 1270
    invoke-virtual {v12, v8}, Lz0/q;->Y(Z)V

    .line 1271
    .line 1272
    .line 1273
    const v6, 0x5280fb73

    .line 1274
    .line 1275
    .line 1276
    invoke-virtual {v12, v6}, Lz0/q;->P(I)V

    .line 1277
    .line 1278
    .line 1279
    if-eqz p3, :cond_20

    .line 1280
    .line 1281
    const/high16 v11, 0x3f800000    # 1.0f

    .line 1282
    .line 1283
    invoke-static {v3, v11}, LS/f1;->d(LO0/i;F)LO0/i;

    .line 1284
    .line 1285
    .line 1286
    move-result-object v3

    .line 1287
    const v6, 0x7f06044a

    .line 1288
    .line 1289
    .line 1290
    invoke-static {v12, v6}, Lu1/a;->a(Lz0/n;I)J

    .line 1291
    .line 1292
    .line 1293
    move-result-wide v6

    .line 1294
    sget-object v8, LV0/a0;->a:LV0/a0$a;

    .line 1295
    .line 1296
    invoke-static {v3, v6, v7, v8}, LK/w;->b(LO0/i;JLV0/f0;)LO0/i;

    .line 1297
    .line 1298
    .line 1299
    move-result-object v13

    .line 1300
    const v3, 0x52811692

    .line 1301
    .line 1302
    .line 1303
    invoke-virtual {v12, v3}, Lz0/q;->P(I)V

    .line 1304
    .line 1305
    .line 1306
    invoke-virtual {v12}, Lz0/q;->A()Ljava/lang/Object;

    .line 1307
    .line 1308
    .line 1309
    move-result-object v3

    .line 1310
    if-ne v3, v4, :cond_1e

    .line 1311
    .line 1312
    new-instance v3, LSa/G;

    .line 1313
    .line 1314
    const/4 v4, 0x2

    .line 1315
    invoke-direct {v3, v4}, LSa/G;-><init>(I)V

    .line 1316
    .line 1317
    .line 1318
    invoke-virtual {v12, v3}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 1319
    .line 1320
    .line 1321
    :cond_1e
    move-object/from16 v17, v3

    .line 1322
    .line 1323
    check-cast v17, Loi/a;

    .line 1324
    .line 1325
    invoke-virtual {v12, v0}, Lz0/q;->Y(Z)V

    .line 1326
    .line 1327
    .line 1328
    const/4 v15, 0x0

    .line 1329
    const/16 v16, 0x0

    .line 1330
    .line 1331
    const/4 v14, 0x0

    .line 1332
    const/16 v18, 0xe

    .line 1333
    .line 1334
    invoke-static/range {v13 .. v18}, LK/U;->c(LO0/i;ZLjava/lang/String;Lw1/l;Loi/a;I)LO0/i;

    .line 1335
    .line 1336
    .line 1337
    move-result-object v3

    .line 1338
    sget-object v4, LO0/c$a;->e:LO0/e;

    .line 1339
    .line 1340
    invoke-static {v4, v0}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 1341
    .line 1342
    .line 1343
    move-result-object v4

    .line 1344
    iget-wide v6, v12, Lz0/q;->T:J

    .line 1345
    .line 1346
    invoke-static {v6, v7}, Ljava/lang/Long;->hashCode(J)I

    .line 1347
    .line 1348
    .line 1349
    move-result v6

    .line 1350
    invoke-virtual {v12}, Lz0/q;->T()Lz0/J0;

    .line 1351
    .line 1352
    .line 1353
    move-result-object v7

    .line 1354
    invoke-static {v3, v12}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 1355
    .line 1356
    .line 1357
    move-result-object v3

    .line 1358
    invoke-virtual {v12}, Lz0/q;->G()V

    .line 1359
    .line 1360
    .line 1361
    iget-boolean v8, v12, Lz0/q;->S:Z

    .line 1362
    .line 1363
    if-eqz v8, :cond_1f

    .line 1364
    .line 1365
    move-object/from16 v8, v43

    .line 1366
    .line 1367
    invoke-virtual {v12, v8}, Lz0/q;->H(Loi/a;)V

    .line 1368
    .line 1369
    .line 1370
    :goto_1e
    move-object/from16 v8, v44

    .line 1371
    .line 1372
    goto :goto_1f

    .line 1373
    :cond_1f
    invoke-virtual {v12}, Lz0/q;->r()V

    .line 1374
    .line 1375
    .line 1376
    goto :goto_1e

    .line 1377
    :goto_1f
    invoke-static {v4, v8, v12}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 1378
    .line 1379
    .line 1380
    move-object/from16 v4, v45

    .line 1381
    .line 1382
    invoke-static {v7, v4, v12}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 1383
    .line 1384
    .line 1385
    move-object/from16 v4, v28

    .line 1386
    .line 1387
    move-object/from16 v7, v29

    .line 1388
    .line 1389
    invoke-static {v6, v12, v4, v12, v7}, LJ3/x;->f(ILz0/q;Lo1/g$a$b;Lz0/q;Lo1/g$a$a;)V

    .line 1390
    .line 1391
    .line 1392
    move-object/from16 v4, v41

    .line 1393
    .line 1394
    invoke-static {v3, v4, v12}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 1395
    .line 1396
    .line 1397
    sget-wide v16, LV0/y;->e:J

    .line 1398
    .line 1399
    const/16 v21, 0x0

    .line 1400
    .line 1401
    const/16 v22, 0x0

    .line 1402
    .line 1403
    const/4 v15, 0x0

    .line 1404
    const/16 v18, 0x0

    .line 1405
    .line 1406
    const-wide/16 v19, 0x0

    .line 1407
    .line 1408
    const/16 v24, 0x30

    .line 1409
    .line 1410
    const/16 v25, 0x3d

    .line 1411
    .line 1412
    move-object/from16 v23, v12

    .line 1413
    .line 1414
    invoke-static/range {v15 .. v25}, Lw0/w3;->a(LO0/i;JFJIFLz0/n;II)V

    .line 1415
    .line 1416
    .line 1417
    const/4 v8, 0x1

    .line 1418
    invoke-virtual {v12, v8}, Lz0/q;->Y(Z)V

    .line 1419
    .line 1420
    .line 1421
    goto :goto_20

    .line 1422
    :cond_20
    const/4 v8, 0x1

    .line 1423
    :goto_20
    invoke-virtual {v12, v0}, Lz0/q;->Y(Z)V

    .line 1424
    .line 1425
    .line 1426
    invoke-virtual {v12, v8}, Lz0/q;->Y(Z)V

    .line 1427
    .line 1428
    .line 1429
    :goto_21
    invoke-virtual {v12}, Lz0/q;->a0()Lz0/S0;

    .line 1430
    .line 1431
    .line 1432
    move-result-object v12

    .line 1433
    if-eqz v12, :cond_21

    .line 1434
    .line 1435
    new-instance v0, Lcb/Z0;

    .line 1436
    .line 1437
    move-object/from16 v3, p2

    .line 1438
    .line 1439
    move/from16 v4, p3

    .line 1440
    .line 1441
    move-object/from16 v6, p5

    .line 1442
    .line 1443
    move-object/from16 v7, p6

    .line 1444
    .line 1445
    move-object/from16 v9, p8

    .line 1446
    .line 1447
    move-object/from16 v10, p9

    .line 1448
    .line 1449
    move/from16 v11, p11

    .line 1450
    .line 1451
    move-object v8, v5

    .line 1452
    move/from16 v5, p4

    .line 1453
    .line 1454
    invoke-direct/range {v0 .. v11}, Lcb/Z0;-><init>(Ljava/util/List;Ljava/util/Set;Ljava/lang/String;ZZLoi/a;Loi/a;Loi/l;Loi/a;Loi/a;I)V

    .line 1455
    .line 1456
    .line 1457
    iput-object v0, v12, Lz0/S0;->d:Loi/p;

    .line 1458
    .line 1459
    :cond_21
    return-void
.end method
