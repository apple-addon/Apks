.class public final Lq8/Eb;
.super Lq8/Db;
.source "MusicApp"


# instance fields
.field public f0:J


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
    const/16 v0, 0x1a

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
    invoke-virtual {p0, p2}, Lq8/Eb;->o0(Ljava/lang/Integer;)V

    .line 9
    .line 10
    .line 11
    return v1

    .line 12
    :cond_0
    const/16 v0, 0xd3

    .line 13
    .line 14
    if-ne v0, p1, :cond_1

    .line 15
    .line 16
    check-cast p2, Ljava/lang/Boolean;

    .line 17
    .line 18
    invoke-virtual {p0, p2}, Lq8/Eb;->q0(Ljava/lang/Boolean;)V

    .line 19
    .line 20
    .line 21
    return v1

    .line 22
    :cond_1
    const/16 v0, 0x20

    .line 23
    .line 24
    if-ne v0, p1, :cond_2

    .line 25
    .line 26
    check-cast p2, Ljava/lang/Integer;

    .line 27
    .line 28
    invoke-virtual {p0, p2}, Lq8/Eb;->p0(Ljava/lang/Integer;)V

    .line 29
    .line 30
    .line 31
    return v1

    .line 32
    :cond_2
    const/4 p0, 0x0

    .line 33
    return p0
.end method

