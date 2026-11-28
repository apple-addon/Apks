.class public final Lq8/U0;
.super Lq8/T0;
.source "MusicApp"


# static fields
.field public static final r0:Landroid/util/SparseIntArray;


# instance fields
.field public q0:J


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
    sput-object v0, Lq8/U0;->r0:Landroid/util/SparseIntArray;

    .line 7
    .line 8
    const v1, 0x7f0a018d

    .line 9
    .line 10
    .line 11
    const/4 v2, 0x5

    .line 12
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 13
    .line 14
    .line 15
    const v1, 0x7f0a0afe

    .line 16
    .line 17
    .line 18
    const/4 v2, 0x6

    .line 19
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 20
    .line 21
    .line 22
    const v1, 0x7f0a015f

    .line 23
    .line 24
    .line 25
    const/4 v2, 0x7

    .line 26
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 27
    .line 28
    .line 29
    const v1, 0x7f0a0a43

    .line 30
    .line 31
    .line 32
    const/16 v2, 0x8

    .line 33
    .line 34
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 35
    .line 36
    .line 37
    const v1, 0x7f0a0354

    .line 38
    .line 39
    .line 40
    const/16 v2, 0x9

    .line 41
    .line 42
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 43
    .line 44
    .line 45
    const v1, 0x7f0a018b

    .line 46
    .line 47
    .line 48
    const/16 v2, 0xa

    .line 49
    .line 50
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 51
    .line 52
    .line 53
    return-void
.end method


