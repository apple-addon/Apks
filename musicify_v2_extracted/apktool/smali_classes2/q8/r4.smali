.class public final Lq8/r4;
.super Lq8/q4;
.source "MusicApp"


# static fields
.field public static final m0:Landroid/util/SparseIntArray;


# instance fields
.field public l0:J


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
    sput-object v0, Lq8/r4;->m0:Landroid/util/SparseIntArray;

    .line 7
    .line 8
    const v1, 0x7f0a007a

    .line 9
    .line 10
    .line 11
    const/4 v2, 0x7

    .line 12
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 13
    .line 14
    .line 15
    const v1, 0x7f0a02fb

    .line 16
    .line 17
    .line 18
    const/16 v2, 0x8

    .line 19
    .line 20
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 21
    .line 22
    .line 23
    return-void
.end method


# virtual methods
.method public final S(IILjava/lang/Object;)Z
    .locals 3

    .line 1
    const/4 v0, 0x1

    .line 2
    if-eqz p1, :cond_1

    .line 3
    .line 4
    if-eq p1, v0, :cond_0

    .line 5
    .line 6
    goto :goto_0

    .line 7
    :cond_0
    check-cast p3, Landroidx/lifecycle/H;

    .line 8
    .line 9
    if-nez p2, :cond_2

    .line 10
    .line 11
    monitor-enter p0

    .line 12
    :try_start_0
    iget-wide p1, p0, Lq8/r4;->l0:J

    .line 13
    .line 14
    const-wide/16 v1, 0x2

    .line 15
    .line 16
    or-long/2addr p1, v1

    .line 17
    iput-wide p1, p0, Lq8/r4;->l0:J

    .line 18
    .line 19
    monitor-exit p0

    .line 20
    return v0

    .line 21
    :catchall_0
    move-exception p1

    .line 22
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 23
    throw p1

    .line 24
    :cond_1
    check-cast p3, Landroidx/lifecycle/H;

    .line 25
    .line 26
    if-nez p2, :cond_2

    .line 27
    .line 28
    monitor-enter p0

    .line 29
    :try_start_1
    iget-wide p1, p0, Lq8/r4;->l0:J

    .line 30
    .line 31
    const-wide/16 v1, 0x1

    .line 32
    .line 33
    or-long/2addr p1, v1

    .line 34
    iput-wide p1, p0, Lq8/r4;->l0:J

    .line 35
    .line 36
    monitor-exit p0

    .line 37
    return v0

    .line 38
    :catchall_1
    move-exception p1

    .line 39
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 40
    throw p1

    .line 41
    :cond_2
    :goto_0
    const/4 p0, 0x0

    .line 42
    return p0
.end method

.method public final j0(ILjava/lang/Object;)Z
    .locals 2

    .line 1
    const/16 v0, 0xb

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-ne v0, p1, :cond_0

    .line 5
    .line 6
    check-cast p2, Landroidx/lifecycle/H;

    .line 7
    .line 8
    invoke-virtual {p0, p2}, Lq8/r4;->p0(Landroidx/lifecycle/H;)V

    .line 9
    .line 10
    .line 11
    return v1

    .line 12
    :cond_0
    const/16 v0, 0x151

    .line 13
    .line 14
    if-ne v0, p1, :cond_1

    .line 15
    .line 16
    check-cast p2, Landroid/graphics/drawable/Drawable;

    .line 17
    .line 18
    invoke-virtual {p0, p2}, Lq8/r4;->s0(Landroid/graphics/drawable/Drawable;)V

    .line 19
    .line 20
    .line 21
    return v1

    .line 22
    :cond_1
    const/16 v0, 0x159

    .line 23
    .line 24
    if-ne v0, p1, :cond_2

    .line 25
    .line 26
    check-cast p2, Landroidx/lifecycle/H;

    .line 27
    .line 28
    invoke-virtual {p0, p2}, Lq8/r4;->t0(Landroidx/lifecycle/H;)V

    .line 29
    .line 30
    .line 31
    return v1

    .line 32
    :cond_2
    const/16 v0, 0xa

    .line 33
    .line 34
    if-ne v0, p1, :cond_3

    .line 35
    .line 36
    check-cast p2, Landroid/graphics/drawable/Drawable;

    .line 37
    .line 38
    invoke-virtual {p0, p2}, Lq8/r4;->o0(Landroid/graphics/drawable/Drawable;)V

    .line 39
    .line 40
    .line 41
    return v1

    .line 42
    :cond_3
    const/16 v0, 0x12c

    .line 43
    .line 44
    if-ne v0, p1, :cond_4

    .line 45
    .line 46
    check-cast p2, Landroid/graphics/drawable/Drawable;

    .line 47
    .line 48
    invoke-virtual {p0, p2}, Lq8/r4;->r0(Landroid/graphics/drawable/Drawable;)V

    .line 49
    .line 50
    .line 51
    return v1

    .line 52
    :cond_4
    const/16 v0, 0xcb

    .line 53
    .line 54
    if-ne v0, p1, :cond_5

    .line 55
    .line 56
    check-cast p2, Ljava/lang/Boolean;

    .line 57
    .line 58
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 59
    .line 60
    .line 61
    move-result p1

    .line 62
    invoke-virtual {p0, p1}, Lq8/r4;->q0(Z)V

    .line 63
    .line 64
    .line 65
    return v1

    .line 66
    :cond_5
    const/4 p0, 0x0

    .line 67
    return p0
