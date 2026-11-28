.class public final Lq8/O6;
.super Lq8/N6;
.source "MusicApp"


# instance fields
.field public f0:J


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
    const/16 v1, 0xcf

    .line 3
    .line 4
    if-ne v1, p1, :cond_0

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
    iput-boolean p1, p0, Lq8/N6;->e0:Z

    .line 13
    .line 14
    monitor-enter p0

    .line 15
    :try_start_0
    iget-wide p1, p0, Lq8/O6;->f0:J

    .line 16
    .line 17
    const-wide/16 v2, 0x1

    .line 18
    .line 19
    or-long/2addr p1, v2

    .line 20
    iput-wide p1, p0, Lq8/O6;->f0:J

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
    const/16 v1, 0xfb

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
    iput-boolean p1, p0, Lq8/N6;->c0:Z

    .line 44
    .line 45
    monitor-enter p0

    .line 46
    :try_start_2
    iget-wide p1, p0, Lq8/O6;->f0:J

    .line 47
    .line 48
    const-wide/16 v2, 0x2

    .line 49
    .line 50
    or-long/2addr p1, v2

    .line 51
    iput-wide p1, p0, Lq8/O6;->f0:J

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
    const/16 v1, 0xd9

    .line 65
    .line 66
    if-ne v1, p1, :cond_2

    .line 67
    .line 68
    check-cast p2, Ljava/lang/Boolean;

    .line 69
    .line 70
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 71
    .line 72
    .line 73
    move-result p1

    .line 74
    iput-boolean p1, p0, Lq8/N6;->d0:Z

    .line 75
    .line 76
    monitor-enter p0

    .line 77
    :try_start_4
    iget-wide p1, p0, Lq8/O6;->f0:J

    .line 78
    .line 79
    const-wide/16 v2, 0x4

    .line 80
    .line 81
    or-long/2addr p1, v2

    .line 82
    iput-wide p1, p0, Lq8/O6;->f0:J

    .line 83
    .line 84
    monitor-exit p0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 85
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 86
    .line 87
    .line 88
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 89
    .line 90
    .line 91
    return v0

    .line 92
    :catchall_2
    move-exception p1

    .line 93
    :try_start_5
    monitor-exit p0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    .line 94
    throw p1

    .line 95
    :cond_2
    const/16 v1, 0x1b9

    .line 96
    .line 97
    if-ne v1, p1, :cond_3

    .line 98
    .line 99
    check-cast p2, Ljava/lang/String;

    .line 100
    .line 101
    iput-object p2, p0, Lq8/N6;->b0:Ljava/lang/String;

    .line 102
    .line 103
    monitor-enter p0

    .line 104
    :try_start_6
    iget-wide p1, p0, Lq8/O6;->f0:J

    .line 105
    .line 106
    const-wide/16 v2, 0x8

    .line 107
    .line 108
    or-long/2addr p1, v2

    .line 109
    iput-wide p1, p0, Lq8/O6;->f0:J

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
    const/4 p0, 0x0

    .line 123
    return p0
.end method

