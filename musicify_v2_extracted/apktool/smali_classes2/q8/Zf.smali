.class public final Lq8/Zf;
.super Lq8/Mf;
.source "MusicApp"


# instance fields
.field public final d0:Lcom/apple/android/music/download/views/DownloadProgressButton;

.field public e0:J


# direct methods
.method public constructor <init>(Landroidx/databinding/f;Landroid/view/View;)V
    .locals 10

    .line 1
    const/4 v0, 0x6

    .line 2
    const/4 v1, 0x0

    .line 3
    invoke-static {p1, p2, v0, v1, v1}, Landroidx/databinding/ViewDataBinding;->C(Landroidx/databinding/f;Landroid/view/View;ILandroidx/databinding/ViewDataBinding$f;Landroid/util/SparseIntArray;)[Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const/4 v2, 0x2

    .line 8
    aget-object v2, v0, v2

    .line 9
    .line 10
    move-object v6, v2

    .line 11
    check-cast v6, Landroid/widget/LinearLayout;

    .line 12
    .line 13
    const/4 v2, 0x1

    .line 14
    aget-object v2, v0, v2

    .line 15
    .line 16
    move-object v7, v2

    .line 17
    check-cast v7, Landroid/widget/LinearLayout;

    .line 18
    .line 19
    const/4 v2, 0x3

    .line 20
    aget-object v2, v0, v2

    .line 21
    .line 22
    move-object v8, v2

    .line 23
    check-cast v8, Lcom/apple/android/music/common/views/TintableImageView;

    .line 24
    .line 25
    const/4 v2, 0x4

    .line 26
    aget-object v2, v0, v2

    .line 27
    .line 28
    move-object v9, v2

    .line 29
    check-cast v9, Lcom/apple/android/music/download/views/DownloadProgressButton;

    .line 30
    .line 31
    move-object v3, p0

    .line 32
    move-object v4, p1

    .line 33
    move-object v5, p2

    .line 34
    invoke-direct/range {v3 .. v9}, Lq8/Mf;-><init>(Landroidx/databinding/f;Landroid/view/View;Landroid/widget/LinearLayout;Landroid/view/View;Landroid/view/View;Landroid/view/View;)V

    .line 35
    .line 36
    .line 37
    const-wide/16 p0, -0x1

    .line 38
    .line 39
    iput-wide p0, v3, Lq8/Zf;->e0:J

    .line 40
    .line 41
    const-class p0, Lq8/w0;

    .line 42
    .line 43
    invoke-virtual {v3, p0}, Landroidx/databinding/ViewDataBinding;->k(Ljava/lang/Class;)V

    .line 44
    .line 45
    .line 46
    iget-object p0, v3, Lq8/Mf;->X:Landroid/widget/LinearLayout;

    .line 47
    .line 48
    invoke-virtual {p0, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 49
    .line 50
    .line 51
    iget-object p0, v3, Lq8/Mf;->Z:Landroid/view/View;

    .line 52
    .line 53
    check-cast p0, Landroid/widget/LinearLayout;

    .line 54
    .line 55
    invoke-virtual {p0, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 56
    .line 57
    .line 58
    const/4 p0, 0x0

    .line 59
    aget-object p0, v0, p0

    .line 60
    .line 61
    check-cast p0, Landroid/widget/FrameLayout;

    .line 62
    .line 63
    invoke-virtual {p0, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 64
    .line 65
    .line 66
    const/4 p0, 0x5

    .line 67
    aget-object p0, v0, p0

    .line 68
    .line 69
    check-cast p0, Lcom/apple/android/music/download/views/DownloadProgressButton;

    .line 70
    .line 71
    iput-object p0, v3, Lq8/Zf;->d0:Lcom/apple/android/music/download/views/DownloadProgressButton;

    .line 72
    .line 73
    invoke-virtual {p0, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 74
    .line 75
    .line 76
    iget-object p0, v3, Lq8/Mf;->a0:Landroid/view/View;

    .line 77
    .line 78
    check-cast p0, Lcom/apple/android/music/common/views/TintableImageView;

    .line 79
    .line 80
    invoke-virtual {p0, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 81
    .line 82
    .line 83
    iget-object p0, v3, Lq8/Mf;->b0:Landroid/view/View;

    .line 84
    .line 85
    check-cast p0, Lcom/apple/android/music/download/views/DownloadProgressButton;

    .line 86
    .line 87
    invoke-virtual {p0, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 88
    .line 89
    .line 90
    const p0, 0x7f0a02dc

    .line 91
    .line 92
    .line 93
    invoke-virtual {v5, p0, v3}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 94
    .line 95
    .line 96
    invoke-virtual {v3}, Lq8/Zf;->x()V

    .line 97
    .line 98
    .line 99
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
    check-cast p3, Lcom/apple/android/music/model/BaseContentItem;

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
    iget-wide p2, p0, Lq8/Zf;->e0:J

    .line 11
    .line 12
    const-wide/16 v0, 0x1

    .line 13
    .line 14
    or-long/2addr p2, v0

    .line 15
    iput-wide p2, p0, Lq8/Zf;->e0:J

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
    const/16 p3, 0x115

    .line 23
    .line 24
    if-ne p2, p3, :cond_2

    .line 25
    .line 26
    monitor-enter p0

    .line 27
    :try_start_1
    iget-wide p2, p0, Lq8/Zf;->e0:J

    .line 28
    .line 29
    const-wide/16 v0, 0x4

    .line 30
    .line 31
    or-long/2addr p2, v0

    .line 32
    iput-wide p2, p0, Lq8/Zf;->e0:J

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
    :goto_0
    const/4 p0, 0x0

    .line 40
    return p0
.end method

.method public final j0(ILjava/lang/Object;)Z
    .locals 5

    .line 1
    const/16 v0, 0x5f

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-ne v0, p1, :cond_0

    .line 5
    .line 6
    check-cast p2, Lcom/apple/android/music/common/R0;

    .line 7
    .line 8
    iput-object p2, p0, Lq8/Mf;->Y:Lcom/apple/android/music/common/R0;

    .line 9
    .line 10
    return v1

    .line 11
    :cond_0
    const/4 v0, 0x0

    .line 12
    const/16 v2, 0x5c

    .line 13
    .line 14
    if-ne v2, p1, :cond_1

    .line 15
    .line 16
    check-cast p2, Lcom/apple/android/music/model/BaseContentItem;

    .line 17
    .line 18
    invoke-virtual {p0, v0, p2}, Landroidx/databinding/ViewDataBinding;->n0(ILandroidx/databinding/h;)V

    .line 19
    .line 20
    .line 21
    iput-object p2, p0, Lq8/Mf;->c0:Lcom/apple/android/music/model/CollectionItemView;

    .line 22
    .line 23
    monitor-enter p0

    .line 24
    :try_start_0
    iget-wide p1, p0, Lq8/Zf;->e0:J

    .line 25
    .line 26
    const-wide/16 v3, 0x1

    .line 27
    .line 28
    or-long/2addr p1, v3

    .line 29
    iput-wide p1, p0, Lq8/Zf;->e0:J

    .line 30
    .line 31
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 32
    invoke-virtual {p0, v2}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 36
    .line 37
    .line 38
    return v1

    .line 39
    :catchall_0
    move-exception p1

    .line 40
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 41
    throw p1

    .line 42
    :cond_1
    return v0
.end method

.method public final l()V
    .locals 21

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v2, v1, Lq8/Zf;->e0:J

    .line 5
    .line 6
    const-wide/16 v4, 0x0

    .line 7
    .line 8
    iput-wide v4, v1, Lq8/Zf;->e0:J

    .line 9
    .line 10
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    iget-object v0, v1, Lq8/Mf;->c0:Lcom/apple/android/music/model/CollectionItemView;

    .line 12
    .line 13
    check-cast v0, Lcom/apple/android/music/model/BaseContentItem;

    .line 14
    .line 15
    const-wide/16 v6, 0xd

    .line 16
    .line 17
    and-long v8, v2, v6

    .line 18
    .line 19
    cmp-long v8, v8, v4

    .line 20
    .line 21
    const-wide/16 v9, 0x9

    .line 22
    .line 23
    const/4 v11, 0x0

    .line 24
    if-eqz v8, :cond_16

    .line 25
    .line 26
    and-long v12, v2, v9

    .line 27
    .line 28
    cmp-long v8, v12, v4

    .line 29
    .line 30
    const/16 v12, 0x8

    .line 31
    .line 32
    if-eqz v8, :cond_11

    .line 33
    .line 34
    sget v13, Lcom/apple/android/music/common/PageHeaderActionButton;->y:I

    .line 35
    .line 36
    const/4 v13, 0x1

    .line 37
    if-nez v0, :cond_1

    .line 38
    .line 39
    :cond_0
    move v14, v11

    .line 40
    goto :goto_0

    .line 41
    :cond_1
    invoke-virtual {v0}, Lcom/apple/android/music/model/BaseContentItem;->isDownloading()Z

    .line 42
    .line 43
    .line 44
    move-result v14

    .line 45
    if-eqz v14, :cond_0

    .line 46
    .line 47
    invoke-virtual {v0}, Lcom/apple/android/music/model/BaseContentItem;->isLoading()Z

    .line 48
    .line 49
    .line 50
    move-result v14

    .line 51
    if-nez v14, :cond_0

    .line 52
    .line 53
    invoke-virtual {v0}, Lcom/apple/android/music/model/BaseContentItem;->isInLibrary()Z

    .line 54
    .line 55
    .line 56
    move-result v14

    .line 57
    if-eqz v14, :cond_0

    .line 58
    .line 59
    move v14, v13

    .line 60
    :goto_0
    if-nez v0, :cond_3

    .line 61
    .line 62
    :cond_2
    move v15, v11

    .line 63
    goto :goto_1

    .line 64
    :cond_3
    invoke-virtual {v0}, Lcom/apple/android/music/model/BaseContentItem;->isInLibrary()Z

    .line 65
    .line 66
    .line 67
    move-result v15

    .line 68
    if-nez v15, :cond_2

    .line 69
    .line 70
    invoke-virtual {v0}, Lcom/apple/android/music/model/BaseContentItem;->isLoading()Z

    .line 71
    .line 72
    .line 73
    move-result v15

    .line 74
    if-nez v15, :cond_2

    .line 75
    .line 76
    invoke-virtual {v0}, Lcom/apple/android/music/model/BaseContentItem;->getContentType()I

    .line 77
    .line 78
    .line 79
    move-result v15

    .line 80
    invoke-static {v15}, LF9/o;->r(I)Z

    .line 81
    .line 82
    .line 83
    move-result v15

    .line 84
    if-eqz v15, :cond_2

    .line 85
    .line 86
    move v15, v13

    .line 87
    :goto_1
    if-nez v0, :cond_6

    .line 88
    .line 89
    :cond_4
    move-wide/from16 v16, v4

    .line 90
    .line 91
    :cond_5
    move v13, v11

    .line 92
    goto :goto_2

    .line 93
    :cond_6
    invoke-virtual {v0}, Lcom/apple/android/music/model/BaseContentItem;->isInLibrary()Z

    .line 94
    .line 95
    .line 96
    move-result v16

    .line 97
    if-eqz v16, :cond_4

    .line 98
    .line 99
    invoke-virtual {v0}, Lcom/apple/android/music/model/BaseContentItem;->isDownloaded()Z

    .line 100
    .line 101
    .line 102
    move-result v16

    .line 103
    if-nez v16, :cond_4

    .line 104
    .line 105
    invoke-virtual {v0}, Lcom/apple/android/music/model/BaseContentItem;->isDownloading()Z

    .line 106
    .line 107
    .line 108
    move-result v16

    .line 109
    if-nez v16, :cond_4

    .line 110
    .line 111
    invoke-virtual {v0}, Lcom/apple/android/music/model/BaseContentItem;->isLoading()Z

    .line 112
    .line 113
    .line 114
    move-result v16

    .line 115
    if-nez v16, :cond_4

    .line 116
    .line 117
    move-wide/from16 v16, v4

    .line 118
    .line 119
    instance-of v4, v0, Lcom/apple/android/music/model/Playlist;

    .line 120
    .line 121
    if-eqz v4, :cond_7

    .line 122
    .line 123
    move-object v4, v0

    .line 124
    check-cast v4, Lcom/apple/android/music/model/Playlist;

    .line 125
    .line 126
    invoke-virtual {v4}, Lcom/apple/android/music/model/Playlist;->getLibraryTrackCount()I

    .line 127
    .line 128
    .line 129
    move-result v4

    .line 130
    if-gtz v4, :cond_7

    .line 131
    .line 132
    invoke-virtual {v0}, Lcom/apple/android/music/model/BaseContentItem;->getTrackCount()I

    .line 133
    .line 134
    .line 135
    move-result v4

    .line 136
    if-lez v4, :cond_5

    .line 137
    .line 138
    :cond_7
    :goto_2
    if-eqz v8, :cond_9

    .line 139
    .line 140
    if-eqz v14, :cond_8

    .line 141
    .line 142
    const-wide/16 v4, 0x200

    .line 143
    .line 144
    :goto_3
    or-long/2addr v2, v4

    .line 145
    goto :goto_4

    .line 146
    :cond_8
    const-wide/16 v4, 0x100

    .line 147
    .line 148
    goto :goto_3

    .line 149
    :cond_9
    :goto_4
    and-long v4, v2, v9

    .line 150
    .line 151
    cmp-long v4, v4, v16

    .line 152
    .line 153
    if-eqz v4, :cond_b

    .line 154
    .line 155
    if-eqz v15, :cond_a

    .line 156
    .line 157
    const-wide/16 v4, 0x80

    .line 158
    .line 159
    :goto_5
    or-long/2addr v2, v4

    .line 160
    goto :goto_6

    .line 161
    :cond_a
    const-wide/16 v4, 0x40

    .line 162
    .line 163
    goto :goto_5

    .line 164
    :cond_b
    :goto_6
    and-long v4, v2, v9

    .line 165
    .line 166
    cmp-long v4, v4, v16

    .line 167
    .line 168
    if-eqz v4, :cond_d

    .line 169
    .line 170
    if-eqz v13, :cond_c

    .line 171
    .line 172
    const-wide/16 v4, 0x800

    .line 173
    .line 174
    :goto_7
    or-long/2addr v2, v4

    .line 175
    goto :goto_8

    .line 176
    :cond_c
    const-wide/16 v4, 0x400

    .line 177
    .line 178
    goto :goto_7

    .line 179
    :cond_d
    :goto_8
    if-eqz v14, :cond_e

    .line 180
    .line 181
    move v4, v11

    .line 182
    goto :goto_9

    .line 183
    :cond_e
    move v4, v12

    .line 184
    :goto_9
    if-eqz v15, :cond_f

    .line 185
    .line 186
    move v5, v11

    .line 187
    goto :goto_a

    .line 188
    :cond_f
    move v5, v12

    .line 189
    :goto_a
    if-eqz v13, :cond_10

    .line 190
    .line 191
    move v8, v11

    .line 192
    goto :goto_b

    .line 193
    :cond_10
    move v8, v12

    .line 194
    goto :goto_b

    .line 195
    :cond_11
    move-wide/from16 v16, v4

    .line 196
    .line 197
    move v4, v11

    .line 198
    move v5, v4

    .line 199
    move v8, v5

    .line 200
    move v14, v8

    .line 201
    :goto_b
    if-eqz v0, :cond_12

    .line 202
    .line 203
    invoke-virtual {v0}, Lcom/apple/android/music/model/BaseContentItem;->isLoading()Z

    .line 204
    .line 205
    .line 206
    move-result v13

    .line 207
    goto :goto_c

    .line 208
    :cond_12
    move v13, v11

    .line 209
    :goto_c
    and-long v18, v2, v6

    .line 210
    .line 211
    cmp-long v15, v18, v16

    .line 212
    .line 213
    if-eqz v15, :cond_14

    .line 214
    .line 215
    if-eqz v13, :cond_13

    .line 216
    .line 217
    const-wide/16 v18, 0x20

    .line 218
    .line 219
    :goto_d
    or-long v2, v2, v18

    .line 220
    .line 221
    goto :goto_e

    .line 222
    :cond_13
    const-wide/16 v18, 0x10

    .line 223
    .line 224
    goto :goto_d

    .line 225
    :cond_14
    :goto_e
    if-eqz v13, :cond_15

    .line 226
    .line 227
    goto :goto_f

    .line 228
    :cond_15
    move v11, v12

    .line 229
    :goto_f
    move/from16 v20, v11

    .line 230
    .line 231
    move v11, v5

    .line 232
    move/from16 v5, v20

    .line 233
    .line 234
    goto :goto_10

    .line 235
    :cond_16
    move-wide/from16 v16, v4

    .line 236
    .line 237
    move v4, v11

    .line 238
    move v5, v4

    .line 239
    move v8, v5

    .line 240
    move v13, v8

    .line 241
    move v14, v13

    .line 242
    :goto_10
    and-long/2addr v9, v2

    .line 243
    cmp-long v9, v9, v16

    .line 244
    .line 245
    if-eqz v9, :cond_17

    .line 246
    .line 247
    iget-object v9, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 248
    .line 249
    invoke-interface {v9}, Landroidx/databinding/f;->p()Lq8/W2;

    .line 250
    .line 251
    .line 252
    move-result-object v9

    .line 253
    iget-object v10, v1, Lq8/Mf;->X:Landroid/widget/LinearLayout;

    .line 254
    .line 255
    const/4 v12, -0x1

    .line 256
    invoke-interface {v9, v12, v10, v0}, Lq8/w0;->a(ILandroid/view/View;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 257
    .line 258
    .line 259
    iget-object v0, v1, Lq8/Mf;->Z:Landroid/view/View;

    .line 260
    .line 261
    check-cast v0, Landroid/widget/LinearLayout;

    .line 262
    .line 263
    invoke-virtual {v0, v11}, Landroid/view/View;->setVisibility(I)V

    .line 264
    .line 265
    .line 266
    iget-object v0, v1, Lq8/Mf;->a0:Landroid/view/View;

    .line 267
    .line 268
    check-cast v0, Lcom/apple/android/music/common/views/TintableImageView;

    .line 269
    .line 270
    invoke-virtual {v0, v8}, Landroid/view/View;->setVisibility(I)V

    .line 271
    .line 272
    .line 273
    iget-object v0, v1, Lq8/Mf;->b0:Landroid/view/View;

    .line 274
    .line 275
    check-cast v0, Lcom/apple/android/music/download/views/DownloadProgressButton;

    .line 276
    .line 277
    invoke-virtual {v0, v4}, Landroid/view/View;->setVisibility(I)V

    .line 278
    .line 279
    .line 280
    iget-object v0, v1, Lq8/Mf;->b0:Landroid/view/View;

    .line 281
    .line 282
    check-cast v0, Lcom/apple/android/music/download/views/DownloadProgressButton;

    .line 283
    .line 284
    invoke-virtual {v0, v14}, Lcom/apple/android/music/download/views/DownloadProgressButton;->setLoading(Z)V

    .line 285
    .line 286
    .line 287
    :cond_17
    and-long/2addr v2, v6

    .line 288
    cmp-long v0, v2, v16

    .line 289
    .line 290
    if-eqz v0, :cond_18

    .line 291
    .line 292
    iget-object v0, v1, Lq8/Zf;->d0:Lcom/apple/android/music/download/views/DownloadProgressButton;

    .line 293
    .line 294
    invoke-virtual {v0, v5}, Landroid/view/View;->setVisibility(I)V

    .line 295
    .line 296
    .line 297
    iget-object v0, v1, Lq8/Zf;->d0:Lcom/apple/android/music/download/views/DownloadProgressButton;

    .line 298
    .line 299
    invoke-virtual {v0, v13}, Lcom/apple/android/music/download/views/DownloadProgressButton;->setLoading(Z)V

    .line 300
    .line 301
    .line 302
    :cond_18
    return-void

    .line 303
    :catchall_0
    move-exception v0

    .line 304
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 305
    throw v0
.end method

.method public final v()Z
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-wide v0, p0, Lq8/Zf;->e0:J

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
    iput-wide v0, p0, Lq8/Zf;->e0:J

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
