.class public final Lw7/k;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(ZLz0/n;I)V
    .locals 37

    .line 1
    move/from16 v0, p0

    .line 2
    .line 3
    const v2, -0x771d0f5

    .line 4
    .line 5
    .line 6
    move-object/from16 v3, p1

    .line 7
    .line 8
    invoke-interface {v3, v2}, Lz0/n;->i(I)Lz0/q;

    .line 9
    .line 10
    .line 11
    move-result-object v2

    .line 12
    invoke-virtual {v2, v0}, Lz0/q;->c(Z)Z

    .line 13
    .line 14
    .line 15
    move-result v3

    .line 16
    const/4 v4, 0x2

    .line 17
    if-eqz v3, :cond_0

    .line 18
    .line 19
    const/4 v3, 0x4

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    move v3, v4

    .line 22
    :goto_0
    or-int v3, p2, v3

    .line 23
    .line 24
    const/4 v6, 0x3

    .line 25
    and-int/2addr v3, v6

    .line 26
    if-ne v3, v4, :cond_3

    .line 27
    .line 28
    invoke-virtual {v2}, Lz0/q;->j()Z

    .line 29
    .line 30
    .line 31
    move-result v3

    .line 32
    if-nez v3, :cond_1

    .line 33
    .line 34
    goto :goto_1

    .line 35
    :cond_1
    invoke-virtual {v2}, Lz0/q;->I()V

    .line 36
    .line 37
    .line 38
    :cond_2
    move-object v3, v2

    .line 39
    goto/16 :goto_3

    .line 40
    .line 41
    :cond_3
    :goto_1
    if-eqz v0, :cond_2

    .line 42
    .line 43
    sget-object v3, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->b:Lz0/E1;

    .line 44
    .line 45
    invoke-virtual {v2, v3}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    move-result-object v3

    .line 49
    check-cast v3, Landroid/content/Context;

    .line 50
    .line 51
    sget-object v4, LS/e;->e:LS/e$c;

    .line 52
    .line 53
    sget-object v7, LO0/c$a;->k:LO0/e$b;

    .line 54
    .line 55
    sget-object v8, LO0/i$a;->a:LO0/i$a;

    .line 56
    .line 57
    sget v9, Lcom/apple/android/music/ui/modal/L;->c:F

    .line 58
    .line 59
    const/4 v10, 0x0

    .line 60
    const/4 v11, 0x1

    .line 61
    invoke-static {v8, v10, v9, v11}, LS/O0;->h(LO0/i;FFI)LO0/i;

    .line 62
    .line 63
    .line 64
    move-result-object v9

    .line 65
    const/high16 v10, 0x3f800000    # 1.0f

    .line 66
    .line 67
    invoke-static {v9, v10}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 68
    .line 69
    .line 70
    move-result-object v9

    .line 71
    const/16 v10, 0x36

    .line 72
    .line 73
    invoke-static {v4, v7, v2, v10}, LS/Y0;->a(LS/e$e;LO0/e$b;Lz0/n;I)LS/a1;

    .line 74
    .line 75
    .line 76
    move-result-object v4

    .line 77
    iget-wide v12, v2, Lz0/q;->T:J

    .line 78
    .line 79
    invoke-static {v12, v13}, Ljava/lang/Long;->hashCode(J)I

    .line 80
    .line 81
    .line 82
    move-result v7

    .line 83
    invoke-virtual {v2}, Lz0/q;->T()Lz0/J0;

    .line 84
    .line 85
    .line 86
    move-result-object v10

    .line 87
    invoke-static {v9, v2}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 88
    .line 89
    .line 90
    move-result-object v9

    .line 91
    sget-object v12, Lo1/g;->I:Lo1/g$a;

    .line 92
    .line 93
    invoke-virtual {v12}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 94
    .line 95
    .line 96
    sget-object v12, Lo1/g$a;->b:Lo1/E$a;

    .line 97
    .line 98
    invoke-virtual {v2}, Lz0/q;->G()V

    .line 99
    .line 100
    .line 101
    iget-boolean v13, v2, Lz0/q;->S:Z

    .line 102
    .line 103
    if-eqz v13, :cond_4

    .line 104
    .line 105
    invoke-virtual {v2, v12}, Lz0/q;->H(Loi/a;)V

    .line 106
    .line 107
    .line 108
    goto :goto_2

    .line 109
    :cond_4
    invoke-virtual {v2}, Lz0/q;->r()V

    .line 110
    .line 111
    .line 112
    :goto_2
    sget-object v12, Lo1/g$a;->f:Lo1/g$a$c;

    .line 113
    .line 114
    invoke-static {v4, v12, v2}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 115
    .line 116
    .line 117
    sget-object v4, Lo1/g$a;->e:Lo1/g$a$e;

    .line 118
    .line 119
    invoke-static {v10, v4, v2}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 120
    .line 121
    .line 122
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 123
    .line 124
    .line 125
    move-result-object v4

    .line 126
    sget-object v7, Lo1/g$a;->g:Lo1/g$a$b;

    .line 127
    .line 128
    invoke-static {v2, v4, v7}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 129
    .line 130
    .line 131
    sget-object v4, Lo1/g$a;->h:Lo1/g$a$a;

    .line 132
    .line 133
    invoke-static {v2, v4}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 134
    .line 135
    .line 136
    sget-object v4, Lo1/g$a;->d:Lo1/g$a$d;

    .line 137
    .line 138
    invoke-static {v9, v4, v2}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 139
    .line 140
    .line 141
    const v4, 0x7f14080e

    .line 142
    .line 143
    .line 144
    invoke-virtual {v3, v4}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 145
    .line 146
    .line 147
    move-result-object v4

    .line 148
    const-string v7, "getString(...)"

    .line 149
    .line 150
    invoke-static {v4, v7}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 151
    .line 152
    .line 153
    sget-object v9, LRb/n;->e:Lz0/E1;

    .line 154
    .line 155
    invoke-virtual {v2, v9}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 156
    .line 157
    .line 158
    move-result-object v10

    .line 159
    check-cast v10, Lbc/g;

    .line 160
    .line 161
    iget-object v10, v10, Lbc/g;->k:Lg8/a;

    .line 162
    .line 163
    invoke-virtual {v10, v2}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 164
    .line 165
    .line 166
    move-result-object v12

    .line 167
    invoke-static {v2}, Lcom/apple/android/music/utils/ExtensionsKt;->g(Lz0/n;)J

    .line 168
    .line 169
    .line 170
    move-result-wide v15

    .line 171
    const/16 v26, 0x0

    .line 172
    .line 173
    const/16 v27, 0x0

    .line 174
    .line 175
    const-wide/16 v13, 0x0

    .line 176
    .line 177
    const/16 v17, 0x0

    .line 178
    .line 179
    const/16 v18, 0x0

    .line 180
    .line 181
    const-wide/16 v19, 0x0

    .line 182
    .line 183
    const/16 v21, 0x0

    .line 184
    .line 185
    const/16 v22, 0x0

    .line 186
    .line 187
    const-wide/16 v23, 0x0

    .line 188
    .line 189
    const/16 v25, 0x0

    .line 190
    .line 191
    const v28, 0xfffffd

    .line 192
    .line 193
    .line 194
    invoke-static/range {v12 .. v28}, Lz1/X;->a(Lz1/X;JJLD1/p;LD1/f;JLV0/e0;IJLz1/D;LK1/f;II)Lz1/X;

    .line 195
    .line 196
    .line 197
    move-result-object v23

    .line 198
    sget-object v10, LRb/n;->d:Lz0/E1;

    .line 199
    .line 200
    invoke-virtual {v2, v10}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 201
    .line 202
    .line 203
    move-result-object v12

    .line 204
    check-cast v12, Lbc/a;

    .line 205
    .line 206
    iget-wide v12, v12, Lbc/a;->K:J

    .line 207
    .line 208
    invoke-virtual {v2, v10}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 209
    .line 210
    .line 211
    move-result-object v14

    .line 212
    check-cast v14, Lbc/a;

    .line 213
    .line 214
    iget-wide v14, v14, Lbc/a;->A:J

    .line 215
    .line 216
    const/4 v5, 0x6

    .line 217
    int-to-float v5, v5

    .line 218
    invoke-static {v5}, La0/h;->a(F)La0/g;

    .line 219
    .line 220
    .line 221
    move-result-object v5

    .line 222
    invoke-static {v8, v14, v15, v5}, LK/w;->b(LO0/i;JLV0/f0;)LO0/i;

    .line 223
    .line 224
    .line 225
    move-result-object v5

    .line 226
    new-instance v14, LS/r1;

    .line 227
    .line 228
    invoke-direct {v14}, LS/r1;-><init>()V

    .line 229
    .line 230
    .line 231
    invoke-interface {v5, v14}, LO0/i;->d1(LO0/i;)LO0/i;

    .line 232
    .line 233
    .line 234
    move-result-object v5

    .line 235
    const v14, 0x7f0705a9

    .line 236
    .line 237
    .line 238
    invoke-static {v2, v14}, LE1/M;->f(Lz0/n;I)F

    .line 239
    .line 240
    .line 241
    move-result v14

    .line 242
    const v15, 0x7f0705a6

    .line 243
    .line 244
    .line 245
    invoke-static {v2, v15}, LE1/M;->f(Lz0/n;I)F

    .line 246
    .line 247
    .line 248
    move-result v15

    .line 249
    invoke-static {v5, v14, v15}, LS/O0;->g(LO0/i;FF)LO0/i;

    .line 250
    .line 251
    .line 252
    move-result-object v5

    .line 253
    const/4 v14, 0x0

    .line 254
    invoke-static {v5, v14, v6}, LS/f1;->w(LO0/i;LO0/e;I)LO0/i;

    .line 255
    .line 256
    .line 257
    move-result-object v5

    .line 258
    new-instance v15, LK1/h;

    .line 259
    .line 260
    invoke-direct {v15, v6}, LK1/h;-><init>(I)V

    .line 261
    .line 262
    .line 263
    const/16 v22, 0x0

    .line 264
    .line 265
    const/16 v25, 0x0

    .line 266
    .line 267
    move-object/from16 v17, v7

    .line 268
    .line 269
    move-object/from16 v16, v8

    .line 270
    .line 271
    const-wide/16 v7, 0x0

    .line 272
    .line 273
    move-object/from16 v18, v9

    .line 274
    .line 275
    const/4 v9, 0x0

    .line 276
    move-object/from16 v19, v10

    .line 277
    .line 278
    const/4 v10, 0x0

    .line 279
    move/from16 v20, v11

    .line 280
    .line 281
    const/4 v11, 0x0

    .line 282
    move-object/from16 v24, v3

    .line 283
    .line 284
    move-object v3, v4

    .line 285
    move-object v4, v5

    .line 286
    move/from16 v21, v6

    .line 287
    .line 288
    move-wide v5, v12

    .line 289
    const-wide/16 v12, 0x0

    .line 290
    .line 291
    move-object/from16 v26, v14

    .line 292
    .line 293
    const/4 v14, 0x0

    .line 294
    move-object/from16 v27, v16

    .line 295
    .line 296
    move-object/from16 v28, v17

    .line 297
    .line 298
    const-wide/16 v16, 0x0

    .line 299
    .line 300
    move-object/from16 v29, v18

    .line 301
    .line 302
    const/16 v18, 0x0

    .line 303
    .line 304
    move-object/from16 v30, v19

    .line 305
    .line 306
    const/16 v19, 0x0

    .line 307
    .line 308
    move/from16 v31, v20

    .line 309
    .line 310
    const/16 v20, 0x0

    .line 311
    .line 312
    move/from16 v32, v21

    .line 313
    .line 314
    const/16 v21, 0x0

    .line 315
    .line 316
    move-object/from16 v33, v26

    .line 317
    .line 318
    const/16 v26, 0x0

    .line 319
    .line 320
    move-object/from16 v34, v27

    .line 321
    .line 322
    const v27, 0x1fbf8

    .line 323
    .line 324
    .line 325
    move-object/from16 v0, v24

    .line 326
    .line 327
    move-object/from16 v24, v2

    .line 328
    .line 329
    move-object v2, v0

    .line 330
    move-object/from16 v1, v28

    .line 331
    .line 332
    move-object/from16 v35, v29

    .line 333
    .line 334
    move-object/from16 v36, v30

    .line 335
    .line 336
    move-object/from16 v0, v34

    .line 337
    .line 338
    invoke-static/range {v3 .. v27}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 339
    .line 340
    .line 341
    move-object/from16 v3, v24

    .line 342
    .line 343
    const v4, 0x7f14080f

    .line 344
    .line 345
    .line 346
    invoke-virtual {v2, v4}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 347
    .line 348
    .line 349
    move-result-object v2

    .line 350
    invoke-static {v2, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 351
    .line 352
    .line 353
    const/4 v1, 0x3

    .line 354
    const/4 v4, 0x0

    .line 355
    invoke-static {v0, v4, v1}, LS/f1;->v(LO0/i;LO0/e$b;I)LO0/i;

    .line 356
    .line 357
    .line 358
    move-result-object v0

    .line 359
    new-instance v1, LS/r1;

    .line 360
    .line 361
    invoke-direct {v1}, LS/r1;-><init>()V

    .line 362
    .line 363
    .line 364
    invoke-interface {v0, v1}, LO0/i;->d1(LO0/i;)LO0/i;

    .line 365
    .line 366
    .line 367
    move-result-object v4

    .line 368
    const/4 v0, 0x4

    .line 369
    int-to-float v5, v0

    .line 370
    const/4 v7, 0x0

    .line 371
    const/4 v8, 0x0

    .line 372
    const/4 v6, 0x0

    .line 373
    const/16 v9, 0xe

    .line 374
    .line 375
    invoke-static/range {v4 .. v9}, LS/O0;->j(LO0/i;FFFFI)LO0/i;

    .line 376
    .line 377
    .line 378
    move-result-object v4

    .line 379
    move-object/from16 v0, v35

    .line 380
    .line 381
    invoke-virtual {v3, v0}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 382
    .line 383
    .line 384
    move-result-object v0

    .line 385
    check-cast v0, Lbc/g;

    .line 386
    .line 387
    iget-object v0, v0, Lbc/g;->B:Lg8/a;

    .line 388
    .line 389
    invoke-virtual {v0, v3}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 390
    .line 391
    .line 392
    move-result-object v23

    .line 393
    move-object/from16 v0, v36

    .line 394
    .line 395
    invoke-virtual {v3, v0}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 396
    .line 397
    .line 398
    move-result-object v0

    .line 399
    check-cast v0, Lbc/a;

    .line 400
    .line 401
    iget-wide v5, v0, Lbc/a;->B:J

    .line 402
    .line 403
    const/16 v22, 0x0

    .line 404
    .line 405
    const/16 v25, 0x0

    .line 406
    .line 407
    const-wide/16 v7, 0x0

    .line 408
    .line 409
    const/4 v9, 0x0

    .line 410
    const/4 v10, 0x0

    .line 411
    const/4 v11, 0x0

    .line 412
    const-wide/16 v12, 0x0

    .line 413
    .line 414
    const/4 v14, 0x0

    .line 415
    const/4 v15, 0x0

    .line 416
    const-wide/16 v16, 0x0

    .line 417
    .line 418
    const/16 v18, 0x0

    .line 419
    .line 420
    const/16 v19, 0x0

    .line 421
    .line 422
    const/16 v20, 0x0

    .line 423
    .line 424
    const/16 v21, 0x0

    .line 425
    .line 426
    const/16 v26, 0x0

    .line 427
    .line 428
    const v27, 0x1fff8

    .line 429
    .line 430
    .line 431
    move-object/from16 v24, v3

    .line 432
    .line 433
    move-object v3, v2

    .line 434
    invoke-static/range {v3 .. v27}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 435
    .line 436
    .line 437
    move-object/from16 v3, v24

    .line 438
    .line 439
    const/4 v0, 0x1

    .line 440
    invoke-virtual {v3, v0}, Lz0/q;->Y(Z)V

    .line 441
    .line 442
    .line 443
    :goto_3
    invoke-virtual {v3}, Lz0/q;->a0()Lz0/S0;

    .line 444
    .line 445
    .line 446
    move-result-object v0

    .line 447
    if-eqz v0, :cond_5

    .line 448
    .line 449
    new-instance v1, Lw7/j;

    .line 450
    .line 451
    move/from16 v2, p0

    .line 452
    .line 453
    move/from16 v3, p2

    .line 454
    .line 455
    invoke-direct {v1, v2, v3}, Lw7/j;-><init>(ZI)V

    .line 456
    .line 457
    .line 458
    iput-object v1, v0, Lz0/S0;->d:Loi/p;

    .line 459
    .line 460
    :cond_5
    return-void
.end method
