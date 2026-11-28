.class public final Ls7/J;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(LO0/i;LK6/b;Lz0/n;I)V
    .locals 42

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move/from16 v2, p3

    .line 6
    .line 7
    const-string v4, " "

    .line 8
    .line 9
    const-string v5, "modifier"

    .line 10
    .line 11
    invoke-static {v0, v5}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    const v5, -0x1fc0f15d

    .line 15
    .line 16
    .line 17
    move-object/from16 v6, p2

    .line 18
    .line 19
    invoke-interface {v6, v5}, Lz0/n;->i(I)Lz0/q;

    .line 20
    .line 21
    .line 22
    move-result-object v5

    .line 23
    invoke-virtual {v5, v0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 24
    .line 25
    .line 26
    move-result v6

    .line 27
    const/4 v7, 0x4

    .line 28
    if-eqz v6, :cond_0

    .line 29
    .line 30
    move v6, v7

    .line 31
    goto :goto_0

    .line 32
    :cond_0
    const/4 v6, 0x2

    .line 33
    :goto_0
    or-int/2addr v6, v2

    .line 34
    invoke-virtual {v5, v1}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 35
    .line 36
    .line 37
    move-result v8

    .line 38
    const/16 v9, 0x10

    .line 39
    .line 40
    if-eqz v8, :cond_1

    .line 41
    .line 42
    const/16 v8, 0x20

    .line 43
    .line 44
    goto :goto_1

    .line 45
    :cond_1
    move v8, v9

    .line 46
    :goto_1
    or-int/2addr v6, v8

    .line 47
    and-int/lit8 v6, v6, 0x13

    .line 48
    .line 49
    const/16 v8, 0x12

    .line 50
    .line 51
    if-ne v6, v8, :cond_3

    .line 52
    .line 53
    invoke-virtual {v5}, Lz0/q;->j()Z

    .line 54
    .line 55
    .line 56
    move-result v6

    .line 57
    if-nez v6, :cond_2

    .line 58
    .line 59
    goto :goto_2

    .line 60
    :cond_2
    invoke-virtual {v5}, Lz0/q;->I()V

    .line 61
    .line 62
    .line 63
    const/4 v3, 0x1

    .line 64
    goto/16 :goto_6

    .line 65
    .line 66
    :cond_3
    :goto_2
    new-instance v6, Lb0/L0;

    .line 67
    .line 68
    new-instance v10, Lz1/A;

    .line 69
    .line 70
    invoke-static {v5}, Lcom/apple/android/music/utils/ExtensionsKt;->g(Lz0/n;)J

    .line 71
    .line 72
    .line 73
    move-result-wide v12

    .line 74
    invoke-static {v5}, Lcom/apple/android/music/utils/ExtensionsKt;->g(Lz0/n;)J

    .line 75
    .line 76
    .line 77
    move-result-wide v14

    .line 78
    const/4 v11, 0x4

    .line 79
    invoke-direct/range {v10 .. v15}, Lz1/A;-><init>(IJJ)V

    .line 80
    .line 81
    .line 82
    sget-object v8, Ls7/f;->a:LH0/h;

    .line 83
    .line 84
    invoke-direct {v6, v10, v8}, Lb0/L0;-><init>(Lz1/A;LH0/h;)V

    .line 85
    .line 86
    .line 87
    new-instance v8, Lkotlin/Pair;

    .line 88
    .line 89
    const-string v10, "icon2"

    .line 90
    .line 91
    invoke-direct {v8, v10, v6}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 92
    .line 93
    .line 94
    invoke-static {v8}, Lbi/G;->o(Lkotlin/Pair;)Ljava/util/Map;

    .line 95
    .line 96
    .line 97
    move-result-object v21

    .line 98
    const v6, 0x764f713e

    .line 99
    .line 100
    .line 101
    invoke-virtual {v5, v6}, Lz0/q;->P(I)V

    .line 102
    .line 103
    .line 104
    new-instance v6, Lz1/c$b;

    .line 105
    .line 106
    invoke-direct {v6}, Lz1/c$b;-><init>()V

    .line 107
    .line 108
    .line 109
    iget-object v8, v1, LK6/b;->a:Ljava/lang/String;

    .line 110
    .line 111
    invoke-virtual {v6, v8}, Lz1/c$b;->b(Ljava/lang/CharSequence;)V

    .line 112
    .line 113
    .line 114
    const v8, 0x764f7e6b

    .line 115
    .line 116
    .line 117
    invoke-virtual {v5, v8}, Lz0/q;->P(I)V

    .line 118
    .line 119
    .line 120
    iget-object v8, v1, LK6/b;->c:Ljava/lang/String;

    .line 121
    .line 122
    if-nez v8, :cond_4

    .line 123
    .line 124
    goto :goto_3

    .line 125
    :cond_4
    new-instance v11, Lz1/o$b;

    .line 126
    .line 127
    new-instance v12, Lz1/S;

    .line 128
    .line 129
    new-instance v22, Lz1/L;

    .line 130
    .line 131
    sget-object v13, LRb/n;->d:Lz0/E1;

    .line 132
    .line 133
    invoke-virtual {v5, v13}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 134
    .line 135
    .line 136
    move-result-object v13

    .line 137
    check-cast v13, Lbc/a;

    .line 138
    .line 139
    iget-wide v13, v13, Lbc/a;->l:J

    .line 140
    .line 141
    const/16 v39, 0x0

    .line 142
    .line 143
    const/16 v40, 0x0

    .line 144
    .line 145
    const-wide/16 v25, 0x0

    .line 146
    .line 147
    const/16 v27, 0x0

    .line 148
    .line 149
    const/16 v28, 0x0

    .line 150
    .line 151
    const/16 v29, 0x0

    .line 152
    .line 153
    const/16 v30, 0x0

    .line 154
    .line 155
    const/16 v31, 0x0

    .line 156
    .line 157
    const-wide/16 v32, 0x0

    .line 158
    .line 159
    const/16 v34, 0x0

    .line 160
    .line 161
    const/16 v35, 0x0

    .line 162
    .line 163
    const/16 v36, 0x0

    .line 164
    .line 165
    const-wide/16 v37, 0x0

    .line 166
    .line 167
    const v41, 0xfffe

    .line 168
    .line 169
    .line 170
    move-wide/from16 v23, v13

    .line 171
    .line 172
    invoke-direct/range {v22 .. v41}, Lz1/L;-><init>(JJLD1/p;LD1/n;LD1/o;LD1/f;Ljava/lang/String;JLK1/a;LK1/l;LG1/c;JLK1/i;LV0/e0;I)V

    .line 173
    .line 174
    .line 175
    move-object/from16 v13, v22

    .line 176
    .line 177
    const/16 v14, 0xe

    .line 178
    .line 179
    invoke-direct {v12, v13, v14}, Lz1/S;-><init>(Lz1/L;I)V

    .line 180
    .line 181
    .line 182
    invoke-direct {v11, v8, v12, v7}, Lz1/o$b;-><init>(Ljava/lang/String;Lz1/S;I)V

    .line 183
    .line 184
    .line 185
    invoke-virtual {v6, v11}, Lz1/c$b;->g(Lz1/o;)I

    .line 186
    .line 187
    .line 188
    move-result v7

    .line 189
    :try_start_0
    invoke-virtual {v6, v4}, Lz1/c$b;->c(Ljava/lang/String;)V

    .line 190
    .line 191
    .line 192
    iget-object v8, v1, LK6/b;->b:Ljava/lang/String;

    .line 193
    .line 194
    invoke-virtual {v6, v8}, Lz1/c$b;->b(Ljava/lang/CharSequence;)V

    .line 195
    .line 196
    .line 197
    invoke-virtual {v6, v4}, Lz1/c$b;->c(Ljava/lang/String;)V

    .line 198
    .line 199
    .line 200
    invoke-static {v6, v10}, Lb0/M0;->a(Lz1/c$b;Ljava/lang/String;)V

    .line 201
    .line 202
    .line 203
    sget-object v4, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 204
    .line 205
    invoke-virtual {v6, v7}, Lz1/c$b;->f(I)V

    .line 206
    .line 207
    .line 208
    :goto_3
    const/4 v4, 0x0

    .line 209
    invoke-virtual {v5, v4}, Lz0/q;->Y(Z)V

    .line 210
    .line 211
    .line 212
    invoke-virtual {v6}, Lz1/c$b;->i()Lz1/c;

    .line 213
    .line 214
    .line 215
    move-result-object v6

    .line 216
    invoke-virtual {v5, v4}, Lz0/q;->Y(Z)V

    .line 217
    .line 218
    .line 219
    invoke-static {v0}, Lcom/apple/android/music/utils/ExtensionsKt;->u(LO0/i;)LO0/i;

    .line 220
    .line 221
    .line 222
    move-result-object v7

    .line 223
    sget-object v8, LS/e;->c:LS/e$l;

    .line 224
    .line 225
    sget-object v10, LO0/c$a;->m:LO0/e$a;

    .line 226
    .line 227
    invoke-static {v8, v10, v5, v4}, LS/x;->a(LS/e$m;LO0/e$a;Lz0/n;I)LS/z;

    .line 228
    .line 229
    .line 230
    move-result-object v8

    .line 231
    iget-wide v10, v5, Lz0/q;->T:J

    .line 232
    .line 233
    invoke-static {v10, v11}, Ljava/lang/Long;->hashCode(J)I

    .line 234
    .line 235
    .line 236
    move-result v10

    .line 237
    invoke-virtual {v5}, Lz0/q;->T()Lz0/J0;

    .line 238
    .line 239
    .line 240
    move-result-object v11

    .line 241
    invoke-static {v7, v5}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 242
    .line 243
    .line 244
    move-result-object v7

    .line 245
    sget-object v12, Lo1/g;->I:Lo1/g$a;

    .line 246
    .line 247
    invoke-virtual {v12}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 248
    .line 249
    .line 250
    sget-object v12, Lo1/g$a;->b:Lo1/E$a;

    .line 251
    .line 252
    invoke-virtual {v5}, Lz0/q;->G()V

    .line 253
    .line 254
    .line 255
    iget-boolean v13, v5, Lz0/q;->S:Z

    .line 256
    .line 257
    if-eqz v13, :cond_5

    .line 258
    .line 259
    invoke-virtual {v5, v12}, Lz0/q;->H(Loi/a;)V

    .line 260
    .line 261
    .line 262
    goto :goto_4

    .line 263
    :cond_5
    invoke-virtual {v5}, Lz0/q;->r()V

    .line 264
    .line 265
    .line 266
    :goto_4
    sget-object v13, Lo1/g$a;->f:Lo1/g$a$c;

    .line 267
    .line 268
    invoke-static {v8, v13, v5}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 269
    .line 270
    .line 271
    sget-object v8, Lo1/g$a;->e:Lo1/g$a$e;

    .line 272
    .line 273
    invoke-static {v11, v8, v5}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 274
    .line 275
    .line 276
    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 277
    .line 278
    .line 279
    move-result-object v10

    .line 280
    sget-object v11, Lo1/g$a;->g:Lo1/g$a$b;

    .line 281
    .line 282
    invoke-static {v5, v10, v11}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 283
    .line 284
    .line 285
    sget-object v10, Lo1/g$a;->h:Lo1/g$a$a;

    .line 286
    .line 287
    invoke-static {v5, v10}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 288
    .line 289
    .line 290
    sget-object v14, Lo1/g$a;->d:Lo1/g$a$d;

    .line 291
    .line 292
    invoke-static {v7, v14, v5}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 293
    .line 294
    .line 295
    sget-object v7, LO0/i$a;->a:LO0/i$a;

    .line 296
    .line 297
    const/high16 v15, 0x3f800000    # 1.0f

    .line 298
    .line 299
    invoke-static {v7, v15}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 300
    .line 301
    .line 302
    move-result-object v7

    .line 303
    sget-object v15, LRb/n;->d:Lz0/E1;

    .line 304
    .line 305
    invoke-virtual {v5, v15}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 306
    .line 307
    .line 308
    move-result-object v16

    .line 309
    move-object/from16 v3, v16

    .line 310
    .line 311
    check-cast v3, Lbc/a;

    .line 312
    .line 313
    move-object/from16 v24, v5

    .line 314
    .line 315
    iget-wide v4, v3, Lbc/a;->w:J

    .line 316
    .line 317
    const/16 v3, 0xa

    .line 318
    .line 319
    int-to-float v3, v3

    .line 320
    invoke-static {v3}, La0/h;->a(F)La0/g;

    .line 321
    .line 322
    .line 323
    move-result-object v3

    .line 324
    invoke-static {v7, v4, v5, v3}, LK/w;->b(LO0/i;JLV0/f0;)LO0/i;

    .line 325
    .line 326
    .line 327
    move-result-object v3

    .line 328
    const/16 v4, 0xc

    .line 329
    .line 330
    int-to-float v4, v4

    .line 331
    int-to-float v5, v9

    .line 332
    invoke-static {v3, v5, v4}, LS/O0;->g(LO0/i;FF)LO0/i;

    .line 333
    .line 334
    .line 335
    move-result-object v3

    .line 336
    sget-object v4, LO0/c$a;->a:LO0/e;

    .line 337
    .line 338
    const/4 v5, 0x0

    .line 339
    invoke-static {v4, v5}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 340
    .line 341
    .line 342
    move-result-object v4

    .line 343
    move-object/from16 p2, v6

    .line 344
    .line 345
    move-object/from16 v5, v24

    .line 346
    .line 347
    iget-wide v6, v5, Lz0/q;->T:J

    .line 348
    .line 349
    invoke-static {v6, v7}, Ljava/lang/Long;->hashCode(J)I

    .line 350
    .line 351
    .line 352
    move-result v6

    .line 353
    invoke-virtual {v5}, Lz0/q;->T()Lz0/J0;

    .line 354
    .line 355
    .line 356
    move-result-object v7

    .line 357
    invoke-static {v3, v5}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 358
    .line 359
    .line 360
    move-result-object v3

    .line 361
    invoke-virtual {v5}, Lz0/q;->G()V

    .line 362
    .line 363
    .line 364
    iget-boolean v9, v5, Lz0/q;->S:Z

    .line 365
    .line 366
    if-eqz v9, :cond_6

    .line 367
    .line 368
    invoke-virtual {v5, v12}, Lz0/q;->H(Loi/a;)V

    .line 369
    .line 370
    .line 371
    goto :goto_5

    .line 372
    :cond_6
    invoke-virtual {v5}, Lz0/q;->r()V

    .line 373
    .line 374
    .line 375
    :goto_5
    invoke-static {v4, v13, v5}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 376
    .line 377
    .line 378
    invoke-static {v7, v8, v5}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 379
    .line 380
    .line 381
    invoke-static {v6, v5, v11, v5, v10}, LJ3/x;->f(ILz0/q;Lo1/g$a$b;Lz0/q;Lo1/g$a$a;)V

    .line 382
    .line 383
    .line 384
    invoke-static {v3, v14, v5}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 385
    .line 386
    .line 387
    sget-object v3, LRb/n;->e:Lz0/E1;

    .line 388
    .line 389
    invoke-virtual {v5, v3}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 390
    .line 391
    .line 392
    move-result-object v3

    .line 393
    check-cast v3, Lbc/g;

    .line 394
    .line 395
    iget-object v3, v3, Lbc/g;->t:Lg8/a;

    .line 396
    .line 397
    invoke-virtual {v3, v5}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 398
    .line 399
    .line 400
    move-result-object v23

    .line 401
    invoke-virtual {v5, v15}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 402
    .line 403
    .line 404
    move-result-object v3

    .line 405
    check-cast v3, Lbc/a;

    .line 406
    .line 407
    iget-wide v8, v3, Lbc/a;->B:J

    .line 408
    .line 409
    const/16 v22, 0x0

    .line 410
    .line 411
    const/16 v25, 0x0

    .line 412
    .line 413
    const/4 v7, 0x0

    .line 414
    const-wide/16 v10, 0x0

    .line 415
    .line 416
    const-wide/16 v12, 0x0

    .line 417
    .line 418
    const/4 v14, 0x0

    .line 419
    const-wide/16 v15, 0x0

    .line 420
    .line 421
    const/16 v17, 0x0

    .line 422
    .line 423
    const/16 v18, 0x0

    .line 424
    .line 425
    const/16 v19, 0x0

    .line 426
    .line 427
    const/16 v20, 0x0

    .line 428
    .line 429
    const/16 v26, 0x0

    .line 430
    .line 431
    const v27, 0x2fffa

    .line 432
    .line 433
    .line 434
    move-object/from16 v6, p2

    .line 435
    .line 436
    move-object/from16 v24, v5

    .line 437
    .line 438
    invoke-static/range {v6 .. v27}, Lw0/S5;->c(Lz1/c;LO0/i;JJJLK1/h;JIZIILjava/util/Map;Loi/l;Lz1/X;Lz0/n;III)V

    .line 439
    .line 440
    .line 441
    const/4 v3, 0x1

    .line 442
    invoke-virtual {v5, v3}, Lz0/q;->Y(Z)V

    .line 443
    .line 444
    .line 445
    invoke-virtual {v5, v3}, Lz0/q;->Y(Z)V

    .line 446
    .line 447
    .line 448
    :goto_6
    invoke-virtual {v5}, Lz0/q;->a0()Lz0/S0;

    .line 449
    .line 450
    .line 451
    move-result-object v4

    .line 452
    if-eqz v4, :cond_7

    .line 453
    .line 454
    new-instance v5, Lcom/apple/android/music/player/l;

    .line 455
    .line 456
    invoke-direct {v5, v2, v3, v0, v1}, Lcom/apple/android/music/player/l;-><init>(IILjava/lang/Object;Ljava/lang/Object;)V

    .line 457
    .line 458
    .line 459
    iput-object v5, v4, Lz0/S0;->d:Loi/p;

    .line 460
    .line 461
    :cond_7
    return-void

    .line 462
    :catchall_0
    move-exception v0

    .line 463
    invoke-virtual {v6, v7}, Lz1/c$b;->f(I)V

    .line 464
    .line 465
    .line 466
    throw v0
.end method
