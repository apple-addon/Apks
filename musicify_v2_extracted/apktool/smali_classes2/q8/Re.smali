.class public final Lq8/Re;
.super Lq8/Qe;
.source "MusicApp"


# static fields
.field public static final o0:Landroid/util/SparseIntArray;


# instance fields
.field public n0:J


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
    sput-object v0, Lq8/Re;->o0:Landroid/util/SparseIntArray;

    .line 7
    .line 8
    const v1, 0x7f0a067d

    .line 9
    .line 10
    .line 11
    const/4 v2, 0x5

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
    const/4 v0, 0x1

    .line 2
    const/16 v1, 0xba

    .line 3
    .line 4
    if-ne v1, p1, :cond_0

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
    iput p1, p0, Lq8/Qe;->k0:F

    .line 13
    .line 14
    monitor-enter p0

    .line 15
    :try_start_0
    iget-wide p1, p0, Lq8/Re;->n0:J

    .line 16
    .line 17
    const-wide/16 v2, 0x1

    .line 18
    .line 19
    or-long/2addr p1, v2

    .line 20
    iput-wide p1, p0, Lq8/Re;->n0:J

    .line 21
    .line 22
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 23
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 27
    .line 28
    .line 29
    return v0

    .line 30
    :catchall_0
    move-exception p1

    .line 31
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 32
    throw p1

    .line 33
    :cond_0
    const/16 v1, 0xe0

    .line 34
    .line 35
    if-ne v1, p1, :cond_1

    .line 36
    .line 37
    check-cast p2, Ljava/lang/Boolean;

    .line 38
    .line 39
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 40
    .line 41
    .line 42
    move-result p1

    .line 43
    iput-boolean p1, p0, Lq8/Qe;->m0:Z

    .line 44
    .line 45
    monitor-enter p0

    .line 46
    :try_start_2
    iget-wide p1, p0, Lq8/Re;->n0:J

    .line 47
    .line 48
    const-wide/16 v2, 0x2

    .line 49
    .line 50
    or-long/2addr p1, v2

    .line 51
    iput-wide p1, p0, Lq8/Re;->n0:J

    .line 52
    .line 53
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 54
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 55
    .line 56
    .line 57
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 58
    .line 59
    .line 60
    return v0

    .line 61
    :catchall_1
    move-exception p1

    .line 62
    :try_start_3
    monitor-exit p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 63
    throw p1

    .line 64
    :cond_1
    const/16 v1, 0xdf

    .line 65
    .line 66
    if-ne v1, p1, :cond_2

    .line 67
    .line 68
    check-cast p2, Ljava/lang/Boolean;

    .line 69
    .line 70
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 71
    .line 72
    .line 73
    move-result p1

    .line 74
    iput-boolean p1, p0, Lq8/Qe;->l0:Z

    .line 75
    .line 76
    monitor-enter p0

    .line 77
    :try_start_4
    iget-wide p1, p0, Lq8/Re;->n0:J

    .line 78
    .line 79
    const-wide/16 v2, 0x4

    .line 80
    .line 81
    or-long/2addr p1, v2

    .line 82
    iput-wide p1, p0, Lq8/Re;->n0:J

    .line 83
    .line 84
    monitor-exit p0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 85
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 86
    .line 87
    .line 88
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 89
    .line 90
    .line 91
    return v0

    .line 92
    :catchall_2
    move-exception p1

    .line 93
    :try_start_5
    monitor-exit p0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    .line 94
    throw p1

    .line 95
    :cond_2
    const/16 v1, 0x1a

    .line 96
    .line 97
    if-ne v1, p1, :cond_3

    .line 98
    .line 99
    check-cast p2, Ljava/lang/String;

    .line 100
    .line 101
    iput-object p2, p0, Lq8/Qe;->d0:Ljava/lang/String;

    .line 102
    .line 103
    monitor-enter p0

    .line 104
    :try_start_6
    iget-wide p1, p0, Lq8/Re;->n0:J

    .line 105
    .line 106
    const-wide/16 v2, 0x8

    .line 107
    .line 108
    or-long/2addr p1, v2

    .line 109
    iput-wide p1, p0, Lq8/Re;->n0:J

    .line 110
    .line 111
    monitor-exit p0
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_3

    .line 112
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 113
    .line 114
    .line 115
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 116
    .line 117
    .line 118
    return v0

    .line 119
    :catchall_3
    move-exception p1

    .line 120
    :try_start_7
    monitor-exit p0
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_3

    .line 121
    throw p1

    .line 122
    :cond_3
    const/16 v1, 0xbe

    .line 123
    .line 124
    if-ne v1, p1, :cond_4

    .line 125
    .line 126
    check-cast p2, Ljava/lang/String;

    .line 127
    .line 128
    iput-object p2, p0, Lq8/Qe;->c0:Ljava/lang/String;

    .line 129
    .line 130
    monitor-enter p0

    .line 131
    :try_start_8
    iget-wide p1, p0, Lq8/Re;->n0:J

    .line 132
    .line 133
    const-wide/16 v2, 0x10

    .line 134
    .line 135
    or-long/2addr p1, v2

    .line 136
    iput-wide p1, p0, Lq8/Re;->n0:J

    .line 137
    .line 138
    monitor-exit p0
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_4

    .line 139
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 140
    .line 141
    .line 142
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 143
    .line 144
    .line 145
    return v0

    .line 146
    :catchall_4
    move-exception p1

    .line 147
    :try_start_9
    monitor-exit p0
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_4

    .line 148
    throw p1

    .line 149
    :cond_4
    const/16 v1, 0x6c

    .line 150
    .line 151
    if-ne v1, p1, :cond_5

    .line 152
    .line 153
    check-cast p2, Ljava/lang/String;

    .line 154
    .line 155
    iput-object p2, p0, Lq8/Qe;->i0:Ljava/lang/String;

    .line 156
    .line 157
    monitor-enter p0

    .line 158
    :try_start_a
    iget-wide p1, p0, Lq8/Re;->n0:J

    .line 159
    .line 160
    const-wide/16 v2, 0x20

    .line 161
    .line 162
    or-long/2addr p1, v2

    .line 163
    iput-wide p1, p0, Lq8/Re;->n0:J

    .line 164
    .line 165
    monitor-exit p0
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_5

    .line 166
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 167
    .line 168
    .line 169
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 170
    .line 171
    .line 172
    return v0

    .line 173
    :catchall_5
    move-exception p1

    .line 174
    :try_start_b
    monitor-exit p0
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_5

    .line 175
    throw p1

    .line 176
    :cond_5
    const/16 v1, 0x1a8

    .line 177
    .line 178
    if-ne v1, p1, :cond_6

    .line 179
    .line 180
    check-cast p2, Ljava/lang/String;

    .line 181
    .line 182
    iput-object p2, p0, Lq8/Qe;->h0:Ljava/lang/String;

    .line 183
    .line 184
    monitor-enter p0

    .line 185
    :try_start_c
    iget-wide p1, p0, Lq8/Re;->n0:J

    .line 186
    .line 187
    const-wide/16 v2, 0x40

    .line 188
    .line 189
    or-long/2addr p1, v2

    .line 190
    iput-wide p1, p0, Lq8/Re;->n0:J

    .line 191
    .line 192
    monitor-exit p0
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_6

    .line 193
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 194
    .line 195
    .line 196
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 197
    .line 198
    .line 199
    return v0

    .line 200
    :catchall_6
    move-exception p1

    .line 201
    :try_start_d
    monitor-exit p0
    :try_end_d
    .catchall {:try_start_d .. :try_end_d} :catchall_6

    .line 202
    throw p1

    .line 203
    :cond_6
    const/16 v1, 0x143

    .line 204
    .line 205
    if-ne v1, p1, :cond_7

    .line 206
    .line 207
    check-cast p2, Ljava/lang/Integer;

    .line 208
    .line 209
    iput-object p2, p0, Lq8/Qe;->e0:Ljava/lang/Integer;

    .line 210
    .line 211
    monitor-enter p0

    .line 212
    :try_start_e
    iget-wide p1, p0, Lq8/Re;->n0:J

    .line 213
    .line 214
    const-wide/16 v2, 0x80

    .line 215
    .line 216
    or-long/2addr p1, v2

    .line 217
    iput-wide p1, p0, Lq8/Re;->n0:J

    .line 218
    .line 219
    monitor-exit p0
    :try_end_e
    .catchall {:try_start_e .. :try_end_e} :catchall_7

    .line 220
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 221
    .line 222
    .line 223
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 224
    .line 225
    .line 226
    return v0

    .line 227
    :catchall_7
    move-exception p1

    .line 228
    :try_start_f
    monitor-exit p0
    :try_end_f
    .catchall {:try_start_f .. :try_end_f} :catchall_7

    .line 229
    throw p1

    .line 230
    :cond_7
    const/16 v1, 0x1c

    .line 231
    .line 232
    if-ne v1, p1, :cond_8

    .line 233
    .line 234
    check-cast p2, Lcom/apple/android/music/i0;

    .line 235
    .line 236
    iput-object p2, p0, Lq8/Qe;->f0:Lcom/apple/android/music/i0;

    .line 237
    .line 238
    monitor-enter p0

    .line 239
    :try_start_10
    iget-wide p1, p0, Lq8/Re;->n0:J

    .line 240
    .line 241
    const-wide/16 v2, 0x100

    .line 242
    .line 243
    or-long/2addr p1, v2

    .line 244
    iput-wide p1, p0, Lq8/Re;->n0:J

    .line 245
    .line 246
    monitor-exit p0
    :try_end_10
    .catchall {:try_start_10 .. :try_end_10} :catchall_8

    .line 247
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 248
    .line 249
    .line 250
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 251
    .line 252
    .line 253
    return v0

    .line 254
    :catchall_8
    move-exception p1

    .line 255
    :try_start_11
    monitor-exit p0
    :try_end_11
    .catchall {:try_start_11 .. :try_end_11} :catchall_8

    .line 256
    throw p1

    .line 257
    :cond_8
    const/16 v1, 0x83

    .line 258
    .line 259
    if-ne v1, p1, :cond_9

    .line 260
    .line 261
    check-cast p2, Ljava/lang/Integer;

    .line 262
    .line 263
    iput-object p2, p0, Lq8/Qe;->j0:Ljava/lang/Integer;

    .line 264
    .line 265
    monitor-enter p0

    .line 266
    :try_start_12
    iget-wide p1, p0, Lq8/Re;->n0:J

    .line 267
    .line 268
    const-wide/16 v2, 0x200

    .line 269
    .line 270
    or-long/2addr p1, v2

    .line 271
    iput-wide p1, p0, Lq8/Re;->n0:J

    .line 272
    .line 273
    monitor-exit p0
    :try_end_12
    .catchall {:try_start_12 .. :try_end_12} :catchall_9

    .line 274
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 275
    .line 276
    .line 277
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 278
    .line 279
    .line 280
    return v0

    .line 281
    :catchall_9
    move-exception p1

    .line 282
    :try_start_13
    monitor-exit p0
    :try_end_13
    .catchall {:try_start_13 .. :try_end_13} :catchall_9

    .line 283
    throw p1

    .line 284
    :cond_9
    const/16 v1, 0x1b9

    .line 285
    .line 286
    if-ne v1, p1, :cond_a

    .line 287
    .line 288
    check-cast p2, Ljava/lang/String;

    .line 289
    .line 290
    iput-object p2, p0, Lq8/Qe;->g0:Ljava/lang/String;

    .line 291
    .line 292
    monitor-enter p0

    .line 293
    :try_start_14
    iget-wide p1, p0, Lq8/Re;->n0:J

    .line 294
    .line 295
    const-wide/16 v2, 0x400

    .line 296
    .line 297
    or-long/2addr p1, v2

    .line 298
    iput-wide p1, p0, Lq8/Re;->n0:J

    .line 299
    .line 300
    monitor-exit p0
    :try_end_14
    .catchall {:try_start_14 .. :try_end_14} :catchall_a

    .line 301
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 302
    .line 303
    .line 304
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 305
    .line 306
    .line 307
    return v0

    .line 308
    :catchall_a
    move-exception p1

    .line 309
    :try_start_15
    monitor-exit p0
    :try_end_15
    .catchall {:try_start_15 .. :try_end_15} :catchall_a

    .line 310
    throw p1

    .line 311
    :cond_a
    const/4 p0, 0x0

    .line 312
    return p0
