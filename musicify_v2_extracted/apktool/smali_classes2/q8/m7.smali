.class public final Lq8/m7;
.super Lq8/l7;
.source "MusicApp"


# static fields
.field public static final h0:Landroid/util/SparseIntArray;


# instance fields
.field public g0:J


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
    sput-object v0, Lq8/m7;->h0:Landroid/util/SparseIntArray;

    .line 7
    .line 8
    const v1, 0x7f0a0a43

    .line 9
    .line 10
    .line 11
    const/4 v2, 0x6

    .line 12
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 13
    .line 14
    .line 15
    const v1, 0x7f0a0354

    .line 16
    .line 17
    .line 18
    const/4 v2, 0x7

    .line 19
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 20
    .line 21
    .line 22
    const v1, 0x7f0a0730

    .line 23
    .line 24
    .line 25
    const/16 v2, 0x8

    .line 26
    .line 27
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 28
    .line 29
    .line 30
    const v1, 0x7f0a0258

    .line 31
    .line 32
    .line 33
    const/16 v2, 0x9

    .line 34
    .line 35
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 36
    .line 37
    .line 38
    const v1, 0x7f0a072b

    .line 39
    .line 40
    .line 41
    const/16 v2, 0xa

    .line 42
    .line 43
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 44
    .line 45
    .line 46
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
    iget-wide p2, p0, Lq8/m7;->g0:J

    .line 11
    .line 12
    const-wide/16 v0, 0x1

    .line 13
    .line 14
    or-long/2addr p2, v0

    .line 15
    iput-wide p2, p0, Lq8/m7;->g0:J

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
    iget-wide p2, p0, Lq8/m7;->g0:J

    .line 28
    .line 29
    const-wide/16 v0, 0x8

    .line 30
    .line 31
    or-long/2addr p2, v0

    .line 32
    iput-wide p2, p0, Lq8/m7;->g0:J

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
    iget-wide p2, p0, Lq8/m7;->g0:J

    .line 45
    .line 46
    const-wide/16 v0, 0x10

    .line 47
    .line 48
    or-long/2addr p2, v0

    .line 49
    iput-wide p2, p0, Lq8/m7;->g0:J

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
    const/16 p3, 0x1a7

    .line 57
    .line 58
    if-ne p2, p3, :cond_4

    .line 59
    .line 60
    monitor-enter p0

    .line 61
    :try_start_3
    iget-wide p2, p0, Lq8/m7;->g0:J

    .line 62
    .line 63
    const-wide/16 v0, 0x20

    .line 64
    .line 65
    or-long/2addr p2, v0

    .line 66
    iput-wide p2, p0, Lq8/m7;->g0:J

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
    :goto_0
    const/4 p0, 0x0

    .line 74
    return p0
.end method

