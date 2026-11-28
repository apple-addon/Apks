.class public final Lb0/T1;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field public final a:Lz0/C0;

.field public b:Lz1/c;

.field public final c:LM0/q;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LM0/q<",
            "Loi/l<",
            "Lb0/h1;",
            "Lkotlin/Unit;",
            ">;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lz1/c;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    invoke-static {v0}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iput-object v0, p0, Lb0/T1;->a:Lz0/C0;

    .line 10
    .line 11
    new-instance v0, LNj/B;

    .line 12
    .line 13
    const/4 v1, 0x3

    .line 14
    invoke-direct {v0, v1}, LNj/B;-><init>(I)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p1, v0}, Lz1/c;->a(Loi/l;)Lz1/c;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    iput-object p1, p0, Lb0/T1;->b:Lz1/c;

    .line 22
    .line 23
    new-instance p1, LM0/q;

    .line 24
    .line 25
    invoke-direct {p1}, LM0/q;-><init>()V

    .line 26
    .line 27
    .line 28
    iput-object p1, p0, Lb0/T1;->c:LM0/q;

    .line 29
    .line 30
    return-void
.end method

.method public static c(Lz1/c$d;Lz1/Q;)Lz1/c$d;
    .locals 3

    .line 1
    iget-object p1, p1, Lz1/Q;->b:Lz1/s;

    .line 2
    .line 3
    iget v0, p1, Lz1/s;->f:I

    .line 4
    .line 5
    add-int/lit8 v0, v0, -0x1

    .line 6
    .line 7
    const/4 v1, 0x0

    .line 8
    invoke-virtual {p1, v0, v1}, Lz1/s;->c(IZ)I

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    const/4 v0, 0x0

    .line 13
    iget v2, p0, Lz1/c$d;->b:I

    .line 14
    .line 15
    if-ge v2, p1, :cond_0

    .line 16
    .line 17
    iget v2, p0, Lz1/c$d;->c:I

    .line 18
    .line 19
    invoke-static {v2, p1}, Ljava/lang/Math;->min(II)I

    .line 20
    .line 21
    .line 22
    move-result p1

    .line 23
    const/16 v2, 0xb

    .line 24
    .line 25
    invoke-static {p0, v0, v1, p1, v2}, Lz1/c$d;->a(Lz1/c$d;Lz1/c$a;III)Lz1/c$d;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    return-object p0

    .line 30
    :cond_0
    return-object v0
.end method


