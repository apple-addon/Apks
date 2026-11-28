.class public final LBa/D;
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
.field public final synthetic a:La0/g;

.field public final synthetic b:LBa/l0;

.field public final synthetic c:LH0/h;


# direct methods
.method public constructor <init>(La0/g;LBa/l0;LH0/h;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LBa/D;->a:La0/g;

    .line 5
    .line 6
    iput-object p2, p0, LBa/D;->b:LBa/l0;

    .line 7
    .line 8
    iput-object p3, p0, LBa/D;->c:LH0/h;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 25

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v2, p1

    .line 4
    .line 5
    check-cast v2, LS/A;

    .line 6
    .line 7
    move-object/from16 v6, p2

    .line 8
    .line 9
    check-cast v6, Lz0/n;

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
    const-string v4, "$this$DropdownMenu"

    .line 20
    .line 21
    invoke-static {v2, v4}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    and-int/lit8 v2, v3, 0x11

    .line 25
    .line 26
    const/16 v3, 0x10

    .line 27
    .line 28
    if-ne v2, v3, :cond_1

    .line 29
    .line 30
    invoke-interface {v6}, Lz0/n;->j()Z

    .line 31
    .line 32
    .line 33
    move-result v2

    .line 34
    if-nez v2, :cond_0

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_0
    invoke-interface {v6}, Lz0/n;->I()V

    .line 38
    .line 39
    .line 40
    goto/16 :goto_7

    .line 41
    .line 42
    :cond_1
    :goto_0
    sget-object v2, LO0/i$a;->a:LO0/i$a;

    .line 43
    .line 44
    sget-object v3, LO0/c$a;->a:LO0/e;

    .line 45
    .line 46
    const/4 v9, 0x0

    .line 47
    invoke-static {v3, v9}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 48
    .line 49
    .line 50
    move-result-object v3

    .line 51
    invoke-interface {v6}, Lz0/n;->m()J

    .line 52
    .line 53
    .line 54
    move-result-wide v4

    .line 55
    invoke-static {v4, v5}, Ljava/lang/Long;->hashCode(J)I

    .line 56
    .line 57
    .line 58
    move-result v4

    .line 59
    invoke-interface {v6}, Lz0/n;->q()Lz0/J0;

    .line 60
    .line 61
    .line 62
    move-result-object v5

    .line 63
    invoke-static {v2, v6}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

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
    sget-object v10, Lo1/g$a;->b:Lo1/E$a;

    .line 73
    .line 74
    invoke-interface {v6}, Lz0/n;->k()Lz0/c;

    .line 75
    .line 76
    .line 77
    move-result-object v8

    .line 78
    if-eqz v8, :cond_d

    .line 79
    .line 80
    invoke-interface {v6}, Lz0/n;->G()V

    .line 81
    .line 82
    .line 83
    invoke-interface {v6}, Lz0/n;->g()Z

    .line 84
    .line 85
    .line 86
    move-result v8

    .line 87
    if-eqz v8, :cond_2

    .line 88
    .line 89
    invoke-interface {v6, v10}, Lz0/n;->H(Loi/a;)V

    .line 90
    .line 91
    .line 92
    goto :goto_1

    .line 93
    :cond_2
    invoke-interface {v6}, Lz0/n;->r()V

    .line 94
    .line 95
    .line 96
    :goto_1
    sget-object v12, Lo1/g$a;->f:Lo1/g$a$c;

    .line 97
    .line 98
    invoke-static {v3, v12, v6}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 99
    .line 100
    .line 101
    sget-object v13, Lo1/g$a;->e:Lo1/g$a$e;

    .line 102
    .line 103
    invoke-static {v5, v13, v6}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 104
    .line 105
    .line 106
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 107
    .line 108
    .line 109
    move-result-object v3

    .line 110
    sget-object v14, Lo1/g$a;->g:Lo1/g$a$b;

    .line 111
    .line 112
    invoke-static {v6, v3, v14}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 113
    .line 114
    .line 115
    sget-object v15, Lo1/g$a;->h:Lo1/g$a$a;

    .line 116
    .line 117
    invoke-static {v6, v15}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 118
    .line 119
    .line 120
    sget-object v3, Lo1/g$a;->d:Lo1/g$a$d;

    .line 121
    .line 122
    invoke-static {v7, v3, v6}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 123
    .line 124
    .line 125
    sget-object v4, LS/q;->a:LS/q;

    .line 126
    .line 127
    sget-object v5, Lf/g;->a:Lz0/J;

    .line 128
    .line 129
    invoke-interface {v6, v5}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 130
    .line 131
    .line 132
    move-result-object v5

    .line 133
    check-cast v5, Landroid/app/Activity;

    .line 134
    .line 135
    sget-object v7, LRb/n;->a:Lz0/E1;

    .line 136
    .line 137
    invoke-interface {v6, v7}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 138
    .line 139
    .line 140
    move-result-object v7

    .line 141
    check-cast v7, Leightbitlab/com/blurview/BlurTarget;

    .line 142
    .line 143
    sget-object v8, LRb/n;->b:Lz0/E1;

    .line 144
    .line 145
    invoke-interface {v6, v8}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 146
    .line 147
    .line 148
    move-result-object v8

    .line 149
    check-cast v8, Lmh/w;

    .line 150
    .line 151
    iget-object v9, v0, LBa/D;->a:La0/g;

    .line 152
    .line 153
    iget-object v11, v0, LBa/D;->b:LBa/l0;

    .line 154
    .line 155
    if-eqz v5, :cond_5

    .line 156
    .line 157
    if-eqz v7, :cond_5

    .line 158
    .line 159
    const v8, -0x5c0514be

    .line 160
    .line 161
    .line 162
    invoke-interface {v6, v8}, Lz0/n;->P(I)V

    .line 163
    .line 164
    .line 165
    invoke-virtual {v4}, LS/q;->b()LO0/i;

    .line 166
    .line 167
    .line 168
    move-result-object v4

    .line 169
    invoke-static {v4, v9}, LKf/f;->f(LO0/i;LV0/f0;)LO0/i;

    .line 170
    .line 171
    .line 172
    move-result-object v4

    .line 173
    const v8, 0x475ac5a9

    .line 174
    .line 175
    .line 176
    invoke-interface {v6, v8}, Lz0/n;->P(I)V

    .line 177
    .line 178
    .line 179
    invoke-interface {v6, v5}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 180
    .line 181
    .line 182
    move-result v8

    .line 183
    invoke-interface {v6, v7}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 184
    .line 185
    .line 186
    move-result v16

    .line 187
    or-int v8, v8, v16

    .line 188
    .line 189
    invoke-interface {v6}, Lz0/n;->A()Ljava/lang/Object;

    .line 190
    .line 191
    .line 192
    move-result-object v1

    .line 193
    if-nez v8, :cond_3

    .line 194
    .line 195
    sget-object v8, Lz0/n$a;->a:Lz0/n$a$a;

    .line 196
    .line 197
    if-ne v1, v8, :cond_4

    .line 198
    .line 199
    :cond_3
    new-instance v1, LAa/h;

    .line 200
    .line 201
    const/4 v8, 0x1

    .line 202
    invoke-direct {v1, v5, v8, v7}, LAa/h;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 203
    .line 204
    .line 205
    invoke-interface {v6, v1}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 206
    .line 207
    .line 208
    :cond_4
    check-cast v1, Loi/l;

    .line 209
    .line 210
    invoke-interface {v6}, Lz0/n;->J()V

    .line 211
    .line 212
    .line 213
    const/4 v5, 0x0

    .line 214
    const/4 v7, 0x0

    .line 215
    const/4 v8, 0x4

    .line 216
    move-object/from16 v24, v3

    .line 217
    .line 218
    move-object v3, v1

    .line 219
    move-object/from16 v1, v24

    .line 220
    .line 221
    invoke-static/range {v3 .. v8}, LR1/e;->b(Loi/l;LO0/i;Loi/l;Lz0/n;II)V

    .line 222
    .line 223
    .line 224
    invoke-interface {v6}, Lz0/n;->J()V

    .line 225
    .line 226
    .line 227
    goto :goto_5

    .line 228
    :cond_5
    move-object v1, v3

    .line 229
    if-eqz v8, :cond_9

    .line 230
    .line 231
    const v3, -0x5bf58ad0

    .line 232
    .line 233
    .line 234
    invoke-interface {v6, v3}, Lz0/n;->P(I)V

    .line 235
    .line 236
    .line 237
    if-nez v11, :cond_6

    .line 238
    .line 239
    sget-object v3, LBa/l0;->c:LBa/l0;

    .line 240
    .line 241
    goto :goto_2

    .line 242
    :cond_6
    move-object v3, v11

    .line 243
    :goto_2
    const v5, 0x475b3838

    .line 244
    .line 245
    .line 246
    invoke-interface {v6, v5}, Lz0/n;->P(I)V

    .line 247
    .line 248
    .line 249
    sget-object v5, LBa/l0;->c:LBa/l0;

    .line 250
    .line 251
    invoke-static {v3, v5}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 252
    .line 253
    .line 254
    move-result v5

    .line 255
    if-eqz v5, :cond_7

    .line 256
    .line 257
    invoke-static {v6}, LB3/h;->m(Lz0/n;)Z

    .line 258
    .line 259
    .line 260
    move-result v3

    .line 261
    goto :goto_3

    .line 262
    :cond_7
    iget-boolean v3, v3, LBa/l0;->a:Z

    .line 263
    .line 264
    :goto_3
    invoke-interface {v6}, Lz0/n;->J()V

    .line 265
    .line 266
    .line 267
    invoke-virtual {v4}, LS/q;->b()LO0/i;

    .line 268
    .line 269
    .line 270
    move-result-object v4

    .line 271
    invoke-static {v4, v9}, LKf/f;->f(LO0/i;LV0/f0;)LO0/i;

    .line 272
    .line 273
    .line 274
    move-result-object v4

    .line 275
    new-instance v17, Lmh/x;

    .line 276
    .line 277
    if-eqz v3, :cond_8

    .line 278
    .line 279
    sget-wide v18, LV0/y;->b:J

    .line 280
    .line 281
    goto :goto_4

    .line 282
    :cond_8
    sget-wide v18, LV0/y;->e:J

    .line 283
    .line 284
    :goto_4
    const/high16 v21, 0x41800000    # 16.0f

    .line 285
    .line 286
    const/16 v23, 0x18

    .line 287
    .line 288
    const/16 v20, 0x0

    .line 289
    .line 290
    const/16 v22, 0x0

    .line 291
    .line 292
    invoke-direct/range {v17 .. v23}, Lmh/x;-><init>(JLmh/z;FFI)V

    .line 293
    .line 294
    .line 295
    move-object/from16 v3, v17

    .line 296
    .line 297
    const/4 v5, 0x4

    .line 298
    const/4 v7, 0x0

    .line 299
    invoke-static {v4, v8, v3, v7, v5}, Lmh/h;->b(LO0/i;Lmh/w;Lmh/x;Loi/l;I)LO0/i;

    .line 300
    .line 301
    .line 302
    move-result-object v3

    .line 303
    const/4 v4, 0x0

    .line 304
    invoke-static {v3, v6, v4}, LS/l;->a(LO0/i;Lz0/n;I)V

    .line 305
    .line 306
    .line 307
    invoke-interface {v6}, Lz0/n;->J()V

    .line 308
    .line 309
    .line 310
    goto :goto_5

    .line 311
    :cond_9
    const v3, -0x5be54b7c

    .line 312
    .line 313
    .line 314
    invoke-interface {v6, v3}, Lz0/n;->P(I)V

    .line 315
    .line 316
    .line 317
    invoke-interface {v6}, Lz0/n;->J()V

    .line 318
    .line 319
    .line 320
    :goto_5
    sget-object v3, LBa/j0;->a:LBa/j0;

    .line 321
    .line 322
    const/high16 v3, 0x3f800000    # 1.0f

    .line 323
    .line 324
    invoke-static {v2, v3}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 325
    .line 326
    .line 327
    move-result-object v2

    .line 328
    const v3, 0x7f0700da

    .line 329
    .line 330
    .line 331
    invoke-static {v6, v3}, LE1/M;->f(Lz0/n;I)F

    .line 332
    .line 333
    .line 334
    move-result v3

    .line 335
    invoke-static {v3, v6}, Lcom/apple/android/music/utils/ExtensionsKt;->B(FLz0/n;)F

    .line 336
    .line 337
    .line 338
    move-result v3

    .line 339
    invoke-static {v3}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 340
    .line 341
    .line 342
    move-result v4

    .line 343
    int-to-long v4, v4

    .line 344
    invoke-static {v3}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 345
    .line 346
    .line 347
    move-result v3

    .line 348
    int-to-long v7, v3

    .line 349
    const/16 v3, 0x20

    .line 350
    .line 351
    shl-long v3, v4, v3

    .line 352
    .line 353
    const-wide v17, 0xffffffffL

    .line 354
    .line 355
    .line 356
    .line 357
    .line 358
    and-long v7, v7, v17

    .line 359
    .line 360
    or-long/2addr v3, v7

    .line 361
    const-string v5, "$this$applyColorSchemeRoundRect"

    .line 362
    .line 363
    invoke-static {v2, v5}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 364
    .line 365
    .line 366
    if-eqz v11, :cond_a

    .line 367
    .line 368
    sget-object v5, LBa/l0;->c:LBa/l0;

    .line 369
    .line 370
    invoke-virtual {v11, v5}, LBa/l0;->equals(Ljava/lang/Object;)Z

    .line 371
    .line 372
    .line 373
    move-result v5

    .line 374
    if-nez v5, :cond_a

    .line 375
    .line 376
    new-instance v5, LBa/h0;

    .line 377
    .line 378
    invoke-direct {v5, v11, v3, v4}, LBa/h0;-><init>(LBa/l0;J)V

    .line 379
    .line 380
    .line 381
    invoke-static {v2, v5}, LS0/l;->a(LO0/i;Loi/l;)LO0/i;

    .line 382
    .line 383
    .line 384
    move-result-object v2

    .line 385
    :cond_a
    const v3, 0x7f070198

    .line 386
    .line 387
    .line 388
    invoke-static {v6, v3}, LE1/M;->f(Lz0/n;I)F

    .line 389
    .line 390
    .line 391
    move-result v3

    .line 392
    invoke-static {v2, v3, v9}, Lcom/apple/android/music/utils/ExtensionsKt;->d(LO0/i;FLV0/f0;)LO0/i;

    .line 393
    .line 394
    .line 395
    move-result-object v2

    .line 396
    sget-object v3, LRb/n;->d:Lz0/E1;

    .line 397
    .line 398
    invoke-interface {v6, v3}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 399
    .line 400
    .line 401
    move-result-object v4

    .line 402
    check-cast v4, Lbc/a;

    .line 403
    .line 404
    iget-wide v4, v4, Lbc/a;->S:J

    .line 405
    .line 406
    invoke-static {v2, v4, v5, v9}, LK/w;->b(LO0/i;JLV0/f0;)LO0/i;

    .line 407
    .line 408
    .line 409
    move-result-object v2

    .line 410
    const v4, 0x7f070062

    .line 411
    .line 412
    .line 413
    invoke-static {v6, v4}, LE1/M;->f(Lz0/n;I)F

    .line 414
    .line 415
    .line 416
    move-result v4

    .line 417
    invoke-interface {v6, v3}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 418
    .line 419
    .line 420
    move-result-object v3

    .line 421
    check-cast v3, Lbc/a;

    .line 422
    .line 423
    iget-wide v7, v3, Lbc/a;->T:J

    .line 424
    .line 425
    invoke-static {v4, v7, v8, v2, v9}, LK/E;->a(FJLO0/i;LV0/f0;)LO0/i;

    .line 426
    .line 427
    .line 428
    move-result-object v2

    .line 429
    sget v3, LBa/U;->a:F

    .line 430
    .line 431
    const/4 v4, 0x0

    .line 432
    const/4 v8, 0x1

    .line 433
    invoke-static {v2, v4, v3, v8}, LS/O0;->h(LO0/i;FFI)LO0/i;

    .line 434
    .line 435
    .line 436
    move-result-object v2

    .line 437
    sget-object v3, LS/e;->c:LS/e$l;

    .line 438
    .line 439
    sget-object v4, LO0/c$a;->m:LO0/e$a;

    .line 440
    .line 441
    const/4 v5, 0x0

    .line 442
    invoke-static {v3, v4, v6, v5}, LS/x;->a(LS/e$m;LO0/e$a;Lz0/n;I)LS/z;

    .line 443
    .line 444
    .line 445
    move-result-object v3

    .line 446
    invoke-interface {v6}, Lz0/n;->m()J

    .line 447
    .line 448
    .line 449
    move-result-wide v4

    .line 450
    invoke-static {v4, v5}, Ljava/lang/Long;->hashCode(J)I

    .line 451
    .line 452
    .line 453
    move-result v4

    .line 454
    invoke-interface {v6}, Lz0/n;->q()Lz0/J0;

    .line 455
    .line 456
    .line 457
    move-result-object v5

    .line 458
    invoke-static {v2, v6}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 459
    .line 460
    .line 461
    move-result-object v2

    .line 462
    invoke-interface {v6}, Lz0/n;->k()Lz0/c;

    .line 463
    .line 464
    .line 465
    move-result-object v7

    .line 466
    if-eqz v7, :cond_c

    .line 467
    .line 468
    invoke-interface {v6}, Lz0/n;->G()V

    .line 469
    .line 470
    .line 471
    invoke-interface {v6}, Lz0/n;->g()Z

    .line 472
    .line 473
    .line 474
    move-result v7

    .line 475
    if-eqz v7, :cond_b

    .line 476
    .line 477
    invoke-interface {v6, v10}, Lz0/n;->H(Loi/a;)V

    .line 478
    .line 479
    .line 480
    goto :goto_6

    .line 481
    :cond_b
    invoke-interface {v6}, Lz0/n;->r()V

    .line 482
    .line 483
    .line 484
    :goto_6
    invoke-static {v3, v12, v6}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 485
    .line 486
    .line 487
    invoke-static {v5, v13, v6}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 488
    .line 489
    .line 490
    invoke-static {v4, v6, v14, v6, v15}, LF9/k;->e(ILz0/n;Lo1/g$a$b;Lz0/n;Lo1/g$a$a;)V

    .line 491
    .line 492
    .line 493
    invoke-static {v2, v1, v6}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 494
    .line 495
    .line 496
    sget-object v1, LS/B;->a:LS/B;

    .line 497
    .line 498
    const/4 v2, 0x6

    .line 499
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 500
    .line 501
    .line 502
    move-result-object v2

    .line 503
    iget-object v0, v0, LBa/D;->c:LH0/h;

    .line 504
    .line 505
    invoke-virtual {v0, v1, v6, v2}, LH0/h;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 506
    .line 507
    .line 508
    invoke-interface {v6}, Lz0/n;->u()V

    .line 509
    .line 510
    .line 511
    invoke-interface {v6}, Lz0/n;->u()V

    .line 512
    .line 513
    .line 514
    :goto_7
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 515
    .line 516
    return-object v0

    .line 517
    :cond_c
    invoke-static {}, LNj/K;->g()V

    .line 518
    .line 519
    .line 520
    const/4 v7, 0x0

    .line 521
    throw v7

    .line 522
    :cond_d
    const/4 v7, 0x0

    .line 523
    invoke-static {}, LNj/K;->g()V

    .line 524
    .line 525
    .line 526
    throw v7
.end method
