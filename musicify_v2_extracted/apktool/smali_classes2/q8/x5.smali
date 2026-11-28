.class public final Lq8/x5;
.super Lq8/w5;
.source "MusicApp"


# static fields
.field public static final s0:Landroid/util/SparseIntArray;


# instance fields
.field public r0:J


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
    sput-object v0, Lq8/x5;->s0:Landroid/util/SparseIntArray;

    .line 7
    .line 8
    const v1, 0x7f0a0095

    .line 9
    .line 10
    .line 11
    const/4 v2, 0x5

    .line 12
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 13
    .line 14
    .line 15
    const v1, 0x7f0a0094

    .line 16
    .line 17
    .line 18
    const/4 v2, 0x6

    .line 19
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 20
    .line 21
    .line 22
    const v1, 0x7f0a095c

    .line 23
    .line 24
    .line 25
    const/4 v2, 0x7

    .line 26
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 27
    .line 28
    .line 29
    const v1, 0x7f0a0092

    .line 30
    .line 31
    .line 32
    const/16 v2, 0x8

    .line 33
    .line 34
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 35
    .line 36
    .line 37
    const v1, 0x7f0a0134

    .line 38
    .line 39
    .line 40
    const/16 v2, 0x9

    .line 41
    .line 42
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 43
    .line 44
    .line 45
    const v1, 0x7f0a0629

    .line 46
    .line 47
    .line 48
    const/16 v2, 0xa

    .line 49
    .line 50
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 51
    .line 52
    .line 53
    const v1, 0x7f0a062b

    .line 54
    .line 55
    .line 56
    const/16 v2, 0xb

    .line 57
    .line 58
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 59
    .line 60
    .line 61
    const v1, 0x7f0a062a

    .line 62
    .line 63
    .line 64
    const/16 v2, 0xc

    .line 65
    .line 66
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 67
    .line 68
    .line 69
    const v1, 0x7f0a0620

    .line 70
    .line 71
    .line 72
    const/16 v2, 0xd

    .line 73
    .line 74
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 75
    .line 76
    .line 77
    const v1, 0x7f0a0b18

    .line 78
    .line 79
    .line 80
    const/16 v2, 0xe

    .line 81
    .line 82
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 83
    .line 84
    .line 85
    const v1, 0x7f0a0739

    .line 86
    .line 87
    .line 88
    const/16 v2, 0xf

    .line 89
    .line 90
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 91
    .line 92
    .line 93
    const v1, 0x7f0a09c9

    .line 94
    .line 95
    .line 96
    const/16 v2, 0x10

    .line 97
    .line 98
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 99
    .line 100
    .line 101
    const v1, 0x7f0a0694

    .line 102
    .line 103
    .line 104
    const/16 v2, 0x11

    .line 105
    .line 106
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 107
    .line 108
    .line 109
    const v1, 0x7f0a09cc

    .line 110
    .line 111
    .line 112
    const/16 v2, 0x12

    .line 113
    .line 114
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 115
    .line 116
    .line 117
    const v1, 0x7f0a0626

    .line 118
    .line 119
    .line 120
    const/16 v2, 0x13

    .line 121
    .line 122
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 123
    .line 124
    .line 125
    const v1, 0x7f0a0738

    .line 126
    .line 127
    .line 128
    const/16 v2, 0x14

    .line 129
    .line 130
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 131
    .line 132
    .line 133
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
    iget-wide p2, p0, Lq8/x5;->r0:J

    .line 11
    .line 12
    const-wide/16 v0, 0x1

    .line 13
    .line 14
    or-long/2addr p2, v0

    .line 15
    iput-wide p2, p0, Lq8/x5;->r0:J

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
    iget-wide p2, p0, Lq8/x5;->r0:J

    .line 28
    .line 29
    const-wide/16 v0, 0x10

    .line 30
    .line 31
    or-long/2addr p2, v0

    .line 32
    iput-wide p2, p0, Lq8/x5;->r0:J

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
    .locals 2

    .line 1
    const/16 v0, 0x112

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
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    invoke-virtual {p0, p1}, Lq8/x5;->q0(I)V

    .line 13
    .line 14
    .line 15
    return v1

    .line 16
    :cond_0
    const/16 v0, 0x5c

    .line 17
    .line 18
    if-ne v0, p1, :cond_1

    .line 19
    .line 20
    check-cast p2, Lcom/apple/android/music/model/CollectionItemView;

    .line 21
    .line 22
    invoke-virtual {p0, p2}, Lq8/x5;->p0(Lcom/apple/android/music/model/CollectionItemView;)V

    .line 23
    .line 24
    .line 25
    return v1

    .line 26
    :cond_1
    const/16 v0, 0x4a

    .line 27
    .line 28
    if-ne v0, p1, :cond_2

    .line 29
    .line 30
    check-cast p2, Ljava/lang/Integer;

    .line 31
    .line 32
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 33
    .line 34
    .line 35
    move-result p1

    .line 36
    invoke-virtual {p0, p1}, Lq8/x5;->o0(I)V

    .line 37
    .line 38
    .line 39
    return v1

    .line 40
    :cond_2
    const/16 v0, 0x17b

    .line 41
    .line 42
    if-ne v0, p1, :cond_3

    .line 43
    .line 44
    check-cast p2, Ljava/lang/Integer;

    .line 45
    .line 46
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 47
    .line 48
    .line 49
    move-result p1

    .line 50
    invoke-virtual {p0, p1}, Lq8/x5;->r0(I)V

    .line 51
    .line 52
    .line 53
    return v1

    .line 54
    :cond_3
    const/4 p0, 0x0

    .line 55
    return p0
