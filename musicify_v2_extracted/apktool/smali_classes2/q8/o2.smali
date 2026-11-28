.class public final Lq8/o2;
.super Lq8/E1;
.source "MusicApp"

# interfaces
.implements LU8/b$a;


# instance fields
.field public final c0:Landroid/widget/LinearLayout;

.field public final d0:Landroid/widget/ImageView;

.field public final e0:LU8/b;

.field public f0:J


# direct methods
.method public constructor <init>(Landroidx/databinding/f;Landroid/view/View;)V
    .locals 6

    .line 1
    const/4 v0, 0x4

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
    check-cast v2, Lcom/apple/android/music/common/views/CustomTextView;

    .line 11
    .line 12
    const/4 v3, 0x1

    .line 13
    aget-object v4, v0, v3

    .line 14
    .line 15
    check-cast v4, Lcom/apple/android/music/common/views/CustomTextView;

    .line 16
    .line 17
    invoke-direct {p0, p1, p2, v2, v4}, Lq8/E1;-><init>(Landroidx/databinding/f;Landroid/view/View;Landroid/view/View;Landroid/view/View;)V

    .line 18
    .line 19
    .line 20
    const-wide/16 v4, -0x1

    .line 21
    .line 22
    iput-wide v4, p0, Lq8/o2;->f0:J

    .line 23
    .line 24
    iget-object p1, p0, Lq8/E1;->X:Landroid/view/View;

    .line 25
    .line 26
    check-cast p1, Lcom/apple/android/music/common/views/CustomTextView;

    .line 27
    .line 28
    invoke-virtual {p1, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 29
    .line 30
    .line 31
    iget-object p1, p0, Lq8/E1;->a0:Landroid/view/View;

    .line 32
    .line 33
    check-cast p1, Lcom/apple/android/music/common/views/CustomTextView;

    .line 34
    .line 35
    invoke-virtual {p1, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 36
    .line 37
    .line 38
    const/4 p1, 0x0

    .line 39
    aget-object p1, v0, p1

    .line 40
    .line 41
    check-cast p1, Landroid/widget/LinearLayout;

    .line 42
    .line 43
    iput-object p1, p0, Lq8/o2;->c0:Landroid/widget/LinearLayout;

    .line 44
    .line 45
    invoke-virtual {p1, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 46
    .line 47
    .line 48
    const/4 p1, 0x3

    .line 49
    aget-object p1, v0, p1

    .line 50
    .line 51
    check-cast p1, Landroid/widget/ImageView;

    .line 52
    .line 53
    iput-object p1, p0, Lq8/o2;->d0:Landroid/widget/ImageView;

    .line 54
    .line 55
    invoke-virtual {p1, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 56
    .line 57
    .line 58
    const p1, 0x7f0a02dc

    .line 59
    .line 60
    .line 61
    invoke-virtual {p2, p1, p0}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 62
    .line 63
    .line 64
    new-instance p1, LU8/b;

    .line 65
    .line 66
    invoke-direct {p1, p0, v3}, LU8/b;-><init>(LU8/b$a;I)V

    .line 67
    .line 68
    .line 69
    iput-object p1, p0, Lq8/o2;->e0:LU8/b;

    .line 70
    .line 71
    invoke-virtual {p0}, Lq8/o2;->x()V

    .line 72
    .line 73
    .line 74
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
    check-cast p3, Lcom/apple/android/music/model/ConnectPost;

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
    iget-wide p2, p0, Lq8/o2;->f0:J

    .line 11
    .line 12
    const-wide/16 v0, 0x1

    .line 13
    .line 14
    or-long/2addr p2, v0

    .line 15
    iput-wide p2, p0, Lq8/o2;->f0:J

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
    const/16 p3, 0x10d

    .line 23
    .line 24
    if-ne p2, p3, :cond_2

    .line 25
    .line 26
    monitor-enter p0

    .line 27
    :try_start_1
    iget-wide p2, p0, Lq8/o2;->f0:J

    .line 28
    .line 29
    const-wide/16 v0, 0x8

    .line 30
    .line 31
    or-long/2addr p2, v0

    .line 32
    iput-wide p2, p0, Lq8/o2;->f0:J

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
    const/16 p3, 0x57

    .line 40
    .line 41
    if-ne p2, p3, :cond_3

    .line 42
    .line 43
    monitor-enter p0

    .line 44
    :try_start_2
    iget-wide p2, p0, Lq8/o2;->f0:J

    .line 45
    .line 46
    const-wide/16 v0, 0x10

    .line 47
    .line 48
    or-long/2addr p2, v0

    .line 49
    iput-wide p2, p0, Lq8/o2;->f0:J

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
    :goto_0
    const/4 p0, 0x0

    .line 57
    return p0
.end method

.method public final a(Landroid/view/View;I)V
    .locals 1

    .line 1
    iget-object p2, p0, Lq8/E1;->Y:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast p2, Lcom/apple/android/music/common/R0;

    .line 4
    .line 5
    iget v0, p0, Lq8/E1;->Z:I

    .line 6
    .line 7
    iget-object p0, p0, Lq8/E1;->b0:Ljava/lang/Object;

    .line 8
    .line 9
    check-cast p0, Lcom/apple/android/music/model/ConnectPost;

    .line 10
    .line 11
    if-eqz p2, :cond_0

    .line 12
    .line 13
    invoke-interface {p2, v0, p1, p0}, Lcom/apple/android/music/common/R0;->z(ILandroid/view/View;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void
.end method

.method public final j0(ILjava/lang/Object;)Z
    .locals 5

    .line 1
    const/4 v0, 0x1

    .line 2
    const/16 v1, 0x150

    .line 3
    .line 4
    if-ne v1, p1, :cond_0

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
    iput p1, p0, Lq8/E1;->Z:I

    .line 13
    .line 14
    monitor-enter p0

    .line 15
    :try_start_0
    iget-wide p1, p0, Lq8/o2;->f0:J

    .line 16
    .line 17
    const-wide/16 v2, 0x2

    .line 18
    .line 19
    or-long/2addr p1, v2

    .line 20
    iput-wide p1, p0, Lq8/o2;->f0:J

    .line 21
    .line 22
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 23
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 27
    .line 28
    .line 29
    return v0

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
    const/4 v1, 0x0

    .line 34
    const/16 v2, 0x5c

    .line 35
    .line 36
    if-ne v2, p1, :cond_1

    .line 37
    .line 38
    check-cast p2, Lcom/apple/android/music/model/ConnectPost;

    .line 39
    .line 40
    invoke-virtual {p0, v1, p2}, Landroidx/databinding/ViewDataBinding;->n0(ILandroidx/databinding/h;)V

    .line 41
    .line 42
    .line 43
    iput-object p2, p0, Lq8/E1;->b0:Ljava/lang/Object;

    .line 44
    .line 45
    monitor-enter p0

    .line 46
    :try_start_2
    iget-wide p1, p0, Lq8/o2;->f0:J

    .line 47
    .line 48
    const-wide/16 v3, 0x1

    .line 49
    .line 50
    or-long/2addr p1, v3

    .line 51
    iput-wide p1, p0, Lq8/o2;->f0:J

    .line 52
    .line 53
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 54
    invoke-virtual {p0, v2}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 55
    .line 56
    .line 57
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 58
    .line 59
    .line 60
    return v0

    .line 61
    :catchall_1
    move-exception p1

    .line 62
    :try_start_3
    monitor-exit p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 63
    throw p1

    .line 64
    :cond_1
    const/16 v2, 0x5f

    .line 65
    .line 66
    if-ne v2, p1, :cond_2

    .line 67
    .line 68
    check-cast p2, Lcom/apple/android/music/common/R0;

    .line 69
    .line 70
    iput-object p2, p0, Lq8/E1;->Y:Ljava/lang/Object;

    .line 71
    .line 72
    monitor-enter p0

    .line 73
    :try_start_4
    iget-wide p1, p0, Lq8/o2;->f0:J

    .line 74
    .line 75
    const-wide/16 v3, 0x4

    .line 76
    .line 77
    or-long/2addr p1, v3

    .line 78
    iput-wide p1, p0, Lq8/o2;->f0:J

    .line 79
    .line 80
    monitor-exit p0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 81
    invoke-virtual {p0, v2}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 82
    .line 83
    .line 84
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 85
    .line 86
    .line 87
    return v0

    .line 88
    :catchall_2
    move-exception p1

    .line 89
    :try_start_5
    monitor-exit p0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    .line 90
    throw p1

    .line 91
    :cond_2
    return v1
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
    iget-wide v2, v1, Lq8/o2;->f0:J

    .line 5
    .line 6
    const-wide/16 v4, 0x0

    .line 7
    .line 8
    iput-wide v4, v1, Lq8/o2;->f0:J

    .line 9
    .line 10
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    iget v0, v1, Lq8/E1;->Z:I

    .line 12
    .line 13
    iget-object v6, v1, Lq8/E1;->b0:Ljava/lang/Object;

    .line 14
    .line 15
    check-cast v6, Lcom/apple/android/music/model/ConnectPost;

    .line 16
    .line 17
    const-wide/16 v7, 0x22

    .line 18
    .line 19
    and-long v9, v2, v7

    .line 20
    .line 21
    cmp-long v9, v9, v4

    .line 22
    .line 23
    const/4 v10, 0x0

    .line 24
    const/16 v11, 0x8

    .line 25
    .line 26
    const-wide/32 v12, 0x10000

    .line 27
    .line 28
    .line 29
    const-wide/32 v14, 0x20000

    .line 30
    .line 31
    .line 32
    const/16 v16, 0x1

    .line 33
    .line 34
    if-eqz v9, :cond_4

    .line 35
    .line 36
    if-nez v0, :cond_0

    .line 37
    .line 38
    move/from16 v17, v16

    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_0
    move/from16 v17, v10

    .line 42
    .line 43
    :goto_0
    if-eqz v9, :cond_2

    .line 44
    .line 45
    if-eqz v17, :cond_1

    .line 46
    .line 47
    or-long/2addr v2, v14

    .line 48
    goto :goto_1

    .line 49
    :cond_1
    or-long/2addr v2, v12

    .line 50
    :cond_2
    :goto_1
    if-eqz v17, :cond_3

    .line 51
    .line 52
    move v9, v11

    .line 53
    goto :goto_2

    .line 54
    :cond_3
    move v9, v10

    .line 55
    goto :goto_2

    .line 56
    :cond_4
    move v9, v10

    .line 57
    move/from16 v17, v9

    .line 58
    .line 59
    :goto_2
    const-wide/16 v18, 0x33

    .line 60
    .line 61
    and-long v20, v2, v18

    .line 62
    .line 63
    cmp-long v20, v20, v4

    .line 64
    .line 65
    const-wide/16 v21, 0x400

    .line 66
    .line 67
    if-eqz v20, :cond_7

    .line 68
    .line 69
    sget v23, Lq8/s2;->b:I

    .line 70
    .line 71
    invoke-static {}, LH/a;->b()Lcom/apple/android/music/storeapi/model/BagConfig;

    .line 72
    .line 73
    .line 74
    move-result-object v23

    .line 75
    if-eqz v23, :cond_5

    .line 76
    .line 77
    invoke-virtual/range {v23 .. v23}, Lcom/apple/android/music/storeapi/model/BagConfig;->getHasConnectRestrictions()Z

    .line 78
    .line 79
    .line 80
    move-result v23

    .line 81
    goto :goto_3

    .line 82
    :cond_5
    move/from16 v23, v10

    .line 83
    .line 84
    :goto_3
    if-eqz v20, :cond_8

    .line 85
    .line 86
    if-eqz v23, :cond_6

    .line 87
    .line 88
    const-wide/16 v24, 0x800

    .line 89
    .line 90
    or-long v2, v2, v24

    .line 91
    .line 92
    goto :goto_4

    .line 93
    :cond_6
    or-long v2, v2, v21

    .line 94
    .line 95
    goto :goto_4

    .line 96
    :cond_7
    move/from16 v23, v10

    .line 97
    .line 98
    :cond_8
    :goto_4
    const-wide/16 v24, 0x3b

    .line 99
    .line 100
    and-long v26, v2, v24

    .line 101
    .line 102
    cmp-long v20, v26, v4

    .line 103
    .line 104
    const-wide/16 v26, 0x200

    .line 105
    .line 106
    if-eqz v20, :cond_c

    .line 107
    .line 108
    if-eqz v6, :cond_9

    .line 109
    .line 110
    invoke-virtual {v6}, Lcom/apple/android/music/model/ConnectPost;->getLikeCount()I

    .line 111
    .line 112
    .line 113
    move-result v28

    .line 114
    goto :goto_5

    .line 115
    :cond_9
    move/from16 v28, v10

    .line 116
    .line 117
    :goto_5
    if-nez v28, :cond_a

    .line 118
    .line 119
    move/from16 v29, v16

    .line 120
    .line 121
    goto :goto_6

    .line 122
    :cond_a
    move/from16 v29, v10

    .line 123
    .line 124
    :goto_6
    if-eqz v20, :cond_d

    .line 125
    .line 126
    if-eqz v29, :cond_b

    .line 127
    .line 128
    or-long v2, v2, v26

    .line 129
    .line 130
    goto :goto_7

    .line 131
    :cond_b
    const-wide/16 v30, 0x100

    .line 132
    .line 133
    or-long v2, v2, v30

    .line 134
    .line 135
    goto :goto_7

    .line 136
    :cond_c
    move/from16 v28, v10

    .line 137
    .line 138
    move/from16 v29, v28

    .line 139
    .line 140
    :cond_d
    :goto_7
    and-long v20, v2, v21

    .line 141
    .line 142
    cmp-long v20, v20, v4

    .line 143
    .line 144
    if-eqz v20, :cond_10

    .line 145
    .line 146
    if-nez v0, :cond_e

    .line 147
    .line 148
    move/from16 v17, v16

    .line 149
    .line 150
    goto :goto_8

    .line 151
    :cond_e
    move/from16 v17, v10

    .line 152
    .line 153
    :goto_8
    and-long v20, v2, v7

    .line 154
    .line 155
    cmp-long v0, v20, v4

    .line 156
    .line 157
    if-eqz v0, :cond_10

    .line 158
    .line 159
    if-eqz v17, :cond_f

    .line 160
    .line 161
    or-long/2addr v2, v14

    .line 162
    goto :goto_9

    .line 163
    :cond_f
    or-long/2addr v2, v12

    .line 164
    :cond_10
    :goto_9
    and-long v12, v2, v26

    .line 165
    .line 166
    cmp-long v0, v12, v4

    .line 167
    .line 168
    if-eqz v0, :cond_13

    .line 169
    .line 170
    if-eqz v6, :cond_11

    .line 171
    .line 172
    invoke-virtual {v6}, Lcom/apple/android/music/model/ConnectPost;->getCommentCount()I

    .line 173
    .line 174
    .line 175
    move-result v0

    .line 176
    goto :goto_a

    .line 177
    :cond_11
    move v0, v10

    .line 178
    :goto_a
    if-nez v0, :cond_12

    .line 179
    .line 180
    move/from16 v12, v16

    .line 181
    .line 182
    goto :goto_b

    .line 183
    :cond_12
    move v12, v10

    .line 184
    goto :goto_b

    .line 185
    :cond_13
    move v0, v10

    .line 186
    move v12, v0

    .line 187
    :goto_b
    and-long v13, v2, v24

    .line 188
    .line 189
    cmp-long v13, v13, v4

    .line 190
    .line 191
    const-wide/16 v14, 0x40

    .line 192
    .line 193
    if-eqz v13, :cond_16

    .line 194
    .line 195
    if-eqz v29, :cond_14

    .line 196
    .line 197
    move/from16 v20, v12

    .line 198
    .line 199
    goto :goto_c

    .line 200
    :cond_14
    move/from16 v20, v10

    .line 201
    .line 202
    :goto_c
    if-eqz v13, :cond_17

    .line 203
    .line 204
    if-eqz v20, :cond_15

    .line 205
    .line 206
    const-wide/16 v21, 0x80

    .line 207
    .line 208
    or-long v2, v2, v21

    .line 209
    .line 210
    goto :goto_d

    .line 211
    :cond_15
    or-long/2addr v2, v14

    .line 212
    goto :goto_d

    .line 213
    :cond_16
    move/from16 v20, v10

    .line 214
    .line 215
    :cond_17
    :goto_d
    and-long v21, v2, v18

    .line 216
    .line 217
    cmp-long v13, v21, v4

    .line 218
    .line 219
    const-wide/16 v21, 0x1000

    .line 220
    .line 221
    if-eqz v13, :cond_1a

    .line 222
    .line 223
    if-eqz v23, :cond_18

    .line 224
    .line 225
    move/from16 v17, v16

    .line 226
    .line 227
    :cond_18
    if-eqz v13, :cond_1b

    .line 228
    .line 229
    if-eqz v17, :cond_19

    .line 230
    .line 231
    const-wide/16 v26, 0x2000

    .line 232
    .line 233
    or-long v2, v2, v26

    .line 234
    .line 235
    goto :goto_e

    .line 236
    :cond_19
    or-long v2, v2, v21

    .line 237
    .line 238
    goto :goto_e

    .line 239
    :cond_1a
    move/from16 v17, v10

    .line 240
    .line 241
    :cond_1b
    :goto_e
    and-long v13, v2, v14

    .line 242
    .line 243
    cmp-long v13, v13, v4

    .line 244
    .line 245
    const/4 v14, 0x0

    .line 246
    if-eqz v13, :cond_1d

    .line 247
    .line 248
    sget v13, Lq8/s2;->b:I

    .line 249
    .line 250
    if-nez v28, :cond_1c

    .line 251
    .line 252
    goto :goto_f

    .line 253
    :cond_1c
    sget-object v13, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 254
    .line 255
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 256
    .line 257
    .line 258
    move-result-object v13

    .line 259
    invoke-virtual {v13}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 260
    .line 261
    .line 262
    :goto_f
    const-string v13, ""

    .line 263
    .line 264
    goto :goto_10

    .line 265
    :cond_1d
    move-object v13, v14

    .line 266
    :goto_10
    and-long v21, v2, v21

    .line 267
    .line 268
    cmp-long v15, v21, v4

    .line 269
    .line 270
    if-eqz v15, :cond_20

    .line 271
    .line 272
    if-eqz v6, :cond_1e

    .line 273
    .line 274
    invoke-virtual {v6}, Lcom/apple/android/music/model/ConnectPost;->getCommentCount()I

    .line 275
    .line 276
    .line 277
    move-result v0

    .line 278
    :cond_1e
    if-nez v0, :cond_1f

    .line 279
    .line 280
    move/from16 v12, v16

    .line 281
    .line 282
    goto :goto_11

    .line 283
    :cond_1f
    move v12, v10

    .line 284
    :cond_20
    :goto_11
    and-long v21, v2, v24

    .line 285
    .line 286
    cmp-long v0, v21, v4

    .line 287
    .line 288
    if-eqz v0, :cond_22

    .line 289
    .line 290
    if-eqz v20, :cond_21

    .line 291
    .line 292
    iget-object v0, v1, Lq8/E1;->a0:Landroid/view/View;

    .line 293
    .line 294
    check-cast v0, Lcom/apple/android/music/common/views/CustomTextView;

    .line 295
    .line 296
    invoke-virtual {v0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 297
    .line 298
    .line 299
    move-result-object v0

    .line 300
    const v6, 0x7f140bdf

    .line 301
    .line 302
    .line 303
    invoke-virtual {v0, v6}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 304
    .line 305
    .line 306
    move-result-object v0

    .line 307
    move-object v14, v0

    .line 308
    goto :goto_12

    .line 309
    :cond_21
    move-object v14, v13

    .line 310
    :cond_22
    :goto_12
    and-long v20, v2, v18

    .line 311
    .line 312
    cmp-long v0, v20, v4

    .line 313
    .line 314
    if-eqz v0, :cond_26

    .line 315
    .line 316
    if-eqz v17, :cond_23

    .line 317
    .line 318
    goto :goto_13

    .line 319
    :cond_23
    move/from16 v16, v12

    .line 320
    .line 321
    :goto_13
    if-eqz v0, :cond_25

    .line 322
    .line 323
    if-eqz v16, :cond_24

    .line 324
    .line 325
    const-wide/32 v12, 0x8000

    .line 326
    .line 327
    .line 328
    :goto_14
    or-long/2addr v2, v12

    .line 329
    goto :goto_15

    .line 330
    :cond_24
    const-wide/16 v12, 0x4000

    .line 331
    .line 332
    goto :goto_14

    .line 333
    :cond_25
    :goto_15
    if-eqz v16, :cond_26

    .line 334
    .line 335
    move v10, v11

    .line 336
    :cond_26
    and-long v11, v2, v18

    .line 337
    .line 338
    cmp-long v0, v11, v4

    .line 339
    .line 340
    if-eqz v0, :cond_27

    .line 341
    .line 342
    iget-object v0, v1, Lq8/E1;->X:Landroid/view/View;

    .line 343
    .line 344
    check-cast v0, Lcom/apple/android/music/common/views/CustomTextView;

    .line 345
    .line 346
    invoke-virtual {v0, v10}, Landroid/view/View;->setVisibility(I)V

    .line 347
    .line 348
    .line 349
    :cond_27
    and-long v10, v2, v24

    .line 350
    .line 351
    cmp-long v0, v10, v4

    .line 352
    .line 353
    if-eqz v0, :cond_28

    .line 354
    .line 355
    iget-object v0, v1, Lq8/E1;->a0:Landroid/view/View;

    .line 356
    .line 357
    check-cast v0, Lcom/apple/android/music/common/views/CustomTextView;

    .line 358
    .line 359
    invoke-static {v0, v14}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 360
    .line 361
    .line 362
    :cond_28
    const-wide/16 v10, 0x20

    .line 363
    .line 364
    and-long/2addr v10, v2

    .line 365
    cmp-long v0, v10, v4

    .line 366
    .line 367
    if-eqz v0, :cond_29

    .line 368
    .line 369
    iget-object v0, v1, Lq8/o2;->c0:Landroid/widget/LinearLayout;

    .line 370
    .line 371
    iget-object v6, v1, Lq8/o2;->e0:LU8/b;

    .line 372
    .line 373
    invoke-virtual {v0, v6}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 374
    .line 375
    .line 376
    :cond_29
    and-long/2addr v2, v7

    .line 377
    cmp-long v0, v2, v4

    .line 378
    .line 379
    if-eqz v0, :cond_2a

    .line 380
    .line 381
    iget-object v0, v1, Lq8/o2;->d0:Landroid/widget/ImageView;

    .line 382
    .line 383
    invoke-virtual {v0, v9}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 384
    .line 385
    .line 386
    :cond_2a
    return-void

    .line 387
    :catchall_0
    move-exception v0

    .line 388
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 389
    throw v0
.end method

.method public final v()Z
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-wide v0, p0, Lq8/o2;->f0:J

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
    iput-wide v0, p0, Lq8/o2;->f0:J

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
