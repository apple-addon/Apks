.class public final Lq8/T8;
.super Lq8/S8;
.source "MusicApp"


# static fields
.field public static final i0:Landroid/util/SparseIntArray;


# instance fields
.field public h0:J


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
    sput-object v0, Lq8/T8;->i0:Landroid/util/SparseIntArray;

    .line 7
    .line 8
    const v1, 0x7f0a08b2

    .line 9
    .line 10
    .line 11
    const/4 v2, 0x4

    .line 12
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 13
    .line 14
    .line 15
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
    const/16 v0, 0x13e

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
    invoke-virtual {p0, p2}, Lq8/T8;->p0(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    return v1

    .line 12
    :cond_0
    const/16 v0, 0x156

    .line 13
    .line 14
    if-ne v0, p1, :cond_1

    .line 15
    .line 16
    check-cast p2, Ljava/lang/String;

    .line 17
    .line 18
    iput-object p2, p0, Lq8/S8;->f0:Ljava/lang/String;

    .line 19
    .line 20
    monitor-enter p0

    .line 21
    :try_start_0
    iget-wide p1, p0, Lq8/T8;->h0:J

    .line 22
    .line 23
    const-wide/16 v2, 0x2

    .line 24
    .line 25
    or-long/2addr p1, v2

    .line 26
    iput-wide p1, p0, Lq8/T8;->h0:J

    .line 27
    .line 28
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 29
    invoke-virtual {p0, v0}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 30
    .line 31
    .line 32
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 33
    .line 34
    .line 35
    return v1

    .line 36
    :catchall_0
    move-exception p1

    .line 37
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 38
    throw p1

    .line 39
    :cond_1
    const/16 v0, 0x1a

    .line 40
    .line 41
    if-ne v0, p1, :cond_2

    .line 42
    .line 43
    check-cast p2, Ljava/lang/String;

    .line 44
    .line 45
    iput-object p2, p0, Lq8/S8;->e0:Ljava/lang/String;

    .line 46
    .line 47
    monitor-enter p0

    .line 48
    :try_start_2
    iget-wide p1, p0, Lq8/T8;->h0:J

    .line 49
    .line 50
    const-wide/16 v2, 0x4

    .line 51
    .line 52
    or-long/2addr p1, v2

    .line 53
    iput-wide p1, p0, Lq8/T8;->h0:J

    .line 54
    .line 55
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 56
    invoke-virtual {p0, v0}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 57
    .line 58
    .line 59
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 60
    .line 61
    .line 62
    return v1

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
    const/16 v0, 0x155

    .line 67
    .line 68
    if-ne v0, p1, :cond_3

    .line 69
    .line 70
    check-cast p2, Ljava/lang/String;

    .line 71
    .line 72
    iput-object p2, p0, Lq8/S8;->d0:Ljava/lang/String;

    .line 73
    .line 74
    monitor-enter p0

    .line 75
    :try_start_4
    iget-wide p1, p0, Lq8/T8;->h0:J

    .line 76
    .line 77
    const-wide/16 v2, 0x8

    .line 78
    .line 79
    or-long/2addr p1, v2

    .line 80
    iput-wide p1, p0, Lq8/T8;->h0:J

    .line 81
    .line 82
    monitor-exit p0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 83
    invoke-virtual {p0, v0}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 84
    .line 85
    .line 86
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 87
    .line 88
    .line 89
    return v1

    .line 90
    :catchall_2
    move-exception p1

    .line 91
    :try_start_5
    monitor-exit p0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    .line 92
    throw p1

    .line 93
    :cond_3
    const/16 v0, 0x32

    .line 94
    .line 95
    if-ne v0, p1, :cond_4

    .line 96
    .line 97
    check-cast p2, Ljava/lang/Float;

    .line 98
    .line 99
    invoke-virtual {p0, p2}, Lq8/T8;->o0(Ljava/lang/Float;)V

    .line 100
    .line 101
    .line 102
    return v1

    .line 103
    :cond_4
    const/4 p0, 0x0

    .line 104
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
    iget-wide v2, v1, Lq8/T8;->h0:J

    .line 5
    .line 6
    const-wide/16 v4, 0x0

    .line 7
    .line 8
    iput-wide v4, v1, Lq8/T8;->h0:J

    .line 9
    .line 10
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    iget-object v0, v1, Lq8/S8;->c0:Ljava/lang/String;

    .line 12
    .line 13
    iget-object v6, v1, Lq8/S8;->f0:Ljava/lang/String;

    .line 14
    .line 15
    iget-object v7, v1, Lq8/S8;->e0:Ljava/lang/String;

    .line 16
    .line 17
    iget-object v10, v1, Lq8/S8;->d0:Ljava/lang/String;

    .line 18
    .line 19
    iget-object v8, v1, Lq8/S8;->g0:Ljava/lang/Float;

    .line 20
    .line 21
    const-wide/16 v11, 0x2a

    .line 22
    .line 23
    and-long v13, v2, v11

    .line 24
    .line 25
    cmp-long v9, v13, v4

    .line 26
    .line 27
    const-wide/16 v13, 0x22

    .line 28
    .line 29
    const/4 v15, 0x0

    .line 30
    const/16 v16, 0x0

    .line 31
    .line 32
    if-eqz v9, :cond_7

    .line 33
    .line 34
    invoke-static {v6}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 35
    .line 36
    .line 37
    move-result v17

    .line 38
    invoke-static {v10}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 39
    .line 40
    .line 41
    move-result v18

    .line 42
    if-eqz v9, :cond_1

    .line 43
    .line 44
    if-eqz v17, :cond_0

    .line 45
    .line 46
    const-wide/16 v19, 0x80

    .line 47
    .line 48
    :goto_0
    or-long v2, v2, v19

    .line 49
    .line 50
    goto :goto_1

    .line 51
    :cond_0
    const-wide/16 v19, 0x40

    .line 52
    .line 53
    goto :goto_0

    .line 54
    :cond_1
    :goto_1
    and-long v19, v2, v11

    .line 55
    .line 56
    cmp-long v9, v19, v4

    .line 57
    .line 58
    if-eqz v9, :cond_3

    .line 59
    .line 60
    if-eqz v18, :cond_2

    .line 61
    .line 62
    const-wide/16 v19, 0x800

    .line 63
    .line 64
    :goto_2
    or-long v2, v2, v19

    .line 65
    .line 66
    goto :goto_3

    .line 67
    :cond_2
    const-wide/16 v19, 0x400

    .line 68
    .line 69
    goto :goto_2

    .line 70
    :cond_3
    :goto_3
    xor-int/lit8 v9, v17, 0x1

    .line 71
    .line 72
    and-long v19, v2, v11

    .line 73
    .line 74
    cmp-long v19, v19, v4

    .line 75
    .line 76
    if-eqz v19, :cond_5

    .line 77
    .line 78
    if-nez v17, :cond_4

    .line 79
    .line 80
    const-wide/16 v19, 0x2000

    .line 81
    .line 82
    :goto_4
    or-long v2, v2, v19

    .line 83
    .line 84
    goto :goto_5

    .line 85
    :cond_4
    const-wide/16 v19, 0x1000

    .line 86
    .line 87
    goto :goto_4

    .line 88
    :cond_5
    :goto_5
    and-long v19, v2, v13

    .line 89
    .line 90
    cmp-long v19, v19, v4

    .line 91
    .line 92
    if-eqz v19, :cond_6

    .line 93
    .line 94
    move-wide/from16 v19, v4

    .line 95
    .line 96
    iget-object v4, v1, Lq8/S8;->b0:Lcom/apple/android/music/common/views/Monogram;

    .line 97
    .line 98
    invoke-virtual {v4}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 99
    .line 100
    .line 101
    move-result-object v4

    .line 102
    filled-new-array {v6}, [Ljava/lang/Object;

    .line 103
    .line 104
    .line 105
    move-result-object v5

    .line 106
    move-wide/from16 v21, v11

    .line 107
    .line 108
    const v11, 0x7f140260

    .line 109
    .line 110
    .line 111
    invoke-virtual {v4, v11, v5}, Landroid/content/res/Resources;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 112
    .line 113
    .line 114
    move-result-object v4

    .line 115
    iget-object v5, v1, Lq8/S8;->a0:Lcom/apple/android/music/common/CustomImageView;

    .line 116
    .line 117
    invoke-virtual {v5}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 118
    .line 119
    .line 120
    move-result-object v5

    .line 121
    filled-new-array {v6}, [Ljava/lang/Object;

    .line 122
    .line 123
    .line 124
    move-result-object v12

    .line 125
    invoke-virtual {v5, v11, v12}, Landroid/content/res/Resources;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 126
    .line 127
    .line 128
    move-result-object v5

    .line 129
    goto :goto_6

    .line 130
    :cond_6
    move-wide/from16 v19, v4

    .line 131
    .line 132
    move-wide/from16 v21, v11

    .line 133
    .line 134
    move-object v4, v15

    .line 135
    move-object v5, v4

    .line 136
    goto :goto_6

    .line 137
    :cond_7
    move-wide/from16 v19, v4

    .line 138
    .line 139
    move-wide/from16 v21, v11

    .line 140
    .line 141
    move-object v4, v15

    .line 142
    move-object v5, v4

    .line 143
    move/from16 v9, v16

    .line 144
    .line 145
    move/from16 v17, v9

    .line 146
    .line 147
    move/from16 v18, v17

    .line 148
    .line 149
    :goto_6
    const-wide/16 v11, 0x30

    .line 150
    .line 151
    and-long v23, v2, v11

    .line 152
    .line 153
    cmp-long v23, v23, v19

    .line 154
    .line 155
    if-eqz v23, :cond_a

    .line 156
    .line 157
    if-nez v8, :cond_8

    .line 158
    .line 159
    const/16 v24, 0x1

    .line 160
    .line 161
    goto :goto_7

    .line 162
    :cond_8
    move/from16 v24, v16

    .line 163
    .line 164
    :goto_7
    if-eqz v23, :cond_b

    .line 165
    .line 166
    if-eqz v24, :cond_9

    .line 167
    .line 168
    const-wide/32 v25, 0x20000

    .line 169
    .line 170
    .line 171
    :goto_8
    or-long v2, v2, v25

    .line 172
    .line 173
    goto :goto_9

    .line 174
    :cond_9
    const-wide/32 v25, 0x10000

    .line 175
    .line 176
    .line 177
    goto :goto_8

    .line 178
    :cond_a
    move/from16 v24, v16

    .line 179
    .line 180
    :cond_b
    :goto_9
    and-long v25, v2, v21

    .line 181
    .line 182
    cmp-long v23, v25, v19

    .line 183
    .line 184
    if-eqz v23, :cond_15

    .line 185
    .line 186
    if-eqz v17, :cond_c

    .line 187
    .line 188
    move/from16 v17, v18

    .line 189
    .line 190
    goto :goto_a

    .line 191
    :cond_c
    move/from16 v17, v16

    .line 192
    .line 193
    :goto_a
    if-eqz v18, :cond_d

    .line 194
    .line 195
    goto :goto_b

    .line 196
    :cond_d
    move-object v6, v15

    .line 197
    :goto_b
    if-eqz v9, :cond_e

    .line 198
    .line 199
    goto :goto_c

    .line 200
    :cond_e
    move/from16 v18, v16

    .line 201
    .line 202
    :goto_c
    if-eqz v23, :cond_10

    .line 203
    .line 204
    if-eqz v17, :cond_f

    .line 205
    .line 206
    const-wide/16 v25, 0x200

    .line 207
    .line 208
    :goto_d
    or-long v2, v2, v25

    .line 209
    .line 210
    goto :goto_e

    .line 211
    :cond_f
    const-wide/16 v25, 0x100

    .line 212
    .line 213
    goto :goto_d

    .line 214
    :cond_10
    :goto_e
    and-long v25, v2, v21

    .line 215
    .line 216
    cmp-long v9, v25, v19

    .line 217
    .line 218
    if-eqz v9, :cond_12

    .line 219
    .line 220
    if-eqz v18, :cond_11

    .line 221
    .line 222
    const-wide/32 v25, 0x8000

    .line 223
    .line 224
    .line 225
    :goto_f
    or-long v2, v2, v25

    .line 226
    .line 227
    goto :goto_10

    .line 228
    :cond_11
    const-wide/16 v25, 0x4000

    .line 229
    .line 230
    goto :goto_f

    .line 231
    :cond_12
    :goto_10
    const/16 v9, 0x8

    .line 232
    .line 233
    if-eqz v17, :cond_13

    .line 234
    .line 235
    move v15, v9

    .line 236
    goto :goto_11

    .line 237
    :cond_13
    move/from16 v15, v16

    .line 238
    .line 239
    :goto_11
    if-eqz v18, :cond_14

    .line 240
    .line 241
    goto :goto_12

    .line 242
    :cond_14
    move/from16 v16, v9

    .line 243
    .line 244
    :goto_12
    move v9, v15

    .line 245
    move-object v15, v6

    .line 246
    move/from16 v6, v16

    .line 247
    .line 248
    goto :goto_13

    .line 249
    :cond_15
    move/from16 v6, v16

    .line 250
    .line 251
    move v9, v6

    .line 252
    :goto_13
    and-long/2addr v11, v2

    .line 253
    cmp-long v11, v11, v19

    .line 254
    .line 255
    if-eqz v11, :cond_17

    .line 256
    .line 257
    if-eqz v24, :cond_16

    .line 258
    .line 259
    iget-object v8, v1, Lq8/S8;->X:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 260
    .line 261
    invoke-virtual {v8}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 262
    .line 263
    .line 264
    move-result-object v8

    .line 265
    const v12, 0x7f070601

    .line 266
    .line 267
    .line 268
    invoke-virtual {v8, v12}, Landroid/content/res/Resources;->getDimension(I)F

    .line 269
    .line 270
    .line 271
    move-result v8

    .line 272
    goto :goto_14

    .line 273
    :cond_16
    invoke-virtual {v8}, Ljava/lang/Float;->floatValue()F

    .line 274
    .line 275
    .line 276
    move-result v8

    .line 277
    goto :goto_14

    .line 278
    :cond_17
    const/4 v8, 0x0

    .line 279
    :goto_14
    const-wide/16 v16, 0x20

    .line 280
    .line 281
    and-long v16, v2, v16

    .line 282
    .line 283
    cmp-long v12, v16, v19

    .line 284
    .line 285
    if-eqz v12, :cond_18

    .line 286
    .line 287
    iget-object v12, v1, Lq8/S8;->X:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 288
    .line 289
    move-wide/from16 v16, v13

    .line 290
    .line 291
    invoke-virtual {v12}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 292
    .line 293
    .line 294
    move-result-object v13

    .line 295
    const v14, 0x7f07013a

    .line 296
    .line 297
    .line 298
    invoke-virtual {v13, v14}, Landroid/content/res/Resources;->getDimension(I)F

    .line 299
    .line 300
    .line 301
    move-result v13

    .line 302
    iget-object v14, v1, Lq8/S8;->X:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 303
    .line 304
    invoke-virtual {v14}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 305
    .line 306
    .line 307
    move-result-object v14

    .line 308
    move-wide/from16 v23, v2

    .line 309
    .line 310
    const v2, 0x7f070198

    .line 311
    .line 312
    .line 313
    invoke-virtual {v14, v2}, Landroid/content/res/Resources;->getDimension(I)F

    .line 314
    .line 315
    .line 316
    move-result v2

    .line 317
    sub-float/2addr v13, v2

    .line 318
    invoke-static {v12, v13}, Lq8/G0;->y(Landroid/view/View;F)V

    .line 319
    .line 320
    .line 321
    goto :goto_15

    .line 322
    :cond_18
    move-wide/from16 v23, v2

    .line 323
    .line 324
    move-wide/from16 v16, v13

    .line 325
    .line 326
    :goto_15
    if-eqz v11, :cond_19

    .line 327
    .line 328
    iget-object v2, v1, Lq8/S8;->X:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 329
    .line 330
    invoke-virtual {v2}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 331
    .line 332
    .line 333
    move-result-object v3

    .line 334
    const v11, 0x7f070602

    .line 335
    .line 336
    .line 337
    invoke-virtual {v3, v11}, Landroid/content/res/Resources;->getDimension(I)F

    .line 338
    .line 339
    .line 340
    move-result v3

    .line 341
    invoke-static {v2, v3, v8}, Lq8/G0;->A(Landroid/view/View;FF)V

    .line 342
    .line 343
    .line 344
    :cond_19
    const-wide/16 v2, 0x21

    .line 345
    .line 346
    and-long v2, v23, v2

    .line 347
    .line 348
    cmp-long v2, v2, v19

    .line 349
    .line 350
    if-eqz v2, :cond_1a

    .line 351
    .line 352
    iget-object v2, v1, Lq8/S8;->Y:Lcom/apple/android/music/common/views/AutosizeTextView;

    .line 353
    .line 354
    invoke-static {v2, v0}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 355
    .line 356
    .line 357
    :cond_1a
    and-long v2, v23, v16

    .line 358
    .line 359
    cmp-long v0, v2, v19

    .line 360
    .line 361
    if-eqz v0, :cond_1b

    .line 362
    .line 363
    sget v0, Landroidx/databinding/ViewDataBinding;->L:I

    .line 364
    .line 365
    const/4 v2, 0x4

    .line 366
    if-lt v0, v2, :cond_1b

    .line 367
    .line 368
    iget-object v0, v1, Lq8/S8;->a0:Lcom/apple/android/music/common/CustomImageView;

    .line 369
    .line 370
    invoke-virtual {v0, v5}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 371
    .line 372
    .line 373
    iget-object v0, v1, Lq8/S8;->b0:Lcom/apple/android/music/common/views/Monogram;

    .line 374
    .line 375
    invoke-virtual {v0, v4}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 376
    .line 377
    .line 378
    :cond_1b
    and-long v2, v23, v21

    .line 379
    .line 380
    cmp-long v0, v2, v19

    .line 381
    .line 382
    if-eqz v0, :cond_1c

    .line 383
    .line 384
    iget-object v0, v1, Lq8/S8;->a0:Lcom/apple/android/music/common/CustomImageView;

    .line 385
    .line 386
    invoke-virtual {v0, v9}, Landroid/view/View;->setVisibility(I)V

    .line 387
    .line 388
    .line 389
    iget-object v0, v1, Lq8/S8;->b0:Lcom/apple/android/music/common/views/Monogram;

    .line 390
    .line 391
    invoke-virtual {v0, v6}, Landroid/view/View;->setVisibility(I)V

    .line 392
    .line 393
    .line 394
    iget-object v0, v1, Lq8/S8;->b0:Lcom/apple/android/music/common/views/Monogram;

    .line 395
    .line 396
    invoke-virtual {v0, v15}, Lcom/apple/android/music/common/views/Monogram;->setUserName(Ljava/lang/String;)V

    .line 397
    .line 398
    .line 399
    :cond_1c
    const-wide/16 v2, 0x24

    .line 400
    .line 401
    and-long v2, v23, v2

    .line 402
    .line 403
    cmp-long v0, v2, v19

    .line 404
    .line 405
    if-eqz v0, :cond_1d

    .line 406
    .line 407
    iget-object v0, v1, Lq8/S8;->a0:Lcom/apple/android/music/common/CustomImageView;

    .line 408
    .line 409
    invoke-virtual {v0, v7}, Lcom/apple/android/music/common/CustomImageView;->setBackgroundColor(Ljava/lang/String;)V

    .line 410
    .line 411
    .line 412
    :cond_1d
    const-wide/16 v2, 0x28

    .line 413
    .line 414
    and-long v2, v23, v2

    .line 415
    .line 416
    cmp-long v0, v2, v19

    .line 417
    .line 418
    if-eqz v0, :cond_1e

    .line 419
    .line 420
    iget-object v0, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 421
    .line 422
    move-object v8, v0

    .line 423
    check-cast v8, Lq8/w0;

    .line 424
    .line 425
    iget-object v9, v1, Lq8/S8;->a0:Lcom/apple/android/music/common/CustomImageView;

    .line 426
    .line 427
    sget-object v14, Lj7/a;->SQUARE_CENTER_CROP:Lj7/a;

    .line 428
    .line 429
    sget-object v15, Lcom/apple/android/music/i0;->CIRCLE:Lcom/apple/android/music/i0;

    .line 430
    .line 431
    const/4 v13, 0x0

    .line 432
    const/16 v16, 0x0

    .line 433
    .line 434
    const/4 v11, 0x0

    .line 435
    const/4 v12, 0x0

    .line 436
    const/16 v17, 0x25

    .line 437
    .line 438
    const/16 v18, 0x0

    .line 439
    .line 440
    invoke-static/range {v8 .. v18}, Lq8/G0;->n(Lq8/w0;Landroid/view/View;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;ZLj7/a;Lcom/apple/android/music/i0;Ljava/lang/Integer;IZ)V

    .line 441
    .line 442
    .line 443
    :cond_1e
    return-void

    .line 444
    :catchall_0
    move-exception v0

    .line 445
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 446
    throw v0
.end method

.method public final o0(Ljava/lang/Float;)V
    .locals 4

    .line 1
    iput-object p1, p0, Lq8/S8;->g0:Ljava/lang/Float;

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/T8;->h0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x10

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/T8;->h0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    const/16 p1, 0x32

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
    iput-object p1, p0, Lq8/S8;->c0:Ljava/lang/String;

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/T8;->h0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x1

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/T8;->h0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    const/16 p1, 0x13e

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
    iget-wide v0, p0, Lq8/T8;->h0:J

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
    iput-wide v0, p0, Lq8/T8;->h0:J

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
