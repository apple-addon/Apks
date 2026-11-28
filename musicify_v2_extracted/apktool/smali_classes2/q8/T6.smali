.class public final Lq8/T6;
.super Lq8/S6;
.source "MusicApp"

# interfaces
.implements LU8/b$a;


# instance fields
.field public final e0:LU8/b;

.field public f0:J


# direct methods
.method public constructor <init>(Landroidx/databinding/f;Landroid/view/View;)V
    .locals 9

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
    const/4 v2, 0x2

    .line 8
    aget-object v2, v0, v2

    .line 9
    .line 10
    move-object v6, v2

    .line 11
    check-cast v6, Lcom/apple/android/music/common/views/AutosizeTextView;

    .line 12
    .line 13
    const/4 v2, 0x1

    .line 14
    aget-object v3, v0, v2

    .line 15
    .line 16
    move-object v7, v3

    .line 17
    check-cast v7, Lcom/apple/android/music/common/views/CustomTextView;

    .line 18
    .line 19
    const/4 v3, 0x0

    .line 20
    aget-object v0, v0, v3

    .line 21
    .line 22
    move-object v8, v0

    .line 23
    check-cast v8, Landroid/widget/LinearLayout;

    .line 24
    .line 25
    move-object v3, p0

    .line 26
    move-object v4, p1

    .line 27
    move-object v5, p2

    .line 28
    invoke-direct/range {v3 .. v8}, Lq8/S6;-><init>(Landroidx/databinding/f;Landroid/view/View;Lcom/apple/android/music/common/views/AutosizeTextView;Lcom/apple/android/music/common/views/CustomTextView;Landroid/widget/LinearLayout;)V

    .line 29
    .line 30
    .line 31
    const-wide/16 p0, -0x1

    .line 32
    .line 33
    iput-wide p0, v3, Lq8/T6;->f0:J

    .line 34
    .line 35
    iget-object p0, v3, Lq8/S6;->X:Lcom/apple/android/music/common/views/AutosizeTextView;

    .line 36
    .line 37
    invoke-virtual {p0, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 38
    .line 39
    .line 40
    iget-object p0, v3, Lq8/S6;->Y:Lcom/apple/android/music/common/views/CustomTextView;

    .line 41
    .line 42
    invoke-virtual {p0, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 43
    .line 44
    .line 45
    iget-object p0, v3, Lq8/S6;->Z:Landroid/widget/LinearLayout;

    .line 46
    .line 47
    invoke-virtual {p0, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 48
    .line 49
    .line 50
    const p0, 0x7f0a02dc

    .line 51
    .line 52
    .line 53
    invoke-virtual {v5, p0, v3}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 54
    .line 55
    .line 56
    new-instance p0, LU8/b;

    .line 57
    .line 58
    invoke-direct {p0, v3, v2}, LU8/b;-><init>(LU8/b$a;I)V

    .line 59
    .line 60
    .line 61
    iput-object p0, v3, Lq8/T6;->e0:LU8/b;

    .line 62
    .line 63
    invoke-virtual {v3}, Lq8/T6;->x()V

    .line 64
    .line 65
    .line 66
    return-void
.end method


# virtual methods
.method public final S(IILjava/lang/Object;)Z
    .locals 2

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    goto :goto_0

    .line 4
    :cond_0
    check-cast p3, Lcom/apple/android/music/model/CollectionItemView;

    .line 5
    .line 6
    const/4 p1, 0x1

    .line 7
    if-nez p2, :cond_1

    .line 8
    .line 9
    monitor-enter p0

    .line 10
    :try_start_0
    iget-wide p2, p0, Lq8/T6;->f0:J

    .line 11
    .line 12
    const-wide/16 v0, 0x1

    .line 13
    .line 14
    or-long/2addr p2, v0

    .line 15
    iput-wide p2, p0, Lq8/T6;->f0:J

    .line 16
    .line 17
    monitor-exit p0

    .line 18
    return p1

    .line 19
    :catchall_0
    move-exception p1

    .line 20
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 21
    throw p1

    .line 22
    :cond_1
    const/16 p3, 0x1b9

    .line 23
    .line 24
    if-ne p2, p3, :cond_2

    .line 25
    .line 26
    monitor-enter p0

    .line 27
    :try_start_1
    iget-wide p2, p0, Lq8/T6;->f0:J

    .line 28
    .line 29
    const-wide/16 v0, 0x40

    .line 30
    .line 31
    or-long/2addr p2, v0

    .line 32
    iput-wide p2, p0, Lq8/T6;->f0:J

    .line 33
    .line 34
    monitor-exit p0

    .line 35
    return p1

    .line 36
    :catchall_1
    move-exception p1

    .line 37
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 38
    throw p1

    .line 39
    :cond_2
    const/16 p3, 0x1a7

    .line 40
    .line 41
    if-ne p2, p3, :cond_3

    .line 42
    .line 43
    monitor-enter p0

    .line 44
    :try_start_2
    iget-wide p2, p0, Lq8/T6;->f0:J

    .line 45
    .line 46
    const-wide/16 v0, 0x80

    .line 47
    .line 48
    or-long/2addr p2, v0

    .line 49
    iput-wide p2, p0, Lq8/T6;->f0:J

    .line 50
    .line 51
    monitor-exit p0

    .line 52
    return p1

    .line 53
    :catchall_2
    move-exception p1

    .line 54
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 55
    throw p1

    .line 56
    :cond_3
    :goto_0
    const/4 p0, 0x0

    .line 57
    return p0
.end method

.method public final a(Landroid/view/View;I)V
    .locals 0

    .line 1
    iget-object p2, p0, Lq8/S6;->b0:Lcom/apple/android/music/common/R0;

    .line 2
    .line 3
    iget-object p0, p0, Lq8/S6;->a0:Lcom/apple/android/music/model/CollectionItemView;

    .line 4
    .line 5
    if-eqz p2, :cond_0

    .line 6
    .line 7
    invoke-interface {p2, p1, p0}, Lcom/apple/android/music/common/R0;->x(Landroid/view/View;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 8
    .line 9
    .line 10
    :cond_0
    return-void
.end method

.method public final j0(ILjava/lang/Object;)Z
    .locals 2

    .line 1
    const/16 v0, 0x150

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-ne v0, p1, :cond_0

    .line 5
    .line 6
    check-cast p2, Ljava/lang/Integer;

    .line 7
    .line 8
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 9
    .line 10
    .line 11
    return v1

    .line 12
    :cond_0
    const/16 v0, 0x5c

    .line 13
    .line 14
    if-ne v0, p1, :cond_1

    .line 15
    .line 16
    check-cast p2, Lcom/apple/android/music/model/CollectionItemView;

    .line 17
    .line 18
    invoke-virtual {p0, p2}, Lq8/T6;->p0(Lcom/apple/android/music/model/CollectionItemView;)V

    .line 19
    .line 20
    .line 21
    return v1

    .line 22
    :cond_1
    const/16 v0, 0xfa

    .line 23
    .line 24
    if-ne v0, p1, :cond_2

    .line 25
    .line 26
    check-cast p2, Ljava/lang/Boolean;

    .line 27
    .line 28
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 29
    .line 30
    .line 31
    return v1

    .line 32
    :cond_2
    const/16 v0, 0x25

    .line 33
    .line 34
    if-ne v0, p1, :cond_3

    .line 35
    .line 36
    check-cast p2, Ljava/lang/Integer;

    .line 37
    .line 38
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 39
    .line 40
    .line 41
    move-result p1

    .line 42
    invoke-virtual {p0, p1}, Lq8/T6;->o0(I)V

    .line 43
    .line 44
    .line 45
    return v1

    .line 46
    :cond_3
    const/16 v0, 0x5f

    .line 47
    .line 48
    if-ne v0, p1, :cond_4

    .line 49
    .line 50
    check-cast p2, Lcom/apple/android/music/common/R0;

    .line 51
    .line 52
    invoke-virtual {p0, p2}, Lq8/T6;->q0(Lcom/apple/android/music/common/R0;)V

    .line 53
    .line 54
    .line 55
    return v1

    .line 56
    :cond_4
    const/16 v0, 0x118

    .line 57
    .line 58
    if-ne v0, p1, :cond_5

    .line 59
    .line 60
    check-cast p2, Ljava/lang/Float;

    .line 61
    .line 62
    invoke-virtual {p2}, Ljava/lang/Float;->floatValue()F

    .line 63
    .line 64
    .line 65
    move-result p1

    .line 66
    invoke-virtual {p0, p1}, Lq8/T6;->r0(F)V

    .line 67
    .line 68
    .line 69
    return v1

    .line 70
    :cond_5
    const/4 p0, 0x0

    .line 71
    return p0
.end method

.method public final l()V
    .locals 30

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v2, v1, Lq8/T6;->f0:J

    .line 5
    .line 6
    const-wide/16 v4, 0x0

    .line 7
    .line 8
    iput-wide v4, v1, Lq8/T6;->f0:J

    .line 9
    .line 10
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    iget-object v0, v1, Lq8/S6;->a0:Lcom/apple/android/music/model/CollectionItemView;

    .line 12
    .line 13
    iget v6, v1, Lq8/S6;->d0:I

    .line 14
    .line 15
    iget v7, v1, Lq8/S6;->c0:F

    .line 16
    .line 17
    const-wide/16 v8, 0x1c1

    .line 18
    .line 19
    and-long/2addr v8, v2

    .line 20
    cmp-long v8, v8, v4

    .line 21
    .line 22
    const-wide/16 v10, 0x141

    .line 23
    .line 24
    const-wide/16 v12, 0x101

    .line 25
    .line 26
    const-wide/16 v14, 0x181

    .line 27
    .line 28
    const/16 v16, 0x1

    .line 29
    .line 30
    const/16 v17, 0x0

    .line 31
    .line 32
    if-eqz v8, :cond_c

    .line 33
    .line 34
    and-long v18, v2, v14

    .line 35
    .line 36
    cmp-long v8, v18, v4

    .line 37
    .line 38
    if-eqz v8, :cond_3

    .line 39
    .line 40
    if-eqz v0, :cond_0

    .line 41
    .line 42
    invoke-interface {v0}, Lcom/apple/android/music/model/CollectionItemView;->getSubTitle()Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v18

    .line 46
    goto :goto_0

    .line 47
    :cond_0
    move-object/from16 v18, v17

    .line 48
    .line 49
    :goto_0
    if-nez v18, :cond_1

    .line 50
    .line 51
    move/from16 v19, v16

    .line 52
    .line 53
    goto :goto_1

    .line 54
    :cond_1
    const/16 v19, 0x0

    .line 55
    .line 56
    :goto_1
    if-eqz v8, :cond_4

    .line 57
    .line 58
    if-eqz v19, :cond_2

    .line 59
    .line 60
    const-wide/16 v20, 0x1000

    .line 61
    .line 62
    :goto_2
    or-long v2, v2, v20

    .line 63
    .line 64
    goto :goto_3

    .line 65
    :cond_2
    const-wide/16 v20, 0x800

    .line 66
    .line 67
    goto :goto_2

    .line 68
    :cond_3
    move-object/from16 v18, v17

    .line 69
    .line 70
    const/16 v19, 0x0

    .line 71
    .line 72
    :cond_4
    :goto_3
    and-long v20, v2, v12

    .line 73
    .line 74
    cmp-long v8, v20, v4

    .line 75
    .line 76
    const/16 v20, 0x8

    .line 77
    .line 78
    if-eqz v8, :cond_5

    .line 79
    .line 80
    sget v8, Lq8/I8;->b:I

    .line 81
    .line 82
    if-eqz v0, :cond_5

    .line 83
    .line 84
    invoke-interface {v0}, Lcom/apple/android/music/model/CollectionItemView;->getSubTitle()Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    move-result-object v8

    .line 88
    if-nez v8, :cond_5

    .line 89
    .line 90
    move/from16 v8, v20

    .line 91
    .line 92
    goto :goto_4

    .line 93
    :cond_5
    const/4 v8, 0x0

    .line 94
    :goto_4
    and-long v21, v2, v10

    .line 95
    .line 96
    cmp-long v21, v21, v4

    .line 97
    .line 98
    if-eqz v21, :cond_b

    .line 99
    .line 100
    if-eqz v0, :cond_6

    .line 101
    .line 102
    invoke-interface {v0}, Lcom/apple/android/music/model/CollectionItemView;->getTitle()Ljava/lang/String;

    .line 103
    .line 104
    .line 105
    move-result-object v0

    .line 106
    :goto_5
    move-wide/from16 v22, v4

    .line 107
    .line 108
    goto :goto_6

    .line 109
    :cond_6
    move-object/from16 v0, v17

    .line 110
    .line 111
    goto :goto_5

    .line 112
    :goto_6
    iget-object v4, v1, Lq8/S6;->Y:Lcom/apple/android/music/common/views/CustomTextView;

    .line 113
    .line 114
    invoke-virtual {v4}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 115
    .line 116
    .line 117
    move-result-object v4

    .line 118
    const v5, 0x7f14024d

    .line 119
    .line 120
    .line 121
    filled-new-array {v0}, [Ljava/lang/Object;

    .line 122
    .line 123
    .line 124
    move-result-object v9

    .line 125
    invoke-virtual {v4, v5, v9}, Landroid/content/res/Resources;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 126
    .line 127
    .line 128
    move-result-object v4

    .line 129
    if-nez v0, :cond_7

    .line 130
    .line 131
    move/from16 v5, v16

    .line 132
    .line 133
    goto :goto_7

    .line 134
    :cond_7
    const/4 v5, 0x0

    .line 135
    :goto_7
    if-eqz v21, :cond_9

    .line 136
    .line 137
    if-eqz v5, :cond_8

    .line 138
    .line 139
    const-wide/32 v24, 0x10000

    .line 140
    .line 141
    .line 142
    :goto_8
    or-long v2, v2, v24

    .line 143
    .line 144
    goto :goto_9

    .line 145
    :cond_8
    const-wide/32 v24, 0x8000

    .line 146
    .line 147
    .line 148
    goto :goto_8

    .line 149
    :cond_9
    :goto_9
    if-eqz v5, :cond_a

    .line 150
    .line 151
    goto :goto_a

    .line 152
    :cond_a
    const/16 v20, 0x0

    .line 153
    .line 154
    :goto_a
    move/from16 v5, v20

    .line 155
    .line 156
    goto :goto_b

    .line 157
    :cond_b
    move-wide/from16 v22, v4

    .line 158
    .line 159
    move-object/from16 v0, v17

    .line 160
    .line 161
    move-object v4, v0

    .line 162
    const/4 v5, 0x0

    .line 163
    goto :goto_b

    .line 164
    :cond_c
    move-wide/from16 v22, v4

    .line 165
    .line 166
    move-object/from16 v0, v17

    .line 167
    .line 168
    move-object v4, v0

    .line 169
    move-object/from16 v18, v4

    .line 170
    .line 171
    const/4 v5, 0x0

    .line 172
    const/4 v8, 0x0

    .line 173
    const/16 v19, 0x0

    .line 174
    .line 175
    :goto_b
    const-wide/16 v20, 0x108

    .line 176
    .line 177
    and-long v24, v2, v20

    .line 178
    .line 179
    cmp-long v9, v24, v22

    .line 180
    .line 181
    if-eqz v9, :cond_f

    .line 182
    .line 183
    if-nez v6, :cond_d

    .line 184
    .line 185
    move/from16 v24, v16

    .line 186
    .line 187
    goto :goto_c

    .line 188
    :cond_d
    const/16 v24, 0x0

    .line 189
    .line 190
    :goto_c
    if-eqz v9, :cond_10

    .line 191
    .line 192
    if-eqz v24, :cond_e

    .line 193
    .line 194
    const-wide/16 v25, 0x4000

    .line 195
    .line 196
    :goto_d
    or-long v2, v2, v25

    .line 197
    .line 198
    goto :goto_e

    .line 199
    :cond_e
    const-wide/16 v25, 0x2000

    .line 200
    .line 201
    goto :goto_d

    .line 202
    :cond_f
    const/16 v24, 0x0

    .line 203
    .line 204
    :cond_10
    :goto_e
    const-wide/16 v25, 0x120

    .line 205
    .line 206
    and-long v27, v2, v25

    .line 207
    .line 208
    cmp-long v9, v27, v22

    .line 209
    .line 210
    const/16 v27, 0x0

    .line 211
    .line 212
    if-eqz v9, :cond_13

    .line 213
    .line 214
    cmpl-float v28, v7, v27

    .line 215
    .line 216
    if-nez v28, :cond_11

    .line 217
    .line 218
    goto :goto_f

    .line 219
    :cond_11
    const/16 v16, 0x0

    .line 220
    .line 221
    :goto_f
    if-eqz v9, :cond_14

    .line 222
    .line 223
    if-eqz v16, :cond_12

    .line 224
    .line 225
    const-wide/16 v28, 0x400

    .line 226
    .line 227
    :goto_10
    or-long v2, v2, v28

    .line 228
    .line 229
    goto :goto_11

    .line 230
    :cond_12
    const-wide/16 v28, 0x200

    .line 231
    .line 232
    goto :goto_10

    .line 233
    :cond_13
    const/16 v16, 0x0

    .line 234
    .line 235
    :cond_14
    :goto_11
    and-long v25, v2, v25

    .line 236
    .line 237
    cmp-long v9, v25, v22

    .line 238
    .line 239
    if-eqz v9, :cond_16

    .line 240
    .line 241
    if-eqz v16, :cond_15

    .line 242
    .line 243
    iget-object v7, v1, Lq8/S6;->Z:Landroid/widget/LinearLayout;

    .line 244
    .line 245
    invoke-virtual {v7}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 246
    .line 247
    .line 248
    move-result-object v7

    .line 249
    move-wide/from16 v25, v10

    .line 250
    .line 251
    const v10, 0x7f07013a

    .line 252
    .line 253
    .line 254
    invoke-virtual {v7, v10}, Landroid/content/res/Resources;->getDimension(I)F

    .line 255
    .line 256
    .line 257
    move-result v7

    .line 258
    goto :goto_12

    .line 259
    :cond_15
    move-wide/from16 v25, v10

    .line 260
    .line 261
    goto :goto_12

    .line 262
    :cond_16
    move-wide/from16 v25, v10

    .line 263
    .line 264
    move/from16 v7, v27

    .line 265
    .line 266
    :goto_12
    and-long v10, v2, v14

    .line 267
    .line 268
    cmp-long v10, v10, v22

    .line 269
    .line 270
    if-eqz v10, :cond_18

    .line 271
    .line 272
    if-eqz v19, :cond_17

    .line 273
    .line 274
    const-string v18, ""

    .line 275
    .line 276
    :cond_17
    invoke-static/range {v18 .. v18}, Landroid/text/Html;->fromHtml(Ljava/lang/String;)Landroid/text/Spanned;

    .line 277
    .line 278
    .line 279
    move-result-object v17

    .line 280
    :cond_18
    move-object/from16 v11, v17

    .line 281
    .line 282
    and-long v14, v2, v20

    .line 283
    .line 284
    cmp-long v14, v14, v22

    .line 285
    .line 286
    if-eqz v14, :cond_19

    .line 287
    .line 288
    if-eqz v24, :cond_1a

    .line 289
    .line 290
    iget-object v6, v1, Lq8/S6;->Z:Landroid/widget/LinearLayout;

    .line 291
    .line 292
    const v15, 0x7f0603f0

    .line 293
    .line 294
    .line 295
    invoke-static {v6, v15}, Landroidx/databinding/ViewDataBinding;->p(Landroid/view/View;I)I

    .line 296
    .line 297
    .line 298
    move-result v6

    .line 299
    goto :goto_13

    .line 300
    :cond_19
    const/4 v6, 0x0

    .line 301
    :cond_1a
    :goto_13
    const-wide/16 v15, 0x100

    .line 302
    .line 303
    and-long/2addr v15, v2

    .line 304
    cmp-long v15, v15, v22

    .line 305
    .line 306
    if-eqz v15, :cond_1b

    .line 307
    .line 308
    iget-object v15, v1, Lq8/S6;->X:Lcom/apple/android/music/common/views/AutosizeTextView;

    .line 309
    .line 310
    move-wide/from16 v16, v12

    .line 311
    .line 312
    iget-object v12, v1, Lq8/T6;->e0:LU8/b;

    .line 313
    .line 314
    invoke-virtual {v15, v12}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 315
    .line 316
    .line 317
    goto :goto_14

    .line 318
    :cond_1b
    move-wide/from16 v16, v12

    .line 319
    .line 320
    :goto_14
    if-eqz v10, :cond_1c

    .line 321
    .line 322
    iget-object v10, v1, Lq8/S6;->X:Lcom/apple/android/music/common/views/AutosizeTextView;

    .line 323
    .line 324
    invoke-static {v10, v11}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 325
    .line 326
    .line 327
    :cond_1c
    and-long v10, v2, v16

    .line 328
    .line 329
    cmp-long v10, v10, v22

    .line 330
    .line 331
    if-eqz v10, :cond_1d

    .line 332
    .line 333
    iget-object v10, v1, Lq8/S6;->X:Lcom/apple/android/music/common/views/AutosizeTextView;

    .line 334
    .line 335
    invoke-virtual {v10, v8}, Landroid/view/View;->setVisibility(I)V

    .line 336
    .line 337
    .line 338
    :cond_1d
    and-long v2, v2, v25

    .line 339
    .line 340
    cmp-long v2, v2, v22

    .line 341
    .line 342
    if-eqz v2, :cond_1f

    .line 343
    .line 344
    sget v2, Landroidx/databinding/ViewDataBinding;->L:I

    .line 345
    .line 346
    const/4 v3, 0x4

    .line 347
    if-lt v2, v3, :cond_1e

    .line 348
    .line 349
    iget-object v2, v1, Lq8/S6;->Y:Lcom/apple/android/music/common/views/CustomTextView;

    .line 350
    .line 351
    invoke-virtual {v2, v4}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 352
    .line 353
    .line 354
    :cond_1e
    iget-object v2, v1, Lq8/S6;->Y:Lcom/apple/android/music/common/views/CustomTextView;

    .line 355
    .line 356
    invoke-static {v2, v0}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 357
    .line 358
    .line 359
    iget-object v0, v1, Lq8/S6;->Z:Landroid/widget/LinearLayout;

    .line 360
    .line 361
    invoke-virtual {v0, v5}, Landroid/view/View;->setVisibility(I)V

    .line 362
    .line 363
    .line 364
    :cond_1f
    if-eqz v9, :cond_20

    .line 365
    .line 366
    iget-object v0, v1, Lq8/S6;->Z:Landroid/widget/LinearLayout;

    .line 367
    .line 368
    invoke-static {v0, v7}, LI2/f;->d(Landroid/view/View;F)V

    .line 369
    .line 370
    .line 371
    iget-object v0, v1, Lq8/S6;->Z:Landroid/widget/LinearLayout;

    .line 372
    .line 373
    invoke-static {v0, v7}, LI2/f;->e(Landroid/view/View;F)V

    .line 374
    .line 375
    .line 376
    :cond_20
    if-eqz v14, :cond_21

    .line 377
    .line 378
    iget-object v0, v1, Lq8/S6;->Z:Landroid/widget/LinearLayout;

    .line 379
    .line 380
    new-instance v1, Landroid/graphics/drawable/ColorDrawable;

    .line 381
    .line 382
    invoke-direct {v1, v6}, Landroid/graphics/drawable/ColorDrawable;-><init>(I)V

    .line 383
    .line 384
    .line 385
    invoke-virtual {v0, v1}, Landroid/view/View;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 386
    .line 387
    .line 388
    :cond_21
    return-void

    .line 389
    :catchall_0
    move-exception v0

    .line 390
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 391
    throw v0
.end method

.method public final o0(I)V
    .locals 4

    .line 1
    iput p1, p0, Lq8/S6;->d0:I

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/T6;->f0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x8

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/T6;->f0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    const/16 p1, 0x25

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

.method public final p0(Lcom/apple/android/music/model/CollectionItemView;)V
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, v0, p1}, Landroidx/databinding/ViewDataBinding;->n0(ILandroidx/databinding/h;)V

    .line 3
    .line 4
    .line 5
    iput-object p1, p0, Lq8/S6;->a0:Lcom/apple/android/music/model/CollectionItemView;

    .line 6
    .line 7
    monitor-enter p0

    .line 8
    :try_start_0
    iget-wide v0, p0, Lq8/T6;->f0:J

    .line 9
    .line 10
    const-wide/16 v2, 0x1

    .line 11
    .line 12
    or-long/2addr v0, v2

    .line 13
    iput-wide v0, p0, Lq8/T6;->f0:J

    .line 14
    .line 15
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 16
    const/16 p1, 0x5c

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

.method public final q0(Lcom/apple/android/music/common/R0;)V
    .locals 4

    .line 1
    iput-object p1, p0, Lq8/S6;->b0:Lcom/apple/android/music/common/R0;

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/T6;->f0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x10

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/T6;->f0:J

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

.method public final r0(F)V
    .locals 4

    .line 1
    iput p1, p0, Lq8/S6;->c0:F

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/T6;->f0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x20

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/T6;->f0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    const/16 p1, 0x118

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
    iget-wide v0, p0, Lq8/T6;->f0:J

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
    const-wide/16 v0, 0x100

    .line 3
    .line 4
    :try_start_0
    iput-wide v0, p0, Lq8/T6;->f0:J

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