# virtual methods
.method public final a(Lz0/n;I)V
    .locals 25

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move/from16 v1, p2

    .line 4
    .line 5
    const v2, 0x44d294da

    .line 6
    .line 7
    .line 8
    move-object/from16 v3, p1

    .line 9
    .line 10
    invoke-interface {v3, v2}, Lz0/n;->i(I)Lz0/q;

    .line 11
    .line 12
    .line 13
    move-result-object v2

    .line 14
    invoke-virtual {v2, v0}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    move-result v3

    .line 18
    const/4 v5, 0x2

    .line 19
    if-eqz v3, :cond_0

    .line 20
    .line 21
    const/4 v3, 0x4

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    move v3, v5

    .line 24
    :goto_0
    or-int/2addr v3, v1

    .line 25
    and-int/lit8 v6, v3, 0x3

    .line 26
    .line 27
    const/4 v8, 0x0

    .line 28
    if-eq v6, v5, :cond_1

    .line 29
    .line 30
    const/4 v6, 0x1

    .line 31
    goto :goto_1

    .line 32
    :cond_1
    move v6, v8

    .line 33
    :goto_1
    and-int/lit8 v9, v3, 0x1

    .line 34
    .line 35
    invoke-virtual {v2, v9, v6}, Lz0/q;->s(IZ)Z

    .line 36
    .line 37
    .line 38
    move-result v6

    .line 39
    if-eqz v6, :cond_14

    .line 40
    .line 41
    sget-object v6, Lp1/o0;->r:Lz0/E1;

    .line 42
    .line 43
    invoke-virtual {v2, v6}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    move-result-object v6

    .line 47
    check-cast v6, Lp1/g1;

    .line 48
    .line 49
    iget-object v9, v0, Lb0/T1;->b:Lz1/c;

    .line 50
    .line 51
    iget-object v10, v9, Lz1/c;->b:Ljava/lang/String;

    .line 52
    .line 53
    invoke-virtual {v10}, Ljava/lang/String;->length()I

    .line 54
    .line 55
    .line 56
    move-result v10

    .line 57
    invoke-virtual {v9, v10}, Lz1/c;->b(I)Ljava/util/List;

    .line 58
    .line 59
    .line 60
    move-result-object v9

    .line 61
    move-object v10, v9

    .line 62
    check-cast v10, Ljava/util/Collection;

    .line 63
    .line 64
    invoke-interface {v10}, Ljava/util/Collection;->size()I

    .line 65
    .line 66
    .line 67
    move-result v10

    .line 68
    move v11, v8

    .line 69
    :goto_2
    if-ge v11, v10, :cond_15

    .line 70
    .line 71
    invoke-interface {v9, v11}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 72
    .line 73
    .line 74
    move-result-object v12

    .line 75
    check-cast v12, Lz1/c$d;

    .line 76
    .line 77
    iget v13, v12, Lz1/c$d;->b:I

    .line 78
    .line 79
    iget v14, v12, Lz1/c$d;->c:I

    .line 80
    .line 81
    const v15, 0x2aaf473e

    .line 82
    .line 83
    .line 84
    if-eq v13, v14, :cond_13

    .line 85
    .line 86
    const v13, 0x2b3dee17

    .line 87
    .line 88
    .line 89
    invoke-virtual {v2, v13}, Lz0/q;->P(I)V

    .line 90
    .line 91
    .line 92
    invoke-virtual {v2}, Lz0/q;->A()Ljava/lang/Object;

    .line 93
    .line 94
    .line 95
    move-result-object v13

    .line 96
    sget-object v14, Lz0/n$a;->a:Lz0/n$a$a;

    .line 97
    .line 98
    if-ne v13, v14, :cond_2

    .line 99
    .line 100
    invoke-static {v2}, LJ3/j;->c(Lz0/q;)LQ/l;

    .line 101
    .line 102
    .line 103
    move-result-object v13

    .line 104
    :cond_2
    check-cast v13, LQ/k;

    .line 105
    .line 106
    const/16 p1, 0x4

    .line 107
    .line 108
    sget-object v4, LO0/i$a;->a:LO0/i$a;

    .line 109
    .line 110
    move/from16 v23, v5

    .line 111
    .line 112
    new-instance v5, LV/z;

    .line 113
    .line 114
    const/16 v24, 0x1

    .line 115
    .line 116
    const/4 v7, 0x1

    .line 117
    invoke-direct {v5, v0, v7, v12}, LV/z;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 118
    .line 119
    .line 120
    invoke-static {v4, v5}, LV0/L;->a(LO0/i;Loi/l;)LO0/i;

    .line 121
    .line 122
    .line 123
    move-result-object v4

    .line 124
    invoke-virtual {v2}, Lz0/q;->A()Ljava/lang/Object;

    .line 125
    .line 126
    .line 127
    move-result-object v5

    .line 128
    if-ne v5, v14, :cond_3

    .line 129
    .line 130
    new-instance v5, LBa/q;

    .line 131
    .line 132
    const/4 v7, 0x2

    .line 133
    invoke-direct {v5, v7}, LBa/q;-><init>(I)V

    .line 134
    .line 135
    .line 136
    invoke-virtual {v2, v5}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 137
    .line 138
    .line 139
    :cond_3
    check-cast v5, Loi/l;

    .line 140
    .line 141
    invoke-static {v4, v8, v5}, Lw1/v;->b(LO0/i;ZLoi/l;)LO0/i;

    .line 142
    .line 143
    .line 144
    move-result-object v4

    .line 145
    new-instance v5, Lb0/Y1;

    .line 146
    .line 147
    new-instance v7, Lb0/S1;

    .line 148
    .line 149
    invoke-direct {v7, v0, v12}, Lb0/S1;-><init>(Lb0/T1;Lz1/c$d;)V

    .line 150
    .line 151
    .line 152
    invoke-direct {v5, v7}, Lb0/Y1;-><init>(Lb0/S1;)V

    .line 153
    .line 154
    .line 155
    invoke-interface {v4, v5}, LO0/i;->d1(LO0/i;)LO0/i;

    .line 156
    .line 157
    .line 158
    move-result-object v4

    .line 159
    invoke-static {v4, v13}, LK/s0;->a(LO0/i;LQ/k;)LO0/i;

    .line 160
    .line 161
    .line 162
    move-result-object v4

    .line 163
    sget-object v5, Li1/t;->a:Li1/t$a;

    .line 164
    .line 165
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 166
    .line 167
    .line 168
    sget-object v5, Li1/v;->c:Li1/b;

    .line 169
    .line 170
    invoke-static {v4, v5}, LQd/b;->h(LO0/i;Li1/b;)LO0/i;

    .line 171
    .line 172
    .line 173
    move-result-object v16

    .line 174
    invoke-virtual {v2, v0}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 175
    .line 176
    .line 177
    move-result v4

    .line 178
    invoke-virtual {v2, v12}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 179
    .line 180
    .line 181
    move-result v5

    .line 182
    or-int/2addr v4, v5

    .line 183
    invoke-virtual {v2, v6}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 184
    .line 185
    .line 186
    move-result v5

    .line 187
    or-int/2addr v4, v5

    .line 188
    invoke-virtual {v2}, Lz0/q;->A()Ljava/lang/Object;

    .line 189
    .line 190
    .line 191
    move-result-object v5

    .line 192
    if-nez v4, :cond_4

    .line 193
    .line 194
    if-ne v5, v14, :cond_5

    .line 195
    .line 196
    :cond_4
    new-instance v5, Lb0/P1;

    .line 197
    .line 198
    const/4 v4, 0x0

    .line 199
    invoke-direct {v5, v0, v12, v6, v4}, Lb0/P1;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 200
    .line 201
    .line 202
    invoke-virtual {v2, v5}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 203
    .line 204
    .line 205
    :cond_5
    move-object/from16 v21, v5

    .line 206
    .line 207
    check-cast v21, Loi/a;

    .line 208
    .line 209
    const/16 v19, 0x0

    .line 210
    .line 211
    const/16 v20, 0x0

    .line 212
    .line 213
    const/16 v18, 0x0

    .line 214
    .line 215
    const/16 v22, 0x1fc

    .line 216
    .line 217
    move-object/from16 v17, v13

    .line 218
    .line 219
    invoke-static/range {v16 .. v22}, LK/U;->d(LO0/i;LQ/k;Lw0/D3;ZLoi/a;Loi/a;I)LO0/i;

    .line 220
    .line 221
    .line 222
    move-result-object v4

    .line 223
    invoke-static {v4, v2, v8}, LS/l;->a(LO0/i;Lz0/n;I)V

    .line 224
    .line 225
    .line 226
    iget-object v4, v12, Lz1/c$d;->a:Ljava/lang/Object;

    .line 227
    .line 228
    check-cast v4, Lz1/o;

    .line 229
    .line 230
    invoke-virtual {v4}, Lz1/o;->b()Lz1/S;

    .line 231
    .line 232
    .line 233
    move-result-object v5

    .line 234
    if-eqz v5, :cond_12

    .line 235
    .line 236
    iget-object v7, v5, Lz1/S;->a:Lz1/L;

    .line 237
    .line 238
    if-nez v7, :cond_6

    .line 239
    .line 240
    iget-object v7, v5, Lz1/S;->b:Lz1/L;

    .line 241
    .line 242
    if-nez v7, :cond_6

    .line 243
    .line 244
    iget-object v7, v5, Lz1/S;->c:Lz1/L;

    .line 245
    .line 246
    if-nez v7, :cond_6

    .line 247
    .line 248
    iget-object v5, v5, Lz1/S;->d:Lz1/L;

    .line 249
    .line 250
    if-nez v5, :cond_6

    .line 251
    .line 252
    goto/16 :goto_a

    .line 253
    .line 254
    :cond_6
    const v5, 0x2b4a813f

    .line 255
    .line 256
    .line 257
    invoke-virtual {v2, v5}, Lz0/q;->P(I)V

    .line 258
    .line 259
    .line 260
    invoke-virtual {v2}, Lz0/q;->A()Ljava/lang/Object;

    .line 261
    .line 262
    .line 263
    move-result-object v5

    .line 264
    if-ne v5, v14, :cond_7

    .line 265
    .line 266
    new-instance v5, Lb0/W0;

    .line 267
    .line 268
    invoke-direct {v5, v13}, Lb0/W0;-><init>(LQ/k;)V

    .line 269
    .line 270
    .line 271
    invoke-virtual {v2, v5}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 272
    .line 273
    .line 274
    :cond_7
    check-cast v5, Lb0/W0;

    .line 275
    .line 276
    sget-object v7, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 277
    .line 278
    invoke-virtual {v2}, Lz0/q;->A()Ljava/lang/Object;

    .line 279
    .line 280
    .line 281
    move-result-object v13

    .line 282
    const/4 v15, 0x0

    .line 283
    if-ne v13, v14, :cond_8

    .line 284
    .line 285
    new-instance v13, Lb0/T1$a;

    .line 286
    .line 287
    invoke-direct {v13, v5, v15}, Lb0/T1$a;-><init>(Lb0/W0;Lkotlin/coroutines/Continuation;)V

    .line 288
    .line 289
    .line 290
    invoke-virtual {v2, v13}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 291
    .line 292
    .line 293
    :cond_8
    check-cast v13, Loi/p;

    .line 294
    .line 295
    invoke-static {v7, v13, v2}, Lz0/V;->g(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 296
    .line 297
    .line 298
    iget-object v7, v5, Lb0/W0;->b:Lz0/A0;

    .line 299
    .line 300
    invoke-virtual {v7}, Lz0/q1;->p()I

    .line 301
    .line 302
    .line 303
    move-result v7

    .line 304
    and-int/lit8 v7, v7, 0x2

    .line 305
    .line 306
    if-eqz v7, :cond_9

    .line 307
    .line 308
    move/from16 v7, v24

    .line 309
    .line 310
    goto :goto_3

    .line 311
    :cond_9
    move v7, v8

    .line 312
    :goto_3
    invoke-static {v7}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 313
    .line 314
    .line 315
    move-result-object v16

    .line 316
    iget-object v7, v5, Lb0/W0;->b:Lz0/A0;

    .line 317
    .line 318
    invoke-virtual {v7}, Lz0/q1;->p()I

    .line 319
    .line 320
    .line 321
    move-result v13

    .line 322
    and-int/lit8 v13, v13, 0x1

    .line 323
    .line 324
    if-eqz v13, :cond_a

    .line 325
    .line 326
    move/from16 v13, v24

    .line 327
    .line 328
    goto :goto_4

    .line 329
    :cond_a
    move v13, v8

    .line 330
    :goto_4
    invoke-static {v13}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 331
    .line 332
    .line 333
    move-result-object v17

    .line 334
    invoke-virtual {v7}, Lz0/q1;->p()I

    .line 335
    .line 336
    .line 337
    move-result v7

    .line 338
    and-int/lit8 v7, v7, 0x4

    .line 339
    .line 340
    if-eqz v7, :cond_b

    .line 341
    .line 342
    move/from16 v7, v24

    .line 343
    .line 344
    goto :goto_5

    .line 345
    :cond_b
    move v7, v8

    .line 346
    :goto_5
    invoke-static {v7}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 347
    .line 348
    .line 349
    move-result-object v18

    .line 350
    invoke-virtual {v4}, Lz1/o;->b()Lz1/S;

    .line 351
    .line 352
    .line 353
    move-result-object v7

    .line 354
    if-eqz v7, :cond_c

    .line 355
    .line 356
    iget-object v7, v7, Lz1/S;->a:Lz1/L;

    .line 357
    .line 358
    move-object/from16 v19, v7

    .line 359
    .line 360
    goto :goto_6

    .line 361
    :cond_c
    move-object/from16 v19, v15

    .line 362
    .line 363
    :goto_6
    invoke-virtual {v4}, Lz1/o;->b()Lz1/S;

    .line 364
    .line 365
    .line 366
    move-result-object v7

    .line 367
    if-eqz v7, :cond_d

    .line 368
    .line 369
    iget-object v7, v7, Lz1/S;->b:Lz1/L;

    .line 370
    .line 371
    move-object/from16 v20, v7

    .line 372
    .line 373
    goto :goto_7

    .line 374
    :cond_d
    move-object/from16 v20, v15

    .line 375
    .line 376
    :goto_7
    invoke-virtual {v4}, Lz1/o;->b()Lz1/S;

    .line 377
    .line 378
    .line 379
    move-result-object v7

    .line 380
    if-eqz v7, :cond_e

    .line 381
    .line 382
    iget-object v7, v7, Lz1/S;->c:Lz1/L;

    .line 383
    .line 384
    move-object/from16 v21, v7

    .line 385
    .line 386
    goto :goto_8

    .line 387
    :cond_e
    move-object/from16 v21, v15

    .line 388
    .line 389
    :goto_8
    invoke-virtual {v4}, Lz1/o;->b()Lz1/S;

    .line 390
    .line 391
    .line 392
    move-result-object v4

    .line 393
    if-eqz v4, :cond_f

    .line 394
    .line 395
    iget-object v15, v4, Lz1/S;->d:Lz1/L;

    .line 396
    .line 397
    :cond_f
    move-object/from16 v22, v15

    .line 398
    .line 399
    filled-new-array/range {v16 .. v22}, [Ljava/lang/Object;

    .line 400
    .line 401
    .line 402
    move-result-object v4

    .line 403
    invoke-virtual {v2, v0}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 404
    .line 405
    .line 406
    move-result v7

    .line 407
    invoke-virtual {v2, v12}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 408
    .line 409
    .line 410
    move-result v13

    .line 411
    or-int/2addr v7, v13

    .line 412
    invoke-virtual {v2}, Lz0/q;->A()Ljava/lang/Object;

    .line 413
    .line 414
    .line 415
    move-result-object v13

    .line 416
    if-nez v7, :cond_10

    .line 417
    .line 418
    if-ne v13, v14, :cond_11

    .line 419
    .line 420
    :cond_10
    new-instance v13, Lb0/Q1;

    .line 421
    .line 422
    const/4 v7, 0x0

    .line 423
    invoke-direct {v13, v0, v12, v5, v7}, Lb0/Q1;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 424
    .line 425
    .line 426
    invoke-virtual {v2, v13}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 427
    .line 428
    .line 429
    :cond_11
    check-cast v13, Loi/l;

    .line 430
    .line 431
    shl-int/lit8 v5, v3, 0x6

    .line 432
    .line 433
    and-int/lit16 v5, v5, 0x380

    .line 434
    .line 435
    invoke-virtual {v0, v4, v13, v2, v5}, Lb0/T1;->b([Ljava/lang/Object;Loi/l;Lz0/n;I)V

    .line 436
    .line 437
    .line 438
    :goto_9
    invoke-virtual {v2, v8}, Lz0/q;->Y(Z)V

    .line 439
    .line 440
    .line 441
    goto :goto_b

    .line 442
    :cond_12
    :goto_a
    invoke-virtual {v2, v15}, Lz0/q;->P(I)V

    .line 443
    .line 444
    .line 445
    goto :goto_9

    .line 446
    :goto_b
    invoke-virtual {v2, v8}, Lz0/q;->Y(Z)V

    .line 447
    .line 448
    .line 449
    goto :goto_c

    .line 450
    :cond_13
    move/from16 v23, v5

    .line 451
    .line 452
    const/16 p1, 0x4

    .line 453
    .line 454
    const/16 v24, 0x1

    .line 455
    .line 456
    invoke-virtual {v2, v15}, Lz0/q;->P(I)V

    .line 457
    .line 458
    .line 459
    goto :goto_b

    .line 460
    :goto_c
    add-int/lit8 v11, v11, 0x1

    .line 461
    .line 462
    move/from16 v5, v23

    .line 463
    .line 464
    goto/16 :goto_2

    .line 465
    .line 466
    :cond_14
    invoke-virtual {v2}, Lz0/q;->I()V

    .line 467
    .line 468
    .line 469
    :cond_15
    invoke-virtual {v2}, Lz0/q;->a0()Lz0/S0;

    .line 470
    .line 471
    .line 472
    move-result-object v2

    .line 473
    if-eqz v2, :cond_16

    .line 474
    .line 475
    new-instance v3, Lb0/R1;

    .line 476
    .line 477
    const/4 v4, 0x0

    .line 478
    invoke-direct {v3, v1, v4, v0}, Lb0/R1;-><init>(IILjava/lang/Object;)V

    .line 479
    .line 480
    .line 481
    iput-object v3, v2, Lz0/S0;->d:Loi/p;

    .line 482
    .line 483
    :cond_16
    return-void
.end method

.method public final b([Ljava/lang/Object;Loi/l;Lz0/n;I)V
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([",
            "Ljava/lang/Object;",
            "Loi/l<",
            "-",
            "Lb0/h1;",
            "Lkotlin/Unit;",
            ">;",
            "Lz0/n;",
            "I)V"
        }
    .end annotation

    .line 1
    const v0, -0x7c28da43

    .line 2
    .line 3
    .line 4
    invoke-interface {p3, v0}, Lz0/n;->i(I)Lz0/q;

    .line 5
    .line 6
    .line 7
    move-result-object p3

    .line 8
    and-int/lit8 v0, p4, 0x30

    .line 9
    .line 10
    const/16 v1, 0x20

    .line 11
    .line 12
    if-nez v0, :cond_1

    .line 13
    .line 14
    invoke-virtual {p3, p2}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    if-eqz v0, :cond_0

    .line 19
    .line 20
    move v0, v1

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    const/16 v0, 0x10

    .line 23
    .line 24
    :goto_0
    or-int/2addr v0, p4

    .line 25
    goto :goto_1

    .line 26
    :cond_1
    move v0, p4

    .line 27
    :goto_1
    and-int/lit16 v2, p4, 0x180

    .line 28
    .line 29
    if-nez v2, :cond_3

    .line 30
    .line 31
    invoke-virtual {p3, p0}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 32
    .line 33
    .line 34
    move-result v2

    .line 35
    if-eqz v2, :cond_2

    .line 36
    .line 37
    const/16 v2, 0x100

    .line 38
    .line 39
    goto :goto_2

    .line 40
    :cond_2
    const/16 v2, 0x80

    .line 41
    .line 42
    :goto_2
    or-int/2addr v0, v2

    .line 43
    :cond_3
    array-length v2, p1

    .line 44
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 45
    .line 46
    .line 47
    move-result-object v2

    .line 48
    const v3, -0x155b52f2

    .line 49
    .line 50
    .line 51
    invoke-virtual {p3, v3, v2}, Lz0/q;->F(ILjava/lang/Object;)V

    .line 52
    .line 53
    .line 54
    array-length v2, p1

    .line 55
    invoke-virtual {p3, v2}, Lz0/q;->e(I)Z

    .line 56
    .line 57
    .line 58
    move-result v2

    .line 59
    const/4 v3, 0x0

    .line 60
    const/4 v4, 0x4

    .line 61
    if-eqz v2, :cond_4

    .line 62
    .line 63
    move v2, v4

    .line 64
    goto :goto_3

    .line 65
    :cond_4
    move v2, v3

    .line 66
    :goto_3
    or-int/2addr v0, v2

    .line 67
    array-length v2, p1

    .line 68
    move v5, v3

    .line 69
    :goto_4
    if-ge v5, v2, :cond_6

    .line 70
    .line 71
    aget-object v6, p1, v5

    .line 72
    .line 73
    invoke-virtual {p3, v6}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 74
    .line 75
    .line 76
    move-result v6

    .line 77
    if-eqz v6, :cond_5

    .line 78
    .line 79
    move v6, v4

    .line 80
    goto :goto_5

    .line 81
    :cond_5
    move v6, v3

    .line 82
    :goto_5
    or-int/2addr v0, v6

    .line 83
    add-int/lit8 v5, v5, 0x1

    .line 84
    .line 85
    goto :goto_4

    .line 86
    :cond_6
    invoke-virtual {p3, v3}, Lz0/q;->Y(Z)V

    .line 87
    .line 88
    .line 89
    and-int/lit8 v2, v0, 0xe

    .line 90
    .line 91
    if-nez v2, :cond_7

    .line 92
    .line 93
    or-int/lit8 v0, v0, 0x2

    .line 94
    .line 95
    :cond_7
    and-int/lit16 v2, v0, 0x93

    .line 96
    .line 97
    const/16 v4, 0x92

    .line 98
    .line 99
    const/4 v5, 0x1

    .line 100
    if-eq v2, v4, :cond_8

    .line 101
    .line 102
    move v2, v5

    .line 103
    goto :goto_6

    .line 104
    :cond_8
    move v2, v3

    .line 105
    :goto_6
    and-int/lit8 v4, v0, 0x1

    .line 106
    .line 107
    invoke-virtual {p3, v4, v2}, Lz0/q;->s(IZ)Z

    .line 108
    .line 109
    .line 110
    move-result v2

    .line 111
    if-eqz v2, :cond_c

    .line 112
    .line 113
    new-instance v2, Li6/q;

    .line 114
    .line 115
    const/4 v4, 0x2

    .line 116
    invoke-direct {v2, v4}, Li6/q;-><init>(I)V

    .line 117
    .line 118
    .line 119
    invoke-virtual {v2, p2}, Li6/q;->a(Ljava/lang/Object;)V

    .line 120
    .line 121
    .line 122
    invoke-virtual {v2, p1}, Li6/q;->b(Ljava/lang/Object;)V

    .line 123
    .line 124
    .line 125
    iget-object v2, v2, Li6/q;->a:Ljava/lang/Object;

    .line 126
    .line 127
    check-cast v2, Ljava/util/ArrayList;

    .line 128
    .line 129
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 130
    .line 131
    .line 132
    move-result v4

    .line 133
    new-array v4, v4, [Ljava/lang/Object;

    .line 134
    .line 135
    invoke-virtual {v2, v4}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 136
    .line 137
    .line 138
    move-result-object v2

    .line 139
    invoke-virtual {p3, p0}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 140
    .line 141
    .line 142
    move-result v4

    .line 143
    and-int/lit8 v0, v0, 0x70

    .line 144
    .line 145
    if-ne v0, v1, :cond_9

    .line 146
    .line 147
    move v3, v5

    .line 148
    :cond_9
    or-int v0, v4, v3

    .line 149
    .line 150
    invoke-virtual {p3}, Lz0/q;->A()Ljava/lang/Object;

    .line 151
    .line 152
    .line 153
    move-result-object v1

    .line 154
    if-nez v0, :cond_a

    .line 155
    .line 156
    sget-object v0, Lz0/n$a;->a:Lz0/n$a$a;

    .line 157
    .line 158
    if-ne v1, v0, :cond_b

    .line 159
    .line 160
    :cond_a
    new-instance v1, LO/z1;

    .line 161
    .line 162
    const/4 v0, 0x5

    .line 163
    invoke-direct {v1, p0, v0, p2}, LO/z1;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 164
    .line 165
    .line 166
    invoke-virtual {p3, v1}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 167
    .line 168
    .line 169
    :cond_b
    check-cast v1, Loi/l;

    .line 170
    .line 171
    invoke-static {v2, v1, p3}, Lz0/V;->d([Ljava/lang/Object;Loi/l;Lz0/n;)V

    .line 172
    .line 173
    .line 174
    goto :goto_7

    .line 175
    :cond_c
    invoke-virtual {p3}, Lz0/q;->I()V

    .line 176
    .line 177
    .line 178
    :goto_7
    invoke-virtual {p3}, Lz0/q;->a0()Lz0/S0;

    .line 179
    .line 180
    .line 181
    move-result-object p3

    .line 182
    if-eqz p3, :cond_d

    .line 183
    .line 184
    new-instance v0, LW/s0;

    .line 185
    .line 186
    const/4 v5, 0x1

    .line 187
    move-object v1, p0

    .line 188
    move-object v2, p1

    .line 189
    move-object v3, p2

    .line 190
    move v4, p4

    .line 191
    invoke-direct/range {v0 .. v5}, LW/s0;-><init>(Ljava/lang/Object;Ljava/lang/Object;Lai/f;II)V

    .line 192
    .line 193
    .line 194
    iput-object v0, p3, Lz0/S0;->d:Loi/p;

    .line 195
    .line 196
    :cond_d
    return-void
.end method