.method public final l()V
    .locals 26

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v2, v1, Lq8/Eb;->f0:J

    .line 5
    .line 6
    const-wide/16 v4, 0x0

    .line 7
    .line 8
    iput-wide v4, v1, Lq8/Eb;->f0:J

    .line 9
    .line 10
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    iget-object v6, v1, Lq8/Db;->d0:Ljava/lang/Integer;

    .line 12
    .line 13
    iget-object v7, v1, Lq8/Db;->c0:Ljava/lang/Boolean;

    .line 14
    .line 15
    iget-object v8, v1, Lq8/Db;->e0:Ljava/lang/Integer;

    .line 16
    .line 17
    const-wide/16 v9, 0xc

    .line 18
    .line 19
    and-long v11, v2, v9

    .line 20
    .line 21
    cmp-long v11, v11, v4

    .line 22
    .line 23
    const-wide/32 v12, 0x80000

    .line 24
    .line 25
    .line 26
    const/16 v14, 0x8

    .line 27
    .line 28
    const/4 v15, 0x0

    .line 29
    if-eqz v11, :cond_d

    .line 30
    .line 31
    const/16 v16, 0x1

    .line 32
    .line 33
    sget-object v0, Lcom/apple/android/music/model/AudioCapability;->DolbyAtmos:Lcom/apple/android/music/model/AudioCapability;

    .line 34
    .line 35
    invoke-static {v8, v0}, Lcom/apple/android/music/util/AudioDeviceCapabilities;->a(Ljava/lang/Integer;Lcom/apple/android/music/model/AudioCapability;)Z

    .line 36
    .line 37
    .line 38
    move-result v0

    .line 39
    move-wide/from16 v17, v4

    .line 40
    .line 41
    sget-object v4, Lcom/apple/android/music/model/AudioCapability;->HiResLossless:Lcom/apple/android/music/model/AudioCapability;

    .line 42
    .line 43
    invoke-static {v8, v4}, Lcom/apple/android/music/util/AudioDeviceCapabilities;->a(Ljava/lang/Integer;Lcom/apple/android/music/model/AudioCapability;)Z

    .line 44
    .line 45
    .line 46
    move-result v4

    .line 47
    iget-object v5, v1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 48
    .line 49
    invoke-virtual {v5}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 50
    .line 51
    .line 52
    move-result-object v5

    .line 53
    invoke-static {v5, v8}, Lcom/apple/android/music/collection/mediaapi/controller/b$c;->h(Landroid/content/Context;Ljava/lang/Integer;)Z

    .line 54
    .line 55
    .line 56
    move-result v5

    .line 57
    if-eqz v11, :cond_1

    .line 58
    .line 59
    if-eqz v0, :cond_0

    .line 60
    .line 61
    const-wide/32 v19, 0xa0000

    .line 62
    .line 63
    .line 64
    :goto_0
    or-long v2, v2, v19

    .line 65
    .line 66
    goto :goto_1

    .line 67
    :cond_0
    const-wide/32 v19, 0x50000

    .line 68
    .line 69
    .line 70
    goto :goto_0

    .line 71
    :cond_1
    :goto_1
    and-long v19, v2, v9

    .line 72
    .line 73
    cmp-long v11, v19, v17

    .line 74
    .line 75
    if-eqz v11, :cond_3

    .line 76
    .line 77
    if-eqz v4, :cond_2

    .line 78
    .line 79
    const-wide/16 v19, 0x2000

    .line 80
    .line 81
    :goto_2
    or-long v2, v2, v19

    .line 82
    .line 83
    goto :goto_3

    .line 84
    :cond_2
    const-wide/16 v19, 0x1000

    .line 85
    .line 86
    goto :goto_2

    .line 87
    :cond_3
    :goto_3
    and-long v19, v2, v12

    .line 88
    .line 89
    cmp-long v11, v19, v17

    .line 90
    .line 91
    if-eqz v11, :cond_5

    .line 92
    .line 93
    if-eqz v4, :cond_4

    .line 94
    .line 95
    const-wide/32 v19, 0x8000

    .line 96
    .line 97
    .line 98
    :goto_4
    or-long v2, v2, v19

    .line 99
    .line 100
    goto :goto_5

    .line 101
    :cond_4
    const-wide/16 v19, 0x4000

    .line 102
    .line 103
    goto :goto_4

    .line 104
    :cond_5
    :goto_5
    and-long v19, v2, v9

    .line 105
    .line 106
    cmp-long v11, v19, v17

    .line 107
    .line 108
    if-eqz v11, :cond_7

    .line 109
    .line 110
    if-eqz v5, :cond_6

    .line 111
    .line 112
    const-wide/16 v19, 0x80

    .line 113
    .line 114
    :goto_6
    or-long v2, v2, v19

    .line 115
    .line 116
    goto :goto_7

    .line 117
    :cond_6
    const-wide/16 v19, 0x40

    .line 118
    .line 119
    goto :goto_6

    .line 120
    :cond_7
    :goto_7
    if-eqz v0, :cond_8

    .line 121
    .line 122
    move v11, v15

    .line 123
    goto :goto_8

    .line 124
    :cond_8
    move v11, v14

    .line 125
    :goto_8
    xor-int/lit8 v19, v4, 0x1

    .line 126
    .line 127
    if-eqz v4, :cond_9

    .line 128
    .line 129
    move/from16 v20, v15

    .line 130
    .line 131
    goto :goto_9

    .line 132
    :cond_9
    move/from16 v20, v14

    .line 133
    .line 134
    :goto_9
    if-eqz v5, :cond_a

    .line 135
    .line 136
    move v5, v15

    .line 137
    goto :goto_a

    .line 138
    :cond_a
    move v5, v14

    .line 139
    :goto_a
    and-long v21, v2, v9

    .line 140
    .line 141
    cmp-long v21, v21, v17

    .line 142
    .line 143
    if-eqz v21, :cond_b

    .line 144
    .line 145
    if-nez v4, :cond_c

    .line 146
    .line 147
    const-wide/16 v21, 0x200

    .line 148
    .line 149
    :goto_b
    or-long v2, v2, v21

    .line 150
    .line 151
    :cond_b
    move-wide/from16 v24, v9

    .line 152
    .line 153
    move/from16 v9, v20

    .line 154
    .line 155
    move-wide/from16 v20, v24

    .line 156
    .line 157
    goto :goto_c

    .line 158
    :cond_c
    const-wide/16 v21, 0x100

    .line 159
    .line 160
    goto :goto_b

    .line 161
    :cond_d
    move-wide/from16 v17, v4

    .line 162
    .line 163
    const/16 v16, 0x1

    .line 164
    .line 165
    move-wide/from16 v20, v9

    .line 166
    .line 167
    move v0, v15

    .line 168
    move v4, v0

    .line 169
    move v5, v4

    .line 170
    move v9, v5

    .line 171
    move v11, v9

    .line 172
    move/from16 v19, v11

    .line 173
    .line 174
    :goto_c
    const-wide/16 v22, 0x4200

    .line 175
    .line 176
    and-long v22, v2, v22

    .line 177
    .line 178
    cmp-long v10, v22, v17

    .line 179
    .line 180
    if-eqz v10, :cond_e

    .line 181
    .line 182
    sget-object v10, Lcom/apple/android/music/model/AudioCapability;->Lossless:Lcom/apple/android/music/model/AudioCapability;

    .line 183
    .line 184
    invoke-static {v8, v10}, Lcom/apple/android/music/util/AudioDeviceCapabilities;->a(Ljava/lang/Integer;Lcom/apple/android/music/model/AudioCapability;)Z

    .line 185
    .line 186
    .line 187
    move-result v8

    .line 188
    goto :goto_d

    .line 189
    :cond_e
    move v8, v15

    .line 190
    :goto_d
    and-long v22, v2, v20

    .line 191
    .line 192
    cmp-long v10, v22, v17

    .line 193
    .line 194
    if-eqz v10, :cond_13

    .line 195
    .line 196
    if-eqz v19, :cond_f

    .line 197
    .line 198
    move/from16 v19, v8

    .line 199
    .line 200
    goto :goto_e

    .line 201
    :cond_f
    move/from16 v19, v15

    .line 202
    .line 203
    :goto_e
    if-eqz v10, :cond_11

    .line 204
    .line 205
    if-eqz v19, :cond_10

    .line 206
    .line 207
    const-wide/16 v22, 0x20

    .line 208
    .line 209
    :goto_f
    or-long v2, v2, v22

    .line 210
    .line 211
    goto :goto_10

    .line 212
    :cond_10
    const-wide/16 v22, 0x10

    .line 213
    .line 214
    goto :goto_f

    .line 215
    :cond_11
    :goto_10
    if-eqz v19, :cond_12

    .line 216
    .line 217
    move v10, v15

    .line 218
    goto :goto_11

    .line 219
    :cond_12
    move v10, v14

    .line 220
    :goto_11
    move-wide/from16 v22, v12

    .line 221
    .line 222
    move/from16 v12, v19

    .line 223
    .line 224
    goto :goto_12

    .line 225
    :cond_13
    move-wide/from16 v22, v12

    .line 226
    .line 227
    move v10, v15

    .line 228
    move v12, v10

    .line 229
    :goto_12
    and-long v22, v2, v22

    .line 230
    .line 231
    cmp-long v13, v22, v17

    .line 232
    .line 233
    if-eqz v13, :cond_15

    .line 234
    .line 235
    if-eqz v4, :cond_14

    .line 236
    .line 237
    goto :goto_13

    .line 238
    :cond_14
    move/from16 v16, v8

    .line 239
    .line 240
    goto :goto_13

    .line 241
    :cond_15
    move/from16 v16, v15

    .line 242
    .line 243
    :goto_13
    and-long v22, v2, v20

    .line 244
    .line 245
    cmp-long v8, v22, v17

    .line 246
    .line 247
    if-eqz v8, :cond_1a

    .line 248
    .line 249
    if-eqz v0, :cond_16

    .line 250
    .line 251
    goto :goto_14

    .line 252
    :cond_16
    move/from16 v16, v15

    .line 253
    .line 254
    :goto_14
    if-eqz v8, :cond_18

    .line 255
    .line 256
    if-eqz v16, :cond_17

    .line 257
    .line 258
    const-wide/16 v22, 0x800

    .line 259
    .line 260
    :goto_15
    or-long v2, v2, v22

    .line 261
    .line 262
    goto :goto_16

    .line 263
    :cond_17
    const-wide/16 v22, 0x400

    .line 264
    .line 265
    goto :goto_15

    .line 266
    :cond_18
    :goto_16
    if-eqz v16, :cond_19

    .line 267
    .line 268
    move v14, v15

    .line 269
    :cond_19
    move v15, v14

    .line 270
    :cond_1a
    and-long v13, v2, v20

    .line 271
    .line 272
    cmp-long v8, v13, v17

    .line 273
    .line 274
    if-eqz v8, :cond_1b

    .line 275
    .line 276
    iget-object v8, v1, Lq8/Db;->X:Landroid/widget/LinearLayout;

    .line 277
    .line 278
    invoke-virtual {v8, v5}, Landroid/view/View;->setVisibility(I)V

    .line 279
    .line 280
    .line 281
    iget-object v5, v1, Lq8/Db;->Y:Landroid/widget/ImageView;

    .line 282
    .line 283
    invoke-virtual {v5, v11}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 284
    .line 285
    .line 286
    iget-object v5, v1, Lq8/Db;->Y:Landroid/widget/ImageView;

    .line 287
    .line 288
    invoke-virtual {v5, v0}, Landroid/view/View;->setEnabled(Z)V

    .line 289
    .line 290
    .line 291
    iget-object v0, v1, Lq8/Db;->Z:Lcom/apple/android/music/common/views/CustomTextView;

    .line 292
    .line 293
    invoke-virtual {v0, v9}, Landroid/view/View;->setVisibility(I)V

    .line 294
    .line 295
    .line 296
    iget-object v0, v1, Lq8/Db;->Z:Lcom/apple/android/music/common/views/CustomTextView;

    .line 297
    .line 298
    invoke-virtual {v0, v4}, Lcom/apple/android/music/common/views/CustomTextView;->setEnabled(Z)V

    .line 299
    .line 300
    .line 301
    iget-object v0, v1, Lq8/Db;->a0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 302
    .line 303
    invoke-virtual {v0, v10}, Landroid/view/View;->setVisibility(I)V

    .line 304
    .line 305
    .line 306
    iget-object v0, v1, Lq8/Db;->a0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 307
    .line 308
    invoke-virtual {v0, v12}, Lcom/apple/android/music/common/views/CustomTextView;->setEnabled(Z)V

    .line 309
    .line 310
    .line 311
    iget-object v0, v1, Lq8/Db;->b0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 312
    .line 313
    invoke-virtual {v0, v15}, Landroid/view/View;->setVisibility(I)V

    .line 314
    .line 315
    .line 316
    :cond_1b
    const-wide/16 v4, 0xb

    .line 317
    .line 318
    and-long/2addr v2, v4

    .line 319
    cmp-long v0, v2, v17

    .line 320
    .line 321
    if-eqz v0, :cond_1e

    .line 322
    .line 323
    iget-object v0, v1, Lq8/Db;->Y:Landroid/widget/ImageView;

    .line 324
    .line 325
    sget-object v2, Lq8/T1;->a:Landroid/view/animation/PathInterpolator;

    .line 326
    .line 327
    const-string v2, "view"

    .line 328
    .line 329
    invoke-static {v0, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 330
    .line 331
    .line 332
    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 333
    .line 334
    .line 335
    move-result-object v2

    .line 336
    const-string v3, "getContext(...)"

    .line 337
    .line 338
    invoke-static {v2, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 339
    .line 340
    .line 341
    if-nez v7, :cond_1c

    .line 342
    .line 343
    const v3, 0x7f0603f2

    .line 344
    .line 345
    .line 346
    invoke-virtual {v2, v3}, Landroid/content/Context;->getColor(I)I

    .line 347
    .line 348
    .line 349
    move-result v2

    .line 350
    goto :goto_17

    .line 351
    :cond_1c
    sget-object v2, Lm7/d;->l:[[I

    .line 352
    .line 353
    invoke-virtual {v7}, Ljava/lang/Boolean;->booleanValue()Z

    .line 354
    .line 355
    .line 356
    move-result v2

    .line 357
    invoke-static {v2}, Lm7/d$b;->a(Z)Lm7/d;

    .line 358
    .line 359
    .line 360
    move-result-object v2

    .line 361
    const-string v3, "it"

    .line 362
    .line 363
    invoke-static {v2, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 364
    .line 365
    .line 366
    iget v2, v2, Lm7/d;->b:I

    .line 367
    .line 368
    if-eqz v6, :cond_1d

    .line 369
    .line 370
    invoke-virtual {v6}, Ljava/lang/Integer;->intValue()I

    .line 371
    .line 372
    .line 373
    move-result v3

    .line 374
    invoke-virtual {v7}, Ljava/lang/Boolean;->booleanValue()Z

    .line 375
    .line 376
    .line 377
    move-result v4

    .line 378
    invoke-static {v3, v2, v4}, Lcom/apple/android/music/utils/F;->a(IIZ)I

    .line 379
    .line 380
    .line 381
    move-result v2

    .line 382
    :cond_1d
    :goto_17
    invoke-static {v2}, Landroid/content/res/ColorStateList;->valueOf(I)Landroid/content/res/ColorStateList;

    .line 383
    .line 384
    .line 385
    move-result-object v2

    .line 386
    invoke-virtual {v0, v2}, Landroid/widget/ImageView;->setImageTintList(Landroid/content/res/ColorStateList;)V

    .line 387
    .line 388
    .line 389
    iget-object v0, v1, Lq8/Db;->Z:Lcom/apple/android/music/common/views/CustomTextView;

    .line 390
    .line 391
    invoke-static {v0, v7, v6}, Lq8/T1;->k(Landroid/widget/TextView;Ljava/lang/Boolean;Ljava/lang/Integer;)V

    .line 392
    .line 393
    .line 394
    iget-object v0, v1, Lq8/Db;->Z:Lcom/apple/android/music/common/views/CustomTextView;

    .line 395
    .line 396
    invoke-static {v0, v7, v6}, Lq8/T1;->h(Landroid/widget/TextView;Ljava/lang/Boolean;Ljava/lang/Integer;)V

    .line 397
    .line 398
    .line 399
    iget-object v0, v1, Lq8/Db;->a0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 400
    .line 401
    invoke-static {v0, v7, v6}, Lq8/T1;->k(Landroid/widget/TextView;Ljava/lang/Boolean;Ljava/lang/Integer;)V

    .line 402
    .line 403
    .line 404
    iget-object v0, v1, Lq8/Db;->a0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 405
    .line 406
    invoke-static {v0, v7, v6}, Lq8/T1;->h(Landroid/widget/TextView;Ljava/lang/Boolean;Ljava/lang/Integer;)V

    .line 407
    .line 408
    .line 409
    iget-object v0, v1, Lq8/Db;->b0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 410
    .line 411
    invoke-static {v0, v7, v6}, Lq8/T1;->k(Landroid/widget/TextView;Ljava/lang/Boolean;Ljava/lang/Integer;)V

    .line 412
    .line 413
    .line 414
    :cond_1e
    return-void

    .line 415
    :catchall_0
    move-exception v0

    .line 416
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 417
    throw v0
.end method

.method public final o0(Ljava/lang/Integer;)V
    .locals 4

    .line 1
    iput-object p1, p0, Lq8/Db;->d0:Ljava/lang/Integer;

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/Eb;->f0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x1

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/Eb;->f0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    const/16 p1, 0x1a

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

.method public final p0(Ljava/lang/Integer;)V
    .locals 4

    .line 1
    iput-object p1, p0, Lq8/Db;->e0:Ljava/lang/Integer;

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/Eb;->f0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x4

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/Eb;->f0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    const/16 p1, 0x20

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

.method public final q0(Ljava/lang/Boolean;)V
    .locals 4

    .line 1
    iput-object p1, p0, Lq8/Db;->c0:Ljava/lang/Boolean;

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/Eb;->f0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x2

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/Eb;->f0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    const/16 p1, 0xd3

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
    iget-wide v0, p0, Lq8/Eb;->f0:J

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
    const-wide/16 v0, 0x8

    .line 3
    .line 4
    :try_start_0
    iput-wide v0, p0, Lq8/Eb;->f0:J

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
