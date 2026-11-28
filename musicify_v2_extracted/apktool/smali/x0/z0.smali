.class public final Lx0/z0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/p<",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lz1/X;

.field public final synthetic b:Lz1/X;

.field public final synthetic c:LI/C0$d;

.field public final synthetic d:LI/C0$d;

.field public final synthetic e:Z

.field public final synthetic f:LI/C0$d;

.field public final synthetic g:LH0/h;

.field public final synthetic h:Lx0/F0;


# direct methods
.method public constructor <init>(Lz1/X;Lz1/X;LI/C0$d;LI/C0$d;ZLI/C0$d;LH0/h;Lx0/F0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lx0/z0;->a:Lz1/X;

    .line 5
    .line 6
    iput-object p2, p0, Lx0/z0;->b:Lz1/X;

    .line 7
    .line 8
    iput-object p3, p0, Lx0/z0;->c:LI/C0$d;

    .line 9
    .line 10
    iput-object p4, p0, Lx0/z0;->d:LI/C0$d;

    .line 11
    .line 12
    iput-boolean p5, p0, Lx0/z0;->e:Z

    .line 13
    .line 14
    iput-object p6, p0, Lx0/z0;->f:LI/C0$d;

    .line 15
    .line 16
    iput-object p7, p0, Lx0/z0;->g:LH0/h;

    .line 17
    .line 18
    iput-object p8, p0, Lx0/z0;->h:Lx0/F0;

    .line 19
    .line 20
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 39

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v4, p1

    .line 4
    .line 5
    check-cast v4, Lz0/n;

    .line 6
    .line 7
    move-object/from16 v1, p2

    .line 8
    .line 9
    check-cast v1, Ljava/lang/Number;

    .line 10
    .line 11
    invoke-virtual {v1}, Ljava/lang/Number;->intValue()I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    and-int/lit8 v2, v1, 0x3

    .line 16
    .line 17
    const/4 v3, 0x2

    .line 18
    const/4 v5, 0x1

    .line 19
    if-eq v2, v3, :cond_0

    .line 20
    .line 21
    move v2, v5

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    const/4 v2, 0x0

    .line 24
    :goto_0
    and-int/2addr v1, v5

    .line 25
    invoke-interface {v4, v1, v2}, Lz0/n;->s(IZ)Z

    .line 26
    .line 27
    .line 28
    move-result v1

    .line 29
    if-eqz v1, :cond_18

    .line 30
    .line 31
    iget-object v1, v0, Lx0/z0;->c:LI/C0$d;

    .line 32
    .line 33
    iget-object v1, v1, LI/C0$d;->h:Lz0/C0;

    .line 34
    .line 35
    invoke-virtual {v1}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    check-cast v1, Ljava/lang/Number;

    .line 40
    .line 41
    invoke-virtual {v1}, Ljava/lang/Number;->floatValue()F

    .line 42
    .line 43
    .line 44
    move-result v1

    .line 45
    new-instance v6, Lz1/X;

    .line 46
    .line 47
    iget-object v2, v0, Lx0/z0;->a:Lz1/X;

    .line 48
    .line 49
    iget-object v3, v0, Lx0/z0;->b:Lz1/X;

    .line 50
    .line 51
    sget-object v7, Lz1/M;->d:LK1/k;

    .line 52
    .line 53
    iget-object v7, v2, Lz1/X;->a:Lz1/L;

    .line 54
    .line 55
    iget-object v8, v7, Lz1/L;->a:LK1/k;

    .line 56
    .line 57
    iget-object v9, v3, Lz1/X;->a:Lz1/L;

    .line 58
    .line 59
    iget-object v10, v9, Lz1/L;->a:LK1/k;

    .line 60
    .line 61
    instance-of v11, v8, LK1/b;

    .line 62
    .line 63
    sget-object v12, LK1/k$a;->a:LK1/k$a;

    .line 64
    .line 65
    if-nez v11, :cond_2

    .line 66
    .line 67
    instance-of v15, v10, LK1/b;

    .line 68
    .line 69
    if-nez v15, :cond_2

    .line 70
    .line 71
    const-wide/16 p1, 0x10

    .line 72
    .line 73
    invoke-interface {v8}, LK1/k;->a()J

    .line 74
    .line 75
    .line 76
    move-result-wide v13

    .line 77
    invoke-interface {v10}, LK1/k;->a()J

    .line 78
    .line 79
    .line 80
    move-result-wide v10

    .line 81
    invoke-static {v13, v14, v10, v11, v1}, LF3/m;->C(JJF)J

    .line 82
    .line 83
    .line 84
    move-result-wide v10

    .line 85
    cmp-long v8, v10, p1

    .line 86
    .line 87
    if-eqz v8, :cond_1

    .line 88
    .line 89
    new-instance v12, LK1/c;

    .line 90
    .line 91
    invoke-direct {v12, v10, v11}, LK1/c;-><init>(J)V

    .line 92
    .line 93
    .line 94
    :cond_1
    :goto_1
    move-object v14, v12

    .line 95
    goto :goto_2

    .line 96
    :cond_2
    const-wide/16 p1, 0x10

    .line 97
    .line 98
    if-eqz v11, :cond_6

    .line 99
    .line 100
    instance-of v11, v10, LK1/b;

    .line 101
    .line 102
    if-eqz v11, :cond_6

    .line 103
    .line 104
    check-cast v8, LK1/b;

    .line 105
    .line 106
    iget-object v11, v8, LK1/b;->a:LV0/d0;

    .line 107
    .line 108
    check-cast v10, LK1/b;

    .line 109
    .line 110
    iget-object v13, v10, LK1/b;->a:LV0/d0;

    .line 111
    .line 112
    invoke-static {v1, v11, v13}, Lz1/M;->b(FLjava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 113
    .line 114
    .line 115
    move-result-object v11

    .line 116
    check-cast v11, LV0/v;

    .line 117
    .line 118
    iget v8, v8, LK1/b;->b:F

    .line 119
    .line 120
    iget v10, v10, LK1/b;->b:F

    .line 121
    .line 122
    invoke-static {v8, v10, v1}, LO1/q;->m(FFF)F

    .line 123
    .line 124
    .line 125
    move-result v8

    .line 126
    if-nez v11, :cond_3

    .line 127
    .line 128
    goto :goto_1

    .line 129
    :cond_3
    instance-of v10, v11, LV0/i0;

    .line 130
    .line 131
    if-eqz v10, :cond_4

    .line 132
    .line 133
    check-cast v11, LV0/i0;

    .line 134
    .line 135
    iget-wide v10, v11, LV0/i0;->a:J

    .line 136
    .line 137
    invoke-static {v10, v11, v8}, LC3/b;->k(JF)J

    .line 138
    .line 139
    .line 140
    move-result-wide v10

    .line 141
    cmp-long v8, v10, p1

    .line 142
    .line 143
    if-eqz v8, :cond_1

    .line 144
    .line 145
    new-instance v12, LK1/c;

    .line 146
    .line 147
    invoke-direct {v12, v10, v11}, LK1/c;-><init>(J)V

    .line 148
    .line 149
    .line 150
    goto :goto_1

    .line 151
    :cond_4
    instance-of v10, v11, LV0/d0;

    .line 152
    .line 153
    if-eqz v10, :cond_5

    .line 154
    .line 155
    new-instance v12, LK1/b;

    .line 156
    .line 157
    check-cast v11, LV0/d0;

    .line 158
    .line 159
    invoke-direct {v12, v11, v8}, LK1/b;-><init>(LV0/d0;F)V

    .line 160
    .line 161
    .line 162
    goto :goto_1

    .line 163
    :cond_5
    new-instance v0, Lai/n;

    .line 164
    .line 165
    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    .line 166
    .line 167
    .line 168
    throw v0

    .line 169
    :cond_6
    invoke-static {v1, v8, v10}, Lz1/M;->b(FLjava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 170
    .line 171
    .line 172
    move-result-object v8

    .line 173
    move-object v12, v8

    .line 174
    check-cast v12, LK1/k;

    .line 175
    .line 176
    goto :goto_1

    .line 177
    :goto_2
    iget-object v8, v7, Lz1/L;->f:LD1/f;

    .line 178
    .line 179
    iget-object v10, v9, Lz1/L;->f:LD1/f;

    .line 180
    .line 181
    invoke-static {v1, v8, v10}, Lz1/M;->b(FLjava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 182
    .line 183
    .line 184
    move-result-object v8

    .line 185
    move-object/from16 v20, v8

    .line 186
    .line 187
    check-cast v20, LD1/f;

    .line 188
    .line 189
    iget-wide v10, v7, Lz1/L;->b:J

    .line 190
    .line 191
    iget-wide v12, v9, Lz1/L;->b:J

    .line 192
    .line 193
    invoke-static {v10, v11, v12, v13, v1}, Lz1/M;->c(JJF)J

    .line 194
    .line 195
    .line 196
    move-result-wide v15

    .line 197
    iget-object v8, v7, Lz1/L;->c:LD1/p;

    .line 198
    .line 199
    if-nez v8, :cond_7

    .line 200
    .line 201
    sget-object v8, LD1/p;->d:LD1/p;

    .line 202
    .line 203
    :cond_7
    iget-object v10, v9, Lz1/L;->c:LD1/p;

    .line 204
    .line 205
    if-nez v10, :cond_8

    .line 206
    .line 207
    sget-object v10, LD1/p;->d:LD1/p;

    .line 208
    .line 209
    :cond_8
    iget v8, v8, LD1/p;->a:I

    .line 210
    .line 211
    iget v10, v10, LD1/p;->a:I

    .line 212
    .line 213
    invoke-static {v1, v8, v10}, LO1/q;->n(FII)I

    .line 214
    .line 215
    .line 216
    move-result v8

    .line 217
    const/16 v10, 0x3e8

    .line 218
    .line 219
    invoke-static {v8, v5, v10}, Lui/j;->h(III)I

    .line 220
    .line 221
    .line 222
    move-result v8

    .line 223
    new-instance v10, LD1/p;

    .line 224
    .line 225
    invoke-direct {v10, v8}, LD1/p;-><init>(I)V

    .line 226
    .line 227
    .line 228
    iget-object v8, v7, Lz1/L;->d:LD1/n;

    .line 229
    .line 230
    iget-object v11, v9, Lz1/L;->d:LD1/n;

    .line 231
    .line 232
    invoke-static {v1, v8, v11}, Lz1/M;->b(FLjava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 233
    .line 234
    .line 235
    move-result-object v8

    .line 236
    move-object/from16 v18, v8

    .line 237
    .line 238
    check-cast v18, LD1/n;

    .line 239
    .line 240
    iget-object v8, v7, Lz1/L;->e:LD1/o;

    .line 241
    .line 242
    iget-object v11, v9, Lz1/L;->e:LD1/o;

    .line 243
    .line 244
    invoke-static {v1, v8, v11}, Lz1/M;->b(FLjava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 245
    .line 246
    .line 247
    move-result-object v8

    .line 248
    move-object/from16 v19, v8

    .line 249
    .line 250
    check-cast v19, LD1/o;

    .line 251
    .line 252
    iget-object v8, v7, Lz1/L;->g:Ljava/lang/String;

    .line 253
    .line 254
    iget-object v11, v9, Lz1/L;->g:Ljava/lang/String;

    .line 255
    .line 256
    invoke-static {v1, v8, v11}, Lz1/M;->b(FLjava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 257
    .line 258
    .line 259
    move-result-object v8

    .line 260
    move-object/from16 v21, v8

    .line 261
    .line 262
    check-cast v21, Ljava/lang/String;

    .line 263
    .line 264
    iget-wide v11, v7, Lz1/L;->h:J

    .line 265
    .line 266
    move-object/from16 p2, v6

    .line 267
    .line 268
    iget-wide v5, v9, Lz1/L;->h:J

    .line 269
    .line 270
    invoke-static {v11, v12, v5, v6, v1}, Lz1/M;->c(JJF)J

    .line 271
    .line 272
    .line 273
    move-result-wide v22

    .line 274
    const/4 v5, 0x0

    .line 275
    iget-object v6, v7, Lz1/L;->i:LK1/a;

    .line 276
    .line 277
    if-eqz v6, :cond_9

    .line 278
    .line 279
    iget v6, v6, LK1/a;->a:F

    .line 280
    .line 281
    goto :goto_3

    .line 282
    :cond_9
    move v6, v5

    .line 283
    :goto_3
    iget-object v8, v9, Lz1/L;->i:LK1/a;

    .line 284
    .line 285
    if-eqz v8, :cond_a

    .line 286
    .line 287
    iget v5, v8, LK1/a;->a:F

    .line 288
    .line 289
    :cond_a
    invoke-static {v6, v5, v1}, LO1/q;->m(FFF)F

    .line 290
    .line 291
    .line 292
    move-result v5

    .line 293
    sget-object v6, LK1/l;->c:LK1/l;

    .line 294
    .line 295
    iget-object v8, v7, Lz1/L;->j:LK1/l;

    .line 296
    .line 297
    if-nez v8, :cond_b

    .line 298
    .line 299
    move-object v8, v6

    .line 300
    :cond_b
    iget-object v11, v9, Lz1/L;->j:LK1/l;

    .line 301
    .line 302
    if-nez v11, :cond_c

    .line 303
    .line 304
    goto :goto_4

    .line 305
    :cond_c
    move-object v6, v11

    .line 306
    :goto_4
    new-instance v11, LK1/l;

    .line 307
    .line 308
    iget v12, v8, LK1/l;->a:F

    .line 309
    .line 310
    iget v13, v6, LK1/l;->a:F

    .line 311
    .line 312
    invoke-static {v12, v13, v1}, LO1/q;->m(FFF)F

    .line 313
    .line 314
    .line 315
    move-result v12

    .line 316
    iget v8, v8, LK1/l;->b:F

    .line 317
    .line 318
    iget v6, v6, LK1/l;->b:F

    .line 319
    .line 320
    invoke-static {v8, v6, v1}, LO1/q;->m(FFF)F

    .line 321
    .line 322
    .line 323
    move-result v6

    .line 324
    invoke-direct {v11, v12, v6}, LK1/l;-><init>(FF)V

    .line 325
    .line 326
    .line 327
    iget-object v6, v7, Lz1/L;->k:LG1/c;

    .line 328
    .line 329
    iget-object v8, v9, Lz1/L;->k:LG1/c;

    .line 330
    .line 331
    invoke-static {v1, v6, v8}, Lz1/M;->b(FLjava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 332
    .line 333
    .line 334
    move-result-object v6

    .line 335
    move-object/from16 v26, v6

    .line 336
    .line 337
    check-cast v26, LG1/c;

    .line 338
    .line 339
    iget-wide v12, v7, Lz1/L;->l:J

    .line 340
    .line 341
    move-object/from16 v17, v10

    .line 342
    .line 343
    move-object/from16 v25, v11

    .line 344
    .line 345
    iget-wide v10, v9, Lz1/L;->l:J

    .line 346
    .line 347
    invoke-static {v12, v13, v10, v11, v1}, LF3/m;->C(JJF)J

    .line 348
    .line 349
    .line 350
    move-result-wide v27

    .line 351
    iget-object v6, v7, Lz1/L;->m:LK1/i;

    .line 352
    .line 353
    iget-object v8, v9, Lz1/L;->m:LK1/i;

    .line 354
    .line 355
    invoke-static {v1, v6, v8}, Lz1/M;->b(FLjava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 356
    .line 357
    .line 358
    move-result-object v6

    .line 359
    move-object/from16 v29, v6

    .line 360
    .line 361
    check-cast v29, LK1/i;

    .line 362
    .line 363
    iget-object v6, v7, Lz1/L;->n:LV0/e0;

    .line 364
    .line 365
    if-nez v6, :cond_d

    .line 366
    .line 367
    new-instance v6, LV0/e0;

    .line 368
    .line 369
    invoke-direct {v6}, LV0/e0;-><init>()V

    .line 370
    .line 371
    .line 372
    :cond_d
    iget-object v8, v9, Lz1/L;->n:LV0/e0;

    .line 373
    .line 374
    if-nez v8, :cond_e

    .line 375
    .line 376
    new-instance v8, LV0/e0;

    .line 377
    .line 378
    invoke-direct {v8}, LV0/e0;-><init>()V

    .line 379
    .line 380
    .line 381
    :cond_e
    new-instance v30, LV0/e0;

    .line 382
    .line 383
    iget-wide v10, v6, LV0/e0;->a:J

    .line 384
    .line 385
    iget-wide v12, v8, LV0/e0;->a:J

    .line 386
    .line 387
    invoke-static {v10, v11, v12, v13, v1}, LF3/m;->C(JJF)J

    .line 388
    .line 389
    .line 390
    move-result-wide v31

    .line 391
    iget-wide v10, v6, LV0/e0;->b:J

    .line 392
    .line 393
    const/16 v24, 0x20

    .line 394
    .line 395
    shr-long v12, v10, v24

    .line 396
    .line 397
    long-to-int v12, v12

    .line 398
    invoke-static {v12}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 399
    .line 400
    .line 401
    move-result v12

    .line 402
    move-wide/from16 v33, v10

    .line 403
    .line 404
    iget-wide v10, v8, LV0/e0;->b:J

    .line 405
    .line 406
    move-wide/from16 v35, v10

    .line 407
    .line 408
    shr-long v10, v35, v24

    .line 409
    .line 410
    long-to-int v10, v10

    .line 411
    invoke-static {v10}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 412
    .line 413
    .line 414
    move-result v10

    .line 415
    invoke-static {v12, v10, v1}, LO1/q;->m(FFF)F

    .line 416
    .line 417
    .line 418
    move-result v10

    .line 419
    const-wide v37, 0xffffffffL

    .line 420
    .line 421
    .line 422
    .line 423
    .line 424
    and-long v11, v33, v37

    .line 425
    .line 426
    long-to-int v11, v11

    .line 427
    invoke-static {v11}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 428
    .line 429
    .line 430
    move-result v11

    .line 431
    and-long v12, v35, v37

    .line 432
    .line 433
    long-to-int v12, v12

    .line 434
    invoke-static {v12}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 435
    .line 436
    .line 437
    move-result v12

    .line 438
    invoke-static {v11, v12, v1}, LO1/q;->m(FFF)F

    .line 439
    .line 440
    .line 441
    move-result v11

    .line 442
    invoke-static {v10}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 443
    .line 444
    .line 445
    move-result v10

    .line 446
    int-to-long v12, v10

    .line 447
    invoke-static {v11}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 448
    .line 449
    .line 450
    move-result v10

    .line 451
    int-to-long v10, v10

    .line 452
    shl-long v12, v12, v24

    .line 453
    .line 454
    and-long v10, v10, v37

    .line 455
    .line 456
    or-long v33, v12, v10

    .line 457
    .line 458
    iget v6, v6, LV0/e0;->c:F

    .line 459
    .line 460
    iget v8, v8, LV0/e0;->c:F

    .line 461
    .line 462
    invoke-static {v6, v8, v1}, LO1/q;->m(FFF)F

    .line 463
    .line 464
    .line 465
    move-result v35

    .line 466
    invoke-direct/range {v30 .. v35}, LV0/e0;-><init>(JJF)V

    .line 467
    .line 468
    .line 469
    iget-object v8, v7, Lz1/L;->o:Lz1/C;

    .line 470
    .line 471
    if-nez v8, :cond_f

    .line 472
    .line 473
    iget-object v10, v9, Lz1/L;->o:Lz1/C;

    .line 474
    .line 475
    if-nez v10, :cond_f

    .line 476
    .line 477
    const/16 v31, 0x0

    .line 478
    .line 479
    goto :goto_5

    .line 480
    :cond_f
    if-nez v8, :cond_10

    .line 481
    .line 482
    sget-object v8, Lz1/C;->a:Lz1/C;

    .line 483
    .line 484
    :cond_10
    move-object/from16 v31, v8

    .line 485
    .line 486
    :goto_5
    iget-object v7, v7, Lz1/L;->p:LX0/f;

    .line 487
    .line 488
    iget-object v8, v9, Lz1/L;->p:LX0/f;

    .line 489
    .line 490
    invoke-static {v1, v7, v8}, Lz1/M;->b(FLjava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 491
    .line 492
    .line 493
    move-result-object v7

    .line 494
    move-object/from16 v32, v7

    .line 495
    .line 496
    check-cast v32, LX0/f;

    .line 497
    .line 498
    new-instance v13, Lz1/L;

    .line 499
    .line 500
    new-instance v7, LK1/a;

    .line 501
    .line 502
    invoke-direct {v7, v5}, LK1/a;-><init>(F)V

    .line 503
    .line 504
    .line 505
    move-object/from16 v24, v7

    .line 506
    .line 507
    invoke-direct/range {v13 .. v32}, Lz1/L;-><init>(LK1/k;JLD1/p;LD1/n;LD1/o;LD1/f;Ljava/lang/String;JLK1/a;LK1/l;LG1/c;JLK1/i;LV0/e0;Lz1/C;LX0/f;)V

    .line 508
    .line 509
    .line 510
    sget v5, Lz1/z;->b:I

    .line 511
    .line 512
    new-instance v14, Lz1/y;

    .line 513
    .line 514
    iget-object v2, v2, Lz1/X;->b:Lz1/y;

    .line 515
    .line 516
    iget v5, v2, Lz1/y;->a:I

    .line 517
    .line 518
    new-instance v7, LK1/h;

    .line 519
    .line 520
    invoke-direct {v7, v5}, LK1/h;-><init>(I)V

    .line 521
    .line 522
    .line 523
    iget-object v3, v3, Lz1/X;->b:Lz1/y;

    .line 524
    .line 525
    iget v5, v3, Lz1/y;->a:I

    .line 526
    .line 527
    new-instance v8, LK1/h;

    .line 528
    .line 529
    invoke-direct {v8, v5}, LK1/h;-><init>(I)V

    .line 530
    .line 531
    .line 532
    invoke-static {v1, v7, v8}, Lz1/M;->b(FLjava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 533
    .line 534
    .line 535
    move-result-object v5

    .line 536
    check-cast v5, LK1/h;

    .line 537
    .line 538
    iget v15, v5, LK1/h;->a:I

    .line 539
    .line 540
    new-instance v5, LK1/j;

    .line 541
    .line 542
    iget v7, v2, Lz1/y;->b:I

    .line 543
    .line 544
    invoke-direct {v5, v7}, LK1/j;-><init>(I)V

    .line 545
    .line 546
    .line 547
    new-instance v7, LK1/j;

    .line 548
    .line 549
    iget v8, v3, Lz1/y;->b:I

    .line 550
    .line 551
    invoke-direct {v7, v8}, LK1/j;-><init>(I)V

    .line 552
    .line 553
    .line 554
    invoke-static {v1, v5, v7}, Lz1/M;->b(FLjava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 555
    .line 556
    .line 557
    move-result-object v5

    .line 558
    check-cast v5, LK1/j;

    .line 559
    .line 560
    iget v5, v5, LK1/j;->a:I

    .line 561
    .line 562
    iget-wide v7, v2, Lz1/y;->c:J

    .line 563
    .line 564
    iget-wide v9, v3, Lz1/y;->c:J

    .line 565
    .line 566
    invoke-static {v7, v8, v9, v10, v1}, Lz1/M;->c(JJF)J

    .line 567
    .line 568
    .line 569
    move-result-wide v17

    .line 570
    iget-object v7, v2, Lz1/y;->d:LK1/m;

    .line 571
    .line 572
    if-nez v7, :cond_11

    .line 573
    .line 574
    sget-object v7, LK1/m;->c:LK1/m;

    .line 575
    .line 576
    :cond_11
    iget-object v8, v3, Lz1/y;->d:LK1/m;

    .line 577
    .line 578
    if-nez v8, :cond_12

    .line 579
    .line 580
    sget-object v8, LK1/m;->c:LK1/m;

    .line 581
    .line 582
    :cond_12
    new-instance v9, LK1/m;

    .line 583
    .line 584
    iget-wide v10, v7, LK1/m;->a:J

    .line 585
    .line 586
    move-object/from16 v16, v7

    .line 587
    .line 588
    iget-wide v6, v8, LK1/m;->a:J

    .line 589
    .line 590
    invoke-static {v10, v11, v6, v7, v1}, Lz1/M;->c(JJF)J

    .line 591
    .line 592
    .line 593
    move-result-wide v6

    .line 594
    move-object/from16 v10, v16

    .line 595
    .line 596
    iget-wide v10, v10, LK1/m;->b:J

    .line 597
    .line 598
    move-object/from16 v25, v13

    .line 599
    .line 600
    iget-wide v12, v8, LK1/m;->b:J

    .line 601
    .line 602
    invoke-static {v10, v11, v12, v13, v1}, Lz1/M;->c(JJF)J

    .line 603
    .line 604
    .line 605
    move-result-wide v10

    .line 606
    invoke-direct {v9, v6, v7, v10, v11}, LK1/m;-><init>(JJ)V

    .line 607
    .line 608
    .line 609
    iget-object v6, v2, Lz1/y;->e:Lz1/B;

    .line 610
    .line 611
    iget-object v7, v3, Lz1/y;->e:Lz1/B;

    .line 612
    .line 613
    if-nez v6, :cond_13

    .line 614
    .line 615
    if-nez v7, :cond_13

    .line 616
    .line 617
    const/16 v20, 0x0

    .line 618
    .line 619
    goto :goto_6

    .line 620
    :cond_13
    if-nez v6, :cond_14

    .line 621
    .line 622
    sget-object v6, Lz1/B;->c:Lz1/B;

    .line 623
    .line 624
    :cond_14
    if-nez v7, :cond_15

    .line 625
    .line 626
    sget-object v7, Lz1/B;->c:Lz1/B;

    .line 627
    .line 628
    :cond_15
    iget-boolean v8, v6, Lz1/B;->a:Z

    .line 629
    .line 630
    iget-boolean v10, v7, Lz1/B;->a:Z

    .line 631
    .line 632
    if-ne v8, v10, :cond_16

    .line 633
    .line 634
    move-object/from16 v20, v6

    .line 635
    .line 636
    goto :goto_6

    .line 637
    :cond_16
    new-instance v8, Lz1/B;

    .line 638
    .line 639
    new-instance v10, Lz1/m;

    .line 640
    .line 641
    iget v11, v6, Lz1/B;->b:I

    .line 642
    .line 643
    invoke-direct {v10, v11}, Lz1/m;-><init>(I)V

    .line 644
    .line 645
    .line 646
    new-instance v11, Lz1/m;

    .line 647
    .line 648
    iget v12, v7, Lz1/B;->b:I

    .line 649
    .line 650
    invoke-direct {v11, v12}, Lz1/m;-><init>(I)V

    .line 651
    .line 652
    .line 653
    invoke-static {v1, v10, v11}, Lz1/M;->b(FLjava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 654
    .line 655
    .line 656
    move-result-object v10

    .line 657
    check-cast v10, Lz1/m;

    .line 658
    .line 659
    iget v10, v10, Lz1/m;->a:I

    .line 660
    .line 661
    iget-boolean v6, v6, Lz1/B;->a:Z

    .line 662
    .line 663
    invoke-static {v6}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 664
    .line 665
    .line 666
    move-result-object v6

    .line 667
    iget-boolean v7, v7, Lz1/B;->a:Z

    .line 668
    .line 669
    invoke-static {v7}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 670
    .line 671
    .line 672
    move-result-object v7

    .line 673
    invoke-static {v1, v6, v7}, Lz1/M;->b(FLjava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 674
    .line 675
    .line 676
    move-result-object v6

    .line 677
    check-cast v6, Ljava/lang/Boolean;

    .line 678
    .line 679
    invoke-virtual {v6}, Ljava/lang/Boolean;->booleanValue()Z

    .line 680
    .line 681
    .line 682
    move-result v6

    .line 683
    invoke-direct {v8, v10, v6}, Lz1/B;-><init>(IZ)V

    .line 684
    .line 685
    .line 686
    move-object/from16 v20, v8

    .line 687
    .line 688
    :goto_6
    iget-object v6, v2, Lz1/y;->f:LK1/f;

    .line 689
    .line 690
    iget-object v7, v3, Lz1/y;->f:LK1/f;

    .line 691
    .line 692
    invoke-static {v1, v6, v7}, Lz1/M;->b(FLjava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 693
    .line 694
    .line 695
    move-result-object v6

    .line 696
    move-object/from16 v21, v6

    .line 697
    .line 698
    check-cast v21, LK1/f;

    .line 699
    .line 700
    new-instance v6, LK1/e;

    .line 701
    .line 702
    iget v7, v2, Lz1/y;->g:I

    .line 703
    .line 704
    invoke-direct {v6, v7}, LK1/e;-><init>(I)V

    .line 705
    .line 706
    .line 707
    new-instance v7, LK1/e;

    .line 708
    .line 709
    iget v8, v3, Lz1/y;->g:I

    .line 710
    .line 711
    invoke-direct {v7, v8}, LK1/e;-><init>(I)V

    .line 712
    .line 713
    .line 714
    invoke-static {v1, v6, v7}, Lz1/M;->b(FLjava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 715
    .line 716
    .line 717
    move-result-object v6

    .line 718
    check-cast v6, LK1/e;

    .line 719
    .line 720
    iget v6, v6, LK1/e;->a:I

    .line 721
    .line 722
    new-instance v7, LK1/d;

    .line 723
    .line 724
    iget v8, v2, Lz1/y;->h:I

    .line 725
    .line 726
    invoke-direct {v7, v8}, LK1/d;-><init>(I)V

    .line 727
    .line 728
    .line 729
    new-instance v8, LK1/d;

    .line 730
    .line 731
    iget v10, v3, Lz1/y;->h:I

    .line 732
    .line 733
    invoke-direct {v8, v10}, LK1/d;-><init>(I)V

    .line 734
    .line 735
    .line 736
    invoke-static {v1, v7, v8}, Lz1/M;->b(FLjava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 737
    .line 738
    .line 739
    move-result-object v7

    .line 740
    check-cast v7, LK1/d;

    .line 741
    .line 742
    iget v7, v7, LK1/d;->a:I

    .line 743
    .line 744
    iget-object v2, v2, Lz1/y;->i:LK1/n;

    .line 745
    .line 746
    iget-object v3, v3, Lz1/y;->i:LK1/n;

    .line 747
    .line 748
    invoke-static {v1, v2, v3}, Lz1/M;->b(FLjava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 749
    .line 750
    .line 751
    move-result-object v1

    .line 752
    move-object/from16 v24, v1

    .line 753
    .line 754
    check-cast v24, LK1/n;

    .line 755
    .line 756
    move/from16 v16, v5

    .line 757
    .line 758
    move/from16 v22, v6

    .line 759
    .line 760
    move/from16 v23, v7

    .line 761
    .line 762
    move-object/from16 v19, v9

    .line 763
    .line 764
    invoke-direct/range {v14 .. v24}, Lz1/y;-><init>(IIJLK1/m;Lz1/B;LK1/f;IILK1/n;)V

    .line 765
    .line 766
    .line 767
    move-object/from16 v6, p2

    .line 768
    .line 769
    move-object/from16 v13, v25

    .line 770
    .line 771
    invoke-direct {v6, v13, v14}, Lz1/X;-><init>(Lz1/L;Lz1/y;)V

    .line 772
    .line 773
    .line 774
    iget-boolean v1, v0, Lx0/z0;->e:Z

    .line 775
    .line 776
    if-eqz v1, :cond_17

    .line 777
    .line 778
    iget-object v1, v0, Lx0/z0;->f:LI/C0$d;

    .line 779
    .line 780
    iget-object v1, v1, LI/C0$d;->h:Lz0/C0;

    .line 781
    .line 782
    invoke-virtual {v1}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 783
    .line 784
    .line 785
    move-result-object v1

    .line 786
    check-cast v1, LV0/y;

    .line 787
    .line 788
    iget-wide v7, v1, LV0/y;->a:J

    .line 789
    .line 790
    const/16 v21, 0x0

    .line 791
    .line 792
    const v22, 0xfffffe

    .line 793
    .line 794
    .line 795
    const-wide/16 v9, 0x0

    .line 796
    .line 797
    const/4 v11, 0x0

    .line 798
    const/4 v12, 0x0

    .line 799
    const-wide/16 v13, 0x0

    .line 800
    .line 801
    const/4 v15, 0x0

    .line 802
    const/16 v16, 0x0

    .line 803
    .line 804
    const-wide/16 v17, 0x0

    .line 805
    .line 806
    const/16 v19, 0x0

    .line 807
    .line 808
    const/16 v20, 0x0

    .line 809
    .line 810
    invoke-static/range {v6 .. v22}, Lz1/X;->a(Lz1/X;JJLD1/p;LD1/f;JLV0/e0;IJLz1/D;LK1/f;II)Lz1/X;

    .line 811
    .line 812
    .line 813
    move-result-object v6

    .line 814
    :cond_17
    move-object v2, v6

    .line 815
    iget-object v1, v0, Lx0/z0;->d:LI/C0$d;

    .line 816
    .line 817
    iget-object v1, v1, LI/C0$d;->h:Lz0/C0;

    .line 818
    .line 819
    invoke-virtual {v1}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 820
    .line 821
    .line 822
    move-result-object v1

    .line 823
    check-cast v1, LV0/y;

    .line 824
    .line 825
    iget-wide v5, v1, LV0/y;->a:J

    .line 826
    .line 827
    new-instance v1, Lx0/y0;

    .line 828
    .line 829
    iget-object v3, v0, Lx0/z0;->g:LH0/h;

    .line 830
    .line 831
    iget-object v0, v0, Lx0/z0;->h:Lx0/F0;

    .line 832
    .line 833
    invoke-direct {v1, v3, v0}, Lx0/y0;-><init>(LH0/h;Lx0/F0;)V

    .line 834
    .line 835
    .line 836
    const v0, 0x44fdd1bf

    .line 837
    .line 838
    .line 839
    const/4 v3, 0x1

    .line 840
    invoke-static {v0, v3, v1, v4}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 841
    .line 842
    .line 843
    move-result-object v3

    .line 844
    move-wide v0, v5

    .line 845
    const/16 v5, 0x180

    .line 846
    .line 847
    invoke-static/range {v0 .. v5}, Lx0/G0;->b(JLz1/X;Loi/p;Lz0/n;I)V

    .line 848
    .line 849
    .line 850
    goto :goto_7

    .line 851
    :cond_18
    invoke-interface {v4}, Lz0/n;->I()V

    .line 852
    .line 853
    .line 854
    :goto_7
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 855
    .line 856
    return-object v0
.end method
