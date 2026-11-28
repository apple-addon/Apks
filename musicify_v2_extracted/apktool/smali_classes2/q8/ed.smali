.class public final Lq8/ed;
.super Lq8/dd;
.source "MusicApp"


# instance fields
.field public c0:J


# virtual methods
.method public final S(IILjava/lang/Object;)Z
    .locals 2

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    goto :goto_0

    .line 4
    :cond_0
    check-cast p3, Lcom/apple/android/music/model/CollectionItemView;

    .line 5
    .line 6
    const/4 p1, 0x1

    .line 7
    if-nez p2, :cond_1

    .line 8
    .line 9
    monitor-enter p0

    .line 10
    :try_start_0
    iget-wide p2, p0, Lq8/ed;->c0:J

    .line 11
    .line 12
    const-wide/16 v0, 0x1

    .line 13
    .line 14
    or-long/2addr p2, v0

    .line 15
    iput-wide p2, p0, Lq8/ed;->c0:J

    .line 16
    .line 17
    monitor-exit p0

    .line 18
    return p1

    .line 19
    :catchall_0
    move-exception p1

    .line 20
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 21
    throw p1

    .line 22
    :cond_1
    const/16 p3, 0xbe

    .line 23
    .line 24
    if-ne p2, p3, :cond_2

    .line 25
    .line 26
    monitor-enter p0

    .line 27
    :try_start_1
    iget-wide p2, p0, Lq8/ed;->c0:J

    .line 28
    .line 29
    const-wide/16 v0, 0x8

    .line 30
    .line 31
    or-long/2addr p2, v0

    .line 32
    iput-wide p2, p0, Lq8/ed;->c0:J

    .line 33
    .line 34
    monitor-exit p0

    .line 35
    return p1

    .line 36
    :catchall_1
    move-exception p1

    .line 37
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 38
    throw p1

    .line 39
    :cond_2
    const/16 p3, 0x1b9

    .line 40
    .line 41
    if-ne p2, p3, :cond_3

    .line 42
    .line 43
    monitor-enter p0

    .line 44
    :try_start_2
    iget-wide p2, p0, Lq8/ed;->c0:J

    .line 45
    .line 46
    const-wide/16 v0, 0x10

    .line 47
    .line 48
    or-long/2addr p2, v0

    .line 49
    iput-wide p2, p0, Lq8/ed;->c0:J

    .line 50
    .line 51
    monitor-exit p0

    .line 52
    return p1

    .line 53
    :catchall_2
    move-exception p1

    .line 54
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 55
    throw p1

    .line 56
    :cond_3
    const/16 p3, 0x89

    .line 57
    .line 58
    if-ne p2, p3, :cond_4

    .line 59
    .line 60
    monitor-enter p0

    .line 61
    :try_start_3
    iget-wide p2, p0, Lq8/ed;->c0:J

    .line 62
    .line 63
    const-wide/16 v0, 0x20

    .line 64
    .line 65
    or-long/2addr p2, v0

    .line 66
    iput-wide p2, p0, Lq8/ed;->c0:J

    .line 67
    .line 68
    monitor-exit p0

    .line 69
    return p1

    .line 70
    :catchall_3
    move-exception p1

    .line 71
    monitor-exit p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_3

    .line 72
    throw p1

    .line 73
    :cond_4
    const/16 p3, 0x1a7

    .line 74
    .line 75
    if-ne p2, p3, :cond_5

    .line 76
    .line 77
    monitor-enter p0

    .line 78
    :try_start_4
    iget-wide p2, p0, Lq8/ed;->c0:J

    .line 79
    .line 80
    const-wide/16 v0, 0x40

    .line 81
    .line 82
    or-long/2addr p2, v0

    .line 83
    iput-wide p2, p0, Lq8/ed;->c0:J

    .line 84
    .line 85
    monitor-exit p0

    .line 86
    return p1

    .line 87
    :catchall_4
    move-exception p1

    .line 88
    monitor-exit p0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_4

    .line 89
    throw p1

    .line 90
    :cond_5
    :goto_0
    const/4 p0, 0x0

    .line 91
    return p0
