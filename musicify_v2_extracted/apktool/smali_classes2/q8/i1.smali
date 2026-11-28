.class public final Lq8/i1;
.super Lq8/h1;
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
    check-cast v2, Lcom/apple/android/music/common/views/KnockoutButton;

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
    invoke-direct {p0, p1, p2, v2, v3}, Lq8/h1;-><init>(Landroidx/databinding/f;Landroid/view/View;Lcom/apple/android/music/common/views/KnockoutButton;Lcom/apple/android/music/common/views/CustomTextView;)V

    .line 18
    .line 19
    .line 20
    const-wide/16 v2, -0x1

    .line 21
    .line 22
    iput-wide v2, p0, Lq8/i1;->h0:J

    .line 23
    .line 24
    iget-object p1, p0, Lq8/h1;->X:Lcom/apple/android/music/common/views/KnockoutButton;

    .line 25
    .line 26
    invoke-virtual {p1, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 27
    .line 28
    .line 29
    iget-object p1, p0, Lq8/h1;->Y:Lcom/apple/android/music/common/views/CustomTextView;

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
    iput-object v0, p0, Lq8/i1;->f0:Landroid/widget/ImageView;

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
    iput-object p2, p0, Lq8/i1;->g0:LU8/b;

    .line 56
    .line 57
    invoke-virtual {p0}, Lq8/i1;->x()V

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
    iget-object p0, p0, Lq8/h1;->e0:Lcom/apple/android/music/common/R0;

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
    invoke-virtual {p0, p2}, Lq8/i1;->o0(Ljava/lang/String;)V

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
    invoke-virtual {p0, p2}, Lq8/i1;->p0(Landroid/graphics/drawable/Drawable;)V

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
    invoke-virtual {p0, p2}, Lq8/i1;->q0(Ljava/lang/String;)V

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
    invoke-virtual {p0, p2}, Lq8/i1;->t0(Ljava/lang/Boolean;)V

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
    invoke-virtual {p0, p2}, Lq8/i1;->r0(Lcom/apple/android/music/common/R0;)V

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
    invoke-virtual {p0, p2}, Lq8/i1;->s0(Ljava/lang/Boolean;)V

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
    .locals 23

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v2, v1, Lq8/i1;->h0:J

    .line 5
    .line 6
    const-wide/16 v4, 0x0

    .line 7
    .line 8
    iput-wide v4, v1, Lq8/i1;->h0:J

    .line 9
    .line 10
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    iget-object v0, v1, Lq8/h1;->c0:Ljava/lang/String;

    .line 12
    .line 13
    iget-object v6, v1, Lq8/h1;->Z:Landroid/graphics/drawable/Drawable;

    .line 14
    .line 15
    iget-object v7, v1, Lq8/h1;->a0:Ljava/lang/String;

    .line 16
    .line 17
    iget-object v8, v1, Lq8/h1;->b0:Ljava/lang/Boolean;

    .line 18
    .line 19
    iget-object v9, v1, Lq8/h1;->d0:Ljava/lang/Boolean;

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
    iget-object v13, v1, Lq8/h1;->X:Lcom/apple/android/music/common/views/KnockoutButton;

    .line 30
    .line 31
    invoke-static {v13, v7}, Lq8/G0;->k(Landroid/view/View;Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    if-eqz v12, :cond_0

    .line 35
    .line 36
    const-wide/16 v12, 0x1000

    .line 37
    .line 38
    or-long/2addr v2, v12

    .line 39
    :cond_0
    const-wide/16 v12, 0x90

    .line 40
    .line 41
    and-long v14, v2, v12

    .line 42
    .line 43
    cmp-long v14, v14, v4

    .line 44
    .line 45
    const/4 v15, 0x0

    .line 46
    if-eqz v14, :cond_3

    .line 47
    .line 48
    invoke-static {v8}, Landroidx/databinding/ViewDataBinding;->f0(Ljava/lang/Boolean;)Z

    .line 49
    .line 50
    .line 51
    move-result v8

    .line 52
    if-eqz v14, :cond_2

    .line 53
    .line 54
    if-eqz v8, :cond_1

    .line 55
    .line 56
    const-wide/32 v16, 0x8000

    .line 57
    .line 58
    .line 59
    :goto_0
    or-long v2, v2, v16

    .line 60
    .line 61
    goto :goto_1

    .line 62
    :cond_1
    const-wide/16 v16, 0x4000

    .line 63
    .line 64
    goto :goto_0

    .line 65
    :cond_2
    :goto_1
    if-eqz v8, :cond_3

    .line 66
    .line 67
    iget-object v8, v1, Lq8/i1;->f0:Landroid/widget/ImageView;

    .line 68
    .line 69
    invoke-virtual {v8}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 70
    .line 71
    .line 72
    move-result-object v8

    .line 73
    const v14, 0x7f0b0083

    .line 74
    .line 75
    .line 76
    invoke-virtual {v8, v14}, Landroid/content/res/Resources;->getInteger(I)I

    .line 77
    .line 78
    .line 79
    move-result v8

    .line 80
    goto :goto_2

    .line 81
    :cond_3
    move v8, v15

    .line 82
    :goto_2
    const-wide/16 v16, 0xc0

    .line 83
    .line 84
    and-long v18, v2, v16

    .line 85
    .line 86
    cmp-long v14, v18, v4

    .line 87
    .line 88
    const-wide/16 v18, 0x800

    .line 89
    .line 90
    if-eqz v14, :cond_6

    .line 91
    .line 92
    if-eqz v9, :cond_4

    .line 93
    .line 94
    const/16 v20, 0x1

    .line 95
    .line 96
    goto :goto_3

    .line 97
    :cond_4
    move/from16 v20, v15

    .line 98
    .line 99
    :goto_3
    if-eqz v14, :cond_7

    .line 100
    .line 101
    if-eqz v20, :cond_5

    .line 102
    .line 103
    or-long v2, v2, v18

    .line 104
    .line 105
    goto :goto_4

    .line 106
    :cond_5
    const-wide/16 v21, 0x400

    .line 107
    .line 108
    or-long v2, v2, v21

    .line 109
    .line 110
    goto :goto_4

    .line 111
    :cond_6
    move/from16 v20, v15

    .line 112
    .line 113
    :cond_7
    :goto_4
    and-long v18, v2, v18

    .line 114
    .line 115
    cmp-long v14, v18, v4

    .line 116
    .line 117
    const/16 v18, 0x0

    .line 118
    .line 119
    if-eqz v14, :cond_b

    .line 120
    .line 121
    invoke-static {v9}, Landroidx/databinding/ViewDataBinding;->f0(Ljava/lang/Boolean;)Z

    .line 122
    .line 123
    .line 124
    move-result v9

    .line 125
    if-eqz v14, :cond_9

    .line 126
    .line 127
    if-eqz v9, :cond_8

    .line 128
    .line 129
    const-wide/16 v21, 0x200

    .line 130
    .line 131
    :goto_5
    or-long v2, v2, v21

    .line 132
    .line 133
    goto :goto_6

    .line 134
    :cond_8
    const-wide/16 v21, 0x100

    .line 135
    .line 136
    goto :goto_5

    .line 137
    :cond_9
    :goto_6
    if-eqz v9, :cond_a

    .line 138
    .line 139
    iget-object v9, v1, Lq8/h1;->X:Lcom/apple/android/music/common/views/KnockoutButton;

    .line 140
    .line 141
    invoke-virtual {v9}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 142
    .line 143
    .line 144
    move-result-object v9

    .line 145
    const v14, 0x7f0803ac

    .line 146
    .line 147
    .line 148
    :goto_7
    invoke-static {v9, v14}, LBj/a;->f(Landroid/content/Context;I)Landroid/graphics/drawable/Drawable;

    .line 149
    .line 150
    .line 151
    move-result-object v9

    .line 152
    goto :goto_8

    .line 153
    :cond_a
    iget-object v9, v1, Lq8/h1;->X:Lcom/apple/android/music/common/views/KnockoutButton;

    .line 154
    .line 155
    invoke-virtual {v9}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 156
    .line 157
    .line 158
    move-result-object v9

    .line 159
    const v14, 0x7f0803ab

    .line 160
    .line 161
    .line 162
    goto :goto_7

    .line 163
    :cond_b
    move-object/from16 v9, v18

    .line 164
    .line 165
    :goto_8
    and-long v16, v2, v16

    .line 166
    .line 167
    cmp-long v14, v16, v4

    .line 168
    .line 169
    if-eqz v14, :cond_d

    .line 170
    .line 171
    if-eqz v20, :cond_c

    .line 172
    .line 173
    move-wide/from16 v16, v4

    .line 174
    .line 175
    move-object/from16 v18, v9

    .line 176
    .line 177
    goto :goto_9

    .line 178
    :cond_c
    iget-object v9, v1, Lq8/h1;->X:Lcom/apple/android/music/common/views/KnockoutButton;

    .line 179
    .line 180
    invoke-virtual {v9}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 181
    .line 182
    .line 183
    move-result-object v9

    .line 184
    move-wide/from16 v16, v4

    .line 185
    .line 186
    const v4, 0x7f0803aa

    .line 187
    .line 188
    .line 189
    invoke-static {v9, v4}, LBj/a;->f(Landroid/content/Context;I)Landroid/graphics/drawable/Drawable;

    .line 190
    .line 191
    .line 192
    move-result-object v4

    .line 193
    move-object/from16 v18, v4

    .line 194
    .line 195
    :goto_9
    move-object/from16 v4, v18

    .line 196
    .line 197
    goto :goto_a

    .line 198
    :cond_d
    move-wide/from16 v16, v4

    .line 199
    .line 200
    goto :goto_9

    .line 201
    :goto_a
    if-eqz v14, :cond_e

    .line 202
    .line 203
    iget-object v5, v1, Lq8/h1;->X:Lcom/apple/android/music/common/views/KnockoutButton;

    .line 204
    .line 205
    invoke-virtual {v5, v4}, Landroid/view/View;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 206
    .line 207
    .line 208
    :cond_e
    const-wide/16 v4, 0x81

    .line 209
    .line 210
    and-long/2addr v4, v2

    .line 211
    cmp-long v4, v4, v16

    .line 212
    .line 213
    if-eqz v4, :cond_f

    .line 214
    .line 215
    sget v4, Landroidx/databinding/ViewDataBinding;->L:I

    .line 216
    .line 217
    const/4 v5, 0x4

    .line 218
    if-lt v4, v5, :cond_f

    .line 219
    .line 220
    iget-object v4, v1, Lq8/h1;->X:Lcom/apple/android/music/common/views/KnockoutButton;

    .line 221
    .line 222
    invoke-virtual {v4, v0}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 223
    .line 224
    .line 225
    :cond_f
    const-wide/16 v4, 0x80

    .line 226
    .line 227
    and-long/2addr v4, v2

    .line 228
    cmp-long v0, v4, v16

    .line 229
    .line 230
    if-eqz v0, :cond_10

    .line 231
    .line 232
    iget-object v0, v1, Lq8/h1;->X:Lcom/apple/android/music/common/views/KnockoutButton;

    .line 233
    .line 234
    iget-object v4, v1, Lq8/i1;->g0:LU8/b;

    .line 235
    .line 236
    invoke-virtual {v0, v4}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 237
    .line 238
    .line 239
    :cond_10
    and-long v4, v2, v10

    .line 240
    .line 241
    cmp-long v0, v4, v16

    .line 242
    .line 243
    if-eqz v0, :cond_11

    .line 244
    .line 245
    iget-object v0, v1, Lq8/h1;->Y:Lcom/apple/android/music/common/views/CustomTextView;

    .line 246
    .line 247
    invoke-static {v0, v7}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 248
    .line 249
    .line 250
    iget-object v0, v1, Lq8/h1;->Y:Lcom/apple/android/music/common/views/CustomTextView;

    .line 251
    .line 252
    invoke-virtual {v0, v15}, Landroid/view/View;->setVisibility(I)V

    .line 253
    .line 254
    .line 255
    :cond_11
    const-wide/16 v4, 0x82

    .line 256
    .line 257
    and-long/2addr v4, v2

    .line 258
    cmp-long v0, v4, v16

    .line 259
    .line 260
    if-eqz v0, :cond_12

    .line 261
    .line 262
    iget-object v0, v1, Lq8/i1;->f0:Landroid/widget/ImageView;

    .line 263
    .line 264
    invoke-virtual {v0, v6}, Landroid/widget/ImageView;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 265
    .line 266
    .line 267
    :cond_12
    and-long/2addr v2, v12

    .line 268
    cmp-long v0, v2, v16

    .line 269
    .line 270
    if-eqz v0, :cond_13

    .line 271
    .line 272
    iget-object v0, v1, Lq8/i1;->f0:Landroid/widget/ImageView;

    .line 273
    .line 274
    sget-object v1, Lq8/G0;->a:Ljava/text/DateFormat;

    .line 275
    .line 276
    if-eqz v0, :cond_13

    .line 277
    .line 278
    int-to-float v1, v8

    .line 279
    invoke-virtual {v0, v1}, Landroid/view/View;->setRotationY(F)V

    .line 280
    .line 281
    .line 282
    :cond_13
    return-void

    .line 283
    :catchall_0
    move-exception v0

    .line 284
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 285
    throw v0
.end method

.method public final o0(Ljava/lang/String;)V
    .locals 4

    .line 1
    iput-object p1, p0, Lq8/h1;->c0:Ljava/lang/String;

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/i1;->h0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x1

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/i1;->h0:J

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
    iput-object p1, p0, Lq8/h1;->Z:Landroid/graphics/drawable/Drawable;

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/i1;->h0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x2

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/i1;->h0:J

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
    iput-object p1, p0, Lq8/h1;->a0:Ljava/lang/String;

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/i1;->h0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x8

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/i1;->h0:J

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
    iput-object p1, p0, Lq8/h1;->e0:Lcom/apple/android/music/common/R0;

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/i1;->h0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x20

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/i1;->h0:J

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
    iput-object p1, p0, Lq8/h1;->d0:Ljava/lang/Boolean;

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/i1;->h0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x40

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/i1;->h0:J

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
    iput-object p1, p0, Lq8/h1;->b0:Ljava/lang/Boolean;

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/i1;->h0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x10

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/i1;->h0:J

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
    iget-wide v0, p0, Lq8/i1;->h0:J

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
    iput-wide v0, p0, Lq8/i1;->h0:J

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
