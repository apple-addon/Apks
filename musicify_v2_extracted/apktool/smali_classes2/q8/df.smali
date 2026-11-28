.class public final Lq8/df;
.super Lq8/cf;
.source "MusicApp"


# instance fields
.field public n0:J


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
    iput p1, p0, Lq8/cf;->k0:F

    .line 13
    .line 14
    monitor-enter p0

    .line 15
    :try_start_0
    iget-wide p1, p0, Lq8/df;->n0:J

    .line 16
    .line 17
    const-wide/16 v2, 0x1

    .line 18
    .line 19
    or-long/2addr p1, v2

    .line 20
    iput-wide p1, p0, Lq8/df;->n0:J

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
    const/16 v1, 0x1a

    .line 34
    .line 35
    if-ne v1, p1, :cond_1

    .line 36
    .line 37
    check-cast p2, Ljava/lang/String;

    .line 38
    .line 39
    iput-object p2, p0, Lq8/cf;->e0:Ljava/lang/String;

    .line 40
    .line 41
    monitor-enter p0

    .line 42
    :try_start_2
    iget-wide p1, p0, Lq8/df;->n0:J

    .line 43
    .line 44
    const-wide/16 v2, 0x2

    .line 45
    .line 46
    or-long/2addr p1, v2

    .line 47
    iput-wide p1, p0, Lq8/df;->n0:J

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
    const/16 v1, 0x54

    .line 61
    .line 62
    if-ne v1, p1, :cond_2

    .line 63
    .line 64
    check-cast p2, Ljava/lang/Integer;

    .line 65
    .line 66
    iput-object p2, p0, Lq8/cf;->m0:Ljava/lang/Integer;

    .line 67
    .line 68
    monitor-enter p0

    .line 69
    :try_start_4
    iget-wide p1, p0, Lq8/df;->n0:J

    .line 70
    .line 71
    const-wide/16 v2, 0x4

    .line 72
    .line 73
    or-long/2addr p1, v2

    .line 74
    iput-wide p1, p0, Lq8/df;->n0:J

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
    const/16 v1, 0xbe

    .line 88
    .line 89
    if-ne v1, p1, :cond_3

    .line 90
    .line 91
    check-cast p2, Ljava/lang/String;

    .line 92
    .line 93
    iput-object p2, p0, Lq8/cf;->d0:Ljava/lang/String;

    .line 94
    .line 95
    monitor-enter p0

    .line 96
    :try_start_6
    iget-wide p1, p0, Lq8/df;->n0:J

    .line 97
    .line 98
    const-wide/16 v2, 0x8

    .line 99
    .line 100
    or-long/2addr p1, v2

    .line 101
    iput-wide p1, p0, Lq8/df;->n0:J

    .line 102
    .line 103
    monitor-exit p0
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_3

    .line 104
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 105
    .line 106
    .line 107
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 108
    .line 109
    .line 110
    return v0

    .line 111
    :catchall_3
    move-exception p1

    .line 112
    :try_start_7
    monitor-exit p0
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_3

    .line 113
    throw p1

    .line 114
    :cond_3
    const/16 v1, 0x1a8

    .line 115
    .line 116
    if-ne v1, p1, :cond_4

    .line 117
    .line 118
    check-cast p2, Ljava/lang/String;

    .line 119
    .line 120
    iput-object p2, p0, Lq8/cf;->i0:Ljava/lang/String;

    .line 121
    .line 122
    monitor-enter p0

    .line 123
    :try_start_8
    iget-wide p1, p0, Lq8/df;->n0:J

    .line 124
    .line 125
    const-wide/16 v2, 0x10

    .line 126
    .line 127
    or-long/2addr p1, v2

    .line 128
    iput-wide p1, p0, Lq8/df;->n0:J

    .line 129
    .line 130
    monitor-exit p0
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_4

    .line 131
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 132
    .line 133
    .line 134
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 135
    .line 136
    .line 137
    return v0

    .line 138
    :catchall_4
    move-exception p1

    .line 139
    :try_start_9
    monitor-exit p0
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_4

    .line 140
    throw p1

    .line 141
    :cond_4
    const/16 v1, 0x143

    .line 142
    .line 143
    if-ne v1, p1, :cond_5

    .line 144
    .line 145
    check-cast p2, Ljava/lang/Integer;

    .line 146
    .line 147
    iput-object p2, p0, Lq8/cf;->f0:Ljava/lang/Integer;

    .line 148
    .line 149
    monitor-enter p0

    .line 150
    :try_start_a
    iget-wide p1, p0, Lq8/df;->n0:J

    .line 151
    .line 152
    const-wide/16 v2, 0x20

    .line 153
    .line 154
    or-long/2addr p1, v2

    .line 155
    iput-wide p1, p0, Lq8/df;->n0:J

    .line 156
    .line 157
    monitor-exit p0
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_5

    .line 158
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 159
    .line 160
    .line 161
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 162
    .line 163
    .line 164
    return v0

    .line 165
    :catchall_5
    move-exception p1

    .line 166
    :try_start_b
    monitor-exit p0
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_5

    .line 167
    throw p1

    .line 168
    :cond_5
    const/16 v1, 0x1c

    .line 169
    .line 170
    if-ne v1, p1, :cond_6

    .line 171
    .line 172
    check-cast p2, Lcom/apple/android/music/i0;

    .line 173
    .line 174
    iput-object p2, p0, Lq8/cf;->g0:Lcom/apple/android/music/i0;

    .line 175
    .line 176
    monitor-enter p0

    .line 177
    :try_start_c
    iget-wide p1, p0, Lq8/df;->n0:J

    .line 178
    .line 179
    const-wide/16 v2, 0x40

    .line 180
    .line 181
    or-long/2addr p1, v2

    .line 182
    iput-wide p1, p0, Lq8/df;->n0:J

    .line 183
    .line 184
    monitor-exit p0
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_6

    .line 185
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 186
    .line 187
    .line 188
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 189
    .line 190
    .line 191
    return v0

    .line 192
    :catchall_6
    move-exception p1

    .line 193
    :try_start_d
    monitor-exit p0
    :try_end_d
    .catchall {:try_start_d .. :try_end_d} :catchall_6

    .line 194
    throw p1

    .line 195
    :cond_6
    const/16 v1, 0x83

    .line 196
    .line 197
    if-ne v1, p1, :cond_7

    .line 198
    .line 199
    check-cast p2, Ljava/lang/Integer;

    .line 200
    .line 201
    iput-object p2, p0, Lq8/cf;->j0:Ljava/lang/Integer;

    .line 202
    .line 203
    monitor-enter p0

    .line 204
    :try_start_e
    iget-wide p1, p0, Lq8/df;->n0:J

    .line 205
    .line 206
    const-wide/16 v2, 0x80

    .line 207
    .line 208
    or-long/2addr p1, v2

    .line 209
    iput-wide p1, p0, Lq8/df;->n0:J

    .line 210
    .line 211
    monitor-exit p0
    :try_end_e
    .catchall {:try_start_e .. :try_end_e} :catchall_7

    .line 212
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 213
    .line 214
    .line 215
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 216
    .line 217
    .line 218
    return v0

    .line 219
    :catchall_7
    move-exception p1

    .line 220
    :try_start_f
    monitor-exit p0
    :try_end_f
    .catchall {:try_start_f .. :try_end_f} :catchall_7

    .line 221
    throw p1

    .line 222
    :cond_7
    const/16 v1, 0x1b9

    .line 223
    .line 224
    if-ne v1, p1, :cond_8

    .line 225
    .line 226
    check-cast p2, Ljava/lang/String;

    .line 227
    .line 228
    iput-object p2, p0, Lq8/cf;->h0:Ljava/lang/String;

    .line 229
    .line 230
    monitor-enter p0

    .line 231
    :try_start_10
    iget-wide p1, p0, Lq8/df;->n0:J

    .line 232
    .line 233
    const-wide/16 v2, 0x100

    .line 234
    .line 235
    or-long/2addr p1, v2

    .line 236
    iput-wide p1, p0, Lq8/df;->n0:J

    .line 237
    .line 238
    monitor-exit p0
    :try_end_10
    .catchall {:try_start_10 .. :try_end_10} :catchall_8

    .line 239
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 240
    .line 241
    .line 242
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 243
    .line 244
    .line 245
    return v0

    .line 246
    :catchall_8
    move-exception p1

    .line 247
    :try_start_11
    monitor-exit p0
    :try_end_11
    .catchall {:try_start_11 .. :try_end_11} :catchall_8

    .line 248
    throw p1

    .line 249
    :cond_8
    const/16 v1, 0xd3

    .line 250
    .line 251
    if-ne v1, p1, :cond_9

    .line 252
    .line 253
    check-cast p2, Ljava/lang/Boolean;

    .line 254
    .line 255
    iput-object p2, p0, Lq8/cf;->l0:Ljava/lang/Boolean;

    .line 256
    .line 257
    monitor-enter p0

    .line 258
    :try_start_12
    iget-wide p1, p0, Lq8/df;->n0:J

    .line 259
    .line 260
    const-wide/16 v2, 0x200

    .line 261
    .line 262
    or-long/2addr p1, v2

    .line 263
    iput-wide p1, p0, Lq8/df;->n0:J

    .line 264
    .line 265
    monitor-exit p0
    :try_end_12
    .catchall {:try_start_12 .. :try_end_12} :catchall_9

    .line 266
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 267
    .line 268
    .line 269
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 270
    .line 271
    .line 272
    return v0

    .line 273
    :catchall_9
    move-exception p1

    .line 274
    :try_start_13
    monitor-exit p0
    :try_end_13
    .catchall {:try_start_13 .. :try_end_13} :catchall_9

    .line 275
    throw p1

    .line 276
    :cond_9
    const/4 p0, 0x0

    .line 277
    return p0
