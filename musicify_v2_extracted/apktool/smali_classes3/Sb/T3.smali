.class public final LSb/T3;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(LO0/i;Ljava/lang/String;ZZLmh/w;Lz0/n;II)V
    .locals 28

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v2, p1

    .line 4
    .line 5
    move/from16 v0, p6

    .line 6
    .line 7
    const-string v3, "title"

    .line 8
    .line 9
    invoke-static {v2, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    const v3, 0xa91062f

    .line 13
    .line 14
    .line 15
    move-object/from16 v4, p5

    .line 16
    .line 17
    invoke-interface {v4, v3}, Lz0/n;->i(I)Lz0/q;

    .line 18
    .line 19
    .line 20
    move-result-object v8

    .line 21
    invoke-virtual {v8, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 22
    .line 23
    .line 24
    move-result v3

    .line 25
    if-eqz v3, :cond_0

    .line 26
    .line 27
    const/4 v3, 0x4

    .line 28
    goto :goto_0

    .line 29
    :cond_0
    const/4 v3, 0x2

    .line 30
    :goto_0
    or-int/2addr v3, v0

    .line 31
    invoke-virtual {v8, v2}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 32
    .line 33
    .line 34
    move-result v4

    .line 35
    if-eqz v4, :cond_1

    .line 36
    .line 37
    const/16 v4, 0x20

    .line 38
    .line 39
    goto :goto_1

    .line 40
    :cond_1
    const/16 v4, 0x10

    .line 41
    .line 42
    :goto_1
    or-int/2addr v3, v4

    .line 43
    and-int/lit8 v4, p7, 0x8

    .line 44
    .line 45
    if-eqz v4, :cond_3

    .line 46
    .line 47
    or-int/lit16 v3, v3, 0xc00

    .line 48
    .line 49
    :cond_2
    move/from16 v5, p3

    .line 50
    .line 51
    goto :goto_3

    .line 52
    :cond_3
    and-int/lit16 v5, v0, 0xc00

    .line 53
    .line 54
    if-nez v5, :cond_2

    .line 55
    .line 56
    move/from16 v5, p3

    .line 57
    .line 58
    invoke-virtual {v8, v5}, Lz0/q;->c(Z)Z

    .line 59
    .line 60
    .line 61
    move-result v6

    .line 62
    if-eqz v6, :cond_4

    .line 63
    .line 64
    const/16 v6, 0x800

    .line 65
    .line 66
    goto :goto_2

    .line 67
    :cond_4
    const/16 v6, 0x400

    .line 68
    .line 69
    :goto_2
    or-int/2addr v3, v6

    .line 70
    :goto_3
    and-int/lit8 v6, p7, 0x10

    .line 71
    .line 72
    if-eqz v6, :cond_5

    .line 73
    .line 74
    or-int/lit16 v3, v3, 0x6000

    .line 75
    .line 76
    move-object/from16 v7, p4

    .line 77
    .line 78
    goto :goto_5

    .line 79
    :cond_5
    move-object/from16 v7, p4

    .line 80
    .line 81
    invoke-virtual {v8, v7}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 82
    .line 83
    .line 84
    move-result v9

    .line 85
    if-eqz v9, :cond_6

    .line 86
    .line 87
    const/16 v9, 0x4000

    .line 88
    .line 89
    goto :goto_4

    .line 90
    :cond_6
    const/16 v9, 0x2000

    .line 91
    .line 92
    :goto_4
    or-int/2addr v3, v9

    .line 93
    :goto_5
    and-int/lit16 v9, v3, 0x2493

    .line 94
    .line 95
    const/16 v10, 0x2492

    .line 96
    .line 97
    if-ne v9, v10, :cond_8

    .line 98
    .line 99
    invoke-virtual {v8}, Lz0/q;->j()Z

    .line 100
    .line 101
    .line 102
    move-result v9

    .line 103
    if-nez v9, :cond_7

    .line 104
    .line 105
    goto :goto_6

    .line 106
    :cond_7
    invoke-virtual {v8}, Lz0/q;->I()V

    .line 107
    .line 108
    .line 109
    move v4, v5

    .line 110
    move-object v5, v7

    .line 111
    goto/16 :goto_c

    .line 112
    .line 113
    :cond_8
    :goto_6
    const/4 v9, 0x0

    .line 114
    if-eqz v4, :cond_9

    .line 115
    .line 116
    move/from16 v27, v9

    .line 117
    .line 118
    goto :goto_7

    .line 119
    :cond_9
    move/from16 v27, v5

    .line 120
    .line 121
    :goto_7
    if-eqz v6, :cond_a

    .line 122
    .line 123
    const/4 v4, 0x0

    .line 124
    goto :goto_8

    .line 125
    :cond_a
    move-object v4, v7

    .line 126
    :goto_8
    sget-object v5, LS/e;->c:LS/e$l;

    .line 127
    .line 128
    sget-object v6, LO0/c$a;->m:LO0/e$a;

    .line 129
    .line 130
    invoke-static {v5, v6, v8, v9}, LS/x;->a(LS/e$m;LO0/e$a;Lz0/n;I)LS/z;

    .line 131
    .line 132
    .line 133
    move-result-object v5

    .line 134
    iget-wide v6, v8, Lz0/q;->T:J

    .line 135
    .line 136
    invoke-static {v6, v7}, Ljava/lang/Long;->hashCode(J)I

    .line 137
    .line 138
    .line 139
    move-result v6

    .line 140
    invoke-virtual {v8}, Lz0/q;->T()Lz0/J0;

    .line 141
    .line 142
    .line 143
    move-result-object v7

    .line 144
    invoke-static {v1, v8}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 145
    .line 146
    .line 147
    move-result-object v10

    .line 148
    sget-object v11, Lo1/g;->I:Lo1/g$a;

    .line 149
    .line 150
    invoke-virtual {v11}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 151
    .line 152
    .line 153
    sget-object v11, Lo1/g$a;->b:Lo1/E$a;

    .line 154
    .line 155
    invoke-virtual {v8}, Lz0/q;->G()V

    .line 156
    .line 157
    .line 158
    iget-boolean v12, v8, Lz0/q;->S:Z

    .line 159
    .line 160
    if-eqz v12, :cond_b

    .line 161
    .line 162
    invoke-virtual {v8, v11}, Lz0/q;->H(Loi/a;)V

    .line 163
    .line 164
    .line 165
    goto :goto_9

    .line 166
    :cond_b
    invoke-virtual {v8}, Lz0/q;->r()V

    .line 167
    .line 168
    .line 169
    :goto_9
    sget-object v12, Lo1/g$a;->f:Lo1/g$a$c;

    .line 170
    .line 171
    invoke-static {v5, v12, v8}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 172
    .line 173
    .line 174
    sget-object v5, Lo1/g$a;->e:Lo1/g$a$e;

    .line 175
    .line 176
    invoke-static {v7, v5, v8}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 177
    .line 178
    .line 179
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 180
    .line 181
    .line 182
    move-result-object v6

    .line 183
    sget-object v7, Lo1/g$a;->g:Lo1/g$a$b;

    .line 184
    .line 185
    invoke-static {v8, v6, v7}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 186
    .line 187
    .line 188
    sget-object v6, Lo1/g$a;->h:Lo1/g$a$a;

    .line 189
    .line 190
    invoke-static {v8, v6}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 191
    .line 192
    .line 193
    sget-object v13, Lo1/g$a;->d:Lo1/g$a$d;

    .line 194
    .line 195
    invoke-static {v10, v13, v8}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 196
    .line 197
    .line 198
    const v10, 0x1a3a4969

    .line 199
    .line 200
    .line 201
    invoke-virtual {v8, v10}, Lz0/q;->P(I)V

    .line 202
    .line 203
    .line 204
    sget-object v14, LO0/i$a;->a:LO0/i$a;

    .line 205
    .line 206
    const v10, 0x3da5c4bc

    .line 207
    .line 208
    .line 209
    invoke-virtual {v8, v10}, Lz0/q;->P(I)V

    .line 210
    .line 211
    .line 212
    const v10, 0x7f070602

    .line 213
    .line 214
    .line 215
    invoke-static {v8, v10}, LE1/M;->f(Lz0/n;I)F

    .line 216
    .line 217
    .line 218
    move-result v16

    .line 219
    invoke-virtual {v8, v9}, Lz0/q;->Y(Z)V

    .line 220
    .line 221
    .line 222
    const v10, -0x411544a2

    .line 223
    .line 224
    .line 225
    invoke-virtual {v8, v10}, Lz0/q;->P(I)V

    .line 226
    .line 227
    .line 228
    const v10, 0x7f070601

    .line 229
    .line 230
    .line 231
    invoke-static {v8, v10}, LE1/M;->f(Lz0/n;I)F

    .line 232
    .line 233
    .line 234
    move-result v18

    .line 235
    invoke-virtual {v8, v9}, Lz0/q;->Y(Z)V

    .line 236
    .line 237
    .line 238
    const/4 v15, 0x0

    .line 239
    const/16 v17, 0x0

    .line 240
    .line 241
    const/16 v19, 0x5

    .line 242
    .line 243
    invoke-static/range {v14 .. v19}, LS/O0;->j(LO0/i;FFFFI)LO0/i;

    .line 244
    .line 245
    .line 246
    move-result-object v10

    .line 247
    const/high16 v15, 0x3f800000    # 1.0f

    .line 248
    .line 249
    invoke-static {v10, v15}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 250
    .line 251
    .line 252
    move-result-object v10

    .line 253
    invoke-static {v8}, LRb/I;->a(Lz0/n;)Z

    .line 254
    .line 255
    .line 256
    move-result v15

    .line 257
    if-nez v15, :cond_c

    .line 258
    .line 259
    goto :goto_a

    .line 260
    :cond_c
    sget v15, Lw0/k6;->a:F

    .line 261
    .line 262
    invoke-static {v10, v15}, LS/f1;->f(LO0/i;F)LO0/i;

    .line 263
    .line 264
    .line 265
    move-result-object v10

    .line 266
    :goto_a
    invoke-virtual {v8, v9}, Lz0/q;->Y(Z)V

    .line 267
    .line 268
    .line 269
    sget-object v15, LS/e;->g:LS/e$h;

    .line 270
    .line 271
    sget-object v9, LO0/c$a;->k:LO0/e$b;

    .line 272
    .line 273
    const/16 v0, 0x36

    .line 274
    .line 275
    invoke-static {v15, v9, v8, v0}, LS/Y0;->a(LS/e$e;LO0/e$b;Lz0/n;I)LS/a1;

    .line 276
    .line 277
    .line 278
    move-result-object v0

    .line 279
    iget-wide v1, v8, Lz0/q;->T:J

    .line 280
    .line 281
    invoke-static {v1, v2}, Ljava/lang/Long;->hashCode(J)I

    .line 282
    .line 283
    .line 284
    move-result v1

    .line 285
    invoke-virtual {v8}, Lz0/q;->T()Lz0/J0;

    .line 286
    .line 287
    .line 288
    move-result-object v2

    .line 289
    invoke-static {v10, v8}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 290
    .line 291
    .line 292
    move-result-object v9

    .line 293
    invoke-virtual {v8}, Lz0/q;->G()V

    .line 294
    .line 295
    .line 296
    iget-boolean v10, v8, Lz0/q;->S:Z

    .line 297
    .line 298
    if-eqz v10, :cond_d

    .line 299
    .line 300
    invoke-virtual {v8, v11}, Lz0/q;->H(Loi/a;)V

    .line 301
    .line 302
    .line 303
    goto :goto_b

    .line 304
    :cond_d
    invoke-virtual {v8}, Lz0/q;->r()V

    .line 305
    .line 306
    .line 307
    :goto_b
    invoke-static {v0, v12, v8}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 308
    .line 309
    .line 310
    invoke-static {v2, v5, v8}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 311
    .line 312
    .line 313
    invoke-static {v1, v8, v7, v8, v6}, LJ3/x;->f(ILz0/q;Lo1/g$a$b;Lz0/q;Lo1/g$a$a;)V

    .line 314
    .line 315
    .line 316
    invoke-static {v9, v13, v8}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 317
    .line 318
    .line 319
    const-string v0, "new_header"

    .line 320
    .line 321
    invoke-static {v14, v0, v8}, Lcom/apple/android/music/utils/ExtensionsKt;->b(LO0/i;Ljava/lang/String;Lz0/n;)LO0/i;

    .line 322
    .line 323
    .line 324
    move-result-object v0

    .line 325
    sget-object v1, LRb/n;->e:Lz0/E1;

    .line 326
    .line 327
    invoke-virtual {v8, v1}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 328
    .line 329
    .line 330
    move-result-object v1

    .line 331
    check-cast v1, Lbc/g;

    .line 332
    .line 333
    iget-object v1, v1, Lbc/g;->b:Lg8/a;

    .line 334
    .line 335
    invoke-virtual {v1, v8}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 336
    .line 337
    .line 338
    move-result-object v22

    .line 339
    sget-object v1, LRb/n;->d:Lz0/E1;

    .line 340
    .line 341
    invoke-virtual {v8, v1}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 342
    .line 343
    .line 344
    move-result-object v2

    .line 345
    check-cast v2, Lbc/a;

    .line 346
    .line 347
    iget-wide v5, v2, Lbc/a;->z:J

    .line 348
    .line 349
    shr-int/lit8 v2, v3, 0x3

    .line 350
    .line 351
    and-int/lit8 v24, v2, 0xe

    .line 352
    .line 353
    const/16 v20, 0x0

    .line 354
    .line 355
    const/16 v21, 0x0

    .line 356
    .line 357
    move-object v2, v4

    .line 358
    move-wide v4, v5

    .line 359
    const-wide/16 v6, 0x0

    .line 360
    .line 361
    move-object/from16 v23, v8

    .line 362
    .line 363
    const/4 v8, 0x0

    .line 364
    const/4 v9, 0x0

    .line 365
    const/4 v10, 0x0

    .line 366
    const-wide/16 v11, 0x0

    .line 367
    .line 368
    const/4 v13, 0x0

    .line 369
    const/4 v14, 0x0

    .line 370
    const-wide/16 v15, 0x0

    .line 371
    .line 372
    const/16 v17, 0x0

    .line 373
    .line 374
    const/16 v18, 0x0

    .line 375
    .line 376
    const/16 v19, 0x0

    .line 377
    .line 378
    const/16 v25, 0x0

    .line 379
    .line 380
    const v26, 0x1fff8

    .line 381
    .line 382
    .line 383
    move-object v3, v0

    .line 384
    move-object v0, v2

    .line 385
    move-object/from16 v2, p1

    .line 386
    .line 387
    invoke-static/range {v2 .. v26}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 388
    .line 389
    .line 390
    move-object/from16 v8, v23

    .line 391
    .line 392
    const v2, 0x1f064bad

    .line 393
    .line 394
    .line 395
    invoke-virtual {v8, v2}, Lz0/q;->P(I)V

    .line 396
    .line 397
    .line 398
    if-eqz v27, :cond_e

    .line 399
    .line 400
    sget-object v2, LRb/n;->b:Lz0/E1;

    .line 401
    .line 402
    invoke-virtual {v2, v0}, Lz0/E1;->b(Ljava/lang/Object;)Lz0/P0;

    .line 403
    .line 404
    .line 405
    move-result-object v2

    .line 406
    sget-object v3, LSb/i0;->a:LH0/h;

    .line 407
    .line 408
    const/16 v4, 0x38

    .line 409
    .line 410
    invoke-static {v2, v3, v8, v4}, Lz0/F;->a(Lz0/P0;Loi/p;Lz0/n;I)V

    .line 411
    .line 412
    .line 413
    :cond_e
    const/4 v2, 0x0

    .line 414
    invoke-virtual {v8, v2}, Lz0/q;->Y(Z)V

    .line 415
    .line 416
    .line 417
    const/4 v2, 0x1

    .line 418
    invoke-virtual {v8, v2}, Lz0/q;->Y(Z)V

    .line 419
    .line 420
    .line 421
    const v3, 0x1a3ab9d9

    .line 422
    .line 423
    .line 424
    invoke-virtual {v8, v3}, Lz0/q;->P(I)V

    .line 425
    .line 426
    .line 427
    if-eqz p2, :cond_f

    .line 428
    .line 429
    const v3, 0x7f0701f0

    .line 430
    .line 431
    .line 432
    invoke-static {v8, v3}, LE1/M;->f(Lz0/n;I)F

    .line 433
    .line 434
    .line 435
    move-result v5

    .line 436
    invoke-virtual {v8, v1}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 437
    .line 438
    .line 439
    move-result-object v1

    .line 440
    check-cast v1, Lbc/a;

    .line 441
    .line 442
    iget-wide v6, v1, Lbc/a;->I:J

    .line 443
    .line 444
    const/4 v10, 0x1

    .line 445
    const/4 v4, 0x0

    .line 446
    const/4 v9, 0x0

    .line 447
    invoke-static/range {v4 .. v10}, Lw0/C1;->a(LO0/i;FJLz0/n;II)V

    .line 448
    .line 449
    .line 450
    :cond_f
    const/4 v1, 0x0

    .line 451
    invoke-virtual {v8, v1}, Lz0/q;->Y(Z)V

    .line 452
    .line 453
    .line 454
    invoke-virtual {v8, v2}, Lz0/q;->Y(Z)V

    .line 455
    .line 456
    .line 457
    move-object v5, v0

    .line 458
    move/from16 v4, v27

    .line 459
    .line 460
    :goto_c
    invoke-virtual {v8}, Lz0/q;->a0()Lz0/S0;

    .line 461
    .line 462
    .line 463
    move-result-object v8

    .line 464
    if-eqz v8, :cond_10

    .line 465
    .line 466
    new-instance v0, LSb/S3;

    .line 467
    .line 468
    move-object/from16 v1, p0

    .line 469
    .line 470
    move-object/from16 v2, p1

    .line 471
    .line 472
    move/from16 v3, p2

    .line 473
    .line 474
    move/from16 v6, p6

    .line 475
    .line 476
    move/from16 v7, p7

    .line 477
    .line 478
    invoke-direct/range {v0 .. v7}, LSb/S3;-><init>(LO0/i;Ljava/lang/String;ZZLmh/w;II)V

    .line 479
    .line 480
    .line 481
    iput-object v0, v8, Lz0/S0;->d:Loi/p;

    .line 482
    .line 483
    :cond_10
    return-void
.end method
