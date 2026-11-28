.class public final Lq8/Ve;
.super Lq8/Ue;
.source "MusicApp"


# instance fields
.field public m0:J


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
    iput p1, p0, Lq8/Ue;->j0:F

    .line 13
    .line 14
    monitor-enter p0

    .line 15
    :try_start_0
    iget-wide p1, p0, Lq8/Ve;->m0:J

    .line 16
    .line 17
    const-wide/16 v2, 0x1

    .line 18
    .line 19
    or-long/2addr p1, v2

    .line 20
    iput-wide p1, p0, Lq8/Ve;->m0:J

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
    iput-boolean p1, p0, Lq8/Ue;->l0:Z

    .line 44
    .line 45
    monitor-enter p0

    .line 46
    :try_start_2
    iget-wide p1, p0, Lq8/Ve;->m0:J

    .line 47
    .line 48
    const-wide/16 v2, 0x2

    .line 49
    .line 50
    or-long/2addr p1, v2

    .line 51
    iput-wide p1, p0, Lq8/Ve;->m0:J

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
    const/16 v1, 0xbe

    .line 65
    .line 66
    if-ne v1, p1, :cond_2

    .line 67
    .line 68
    check-cast p2, Ljava/lang/String;

    .line 69
    .line 70
    iput-object p2, p0, Lq8/Ue;->c0:Ljava/lang/String;

    .line 71
    .line 72
    monitor-enter p0

    .line 73
    :try_start_4
    iget-wide p1, p0, Lq8/Ve;->m0:J

    .line 74
    .line 75
    const-wide/16 v2, 0x4

    .line 76
    .line 77
    or-long/2addr p1, v2

    .line 78
    iput-wide p1, p0, Lq8/Ve;->m0:J

    .line 79
    .line 80
    monitor-exit p0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 81
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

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
    const/16 v1, 0xdf

    .line 92
    .line 93
    if-ne v1, p1, :cond_3

    .line 94
    .line 95
    check-cast p2, Ljava/lang/Boolean;

    .line 96
    .line 97
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 98
    .line 99
    .line 100
    move-result p1

    .line 101
    iput-boolean p1, p0, Lq8/Ue;->k0:Z

    .line 102
    .line 103
    monitor-enter p0

    .line 104
    :try_start_6
    iget-wide p1, p0, Lq8/Ve;->m0:J

    .line 105
    .line 106
    const-wide/16 v2, 0x8

    .line 107
    .line 108
    or-long/2addr p1, v2

    .line 109
    iput-wide p1, p0, Lq8/Ve;->m0:J

    .line 110
    .line 111
    monitor-exit p0
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_3

    .line 112
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 113
    .line 114
    .line 115
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 116
    .line 117
    .line 118
    return v0

    .line 119
    :catchall_3
    move-exception p1

    .line 120
    :try_start_7
    monitor-exit p0
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_3

    .line 121
    throw p1

    .line 122
    :cond_3
    const/16 v1, 0x44

    .line 123
    .line 124
    if-ne v1, p1, :cond_4

    .line 125
    .line 126
    check-cast p2, Ljava/lang/String;

    .line 127
    .line 128
    iput-object p2, p0, Lq8/Ue;->h0:Ljava/lang/String;

    .line 129
    .line 130
    monitor-enter p0

    .line 131
    :try_start_8
    iget-wide p1, p0, Lq8/Ve;->m0:J

    .line 132
    .line 133
    const-wide/16 v2, 0x10

    .line 134
    .line 135
    or-long/2addr p1, v2

    .line 136
    iput-wide p1, p0, Lq8/Ve;->m0:J

    .line 137
    .line 138
    monitor-exit p0
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_4

    .line 139
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 140
    .line 141
    .line 142
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 143
    .line 144
    .line 145
    return v0

    .line 146
    :catchall_4
    move-exception p1

    .line 147
    :try_start_9
    monitor-exit p0
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_4

    .line 148
    throw p1

    .line 149
    :cond_4
    const/16 v1, 0x143

    .line 150
    .line 151
    if-ne v1, p1, :cond_5

    .line 152
    .line 153
    check-cast p2, Ljava/lang/Integer;

    .line 154
    .line 155
    iput-object p2, p0, Lq8/Ue;->e0:Ljava/lang/Integer;

    .line 156
    .line 157
    monitor-enter p0

    .line 158
    :try_start_a
    iget-wide p1, p0, Lq8/Ve;->m0:J

    .line 159
    .line 160
    const-wide/16 v2, 0x20

    .line 161
    .line 162
    or-long/2addr p1, v2

    .line 163
    iput-wide p1, p0, Lq8/Ve;->m0:J

    .line 164
    .line 165
    monitor-exit p0
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_5

    .line 166
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 167
    .line 168
    .line 169
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 170
    .line 171
    .line 172
    return v0

    .line 173
    :catchall_5
    move-exception p1

    .line 174
    :try_start_b
    monitor-exit p0
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_5

    .line 175
    throw p1

    .line 176
    :cond_5
    const/16 v1, 0x1a

    .line 177
    .line 178
    if-ne v1, p1, :cond_6

    .line 179
    .line 180
    check-cast p2, Ljava/lang/String;

    .line 181
    .line 182
    iput-object p2, p0, Lq8/Ue;->d0:Ljava/lang/String;

    .line 183
    .line 184
    monitor-enter p0

    .line 185
    :try_start_c
    iget-wide p1, p0, Lq8/Ve;->m0:J

    .line 186
    .line 187
    const-wide/16 v2, 0x40

    .line 188
    .line 189
    or-long/2addr p1, v2

    .line 190
    iput-wide p1, p0, Lq8/Ve;->m0:J

    .line 191
    .line 192
    monitor-exit p0
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_6

    .line 193
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 194
    .line 195
    .line 196
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 197
    .line 198
    .line 199
    return v0

    .line 200
    :catchall_6
    move-exception p1

    .line 201
    :try_start_d
    monitor-exit p0
    :try_end_d
    .catchall {:try_start_d .. :try_end_d} :catchall_6

    .line 202
    throw p1

    .line 203
    :cond_6
    const/16 v1, 0x1c

    .line 204
    .line 205
    if-ne v1, p1, :cond_7

    .line 206
    .line 207
    check-cast p2, Lcom/apple/android/music/i0;

    .line 208
    .line 209
    iput-object p2, p0, Lq8/Ue;->f0:Lcom/apple/android/music/i0;

    .line 210
    .line 211
    monitor-enter p0

    .line 212
    :try_start_e
    iget-wide p1, p0, Lq8/Ve;->m0:J

    .line 213
    .line 214
    const-wide/16 v2, 0x80

    .line 215
    .line 216
    or-long/2addr p1, v2

    .line 217
    iput-wide p1, p0, Lq8/Ve;->m0:J

    .line 218
    .line 219
    monitor-exit p0
    :try_end_e
    .catchall {:try_start_e .. :try_end_e} :catchall_7

    .line 220
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 221
    .line 222
    .line 223
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 224
    .line 225
    .line 226
    return v0

    .line 227
    :catchall_7
    move-exception p1

    .line 228
    :try_start_f
    monitor-exit p0
    :try_end_f
    .catchall {:try_start_f .. :try_end_f} :catchall_7

    .line 229
    throw p1

    .line 230
    :cond_7
    const/16 v1, 0x83

    .line 231
    .line 232
    if-ne v1, p1, :cond_8

    .line 233
    .line 234
    check-cast p2, Ljava/lang/Integer;

    .line 235
    .line 236
    iput-object p2, p0, Lq8/Ue;->i0:Ljava/lang/Integer;

    .line 237
    .line 238
    monitor-enter p0

    .line 239
    :try_start_10
    iget-wide p1, p0, Lq8/Ve;->m0:J

    .line 240
    .line 241
    const-wide/16 v2, 0x100

    .line 242
    .line 243
    or-long/2addr p1, v2

    .line 244
    iput-wide p1, p0, Lq8/Ve;->m0:J

    .line 245
    .line 246
    monitor-exit p0
    :try_end_10
    .catchall {:try_start_10 .. :try_end_10} :catchall_8

    .line 247
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 248
    .line 249
    .line 250
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 251
    .line 252
    .line 253
    return v0

    .line 254
    :catchall_8
    move-exception p1

    .line 255
    :try_start_11
    monitor-exit p0
    :try_end_11
    .catchall {:try_start_11 .. :try_end_11} :catchall_8

    .line 256
    throw p1

    .line 257
    :cond_8
    const/16 v1, 0x1b9

    .line 258
    .line 259
    if-ne v1, p1, :cond_9

    .line 260
    .line 261
    check-cast p2, Ljava/lang/String;

    .line 262
    .line 263
    iput-object p2, p0, Lq8/Ue;->g0:Ljava/lang/String;

    .line 264
    .line 265
    monitor-enter p0

    .line 266
    :try_start_12
    iget-wide p1, p0, Lq8/Ve;->m0:J

    .line 267
    .line 268
    const-wide/16 v2, 0x200

    .line 269
    .line 270
    or-long/2addr p1, v2

    .line 271
    iput-wide p1, p0, Lq8/Ve;->m0:J

    .line 272
    .line 273
    monitor-exit p0
    :try_end_12
    .catchall {:try_start_12 .. :try_end_12} :catchall_9

    .line 274
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 275
    .line 276
    .line 277
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 278
    .line 279
    .line 280
    return v0

    .line 281
    :catchall_9
    move-exception p1

    .line 282
    :try_start_13
    monitor-exit p0
    :try_end_13
    .catchall {:try_start_13 .. :try_end_13} :catchall_9

    .line 283
    throw p1

    .line 284
    :cond_9
    const/4 p0, 0x0

    .line 285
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
    iget-wide v2, v1, Lq8/Ve;->m0:J

    .line 5
    .line 6
    const-wide/16 v4, 0x0

    .line 7
    .line 8
    iput-wide v4, v1, Lq8/Ve;->m0:J

    .line 9
    .line 10
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    iget v0, v1, Lq8/Ue;->j0:F

    .line 12
    .line 13
    iget-boolean v6, v1, Lq8/Ue;->l0:Z

    .line 14
    .line 15
    iget-object v9, v1, Lq8/Ue;->c0:Ljava/lang/String;

    .line 16
    .line 17
    iget-boolean v7, v1, Lq8/Ue;->k0:Z

    .line 18
    .line 19
    iget-object v8, v1, Lq8/Ue;->h0:Ljava/lang/String;

    .line 20
    .line 21
    iget-object v15, v1, Lq8/Ue;->e0:Ljava/lang/Integer;

    .line 22
    .line 23
    iget-object v10, v1, Lq8/Ue;->d0:Ljava/lang/String;

    .line 24
    .line 25
    iget-object v14, v1, Lq8/Ue;->f0:Lcom/apple/android/music/i0;

    .line 26
    .line 27
    iget-object v11, v1, Lq8/Ue;->i0:Ljava/lang/Integer;

    .line 28
    .line 29
    iget-object v12, v1, Lq8/Ue;->g0:Ljava/lang/String;

    .line 30
    .line 31
    const-wide/16 v18, 0x401

    .line 32
    .line 33
    and-long v16, v2, v18

    .line 34
    .line 35
    cmp-long v13, v16, v4

    .line 36
    .line 37
    const/16 v16, 0x1

    .line 38
    .line 39
    const/16 v17, 0x0

    .line 40
    .line 41
    if-eqz v13, :cond_4

    .line 42
    .line 43
    const/high16 v20, 0x3f800000    # 1.0f

    .line 44
    .line 45
    cmpl-float v0, v0, v20

    .line 46
    .line 47
    if-lez v0, :cond_0

    .line 48
    .line 49
    move/from16 v0, v16

    .line 50
    .line 51
    goto :goto_0

    .line 52
    :cond_0
    move/from16 v0, v17

    .line 53
    .line 54
    :goto_0
    if-eqz v13, :cond_2

    .line 55
    .line 56
    if-eqz v0, :cond_1

    .line 57
    .line 58
    const-wide/16 v20, 0x1000

    .line 59
    .line 60
    :goto_1
    or-long v2, v2, v20

    .line 61
    .line 62
    goto :goto_2

    .line 63
    :cond_1
    const-wide/16 v20, 0x800

    .line 64
    .line 65
    goto :goto_1

    .line 66
    :cond_2
    :goto_2
    if-eqz v0, :cond_3

    .line 67
    .line 68
    iget-object v0, v1, Lq8/Ue;->Z:Landroid/widget/FrameLayout;

    .line 69
    .line 70
    invoke-virtual {v0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 71
    .line 72
    .line 73
    move-result-object v0

    .line 74
    const v13, 0x7f140bf1

    .line 75
    .line 76
    .line 77
    :goto_3
    invoke-virtual {v0, v13}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object v0

    .line 81
    goto :goto_4

    .line 82
    :cond_3
    iget-object v0, v1, Lq8/Ue;->Z:Landroid/widget/FrameLayout;

    .line 83
    .line 84
    invoke-virtual {v0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 85
    .line 86
    .line 87
    move-result-object v0

    .line 88
    const v13, 0x7f140ac9

    .line 89
    .line 90
    .line 91
    goto :goto_3

    .line 92
    :cond_4
    const/4 v0, 0x0

    .line 93
    :goto_4
    const-wide/16 v20, 0x5a4

    .line 94
    .line 95
    and-long v22, v2, v20

    .line 96
    .line 97
    cmp-long v13, v22, v4

    .line 98
    .line 99
    move-wide/from16 v22, v4

    .line 100
    .line 101
    const-wide/16 v24, 0x480

    .line 102
    .line 103
    if-eqz v13, :cond_b

    .line 104
    .line 105
    and-long v26, v2, v24

    .line 106
    .line 107
    cmp-long v5, v26, v22

    .line 108
    .line 109
    if-eqz v5, :cond_a

    .line 110
    .line 111
    sget-object v13, Lcom/apple/android/music/i0;->CIRCLE:Lcom/apple/android/music/i0;

    .line 112
    .line 113
    if-ne v14, v13, :cond_5

    .line 114
    .line 115
    move/from16 v13, v16

    .line 116
    .line 117
    goto :goto_5

    .line 118
    :cond_5
    move/from16 v13, v17

    .line 119
    .line 120
    :goto_5
    if-eqz v5, :cond_7

    .line 121
    .line 122
    if-eqz v13, :cond_6

    .line 123
    .line 124
    const-wide/32 v26, 0x150000

    .line 125
    .line 126
    .line 127
    :goto_6
    or-long v2, v2, v26

    .line 128
    .line 129
    goto :goto_7

    .line 130
    :cond_6
    const-wide/32 v26, 0xa8000

    .line 131
    .line 132
    .line 133
    goto :goto_6

    .line 134
    :cond_7
    :goto_7
    if-eqz v13, :cond_8

    .line 135
    .line 136
    const/16 v5, 0x11

    .line 137
    .line 138
    goto :goto_8

    .line 139
    :cond_8
    const v5, 0x800003

    .line 140
    .line 141
    .line 142
    :goto_8
    if-eqz v13, :cond_9

    .line 143
    .line 144
    const/16 v26, 0x4

    .line 145
    .line 146
    goto :goto_9

    .line 147
    :cond_9
    const/16 v26, 0x5

    .line 148
    .line 149
    goto :goto_9

    .line 150
    :cond_a
    move/from16 v5, v17

    .line 151
    .line 152
    move v13, v5

    .line 153
    move/from16 v26, v13

    .line 154
    .line 155
    :goto_9
    invoke-static {v11}, Landroidx/databinding/ViewDataBinding;->e0(Ljava/lang/Integer;)I

    .line 156
    .line 157
    .line 158
    move-result v11

    .line 159
    move/from16 v28, v26

    .line 160
    .line 161
    goto :goto_a

    .line 162
    :cond_b
    move/from16 v5, v17

    .line 163
    .line 164
    move v11, v5

    .line 165
    move v13, v11

    .line 166
    move/from16 v28, v13

    .line 167
    .line 168
    :goto_a
    const-wide/16 v26, 0x410

    .line 169
    .line 170
    and-long v29, v2, v26

    .line 171
    .line 172
    cmp-long v29, v29, v22

    .line 173
    .line 174
    if-eqz v29, :cond_10

    .line 175
    .line 176
    if-eqz v8, :cond_c

    .line 177
    .line 178
    goto :goto_b

    .line 179
    :cond_c
    move/from16 v16, v17

    .line 180
    .line 181
    :goto_b
    if-eqz v29, :cond_e

    .line 182
    .line 183
    if-eqz v16, :cond_d

    .line 184
    .line 185
    const-wide/16 v29, 0x4000

    .line 186
    .line 187
    :goto_c
    or-long v2, v2, v29

    .line 188
    .line 189
    goto :goto_d

    .line 190
    :cond_d
    const-wide/16 v29, 0x2000

    .line 191
    .line 192
    goto :goto_c

    .line 193
    :cond_e
    :goto_d
    if-eqz v16, :cond_f

    .line 194
    .line 195
    goto :goto_e

    .line 196
    :cond_f
    const/16 v17, 0x8

    .line 197
    .line 198
    :cond_10
    :goto_e
    move/from16 v4, v17

    .line 199
    .line 200
    const-wide/16 v29, 0x440

    .line 201
    .line 202
    and-long v29, v2, v29

    .line 203
    .line 204
    cmp-long v17, v29, v22

    .line 205
    .line 206
    and-long v26, v2, v26

    .line 207
    .line 208
    cmp-long v26, v26, v22

    .line 209
    .line 210
    if-eqz v26, :cond_11

    .line 211
    .line 212
    move-wide/from16 v26, v2

    .line 213
    .line 214
    iget-object v2, v1, Lq8/Ue;->X:Lcom/apple/android/music/common/views/CustomTextView;

    .line 215
    .line 216
    invoke-static {v2, v8}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 217
    .line 218
    .line 219
    iget-object v2, v1, Lq8/Ue;->X:Lcom/apple/android/music/common/views/CustomTextView;

    .line 220
    .line 221
    invoke-virtual {v2, v4}, Landroid/view/View;->setVisibility(I)V

    .line 222
    .line 223
    .line 224
    goto :goto_f

    .line 225
    :cond_11
    move-wide/from16 v26, v2

    .line 226
    .line 227
    :goto_f
    and-long v2, v26, v24

    .line 228
    .line 229
    cmp-long v2, v2, v22

    .line 230
    .line 231
    if-eqz v2, :cond_12

    .line 232
    .line 233
    iget-object v2, v1, Lq8/Ue;->Y:Lcom/apple/android/music/common/CustomImageView;

    .line 234
    .line 235
    invoke-virtual {v2, v13}, Lcom/apple/android/music/common/CustomImageView;->setCircularImage(Z)V

    .line 236
    .line 237
    .line 238
    iget-object v2, v1, Lq8/Ue;->b0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 239
    .line 240
    invoke-virtual {v2, v5}, Landroid/widget/TextView;->setGravity(I)V

    .line 241
    .line 242
    .line 243
    sget v2, Landroidx/databinding/ViewDataBinding;->L:I

    .line 244
    .line 245
    const/16 v3, 0x11

    .line 246
    .line 247
    if-lt v2, v3, :cond_12

    .line 248
    .line 249
    iget-object v2, v1, Lq8/Ue;->b0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 250
    .line 251
    move/from16 v3, v28

    .line 252
    .line 253
    invoke-virtual {v2, v3}, Landroid/view/View;->setTextAlignment(I)V

    .line 254
    .line 255
    .line 256
    :cond_12
    if-eqz v17, :cond_13

    .line 257
    .line 258
    iget-object v2, v1, Lq8/Ue;->Y:Lcom/apple/android/music/common/CustomImageView;

    .line 259
    .line 260
    invoke-virtual {v2, v10}, Lcom/apple/android/music/common/CustomImageView;->setBackgroundColor(Ljava/lang/String;)V

    .line 261
    .line 262
    .line 263
    :cond_13
    and-long v2, v26, v20

    .line 264
    .line 265
    cmp-long v2, v2, v22

    .line 266
    .line 267
    if-eqz v2, :cond_14

    .line 268
    .line 269
    iget-object v2, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 270
    .line 271
    check-cast v2, Lq8/w0;

    .line 272
    .line 273
    iget-object v8, v1, Lq8/Ue;->Y:Lcom/apple/android/music/common/CustomImageView;

    .line 274
    .line 275
    move-object v3, v12

    .line 276
    const/4 v12, 0x0

    .line 277
    const/4 v13, 0x0

    .line 278
    const/4 v10, 0x0

    .line 279
    move/from16 v16, v11

    .line 280
    .line 281
    const/4 v11, 0x0

    .line 282
    const/16 v17, 0x0

    .line 283
    .line 284
    move/from16 v31, v7

    .line 285
    .line 286
    move-object v7, v2

    .line 287
    move/from16 v2, v31

    .line 288
    .line 289
    invoke-static/range {v7 .. v17}, Lq8/G0;->n(Lq8/w0;Landroid/view/View;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;ZLj7/a;Lcom/apple/android/music/i0;Ljava/lang/Integer;IZ)V

    .line 290
    .line 291
    .line 292
    goto :goto_10

    .line 293
    :cond_14
    move v2, v7

    .line 294
    move-object v3, v12

    .line 295
    :goto_10
    and-long v4, v26, v18

    .line 296
    .line 297
    cmp-long v4, v4, v22

    .line 298
    .line 299
    if-eqz v4, :cond_15

    .line 300
    .line 301
    iget-object v4, v1, Lq8/Ue;->Z:Landroid/widget/FrameLayout;

    .line 302
    .line 303
    invoke-static {v4, v0}, Lq8/G0;->a(Landroid/view/View;Ljava/lang/String;)V

    .line 304
    .line 305
    .line 306
    :cond_15
    const-wide/16 v4, 0x600

    .line 307
    .line 308
    and-long v4, v26, v4

    .line 309
    .line 310
    cmp-long v0, v4, v22

    .line 311
    .line 312
    if-eqz v0, :cond_16

    .line 313
    .line 314
    iget-object v0, v1, Lq8/Ue;->b0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 315
    .line 316
    invoke-static {v0, v3}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 317
    .line 318
    .line 319
    :cond_16
    const-wide/16 v4, 0x60a

    .line 320
    .line 321
    and-long v4, v26, v4

    .line 322
    .line 323
    cmp-long v0, v4, v22

    .line 324
    .line 325
    if-eqz v0, :cond_17

    .line 326
    .line 327
    iget-object v0, v1, Lq8/Ue;->b0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 328
    .line 329
    invoke-static {v0, v2, v6, v3}, Lq8/T1;->a(Lcom/apple/android/music/common/views/CustomTextView;ZZLjava/lang/CharSequence;)V

    .line 330
    .line 331
    .line 332
    :cond_17
    return-void

    .line 333
    :catchall_0
    move-exception v0

    .line 334
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 335
    throw v0
.end method

.method public final v()Z
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-wide v0, p0, Lq8/Ve;->m0:J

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
    const-wide/16 v0, 0x400

    .line 3
    .line 4
    :try_start_0
    iput-wide v0, p0, Lq8/Ve;->m0:J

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
