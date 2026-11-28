.class public final Lq8/e5;
.super Lq8/d5;
.source "MusicApp"


# static fields
.field public static final p0:Landroid/util/SparseIntArray;


# instance fields
.field public o0:J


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
    sput-object v0, Lq8/e5;->p0:Landroid/util/SparseIntArray;

    .line 7
    .line 8
    const v1, 0x7f0a0094

    .line 9
    .line 10
    .line 11
    const/4 v2, 0x7

    .line 12
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 13
    .line 14
    .line 15
    const v1, 0x7f0a0264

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
    const v1, 0x7f0a0692

    .line 24
    .line 25
    .line 26
    const/16 v2, 0x9

    .line 27
    .line 28
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 29
    .line 30
    .line 31
    const v1, 0x7f0a0882

    .line 32
    .line 33
    .line 34
    const/16 v2, 0xa

    .line 35
    .line 36
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 37
    .line 38
    .line 39
    const v1, 0x7f0a02a2

    .line 40
    .line 41
    .line 42
    const/16 v2, 0xb

    .line 43
    .line 44
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 45
    .line 46
    .line 47
    const v1, 0x7f0a0725

    .line 48
    .line 49
    .line 50
    const/16 v2, 0xc

    .line 51
    .line 52
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 53
    .line 54
    .line 55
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
    invoke-virtual {p0, p2}, Lq8/e5;->r0(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    return v1

    .line 12
    :cond_0
    const/16 v0, 0x114

    .line 13
    .line 14
    if-ne v0, p1, :cond_1

    .line 15
    .line 16
    check-cast p2, Ljava/lang/String;

    .line 17
    .line 18
    invoke-virtual {p0, p2}, Lq8/e5;->p0(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    return v1

    .line 22
    :cond_1
    const/16 v0, 0x9f

    .line 23
    .line 24
    if-ne v0, p1, :cond_2

    .line 25
    .line 26
    check-cast p2, Ljava/lang/Boolean;

    .line 27
    .line 28
    return v1

    .line 29
    :cond_2
    const/16 v0, 0x13d

    .line 30
    .line 31
    if-ne v0, p1, :cond_3

    .line 32
    .line 33
    check-cast p2, Ljava/lang/String;

    .line 34
    .line 35
    invoke-virtual {p0, p2}, Lq8/e5;->q0(Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    return v1

    .line 39
    :cond_3
    const/16 v0, 0x3e

    .line 40
    .line 41
    if-ne v0, p1, :cond_4

    .line 42
    .line 43
    check-cast p2, Ljava/lang/String;

    .line 44
    .line 45
    invoke-virtual {p0, p2}, Lq8/e5;->o0(Ljava/lang/String;)V

    .line 46
    .line 47
    .line 48
    return v1

    .line 49
    :cond_4
    const/16 v0, 0x1cd

    .line 50
    .line 51
    if-ne v0, p1, :cond_5

    .line 52
    .line 53
    check-cast p2, Ljava/lang/String;

    .line 54
    .line 55
    invoke-virtual {p0, p2}, Lq8/e5;->t0(Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    return v1

    .line 59
    :cond_5
    const/16 v0, 0x1bd

    .line 60
    .line 61
    if-ne v0, p1, :cond_6

    .line 62
    .line 63
    check-cast p2, Ljava/lang/Integer;

    .line 64
    .line 65
    invoke-virtual {p0, p2}, Lq8/e5;->s0(Ljava/lang/Integer;)V

    .line 66
    .line 67
    .line 68
    return v1

    .line 69
    :cond_6
    const/4 p0, 0x0

    .line 70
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
    iget-wide v2, v1, Lq8/e5;->o0:J

    .line 5
    .line 6
    const-wide/16 v4, 0x0

    .line 7
    .line 8
    iput-wide v4, v1, Lq8/e5;->o0:J

    .line 9
    .line 10
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    iget-object v0, v1, Lq8/d5;->j0:Ljava/lang/String;

    .line 12
    .line 13
    iget-object v6, v1, Lq8/d5;->n0:Ljava/lang/String;

    .line 14
    .line 15
    iget-object v7, v1, Lq8/d5;->k0:Ljava/lang/String;

    .line 16
    .line 17
    iget-object v8, v1, Lq8/d5;->l0:Ljava/lang/String;

    .line 18
    .line 19
    iget-object v9, v1, Lq8/d5;->m0:Ljava/lang/String;

    .line 20
    .line 21
    iget-object v10, v1, Lq8/d5;->i0:Ljava/lang/Integer;

    .line 22
    .line 23
    const-wide/16 v11, 0x90

    .line 24
    .line 25
    and-long v13, v2, v11

    .line 26
    .line 27
    cmp-long v13, v13, v4

    .line 28
    .line 29
    const/16 v14, 0x8

    .line 30
    .line 31
    const/4 v15, 0x1

    .line 32
    const/16 v16, 0x0

    .line 33
    .line 34
    if-eqz v13, :cond_3

    .line 35
    .line 36
    if-nez v8, :cond_0

    .line 37
    .line 38
    move/from16 v17, v15

    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_0
    move/from16 v17, v16

    .line 42
    .line 43
    :goto_0
    if-eqz v13, :cond_2

    .line 44
    .line 45
    if-eqz v17, :cond_1

    .line 46
    .line 47
    const-wide/16 v18, 0x200

    .line 48
    .line 49
    :goto_1
    or-long v2, v2, v18

    .line 50
    .line 51
    goto :goto_2

    .line 52
    :cond_1
    const-wide/16 v18, 0x100

    .line 53
    .line 54
    goto :goto_1

    .line 55
    :cond_2
    :goto_2
    if-eqz v17, :cond_3

    .line 56
    .line 57
    move v13, v14

    .line 58
    goto :goto_3

    .line 59
    :cond_3
    move/from16 v13, v16

    .line 60
    .line 61
    :goto_3
    const-wide/16 v17, 0xa0

    .line 62
    .line 63
    and-long v19, v2, v17

    .line 64
    .line 65
    cmp-long v19, v19, v4

    .line 66
    .line 67
    if-eqz v19, :cond_8

    .line 68
    .line 69
    if-nez v9, :cond_4

    .line 70
    .line 71
    move/from16 v20, v15

    .line 72
    .line 73
    goto :goto_4

    .line 74
    :cond_4
    move/from16 v20, v16

    .line 75
    .line 76
    :goto_4
    if-eqz v19, :cond_6

    .line 77
    .line 78
    if-eqz v20, :cond_5

    .line 79
    .line 80
    const-wide/16 v21, 0x800

    .line 81
    .line 82
    :goto_5
    or-long v2, v2, v21

    .line 83
    .line 84
    goto :goto_6

    .line 85
    :cond_5
    const-wide/16 v21, 0x400

    .line 86
    .line 87
    goto :goto_5

    .line 88
    :cond_6
    :goto_6
    if-eqz v20, :cond_7

    .line 89
    .line 90
    move/from16 v19, v14

    .line 91
    .line 92
    goto :goto_7

    .line 93
    :cond_7
    move/from16 v19, v16

    .line 94
    .line 95
    :goto_7
    move-wide/from16 v25, v4

    .line 96
    .line 97
    move/from16 v4, v19

    .line 98
    .line 99
    move-wide/from16 v19, v25

    .line 100
    .line 101
    goto :goto_8

    .line 102
    :cond_8
    move-wide/from16 v19, v4

    .line 103
    .line 104
    move/from16 v4, v16

    .line 105
    .line 106
    :goto_8
    const-wide/16 v21, 0xc0

    .line 107
    .line 108
    and-long v23, v2, v21

    .line 109
    .line 110
    cmp-long v5, v23, v19

    .line 111
    .line 112
    if-eqz v5, :cond_d

    .line 113
    .line 114
    invoke-static {v10}, Landroidx/databinding/ViewDataBinding;->e0(Ljava/lang/Integer;)I

    .line 115
    .line 116
    .line 117
    move-result v10

    .line 118
    if-nez v10, :cond_9

    .line 119
    .line 120
    goto :goto_9

    .line 121
    :cond_9
    move/from16 v15, v16

    .line 122
    .line 123
    :goto_9
    if-eqz v5, :cond_b

    .line 124
    .line 125
    if-eqz v15, :cond_a

    .line 126
    .line 127
    const-wide/16 v23, 0x2000

    .line 128
    .line 129
    :goto_a
    or-long v2, v2, v23

    .line 130
    .line 131
    goto :goto_b

    .line 132
    :cond_a
    const-wide/16 v23, 0x1000

    .line 133
    .line 134
    goto :goto_a

    .line 135
    :cond_b
    :goto_b
    if-eqz v15, :cond_c

    .line 136
    .line 137
    goto :goto_c

    .line 138
    :cond_c
    move/from16 v14, v16

    .line 139
    .line 140
    goto :goto_c

    .line 141
    :cond_d
    move/from16 v10, v16

    .line 142
    .line 143
    move v14, v10

    .line 144
    :goto_c
    const-wide/16 v15, 0x80

    .line 145
    .line 146
    and-long/2addr v15, v2

    .line 147
    cmp-long v5, v15, v19

    .line 148
    .line 149
    if-eqz v5, :cond_e

    .line 150
    .line 151
    iget-object v5, v1, Lq8/d5;->a0:Lcom/apple/android/music/common/views/CustomTextButton;

    .line 152
    .line 153
    invoke-virtual {v5}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 154
    .line 155
    .line 156
    move-result-object v15

    .line 157
    move-wide/from16 v23, v11

    .line 158
    .line 159
    const v11, 0x7f0701e9

    .line 160
    .line 161
    .line 162
    invoke-virtual {v15, v11}, Landroid/content/res/Resources;->getDimension(I)F

    .line 163
    .line 164
    .line 165
    move-result v12

    .line 166
    invoke-static {v5, v12}, Lq8/I8;->z(Landroid/view/View;F)V

    .line 167
    .line 168
    .line 169
    iget-object v5, v1, Lq8/d5;->a0:Lcom/apple/android/music/common/views/CustomTextButton;

    .line 170
    .line 171
    invoke-virtual {v5}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 172
    .line 173
    .line 174
    move-result-object v12

    .line 175
    invoke-virtual {v12, v11}, Landroid/content/res/Resources;->getDimension(I)F

    .line 176
    .line 177
    .line 178
    move-result v11

    .line 179
    invoke-static {v5, v11}, Lq8/I8;->y(Landroid/view/View;F)V

    .line 180
    .line 181
    .line 182
    goto :goto_d

    .line 183
    :cond_e
    move-wide/from16 v23, v11

    .line 184
    .line 185
    :goto_d
    and-long v11, v2, v23

    .line 186
    .line 187
    cmp-long v5, v11, v19

    .line 188
    .line 189
    if-eqz v5, :cond_f

    .line 190
    .line 191
    iget-object v5, v1, Lq8/d5;->a0:Lcom/apple/android/music/common/views/CustomTextButton;

    .line 192
    .line 193
    invoke-virtual {v5, v13}, Landroid/view/View;->setVisibility(I)V

    .line 194
    .line 195
    .line 196
    iget-object v5, v1, Lq8/d5;->a0:Lcom/apple/android/music/common/views/CustomTextButton;

    .line 197
    .line 198
    invoke-static {v5, v8}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 199
    .line 200
    .line 201
    :cond_f
    const-wide/16 v11, 0x82

    .line 202
    .line 203
    and-long/2addr v11, v2

    .line 204
    cmp-long v5, v11, v19

    .line 205
    .line 206
    if-eqz v5, :cond_10

    .line 207
    .line 208
    iget-object v5, v1, Lq8/d5;->c0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 209
    .line 210
    invoke-static {v5, v6}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 211
    .line 212
    .line 213
    :cond_10
    const-wide/16 v5, 0x88

    .line 214
    .line 215
    and-long/2addr v5, v2

    .line 216
    cmp-long v5, v5, v19

    .line 217
    .line 218
    if-eqz v5, :cond_11

    .line 219
    .line 220
    iget-object v5, v1, Lq8/d5;->e0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 221
    .line 222
    invoke-static {v5, v7}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 223
    .line 224
    .line 225
    :cond_11
    const-wide/16 v5, 0x81

    .line 226
    .line 227
    and-long/2addr v5, v2

    .line 228
    cmp-long v5, v5, v19

    .line 229
    .line 230
    if-eqz v5, :cond_12

    .line 231
    .line 232
    iget-object v5, v1, Lq8/d5;->f0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 233
    .line 234
    invoke-static {v5, v0}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 235
    .line 236
    .line 237
    :cond_12
    and-long v5, v2, v21

    .line 238
    .line 239
    cmp-long v0, v5, v19

    .line 240
    .line 241
    if-eqz v0, :cond_13

    .line 242
    .line 243
    iget-object v0, v1, Lq8/d5;->g0:Landroid/widget/ImageView;

    .line 244
    .line 245
    invoke-virtual {v0, v14}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 246
    .line 247
    .line 248
    iget-object v0, v1, Lq8/d5;->g0:Landroid/widget/ImageView;

    .line 249
    .line 250
    invoke-virtual {v0, v10}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 251
    .line 252
    .line 253
    :cond_13
    and-long v2, v2, v17

    .line 254
    .line 255
    cmp-long v0, v2, v19

    .line 256
    .line 257
    if-eqz v0, :cond_14

    .line 258
    .line 259
    iget-object v0, v1, Lq8/d5;->h0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 260
    .line 261
    invoke-static {v0, v9}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 262
    .line 263
    .line 264
    iget-object v0, v1, Lq8/d5;->h0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 265
    .line 266
    invoke-virtual {v0, v4}, Landroid/view/View;->setVisibility(I)V

    .line 267
    .line 268
    .line 269
    :cond_14
    iget-object v0, v1, Lq8/d5;->b0:Landroidx/databinding/p;

    .line 270
    .line 271
    iget-object v0, v0, Landroidx/databinding/p;->b:Landroidx/databinding/ViewDataBinding;

    .line 272
    .line 273
    if-eqz v0, :cond_15

    .line 274
    .line 275
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->m()V

    .line 276
    .line 277
    .line 278
    :cond_15
    iget-object v0, v1, Lq8/d5;->d0:Landroidx/databinding/p;

    .line 279
    .line 280
    iget-object v0, v0, Landroidx/databinding/p;->b:Landroidx/databinding/ViewDataBinding;

    .line 281
    .line 282
    if-eqz v0, :cond_16

    .line 283
    .line 284
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->m()V

    .line 285
    .line 286
    .line 287
    :cond_16
    return-void

    .line 288
    :catchall_0
    move-exception v0

    .line 289
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 290
    throw v0
.end method

.method public final o0(Ljava/lang/String;)V
    .locals 4

    .line 1
    iput-object p1, p0, Lq8/d5;->l0:Ljava/lang/String;

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/e5;->o0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x10

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/e5;->o0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    const/16 p1, 0x3e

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
    iput-object p1, p0, Lq8/d5;->n0:Ljava/lang/String;

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/e5;->o0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x2

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/e5;->o0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    const/16 p1, 0x114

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
    iput-object p1, p0, Lq8/d5;->k0:Ljava/lang/String;

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/e5;->o0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x8

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/e5;->o0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    const/16 p1, 0x13d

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

.method public final r0(Ljava/lang/String;)V
    .locals 4

    .line 1
    iput-object p1, p0, Lq8/d5;->j0:Ljava/lang/String;

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/e5;->o0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x1

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/e5;->o0:J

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

.method public final s0(Ljava/lang/Integer;)V
    .locals 4

    .line 1
    iput-object p1, p0, Lq8/d5;->i0:Ljava/lang/Integer;

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/e5;->o0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x40

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/e5;->o0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    const/16 p1, 0x1bd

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

.method public final t0(Ljava/lang/String;)V
    .locals 4

    .line 1
    iput-object p1, p0, Lq8/d5;->m0:Ljava/lang/String;

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/e5;->o0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x20

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/e5;->o0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    const/16 p1, 0x1cd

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
    iget-wide v0, p0, Lq8/e5;->o0:J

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
    iput-wide v0, p0, Lq8/e5;->o0:J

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
