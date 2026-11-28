.class public final LSb/C0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/q;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/q<",
        "LS/A;",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:LSb/U4;

.field public final synthetic b:LS/T0;

.field public final synthetic c:Z

.field public final synthetic d:Loi/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic e:Ljava/lang/Integer;

.field public final synthetic f:Ljava/lang/String;

.field public final synthetic g:Ljava/lang/String;

.field public final synthetic h:LO1/h;

.field public final synthetic j:La0/g;

.field public final synthetic k:LV0/y;


# direct methods
.method public constructor <init>(LSb/U4;LS/T0;ZLoi/a;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;LO1/h;La0/g;LV0/y;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LSb/C0;->a:LSb/U4;

    .line 5
    .line 6
    iput-object p2, p0, LSb/C0;->b:LS/T0;

    .line 7
    .line 8
    iput-boolean p3, p0, LSb/C0;->c:Z

    .line 9
    .line 10
    iput-object p4, p0, LSb/C0;->d:Loi/a;

    .line 11
    .line 12
    iput-object p5, p0, LSb/C0;->e:Ljava/lang/Integer;

    .line 13
    .line 14
    iput-object p6, p0, LSb/C0;->f:Ljava/lang/String;

    .line 15
    .line 16
    iput-object p7, p0, LSb/C0;->g:Ljava/lang/String;

    .line 17
    .line 18
    iput-object p8, p0, LSb/C0;->h:LO1/h;

    .line 19
    .line 20
    iput-object p9, p0, LSb/C0;->j:La0/g;

    .line 21
    .line 22
    iput-object p10, p0, LSb/C0;->k:LV0/y;

    .line 23
    .line 24
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 19

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    check-cast v1, LS/A;

    .line 6
    .line 7
    move-object/from16 v2, p2

    .line 8
    .line 9
    check-cast v2, Lz0/n;

    .line 10
    .line 11
    move-object/from16 v3, p3

    .line 12
    .line 13
    check-cast v3, Ljava/lang/Number;

    .line 14
    .line 15
    invoke-virtual {v3}, Ljava/lang/Number;->intValue()I

    .line 16
    .line 17
    .line 18
    move-result v3

    .line 19
    const-string v4, "$this$Card"

    .line 20
    .line 21
    invoke-static {v1, v4}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    and-int/lit8 v1, v3, 0x11

    .line 25
    .line 26
    const/16 v3, 0x10

    .line 27
    .line 28
    if-ne v1, v3, :cond_1

    .line 29
    .line 30
    invoke-interface {v2}, Lz0/n;->j()Z

    .line 31
    .line 32
    .line 33
    move-result v1

    .line 34
    if-nez v1, :cond_0

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_0
    invoke-interface {v2}, Lz0/n;->I()V

    .line 38
    .line 39
    .line 40
    goto/16 :goto_5

    .line 41
    .line 42
    :cond_1
    :goto_0
    sget-object v1, LO0/i$a;->a:LO0/i$a;

    .line 43
    .line 44
    sget-object v3, LO0/c$a;->a:LO0/e;

    .line 45
    .line 46
    const/4 v4, 0x0

    .line 47
    invoke-static {v3, v4}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 48
    .line 49
    .line 50
    move-result-object v3

    .line 51
    invoke-interface {v2}, Lz0/n;->m()J

    .line 52
    .line 53
    .line 54
    move-result-wide v5

    .line 55
    invoke-static {v5, v6}, Ljava/lang/Long;->hashCode(J)I

    .line 56
    .line 57
    .line 58
    move-result v5

    .line 59
    invoke-interface {v2}, Lz0/n;->q()Lz0/J0;

    .line 60
    .line 61
    .line 62
    move-result-object v6

    .line 63
    invoke-static {v1, v2}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 64
    .line 65
    .line 66
    move-result-object v7

    .line 67
    sget-object v8, Lo1/g;->I:Lo1/g$a;

    .line 68
    .line 69
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 70
    .line 71
    .line 72
    sget-object v8, Lo1/g$a;->b:Lo1/E$a;

    .line 73
    .line 74
    invoke-interface {v2}, Lz0/n;->k()Lz0/c;

    .line 75
    .line 76
    .line 77
    move-result-object v9

    .line 78
    if-eqz v9, :cond_10

    .line 79
    .line 80
    invoke-interface {v2}, Lz0/n;->G()V

    .line 81
    .line 82
    .line 83
    invoke-interface {v2}, Lz0/n;->g()Z

    .line 84
    .line 85
    .line 86
    move-result v9

    .line 87
    if-eqz v9, :cond_2

    .line 88
    .line 89
    invoke-interface {v2, v8}, Lz0/n;->H(Loi/a;)V

    .line 90
    .line 91
    .line 92
    goto :goto_1

    .line 93
    :cond_2
    invoke-interface {v2}, Lz0/n;->r()V

    .line 94
    .line 95
    .line 96
    :goto_1
    sget-object v8, Lo1/g$a;->f:Lo1/g$a$c;

    .line 97
    .line 98
    invoke-static {v3, v8, v2}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 99
    .line 100
    .line 101
    sget-object v3, Lo1/g$a;->e:Lo1/g$a$e;

    .line 102
    .line 103
    invoke-static {v6, v3, v2}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 104
    .line 105
    .line 106
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 107
    .line 108
    .line 109
    move-result-object v3

    .line 110
    sget-object v5, Lo1/g$a;->g:Lo1/g$a$b;

    .line 111
    .line 112
    invoke-static {v2, v3, v5}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 113
    .line 114
    .line 115
    sget-object v3, Lo1/g$a;->h:Lo1/g$a$a;

    .line 116
    .line 117
    invoke-static {v2, v3}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 118
    .line 119
    .line 120
    sget-object v3, Lo1/g$a;->d:Lo1/g$a$d;

    .line 121
    .line 122
    invoke-static {v7, v3, v2}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 123
    .line 124
    .line 125
    sget-object v3, LS/q;->a:LS/q;

    .line 126
    .line 127
    const v5, -0x35456b71    # -6113863.5f

    .line 128
    .line 129
    .line 130
    invoke-interface {v2, v5}, Lz0/n;->P(I)V

    .line 131
    .line 132
    .line 133
    iget-object v5, v0, LSb/C0;->a:LSb/U4;

    .line 134
    .line 135
    if-eqz v5, :cond_5

    .line 136
    .line 137
    sget-object v6, LRb/n;->d:Lz0/E1;

    .line 138
    .line 139
    invoke-interface {v2, v6}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 140
    .line 141
    .line 142
    move-result-object v6

    .line 143
    check-cast v6, Lbc/a;

    .line 144
    .line 145
    iget-wide v6, v6, Lbc/a;->S:J

    .line 146
    .line 147
    invoke-virtual {v3}, LS/q;->b()LO0/i;

    .line 148
    .line 149
    .line 150
    move-result-object v3

    .line 151
    sget-wide v12, LV0/y;->h:J

    .line 152
    .line 153
    new-instance v8, LV0/y;

    .line 154
    .line 155
    iget-wide v14, v5, LSb/U4;->b:J

    .line 156
    .line 157
    invoke-direct {v8, v14, v15}, LV0/y;-><init>(J)V

    .line 158
    .line 159
    .line 160
    invoke-static {v14, v15, v12, v13}, LV0/y;->c(JJ)Z

    .line 161
    .line 162
    .line 163
    move-result v9

    .line 164
    if-nez v9, :cond_3

    .line 165
    .line 166
    goto :goto_2

    .line 167
    :cond_3
    const/4 v8, 0x0

    .line 168
    :goto_2
    if-eqz v8, :cond_4

    .line 169
    .line 170
    new-instance v9, Lmh/z;

    .line 171
    .line 172
    iget-wide v10, v8, LV0/y;->a:J

    .line 173
    .line 174
    invoke-direct {v9, v10, v11}, Lmh/z;-><init>(J)V

    .line 175
    .line 176
    .line 177
    goto :goto_3

    .line 178
    :cond_4
    const/4 v9, 0x0

    .line 179
    :goto_3
    new-instance v8, Lmh/z;

    .line 180
    .line 181
    invoke-direct {v8, v6, v7}, Lmh/z;-><init>(J)V

    .line 182
    .line 183
    .line 184
    filled-new-array {v9, v8}, [Lmh/z;

    .line 185
    .line 186
    .line 187
    move-result-object v8

    .line 188
    invoke-static {v8}, Lbi/n;->P([Ljava/lang/Object;)Ljava/util/List;

    .line 189
    .line 190
    .line 191
    move-result-object v8

    .line 192
    sget v9, LSb/V4;->i:F

    .line 193
    .line 194
    new-instance v10, Lmh/z;

    .line 195
    .line 196
    invoke-static {v6, v7, v14, v15}, LF3/m;->A(JJ)J

    .line 197
    .line 198
    .line 199
    move-result-wide v6

    .line 200
    invoke-direct {v10, v6, v7}, Lmh/z;-><init>(J)V

    .line 201
    .line 202
    .line 203
    new-instance v11, Lmh/x;

    .line 204
    .line 205
    const/16 v16, 0x0

    .line 206
    .line 207
    move-object v14, v8

    .line 208
    move v15, v9

    .line 209
    move-object/from16 v17, v10

    .line 210
    .line 211
    invoke-direct/range {v11 .. v17}, Lmh/x;-><init>(JLjava/util/List;FFLmh/z;)V

    .line 212
    .line 213
    .line 214
    iget-object v5, v5, LSb/U4;->a:Lmh/w;

    .line 215
    .line 216
    const/4 v6, 0x4

    .line 217
    const/4 v7, 0x0

    .line 218
    invoke-static {v3, v5, v11, v7, v6}, Lmh/h;->b(LO0/i;Lmh/w;Lmh/x;Loi/l;I)LO0/i;

    .line 219
    .line 220
    .line 221
    move-result-object v3

    .line 222
    invoke-static {v3, v2}, LE1/M;->c(LO0/i;Lz0/n;)V

    .line 223
    .line 224
    .line 225
    goto :goto_4

    .line 226
    :cond_5
    const/4 v7, 0x0

    .line 227
    :goto_4
    invoke-interface {v2}, Lz0/n;->J()V

    .line 228
    .line 229
    .line 230
    const/4 v3, 0x3

    .line 231
    invoke-static {v1, v7, v3}, LS/f1;->v(LO0/i;LO0/e$b;I)LO0/i;

    .line 232
    .line 233
    .line 234
    move-result-object v1

    .line 235
    const/high16 v3, 0x3f800000    # 1.0f

    .line 236
    .line 237
    invoke-static {v1, v3}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 238
    .line 239
    .line 240
    move-result-object v1

    .line 241
    iget-object v3, v0, LSb/C0;->b:LS/T0;

    .line 242
    .line 243
    invoke-static {v1, v3}, LS/O0;->e(LO0/i;LS/R0;)LO0/i;

    .line 244
    .line 245
    .line 246
    move-result-object v1

    .line 247
    const v3, -0x3bced2e6

    .line 248
    .line 249
    .line 250
    invoke-interface {v2, v3}, Lz0/n;->P(I)V

    .line 251
    .line 252
    .line 253
    const v3, 0xca3d8b5

    .line 254
    .line 255
    .line 256
    invoke-interface {v2, v3}, Lz0/n;->P(I)V

    .line 257
    .line 258
    .line 259
    invoke-interface {v2}, Lz0/n;->J()V

    .line 260
    .line 261
    .line 262
    sget-object v3, Lp1/o0;->h:Lz0/E1;

    .line 263
    .line 264
    invoke-interface {v2, v3}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 265
    .line 266
    .line 267
    move-result-object v3

    .line 268
    check-cast v3, LO1/c;

    .line 269
    .line 270
    invoke-interface {v2}, Lz0/n;->A()Ljava/lang/Object;

    .line 271
    .line 272
    .line 273
    move-result-object v5

    .line 274
    sget-object v6, Lz0/n$a;->a:Lz0/n$a$a;

    .line 275
    .line 276
    if-ne v5, v6, :cond_6

    .line 277
    .line 278
    new-instance v5, LU1/F;

    .line 279
    .line 280
    invoke-direct {v5, v3}, LU1/F;-><init>(LO1/c;)V

    .line 281
    .line 282
    .line 283
    invoke-interface {v2, v5}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 284
    .line 285
    .line 286
    :cond_6
    check-cast v5, LU1/F;

    .line 287
    .line 288
    invoke-interface {v2}, Lz0/n;->A()Ljava/lang/Object;

    .line 289
    .line 290
    .line 291
    move-result-object v3

    .line 292
    if-ne v3, v6, :cond_7

    .line 293
    .line 294
    new-instance v3, LU1/n;

    .line 295
    .line 296
    invoke-direct {v3}, LU1/n;-><init>()V

    .line 297
    .line 298
    .line 299
    invoke-interface {v2, v3}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 300
    .line 301
    .line 302
    :cond_7
    move-object v9, v3

    .line 303
    check-cast v9, LU1/n;

    .line 304
    .line 305
    invoke-interface {v2}, Lz0/n;->A()Ljava/lang/Object;

    .line 306
    .line 307
    .line 308
    move-result-object v3

    .line 309
    if-ne v3, v6, :cond_8

    .line 310
    .line 311
    sget-object v3, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 312
    .line 313
    invoke-static {v3}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 314
    .line 315
    .line 316
    move-result-object v3

    .line 317
    invoke-interface {v2, v3}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 318
    .line 319
    .line 320
    :cond_8
    check-cast v3, Lz0/t0;

    .line 321
    .line 322
    invoke-interface {v2}, Lz0/n;->A()Ljava/lang/Object;

    .line 323
    .line 324
    .line 325
    move-result-object v7

    .line 326
    if-ne v7, v6, :cond_9

    .line 327
    .line 328
    new-instance v7, LU1/q;

    .line 329
    .line 330
    invoke-direct {v7, v9}, LU1/q;-><init>(LU1/n;)V

    .line 331
    .line 332
    .line 333
    invoke-interface {v2, v7}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 334
    .line 335
    .line 336
    :cond_9
    check-cast v7, LU1/q;

    .line 337
    .line 338
    invoke-interface {v2}, Lz0/n;->A()Ljava/lang/Object;

    .line 339
    .line 340
    .line 341
    move-result-object v8

    .line 342
    if-ne v8, v6, :cond_a

    .line 343
    .line 344
    sget-object v8, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 345
    .line 346
    sget-object v10, Lz0/v0;->a:Lz0/v0;

    .line 347
    .line 348
    new-instance v11, Lz0/C0;

    .line 349
    .line 350
    invoke-direct {v11, v8, v10}, Lz0/s1;-><init>(Ljava/lang/Object;Lz0/t1;)V

    .line 351
    .line 352
    .line 353
    invoke-interface {v2, v11}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 354
    .line 355
    .line 356
    move-object v8, v11

    .line 357
    :cond_a
    check-cast v8, Lz0/t0;

    .line 358
    .line 359
    invoke-interface {v2, v5}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 360
    .line 361
    .line 362
    move-result v10

    .line 363
    const/16 v11, 0x101

    .line 364
    .line 365
    invoke-interface {v2, v11}, Lz0/n;->e(I)Z

    .line 366
    .line 367
    .line 368
    move-result v11

    .line 369
    or-int/2addr v10, v11

    .line 370
    invoke-interface {v2}, Lz0/n;->A()Ljava/lang/Object;

    .line 371
    .line 372
    .line 373
    move-result-object v11

    .line 374
    if-nez v10, :cond_b

    .line 375
    .line 376
    if-ne v11, v6, :cond_c

    .line 377
    .line 378
    :cond_b
    new-instance v11, LSb/y0;

    .line 379
    .line 380
    invoke-direct {v11, v8, v5, v7, v3}, LSb/y0;-><init>(Lz0/t0;LU1/F;LU1/q;Lz0/t0;)V

    .line 381
    .line 382
    .line 383
    invoke-interface {v2, v11}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 384
    .line 385
    .line 386
    :cond_c
    check-cast v11, Lm1/a0;

    .line 387
    .line 388
    invoke-interface {v2}, Lz0/n;->A()Ljava/lang/Object;

    .line 389
    .line 390
    .line 391
    move-result-object v10

    .line 392
    if-ne v10, v6, :cond_d

    .line 393
    .line 394
    new-instance v10, LSb/z0;

    .line 395
    .line 396
    invoke-direct {v10, v3, v7}, LSb/z0;-><init>(Lz0/t0;LU1/q;)V

    .line 397
    .line 398
    .line 399
    invoke-interface {v2, v10}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 400
    .line 401
    .line 402
    :cond_d
    check-cast v10, Loi/a;

    .line 403
    .line 404
    invoke-interface {v2, v5}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 405
    .line 406
    .line 407
    move-result v3

    .line 408
    invoke-interface {v2}, Lz0/n;->A()Ljava/lang/Object;

    .line 409
    .line 410
    .line 411
    move-result-object v7

    .line 412
    if-nez v3, :cond_e

    .line 413
    .line 414
    if-ne v7, v6, :cond_f

    .line 415
    .line 416
    :cond_e
    new-instance v7, LSb/A0;

    .line 417
    .line 418
    invoke-direct {v7, v5}, LSb/A0;-><init>(LU1/F;)V

    .line 419
    .line 420
    .line 421
    invoke-interface {v2, v7}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 422
    .line 423
    .line 424
    :cond_f
    check-cast v7, Loi/l;

    .line 425
    .line 426
    invoke-static {v1, v4, v7}, Lw1/v;->b(LO0/i;ZLoi/l;)LO0/i;

    .line 427
    .line 428
    .line 429
    move-result-object v1

    .line 430
    new-instance v7, LSb/B0;

    .line 431
    .line 432
    iget-object v15, v0, LSb/C0;->g:Ljava/lang/String;

    .line 433
    .line 434
    iget-object v3, v0, LSb/C0;->h:LO1/h;

    .line 435
    .line 436
    move-object v4, v11

    .line 437
    iget-boolean v11, v0, LSb/C0;->c:Z

    .line 438
    .line 439
    iget-object v12, v0, LSb/C0;->d:Loi/a;

    .line 440
    .line 441
    iget-object v13, v0, LSb/C0;->e:Ljava/lang/Integer;

    .line 442
    .line 443
    iget-object v14, v0, LSb/C0;->f:Ljava/lang/String;

    .line 444
    .line 445
    iget-object v5, v0, LSb/C0;->j:La0/g;

    .line 446
    .line 447
    iget-object v0, v0, LSb/C0;->k:LV0/y;

    .line 448
    .line 449
    move-object/from16 v18, v0

    .line 450
    .line 451
    move-object/from16 v16, v3

    .line 452
    .line 453
    move-object/from16 v17, v5

    .line 454
    .line 455
    invoke-direct/range {v7 .. v18}, LSb/B0;-><init>(Lz0/t0;LU1/n;Loi/a;ZLoi/a;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;LO1/h;La0/g;LV0/y;)V

    .line 456
    .line 457
    .line 458
    const v0, 0x478ef317

    .line 459
    .line 460
    .line 461
    const/4 v3, 0x1

    .line 462
    invoke-static {v0, v3, v7, v2}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 463
    .line 464
    .line 465
    move-result-object v0

    .line 466
    const/16 v3, 0x30

    .line 467
    .line 468
    invoke-static {v1, v0, v4, v2, v3}, Lm1/L;->a(LO0/i;LH0/h;Lm1/a0;Lz0/n;I)V

    .line 469
    .line 470
    .line 471
    invoke-interface {v2}, Lz0/n;->J()V

    .line 472
    .line 473
    .line 474
    invoke-interface {v2}, Lz0/n;->u()V

    .line 475
    .line 476
    .line 477
    :goto_5
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 478
    .line 479
    return-object v0

    .line 480
    :cond_10
    invoke-static {}, LNj/K;->g()V

    .line 481
    .line 482
    .line 483
    const/4 v7, 0x0

    .line 484
    throw v7
.end method
