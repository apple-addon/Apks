.class public final LZ2/x;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LZ2/x$a;
    }
.end annotation


# direct methods
.method public static final a(LZ2/o1;Landroid/widget/RemoteViews;LX2/s;LZ2/x0;)V
    .locals 23

    .line 1
    move-object/from16 v10, p0

    .line 2
    .line 3
    iget-object v4, v10, LZ2/o1;->a:Landroid/content/Context;

    .line 4
    .line 5
    new-instance v2, Lkotlin/jvm/internal/F;

    .line 6
    .line 7
    invoke-direct {v2}, Lkotlin/jvm/internal/F;-><init>()V

    .line 8
    .line 9
    .line 10
    new-instance v3, Lkotlin/jvm/internal/F;

    .line 11
    .line 12
    invoke-direct {v3}, Lkotlin/jvm/internal/F;-><init>()V

    .line 13
    .line 14
    .line 15
    new-instance v7, Lkotlin/jvm/internal/F;

    .line 16
    .line 17
    invoke-direct {v7}, Lkotlin/jvm/internal/F;-><init>()V

    .line 18
    .line 19
    .line 20
    new-instance v9, Lkotlin/jvm/internal/F;

    .line 21
    .line 22
    invoke-direct {v9}, Lkotlin/jvm/internal/F;-><init>()V

    .line 23
    .line 24
    .line 25
    new-instance v8, Lkotlin/jvm/internal/F;

    .line 26
    .line 27
    invoke-direct {v8}, Lkotlin/jvm/internal/F;-><init>()V

    .line 28
    .line 29
    .line 30
    sget-object v0, LX2/G;->Visible:LX2/G;

    .line 31
    .line 32
    iput-object v0, v8, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 33
    .line 34
    new-instance v1, Lkotlin/jvm/internal/F;

    .line 35
    .line 36
    invoke-direct {v1}, Lkotlin/jvm/internal/F;-><init>()V

    .line 37
    .line 38
    .line 39
    new-instance v12, Lkotlin/jvm/internal/F;

    .line 40
    .line 41
    invoke-direct {v12}, Lkotlin/jvm/internal/F;-><init>()V

    .line 42
    .line 43
    .line 44
    new-instance v11, Lkotlin/jvm/internal/F;

    .line 45
    .line 46
    invoke-direct {v11}, Lkotlin/jvm/internal/F;-><init>()V

    .line 47
    .line 48
    .line 49
    new-instance v13, Lkotlin/jvm/internal/F;

    .line 50
    .line 51
    invoke-direct {v13}, Lkotlin/jvm/internal/F;-><init>()V

    .line 52
    .line 53
    .line 54
    sget-object v15, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 55
    .line 56
    new-instance v0, LZ2/w;

    .line 57
    .line 58
    move-object/from16 v5, p1

    .line 59
    .line 60
    move-object/from16 v6, p3

    .line 61
    .line 62
    invoke-direct/range {v0 .. v13}, LZ2/w;-><init>(Lkotlin/jvm/internal/F;Lkotlin/jvm/internal/F;Lkotlin/jvm/internal/F;Landroid/content/Context;Landroid/widget/RemoteViews;LZ2/x0;Lkotlin/jvm/internal/F;Lkotlin/jvm/internal/F;Lkotlin/jvm/internal/F;LZ2/o1;Lkotlin/jvm/internal/F;Lkotlin/jvm/internal/F;Lkotlin/jvm/internal/F;)V

    .line 63
    .line 64
    .line 65
    move-object v14, v0

    .line 66
    move-object v0, v5

    .line 67
    move-object v5, v1

    .line 68
    move-object/from16 v1, p2

    .line 69
    .line 70
    invoke-interface {v1, v15, v14}, LX2/s;->b(Ljava/lang/Object;Loi/p;)Ljava/lang/Object;

    .line 71
    .line 72
    .line 73
    iget-object v1, v2, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 74
    .line 75
    check-cast v1, Lg3/E;

    .line 76
    .line 77
    iget-object v2, v3, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 78
    .line 79
    check-cast v2, Lg3/r;

    .line 80
    .line 81
    sget-object v3, LZ2/D0;->a:Ljava/lang/Object;

    .line 82
    .line 83
    iget-object v3, v10, LZ2/o1;->a:Landroid/content/Context;

    .line 84
    .line 85
    iget v15, v6, LZ2/x0;->b:I

    .line 86
    .line 87
    const/4 v14, -0x1

    .line 88
    move-object/from16 v16, v8

    .line 89
    .line 90
    iget v8, v6, LZ2/x0;->a:I

    .line 91
    .line 92
    if-ne v15, v14, :cond_2

    .line 93
    .line 94
    if-eqz v1, :cond_0

    .line 95
    .line 96
    invoke-static {v3, v0, v1, v8}, LZ2/x;->c(Landroid/content/Context;Landroid/widget/RemoteViews;Lg3/E;I)V

    .line 97
    .line 98
    .line 99
    :cond_0
    if-eqz v2, :cond_1

    .line 100
    .line 101
    invoke-static {v3, v0, v2, v8}, LZ2/x;->b(Landroid/content/Context;Landroid/widget/RemoteViews;Lg3/r;I)V

    .line 102
    .line 103
    .line 104
    :cond_1
    :goto_0
    move-object/from16 v20, v4

    .line 105
    .line 106
    move-object/from16 v18, v13

    .line 107
    .line 108
    goto/16 :goto_9

    .line 109
    .line 110
    :cond_2
    sget v14, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 111
    .line 112
    const/16 v15, 0x1f

    .line 113
    .line 114
    if-ge v14, v15, :cond_25

    .line 115
    .line 116
    if-eqz v1, :cond_3

    .line 117
    .line 118
    iget-object v1, v1, Lg3/E;->a:Lm3/b;

    .line 119
    .line 120
    goto :goto_1

    .line 121
    :cond_3
    const/4 v1, 0x0

    .line 122
    :goto_1
    if-eqz v2, :cond_4

    .line 123
    .line 124
    iget-object v2, v2, Lg3/r;->a:Lm3/b;

    .line 125
    .line 126
    goto :goto_2

    .line 127
    :cond_4
    const/4 v2, 0x0

    .line 128
    :goto_2
    invoke-static {v1}, LZ2/x;->d(Lm3/b;)Z

    .line 129
    .line 130
    .line 131
    move-result v14

    .line 132
    if-nez v14, :cond_5

    .line 133
    .line 134
    invoke-static {v2}, LZ2/x;->d(Lm3/b;)Z

    .line 135
    .line 136
    .line 137
    move-result v14

    .line 138
    if-nez v14, :cond_5

    .line 139
    .line 140
    goto :goto_0

    .line 141
    :cond_5
    instance-of v14, v1, Lm3/b$c;

    .line 142
    .line 143
    if-nez v14, :cond_7

    .line 144
    .line 145
    instance-of v14, v1, Lm3/b$b;

    .line 146
    .line 147
    if-eqz v14, :cond_6

    .line 148
    .line 149
    goto :goto_3

    .line 150
    :cond_6
    const/4 v14, 0x0

    .line 151
    goto :goto_4

    .line 152
    :cond_7
    :goto_3
    const/4 v14, 0x1

    .line 153
    :goto_4
    instance-of v15, v2, Lm3/b$c;

    .line 154
    .line 155
    if-nez v15, :cond_9

    .line 156
    .line 157
    instance-of v15, v2, Lm3/b$b;

    .line 158
    .line 159
    if-eqz v15, :cond_8

    .line 160
    .line 161
    goto :goto_5

    .line 162
    :cond_8
    const/4 v15, 0x0

    .line 163
    goto :goto_6

    .line 164
    :cond_9
    :goto_5
    const/4 v15, 0x1

    .line 165
    :goto_6
    if-eqz v14, :cond_a

    .line 166
    .line 167
    if-eqz v15, :cond_a

    .line 168
    .line 169
    const v14, 0x7f0d0734

    .line 170
    .line 171
    .line 172
    goto :goto_7

    .line 173
    :cond_a
    if-eqz v14, :cond_b

    .line 174
    .line 175
    const v14, 0x7f0d0735

    .line 176
    .line 177
    .line 178
    goto :goto_7

    .line 179
    :cond_b
    if-eqz v15, :cond_c

    .line 180
    .line 181
    const v14, 0x7f0d0736

    .line 182
    .line 183
    .line 184
    goto :goto_7

    .line 185
    :cond_c
    const v14, 0x7f0d0737

    .line 186
    .line 187
    .line 188
    :goto_7
    const v15, 0x7f0a09f5

    .line 189
    .line 190
    .line 191
    move-object/from16 v18, v13

    .line 192
    .line 193
    const/16 v13, 0x8

    .line 194
    .line 195
    invoke-static {v0, v10, v15, v14, v13}, LRe/M;->f(Landroid/widget/RemoteViews;LZ2/o1;III)I

    .line 196
    .line 197
    .line 198
    move-result v14

    .line 199
    instance-of v15, v1, Lm3/b$a;

    .line 200
    .line 201
    const-string v13, "setWidth"

    .line 202
    .line 203
    move-object/from16 v19, v3

    .line 204
    .line 205
    const-string v3, "<this>"

    .line 206
    .line 207
    if-eqz v15, :cond_d

    .line 208
    .line 209
    check-cast v1, Lm3/b$a;

    .line 210
    .line 211
    iget v1, v1, Lm3/b$a;->a:F

    .line 212
    .line 213
    invoke-virtual/range {v19 .. v19}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 214
    .line 215
    .line 216
    move-result-object v15

    .line 217
    invoke-virtual {v15}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 218
    .line 219
    .line 220
    move-result-object v15

    .line 221
    move-object/from16 v20, v4

    .line 222
    .line 223
    const/4 v4, 0x1

    .line 224
    invoke-static {v4, v1, v15}, Landroid/util/TypedValue;->applyDimension(IFLandroid/util/DisplayMetrics;)F

    .line 225
    .line 226
    .line 227
    move-result v1

    .line 228
    float-to-int v1, v1

    .line 229
    invoke-static {v0, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 230
    .line 231
    .line 232
    invoke-virtual {v0, v14, v13, v1}, Landroid/widget/RemoteViews;->setInt(ILjava/lang/String;I)V

    .line 233
    .line 234
    .line 235
    goto :goto_8

    .line 236
    :cond_d
    move-object/from16 v20, v4

    .line 237
    .line 238
    instance-of v4, v1, Lm3/b$d;

    .line 239
    .line 240
    if-eqz v4, :cond_e

    .line 241
    .line 242
    check-cast v1, Lm3/b$d;

    .line 243
    .line 244
    invoke-virtual/range {v19 .. v19}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 245
    .line 246
    .line 247
    move-result-object v4

    .line 248
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 249
    .line 250
    .line 251
    const/4 v1, 0x0

    .line 252
    invoke-virtual {v4, v1}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 253
    .line 254
    .line 255
    move-result v4

    .line 256
    invoke-static {v0, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 257
    .line 258
    .line 259
    invoke-virtual {v0, v14, v13, v4}, Landroid/widget/RemoteViews;->setInt(ILjava/lang/String;I)V

    .line 260
    .line 261
    .line 262
    goto :goto_8

    .line 263
    :cond_e
    sget-object v4, Lm3/b$b;->a:Lm3/b$b;

    .line 264
    .line 265
    invoke-static {v1, v4}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 266
    .line 267
    .line 268
    move-result v4

    .line 269
    if-nez v4, :cond_10

    .line 270
    .line 271
    sget-object v4, Lm3/b$c;->a:Lm3/b$c;

    .line 272
    .line 273
    invoke-static {v1, v4}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 274
    .line 275
    .line 276
    move-result v4

    .line 277
    if-nez v4, :cond_10

    .line 278
    .line 279
    sget-object v4, Lm3/b$e;->a:Lm3/b$e;

    .line 280
    .line 281
    invoke-static {v1, v4}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 282
    .line 283
    .line 284
    move-result v4

    .line 285
    if-nez v4, :cond_10

    .line 286
    .line 287
    if-nez v1, :cond_f

    .line 288
    .line 289
    goto :goto_8

    .line 290
    :cond_f
    new-instance v0, Lai/n;

    .line 291
    .line 292
    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    .line 293
    .line 294
    .line 295
    throw v0

    .line 296
    :cond_10
    :goto_8
    instance-of v1, v2, Lm3/b$a;

    .line 297
    .line 298
    const-string v4, "setHeight"

    .line 299
    .line 300
    if-eqz v1, :cond_11

    .line 301
    .line 302
    check-cast v2, Lm3/b$a;

    .line 303
    .line 304
    iget v1, v2, Lm3/b$a;->a:F

    .line 305
    .line 306
    invoke-virtual/range {v19 .. v19}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 307
    .line 308
    .line 309
    move-result-object v2

    .line 310
    invoke-virtual {v2}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 311
    .line 312
    .line 313
    move-result-object v2

    .line 314
    const/4 v13, 0x1

    .line 315
    invoke-static {v13, v1, v2}, Landroid/util/TypedValue;->applyDimension(IFLandroid/util/DisplayMetrics;)F

    .line 316
    .line 317
    .line 318
    move-result v1

    .line 319
    float-to-int v1, v1

    .line 320
    invoke-static {v0, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 321
    .line 322
    .line 323
    invoke-virtual {v0, v14, v4, v1}, Landroid/widget/RemoteViews;->setInt(ILjava/lang/String;I)V

    .line 324
    .line 325
    .line 326
    goto :goto_9

    .line 327
    :cond_11
    instance-of v1, v2, Lm3/b$d;

    .line 328
    .line 329
    if-eqz v1, :cond_12

    .line 330
    .line 331
    check-cast v2, Lm3/b$d;

    .line 332
    .line 333
    invoke-virtual/range {v19 .. v19}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 334
    .line 335
    .line 336
    move-result-object v1

    .line 337
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 338
    .line 339
    .line 340
    const/4 v2, 0x0

    .line 341
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 342
    .line 343
    .line 344
    move-result v1

    .line 345
    invoke-static {v0, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 346
    .line 347
    .line 348
    invoke-virtual {v0, v14, v4, v1}, Landroid/widget/RemoteViews;->setInt(ILjava/lang/String;I)V

    .line 349
    .line 350
    .line 351
    goto :goto_9

    .line 352
    :cond_12
    sget-object v1, Lm3/b$b;->a:Lm3/b$b;

    .line 353
    .line 354
    invoke-static {v2, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 355
    .line 356
    .line 357
    move-result v1

    .line 358
    if-nez v1, :cond_14

    .line 359
    .line 360
    sget-object v1, Lm3/b$c;->a:Lm3/b$c;

    .line 361
    .line 362
    invoke-static {v2, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 363
    .line 364
    .line 365
    move-result v1

    .line 366
    if-nez v1, :cond_14

    .line 367
    .line 368
    sget-object v1, Lm3/b$e;->a:Lm3/b$e;

    .line 369
    .line 370
    invoke-static {v2, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 371
    .line 372
    .line 373
    move-result v1

    .line 374
    if-nez v1, :cond_14

    .line 375
    .line 376
    if-nez v2, :cond_13

    .line 377
    .line 378
    goto :goto_9

    .line 379
    :cond_13
    new-instance v0, Lai/n;

    .line 380
    .line 381
    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    .line 382
    .line 383
    .line 384
    throw v0

    .line 385
    :cond_14
    :goto_9
    iget-object v1, v5, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 386
    .line 387
    check-cast v1, LY2/b;

    .line 388
    .line 389
    if-eqz v1, :cond_19

    .line 390
    .line 391
    iget-object v1, v1, LY2/b;->a:LY2/a;

    .line 392
    .line 393
    iget-object v2, v10, LZ2/o1;->m:Ljava/lang/Integer;

    .line 394
    .line 395
    if-eqz v2, :cond_15

    .line 396
    .line 397
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 398
    .line 399
    .line 400
    move-result v2

    .line 401
    goto :goto_a

    .line 402
    :cond_15
    move v2, v8

    .line 403
    :goto_a
    :try_start_0
    iget-boolean v3, v10, LZ2/o1;->f:Z

    .line 404
    .line 405
    if-eqz v3, :cond_17

    .line 406
    .line 407
    new-instance v3, LSa/T;

    .line 408
    .line 409
    const/4 v4, 0x4

    .line 410
    invoke-direct {v3, v4}, LSa/T;-><init>(I)V

    .line 411
    .line 412
    .line 413
    invoke-static {v1, v10, v2, v3}, Landroidx/glance/appwidget/action/a;->b(LY2/a;LZ2/o1;ILoi/l;)Landroid/content/Intent;

    .line 414
    .line 415
    .line 416
    move-result-object v3

    .line 417
    instance-of v4, v1, La3/f;

    .line 418
    .line 419
    if-eqz v4, :cond_16

    .line 420
    .line 421
    sget v4, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 422
    .line 423
    const/16 v15, 0x1f

    .line 424
    .line 425
    if-lt v4, v15, :cond_16

    .line 426
    .line 427
    invoke-static {v0, v2, v3}, La3/e;->b(Landroid/widget/RemoteViews;ILandroid/content/Intent;)V

    .line 428
    .line 429
    .line 430
    goto :goto_c

    .line 431
    :catchall_0
    const/4 v13, 0x4

    .line 432
    goto :goto_b

    .line 433
    :cond_16
    invoke-virtual {v0, v2, v3}, Landroid/widget/RemoteViews;->setOnClickFillInIntent(ILandroid/content/Intent;)V

    .line 434
    .line 435
    .line 436
    goto :goto_c

    .line 437
    :cond_17
    new-instance v3, LSa/T;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 438
    .line 439
    const/4 v13, 0x4

    .line 440
    :try_start_1
    invoke-direct {v3, v13}, LSa/T;-><init>(I)V

    .line 441
    .line 442
    .line 443
    const/high16 v4, 0x4000000

    .line 444
    .line 445
    invoke-static {v1, v10, v2, v3, v4}, Landroidx/glance/appwidget/action/a;->c(LY2/a;LZ2/o1;ILoi/l;I)Landroid/app/PendingIntent;

    .line 446
    .line 447
    .line 448
    move-result-object v3

    .line 449
    instance-of v4, v1, La3/f;

    .line 450
    .line 451
    if-eqz v4, :cond_18

    .line 452
    .line 453
    sget v4, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 454
    .line 455
    const/16 v15, 0x1f

    .line 456
    .line 457
    if-lt v4, v15, :cond_18

    .line 458
    .line 459
    invoke-static {v0, v2, v3}, La3/e;->a(Landroid/widget/RemoteViews;ILandroid/app/PendingIntent;)V

    .line 460
    .line 461
    .line 462
    goto :goto_d

    .line 463
    :cond_18
    invoke-virtual {v0, v2, v3}, Landroid/widget/RemoteViews;->setOnClickPendingIntent(ILandroid/app/PendingIntent;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 464
    .line 465
    .line 466
    goto :goto_d

    .line 467
    :catchall_1
    :goto_b
    invoke-static {v1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 468
    .line 469
    .line 470
    goto :goto_d

    .line 471
    :cond_19
    :goto_c
    const/4 v13, 0x4

    .line 472
    :goto_d
    iget-object v1, v9, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 473
    .line 474
    check-cast v1, Lm3/b;

    .line 475
    .line 476
    if-eqz v1, :cond_1a

    .line 477
    .line 478
    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 479
    .line 480
    const/16 v15, 0x1f

    .line 481
    .line 482
    if-lt v2, v15, :cond_1a

    .line 483
    .line 484
    invoke-static {v0, v8, v1}, LZ2/v;->a(Landroid/widget/RemoteViews;ILm3/b;)V

    .line 485
    .line 486
    .line 487
    :cond_1a
    iget-object v1, v7, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 488
    .line 489
    check-cast v1, Lg3/u;

    .line 490
    .line 491
    if-eqz v1, :cond_1d

    .line 492
    .line 493
    invoke-virtual/range {v20 .. v20}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 494
    .line 495
    .line 496
    move-result-object v2

    .line 497
    iget-object v3, v1, Lg3/u;->a:Lg3/s;

    .line 498
    .line 499
    iget v4, v3, Lg3/s;->a:F

    .line 500
    .line 501
    iget-object v3, v3, Lg3/s;->b:Ljava/util/List;

    .line 502
    .line 503
    invoke-static {v3, v2}, Lg3/t;->a(Ljava/util/List;Landroid/content/res/Resources;)F

    .line 504
    .line 505
    .line 506
    move-result v3

    .line 507
    add-float/2addr v3, v4

    .line 508
    iget-object v4, v1, Lg3/u;->b:Lg3/s;

    .line 509
    .line 510
    iget v5, v4, Lg3/s;->a:F

    .line 511
    .line 512
    iget-object v4, v4, Lg3/s;->b:Ljava/util/List;

    .line 513
    .line 514
    invoke-static {v4, v2}, Lg3/t;->a(Ljava/util/List;Landroid/content/res/Resources;)F

    .line 515
    .line 516
    .line 517
    move-result v4

    .line 518
    add-float/2addr v4, v5

    .line 519
    iget-object v5, v1, Lg3/u;->c:Lg3/s;

    .line 520
    .line 521
    iget v7, v5, Lg3/s;->a:F

    .line 522
    .line 523
    iget-object v5, v5, Lg3/s;->b:Ljava/util/List;

    .line 524
    .line 525
    invoke-static {v5, v2}, Lg3/t;->a(Ljava/util/List;Landroid/content/res/Resources;)F

    .line 526
    .line 527
    .line 528
    move-result v5

    .line 529
    add-float/2addr v5, v7

    .line 530
    iget-object v7, v1, Lg3/u;->d:Lg3/s;

    .line 531
    .line 532
    iget v9, v7, Lg3/s;->a:F

    .line 533
    .line 534
    iget-object v7, v7, Lg3/s;->b:Ljava/util/List;

    .line 535
    .line 536
    invoke-static {v7, v2}, Lg3/t;->a(Ljava/util/List;Landroid/content/res/Resources;)F

    .line 537
    .line 538
    .line 539
    move-result v7

    .line 540
    add-float/2addr v7, v9

    .line 541
    iget-object v9, v1, Lg3/u;->e:Lg3/s;

    .line 542
    .line 543
    iget v14, v9, Lg3/s;->a:F

    .line 544
    .line 545
    iget-object v9, v9, Lg3/s;->b:Ljava/util/List;

    .line 546
    .line 547
    invoke-static {v9, v2}, Lg3/t;->a(Ljava/util/List;Landroid/content/res/Resources;)F

    .line 548
    .line 549
    .line 550
    move-result v9

    .line 551
    add-float/2addr v9, v14

    .line 552
    iget-object v1, v1, Lg3/u;->f:Lg3/s;

    .line 553
    .line 554
    iget v14, v1, Lg3/s;->a:F

    .line 555
    .line 556
    iget-object v1, v1, Lg3/s;->b:Ljava/util/List;

    .line 557
    .line 558
    invoke-static {v1, v2}, Lg3/t;->a(Ljava/util/List;Landroid/content/res/Resources;)F

    .line 559
    .line 560
    .line 561
    move-result v1

    .line 562
    add-float/2addr v1, v14

    .line 563
    iget-boolean v2, v10, LZ2/o1;->c:Z

    .line 564
    .line 565
    if-eqz v2, :cond_1b

    .line 566
    .line 567
    move v10, v9

    .line 568
    goto :goto_e

    .line 569
    :cond_1b
    move v10, v4

    .line 570
    :goto_e
    add-float/2addr v3, v10

    .line 571
    if-eqz v2, :cond_1c

    .line 572
    .line 573
    goto :goto_f

    .line 574
    :cond_1c
    move v4, v9

    .line 575
    :goto_f
    add-float/2addr v7, v4

    .line 576
    invoke-virtual/range {v20 .. v20}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 577
    .line 578
    .line 579
    move-result-object v2

    .line 580
    invoke-virtual {v2}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 581
    .line 582
    .line 583
    move-result-object v2

    .line 584
    const/4 v4, 0x1

    .line 585
    invoke-static {v4, v3, v2}, Landroid/util/TypedValue;->applyDimension(IFLandroid/util/DisplayMetrics;)F

    .line 586
    .line 587
    .line 588
    move-result v3

    .line 589
    float-to-int v3, v3

    .line 590
    invoke-static {v4, v5, v2}, Landroid/util/TypedValue;->applyDimension(IFLandroid/util/DisplayMetrics;)F

    .line 591
    .line 592
    .line 593
    move-result v5

    .line 594
    float-to-int v5, v5

    .line 595
    invoke-static {v4, v7, v2}, Landroid/util/TypedValue;->applyDimension(IFLandroid/util/DisplayMetrics;)F

    .line 596
    .line 597
    .line 598
    move-result v7

    .line 599
    float-to-int v7, v7

    .line 600
    invoke-static {v4, v1, v2}, Landroid/util/TypedValue;->applyDimension(IFLandroid/util/DisplayMetrics;)F

    .line 601
    .line 602
    .line 603
    move-result v1

    .line 604
    float-to-int v1, v1

    .line 605
    iget v2, v6, LZ2/x0;->a:I

    .line 606
    .line 607
    move v4, v5

    .line 608
    move v5, v1

    .line 609
    move v1, v2

    .line 610
    move v2, v3

    .line 611
    move v3, v4

    .line 612
    move v4, v7

    .line 613
    invoke-virtual/range {v0 .. v5}, Landroid/widget/RemoteViews;->setViewPadding(IIIII)V

    .line 614
    .line 615
    .line 616
    :cond_1d
    iget-object v1, v11, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 617
    .line 618
    check-cast v1, LZ2/z;

    .line 619
    .line 620
    if-eqz v1, :cond_1e

    .line 621
    .line 622
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 623
    .line 624
    const/16 v15, 0x1f

    .line 625
    .line 626
    if-lt v1, v15, :cond_1e

    .line 627
    .line 628
    const-string v1, "setClipToOutline"

    .line 629
    .line 630
    const/4 v2, 0x0

    .line 631
    invoke-virtual {v0, v8, v1, v2}, Landroid/widget/RemoteViews;->setBoolean(ILjava/lang/String;Z)V

    .line 632
    .line 633
    .line 634
    goto :goto_10

    .line 635
    :cond_1e
    const/4 v2, 0x0

    .line 636
    :goto_10
    iget-object v1, v12, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 637
    .line 638
    check-cast v1, LZ2/U;

    .line 639
    .line 640
    if-eqz v1, :cond_1f

    .line 641
    .line 642
    const-string v3, "setEnabled"

    .line 643
    .line 644
    iget-boolean v1, v1, LZ2/U;->a:Z

    .line 645
    .line 646
    invoke-virtual {v0, v8, v3, v1}, Landroid/widget/RemoteViews;->setBoolean(ILjava/lang/String;Z)V

    .line 647
    .line 648
    .line 649
    :cond_1f
    move-object/from16 v1, v18

    .line 650
    .line 651
    iget-object v1, v1, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 652
    .line 653
    check-cast v1, Li3/b;

    .line 654
    .line 655
    if-eqz v1, :cond_21

    .line 656
    .line 657
    iget-object v1, v1, Li3/b;->a:Li3/a;

    .line 658
    .line 659
    sget-object v3, Li3/c;->a:LD1/b;

    .line 660
    .line 661
    iget-object v1, v1, Li3/a;->a:Ljava/util/LinkedHashMap;

    .line 662
    .line 663
    invoke-virtual {v1, v3}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 664
    .line 665
    .line 666
    move-result-object v1

    .line 667
    if-nez v1, :cond_20

    .line 668
    .line 669
    const/4 v15, 0x0

    .line 670
    goto :goto_11

    .line 671
    :cond_20
    move-object v15, v1

    .line 672
    :goto_11
    check-cast v15, Ljava/util/List;

    .line 673
    .line 674
    if-eqz v15, :cond_21

    .line 675
    .line 676
    move-object/from16 v17, v15

    .line 677
    .line 678
    check-cast v17, Ljava/lang/Iterable;

    .line 679
    .line 680
    const/16 v20, 0x0

    .line 681
    .line 682
    const/16 v21, 0x0

    .line 683
    .line 684
    const/16 v18, 0x0

    .line 685
    .line 686
    const/16 v19, 0x0

    .line 687
    .line 688
    const/16 v22, 0x3f

    .line 689
    .line 690
    invoke-static/range {v17 .. v22}, Lbi/v;->j0(Ljava/lang/Iterable;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Loi/l;I)Ljava/lang/String;

    .line 691
    .line 692
    .line 693
    move-result-object v1

    .line 694
    invoke-virtual {v0, v8, v1}, Landroid/widget/RemoteViews;->setContentDescription(ILjava/lang/CharSequence;)V

    .line 695
    .line 696
    .line 697
    :cond_21
    move-object/from16 v1, v16

    .line 698
    .line 699
    iget-object v1, v1, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 700
    .line 701
    check-cast v1, LX2/G;

    .line 702
    .line 703
    sget-object v3, LZ2/x$a;->a:[I

    .line 704
    .line 705
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 706
    .line 707
    .line 708
    move-result v1

    .line 709
    aget v1, v3, v1

    .line 710
    .line 711
    const/4 v4, 0x1

    .line 712
    if-eq v1, v4, :cond_24

    .line 713
    .line 714
    const/4 v2, 0x2

    .line 715
    if-eq v1, v2, :cond_23

    .line 716
    .line 717
    const/4 v2, 0x3

    .line 718
    if-ne v1, v2, :cond_22

    .line 719
    .line 720
    const/16 v14, 0x8

    .line 721
    .line 722
    goto :goto_12

    .line 723
    :cond_22
    new-instance v0, Lai/n;

    .line 724
    .line 725
    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    .line 726
    .line 727
    .line 728
    throw v0

    .line 729
    :cond_23
    move v14, v13

    .line 730
    goto :goto_12

    .line 731
    :cond_24
    move v14, v2

    .line 732
    :goto_12
    invoke-virtual {v0, v8, v14}, Landroid/widget/RemoteViews;->setViewVisibility(II)V

    .line 733
    .line 734
    .line 735
    return-void

    .line 736
    :cond_25
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 737
    .line 738
    const-string v1, "There is currently no valid use case where a complex view is used on Android S"

    .line 739
    .line 740
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 741
    .line 742
    .line 743
    throw v0
.end method

.method public static final b(Landroid/content/Context;Landroid/widget/RemoteViews;Lg3/r;I)V
    .locals 5

    .line 1
    const/4 v0, 0x2

    .line 2
    const/4 v1, 0x1

    .line 3
    const/4 v2, 0x0

    .line 4
    iget-object p2, p2, Lg3/r;->a:Lm3/b;

    .line 5
    .line 6
    sget v3, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 7
    .line 8
    const/16 v4, 0x1f

    .line 9
    .line 10
    if-ge v3, v4, :cond_1

    .line 11
    .line 12
    const/4 p1, 0x3

    .line 13
    new-array p1, p1, [Lm3/b;

    .line 14
    .line 15
    sget-object p3, Lm3/b$e;->a:Lm3/b$e;

    .line 16
    .line 17
    aput-object p3, p1, v2

    .line 18
    .line 19
    sget-object p3, Lm3/b$c;->a:Lm3/b$c;

    .line 20
    .line 21
    aput-object p3, p1, v1

    .line 22
    .line 23
    sget-object p3, Lm3/b$b;->a:Lm3/b$b;

    .line 24
    .line 25
    aput-object p3, p1, v0

    .line 26
    .line 27
    invoke-static {p1}, Lbi/o;->t([Ljava/lang/Object;)Ljava/util/List;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    invoke-static {p2, p0}, LZ2/D0;->e(Lm3/b;Landroid/content/Context;)Lm3/b;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    invoke-interface {p1, p0}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 36
    .line 37
    .line 38
    move-result p0

    .line 39
    if-eqz p0, :cond_0

    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 43
    .line 44
    new-instance p1, Ljava/lang/StringBuilder;

    .line 45
    .line 46
    const-string p3, "Using a height of "

    .line 47
    .line 48
    invoke-direct {p1, p3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 52
    .line 53
    .line 54
    const-string p2, " requires a complex layout before API 31"

    .line 55
    .line 56
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 57
    .line 58
    .line 59
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object p1

    .line 63
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 64
    .line 65
    .line 66
    throw p0

    .line 67
    :cond_1
    const/16 p0, 0x21

    .line 68
    .line 69
    if-ge v3, p0, :cond_2

    .line 70
    .line 71
    new-array p0, v0, [Lm3/b;

    .line 72
    .line 73
    sget-object v0, Lm3/b$e;->a:Lm3/b$e;

    .line 74
    .line 75
    aput-object v0, p0, v2

    .line 76
    .line 77
    sget-object v0, Lm3/b$b;->a:Lm3/b$b;

    .line 78
    .line 79
    aput-object v0, p0, v1

    .line 80
    .line 81
    invoke-static {p0}, Lbi/o;->t([Ljava/lang/Object;)Ljava/util/List;

    .line 82
    .line 83
    .line 84
    move-result-object p0

    .line 85
    invoke-interface {p0, p2}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 86
    .line 87
    .line 88
    move-result p0

    .line 89
    if-eqz p0, :cond_2

    .line 90
    .line 91
    :goto_0
    return-void

    .line 92
    :cond_2
    invoke-static {p1, p3, p2}, LZ2/v;->b(Landroid/widget/RemoteViews;ILm3/b;)V

    .line 93
    .line 94
    .line 95
    return-void
.end method

.method public static final c(Landroid/content/Context;Landroid/widget/RemoteViews;Lg3/E;I)V
    .locals 5

    .line 1
    const/4 v0, 0x2

    .line 2
    const/4 v1, 0x1

    .line 3
    const/4 v2, 0x0

    .line 4
    iget-object p2, p2, Lg3/E;->a:Lm3/b;

    .line 5
    .line 6
    sget v3, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 7
    .line 8
    const/16 v4, 0x1f

    .line 9
    .line 10
    if-ge v3, v4, :cond_1

    .line 11
    .line 12
    const/4 p1, 0x3

    .line 13
    new-array p1, p1, [Lm3/b;

    .line 14
    .line 15
    sget-object p3, Lm3/b$e;->a:Lm3/b$e;

    .line 16
    .line 17
    aput-object p3, p1, v2

    .line 18
    .line 19
    sget-object p3, Lm3/b$c;->a:Lm3/b$c;

    .line 20
    .line 21
    aput-object p3, p1, v1

    .line 22
    .line 23
    sget-object p3, Lm3/b$b;->a:Lm3/b$b;

    .line 24
    .line 25
    aput-object p3, p1, v0

    .line 26
    .line 27
    invoke-static {p1}, Lbi/o;->t([Ljava/lang/Object;)Ljava/util/List;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    invoke-static {p2, p0}, LZ2/D0;->e(Lm3/b;Landroid/content/Context;)Lm3/b;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    invoke-interface {p1, p0}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 36
    .line 37
    .line 38
    move-result p0

    .line 39
    if-eqz p0, :cond_0

    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 43
    .line 44
    new-instance p1, Ljava/lang/StringBuilder;

    .line 45
    .line 46
    const-string p3, "Using a width of "

    .line 47
    .line 48
    invoke-direct {p1, p3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 52
    .line 53
    .line 54
    const-string p2, " requires a complex layout before API 31"

    .line 55
    .line 56
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 57
    .line 58
    .line 59
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object p1

    .line 63
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 64
    .line 65
    .line 66
    throw p0

    .line 67
    :cond_1
    const/16 p0, 0x21

    .line 68
    .line 69
    if-ge v3, p0, :cond_2

    .line 70
    .line 71
    new-array p0, v0, [Lm3/b;

    .line 72
    .line 73
    sget-object v0, Lm3/b$e;->a:Lm3/b$e;

    .line 74
    .line 75
    aput-object v0, p0, v2

    .line 76
    .line 77
    sget-object v0, Lm3/b$b;->a:Lm3/b$b;

    .line 78
    .line 79
    aput-object v0, p0, v1

    .line 80
    .line 81
    invoke-static {p0}, Lbi/o;->t([Ljava/lang/Object;)Ljava/util/List;

    .line 82
    .line 83
    .line 84
    move-result-object p0

    .line 85
    invoke-interface {p0, p2}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 86
    .line 87
    .line 88
    move-result p0

    .line 89
    if-eqz p0, :cond_2

    .line 90
    .line 91
    :goto_0
    return-void

    .line 92
    :cond_2
    invoke-static {p1, p3, p2}, LZ2/v;->c(Landroid/widget/RemoteViews;ILm3/b;)V

    .line 93
    .line 94
    .line 95
    return-void
.end method

.method public static final d(Lm3/b;)Z
    .locals 1

    .line 1
    instance-of v0, p0, Lm3/b$a;

    .line 2
    .line 3
    if-nez v0, :cond_3

    .line 4
    .line 5
    instance-of v0, p0, Lm3/b$d;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    goto :goto_1

    .line 10
    :cond_0
    sget-object v0, Lm3/b$b;->a:Lm3/b$b;

    .line 11
    .line 12
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-nez v0, :cond_2

    .line 17
    .line 18
    sget-object v0, Lm3/b$c;->a:Lm3/b$c;

    .line 19
    .line 20
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    if-nez v0, :cond_2

    .line 25
    .line 26
    sget-object v0, Lm3/b$e;->a:Lm3/b$e;

    .line 27
    .line 28
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    if-nez v0, :cond_2

    .line 33
    .line 34
    if-nez p0, :cond_1

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_1
    new-instance p0, Lai/n;

    .line 38
    .line 39
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 40
    .line 41
    .line 42
    throw p0

    .line 43
    :cond_2
    :goto_0
    const/4 p0, 0x0

    .line 44
    return p0

    .line 45
    :cond_3
    :goto_1
    const/4 p0, 0x1

    .line 46
    return p0
.end method
