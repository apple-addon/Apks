.class public final Lk8/r0;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(LO0/i;Loi/a;Lz0/n;II)V
    .locals 35
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LO0/i;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "Lz0/n;",
            "II)V"
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move/from16 v2, p4

    .line 4
    .line 5
    const/4 v3, 0x2

    .line 6
    const v4, -0x6805cb9

    .line 7
    .line 8
    .line 9
    move-object/from16 v5, p2

    .line 10
    .line 11
    invoke-interface {v5, v4}, Lz0/n;->i(I)Lz0/q;

    .line 12
    .line 13
    .line 14
    move-result-object v13

    .line 15
    and-int/lit8 v4, p3, 0x6

    .line 16
    .line 17
    if-nez v4, :cond_1

    .line 18
    .line 19
    invoke-virtual {v13, v0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 20
    .line 21
    .line 22
    move-result v4

    .line 23
    if-eqz v4, :cond_0

    .line 24
    .line 25
    const/4 v4, 0x4

    .line 26
    goto :goto_0

    .line 27
    :cond_0
    move v4, v3

    .line 28
    :goto_0
    or-int v4, p3, v4

    .line 29
    .line 30
    goto :goto_1

    .line 31
    :cond_1
    move/from16 v4, p3

    .line 32
    .line 33
    :goto_1
    and-int/lit8 v5, v2, 0x2

    .line 34
    .line 35
    const/16 v14, 0x20

    .line 36
    .line 37
    if-eqz v5, :cond_3

    .line 38
    .line 39
    or-int/lit8 v4, v4, 0x30

    .line 40
    .line 41
    :cond_2
    move-object/from16 v6, p1

    .line 42
    .line 43
    goto :goto_3

    .line 44
    :cond_3
    and-int/lit8 v6, p3, 0x30

    .line 45
    .line 46
    if-nez v6, :cond_2

    .line 47
    .line 48
    move-object/from16 v6, p1

    .line 49
    .line 50
    invoke-virtual {v13, v6}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 51
    .line 52
    .line 53
    move-result v7

    .line 54
    if-eqz v7, :cond_4

    .line 55
    .line 56
    move v7, v14

    .line 57
    goto :goto_2

    .line 58
    :cond_4
    const/16 v7, 0x10

    .line 59
    .line 60
    :goto_2
    or-int/2addr v4, v7

    .line 61
    :goto_3
    and-int/lit8 v7, v4, 0x13

    .line 62
    .line 63
    const/16 v8, 0x12

    .line 64
    .line 65
    if-ne v7, v8, :cond_6

    .line 66
    .line 67
    invoke-virtual {v13}, Lz0/q;->j()Z

    .line 68
    .line 69
    .line 70
    move-result v7

    .line 71
    if-nez v7, :cond_5

    .line 72
    .line 73
    goto :goto_4

    .line 74
    :cond_5
    invoke-virtual {v13}, Lz0/q;->I()V

    .line 75
    .line 76
    .line 77
    move-object v4, v6

    .line 78
    move-object v10, v13

    .line 79
    goto/16 :goto_9

    .line 80
    .line 81
    :cond_6
    :goto_4
    if-eqz v5, :cond_7

    .line 82
    .line 83
    const/4 v5, 0x0

    .line 84
    move-object v15, v5

    .line 85
    goto :goto_5

    .line 86
    :cond_7
    move-object v15, v6

    .line 87
    :goto_5
    const/high16 v5, 0x3f800000    # 1.0f

    .line 88
    .line 89
    invoke-static {v0, v5}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 90
    .line 91
    .line 92
    move-result-object v5

    .line 93
    sget v6, Lk8/s0;->c:F

    .line 94
    .line 95
    const/4 v7, 0x0

    .line 96
    invoke-static {v5, v6, v7, v3}, LS/O0;->h(LO0/i;FFI)LO0/i;

    .line 97
    .line 98
    .line 99
    move-result-object v3

    .line 100
    invoke-static {v13}, LK/i1;->b(Lz0/n;)LK/p1;

    .line 101
    .line 102
    .line 103
    move-result-object v5

    .line 104
    const/4 v6, 0x1

    .line 105
    invoke-static {v3, v5, v6, v6}, LK/i1;->c(LO0/i;LK/p1;ZZ)LO0/i;

    .line 106
    .line 107
    .line 108
    move-result-object v3

    .line 109
    const-string v5, "concert_hub_empty_state"

    .line 110
    .line 111
    invoke-static {v3, v5, v13}, Lcom/apple/android/music/utils/ExtensionsKt;->b(LO0/i;Ljava/lang/String;Lz0/n;)LO0/i;

    .line 112
    .line 113
    .line 114
    move-result-object v3

    .line 115
    sget-object v5, LO0/c$a;->n:LO0/e$a;

    .line 116
    .line 117
    sget-object v7, LS/e;->e:LS/e$c;

    .line 118
    .line 119
    const/16 v8, 0x36

    .line 120
    .line 121
    invoke-static {v7, v5, v13, v8}, LS/x;->a(LS/e$m;LO0/e$a;Lz0/n;I)LS/z;

    .line 122
    .line 123
    .line 124
    move-result-object v5

    .line 125
    iget-wide v9, v13, Lz0/q;->T:J

    .line 126
    .line 127
    invoke-static {v9, v10}, Ljava/lang/Long;->hashCode(J)I

    .line 128
    .line 129
    .line 130
    move-result v7

    .line 131
    invoke-virtual {v13}, Lz0/q;->T()Lz0/J0;

    .line 132
    .line 133
    .line 134
    move-result-object v9

    .line 135
    invoke-static {v3, v13}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 136
    .line 137
    .line 138
    move-result-object v3

    .line 139
    sget-object v10, Lo1/g;->I:Lo1/g$a;

    .line 140
    .line 141
    invoke-virtual {v10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 142
    .line 143
    .line 144
    sget-object v10, Lo1/g$a;->b:Lo1/E$a;

    .line 145
    .line 146
    invoke-virtual {v13}, Lz0/q;->G()V

    .line 147
    .line 148
    .line 149
    iget-boolean v11, v13, Lz0/q;->S:Z

    .line 150
    .line 151
    if-eqz v11, :cond_8

    .line 152
    .line 153
    invoke-virtual {v13, v10}, Lz0/q;->H(Loi/a;)V

    .line 154
    .line 155
    .line 156
    goto :goto_6

    .line 157
    :cond_8
    invoke-virtual {v13}, Lz0/q;->r()V

    .line 158
    .line 159
    .line 160
    :goto_6
    sget-object v10, Lo1/g$a;->f:Lo1/g$a$c;

    .line 161
    .line 162
    invoke-static {v5, v10, v13}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 163
    .line 164
    .line 165
    sget-object v5, Lo1/g$a;->e:Lo1/g$a$e;

    .line 166
    .line 167
    invoke-static {v9, v5, v13}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 168
    .line 169
    .line 170
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 171
    .line 172
    .line 173
    move-result-object v5

    .line 174
    sget-object v7, Lo1/g$a;->g:Lo1/g$a$b;

    .line 175
    .line 176
    invoke-static {v13, v5, v7}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 177
    .line 178
    .line 179
    sget-object v5, Lo1/g$a;->h:Lo1/g$a$a;

    .line 180
    .line 181
    invoke-static {v13, v5}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 182
    .line 183
    .line 184
    sget-object v5, Lo1/g$a;->d:Lo1/g$a$d;

    .line 185
    .line 186
    invoke-static {v3, v5, v13}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 187
    .line 188
    .line 189
    sget-object v3, LO0/i$a;->a:LO0/i$a;

    .line 190
    .line 191
    const-string v5, "concert_hub_empty_state_icon"

    .line 192
    .line 193
    invoke-static {v3, v5, v13}, Lcom/apple/android/music/utils/ExtensionsKt;->b(LO0/i;Ljava/lang/String;Lz0/n;)LO0/i;

    .line 194
    .line 195
    .line 196
    move-result-object v7

    .line 197
    const v5, 0x7f0804f9

    .line 198
    .line 199
    .line 200
    invoke-static {v5, v13, v8}, Lu1/f;->b(ILz0/n;I)Lb1/d;

    .line 201
    .line 202
    .line 203
    move-result-object v5

    .line 204
    sget-object v8, LRb/n;->d:Lz0/E1;

    .line 205
    .line 206
    invoke-virtual {v13, v8}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 207
    .line 208
    .line 209
    move-result-object v9

    .line 210
    check-cast v9, Lbc/a;

    .line 211
    .line 212
    iget-wide v9, v9, Lbc/a;->A:J

    .line 213
    .line 214
    const/4 v12, 0x0

    .line 215
    move v11, v6

    .line 216
    const/4 v6, 0x0

    .line 217
    move/from16 v16, v11

    .line 218
    .line 219
    const/16 v11, 0x30

    .line 220
    .line 221
    move-object/from16 v34, v13

    .line 222
    .line 223
    move-object v13, v8

    .line 224
    move-wide v8, v9

    .line 225
    move-object/from16 v10, v34

    .line 226
    .line 227
    invoke-static/range {v5 .. v12}, Lw0/R1;->c(Lb1/d;Ljava/lang/String;LO0/i;JLz0/n;II)V

    .line 228
    .line 229
    .line 230
    sget v18, Lk8/s0;->a:F

    .line 231
    .line 232
    const/16 v19, 0x0

    .line 233
    .line 234
    const/16 v20, 0x0

    .line 235
    .line 236
    const/16 v17, 0x0

    .line 237
    .line 238
    const/16 v21, 0xd

    .line 239
    .line 240
    move-object/from16 v16, v3

    .line 241
    .line 242
    invoke-static/range {v16 .. v21}, LS/O0;->j(LO0/i;FFFFI)LO0/i;

    .line 243
    .line 244
    .line 245
    move-result-object v3

    .line 246
    const-string v5, "concert_hub_empty_state_title"

    .line 247
    .line 248
    invoke-static {v3, v5, v10}, Lcom/apple/android/music/utils/ExtensionsKt;->b(LO0/i;Ljava/lang/String;Lz0/n;)LO0/i;

    .line 249
    .line 250
    .line 251
    move-result-object v6

    .line 252
    const v3, 0x7f140789

    .line 253
    .line 254
    .line 255
    invoke-static {v10, v3}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 256
    .line 257
    .line 258
    move-result-object v5

    .line 259
    invoke-virtual {v10, v13}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 260
    .line 261
    .line 262
    move-result-object v3

    .line 263
    check-cast v3, Lbc/a;

    .line 264
    .line 265
    iget-wide v7, v3, Lbc/a;->z:J

    .line 266
    .line 267
    sget-object v3, LRb/n;->e:Lz0/E1;

    .line 268
    .line 269
    invoke-virtual {v10, v3}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 270
    .line 271
    .line 272
    move-result-object v9

    .line 273
    check-cast v9, Lbc/g;

    .line 274
    .line 275
    iget-object v9, v9, Lbc/g;->i:Lg8/a;

    .line 276
    .line 277
    invoke-virtual {v9, v10}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 278
    .line 279
    .line 280
    move-result-object v25

    .line 281
    const/16 v24, 0x0

    .line 282
    .line 283
    const/16 v27, 0x0

    .line 284
    .line 285
    move-object/from16 v26, v10

    .line 286
    .line 287
    const-wide/16 v9, 0x0

    .line 288
    .line 289
    const/4 v11, 0x0

    .line 290
    const/4 v12, 0x0

    .line 291
    move-object/from16 v17, v13

    .line 292
    .line 293
    const/4 v13, 0x0

    .line 294
    move/from16 v18, v14

    .line 295
    .line 296
    move-object/from16 v19, v15

    .line 297
    .line 298
    const-wide/16 v14, 0x0

    .line 299
    .line 300
    move-object/from16 v20, v16

    .line 301
    .line 302
    const/16 v16, 0x0

    .line 303
    .line 304
    move-object/from16 v21, v17

    .line 305
    .line 306
    const/16 v17, 0x0

    .line 307
    .line 308
    move/from16 v22, v18

    .line 309
    .line 310
    move-object/from16 v23, v19

    .line 311
    .line 312
    const-wide/16 v18, 0x0

    .line 313
    .line 314
    move-object/from16 v28, v20

    .line 315
    .line 316
    const/16 v20, 0x0

    .line 317
    .line 318
    move-object/from16 v29, v21

    .line 319
    .line 320
    const/16 v21, 0x0

    .line 321
    .line 322
    move/from16 v30, v22

    .line 323
    .line 324
    const/16 v22, 0x0

    .line 325
    .line 326
    move-object/from16 v31, v23

    .line 327
    .line 328
    const/16 v23, 0x0

    .line 329
    .line 330
    move-object/from16 v32, v28

    .line 331
    .line 332
    const/16 v28, 0x0

    .line 333
    .line 334
    move-object/from16 v33, v29

    .line 335
    .line 336
    const v29, 0x1fff8

    .line 337
    .line 338
    .line 339
    move/from16 p2, v4

    .line 340
    .line 341
    move-object/from16 v4, v31

    .line 342
    .line 343
    move-object/from16 v0, v32

    .line 344
    .line 345
    move-object/from16 v1, v33

    .line 346
    .line 347
    invoke-static/range {v5 .. v29}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 348
    .line 349
    .line 350
    move-object/from16 v10, v26

    .line 351
    .line 352
    const/4 v5, 0x0

    .line 353
    if-nez v4, :cond_9

    .line 354
    .line 355
    const v6, -0x1d927b2a

    .line 356
    .line 357
    .line 358
    const v7, 0x7f1404a2

    .line 359
    .line 360
    .line 361
    invoke-static {v10, v6, v7, v10, v5}, LI/W;->c(Lz0/q;IILz0/q;Z)Ljava/lang/String;

    .line 362
    .line 363
    .line 364
    move-result-object v6

    .line 365
    goto :goto_7

    .line 366
    :cond_9
    const v6, -0x1d910749

    .line 367
    .line 368
    .line 369
    const v7, 0x7f1404a1

    .line 370
    .line 371
    .line 372
    invoke-static {v10, v6, v7, v10, v5}, LI/W;->c(Lz0/q;IILz0/q;Z)Ljava/lang/String;

    .line 373
    .line 374
    .line 375
    move-result-object v6

    .line 376
    :goto_7
    const-string v7, "concert_hub_empty_state_description"

    .line 377
    .line 378
    invoke-static {v0, v7, v10}, Lcom/apple/android/music/utils/ExtensionsKt;->b(LO0/i;Ljava/lang/String;Lz0/n;)LO0/i;

    .line 379
    .line 380
    .line 381
    move-result-object v7

    .line 382
    invoke-virtual {v10, v1}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 383
    .line 384
    .line 385
    move-result-object v8

    .line 386
    check-cast v8, Lbc/a;

    .line 387
    .line 388
    iget-wide v8, v8, Lbc/a;->A:J

    .line 389
    .line 390
    invoke-virtual {v10, v3}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 391
    .line 392
    .line 393
    move-result-object v3

    .line 394
    check-cast v3, Lbc/g;

    .line 395
    .line 396
    iget-object v3, v3, Lbc/g;->t:Lg8/a;

    .line 397
    .line 398
    invoke-virtual {v3, v10}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 399
    .line 400
    .line 401
    move-result-object v25

    .line 402
    new-instance v3, LK1/h;

    .line 403
    .line 404
    const/4 v11, 0x3

    .line 405
    invoke-direct {v3, v11}, LK1/h;-><init>(I)V

    .line 406
    .line 407
    .line 408
    const/16 v24, 0x0

    .line 409
    .line 410
    const/16 v27, 0x0

    .line 411
    .line 412
    move v11, v5

    .line 413
    move-object v5, v6

    .line 414
    move-object v6, v7

    .line 415
    move-wide v7, v8

    .line 416
    move-object/from16 v26, v10

    .line 417
    .line 418
    const-wide/16 v9, 0x0

    .line 419
    .line 420
    move v12, v11

    .line 421
    const/4 v11, 0x0

    .line 422
    move v13, v12

    .line 423
    const/4 v12, 0x0

    .line 424
    move v14, v13

    .line 425
    const/4 v13, 0x0

    .line 426
    move/from16 v16, v14

    .line 427
    .line 428
    const-wide/16 v14, 0x0

    .line 429
    .line 430
    move/from16 v17, v16

    .line 431
    .line 432
    const/16 v16, 0x0

    .line 433
    .line 434
    const-wide/16 v18, 0x0

    .line 435
    .line 436
    const/16 v20, 0x0

    .line 437
    .line 438
    const/16 v21, 0x0

    .line 439
    .line 440
    const/16 v22, 0x0

    .line 441
    .line 442
    const/16 v23, 0x0

    .line 443
    .line 444
    const/16 v28, 0x0

    .line 445
    .line 446
    const v29, 0x1fbf8

    .line 447
    .line 448
    .line 449
    move/from16 v34, v17

    .line 450
    .line 451
    move-object/from16 v17, v3

    .line 452
    .line 453
    move/from16 v3, v34

    .line 454
    .line 455
    invoke-static/range {v5 .. v29}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 456
    .line 457
    .line 458
    move-object/from16 v10, v26

    .line 459
    .line 460
    const v5, 0x6224d63b

    .line 461
    .line 462
    .line 463
    invoke-virtual {v10, v5}, Lz0/q;->P(I)V

    .line 464
    .line 465
    .line 466
    if-eqz v4, :cond_d

    .line 467
    .line 468
    sget v18, Lk8/s0;->b:F

    .line 469
    .line 470
    const/16 v19, 0x0

    .line 471
    .line 472
    const/16 v20, 0x0

    .line 473
    .line 474
    const/16 v17, 0x0

    .line 475
    .line 476
    const/16 v21, 0xd

    .line 477
    .line 478
    move-object/from16 v16, v0

    .line 479
    .line 480
    invoke-static/range {v16 .. v21}, LS/O0;->j(LO0/i;FFFFI)LO0/i;

    .line 481
    .line 482
    .line 483
    move-result-object v0

    .line 484
    const-string v5, "concert_hub_remove_filters_button"

    .line 485
    .line 486
    invoke-static {v0, v5, v10}, Lcom/apple/android/music/utils/ExtensionsKt;->b(LO0/i;Ljava/lang/String;Lz0/n;)LO0/i;

    .line 487
    .line 488
    .line 489
    move-result-object v0

    .line 490
    sget-object v5, Lw0/C;->a:LS/T0;

    .line 491
    .line 492
    invoke-virtual {v10, v1}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 493
    .line 494
    .line 495
    move-result-object v1

    .line 496
    check-cast v1, Lbc/a;

    .line 497
    .line 498
    iget-wide v5, v1, Lbc/a;->x:J

    .line 499
    .line 500
    move-object/from16 v26, v10

    .line 501
    .line 502
    const-wide/16 v9, 0x0

    .line 503
    .line 504
    const-wide/16 v11, 0x0

    .line 505
    .line 506
    const-wide/16 v7, 0x0

    .line 507
    .line 508
    const/16 v14, 0xe

    .line 509
    .line 510
    move-object/from16 v13, v26

    .line 511
    .line 512
    invoke-static/range {v5 .. v14}, Lw0/C;->a(JJJJLz0/n;I)Lw0/B;

    .line 513
    .line 514
    .line 515
    move-result-object v9

    .line 516
    move-object v10, v13

    .line 517
    const v1, 0x6224f792

    .line 518
    .line 519
    .line 520
    invoke-virtual {v10, v1}, Lz0/q;->P(I)V

    .line 521
    .line 522
    .line 523
    and-int/lit8 v1, p2, 0x70

    .line 524
    .line 525
    const/16 v5, 0x20

    .line 526
    .line 527
    if-ne v1, v5, :cond_a

    .line 528
    .line 529
    const/4 v6, 0x1

    .line 530
    goto :goto_8

    .line 531
    :cond_a
    move v6, v3

    .line 532
    :goto_8
    invoke-virtual {v10}, Lz0/q;->A()Ljava/lang/Object;

    .line 533
    .line 534
    .line 535
    move-result-object v1

    .line 536
    if-nez v6, :cond_b

    .line 537
    .line 538
    sget-object v5, Lz0/n$a;->a:Lz0/n$a$a;

    .line 539
    .line 540
    if-ne v1, v5, :cond_c

    .line 541
    .line 542
    :cond_b
    new-instance v1, LN5/Y;

    .line 543
    .line 544
    const/4 v5, 0x7

    .line 545
    invoke-direct {v1, v4, v5}, LN5/Y;-><init>(Ljava/lang/Object;I)V

    .line 546
    .line 547
    .line 548
    invoke-virtual {v10, v1}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 549
    .line 550
    .line 551
    :cond_c
    move-object v5, v1

    .line 552
    check-cast v5, Loi/a;

    .line 553
    .line 554
    invoke-virtual {v10, v3}, Lz0/q;->Y(Z)V

    .line 555
    .line 556
    .line 557
    sget-object v14, Lk8/l;->a:LH0/h;

    .line 558
    .line 559
    const/4 v12, 0x0

    .line 560
    const/4 v13, 0x0

    .line 561
    const/4 v7, 0x0

    .line 562
    const/4 v8, 0x0

    .line 563
    move-object/from16 v26, v10

    .line 564
    .line 565
    const/4 v10, 0x0

    .line 566
    const/4 v11, 0x0

    .line 567
    const/high16 v16, 0x30000000

    .line 568
    .line 569
    const/16 v17, 0x1ec

    .line 570
    .line 571
    move-object v6, v0

    .line 572
    move-object/from16 v15, v26

    .line 573
    .line 574
    invoke-static/range {v5 .. v17}, Lw0/L;->a(Loi/a;LO0/i;ZLV0/f0;Lw0/B;Lw0/F;LK/M;LS/T0;LQ/k;Loi/q;Lz0/n;II)V

    .line 575
    .line 576
    .line 577
    move-object v10, v15

    .line 578
    :cond_d
    invoke-virtual {v10, v3}, Lz0/q;->Y(Z)V

    .line 579
    .line 580
    .line 581
    const/4 v11, 0x1

    .line 582
    invoke-virtual {v10, v11}, Lz0/q;->Y(Z)V

    .line 583
    .line 584
    .line 585
    :goto_9
    invoke-virtual {v10}, Lz0/q;->a0()Lz0/S0;

    .line 586
    .line 587
    .line 588
    move-result-object v0

    .line 589
    if-eqz v0, :cond_e

    .line 590
    .line 591
    new-instance v1, Lk8/q0;

    .line 592
    .line 593
    move-object/from16 v3, p0

    .line 594
    .line 595
    move/from16 v5, p3

    .line 596
    .line 597
    invoke-direct {v1, v3, v4, v5, v2}, Lk8/q0;-><init>(LO0/i;Loi/a;II)V

    .line 598
    .line 599
    .line 600
    iput-object v1, v0, Lz0/S0;->d:Loi/p;

    .line 601
    .line 602
    :cond_e
    return-void
.end method
