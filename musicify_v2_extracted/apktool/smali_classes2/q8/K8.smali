.class public final Lq8/K8;
.super Lq8/J8;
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
    .locals 4

    .line 1
    const/4 v0, 0x1

    .line 2
    const/16 v1, 0x198

    .line 3
    .line 4
    if-ne v1, p1, :cond_0

    .line 5
    .line 6
    check-cast p2, Ljava/lang/Integer;

    .line 7
    .line 8
    iput-object p2, p0, Lq8/J8;->f0:Ljava/lang/Integer;

    .line 9
    .line 10
    monitor-enter p0

    .line 11
    :try_start_0
    iget-wide p1, p0, Lq8/K8;->g0:J

    .line 12
    .line 13
    const-wide/16 v2, 0x1

    .line 14
    .line 15
    or-long/2addr p1, v2

    .line 16
    iput-wide p1, p0, Lq8/K8;->g0:J

    .line 17
    .line 18
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 19
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 23
    .line 24
    .line 25
    return v0

    .line 26
    :catchall_0
    move-exception p1

    .line 27
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 28
    throw p1

    .line 29
    :cond_0
    const/16 v1, 0x26

    .line 30
    .line 31
    if-ne v1, p1, :cond_1

    .line 32
    .line 33
    check-cast p2, Ljava/lang/Integer;

    .line 34
    .line 35
    iput-object p2, p0, Lq8/J8;->d0:Ljava/lang/Integer;

    .line 36
    .line 37
    monitor-enter p0

    .line 38
    :try_start_2
    iget-wide p1, p0, Lq8/K8;->g0:J

    .line 39
    .line 40
    const-wide/16 v2, 0x2

    .line 41
    .line 42
    or-long/2addr p1, v2

    .line 43
    iput-wide p1, p0, Lq8/K8;->g0:J

    .line 44
    .line 45
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 46
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 47
    .line 48
    .line 49
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 50
    .line 51
    .line 52
    return v0

    .line 53
    :catchall_1
    move-exception p1

    .line 54
    :try_start_3
    monitor-exit p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 55
    throw p1

    .line 56
    :cond_1
    const/16 v1, 0x1af

    .line 57
    .line 58
    if-ne v1, p1, :cond_2

    .line 59
    .line 60
    check-cast p2, Ljava/lang/Integer;

    .line 61
    .line 62
    iput-object p2, p0, Lq8/J8;->c0:Ljava/lang/Integer;

    .line 63
    .line 64
    monitor-enter p0

    .line 65
    :try_start_4
    iget-wide p1, p0, Lq8/K8;->g0:J

    .line 66
    .line 67
    const-wide/16 v2, 0x4

    .line 68
    .line 69
    or-long/2addr p1, v2

    .line 70
    iput-wide p1, p0, Lq8/K8;->g0:J

    .line 71
    .line 72
    monitor-exit p0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 73
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 74
    .line 75
    .line 76
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 77
    .line 78
    .line 79
    return v0

    .line 80
    :catchall_2
    move-exception p1

    .line 81
    :try_start_5
    monitor-exit p0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    .line 82
    throw p1

    .line 83
    :cond_2
    const/16 v1, 0x109

    .line 84
    .line 85
    if-ne v1, p1, :cond_3

    .line 86
    .line 87
    check-cast p2, Ljava/lang/Boolean;

    .line 88
    .line 89
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 90
    .line 91
    .line 92
    move-result p1

    .line 93
    iput-boolean p1, p0, Lq8/J8;->e0:Z

    .line 94
    .line 95
    monitor-enter p0

    .line 96
    :try_start_6
    iget-wide p1, p0, Lq8/K8;->g0:J

    .line 97
    .line 98
    const-wide/16 v2, 0x8

    .line 99
    .line 100
    or-long/2addr p1, v2

    .line 101
    iput-wide p1, p0, Lq8/K8;->g0:J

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
    const/16 v1, 0x1b9

    .line 115
    .line 116
    if-ne v1, p1, :cond_4

    .line 117
    .line 118
    check-cast p2, Ljava/lang/String;

    .line 119
    .line 120
    iput-object p2, p0, Lq8/J8;->b0:Ljava/lang/String;

    .line 121
    .line 122
    monitor-enter p0

    .line 123
    :try_start_8
    iget-wide p1, p0, Lq8/K8;->g0:J

    .line 124
    .line 125
    const-wide/16 v2, 0x10

    .line 126
    .line 127
    or-long/2addr p1, v2

    .line 128
    iput-wide p1, p0, Lq8/K8;->g0:J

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
    const/4 p0, 0x0

    .line 142
    return p0
