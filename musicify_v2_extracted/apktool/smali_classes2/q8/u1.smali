.class public final Lq8/u1;
.super Lq8/t1;
.source "MusicApp"


# static fields
.field public static final g0:Landroidx/databinding/ViewDataBinding$f;


# instance fields
.field public f0:J


# direct methods
.method static constructor <clinit>()V
    .locals 6

    .line 1
    new-instance v0, Landroidx/databinding/ViewDataBinding$f;

    .line 2
    .line 3
    const/4 v1, 0x5

    .line 4
    invoke-direct {v0, v1}, Landroidx/databinding/ViewDataBinding$f;-><init>(I)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lq8/u1;->g0:Landroidx/databinding/ViewDataBinding$f;

    .line 8
    .line 9
    const-string v1, "button_b_knockout"

    .line 10
    .line 11
    const-string v2, "button_b"

    .line 12
    .line 13
    filled-new-array {v1, v1, v2, v2}, [Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    const/4 v2, 0x1

    .line 18
    const/4 v3, 0x2

    .line 19
    const/4 v4, 0x3

    .line 20
    const/4 v5, 0x4

    .line 21
    filled-new-array {v2, v3, v4, v5}, [I

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    const v3, 0x7f0d0159

    .line 26
    .line 27
    .line 28
    const v4, 0x7f0d0158

    .line 29
    .line 30
    .line 31
    filled-new-array {v3, v3, v4, v4}, [I

    .line 32
    .line 33
    .line 34
    move-result-object v3

    .line 35
    const/4 v4, 0x0

    .line 36
    invoke-virtual {v0, v4, v1, v2, v3}, Landroidx/databinding/ViewDataBinding$f;->a(I[Ljava/lang/String;[I[I)V

    .line 37
    .line 38
    .line 39
    return-void
.end method


# virtual methods
.method public final S(IILjava/lang/Object;)Z
    .locals 3

    .line 1
    const/4 v0, 0x1

    .line 2
    if-eqz p1, :cond_3

    .line 3
    .line 4
    if-eq p1, v0, :cond_2

    .line 5
    .line 6
    const/4 v1, 0x2

    .line 7
    if-eq p1, v1, :cond_1

    .line 8
    .line 9
    const/4 v1, 0x3

    .line 10
    if-eq p1, v1, :cond_0

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    check-cast p3, Lq8/h1;

    .line 14
    .line 15
    if-nez p2, :cond_4

    .line 16
    .line 17
    monitor-enter p0

    .line 18
    :try_start_0
    iget-wide p1, p0, Lq8/u1;->f0:J

    .line 19
    .line 20
    const-wide/16 v1, 0x8

    .line 21
    .line 22
    or-long/2addr p1, v1

    .line 23
    iput-wide p1, p0, Lq8/u1;->f0:J

    .line 24
    .line 25
    monitor-exit p0

    .line 26
    return v0

    .line 27
    :catchall_0
    move-exception p1

    .line 28
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 29
    throw p1

    .line 30
    :cond_1
    check-cast p3, Lq8/f1;

    .line 31
    .line 32
    if-nez p2, :cond_4

    .line 33
    .line 34
    monitor-enter p0

    .line 35
    :try_start_1
    iget-wide p1, p0, Lq8/u1;->f0:J

    .line 36
    .line 37
    const-wide/16 v1, 0x4

    .line 38
    .line 39
    or-long/2addr p1, v1

    .line 40
    iput-wide p1, p0, Lq8/u1;->f0:J

    .line 41
    .line 42
    monitor-exit p0

    .line 43
    return v0

    .line 44
    :catchall_1
    move-exception p1

    .line 45
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 46
    throw p1

    .line 47
    :cond_2
    check-cast p3, Lq8/f1;

    .line 48
    .line 49
    if-nez p2, :cond_4

    .line 50
    .line 51
    monitor-enter p0

    .line 52
    :try_start_2
    iget-wide p1, p0, Lq8/u1;->f0:J

    .line 53
    .line 54
    const-wide/16 v1, 0x2

    .line 55
    .line 56
    or-long/2addr p1, v1

    .line 57
    iput-wide p1, p0, Lq8/u1;->f0:J

    .line 58
    .line 59
    monitor-exit p0

    .line 60
    return v0

    .line 61
    :catchall_2
    move-exception p1

    .line 62
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 63
    throw p1

    .line 64
    :cond_3
    check-cast p3, Lq8/h1;

    .line 65
    .line 66
    if-nez p2, :cond_4

    .line 67
    .line 68
    monitor-enter p0

    .line 69
    :try_start_3
    iget-wide p1, p0, Lq8/u1;->f0:J

    .line 70
    .line 71
    const-wide/16 v1, 0x1

    .line 72
    .line 73
    or-long/2addr p1, v1

    .line 74
    iput-wide p1, p0, Lq8/u1;->f0:J

    .line 75
    .line 76
    monitor-exit p0

    .line 77
    return v0

    .line 78
    :catchall_3
    move-exception p1

    .line 79
    monitor-exit p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_3

    .line 80
    throw p1

    .line 81
    :cond_4
    :goto_0
    const/4 p0, 0x0

    .line 82
    return p0
.end method

.method public final g0(Landroidx/lifecycle/C;)V
    .locals 1

    .line 1
    invoke-super {p0, p1}, Landroidx/databinding/ViewDataBinding;->g0(Landroidx/lifecycle/C;)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lq8/t1;->Z:Lq8/h1;

    .line 5
    .line 6
    invoke-virtual {v0, p1}, Landroidx/databinding/ViewDataBinding;->g0(Landroidx/lifecycle/C;)V

    .line 7
    .line 8
    .line 9
    iget-object v0, p0, Lq8/t1;->b0:Lq8/h1;

    .line 10
    .line 11
    invoke-virtual {v0, p1}, Landroidx/databinding/ViewDataBinding;->g0(Landroidx/lifecycle/C;)V

    .line 12
    .line 13
    .line 14
    iget-object v0, p0, Lq8/t1;->Y:Lq8/f1;

    .line 15
    .line 16
    invoke-virtual {v0, p1}, Landroidx/databinding/ViewDataBinding;->g0(Landroidx/lifecycle/C;)V

    .line 17
    .line 18
    .line 19
    iget-object p0, p0, Lq8/t1;->a0:Lq8/f1;

    .line 20
    .line 21
    invoke-virtual {p0, p1}, Landroidx/databinding/ViewDataBinding;->g0(Landroidx/lifecycle/C;)V

    .line 22
    .line 23
    .line 24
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
    const/16 v0, 0x5f

    .line 13
    .line 14
    if-ne v0, p1, :cond_1

    .line 15
    .line 16
    check-cast p2, Lcom/apple/android/music/common/R0;

    .line 17
    .line 18
    invoke-virtual {p0, p2}, Lq8/u1;->o0(Lcom/apple/android/music/common/R0;)V

    .line 19
    .line 20
    .line 21
    return v1

    .line 22
    :cond_1
    const/16 v0, 0x1c9

    .line 23
    .line 24
    if-ne v0, p1, :cond_2

    .line 25
    .line 26
    check-cast p2, Ljava/lang/Boolean;

    .line 27
    .line 28
    invoke-virtual {p0, p2}, Lq8/u1;->r0(Ljava/lang/Boolean;)V

    .line 29
    .line 30
    .line 31
    return v1

    .line 32
    :cond_2
    const/16 v0, 0xd3

    .line 33
    .line 34
    if-ne v0, p1, :cond_3

    .line 35
    .line 36
    check-cast p2, Ljava/lang/Boolean;

    .line 37
    .line 38
    invoke-virtual {p0, p2}, Lq8/u1;->p0(Ljava/lang/Boolean;)V

    .line 39
    .line 40
    .line 41
    return v1

    .line 42
    :cond_3
    const/16 v0, 0x107

    .line 43
    .line 44
    if-ne v0, p1, :cond_4

    .line 45
    .line 46
    check-cast p2, Ljava/lang/Boolean;

    .line 47
    .line 48
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 49
    .line 50
    .line 51
    move-result p1

    .line 52
    invoke-virtual {p0, p1}, Lq8/u1;->q0(Z)V

    .line 53
    .line 54
    .line 55
    return v1

    .line 56
    :cond_4
    const/4 p0, 0x0

    .line 57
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
    iget-wide v2, v1, Lq8/u1;->f0:J

    .line 5
    .line 6
    const-wide/16 v4, 0x0

    .line 7
    .line 8
    iput-wide v4, v1, Lq8/u1;->f0:J

    .line 9
    .line 10
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    iget-object v0, v1, Lq8/t1;->c0:Lcom/apple/android/music/common/R0;

    .line 12
    .line 13
    iget-object v6, v1, Lq8/t1;->e0:Ljava/lang/Boolean;

    .line 14
    .line 15
    iget-object v7, v1, Lq8/t1;->d0:Ljava/lang/Boolean;

    .line 16
    .line 17
    const-wide/16 v8, 0x240

    .line 18
    .line 19
    and-long v10, v2, v8

    .line 20
    .line 21
    cmp-long v10, v10, v4

    .line 22
    .line 23
    const-wide/32 v11, 0x2000800

    .line 24
    .line 25
    .line 26
    const/4 v13, 0x1

    .line 27
    const/4 v14, 0x0

    .line 28
    if-eqz v10, :cond_2

    .line 29
    .line 30
    if-eqz v6, :cond_0

    .line 31
    .line 32
    move v15, v13

    .line 33
    goto :goto_0

    .line 34
    :cond_0
    move v15, v14

    .line 35
    :goto_0
    if-eqz v10, :cond_3

    .line 36
    .line 37
    if-eqz v15, :cond_1

    .line 38
    .line 39
    or-long/2addr v2, v11

    .line 40
    goto :goto_1

    .line 41
    :cond_1
    const-wide/32 v16, 0x1000400

    .line 42
    .line 43
    .line 44
    or-long v2, v2, v16

    .line 45
    .line 46
    goto :goto_1

    .line 47
    :cond_2
    move v15, v14

    .line 48
    :cond_3
    :goto_1
    const-wide/16 v16, 0x280

    .line 49
    .line 50
    and-long v18, v2, v16

    .line 51
    .line 52
    cmp-long v10, v18, v4

    .line 53
    .line 54
    const-wide/32 v18, 0x101000

    .line 55
    .line 56
    .line 57
    if-eqz v10, :cond_6

    .line 58
    .line 59
    if-nez v7, :cond_4

    .line 60
    .line 61
    goto :goto_2

    .line 62
    :cond_4
    move v13, v14

    .line 63
    :goto_2
    if-eqz v10, :cond_7

    .line 64
    .line 65
    if-eqz v13, :cond_5

    .line 66
    .line 67
    const-wide/32 v20, 0x202000

    .line 68
    .line 69
    .line 70
    or-long v2, v2, v20

    .line 71
    .line 72
    goto :goto_3

    .line 73
    :cond_5
    or-long v2, v2, v18

    .line 74
    .line 75
    goto :goto_3

    .line 76
    :cond_6
    move v13, v14

    .line 77
    :cond_7
    :goto_3
    and-long v10, v2, v11

    .line 78
    .line 79
    cmp-long v10, v10, v4

    .line 80
    .line 81
    const/16 v11, 0x8

    .line 82
    .line 83
    if-eqz v10, :cond_f

    .line 84
    .line 85
    invoke-static {v6}, Landroidx/databinding/ViewDataBinding;->f0(Ljava/lang/Boolean;)Z

    .line 86
    .line 87
    .line 88
    move-result v6

    .line 89
    const-wide/32 v20, 0x2000000

    .line 90
    .line 91
    .line 92
    and-long v22, v2, v20

    .line 93
    .line 94
    cmp-long v10, v22, v4

    .line 95
    .line 96
    if-eqz v10, :cond_9

    .line 97
    .line 98
    if-eqz v6, :cond_8

    .line 99
    .line 100
    const-wide/32 v22, 0x20000

    .line 101
    .line 102
    .line 103
    :goto_4
    or-long v2, v2, v22

    .line 104
    .line 105
    goto :goto_5

    .line 106
    :cond_8
    const-wide/32 v22, 0x10000

    .line 107
    .line 108
    .line 109
    goto :goto_4

    .line 110
    :cond_9
    :goto_5
    const-wide/16 v22, 0x800

    .line 111
    .line 112
    and-long v24, v2, v22

    .line 113
    .line 114
    cmp-long v10, v24, v4

    .line 115
    .line 116
    if-eqz v10, :cond_b

    .line 117
    .line 118
    if-eqz v6, :cond_a

    .line 119
    .line 120
    const-wide/32 v24, 0x800000

    .line 121
    .line 122
    .line 123
    :goto_6
    or-long v2, v2, v24

    .line 124
    .line 125
    goto :goto_7

    .line 126
    :cond_a
    const-wide/32 v24, 0x400000

    .line 127
    .line 128
    .line 129
    goto :goto_6

    .line 130
    :cond_b
    :goto_7
    and-long v20, v2, v20

    .line 131
    .line 132
    cmp-long v10, v20, v4

    .line 133
    .line 134
    if-eqz v10, :cond_d

    .line 135
    .line 136
    if-eqz v6, :cond_c

    .line 137
    .line 138
    goto :goto_8

    .line 139
    :cond_c
    move v10, v11

    .line 140
    goto :goto_9

    .line 141
    :cond_d
    :goto_8
    move v10, v14

    .line 142
    :goto_9
    and-long v20, v2, v22

    .line 143
    .line 144
    cmp-long v12, v20, v4

    .line 145
    .line 146
    if-eqz v12, :cond_e

    .line 147
    .line 148
    if-eqz v6, :cond_e

    .line 149
    .line 150
    move v6, v11

    .line 151
    goto :goto_a

    .line 152
    :cond_e
    move v6, v14

    .line 153
    goto :goto_a

    .line 154
    :cond_f
    move v6, v14

    .line 155
    move v10, v6

    .line 156
    :goto_a
    and-long v18, v2, v18

    .line 157
    .line 158
    cmp-long v12, v18, v4

    .line 159
    .line 160
    const/16 v18, 0x0

    .line 161
    .line 162
    if-eqz v12, :cond_18

    .line 163
    .line 164
    invoke-static {v7}, Landroidx/databinding/ViewDataBinding;->f0(Ljava/lang/Boolean;)Z

    .line 165
    .line 166
    .line 167
    move-result v12

    .line 168
    const-wide/16 v19, 0x1000

    .line 169
    .line 170
    and-long v21, v2, v19

    .line 171
    .line 172
    cmp-long v21, v21, v4

    .line 173
    .line 174
    if-eqz v21, :cond_11

    .line 175
    .line 176
    if-eqz v12, :cond_10

    .line 177
    .line 178
    const-wide/32 v21, 0x8000

    .line 179
    .line 180
    .line 181
    :goto_b
    or-long v2, v2, v21

    .line 182
    .line 183
    goto :goto_c

    .line 184
    :cond_10
    const-wide/16 v21, 0x4000

    .line 185
    .line 186
    goto :goto_b

    .line 187
    :cond_11
    :goto_c
    const-wide/32 v21, 0x100000

    .line 188
    .line 189
    .line 190
    and-long v23, v2, v21

    .line 191
    .line 192
    cmp-long v23, v23, v4

    .line 193
    .line 194
    if-eqz v23, :cond_13

    .line 195
    .line 196
    if-eqz v12, :cond_12

    .line 197
    .line 198
    const-wide/32 v23, 0x80000

    .line 199
    .line 200
    .line 201
    :goto_d
    or-long v2, v2, v23

    .line 202
    .line 203
    goto :goto_e

    .line 204
    :cond_12
    const-wide/32 v23, 0x40000

    .line 205
    .line 206
    .line 207
    goto :goto_d

    .line 208
    :cond_13
    :goto_e
    and-long v19, v2, v19

    .line 209
    .line 210
    cmp-long v19, v19, v4

    .line 211
    .line 212
    if-eqz v19, :cond_15

    .line 213
    .line 214
    if-eqz v12, :cond_14

    .line 215
    .line 216
    move-wide/from16 v19, v4

    .line 217
    .line 218
    iget-object v4, v1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 219
    .line 220
    invoke-virtual {v4}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 221
    .line 222
    .line 223
    move-result-object v4

    .line 224
    const v5, 0x7f0803b3

    .line 225
    .line 226
    .line 227
    :goto_f
    invoke-static {v4, v5}, LBj/a;->f(Landroid/content/Context;I)Landroid/graphics/drawable/Drawable;

    .line 228
    .line 229
    .line 230
    move-result-object v4

    .line 231
    goto :goto_10

    .line 232
    :cond_14
    move-wide/from16 v19, v4

    .line 233
    .line 234
    iget-object v4, v1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 235
    .line 236
    invoke-virtual {v4}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 237
    .line 238
    .line 239
    move-result-object v4

    .line 240
    const v5, 0x7f0803b5

    .line 241
    .line 242
    .line 243
    goto :goto_f

    .line 244
    :cond_15
    move-wide/from16 v19, v4

    .line 245
    .line 246
    move-object/from16 v4, v18

    .line 247
    .line 248
    :goto_10
    and-long v21, v2, v21

    .line 249
    .line 250
    cmp-long v5, v21, v19

    .line 251
    .line 252
    if-eqz v5, :cond_17

    .line 253
    .line 254
    if-eqz v12, :cond_16

    .line 255
    .line 256
    iget-object v5, v1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 257
    .line 258
    invoke-virtual {v5}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 259
    .line 260
    .line 261
    move-result-object v5

    .line 262
    const v12, 0x7f0803b9

    .line 263
    .line 264
    .line 265
    :goto_11
    invoke-static {v5, v12}, LBj/a;->f(Landroid/content/Context;I)Landroid/graphics/drawable/Drawable;

    .line 266
    .line 267
    .line 268
    move-result-object v5

    .line 269
    goto :goto_12

    .line 270
    :cond_16
    iget-object v5, v1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 271
    .line 272
    invoke-virtual {v5}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 273
    .line 274
    .line 275
    move-result-object v5

    .line 276
    const v12, 0x7f0803bb

    .line 277
    .line 278
    .line 279
    goto :goto_11

    .line 280
    :cond_17
    move-object/from16 v5, v18

    .line 281
    .line 282
    goto :goto_12

    .line 283
    :cond_18
    move-wide/from16 v19, v4

    .line 284
    .line 285
    move-object/from16 v4, v18

    .line 286
    .line 287
    move-object v5, v4

    .line 288
    :goto_12
    and-long/2addr v8, v2

    .line 289
    cmp-long v8, v8, v19

    .line 290
    .line 291
    if-eqz v8, :cond_1b

    .line 292
    .line 293
    if-eqz v15, :cond_19

    .line 294
    .line 295
    move v14, v6

    .line 296
    :cond_19
    if-eqz v15, :cond_1a

    .line 297
    .line 298
    goto :goto_13

    .line 299
    :cond_1a
    move v10, v11

    .line 300
    goto :goto_13

    .line 301
    :cond_1b
    move v10, v14

    .line 302
    :goto_13
    and-long v11, v2, v16

    .line 303
    .line 304
    cmp-long v6, v11, v19

    .line 305
    .line 306
    if-eqz v6, :cond_1e

    .line 307
    .line 308
    if-eqz v13, :cond_1c

    .line 309
    .line 310
    iget-object v4, v1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 311
    .line 312
    invoke-virtual {v4}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 313
    .line 314
    .line 315
    move-result-object v4

    .line 316
    const v9, 0x7f0803b2

    .line 317
    .line 318
    .line 319
    invoke-static {v4, v9}, LBj/a;->f(Landroid/content/Context;I)Landroid/graphics/drawable/Drawable;

    .line 320
    .line 321
    .line 322
    move-result-object v4

    .line 323
    :cond_1c
    move-object/from16 v18, v4

    .line 324
    .line 325
    if-eqz v13, :cond_1d

    .line 326
    .line 327
    iget-object v4, v1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 328
    .line 329
    invoke-virtual {v4}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 330
    .line 331
    .line 332
    move-result-object v4

    .line 333
    const v5, 0x7f0803b8

    .line 334
    .line 335
    .line 336
    invoke-static {v4, v5}, LBj/a;->f(Landroid/content/Context;I)Landroid/graphics/drawable/Drawable;

    .line 337
    .line 338
    .line 339
    move-result-object v4

    .line 340
    goto :goto_14

    .line 341
    :cond_1d
    move-object v4, v5

    .line 342
    :goto_14
    move-object v5, v4

    .line 343
    move-object/from16 v4, v18

    .line 344
    .line 345
    goto :goto_15

    .line 346
    :cond_1e
    move-object/from16 v4, v18

    .line 347
    .line 348
    move-object v5, v4

    .line 349
    :goto_15
    if-eqz v8, :cond_1f

    .line 350
    .line 351
    iget-object v8, v1, Lq8/t1;->Y:Lq8/f1;

    .line 352
    .line 353
    iget-object v8, v8, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 354
    .line 355
    invoke-virtual {v8, v14}, Landroid/view/View;->setVisibility(I)V

    .line 356
    .line 357
    .line 358
    iget-object v8, v1, Lq8/t1;->Z:Lq8/h1;

    .line 359
    .line 360
    iget-object v8, v8, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 361
    .line 362
    invoke-virtual {v8, v10}, Landroid/view/View;->setVisibility(I)V

    .line 363
    .line 364
    .line 365
    iget-object v8, v1, Lq8/t1;->a0:Lq8/f1;

    .line 366
    .line 367
    iget-object v8, v8, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 368
    .line 369
    invoke-virtual {v8, v14}, Landroid/view/View;->setVisibility(I)V

    .line 370
    .line 371
    .line 372
    iget-object v8, v1, Lq8/t1;->b0:Lq8/h1;

    .line 373
    .line 374
    iget-object v8, v8, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 375
    .line 376
    invoke-virtual {v8, v10}, Landroid/view/View;->setVisibility(I)V

    .line 377
    .line 378
    .line 379
    :cond_1f
    if-eqz v6, :cond_20

    .line 380
    .line 381
    iget-object v6, v1, Lq8/t1;->Y:Lq8/f1;

    .line 382
    .line 383
    invoke-virtual {v6, v4}, Lq8/f1;->p0(Landroid/graphics/drawable/Drawable;)V

    .line 384
    .line 385
    .line 386
    iget-object v4, v1, Lq8/t1;->Y:Lq8/f1;

    .line 387
    .line 388
    invoke-virtual {v4, v7}, Lq8/f1;->s0(Ljava/lang/Boolean;)V

    .line 389
    .line 390
    .line 391
    iget-object v4, v1, Lq8/t1;->Z:Lq8/h1;

    .line 392
    .line 393
    invoke-virtual {v4, v7}, Lq8/h1;->s0(Ljava/lang/Boolean;)V

    .line 394
    .line 395
    .line 396
    iget-object v4, v1, Lq8/t1;->a0:Lq8/f1;

    .line 397
    .line 398
    invoke-virtual {v4, v5}, Lq8/f1;->p0(Landroid/graphics/drawable/Drawable;)V

    .line 399
    .line 400
    .line 401
    iget-object v4, v1, Lq8/t1;->a0:Lq8/f1;

    .line 402
    .line 403
    invoke-virtual {v4, v7}, Lq8/f1;->s0(Ljava/lang/Boolean;)V

    .line 404
    .line 405
    .line 406
    iget-object v4, v1, Lq8/t1;->b0:Lq8/h1;

    .line 407
    .line 408
    invoke-virtual {v4, v7}, Lq8/h1;->s0(Ljava/lang/Boolean;)V

    .line 409
    .line 410
    .line 411
    :cond_20
    const-wide/16 v4, 0x200

    .line 412
    .line 413
    and-long/2addr v4, v2

    .line 414
    cmp-long v4, v4, v19

    .line 415
    .line 416
    if-eqz v4, :cond_21

    .line 417
    .line 418
    iget-object v4, v1, Lq8/t1;->Y:Lq8/f1;

    .line 419
    .line 420
    sget-object v5, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 421
    .line 422
    invoke-virtual {v4, v5}, Lq8/f1;->t0(Ljava/lang/Boolean;)V

    .line 423
    .line 424
    .line 425
    iget-object v4, v1, Lq8/t1;->Y:Lq8/f1;

    .line 426
    .line 427
    iget-object v6, v1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 428
    .line 429
    invoke-virtual {v6}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 430
    .line 431
    .line 432
    move-result-object v6

    .line 433
    const v7, 0x7f1407d1

    .line 434
    .line 435
    .line 436
    invoke-virtual {v6, v7}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 437
    .line 438
    .line 439
    move-result-object v6

    .line 440
    invoke-virtual {v4, v6}, Lq8/f1;->q0(Ljava/lang/String;)V

    .line 441
    .line 442
    .line 443
    iget-object v4, v1, Lq8/t1;->Y:Lq8/f1;

    .line 444
    .line 445
    iget-object v6, v1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 446
    .line 447
    invoke-virtual {v6}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 448
    .line 449
    .line 450
    move-result-object v6

    .line 451
    invoke-virtual {v6, v7}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 452
    .line 453
    .line 454
    move-result-object v6

    .line 455
    invoke-virtual {v4, v6}, Lq8/f1;->o0(Ljava/lang/String;)V

    .line 456
    .line 457
    .line 458
    iget-object v4, v1, Lq8/t1;->Z:Lq8/h1;

    .line 459
    .line 460
    iget-object v6, v1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 461
    .line 462
    invoke-virtual {v6}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 463
    .line 464
    .line 465
    move-result-object v6

    .line 466
    const v8, 0x7f0803b4

    .line 467
    .line 468
    .line 469
    invoke-static {v6, v8}, LBj/a;->f(Landroid/content/Context;I)Landroid/graphics/drawable/Drawable;

    .line 470
    .line 471
    .line 472
    move-result-object v6

    .line 473
    invoke-virtual {v4, v6}, Lq8/h1;->p0(Landroid/graphics/drawable/Drawable;)V

    .line 474
    .line 475
    .line 476
    iget-object v4, v1, Lq8/t1;->Z:Lq8/h1;

    .line 477
    .line 478
    invoke-virtual {v4, v5}, Lq8/h1;->t0(Ljava/lang/Boolean;)V

    .line 479
    .line 480
    .line 481
    iget-object v4, v1, Lq8/t1;->Z:Lq8/h1;

    .line 482
    .line 483
    iget-object v5, v1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 484
    .line 485
    invoke-virtual {v5}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 486
    .line 487
    .line 488
    move-result-object v5

    .line 489
    invoke-virtual {v5, v7}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 490
    .line 491
    .line 492
    move-result-object v5

    .line 493
    invoke-virtual {v4, v5}, Lq8/h1;->q0(Ljava/lang/String;)V

    .line 494
    .line 495
    .line 496
    iget-object v4, v1, Lq8/t1;->Z:Lq8/h1;

    .line 497
    .line 498
    iget-object v5, v1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 499
    .line 500
    invoke-virtual {v5}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 501
    .line 502
    .line 503
    move-result-object v5

    .line 504
    invoke-virtual {v5, v7}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 505
    .line 506
    .line 507
    move-result-object v5

    .line 508
    invoke-virtual {v4, v5}, Lq8/h1;->o0(Ljava/lang/String;)V

    .line 509
    .line 510
    .line 511
    iget-object v4, v1, Lq8/t1;->a0:Lq8/f1;

    .line 512
    .line 513
    iget-object v5, v1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 514
    .line 515
    invoke-virtual {v5}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 516
    .line 517
    .line 518
    move-result-object v5

    .line 519
    const v6, 0x7f140a0e

    .line 520
    .line 521
    .line 522
    invoke-virtual {v5, v6}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 523
    .line 524
    .line 525
    move-result-object v5

    .line 526
    invoke-virtual {v4, v5}, Lq8/f1;->q0(Ljava/lang/String;)V

    .line 527
    .line 528
    .line 529
    iget-object v4, v1, Lq8/t1;->a0:Lq8/f1;

    .line 530
    .line 531
    sget-object v5, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 532
    .line 533
    invoke-virtual {v4, v5}, Lq8/f1;->t0(Ljava/lang/Boolean;)V

    .line 534
    .line 535
    .line 536
    iget-object v4, v1, Lq8/t1;->a0:Lq8/f1;

    .line 537
    .line 538
    iget-object v7, v1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 539
    .line 540
    invoke-virtual {v7}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 541
    .line 542
    .line 543
    move-result-object v7

    .line 544
    const v8, 0x7f1407da

    .line 545
    .line 546
    .line 547
    invoke-virtual {v7, v8}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 548
    .line 549
    .line 550
    move-result-object v7

    .line 551
    invoke-virtual {v4, v7}, Lq8/f1;->o0(Ljava/lang/String;)V

    .line 552
    .line 553
    .line 554
    iget-object v4, v1, Lq8/t1;->b0:Lq8/h1;

    .line 555
    .line 556
    iget-object v7, v1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 557
    .line 558
    invoke-virtual {v7}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 559
    .line 560
    .line 561
    move-result-object v7

    .line 562
    const v9, 0x7f0803ba

    .line 563
    .line 564
    .line 565
    invoke-static {v7, v9}, LBj/a;->f(Landroid/content/Context;I)Landroid/graphics/drawable/Drawable;

    .line 566
    .line 567
    .line 568
    move-result-object v7

    .line 569
    invoke-virtual {v4, v7}, Lq8/h1;->p0(Landroid/graphics/drawable/Drawable;)V

    .line 570
    .line 571
    .line 572
    iget-object v4, v1, Lq8/t1;->b0:Lq8/h1;

    .line 573
    .line 574
    iget-object v7, v1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 575
    .line 576
    invoke-virtual {v7}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 577
    .line 578
    .line 579
    move-result-object v7

    .line 580
    invoke-virtual {v7, v6}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 581
    .line 582
    .line 583
    move-result-object v6

    .line 584
    invoke-virtual {v4, v6}, Lq8/h1;->q0(Ljava/lang/String;)V

    .line 585
    .line 586
    .line 587
    iget-object v4, v1, Lq8/t1;->b0:Lq8/h1;

    .line 588
    .line 589
    invoke-virtual {v4, v5}, Lq8/h1;->t0(Ljava/lang/Boolean;)V

    .line 590
    .line 591
    .line 592
    iget-object v4, v1, Lq8/t1;->b0:Lq8/h1;

    .line 593
    .line 594
    iget-object v5, v1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 595
    .line 596
    invoke-virtual {v5}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 597
    .line 598
    .line 599
    move-result-object v5

    .line 600
    invoke-virtual {v5, v8}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 601
    .line 602
    .line 603
    move-result-object v5

    .line 604
    invoke-virtual {v4, v5}, Lq8/h1;->o0(Ljava/lang/String;)V

    .line 605
    .line 606
    .line 607
    :cond_21
    const-wide/16 v4, 0x220

    .line 608
    .line 609
    and-long/2addr v4, v2

    .line 610
    cmp-long v4, v4, v19

    .line 611
    .line 612
    if-eqz v4, :cond_22

    .line 613
    .line 614
    iget-object v4, v1, Lq8/t1;->Y:Lq8/f1;

    .line 615
    .line 616
    invoke-virtual {v4, v0}, Lq8/f1;->r0(Lcom/apple/android/music/common/R0;)V

    .line 617
    .line 618
    .line 619
    iget-object v4, v1, Lq8/t1;->Z:Lq8/h1;

    .line 620
    .line 621
    invoke-virtual {v4, v0}, Lq8/h1;->r0(Lcom/apple/android/music/common/R0;)V

    .line 622
    .line 623
    .line 624
    iget-object v4, v1, Lq8/t1;->a0:Lq8/f1;

    .line 625
    .line 626
    invoke-virtual {v4, v0}, Lq8/f1;->r0(Lcom/apple/android/music/common/R0;)V

    .line 627
    .line 628
    .line 629
    iget-object v4, v1, Lq8/t1;->b0:Lq8/h1;

    .line 630
    .line 631
    invoke-virtual {v4, v0}, Lq8/h1;->r0(Lcom/apple/android/music/common/R0;)V

    .line 632
    .line 633
    .line 634
    :cond_22
    const-wide/16 v4, 0x300

    .line 635
    .line 636
    and-long/2addr v2, v4

    .line 637
    cmp-long v0, v2, v19

    .line 638
    .line 639
    if-eqz v0, :cond_23

    .line 640
    .line 641
    iget-object v0, v1, Lq8/t1;->Y:Lq8/f1;

    .line 642
    .line 643
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 644
    .line 645
    .line 646
    iget-object v0, v1, Lq8/t1;->Z:Lq8/h1;

    .line 647
    .line 648
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 649
    .line 650
    .line 651
    iget-object v0, v1, Lq8/t1;->a0:Lq8/f1;

    .line 652
    .line 653
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 654
    .line 655
    .line 656
    iget-object v0, v1, Lq8/t1;->b0:Lq8/h1;

    .line 657
    .line 658
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 659
    .line 660
    .line 661
    :cond_23
    iget-object v0, v1, Lq8/t1;->Z:Lq8/h1;

    .line 662
    .line 663
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->m()V

    .line 664
    .line 665
    .line 666
    iget-object v0, v1, Lq8/t1;->b0:Lq8/h1;

    .line 667
    .line 668
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->m()V

    .line 669
    .line 670
    .line 671
    iget-object v0, v1, Lq8/t1;->Y:Lq8/f1;

    .line 672
    .line 673
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->m()V

    .line 674
    .line 675
    .line 676
    iget-object v0, v1, Lq8/t1;->a0:Lq8/f1;

    .line 677
    .line 678
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->m()V

    .line 679
    .line 680
    .line 681
    return-void

    .line 682
    :catchall_0
    move-exception v0

    .line 683
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 684
    throw v0
.end method

.method public final o0(Lcom/apple/android/music/common/R0;)V
    .locals 4

    .line 1
    iput-object p1, p0, Lq8/t1;->c0:Lcom/apple/android/music/common/R0;

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/u1;->f0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x20

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/u1;->f0:J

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

.method public final p0(Ljava/lang/Boolean;)V
    .locals 4

    .line 1
    iput-object p1, p0, Lq8/t1;->d0:Ljava/lang/Boolean;

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/u1;->f0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x80

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/u1;->f0:J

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

.method public final q0(Z)V
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-wide v0, p0, Lq8/u1;->f0:J

    .line 3
    .line 4
    const-wide/16 v2, 0x100

    .line 5
    .line 6
    or-long/2addr v0, v2

    .line 7
    iput-wide v0, p0, Lq8/u1;->f0:J

    .line 8
    .line 9
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 10
    const/16 p1, 0x107

    .line 11
    .line 12
    invoke-virtual {p0, p1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 16
    .line 17
    .line 18
    return-void

    .line 19
    :catchall_0
    move-exception p1

    .line 20
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 21
    throw p1
.end method

.method public final r0(Ljava/lang/Boolean;)V
    .locals 4

    .line 1
    iput-object p1, p0, Lq8/t1;->e0:Ljava/lang/Boolean;

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/u1;->f0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x40

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/u1;->f0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    const/16 p1, 0x1c9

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
    iget-wide v0, p0, Lq8/u1;->f0:J

    .line 3
    .line 4
    const-wide/16 v2, 0x0

    .line 5
    .line 6
    cmp-long v0, v0, v2

    .line 7
    .line 8
    const/4 v1, 0x1

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    monitor-exit p0

    .line 12
    return v1

    .line 13
    :catchall_0
    move-exception v0

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 16
    iget-object v0, p0, Lq8/t1;->Z:Lq8/h1;

    .line 17
    .line 18
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->v()Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-eqz v0, :cond_1

    .line 23
    .line 24
    return v1

    .line 25
    :cond_1
    iget-object v0, p0, Lq8/t1;->b0:Lq8/h1;

    .line 26
    .line 27
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->v()Z

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    if-eqz v0, :cond_2

    .line 32
    .line 33
    return v1

    .line 34
    :cond_2
    iget-object v0, p0, Lq8/t1;->Y:Lq8/f1;

    .line 35
    .line 36
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->v()Z

    .line 37
    .line 38
    .line 39
    move-result v0

    .line 40
    if-eqz v0, :cond_3

    .line 41
    .line 42
    return v1

    .line 43
    :cond_3
    iget-object p0, p0, Lq8/t1;->a0:Lq8/f1;

    .line 44
    .line 45
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->v()Z

    .line 46
    .line 47
    .line 48
    move-result p0

    .line 49
    if-eqz p0, :cond_4

    .line 50
    .line 51
    return v1

    .line 52
    :cond_4
    const/4 p0, 0x0

    .line 53
    return p0

    .line 54
    :goto_0
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 55
    throw v0
.end method

.method public final x()V
    .locals 2

    .line 1
    monitor-enter p0

    .line 2
    const-wide/16 v0, 0x200

    .line 3
    .line 4
    :try_start_0
    iput-wide v0, p0, Lq8/u1;->f0:J

    .line 5
    .line 6
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 7
    iget-object v0, p0, Lq8/t1;->Z:Lq8/h1;

    .line 8
    .line 9
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->x()V

    .line 10
    .line 11
    .line 12
    iget-object v0, p0, Lq8/t1;->b0:Lq8/h1;

    .line 13
    .line 14
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->x()V

    .line 15
    .line 16
    .line 17
    iget-object v0, p0, Lq8/t1;->Y:Lq8/f1;

    .line 18
    .line 19
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->x()V

    .line 20
    .line 21
    .line 22
    iget-object v0, p0, Lq8/t1;->a0:Lq8/f1;

    .line 23
    .line 24
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->x()V

    .line 25
    .line 26
    .line 27
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 28
    .line 29
    .line 30
    return-void

    .line 31
    :catchall_0
    move-exception v0

    .line 32
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 33
    throw v0
.end method