.end method

.method public final l()V
    .locals 46

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v2, v1, Lq8/df;->n0:J

    .line 5
    .line 6
    const-wide/16 v4, 0x0

    .line 7
    .line 8
    iput-wide v4, v1, Lq8/df;->n0:J

    .line 9
    .line 10
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    iget v0, v1, Lq8/cf;->k0:F

    .line 12
    .line 13
    iget-object v6, v1, Lq8/cf;->e0:Ljava/lang/String;

    .line 14
    .line 15
    iget-object v7, v1, Lq8/cf;->m0:Ljava/lang/Integer;

    .line 16
    .line 17
    iget-object v10, v1, Lq8/cf;->d0:Ljava/lang/String;

    .line 18
    .line 19
    iget-object v8, v1, Lq8/cf;->i0:Ljava/lang/String;

    .line 20
    .line 21
    iget-object v9, v1, Lq8/cf;->f0:Ljava/lang/Integer;

    .line 22
    .line 23
    iget-object v15, v1, Lq8/cf;->g0:Lcom/apple/android/music/i0;

    .line 24
    .line 25
    iget-object v11, v1, Lq8/cf;->j0:Ljava/lang/Integer;

    .line 26
    .line 27
    iget-object v12, v1, Lq8/cf;->h0:Ljava/lang/String;

    .line 28
    .line 29
    iget-object v13, v1, Lq8/cf;->l0:Ljava/lang/Boolean;

    .line 30
    .line 31
    const-wide/16 v16, 0x401

    .line 32
    .line 33
    and-long v18, v2, v16

    .line 34
    .line 35
    cmp-long v14, v18, v4

    .line 36
    .line 37
    const/16 v18, 0x1

    .line 38
    .line 39
    const/16 v19, 0x0

    .line 40
    .line 41
    const/16 v20, 0x0

    .line 42
    .line 43
    if-eqz v14, :cond_4

    .line 44
    .line 45
    const/high16 v21, 0x3f800000    # 1.0f

    .line 46
    .line 47
    cmpl-float v21, v0, v21

    .line 48
    .line 49
    if-lez v21, :cond_0

    .line 50
    .line 51
    move/from16 v21, v18

    .line 52
    .line 53
    goto :goto_0

    .line 54
    :cond_0
    move/from16 v21, v20

    .line 55
    .line 56
    :goto_0
    if-eqz v14, :cond_2

    .line 57
    .line 58
    if-eqz v21, :cond_1

    .line 59
    .line 60
    const-wide/16 v22, 0x4000

    .line 61
    .line 62
    :goto_1
    or-long v2, v2, v22

    .line 63
    .line 64
    goto :goto_2

    .line 65
    :cond_1
    const-wide/16 v22, 0x2000

    .line 66
    .line 67
    goto :goto_1

    .line 68
    :cond_2
    :goto_2
    if-eqz v21, :cond_3

    .line 69
    .line 70
    iget-object v14, v1, Lq8/cf;->Y:Landroid/widget/FrameLayout;

    .line 71
    .line 72
    invoke-virtual {v14}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 73
    .line 74
    .line 75
    move-result-object v14

    .line 76
    move-wide/from16 v21, v4

    .line 77
    .line 78
    const v4, 0x7f140bf1

    .line 79
    .line 80
    .line 81
    invoke-virtual {v14, v4}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    move-result-object v4

    .line 85
    goto :goto_3

    .line 86
    :cond_3
    move-wide/from16 v21, v4

    .line 87
    .line 88
    iget-object v4, v1, Lq8/cf;->Y:Landroid/widget/FrameLayout;

    .line 89
    .line 90
    invoke-virtual {v4}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 91
    .line 92
    .line 93
    move-result-object v4

    .line 94
    const v5, 0x7f140ac9

    .line 95
    .line 96
    .line 97
    invoke-virtual {v4, v5}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 98
    .line 99
    .line 100
    move-result-object v4

    .line 101
    goto :goto_3

    .line 102
    :cond_4
    move-wide/from16 v21, v4

    .line 103
    .line 104
    move-object/from16 v4, v19

    .line 105
    .line 106
    :goto_3
    const-wide/16 v23, 0x604

    .line 107
    .line 108
    and-long v25, v2, v23

    .line 109
    .line 110
    cmp-long v5, v25, v21

    .line 111
    .line 112
    if-eqz v5, :cond_7

    .line 113
    .line 114
    if-eqz v7, :cond_5

    .line 115
    .line 116
    move/from16 v14, v18

    .line 117
    .line 118
    goto :goto_4

    .line 119
    :cond_5
    move/from16 v14, v20

    .line 120
    .line 121
    :goto_4
    if-eqz v5, :cond_8

    .line 122
    .line 123
    if-eqz v14, :cond_6

    .line 124
    .line 125
    const-wide/16 v25, 0x1000

    .line 126
    .line 127
    :goto_5
    or-long v2, v2, v25

    .line 128
    .line 129
    goto :goto_6

    .line 130
    :cond_6
    const-wide/16 v25, 0x800

    .line 131
    .line 132
    goto :goto_5

    .line 133
    :cond_7
    move/from16 v14, v20

    .line 134
    .line 135
    :cond_8
    :goto_6
    const-wide/16 v25, 0x4e8

    .line 136
    .line 137
    and-long v27, v2, v25

    .line 138
    .line 139
    cmp-long v5, v27, v21

    .line 140
    .line 141
    move-wide/from16 v27, v2

    .line 142
    .line 143
    const-wide/16 v29, 0x440

    .line 144
    .line 145
    if-eqz v5, :cond_e

    .line 146
    .line 147
    and-long v31, v27, v29

    .line 148
    .line 149
    cmp-long v3, v31, v21

    .line 150
    .line 151
    if-eqz v3, :cond_e

    .line 152
    .line 153
    sget-object v5, Lcom/apple/android/music/i0;->CIRCLE:Lcom/apple/android/music/i0;

    .line 154
    .line 155
    if-ne v15, v5, :cond_9

    .line 156
    .line 157
    move/from16 v5, v18

    .line 158
    .line 159
    goto :goto_7

    .line 160
    :cond_9
    move/from16 v5, v20

    .line 161
    .line 162
    :goto_7
    if-eqz v3, :cond_b

    .line 163
    .line 164
    if-eqz v5, :cond_a

    .line 165
    .line 166
    const-wide v31, 0x150000000L

    .line 167
    .line 168
    .line 169
    .line 170
    .line 171
    :goto_8
    or-long v27, v27, v31

    .line 172
    .line 173
    goto :goto_9

    .line 174
    :cond_a
    const-wide v31, 0xa8000000L

    .line 175
    .line 176
    .line 177
    .line 178
    .line 179
    goto :goto_8

    .line 180
    :cond_b
    :goto_9
    if-eqz v5, :cond_c

    .line 181
    .line 182
    const/16 v3, 0x11

    .line 183
    .line 184
    goto :goto_a

    .line 185
    :cond_c
    const v3, 0x800003

    .line 186
    .line 187
    .line 188
    :goto_a
    if-eqz v5, :cond_d

    .line 189
    .line 190
    const/16 v31, 0x4

    .line 191
    .line 192
    goto :goto_b

    .line 193
    :cond_d
    const/16 v31, 0x5

    .line 194
    .line 195
    :goto_b
    move/from16 v33, v31

    .line 196
    .line 197
    goto :goto_c

    .line 198
    :cond_e
    move/from16 v3, v20

    .line 199
    .line 200
    move v5, v3

    .line 201
    move/from16 v33, v5

    .line 202
    .line 203
    :goto_c
    const-wide/16 v31, 0x410

    .line 204
    .line 205
    and-long v34, v27, v31

    .line 206
    .line 207
    cmp-long v34, v34, v21

    .line 208
    .line 209
    if-eqz v34, :cond_15

    .line 210
    .line 211
    if-nez v8, :cond_f

    .line 212
    .line 213
    move/from16 v35, v18

    .line 214
    .line 215
    goto :goto_d

    .line 216
    :cond_f
    move/from16 v35, v20

    .line 217
    .line 218
    :goto_d
    invoke-static {v8}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 219
    .line 220
    .line 221
    move-result v36

    .line 222
    if-eqz v34, :cond_11

    .line 223
    .line 224
    if-eqz v35, :cond_10

    .line 225
    .line 226
    const-wide/32 v37, 0x100000

    .line 227
    .line 228
    .line 229
    :goto_e
    or-long v27, v27, v37

    .line 230
    .line 231
    goto :goto_f

    .line 232
    :cond_10
    const-wide/32 v37, 0x80000

    .line 233
    .line 234
    .line 235
    goto :goto_e

    .line 236
    :cond_11
    :goto_f
    and-long v37, v27, v31

    .line 237
    .line 238
    cmp-long v34, v37, v21

    .line 239
    .line 240
    if-eqz v34, :cond_13

    .line 241
    .line 242
    if-eqz v36, :cond_12

    .line 243
    .line 244
    const-wide/32 v37, 0x10000

    .line 245
    .line 246
    .line 247
    :goto_10
    or-long v27, v27, v37

    .line 248
    .line 249
    goto :goto_11

    .line 250
    :cond_12
    const-wide/32 v37, 0x8000

    .line 251
    .line 252
    .line 253
    goto :goto_10

    .line 254
    :cond_13
    :goto_11
    if-eqz v36, :cond_14

    .line 255
    .line 256
    const/16 v34, 0x2

    .line 257
    .line 258
    goto :goto_12

    .line 259
    :cond_14
    move/from16 v34, v18

    .line 260
    .line 261
    :goto_12
    move/from16 v39, v34

    .line 262
    .line 263
    goto :goto_13

    .line 264
    :cond_15
    move/from16 v35, v20

    .line 265
    .line 266
    move/from16 v39, v35

    .line 267
    .line 268
    :goto_13
    const-wide/16 v36, 0x5e8

    .line 269
    .line 270
    and-long v36, v27, v36

    .line 271
    .line 272
    cmp-long v34, v36, v21

    .line 273
    .line 274
    const-wide/32 v36, 0x4000000

    .line 275
    .line 276
    .line 277
    const-wide/16 v40, 0x588

    .line 278
    .line 279
    if-eqz v34, :cond_19

    .line 280
    .line 281
    invoke-static {v11}, Landroidx/databinding/ViewDataBinding;->e0(Ljava/lang/Integer;)I

    .line 282
    .line 283
    .line 284
    move-result v11

    .line 285
    and-long v42, v27, v40

    .line 286
    .line 287
    cmp-long v34, v42, v21

    .line 288
    .line 289
    if-eqz v34, :cond_18

    .line 290
    .line 291
    const/16 v2, 0x25

    .line 292
    .line 293
    if-ne v11, v2, :cond_16

    .line 294
    .line 295
    move/from16 v2, v18

    .line 296
    .line 297
    goto :goto_14

    .line 298
    :cond_16
    move/from16 v2, v20

    .line 299
    .line 300
    :goto_14
    if-eqz v34, :cond_1a

    .line 301
    .line 302
    if-eqz v2, :cond_17

    .line 303
    .line 304
    or-long v27, v27, v36

    .line 305
    .line 306
    goto :goto_15

    .line 307
    :cond_17
    const-wide/32 v42, 0x2000000

    .line 308
    .line 309
    .line 310
    or-long v27, v27, v42

    .line 311
    .line 312
    goto :goto_15

    .line 313
    :cond_18
    move/from16 v2, v20

    .line 314
    .line 315
    goto :goto_15

    .line 316
    :cond_19
    move/from16 v2, v20

    .line 317
    .line 318
    move v11, v2

    .line 319
    :cond_1a
    :goto_15
    and-long v42, v27, v31

    .line 320
    .line 321
    cmp-long v34, v42, v21

    .line 322
    .line 323
    if-eqz v34, :cond_1c

    .line 324
    .line 325
    if-eqz v35, :cond_1b

    .line 326
    .line 327
    const-string v8, ""

    .line 328
    .line 329
    :cond_1b
    invoke-static {v8}, Landroid/text/Html;->fromHtml(Ljava/lang/String;)Landroid/text/Spanned;

    .line 330
    .line 331
    .line 332
    move-result-object v8

    .line 333
    goto :goto_16

    .line 334
    :cond_1c
    move-object/from16 v8, v19

    .line 335
    .line 336
    :goto_16
    and-long v34, v27, v36

    .line 337
    .line 338
    cmp-long v34, v34, v21

    .line 339
    .line 340
    const-wide/32 v42, 0x200000

    .line 341
    .line 342
    .line 343
    if-eqz v34, :cond_1f

    .line 344
    .line 345
    if-nez v10, :cond_1d

    .line 346
    .line 347
    move/from16 v35, v18

    .line 348
    .line 349
    goto :goto_17

    .line 350
    :cond_1d
    move/from16 v35, v20

    .line 351
    .line 352
    :goto_17
    if-eqz v34, :cond_20

    .line 353
    .line 354
    if-eqz v35, :cond_1e

    .line 355
    .line 356
    const-wide/32 v44, 0x400000

    .line 357
    .line 358
    .line 359
    or-long v27, v27, v44

    .line 360
    .line 361
    goto :goto_18

    .line 362
    :cond_1e
    or-long v27, v27, v42

    .line 363
    .line 364
    goto :goto_18

    .line 365
    :cond_1f
    move/from16 v35, v20

    .line 366
    .line 367
    :cond_20
    :goto_18
    and-long v44, v27, v23

    .line 368
    .line 369
    cmp-long v34, v44, v21

    .line 370
    .line 371
    if-eqz v34, :cond_21

    .line 372
    .line 373
    if-eqz v14, :cond_21

    .line 374
    .line 375
    goto :goto_19

    .line 376
    :cond_21
    move-object/from16 v13, v19

    .line 377
    .line 378
    :goto_19
    and-long v42, v27, v42

    .line 379
    .line 380
    cmp-long v14, v42, v21

    .line 381
    .line 382
    if-eqz v14, :cond_24

    .line 383
    .line 384
    if-eqz v10, :cond_22

    .line 385
    .line 386
    invoke-virtual {v10}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 387
    .line 388
    .line 389
    move-result-object v14

    .line 390
    goto :goto_1a

    .line 391
    :cond_22
    move-object/from16 v14, v19

    .line 392
    .line 393
    :goto_1a
    if-eqz v14, :cond_23

    .line 394
    .line 395
    invoke-virtual {v14}, Ljava/lang/String;->length()I

    .line 396
    .line 397
    .line 398
    move-result v14

    .line 399
    goto :goto_1b

    .line 400
    :cond_23
    move/from16 v14, v20

    .line 401
    .line 402
    :goto_1b
    if-nez v14, :cond_24

    .line 403
    .line 404
    move/from16 v14, v18

    .line 405
    .line 406
    goto :goto_1c

    .line 407
    :cond_24
    move/from16 v14, v20

    .line 408
    .line 409
    :goto_1c
    and-long v36, v27, v36

    .line 410
    .line 411
    cmp-long v34, v36, v21

    .line 412
    .line 413
    if-eqz v34, :cond_26

    .line 414
    .line 415
    if-eqz v35, :cond_25

    .line 416
    .line 417
    goto :goto_1d

    .line 418
    :cond_25
    move/from16 v18, v14

    .line 419
    .line 420
    goto :goto_1d

    .line 421
    :cond_26
    move/from16 v18, v20

    .line 422
    .line 423
    :goto_1d
    and-long v34, v27, v40

    .line 424
    .line 425
    cmp-long v14, v34, v21

    .line 426
    .line 427
    const-wide/16 v34, 0x488

    .line 428
    .line 429
    if-eqz v14, :cond_2e

    .line 430
    .line 431
    if-eqz v2, :cond_27

    .line 432
    .line 433
    goto :goto_1e

    .line 434
    :cond_27
    move/from16 v18, v20

    .line 435
    .line 436
    :goto_1e
    if-eqz v14, :cond_29

    .line 437
    .line 438
    if-eqz v18, :cond_28

    .line 439
    .line 440
    const-wide/32 v36, 0x40000

    .line 441
    .line 442
    .line 443
    :goto_1f
    or-long v27, v27, v36

    .line 444
    .line 445
    goto :goto_20

    .line 446
    :cond_28
    const-wide/32 v36, 0x20000

    .line 447
    .line 448
    .line 449
    goto :goto_1f

    .line 450
    :cond_29
    :goto_20
    and-long v36, v27, v34

    .line 451
    .line 452
    cmp-long v2, v36, v21

    .line 453
    .line 454
    if-eqz v2, :cond_2b

    .line 455
    .line 456
    if-eqz v18, :cond_2a

    .line 457
    .line 458
    const-wide/32 v36, 0x1000000

    .line 459
    .line 460
    .line 461
    :goto_21
    or-long v27, v27, v36

    .line 462
    .line 463
    goto :goto_22

    .line 464
    :cond_2a
    const-wide/32 v36, 0x800000

    .line 465
    .line 466
    .line 467
    goto :goto_21

    .line 468
    :cond_2b
    :goto_22
    and-long v36, v27, v34

    .line 469
    .line 470
    cmp-long v2, v36, v21

    .line 471
    .line 472
    if-eqz v2, :cond_2d

    .line 473
    .line 474
    if-eqz v18, :cond_2c

    .line 475
    .line 476
    goto :goto_23

    .line 477
    :cond_2c
    const/16 v20, 0x8

    .line 478
    .line 479
    :cond_2d
    :goto_23
    move/from16 v2, v20

    .line 480
    .line 481
    move/from16 v20, v18

    .line 482
    .line 483
    goto :goto_24

    .line 484
    :cond_2e
    move/from16 v2, v20

    .line 485
    .line 486
    :goto_24
    and-long v36, v27, v40

    .line 487
    .line 488
    cmp-long v36, v36, v21

    .line 489
    .line 490
    if-eqz v36, :cond_2f

    .line 491
    .line 492
    if-eqz v20, :cond_2f

    .line 493
    .line 494
    move-object/from16 v19, v12

    .line 495
    .line 496
    :cond_2f
    and-long v16, v27, v16

    .line 497
    .line 498
    cmp-long v14, v16, v21

    .line 499
    .line 500
    if-eqz v14, :cond_30

    .line 501
    .line 502
    iget-object v14, v1, Lq8/cf;->X:Lcom/apple/android/music/common/CustomImageView;

    .line 503
    .line 504
    invoke-virtual {v14, v0}, Lcom/apple/android/music/common/CustomImageView;->setAspectRatio(F)V

    .line 505
    .line 506
    .line 507
    iget-object v0, v1, Lq8/cf;->Y:Landroid/widget/FrameLayout;

    .line 508
    .line 509
    invoke-static {v0, v4}, Lq8/G0;->a(Landroid/view/View;Ljava/lang/String;)V

    .line 510
    .line 511
    .line 512
    :cond_30
    and-long v16, v27, v29

    .line 513
    .line 514
    cmp-long v0, v16, v21

    .line 515
    .line 516
    if-eqz v0, :cond_31

    .line 517
    .line 518
    iget-object v0, v1, Lq8/cf;->X:Lcom/apple/android/music/common/CustomImageView;

    .line 519
    .line 520
    invoke-virtual {v0, v5}, Lcom/apple/android/music/common/CustomImageView;->setCircularImage(Z)V

    .line 521
    .line 522
    .line 523
    iget-object v0, v1, Lq8/cf;->a0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 524
    .line 525
    invoke-virtual {v0, v3}, Landroid/widget/TextView;->setGravity(I)V

    .line 526
    .line 527
    .line 528
    iget-object v0, v1, Lq8/cf;->c0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 529
    .line 530
    invoke-virtual {v0, v3}, Landroid/widget/TextView;->setGravity(I)V

    .line 531
    .line 532
    .line 533
    sget v0, Landroidx/databinding/ViewDataBinding;->L:I

    .line 534
    .line 535
    const/16 v3, 0x11

    .line 536
    .line 537
    if-lt v0, v3, :cond_31

    .line 538
    .line 539
    iget-object v0, v1, Lq8/cf;->a0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 540
    .line 541
    move/from16 v3, v33

    .line 542
    .line 543
    invoke-virtual {v0, v3}, Landroid/view/View;->setTextAlignment(I)V

    .line 544
    .line 545
    .line 546
    iget-object v0, v1, Lq8/cf;->c0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 547
    .line 548
    invoke-virtual {v0, v3}, Landroid/view/View;->setTextAlignment(I)V

    .line 549
    .line 550
    .line 551
    :cond_31
    const-wide/16 v3, 0x402

    .line 552
    .line 553
    and-long v3, v27, v3

    .line 554
    .line 555
    cmp-long v0, v3, v21

    .line 556
    .line 557
    if-eqz v0, :cond_32

    .line 558
    .line 559
    iget-object v0, v1, Lq8/cf;->X:Lcom/apple/android/music/common/CustomImageView;

    .line 560
    .line 561
    invoke-virtual {v0, v6}, Lcom/apple/android/music/common/CustomImageView;->setBackgroundColor(Ljava/lang/String;)V

    .line 562
    .line 563
    .line 564
    :cond_32
    and-long v3, v27, v25

    .line 565
    .line 566
    cmp-long v0, v3, v21

    .line 567
    .line 568
    if-eqz v0, :cond_33

    .line 569
    .line 570
    iget-object v0, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 571
    .line 572
    check-cast v0, Lq8/w0;

    .line 573
    .line 574
    move-object/from16 v16, v9

    .line 575
    .line 576
    iget-object v9, v1, Lq8/cf;->X:Lcom/apple/android/music/common/CustomImageView;

    .line 577
    .line 578
    move-object v3, v13

    .line 579
    const/4 v13, 0x0

    .line 580
    const/4 v14, 0x0

    .line 581
    move/from16 v17, v11

    .line 582
    .line 583
    const/4 v11, 0x0

    .line 584
    move-object v4, v12

    .line 585
    const/4 v12, 0x0

    .line 586
    const/16 v18, 0x0

    .line 587
    .line 588
    move-object v5, v8

    .line 589
    move-object v8, v0

    .line 590
    move-object v0, v5

    .line 591
    move-object/from16 v5, v19

    .line 592
    .line 593
    invoke-static/range {v8 .. v18}, Lq8/G0;->n(Lq8/w0;Landroid/view/View;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;ZLj7/a;Lcom/apple/android/music/i0;Ljava/lang/Integer;IZ)V

    .line 594
    .line 595
    .line 596
    goto :goto_25

    .line 597
    :cond_33
    move-object v0, v8

    .line 598
    move-object v4, v12

    .line 599
    move-object v3, v13

    .line 600
    move-object/from16 v5, v19

    .line 601
    .line 602
    :goto_25
    and-long v8, v27, v34

    .line 603
    .line 604
    cmp-long v6, v8, v21

    .line 605
    .line 606
    if-eqz v6, :cond_34

    .line 607
    .line 608
    iget-object v6, v1, Lq8/cf;->Z:Lcom/apple/android/music/common/views/Monogram;

    .line 609
    .line 610
    invoke-virtual {v6, v2}, Landroid/view/View;->setVisibility(I)V

    .line 611
    .line 612
    .line 613
    :cond_34
    if-eqz v36, :cond_35

    .line 614
    .line 615
    iget-object v2, v1, Lq8/cf;->Z:Lcom/apple/android/music/common/views/Monogram;

    .line 616
    .line 617
    invoke-virtual {v2, v5}, Lcom/apple/android/music/common/views/Monogram;->setUserName(Ljava/lang/String;)V

    .line 618
    .line 619
    .line 620
    :cond_35
    and-long v5, v27, v31

    .line 621
    .line 622
    cmp-long v2, v5, v21

    .line 623
    .line 624
    if-eqz v2, :cond_36

    .line 625
    .line 626
    iget-object v2, v1, Lq8/cf;->a0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 627
    .line 628
    invoke-static {v2, v0}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 629
    .line 630
    .line 631
    iget-object v0, v1, Lq8/cf;->c0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 632
    .line 633
    move/from16 v2, v39

    .line 634
    .line 635
    invoke-virtual {v0, v2}, Landroid/widget/TextView;->setMaxLines(I)V

    .line 636
    .line 637
    .line 638
    :cond_36
    and-long v5, v27, v23

    .line 639
    .line 640
    cmp-long v0, v5, v21

    .line 641
    .line 642
    if-eqz v0, :cond_37

    .line 643
    .line 644
    iget-object v0, v1, Lq8/cf;->a0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 645
    .line 646
    invoke-static {v0, v3, v7}, Lq8/T1;->k(Landroid/widget/TextView;Ljava/lang/Boolean;Ljava/lang/Integer;)V

    .line 647
    .line 648
    .line 649
    iget-object v0, v1, Lq8/cf;->c0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 650
    .line 651
    invoke-static {v0, v3}, Lq8/T1;->j(Landroid/widget/TextView;Ljava/lang/Boolean;)V

    .line 652
    .line 653
    .line 654
    :cond_37
    const-wide/16 v2, 0x500

    .line 655
    .line 656
    and-long v2, v27, v2

    .line 657
    .line 658
    cmp-long v0, v2, v21

    .line 659
    .line 660
    if-eqz v0, :cond_38

    .line 661
    .line 662
    iget-object v0, v1, Lq8/cf;->c0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 663
    .line 664
    invoke-static {v0, v4}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 665
    .line 666
    .line 667
    :cond_38
    return-void

    .line 668
    :catchall_0
    move-exception v0

    .line 669
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 670
    throw v0
.end method

.method public final v()Z
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-wide v0, p0, Lq8/df;->n0:J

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
    iput-wide v0, p0, Lq8/df;->n0:J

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
