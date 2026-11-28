.class public final Lq8/o8;
.super Lq8/n8;
.source "MusicApp"


# instance fields
.field public final g0:Landroid/widget/ImageView;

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
    invoke-direct {p0, p1, p2, v2, v3}, Lq8/n8;-><init>(Landroidx/databinding/f;Landroid/view/View;Landroid/widget/LinearLayout;Lcom/apple/android/music/common/views/CustomTextView;)V

    .line 18
    .line 19
    .line 20
    const-wide/16 v2, -0x1

    .line 21
    .line 22
    iput-wide v2, p0, Lq8/o8;->h0:J

    .line 23
    .line 24
    iget-object p1, p0, Lq8/n8;->X:Landroid/widget/LinearLayout;

    .line 25
    .line 26
    invoke-virtual {p1, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 27
    .line 28
    .line 29
    iget-object p1, p0, Lq8/n8;->Y:Lcom/apple/android/music/common/views/CustomTextView;

    .line 30
    .line 31
    invoke-virtual {p1, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 32
    .line 33
    .line 34
    const/4 p1, 0x1

    .line 35
    aget-object p1, v0, p1

    .line 36
    .line 37
    check-cast p1, Landroid/widget/ImageView;

    .line 38
    .line 39
    iput-object p1, p0, Lq8/o8;->g0:Landroid/widget/ImageView;

    .line 40
    .line 41
    invoke-virtual {p1, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 42
    .line 43
    .line 44
    const p1, 0x7f0a02dc

    .line 45
    .line 46
    .line 47
    invoke-virtual {p2, p1, p0}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 48
    .line 49
    .line 50
    invoke-virtual {p0}, Lq8/o8;->x()V

    .line 51
    .line 52
    .line 53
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
    .locals 3

    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne v0, p1, :cond_0

    .line 3
    .line 4
    check-cast p2, Ljava/lang/String;

    .line 5
    .line 6
    iput-object p2, p0, Lq8/n8;->c0:Ljava/lang/String;

    .line 7
    .line 8
    monitor-enter p0

    .line 9
    :try_start_0
    iget-wide p1, p0, Lq8/o8;->h0:J

    .line 10
    .line 11
    const-wide/16 v1, 0x1

    .line 12
    .line 13
    or-long/2addr p1, v1

    .line 14
    iput-wide p1, p0, Lq8/o8;->h0:J

    .line 15
    .line 16
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 17
    invoke-virtual {p0, v0}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 21
    .line 22
    .line 23
    return v0

    .line 24
    :catchall_0
    move-exception p1

    .line 25
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 26
    throw p1

    .line 27
    :cond_0
    const/16 v1, 0xd4

    .line 28
    .line 29
    if-ne v1, p1, :cond_1

    .line 30
    .line 31
    check-cast p2, Ljava/lang/Boolean;

    .line 32
    .line 33
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 34
    .line 35
    .line 36
    move-result p1

    .line 37
    invoke-virtual {p0, p1}, Lq8/o8;->q0(Z)V

    .line 38
    .line 39
    .line 40
    return v0

    .line 41
    :cond_1
    const/16 v1, 0x3a

    .line 42
    .line 43
    if-ne v1, p1, :cond_2

    .line 44
    .line 45
    check-cast p2, Landroid/graphics/drawable/Drawable;

    .line 46
    .line 47
    invoke-virtual {p0, p2}, Lq8/o8;->o0(Landroid/graphics/drawable/Drawable;)V

    .line 48
    .line 49
    .line 50
    return v0

    .line 51
    :cond_2
    const/16 v1, 0xe7

    .line 52
    .line 53
    if-ne v1, p1, :cond_3

    .line 54
    .line 55
    check-cast p2, Ljava/lang/Boolean;

    .line 56
    .line 57
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 58
    .line 59
    .line 60
    move-result p1

    .line 61
    invoke-virtual {p0, p1}, Lq8/o8;->r0(Z)V

    .line 62
    .line 63
    .line 64
    return v0

    .line 65
    :cond_3
    const/16 v1, 0x41

    .line 66
    .line 67
    if-ne v1, p1, :cond_4

    .line 68
    .line 69
    check-cast p2, Ljava/lang/String;

    .line 70
    .line 71
    invoke-virtual {p0, p2}, Lq8/o8;->p0(Ljava/lang/String;)V

    .line 72
    .line 73
    .line 74
    return v0

    .line 75
    :cond_4
    const/16 v1, 0x16c

    .line 76
    .line 77
    if-ne v1, p1, :cond_5

    .line 78
    .line 79
    check-cast p2, Ljava/lang/Boolean;

    .line 80
    .line 81
    invoke-virtual {p0, p2}, Lq8/o8;->s0(Ljava/lang/Boolean;)V

    .line 82
    .line 83
    .line 84
    return v0

    .line 85
    :cond_5
    const/16 v1, 0x5f

    .line 86
    .line 87
    if-ne v1, p1, :cond_6

    .line 88
    .line 89
    check-cast p2, Lcom/apple/android/music/common/R0;

    .line 90
    .line 91
    iput-object p2, p0, Lq8/n8;->e0:Lcom/apple/android/music/common/R0;

    .line 92
    .line 93
    return v0

    .line 94
    :cond_6
    const/4 p0, 0x0

    .line 95
    return p0
.end method

.method public final l()V
    .locals 26

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v2, v1, Lq8/o8;->h0:J

    .line 5
    .line 6
    const-wide/16 v4, 0x0

    .line 7
    .line 8
    iput-wide v4, v1, Lq8/o8;->h0:J

    .line 9
    .line 10
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    iget-object v0, v1, Lq8/n8;->c0:Ljava/lang/String;

    .line 12
    .line 13
    iget-boolean v6, v1, Lq8/n8;->d0:Z

    .line 14
    .line 15
    iget-object v7, v1, Lq8/n8;->Z:Landroid/graphics/drawable/Drawable;

    .line 16
    .line 17
    iget-boolean v8, v1, Lq8/n8;->f0:Z

    .line 18
    .line 19
    iget-object v9, v1, Lq8/n8;->a0:Ljava/lang/String;

    .line 20
    .line 21
    iget-object v10, v1, Lq8/n8;->b0:Ljava/lang/Boolean;

    .line 22
    .line 23
    const-wide/16 v11, 0x8a

    .line 24
    .line 25
    and-long v13, v2, v11

    .line 26
    .line 27
    cmp-long v13, v13, v4

    .line 28
    .line 29
    const-wide/32 v14, 0x82000

    .line 30
    .line 31
    .line 32
    if-eqz v13, :cond_1

    .line 33
    .line 34
    if-eqz v13, :cond_1

    .line 35
    .line 36
    if-eqz v8, :cond_0

    .line 37
    .line 38
    or-long/2addr v2, v14

    .line 39
    goto :goto_0

    .line 40
    :cond_0
    const-wide/32 v16, 0x41000

    .line 41
    .line 42
    .line 43
    or-long v2, v2, v16

    .line 44
    .line 45
    :cond_1
    :goto_0
    const-wide/16 v16, 0x90

    .line 46
    .line 47
    and-long v18, v2, v16

    .line 48
    .line 49
    cmp-long v13, v18, v4

    .line 50
    .line 51
    move-wide/from16 v18, v4

    .line 52
    .line 53
    if-eqz v13, :cond_2

    .line 54
    .line 55
    iget-object v4, v1, Lq8/n8;->X:Landroid/widget/LinearLayout;

    .line 56
    .line 57
    invoke-static {v4, v9}, Lq8/G0;->k(Landroid/view/View;Ljava/lang/String;)V

    .line 58
    .line 59
    .line 60
    if-eqz v13, :cond_2

    .line 61
    .line 62
    const-wide/16 v4, 0x4000

    .line 63
    .line 64
    or-long/2addr v2, v4

    .line 65
    :cond_2
    const-wide/16 v4, 0xa0

    .line 66
    .line 67
    and-long v20, v2, v4

    .line 68
    .line 69
    cmp-long v13, v20, v18

    .line 70
    .line 71
    move-wide/from16 v20, v4

    .line 72
    .line 73
    const/4 v4, 0x0

    .line 74
    if-eqz v13, :cond_5

    .line 75
    .line 76
    invoke-static {v10}, Landroidx/databinding/ViewDataBinding;->f0(Ljava/lang/Boolean;)Z

    .line 77
    .line 78
    .line 79
    move-result v5

    .line 80
    if-eqz v13, :cond_4

    .line 81
    .line 82
    if-eqz v5, :cond_3

    .line 83
    .line 84
    const-wide/32 v22, 0x20000

    .line 85
    .line 86
    .line 87
    :goto_1
    or-long v2, v2, v22

    .line 88
    .line 89
    goto :goto_2

    .line 90
    :cond_3
    const-wide/32 v22, 0x10000

    .line 91
    .line 92
    .line 93
    goto :goto_1

    .line 94
    :cond_4
    :goto_2
    if-eqz v5, :cond_5

    .line 95
    .line 96
    iget-object v5, v1, Lq8/o8;->g0:Landroid/widget/ImageView;

    .line 97
    .line 98
    invoke-virtual {v5}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 99
    .line 100
    .line 101
    move-result-object v5

    .line 102
    const v10, 0x7f0b0083

    .line 103
    .line 104
    .line 105
    invoke-virtual {v5, v10}, Landroid/content/res/Resources;->getInteger(I)I

    .line 106
    .line 107
    .line 108
    move-result v5

    .line 109
    goto :goto_3

    .line 110
    :cond_5
    move v5, v4

    .line 111
    :goto_3
    and-long v13, v2, v14

    .line 112
    .line 113
    cmp-long v10, v13, v18

    .line 114
    .line 115
    const/4 v13, 0x0

    .line 116
    if-eqz v10, :cond_e

    .line 117
    .line 118
    const-wide/16 v14, 0x2000

    .line 119
    .line 120
    and-long v22, v2, v14

    .line 121
    .line 122
    cmp-long v10, v22, v18

    .line 123
    .line 124
    if-eqz v10, :cond_7

    .line 125
    .line 126
    if-eqz v6, :cond_6

    .line 127
    .line 128
    const-wide/16 v22, 0x200

    .line 129
    .line 130
    :goto_4
    or-long v2, v2, v22

    .line 131
    .line 132
    goto :goto_5

    .line 133
    :cond_6
    const-wide/16 v22, 0x100

    .line 134
    .line 135
    goto :goto_4

    .line 136
    :cond_7
    :goto_5
    const-wide/32 v22, 0x80000

    .line 137
    .line 138
    .line 139
    and-long v24, v2, v22

    .line 140
    .line 141
    cmp-long v10, v24, v18

    .line 142
    .line 143
    if-eqz v10, :cond_9

    .line 144
    .line 145
    if-eqz v6, :cond_8

    .line 146
    .line 147
    const-wide/16 v24, 0x800

    .line 148
    .line 149
    :goto_6
    or-long v2, v2, v24

    .line 150
    .line 151
    goto :goto_7

    .line 152
    :cond_8
    const-wide/16 v24, 0x400

    .line 153
    .line 154
    goto :goto_6

    .line 155
    :cond_9
    :goto_7
    and-long/2addr v14, v2

    .line 156
    cmp-long v10, v14, v18

    .line 157
    .line 158
    if-eqz v10, :cond_b

    .line 159
    .line 160
    iget-object v10, v1, Lq8/n8;->X:Landroid/widget/LinearLayout;

    .line 161
    .line 162
    invoke-virtual {v10}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 163
    .line 164
    .line 165
    move-result-object v10

    .line 166
    if-eqz v6, :cond_a

    .line 167
    .line 168
    const v14, 0x7f0803ac

    .line 169
    .line 170
    .line 171
    :goto_8
    invoke-static {v10, v14}, LBj/a;->f(Landroid/content/Context;I)Landroid/graphics/drawable/Drawable;

    .line 172
    .line 173
    .line 174
    move-result-object v10

    .line 175
    goto :goto_9

    .line 176
    :cond_a
    const v14, 0x7f0803ab

    .line 177
    .line 178
    .line 179
    goto :goto_8

    .line 180
    :cond_b
    move-object v10, v13

    .line 181
    :goto_9
    and-long v14, v2, v22

    .line 182
    .line 183
    cmp-long v14, v14, v18

    .line 184
    .line 185
    if-eqz v14, :cond_d

    .line 186
    .line 187
    if-eqz v6, :cond_c

    .line 188
    .line 189
    iget-object v6, v1, Lq8/n8;->Y:Lcom/apple/android/music/common/views/CustomTextView;

    .line 190
    .line 191
    const v14, 0x7f060059

    .line 192
    .line 193
    .line 194
    :goto_a
    invoke-static {v6, v14}, Landroidx/databinding/ViewDataBinding;->p(Landroid/view/View;I)I

    .line 195
    .line 196
    .line 197
    move-result v6

    .line 198
    goto :goto_b

    .line 199
    :cond_c
    iget-object v6, v1, Lq8/n8;->Y:Lcom/apple/android/music/common/views/CustomTextView;

    .line 200
    .line 201
    const v14, 0x7f06005a

    .line 202
    .line 203
    .line 204
    goto :goto_a

    .line 205
    :cond_d
    move v6, v4

    .line 206
    goto :goto_b

    .line 207
    :cond_e
    move v6, v4

    .line 208
    move-object v10, v13

    .line 209
    :goto_b
    and-long/2addr v11, v2

    .line 210
    cmp-long v11, v11, v18

    .line 211
    .line 212
    if-eqz v11, :cond_11

    .line 213
    .line 214
    if-eqz v8, :cond_f

    .line 215
    .line 216
    :goto_c
    move-object v13, v10

    .line 217
    goto :goto_d

    .line 218
    :cond_f
    iget-object v10, v1, Lq8/n8;->X:Landroid/widget/LinearLayout;

    .line 219
    .line 220
    invoke-virtual {v10}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 221
    .line 222
    .line 223
    move-result-object v10

    .line 224
    const v12, 0x7f0803aa

    .line 225
    .line 226
    .line 227
    invoke-static {v10, v12}, LBj/a;->f(Landroid/content/Context;I)Landroid/graphics/drawable/Drawable;

    .line 228
    .line 229
    .line 230
    move-result-object v10

    .line 231
    goto :goto_c

    .line 232
    :goto_d
    if-eqz v8, :cond_10

    .line 233
    .line 234
    goto :goto_e

    .line 235
    :cond_10
    iget-object v6, v1, Lq8/n8;->Y:Lcom/apple/android/music/common/views/CustomTextView;

    .line 236
    .line 237
    const v8, 0x7f060058

    .line 238
    .line 239
    .line 240
    invoke-static {v6, v8}, Landroidx/databinding/ViewDataBinding;->p(Landroid/view/View;I)I

    .line 241
    .line 242
    .line 243
    move-result v6

    .line 244
    goto :goto_e

    .line 245
    :cond_11
    move v6, v4

    .line 246
    :goto_e
    if-eqz v11, :cond_12

    .line 247
    .line 248
    iget-object v8, v1, Lq8/n8;->X:Landroid/widget/LinearLayout;

    .line 249
    .line 250
    invoke-virtual {v8, v13}, Landroid/view/View;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 251
    .line 252
    .line 253
    iget-object v8, v1, Lq8/n8;->Y:Lcom/apple/android/music/common/views/CustomTextView;

    .line 254
    .line 255
    invoke-virtual {v8, v6}, Landroid/widget/TextView;->setTextColor(I)V

    .line 256
    .line 257
    .line 258
    :cond_12
    and-long v10, v2, v16

    .line 259
    .line 260
    cmp-long v6, v10, v18

    .line 261
    .line 262
    if-eqz v6, :cond_13

    .line 263
    .line 264
    iget-object v6, v1, Lq8/n8;->Y:Lcom/apple/android/music/common/views/CustomTextView;

    .line 265
    .line 266
    invoke-static {v6, v9}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 267
    .line 268
    .line 269
    iget-object v6, v1, Lq8/n8;->Y:Lcom/apple/android/music/common/views/CustomTextView;

    .line 270
    .line 271
    invoke-virtual {v6, v4}, Landroid/view/View;->setVisibility(I)V

    .line 272
    .line 273
    .line 274
    :cond_13
    const-wide/16 v8, 0x81

    .line 275
    .line 276
    and-long/2addr v8, v2

    .line 277
    cmp-long v4, v8, v18

    .line 278
    .line 279
    if-eqz v4, :cond_14

    .line 280
    .line 281
    sget v4, Landroidx/databinding/ViewDataBinding;->L:I

    .line 282
    .line 283
    const/4 v6, 0x4

    .line 284
    if-lt v4, v6, :cond_14

    .line 285
    .line 286
    iget-object v4, v1, Lq8/n8;->Y:Lcom/apple/android/music/common/views/CustomTextView;

    .line 287
    .line 288
    invoke-virtual {v4, v0}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 289
    .line 290
    .line 291
    :cond_14
    const-wide/16 v8, 0x84

    .line 292
    .line 293
    and-long/2addr v8, v2

    .line 294
    cmp-long v0, v8, v18

    .line 295
    .line 296
    if-eqz v0, :cond_15

    .line 297
    .line 298
    iget-object v0, v1, Lq8/o8;->g0:Landroid/widget/ImageView;

    .line 299
    .line 300
    invoke-virtual {v0, v7}, Landroid/widget/ImageView;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 301
    .line 302
    .line 303
    :cond_15
    and-long v2, v2, v20

    .line 304
    .line 305
    cmp-long v0, v2, v18

    .line 306
    .line 307
    if-eqz v0, :cond_16

    .line 308
    .line 309
    iget-object v0, v1, Lq8/o8;->g0:Landroid/widget/ImageView;

    .line 310
    .line 311
    sget-object v1, Lq8/G0;->a:Ljava/text/DateFormat;

    .line 312
    .line 313
    if-eqz v0, :cond_16

    .line 314
    .line 315
    int-to-float v1, v5

    .line 316
    invoke-virtual {v0, v1}, Landroid/view/View;->setRotationY(F)V

    .line 317
    .line 318
    .line 319
    :cond_16
    return-void

    .line 320
    :catchall_0
    move-exception v0

    .line 321
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 322
    throw v0
.end method

.method public final o0(Landroid/graphics/drawable/Drawable;)V
    .locals 4

    .line 1
    iput-object p1, p0, Lq8/n8;->Z:Landroid/graphics/drawable/Drawable;

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/o8;->h0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x4

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/o8;->h0:J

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

.method public final p0(Ljava/lang/String;)V
    .locals 4

    .line 1
    iput-object p1, p0, Lq8/n8;->a0:Ljava/lang/String;

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/o8;->h0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x10

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/o8;->h0:J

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

.method public final q0(Z)V
    .locals 4

    .line 1
    iput-boolean p1, p0, Lq8/n8;->d0:Z

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/o8;->h0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x2

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/o8;->h0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    const/16 p1, 0xd4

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

.method public final r0(Z)V
    .locals 4

    .line 1
    iput-boolean p1, p0, Lq8/n8;->f0:Z

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/o8;->h0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x8

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/o8;->h0:J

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

.method public final s0(Ljava/lang/Boolean;)V
    .locals 4

    .line 1
    iput-object p1, p0, Lq8/n8;->b0:Ljava/lang/Boolean;

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/o8;->h0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x20

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/o8;->h0:J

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
    iget-wide v0, p0, Lq8/o8;->h0:J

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
    iput-wide v0, p0, Lq8/o8;->h0:J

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
