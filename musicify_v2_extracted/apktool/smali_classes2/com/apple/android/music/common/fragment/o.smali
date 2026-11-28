.class public final Lcom/apple/android/music/common/fragment/o;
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
.field public final synthetic a:Lcom/apple/android/music/common/NavTabsViewModel;

.field public final synthetic b:Lcom/apple/android/music/common/fragment/MusicContentFragment;

.field public final synthetic c:Lz0/t0;

.field public final synthetic d:LO4/H;

.field public final synthetic e:LF7/p;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/common/NavTabsViewModel;Lcom/apple/android/music/common/fragment/MusicContentFragment;Lz0/t0;LO4/H;LF7/p;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/common/fragment/o;->a:Lcom/apple/android/music/common/NavTabsViewModel;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/common/fragment/o;->b:Lcom/apple/android/music/common/fragment/MusicContentFragment;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/common/fragment/o;->c:Lz0/t0;

    .line 9
    .line 10
    iput-object p4, p0, Lcom/apple/android/music/common/fragment/o;->d:LO4/H;

    .line 11
    .line 12
    iput-object p5, p0, Lcom/apple/android/music/common/fragment/o;->e:LF7/p;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v5, p1

    .line 4
    .line 5
    check-cast v5, Lz0/n;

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
    const/4 v2, 0x3

    .line 16
    and-int/2addr v1, v2

    .line 17
    const/4 v3, 0x2

    .line 18
    if-ne v1, v3, :cond_1

    .line 19
    .line 20
    invoke-interface {v5}, Lz0/n;->j()Z

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    if-nez v1, :cond_0

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    invoke-interface {v5}, Lz0/n;->I()V

    .line 28
    .line 29
    .line 30
    goto/16 :goto_6

    .line 31
    .line 32
    :cond_1
    :goto_0
    sget-object v1, LBa/j0;->a:LBa/j0;

    .line 33
    .line 34
    sget-object v1, LO0/i$a;->a:LO0/i$a;

    .line 35
    .line 36
    const/4 v3, 0x0

    .line 37
    invoke-static {v1, v3, v2}, LS/f1;->w(LO0/i;LO0/e;I)LO0/i;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    const v2, -0x74ca9434

    .line 42
    .line 43
    .line 44
    invoke-interface {v5, v2}, Lz0/n;->P(I)V

    .line 45
    .line 46
    .line 47
    iget-object v2, v0, Lcom/apple/android/music/common/fragment/o;->a:Lcom/apple/android/music/common/NavTabsViewModel;

    .line 48
    .line 49
    invoke-interface {v5, v2}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 50
    .line 51
    .line 52
    move-result v4

    .line 53
    iget-object v6, v0, Lcom/apple/android/music/common/fragment/o;->b:Lcom/apple/android/music/common/fragment/MusicContentFragment;

    .line 54
    .line 55
    invoke-interface {v5, v6}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 56
    .line 57
    .line 58
    move-result v7

    .line 59
    or-int/2addr v4, v7

    .line 60
    invoke-interface {v5}, Lz0/n;->A()Ljava/lang/Object;

    .line 61
    .line 62
    .line 63
    move-result-object v7

    .line 64
    sget-object v8, Lz0/n$a;->a:Lz0/n$a$a;

    .line 65
    .line 66
    if-nez v4, :cond_2

    .line 67
    .line 68
    if-ne v7, v8, :cond_3

    .line 69
    .line 70
    :cond_2
    new-instance v7, Lcom/apple/android/music/collection/mediaapi/fragment/k0;

    .line 71
    .line 72
    const/4 v4, 0x1

    .line 73
    invoke-direct {v7, v2, v4, v6}, Lcom/apple/android/music/collection/mediaapi/fragment/k0;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 74
    .line 75
    .line 76
    invoke-interface {v5, v7}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 77
    .line 78
    .line 79
    :cond_3
    check-cast v7, Loi/l;

    .line 80
    .line 81
    invoke-interface {v5}, Lz0/n;->J()V

    .line 82
    .line 83
    .line 84
    invoke-static {v1, v7}, Lm1/n0;->a(LO0/i;Loi/l;)LO0/i;

    .line 85
    .line 86
    .line 87
    move-result-object v1

    .line 88
    const v4, 0x7f070198

    .line 89
    .line 90
    .line 91
    invoke-static {v5, v4}, LE1/M;->f(Lz0/n;I)F

    .line 92
    .line 93
    .line 94
    move-result v4

    .line 95
    sget-object v7, LRb/n;->f:Lz0/E1;

    .line 96
    .line 97
    invoke-interface {v5, v7}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 98
    .line 99
    .line 100
    move-result-object v9

    .line 101
    check-cast v9, Lbc/f;

    .line 102
    .line 103
    iget-object v9, v9, Lbc/f;->k:La0/g;

    .line 104
    .line 105
    invoke-static {v1, v4, v9}, Lcom/apple/android/music/utils/ExtensionsKt;->d(LO0/i;FLV0/f0;)LO0/i;

    .line 106
    .line 107
    .line 108
    move-result-object v1

    .line 109
    iget-object v9, v0, Lcom/apple/android/music/common/fragment/o;->c:Lz0/t0;

    .line 110
    .line 111
    invoke-interface {v9}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 112
    .line 113
    .line 114
    move-result-object v4

    .line 115
    check-cast v4, LBa/l0;

    .line 116
    .line 117
    const v10, 0x7f0700d6

    .line 118
    .line 119
    .line 120
    invoke-static {v5, v10}, LE1/M;->f(Lz0/n;I)F

    .line 121
    .line 122
    .line 123
    move-result v10

    .line 124
    invoke-static {v10, v5}, Lcom/apple/android/music/utils/ExtensionsKt;->B(FLz0/n;)F

    .line 125
    .line 126
    .line 127
    move-result v10

    .line 128
    invoke-static {v10}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 129
    .line 130
    .line 131
    move-result v11

    .line 132
    int-to-long v11, v11

    .line 133
    invoke-static {v10}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 134
    .line 135
    .line 136
    move-result v10

    .line 137
    int-to-long v13, v10

    .line 138
    const/16 v10, 0x20

    .line 139
    .line 140
    shl-long v10, v11, v10

    .line 141
    .line 142
    const-wide v15, 0xffffffffL

    .line 143
    .line 144
    .line 145
    .line 146
    .line 147
    and-long v12, v13, v15

    .line 148
    .line 149
    or-long/2addr v10, v12

    .line 150
    const-string v12, "$this$applyColorSchemeRoundRect"

    .line 151
    .line 152
    invoke-static {v1, v12}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 153
    .line 154
    .line 155
    if-eqz v4, :cond_4

    .line 156
    .line 157
    sget-object v12, LBa/l0;->c:LBa/l0;

    .line 158
    .line 159
    invoke-virtual {v4, v12}, LBa/l0;->equals(Ljava/lang/Object;)Z

    .line 160
    .line 161
    .line 162
    move-result v12

    .line 163
    if-nez v12, :cond_4

    .line 164
    .line 165
    new-instance v12, LBa/h0;

    .line 166
    .line 167
    invoke-direct {v12, v4, v10, v11}, LBa/h0;-><init>(LBa/l0;J)V

    .line 168
    .line 169
    .line 170
    invoke-static {v1, v12}, LS0/l;->a(LO0/i;Loi/l;)LO0/i;

    .line 171
    .line 172
    .line 173
    move-result-object v1

    .line 174
    :cond_4
    sget-object v4, LRb/n;->d:Lz0/E1;

    .line 175
    .line 176
    invoke-interface {v5, v4}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 177
    .line 178
    .line 179
    move-result-object v10

    .line 180
    check-cast v10, Lbc/a;

    .line 181
    .line 182
    iget-wide v10, v10, Lbc/a;->S:J

    .line 183
    .line 184
    invoke-interface {v5, v7}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 185
    .line 186
    .line 187
    move-result-object v12

    .line 188
    check-cast v12, Lbc/f;

    .line 189
    .line 190
    iget-object v12, v12, Lbc/f;->k:La0/g;

    .line 191
    .line 192
    invoke-static {v1, v10, v11, v12}, LK/w;->b(LO0/i;JLV0/f0;)LO0/i;

    .line 193
    .line 194
    .line 195
    move-result-object v1

    .line 196
    const v10, 0x7f070062

    .line 197
    .line 198
    .line 199
    invoke-static {v5, v10}, LE1/M;->f(Lz0/n;I)F

    .line 200
    .line 201
    .line 202
    move-result v10

    .line 203
    invoke-interface {v5, v4}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 204
    .line 205
    .line 206
    move-result-object v4

    .line 207
    check-cast v4, Lbc/a;

    .line 208
    .line 209
    iget-wide v11, v4, Lbc/a;->T:J

    .line 210
    .line 211
    invoke-interface {v5, v7}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 212
    .line 213
    .line 214
    move-result-object v4

    .line 215
    check-cast v4, Lbc/f;

    .line 216
    .line 217
    iget-object v4, v4, Lbc/f;->k:La0/g;

    .line 218
    .line 219
    invoke-static {v10, v11, v12, v1, v4}, LK/E;->a(FJLO0/i;LV0/f0;)LO0/i;

    .line 220
    .line 221
    .line 222
    move-result-object v1

    .line 223
    sget-object v4, LS/e;->a:LS/e$k;

    .line 224
    .line 225
    sget-object v7, LO0/c$a;->j:LO0/e$b;

    .line 226
    .line 227
    const/4 v10, 0x0

    .line 228
    invoke-static {v4, v7, v5, v10}, LS/Y0;->a(LS/e$e;LO0/e$b;Lz0/n;I)LS/a1;

    .line 229
    .line 230
    .line 231
    move-result-object v4

    .line 232
    invoke-interface {v5}, Lz0/n;->m()J

    .line 233
    .line 234
    .line 235
    move-result-wide v11

    .line 236
    invoke-static {v11, v12}, Ljava/lang/Long;->hashCode(J)I

    .line 237
    .line 238
    .line 239
    move-result v7

    .line 240
    invoke-interface {v5}, Lz0/n;->q()Lz0/J0;

    .line 241
    .line 242
    .line 243
    move-result-object v11

    .line 244
    invoke-static {v1, v5}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 245
    .line 246
    .line 247
    move-result-object v1

    .line 248
    sget-object v12, Lo1/g;->I:Lo1/g$a;

    .line 249
    .line 250
    invoke-virtual {v12}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 251
    .line 252
    .line 253
    sget-object v12, Lo1/g$a;->b:Lo1/E$a;

    .line 254
    .line 255
    invoke-interface {v5}, Lz0/n;->k()Lz0/c;

    .line 256
    .line 257
    .line 258
    move-result-object v13

    .line 259
    if-eqz v13, :cond_b

    .line 260
    .line 261
    invoke-interface {v5}, Lz0/n;->G()V

    .line 262
    .line 263
    .line 264
    invoke-interface {v5}, Lz0/n;->g()Z

    .line 265
    .line 266
    .line 267
    move-result v3

    .line 268
    if-eqz v3, :cond_5

    .line 269
    .line 270
    invoke-interface {v5, v12}, Lz0/n;->H(Loi/a;)V

    .line 271
    .line 272
    .line 273
    goto :goto_1

    .line 274
    :cond_5
    invoke-interface {v5}, Lz0/n;->r()V

    .line 275
    .line 276
    .line 277
    :goto_1
    sget-object v3, Lo1/g$a;->f:Lo1/g$a$c;

    .line 278
    .line 279
    invoke-static {v4, v3, v5}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 280
    .line 281
    .line 282
    sget-object v3, Lo1/g$a;->e:Lo1/g$a$e;

    .line 283
    .line 284
    invoke-static {v11, v3, v5}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 285
    .line 286
    .line 287
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 288
    .line 289
    .line 290
    move-result-object v3

    .line 291
    sget-object v4, Lo1/g$a;->g:Lo1/g$a$b;

    .line 292
    .line 293
    invoke-static {v5, v3, v4}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 294
    .line 295
    .line 296
    sget-object v3, Lo1/g$a;->h:Lo1/g$a$a;

    .line 297
    .line 298
    invoke-static {v5, v3}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 299
    .line 300
    .line 301
    sget-object v3, Lo1/g$a;->d:Lo1/g$a$d;

    .line 302
    .line 303
    invoke-static {v1, v3, v5}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 304
    .line 305
    .line 306
    invoke-virtual {v6, v5, v10}, Lcom/apple/android/music/common/fragment/MusicContentFragment;->f1(Lz0/n;I)V

    .line 307
    .line 308
    .line 309
    invoke-virtual {v2}, Lcom/apple/android/music/common/NavTabsViewModel;->getGetBottomTabsLiveData()Landroidx/lifecycle/H;

    .line 310
    .line 311
    .line 312
    move-result-object v1

    .line 313
    invoke-static {v1, v5}, Lcom/apple/android/music/library3/librarypin/j;->g(Landroidx/lifecycle/H;Lz0/n;)Lz0/t0;

    .line 314
    .line 315
    .line 316
    move-result-object v1

    .line 317
    const v3, -0x5fdac7e6

    .line 318
    .line 319
    .line 320
    invoke-interface {v5, v3}, Lz0/n;->P(I)V

    .line 321
    .line 322
    .line 323
    invoke-interface {v5, v2}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 324
    .line 325
    .line 326
    move-result v3

    .line 327
    invoke-interface {v5, v6}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 328
    .line 329
    .line 330
    move-result v4

    .line 331
    or-int/2addr v3, v4

    .line 332
    iget-object v4, v0, Lcom/apple/android/music/common/fragment/o;->d:LO4/H;

    .line 333
    .line 334
    invoke-interface {v5, v4}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 335
    .line 336
    .line 337
    move-result v7

    .line 338
    or-int/2addr v3, v7

    .line 339
    iget-object v0, v0, Lcom/apple/android/music/common/fragment/o;->e:LF7/p;

    .line 340
    .line 341
    invoke-interface {v5, v0}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 342
    .line 343
    .line 344
    move-result v7

    .line 345
    or-int/2addr v3, v7

    .line 346
    invoke-interface {v5}, Lz0/n;->A()Ljava/lang/Object;

    .line 347
    .line 348
    .line 349
    move-result-object v7

    .line 350
    if-nez v3, :cond_6

    .line 351
    .line 352
    if-ne v7, v8, :cond_7

    .line 353
    .line 354
    :cond_6
    new-instance v7, Lcom/apple/android/music/common/fragment/n;

    .line 355
    .line 356
    invoke-direct {v7, v2, v6, v4, v0}, Lcom/apple/android/music/common/fragment/n;-><init>(Lcom/apple/android/music/common/NavTabsViewModel;Lcom/apple/android/music/common/fragment/MusicContentFragment;LO4/H;LF7/p;)V

    .line 357
    .line 358
    .line 359
    invoke-interface {v5, v7}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 360
    .line 361
    .line 362
    :cond_7
    move-object v4, v7

    .line 363
    check-cast v4, Loi/l;

    .line 364
    .line 365
    invoke-interface {v5}, Lz0/n;->J()V

    .line 366
    .line 367
    .line 368
    const v0, 0x7f06004c

    .line 369
    .line 370
    .line 371
    invoke-static {v5, v0}, Lu1/a;->a(Lz0/n;I)J

    .line 372
    .line 373
    .line 374
    move-result-wide v7

    .line 375
    invoke-interface {v1}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 376
    .line 377
    .line 378
    move-result-object v0

    .line 379
    check-cast v0, Ljava/util/List;

    .line 380
    .line 381
    const v1, -0x5fda6651

    .line 382
    .line 383
    .line 384
    invoke-interface {v5, v1}, Lz0/n;->P(I)V

    .line 385
    .line 386
    .line 387
    if-nez v0, :cond_8

    .line 388
    .line 389
    goto :goto_5

    .line 390
    :cond_8
    check-cast v0, Ljava/lang/Iterable;

    .line 391
    .line 392
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 393
    .line 394
    .line 395
    move-result-object v10

    .line 396
    :goto_2
    invoke-interface {v10}, Ljava/util/Iterator;->hasNext()Z

    .line 397
    .line 398
    .line 399
    move-result v0

    .line 400
    if-eqz v0, :cond_a

    .line 401
    .line 402
    invoke-interface {v10}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 403
    .line 404
    .line 405
    move-result-object v0

    .line 406
    move-object v1, v0

    .line 407
    check-cast v1, Lcom/apple/android/music/common/y;

    .line 408
    .line 409
    invoke-interface {v9}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 410
    .line 411
    .line 412
    move-result-object v0

    .line 413
    check-cast v0, LBa/l0;

    .line 414
    .line 415
    sget-object v2, LBa/l0;->c:LBa/l0;

    .line 416
    .line 417
    invoke-static {v0, v2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 418
    .line 419
    .line 420
    move-result v0

    .line 421
    if-eqz v0, :cond_9

    .line 422
    .line 423
    move-wide v2, v7

    .line 424
    :goto_3
    move-object v0, v6

    .line 425
    goto :goto_4

    .line 426
    :cond_9
    invoke-static {v7, v8}, LF3/m;->L(J)I

    .line 427
    .line 428
    .line 429
    move-result v0

    .line 430
    invoke-interface {v9}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 431
    .line 432
    .line 433
    move-result-object v2

    .line 434
    check-cast v2, LBa/l0;

    .line 435
    .line 436
    iget-object v2, v2, LBa/l0;->b:Loi/a;

    .line 437
    .line 438
    invoke-interface {v2}, Loi/a;->invoke()Ljava/lang/Object;

    .line 439
    .line 440
    .line 441
    move-result-object v2

    .line 442
    check-cast v2, Ljava/lang/Number;

    .line 443
    .line 444
    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    .line 445
    .line 446
    .line 447
    move-result v2

    .line 448
    invoke-interface {v9}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 449
    .line 450
    .line 451
    move-result-object v3

    .line 452
    check-cast v3, LBa/l0;

    .line 453
    .line 454
    iget-boolean v3, v3, LBa/l0;->a:Z

    .line 455
    .line 456
    invoke-static {v0, v2, v3}, Lcom/apple/android/music/utils/F;->a(IIZ)I

    .line 457
    .line 458
    .line 459
    move-result v0

    .line 460
    invoke-static {v0}, LF3/m;->c(I)J

    .line 461
    .line 462
    .line 463
    move-result-wide v2

    .line 464
    goto :goto_3

    .line 465
    :goto_4
    const/4 v6, 0x0

    .line 466
    invoke-virtual/range {v0 .. v6}, Lcom/apple/android/music/common/fragment/MusicContentFragment;->g1(Lcom/apple/android/music/common/y;JLoi/l;Lz0/n;I)V

    .line 467
    .line 468
    .line 469
    move-object v6, v0

    .line 470
    goto :goto_2

    .line 471
    :cond_a
    :goto_5
    invoke-interface {v5}, Lz0/n;->J()V

    .line 472
    .line 473
    .line 474
    invoke-interface {v5}, Lz0/n;->u()V

    .line 475
    .line 476
    .line 477
    :goto_6
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 478
    .line 479
    return-object v0

    .line 480
    :cond_b
    invoke-static {}, LNj/K;->g()V

    .line 481
    .line 482
    .line 483
    throw v3
.end method
