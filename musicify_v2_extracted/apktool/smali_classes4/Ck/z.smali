.class public final LCk/z;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(LCk/K;Ljava/lang/Object;LO0/i;ZZLH0/h;Lz0/n;I)V
    .locals 17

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
    move-object/from16 v6, p5

    .line 10
    .line 11
    move/from16 v7, p7

    .line 12
    .line 13
    const-string v0, "state"

    .line 14
    .line 15
    invoke-static {v1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    const-string v0, "key"

    .line 19
    .line 20
    invoke-static {v2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    const v0, -0x78e23da6

    .line 24
    .line 25
    .line 26
    move-object/from16 v5, p6

    .line 27
    .line 28
    invoke-interface {v5, v0}, Lz0/n;->i(I)Lz0/q;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    and-int/lit8 v5, v7, 0x6

    .line 33
    .line 34
    if-nez v5, :cond_1

    .line 35
    .line 36
    invoke-virtual {v0, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 37
    .line 38
    .line 39
    move-result v5

    .line 40
    if-eqz v5, :cond_0

    .line 41
    .line 42
    const/4 v5, 0x4

    .line 43
    goto :goto_0

    .line 44
    :cond_0
    const/4 v5, 0x2

    .line 45
    :goto_0
    or-int/2addr v5, v7

    .line 46
    goto :goto_1

    .line 47
    :cond_1
    move v5, v7

    .line 48
    :goto_1
    and-int/lit8 v9, v7, 0x30

    .line 49
    .line 50
    if-nez v9, :cond_3

    .line 51
    .line 52
    invoke-virtual {v0, v2}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 53
    .line 54
    .line 55
    move-result v9

    .line 56
    if-eqz v9, :cond_2

    .line 57
    .line 58
    const/16 v9, 0x20

    .line 59
    .line 60
    goto :goto_2

    .line 61
    :cond_2
    const/16 v9, 0x10

    .line 62
    .line 63
    :goto_2
    or-int/2addr v5, v9

    .line 64
    :cond_3
    and-int/lit16 v9, v7, 0x180

    .line 65
    .line 66
    if-nez v9, :cond_5

    .line 67
    .line 68
    invoke-virtual {v0, v3}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 69
    .line 70
    .line 71
    move-result v9

    .line 72
    if-eqz v9, :cond_4

    .line 73
    .line 74
    const/16 v9, 0x100

    .line 75
    .line 76
    goto :goto_3

    .line 77
    :cond_4
    const/16 v9, 0x80

    .line 78
    .line 79
    :goto_3
    or-int/2addr v5, v9

    .line 80
    :cond_5
    and-int/lit16 v9, v7, 0xc00

    .line 81
    .line 82
    if-nez v9, :cond_7

    .line 83
    .line 84
    invoke-virtual {v0, v4}, Lz0/q;->c(Z)Z

    .line 85
    .line 86
    .line 87
    move-result v9

    .line 88
    if-eqz v9, :cond_6

    .line 89
    .line 90
    const/16 v9, 0x800

    .line 91
    .line 92
    goto :goto_4

    .line 93
    :cond_6
    const/16 v9, 0x400

    .line 94
    .line 95
    :goto_4
    or-int/2addr v5, v9

    .line 96
    :cond_7
    and-int/lit16 v9, v7, 0x6000

    .line 97
    .line 98
    if-nez v9, :cond_9

    .line 99
    .line 100
    move/from16 v9, p4

    .line 101
    .line 102
    invoke-virtual {v0, v9}, Lz0/q;->c(Z)Z

    .line 103
    .line 104
    .line 105
    move-result v11

    .line 106
    if-eqz v11, :cond_8

    .line 107
    .line 108
    const/16 v11, 0x4000

    .line 109
    .line 110
    goto :goto_5

    .line 111
    :cond_8
    const/16 v11, 0x2000

    .line 112
    .line 113
    :goto_5
    or-int/2addr v5, v11

    .line 114
    goto :goto_6

    .line 115
    :cond_9
    move/from16 v9, p4

    .line 116
    .line 117
    :goto_6
    const/high16 v11, 0x30000

    .line 118
    .line 119
    and-int/2addr v11, v7

    .line 120
    if-nez v11, :cond_b

    .line 121
    .line 122
    invoke-virtual {v0, v6}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 123
    .line 124
    .line 125
    move-result v11

    .line 126
    if-eqz v11, :cond_a

    .line 127
    .line 128
    const/high16 v11, 0x20000

    .line 129
    .line 130
    goto :goto_7

    .line 131
    :cond_a
    const/high16 v11, 0x10000

    .line 132
    .line 133
    :goto_7
    or-int/2addr v5, v11

    .line 134
    :cond_b
    const v11, 0x12493

    .line 135
    .line 136
    .line 137
    and-int/2addr v11, v5

    .line 138
    const v12, 0x12492

    .line 139
    .line 140
    .line 141
    if-ne v11, v12, :cond_d

    .line 142
    .line 143
    invoke-virtual {v0}, Lz0/q;->j()Z

    .line 144
    .line 145
    .line 146
    move-result v11

    .line 147
    if-nez v11, :cond_c

    .line 148
    .line 149
    goto :goto_8

    .line 150
    :cond_c
    invoke-virtual {v0}, Lz0/q;->I()V

    .line 151
    .line 152
    .line 153
    goto/16 :goto_e

    .line 154
    .line 155
    :cond_d
    :goto_8
    const v11, -0x7321eaf3

    .line 156
    .line 157
    .line 158
    invoke-virtual {v0, v11}, Lz0/q;->P(I)V

    .line 159
    .line 160
    .line 161
    invoke-virtual {v0}, Lz0/q;->A()Ljava/lang/Object;

    .line 162
    .line 163
    .line 164
    move-result-object v11

    .line 165
    sget-object v12, Lz0/n$a;->a:Lz0/n$a$a;

    .line 166
    .line 167
    if-ne v11, v12, :cond_e

    .line 168
    .line 169
    new-instance v11, LU0/c;

    .line 170
    .line 171
    const-wide/16 v13, 0x0

    .line 172
    .line 173
    invoke-direct {v11, v13, v14}, LU0/c;-><init>(J)V

    .line 174
    .line 175
    .line 176
    invoke-static {v11}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 177
    .line 178
    .line 179
    move-result-object v11

    .line 180
    invoke-virtual {v0, v11}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 181
    .line 182
    .line 183
    :cond_e
    check-cast v11, Lz0/t0;

    .line 184
    .line 185
    const/4 v13, 0x0

    .line 186
    const v14, -0x7321dfc1

    .line 187
    .line 188
    .line 189
    invoke-static {v14, v0, v13}, LJ3/C;->d(ILz0/q;Z)Ljava/lang/Object;

    .line 190
    .line 191
    .line 192
    move-result-object v14

    .line 193
    if-ne v14, v12, :cond_f

    .line 194
    .line 195
    new-instance v14, LCk/v;

    .line 196
    .line 197
    const/4 v15, 0x0

    .line 198
    invoke-direct {v14, v11, v15}, LCk/v;-><init>(Ljava/lang/Object;I)V

    .line 199
    .line 200
    .line 201
    invoke-virtual {v0, v14}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 202
    .line 203
    .line 204
    :cond_f
    check-cast v14, Loi/l;

    .line 205
    .line 206
    invoke-virtual {v0, v13}, Lz0/q;->Y(Z)V

    .line 207
    .line 208
    .line 209
    invoke-static {v3, v14}, Lm1/n0;->a(LO0/i;Loi/l;)LO0/i;

    .line 210
    .line 211
    .line 212
    move-result-object v14

    .line 213
    sget-object v15, LO0/c$a;->a:LO0/e;

    .line 214
    .line 215
    invoke-static {v15, v13}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 216
    .line 217
    .line 218
    move-result-object v15

    .line 219
    invoke-interface {v0}, Lz0/n;->K()I

    .line 220
    .line 221
    .line 222
    move-result v10

    .line 223
    invoke-virtual {v0}, Lz0/q;->T()Lz0/J0;

    .line 224
    .line 225
    .line 226
    move-result-object v13

    .line 227
    invoke-static {v14, v0}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 228
    .line 229
    .line 230
    move-result-object v14

    .line 231
    sget-object v16, Lo1/g;->I:Lo1/g$a;

    .line 232
    .line 233
    invoke-virtual/range {v16 .. v16}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 234
    .line 235
    .line 236
    sget-object v8, Lo1/g$a;->b:Lo1/E$a;

    .line 237
    .line 238
    invoke-virtual {v0}, Lz0/q;->G()V

    .line 239
    .line 240
    .line 241
    iget-boolean v3, v0, Lz0/q;->S:Z

    .line 242
    .line 243
    if-eqz v3, :cond_10

    .line 244
    .line 245
    invoke-virtual {v0, v8}, Lz0/q;->H(Loi/a;)V

    .line 246
    .line 247
    .line 248
    goto :goto_9

    .line 249
    :cond_10
    invoke-virtual {v0}, Lz0/q;->r()V

    .line 250
    .line 251
    .line 252
    :goto_9
    sget-object v3, Lo1/g$a;->f:Lo1/g$a$c;

    .line 253
    .line 254
    invoke-static {v15, v3, v0}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 255
    .line 256
    .line 257
    sget-object v3, Lo1/g$a;->e:Lo1/g$a$e;

    .line 258
    .line 259
    invoke-static {v13, v3, v0}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 260
    .line 261
    .line 262
    sget-object v3, Lo1/g$a;->g:Lo1/g$a$b;

    .line 263
    .line 264
    iget-boolean v8, v0, Lz0/q;->S:Z

    .line 265
    .line 266
    if-nez v8, :cond_11

    .line 267
    .line 268
    invoke-virtual {v0}, Lz0/q;->A()Ljava/lang/Object;

    .line 269
    .line 270
    .line 271
    move-result-object v8

    .line 272
    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 273
    .line 274
    .line 275
    move-result-object v13

    .line 276
    invoke-static {v8, v13}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 277
    .line 278
    .line 279
    move-result v8

    .line 280
    if-nez v8, :cond_12

    .line 281
    .line 282
    :cond_11
    invoke-static {v10, v0, v10, v3}, LF9/b;->b(ILz0/q;ILo1/g$a$b;)V

    .line 283
    .line 284
    .line 285
    :cond_12
    sget-object v3, Lo1/g$a;->d:Lo1/g$a$d;

    .line 286
    .line 287
    invoke-static {v14, v3, v0}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 288
    .line 289
    .line 290
    const v3, 0x33f9dece

    .line 291
    .line 292
    .line 293
    invoke-virtual {v0, v3}, Lz0/q;->P(I)V

    .line 294
    .line 295
    .line 296
    and-int/lit8 v3, v5, 0xe

    .line 297
    .line 298
    const/4 v8, 0x1

    .line 299
    const/4 v10, 0x4

    .line 300
    if-ne v3, v10, :cond_13

    .line 301
    .line 302
    move v10, v8

    .line 303
    goto :goto_a

    .line 304
    :cond_13
    const/4 v10, 0x0

    .line 305
    :goto_a
    invoke-virtual {v0, v2}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 306
    .line 307
    .line 308
    move-result v13

    .line 309
    or-int/2addr v10, v13

    .line 310
    invoke-virtual {v0}, Lz0/q;->A()Ljava/lang/Object;

    .line 311
    .line 312
    .line 313
    move-result-object v13

    .line 314
    if-nez v10, :cond_14

    .line 315
    .line 316
    if-ne v13, v12, :cond_15

    .line 317
    .line 318
    :cond_14
    new-instance v13, LCk/t;

    .line 319
    .line 320
    new-instance v10, LCk/w;

    .line 321
    .line 322
    const/4 v14, 0x0

    .line 323
    invoke-direct {v10, v11, v14}, LCk/w;-><init>(Lz0/t0;I)V

    .line 324
    .line 325
    .line 326
    invoke-direct {v13, v1, v2, v10}, LCk/t;-><init>(LCk/K;Ljava/lang/Object;LCk/w;)V

    .line 327
    .line 328
    .line 329
    invoke-virtual {v0, v13}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 330
    .line 331
    .line 332
    :cond_15
    check-cast v13, LCk/t;

    .line 333
    .line 334
    const/4 v10, 0x0

    .line 335
    invoke-virtual {v0, v10}, Lz0/q;->Y(Z)V

    .line 336
    .line 337
    .line 338
    invoke-static {v9}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 339
    .line 340
    .line 341
    move-result-object v10

    .line 342
    shr-int/lit8 v11, v5, 0x9

    .line 343
    .line 344
    and-int/lit16 v11, v11, 0x3f0

    .line 345
    .line 346
    invoke-static {v11}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 347
    .line 348
    .line 349
    move-result-object v11

    .line 350
    invoke-virtual {v6, v13, v10, v0, v11}, LH0/h;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 351
    .line 352
    .line 353
    invoke-virtual {v0, v8}, Lz0/q;->Y(Z)V

    .line 354
    .line 355
    .line 356
    iget-object v10, v1, LCk/K;->r:Ljava/util/HashSet;

    .line 357
    .line 358
    invoke-static {v4}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 359
    .line 360
    .line 361
    move-result-object v11

    .line 362
    const v13, -0x7321aae9

    .line 363
    .line 364
    .line 365
    invoke-virtual {v0, v13}, Lz0/q;->P(I)V

    .line 366
    .line 367
    .line 368
    and-int/lit16 v5, v5, 0x1c00

    .line 369
    .line 370
    const/16 v13, 0x800

    .line 371
    .line 372
    if-ne v5, v13, :cond_16

    .line 373
    .line 374
    move v5, v8

    .line 375
    :goto_b
    const/4 v13, 0x4

    .line 376
    goto :goto_c

    .line 377
    :cond_16
    const/4 v5, 0x0

    .line 378
    goto :goto_b

    .line 379
    :goto_c
    if-ne v3, v13, :cond_17

    .line 380
    .line 381
    goto :goto_d

    .line 382
    :cond_17
    const/4 v8, 0x0

    .line 383
    :goto_d
    or-int v3, v5, v8

    .line 384
    .line 385
    invoke-virtual {v0, v2}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 386
    .line 387
    .line 388
    move-result v5

    .line 389
    or-int/2addr v3, v5

    .line 390
    invoke-virtual {v0}, Lz0/q;->A()Ljava/lang/Object;

    .line 391
    .line 392
    .line 393
    move-result-object v5

    .line 394
    if-nez v3, :cond_18

    .line 395
    .line 396
    if-ne v5, v12, :cond_19

    .line 397
    .line 398
    :cond_18
    new-instance v5, LCk/y;

    .line 399
    .line 400
    const/4 v3, 0x0

    .line 401
    invoke-direct {v5, v4, v1, v2, v3}, LCk/y;-><init>(ZLCk/K;Ljava/lang/Object;Lkotlin/coroutines/Continuation;)V

    .line 402
    .line 403
    .line 404
    invoke-virtual {v0, v5}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 405
    .line 406
    .line 407
    :cond_19
    check-cast v5, Loi/p;

    .line 408
    .line 409
    const/4 v3, 0x0

    .line 410
    invoke-virtual {v0, v3}, Lz0/q;->Y(Z)V

    .line 411
    .line 412
    .line 413
    invoke-static {v10, v11, v5, v0}, Lz0/V;->f(Ljava/lang/Object;Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 414
    .line 415
    .line 416
    :goto_e
    invoke-virtual {v0}, Lz0/q;->a0()Lz0/S0;

    .line 417
    .line 418
    .line 419
    move-result-object v8

    .line 420
    if-eqz v8, :cond_1a

    .line 421
    .line 422
    new-instance v0, LCk/x;

    .line 423
    .line 424
    move-object/from16 v3, p2

    .line 425
    .line 426
    move v5, v9

    .line 427
    invoke-direct/range {v0 .. v7}, LCk/x;-><init>(LCk/K;Ljava/lang/Object;LO0/i;ZZLH0/h;I)V

    .line 428
    .line 429
    .line 430
    iput-object v0, v8, Lz0/S0;->d:Loi/p;

    .line 431
    .line 432
    :cond_1a
    return-void
.end method
