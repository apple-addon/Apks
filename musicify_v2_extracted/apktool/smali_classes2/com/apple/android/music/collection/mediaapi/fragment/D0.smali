.class public final Lcom/apple/android/music/collection/mediaapi/fragment/D0;
.super Lkotlin/jvm/internal/n;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, Lcom/apple/android/music/collection/mediaapi/fragment/D0;->a:I

    .line 2
    .line 3
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/D0;->b:Ljava/lang/Object;

    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/n;-><init>(I)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 32

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v1, v0, Lcom/apple/android/music/collection/mediaapi/fragment/D0;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iget v0, v0, Lcom/apple/android/music/collection/mediaapi/fragment/D0;->a:I

    .line 6
    .line 7
    packed-switch v0, :pswitch_data_0

    .line 8
    .line 9
    .line 10
    check-cast v1, Lxk/f;

    .line 11
    .line 12
    iget-object v0, v1, Lxk/f;->b:Ljava/lang/ClassLoader;

    .line 13
    .line 14
    const-string v2, ""

    .line 15
    .line 16
    invoke-virtual {v0, v2}, Ljava/lang/ClassLoader;->getResources(Ljava/lang/String;)Ljava/util/Enumeration;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    const-string v3, "getResources(...)"

    .line 21
    .line 22
    invoke-static {v2, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    invoke-static {v2}, Ljava/util/Collections;->list(Ljava/util/Enumeration;)Ljava/util/ArrayList;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    const-string v4, "list(...)"

    .line 30
    .line 31
    invoke-static {v2, v4}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    new-instance v5, Ljava/util/ArrayList;

    .line 35
    .line 36
    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    .line 37
    .line 38
    .line 39
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 40
    .line 41
    .line 42
    move-result-object v2

    .line 43
    :cond_0
    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 44
    .line 45
    .line 46
    move-result v6

    .line 47
    iget-object v7, v1, Lxk/f;->c:Lwk/l;

    .line 48
    .line 49
    if-eqz v6, :cond_2

    .line 50
    .line 51
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 52
    .line 53
    .line 54
    move-result-object v6

    .line 55
    check-cast v6, Ljava/net/URL;

    .line 56
    .line 57
    invoke-static {v6}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 58
    .line 59
    .line 60
    invoke-virtual {v6}, Ljava/net/URL;->getProtocol()Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object v9

    .line 64
    const-string v10, "file"

    .line 65
    .line 66
    invoke-static {v9, v10}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 67
    .line 68
    .line 69
    move-result v9

    .line 70
    if-nez v9, :cond_1

    .line 71
    .line 72
    const/4 v8, 0x0

    .line 73
    goto :goto_1

    .line 74
    :cond_1
    sget-object v8, Lwk/z;->b:Ljava/lang/String;

    .line 75
    .line 76
    new-instance v8, Ljava/io/File;

    .line 77
    .line 78
    invoke-virtual {v6}, Ljava/net/URL;->toURI()Ljava/net/URI;

    .line 79
    .line 80
    .line 81
    move-result-object v6

    .line 82
    invoke-direct {v8, v6}, Ljava/io/File;-><init>(Ljava/net/URI;)V

    .line 83
    .line 84
    .line 85
    invoke-static {v8}, Lwk/z$a;->b(Ljava/io/File;)Lwk/z;

    .line 86
    .line 87
    .line 88
    move-result-object v6

    .line 89
    new-instance v8, Lkotlin/Pair;

    .line 90
    .line 91
    invoke-direct {v8, v7, v6}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 92
    .line 93
    .line 94
    :goto_1
    if-eqz v8, :cond_0

    .line 95
    .line 96
    invoke-virtual {v5, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 97
    .line 98
    .line 99
    goto :goto_0

    .line 100
    :cond_2
    const-string v1, "META-INF/MANIFEST.MF"

    .line 101
    .line 102
    invoke-virtual {v0, v1}, Ljava/lang/ClassLoader;->getResources(Ljava/lang/String;)Ljava/util/Enumeration;

    .line 103
    .line 104
    .line 105
    move-result-object v0

    .line 106
    invoke-static {v0, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 107
    .line 108
    .line 109
    invoke-static {v0}, Ljava/util/Collections;->list(Ljava/util/Enumeration;)Ljava/util/ArrayList;

    .line 110
    .line 111
    .line 112
    move-result-object v0

    .line 113
    invoke-static {v0, v4}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 114
    .line 115
    .line 116
    new-instance v1, Ljava/util/ArrayList;

    .line 117
    .line 118
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 119
    .line 120
    .line 121
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 122
    .line 123
    .line 124
    move-result-object v0

    .line 125
    :cond_3
    :goto_2
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 126
    .line 127
    .line 128
    move-result v2

    .line 129
    if-eqz v2, :cond_12

    .line 130
    .line 131
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 132
    .line 133
    .line 134
    move-result-object v2

    .line 135
    check-cast v2, Ljava/net/URL;

    .line 136
    .line 137
    invoke-static {v2}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 138
    .line 139
    .line 140
    invoke-virtual {v2}, Ljava/net/URL;->toString()Ljava/lang/String;

    .line 141
    .line 142
    .line 143
    move-result-object v2

    .line 144
    const-string v3, "toString(...)"

    .line 145
    .line 146
    invoke-static {v2, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 147
    .line 148
    .line 149
    const-string v3, "jar:file:"

    .line 150
    .line 151
    const/4 v4, 0x0

    .line 152
    invoke-static {v2, v3, v4}, LGj/w;->E(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 153
    .line 154
    .line 155
    move-result v3

    .line 156
    if-nez v3, :cond_4

    .line 157
    .line 158
    :goto_3
    const/4 v2, 0x0

    .line 159
    goto/16 :goto_d

    .line 160
    .line 161
    :cond_4
    const/4 v3, 0x6

    .line 162
    const-string v6, "!"

    .line 163
    .line 164
    invoke-static {v2, v6, v4, v3}, LGj/A;->S(Ljava/lang/CharSequence;Ljava/lang/String;II)I

    .line 165
    .line 166
    .line 167
    move-result v3

    .line 168
    const/4 v4, -0x1

    .line 169
    if-ne v3, v4, :cond_5

    .line 170
    .line 171
    goto :goto_3

    .line 172
    :cond_5
    sget-object v4, Lwk/z;->b:Ljava/lang/String;

    .line 173
    .line 174
    new-instance v4, Ljava/io/File;

    .line 175
    .line 176
    const/4 v6, 0x4

    .line 177
    invoke-virtual {v2, v6, v3}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 178
    .line 179
    .line 180
    move-result-object v2

    .line 181
    const-string v3, "substring(...)"

    .line 182
    .line 183
    invoke-static {v2, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 184
    .line 185
    .line 186
    invoke-static {v2}, Ljava/net/URI;->create(Ljava/lang/String;)Ljava/net/URI;

    .line 187
    .line 188
    .line 189
    move-result-object v2

    .line 190
    invoke-direct {v4, v2}, Ljava/io/File;-><init>(Ljava/net/URI;)V

    .line 191
    .line 192
    .line 193
    invoke-static {v4}, Lwk/z$a;->b(Ljava/io/File;)Lwk/z;

    .line 194
    .line 195
    .line 196
    move-result-object v2

    .line 197
    const-string v3, "not a zip: size="

    .line 198
    .line 199
    const-string v4, "fileSystem"

    .line 200
    .line 201
    invoke-static {v7, v4}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 202
    .line 203
    .line 204
    sget-object v4, Lxk/g;->a:Lxk/g;

    .line 205
    .line 206
    const-string v6, "predicate"

    .line 207
    .line 208
    invoke-static {v4, v6}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 209
    .line 210
    .line 211
    invoke-virtual {v7, v2}, Lwk/l;->g(Lwk/z;)Lwk/j;

    .line 212
    .line 213
    .line 214
    move-result-object v6

    .line 215
    :try_start_0
    invoke-virtual {v6}, Lwk/j;->h()J

    .line 216
    .line 217
    .line 218
    move-result-wide v9

    .line 219
    const/16 v11, 0x16

    .line 220
    .line 221
    int-to-long v11, v11

    .line 222
    sub-long/2addr v9, v11

    .line 223
    const-wide/16 v11, 0x0

    .line 224
    .line 225
    cmp-long v13, v9, v11

    .line 226
    .line 227
    if-ltz v13, :cond_11

    .line 228
    .line 229
    const-wide/32 v13, 0x10000

    .line 230
    .line 231
    .line 232
    sub-long v13, v9, v13

    .line 233
    .line 234
    invoke-static {v13, v14, v11, v12}, Ljava/lang/Math;->max(JJ)J

    .line 235
    .line 236
    .line 237
    move-result-wide v13

    .line 238
    :goto_4
    invoke-virtual {v6, v9, v10}, Lwk/j;->i(J)Lwk/j$a;

    .line 239
    .line 240
    .line 241
    move-result-object v3

    .line 242
    invoke-static {v3}, Lwk/v;->b(Lwk/I;)Lwk/C;

    .line 243
    .line 244
    .line 245
    move-result-object v3
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_4

    .line 246
    :try_start_1
    invoke-virtual {v3}, Lwk/C;->j()I

    .line 247
    .line 248
    .line 249
    move-result v15

    .line 250
    const v8, 0x6054b50

    .line 251
    .line 252
    .line 253
    if-ne v15, v8, :cond_f

    .line 254
    .line 255
    invoke-virtual {v3}, Lwk/C;->m()S

    .line 256
    .line 257
    .line 258
    move-result v8

    .line 259
    const v13, 0xffff

    .line 260
    .line 261
    .line 262
    and-int/2addr v8, v13

    .line 263
    invoke-virtual {v3}, Lwk/C;->m()S

    .line 264
    .line 265
    .line 266
    move-result v14

    .line 267
    and-int/2addr v14, v13

    .line 268
    invoke-virtual {v3}, Lwk/C;->m()S

    .line 269
    .line 270
    .line 271
    move-result v15

    .line 272
    and-int/2addr v15, v13

    .line 273
    move-wide/from16 v22, v11

    .line 274
    .line 275
    int-to-long v11, v15

    .line 276
    invoke-virtual {v3}, Lwk/C;->m()S

    .line 277
    .line 278
    .line 279
    move-result v15
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_7

    .line 280
    and-int/2addr v15, v13

    .line 281
    move/from16 v16, v13

    .line 282
    .line 283
    move/from16 v17, v14

    .line 284
    .line 285
    int-to-long v13, v15

    .line 286
    cmp-long v13, v11, v13

    .line 287
    .line 288
    const-string v14, "unsupported zip: spanned"

    .line 289
    .line 290
    if-nez v13, :cond_e

    .line 291
    .line 292
    if-nez v8, :cond_e

    .line 293
    .line 294
    if-nez v17, :cond_e

    .line 295
    .line 296
    move-wide/from16 v24, v9

    .line 297
    .line 298
    const-wide/16 v8, 0x4

    .line 299
    .line 300
    :try_start_2
    invoke-virtual {v3, v8, v9}, Lwk/C;->r(J)V

    .line 301
    .line 302
    .line 303
    invoke-virtual {v3}, Lwk/C;->j()I

    .line 304
    .line 305
    .line 306
    move-result v8

    .line 307
    int-to-long v8, v8

    .line 308
    const-wide v17, 0xffffffffL

    .line 309
    .line 310
    .line 311
    .line 312
    .line 313
    and-long v20, v8, v17

    .line 314
    .line 315
    invoke-virtual {v3}, Lwk/C;->m()S

    .line 316
    .line 317
    .line 318
    move-result v8

    .line 319
    and-int v17, v8, v16

    .line 320
    .line 321
    new-instance v16, Lxk/d;

    .line 322
    .line 323
    move-wide/from16 v18, v11

    .line 324
    .line 325
    invoke-direct/range {v16 .. v21}, Lxk/d;-><init>(IJJ)V

    .line 326
    .line 327
    .line 328
    move/from16 v8, v17

    .line 329
    .line 330
    int-to-long v9, v8

    .line 331
    invoke-virtual {v3, v9, v10}, Lwk/C;->n(J)Ljava/lang/String;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_7

    .line 332
    .line 333
    .line 334
    :try_start_3
    invoke-virtual {v3}, Lwk/C;->close()V

    .line 335
    .line 336
    .line 337
    const/16 v3, 0x14

    .line 338
    .line 339
    int-to-long v9, v3

    .line 340
    sub-long v9, v24, v9

    .line 341
    .line 342
    cmp-long v3, v9, v22

    .line 343
    .line 344
    if-lez v3, :cond_a

    .line 345
    .line 346
    invoke-virtual {v6, v9, v10}, Lwk/j;->i(J)Lwk/j$a;

    .line 347
    .line 348
    .line 349
    move-result-object v3

    .line 350
    invoke-static {v3}, Lwk/v;->b(Lwk/I;)Lwk/C;

    .line 351
    .line 352
    .line 353
    move-result-object v3
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_4

    .line 354
    :try_start_4
    invoke-virtual {v3}, Lwk/C;->j()I

    .line 355
    .line 356
    .line 357
    move-result v9

    .line 358
    const v10, 0x7064b50

    .line 359
    .line 360
    .line 361
    if-ne v9, v10, :cond_9

    .line 362
    .line 363
    invoke-virtual {v3}, Lwk/C;->j()I

    .line 364
    .line 365
    .line 366
    move-result v9

    .line 367
    invoke-virtual {v3}, Lwk/C;->k()J

    .line 368
    .line 369
    .line 370
    move-result-wide v10

    .line 371
    invoke-virtual {v3}, Lwk/C;->j()I

    .line 372
    .line 373
    .line 374
    move-result v12

    .line 375
    const/4 v13, 0x1

    .line 376
    if-ne v12, v13, :cond_8

    .line 377
    .line 378
    if-nez v9, :cond_8

    .line 379
    .line 380
    invoke-virtual {v6, v10, v11}, Lwk/j;->i(J)Lwk/j$a;

    .line 381
    .line 382
    .line 383
    move-result-object v9

    .line 384
    invoke-static {v9}, Lwk/v;->b(Lwk/I;)Lwk/C;

    .line 385
    .line 386
    .line 387
    move-result-object v9
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 388
    :try_start_5
    invoke-virtual {v9}, Lwk/C;->j()I

    .line 389
    .line 390
    .line 391
    move-result v10

    .line 392
    const v11, 0x6064b50

    .line 393
    .line 394
    .line 395
    if-ne v10, v11, :cond_7

    .line 396
    .line 397
    const-wide/16 v10, 0xc

    .line 398
    .line 399
    invoke-virtual {v9, v10, v11}, Lwk/C;->r(J)V

    .line 400
    .line 401
    .line 402
    invoke-virtual {v9}, Lwk/C;->j()I

    .line 403
    .line 404
    .line 405
    move-result v10

    .line 406
    invoke-virtual {v9}, Lwk/C;->j()I

    .line 407
    .line 408
    .line 409
    move-result v11

    .line 410
    invoke-virtual {v9}, Lwk/C;->k()J

    .line 411
    .line 412
    .line 413
    move-result-wide v28

    .line 414
    invoke-virtual {v9}, Lwk/C;->k()J

    .line 415
    .line 416
    .line 417
    move-result-wide v12

    .line 418
    cmp-long v12, v28, v12

    .line 419
    .line 420
    if-nez v12, :cond_6

    .line 421
    .line 422
    if-nez v10, :cond_6

    .line 423
    .line 424
    if-nez v11, :cond_6

    .line 425
    .line 426
    const-wide/16 v10, 0x8

    .line 427
    .line 428
    invoke-virtual {v9, v10, v11}, Lwk/C;->r(J)V

    .line 429
    .line 430
    .line 431
    invoke-virtual {v9}, Lwk/C;->k()J

    .line 432
    .line 433
    .line 434
    move-result-wide v30

    .line 435
    new-instance v26, Lxk/d;

    .line 436
    .line 437
    move/from16 v27, v8

    .line 438
    .line 439
    invoke-direct/range {v26 .. v31}, Lxk/d;-><init>(IJJ)V

    .line 440
    .line 441
    .line 442
    sget-object v8, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 443
    .line 444
    :try_start_6
    invoke-virtual {v9}, Lwk/C;->close()V
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_2

    .line 445
    .line 446
    .line 447
    move-object/from16 v16, v26

    .line 448
    .line 449
    goto :goto_7

    .line 450
    :goto_5
    move-object v1, v0

    .line 451
    goto :goto_9

    .line 452
    :catchall_0
    move-exception v0

    .line 453
    move-object v1, v0

    .line 454
    goto :goto_6

    .line 455
    :cond_6
    :try_start_7
    new-instance v0, Ljava/io/IOException;

    .line 456
    .line 457
    invoke-direct {v0, v14}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 458
    .line 459
    .line 460
    throw v0

    .line 461
    :cond_7
    new-instance v0, Ljava/io/IOException;

    .line 462
    .line 463
    new-instance v1, Ljava/lang/StringBuilder;

    .line 464
    .line 465
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 466
    .line 467
    .line 468
    const-string v2, "bad zip: expected "

    .line 469
    .line 470
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 471
    .line 472
    .line 473
    invoke-static {v11}, Lxk/l;->b(I)Ljava/lang/String;

    .line 474
    .line 475
    .line 476
    move-result-object v2

    .line 477
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 478
    .line 479
    .line 480
    const-string v2, " but was "

    .line 481
    .line 482
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 483
    .line 484
    .line 485
    invoke-static {v10}, Lxk/l;->b(I)Ljava/lang/String;

    .line 486
    .line 487
    .line 488
    move-result-object v2

    .line 489
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 490
    .line 491
    .line 492
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 493
    .line 494
    .line 495
    move-result-object v1

    .line 496
    invoke-direct {v0, v1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 497
    .line 498
    .line 499
    throw v0
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_0

    .line 500
    :goto_6
    :try_start_8
    throw v1
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_1

    .line 501
    :catchall_1
    move-exception v0

    .line 502
    :try_start_9
    invoke-static {v9, v1}, LBd/c;->g(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 503
    .line 504
    .line 505
    throw v0

    .line 506
    :catchall_2
    move-exception v0

    .line 507
    goto :goto_5

    .line 508
    :cond_8
    new-instance v0, Ljava/io/IOException;

    .line 509
    .line 510
    invoke-direct {v0, v14}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 511
    .line 512
    .line 513
    throw v0

    .line 514
    :cond_9
    :goto_7
    sget-object v8, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_2

    .line 515
    .line 516
    :try_start_a
    invoke-virtual {v3}, Lwk/C;->close()V
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_4

    .line 517
    .line 518
    .line 519
    :cond_a
    move-object/from16 v3, v16

    .line 520
    .line 521
    goto :goto_a

    .line 522
    :goto_8
    move-object v1, v0

    .line 523
    goto/16 :goto_10

    .line 524
    .line 525
    :goto_9
    :try_start_b
    throw v1
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_3

    .line 526
    :catchall_3
    move-exception v0

    .line 527
    :try_start_c
    invoke-static {v3, v1}, LBd/c;->g(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 528
    .line 529
    .line 530
    throw v0

    .line 531
    :catchall_4
    move-exception v0

    .line 532
    goto :goto_8

    .line 533
    :goto_a
    iget-wide v8, v3, Lxk/d;->b:J

    .line 534
    .line 535
    new-instance v10, Ljava/util/ArrayList;

    .line 536
    .line 537
    invoke-direct {v10}, Ljava/util/ArrayList;-><init>()V

    .line 538
    .line 539
    .line 540
    invoke-virtual {v6, v8, v9}, Lwk/j;->i(J)Lwk/j$a;

    .line 541
    .line 542
    .line 543
    move-result-object v11

    .line 544
    invoke-static {v11}, Lwk/v;->b(Lwk/I;)Lwk/C;

    .line 545
    .line 546
    .line 547
    move-result-object v11
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_4

    .line 548
    :try_start_d
    iget-wide v12, v3, Lxk/d;->a:J

    .line 549
    .line 550
    :goto_b
    cmp-long v3, v22, v12

    .line 551
    .line 552
    if-gez v3, :cond_d

    .line 553
    .line 554
    invoke-static {v11}, Lxk/l;->c(Lwk/C;)Lxk/h;

    .line 555
    .line 556
    .line 557
    move-result-object v3

    .line 558
    iget-wide v14, v3, Lxk/h;->g:J

    .line 559
    .line 560
    cmp-long v14, v14, v8

    .line 561
    .line 562
    if-gez v14, :cond_c

    .line 563
    .line 564
    invoke-virtual {v4, v3}, Lxk/g;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 565
    .line 566
    .line 567
    move-result-object v14

    .line 568
    check-cast v14, Ljava/lang/Boolean;

    .line 569
    .line 570
    invoke-virtual {v14}, Ljava/lang/Boolean;->booleanValue()Z

    .line 571
    .line 572
    .line 573
    move-result v14

    .line 574
    if-eqz v14, :cond_b

    .line 575
    .line 576
    invoke-virtual {v10, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 577
    .line 578
    .line 579
    goto :goto_c

    .line 580
    :catchall_5
    move-exception v0

    .line 581
    move-object v1, v0

    .line 582
    goto :goto_e

    .line 583
    :cond_b
    :goto_c
    const-wide/16 v14, 0x1

    .line 584
    .line 585
    add-long v22, v22, v14

    .line 586
    .line 587
    goto :goto_b

    .line 588
    :cond_c
    new-instance v0, Ljava/io/IOException;

    .line 589
    .line 590
    const-string v1, "bad zip: local file header offset >= central directory offset"

    .line 591
    .line 592
    invoke-direct {v0, v1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 593
    .line 594
    .line 595
    throw v0

    .line 596
    :cond_d
    sget-object v3, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_d
    .catchall {:try_start_d .. :try_end_d} :catchall_5

    .line 597
    .line 598
    :try_start_e
    invoke-virtual {v11}, Lwk/C;->close()V

    .line 599
    .line 600
    .line 601
    invoke-static {v10}, Lxk/l;->a(Ljava/util/ArrayList;)Ljava/util/LinkedHashMap;

    .line 602
    .line 603
    .line 604
    move-result-object v3

    .line 605
    new-instance v4, Lwk/K;

    .line 606
    .line 607
    invoke-direct {v4, v2, v7, v3}, Lwk/K;-><init>(Lwk/z;Lwk/l;Ljava/util/LinkedHashMap;)V
    :try_end_e
    .catchall {:try_start_e .. :try_end_e} :catchall_4

    .line 608
    .line 609
    .line 610
    invoke-virtual {v6}, Lwk/j;->close()V

    .line 611
    .line 612
    .line 613
    new-instance v2, Lkotlin/Pair;

    .line 614
    .line 615
    sget-object v3, Lxk/f;->e:Lwk/z;

    .line 616
    .line 617
    invoke-direct {v2, v4, v3}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 618
    .line 619
    .line 620
    :goto_d
    if-eqz v2, :cond_3

    .line 621
    .line 622
    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 623
    .line 624
    .line 625
    goto/16 :goto_2

    .line 626
    .line 627
    :goto_e
    :try_start_f
    throw v1
    :try_end_f
    .catchall {:try_start_f .. :try_end_f} :catchall_6

    .line 628
    :catchall_6
    move-exception v0

    .line 629
    :try_start_10
    invoke-static {v11, v1}, LBd/c;->g(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 630
    .line 631
    .line 632
    throw v0
    :try_end_10
    .catchall {:try_start_10 .. :try_end_10} :catchall_4

    .line 633
    :catchall_7
    move-exception v0

    .line 634
    goto :goto_f

    .line 635
    :cond_e
    :try_start_11
    new-instance v0, Ljava/io/IOException;

    .line 636
    .line 637
    invoke-direct {v0, v14}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 638
    .line 639
    .line 640
    throw v0
    :try_end_11
    .catchall {:try_start_11 .. :try_end_11} :catchall_7

    .line 641
    :cond_f
    move-wide/from16 v24, v9

    .line 642
    .line 643
    move-wide/from16 v22, v11

    .line 644
    .line 645
    :try_start_12
    invoke-virtual {v3}, Lwk/C;->close()V

    .line 646
    .line 647
    .line 648
    const-wide/16 v8, -0x1

    .line 649
    .line 650
    add-long v9, v24, v8

    .line 651
    .line 652
    cmp-long v3, v9, v13

    .line 653
    .line 654
    if-ltz v3, :cond_10

    .line 655
    .line 656
    move-wide/from16 v11, v22

    .line 657
    .line 658
    goto/16 :goto_4

    .line 659
    .line 660
    :cond_10
    new-instance v0, Ljava/io/IOException;

    .line 661
    .line 662
    const-string v1, "not a zip: end of central directory signature not found"

    .line 663
    .line 664
    invoke-direct {v0, v1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 665
    .line 666
    .line 667
    throw v0

    .line 668
    :goto_f
    invoke-virtual {v3}, Lwk/C;->close()V

    .line 669
    .line 670
    .line 671
    throw v0

    .line 672
    :cond_11
    new-instance v0, Ljava/io/IOException;

    .line 673
    .line 674
    new-instance v1, Ljava/lang/StringBuilder;

    .line 675
    .line 676
    invoke-direct {v1, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 677
    .line 678
    .line 679
    invoke-virtual {v6}, Lwk/j;->h()J

    .line 680
    .line 681
    .line 682
    move-result-wide v2

    .line 683
    invoke-virtual {v1, v2, v3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 684
    .line 685
    .line 686
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 687
    .line 688
    .line 689
    move-result-object v1

    .line 690
    invoke-direct {v0, v1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 691
    .line 692
    .line 693
    throw v0
    :try_end_12
    .catchall {:try_start_12 .. :try_end_12} :catchall_4

    .line 694
    :goto_10
    :try_start_13
    throw v1
    :try_end_13
    .catchall {:try_start_13 .. :try_end_13} :catchall_8

    .line 695
    :catchall_8
    move-exception v0

    .line 696
    invoke-static {v6, v1}, LBd/c;->g(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 697
    .line 698
    .line 699
    throw v0

    .line 700
    :cond_12
    invoke-static {v1, v5}, Lbi/v;->u0(Ljava/lang/Iterable;Ljava/util/Collection;)Ljava/util/ArrayList;

    .line 701
    .line 702
    .line 703
    move-result-object v0

    .line 704
    return-object v0

    .line 705
    :pswitch_0
    check-cast v1, Landroidx/fragment/app/o;

    .line 706
    .line 707
    return-object v1

    .line 708
    nop

    .line 709
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
