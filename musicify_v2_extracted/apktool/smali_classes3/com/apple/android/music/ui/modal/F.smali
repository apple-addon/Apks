.class public final Lcom/apple/android/music/ui/modal/F;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/q;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/q<",
        "LU/d;",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/ui/modal/K;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/ui/modal/K;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/ui/modal/F;->a:Lcom/apple/android/music/ui/modal/K;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 24

    .line 1
    const/4 v0, 0x1

    .line 2
    move-object/from16 v1, p1

    .line 3
    .line 4
    check-cast v1, LU/d;

    .line 5
    .line 6
    move-object/from16 v6, p2

    .line 7
    .line 8
    check-cast v6, Lz0/n;

    .line 9
    .line 10
    move-object/from16 v2, p3

    .line 11
    .line 12
    check-cast v2, Ljava/lang/Number;

    .line 13
    .line 14
    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    .line 15
    .line 16
    .line 17
    move-result v2

    .line 18
    const-string v3, "$this$item"

    .line 19
    .line 20
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    and-int/lit8 v1, v2, 0x11

    .line 24
    .line 25
    const/16 v2, 0x10

    .line 26
    .line 27
    if-ne v1, v2, :cond_0

    .line 28
    .line 29
    invoke-interface {v6}, Lz0/n;->j()Z

    .line 30
    .line 31
    .line 32
    move-result v1

    .line 33
    if-nez v1, :cond_1

    .line 34
    .line 35
    :cond_0
    move-object/from16 v1, p0

    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_1
    invoke-interface {v6}, Lz0/n;->I()V

    .line 39
    .line 40
    .line 41
    goto/16 :goto_b

    .line 42
    .line 43
    :goto_0
    iget-object v1, v1, Lcom/apple/android/music/ui/modal/F;->a:Lcom/apple/android/music/ui/modal/K;

    .line 44
    .line 45
    const/4 v9, 0x0

    .line 46
    iget-object v2, v1, Lcom/apple/android/music/ui/modal/K;->d:Lcom/apple/android/music/ui/modal/Z;

    .line 47
    .line 48
    if-eqz v2, :cond_2

    .line 49
    .line 50
    iget-object v2, v2, Lcom/apple/android/music/ui/modal/Z;->c:Lcom/apple/android/music/ui/modal/c0;

    .line 51
    .line 52
    goto :goto_1

    .line 53
    :cond_2
    move-object v2, v9

    .line 54
    :goto_1
    const v3, -0x17d56c59

    .line 55
    .line 56
    .line 57
    invoke-interface {v6, v3}, Lz0/n;->P(I)V

    .line 58
    .line 59
    .line 60
    sget-object v10, LO0/i$a;->a:LO0/i$a;

    .line 61
    .line 62
    const/4 v11, 0x0

    .line 63
    if-nez v2, :cond_3

    .line 64
    .line 65
    goto :goto_2

    .line 66
    :cond_3
    sget-object v3, LRb/n;->c:Lz0/E1;

    .line 67
    .line 68
    invoke-interface {v6, v3}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 69
    .line 70
    .line 71
    move-result-object v3

    .line 72
    check-cast v3, Lbc/l;

    .line 73
    .line 74
    iget v3, v3, Lbc/l;->g:F

    .line 75
    .line 76
    invoke-static {v10, v3}, LS/f1;->f(LO0/i;F)LO0/i;

    .line 77
    .line 78
    .line 79
    move-result-object v3

    .line 80
    invoke-static {v3, v6}, LE1/M;->c(LO0/i;Lz0/n;)V

    .line 81
    .line 82
    .line 83
    invoke-static {v2, v6, v11}, Lcom/apple/android/music/ui/modal/b0;->a(Lcom/apple/android/music/ui/modal/c0;Lz0/n;I)V

    .line 84
    .line 85
    .line 86
    const/4 v2, 0x6

    .line 87
    int-to-float v2, v2

    .line 88
    invoke-static {v10, v2}, LS/f1;->f(LO0/i;F)LO0/i;

    .line 89
    .line 90
    .line 91
    move-result-object v2

    .line 92
    invoke-static {v2, v6}, LE1/M;->c(LO0/i;Lz0/n;)V

    .line 93
    .line 94
    .line 95
    sget-object v2, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 96
    .line 97
    :goto_2
    invoke-interface {v6}, Lz0/n;->J()V

    .line 98
    .line 99
    .line 100
    invoke-static {v10}, LBh/b;->g(LO0/i;)LO0/i;

    .line 101
    .line 102
    .line 103
    move-result-object v2

    .line 104
    sget v3, Lcom/apple/android/music/ui/modal/H;->k:F

    .line 105
    .line 106
    const/4 v4, 0x0

    .line 107
    const/4 v5, 0x2

    .line 108
    invoke-static {v2, v3, v4, v5}, LS/O0;->h(LO0/i;FFI)LO0/i;

    .line 109
    .line 110
    .line 111
    move-result-object v2

    .line 112
    sget-object v3, LS/e;->c:LS/e$l;

    .line 113
    .line 114
    sget-object v4, LO0/c$a;->m:LO0/e$a;

    .line 115
    .line 116
    invoke-static {v3, v4, v6, v11}, LS/x;->a(LS/e$m;LO0/e$a;Lz0/n;I)LS/z;

    .line 117
    .line 118
    .line 119
    move-result-object v3

    .line 120
    invoke-interface {v6}, Lz0/n;->m()J

    .line 121
    .line 122
    .line 123
    move-result-wide v4

    .line 124
    invoke-static {v4, v5}, Ljava/lang/Long;->hashCode(J)I

    .line 125
    .line 126
    .line 127
    move-result v4

    .line 128
    invoke-interface {v6}, Lz0/n;->q()Lz0/J0;

    .line 129
    .line 130
    .line 131
    move-result-object v5

    .line 132
    invoke-static {v2, v6}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 133
    .line 134
    .line 135
    move-result-object v2

    .line 136
    sget-object v7, Lo1/g;->I:Lo1/g$a;

    .line 137
    .line 138
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 139
    .line 140
    .line 141
    sget-object v7, Lo1/g$a;->b:Lo1/E$a;

    .line 142
    .line 143
    invoke-interface {v6}, Lz0/n;->k()Lz0/c;

    .line 144
    .line 145
    .line 146
    move-result-object v8

    .line 147
    if-eqz v8, :cond_f

    .line 148
    .line 149
    invoke-interface {v6}, Lz0/n;->G()V

    .line 150
    .line 151
    .line 152
    invoke-interface {v6}, Lz0/n;->g()Z

    .line 153
    .line 154
    .line 155
    move-result v8

    .line 156
    if-eqz v8, :cond_4

    .line 157
    .line 158
    invoke-interface {v6, v7}, Lz0/n;->H(Loi/a;)V

    .line 159
    .line 160
    .line 161
    goto :goto_3

    .line 162
    :cond_4
    invoke-interface {v6}, Lz0/n;->r()V

    .line 163
    .line 164
    .line 165
    :goto_3
    sget-object v7, Lo1/g$a;->f:Lo1/g$a$c;

    .line 166
    .line 167
    invoke-static {v3, v7, v6}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 168
    .line 169
    .line 170
    sget-object v3, Lo1/g$a;->e:Lo1/g$a$e;

    .line 171
    .line 172
    invoke-static {v5, v3, v6}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 173
    .line 174
    .line 175
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 176
    .line 177
    .line 178
    move-result-object v3

    .line 179
    sget-object v4, Lo1/g$a;->g:Lo1/g$a$b;

    .line 180
    .line 181
    invoke-static {v6, v3, v4}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 182
    .line 183
    .line 184
    sget-object v3, Lo1/g$a;->h:Lo1/g$a$a;

    .line 185
    .line 186
    invoke-static {v6, v3}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 187
    .line 188
    .line 189
    sget-object v3, Lo1/g$a;->d:Lo1/g$a$d;

    .line 190
    .line 191
    invoke-static {v2, v3, v6}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 192
    .line 193
    .line 194
    const v2, 0x6419a040

    .line 195
    .line 196
    .line 197
    invoke-interface {v6, v2}, Lz0/n;->P(I)V

    .line 198
    .line 199
    .line 200
    iget-object v2, v1, Lcom/apple/android/music/ui/modal/K;->a:Ljava/util/ArrayList;

    .line 201
    .line 202
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 203
    .line 204
    .line 205
    move-result-object v12

    .line 206
    move v2, v11

    .line 207
    :goto_4
    invoke-interface {v12}, Ljava/util/Iterator;->hasNext()Z

    .line 208
    .line 209
    .line 210
    move-result v3

    .line 211
    if-eqz v3, :cond_e

    .line 212
    .line 213
    invoke-interface {v12}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 214
    .line 215
    .line 216
    move-result-object v3

    .line 217
    add-int/lit8 v13, v2, 0x1

    .line 218
    .line 219
    if-ltz v2, :cond_d

    .line 220
    .line 221
    check-cast v3, Lcom/apple/android/music/ui/modal/Z;

    .line 222
    .line 223
    iget-object v2, v3, Lcom/apple/android/music/ui/modal/Z;->c:Lcom/apple/android/music/ui/modal/c0;

    .line 224
    .line 225
    const/high16 v2, 0x3f800000    # 1.0f

    .line 226
    .line 227
    invoke-static {v10, v2}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 228
    .line 229
    .line 230
    move-result-object v2

    .line 231
    sget v4, Lcom/apple/android/music/ui/modal/H;->m:F

    .line 232
    .line 233
    invoke-static {v2, v4}, LS/f1;->f(LO0/i;F)LO0/i;

    .line 234
    .line 235
    .line 236
    move-result-object v14

    .line 237
    iget v2, v1, Lcom/apple/android/music/ui/modal/K;->c:I

    .line 238
    .line 239
    iget v4, v3, Lcom/apple/android/music/ui/modal/Z;->e:I

    .line 240
    .line 241
    if-ne v4, v2, :cond_5

    .line 242
    .line 243
    move v15, v0

    .line 244
    goto :goto_5

    .line 245
    :cond_5
    move v15, v11

    .line 246
    :goto_5
    new-instance v5, Lw1/l;

    .line 247
    .line 248
    const/4 v7, 0x3

    .line 249
    invoke-direct {v5, v7}, Lw1/l;-><init>(I)V

    .line 250
    .line 251
    .line 252
    const v7, -0x20595ba4

    .line 253
    .line 254
    .line 255
    invoke-interface {v6, v7}, Lz0/n;->P(I)V

    .line 256
    .line 257
    .line 258
    invoke-interface {v6, v3}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 259
    .line 260
    .line 261
    move-result v7

    .line 262
    invoke-interface {v6}, Lz0/n;->A()Ljava/lang/Object;

    .line 263
    .line 264
    .line 265
    move-result-object v8

    .line 266
    if-nez v7, :cond_6

    .line 267
    .line 268
    sget-object v7, Lz0/n$a;->a:Lz0/n$a$a;

    .line 269
    .line 270
    if-ne v8, v7, :cond_7

    .line 271
    .line 272
    :cond_6
    new-instance v8, LI/q0;

    .line 273
    .line 274
    const/4 v7, 0x7

    .line 275
    invoke-direct {v8, v3, v7}, LI/q0;-><init>(Ljava/lang/Object;I)V

    .line 276
    .line 277
    .line 278
    invoke-interface {v6, v8}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 279
    .line 280
    .line 281
    :cond_7
    move-object/from16 v18, v8

    .line 282
    .line 283
    check-cast v18, Loi/a;

    .line 284
    .line 285
    invoke-interface {v6}, Lz0/n;->J()V

    .line 286
    .line 287
    .line 288
    const/16 v16, 0x0

    .line 289
    .line 290
    const/16 v19, 0xa

    .line 291
    .line 292
    move-object/from16 v17, v5

    .line 293
    .line 294
    invoke-static/range {v14 .. v19}, LZ/c;->b(LO0/i;ZZLw1/l;Loi/a;I)LO0/i;

    .line 295
    .line 296
    .line 297
    move-result-object v5

    .line 298
    sget-object v7, LO0/c$a;->k:LO0/e$b;

    .line 299
    .line 300
    sget-object v8, LS/e;->a:LS/e$k;

    .line 301
    .line 302
    sget v8, Lcom/apple/android/music/ui/modal/H;->l:F

    .line 303
    .line 304
    invoke-static {v8}, LS/e;->g(F)LS/e$j;

    .line 305
    .line 306
    .line 307
    move-result-object v8

    .line 308
    const/16 v14, 0x36

    .line 309
    .line 310
    invoke-static {v8, v7, v6, v14}, LS/Y0;->a(LS/e$e;LO0/e$b;Lz0/n;I)LS/a1;

    .line 311
    .line 312
    .line 313
    move-result-object v7

    .line 314
    invoke-interface {v6}, Lz0/n;->m()J

    .line 315
    .line 316
    .line 317
    move-result-wide v14

    .line 318
    invoke-static {v14, v15}, Ljava/lang/Long;->hashCode(J)I

    .line 319
    .line 320
    .line 321
    move-result v8

    .line 322
    invoke-interface {v6}, Lz0/n;->q()Lz0/J0;

    .line 323
    .line 324
    .line 325
    move-result-object v14

    .line 326
    invoke-static {v5, v6}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 327
    .line 328
    .line 329
    move-result-object v5

    .line 330
    sget-object v15, Lo1/g;->I:Lo1/g$a;

    .line 331
    .line 332
    invoke-virtual {v15}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 333
    .line 334
    .line 335
    sget-object v15, Lo1/g$a;->b:Lo1/E$a;

    .line 336
    .line 337
    invoke-interface {v6}, Lz0/n;->k()Lz0/c;

    .line 338
    .line 339
    .line 340
    move-result-object v16

    .line 341
    if-eqz v16, :cond_c

    .line 342
    .line 343
    invoke-interface {v6}, Lz0/n;->G()V

    .line 344
    .line 345
    .line 346
    invoke-interface {v6}, Lz0/n;->g()Z

    .line 347
    .line 348
    .line 349
    move-result v16

    .line 350
    if-eqz v16, :cond_8

    .line 351
    .line 352
    invoke-interface {v6, v15}, Lz0/n;->H(Loi/a;)V

    .line 353
    .line 354
    .line 355
    goto :goto_6

    .line 356
    :cond_8
    invoke-interface {v6}, Lz0/n;->r()V

    .line 357
    .line 358
    .line 359
    :goto_6
    sget-object v15, Lo1/g$a;->f:Lo1/g$a$c;

    .line 360
    .line 361
    invoke-static {v7, v15, v6}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 362
    .line 363
    .line 364
    sget-object v7, Lo1/g$a;->e:Lo1/g$a$e;

    .line 365
    .line 366
    invoke-static {v14, v7, v6}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 367
    .line 368
    .line 369
    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 370
    .line 371
    .line 372
    move-result-object v7

    .line 373
    sget-object v8, Lo1/g$a;->g:Lo1/g$a$b;

    .line 374
    .line 375
    invoke-static {v6, v7, v8}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 376
    .line 377
    .line 378
    sget-object v7, Lo1/g$a;->h:Lo1/g$a$a;

    .line 379
    .line 380
    invoke-static {v6, v7}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 381
    .line 382
    .line 383
    sget-object v7, Lo1/g$a;->d:Lo1/g$a$d;

    .line 384
    .line 385
    invoke-static {v5, v7, v6}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 386
    .line 387
    .line 388
    const v5, -0x75d8947d

    .line 389
    .line 390
    .line 391
    invoke-interface {v6, v5}, Lz0/n;->P(I)V

    .line 392
    .line 393
    .line 394
    iget-object v14, v3, Lcom/apple/android/music/ui/modal/Z;->c:Lcom/apple/android/music/ui/modal/c0;

    .line 395
    .line 396
    if-eqz v14, :cond_b

    .line 397
    .line 398
    if-ne v4, v2, :cond_9

    .line 399
    .line 400
    move v2, v0

    .line 401
    goto :goto_7

    .line 402
    :cond_9
    move v2, v11

    .line 403
    :goto_7
    new-instance v15, Lw0/x3;

    .line 404
    .line 405
    iget-object v3, v3, Lcom/apple/android/music/ui/modal/Z;->b:Lcom/apple/android/music/ui/modal/X;

    .line 406
    .line 407
    if-eqz v3, :cond_a

    .line 408
    .line 409
    iget-wide v3, v3, Lcom/apple/android/music/ui/modal/X;->e:J

    .line 410
    .line 411
    :goto_8
    move-wide/from16 v16, v3

    .line 412
    .line 413
    goto :goto_9

    .line 414
    :cond_a
    sget-wide v3, LV0/y;->f:J

    .line 415
    .line 416
    goto :goto_8

    .line 417
    :goto_9
    sget-object v3, LRb/n;->d:Lz0/E1;

    .line 418
    .line 419
    invoke-interface {v6, v3}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 420
    .line 421
    .line 422
    move-result-object v4

    .line 423
    check-cast v4, Lbc/a;

    .line 424
    .line 425
    iget-wide v4, v4, Lbc/a;->b:J

    .line 426
    .line 427
    invoke-interface {v6, v3}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 428
    .line 429
    .line 430
    move-result-object v7

    .line 431
    check-cast v7, Lbc/a;

    .line 432
    .line 433
    iget-wide v7, v7, Lbc/a;->b:J

    .line 434
    .line 435
    invoke-interface {v6, v3}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 436
    .line 437
    .line 438
    move-result-object v3

    .line 439
    check-cast v3, Lbc/a;

    .line 440
    .line 441
    move-object/from16 p0, v1

    .line 442
    .line 443
    iget-wide v0, v3, Lbc/a;->b:J

    .line 444
    .line 445
    move-wide/from16 v22, v0

    .line 446
    .line 447
    move-wide/from16 v18, v4

    .line 448
    .line 449
    move-wide/from16 v20, v7

    .line 450
    .line 451
    invoke-direct/range {v15 .. v23}, Lw0/x3;-><init>(JJJJ)V

    .line 452
    .line 453
    .line 454
    const/16 v7, 0x30

    .line 455
    .line 456
    const/16 v8, 0x2c

    .line 457
    .line 458
    const/4 v3, 0x0

    .line 459
    const/4 v4, 0x0

    .line 460
    move-object v5, v15

    .line 461
    invoke-static/range {v2 .. v8}, Lw0/z3;->a(ZLO0/i;ZLw0/x3;Lz0/n;II)V

    .line 462
    .line 463
    .line 464
    invoke-static {v14, v6, v11}, Lcom/apple/android/music/ui/modal/b0;->b(Lcom/apple/android/music/ui/modal/c0;Lz0/n;I)V

    .line 465
    .line 466
    .line 467
    goto :goto_a

    .line 468
    :cond_b
    move-object/from16 p0, v1

    .line 469
    .line 470
    :goto_a
    invoke-interface {v6}, Lz0/n;->J()V

    .line 471
    .line 472
    .line 473
    invoke-interface {v6}, Lz0/n;->u()V

    .line 474
    .line 475
    .line 476
    move-object/from16 v1, p0

    .line 477
    .line 478
    move v2, v13

    .line 479
    const/4 v0, 0x1

    .line 480
    goto/16 :goto_4

    .line 481
    .line 482
    :cond_c
    invoke-static {}, LNj/K;->g()V

    .line 483
    .line 484
    .line 485
    throw v9

    .line 486
    :cond_d
    invoke-static {}, Lbi/o;->z()V

    .line 487
    .line 488
    .line 489
    throw v9

    .line 490
    :cond_e
    invoke-interface {v6}, Lz0/n;->J()V

    .line 491
    .line 492
    .line 493
    invoke-interface {v6}, Lz0/n;->u()V

    .line 494
    .line 495
    .line 496
    :goto_b
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 497
    .line 498
    return-object v0

    .line 499
    :cond_f
    invoke-static {}, LNj/K;->g()V

    .line 500
    .line 501
    .line 502
    throw v9
.end method
