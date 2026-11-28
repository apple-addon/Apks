.class public final Lq8/Te;
.super Lq8/Se;
.source "MusicApp"


# static fields
.field public static final r0:Landroidx/databinding/ViewDataBinding$f;

.field public static final s0:Landroid/util/SparseIntArray;


# instance fields
.field public q0:J


# direct methods
.method static constructor <clinit>()V
    .locals 5

    .line 1
    new-instance v0, Landroidx/databinding/ViewDataBinding$f;

    .line 2
    .line 3
    const/4 v1, 0x7

    .line 4
    invoke-direct {v0, v1}, Landroidx/databinding/ViewDataBinding$f;-><init>(I)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lq8/Te;->r0:Landroidx/databinding/ViewDataBinding$f;

    .line 8
    .line 9
    const-string v1, "calendar_badge_extra_small"

    .line 10
    .line 11
    filled-new-array {v1}, [Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    const/4 v2, 0x5

    .line 16
    filled-new-array {v2}, [I

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    const v3, 0x7f0d0161

    .line 21
    .line 22
    .line 23
    filled-new-array {v3}, [I

    .line 24
    .line 25
    .line 26
    move-result-object v3

    .line 27
    const/4 v4, 0x0

    .line 28
    invoke-virtual {v0, v4, v1, v2, v3}, Landroidx/databinding/ViewDataBinding$f;->a(I[Ljava/lang/String;[I[I)V

    .line 29
    .line 30
    .line 31
    new-instance v0, Landroid/util/SparseIntArray;

    .line 32
    .line 33
    invoke-direct {v0}, Landroid/util/SparseIntArray;-><init>()V

    .line 34
    .line 35
    .line 36
    sput-object v0, Lq8/Te;->s0:Landroid/util/SparseIntArray;

    .line 37
    .line 38
    const v1, 0x7f0a067d

    .line 39
    .line 40
    .line 41
    const/4 v2, 0x6

    .line 42
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 43
    .line 44
    .line 45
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
    check-cast p3, Lq8/x1;

    .line 5
    .line 6
    if-nez p2, :cond_1

    .line 7
    .line 8
    monitor-enter p0

    .line 9
    :try_start_0
    iget-wide p1, p0, Lq8/Te;->q0:J

    .line 10
    .line 11
    const-wide/16 v0, 0x1

    .line 12
    .line 13
    or-long/2addr p1, v0

    .line 14
    iput-wide p1, p0, Lq8/Te;->q0:J

    .line 15
    .line 16
    monitor-exit p0

    .line 17
    const/4 p0, 0x1

    .line 18
    return p0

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
    :goto_0
    const/4 p0, 0x0

    .line 23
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
    iput p1, p0, Lq8/Se;->l0:F

    .line 13
    .line 14
    monitor-enter p0

    .line 15
    :try_start_0
    iget-wide p1, p0, Lq8/Te;->q0:J

    .line 16
    .line 17
    const-wide/16 v2, 0x2

    .line 18
    .line 19
    or-long/2addr p1, v2

    .line 20
    iput-wide p1, p0, Lq8/Te;->q0:J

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
    iput-boolean p1, p0, Lq8/Se;->n0:Z

    .line 44
    .line 45
    monitor-enter p0

    .line 46
    :try_start_2
    iget-wide p1, p0, Lq8/Te;->q0:J

    .line 47
    .line 48
    const-wide/16 v2, 0x4

    .line 49
    .line 50
    or-long/2addr p1, v2

    .line 51
    iput-wide p1, p0, Lq8/Te;->q0:J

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
    iput-boolean p1, p0, Lq8/Se;->m0:Z

    .line 75
    .line 76
    monitor-enter p0

    .line 77
    :try_start_4
    iget-wide p1, p0, Lq8/Te;->q0:J

    .line 78
    .line 79
    const-wide/16 v2, 0x8

    .line 80
    .line 81
    or-long/2addr p1, v2

    .line 82
    iput-wide p1, p0, Lq8/Te;->q0:J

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
    iput-object p2, p0, Lq8/Se;->e0:Ljava/lang/String;

    .line 102
    .line 103
    monitor-enter p0

    .line 104
    :try_start_6
    iget-wide p1, p0, Lq8/Te;->q0:J

    .line 105
    .line 106
    const-wide/16 v2, 0x10

    .line 107
    .line 108
    or-long/2addr p1, v2

    .line 109
    iput-wide p1, p0, Lq8/Te;->q0:J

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
    const/16 v1, 0x127

    .line 123
    .line 124
    if-ne v1, p1, :cond_4

    .line 125
    .line 126
    check-cast p2, Ljava/lang/String;

    .line 127
    .line 128
    iput-object p2, p0, Lq8/Se;->o0:Ljava/lang/String;

    .line 129
    .line 130
    monitor-enter p0

    .line 131
    :try_start_8
    iget-wide p1, p0, Lq8/Te;->q0:J

    .line 132
    .line 133
    const-wide/16 v2, 0x20

    .line 134
    .line 135
    or-long/2addr p1, v2

    .line 136
    iput-wide p1, p0, Lq8/Te;->q0:J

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
    const/16 v1, 0xbe

    .line 150
    .line 151
    if-ne v1, p1, :cond_5

    .line 152
    .line 153
    check-cast p2, Ljava/lang/String;

    .line 154
    .line 155
    iput-object p2, p0, Lq8/Se;->d0:Ljava/lang/String;

    .line 156
    .line 157
    monitor-enter p0

    .line 158
    :try_start_a
    iget-wide p1, p0, Lq8/Te;->q0:J

    .line 159
    .line 160
    const-wide/16 v2, 0x40

    .line 161
    .line 162
    or-long/2addr p1, v2

    .line 163
    iput-wide p1, p0, Lq8/Te;->q0:J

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
    const/16 v1, 0x6c

    .line 177
    .line 178
    if-ne v1, p1, :cond_6

    .line 179
    .line 180
    check-cast p2, Ljava/lang/String;

    .line 181
    .line 182
    iput-object p2, p0, Lq8/Se;->j0:Ljava/lang/String;

    .line 183
    .line 184
    monitor-enter p0

    .line 185
    :try_start_c
    iget-wide p1, p0, Lq8/Te;->q0:J

    .line 186
    .line 187
    const-wide/16 v2, 0x80

    .line 188
    .line 189
    or-long/2addr p1, v2

    .line 190
    iput-wide p1, p0, Lq8/Te;->q0:J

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
    const/16 v1, 0x1a8

    .line 204
    .line 205
    if-ne v1, p1, :cond_7

    .line 206
    .line 207
    check-cast p2, Ljava/lang/String;

    .line 208
    .line 209
    iput-object p2, p0, Lq8/Se;->i0:Ljava/lang/String;

    .line 210
    .line 211
    monitor-enter p0

    .line 212
    :try_start_e
    iget-wide p1, p0, Lq8/Te;->q0:J

    .line 213
    .line 214
    const-wide/16 v2, 0x100

    .line 215
    .line 216
    or-long/2addr p1, v2

    .line 217
    iput-wide p1, p0, Lq8/Te;->q0:J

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
    const/16 v1, 0x143

    .line 231
    .line 232
    if-ne v1, p1, :cond_8

    .line 233
    .line 234
    check-cast p2, Ljava/lang/Integer;

    .line 235
    .line 236
    iput-object p2, p0, Lq8/Se;->f0:Ljava/lang/Integer;

    .line 237
    .line 238
    monitor-enter p0

    .line 239
    :try_start_10
    iget-wide p1, p0, Lq8/Te;->q0:J

    .line 240
    .line 241
    const-wide/16 v2, 0x200

    .line 242
    .line 243
    or-long/2addr p1, v2

    .line 244
    iput-wide p1, p0, Lq8/Te;->q0:J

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
    const/16 v1, 0x1c

    .line 258
    .line 259
    if-ne v1, p1, :cond_9

    .line 260
    .line 261
    check-cast p2, Lcom/apple/android/music/i0;

    .line 262
    .line 263
    iput-object p2, p0, Lq8/Se;->g0:Lcom/apple/android/music/i0;

    .line 264
    .line 265
    monitor-enter p0

    .line 266
    :try_start_12
    iget-wide p1, p0, Lq8/Te;->q0:J

    .line 267
    .line 268
    const-wide/16 v2, 0x400

    .line 269
    .line 270
    or-long/2addr p1, v2

    .line 271
    iput-wide p1, p0, Lq8/Te;->q0:J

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
    const/16 v1, 0x83

    .line 285
    .line 286
    if-ne v1, p1, :cond_a

    .line 287
    .line 288
    check-cast p2, Ljava/lang/Integer;

    .line 289
    .line 290
    iput-object p2, p0, Lq8/Se;->k0:Ljava/lang/Integer;

    .line 291
    .line 292
    monitor-enter p0

    .line 293
    :try_start_14
    iget-wide p1, p0, Lq8/Te;->q0:J

    .line 294
    .line 295
    const-wide/16 v2, 0x800

    .line 296
    .line 297
    or-long/2addr p1, v2

    .line 298
    iput-wide p1, p0, Lq8/Te;->q0:J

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
    const/16 v1, 0x67

    .line 312
    .line 313
    if-ne v1, p1, :cond_b

    .line 314
    .line 315
    check-cast p2, Ljava/lang/String;

    .line 316
    .line 317
    iput-object p2, p0, Lq8/Se;->p0:Ljava/lang/String;

    .line 318
    .line 319
    monitor-enter p0

    .line 320
    :try_start_16
    iget-wide p1, p0, Lq8/Te;->q0:J

    .line 321
    .line 322
    const-wide/16 v2, 0x1000

    .line 323
    .line 324
    or-long/2addr p1, v2

    .line 325
    iput-wide p1, p0, Lq8/Te;->q0:J

    .line 326
    .line 327
    monitor-exit p0
    :try_end_16
    .catchall {:try_start_16 .. :try_end_16} :catchall_b

    .line 328
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 329
    .line 330
    .line 331
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 332
    .line 333
    .line 334
    return v0

    .line 335
    :catchall_b
    move-exception p1

    .line 336
    :try_start_17
    monitor-exit p0
    :try_end_17
    .catchall {:try_start_17 .. :try_end_17} :catchall_b

    .line 337
    throw p1

    .line 338
    :cond_b
    const/16 v1, 0x1b9

    .line 339
    .line 340
    if-ne v1, p1, :cond_c

    .line 341
    .line 342
    check-cast p2, Ljava/lang/String;

    .line 343
    .line 344
    iput-object p2, p0, Lq8/Se;->h0:Ljava/lang/String;

    .line 345
    .line 346
    monitor-enter p0

    .line 347
    :try_start_18
    iget-wide p1, p0, Lq8/Te;->q0:J

    .line 348
    .line 349
    const-wide/16 v2, 0x2000

    .line 350
    .line 351
    or-long/2addr p1, v2

    .line 352
    iput-wide p1, p0, Lq8/Te;->q0:J

    .line 353
    .line 354
    monitor-exit p0
    :try_end_18
    .catchall {:try_start_18 .. :try_end_18} :catchall_c

    .line 355
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 356
    .line 357
    .line 358
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 359
    .line 360
    .line 361
    return v0

    .line 362
    :catchall_c
    move-exception p1

    .line 363
    :try_start_19
    monitor-exit p0
    :try_end_19
    .catchall {:try_start_19 .. :try_end_19} :catchall_c

    .line 364
    throw p1

    .line 365
    :cond_c
    const/4 p0, 0x0

    .line 366
    return p0
.end method

.method public final l()V
    .locals 46

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v2, v1, Lq8/Te;->q0:J

    .line 5
    .line 6
    const-wide/16 v4, 0x0

    .line 7
    .line 8
    iput-wide v4, v1, Lq8/Te;->q0:J

    .line 9
    .line 10
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    iget v0, v1, Lq8/Se;->l0:F

    .line 12
    .line 13
    iget-boolean v6, v1, Lq8/Se;->n0:Z

    .line 14
    .line 15
    iget-boolean v7, v1, Lq8/Se;->m0:Z

    .line 16
    .line 17
    iget-object v8, v1, Lq8/Se;->e0:Ljava/lang/String;

    .line 18
    .line 19
    iget-object v9, v1, Lq8/Se;->o0:Ljava/lang/String;

    .line 20
    .line 21
    iget-object v12, v1, Lq8/Se;->d0:Ljava/lang/String;

    .line 22
    .line 23
    iget-object v10, v1, Lq8/Se;->j0:Ljava/lang/String;

    .line 24
    .line 25
    iget-object v11, v1, Lq8/Se;->i0:Ljava/lang/String;

    .line 26
    .line 27
    iget-object v13, v1, Lq8/Se;->f0:Ljava/lang/Integer;

    .line 28
    .line 29
    iget-object v14, v1, Lq8/Se;->g0:Lcom/apple/android/music/i0;

    .line 30
    .line 31
    iget-object v15, v1, Lq8/Se;->k0:Ljava/lang/Integer;

    .line 32
    .line 33
    move-wide/from16 v21, v4

    .line 34
    .line 35
    iget-object v4, v1, Lq8/Se;->p0:Ljava/lang/String;

    .line 36
    .line 37
    iget-object v5, v1, Lq8/Se;->h0:Ljava/lang/String;

    .line 38
    .line 39
    const-wide/16 v16, 0x4a40

    .line 40
    .line 41
    and-long v18, v2, v16

    .line 42
    .line 43
    cmp-long v18, v18, v21

    .line 44
    .line 45
    const/16 v19, 0x0

    .line 46
    .line 47
    if-eqz v18, :cond_0

    .line 48
    .line 49
    invoke-static {v15}, Landroidx/databinding/ViewDataBinding;->e0(Ljava/lang/Integer;)I

    .line 50
    .line 51
    .line 52
    move-result v15

    .line 53
    goto :goto_0

    .line 54
    :cond_0
    move/from16 v15, v19

    .line 55
    .line 56
    :goto_0
    const-wide/16 v23, 0x4080

    .line 57
    .line 58
    and-long v25, v2, v23

    .line 59
    .line 60
    cmp-long v18, v25, v21

    .line 61
    .line 62
    const/16 v20, 0x8

    .line 63
    .line 64
    const/16 v25, 0x1

    .line 65
    .line 66
    if-eqz v18, :cond_7

    .line 67
    .line 68
    if-nez v10, :cond_1

    .line 69
    .line 70
    move/from16 v26, v25

    .line 71
    .line 72
    goto :goto_1

    .line 73
    :cond_1
    move/from16 v26, v19

    .line 74
    .line 75
    :goto_1
    invoke-static {v10}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 76
    .line 77
    .line 78
    move-result v27

    .line 79
    if-eqz v18, :cond_3

    .line 80
    .line 81
    if-eqz v26, :cond_2

    .line 82
    .line 83
    const-wide v28, 0x1000000000L

    .line 84
    .line 85
    .line 86
    .line 87
    .line 88
    :goto_2
    or-long v2, v2, v28

    .line 89
    .line 90
    goto :goto_3

    .line 91
    :cond_2
    const-wide v28, 0x800000000L

    .line 92
    .line 93
    .line 94
    .line 95
    .line 96
    goto :goto_2

    .line 97
    :cond_3
    :goto_3
    and-long v28, v2, v23

    .line 98
    .line 99
    cmp-long v18, v28, v21

    .line 100
    .line 101
    if-eqz v18, :cond_5

    .line 102
    .line 103
    if-eqz v27, :cond_4

    .line 104
    .line 105
    const-wide/32 v28, 0x100000

    .line 106
    .line 107
    .line 108
    :goto_4
    or-long v2, v2, v28

    .line 109
    .line 110
    goto :goto_5

    .line 111
    :cond_4
    const-wide/32 v28, 0x80000

    .line 112
    .line 113
    .line 114
    goto :goto_4

    .line 115
    :cond_5
    :goto_5
    if-eqz v27, :cond_6

    .line 116
    .line 117
    move/from16 v18, v20

    .line 118
    .line 119
    goto :goto_6

    .line 120
    :cond_6
    move/from16 v18, v19

    .line 121
    .line 122
    :goto_6
    move-wide/from16 v44, v2

    .line 123
    .line 124
    move/from16 v3, v26

    .line 125
    .line 126
    move-wide/from16 v26, v44

    .line 127
    .line 128
    move/from16 v2, v18

    .line 129
    .line 130
    goto :goto_7

    .line 131
    :cond_7
    move-wide/from16 v26, v2

    .line 132
    .line 133
    move/from16 v2, v19

    .line 134
    .line 135
    move v3, v2

    .line 136
    :goto_7
    const-wide/16 v28, 0x4100

    .line 137
    .line 138
    and-long v30, v26, v28

    .line 139
    .line 140
    cmp-long v18, v30, v21

    .line 141
    .line 142
    if-eqz v18, :cond_f

    .line 143
    .line 144
    if-nez v11, :cond_8

    .line 145
    .line 146
    move/from16 v30, v25

    .line 147
    .line 148
    goto :goto_8

    .line 149
    :cond_8
    move/from16 v30, v19

    .line 150
    .line 151
    :goto_8
    invoke-static {v11}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 152
    .line 153
    .line 154
    move-result v31

    .line 155
    if-eqz v18, :cond_a

    .line 156
    .line 157
    if-eqz v30, :cond_9

    .line 158
    .line 159
    const-wide/32 v32, 0x400000

    .line 160
    .line 161
    .line 162
    :goto_9
    or-long v26, v26, v32

    .line 163
    .line 164
    goto :goto_a

    .line 165
    :cond_9
    const-wide/32 v32, 0x200000

    .line 166
    .line 167
    .line 168
    goto :goto_9

    .line 169
    :cond_a
    :goto_a
    and-long v32, v26, v28

    .line 170
    .line 171
    cmp-long v18, v32, v21

    .line 172
    .line 173
    if-eqz v18, :cond_c

    .line 174
    .line 175
    if-eqz v31, :cond_b

    .line 176
    .line 177
    const-wide/32 v32, 0x4040000

    .line 178
    .line 179
    .line 180
    :goto_b
    or-long v26, v26, v32

    .line 181
    .line 182
    goto :goto_c

    .line 183
    :cond_b
    const-wide/32 v32, 0x2020000

    .line 184
    .line 185
    .line 186
    goto :goto_b

    .line 187
    :cond_c
    :goto_c
    if-eqz v31, :cond_d

    .line 188
    .line 189
    const/16 v18, 0x2

    .line 190
    .line 191
    goto :goto_d

    .line 192
    :cond_d
    move/from16 v18, v25

    .line 193
    .line 194
    :goto_d
    if-eqz v31, :cond_e

    .line 195
    .line 196
    move/from16 v31, v20

    .line 197
    .line 198
    goto :goto_e

    .line 199
    :cond_e
    move/from16 v31, v19

    .line 200
    .line 201
    :goto_e
    move/from16 v34, v18

    .line 202
    .line 203
    move/from16 v35, v31

    .line 204
    .line 205
    goto :goto_f

    .line 206
    :cond_f
    move/from16 v30, v19

    .line 207
    .line 208
    move/from16 v34, v30

    .line 209
    .line 210
    move/from16 v35, v34

    .line 211
    .line 212
    :goto_f
    const-wide/16 v31, 0x4400

    .line 213
    .line 214
    and-long v36, v26, v31

    .line 215
    .line 216
    cmp-long v18, v36, v21

    .line 217
    .line 218
    move/from16 v33, v3

    .line 219
    .line 220
    if-eqz v18, :cond_16

    .line 221
    .line 222
    sget-object v3, Lcom/apple/android/music/i0;->CIRCLE:Lcom/apple/android/music/i0;

    .line 223
    .line 224
    if-ne v14, v3, :cond_10

    .line 225
    .line 226
    move/from16 v3, v25

    .line 227
    .line 228
    goto :goto_10

    .line 229
    :cond_10
    move/from16 v3, v19

    .line 230
    .line 231
    :goto_10
    if-eqz v14, :cond_11

    .line 232
    .line 233
    goto :goto_11

    .line 234
    :cond_11
    move/from16 v25, v19

    .line 235
    .line 236
    :goto_11
    if-eqz v18, :cond_13

    .line 237
    .line 238
    if-eqz v3, :cond_12

    .line 239
    .line 240
    const-wide/32 v36, 0x10000000

    .line 241
    .line 242
    .line 243
    :goto_12
    or-long v26, v26, v36

    .line 244
    .line 245
    goto :goto_13

    .line 246
    :cond_12
    const-wide/32 v36, 0x8000000

    .line 247
    .line 248
    .line 249
    goto :goto_12

    .line 250
    :cond_13
    :goto_13
    and-long v36, v26, v31

    .line 251
    .line 252
    cmp-long v14, v36, v21

    .line 253
    .line 254
    if-eqz v14, :cond_15

    .line 255
    .line 256
    if-eqz v25, :cond_14

    .line 257
    .line 258
    const-wide v36, 0x100000000L

    .line 259
    .line 260
    .line 261
    .line 262
    .line 263
    :goto_14
    or-long v26, v26, v36

    .line 264
    .line 265
    goto :goto_15

    .line 266
    :cond_14
    const-wide v36, 0x80000000L

    .line 267
    .line 268
    .line 269
    .line 270
    .line 271
    goto :goto_14

    .line 272
    :cond_15
    :goto_15
    move v14, v3

    .line 273
    goto :goto_16

    .line 274
    :cond_16
    move/from16 v3, v19

    .line 275
    .line 276
    move v14, v3

    .line 277
    move/from16 v25, v14

    .line 278
    .line 279
    :goto_16
    const-wide/16 v36, 0x5020

    .line 280
    .line 281
    and-long v38, v26, v36

    .line 282
    .line 283
    cmp-long v18, v38, v21

    .line 284
    .line 285
    const-wide/32 v38, 0x10000

    .line 286
    .line 287
    .line 288
    if-eqz v18, :cond_18

    .line 289
    .line 290
    invoke-static {v4}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 291
    .line 292
    .line 293
    move-result v40

    .line 294
    if-eqz v18, :cond_19

    .line 295
    .line 296
    if-eqz v40, :cond_17

    .line 297
    .line 298
    or-long v26, v26, v38

    .line 299
    .line 300
    goto :goto_17

    .line 301
    :cond_17
    const-wide/32 v41, 0x8000

    .line 302
    .line 303
    .line 304
    or-long v26, v26, v41

    .line 305
    .line 306
    goto :goto_17

    .line 307
    :cond_18
    move/from16 v40, v19

    .line 308
    .line 309
    :cond_19
    :goto_17
    and-long v41, v26, v28

    .line 310
    .line 311
    cmp-long v18, v41, v21

    .line 312
    .line 313
    const/16 v41, 0x0

    .line 314
    .line 315
    if-eqz v18, :cond_1b

    .line 316
    .line 317
    if-eqz v30, :cond_1a

    .line 318
    .line 319
    const-string v11, ""

    .line 320
    .line 321
    :cond_1a
    invoke-static {v11}, Landroid/text/Html;->fromHtml(Ljava/lang/String;)Landroid/text/Spanned;

    .line 322
    .line 323
    .line 324
    move-result-object v11

    .line 325
    goto :goto_18

    .line 326
    :cond_1b
    move-object/from16 v11, v41

    .line 327
    .line 328
    :goto_18
    and-long v38, v26, v38

    .line 329
    .line 330
    cmp-long v18, v38, v21

    .line 331
    .line 332
    if-eqz v18, :cond_1c

    .line 333
    .line 334
    invoke-static {v9}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 335
    .line 336
    .line 337
    move-result v18

    .line 338
    goto :goto_19

    .line 339
    :cond_1c
    move/from16 v18, v19

    .line 340
    .line 341
    :goto_19
    and-long v38, v26, v31

    .line 342
    .line 343
    cmp-long v30, v38, v21

    .line 344
    .line 345
    move/from16 v38, v3

    .line 346
    .line 347
    if-eqz v30, :cond_22

    .line 348
    .line 349
    if-eqz v25, :cond_1d

    .line 350
    .line 351
    goto :goto_1a

    .line 352
    :cond_1d
    move/from16 v38, v19

    .line 353
    .line 354
    :goto_1a
    if-eqz v30, :cond_1f

    .line 355
    .line 356
    if-eqz v38, :cond_1e

    .line 357
    .line 358
    const-wide/32 v42, 0x41000000

    .line 359
    .line 360
    .line 361
    :goto_1b
    or-long v26, v26, v42

    .line 362
    .line 363
    goto :goto_1c

    .line 364
    :cond_1e
    const-wide/32 v42, 0x20800000

    .line 365
    .line 366
    .line 367
    goto :goto_1b

    .line 368
    :cond_1f
    :goto_1c
    if-eqz v38, :cond_20

    .line 369
    .line 370
    const/16 v25, 0x11

    .line 371
    .line 372
    goto :goto_1d

    .line 373
    :cond_20
    const v25, 0x800003

    .line 374
    .line 375
    .line 376
    :goto_1d
    if-eqz v38, :cond_21

    .line 377
    .line 378
    const/16 v30, 0x4

    .line 379
    .line 380
    goto :goto_1e

    .line 381
    :cond_21
    const/16 v30, 0x5

    .line 382
    .line 383
    :goto_1e
    move/from16 v3, v30

    .line 384
    .line 385
    move-object/from16 v30, v10

    .line 386
    .line 387
    move v10, v3

    .line 388
    move/from16 v3, v25

    .line 389
    .line 390
    goto :goto_1f

    .line 391
    :cond_22
    move-object/from16 v30, v10

    .line 392
    .line 393
    move/from16 v3, v19

    .line 394
    .line 395
    move v10, v3

    .line 396
    :goto_1f
    and-long v38, v26, v23

    .line 397
    .line 398
    cmp-long v38, v38, v21

    .line 399
    .line 400
    if-eqz v38, :cond_24

    .line 401
    .line 402
    if-eqz v33, :cond_23

    .line 403
    .line 404
    const-string v30, ""

    .line 405
    .line 406
    :cond_23
    invoke-static/range {v30 .. v30}, Landroid/text/Html;->fromHtml(Ljava/lang/String;)Landroid/text/Spanned;

    .line 407
    .line 408
    .line 409
    move-result-object v41

    .line 410
    :cond_24
    move-object/from16 v30, v11

    .line 411
    .line 412
    move-object/from16 v11, v41

    .line 413
    .line 414
    and-long v38, v26, v36

    .line 415
    .line 416
    cmp-long v33, v38, v21

    .line 417
    .line 418
    if-eqz v33, :cond_28

    .line 419
    .line 420
    if-eqz v40, :cond_25

    .line 421
    .line 422
    goto :goto_20

    .line 423
    :cond_25
    move/from16 v18, v19

    .line 424
    .line 425
    :goto_20
    if-eqz v33, :cond_27

    .line 426
    .line 427
    if-eqz v18, :cond_26

    .line 428
    .line 429
    const-wide v38, 0x400000000L

    .line 430
    .line 431
    .line 432
    .line 433
    .line 434
    :goto_21
    or-long v26, v26, v38

    .line 435
    .line 436
    goto :goto_22

    .line 437
    :cond_26
    const-wide v38, 0x200000000L

    .line 438
    .line 439
    .line 440
    .line 441
    .line 442
    goto :goto_21

    .line 443
    :cond_27
    :goto_22
    if-eqz v18, :cond_28

    .line 444
    .line 445
    move/from16 v19, v20

    .line 446
    .line 447
    :cond_28
    move-object/from16 v18, v12

    .line 448
    .line 449
    move/from16 v12, v19

    .line 450
    .line 451
    and-long v19, v26, v36

    .line 452
    .line 453
    cmp-long v19, v19, v21

    .line 454
    .line 455
    if-eqz v19, :cond_29

    .line 456
    .line 457
    move-object/from16 v19, v13

    .line 458
    .line 459
    iget-object v13, v1, Lq8/Se;->X:Lq8/x1;

    .line 460
    .line 461
    iget-object v13, v13, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 462
    .line 463
    invoke-virtual {v13, v12}, Landroid/view/View;->setVisibility(I)V

    .line 464
    .line 465
    .line 466
    goto :goto_23

    .line 467
    :cond_29
    move-object/from16 v19, v13

    .line 468
    .line 469
    :goto_23
    const-wide/16 v12, 0x5000

    .line 470
    .line 471
    and-long v12, v26, v12

    .line 472
    .line 473
    cmp-long v12, v12, v21

    .line 474
    .line 475
    if-eqz v12, :cond_2a

    .line 476
    .line 477
    iget-object v12, v1, Lq8/Se;->X:Lq8/x1;

    .line 478
    .line 479
    invoke-virtual {v12, v4}, Lq8/x1;->p0(Ljava/lang/String;)V

    .line 480
    .line 481
    .line 482
    :cond_2a
    const-wide/16 v12, 0x4000

    .line 483
    .line 484
    and-long v12, v26, v12

    .line 485
    .line 486
    cmp-long v4, v12, v21

    .line 487
    .line 488
    if-eqz v4, :cond_2b

    .line 489
    .line 490
    iget-object v4, v1, Lq8/Se;->X:Lq8/x1;

    .line 491
    .line 492
    iget-object v12, v1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 493
    .line 494
    const v13, 0x7f0603f0

    .line 495
    .line 496
    .line 497
    invoke-static {v12, v13}, Landroidx/databinding/ViewDataBinding;->p(Landroid/view/View;I)I

    .line 498
    .line 499
    .line 500
    move-result v12

    .line 501
    invoke-virtual {v4, v12}, Lq8/x1;->o0(I)V

    .line 502
    .line 503
    .line 504
    iget-object v4, v1, Lq8/Se;->X:Lq8/x1;

    .line 505
    .line 506
    iget-object v12, v1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 507
    .line 508
    const v13, 0x7f06010f

    .line 509
    .line 510
    .line 511
    invoke-static {v12, v13}, Landroidx/databinding/ViewDataBinding;->p(Landroid/view/View;I)I

    .line 512
    .line 513
    .line 514
    move-result v12

    .line 515
    invoke-virtual {v4, v12}, Lq8/x1;->q0(I)V

    .line 516
    .line 517
    .line 518
    iget-object v4, v1, Lq8/Se;->X:Lq8/x1;

    .line 519
    .line 520
    iget-object v12, v1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 521
    .line 522
    const v13, 0x7f060435

    .line 523
    .line 524
    .line 525
    invoke-static {v12, v13}, Landroidx/databinding/ViewDataBinding;->p(Landroid/view/View;I)I

    .line 526
    .line 527
    .line 528
    move-result v12

    .line 529
    invoke-virtual {v4, v12}, Lq8/x1;->s0(I)V

    .line 530
    .line 531
    .line 532
    :cond_2b
    const-wide/16 v12, 0x4020

    .line 533
    .line 534
    and-long v12, v26, v12

    .line 535
    .line 536
    cmp-long v4, v12, v21

    .line 537
    .line 538
    if-eqz v4, :cond_2c

    .line 539
    .line 540
    iget-object v4, v1, Lq8/Se;->X:Lq8/x1;

    .line 541
    .line 542
    invoke-virtual {v4, v9}, Lq8/x1;->r0(Ljava/lang/String;)V

    .line 543
    .line 544
    .line 545
    :cond_2c
    and-long v12, v26, v23

    .line 546
    .line 547
    cmp-long v4, v12, v21

    .line 548
    .line 549
    if-eqz v4, :cond_2d

    .line 550
    .line 551
    iget-object v4, v1, Lq8/Se;->Y:Lcom/apple/android/music/common/views/CustomTextView;

    .line 552
    .line 553
    invoke-static {v4, v11}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 554
    .line 555
    .line 556
    iget-object v4, v1, Lq8/Se;->Y:Lcom/apple/android/music/common/views/CustomTextView;

    .line 557
    .line 558
    invoke-virtual {v4, v2}, Landroid/view/View;->setVisibility(I)V

    .line 559
    .line 560
    .line 561
    :cond_2d
    const-wide/16 v11, 0x4002

    .line 562
    .line 563
    and-long v11, v26, v11

    .line 564
    .line 565
    cmp-long v2, v11, v21

    .line 566
    .line 567
    if-eqz v2, :cond_2e

    .line 568
    .line 569
    iget-object v2, v1, Lq8/Se;->Z:Lcom/apple/android/music/common/CustomImageView;

    .line 570
    .line 571
    invoke-virtual {v2, v0}, Lcom/apple/android/music/common/CustomImageView;->setAspectRatio(F)V

    .line 572
    .line 573
    .line 574
    :cond_2e
    const-wide/16 v11, 0x4010

    .line 575
    .line 576
    and-long v11, v26, v11

    .line 577
    .line 578
    cmp-long v0, v11, v21

    .line 579
    .line 580
    if-eqz v0, :cond_2f

    .line 581
    .line 582
    iget-object v0, v1, Lq8/Se;->Z:Lcom/apple/android/music/common/CustomImageView;

    .line 583
    .line 584
    invoke-virtual {v0, v8}, Lcom/apple/android/music/common/CustomImageView;->setBackgroundColor(Ljava/lang/String;)V

    .line 585
    .line 586
    .line 587
    :cond_2f
    and-long v8, v26, v31

    .line 588
    .line 589
    cmp-long v0, v8, v21

    .line 590
    .line 591
    if-eqz v0, :cond_30

    .line 592
    .line 593
    iget-object v0, v1, Lq8/Se;->Z:Lcom/apple/android/music/common/CustomImageView;

    .line 594
    .line 595
    invoke-virtual {v0, v14}, Lcom/apple/android/music/common/CustomImageView;->setCircularImage(Z)V

    .line 596
    .line 597
    .line 598
    iget-object v0, v1, Lq8/Se;->a0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 599
    .line 600
    invoke-virtual {v0, v3}, Landroid/widget/TextView;->setGravity(I)V

    .line 601
    .line 602
    .line 603
    iget-object v0, v1, Lq8/Se;->c0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 604
    .line 605
    invoke-virtual {v0, v3}, Landroid/widget/TextView;->setGravity(I)V

    .line 606
    .line 607
    .line 608
    sget v0, Landroidx/databinding/ViewDataBinding;->L:I

    .line 609
    .line 610
    const/16 v2, 0x11

    .line 611
    .line 612
    if-lt v0, v2, :cond_30

    .line 613
    .line 614
    iget-object v0, v1, Lq8/Se;->a0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 615
    .line 616
    invoke-virtual {v0, v10}, Landroid/view/View;->setTextAlignment(I)V

    .line 617
    .line 618
    .line 619
    :cond_30
    and-long v2, v26, v16

    .line 620
    .line 621
    cmp-long v0, v2, v21

    .line 622
    .line 623
    if-eqz v0, :cond_31

    .line 624
    .line 625
    iget-object v0, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 626
    .line 627
    move-object v10, v0

    .line 628
    check-cast v10, Lq8/w0;

    .line 629
    .line 630
    iget-object v11, v1, Lq8/Se;->Z:Lcom/apple/android/music/common/CustomImageView;

    .line 631
    .line 632
    const/16 v16, 0x0

    .line 633
    .line 634
    const/16 v17, 0x0

    .line 635
    .line 636
    const/4 v13, 0x0

    .line 637
    const/4 v14, 0x0

    .line 638
    move-object/from16 v12, v18

    .line 639
    .line 640
    move-object/from16 v18, v19

    .line 641
    .line 642
    move/from16 v19, v15

    .line 643
    .line 644
    const/4 v15, 0x0

    .line 645
    const/16 v20, 0x0

    .line 646
    .line 647
    move-object/from16 v0, v30

    .line 648
    .line 649
    invoke-static/range {v10 .. v20}, Lq8/G0;->n(Lq8/w0;Landroid/view/View;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;ZLj7/a;Lcom/apple/android/music/i0;Ljava/lang/Integer;IZ)V

    .line 650
    .line 651
    .line 652
    goto :goto_24

    .line 653
    :cond_31
    move-object/from16 v0, v30

    .line 654
    .line 655
    :goto_24
    and-long v2, v26, v28

    .line 656
    .line 657
    cmp-long v2, v2, v21

    .line 658
    .line 659
    if-eqz v2, :cond_32

    .line 660
    .line 661
    iget-object v2, v1, Lq8/Se;->a0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 662
    .line 663
    invoke-static {v2, v0}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 664
    .line 665
    .line 666
    iget-object v0, v1, Lq8/Se;->a0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 667
    .line 668
    move/from16 v2, v35

    .line 669
    .line 670
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 671
    .line 672
    .line 673
    iget-object v0, v1, Lq8/Se;->c0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 674
    .line 675
    move/from16 v2, v34

    .line 676
    .line 677
    invoke-virtual {v0, v2}, Landroid/widget/TextView;->setMaxLines(I)V

    .line 678
    .line 679
    .line 680
    :cond_32
    const-wide/16 v2, 0x6000

    .line 681
    .line 682
    and-long v2, v26, v2

    .line 683
    .line 684
    cmp-long v0, v2, v21

    .line 685
    .line 686
    if-eqz v0, :cond_33

    .line 687
    .line 688
    iget-object v0, v1, Lq8/Se;->c0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 689
    .line 690
    invoke-static {v0, v5}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 691
    .line 692
    .line 693
    :cond_33
    const-wide/16 v2, 0x600c

    .line 694
    .line 695
    and-long v2, v26, v2

    .line 696
    .line 697
    cmp-long v0, v2, v21

    .line 698
    .line 699
    if-eqz v0, :cond_34

    .line 700
    .line 701
    iget-object v0, v1, Lq8/Se;->c0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 702
    .line 703
    invoke-static {v0, v7, v6, v5}, Lq8/T1;->a(Lcom/apple/android/music/common/views/CustomTextView;ZZLjava/lang/CharSequence;)V

    .line 704
    .line 705
    .line 706
    :cond_34
    iget-object v0, v1, Lq8/Se;->X:Lq8/x1;

    .line 707
    .line 708
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->m()V

    .line 709
    .line 710
    .line 711
    return-void

    .line 712
    :catchall_0
    move-exception v0

    .line 713
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 714
    throw v0
.end method

.method public final v()Z
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-wide v0, p0, Lq8/Te;->q0:J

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
    iget-object p0, p0, Lq8/Se;->X:Lq8/x1;

    .line 17
    .line 18
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->v()Z

    .line 19
    .line 20
    .line 21
    move-result p0

    .line 22
    if-eqz p0, :cond_1

    .line 23
    .line 24
    return v1

    .line 25
    :cond_1
    const/4 p0, 0x0

    .line 26
    return p0

    .line 27
    :goto_0
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 28
    throw v0
.end method

.method public final x()V
    .locals 2

    .line 1
    monitor-enter p0

    .line 2
    const-wide/16 v0, 0x4000

    .line 3
    .line 4
    :try_start_0
    iput-wide v0, p0, Lq8/Te;->q0:J

    .line 5
    .line 6
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 7
    iget-object v0, p0, Lq8/Se;->X:Lq8/x1;

    .line 8
    .line 9
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->x()V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 13
    .line 14
    .line 15
    return-void

    .line 16
    :catchall_0
    move-exception v0

    .line 17
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 18
    throw v0
.end method
