.class public final Lw0/i0;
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
.field public final synthetic a:F

.field public final synthetic b:LS/T0;

.field public final synthetic c:LH0/h;

.field public final synthetic d:J

.field public final synthetic e:LH0/h;

.field public final synthetic f:J


# direct methods
.method public constructor <init>(FLS/T0;LH0/h;JLH0/h;J)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, Lw0/i0;->a:F

    .line 5
    .line 6
    iput-object p2, p0, Lw0/i0;->b:LS/T0;

    .line 7
    .line 8
    iput-object p3, p0, Lw0/i0;->c:LH0/h;

    .line 9
    .line 10
    iput-wide p4, p0, Lw0/i0;->d:J

    .line 11
    .line 12
    iput-object p6, p0, Lw0/i0;->e:LH0/h;

    .line 13
    .line 14
    iput-wide p7, p0, Lw0/i0;->f:J

    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 25

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v6, p1

    .line 4
    .line 5
    check-cast v6, Lz0/n;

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
    const/4 v11, 0x1

    .line 18
    const/4 v12, 0x2

    .line 19
    if-eq v2, v12, :cond_0

    .line 20
    .line 21
    move v2, v11

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    const/4 v2, 0x0

    .line 24
    :goto_0
    and-int/2addr v1, v11

    .line 25
    invoke-interface {v6, v1, v2}, Lz0/n;->s(IZ)Z

    .line 26
    .line 27
    .line 28
    move-result v1

    .line 29
    if-eqz v1, :cond_b

    .line 30
    .line 31
    sget-object v1, Ly0/A;->SlowEffects:Ly0/A;

    .line 32
    .line 33
    invoke-static {v1, v6}, Lw0/U2;->b(Ly0/A;Lz0/n;)LI/E;

    .line 34
    .line 35
    .line 36
    move-result-object v13

    .line 37
    sget-object v1, Ly0/A;->FastEffects:Ly0/A;

    .line 38
    .line 39
    invoke-static {v1, v6}, Lw0/U2;->b(Ly0/A;Lz0/n;)LI/E;

    .line 40
    .line 41
    .line 42
    move-result-object v14

    .line 43
    sget-object v1, Ly0/A;->FastSpatial:Ly0/A;

    .line 44
    .line 45
    invoke-static {v1, v6}, Lw0/U2;->b(Ly0/A;Lz0/n;)LI/E;

    .line 46
    .line 47
    .line 48
    move-result-object v15

    .line 49
    sget-object v1, Ly0/A;->DefaultEffects:Ly0/A;

    .line 50
    .line 51
    invoke-static {v1, v6}, Lw0/U2;->b(Ly0/A;Lz0/n;)LI/E;

    .line 52
    .line 53
    .line 54
    move-result-object v1

    .line 55
    sget-object v2, LO0/i$a;->a:LO0/i$a;

    .line 56
    .line 57
    iget v3, v0, Lw0/i0;->a:F

    .line 58
    .line 59
    const/4 v4, 0x0

    .line 60
    invoke-static {v2, v4, v3, v11}, LS/f1;->b(LO0/i;FFI)LO0/i;

    .line 61
    .line 62
    .line 63
    move-result-object v3

    .line 64
    iget-object v5, v0, Lw0/i0;->b:LS/T0;

    .line 65
    .line 66
    invoke-static {v3, v5}, LS/O0;->e(LO0/i;LS/R0;)LO0/i;

    .line 67
    .line 68
    .line 69
    move-result-object v3

    .line 70
    invoke-interface {v6}, Lz0/n;->A()Ljava/lang/Object;

    .line 71
    .line 72
    .line 73
    move-result-object v5

    .line 74
    sget-object v7, Lz0/n$a;->a:Lz0/n$a$a;

    .line 75
    .line 76
    if-ne v5, v7, :cond_1

    .line 77
    .line 78
    new-instance v5, Lw0/n0;

    .line 79
    .line 80
    invoke-direct {v5}, Lw0/n0;-><init>()V

    .line 81
    .line 82
    .line 83
    invoke-interface {v6, v5}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 84
    .line 85
    .line 86
    :cond_1
    check-cast v5, Lw0/n0;

    .line 87
    .line 88
    invoke-interface {v6}, Lz0/n;->K()I

    .line 89
    .line 90
    .line 91
    move-result v7

    .line 92
    invoke-interface {v6}, Lz0/n;->q()Lz0/J0;

    .line 93
    .line 94
    .line 95
    move-result-object v8

    .line 96
    invoke-static {v3, v6}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 97
    .line 98
    .line 99
    move-result-object v3

    .line 100
    sget-object v9, Lo1/g;->I:Lo1/g$a;

    .line 101
    .line 102
    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 103
    .line 104
    .line 105
    sget-object v9, Lo1/g$a;->b:Lo1/E$a;

    .line 106
    .line 107
    invoke-interface {v6}, Lz0/n;->k()Lz0/c;

    .line 108
    .line 109
    .line 110
    move-result-object v16

    .line 111
    const/16 v17, 0x0

    .line 112
    .line 113
    if-eqz v16, :cond_a

    .line 114
    .line 115
    invoke-interface {v6}, Lz0/n;->G()V

    .line 116
    .line 117
    .line 118
    invoke-interface {v6}, Lz0/n;->g()Z

    .line 119
    .line 120
    .line 121
    move-result v16

    .line 122
    if-eqz v16, :cond_2

    .line 123
    .line 124
    invoke-interface {v6, v9}, Lz0/n;->H(Loi/a;)V

    .line 125
    .line 126
    .line 127
    :goto_1
    const/16 p1, 0x0

    .line 128
    .line 129
    goto :goto_2

    .line 130
    :cond_2
    invoke-interface {v6}, Lz0/n;->r()V

    .line 131
    .line 132
    .line 133
    goto :goto_1

    .line 134
    :goto_2
    sget-object v10, Lo1/g$a;->f:Lo1/g$a$c;

    .line 135
    .line 136
    invoke-static {v5, v10, v6}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 137
    .line 138
    .line 139
    sget-object v5, Lo1/g$a;->e:Lo1/g$a$e;

    .line 140
    .line 141
    invoke-static {v8, v5, v6}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 142
    .line 143
    .line 144
    sget-object v8, Lo1/g$a;->g:Lo1/g$a$b;

    .line 145
    .line 146
    invoke-interface {v6}, Lz0/n;->g()Z

    .line 147
    .line 148
    .line 149
    move-result v16

    .line 150
    if-nez v16, :cond_3

    .line 151
    .line 152
    invoke-interface {v6}, Lz0/n;->A()Ljava/lang/Object;

    .line 153
    .line 154
    .line 155
    move-result-object v4

    .line 156
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 157
    .line 158
    .line 159
    move-result-object v11

    .line 160
    invoke-static {v4, v11}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 161
    .line 162
    .line 163
    move-result v4

    .line 164
    if-nez v4, :cond_4

    .line 165
    .line 166
    :cond_3
    invoke-static {v7, v6, v7, v8}, LF9/f;->d(ILz0/n;ILo1/g$a$b;)V

    .line 167
    .line 168
    .line 169
    :cond_4
    sget-object v11, Lo1/g$a;->d:Lo1/g$a$d;

    .line 170
    .line 171
    invoke-static {v3, v11, v6}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 172
    .line 173
    .line 174
    const-string v3, "leadingIcon"

    .line 175
    .line 176
    invoke-static {v2, v3}, Lm1/D;->b(LO0/i;Ljava/lang/Object;)LO0/i;

    .line 177
    .line 178
    .line 179
    move-result-object v3

    .line 180
    iget-object v4, v0, Lw0/i0;->c:LH0/h;

    .line 181
    .line 182
    if-eqz v4, :cond_5

    .line 183
    .line 184
    const/4 v7, 0x1

    .line 185
    goto :goto_3

    .line 186
    :cond_5
    move/from16 v7, p1

    .line 187
    .line 188
    :goto_3
    sget-object v12, LO0/c$a;->m:LO0/e$a;

    .line 189
    .line 190
    move-object/from16 v18, v5

    .line 191
    .line 192
    const/16 v5, 0xc

    .line 193
    .line 194
    move-object/from16 v19, v2

    .line 195
    .line 196
    invoke-static {v15, v12, v5}, LH/p0;->b(LI/E;LO0/e$a;I)LH/N0;

    .line 197
    .line 198
    .line 199
    move-result-object v2

    .line 200
    move-object/from16 v20, v3

    .line 201
    .line 202
    const/4 v5, 0x2

    .line 203
    invoke-static {v13, v5}, LH/p0;->e(LI/E;I)LH/N0;

    .line 204
    .line 205
    .line 206
    move-result-object v3

    .line 207
    invoke-virtual {v2, v3}, LH/M0;->b(LH/M0;)LH/N0;

    .line 208
    .line 209
    .line 210
    move-result-object v3

    .line 211
    const/16 v2, 0xc

    .line 212
    .line 213
    invoke-static {v1, v12, v2}, LH/p0;->i(LI/E;LO0/e$a;I)LH/P0;

    .line 214
    .line 215
    .line 216
    move-result-object v12

    .line 217
    invoke-static {v14, v5}, LH/p0;->f(LI/E;I)LH/P0;

    .line 218
    .line 219
    .line 220
    move-result-object v2

    .line 221
    invoke-virtual {v12, v2}, LH/O0;->b(LH/O0;)LH/P0;

    .line 222
    .line 223
    .line 224
    move-result-object v2

    .line 225
    new-instance v5, Lw0/g0;

    .line 226
    .line 227
    move-object v12, v1

    .line 228
    move-object/from16 v21, v2

    .line 229
    .line 230
    iget-wide v1, v0, Lw0/i0;->d:J

    .line 231
    .line 232
    invoke-direct {v5, v1, v2, v4}, Lw0/g0;-><init>(JLH0/h;)V

    .line 233
    .line 234
    .line 235
    const v1, 0x28fd8f67

    .line 236
    .line 237
    .line 238
    const/4 v2, 0x1

    .line 239
    invoke-static {v1, v2, v5, v6}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 240
    .line 241
    .line 242
    move-result-object v1

    .line 243
    const/4 v5, 0x0

    .line 244
    move-object v2, v8

    .line 245
    const v8, 0x30030

    .line 246
    .line 247
    .line 248
    move-object v4, v9

    .line 249
    const/16 v9, 0x10

    .line 250
    .line 251
    move-object/from16 p2, v6

    .line 252
    .line 253
    move-object v6, v1

    .line 254
    move v1, v7

    .line 255
    move-object/from16 v7, p2

    .line 256
    .line 257
    move-object/from16 v24, v2

    .line 258
    .line 259
    move-object/from16 v22, v4

    .line 260
    .line 261
    move-object/from16 p2, v14

    .line 262
    .line 263
    move-object/from16 v23, v18

    .line 264
    .line 265
    move-object/from16 v14, v19

    .line 266
    .line 267
    move-object/from16 v2, v20

    .line 268
    .line 269
    move-object/from16 v4, v21

    .line 270
    .line 271
    move-object/from16 v18, v12

    .line 272
    .line 273
    const/4 v12, 0x0

    .line 274
    invoke-static/range {v1 .. v9}, LH/S;->d(ZLO0/i;LH/N0;LH/P0;Ljava/lang/String;LH0/h;Lz0/n;II)V

    .line 275
    .line 276
    .line 277
    move-object v6, v7

    .line 278
    const-string v1, "label"

    .line 279
    .line 280
    invoke-static {v14, v1}, Lm1/D;->b(LO0/i;Ljava/lang/Object;)LO0/i;

    .line 281
    .line 282
    .line 283
    move-result-object v1

    .line 284
    sget v2, Lw0/l0;->a:F

    .line 285
    .line 286
    const/4 v5, 0x2

    .line 287
    invoke-static {v1, v2, v12, v5}, LS/O0;->h(LO0/i;FFI)LO0/i;

    .line 288
    .line 289
    .line 290
    move-result-object v1

    .line 291
    sget-object v2, LS/e;->a:LS/e$k;

    .line 292
    .line 293
    sget-object v3, LO0/c$a;->k:LO0/e$b;

    .line 294
    .line 295
    const/16 v4, 0x36

    .line 296
    .line 297
    invoke-static {v2, v3, v6, v4}, LS/Y0;->a(LS/e$e;LO0/e$b;Lz0/n;I)LS/a1;

    .line 298
    .line 299
    .line 300
    move-result-object v2

    .line 301
    invoke-interface {v6}, Lz0/n;->K()I

    .line 302
    .line 303
    .line 304
    move-result v3

    .line 305
    invoke-interface {v6}, Lz0/n;->q()Lz0/J0;

    .line 306
    .line 307
    .line 308
    move-result-object v4

    .line 309
    invoke-static {v1, v6}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 310
    .line 311
    .line 312
    move-result-object v1

    .line 313
    invoke-interface {v6}, Lz0/n;->k()Lz0/c;

    .line 314
    .line 315
    .line 316
    move-result-object v5

    .line 317
    if-eqz v5, :cond_9

    .line 318
    .line 319
    invoke-interface {v6}, Lz0/n;->G()V

    .line 320
    .line 321
    .line 322
    invoke-interface {v6}, Lz0/n;->g()Z

    .line 323
    .line 324
    .line 325
    move-result v5

    .line 326
    if-eqz v5, :cond_6

    .line 327
    .line 328
    move-object/from16 v5, v22

    .line 329
    .line 330
    invoke-interface {v6, v5}, Lz0/n;->H(Loi/a;)V

    .line 331
    .line 332
    .line 333
    goto :goto_4

    .line 334
    :cond_6
    invoke-interface {v6}, Lz0/n;->r()V

    .line 335
    .line 336
    .line 337
    :goto_4
    invoke-static {v2, v10, v6}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 338
    .line 339
    .line 340
    move-object/from16 v2, v23

    .line 341
    .line 342
    invoke-static {v4, v2, v6}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 343
    .line 344
    .line 345
    invoke-interface {v6}, Lz0/n;->g()Z

    .line 346
    .line 347
    .line 348
    move-result v2

    .line 349
    if-nez v2, :cond_7

    .line 350
    .line 351
    invoke-interface {v6}, Lz0/n;->A()Ljava/lang/Object;

    .line 352
    .line 353
    .line 354
    move-result-object v2

    .line 355
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 356
    .line 357
    .line 358
    move-result-object v4

    .line 359
    invoke-static {v2, v4}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 360
    .line 361
    .line 362
    move-result v2

    .line 363
    if-nez v2, :cond_8

    .line 364
    .line 365
    :cond_7
    move-object/from16 v2, v24

    .line 366
    .line 367
    invoke-static {v3, v6, v3, v2}, LF9/f;->d(ILz0/n;ILo1/g$a$b;)V

    .line 368
    .line 369
    .line 370
    :cond_8
    invoke-static {v1, v11, v6}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 371
    .line 372
    .line 373
    invoke-static/range {p1 .. p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 374
    .line 375
    .line 376
    move-result-object v1

    .line 377
    iget-object v0, v0, Lw0/i0;->e:LH0/h;

    .line 378
    .line 379
    invoke-virtual {v0, v6, v1}, LH0/h;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 380
    .line 381
    .line 382
    invoke-interface {v6}, Lz0/n;->u()V

    .line 383
    .line 384
    .line 385
    const-string v0, "trailingIcon"

    .line 386
    .line 387
    invoke-static {v14, v0}, Lm1/D;->b(LO0/i;Ljava/lang/Object;)LO0/i;

    .line 388
    .line 389
    .line 390
    move-result-object v1

    .line 391
    sget-object v0, LO0/c$a;->o:LO0/e$a;

    .line 392
    .line 393
    const/16 v2, 0xc

    .line 394
    .line 395
    invoke-static {v15, v0, v2}, LH/p0;->b(LI/E;LO0/e$a;I)LH/N0;

    .line 396
    .line 397
    .line 398
    move-result-object v3

    .line 399
    const/4 v5, 0x2

    .line 400
    invoke-static {v13, v5}, LH/p0;->e(LI/E;I)LH/N0;

    .line 401
    .line 402
    .line 403
    move-result-object v4

    .line 404
    invoke-virtual {v3, v4}, LH/M0;->b(LH/M0;)LH/N0;

    .line 405
    .line 406
    .line 407
    move-result-object v3

    .line 408
    move-object/from16 v12, v18

    .line 409
    .line 410
    invoke-static {v12, v0, v2}, LH/p0;->i(LI/E;LO0/e$a;I)LH/P0;

    .line 411
    .line 412
    .line 413
    move-result-object v0

    .line 414
    move-object/from16 v2, p2

    .line 415
    .line 416
    invoke-static {v2, v5}, LH/p0;->f(LI/E;I)LH/P0;

    .line 417
    .line 418
    .line 419
    move-result-object v2

    .line 420
    invoke-virtual {v0, v2}, LH/O0;->b(LH/O0;)LH/P0;

    .line 421
    .line 422
    .line 423
    move-result-object v0

    .line 424
    new-instance v2, Lw0/h0;

    .line 425
    .line 426
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    .line 427
    .line 428
    .line 429
    const v4, 0x718fd7d0

    .line 430
    .line 431
    .line 432
    const/4 v5, 0x1

    .line 433
    invoke-static {v4, v5, v2, v6}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 434
    .line 435
    .line 436
    move-result-object v5

    .line 437
    const/4 v4, 0x0

    .line 438
    const v7, 0x30030

    .line 439
    .line 440
    .line 441
    const/16 v8, 0x10

    .line 442
    .line 443
    move-object v2, v3

    .line 444
    move-object v3, v0

    .line 445
    move/from16 v0, p1

    .line 446
    .line 447
    invoke-static/range {v0 .. v8}, LH/S;->d(ZLO0/i;LH/N0;LH/P0;Ljava/lang/String;LH0/h;Lz0/n;II)V

    .line 448
    .line 449
    .line 450
    invoke-interface {v6}, Lz0/n;->u()V

    .line 451
    .line 452
    .line 453
    goto :goto_5

    .line 454
    :cond_9
    invoke-static {}, LNj/K;->g()V

    .line 455
    .line 456
    .line 457
    throw v17

    .line 458
    :cond_a
    invoke-static {}, LNj/K;->g()V

    .line 459
    .line 460
    .line 461
    throw v17

    .line 462
    :cond_b
    invoke-interface {v6}, Lz0/n;->I()V

    .line 463
    .line 464
    .line 465
    :goto_5
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 466
    .line 467
    return-object v0
.end method
