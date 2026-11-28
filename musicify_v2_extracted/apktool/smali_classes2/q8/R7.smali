.class public final Lq8/R7;
.super Lq8/Q7;
.source "MusicApp"


# static fields
.field public static final q0:Landroid/util/SparseIntArray;


# instance fields
.field public p0:J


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
    sput-object v0, Lq8/R7;->q0:Landroid/util/SparseIntArray;

    .line 7
    .line 8
    const v1, 0x7f0a0aff

    .line 9
    .line 10
    .line 11
    const/4 v2, 0x7

    .line 12
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 13
    .line 14
    .line 15
    const v1, 0x7f0a0160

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
    const v1, 0x7f0a0789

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
    const v1, 0x7f0a065c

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
    const v1, 0x7f0a0684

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
    const v1, 0x7f0a0356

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
    .locals 4

    .line 1
    const/16 v0, 0xba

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
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 9
    .line 10
    .line 11
    return v1

    .line 12
    :cond_0
    const/16 v0, 0xe0

    .line 13
    .line 14
    if-ne v0, p1, :cond_1

    .line 15
    .line 16
    check-cast p2, Ljava/lang/Boolean;

    .line 17
    .line 18
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 19
    .line 20
    .line 21
    move-result p1

    .line 22
    iput-boolean p1, p0, Lq8/Q7;->o0:Z

    .line 23
    .line 24
    monitor-enter p0

    .line 25
    :try_start_0
    iget-wide p1, p0, Lq8/R7;->p0:J

    .line 26
    .line 27
    const-wide/16 v2, 0x2

    .line 28
    .line 29
    or-long/2addr p1, v2

    .line 30
    iput-wide p1, p0, Lq8/R7;->p0:J

    .line 31
    .line 32
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 33
    invoke-virtual {p0, v0}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 37
    .line 38
    .line 39
    return v1

    .line 40
    :catchall_0
    move-exception p1

    .line 41
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 42
    throw p1

    .line 43
    :cond_1
    const/16 v0, 0xdf

    .line 44
    .line 45
    if-ne v0, p1, :cond_2

    .line 46
    .line 47
    check-cast p2, Ljava/lang/Boolean;

    .line 48
    .line 49
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 50
    .line 51
    .line 52
    move-result p1

    .line 53
    iput-boolean p1, p0, Lq8/Q7;->n0:Z

    .line 54
    .line 55
    monitor-enter p0

    .line 56
    :try_start_2
    iget-wide p1, p0, Lq8/R7;->p0:J

    .line 57
    .line 58
    const-wide/16 v2, 0x4

    .line 59
    .line 60
    or-long/2addr p1, v2

    .line 61
    iput-wide p1, p0, Lq8/R7;->p0:J

    .line 62
    .line 63
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 64
    invoke-virtual {p0, v0}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 65
    .line 66
    .line 67
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 68
    .line 69
    .line 70
    return v1

    .line 71
    :catchall_1
    move-exception p1

    .line 72
    :try_start_3
    monitor-exit p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 73
    throw p1

    .line 74
    :cond_2
    const/16 v0, 0x44

    .line 75
    .line 76
    if-ne v0, p1, :cond_3

    .line 77
    .line 78
    check-cast p2, Ljava/lang/String;

    .line 79
    .line 80
    iput-object p2, p0, Lq8/Q7;->h0:Ljava/lang/String;

    .line 81
    .line 82
    monitor-enter p0

    .line 83
    :try_start_4
    iget-wide p1, p0, Lq8/R7;->p0:J

    .line 84
    .line 85
    const-wide/16 v2, 0x8

    .line 86
    .line 87
    or-long/2addr p1, v2

    .line 88
    iput-wide p1, p0, Lq8/R7;->p0:J

    .line 89
    .line 90
    monitor-exit p0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 91
    invoke-virtual {p0, v0}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 92
    .line 93
    .line 94
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 95
    .line 96
    .line 97
    return v1

    .line 98
    :catchall_2
    move-exception p1

    .line 99
    :try_start_5
    monitor-exit p0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    .line 100
    throw p1

    .line 101
    :cond_3
    const/16 v0, 0x1a

    .line 102
    .line 103
    if-ne v0, p1, :cond_4

    .line 104
    .line 105
    check-cast p2, Ljava/lang/String;

    .line 106
    .line 107
    iput-object p2, p0, Lq8/Q7;->e0:Ljava/lang/String;

    .line 108
    .line 109
    monitor-enter p0

    .line 110
    :try_start_6
    iget-wide p1, p0, Lq8/R7;->p0:J

    .line 111
    .line 112
    const-wide/16 v2, 0x10

    .line 113
    .line 114
    or-long/2addr p1, v2

    .line 115
    iput-wide p1, p0, Lq8/R7;->p0:J

    .line 116
    .line 117
    monitor-exit p0
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_3

    .line 118
    invoke-virtual {p0, v0}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 119
    .line 120
    .line 121
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 122
    .line 123
    .line 124
    return v1

    .line 125
    :catchall_3
    move-exception p1

    .line 126
    :try_start_7
    monitor-exit p0
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_3

    .line 127
    throw p1

    .line 128
    :cond_4
    const/16 v0, 0x150

    .line 129
    .line 130
    if-ne v0, p1, :cond_5

    .line 131
    .line 132
    check-cast p2, Ljava/lang/Integer;

    .line 133
    .line 134
    iput-object p2, p0, Lq8/Q7;->j0:Ljava/lang/Integer;

    .line 135
    .line 136
    monitor-enter p0

    .line 137
    :try_start_8
    iget-wide p1, p0, Lq8/R7;->p0:J

    .line 138
    .line 139
    const-wide/16 v2, 0x20

    .line 140
    .line 141
    or-long/2addr p1, v2

    .line 142
    iput-wide p1, p0, Lq8/R7;->p0:J

    .line 143
    .line 144
    monitor-exit p0
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_4

    .line 145
    invoke-virtual {p0, v0}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 146
    .line 147
    .line 148
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 149
    .line 150
    .line 151
    return v1

    .line 152
    :catchall_4
    move-exception p1

    .line 153
    :try_start_9
    monitor-exit p0
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_4

    .line 154
    throw p1

    .line 155
    :cond_5
    const/16 v0, 0x92

    .line 156
    .line 157
    if-ne v0, p1, :cond_6

    .line 158
    .line 159
    check-cast p2, Ljava/lang/String;

    .line 160
    .line 161
    iput-object p2, p0, Lq8/Q7;->l0:Ljava/lang/String;

    .line 162
    .line 163
    monitor-enter p0

    .line 164
    :try_start_a
    iget-wide p1, p0, Lq8/R7;->p0:J

    .line 165
    .line 166
    const-wide/16 v2, 0x40

    .line 167
    .line 168
    or-long/2addr p1, v2

    .line 169
    iput-wide p1, p0, Lq8/R7;->p0:J

    .line 170
    .line 171
    monitor-exit p0
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_5

    .line 172
    invoke-virtual {p0, v0}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 173
    .line 174
    .line 175
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 176
    .line 177
    .line 178
    return v1

    .line 179
    :catchall_5
    move-exception p1

    .line 180
    :try_start_b
    monitor-exit p0
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_5

    .line 181
    throw p1

    .line 182
    :cond_6
    const/16 v0, 0xbe

    .line 183
    .line 184
    if-ne v0, p1, :cond_7

    .line 185
    .line 186
    check-cast p2, Ljava/lang/String;

    .line 187
    .line 188
    iput-object p2, p0, Lq8/Q7;->d0:Ljava/lang/String;

    .line 189
    .line 190
    monitor-enter p0

    .line 191
    :try_start_c
    iget-wide p1, p0, Lq8/R7;->p0:J

    .line 192
    .line 193
    const-wide/16 v2, 0x80

    .line 194
    .line 195
    or-long/2addr p1, v2

    .line 196
    iput-wide p1, p0, Lq8/R7;->p0:J

    .line 197
    .line 198
    monitor-exit p0
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_6

    .line 199
    invoke-virtual {p0, v0}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 200
    .line 201
    .line 202
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 203
    .line 204
    .line 205
    return v1

    .line 206
    :catchall_6
    move-exception p1

    .line 207
    :try_start_d
    monitor-exit p0
    :try_end_d
    .catchall {:try_start_d .. :try_end_d} :catchall_6

    .line 208
    throw p1

    .line 209
    :cond_7
    const/16 v0, 0x1a8

    .line 210
    .line 211
    if-ne v0, p1, :cond_8

    .line 212
    .line 213
    check-cast p2, Ljava/lang/String;

    .line 214
    .line 215
    iput-object p2, p0, Lq8/Q7;->k0:Ljava/lang/String;

    .line 216
    .line 217
    monitor-enter p0

    .line 218
    :try_start_e
    iget-wide p1, p0, Lq8/R7;->p0:J

    .line 219
    .line 220
    const-wide/16 v2, 0x100

    .line 221
    .line 222
    or-long/2addr p1, v2

    .line 223
    iput-wide p1, p0, Lq8/R7;->p0:J

    .line 224
    .line 225
    monitor-exit p0
    :try_end_e
    .catchall {:try_start_e .. :try_end_e} :catchall_7

    .line 226
    invoke-virtual {p0, v0}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 227
    .line 228
    .line 229
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 230
    .line 231
    .line 232
    return v1

    .line 233
    :catchall_7
    move-exception p1

    .line 234
    :try_start_f
    monitor-exit p0
    :try_end_f
    .catchall {:try_start_f .. :try_end_f} :catchall_7

    .line 235
    throw p1

    .line 236
    :cond_8
    const/16 v0, 0x143

    .line 237
    .line 238
    if-ne v0, p1, :cond_9

    .line 239
    .line 240
    check-cast p2, Ljava/lang/Integer;

    .line 241
    .line 242
    iput-object p2, p0, Lq8/Q7;->f0:Ljava/lang/Integer;

    .line 243
    .line 244
    monitor-enter p0

    .line 245
    :try_start_10
    iget-wide p1, p0, Lq8/R7;->p0:J

    .line 246
    .line 247
    const-wide/16 v2, 0x200

    .line 248
    .line 249
    or-long/2addr p1, v2

    .line 250
    iput-wide p1, p0, Lq8/R7;->p0:J

    .line 251
    .line 252
    monitor-exit p0
    :try_end_10
    .catchall {:try_start_10 .. :try_end_10} :catchall_8

    .line 253
    invoke-virtual {p0, v0}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 254
    .line 255
    .line 256
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 257
    .line 258
    .line 259
    return v1

    .line 260
    :catchall_8
    move-exception p1

    .line 261
    :try_start_11
    monitor-exit p0
    :try_end_11
    .catchall {:try_start_11 .. :try_end_11} :catchall_8

    .line 262
    throw p1

    .line 263
    :cond_9
    const/16 v0, 0x1c

    .line 264
    .line 265
    if-ne v0, p1, :cond_a

    .line 266
    .line 267
    check-cast p2, Lcom/apple/android/music/i0;

    .line 268
    .line 269
    iput-object p2, p0, Lq8/Q7;->g0:Lcom/apple/android/music/i0;

    .line 270
    .line 271
    monitor-enter p0

    .line 272
    :try_start_12
    iget-wide p1, p0, Lq8/R7;->p0:J

    .line 273
    .line 274
    const-wide/16 v2, 0x400

    .line 275
    .line 276
    or-long/2addr p1, v2

    .line 277
    iput-wide p1, p0, Lq8/R7;->p0:J

    .line 278
    .line 279
    monitor-exit p0
    :try_end_12
    .catchall {:try_start_12 .. :try_end_12} :catchall_9

    .line 280
    invoke-virtual {p0, v0}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 281
    .line 282
    .line 283
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 284
    .line 285
    .line 286
    return v1

    .line 287
    :catchall_9
    move-exception p1

    .line 288
    :try_start_13
    monitor-exit p0
    :try_end_13
    .catchall {:try_start_13 .. :try_end_13} :catchall_9

    .line 289
    throw p1

    .line 290
    :cond_a
    const/16 v0, 0x83

    .line 291
    .line 292
    if-ne v0, p1, :cond_b

    .line 293
    .line 294
    check-cast p2, Ljava/lang/Integer;

    .line 295
    .line 296
    iput-object p2, p0, Lq8/Q7;->m0:Ljava/lang/Integer;

    .line 297
    .line 298
    monitor-enter p0

    .line 299
    :try_start_14
    iget-wide p1, p0, Lq8/R7;->p0:J

    .line 300
    .line 301
    const-wide/16 v2, 0x800

    .line 302
    .line 303
    or-long/2addr p1, v2

    .line 304
    iput-wide p1, p0, Lq8/R7;->p0:J

    .line 305
    .line 306
    monitor-exit p0
    :try_end_14
    .catchall {:try_start_14 .. :try_end_14} :catchall_a

    .line 307
    invoke-virtual {p0, v0}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 308
    .line 309
    .line 310
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 311
    .line 312
    .line 313
    return v1

    .line 314
    :catchall_a
    move-exception p1

    .line 315
    :try_start_15
    monitor-exit p0
    :try_end_15
    .catchall {:try_start_15 .. :try_end_15} :catchall_a

    .line 316
    throw p1

    .line 317
    :cond_b
    const/16 v0, 0x1b9

    .line 318
    .line 319
    if-ne v0, p1, :cond_c

    .line 320
    .line 321
    check-cast p2, Ljava/lang/String;

    .line 322
    .line 323
    iput-object p2, p0, Lq8/Q7;->i0:Ljava/lang/String;

    .line 324
    .line 325
    monitor-enter p0

    .line 326
    :try_start_16
    iget-wide p1, p0, Lq8/R7;->p0:J

    .line 327
    .line 328
    const-wide/16 v2, 0x1000

    .line 329
    .line 330
    or-long/2addr p1, v2

    .line 331
    iput-wide p1, p0, Lq8/R7;->p0:J

    .line 332
    .line 333
    monitor-exit p0
    :try_end_16
    .catchall {:try_start_16 .. :try_end_16} :catchall_b

    .line 334
    invoke-virtual {p0, v0}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 335
    .line 336
    .line 337
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 338
    .line 339
    .line 340
    return v1

    .line 341
    :catchall_b
    move-exception p1

    .line 342
    :try_start_17
    monitor-exit p0
    :try_end_17
    .catchall {:try_start_17 .. :try_end_17} :catchall_b

    .line 343
    throw p1

    .line 344
    :cond_c
    const/4 p0, 0x0

    .line 345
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
    iget-wide v2, v1, Lq8/R7;->p0:J

    .line 5
    .line 6
    const-wide/16 v4, 0x0

    .line 7
    .line 8
    iput-wide v4, v1, Lq8/R7;->p0:J

    .line 9
    .line 10
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    iget-boolean v0, v1, Lq8/Q7;->o0:Z

    .line 12
    .line 13
    iget-boolean v6, v1, Lq8/Q7;->n0:Z

    .line 14
    .line 15
    iget-object v7, v1, Lq8/Q7;->h0:Ljava/lang/String;

    .line 16
    .line 17
    iget-object v8, v1, Lq8/Q7;->e0:Ljava/lang/String;

    .line 18
    .line 19
    iget-object v9, v1, Lq8/Q7;->j0:Ljava/lang/Integer;

    .line 20
    .line 21
    iget-object v10, v1, Lq8/Q7;->l0:Ljava/lang/String;

    .line 22
    .line 23
    iget-object v13, v1, Lq8/Q7;->d0:Ljava/lang/String;

    .line 24
    .line 25
    iget-object v11, v1, Lq8/Q7;->k0:Ljava/lang/String;

    .line 26
    .line 27
    iget-object v12, v1, Lq8/Q7;->f0:Ljava/lang/Integer;

    .line 28
    .line 29
    iget-object v14, v1, Lq8/Q7;->g0:Lcom/apple/android/music/i0;

    .line 30
    .line 31
    iget-object v15, v1, Lq8/Q7;->m0:Ljava/lang/Integer;

    .line 32
    .line 33
    move-wide/from16 v22, v4

    .line 34
    .line 35
    iget-object v4, v1, Lq8/Q7;->i0:Ljava/lang/String;

    .line 36
    .line 37
    const-wide/16 v16, 0x2008

    .line 38
    .line 39
    and-long v18, v2, v16

    .line 40
    .line 41
    cmp-long v5, v18, v22

    .line 42
    .line 43
    const/16 v18, 0x8

    .line 44
    .line 45
    const/16 v19, 0x1

    .line 46
    .line 47
    const/16 v20, 0x0

    .line 48
    .line 49
    if-eqz v5, :cond_3

    .line 50
    .line 51
    if-nez v7, :cond_0

    .line 52
    .line 53
    move/from16 v21, v19

    .line 54
    .line 55
    goto :goto_0

    .line 56
    :cond_0
    move/from16 v21, v20

    .line 57
    .line 58
    :goto_0
    if-eqz v5, :cond_2

    .line 59
    .line 60
    if-eqz v21, :cond_1

    .line 61
    .line 62
    const-wide/32 v24, 0x80000

    .line 63
    .line 64
    .line 65
    :goto_1
    or-long v2, v2, v24

    .line 66
    .line 67
    goto :goto_2

    .line 68
    :cond_1
    const-wide/32 v24, 0x40000

    .line 69
    .line 70
    .line 71
    goto :goto_1

    .line 72
    :cond_2
    :goto_2
    if-eqz v21, :cond_3

    .line 73
    .line 74
    move/from16 v5, v18

    .line 75
    .line 76
    goto :goto_3

    .line 77
    :cond_3
    move/from16 v5, v20

    .line 78
    .line 79
    :goto_3
    const-wide/16 v24, 0x2020

    .line 80
    .line 81
    and-long v26, v2, v24

    .line 82
    .line 83
    cmp-long v21, v26, v22

    .line 84
    .line 85
    if-eqz v21, :cond_7

    .line 86
    .line 87
    invoke-static {v9}, Landroidx/databinding/ViewDataBinding;->e0(Ljava/lang/Integer;)I

    .line 88
    .line 89
    .line 90
    move-result v9

    .line 91
    if-nez v9, :cond_4

    .line 92
    .line 93
    move/from16 v9, v19

    .line 94
    .line 95
    goto :goto_4

    .line 96
    :cond_4
    move/from16 v9, v20

    .line 97
    .line 98
    :goto_4
    if-eqz v21, :cond_6

    .line 99
    .line 100
    if-eqz v9, :cond_5

    .line 101
    .line 102
    const-wide/32 v26, 0x800000

    .line 103
    .line 104
    .line 105
    :goto_5
    or-long v2, v2, v26

    .line 106
    .line 107
    goto :goto_6

    .line 108
    :cond_5
    const-wide/32 v26, 0x400000

    .line 109
    .line 110
    .line 111
    goto :goto_5

    .line 112
    :cond_6
    :goto_6
    if-eqz v9, :cond_7

    .line 113
    .line 114
    move/from16 v9, v18

    .line 115
    .line 116
    goto :goto_7

    .line 117
    :cond_7
    move/from16 v9, v20

    .line 118
    .line 119
    :goto_7
    const-wide/16 v26, 0x2040

    .line 120
    .line 121
    and-long v28, v2, v26

    .line 122
    .line 123
    cmp-long v21, v28, v22

    .line 124
    .line 125
    if-eqz v21, :cond_c

    .line 126
    .line 127
    if-nez v10, :cond_8

    .line 128
    .line 129
    move/from16 v28, v19

    .line 130
    .line 131
    goto :goto_8

    .line 132
    :cond_8
    move/from16 v28, v20

    .line 133
    .line 134
    :goto_8
    if-eqz v21, :cond_a

    .line 135
    .line 136
    if-eqz v28, :cond_9

    .line 137
    .line 138
    const-wide/32 v29, 0x20000

    .line 139
    .line 140
    .line 141
    :goto_9
    or-long v2, v2, v29

    .line 142
    .line 143
    goto :goto_a

    .line 144
    :cond_9
    const-wide/32 v29, 0x10000

    .line 145
    .line 146
    .line 147
    goto :goto_9

    .line 148
    :cond_a
    :goto_a
    if-eqz v28, :cond_b

    .line 149
    .line 150
    goto :goto_b

    .line 151
    :cond_b
    move/from16 v18, v20

    .line 152
    .line 153
    :goto_b
    move/from16 v31, v18

    .line 154
    .line 155
    goto :goto_c

    .line 156
    :cond_c
    move/from16 v31, v20

    .line 157
    .line 158
    :goto_c
    const-wide/16 v28, 0x2a80

    .line 159
    .line 160
    and-long v32, v2, v28

    .line 161
    .line 162
    cmp-long v18, v32, v22

    .line 163
    .line 164
    if-eqz v18, :cond_d

    .line 165
    .line 166
    invoke-static {v15}, Landroidx/databinding/ViewDataBinding;->e0(Ljava/lang/Integer;)I

    .line 167
    .line 168
    .line 169
    move-result v15

    .line 170
    goto :goto_d

    .line 171
    :cond_d
    move/from16 v15, v20

    .line 172
    .line 173
    :goto_d
    const-wide/16 v32, 0x2100

    .line 174
    .line 175
    and-long v34, v2, v32

    .line 176
    .line 177
    cmp-long v18, v34, v22

    .line 178
    .line 179
    if-eqz v18, :cond_10

    .line 180
    .line 181
    if-nez v11, :cond_e

    .line 182
    .line 183
    move/from16 v21, v19

    .line 184
    .line 185
    goto :goto_e

    .line 186
    :cond_e
    move/from16 v21, v20

    .line 187
    .line 188
    :goto_e
    if-eqz v18, :cond_11

    .line 189
    .line 190
    if-eqz v21, :cond_f

    .line 191
    .line 192
    const-wide/32 v34, 0x8000

    .line 193
    .line 194
    .line 195
    :goto_f
    or-long v2, v2, v34

    .line 196
    .line 197
    goto :goto_10

    .line 198
    :cond_f
    const-wide/16 v34, 0x4000

    .line 199
    .line 200
    goto :goto_f

    .line 201
    :cond_10
    move/from16 v21, v20

    .line 202
    .line 203
    :cond_11
    :goto_10
    const-wide/16 v34, 0x2400

    .line 204
    .line 205
    and-long v36, v2, v34

    .line 206
    .line 207
    cmp-long v18, v36, v22

    .line 208
    .line 209
    move-wide/from16 v36, v2

    .line 210
    .line 211
    if-eqz v18, :cond_15

    .line 212
    .line 213
    sget-object v2, Lcom/apple/android/music/i0;->CIRCLE:Lcom/apple/android/music/i0;

    .line 214
    .line 215
    if-ne v14, v2, :cond_12

    .line 216
    .line 217
    goto :goto_11

    .line 218
    :cond_12
    move/from16 v19, v20

    .line 219
    .line 220
    :goto_11
    if-eqz v18, :cond_14

    .line 221
    .line 222
    if-eqz v19, :cond_13

    .line 223
    .line 224
    const-wide/32 v2, 0x200000

    .line 225
    .line 226
    .line 227
    :goto_12
    or-long v2, v36, v2

    .line 228
    .line 229
    goto :goto_13

    .line 230
    :cond_13
    const-wide/32 v2, 0x100000

    .line 231
    .line 232
    .line 233
    goto :goto_12

    .line 234
    :cond_14
    move-wide/from16 v2, v36

    .line 235
    .line 236
    :goto_13
    move/from16 v14, v19

    .line 237
    .line 238
    goto :goto_14

    .line 239
    :cond_15
    move/from16 v14, v20

    .line 240
    .line 241
    :goto_14
    and-long v18, v2, v32

    .line 242
    .line 243
    cmp-long v18, v18, v22

    .line 244
    .line 245
    if-eqz v18, :cond_17

    .line 246
    .line 247
    if-eqz v21, :cond_16

    .line 248
    .line 249
    const-string v11, ""

    .line 250
    .line 251
    :cond_16
    invoke-static {v11}, Landroid/text/Html;->fromHtml(Ljava/lang/String;)Landroid/text/Spanned;

    .line 252
    .line 253
    .line 254
    move-result-object v11

    .line 255
    goto :goto_15

    .line 256
    :cond_17
    const/4 v11, 0x0

    .line 257
    :goto_15
    and-long v16, v2, v16

    .line 258
    .line 259
    cmp-long v16, v16, v22

    .line 260
    .line 261
    move-wide/from16 v32, v2

    .line 262
    .line 263
    if-eqz v16, :cond_18

    .line 264
    .line 265
    iget-object v2, v1, Lq8/Q7;->X:Lcom/apple/android/music/common/views/CustomTextView;

    .line 266
    .line 267
    invoke-static {v2, v7}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 268
    .line 269
    .line 270
    iget-object v2, v1, Lq8/Q7;->X:Lcom/apple/android/music/common/views/CustomTextView;

    .line 271
    .line 272
    invoke-virtual {v2, v5}, Landroid/view/View;->setVisibility(I)V

    .line 273
    .line 274
    .line 275
    :cond_18
    if-eqz v18, :cond_19

    .line 276
    .line 277
    iget-object v2, v1, Lq8/Q7;->Y:Lcom/apple/android/music/common/views/CustomTextView;

    .line 278
    .line 279
    invoke-static {v2, v11}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 280
    .line 281
    .line 282
    :cond_19
    and-long v2, v32, v24

    .line 283
    .line 284
    cmp-long v2, v2, v22

    .line 285
    .line 286
    if-eqz v2, :cond_1a

    .line 287
    .line 288
    iget-object v2, v1, Lq8/Q7;->Z:Landroid/view/View;

    .line 289
    .line 290
    invoke-virtual {v2, v9}, Landroid/view/View;->setVisibility(I)V

    .line 291
    .line 292
    .line 293
    :cond_1a
    const-wide/16 v2, 0x2010

    .line 294
    .line 295
    and-long v2, v32, v2

    .line 296
    .line 297
    cmp-long v2, v2, v22

    .line 298
    .line 299
    if-eqz v2, :cond_1b

    .line 300
    .line 301
    iget-object v2, v1, Lq8/Q7;->a0:Lcom/apple/android/music/common/CustomImageView;

    .line 302
    .line 303
    invoke-virtual {v2, v8}, Lcom/apple/android/music/common/CustomImageView;->setBackgroundColor(Ljava/lang/String;)V

    .line 304
    .line 305
    .line 306
    :cond_1b
    and-long v2, v32, v34

    .line 307
    .line 308
    cmp-long v2, v2, v22

    .line 309
    .line 310
    if-eqz v2, :cond_1c

    .line 311
    .line 312
    iget-object v2, v1, Lq8/Q7;->a0:Lcom/apple/android/music/common/CustomImageView;

    .line 313
    .line 314
    invoke-virtual {v2, v14}, Lcom/apple/android/music/common/CustomImageView;->setCircularImage(Z)V

    .line 315
    .line 316
    .line 317
    :cond_1c
    and-long v2, v32, v28

    .line 318
    .line 319
    cmp-long v2, v2, v22

    .line 320
    .line 321
    if-eqz v2, :cond_1d

    .line 322
    .line 323
    iget-object v2, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 324
    .line 325
    move-object v11, v2

    .line 326
    check-cast v11, Lq8/w0;

    .line 327
    .line 328
    move-object/from16 v19, v12

    .line 329
    .line 330
    iget-object v12, v1, Lq8/Q7;->a0:Lcom/apple/android/music/common/CustomImageView;

    .line 331
    .line 332
    sget-object v17, Lj7/a;->SPECIFIC_RECTANGLE:Lj7/a;

    .line 333
    .line 334
    const/16 v16, 0x0

    .line 335
    .line 336
    const/16 v18, 0x0

    .line 337
    .line 338
    const/4 v14, 0x0

    .line 339
    move/from16 v20, v15

    .line 340
    .line 341
    const/4 v15, 0x0

    .line 342
    const/16 v21, 0x0

    .line 343
    .line 344
    invoke-static/range {v11 .. v21}, Lq8/G0;->n(Lq8/w0;Landroid/view/View;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;ZLj7/a;Lcom/apple/android/music/i0;Ljava/lang/Integer;IZ)V

    .line 345
    .line 346
    .line 347
    :cond_1d
    and-long v2, v32, v26

    .line 348
    .line 349
    cmp-long v2, v2, v22

    .line 350
    .line 351
    if-eqz v2, :cond_1e

    .line 352
    .line 353
    iget-object v2, v1, Lq8/Q7;->b0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 354
    .line 355
    invoke-static {v2, v10}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 356
    .line 357
    .line 358
    iget-object v2, v1, Lq8/Q7;->b0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 359
    .line 360
    move/from16 v3, v31

    .line 361
    .line 362
    invoke-virtual {v2, v3}, Landroid/view/View;->setVisibility(I)V

    .line 363
    .line 364
    .line 365
    :cond_1e
    const-wide/16 v2, 0x3000

    .line 366
    .line 367
    and-long v2, v32, v2

    .line 368
    .line 369
    cmp-long v2, v2, v22

    .line 370
    .line 371
    if-eqz v2, :cond_1f

    .line 372
    .line 373
    iget-object v2, v1, Lq8/Q7;->c0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 374
    .line 375
    invoke-static {v2, v4}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 376
    .line 377
    .line 378
    :cond_1f
    const-wide/16 v2, 0x3006

    .line 379
    .line 380
    and-long v2, v32, v2

    .line 381
    .line 382
    cmp-long v2, v2, v22

    .line 383
    .line 384
    if-eqz v2, :cond_20

    .line 385
    .line 386
    iget-object v1, v1, Lq8/Q7;->c0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 387
    .line 388
    invoke-static {v1, v6, v0, v4}, Lq8/T1;->a(Lcom/apple/android/music/common/views/CustomTextView;ZZLjava/lang/CharSequence;)V

    .line 389
    .line 390
    .line 391
    :cond_20
    return-void

    .line 392
    :catchall_0
    move-exception v0

    .line 393
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 394
    throw v0
.end method

.method public final v()Z
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-wide v0, p0, Lq8/R7;->p0:J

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
    const-wide/16 v0, 0x2000

    .line 3
    .line 4
    :try_start_0
    iput-wide v0, p0, Lq8/R7;->p0:J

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
