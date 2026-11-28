.class public final Luc/E;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/q;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/q<",
        "Lg3/k;",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Landroid/graphics/Bitmap;

.field public final synthetic b:F

.field public final synthetic c:Landroid/content/Context;

.field public final synthetic d:Lmc/H;

.field public final synthetic e:Z

.field public final synthetic f:Z

.field public final synthetic g:Z

.field public final synthetic h:Lz0/t0;

.field public final synthetic j:Lz0/t0;

.field public final synthetic k:Ljava/util/ArrayList;


# direct methods
.method public constructor <init>(Landroid/graphics/Bitmap;FLandroid/content/Context;Lmc/H;ZZZLz0/t0;Lz0/t0;Ljava/util/ArrayList;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Luc/E;->a:Landroid/graphics/Bitmap;

    .line 5
    .line 6
    iput p2, p0, Luc/E;->b:F

    .line 7
    .line 8
    iput-object p3, p0, Luc/E;->c:Landroid/content/Context;

    .line 9
    .line 10
    iput-object p4, p0, Luc/E;->d:Lmc/H;

    .line 11
    .line 12
    iput-boolean p5, p0, Luc/E;->e:Z

    .line 13
    .line 14
    iput-boolean p6, p0, Luc/E;->f:Z

    .line 15
    .line 16
    iput-boolean p7, p0, Luc/E;->g:Z

    .line 17
    .line 18
    iput-object p8, p0, Luc/E;->h:Lz0/t0;

    .line 19
    .line 20
    iput-object p9, p0, Luc/E;->j:Lz0/t0;

    .line 21
    .line 22
    iput-object p10, p0, Luc/E;->k:Ljava/util/ArrayList;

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
    check-cast v1, Lg3/k;

    .line 6
    .line 7
    move-object/from16 v12, p2

    .line 8
    .line 9
    check-cast v12, Lz0/n;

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
    const-string v2, "$this$Column"

    .line 19
    .line 20
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    sget-object v15, LX2/j;->a:Lz0/E1;

    .line 24
    .line 25
    invoke-interface {v12, v15}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    check-cast v2, LO1/h;

    .line 30
    .line 31
    iget-wide v2, v2, LO1/h;->a:J

    .line 32
    .line 33
    invoke-static {v2, v3}, LO1/h;->c(J)F

    .line 34
    .line 35
    .line 36
    move-result v2

    .line 37
    sget v3, Loc/b;->V:F

    .line 38
    .line 39
    invoke-static {v2, v3}, LO1/f;->a(FF)I

    .line 40
    .line 41
    .line 42
    move-result v2

    .line 43
    sget-object v3, Lz0/n$a;->a:Lz0/n$a$a;

    .line 44
    .line 45
    iget-object v4, v0, Luc/E;->h:Lz0/t0;

    .line 46
    .line 47
    const/4 v5, 0x2

    .line 48
    const v6, 0x7f14022b

    .line 49
    .line 50
    .line 51
    const v7, 0x7f14022c

    .line 52
    .line 53
    .line 54
    const-string v8, "getString(...)"

    .line 55
    .line 56
    iget-object v9, v0, Luc/E;->c:Landroid/content/Context;

    .line 57
    .line 58
    iget-object v10, v0, Luc/E;->j:Lz0/t0;

    .line 59
    .line 60
    iget-object v11, v0, Luc/E;->d:Lmc/H;

    .line 61
    .line 62
    if-ltz v2, :cond_5

    .line 63
    .line 64
    const v2, -0x594be1cf

    .line 65
    .line 66
    .line 67
    invoke-interface {v12, v2}, Lz0/n;->P(I)V

    .line 68
    .line 69
    .line 70
    invoke-interface {v4}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 71
    .line 72
    .line 73
    move-result-object v2

    .line 74
    check-cast v2, Ljava/lang/Boolean;

    .line 75
    .line 76
    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 77
    .line 78
    .line 79
    move-result v2

    .line 80
    if-eqz v2, :cond_1

    .line 81
    .line 82
    const v2, -0x594af77e

    .line 83
    .line 84
    .line 85
    invoke-interface {v12, v2}, Lz0/n;->P(I)V

    .line 86
    .line 87
    .line 88
    invoke-interface {v10}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 89
    .line 90
    .line 91
    move-result-object v2

    .line 92
    check-cast v2, Lmc/O$d;

    .line 93
    .line 94
    iget-object v2, v2, Lmc/O$d;->a:Ljava/lang/String;

    .line 95
    .line 96
    invoke-interface {v10}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 97
    .line 98
    .line 99
    move-result-object v6

    .line 100
    check-cast v6, Lmc/O$d;

    .line 101
    .line 102
    iget-object v6, v6, Lmc/O$d;->b:Ljava/lang/String;

    .line 103
    .line 104
    const v11, 0x7f1401f9

    .line 105
    .line 106
    .line 107
    invoke-virtual {v9, v11}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 108
    .line 109
    .line 110
    move-result-object v11

    .line 111
    invoke-virtual {v9, v7}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 112
    .line 113
    .line 114
    move-result-object v7

    .line 115
    invoke-static {v7, v8}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 116
    .line 117
    .line 118
    sget-object v8, Lmc/O;->a:Lmc/O;

    .line 119
    .line 120
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 121
    .line 122
    .line 123
    invoke-static {v9}, Lmc/O;->g(Landroid/content/Context;)Landroid/content/Intent;

    .line 124
    .line 125
    .line 126
    move-result-object v8

    .line 127
    invoke-static {v8}, La3/n;->a(Landroid/content/Intent;)La3/m;

    .line 128
    .line 129
    .line 130
    move-result-object v9

    .line 131
    invoke-interface {v10}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 132
    .line 133
    .line 134
    move-result-object v8

    .line 135
    check-cast v8, Lmc/O$d;

    .line 136
    .line 137
    iget-boolean v8, v8, Lmc/O$d;->i:Z

    .line 138
    .line 139
    const v13, -0x5db7c113

    .line 140
    .line 141
    .line 142
    invoke-interface {v12, v13}, Lz0/n;->P(I)V

    .line 143
    .line 144
    .line 145
    invoke-interface {v12}, Lz0/n;->A()Ljava/lang/Object;

    .line 146
    .line 147
    .line 148
    move-result-object v13

    .line 149
    if-ne v13, v3, :cond_0

    .line 150
    .line 151
    new-instance v13, LQa/b;

    .line 152
    .line 153
    const/16 v3, 0x8

    .line 154
    .line 155
    invoke-direct {v13, v3}, LQa/b;-><init>(I)V

    .line 156
    .line 157
    .line 158
    invoke-interface {v12, v13}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 159
    .line 160
    .line 161
    :cond_0
    check-cast v13, Loi/a;

    .line 162
    .line 163
    invoke-interface {v12}, Lz0/n;->J()V

    .line 164
    .line 165
    .line 166
    invoke-static {v13, v12}, LE1/s;->c(Loi/a;Lz0/n;)LY2/e;

    .line 167
    .line 168
    .line 169
    move-result-object v3

    .line 170
    move-object v13, v10

    .line 171
    move v10, v8

    .line 172
    move-object v8, v7

    .line 173
    move-object v7, v11

    .line 174
    move-object v11, v3

    .line 175
    iget v3, v0, Luc/E;->b:F

    .line 176
    .line 177
    move-object v14, v4

    .line 178
    const v4, 0x7f08078a

    .line 179
    .line 180
    .line 181
    move/from16 v16, v5

    .line 182
    .line 183
    move-object v5, v2

    .line 184
    iget-object v2, v0, Luc/E;->a:Landroid/graphics/Bitmap;

    .line 185
    .line 186
    move-object/from16 v17, v13

    .line 187
    .line 188
    const/16 v13, 0x180

    .line 189
    .line 190
    move-object/from16 v18, v14

    .line 191
    .line 192
    const/4 v14, 0x0

    .line 193
    move/from16 p1, v16

    .line 194
    .line 195
    move-object/from16 v16, v1

    .line 196
    .line 197
    move/from16 v1, p1

    .line 198
    .line 199
    move-object/from16 p1, v18

    .line 200
    .line 201
    invoke-static/range {v2 .. v14}, Luc/G;->d(Landroid/graphics/Bitmap;FILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;La3/m;ZLY2/e;Lz0/n;II)V

    .line 202
    .line 203
    .line 204
    invoke-interface {v12}, Lz0/n;->J()V

    .line 205
    .line 206
    .line 207
    goto/16 :goto_0

    .line 208
    .line 209
    :cond_1
    move-object/from16 v16, v1

    .line 210
    .line 211
    move-object/from16 p1, v4

    .line 212
    .line 213
    move v1, v5

    .line 214
    move-object/from16 v17, v10

    .line 215
    .line 216
    if-eqz v11, :cond_4

    .line 217
    .line 218
    const v2, -0x593c415b

    .line 219
    .line 220
    .line 221
    invoke-interface {v12, v2}, Lz0/n;->P(I)V

    .line 222
    .line 223
    .line 224
    invoke-static {v11}, Lpc/I;->d(Lmc/a;)I

    .line 225
    .line 226
    .line 227
    move-result v4

    .line 228
    invoke-static {v11}, Luc/G;->i(Lmc/H;)Ljava/lang/String;

    .line 229
    .line 230
    .line 231
    move-result-object v5

    .line 232
    iget-object v2, v11, Lmc/H;->b:Ljava/lang/String;

    .line 233
    .line 234
    filled-new-array {v2}, [Ljava/lang/Object;

    .line 235
    .line 236
    .line 237
    move-result-object v2

    .line 238
    invoke-virtual {v9, v6, v2}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 239
    .line 240
    .line 241
    move-result-object v2

    .line 242
    invoke-static {v2, v8}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 243
    .line 244
    .line 245
    sget-object v6, Lmc/O;->a:Lmc/O;

    .line 246
    .line 247
    iget-object v7, v11, Lmc/H;->d:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 248
    .line 249
    invoke-static {v6, v7, v1}, Lmc/O;->f(Lmc/O;Lcom/apple/android/music/mediaapi/models/MediaEntity;I)Landroid/content/Intent;

    .line 250
    .line 251
    .line 252
    move-result-object v6

    .line 253
    invoke-static {v6}, La3/n;->a(Landroid/content/Intent;)La3/m;

    .line 254
    .line 255
    .line 256
    move-result-object v9

    .line 257
    const v6, -0x5db75200

    .line 258
    .line 259
    .line 260
    invoke-interface {v12, v6}, Lz0/n;->P(I)V

    .line 261
    .line 262
    .line 263
    invoke-interface {v12, v11}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 264
    .line 265
    .line 266
    move-result v6

    .line 267
    invoke-interface {v12}, Lz0/n;->A()Ljava/lang/Object;

    .line 268
    .line 269
    .line 270
    move-result-object v7

    .line 271
    if-nez v6, :cond_2

    .line 272
    .line 273
    if-ne v7, v3, :cond_3

    .line 274
    .line 275
    :cond_2
    new-instance v7, LSb/w1;

    .line 276
    .line 277
    const/16 v3, 0xd

    .line 278
    .line 279
    invoke-direct {v7, v11, v3}, LSb/w1;-><init>(Ljava/lang/Object;I)V

    .line 280
    .line 281
    .line 282
    invoke-interface {v12, v7}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 283
    .line 284
    .line 285
    :cond_3
    check-cast v7, Loi/a;

    .line 286
    .line 287
    invoke-interface {v12}, Lz0/n;->J()V

    .line 288
    .line 289
    .line 290
    invoke-static {v7, v12}, LE1/s;->c(Loi/a;Lz0/n;)LY2/e;

    .line 291
    .line 292
    .line 293
    move-result-object v3

    .line 294
    const/4 v7, 0x0

    .line 295
    const/4 v10, 0x0

    .line 296
    move-object v8, v2

    .line 297
    iget-object v2, v0, Luc/E;->a:Landroid/graphics/Bitmap;

    .line 298
    .line 299
    move-object v6, v3

    .line 300
    iget v3, v0, Luc/E;->b:F

    .line 301
    .line 302
    move-object v13, v6

    .line 303
    iget-object v6, v11, Lmc/H;->f:Ljava/lang/String;

    .line 304
    .line 305
    move-object v11, v13

    .line 306
    const/high16 v13, 0x6000000

    .line 307
    .line 308
    const/16 v14, 0x20

    .line 309
    .line 310
    invoke-static/range {v2 .. v14}, Luc/G;->d(Landroid/graphics/Bitmap;FILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;La3/m;ZLY2/e;Lz0/n;II)V

    .line 311
    .line 312
    .line 313
    invoke-interface {v12}, Lz0/n;->J()V

    .line 314
    .line 315
    .line 316
    goto :goto_0

    .line 317
    :cond_4
    const v2, -0x592f652e

    .line 318
    .line 319
    .line 320
    invoke-interface {v12, v2}, Lz0/n;->P(I)V

    .line 321
    .line 322
    .line 323
    invoke-interface {v12}, Lz0/n;->J()V

    .line 324
    .line 325
    .line 326
    :goto_0
    invoke-interface {v12}, Lz0/n;->J()V

    .line 327
    .line 328
    .line 329
    goto/16 :goto_2

    .line 330
    .line 331
    :cond_5
    move-object/from16 v16, v1

    .line 332
    .line 333
    move-object/from16 p1, v4

    .line 334
    .line 335
    move v1, v5

    .line 336
    move-object/from16 v17, v10

    .line 337
    .line 338
    const v2, -0x592e393b

    .line 339
    .line 340
    .line 341
    invoke-interface {v12, v2}, Lz0/n;->P(I)V

    .line 342
    .line 343
    .line 344
    invoke-interface/range {p1 .. p1}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 345
    .line 346
    .line 347
    move-result-object v2

    .line 348
    check-cast v2, Ljava/lang/Boolean;

    .line 349
    .line 350
    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 351
    .line 352
    .line 353
    move-result v2

    .line 354
    if-eqz v2, :cond_7

    .line 355
    .line 356
    const v2, -0x592d601c

    .line 357
    .line 358
    .line 359
    invoke-interface {v12, v2}, Lz0/n;->P(I)V

    .line 360
    .line 361
    .line 362
    invoke-interface/range {v17 .. v17}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 363
    .line 364
    .line 365
    move-result-object v2

    .line 366
    check-cast v2, Lmc/O$d;

    .line 367
    .line 368
    iget-object v4, v2, Lmc/O$d;->a:Ljava/lang/String;

    .line 369
    .line 370
    invoke-interface/range {v17 .. v17}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 371
    .line 372
    .line 373
    move-result-object v2

    .line 374
    check-cast v2, Lmc/O$d;

    .line 375
    .line 376
    iget-object v5, v2, Lmc/O$d;->b:Ljava/lang/String;

    .line 377
    .line 378
    invoke-virtual {v9, v7}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 379
    .line 380
    .line 381
    move-result-object v6

    .line 382
    invoke-static {v6, v8}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 383
    .line 384
    .line 385
    sget-object v2, Lmc/O;->a:Lmc/O;

    .line 386
    .line 387
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 388
    .line 389
    .line 390
    invoke-static {v9}, Lmc/O;->g(Landroid/content/Context;)Landroid/content/Intent;

    .line 391
    .line 392
    .line 393
    move-result-object v2

    .line 394
    invoke-static {v2}, La3/n;->a(Landroid/content/Intent;)La3/m;

    .line 395
    .line 396
    .line 397
    move-result-object v7

    .line 398
    invoke-interface/range {v17 .. v17}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 399
    .line 400
    .line 401
    move-result-object v2

    .line 402
    check-cast v2, Lmc/O$d;

    .line 403
    .line 404
    iget-boolean v8, v2, Lmc/O$d;->i:Z

    .line 405
    .line 406
    const v2, -0x5db6d594

    .line 407
    .line 408
    .line 409
    invoke-interface {v12, v2}, Lz0/n;->P(I)V

    .line 410
    .line 411
    .line 412
    invoke-interface {v12}, Lz0/n;->A()Ljava/lang/Object;

    .line 413
    .line 414
    .line 415
    move-result-object v2

    .line 416
    if-ne v2, v3, :cond_6

    .line 417
    .line 418
    new-instance v2, LSa/A;

    .line 419
    .line 420
    const/4 v3, 0x5

    .line 421
    invoke-direct {v2, v3}, LSa/A;-><init>(I)V

    .line 422
    .line 423
    .line 424
    invoke-interface {v12, v2}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 425
    .line 426
    .line 427
    :cond_6
    check-cast v2, Loi/a;

    .line 428
    .line 429
    invoke-interface {v12}, Lz0/n;->J()V

    .line 430
    .line 431
    .line 432
    invoke-static {v2, v12}, LE1/s;->c(Loi/a;Lz0/n;)LY2/e;

    .line 433
    .line 434
    .line 435
    move-result-object v9

    .line 436
    iget-object v2, v0, Luc/E;->a:Landroid/graphics/Bitmap;

    .line 437
    .line 438
    const v3, 0x7f08078a

    .line 439
    .line 440
    .line 441
    iget-boolean v10, v0, Luc/E;->e:Z

    .line 442
    .line 443
    move-object v11, v12

    .line 444
    const/16 v12, 0x1b0

    .line 445
    .line 446
    invoke-static/range {v2 .. v12}, Luc/G;->g(Landroid/graphics/Bitmap;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;La3/m;ZLY2/e;ZLz0/n;I)V

    .line 447
    .line 448
    .line 449
    move-object v12, v11

    .line 450
    invoke-interface {v12}, Lz0/n;->J()V

    .line 451
    .line 452
    .line 453
    goto :goto_1

    .line 454
    :cond_7
    if-eqz v11, :cond_a

    .line 455
    .line 456
    const v2, -0x591f23ac

    .line 457
    .line 458
    .line 459
    invoke-interface {v12, v2}, Lz0/n;->P(I)V

    .line 460
    .line 461
    .line 462
    invoke-static {v11}, Lpc/I;->d(Lmc/a;)I

    .line 463
    .line 464
    .line 465
    move-result v2

    .line 466
    invoke-static {v11}, Luc/G;->i(Lmc/H;)Ljava/lang/String;

    .line 467
    .line 468
    .line 469
    move-result-object v4

    .line 470
    iget-object v5, v11, Lmc/H;->b:Ljava/lang/String;

    .line 471
    .line 472
    filled-new-array {v5}, [Ljava/lang/Object;

    .line 473
    .line 474
    .line 475
    move-result-object v5

    .line 476
    invoke-virtual {v9, v6, v5}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 477
    .line 478
    .line 479
    move-result-object v6

    .line 480
    invoke-static {v6, v8}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 481
    .line 482
    .line 483
    sget-object v5, Lmc/O;->a:Lmc/O;

    .line 484
    .line 485
    iget-object v7, v11, Lmc/H;->d:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 486
    .line 487
    invoke-static {v5, v7, v1}, Lmc/O;->f(Lmc/O;Lcom/apple/android/music/mediaapi/models/MediaEntity;I)Landroid/content/Intent;

    .line 488
    .line 489
    .line 490
    move-result-object v5

    .line 491
    invoke-static {v5}, La3/n;->a(Landroid/content/Intent;)La3/m;

    .line 492
    .line 493
    .line 494
    move-result-object v7

    .line 495
    const v5, -0x5db66061

    .line 496
    .line 497
    .line 498
    invoke-interface {v12, v5}, Lz0/n;->P(I)V

    .line 499
    .line 500
    .line 501
    invoke-interface {v12, v11}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 502
    .line 503
    .line 504
    move-result v5

    .line 505
    invoke-interface {v12}, Lz0/n;->A()Ljava/lang/Object;

    .line 506
    .line 507
    .line 508
    move-result-object v8

    .line 509
    if-nez v5, :cond_8

    .line 510
    .line 511
    if-ne v8, v3, :cond_9

    .line 512
    .line 513
    :cond_8
    new-instance v8, LN5/Y;

    .line 514
    .line 515
    const/16 v3, 0xa

    .line 516
    .line 517
    invoke-direct {v8, v11, v3}, LN5/Y;-><init>(Ljava/lang/Object;I)V

    .line 518
    .line 519
    .line 520
    invoke-interface {v12, v8}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 521
    .line 522
    .line 523
    :cond_9
    check-cast v8, Loi/a;

    .line 524
    .line 525
    invoke-interface {v12}, Lz0/n;->J()V

    .line 526
    .line 527
    .line 528
    invoke-static {v8, v12}, LE1/s;->c(Loi/a;Lz0/n;)LY2/e;

    .line 529
    .line 530
    .line 531
    move-result-object v9

    .line 532
    iget-object v5, v11, Lmc/H;->f:Ljava/lang/String;

    .line 533
    .line 534
    const/4 v8, 0x0

    .line 535
    move v3, v2

    .line 536
    iget-object v2, v0, Luc/E;->a:Landroid/graphics/Bitmap;

    .line 537
    .line 538
    iget-boolean v10, v0, Luc/E;->e:Z

    .line 539
    .line 540
    move-object v11, v12

    .line 541
    const v12, 0xc00030

    .line 542
    .line 543
    .line 544
    invoke-static/range {v2 .. v12}, Luc/G;->g(Landroid/graphics/Bitmap;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;La3/m;ZLY2/e;ZLz0/n;I)V

    .line 545
    .line 546
    .line 547
    move-object v12, v11

    .line 548
    invoke-interface {v12}, Lz0/n;->J()V

    .line 549
    .line 550
    .line 551
    goto :goto_1

    .line 552
    :cond_a
    const v2, -0x59118f8e

    .line 553
    .line 554
    .line 555
    invoke-interface {v12, v2}, Lz0/n;->P(I)V

    .line 556
    .line 557
    .line 558
    invoke-interface {v12}, Lz0/n;->J()V

    .line 559
    .line 560
    .line 561
    :goto_1
    invoke-interface {v12}, Lz0/n;->J()V

    .line 562
    .line 563
    .line 564
    :goto_2
    const v2, -0x5db634a8

    .line 565
    .line 566
    .line 567
    invoke-interface {v12, v2}, Lz0/n;->P(I)V

    .line 568
    .line 569
    .line 570
    iget-boolean v2, v0, Luc/E;->f:Z

    .line 571
    .line 572
    const/4 v3, 0x1

    .line 573
    if-nez v2, :cond_b

    .line 574
    .line 575
    invoke-interface {v12, v15}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 576
    .line 577
    .line 578
    move-result-object v2

    .line 579
    check-cast v2, LO1/h;

    .line 580
    .line 581
    iget-wide v4, v2, LO1/h;->a:J

    .line 582
    .line 583
    invoke-static {v4, v5}, LO1/h;->b(J)F

    .line 584
    .line 585
    .line 586
    move-result v2

    .line 587
    sget v4, Loc/b;->W:F

    .line 588
    .line 589
    invoke-static {v2, v4}, LO1/f;->a(FF)I

    .line 590
    .line 591
    .line 592
    move-result v2

    .line 593
    if-lez v2, :cond_b

    .line 594
    .line 595
    move v2, v3

    .line 596
    goto :goto_3

    .line 597
    :cond_b
    const/4 v2, 0x0

    .line 598
    :goto_3
    invoke-interface {v12}, Lz0/n;->J()V

    .line 599
    .line 600
    .line 601
    if-eqz v2, :cond_c

    .line 602
    .line 603
    sget-object v2, LX2/s$a;->a:LX2/s$a;

    .line 604
    .line 605
    move-object/from16 v4, v16

    .line 606
    .line 607
    invoke-interface {v4, v2}, Lg3/k;->a(LX2/s;)LX2/s;

    .line 608
    .line 609
    .line 610
    move-result-object v2

    .line 611
    new-instance v4, LX2/a;

    .line 612
    .line 613
    const v5, 0x7f080366

    .line 614
    .line 615
    .line 616
    invoke-direct {v4, v5}, LX2/a;-><init>(I)V

    .line 617
    .line 618
    .line 619
    iget-boolean v5, v0, Luc/E;->g:Z

    .line 620
    .line 621
    invoke-static {v5, v12}, Lpc/l;->b(ZLz0/n;)LX2/f;

    .line 622
    .line 623
    .line 624
    move-result-object v5

    .line 625
    invoke-static {v2, v4, v5, v1}, LX2/c;->a(LX2/s;LX2/E;LX2/f;I)LX2/s;

    .line 626
    .line 627
    .line 628
    move-result-object v2

    .line 629
    new-instance v1, Luc/D;

    .line 630
    .line 631
    iget-object v0, v0, Luc/E;->k:Ljava/util/ArrayList;

    .line 632
    .line 633
    move-object/from16 v14, p1

    .line 634
    .line 635
    move-object/from16 v13, v17

    .line 636
    .line 637
    invoke-direct {v1, v0, v14, v13}, Luc/D;-><init>(Ljava/util/ArrayList;Lz0/t0;Lz0/t0;)V

    .line 638
    .line 639
    .line 640
    const v0, -0x3e5c2c82

    .line 641
    .line 642
    .line 643
    invoke-static {v0, v3, v1, v12}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 644
    .line 645
    .line 646
    move-result-object v5

    .line 647
    const/16 v7, 0xc00

    .line 648
    .line 649
    const/4 v8, 0x6

    .line 650
    const/4 v3, 0x0

    .line 651
    const/4 v4, 0x0

    .line 652
    move-object v6, v12

    .line 653
    invoke-static/range {v2 .. v8}, Lg3/j;->a(LX2/s;IILH0/h;Lz0/n;II)V

    .line 654
    .line 655
    .line 656
    :cond_c
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 657
    .line 658
    return-object v0
.end method
