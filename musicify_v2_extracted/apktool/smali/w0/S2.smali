.class public final Lw0/S2;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(Loi/a;JLw0/O2;LI/c;LH0/h;Lz0/n;I)V
    .locals 20

    .line 1
    move-object/from16 v9, p4

    .line 2
    .line 3
    move-object/from16 v11, p5

    .line 4
    .line 5
    move/from16 v12, p7

    .line 6
    .line 7
    const/4 v13, 0x1

    .line 8
    const/16 v0, 0x30

    .line 9
    .line 10
    const v1, 0x2db43478

    .line 11
    .line 12
    .line 13
    move-object/from16 v2, p6

    .line 14
    .line 15
    invoke-interface {v2, v1}, Lz0/n;->i(I)Lz0/q;

    .line 16
    .line 17
    .line 18
    move-result-object v14

    .line 19
    and-int/lit8 v1, v12, 0x6

    .line 20
    .line 21
    if-nez v1, :cond_1

    .line 22
    .line 23
    move-object/from16 v1, p0

    .line 24
    .line 25
    invoke-virtual {v14, v1}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 26
    .line 27
    .line 28
    move-result v2

    .line 29
    if-eqz v2, :cond_0

    .line 30
    .line 31
    const/4 v2, 0x4

    .line 32
    goto :goto_0

    .line 33
    :cond_0
    const/4 v2, 0x2

    .line 34
    :goto_0
    or-int/2addr v2, v12

    .line 35
    goto :goto_1

    .line 36
    :cond_1
    move-object/from16 v1, p0

    .line 37
    .line 38
    move v2, v12

    .line 39
    :goto_1
    and-int/lit8 v3, v12, 0x30

    .line 40
    .line 41
    move-wide/from16 v6, p1

    .line 42
    .line 43
    if-nez v3, :cond_3

    .line 44
    .line 45
    invoke-virtual {v14, v6, v7}, Lz0/q;->f(J)Z

    .line 46
    .line 47
    .line 48
    move-result v3

    .line 49
    if-eqz v3, :cond_2

    .line 50
    .line 51
    const/16 v3, 0x20

    .line 52
    .line 53
    goto :goto_2

    .line 54
    :cond_2
    const/16 v3, 0x10

    .line 55
    .line 56
    :goto_2
    or-int/2addr v2, v3

    .line 57
    :cond_3
    and-int/lit16 v3, v12, 0x180

    .line 58
    .line 59
    if-nez v3, :cond_5

    .line 60
    .line 61
    move-object/from16 v3, p3

    .line 62
    .line 63
    invoke-virtual {v14, v3}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 64
    .line 65
    .line 66
    move-result v8

    .line 67
    if-eqz v8, :cond_4

    .line 68
    .line 69
    const/16 v8, 0x100

    .line 70
    .line 71
    goto :goto_3

    .line 72
    :cond_4
    const/16 v8, 0x80

    .line 73
    .line 74
    :goto_3
    or-int/2addr v2, v8

    .line 75
    goto :goto_4

    .line 76
    :cond_5
    move-object/from16 v3, p3

    .line 77
    .line 78
    :goto_4
    and-int/lit16 v8, v12, 0xc00

    .line 79
    .line 80
    if-nez v8, :cond_8

    .line 81
    .line 82
    and-int/lit16 v8, v12, 0x1000

    .line 83
    .line 84
    if-nez v8, :cond_6

    .line 85
    .line 86
    invoke-virtual {v14, v9}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 87
    .line 88
    .line 89
    move-result v8

    .line 90
    goto :goto_5

    .line 91
    :cond_6
    invoke-virtual {v14, v9}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 92
    .line 93
    .line 94
    move-result v8

    .line 95
    :goto_5
    if-eqz v8, :cond_7

    .line 96
    .line 97
    const/16 v8, 0x800

    .line 98
    .line 99
    goto :goto_6

    .line 100
    :cond_7
    const/16 v8, 0x400

    .line 101
    .line 102
    :goto_6
    or-int/2addr v2, v8

    .line 103
    :cond_8
    and-int/lit16 v8, v12, 0x6000

    .line 104
    .line 105
    if-nez v8, :cond_a

    .line 106
    .line 107
    invoke-virtual {v14, v11}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 108
    .line 109
    .line 110
    move-result v8

    .line 111
    if-eqz v8, :cond_9

    .line 112
    .line 113
    const/16 v8, 0x4000

    .line 114
    .line 115
    goto :goto_7

    .line 116
    :cond_9
    const/16 v8, 0x2000

    .line 117
    .line 118
    :goto_7
    or-int/2addr v2, v8

    .line 119
    :cond_a
    and-int/lit16 v8, v2, 0x2493

    .line 120
    .line 121
    const/16 v10, 0x2492

    .line 122
    .line 123
    const/4 v15, 0x0

    .line 124
    if-eq v8, v10, :cond_b

    .line 125
    .line 126
    move v8, v13

    .line 127
    goto :goto_8

    .line 128
    :cond_b
    move v8, v15

    .line 129
    :goto_8
    and-int/lit8 v10, v2, 0x1

    .line 130
    .line 131
    invoke-virtual {v14, v10, v8}, Lz0/q;->s(IZ)Z

    .line 132
    .line 133
    .line 134
    move-result v8

    .line 135
    if-eqz v8, :cond_17

    .line 136
    .line 137
    sget-object v8, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->f:Lz0/E1;

    .line 138
    .line 139
    invoke-virtual {v14, v8}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 140
    .line 141
    .line 142
    move-result-object v8

    .line 143
    check-cast v8, Landroid/view/View;

    .line 144
    .line 145
    sget-object v10, Lp1/o0;->h:Lz0/E1;

    .line 146
    .line 147
    invoke-virtual {v14, v10}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 148
    .line 149
    .line 150
    move-result-object v10

    .line 151
    check-cast v10, LO1/c;

    .line 152
    .line 153
    sget-object v4, Lp1/o0;->n:Lz0/E1;

    .line 154
    .line 155
    invoke-virtual {v14, v4}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 156
    .line 157
    .line 158
    move-result-object v4

    .line 159
    check-cast v4, LO1/n;

    .line 160
    .line 161
    invoke-virtual {v14}, Lz0/q;->L()Lz0/q$b;

    .line 162
    .line 163
    .line 164
    move-result-object v13

    .line 165
    invoke-static {v11, v14}, LC4/f;->j(Ljava/lang/Object;Lz0/n;)Lz0/t0;

    .line 166
    .line 167
    .line 168
    move-result-object v0

    .line 169
    new-array v5, v15, [Ljava/lang/Object;

    .line 170
    .line 171
    invoke-virtual {v14}, Lz0/q;->A()Ljava/lang/Object;

    .line 172
    .line 173
    .line 174
    move-result-object v15

    .line 175
    sget-object v11, Lz0/n$a;->a:Lz0/n$a$a;

    .line 176
    .line 177
    if-ne v15, v11, :cond_c

    .line 178
    .line 179
    new-instance v15, LSa/G;

    .line 180
    .line 181
    move-object/from16 v17, v0

    .line 182
    .line 183
    const/16 v0, 0xa

    .line 184
    .line 185
    invoke-direct {v15, v0}, LSa/G;-><init>(I)V

    .line 186
    .line 187
    .line 188
    invoke-virtual {v14, v15}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 189
    .line 190
    .line 191
    goto :goto_9

    .line 192
    :cond_c
    move-object/from16 v17, v0

    .line 193
    .line 194
    :goto_9
    check-cast v15, Loi/a;

    .line 195
    .line 196
    const/16 v0, 0x30

    .line 197
    .line 198
    invoke-static {v5, v15, v14, v0}, LL0/d;->d([Ljava/lang/Object;Loi/a;Lz0/n;I)Ljava/lang/Object;

    .line 199
    .line 200
    .line 201
    move-result-object v0

    .line 202
    check-cast v0, Ljava/util/UUID;

    .line 203
    .line 204
    invoke-virtual {v14}, Lz0/q;->A()Ljava/lang/Object;

    .line 205
    .line 206
    .line 207
    move-result-object v5

    .line 208
    if-ne v5, v11, :cond_d

    .line 209
    .line 210
    sget-object v5, Lz0/V;->a:Lz0/S;

    .line 211
    .line 212
    invoke-virtual {v14}, Lz0/q;->p()Lei/e;

    .line 213
    .line 214
    .line 215
    move-result-object v5

    .line 216
    invoke-static {v5, v14}, LI/B0;->f(Lei/e;Lz0/q;)Lz0/e1;

    .line 217
    .line 218
    .line 219
    move-result-object v5

    .line 220
    :cond_d
    check-cast v5, LNj/G;

    .line 221
    .line 222
    invoke-virtual {v14, v8}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 223
    .line 224
    .line 225
    move-result v15

    .line 226
    invoke-virtual {v14, v10}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 227
    .line 228
    .line 229
    move-result v16

    .line 230
    or-int v15, v15, v16

    .line 231
    .line 232
    move-object/from16 v16, v0

    .line 233
    .line 234
    invoke-virtual {v14}, Lz0/q;->A()Ljava/lang/Object;

    .line 235
    .line 236
    .line 237
    move-result-object v0

    .line 238
    if-nez v15, :cond_f

    .line 239
    .line 240
    if-ne v0, v11, :cond_e

    .line 241
    .line 242
    goto :goto_a

    .line 243
    :cond_e
    move v15, v2

    .line 244
    move-object v8, v4

    .line 245
    const/4 v4, 0x1

    .line 246
    goto :goto_b

    .line 247
    :cond_f
    :goto_a
    new-instance v0, Lw0/p2;

    .line 248
    .line 249
    move v15, v2

    .line 250
    move-object v2, v3

    .line 251
    move-object/from16 v12, v17

    .line 252
    .line 253
    move-wide/from16 v18, v6

    .line 254
    .line 255
    move-object v6, v4

    .line 256
    move-wide/from16 v3, v18

    .line 257
    .line 258
    move-object v7, v10

    .line 259
    move-object v10, v5

    .line 260
    move-object v5, v8

    .line 261
    move-object/from16 v8, v16

    .line 262
    .line 263
    invoke-direct/range {v0 .. v10}, Lw0/p2;-><init>(Loi/a;Lw0/O2;JLandroid/view/View;LO1/n;LO1/c;Ljava/util/UUID;LI/c;LNj/G;)V

    .line 264
    .line 265
    .line 266
    move-object v8, v6

    .line 267
    new-instance v1, Lw0/R2;

    .line 268
    .line 269
    invoke-direct {v1, v12}, Lw0/R2;-><init>(Lz0/t0;)V

    .line 270
    .line 271
    .line 272
    new-instance v2, LH0/h;

    .line 273
    .line 274
    const v3, -0x3eaaaf9b

    .line 275
    .line 276
    .line 277
    const/4 v4, 0x1

    .line 278
    invoke-direct {v2, v3, v1, v4}, LH0/h;-><init>(ILjava/lang/Object;Z)V

    .line 279
    .line 280
    .line 281
    iget-object v1, v0, Lw0/p2;->h:Lw0/o2;

    .line 282
    .line 283
    invoke-virtual {v1, v13}, Lp1/a;->setParentCompositionContext(Lz0/x;)V

    .line 284
    .line 285
    .line 286
    iget-object v3, v1, Lw0/o2;->l:Lz0/C0;

    .line 287
    .line 288
    invoke-virtual {v3, v2}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 289
    .line 290
    .line 291
    iput-boolean v4, v1, Lw0/o2;->x:Z

    .line 292
    .line 293
    invoke-virtual {v1}, Lp1/a;->c()V

    .line 294
    .line 295
    .line 296
    invoke-virtual {v14, v0}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 297
    .line 298
    .line 299
    :goto_b
    move-object v3, v0

    .line 300
    check-cast v3, Lw0/p2;

    .line 301
    .line 302
    invoke-virtual {v14, v3}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 303
    .line 304
    .line 305
    move-result v0

    .line 306
    invoke-virtual {v14}, Lz0/q;->A()Ljava/lang/Object;

    .line 307
    .line 308
    .line 309
    move-result-object v1

    .line 310
    if-nez v0, :cond_10

    .line 311
    .line 312
    if-ne v1, v11, :cond_11

    .line 313
    .line 314
    :cond_10
    new-instance v1, LSb/F5;

    .line 315
    .line 316
    const/16 v0, 0xc

    .line 317
    .line 318
    invoke-direct {v1, v3, v0}, LSb/F5;-><init>(Ljava/lang/Object;I)V

    .line 319
    .line 320
    .line 321
    invoke-virtual {v14, v1}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 322
    .line 323
    .line 324
    :cond_11
    check-cast v1, Loi/l;

    .line 325
    .line 326
    invoke-static {v3, v1, v14}, Lz0/V;->c(Ljava/lang/Object;Loi/l;Lz0/n;)V

    .line 327
    .line 328
    .line 329
    invoke-virtual {v14, v3}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 330
    .line 331
    .line 332
    move-result v0

    .line 333
    and-int/lit8 v1, v15, 0xe

    .line 334
    .line 335
    const/4 v2, 0x4

    .line 336
    if-ne v1, v2, :cond_12

    .line 337
    .line 338
    move v1, v4

    .line 339
    goto :goto_c

    .line 340
    :cond_12
    const/4 v1, 0x0

    .line 341
    :goto_c
    or-int/2addr v0, v1

    .line 342
    and-int/lit16 v1, v15, 0x380

    .line 343
    .line 344
    const/16 v2, 0x100

    .line 345
    .line 346
    if-ne v1, v2, :cond_13

    .line 347
    .line 348
    move v1, v4

    .line 349
    goto :goto_d

    .line 350
    :cond_13
    const/4 v1, 0x0

    .line 351
    :goto_d
    or-int/2addr v0, v1

    .line 352
    and-int/lit8 v1, v15, 0x70

    .line 353
    .line 354
    const/16 v2, 0x20

    .line 355
    .line 356
    if-ne v1, v2, :cond_14

    .line 357
    .line 358
    move v13, v4

    .line 359
    goto :goto_e

    .line 360
    :cond_14
    const/4 v13, 0x0

    .line 361
    :goto_e
    or-int/2addr v0, v13

    .line 362
    invoke-virtual {v8}, Ljava/lang/Enum;->ordinal()I

    .line 363
    .line 364
    .line 365
    move-result v1

    .line 366
    invoke-virtual {v14, v1}, Lz0/q;->e(I)Z

    .line 367
    .line 368
    .line 369
    move-result v1

    .line 370
    or-int/2addr v0, v1

    .line 371
    invoke-virtual {v14}, Lz0/q;->A()Ljava/lang/Object;

    .line 372
    .line 373
    .line 374
    move-result-object v1

    .line 375
    if-nez v0, :cond_15

    .line 376
    .line 377
    if-ne v1, v11, :cond_16

    .line 378
    .line 379
    :cond_15
    new-instance v2, Lw0/P2;

    .line 380
    .line 381
    move-object/from16 v4, p0

    .line 382
    .line 383
    move-wide/from16 v6, p1

    .line 384
    .line 385
    move-object/from16 v5, p3

    .line 386
    .line 387
    invoke-direct/range {v2 .. v8}, Lw0/P2;-><init>(Lw0/p2;Loi/a;Lw0/O2;JLO1/n;)V

    .line 388
    .line 389
    .line 390
    invoke-virtual {v14, v2}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 391
    .line 392
    .line 393
    move-object v1, v2

    .line 394
    :cond_16
    check-cast v1, Loi/a;

    .line 395
    .line 396
    invoke-virtual {v14, v1}, Lz0/q;->D(Loi/a;)V

    .line 397
    .line 398
    .line 399
    goto :goto_f

    .line 400
    :cond_17
    invoke-virtual {v14}, Lz0/q;->I()V

    .line 401
    .line 402
    .line 403
    :goto_f
    invoke-virtual {v14}, Lz0/q;->a0()Lz0/S0;

    .line 404
    .line 405
    .line 406
    move-result-object v8

    .line 407
    if-eqz v8, :cond_18

    .line 408
    .line 409
    new-instance v0, Lw0/Q2;

    .line 410
    .line 411
    move-object/from16 v1, p0

    .line 412
    .line 413
    move-wide/from16 v2, p1

    .line 414
    .line 415
    move-object/from16 v4, p3

    .line 416
    .line 417
    move-object/from16 v5, p4

    .line 418
    .line 419
    move-object/from16 v6, p5

    .line 420
    .line 421
    move/from16 v7, p7

    .line 422
    .line 423
    invoke-direct/range {v0 .. v7}, Lw0/Q2;-><init>(Loi/a;JLw0/O2;LI/c;LH0/h;I)V

    .line 424
    .line 425
    .line 426
    iput-object v0, v8, Lz0/S0;->d:Loi/p;

    .line 427
    .line 428
    :cond_18
    return-void
.end method
