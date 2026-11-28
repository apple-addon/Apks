.class public final Lq8/m3;
.super Lq8/l3;
.source "MusicApp"


# instance fields
.field public e0:J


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
    const/4 v0, 0x1

    .line 2
    const/16 v1, 0x14c

    .line 3
    .line 4
    if-ne v1, p1, :cond_0

    .line 5
    .line 6
    check-cast p2, Ljava/lang/String;

    .line 7
    .line 8
    iput-object p2, p0, Lq8/l3;->a0:Ljava/lang/String;

    .line 9
    .line 10
    monitor-enter p0

    .line 11
    :try_start_0
    iget-wide p1, p0, Lq8/m3;->e0:J

    .line 12
    .line 13
    const-wide/16 v2, 0x1

    .line 14
    .line 15
    or-long/2addr p1, v2

    .line 16
    iput-wide p1, p0, Lq8/m3;->e0:J

    .line 17
    .line 18
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 19
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 23
    .line 24
    .line 25
    return v0

    .line 26
    :catchall_0
    move-exception p1

    .line 27
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 28
    throw p1

    .line 29
    :cond_0
    const/16 v1, 0x14b

    .line 30
    .line 31
    if-ne v1, p1, :cond_1

    .line 32
    .line 33
    check-cast p2, Ljava/lang/Boolean;

    .line 34
    .line 35
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 36
    .line 37
    .line 38
    move-result p1

    .line 39
    iput-boolean p1, p0, Lq8/l3;->d0:Z

    .line 40
    .line 41
    monitor-enter p0

    .line 42
    :try_start_2
    iget-wide p1, p0, Lq8/m3;->e0:J

    .line 43
    .line 44
    const-wide/16 v2, 0x2

    .line 45
    .line 46
    or-long/2addr p1, v2

    .line 47
    iput-wide p1, p0, Lq8/m3;->e0:J

    .line 48
    .line 49
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 50
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 51
    .line 52
    .line 53
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 54
    .line 55
    .line 56
    return v0

    .line 57
    :catchall_1
    move-exception p1

    .line 58
    :try_start_3
    monitor-exit p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 59
    throw p1

    .line 60
    :cond_1
    const/16 v1, 0x66

    .line 61
    .line 62
    if-ne v1, p1, :cond_2

    .line 63
    .line 64
    check-cast p2, [Ljava/lang/String;

    .line 65
    .line 66
    iput-object p2, p0, Lq8/l3;->b0:[Ljava/lang/String;

    .line 67
    .line 68
    monitor-enter p0

    .line 69
    :try_start_4
    iget-wide p1, p0, Lq8/m3;->e0:J

    .line 70
    .line 71
    const-wide/16 v2, 0x4

    .line 72
    .line 73
    or-long/2addr p1, v2

    .line 74
    iput-wide p1, p0, Lq8/m3;->e0:J

    .line 75
    .line 76
    monitor-exit p0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 77
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 78
    .line 79
    .line 80
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 81
    .line 82
    .line 83
    return v0

    .line 84
    :catchall_2
    move-exception p1

    .line 85
    :try_start_5
    monitor-exit p0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    .line 86
    throw p1

    .line 87
    :cond_2
    const/16 v1, 0x56

    .line 88
    .line 89
    if-ne v1, p1, :cond_3

    .line 90
    .line 91
    check-cast p2, Ljava/util/List;

    .line 92
    .line 93
    iput-object p2, p0, Lq8/l3;->c0:Ljava/util/List;

    .line 94
    .line 95
    return v0

    .line 96
    :cond_3
    const/4 p0, 0x0

    .line 97
    return p0
.end method

.method public final l()V
    .locals 43

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v2, v1, Lq8/m3;->e0:J

    .line 5
    .line 6
    const-wide/16 v4, 0x0

    .line 7
    .line 8
    iput-wide v4, v1, Lq8/m3;->e0:J

    .line 9
    .line 10
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    iget-object v7, v1, Lq8/l3;->a0:Ljava/lang/String;

    .line 12
    .line 13
    iget-boolean v6, v1, Lq8/l3;->d0:Z

    .line 14
    .line 15
    iget-object v8, v1, Lq8/l3;->b0:[Ljava/lang/String;

    .line 16
    .line 17
    const-wide/16 v17, 0x12

    .line 18
    .line 19
    and-long v9, v2, v17

    .line 20
    .line 21
    cmp-long v9, v9, v4

    .line 22
    .line 23
    const/16 v19, 0x0

    .line 24
    .line 25
    if-eqz v9, :cond_2

    .line 26
    .line 27
    if-eqz v9, :cond_1

    .line 28
    .line 29
    if-eqz v6, :cond_0

    .line 30
    .line 31
    const-wide/16 v9, 0x40

    .line 32
    .line 33
    :goto_0
    or-long/2addr v2, v9

    .line 34
    goto :goto_1

    .line 35
    :cond_0
    const-wide/16 v9, 0x20

    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_1
    :goto_1
    if-eqz v6, :cond_2

    .line 39
    .line 40
    const/16 v6, 0x8

    .line 41
    .line 42
    goto :goto_2

    .line 43
    :cond_2
    move/from16 v6, v19

    .line 44
    .line 45
    :goto_2
    const-wide/16 v9, 0x14

    .line 46
    .line 47
    and-long/2addr v9, v2

    .line 48
    cmp-long v20, v9, v4

    .line 49
    .line 50
    const-wide/16 v9, 0x11

    .line 51
    .line 52
    and-long/2addr v9, v2

    .line 53
    cmp-long v9, v9, v4

    .line 54
    .line 55
    if-eqz v9, :cond_5

    .line 56
    .line 57
    iget-object v9, v1, Lq8/l3;->X:Landroidx/viewpager2/widget/ViewPager2;

    .line 58
    .line 59
    sget-object v10, Lq8/T1;->a:Landroid/view/animation/PathInterpolator;

    .line 60
    .line 61
    if-eqz v9, :cond_5

    .line 62
    .line 63
    invoke-virtual {v9}, Landroidx/viewpager2/widget/ViewPager2;->getAdapter()Landroidx/recyclerview/widget/RecyclerView$f;

    .line 64
    .line 65
    .line 66
    move-result-object v10

    .line 67
    instance-of v10, v10, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController$c;

    .line 68
    .line 69
    if-eqz v10, :cond_5

    .line 70
    .line 71
    invoke-virtual {v9}, Landroidx/viewpager2/widget/ViewPager2;->getAdapter()Landroidx/recyclerview/widget/RecyclerView$f;

    .line 72
    .line 73
    .line 74
    move-result-object v9

    .line 75
    const-string v10, "null cannot be cast to non-null type com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController.ArtworkViewPagerAdapter"

    .line 76
    .line 77
    invoke-static {v9, v10}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 78
    .line 79
    .line 80
    check-cast v9, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController$c;

    .line 81
    .line 82
    iget-object v10, v9, Landroidx/recyclerview/widget/v;->d:Landroidx/recyclerview/widget/e;

    .line 83
    .line 84
    iget-object v10, v10, Landroidx/recyclerview/widget/e;->f:Ljava/util/List;

    .line 85
    .line 86
    const-string v11, "getCurrentList(...)"

    .line 87
    .line 88
    invoke-static {v10, v11}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 89
    .line 90
    .line 91
    new-instance v11, Ljava/util/ArrayList;

    .line 92
    .line 93
    invoke-direct {v11}, Ljava/util/ArrayList;-><init>()V

    .line 94
    .line 95
    .line 96
    move-object v12, v10

    .line 97
    check-cast v12, Ljava/util/Collection;

    .line 98
    .line 99
    invoke-interface {v12}, Ljava/util/Collection;->isEmpty()Z

    .line 100
    .line 101
    .line 102
    move-result v13

    .line 103
    if-nez v13, :cond_5

    .line 104
    .line 105
    invoke-interface {v12}, Ljava/util/Collection;->size()I

    .line 106
    .line 107
    .line 108
    move-result v12

    .line 109
    move/from16 v13, v19

    .line 110
    .line 111
    :goto_3
    if-ge v13, v12, :cond_4

    .line 112
    .line 113
    invoke-interface {v10, v13}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 114
    .line 115
    .line 116
    move-result-object v14

    .line 117
    check-cast v14, Ln7/a$a;

    .line 118
    .line 119
    if-lez v13, :cond_3

    .line 120
    .line 121
    move v15, v6

    .line 122
    new-instance v6, Ln7/a$a;

    .line 123
    .line 124
    move-object/from16 v16, v8

    .line 125
    .line 126
    iget v8, v14, Ln7/a$a;->b:I

    .line 127
    .line 128
    move-object/from16 v21, v9

    .line 129
    .line 130
    iget-object v9, v14, Ln7/a$a;->c:Ljava/util/List;

    .line 131
    .line 132
    move-object/from16 v22, v10

    .line 133
    .line 134
    iget-object v10, v14, Ln7/a$a;->d:Ljava/lang/Integer;

    .line 135
    .line 136
    move-object/from16 v23, v11

    .line 137
    .line 138
    iget-object v11, v14, Ln7/a$a;->e:Ljava/lang/Integer;

    .line 139
    .line 140
    move/from16 v24, v12

    .line 141
    .line 142
    iget-object v12, v14, Ln7/a$a;->f:Landroid/graphics/drawable/Drawable;

    .line 143
    .line 144
    move/from16 v25, v13

    .line 145
    .line 146
    iget-object v13, v14, Ln7/a$a;->g:Landroid/graphics/drawable/Drawable;

    .line 147
    .line 148
    const/4 v14, 0x0

    .line 149
    move-object/from16 v26, v16

    .line 150
    .line 151
    const/16 v16, 0x300

    .line 152
    .line 153
    move/from16 v27, v15

    .line 154
    .line 155
    const/4 v15, 0x0

    .line 156
    move-wide/from16 v28, v4

    .line 157
    .line 158
    move-object/from16 v0, v21

    .line 159
    .line 160
    move-object/from16 v4, v26

    .line 161
    .line 162
    move/from16 v5, v27

    .line 163
    .line 164
    const/16 v21, 0x1

    .line 165
    .line 166
    move-wide/from16 v41, v2

    .line 167
    .line 168
    move-object/from16 v2, v23

    .line 169
    .line 170
    move/from16 v3, v24

    .line 171
    .line 172
    move-wide/from16 v23, v41

    .line 173
    .line 174
    invoke-direct/range {v6 .. v16}, Ln7/a$a;-><init>(Ljava/lang/String;ILjava/util/List;Ljava/lang/Integer;Ljava/lang/Integer;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Lfc/d;Ljava/util/List;I)V

    .line 175
    .line 176
    .line 177
    invoke-virtual {v2, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 178
    .line 179
    .line 180
    goto :goto_4

    .line 181
    :cond_3
    move-wide/from16 v23, v2

    .line 182
    .line 183
    move-wide/from16 v28, v4

    .line 184
    .line 185
    move v5, v6

    .line 186
    move-object v4, v8

    .line 187
    move-object v0, v9

    .line 188
    move-object/from16 v22, v10

    .line 189
    .line 190
    move-object v2, v11

    .line 191
    move v3, v12

    .line 192
    move/from16 v25, v13

    .line 193
    .line 194
    const/16 v21, 0x1

    .line 195
    .line 196
    invoke-static {v14}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 197
    .line 198
    .line 199
    invoke-virtual {v2, v14}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 200
    .line 201
    .line 202
    :goto_4
    add-int/lit8 v13, v25, 0x1

    .line 203
    .line 204
    move-object v9, v0

    .line 205
    move-object v11, v2

    .line 206
    move v12, v3

    .line 207
    move-object v8, v4

    .line 208
    move v6, v5

    .line 209
    move-object/from16 v10, v22

    .line 210
    .line 211
    move-wide/from16 v2, v23

    .line 212
    .line 213
    move-wide/from16 v4, v28

    .line 214
    .line 215
    goto :goto_3

    .line 216
    :cond_4
    move-wide/from16 v23, v2

    .line 217
    .line 218
    move-wide/from16 v28, v4

    .line 219
    .line 220
    move v5, v6

    .line 221
    move-object v4, v8

    .line 222
    move-object v0, v9

    .line 223
    move-object v2, v11

    .line 224
    const/16 v21, 0x1

    .line 225
    .line 226
    invoke-virtual {v0, v2}, Landroidx/recyclerview/widget/v;->x(Ljava/util/List;)V

    .line 227
    .line 228
    .line 229
    goto :goto_5

    .line 230
    :cond_5
    move-wide/from16 v23, v2

    .line 231
    .line 232
    move-wide/from16 v28, v4

    .line 233
    .line 234
    move v5, v6

    .line 235
    move-object v4, v8

    .line 236
    const/16 v21, 0x1

    .line 237
    .line 238
    :goto_5
    if-eqz v20, :cond_8

    .line 239
    .line 240
    iget-object v0, v1, Lq8/l3;->X:Landroidx/viewpager2/widget/ViewPager2;

    .line 241
    .line 242
    sget-object v2, Lq8/T1;->a:Landroid/view/animation/PathInterpolator;

    .line 243
    .line 244
    if-eqz v0, :cond_8

    .line 245
    .line 246
    invoke-virtual {v0}, Landroidx/viewpager2/widget/ViewPager2;->getAdapter()Landroidx/recyclerview/widget/RecyclerView$f;

    .line 247
    .line 248
    .line 249
    move-result-object v2

    .line 250
    instance-of v2, v2, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController$c;

    .line 251
    .line 252
    if-eqz v2, :cond_8

    .line 253
    .line 254
    invoke-virtual {v0}, Landroidx/viewpager2/widget/ViewPager2;->getAdapter()Landroidx/recyclerview/widget/RecyclerView$f;

    .line 255
    .line 256
    .line 257
    move-result-object v0

    .line 258
    const-string v2, "null cannot be cast to non-null type com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController.ArtworkViewPagerAdapter"

    .line 259
    .line 260
    invoke-static {v0, v2}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 261
    .line 262
    .line 263
    check-cast v0, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController$c;

    .line 264
    .line 265
    iput-object v4, v0, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController$c;->g:[Ljava/lang/String;

    .line 266
    .line 267
    iget-object v2, v0, Landroidx/recyclerview/widget/v;->d:Landroidx/recyclerview/widget/e;

    .line 268
    .line 269
    iget-object v2, v2, Landroidx/recyclerview/widget/e;->f:Ljava/util/List;

    .line 270
    .line 271
    const-string v3, "getCurrentList(...)"

    .line 272
    .line 273
    invoke-static {v2, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 274
    .line 275
    .line 276
    new-instance v3, Ljava/util/ArrayList;

    .line 277
    .line 278
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 279
    .line 280
    .line 281
    move-object v6, v2

    .line 282
    check-cast v6, Ljava/util/Collection;

    .line 283
    .line 284
    invoke-interface {v6}, Ljava/util/Collection;->isEmpty()Z

    .line 285
    .line 286
    .line 287
    move-result v7

    .line 288
    if-nez v7, :cond_8

    .line 289
    .line 290
    invoke-interface {v6}, Ljava/util/Collection;->size()I

    .line 291
    .line 292
    .line 293
    move-result v6

    .line 294
    move/from16 v7, v19

    .line 295
    .line 296
    :goto_6
    if-ge v7, v6, :cond_7

    .line 297
    .line 298
    invoke-interface {v2, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 299
    .line 300
    .line 301
    move-result-object v8

    .line 302
    check-cast v8, Ln7/a$a;

    .line 303
    .line 304
    if-eqz v4, :cond_6

    .line 305
    .line 306
    array-length v9, v4

    .line 307
    move/from16 v10, v21

    .line 308
    .line 309
    if-ne v9, v10, :cond_6

    .line 310
    .line 311
    new-instance v30, Ln7/a$a;

    .line 312
    .line 313
    iget-object v9, v8, Ln7/a$a;->a:Ljava/lang/String;

    .line 314
    .line 315
    invoke-static {v4}, Lbi/n;->m0([Ljava/lang/Object;)Ljava/util/List;

    .line 316
    .line 317
    .line 318
    move-result-object v39

    .line 319
    iget v10, v8, Ln7/a$a;->b:I

    .line 320
    .line 321
    iget-object v11, v8, Ln7/a$a;->c:Ljava/util/List;

    .line 322
    .line 323
    iget-object v12, v8, Ln7/a$a;->d:Ljava/lang/Integer;

    .line 324
    .line 325
    iget-object v13, v8, Ln7/a$a;->e:Ljava/lang/Integer;

    .line 326
    .line 327
    iget-object v14, v8, Ln7/a$a;->f:Landroid/graphics/drawable/Drawable;

    .line 328
    .line 329
    iget-object v8, v8, Ln7/a$a;->g:Landroid/graphics/drawable/Drawable;

    .line 330
    .line 331
    const/16 v38, 0x0

    .line 332
    .line 333
    const/16 v40, 0x280

    .line 334
    .line 335
    move-object/from16 v37, v8

    .line 336
    .line 337
    move-object/from16 v31, v9

    .line 338
    .line 339
    move/from16 v32, v10

    .line 340
    .line 341
    move-object/from16 v33, v11

    .line 342
    .line 343
    move-object/from16 v34, v12

    .line 344
    .line 345
    move-object/from16 v35, v13

    .line 346
    .line 347
    move-object/from16 v36, v14

    .line 348
    .line 349
    invoke-direct/range {v30 .. v40}, Ln7/a$a;-><init>(Ljava/lang/String;ILjava/util/List;Ljava/lang/Integer;Ljava/lang/Integer;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Lfc/d;Ljava/util/List;I)V

    .line 350
    .line 351
    .line 352
    move-object/from16 v8, v30

    .line 353
    .line 354
    invoke-virtual {v3, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 355
    .line 356
    .line 357
    :goto_7
    const/16 v21, 0x1

    .line 358
    .line 359
    goto :goto_8

    .line 360
    :cond_6
    invoke-static {v8}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 361
    .line 362
    .line 363
    invoke-virtual {v3, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 364
    .line 365
    .line 366
    goto :goto_7

    .line 367
    :goto_8
    add-int/lit8 v7, v7, 0x1

    .line 368
    .line 369
    goto :goto_6

    .line 370
    :cond_7
    invoke-virtual {v0, v3}, Landroidx/recyclerview/widget/v;->x(Ljava/util/List;)V

    .line 371
    .line 372
    .line 373
    :cond_8
    and-long v2, v23, v17

    .line 374
    .line 375
    cmp-long v0, v2, v28

    .line 376
    .line 377
    if-eqz v0, :cond_9

    .line 378
    .line 379
    iget-object v0, v1, Lq8/l3;->Y:Lcom/google/android/material/tabs/TabLayout;

    .line 380
    .line 381
    invoke-virtual {v0, v5}, Landroid/view/View;->setVisibility(I)V

    .line 382
    .line 383
    .line 384
    :cond_9
    return-void

    .line 385
    :catchall_0
    move-exception v0

    .line 386
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 387
    throw v0
.end method

.method public final v()Z
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-wide v0, p0, Lq8/m3;->e0:J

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
    iput-wide v0, p0, Lq8/m3;->e0:J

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