.end method

.method public final l()V
    .locals 27

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v2, v1, Lq8/K8;->g0:J

    .line 5
    .line 6
    const-wide/16 v4, 0x0

    .line 7
    .line 8
    iput-wide v4, v1, Lq8/K8;->g0:J

    .line 9
    .line 10
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    iget-object v0, v1, Lq8/J8;->f0:Ljava/lang/Integer;

    .line 12
    .line 13
    iget-object v6, v1, Lq8/J8;->d0:Ljava/lang/Integer;

    .line 14
    .line 15
    iget-object v7, v1, Lq8/J8;->c0:Ljava/lang/Integer;

    .line 16
    .line 17
    iget-boolean v8, v1, Lq8/J8;->e0:Z

    .line 18
    .line 19
    iget-object v9, v1, Lq8/J8;->b0:Ljava/lang/String;

    .line 20
    .line 21
    const-wide/16 v10, 0x21

    .line 22
    .line 23
    and-long v12, v2, v10

    .line 24
    .line 25
    cmp-long v12, v12, v4

    .line 26
    .line 27
    const/4 v13, 0x4

    .line 28
    const/4 v14, 0x1

    .line 29
    const/4 v15, 0x0

    .line 30
    if-eqz v12, :cond_9

    .line 31
    .line 32
    invoke-static {v0}, Landroidx/databinding/ViewDataBinding;->e0(Ljava/lang/Integer;)I

    .line 33
    .line 34
    .line 35
    move-result v16

    .line 36
    if-eqz v0, :cond_0

    .line 37
    .line 38
    move v0, v14

    .line 39
    goto :goto_0

    .line 40
    :cond_0
    move v0, v15

    .line 41
    :goto_0
    if-eqz v12, :cond_2

    .line 42
    .line 43
    if-eqz v0, :cond_1

    .line 44
    .line 45
    const-wide/16 v17, 0x200

    .line 46
    .line 47
    :goto_1
    or-long v2, v2, v17

    .line 48
    .line 49
    goto :goto_2

    .line 50
    :cond_1
    const-wide/16 v17, 0x100

    .line 51
    .line 52
    goto :goto_1

    .line 53
    :cond_2
    :goto_2
    if-nez v16, :cond_3

    .line 54
    .line 55
    move v12, v14

    .line 56
    goto :goto_3

    .line 57
    :cond_3
    move v12, v15

    .line 58
    :goto_3
    if-eqz v0, :cond_4

    .line 59
    .line 60
    move v0, v15

    .line 61
    goto :goto_4

    .line 62
    :cond_4
    move v0, v13

    .line 63
    :goto_4
    and-long v16, v2, v10

    .line 64
    .line 65
    cmp-long v16, v16, v4

    .line 66
    .line 67
    if-eqz v16, :cond_6

    .line 68
    .line 69
    if-eqz v12, :cond_5

    .line 70
    .line 71
    const-wide/32 v16, 0x8080

    .line 72
    .line 73
    .line 74
    :goto_5
    or-long v2, v2, v16

    .line 75
    .line 76
    goto :goto_6

    .line 77
    :cond_5
    const-wide/16 v16, 0x4040

    .line 78
    .line 79
    goto :goto_5

    .line 80
    :cond_6
    :goto_6
    move-wide/from16 v16, v4

    .line 81
    .line 82
    iget-object v4, v1, Lq8/J8;->a0:Lcom/apple/android/music/common/views/TintableImageView;

    .line 83
    .line 84
    invoke-virtual {v4}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 85
    .line 86
    .line 87
    move-result-object v4

    .line 88
    if-eqz v12, :cond_7

    .line 89
    .line 90
    const v5, 0x7f0804cb

    .line 91
    .line 92
    .line 93
    :goto_7
    invoke-static {v4, v5}, LBj/a;->f(Landroid/content/Context;I)Landroid/graphics/drawable/Drawable;

    .line 94
    .line 95
    .line 96
    move-result-object v4

    .line 97
    goto :goto_8

    .line 98
    :cond_7
    const v5, 0x7f0804ca

    .line 99
    .line 100
    .line 101
    goto :goto_7

    .line 102
    :goto_8
    iget-object v5, v1, Lq8/J8;->a0:Lcom/apple/android/music/common/views/TintableImageView;

    .line 103
    .line 104
    invoke-virtual {v5}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 105
    .line 106
    .line 107
    move-result-object v5

    .line 108
    if-eqz v12, :cond_8

    .line 109
    .line 110
    const v12, 0x7f140248

    .line 111
    .line 112
    .line 113
    :goto_9
    invoke-virtual {v5, v12}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 114
    .line 115
    .line 116
    move-result-object v5

    .line 117
    goto :goto_a

    .line 118
    :cond_8
    const v12, 0x7f140249

    .line 119
    .line 120
    .line 121
    goto :goto_9

    .line 122
    :cond_9
    move-wide/from16 v16, v4

    .line 123
    .line 124
    const/4 v4, 0x0

    .line 125
    move-object v5, v4

    .line 126
    move v0, v15

    .line 127
    :goto_a
    const-wide/16 v18, 0x22

    .line 128
    .line 129
    and-long v20, v2, v18

    .line 130
    .line 131
    cmp-long v12, v20, v16

    .line 132
    .line 133
    if-eqz v12, :cond_c

    .line 134
    .line 135
    invoke-static {v6}, Landroidx/databinding/ViewDataBinding;->e0(Ljava/lang/Integer;)I

    .line 136
    .line 137
    .line 138
    move-result v6

    .line 139
    if-nez v6, :cond_a

    .line 140
    .line 141
    move/from16 v20, v14

    .line 142
    .line 143
    goto :goto_b

    .line 144
    :cond_a
    move/from16 v20, v15

    .line 145
    .line 146
    :goto_b
    if-eqz v12, :cond_d

    .line 147
    .line 148
    if-eqz v20, :cond_b

    .line 149
    .line 150
    const-wide/32 v21, 0x20000

    .line 151
    .line 152
    .line 153
    :goto_c
    or-long v2, v2, v21

    .line 154
    .line 155
    goto :goto_d

    .line 156
    :cond_b
    const-wide/32 v21, 0x10000

    .line 157
    .line 158
    .line 159
    goto :goto_c

    .line 160
    :cond_c
    move v6, v15

    .line 161
    move/from16 v20, v6

    .line 162
    .line 163
    :cond_d
    :goto_d
    const-wide/16 v21, 0x24

    .line 164
    .line 165
    and-long v23, v2, v21

    .line 166
    .line 167
    cmp-long v12, v23, v16

    .line 168
    .line 169
    if-eqz v12, :cond_10

    .line 170
    .line 171
    invoke-static {v7}, Landroidx/databinding/ViewDataBinding;->e0(Ljava/lang/Integer;)I

    .line 172
    .line 173
    .line 174
    move-result v7

    .line 175
    if-nez v7, :cond_e

    .line 176
    .line 177
    goto :goto_e

    .line 178
    :cond_e
    move v14, v15

    .line 179
    :goto_e
    if-eqz v12, :cond_11

    .line 180
    .line 181
    if-eqz v14, :cond_f

    .line 182
    .line 183
    const-wide/16 v23, 0x800

    .line 184
    .line 185
    :goto_f
    or-long v2, v2, v23

    .line 186
    .line 187
    goto :goto_10

    .line 188
    :cond_f
    const-wide/16 v23, 0x400

    .line 189
    .line 190
    goto :goto_f

    .line 191
    :cond_10
    move v7, v15

    .line 192
    move v14, v7

    .line 193
    :cond_11
    :goto_10
    const-wide/16 v23, 0x28

    .line 194
    .line 195
    and-long v25, v2, v23

    .line 196
    .line 197
    cmp-long v12, v25, v16

    .line 198
    .line 199
    if-eqz v12, :cond_15

    .line 200
    .line 201
    if-eqz v12, :cond_13

    .line 202
    .line 203
    if-eqz v8, :cond_12

    .line 204
    .line 205
    const-wide/16 v25, 0x2000

    .line 206
    .line 207
    :goto_11
    or-long v2, v2, v25

    .line 208
    .line 209
    goto :goto_12

    .line 210
    :cond_12
    const-wide/16 v25, 0x1000

    .line 211
    .line 212
    goto :goto_11

    .line 213
    :cond_13
    :goto_12
    if-eqz v8, :cond_14

    .line 214
    .line 215
    goto :goto_13

    .line 216
    :cond_14
    move v8, v13

    .line 217
    goto :goto_14

    .line 218
    :cond_15
    :goto_13
    move v8, v15

    .line 219
    :goto_14
    const-wide/16 v25, 0x30

    .line 220
    .line 221
    and-long v25, v2, v25

    .line 222
    .line 223
    cmp-long v12, v25, v16

    .line 224
    .line 225
    and-long v21, v2, v21

    .line 226
    .line 227
    cmp-long v21, v21, v16

    .line 228
    .line 229
    if-eqz v21, :cond_16

    .line 230
    .line 231
    if-eqz v14, :cond_17

    .line 232
    .line 233
    iget-object v7, v1, Lq8/J8;->Z:Lcom/apple/android/music/common/views/CustomTextView;

    .line 234
    .line 235
    const v14, 0x7f06010f

    .line 236
    .line 237
    .line 238
    invoke-static {v7, v14}, Landroidx/databinding/ViewDataBinding;->p(Landroid/view/View;I)I

    .line 239
    .line 240
    .line 241
    move-result v7

    .line 242
    goto :goto_15

    .line 243
    :cond_16
    move v7, v15

    .line 244
    :cond_17
    :goto_15
    and-long v18, v2, v18

    .line 245
    .line 246
    cmp-long v14, v18, v16

    .line 247
    .line 248
    if-eqz v14, :cond_19

    .line 249
    .line 250
    if-eqz v20, :cond_18

    .line 251
    .line 252
    iget-object v6, v1, Lq8/J8;->Z:Lcom/apple/android/music/common/views/CustomTextView;

    .line 253
    .line 254
    const v15, 0x7f060032

    .line 255
    .line 256
    .line 257
    invoke-static {v6, v15}, Landroidx/databinding/ViewDataBinding;->p(Landroid/view/View;I)I

    .line 258
    .line 259
    .line 260
    move-result v6

    .line 261
    :cond_18
    move v15, v6

    .line 262
    :cond_19
    and-long v18, v2, v23

    .line 263
    .line 264
    cmp-long v6, v18, v16

    .line 265
    .line 266
    if-eqz v6, :cond_1a

    .line 267
    .line 268
    iget-object v6, v1, Lq8/J8;->X:Lcom/apple/android/music/common/views/TintableImageView;

    .line 269
    .line 270
    invoke-virtual {v6, v8}, Landroid/view/View;->setVisibility(I)V

    .line 271
    .line 272
    .line 273
    :cond_1a
    if-eqz v21, :cond_1b

    .line 274
    .line 275
    iget-object v6, v1, Lq8/J8;->Z:Lcom/apple/android/music/common/views/CustomTextView;

    .line 276
    .line 277
    invoke-virtual {v6, v7}, Landroid/widget/TextView;->setTextColor(I)V

    .line 278
    .line 279
    .line 280
    :cond_1b
    if-eqz v12, :cond_1c

    .line 281
    .line 282
    iget-object v6, v1, Lq8/J8;->Z:Lcom/apple/android/music/common/views/CustomTextView;

    .line 283
    .line 284
    invoke-static {v6, v9}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 285
    .line 286
    .line 287
    :cond_1c
    if-eqz v14, :cond_1d

    .line 288
    .line 289
    iget-object v6, v1, Lq8/J8;->Z:Lcom/apple/android/music/common/views/CustomTextView;

    .line 290
    .line 291
    new-instance v7, Landroid/graphics/drawable/ColorDrawable;

    .line 292
    .line 293
    invoke-direct {v7, v15}, Landroid/graphics/drawable/ColorDrawable;-><init>(I)V

    .line 294
    .line 295
    .line 296
    invoke-virtual {v6, v7}, Landroid/view/View;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 297
    .line 298
    .line 299
    :cond_1d
    and-long/2addr v2, v10

    .line 300
    cmp-long v2, v2, v16

    .line 301
    .line 302
    if-eqz v2, :cond_1e

    .line 303
    .line 304
    iget-object v2, v1, Lq8/J8;->a0:Lcom/apple/android/music/common/views/TintableImageView;

    .line 305
    .line 306
    invoke-virtual {v2, v0}, Landroid/view/View;->setVisibility(I)V

    .line 307
    .line 308
    .line 309
    iget-object v0, v1, Lq8/J8;->a0:Lcom/apple/android/music/common/views/TintableImageView;

    .line 310
    .line 311
    invoke-virtual {v0, v4}, Lq/o;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 312
    .line 313
    .line 314
    sget v0, Landroidx/databinding/ViewDataBinding;->L:I

    .line 315
    .line 316
    if-lt v0, v13, :cond_1e

    .line 317
    .line 318
    iget-object v0, v1, Lq8/J8;->a0:Lcom/apple/android/music/common/views/TintableImageView;

    .line 319
    .line 320
    invoke-virtual {v0, v5}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 321
    .line 322
    .line 323
    :cond_1e
    return-void

    .line 324
    :catchall_0
    move-exception v0

    .line 325
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 326
    throw v0
.end method

.method public final v()Z
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-wide v0, p0, Lq8/K8;->g0:J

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
    iput-wide v0, p0, Lq8/K8;->g0:J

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
