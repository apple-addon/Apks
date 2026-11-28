.class public final Lq8/S1;
.super Lq8/R1;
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
    .locals 2

    .line 1
    const/16 v0, 0x16e

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-ne v0, p1, :cond_0

    .line 5
    .line 6
    check-cast p2, Ljava/lang/String;

    .line 7
    .line 8
    invoke-virtual {p0, p2}, Lq8/S1;->q0(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    return v1

    .line 12
    :cond_0
    const/16 v0, 0xe7

    .line 13
    .line 14
    if-ne v0, p1, :cond_1

    .line 15
    .line 16
    check-cast p2, Ljava/lang/Boolean;

    .line 17
    .line 18
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 19
    .line 20
    .line 21
    move-result p1

    .line 22
    invoke-virtual {p0, p1}, Lq8/S1;->o0(Z)V

    .line 23
    .line 24
    .line 25
    return v1

    .line 26
    :cond_1
    const/16 v0, 0x119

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
    invoke-virtual {p0, p1}, Lq8/S1;->p0(I)V

    .line 37
    .line 38
    .line 39
    return v1

    .line 40
    :cond_2
    const/4 p0, 0x0

    .line 41
    return p0
.end method

.method public final l()V
    .locals 22

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v2, v1, Lq8/S1;->f0:J

    .line 5
    .line 6
    const-wide/16 v4, 0x0

    .line 7
    .line 8
    iput-wide v4, v1, Lq8/S1;->f0:J

    .line 9
    .line 10
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    iget-object v0, v1, Lq8/R1;->e0:Ljava/lang/String;

    .line 12
    .line 13
    iget-boolean v6, v1, Lq8/R1;->c0:Z

    .line 14
    .line 15
    iget v7, v1, Lq8/R1;->d0:I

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
    const/4 v11, 0x0

    .line 24
    if-eqz v10, :cond_1

    .line 25
    .line 26
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 27
    .line 28
    .line 29
    move-result v12

    .line 30
    xor-int/lit8 v13, v12, 0x1

    .line 31
    .line 32
    if-eqz v10, :cond_2

    .line 33
    .line 34
    if-nez v12, :cond_0

    .line 35
    .line 36
    const-wide/32 v14, 0x8800

    .line 37
    .line 38
    .line 39
    :goto_0
    or-long/2addr v2, v14

    .line 40
    goto :goto_1

    .line 41
    :cond_0
    const-wide/16 v14, 0x4400

    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_1
    move v13, v11

    .line 45
    :cond_2
    :goto_1
    const-wide/16 v14, 0xa

    .line 46
    .line 47
    and-long v16, v2, v14

    .line 48
    .line 49
    cmp-long v10, v16, v4

    .line 50
    .line 51
    const/4 v12, 0x0

    .line 52
    const/16 v16, 0x0

    .line 53
    .line 54
    if-eqz v10, :cond_9

    .line 55
    .line 56
    if-eqz v10, :cond_4

    .line 57
    .line 58
    if-eqz v6, :cond_3

    .line 59
    .line 60
    const-wide/16 v10, 0x22a0

    .line 61
    .line 62
    :goto_2
    or-long/2addr v2, v10

    .line 63
    goto :goto_3

    .line 64
    :cond_3
    const-wide/16 v10, 0x1150

    .line 65
    .line 66
    goto :goto_2

    .line 67
    :cond_4
    :goto_3
    iget-object v10, v1, Lq8/R1;->a0:Landroid/widget/FrameLayout;

    .line 68
    .line 69
    invoke-virtual {v10}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 70
    .line 71
    .line 72
    move-result-object v10

    .line 73
    if-eqz v6, :cond_5

    .line 74
    .line 75
    const v11, 0x7f0700e6

    .line 76
    .line 77
    .line 78
    :goto_4
    invoke-virtual {v10, v11}, Landroid/content/res/Resources;->getDimension(I)F

    .line 79
    .line 80
    .line 81
    move-result v10

    .line 82
    goto :goto_5

    .line 83
    :cond_5
    const v11, 0x7f070578

    .line 84
    .line 85
    .line 86
    goto :goto_4

    .line 87
    :goto_5
    const v11, 0x7f060452

    .line 88
    .line 89
    .line 90
    move-wide/from16 v17, v4

    .line 91
    .line 92
    iget-object v4, v1, Lq8/R1;->Z:Landroid/widget/ImageView;

    .line 93
    .line 94
    if-eqz v6, :cond_6

    .line 95
    .line 96
    invoke-static {v4, v11}, Landroidx/databinding/ViewDataBinding;->p(Landroid/view/View;I)I

    .line 97
    .line 98
    .line 99
    move-result v4

    .line 100
    goto :goto_6

    .line 101
    :cond_6
    const v5, 0x7f06010f

    .line 102
    .line 103
    .line 104
    invoke-static {v4, v5}, Landroidx/databinding/ViewDataBinding;->p(Landroid/view/View;I)I

    .line 105
    .line 106
    .line 107
    move-result v4

    .line 108
    :goto_6
    if-eqz v6, :cond_7

    .line 109
    .line 110
    iget-object v5, v1, Lq8/R1;->X:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 111
    .line 112
    invoke-virtual {v5}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 113
    .line 114
    .line 115
    move-result-object v5

    .line 116
    move-wide/from16 v19, v8

    .line 117
    .line 118
    const v8, 0x7f080404

    .line 119
    .line 120
    .line 121
    invoke-static {v5, v8}, LBj/a;->f(Landroid/content/Context;I)Landroid/graphics/drawable/Drawable;

    .line 122
    .line 123
    .line 124
    move-result-object v5

    .line 125
    invoke-virtual {v5}, Landroid/graphics/drawable/Drawable;->getConstantState()Landroid/graphics/drawable/Drawable$ConstantState;

    .line 126
    .line 127
    .line 128
    move-result-object v5

    .line 129
    invoke-virtual {v5}, Landroid/graphics/drawable/Drawable$ConstantState;->newDrawable()Landroid/graphics/drawable/Drawable;

    .line 130
    .line 131
    .line 132
    move-result-object v5

    .line 133
    invoke-virtual {v5}, Landroid/graphics/drawable/Drawable;->mutate()Landroid/graphics/drawable/Drawable;

    .line 134
    .line 135
    .line 136
    move-result-object v5

    .line 137
    goto :goto_7

    .line 138
    :cond_7
    move-wide/from16 v19, v8

    .line 139
    .line 140
    iget-object v5, v1, Lq8/R1;->X:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 141
    .line 142
    invoke-virtual {v5}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 143
    .line 144
    .line 145
    move-result-object v5

    .line 146
    const v8, 0x7f080403

    .line 147
    .line 148
    .line 149
    invoke-static {v5, v8}, LBj/a;->f(Landroid/content/Context;I)Landroid/graphics/drawable/Drawable;

    .line 150
    .line 151
    .line 152
    move-result-object v5

    .line 153
    :goto_7
    if-eqz v6, :cond_8

    .line 154
    .line 155
    iget-object v6, v1, Lq8/R1;->Y:Lcom/apple/android/music/common/views/CustomTextView;

    .line 156
    .line 157
    invoke-static {v6, v11}, Landroidx/databinding/ViewDataBinding;->p(Landroid/view/View;I)I

    .line 158
    .line 159
    .line 160
    move-result v6

    .line 161
    :goto_8
    move v11, v6

    .line 162
    goto :goto_9

    .line 163
    :cond_8
    iget-object v6, v1, Lq8/R1;->Y:Lcom/apple/android/music/common/views/CustomTextView;

    .line 164
    .line 165
    const v8, 0x7f06043b

    .line 166
    .line 167
    .line 168
    invoke-static {v6, v8}, Landroidx/databinding/ViewDataBinding;->p(Landroid/view/View;I)I

    .line 169
    .line 170
    .line 171
    move-result v6

    .line 172
    goto :goto_8

    .line 173
    :goto_9
    move/from16 v21, v11

    .line 174
    .line 175
    move v11, v4

    .line 176
    move/from16 v4, v21

    .line 177
    .line 178
    goto :goto_a

    .line 179
    :cond_9
    move-wide/from16 v17, v4

    .line 180
    .line 181
    move-wide/from16 v19, v8

    .line 182
    .line 183
    move v4, v11

    .line 184
    move v10, v12

    .line 185
    move-object/from16 v5, v16

    .line 186
    .line 187
    :goto_a
    const-wide/16 v8, 0xc

    .line 188
    .line 189
    and-long/2addr v8, v2

    .line 190
    cmp-long v6, v8, v17

    .line 191
    .line 192
    and-long v8, v2, v19

    .line 193
    .line 194
    cmp-long v8, v8, v17

    .line 195
    .line 196
    if-eqz v8, :cond_c

    .line 197
    .line 198
    const v9, 0x7f1408ce

    .line 199
    .line 200
    .line 201
    if-eqz v13, :cond_a

    .line 202
    .line 203
    move-object/from16 v16, v0

    .line 204
    .line 205
    move-wide/from16 v19, v14

    .line 206
    .line 207
    goto :goto_b

    .line 208
    :cond_a
    move-wide/from16 v19, v14

    .line 209
    .line 210
    iget-object v14, v1, Lq8/R1;->Y:Lcom/apple/android/music/common/views/CustomTextView;

    .line 211
    .line 212
    invoke-virtual {v14}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 213
    .line 214
    .line 215
    move-result-object v14

    .line 216
    invoke-virtual {v14, v9}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 217
    .line 218
    .line 219
    move-result-object v14

    .line 220
    move-object/from16 v16, v14

    .line 221
    .line 222
    :goto_b
    if-eqz v13, :cond_b

    .line 223
    .line 224
    goto :goto_c

    .line 225
    :cond_b
    iget-object v0, v1, Lq8/R1;->b0:Lcom/apple/android/music/common/views/CustomSearchView;

    .line 226
    .line 227
    invoke-virtual {v0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 228
    .line 229
    .line 230
    move-result-object v0

    .line 231
    invoke-virtual {v0, v9}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 232
    .line 233
    .line 234
    move-result-object v0

    .line 235
    :goto_c
    move-object v9, v0

    .line 236
    move-object/from16 v0, v16

    .line 237
    .line 238
    goto :goto_d

    .line 239
    :cond_c
    move-wide/from16 v19, v14

    .line 240
    .line 241
    move-object/from16 v0, v16

    .line 242
    .line 243
    move-object v9, v0

    .line 244
    :goto_d
    and-long v2, v2, v19

    .line 245
    .line 246
    cmp-long v2, v2, v17

    .line 247
    .line 248
    if-eqz v2, :cond_d

    .line 249
    .line 250
    iget-object v2, v1, Lq8/R1;->X:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 251
    .line 252
    invoke-virtual {v2, v5}, Landroid/view/View;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 253
    .line 254
    .line 255
    iget-object v2, v1, Lq8/R1;->Y:Lcom/apple/android/music/common/views/CustomTextView;

    .line 256
    .line 257
    invoke-virtual {v2, v4}, Landroid/widget/TextView;->setTextColor(I)V

    .line 258
    .line 259
    .line 260
    iget-object v2, v1, Lq8/R1;->a0:Landroid/widget/FrameLayout;

    .line 261
    .line 262
    invoke-static {v2, v12, v10}, Lq8/G0;->A(Landroid/view/View;FF)V

    .line 263
    .line 264
    .line 265
    sget v2, Landroidx/databinding/ViewDataBinding;->L:I

    .line 266
    .line 267
    const/16 v3, 0x15

    .line 268
    .line 269
    if-lt v2, v3, :cond_d

    .line 270
    .line 271
    iget-object v2, v1, Lq8/R1;->Z:Landroid/widget/ImageView;

    .line 272
    .line 273
    invoke-static {v11}, Landroid/content/res/ColorStateList;->valueOf(I)Landroid/content/res/ColorStateList;

    .line 274
    .line 275
    .line 276
    move-result-object v3

    .line 277
    invoke-virtual {v2, v3}, Landroid/widget/ImageView;->setImageTintList(Landroid/content/res/ColorStateList;)V

    .line 278
    .line 279
    .line 280
    :cond_d
    if-eqz v8, :cond_f

    .line 281
    .line 282
    sget v2, Landroidx/databinding/ViewDataBinding;->L:I

    .line 283
    .line 284
    const/4 v3, 0x4

    .line 285
    if-lt v2, v3, :cond_e

    .line 286
    .line 287
    iget-object v2, v1, Lq8/R1;->Y:Lcom/apple/android/music/common/views/CustomTextView;

    .line 288
    .line 289
    invoke-virtual {v2, v0}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 290
    .line 291
    .line 292
    iget-object v2, v1, Lq8/R1;->b0:Lcom/apple/android/music/common/views/CustomSearchView;

    .line 293
    .line 294
    invoke-virtual {v2, v9}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 295
    .line 296
    .line 297
    :cond_e
    iget-object v2, v1, Lq8/R1;->Y:Lcom/apple/android/music/common/views/CustomTextView;

    .line 298
    .line 299
    invoke-static {v2, v0}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 300
    .line 301
    .line 302
    iget-object v0, v1, Lq8/R1;->b0:Lcom/apple/android/music/common/views/CustomSearchView;

    .line 303
    .line 304
    invoke-virtual {v0, v9}, Landroidx/appcompat/widget/SearchView;->setQueryHint(Ljava/lang/CharSequence;)V

    .line 305
    .line 306
    .line 307
    :cond_f
    if-eqz v6, :cond_10

    .line 308
    .line 309
    iget-object v0, v1, Lq8/R1;->a0:Landroid/widget/FrameLayout;

    .line 310
    .line 311
    int-to-float v1, v7

    .line 312
    invoke-static {v0, v1}, LI2/f;->f(Landroid/view/View;F)V

    .line 313
    .line 314
    .line 315
    :cond_10
    return-void

    .line 316
    :catchall_0
    move-exception v0

    .line 317
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 318
    throw v0
.end method

.method public final o0(Z)V
    .locals 4

    .line 1
    iput-boolean p1, p0, Lq8/R1;->c0:Z

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/S1;->f0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x2

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/S1;->f0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    const/16 p1, 0xe7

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

.method public final p0(I)V
    .locals 4

    .line 1
    iput p1, p0, Lq8/R1;->d0:I

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/S1;->f0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x4

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/S1;->f0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    const/16 p1, 0x119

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

.method public final q0(Ljava/lang/String;)V
    .locals 4

    .line 1
    iput-object p1, p0, Lq8/R1;->e0:Ljava/lang/String;

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/S1;->f0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x1

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/S1;->f0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    const/16 p1, 0x16e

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
    iget-wide v0, p0, Lq8/S1;->f0:J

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
    iput-wide v0, p0, Lq8/S1;->f0:J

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
