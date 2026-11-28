.class public final Lׅ/k9;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public A:I

.field public final synthetic B:I

.field public final synthetic X:Ljava/lang/Object;

.field public final synthetic x:Ljava/lang/Object;

.field public final synthetic y:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(IILjava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput p2, p0, Lׅ/k9;->B:I

    iput-object p3, p0, Lׅ/k9;->y:Ljava/lang/Object;

    iput-object p4, p0, Lׅ/k9;->X:Ljava/lang/Object;

    iput-object p5, p0, Lׅ/k9;->x:Ljava/lang/Object;

    iput p1, p0, Lׅ/k9;->A:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>(Lׅ/ka1;Ljava/lang/ref/WeakReference;[I)V
    .locals 1

    const/4 v0, 0x1

    iput v0, p0, Lׅ/k9;->B:I

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lׅ/k9;->y:Ljava/lang/Object;

    iput-object p2, p0, Lׅ/k9;->X:Ljava/lang/Object;

    iput-object p3, p0, Lׅ/k9;->x:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 24

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget v1, v0, Lׅ/k9;->B:I

    .line 4
    .line 5
    packed-switch v1, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    iget-object v1, v0, Lׅ/k9;->x:Ljava/lang/Object;

    .line 9
    .line 10
    check-cast v1, Landroid/view/View;

    .line 11
    .line 12
    iget-object v2, v0, Lׅ/k9;->y:Ljava/lang/Object;

    .line 13
    .line 14
    check-cast v2, Lׅ/yq1;

    .line 15
    .line 16
    iget-boolean v3, v2, Lׅ/yq1;->с:Z

    .line 17
    .line 18
    if-eqz v3, :cond_0

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    iget-object v3, v2, Lׅ/yq1;->B:Landroid/os/Handler;

    .line 22
    .line 23
    invoke-virtual {v3, v0}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 24
    .line 25
    .line 26
    iget-object v2, v2, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 27
    .line 28
    iget-object v3, v0, Lׅ/k9;->X:Ljava/lang/Object;

    .line 29
    .line 30
    check-cast v3, Lcom/maxmpz/audioplayer/preference/RawTextPreference;

    .line 31
    .line 32
    invoke-virtual {v2, v3}, Landroid/preference/PreferenceGroup;->removePreference(Landroid/preference/Preference;)Z

    .line 33
    .line 34
    .line 35
    invoke-virtual {v1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 36
    .line 37
    .line 38
    move-result-object v2

    .line 39
    iget v3, v0, Lׅ/k9;->A:I

    .line 40
    .line 41
    iput v3, v2, Landroid/view/ViewGroup$LayoutParams;->height:I

    .line 42
    .line 43
    const/4 v2, 0x0

    .line 44
    invoke-virtual {v1, v2}, Landroid/view/View;->setHasTransientState(Z)V

    .line 45
    .line 46
    .line 47
    :goto_0
    return-void

    .line 48
    :pswitch_0
    iget-object v1, v0, Lׅ/k9;->x:Ljava/lang/Object;

    .line 49
    .line 50
    check-cast v1, [I

    .line 51
    .line 52
    iget-object v2, v0, Lׅ/k9;->X:Ljava/lang/Object;

    .line 53
    .line 54
    check-cast v2, Ljava/lang/ref/WeakReference;

    .line 55
    .line 56
    invoke-virtual {v2}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 57
    .line 58
    .line 59
    move-result-object v2

    .line 60
    check-cast v2, Landroid/view/View;

    .line 61
    .line 62
    if-eqz v2, :cond_5

    .line 63
    .line 64
    invoke-virtual {v2}, Landroid/view/View;->getWindowToken()Landroid/os/IBinder;

    .line 65
    .line 66
    .line 67
    move-result-object v3

    .line 68
    if-nez v3, :cond_1

    .line 69
    .line 70
    goto :goto_3

    .line 71
    :cond_1
    iget v3, v0, Lׅ/k9;->A:I

    .line 72
    .line 73
    aget v4, v1, v3

    .line 74
    .line 75
    add-int/lit8 v5, v3, 0x1

    .line 76
    .line 77
    aget v6, v1, v5

    .line 78
    .line 79
    const/4 v7, 0x1

    .line 80
    invoke-static {v7, v6}, Ljava/lang/Math;->min(II)I

    .line 81
    .line 82
    .line 83
    move-result v7

    .line 84
    sub-int/2addr v6, v7

    .line 85
    aput v6, v1, v5

    .line 86
    .line 87
    const/4 v8, 0x0

    .line 88
    if-lez v7, :cond_4

    .line 89
    .line 90
    iget-object v9, v0, Lׅ/k9;->y:Ljava/lang/Object;

    .line 91
    .line 92
    check-cast v9, Lׅ/ka1;

    .line 93
    .line 94
    iget-object v10, v9, Lׅ/ka1;->A:Ljava/lang/Object;

    .line 95
    .line 96
    check-cast v10, Lׅ/u62;

    .line 97
    .line 98
    const/4 v11, 0x0

    .line 99
    :goto_1
    if-ge v11, v7, :cond_3

    .line 100
    .line 101
    iget-object v12, v9, Lׅ/ka1;->X:Ljava/lang/Object;

    .line 102
    .line 103
    check-cast v12, Lׅ/c4;

    .line 104
    .line 105
    invoke-virtual {v12, v4}, Lׅ/c4;->о(I)Landroid/view/View;

    .line 106
    .line 107
    .line 108
    move-result-object v12

    .line 109
    invoke-virtual {v10, v12}, Lׅ/u62;->В(Landroid/view/View;)V

    .line 110
    .line 111
    .line 112
    const/4 v13, 0x4

    .line 113
    invoke-virtual {v12, v13}, Landroid/view/View;->setVisibility(I)V

    .line 114
    .line 115
    .line 116
    invoke-virtual {v10, v12, v4}, Lׅ/u62;->А(Landroid/view/View;I)Z

    .line 117
    .line 118
    .line 119
    move-result v12

    .line 120
    if-nez v12, :cond_2

    .line 121
    .line 122
    goto :goto_2

    .line 123
    :cond_2
    add-int/lit8 v11, v11, 0x1

    .line 124
    .line 125
    goto :goto_1

    .line 126
    :cond_3
    if-lez v6, :cond_4

    .line 127
    .line 128
    invoke-virtual {v2, v0}, Landroid/view/View;->postOnAnimation(Ljava/lang/Runnable;)V

    .line 129
    .line 130
    .line 131
    goto :goto_3

    .line 132
    :cond_4
    :goto_2
    aput v8, v1, v5

    .line 133
    .line 134
    add-int/lit8 v3, v3, 0x2

    .line 135
    .line 136
    array-length v1, v1

    .line 137
    if-ge v3, v1, :cond_5

    .line 138
    .line 139
    iput v3, v0, Lׅ/k9;->A:I

    .line 140
    .line 141
    invoke-virtual {v2, v0}, Landroid/view/View;->postOnAnimation(Ljava/lang/Runnable;)V

    .line 142
    .line 143
    .line 144
    :cond_5
    :goto_3
    return-void

    .line 145
    :pswitch_1
    new-instance v1, Lׅ/z4;

    .line 146
    .line 147
    const/16 v2, 0x9

    .line 148
    .line 149
    invoke-direct {v1, v2, v0}, Lׅ/z4;-><init>(ILjava/lang/Object;)V

    .line 150
    .line 151
    .line 152
    iget-object v2, v0, Lׅ/k9;->X:Ljava/lang/Object;

    .line 153
    .line 154
    check-cast v2, Ljava/util/List;

    .line 155
    .line 156
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 157
    .line 158
    .line 159
    move-result v2

    .line 160
    iget-object v3, v0, Lׅ/k9;->x:Ljava/lang/Object;

    .line 161
    .line 162
    check-cast v3, Ljava/util/List;

    .line 163
    .line 164
    invoke-interface {v3}, Ljava/util/List;->size()I

    .line 165
    .line 166
    .line 167
    move-result v3

    .line 168
    new-instance v4, Ljava/util/ArrayList;

    .line 169
    .line 170
    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 171
    .line 172
    .line 173
    new-instance v5, Ljava/util/ArrayList;

    .line 174
    .line 175
    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    .line 176
    .line 177
    .line 178
    new-instance v6, Lׅ/ut;

    .line 179
    .line 180
    invoke-direct {v6}, Ljava/lang/Object;-><init>()V

    .line 181
    .line 182
    .line 183
    const/4 v7, 0x0

    .line 184
    iput v7, v6, Lׅ/ut;->В:I

    .line 185
    .line 186
    iput v2, v6, Lׅ/ut;->B:I

    .line 187
    .line 188
    iput v7, v6, Lׅ/ut;->А:I

    .line 189
    .line 190
    iput v3, v6, Lׅ/ut;->A:I

    .line 191
    .line 192
    invoke-virtual {v5, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 193
    .line 194
    .line 195
    add-int/2addr v2, v3

    .line 196
    const/4 v3, 0x1

    .line 197
    add-int/2addr v2, v3

    .line 198
    div-int/lit8 v2, v2, 0x2

    .line 199
    .line 200
    mul-int/lit8 v2, v2, 0x2

    .line 201
    .line 202
    add-int/2addr v2, v3

    .line 203
    new-array v6, v2, [I

    .line 204
    .line 205
    div-int/lit8 v8, v2, 0x2

    .line 206
    .line 207
    new-array v2, v2, [I

    .line 208
    .line 209
    new-instance v9, Ljava/util/ArrayList;

    .line 210
    .line 211
    invoke-direct {v9}, Ljava/util/ArrayList;-><init>()V

    .line 212
    .line 213
    .line 214
    :goto_4
    invoke-virtual {v5}, Ljava/util/ArrayList;->isEmpty()Z

    .line 215
    .line 216
    .line 217
    move-result v10

    .line 218
    if-nez v10, :cond_23

    .line 219
    .line 220
    invoke-virtual {v5}, Ljava/util/ArrayList;->size()I

    .line 221
    .line 222
    .line 223
    move-result v10

    .line 224
    sub-int/2addr v10, v3

    .line 225
    invoke-virtual {v5, v10}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    .line 226
    .line 227
    .line 228
    move-result-object v10

    .line 229
    check-cast v10, Lׅ/ut;

    .line 230
    .line 231
    invoke-virtual {v10}, Lׅ/ut;->B()I

    .line 232
    .line 233
    .line 234
    move-result v11

    .line 235
    if-lt v11, v3, :cond_1c

    .line 236
    .line 237
    invoke-virtual {v10}, Lׅ/ut;->В()I

    .line 238
    .line 239
    .line 240
    move-result v11

    .line 241
    if-ge v11, v3, :cond_6

    .line 242
    .line 243
    goto/16 :goto_19

    .line 244
    .line 245
    :cond_6
    invoke-virtual {v10}, Lׅ/ut;->B()I

    .line 246
    .line 247
    .line 248
    move-result v11

    .line 249
    invoke-virtual {v10}, Lׅ/ut;->В()I

    .line 250
    .line 251
    .line 252
    move-result v13

    .line 253
    add-int/2addr v13, v11

    .line 254
    add-int/2addr v13, v3

    .line 255
    div-int/lit8 v13, v13, 0x2

    .line 256
    .line 257
    iget v11, v10, Lׅ/ut;->В:I

    .line 258
    .line 259
    add-int v14, v3, v8

    .line 260
    .line 261
    aput v11, v6, v14

    .line 262
    .line 263
    iget v11, v10, Lׅ/ut;->B:I

    .line 264
    .line 265
    aput v11, v2, v14

    .line 266
    .line 267
    const/4 v11, 0x0

    .line 268
    :goto_5
    if-ge v11, v13, :cond_1c

    .line 269
    .line 270
    invoke-virtual {v10}, Lׅ/ut;->B()I

    .line 271
    .line 272
    .line 273
    move-result v14

    .line 274
    invoke-virtual {v10}, Lׅ/ut;->В()I

    .line 275
    .line 276
    .line 277
    move-result v15

    .line 278
    sub-int/2addr v14, v15

    .line 279
    invoke-static {v14}, Ljava/lang/Math;->abs(I)I

    .line 280
    .line 281
    .line 282
    move-result v14

    .line 283
    rem-int/lit8 v14, v14, 0x2

    .line 284
    .line 285
    if-ne v14, v3, :cond_7

    .line 286
    .line 287
    const/4 v14, 0x1

    .line 288
    goto :goto_6

    .line 289
    :cond_7
    const/4 v14, 0x0

    .line 290
    :goto_6
    invoke-virtual {v10}, Lׅ/ut;->B()I

    .line 291
    .line 292
    .line 293
    move-result v15

    .line 294
    invoke-virtual {v10}, Lׅ/ut;->В()I

    .line 295
    .line 296
    .line 297
    move-result v16

    .line 298
    sub-int v15, v15, v16

    .line 299
    .line 300
    neg-int v12, v11

    .line 301
    move v3, v12

    .line 302
    :goto_7
    if-gt v3, v11, :cond_10

    .line 303
    .line 304
    if-eq v3, v12, :cond_a

    .line 305
    .line 306
    if-eq v3, v11, :cond_8

    .line 307
    .line 308
    add-int/lit8 v18, v3, 0x1

    .line 309
    .line 310
    add-int v18, v18, v8

    .line 311
    .line 312
    aget v7, v6, v18

    .line 313
    .line 314
    add-int/lit8 v18, v3, -0x1

    .line 315
    .line 316
    add-int v18, v18, v8

    .line 317
    .line 318
    move/from16 v19, v3

    .line 319
    .line 320
    aget v3, v6, v18

    .line 321
    .line 322
    if-le v7, v3, :cond_9

    .line 323
    .line 324
    goto :goto_9

    .line 325
    :cond_8
    move/from16 v19, v3

    .line 326
    .line 327
    :cond_9
    add-int/lit8 v3, v19, -0x1

    .line 328
    .line 329
    add-int/2addr v3, v8

    .line 330
    aget v3, v6, v3

    .line 331
    .line 332
    add-int/lit8 v7, v3, 0x1

    .line 333
    .line 334
    :goto_8
    move/from16 v18, v8

    .line 335
    .line 336
    goto :goto_a

    .line 337
    :cond_a
    move/from16 v19, v3

    .line 338
    .line 339
    :goto_9
    add-int/lit8 v3, v19, 0x1

    .line 340
    .line 341
    add-int/2addr v3, v8

    .line 342
    aget v3, v6, v3

    .line 343
    .line 344
    move v7, v3

    .line 345
    goto :goto_8

    .line 346
    :goto_a
    iget v8, v10, Lׅ/ut;->А:I

    .line 347
    .line 348
    move/from16 v20, v8

    .line 349
    .line 350
    iget v8, v10, Lׅ/ut;->В:I

    .line 351
    .line 352
    sub-int v8, v7, v8

    .line 353
    .line 354
    add-int v8, v8, v20

    .line 355
    .line 356
    sub-int v8, v8, v19

    .line 357
    .line 358
    if-eqz v11, :cond_c

    .line 359
    .line 360
    if-eq v7, v3, :cond_b

    .line 361
    .line 362
    goto :goto_b

    .line 363
    :cond_b
    add-int/lit8 v20, v8, -0x1

    .line 364
    .line 365
    move/from16 v23, v20

    .line 366
    .line 367
    move/from16 v20, v7

    .line 368
    .line 369
    move/from16 v7, v23

    .line 370
    .line 371
    goto :goto_c

    .line 372
    :cond_c
    :goto_b
    move/from16 v20, v7

    .line 373
    .line 374
    move v7, v8

    .line 375
    :goto_c
    move/from16 v21, v13

    .line 376
    .line 377
    move v13, v8

    .line 378
    move/from16 v8, v20

    .line 379
    .line 380
    move/from16 v20, v21

    .line 381
    .line 382
    move/from16 v21, v14

    .line 383
    .line 384
    :goto_d
    iget v14, v10, Lׅ/ut;->B:I

    .line 385
    .line 386
    if-ge v8, v14, :cond_d

    .line 387
    .line 388
    iget v14, v10, Lׅ/ut;->A:I

    .line 389
    .line 390
    if-ge v13, v14, :cond_d

    .line 391
    .line 392
    invoke-virtual {v1, v8, v13}, Lׅ/z4;->P(II)Z

    .line 393
    .line 394
    .line 395
    move-result v14

    .line 396
    if-eqz v14, :cond_d

    .line 397
    .line 398
    add-int/lit8 v8, v8, 0x1

    .line 399
    .line 400
    add-int/lit8 v13, v13, 0x1

    .line 401
    .line 402
    goto :goto_d

    .line 403
    :cond_d
    add-int v14, v19, v18

    .line 404
    .line 405
    aput v8, v6, v14

    .line 406
    .line 407
    if-eqz v21, :cond_f

    .line 408
    .line 409
    sub-int v14, v15, v19

    .line 410
    .line 411
    move/from16 v22, v15

    .line 412
    .line 413
    add-int/lit8 v15, v12, 0x1

    .line 414
    .line 415
    if-lt v14, v15, :cond_e

    .line 416
    .line 417
    add-int/lit8 v15, v11, -0x1

    .line 418
    .line 419
    if-gt v14, v15, :cond_e

    .line 420
    .line 421
    add-int v14, v14, v18

    .line 422
    .line 423
    aget v14, v2, v14

    .line 424
    .line 425
    if-gt v14, v8, :cond_e

    .line 426
    .line 427
    new-instance v14, Lׅ/vt;

    .line 428
    .line 429
    invoke-direct {v14}, Ljava/lang/Object;-><init>()V

    .line 430
    .line 431
    .line 432
    iput v3, v14, Lׅ/vt;->В:I

    .line 433
    .line 434
    iput v7, v14, Lׅ/vt;->B:I

    .line 435
    .line 436
    iput v8, v14, Lׅ/vt;->А:I

    .line 437
    .line 438
    iput v13, v14, Lׅ/vt;->A:I

    .line 439
    .line 440
    const/4 v3, 0x0

    .line 441
    iput-boolean v3, v14, Lׅ/vt;->х:Z

    .line 442
    .line 443
    goto :goto_10

    .line 444
    :cond_e
    :goto_e
    const/4 v3, 0x0

    .line 445
    goto :goto_f

    .line 446
    :cond_f
    move/from16 v22, v15

    .line 447
    .line 448
    goto :goto_e

    .line 449
    :goto_f
    add-int/lit8 v7, v19, 0x2

    .line 450
    .line 451
    move v3, v7

    .line 452
    move/from16 v8, v18

    .line 453
    .line 454
    move/from16 v13, v20

    .line 455
    .line 456
    move/from16 v14, v21

    .line 457
    .line 458
    move/from16 v15, v22

    .line 459
    .line 460
    const/4 v7, 0x0

    .line 461
    goto/16 :goto_7

    .line 462
    .line 463
    :cond_10
    move/from16 v18, v8

    .line 464
    .line 465
    move/from16 v20, v13

    .line 466
    .line 467
    const/4 v3, 0x0

    .line 468
    const/4 v14, 0x0

    .line 469
    :goto_10
    if-eqz v14, :cond_11

    .line 470
    .line 471
    move-object v12, v14

    .line 472
    goto/16 :goto_1a

    .line 473
    .line 474
    :cond_11
    invoke-virtual {v10}, Lׅ/ut;->B()I

    .line 475
    .line 476
    .line 477
    move-result v7

    .line 478
    invoke-virtual {v10}, Lׅ/ut;->В()I

    .line 479
    .line 480
    .line 481
    move-result v8

    .line 482
    sub-int/2addr v7, v8

    .line 483
    rem-int/lit8 v7, v7, 0x2

    .line 484
    .line 485
    if-nez v7, :cond_12

    .line 486
    .line 487
    const/4 v7, 0x1

    .line 488
    goto :goto_11

    .line 489
    :cond_12
    const/4 v7, 0x0

    .line 490
    :goto_11
    invoke-virtual {v10}, Lׅ/ut;->B()I

    .line 491
    .line 492
    .line 493
    move-result v8

    .line 494
    invoke-virtual {v10}, Lׅ/ut;->В()I

    .line 495
    .line 496
    .line 497
    move-result v13

    .line 498
    sub-int/2addr v8, v13

    .line 499
    move v13, v12

    .line 500
    :goto_12
    if-gt v13, v11, :cond_1a

    .line 501
    .line 502
    if-eq v13, v12, :cond_14

    .line 503
    .line 504
    if-eq v13, v11, :cond_13

    .line 505
    .line 506
    add-int/lit8 v14, v13, 0x1

    .line 507
    .line 508
    add-int v14, v14, v18

    .line 509
    .line 510
    aget v14, v2, v14

    .line 511
    .line 512
    add-int/lit8 v15, v13, -0x1

    .line 513
    .line 514
    add-int v15, v15, v18

    .line 515
    .line 516
    aget v15, v2, v15

    .line 517
    .line 518
    if-ge v14, v15, :cond_13

    .line 519
    .line 520
    goto :goto_13

    .line 521
    :cond_13
    add-int/lit8 v14, v13, -0x1

    .line 522
    .line 523
    add-int v14, v14, v18

    .line 524
    .line 525
    aget v14, v2, v14

    .line 526
    .line 527
    add-int/lit8 v15, v14, -0x1

    .line 528
    .line 529
    goto :goto_14

    .line 530
    :cond_14
    :goto_13
    add-int/lit8 v14, v13, 0x1

    .line 531
    .line 532
    add-int v14, v14, v18

    .line 533
    .line 534
    aget v14, v2, v14

    .line 535
    .line 536
    move v15, v14

    .line 537
    :goto_14
    iget v3, v10, Lׅ/ut;->A:I

    .line 538
    .line 539
    move/from16 v19, v3

    .line 540
    .line 541
    iget v3, v10, Lׅ/ut;->B:I

    .line 542
    .line 543
    sub-int/2addr v3, v15

    .line 544
    sub-int/2addr v3, v13

    .line 545
    sub-int v3, v19, v3

    .line 546
    .line 547
    if-eqz v11, :cond_16

    .line 548
    .line 549
    if-eq v15, v14, :cond_15

    .line 550
    .line 551
    goto :goto_15

    .line 552
    :cond_15
    add-int/lit8 v19, v3, 0x1

    .line 553
    .line 554
    move/from16 v23, v19

    .line 555
    .line 556
    move/from16 v19, v3

    .line 557
    .line 558
    move/from16 v3, v23

    .line 559
    .line 560
    goto :goto_16

    .line 561
    :cond_16
    :goto_15
    move/from16 v19, v3

    .line 562
    .line 563
    :goto_16
    move/from16 v21, v19

    .line 564
    .line 565
    move/from16 v19, v7

    .line 566
    .line 567
    move v7, v15

    .line 568
    move/from16 v15, v21

    .line 569
    .line 570
    move/from16 v21, v8

    .line 571
    .line 572
    :goto_17
    iget v8, v10, Lׅ/ut;->В:I

    .line 573
    .line 574
    if-le v7, v8, :cond_17

    .line 575
    .line 576
    iget v8, v10, Lׅ/ut;->А:I

    .line 577
    .line 578
    if-le v15, v8, :cond_17

    .line 579
    .line 580
    add-int/lit8 v8, v7, -0x1

    .line 581
    .line 582
    move/from16 v22, v13

    .line 583
    .line 584
    add-int/lit8 v13, v15, -0x1

    .line 585
    .line 586
    invoke-virtual {v1, v8, v13}, Lׅ/z4;->P(II)Z

    .line 587
    .line 588
    .line 589
    move-result v8

    .line 590
    if-eqz v8, :cond_18

    .line 591
    .line 592
    add-int/lit8 v7, v7, -0x1

    .line 593
    .line 594
    add-int/lit8 v15, v15, -0x1

    .line 595
    .line 596
    move/from16 v13, v22

    .line 597
    .line 598
    goto :goto_17

    .line 599
    :cond_17
    move/from16 v22, v13

    .line 600
    .line 601
    :cond_18
    add-int v13, v22, v18

    .line 602
    .line 603
    aput v7, v2, v13

    .line 604
    .line 605
    if-eqz v19, :cond_19

    .line 606
    .line 607
    sub-int v8, v21, v22

    .line 608
    .line 609
    if-lt v8, v12, :cond_19

    .line 610
    .line 611
    if-gt v8, v11, :cond_19

    .line 612
    .line 613
    add-int v8, v8, v18

    .line 614
    .line 615
    aget v8, v6, v8

    .line 616
    .line 617
    if-lt v8, v7, :cond_19

    .line 618
    .line 619
    new-instance v8, Lׅ/vt;

    .line 620
    .line 621
    invoke-direct {v8}, Ljava/lang/Object;-><init>()V

    .line 622
    .line 623
    .line 624
    iput v7, v8, Lׅ/vt;->В:I

    .line 625
    .line 626
    iput v15, v8, Lׅ/vt;->B:I

    .line 627
    .line 628
    iput v14, v8, Lׅ/vt;->А:I

    .line 629
    .line 630
    iput v3, v8, Lׅ/vt;->A:I

    .line 631
    .line 632
    const/4 v3, 0x1

    .line 633
    iput-boolean v3, v8, Lׅ/vt;->х:Z

    .line 634
    .line 635
    goto :goto_18

    .line 636
    :cond_19
    add-int/lit8 v13, v22, 0x2

    .line 637
    .line 638
    move/from16 v7, v19

    .line 639
    .line 640
    move/from16 v8, v21

    .line 641
    .line 642
    const/4 v3, 0x0

    .line 643
    goto/16 :goto_12

    .line 644
    .line 645
    :cond_1a
    const/4 v8, 0x0

    .line 646
    :goto_18
    if-eqz v8, :cond_1b

    .line 647
    .line 648
    move-object v12, v8

    .line 649
    goto :goto_1a

    .line 650
    :cond_1b
    add-int/lit8 v11, v11, 0x1

    .line 651
    .line 652
    move/from16 v8, v18

    .line 653
    .line 654
    move/from16 v13, v20

    .line 655
    .line 656
    const/4 v3, 0x1

    .line 657
    const/4 v7, 0x0

    .line 658
    goto/16 :goto_5

    .line 659
    .line 660
    :cond_1c
    :goto_19
    move/from16 v18, v8

    .line 661
    .line 662
    const/4 v12, 0x0

    .line 663
    :goto_1a
    if-eqz v12, :cond_22

    .line 664
    .line 665
    invoke-virtual {v12}, Lׅ/vt;->В()I

    .line 666
    .line 667
    .line 668
    move-result v3

    .line 669
    if-lez v3, :cond_20

    .line 670
    .line 671
    iget v3, v12, Lׅ/vt;->A:I

    .line 672
    .line 673
    iget v7, v12, Lׅ/vt;->B:I

    .line 674
    .line 675
    sub-int/2addr v3, v7

    .line 676
    iget v8, v12, Lׅ/vt;->А:I

    .line 677
    .line 678
    iget v11, v12, Lׅ/vt;->В:I

    .line 679
    .line 680
    sub-int/2addr v8, v11

    .line 681
    if-eq v3, v8, :cond_1f

    .line 682
    .line 683
    iget-boolean v13, v12, Lׅ/vt;->х:Z

    .line 684
    .line 685
    if-eqz v13, :cond_1d

    .line 686
    .line 687
    new-instance v3, Lׅ/qt;

    .line 688
    .line 689
    invoke-virtual {v12}, Lׅ/vt;->В()I

    .line 690
    .line 691
    .line 692
    move-result v8

    .line 693
    invoke-direct {v3, v11, v7, v8}, Lׅ/qt;-><init>(III)V

    .line 694
    .line 695
    .line 696
    goto :goto_1b

    .line 697
    :cond_1d
    if-le v3, v8, :cond_1e

    .line 698
    .line 699
    new-instance v3, Lׅ/qt;

    .line 700
    .line 701
    add-int/lit8 v7, v7, 0x1

    .line 702
    .line 703
    invoke-virtual {v12}, Lׅ/vt;->В()I

    .line 704
    .line 705
    .line 706
    move-result v8

    .line 707
    invoke-direct {v3, v11, v7, v8}, Lׅ/qt;-><init>(III)V

    .line 708
    .line 709
    .line 710
    goto :goto_1b

    .line 711
    :cond_1e
    new-instance v3, Lׅ/qt;

    .line 712
    .line 713
    add-int/lit8 v11, v11, 0x1

    .line 714
    .line 715
    invoke-virtual {v12}, Lׅ/vt;->В()I

    .line 716
    .line 717
    .line 718
    move-result v8

    .line 719
    invoke-direct {v3, v11, v7, v8}, Lׅ/qt;-><init>(III)V

    .line 720
    .line 721
    .line 722
    goto :goto_1b

    .line 723
    :cond_1f
    new-instance v3, Lׅ/qt;

    .line 724
    .line 725
    invoke-direct {v3, v11, v7, v8}, Lׅ/qt;-><init>(III)V

    .line 726
    .line 727
    .line 728
    :goto_1b
    invoke-virtual {v4, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 729
    .line 730
    .line 731
    :cond_20
    invoke-virtual {v9}, Ljava/util/ArrayList;->isEmpty()Z

    .line 732
    .line 733
    .line 734
    move-result v3

    .line 735
    if-eqz v3, :cond_21

    .line 736
    .line 737
    new-instance v3, Lׅ/ut;

    .line 738
    .line 739
    invoke-direct {v3}, Ljava/lang/Object;-><init>()V

    .line 740
    .line 741
    .line 742
    const/16 v17, 0x1

    .line 743
    .line 744
    goto :goto_1c

    .line 745
    :cond_21
    invoke-virtual {v9}, Ljava/util/ArrayList;->size()I

    .line 746
    .line 747
    .line 748
    move-result v3

    .line 749
    const/16 v17, 0x1

    .line 750
    .line 751
    add-int/lit8 v3, v3, -0x1

    .line 752
    .line 753
    invoke-virtual {v9, v3}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    .line 754
    .line 755
    .line 756
    move-result-object v3

    .line 757
    check-cast v3, Lׅ/ut;

    .line 758
    .line 759
    :goto_1c
    iget v7, v10, Lׅ/ut;->В:I

    .line 760
    .line 761
    iput v7, v3, Lׅ/ut;->В:I

    .line 762
    .line 763
    iget v7, v10, Lׅ/ut;->А:I

    .line 764
    .line 765
    iput v7, v3, Lׅ/ut;->А:I

    .line 766
    .line 767
    iget v7, v12, Lׅ/vt;->В:I

    .line 768
    .line 769
    iput v7, v3, Lׅ/ut;->B:I

    .line 770
    .line 771
    iget v7, v12, Lׅ/vt;->B:I

    .line 772
    .line 773
    iput v7, v3, Lׅ/ut;->A:I

    .line 774
    .line 775
    invoke-virtual {v5, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 776
    .line 777
    .line 778
    iget v3, v10, Lׅ/ut;->B:I

    .line 779
    .line 780
    iput v3, v10, Lׅ/ut;->B:I

    .line 781
    .line 782
    iget v3, v10, Lׅ/ut;->A:I

    .line 783
    .line 784
    iput v3, v10, Lׅ/ut;->A:I

    .line 785
    .line 786
    iget v3, v12, Lׅ/vt;->А:I

    .line 787
    .line 788
    iput v3, v10, Lׅ/ut;->В:I

    .line 789
    .line 790
    iget v3, v12, Lׅ/vt;->A:I

    .line 791
    .line 792
    iput v3, v10, Lׅ/ut;->А:I

    .line 793
    .line 794
    invoke-virtual {v5, v10}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 795
    .line 796
    .line 797
    goto :goto_1d

    .line 798
    :cond_22
    const/16 v17, 0x1

    .line 799
    .line 800
    invoke-virtual {v9, v10}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 801
    .line 802
    .line 803
    :goto_1d
    move/from16 v8, v18

    .line 804
    .line 805
    const/4 v3, 0x1

    .line 806
    const/4 v7, 0x0

    .line 807
    goto/16 :goto_4

    .line 808
    .line 809
    :cond_23
    sget-object v3, Lׅ/vp0;->А:Lׅ/lw;

    .line 810
    .line 811
    invoke-static {v4, v3}, Ljava/util/Collections;->sort(Ljava/util/List;Ljava/util/Comparator;)V

    .line 812
    .line 813
    .line 814
    new-instance v3, Lׅ/rt;

    .line 815
    .line 816
    invoke-direct {v3, v1, v4, v6, v2}, Lׅ/rt;-><init>(Lׅ/z4;Ljava/util/ArrayList;[I[I)V

    .line 817
    .line 818
    .line 819
    iget-object v1, v0, Lׅ/k9;->y:Ljava/lang/Object;

    .line 820
    .line 821
    check-cast v1, Lׅ/m9;

    .line 822
    .line 823
    iget-object v1, v1, Lׅ/m9;->А:Lׅ/l9;

    .line 824
    .line 825
    new-instance v2, Lׅ/xj2;

    .line 826
    .line 827
    const/4 v4, 0x4

    .line 828
    const/4 v5, 0x0

    .line 829
    invoke-direct {v2, v0, v3, v4, v5}, Lׅ/xj2;-><init>(Ljava/lang/Object;Ljava/lang/Object;IZ)V

    .line 830
    .line 831
    .line 832
    invoke-virtual {v1, v2}, Lׅ/l9;->execute(Ljava/lang/Runnable;)V

    .line 833
    .line 834
    .line 835
    return-void

    .line 836
    nop

    .line 837
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