.end method

.method public final l()V
    .locals 33

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v2, v1, Lq8/r4;->l0:J

    .line 5
    .line 6
    const-wide/16 v4, 0x0

    .line 7
    .line 8
    iput-wide v4, v1, Lq8/r4;->l0:J

    .line 9
    .line 10
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    iget-object v0, v1, Lq8/q4;->k0:Landroidx/lifecycle/H;

    .line 12
    .line 13
    iget-object v6, v1, Lq8/q4;->g0:Landroid/graphics/drawable/Drawable;

    .line 14
    .line 15
    iget-object v7, v1, Lq8/q4;->h0:Landroidx/lifecycle/H;

    .line 16
    .line 17
    iget-object v8, v1, Lq8/q4;->j0:Landroid/graphics/drawable/Drawable;

    .line 18
    .line 19
    iget-object v9, v1, Lq8/q4;->f0:Landroid/graphics/drawable/Drawable;

    .line 20
    .line 21
    iget-boolean v10, v1, Lq8/q4;->i0:Z

    .line 22
    .line 23
    const-wide/16 v11, 0x41

    .line 24
    .line 25
    and-long v13, v2, v11

    .line 26
    .line 27
    cmp-long v13, v13, v4

    .line 28
    .line 29
    const/4 v14, 0x0

    .line 30
    if-eqz v13, :cond_0

    .line 31
    .line 32
    if-eqz v0, :cond_0

    .line 33
    .line 34
    invoke-virtual {v0}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    check-cast v0, Ljava/lang/String;

    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_0
    move-object v0, v14

    .line 42
    :goto_0
    const-wide/16 v15, 0x44

    .line 43
    .line 44
    and-long v17, v2, v15

    .line 45
    .line 46
    cmp-long v13, v17, v4

    .line 47
    .line 48
    const/16 v17, 0x1

    .line 49
    .line 50
    const/16 v18, 0x0

    .line 51
    .line 52
    if-eqz v13, :cond_3

    .line 53
    .line 54
    if-nez v6, :cond_1

    .line 55
    .line 56
    move/from16 v19, v17

    .line 57
    .line 58
    goto :goto_1

    .line 59
    :cond_1
    move/from16 v19, v18

    .line 60
    .line 61
    :goto_1
    if-eqz v13, :cond_4

    .line 62
    .line 63
    if-eqz v19, :cond_2

    .line 64
    .line 65
    const-wide/16 v20, 0x4000

    .line 66
    .line 67
    :goto_2
    or-long v2, v2, v20

    .line 68
    .line 69
    goto :goto_3

    .line 70
    :cond_2
    const-wide/16 v20, 0x2000

    .line 71
    .line 72
    goto :goto_2

    .line 73
    :cond_3
    move/from16 v19, v18

    .line 74
    .line 75
    :cond_4
    :goto_3
    const-wide/16 v20, 0x42

    .line 76
    .line 77
    and-long v22, v2, v20

    .line 78
    .line 79
    cmp-long v13, v22, v4

    .line 80
    .line 81
    const/16 v22, 0x8

    .line 82
    .line 83
    if-eqz v13, :cond_8

    .line 84
    .line 85
    if-eqz v7, :cond_5

    .line 86
    .line 87
    invoke-virtual {v7}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 88
    .line 89
    .line 90
    move-result-object v7

    .line 91
    check-cast v7, Ljava/lang/String;

    .line 92
    .line 93
    goto :goto_4

    .line 94
    :cond_5
    move-object v7, v14

    .line 95
    :goto_4
    invoke-static {v7}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 96
    .line 97
    .line 98
    move-result v23

    .line 99
    if-eqz v13, :cond_7

    .line 100
    .line 101
    if-eqz v23, :cond_6

    .line 102
    .line 103
    const-wide/32 v24, 0x40000

    .line 104
    .line 105
    .line 106
    :goto_5
    or-long v2, v2, v24

    .line 107
    .line 108
    goto :goto_6

    .line 109
    :cond_6
    const-wide/32 v24, 0x20000

    .line 110
    .line 111
    .line 112
    goto :goto_5

    .line 113
    :cond_7
    :goto_6
    if-eqz v23, :cond_9

    .line 114
    .line 115
    move/from16 v13, v22

    .line 116
    .line 117
    goto :goto_7

    .line 118
    :cond_8
    move-object v7, v14

    .line 119
    :cond_9
    move/from16 v13, v18

    .line 120
    .line 121
    :goto_7
    const-wide/16 v23, 0x48

    .line 122
    .line 123
    and-long v25, v2, v23

    .line 124
    .line 125
    cmp-long v25, v25, v4

    .line 126
    .line 127
    if-eqz v25, :cond_c

    .line 128
    .line 129
    if-nez v8, :cond_a

    .line 130
    .line 131
    move/from16 v26, v17

    .line 132
    .line 133
    goto :goto_8

    .line 134
    :cond_a
    move/from16 v26, v18

    .line 135
    .line 136
    :goto_8
    if-eqz v25, :cond_d

    .line 137
    .line 138
    if-eqz v26, :cond_b

    .line 139
    .line 140
    const-wide/16 v27, 0x100

    .line 141
    .line 142
    :goto_9
    or-long v2, v2, v27

    .line 143
    .line 144
    goto :goto_a

    .line 145
    :cond_b
    const-wide/16 v27, 0x80

    .line 146
    .line 147
    goto :goto_9

    .line 148
    :cond_c
    move/from16 v26, v18

    .line 149
    .line 150
    :cond_d
    :goto_a
    const-wide/16 v27, 0x50

    .line 151
    .line 152
    and-long v29, v2, v27

    .line 153
    .line 154
    cmp-long v25, v29, v4

    .line 155
    .line 156
    if-eqz v25, :cond_10

    .line 157
    .line 158
    if-nez v9, :cond_e

    .line 159
    .line 160
    goto :goto_b

    .line 161
    :cond_e
    move/from16 v17, v18

    .line 162
    .line 163
    :goto_b
    if-eqz v25, :cond_11

    .line 164
    .line 165
    if-eqz v17, :cond_f

    .line 166
    .line 167
    const-wide/16 v29, 0x400

    .line 168
    .line 169
    :goto_c
    or-long v2, v2, v29

    .line 170
    .line 171
    goto :goto_d

    .line 172
    :cond_f
    const-wide/16 v29, 0x200

    .line 173
    .line 174
    goto :goto_c

    .line 175
    :cond_10
    move/from16 v17, v18

    .line 176
    .line 177
    :cond_11
    :goto_d
    const-wide/16 v29, 0x60

    .line 178
    .line 179
    and-long v31, v2, v29

    .line 180
    .line 181
    cmp-long v25, v31, v4

    .line 182
    .line 183
    if-eqz v25, :cond_16

    .line 184
    .line 185
    if-eqz v25, :cond_13

    .line 186
    .line 187
    if-eqz v10, :cond_12

    .line 188
    .line 189
    const-wide/32 v31, 0x11000

    .line 190
    .line 191
    .line 192
    :goto_e
    or-long v2, v2, v31

    .line 193
    .line 194
    goto :goto_f

    .line 195
    :cond_12
    const-wide/32 v31, 0x8800

    .line 196
    .line 197
    .line 198
    goto :goto_e

    .line 199
    :cond_13
    :goto_f
    if-eqz v10, :cond_14

    .line 200
    .line 201
    move/from16 v22, v18

    .line 202
    .line 203
    :cond_14
    if-eqz v10, :cond_15

    .line 204
    .line 205
    const/16 v18, 0x4

    .line 206
    .line 207
    :cond_15
    move-wide/from16 v31, v4

    .line 208
    .line 209
    move/from16 v4, v18

    .line 210
    .line 211
    move/from16 v10, v22

    .line 212
    .line 213
    goto :goto_10

    .line 214
    :cond_16
    move-wide/from16 v31, v4

    .line 215
    .line 216
    move/from16 v4, v18

    .line 217
    .line 218
    move v10, v4

    .line 219
    :goto_10
    and-long v22, v2, v23

    .line 220
    .line 221
    cmp-long v5, v22, v31

    .line 222
    .line 223
    if-eqz v5, :cond_18

    .line 224
    .line 225
    if-eqz v26, :cond_17

    .line 226
    .line 227
    iget-object v8, v1, Lq8/q4;->Z:Landroid/widget/ImageView;

    .line 228
    .line 229
    invoke-virtual {v8}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 230
    .line 231
    .line 232
    move-result-object v8

    .line 233
    move-wide/from16 v22, v11

    .line 234
    .line 235
    const v11, 0x7f08031b

    .line 236
    .line 237
    .line 238
    invoke-static {v8, v11}, LBj/a;->f(Landroid/content/Context;I)Landroid/graphics/drawable/Drawable;

    .line 239
    .line 240
    .line 241
    move-result-object v8

    .line 242
    goto :goto_11

    .line 243
    :cond_17
    move-wide/from16 v22, v11

    .line 244
    .line 245
    goto :goto_11

    .line 246
    :cond_18
    move-wide/from16 v22, v11

    .line 247
    .line 248
    move-object v8, v14

    .line 249
    :goto_11
    and-long v11, v2, v27

    .line 250
    .line 251
    cmp-long v11, v11, v31

    .line 252
    .line 253
    if-eqz v11, :cond_19

    .line 254
    .line 255
    if-eqz v17, :cond_1a

    .line 256
    .line 257
    iget-object v9, v1, Lq8/q4;->c0:Landroid/widget/ImageView;

    .line 258
    .line 259
    invoke-virtual {v9}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 260
    .line 261
    .line 262
    move-result-object v9

    .line 263
    const v12, 0x7f0804f7

    .line 264
    .line 265
    .line 266
    invoke-static {v9, v12}, LBj/a;->f(Landroid/content/Context;I)Landroid/graphics/drawable/Drawable;

    .line 267
    .line 268
    .line 269
    move-result-object v9

    .line 270
    goto :goto_12

    .line 271
    :cond_19
    move-object v9, v14

    .line 272
    :cond_1a
    :goto_12
    and-long/2addr v15, v2

    .line 273
    cmp-long v12, v15, v31

    .line 274
    .line 275
    if-eqz v12, :cond_1c

    .line 276
    .line 277
    if-eqz v19, :cond_1b

    .line 278
    .line 279
    iget-object v6, v1, Lq8/q4;->d0:Landroid/widget/ImageView;

    .line 280
    .line 281
    invoke-virtual {v6}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 282
    .line 283
    .line 284
    move-result-object v6

    .line 285
    const v14, 0x7f0804ef

    .line 286
    .line 287
    .line 288
    invoke-static {v6, v14}, LBj/a;->f(Landroid/content/Context;I)Landroid/graphics/drawable/Drawable;

    .line 289
    .line 290
    .line 291
    move-result-object v6

    .line 292
    :cond_1b
    move-object v14, v6

    .line 293
    :cond_1c
    and-long v15, v2, v29

    .line 294
    .line 295
    cmp-long v6, v15, v31

    .line 296
    .line 297
    if-eqz v6, :cond_1d

    .line 298
    .line 299
    iget-object v6, v1, Lq8/q4;->X:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 300
    .line 301
    invoke-virtual {v6, v10}, Landroid/view/View;->setVisibility(I)V

    .line 302
    .line 303
    .line 304
    iget-object v6, v1, Lq8/q4;->c0:Landroid/widget/ImageView;

    .line 305
    .line 306
    invoke-virtual {v6, v4}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 307
    .line 308
    .line 309
    iget-object v6, v1, Lq8/q4;->d0:Landroid/widget/ImageView;

    .line 310
    .line 311
    invoke-virtual {v6, v4}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 312
    .line 313
    .line 314
    :cond_1d
    if-eqz v5, :cond_1e

    .line 315
    .line 316
    iget-object v4, v1, Lq8/q4;->Z:Landroid/widget/ImageView;

    .line 317
    .line 318
    invoke-virtual {v4, v8}, Landroid/widget/ImageView;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 319
    .line 320
    .line 321
    :cond_1e
    and-long v4, v2, v22

    .line 322
    .line 323
    cmp-long v4, v4, v31

    .line 324
    .line 325
    if-eqz v4, :cond_1f

    .line 326
    .line 327
    iget-object v4, v1, Lq8/q4;->a0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 328
    .line 329
    invoke-static {v4, v0}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 330
    .line 331
    .line 332
    :cond_1f
    if-eqz v11, :cond_20

    .line 333
    .line 334
    iget-object v0, v1, Lq8/q4;->c0:Landroid/widget/ImageView;

    .line 335
    .line 336
    invoke-virtual {v0, v9}, Landroid/widget/ImageView;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 337
    .line 338
    .line 339
    :cond_20
    if-eqz v12, :cond_21

    .line 340
    .line 341
    iget-object v0, v1, Lq8/q4;->d0:Landroid/widget/ImageView;

    .line 342
    .line 343
    invoke-virtual {v0, v14}, Landroid/widget/ImageView;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 344
    .line 345
    .line 346
    :cond_21
    and-long v2, v2, v20

    .line 347
    .line 348
    cmp-long v0, v2, v31

    .line 349
    .line 350
    if-eqz v0, :cond_22

    .line 351
    .line 352
    iget-object v0, v1, Lq8/q4;->e0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 353
    .line 354
    invoke-static {v0, v7}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 355
    .line 356
    .line 357
    iget-object v0, v1, Lq8/q4;->e0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 358
    .line 359
    invoke-virtual {v0, v13}, Landroid/view/View;->setVisibility(I)V

    .line 360
    .line 361
    .line 362
    :cond_22
    return-void

    .line 363
    :catchall_0
    move-exception v0

    .line 364
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 365
    throw v0
