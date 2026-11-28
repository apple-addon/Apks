.class public final Lq8/l9;
.super Lq8/k9;
.source "MusicApp"


# instance fields
.field public g0:J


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
    const/16 v0, 0xb2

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
    invoke-virtual {p0, p2}, Lq8/l9;->p0(Ljava/lang/Boolean;)V

    .line 9
    .line 10
    .line 11
    return v1

    .line 12
    :cond_0
    const/16 v0, 0xb1

    .line 13
    .line 14
    if-ne v0, p1, :cond_1

    .line 15
    .line 16
    check-cast p2, Ljava/lang/Float;

    .line 17
    .line 18
    invoke-virtual {p0, p2}, Lq8/l9;->o0(Ljava/lang/Float;)V

    .line 19
    .line 20
    .line 21
    return v1

    .line 22
    :cond_1
    const/16 v0, 0x139

    .line 23
    .line 24
    if-ne v0, p1, :cond_2

    .line 25
    .line 26
    check-cast p2, Ljava/lang/Boolean;

    .line 27
    .line 28
    invoke-virtual {p0, p2}, Lq8/l9;->r0(Ljava/lang/Boolean;)V

    .line 29
    .line 30
    .line 31
    return v1

    .line 32
    :cond_2
    const/16 v0, 0x130

    .line 33
    .line 34
    if-ne v0, p1, :cond_3

    .line 35
    .line 36
    check-cast p2, Ljava/lang/Float;

    .line 37
    .line 38
    invoke-virtual {p0, p2}, Lq8/l9;->q0(Ljava/lang/Float;)V

    .line 39
    .line 40
    .line 41
    return v1

    .line 42
    :cond_3
    const/4 p0, 0x0

    .line 43
    return p0
.end method

