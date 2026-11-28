.class public final Lq8/ne;
.super Lq8/me;
.source "MusicApp"


# static fields
.field public static final g0:Landroid/util/SparseIntArray;


# instance fields
.field public f0:J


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
    sput-object v0, Lq8/ne;->g0:Landroid/util/SparseIntArray;

    .line 7
    .line 8
    const v1, 0x7f0a094b

    .line 9
    .line 10
    .line 11
    const/4 v2, 0x5

    .line 12
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 13
    .line 14
    .line 15
    const v1, 0x7f0a094d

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
    .locals 2

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    goto :goto_0

    .line 4
    :cond_0
    check-cast p3, Lcom/apple/android/music/model/BaseCollectionItemView;

    .line 5
    .line 6
    if-nez p2, :cond_1

    .line 7
    .line 8
    monitor-enter p0

    .line 9
    :try_start_0
    iget-wide p1, p0, Lq8/ne;->f0:J

    .line 10
    .line 11
    const-wide/16 v0, 0x1

    .line 12
    .line 13
    or-long/2addr p1, v0

    .line 14
    iput-wide p1, p0, Lq8/ne;->f0:J

    .line 15
    .line 16
    monitor-exit p0

    .line 17
    const/4 p0, 0x1

    .line 18
    return p0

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
    :goto_0
    const/4 p0, 0x0

    .line 23
    return p0
.end method

.method public final j0(ILjava/lang/Object;)Z
    .locals 5

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    const/16 v2, 0x5c

    .line 4
    .line 5
    if-ne v2, p1, :cond_0

    .line 6
    .line 7
    check-cast p2, Lcom/apple/android/music/model/BaseCollectionItemView;

    .line 8
    .line 9
    invoke-virtual {p0, v0, p2}, Landroidx/databinding/ViewDataBinding;->n0(ILandroidx/databinding/h;)V

    .line 10
    .line 11
    .line 12
    iput-object p2, p0, Lq8/me;->c0:Lcom/apple/android/music/model/BaseCollectionItemView;

    .line 13
    .line 14
    monitor-enter p0

    .line 15
    :try_start_0
    iget-wide p1, p0, Lq8/ne;->f0:J

    .line 16
    .line 17
    const-wide/16 v3, 0x1

    .line 18
    .line 19
    or-long/2addr p1, v3

    .line 20
    iput-wide p1, p0, Lq8/ne;->f0:J

    .line 21
    .line 22
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 23
    invoke-virtual {p0, v2}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 27
    .line 28
    .line 29
    return v1

    .line 30
    :catchall_0
    move-exception p1

    .line 31
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 32
    throw p1

    .line 33
    :cond_0
    const/16 v2, 0x1c7

    .line 34
    .line 35
    if-ne v2, p1, :cond_1

    .line 36
    .line 37
    check-cast p2, Ljava/lang/String;

    .line 38
    .line 39
    iput-object p2, p0, Lq8/me;->d0:Ljava/lang/String;

    .line 40
    .line 41
    monitor-enter p0

    .line 42
    :try_start_2
    iget-wide p1, p0, Lq8/ne;->f0:J

    .line 43
    .line 44
    const-wide/16 v3, 0x2

    .line 45
    .line 46
    or-long/2addr p1, v3

    .line 47
    iput-wide p1, p0, Lq8/ne;->f0:J

    .line 48
    .line 49
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 50
    invoke-virtual {p0, v2}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 51
    .line 52
    .line 53
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 54
    .line 55
    .line 56
    return v1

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
    const/16 v2, 0xd3

    .line 61
    .line 62
    if-ne v2, p1, :cond_2

    .line 63
    .line 64
    check-cast p2, Ljava/lang/Boolean;

    .line 65
    .line 66
    iput-object p2, p0, Lq8/me;->e0:Ljava/lang/Boolean;

    .line 67
    .line 68
    monitor-enter p0

    .line 69
    :try_start_4
    iget-wide p1, p0, Lq8/ne;->f0:J

    .line 70
    .line 71
    const-wide/16 v3, 0x4

    .line 72
    .line 73
    or-long/2addr p1, v3

    .line 74
    iput-wide p1, p0, Lq8/ne;->f0:J

    .line 75
    .line 76
    monitor-exit p0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 77
    invoke-virtual {p0, v2}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 78
    .line 79
    .line 80
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 81
    .line 82
    .line 83
    return v1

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
    return v0
