.class public final Lq8/d4;
.super Lq8/c4;
.source "MusicApp"


# instance fields
.field public final i0:Lcom/apple/android/music/common/CustomImageView;

.field public final j0:Landroid/widget/Space;

.field public k0:J


# direct methods
.method public constructor <init>(Landroidx/databinding/f;Landroid/view/View;)V
    .locals 9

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
    const/4 v2, 0x4

    .line 8
    aget-object v2, v0, v2

    .line 9
    .line 10
    move-object v6, v2

    .line 11
    check-cast v6, Lcom/apple/android/music/common/views/CustomTextView;

    .line 12
    .line 13
    const/4 v2, 0x5

    .line 14
    aget-object v2, v0, v2

    .line 15
    .line 16
    move-object v7, v2

    .line 17
    check-cast v7, Lcom/apple/android/music/common/views/CustomTextView;

    .line 18
    .line 19
    const/4 v2, 0x2

    .line 20
    aget-object v2, v0, v2

    .line 21
    .line 22
    move-object v8, v2

    .line 23
    check-cast v8, Lcom/apple/android/music/common/views/CustomTextView;

    .line 24
    .line 25
    move-object v3, p0

    .line 26
    move-object v4, p1

    .line 27
    move-object v5, p2

    .line 28
    invoke-direct/range {v3 .. v8}, Lq8/c4;-><init>(Landroidx/databinding/f;Landroid/view/View;Lcom/apple/android/music/common/views/CustomTextView;Lcom/apple/android/music/common/views/CustomTextView;Lcom/apple/android/music/common/views/CustomTextView;)V

    .line 29
    .line 30
    .line 31
    const-wide/16 p0, -0x1

    .line 32
    .line 33
    iput-wide p0, v3, Lq8/d4;->k0:J

    .line 34
    .line 35
    iget-object p0, v3, Lq8/c4;->X:Lcom/apple/android/music/common/views/CustomTextView;

    .line 36
    .line 37
    invoke-virtual {p0, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 38
    .line 39
    .line 40
    iget-object p0, v3, Lq8/c4;->Y:Lcom/apple/android/music/common/views/CustomTextView;

    .line 41
    .line 42
    invoke-virtual {p0, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 43
    .line 44
    .line 45
    const/4 p0, 0x0

    .line 46
    aget-object p0, v0, p0

    .line 47
    .line 48
    check-cast p0, Landroid/widget/LinearLayout;

    .line 49
    .line 50
    invoke-virtual {p0, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    const/4 p0, 0x1

    .line 54
    aget-object p0, v0, p0

    .line 55
    .line 56
    check-cast p0, Lcom/apple/android/music/common/CustomImageView;

    .line 57
    .line 58
    iput-object p0, v3, Lq8/d4;->i0:Lcom/apple/android/music/common/CustomImageView;

    .line 59
    .line 60
    invoke-virtual {p0, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 61
    .line 62
    .line 63
    const/4 p0, 0x3

    .line 64
    aget-object p0, v0, p0

    .line 65
    .line 66
    check-cast p0, Landroid/widget/Space;

    .line 67
    .line 68
    iput-object p0, v3, Lq8/d4;->j0:Landroid/widget/Space;

    .line 69
    .line 70
    invoke-virtual {p0, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 71
    .line 72
    .line 73
    iget-object p0, v3, Lq8/c4;->Z:Lcom/apple/android/music/common/views/CustomTextView;

    .line 74
    .line 75
    invoke-virtual {p0, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 76
    .line 77
    .line 78
    const p0, 0x7f0a02dc

    .line 79
    .line 80
    .line 81
    invoke-virtual {v5, p0, v3}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 82
    .line 83
    .line 84
    invoke-virtual {v3}, Lq8/d4;->x()V

    .line 85
    .line 86
    .line 87
    return-void
.end method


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
    const/16 v1, 0xba

    .line 3
    .line 4
    if-ne v1, p1, :cond_0

    .line 5
    .line 6
    check-cast p2, Ljava/lang/Float;

    .line 7
    .line 8
    invoke-virtual {p2}, Ljava/lang/Float;->floatValue()F

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    iput p1, p0, Lq8/c4;->f0:F

    .line 13
    .line 14
    monitor-enter p0

    .line 15
    :try_start_0
    iget-wide p1, p0, Lq8/d4;->k0:J

    .line 16
    .line 17
    const-wide/16 v2, 0x1

    .line 18
    .line 19
    or-long/2addr p1, v2

    .line 20
    iput-wide p1, p0, Lq8/d4;->k0:J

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
    const/16 v1, 0xe0

    .line 34
    .line 35
    if-ne v1, p1, :cond_1

    .line 36
    .line 37
    check-cast p2, Ljava/lang/Boolean;

    .line 38
    .line 39
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 40
    .line 41
    .line 42
    move-result p1

    .line 43
    iput-boolean p1, p0, Lq8/c4;->g0:Z

    .line 44
    .line 45
    monitor-enter p0

    .line 46
    :try_start_2
    iget-wide p1, p0, Lq8/d4;->k0:J

    .line 47
    .line 48
    const-wide/16 v2, 0x2

    .line 49
    .line 50
    or-long/2addr p1, v2

    .line 51
    iput-wide p1, p0, Lq8/d4;->k0:J

    .line 52
    .line 53
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 54
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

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
    const/16 v1, 0x150

    .line 65
    .line 66
    if-ne v1, p1, :cond_2

    .line 67
    .line 68
    check-cast p2, Ljava/lang/Integer;

    .line 69
    .line 70
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 71
    .line 72
    .line 73
    return v0

    .line 74
    :cond_2
    const/16 v1, 0xbe

    .line 75
    .line 76
    if-ne v1, p1, :cond_3

    .line 77
    .line 78
    check-cast p2, Ljava/lang/String;

    .line 79
    .line 80
    iput-object p2, p0, Lq8/c4;->e0:Ljava/lang/String;

    .line 81
    .line 82
    monitor-enter p0

    .line 83
    :try_start_4
    iget-wide p1, p0, Lq8/d4;->k0:J

    .line 84
    .line 85
    const-wide/16 v2, 0x8

    .line 86
    .line 87
    or-long/2addr p1, v2

    .line 88
    iput-wide p1, p0, Lq8/d4;->k0:J

    .line 89
    .line 90
    monitor-exit p0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 91
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 92
    .line 93
    .line 94
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 95
    .line 96
    .line 97
    return v0

    .line 98
    :catchall_2
    move-exception p1

    .line 99
    :try_start_5
    monitor-exit p0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    .line 100
    throw p1

    .line 101
    :cond_3
    const/16 v1, 0xdf

    .line 102
    .line 103
    if-ne v1, p1, :cond_4

    .line 104
    .line 105
    check-cast p2, Ljava/lang/Boolean;

    .line 106
    .line 107
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 108
    .line 109
    .line 110
    move-result p1

    .line 111
    iput-boolean p1, p0, Lq8/c4;->h0:Z

    .line 112
    .line 113
    monitor-enter p0

    .line 114
    :try_start_6
    iget-wide p1, p0, Lq8/d4;->k0:J

    .line 115
    .line 116
    const-wide/16 v2, 0x10

    .line 117
    .line 118
    or-long/2addr p1, v2

    .line 119
    iput-wide p1, p0, Lq8/d4;->k0:J

    .line 120
    .line 121
    monitor-exit p0
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_3

    .line 122
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 123
    .line 124
    .line 125
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 126
    .line 127
    .line 128
    return v0

    .line 129
    :catchall_3
    move-exception p1

    .line 130
    :try_start_7
    monitor-exit p0
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_3

    .line 131
    throw p1

    .line 132
    :cond_4
    const/16 v1, 0x6c

    .line 133
    .line 134
    if-ne v1, p1, :cond_5

    .line 135
    .line 136
    check-cast p2, Ljava/lang/String;

    .line 137
    .line 138
    iput-object p2, p0, Lq8/c4;->c0:Ljava/lang/String;

    .line 139
    .line 140
    monitor-enter p0

    .line 141
    :try_start_8
    iget-wide p1, p0, Lq8/d4;->k0:J

    .line 142
    .line 143
    const-wide/16 v2, 0x20

    .line 144
    .line 145
    or-long/2addr p1, v2

    .line 146
    iput-wide p1, p0, Lq8/d4;->k0:J

    .line 147
    .line 148
    monitor-exit p0
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_4

    .line 149
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 150
    .line 151
    .line 152
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 153
    .line 154
    .line 155
    return v0

    .line 156
    :catchall_4
    move-exception p1

    .line 157
    :try_start_9
    monitor-exit p0
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_4

    .line 158
    throw p1

    .line 159
    :cond_5
    const/16 v1, 0x1a8

    .line 160
    .line 161
    if-ne v1, p1, :cond_6

    .line 162
    .line 163
    check-cast p2, Ljava/lang/String;

    .line 164
    .line 165
    iput-object p2, p0, Lq8/c4;->b0:Ljava/lang/String;

    .line 166
    .line 167
    monitor-enter p0

    .line 168
    :try_start_a
    iget-wide p1, p0, Lq8/d4;->k0:J

    .line 169
    .line 170
    const-wide/16 v2, 0x40

    .line 171
    .line 172
    or-long/2addr p1, v2

    .line 173
    iput-wide p1, p0, Lq8/d4;->k0:J

    .line 174
    .line 175
    monitor-exit p0
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_5

    .line 176
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 177
    .line 178
    .line 179
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 180
    .line 181
    .line 182
    return v0

    .line 183
    :catchall_5
    move-exception p1

    .line 184
    :try_start_b
    monitor-exit p0
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_5

    .line 185
    throw p1

    .line 186
    :cond_6
    const/16 v1, 0x83

    .line 187
    .line 188
    if-ne v1, p1, :cond_7

    .line 189
    .line 190
    check-cast p2, Ljava/lang/Integer;

    .line 191
    .line 192
    iput-object p2, p0, Lq8/c4;->d0:Ljava/lang/Integer;

    .line 193
    .line 194
    monitor-enter p0

    .line 195
    :try_start_c
    iget-wide p1, p0, Lq8/d4;->k0:J

    .line 196
    .line 197
    const-wide/16 v2, 0x80

    .line 198
    .line 199
    or-long/2addr p1, v2

    .line 200
    iput-wide p1, p0, Lq8/d4;->k0:J

    .line 201
    .line 202
    monitor-exit p0
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_6

    .line 203
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 204
    .line 205
    .line 206
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 207
    .line 208
    .line 209
    return v0

    .line 210
    :catchall_6
    move-exception p1

    .line 211
    :try_start_d
    monitor-exit p0
    :try_end_d
    .catchall {:try_start_d .. :try_end_d} :catchall_6

    .line 212
    throw p1

    .line 213
    :cond_7
    const/16 v1, 0x1b9

    .line 214
    .line 215
    if-ne v1, p1, :cond_8

    .line 216
    .line 217
    check-cast p2, Ljava/lang/String;

    .line 218
    .line 219
    iput-object p2, p0, Lq8/c4;->a0:Ljava/lang/String;

    .line 220
    .line 221
    monitor-enter p0

    .line 222
    :try_start_e
    iget-wide p1, p0, Lq8/d4;->k0:J

    .line 223
    .line 224
    const-wide/16 v2, 0x100

    .line 225
    .line 226
    or-long/2addr p1, v2

    .line 227
    iput-wide p1, p0, Lq8/d4;->k0:J

    .line 228
    .line 229
    monitor-exit p0
    :try_end_e
    .catchall {:try_start_e .. :try_end_e} :catchall_7

    .line 230
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 231
    .line 232
    .line 233
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 234
    .line 235
    .line 236
    return v0

    .line 237
    :catchall_7
    move-exception p1

    .line 238
    :try_start_f
    monitor-exit p0
    :try_end_f
    .catchall {:try_start_f .. :try_end_f} :catchall_7

    .line 239
    throw p1

    .line 240
    :cond_8
    const/4 p0, 0x0

    .line 241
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
    iget-wide v2, v1, Lq8/d4;->k0:J

    .line 5
    .line 6
    const-wide/16 v4, 0x0

    .line 7
    .line 8
    iput-wide v4, v1, Lq8/d4;->k0:J

    .line 9
    .line 10
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    iget v0, v1, Lq8/c4;->f0:F

    .line 12
    .line 13
    iget-boolean v6, v1, Lq8/c4;->g0:Z

    .line 14
    .line 15
    iget-object v9, v1, Lq8/c4;->e0:Ljava/lang/String;

    .line 16
    .line 17
    iget-boolean v7, v1, Lq8/c4;->h0:Z

    .line 18
    .line 19
    iget-object v8, v1, Lq8/c4;->c0:Ljava/lang/String;

    .line 20
    .line 21
    iget-object v10, v1, Lq8/c4;->b0:Ljava/lang/String;

    .line 22
    .line 23
    iget-object v11, v1, Lq8/c4;->d0:Ljava/lang/Integer;

    .line 24
    .line 25
    iget-object v12, v1, Lq8/c4;->a0:Ljava/lang/String;

    .line 26
    .line 27
    const-wide/16 v13, 0x288

    .line 28
    .line 29
    and-long v15, v2, v13

    .line 30
    .line 31
    cmp-long v15, v15, v4

    .line 32
    .line 33
    const-wide/16 v18, 0x280

    .line 34
    .line 35
    const/16 v16, 0x0

    .line 36
    .line 37
    const/16 v17, 0x1

    .line 38
    .line 39
    const/16 v20, 0x0

    .line 40
    .line 41
    if-eqz v15, :cond_9

    .line 42
    .line 43
    invoke-static {v11}, Landroidx/databinding/ViewDataBinding;->e0(Ljava/lang/Integer;)I

    .line 44
    .line 45
    .line 46
    move-result v11

    .line 47
    and-long v21, v2, v18

    .line 48
    .line 49
    cmp-long v15, v21, v4

    .line 50
    .line 51
    move-wide/from16 v21, v4

    .line 52
    .line 53
    if-eqz v15, :cond_4

    .line 54
    .line 55
    const/4 v4, 0x3

    .line 56
    if-ne v11, v4, :cond_0

    .line 57
    .line 58
    move/from16 v4, v17

    .line 59
    .line 60
    goto :goto_0

    .line 61
    :cond_0
    move/from16 v4, v20

    .line 62
    .line 63
    :goto_0
    if-eqz v15, :cond_2

    .line 64
    .line 65
    if-eqz v4, :cond_1

    .line 66
    .line 67
    const-wide/32 v23, 0x20000

    .line 68
    .line 69
    .line 70
    :goto_1
    or-long v2, v2, v23

    .line 71
    .line 72
    goto :goto_2

    .line 73
    :cond_1
    const-wide/32 v23, 0x10000

    .line 74
    .line 75
    .line 76
    goto :goto_1

    .line 77
    :cond_2
    :goto_2
    if-eqz v4, :cond_3

    .line 78
    .line 79
    const/4 v4, 0x2

    .line 80
    goto :goto_3

    .line 81
    :cond_3
    move/from16 v4, v17

    .line 82
    .line 83
    goto :goto_3

    .line 84
    :cond_4
    move/from16 v4, v20

    .line 85
    .line 86
    :goto_3
    const/4 v5, 0x6

    .line 87
    if-ne v11, v5, :cond_5

    .line 88
    .line 89
    move/from16 v5, v17

    .line 90
    .line 91
    goto :goto_4

    .line 92
    :cond_5
    move/from16 v5, v20

    .line 93
    .line 94
    :goto_4
    and-long v23, v2, v13

    .line 95
    .line 96
    cmp-long v11, v23, v21

    .line 97
    .line 98
    if-eqz v11, :cond_7

    .line 99
    .line 100
    if-eqz v5, :cond_6

    .line 101
    .line 102
    const-wide/16 v23, 0x2000

    .line 103
    .line 104
    :goto_5
    or-long v2, v2, v23

    .line 105
    .line 106
    goto :goto_6

    .line 107
    :cond_6
    const-wide/16 v23, 0x1000

    .line 108
    .line 109
    goto :goto_5

    .line 110
    :cond_7
    :goto_6
    if-eqz v5, :cond_8

    .line 111
    .line 112
    sget-object v5, Lcom/apple/android/music/i0;->CIRCLE:Lcom/apple/android/music/i0;

    .line 113
    .line 114
    goto :goto_7

    .line 115
    :cond_8
    sget-object v5, Lcom/apple/android/music/i0;->SQUARE:Lcom/apple/android/music/i0;

    .line 116
    .line 117
    goto :goto_7

    .line 118
    :cond_9
    move-wide/from16 v21, v4

    .line 119
    .line 120
    move-object/from16 v5, v16

    .line 121
    .line 122
    move/from16 v4, v20

    .line 123
    .line 124
    :goto_7
    const-wide/16 v23, 0x220

    .line 125
    .line 126
    and-long v25, v2, v23

    .line 127
    .line 128
    cmp-long v11, v25, v21

    .line 129
    .line 130
    const/16 v15, 0x8

    .line 131
    .line 132
    if-eqz v11, :cond_e

    .line 133
    .line 134
    if-nez v8, :cond_a

    .line 135
    .line 136
    move/from16 v25, v17

    .line 137
    .line 138
    goto :goto_8

    .line 139
    :cond_a
    move/from16 v25, v20

    .line 140
    .line 141
    :goto_8
    if-eqz v11, :cond_c

    .line 142
    .line 143
    if-eqz v25, :cond_b

    .line 144
    .line 145
    const-wide/32 v26, 0x88000

    .line 146
    .line 147
    .line 148
    :goto_9
    or-long v2, v2, v26

    .line 149
    .line 150
    goto :goto_a

    .line 151
    :cond_b
    const-wide/32 v26, 0x44000

    .line 152
    .line 153
    .line 154
    goto :goto_9

    .line 155
    :cond_c
    :goto_a
    if-eqz v25, :cond_d

    .line 156
    .line 157
    move v11, v15

    .line 158
    goto :goto_b

    .line 159
    :cond_d
    move/from16 v11, v20

    .line 160
    .line 161
    goto :goto_b

    .line 162
    :cond_e
    move/from16 v11, v20

    .line 163
    .line 164
    move/from16 v25, v11

    .line 165
    .line 166
    :goto_b
    const-wide/16 v26, 0x240

    .line 167
    .line 168
    and-long v28, v2, v26

    .line 169
    .line 170
    cmp-long v28, v28, v21

    .line 171
    .line 172
    if-eqz v28, :cond_12

    .line 173
    .line 174
    if-nez v10, :cond_f

    .line 175
    .line 176
    goto :goto_c

    .line 177
    :cond_f
    move/from16 v17, v20

    .line 178
    .line 179
    :goto_c
    if-eqz v28, :cond_11

    .line 180
    .line 181
    if-eqz v17, :cond_10

    .line 182
    .line 183
    const-wide/16 v28, 0x800

    .line 184
    .line 185
    :goto_d
    or-long v2, v2, v28

    .line 186
    .line 187
    goto :goto_e

    .line 188
    :cond_10
    const-wide/16 v28, 0x400

    .line 189
    .line 190
    goto :goto_d

    .line 191
    :cond_11
    :goto_e
    if-eqz v17, :cond_12

    .line 192
    .line 193
    move/from16 v20, v15

    .line 194
    .line 195
    :cond_12
    move/from16 v15, v20

    .line 196
    .line 197
    and-long v23, v2, v23

    .line 198
    .line 199
    cmp-long v17, v23, v21

    .line 200
    .line 201
    if-eqz v17, :cond_14

    .line 202
    .line 203
    if-eqz v25, :cond_13

    .line 204
    .line 205
    const-string v8, ""

    .line 206
    .line 207
    :cond_13
    invoke-static {v8}, Landroid/text/Html;->fromHtml(Ljava/lang/String;)Landroid/text/Spanned;

    .line 208
    .line 209
    .line 210
    move-result-object v16

    .line 211
    :cond_14
    move-object/from16 v8, v16

    .line 212
    .line 213
    and-long v23, v2, v26

    .line 214
    .line 215
    cmp-long v16, v23, v21

    .line 216
    .line 217
    move-wide/from16 v23, v13

    .line 218
    .line 219
    if-eqz v16, :cond_15

    .line 220
    .line 221
    iget-object v13, v1, Lq8/c4;->X:Lcom/apple/android/music/common/views/CustomTextView;

    .line 222
    .line 223
    invoke-static {v13, v10}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 224
    .line 225
    .line 226
    iget-object v10, v1, Lq8/c4;->X:Lcom/apple/android/music/common/views/CustomTextView;

    .line 227
    .line 228
    invoke-virtual {v10, v15}, Landroid/view/View;->setVisibility(I)V

    .line 229
    .line 230
    .line 231
    iget-object v10, v1, Lq8/d4;->j0:Landroid/widget/Space;

    .line 232
    .line 233
    invoke-virtual {v10, v15}, Landroid/view/View;->setVisibility(I)V

    .line 234
    .line 235
    .line 236
    :cond_15
    if-eqz v17, :cond_16

    .line 237
    .line 238
    iget-object v10, v1, Lq8/c4;->Y:Lcom/apple/android/music/common/views/CustomTextView;

    .line 239
    .line 240
    invoke-static {v10, v8}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 241
    .line 242
    .line 243
    iget-object v8, v1, Lq8/c4;->Y:Lcom/apple/android/music/common/views/CustomTextView;

    .line 244
    .line 245
    invoke-virtual {v8, v11}, Landroid/view/View;->setVisibility(I)V

    .line 246
    .line 247
    .line 248
    :cond_16
    const-wide/16 v10, 0x201

    .line 249
    .line 250
    and-long/2addr v10, v2

    .line 251
    cmp-long v8, v10, v21

    .line 252
    .line 253
    if-eqz v8, :cond_17

    .line 254
    .line 255
    iget-object v8, v1, Lq8/d4;->i0:Lcom/apple/android/music/common/CustomImageView;

    .line 256
    .line 257
    invoke-virtual {v8, v0}, Lcom/apple/android/music/common/CustomImageView;->setAspectRatio(F)V

    .line 258
    .line 259
    .line 260
    :cond_17
    and-long v10, v2, v23

    .line 261
    .line 262
    cmp-long v0, v10, v21

    .line 263
    .line 264
    if-eqz v0, :cond_18

    .line 265
    .line 266
    iget-object v0, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 267
    .line 268
    check-cast v0, Lq8/w0;

    .line 269
    .line 270
    iget-object v8, v1, Lq8/d4;->i0:Lcom/apple/android/music/common/CustomImageView;

    .line 271
    .line 272
    const/4 v13, 0x0

    .line 273
    const/4 v15, 0x0

    .line 274
    const/4 v10, 0x0

    .line 275
    const/4 v11, 0x0

    .line 276
    move-object v14, v12

    .line 277
    const/4 v12, 0x0

    .line 278
    const/16 v16, 0x0

    .line 279
    .line 280
    const/16 v17, 0x0

    .line 281
    .line 282
    move/from16 v30, v7

    .line 283
    .line 284
    move-object v7, v0

    .line 285
    move/from16 v0, v30

    .line 286
    .line 287
    move-object/from16 v30, v14

    .line 288
    .line 289
    move-object v14, v5

    .line 290
    move-object/from16 v5, v30

    .line 291
    .line 292
    invoke-static/range {v7 .. v17}, Lq8/G0;->n(Lq8/w0;Landroid/view/View;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;ZLj7/a;Lcom/apple/android/music/i0;Ljava/lang/Integer;IZ)V

    .line 293
    .line 294
    .line 295
    goto :goto_f

    .line 296
    :cond_18
    move v0, v7

    .line 297
    move-object v5, v12

    .line 298
    :goto_f
    and-long v7, v2, v18

    .line 299
    .line 300
    cmp-long v7, v7, v21

    .line 301
    .line 302
    if-eqz v7, :cond_19

    .line 303
    .line 304
    iget-object v7, v1, Lq8/c4;->Z:Lcom/apple/android/music/common/views/CustomTextView;

    .line 305
    .line 306
    invoke-virtual {v7, v4}, Landroid/widget/TextView;->setMaxLines(I)V

    .line 307
    .line 308
    .line 309
    :cond_19
    const-wide/16 v7, 0x300

    .line 310
    .line 311
    and-long/2addr v7, v2

    .line 312
    cmp-long v4, v7, v21

    .line 313
    .line 314
    if-eqz v4, :cond_1a

    .line 315
    .line 316
    iget-object v4, v1, Lq8/c4;->Z:Lcom/apple/android/music/common/views/CustomTextView;

    .line 317
    .line 318
    invoke-static {v4, v5}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 319
    .line 320
    .line 321
    :cond_1a
    const-wide/16 v7, 0x312

    .line 322
    .line 323
    and-long/2addr v2, v7

    .line 324
    cmp-long v2, v2, v21

    .line 325
    .line 326
    if-eqz v2, :cond_1b

    .line 327
    .line 328
    iget-object v1, v1, Lq8/c4;->Z:Lcom/apple/android/music/common/views/CustomTextView;

    .line 329
    .line 330
    invoke-static {v1, v0, v6, v5}, Lq8/T1;->a(Lcom/apple/android/music/common/views/CustomTextView;ZZLjava/lang/CharSequence;)V

    .line 331
    .line 332
    .line 333
    :cond_1b
    return-void

    .line 334
    :catchall_0
    move-exception v0

    .line 335
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 336
    throw v0
.end method

.method public final v()Z
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-wide v0, p0, Lq8/d4;->k0:J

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
    const-wide/16 v0, 0x200

    .line 3
    .line 4
    :try_start_0
    iput-wide v0, p0, Lq8/d4;->k0:J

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
