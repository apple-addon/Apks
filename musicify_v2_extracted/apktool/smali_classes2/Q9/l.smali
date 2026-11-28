.class public final LQ9/l;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/q;


# annotations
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
.field public final synthetic a:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "LQ9/n;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic b:Ljava/lang/Integer;


# direct methods
.method public constructor <init>(Ljava/util/List;Ljava/lang/Integer;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "LQ9/n;",
            ">;",
            "Ljava/lang/Integer;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LQ9/l;->a:Ljava/util/List;

    .line 5
    .line 6
    iput-object p2, p0, LQ9/l;->b:Ljava/lang/Integer;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 30

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x1

    .line 5
    const/4 v3, 0x6

    .line 6
    move-object/from16 v4, p1

    .line 7
    .line 8
    check-cast v4, LS/v;

    .line 9
    .line 10
    move-object/from16 v5, p2

    .line 11
    .line 12
    check-cast v5, Lz0/n;

    .line 13
    .line 14
    move-object/from16 v6, p3

    .line 15
    .line 16
    check-cast v6, Ljava/lang/Number;

    .line 17
    .line 18
    invoke-virtual {v6}, Ljava/lang/Number;->intValue()I

    .line 19
    .line 20
    .line 21
    move-result v6

    .line 22
    const-string v7, "$this$BoxWithConstraints"

    .line 23
    .line 24
    invoke-static {v4, v7}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    and-int/lit8 v7, v6, 0x6

    .line 28
    .line 29
    const/4 v8, 0x2

    .line 30
    if-nez v7, :cond_1

    .line 31
    .line 32
    invoke-interface {v5, v4}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 33
    .line 34
    .line 35
    move-result v7

    .line 36
    if-eqz v7, :cond_0

    .line 37
    .line 38
    const/4 v7, 0x4

    .line 39
    goto :goto_0

    .line 40
    :cond_0
    move v7, v8

    .line 41
    :goto_0
    or-int/2addr v6, v7

    .line 42
    :cond_1
    and-int/lit8 v6, v6, 0x13

    .line 43
    .line 44
    const/16 v7, 0x12

    .line 45
    .line 46
    if-ne v6, v7, :cond_3

    .line 47
    .line 48
    invoke-interface {v5}, Lz0/n;->j()Z

    .line 49
    .line 50
    .line 51
    move-result v6

    .line 52
    if-nez v6, :cond_2

    .line 53
    .line 54
    goto :goto_1

    .line 55
    :cond_2
    invoke-interface {v5}, Lz0/n;->I()V

    .line 56
    .line 57
    .line 58
    goto/16 :goto_7

    .line 59
    .line 60
    :cond_3
    :goto_1
    invoke-interface {v4}, LS/v;->e()F

    .line 61
    .line 62
    .line 63
    move-result v4

    .line 64
    invoke-static {v5}, LK/i1;->b(Lz0/n;)LK/p1;

    .line 65
    .line 66
    .line 67
    move-result-object v6

    .line 68
    const v7, -0x54faaca3

    .line 69
    .line 70
    .line 71
    invoke-interface {v5, v7}, Lz0/n;->P(I)V

    .line 72
    .line 73
    .line 74
    invoke-interface {v5}, Lz0/n;->A()Ljava/lang/Object;

    .line 75
    .line 76
    .line 77
    move-result-object v7

    .line 78
    sget-object v9, Lz0/n$a;->a:Lz0/n$a$a;

    .line 79
    .line 80
    if-ne v7, v9, :cond_4

    .line 81
    .line 82
    new-instance v7, LN5/Q;

    .line 83
    .line 84
    invoke-direct {v7, v6, v2}, LN5/Q;-><init>(Ljava/lang/Object;I)V

    .line 85
    .line 86
    .line 87
    invoke-static {v7}, LC4/f;->f(Loi/a;)Lz0/M;

    .line 88
    .line 89
    .line 90
    move-result-object v7

    .line 91
    invoke-interface {v5, v7}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 92
    .line 93
    .line 94
    :cond_4
    check-cast v7, Lz0/D1;

    .line 95
    .line 96
    invoke-interface {v5}, Lz0/n;->J()V

    .line 97
    .line 98
    .line 99
    const v10, -0x54fa508c

    .line 100
    .line 101
    .line 102
    invoke-interface {v5, v10}, Lz0/n;->P(I)V

    .line 103
    .line 104
    .line 105
    invoke-interface {v7}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 106
    .line 107
    .line 108
    move-result-object v10

    .line 109
    check-cast v10, Ljava/lang/Boolean;

    .line 110
    .line 111
    invoke-virtual {v10}, Ljava/lang/Boolean;->booleanValue()Z

    .line 112
    .line 113
    .line 114
    move-result v10

    .line 115
    sget-object v11, LO0/i$a;->a:LO0/i$a;

    .line 116
    .line 117
    if-eqz v10, :cond_6

    .line 118
    .line 119
    const/16 v17, 0x0

    .line 120
    .line 121
    const v18, 0x6ffff

    .line 122
    .line 123
    .line 124
    const/4 v12, 0x0

    .line 125
    const/4 v13, 0x0

    .line 126
    const/4 v14, 0x0

    .line 127
    const/4 v15, 0x0

    .line 128
    const/16 v16, 0x0

    .line 129
    .line 130
    invoke-static/range {v11 .. v18}, LV0/L;->c(LO0/i;FFFFLV0/f0;ZI)LO0/i;

    .line 131
    .line 132
    .line 133
    move-result-object v10

    .line 134
    const v12, -0x54fa28f1

    .line 135
    .line 136
    .line 137
    invoke-interface {v5, v12}, Lz0/n;->P(I)V

    .line 138
    .line 139
    .line 140
    invoke-interface {v5}, Lz0/n;->A()Ljava/lang/Object;

    .line 141
    .line 142
    .line 143
    move-result-object v12

    .line 144
    if-ne v12, v9, :cond_5

    .line 145
    .line 146
    new-instance v12, LQ9/k;

    .line 147
    .line 148
    invoke-direct {v12, v1}, LQ9/k;-><init>(I)V

    .line 149
    .line 150
    .line 151
    invoke-interface {v5, v12}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 152
    .line 153
    .line 154
    :cond_5
    check-cast v12, Loi/l;

    .line 155
    .line 156
    invoke-interface {v5}, Lz0/n;->J()V

    .line 157
    .line 158
    .line 159
    invoke-static {v10, v12}, LS0/l;->c(LO0/i;Loi/l;)LO0/i;

    .line 160
    .line 161
    .line 162
    move-result-object v9

    .line 163
    goto :goto_2

    .line 164
    :cond_6
    move-object v9, v11

    .line 165
    :goto_2
    invoke-interface {v5}, Lz0/n;->J()V

    .line 166
    .line 167
    .line 168
    invoke-interface {v7}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 169
    .line 170
    .line 171
    move-result-object v7

    .line 172
    check-cast v7, Ljava/lang/Boolean;

    .line 173
    .line 174
    invoke-virtual {v7}, Ljava/lang/Boolean;->booleanValue()Z

    .line 175
    .line 176
    .line 177
    move-result v7

    .line 178
    if-eqz v7, :cond_7

    .line 179
    .line 180
    sget v15, LQ9/c;->h:F

    .line 181
    .line 182
    const/4 v12, 0x0

    .line 183
    const/16 v16, 0x7

    .line 184
    .line 185
    const/4 v13, 0x0

    .line 186
    const/4 v14, 0x0

    .line 187
    invoke-static/range {v11 .. v16}, LS/O0;->j(LO0/i;FFFFI)LO0/i;

    .line 188
    .line 189
    .line 190
    move-result-object v7

    .line 191
    goto :goto_3

    .line 192
    :cond_7
    move-object v7, v11

    .line 193
    :goto_3
    invoke-static {v9, v6, v2, v2}, LK/i1;->c(LO0/i;LK/p1;ZZ)LO0/i;

    .line 194
    .line 195
    .line 196
    move-result-object v2

    .line 197
    const/4 v6, 0x0

    .line 198
    invoke-static {v2, v4, v6, v8}, LS/f1;->h(LO0/i;FFI)LO0/i;

    .line 199
    .line 200
    .line 201
    move-result-object v2

    .line 202
    invoke-interface {v2, v7}, LO0/i;->d1(LO0/i;)LO0/i;

    .line 203
    .line 204
    .line 205
    move-result-object v2

    .line 206
    iget-object v4, v0, LQ9/l;->a:Ljava/util/List;

    .line 207
    .line 208
    invoke-interface {v4}, Ljava/util/List;->isEmpty()Z

    .line 209
    .line 210
    .line 211
    move-result v6

    .line 212
    if-eqz v6, :cond_8

    .line 213
    .line 214
    sget-object v6, LS/e;->e:LS/e$c;

    .line 215
    .line 216
    goto :goto_4

    .line 217
    :cond_8
    sget-object v6, LS/e;->c:LS/e$l;

    .line 218
    .line 219
    :goto_4
    sget-object v7, LO0/c$a;->n:LO0/e$a;

    .line 220
    .line 221
    const/16 v8, 0x30

    .line 222
    .line 223
    invoke-static {v6, v7, v5, v8}, LS/x;->a(LS/e$m;LO0/e$a;Lz0/n;I)LS/z;

    .line 224
    .line 225
    .line 226
    move-result-object v6

    .line 227
    invoke-interface {v5}, Lz0/n;->m()J

    .line 228
    .line 229
    .line 230
    move-result-wide v7

    .line 231
    invoke-static {v7, v8}, Ljava/lang/Long;->hashCode(J)I

    .line 232
    .line 233
    .line 234
    move-result v7

    .line 235
    invoke-interface {v5}, Lz0/n;->q()Lz0/J0;

    .line 236
    .line 237
    .line 238
    move-result-object v8

    .line 239
    invoke-static {v2, v5}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 240
    .line 241
    .line 242
    move-result-object v2

    .line 243
    sget-object v9, Lo1/g;->I:Lo1/g$a;

    .line 244
    .line 245
    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 246
    .line 247
    .line 248
    sget-object v9, Lo1/g$a;->b:Lo1/E$a;

    .line 249
    .line 250
    invoke-interface {v5}, Lz0/n;->k()Lz0/c;

    .line 251
    .line 252
    .line 253
    move-result-object v10

    .line 254
    if-eqz v10, :cond_b

    .line 255
    .line 256
    invoke-interface {v5}, Lz0/n;->G()V

    .line 257
    .line 258
    .line 259
    invoke-interface {v5}, Lz0/n;->g()Z

    .line 260
    .line 261
    .line 262
    move-result v10

    .line 263
    if-eqz v10, :cond_9

    .line 264
    .line 265
    invoke-interface {v5, v9}, Lz0/n;->H(Loi/a;)V

    .line 266
    .line 267
    .line 268
    goto :goto_5

    .line 269
    :cond_9
    invoke-interface {v5}, Lz0/n;->r()V

    .line 270
    .line 271
    .line 272
    :goto_5
    sget-object v9, Lo1/g$a;->f:Lo1/g$a$c;

    .line 273
    .line 274
    invoke-static {v6, v9, v5}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 275
    .line 276
    .line 277
    sget-object v6, Lo1/g$a;->e:Lo1/g$a$e;

    .line 278
    .line 279
    invoke-static {v8, v6, v5}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 280
    .line 281
    .line 282
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 283
    .line 284
    .line 285
    move-result-object v6

    .line 286
    sget-object v7, Lo1/g$a;->g:Lo1/g$a$b;

    .line 287
    .line 288
    invoke-static {v5, v6, v7}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 289
    .line 290
    .line 291
    sget-object v6, Lo1/g$a;->h:Lo1/g$a$a;

    .line 292
    .line 293
    invoke-static {v5, v6}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 294
    .line 295
    .line 296
    sget-object v6, Lo1/g$a;->d:Lo1/g$a$d;

    .line 297
    .line 298
    invoke-static {v2, v6, v5}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 299
    .line 300
    .line 301
    move-object v2, v4

    .line 302
    check-cast v2, Ljava/util/Collection;

    .line 303
    .line 304
    invoke-interface {v2}, Ljava/util/Collection;->isEmpty()Z

    .line 305
    .line 306
    .line 307
    move-result v2

    .line 308
    if-nez v2, :cond_a

    .line 309
    .line 310
    const v0, -0x4e49a0ee

    .line 311
    .line 312
    .line 313
    invoke-interface {v5, v0}, Lz0/n;->P(I)V

    .line 314
    .line 315
    .line 316
    sget v13, LQ9/c;->d:F

    .line 317
    .line 318
    sget-object v0, LRb/n;->c:Lz0/E1;

    .line 319
    .line 320
    invoke-interface {v5, v0}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 321
    .line 322
    .line 323
    move-result-object v2

    .line 324
    check-cast v2, Lbc/l;

    .line 325
    .line 326
    iget v12, v2, Lbc/l;->b:F

    .line 327
    .line 328
    invoke-interface {v5, v0}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 329
    .line 330
    .line 331
    move-result-object v0

    .line 332
    check-cast v0, Lbc/l;

    .line 333
    .line 334
    iget v14, v0, Lbc/l;->b:F

    .line 335
    .line 336
    const/4 v15, 0x0

    .line 337
    const/16 v16, 0x8

    .line 338
    .line 339
    invoke-static/range {v11 .. v16}, LS/O0;->j(LO0/i;FFFFI)LO0/i;

    .line 340
    .line 341
    .line 342
    move-result-object v0

    .line 343
    invoke-static {v1, v0, v4, v5}, LQ9/q;->b(ILO0/i;Ljava/util/List;Lz0/n;)V

    .line 344
    .line 345
    .line 346
    invoke-interface {v5}, Lz0/n;->J()V

    .line 347
    .line 348
    .line 349
    move-object/from16 v26, v5

    .line 350
    .line 351
    goto/16 :goto_6

    .line 352
    .line 353
    :cond_a
    const v1, -0x4e428370

    .line 354
    .line 355
    .line 356
    invoke-interface {v5, v1}, Lz0/n;->P(I)V

    .line 357
    .line 358
    .line 359
    sget v1, LQ9/c;->a:F

    .line 360
    .line 361
    invoke-static {v11, v1}, LS/f1;->n(LO0/i;F)LO0/i;

    .line 362
    .line 363
    .line 364
    move-result-object v1

    .line 365
    invoke-static {v1, v5, v3}, LQ9/a;->a(LO0/i;Lz0/n;I)V

    .line 366
    .line 367
    .line 368
    const v1, 0x7f140bf0

    .line 369
    .line 370
    .line 371
    const/4 v2, 0x3

    .line 372
    invoke-static {v1, v2, v5, v3}, LQ9/m;->a(IILz0/n;I)V

    .line 373
    .line 374
    .line 375
    iget-object v0, v0, LQ9/l;->b:Ljava/lang/Integer;

    .line 376
    .line 377
    invoke-virtual {v0}, Ljava/lang/Number;->intValue()I

    .line 378
    .line 379
    .line 380
    move-result v0

    .line 381
    const/high16 v1, 0x3f800000    # 1.0f

    .line 382
    .line 383
    invoke-static {v11, v1}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 384
    .line 385
    .line 386
    move-result-object v12

    .line 387
    sget v14, LQ9/c;->c:F

    .line 388
    .line 389
    sget-object v1, LRb/n;->c:Lz0/E1;

    .line 390
    .line 391
    invoke-interface {v5, v1}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 392
    .line 393
    .line 394
    move-result-object v3

    .line 395
    check-cast v3, Lbc/l;

    .line 396
    .line 397
    iget v13, v3, Lbc/l;->b:F

    .line 398
    .line 399
    invoke-interface {v5, v1}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 400
    .line 401
    .line 402
    move-result-object v1

    .line 403
    check-cast v1, Lbc/l;

    .line 404
    .line 405
    iget v15, v1, Lbc/l;->b:F

    .line 406
    .line 407
    const/16 v16, 0x0

    .line 408
    .line 409
    const/16 v17, 0x8

    .line 410
    .line 411
    invoke-static/range {v12 .. v17}, LS/O0;->j(LO0/i;FFFFI)LO0/i;

    .line 412
    .line 413
    .line 414
    move-result-object v6

    .line 415
    invoke-static {v5, v0}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 416
    .line 417
    .line 418
    move-result-object v0

    .line 419
    sget-object v1, LRb/n;->e:Lz0/E1;

    .line 420
    .line 421
    invoke-interface {v5, v1}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 422
    .line 423
    .line 424
    move-result-object v1

    .line 425
    check-cast v1, Lbc/g;

    .line 426
    .line 427
    iget-object v1, v1, Lbc/g;->e:Lg8/a;

    .line 428
    .line 429
    invoke-virtual {v1, v5}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 430
    .line 431
    .line 432
    move-result-object v25

    .line 433
    sget-object v1, LRb/n;->d:Lz0/E1;

    .line 434
    .line 435
    invoke-interface {v5, v1}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 436
    .line 437
    .line 438
    move-result-object v1

    .line 439
    check-cast v1, Lbc/a;

    .line 440
    .line 441
    iget-wide v7, v1, Lbc/a;->A:J

    .line 442
    .line 443
    new-instance v1, LK1/h;

    .line 444
    .line 445
    invoke-direct {v1, v2}, LK1/h;-><init>(I)V

    .line 446
    .line 447
    .line 448
    const/16 v28, 0x0

    .line 449
    .line 450
    const v29, 0x1fbf8

    .line 451
    .line 452
    .line 453
    const-wide/16 v9, 0x0

    .line 454
    .line 455
    const/4 v11, 0x0

    .line 456
    const/4 v12, 0x0

    .line 457
    const/4 v13, 0x0

    .line 458
    const-wide/16 v14, 0x0

    .line 459
    .line 460
    const/16 v16, 0x0

    .line 461
    .line 462
    const-wide/16 v18, 0x0

    .line 463
    .line 464
    const/16 v20, 0x0

    .line 465
    .line 466
    const/16 v21, 0x0

    .line 467
    .line 468
    const/16 v22, 0x0

    .line 469
    .line 470
    const/16 v23, 0x0

    .line 471
    .line 472
    const/16 v24, 0x0

    .line 473
    .line 474
    const/16 v27, 0x0

    .line 475
    .line 476
    move-object/from16 v17, v1

    .line 477
    .line 478
    move-object/from16 v26, v5

    .line 479
    .line 480
    move-object v5, v0

    .line 481
    invoke-static/range {v5 .. v29}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 482
    .line 483
    .line 484
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 485
    .line 486
    invoke-interface/range {v26 .. v26}, Lz0/n;->J()V

    .line 487
    .line 488
    .line 489
    :goto_6
    invoke-interface/range {v26 .. v26}, Lz0/n;->u()V

    .line 490
    .line 491
    .line 492
    :goto_7
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 493
    .line 494
    return-object v0

    .line 495
    :cond_b
    invoke-static {}, LNj/K;->g()V

    .line 496
    .line 497
    .line 498
    const/4 v0, 0x0

    .line 499
    throw v0
.end method
