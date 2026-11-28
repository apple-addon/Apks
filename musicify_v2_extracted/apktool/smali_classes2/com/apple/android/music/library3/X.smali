.class public final Lcom/apple/android/music/library3/X;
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
.field public final synthetic a:LF7/c;

.field public final synthetic b:Lcom/apple/android/music/library2/a;

.field public final synthetic c:LI/A0;


# direct methods
.method public constructor <init>(LF7/c;LI/A0;Lcom/apple/android/music/library2/a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/library3/X;->a:LF7/c;

    .line 5
    .line 6
    iput-object p3, p0, Lcom/apple/android/music/library3/X;->b:Lcom/apple/android/music/library2/a;

    .line 7
    .line 8
    iput-object p2, p0, Lcom/apple/android/music/library3/X;->c:LI/A0;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 54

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
    move-object/from16 v9, p2

    .line 8
    .line 9
    check-cast v9, Lz0/n;

    .line 10
    .line 11
    move-object/from16 v2, p3

    .line 12
    .line 13
    check-cast v2, Ljava/lang/Number;

    .line 14
    .line 15
    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    .line 16
    .line 17
    .line 18
    move-result v2

    .line 19
    const-string v3, "$this$Card"

    .line 20
    .line 21
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    and-int/lit8 v1, v2, 0x11

    .line 25
    .line 26
    const/16 v2, 0x10

    .line 27
    .line 28
    if-ne v1, v2, :cond_1

    .line 29
    .line 30
    invoke-interface {v9}, Lz0/n;->j()Z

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
    invoke-interface {v9}, Lz0/n;->I()V

    .line 38
    .line 39
    .line 40
    goto/16 :goto_a

    .line 41
    .line 42
    :cond_1
    :goto_0
    sget-object v1, LO0/i$a;->a:LO0/i$a;

    .line 43
    .line 44
    const v12, 0x7f0705ab

    .line 45
    .line 46
    .line 47
    invoke-static {v9, v12}, LE1/M;->f(Lz0/n;I)F

    .line 48
    .line 49
    .line 50
    move-result v2

    .line 51
    const/4 v13, 0x0

    .line 52
    const/4 v3, 0x2

    .line 53
    invoke-static {v1, v2, v13, v3}, LS/O0;->h(LO0/i;FFI)LO0/i;

    .line 54
    .line 55
    .line 56
    move-result-object v2

    .line 57
    sget-object v14, LS/e;->c:LS/e$l;

    .line 58
    .line 59
    sget-object v15, LO0/c$a;->m:LO0/e$a;

    .line 60
    .line 61
    const/4 v3, 0x0

    .line 62
    invoke-static {v14, v15, v9, v3}, LS/x;->a(LS/e$m;LO0/e$a;Lz0/n;I)LS/z;

    .line 63
    .line 64
    .line 65
    move-result-object v4

    .line 66
    invoke-interface {v9}, Lz0/n;->m()J

    .line 67
    .line 68
    .line 69
    move-result-wide v5

    .line 70
    invoke-static {v5, v6}, Ljava/lang/Long;->hashCode(J)I

    .line 71
    .line 72
    .line 73
    move-result v5

    .line 74
    invoke-interface {v9}, Lz0/n;->q()Lz0/J0;

    .line 75
    .line 76
    .line 77
    move-result-object v6

    .line 78
    invoke-static {v2, v9}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 79
    .line 80
    .line 81
    move-result-object v2

    .line 82
    sget-object v7, Lo1/g;->I:Lo1/g$a;

    .line 83
    .line 84
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 85
    .line 86
    .line 87
    sget-object v7, Lo1/g$a;->b:Lo1/E$a;

    .line 88
    .line 89
    invoke-interface {v9}, Lz0/n;->k()Lz0/c;

    .line 90
    .line 91
    .line 92
    move-result-object v8

    .line 93
    const/4 v10, 0x0

    .line 94
    if-eqz v8, :cond_14

    .line 95
    .line 96
    invoke-interface {v9}, Lz0/n;->G()V

    .line 97
    .line 98
    .line 99
    invoke-interface {v9}, Lz0/n;->g()Z

    .line 100
    .line 101
    .line 102
    move-result v8

    .line 103
    if-eqz v8, :cond_2

    .line 104
    .line 105
    invoke-interface {v9, v7}, Lz0/n;->H(Loi/a;)V

    .line 106
    .line 107
    .line 108
    goto :goto_1

    .line 109
    :cond_2
    invoke-interface {v9}, Lz0/n;->r()V

    .line 110
    .line 111
    .line 112
    :goto_1
    sget-object v8, Lo1/g$a;->f:Lo1/g$a$c;

    .line 113
    .line 114
    invoke-static {v4, v8, v9}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 115
    .line 116
    .line 117
    sget-object v4, Lo1/g$a;->e:Lo1/g$a$e;

    .line 118
    .line 119
    invoke-static {v6, v4, v9}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 120
    .line 121
    .line 122
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 123
    .line 124
    .line 125
    move-result-object v5

    .line 126
    sget-object v6, Lo1/g$a;->g:Lo1/g$a$b;

    .line 127
    .line 128
    invoke-static {v9, v5, v6}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 129
    .line 130
    .line 131
    sget-object v5, Lo1/g$a;->h:Lo1/g$a$a;

    .line 132
    .line 133
    invoke-static {v9, v5}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 134
    .line 135
    .line 136
    sget-object v11, Lo1/g$a;->d:Lo1/g$a$d;

    .line 137
    .line 138
    invoke-static {v2, v11, v9}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 139
    .line 140
    .line 141
    const/4 v2, 0x3

    .line 142
    invoke-static {v1, v10, v2}, LS/f1;->v(LO0/i;LO0/e$b;I)LO0/i;

    .line 143
    .line 144
    .line 145
    move-result-object v13

    .line 146
    const/high16 v2, 0x3f800000    # 1.0f

    .line 147
    .line 148
    invoke-static {v13, v2}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 149
    .line 150
    .line 151
    move-result-object v13

    .line 152
    sget-object v10, LS/e;->a:LS/e$k;

    .line 153
    .line 154
    sget-object v12, LO0/c$a;->j:LO0/e$b;

    .line 155
    .line 156
    invoke-static {v10, v12, v9, v3}, LS/Y0;->a(LS/e$e;LO0/e$b;Lz0/n;I)LS/a1;

    .line 157
    .line 158
    .line 159
    move-result-object v10

    .line 160
    invoke-interface {v9}, Lz0/n;->m()J

    .line 161
    .line 162
    .line 163
    move-result-wide v17

    .line 164
    invoke-static/range {v17 .. v18}, Ljava/lang/Long;->hashCode(J)I

    .line 165
    .line 166
    .line 167
    move-result v12

    .line 168
    invoke-interface {v9}, Lz0/n;->q()Lz0/J0;

    .line 169
    .line 170
    .line 171
    move-result-object v3

    .line 172
    invoke-static {v13, v9}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 173
    .line 174
    .line 175
    move-result-object v13

    .line 176
    invoke-interface {v9}, Lz0/n;->k()Lz0/c;

    .line 177
    .line 178
    .line 179
    move-result-object v18

    .line 180
    if-eqz v18, :cond_13

    .line 181
    .line 182
    invoke-interface {v9}, Lz0/n;->G()V

    .line 183
    .line 184
    .line 185
    invoke-interface {v9}, Lz0/n;->g()Z

    .line 186
    .line 187
    .line 188
    move-result v18

    .line 189
    if-eqz v18, :cond_3

    .line 190
    .line 191
    invoke-interface {v9, v7}, Lz0/n;->H(Loi/a;)V

    .line 192
    .line 193
    .line 194
    goto :goto_2

    .line 195
    :cond_3
    invoke-interface {v9}, Lz0/n;->r()V

    .line 196
    .line 197
    .line 198
    :goto_2
    invoke-static {v10, v8, v9}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 199
    .line 200
    .line 201
    invoke-static {v3, v4, v9}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 202
    .line 203
    .line 204
    invoke-static {v12, v9, v6, v9, v5}, LF9/k;->e(ILz0/n;Lo1/g$a$b;Lz0/n;Lo1/g$a$a;)V

    .line 205
    .line 206
    .line 207
    invoke-static {v13, v11, v9}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 208
    .line 209
    .line 210
    float-to-double v12, v2

    .line 211
    const-wide/16 v18, 0x0

    .line 212
    .line 213
    cmpl-double v3, v12, v18

    .line 214
    .line 215
    if-lez v3, :cond_4

    .line 216
    .line 217
    goto :goto_3

    .line 218
    :cond_4
    const-string v3, "invalid weight; must be greater than zero"

    .line 219
    .line 220
    invoke-static {v3}, LT/a;->a(Ljava/lang/String;)V

    .line 221
    .line 222
    .line 223
    :goto_3
    new-instance v3, LS/x0;

    .line 224
    .line 225
    const/4 v12, 0x1

    .line 226
    invoke-direct {v3, v2, v12}, LS/x0;-><init>(FZ)V

    .line 227
    .line 228
    .line 229
    invoke-static {v3, v9}, LE1/M;->c(LO0/i;Lz0/n;)V

    .line 230
    .line 231
    .line 232
    const v3, 0x7f080637

    .line 233
    .line 234
    .line 235
    const/4 v10, 0x6

    .line 236
    invoke-static {v3, v9, v10}, Lu1/c;->a(ILz0/n;I)LZ0/c;

    .line 237
    .line 238
    .line 239
    move-result-object v3

    .line 240
    const v10, 0x7f0603f2

    .line 241
    .line 242
    .line 243
    move-object/from16 v18, v3

    .line 244
    .line 245
    invoke-static {v9, v10}, Lu1/a;->a(Lz0/n;I)J

    .line 246
    .line 247
    .line 248
    move-result-wide v2

    .line 249
    move-object v10, v8

    .line 250
    new-instance v8, LV0/r;

    .line 251
    .line 252
    const/4 v12, 0x5

    .line 253
    invoke-direct {v8, v2, v3, v12}, LV0/r;-><init>(JI)V

    .line 254
    .line 255
    .line 256
    const v12, 0x7f0705ab

    .line 257
    .line 258
    .line 259
    invoke-static {v9, v12}, LE1/M;->f(Lz0/n;I)F

    .line 260
    .line 261
    .line 262
    move-result v2

    .line 263
    invoke-static {v1, v2}, LS/O0;->f(LO0/i;F)LO0/i;

    .line 264
    .line 265
    .line 266
    move-result-object v2

    .line 267
    const/4 v3, 0x0

    .line 268
    const/4 v12, 0x3

    .line 269
    invoke-static {v2, v3, v12}, LS/f1;->w(LO0/i;LO0/e;I)LO0/i;

    .line 270
    .line 271
    .line 272
    move-result-object v20

    .line 273
    const v2, -0xfc7f203

    .line 274
    .line 275
    .line 276
    invoke-interface {v9, v2}, Lz0/n;->P(I)V

    .line 277
    .line 278
    .line 279
    iget-object v2, v0, Lcom/apple/android/music/library3/X;->a:LF7/c;

    .line 280
    .line 281
    invoke-interface {v9, v2}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 282
    .line 283
    .line 284
    move-result v21

    .line 285
    invoke-interface {v9}, Lz0/n;->A()Ljava/lang/Object;

    .line 286
    .line 287
    .line 288
    move-result-object v3

    .line 289
    sget-object v12, Lz0/n$a;->a:Lz0/n$a$a;

    .line 290
    .line 291
    if-nez v21, :cond_5

    .line 292
    .line 293
    if-ne v3, v12, :cond_6

    .line 294
    .line 295
    :cond_5
    new-instance v3, LF5/j;

    .line 296
    .line 297
    const/4 v13, 0x4

    .line 298
    invoke-direct {v3, v2, v13}, LF5/j;-><init>(Ljava/lang/Object;I)V

    .line 299
    .line 300
    .line 301
    invoke-interface {v9, v3}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 302
    .line 303
    .line 304
    :cond_6
    move-object/from16 v24, v3

    .line 305
    .line 306
    check-cast v24, Loi/a;

    .line 307
    .line 308
    invoke-interface {v9}, Lz0/n;->J()V

    .line 309
    .line 310
    .line 311
    const/16 v22, 0x0

    .line 312
    .line 313
    const/16 v25, 0xf

    .line 314
    .line 315
    const/16 v21, 0x0

    .line 316
    .line 317
    const/16 v23, 0x0

    .line 318
    .line 319
    invoke-static/range {v20 .. v25}, LK/U;->c(LO0/i;ZLjava/lang/String;Lw1/l;Loi/a;I)LO0/i;

    .line 320
    .line 321
    .line 322
    move-result-object v2

    .line 323
    move-object v3, v10

    .line 324
    const/16 v10, 0x38

    .line 325
    .line 326
    move-object v13, v11

    .line 327
    const/16 v11, 0x38

    .line 328
    .line 329
    move-object/from16 v20, v3

    .line 330
    .line 331
    const-string v3, ""

    .line 332
    .line 333
    move-object/from16 v21, v5

    .line 334
    .line 335
    const/4 v5, 0x0

    .line 336
    move-object/from16 v22, v6

    .line 337
    .line 338
    const/4 v6, 0x0

    .line 339
    move-object/from16 v23, v7

    .line 340
    .line 341
    const/4 v7, 0x0

    .line 342
    move-object/from16 v28, v4

    .line 343
    .line 344
    move-object/from16 p2, v12

    .line 345
    .line 346
    move-object/from16 v31, v13

    .line 347
    .line 348
    move-object/from16 v27, v20

    .line 349
    .line 350
    move-object/from16 v30, v21

    .line 351
    .line 352
    move-object/from16 v29, v22

    .line 353
    .line 354
    move-object/from16 v12, v23

    .line 355
    .line 356
    const/4 v0, 0x3

    .line 357
    const/4 v13, 0x0

    .line 358
    move-object v4, v2

    .line 359
    move-object/from16 v2, v18

    .line 360
    .line 361
    invoke-static/range {v2 .. v11}, LK/A0;->a(LZ0/c;Ljava/lang/String;LO0/i;LO0/c;Lm1/k;FLV0/r;Lz0/n;II)V

    .line 362
    .line 363
    .line 364
    invoke-interface {v9}, Lz0/n;->u()V

    .line 365
    .line 366
    .line 367
    invoke-static {v1, v13, v0}, LS/f1;->v(LO0/i;LO0/e$b;I)LO0/i;

    .line 368
    .line 369
    .line 370
    move-result-object v2

    .line 371
    const/high16 v3, 0x3f800000    # 1.0f

    .line 372
    .line 373
    invoke-static {v2, v3}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 374
    .line 375
    .line 376
    move-result-object v2

    .line 377
    const/4 v4, 0x0

    .line 378
    invoke-static {v14, v15, v9, v4}, LS/x;->a(LS/e$m;LO0/e$a;Lz0/n;I)LS/z;

    .line 379
    .line 380
    .line 381
    move-result-object v5

    .line 382
    invoke-interface {v9}, Lz0/n;->m()J

    .line 383
    .line 384
    .line 385
    move-result-wide v6

    .line 386
    invoke-static {v6, v7}, Ljava/lang/Long;->hashCode(J)I

    .line 387
    .line 388
    .line 389
    move-result v6

    .line 390
    invoke-interface {v9}, Lz0/n;->q()Lz0/J0;

    .line 391
    .line 392
    .line 393
    move-result-object v7

    .line 394
    invoke-static {v2, v9}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 395
    .line 396
    .line 397
    move-result-object v2

    .line 398
    invoke-interface {v9}, Lz0/n;->k()Lz0/c;

    .line 399
    .line 400
    .line 401
    move-result-object v8

    .line 402
    if-eqz v8, :cond_12

    .line 403
    .line 404
    invoke-interface {v9}, Lz0/n;->G()V

    .line 405
    .line 406
    .line 407
    invoke-interface {v9}, Lz0/n;->g()Z

    .line 408
    .line 409
    .line 410
    move-result v8

    .line 411
    if-eqz v8, :cond_7

    .line 412
    .line 413
    invoke-interface {v9, v12}, Lz0/n;->H(Loi/a;)V

    .line 414
    .line 415
    .line 416
    :goto_4
    move-object/from16 v8, v27

    .line 417
    .line 418
    goto :goto_5

    .line 419
    :cond_7
    invoke-interface {v9}, Lz0/n;->r()V

    .line 420
    .line 421
    .line 422
    goto :goto_4

    .line 423
    :goto_5
    invoke-static {v5, v8, v9}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 424
    .line 425
    .line 426
    move-object/from16 v5, v28

    .line 427
    .line 428
    invoke-static {v7, v5, v9}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 429
    .line 430
    .line 431
    move-object/from16 v7, v29

    .line 432
    .line 433
    move-object/from16 v10, v30

    .line 434
    .line 435
    invoke-static {v6, v9, v7, v9, v10}, LF9/k;->e(ILz0/n;Lo1/g$a$b;Lz0/n;Lo1/g$a$a;)V

    .line 436
    .line 437
    .line 438
    move-object/from16 v6, v31

    .line 439
    .line 440
    invoke-static {v2, v6, v9}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 441
    .line 442
    .line 443
    move-object/from16 v2, p0

    .line 444
    .line 445
    iget-object v11, v2, Lcom/apple/android/music/library3/X;->b:Lcom/apple/android/music/library2/a;

    .line 446
    .line 447
    iget-object v2, v11, Lcom/apple/android/music/library2/a;->a:Ljava/lang/String;

    .line 448
    .line 449
    sget-object v15, LO0/c$a;->n:LO0/e$a;

    .line 450
    .line 451
    move/from16 v32, v3

    .line 452
    .line 453
    new-instance v3, LS/e0;

    .line 454
    .line 455
    invoke-direct {v3, v15}, LS/e0;-><init>(LO0/e$a;)V

    .line 456
    .line 457
    .line 458
    move-object/from16 v31, v6

    .line 459
    .line 460
    sget-object v6, LRb/n;->e:Lz0/E1;

    .line 461
    .line 462
    invoke-interface {v9, v6}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 463
    .line 464
    .line 465
    move-result-object v17

    .line 466
    move-object/from16 v4, v17

    .line 467
    .line 468
    check-cast v4, Lbc/g;

    .line 469
    .line 470
    iget-object v4, v4, Lbc/g;->q:Lg8/a;

    .line 471
    .line 472
    invoke-virtual {v4, v9}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 473
    .line 474
    .line 475
    move-result-object v22

    .line 476
    sget-object v4, LRb/n;->d:Lz0/E1;

    .line 477
    .line 478
    invoke-interface {v9, v4}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 479
    .line 480
    .line 481
    move-result-object v4

    .line 482
    check-cast v4, Lbc/a;

    .line 483
    .line 484
    move-object/from16 p3, v14

    .line 485
    .line 486
    iget-wide v13, v4, Lbc/a;->z:J

    .line 487
    .line 488
    move-object/from16 v28, v5

    .line 489
    .line 490
    move-wide v4, v13

    .line 491
    new-instance v14, LK1/h;

    .line 492
    .line 493
    invoke-direct {v14, v0}, LK1/h;-><init>(I)V

    .line 494
    .line 495
    .line 496
    const/16 v25, 0x0

    .line 497
    .line 498
    const v26, 0x1fbf8

    .line 499
    .line 500
    .line 501
    move-object v13, v6

    .line 502
    move-object/from16 v29, v7

    .line 503
    .line 504
    const-wide/16 v6, 0x0

    .line 505
    .line 506
    move-object/from16 v20, v8

    .line 507
    .line 508
    const/4 v8, 0x0

    .line 509
    move-object/from16 v23, v9

    .line 510
    .line 511
    const/4 v9, 0x0

    .line 512
    move-object/from16 v30, v10

    .line 513
    .line 514
    const/4 v10, 0x0

    .line 515
    move-object/from16 v24, v11

    .line 516
    .line 517
    move-object/from16 v21, v12

    .line 518
    .line 519
    const-wide/16 v11, 0x0

    .line 520
    .line 521
    move-object/from16 v27, v13

    .line 522
    .line 523
    const/4 v13, 0x0

    .line 524
    move-object/from16 v34, v15

    .line 525
    .line 526
    const v33, 0x7f0705ab

    .line 527
    .line 528
    .line 529
    const-wide/16 v15, 0x0

    .line 530
    .line 531
    const/16 v35, 0x0

    .line 532
    .line 533
    const/16 v17, 0x0

    .line 534
    .line 535
    const/16 v36, 0x0

    .line 536
    .line 537
    const/16 v18, 0x0

    .line 538
    .line 539
    const/16 v37, 0x1

    .line 540
    .line 541
    const/16 v19, 0x0

    .line 542
    .line 543
    move-object/from16 v38, v20

    .line 544
    .line 545
    const/16 v20, 0x0

    .line 546
    .line 547
    move-object/from16 v39, v21

    .line 548
    .line 549
    const/16 v21, 0x0

    .line 550
    .line 551
    move-object/from16 v40, v24

    .line 552
    .line 553
    const/16 v24, 0x0

    .line 554
    .line 555
    move-object/from16 v48, p2

    .line 556
    .line 557
    move-object/from16 v41, p3

    .line 558
    .line 559
    move-object/from16 v50, v27

    .line 560
    .line 561
    move-object/from16 v44, v28

    .line 562
    .line 563
    move-object/from16 v45, v29

    .line 564
    .line 565
    move-object/from16 v46, v30

    .line 566
    .line 567
    move-object/from16 v47, v31

    .line 568
    .line 569
    move-object/from16 v49, v34

    .line 570
    .line 571
    move-object/from16 v43, v38

    .line 572
    .line 573
    move-object/from16 v42, v39

    .line 574
    .line 575
    move-object/from16 v0, v40

    .line 576
    .line 577
    const/16 p1, 0x0

    .line 578
    .line 579
    invoke-static/range {v2 .. v26}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 580
    .line 581
    .line 582
    move-object/from16 v9, v23

    .line 583
    .line 584
    const v2, -0xfc787ee

    .line 585
    .line 586
    .line 587
    invoke-interface {v9, v2}, Lz0/n;->P(I)V

    .line 588
    .line 589
    .line 590
    iget-object v2, v0, Lcom/apple/android/music/library2/a;->b:Ljava/lang/Float;

    .line 591
    .line 592
    if-eqz v2, :cond_c

    .line 593
    .line 594
    invoke-virtual {v2}, Ljava/lang/Float;->floatValue()F

    .line 595
    .line 596
    .line 597
    move-result v3

    .line 598
    cmpl-float v3, v3, p1

    .line 599
    .line 600
    const v4, 0x7f0603dc

    .line 601
    .line 602
    .line 603
    const v5, 0x7f06010f

    .line 604
    .line 605
    .line 606
    if-lez v3, :cond_b

    .line 607
    .line 608
    const v3, 0x16d77215

    .line 609
    .line 610
    .line 611
    invoke-interface {v9, v3}, Lz0/n;->P(I)V

    .line 612
    .line 613
    .line 614
    const v12, 0x7f0705ab

    .line 615
    .line 616
    .line 617
    invoke-static {v9, v12}, LE1/M;->f(Lz0/n;I)F

    .line 618
    .line 619
    .line 620
    move-result v3

    .line 621
    invoke-static {v1, v3}, LS/O0;->f(LO0/i;F)LO0/i;

    .line 622
    .line 623
    .line 624
    move-result-object v3

    .line 625
    const/high16 v13, 0x3f800000    # 1.0f

    .line 626
    .line 627
    invoke-static {v3, v13}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 628
    .line 629
    .line 630
    move-result-object v3

    .line 631
    sget-object v6, LRb/n;->f:Lz0/E1;

    .line 632
    .line 633
    invoke-interface {v9, v6}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 634
    .line 635
    .line 636
    move-result-object v6

    .line 637
    check-cast v6, Lbc/f;

    .line 638
    .line 639
    iget-object v6, v6, Lbc/f;->f:La0/g;

    .line 640
    .line 641
    invoke-static {v3, v6}, LKf/f;->f(LO0/i;LV0/f0;)LO0/i;

    .line 642
    .line 643
    .line 644
    move-result-object v3

    .line 645
    invoke-static {v9, v5}, Lu1/a;->a(Lz0/n;I)J

    .line 646
    .line 647
    .line 648
    move-result-wide v5

    .line 649
    move-wide v10, v5

    .line 650
    invoke-static {v9, v4}, Lu1/a;->a(Lz0/n;I)J

    .line 651
    .line 652
    .line 653
    move-result-wide v6

    .line 654
    const/4 v4, 0x0

    .line 655
    int-to-float v4, v4

    .line 656
    const v5, -0xfc73972

    .line 657
    .line 658
    .line 659
    invoke-interface {v9, v5}, Lz0/n;->P(I)V

    .line 660
    .line 661
    .line 662
    invoke-interface {v9, v2}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 663
    .line 664
    .line 665
    move-result v5

    .line 666
    invoke-interface {v9}, Lz0/n;->A()Ljava/lang/Object;

    .line 667
    .line 668
    .line 669
    move-result-object v8

    .line 670
    move-object/from16 v13, v48

    .line 671
    .line 672
    if-nez v5, :cond_8

    .line 673
    .line 674
    if-ne v8, v13, :cond_9

    .line 675
    .line 676
    :cond_8
    new-instance v8, LSb/w1;

    .line 677
    .line 678
    const/4 v5, 0x4

    .line 679
    invoke-direct {v8, v2, v5}, LSb/w1;-><init>(Ljava/lang/Object;I)V

    .line 680
    .line 681
    .line 682
    invoke-interface {v9, v8}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 683
    .line 684
    .line 685
    :cond_9
    move-object v2, v8

    .line 686
    check-cast v2, Loi/a;

    .line 687
    .line 688
    const v5, -0xfc72888

    .line 689
    .line 690
    .line 691
    invoke-static {v9, v5}, LA/b;->c(Lz0/n;I)Ljava/lang/Object;

    .line 692
    .line 693
    .line 694
    move-result-object v5

    .line 695
    if-ne v5, v13, :cond_a

    .line 696
    .line 697
    new-instance v5, LFj/q;

    .line 698
    .line 699
    const/4 v8, 0x2

    .line 700
    invoke-direct {v5, v8}, LFj/q;-><init>(I)V

    .line 701
    .line 702
    .line 703
    invoke-interface {v9, v5}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 704
    .line 705
    .line 706
    :cond_a
    check-cast v5, Loi/l;

    .line 707
    .line 708
    invoke-interface {v9}, Lz0/n;->J()V

    .line 709
    .line 710
    .line 711
    const/4 v8, 0x0

    .line 712
    const/high16 v12, 0x1b0000

    .line 713
    .line 714
    move-object/from16 v51, v9

    .line 715
    .line 716
    move v9, v4

    .line 717
    move-wide/from16 v52, v10

    .line 718
    .line 719
    move-object v10, v5

    .line 720
    move-object/from16 v11, v51

    .line 721
    .line 722
    move-wide/from16 v4, v52

    .line 723
    .line 724
    invoke-static/range {v2 .. v12}, Lw0/w3;->c(Loi/a;LO0/i;JJIFLoi/l;Lz0/n;I)V

    .line 725
    .line 726
    .line 727
    move-object v9, v11

    .line 728
    invoke-interface {v9}, Lz0/n;->J()V

    .line 729
    .line 730
    .line 731
    goto :goto_6

    .line 732
    :cond_b
    move-object/from16 v13, v48

    .line 733
    .line 734
    const v2, 0x16e3e010

    .line 735
    .line 736
    .line 737
    invoke-interface {v9, v2}, Lz0/n;->P(I)V

    .line 738
    .line 739
    .line 740
    const v12, 0x7f0705ab

    .line 741
    .line 742
    .line 743
    invoke-static {v9, v12}, LE1/M;->f(Lz0/n;I)F

    .line 744
    .line 745
    .line 746
    move-result v2

    .line 747
    invoke-static {v1, v2}, LS/O0;->f(LO0/i;F)LO0/i;

    .line 748
    .line 749
    .line 750
    move-result-object v2

    .line 751
    const/high16 v3, 0x3f800000    # 1.0f

    .line 752
    .line 753
    invoke-static {v2, v3}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 754
    .line 755
    .line 756
    move-result-object v2

    .line 757
    sget-object v3, LRb/n;->f:Lz0/E1;

    .line 758
    .line 759
    invoke-interface {v9, v3}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 760
    .line 761
    .line 762
    move-result-object v3

    .line 763
    check-cast v3, Lbc/f;

    .line 764
    .line 765
    iget-object v3, v3, Lbc/f;->f:La0/g;

    .line 766
    .line 767
    invoke-static {v2, v3}, LKf/f;->f(LO0/i;LV0/f0;)LO0/i;

    .line 768
    .line 769
    .line 770
    move-result-object v2

    .line 771
    invoke-static {v9, v5}, Lu1/a;->a(Lz0/n;I)J

    .line 772
    .line 773
    .line 774
    move-result-wide v5

    .line 775
    invoke-static {v9, v4}, Lu1/a;->a(Lz0/n;I)J

    .line 776
    .line 777
    .line 778
    move-result-wide v3

    .line 779
    const/4 v7, 0x0

    .line 780
    int-to-float v8, v7

    .line 781
    const/4 v7, 0x0

    .line 782
    const/16 v10, 0x6000

    .line 783
    .line 784
    const/16 v11, 0x8

    .line 785
    .line 786
    move-wide/from16 v51, v5

    .line 787
    .line 788
    move-wide v5, v3

    .line 789
    move-wide/from16 v3, v51

    .line 790
    .line 791
    invoke-static/range {v2 .. v11}, Lw0/w3;->d(LO0/i;JJIFLz0/n;II)V

    .line 792
    .line 793
    .line 794
    invoke-interface {v9}, Lz0/n;->J()V

    .line 795
    .line 796
    .line 797
    goto :goto_6

    .line 798
    :cond_c
    move-object/from16 v13, v48

    .line 799
    .line 800
    :goto_6
    invoke-interface {v9}, Lz0/n;->J()V

    .line 801
    .line 802
    .line 803
    const v2, -0xfc6bed6

    .line 804
    .line 805
    .line 806
    invoke-interface {v9, v2}, Lz0/n;->P(I)V

    .line 807
    .line 808
    .line 809
    iget-object v2, v0, Lcom/apple/android/music/library2/a;->c:Ljava/lang/String;

    .line 810
    .line 811
    if-eqz v2, :cond_11

    .line 812
    .line 813
    const/4 v3, 0x0

    .line 814
    const/4 v12, 0x3

    .line 815
    invoke-static {v1, v3, v12}, LS/f1;->v(LO0/i;LO0/e$b;I)LO0/i;

    .line 816
    .line 817
    .line 818
    move-result-object v0

    .line 819
    const/high16 v4, 0x3f800000    # 1.0f

    .line 820
    .line 821
    invoke-static {v0, v4}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 822
    .line 823
    .line 824
    move-result-object v0

    .line 825
    const v4, 0x7f0700e6

    .line 826
    .line 827
    .line 828
    invoke-static {v9, v4}, LE1/M;->f(Lz0/n;I)F

    .line 829
    .line 830
    .line 831
    move-result v4

    .line 832
    move/from16 v5, p1

    .line 833
    .line 834
    const/4 v6, 0x1

    .line 835
    invoke-static {v0, v5, v4, v6}, LS/O0;->h(LO0/i;FFI)LO0/i;

    .line 836
    .line 837
    .line 838
    move-result-object v0

    .line 839
    const/16 v4, 0x30

    .line 840
    .line 841
    move-object/from16 v5, v41

    .line 842
    .line 843
    move-object/from16 v6, v49

    .line 844
    .line 845
    invoke-static {v5, v6, v9, v4}, LS/x;->a(LS/e$m;LO0/e$a;Lz0/n;I)LS/z;

    .line 846
    .line 847
    .line 848
    move-result-object v4

    .line 849
    invoke-interface {v9}, Lz0/n;->m()J

    .line 850
    .line 851
    .line 852
    move-result-wide v5

    .line 853
    invoke-static {v5, v6}, Ljava/lang/Long;->hashCode(J)I

    .line 854
    .line 855
    .line 856
    move-result v5

    .line 857
    invoke-interface {v9}, Lz0/n;->q()Lz0/J0;

    .line 858
    .line 859
    .line 860
    move-result-object v6

    .line 861
    invoke-static {v0, v9}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 862
    .line 863
    .line 864
    move-result-object v0

    .line 865
    invoke-interface {v9}, Lz0/n;->k()Lz0/c;

    .line 866
    .line 867
    .line 868
    move-result-object v7

    .line 869
    if-eqz v7, :cond_10

    .line 870
    .line 871
    invoke-interface {v9}, Lz0/n;->G()V

    .line 872
    .line 873
    .line 874
    invoke-interface {v9}, Lz0/n;->g()Z

    .line 875
    .line 876
    .line 877
    move-result v7

    .line 878
    if-eqz v7, :cond_d

    .line 879
    .line 880
    move-object/from16 v12, v42

    .line 881
    .line 882
    invoke-interface {v9, v12}, Lz0/n;->H(Loi/a;)V

    .line 883
    .line 884
    .line 885
    :goto_7
    move-object/from16 v8, v43

    .line 886
    .line 887
    goto :goto_8

    .line 888
    :cond_d
    invoke-interface {v9}, Lz0/n;->r()V

    .line 889
    .line 890
    .line 891
    goto :goto_7

    .line 892
    :goto_8
    invoke-static {v4, v8, v9}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 893
    .line 894
    .line 895
    move-object/from16 v4, v44

    .line 896
    .line 897
    invoke-static {v6, v4, v9}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 898
    .line 899
    .line 900
    move-object/from16 v7, v45

    .line 901
    .line 902
    move-object/from16 v10, v46

    .line 903
    .line 904
    invoke-static {v5, v9, v7, v9, v10}, LF9/k;->e(ILz0/n;Lo1/g$a$b;Lz0/n;Lo1/g$a$a;)V

    .line 905
    .line 906
    .line 907
    move-object/from16 v6, v47

    .line 908
    .line 909
    invoke-static {v0, v6, v9}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 910
    .line 911
    .line 912
    const/4 v12, 0x3

    .line 913
    invoke-static {v1, v3, v12}, LS/f1;->w(LO0/i;LO0/e;I)LO0/i;

    .line 914
    .line 915
    .line 916
    move-result-object v14

    .line 917
    const v0, -0x727ebf4f

    .line 918
    .line 919
    .line 920
    invoke-interface {v9, v0}, Lz0/n;->P(I)V

    .line 921
    .line 922
    .line 923
    move-object/from16 v0, p0

    .line 924
    .line 925
    iget-object v0, v0, Lcom/apple/android/music/library3/X;->c:LI/A0;

    .line 926
    .line 927
    invoke-interface {v9, v0}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 928
    .line 929
    .line 930
    move-result v1

    .line 931
    invoke-interface {v9}, Lz0/n;->A()Ljava/lang/Object;

    .line 932
    .line 933
    .line 934
    move-result-object v3

    .line 935
    if-nez v1, :cond_e

    .line 936
    .line 937
    if-ne v3, v13, :cond_f

    .line 938
    .line 939
    :cond_e
    new-instance v3, LN5/Y;

    .line 940
    .line 941
    const/4 v1, 0x2

    .line 942
    invoke-direct {v3, v0, v1}, LN5/Y;-><init>(Ljava/lang/Object;I)V

    .line 943
    .line 944
    .line 945
    invoke-interface {v9, v3}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 946
    .line 947
    .line 948
    :cond_f
    move-object/from16 v18, v3

    .line 949
    .line 950
    check-cast v18, Loi/a;

    .line 951
    .line 952
    invoke-interface {v9}, Lz0/n;->J()V

    .line 953
    .line 954
    .line 955
    const/16 v16, 0x0

    .line 956
    .line 957
    const/16 v19, 0xf

    .line 958
    .line 959
    const/4 v15, 0x0

    .line 960
    const/16 v17, 0x0

    .line 961
    .line 962
    invoke-static/range {v14 .. v19}, LK/U;->c(LO0/i;ZLjava/lang/String;Lw1/l;Loi/a;I)LO0/i;

    .line 963
    .line 964
    .line 965
    move-result-object v3

    .line 966
    move-object/from16 v13, v50

    .line 967
    .line 968
    invoke-interface {v9, v13}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 969
    .line 970
    .line 971
    move-result-object v0

    .line 972
    check-cast v0, Lbc/g;

    .line 973
    .line 974
    iget-object v0, v0, Lbc/g;->n:Lg8/a;

    .line 975
    .line 976
    invoke-virtual {v0, v9}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 977
    .line 978
    .line 979
    move-result-object v22

    .line 980
    const v0, 0x7f060081

    .line 981
    .line 982
    .line 983
    invoke-static {v9, v0}, Lu1/a;->a(Lz0/n;I)J

    .line 984
    .line 985
    .line 986
    move-result-wide v4

    .line 987
    const/16 v25, 0x0

    .line 988
    .line 989
    const v26, 0x1fff8

    .line 990
    .line 991
    .line 992
    const-wide/16 v6, 0x0

    .line 993
    .line 994
    const/4 v8, 0x0

    .line 995
    move-object/from16 v23, v9

    .line 996
    .line 997
    const/4 v9, 0x0

    .line 998
    const/4 v10, 0x0

    .line 999
    const-wide/16 v11, 0x0

    .line 1000
    .line 1001
    const/4 v13, 0x0

    .line 1002
    const/4 v14, 0x0

    .line 1003
    const-wide/16 v15, 0x0

    .line 1004
    .line 1005
    const/16 v17, 0x0

    .line 1006
    .line 1007
    const/16 v18, 0x0

    .line 1008
    .line 1009
    const/16 v19, 0x0

    .line 1010
    .line 1011
    const/16 v20, 0x0

    .line 1012
    .line 1013
    const/16 v21, 0x0

    .line 1014
    .line 1015
    const/16 v24, 0x0

    .line 1016
    .line 1017
    invoke-static/range {v2 .. v26}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 1018
    .line 1019
    .line 1020
    move-object/from16 v9, v23

    .line 1021
    .line 1022
    invoke-interface {v9}, Lz0/n;->u()V

    .line 1023
    .line 1024
    .line 1025
    goto :goto_9

    .line 1026
    :cond_10
    invoke-static {}, LNj/K;->g()V

    .line 1027
    .line 1028
    .line 1029
    throw v3

    .line 1030
    :cond_11
    :goto_9
    invoke-interface {v9}, Lz0/n;->J()V

    .line 1031
    .line 1032
    .line 1033
    invoke-interface {v9}, Lz0/n;->u()V

    .line 1034
    .line 1035
    .line 1036
    invoke-interface {v9}, Lz0/n;->u()V

    .line 1037
    .line 1038
    .line 1039
    :goto_a
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 1040
    .line 1041
    return-object v0

    .line 1042
    :cond_12
    move-object v3, v13

    .line 1043
    invoke-static {}, LNj/K;->g()V

    .line 1044
    .line 1045
    .line 1046
    throw v3

    .line 1047
    :cond_13
    const/4 v3, 0x0

    .line 1048
    invoke-static {}, LNj/K;->g()V

    .line 1049
    .line 1050
    .line 1051
    throw v3

    .line 1052
    :cond_14
    move-object v3, v10

    .line 1053
    invoke-static {}, LNj/K;->g()V

    .line 1054
    .line 1055
    .line 1056
    throw v3
.end method