.end method

.method public final l()V
    .locals 38

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v2, v1, Lq8/Re;->n0:J

    .line 5
    .line 6
    const-wide/16 v4, 0x0

    .line 7
    .line 8
    iput-wide v4, v1, Lq8/Re;->n0:J

    .line 9
    .line 10
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    iget v0, v1, Lq8/Qe;->k0:F

    .line 12
    .line 13
    iget-boolean v6, v1, Lq8/Qe;->m0:Z

    .line 14
    .line 15
    iget-boolean v7, v1, Lq8/Qe;->l0:Z

    .line 16
    .line 17
    iget-object v8, v1, Lq8/Qe;->d0:Ljava/lang/String;

    .line 18
    .line 19
    iget-object v11, v1, Lq8/Qe;->c0:Ljava/lang/String;

    .line 20
    .line 21
    iget-object v9, v1, Lq8/Qe;->i0:Ljava/lang/String;

    .line 22
    .line 23
    iget-object v10, v1, Lq8/Qe;->h0:Ljava/lang/String;

    .line 24
    .line 25
    iget-object v12, v1, Lq8/Qe;->e0:Ljava/lang/Integer;

    .line 26
    .line 27
    iget-object v13, v1, Lq8/Qe;->f0:Lcom/apple/android/music/i0;

    .line 28
    .line 29
    iget-object v14, v1, Lq8/Qe;->j0:Ljava/lang/Integer;

    .line 30
    .line 31
    iget-object v15, v1, Lq8/Qe;->g0:Ljava/lang/String;

    .line 32
    .line 33
    const-wide/16 v16, 0xa90

    .line 34
    .line 35
    and-long v18, v2, v16

    .line 36
    .line 37
    cmp-long v18, v18, v4

    .line 38
    .line 39
    const-wide/16 v20, 0xa00

    .line 40
    .line 41
    const/16 v19, 0x1

    .line 42
    .line 43
    const/16 v22, 0x0

    .line 44
    .line 45
    if-eqz v18, :cond_5

    .line 46
    .line 47
    invoke-static {v14}, Landroidx/databinding/ViewDataBinding;->e0(Ljava/lang/Integer;)I

    .line 48
    .line 49
    .line 50
    move-result v14

    .line 51
    and-long v23, v2, v20

    .line 52
    .line 53
    cmp-long v18, v23, v4

    .line 54
    .line 55
    move-wide/from16 v23, v4

    .line 56
    .line 57
    if-eqz v18, :cond_4

    .line 58
    .line 59
    const/4 v4, 0x6

    .line 60
    if-ne v14, v4, :cond_0

    .line 61
    .line 62
    move/from16 v4, v19

    .line 63
    .line 64
    goto :goto_0

    .line 65
    :cond_0
    move/from16 v4, v22

    .line 66
    .line 67
    :goto_0
    if-eqz v18, :cond_2

    .line 68
    .line 69
    if-eqz v4, :cond_1

    .line 70
    .line 71
    const-wide/32 v25, 0x80000

    .line 72
    .line 73
    .line 74
    :goto_1
    or-long v2, v2, v25

    .line 75
    .line 76
    goto :goto_2

    .line 77
    :cond_1
    const-wide/32 v25, 0x40000

    .line 78
    .line 79
    .line 80
    goto :goto_1

    .line 81
    :cond_2
    :goto_2
    if-eqz v4, :cond_3

    .line 82
    .line 83
    const/4 v4, 0x2

    .line 84
    goto :goto_3

    .line 85
    :cond_3
    move/from16 v4, v22

    .line 86
    .line 87
    :goto_3
    move/from16 v18, v14

    .line 88
    .line 89
    goto :goto_4

    .line 90
    :cond_4
    move/from16 v18, v14

    .line 91
    .line 92
    move/from16 v4, v22

    .line 93
    .line 94
    goto :goto_4

    .line 95
    :cond_5
    move-wide/from16 v23, v4

    .line 96
    .line 97
    move/from16 v4, v22

    .line 98
    .line 99
    move/from16 v18, v4

    .line 100
    .line 101
    :goto_4
    const-wide/16 v25, 0x820

    .line 102
    .line 103
    and-long v27, v2, v25

    .line 104
    .line 105
    cmp-long v5, v27, v23

    .line 106
    .line 107
    const/16 v14, 0x8

    .line 108
    .line 109
    if-eqz v5, :cond_c

    .line 110
    .line 111
    if-nez v9, :cond_6

    .line 112
    .line 113
    move/from16 v27, v19

    .line 114
    .line 115
    goto :goto_5

    .line 116
    :cond_6
    move/from16 v27, v22

    .line 117
    .line 118
    :goto_5
    invoke-static {v9}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 119
    .line 120
    .line 121
    move-result v28

    .line 122
    if-eqz v5, :cond_8

    .line 123
    .line 124
    if-eqz v27, :cond_7

    .line 125
    .line 126
    const-wide/32 v29, 0x20000000

    .line 127
    .line 128
    .line 129
    :goto_6
    or-long v2, v2, v29

    .line 130
    .line 131
    goto :goto_7

    .line 132
    :cond_7
    const-wide/32 v29, 0x10000000

    .line 133
    .line 134
    .line 135
    goto :goto_6

    .line 136
    :cond_8
    :goto_7
    and-long v29, v2, v25

    .line 137
    .line 138
    cmp-long v5, v29, v23

    .line 139
    .line 140
    if-eqz v5, :cond_a

    .line 141
    .line 142
    if-eqz v28, :cond_9

    .line 143
    .line 144
    const-wide/16 v29, 0x2000

    .line 145
    .line 146
    :goto_8
    or-long v2, v2, v29

    .line 147
    .line 148
    goto :goto_9

    .line 149
    :cond_9
    const-wide/16 v29, 0x1000

    .line 150
    .line 151
    goto :goto_8

    .line 152
    :cond_a
    :goto_9
    if-eqz v28, :cond_b

    .line 153
    .line 154
    move v5, v14

    .line 155
    goto :goto_a

    .line 156
    :cond_b
    move/from16 v5, v22

    .line 157
    .line 158
    goto :goto_a

    .line 159
    :cond_c
    move/from16 v5, v22

    .line 160
    .line 161
    move/from16 v27, v5

    .line 162
    .line 163
    :goto_a
    const-wide/16 v28, 0x840

    .line 164
    .line 165
    and-long v30, v2, v28

    .line 166
    .line 167
    cmp-long v30, v30, v23

    .line 168
    .line 169
    if-eqz v30, :cond_13

    .line 170
    .line 171
    if-nez v10, :cond_d

    .line 172
    .line 173
    move/from16 v31, v19

    .line 174
    .line 175
    goto :goto_b

    .line 176
    :cond_d
    move/from16 v31, v22

    .line 177
    .line 178
    :goto_b
    invoke-static {v10}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 179
    .line 180
    .line 181
    move-result v32

    .line 182
    if-eqz v30, :cond_f

    .line 183
    .line 184
    if-eqz v31, :cond_e

    .line 185
    .line 186
    const-wide/32 v33, 0x8000

    .line 187
    .line 188
    .line 189
    :goto_c
    or-long v2, v2, v33

    .line 190
    .line 191
    goto :goto_d

    .line 192
    :cond_e
    const-wide/16 v33, 0x4000

    .line 193
    .line 194
    goto :goto_c

    .line 195
    :cond_f
    :goto_d
    and-long v33, v2, v28

    .line 196
    .line 197
    cmp-long v30, v33, v23

    .line 198
    .line 199
    if-eqz v30, :cond_11

    .line 200
    .line 201
    if-eqz v32, :cond_10

    .line 202
    .line 203
    const-wide/32 v33, 0x200000

    .line 204
    .line 205
    .line 206
    :goto_e
    or-long v2, v2, v33

    .line 207
    .line 208
    goto :goto_f

    .line 209
    :cond_10
    const-wide/32 v33, 0x100000

    .line 210
    .line 211
    .line 212
    goto :goto_e

    .line 213
    :cond_11
    :goto_f
    if-eqz v32, :cond_12

    .line 214
    .line 215
    goto :goto_10

    .line 216
    :cond_12
    move/from16 v14, v22

    .line 217
    .line 218
    goto :goto_10

    .line 219
    :cond_13
    move/from16 v14, v22

    .line 220
    .line 221
    move/from16 v31, v14

    .line 222
    .line 223
    :goto_10
    const-wide/16 v32, 0x900

    .line 224
    .line 225
    and-long v34, v2, v32

    .line 226
    .line 227
    cmp-long v30, v34, v23

    .line 228
    .line 229
    move-wide/from16 v34, v2

    .line 230
    .line 231
    if-eqz v30, :cond_1a

    .line 232
    .line 233
    sget-object v2, Lcom/apple/android/music/i0;->CIRCLE:Lcom/apple/android/music/i0;

    .line 234
    .line 235
    if-ne v13, v2, :cond_14

    .line 236
    .line 237
    move/from16 v2, v19

    .line 238
    .line 239
    goto :goto_11

    .line 240
    :cond_14
    move/from16 v2, v22

    .line 241
    .line 242
    :goto_11
    if-eqz v13, :cond_15

    .line 243
    .line 244
    goto :goto_12

    .line 245
    :cond_15
    move/from16 v19, v22

    .line 246
    .line 247
    :goto_12
    if-eqz v30, :cond_17

    .line 248
    .line 249
    if-eqz v2, :cond_16

    .line 250
    .line 251
    const-wide/32 v36, 0x800000

    .line 252
    .line 253
    .line 254
    :goto_13
    or-long v34, v34, v36

    .line 255
    .line 256
    goto :goto_14

    .line 257
    :cond_16
    const-wide/32 v36, 0x400000

    .line 258
    .line 259
    .line 260
    goto :goto_13

    .line 261
    :cond_17
    :goto_14
    and-long v36, v34, v32

    .line 262
    .line 263
    cmp-long v3, v36, v23

    .line 264
    .line 265
    if-eqz v3, :cond_19

    .line 266
    .line 267
    if-eqz v19, :cond_18

    .line 268
    .line 269
    const-wide/32 v36, 0x8000000

    .line 270
    .line 271
    .line 272
    :goto_15
    or-long v34, v34, v36

    .line 273
    .line 274
    goto :goto_16

    .line 275
    :cond_18
    const-wide/32 v36, 0x4000000

    .line 276
    .line 277
    .line 278
    goto :goto_15

    .line 279
    :cond_19
    :goto_16
    move v13, v2

    .line 280
    goto :goto_17

    .line 281
    :cond_1a
    move/from16 v2, v22

    .line 282
    .line 283
    move v13, v2

    .line 284
    move/from16 v19, v13

    .line 285
    .line 286
    :goto_17
    and-long v36, v34, v28

    .line 287
    .line 288
    cmp-long v3, v36, v23

    .line 289
    .line 290
    const/16 v30, 0x0

    .line 291
    .line 292
    if-eqz v3, :cond_1c

    .line 293
    .line 294
    if-eqz v31, :cond_1b

    .line 295
    .line 296
    const-string v10, ""

    .line 297
    .line 298
    :cond_1b
    invoke-static {v10}, Landroid/text/Html;->fromHtml(Ljava/lang/String;)Landroid/text/Spanned;

    .line 299
    .line 300
    .line 301
    move-result-object v3

    .line 302
    goto :goto_18

    .line 303
    :cond_1c
    move-object/from16 v3, v30

    .line 304
    .line 305
    :goto_18
    and-long v36, v34, v32

    .line 306
    .line 307
    cmp-long v10, v36, v23

    .line 308
    .line 309
    move-object/from16 v31, v9

    .line 310
    .line 311
    if-eqz v10, :cond_22

    .line 312
    .line 313
    if-eqz v19, :cond_1d

    .line 314
    .line 315
    move/from16 v22, v13

    .line 316
    .line 317
    :cond_1d
    if-eqz v10, :cond_1f

    .line 318
    .line 319
    if-eqz v22, :cond_1e

    .line 320
    .line 321
    const-wide/32 v36, 0x2020000

    .line 322
    .line 323
    .line 324
    :goto_19
    or-long v34, v34, v36

    .line 325
    .line 326
    goto :goto_1a

    .line 327
    :cond_1e
    const-wide/32 v36, 0x1010000

    .line 328
    .line 329
    .line 330
    goto :goto_19

    .line 331
    :cond_1f
    :goto_1a
    if-eqz v22, :cond_20

    .line 332
    .line 333
    const/16 v10, 0x11

    .line 334
    .line 335
    goto :goto_1b

    .line 336
    :cond_20
    const v10, 0x800003

    .line 337
    .line 338
    .line 339
    :goto_1b
    if-eqz v22, :cond_21

    .line 340
    .line 341
    const/4 v13, 0x4

    .line 342
    :goto_1c
    move/from16 v22, v13

    .line 343
    .line 344
    goto :goto_1d

    .line 345
    :cond_21
    const/4 v13, 0x5

    .line 346
    goto :goto_1c

    .line 347
    :goto_1d
    move/from16 v13, v22

    .line 348
    .line 349
    goto :goto_1e

    .line 350
    :cond_22
    move/from16 v10, v22

    .line 351
    .line 352
    move v13, v10

    .line 353
    :goto_1e
    and-long v25, v34, v25

    .line 354
    .line 355
    cmp-long v19, v25, v23

    .line 356
    .line 357
    if-eqz v19, :cond_24

    .line 358
    .line 359
    if-eqz v27, :cond_23

    .line 360
    .line 361
    const-string v22, ""

    .line 362
    .line 363
    move-object/from16 v31, v22

    .line 364
    .line 365
    :cond_23
    invoke-static/range {v31 .. v31}, Landroid/text/Html;->fromHtml(Ljava/lang/String;)Landroid/text/Spanned;

    .line 366
    .line 367
    .line 368
    move-result-object v30

    .line 369
    :cond_24
    move-object/from16 v9, v30

    .line 370
    .line 371
    if-eqz v19, :cond_25

    .line 372
    .line 373
    move-object/from16 v19, v11

    .line 374
    .line 375
    iget-object v11, v1, Lq8/Qe;->X:Lcom/apple/android/music/common/views/CustomTextView;

    .line 376
    .line 377
    invoke-static {v11, v9}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 378
    .line 379
    .line 380
    iget-object v9, v1, Lq8/Qe;->X:Lcom/apple/android/music/common/views/CustomTextView;

    .line 381
    .line 382
    invoke-virtual {v9, v5}, Landroid/view/View;->setVisibility(I)V

    .line 383
    .line 384
    .line 385
    goto :goto_1f

    .line 386
    :cond_25
    move-object/from16 v19, v11

    .line 387
    .line 388
    :goto_1f
    and-long v25, v34, v32

    .line 389
    .line 390
    cmp-long v5, v25, v23

    .line 391
    .line 392
    if-eqz v5, :cond_26

    .line 393
    .line 394
    iget-object v5, v1, Lq8/Qe;->X:Lcom/apple/android/music/common/views/CustomTextView;

    .line 395
    .line 396
    invoke-virtual {v5, v10}, Landroid/widget/TextView;->setGravity(I)V

    .line 397
    .line 398
    .line 399
    iget-object v5, v1, Lq8/Qe;->Y:Lcom/apple/android/music/common/CustomImageView;

    .line 400
    .line 401
    invoke-virtual {v5, v2}, Lcom/apple/android/music/common/CustomImageView;->setCircularImage(Z)V

    .line 402
    .line 403
    .line 404
    iget-object v2, v1, Lq8/Qe;->Z:Lcom/apple/android/music/common/views/CustomTextView;

    .line 405
    .line 406
    invoke-virtual {v2, v10}, Landroid/widget/TextView;->setGravity(I)V

    .line 407
    .line 408
    .line 409
    iget-object v2, v1, Lq8/Qe;->b0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 410
    .line 411
    invoke-virtual {v2, v10}, Landroid/widget/TextView;->setGravity(I)V

    .line 412
    .line 413
    .line 414
    sget v2, Landroidx/databinding/ViewDataBinding;->L:I

    .line 415
    .line 416
    const/16 v5, 0x11

    .line 417
    .line 418
    if-lt v2, v5, :cond_26

    .line 419
    .line 420
    iget-object v2, v1, Lq8/Qe;->Z:Lcom/apple/android/music/common/views/CustomTextView;

    .line 421
    .line 422
    invoke-virtual {v2, v13}, Landroid/view/View;->setTextAlignment(I)V

    .line 423
    .line 424
    .line 425
    :cond_26
    const-wide/16 v9, 0x801

    .line 426
    .line 427
    and-long v9, v34, v9

    .line 428
    .line 429
    cmp-long v2, v9, v23

    .line 430
    .line 431
    if-eqz v2, :cond_27

    .line 432
    .line 433
    iget-object v2, v1, Lq8/Qe;->Y:Lcom/apple/android/music/common/CustomImageView;

    .line 434
    .line 435
    invoke-virtual {v2, v0}, Lcom/apple/android/music/common/CustomImageView;->setAspectRatio(F)V

    .line 436
    .line 437
    .line 438
    :cond_27
    const-wide/16 v9, 0x808

    .line 439
    .line 440
    and-long v9, v34, v9

    .line 441
    .line 442
    cmp-long v0, v9, v23

    .line 443
    .line 444
    if-eqz v0, :cond_28

    .line 445
    .line 446
    iget-object v0, v1, Lq8/Qe;->Y:Lcom/apple/android/music/common/CustomImageView;

    .line 447
    .line 448
    invoke-virtual {v0, v8}, Lcom/apple/android/music/common/CustomImageView;->setBackgroundColor(Ljava/lang/String;)V

    .line 449
    .line 450
    .line 451
    :cond_28
    and-long v8, v34, v16

    .line 452
    .line 453
    cmp-long v0, v8, v23

    .line 454
    .line 455
    if-eqz v0, :cond_29

    .line 456
    .line 457
    iget-object v0, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 458
    .line 459
    move-object v9, v0

    .line 460
    check-cast v9, Lq8/w0;

    .line 461
    .line 462
    iget-object v10, v1, Lq8/Qe;->Y:Lcom/apple/android/music/common/CustomImageView;

    .line 463
    .line 464
    move-object v0, v15

    .line 465
    const/4 v15, 0x0

    .line 466
    const/16 v16, 0x0

    .line 467
    .line 468
    move-object/from16 v17, v12

    .line 469
    .line 470
    const/4 v12, 0x0

    .line 471
    const/4 v13, 0x0

    .line 472
    move/from16 v22, v14

    .line 473
    .line 474
    const/4 v14, 0x0

    .line 475
    move-object/from16 v11, v19

    .line 476
    .line 477
    const/16 v19, 0x0

    .line 478
    .line 479
    move/from16 v2, v22

    .line 480
    .line 481
    invoke-static/range {v9 .. v19}, Lq8/G0;->n(Lq8/w0;Landroid/view/View;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;ZLj7/a;Lcom/apple/android/music/i0;Ljava/lang/Integer;IZ)V

    .line 482
    .line 483
    .line 484
    goto :goto_20

    .line 485
    :cond_29
    move v2, v14

    .line 486
    move-object v0, v15

    .line 487
    :goto_20
    and-long v8, v34, v20

    .line 488
    .line 489
    cmp-long v5, v8, v23

    .line 490
    .line 491
    if-eqz v5, :cond_2a

    .line 492
    .line 493
    iget-object v5, v1, Lq8/Qe;->Z:Lcom/apple/android/music/common/views/CustomTextView;

    .line 494
    .line 495
    invoke-virtual {v5, v4}, Landroid/widget/TextView;->setMinLines(I)V

    .line 496
    .line 497
    .line 498
    :cond_2a
    and-long v4, v34, v28

    .line 499
    .line 500
    cmp-long v4, v4, v23

    .line 501
    .line 502
    if-eqz v4, :cond_2b

    .line 503
    .line 504
    iget-object v4, v1, Lq8/Qe;->Z:Lcom/apple/android/music/common/views/CustomTextView;

    .line 505
    .line 506
    invoke-static {v4, v3}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 507
    .line 508
    .line 509
    iget-object v3, v1, Lq8/Qe;->Z:Lcom/apple/android/music/common/views/CustomTextView;

    .line 510
    .line 511
    invoke-virtual {v3, v2}, Landroid/view/View;->setVisibility(I)V

    .line 512
    .line 513
    .line 514
    :cond_2b
    const-wide/16 v2, 0xc00

    .line 515
    .line 516
    and-long v2, v34, v2

    .line 517
    .line 518
    cmp-long v2, v2, v23

    .line 519
    .line 520
    if-eqz v2, :cond_2c

    .line 521
    .line 522
    iget-object v2, v1, Lq8/Qe;->b0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 523
    .line 524
    invoke-static {v2, v0}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 525
    .line 526
    .line 527
    :cond_2c
    const-wide/16 v2, 0xc06

    .line 528
    .line 529
    and-long v2, v34, v2

    .line 530
    .line 531
    cmp-long v2, v2, v23

    .line 532
    .line 533
    if-eqz v2, :cond_2d

    .line 534
    .line 535
    iget-object v1, v1, Lq8/Qe;->b0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 536
    .line 537
    invoke-static {v1, v7, v6, v0}, Lq8/T1;->a(Lcom/apple/android/music/common/views/CustomTextView;ZZLjava/lang/CharSequence;)V

    .line 538
    .line 539
    .line 540
    :cond_2d
    return-void

    .line 541
    :catchall_0
    move-exception v0

    .line 542
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 543
    throw v0
.end method

.method public final v()Z
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-wide v0, p0, Lq8/Re;->n0:J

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
    const-wide/16 v0, 0x800

    .line 3
    .line 4
    :try_start_0
    iput-wide v0, p0, Lq8/Re;->n0:J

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
