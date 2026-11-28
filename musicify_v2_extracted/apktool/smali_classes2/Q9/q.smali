.class public final LQ9/q;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(LQ9/n;Lz0/n;I)V
    .locals 29

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    const v2, 0x20bd3911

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
    move-result-object v10

    .line 12
    invoke-virtual {v10, v0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 13
    .line 14
    .line 15
    move-result v2

    .line 16
    const/4 v3, 0x2

    .line 17
    if-eqz v2, :cond_0

    .line 18
    .line 19
    const/4 v2, 0x4

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    move v2, v3

    .line 22
    :goto_0
    or-int v2, p2, v2

    .line 23
    .line 24
    and-int/lit8 v2, v2, 0x3

    .line 25
    .line 26
    if-ne v2, v3, :cond_2

    .line 27
    .line 28
    invoke-virtual {v10}, Lz0/q;->j()Z

    .line 29
    .line 30
    .line 31
    move-result v2

    .line 32
    if-nez v2, :cond_1

    .line 33
    .line 34
    goto :goto_1

    .line 35
    :cond_1
    invoke-virtual {v10}, Lz0/q;->I()V

    .line 36
    .line 37
    .line 38
    goto/16 :goto_5

    .line 39
    .line 40
    :cond_2
    :goto_1
    sget-object v2, LO0/i$a;->a:LO0/i$a;

    .line 41
    .line 42
    const/high16 v13, 0x3f800000    # 1.0f

    .line 43
    .line 44
    invoke-static {v2, v13}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 45
    .line 46
    .line 47
    move-result-object v4

    .line 48
    sget v5, LQ9/r;->a:F

    .line 49
    .line 50
    const/4 v6, 0x0

    .line 51
    const/4 v14, 0x1

    .line 52
    invoke-static {v4, v6, v5, v14}, LS/O0;->h(LO0/i;FFI)LO0/i;

    .line 53
    .line 54
    .line 55
    move-result-object v4

    .line 56
    sget-object v5, LO0/c$a;->j:LO0/e$b;

    .line 57
    .line 58
    sget-object v7, LS/e;->a:LS/e$k;

    .line 59
    .line 60
    const/16 v8, 0x30

    .line 61
    .line 62
    invoke-static {v7, v5, v10, v8}, LS/Y0;->a(LS/e$e;LO0/e$b;Lz0/n;I)LS/a1;

    .line 63
    .line 64
    .line 65
    move-result-object v5

    .line 66
    iget-wide v7, v10, Lz0/q;->T:J

    .line 67
    .line 68
    invoke-static {v7, v8}, Ljava/lang/Long;->hashCode(J)I

    .line 69
    .line 70
    .line 71
    move-result v7

    .line 72
    invoke-virtual {v10}, Lz0/q;->T()Lz0/J0;

    .line 73
    .line 74
    .line 75
    move-result-object v8

    .line 76
    invoke-static {v4, v10}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 77
    .line 78
    .line 79
    move-result-object v4

    .line 80
    sget-object v9, Lo1/g;->I:Lo1/g$a;

    .line 81
    .line 82
    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 83
    .line 84
    .line 85
    sget-object v15, Lo1/g$a;->b:Lo1/E$a;

    .line 86
    .line 87
    invoke-virtual {v10}, Lz0/q;->G()V

    .line 88
    .line 89
    .line 90
    iget-boolean v9, v10, Lz0/q;->S:Z

    .line 91
    .line 92
    if-eqz v9, :cond_3

    .line 93
    .line 94
    invoke-virtual {v10, v15}, Lz0/q;->H(Loi/a;)V

    .line 95
    .line 96
    .line 97
    goto :goto_2

    .line 98
    :cond_3
    invoke-virtual {v10}, Lz0/q;->r()V

    .line 99
    .line 100
    .line 101
    :goto_2
    sget-object v9, Lo1/g$a;->f:Lo1/g$a$c;

    .line 102
    .line 103
    invoke-static {v5, v9, v10}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 104
    .line 105
    .line 106
    sget-object v5, Lo1/g$a;->e:Lo1/g$a$e;

    .line 107
    .line 108
    invoke-static {v8, v5, v10}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 109
    .line 110
    .line 111
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 112
    .line 113
    .line 114
    move-result-object v7

    .line 115
    sget-object v8, Lo1/g$a;->g:Lo1/g$a$b;

    .line 116
    .line 117
    invoke-static {v10, v7, v8}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 118
    .line 119
    .line 120
    sget-object v7, Lo1/g$a;->h:Lo1/g$a$a;

    .line 121
    .line 122
    invoke-static {v10, v7}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 123
    .line 124
    .line 125
    sget-object v11, Lo1/g$a;->d:Lo1/g$a$d;

    .line 126
    .line 127
    invoke-static {v4, v11, v10}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 128
    .line 129
    .line 130
    iget v4, v0, LQ9/n;->a:I

    .line 131
    .line 132
    const/4 v12, 0x0

    .line 133
    invoke-static {v4, v10, v12}, Lu1/c;->a(ILz0/n;I)LZ0/c;

    .line 134
    .line 135
    .line 136
    move-result-object v4

    .line 137
    move-object/from16 v16, v7

    .line 138
    .line 139
    sget-object v7, Lm1/k$a;->e:Lm1/k$a$f;

    .line 140
    .line 141
    sget-object v14, LRb/n;->d:Lz0/E1;

    .line 142
    .line 143
    invoke-virtual {v10, v14}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 144
    .line 145
    .line 146
    move-result-object v17

    .line 147
    move-object/from16 v12, v17

    .line 148
    .line 149
    check-cast v12, Lbc/a;

    .line 150
    .line 151
    move-object/from16 v19, v14

    .line 152
    .line 153
    iget-wide v13, v12, Lbc/a;->z:J

    .line 154
    .line 155
    move-object v12, v9

    .line 156
    new-instance v9, LV0/r;

    .line 157
    .line 158
    const/4 v3, 0x5

    .line 159
    invoke-direct {v9, v13, v14, v3}, LV0/r;-><init>(JI)V

    .line 160
    .line 161
    .line 162
    sget v3, LQ9/r;->b:F

    .line 163
    .line 164
    const/4 v13, 0x2

    .line 165
    invoke-static {v2, v3, v6, v13}, LS/f1;->t(LO0/i;FFI)LO0/i;

    .line 166
    .line 167
    .line 168
    move-result-object v20

    .line 169
    const v2, 0x7f0700e6

    .line 170
    .line 171
    .line 172
    invoke-static {v10, v2}, LE1/M;->f(Lz0/n;I)F

    .line 173
    .line 174
    .line 175
    move-result v23

    .line 176
    const/16 v22, 0x0

    .line 177
    .line 178
    const/16 v24, 0x0

    .line 179
    .line 180
    const/16 v21, 0x0

    .line 181
    .line 182
    const/16 v25, 0xb

    .line 183
    .line 184
    invoke-static/range {v20 .. v25}, LS/O0;->j(LO0/i;FFFFI)LO0/i;

    .line 185
    .line 186
    .line 187
    move-result-object v2

    .line 188
    const/4 v6, 0x0

    .line 189
    move-object v3, v8

    .line 190
    const/4 v8, 0x0

    .line 191
    move-object v13, v3

    .line 192
    move-object v3, v4

    .line 193
    const/4 v4, 0x0

    .line 194
    move-object v14, v11

    .line 195
    const/16 v11, 0x6038

    .line 196
    .line 197
    move-object/from16 v20, v12

    .line 198
    .line 199
    const/16 v12, 0x28

    .line 200
    .line 201
    move-object/from16 v1, v16

    .line 202
    .line 203
    const/4 v0, 0x0

    .line 204
    move-object/from16 v16, v14

    .line 205
    .line 206
    move-object v14, v13

    .line 207
    move-object v13, v5

    .line 208
    move-object v5, v2

    .line 209
    move-object/from16 v2, v20

    .line 210
    .line 211
    invoke-static/range {v3 .. v12}, LK/A0;->a(LZ0/c;Ljava/lang/String;LO0/i;LO0/c;Lm1/k;FLV0/r;Lz0/n;II)V

    .line 212
    .line 213
    .line 214
    const/high16 v3, 0x3f800000    # 1.0f

    .line 215
    .line 216
    float-to-double v4, v3

    .line 217
    const-wide/16 v6, 0x0

    .line 218
    .line 219
    cmpl-double v4, v4, v6

    .line 220
    .line 221
    if-lez v4, :cond_4

    .line 222
    .line 223
    goto :goto_3

    .line 224
    :cond_4
    const-string v4, "invalid weight; must be greater than zero"

    .line 225
    .line 226
    invoke-static {v4}, LT/a;->a(Ljava/lang/String;)V

    .line 227
    .line 228
    .line 229
    :goto_3
    new-instance v4, LS/x0;

    .line 230
    .line 231
    const/4 v5, 0x1

    .line 232
    invoke-direct {v4, v3, v5}, LS/x0;-><init>(FZ)V

    .line 233
    .line 234
    .line 235
    sget-object v3, LS/e;->c:LS/e$l;

    .line 236
    .line 237
    sget-object v6, LO0/c$a;->m:LO0/e$a;

    .line 238
    .line 239
    invoke-static {v3, v6, v10, v0}, LS/x;->a(LS/e$m;LO0/e$a;Lz0/n;I)LS/z;

    .line 240
    .line 241
    .line 242
    move-result-object v0

    .line 243
    iget-wide v6, v10, Lz0/q;->T:J

    .line 244
    .line 245
    invoke-static {v6, v7}, Ljava/lang/Long;->hashCode(J)I

    .line 246
    .line 247
    .line 248
    move-result v3

    .line 249
    invoke-virtual {v10}, Lz0/q;->T()Lz0/J0;

    .line 250
    .line 251
    .line 252
    move-result-object v6

    .line 253
    invoke-static {v4, v10}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 254
    .line 255
    .line 256
    move-result-object v4

    .line 257
    invoke-virtual {v10}, Lz0/q;->G()V

    .line 258
    .line 259
    .line 260
    iget-boolean v7, v10, Lz0/q;->S:Z

    .line 261
    .line 262
    if-eqz v7, :cond_5

    .line 263
    .line 264
    invoke-virtual {v10, v15}, Lz0/q;->H(Loi/a;)V

    .line 265
    .line 266
    .line 267
    goto :goto_4

    .line 268
    :cond_5
    invoke-virtual {v10}, Lz0/q;->r()V

    .line 269
    .line 270
    .line 271
    :goto_4
    invoke-static {v0, v2, v10}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 272
    .line 273
    .line 274
    invoke-static {v6, v13, v10}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 275
    .line 276
    .line 277
    invoke-static {v3, v10, v14, v10, v1}, LJ3/x;->f(ILz0/q;Lo1/g$a$b;Lz0/q;Lo1/g$a$a;)V

    .line 278
    .line 279
    .line 280
    move-object/from16 v14, v16

    .line 281
    .line 282
    invoke-static {v4, v14, v10}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 283
    .line 284
    .line 285
    move-object/from16 v0, p0

    .line 286
    .line 287
    iget v1, v0, LQ9/n;->b:I

    .line 288
    .line 289
    invoke-static {v10, v1}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 290
    .line 291
    .line 292
    move-result-object v3

    .line 293
    sget-object v1, LRb/n;->e:Lz0/E1;

    .line 294
    .line 295
    invoke-virtual {v10, v1}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 296
    .line 297
    .line 298
    move-result-object v2

    .line 299
    check-cast v2, Lbc/g;

    .line 300
    .line 301
    iget-object v2, v2, Lbc/g;->n:Lg8/a;

    .line 302
    .line 303
    invoke-virtual {v2, v10}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 304
    .line 305
    .line 306
    move-result-object v23

    .line 307
    move-object/from16 v2, v19

    .line 308
    .line 309
    invoke-virtual {v10, v2}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 310
    .line 311
    .line 312
    move-result-object v4

    .line 313
    check-cast v4, Lbc/a;

    .line 314
    .line 315
    iget-wide v6, v4, Lbc/a;->z:J

    .line 316
    .line 317
    const/16 v22, 0x0

    .line 318
    .line 319
    const/16 v25, 0x0

    .line 320
    .line 321
    const/4 v4, 0x0

    .line 322
    move v9, v5

    .line 323
    move-wide v5, v6

    .line 324
    const-wide/16 v7, 0x0

    .line 325
    .line 326
    move v11, v9

    .line 327
    const/4 v9, 0x0

    .line 328
    move-object/from16 v24, v10

    .line 329
    .line 330
    const/4 v10, 0x0

    .line 331
    move v12, v11

    .line 332
    const/4 v11, 0x0

    .line 333
    move v14, v12

    .line 334
    const-wide/16 v12, 0x0

    .line 335
    .line 336
    move v15, v14

    .line 337
    const/4 v14, 0x0

    .line 338
    move/from16 v16, v15

    .line 339
    .line 340
    const/4 v15, 0x0

    .line 341
    move/from16 v18, v16

    .line 342
    .line 343
    const-wide/16 v16, 0x0

    .line 344
    .line 345
    move/from16 v19, v18

    .line 346
    .line 347
    const/16 v18, 0x0

    .line 348
    .line 349
    move/from16 v20, v19

    .line 350
    .line 351
    const/16 v19, 0x0

    .line 352
    .line 353
    move/from16 v21, v20

    .line 354
    .line 355
    const/16 v20, 0x0

    .line 356
    .line 357
    move/from16 v26, v21

    .line 358
    .line 359
    const/16 v21, 0x0

    .line 360
    .line 361
    move/from16 v27, v26

    .line 362
    .line 363
    const/16 v26, 0x0

    .line 364
    .line 365
    move/from16 v28, v27

    .line 366
    .line 367
    const v27, 0x1fffa

    .line 368
    .line 369
    .line 370
    invoke-static/range {v3 .. v27}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 371
    .line 372
    .line 373
    move-object/from16 v10, v24

    .line 374
    .line 375
    iget v3, v0, LQ9/n;->c:I

    .line 376
    .line 377
    invoke-static {v10, v3}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 378
    .line 379
    .line 380
    move-result-object v3

    .line 381
    invoke-virtual {v10, v1}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 382
    .line 383
    .line 384
    move-result-object v1

    .line 385
    check-cast v1, Lbc/g;

    .line 386
    .line 387
    iget-object v1, v1, Lbc/g;->l:Lg8/a;

    .line 388
    .line 389
    invoke-virtual {v1, v10}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 390
    .line 391
    .line 392
    move-result-object v23

    .line 393
    invoke-virtual {v10, v2}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 394
    .line 395
    .line 396
    move-result-object v1

    .line 397
    check-cast v1, Lbc/a;

    .line 398
    .line 399
    iget-wide v5, v1, Lbc/a;->A:J

    .line 400
    .line 401
    const/16 v22, 0x0

    .line 402
    .line 403
    const/16 v25, 0x0

    .line 404
    .line 405
    const/4 v4, 0x0

    .line 406
    const-wide/16 v7, 0x0

    .line 407
    .line 408
    const/4 v9, 0x0

    .line 409
    move-object/from16 v24, v10

    .line 410
    .line 411
    const/4 v10, 0x0

    .line 412
    const/4 v11, 0x0

    .line 413
    const-wide/16 v12, 0x0

    .line 414
    .line 415
    const/4 v14, 0x0

    .line 416
    const/4 v15, 0x0

    .line 417
    const-wide/16 v16, 0x0

    .line 418
    .line 419
    const/16 v18, 0x0

    .line 420
    .line 421
    const/16 v19, 0x0

    .line 422
    .line 423
    const/16 v20, 0x0

    .line 424
    .line 425
    const/16 v21, 0x0

    .line 426
    .line 427
    const/16 v26, 0x0

    .line 428
    .line 429
    const v27, 0x1fffa

    .line 430
    .line 431
    .line 432
    invoke-static/range {v3 .. v27}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 433
    .line 434
    .line 435
    move-object/from16 v10, v24

    .line 436
    .line 437
    const/4 v5, 0x1

    .line 438
    invoke-virtual {v10, v5}, Lz0/q;->Y(Z)V

    .line 439
    .line 440
    .line 441
    invoke-virtual {v10, v5}, Lz0/q;->Y(Z)V

    .line 442
    .line 443
    .line 444
    :goto_5
    invoke-virtual {v10}, Lz0/q;->a0()Lz0/S0;

    .line 445
    .line 446
    .line 447
    move-result-object v1

    .line 448
    if-eqz v1, :cond_6

    .line 449
    .line 450
    new-instance v2, LQ9/p;

    .line 451
    .line 452
    move/from16 v3, p2

    .line 453
    .line 454
    invoke-direct {v2, v0, v3}, LQ9/p;-><init>(LQ9/n;I)V

    .line 455
    .line 456
    .line 457
    iput-object v2, v1, Lz0/S0;->d:Loi/p;

    .line 458
    .line 459
    :cond_6
    return-void
.end method

.method public static final b(ILO0/i;Ljava/util/List;Lz0/n;)V
    .locals 7

    .line 1
    const-string v0, "features"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const v0, -0x3bb6119f

    .line 7
    .line 8
    .line 9
    invoke-interface {p3, v0}, Lz0/n;->i(I)Lz0/q;

    .line 10
    .line 11
    .line 12
    move-result-object p3

    .line 13
    invoke-virtual {p3, p2}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    const/4 v0, 0x4

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    const/4 v0, 0x2

    .line 22
    :goto_0
    or-int/2addr v0, p0

    .line 23
    invoke-virtual {p3, p1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 24
    .line 25
    .line 26
    move-result v1

    .line 27
    if-eqz v1, :cond_1

    .line 28
    .line 29
    const/16 v1, 0x20

    .line 30
    .line 31
    goto :goto_1

    .line 32
    :cond_1
    const/16 v1, 0x10

    .line 33
    .line 34
    :goto_1
    or-int/2addr v0, v1

    .line 35
    and-int/lit8 v0, v0, 0x13

    .line 36
    .line 37
    const/16 v1, 0x12

    .line 38
    .line 39
    if-ne v0, v1, :cond_3

    .line 40
    .line 41
    invoke-virtual {p3}, Lz0/q;->j()Z

    .line 42
    .line 43
    .line 44
    move-result v0

    .line 45
    if-nez v0, :cond_2

    .line 46
    .line 47
    goto :goto_2

    .line 48
    :cond_2
    invoke-virtual {p3}, Lz0/q;->I()V

    .line 49
    .line 50
    .line 51
    goto :goto_5

    .line 52
    :cond_3
    :goto_2
    const/high16 v0, 0x3f800000    # 1.0f

    .line 53
    .line 54
    invoke-static {p1, v0}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    sget-object v1, LS/e;->c:LS/e$l;

    .line 59
    .line 60
    sget-object v2, LO0/c$a;->m:LO0/e$a;

    .line 61
    .line 62
    const/4 v3, 0x0

    .line 63
    invoke-static {v1, v2, p3, v3}, LS/x;->a(LS/e$m;LO0/e$a;Lz0/n;I)LS/z;

    .line 64
    .line 65
    .line 66
    move-result-object v1

    .line 67
    iget-wide v4, p3, Lz0/q;->T:J

    .line 68
    .line 69
    invoke-static {v4, v5}, Ljava/lang/Long;->hashCode(J)I

    .line 70
    .line 71
    .line 72
    move-result v2

    .line 73
    invoke-virtual {p3}, Lz0/q;->T()Lz0/J0;

    .line 74
    .line 75
    .line 76
    move-result-object v4

    .line 77
    invoke-static {v0, p3}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 78
    .line 79
    .line 80
    move-result-object v0

    .line 81
    sget-object v5, Lo1/g;->I:Lo1/g$a;

    .line 82
    .line 83
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 84
    .line 85
    .line 86
    sget-object v5, Lo1/g$a;->b:Lo1/E$a;

    .line 87
    .line 88
    invoke-virtual {p3}, Lz0/q;->G()V

    .line 89
    .line 90
    .line 91
    iget-boolean v6, p3, Lz0/q;->S:Z

    .line 92
    .line 93
    if-eqz v6, :cond_4

    .line 94
    .line 95
    invoke-virtual {p3, v5}, Lz0/q;->H(Loi/a;)V

    .line 96
    .line 97
    .line 98
    goto :goto_3

    .line 99
    :cond_4
    invoke-virtual {p3}, Lz0/q;->r()V

    .line 100
    .line 101
    .line 102
    :goto_3
    sget-object v5, Lo1/g$a;->f:Lo1/g$a$c;

    .line 103
    .line 104
    invoke-static {v1, v5, p3}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 105
    .line 106
    .line 107
    sget-object v1, Lo1/g$a;->e:Lo1/g$a$e;

    .line 108
    .line 109
    invoke-static {v4, v1, p3}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 110
    .line 111
    .line 112
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 113
    .line 114
    .line 115
    move-result-object v1

    .line 116
    sget-object v2, Lo1/g$a;->g:Lo1/g$a$b;

    .line 117
    .line 118
    invoke-static {p3, v1, v2}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 119
    .line 120
    .line 121
    sget-object v1, Lo1/g$a;->h:Lo1/g$a$a;

    .line 122
    .line 123
    invoke-static {p3, v1}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 124
    .line 125
    .line 126
    sget-object v1, Lo1/g$a;->d:Lo1/g$a$d;

    .line 127
    .line 128
    invoke-static {v0, v1, p3}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 129
    .line 130
    .line 131
    const v0, 0x5b11b9a6

    .line 132
    .line 133
    .line 134
    invoke-virtual {p3, v0}, Lz0/q;->P(I)V

    .line 135
    .line 136
    .line 137
    move-object v0, p2

    .line 138
    check-cast v0, Ljava/lang/Iterable;

    .line 139
    .line 140
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 141
    .line 142
    .line 143
    move-result-object v0

    .line 144
    :goto_4
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 145
    .line 146
    .line 147
    move-result v1

    .line 148
    if-eqz v1, :cond_5

    .line 149
    .line 150
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 151
    .line 152
    .line 153
    move-result-object v1

    .line 154
    check-cast v1, LQ9/n;

    .line 155
    .line 156
    invoke-static {v1, p3, v3}, LQ9/q;->a(LQ9/n;Lz0/n;I)V

    .line 157
    .line 158
    .line 159
    goto :goto_4

    .line 160
    :cond_5
    invoke-virtual {p3, v3}, Lz0/q;->Y(Z)V

    .line 161
    .line 162
    .line 163
    const/4 v0, 0x1

    .line 164
    invoke-virtual {p3, v0}, Lz0/q;->Y(Z)V

    .line 165
    .line 166
    .line 167
    :goto_5
    invoke-virtual {p3}, Lz0/q;->a0()Lz0/S0;

    .line 168
    .line 169
    .line 170
    move-result-object p3

    .line 171
    if-eqz p3, :cond_6

    .line 172
    .line 173
    new-instance v0, LQ9/o;

    .line 174
    .line 175
    const/4 v1, 0x0

    .line 176
    invoke-direct {v0, p0, v1, p2, p1}, LQ9/o;-><init>(IILjava/lang/Object;Ljava/lang/Object;)V

    .line 177
    .line 178
    .line 179
    iput-object v0, p3, Lz0/S0;->d:Loi/p;

    .line 180
    .line 181
    :cond_6
    return-void
.end method
