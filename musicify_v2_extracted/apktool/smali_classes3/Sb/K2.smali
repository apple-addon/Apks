.class public final LSb/K2;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(LO0/i;Loi/p;Loi/p;LH0/h;JZLz0/n;II)V
    .locals 22

    .line 1
    move/from16 v8, p8

    .line 2
    .line 3
    const v0, -0x666e329b

    .line 4
    .line 5
    .line 6
    move-object/from16 v1, p7

    .line 7
    .line 8
    invoke-interface {v1, v0}, Lz0/n;->i(I)Lz0/q;

    .line 9
    .line 10
    .line 11
    move-result-object v15

    .line 12
    and-int/lit8 v0, p9, 0x1

    .line 13
    .line 14
    if-eqz v0, :cond_0

    .line 15
    .line 16
    or-int/lit8 v1, v8, 0x6

    .line 17
    .line 18
    move v2, v1

    .line 19
    move-object/from16 v1, p0

    .line 20
    .line 21
    goto :goto_1

    .line 22
    :cond_0
    move-object/from16 v1, p0

    .line 23
    .line 24
    invoke-virtual {v15, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 25
    .line 26
    .line 27
    move-result v2

    .line 28
    if-eqz v2, :cond_1

    .line 29
    .line 30
    const/4 v2, 0x4

    .line 31
    goto :goto_0

    .line 32
    :cond_1
    const/4 v2, 0x2

    .line 33
    :goto_0
    or-int/2addr v2, v8

    .line 34
    :goto_1
    and-int/lit8 v3, p9, 0x2

    .line 35
    .line 36
    if-eqz v3, :cond_3

    .line 37
    .line 38
    or-int/lit8 v2, v2, 0x30

    .line 39
    .line 40
    :cond_2
    move-object/from16 v4, p1

    .line 41
    .line 42
    goto :goto_3

    .line 43
    :cond_3
    and-int/lit8 v4, v8, 0x30

    .line 44
    .line 45
    if-nez v4, :cond_2

    .line 46
    .line 47
    move-object/from16 v4, p1

    .line 48
    .line 49
    invoke-virtual {v15, v4}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 50
    .line 51
    .line 52
    move-result v5

    .line 53
    if-eqz v5, :cond_4

    .line 54
    .line 55
    const/16 v5, 0x20

    .line 56
    .line 57
    goto :goto_2

    .line 58
    :cond_4
    const/16 v5, 0x10

    .line 59
    .line 60
    :goto_2
    or-int/2addr v2, v5

    .line 61
    :goto_3
    and-int/lit8 v5, p9, 0x4

    .line 62
    .line 63
    if-eqz v5, :cond_6

    .line 64
    .line 65
    or-int/lit16 v2, v2, 0x180

    .line 66
    .line 67
    :cond_5
    move-object/from16 v6, p2

    .line 68
    .line 69
    goto :goto_5

    .line 70
    :cond_6
    and-int/lit16 v6, v8, 0x180

    .line 71
    .line 72
    if-nez v6, :cond_5

    .line 73
    .line 74
    move-object/from16 v6, p2

    .line 75
    .line 76
    invoke-virtual {v15, v6}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 77
    .line 78
    .line 79
    move-result v7

    .line 80
    if-eqz v7, :cond_7

    .line 81
    .line 82
    const/16 v7, 0x100

    .line 83
    .line 84
    goto :goto_4

    .line 85
    :cond_7
    const/16 v7, 0x80

    .line 86
    .line 87
    :goto_4
    or-int/2addr v2, v7

    .line 88
    :goto_5
    and-int/lit8 v7, p9, 0x10

    .line 89
    .line 90
    move-wide/from16 v9, p4

    .line 91
    .line 92
    if-nez v7, :cond_8

    .line 93
    .line 94
    invoke-virtual {v15, v9, v10}, Lz0/q;->f(J)Z

    .line 95
    .line 96
    .line 97
    move-result v7

    .line 98
    if-eqz v7, :cond_8

    .line 99
    .line 100
    const/16 v7, 0x4000

    .line 101
    .line 102
    goto :goto_6

    .line 103
    :cond_8
    const/16 v7, 0x2000

    .line 104
    .line 105
    :goto_6
    or-int/2addr v2, v7

    .line 106
    and-int/lit8 v7, p9, 0x20

    .line 107
    .line 108
    const/high16 v11, 0x30000

    .line 109
    .line 110
    if-eqz v7, :cond_a

    .line 111
    .line 112
    or-int/2addr v2, v11

    .line 113
    :cond_9
    move/from16 v11, p6

    .line 114
    .line 115
    goto :goto_8

    .line 116
    :cond_a
    and-int/2addr v11, v8

    .line 117
    if-nez v11, :cond_9

    .line 118
    .line 119
    move/from16 v11, p6

    .line 120
    .line 121
    invoke-virtual {v15, v11}, Lz0/q;->c(Z)Z

    .line 122
    .line 123
    .line 124
    move-result v12

    .line 125
    if-eqz v12, :cond_b

    .line 126
    .line 127
    const/high16 v12, 0x20000

    .line 128
    .line 129
    goto :goto_7

    .line 130
    :cond_b
    const/high16 v12, 0x10000

    .line 131
    .line 132
    :goto_7
    or-int/2addr v2, v12

    .line 133
    :goto_8
    const v12, 0x12493

    .line 134
    .line 135
    .line 136
    and-int/2addr v12, v2

    .line 137
    const v13, 0x12492

    .line 138
    .line 139
    .line 140
    if-ne v12, v13, :cond_d

    .line 141
    .line 142
    invoke-virtual {v15}, Lz0/q;->j()Z

    .line 143
    .line 144
    .line 145
    move-result v12

    .line 146
    if-nez v12, :cond_c

    .line 147
    .line 148
    goto :goto_9

    .line 149
    :cond_c
    invoke-virtual {v15}, Lz0/q;->I()V

    .line 150
    .line 151
    .line 152
    move-object v2, v4

    .line 153
    move-object v3, v6

    .line 154
    move-wide v5, v9

    .line 155
    move v7, v11

    .line 156
    goto/16 :goto_11

    .line 157
    .line 158
    :cond_d
    :goto_9
    invoke-virtual {v15}, Lz0/q;->z0()V

    .line 159
    .line 160
    .line 161
    and-int/lit8 v12, v8, 0x1

    .line 162
    .line 163
    const/4 v13, 0x0

    .line 164
    const v14, -0xe001

    .line 165
    .line 166
    .line 167
    if-eqz v12, :cond_10

    .line 168
    .line 169
    invoke-virtual {v15}, Lz0/q;->g0()Z

    .line 170
    .line 171
    .line 172
    move-result v12

    .line 173
    if-eqz v12, :cond_e

    .line 174
    .line 175
    goto :goto_a

    .line 176
    :cond_e
    invoke-virtual {v15}, Lz0/q;->I()V

    .line 177
    .line 178
    .line 179
    and-int/lit8 v0, p9, 0x10

    .line 180
    .line 181
    if-eqz v0, :cond_f

    .line 182
    .line 183
    and-int/2addr v2, v14

    .line 184
    :cond_f
    move-object v0, v1

    .line 185
    move/from16 v19, v2

    .line 186
    .line 187
    move-wide v1, v9

    .line 188
    move/from16 v18, v11

    .line 189
    .line 190
    move-object v9, v4

    .line 191
    move-object v10, v6

    .line 192
    goto :goto_e

    .line 193
    :cond_10
    :goto_a
    if-eqz v0, :cond_11

    .line 194
    .line 195
    sget-object v0, LO0/i$a;->a:LO0/i$a;

    .line 196
    .line 197
    goto :goto_b

    .line 198
    :cond_11
    move-object v0, v1

    .line 199
    :goto_b
    if-eqz v3, :cond_12

    .line 200
    .line 201
    sget-object v1, LSb/h0;->a:LH0/h;

    .line 202
    .line 203
    goto :goto_c

    .line 204
    :cond_12
    move-object v1, v4

    .line 205
    :goto_c
    if-eqz v5, :cond_13

    .line 206
    .line 207
    sget-object v3, LSb/h0;->b:LH0/h;

    .line 208
    .line 209
    move-object v6, v3

    .line 210
    :cond_13
    and-int/lit8 v3, p9, 0x10

    .line 211
    .line 212
    if-eqz v3, :cond_14

    .line 213
    .line 214
    sget-object v3, LRb/n;->d:Lz0/E1;

    .line 215
    .line 216
    invoke-virtual {v15, v3}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 217
    .line 218
    .line 219
    move-result-object v3

    .line 220
    check-cast v3, Lbc/a;

    .line 221
    .line 222
    iget-wide v3, v3, Lbc/a;->r:J

    .line 223
    .line 224
    and-int/2addr v2, v14

    .line 225
    move-wide v9, v3

    .line 226
    :cond_14
    move/from16 v19, v2

    .line 227
    .line 228
    if-eqz v7, :cond_15

    .line 229
    .line 230
    move/from16 v18, v13

    .line 231
    .line 232
    :goto_d
    move-wide/from16 v20, v9

    .line 233
    .line 234
    move-object v9, v1

    .line 235
    move-object v10, v6

    .line 236
    move-wide/from16 v1, v20

    .line 237
    .line 238
    goto :goto_e

    .line 239
    :cond_15
    move/from16 v18, v11

    .line 240
    .line 241
    goto :goto_d

    .line 242
    :goto_e
    invoke-virtual {v15}, Lz0/q;->Z()V

    .line 243
    .line 244
    .line 245
    sget-object v3, LS/e;->c:LS/e$l;

    .line 246
    .line 247
    sget-object v4, LO0/c$a;->m:LO0/e$a;

    .line 248
    .line 249
    invoke-static {v3, v4, v15, v13}, LS/x;->a(LS/e$m;LO0/e$a;Lz0/n;I)LS/z;

    .line 250
    .line 251
    .line 252
    move-result-object v3

    .line 253
    iget-wide v4, v15, Lz0/q;->T:J

    .line 254
    .line 255
    invoke-static {v4, v5}, Ljava/lang/Long;->hashCode(J)I

    .line 256
    .line 257
    .line 258
    move-result v4

    .line 259
    invoke-virtual {v15}, Lz0/q;->T()Lz0/J0;

    .line 260
    .line 261
    .line 262
    move-result-object v5

    .line 263
    invoke-static {v0, v15}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 264
    .line 265
    .line 266
    move-result-object v6

    .line 267
    sget-object v7, Lo1/g;->I:Lo1/g$a;

    .line 268
    .line 269
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 270
    .line 271
    .line 272
    sget-object v7, Lo1/g$a;->b:Lo1/E$a;

    .line 273
    .line 274
    invoke-virtual {v15}, Lz0/q;->G()V

    .line 275
    .line 276
    .line 277
    iget-boolean v11, v15, Lz0/q;->S:Z

    .line 278
    .line 279
    if-eqz v11, :cond_16

    .line 280
    .line 281
    invoke-virtual {v15, v7}, Lz0/q;->H(Loi/a;)V

    .line 282
    .line 283
    .line 284
    goto :goto_f

    .line 285
    :cond_16
    invoke-virtual {v15}, Lz0/q;->r()V

    .line 286
    .line 287
    .line 288
    :goto_f
    sget-object v7, Lo1/g$a;->f:Lo1/g$a$c;

    .line 289
    .line 290
    invoke-static {v3, v7, v15}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 291
    .line 292
    .line 293
    sget-object v3, Lo1/g$a;->e:Lo1/g$a$e;

    .line 294
    .line 295
    invoke-static {v5, v3, v15}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 296
    .line 297
    .line 298
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 299
    .line 300
    .line 301
    move-result-object v3

    .line 302
    sget-object v4, Lo1/g$a;->g:Lo1/g$a$b;

    .line 303
    .line 304
    invoke-static {v15, v3, v4}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 305
    .line 306
    .line 307
    sget-object v3, Lo1/g$a;->h:Lo1/g$a$a;

    .line 308
    .line 309
    invoke-static {v15, v3}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 310
    .line 311
    .line 312
    sget-object v3, Lo1/g$a;->d:Lo1/g$a$d;

    .line 313
    .line 314
    invoke-static {v6, v3, v15}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 315
    .line 316
    .line 317
    shr-int/lit8 v3, v19, 0x3

    .line 318
    .line 319
    and-int/lit8 v3, v3, 0xe

    .line 320
    .line 321
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 322
    .line 323
    .line 324
    move-result-object v3

    .line 325
    invoke-interface {v9, v15, v3}, Loi/p;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 326
    .line 327
    .line 328
    shr-int/lit8 v3, v19, 0xc

    .line 329
    .line 330
    and-int/lit8 v6, v3, 0xe

    .line 331
    .line 332
    const/16 v7, 0xe

    .line 333
    .line 334
    const-wide/16 v3, 0x0

    .line 335
    .line 336
    move-object v5, v15

    .line 337
    invoke-static/range {v1 .. v7}, Lw0/O;->a(JJLz0/n;II)Lw0/N;

    .line 338
    .line 339
    .line 340
    move-result-object v11

    .line 341
    sget-object v3, LRb/n;->f:Lz0/E1;

    .line 342
    .line 343
    invoke-virtual {v15, v3}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 344
    .line 345
    .line 346
    move-result-object v3

    .line 347
    check-cast v3, Lbc/f;

    .line 348
    .line 349
    iget-object v3, v3, Lbc/f;->j:La0/g;

    .line 350
    .line 351
    const v4, 0x4c43c98b    # 5.132446E7f

    .line 352
    .line 353
    .line 354
    invoke-virtual {v15, v4}, Lz0/q;->P(I)V

    .line 355
    .line 356
    .line 357
    if-eqz v18, :cond_17

    .line 358
    .line 359
    const v4, 0x7f070610

    .line 360
    .line 361
    .line 362
    invoke-static {v15, v4}, LE1/M;->f(Lz0/n;I)F

    .line 363
    .line 364
    .line 365
    move-result v4

    .line 366
    sget-object v5, LRb/n;->d:Lz0/E1;

    .line 367
    .line 368
    invoke-virtual {v15, v5}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 369
    .line 370
    .line 371
    move-result-object v5

    .line 372
    check-cast v5, Lbc/a;

    .line 373
    .line 374
    iget-wide v5, v5, Lbc/a;->P:J

    .line 375
    .line 376
    invoke-static {v5, v6, v4}, LBd/c;->b(JF)LK/M;

    .line 377
    .line 378
    .line 379
    move-result-object v4

    .line 380
    goto :goto_10

    .line 381
    :cond_17
    const/4 v4, 0x0

    .line 382
    :goto_10
    invoke-virtual {v15, v13}, Lz0/q;->Y(Z)V

    .line 383
    .line 384
    .line 385
    new-instance v5, LSb/J2;

    .line 386
    .line 387
    move-object/from16 v6, p3

    .line 388
    .line 389
    invoke-direct {v5, v6}, LSb/J2;-><init>(LH0/h;)V

    .line 390
    .line 391
    .line 392
    const v7, -0x3b6b7183

    .line 393
    .line 394
    .line 395
    const/4 v12, 0x1

    .line 396
    invoke-static {v7, v12, v5, v15}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 397
    .line 398
    .line 399
    move-result-object v14

    .line 400
    move-object v5, v9

    .line 401
    const/4 v9, 0x0

    .line 402
    move v7, v12

    .line 403
    const/4 v12, 0x0

    .line 404
    const/high16 v16, 0x30000

    .line 405
    .line 406
    const/16 v17, 0x9

    .line 407
    .line 408
    move-object v13, v10

    .line 409
    move-object v10, v3

    .line 410
    move-object v3, v13

    .line 411
    move-object v13, v4

    .line 412
    invoke-static/range {v9 .. v17}, Lw0/T;->a(LO0/i;LV0/f0;Lw0/N;Lw0/P;LK/M;LH0/h;Lz0/n;II)V

    .line 413
    .line 414
    .line 415
    shr-int/lit8 v4, v19, 0x6

    .line 416
    .line 417
    and-int/lit8 v4, v4, 0xe

    .line 418
    .line 419
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 420
    .line 421
    .line 422
    move-result-object v4

    .line 423
    invoke-interface {v3, v15, v4}, Loi/p;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 424
    .line 425
    .line 426
    invoke-virtual {v15, v7}, Lz0/q;->Y(Z)V

    .line 427
    .line 428
    .line 429
    move-wide/from16 v20, v1

    .line 430
    .line 431
    move-object v2, v5

    .line 432
    move-wide/from16 v5, v20

    .line 433
    .line 434
    move-object v1, v0

    .line 435
    move/from16 v7, v18

    .line 436
    .line 437
    :goto_11
    invoke-virtual {v15}, Lz0/q;->a0()Lz0/S0;

    .line 438
    .line 439
    .line 440
    move-result-object v10

    .line 441
    if-eqz v10, :cond_18

    .line 442
    .line 443
    new-instance v0, LSb/I2;

    .line 444
    .line 445
    move-object/from16 v4, p3

    .line 446
    .line 447
    move/from16 v9, p9

    .line 448
    .line 449
    invoke-direct/range {v0 .. v9}, LSb/I2;-><init>(LO0/i;Loi/p;Loi/p;LH0/h;JZII)V

    .line 450
    .line 451
    .line 452
    iput-object v0, v10, Lz0/S0;->d:Loi/p;

    .line 453
    .line 454
    :cond_18
    return-void
.end method
