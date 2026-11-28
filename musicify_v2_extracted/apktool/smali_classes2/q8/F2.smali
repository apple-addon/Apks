.class public final Lq8/F2;
.super Lq8/E2;
.source "MusicApp"


# static fields
.field public static final l0:Landroid/util/SparseIntArray;


# instance fields
.field public k0:J


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Landroid/util/SparseIntArray;

    .line 2
    .line 3
    invoke-direct {v0}, Landroid/util/SparseIntArray;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lq8/F2;->l0:Landroid/util/SparseIntArray;

    .line 7
    .line 8
    const v1, 0x7f0a0119

    .line 9
    .line 10
    .line 11
    const/4 v2, 0x5

    .line 12
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 13
    .line 14
    .line 15
    const v1, 0x7f0a0291

    .line 16
    .line 17
    .line 18
    const/4 v2, 0x6

    .line 19
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 20
    .line 21
    .line 22
    return-void
.end method


# virtual methods
.method public final S(IILjava/lang/Object;)Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public final j0(ILjava/lang/Object;)Z
    .locals 2

    .line 1
    const/16 v0, 0x26

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-ne v0, p1, :cond_0

    .line 5
    .line 6
    check-cast p2, Ljava/lang/Integer;

    .line 7
    .line 8
    invoke-virtual {p0, p2}, Lq8/F2;->o0(Ljava/lang/Integer;)V

    .line 9
    .line 10
    .line 11
    return v1

    .line 12
    :cond_0
    const/16 v0, 0x27

    .line 13
    .line 14
    if-ne v0, p1, :cond_1

    .line 15
    .line 16
    check-cast p2, Landroid/graphics/drawable/Drawable;

    .line 17
    .line 18
    invoke-virtual {p0, p2}, Lq8/F2;->p0(Landroid/graphics/drawable/Drawable;)V

    .line 19
    .line 20
    .line 21
    return v1

    .line 22
    :cond_1
    const/16 v0, 0x94

    .line 23
    .line 24
    if-ne v0, p1, :cond_2

    .line 25
    .line 26
    check-cast p2, Landroid/graphics/drawable/Drawable;

    .line 27
    .line 28
    invoke-virtual {p0, p2}, Lq8/F2;->q0(Landroid/graphics/drawable/Drawable;)V

    .line 29
    .line 30
    .line 31
    return v1

    .line 32
    :cond_2
    const/16 v0, 0x1af

    .line 33
    .line 34
    if-ne v0, p1, :cond_3

    .line 35
    .line 36
    check-cast p2, Ljava/lang/Integer;

    .line 37
    .line 38
    invoke-virtual {p0, p2}, Lq8/F2;->r0(Ljava/lang/Integer;)V

    .line 39
    .line 40
    .line 41
    return v1

    .line 42
    :cond_3
    const/16 v0, 0x1b9

    .line 43
    .line 44
    if-ne v0, p1, :cond_4

    .line 45
    .line 46
    check-cast p2, Ljava/lang/String;

    .line 47
    .line 48
    invoke-virtual {p0, p2}, Lq8/F2;->setTitle(Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    return v1

    .line 52
    :cond_4
    const/16 v0, 0xbf

    .line 53
    .line 54
    if-ne v0, p1, :cond_5

    .line 55
    .line 56
    check-cast p2, [Ljava/lang/String;

    .line 57
    .line 58
    invoke-virtual {p0, p2}, Lq8/F2;->setImageUrls([Ljava/lang/String;)V

    .line 59
    .line 60
    .line 61
    return v1

    .line 62
    :cond_5
    const/4 p0, 0x0

    .line 63
    return p0
.end method

.method public final l()V
    .locals 45

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v2, v1, Lq8/F2;->k0:J

    .line 5
    .line 6
    const-wide/16 v4, 0x0

    .line 7
    .line 8
    iput-wide v4, v1, Lq8/F2;->k0:J

    .line 9
    .line 10
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    iget-object v0, v1, Lq8/E2;->f0:Ljava/lang/Integer;

    .line 12
    .line 13
    iget-object v6, v1, Lq8/E2;->g0:Landroid/graphics/drawable/Drawable;

    .line 14
    .line 15
    iget-object v7, v1, Lq8/E2;->h0:Landroid/graphics/drawable/Drawable;

    .line 16
    .line 17
    iget-object v8, v1, Lq8/E2;->i0:Ljava/lang/Integer;

    .line 18
    .line 19
    iget-object v9, v1, Lq8/E2;->e0:Ljava/lang/String;

    .line 20
    .line 21
    iget-object v10, v1, Lq8/E2;->j0:[Ljava/lang/String;

    .line 22
    .line 23
    const-wide/16 v11, 0x41

    .line 24
    .line 25
    and-long v13, v2, v11

    .line 26
    .line 27
    cmp-long v13, v13, v4

    .line 28
    .line 29
    const/16 v14, 0x8

    .line 30
    .line 31
    const/4 v15, 0x1

    .line 32
    const/16 v16, 0x0

    .line 33
    .line 34
    if-eqz v13, :cond_4

    .line 35
    .line 36
    if-eqz v0, :cond_0

    .line 37
    .line 38
    move/from16 v17, v15

    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_0
    move/from16 v17, v16

    .line 42
    .line 43
    :goto_0
    if-eqz v13, :cond_2

    .line 44
    .line 45
    if-eqz v17, :cond_1

    .line 46
    .line 47
    const-wide/32 v18, 0x50000

    .line 48
    .line 49
    .line 50
    :goto_1
    or-long v2, v2, v18

    .line 51
    .line 52
    goto :goto_2

    .line 53
    :cond_1
    const-wide/32 v18, 0x28000

    .line 54
    .line 55
    .line 56
    goto :goto_1

    .line 57
    :cond_2
    :goto_2
    if-eqz v17, :cond_3

    .line 58
    .line 59
    move/from16 v13, v16

    .line 60
    .line 61
    goto :goto_3

    .line 62
    :cond_3
    move v13, v14

    .line 63
    goto :goto_3

    .line 64
    :cond_4
    move/from16 v13, v16

    .line 65
    .line 66
    move/from16 v17, v13

    .line 67
    .line 68
    :goto_3
    const-wide/16 v18, 0x46

    .line 69
    .line 70
    and-long v20, v2, v18

    .line 71
    .line 72
    cmp-long v20, v20, v4

    .line 73
    .line 74
    const-wide/16 v21, 0x100

    .line 75
    .line 76
    if-eqz v20, :cond_7

    .line 77
    .line 78
    if-nez v6, :cond_5

    .line 79
    .line 80
    move/from16 v23, v15

    .line 81
    .line 82
    goto :goto_4

    .line 83
    :cond_5
    move/from16 v23, v16

    .line 84
    .line 85
    :goto_4
    if-eqz v20, :cond_8

    .line 86
    .line 87
    if-eqz v23, :cond_6

    .line 88
    .line 89
    or-long v2, v2, v21

    .line 90
    .line 91
    goto :goto_5

    .line 92
    :cond_6
    const-wide/16 v24, 0x80

    .line 93
    .line 94
    or-long v2, v2, v24

    .line 95
    .line 96
    goto :goto_5

    .line 97
    :cond_7
    move/from16 v23, v16

    .line 98
    .line 99
    :cond_8
    :goto_5
    const-wide/16 v24, 0x48

    .line 100
    .line 101
    and-long v26, v2, v24

    .line 102
    .line 103
    cmp-long v20, v26, v4

    .line 104
    .line 105
    if-eqz v20, :cond_9

    .line 106
    .line 107
    invoke-static {v8}, Landroidx/databinding/ViewDataBinding;->e0(Ljava/lang/Integer;)I

    .line 108
    .line 109
    .line 110
    move-result v8

    .line 111
    goto :goto_6

    .line 112
    :cond_9
    move/from16 v8, v16

    .line 113
    .line 114
    :goto_6
    const-wide/16 v26, 0x60

    .line 115
    .line 116
    and-long v28, v2, v26

    .line 117
    .line 118
    cmp-long v20, v28, v4

    .line 119
    .line 120
    const-wide/32 v28, 0x100000

    .line 121
    .line 122
    .line 123
    if-eqz v20, :cond_14

    .line 124
    .line 125
    if-nez v10, :cond_a

    .line 126
    .line 127
    move/from16 v30, v15

    .line 128
    .line 129
    goto :goto_7

    .line 130
    :cond_a
    move/from16 v30, v16

    .line 131
    .line 132
    :goto_7
    if-eqz v20, :cond_c

    .line 133
    .line 134
    if-eqz v30, :cond_b

    .line 135
    .line 136
    const-wide/16 v31, 0x1000

    .line 137
    .line 138
    :goto_8
    or-long v2, v2, v31

    .line 139
    .line 140
    goto :goto_9

    .line 141
    :cond_b
    const-wide/16 v31, 0x800

    .line 142
    .line 143
    goto :goto_8

    .line 144
    :cond_c
    :goto_9
    move-wide/from16 v31, v4

    .line 145
    .line 146
    if-eqz v10, :cond_d

    .line 147
    .line 148
    array-length v4, v10

    .line 149
    goto :goto_a

    .line 150
    :cond_d
    move/from16 v4, v16

    .line 151
    .line 152
    :goto_a
    if-eqz v30, :cond_e

    .line 153
    .line 154
    move v5, v14

    .line 155
    goto :goto_b

    .line 156
    :cond_e
    move/from16 v5, v16

    .line 157
    .line 158
    :goto_b
    if-le v4, v15, :cond_f

    .line 159
    .line 160
    move/from16 v20, v15

    .line 161
    .line 162
    goto :goto_c

    .line 163
    :cond_f
    move/from16 v20, v16

    .line 164
    .line 165
    :goto_c
    if-ne v4, v15, :cond_10

    .line 166
    .line 167
    move v4, v15

    .line 168
    goto :goto_d

    .line 169
    :cond_10
    move/from16 v4, v16

    .line 170
    .line 171
    :goto_d
    and-long v33, v2, v26

    .line 172
    .line 173
    cmp-long v30, v33, v31

    .line 174
    .line 175
    if-eqz v30, :cond_12

    .line 176
    .line 177
    if-eqz v20, :cond_11

    .line 178
    .line 179
    const-wide/16 v33, 0x400

    .line 180
    .line 181
    :goto_e
    or-long v2, v2, v33

    .line 182
    .line 183
    goto :goto_f

    .line 184
    :cond_11
    const-wide/16 v33, 0x200

    .line 185
    .line 186
    goto :goto_e

    .line 187
    :cond_12
    :goto_f
    and-long v33, v2, v26

    .line 188
    .line 189
    cmp-long v30, v33, v31

    .line 190
    .line 191
    if-eqz v30, :cond_15

    .line 192
    .line 193
    if-eqz v4, :cond_13

    .line 194
    .line 195
    or-long v2, v2, v28

    .line 196
    .line 197
    goto :goto_10

    .line 198
    :cond_13
    const-wide/32 v33, 0x80000

    .line 199
    .line 200
    .line 201
    or-long v2, v2, v33

    .line 202
    .line 203
    goto :goto_10

    .line 204
    :cond_14
    move-wide/from16 v31, v4

    .line 205
    .line 206
    move/from16 v4, v16

    .line 207
    .line 208
    move v5, v4

    .line 209
    move/from16 v20, v5

    .line 210
    .line 211
    :cond_15
    :goto_10
    and-long v33, v2, v26

    .line 212
    .line 213
    cmp-long v30, v33, v31

    .line 214
    .line 215
    const/16 v33, 0x0

    .line 216
    .line 217
    if-eqz v30, :cond_17

    .line 218
    .line 219
    if-eqz v20, :cond_16

    .line 220
    .line 221
    move-object/from16 v20, v10

    .line 222
    .line 223
    goto :goto_11

    .line 224
    :cond_16
    move-object/from16 v20, v33

    .line 225
    .line 226
    :goto_11
    move-object/from16 v37, v20

    .line 227
    .line 228
    goto :goto_12

    .line 229
    :cond_17
    move-object/from16 v37, v33

    .line 230
    .line 231
    :goto_12
    and-long v28, v2, v28

    .line 232
    .line 233
    cmp-long v20, v28, v31

    .line 234
    .line 235
    if-eqz v20, :cond_18

    .line 236
    .line 237
    if-eqz v10, :cond_18

    .line 238
    .line 239
    invoke-static {v10}, Landroidx/databinding/ViewDataBinding;->r([Ljava/lang/Object;)Ljava/lang/Object;

    .line 240
    .line 241
    .line 242
    move-result-object v10

    .line 243
    check-cast v10, Ljava/lang/String;

    .line 244
    .line 245
    goto :goto_13

    .line 246
    :cond_18
    move-object/from16 v10, v33

    .line 247
    .line 248
    :goto_13
    and-long v20, v2, v21

    .line 249
    .line 250
    cmp-long v20, v20, v31

    .line 251
    .line 252
    if-eqz v20, :cond_1c

    .line 253
    .line 254
    if-nez v7, :cond_19

    .line 255
    .line 256
    goto :goto_14

    .line 257
    :cond_19
    move/from16 v15, v16

    .line 258
    .line 259
    :goto_14
    if-eqz v20, :cond_1b

    .line 260
    .line 261
    if-eqz v15, :cond_1a

    .line 262
    .line 263
    const-wide/16 v20, 0x4000

    .line 264
    .line 265
    :goto_15
    or-long v2, v2, v20

    .line 266
    .line 267
    goto :goto_16

    .line 268
    :cond_1a
    const-wide/16 v20, 0x2000

    .line 269
    .line 270
    goto :goto_15

    .line 271
    :cond_1b
    :goto_16
    if-eqz v15, :cond_1c

    .line 272
    .line 273
    goto :goto_17

    .line 274
    :cond_1c
    move/from16 v14, v16

    .line 275
    .line 276
    :goto_17
    and-long/2addr v11, v2

    .line 277
    cmp-long v11, v11, v31

    .line 278
    .line 279
    if-eqz v11, :cond_1e

    .line 280
    .line 281
    if-eqz v17, :cond_1d

    .line 282
    .line 283
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 284
    .line 285
    .line 286
    move-result v0

    .line 287
    goto :goto_18

    .line 288
    :cond_1d
    move/from16 v0, v16

    .line 289
    .line 290
    :goto_18
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 291
    .line 292
    .line 293
    move-result-object v0

    .line 294
    goto :goto_19

    .line 295
    :cond_1e
    move-object/from16 v0, v33

    .line 296
    .line 297
    :goto_19
    and-long v17, v2, v18

    .line 298
    .line 299
    cmp-long v12, v17, v31

    .line 300
    .line 301
    if-eqz v12, :cond_1f

    .line 302
    .line 303
    if-eqz v23, :cond_1f

    .line 304
    .line 305
    move/from16 v16, v14

    .line 306
    .line 307
    :cond_1f
    move/from16 v14, v16

    .line 308
    .line 309
    and-long v15, v2, v26

    .line 310
    .line 311
    cmp-long v15, v15, v31

    .line 312
    .line 313
    if-eqz v15, :cond_20

    .line 314
    .line 315
    if-eqz v4, :cond_20

    .line 316
    .line 317
    move-object/from16 v33, v10

    .line 318
    .line 319
    :cond_20
    move-object/from16 v36, v33

    .line 320
    .line 321
    const-wide/16 v16, 0x42

    .line 322
    .line 323
    and-long v16, v2, v16

    .line 324
    .line 325
    cmp-long v4, v16, v31

    .line 326
    .line 327
    if-eqz v4, :cond_21

    .line 328
    .line 329
    iget-object v4, v1, Lq8/E2;->X:Landroid/widget/ImageView;

    .line 330
    .line 331
    invoke-virtual {v4, v6}, Landroid/view/View;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 332
    .line 333
    .line 334
    :cond_21
    const-wide/16 v16, 0x44

    .line 335
    .line 336
    and-long v16, v2, v16

    .line 337
    .line 338
    cmp-long v4, v16, v31

    .line 339
    .line 340
    if-eqz v4, :cond_22

    .line 341
    .line 342
    sget v4, Landroidx/databinding/ViewDataBinding;->L:I

    .line 343
    .line 344
    const/16 v6, 0x17

    .line 345
    .line 346
    if-lt v4, v6, :cond_22

    .line 347
    .line 348
    iget-object v4, v1, Lq8/E2;->X:Landroid/widget/ImageView;

    .line 349
    .line 350
    invoke-virtual {v4, v7}, Landroid/view/View;->setForeground(Landroid/graphics/drawable/Drawable;)V

    .line 351
    .line 352
    .line 353
    :cond_22
    if-eqz v12, :cond_23

    .line 354
    .line 355
    iget-object v4, v1, Lq8/E2;->X:Landroid/widget/ImageView;

    .line 356
    .line 357
    invoke-virtual {v4, v14}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 358
    .line 359
    .line 360
    :cond_23
    if-eqz v11, :cond_24

    .line 361
    .line 362
    iget-object v4, v1, Lq8/E2;->Z:Landroid/view/View;

    .line 363
    .line 364
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 365
    .line 366
    .line 367
    move-result v0

    .line 368
    new-instance v6, Landroid/graphics/drawable/ColorDrawable;

    .line 369
    .line 370
    invoke-direct {v6, v0}, Landroid/graphics/drawable/ColorDrawable;-><init>(I)V

    .line 371
    .line 372
    .line 373
    invoke-virtual {v4, v6}, Landroid/view/View;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 374
    .line 375
    .line 376
    iget-object v0, v1, Lq8/E2;->Z:Landroid/view/View;

    .line 377
    .line 378
    invoke-virtual {v0, v13}, Landroid/view/View;->setVisibility(I)V

    .line 379
    .line 380
    .line 381
    :cond_24
    if-eqz v15, :cond_25

    .line 382
    .line 383
    iget-object v0, v1, Lq8/E2;->c0:Lcom/apple/android/music/common/CustomImageView;

    .line 384
    .line 385
    invoke-virtual {v0, v5}, Landroid/view/View;->setVisibility(I)V

    .line 386
    .line 387
    .line 388
    iget-object v0, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 389
    .line 390
    move-object/from16 v34, v0

    .line 391
    .line 392
    check-cast v34, Lq8/w0;

    .line 393
    .line 394
    iget-object v0, v1, Lq8/E2;->c0:Lcom/apple/android/music/common/CustomImageView;

    .line 395
    .line 396
    const/16 v41, 0x0

    .line 397
    .line 398
    const/16 v42, 0x0

    .line 399
    .line 400
    const/16 v38, 0x0

    .line 401
    .line 402
    const/16 v39, 0x0

    .line 403
    .line 404
    const/16 v40, 0x0

    .line 405
    .line 406
    const/16 v43, 0x0

    .line 407
    .line 408
    const/16 v44, 0x0

    .line 409
    .line 410
    move-object/from16 v35, v0

    .line 411
    .line 412
    invoke-static/range {v34 .. v44}, Lq8/G0;->n(Lq8/w0;Landroid/view/View;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;ZLj7/a;Lcom/apple/android/music/i0;Ljava/lang/Integer;IZ)V

    .line 413
    .line 414
    .line 415
    :cond_25
    const-wide/16 v4, 0x50

    .line 416
    .line 417
    and-long/2addr v4, v2

    .line 418
    cmp-long v0, v4, v31

    .line 419
    .line 420
    if-eqz v0, :cond_26

    .line 421
    .line 422
    iget-object v0, v1, Lq8/E2;->d0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 423
    .line 424
    invoke-static {v0, v9}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 425
    .line 426
    .line 427
    :cond_26
    and-long v2, v2, v24

    .line 428
    .line 429
    cmp-long v0, v2, v31

    .line 430
    .line 431
    if-eqz v0, :cond_27

    .line 432
    .line 433
    iget-object v0, v1, Lq8/E2;->d0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 434
    .line 435
    invoke-virtual {v0, v8}, Landroid/widget/TextView;->setTextColor(I)V

    .line 436
    .line 437
    .line 438
    :cond_27
    return-void

    .line 439
    :catchall_0
    move-exception v0

    .line 440
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 441
    throw v0
.end method

.method public final o0(Ljava/lang/Integer;)V
    .locals 4

    .line 1
    iput-object p1, p0, Lq8/E2;->f0:Ljava/lang/Integer;

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/F2;->k0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x1

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/F2;->k0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    const/16 p1, 0x26

    .line 13
    .line 14
    invoke-virtual {p0, p1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 18
    .line 19
    .line 20
    return-void

    .line 21
    :catchall_0
    move-exception p1

    .line 22
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 23
    throw p1
.end method

.method public final p0(Landroid/graphics/drawable/Drawable;)V
    .locals 4

    .line 1
    iput-object p1, p0, Lq8/E2;->g0:Landroid/graphics/drawable/Drawable;

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/F2;->k0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x2

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/F2;->k0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    const/16 p1, 0x27

    .line 13
    .line 14
    invoke-virtual {p0, p1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 18
    .line 19
    .line 20
    return-void

    .line 21
    :catchall_0
    move-exception p1

    .line 22
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 23
    throw p1
.end method

.method public final q0(Landroid/graphics/drawable/Drawable;)V
    .locals 4

    .line 1
    iput-object p1, p0, Lq8/E2;->h0:Landroid/graphics/drawable/Drawable;

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/F2;->k0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x4

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/F2;->k0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    const/16 p1, 0x94

    .line 13
    .line 14
    invoke-virtual {p0, p1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 18
    .line 19
    .line 20
    return-void

    .line 21
    :catchall_0
    move-exception p1

    .line 22
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 23
    throw p1
.end method

.method public final r0(Ljava/lang/Integer;)V
    .locals 4

    .line 1
    iput-object p1, p0, Lq8/E2;->i0:Ljava/lang/Integer;

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/F2;->k0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x8

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/F2;->k0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    const/16 p1, 0x1af

    .line 13
    .line 14
    invoke-virtual {p0, p1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 18
    .line 19
    .line 20
    return-void

    .line 21
    :catchall_0
    move-exception p1

    .line 22
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 23
    throw p1
.end method

.method public final setImageUrls([Ljava/lang/String;)V
    .locals 4

    .line 1
    iput-object p1, p0, Lq8/E2;->j0:[Ljava/lang/String;

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/F2;->k0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x20

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/F2;->k0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    const/16 p1, 0xbf

    .line 13
    .line 14
    invoke-virtual {p0, p1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 18
    .line 19
    .line 20
    return-void

    .line 21
    :catchall_0
    move-exception p1

    .line 22
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 23
    throw p1
.end method

.method public final setTitle(Ljava/lang/String;)V
    .locals 4

    .line 1
    iput-object p1, p0, Lq8/E2;->e0:Ljava/lang/String;

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/F2;->k0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x10

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/F2;->k0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    const/16 p1, 0x1b9

    .line 13
    .line 14
    invoke-virtual {p0, p1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 18
    .line 19
    .line 20
    return-void

    .line 21
    :catchall_0
    move-exception p1

    .line 22
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 23
    throw p1
.end method

.method public final v()Z
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-wide v0, p0, Lq8/F2;->k0:J

    .line 3
    .line 4
    const-wide/16 v2, 0x0

    .line 5
    .line 6
    cmp-long v0, v0, v2

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    const/4 v0, 0x1

    .line 11
    monitor-exit p0

    .line 12
    return v0

    .line 13
    :catchall_0
    move-exception v0

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    monitor-exit p0

    .line 16
    const/4 p0, 0x0

    .line 17
    return p0

    .line 18
    :goto_0
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 19
    throw v0
.end method

.method public final x()V
    .locals 2

    .line 1
    monitor-enter p0

    .line 2
    const-wide/16 v0, 0x40

    .line 3
    .line 4
    :try_start_0
    iput-wide v0, p0, Lq8/F2;->k0:J

    .line 5
    .line 6
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 7
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 8
    .line 9
    .line 10
    return-void

    .line 11
    :catchall_0
    move-exception v0

    .line 12
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 13
    throw v0
.end method
