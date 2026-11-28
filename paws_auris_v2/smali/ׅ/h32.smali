.class public final Lׅ/h32;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Landroid/view/ViewTreeObserver$OnPreDrawListener;
.implements Landroid/view/View$OnAttachStateChangeListener;


# instance fields
.field public A:Landroid/view/ViewGroup;

.field public B:Lׅ/d32;


# virtual methods
.method public final onPreDraw()Z
    .locals 19

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v1, v0, Lׅ/h32;->B:Lׅ/d32;

    .line 4
    .line 5
    iget-object v2, v0, Lׅ/h32;->A:Landroid/view/ViewGroup;

    .line 6
    .line 7
    invoke-virtual {v2}, Landroid/view/View;->getViewTreeObserver()Landroid/view/ViewTreeObserver;

    .line 8
    .line 9
    .line 10
    move-result-object v3

    .line 11
    invoke-virtual {v3, v0}, Landroid/view/ViewTreeObserver;->removeOnPreDrawListener(Landroid/view/ViewTreeObserver$OnPreDrawListener;)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {v2, v0}, Landroid/view/View;->removeOnAttachStateChangeListener(Landroid/view/View$OnAttachStateChangeListener;)V

    .line 15
    .line 16
    .line 17
    sget-object v3, Lׅ/m32;->А:Ljava/util/ArrayList;

    .line 18
    .line 19
    invoke-virtual {v3, v2}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    .line 20
    .line 21
    .line 22
    move-result v3

    .line 23
    const/4 v7, 0x1

    .line 24
    if-nez v3, :cond_0

    .line 25
    .line 26
    return v7

    .line 27
    :cond_0
    invoke-static {}, Lׅ/m32;->B()Lׅ/h9;

    .line 28
    .line 29
    .line 30
    move-result-object v3

    .line 31
    invoke-virtual {v3, v2}, Lׅ/wu1;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object v4

    .line 35
    check-cast v4, Ljava/util/ArrayList;

    .line 36
    .line 37
    if-nez v4, :cond_2

    .line 38
    .line 39
    new-instance v4, Ljava/util/ArrayList;

    .line 40
    .line 41
    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 42
    .line 43
    .line 44
    invoke-virtual {v3, v2, v4}, Lׅ/wu1;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    :cond_1
    const/4 v6, 0x0

    .line 48
    goto :goto_0

    .line 49
    :cond_2
    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    .line 50
    .line 51
    .line 52
    move-result v6

    .line 53
    if-lez v6, :cond_1

    .line 54
    .line 55
    new-instance v6, Ljava/util/ArrayList;

    .line 56
    .line 57
    invoke-direct {v6, v4}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 58
    .line 59
    .line 60
    :goto_0
    invoke-virtual {v4, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 61
    .line 62
    .line 63
    new-instance v4, Lׅ/g32;

    .line 64
    .line 65
    invoke-direct {v4, v0, v3}, Lׅ/g32;-><init>(Lׅ/h32;Lׅ/h9;)V

    .line 66
    .line 67
    .line 68
    invoke-virtual {v1, v4}, Lׅ/d32;->В(Lׅ/c32;)V

    .line 69
    .line 70
    .line 71
    const/4 v3, 0x0

    .line 72
    invoke-virtual {v1, v2, v3}, Lׅ/d32;->x(Landroid/view/ViewGroup;Z)V

    .line 73
    .line 74
    .line 75
    if-eqz v6, :cond_3

    .line 76
    .line 77
    invoke-virtual {v6}, Ljava/util/ArrayList;->size()I

    .line 78
    .line 79
    .line 80
    move-result v4

    .line 81
    const/4 v8, 0x0

    .line 82
    :goto_1
    if-ge v8, v4, :cond_3

    .line 83
    .line 84
    invoke-virtual {v6, v8}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 85
    .line 86
    .line 87
    move-result-object v9

    .line 88
    add-int/lit8 v8, v8, 0x1

    .line 89
    .line 90
    check-cast v9, Lׅ/d32;

    .line 91
    .line 92
    invoke-virtual {v9, v2}, Lׅ/d32;->С(Landroid/view/View;)V

    .line 93
    .line 94
    .line 95
    goto :goto_1

    .line 96
    :cond_3
    new-instance v4, Ljava/util/ArrayList;

    .line 97
    .line 98
    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 99
    .line 100
    .line 101
    iput-object v4, v1, Lׅ/d32;->p:Ljava/util/ArrayList;

    .line 102
    .line 103
    new-instance v4, Ljava/util/ArrayList;

    .line 104
    .line 105
    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 106
    .line 107
    .line 108
    iput-object v4, v1, Lׅ/d32;->О:Ljava/util/ArrayList;

    .line 109
    .line 110
    iget-object v4, v1, Lׅ/d32;->H:Lׅ/p01;

    .line 111
    .line 112
    iget-object v6, v1, Lׅ/d32;->Р:Lׅ/p01;

    .line 113
    .line 114
    new-instance v8, Lׅ/h9;

    .line 115
    .line 116
    iget-object v9, v4, Lׅ/p01;->A:Ljava/lang/Object;

    .line 117
    .line 118
    check-cast v9, Lׅ/h9;

    .line 119
    .line 120
    invoke-direct {v8, v9}, Lׅ/h9;-><init>(Lׅ/wu1;)V

    .line 121
    .line 122
    .line 123
    new-instance v9, Lׅ/h9;

    .line 124
    .line 125
    iget-object v10, v6, Lׅ/p01;->A:Ljava/lang/Object;

    .line 126
    .line 127
    check-cast v10, Lׅ/h9;

    .line 128
    .line 129
    invoke-direct {v9, v10}, Lׅ/h9;-><init>(Lׅ/wu1;)V

    .line 130
    .line 131
    .line 132
    const/4 v10, 0x0

    .line 133
    :goto_2
    iget-object v11, v1, Lׅ/d32;->р:[I

    .line 134
    .line 135
    array-length v12, v11

    .line 136
    if-ge v10, v12, :cond_f

    .line 137
    .line 138
    aget v11, v11, v10

    .line 139
    .line 140
    if-eq v11, v7, :cond_c

    .line 141
    .line 142
    const/4 v12, 0x2

    .line 143
    if-eq v11, v12, :cond_a

    .line 144
    .line 145
    const/4 v12, 0x3

    .line 146
    if-eq v11, v12, :cond_8

    .line 147
    .line 148
    const/4 v12, 0x4

    .line 149
    if-eq v11, v12, :cond_4

    .line 150
    .line 151
    move-object v5, v6

    .line 152
    const/16 v18, 0x1

    .line 153
    .line 154
    goto/16 :goto_9

    .line 155
    .line 156
    :cond_4
    iget-object v11, v4, Lׅ/p01;->x:Ljava/lang/Object;

    .line 157
    .line 158
    check-cast v11, Lׅ/hn0;

    .line 159
    .line 160
    iget-object v12, v6, Lׅ/p01;->x:Ljava/lang/Object;

    .line 161
    .line 162
    check-cast v12, Lׅ/hn0;

    .line 163
    .line 164
    invoke-virtual {v11}, Lׅ/hn0;->x()I

    .line 165
    .line 166
    .line 167
    move-result v13

    .line 168
    const/4 v14, 0x0

    .line 169
    :goto_3
    if-ge v14, v13, :cond_7

    .line 170
    .line 171
    invoke-virtual {v11, v14}, Lׅ/hn0;->y(I)Ljava/lang/Object;

    .line 172
    .line 173
    .line 174
    move-result-object v15

    .line 175
    check-cast v15, Landroid/view/View;

    .line 176
    .line 177
    if-eqz v15, :cond_6

    .line 178
    .line 179
    invoke-virtual {v1, v15}, Lׅ/d32;->О(Landroid/view/View;)Z

    .line 180
    .line 181
    .line 182
    move-result v16

    .line 183
    if-eqz v16, :cond_6

    .line 184
    .line 185
    move-object/from16 v17, v6

    .line 186
    .line 187
    invoke-virtual {v11, v14}, Lׅ/hn0;->Х(I)J

    .line 188
    .line 189
    .line 190
    move-result-wide v5

    .line 191
    invoke-virtual {v12, v5, v6}, Lׅ/hn0;->A(J)Ljava/lang/Object;

    .line 192
    .line 193
    .line 194
    move-result-object v5

    .line 195
    check-cast v5, Landroid/view/View;

    .line 196
    .line 197
    if-eqz v5, :cond_5

    .line 198
    .line 199
    invoke-virtual {v1, v5}, Lׅ/d32;->О(Landroid/view/View;)Z

    .line 200
    .line 201
    .line 202
    move-result v6

    .line 203
    if-eqz v6, :cond_5

    .line 204
    .line 205
    invoke-virtual {v8, v15}, Lׅ/wu1;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 206
    .line 207
    .line 208
    move-result-object v6

    .line 209
    check-cast v6, Lׅ/p32;

    .line 210
    .line 211
    invoke-virtual {v9, v5}, Lׅ/wu1;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 212
    .line 213
    .line 214
    move-result-object v18

    .line 215
    move-object/from16 v3, v18

    .line 216
    .line 217
    check-cast v3, Lׅ/p32;

    .line 218
    .line 219
    if-eqz v6, :cond_5

    .line 220
    .line 221
    if-eqz v3, :cond_5

    .line 222
    .line 223
    const/16 v18, 0x1

    .line 224
    .line 225
    iget-object v7, v1, Lׅ/d32;->p:Ljava/util/ArrayList;

    .line 226
    .line 227
    invoke-virtual {v7, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 228
    .line 229
    .line 230
    iget-object v6, v1, Lׅ/d32;->О:Ljava/util/ArrayList;

    .line 231
    .line 232
    invoke-virtual {v6, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 233
    .line 234
    .line 235
    invoke-virtual {v8, v15}, Lׅ/wu1;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 236
    .line 237
    .line 238
    invoke-virtual {v9, v5}, Lׅ/wu1;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 239
    .line 240
    .line 241
    goto :goto_5

    .line 242
    :cond_5
    :goto_4
    const/16 v18, 0x1

    .line 243
    .line 244
    goto :goto_5

    .line 245
    :cond_6
    move-object/from16 v17, v6

    .line 246
    .line 247
    goto :goto_4

    .line 248
    :goto_5
    add-int/lit8 v14, v14, 0x1

    .line 249
    .line 250
    move-object/from16 v6, v17

    .line 251
    .line 252
    const/4 v3, 0x0

    .line 253
    const/4 v7, 0x1

    .line 254
    goto :goto_3

    .line 255
    :cond_7
    const/16 v18, 0x1

    .line 256
    .line 257
    move-object v5, v6

    .line 258
    goto/16 :goto_9

    .line 259
    .line 260
    :cond_8
    move-object/from16 v17, v6

    .line 261
    .line 262
    const/16 v18, 0x1

    .line 263
    .line 264
    iget-object v3, v4, Lׅ/p01;->X:Ljava/lang/Object;

    .line 265
    .line 266
    check-cast v3, Landroid/util/SparseArray;

    .line 267
    .line 268
    move-object/from16 v5, v17

    .line 269
    .line 270
    iget-object v6, v5, Lׅ/p01;->X:Ljava/lang/Object;

    .line 271
    .line 272
    check-cast v6, Landroid/util/SparseArray;

    .line 273
    .line 274
    invoke-virtual {v3}, Landroid/util/SparseArray;->size()I

    .line 275
    .line 276
    .line 277
    move-result v7

    .line 278
    const/4 v11, 0x0

    .line 279
    :goto_6
    if-ge v11, v7, :cond_e

    .line 280
    .line 281
    invoke-virtual {v3, v11}, Landroid/util/SparseArray;->valueAt(I)Ljava/lang/Object;

    .line 282
    .line 283
    .line 284
    move-result-object v12

    .line 285
    check-cast v12, Landroid/view/View;

    .line 286
    .line 287
    if-eqz v12, :cond_9

    .line 288
    .line 289
    invoke-virtual {v1, v12}, Lׅ/d32;->О(Landroid/view/View;)Z

    .line 290
    .line 291
    .line 292
    move-result v13

    .line 293
    if-eqz v13, :cond_9

    .line 294
    .line 295
    invoke-virtual {v3, v11}, Landroid/util/SparseArray;->keyAt(I)I

    .line 296
    .line 297
    .line 298
    move-result v13

    .line 299
    invoke-virtual {v6, v13}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 300
    .line 301
    .line 302
    move-result-object v13

    .line 303
    check-cast v13, Landroid/view/View;

    .line 304
    .line 305
    if-eqz v13, :cond_9

    .line 306
    .line 307
    invoke-virtual {v1, v13}, Lׅ/d32;->О(Landroid/view/View;)Z

    .line 308
    .line 309
    .line 310
    move-result v14

    .line 311
    if-eqz v14, :cond_9

    .line 312
    .line 313
    invoke-virtual {v8, v12}, Lׅ/wu1;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 314
    .line 315
    .line 316
    move-result-object v14

    .line 317
    check-cast v14, Lׅ/p32;

    .line 318
    .line 319
    invoke-virtual {v9, v13}, Lׅ/wu1;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 320
    .line 321
    .line 322
    move-result-object v15

    .line 323
    check-cast v15, Lׅ/p32;

    .line 324
    .line 325
    if-eqz v14, :cond_9

    .line 326
    .line 327
    if-eqz v15, :cond_9

    .line 328
    .line 329
    iget-object v0, v1, Lׅ/d32;->p:Ljava/util/ArrayList;

    .line 330
    .line 331
    invoke-virtual {v0, v14}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 332
    .line 333
    .line 334
    iget-object v0, v1, Lׅ/d32;->О:Ljava/util/ArrayList;

    .line 335
    .line 336
    invoke-virtual {v0, v15}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 337
    .line 338
    .line 339
    invoke-virtual {v8, v12}, Lׅ/wu1;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 340
    .line 341
    .line 342
    invoke-virtual {v9, v13}, Lׅ/wu1;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 343
    .line 344
    .line 345
    :cond_9
    add-int/lit8 v11, v11, 0x1

    .line 346
    .line 347
    move-object/from16 v0, p0

    .line 348
    .line 349
    goto :goto_6

    .line 350
    :cond_a
    move-object v5, v6

    .line 351
    const/16 v18, 0x1

    .line 352
    .line 353
    iget-object v0, v4, Lׅ/p01;->y:Ljava/lang/Object;

    .line 354
    .line 355
    check-cast v0, Lׅ/h9;

    .line 356
    .line 357
    iget-object v3, v5, Lׅ/p01;->y:Ljava/lang/Object;

    .line 358
    .line 359
    check-cast v3, Lׅ/h9;

    .line 360
    .line 361
    iget v6, v0, Lׅ/wu1;->X:I

    .line 362
    .line 363
    const/4 v7, 0x0

    .line 364
    :goto_7
    if-ge v7, v6, :cond_e

    .line 365
    .line 366
    invoke-virtual {v0, v7}, Lׅ/wu1;->y(I)Ljava/lang/Object;

    .line 367
    .line 368
    .line 369
    move-result-object v11

    .line 370
    check-cast v11, Landroid/view/View;

    .line 371
    .line 372
    if-eqz v11, :cond_b

    .line 373
    .line 374
    invoke-virtual {v1, v11}, Lׅ/d32;->О(Landroid/view/View;)Z

    .line 375
    .line 376
    .line 377
    move-result v12

    .line 378
    if-eqz v12, :cond_b

    .line 379
    .line 380
    invoke-virtual {v0, v7}, Lׅ/wu1;->Х(I)Ljava/lang/Object;

    .line 381
    .line 382
    .line 383
    move-result-object v12

    .line 384
    invoke-virtual {v3, v12}, Lׅ/wu1;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 385
    .line 386
    .line 387
    move-result-object v12

    .line 388
    check-cast v12, Landroid/view/View;

    .line 389
    .line 390
    if-eqz v12, :cond_b

    .line 391
    .line 392
    invoke-virtual {v1, v12}, Lׅ/d32;->О(Landroid/view/View;)Z

    .line 393
    .line 394
    .line 395
    move-result v13

    .line 396
    if-eqz v13, :cond_b

    .line 397
    .line 398
    invoke-virtual {v8, v11}, Lׅ/wu1;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 399
    .line 400
    .line 401
    move-result-object v13

    .line 402
    check-cast v13, Lׅ/p32;

    .line 403
    .line 404
    invoke-virtual {v9, v12}, Lׅ/wu1;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 405
    .line 406
    .line 407
    move-result-object v14

    .line 408
    check-cast v14, Lׅ/p32;

    .line 409
    .line 410
    if-eqz v13, :cond_b

    .line 411
    .line 412
    if-eqz v14, :cond_b

    .line 413
    .line 414
    iget-object v15, v1, Lׅ/d32;->p:Ljava/util/ArrayList;

    .line 415
    .line 416
    invoke-virtual {v15, v13}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 417
    .line 418
    .line 419
    iget-object v13, v1, Lׅ/d32;->О:Ljava/util/ArrayList;

    .line 420
    .line 421
    invoke-virtual {v13, v14}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 422
    .line 423
    .line 424
    invoke-virtual {v8, v11}, Lׅ/wu1;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 425
    .line 426
    .line 427
    invoke-virtual {v9, v12}, Lׅ/wu1;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 428
    .line 429
    .line 430
    :cond_b
    add-int/lit8 v7, v7, 0x1

    .line 431
    .line 432
    goto :goto_7

    .line 433
    :cond_c
    move-object v5, v6

    .line 434
    const/16 v18, 0x1

    .line 435
    .line 436
    iget v0, v8, Lׅ/wu1;->X:I

    .line 437
    .line 438
    add-int/lit8 v0, v0, -0x1

    .line 439
    .line 440
    :goto_8
    if-ltz v0, :cond_e

    .line 441
    .line 442
    invoke-virtual {v8, v0}, Lׅ/wu1;->Х(I)Ljava/lang/Object;

    .line 443
    .line 444
    .line 445
    move-result-object v3

    .line 446
    check-cast v3, Landroid/view/View;

    .line 447
    .line 448
    if-eqz v3, :cond_d

    .line 449
    .line 450
    invoke-virtual {v1, v3}, Lׅ/d32;->О(Landroid/view/View;)Z

    .line 451
    .line 452
    .line 453
    move-result v6

    .line 454
    if-eqz v6, :cond_d

    .line 455
    .line 456
    invoke-virtual {v9, v3}, Lׅ/wu1;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 457
    .line 458
    .line 459
    move-result-object v3

    .line 460
    check-cast v3, Lׅ/p32;

    .line 461
    .line 462
    if-eqz v3, :cond_d

    .line 463
    .line 464
    iget-object v6, v3, Lׅ/p32;->B:Landroid/view/View;

    .line 465
    .line 466
    invoke-virtual {v1, v6}, Lׅ/d32;->О(Landroid/view/View;)Z

    .line 467
    .line 468
    .line 469
    move-result v6

    .line 470
    if-eqz v6, :cond_d

    .line 471
    .line 472
    invoke-virtual {v8, v0}, Lׅ/wu1;->X(I)Ljava/lang/Object;

    .line 473
    .line 474
    .line 475
    move-result-object v6

    .line 476
    check-cast v6, Lׅ/p32;

    .line 477
    .line 478
    iget-object v7, v1, Lׅ/d32;->p:Ljava/util/ArrayList;

    .line 479
    .line 480
    invoke-virtual {v7, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 481
    .line 482
    .line 483
    iget-object v6, v1, Lׅ/d32;->О:Ljava/util/ArrayList;

    .line 484
    .line 485
    invoke-virtual {v6, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 486
    .line 487
    .line 488
    :cond_d
    add-int/lit8 v0, v0, -0x1

    .line 489
    .line 490
    goto :goto_8

    .line 491
    :cond_e
    :goto_9
    add-int/lit8 v10, v10, 0x1

    .line 492
    .line 493
    move-object/from16 v0, p0

    .line 494
    .line 495
    move-object v6, v5

    .line 496
    const/4 v3, 0x0

    .line 497
    const/4 v7, 0x1

    .line 498
    goto/16 :goto_2

    .line 499
    .line 500
    :cond_f
    const/16 v18, 0x1

    .line 501
    .line 502
    const/4 v0, 0x0

    .line 503
    :goto_a
    iget v3, v8, Lׅ/wu1;->X:I

    .line 504
    .line 505
    if-ge v0, v3, :cond_11

    .line 506
    .line 507
    invoke-virtual {v8, v0}, Lׅ/wu1;->y(I)Ljava/lang/Object;

    .line 508
    .line 509
    .line 510
    move-result-object v3

    .line 511
    check-cast v3, Lׅ/p32;

    .line 512
    .line 513
    iget-object v4, v3, Lׅ/p32;->B:Landroid/view/View;

    .line 514
    .line 515
    invoke-virtual {v1, v4}, Lׅ/d32;->О(Landroid/view/View;)Z

    .line 516
    .line 517
    .line 518
    move-result v4

    .line 519
    if-eqz v4, :cond_10

    .line 520
    .line 521
    iget-object v4, v1, Lׅ/d32;->p:Ljava/util/ArrayList;

    .line 522
    .line 523
    invoke-virtual {v4, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 524
    .line 525
    .line 526
    iget-object v3, v1, Lׅ/d32;->О:Ljava/util/ArrayList;

    .line 527
    .line 528
    const/4 v4, 0x0

    .line 529
    invoke-virtual {v3, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 530
    .line 531
    .line 532
    :cond_10
    add-int/lit8 v0, v0, 0x1

    .line 533
    .line 534
    goto :goto_a

    .line 535
    :cond_11
    const/4 v3, 0x0

    .line 536
    :goto_b
    iget v0, v9, Lׅ/wu1;->X:I

    .line 537
    .line 538
    if-ge v3, v0, :cond_13

    .line 539
    .line 540
    invoke-virtual {v9, v3}, Lׅ/wu1;->y(I)Ljava/lang/Object;

    .line 541
    .line 542
    .line 543
    move-result-object v0

    .line 544
    check-cast v0, Lׅ/p32;

    .line 545
    .line 546
    iget-object v4, v0, Lׅ/p32;->B:Landroid/view/View;

    .line 547
    .line 548
    invoke-virtual {v1, v4}, Lׅ/d32;->О(Landroid/view/View;)Z

    .line 549
    .line 550
    .line 551
    move-result v4

    .line 552
    if-eqz v4, :cond_12

    .line 553
    .line 554
    iget-object v4, v1, Lׅ/d32;->О:Ljava/util/ArrayList;

    .line 555
    .line 556
    invoke-virtual {v4, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 557
    .line 558
    .line 559
    iget-object v0, v1, Lׅ/d32;->p:Ljava/util/ArrayList;

    .line 560
    .line 561
    const/4 v4, 0x0

    .line 562
    invoke-virtual {v0, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 563
    .line 564
    .line 565
    goto :goto_c

    .line 566
    :cond_12
    const/4 v4, 0x0

    .line 567
    :goto_c
    add-int/lit8 v3, v3, 0x1

    .line 568
    .line 569
    goto :goto_b

    .line 570
    :cond_13
    invoke-static {}, Lׅ/d32;->Р()Lׅ/h9;

    .line 571
    .line 572
    .line 573
    move-result-object v0

    .line 574
    iget v3, v0, Lׅ/wu1;->X:I

    .line 575
    .line 576
    sget-object v4, Lׅ/h82;->В:Lׅ/j82;

    .line 577
    .line 578
    invoke-virtual {v2}, Landroid/view/View;->getWindowId()Landroid/view/WindowId;

    .line 579
    .line 580
    .line 581
    move-result-object v4

    .line 582
    add-int/lit8 v3, v3, -0x1

    .line 583
    .line 584
    :goto_d
    if-ltz v3, :cond_19

    .line 585
    .line 586
    invoke-virtual {v0, v3}, Lׅ/wu1;->Х(I)Ljava/lang/Object;

    .line 587
    .line 588
    .line 589
    move-result-object v5

    .line 590
    check-cast v5, Landroid/animation/Animator;

    .line 591
    .line 592
    if-eqz v5, :cond_18

    .line 593
    .line 594
    invoke-virtual {v0, v5}, Lׅ/wu1;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 595
    .line 596
    .line 597
    move-result-object v6

    .line 598
    check-cast v6, Lׅ/b32;

    .line 599
    .line 600
    if-eqz v6, :cond_18

    .line 601
    .line 602
    iget-object v7, v6, Lׅ/b32;->В:Landroid/view/View;

    .line 603
    .line 604
    if-eqz v7, :cond_18

    .line 605
    .line 606
    iget-object v8, v6, Lׅ/b32;->A:Lׅ/ea2;

    .line 607
    .line 608
    iget-object v8, v8, Lׅ/ea2;->В:Landroid/view/WindowId;

    .line 609
    .line 610
    invoke-virtual {v8, v4}, Landroid/view/WindowId;->equals(Ljava/lang/Object;)Z

    .line 611
    .line 612
    .line 613
    move-result v8

    .line 614
    if-eqz v8, :cond_18

    .line 615
    .line 616
    iget-object v8, v6, Lׅ/b32;->А:Lׅ/p32;

    .line 617
    .line 618
    const/4 v9, 0x1

    .line 619
    invoke-virtual {v1, v7, v9}, Lׅ/d32;->р(Landroid/view/View;Z)Lׅ/p32;

    .line 620
    .line 621
    .line 622
    move-result-object v10

    .line 623
    invoke-virtual {v1, v7, v9}, Lׅ/d32;->H(Landroid/view/View;Z)Lׅ/p32;

    .line 624
    .line 625
    .line 626
    move-result-object v11

    .line 627
    if-nez v10, :cond_14

    .line 628
    .line 629
    if-nez v11, :cond_14

    .line 630
    .line 631
    iget-object v9, v1, Lׅ/d32;->Р:Lׅ/p01;

    .line 632
    .line 633
    iget-object v9, v9, Lׅ/p01;->A:Ljava/lang/Object;

    .line 634
    .line 635
    check-cast v9, Lׅ/h9;

    .line 636
    .line 637
    invoke-virtual {v9, v7}, Lׅ/wu1;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 638
    .line 639
    .line 640
    move-result-object v7

    .line 641
    move-object v11, v7

    .line 642
    check-cast v11, Lׅ/p32;

    .line 643
    .line 644
    :cond_14
    if-nez v10, :cond_15

    .line 645
    .line 646
    if-eqz v11, :cond_18

    .line 647
    .line 648
    :cond_15
    iget-object v6, v6, Lׅ/b32;->х:Lׅ/d32;

    .line 649
    .line 650
    invoke-virtual {v6, v8, v11}, Lׅ/d32;->p(Lׅ/p32;Lׅ/p32;)Z

    .line 651
    .line 652
    .line 653
    move-result v6

    .line 654
    if-eqz v6, :cond_18

    .line 655
    .line 656
    invoke-virtual {v5}, Landroid/animation/Animator;->isRunning()Z

    .line 657
    .line 658
    .line 659
    move-result v6

    .line 660
    if-nez v6, :cond_17

    .line 661
    .line 662
    invoke-virtual {v5}, Landroid/animation/Animator;->isStarted()Z

    .line 663
    .line 664
    .line 665
    move-result v6

    .line 666
    if-eqz v6, :cond_16

    .line 667
    .line 668
    goto :goto_e

    .line 669
    :cond_16
    invoke-virtual {v0, v5}, Lׅ/wu1;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 670
    .line 671
    .line 672
    goto :goto_f

    .line 673
    :cond_17
    :goto_e
    invoke-virtual {v5}, Landroid/animation/Animator;->cancel()V

    .line 674
    .line 675
    .line 676
    :cond_18
    :goto_f
    add-int/lit8 v3, v3, -0x1

    .line 677
    .line 678
    const/16 v18, 0x1

    .line 679
    .line 680
    goto :goto_d

    .line 681
    :cond_19
    iget-object v3, v1, Lׅ/d32;->H:Lׅ/p01;

    .line 682
    .line 683
    iget-object v4, v1, Lׅ/d32;->Р:Lׅ/p01;

    .line 684
    .line 685
    iget-object v5, v1, Lׅ/d32;->p:Ljava/util/ArrayList;

    .line 686
    .line 687
    iget-object v6, v1, Lׅ/d32;->О:Ljava/util/ArrayList;

    .line 688
    .line 689
    invoke-virtual/range {v1 .. v6}, Lׅ/d32;->K(Landroid/view/ViewGroup;Lׅ/p01;Lׅ/p01;Ljava/util/ArrayList;Ljava/util/ArrayList;)V

    .line 690
    .line 691
    .line 692
    invoke-virtual {v1}, Lׅ/d32;->c()V

    .line 693
    .line 694
    .line 695
    const/16 v18, 0x1

    .line 696
    .line 697
    return v18
.end method

.method public final onViewAttachedToWindow(Landroid/view/View;)V
    .locals 0

    .line 1
    return-void
.end method

.method public final onViewDetachedFromWindow(Landroid/view/View;)V
    .locals 4

    .line 1
    iget-object p1, p0, Lׅ/h32;->A:Landroid/view/ViewGroup;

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
    sget-object v0, Lׅ/m32;->А:Ljava/util/ArrayList;

    .line 14
    .line 15
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    .line 16
    .line 17
    .line 18
    invoke-static {}, Lׅ/m32;->B()Lׅ/h9;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    invoke-virtual {v0, p1}, Lׅ/wu1;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    check-cast v0, Ljava/util/ArrayList;

    .line 27
    .line 28
    if-eqz v0, :cond_0

    .line 29
    .line 30
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 31
    .line 32
    .line 33
    move-result v1

    .line 34
    if-lez v1, :cond_0

    .line 35
    .line 36
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 37
    .line 38
    .line 39
    move-result v1

    .line 40
    const/4 v2, 0x0

    .line 41
    :goto_0
    if-ge v2, v1, :cond_0

    .line 42
    .line 43
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    move-result-object v3

    .line 47
    add-int/lit8 v2, v2, 0x1

    .line 48
    .line 49
    check-cast v3, Lׅ/d32;

    .line 50
    .line 51
    invoke-virtual {v3, p1}, Lׅ/d32;->С(Landroid/view/View;)V

    .line 52
    .line 53
    .line 54
    goto :goto_0

    .line 55
    :cond_0
    iget-object p1, p0, Lׅ/h32;->B:Lׅ/d32;

    .line 56
    .line 57
    const/4 v0, 0x1

    .line 58
    invoke-virtual {p1, v0}, Lׅ/d32;->y(Z)V

    .line 59
    .line 60
    .line 61
    return-void
.end method