.method public final j0(ILjava/lang/Object;)Z
    .locals 5

    .line 1
    const/16 v0, 0x1c8

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-ne v0, p1, :cond_0

    .line 5
    .line 6
    check-cast p2, Ljava/lang/Boolean;

    .line 7
    .line 8
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    invoke-virtual {p0, p1}, Lq8/m7;->p0(Z)V

    .line 13
    .line 14
    .line 15
    return v1

    .line 16
    :cond_0
    const/4 v0, 0x0

    .line 17
    const/16 v2, 0x5c

    .line 18
    .line 19
    if-ne v2, p1, :cond_1

    .line 20
    .line 21
    check-cast p2, Lcom/apple/android/music/model/CollectionItemView;

    .line 22
    .line 23
    invoke-virtual {p0, v0, p2}, Landroidx/databinding/ViewDataBinding;->n0(ILandroidx/databinding/h;)V

    .line 24
    .line 25
    .line 26
    iput-object p2, p0, Lq8/l7;->d0:Lcom/apple/android/music/model/CollectionItemView;

    .line 27
    .line 28
    monitor-enter p0

    .line 29
    :try_start_0
    iget-wide p1, p0, Lq8/m7;->g0:J

    .line 30
    .line 31
    const-wide/16 v3, 0x1

    .line 32
    .line 33
    or-long/2addr p1, v3

    .line 34
    iput-wide p1, p0, Lq8/m7;->g0:J

    .line 35
    .line 36
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 37
    invoke-virtual {p0, v2}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 38
    .line 39
    .line 40
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 41
    .line 42
    .line 43
    return v1

    .line 44
    :catchall_0
    move-exception p1

    .line 45
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 46
    throw p1

    .line 47
    :cond_1
    const/16 v2, 0x116

    .line 48
    .line 49
    if-ne v2, p1, :cond_2

    .line 50
    .line 51
    check-cast p2, Ljava/lang/CharSequence;

    .line 52
    .line 53
    invoke-virtual {p0, p2}, Lq8/m7;->o0(Ljava/lang/CharSequence;)V

    .line 54
    .line 55
    .line 56
    return v1

    .line 57
    :cond_2
    return v0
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
    iget-wide v2, v1, Lq8/m7;->g0:J

    .line 5
    .line 6
    const-wide/16 v4, 0x0

    .line 7
    .line 8
    iput-wide v4, v1, Lq8/m7;->g0:J

    .line 9
    .line 10
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    iget-boolean v0, v1, Lq8/l7;->f0:Z

    .line 12
    .line 13
    iget-object v9, v1, Lq8/l7;->d0:Lcom/apple/android/music/model/CollectionItemView;

    .line 14
    .line 15
    iget-object v6, v1, Lq8/l7;->e0:Ljava/lang/CharSequence;

    .line 16
    .line 17
    const-wide/16 v17, 0x42

    .line 18
    .line 19
    and-long v7, v2, v17

    .line 20
    .line 21
    cmp-long v7, v7, v4

    .line 22
    .line 23
    const/4 v8, 0x0

    .line 24
    if-eqz v7, :cond_4

    .line 25
    .line 26
    if-eqz v7, :cond_1

    .line 27
    .line 28
    if-eqz v0, :cond_0

    .line 29
    .line 30
    const-wide/16 v10, 0x500

    .line 31
    .line 32
    :goto_0
    or-long/2addr v2, v10

    .line 33
    goto :goto_1

    .line 34
    :cond_0
    const-wide/16 v10, 0x280

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_1
    :goto_1
    const/16 v7, 0x8

    .line 38
    .line 39
    if-eqz v0, :cond_2

    .line 40
    .line 41
    move v10, v7

    .line 42
    goto :goto_2

    .line 43
    :cond_2
    move v10, v8

    .line 44
    :goto_2
    if-eqz v0, :cond_3

    .line 45
    .line 46
    goto :goto_3

    .line 47
    :cond_3
    move v8, v7

    .line 48
    :goto_3
    move v0, v8

    .line 49
    move v8, v10

    .line 50
    goto :goto_4

    .line 51
    :cond_4
    move v0, v8

    .line 52
    :goto_4
    const-wide/16 v10, 0x79

    .line 53
    .line 54
    and-long/2addr v10, v2

    .line 55
    cmp-long v7, v10, v4

    .line 56
    .line 57
    const-wide/16 v19, 0x41

    .line 58
    .line 59
    const-wide/16 v10, 0x49

    .line 60
    .line 61
    const-wide/16 v21, 0x51

    .line 62
    .line 63
    const-wide/16 v12, 0x61

    .line 64
    .line 65
    const/4 v14, 0x0

    .line 66
    const/4 v15, 0x0

    .line 67
    if-eqz v7, :cond_9

    .line 68
    .line 69
    and-long v23, v2, v12

    .line 70
    .line 71
    cmp-long v7, v23, v4

    .line 72
    .line 73
    if-eqz v7, :cond_5

    .line 74
    .line 75
    if-eqz v9, :cond_5

    .line 76
    .line 77
    invoke-interface {v9}, Lcom/apple/android/music/model/CollectionItemView;->getSubTitle()Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object v7

    .line 81
    goto :goto_5

    .line 82
    :cond_5
    move-object v7, v14

    .line 83
    :goto_5
    and-long v23, v2, v21

    .line 84
    .line 85
    cmp-long v16, v23, v4

    .line 86
    .line 87
    if-eqz v16, :cond_6

    .line 88
    .line 89
    if-eqz v9, :cond_6

    .line 90
    .line 91
    invoke-interface {v9}, Lcom/apple/android/music/model/CollectionItemView;->getTitle()Ljava/lang/String;

    .line 92
    .line 93
    .line 94
    move-result-object v16

    .line 95
    goto :goto_6

    .line 96
    :cond_6
    move-object/from16 v16, v14

    .line 97
    .line 98
    :goto_6
    and-long v23, v2, v10

    .line 99
    .line 100
    cmp-long v23, v23, v4

    .line 101
    .line 102
    if-eqz v23, :cond_7

    .line 103
    .line 104
    if-eqz v9, :cond_7

    .line 105
    .line 106
    invoke-interface {v9}, Lcom/apple/android/music/model/CollectionItemView;->getImageUrl()Ljava/lang/String;

    .line 107
    .line 108
    .line 109
    move-result-object v14

    .line 110
    :cond_7
    and-long v23, v2, v19

    .line 111
    .line 112
    cmp-long v23, v23, v4

    .line 113
    .line 114
    if-eqz v23, :cond_8

    .line 115
    .line 116
    if-eqz v9, :cond_8

    .line 117
    .line 118
    invoke-interface {v9}, Lcom/apple/android/music/model/CollectionItemView;->getImageAspectRatio()F

    .line 119
    .line 120
    .line 121
    move-result v15

    .line 122
    :cond_8
    move-object/from16 v30, v14

    .line 123
    .line 124
    move-object v14, v7

    .line 125
    move v7, v8

    .line 126
    move-object/from16 v8, v30

    .line 127
    .line 128
    goto :goto_7

    .line 129
    :cond_9
    move v7, v8

    .line 130
    move-object v8, v14

    .line 131
    move-object/from16 v16, v8

    .line 132
    .line 133
    :goto_7
    const-wide/16 v23, 0x44

    .line 134
    .line 135
    and-long v23, v2, v23

    .line 136
    .line 137
    cmp-long v23, v23, v4

    .line 138
    .line 139
    and-long/2addr v12, v2

    .line 140
    cmp-long v12, v12, v4

    .line 141
    .line 142
    if-eqz v12, :cond_a

    .line 143
    .line 144
    iget-object v12, v1, Lq8/l7;->X:Lcom/apple/android/music/common/views/CustomTextView;

    .line 145
    .line 146
    invoke-static {v12, v14}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 147
    .line 148
    .line 149
    :cond_a
    and-long/2addr v10, v2

    .line 150
    cmp-long v10, v10, v4

    .line 151
    .line 152
    if-eqz v10, :cond_b

    .line 153
    .line 154
    iget-object v10, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 155
    .line 156
    check-cast v10, Lq8/w0;

    .line 157
    .line 158
    move v11, v7

    .line 159
    iget-object v7, v1, Lq8/l7;->Y:Lcom/apple/android/music/common/CustomImageView;

    .line 160
    .line 161
    move v12, v11

    .line 162
    sget-object v11, Lcom/apple/android/music/i0;->SQUARE:Lcom/apple/android/music/i0;

    .line 163
    .line 164
    const/4 v13, 0x0

    .line 165
    const/4 v14, 0x0

    .line 166
    move-object/from16 v24, v6

    .line 167
    .line 168
    move-object v6, v10

    .line 169
    const/4 v10, 0x0

    .line 170
    move/from16 v25, v12

    .line 171
    .line 172
    const/4 v12, 0x0

    .line 173
    move/from16 v26, v15

    .line 174
    .line 175
    const/4 v15, 0x0

    .line 176
    move-object/from16 v27, v16

    .line 177
    .line 178
    const/16 v16, 0x0

    .line 179
    .line 180
    move-wide/from16 v28, v4

    .line 181
    .line 182
    move-object/from16 v4, v24

    .line 183
    .line 184
    move/from16 v5, v25

    .line 185
    .line 186
    move-wide/from16 v24, v2

    .line 187
    .line 188
    move/from16 v2, v26

    .line 189
    .line 190
    move-object/from16 v3, v27

    .line 191
    .line 192
    invoke-static/range {v6 .. v16}, Lq8/G0;->m(Lq8/w0;Landroid/view/View;Ljava/lang/String;Lcom/apple/android/music/model/CollectionItemView;Lj7/a;Lcom/apple/android/music/i0;[Ljava/lang/String;Ljava/lang/Integer;Lq8/G0$c;FLcom/apple/android/music/model/ArtworkVariantType;)V

    .line 193
    .line 194
    .line 195
    goto :goto_8

    .line 196
    :cond_b
    move-wide/from16 v24, v2

    .line 197
    .line 198
    move-wide/from16 v28, v4

    .line 199
    .line 200
    move-object v4, v6

    .line 201
    move v5, v7

    .line 202
    move v2, v15

    .line 203
    move-object/from16 v3, v16

    .line 204
    .line 205
    :goto_8
    and-long v6, v24, v19

    .line 206
    .line 207
    cmp-long v6, v6, v28

    .line 208
    .line 209
    if-eqz v6, :cond_c

    .line 210
    .line 211
    iget-object v6, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 212
    .line 213
    invoke-interface {v6}, Landroidx/databinding/f;->p()Lq8/W2;

    .line 214
    .line 215
    .line 216
    move-result-object v6

    .line 217
    iget-object v7, v1, Lq8/l7;->Y:Lcom/apple/android/music/common/CustomImageView;

    .line 218
    .line 219
    invoke-interface {v6, v7, v2, v9}, Lq8/w0;->v(Lcom/apple/android/music/common/CustomImageView;FLcom/apple/android/music/model/CollectionItemView;)V

    .line 220
    .line 221
    .line 222
    :cond_c
    if-eqz v23, :cond_d

    .line 223
    .line 224
    iget-object v2, v1, Lq8/l7;->a0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 225
    .line 226
    invoke-static {v2, v4}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 227
    .line 228
    .line 229
    iget-object v2, v1, Lq8/l7;->b0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 230
    .line 231
    invoke-static {v2, v4}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 232
    .line 233
    .line 234
    :cond_d
    and-long v6, v24, v17

    .line 235
    .line 236
    cmp-long v2, v6, v28

    .line 237
    .line 238
    if-eqz v2, :cond_e

    .line 239
    .line 240
    iget-object v2, v1, Lq8/l7;->a0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 241
    .line 242
    invoke-virtual {v2, v0}, Landroid/view/View;->setVisibility(I)V

    .line 243
    .line 244
    .line 245
    iget-object v0, v1, Lq8/l7;->b0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 246
    .line 247
    invoke-virtual {v0, v5}, Landroid/view/View;->setVisibility(I)V

    .line 248
    .line 249
    .line 250
    :cond_e
    and-long v4, v24, v21

    .line 251
    .line 252
    cmp-long v0, v4, v28

    .line 253
    .line 254
    if-eqz v0, :cond_f

    .line 255
    .line 256
    iget-object v0, v1, Lq8/l7;->c0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 257
    .line 258
    invoke-static {v0, v3}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 259
    .line 260
    .line 261
    :cond_f
    return-void

    .line 262
    :catchall_0
    move-exception v0

    .line 263
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 264
    throw v0
.end method

.method public final o0(Ljava/lang/CharSequence;)V
    .locals 4

    .line 1
    iput-object p1, p0, Lq8/l7;->e0:Ljava/lang/CharSequence;

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/m7;->g0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x4

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/m7;->g0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    const/16 p1, 0x116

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
    iput-boolean p1, p0, Lq8/l7;->f0:Z

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/m7;->g0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x2

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/m7;->g0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    const/16 p1, 0x1c8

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
    iget-wide v0, p0, Lq8/m7;->g0:J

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
    iput-wide v0, p0, Lq8/m7;->g0:J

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
