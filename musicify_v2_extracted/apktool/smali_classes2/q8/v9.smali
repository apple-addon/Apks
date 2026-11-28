.class public final Lq8/v9;
.super Lq8/u9;
.source "MusicApp"


# instance fields
.field public d0:J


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
    const/16 v0, 0x63

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-ne v0, p1, :cond_0

    .line 5
    .line 6
    check-cast p2, Ljava/lang/CharSequence;

    .line 7
    .line 8
    invoke-virtual {p0, p2}, Lq8/v9;->o0(Ljava/lang/CharSequence;)V

    .line 9
    .line 10
    .line 11
    return v1

    .line 12
    :cond_0
    const/16 v0, 0x6f

    .line 13
    .line 14
    if-ne v0, p1, :cond_1

    .line 15
    .line 16
    check-cast p2, Landroid/graphics/drawable/Drawable;

    .line 17
    .line 18
    invoke-virtual {p0, p2}, Lq8/v9;->q0(Landroid/graphics/drawable/Drawable;)V

    .line 19
    .line 20
    .line 21
    return v1

    .line 22
    :cond_1
    const/16 v0, 0x6e

    .line 23
    .line 24
    if-ne v0, p1, :cond_2

    .line 25
    .line 26
    check-cast p2, Ljava/lang/CharSequence;

    .line 27
    .line 28
    invoke-virtual {p0, p2}, Lq8/v9;->p0(Ljava/lang/CharSequence;)V

    .line 29
    .line 30
    .line 31
    return v1

    .line 32
    :cond_2
    const/4 p0, 0x0

    .line 33
    return p0
.end method

