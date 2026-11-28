.class public final Lv5/t$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/view/ViewTreeObserver$OnPreDrawListener;
.implements Landroid/view/View$OnAttachStateChangeListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lv5/t;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "a"
.end annotation


# instance fields
.field public a:Lv5/p;

.field public b:Landroid/view/ViewGroup;


# virtual methods
.method public final onPreDraw()Z
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v1, v0, Lv5/t$a;->b:Landroid/view/ViewGroup;

    .line 4
    .line 5
    invoke-virtual {v1}, Landroid/view/View;->getViewTreeObserver()Landroid/view/ViewTreeObserver;

    .line 6
    .line 7
    .line 8
    move-result-object v2

    .line 9
    invoke-virtual {v2, v0}, Landroid/view/ViewTreeObserver;->removeOnPreDrawListener(Landroid/view/ViewTreeObserver$OnPreDrawListener;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v1, v0}, Landroid/view/View;->removeOnAttachStateChangeListener(Landroid/view/View$OnAttachStateChangeListener;)V

    .line 13
    .line 14
    .line 15
    sget-object v1, Lv5/t;->c:Ljava/util/ArrayList;

    .line 16
    .line 17
    iget-object v3, v0, Lv5/t$a;->b:Landroid/view/ViewGroup;

    .line 18
    .line 19
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    .line 20
    .line 21
    .line 22
    move-result v1

    .line 23
    const/4 v8, 0x1

    .line 24
    if-nez v1, :cond_0

    .line 25
    .line 26
    return v8

    .line 27
    :cond_0
    invoke-static {}, Lv5/t;->b()LF/a;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    invoke-virtual {v1, v3}, LF/b0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object v2

    .line 35
    check-cast v2, Ljava/util/ArrayList;

    .line 36
    .line 37
    const/4 v4, 0x0

    .line 38
    if-nez v2, :cond_2

    .line 39
    .line 40
    new-instance v2, Ljava/util/ArrayList;

    .line 41
    .line 42
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 43
    .line 44
    .line 45
    invoke-virtual {v1, v3, v2}, LF/b0;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    :cond_1
    move-object v5, v4

    .line 49
    goto :goto_0

    .line 50
    :cond_2
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 51
    .line 52
    .line 53
    move-result v5

    .line 54
    if-lez v5, :cond_1

    .line 55
    .line 56
    new-instance v5, Ljava/util/ArrayList;

    .line 57
    .line 58
    invoke-direct {v5, v2}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 59
    .line 60
    .line 61
    :goto_0
    iget-object v6, v0, Lv5/t$a;->a:Lv5/p;

    .line 62
    .line 63
    invoke-virtual {v2, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 64
    .line 65
    .line 66
    new-instance v2, Lv5/t$a$a;

    .line 67
    .line 68
    invoke-direct {v2, v0, v1}, Lv5/t$a$a;-><init>(Lv5/t$a;LF/a;)V

    .line 69
    .line 70
    .line 71
    invoke-virtual {v6, v2}, Lv5/p;->a(Lv5/p$d;)V

    .line 72
    .line 73
    .line 74
    const/4 v0, 0x0

    .line 75
    invoke-virtual {v6, v3, v0}, Lv5/p;->i(Landroid/view/ViewGroup;Z)V

    .line 76
    .line 77
    .line 78
    if-eqz v5, :cond_3

    .line 79
    .line 80
    invoke-virtual {v5}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 81
    .line 82
    .line 83
    move-result-object v1

    .line 84
    :goto_1
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 85
    .line 86
    .line 87
    move-result v2

    .line 88
    if-eqz v2, :cond_3

    .line 89
    .line 90
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 91
    .line 92
    .line 93
    move-result-object v2

    .line 94
    check-cast v2, Lv5/p;

    .line 95
    .line 96
    invoke-virtual {v2, v3}, Lv5/p;->A(Landroid/view/View;)V

    .line 97
    .line 98
    .line 99
    goto :goto_1

    .line 100
    :cond_3
    new-instance v1, Ljava/util/ArrayList;

    .line 101
    .line 102
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 103
    .line 104
    .line 105
    iput-object v1, v6, Lv5/p;->x:Ljava/util/ArrayList;

    .line 106
    .line 107
    new-instance v1, Ljava/util/ArrayList;

    .line 108
    .line 109
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 110
    .line 111
    .line 112
    iput-object v1, v6, Lv5/p;->y:Ljava/util/ArrayList;

    .line 113
    .line 114
    iget-object v1, v6, Lv5/p;->h:Lv5/w;

    .line 115
    .line 116
    iget-object v2, v6, Lv5/p;->j:Lv5/w;

    .line 117
    .line 118
    new-instance v5, LF/a;

    .line 119
    .line 120
    iget-object v7, v1, Lv5/w;->a:LF/a;

    .line 121
    .line 122
    invoke-direct {v5, v7}, LF/a;-><init>(LF/a;)V

    .line 123
    .line 124
    .line 125
    new-instance v7, LF/a;

    .line 126
    .line 127
    iget-object v9, v2, Lv5/w;->a:LF/a;

    .line 128
    .line 129
    invoke-direct {v7, v9}, LF/a;-><init>(LF/a;)V

    .line 130
    .line 131
    .line 132
    move v9, v0

    .line 133
    :goto_2
    iget-object v10, v6, Lv5/p;->l:[I

    .line 134
    .line 135
    array-length v11, v10

    .line 136
    if-ge v9, v11, :cond_f

    .line 137
    .line 138
    aget v10, v10, v9

    .line 139
    .line 140
    if-eq v10, v8, :cond_c

    .line 141
    .line 142
    const/4 v11, 0x2

    .line 143
    if-eq v10, v11, :cond_a

    .line 144
    .line 145
    const/4 v11, 0x3

    .line 146
    if-eq v10, v11, :cond_8

    .line 147
    .line 148
    const/4 v11, 0x4

    .line 149
    if-eq v10, v11, :cond_5

    .line 150
    .line 151
    :cond_4
    move/from16 v16, v8

    .line 152
    .line 153
    move/from16 p0, v9

    .line 154
    .line 155
    goto/16 :goto_8

    .line 156
    .line 157
    :cond_5
    iget-object v10, v1, Lv5/w;->c:LF/u;

    .line 158
    .line 159
    iget-object v11, v2, Lv5/w;->c:LF/u;

    .line 160
    .line 161
    invoke-virtual {v10}, LF/u;->k()I

    .line 162
    .line 163
    .line 164
    move-result v12

    .line 165
    move v13, v0

    .line 166
    :goto_3
    if-ge v13, v12, :cond_4

    .line 167
    .line 168
    invoke-virtual {v10, v13}, LF/u;->l(I)Ljava/lang/Object;

    .line 169
    .line 170
    .line 171
    move-result-object v14

    .line 172
    check-cast v14, Landroid/view/View;

    .line 173
    .line 174
    if-eqz v14, :cond_7

    .line 175
    .line 176
    invoke-virtual {v6, v14}, Lv5/p;->v(Landroid/view/View;)Z

    .line 177
    .line 178
    .line 179
    move-result v15

    .line 180
    if-eqz v15, :cond_7

    .line 181
    .line 182
    move v15, v8

    .line 183
    move/from16 p0, v9

    .line 184
    .line 185
    invoke-virtual {v10, v13}, LF/u;->h(I)J

    .line 186
    .line 187
    .line 188
    move-result-wide v8

    .line 189
    invoke-virtual {v11, v8, v9}, LF/u;->b(J)Ljava/lang/Object;

    .line 190
    .line 191
    .line 192
    move-result-object v8

    .line 193
    check-cast v8, Landroid/view/View;

    .line 194
    .line 195
    if-eqz v8, :cond_6

    .line 196
    .line 197
    invoke-virtual {v6, v8}, Lv5/p;->v(Landroid/view/View;)Z

    .line 198
    .line 199
    .line 200
    move-result v9

    .line 201
    if-eqz v9, :cond_6

    .line 202
    .line 203
    invoke-virtual {v5, v14}, LF/b0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 204
    .line 205
    .line 206
    move-result-object v9

    .line 207
    check-cast v9, Lv5/v;

    .line 208
    .line 209
    invoke-virtual {v7, v8}, LF/b0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 210
    .line 211
    .line 212
    move-result-object v16

    .line 213
    move-object/from16 v0, v16

    .line 214
    .line 215
    check-cast v0, Lv5/v;

    .line 216
    .line 217
    if-eqz v9, :cond_6

    .line 218
    .line 219
    if-eqz v0, :cond_6

    .line 220
    .line 221
    move/from16 v16, v15

    .line 222
    .line 223
    iget-object v15, v6, Lv5/p;->x:Ljava/util/ArrayList;

    .line 224
    .line 225
    invoke-virtual {v15, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 226
    .line 227
    .line 228
    iget-object v9, v6, Lv5/p;->y:Ljava/util/ArrayList;

    .line 229
    .line 230
    invoke-virtual {v9, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 231
    .line 232
    .line 233
    invoke-virtual {v5, v14}, LF/b0;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 234
    .line 235
    .line 236
    invoke-virtual {v7, v8}, LF/b0;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 237
    .line 238
    .line 239
    goto :goto_4

    .line 240
    :cond_6
    move/from16 v16, v15

    .line 241
    .line 242
    goto :goto_4

    .line 243
    :cond_7
    move/from16 v16, v8

    .line 244
    .line 245
    move/from16 p0, v9

    .line 246
    .line 247
    :goto_4
    add-int/lit8 v13, v13, 0x1

    .line 248
    .line 249
    move/from16 v9, p0

    .line 250
    .line 251
    move/from16 v8, v16

    .line 252
    .line 253
    const/4 v0, 0x0

    .line 254
    goto :goto_3

    .line 255
    :cond_8
    move/from16 v16, v8

    .line 256
    .line 257
    move/from16 p0, v9

    .line 258
    .line 259
    iget-object v0, v1, Lv5/w;->b:Landroid/util/SparseArray;

    .line 260
    .line 261
    iget-object v8, v2, Lv5/w;->b:Landroid/util/SparseArray;

    .line 262
    .line 263
    invoke-virtual {v0}, Landroid/util/SparseArray;->size()I

    .line 264
    .line 265
    .line 266
    move-result v9

    .line 267
    const/4 v10, 0x0

    .line 268
    :goto_5
    if-ge v10, v9, :cond_e

    .line 269
    .line 270
    invoke-virtual {v0, v10}, Landroid/util/SparseArray;->valueAt(I)Ljava/lang/Object;

    .line 271
    .line 272
    .line 273
    move-result-object v11

    .line 274
    check-cast v11, Landroid/view/View;

    .line 275
    .line 276
    if-eqz v11, :cond_9

    .line 277
    .line 278
    invoke-virtual {v6, v11}, Lv5/p;->v(Landroid/view/View;)Z

    .line 279
    .line 280
    .line 281
    move-result v12

    .line 282
    if-eqz v12, :cond_9

    .line 283
    .line 284
    invoke-virtual {v0, v10}, Landroid/util/SparseArray;->keyAt(I)I

    .line 285
    .line 286
    .line 287
    move-result v12

    .line 288
    invoke-virtual {v8, v12}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 289
    .line 290
    .line 291
    move-result-object v12

    .line 292
    check-cast v12, Landroid/view/View;

    .line 293
    .line 294
    if-eqz v12, :cond_9

    .line 295
    .line 296
    invoke-virtual {v6, v12}, Lv5/p;->v(Landroid/view/View;)Z

    .line 297
    .line 298
    .line 299
    move-result v13

    .line 300
    if-eqz v13, :cond_9

    .line 301
    .line 302
    invoke-virtual {v5, v11}, LF/b0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 303
    .line 304
    .line 305
    move-result-object v13

    .line 306
    check-cast v13, Lv5/v;

    .line 307
    .line 308
    invoke-virtual {v7, v12}, LF/b0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 309
    .line 310
    .line 311
    move-result-object v14

    .line 312
    check-cast v14, Lv5/v;

    .line 313
    .line 314
    if-eqz v13, :cond_9

    .line 315
    .line 316
    if-eqz v14, :cond_9

    .line 317
    .line 318
    iget-object v15, v6, Lv5/p;->x:Ljava/util/ArrayList;

    .line 319
    .line 320
    invoke-virtual {v15, v13}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 321
    .line 322
    .line 323
    iget-object v13, v6, Lv5/p;->y:Ljava/util/ArrayList;

    .line 324
    .line 325
    invoke-virtual {v13, v14}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 326
    .line 327
    .line 328
    invoke-virtual {v5, v11}, LF/b0;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 329
    .line 330
    .line 331
    invoke-virtual {v7, v12}, LF/b0;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 332
    .line 333
    .line 334
    :cond_9
    add-int/lit8 v10, v10, 0x1

    .line 335
    .line 336
    goto :goto_5

    .line 337
    :cond_a
    move/from16 v16, v8

    .line 338
    .line 339
    move/from16 p0, v9

    .line 340
    .line 341
    iget-object v0, v1, Lv5/w;->d:LF/a;

    .line 342
    .line 343
    iget-object v8, v2, Lv5/w;->d:LF/a;

    .line 344
    .line 345
    iget v9, v0, LF/b0;->c:I

    .line 346
    .line 347
    const/4 v10, 0x0

    .line 348
    :goto_6
    if-ge v10, v9, :cond_e

    .line 349
    .line 350
    invoke-virtual {v0, v10}, LF/b0;->l(I)Ljava/lang/Object;

    .line 351
    .line 352
    .line 353
    move-result-object v11

    .line 354
    check-cast v11, Landroid/view/View;

    .line 355
    .line 356
    if-eqz v11, :cond_b

    .line 357
    .line 358
    invoke-virtual {v6, v11}, Lv5/p;->v(Landroid/view/View;)Z

    .line 359
    .line 360
    .line 361
    move-result v12

    .line 362
    if-eqz v12, :cond_b

    .line 363
    .line 364
    invoke-virtual {v0, v10}, LF/b0;->h(I)Ljava/lang/Object;

    .line 365
    .line 366
    .line 367
    move-result-object v12

    .line 368
    check-cast v12, Ljava/lang/String;

    .line 369
    .line 370
    invoke-virtual {v8, v12}, LF/b0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 371
    .line 372
    .line 373
    move-result-object v12

    .line 374
    check-cast v12, Landroid/view/View;

    .line 375
    .line 376
    if-eqz v12, :cond_b

    .line 377
    .line 378
    invoke-virtual {v6, v12}, Lv5/p;->v(Landroid/view/View;)Z

    .line 379
    .line 380
    .line 381
    move-result v13

    .line 382
    if-eqz v13, :cond_b

    .line 383
    .line 384
    invoke-virtual {v5, v11}, LF/b0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 385
    .line 386
    .line 387
    move-result-object v13

    .line 388
    check-cast v13, Lv5/v;

    .line 389
    .line 390
    invoke-virtual {v7, v12}, LF/b0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 391
    .line 392
    .line 393
    move-result-object v14

    .line 394
    check-cast v14, Lv5/v;

    .line 395
    .line 396
    if-eqz v13, :cond_b

    .line 397
    .line 398
    if-eqz v14, :cond_b

    .line 399
    .line 400
    iget-object v15, v6, Lv5/p;->x:Ljava/util/ArrayList;

    .line 401
    .line 402
    invoke-virtual {v15, v13}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 403
    .line 404
    .line 405
    iget-object v13, v6, Lv5/p;->y:Ljava/util/ArrayList;

    .line 406
    .line 407
    invoke-virtual {v13, v14}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 408
    .line 409
    .line 410
    invoke-virtual {v5, v11}, LF/b0;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 411
    .line 412
    .line 413
    invoke-virtual {v7, v12}, LF/b0;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 414
    .line 415
    .line 416
    :cond_b
    add-int/lit8 v10, v10, 0x1

    .line 417
    .line 418
    goto :goto_6

    .line 419
    :cond_c
    move/from16 v16, v8

    .line 420
    .line 421
    move/from16 p0, v9

    .line 422
    .line 423
    iget v0, v5, LF/b0;->c:I

    .line 424
    .line 425
    add-int/lit8 v0, v0, -0x1

    .line 426
    .line 427
    :goto_7
    if-ltz v0, :cond_e

    .line 428
    .line 429
    invoke-virtual {v5, v0}, LF/b0;->h(I)Ljava/lang/Object;

    .line 430
    .line 431
    .line 432
    move-result-object v8

    .line 433
    check-cast v8, Landroid/view/View;

    .line 434
    .line 435
    if-eqz v8, :cond_d

    .line 436
    .line 437
    invoke-virtual {v6, v8}, Lv5/p;->v(Landroid/view/View;)Z

    .line 438
    .line 439
    .line 440
    move-result v9

    .line 441
    if-eqz v9, :cond_d

    .line 442
    .line 443
    invoke-virtual {v7, v8}, LF/b0;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 444
    .line 445
    .line 446
    move-result-object v8

    .line 447
    check-cast v8, Lv5/v;

    .line 448
    .line 449
    if-eqz v8, :cond_d

    .line 450
    .line 451
    iget-object v9, v8, Lv5/v;->b:Landroid/view/View;

    .line 452
    .line 453
    invoke-virtual {v6, v9}, Lv5/p;->v(Landroid/view/View;)Z

    .line 454
    .line 455
    .line 456
    move-result v9

    .line 457
    if-eqz v9, :cond_d

    .line 458
    .line 459
    invoke-virtual {v5, v0}, LF/b0;->j(I)Ljava/lang/Object;

    .line 460
    .line 461
    .line 462
    move-result-object v9

    .line 463
    check-cast v9, Lv5/v;

    .line 464
    .line 465
    iget-object v10, v6, Lv5/p;->x:Ljava/util/ArrayList;

    .line 466
    .line 467
    invoke-virtual {v10, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 468
    .line 469
    .line 470
    iget-object v9, v6, Lv5/p;->y:Ljava/util/ArrayList;

    .line 471
    .line 472
    invoke-virtual {v9, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 473
    .line 474
    .line 475
    :cond_d
    add-int/lit8 v0, v0, -0x1

    .line 476
    .line 477
    goto :goto_7

    .line 478
    :cond_e
    :goto_8
    add-int/lit8 v9, p0, 0x1

    .line 479
    .line 480
    move/from16 v8, v16

    .line 481
    .line 482
    const/4 v0, 0x0

    .line 483
    goto/16 :goto_2

    .line 484
    .line 485
    :cond_f
    move/from16 v16, v8

    .line 486
    .line 487
    const/4 v0, 0x0

    .line 488
    :goto_9
    iget v1, v5, LF/b0;->c:I

    .line 489
    .line 490
    if-ge v0, v1, :cond_11

    .line 491
    .line 492
    invoke-virtual {v5, v0}, LF/b0;->l(I)Ljava/lang/Object;

    .line 493
    .line 494
    .line 495
    move-result-object v1

    .line 496
    check-cast v1, Lv5/v;

    .line 497
    .line 498
    iget-object v2, v1, Lv5/v;->b:Landroid/view/View;

    .line 499
    .line 500
    invoke-virtual {v6, v2}, Lv5/p;->v(Landroid/view/View;)Z

    .line 501
    .line 502
    .line 503
    move-result v2

    .line 504
    if-eqz v2, :cond_10

    .line 505
    .line 506
    iget-object v2, v6, Lv5/p;->x:Ljava/util/ArrayList;

    .line 507
    .line 508
    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 509
    .line 510
    .line 511
    iget-object v1, v6, Lv5/p;->y:Ljava/util/ArrayList;

    .line 512
    .line 513
    invoke-virtual {v1, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 514
    .line 515
    .line 516
    :cond_10
    add-int/lit8 v0, v0, 0x1

    .line 517
    .line 518
    goto :goto_9

    .line 519
    :cond_11
    const/4 v0, 0x0

    .line 520
    :goto_a
    iget v1, v7, LF/b0;->c:I

    .line 521
    .line 522
    if-ge v0, v1, :cond_13

    .line 523
    .line 524
    invoke-virtual {v7, v0}, LF/b0;->l(I)Ljava/lang/Object;

    .line 525
    .line 526
    .line 527
    move-result-object v1

    .line 528
    check-cast v1, Lv5/v;

    .line 529
    .line 530
    iget-object v2, v1, Lv5/v;->b:Landroid/view/View;

    .line 531
    .line 532
    invoke-virtual {v6, v2}, Lv5/p;->v(Landroid/view/View;)Z

    .line 533
    .line 534
    .line 535
    move-result v2

    .line 536
    if-eqz v2, :cond_12

    .line 537
    .line 538
    iget-object v2, v6, Lv5/p;->y:Ljava/util/ArrayList;

    .line 539
    .line 540
    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 541
    .line 542
    .line 543
    iget-object v1, v6, Lv5/p;->x:Ljava/util/ArrayList;

    .line 544
    .line 545
    invoke-virtual {v1, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 546
    .line 547
    .line 548
    :cond_12
    add-int/lit8 v0, v0, 0x1

    .line 549
    .line 550
    goto :goto_a

    .line 551
    :cond_13
    invoke-static {}, Lv5/p;->q()LF/a;

    .line 552
    .line 553
    .line 554
    move-result-object v0

    .line 555
    iget v1, v0, LF/b0;->c:I

    .line 556
    .line 557
    invoke-virtual {v3}, Landroid/view/View;->getWindowId()Landroid/view/WindowId;

    .line 558
    .line 559
    .line 560
    move-result-object v2

    .line 561
    new-instance v4, Ljava/util/ArrayList;

    .line 562
    .line 563
    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 564
    .line 565
    .line 566
    add-int/lit8 v1, v1, -0x1

    .line 567
    .line 568
    :goto_b
    if-ltz v1, :cond_19

    .line 569
    .line 570
    invoke-virtual {v0, v1}, LF/b0;->h(I)Ljava/lang/Object;

    .line 571
    .line 572
    .line 573
    move-result-object v5

    .line 574
    check-cast v5, Landroid/animation/Animator;

    .line 575
    .line 576
    if-eqz v5, :cond_18

    .line 577
    .line 578
    invoke-virtual {v0, v5}, LF/b0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 579
    .line 580
    .line 581
    move-result-object v7

    .line 582
    check-cast v7, Lv5/p$b;

    .line 583
    .line 584
    if-eqz v7, :cond_18

    .line 585
    .line 586
    iget-object v8, v7, Lv5/p$b;->a:Landroid/view/View;

    .line 587
    .line 588
    if-eqz v8, :cond_18

    .line 589
    .line 590
    iget-object v9, v7, Lv5/p$b;->d:Landroid/view/WindowId;

    .line 591
    .line 592
    invoke-virtual {v2, v9}, Landroid/view/WindowId;->equals(Ljava/lang/Object;)Z

    .line 593
    .line 594
    .line 595
    move-result v9

    .line 596
    if-eqz v9, :cond_18

    .line 597
    .line 598
    move/from16 v15, v16

    .line 599
    .line 600
    invoke-virtual {v6, v8, v15}, Lv5/p;->s(Landroid/view/View;Z)Lv5/v;

    .line 601
    .line 602
    .line 603
    move-result-object v9

    .line 604
    invoke-virtual {v6, v8, v15}, Lv5/p;->o(Landroid/view/View;Z)Lv5/v;

    .line 605
    .line 606
    .line 607
    move-result-object v10

    .line 608
    if-nez v9, :cond_14

    .line 609
    .line 610
    if-nez v10, :cond_14

    .line 611
    .line 612
    iget-object v10, v6, Lv5/p;->j:Lv5/w;

    .line 613
    .line 614
    iget-object v10, v10, Lv5/w;->a:LF/a;

    .line 615
    .line 616
    invoke-virtual {v10, v8}, LF/b0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 617
    .line 618
    .line 619
    move-result-object v8

    .line 620
    move-object v10, v8

    .line 621
    check-cast v10, Lv5/v;

    .line 622
    .line 623
    :cond_14
    if-nez v9, :cond_15

    .line 624
    .line 625
    if-eqz v10, :cond_18

    .line 626
    .line 627
    :cond_15
    iget-object v8, v7, Lv5/p$b;->c:Lv5/v;

    .line 628
    .line 629
    iget-object v7, v7, Lv5/p$b;->e:Lv5/p;

    .line 630
    .line 631
    invoke-virtual {v7, v8, v10}, Lv5/p;->t(Lv5/v;Lv5/v;)Z

    .line 632
    .line 633
    .line 634
    move-result v8

    .line 635
    if-eqz v8, :cond_18

    .line 636
    .line 637
    invoke-virtual {v7}, Lv5/p;->p()Lv5/p;

    .line 638
    .line 639
    .line 640
    move-result-object v7

    .line 641
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 642
    .line 643
    .line 644
    invoke-virtual {v5}, Landroid/animation/Animator;->isRunning()Z

    .line 645
    .line 646
    .line 647
    move-result v7

    .line 648
    if-nez v7, :cond_17

    .line 649
    .line 650
    invoke-virtual {v5}, Landroid/animation/Animator;->isStarted()Z

    .line 651
    .line 652
    .line 653
    move-result v7

    .line 654
    if-eqz v7, :cond_16

    .line 655
    .line 656
    goto :goto_c

    .line 657
    :cond_16
    invoke-virtual {v0, v1}, LF/b0;->j(I)Ljava/lang/Object;

    .line 658
    .line 659
    .line 660
    goto :goto_d

    .line 661
    :cond_17
    :goto_c
    invoke-virtual {v5}, Landroid/animation/Animator;->cancel()V

    .line 662
    .line 663
    .line 664
    :cond_18
    :goto_d
    add-int/lit8 v1, v1, -0x1

    .line 665
    .line 666
    const/16 v16, 0x1

    .line 667
    .line 668
    goto :goto_b

    .line 669
    :cond_19
    const/4 v0, 0x0

    .line 670
    :goto_e
    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    .line 671
    .line 672
    .line 673
    move-result v1

    .line 674
    if-ge v0, v1, :cond_1b

    .line 675
    .line 676
    invoke-virtual {v4, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 677
    .line 678
    .line 679
    move-result-object v1

    .line 680
    check-cast v1, Lv5/p;

    .line 681
    .line 682
    sget-object v2, Lv5/p$e;->O:LI/B0;

    .line 683
    .line 684
    invoke-virtual {v1, v1, v2}, Lv5/p;->w(Lv5/p;Lv5/p$e;)V

    .line 685
    .line 686
    .line 687
    iget-boolean v2, v1, Lv5/p;->U:Z

    .line 688
    .line 689
    if-nez v2, :cond_1a

    .line 690
    .line 691
    const/4 v15, 0x1

    .line 692
    iput-boolean v15, v1, Lv5/p;->U:Z

    .line 693
    .line 694
    sget-object v2, Lv5/p$e;->N:LI8/a;

    .line 695
    .line 696
    invoke-virtual {v1, v1, v2}, Lv5/p;->w(Lv5/p;Lv5/p$e;)V

    .line 697
    .line 698
    .line 699
    :cond_1a
    add-int/lit8 v0, v0, 0x1

    .line 700
    .line 701
    goto :goto_e

    .line 702
    :cond_1b
    iget-object v4, v6, Lv5/p;->h:Lv5/w;

    .line 703
    .line 704
    iget-object v5, v6, Lv5/p;->j:Lv5/w;

    .line 705
    .line 706
    iget-object v0, v6, Lv5/p;->x:Ljava/util/ArrayList;

    .line 707
    .line 708
    iget-object v7, v6, Lv5/p;->y:Ljava/util/ArrayList;

    .line 709
    .line 710
    move-object v2, v6

    .line 711
    move-object v6, v0

    .line 712
    invoke-virtual/range {v2 .. v7}, Lv5/p;->m(Landroid/view/ViewGroup;Lv5/w;Lv5/w;Ljava/util/ArrayList;Ljava/util/ArrayList;)V

    .line 713
    .line 714
    .line 715
    invoke-virtual {v2}, Lv5/p;->B()V

    .line 716
    .line 717
    .line 718
    const/4 v15, 0x1

    .line 719
    return v15
.end method

.method public final onViewAttachedToWindow(Landroid/view/View;)V
    .locals 0

    .line 1
    return-void
.end method

.method public final onViewDetachedFromWindow(Landroid/view/View;)V
    .locals 2

    .line 1
    iget-object p1, p0, Lv5/t$a;->b:Landroid/view/ViewGroup;

    .line 2
    .line 3
    invoke-virtual {p1}, Landroid/view/View;->getViewTreeObserver()Landroid/view/ViewTreeObserver;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0, p0}, Landroid/view/ViewTreeObserver;->removeOnPreDrawListener(Landroid/view/ViewTreeObserver$OnPreDrawListener;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p1, p0}, Landroid/view/View;->removeOnAttachStateChangeListener(Landroid/view/View$OnAttachStateChangeListener;)V

    .line 11
    .line 12
    .line 13
    sget-object p1, Lv5/t;->c:Ljava/util/ArrayList;

    .line 14
    .line 15
    iget-object v0, p0, Lv5/t$a;->b:Landroid/view/ViewGroup;

    .line 16
    .line 17
    invoke-virtual {p1, v0}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    invoke-static {}, Lv5/t;->b()LF/a;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    invoke-virtual {p1, v0}, LF/b0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    check-cast p1, Ljava/util/ArrayList;

    .line 29
    .line 30
    if-eqz p1, :cond_0

    .line 31
    .line 32
    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    .line 33
    .line 34
    .line 35
    move-result v1

    .line 36
    if-lez v1, :cond_0

    .line 37
    .line 38
    invoke-virtual {p1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 43
    .line 44
    .line 45
    move-result v1

    .line 46
    if-eqz v1, :cond_0

    .line 47
    .line 48
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    move-result-object v1

    .line 52
    check-cast v1, Lv5/p;

    .line 53
    .line 54
    invoke-virtual {v1, v0}, Lv5/p;->A(Landroid/view/View;)V

    .line 55
    .line 56
    .line 57
    goto :goto_0

    .line 58
    :cond_0
    iget-object p0, p0, Lv5/t$a;->a:Lv5/p;

    .line 59
    .line 60
    const/4 p1, 0x1

    .line 61
    invoke-virtual {p0, p1}, Lv5/p;->j(Z)V

    .line 62
    .line 63
    .line 64
    return-void
.end method
