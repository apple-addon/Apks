.class public final Lq8/ec;
.super Lq8/cc;
.source "MusicApp"


# static fields
.field public static final E0:Landroidx/databinding/ViewDataBinding$f;

.field public static final F0:Landroid/util/SparseIntArray;


# instance fields
.field public D0:J


# direct methods
.method static constructor <clinit>()V
    .locals 5

    .line 1
    new-instance v0, Landroidx/databinding/ViewDataBinding$f;

    .line 2
    .line 3
    const/16 v1, 0x10

    .line 4
    .line 5
    invoke-direct {v0, v1}, Landroidx/databinding/ViewDataBinding$f;-><init>(I)V

    .line 6
    .line 7
    .line 8
    sput-object v0, Lq8/ec;->E0:Landroidx/databinding/ViewDataBinding$f;

    .line 9
    .line 10
    const-string v1, "social_badges"

    .line 11
    .line 12
    filled-new-array {v1}, [Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    const/16 v2, 0xb

    .line 17
    .line 18
    filled-new-array {v2}, [I

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    const v3, 0x7f0d074f

    .line 23
    .line 24
    .line 25
    filled-new-array {v3}, [I

    .line 26
    .line 27
    .line 28
    move-result-object v3

    .line 29
    const/4 v4, 0x2

    .line 30
    invoke-virtual {v0, v4, v1, v2, v3}, Landroidx/databinding/ViewDataBinding$f;->a(I[Ljava/lang/String;[I[I)V

    .line 31
    .line 32
    .line 33
    new-instance v0, Landroid/util/SparseIntArray;

    .line 34
    .line 35
    invoke-direct {v0}, Landroid/util/SparseIntArray;-><init>()V

    .line 36
    .line 37
    .line 38
    sput-object v0, Lq8/ec;->F0:Landroid/util/SparseIntArray;

    .line 39
    .line 40
    const v1, 0x7f0a011a

    .line 41
    .line 42
    .line 43
    const/16 v2, 0xc

    .line 44
    .line 45
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 46
    .line 47
    .line 48
    const v1, 0x7f0a01eb

    .line 49
    .line 50
    .line 51
    const/16 v2, 0xd

    .line 52
    .line 53
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 54
    .line 55
    .line 56
    const v1, 0x7f0a0352

    .line 57
    .line 58
    .line 59
    const/16 v2, 0xe

    .line 60
    .line 61
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 62
    .line 63
    .line 64
    const v1, 0x7f0a030c

    .line 65
    .line 66
    .line 67
    const/16 v2, 0xf

    .line 68
    .line 69
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 70
    .line 71
    .line 72
    return-void
.end method


# virtual methods
.method public final S(IILjava/lang/Object;)Z
    .locals 3

    .line 1
    const/4 v0, 0x1

    .line 2
    if-eqz p1, :cond_1

    .line 3
    .line 4
    if-eq p1, v0, :cond_0

    .line 5
    .line 6
    goto :goto_0

    .line 7
    :cond_0
    check-cast p3, Lq8/ye;

    .line 8
    .line 9
    if-nez p2, :cond_2

    .line 10
    .line 11
    monitor-enter p0

    .line 12
    :try_start_0
    iget-wide p1, p0, Lq8/ec;->D0:J

    .line 13
    .line 14
    const-wide/16 v1, 0x2

    .line 15
    .line 16
    or-long/2addr p1, v1

    .line 17
    iput-wide p1, p0, Lq8/ec;->D0:J

    .line 18
    .line 19
    monitor-exit p0

    .line 20
    return v0

    .line 21
    :catchall_0
    move-exception p1

    .line 22
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 23
    throw p1

    .line 24
    :cond_1
    check-cast p3, Lq8/Rd;

    .line 25
    .line 26
    if-nez p2, :cond_2

    .line 27
    .line 28
    monitor-enter p0

    .line 29
    :try_start_1
    iget-wide p1, p0, Lq8/ec;->D0:J

    .line 30
    .line 31
    const-wide/16 v1, 0x1

    .line 32
    .line 33
    or-long/2addr p1, v1

    .line 34
    iput-wide p1, p0, Lq8/ec;->D0:J

    .line 35
    .line 36
    monitor-exit p0

    .line 37
    return v0

    .line 38
    :catchall_1
    move-exception p1

    .line 39
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 40
    throw p1

    .line 41
    :cond_2
    :goto_0
    const/4 p0, 0x0

    .line 42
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
    invoke-virtual {p2}, Ljava/lang/Float;->floatValue()F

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
    iput-boolean p1, p0, Lq8/cc;->B0:Z

    .line 23
    .line 24
    monitor-enter p0

    .line 25
    :try_start_0
    iget-wide p1, p0, Lq8/ec;->D0:J

    .line 26
    .line 27
    const-wide/16 v2, 0x8

    .line 28
    .line 29
    or-long/2addr p1, v2

    .line 30
    iput-wide p1, p0, Lq8/ec;->D0:J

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
    iput-boolean p1, p0, Lq8/cc;->A0:Z

    .line 54
    .line 55
    monitor-enter p0

    .line 56
    :try_start_2
    iget-wide p1, p0, Lq8/ec;->D0:J

    .line 57
    .line 58
    const-wide/16 v2, 0x10

    .line 59
    .line 60
    or-long/2addr p1, v2

    .line 61
    iput-wide p1, p0, Lq8/ec;->D0:J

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
    const/16 v0, 0xcd

    .line 75
    .line 76
    if-ne v0, p1, :cond_3

    .line 77
    .line 78
    check-cast p2, Ljava/lang/Boolean;

    .line 79
    .line 80
    iput-object p2, p0, Lq8/cc;->y0:Ljava/lang/Boolean;

    .line 81
    .line 82
    monitor-enter p0

    .line 83
    :try_start_4
    iget-wide p1, p0, Lq8/ec;->D0:J

    .line 84
    .line 85
    const-wide/16 v2, 0x20

    .line 86
    .line 87
    or-long/2addr p1, v2

    .line 88
    iput-wide p1, p0, Lq8/ec;->D0:J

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
    const/16 v0, 0x44

    .line 102
    .line 103
    if-ne v0, p1, :cond_4

    .line 104
    .line 105
    check-cast p2, Ljava/lang/String;

    .line 106
    .line 107
    iput-object p2, p0, Lq8/cc;->p0:Ljava/lang/String;

    .line 108
    .line 109
    return v1

    .line 110
    :cond_4
    const/16 v0, 0x1a

    .line 111
    .line 112
    if-ne v0, p1, :cond_5

    .line 113
    .line 114
    check-cast p2, Ljava/lang/String;

    .line 115
    .line 116
    iput-object p2, p0, Lq8/cc;->m0:Ljava/lang/String;

    .line 117
    .line 118
    return v1

    .line 119
    :cond_5
    const/16 v0, 0x38

    .line 120
    .line 121
    if-ne v0, p1, :cond_6

    .line 122
    .line 123
    check-cast p2, Ljava/lang/Integer;

    .line 124
    .line 125
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 126
    .line 127
    .line 128
    move-result p1

    .line 129
    iput p1, p0, Lq8/cc;->v0:I

    .line 130
    .line 131
    monitor-enter p0

    .line 132
    :try_start_6
    iget-wide p1, p0, Lq8/ec;->D0:J

    .line 133
    .line 134
    const-wide/16 v2, 0x100

    .line 135
    .line 136
    or-long/2addr p1, v2

    .line 137
    iput-wide p1, p0, Lq8/ec;->D0:J

    .line 138
    .line 139
    monitor-exit p0
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_3

    .line 140
    invoke-virtual {p0, v0}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 141
    .line 142
    .line 143
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 144
    .line 145
    .line 146
    return v1

    .line 147
    :catchall_3
    move-exception p1

    .line 148
    :try_start_7
    monitor-exit p0
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_3

    .line 149
    throw p1

    .line 150
    :cond_6
    const/16 v0, 0xfd

    .line 151
    .line 152
    if-ne v0, p1, :cond_7

    .line 153
    .line 154
    check-cast p2, Ljava/lang/Boolean;

    .line 155
    .line 156
    iput-object p2, p0, Lq8/cc;->z0:Ljava/lang/Boolean;

    .line 157
    .line 158
    monitor-enter p0

    .line 159
    :try_start_8
    iget-wide p1, p0, Lq8/ec;->D0:J

    .line 160
    .line 161
    const-wide/16 v2, 0x200

    .line 162
    .line 163
    or-long/2addr p1, v2

    .line 164
    iput-wide p1, p0, Lq8/ec;->D0:J

    .line 165
    .line 166
    monitor-exit p0
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_4

    .line 167
    invoke-virtual {p0, v0}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 168
    .line 169
    .line 170
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 171
    .line 172
    .line 173
    return v1

    .line 174
    :catchall_4
    move-exception p1

    .line 175
    :try_start_9
    monitor-exit p0
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_4

    .line 176
    throw p1

    .line 177
    :cond_7
    const/16 v0, 0x150

    .line 178
    .line 179
    if-ne v0, p1, :cond_8

    .line 180
    .line 181
    check-cast p2, Ljava/lang/Integer;

    .line 182
    .line 183
    iput-object p2, p0, Lq8/cc;->r0:Ljava/lang/Integer;

    .line 184
    .line 185
    return v1

    .line 186
    :cond_8
    const/16 v0, 0x92

    .line 187
    .line 188
    if-ne v0, p1, :cond_9

    .line 189
    .line 190
    check-cast p2, Ljava/lang/String;

    .line 191
    .line 192
    iput-object p2, p0, Lq8/cc;->t0:Ljava/lang/String;

    .line 193
    .line 194
    return v1

    .line 195
    :cond_9
    const/16 v0, 0x140

    .line 196
    .line 197
    if-ne v0, p1, :cond_a

    .line 198
    .line 199
    check-cast p2, Ljava/lang/Long;

    .line 200
    .line 201
    invoke-virtual {p2}, Ljava/lang/Long;->longValue()J

    .line 202
    .line 203
    .line 204
    move-result-wide p1

    .line 205
    iput-wide p1, p0, Lq8/cc;->w0:J

    .line 206
    .line 207
    monitor-enter p0

    .line 208
    :try_start_a
    iget-wide p1, p0, Lq8/ec;->D0:J

    .line 209
    .line 210
    const-wide/16 v2, 0x1000

    .line 211
    .line 212
    or-long/2addr p1, v2

    .line 213
    iput-wide p1, p0, Lq8/ec;->D0:J

    .line 214
    .line 215
    monitor-exit p0
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_5

    .line 216
    invoke-virtual {p0, v0}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 217
    .line 218
    .line 219
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 220
    .line 221
    .line 222
    return v1

    .line 223
    :catchall_5
    move-exception p1

    .line 224
    :try_start_b
    monitor-exit p0
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_5

    .line 225
    throw p1

    .line 226
    :cond_a
    const/16 v0, 0xbe

    .line 227
    .line 228
    if-ne v0, p1, :cond_b

    .line 229
    .line 230
    check-cast p2, Ljava/lang/String;

    .line 231
    .line 232
    iput-object p2, p0, Lq8/cc;->l0:Ljava/lang/String;

    .line 233
    .line 234
    monitor-enter p0

    .line 235
    :try_start_c
    iget-wide p1, p0, Lq8/ec;->D0:J

    .line 236
    .line 237
    const-wide/16 v2, 0x2000

    .line 238
    .line 239
    or-long/2addr p1, v2

    .line 240
    iput-wide p1, p0, Lq8/ec;->D0:J

    .line 241
    .line 242
    monitor-exit p0
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_6

    .line 243
    invoke-virtual {p0, v0}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 244
    .line 245
    .line 246
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 247
    .line 248
    .line 249
    return v1

    .line 250
    :catchall_6
    move-exception p1

    .line 251
    :try_start_d
    monitor-exit p0
    :try_end_d
    .catchall {:try_start_d .. :try_end_d} :catchall_6

    .line 252
    throw p1

    .line 253
    :cond_b
    const/16 v0, 0xf0

    .line 254
    .line 255
    if-ne v0, p1, :cond_c

    .line 256
    .line 257
    check-cast p2, Ljava/lang/Boolean;

    .line 258
    .line 259
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 260
    .line 261
    .line 262
    move-result p1

    .line 263
    iput-boolean p1, p0, Lq8/cc;->C0:Z

    .line 264
    .line 265
    monitor-enter p0

    .line 266
    :try_start_e
    iget-wide p1, p0, Lq8/ec;->D0:J

    .line 267
    .line 268
    const-wide/16 v2, 0x4000

    .line 269
    .line 270
    or-long/2addr p1, v2

    .line 271
    iput-wide p1, p0, Lq8/ec;->D0:J

    .line 272
    .line 273
    monitor-exit p0
    :try_end_e
    .catchall {:try_start_e .. :try_end_e} :catchall_7

    .line 274
    invoke-virtual {p0, v0}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 275
    .line 276
    .line 277
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 278
    .line 279
    .line 280
    return v1

    .line 281
    :catchall_7
    move-exception p1

    .line 282
    :try_start_f
    monitor-exit p0
    :try_end_f
    .catchall {:try_start_f .. :try_end_f} :catchall_7

    .line 283
    throw p1

    .line 284
    :cond_c
    const/16 v0, 0x1a8

    .line 285
    .line 286
    if-ne v0, p1, :cond_d

    .line 287
    .line 288
    check-cast p2, Ljava/lang/String;

    .line 289
    .line 290
    iput-object p2, p0, Lq8/cc;->s0:Ljava/lang/String;

    .line 291
    .line 292
    monitor-enter p0

    .line 293
    :try_start_10
    iget-wide p1, p0, Lq8/ec;->D0:J

    .line 294
    .line 295
    const-wide/32 v2, 0x8000

    .line 296
    .line 297
    .line 298
    or-long/2addr p1, v2

    .line 299
    iput-wide p1, p0, Lq8/ec;->D0:J

    .line 300
    .line 301
    monitor-exit p0
    :try_end_10
    .catchall {:try_start_10 .. :try_end_10} :catchall_8

    .line 302
    invoke-virtual {p0, v0}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 303
    .line 304
    .line 305
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 306
    .line 307
    .line 308
    return v1

    .line 309
    :catchall_8
    move-exception p1

    .line 310
    :try_start_11
    monitor-exit p0
    :try_end_11
    .catchall {:try_start_11 .. :try_end_11} :catchall_8

    .line 311
    throw p1

    .line 312
    :cond_d
    const/16 v0, 0x197

    .line 313
    .line 314
    if-ne v0, p1, :cond_e

    .line 315
    .line 316
    check-cast p2, Ljava/lang/String;

    .line 317
    .line 318
    iput-object p2, p0, Lq8/cc;->x0:Ljava/lang/String;

    .line 319
    .line 320
    monitor-enter p0

    .line 321
    :try_start_12
    iget-wide p1, p0, Lq8/ec;->D0:J

    .line 322
    .line 323
    const-wide/32 v2, 0x10000

    .line 324
    .line 325
    .line 326
    or-long/2addr p1, v2

    .line 327
    iput-wide p1, p0, Lq8/ec;->D0:J

    .line 328
    .line 329
    monitor-exit p0
    :try_end_12
    .catchall {:try_start_12 .. :try_end_12} :catchall_9

    .line 330
    invoke-virtual {p0, v0}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 331
    .line 332
    .line 333
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 334
    .line 335
    .line 336
    return v1

    .line 337
    :catchall_9
    move-exception p1

    .line 338
    :try_start_13
    monitor-exit p0
    :try_end_13
    .catchall {:try_start_13 .. :try_end_13} :catchall_9

    .line 339
    throw p1

    .line 340
    :cond_e
    const/16 v0, 0x143

    .line 341
    .line 342
    if-ne v0, p1, :cond_f

    .line 343
    .line 344
    check-cast p2, Ljava/lang/Integer;

    .line 345
    .line 346
    iput-object p2, p0, Lq8/cc;->n0:Ljava/lang/Integer;

    .line 347
    .line 348
    return v1

    .line 349
    :cond_f
    const/16 v0, 0x1c

    .line 350
    .line 351
    if-ne v0, p1, :cond_10

    .line 352
    .line 353
    check-cast p2, Lcom/apple/android/music/i0;

    .line 354
    .line 355
    iput-object p2, p0, Lq8/cc;->o0:Lcom/apple/android/music/i0;

    .line 356
    .line 357
    return v1

    .line 358
    :cond_10
    const/16 v0, 0x83

    .line 359
    .line 360
    if-ne v0, p1, :cond_11

    .line 361
    .line 362
    check-cast p2, Ljava/lang/Integer;

    .line 363
    .line 364
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 365
    .line 366
    .line 367
    move-result p1

    .line 368
    iput p1, p0, Lq8/cc;->u0:I

    .line 369
    .line 370
    monitor-enter p0

    .line 371
    :try_start_14
    iget-wide p1, p0, Lq8/ec;->D0:J

    .line 372
    .line 373
    const-wide/32 v2, 0x80000

    .line 374
    .line 375
    .line 376
    or-long/2addr p1, v2

    .line 377
    iput-wide p1, p0, Lq8/ec;->D0:J

    .line 378
    .line 379
    monitor-exit p0
    :try_end_14
    .catchall {:try_start_14 .. :try_end_14} :catchall_a

    .line 380
    invoke-virtual {p0, v0}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 381
    .line 382
    .line 383
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 384
    .line 385
    .line 386
    return v1

    .line 387
    :catchall_a
    move-exception p1

    .line 388
    :try_start_15
    monitor-exit p0
    :try_end_15
    .catchall {:try_start_15 .. :try_end_15} :catchall_a

    .line 389
    throw p1

    .line 390
    :cond_11
    const/16 v0, 0x1b9

    .line 391
    .line 392
    if-ne v0, p1, :cond_12

    .line 393
    .line 394
    check-cast p2, Ljava/lang/String;

    .line 395
    .line 396
    iput-object p2, p0, Lq8/cc;->q0:Ljava/lang/String;

    .line 397
    .line 398
    monitor-enter p0

    .line 399
    :try_start_16
    iget-wide p1, p0, Lq8/ec;->D0:J

    .line 400
    .line 401
    const-wide/32 v2, 0x100000

    .line 402
    .line 403
    .line 404
    or-long/2addr p1, v2

    .line 405
    iput-wide p1, p0, Lq8/ec;->D0:J

    .line 406
    .line 407
    monitor-exit p0
    :try_end_16
    .catchall {:try_start_16 .. :try_end_16} :catchall_b

    .line 408
    invoke-virtual {p0, v0}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 409
    .line 410
    .line 411
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 412
    .line 413
    .line 414
    return v1

    .line 415
    :catchall_b
    move-exception p1

    .line 416
    :try_start_17
    monitor-exit p0
    :try_end_17
    .catchall {:try_start_17 .. :try_end_17} :catchall_b

    .line 417
    throw p1

    .line 418
    :cond_12
    const/4 p0, 0x0

    .line 419
    return p0
.end method

.method public final l()V
    .locals 41

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v2, v1, Lq8/ec;->D0:J

    .line 5
    .line 6
    const-wide/16 v4, 0x0

    .line 7
    .line 8
    iput-wide v4, v1, Lq8/ec;->D0:J

    .line 9
    .line 10
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    iget-boolean v0, v1, Lq8/cc;->B0:Z

    .line 12
    .line 13
    iget-boolean v6, v1, Lq8/cc;->A0:Z

    .line 14
    .line 15
    iget-object v7, v1, Lq8/cc;->y0:Ljava/lang/Boolean;

    .line 16
    .line 17
    iget v8, v1, Lq8/cc;->v0:I

    .line 18
    .line 19
    iget-object v9, v1, Lq8/cc;->z0:Ljava/lang/Boolean;

    .line 20
    .line 21
    iget-wide v10, v1, Lq8/cc;->w0:J

    .line 22
    .line 23
    iget-object v14, v1, Lq8/cc;->l0:Ljava/lang/String;

    .line 24
    .line 25
    iget-boolean v12, v1, Lq8/cc;->C0:Z

    .line 26
    .line 27
    iget-object v13, v1, Lq8/cc;->s0:Ljava/lang/String;

    .line 28
    .line 29
    iget-object v15, v1, Lq8/cc;->x0:Ljava/lang/String;

    .line 30
    .line 31
    move-wide/from16 v23, v4

    .line 32
    .line 33
    iget v4, v1, Lq8/cc;->u0:I

    .line 34
    .line 35
    iget-object v5, v1, Lq8/cc;->q0:Ljava/lang/String;

    .line 36
    .line 37
    const-wide/32 v25, 0x200008

    .line 38
    .line 39
    .line 40
    and-long v16, v2, v25

    .line 41
    .line 42
    cmp-long v16, v16, v23

    .line 43
    .line 44
    const/16 v17, 0x0

    .line 45
    .line 46
    move-wide/from16 v18, v2

    .line 47
    .line 48
    if-eqz v16, :cond_4

    .line 49
    .line 50
    const/4 v2, 0x1

    .line 51
    if-ne v0, v2, :cond_0

    .line 52
    .line 53
    goto :goto_0

    .line 54
    :cond_0
    move/from16 v2, v17

    .line 55
    .line 56
    :goto_0
    if-eqz v16, :cond_2

    .line 57
    .line 58
    if-eqz v2, :cond_1

    .line 59
    .line 60
    const-wide/32 v20, 0x8000000

    .line 61
    .line 62
    .line 63
    :goto_1
    or-long v18, v18, v20

    .line 64
    .line 65
    goto :goto_2

    .line 66
    :cond_1
    const-wide/32 v20, 0x4000000

    .line 67
    .line 68
    .line 69
    goto :goto_1

    .line 70
    :cond_2
    :goto_2
    if-eqz v2, :cond_3

    .line 71
    .line 72
    move/from16 v0, v17

    .line 73
    .line 74
    goto :goto_3

    .line 75
    :cond_3
    const/4 v0, 0x4

    .line 76
    :goto_3
    move-wide/from16 v2, v18

    .line 77
    .line 78
    goto :goto_4

    .line 79
    :cond_4
    move/from16 v0, v17

    .line 80
    .line 81
    :goto_4
    const-wide/32 v27, 0x200020

    .line 82
    .line 83
    .line 84
    and-long v18, v2, v27

    .line 85
    .line 86
    cmp-long v16, v18, v23

    .line 87
    .line 88
    const/16 v18, 0x8

    .line 89
    .line 90
    if-eqz v16, :cond_9

    .line 91
    .line 92
    invoke-static {v7}, Landroidx/databinding/ViewDataBinding;->f0(Ljava/lang/Boolean;)Z

    .line 93
    .line 94
    .line 95
    move-result v7

    .line 96
    if-eqz v16, :cond_6

    .line 97
    .line 98
    if-eqz v7, :cond_5

    .line 99
    .line 100
    const-wide/32 v19, 0x22000000

    .line 101
    .line 102
    .line 103
    :goto_5
    or-long v2, v2, v19

    .line 104
    .line 105
    goto :goto_6

    .line 106
    :cond_5
    const-wide/32 v19, 0x11000000

    .line 107
    .line 108
    .line 109
    goto :goto_5

    .line 110
    :cond_6
    :goto_6
    if-eqz v7, :cond_7

    .line 111
    .line 112
    move/from16 v16, v18

    .line 113
    .line 114
    goto :goto_7

    .line 115
    :cond_7
    move/from16 v16, v17

    .line 116
    .line 117
    :goto_7
    if-eqz v7, :cond_8

    .line 118
    .line 119
    move/from16 v7, v17

    .line 120
    .line 121
    goto :goto_8

    .line 122
    :cond_8
    move/from16 v7, v18

    .line 123
    .line 124
    :goto_8
    move/from16 v29, v16

    .line 125
    .line 126
    goto :goto_9

    .line 127
    :cond_9
    move/from16 v7, v17

    .line 128
    .line 129
    move/from16 v29, v7

    .line 130
    .line 131
    :goto_9
    const-wide/32 v30, 0x200200

    .line 132
    .line 133
    .line 134
    and-long v19, v2, v30

    .line 135
    .line 136
    cmp-long v16, v19, v23

    .line 137
    .line 138
    if-eqz v16, :cond_a

    .line 139
    .line 140
    invoke-static {v9}, Landroidx/databinding/ViewDataBinding;->f0(Ljava/lang/Boolean;)Z

    .line 141
    .line 142
    .line 143
    move-result v9

    .line 144
    goto :goto_a

    .line 145
    :cond_a
    move/from16 v9, v17

    .line 146
    .line 147
    :goto_a
    const-wide/32 v32, 0x204000

    .line 148
    .line 149
    .line 150
    and-long v19, v2, v32

    .line 151
    .line 152
    cmp-long v16, v19, v23

    .line 153
    .line 154
    if-eqz v16, :cond_e

    .line 155
    .line 156
    if-eqz v16, :cond_c

    .line 157
    .line 158
    if-eqz v12, :cond_b

    .line 159
    .line 160
    const-wide/32 v19, 0x800000

    .line 161
    .line 162
    .line 163
    :goto_b
    or-long v2, v2, v19

    .line 164
    .line 165
    goto :goto_c

    .line 166
    :cond_b
    const-wide/32 v19, 0x400000

    .line 167
    .line 168
    .line 169
    goto :goto_b

    .line 170
    :cond_c
    :goto_c
    if-eqz v12, :cond_d

    .line 171
    .line 172
    goto :goto_d

    .line 173
    :cond_d
    move/from16 v17, v18

    .line 174
    .line 175
    :cond_e
    :goto_d
    move/from16 v34, v17

    .line 176
    .line 177
    const-wide/32 v16, 0x208000

    .line 178
    .line 179
    .line 180
    and-long v16, v2, v16

    .line 181
    .line 182
    cmp-long v35, v16, v23

    .line 183
    .line 184
    const-wide/32 v16, 0x210000

    .line 185
    .line 186
    .line 187
    and-long v16, v2, v16

    .line 188
    .line 189
    cmp-long v36, v16, v23

    .line 190
    .line 191
    const-wide/32 v16, 0x202000

    .line 192
    .line 193
    .line 194
    and-long v16, v2, v16

    .line 195
    .line 196
    cmp-long v16, v16, v23

    .line 197
    .line 198
    move-wide/from16 v37, v2

    .line 199
    .line 200
    if-eqz v16, :cond_f

    .line 201
    .line 202
    iget-object v2, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 203
    .line 204
    check-cast v2, Lq8/w0;

    .line 205
    .line 206
    move-object v3, v13

    .line 207
    iget-object v13, v1, Lq8/cc;->Z:Lcom/apple/android/music/common/CustomImageView;

    .line 208
    .line 209
    const/16 v19, 0x0

    .line 210
    .line 211
    const/16 v20, 0x0

    .line 212
    .line 213
    move-object/from16 v16, v15

    .line 214
    .line 215
    const/4 v15, 0x0

    .line 216
    move-object/from16 v17, v16

    .line 217
    .line 218
    const/16 v16, 0x0

    .line 219
    .line 220
    move-object/from16 v18, v17

    .line 221
    .line 222
    const/16 v17, 0x0

    .line 223
    .line 224
    move-object/from16 v21, v18

    .line 225
    .line 226
    const/16 v18, 0x0

    .line 227
    .line 228
    move-object/from16 v22, v21

    .line 229
    .line 230
    const/16 v21, 0x0

    .line 231
    .line 232
    move-object/from16 v39, v22

    .line 233
    .line 234
    const/16 v22, 0x0

    .line 235
    .line 236
    move/from16 v40, v12

    .line 237
    .line 238
    move-object v12, v2

    .line 239
    move/from16 v2, v40

    .line 240
    .line 241
    move-object/from16 v40, v39

    .line 242
    .line 243
    invoke-static/range {v12 .. v22}, Lq8/G0;->n(Lq8/w0;Landroid/view/View;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;ZLj7/a;Lcom/apple/android/music/i0;Ljava/lang/Integer;IZ)V

    .line 244
    .line 245
    .line 246
    goto :goto_e

    .line 247
    :cond_f
    move v2, v12

    .line 248
    move-object v3, v13

    .line 249
    move-object/from16 v40, v15

    .line 250
    .line 251
    :goto_e
    and-long v12, v37, v32

    .line 252
    .line 253
    cmp-long v12, v12, v23

    .line 254
    .line 255
    if-eqz v12, :cond_10

    .line 256
    .line 257
    iget-object v12, v1, Lq8/cc;->b0:Lcom/apple/android/music/common/views/ContentArtDancingBarView;

    .line 258
    .line 259
    move/from16 v13, v34

    .line 260
    .line 261
    invoke-virtual {v12, v13}, Landroid/view/View;->setVisibility(I)V

    .line 262
    .line 263
    .line 264
    iget-object v12, v1, Lq8/cc;->b0:Lcom/apple/android/music/common/views/ContentArtDancingBarView;

    .line 265
    .line 266
    invoke-virtual {v12, v2}, Lcom/apple/android/music/common/views/N;->setPlaying(Z)V

    .line 267
    .line 268
    .line 269
    :cond_10
    and-long v12, v37, v25

    .line 270
    .line 271
    cmp-long v2, v12, v23

    .line 272
    .line 273
    if-eqz v2, :cond_11

    .line 274
    .line 275
    iget-object v2, v1, Lq8/cc;->c0:Landroid/widget/ImageView;

    .line 276
    .line 277
    invoke-virtual {v2, v0}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 278
    .line 279
    .line 280
    :cond_11
    and-long v12, v37, v27

    .line 281
    .line 282
    cmp-long v0, v12, v23

    .line 283
    .line 284
    if-eqz v0, :cond_12

    .line 285
    .line 286
    iget-object v0, v1, Lq8/cc;->d0:Lcom/apple/android/music/common/views/TintableImageView;

    .line 287
    .line 288
    move/from16 v2, v29

    .line 289
    .line 290
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 291
    .line 292
    .line 293
    iget-object v0, v1, Lq8/cc;->f0:Lcom/apple/android/music/common/views/CustomCheckBox;

    .line 294
    .line 295
    invoke-virtual {v0, v7}, Landroid/view/View;->setVisibility(I)V

    .line 296
    .line 297
    .line 298
    :cond_12
    and-long v12, v37, v30

    .line 299
    .line 300
    cmp-long v0, v12, v23

    .line 301
    .line 302
    if-eqz v0, :cond_13

    .line 303
    .line 304
    iget-object v0, v1, Lq8/cc;->f0:Lcom/apple/android/music/common/views/CustomCheckBox;

    .line 305
    .line 306
    invoke-static {v0, v9}, LI2/a;->a(Landroid/widget/CompoundButton;Z)V

    .line 307
    .line 308
    .line 309
    :cond_13
    if-eqz v35, :cond_14

    .line 310
    .line 311
    iget-object v0, v1, Lq8/cc;->h0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 312
    .line 313
    invoke-static {v0, v3}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 314
    .line 315
    .line 316
    :cond_14
    const-wide/32 v2, 0x281100

    .line 317
    .line 318
    .line 319
    and-long v2, v37, v2

    .line 320
    .line 321
    cmp-long v0, v2, v23

    .line 322
    .line 323
    if-eqz v0, :cond_15

    .line 324
    .line 325
    iget-object v0, v1, Lq8/cc;->i0:Lcom/apple/android/music/common/SwipingTrackActionButton;

    .line 326
    .line 327
    invoke-static {v0, v8, v4, v10, v11}, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->d(Lcom/apple/android/music/common/SwipingAddDownloadStateButton;IIJ)V

    .line 328
    .line 329
    .line 330
    :cond_15
    const-wide/32 v2, 0x300000

    .line 331
    .line 332
    .line 333
    and-long v2, v37, v2

    .line 334
    .line 335
    cmp-long v0, v2, v23

    .line 336
    .line 337
    if-eqz v0, :cond_16

    .line 338
    .line 339
    iget-object v0, v1, Lq8/cc;->j0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 340
    .line 341
    invoke-static {v0, v5}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 342
    .line 343
    .line 344
    :cond_16
    const-wide/32 v2, 0x300010

    .line 345
    .line 346
    .line 347
    and-long v2, v37, v2

    .line 348
    .line 349
    cmp-long v0, v2, v23

    .line 350
    .line 351
    if-eqz v0, :cond_17

    .line 352
    .line 353
    iget-object v0, v1, Lq8/cc;->j0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 354
    .line 355
    invoke-static {v0, v6, v5}, Lq8/T1;->b(Lcom/apple/android/music/common/views/CustomTextView;ZLjava/lang/CharSequence;)V

    .line 356
    .line 357
    .line 358
    :cond_17
    if-eqz v36, :cond_18

    .line 359
    .line 360
    iget-object v0, v1, Lq8/cc;->k0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 361
    .line 362
    move-object/from16 v2, v40

    .line 363
    .line 364
    invoke-static {v0, v2}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 365
    .line 366
    .line 367
    :cond_18
    iget-object v0, v1, Lq8/cc;->g0:Lq8/Rd;

    .line 368
    .line 369
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->m()V

    .line 370
    .line 371
    .line 372
    return-void

    .line 373
    :catchall_0
    move-exception v0

    .line 374
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 375
    throw v0
.end method

.method public final v()Z
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-wide v0, p0, Lq8/ec;->D0:J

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
    iget-object p0, p0, Lq8/cc;->g0:Lq8/Rd;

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
    const-wide/32 v0, 0x200000

    .line 3
    .line 4
    .line 5
    :try_start_0
    iput-wide v0, p0, Lq8/ec;->D0:J

    .line 6
    .line 7
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 8
    iget-object v0, p0, Lq8/cc;->g0:Lq8/Rd;

    .line 9
    .line 10
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->x()V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 14
    .line 15
    .line 16
    return-void

    .line 17
    :catchall_0
    move-exception v0

    .line 18
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 19
    throw v0
.end method