.method public final l()V
    .locals 23

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v2, v1, Lq8/v9;->d0:J

    .line 5
    .line 6
    const-wide/16 v4, 0x0

    .line 7
    .line 8
    iput-wide v4, v1, Lq8/v9;->d0:J

    .line 9
    .line 10
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    iget-object v0, v1, Lq8/u9;->a0:Ljava/lang/CharSequence;

    .line 12
    .line 13
    iget-object v6, v1, Lq8/u9;->c0:Landroid/graphics/drawable/Drawable;

    .line 14
    .line 15
    iget-object v7, v1, Lq8/u9;->b0:Ljava/lang/CharSequence;

    .line 16
    .line 17
    const-wide/16 v8, 0x9

    .line 18
    .line 19
    and-long v10, v2, v8

    .line 20
    .line 21
    cmp-long v10, v10, v4

    .line 22
    .line 23
    const/16 v11, 0x8

    .line 24
    .line 25
    const/4 v12, 0x0

    .line 26
    const/4 v13, 0x0

    .line 27
    if-eqz v10, :cond_2

    .line 28
    .line 29
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 30
    .line 31
    .line 32
    move-result v14

    .line 33
    iget-object v15, v1, Lq8/u9;->Z:Lcom/apple/android/music/common/views/CustomTextView;

    .line 34
    .line 35
    invoke-static {v15}, LB2/f;->a(Landroid/widget/TextView;)Lv2/b$a;

    .line 36
    .line 37
    .line 38
    move-result-object v15

    .line 39
    invoke-static {v0, v15}, Lv2/b;->a(Ljava/lang/CharSequence;Lv2/b$a;)Lv2/b$b;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    if-eqz v10, :cond_1

    .line 44
    .line 45
    if-eqz v14, :cond_0

    .line 46
    .line 47
    const-wide/16 v15, 0x20

    .line 48
    .line 49
    :goto_0
    or-long/2addr v2, v15

    .line 50
    goto :goto_1

    .line 51
    :cond_0
    const-wide/16 v15, 0x10

    .line 52
    .line 53
    goto :goto_0

    .line 54
    :cond_1
    :goto_1
    if-eqz v14, :cond_3

    .line 55
    .line 56
    move v10, v11

    .line 57
    goto :goto_2

    .line 58
    :cond_2
    move-object v0, v12

    .line 59
    :cond_3
    move v10, v13

    .line 60
    :goto_2
    const-wide/16 v14, 0xe

    .line 61
    .line 62
    and-long v16, v2, v14

    .line 63
    .line 64
    cmp-long v16, v16, v4

    .line 65
    .line 66
    const-wide/16 v17, 0x400

    .line 67
    .line 68
    const-wide/16 v19, 0xc

    .line 69
    .line 70
    if-eqz v16, :cond_a

    .line 71
    .line 72
    invoke-static {v7}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 73
    .line 74
    .line 75
    move-result v16

    .line 76
    and-long v21, v2, v19

    .line 77
    .line 78
    cmp-long v21, v21, v4

    .line 79
    .line 80
    if-eqz v21, :cond_5

    .line 81
    .line 82
    if-eqz v16, :cond_4

    .line 83
    .line 84
    const-wide/16 v21, 0x200

    .line 85
    .line 86
    :goto_3
    or-long v2, v2, v21

    .line 87
    .line 88
    goto :goto_4

    .line 89
    :cond_4
    const-wide/16 v21, 0x100

    .line 90
    .line 91
    goto :goto_3

    .line 92
    :cond_5
    :goto_4
    and-long v21, v2, v14

    .line 93
    .line 94
    cmp-long v21, v21, v4

    .line 95
    .line 96
    if-eqz v21, :cond_7

    .line 97
    .line 98
    if-eqz v16, :cond_6

    .line 99
    .line 100
    const-wide/16 v21, 0x800

    .line 101
    .line 102
    or-long v2, v2, v21

    .line 103
    .line 104
    goto :goto_5

    .line 105
    :cond_6
    or-long v2, v2, v17

    .line 106
    .line 107
    :cond_7
    :goto_5
    and-long v21, v2, v19

    .line 108
    .line 109
    cmp-long v21, v21, v4

    .line 110
    .line 111
    if-eqz v21, :cond_8

    .line 112
    .line 113
    if-eqz v16, :cond_8

    .line 114
    .line 115
    move/from16 v22, v11

    .line 116
    .line 117
    goto :goto_6

    .line 118
    :cond_8
    move/from16 v22, v13

    .line 119
    .line 120
    :goto_6
    if-eqz v21, :cond_9

    .line 121
    .line 122
    iget-object v12, v1, Lq8/u9;->Y:Lcom/apple/android/music/common/views/CustomTextView;

    .line 123
    .line 124
    invoke-static {v12}, LB2/f;->a(Landroid/widget/TextView;)Lv2/b$a;

    .line 125
    .line 126
    .line 127
    move-result-object v12

    .line 128
    invoke-static {v7, v12}, Lv2/b;->a(Ljava/lang/CharSequence;Lv2/b$a;)Lv2/b$b;

    .line 129
    .line 130
    .line 131
    move-result-object v12

    .line 132
    :cond_9
    move/from16 v7, v22

    .line 133
    .line 134
    goto :goto_7

    .line 135
    :cond_a
    move v7, v13

    .line 136
    move/from16 v16, v7

    .line 137
    .line 138
    :goto_7
    and-long v17, v2, v17

    .line 139
    .line 140
    cmp-long v17, v17, v4

    .line 141
    .line 142
    const/16 v18, 0x1

    .line 143
    .line 144
    if-eqz v17, :cond_b

    .line 145
    .line 146
    if-nez v6, :cond_b

    .line 147
    .line 148
    move/from16 v17, v18

    .line 149
    .line 150
    goto :goto_8

    .line 151
    :cond_b
    move/from16 v17, v13

    .line 152
    .line 153
    :goto_8
    and-long v21, v2, v14

    .line 154
    .line 155
    cmp-long v21, v21, v4

    .line 156
    .line 157
    if-eqz v21, :cond_10

    .line 158
    .line 159
    if-eqz v16, :cond_c

    .line 160
    .line 161
    goto :goto_9

    .line 162
    :cond_c
    move/from16 v18, v17

    .line 163
    .line 164
    :goto_9
    if-eqz v21, :cond_e

    .line 165
    .line 166
    if-eqz v18, :cond_d

    .line 167
    .line 168
    const-wide/16 v16, 0x80

    .line 169
    .line 170
    :goto_a
    or-long v2, v2, v16

    .line 171
    .line 172
    goto :goto_b

    .line 173
    :cond_d
    const-wide/16 v16, 0x40

    .line 174
    .line 175
    goto :goto_a

    .line 176
    :cond_e
    :goto_b
    if-eqz v18, :cond_f

    .line 177
    .line 178
    goto :goto_c

    .line 179
    :cond_f
    move v11, v13

    .line 180
    :goto_c
    move v13, v11

    .line 181
    :cond_10
    const-wide/16 v16, 0xa

    .line 182
    .line 183
    and-long v16, v2, v16

    .line 184
    .line 185
    cmp-long v11, v16, v4

    .line 186
    .line 187
    if-eqz v11, :cond_11

    .line 188
    .line 189
    iget-object v11, v1, Lq8/u9;->X:Landroid/widget/ImageView;

    .line 190
    .line 191
    invoke-virtual {v11, v6}, Landroid/widget/ImageView;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 192
    .line 193
    .line 194
    :cond_11
    and-long/2addr v14, v2

    .line 195
    cmp-long v6, v14, v4

    .line 196
    .line 197
    if-eqz v6, :cond_12

    .line 198
    .line 199
    iget-object v6, v1, Lq8/u9;->X:Landroid/widget/ImageView;

    .line 200
    .line 201
    invoke-virtual {v6, v13}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 202
    .line 203
    .line 204
    :cond_12
    and-long v13, v2, v19

    .line 205
    .line 206
    cmp-long v6, v13, v4

    .line 207
    .line 208
    if-eqz v6, :cond_13

    .line 209
    .line 210
    iget-object v6, v1, Lq8/u9;->Y:Lcom/apple/android/music/common/views/CustomTextView;

    .line 211
    .line 212
    invoke-virtual {v6, v7}, Landroid/view/View;->setVisibility(I)V

    .line 213
    .line 214
    .line 215
    iget-object v6, v1, Lq8/u9;->Y:Lcom/apple/android/music/common/views/CustomTextView;

    .line 216
    .line 217
    invoke-virtual {v6, v12}, Lq/A;->setTextFuture(Ljava/util/concurrent/Future;)V

    .line 218
    .line 219
    .line 220
    :cond_13
    and-long/2addr v2, v8

    .line 221
    cmp-long v2, v2, v4

    .line 222
    .line 223
    if-eqz v2, :cond_14

    .line 224
    .line 225
    iget-object v2, v1, Lq8/u9;->Z:Lcom/apple/android/music/common/views/CustomTextView;

    .line 226
    .line 227
    invoke-virtual {v2, v10}, Landroid/view/View;->setVisibility(I)V

    .line 228
    .line 229
    .line 230
    iget-object v1, v1, Lq8/u9;->Z:Lcom/apple/android/music/common/views/CustomTextView;

    .line 231
    .line 232
    invoke-virtual {v1, v0}, Lq/A;->setTextFuture(Ljava/util/concurrent/Future;)V

    .line 233
    .line 234
    .line 235
    :cond_14
    return-void

    .line 236
    :catchall_0
    move-exception v0

    .line 237
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 238
    throw v0
.end method

.method public final o0(Ljava/lang/CharSequence;)V
    .locals 4

    .line 1
    iput-object p1, p0, Lq8/u9;->a0:Ljava/lang/CharSequence;

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/v9;->d0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x1

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/v9;->d0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    const/16 p1, 0x63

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

.method public final p0(Ljava/lang/CharSequence;)V
    .locals 4

    .line 1
    iput-object p1, p0, Lq8/u9;->b0:Ljava/lang/CharSequence;

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/v9;->d0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x4

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/v9;->d0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    const/16 p1, 0x6e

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

.method public final q0(Landroid/graphics/drawable/Drawable;)V
    .locals 4

    .line 1
    iput-object p1, p0, Lq8/u9;->c0:Landroid/graphics/drawable/Drawable;

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/v9;->d0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x2

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/v9;->d0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    const/16 p1, 0x6f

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
    iget-wide v0, p0, Lq8/v9;->d0:J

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
    iput-wide v0, p0, Lq8/v9;->d0:J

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
