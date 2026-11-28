.class public final Lz1/t;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lz1/w;


# instance fields
.field public final a:Lz1/c;

.field public final b:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lz1/c$d<",
            "Lz1/A;",
            ">;>;"
        }
    .end annotation
.end field

.field public final c:Ljava/lang/Object;

.field public final d:Ljava/lang/Object;

.field public final e:Ljava/util/ArrayList;


# direct methods
.method public constructor <init>(Lz1/c;Lz1/X;Ljava/util/List;LO1/c;LD1/f$a;)V
    .locals 37
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lz1/c;",
            "Lz1/X;",
            "Ljava/util/List<",
            "Lz1/c$d<",
            "Lz1/A;",
            ">;>;",
            "LO1/c;",
            "LD1/f$a;",
            ")V"
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move-object/from16 v2, p2

    .line 6
    .line 7
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    iput-object v1, v0, Lz1/t;->a:Lz1/c;

    .line 11
    .line 12
    move-object/from16 v3, p3

    .line 13
    .line 14
    iput-object v3, v0, Lz1/t;->b:Ljava/util/List;

    .line 15
    .line 16
    sget-object v3, Lai/m;->NONE:Lai/m;

    .line 17
    .line 18
    new-instance v4, LO4/z;

    .line 19
    .line 20
    const/16 v5, 0x9

    .line 21
    .line 22
    invoke-direct {v4, v0, v5}, LO4/z;-><init>(Ljava/lang/Object;I)V

    .line 23
    .line 24
    .line 25
    invoke-static {v3, v4}, Lai/l;->a(Lai/m;Loi/a;)Lai/k;

    .line 26
    .line 27
    .line 28
    move-result-object v4

    .line 29
    iput-object v4, v0, Lz1/t;->c:Ljava/lang/Object;

    .line 30
    .line 31
    new-instance v4, LO4/A;

    .line 32
    .line 33
    invoke-direct {v4, v0, v5}, LO4/A;-><init>(Ljava/lang/Object;I)V

    .line 34
    .line 35
    .line 36
    invoke-static {v3, v4}, Lai/l;->a(Lai/m;Loi/a;)Lai/k;

    .line 37
    .line 38
    .line 39
    move-result-object v3

    .line 40
    iput-object v3, v0, Lz1/t;->d:Ljava/lang/Object;

    .line 41
    .line 42
    sget-object v3, Lz1/e;->a:Lz1/c;

    .line 43
    .line 44
    iget-object v3, v1, Lz1/c;->d:Ljava/util/ArrayList;

    .line 45
    .line 46
    sget-object v4, Lbi/x;->a:Lbi/x;

    .line 47
    .line 48
    if-eqz v3, :cond_0

    .line 49
    .line 50
    new-instance v5, Lz1/d;

    .line 51
    .line 52
    invoke-direct {v5}, Ljava/lang/Object;-><init>()V

    .line 53
    .line 54
    .line 55
    invoke-static {v3, v5}, Lbi/v;->E0(Ljava/lang/Iterable;Ljava/util/Comparator;)Ljava/util/List;

    .line 56
    .line 57
    .line 58
    move-result-object v3

    .line 59
    goto :goto_0

    .line 60
    :cond_0
    move-object v3, v4

    .line 61
    :goto_0
    new-instance v5, Ljava/util/ArrayList;

    .line 62
    .line 63
    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    .line 64
    .line 65
    .line 66
    new-instance v6, Lbi/l;

    .line 67
    .line 68
    invoke-direct {v6}, Lbi/l;-><init>()V

    .line 69
    .line 70
    .line 71
    move-object v7, v3

    .line 72
    check-cast v7, Ljava/util/Collection;

    .line 73
    .line 74
    invoke-interface {v7}, Ljava/util/Collection;->size()I

    .line 75
    .line 76
    .line 77
    move-result v7

    .line 78
    const/4 v8, 0x0

    .line 79
    move v9, v8

    .line 80
    move v10, v9

    .line 81
    :goto_1
    iget-object v11, v2, Lz1/X;->b:Lz1/y;

    .line 82
    .line 83
    if-ge v9, v7, :cond_9

    .line 84
    .line 85
    invoke-interface {v3, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 86
    .line 87
    .line 88
    move-result-object v12

    .line 89
    check-cast v12, Lz1/c$d;

    .line 90
    .line 91
    iget-object v13, v12, Lz1/c$d;->a:Ljava/lang/Object;

    .line 92
    .line 93
    check-cast v13, Lz1/y;

    .line 94
    .line 95
    invoke-virtual {v11, v13}, Lz1/y;->a(Lz1/y;)Lz1/y;

    .line 96
    .line 97
    .line 98
    move-result-object v13

    .line 99
    const/16 v14, 0xe

    .line 100
    .line 101
    invoke-static {v12, v13, v8, v8, v14}, Lz1/c$d;->a(Lz1/c$d;Lz1/c$a;III)Lz1/c$d;

    .line 102
    .line 103
    .line 104
    move-result-object v12

    .line 105
    :goto_2
    iget v13, v12, Lz1/c$d;->b:I

    .line 106
    .line 107
    if-ge v10, v13, :cond_3

    .line 108
    .line 109
    invoke-virtual {v6}, Lbi/l;->isEmpty()Z

    .line 110
    .line 111
    .line 112
    move-result v14

    .line 113
    if-nez v14, :cond_3

    .line 114
    .line 115
    invoke-virtual {v6}, Lbi/l;->last()Ljava/lang/Object;

    .line 116
    .line 117
    .line 118
    move-result-object v14

    .line 119
    check-cast v14, Lz1/c$d;

    .line 120
    .line 121
    iget v15, v14, Lz1/c$d;->c:I

    .line 122
    .line 123
    iget-object v8, v14, Lz1/c$d;->a:Ljava/lang/Object;

    .line 124
    .line 125
    if-ge v13, v15, :cond_2

    .line 126
    .line 127
    new-instance v14, Lz1/c$d;

    .line 128
    .line 129
    invoke-direct {v14, v10, v13, v8}, Lz1/c$d;-><init>(IILjava/lang/Object;)V

    .line 130
    .line 131
    .line 132
    invoke-virtual {v5, v14}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 133
    .line 134
    .line 135
    move v10, v13

    .line 136
    :cond_1
    const/4 v8, 0x0

    .line 137
    goto :goto_2

    .line 138
    :cond_2
    new-instance v13, Lz1/c$d;

    .line 139
    .line 140
    invoke-direct {v13, v10, v15, v8}, Lz1/c$d;-><init>(IILjava/lang/Object;)V

    .line 141
    .line 142
    .line 143
    invoke-virtual {v5, v13}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 144
    .line 145
    .line 146
    :goto_3
    invoke-virtual {v6}, Lbi/l;->isEmpty()Z

    .line 147
    .line 148
    .line 149
    move-result v8

    .line 150
    iget v10, v14, Lz1/c$d;->c:I

    .line 151
    .line 152
    if-nez v8, :cond_1

    .line 153
    .line 154
    invoke-virtual {v6}, Lbi/l;->last()Ljava/lang/Object;

    .line 155
    .line 156
    .line 157
    move-result-object v8

    .line 158
    check-cast v8, Lz1/c$d;

    .line 159
    .line 160
    iget v8, v8, Lz1/c$d;->c:I

    .line 161
    .line 162
    if-ne v10, v8, :cond_1

    .line 163
    .line 164
    invoke-virtual {v6}, Lbi/l;->removeLast()Ljava/lang/Object;

    .line 165
    .line 166
    .line 167
    goto :goto_3

    .line 168
    :cond_3
    if-ge v10, v13, :cond_4

    .line 169
    .line 170
    new-instance v8, Lz1/c$d;

    .line 171
    .line 172
    invoke-direct {v8, v10, v13, v11}, Lz1/c$d;-><init>(IILjava/lang/Object;)V

    .line 173
    .line 174
    .line 175
    invoke-virtual {v5, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 176
    .line 177
    .line 178
    move v10, v13

    .line 179
    :cond_4
    invoke-virtual {v6}, Lbi/l;->u()Ljava/lang/Object;

    .line 180
    .line 181
    .line 182
    move-result-object v8

    .line 183
    check-cast v8, Lz1/c$d;

    .line 184
    .line 185
    iget-object v11, v12, Lz1/c$d;->a:Ljava/lang/Object;

    .line 186
    .line 187
    iget v12, v12, Lz1/c$d;->c:I

    .line 188
    .line 189
    if-eqz v8, :cond_8

    .line 190
    .line 191
    iget v14, v8, Lz1/c$d;->c:I

    .line 192
    .line 193
    iget-object v15, v8, Lz1/c$d;->a:Ljava/lang/Object;

    .line 194
    .line 195
    iget v8, v8, Lz1/c$d;->b:I

    .line 196
    .line 197
    if-ne v8, v13, :cond_5

    .line 198
    .line 199
    if-ne v14, v12, :cond_5

    .line 200
    .line 201
    invoke-virtual {v6}, Lbi/l;->removeLast()Ljava/lang/Object;

    .line 202
    .line 203
    .line 204
    new-instance v8, Lz1/c$d;

    .line 205
    .line 206
    check-cast v15, Lz1/y;

    .line 207
    .line 208
    check-cast v11, Lz1/y;

    .line 209
    .line 210
    invoke-virtual {v15, v11}, Lz1/y;->a(Lz1/y;)Lz1/y;

    .line 211
    .line 212
    .line 213
    move-result-object v11

    .line 214
    invoke-direct {v8, v13, v12, v11}, Lz1/c$d;-><init>(IILjava/lang/Object;)V

    .line 215
    .line 216
    .line 217
    invoke-virtual {v6, v8}, Lbi/l;->addLast(Ljava/lang/Object;)V

    .line 218
    .line 219
    .line 220
    move-object/from16 v16, v3

    .line 221
    .line 222
    goto :goto_4

    .line 223
    :cond_5
    if-ne v8, v14, :cond_6

    .line 224
    .line 225
    move-object/from16 v16, v3

    .line 226
    .line 227
    new-instance v3, Lz1/c$d;

    .line 228
    .line 229
    invoke-direct {v3, v8, v14, v15}, Lz1/c$d;-><init>(IILjava/lang/Object;)V

    .line 230
    .line 231
    .line 232
    invoke-virtual {v5, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 233
    .line 234
    .line 235
    invoke-virtual {v6}, Lbi/l;->removeLast()Ljava/lang/Object;

    .line 236
    .line 237
    .line 238
    new-instance v3, Lz1/c$d;

    .line 239
    .line 240
    invoke-direct {v3, v13, v12, v11}, Lz1/c$d;-><init>(IILjava/lang/Object;)V

    .line 241
    .line 242
    .line 243
    invoke-virtual {v6, v3}, Lbi/l;->addLast(Ljava/lang/Object;)V

    .line 244
    .line 245
    .line 246
    goto :goto_4

    .line 247
    :cond_6
    move-object/from16 v16, v3

    .line 248
    .line 249
    if-lt v14, v12, :cond_7

    .line 250
    .line 251
    new-instance v3, Lz1/c$d;

    .line 252
    .line 253
    check-cast v15, Lz1/y;

    .line 254
    .line 255
    check-cast v11, Lz1/y;

    .line 256
    .line 257
    invoke-virtual {v15, v11}, Lz1/y;->a(Lz1/y;)Lz1/y;

    .line 258
    .line 259
    .line 260
    move-result-object v8

    .line 261
    invoke-direct {v3, v13, v12, v8}, Lz1/c$d;-><init>(IILjava/lang/Object;)V

    .line 262
    .line 263
    .line 264
    invoke-virtual {v6, v3}, Lbi/l;->addLast(Ljava/lang/Object;)V

    .line 265
    .line 266
    .line 267
    goto :goto_4

    .line 268
    :cond_7
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 269
    .line 270
    invoke-direct {v0}, Ljava/lang/IllegalArgumentException;-><init>()V

    .line 271
    .line 272
    .line 273
    throw v0

    .line 274
    :cond_8
    move-object/from16 v16, v3

    .line 275
    .line 276
    new-instance v3, Lz1/c$d;

    .line 277
    .line 278
    invoke-direct {v3, v13, v12, v11}, Lz1/c$d;-><init>(IILjava/lang/Object;)V

    .line 279
    .line 280
    .line 281
    invoke-virtual {v6, v3}, Lbi/l;->addLast(Ljava/lang/Object;)V

    .line 282
    .line 283
    .line 284
    :goto_4
    add-int/lit8 v9, v9, 0x1

    .line 285
    .line 286
    move-object/from16 v3, v16

    .line 287
    .line 288
    const/4 v8, 0x0

    .line 289
    goto/16 :goto_1

    .line 290
    .line 291
    :cond_9
    :goto_5
    iget-object v3, v1, Lz1/c;->b:Ljava/lang/String;

    .line 292
    .line 293
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    .line 294
    .line 295
    .line 296
    move-result v7

    .line 297
    if-gt v10, v7, :cond_b

    .line 298
    .line 299
    invoke-virtual {v6}, Lbi/l;->isEmpty()Z

    .line 300
    .line 301
    .line 302
    move-result v7

    .line 303
    if-nez v7, :cond_b

    .line 304
    .line 305
    invoke-virtual {v6}, Lbi/l;->last()Ljava/lang/Object;

    .line 306
    .line 307
    .line 308
    move-result-object v3

    .line 309
    check-cast v3, Lz1/c$d;

    .line 310
    .line 311
    new-instance v7, Lz1/c$d;

    .line 312
    .line 313
    iget-object v8, v3, Lz1/c$d;->a:Ljava/lang/Object;

    .line 314
    .line 315
    iget v3, v3, Lz1/c$d;->c:I

    .line 316
    .line 317
    invoke-direct {v7, v10, v3, v8}, Lz1/c$d;-><init>(IILjava/lang/Object;)V

    .line 318
    .line 319
    .line 320
    invoke-virtual {v5, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 321
    .line 322
    .line 323
    :goto_6
    invoke-virtual {v6}, Lbi/l;->isEmpty()Z

    .line 324
    .line 325
    .line 326
    move-result v7

    .line 327
    if-nez v7, :cond_a

    .line 328
    .line 329
    invoke-virtual {v6}, Lbi/l;->last()Ljava/lang/Object;

    .line 330
    .line 331
    .line 332
    move-result-object v7

    .line 333
    check-cast v7, Lz1/c$d;

    .line 334
    .line 335
    iget v7, v7, Lz1/c$d;->c:I

    .line 336
    .line 337
    if-ne v3, v7, :cond_a

    .line 338
    .line 339
    invoke-virtual {v6}, Lbi/l;->removeLast()Ljava/lang/Object;

    .line 340
    .line 341
    .line 342
    goto :goto_6

    .line 343
    :cond_a
    move v10, v3

    .line 344
    goto :goto_5

    .line 345
    :cond_b
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    .line 346
    .line 347
    .line 348
    move-result v6

    .line 349
    if-ge v10, v6, :cond_c

    .line 350
    .line 351
    new-instance v6, Lz1/c$d;

    .line 352
    .line 353
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    .line 354
    .line 355
    .line 356
    move-result v7

    .line 357
    invoke-direct {v6, v10, v7, v11}, Lz1/c$d;-><init>(IILjava/lang/Object;)V

    .line 358
    .line 359
    .line 360
    invoke-virtual {v5, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 361
    .line 362
    .line 363
    :cond_c
    invoke-virtual {v5}, Ljava/util/ArrayList;->isEmpty()Z

    .line 364
    .line 365
    .line 366
    move-result v6

    .line 367
    if-eqz v6, :cond_d

    .line 368
    .line 369
    new-instance v6, Lz1/c$d;

    .line 370
    .line 371
    const/4 v7, 0x0

    .line 372
    invoke-direct {v6, v7, v7, v11}, Lz1/c$d;-><init>(IILjava/lang/Object;)V

    .line 373
    .line 374
    .line 375
    invoke-virtual {v5, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 376
    .line 377
    .line 378
    goto :goto_7

    .line 379
    :cond_d
    const/4 v7, 0x0

    .line 380
    :goto_7
    new-instance v6, Ljava/util/ArrayList;

    .line 381
    .line 382
    invoke-virtual {v5}, Ljava/util/ArrayList;->size()I

    .line 383
    .line 384
    .line 385
    move-result v8

    .line 386
    invoke-direct {v6, v8}, Ljava/util/ArrayList;-><init>(I)V

    .line 387
    .line 388
    .line 389
    invoke-virtual {v5}, Ljava/util/ArrayList;->size()I

    .line 390
    .line 391
    .line 392
    move-result v8

    .line 393
    move v9, v7

    .line 394
    :goto_8
    if-ge v9, v8, :cond_15

    .line 395
    .line 396
    invoke-virtual {v5, v9}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 397
    .line 398
    .line 399
    move-result-object v10

    .line 400
    check-cast v10, Lz1/c$d;

    .line 401
    .line 402
    iget v12, v10, Lz1/c$d;->b:I

    .line 403
    .line 404
    new-instance v13, Lz1/c;

    .line 405
    .line 406
    iget v14, v10, Lz1/c$d;->c:I

    .line 407
    .line 408
    if-eq v12, v14, :cond_e

    .line 409
    .line 410
    invoke-virtual {v3, v12, v14}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 411
    .line 412
    .line 413
    move-result-object v15

    .line 414
    const-string v7, "substring(...)"

    .line 415
    .line 416
    invoke-static {v15, v7}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 417
    .line 418
    .line 419
    goto :goto_9

    .line 420
    :cond_e
    const-string v15, ""

    .line 421
    .line 422
    :goto_9
    new-instance v7, LI/J0;

    .line 423
    .line 424
    move-object/from16 v23, v3

    .line 425
    .line 426
    const/16 v3, 0xb

    .line 427
    .line 428
    invoke-direct {v7, v3}, LI/J0;-><init>(I)V

    .line 429
    .line 430
    .line 431
    invoke-static {v1, v12, v14, v7}, Lz1/e;->a(Lz1/c;IILI/J0;)Ljava/util/List;

    .line 432
    .line 433
    .line 434
    move-result-object v3

    .line 435
    if-nez v3, :cond_f

    .line 436
    .line 437
    move-object v3, v4

    .line 438
    :cond_f
    invoke-direct {v13, v15, v3}, Lz1/c;-><init>(Ljava/lang/String;Ljava/util/List;)V

    .line 439
    .line 440
    .line 441
    iget-object v3, v10, Lz1/c$d;->a:Ljava/lang/Object;

    .line 442
    .line 443
    check-cast v3, Lz1/y;

    .line 444
    .line 445
    iget v7, v3, Lz1/y;->b:I

    .line 446
    .line 447
    if-nez v7, :cond_10

    .line 448
    .line 449
    iget v7, v11, Lz1/y;->b:I

    .line 450
    .line 451
    new-instance v24, Lz1/y;

    .line 452
    .line 453
    iget v12, v3, Lz1/y;->h:I

    .line 454
    .line 455
    iget-object v1, v3, Lz1/y;->i:LK1/n;

    .line 456
    .line 457
    move-object/from16 v34, v1

    .line 458
    .line 459
    iget v1, v3, Lz1/y;->a:I

    .line 460
    .line 461
    move-object/from16 v35, v4

    .line 462
    .line 463
    move-object/from16 v36, v5

    .line 464
    .line 465
    iget-wide v4, v3, Lz1/y;->c:J

    .line 466
    .line 467
    move/from16 v25, v1

    .line 468
    .line 469
    iget-object v1, v3, Lz1/y;->d:LK1/m;

    .line 470
    .line 471
    move-object/from16 v29, v1

    .line 472
    .line 473
    iget-object v1, v3, Lz1/y;->e:Lz1/B;

    .line 474
    .line 475
    move-object/from16 v30, v1

    .line 476
    .line 477
    iget-object v1, v3, Lz1/y;->f:LK1/f;

    .line 478
    .line 479
    iget v3, v3, Lz1/y;->g:I

    .line 480
    .line 481
    move-object/from16 v31, v1

    .line 482
    .line 483
    move/from16 v32, v3

    .line 484
    .line 485
    move-wide/from16 v27, v4

    .line 486
    .line 487
    move/from16 v26, v7

    .line 488
    .line 489
    move/from16 v33, v12

    .line 490
    .line 491
    invoke-direct/range {v24 .. v34}, Lz1/y;-><init>(IIJLK1/m;Lz1/B;LK1/f;IILK1/n;)V

    .line 492
    .line 493
    .line 494
    move-object/from16 v3, v24

    .line 495
    .line 496
    goto :goto_a

    .line 497
    :cond_10
    move-object/from16 v35, v4

    .line 498
    .line 499
    move-object/from16 v36, v5

    .line 500
    .line 501
    :goto_a
    new-instance v1, Lz1/v;

    .line 502
    .line 503
    new-instance v4, Lz1/X;

    .line 504
    .line 505
    invoke-virtual {v11, v3}, Lz1/y;->a(Lz1/y;)Lz1/y;

    .line 506
    .line 507
    .line 508
    move-result-object v3

    .line 509
    iget-object v5, v2, Lz1/X;->a:Lz1/L;

    .line 510
    .line 511
    invoke-direct {v4, v5, v3}, Lz1/X;-><init>(Lz1/L;Lz1/y;)V

    .line 512
    .line 513
    .line 514
    iget-object v3, v13, Lz1/c;->a:Ljava/util/List;

    .line 515
    .line 516
    if-nez v3, :cond_11

    .line 517
    .line 518
    move-object/from16 v19, v35

    .line 519
    .line 520
    goto :goto_b

    .line 521
    :cond_11
    move-object/from16 v19, v3

    .line 522
    .line 523
    :goto_b
    iget-object v3, v0, Lz1/t;->b:Ljava/util/List;

    .line 524
    .line 525
    new-instance v5, Ljava/util/ArrayList;

    .line 526
    .line 527
    invoke-interface {v3}, Ljava/util/List;->size()I

    .line 528
    .line 529
    .line 530
    move-result v7

    .line 531
    invoke-direct {v5, v7}, Ljava/util/ArrayList;-><init>(I)V

    .line 532
    .line 533
    .line 534
    move-object v7, v3

    .line 535
    check-cast v7, Ljava/util/Collection;

    .line 536
    .line 537
    invoke-interface {v7}, Ljava/util/Collection;->size()I

    .line 538
    .line 539
    .line 540
    move-result v7

    .line 541
    const/4 v12, 0x0

    .line 542
    :goto_c
    iget v13, v10, Lz1/c$d;->b:I

    .line 543
    .line 544
    if-ge v12, v7, :cond_14

    .line 545
    .line 546
    invoke-interface {v3, v12}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 547
    .line 548
    .line 549
    move-result-object v16

    .line 550
    move-object/from16 v2, v16

    .line 551
    .line 552
    check-cast v2, Lz1/c$d;

    .line 553
    .line 554
    move-object/from16 v16, v3

    .line 555
    .line 556
    iget v3, v2, Lz1/c$d;->b:I

    .line 557
    .line 558
    move-object/from16 v18, v4

    .line 559
    .line 560
    iget v4, v2, Lz1/c$d;->c:I

    .line 561
    .line 562
    invoke-static {v13, v14, v3, v4}, Lz1/e;->b(IIII)Z

    .line 563
    .line 564
    .line 565
    move-result v3

    .line 566
    if-eqz v3, :cond_13

    .line 567
    .line 568
    iget v3, v2, Lz1/c$d;->b:I

    .line 569
    .line 570
    if-gt v13, v3, :cond_12

    .line 571
    .line 572
    if-gt v4, v14, :cond_12

    .line 573
    .line 574
    :goto_d
    move/from16 v17, v3

    .line 575
    .line 576
    goto :goto_e

    .line 577
    :cond_12
    const-string v17, "placeholder can not overlap with paragraph."

    .line 578
    .line 579
    invoke-static/range {v17 .. v17}, LF1/a;->a(Ljava/lang/String;)V

    .line 580
    .line 581
    .line 582
    goto :goto_d

    .line 583
    :goto_e
    new-instance v3, Lz1/c$d;

    .line 584
    .line 585
    move/from16 v20, v4

    .line 586
    .line 587
    sub-int v4, v17, v13

    .line 588
    .line 589
    sub-int v13, v20, v13

    .line 590
    .line 591
    iget-object v2, v2, Lz1/c$d;->a:Ljava/lang/Object;

    .line 592
    .line 593
    invoke-direct {v3, v4, v13, v2}, Lz1/c$d;-><init>(IILjava/lang/Object;)V

    .line 594
    .line 595
    .line 596
    invoke-virtual {v5, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 597
    .line 598
    .line 599
    :cond_13
    add-int/lit8 v12, v12, 0x1

    .line 600
    .line 601
    move-object/from16 v2, p2

    .line 602
    .line 603
    move-object/from16 v3, v16

    .line 604
    .line 605
    move-object/from16 v4, v18

    .line 606
    .line 607
    goto :goto_c

    .line 608
    :cond_14
    move-object/from16 v18, v4

    .line 609
    .line 610
    new-instance v16, LH1/d;

    .line 611
    .line 612
    move-object/from16 v22, p4

    .line 613
    .line 614
    move-object/from16 v21, p5

    .line 615
    .line 616
    move-object/from16 v20, v5

    .line 617
    .line 618
    move-object/from16 v17, v15

    .line 619
    .line 620
    invoke-direct/range {v16 .. v22}, LH1/d;-><init>(Ljava/lang/String;Lz1/X;Ljava/util/List;Ljava/util/List;LD1/f$a;LO1/c;)V

    .line 621
    .line 622
    .line 623
    move-object/from16 v2, v16

    .line 624
    .line 625
    invoke-direct {v1, v2, v13, v14}, Lz1/v;-><init>(LH1/d;II)V

    .line 626
    .line 627
    .line 628
    invoke-virtual {v6, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 629
    .line 630
    .line 631
    add-int/lit8 v9, v9, 0x1

    .line 632
    .line 633
    move-object/from16 v1, p1

    .line 634
    .line 635
    move-object/from16 v2, p2

    .line 636
    .line 637
    move-object/from16 v3, v23

    .line 638
    .line 639
    move-object/from16 v4, v35

    .line 640
    .line 641
    move-object/from16 v5, v36

    .line 642
    .line 643
    const/4 v7, 0x0

    .line 644
    goto/16 :goto_8

    .line 645
    .line 646
    :cond_15
    iput-object v6, v0, Lz1/t;->e:Ljava/util/ArrayList;

    .line 647
    .line 648
    return-void
.end method


# virtual methods
.method public final a()Z
    .locals 4

    .line 1
    iget-object p0, p0, Lz1/t;->e:Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-interface {p0}, Ljava/util/Collection;->size()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x0

    .line 8
    move v2, v1

    .line 9
    :goto_0
    if-ge v2, v0, :cond_1

    .line 10
    .line 11
    invoke-virtual {p0, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v3

    .line 15
    check-cast v3, Lz1/v;

    .line 16
    .line 17
    iget-object v3, v3, Lz1/v;->a:LH1/d;

    .line 18
    .line 19
    invoke-virtual {v3}, LH1/d;->a()Z

    .line 20
    .line 21
    .line 22
    move-result v3

    .line 23
    if-eqz v3, :cond_0

    .line 24
    .line 25
    const/4 p0, 0x1

    .line 26
    return p0

    .line 27
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_1
    return v1
.end method

.method public final b()F
    .locals 0

    .line 1
    iget-object p0, p0, Lz1/t;->d:Ljava/lang/Object;

    .line 2
    .line 3
    invoke-interface {p0}, Lai/k;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Ljava/lang/Number;

    .line 8
    .line 9
    invoke-virtual {p0}, Ljava/lang/Number;->floatValue()F

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    return p0
.end method

.method public final c()F
    .locals 0

    .line 1
    iget-object p0, p0, Lz1/t;->c:Ljava/lang/Object;

    .line 2
    .line 3
    invoke-interface {p0}, Lai/k;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Ljava/lang/Number;

    .line 8
    .line 9
    invoke-virtual {p0}, Ljava/lang/Number;->floatValue()F

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    return p0
.end method