# virtual methods
.method public final A0(Z)V
    .locals 4

    .line 1
    iput-boolean p1, p0, Lq8/T0;->h0:Z

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/U0;->q0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x400

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/U0;->q0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    const/16 p1, 0x1ca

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
    const/16 v0, 0xbb

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-ne v0, p1, :cond_0

    .line 5
    .line 6
    check-cast p2, Ljava/lang/Float;

    .line 7
    .line 8
    invoke-virtual {p2}, Ljava/lang/Float;->floatValue()F

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    invoke-virtual {p0, p1}, Lq8/U0;->p0(F)V

    .line 13
    .line 14
    .line 15
    return v1

    .line 16
    :cond_0
    const/16 v0, 0x1aa

    .line 17
    .line 18
    if-ne v0, p1, :cond_1

    .line 19
    .line 20
    check-cast p2, Ljava/lang/Integer;

    .line 21
    .line 22
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 23
    .line 24
    .line 25
    move-result p1

    .line 26
    invoke-virtual {p0, p1}, Lq8/U0;->x0(I)V

    .line 27
    .line 28
    .line 29
    return v1

    .line 30
    :cond_1
    const/16 v0, 0xf6

    .line 31
    .line 32
    if-ne v0, p1, :cond_2

    .line 33
    .line 34
    check-cast p2, Ljava/lang/Boolean;

    .line 35
    .line 36
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 37
    .line 38
    .line 39
    move-result p1

    .line 40
    invoke-virtual {p0, p1}, Lq8/U0;->t0(Z)V

    .line 41
    .line 42
    .line 43
    return v1

    .line 44
    :cond_2
    const/16 v0, 0xbd

    .line 45
    .line 46
    if-ne v0, p1, :cond_3

    .line 47
    .line 48
    check-cast p2, Ljava/lang/Integer;

    .line 49
    .line 50
    invoke-virtual {p0, p2}, Lq8/U0;->r0(Ljava/lang/Integer;)V

    .line 51
    .line 52
    .line 53
    return v1

    .line 54
    :cond_3
    const/16 v0, 0xb6

    .line 55
    .line 56
    if-ne v0, p1, :cond_4

    .line 57
    .line 58
    check-cast p2, Ljava/lang/Float;

    .line 59
    .line 60
    invoke-virtual {p2}, Ljava/lang/Float;->floatValue()F

    .line 61
    .line 62
    .line 63
    move-result p1

    .line 64
    invoke-virtual {p0, p1}, Lq8/U0;->o0(F)V

    .line 65
    .line 66
    .line 67
    return v1

    .line 68
    :cond_4
    const/16 v0, 0x14d

    .line 69
    .line 70
    if-ne v0, p1, :cond_5

    .line 71
    .line 72
    check-cast p2, Ljava/lang/Float;

    .line 73
    .line 74
    invoke-virtual {p2}, Ljava/lang/Float;->floatValue()F

    .line 75
    .line 76
    .line 77
    move-result p1

    .line 78
    invoke-virtual {p0, p1}, Lq8/U0;->u0(F)V

    .line 79
    .line 80
    .line 81
    return v1

    .line 82
    :cond_5
    const/16 v0, 0x1bb

    .line 83
    .line 84
    if-ne v0, p1, :cond_6

    .line 85
    .line 86
    check-cast p2, Ljava/lang/Integer;

    .line 87
    .line 88
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 89
    .line 90
    .line 91
    move-result p1

    .line 92
    invoke-virtual {p0, p1}, Lq8/U0;->y0(I)V

    .line 93
    .line 94
    .line 95
    return v1

    .line 96
    :cond_6
    const/16 v0, 0xc1

    .line 97
    .line 98
    if-ne v0, p1, :cond_7

    .line 99
    .line 100
    check-cast p2, Ljava/lang/Float;

    .line 101
    .line 102
    invoke-virtual {p2}, Ljava/lang/Float;->floatValue()F

    .line 103
    .line 104
    .line 105
    move-result p1

    .line 106
    invoke-virtual {p0, p1}, Lq8/U0;->s0(F)V

    .line 107
    .line 108
    .line 109
    return v1

    .line 110
    :cond_7
    const/16 v0, 0x1a8

    .line 111
    .line 112
    if-ne v0, p1, :cond_8

    .line 113
    .line 114
    check-cast p2, Ljava/lang/String;

    .line 115
    .line 116
    invoke-virtual {p0, p2}, Lq8/U0;->w0(Ljava/lang/String;)V

    .line 117
    .line 118
    .line 119
    return v1

    .line 120
    :cond_8
    const/16 v0, 0x14e

    .line 121
    .line 122
    if-ne v0, p1, :cond_9

    .line 123
    .line 124
    check-cast p2, Ljava/lang/Float;

    .line 125
    .line 126
    invoke-virtual {p2}, Ljava/lang/Float;->floatValue()F

    .line 127
    .line 128
    .line 129
    move-result p1

    .line 130
    invoke-virtual {p0, p1}, Lq8/U0;->v0(F)V

    .line 131
    .line 132
    .line 133
    return v1

    .line 134
    :cond_9
    const/16 v0, 0x1ca

    .line 135
    .line 136
    if-ne v0, p1, :cond_a

    .line 137
    .line 138
    check-cast p2, Ljava/lang/Boolean;

    .line 139
    .line 140
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 141
    .line 142
    .line 143
    move-result p1

    .line 144
    invoke-virtual {p0, p1}, Lq8/U0;->A0(Z)V

    .line 145
    .line 146
    .line 147
    return v1

    .line 148
    :cond_a
    const/16 v0, 0x1b9

    .line 149
    .line 150
    if-ne v0, p1, :cond_b

    .line 151
    .line 152
    check-cast p2, Ljava/lang/String;

    .line 153
    .line 154
    invoke-virtual {p0, p2}, Lq8/U0;->setTitle(Ljava/lang/String;)V

    .line 155
    .line 156
    .line 157
    return v1

    .line 158
    :cond_b
    const/16 v0, 0xbc

    .line 159
    .line 160
    if-ne v0, p1, :cond_c

    .line 161
    .line 162
    check-cast p2, Landroid/graphics/drawable/Drawable;

    .line 163
    .line 164
    invoke-virtual {p0, p2}, Lq8/U0;->q0(Landroid/graphics/drawable/Drawable;)V

    .line 165
    .line 166
    .line 167
    return v1

    .line 168
    :cond_c
    const/4 p0, 0x0

    .line 169
    return p0
.end method