.end method

.method public final l()V
    .locals 31

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v2, v1, Lq8/x5;->r0:J

    .line 5
    .line 6
    const-wide/16 v4, 0x0

    .line 7
    .line 8
    iput-wide v4, v1, Lq8/x5;->r0:J

    .line 9
    .line 10
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    iget v0, v1, Lq8/w5;->o0:I

    .line 12
    .line 13
    iget-object v9, v1, Lq8/w5;->n0:Lcom/apple/android/music/model/CollectionItemView;

    .line 14
    .line 15
    iget v6, v1, Lq8/w5;->p0:I

    .line 16
    .line 17
    iget v7, v1, Lq8/w5;->q0:I

    .line 18
    .line 19
    const-wide/16 v10, 0x22

    .line 20
    .line 21
    and-long v12, v2, v10

    .line 22
    .line 23
    cmp-long v8, v12, v4

    .line 24
    .line 25
    const-wide/16 v12, 0x1000

    .line 26
    .line 27
    const/4 v14, 0x1

    .line 28
    const/4 v15, 0x0

    .line 29
    if-eqz v8, :cond_2

    .line 30
    .line 31
    if-nez v0, :cond_0

    .line 32
    .line 33
    move/from16 v16, v14

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_0
    move/from16 v16, v15

    .line 37
    .line 38
    :goto_0
    if-eqz v8, :cond_3

    .line 39
    .line 40
    if-eqz v16, :cond_1

    .line 41
    .line 42
    const-wide/16 v17, 0x2000

    .line 43
    .line 44
    or-long v2, v2, v17

    .line 45
    .line 46
    goto :goto_1

    .line 47
    :cond_1
    or-long/2addr v2, v12

    .line 48
    goto :goto_1

    .line 49
    :cond_2
    move/from16 v16, v15

    .line 50
    .line 51
    :cond_3
    :goto_1
    const-wide/16 v17, 0x31

    .line 52
    .line 53
    and-long v19, v2, v17

    .line 54
    .line 55
    cmp-long v8, v19, v4

    .line 56
    .line 57
    const-wide/16 v19, 0x21

    .line 58
    .line 59
    const/16 v21, 0x0

    .line 60
    .line 61
    if-eqz v8, :cond_9

    .line 62
    .line 63
    if-eqz v9, :cond_4

    .line 64
    .line 65
    invoke-interface {v9}, Lcom/apple/android/music/model/CollectionItemView;->getImageUrl()Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object v8

    .line 69
    goto :goto_2

    .line 70
    :cond_4
    move-object/from16 v8, v21

    .line 71
    .line 72
    :goto_2
    and-long v22, v2, v19

    .line 73
    .line 74
    cmp-long v22, v22, v4

    .line 75
    .line 76
    if-eqz v22, :cond_8

    .line 77
    .line 78
    if-eqz v9, :cond_5

    .line 79
    .line 80
    invoke-interface {v9}, Lcom/apple/android/music/model/CollectionItemView;->getArtworkBGColor()Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    move-result-object v23

    .line 84
    :goto_3
    move-wide/from16 v24, v4

    .line 85
    .line 86
    goto :goto_4

    .line 87
    :cond_5
    move-object/from16 v23, v21

    .line 88
    .line 89
    goto :goto_3

    .line 90
    :goto_4
    invoke-static/range {v23 .. v23}, Lcom/apple/android/music/utils/F;->o(Ljava/lang/String;)I

    .line 91
    .line 92
    .line 93
    move-result v4

    .line 94
    const/4 v5, -0x1

    .line 95
    if-eq v4, v5, :cond_6

    .line 96
    .line 97
    move v5, v14

    .line 98
    goto :goto_5

    .line 99
    :cond_6
    move v5, v15

    .line 100
    :goto_5
    if-eqz v22, :cond_a

    .line 101
    .line 102
    if-eqz v5, :cond_7

    .line 103
    .line 104
    const-wide/16 v22, 0x880

    .line 105
    .line 106
    :goto_6
    or-long v2, v2, v22

    .line 107
    .line 108
    goto :goto_7

    .line 109
    :cond_7
    const-wide/16 v22, 0x440

    .line 110
    .line 111
    goto :goto_6

    .line 112
    :cond_8
    move-wide/from16 v24, v4

    .line 113
    .line 114
    move v4, v15

    .line 115
    move v5, v4

    .line 116
    goto :goto_7

    .line 117
    :cond_9
    move-wide/from16 v24, v4

    .line 118
    .line 119
    move v4, v15

    .line 120
    move v5, v4

    .line 121
    move-object/from16 v8, v21

    .line 122
    .line 123
    :cond_a
    :goto_7
    const-wide/16 v22, 0x2c

    .line 124
    .line 125
    and-long v26, v2, v22

    .line 126
    .line 127
    cmp-long v26, v26, v24

    .line 128
    .line 129
    const-wide/16 v27, 0x100

    .line 130
    .line 131
    if-eqz v26, :cond_d

    .line 132
    .line 133
    if-nez v6, :cond_b

    .line 134
    .line 135
    goto :goto_8

    .line 136
    :cond_b
    move v14, v15

    .line 137
    :goto_8
    if-eqz v26, :cond_e

    .line 138
    .line 139
    if-eqz v14, :cond_c

    .line 140
    .line 141
    const-wide/16 v29, 0x200

    .line 142
    .line 143
    or-long v2, v2, v29

    .line 144
    .line 145
    goto :goto_9

    .line 146
    :cond_c
    or-long v2, v2, v27

    .line 147
    .line 148
    goto :goto_9

    .line 149
    :cond_d
    move v14, v15

    .line 150
    :cond_e
    :goto_9
    and-long v19, v2, v19

    .line 151
    .line 152
    cmp-long v19, v19, v24

    .line 153
    .line 154
    move-wide/from16 v29, v10

    .line 155
    .line 156
    if-eqz v19, :cond_11

    .line 157
    .line 158
    const v10, 0x7f06002e

    .line 159
    .line 160
    .line 161
    if-eqz v5, :cond_f

    .line 162
    .line 163
    move v11, v4

    .line 164
    goto :goto_a

    .line 165
    :cond_f
    iget-object v11, v1, Lq8/w5;->l0:Lcom/apple/android/music/player/PlayerTransitionImageView;

    .line 166
    .line 167
    invoke-static {v11, v10}, Landroidx/databinding/ViewDataBinding;->p(Landroid/view/View;I)I

    .line 168
    .line 169
    .line 170
    move-result v11

    .line 171
    :goto_a
    if-eqz v5, :cond_10

    .line 172
    .line 173
    goto :goto_b

    .line 174
    :cond_10
    iget-object v4, v1, Lq8/w5;->h0:Lcom/google/android/material/card/MaterialCardView;

    .line 175
    .line 176
    invoke-static {v4, v10}, Landroidx/databinding/ViewDataBinding;->p(Landroid/view/View;I)I

    .line 177
    .line 178
    .line 179
    move-result v4

    .line 180
    goto :goto_b

    .line 181
    :cond_11
    move v4, v15

    .line 182
    move v11, v4

    .line 183
    :goto_b
    and-long/2addr v12, v2

    .line 184
    cmp-long v5, v12, v24

    .line 185
    .line 186
    if-eqz v5, :cond_12

    .line 187
    .line 188
    iget-object v5, v1, Lq8/w5;->i0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 189
    .line 190
    invoke-virtual {v5}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 191
    .line 192
    .line 193
    move-result-object v5

    .line 194
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 195
    .line 196
    .line 197
    move-result-object v10

    .line 198
    filled-new-array {v10}, [Ljava/lang/Object;

    .line 199
    .line 200
    .line 201
    move-result-object v10

    .line 202
    const v12, 0x7f12002a

    .line 203
    .line 204
    .line 205
    invoke-virtual {v5, v12, v0, v10}, Landroid/content/res/Resources;->getQuantityString(II[Ljava/lang/Object;)Ljava/lang/String;

    .line 206
    .line 207
    .line 208
    move-result-object v0

    .line 209
    goto :goto_c

    .line 210
    :cond_12
    move-object/from16 v0, v21

    .line 211
    .line 212
    :goto_c
    and-long v12, v2, v27

    .line 213
    .line 214
    cmp-long v5, v12, v24

    .line 215
    .line 216
    if-eqz v5, :cond_13

    .line 217
    .line 218
    iget-object v5, v1, Lq8/w5;->b0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 219
    .line 220
    invoke-virtual {v5}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 221
    .line 222
    .line 223
    move-result-object v5

    .line 224
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 225
    .line 226
    .line 227
    move-result-object v6

    .line 228
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 229
    .line 230
    .line 231
    move-result-object v7

    .line 232
    filled-new-array {v6, v7}, [Ljava/lang/Object;

    .line 233
    .line 234
    .line 235
    move-result-object v6

    .line 236
    const v7, 0x7f1409ac

    .line 237
    .line 238
    .line 239
    invoke-virtual {v5, v7, v6}, Landroid/content/res/Resources;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 240
    .line 241
    .line 242
    move-result-object v5

    .line 243
    goto :goto_d

    .line 244
    :cond_13
    move-object/from16 v5, v21

    .line 245
    .line 246
    :goto_d
    and-long v6, v2, v22

    .line 247
    .line 248
    cmp-long v6, v6, v24

    .line 249
    .line 250
    if-eqz v6, :cond_14

    .line 251
    .line 252
    if-eqz v14, :cond_15

    .line 253
    .line 254
    iget-object v5, v1, Lq8/w5;->b0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 255
    .line 256
    invoke-virtual {v5}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 257
    .line 258
    .line 259
    move-result-object v5

    .line 260
    const v7, 0x7f140bf4

    .line 261
    .line 262
    .line 263
    invoke-virtual {v5, v7}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 264
    .line 265
    .line 266
    move-result-object v5

    .line 267
    goto :goto_e

    .line 268
    :cond_14
    move-object/from16 v5, v21

    .line 269
    .line 270
    :cond_15
    :goto_e
    and-long v12, v2, v29

    .line 271
    .line 272
    cmp-long v7, v12, v24

    .line 273
    .line 274
    if-eqz v7, :cond_17

    .line 275
    .line 276
    if-eqz v16, :cond_16

    .line 277
    .line 278
    iget-object v0, v1, Lq8/w5;->i0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 279
    .line 280
    invoke-virtual {v0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 281
    .line 282
    .line 283
    move-result-object v0

    .line 284
    const v10, 0x7f140bf5

    .line 285
    .line 286
    .line 287
    invoke-virtual {v0, v10}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 288
    .line 289
    .line 290
    move-result-object v0

    .line 291
    :cond_16
    move-object/from16 v21, v0

    .line 292
    .line 293
    :cond_17
    move-object/from16 v0, v21

    .line 294
    .line 295
    if-eqz v6, :cond_18

    .line 296
    .line 297
    iget-object v6, v1, Lq8/w5;->b0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 298
    .line 299
    invoke-static {v6, v5}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 300
    .line 301
    .line 302
    :cond_18
    if-eqz v19, :cond_19

    .line 303
    .line 304
    iget-object v5, v1, Lq8/w5;->h0:Lcom/google/android/material/card/MaterialCardView;

    .line 305
    .line 306
    invoke-virtual {v5, v4}, Lcom/google/android/material/card/MaterialCardView;->setCardBackgroundColor(I)V

    .line 307
    .line 308
    .line 309
    iget-object v4, v1, Lq8/w5;->l0:Lcom/apple/android/music/player/PlayerTransitionImageView;

    .line 310
    .line 311
    new-instance v5, Landroid/graphics/drawable/ColorDrawable;

    .line 312
    .line 313
    invoke-direct {v5, v11}, Landroid/graphics/drawable/ColorDrawable;-><init>(I)V

    .line 314
    .line 315
    .line 316
    invoke-virtual {v4, v5}, Landroid/view/View;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 317
    .line 318
    .line 319
    :cond_19
    if-eqz v7, :cond_1a

    .line 320
    .line 321
    iget-object v4, v1, Lq8/w5;->i0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 322
    .line 323
    invoke-static {v4, v0}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 324
    .line 325
    .line 326
    :cond_1a
    const-wide/16 v4, 0x20

    .line 327
    .line 328
    and-long/2addr v4, v2

    .line 329
    cmp-long v0, v4, v24

    .line 330
    .line 331
    if-eqz v0, :cond_1b

    .line 332
    .line 333
    iget-object v0, v1, Lq8/w5;->l0:Lcom/apple/android/music/player/PlayerTransitionImageView;

    .line 334
    .line 335
    invoke-virtual {v0, v15}, Lcom/apple/android/music/common/CustomImageView;->setDefaultBackgroundVisible(Z)V

    .line 336
    .line 337
    .line 338
    :cond_1b
    and-long v2, v2, v17

    .line 339
    .line 340
    cmp-long v0, v2, v24

    .line 341
    .line 342
    if-eqz v0, :cond_1c

    .line 343
    .line 344
    iget-object v0, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 345
    .line 346
    move-object v6, v0

    .line 347
    check-cast v6, Lq8/w0;

    .line 348
    .line 349
    iget-object v7, v1, Lq8/w5;->l0:Lcom/apple/android/music/player/PlayerTransitionImageView;

    .line 350
    .line 351
    const/4 v15, 0x0

    .line 352
    const/16 v16, 0x0

    .line 353
    .line 354
    const/4 v10, 0x0

    .line 355
    const/4 v11, 0x0

    .line 356
    const/4 v12, 0x0

    .line 357
    const/4 v13, 0x0

    .line 358
    const/4 v14, 0x0

    .line 359
    invoke-static/range {v6 .. v16}, Lq8/G0;->m(Lq8/w0;Landroid/view/View;Ljava/lang/String;Lcom/apple/android/music/model/CollectionItemView;Lj7/a;Lcom/apple/android/music/i0;[Ljava/lang/String;Ljava/lang/Integer;Lq8/G0$c;FLcom/apple/android/music/model/ArtworkVariantType;)V

    .line 360
    .line 361
    .line 362
    :cond_1c
    return-void

    .line 363
    :catchall_0
    move-exception v0

    .line 364
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 365
    throw v0
.end method

.method public final o0(I)V
    .locals 4

    .line 1
    iput p1, p0, Lq8/w5;->p0:I

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/x5;->r0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x4

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/x5;->r0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    const/16 p1, 0x4a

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

.method public final p0(Lcom/apple/android/music/model/CollectionItemView;)V
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, v0, p1}, Landroidx/databinding/ViewDataBinding;->n0(ILandroidx/databinding/h;)V

    .line 3
    .line 4
    .line 5
    iput-object p1, p0, Lq8/w5;->n0:Lcom/apple/android/music/model/CollectionItemView;

    .line 6
    .line 7
    monitor-enter p0

    .line 8
    :try_start_0
    iget-wide v0, p0, Lq8/x5;->r0:J

    .line 9
    .line 10
    const-wide/16 v2, 0x1

    .line 11
    .line 12
    or-long/2addr v0, v2

    .line 13
    iput-wide v0, p0, Lq8/x5;->r0:J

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

.method public final q0(I)V
    .locals 4

    .line 1
    iput p1, p0, Lq8/w5;->o0:I

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/x5;->r0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x2

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/x5;->r0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    const/16 p1, 0x112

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
    iput p1, p0, Lq8/w5;->q0:I

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/x5;->r0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x8

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/x5;->r0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    const/16 p1, 0x17b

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
    iget-wide v0, p0, Lq8/x5;->r0:J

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
    const-wide/16 v0, 0x20

    .line 3
    .line 4
    :try_start_0
    iput-wide v0, p0, Lq8/x5;->r0:J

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
