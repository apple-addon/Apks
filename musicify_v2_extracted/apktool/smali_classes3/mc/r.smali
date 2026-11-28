.class public final Lmc/r;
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
.field public final synthetic a:F

.field public final synthetic b:LK/p1;

.field public final synthetic c:Lz0/r0;

.field public final synthetic d:Lz0/r0;

.field public final synthetic e:Lz0/r0;

.field public final synthetic f:Lmc/s;

.field public final synthetic g:F


# direct methods
.method public constructor <init>(FLK/p1;Lz0/r0;Lz0/r0;Lz0/r0;Lmc/s;F)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, Lmc/r;->a:F

    .line 5
    .line 6
    iput-object p2, p0, Lmc/r;->b:LK/p1;

    .line 7
    .line 8
    iput-object p3, p0, Lmc/r;->c:Lz0/r0;

    .line 9
    .line 10
    iput-object p4, p0, Lmc/r;->d:Lz0/r0;

    .line 11
    .line 12
    iput-object p5, p0, Lmc/r;->e:Lz0/r0;

    .line 13
    .line 14
    iput-object p6, p0, Lmc/r;->f:Lmc/s;

    .line 15
    .line 16
    iput p7, p0, Lmc/r;->g:F

    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 22

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    move-object/from16 v2, p1

    .line 5
    .line 6
    check-cast v2, LS/v;

    .line 7
    .line 8
    move-object/from16 v6, p2

    .line 9
    .line 10
    check-cast v6, Lz0/n;

    .line 11
    .line 12
    move-object/from16 v3, p3

    .line 13
    .line 14
    check-cast v3, Ljava/lang/Number;

    .line 15
    .line 16
    invoke-virtual {v3}, Ljava/lang/Number;->intValue()I

    .line 17
    .line 18
    .line 19
    move-result v3

    .line 20
    const-string v4, "$this$BoxWithConstraints"

    .line 21
    .line 22
    invoke-static {v2, v4}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    and-int/lit8 v4, v3, 0x6

    .line 26
    .line 27
    if-nez v4, :cond_1

    .line 28
    .line 29
    invoke-interface {v6, v2}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 30
    .line 31
    .line 32
    move-result v4

    .line 33
    if-eqz v4, :cond_0

    .line 34
    .line 35
    const/4 v4, 0x4

    .line 36
    goto :goto_0

    .line 37
    :cond_0
    move v4, v1

    .line 38
    :goto_0
    or-int/2addr v3, v4

    .line 39
    :cond_1
    and-int/lit8 v3, v3, 0x13

    .line 40
    .line 41
    const/16 v4, 0x12

    .line 42
    .line 43
    if-ne v3, v4, :cond_3

    .line 44
    .line 45
    invoke-interface {v6}, Lz0/n;->j()Z

    .line 46
    .line 47
    .line 48
    move-result v3

    .line 49
    if-nez v3, :cond_2

    .line 50
    .line 51
    goto :goto_1

    .line 52
    :cond_2
    invoke-interface {v6}, Lz0/n;->I()V

    .line 53
    .line 54
    .line 55
    goto/16 :goto_a

    .line 56
    .line 57
    :cond_3
    :goto_1
    invoke-interface {v2}, LS/v;->e()F

    .line 58
    .line 59
    .line 60
    move-result v2

    .line 61
    invoke-static {v2, v6}, Lcom/apple/android/music/utils/ExtensionsKt;->B(FLz0/n;)F

    .line 62
    .line 63
    .line 64
    move-result v2

    .line 65
    invoke-static {v2}, Lqi/a;->b(F)I

    .line 66
    .line 67
    .line 68
    move-result v2

    .line 69
    iget v3, v0, Lmc/r;->a:F

    .line 70
    .line 71
    invoke-static {v3, v6}, Lcom/apple/android/music/utils/ExtensionsKt;->B(FLz0/n;)F

    .line 72
    .line 73
    .line 74
    move-result v3

    .line 75
    invoke-static {v3}, Lqi/a;->b(F)I

    .line 76
    .line 77
    .line 78
    move-result v3

    .line 79
    iget-object v4, v0, Lmc/r;->c:Lz0/r0;

    .line 80
    .line 81
    invoke-interface {v4}, Lz0/r0;->p()I

    .line 82
    .line 83
    .line 84
    move-result v5

    .line 85
    const/4 v9, 0x0

    .line 86
    iget-object v10, v0, Lmc/r;->e:Lz0/r0;

    .line 87
    .line 88
    iget-object v11, v0, Lmc/r;->d:Lz0/r0;

    .line 89
    .line 90
    if-lez v5, :cond_4

    .line 91
    .line 92
    invoke-interface {v11}, Lz0/r0;->p()I

    .line 93
    .line 94
    .line 95
    move-result v5

    .line 96
    if-lez v5, :cond_4

    .line 97
    .line 98
    sub-int/2addr v2, v3

    .line 99
    invoke-interface {v4}, Lz0/r0;->p()I

    .line 100
    .line 101
    .line 102
    move-result v3

    .line 103
    sub-int/2addr v2, v3

    .line 104
    invoke-interface {v10}, Lz0/r0;->p()I

    .line 105
    .line 106
    .line 107
    move-result v3

    .line 108
    sub-int/2addr v2, v3

    .line 109
    invoke-interface {v11}, Lz0/r0;->p()I

    .line 110
    .line 111
    .line 112
    move-result v3

    .line 113
    sub-int/2addr v2, v3

    .line 114
    if-gez v2, :cond_5

    .line 115
    .line 116
    :cond_4
    move v2, v9

    .line 117
    :cond_5
    div-int/lit8 v1, v2, 0x2

    .line 118
    .line 119
    invoke-static {v6, v1}, Lcom/apple/android/music/utils/ExtensionsKt;->v(Lz0/n;I)F

    .line 120
    .line 121
    .line 122
    move-result v12

    .line 123
    sub-int/2addr v2, v1

    .line 124
    invoke-static {v6, v2}, Lcom/apple/android/music/utils/ExtensionsKt;->v(Lz0/n;I)F

    .line 125
    .line 126
    .line 127
    move-result v1

    .line 128
    sget-object v2, LO0/i$a;->a:LO0/i$a;

    .line 129
    .line 130
    const/high16 v3, 0x3f800000    # 1.0f

    .line 131
    .line 132
    invoke-static {v2, v3}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 133
    .line 134
    .line 135
    move-result-object v3

    .line 136
    const/4 v5, 0x1

    .line 137
    iget-object v7, v0, Lmc/r;->b:LK/p1;

    .line 138
    .line 139
    invoke-static {v3, v7, v5, v5}, LK/i1;->c(LO0/i;LK/p1;ZZ)LO0/i;

    .line 140
    .line 141
    .line 142
    move-result-object v13

    .line 143
    sget-object v3, LRb/n;->c:Lz0/E1;

    .line 144
    .line 145
    invoke-interface {v6, v3}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 146
    .line 147
    .line 148
    move-result-object v5

    .line 149
    check-cast v5, Lbc/l;

    .line 150
    .line 151
    iget v14, v5, Lbc/l;->b:F

    .line 152
    .line 153
    invoke-interface {v6, v3}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 154
    .line 155
    .line 156
    move-result-object v3

    .line 157
    check-cast v3, Lbc/l;

    .line 158
    .line 159
    iget v3, v3, Lbc/l;->b:F

    .line 160
    .line 161
    const/16 v17, 0x0

    .line 162
    .line 163
    const/16 v18, 0x8

    .line 164
    .line 165
    iget v15, v0, Lmc/r;->a:F

    .line 166
    .line 167
    move/from16 v16, v3

    .line 168
    .line 169
    invoke-static/range {v13 .. v18}, LS/O0;->j(LO0/i;FFFFI)LO0/i;

    .line 170
    .line 171
    .line 172
    move-result-object v3

    .line 173
    sget-object v13, LS/e;->c:LS/e$l;

    .line 174
    .line 175
    sget-object v14, LO0/c$a;->m:LO0/e$a;

    .line 176
    .line 177
    invoke-static {v13, v14, v6, v9}, LS/x;->a(LS/e$m;LO0/e$a;Lz0/n;I)LS/z;

    .line 178
    .line 179
    .line 180
    move-result-object v5

    .line 181
    invoke-interface {v6}, Lz0/n;->m()J

    .line 182
    .line 183
    .line 184
    move-result-wide v7

    .line 185
    invoke-static {v7, v8}, Ljava/lang/Long;->hashCode(J)I

    .line 186
    .line 187
    .line 188
    move-result v7

    .line 189
    invoke-interface {v6}, Lz0/n;->q()Lz0/J0;

    .line 190
    .line 191
    .line 192
    move-result-object v8

    .line 193
    invoke-static {v3, v6}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 194
    .line 195
    .line 196
    move-result-object v3

    .line 197
    sget-object v15, Lo1/g;->I:Lo1/g$a;

    .line 198
    .line 199
    invoke-virtual {v15}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 200
    .line 201
    .line 202
    sget-object v15, Lo1/g$a;->b:Lo1/E$a;

    .line 203
    .line 204
    invoke-interface {v6}, Lz0/n;->k()Lz0/c;

    .line 205
    .line 206
    .line 207
    move-result-object v16

    .line 208
    move/from16 p1, v7

    .line 209
    .line 210
    if-eqz v16, :cond_12

    .line 211
    .line 212
    invoke-interface {v6}, Lz0/n;->G()V

    .line 213
    .line 214
    .line 215
    invoke-interface {v6}, Lz0/n;->g()Z

    .line 216
    .line 217
    .line 218
    move-result v16

    .line 219
    if-eqz v16, :cond_6

    .line 220
    .line 221
    invoke-interface {v6, v15}, Lz0/n;->H(Loi/a;)V

    .line 222
    .line 223
    .line 224
    goto :goto_2

    .line 225
    :cond_6
    invoke-interface {v6}, Lz0/n;->r()V

    .line 226
    .line 227
    .line 228
    :goto_2
    sget-object v7, Lo1/g$a;->f:Lo1/g$a$c;

    .line 229
    .line 230
    invoke-static {v5, v7, v6}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 231
    .line 232
    .line 233
    sget-object v5, Lo1/g$a;->e:Lo1/g$a$e;

    .line 234
    .line 235
    invoke-static {v8, v5, v6}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 236
    .line 237
    .line 238
    invoke-static/range {p1 .. p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 239
    .line 240
    .line 241
    move-result-object v8

    .line 242
    sget-object v9, Lo1/g$a;->g:Lo1/g$a$b;

    .line 243
    .line 244
    invoke-static {v6, v8, v9}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 245
    .line 246
    .line 247
    sget-object v8, Lo1/g$a;->h:Lo1/g$a$a;

    .line 248
    .line 249
    invoke-static {v6, v8}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 250
    .line 251
    .line 252
    move-object/from16 p3, v13

    .line 253
    .line 254
    sget-object v13, Lo1/g$a;->d:Lo1/g$a$d;

    .line 255
    .line 256
    invoke-static {v3, v13, v6}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 257
    .line 258
    .line 259
    const v3, 0x1946a3dc

    .line 260
    .line 261
    .line 262
    invoke-interface {v6, v3}, Lz0/n;->P(I)V

    .line 263
    .line 264
    .line 265
    invoke-interface {v6}, Lz0/n;->A()Ljava/lang/Object;

    .line 266
    .line 267
    .line 268
    move-result-object v3

    .line 269
    move-object/from16 v16, v14

    .line 270
    .line 271
    sget-object v14, Lz0/n$a;->a:Lz0/n$a$a;

    .line 272
    .line 273
    if-ne v3, v14, :cond_7

    .line 274
    .line 275
    new-instance v3, LI/E0;

    .line 276
    .line 277
    move-object/from16 v17, v11

    .line 278
    .line 279
    const/16 v11, 0x8

    .line 280
    .line 281
    invoke-direct {v3, v4, v11}, LI/E0;-><init>(Ljava/lang/Object;I)V

    .line 282
    .line 283
    .line 284
    invoke-interface {v6, v3}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 285
    .line 286
    .line 287
    goto :goto_3

    .line 288
    :cond_7
    move-object/from16 v17, v11

    .line 289
    .line 290
    :goto_3
    check-cast v3, Loi/l;

    .line 291
    .line 292
    invoke-interface {v6}, Lz0/n;->J()V

    .line 293
    .line 294
    .line 295
    invoke-static {v2, v3}, Lm1/r0;->a(LO0/i;Loi/l;)LO0/i;

    .line 296
    .line 297
    .line 298
    move-result-object v3

    .line 299
    sget-object v11, LO0/c$a;->a:LO0/e;

    .line 300
    .line 301
    move/from16 v18, v1

    .line 302
    .line 303
    const/4 v4, 0x0

    .line 304
    invoke-static {v11, v4}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 305
    .line 306
    .line 307
    move-result-object v1

    .line 308
    invoke-interface {v6}, Lz0/n;->m()J

    .line 309
    .line 310
    .line 311
    move-result-wide v19

    .line 312
    invoke-static/range {v19 .. v20}, Ljava/lang/Long;->hashCode(J)I

    .line 313
    .line 314
    .line 315
    move-result v4

    .line 316
    move-object/from16 v19, v11

    .line 317
    .line 318
    invoke-interface {v6}, Lz0/n;->q()Lz0/J0;

    .line 319
    .line 320
    .line 321
    move-result-object v11

    .line 322
    invoke-static {v3, v6}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 323
    .line 324
    .line 325
    move-result-object v3

    .line 326
    invoke-interface {v6}, Lz0/n;->k()Lz0/c;

    .line 327
    .line 328
    .line 329
    move-result-object v20

    .line 330
    if-eqz v20, :cond_11

    .line 331
    .line 332
    invoke-interface {v6}, Lz0/n;->G()V

    .line 333
    .line 334
    .line 335
    invoke-interface {v6}, Lz0/n;->g()Z

    .line 336
    .line 337
    .line 338
    move-result v20

    .line 339
    if-eqz v20, :cond_8

    .line 340
    .line 341
    invoke-interface {v6, v15}, Lz0/n;->H(Loi/a;)V

    .line 342
    .line 343
    .line 344
    goto :goto_4

    .line 345
    :cond_8
    invoke-interface {v6}, Lz0/n;->r()V

    .line 346
    .line 347
    .line 348
    :goto_4
    invoke-static {v1, v7, v6}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 349
    .line 350
    .line 351
    invoke-static {v11, v5, v6}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 352
    .line 353
    .line 354
    invoke-static {v4, v6, v9, v6, v8}, LF9/k;->e(ILz0/n;Lo1/g$a$b;Lz0/n;Lo1/g$a$a;)V

    .line 355
    .line 356
    .line 357
    invoke-static {v3, v13, v6}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 358
    .line 359
    .line 360
    sget-object v3, LBa/C;->a:LBa/C;

    .line 361
    .line 362
    iget-object v1, v0, Lmc/r;->f:Lmc/s;

    .line 363
    .line 364
    invoke-virtual {v1}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 365
    .line 366
    .line 367
    move-result-object v4

    .line 368
    if-eqz v4, :cond_a

    .line 369
    .line 370
    const-string v11, "toolbar-title"

    .line 371
    .line 372
    invoke-virtual {v4, v11}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 373
    .line 374
    .line 375
    move-result-object v4

    .line 376
    if-nez v4, :cond_9

    .line 377
    .line 378
    goto :goto_6

    .line 379
    :cond_9
    :goto_5
    move-object v11, v5

    .line 380
    goto :goto_7

    .line 381
    :cond_a
    :goto_6
    const-string v4, ""

    .line 382
    .line 383
    goto :goto_5

    .line 384
    :goto_7
    const/4 v5, 0x0

    .line 385
    move-object/from16 v20, v7

    .line 386
    .line 387
    const/16 v7, 0x180

    .line 388
    .line 389
    move-object/from16 v21, v8

    .line 390
    .line 391
    const/4 v8, 0x2

    .line 392
    move-object v0, v11

    .line 393
    move-object/from16 v11, v20

    .line 394
    .line 395
    move-object/from16 v20, v1

    .line 396
    .line 397
    move-object/from16 v1, v21

    .line 398
    .line 399
    invoke-virtual/range {v3 .. v8}, LBa/C;->d(Ljava/lang/String;ILz0/n;II)V

    .line 400
    .line 401
    .line 402
    invoke-interface {v6}, Lz0/n;->u()V

    .line 403
    .line 404
    .line 405
    invoke-static {v2, v12}, LS/f1;->f(LO0/i;F)LO0/i;

    .line 406
    .line 407
    .line 408
    move-result-object v3

    .line 409
    invoke-static {v3, v6}, LE1/M;->c(LO0/i;Lz0/n;)V

    .line 410
    .line 411
    .line 412
    const v3, 0x1946c11e

    .line 413
    .line 414
    .line 415
    invoke-interface {v6, v3}, Lz0/n;->P(I)V

    .line 416
    .line 417
    .line 418
    invoke-interface {v6}, Lz0/n;->A()Ljava/lang/Object;

    .line 419
    .line 420
    .line 421
    move-result-object v3

    .line 422
    if-ne v3, v14, :cond_b

    .line 423
    .line 424
    new-instance v3, LC9/k;

    .line 425
    .line 426
    const/16 v4, 0xc

    .line 427
    .line 428
    invoke-direct {v3, v10, v4}, LC9/k;-><init>(Ljava/lang/Object;I)V

    .line 429
    .line 430
    .line 431
    invoke-interface {v6, v3}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 432
    .line 433
    .line 434
    :cond_b
    check-cast v3, Loi/l;

    .line 435
    .line 436
    invoke-interface {v6}, Lz0/n;->J()V

    .line 437
    .line 438
    .line 439
    invoke-static {v2, v3}, Lm1/r0;->a(LO0/i;Loi/l;)LO0/i;

    .line 440
    .line 441
    .line 442
    move-result-object v3

    .line 443
    move-object/from16 v5, v19

    .line 444
    .line 445
    const/4 v4, 0x0

    .line 446
    invoke-static {v5, v4}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 447
    .line 448
    .line 449
    move-result-object v5

    .line 450
    invoke-interface {v6}, Lz0/n;->m()J

    .line 451
    .line 452
    .line 453
    move-result-wide v7

    .line 454
    invoke-static {v7, v8}, Ljava/lang/Long;->hashCode(J)I

    .line 455
    .line 456
    .line 457
    move-result v4

    .line 458
    invoke-interface {v6}, Lz0/n;->q()Lz0/J0;

    .line 459
    .line 460
    .line 461
    move-result-object v7

    .line 462
    invoke-static {v3, v6}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 463
    .line 464
    .line 465
    move-result-object v3

    .line 466
    invoke-interface {v6}, Lz0/n;->k()Lz0/c;

    .line 467
    .line 468
    .line 469
    move-result-object v8

    .line 470
    if-eqz v8, :cond_10

    .line 471
    .line 472
    invoke-interface {v6}, Lz0/n;->G()V

    .line 473
    .line 474
    .line 475
    invoke-interface {v6}, Lz0/n;->g()Z

    .line 476
    .line 477
    .line 478
    move-result v8

    .line 479
    if-eqz v8, :cond_c

    .line 480
    .line 481
    invoke-interface {v6, v15}, Lz0/n;->H(Loi/a;)V

    .line 482
    .line 483
    .line 484
    goto :goto_8

    .line 485
    :cond_c
    invoke-interface {v6}, Lz0/n;->r()V

    .line 486
    .line 487
    .line 488
    :goto_8
    invoke-static {v5, v11, v6}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 489
    .line 490
    .line 491
    invoke-static {v7, v0, v6}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 492
    .line 493
    .line 494
    invoke-static {v4, v6, v9, v6, v1}, LF9/k;->e(ILz0/n;Lo1/g$a$b;Lz0/n;Lo1/g$a$a;)V

    .line 495
    .line 496
    .line 497
    invoke-static {v3, v13, v6}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 498
    .line 499
    .line 500
    move-object/from16 v3, v20

    .line 501
    .line 502
    const/4 v4, 0x0

    .line 503
    invoke-virtual {v3, v6, v4}, Lmc/s;->f1(Lz0/n;I)V

    .line 504
    .line 505
    .line 506
    invoke-interface {v6}, Lz0/n;->u()V

    .line 507
    .line 508
    .line 509
    move/from16 v4, v18

    .line 510
    .line 511
    invoke-static {v2, v4}, LS/f1;->f(LO0/i;F)LO0/i;

    .line 512
    .line 513
    .line 514
    move-result-object v4

    .line 515
    invoke-static {v4, v6}, LE1/M;->c(LO0/i;Lz0/n;)V

    .line 516
    .line 517
    .line 518
    const v4, 0x1946f5ff

    .line 519
    .line 520
    .line 521
    invoke-interface {v6, v4}, Lz0/n;->P(I)V

    .line 522
    .line 523
    .line 524
    invoke-interface {v6}, Lz0/n;->A()Ljava/lang/Object;

    .line 525
    .line 526
    .line 527
    move-result-object v4

    .line 528
    if-ne v4, v14, :cond_d

    .line 529
    .line 530
    new-instance v4, LSb/K1;

    .line 531
    .line 532
    const/16 v5, 0xa

    .line 533
    .line 534
    move-object/from16 v7, v17

    .line 535
    .line 536
    invoke-direct {v4, v7, v5}, LSb/K1;-><init>(Ljava/lang/Object;I)V

    .line 537
    .line 538
    .line 539
    invoke-interface {v6, v4}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 540
    .line 541
    .line 542
    :cond_d
    check-cast v4, Loi/l;

    .line 543
    .line 544
    invoke-interface {v6}, Lz0/n;->J()V

    .line 545
    .line 546
    .line 547
    invoke-static {v2, v4}, Lm1/r0;->a(LO0/i;Loi/l;)LO0/i;

    .line 548
    .line 549
    .line 550
    move-result-object v4

    .line 551
    move-object/from16 v7, p3

    .line 552
    .line 553
    move-object/from16 v8, v16

    .line 554
    .line 555
    const/4 v5, 0x0

    .line 556
    invoke-static {v7, v8, v6, v5}, LS/x;->a(LS/e$m;LO0/e$a;Lz0/n;I)LS/z;

    .line 557
    .line 558
    .line 559
    move-result-object v7

    .line 560
    invoke-interface {v6}, Lz0/n;->m()J

    .line 561
    .line 562
    .line 563
    move-result-wide v16

    .line 564
    invoke-static/range {v16 .. v17}, Ljava/lang/Long;->hashCode(J)I

    .line 565
    .line 566
    .line 567
    move-result v5

    .line 568
    invoke-interface {v6}, Lz0/n;->q()Lz0/J0;

    .line 569
    .line 570
    .line 571
    move-result-object v8

    .line 572
    invoke-static {v4, v6}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 573
    .line 574
    .line 575
    move-result-object v4

    .line 576
    invoke-interface {v6}, Lz0/n;->k()Lz0/c;

    .line 577
    .line 578
    .line 579
    move-result-object v10

    .line 580
    if-eqz v10, :cond_f

    .line 581
    .line 582
    invoke-interface {v6}, Lz0/n;->G()V

    .line 583
    .line 584
    .line 585
    invoke-interface {v6}, Lz0/n;->g()Z

    .line 586
    .line 587
    .line 588
    move-result v10

    .line 589
    if-eqz v10, :cond_e

    .line 590
    .line 591
    invoke-interface {v6, v15}, Lz0/n;->H(Loi/a;)V

    .line 592
    .line 593
    .line 594
    goto :goto_9

    .line 595
    :cond_e
    invoke-interface {v6}, Lz0/n;->r()V

    .line 596
    .line 597
    .line 598
    :goto_9
    invoke-static {v7, v11, v6}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 599
    .line 600
    .line 601
    invoke-static {v8, v0, v6}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 602
    .line 603
    .line 604
    invoke-static {v5, v6, v9, v6, v1}, LF9/k;->e(ILz0/n;Lo1/g$a$b;Lz0/n;Lo1/g$a$a;)V

    .line 605
    .line 606
    .line 607
    invoke-static {v4, v13, v6}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 608
    .line 609
    .line 610
    invoke-virtual {v3, v6}, Lmc/s;->h1(Lz0/n;)Ljava/util/ArrayList;

    .line 611
    .line 612
    .line 613
    move-result-object v0

    .line 614
    sget-object v1, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 615
    .line 616
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->c()Lcom/apple/android/music/AppleMusicApplication;

    .line 617
    .line 618
    .line 619
    move-result-object v1

    .line 620
    invoke-virtual {v1}, Lcom/apple/android/music/AppleMusicApplication;->e()Lja/E0;

    .line 621
    .line 622
    .line 623
    move-result-object v1

    .line 624
    const/4 v3, 0x0

    .line 625
    const/4 v4, 0x0

    .line 626
    invoke-static {v0, v1, v3, v6, v4}, Lmc/L;->b(Ljava/util/List;Lja/E0;LO0/i;Lz0/n;I)V

    .line 627
    .line 628
    .line 629
    move-object/from16 v0, p0

    .line 630
    .line 631
    iget v0, v0, Lmc/r;->g:F

    .line 632
    .line 633
    invoke-static {v2, v0}, LS/f1;->f(LO0/i;F)LO0/i;

    .line 634
    .line 635
    .line 636
    move-result-object v0

    .line 637
    invoke-static {v0, v6}, LE1/M;->c(LO0/i;Lz0/n;)V

    .line 638
    .line 639
    .line 640
    invoke-interface {v6}, Lz0/n;->u()V

    .line 641
    .line 642
    .line 643
    invoke-interface {v6}, Lz0/n;->u()V

    .line 644
    .line 645
    .line 646
    :goto_a
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 647
    .line 648
    return-object v0

    .line 649
    :cond_f
    const/4 v3, 0x0

    .line 650
    invoke-static {}, LNj/K;->g()V

    .line 651
    .line 652
    .line 653
    throw v3

    .line 654
    :cond_10
    const/4 v3, 0x0

    .line 655
    invoke-static {}, LNj/K;->g()V

    .line 656
    .line 657
    .line 658
    throw v3

    .line 659
    :cond_11
    const/4 v3, 0x0

    .line 660
    invoke-static {}, LNj/K;->g()V

    .line 661
    .line 662
    .line 663
    throw v3

    .line 664
    :cond_12
    const/4 v3, 0x0

    .line 665
    invoke-static {}, LNj/K;->g()V

    .line 666
    .line 667
    .line 668
    throw v3
.end method