.method public final l()V
    .locals 45

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v2, v1, Lq8/U0;->q0:J

    .line 5
    .line 6
    const-wide/16 v4, 0x0

    .line 7
    .line 8
    iput-wide v4, v1, Lq8/U0;->q0:J

    .line 9
    .line 10
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    iget v0, v1, Lq8/T0;->j0:F

    .line 12
    .line 13
    iget v6, v1, Lq8/T0;->n0:I

    .line 14
    .line 15
    iget-boolean v7, v1, Lq8/T0;->g0:Z

    .line 16
    .line 17
    iget-object v8, v1, Lq8/T0;->l0:Ljava/lang/Integer;

    .line 18
    .line 19
    iget v9, v1, Lq8/T0;->d0:F

    .line 20
    .line 21
    iget v10, v1, Lq8/T0;->f0:F

    .line 22
    .line 23
    iget v11, v1, Lq8/T0;->m0:I

    .line 24
    .line 25
    iget v12, v1, Lq8/T0;->i0:F

    .line 26
    .line 27
    iget-object v13, v1, Lq8/T0;->p0:Ljava/lang/String;

    .line 28
    .line 29
    iget v14, v1, Lq8/T0;->e0:F

    .line 30
    .line 31
    iget-boolean v15, v1, Lq8/T0;->h0:Z

    .line 32
    .line 33
    move-wide/from16 v16, v4

    .line 34
    .line 35
    iget-object v4, v1, Lq8/T0;->o0:Ljava/lang/String;

    .line 36
    .line 37
    iget-object v5, v1, Lq8/T0;->k0:Landroid/graphics/drawable/Drawable;

    .line 38
    .line 39
    const-wide/16 v18, 0x2102

    .line 40
    .line 41
    and-long v20, v2, v18

    .line 42
    .line 43
    cmp-long v20, v20, v16

    .line 44
    .line 45
    const-wide/32 v21, 0x80000

    .line 46
    .line 47
    .line 48
    const/16 v23, 0x1

    .line 49
    .line 50
    const/16 v24, 0x0

    .line 51
    .line 52
    if-eqz v20, :cond_2

    .line 53
    .line 54
    if-eqz v6, :cond_0

    .line 55
    .line 56
    move/from16 v25, v23

    .line 57
    .line 58
    goto :goto_0

    .line 59
    :cond_0
    move/from16 v25, v24

    .line 60
    .line 61
    :goto_0
    if-eqz v20, :cond_3

    .line 62
    .line 63
    if-eqz v25, :cond_1

    .line 64
    .line 65
    or-long v2, v2, v21

    .line 66
    .line 67
    goto :goto_1

    .line 68
    :cond_1
    const-wide/32 v26, 0x40000

    .line 69
    .line 70
    .line 71
    or-long v2, v2, v26

    .line 72
    .line 73
    goto :goto_1

    .line 74
    :cond_2
    move/from16 v25, v24

    .line 75
    .line 76
    :cond_3
    :goto_1
    const-wide/16 v26, 0x2624

    .line 77
    .line 78
    and-long v28, v2, v26

    .line 79
    .line 80
    cmp-long v20, v28, v16

    .line 81
    .line 82
    const/16 v28, 0x0

    .line 83
    .line 84
    const-wide/16 v29, 0x2004

    .line 85
    .line 86
    if-eqz v20, :cond_8

    .line 87
    .line 88
    and-long v31, v2, v29

    .line 89
    .line 90
    cmp-long v20, v31, v16

    .line 91
    .line 92
    if-eqz v20, :cond_5

    .line 93
    .line 94
    if-eqz v7, :cond_4

    .line 95
    .line 96
    const-wide/32 v31, 0x2008000

    .line 97
    .line 98
    .line 99
    :goto_2
    or-long v2, v2, v31

    .line 100
    .line 101
    goto :goto_3

    .line 102
    :cond_4
    const-wide/32 v31, 0x1004000

    .line 103
    .line 104
    .line 105
    goto :goto_2

    .line 106
    :cond_5
    :goto_3
    and-long v31, v2, v29

    .line 107
    .line 108
    cmp-long v20, v31, v16

    .line 109
    .line 110
    if-eqz v20, :cond_8

    .line 111
    .line 112
    move-wide/from16 v31, v2

    .line 113
    .line 114
    const v2, 0x7f0705e8

    .line 115
    .line 116
    .line 117
    if-eqz v7, :cond_6

    .line 118
    .line 119
    iget-object v3, v1, Lq8/T0;->Z:Landroid/widget/FrameLayout;

    .line 120
    .line 121
    invoke-virtual {v3}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 122
    .line 123
    .line 124
    move-result-object v3

    .line 125
    invoke-virtual {v3, v2}, Landroid/content/res/Resources;->getDimension(I)F

    .line 126
    .line 127
    .line 128
    move-result v3

    .line 129
    iget-object v2, v1, Lq8/T0;->Z:Landroid/widget/FrameLayout;

    .line 130
    .line 131
    invoke-virtual {v2}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 132
    .line 133
    .line 134
    move-result-object v2

    .line 135
    move/from16 v34, v3

    .line 136
    .line 137
    const v3, 0x7f0705f6

    .line 138
    .line 139
    .line 140
    invoke-virtual {v2, v3}, Landroid/content/res/Resources;->getDimension(I)F

    .line 141
    .line 142
    .line 143
    move-result v2

    .line 144
    add-float v2, v2, v34

    .line 145
    .line 146
    goto :goto_4

    .line 147
    :cond_6
    const v3, 0x7f0705f6

    .line 148
    .line 149
    .line 150
    iget-object v2, v1, Lq8/T0;->Z:Landroid/widget/FrameLayout;

    .line 151
    .line 152
    invoke-virtual {v2}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 153
    .line 154
    .line 155
    move-result-object v2

    .line 156
    invoke-virtual {v2, v3}, Landroid/content/res/Resources;->getDimension(I)F

    .line 157
    .line 158
    .line 159
    move-result v2

    .line 160
    :goto_4
    move/from16 v20, v2

    .line 161
    .line 162
    iget-object v2, v1, Lq8/T0;->Z:Landroid/widget/FrameLayout;

    .line 163
    .line 164
    invoke-virtual {v2}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 165
    .line 166
    .line 167
    move-result-object v2

    .line 168
    if-eqz v7, :cond_7

    .line 169
    .line 170
    invoke-virtual {v2, v3}, Landroid/content/res/Resources;->getDimension(I)F

    .line 171
    .line 172
    .line 173
    move-result v2

    .line 174
    goto :goto_5

    .line 175
    :cond_7
    const v3, 0x7f0705e8

    .line 176
    .line 177
    .line 178
    invoke-virtual {v2, v3}, Landroid/content/res/Resources;->getDimension(I)F

    .line 179
    .line 180
    .line 181
    move-result v2

    .line 182
    iget-object v3, v1, Lq8/T0;->Z:Landroid/widget/FrameLayout;

    .line 183
    .line 184
    invoke-virtual {v3}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 185
    .line 186
    .line 187
    move-result-object v3

    .line 188
    move/from16 v33, v2

    .line 189
    .line 190
    const v2, 0x7f0705f6

    .line 191
    .line 192
    .line 193
    invoke-virtual {v3, v2}, Landroid/content/res/Resources;->getDimension(I)F

    .line 194
    .line 195
    .line 196
    move-result v2

    .line 197
    add-float v2, v2, v33

    .line 198
    .line 199
    :goto_5
    move v3, v2

    .line 200
    move/from16 v2, v20

    .line 201
    .line 202
    goto :goto_6

    .line 203
    :cond_8
    move-wide/from16 v31, v2

    .line 204
    .line 205
    move/from16 v2, v28

    .line 206
    .line 207
    move v3, v2

    .line 208
    :goto_6
    const-wide/16 v33, 0x2008

    .line 209
    .line 210
    and-long v35, v31, v33

    .line 211
    .line 212
    cmp-long v20, v35, v16

    .line 213
    .line 214
    const/16 v35, 0x0

    .line 215
    .line 216
    if-eqz v20, :cond_10

    .line 217
    .line 218
    if-nez v8, :cond_9

    .line 219
    .line 220
    move/from16 v36, v23

    .line 221
    .line 222
    goto :goto_7

    .line 223
    :cond_9
    move/from16 v36, v24

    .line 224
    .line 225
    :goto_7
    if-eqz v8, :cond_a

    .line 226
    .line 227
    move/from16 v37, v23

    .line 228
    .line 229
    goto :goto_8

    .line 230
    :cond_a
    move/from16 v37, v24

    .line 231
    .line 232
    :goto_8
    if-eqz v20, :cond_c

    .line 233
    .line 234
    if-eqz v36, :cond_b

    .line 235
    .line 236
    const-wide/32 v38, 0x200000

    .line 237
    .line 238
    .line 239
    :goto_9
    or-long v31, v31, v38

    .line 240
    .line 241
    goto :goto_a

    .line 242
    :cond_b
    const-wide/32 v38, 0x100000

    .line 243
    .line 244
    .line 245
    goto :goto_9

    .line 246
    :cond_c
    :goto_a
    and-long v38, v31, v33

    .line 247
    .line 248
    cmp-long v20, v38, v16

    .line 249
    .line 250
    if-eqz v20, :cond_e

    .line 251
    .line 252
    if-eqz v37, :cond_d

    .line 253
    .line 254
    const-wide/32 v38, 0x20000

    .line 255
    .line 256
    .line 257
    :goto_b
    or-long v31, v31, v38

    .line 258
    .line 259
    goto :goto_c

    .line 260
    :cond_d
    const-wide/32 v38, 0x10000

    .line 261
    .line 262
    .line 263
    goto :goto_b

    .line 264
    :cond_e
    :goto_c
    if-eqz v37, :cond_f

    .line 265
    .line 266
    sget-object v20, Landroid/graphics/PorterDuff$Mode;->SRC_IN:Landroid/graphics/PorterDuff$Mode;

    .line 267
    .line 268
    goto :goto_d

    .line 269
    :cond_f
    sget-object v20, Landroid/graphics/PorterDuff$Mode;->SRC_ATOP:Landroid/graphics/PorterDuff$Mode;

    .line 270
    .line 271
    :goto_d
    move-object/from16 v44, v20

    .line 272
    .line 273
    move-object/from16 v20, v4

    .line 274
    .line 275
    move-object/from16 v4, v44

    .line 276
    .line 277
    goto :goto_e

    .line 278
    :cond_10
    move-object/from16 v20, v4

    .line 279
    .line 280
    move/from16 v36, v24

    .line 281
    .line 282
    move-object/from16 v4, v35

    .line 283
    .line 284
    :goto_e
    const-wide/16 v37, 0x2840

    .line 285
    .line 286
    and-long v39, v31, v37

    .line 287
    .line 288
    cmp-long v39, v39, v16

    .line 289
    .line 290
    const-wide/32 v40, 0x800000

    .line 291
    .line 292
    .line 293
    if-eqz v39, :cond_13

    .line 294
    .line 295
    if-eqz v11, :cond_11

    .line 296
    .line 297
    goto :goto_f

    .line 298
    :cond_11
    move/from16 v23, v24

    .line 299
    .line 300
    :goto_f
    if-eqz v39, :cond_14

    .line 301
    .line 302
    if-eqz v23, :cond_12

    .line 303
    .line 304
    or-long v31, v31, v40

    .line 305
    .line 306
    goto :goto_10

    .line 307
    :cond_12
    const-wide/32 v42, 0x400000

    .line 308
    .line 309
    .line 310
    or-long v31, v31, v42

    .line 311
    .line 312
    goto :goto_10

    .line 313
    :cond_13
    move/from16 v23, v24

    .line 314
    .line 315
    :cond_14
    :goto_10
    const-wide/16 v42, 0x2080

    .line 316
    .line 317
    and-long v42, v31, v42

    .line 318
    .line 319
    cmp-long v39, v42, v16

    .line 320
    .line 321
    const-wide/16 v42, 0x3000

    .line 322
    .line 323
    and-long v42, v31, v42

    .line 324
    .line 325
    cmp-long v42, v42, v16

    .line 326
    .line 327
    and-long v21, v31, v21

    .line 328
    .line 329
    cmp-long v21, v21, v16

    .line 330
    .line 331
    if-eqz v21, :cond_15

    .line 332
    .line 333
    move-object/from16 v21, v8

    .line 334
    .line 335
    iget-object v8, v1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 336
    .line 337
    invoke-virtual {v8}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 338
    .line 339
    .line 340
    move-result-object v8

    .line 341
    invoke-virtual {v8, v6}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 342
    .line 343
    .line 344
    move-result-object v6

    .line 345
    goto :goto_11

    .line 346
    :cond_15
    move-object/from16 v21, v8

    .line 347
    .line 348
    move-object/from16 v6, v35

    .line 349
    .line 350
    :goto_11
    and-long v33, v31, v33

    .line 351
    .line 352
    cmp-long v8, v33, v16

    .line 353
    .line 354
    if-eqz v8, :cond_17

    .line 355
    .line 356
    if-eqz v36, :cond_16

    .line 357
    .line 358
    goto :goto_12

    .line 359
    :cond_16
    invoke-virtual/range {v21 .. v21}, Ljava/lang/Integer;->intValue()I

    .line 360
    .line 361
    .line 362
    move-result v24

    .line 363
    :cond_17
    :goto_12
    and-long v21, v31, v40

    .line 364
    .line 365
    cmp-long v21, v21, v16

    .line 366
    .line 367
    if-eqz v21, :cond_18

    .line 368
    .line 369
    move-object/from16 v21, v6

    .line 370
    .line 371
    iget-object v6, v1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 372
    .line 373
    invoke-virtual {v6}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 374
    .line 375
    .line 376
    move-result-object v6

    .line 377
    invoke-virtual {v6, v11}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 378
    .line 379
    .line 380
    move-result-object v6

    .line 381
    goto :goto_13

    .line 382
    :cond_18
    move-object/from16 v21, v6

    .line 383
    .line 384
    move-object/from16 v6, v35

    .line 385
    .line 386
    :goto_13
    and-long v18, v31, v18

    .line 387
    .line 388
    cmp-long v11, v18, v16

    .line 389
    .line 390
    if-eqz v11, :cond_19

    .line 391
    .line 392
    if-eqz v25, :cond_1a

    .line 393
    .line 394
    move-object/from16 v13, v21

    .line 395
    .line 396
    goto :goto_14

    .line 397
    :cond_19
    move-object/from16 v13, v35

    .line 398
    .line 399
    :cond_1a
    :goto_14
    and-long v18, v31, v37

    .line 400
    .line 401
    cmp-long v18, v18, v16

    .line 402
    .line 403
    if-eqz v18, :cond_1c

    .line 404
    .line 405
    if-eqz v23, :cond_1b

    .line 406
    .line 407
    move-object/from16 v20, v6

    .line 408
    .line 409
    :cond_1b
    move-object/from16 v6, v20

    .line 410
    .line 411
    goto :goto_15

    .line 412
    :cond_1c
    move-object/from16 v6, v35

    .line 413
    .line 414
    :goto_15
    and-long v19, v31, v26

    .line 415
    .line 416
    cmp-long v19, v19, v16

    .line 417
    .line 418
    if-eqz v19, :cond_1d

    .line 419
    .line 420
    move/from16 v19, v8

    .line 421
    .line 422
    iget-object v8, v1, Lq8/T0;->X:Lcom/google/android/material/card/MaterialCardView;

    .line 423
    .line 424
    invoke-static {v8, v14, v10, v7, v15}, Lq8/Q0;->b(Landroid/view/View;FFZZ)V

    .line 425
    .line 426
    .line 427
    goto :goto_16

    .line 428
    :cond_1d
    move/from16 v19, v8

    .line 429
    .line 430
    :goto_16
    const-wide/16 v7, 0x2010

    .line 431
    .line 432
    and-long v7, v31, v7

    .line 433
    .line 434
    cmp-long v7, v7, v16

    .line 435
    .line 436
    if-eqz v7, :cond_1e

    .line 437
    .line 438
    iget-object v7, v1, Lq8/T0;->Z:Landroid/widget/FrameLayout;

    .line 439
    .line 440
    invoke-static {v7, v9}, LI2/f;->e(Landroid/view/View;F)V

    .line 441
    .line 442
    .line 443
    iget-object v7, v1, Lq8/T0;->Z:Landroid/widget/FrameLayout;

    .line 444
    .line 445
    invoke-static {v7, v9}, LI2/f;->d(Landroid/view/View;F)V

    .line 446
    .line 447
    .line 448
    :cond_1e
    and-long v7, v31, v29

    .line 449
    .line 450
    cmp-long v7, v7, v16

    .line 451
    .line 452
    if-eqz v7, :cond_1f

    .line 453
    .line 454
    iget-object v7, v1, Lq8/T0;->Z:Landroid/widget/FrameLayout;

    .line 455
    .line 456
    invoke-static {v7, v2}, LI2/f;->f(Landroid/view/View;F)V

    .line 457
    .line 458
    .line 459
    iget-object v2, v1, Lq8/T0;->Z:Landroid/widget/FrameLayout;

    .line 460
    .line 461
    invoke-static {v2, v3}, LI2/f;->c(Landroid/view/View;F)V

    .line 462
    .line 463
    .line 464
    :cond_1f
    if-eqz v11, :cond_20

    .line 465
    .line 466
    iget-object v2, v1, Lq8/T0;->a0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 467
    .line 468
    invoke-static {v2, v13}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 469
    .line 470
    .line 471
    :cond_20
    if-eqz v39, :cond_22

    .line 472
    .line 473
    iget-object v2, v1, Lq8/T0;->b0:Landroid/widget/ImageView;

    .line 474
    .line 475
    sget-object v3, Lq8/G0;->a:Ljava/text/DateFormat;

    .line 476
    .line 477
    cmpl-float v3, v12, v28

    .line 478
    .line 479
    if-lez v3, :cond_22

    .line 480
    .line 481
    invoke-virtual {v2}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 482
    .line 483
    .line 484
    move-result-object v3

    .line 485
    if-eqz v3, :cond_21

    .line 486
    .line 487
    float-to-int v7, v12

    .line 488
    iput v7, v3, Landroid/view/ViewGroup$LayoutParams;->width:I

    .line 489
    .line 490
    sget-object v7, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 491
    .line 492
    invoke-virtual {v2, v3}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 493
    .line 494
    .line 495
    goto :goto_17

    .line 496
    :cond_21
    new-instance v0, Ljava/lang/NullPointerException;

    .line 497
    .line 498
    const-string v1, "null cannot be cast to non-null type android.view.ViewGroup.LayoutParams"

    .line 499
    .line 500
    invoke-direct {v0, v1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 501
    .line 502
    .line 503
    throw v0

    .line 504
    :cond_22
    :goto_17
    const-wide/16 v2, 0x2001

    .line 505
    .line 506
    and-long v2, v31, v2

    .line 507
    .line 508
    cmp-long v2, v2, v16

    .line 509
    .line 510
    if-eqz v2, :cond_23

    .line 511
    .line 512
    iget-object v2, v1, Lq8/T0;->b0:Landroid/widget/ImageView;

    .line 513
    .line 514
    invoke-static {v2, v0}, Lq8/G0;->v(Landroid/view/View;F)V

    .line 515
    .line 516
    .line 517
    :cond_23
    if-eqz v42, :cond_24

    .line 518
    .line 519
    iget-object v0, v1, Lq8/T0;->b0:Landroid/widget/ImageView;

    .line 520
    .line 521
    invoke-virtual {v0, v5}, Landroid/widget/ImageView;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 522
    .line 523
    .line 524
    :cond_24
    if-eqz v19, :cond_26

    .line 525
    .line 526
    sget v0, Landroidx/databinding/ViewDataBinding;->L:I

    .line 527
    .line 528
    const/16 v2, 0x15

    .line 529
    .line 530
    if-lt v0, v2, :cond_25

    .line 531
    .line 532
    iget-object v0, v1, Lq8/T0;->b0:Landroid/widget/ImageView;

    .line 533
    .line 534
    invoke-static/range {v24 .. v24}, Landroid/content/res/ColorStateList;->valueOf(I)Landroid/content/res/ColorStateList;

    .line 535
    .line 536
    .line 537
    move-result-object v2

    .line 538
    invoke-virtual {v0, v2}, Landroid/widget/ImageView;->setImageTintList(Landroid/content/res/ColorStateList;)V

    .line 539
    .line 540
    .line 541
    :cond_25
    iget-object v0, v1, Lq8/T0;->b0:Landroid/widget/ImageView;

    .line 542
    .line 543
    invoke-virtual {v0, v4}, Landroid/widget/ImageView;->setImageTintMode(Landroid/graphics/PorterDuff$Mode;)V

    .line 544
    .line 545
    .line 546
    :cond_26
    if-eqz v18, :cond_27

    .line 547
    .line 548
    iget-object v0, v1, Lq8/T0;->c0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 549
    .line 550
    invoke-static {v0, v6}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 551
    .line 552
    .line 553
    :cond_27
    return-void

    .line 554
    :catchall_0
    move-exception v0

    .line 555
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 556
    throw v0
.end method

.method public final o0(F)V
    .locals 4

    .line 1
    iput p1, p0, Lq8/T0;->d0:F

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/U0;->q0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x10

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/U0;->q0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    const/16 p1, 0xb6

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

.method public final p0(F)V
    .locals 4

    .line 1
    iput p1, p0, Lq8/T0;->j0:F

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/U0;->q0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x1

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/U0;->q0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    const/16 p1, 0xbb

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
    iput-object p1, p0, Lq8/T0;->k0:Landroid/graphics/drawable/Drawable;

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/U0;->q0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x1000

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/U0;->q0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    const/16 p1, 0xbc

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

.method public final r0(Ljava/lang/Integer;)V
    .locals 4

    .line 1
    iput-object p1, p0, Lq8/T0;->l0:Ljava/lang/Integer;

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/U0;->q0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x8

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/U0;->q0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    const/16 p1, 0xbd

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

.method public final s0(F)V
    .locals 4

    .line 1
    iput p1, p0, Lq8/T0;->i0:F

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/U0;->q0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x80

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/U0;->q0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    const/16 p1, 0xc1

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
    iput-object p1, p0, Lq8/T0;->o0:Ljava/lang/String;

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/U0;->q0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x800

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/U0;->q0:J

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

.method public final t0(Z)V
    .locals 4

    .line 1
    iput-boolean p1, p0, Lq8/T0;->g0:Z

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/U0;->q0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x4

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/U0;->q0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    const/16 p1, 0xf6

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

.method public final u0(F)V
    .locals 4

    .line 1
    iput p1, p0, Lq8/T0;->f0:F

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/U0;->q0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x20

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/U0;->q0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    const/16 p1, 0x14d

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
    iget-wide v0, p0, Lq8/U0;->q0:J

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

.method public final v0(F)V
    .locals 4

    .line 1
    iput p1, p0, Lq8/T0;->e0:F

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/U0;->q0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x200

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/U0;->q0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    const/16 p1, 0x14e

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

.method public final w0(Ljava/lang/String;)V
    .locals 4

    .line 1
    iput-object p1, p0, Lq8/T0;->p0:Ljava/lang/String;

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/U0;->q0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x100

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/U0;->q0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    const/16 p1, 0x1a8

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

.method public final x()V
    .locals 2

    .line 1
    monitor-enter p0

    .line 2
    const-wide/16 v0, 0x2000

    .line 3
    .line 4
    :try_start_0
    iput-wide v0, p0, Lq8/U0;->q0:J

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

.method public final x0(I)V
    .locals 4

    .line 1
    iput p1, p0, Lq8/T0;->n0:I

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/U0;->q0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x2

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/U0;->q0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    const/16 p1, 0x1aa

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

.method public final y0(I)V
    .locals 4

    .line 1
    iput p1, p0, Lq8/T0;->m0:I

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/U0;->q0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x40

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/U0;->q0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    const/16 p1, 0x1bb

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
