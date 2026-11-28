.class public final Lq8/je;
.super Lq8/ie;
.source "MusicApp"


# instance fields
.field public g0:J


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
    const/16 v0, 0x161

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-ne v0, p1, :cond_0

    .line 5
    .line 6
    check-cast p2, Landroid/graphics/drawable/Drawable;

    .line 7
    .line 8
    invoke-virtual {p0, p2}, Lq8/je;->o0(Landroid/graphics/drawable/Drawable;)V

    .line 9
    .line 10
    .line 11
    return v1

    .line 12
    :cond_0
    const/16 v0, 0x162

    .line 13
    .line 14
    if-ne v0, p1, :cond_1

    .line 15
    .line 16
    check-cast p2, Landroid/graphics/drawable/Drawable;

    .line 17
    .line 18
    invoke-virtual {p0, p2}, Lq8/je;->p0(Landroid/graphics/drawable/Drawable;)V

    .line 19
    .line 20
    .line 21
    return v1

    .line 22
    :cond_1
    const/16 v0, 0x164

    .line 23
    .line 24
    if-ne v0, p1, :cond_2

    .line 25
    .line 26
    check-cast p2, Ljava/lang/Integer;

    .line 27
    .line 28
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 29
    .line 30
    .line 31
    move-result p1

    .line 32
    invoke-virtual {p0, p1}, Lq8/je;->r0(I)V

    .line 33
    .line 34
    .line 35
    return v1

    .line 36
    :cond_2
    const/16 v0, 0x163

    .line 37
    .line 38
    if-ne v0, p1, :cond_3

    .line 39
    .line 40
    check-cast p2, Ljava/lang/String;

    .line 41
    .line 42
    invoke-virtual {p0, p2}, Lq8/je;->q0(Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    return v1

    .line 46
    :cond_3
    const/4 p0, 0x0

    .line 47
    return p0
.end method

.method public final l()V
    .locals 28

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v2, v1, Lq8/je;->g0:J

    .line 5
    .line 6
    const-wide/16 v4, 0x0

    .line 7
    .line 8
    iput-wide v4, v1, Lq8/je;->g0:J

    .line 9
    .line 10
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    iget-object v0, v1, Lq8/ie;->e0:Landroid/graphics/drawable/Drawable;

    .line 12
    .line 13
    iget-object v6, v1, Lq8/ie;->f0:Landroid/graphics/drawable/Drawable;

    .line 14
    .line 15
    iget v7, v1, Lq8/ie;->d0:I

    .line 16
    .line 17
    iget-object v8, v1, Lq8/ie;->c0:Ljava/lang/String;

    .line 18
    .line 19
    const-wide/16 v9, 0x11

    .line 20
    .line 21
    and-long v11, v2, v9

    .line 22
    .line 23
    cmp-long v11, v11, v4

    .line 24
    .line 25
    const/4 v12, 0x0

    .line 26
    const/4 v13, 0x1

    .line 27
    const/4 v14, 0x0

    .line 28
    if-eqz v11, :cond_4

    .line 29
    .line 30
    if-nez v0, :cond_0

    .line 31
    .line 32
    move v15, v13

    .line 33
    goto :goto_0

    .line 34
    :cond_0
    move v15, v14

    .line 35
    :goto_0
    if-eqz v11, :cond_2

    .line 36
    .line 37
    if-eqz v15, :cond_1

    .line 38
    .line 39
    const-wide/16 v16, 0x140

    .line 40
    .line 41
    :goto_1
    or-long v2, v2, v16

    .line 42
    .line 43
    goto :goto_2

    .line 44
    :cond_1
    const-wide/16 v16, 0xa0

    .line 45
    .line 46
    goto :goto_1

    .line 47
    :cond_2
    :goto_2
    if-eqz v15, :cond_3

    .line 48
    .line 49
    iget-object v11, v1, Lq8/ie;->a0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 50
    .line 51
    invoke-virtual {v11}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 52
    .line 53
    .line 54
    move-result-object v11

    .line 55
    move-wide/from16 v16, v4

    .line 56
    .line 57
    const v4, 0x7f070404

    .line 58
    .line 59
    .line 60
    invoke-virtual {v11, v4}, Landroid/content/res/Resources;->getDimension(I)F

    .line 61
    .line 62
    .line 63
    move-result v4

    .line 64
    goto :goto_3

    .line 65
    :cond_3
    move-wide/from16 v16, v4

    .line 66
    .line 67
    iget-object v4, v1, Lq8/ie;->a0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 68
    .line 69
    invoke-virtual {v4}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 70
    .line 71
    .line 72
    move-result-object v4

    .line 73
    const v5, 0x7f070138

    .line 74
    .line 75
    .line 76
    invoke-virtual {v4, v5}, Landroid/content/res/Resources;->getDimension(I)F

    .line 77
    .line 78
    .line 79
    move-result v4

    .line 80
    goto :goto_3

    .line 81
    :cond_4
    move-wide/from16 v16, v4

    .line 82
    .line 83
    move v4, v12

    .line 84
    move v15, v14

    .line 85
    :goto_3
    const-wide/16 v18, 0x12

    .line 86
    .line 87
    and-long v20, v2, v18

    .line 88
    .line 89
    cmp-long v5, v20, v16

    .line 90
    .line 91
    if-eqz v5, :cond_7

    .line 92
    .line 93
    if-nez v6, :cond_5

    .line 94
    .line 95
    move v11, v13

    .line 96
    goto :goto_4

    .line 97
    :cond_5
    move v11, v14

    .line 98
    :goto_4
    if-eqz v5, :cond_8

    .line 99
    .line 100
    if-eqz v11, :cond_6

    .line 101
    .line 102
    const-wide/32 v20, 0x50000

    .line 103
    .line 104
    .line 105
    :goto_5
    or-long v2, v2, v20

    .line 106
    .line 107
    goto :goto_6

    .line 108
    :cond_6
    const-wide/32 v20, 0x28000

    .line 109
    .line 110
    .line 111
    goto :goto_5

    .line 112
    :cond_7
    move v11, v14

    .line 113
    :cond_8
    :goto_6
    const-wide/16 v20, 0x14

    .line 114
    .line 115
    and-long v22, v2, v20

    .line 116
    .line 117
    cmp-long v5, v22, v16

    .line 118
    .line 119
    const/16 v22, 0x8

    .line 120
    .line 121
    if-eqz v5, :cond_12

    .line 122
    .line 123
    if-le v7, v13, :cond_9

    .line 124
    .line 125
    move/from16 v23, v13

    .line 126
    .line 127
    :goto_7
    move-wide/from16 v24, v9

    .line 128
    .line 129
    goto :goto_8

    .line 130
    :cond_9
    move/from16 v23, v14

    .line 131
    .line 132
    goto :goto_7

    .line 133
    :goto_8
    const/4 v9, 0x2

    .line 134
    if-le v7, v9, :cond_a

    .line 135
    .line 136
    move v7, v13

    .line 137
    goto :goto_9

    .line 138
    :cond_a
    move v7, v14

    .line 139
    :goto_9
    if-eqz v5, :cond_c

    .line 140
    .line 141
    if-eqz v23, :cond_b

    .line 142
    .line 143
    const-wide/32 v9, 0x100400

    .line 144
    .line 145
    .line 146
    :goto_a
    or-long/2addr v2, v9

    .line 147
    goto :goto_b

    .line 148
    :cond_b
    const-wide/32 v9, 0x80200

    .line 149
    .line 150
    .line 151
    goto :goto_a

    .line 152
    :cond_c
    :goto_b
    and-long v9, v2, v20

    .line 153
    .line 154
    cmp-long v5, v9, v16

    .line 155
    .line 156
    if-eqz v5, :cond_e

    .line 157
    .line 158
    if-eqz v7, :cond_d

    .line 159
    .line 160
    const-wide/16 v9, 0x4000

    .line 161
    .line 162
    :goto_c
    or-long/2addr v2, v9

    .line 163
    goto :goto_d

    .line 164
    :cond_d
    const-wide/16 v9, 0x2000

    .line 165
    .line 166
    goto :goto_c

    .line 167
    :cond_e
    :goto_d
    if-eqz v23, :cond_f

    .line 168
    .line 169
    move v5, v14

    .line 170
    goto :goto_e

    .line 171
    :cond_f
    move/from16 v5, v22

    .line 172
    .line 173
    :goto_e
    if-eqz v23, :cond_10

    .line 174
    .line 175
    iget-object v9, v1, Lq8/ie;->X:Landroid/widget/ImageView;

    .line 176
    .line 177
    invoke-virtual {v9}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 178
    .line 179
    .line 180
    move-result-object v9

    .line 181
    const v10, 0x7f070567

    .line 182
    .line 183
    .line 184
    invoke-virtual {v9, v10}, Landroid/content/res/Resources;->getDimension(I)F

    .line 185
    .line 186
    .line 187
    move-result v12

    .line 188
    :cond_10
    if-eqz v7, :cond_11

    .line 189
    .line 190
    move v7, v14

    .line 191
    goto :goto_f

    .line 192
    :cond_11
    move/from16 v7, v22

    .line 193
    .line 194
    goto :goto_f

    .line 195
    :cond_12
    move-wide/from16 v24, v9

    .line 196
    .line 197
    move v5, v14

    .line 198
    move v7, v5

    .line 199
    :goto_f
    const-wide/16 v9, 0x18

    .line 200
    .line 201
    and-long v26, v2, v9

    .line 202
    .line 203
    cmp-long v23, v26, v16

    .line 204
    .line 205
    if-eqz v23, :cond_17

    .line 206
    .line 207
    if-nez v8, :cond_13

    .line 208
    .line 209
    goto :goto_10

    .line 210
    :cond_13
    move v13, v14

    .line 211
    :goto_10
    if-eqz v23, :cond_15

    .line 212
    .line 213
    if-eqz v13, :cond_14

    .line 214
    .line 215
    const-wide/16 v26, 0x1000

    .line 216
    .line 217
    :goto_11
    or-long v2, v2, v26

    .line 218
    .line 219
    goto :goto_12

    .line 220
    :cond_14
    const-wide/16 v26, 0x800

    .line 221
    .line 222
    goto :goto_11

    .line 223
    :cond_15
    :goto_12
    if-eqz v13, :cond_16

    .line 224
    .line 225
    goto :goto_13

    .line 226
    :cond_16
    move/from16 v22, v14

    .line 227
    .line 228
    :goto_13
    move/from16 v13, v22

    .line 229
    .line 230
    goto :goto_14

    .line 231
    :cond_17
    move v13, v14

    .line 232
    :goto_14
    and-long v22, v2, v24

    .line 233
    .line 234
    cmp-long v22, v22, v16

    .line 235
    .line 236
    const/16 v23, 0x0

    .line 237
    .line 238
    if-eqz v22, :cond_18

    .line 239
    .line 240
    if-eqz v15, :cond_19

    .line 241
    .line 242
    iget-object v0, v1, Lq8/ie;->X:Landroid/widget/ImageView;

    .line 243
    .line 244
    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 245
    .line 246
    .line 247
    move-result-object v0

    .line 248
    const v15, 0x7f0807e4

    .line 249
    .line 250
    .line 251
    invoke-static {v0, v15}, LBj/a;->f(Landroid/content/Context;I)Landroid/graphics/drawable/Drawable;

    .line 252
    .line 253
    .line 254
    move-result-object v0

    .line 255
    goto :goto_15

    .line 256
    :cond_18
    move-object/from16 v0, v23

    .line 257
    .line 258
    :cond_19
    :goto_15
    and-long v18, v2, v18

    .line 259
    .line 260
    cmp-long v15, v18, v16

    .line 261
    .line 262
    move-wide/from16 v18, v9

    .line 263
    .line 264
    if-eqz v15, :cond_1c

    .line 265
    .line 266
    const v9, 0x7f08076b

    .line 267
    .line 268
    .line 269
    if-eqz v11, :cond_1a

    .line 270
    .line 271
    iget-object v10, v1, Lq8/ie;->Y:Landroid/widget/ImageView;

    .line 272
    .line 273
    invoke-virtual {v10}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 274
    .line 275
    .line 276
    move-result-object v10

    .line 277
    invoke-static {v10, v9}, LBj/a;->f(Landroid/content/Context;I)Landroid/graphics/drawable/Drawable;

    .line 278
    .line 279
    .line 280
    move-result-object v10

    .line 281
    move-object/from16 v23, v10

    .line 282
    .line 283
    goto :goto_16

    .line 284
    :cond_1a
    move-object/from16 v23, v6

    .line 285
    .line 286
    :goto_16
    if-eqz v11, :cond_1b

    .line 287
    .line 288
    iget-object v6, v1, Lq8/ie;->Z:Landroid/widget/ImageView;

    .line 289
    .line 290
    invoke-virtual {v6}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 291
    .line 292
    .line 293
    move-result-object v6

    .line 294
    invoke-static {v6, v9}, LBj/a;->f(Landroid/content/Context;I)Landroid/graphics/drawable/Drawable;

    .line 295
    .line 296
    .line 297
    move-result-object v6

    .line 298
    :cond_1b
    move-object v9, v6

    .line 299
    move-object/from16 v6, v23

    .line 300
    .line 301
    goto :goto_17

    .line 302
    :cond_1c
    move-object/from16 v6, v23

    .line 303
    .line 304
    move-object v9, v6

    .line 305
    :goto_17
    and-long v10, v2, v20

    .line 306
    .line 307
    cmp-long v10, v10, v16

    .line 308
    .line 309
    if-eqz v10, :cond_1d

    .line 310
    .line 311
    iget-object v10, v1, Lq8/ie;->X:Landroid/widget/ImageView;

    .line 312
    .line 313
    invoke-static {v10, v12}, Lq8/I8;->z(Landroid/view/View;F)V

    .line 314
    .line 315
    .line 316
    iget-object v10, v1, Lq8/ie;->Y:Landroid/widget/ImageView;

    .line 317
    .line 318
    invoke-virtual {v10, v7}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 319
    .line 320
    .line 321
    iget-object v7, v1, Lq8/ie;->Z:Landroid/widget/ImageView;

    .line 322
    .line 323
    invoke-virtual {v7, v5}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 324
    .line 325
    .line 326
    :cond_1d
    if-eqz v22, :cond_1e

    .line 327
    .line 328
    iget-object v5, v1, Lq8/ie;->X:Landroid/widget/ImageView;

    .line 329
    .line 330
    invoke-virtual {v5, v0}, Landroid/widget/ImageView;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 331
    .line 332
    .line 333
    iget-object v0, v1, Lq8/ie;->a0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 334
    .line 335
    invoke-virtual {v0, v14, v4}, Landroid/widget/TextView;->setTextSize(IF)V

    .line 336
    .line 337
    .line 338
    :cond_1e
    and-long v2, v2, v18

    .line 339
    .line 340
    cmp-long v0, v2, v16

    .line 341
    .line 342
    if-eqz v0, :cond_1f

    .line 343
    .line 344
    iget-object v0, v1, Lq8/ie;->X:Landroid/widget/ImageView;

    .line 345
    .line 346
    invoke-virtual {v0, v13}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 347
    .line 348
    .line 349
    iget-object v0, v1, Lq8/ie;->a0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 350
    .line 351
    invoke-static {v0, v8}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 352
    .line 353
    .line 354
    iget-object v0, v1, Lq8/ie;->a0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 355
    .line 356
    invoke-virtual {v0, v13}, Landroid/view/View;->setVisibility(I)V

    .line 357
    .line 358
    .line 359
    :cond_1f
    if-eqz v15, :cond_20

    .line 360
    .line 361
    iget-object v0, v1, Lq8/ie;->Y:Landroid/widget/ImageView;

    .line 362
    .line 363
    invoke-virtual {v0, v6}, Landroid/widget/ImageView;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 364
    .line 365
    .line 366
    iget-object v0, v1, Lq8/ie;->Z:Landroid/widget/ImageView;

    .line 367
    .line 368
    invoke-virtual {v0, v9}, Landroid/widget/ImageView;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 369
    .line 370
    .line 371
    :cond_20
    return-void

    .line 372
    :catchall_0
    move-exception v0

    .line 373
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 374
    throw v0
.end method

.method public final o0(Landroid/graphics/drawable/Drawable;)V
    .locals 4

    .line 1
    iput-object p1, p0, Lq8/ie;->e0:Landroid/graphics/drawable/Drawable;

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/je;->g0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x1

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/je;->g0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    const/16 p1, 0x161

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
    iput-object p1, p0, Lq8/ie;->f0:Landroid/graphics/drawable/Drawable;

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/je;->g0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x2

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/je;->g0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    const/16 p1, 0x162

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

.method public final q0(Ljava/lang/String;)V
    .locals 4

    .line 1
    iput-object p1, p0, Lq8/ie;->c0:Ljava/lang/String;

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/je;->g0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x8

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/je;->g0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    const/16 p1, 0x163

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

.method public final r0(I)V
    .locals 4

    .line 1
    iput p1, p0, Lq8/ie;->d0:I

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/je;->g0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x4

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/je;->g0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    const/16 p1, 0x164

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
    iget-wide v0, p0, Lq8/je;->g0:J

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
    const-wide/16 v0, 0x10

    .line 3
    .line 4
    :try_start_0
    iput-wide v0, p0, Lq8/je;->g0:J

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