.method public final l()V
    .locals 29

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v2, v1, Lq8/O6;->f0:J

    .line 5
    .line 6
    const-wide/16 v4, 0x0

    .line 7
    .line 8
    iput-wide v4, v1, Lq8/O6;->f0:J

    .line 9
    .line 10
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    iget-boolean v0, v1, Lq8/N6;->e0:Z

    .line 12
    .line 13
    iget-boolean v6, v1, Lq8/N6;->c0:Z

    .line 14
    .line 15
    iget-boolean v7, v1, Lq8/N6;->d0:Z

    .line 16
    .line 17
    iget-object v8, v1, Lq8/N6;->b0:Ljava/lang/String;

    .line 18
    .line 19
    const-wide/16 v9, 0x11

    .line 20
    .line 21
    and-long v11, v2, v9

    .line 22
    .line 23
    cmp-long v11, v11, v4

    .line 24
    .line 25
    const/4 v12, 0x0

    .line 26
    if-eqz v11, :cond_4

    .line 27
    .line 28
    if-eqz v11, :cond_1

    .line 29
    .line 30
    if-eqz v0, :cond_0

    .line 31
    .line 32
    const-wide/32 v13, 0x11000

    .line 33
    .line 34
    .line 35
    :goto_0
    or-long/2addr v2, v13

    .line 36
    goto :goto_1

    .line 37
    :cond_0
    const-wide/32 v13, 0x8800

    .line 38
    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_1
    :goto_1
    const v11, 0x7f070202

    .line 42
    .line 43
    .line 44
    const v13, 0x7f070204

    .line 45
    .line 46
    .line 47
    iget-object v14, v1, Lq8/N6;->Y:Lcom/apple/android/music/common/views/CustomTextView;

    .line 48
    .line 49
    invoke-virtual {v14}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 50
    .line 51
    .line 52
    move-result-object v14

    .line 53
    if-eqz v0, :cond_2

    .line 54
    .line 55
    invoke-virtual {v14, v13}, Landroid/content/res/Resources;->getDimension(I)F

    .line 56
    .line 57
    .line 58
    move-result v14

    .line 59
    goto :goto_2

    .line 60
    :cond_2
    invoke-virtual {v14, v11}, Landroid/content/res/Resources;->getDimension(I)F

    .line 61
    .line 62
    .line 63
    move-result v14

    .line 64
    :goto_2
    if-eqz v0, :cond_3

    .line 65
    .line 66
    iget-object v0, v1, Lq8/N6;->a0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 67
    .line 68
    invoke-virtual {v0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 69
    .line 70
    .line 71
    move-result-object v0

    .line 72
    invoke-virtual {v0, v13}, Landroid/content/res/Resources;->getDimension(I)F

    .line 73
    .line 74
    .line 75
    move-result v0

    .line 76
    goto :goto_3

    .line 77
    :cond_3
    iget-object v0, v1, Lq8/N6;->a0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 78
    .line 79
    invoke-virtual {v0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 80
    .line 81
    .line 82
    move-result-object v0

    .line 83
    invoke-virtual {v0, v11}, Landroid/content/res/Resources;->getDimension(I)F

    .line 84
    .line 85
    .line 86
    move-result v0

    .line 87
    goto :goto_3

    .line 88
    :cond_4
    move v0, v12

    .line 89
    move v14, v0

    .line 90
    :goto_3
    const-wide/16 v15, 0x12

    .line 91
    .line 92
    and-long v17, v2, v15

    .line 93
    .line 94
    cmp-long v11, v17, v4

    .line 95
    .line 96
    const/16 v13, 0x8

    .line 97
    .line 98
    const/16 v17, 0x0

    .line 99
    .line 100
    if-eqz v11, :cond_8

    .line 101
    .line 102
    if-eqz v11, :cond_6

    .line 103
    .line 104
    if-eqz v6, :cond_5

    .line 105
    .line 106
    const-wide/16 v18, 0x40

    .line 107
    .line 108
    :goto_4
    or-long v2, v2, v18

    .line 109
    .line 110
    goto :goto_5

    .line 111
    :cond_5
    const-wide/16 v18, 0x20

    .line 112
    .line 113
    goto :goto_4

    .line 114
    :cond_6
    :goto_5
    if-eqz v6, :cond_7

    .line 115
    .line 116
    goto :goto_6

    .line 117
    :cond_7
    move v6, v13

    .line 118
    goto :goto_7

    .line 119
    :cond_8
    :goto_6
    move/from16 v6, v17

    .line 120
    .line 121
    :goto_7
    const-wide/16 v18, 0x14

    .line 122
    .line 123
    and-long v20, v2, v18

    .line 124
    .line 125
    cmp-long v11, v20, v4

    .line 126
    .line 127
    if-eqz v11, :cond_c

    .line 128
    .line 129
    if-eqz v11, :cond_a

    .line 130
    .line 131
    if-eqz v7, :cond_9

    .line 132
    .line 133
    const-wide/16 v20, 0x4000

    .line 134
    .line 135
    :goto_8
    or-long v2, v2, v20

    .line 136
    .line 137
    goto :goto_9

    .line 138
    :cond_9
    const-wide/16 v20, 0x2000

    .line 139
    .line 140
    goto :goto_8

    .line 141
    :cond_a
    :goto_9
    if-eqz v7, :cond_b

    .line 142
    .line 143
    goto :goto_a

    .line 144
    :cond_b
    move v7, v13

    .line 145
    goto :goto_b

    .line 146
    :cond_c
    :goto_a
    move/from16 v7, v17

    .line 147
    .line 148
    :goto_b
    const-wide/16 v20, 0x18

    .line 149
    .line 150
    and-long v22, v2, v20

    .line 151
    .line 152
    cmp-long v11, v22, v4

    .line 153
    .line 154
    const/16 v22, 0x0

    .line 155
    .line 156
    if-eqz v11, :cond_13

    .line 157
    .line 158
    if-nez v8, :cond_d

    .line 159
    .line 160
    const/16 v23, 0x1

    .line 161
    .line 162
    goto :goto_c

    .line 163
    :cond_d
    move/from16 v23, v17

    .line 164
    .line 165
    :goto_c
    invoke-static {v8}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 166
    .line 167
    .line 168
    move-result v24

    .line 169
    move-wide/from16 v25, v4

    .line 170
    .line 171
    iget-object v4, v1, Lq8/N6;->Y:Lcom/apple/android/music/common/views/CustomTextView;

    .line 172
    .line 173
    invoke-virtual {v4}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 174
    .line 175
    .line 176
    move-result-object v4

    .line 177
    const v5, 0x7f14024d

    .line 178
    .line 179
    .line 180
    move-wide/from16 v27, v9

    .line 181
    .line 182
    filled-new-array {v8}, [Ljava/lang/Object;

    .line 183
    .line 184
    .line 185
    move-result-object v9

    .line 186
    invoke-virtual {v4, v5, v9}, Landroid/content/res/Resources;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 187
    .line 188
    .line 189
    move-result-object v4

    .line 190
    if-eqz v11, :cond_f

    .line 191
    .line 192
    if-eqz v23, :cond_e

    .line 193
    .line 194
    const-wide/16 v9, 0x400

    .line 195
    .line 196
    :goto_d
    or-long/2addr v2, v9

    .line 197
    goto :goto_e

    .line 198
    :cond_e
    const-wide/16 v9, 0x200

    .line 199
    .line 200
    goto :goto_d

    .line 201
    :cond_f
    :goto_e
    and-long v9, v2, v20

    .line 202
    .line 203
    cmp-long v5, v9, v25

    .line 204
    .line 205
    if-eqz v5, :cond_11

    .line 206
    .line 207
    if-eqz v24, :cond_10

    .line 208
    .line 209
    const-wide/16 v9, 0x100

    .line 210
    .line 211
    :goto_f
    or-long/2addr v2, v9

    .line 212
    goto :goto_10

    .line 213
    :cond_10
    const-wide/16 v9, 0x80

    .line 214
    .line 215
    goto :goto_f

    .line 216
    :cond_11
    :goto_10
    if-eqz v24, :cond_12

    .line 217
    .line 218
    goto :goto_11

    .line 219
    :cond_12
    move/from16 v13, v17

    .line 220
    .line 221
    :goto_11
    move/from16 v17, v23

    .line 222
    .line 223
    goto :goto_12

    .line 224
    :cond_13
    move-wide/from16 v25, v4

    .line 225
    .line 226
    move-wide/from16 v27, v9

    .line 227
    .line 228
    move/from16 v13, v17

    .line 229
    .line 230
    move-object/from16 v4, v22

    .line 231
    .line 232
    :goto_12
    and-long v9, v2, v20

    .line 233
    .line 234
    cmp-long v5, v9, v25

    .line 235
    .line 236
    if-eqz v5, :cond_15

    .line 237
    .line 238
    if-eqz v17, :cond_14

    .line 239
    .line 240
    const-string v8, ""

    .line 241
    .line 242
    :cond_14
    invoke-static {v8}, Landroid/text/Html;->fromHtml(Ljava/lang/String;)Landroid/text/Spanned;

    .line 243
    .line 244
    .line 245
    move-result-object v22

    .line 246
    :cond_15
    move-object/from16 v8, v22

    .line 247
    .line 248
    and-long v9, v2, v18

    .line 249
    .line 250
    cmp-long v9, v9, v25

    .line 251
    .line 252
    if-eqz v9, :cond_16

    .line 253
    .line 254
    iget-object v9, v1, Lq8/N6;->X:Landroid/view/View;

    .line 255
    .line 256
    invoke-virtual {v9, v7}, Landroid/view/View;->setVisibility(I)V

    .line 257
    .line 258
    .line 259
    :cond_16
    if-eqz v5, :cond_18

    .line 260
    .line 261
    sget v5, Landroidx/databinding/ViewDataBinding;->L:I

    .line 262
    .line 263
    const/4 v7, 0x4

    .line 264
    if-lt v5, v7, :cond_17

    .line 265
    .line 266
    iget-object v5, v1, Lq8/N6;->Y:Lcom/apple/android/music/common/views/CustomTextView;

    .line 267
    .line 268
    invoke-virtual {v5, v4}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 269
    .line 270
    .line 271
    :cond_17
    iget-object v4, v1, Lq8/N6;->Y:Lcom/apple/android/music/common/views/CustomTextView;

    .line 272
    .line 273
    invoke-static {v4, v8}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 274
    .line 275
    .line 276
    iget-object v4, v1, Lq8/N6;->Z:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 277
    .line 278
    invoke-virtual {v4, v13}, Landroid/view/View;->setVisibility(I)V

    .line 279
    .line 280
    .line 281
    :cond_18
    and-long v4, v2, v27

    .line 282
    .line 283
    cmp-long v4, v4, v25

    .line 284
    .line 285
    if-eqz v4, :cond_19

    .line 286
    .line 287
    iget-object v4, v1, Lq8/N6;->Y:Lcom/apple/android/music/common/views/CustomTextView;

    .line 288
    .line 289
    invoke-static {v4, v12, v14}, Lq8/G0;->A(Landroid/view/View;FF)V

    .line 290
    .line 291
    .line 292
    iget-object v4, v1, Lq8/N6;->a0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 293
    .line 294
    invoke-static {v4, v12, v0}, Lq8/G0;->B(Landroid/view/View;FF)V

    .line 295
    .line 296
    .line 297
    :cond_19
    and-long/2addr v2, v15

    .line 298
    cmp-long v0, v2, v25

    .line 299
    .line 300
    if-eqz v0, :cond_1a

    .line 301
    .line 302
    iget-object v0, v1, Lq8/N6;->a0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 303
    .line 304
    invoke-virtual {v0, v6}, Landroid/view/View;->setVisibility(I)V

    .line 305
    .line 306
    .line 307
    :cond_1a
    return-void

    .line 308
    :catchall_0
    move-exception v0

    .line 309
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 310
    throw v0
.end method

.method public final v()Z
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-wide v0, p0, Lq8/O6;->f0:J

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
    iput-wide v0, p0, Lq8/O6;->f0:J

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