.end method

.method public final o0(Landroid/graphics/drawable/Drawable;)V
    .locals 4

    .line 1
    iput-object p1, p0, Lq8/q4;->j0:Landroid/graphics/drawable/Drawable;

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/r4;->l0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x8

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/r4;->l0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    const/16 p1, 0xa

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

.method public final p0(Landroidx/lifecycle/H;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/lifecycle/H<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, v0, p1}, Landroidx/databinding/ViewDataBinding;->m0(ILandroidx/lifecycle/H;)V

    .line 3
    .line 4
    .line 5
    iput-object p1, p0, Lq8/q4;->k0:Landroidx/lifecycle/H;

    .line 6
    .line 7
    monitor-enter p0

    .line 8
    :try_start_0
    iget-wide v0, p0, Lq8/r4;->l0:J

    .line 9
    .line 10
    const-wide/16 v2, 0x1

    .line 11
    .line 12
    or-long/2addr v0, v2

    .line 13
    iput-wide v0, p0, Lq8/r4;->l0:J

    .line 14
    .line 15
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 16
    const/16 p1, 0xb

    .line 17
    .line 18
    invoke-virtual {p0, p1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 22
    .line 23
    .line 24
    return-void

    .line 25
    :catchall_0
    move-exception p1

    .line 26
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 27
    throw p1
.end method

.method public final q0(Z)V
    .locals 4

    .line 1
    iput-boolean p1, p0, Lq8/q4;->i0:Z

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/r4;->l0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x20

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/r4;->l0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    const/16 p1, 0xcb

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

.method public final r0(Landroid/graphics/drawable/Drawable;)V
    .locals 4

    .line 1
    iput-object p1, p0, Lq8/q4;->f0:Landroid/graphics/drawable/Drawable;

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/r4;->l0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x10

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/r4;->l0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    const/16 p1, 0x12c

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

.method public final s0(Landroid/graphics/drawable/Drawable;)V
    .locals 4

    .line 1
    iput-object p1, p0, Lq8/q4;->g0:Landroid/graphics/drawable/Drawable;

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/r4;->l0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x4

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/r4;->l0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    const/16 p1, 0x151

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

.method public final t0(Landroidx/lifecycle/H;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/lifecycle/H<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-virtual {p0, v0, p1}, Landroidx/databinding/ViewDataBinding;->m0(ILandroidx/lifecycle/H;)V

    .line 3
    .line 4
    .line 5
    iput-object p1, p0, Lq8/q4;->h0:Landroidx/lifecycle/H;

    .line 6
    .line 7
    monitor-enter p0

    .line 8
    :try_start_0
    iget-wide v0, p0, Lq8/r4;->l0:J

    .line 9
    .line 10
    const-wide/16 v2, 0x2

    .line 11
    .line 12
    or-long/2addr v0, v2

    .line 13
    iput-wide v0, p0, Lq8/r4;->l0:J

    .line 14
    .line 15
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 16
    const/16 p1, 0x159

    .line 17
    .line 18
    invoke-virtual {p0, p1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 22
    .line 23
    .line 24
    return-void

    .line 25
    :catchall_0
    move-exception p1

    .line 26
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 27
    throw p1
.end method

.method public final v()Z
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-wide v0, p0, Lq8/r4;->l0:J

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
    iput-wide v0, p0, Lq8/r4;->l0:J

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
