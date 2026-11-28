.class public final Lla/p0$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/q;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lla/p0;->a(Lla/v0;JLO0/i;ZFLoi/r;Lz0/n;II)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/q<",
        "LS/v;",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lla/v0;

.field public final synthetic b:Z

.field public final synthetic c:Z

.field public final synthetic d:F

.field public final synthetic e:J

.field public final synthetic f:Z

.field public final synthetic g:Loi/r;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/r<",
            "Lmh/w;",
            "Lla/c;",
            "Lz0/n;",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lla/v0;ZZFJZLoi/r;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lla/v0;",
            "ZZFJZ",
            "Loi/r<",
            "-",
            "Lmh/w;",
            "-",
            "Lla/c;",
            "-",
            "Lz0/n;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lla/p0$a;->a:Lla/v0;

    .line 5
    .line 6
    iput-boolean p2, p0, Lla/p0$a;->b:Z

    .line 7
    .line 8
    iput-boolean p3, p0, Lla/p0$a;->c:Z

    .line 9
    .line 10
    iput p4, p0, Lla/p0$a;->d:F

    .line 11
    .line 12
    iput-wide p5, p0, Lla/p0$a;->e:J

    .line 13
    .line 14
    iput-boolean p7, p0, Lla/p0$a;->f:Z

    .line 15
    .line 16
    iput-object p8, p0, Lla/p0$a;->g:Loi/r;

    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 41

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    const/4 v2, 0x6

    .line 4
    move-object/from16 v3, p1

    .line 5
    .line 6
    check-cast v3, LS/v;

    .line 7
    .line 8
    move-object/from16 v9, p2

    .line 9
    .line 10
    check-cast v9, Lz0/n;

    .line 11
    .line 12
    move-object/from16 v4, p3

    .line 13
    .line 14
    check-cast v4, Ljava/lang/Number;

    .line 15
    .line 16
    invoke-virtual {v4}, Ljava/lang/Number;->intValue()I

    .line 17
    .line 18
    .line 19
    move-result v4

    .line 20
    const-string v5, "$this$BoxWithConstraints"

    .line 21
    .line 22
    invoke-static {v3, v5}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    and-int/lit8 v5, v4, 0x6

    .line 26
    .line 27
    if-nez v5, :cond_1

    .line 28
    .line 29
    invoke-interface {v9, v3}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 30
    .line 31
    .line 32
    move-result v5

    .line 33
    if-eqz v5, :cond_0

    .line 34
    .line 35
    const/4 v5, 0x4

    .line 36
    goto :goto_0

    .line 37
    :cond_0
    const/4 v5, 0x2

    .line 38
    :goto_0
    or-int/2addr v4, v5

    .line 39
    :cond_1
    and-int/lit8 v4, v4, 0x13

    .line 40
    .line 41
    const/16 v5, 0x12

    .line 42
    .line 43
    if-ne v4, v5, :cond_3

    .line 44
    .line 45
    invoke-interface {v9}, Lz0/n;->j()Z

    .line 46
    .line 47
    .line 48
    move-result v4

    .line 49
    if-nez v4, :cond_2

    .line 50
    .line 51
    goto :goto_1

    .line 52
    :cond_2
    invoke-interface {v9}, Lz0/n;->I()V

    .line 53
    .line 54
    .line 55
    goto/16 :goto_f

    .line 56
    .line 57
    :cond_3
    :goto_1
    invoke-interface {v3}, LS/v;->d()F

    .line 58
    .line 59
    .line 60
    move-result v13

    .line 61
    const/4 v3, 0x0

    .line 62
    int-to-float v4, v3

    .line 63
    invoke-static {v13, v4}, LO1/f;->a(FF)I

    .line 64
    .line 65
    .line 66
    move-result v5

    .line 67
    if-gtz v5, :cond_4

    .line 68
    .line 69
    goto/16 :goto_f

    .line 70
    .line 71
    :cond_4
    invoke-static {v9}, LRb/I;->e(Lz0/n;)Z

    .line 72
    .line 73
    .line 74
    move-result v11

    .line 75
    invoke-static {v11}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 76
    .line 77
    .line 78
    move-result-object v5

    .line 79
    iget-object v7, v0, Lla/p0$a;->a:Lla/v0;

    .line 80
    .line 81
    iget-object v8, v7, Lla/v0;->b:Ljava/lang/String;

    .line 82
    .line 83
    const v10, -0x827481d

    .line 84
    .line 85
    .line 86
    invoke-interface {v9, v10}, Lz0/n;->P(I)V

    .line 87
    .line 88
    .line 89
    invoke-interface {v9, v11}, Lz0/n;->c(Z)Z

    .line 90
    .line 91
    .line 92
    move-result v10

    .line 93
    iget-boolean v12, v0, Lla/p0$a;->b:Z

    .line 94
    .line 95
    invoke-interface {v9, v12}, Lz0/n;->c(Z)Z

    .line 96
    .line 97
    .line 98
    move-result v12

    .line 99
    or-int/2addr v10, v12

    .line 100
    iget-boolean v12, v0, Lla/p0$a;->c:Z

    .line 101
    .line 102
    invoke-interface {v9, v12}, Lz0/n;->c(Z)Z

    .line 103
    .line 104
    .line 105
    move-result v12

    .line 106
    or-int/2addr v10, v12

    .line 107
    invoke-interface {v9, v13}, Lz0/n;->d(F)Z

    .line 108
    .line 109
    .line 110
    move-result v12

    .line 111
    or-int/2addr v10, v12

    .line 112
    invoke-interface {v9}, Lz0/n;->A()Ljava/lang/Object;

    .line 113
    .line 114
    .line 115
    move-result-object v12

    .line 116
    sget-object v14, Lz0/n$a;->a:Lz0/n$a$a;

    .line 117
    .line 118
    if-nez v10, :cond_6

    .line 119
    .line 120
    if-ne v12, v14, :cond_5

    .line 121
    .line 122
    goto :goto_2

    .line 123
    :cond_5
    move v15, v11

    .line 124
    move-object v2, v14

    .line 125
    move v14, v13

    .line 126
    goto :goto_3

    .line 127
    :cond_6
    :goto_2
    new-instance v10, Lla/o0;

    .line 128
    .line 129
    move-object v12, v14

    .line 130
    move v14, v13

    .line 131
    iget-boolean v13, v0, Lla/p0$a;->c:Z

    .line 132
    .line 133
    const/4 v15, 0x0

    .line 134
    move-object/from16 v16, v12

    .line 135
    .line 136
    iget-boolean v12, v0, Lla/p0$a;->b:Z

    .line 137
    .line 138
    move-object/from16 v2, v16

    .line 139
    .line 140
    invoke-direct/range {v10 .. v15}, Lla/o0;-><init>(ZZZFLkotlin/coroutines/Continuation;)V

    .line 141
    .line 142
    .line 143
    move v15, v11

    .line 144
    invoke-interface {v9, v10}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 145
    .line 146
    .line 147
    move-object v12, v10

    .line 148
    :goto_3
    check-cast v12, Loi/p;

    .line 149
    .line 150
    invoke-interface {v9}, Lz0/n;->J()V

    .line 151
    .line 152
    .line 153
    iget-object v10, v7, Lla/v0;->d:Ljava/lang/String;

    .line 154
    .line 155
    invoke-static {v5, v8, v10, v12, v9}, Lz0/V;->e(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 156
    .line 157
    .line 158
    const v5, -0x826f82a

    .line 159
    .line 160
    .line 161
    invoke-interface {v9, v5}, Lz0/n;->P(I)V

    .line 162
    .line 163
    .line 164
    invoke-interface {v9, v14}, Lz0/n;->d(F)Z

    .line 165
    .line 166
    .line 167
    move-result v5

    .line 168
    invoke-interface {v9}, Lz0/n;->A()Ljava/lang/Object;

    .line 169
    .line 170
    .line 171
    move-result-object v8

    .line 172
    const/high16 v11, 0x3f800000    # 1.0f

    .line 173
    .line 174
    if-nez v5, :cond_7

    .line 175
    .line 176
    if-ne v8, v2, :cond_8

    .line 177
    .line 178
    :cond_7
    mul-float v13, v14, v11

    .line 179
    .line 180
    new-instance v8, LO1/f;

    .line 181
    .line 182
    invoke-direct {v8, v13}, LO1/f;-><init>(F)V

    .line 183
    .line 184
    .line 185
    invoke-interface {v9, v8}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 186
    .line 187
    .line 188
    :cond_8
    check-cast v8, LO1/f;

    .line 189
    .line 190
    iget v12, v8, LO1/f;->a:F

    .line 191
    .line 192
    invoke-interface {v9}, Lz0/n;->J()V

    .line 193
    .line 194
    .line 195
    const v5, -0x826b5dd

    .line 196
    .line 197
    .line 198
    invoke-interface {v9, v5}, Lz0/n;->P(I)V

    .line 199
    .line 200
    .line 201
    const/high16 v5, 0x40000000    # 2.0f

    .line 202
    .line 203
    iget v8, v0, Lla/p0$a;->d:F

    .line 204
    .line 205
    if-eqz v15, :cond_9

    .line 206
    .line 207
    mul-float v13, v12, v5

    .line 208
    .line 209
    invoke-static {v8, v13, v9}, Lla/p0;->h(FFLz0/n;)F

    .line 210
    .line 211
    .line 212
    move-result v8

    .line 213
    :cond_9
    move/from16 v16, v8

    .line 214
    .line 215
    invoke-interface {v9}, Lz0/n;->J()V

    .line 216
    .line 217
    .line 218
    mul-float v13, v14, v11

    .line 219
    .line 220
    mul-float v13, v13, v16

    .line 221
    .line 222
    mul-float/2addr v5, v13

    .line 223
    add-float v8, v13, v5

    .line 224
    .line 225
    move/from16 p1, v15

    .line 226
    .line 227
    invoke-static {v9}, LGj/f;->m(Lz0/n;)Lmh/w;

    .line 228
    .line 229
    .line 230
    move-result-object v15

    .line 231
    move/from16 p2, v14

    .line 232
    .line 233
    sget-object v14, LO0/i$a;->a:LO0/i$a;

    .line 234
    .line 235
    invoke-static {v14, v11}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 236
    .line 237
    .line 238
    move-result-object v1

    .line 239
    invoke-static {v1, v8}, LS/f1;->i(LO0/i;F)LO0/i;

    .line 240
    .line 241
    .line 242
    move-result-object v1

    .line 243
    move/from16 p3, v12

    .line 244
    .line 245
    sget-object v12, LO0/c$a;->a:LO0/e;

    .line 246
    .line 247
    invoke-static {v12, v3}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 248
    .line 249
    .line 250
    move-result-object v11

    .line 251
    invoke-interface {v9}, Lz0/n;->m()J

    .line 252
    .line 253
    .line 254
    move-result-wide v18

    .line 255
    invoke-static/range {v18 .. v19}, Ljava/lang/Long;->hashCode(J)I

    .line 256
    .line 257
    .line 258
    move-result v18

    .line 259
    invoke-interface {v9}, Lz0/n;->q()Lz0/J0;

    .line 260
    .line 261
    .line 262
    move-result-object v3

    .line 263
    invoke-static {v1, v9}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 264
    .line 265
    .line 266
    move-result-object v1

    .line 267
    sget-object v20, Lo1/g;->I:Lo1/g$a;

    .line 268
    .line 269
    invoke-virtual/range {v20 .. v20}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 270
    .line 271
    .line 272
    move-object/from16 v20, v12

    .line 273
    .line 274
    sget-object v12, Lo1/g$a;->b:Lo1/E$a;

    .line 275
    .line 276
    invoke-interface {v9}, Lz0/n;->k()Lz0/c;

    .line 277
    .line 278
    .line 279
    move-result-object v21

    .line 280
    const/16 v22, 0x0

    .line 281
    .line 282
    if-eqz v21, :cond_1f

    .line 283
    .line 284
    invoke-interface {v9}, Lz0/n;->G()V

    .line 285
    .line 286
    .line 287
    invoke-interface {v9}, Lz0/n;->g()Z

    .line 288
    .line 289
    .line 290
    move-result v21

    .line 291
    if-eqz v21, :cond_a

    .line 292
    .line 293
    invoke-interface {v9, v12}, Lz0/n;->H(Loi/a;)V

    .line 294
    .line 295
    .line 296
    :goto_4
    move-object/from16 v21, v12

    .line 297
    .line 298
    goto :goto_5

    .line 299
    :cond_a
    invoke-interface {v9}, Lz0/n;->r()V

    .line 300
    .line 301
    .line 302
    goto :goto_4

    .line 303
    :goto_5
    sget-object v12, Lo1/g$a;->f:Lo1/g$a$c;

    .line 304
    .line 305
    invoke-static {v11, v12, v9}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 306
    .line 307
    .line 308
    sget-object v11, Lo1/g$a;->e:Lo1/g$a$e;

    .line 309
    .line 310
    invoke-static {v3, v11, v9}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 311
    .line 312
    .line 313
    invoke-static/range {v18 .. v18}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 314
    .line 315
    .line 316
    move-result-object v3

    .line 317
    move-object/from16 v18, v12

    .line 318
    .line 319
    sget-object v12, Lo1/g$a;->g:Lo1/g$a$b;

    .line 320
    .line 321
    invoke-static {v9, v3, v12}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 322
    .line 323
    .line 324
    sget-object v3, Lo1/g$a;->h:Lo1/g$a$a;

    .line 325
    .line 326
    invoke-static {v9, v3}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 327
    .line 328
    .line 329
    move-object/from16 v23, v12

    .line 330
    .line 331
    sget-object v12, Lo1/g$a;->d:Lo1/g$a$d;

    .line 332
    .line 333
    invoke-static {v1, v12, v9}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 334
    .line 335
    .line 336
    if-eqz v10, :cond_b

    .line 337
    .line 338
    invoke-static {v10}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 339
    .line 340
    .line 341
    move-result v1

    .line 342
    if-nez v1, :cond_b

    .line 343
    .line 344
    move-object v1, v10

    .line 345
    goto :goto_6

    .line 346
    :cond_b
    move-object/from16 v1, v22

    .line 347
    .line 348
    :goto_6
    const v10, -0x25365de4

    .line 349
    .line 350
    .line 351
    invoke-interface {v9, v10}, Lz0/n;->P(I)V

    .line 352
    .line 353
    .line 354
    invoke-interface {v9, v1}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 355
    .line 356
    .line 357
    move-result v10

    .line 358
    invoke-interface {v9}, Lz0/n;->A()Ljava/lang/Object;

    .line 359
    .line 360
    .line 361
    move-result-object v6

    .line 362
    if-nez v10, :cond_c

    .line 363
    .line 364
    if-ne v6, v2, :cond_d

    .line 365
    .line 366
    :cond_c
    sget-object v6, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 367
    .line 368
    invoke-static {v6}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 369
    .line 370
    .line 371
    move-result-object v6

    .line 372
    invoke-interface {v9, v6}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 373
    .line 374
    .line 375
    :cond_d
    move-object v10, v6

    .line 376
    check-cast v10, Lz0/t0;

    .line 377
    .line 378
    invoke-interface {v9}, Lz0/n;->J()V

    .line 379
    .line 380
    .line 381
    invoke-static {v9}, LV0/N;->a(Lz0/n;)LY0/e;

    .line 382
    .line 383
    .line 384
    move-result-object v6

    .line 385
    invoke-interface {v10}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 386
    .line 387
    .line 388
    move-result-object v25

    .line 389
    check-cast v25, Ljava/lang/Boolean;

    .line 390
    .line 391
    invoke-virtual/range {v25 .. v25}, Ljava/lang/Boolean;->booleanValue()Z

    .line 392
    .line 393
    .line 394
    move-result v25

    .line 395
    move-object/from16 v26, v12

    .line 396
    .line 397
    if-eqz v25, :cond_e

    .line 398
    .line 399
    move/from16 v25, v4

    .line 400
    .line 401
    const/4 v4, 0x0

    .line 402
    goto :goto_7

    .line 403
    :cond_e
    move/from16 v25, v4

    .line 404
    .line 405
    const/high16 v4, 0x3f800000    # 1.0f

    .line 406
    .line 407
    :goto_7
    sget-object v12, LI/D;->a:LI/w;

    .line 408
    .line 409
    move-object/from16 v27, v1

    .line 410
    .line 411
    const/16 v1, 0x190

    .line 412
    .line 413
    move/from16 v28, v4

    .line 414
    .line 415
    move/from16 v24, v5

    .line 416
    .line 417
    const/4 v4, 0x2

    .line 418
    const/4 v5, 0x0

    .line 419
    invoke-static {v1, v5, v12, v4}, LI/m;->f(IILI/B;I)LI/R0;

    .line 420
    .line 421
    .line 422
    move-result-object v1

    .line 423
    move v12, v8

    .line 424
    const/16 v8, 0xc00

    .line 425
    .line 426
    move-object v4, v7

    .line 427
    move-object v7, v9

    .line 428
    const/16 v9, 0x14

    .line 429
    .line 430
    move-object v5, v6

    .line 431
    const-string v6, "ArtistHeaderPosterAlpha"

    .line 432
    .line 433
    move-object/from16 v31, v5

    .line 434
    .line 435
    move/from16 v30, v12

    .line 436
    .line 437
    move/from16 v29, v24

    .line 438
    .line 439
    move-object v5, v1

    .line 440
    move-object v12, v4

    .line 441
    move/from16 v1, v25

    .line 442
    .line 443
    move/from16 v4, v28

    .line 444
    .line 445
    invoke-static/range {v4 .. v9}, LI/g;->b(FLI/E;Ljava/lang/String;Lz0/n;II)Lz0/D1;

    .line 446
    .line 447
    .line 448
    move-result-object v4

    .line 449
    sget-object v5, Lj7/a;->SPECIFIC_RECTANGLE:Lj7/a;

    .line 450
    .line 451
    invoke-virtual {v5}, Lj7/a;->a()Ljava/lang/String;

    .line 452
    .line 453
    .line 454
    move-result-object v8

    .line 455
    move-object v9, v7

    .line 456
    const/high16 v7, 0x3f800000    # 1.0f

    .line 457
    .line 458
    move-object v5, v4

    .line 459
    iget-object v4, v12, Lla/v0;->b:Ljava/lang/String;

    .line 460
    .line 461
    move/from16 v6, p3

    .line 462
    .line 463
    move-object/from16 v24, v10

    .line 464
    .line 465
    move-object v10, v5

    .line 466
    move/from16 v5, p2

    .line 467
    .line 468
    invoke-static/range {v4 .. v9}, LSb/V2;->b(Ljava/lang/String;FFFLjava/lang/String;Lz0/n;)LSb/R2;

    .line 469
    .line 470
    .line 471
    move-result-object v4

    .line 472
    move/from16 v25, v5

    .line 473
    .line 474
    move-object v7, v9

    .line 475
    const-string v5, "ArtistHeaderStillReveal"

    .line 476
    .line 477
    invoke-static {v4, v5, v7}, LSb/V2;->c(LSb/R2;Ljava/lang/String;Lz0/n;)Lz0/D1;

    .line 478
    .line 479
    .line 480
    move-result-object v5

    .line 481
    const v8, -0x25350da8

    .line 482
    .line 483
    .line 484
    invoke-interface {v7, v8}, Lz0/n;->P(I)V

    .line 485
    .line 486
    .line 487
    invoke-interface {v7, v10}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 488
    .line 489
    .line 490
    move-result v8

    .line 491
    invoke-interface {v7, v5}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 492
    .line 493
    .line 494
    move-result v9

    .line 495
    or-int/2addr v8, v9

    .line 496
    invoke-interface {v7}, Lz0/n;->A()Ljava/lang/Object;

    .line 497
    .line 498
    .line 499
    move-result-object v9

    .line 500
    if-nez v8, :cond_f

    .line 501
    .line 502
    if-ne v9, v2, :cond_10

    .line 503
    .line 504
    :cond_f
    new-instance v9, Landroidx/work/impl/utils/b;

    .line 505
    .line 506
    const/4 v8, 0x4

    .line 507
    invoke-direct {v9, v10, v8, v5}, Landroidx/work/impl/utils/b;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 508
    .line 509
    .line 510
    invoke-interface {v7, v9}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 511
    .line 512
    .line 513
    :cond_10
    move-object/from16 v17, v9

    .line 514
    .line 515
    check-cast v17, Loi/a;

    .line 516
    .line 517
    invoke-interface {v7}, Lz0/n;->J()V

    .line 518
    .line 519
    .line 520
    sget-object v5, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->a:Lz0/T;

    .line 521
    .line 522
    invoke-interface {v7, v5}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 523
    .line 524
    .line 525
    move-result-object v5

    .line 526
    check-cast v5, Landroid/content/res/Configuration;

    .line 527
    .line 528
    iget v5, v5, Landroid/content/res/Configuration;->screenHeightDp:I

    .line 529
    .line 530
    int-to-float v5, v5

    .line 531
    xor-int/lit8 v9, p1, 0x1

    .line 532
    .line 533
    move-object v8, v12

    .line 534
    const/4 v12, 0x0

    .line 535
    move-object v10, v11

    .line 536
    move-object v11, v7

    .line 537
    move v7, v13

    .line 538
    const/4 v13, 0x4

    .line 539
    move-object/from16 v32, v4

    .line 540
    .line 541
    move v4, v5

    .line 542
    move-object/from16 v28, v10

    .line 543
    .line 544
    move v10, v6

    .line 545
    iget-wide v5, v0, Lla/p0$a;->e:J

    .line 546
    .line 547
    move-object/from16 v33, v8

    .line 548
    .line 549
    iget-boolean v8, v0, Lla/p0$a;->f:Z

    .line 550
    .line 551
    move-object/from16 v36, v18

    .line 552
    .line 553
    move-object/from16 v34, v20

    .line 554
    .line 555
    move-object/from16 v35, v21

    .line 556
    .line 557
    move-object/from16 v38, v23

    .line 558
    .line 559
    move-object/from16 v40, v24

    .line 560
    .line 561
    move-object/from16 v39, v26

    .line 562
    .line 563
    move-object/from16 v37, v28

    .line 564
    .line 565
    const/high16 v0, 0x3f800000    # 1.0f

    .line 566
    .line 567
    invoke-static/range {v4 .. v13}, Lla/p0;->j(FJFZZFLz0/n;II)Lla/D1;

    .line 568
    .line 569
    .line 570
    move-result-object v4

    .line 571
    move v5, v7

    .line 572
    move v6, v10

    .line 573
    move-object v7, v11

    .line 574
    invoke-static {v14, v0}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 575
    .line 576
    .line 577
    move-result-object v8

    .line 578
    sget-object v9, Lla/T0;->a:Lla/j2;

    .line 579
    .line 580
    const-string v9, "$this$totalHeight"

    .line 581
    .line 582
    invoke-static {v8, v9}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 583
    .line 584
    .line 585
    move/from16 v9, v30

    .line 586
    .line 587
    invoke-static {v8, v9}, LS/f1;->f(LO0/i;F)LO0/i;

    .line 588
    .line 589
    .line 590
    move-result-object v8

    .line 591
    const v10, -0x25345238

    .line 592
    .line 593
    .line 594
    invoke-interface {v7, v10}, Lz0/n;->P(I)V

    .line 595
    .line 596
    .line 597
    invoke-interface {v7, v4}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 598
    .line 599
    .line 600
    move-result v10

    .line 601
    invoke-interface {v7}, Lz0/n;->A()Ljava/lang/Object;

    .line 602
    .line 603
    .line 604
    move-result-object v11

    .line 605
    if-nez v10, :cond_11

    .line 606
    .line 607
    if-ne v11, v2, :cond_12

    .line 608
    .line 609
    :cond_11
    new-instance v11, LK/b0;

    .line 610
    .line 611
    const/16 v10, 0x9

    .line 612
    .line 613
    invoke-direct {v11, v4, v10}, LK/b0;-><init>(Ljava/lang/Object;I)V

    .line 614
    .line 615
    .line 616
    invoke-interface {v7, v11}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 617
    .line 618
    .line 619
    :cond_12
    check-cast v11, Loi/l;

    .line 620
    .line 621
    invoke-interface {v7}, Lz0/n;->J()V

    .line 622
    .line 623
    .line 624
    invoke-static {v8, v11}, LS0/l;->c(LO0/i;Loi/l;)LO0/i;

    .line 625
    .line 626
    .line 627
    move-result-object v8

    .line 628
    move-object/from16 v11, v34

    .line 629
    .line 630
    const/4 v10, 0x0

    .line 631
    invoke-static {v11, v10}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 632
    .line 633
    .line 634
    move-result-object v11

    .line 635
    invoke-interface {v7}, Lz0/n;->m()J

    .line 636
    .line 637
    .line 638
    move-result-wide v12

    .line 639
    invoke-static {v12, v13}, Ljava/lang/Long;->hashCode(J)I

    .line 640
    .line 641
    .line 642
    move-result v10

    .line 643
    invoke-interface {v7}, Lz0/n;->q()Lz0/J0;

    .line 644
    .line 645
    .line 646
    move-result-object v12

    .line 647
    invoke-static {v8, v7}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 648
    .line 649
    .line 650
    move-result-object v8

    .line 651
    invoke-interface {v7}, Lz0/n;->k()Lz0/c;

    .line 652
    .line 653
    .line 654
    move-result-object v13

    .line 655
    if-eqz v13, :cond_1e

    .line 656
    .line 657
    invoke-interface {v7}, Lz0/n;->G()V

    .line 658
    .line 659
    .line 660
    invoke-interface {v7}, Lz0/n;->g()Z

    .line 661
    .line 662
    .line 663
    move-result v13

    .line 664
    if-eqz v13, :cond_13

    .line 665
    .line 666
    move-object/from16 v13, v35

    .line 667
    .line 668
    invoke-interface {v7, v13}, Lz0/n;->H(Loi/a;)V

    .line 669
    .line 670
    .line 671
    :goto_8
    move-object/from16 v0, v36

    .line 672
    .line 673
    goto :goto_9

    .line 674
    :cond_13
    move-object/from16 v13, v35

    .line 675
    .line 676
    invoke-interface {v7}, Lz0/n;->r()V

    .line 677
    .line 678
    .line 679
    goto :goto_8

    .line 680
    :goto_9
    invoke-static {v11, v0, v7}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 681
    .line 682
    .line 683
    move-object/from16 v11, v37

    .line 684
    .line 685
    invoke-static {v12, v11, v7}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 686
    .line 687
    .line 688
    move-object/from16 v12, v38

    .line 689
    .line 690
    invoke-static {v10, v7, v12, v7, v3}, LF9/k;->e(ILz0/n;Lo1/g$a$b;Lz0/n;Lo1/g$a$a;)V

    .line 691
    .line 692
    .line 693
    move-object/from16 v10, v39

    .line 694
    .line 695
    invoke-static {v8, v10, v7}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 696
    .line 697
    .line 698
    move-object/from16 p2, v4

    .line 699
    .line 700
    const/high16 v8, 0x3f800000    # 1.0f

    .line 701
    .line 702
    invoke-static {v14, v8}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 703
    .line 704
    .line 705
    move-result-object v4

    .line 706
    sget-object v8, LS/e;->c:LS/e$l;

    .line 707
    .line 708
    move/from16 p3, v6

    .line 709
    .line 710
    sget-object v6, LO0/c$a;->m:LO0/e$a;

    .line 711
    .line 712
    move/from16 v30, v9

    .line 713
    .line 714
    const/4 v9, 0x0

    .line 715
    invoke-static {v8, v6, v7, v9}, LS/x;->a(LS/e$m;LO0/e$a;Lz0/n;I)LS/z;

    .line 716
    .line 717
    .line 718
    move-result-object v6

    .line 719
    invoke-interface {v7}, Lz0/n;->m()J

    .line 720
    .line 721
    .line 722
    move-result-wide v8

    .line 723
    invoke-static {v8, v9}, Ljava/lang/Long;->hashCode(J)I

    .line 724
    .line 725
    .line 726
    move-result v8

    .line 727
    invoke-interface {v7}, Lz0/n;->q()Lz0/J0;

    .line 728
    .line 729
    .line 730
    move-result-object v9

    .line 731
    invoke-static {v4, v7}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 732
    .line 733
    .line 734
    move-result-object v4

    .line 735
    invoke-interface {v7}, Lz0/n;->k()Lz0/c;

    .line 736
    .line 737
    .line 738
    move-result-object v18

    .line 739
    if-eqz v18, :cond_1d

    .line 740
    .line 741
    invoke-interface {v7}, Lz0/n;->G()V

    .line 742
    .line 743
    .line 744
    invoke-interface {v7}, Lz0/n;->g()Z

    .line 745
    .line 746
    .line 747
    move-result v18

    .line 748
    if-eqz v18, :cond_14

    .line 749
    .line 750
    invoke-interface {v7, v13}, Lz0/n;->H(Loi/a;)V

    .line 751
    .line 752
    .line 753
    goto :goto_a

    .line 754
    :cond_14
    invoke-interface {v7}, Lz0/n;->r()V

    .line 755
    .line 756
    .line 757
    :goto_a
    invoke-static {v6, v0, v7}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 758
    .line 759
    .line 760
    invoke-static {v9, v11, v7}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 761
    .line 762
    .line 763
    invoke-static {v8, v7, v12, v7, v3}, LF9/k;->e(ILz0/n;Lo1/g$a$b;Lz0/n;Lo1/g$a$a;)V

    .line 764
    .line 765
    .line 766
    invoke-static {v4, v10, v7}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 767
    .line 768
    .line 769
    const v0, 0x630a9646

    .line 770
    .line 771
    .line 772
    invoke-interface {v7, v0}, Lz0/n;->P(I)V

    .line 773
    .line 774
    .line 775
    move-object/from16 v6, v40

    .line 776
    .line 777
    invoke-interface {v7, v6}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 778
    .line 779
    .line 780
    move-result v0

    .line 781
    invoke-interface {v7}, Lz0/n;->A()Ljava/lang/Object;

    .line 782
    .line 783
    .line 784
    move-result-object v3

    .line 785
    if-nez v0, :cond_15

    .line 786
    .line 787
    if-ne v3, v2, :cond_16

    .line 788
    .line 789
    :cond_15
    new-instance v3, Lcom/apple/android/music/collection/mediaapi/fragment/g;

    .line 790
    .line 791
    const/4 v0, 0x6

    .line 792
    invoke-direct {v3, v6, v0}, Lcom/apple/android/music/collection/mediaapi/fragment/g;-><init>(Ljava/lang/Object;I)V

    .line 793
    .line 794
    .line 795
    invoke-interface {v7, v3}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 796
    .line 797
    .line 798
    :cond_16
    move-object v8, v3

    .line 799
    check-cast v8, Loi/l;

    .line 800
    .line 801
    invoke-interface {v7}, Lz0/n;->J()V

    .line 802
    .line 803
    .line 804
    const/high16 v0, 0x3f800000    # 1.0f

    .line 805
    .line 806
    cmpl-float v3, v16, v0

    .line 807
    .line 808
    if-lez v3, :cond_17

    .line 809
    .line 810
    sget-object v3, Lm1/k$a;->a:Lm1/k$a$a;

    .line 811
    .line 812
    :goto_b
    move-object v11, v3

    .line 813
    goto :goto_c

    .line 814
    :cond_17
    sget-object v3, Lm1/k$a;->d:Lm1/k$a$d;

    .line 815
    .line 816
    goto :goto_b

    .line 817
    :goto_c
    invoke-static {v14, v0}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 818
    .line 819
    .line 820
    move-result-object v3

    .line 821
    invoke-static {v3, v5}, LS/f1;->f(LO0/i;F)LO0/i;

    .line 822
    .line 823
    .line 824
    move-result-object v0

    .line 825
    const v3, 0x630b8a41

    .line 826
    .line 827
    .line 828
    invoke-interface {v7, v3}, Lz0/n;->P(I)V

    .line 829
    .line 830
    .line 831
    if-eqz p1, :cond_1a

    .line 832
    .line 833
    const v3, 0x630b9831

    .line 834
    .line 835
    .line 836
    invoke-interface {v7, v3}, Lz0/n;->P(I)V

    .line 837
    .line 838
    .line 839
    move-object/from16 v3, v31

    .line 840
    .line 841
    invoke-interface {v7, v3}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 842
    .line 843
    .line 844
    move-result v4

    .line 845
    invoke-interface {v7}, Lz0/n;->A()Ljava/lang/Object;

    .line 846
    .line 847
    .line 848
    move-result-object v6

    .line 849
    if-nez v4, :cond_18

    .line 850
    .line 851
    if-ne v6, v2, :cond_19

    .line 852
    .line 853
    :cond_18
    new-instance v6, LI/t0;

    .line 854
    .line 855
    const/16 v2, 0x8

    .line 856
    .line 857
    invoke-direct {v6, v3, v2}, LI/t0;-><init>(Ljava/lang/Object;I)V

    .line 858
    .line 859
    .line 860
    invoke-interface {v7, v6}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 861
    .line 862
    .line 863
    :cond_19
    check-cast v6, Loi/l;

    .line 864
    .line 865
    invoke-interface {v7}, Lz0/n;->J()V

    .line 866
    .line 867
    .line 868
    invoke-static {v14, v6}, LS0/l;->b(LO0/i;Loi/l;)LO0/i;

    .line 869
    .line 870
    .line 871
    move-result-object v2

    .line 872
    const/4 v4, 0x0

    .line 873
    const/4 v6, 0x6

    .line 874
    invoke-static {v2, v15, v4, v6}, LGj/f;->k(LO0/i;Lmh/w;FI)LO0/i;

    .line 875
    .line 876
    .line 877
    move-result-object v2

    .line 878
    goto :goto_d

    .line 879
    :cond_1a
    move-object/from16 v3, v31

    .line 880
    .line 881
    const/4 v4, 0x0

    .line 882
    move-object v2, v14

    .line 883
    :goto_d
    invoke-interface {v7}, Lz0/n;->J()V

    .line 884
    .line 885
    .line 886
    invoke-interface {v0, v2}, LO0/i;->d1(LO0/i;)LO0/i;

    .line 887
    .line 888
    .line 889
    move-result-object v12

    .line 890
    move-object v0, v14

    .line 891
    const/4 v14, 0x0

    .line 892
    move/from16 v9, p3

    .line 893
    .line 894
    move-object v2, v0

    .line 895
    move-object v13, v7

    .line 896
    move/from16 v10, v16

    .line 897
    .line 898
    move-object/from16 v7, v17

    .line 899
    .line 900
    move-object/from16 v6, v32

    .line 901
    .line 902
    move-object/from16 v4, v33

    .line 903
    .line 904
    move-object/from16 v0, p2

    .line 905
    .line 906
    move/from16 p2, v5

    .line 907
    .line 908
    move-object/from16 v5, v27

    .line 909
    .line 910
    invoke-static/range {v4 .. v14}, Lla/p0;->c(Lla/v0;Ljava/lang/String;LSb/R2;Loi/a;Loi/l;FFLm1/k;LO0/i;Lz0/n;I)V

    .line 911
    .line 912
    .line 913
    move v11, v9

    .line 914
    move-object v7, v13

    .line 915
    const v4, 0x630c3673

    .line 916
    .line 917
    .line 918
    invoke-interface {v7, v4}, Lz0/n;->P(I)V

    .line 919
    .line 920
    .line 921
    if-eqz p1, :cond_1c

    .line 922
    .line 923
    new-instance v4, LO1/f;

    .line 924
    .line 925
    move/from16 v6, v29

    .line 926
    .line 927
    invoke-direct {v4, v6}, LO1/f;-><init>(F)V

    .line 928
    .line 929
    .line 930
    iget v5, v0, Lla/D1;->b:F

    .line 931
    .line 932
    sget v8, Lla/b;->b:F

    .line 933
    .line 934
    add-float/2addr v5, v8

    .line 935
    sub-float v5, v5, p2

    .line 936
    .line 937
    new-instance v8, LO1/f;

    .line 938
    .line 939
    invoke-direct {v8, v5}, LO1/f;-><init>(F)V

    .line 940
    .line 941
    .line 942
    invoke-static {v4, v8}, Lcom/apple/android/music/library3/librarypin/o;->k(LO1/f;Ljava/lang/Comparable;)Ljava/lang/Comparable;

    .line 943
    .line 944
    .line 945
    move-result-object v4

    .line 946
    new-instance v5, LO1/f;

    .line 947
    .line 948
    invoke-direct {v5, v1}, LO1/f;-><init>(F)V

    .line 949
    .line 950
    .line 951
    invoke-interface {v4, v5}, Ljava/lang/Comparable;->compareTo(Ljava/lang/Object;)I

    .line 952
    .line 953
    .line 954
    move-result v1

    .line 955
    if-gez v1, :cond_1b

    .line 956
    .line 957
    move-object v4, v5

    .line 958
    :cond_1b
    check-cast v4, LO1/f;

    .line 959
    .line 960
    const/high16 v8, 0x3f800000    # 1.0f

    .line 961
    .line 962
    invoke-static {v2, v8}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 963
    .line 964
    .line 965
    move-result-object v1

    .line 966
    const/4 v2, 0x0

    .line 967
    const/4 v5, 0x6

    .line 968
    invoke-static {v1, v15, v2, v5}, LGj/f;->k(LO0/i;Lmh/w;FI)LO0/i;

    .line 969
    .line 970
    .line 971
    move-result-object v8

    .line 972
    sget-object v1, LY0/e;->y:LY0/i;

    .line 973
    .line 974
    iget v1, v4, LO1/f;->a:F

    .line 975
    .line 976
    const/16 v10, 0x8

    .line 977
    .line 978
    move/from16 v5, p2

    .line 979
    .line 980
    move-object v4, v3

    .line 981
    move-object v9, v7

    .line 982
    move v7, v1

    .line 983
    invoke-static/range {v4 .. v10}, Lla/p0;->d(LY0/e;FFFLO0/i;Lz0/n;I)V

    .line 984
    .line 985
    .line 986
    move-object v7, v9

    .line 987
    goto :goto_e

    .line 988
    :cond_1c
    move/from16 v5, p2

    .line 989
    .line 990
    :goto_e
    invoke-interface {v7}, Lz0/n;->J()V

    .line 991
    .line 992
    .line 993
    invoke-interface {v7}, Lz0/n;->u()V

    .line 994
    .line 995
    .line 996
    new-instance v10, Lla/c;

    .line 997
    .line 998
    invoke-static {v11, v5}, Lla/p0;->i(FF)F

    .line 999
    .line 1000
    .line 1001
    move-result v11

    .line 1002
    iget v14, v0, Lla/D1;->b:F

    .line 1003
    .line 1004
    move-object v0, v15

    .line 1005
    const/high16 v15, 0x7f800000    # Float.POSITIVE_INFINITY

    .line 1006
    .line 1007
    move/from16 v13, v25

    .line 1008
    .line 1009
    move/from16 v12, v30

    .line 1010
    .line 1011
    invoke-direct/range {v10 .. v15}, Lla/c;-><init>(FFFFF)V

    .line 1012
    .line 1013
    .line 1014
    const/16 v19, 0x0

    .line 1015
    .line 1016
    invoke-static/range {v19 .. v19}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1017
    .line 1018
    .line 1019
    move-result-object v1

    .line 1020
    move-object/from16 v2, p0

    .line 1021
    .line 1022
    iget-object v2, v2, Lla/p0$a;->g:Loi/r;

    .line 1023
    .line 1024
    invoke-interface {v2, v0, v10, v7, v1}, Loi/r;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1025
    .line 1026
    .line 1027
    invoke-interface {v7}, Lz0/n;->u()V

    .line 1028
    .line 1029
    .line 1030
    invoke-interface {v7}, Lz0/n;->u()V

    .line 1031
    .line 1032
    .line 1033
    :goto_f
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 1034
    .line 1035
    return-object v0

    .line 1036
    :cond_1d
    invoke-static {}, LNj/K;->g()V

    .line 1037
    .line 1038
    .line 1039
    throw v22

    .line 1040
    :cond_1e
    invoke-static {}, LNj/K;->g()V

    .line 1041
    .line 1042
    .line 1043
    throw v22

    .line 1044
    :cond_1f
    invoke-static {}, LNj/K;->g()V

    .line 1045
    .line 1046
    .line 1047
    throw v22
.end method
