.class public final Lq8/y7;
.super Lq8/x7;
.source "MusicApp"


# instance fields
.field public final f0:Landroid/widget/FrameLayout;

.field public final g0:Landroidx/constraintlayout/widget/ConstraintLayout;

.field public h0:J


# direct methods
.method public constructor <init>(Landroidx/databinding/f;Landroid/view/View;)V
    .locals 11

    .line 1
    const/16 v0, 0x8

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-static {p1, p2, v0, v1, v1}, Landroidx/databinding/ViewDataBinding;->C(Landroidx/databinding/f;Landroid/view/View;ILandroidx/databinding/ViewDataBinding$f;Landroid/util/SparseIntArray;)[Ljava/lang/Object;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    const/4 v2, 0x5

    .line 9
    aget-object v2, v0, v2

    .line 10
    .line 11
    move-object v5, v2

    .line 12
    check-cast v5, Landroid/widget/ImageView;

    .line 13
    .line 14
    const/4 v2, 0x7

    .line 15
    aget-object v2, v0, v2

    .line 16
    .line 17
    move-object v7, v2

    .line 18
    check-cast v7, Lcom/apple/android/music/common/CustomImageView;

    .line 19
    .line 20
    const/4 v2, 0x6

    .line 21
    aget-object v2, v0, v2

    .line 22
    .line 23
    move-object v8, v2

    .line 24
    check-cast v8, Lcom/apple/android/music/common/views/CustomTextView;

    .line 25
    .line 26
    const/4 v2, 0x1

    .line 27
    aget-object v2, v0, v2

    .line 28
    .line 29
    move-object v9, v2

    .line 30
    check-cast v9, Lcom/apple/android/music/common/views/CustomTextView;

    .line 31
    .line 32
    const/4 v2, 0x3

    .line 33
    aget-object v2, v0, v2

    .line 34
    .line 35
    move-object v10, v2

    .line 36
    check-cast v10, Lcom/apple/android/music/common/views/CustomTextView;

    .line 37
    .line 38
    move-object v3, p0

    .line 39
    move-object v6, p1

    .line 40
    move-object v4, p2

    .line 41
    invoke-direct/range {v3 .. v10}, Lq8/x7;-><init>(Landroid/view/View;Landroid/widget/ImageView;Landroidx/databinding/f;Lcom/apple/android/music/common/CustomImageView;Lcom/apple/android/music/common/views/CustomTextView;Lcom/apple/android/music/common/views/CustomTextView;Lcom/apple/android/music/common/views/CustomTextView;)V

    .line 42
    .line 43
    .line 44
    const-wide/16 p0, -0x1

    .line 45
    .line 46
    iput-wide p0, v3, Lq8/y7;->h0:J

    .line 47
    .line 48
    iget-object p0, v3, Lq8/x7;->X:Landroid/widget/ImageView;

    .line 49
    .line 50
    invoke-virtual {p0, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    iget-object p0, v3, Lq8/x7;->Y:Lcom/apple/android/music/common/CustomImageView;

    .line 54
    .line 55
    invoke-virtual {p0, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 56
    .line 57
    .line 58
    const/4 p0, 0x0

    .line 59
    aget-object p0, v0, p0

    .line 60
    .line 61
    check-cast p0, Landroid/widget/FrameLayout;

    .line 62
    .line 63
    invoke-virtual {p0, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 64
    .line 65
    .line 66
    const/4 p0, 0x2

    .line 67
    aget-object p0, v0, p0

    .line 68
    .line 69
    check-cast p0, Landroid/widget/FrameLayout;

    .line 70
    .line 71
    iput-object p0, v3, Lq8/y7;->f0:Landroid/widget/FrameLayout;

    .line 72
    .line 73
    invoke-virtual {p0, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 74
    .line 75
    .line 76
    const/4 p0, 0x4

    .line 77
    aget-object p0, v0, p0

    .line 78
    .line 79
    check-cast p0, Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 80
    .line 81
    iput-object p0, v3, Lq8/y7;->g0:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 82
    .line 83
    invoke-virtual {p0, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 84
    .line 85
    .line 86
    iget-object p0, v3, Lq8/x7;->Z:Lcom/apple/android/music/common/views/CustomTextView;

    .line 87
    .line 88
    invoke-virtual {p0, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 89
    .line 90
    .line 91
    iget-object p0, v3, Lq8/x7;->a0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 92
    .line 93
    invoke-virtual {p0, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 94
    .line 95
    .line 96
    iget-object p0, v3, Lq8/x7;->b0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 97
    .line 98
    invoke-virtual {p0, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 99
    .line 100
    .line 101
    const p0, 0x7f0a02dc

    .line 102
    .line 103
    .line 104
    invoke-virtual {v4, p0, v3}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 105
    .line 106
    .line 107
    invoke-virtual {v3}, Lq8/y7;->x()V

    .line 108
    .line 109
    .line 110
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
    .locals 2

    .line 1
    const/16 v0, 0x137

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-ne v0, p1, :cond_0

    .line 5
    .line 6
    check-cast p2, La8/d$a;

    .line 7
    .line 8
    iput-object p2, p0, Lq8/x7;->d0:La8/d$a;

    .line 9
    .line 10
    return v1

    .line 11
    :cond_0
    const/16 v0, 0x122

    .line 12
    .line 13
    if-ne v0, p1, :cond_1

    .line 14
    .line 15
    check-cast p2, La8/a;

    .line 16
    .line 17
    invoke-virtual {p0, p2}, Lq8/y7;->o0(La8/a;)V

    .line 18
    .line 19
    .line 20
    return v1

    .line 21
    :cond_1
    const/4 p0, 0x0

    .line 22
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
    iget-wide v2, v1, Lq8/y7;->h0:J

    .line 5
    .line 6
    const-wide/16 v4, 0x0

    .line 7
    .line 8
    iput-wide v4, v1, Lq8/y7;->h0:J

    .line 9
    .line 10
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    iget-object v0, v1, Lq8/x7;->c0:La8/a;

    .line 12
    .line 13
    const-wide/16 v6, 0x6

    .line 14
    .line 15
    and-long v8, v2, v6

    .line 16
    .line 17
    cmp-long v8, v8, v4

    .line 18
    .line 19
    const-wide/16 v9, 0x2000

    .line 20
    .line 21
    const/4 v11, 0x0

    .line 22
    const/4 v12, 0x4

    .line 23
    const/16 v14, 0x8

    .line 24
    .line 25
    const/4 v15, 0x0

    .line 26
    if-eqz v8, :cond_14

    .line 27
    .line 28
    if-eqz v0, :cond_1

    .line 29
    .line 30
    iget-object v11, v0, La8/a;->b:Ljava/lang/String;

    .line 31
    .line 32
    move-wide/from16 v16, v4

    .line 33
    .line 34
    iget v4, v0, La8/a;->d:I

    .line 35
    .line 36
    iget-object v5, v0, La8/a;->c:Ljava/util/ArrayList;

    .line 37
    .line 38
    if-eqz v5, :cond_0

    .line 39
    .line 40
    const/4 v5, 0x1

    .line 41
    :goto_0
    move-wide/from16 v18, v6

    .line 42
    .line 43
    goto :goto_1

    .line 44
    :cond_0
    move v5, v15

    .line 45
    goto :goto_0

    .line 46
    :goto_1
    iget-boolean v6, v0, La8/a;->f:Z

    .line 47
    .line 48
    iget-boolean v7, v0, La8/a;->a:Z

    .line 49
    .line 50
    goto :goto_2

    .line 51
    :cond_1
    move-wide/from16 v16, v4

    .line 52
    .line 53
    move-wide/from16 v18, v6

    .line 54
    .line 55
    move v4, v15

    .line 56
    move v5, v4

    .line 57
    move v6, v5

    .line 58
    move v7, v6

    .line 59
    :goto_2
    if-eqz v8, :cond_3

    .line 60
    .line 61
    if-eqz v5, :cond_2

    .line 62
    .line 63
    const-wide/32 v20, 0x114000

    .line 64
    .line 65
    .line 66
    :goto_3
    or-long v2, v2, v20

    .line 67
    .line 68
    goto :goto_4

    .line 69
    :cond_2
    const-wide/32 v20, 0x8a000

    .line 70
    .line 71
    .line 72
    goto :goto_3

    .line 73
    :cond_3
    :goto_4
    and-long v20, v2, v18

    .line 74
    .line 75
    cmp-long v8, v20, v16

    .line 76
    .line 77
    if-eqz v8, :cond_5

    .line 78
    .line 79
    if-eqz v6, :cond_4

    .line 80
    .line 81
    const-wide/16 v20, 0x400

    .line 82
    .line 83
    :goto_5
    or-long v2, v2, v20

    .line 84
    .line 85
    goto :goto_6

    .line 86
    :cond_4
    const-wide/16 v20, 0x200

    .line 87
    .line 88
    goto :goto_5

    .line 89
    :cond_5
    :goto_6
    and-long v20, v2, v9

    .line 90
    .line 91
    cmp-long v8, v20, v16

    .line 92
    .line 93
    if-eqz v8, :cond_7

    .line 94
    .line 95
    if-eqz v6, :cond_6

    .line 96
    .line 97
    const-wide/16 v20, 0x1000

    .line 98
    .line 99
    :goto_7
    or-long v2, v2, v20

    .line 100
    .line 101
    goto :goto_8

    .line 102
    :cond_6
    const-wide/16 v20, 0x800

    .line 103
    .line 104
    goto :goto_7

    .line 105
    :cond_7
    :goto_8
    and-long v20, v2, v18

    .line 106
    .line 107
    cmp-long v8, v20, v16

    .line 108
    .line 109
    if-eqz v8, :cond_9

    .line 110
    .line 111
    if-eqz v7, :cond_8

    .line 112
    .line 113
    const-wide/16 v20, 0x10

    .line 114
    .line 115
    :goto_9
    or-long v2, v2, v20

    .line 116
    .line 117
    goto :goto_a

    .line 118
    :cond_8
    const-wide/16 v20, 0x8

    .line 119
    .line 120
    goto :goto_9

    .line 121
    :cond_9
    :goto_a
    const-string v8, " "

    .line 122
    .line 123
    invoke-static {v11, v8}, LA/c;->d(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 124
    .line 125
    .line 126
    move-result-object v8

    .line 127
    if-lez v4, :cond_a

    .line 128
    .line 129
    const/16 v20, 0x1

    .line 130
    .line 131
    goto :goto_b

    .line 132
    :cond_a
    move/from16 v20, v15

    .line 133
    .line 134
    :goto_b
    if-eqz v5, :cond_b

    .line 135
    .line 136
    move/from16 v21, v15

    .line 137
    .line 138
    goto :goto_c

    .line 139
    :cond_b
    move/from16 v21, v14

    .line 140
    .line 141
    :goto_c
    if-eqz v6, :cond_c

    .line 142
    .line 143
    move/from16 v22, v15

    .line 144
    .line 145
    goto :goto_d

    .line 146
    :cond_c
    move/from16 v22, v14

    .line 147
    .line 148
    :goto_d
    move-wide/from16 v23, v9

    .line 149
    .line 150
    iget-object v9, v1, Lq8/x7;->b0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 151
    .line 152
    invoke-virtual {v9}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 153
    .line 154
    .line 155
    move-result-object v9

    .line 156
    if-eqz v7, :cond_d

    .line 157
    .line 158
    const v10, 0x7f140910

    .line 159
    .line 160
    .line 161
    :goto_e
    invoke-virtual {v9, v10}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 162
    .line 163
    .line 164
    move-result-object v9

    .line 165
    goto :goto_f

    .line 166
    :cond_d
    const v10, 0x7f140b7f

    .line 167
    .line 168
    .line 169
    goto :goto_e

    .line 170
    :goto_f
    and-long v25, v2, v18

    .line 171
    .line 172
    cmp-long v10, v25, v16

    .line 173
    .line 174
    if-eqz v10, :cond_f

    .line 175
    .line 176
    if-eqz v20, :cond_e

    .line 177
    .line 178
    const-wide/16 v25, 0x40

    .line 179
    .line 180
    :goto_10
    or-long v2, v2, v25

    .line 181
    .line 182
    goto :goto_11

    .line 183
    :cond_e
    const-wide/16 v25, 0x20

    .line 184
    .line 185
    goto :goto_10

    .line 186
    :cond_f
    :goto_11
    and-long v25, v2, v18

    .line 187
    .line 188
    cmp-long v10, v25, v16

    .line 189
    .line 190
    if-eqz v10, :cond_11

    .line 191
    .line 192
    if-nez v7, :cond_10

    .line 193
    .line 194
    const-wide/16 v25, 0x100

    .line 195
    .line 196
    :goto_12
    or-long v2, v2, v25

    .line 197
    .line 198
    goto :goto_13

    .line 199
    :cond_10
    const-wide/16 v25, 0x80

    .line 200
    .line 201
    goto :goto_12

    .line 202
    :cond_11
    :goto_13
    if-eqz v20, :cond_12

    .line 203
    .line 204
    move v10, v15

    .line 205
    goto :goto_14

    .line 206
    :cond_12
    move v10, v12

    .line 207
    :goto_14
    new-array v13, v15, [Ljava/lang/Object;

    .line 208
    .line 209
    invoke-static {v9, v13}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 210
    .line 211
    .line 212
    move-result-object v9

    .line 213
    if-nez v7, :cond_13

    .line 214
    .line 215
    move v7, v12

    .line 216
    goto :goto_15

    .line 217
    :cond_13
    move v7, v15

    .line 218
    :goto_15
    invoke-static {v8, v9}, LA/c;->d(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 219
    .line 220
    .line 221
    move-result-object v8

    .line 222
    move-object v9, v11

    .line 223
    move-object v11, v8

    .line 224
    move-object v8, v9

    .line 225
    move/from16 v9, v21

    .line 226
    .line 227
    move/from16 v13, v22

    .line 228
    .line 229
    goto :goto_16

    .line 230
    :cond_14
    move-wide/from16 v16, v4

    .line 231
    .line 232
    move-wide/from16 v18, v6

    .line 233
    .line 234
    move-wide/from16 v23, v9

    .line 235
    .line 236
    move-object v8, v11

    .line 237
    move v4, v15

    .line 238
    move v5, v4

    .line 239
    move v6, v5

    .line 240
    move v7, v6

    .line 241
    move v9, v7

    .line 242
    move v10, v9

    .line 243
    move v13, v10

    .line 244
    :goto_16
    and-long v21, v2, v23

    .line 245
    .line 246
    cmp-long v21, v21, v16

    .line 247
    .line 248
    if-eqz v21, :cond_15

    .line 249
    .line 250
    if-eqz v6, :cond_15

    .line 251
    .line 252
    move v6, v14

    .line 253
    goto :goto_17

    .line 254
    :cond_15
    move v6, v15

    .line 255
    :goto_17
    const-wide/32 v21, 0x8000

    .line 256
    .line 257
    .line 258
    and-long v21, v2, v21

    .line 259
    .line 260
    cmp-long v21, v21, v16

    .line 261
    .line 262
    if-eqz v21, :cond_16

    .line 263
    .line 264
    if-eqz v0, :cond_16

    .line 265
    .line 266
    iget-boolean v0, v0, La8/a;->g:Z

    .line 267
    .line 268
    goto :goto_18

    .line 269
    :cond_16
    move v0, v15

    .line 270
    :goto_18
    and-long v21, v2, v18

    .line 271
    .line 272
    cmp-long v21, v21, v16

    .line 273
    .line 274
    if-eqz v21, :cond_1c

    .line 275
    .line 276
    if-eqz v5, :cond_17

    .line 277
    .line 278
    move v6, v14

    .line 279
    :cond_17
    if-eqz v5, :cond_18

    .line 280
    .line 281
    const/4 v0, 0x1

    .line 282
    :cond_18
    if-eqz v21, :cond_1a

    .line 283
    .line 284
    if-eqz v0, :cond_19

    .line 285
    .line 286
    const-wide/32 v20, 0x40000

    .line 287
    .line 288
    .line 289
    :goto_19
    or-long v2, v2, v20

    .line 290
    .line 291
    goto :goto_1a

    .line 292
    :cond_19
    const-wide/32 v20, 0x20000

    .line 293
    .line 294
    .line 295
    goto :goto_19

    .line 296
    :cond_1a
    :goto_1a
    if-eqz v0, :cond_1b

    .line 297
    .line 298
    move v14, v15

    .line 299
    :cond_1b
    move v15, v14

    .line 300
    goto :goto_1b

    .line 301
    :cond_1c
    move v6, v15

    .line 302
    :goto_1b
    and-long v2, v2, v18

    .line 303
    .line 304
    cmp-long v0, v2, v16

    .line 305
    .line 306
    if-eqz v0, :cond_1d

    .line 307
    .line 308
    iget-object v0, v1, Lq8/x7;->X:Landroid/widget/ImageView;

    .line 309
    .line 310
    invoke-virtual {v0, v7}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 311
    .line 312
    .line 313
    iget-object v0, v1, Lq8/x7;->Y:Lcom/apple/android/music/common/CustomImageView;

    .line 314
    .line 315
    sget-object v2, Lq8/G0;->a:Ljava/text/DateFormat;

    .line 316
    .line 317
    invoke-virtual {v0, v4}, Lq/o;->setImageResource(I)V

    .line 318
    .line 319
    .line 320
    iget-object v0, v1, Lq8/x7;->Y:Lcom/apple/android/music/common/CustomImageView;

    .line 321
    .line 322
    invoke-virtual {v0, v10}, Landroid/view/View;->setVisibility(I)V

    .line 323
    .line 324
    .line 325
    iget-object v0, v1, Lq8/y7;->f0:Landroid/widget/FrameLayout;

    .line 326
    .line 327
    invoke-virtual {v0, v15}, Landroid/view/View;->setVisibility(I)V

    .line 328
    .line 329
    .line 330
    iget-object v0, v1, Lq8/y7;->g0:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 331
    .line 332
    invoke-virtual {v0, v13}, Landroid/view/View;->setVisibility(I)V

    .line 333
    .line 334
    .line 335
    iget-object v0, v1, Lq8/x7;->Z:Lcom/apple/android/music/common/views/CustomTextView;

    .line 336
    .line 337
    invoke-static {v0, v8}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 338
    .line 339
    .line 340
    iget-object v0, v1, Lq8/x7;->a0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 341
    .line 342
    invoke-static {v0, v8}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 343
    .line 344
    .line 345
    iget-object v0, v1, Lq8/x7;->a0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 346
    .line 347
    invoke-virtual {v0, v6}, Landroid/view/View;->setVisibility(I)V

    .line 348
    .line 349
    .line 350
    iget-object v0, v1, Lq8/x7;->b0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 351
    .line 352
    invoke-static {v0, v8}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 353
    .line 354
    .line 355
    iget-object v0, v1, Lq8/x7;->b0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 356
    .line 357
    invoke-virtual {v0, v9}, Landroid/view/View;->setVisibility(I)V

    .line 358
    .line 359
    .line 360
    sget v0, Landroidx/databinding/ViewDataBinding;->L:I

    .line 361
    .line 362
    if-lt v0, v12, :cond_1d

    .line 363
    .line 364
    iget-object v0, v1, Lq8/x7;->a0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 365
    .line 366
    invoke-virtual {v0, v8}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 367
    .line 368
    .line 369
    iget-object v0, v1, Lq8/x7;->b0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 370
    .line 371
    invoke-virtual {v0, v11}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 372
    .line 373
    .line 374
    :cond_1d
    return-void

    .line 375
    :catchall_0
    move-exception v0

    .line 376
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 377
    throw v0
.end method

.method public final o0(La8/a;)V
    .locals 4

    .line 1
    iput-object p1, p0, Lq8/x7;->c0:La8/a;

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/y7;->h0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x2

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/y7;->h0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    const/16 p1, 0x122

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
    iget-wide v0, p0, Lq8/y7;->h0:J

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
    const-wide/16 v0, 0x4

    .line 3
    .line 4
    :try_start_0
    iput-wide v0, p0, Lq8/y7;->h0:J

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