.method public final l()V
    .locals 28

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v2, v1, Lq8/l9;->g0:J

    .line 5
    .line 6
    const-wide/16 v4, 0x0

    .line 7
    .line 8
    iput-wide v4, v1, Lq8/l9;->g0:J

    .line 9
    .line 10
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    iget-object v0, v1, Lq8/k9;->c0:Ljava/lang/Boolean;

    .line 12
    .line 13
    iget-object v6, v1, Lq8/k9;->d0:Ljava/lang/Float;

    .line 14
    .line 15
    iget-object v7, v1, Lq8/k9;->b0:Ljava/lang/Boolean;

    .line 16
    .line 17
    iget-object v8, v1, Lq8/k9;->e0:Ljava/lang/Float;

    .line 18
    .line 19
    const-wide/16 v9, 0x1f

    .line 20
    .line 21
    and-long/2addr v9, v2

    .line 22
    cmp-long v9, v9, v4

    .line 23
    .line 24
    const-wide/16 v10, 0x1b

    .line 25
    .line 26
    const-wide/16 v12, 0x40

    .line 27
    .line 28
    const-wide/16 v14, 0x15

    .line 29
    .line 30
    const/16 v16, 0x0

    .line 31
    .line 32
    const-wide/16 v17, 0x20

    .line 33
    .line 34
    if-eqz v9, :cond_3

    .line 35
    .line 36
    invoke-static {v0}, Landroidx/databinding/ViewDataBinding;->f0(Ljava/lang/Boolean;)Z

    .line 37
    .line 38
    .line 39
    move-result v0

    .line 40
    and-long v19, v2, v14

    .line 41
    .line 42
    cmp-long v9, v19, v4

    .line 43
    .line 44
    if-eqz v9, :cond_1

    .line 45
    .line 46
    if-eqz v0, :cond_0

    .line 47
    .line 48
    or-long/2addr v2, v12

    .line 49
    goto :goto_0

    .line 50
    :cond_0
    or-long v2, v2, v17

    .line 51
    .line 52
    :cond_1
    :goto_0
    and-long v19, v2, v10

    .line 53
    .line 54
    cmp-long v9, v19, v4

    .line 55
    .line 56
    if-eqz v9, :cond_4

    .line 57
    .line 58
    if-eqz v0, :cond_2

    .line 59
    .line 60
    const-wide/16 v19, 0x400

    .line 61
    .line 62
    :goto_1
    or-long v2, v2, v19

    .line 63
    .line 64
    goto :goto_2

    .line 65
    :cond_2
    const-wide/16 v19, 0x200

    .line 66
    .line 67
    goto :goto_1

    .line 68
    :cond_3
    move/from16 v0, v16

    .line 69
    .line 70
    :cond_4
    :goto_2
    const-wide/16 v19, 0x10

    .line 71
    .line 72
    and-long v21, v2, v19

    .line 73
    .line 74
    cmp-long v9, v21, v4

    .line 75
    .line 76
    move-wide/from16 v21, v4

    .line 77
    .line 78
    const v4, 0x7f070524

    .line 79
    .line 80
    .line 81
    const/4 v5, 0x0

    .line 82
    if-eqz v9, :cond_5

    .line 83
    .line 84
    iget-object v9, v1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 85
    .line 86
    invoke-virtual {v9}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 87
    .line 88
    .line 89
    move-result-object v9

    .line 90
    invoke-virtual {v9}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 91
    .line 92
    .line 93
    move-result-object v9

    .line 94
    sget-object v23, Lm2/g;->a:Ljava/lang/ThreadLocal;

    .line 95
    .line 96
    invoke-virtual {v9, v4}, Landroid/content/res/Resources;->getFloat(I)F

    .line 97
    .line 98
    .line 99
    move-result v9

    .line 100
    goto :goto_3

    .line 101
    :cond_5
    move v9, v5

    .line 102
    :goto_3
    and-long v23, v2, v17

    .line 103
    .line 104
    cmp-long v23, v23, v21

    .line 105
    .line 106
    const-wide/16 v24, 0x80

    .line 107
    .line 108
    const-wide/16 v26, 0x100

    .line 109
    .line 110
    if-eqz v23, :cond_7

    .line 111
    .line 112
    invoke-static {v7}, Landroidx/databinding/ViewDataBinding;->f0(Ljava/lang/Boolean;)Z

    .line 113
    .line 114
    .line 115
    move-result v16

    .line 116
    if-eqz v23, :cond_7

    .line 117
    .line 118
    if-eqz v16, :cond_6

    .line 119
    .line 120
    or-long v2, v2, v26

    .line 121
    .line 122
    goto :goto_4

    .line 123
    :cond_6
    or-long v2, v2, v24

    .line 124
    .line 125
    :cond_7
    :goto_4
    and-long/2addr v12, v2

    .line 126
    cmp-long v7, v12, v21

    .line 127
    .line 128
    if-eqz v7, :cond_8

    .line 129
    .line 130
    iget-object v7, v1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 131
    .line 132
    invoke-virtual {v7}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 133
    .line 134
    .line 135
    move-result-object v7

    .line 136
    invoke-virtual {v7}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 137
    .line 138
    .line 139
    move-result-object v7

    .line 140
    sget-object v12, Lm2/g;->a:Ljava/lang/ThreadLocal;

    .line 141
    .line 142
    const v12, 0x7f070521

    .line 143
    .line 144
    .line 145
    invoke-virtual {v7, v12}, Landroid/content/res/Resources;->getFloat(I)F

    .line 146
    .line 147
    .line 148
    move-result v7

    .line 149
    goto :goto_5

    .line 150
    :cond_8
    move v7, v5

    .line 151
    :goto_5
    and-long/2addr v10, v2

    .line 152
    cmp-long v10, v10, v21

    .line 153
    .line 154
    if-eqz v10, :cond_a

    .line 155
    .line 156
    if-eqz v0, :cond_9

    .line 157
    .line 158
    goto :goto_6

    .line 159
    :cond_9
    move-object v6, v8

    .line 160
    :goto_6
    invoke-static {v6}, Landroidx/databinding/ViewDataBinding;->c0(Ljava/lang/Float;)F

    .line 161
    .line 162
    .line 163
    move-result v6

    .line 164
    goto :goto_7

    .line 165
    :cond_a
    move v6, v5

    .line 166
    :goto_7
    const-wide/16 v11, 0x180

    .line 167
    .line 168
    and-long/2addr v11, v2

    .line 169
    cmp-long v8, v11, v21

    .line 170
    .line 171
    if-eqz v8, :cond_c

    .line 172
    .line 173
    iget-object v8, v1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 174
    .line 175
    invoke-virtual {v8}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 176
    .line 177
    .line 178
    move-result-object v8

    .line 179
    invoke-virtual {v8}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 180
    .line 181
    .line 182
    move-result-object v8

    .line 183
    and-long v11, v2, v24

    .line 184
    .line 185
    cmp-long v11, v11, v21

    .line 186
    .line 187
    if-eqz v11, :cond_b

    .line 188
    .line 189
    sget-object v9, Lm2/g;->a:Ljava/lang/ThreadLocal;

    .line 190
    .line 191
    invoke-virtual {v8, v4}, Landroid/content/res/Resources;->getFloat(I)F

    .line 192
    .line 193
    .line 194
    move-result v9

    .line 195
    :cond_b
    and-long v11, v2, v26

    .line 196
    .line 197
    cmp-long v4, v11, v21

    .line 198
    .line 199
    if-eqz v4, :cond_c

    .line 200
    .line 201
    sget-object v4, Lm2/g;->a:Ljava/lang/ThreadLocal;

    .line 202
    .line 203
    const v4, 0x7f070523

    .line 204
    .line 205
    .line 206
    invoke-virtual {v8, v4}, Landroid/content/res/Resources;->getFloat(I)F

    .line 207
    .line 208
    .line 209
    move-result v4

    .line 210
    goto :goto_8

    .line 211
    :cond_c
    move v4, v5

    .line 212
    :goto_8
    and-long v11, v2, v17

    .line 213
    .line 214
    cmp-long v8, v11, v21

    .line 215
    .line 216
    if-eqz v8, :cond_e

    .line 217
    .line 218
    if-eqz v16, :cond_d

    .line 219
    .line 220
    goto :goto_9

    .line 221
    :cond_d
    move v4, v9

    .line 222
    goto :goto_9

    .line 223
    :cond_e
    move v4, v5

    .line 224
    :goto_9
    and-long v11, v2, v14

    .line 225
    .line 226
    cmp-long v8, v11, v21

    .line 227
    .line 228
    if-eqz v8, :cond_10

    .line 229
    .line 230
    if-eqz v0, :cond_f

    .line 231
    .line 232
    move v5, v7

    .line 233
    goto :goto_a

    .line 234
    :cond_f
    move v5, v4

    .line 235
    :cond_10
    :goto_a
    const/16 v0, 0xb

    .line 236
    .line 237
    if-eqz v8, :cond_11

    .line 238
    .line 239
    sget v4, Landroidx/databinding/ViewDataBinding;->L:I

    .line 240
    .line 241
    if-lt v4, v0, :cond_11

    .line 242
    .line 243
    iget-object v4, v1, Lq8/k9;->X:Lcom/apple/android/music/common/views/CustomTextView;

    .line 244
    .line 245
    invoke-virtual {v4, v5}, Landroid/view/View;->setAlpha(F)V

    .line 246
    .line 247
    .line 248
    iget-object v4, v1, Lq8/k9;->Z:Lcom/apple/android/music/common/views/CustomTextView;

    .line 249
    .line 250
    invoke-virtual {v4, v5}, Landroid/view/View;->setAlpha(F)V

    .line 251
    .line 252
    .line 253
    :cond_11
    if-eqz v10, :cond_12

    .line 254
    .line 255
    sget v4, Landroidx/databinding/ViewDataBinding;->L:I

    .line 256
    .line 257
    if-lt v4, v0, :cond_12

    .line 258
    .line 259
    iget-object v4, v1, Lq8/k9;->X:Lcom/apple/android/music/common/views/CustomTextView;

    .line 260
    .line 261
    invoke-virtual {v4, v6}, Landroid/view/View;->setScaleX(F)V

    .line 262
    .line 263
    .line 264
    iget-object v4, v1, Lq8/k9;->X:Lcom/apple/android/music/common/views/CustomTextView;

    .line 265
    .line 266
    invoke-virtual {v4, v6}, Landroid/view/View;->setScaleY(F)V

    .line 267
    .line 268
    .line 269
    iget-object v4, v1, Lq8/k9;->Y:Lcom/apple/android/music/common/views/CustomTextView;

    .line 270
    .line 271
    invoke-virtual {v4, v6}, Landroid/view/View;->setScaleX(F)V

    .line 272
    .line 273
    .line 274
    iget-object v4, v1, Lq8/k9;->Y:Lcom/apple/android/music/common/views/CustomTextView;

    .line 275
    .line 276
    invoke-virtual {v4, v6}, Landroid/view/View;->setScaleY(F)V

    .line 277
    .line 278
    .line 279
    iget-object v4, v1, Lq8/k9;->Z:Lcom/apple/android/music/common/views/CustomTextView;

    .line 280
    .line 281
    invoke-virtual {v4, v6}, Landroid/view/View;->setScaleX(F)V

    .line 282
    .line 283
    .line 284
    iget-object v4, v1, Lq8/k9;->Z:Lcom/apple/android/music/common/views/CustomTextView;

    .line 285
    .line 286
    invoke-virtual {v4, v6}, Landroid/view/View;->setScaleY(F)V

    .line 287
    .line 288
    .line 289
    :cond_12
    and-long v2, v2, v19

    .line 290
    .line 291
    cmp-long v2, v2, v21

    .line 292
    .line 293
    if-eqz v2, :cond_13

    .line 294
    .line 295
    sget v2, Landroidx/databinding/ViewDataBinding;->L:I

    .line 296
    .line 297
    if-lt v2, v0, :cond_13

    .line 298
    .line 299
    iget-object v0, v1, Lq8/k9;->Y:Lcom/apple/android/music/common/views/CustomTextView;

    .line 300
    .line 301
    invoke-virtual {v0, v9}, Landroid/view/View;->setAlpha(F)V

    .line 302
    .line 303
    .line 304
    :cond_13
    return-void

    .line 305
    :catchall_0
    move-exception v0

    .line 306
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 307
    throw v0
.end method

.method public final o0(Ljava/lang/Float;)V
    .locals 4

    .line 1
    iput-object p1, p0, Lq8/k9;->d0:Ljava/lang/Float;

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/l9;->g0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x2

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/l9;->g0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    const/16 p1, 0xb1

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

.method public final p0(Ljava/lang/Boolean;)V
    .locals 4

    .line 1
    iput-object p1, p0, Lq8/k9;->c0:Ljava/lang/Boolean;

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/l9;->g0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x1

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/l9;->g0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    const/16 p1, 0xb2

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

.method public final q0(Ljava/lang/Float;)V
    .locals 4

    .line 1
    iput-object p1, p0, Lq8/k9;->e0:Ljava/lang/Float;

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/l9;->g0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x8

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/l9;->g0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    const/16 p1, 0x130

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

.method public final r0(Ljava/lang/Boolean;)V
    .locals 4

    .line 1
    iput-object p1, p0, Lq8/k9;->b0:Ljava/lang/Boolean;

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/l9;->g0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x4

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/l9;->g0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    const/16 p1, 0x139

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
    iget-wide v0, p0, Lq8/l9;->g0:J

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
    iput-wide v0, p0, Lq8/l9;->g0:J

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
