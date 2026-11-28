.class public final Lq8/L2;
.super Lq8/K2;
.source "MusicApp"


# instance fields
.field public l0:J


# virtual methods
.method public final S(IILjava/lang/Object;)Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public final j0(ILjava/lang/Object;)Z
    .locals 4

    .line 1
    const/16 v0, 0x150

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
    invoke-virtual {p0, p2}, Lq8/L2;->r0(Ljava/lang/Integer;)V

    .line 9
    .line 10
    .line 11
    return v1

    .line 12
    :cond_0
    const/16 v0, 0xbe

    .line 13
    .line 14
    if-ne v0, p1, :cond_1

    .line 15
    .line 16
    check-cast p2, Ljava/lang/String;

    .line 17
    .line 18
    invoke-virtual {p0, p2}, Lq8/L2;->setImageUrl(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    return v1

    .line 22
    :cond_1
    const/16 v0, 0x9a

    .line 23
    .line 24
    if-ne v0, p1, :cond_2

    .line 25
    .line 26
    check-cast p2, Ljava/lang/Boolean;

    .line 27
    .line 28
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 29
    .line 30
    .line 31
    move-result p1

    .line 32
    invoke-virtual {p0, p1}, Lq8/L2;->p0(Z)V

    .line 33
    .line 34
    .line 35
    return v1

    .line 36
    :cond_2
    const/16 v0, 0x44

    .line 37
    .line 38
    if-ne v0, p1, :cond_3

    .line 39
    .line 40
    check-cast p2, Ljava/lang/String;

    .line 41
    .line 42
    invoke-virtual {p0, p2}, Lq8/L2;->setCaption(Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    return v1

    .line 46
    :cond_3
    const/16 v0, 0x143

    .line 47
    .line 48
    if-ne v0, p1, :cond_4

    .line 49
    .line 50
    check-cast p2, Ljava/lang/Integer;

    .line 51
    .line 52
    invoke-virtual {p0, p2}, Lq8/L2;->q0(Ljava/lang/Integer;)V

    .line 53
    .line 54
    .line 55
    return v1

    .line 56
    :cond_4
    const/16 v0, 0x1c

    .line 57
    .line 58
    if-ne v0, p1, :cond_5

    .line 59
    .line 60
    check-cast p2, Lcom/apple/android/music/i0;

    .line 61
    .line 62
    invoke-virtual {p0, p2}, Lq8/L2;->o0(Lcom/apple/android/music/i0;)V

    .line 63
    .line 64
    .line 65
    return v1

    .line 66
    :cond_5
    const/16 v0, 0x1b9

    .line 67
    .line 68
    if-ne v0, p1, :cond_6

    .line 69
    .line 70
    check-cast p2, Ljava/lang/String;

    .line 71
    .line 72
    invoke-virtual {p0, p2}, Lq8/L2;->setTitle(Ljava/lang/String;)V

    .line 73
    .line 74
    .line 75
    return v1

    .line 76
    :cond_6
    const/16 v0, 0xbc

    .line 77
    .line 78
    if-ne v0, p1, :cond_7

    .line 79
    .line 80
    check-cast p2, Landroid/graphics/drawable/Drawable;

    .line 81
    .line 82
    iput-object p2, p0, Lq8/K2;->e0:Landroid/graphics/drawable/Drawable;

    .line 83
    .line 84
    monitor-enter p0

    .line 85
    :try_start_0
    iget-wide p1, p0, Lq8/L2;->l0:J

    .line 86
    .line 87
    const-wide/16 v2, 0x80

    .line 88
    .line 89
    or-long/2addr p1, v2

    .line 90
    iput-wide p1, p0, Lq8/L2;->l0:J

    .line 91
    .line 92
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 93
    invoke-virtual {p0, v0}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 94
    .line 95
    .line 96
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 97
    .line 98
    .line 99
    return v1

    .line 100
    :catchall_0
    move-exception p1

    .line 101
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 102
    throw p1

    .line 103
    :cond_7
    const/4 p0, 0x0

    .line 104
    return p0
.end method

.method public final l()V
    .locals 32

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v2, v1, Lq8/L2;->l0:J

    .line 5
    .line 6
    const-wide/16 v4, 0x0

    .line 7
    .line 8
    iput-wide v4, v1, Lq8/L2;->l0:J

    .line 9
    .line 10
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    iget-object v0, v1, Lq8/K2;->i0:Ljava/lang/Integer;

    .line 12
    .line 13
    iget-object v8, v1, Lq8/K2;->d0:Ljava/lang/String;

    .line 14
    .line 15
    iget-boolean v6, v1, Lq8/K2;->k0:Z

    .line 16
    .line 17
    iget-object v7, v1, Lq8/K2;->h0:Ljava/lang/String;

    .line 18
    .line 19
    iget-object v14, v1, Lq8/K2;->f0:Ljava/lang/Integer;

    .line 20
    .line 21
    iget-object v13, v1, Lq8/K2;->j0:Lcom/apple/android/music/i0;

    .line 22
    .line 23
    iget-object v9, v1, Lq8/K2;->g0:Ljava/lang/String;

    .line 24
    .line 25
    iget-object v10, v1, Lq8/K2;->e0:Landroid/graphics/drawable/Drawable;

    .line 26
    .line 27
    const-wide/16 v17, 0x101

    .line 28
    .line 29
    and-long v11, v2, v17

    .line 30
    .line 31
    cmp-long v11, v11, v4

    .line 32
    .line 33
    if-eqz v11, :cond_3

    .line 34
    .line 35
    invoke-static {v0}, Landroidx/databinding/ViewDataBinding;->e0(Ljava/lang/Integer;)I

    .line 36
    .line 37
    .line 38
    move-result v0

    .line 39
    if-nez v0, :cond_0

    .line 40
    .line 41
    const/4 v0, 0x1

    .line 42
    goto :goto_0

    .line 43
    :cond_0
    const/4 v0, 0x0

    .line 44
    :goto_0
    if-eqz v11, :cond_2

    .line 45
    .line 46
    if-eqz v0, :cond_1

    .line 47
    .line 48
    const-wide/32 v19, 0x40000

    .line 49
    .line 50
    .line 51
    :goto_1
    or-long v2, v2, v19

    .line 52
    .line 53
    goto :goto_2

    .line 54
    :cond_1
    const-wide/32 v19, 0x20000

    .line 55
    .line 56
    .line 57
    goto :goto_1

    .line 58
    :cond_2
    :goto_2
    if-eqz v0, :cond_3

    .line 59
    .line 60
    const/16 v0, 0x8

    .line 61
    .line 62
    goto :goto_3

    .line 63
    :cond_3
    const/4 v0, 0x0

    .line 64
    :goto_3
    const-wide/16 v19, 0x104

    .line 65
    .line 66
    and-long v21, v2, v19

    .line 67
    .line 68
    cmp-long v11, v21, v4

    .line 69
    .line 70
    if-eqz v11, :cond_8

    .line 71
    .line 72
    if-eqz v11, :cond_5

    .line 73
    .line 74
    if-eqz v6, :cond_4

    .line 75
    .line 76
    const-wide/32 v21, 0x14000

    .line 77
    .line 78
    .line 79
    :goto_4
    or-long v2, v2, v21

    .line 80
    .line 81
    goto :goto_5

    .line 82
    :cond_4
    const-wide/32 v21, 0xa000

    .line 83
    .line 84
    .line 85
    goto :goto_4

    .line 86
    :cond_5
    :goto_5
    xor-int/lit8 v11, v6, 0x1

    .line 87
    .line 88
    if-eqz v6, :cond_6

    .line 89
    .line 90
    const/16 v16, 0x0

    .line 91
    .line 92
    goto :goto_6

    .line 93
    :cond_6
    const/16 v16, 0x8

    .line 94
    .line 95
    :goto_6
    if-eqz v6, :cond_7

    .line 96
    .line 97
    const v6, 0x101030e

    .line 98
    .line 99
    .line 100
    goto :goto_7

    .line 101
    :cond_7
    const v6, 0x106000d

    .line 102
    .line 103
    .line 104
    :goto_7
    move-wide/from16 v21, v4

    .line 105
    .line 106
    move/from16 v4, v16

    .line 107
    .line 108
    goto :goto_8

    .line 109
    :cond_8
    move-wide/from16 v21, v4

    .line 110
    .line 111
    const/4 v4, 0x0

    .line 112
    const/4 v6, 0x0

    .line 113
    const/4 v11, 0x0

    .line 114
    :goto_8
    const-wide/16 v23, 0x108

    .line 115
    .line 116
    and-long v25, v2, v23

    .line 117
    .line 118
    cmp-long v5, v25, v21

    .line 119
    .line 120
    const/16 v16, 0x0

    .line 121
    .line 122
    if-eqz v5, :cond_d

    .line 123
    .line 124
    invoke-static {v7}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 125
    .line 126
    .line 127
    move-result v26

    .line 128
    iget-object v15, v1, Lq8/K2;->X:Lcom/apple/android/music/common/views/CustomTextView;

    .line 129
    .line 130
    invoke-virtual {v15}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 131
    .line 132
    .line 133
    move-result-object v15

    .line 134
    const v12, 0x7f14024c

    .line 135
    .line 136
    .line 137
    move-wide/from16 v28, v2

    .line 138
    .line 139
    filled-new-array {v7}, [Ljava/lang/Object;

    .line 140
    .line 141
    .line 142
    move-result-object v2

    .line 143
    invoke-virtual {v15, v12, v2}, Landroid/content/res/Resources;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 144
    .line 145
    .line 146
    move-result-object v2

    .line 147
    if-eqz v5, :cond_a

    .line 148
    .line 149
    if-eqz v26, :cond_9

    .line 150
    .line 151
    const-wide/16 v30, 0x1400

    .line 152
    .line 153
    :goto_9
    or-long v28, v28, v30

    .line 154
    .line 155
    goto :goto_a

    .line 156
    :cond_9
    const-wide/16 v30, 0xa00

    .line 157
    .line 158
    goto :goto_9

    .line 159
    :cond_a
    :goto_a
    if-eqz v26, :cond_b

    .line 160
    .line 161
    const/16 v12, 0x8

    .line 162
    .line 163
    goto :goto_b

    .line 164
    :cond_b
    const/4 v12, 0x0

    .line 165
    :goto_b
    if-eqz v26, :cond_c

    .line 166
    .line 167
    iget-object v3, v1, Lq8/K2;->Y:Lcom/apple/android/music/common/views/CustomTextView;

    .line 168
    .line 169
    invoke-virtual {v3}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 170
    .line 171
    .line 172
    move-result-object v3

    .line 173
    const v5, 0x7f0701f4

    .line 174
    .line 175
    .line 176
    invoke-virtual {v3, v5}, Landroid/content/res/Resources;->getDimension(I)F

    .line 177
    .line 178
    .line 179
    move-result v3

    .line 180
    goto :goto_c

    .line 181
    :cond_c
    const/4 v3, 0x0

    .line 182
    :goto_c
    move-object v5, v2

    .line 183
    move v15, v12

    .line 184
    move v12, v3

    .line 185
    move-wide/from16 v2, v28

    .line 186
    .line 187
    goto :goto_d

    .line 188
    :cond_d
    move-wide/from16 v28, v2

    .line 189
    .line 190
    move-object/from16 v5, v16

    .line 191
    .line 192
    const/4 v12, 0x0

    .line 193
    const/4 v15, 0x0

    .line 194
    :goto_d
    const-wide/16 v25, 0x140

    .line 195
    .line 196
    and-long v25, v2, v25

    .line 197
    .line 198
    cmp-long v25, v25, v21

    .line 199
    .line 200
    move-wide/from16 v26, v2

    .line 201
    .line 202
    if-eqz v25, :cond_e

    .line 203
    .line 204
    iget-object v2, v1, Lq8/K2;->Y:Lcom/apple/android/music/common/views/CustomTextView;

    .line 205
    .line 206
    invoke-virtual {v2}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 207
    .line 208
    .line 209
    move-result-object v2

    .line 210
    const v3, 0x7f14024d

    .line 211
    .line 212
    .line 213
    move-object/from16 v28, v8

    .line 214
    .line 215
    filled-new-array {v9}, [Ljava/lang/Object;

    .line 216
    .line 217
    .line 218
    move-result-object v8

    .line 219
    invoke-virtual {v2, v3, v8}, Landroid/content/res/Resources;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 220
    .line 221
    .line 222
    move-result-object v16

    .line 223
    :goto_e
    move-object/from16 v2, v16

    .line 224
    .line 225
    goto :goto_f

    .line 226
    :cond_e
    move-object/from16 v28, v8

    .line 227
    .line 228
    goto :goto_e

    .line 229
    :goto_f
    const-wide/16 v29, 0x180

    .line 230
    .line 231
    and-long v29, v26, v29

    .line 232
    .line 233
    cmp-long v3, v29, v21

    .line 234
    .line 235
    and-long v23, v26, v23

    .line 236
    .line 237
    cmp-long v8, v23, v21

    .line 238
    .line 239
    move/from16 v16, v3

    .line 240
    .line 241
    const/4 v3, 0x4

    .line 242
    if-eqz v8, :cond_10

    .line 243
    .line 244
    sget v8, Landroidx/databinding/ViewDataBinding;->L:I

    .line 245
    .line 246
    if-lt v8, v3, :cond_f

    .line 247
    .line 248
    iget-object v8, v1, Lq8/K2;->X:Lcom/apple/android/music/common/views/CustomTextView;

    .line 249
    .line 250
    invoke-virtual {v8, v5}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 251
    .line 252
    .line 253
    :cond_f
    iget-object v5, v1, Lq8/K2;->X:Lcom/apple/android/music/common/views/CustomTextView;

    .line 254
    .line 255
    invoke-static {v5, v7}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 256
    .line 257
    .line 258
    iget-object v5, v1, Lq8/K2;->X:Lcom/apple/android/music/common/views/CustomTextView;

    .line 259
    .line 260
    invoke-virtual {v5, v15}, Landroid/view/View;->setVisibility(I)V

    .line 261
    .line 262
    .line 263
    iget-object v5, v1, Lq8/K2;->Y:Lcom/apple/android/music/common/views/CustomTextView;

    .line 264
    .line 265
    const/4 v7, 0x0

    .line 266
    invoke-static {v5, v7, v12}, Lq8/G0;->A(Landroid/view/View;FF)V

    .line 267
    .line 268
    .line 269
    :cond_10
    if-eqz v25, :cond_12

    .line 270
    .line 271
    sget v5, Landroidx/databinding/ViewDataBinding;->L:I

    .line 272
    .line 273
    if-lt v5, v3, :cond_11

    .line 274
    .line 275
    iget-object v3, v1, Lq8/K2;->Y:Lcom/apple/android/music/common/views/CustomTextView;

    .line 276
    .line 277
    invoke-virtual {v3, v2}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 278
    .line 279
    .line 280
    :cond_11
    iget-object v2, v1, Lq8/K2;->Y:Lcom/apple/android/music/common/views/CustomTextView;

    .line 281
    .line 282
    invoke-static {v2, v9}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 283
    .line 284
    .line 285
    :cond_12
    if-eqz v16, :cond_13

    .line 286
    .line 287
    iget-object v2, v1, Lq8/K2;->Z:Lcom/apple/android/music/common/CustomImageView;

    .line 288
    .line 289
    invoke-virtual {v2, v10}, Lcom/apple/android/music/common/CustomImageView;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 290
    .line 291
    .line 292
    :cond_13
    and-long v2, v26, v19

    .line 293
    .line 294
    cmp-long v2, v2, v21

    .line 295
    .line 296
    if-eqz v2, :cond_14

    .line 297
    .line 298
    iget-object v2, v1, Lq8/K2;->Z:Lcom/apple/android/music/common/CustomImageView;

    .line 299
    .line 300
    invoke-virtual {v2, v11}, Lcom/apple/android/music/common/CustomImageView;->setSuppressClickState(Z)V

    .line 301
    .line 302
    .line 303
    iget-object v2, v1, Lq8/K2;->a0:Landroid/widget/ImageView;

    .line 304
    .line 305
    invoke-virtual {v2, v4}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 306
    .line 307
    .line 308
    iget-object v2, v1, Lq8/K2;->b0:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 309
    .line 310
    new-instance v3, Landroid/graphics/drawable/ColorDrawable;

    .line 311
    .line 312
    invoke-direct {v3, v6}, Landroid/graphics/drawable/ColorDrawable;-><init>(I)V

    .line 313
    .line 314
    .line 315
    invoke-virtual {v2, v3}, Landroid/view/View;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 316
    .line 317
    .line 318
    :cond_14
    const-wide/16 v2, 0x132

    .line 319
    .line 320
    and-long v2, v26, v2

    .line 321
    .line 322
    cmp-long v2, v2, v21

    .line 323
    .line 324
    if-eqz v2, :cond_15

    .line 325
    .line 326
    iget-object v2, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 327
    .line 328
    move-object v6, v2

    .line 329
    check-cast v6, Lq8/w0;

    .line 330
    .line 331
    iget-object v7, v1, Lq8/K2;->Z:Lcom/apple/android/music/common/CustomImageView;

    .line 332
    .line 333
    const/4 v11, 0x0

    .line 334
    const/4 v12, 0x0

    .line 335
    const/4 v9, 0x0

    .line 336
    const/4 v10, 0x0

    .line 337
    const/4 v15, 0x0

    .line 338
    const/16 v16, 0x0

    .line 339
    .line 340
    move-object/from16 v8, v28

    .line 341
    .line 342
    invoke-static/range {v6 .. v16}, Lq8/G0;->n(Lq8/w0;Landroid/view/View;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;ZLj7/a;Lcom/apple/android/music/i0;Ljava/lang/Integer;IZ)V

    .line 343
    .line 344
    .line 345
    :cond_15
    and-long v2, v26, v17

    .line 346
    .line 347
    cmp-long v2, v2, v21

    .line 348
    .line 349
    if-eqz v2, :cond_16

    .line 350
    .line 351
    iget-object v1, v1, Lq8/K2;->c0:Landroid/view/View;

    .line 352
    .line 353
    invoke-virtual {v1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 354
    .line 355
    .line 356
    :cond_16
    return-void

    .line 357
    :catchall_0
    move-exception v0

    .line 358
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 359
    throw v0
.end method

.method public final o0(Lcom/apple/android/music/i0;)V
    .locals 4

    .line 1
    iput-object p1, p0, Lq8/K2;->j0:Lcom/apple/android/music/i0;

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/L2;->l0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x20

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/L2;->l0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    const/16 p1, 0x1c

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

.method public final p0(Z)V
    .locals 4

    .line 1
    iput-boolean p1, p0, Lq8/K2;->k0:Z

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/L2;->l0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x4

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/L2;->l0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    const/16 p1, 0x9a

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

.method public final q0(Ljava/lang/Integer;)V
    .locals 4

    .line 1
    iput-object p1, p0, Lq8/K2;->f0:Ljava/lang/Integer;

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/L2;->l0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x10

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/L2;->l0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    const/16 p1, 0x143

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
    iput-object p1, p0, Lq8/K2;->i0:Ljava/lang/Integer;

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/L2;->l0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x1

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/L2;->l0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    const/16 p1, 0x150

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

.method public final setCaption(Ljava/lang/String;)V
    .locals 4

    .line 1
    iput-object p1, p0, Lq8/K2;->h0:Ljava/lang/String;

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/L2;->l0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x8

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/L2;->l0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    const/16 p1, 0x44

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

.method public final setImageUrl(Ljava/lang/String;)V
    .locals 4

    .line 1
    iput-object p1, p0, Lq8/K2;->d0:Ljava/lang/String;

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/L2;->l0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x2

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/L2;->l0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    const/16 p1, 0xbe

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
    iput-object p1, p0, Lq8/K2;->g0:Ljava/lang/String;

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/L2;->l0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x40

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/L2;->l0:J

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
    iget-wide v0, p0, Lq8/L2;->l0:J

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
    const-wide/16 v0, 0x100

    .line 3
    .line 4
    :try_start_0
    iput-wide v0, p0, Lq8/L2;->l0:J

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
