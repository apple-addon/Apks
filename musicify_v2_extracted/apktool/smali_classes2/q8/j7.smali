.class public final Lq8/j7;
.super Lq8/i7;
.source "MusicApp"


# static fields
.field public static final l0:Landroid/util/SparseIntArray;


# instance fields
.field public k0:J


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Landroid/util/SparseIntArray;

    .line 2
    .line 3
    invoke-direct {v0}, Landroid/util/SparseIntArray;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lq8/j7;->l0:Landroid/util/SparseIntArray;

    .line 7
    .line 8
    const v1, 0x7f0a0680

    .line 9
    .line 10
    .line 11
    const/4 v2, 0x6

    .line 12
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 13
    .line 14
    .line 15
    const v1, 0x7f0a0334

    .line 16
    .line 17
    .line 18
    const/4 v2, 0x7

    .line 19
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 20
    .line 21
    .line 22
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
    const/16 v1, 0xff

    .line 3
    .line 4
    if-ne v1, p1, :cond_0

    .line 5
    .line 6
    check-cast p2, Ljava/lang/Boolean;

    .line 7
    .line 8
    iput-object p2, p0, Lq8/i7;->e0:Ljava/lang/Boolean;

    .line 9
    .line 10
    monitor-enter p0

    .line 11
    :try_start_0
    iget-wide p1, p0, Lq8/j7;->k0:J

    .line 12
    .line 13
    const-wide/16 v2, 0x1

    .line 14
    .line 15
    or-long/2addr p1, v2

    .line 16
    iput-wide p1, p0, Lq8/j7;->k0:J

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
    const/16 v1, 0x1cb

    .line 30
    .line 31
    if-ne v1, p1, :cond_1

    .line 32
    .line 33
    check-cast p2, Ljava/lang/String;

    .line 34
    .line 35
    invoke-virtual {p0, p2}, Lq8/j7;->p0(Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    return v0

    .line 39
    :cond_1
    const/16 v1, 0x143

    .line 40
    .line 41
    if-ne v1, p1, :cond_2

    .line 42
    .line 43
    check-cast p2, Ljava/lang/Integer;

    .line 44
    .line 45
    iput-object p2, p0, Lq8/i7;->j0:Ljava/lang/Integer;

    .line 46
    .line 47
    monitor-enter p0

    .line 48
    :try_start_2
    iget-wide p1, p0, Lq8/j7;->k0:J

    .line 49
    .line 50
    const-wide/16 v2, 0x4

    .line 51
    .line 52
    or-long/2addr p1, v2

    .line 53
    iput-wide p1, p0, Lq8/j7;->k0:J

    .line 54
    .line 55
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 56
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 57
    .line 58
    .line 59
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 60
    .line 61
    .line 62
    return v0

    .line 63
    :catchall_1
    move-exception p1

    .line 64
    :try_start_3
    monitor-exit p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 65
    throw p1

    .line 66
    :cond_2
    const/16 v1, 0x155

    .line 67
    .line 68
    if-ne v1, p1, :cond_3

    .line 69
    .line 70
    check-cast p2, Ljava/lang/String;

    .line 71
    .line 72
    invoke-virtual {p0, p2}, Lq8/j7;->o0(Ljava/lang/String;)V

    .line 73
    .line 74
    .line 75
    return v0

    .line 76
    :cond_3
    const/16 v1, 0x1b9

    .line 77
    .line 78
    if-ne v1, p1, :cond_4

    .line 79
    .line 80
    check-cast p2, Ljava/lang/String;

    .line 81
    .line 82
    invoke-virtual {p0, p2}, Lq8/j7;->setTitle(Ljava/lang/String;)V

    .line 83
    .line 84
    .line 85
    return v0

    .line 86
    :cond_4
    const/16 v1, 0x191

    .line 87
    .line 88
    if-ne v1, p1, :cond_5

    .line 89
    .line 90
    check-cast p2, Ljava/lang/Boolean;

    .line 91
    .line 92
    iput-object p2, p0, Lq8/i7;->i0:Ljava/lang/Boolean;

    .line 93
    .line 94
    monitor-enter p0

    .line 95
    :try_start_4
    iget-wide p1, p0, Lq8/j7;->k0:J

    .line 96
    .line 97
    const-wide/16 v2, 0x20

    .line 98
    .line 99
    or-long/2addr p1, v2

    .line 100
    iput-wide p1, p0, Lq8/j7;->k0:J

    .line 101
    .line 102
    monitor-exit p0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 103
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 104
    .line 105
    .line 106
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 107
    .line 108
    .line 109
    return v0

    .line 110
    :catchall_2
    move-exception p1

    .line 111
    :try_start_5
    monitor-exit p0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    .line 112
    throw p1

    .line 113
    :cond_5
    const/4 p0, 0x0

    .line 114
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
    iget-wide v2, v1, Lq8/j7;->k0:J

    .line 5
    .line 6
    const-wide/16 v4, 0x0

    .line 7
    .line 8
    iput-wide v4, v1, Lq8/j7;->k0:J

    .line 9
    .line 10
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    iget-object v0, v1, Lq8/i7;->e0:Ljava/lang/Boolean;

    .line 12
    .line 13
    iget-object v6, v1, Lq8/i7;->f0:Ljava/lang/String;

    .line 14
    .line 15
    iget-object v15, v1, Lq8/i7;->j0:Ljava/lang/Integer;

    .line 16
    .line 17
    iget-object v9, v1, Lq8/i7;->h0:Ljava/lang/String;

    .line 18
    .line 19
    iget-object v7, v1, Lq8/i7;->g0:Ljava/lang/String;

    .line 20
    .line 21
    iget-object v8, v1, Lq8/i7;->i0:Ljava/lang/Boolean;

    .line 22
    .line 23
    const-wide/16 v18, 0x41

    .line 24
    .line 25
    and-long v10, v2, v18

    .line 26
    .line 27
    cmp-long v10, v10, v4

    .line 28
    .line 29
    const/16 v11, 0x8

    .line 30
    .line 31
    const/4 v12, 0x0

    .line 32
    if-eqz v10, :cond_2

    .line 33
    .line 34
    invoke-static {v0}, Landroidx/databinding/ViewDataBinding;->f0(Ljava/lang/Boolean;)Z

    .line 35
    .line 36
    .line 37
    move-result v0

    .line 38
    if-eqz v10, :cond_1

    .line 39
    .line 40
    if-eqz v0, :cond_0

    .line 41
    .line 42
    const-wide/16 v13, 0x100

    .line 43
    .line 44
    :goto_0
    or-long/2addr v2, v13

    .line 45
    goto :goto_1

    .line 46
    :cond_0
    const-wide/16 v13, 0x80

    .line 47
    .line 48
    goto :goto_0

    .line 49
    :cond_1
    :goto_1
    if-eqz v0, :cond_2

    .line 50
    .line 51
    move v0, v11

    .line 52
    goto :goto_2

    .line 53
    :cond_2
    move v0, v12

    .line 54
    :goto_2
    const-wide/16 v13, 0x4e

    .line 55
    .line 56
    and-long/2addr v13, v2

    .line 57
    cmp-long v10, v13, v4

    .line 58
    .line 59
    const-wide/32 v13, 0x101000

    .line 60
    .line 61
    .line 62
    const-wide/16 v16, 0x4a

    .line 63
    .line 64
    const/16 v20, 0x1

    .line 65
    .line 66
    if-eqz v10, :cond_5

    .line 67
    .line 68
    and-long v21, v2, v16

    .line 69
    .line 70
    cmp-long v10, v21, v4

    .line 71
    .line 72
    if-eqz v10, :cond_5

    .line 73
    .line 74
    if-nez v9, :cond_3

    .line 75
    .line 76
    move/from16 v21, v20

    .line 77
    .line 78
    goto :goto_3

    .line 79
    :cond_3
    move/from16 v21, v12

    .line 80
    .line 81
    :goto_3
    if-eqz v10, :cond_6

    .line 82
    .line 83
    if-eqz v21, :cond_4

    .line 84
    .line 85
    or-long/2addr v2, v13

    .line 86
    goto :goto_4

    .line 87
    :cond_4
    const-wide/32 v22, 0x80800

    .line 88
    .line 89
    .line 90
    or-long v2, v2, v22

    .line 91
    .line 92
    goto :goto_4

    .line 93
    :cond_5
    move/from16 v21, v12

    .line 94
    .line 95
    :cond_6
    :goto_4
    const-wide/16 v22, 0x60

    .line 96
    .line 97
    and-long v24, v2, v22

    .line 98
    .line 99
    cmp-long v10, v24, v4

    .line 100
    .line 101
    const/16 v24, 0x0

    .line 102
    .line 103
    if-eqz v10, :cond_b

    .line 104
    .line 105
    invoke-static {v8}, Landroidx/databinding/ViewDataBinding;->f0(Ljava/lang/Boolean;)Z

    .line 106
    .line 107
    .line 108
    move-result v8

    .line 109
    if-eqz v10, :cond_8

    .line 110
    .line 111
    if-eqz v8, :cond_7

    .line 112
    .line 113
    const-wide/32 v25, 0x10400

    .line 114
    .line 115
    .line 116
    :goto_5
    or-long v2, v2, v25

    .line 117
    .line 118
    goto :goto_6

    .line 119
    :cond_7
    const-wide/32 v25, 0x8200

    .line 120
    .line 121
    .line 122
    goto :goto_5

    .line 123
    :cond_8
    :goto_6
    if-eqz v8, :cond_9

    .line 124
    .line 125
    move-wide/from16 v25, v4

    .line 126
    .line 127
    move/from16 v4, v24

    .line 128
    .line 129
    goto :goto_7

    .line 130
    :cond_9
    iget-object v10, v1, Lq8/i7;->Z:Landroid/widget/LinearLayout;

    .line 131
    .line 132
    invoke-virtual {v10}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 133
    .line 134
    .line 135
    move-result-object v10

    .line 136
    move-wide/from16 v25, v4

    .line 137
    .line 138
    const v4, 0x7f0701ec

    .line 139
    .line 140
    .line 141
    invoke-virtual {v10, v4}, Landroid/content/res/Resources;->getDimension(I)F

    .line 142
    .line 143
    .line 144
    move-result v4

    .line 145
    :goto_7
    if-eqz v8, :cond_a

    .line 146
    .line 147
    goto :goto_8

    .line 148
    :cond_a
    iget-object v5, v1, Lq8/i7;->b0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 149
    .line 150
    invoke-virtual {v5}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 151
    .line 152
    .line 153
    move-result-object v5

    .line 154
    const v8, 0x7f0701eb

    .line 155
    .line 156
    .line 157
    invoke-virtual {v5, v8}, Landroid/content/res/Resources;->getDimension(I)F

    .line 158
    .line 159
    .line 160
    move-result v24

    .line 161
    :goto_8
    move/from16 v5, v24

    .line 162
    .line 163
    goto :goto_9

    .line 164
    :cond_b
    move-wide/from16 v25, v4

    .line 165
    .line 166
    move/from16 v4, v24

    .line 167
    .line 168
    move v5, v4

    .line 169
    :goto_9
    and-long/2addr v13, v2

    .line 170
    cmp-long v8, v13, v25

    .line 171
    .line 172
    if-eqz v8, :cond_16

    .line 173
    .line 174
    const-wide/32 v13, 0x100000

    .line 175
    .line 176
    .line 177
    and-long/2addr v13, v2

    .line 178
    cmp-long v8, v13, v25

    .line 179
    .line 180
    if-eqz v8, :cond_10

    .line 181
    .line 182
    if-nez v6, :cond_c

    .line 183
    .line 184
    move/from16 v10, v20

    .line 185
    .line 186
    goto :goto_a

    .line 187
    :cond_c
    move v10, v12

    .line 188
    :goto_a
    if-eqz v8, :cond_e

    .line 189
    .line 190
    if-eqz v10, :cond_d

    .line 191
    .line 192
    const-wide/32 v13, 0x40000

    .line 193
    .line 194
    .line 195
    :goto_b
    or-long/2addr v2, v13

    .line 196
    goto :goto_c

    .line 197
    :cond_d
    const-wide/32 v13, 0x20000

    .line 198
    .line 199
    .line 200
    goto :goto_b

    .line 201
    :cond_e
    :goto_c
    if-eqz v10, :cond_f

    .line 202
    .line 203
    goto :goto_d

    .line 204
    :cond_f
    move v8, v11

    .line 205
    goto :goto_e

    .line 206
    :cond_10
    :goto_d
    move v8, v12

    .line 207
    :goto_e
    const-wide/16 v13, 0x1000

    .line 208
    .line 209
    and-long/2addr v13, v2

    .line 210
    cmp-long v10, v13, v25

    .line 211
    .line 212
    if-eqz v10, :cond_15

    .line 213
    .line 214
    if-eqz v6, :cond_11

    .line 215
    .line 216
    goto :goto_f

    .line 217
    :cond_11
    move/from16 v20, v12

    .line 218
    .line 219
    :goto_f
    if-eqz v10, :cond_13

    .line 220
    .line 221
    if-eqz v20, :cond_12

    .line 222
    .line 223
    const-wide/16 v13, 0x4000

    .line 224
    .line 225
    :goto_10
    or-long/2addr v2, v13

    .line 226
    goto :goto_11

    .line 227
    :cond_12
    const-wide/16 v13, 0x2000

    .line 228
    .line 229
    goto :goto_10

    .line 230
    :cond_13
    :goto_11
    if-eqz v20, :cond_14

    .line 231
    .line 232
    goto :goto_12

    .line 233
    :cond_14
    move v10, v11

    .line 234
    goto :goto_13

    .line 235
    :cond_15
    :goto_12
    move v10, v12

    .line 236
    goto :goto_13

    .line 237
    :cond_16
    move v8, v12

    .line 238
    move v10, v8

    .line 239
    :goto_13
    and-long v13, v2, v16

    .line 240
    .line 241
    cmp-long v13, v13, v25

    .line 242
    .line 243
    if-eqz v13, :cond_18

    .line 244
    .line 245
    if-eqz v21, :cond_17

    .line 246
    .line 247
    move v11, v10

    .line 248
    :cond_17
    if-eqz v21, :cond_19

    .line 249
    .line 250
    move v12, v8

    .line 251
    goto :goto_14

    .line 252
    :cond_18
    move v11, v12

    .line 253
    :cond_19
    :goto_14
    if-eqz v13, :cond_1a

    .line 254
    .line 255
    iget-object v8, v1, Lq8/i7;->Y:Lcom/apple/android/music/common/CustomImageView;

    .line 256
    .line 257
    invoke-virtual {v8, v12}, Landroid/view/View;->setVisibility(I)V

    .line 258
    .line 259
    .line 260
    iget-object v8, v1, Lq8/i7;->a0:Lcom/apple/android/music/common/views/Monogram;

    .line 261
    .line 262
    invoke-virtual {v8, v11}, Landroid/view/View;->setVisibility(I)V

    .line 263
    .line 264
    .line 265
    :cond_1a
    const-wide/16 v10, 0x4c

    .line 266
    .line 267
    and-long/2addr v10, v2

    .line 268
    cmp-long v8, v10, v25

    .line 269
    .line 270
    if-eqz v8, :cond_1b

    .line 271
    .line 272
    iget-object v8, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 273
    .line 274
    check-cast v8, Lq8/w0;

    .line 275
    .line 276
    move-object v10, v7

    .line 277
    move-object v7, v8

    .line 278
    iget-object v8, v1, Lq8/i7;->Y:Lcom/apple/android/music/common/CustomImageView;

    .line 279
    .line 280
    sget-object v13, Lj7/a;->SQUARE_CENTER_CROP:Lj7/a;

    .line 281
    .line 282
    sget-object v14, Lcom/apple/android/music/i0;->CIRCLE:Lcom/apple/android/music/i0;

    .line 283
    .line 284
    const/4 v11, 0x0

    .line 285
    const/4 v12, 0x0

    .line 286
    move-object/from16 v16, v10

    .line 287
    .line 288
    const/4 v10, 0x0

    .line 289
    move-object/from16 v17, v16

    .line 290
    .line 291
    const/16 v16, 0x25

    .line 292
    .line 293
    move-object/from16 v20, v17

    .line 294
    .line 295
    const/16 v17, 0x0

    .line 296
    .line 297
    move-wide/from16 v27, v2

    .line 298
    .line 299
    move-object/from16 v2, v20

    .line 300
    .line 301
    invoke-static/range {v7 .. v17}, Lq8/G0;->n(Lq8/w0;Landroid/view/View;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;ZLj7/a;Lcom/apple/android/music/i0;Ljava/lang/Integer;IZ)V

    .line 302
    .line 303
    .line 304
    goto :goto_15

    .line 305
    :cond_1b
    move-wide/from16 v27, v2

    .line 306
    .line 307
    move-object v2, v7

    .line 308
    :goto_15
    and-long v7, v27, v22

    .line 309
    .line 310
    cmp-long v3, v7, v25

    .line 311
    .line 312
    if-eqz v3, :cond_1c

    .line 313
    .line 314
    iget-object v3, v1, Lq8/i7;->Z:Landroid/widget/LinearLayout;

    .line 315
    .line 316
    invoke-static {v3, v4}, Lq8/I8;->z(Landroid/view/View;F)V

    .line 317
    .line 318
    .line 319
    iget-object v3, v1, Lq8/i7;->Z:Landroid/widget/LinearLayout;

    .line 320
    .line 321
    invoke-static {v3, v4}, Lq8/I8;->y(Landroid/view/View;F)V

    .line 322
    .line 323
    .line 324
    iget-object v3, v1, Lq8/i7;->b0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 325
    .line 326
    invoke-static {v3, v5}, Lq8/I8;->z(Landroid/view/View;F)V

    .line 327
    .line 328
    .line 329
    iget-object v3, v1, Lq8/i7;->b0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 330
    .line 331
    invoke-static {v3, v5}, Lq8/I8;->y(Landroid/view/View;F)V

    .line 332
    .line 333
    .line 334
    :cond_1c
    and-long v3, v27, v18

    .line 335
    .line 336
    cmp-long v3, v3, v25

    .line 337
    .line 338
    if-eqz v3, :cond_1d

    .line 339
    .line 340
    iget-object v3, v1, Lq8/i7;->Z:Landroid/widget/LinearLayout;

    .line 341
    .line 342
    invoke-virtual {v3, v0}, Landroid/view/View;->setVisibility(I)V

    .line 343
    .line 344
    .line 345
    iget-object v3, v1, Lq8/i7;->c0:Landroid/widget/LinearLayout;

    .line 346
    .line 347
    invoke-virtual {v3, v0}, Landroid/view/View;->setVisibility(I)V

    .line 348
    .line 349
    .line 350
    :cond_1d
    const-wide/16 v3, 0x42

    .line 351
    .line 352
    and-long v3, v27, v3

    .line 353
    .line 354
    cmp-long v0, v3, v25

    .line 355
    .line 356
    if-eqz v0, :cond_1e

    .line 357
    .line 358
    iget-object v0, v1, Lq8/i7;->a0:Lcom/apple/android/music/common/views/Monogram;

    .line 359
    .line 360
    invoke-virtual {v0, v6}, Lcom/apple/android/music/common/views/Monogram;->setUserName(Ljava/lang/String;)V

    .line 361
    .line 362
    .line 363
    iget-object v0, v1, Lq8/i7;->d0:Lcom/apple/android/music/common/views/CustomEditText;

    .line 364
    .line 365
    invoke-static {v0, v6}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 366
    .line 367
    .line 368
    :cond_1e
    const-wide/16 v3, 0x50

    .line 369
    .line 370
    and-long v3, v27, v3

    .line 371
    .line 372
    cmp-long v0, v3, v25

    .line 373
    .line 374
    if-eqz v0, :cond_1f

    .line 375
    .line 376
    iget-object v0, v1, Lq8/i7;->b0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 377
    .line 378
    invoke-static {v0, v2}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 379
    .line 380
    .line 381
    :cond_1f
    return-void

    .line 382
    :catchall_0
    move-exception v0

    .line 383
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 384
    throw v0
.end method

.method public final o0(Ljava/lang/String;)V
    .locals 4

    .line 1
    iput-object p1, p0, Lq8/i7;->h0:Ljava/lang/String;

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/j7;->k0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x8

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/j7;->k0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    const/16 p1, 0x155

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

.method public final p0(Ljava/lang/String;)V
    .locals 4

    .line 1
    iput-object p1, p0, Lq8/i7;->f0:Ljava/lang/String;

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/j7;->k0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x2

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/j7;->k0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    const/16 p1, 0x1cb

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

.method public final setTitle(Ljava/lang/String;)V
    .locals 4

    .line 1
    iput-object p1, p0, Lq8/i7;->g0:Ljava/lang/String;

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/j7;->k0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x10

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/j7;->k0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    const/16 p1, 0x1b9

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
    iget-wide v0, p0, Lq8/j7;->k0:J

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
    const-wide/16 v0, 0x40

    .line 3
    .line 4
    :try_start_0
    iput-wide v0, p0, Lq8/j7;->k0:J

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
