.class public final Lq8/g1;
.super Lq8/f1;
.source "MusicApp"

# interfaces
.implements LU8/b$a;


# instance fields
.field public final f0:Landroid/widget/ImageView;

.field public final g0:LU8/b;

.field public h0:J


# direct methods
.method public constructor <init>(Landroidx/databinding/f;Landroid/view/View;)V
    .locals 4

    .line 1
    const/4 v0, 0x3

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
    check-cast v2, Landroid/widget/LinearLayout;

    .line 11
    .line 12
    const/4 v3, 0x2

    .line 13
    aget-object v3, v0, v3

    .line 14
    .line 15
    check-cast v3, Lcom/apple/android/music/common/views/CustomTextView;

    .line 16
    .line 17
    invoke-direct {p0, p1, p2, v2, v3}, Lq8/f1;-><init>(Landroidx/databinding/f;Landroid/view/View;Landroid/widget/LinearLayout;Lcom/apple/android/music/common/views/CustomTextView;)V

    .line 18
    .line 19
    .line 20
    const-wide/16 v2, -0x1

    .line 21
    .line 22
    iput-wide v2, p0, Lq8/g1;->h0:J

    .line 23
    .line 24
    iget-object p1, p0, Lq8/f1;->X:Landroid/widget/LinearLayout;

    .line 25
    .line 26
    invoke-virtual {p1, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 27
    .line 28
    .line 29
    iget-object p1, p0, Lq8/f1;->Y:Lcom/apple/android/music/common/views/CustomTextView;

    .line 30
    .line 31
    invoke-virtual {p1, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 32
    .line 33
    .line 34
    const/4 p1, 0x1

    .line 35
    aget-object v0, v0, p1

    .line 36
    .line 37
    check-cast v0, Landroid/widget/ImageView;

    .line 38
    .line 39
    iput-object v0, p0, Lq8/g1;->f0:Landroid/widget/ImageView;

    .line 40
    .line 41
    invoke-virtual {v0, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 42
    .line 43
    .line 44
    const v0, 0x7f0a02dc

    .line 45
    .line 46
    .line 47
    invoke-virtual {p2, v0, p0}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 48
    .line 49
    .line 50
    new-instance p2, LU8/b;

    .line 51
    .line 52
    invoke-direct {p2, p0, p1}, LU8/b;-><init>(LU8/b$a;I)V

    .line 53
    .line 54
    .line 55
    iput-object p2, p0, Lq8/g1;->g0:LU8/b;

    .line 56
    .line 57
    invoke-virtual {p0}, Lq8/g1;->x()V

    .line 58
    .line 59
    .line 60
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
    iget-object p0, p0, Lq8/f1;->e0:Lcom/apple/android/music/common/R0;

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
    invoke-virtual {p0, p2}, Lq8/g1;->o0(Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    return v0

    .line 10
    :cond_0
    const/16 v1, 0x3a

    .line 11
    .line 12
    if-ne v1, p1, :cond_1

    .line 13
    .line 14
    check-cast p2, Landroid/graphics/drawable/Drawable;

    .line 15
    .line 16
    invoke-virtual {p0, p2}, Lq8/g1;->p0(Landroid/graphics/drawable/Drawable;)V

    .line 17
    .line 18
    .line 19
    return v0

    .line 20
    :cond_1
    const/16 v1, 0xe7

    .line 21
    .line 22
    if-ne v1, p1, :cond_2

    .line 23
    .line 24
    check-cast p2, Ljava/lang/Boolean;

    .line 25
    .line 26
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 27
    .line 28
    .line 29
    return v0

    .line 30
    :cond_2
    const/16 v1, 0x41

    .line 31
    .line 32
    if-ne v1, p1, :cond_3

    .line 33
    .line 34
    check-cast p2, Ljava/lang/String;

    .line 35
    .line 36
    invoke-virtual {p0, p2}, Lq8/g1;->q0(Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    return v0

    .line 40
    :cond_3
    const/16 v1, 0x16c

    .line 41
    .line 42
    if-ne v1, p1, :cond_4

    .line 43
    .line 44
    check-cast p2, Ljava/lang/Boolean;

    .line 45
    .line 46
    invoke-virtual {p0, p2}, Lq8/g1;->t0(Ljava/lang/Boolean;)V

    .line 47
    .line 48
    .line 49
    return v0

    .line 50
    :cond_4
    const/16 v1, 0x5f

    .line 51
    .line 52
    if-ne v1, p1, :cond_5

    .line 53
    .line 54
    check-cast p2, Lcom/apple/android/music/common/R0;

    .line 55
    .line 56
    invoke-virtual {p0, p2}, Lq8/g1;->r0(Lcom/apple/android/music/common/R0;)V

    .line 57
    .line 58
    .line 59
    return v0

    .line 60
    :cond_5
    const/16 v1, 0xd3

    .line 61
    .line 62
    if-ne v1, p1, :cond_6

    .line 63
    .line 64
    check-cast p2, Ljava/lang/Boolean;

    .line 65
    .line 66
    invoke-virtual {p0, p2}, Lq8/g1;->s0(Ljava/lang/Boolean;)V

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
    .locals 27

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v2, v1, Lq8/g1;->h0:J

    .line 5
    .line 6
    const-wide/16 v4, 0x0

    .line 7
    .line 8
    iput-wide v4, v1, Lq8/g1;->h0:J

    .line 9
    .line 10
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    iget-object v0, v1, Lq8/f1;->c0:Ljava/lang/String;

    .line 12
    .line 13
    iget-object v6, v1, Lq8/f1;->Z:Landroid/graphics/drawable/Drawable;

    .line 14
    .line 15
    iget-object v7, v1, Lq8/f1;->a0:Ljava/lang/String;

    .line 16
    .line 17
    iget-object v8, v1, Lq8/f1;->b0:Ljava/lang/Boolean;

    .line 18
    .line 19
    iget-object v9, v1, Lq8/f1;->d0:Ljava/lang/Boolean;

    .line 20
    .line 21
    const-wide/16 v10, 0x88

    .line 22
    .line 23
    and-long v12, v2, v10

    .line 24
    .line 25
    cmp-long v12, v12, v4

    .line 26
    .line 27
    if-eqz v12, :cond_0

    .line 28
    .line 29
    iget-object v13, v1, Lq8/f1;->X:Landroid/widget/LinearLayout;

    .line 30
    .line 31
    invoke-static {v13, v7}, Lq8/G0;->k(Landroid/view/View;Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    if-eqz v12, :cond_0

    .line 35
    .line 36
    const-wide/32 v12, 0x10000

    .line 37
    .line 38
    .line 39
    or-long/2addr v2, v12

    .line 40
    :cond_0
    const-wide/16 v12, 0x90

    .line 41
    .line 42
    and-long v14, v2, v12

    .line 43
    .line 44
    cmp-long v14, v14, v4

    .line 45
    .line 46
    const/4 v15, 0x0

    .line 47
    if-eqz v14, :cond_3

    .line 48
    .line 49
    invoke-static {v8}, Landroidx/databinding/ViewDataBinding;->f0(Ljava/lang/Boolean;)Z

    .line 50
    .line 51
    .line 52
    move-result v8

    .line 53
    if-eqz v14, :cond_2

    .line 54
    .line 55
    if-eqz v8, :cond_1

    .line 56
    .line 57
    const-wide/32 v16, 0x80000

    .line 58
    .line 59
    .line 60
    :goto_0
    or-long v2, v2, v16

    .line 61
    .line 62
    goto :goto_1

    .line 63
    :cond_1
    const-wide/32 v16, 0x40000

    .line 64
    .line 65
    .line 66
    goto :goto_0

    .line 67
    :cond_2
    :goto_1
    if-eqz v8, :cond_3

    .line 68
    .line 69
    iget-object v8, v1, Lq8/g1;->f0:Landroid/widget/ImageView;

    .line 70
    .line 71
    invoke-virtual {v8}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 72
    .line 73
    .line 74
    move-result-object v8

    .line 75
    const v14, 0x7f0b0083

    .line 76
    .line 77
    .line 78
    invoke-virtual {v8, v14}, Landroid/content/res/Resources;->getInteger(I)I

    .line 79
    .line 80
    .line 81
    move-result v8

    .line 82
    goto :goto_2

    .line 83
    :cond_3
    move v8, v15

    .line 84
    :goto_2
    const-wide/16 v16, 0xc0

    .line 85
    .line 86
    and-long v18, v2, v16

    .line 87
    .line 88
    cmp-long v14, v18, v4

    .line 89
    .line 90
    const-wide/32 v18, 0x8800

    .line 91
    .line 92
    .line 93
    if-eqz v14, :cond_6

    .line 94
    .line 95
    if-eqz v9, :cond_4

    .line 96
    .line 97
    const/16 v20, 0x1

    .line 98
    .line 99
    goto :goto_3

    .line 100
    :cond_4
    move/from16 v20, v15

    .line 101
    .line 102
    :goto_3
    if-eqz v14, :cond_7

    .line 103
    .line 104
    if-eqz v20, :cond_5

    .line 105
    .line 106
    or-long v2, v2, v18

    .line 107
    .line 108
    goto :goto_4

    .line 109
    :cond_5
    const-wide/16 v21, 0x4400

    .line 110
    .line 111
    or-long v2, v2, v21

    .line 112
    .line 113
    goto :goto_4

    .line 114
    :cond_6
    move/from16 v20, v15

    .line 115
    .line 116
    :cond_7
    :goto_4
    and-long v18, v2, v18

    .line 117
    .line 118
    cmp-long v14, v18, v4

    .line 119
    .line 120
    const/16 v18, 0x0

    .line 121
    .line 122
    if-eqz v14, :cond_10

    .line 123
    .line 124
    invoke-static {v9}, Landroidx/databinding/ViewDataBinding;->f0(Ljava/lang/Boolean;)Z

    .line 125
    .line 126
    .line 127
    move-result v9

    .line 128
    const-wide/32 v21, 0x8000

    .line 129
    .line 130
    .line 131
    and-long v23, v2, v21

    .line 132
    .line 133
    cmp-long v14, v23, v4

    .line 134
    .line 135
    if-eqz v14, :cond_9

    .line 136
    .line 137
    if-eqz v9, :cond_8

    .line 138
    .line 139
    const-wide/16 v23, 0x200

    .line 140
    .line 141
    :goto_5
    or-long v2, v2, v23

    .line 142
    .line 143
    goto :goto_6

    .line 144
    :cond_8
    const-wide/16 v23, 0x100

    .line 145
    .line 146
    goto :goto_5

    .line 147
    :cond_9
    :goto_6
    const-wide/16 v23, 0x800

    .line 148
    .line 149
    and-long v25, v2, v23

    .line 150
    .line 151
    cmp-long v14, v25, v4

    .line 152
    .line 153
    if-eqz v14, :cond_b

    .line 154
    .line 155
    if-eqz v9, :cond_a

    .line 156
    .line 157
    const-wide/16 v25, 0x2000

    .line 158
    .line 159
    :goto_7
    or-long v2, v2, v25

    .line 160
    .line 161
    goto :goto_8

    .line 162
    :cond_a
    const-wide/16 v25, 0x1000

    .line 163
    .line 164
    goto :goto_7

    .line 165
    :cond_b
    :goto_8
    and-long v21, v2, v21

    .line 166
    .line 167
    cmp-long v14, v21, v4

    .line 168
    .line 169
    if-eqz v14, :cond_d

    .line 170
    .line 171
    if-eqz v9, :cond_c

    .line 172
    .line 173
    iget-object v14, v1, Lq8/f1;->X:Landroid/widget/LinearLayout;

    .line 174
    .line 175
    invoke-virtual {v14}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 176
    .line 177
    .line 178
    move-result-object v14

    .line 179
    move-wide/from16 v21, v4

    .line 180
    .line 181
    const v4, 0x7f0803ac

    .line 182
    .line 183
    .line 184
    invoke-static {v14, v4}, LBj/a;->f(Landroid/content/Context;I)Landroid/graphics/drawable/Drawable;

    .line 185
    .line 186
    .line 187
    move-result-object v4

    .line 188
    goto :goto_9

    .line 189
    :cond_c
    move-wide/from16 v21, v4

    .line 190
    .line 191
    iget-object v4, v1, Lq8/f1;->X:Landroid/widget/LinearLayout;

    .line 192
    .line 193
    invoke-virtual {v4}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 194
    .line 195
    .line 196
    move-result-object v4

    .line 197
    const v5, 0x7f0803ab

    .line 198
    .line 199
    .line 200
    invoke-static {v4, v5}, LBj/a;->f(Landroid/content/Context;I)Landroid/graphics/drawable/Drawable;

    .line 201
    .line 202
    .line 203
    move-result-object v4

    .line 204
    goto :goto_9

    .line 205
    :cond_d
    move-wide/from16 v21, v4

    .line 206
    .line 207
    move-object/from16 v4, v18

    .line 208
    .line 209
    :goto_9
    and-long v23, v2, v23

    .line 210
    .line 211
    cmp-long v5, v23, v21

    .line 212
    .line 213
    if-eqz v5, :cond_f

    .line 214
    .line 215
    iget-object v5, v1, Lq8/f1;->Y:Lcom/apple/android/music/common/views/CustomTextView;

    .line 216
    .line 217
    if-eqz v9, :cond_e

    .line 218
    .line 219
    const v9, 0x7f060059

    .line 220
    .line 221
    .line 222
    :goto_a
    invoke-static {v5, v9}, Landroidx/databinding/ViewDataBinding;->p(Landroid/view/View;I)I

    .line 223
    .line 224
    .line 225
    move-result v5

    .line 226
    goto :goto_b

    .line 227
    :cond_e
    const v9, 0x7f06005a

    .line 228
    .line 229
    .line 230
    goto :goto_a

    .line 231
    :cond_f
    move v5, v15

    .line 232
    goto :goto_b

    .line 233
    :cond_10
    move-wide/from16 v21, v4

    .line 234
    .line 235
    move v5, v15

    .line 236
    move-object/from16 v4, v18

    .line 237
    .line 238
    :goto_b
    and-long v16, v2, v16

    .line 239
    .line 240
    cmp-long v9, v16, v21

    .line 241
    .line 242
    if-eqz v9, :cond_13

    .line 243
    .line 244
    if-eqz v20, :cond_11

    .line 245
    .line 246
    goto :goto_c

    .line 247
    :cond_11
    iget-object v5, v1, Lq8/f1;->Y:Lcom/apple/android/music/common/views/CustomTextView;

    .line 248
    .line 249
    const v14, 0x7f060058

    .line 250
    .line 251
    .line 252
    invoke-static {v5, v14}, Landroidx/databinding/ViewDataBinding;->p(Landroid/view/View;I)I

    .line 253
    .line 254
    .line 255
    move-result v5

    .line 256
    :goto_c
    if-eqz v20, :cond_12

    .line 257
    .line 258
    :goto_d
    move-object/from16 v18, v4

    .line 259
    .line 260
    goto :goto_e

    .line 261
    :cond_12
    iget-object v4, v1, Lq8/f1;->X:Landroid/widget/LinearLayout;

    .line 262
    .line 263
    invoke-virtual {v4}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 264
    .line 265
    .line 266
    move-result-object v4

    .line 267
    const v14, 0x7f0803aa

    .line 268
    .line 269
    .line 270
    invoke-static {v4, v14}, LBj/a;->f(Landroid/content/Context;I)Landroid/graphics/drawable/Drawable;

    .line 271
    .line 272
    .line 273
    move-result-object v4

    .line 274
    goto :goto_d

    .line 275
    :goto_e
    move-object/from16 v4, v18

    .line 276
    .line 277
    goto :goto_f

    .line 278
    :cond_13
    move v5, v15

    .line 279
    goto :goto_e

    .line 280
    :goto_f
    if-eqz v9, :cond_14

    .line 281
    .line 282
    iget-object v9, v1, Lq8/f1;->X:Landroid/widget/LinearLayout;

    .line 283
    .line 284
    invoke-virtual {v9, v4}, Landroid/view/View;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 285
    .line 286
    .line 287
    iget-object v4, v1, Lq8/f1;->Y:Lcom/apple/android/music/common/views/CustomTextView;

    .line 288
    .line 289
    invoke-virtual {v4, v5}, Landroid/widget/TextView;->setTextColor(I)V

    .line 290
    .line 291
    .line 292
    :cond_14
    const-wide/16 v4, 0x81

    .line 293
    .line 294
    and-long/2addr v4, v2

    .line 295
    cmp-long v4, v4, v21

    .line 296
    .line 297
    if-eqz v4, :cond_15

    .line 298
    .line 299
    sget v4, Landroidx/databinding/ViewDataBinding;->L:I

    .line 300
    .line 301
    const/4 v5, 0x4

    .line 302
    if-lt v4, v5, :cond_15

    .line 303
    .line 304
    iget-object v4, v1, Lq8/f1;->X:Landroid/widget/LinearLayout;

    .line 305
    .line 306
    invoke-virtual {v4, v0}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 307
    .line 308
    .line 309
    :cond_15
    const-wide/16 v4, 0x80

    .line 310
    .line 311
    and-long/2addr v4, v2

    .line 312
    cmp-long v0, v4, v21

    .line 313
    .line 314
    if-eqz v0, :cond_16

    .line 315
    .line 316
    iget-object v0, v1, Lq8/f1;->X:Landroid/widget/LinearLayout;

    .line 317
    .line 318
    iget-object v4, v1, Lq8/g1;->g0:LU8/b;

    .line 319
    .line 320
    invoke-virtual {v0, v4}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 321
    .line 322
    .line 323
    :cond_16
    and-long v4, v2, v10

    .line 324
    .line 325
    cmp-long v0, v4, v21

    .line 326
    .line 327
    if-eqz v0, :cond_17

    .line 328
    .line 329
    iget-object v0, v1, Lq8/f1;->Y:Lcom/apple/android/music/common/views/CustomTextView;

    .line 330
    .line 331
    invoke-static {v0, v7}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 332
    .line 333
    .line 334
    iget-object v0, v1, Lq8/f1;->Y:Lcom/apple/android/music/common/views/CustomTextView;

    .line 335
    .line 336
    invoke-virtual {v0, v15}, Landroid/view/View;->setVisibility(I)V

    .line 337
    .line 338
    .line 339
    :cond_17
    const-wide/16 v4, 0x82

    .line 340
    .line 341
    and-long/2addr v4, v2

    .line 342
    cmp-long v0, v4, v21

    .line 343
    .line 344
    if-eqz v0, :cond_18

    .line 345
    .line 346
    iget-object v0, v1, Lq8/g1;->f0:Landroid/widget/ImageView;

    .line 347
    .line 348
    invoke-virtual {v0, v6}, Landroid/widget/ImageView;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 349
    .line 350
    .line 351
    :cond_18
    and-long/2addr v2, v12

    .line 352
    cmp-long v0, v2, v21

    .line 353
    .line 354
    if-eqz v0, :cond_19

    .line 355
    .line 356
    iget-object v0, v1, Lq8/g1;->f0:Landroid/widget/ImageView;

    .line 357
    .line 358
    sget-object v1, Lq8/G0;->a:Ljava/text/DateFormat;

    .line 359
    .line 360
    if-eqz v0, :cond_19

    .line 361
    .line 362
    int-to-float v1, v8

    .line 363
    invoke-virtual {v0, v1}, Landroid/view/View;->setRotationY(F)V

    .line 364
    .line 365
    .line 366
    :cond_19
    return-void

    .line 367
    :catchall_0
    move-exception v0

    .line 368
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 369
    throw v0
.end method

.method public final o0(Ljava/lang/String;)V
    .locals 4

    .line 1
    iput-object p1, p0, Lq8/f1;->c0:Ljava/lang/String;

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/g1;->h0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x1

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/g1;->h0:J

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

.method public final p0(Landroid/graphics/drawable/Drawable;)V
    .locals 4

    .line 1
    iput-object p1, p0, Lq8/f1;->Z:Landroid/graphics/drawable/Drawable;

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/g1;->h0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x2

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/g1;->h0:J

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

.method public final q0(Ljava/lang/String;)V
    .locals 4

    .line 1
    iput-object p1, p0, Lq8/f1;->a0:Ljava/lang/String;

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/g1;->h0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x8

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/g1;->h0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    const/16 p1, 0x41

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

.method public final r0(Lcom/apple/android/music/common/R0;)V
    .locals 4

    .line 1
    iput-object p1, p0, Lq8/f1;->e0:Lcom/apple/android/music/common/R0;

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/g1;->h0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x20

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/g1;->h0:J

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

.method public final s0(Ljava/lang/Boolean;)V
    .locals 4

    .line 1
    iput-object p1, p0, Lq8/f1;->d0:Ljava/lang/Boolean;

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/g1;->h0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x40

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/g1;->h0:J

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

.method public final t0(Ljava/lang/Boolean;)V
    .locals 4

    .line 1
    iput-object p1, p0, Lq8/f1;->b0:Ljava/lang/Boolean;

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/g1;->h0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x10

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/g1;->h0:J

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
    iget-wide v0, p0, Lq8/g1;->h0:J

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
    iput-wide v0, p0, Lq8/g1;->h0:J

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
