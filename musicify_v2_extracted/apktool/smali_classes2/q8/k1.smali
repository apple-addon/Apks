.class public final Lq8/k1;
.super Lq8/j1;
.source "MusicApp"

# interfaces
.implements LU8/b$a;


# instance fields
.field public final g0:LU8/b;

.field public h0:J


# direct methods
.method public constructor <init>(Landroidx/databinding/f;Landroid/view/View;)V
    .locals 6

    .line 1
    const/4 v0, 0x2

    .line 2
    const/4 v1, 0x0

    .line 3
    invoke-static {p1, p2, v0, v1, v1}, Landroidx/databinding/ViewDataBinding;->C(Landroidx/databinding/f;Landroid/view/View;ILandroidx/databinding/ViewDataBinding$f;Landroid/util/SparseIntArray;)[Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const/4 v2, 0x0

    .line 8
    aget-object v2, v0, v2

    .line 9
    .line 10
    check-cast v2, Landroid/widget/FrameLayout;

    .line 11
    .line 12
    const/4 v3, 0x1

    .line 13
    aget-object v0, v0, v3

    .line 14
    .line 15
    check-cast v0, Landroid/widget/ImageView;

    .line 16
    .line 17
    invoke-direct {p0, p1, p2, v2, v0}, Lq8/j1;-><init>(Landroidx/databinding/f;Landroid/view/View;Landroid/widget/FrameLayout;Landroid/widget/ImageView;)V

    .line 18
    .line 19
    .line 20
    const-wide/16 v4, -0x1

    .line 21
    .line 22
    iput-wide v4, p0, Lq8/k1;->h0:J

    .line 23
    .line 24
    iget-object p1, p0, Lq8/j1;->X:Landroid/widget/FrameLayout;

    .line 25
    .line 26
    invoke-virtual {p1, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 27
    .line 28
    .line 29
    iget-object p1, p0, Lq8/j1;->Y:Landroid/widget/ImageView;

    .line 30
    .line 31
    invoke-virtual {p1, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 32
    .line 33
    .line 34
    const p1, 0x7f0a02dc

    .line 35
    .line 36
    .line 37
    invoke-virtual {p2, p1, p0}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 38
    .line 39
    .line 40
    new-instance p1, LU8/b;

    .line 41
    .line 42
    invoke-direct {p1, p0, v3}, LU8/b;-><init>(LU8/b$a;I)V

    .line 43
    .line 44
    .line 45
    iput-object p1, p0, Lq8/k1;->g0:LU8/b;

    .line 46
    .line 47
    invoke-virtual {p0}, Lq8/k1;->x()V

    .line 48
    .line 49
    .line 50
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

.method public final a(Landroid/view/View;I)V
    .locals 0

    .line 1
    iget-object p0, p0, Lq8/j1;->e0:Lcom/apple/android/music/common/R0;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-interface {p0, p1}, Lcom/apple/android/music/common/R0;->h(Landroid/view/View;)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public final j0(ILjava/lang/Object;)Z
    .locals 2

    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne v0, p1, :cond_0

    .line 3
    .line 4
    check-cast p2, Ljava/lang/String;

    .line 5
    .line 6
    invoke-virtual {p0, p2}, Lq8/k1;->o0(Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    return v0

    .line 10
    :cond_0
    const/16 v1, 0x39

    .line 11
    .line 12
    if-ne v1, p1, :cond_1

    .line 13
    .line 14
    check-cast p2, Ljava/lang/Boolean;

    .line 15
    .line 16
    invoke-virtual {p0, p2}, Lq8/k1;->p0(Ljava/lang/Boolean;)V

    .line 17
    .line 18
    .line 19
    return v0

    .line 20
    :cond_1
    const/16 v1, 0x16c

    .line 21
    .line 22
    if-ne v1, p1, :cond_2

    .line 23
    .line 24
    check-cast p2, Ljava/lang/Boolean;

    .line 25
    .line 26
    invoke-virtual {p0, p2}, Lq8/k1;->u0(Ljava/lang/Boolean;)V

    .line 27
    .line 28
    .line 29
    return v0

    .line 30
    :cond_2
    const/16 v1, 0x5f

    .line 31
    .line 32
    if-ne v1, p1, :cond_3

    .line 33
    .line 34
    check-cast p2, Lcom/apple/android/music/common/R0;

    .line 35
    .line 36
    invoke-virtual {p0, p2}, Lq8/k1;->s0(Lcom/apple/android/music/common/R0;)V

    .line 37
    .line 38
    .line 39
    return v0

    .line 40
    :cond_3
    const/16 v1, 0x3a

    .line 41
    .line 42
    if-ne v1, p1, :cond_4

    .line 43
    .line 44
    check-cast p2, Landroid/graphics/drawable/Drawable;

    .line 45
    .line 46
    invoke-virtual {p0, p2}, Lq8/k1;->q0(Landroid/graphics/drawable/Drawable;)V

    .line 47
    .line 48
    .line 49
    return v0

    .line 50
    :cond_4
    const/16 v1, 0xd3

    .line 51
    .line 52
    if-ne v1, p1, :cond_5

    .line 53
    .line 54
    check-cast p2, Ljava/lang/Boolean;

    .line 55
    .line 56
    invoke-virtual {p0, p2}, Lq8/k1;->t0(Ljava/lang/Boolean;)V

    .line 57
    .line 58
    .line 59
    return v0

    .line 60
    :cond_5
    const/16 v1, 0x3d

    .line 61
    .line 62
    if-ne v1, p1, :cond_6

    .line 63
    .line 64
    check-cast p2, Lcom/apple/android/music/collection/mediaapi/viewmodel/a;

    .line 65
    .line 66
    invoke-virtual {p0, p2}, Lq8/k1;->r0(Lcom/apple/android/music/collection/mediaapi/viewmodel/a;)V

    .line 67
    .line 68
    .line 69
    return v0

    .line 70
    :cond_6
    const/4 p0, 0x0

    .line 71
    return p0
.end method

.method public final l()V
    .locals 25

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v2, v1, Lq8/k1;->h0:J

    .line 5
    .line 6
    const-wide/16 v4, 0x0

    .line 7
    .line 8
    iput-wide v4, v1, Lq8/k1;->h0:J

    .line 9
    .line 10
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    iget-object v6, v1, Lq8/j1;->c0:Ljava/lang/String;

    .line 12
    .line 13
    iget-object v7, v1, Lq8/j1;->f0:Ljava/lang/Boolean;

    .line 14
    .line 15
    iget-object v8, v1, Lq8/j1;->b0:Ljava/lang/Boolean;

    .line 16
    .line 17
    iget-object v9, v1, Lq8/j1;->Z:Landroid/graphics/drawable/Drawable;

    .line 18
    .line 19
    iget-object v10, v1, Lq8/j1;->d0:Ljava/lang/Boolean;

    .line 20
    .line 21
    iget-object v11, v1, Lq8/j1;->a0:Lcom/apple/android/music/collection/mediaapi/viewmodel/a;

    .line 22
    .line 23
    const-wide/16 v12, 0x82

    .line 24
    .line 25
    and-long v14, v2, v12

    .line 26
    .line 27
    cmp-long v14, v14, v4

    .line 28
    .line 29
    const/4 v15, 0x1

    .line 30
    const/16 v16, 0x0

    .line 31
    .line 32
    if-eqz v14, :cond_2

    .line 33
    .line 34
    if-nez v7, :cond_0

    .line 35
    .line 36
    move/from16 v17, v15

    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_0
    move/from16 v17, v16

    .line 40
    .line 41
    :goto_0
    if-eqz v14, :cond_3

    .line 42
    .line 43
    if-eqz v17, :cond_1

    .line 44
    .line 45
    const-wide/16 v18, 0x800

    .line 46
    .line 47
    :goto_1
    or-long v2, v2, v18

    .line 48
    .line 49
    goto :goto_2

    .line 50
    :cond_1
    const-wide/16 v18, 0x400

    .line 51
    .line 52
    goto :goto_1

    .line 53
    :cond_2
    move/from16 v17, v16

    .line 54
    .line 55
    :cond_3
    :goto_2
    const-wide/16 v18, 0x84

    .line 56
    .line 57
    and-long v20, v2, v18

    .line 58
    .line 59
    cmp-long v14, v20, v4

    .line 60
    .line 61
    if-eqz v14, :cond_6

    .line 62
    .line 63
    invoke-static {v8}, Landroidx/databinding/ViewDataBinding;->f0(Ljava/lang/Boolean;)Z

    .line 64
    .line 65
    .line 66
    move-result v8

    .line 67
    if-eqz v14, :cond_5

    .line 68
    .line 69
    if-eqz v8, :cond_4

    .line 70
    .line 71
    const-wide/16 v20, 0x200

    .line 72
    .line 73
    :goto_3
    or-long v2, v2, v20

    .line 74
    .line 75
    goto :goto_4

    .line 76
    :cond_4
    const-wide/16 v20, 0x100

    .line 77
    .line 78
    goto :goto_3

    .line 79
    :cond_5
    :goto_4
    if-eqz v8, :cond_6

    .line 80
    .line 81
    iget-object v8, v1, Lq8/j1;->Y:Landroid/widget/ImageView;

    .line 82
    .line 83
    invoke-virtual {v8}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 84
    .line 85
    .line 86
    move-result-object v8

    .line 87
    const v14, 0x7f0b0083

    .line 88
    .line 89
    .line 90
    invoke-virtual {v8, v14}, Landroid/content/res/Resources;->getInteger(I)I

    .line 91
    .line 92
    .line 93
    move-result v8

    .line 94
    goto :goto_5

    .line 95
    :cond_6
    move/from16 v8, v16

    .line 96
    .line 97
    :goto_5
    const-wide/16 v20, 0x90

    .line 98
    .line 99
    and-long v20, v2, v20

    .line 100
    .line 101
    cmp-long v14, v20, v4

    .line 102
    .line 103
    const-wide/16 v20, 0xe0

    .line 104
    .line 105
    and-long v20, v2, v20

    .line 106
    .line 107
    cmp-long v20, v20, v4

    .line 108
    .line 109
    and-long/2addr v12, v2

    .line 110
    cmp-long v12, v12, v4

    .line 111
    .line 112
    if-eqz v12, :cond_8

    .line 113
    .line 114
    if-eqz v17, :cond_7

    .line 115
    .line 116
    move v7, v15

    .line 117
    goto :goto_6

    .line 118
    :cond_7
    invoke-virtual {v7}, Ljava/lang/Boolean;->booleanValue()Z

    .line 119
    .line 120
    .line 121
    move-result v7

    .line 122
    goto :goto_6

    .line 123
    :cond_8
    move/from16 v7, v16

    .line 124
    .line 125
    :goto_6
    const-wide/16 v21, 0xa0

    .line 126
    .line 127
    and-long v21, v2, v21

    .line 128
    .line 129
    cmp-long v13, v21, v4

    .line 130
    .line 131
    if-eqz v13, :cond_a

    .line 132
    .line 133
    iget-object v13, v1, Lq8/j1;->X:Landroid/widget/FrameLayout;

    .line 134
    .line 135
    sget-object v17, Lq8/T1;->a:Landroid/view/animation/PathInterpolator;

    .line 136
    .line 137
    move-wide/from16 v21, v4

    .line 138
    .line 139
    const-string v4, "view"

    .line 140
    .line 141
    invoke-static {v13, v4}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 142
    .line 143
    .line 144
    if-eqz v10, :cond_9

    .line 145
    .line 146
    invoke-virtual {v10}, Ljava/lang/Boolean;->booleanValue()Z

    .line 147
    .line 148
    .line 149
    move-result v16

    .line 150
    :cond_9
    invoke-static/range {v16 .. v16}, Lm7/f$b$a;->a(Z)Lm7/f$b;

    .line 151
    .line 152
    .line 153
    move-result-object v4

    .line 154
    int-to-float v5, v15

    .line 155
    invoke-virtual {v13}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 156
    .line 157
    .line 158
    move-result-object v16

    .line 159
    invoke-virtual/range {v16 .. v16}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 160
    .line 161
    .line 162
    move-result-object v0

    .line 163
    iget v0, v0, Landroid/util/DisplayMetrics;->density:F

    .line 164
    .line 165
    mul-float/2addr v5, v0

    .line 166
    float-to-int v0, v5

    .line 167
    new-instance v5, Landroid/graphics/drawable/GradientDrawable;

    .line 168
    .line 169
    invoke-direct {v5}, Landroid/graphics/drawable/GradientDrawable;-><init>()V

    .line 170
    .line 171
    .line 172
    invoke-virtual {v5, v15}, Landroid/graphics/drawable/GradientDrawable;->setShape(I)V

    .line 173
    .line 174
    .line 175
    iget v15, v4, Lm7/f$b;->a:I

    .line 176
    .line 177
    invoke-virtual {v5, v15}, Landroid/graphics/drawable/GradientDrawable;->setColor(I)V

    .line 178
    .line 179
    .line 180
    move-wide/from16 v23, v2

    .line 181
    .line 182
    iget-object v2, v4, Lm7/f$b;->c:Landroid/graphics/PorterDuff$Mode;

    .line 183
    .line 184
    invoke-virtual {v5, v2}, Landroid/graphics/drawable/Drawable;->setTintMode(Landroid/graphics/PorterDuff$Mode;)V

    .line 185
    .line 186
    .line 187
    iget v3, v4, Lm7/f$b;->b:I

    .line 188
    .line 189
    invoke-virtual {v5, v0, v3}, Landroid/graphics/drawable/GradientDrawable;->setStroke(II)V

    .line 190
    .line 191
    .line 192
    new-instance v0, Landroid/graphics/PorterDuffColorFilter;

    .line 193
    .line 194
    invoke-direct {v0, v15, v2}, Landroid/graphics/PorterDuffColorFilter;-><init>(ILandroid/graphics/PorterDuff$Mode;)V

    .line 195
    .line 196
    .line 197
    invoke-virtual {v5, v0}, Landroid/graphics/drawable/GradientDrawable;->setColorFilter(Landroid/graphics/ColorFilter;)V

    .line 198
    .line 199
    .line 200
    invoke-virtual {v13, v5}, Landroid/view/View;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 201
    .line 202
    .line 203
    const/4 v0, 0x1

    .line 204
    invoke-virtual {v13, v0}, Landroid/view/View;->setClipToOutline(Z)V

    .line 205
    .line 206
    .line 207
    sget-object v0, Landroid/view/ViewOutlineProvider;->BACKGROUND:Landroid/view/ViewOutlineProvider;

    .line 208
    .line 209
    invoke-virtual {v13, v0}, Landroid/view/View;->setOutlineProvider(Landroid/view/ViewOutlineProvider;)V

    .line 210
    .line 211
    .line 212
    goto :goto_7

    .line 213
    :cond_a
    move-wide/from16 v23, v2

    .line 214
    .line 215
    move-wide/from16 v21, v4

    .line 216
    .line 217
    :goto_7
    if-eqz v12, :cond_b

    .line 218
    .line 219
    iget-object v0, v1, Lq8/j1;->X:Landroid/widget/FrameLayout;

    .line 220
    .line 221
    invoke-virtual {v0, v7}, Landroid/view/View;->setEnabled(Z)V

    .line 222
    .line 223
    .line 224
    :cond_b
    const-wide/16 v2, 0x81

    .line 225
    .line 226
    and-long v2, v23, v2

    .line 227
    .line 228
    cmp-long v0, v2, v21

    .line 229
    .line 230
    const/4 v2, 0x4

    .line 231
    if-eqz v0, :cond_c

    .line 232
    .line 233
    sget v0, Landroidx/databinding/ViewDataBinding;->L:I

    .line 234
    .line 235
    if-lt v0, v2, :cond_c

    .line 236
    .line 237
    iget-object v0, v1, Lq8/j1;->X:Landroid/widget/FrameLayout;

    .line 238
    .line 239
    invoke-virtual {v0, v6}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 240
    .line 241
    .line 242
    :cond_c
    const-wide/16 v3, 0x80

    .line 243
    .line 244
    and-long v3, v23, v3

    .line 245
    .line 246
    cmp-long v0, v3, v21

    .line 247
    .line 248
    if-eqz v0, :cond_d

    .line 249
    .line 250
    iget-object v0, v1, Lq8/j1;->X:Landroid/widget/FrameLayout;

    .line 251
    .line 252
    iget-object v3, v1, Lq8/k1;->g0:LU8/b;

    .line 253
    .line 254
    invoke-virtual {v0, v3}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 255
    .line 256
    .line 257
    :cond_d
    if-eqz v14, :cond_e

    .line 258
    .line 259
    iget-object v0, v1, Lq8/j1;->Y:Landroid/widget/ImageView;

    .line 260
    .line 261
    invoke-virtual {v0, v9}, Landroid/widget/ImageView;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 262
    .line 263
    .line 264
    :cond_e
    and-long v3, v23, v18

    .line 265
    .line 266
    cmp-long v0, v3, v21

    .line 267
    .line 268
    if-eqz v0, :cond_f

    .line 269
    .line 270
    iget-object v0, v1, Lq8/j1;->Y:Landroid/widget/ImageView;

    .line 271
    .line 272
    sget-object v3, Lq8/G0;->a:Ljava/text/DateFormat;

    .line 273
    .line 274
    if-eqz v0, :cond_f

    .line 275
    .line 276
    int-to-float v3, v8

    .line 277
    invoke-virtual {v0, v3}, Landroid/view/View;->setRotationY(F)V

    .line 278
    .line 279
    .line 280
    :cond_f
    if-eqz v20, :cond_1a

    .line 281
    .line 282
    iget-object v0, v1, Lq8/j1;->Y:Landroid/widget/ImageView;

    .line 283
    .line 284
    sget-object v1, Lq8/T1;->a:Landroid/view/animation/PathInterpolator;

    .line 285
    .line 286
    const-string v1, "view"

    .line 287
    .line 288
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 289
    .line 290
    .line 291
    if-nez v11, :cond_10

    .line 292
    .line 293
    goto/16 :goto_a

    .line 294
    .line 295
    :cond_10
    sget-object v1, Lq8/T1$a;->a:[I

    .line 296
    .line 297
    invoke-virtual {v11}, Ljava/lang/Enum;->ordinal()I

    .line 298
    .line 299
    .line 300
    move-result v3

    .line 301
    aget v1, v1, v3

    .line 302
    .line 303
    const/4 v3, 0x1

    .line 304
    if-eq v1, v3, :cond_15

    .line 305
    .line 306
    const/4 v3, 0x2

    .line 307
    if-eq v1, v3, :cond_14

    .line 308
    .line 309
    const/4 v3, 0x3

    .line 310
    if-eq v1, v3, :cond_13

    .line 311
    .line 312
    if-eq v1, v2, :cond_12

    .line 313
    .line 314
    const/4 v2, 0x5

    .line 315
    if-ne v1, v2, :cond_11

    .line 316
    .line 317
    const v1, 0x7f080432

    .line 318
    .line 319
    .line 320
    goto :goto_8

    .line 321
    :cond_11
    new-instance v0, Lai/n;

    .line 322
    .line 323
    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    .line 324
    .line 325
    .line 326
    throw v0

    .line 327
    :cond_12
    const v1, 0x7f0804d8

    .line 328
    .line 329
    .line 330
    goto :goto_8

    .line 331
    :cond_13
    const v1, 0x7f0805ea

    .line 332
    .line 333
    .line 334
    goto :goto_8

    .line 335
    :cond_14
    const v1, 0x7f0805e9

    .line 336
    .line 337
    .line 338
    goto :goto_8

    .line 339
    :cond_15
    const v1, 0x7f0805e8

    .line 340
    .line 341
    .line 342
    :goto_8
    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 343
    .line 344
    .line 345
    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 346
    .line 347
    invoke-static {v10, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 348
    .line 349
    .line 350
    move-result v1

    .line 351
    if-eqz v1, :cond_16

    .line 352
    .line 353
    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 354
    .line 355
    .line 356
    move-result-object v1

    .line 357
    const v2, 0x7f06005a

    .line 358
    .line 359
    .line 360
    invoke-static {v1, v2}, Ll2/a;->b(Landroid/content/Context;I)Landroid/content/res/ColorStateList;

    .line 361
    .line 362
    .line 363
    move-result-object v1

    .line 364
    goto :goto_9

    .line 365
    :cond_16
    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 366
    .line 367
    invoke-static {v10, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 368
    .line 369
    .line 370
    move-result v1

    .line 371
    if-eqz v1, :cond_17

    .line 372
    .line 373
    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 374
    .line 375
    .line 376
    move-result-object v1

    .line 377
    const v2, 0x7f060059

    .line 378
    .line 379
    .line 380
    invoke-static {v1, v2}, Ll2/a;->b(Landroid/content/Context;I)Landroid/content/res/ColorStateList;

    .line 381
    .line 382
    .line 383
    move-result-object v1

    .line 384
    goto :goto_9

    .line 385
    :cond_17
    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 386
    .line 387
    .line 388
    move-result-object v1

    .line 389
    const v2, 0x7f060058

    .line 390
    .line 391
    .line 392
    invoke-static {v1, v2}, Ll2/a;->b(Landroid/content/Context;I)Landroid/content/res/ColorStateList;

    .line 393
    .line 394
    .line 395
    move-result-object v1

    .line 396
    :goto_9
    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setImageTintList(Landroid/content/res/ColorStateList;)V

    .line 397
    .line 398
    .line 399
    sget-object v1, Lcom/apple/android/music/collection/mediaapi/viewmodel/a;->DOWNLOADING:Lcom/apple/android/music/collection/mediaapi/viewmodel/a;

    .line 400
    .line 401
    if-ne v11, v1, :cond_18

    .line 402
    .line 403
    new-instance v1, Lcom/apple/android/music/common/views/P;

    .line 404
    .line 405
    const/4 v3, 0x2

    .line 406
    invoke-direct {v1, v0, v3}, Lcom/apple/android/music/common/views/P;-><init>(Ljava/lang/Object;I)V

    .line 407
    .line 408
    .line 409
    invoke-virtual {v0, v1}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    .line 410
    .line 411
    .line 412
    return-void

    .line 413
    :cond_18
    invoke-virtual {v0}, Landroid/widget/ImageView;->getDrawable()Landroid/graphics/drawable/Drawable;

    .line 414
    .line 415
    .line 416
    move-result-object v0

    .line 417
    instance-of v1, v0, Landroid/graphics/drawable/AnimatedVectorDrawable;

    .line 418
    .line 419
    if-eqz v1, :cond_19

    .line 420
    .line 421
    check-cast v0, Landroid/graphics/drawable/AnimatedVectorDrawable;

    .line 422
    .line 423
    invoke-virtual {v0}, Landroid/graphics/drawable/AnimatedVectorDrawable;->isRunning()Z

    .line 424
    .line 425
    .line 426
    move-result v1

    .line 427
    if-eqz v1, :cond_1a

    .line 428
    .line 429
    invoke-virtual {v0}, Landroid/graphics/drawable/AnimatedVectorDrawable;->stop()V

    .line 430
    .line 431
    .line 432
    return-void

    .line 433
    :cond_19
    instance-of v1, v0, Lw5/d;

    .line 434
    .line 435
    if-eqz v1, :cond_1a

    .line 436
    .line 437
    check-cast v0, Lw5/d;

    .line 438
    .line 439
    invoke-virtual {v0}, Lw5/d;->isRunning()Z

    .line 440
    .line 441
    .line 442
    move-result v1

    .line 443
    if-eqz v1, :cond_1a

    .line 444
    .line 445
    invoke-virtual {v0}, Lw5/d;->stop()V

    .line 446
    .line 447
    .line 448
    :cond_1a
    :goto_a
    return-void

    .line 449
    :catchall_0
    move-exception v0

    .line 450
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 451
    throw v0
.end method

.method public final o0(Ljava/lang/String;)V
    .locals 4

    .line 1
    iput-object p1, p0, Lq8/j1;->c0:Ljava/lang/String;

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/k1;->h0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x1

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/k1;->h0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    const/4 p1, 0x1

    .line 13
    invoke-virtual {p0, p1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 17
    .line 18
    .line 19
    return-void

    .line 20
    :catchall_0
    move-exception p1

    .line 21
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 22
    throw p1
.end method

.method public final p0(Ljava/lang/Boolean;)V
    .locals 4

    .line 1
    iput-object p1, p0, Lq8/j1;->f0:Ljava/lang/Boolean;

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/k1;->h0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x2

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/k1;->h0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    const/16 p1, 0x39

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

.method public final q0(Landroid/graphics/drawable/Drawable;)V
    .locals 4

    .line 1
    iput-object p1, p0, Lq8/j1;->Z:Landroid/graphics/drawable/Drawable;

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/k1;->h0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x10

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/k1;->h0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    const/16 p1, 0x3a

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

.method public final r0(Lcom/apple/android/music/collection/mediaapi/viewmodel/a;)V
    .locals 4

    .line 1
    iput-object p1, p0, Lq8/j1;->a0:Lcom/apple/android/music/collection/mediaapi/viewmodel/a;

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/k1;->h0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x40

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/k1;->h0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    const/16 p1, 0x3d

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

.method public final s0(Lcom/apple/android/music/common/R0;)V
    .locals 4

    .line 1
    iput-object p1, p0, Lq8/j1;->e0:Lcom/apple/android/music/common/R0;

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/k1;->h0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x8

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/k1;->h0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    const/16 p1, 0x5f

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

.method public final t0(Ljava/lang/Boolean;)V
    .locals 4

    .line 1
    iput-object p1, p0, Lq8/j1;->d0:Ljava/lang/Boolean;

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/k1;->h0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x20

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/k1;->h0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    const/16 p1, 0xd3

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

.method public final u0(Ljava/lang/Boolean;)V
    .locals 4

    .line 1
    iput-object p1, p0, Lq8/j1;->b0:Ljava/lang/Boolean;

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/k1;->h0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x4

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/k1;->h0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    const/16 p1, 0x16c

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
    iget-wide v0, p0, Lq8/k1;->h0:J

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
    const-wide/16 v0, 0x80

    .line 3
    .line 4
    :try_start_0
    iput-wide v0, p0, Lq8/k1;->h0:J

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