.end method

.method public final j0(ILjava/lang/Object;)Z
    .locals 2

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
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 9
    .line 10
    .line 11
    return v1

    .line 12
    :cond_0
    const/16 v0, 0x5c

    .line 13
    .line 14
    if-ne v0, p1, :cond_1

    .line 15
    .line 16
    check-cast p2, Lcom/apple/android/music/model/CollectionItemView;

    .line 17
    .line 18
    invoke-virtual {p0, p2}, Lq8/ed;->o0(Lcom/apple/android/music/model/CollectionItemView;)V

    .line 19
    .line 20
    .line 21
    return v1

    .line 22
    :cond_1
    const/16 p0, 0x5f

    .line 23
    .line 24
    if-ne p0, p1, :cond_2

    .line 25
    .line 26
    check-cast p2, Lcom/apple/android/music/player/e1;

    .line 27
    .line 28
    return v1

    .line 29
    :cond_2
    const/4 p0, 0x0

    .line 30
    return p0
.end method

.method public final l()V
    .locals 25

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v2, v1, Lq8/ed;->c0:J

    .line 5
    .line 6
    const-wide/16 v4, 0x0

    .line 7
    .line 8
    iput-wide v4, v1, Lq8/ed;->c0:J

    .line 9
    .line 10
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    iget-object v9, v1, Lq8/dd;->b0:Lcom/apple/android/music/model/CollectionItemView;

    .line 12
    .line 13
    const-wide/16 v6, 0xf9

    .line 14
    .line 15
    and-long/2addr v6, v2

    .line 16
    cmp-long v0, v6, v4

    .line 17
    .line 18
    const-wide/16 v6, 0x89

    .line 19
    .line 20
    const-wide/16 v17, 0xb1

    .line 21
    .line 22
    const-wide/16 v10, 0x81

    .line 23
    .line 24
    const-wide/16 v12, 0xc1

    .line 25
    .line 26
    const/4 v8, 0x0

    .line 27
    const/4 v14, 0x0

    .line 28
    const/4 v15, 0x0

    .line 29
    if-eqz v0, :cond_d

    .line 30
    .line 31
    and-long v19, v2, v12

    .line 32
    .line 33
    cmp-long v0, v19, v4

    .line 34
    .line 35
    const/16 v16, 0x1

    .line 36
    .line 37
    if-eqz v0, :cond_4

    .line 38
    .line 39
    if-eqz v9, :cond_0

    .line 40
    .line 41
    invoke-interface {v9}, Lcom/apple/android/music/model/CollectionItemView;->getSubTitle()Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v19

    .line 45
    goto :goto_0

    .line 46
    :cond_0
    move-object/from16 v19, v8

    .line 47
    .line 48
    :goto_0
    if-nez v19, :cond_1

    .line 49
    .line 50
    move/from16 v19, v16

    .line 51
    .line 52
    goto :goto_1

    .line 53
    :cond_1
    move/from16 v19, v14

    .line 54
    .line 55
    :goto_1
    if-eqz v0, :cond_3

    .line 56
    .line 57
    if-eqz v19, :cond_2

    .line 58
    .line 59
    const-wide/16 v20, 0x200

    .line 60
    .line 61
    :goto_2
    or-long v2, v2, v20

    .line 62
    .line 63
    goto :goto_3

    .line 64
    :cond_2
    const-wide/16 v20, 0x100

    .line 65
    .line 66
    goto :goto_2

    .line 67
    :cond_3
    :goto_3
    if-eqz v19, :cond_4

    .line 68
    .line 69
    const/16 v0, 0x8

    .line 70
    .line 71
    goto :goto_4

    .line 72
    :cond_4
    move v0, v14

    .line 73
    :goto_4
    and-long v19, v2, v10

    .line 74
    .line 75
    cmp-long v19, v19, v4

    .line 76
    .line 77
    if-eqz v19, :cond_9

    .line 78
    .line 79
    if-eqz v9, :cond_5

    .line 80
    .line 81
    invoke-interface {v9}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 82
    .line 83
    .line 84
    move-result v15

    .line 85
    invoke-interface {v9}, Lcom/apple/android/music/model/CollectionItemView;->getArtworkBGColor()Ljava/lang/String;

    .line 86
    .line 87
    .line 88
    move-result-object v20

    .line 89
    :goto_5
    move-wide/from16 v21, v4

    .line 90
    .line 91
    goto :goto_6

    .line 92
    :cond_5
    move-object/from16 v20, v8

    .line 93
    .line 94
    move v15, v14

    .line 95
    goto :goto_5

    .line 96
    :goto_6
    const/4 v4, 0x2

    .line 97
    if-eq v15, v4, :cond_6

    .line 98
    .line 99
    const/4 v4, 0x3

    .line 100
    if-eq v15, v4, :cond_6

    .line 101
    .line 102
    const/4 v4, 0x4

    .line 103
    if-eq v15, v4, :cond_6

    .line 104
    .line 105
    const/4 v4, 0x6

    .line 106
    if-eq v15, v4, :cond_6

    .line 107
    .line 108
    const/high16 v4, 0x3f800000    # 1.0f

    .line 109
    .line 110
    :goto_7
    move v15, v4

    .line 111
    goto :goto_8

    .line 112
    :cond_6
    const v4, 0x3fe38e39

    .line 113
    .line 114
    .line 115
    goto :goto_7

    .line 116
    :goto_8
    invoke-static/range {v20 .. v20}, Lcom/apple/android/music/utils/F;->o(Ljava/lang/String;)I

    .line 117
    .line 118
    .line 119
    move-result v4

    .line 120
    const/4 v5, -0x1

    .line 121
    if-eq v4, v5, :cond_7

    .line 122
    .line 123
    goto :goto_9

    .line 124
    :cond_7
    move/from16 v16, v14

    .line 125
    .line 126
    :goto_9
    if-eqz v19, :cond_a

    .line 127
    .line 128
    if-eqz v16, :cond_8

    .line 129
    .line 130
    const-wide/16 v4, 0x800

    .line 131
    .line 132
    :goto_a
    or-long/2addr v2, v4

    .line 133
    goto :goto_b

    .line 134
    :cond_8
    const-wide/16 v4, 0x400

    .line 135
    .line 136
    goto :goto_a

    .line 137
    :cond_9
    move-wide/from16 v21, v4

    .line 138
    .line 139
    move-object/from16 v20, v8

    .line 140
    .line 141
    move/from16 v16, v14

    .line 142
    .line 143
    :cond_a
    :goto_b
    and-long v4, v2, v17

    .line 144
    .line 145
    cmp-long v4, v4, v21

    .line 146
    .line 147
    if-eqz v4, :cond_b

    .line 148
    .line 149
    if-eqz v9, :cond_b

    .line 150
    .line 151
    invoke-interface {v9}, Lcom/apple/android/music/model/CollectionItemView;->isExplicit()Z

    .line 152
    .line 153
    .line 154
    move-result v4

    .line 155
    invoke-interface {v9}, Lcom/apple/android/music/model/CollectionItemView;->getTitle()Ljava/lang/String;

    .line 156
    .line 157
    .line 158
    move-result-object v5

    .line 159
    goto :goto_c

    .line 160
    :cond_b
    move-object v5, v8

    .line 161
    move v4, v14

    .line 162
    :goto_c
    and-long v23, v2, v6

    .line 163
    .line 164
    cmp-long v19, v23, v21

    .line 165
    .line 166
    if-eqz v19, :cond_c

    .line 167
    .line 168
    if-eqz v9, :cond_c

    .line 169
    .line 170
    invoke-interface {v9}, Lcom/apple/android/music/model/CollectionItemView;->getImageUrl()Ljava/lang/String;

    .line 171
    .line 172
    .line 173
    move-result-object v19

    .line 174
    goto :goto_d

    .line 175
    :cond_c
    move-object/from16 v19, v8

    .line 176
    .line 177
    goto :goto_d

    .line 178
    :cond_d
    move-wide/from16 v21, v4

    .line 179
    .line 180
    move-object v5, v8

    .line 181
    move-object/from16 v19, v5

    .line 182
    .line 183
    move-object/from16 v20, v19

    .line 184
    .line 185
    move v0, v14

    .line 186
    move v4, v0

    .line 187
    move/from16 v16, v4

    .line 188
    .line 189
    :goto_d
    and-long/2addr v10, v2

    .line 190
    cmp-long v10, v10, v21

    .line 191
    .line 192
    if-eqz v10, :cond_f

    .line 193
    .line 194
    if-eqz v16, :cond_e

    .line 195
    .line 196
    move-wide/from16 v23, v6

    .line 197
    .line 198
    move-object/from16 v8, v20

    .line 199
    .line 200
    goto :goto_e

    .line 201
    :cond_e
    iget-object v8, v1, Lq8/dd;->Z:Lcom/apple/android/music/common/CustomImageView;

    .line 202
    .line 203
    const v11, 0x7f06002e

    .line 204
    .line 205
    .line 206
    invoke-static {v8, v11}, Landroidx/databinding/ViewDataBinding;->p(Landroid/view/View;I)I

    .line 207
    .line 208
    .line 209
    move-result v8

    .line 210
    move-wide/from16 v23, v6

    .line 211
    .line 212
    int-to-long v6, v8

    .line 213
    invoke-static {v6, v7}, Lcom/apple/android/music/utils/F;->j(J)Ljava/lang/String;

    .line 214
    .line 215
    .line 216
    move-result-object v6

    .line 217
    move-object v8, v6

    .line 218
    goto :goto_e

    .line 219
    :cond_f
    move-wide/from16 v23, v6

    .line 220
    .line 221
    :goto_e
    and-long v6, v2, v12

    .line 222
    .line 223
    cmp-long v6, v6, v21

    .line 224
    .line 225
    if-eqz v6, :cond_10

    .line 226
    .line 227
    iget-object v6, v1, Lq8/dd;->X:Lcom/apple/android/music/common/views/CustomTextView;

    .line 228
    .line 229
    invoke-virtual {v6, v0}, Landroid/view/View;->setVisibility(I)V

    .line 230
    .line 231
    .line 232
    :cond_10
    if-eqz v10, :cond_11

    .line 233
    .line 234
    iget-object v0, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 235
    .line 236
    invoke-interface {v0}, Landroidx/databinding/f;->p()Lq8/W2;

    .line 237
    .line 238
    .line 239
    move-result-object v0

    .line 240
    iget-object v6, v1, Lq8/dd;->X:Lcom/apple/android/music/common/views/CustomTextView;

    .line 241
    .line 242
    invoke-interface {v0, v6, v9}, Lq8/w0;->m(Landroid/widget/TextView;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 243
    .line 244
    .line 245
    iget-object v0, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 246
    .line 247
    invoke-interface {v0}, Landroidx/databinding/f;->p()Lq8/W2;

    .line 248
    .line 249
    .line 250
    move-result-object v0

    .line 251
    iget-object v6, v1, Lq8/dd;->X:Lcom/apple/android/music/common/views/CustomTextView;

    .line 252
    .line 253
    invoke-interface {v0, v6, v9, v14}, Lq8/w0;->d(Landroid/widget/TextView;Lcom/apple/android/music/model/CollectionItemView;Z)V

    .line 254
    .line 255
    .line 256
    iget-object v0, v1, Lq8/dd;->Z:Lcom/apple/android/music/common/CustomImageView;

    .line 257
    .line 258
    invoke-virtual {v0, v15}, Lcom/apple/android/music/common/CustomImageView;->setAspectRatio(F)V

    .line 259
    .line 260
    .line 261
    iget-object v0, v1, Lq8/dd;->Z:Lcom/apple/android/music/common/CustomImageView;

    .line 262
    .line 263
    invoke-virtual {v0, v8}, Lcom/apple/android/music/common/CustomImageView;->setBackgroundColor(Ljava/lang/String;)V

    .line 264
    .line 265
    .line 266
    iget-object v0, v1, Lq8/dd;->a0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 267
    .line 268
    invoke-static {v0, v9}, Lq8/G0;->w(Landroid/widget/TextView;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 269
    .line 270
    .line 271
    iget-object v0, v1, Lq8/dd;->a0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 272
    .line 273
    invoke-static {v0, v9}, Lq8/G0;->t(Landroid/widget/TextView;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 274
    .line 275
    .line 276
    :cond_11
    and-long v6, v2, v23

    .line 277
    .line 278
    cmp-long v0, v6, v21

    .line 279
    .line 280
    if-eqz v0, :cond_12

    .line 281
    .line 282
    iget-object v0, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 283
    .line 284
    move-object v6, v0

    .line 285
    check-cast v6, Lq8/w0;

    .line 286
    .line 287
    iget-object v7, v1, Lq8/dd;->Z:Lcom/apple/android/music/common/CustomImageView;

    .line 288
    .line 289
    const/4 v13, 0x0

    .line 290
    const/4 v14, 0x0

    .line 291
    const/4 v10, 0x0

    .line 292
    const/4 v11, 0x0

    .line 293
    const/4 v12, 0x0

    .line 294
    const/4 v15, 0x0

    .line 295
    const/16 v16, 0x0

    .line 296
    .line 297
    move-object/from16 v8, v19

    .line 298
    .line 299
    invoke-static/range {v6 .. v16}, Lq8/G0;->m(Lq8/w0;Landroid/view/View;Ljava/lang/String;Lcom/apple/android/music/model/CollectionItemView;Lj7/a;Lcom/apple/android/music/i0;[Ljava/lang/String;Ljava/lang/Integer;Lq8/G0$c;FLcom/apple/android/music/model/ArtworkVariantType;)V

    .line 300
    .line 301
    .line 302
    :cond_12
    const-wide/16 v6, 0x91

    .line 303
    .line 304
    and-long/2addr v6, v2

    .line 305
    cmp-long v0, v6, v21

    .line 306
    .line 307
    if-eqz v0, :cond_13

    .line 308
    .line 309
    iget-object v0, v1, Lq8/dd;->a0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 310
    .line 311
    invoke-static {v0, v5}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 312
    .line 313
    .line 314
    :cond_13
    and-long v2, v2, v17

    .line 315
    .line 316
    cmp-long v0, v2, v21

    .line 317
    .line 318
    if-eqz v0, :cond_14

    .line 319
    .line 320
    iget-object v0, v1, Lq8/dd;->a0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 321
    .line 322
    invoke-static {v0, v4, v5}, Lq8/T1;->b(Lcom/apple/android/music/common/views/CustomTextView;ZLjava/lang/CharSequence;)V

    .line 323
    .line 324
    .line 325
    :cond_14
    return-void

    .line 326
    :catchall_0
    move-exception v0

    .line 327
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 328
    throw v0
.end method

.method public final o0(Lcom/apple/android/music/model/CollectionItemView;)V
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, v0, p1}, Landroidx/databinding/ViewDataBinding;->n0(ILandroidx/databinding/h;)V

    .line 3
    .line 4
    .line 5
    iput-object p1, p0, Lq8/dd;->b0:Lcom/apple/android/music/model/CollectionItemView;

    .line 6
    .line 7
    monitor-enter p0

    .line 8
    :try_start_0
    iget-wide v0, p0, Lq8/ed;->c0:J

    .line 9
    .line 10
    const-wide/16 v2, 0x1

    .line 11
    .line 12
    or-long/2addr v0, v2

    .line 13
    iput-wide v0, p0, Lq8/ed;->c0:J

    .line 14
    .line 15
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 16
    const/16 p1, 0x5c

    .line 17
    .line 18
    invoke-virtual {p0, p1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 22
    .line 23
    .line 24
    return-void

    .line 25
    :catchall_0
    move-exception p1

    .line 26
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 27
    throw p1
.end method

.method public final v()Z
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-wide v0, p0, Lq8/ed;->c0:J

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
    const-wide/16 v0, 0x80

    .line 3
    .line 4
    :try_start_0
    iput-wide v0, p0, Lq8/ed;->c0:J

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