.end method

.method public final l()V
    .locals 27

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v2, v1, Lq8/ne;->f0:J

    .line 5
    .line 6
    const-wide/16 v4, 0x0

    .line 7
    .line 8
    iput-wide v4, v1, Lq8/ne;->f0:J

    .line 9
    .line 10
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    iget-object v0, v1, Lq8/me;->c0:Lcom/apple/android/music/model/BaseCollectionItemView;

    .line 12
    .line 13
    iget-object v6, v1, Lq8/me;->d0:Ljava/lang/String;

    .line 14
    .line 15
    iget-object v8, v1, Lq8/me;->e0:Ljava/lang/Boolean;

    .line 16
    .line 17
    const-wide/16 v9, 0xb

    .line 18
    .line 19
    and-long v11, v2, v9

    .line 20
    .line 21
    cmp-long v7, v11, v4

    .line 22
    .line 23
    const/4 v11, 0x1

    .line 24
    const/4 v13, 0x0

    .line 25
    if-eqz v7, :cond_3

    .line 26
    .line 27
    if-eqz v0, :cond_0

    .line 28
    .line 29
    invoke-virtual {v0}, Lcom/apple/android/music/model/BaseCollectionItemView;->getTitle()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    goto :goto_0

    .line 34
    :cond_0
    const/4 v0, 0x0

    .line 35
    :goto_0
    if-nez v0, :cond_1

    .line 36
    .line 37
    move v14, v11

    .line 38
    goto :goto_1

    .line 39
    :cond_1
    move v14, v13

    .line 40
    :goto_1
    if-eqz v7, :cond_4

    .line 41
    .line 42
    if-eqz v14, :cond_2

    .line 43
    .line 44
    const-wide/32 v15, 0x20000

    .line 45
    .line 46
    .line 47
    :goto_2
    or-long/2addr v2, v15

    .line 48
    goto :goto_3

    .line 49
    :cond_2
    const-wide/32 v15, 0x10000

    .line 50
    .line 51
    .line 52
    goto :goto_2

    .line 53
    :cond_3
    move v14, v13

    .line 54
    const/4 v0, 0x0

    .line 55
    :cond_4
    :goto_3
    const-wide/16 v15, 0xc

    .line 56
    .line 57
    and-long v17, v2, v15

    .line 58
    .line 59
    cmp-long v7, v17, v4

    .line 60
    .line 61
    const-wide/32 v17, 0x88220

    .line 62
    .line 63
    .line 64
    if-eqz v7, :cond_7

    .line 65
    .line 66
    if-eqz v8, :cond_5

    .line 67
    .line 68
    goto :goto_4

    .line 69
    :cond_5
    move v11, v13

    .line 70
    :goto_4
    if-eqz v7, :cond_8

    .line 71
    .line 72
    if-eqz v11, :cond_6

    .line 73
    .line 74
    or-long v2, v2, v17

    .line 75
    .line 76
    goto :goto_5

    .line 77
    :cond_6
    const-wide/32 v19, 0x44110

    .line 78
    .line 79
    .line 80
    or-long v2, v2, v19

    .line 81
    .line 82
    goto :goto_5

    .line 83
    :cond_7
    move v11, v13

    .line 84
    :cond_8
    :goto_5
    and-long v17, v2, v17

    .line 85
    .line 86
    cmp-long v7, v17, v4

    .line 87
    .line 88
    if-eqz v7, :cond_19

    .line 89
    .line 90
    invoke-static {v8}, Landroidx/databinding/ViewDataBinding;->f0(Ljava/lang/Boolean;)Z

    .line 91
    .line 92
    .line 93
    move-result v7

    .line 94
    const-wide/16 v17, 0x20

    .line 95
    .line 96
    and-long v19, v2, v17

    .line 97
    .line 98
    cmp-long v19, v19, v4

    .line 99
    .line 100
    if-eqz v19, :cond_a

    .line 101
    .line 102
    if-eqz v7, :cond_9

    .line 103
    .line 104
    const-wide/16 v19, 0x80

    .line 105
    .line 106
    :goto_6
    or-long v2, v2, v19

    .line 107
    .line 108
    goto :goto_7

    .line 109
    :cond_9
    const-wide/16 v19, 0x40

    .line 110
    .line 111
    goto :goto_6

    .line 112
    :cond_a
    :goto_7
    const-wide/16 v19, 0x200

    .line 113
    .line 114
    and-long v21, v2, v19

    .line 115
    .line 116
    cmp-long v21, v21, v4

    .line 117
    .line 118
    if-eqz v21, :cond_c

    .line 119
    .line 120
    if-eqz v7, :cond_b

    .line 121
    .line 122
    const-wide/16 v21, 0x800

    .line 123
    .line 124
    :goto_8
    or-long v2, v2, v21

    .line 125
    .line 126
    goto :goto_9

    .line 127
    :cond_b
    const-wide/16 v21, 0x400

    .line 128
    .line 129
    goto :goto_8

    .line 130
    :cond_c
    :goto_9
    const-wide/32 v21, 0x80000

    .line 131
    .line 132
    .line 133
    and-long v23, v2, v21

    .line 134
    .line 135
    cmp-long v23, v23, v4

    .line 136
    .line 137
    if-eqz v23, :cond_e

    .line 138
    .line 139
    if-eqz v7, :cond_d

    .line 140
    .line 141
    const-wide/16 v23, 0x2000

    .line 142
    .line 143
    :goto_a
    or-long v2, v2, v23

    .line 144
    .line 145
    goto :goto_b

    .line 146
    :cond_d
    const-wide/16 v23, 0x1000

    .line 147
    .line 148
    goto :goto_a

    .line 149
    :cond_e
    :goto_b
    const-wide/32 v23, 0x8000

    .line 150
    .line 151
    .line 152
    and-long v25, v2, v23

    .line 153
    .line 154
    cmp-long v25, v25, v4

    .line 155
    .line 156
    if-eqz v25, :cond_10

    .line 157
    .line 158
    if-eqz v7, :cond_f

    .line 159
    .line 160
    const-wide/32 v25, 0x200000

    .line 161
    .line 162
    .line 163
    :goto_c
    or-long v2, v2, v25

    .line 164
    .line 165
    goto :goto_d

    .line 166
    :cond_f
    const-wide/32 v25, 0x100000

    .line 167
    .line 168
    .line 169
    goto :goto_c

    .line 170
    :cond_10
    :goto_d
    and-long v17, v2, v17

    .line 171
    .line 172
    cmp-long v17, v17, v4

    .line 173
    .line 174
    move-wide/from16 v25, v4

    .line 175
    .line 176
    const v4, 0x106000b

    .line 177
    .line 178
    .line 179
    const v5, 0x106000c

    .line 180
    .line 181
    .line 182
    if-eqz v17, :cond_12

    .line 183
    .line 184
    move-wide/from16 v17, v9

    .line 185
    .line 186
    iget-object v9, v1, Lq8/me;->Z:Landroid/widget/ImageView;

    .line 187
    .line 188
    if-eqz v7, :cond_11

    .line 189
    .line 190
    invoke-static {v9, v5}, Landroidx/databinding/ViewDataBinding;->p(Landroid/view/View;I)I

    .line 191
    .line 192
    .line 193
    move-result v9

    .line 194
    goto :goto_e

    .line 195
    :cond_11
    invoke-static {v9, v4}, Landroidx/databinding/ViewDataBinding;->p(Landroid/view/View;I)I

    .line 196
    .line 197
    .line 198
    move-result v9

    .line 199
    goto :goto_e

    .line 200
    :cond_12
    move-wide/from16 v17, v9

    .line 201
    .line 202
    move v9, v13

    .line 203
    :goto_e
    and-long v19, v2, v19

    .line 204
    .line 205
    cmp-long v10, v19, v25

    .line 206
    .line 207
    if-eqz v10, :cond_14

    .line 208
    .line 209
    iget-object v10, v1, Lq8/me;->b0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 210
    .line 211
    if-eqz v7, :cond_13

    .line 212
    .line 213
    invoke-static {v10, v5}, Landroidx/databinding/ViewDataBinding;->p(Landroid/view/View;I)I

    .line 214
    .line 215
    .line 216
    move-result v10

    .line 217
    goto :goto_f

    .line 218
    :cond_13
    invoke-static {v10, v4}, Landroidx/databinding/ViewDataBinding;->p(Landroid/view/View;I)I

    .line 219
    .line 220
    .line 221
    move-result v10

    .line 222
    goto :goto_f

    .line 223
    :cond_14
    move v10, v13

    .line 224
    :goto_f
    and-long v19, v2, v21

    .line 225
    .line 226
    cmp-long v19, v19, v25

    .line 227
    .line 228
    if-eqz v19, :cond_16

    .line 229
    .line 230
    iget-object v12, v1, Lq8/me;->Y:Landroid/widget/ImageView;

    .line 231
    .line 232
    if-eqz v7, :cond_15

    .line 233
    .line 234
    invoke-static {v12, v5}, Landroidx/databinding/ViewDataBinding;->p(Landroid/view/View;I)I

    .line 235
    .line 236
    .line 237
    move-result v12

    .line 238
    goto :goto_10

    .line 239
    :cond_15
    invoke-static {v12, v4}, Landroidx/databinding/ViewDataBinding;->p(Landroid/view/View;I)I

    .line 240
    .line 241
    .line 242
    move-result v12

    .line 243
    goto :goto_10

    .line 244
    :cond_16
    move v12, v13

    .line 245
    :goto_10
    and-long v20, v2, v23

    .line 246
    .line 247
    cmp-long v20, v20, v25

    .line 248
    .line 249
    if-eqz v20, :cond_18

    .line 250
    .line 251
    if-eqz v7, :cond_17

    .line 252
    .line 253
    iget-object v4, v1, Lq8/me;->X:Landroid/widget/ImageView;

    .line 254
    .line 255
    invoke-static {v4, v5}, Landroidx/databinding/ViewDataBinding;->p(Landroid/view/View;I)I

    .line 256
    .line 257
    .line 258
    move-result v4

    .line 259
    goto :goto_11

    .line 260
    :cond_17
    iget-object v5, v1, Lq8/me;->X:Landroid/widget/ImageView;

    .line 261
    .line 262
    invoke-static {v5, v4}, Landroidx/databinding/ViewDataBinding;->p(Landroid/view/View;I)I

    .line 263
    .line 264
    .line 265
    move-result v4

    .line 266
    goto :goto_11

    .line 267
    :cond_18
    move v4, v13

    .line 268
    goto :goto_11

    .line 269
    :cond_19
    move-wide/from16 v25, v4

    .line 270
    .line 271
    move-wide/from16 v17, v9

    .line 272
    .line 273
    move v4, v13

    .line 274
    move v9, v4

    .line 275
    move v10, v9

    .line 276
    move v12, v10

    .line 277
    :goto_11
    and-long/2addr v15, v2

    .line 278
    cmp-long v5, v15, v25

    .line 279
    .line 280
    if-eqz v5, :cond_1e

    .line 281
    .line 282
    const v7, 0x7f060031

    .line 283
    .line 284
    .line 285
    if-eqz v11, :cond_1a

    .line 286
    .line 287
    goto :goto_12

    .line 288
    :cond_1a
    iget-object v9, v1, Lq8/me;->Z:Landroid/widget/ImageView;

    .line 289
    .line 290
    invoke-static {v9, v7}, Landroidx/databinding/ViewDataBinding;->p(Landroid/view/View;I)I

    .line 291
    .line 292
    .line 293
    move-result v9

    .line 294
    :goto_12
    if-eqz v11, :cond_1b

    .line 295
    .line 296
    goto :goto_13

    .line 297
    :cond_1b
    iget-object v10, v1, Lq8/me;->b0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 298
    .line 299
    invoke-static {v10, v7}, Landroidx/databinding/ViewDataBinding;->p(Landroid/view/View;I)I

    .line 300
    .line 301
    .line 302
    move-result v10

    .line 303
    :goto_13
    if-eqz v11, :cond_1c

    .line 304
    .line 305
    goto :goto_14

    .line 306
    :cond_1c
    iget-object v4, v1, Lq8/me;->X:Landroid/widget/ImageView;

    .line 307
    .line 308
    invoke-static {v4, v7}, Landroidx/databinding/ViewDataBinding;->p(Landroid/view/View;I)I

    .line 309
    .line 310
    .line 311
    move-result v4

    .line 312
    :goto_14
    if-eqz v11, :cond_1d

    .line 313
    .line 314
    goto :goto_15

    .line 315
    :cond_1d
    iget-object v11, v1, Lq8/me;->Y:Landroid/widget/ImageView;

    .line 316
    .line 317
    invoke-static {v11, v7}, Landroidx/databinding/ViewDataBinding;->p(Landroid/view/View;I)I

    .line 318
    .line 319
    .line 320
    move-result v12

    .line 321
    :goto_15
    move v15, v10

    .line 322
    goto :goto_16

    .line 323
    :cond_1e
    move v4, v13

    .line 324
    move v9, v4

    .line 325
    move v12, v9

    .line 326
    move v15, v12

    .line 327
    :goto_16
    and-long v2, v2, v17

    .line 328
    .line 329
    cmp-long v2, v2, v25

    .line 330
    .line 331
    if-eqz v2, :cond_20

    .line 332
    .line 333
    if-eqz v14, :cond_1f

    .line 334
    .line 335
    goto :goto_17

    .line 336
    :cond_1f
    move-object v6, v0

    .line 337
    goto :goto_17

    .line 338
    :cond_20
    const/4 v6, 0x0

    .line 339
    :goto_17
    if-eqz v5, :cond_22

    .line 340
    .line 341
    sget v0, Landroidx/databinding/ViewDataBinding;->L:I

    .line 342
    .line 343
    const/16 v3, 0x15

    .line 344
    .line 345
    if-lt v0, v3, :cond_21

    .line 346
    .line 347
    iget-object v0, v1, Lq8/me;->X:Landroid/widget/ImageView;

    .line 348
    .line 349
    invoke-static {v4}, Landroid/content/res/ColorStateList;->valueOf(I)Landroid/content/res/ColorStateList;

    .line 350
    .line 351
    .line 352
    move-result-object v3

    .line 353
    invoke-virtual {v0, v3}, Landroid/widget/ImageView;->setImageTintList(Landroid/content/res/ColorStateList;)V

    .line 354
    .line 355
    .line 356
    iget-object v0, v1, Lq8/me;->Y:Landroid/widget/ImageView;

    .line 357
    .line 358
    invoke-static {v12}, Landroid/content/res/ColorStateList;->valueOf(I)Landroid/content/res/ColorStateList;

    .line 359
    .line 360
    .line 361
    move-result-object v3

    .line 362
    invoke-virtual {v0, v3}, Landroid/widget/ImageView;->setImageTintList(Landroid/content/res/ColorStateList;)V

    .line 363
    .line 364
    .line 365
    iget-object v0, v1, Lq8/me;->Z:Landroid/widget/ImageView;

    .line 366
    .line 367
    invoke-static {v9}, Landroid/content/res/ColorStateList;->valueOf(I)Landroid/content/res/ColorStateList;

    .line 368
    .line 369
    .line 370
    move-result-object v3

    .line 371
    invoke-virtual {v0, v3}, Landroid/widget/ImageView;->setImageTintList(Landroid/content/res/ColorStateList;)V

    .line 372
    .line 373
    .line 374
    :cond_21
    iget-object v0, v1, Lq8/me;->a0:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 375
    .line 376
    sget-object v3, Lq8/T1;->a:Landroid/view/animation/PathInterpolator;

    .line 377
    .line 378
    const-string v3, "view"

    .line 379
    .line 380
    invoke-static {v0, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 381
    .line 382
    .line 383
    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 384
    .line 385
    .line 386
    move-result-object v7

    .line 387
    const-string v3, "getContext(...)"

    .line 388
    .line 389
    invoke-static {v7, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 390
    .line 391
    .line 392
    new-instance v11, LCc/a;

    .line 393
    .line 394
    const/16 v3, 0xc

    .line 395
    .line 396
    invoke-direct {v11, v3}, LCc/a;-><init>(I)V

    .line 397
    .line 398
    .line 399
    const v9, 0x7f06010b

    .line 400
    .line 401
    .line 402
    const/16 v12, 0x18

    .line 403
    .line 404
    const/4 v10, 0x0

    .line 405
    invoke-static/range {v7 .. v12}, Lq8/T1;->e(Landroid/content/Context;Ljava/lang/Boolean;ILjava/lang/Integer;Loi/l;I)I

    .line 406
    .line 407
    .line 408
    move-result v3

    .line 409
    new-instance v4, Landroid/graphics/drawable/GradientDrawable;

    .line 410
    .line 411
    invoke-direct {v4}, Landroid/graphics/drawable/GradientDrawable;-><init>()V

    .line 412
    .line 413
    .line 414
    invoke-virtual {v4, v13}, Landroid/graphics/drawable/GradientDrawable;->setShape(I)V

    .line 415
    .line 416
    .line 417
    invoke-virtual {v4, v3}, Landroid/graphics/drawable/GradientDrawable;->setColor(I)V

    .line 418
    .line 419
    .line 420
    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 421
    .line 422
    .line 423
    move-result-object v3

    .line 424
    invoke-virtual {v3}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 425
    .line 426
    .line 427
    move-result-object v3

    .line 428
    const v5, 0x7f0700d6

    .line 429
    .line 430
    .line 431
    invoke-virtual {v3, v5}, Landroid/content/res/Resources;->getDimension(I)F

    .line 432
    .line 433
    .line 434
    move-result v3

    .line 435
    invoke-virtual {v4, v3}, Landroid/graphics/drawable/GradientDrawable;->setCornerRadius(F)V

    .line 436
    .line 437
    .line 438
    invoke-virtual {v0, v4}, Landroid/view/View;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 439
    .line 440
    .line 441
    iget-object v0, v1, Lq8/me;->b0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 442
    .line 443
    invoke-virtual {v0, v15}, Landroid/widget/TextView;->setTextColor(I)V

    .line 444
    .line 445
    .line 446
    :cond_22
    if-eqz v2, :cond_23

    .line 447
    .line 448
    iget-object v0, v1, Lq8/me;->b0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 449
    .line 450
    invoke-static {v0, v6}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 451
    .line 452
    .line 453
    :cond_23
    return-void

    .line 454
    :catchall_0
    move-exception v0

    .line 455
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 456
    throw v0
.end method

.method public final v()Z
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-wide v0, p0, Lq8/ne;->f0:J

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
    iput-wide v0, p0, Lq8/ne;->f0:J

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
