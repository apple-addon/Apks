.class public final Lq8/dc;
.super Lq8/cc;
.source "MusicApp"


# static fields
.field public static final E0:Landroidx/databinding/ViewDataBinding$f;


# instance fields
.field public D0:J


# direct methods
.method static constructor <clinit>()V
    .locals 5

    .line 1
    new-instance v0, Landroidx/databinding/ViewDataBinding$f;

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    invoke-direct {v0, v1}, Landroidx/databinding/ViewDataBinding$f;-><init>(I)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lq8/dc;->E0:Landroidx/databinding/ViewDataBinding$f;

    .line 8
    .line 9
    const-string v1, "swiping_chart_list_a2"

    .line 10
    .line 11
    filled-new-array {v1}, [Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    const/4 v2, 0x1

    .line 16
    filled-new-array {v2}, [I

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    const v3, 0x7f0d0768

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
    check-cast p3, Lq8/Rd;

    .line 8
    .line 9
    if-nez p2, :cond_2

    .line 10
    .line 11
    monitor-enter p0

    .line 12
    :try_start_0
    iget-wide p1, p0, Lq8/dc;->D0:J

    .line 13
    .line 14
    const-wide/16 v1, 0x2

    .line 15
    .line 16
    or-long/2addr p1, v1

    .line 17
    iput-wide p1, p0, Lq8/dc;->D0:J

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
    check-cast p3, Lq8/ye;

    .line 25
    .line 26
    if-nez p2, :cond_2

    .line 27
    .line 28
    monitor-enter p0

    .line 29
    :try_start_1
    iget-wide p1, p0, Lq8/dc;->D0:J

    .line 30
    .line 31
    const-wide/16 v1, 0x1

    .line 32
    .line 33
    or-long/2addr p1, v1

    .line 34
    iput-wide p1, p0, Lq8/dc;->D0:J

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
    monitor-enter p0

    .line 12
    :try_start_0
    iget-wide p1, p0, Lq8/dc;->D0:J

    .line 13
    .line 14
    const-wide/16 v2, 0x4

    .line 15
    .line 16
    or-long/2addr p1, v2

    .line 17
    iput-wide p1, p0, Lq8/dc;->D0:J

    .line 18
    .line 19
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 20
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 24
    .line 25
    .line 26
    return v0

    .line 27
    :catchall_0
    move-exception p1

    .line 28
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 29
    throw p1

    .line 30
    :cond_0
    const/16 v1, 0xfd

    .line 31
    .line 32
    if-ne v1, p1, :cond_1

    .line 33
    .line 34
    check-cast p2, Ljava/lang/Boolean;

    .line 35
    .line 36
    iput-object p2, p0, Lq8/cc;->z0:Ljava/lang/Boolean;

    .line 37
    .line 38
    monitor-enter p0

    .line 39
    :try_start_2
    iget-wide p1, p0, Lq8/dc;->D0:J

    .line 40
    .line 41
    const-wide/16 v2, 0x8

    .line 42
    .line 43
    or-long/2addr p1, v2

    .line 44
    iput-wide p1, p0, Lq8/dc;->D0:J

    .line 45
    .line 46
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 47
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 48
    .line 49
    .line 50
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 51
    .line 52
    .line 53
    return v0

    .line 54
    :catchall_1
    move-exception p1

    .line 55
    :try_start_3
    monitor-exit p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 56
    throw p1

    .line 57
    :cond_1
    const/16 v1, 0xe0

    .line 58
    .line 59
    if-ne v1, p1, :cond_2

    .line 60
    .line 61
    check-cast p2, Ljava/lang/Boolean;

    .line 62
    .line 63
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 64
    .line 65
    .line 66
    move-result p1

    .line 67
    iput-boolean p1, p0, Lq8/cc;->B0:Z

    .line 68
    .line 69
    monitor-enter p0

    .line 70
    :try_start_4
    iget-wide p1, p0, Lq8/dc;->D0:J

    .line 71
    .line 72
    const-wide/16 v2, 0x10

    .line 73
    .line 74
    or-long/2addr p1, v2

    .line 75
    iput-wide p1, p0, Lq8/dc;->D0:J

    .line 76
    .line 77
    monitor-exit p0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 78
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 79
    .line 80
    .line 81
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 82
    .line 83
    .line 84
    return v0

    .line 85
    :catchall_2
    move-exception p1

    .line 86
    :try_start_5
    monitor-exit p0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    .line 87
    throw p1

    .line 88
    :cond_2
    const/16 v1, 0x150

    .line 89
    .line 90
    if-ne v1, p1, :cond_3

    .line 91
    .line 92
    check-cast p2, Ljava/lang/Integer;

    .line 93
    .line 94
    iput-object p2, p0, Lq8/cc;->r0:Ljava/lang/Integer;

    .line 95
    .line 96
    monitor-enter p0

    .line 97
    :try_start_6
    iget-wide p1, p0, Lq8/dc;->D0:J

    .line 98
    .line 99
    const-wide/16 v2, 0x20

    .line 100
    .line 101
    or-long/2addr p1, v2

    .line 102
    iput-wide p1, p0, Lq8/dc;->D0:J

    .line 103
    .line 104
    monitor-exit p0
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_3

    .line 105
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 106
    .line 107
    .line 108
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 109
    .line 110
    .line 111
    return v0

    .line 112
    :catchall_3
    move-exception p1

    .line 113
    :try_start_7
    monitor-exit p0
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_3

    .line 114
    throw p1

    .line 115
    :cond_3
    const/16 v1, 0x92

    .line 116
    .line 117
    if-ne v1, p1, :cond_4

    .line 118
    .line 119
    check-cast p2, Ljava/lang/String;

    .line 120
    .line 121
    iput-object p2, p0, Lq8/cc;->t0:Ljava/lang/String;

    .line 122
    .line 123
    monitor-enter p0

    .line 124
    :try_start_8
    iget-wide p1, p0, Lq8/dc;->D0:J

    .line 125
    .line 126
    const-wide/16 v2, 0x40

    .line 127
    .line 128
    or-long/2addr p1, v2

    .line 129
    iput-wide p1, p0, Lq8/dc;->D0:J

    .line 130
    .line 131
    monitor-exit p0
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_4

    .line 132
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 133
    .line 134
    .line 135
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 136
    .line 137
    .line 138
    return v0

    .line 139
    :catchall_4
    move-exception p1

    .line 140
    :try_start_9
    monitor-exit p0
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_4

    .line 141
    throw p1

    .line 142
    :cond_4
    const/16 v1, 0x140

    .line 143
    .line 144
    if-ne v1, p1, :cond_5

    .line 145
    .line 146
    check-cast p2, Ljava/lang/Long;

    .line 147
    .line 148
    invoke-virtual {p2}, Ljava/lang/Long;->longValue()J

    .line 149
    .line 150
    .line 151
    move-result-wide p1

    .line 152
    iput-wide p1, p0, Lq8/cc;->w0:J

    .line 153
    .line 154
    monitor-enter p0

    .line 155
    :try_start_a
    iget-wide p1, p0, Lq8/dc;->D0:J

    .line 156
    .line 157
    const-wide/16 v2, 0x80

    .line 158
    .line 159
    or-long/2addr p1, v2

    .line 160
    iput-wide p1, p0, Lq8/dc;->D0:J

    .line 161
    .line 162
    monitor-exit p0
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_5

    .line 163
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 164
    .line 165
    .line 166
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 167
    .line 168
    .line 169
    return v0

    .line 170
    :catchall_5
    move-exception p1

    .line 171
    :try_start_b
    monitor-exit p0
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_5

    .line 172
    throw p1

    .line 173
    :cond_5
    const/16 v1, 0xbe

    .line 174
    .line 175
    if-ne v1, p1, :cond_6

    .line 176
    .line 177
    check-cast p2, Ljava/lang/String;

    .line 178
    .line 179
    iput-object p2, p0, Lq8/cc;->l0:Ljava/lang/String;

    .line 180
    .line 181
    monitor-enter p0

    .line 182
    :try_start_c
    iget-wide p1, p0, Lq8/dc;->D0:J

    .line 183
    .line 184
    const-wide/16 v2, 0x100

    .line 185
    .line 186
    or-long/2addr p1, v2

    .line 187
    iput-wide p1, p0, Lq8/dc;->D0:J

    .line 188
    .line 189
    monitor-exit p0
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_6

    .line 190
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 191
    .line 192
    .line 193
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 194
    .line 195
    .line 196
    return v0

    .line 197
    :catchall_6
    move-exception p1

    .line 198
    :try_start_d
    monitor-exit p0
    :try_end_d
    .catchall {:try_start_d .. :try_end_d} :catchall_6

    .line 199
    throw p1

    .line 200
    :cond_6
    const/16 v1, 0xdf

    .line 201
    .line 202
    if-ne v1, p1, :cond_7

    .line 203
    .line 204
    check-cast p2, Ljava/lang/Boolean;

    .line 205
    .line 206
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 207
    .line 208
    .line 209
    move-result p1

    .line 210
    iput-boolean p1, p0, Lq8/cc;->A0:Z

    .line 211
    .line 212
    monitor-enter p0

    .line 213
    :try_start_e
    iget-wide p1, p0, Lq8/dc;->D0:J

    .line 214
    .line 215
    const-wide/16 v2, 0x200

    .line 216
    .line 217
    or-long/2addr p1, v2

    .line 218
    iput-wide p1, p0, Lq8/dc;->D0:J

    .line 219
    .line 220
    monitor-exit p0
    :try_end_e
    .catchall {:try_start_e .. :try_end_e} :catchall_7

    .line 221
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 222
    .line 223
    .line 224
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 225
    .line 226
    .line 227
    return v0

    .line 228
    :catchall_7
    move-exception p1

    .line 229
    :try_start_f
    monitor-exit p0
    :try_end_f
    .catchall {:try_start_f .. :try_end_f} :catchall_7

    .line 230
    throw p1

    .line 231
    :cond_7
    const/16 v1, 0xf0

    .line 232
    .line 233
    if-ne v1, p1, :cond_8

    .line 234
    .line 235
    check-cast p2, Ljava/lang/Boolean;

    .line 236
    .line 237
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 238
    .line 239
    .line 240
    move-result p1

    .line 241
    iput-boolean p1, p0, Lq8/cc;->C0:Z

    .line 242
    .line 243
    monitor-enter p0

    .line 244
    :try_start_10
    iget-wide p1, p0, Lq8/dc;->D0:J

    .line 245
    .line 246
    const-wide/16 v2, 0x400

    .line 247
    .line 248
    or-long/2addr p1, v2

    .line 249
    iput-wide p1, p0, Lq8/dc;->D0:J

    .line 250
    .line 251
    monitor-exit p0
    :try_end_10
    .catchall {:try_start_10 .. :try_end_10} :catchall_8

    .line 252
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 253
    .line 254
    .line 255
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 256
    .line 257
    .line 258
    return v0

    .line 259
    :catchall_8
    move-exception p1

    .line 260
    :try_start_11
    monitor-exit p0
    :try_end_11
    .catchall {:try_start_11 .. :try_end_11} :catchall_8

    .line 261
    throw p1

    .line 262
    :cond_8
    const/16 v1, 0xcd

    .line 263
    .line 264
    if-ne v1, p1, :cond_9

    .line 265
    .line 266
    check-cast p2, Ljava/lang/Boolean;

    .line 267
    .line 268
    iput-object p2, p0, Lq8/cc;->y0:Ljava/lang/Boolean;

    .line 269
    .line 270
    monitor-enter p0

    .line 271
    :try_start_12
    iget-wide p1, p0, Lq8/dc;->D0:J

    .line 272
    .line 273
    const-wide/16 v2, 0x800

    .line 274
    .line 275
    or-long/2addr p1, v2

    .line 276
    iput-wide p1, p0, Lq8/dc;->D0:J

    .line 277
    .line 278
    monitor-exit p0
    :try_end_12
    .catchall {:try_start_12 .. :try_end_12} :catchall_9

    .line 279
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 280
    .line 281
    .line 282
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 283
    .line 284
    .line 285
    return v0

    .line 286
    :catchall_9
    move-exception p1

    .line 287
    :try_start_13
    monitor-exit p0
    :try_end_13
    .catchall {:try_start_13 .. :try_end_13} :catchall_9

    .line 288
    throw p1

    .line 289
    :cond_9
    const/16 v1, 0x1a8

    .line 290
    .line 291
    if-ne v1, p1, :cond_a

    .line 292
    .line 293
    check-cast p2, Ljava/lang/String;

    .line 294
    .line 295
    iput-object p2, p0, Lq8/cc;->s0:Ljava/lang/String;

    .line 296
    .line 297
    monitor-enter p0

    .line 298
    :try_start_14
    iget-wide p1, p0, Lq8/dc;->D0:J

    .line 299
    .line 300
    const-wide/16 v2, 0x1000

    .line 301
    .line 302
    or-long/2addr p1, v2

    .line 303
    iput-wide p1, p0, Lq8/dc;->D0:J

    .line 304
    .line 305
    monitor-exit p0
    :try_end_14
    .catchall {:try_start_14 .. :try_end_14} :catchall_a

    .line 306
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 307
    .line 308
    .line 309
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 310
    .line 311
    .line 312
    return v0

    .line 313
    :catchall_a
    move-exception p1

    .line 314
    :try_start_15
    monitor-exit p0
    :try_end_15
    .catchall {:try_start_15 .. :try_end_15} :catchall_a

    .line 315
    throw p1

    .line 316
    :cond_a
    const/16 v1, 0x44

    .line 317
    .line 318
    if-ne v1, p1, :cond_b

    .line 319
    .line 320
    check-cast p2, Ljava/lang/String;

    .line 321
    .line 322
    iput-object p2, p0, Lq8/cc;->p0:Ljava/lang/String;

    .line 323
    .line 324
    monitor-enter p0

    .line 325
    :try_start_16
    iget-wide p1, p0, Lq8/dc;->D0:J

    .line 326
    .line 327
    const-wide/16 v2, 0x2000

    .line 328
    .line 329
    or-long/2addr p1, v2

    .line 330
    iput-wide p1, p0, Lq8/dc;->D0:J

    .line 331
    .line 332
    monitor-exit p0
    :try_end_16
    .catchall {:try_start_16 .. :try_end_16} :catchall_b

    .line 333
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 334
    .line 335
    .line 336
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 337
    .line 338
    .line 339
    return v0

    .line 340
    :catchall_b
    move-exception p1

    .line 341
    :try_start_17
    monitor-exit p0
    :try_end_17
    .catchall {:try_start_17 .. :try_end_17} :catchall_b

    .line 342
    throw p1

    .line 343
    :cond_b
    const/16 v1, 0x197

    .line 344
    .line 345
    if-ne v1, p1, :cond_c

    .line 346
    .line 347
    check-cast p2, Ljava/lang/String;

    .line 348
    .line 349
    iput-object p2, p0, Lq8/cc;->x0:Ljava/lang/String;

    .line 350
    .line 351
    return v0

    .line 352
    :cond_c
    const/16 v1, 0x143

    .line 353
    .line 354
    if-ne v1, p1, :cond_d

    .line 355
    .line 356
    check-cast p2, Ljava/lang/Integer;

    .line 357
    .line 358
    iput-object p2, p0, Lq8/cc;->n0:Ljava/lang/Integer;

    .line 359
    .line 360
    monitor-enter p0

    .line 361
    :try_start_18
    iget-wide p1, p0, Lq8/dc;->D0:J

    .line 362
    .line 363
    const-wide/32 v2, 0x8000

    .line 364
    .line 365
    .line 366
    or-long/2addr p1, v2

    .line 367
    iput-wide p1, p0, Lq8/dc;->D0:J

    .line 368
    .line 369
    monitor-exit p0
    :try_end_18
    .catchall {:try_start_18 .. :try_end_18} :catchall_c

    .line 370
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 371
    .line 372
    .line 373
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 374
    .line 375
    .line 376
    return v0

    .line 377
    :catchall_c
    move-exception p1

    .line 378
    :try_start_19
    monitor-exit p0
    :try_end_19
    .catchall {:try_start_19 .. :try_end_19} :catchall_c

    .line 379
    throw p1

    .line 380
    :cond_d
    const/16 v1, 0x1a

    .line 381
    .line 382
    if-ne v1, p1, :cond_e

    .line 383
    .line 384
    check-cast p2, Ljava/lang/String;

    .line 385
    .line 386
    iput-object p2, p0, Lq8/cc;->m0:Ljava/lang/String;

    .line 387
    .line 388
    monitor-enter p0

    .line 389
    :try_start_1a
    iget-wide p1, p0, Lq8/dc;->D0:J

    .line 390
    .line 391
    const-wide/32 v2, 0x10000

    .line 392
    .line 393
    .line 394
    or-long/2addr p1, v2

    .line 395
    iput-wide p1, p0, Lq8/dc;->D0:J

    .line 396
    .line 397
    monitor-exit p0
    :try_end_1a
    .catchall {:try_start_1a .. :try_end_1a} :catchall_d

    .line 398
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 399
    .line 400
    .line 401
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 402
    .line 403
    .line 404
    return v0

    .line 405
    :catchall_d
    move-exception p1

    .line 406
    :try_start_1b
    monitor-exit p0
    :try_end_1b
    .catchall {:try_start_1b .. :try_end_1b} :catchall_d

    .line 407
    throw p1

    .line 408
    :cond_e
    const/16 v1, 0x1c

    .line 409
    .line 410
    if-ne v1, p1, :cond_f

    .line 411
    .line 412
    check-cast p2, Lcom/apple/android/music/i0;

    .line 413
    .line 414
    iput-object p2, p0, Lq8/cc;->o0:Lcom/apple/android/music/i0;

    .line 415
    .line 416
    monitor-enter p0

    .line 417
    :try_start_1c
    iget-wide p1, p0, Lq8/dc;->D0:J

    .line 418
    .line 419
    const-wide/32 v2, 0x20000

    .line 420
    .line 421
    .line 422
    or-long/2addr p1, v2

    .line 423
    iput-wide p1, p0, Lq8/dc;->D0:J

    .line 424
    .line 425
    monitor-exit p0
    :try_end_1c
    .catchall {:try_start_1c .. :try_end_1c} :catchall_e

    .line 426
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 427
    .line 428
    .line 429
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 430
    .line 431
    .line 432
    return v0

    .line 433
    :catchall_e
    move-exception p1

    .line 434
    :try_start_1d
    monitor-exit p0
    :try_end_1d
    .catchall {:try_start_1d .. :try_end_1d} :catchall_e

    .line 435
    throw p1

    .line 436
    :cond_f
    const/16 v1, 0x83

    .line 437
    .line 438
    if-ne v1, p1, :cond_10

    .line 439
    .line 440
    check-cast p2, Ljava/lang/Integer;

    .line 441
    .line 442
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 443
    .line 444
    .line 445
    move-result p1

    .line 446
    iput p1, p0, Lq8/cc;->u0:I

    .line 447
    .line 448
    monitor-enter p0

    .line 449
    :try_start_1e
    iget-wide p1, p0, Lq8/dc;->D0:J

    .line 450
    .line 451
    const-wide/32 v2, 0x40000

    .line 452
    .line 453
    .line 454
    or-long/2addr p1, v2

    .line 455
    iput-wide p1, p0, Lq8/dc;->D0:J

    .line 456
    .line 457
    monitor-exit p0
    :try_end_1e
    .catchall {:try_start_1e .. :try_end_1e} :catchall_f

    .line 458
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 459
    .line 460
    .line 461
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 462
    .line 463
    .line 464
    return v0

    .line 465
    :catchall_f
    move-exception p1

    .line 466
    :try_start_1f
    monitor-exit p0
    :try_end_1f
    .catchall {:try_start_1f .. :try_end_1f} :catchall_f

    .line 467
    throw p1

    .line 468
    :cond_10
    const/16 v1, 0x1b9

    .line 469
    .line 470
    if-ne v1, p1, :cond_11

    .line 471
    .line 472
    check-cast p2, Ljava/lang/String;

    .line 473
    .line 474
    iput-object p2, p0, Lq8/cc;->q0:Ljava/lang/String;

    .line 475
    .line 476
    monitor-enter p0

    .line 477
    :try_start_20
    iget-wide p1, p0, Lq8/dc;->D0:J

    .line 478
    .line 479
    const-wide/32 v2, 0x80000

    .line 480
    .line 481
    .line 482
    or-long/2addr p1, v2

    .line 483
    iput-wide p1, p0, Lq8/dc;->D0:J

    .line 484
    .line 485
    monitor-exit p0
    :try_end_20
    .catchall {:try_start_20 .. :try_end_20} :catchall_10

    .line 486
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 487
    .line 488
    .line 489
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 490
    .line 491
    .line 492
    return v0

    .line 493
    :catchall_10
    move-exception p1

    .line 494
    :try_start_21
    monitor-exit p0
    :try_end_21
    .catchall {:try_start_21 .. :try_end_21} :catchall_10

    .line 495
    throw p1

    .line 496
    :cond_11
    const/16 v1, 0x38

    .line 497
    .line 498
    if-ne v1, p1, :cond_12

    .line 499
    .line 500
    check-cast p2, Ljava/lang/Integer;

    .line 501
    .line 502
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 503
    .line 504
    .line 505
    move-result p1

    .line 506
    iput p1, p0, Lq8/cc;->v0:I

    .line 507
    .line 508
    monitor-enter p0

    .line 509
    :try_start_22
    iget-wide p1, p0, Lq8/dc;->D0:J

    .line 510
    .line 511
    const-wide/32 v2, 0x100000

    .line 512
    .line 513
    .line 514
    or-long/2addr p1, v2

    .line 515
    iput-wide p1, p0, Lq8/dc;->D0:J

    .line 516
    .line 517
    monitor-exit p0
    :try_end_22
    .catchall {:try_start_22 .. :try_end_22} :catchall_11

    .line 518
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 519
    .line 520
    .line 521
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 522
    .line 523
    .line 524
    return v0

    .line 525
    :catchall_11
    move-exception p1

    .line 526
    :try_start_23
    monitor-exit p0
    :try_end_23
    .catchall {:try_start_23 .. :try_end_23} :catchall_11

    .line 527
    throw p1

    .line 528
    :cond_12
    const/4 p0, 0x0

    .line 529
    return p0
.end method

.method public final l()V
    .locals 42

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v2, v1, Lq8/dc;->D0:J

    .line 5
    .line 6
    const-wide/16 v4, 0x0

    .line 7
    .line 8
    iput-wide v4, v1, Lq8/dc;->D0:J

    .line 9
    .line 10
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    iget-object v0, v1, Lq8/cc;->z0:Ljava/lang/Boolean;

    .line 12
    .line 13
    iget-boolean v6, v1, Lq8/cc;->B0:Z

    .line 14
    .line 15
    iget-object v7, v1, Lq8/cc;->r0:Ljava/lang/Integer;

    .line 16
    .line 17
    iget-object v8, v1, Lq8/cc;->t0:Ljava/lang/String;

    .line 18
    .line 19
    iget-wide v9, v1, Lq8/cc;->w0:J

    .line 20
    .line 21
    iget-object v11, v1, Lq8/cc;->l0:Ljava/lang/String;

    .line 22
    .line 23
    iget-boolean v12, v1, Lq8/cc;->A0:Z

    .line 24
    .line 25
    iget-boolean v13, v1, Lq8/cc;->C0:Z

    .line 26
    .line 27
    iget-object v14, v1, Lq8/cc;->y0:Ljava/lang/Boolean;

    .line 28
    .line 29
    iget-object v15, v1, Lq8/cc;->s0:Ljava/lang/String;

    .line 30
    .line 31
    move-wide/from16 v16, v4

    .line 32
    .line 33
    iget-object v4, v1, Lq8/cc;->p0:Ljava/lang/String;

    .line 34
    .line 35
    iget-object v5, v1, Lq8/cc;->n0:Ljava/lang/Integer;

    .line 36
    .line 37
    move-wide/from16 v18, v2

    .line 38
    .line 39
    iget-object v2, v1, Lq8/cc;->m0:Ljava/lang/String;

    .line 40
    .line 41
    iget-object v3, v1, Lq8/cc;->o0:Lcom/apple/android/music/i0;

    .line 42
    .line 43
    move-object/from16 v20, v14

    .line 44
    .line 45
    iget v14, v1, Lq8/cc;->u0:I

    .line 46
    .line 47
    move/from16 v21, v13

    .line 48
    .line 49
    iget-object v13, v1, Lq8/cc;->q0:Ljava/lang/String;

    .line 50
    .line 51
    move/from16 v22, v6

    .line 52
    .line 53
    iget v6, v1, Lq8/cc;->v0:I

    .line 54
    .line 55
    const-wide/32 v23, 0x200004

    .line 56
    .line 57
    .line 58
    and-long v23, v18, v23

    .line 59
    .line 60
    cmp-long v23, v23, v16

    .line 61
    .line 62
    const-wide/32 v24, 0x200008

    .line 63
    .line 64
    .line 65
    and-long v24, v18, v24

    .line 66
    .line 67
    cmp-long v24, v24, v16

    .line 68
    .line 69
    const-wide/32 v25, 0x200010

    .line 70
    .line 71
    .line 72
    and-long v25, v18, v25

    .line 73
    .line 74
    cmp-long v25, v25, v16

    .line 75
    .line 76
    const-wide/32 v26, 0x200020

    .line 77
    .line 78
    .line 79
    and-long v26, v18, v26

    .line 80
    .line 81
    cmp-long v26, v26, v16

    .line 82
    .line 83
    const-wide/32 v27, 0x200040

    .line 84
    .line 85
    .line 86
    and-long v27, v18, v27

    .line 87
    .line 88
    cmp-long v27, v27, v16

    .line 89
    .line 90
    const-wide/32 v28, 0x200080

    .line 91
    .line 92
    .line 93
    and-long v28, v18, v28

    .line 94
    .line 95
    cmp-long v28, v28, v16

    .line 96
    .line 97
    const-wide/32 v29, 0x200100

    .line 98
    .line 99
    .line 100
    and-long v29, v18, v29

    .line 101
    .line 102
    cmp-long v29, v29, v16

    .line 103
    .line 104
    const-wide/32 v30, 0x200200

    .line 105
    .line 106
    .line 107
    and-long v30, v18, v30

    .line 108
    .line 109
    cmp-long v30, v30, v16

    .line 110
    .line 111
    const-wide/32 v31, 0x200400

    .line 112
    .line 113
    .line 114
    and-long v31, v18, v31

    .line 115
    .line 116
    cmp-long v31, v31, v16

    .line 117
    .line 118
    const-wide/32 v32, 0x200800

    .line 119
    .line 120
    .line 121
    and-long v32, v18, v32

    .line 122
    .line 123
    cmp-long v32, v32, v16

    .line 124
    .line 125
    if-eqz v32, :cond_0

    .line 126
    .line 127
    invoke-static/range {v20 .. v20}, Landroidx/databinding/ViewDataBinding;->f0(Ljava/lang/Boolean;)Z

    .line 128
    .line 129
    .line 130
    move-result v20

    .line 131
    :goto_0
    move/from16 v33, v12

    .line 132
    .line 133
    move/from16 v12, v20

    .line 134
    .line 135
    goto :goto_1

    .line 136
    :cond_0
    const/16 v20, 0x0

    .line 137
    .line 138
    goto :goto_0

    .line 139
    :goto_1
    const-wide/32 v34, 0x201000

    .line 140
    .line 141
    .line 142
    and-long v34, v18, v34

    .line 143
    .line 144
    cmp-long v20, v34, v16

    .line 145
    .line 146
    const-wide/32 v34, 0x202000

    .line 147
    .line 148
    .line 149
    and-long v34, v18, v34

    .line 150
    .line 151
    cmp-long v34, v34, v16

    .line 152
    .line 153
    const-wide/32 v35, 0x208000

    .line 154
    .line 155
    .line 156
    and-long v35, v18, v35

    .line 157
    .line 158
    cmp-long v35, v35, v16

    .line 159
    .line 160
    const-wide/32 v36, 0x210000

    .line 161
    .line 162
    .line 163
    and-long v36, v18, v36

    .line 164
    .line 165
    cmp-long v36, v36, v16

    .line 166
    .line 167
    const-wide/32 v37, 0x220000

    .line 168
    .line 169
    .line 170
    and-long v37, v18, v37

    .line 171
    .line 172
    cmp-long v37, v37, v16

    .line 173
    .line 174
    const-wide/32 v38, 0x240000

    .line 175
    .line 176
    .line 177
    and-long v38, v18, v38

    .line 178
    .line 179
    cmp-long v38, v38, v16

    .line 180
    .line 181
    const-wide/32 v39, 0x280000

    .line 182
    .line 183
    .line 184
    and-long v39, v18, v39

    .line 185
    .line 186
    cmp-long v39, v39, v16

    .line 187
    .line 188
    const-wide/32 v40, 0x300000

    .line 189
    .line 190
    .line 191
    and-long v40, v18, v40

    .line 192
    .line 193
    cmp-long v40, v40, v16

    .line 194
    .line 195
    if-eqz v29, :cond_1

    .line 196
    .line 197
    move-object/from16 v29, v0

    .line 198
    .line 199
    iget-object v0, v1, Lq8/cc;->X:Lq8/ye;

    .line 200
    .line 201
    invoke-virtual {v0, v11}, Lq8/ye;->setImageUrl(Ljava/lang/String;)V

    .line 202
    .line 203
    .line 204
    goto :goto_2

    .line 205
    :cond_1
    move-object/from16 v29, v0

    .line 206
    .line 207
    :goto_2
    if-eqz v36, :cond_2

    .line 208
    .line 209
    iget-object v0, v1, Lq8/cc;->X:Lq8/ye;

    .line 210
    .line 211
    invoke-virtual {v0, v2}, Lq8/ye;->setArtworkBGColor(Ljava/lang/String;)V

    .line 212
    .line 213
    .line 214
    :cond_2
    if-eqz v35, :cond_3

    .line 215
    .line 216
    iget-object v0, v1, Lq8/cc;->X:Lq8/ye;

    .line 217
    .line 218
    invoke-virtual {v0, v5}, Lq8/ye;->y0(Ljava/lang/Integer;)V

    .line 219
    .line 220
    .line 221
    :cond_3
    if-eqz v37, :cond_4

    .line 222
    .line 223
    iget-object v0, v1, Lq8/cc;->X:Lq8/ye;

    .line 224
    .line 225
    invoke-virtual {v0, v3}, Lq8/ye;->o0(Lcom/apple/android/music/i0;)V

    .line 226
    .line 227
    .line 228
    :cond_4
    if-eqz v34, :cond_5

    .line 229
    .line 230
    iget-object v0, v1, Lq8/cc;->X:Lq8/ye;

    .line 231
    .line 232
    invoke-virtual {v0, v4}, Lq8/ye;->setCaption(Ljava/lang/String;)V

    .line 233
    .line 234
    .line 235
    :cond_5
    if-eqz v39, :cond_6

    .line 236
    .line 237
    iget-object v0, v1, Lq8/cc;->X:Lq8/ye;

    .line 238
    .line 239
    invoke-virtual {v0, v13}, Lq8/ye;->setTitle(Ljava/lang/String;)V

    .line 240
    .line 241
    .line 242
    :cond_6
    if-eqz v26, :cond_7

    .line 243
    .line 244
    iget-object v0, v1, Lq8/cc;->X:Lq8/ye;

    .line 245
    .line 246
    invoke-virtual {v0, v7}, Lq8/ye;->A0(Ljava/lang/Integer;)V

    .line 247
    .line 248
    .line 249
    :cond_7
    if-eqz v20, :cond_8

    .line 250
    .line 251
    iget-object v0, v1, Lq8/cc;->X:Lq8/ye;

    .line 252
    .line 253
    invoke-virtual {v0, v15}, Lq8/ye;->B0(Ljava/lang/String;)V

    .line 254
    .line 255
    .line 256
    :cond_8
    if-eqz v27, :cond_9

    .line 257
    .line 258
    iget-object v0, v1, Lq8/cc;->X:Lq8/ye;

    .line 259
    .line 260
    invoke-virtual {v0, v8}, Lq8/ye;->r0(Ljava/lang/String;)V

    .line 261
    .line 262
    .line 263
    :cond_9
    if-eqz v38, :cond_a

    .line 264
    .line 265
    iget-object v0, v1, Lq8/cc;->X:Lq8/ye;

    .line 266
    .line 267
    invoke-virtual {v0, v14}, Lq8/ye;->q0(I)V

    .line 268
    .line 269
    .line 270
    :cond_a
    if-eqz v32, :cond_b

    .line 271
    .line 272
    iget-object v0, v1, Lq8/cc;->X:Lq8/ye;

    .line 273
    .line 274
    invoke-virtual {v0, v12}, Lq8/ye;->t0(Z)V

    .line 275
    .line 276
    .line 277
    :cond_b
    if-eqz v23, :cond_c

    .line 278
    .line 279
    iget-object v0, v1, Lq8/cc;->X:Lq8/ye;

    .line 280
    .line 281
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 282
    .line 283
    .line 284
    :cond_c
    if-eqz v40, :cond_d

    .line 285
    .line 286
    iget-object v0, v1, Lq8/cc;->X:Lq8/ye;

    .line 287
    .line 288
    invoke-virtual {v0, v6}, Lq8/ye;->p0(I)V

    .line 289
    .line 290
    .line 291
    :cond_d
    if-eqz v28, :cond_e

    .line 292
    .line 293
    iget-object v0, v1, Lq8/cc;->X:Lq8/ye;

    .line 294
    .line 295
    invoke-virtual {v0, v9, v10}, Lq8/ye;->setPersistentId(J)V

    .line 296
    .line 297
    .line 298
    :cond_e
    const-wide/32 v2, 0x200000

    .line 299
    .line 300
    .line 301
    and-long v2, v18, v2

    .line 302
    .line 303
    cmp-long v0, v2, v16

    .line 304
    .line 305
    if-eqz v0, :cond_f

    .line 306
    .line 307
    iget-object v0, v1, Lq8/cc;->X:Lq8/ye;

    .line 308
    .line 309
    const/4 v2, 0x1

    .line 310
    invoke-virtual {v0, v2}, Lq8/ye;->s0(Z)V

    .line 311
    .line 312
    .line 313
    :cond_f
    if-eqz v24, :cond_10

    .line 314
    .line 315
    iget-object v0, v1, Lq8/cc;->X:Lq8/ye;

    .line 316
    .line 317
    move-object/from16 v2, v29

    .line 318
    .line 319
    invoke-virtual {v0, v2}, Lq8/ye;->x0(Ljava/lang/Boolean;)V

    .line 320
    .line 321
    .line 322
    :cond_10
    if-eqz v30, :cond_11

    .line 323
    .line 324
    iget-object v0, v1, Lq8/cc;->X:Lq8/ye;

    .line 325
    .line 326
    move/from16 v2, v33

    .line 327
    .line 328
    invoke-virtual {v0, v2}, Lq8/ye;->u0(Z)V

    .line 329
    .line 330
    .line 331
    :cond_11
    if-eqz v25, :cond_12

    .line 332
    .line 333
    iget-object v0, v1, Lq8/cc;->X:Lq8/ye;

    .line 334
    .line 335
    move/from16 v2, v22

    .line 336
    .line 337
    invoke-virtual {v0, v2}, Lq8/ye;->v0(Z)V

    .line 338
    .line 339
    .line 340
    :cond_12
    if-eqz v31, :cond_13

    .line 341
    .line 342
    iget-object v0, v1, Lq8/cc;->X:Lq8/ye;

    .line 343
    .line 344
    move/from16 v2, v21

    .line 345
    .line 346
    invoke-virtual {v0, v2}, Lq8/ye;->w0(Z)V

    .line 347
    .line 348
    .line 349
    :cond_13
    iget-object v0, v1, Lq8/cc;->X:Lq8/ye;

    .line 350
    .line 351
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->m()V

    .line 352
    .line 353
    .line 354
    return-void

    .line 355
    :catchall_0
    move-exception v0

    .line 356
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 357
    throw v0
.end method

.method public final v()Z
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-wide v0, p0, Lq8/dc;->D0:J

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
    iget-object p0, p0, Lq8/cc;->X:Lq8/ye;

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
    iput-wide v0, p0, Lq8/dc;->D0:J

    .line 6
    .line 7
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 8
    iget-object v0, p0, Lq8/cc;->X:Lq8/ye;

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
