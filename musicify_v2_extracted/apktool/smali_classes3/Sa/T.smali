.class public final synthetic LSa/T;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:I


# direct methods
.method public synthetic constructor <init>(I)V
    .locals 0

    .line 1
    iput p1, p0, LSa/T;->a:I

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 18

    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x2

    .line 3
    const/4 v2, 0x0

    .line 4
    move-object/from16 v3, p0

    .line 5
    .line 6
    iget v3, v3, LSa/T;->a:I

    .line 7
    .line 8
    packed-switch v3, :pswitch_data_0

    .line 9
    .line 10
    .line 11
    move-object/from16 v0, p1

    .line 12
    .line 13
    check-cast v0, Lw1/L;

    .line 14
    .line 15
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 16
    .line 17
    return-object v0

    .line 18
    :pswitch_0
    move-object/from16 v0, p1

    .line 19
    .line 20
    check-cast v0, Lo5/a;

    .line 21
    .line 22
    invoke-static {v0}, Lcom/apple/android/music/data/emoji/db/dao/EmojiRecentlyUsedDao_Impl;->f(Lo5/a;)J

    .line 23
    .line 24
    .line 25
    move-result-wide v0

    .line 26
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    return-object v0

    .line 31
    :pswitch_1
    move-object/from16 v0, p1

    .line 32
    .line 33
    check-cast v0, LH/q;

    .line 34
    .line 35
    const-string v1, "$this$AnimatedContent"

    .line 36
    .line 37
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    sget-object v0, LTa/j;->a:LH/N0;

    .line 41
    .line 42
    sget-object v1, LTa/j;->b:LH/P0;

    .line 43
    .line 44
    sget v2, LH/c;->b:I

    .line 45
    .line 46
    new-instance v2, LH/b0;

    .line 47
    .line 48
    invoke-direct {v2, v0, v1}, LH/b0;-><init>(LH/M0;LH/O0;)V

    .line 49
    .line 50
    .line 51
    return-object v2

    .line 52
    :pswitch_2
    move-object/from16 v0, p1

    .line 53
    .line 54
    check-cast v0, LY2/c;

    .line 55
    .line 56
    return-object v0

    .line 57
    :pswitch_3
    move-object/from16 v3, p1

    .line 58
    .line 59
    check-cast v3, LX2/k;

    .line 60
    .line 61
    instance-of v4, v3, LX2/o;

    .line 62
    .line 63
    if-eqz v4, :cond_0

    .line 64
    .line 65
    move-object v5, v3

    .line 66
    check-cast v5, LX2/o;

    .line 67
    .line 68
    new-instance v6, Lg3/n;

    .line 69
    .line 70
    invoke-direct {v6}, Lg3/n;-><init>()V

    .line 71
    .line 72
    .line 73
    iget-object v7, v6, LX2/p;->c:Ljava/util/ArrayList;

    .line 74
    .line 75
    iget-object v8, v5, LX2/p;->c:Ljava/util/ArrayList;

    .line 76
    .line 77
    invoke-static {v8, v7}, Lbi/s;->D(Ljava/lang/Iterable;Ljava/util/Collection;)V

    .line 78
    .line 79
    .line 80
    iget-object v7, v5, LX2/o;->d:Lg3/a;

    .line 81
    .line 82
    iput-object v7, v6, Lg3/n;->e:Lg3/a;

    .line 83
    .line 84
    invoke-interface {v5}, LX2/k;->a()LX2/s;

    .line 85
    .line 86
    .line 87
    move-result-object v7

    .line 88
    iput-object v7, v6, Lg3/n;->d:LX2/s;

    .line 89
    .line 90
    iget-object v7, v5, LX2/p;->c:Ljava/util/ArrayList;

    .line 91
    .line 92
    invoke-virtual {v7}, Ljava/util/ArrayList;->clear()V

    .line 93
    .line 94
    .line 95
    invoke-virtual {v7, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 96
    .line 97
    .line 98
    sget-object v6, Lg3/a;->e:Lg3/a;

    .line 99
    .line 100
    iput-object v6, v5, LX2/o;->d:Lg3/a;

    .line 101
    .line 102
    :cond_0
    if-nez v4, :cond_18

    .line 103
    .line 104
    instance-of v4, v3, LZ2/S;

    .line 105
    .line 106
    if-eqz v4, :cond_1

    .line 107
    .line 108
    goto/16 :goto_b

    .line 109
    .line 110
    :cond_1
    instance-of v4, v3, LX2/l;

    .line 111
    .line 112
    const/4 v5, 0x0

    .line 113
    sget-object v6, LX2/s$a;->a:LX2/s$a;

    .line 114
    .line 115
    if-eqz v4, :cond_5

    .line 116
    .line 117
    sget v7, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 118
    .line 119
    const/16 v8, 0x1e

    .line 120
    .line 121
    if-le v7, v8, :cond_5

    .line 122
    .line 123
    move-object v7, v3

    .line 124
    check-cast v7, LX2/l;

    .line 125
    .line 126
    iget-object v8, v7, LX2/l;->d:LX2/s;

    .line 127
    .line 128
    sget-object v9, LZ2/N0;->a:LZ2/N0;

    .line 129
    .line 130
    invoke-interface {v8, v9}, LX2/s;->a(Loi/l;)Z

    .line 131
    .line 132
    .line 133
    move-result v9

    .line 134
    if-eqz v9, :cond_2

    .line 135
    .line 136
    new-instance v9, Lkotlin/Pair;

    .line 137
    .line 138
    invoke-direct {v9, v5, v6}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 139
    .line 140
    .line 141
    sget-object v10, LZ2/O0;->a:LZ2/O0;

    .line 142
    .line 143
    invoke-interface {v8, v9, v10}, LX2/s;->b(Ljava/lang/Object;Loi/p;)Ljava/lang/Object;

    .line 144
    .line 145
    .line 146
    move-result-object v8

    .line 147
    check-cast v8, Lkotlin/Pair;

    .line 148
    .line 149
    goto :goto_0

    .line 150
    :cond_2
    new-instance v9, Lkotlin/Pair;

    .line 151
    .line 152
    invoke-direct {v9, v5, v8}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 153
    .line 154
    .line 155
    move-object v8, v9

    .line 156
    :goto_0
    invoke-virtual {v8}, Lkotlin/Pair;->component1()Ljava/lang/Object;

    .line 157
    .line 158
    .line 159
    move-result-object v9

    .line 160
    check-cast v9, LX2/d$b;

    .line 161
    .line 162
    invoke-virtual {v8}, Lkotlin/Pair;->component2()Ljava/lang/Object;

    .line 163
    .line 164
    .line 165
    move-result-object v8

    .line 166
    check-cast v8, LX2/s;

    .line 167
    .line 168
    if-eqz v9, :cond_3

    .line 169
    .line 170
    iput-object v8, v7, LX2/l;->d:LX2/s;

    .line 171
    .line 172
    :cond_3
    iget-object v8, v7, LX2/l;->d:LX2/s;

    .line 173
    .line 174
    sget-object v9, LZ2/P0;->a:LZ2/P0;

    .line 175
    .line 176
    invoke-interface {v8, v9}, LX2/s;->a(Loi/l;)Z

    .line 177
    .line 178
    .line 179
    move-result v9

    .line 180
    if-eqz v9, :cond_4

    .line 181
    .line 182
    new-instance v9, Lkotlin/Pair;

    .line 183
    .line 184
    invoke-direct {v9, v5, v6}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 185
    .line 186
    .line 187
    sget-object v10, LZ2/Q0;->a:LZ2/Q0;

    .line 188
    .line 189
    invoke-interface {v8, v9, v10}, LX2/s;->b(Ljava/lang/Object;Loi/p;)Ljava/lang/Object;

    .line 190
    .line 191
    .line 192
    move-result-object v8

    .line 193
    check-cast v8, Lkotlin/Pair;

    .line 194
    .line 195
    goto :goto_1

    .line 196
    :cond_4
    new-instance v9, Lkotlin/Pair;

    .line 197
    .line 198
    invoke-direct {v9, v5, v8}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 199
    .line 200
    .line 201
    move-object v8, v9

    .line 202
    :goto_1
    invoke-virtual {v8}, Lkotlin/Pair;->component1()Ljava/lang/Object;

    .line 203
    .line 204
    .line 205
    move-result-object v9

    .line 206
    check-cast v9, LX2/d$b;

    .line 207
    .line 208
    invoke-virtual {v8}, Lkotlin/Pair;->component2()Ljava/lang/Object;

    .line 209
    .line 210
    .line 211
    move-result-object v8

    .line 212
    check-cast v8, LX2/s;

    .line 213
    .line 214
    if-eqz v9, :cond_5

    .line 215
    .line 216
    iput-object v8, v7, LX2/l;->d:LX2/s;

    .line 217
    .line 218
    :cond_5
    invoke-interface {v3}, LX2/k;->a()LX2/s;

    .line 219
    .line 220
    .line 221
    move-result-object v7

    .line 222
    new-instance v8, LZ2/H0;

    .line 223
    .line 224
    invoke-direct {v8, v4, v3}, LZ2/H0;-><init>(ZLX2/k;)V

    .line 225
    .line 226
    .line 227
    invoke-interface {v7, v8}, LX2/s;->a(Loi/l;)Z

    .line 228
    .line 229
    .line 230
    move-result v7

    .line 231
    if-nez v7, :cond_6

    .line 232
    .line 233
    goto/16 :goto_b

    .line 234
    .line 235
    :cond_6
    new-instance v7, Ljava/util/ArrayList;

    .line 236
    .line 237
    invoke-direct {v7}, Ljava/util/ArrayList;-><init>()V

    .line 238
    .line 239
    .line 240
    new-instance v8, Ljava/util/ArrayList;

    .line 241
    .line 242
    invoke-direct {v8}, Ljava/util/ArrayList;-><init>()V

    .line 243
    .line 244
    .line 245
    invoke-interface {v3}, LX2/k;->a()LX2/s;

    .line 246
    .line 247
    .line 248
    move-result-object v9

    .line 249
    sget-object v10, LZ2/R0;->a:LZ2/R0;

    .line 250
    .line 251
    invoke-interface {v9, v10}, LX2/s;->a(Loi/l;)Z

    .line 252
    .line 253
    .line 254
    move-result v10

    .line 255
    if-eqz v10, :cond_7

    .line 256
    .line 257
    new-instance v10, Lkotlin/Pair;

    .line 258
    .line 259
    invoke-direct {v10, v5, v6}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 260
    .line 261
    .line 262
    sget-object v11, LZ2/S0;->a:LZ2/S0;

    .line 263
    .line 264
    invoke-interface {v9, v10, v11}, LX2/s;->b(Ljava/lang/Object;Loi/p;)Ljava/lang/Object;

    .line 265
    .line 266
    .line 267
    move-result-object v9

    .line 268
    check-cast v9, Lkotlin/Pair;

    .line 269
    .line 270
    goto :goto_2

    .line 271
    :cond_7
    new-instance v10, Lkotlin/Pair;

    .line 272
    .line 273
    invoke-direct {v10, v5, v9}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 274
    .line 275
    .line 276
    move-object v9, v10

    .line 277
    :goto_2
    invoke-virtual {v9}, Lkotlin/Pair;->component1()Ljava/lang/Object;

    .line 278
    .line 279
    .line 280
    move-result-object v10

    .line 281
    check-cast v10, LX2/d;

    .line 282
    .line 283
    invoke-virtual {v9}, Lkotlin/Pair;->component2()Ljava/lang/Object;

    .line 284
    .line 285
    .line 286
    move-result-object v9

    .line 287
    check-cast v9, LX2/s;

    .line 288
    .line 289
    if-eqz v10, :cond_e

    .line 290
    .line 291
    if-eqz v4, :cond_a

    .line 292
    .line 293
    new-instance v11, LX2/n;

    .line 294
    .line 295
    invoke-direct {v11}, LX2/n;-><init>()V

    .line 296
    .line 297
    .line 298
    invoke-static {v6}, Lg3/B;->b(LX2/s;)LX2/s;

    .line 299
    .line 300
    .line 301
    move-result-object v12

    .line 302
    iput-object v12, v11, LX2/n;->a:LX2/s;

    .line 303
    .line 304
    new-instance v12, LX2/a;

    .line 305
    .line 306
    const v13, 0x7f0804a8

    .line 307
    .line 308
    .line 309
    invoke-direct {v12, v13}, LX2/a;-><init>(I)V

    .line 310
    .line 311
    .line 312
    iput-object v12, v11, LX2/n;->b:LX2/E;

    .line 313
    .line 314
    instance-of v12, v10, LX2/d$a;

    .line 315
    .line 316
    if-eqz v12, :cond_8

    .line 317
    .line 318
    check-cast v10, LX2/d$a;

    .line 319
    .line 320
    goto :goto_3

    .line 321
    :cond_8
    move-object v10, v5

    .line 322
    :goto_3
    if-eqz v10, :cond_9

    .line 323
    .line 324
    iget-object v10, v10, LX2/d$a;->a:Lm3/d;

    .line 325
    .line 326
    new-instance v12, LZ2/m1;

    .line 327
    .line 328
    invoke-direct {v12, v10}, LZ2/m1;-><init>(Lm3/d;)V

    .line 329
    .line 330
    .line 331
    iput-object v12, v11, LX2/n;->c:LX2/g;

    .line 332
    .line 333
    :cond_9
    iput v1, v11, LX2/n;->e:I

    .line 334
    .line 335
    goto :goto_6

    .line 336
    :cond_a
    instance-of v11, v10, LX2/d$b;

    .line 337
    .line 338
    if-eqz v11, :cond_c

    .line 339
    .line 340
    new-instance v11, LX2/n;

    .line 341
    .line 342
    invoke-direct {v11}, LX2/n;-><init>()V

    .line 343
    .line 344
    .line 345
    invoke-static {v6}, Lg3/B;->b(LX2/s;)LX2/s;

    .line 346
    .line 347
    .line 348
    move-result-object v12

    .line 349
    iput-object v12, v11, LX2/n;->a:LX2/s;

    .line 350
    .line 351
    check-cast v10, LX2/d$b;

    .line 352
    .line 353
    iget-object v12, v10, LX2/d$b;->a:LX2/E;

    .line 354
    .line 355
    iput-object v12, v11, LX2/n;->b:LX2/E;

    .line 356
    .line 357
    iget v12, v10, LX2/d$b;->b:I

    .line 358
    .line 359
    iput v12, v11, LX2/n;->e:I

    .line 360
    .line 361
    iget-object v10, v10, LX2/d$b;->c:LX2/f;

    .line 362
    .line 363
    if-eqz v10, :cond_b

    .line 364
    .line 365
    iget-object v10, v10, LX2/f;->a:LX2/F;

    .line 366
    .line 367
    goto :goto_4

    .line 368
    :cond_b
    move-object v10, v5

    .line 369
    :goto_4
    iput-object v10, v11, LX2/n;->c:LX2/g;

    .line 370
    .line 371
    iput-object v5, v11, LX2/n;->d:Ljava/lang/Float;

    .line 372
    .line 373
    goto :goto_6

    .line 374
    :cond_c
    instance-of v11, v10, LX2/d$a;

    .line 375
    .line 376
    if-eqz v11, :cond_d

    .line 377
    .line 378
    invoke-virtual {v8, v10}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 379
    .line 380
    .line 381
    goto :goto_5

    .line 382
    :cond_d
    new-instance v0, Lai/n;

    .line 383
    .line 384
    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    .line 385
    .line 386
    .line 387
    throw v0

    .line 388
    :cond_e
    :goto_5
    move-object v11, v5

    .line 389
    :goto_6
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 390
    .line 391
    .line 392
    move-result-object v10

    .line 393
    new-instance v12, LZ2/I0;

    .line 394
    .line 395
    invoke-direct {v12, v2, v2}, LZ2/I0;-><init>(IB)V

    .line 396
    .line 397
    .line 398
    invoke-interface {v9, v10, v12}, LX2/s;->b(Ljava/lang/Object;Loi/p;)Ljava/lang/Object;

    .line 399
    .line 400
    .line 401
    move-result-object v2

    .line 402
    check-cast v2, Ljava/lang/Number;

    .line 403
    .line 404
    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    .line 405
    .line 406
    .line 407
    sget-object v2, LZ2/T0;->a:LZ2/T0;

    .line 408
    .line 409
    invoke-interface {v9, v2}, LX2/s;->a(Loi/l;)Z

    .line 410
    .line 411
    .line 412
    move-result v2

    .line 413
    if-eqz v2, :cond_f

    .line 414
    .line 415
    new-instance v2, Lkotlin/Pair;

    .line 416
    .line 417
    invoke-direct {v2, v5, v6}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 418
    .line 419
    .line 420
    sget-object v10, LZ2/U0;->a:LZ2/U0;

    .line 421
    .line 422
    invoke-interface {v9, v2, v10}, LX2/s;->b(Ljava/lang/Object;Loi/p;)Ljava/lang/Object;

    .line 423
    .line 424
    .line 425
    move-result-object v2

    .line 426
    check-cast v2, Lkotlin/Pair;

    .line 427
    .line 428
    goto :goto_7

    .line 429
    :cond_f
    new-instance v2, Lkotlin/Pair;

    .line 430
    .line 431
    invoke-direct {v2, v5, v9}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 432
    .line 433
    .line 434
    :goto_7
    invoke-virtual {v2}, Lkotlin/Pair;->component1()Ljava/lang/Object;

    .line 435
    .line 436
    .line 437
    move-result-object v9

    .line 438
    check-cast v9, LY2/b;

    .line 439
    .line 440
    invoke-virtual {v2}, Lkotlin/Pair;->component2()Ljava/lang/Object;

    .line 441
    .line 442
    .line 443
    move-result-object v2

    .line 444
    check-cast v2, LX2/s;

    .line 445
    .line 446
    invoke-virtual {v7, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 447
    .line 448
    .line 449
    if-eqz v9, :cond_11

    .line 450
    .line 451
    invoke-static {v3}, LZ2/M0;->b(LX2/k;)Z

    .line 452
    .line 453
    .line 454
    move-result v9

    .line 455
    if-nez v9, :cond_11

    .line 456
    .line 457
    if-eqz v4, :cond_10

    .line 458
    .line 459
    new-instance v9, LX2/a;

    .line 460
    .line 461
    const v10, 0x7f0804a9

    .line 462
    .line 463
    .line 464
    invoke-direct {v9, v10}, LX2/a;-><init>(I)V

    .line 465
    .line 466
    .line 467
    goto :goto_8

    .line 468
    :cond_10
    new-instance v9, LX2/a;

    .line 469
    .line 470
    const v10, 0x7f0804b4

    .line 471
    .line 472
    .line 473
    invoke-direct {v9, v10}, LX2/a;-><init>(I)V

    .line 474
    .line 475
    .line 476
    :goto_8
    new-instance v10, LX2/n;

    .line 477
    .line 478
    invoke-direct {v10}, LX2/n;-><init>()V

    .line 479
    .line 480
    .line 481
    invoke-static {v6}, Lg3/B;->b(LX2/s;)LX2/s;

    .line 482
    .line 483
    .line 484
    move-result-object v6

    .line 485
    iput-object v6, v10, LX2/n;->a:LX2/s;

    .line 486
    .line 487
    iput-object v9, v10, LX2/n;->b:LX2/E;

    .line 488
    .line 489
    goto :goto_9

    .line 490
    :cond_11
    move-object v10, v5

    .line 491
    :goto_9
    new-instance v6, LE7/b;

    .line 492
    .line 493
    invoke-direct {v6, v1}, LE7/b;-><init>(I)V

    .line 494
    .line 495
    .line 496
    invoke-interface {v2, v6}, LX2/s;->a(Loi/l;)Z

    .line 497
    .line 498
    .line 499
    move-result v1

    .line 500
    if-eqz v1, :cond_12

    .line 501
    .line 502
    new-instance v0, LZ2/V;

    .line 503
    .line 504
    const/4 v1, 0x3

    .line 505
    invoke-direct {v0, v5, v1}, LZ2/V;-><init>(LX2/s;I)V

    .line 506
    .line 507
    .line 508
    new-instance v1, LZ2/J0;

    .line 509
    .line 510
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 511
    .line 512
    .line 513
    invoke-interface {v2, v0, v1}, LX2/s;->b(Ljava/lang/Object;Loi/p;)Ljava/lang/Object;

    .line 514
    .line 515
    .line 516
    move-result-object v0

    .line 517
    check-cast v0, LZ2/V;

    .line 518
    .line 519
    goto :goto_a

    .line 520
    :cond_12
    new-instance v1, LZ2/V;

    .line 521
    .line 522
    invoke-direct {v1, v2, v0}, LZ2/V;-><init>(LX2/s;I)V

    .line 523
    .line 524
    .line 525
    move-object v0, v1

    .line 526
    :goto_a
    iget-object v1, v0, LZ2/V;->a:LX2/s;

    .line 527
    .line 528
    invoke-virtual {v7, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 529
    .line 530
    .line 531
    iget-object v0, v0, LZ2/V;->b:LX2/s;

    .line 532
    .line 533
    invoke-static {v0}, Lg3/B;->b(LX2/s;)LX2/s;

    .line 534
    .line 535
    .line 536
    move-result-object v0

    .line 537
    invoke-virtual {v8, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 538
    .line 539
    .line 540
    instance-of v0, v3, LX2/l;

    .line 541
    .line 542
    if-eqz v0, :cond_14

    .line 543
    .line 544
    check-cast v3, LX2/l;

    .line 545
    .line 546
    iget-boolean v0, v3, LX2/l;->e:Z

    .line 547
    .line 548
    new-instance v1, LZ2/U;

    .line 549
    .line 550
    invoke-direct {v1, v0}, LZ2/U;-><init>(Z)V

    .line 551
    .line 552
    .line 553
    invoke-virtual {v7, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 554
    .line 555
    .line 556
    new-instance v0, Ll3/a;

    .line 557
    .line 558
    invoke-direct {v0}, Ll3/a;-><init>()V

    .line 559
    .line 560
    .line 561
    iget-object v1, v3, LX2/l;->d:LX2/s;

    .line 562
    .line 563
    iput-object v1, v0, Ll3/a;->d:LX2/s;

    .line 564
    .line 565
    iget-object v2, v3, LX2/q;->a:Ljava/lang/String;

    .line 566
    .line 567
    iput-object v2, v0, LX2/q;->a:Ljava/lang/String;

    .line 568
    .line 569
    iget-object v2, v3, LX2/q;->b:Ll3/f;

    .line 570
    .line 571
    iput-object v2, v0, LX2/q;->b:Ll3/f;

    .line 572
    .line 573
    iget v2, v3, LX2/q;->c:I

    .line 574
    .line 575
    iput v2, v0, LX2/q;->c:I

    .line 576
    .line 577
    sget-object v2, LZ2/V0;->a:LZ2/V0;

    .line 578
    .line 579
    invoke-interface {v1, v5, v2}, LX2/s;->b(Ljava/lang/Object;Loi/p;)Ljava/lang/Object;

    .line 580
    .line 581
    .line 582
    move-result-object v1

    .line 583
    if-nez v1, :cond_13

    .line 584
    .line 585
    const/16 v1, 0x10

    .line 586
    .line 587
    int-to-float v1, v1

    .line 588
    const/16 v2, 0x8

    .line 589
    .line 590
    int-to-float v2, v2

    .line 591
    new-instance v12, Lg3/u;

    .line 592
    .line 593
    invoke-static {v1}, Lg3/t;->e(F)Lg3/s;

    .line 594
    .line 595
    .line 596
    move-result-object v13

    .line 597
    invoke-static {v2}, Lg3/t;->e(F)Lg3/s;

    .line 598
    .line 599
    .line 600
    move-result-object v14

    .line 601
    invoke-static {v1}, Lg3/t;->e(F)Lg3/s;

    .line 602
    .line 603
    .line 604
    move-result-object v15

    .line 605
    invoke-static {v2}, Lg3/t;->e(F)Lg3/s;

    .line 606
    .line 607
    .line 608
    move-result-object v16

    .line 609
    const/16 v17, 0x9

    .line 610
    .line 611
    invoke-direct/range {v12 .. v17}, Lg3/u;-><init>(Lg3/s;Lg3/s;Lg3/s;Lg3/s;I)V

    .line 612
    .line 613
    .line 614
    invoke-virtual {v8, v12}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 615
    .line 616
    .line 617
    :cond_13
    move-object v3, v0

    .line 618
    :cond_14
    new-instance v0, Lg3/n;

    .line 619
    .line 620
    invoke-direct {v0}, Lg3/n;-><init>()V

    .line 621
    .line 622
    .line 623
    invoke-static {v7}, LZ2/M0;->a(Ljava/util/ArrayList;)LX2/s;

    .line 624
    .line 625
    .line 626
    move-result-object v1

    .line 627
    iput-object v1, v0, Lg3/n;->d:LX2/s;

    .line 628
    .line 629
    invoke-static {v8}, LZ2/M0;->a(Ljava/util/ArrayList;)LX2/s;

    .line 630
    .line 631
    .line 632
    move-result-object v1

    .line 633
    invoke-interface {v3, v1}, LX2/k;->c(LX2/s;)V

    .line 634
    .line 635
    .line 636
    if-eqz v4, :cond_15

    .line 637
    .line 638
    sget-object v1, Lg3/a;->f:Lg3/a;

    .line 639
    .line 640
    iput-object v1, v0, Lg3/n;->e:Lg3/a;

    .line 641
    .line 642
    :cond_15
    iget-object v1, v0, LX2/p;->c:Ljava/util/ArrayList;

    .line 643
    .line 644
    if-eqz v11, :cond_16

    .line 645
    .line 646
    invoke-virtual {v1, v11}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 647
    .line 648
    .line 649
    :cond_16
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 650
    .line 651
    .line 652
    if-eqz v10, :cond_17

    .line 653
    .line 654
    invoke-virtual {v1, v10}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 655
    .line 656
    .line 657
    :cond_17
    move-object v3, v0

    .line 658
    :cond_18
    :goto_b
    return-object v3

    .line 659
    :pswitch_4
    move-object/from16 v0, p1

    .line 660
    .line 661
    check-cast v0, LV0/M;

    .line 662
    .line 663
    const-string v1, "$this$graphicsLayer"

    .line 664
    .line 665
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 666
    .line 667
    .line 668
    const v1, 0x3f7d70a4    # 0.99f

    .line 669
    .line 670
    .line 671
    invoke-interface {v0, v1}, LV0/M;->r(F)V

    .line 672
    .line 673
    .line 674
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 675
    .line 676
    return-object v0

    .line 677
    :pswitch_5
    move-object/from16 v1, p1

    .line 678
    .line 679
    check-cast v1, Lcom/apple/android/music/common/views/DancingProgressBar;

    .line 680
    .line 681
    const-string v3, "view"

    .line 682
    .line 683
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 684
    .line 685
    .line 686
    iput-boolean v2, v1, Lcom/apple/android/music/common/views/DancingProgressBar;->j:Z

    .line 687
    .line 688
    iget-object v1, v1, Lcom/apple/android/music/common/views/DancingProgressBar;->e:[Lcom/apple/android/music/common/views/DancingProgressBar$a;

    .line 689
    .line 690
    array-length v3, v1

    .line 691
    move v4, v2

    .line 692
    :goto_c
    if-ge v4, v3, :cond_1a

    .line 693
    .line 694
    aget-object v5, v1, v4

    .line 695
    .line 696
    iput-boolean v2, v5, Lcom/apple/android/music/common/views/DancingProgressBar$a;->c:Z

    .line 697
    .line 698
    iput-boolean v2, v5, Lcom/apple/android/music/common/views/DancingProgressBar$a;->b:Z

    .line 699
    .line 700
    iget-object v6, v5, Lcom/apple/android/music/common/views/DancingProgressBar$a;->e:Lcom/apple/android/music/common/views/DancingProgressBar;

    .line 701
    .line 702
    iget v6, v6, Lcom/apple/android/music/common/views/DancingProgressBar;->c:I

    .line 703
    .line 704
    iput v6, v5, Lcom/apple/android/music/common/views/DancingProgressBar$a;->a:I

    .line 705
    .line 706
    iget-object v5, v5, Lcom/apple/android/music/common/views/DancingProgressBar$a;->d:Landroid/animation/ValueAnimator;

    .line 707
    .line 708
    invoke-virtual {v5}, Landroid/animation/ValueAnimator;->isRunning()Z

    .line 709
    .line 710
    .line 711
    move-result v6

    .line 712
    if-eqz v6, :cond_19

    .line 713
    .line 714
    invoke-virtual {v5}, Landroid/animation/ValueAnimator;->cancel()V

    .line 715
    .line 716
    .line 717
    :cond_19
    add-int/2addr v4, v0

    .line 718
    goto :goto_c

    .line 719
    :cond_1a
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 720
    .line 721
    return-object v0

    .line 722
    :pswitch_6
    move-object/from16 v0, p1

    .line 723
    .line 724
    check-cast v0, Ljava/lang/Integer;

    .line 725
    .line 726
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 727
    .line 728
    .line 729
    move-result v0

    .line 730
    invoke-static {v0}, Lcom/apple/android/music/settings2/model/SettingsViewModel;->f(I)Lkotlin/Unit;

    .line 731
    .line 732
    .line 733
    move-result-object v0

    .line 734
    return-object v0

    .line 735
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
