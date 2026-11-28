.class public final Lq8/ac;
.super Lq8/Zb;
.source "MusicApp"


# static fields
.field public static final w0:Landroidx/databinding/ViewDataBinding$f;


# instance fields
.field public final u0:Lq8/O7;

.field public v0:J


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
    sput-object v0, Lq8/ac;->w0:Landroidx/databinding/ViewDataBinding$f;

    .line 8
    .line 9
    const-string v1, "large_list_d2_station_param_basic_types"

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
    const v3, 0x7f0d03e2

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

.method public constructor <init>(Landroidx/databinding/f;Landroid/view/View;)V
    .locals 12

    .line 1
    sget-object v0, Lq8/ac;->w0:Landroidx/databinding/ViewDataBinding$f;

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    const/4 v2, 0x0

    .line 5
    invoke-static {p1, p2, v1, v0, v2}, Landroidx/databinding/ViewDataBinding;->C(Landroidx/databinding/f;Landroid/view/View;ILandroidx/databinding/ViewDataBinding$f;Landroid/util/SparseIntArray;)[Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const/4 v5, 0x0

    .line 10
    const/4 v11, 0x0

    .line 11
    const/4 v8, 0x0

    .line 12
    const/4 v9, 0x0

    .line 13
    const/4 v7, 0x0

    .line 14
    const/4 v10, 0x0

    .line 15
    move-object v3, p0

    .line 16
    move-object v6, p1

    .line 17
    move-object v4, p2

    .line 18
    invoke-direct/range {v3 .. v11}, Lq8/Zb;-><init>(Landroid/view/View;Landroid/view/View;Landroidx/databinding/f;Lcom/apple/android/music/common/CustomImageView;Lcom/apple/android/music/common/views/CustomTextView;Lcom/apple/android/music/common/views/CustomTextView;Lcom/apple/android/music/common/views/CustomTextView;Lcom/apple/android/music/common/views/CustomTextView;)V

    .line 19
    .line 20
    .line 21
    const-wide/16 p0, -0x1

    .line 22
    .line 23
    iput-wide p0, v3, Lq8/ac;->v0:J

    .line 24
    .line 25
    const/4 p0, 0x1

    .line 26
    aget-object p0, v0, p0

    .line 27
    .line 28
    check-cast p0, Lq8/O7;

    .line 29
    .line 30
    iput-object p0, v3, Lq8/ac;->u0:Lq8/O7;

    .line 31
    .line 32
    if-eqz p0, :cond_0

    .line 33
    .line 34
    iput-object v3, p0, Landroidx/databinding/ViewDataBinding;->l:Landroidx/databinding/ViewDataBinding;

    .line 35
    .line 36
    :cond_0
    const/4 p0, 0x0

    .line 37
    aget-object p0, v0, p0

    .line 38
    .line 39
    check-cast p0, Landroid/widget/FrameLayout;

    .line 40
    .line 41
    invoke-virtual {p0, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 42
    .line 43
    .line 44
    const p0, 0x7f0a02dc

    .line 45
    .line 46
    .line 47
    invoke-virtual {v4, p0, v3}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 48
    .line 49
    .line 50
    invoke-virtual {v3}, Lq8/ac;->x()V

    .line 51
    .line 52
    .line 53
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
    check-cast p3, Landroidx/lifecycle/H;

    .line 5
    .line 6
    if-nez p2, :cond_1

    .line 7
    .line 8
    monitor-enter p0

    .line 9
    :try_start_0
    iget-wide p1, p0, Lq8/ac;->v0:J

    .line 10
    .line 11
    const-wide/16 v0, 0x1

    .line 12
    .line 13
    or-long/2addr p1, v0

    .line 14
    iput-wide p1, p0, Lq8/ac;->v0:J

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
    .locals 5

    .line 1
    const/4 v0, 0x1

    .line 2
    const/16 v1, 0x150

    .line 3
    .line 4
    if-ne v1, p1, :cond_0

    .line 5
    .line 6
    check-cast p2, Ljava/lang/Integer;

    .line 7
    .line 8
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    iput p1, p0, Lq8/Zb;->d0:I

    .line 13
    .line 14
    monitor-enter p0

    .line 15
    :try_start_0
    iget-wide p1, p0, Lq8/ac;->v0:J

    .line 16
    .line 17
    const-wide/16 v2, 0x2

    .line 18
    .line 19
    or-long/2addr p1, v2

    .line 20
    iput-wide p1, p0, Lq8/ac;->v0:J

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
    const/16 v1, 0xdf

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
    iput-boolean p1, p0, Lq8/Zb;->s0:Z

    .line 44
    .line 45
    monitor-enter p0

    .line 46
    :try_start_2
    iget-wide p1, p0, Lq8/ac;->v0:J

    .line 47
    .line 48
    const-wide/16 v2, 0x4

    .line 49
    .line 50
    or-long/2addr p1, v2

    .line 51
    iput-wide p1, p0, Lq8/ac;->v0:J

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
    const/16 v1, 0x50

    .line 65
    .line 66
    if-ne v1, p1, :cond_2

    .line 67
    .line 68
    check-cast p2, Ljava/lang/String;

    .line 69
    .line 70
    iput-object p2, p0, Lq8/Zb;->f0:Ljava/lang/String;

    .line 71
    .line 72
    monitor-enter p0

    .line 73
    :try_start_4
    iget-wide p1, p0, Lq8/ac;->v0:J

    .line 74
    .line 75
    const-wide/16 v2, 0x8

    .line 76
    .line 77
    or-long/2addr p1, v2

    .line 78
    iput-wide p1, p0, Lq8/ac;->v0:J

    .line 79
    .line 80
    monitor-exit p0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 81
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 82
    .line 83
    .line 84
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 85
    .line 86
    .line 87
    return v0

    .line 88
    :catchall_2
    move-exception p1

    .line 89
    :try_start_5
    monitor-exit p0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    .line 90
    throw p1

    .line 91
    :cond_2
    const/16 v1, 0xd1

    .line 92
    .line 93
    if-ne v1, p1, :cond_3

    .line 94
    .line 95
    check-cast p2, Ljava/lang/Boolean;

    .line 96
    .line 97
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 98
    .line 99
    .line 100
    move-result p1

    .line 101
    iput-boolean p1, p0, Lq8/Zb;->g0:Z

    .line 102
    .line 103
    monitor-enter p0

    .line 104
    :try_start_6
    iget-wide p1, p0, Lq8/ac;->v0:J

    .line 105
    .line 106
    const-wide/16 v2, 0x10

    .line 107
    .line 108
    or-long/2addr p1, v2

    .line 109
    iput-wide p1, p0, Lq8/ac;->v0:J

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
    const/16 v1, 0x29

    .line 123
    .line 124
    if-ne v1, p1, :cond_4

    .line 125
    .line 126
    check-cast p2, Ljava/util/List;

    .line 127
    .line 128
    iput-object p2, p0, Lq8/Zb;->t0:Ljava/util/List;

    .line 129
    .line 130
    monitor-enter p0

    .line 131
    :try_start_8
    iget-wide p1, p0, Lq8/ac;->v0:J

    .line 132
    .line 133
    const-wide/16 v2, 0x20

    .line 134
    .line 135
    or-long/2addr p1, v2

    .line 136
    iput-wide p1, p0, Lq8/ac;->v0:J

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
    const/16 v1, 0x1a8

    .line 150
    .line 151
    if-ne v1, p1, :cond_5

    .line 152
    .line 153
    check-cast p2, Ljava/lang/String;

    .line 154
    .line 155
    iput-object p2, p0, Lq8/Zb;->n0:Ljava/lang/String;

    .line 156
    .line 157
    monitor-enter p0

    .line 158
    :try_start_a
    iget-wide p1, p0, Lq8/ac;->v0:J

    .line 159
    .line 160
    const-wide/16 v2, 0x40

    .line 161
    .line 162
    or-long/2addr p1, v2

    .line 163
    iput-wide p1, p0, Lq8/ac;->v0:J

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
    const/16 v1, 0x44

    .line 177
    .line 178
    if-ne v1, p1, :cond_6

    .line 179
    .line 180
    check-cast p2, Ljava/lang/String;

    .line 181
    .line 182
    iput-object p2, p0, Lq8/Zb;->k0:Ljava/lang/String;

    .line 183
    .line 184
    monitor-enter p0

    .line 185
    :try_start_c
    iget-wide p1, p0, Lq8/ac;->v0:J

    .line 186
    .line 187
    const-wide/16 v2, 0x80

    .line 188
    .line 189
    or-long/2addr p1, v2

    .line 190
    iput-wide p1, p0, Lq8/ac;->v0:J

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
    iput-object p2, p0, Lq8/Zb;->i0:Ljava/lang/Integer;

    .line 210
    .line 211
    monitor-enter p0

    .line 212
    :try_start_e
    iget-wide p1, p0, Lq8/ac;->v0:J

    .line 213
    .line 214
    const-wide/16 v2, 0x100

    .line 215
    .line 216
    or-long/2addr p1, v2

    .line 217
    iput-wide p1, p0, Lq8/ac;->v0:J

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
    const/16 v1, 0x1a

    .line 231
    .line 232
    if-ne v1, p1, :cond_8

    .line 233
    .line 234
    check-cast p2, Ljava/lang/String;

    .line 235
    .line 236
    iput-object p2, p0, Lq8/Zb;->h0:Ljava/lang/String;

    .line 237
    .line 238
    monitor-enter p0

    .line 239
    :try_start_10
    iget-wide p1, p0, Lq8/ac;->v0:J

    .line 240
    .line 241
    const-wide/16 v2, 0x200

    .line 242
    .line 243
    or-long/2addr p1, v2

    .line 244
    iput-wide p1, p0, Lq8/ac;->v0:J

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
    iput-object p2, p0, Lq8/Zb;->j0:Lcom/apple/android/music/i0;

    .line 264
    .line 265
    monitor-enter p0

    .line 266
    :try_start_12
    iget-wide p1, p0, Lq8/ac;->v0:J

    .line 267
    .line 268
    const-wide/16 v2, 0x400

    .line 269
    .line 270
    or-long/2addr p1, v2

    .line 271
    iput-wide p1, p0, Lq8/ac;->v0:J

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
    const/16 v1, 0x188

    .line 285
    .line 286
    if-ne v1, p1, :cond_a

    .line 287
    .line 288
    check-cast p2, Ljava/lang/Integer;

    .line 289
    .line 290
    iput-object p2, p0, Lq8/Zb;->q0:Ljava/lang/Integer;

    .line 291
    .line 292
    monitor-enter p0

    .line 293
    :try_start_14
    iget-wide p1, p0, Lq8/ac;->v0:J

    .line 294
    .line 295
    const-wide/16 v2, 0x800

    .line 296
    .line 297
    or-long/2addr p1, v2

    .line 298
    iput-wide p1, p0, Lq8/ac;->v0:J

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
    const/16 v1, 0x47

    .line 312
    .line 313
    if-ne v1, p1, :cond_b

    .line 314
    .line 315
    check-cast p2, Ljava/lang/Integer;

    .line 316
    .line 317
    iput-object p2, p0, Lq8/Zb;->l0:Ljava/lang/Integer;

    .line 318
    .line 319
    monitor-enter p0

    .line 320
    :try_start_16
    iget-wide p1, p0, Lq8/ac;->v0:J

    .line 321
    .line 322
    const-wide/16 v2, 0x1000

    .line 323
    .line 324
    or-long/2addr p1, v2

    .line 325
    iput-wide p1, p0, Lq8/ac;->v0:J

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
    const/16 v1, 0x83

    .line 339
    .line 340
    if-ne v1, p1, :cond_c

    .line 341
    .line 342
    check-cast p2, Ljava/lang/Integer;

    .line 343
    .line 344
    iput-object p2, p0, Lq8/Zb;->r0:Ljava/lang/Integer;

    .line 345
    .line 346
    monitor-enter p0

    .line 347
    :try_start_18
    iget-wide p1, p0, Lq8/ac;->v0:J

    .line 348
    .line 349
    const-wide/16 v2, 0x2000

    .line 350
    .line 351
    or-long/2addr p1, v2

    .line 352
    iput-wide p1, p0, Lq8/ac;->v0:J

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
    const/16 v1, 0x1b9

    .line 366
    .line 367
    if-ne v1, p1, :cond_d

    .line 368
    .line 369
    check-cast p2, Ljava/lang/String;

    .line 370
    .line 371
    iput-object p2, p0, Lq8/Zb;->m0:Ljava/lang/String;

    .line 372
    .line 373
    monitor-enter p0

    .line 374
    :try_start_1a
    iget-wide p1, p0, Lq8/ac;->v0:J

    .line 375
    .line 376
    const-wide/16 v2, 0x4000

    .line 377
    .line 378
    or-long/2addr p1, v2

    .line 379
    iput-wide p1, p0, Lq8/ac;->v0:J

    .line 380
    .line 381
    monitor-exit p0
    :try_end_1a
    .catchall {:try_start_1a .. :try_end_1a} :catchall_d

    .line 382
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 383
    .line 384
    .line 385
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 386
    .line 387
    .line 388
    return v0

    .line 389
    :catchall_d
    move-exception p1

    .line 390
    :try_start_1b
    monitor-exit p0
    :try_end_1b
    .catchall {:try_start_1b .. :try_end_1b} :catchall_d

    .line 391
    throw p1

    .line 392
    :cond_d
    const/4 v1, 0x0

    .line 393
    const/16 v2, 0xbf

    .line 394
    .line 395
    if-ne v2, p1, :cond_e

    .line 396
    .line 397
    check-cast p2, Landroidx/lifecycle/H;

    .line 398
    .line 399
    invoke-virtual {p0, v1, p2}, Landroidx/databinding/ViewDataBinding;->m0(ILandroidx/lifecycle/H;)V

    .line 400
    .line 401
    .line 402
    iput-object p2, p0, Lq8/Zb;->e0:Landroidx/lifecycle/H;

    .line 403
    .line 404
    monitor-enter p0

    .line 405
    :try_start_1c
    iget-wide p1, p0, Lq8/ac;->v0:J

    .line 406
    .line 407
    const-wide/16 v3, 0x1

    .line 408
    .line 409
    or-long/2addr p1, v3

    .line 410
    iput-wide p1, p0, Lq8/ac;->v0:J

    .line 411
    .line 412
    monitor-exit p0
    :try_end_1c
    .catchall {:try_start_1c .. :try_end_1c} :catchall_e

    .line 413
    invoke-virtual {p0, v2}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 414
    .line 415
    .line 416
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 417
    .line 418
    .line 419
    return v0

    .line 420
    :catchall_e
    move-exception p1

    .line 421
    :try_start_1d
    monitor-exit p0
    :try_end_1d
    .catchall {:try_start_1d .. :try_end_1d} :catchall_e

    .line 422
    throw p1

    .line 423
    :cond_e
    const/16 v2, 0x1ab

    .line 424
    .line 425
    if-ne v2, p1, :cond_f

    .line 426
    .line 427
    check-cast p2, Ljava/lang/Integer;

    .line 428
    .line 429
    iput-object p2, p0, Lq8/Zb;->o0:Ljava/lang/Integer;

    .line 430
    .line 431
    monitor-enter p0

    .line 432
    :try_start_1e
    iget-wide p1, p0, Lq8/ac;->v0:J

    .line 433
    .line 434
    const-wide/32 v3, 0x8000

    .line 435
    .line 436
    .line 437
    or-long/2addr p1, v3

    .line 438
    iput-wide p1, p0, Lq8/ac;->v0:J

    .line 439
    .line 440
    monitor-exit p0
    :try_end_1e
    .catchall {:try_start_1e .. :try_end_1e} :catchall_f

    .line 441
    invoke-virtual {p0, v2}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 442
    .line 443
    .line 444
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 445
    .line 446
    .line 447
    return v0

    .line 448
    :catchall_f
    move-exception p1

    .line 449
    :try_start_1f
    monitor-exit p0
    :try_end_1f
    .catchall {:try_start_1f .. :try_end_1f} :catchall_f

    .line 450
    throw p1

    .line 451
    :cond_f
    const/16 v2, 0x187

    .line 452
    .line 453
    if-ne v2, p1, :cond_10

    .line 454
    .line 455
    check-cast p2, Ljava/lang/String;

    .line 456
    .line 457
    iput-object p2, p0, Lq8/Zb;->p0:Ljava/lang/String;

    .line 458
    .line 459
    monitor-enter p0

    .line 460
    :try_start_20
    iget-wide p1, p0, Lq8/ac;->v0:J

    .line 461
    .line 462
    const-wide/32 v3, 0x10000

    .line 463
    .line 464
    .line 465
    or-long/2addr p1, v3

    .line 466
    iput-wide p1, p0, Lq8/ac;->v0:J

    .line 467
    .line 468
    monitor-exit p0
    :try_end_20
    .catchall {:try_start_20 .. :try_end_20} :catchall_10

    .line 469
    invoke-virtual {p0, v2}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 470
    .line 471
    .line 472
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 473
    .line 474
    .line 475
    return v0

    .line 476
    :catchall_10
    move-exception p1

    .line 477
    :try_start_21
    monitor-exit p0
    :try_end_21
    .catchall {:try_start_21 .. :try_end_21} :catchall_10

    .line 478
    throw p1

    .line 479
    :cond_10
    return v1
.end method

.method public final l()V
    .locals 40

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v2, v1, Lq8/ac;->v0:J

    .line 5
    .line 6
    const-wide/16 v4, 0x0

    .line 7
    .line 8
    iput-wide v4, v1, Lq8/ac;->v0:J

    .line 9
    .line 10
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    iget v0, v1, Lq8/Zb;->d0:I

    .line 12
    .line 13
    iget-boolean v6, v1, Lq8/Zb;->s0:Z

    .line 14
    .line 15
    iget-object v7, v1, Lq8/Zb;->f0:Ljava/lang/String;

    .line 16
    .line 17
    iget-boolean v8, v1, Lq8/Zb;->g0:Z

    .line 18
    .line 19
    iget-object v9, v1, Lq8/Zb;->t0:Ljava/util/List;

    .line 20
    .line 21
    iget-object v10, v1, Lq8/Zb;->n0:Ljava/lang/String;

    .line 22
    .line 23
    iget-object v11, v1, Lq8/Zb;->k0:Ljava/lang/String;

    .line 24
    .line 25
    iget-object v12, v1, Lq8/Zb;->i0:Ljava/lang/Integer;

    .line 26
    .line 27
    iget-object v13, v1, Lq8/Zb;->h0:Ljava/lang/String;

    .line 28
    .line 29
    iget-object v14, v1, Lq8/Zb;->j0:Lcom/apple/android/music/i0;

    .line 30
    .line 31
    iget-object v15, v1, Lq8/Zb;->q0:Ljava/lang/Integer;

    .line 32
    .line 33
    move-wide/from16 v16, v4

    .line 34
    .line 35
    iget-object v4, v1, Lq8/Zb;->l0:Ljava/lang/Integer;

    .line 36
    .line 37
    iget-object v5, v1, Lq8/Zb;->r0:Ljava/lang/Integer;

    .line 38
    .line 39
    move-wide/from16 v18, v2

    .line 40
    .line 41
    iget-object v2, v1, Lq8/Zb;->m0:Ljava/lang/String;

    .line 42
    .line 43
    iget-object v3, v1, Lq8/Zb;->e0:Landroidx/lifecycle/H;

    .line 44
    .line 45
    move-object/from16 v20, v9

    .line 46
    .line 47
    iget-object v9, v1, Lq8/Zb;->o0:Ljava/lang/Integer;

    .line 48
    .line 49
    move/from16 v21, v6

    .line 50
    .line 51
    iget-object v6, v1, Lq8/Zb;->p0:Ljava/lang/String;

    .line 52
    .line 53
    const-wide/32 v22, 0x20002

    .line 54
    .line 55
    .line 56
    and-long v22, v18, v22

    .line 57
    .line 58
    cmp-long v22, v22, v16

    .line 59
    .line 60
    const-wide/32 v23, 0x20004

    .line 61
    .line 62
    .line 63
    and-long v23, v18, v23

    .line 64
    .line 65
    cmp-long v23, v23, v16

    .line 66
    .line 67
    const-wide/32 v24, 0x20008

    .line 68
    .line 69
    .line 70
    and-long v24, v18, v24

    .line 71
    .line 72
    cmp-long v24, v24, v16

    .line 73
    .line 74
    const-wide/32 v25, 0x20010

    .line 75
    .line 76
    .line 77
    and-long v25, v18, v25

    .line 78
    .line 79
    cmp-long v25, v25, v16

    .line 80
    .line 81
    const-wide/32 v26, 0x20020

    .line 82
    .line 83
    .line 84
    and-long v26, v18, v26

    .line 85
    .line 86
    cmp-long v26, v26, v16

    .line 87
    .line 88
    const-wide/32 v27, 0x20040

    .line 89
    .line 90
    .line 91
    and-long v27, v18, v27

    .line 92
    .line 93
    cmp-long v27, v27, v16

    .line 94
    .line 95
    const-wide/32 v28, 0x20080

    .line 96
    .line 97
    .line 98
    and-long v28, v18, v28

    .line 99
    .line 100
    cmp-long v28, v28, v16

    .line 101
    .line 102
    const-wide/32 v29, 0x20100

    .line 103
    .line 104
    .line 105
    and-long v29, v18, v29

    .line 106
    .line 107
    cmp-long v29, v29, v16

    .line 108
    .line 109
    const-wide/32 v30, 0x20200

    .line 110
    .line 111
    .line 112
    and-long v30, v18, v30

    .line 113
    .line 114
    cmp-long v30, v30, v16

    .line 115
    .line 116
    const-wide/32 v31, 0x20400

    .line 117
    .line 118
    .line 119
    and-long v31, v18, v31

    .line 120
    .line 121
    cmp-long v31, v31, v16

    .line 122
    .line 123
    const-wide/32 v32, 0x20800

    .line 124
    .line 125
    .line 126
    and-long v32, v18, v32

    .line 127
    .line 128
    cmp-long v32, v32, v16

    .line 129
    .line 130
    const-wide/32 v33, 0x21000

    .line 131
    .line 132
    .line 133
    and-long v33, v18, v33

    .line 134
    .line 135
    cmp-long v33, v33, v16

    .line 136
    .line 137
    const-wide/32 v34, 0x22000

    .line 138
    .line 139
    .line 140
    and-long v34, v18, v34

    .line 141
    .line 142
    cmp-long v34, v34, v16

    .line 143
    .line 144
    const-wide/32 v35, 0x24000

    .line 145
    .line 146
    .line 147
    and-long v35, v18, v35

    .line 148
    .line 149
    cmp-long v35, v35, v16

    .line 150
    .line 151
    const-wide/32 v36, 0x20001

    .line 152
    .line 153
    .line 154
    and-long v36, v18, v36

    .line 155
    .line 156
    cmp-long v36, v36, v16

    .line 157
    .line 158
    if-eqz v36, :cond_0

    .line 159
    .line 160
    if-eqz v3, :cond_0

    .line 161
    .line 162
    invoke-virtual {v3}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 163
    .line 164
    .line 165
    move-result-object v37

    .line 166
    check-cast v37, [Ljava/lang/String;

    .line 167
    .line 168
    :cond_0
    const-wide/32 v37, 0x28000

    .line 169
    .line 170
    .line 171
    and-long v37, v18, v37

    .line 172
    .line 173
    cmp-long v37, v37, v16

    .line 174
    .line 175
    const-wide/32 v38, 0x30000

    .line 176
    .line 177
    .line 178
    and-long v18, v18, v38

    .line 179
    .line 180
    cmp-long v16, v18, v16

    .line 181
    .line 182
    move-object/from16 v17, v5

    .line 183
    .line 184
    if-eqz v22, :cond_1

    .line 185
    .line 186
    iget-object v5, v1, Lq8/ac;->u0:Lq8/O7;

    .line 187
    .line 188
    invoke-virtual {v5, v0}, Lq8/O7;->setPosition(I)V

    .line 189
    .line 190
    .line 191
    :cond_1
    if-eqz v36, :cond_2

    .line 192
    .line 193
    iget-object v0, v1, Lq8/ac;->u0:Lq8/O7;

    .line 194
    .line 195
    invoke-virtual {v0, v3}, Lq8/O7;->t0(Landroidx/lifecycle/H;)V

    .line 196
    .line 197
    .line 198
    :cond_2
    if-eqz v24, :cond_3

    .line 199
    .line 200
    iget-object v0, v1, Lq8/ac;->u0:Lq8/O7;

    .line 201
    .line 202
    invoke-virtual {v0, v7}, Lq8/O7;->r0(Ljava/lang/String;)V

    .line 203
    .line 204
    .line 205
    :cond_3
    if-eqz v25, :cond_4

    .line 206
    .line 207
    iget-object v0, v1, Lq8/ac;->u0:Lq8/O7;

    .line 208
    .line 209
    invoke-virtual {v0, v8}, Lq8/O7;->u0(Z)V

    .line 210
    .line 211
    .line 212
    :cond_4
    if-eqz v30, :cond_5

    .line 213
    .line 214
    iget-object v0, v1, Lq8/ac;->u0:Lq8/O7;

    .line 215
    .line 216
    invoke-virtual {v0, v13}, Lq8/O7;->setArtworkBGColor(Ljava/lang/String;)V

    .line 217
    .line 218
    .line 219
    :cond_5
    if-eqz v29, :cond_6

    .line 220
    .line 221
    iget-object v0, v1, Lq8/ac;->u0:Lq8/O7;

    .line 222
    .line 223
    invoke-virtual {v0, v12}, Lq8/O7;->w0(Ljava/lang/Integer;)V

    .line 224
    .line 225
    .line 226
    :cond_6
    if-eqz v31, :cond_7

    .line 227
    .line 228
    iget-object v0, v1, Lq8/ac;->u0:Lq8/O7;

    .line 229
    .line 230
    invoke-virtual {v0, v14}, Lq8/O7;->o0(Lcom/apple/android/music/i0;)V

    .line 231
    .line 232
    .line 233
    :cond_7
    if-eqz v28, :cond_8

    .line 234
    .line 235
    iget-object v0, v1, Lq8/ac;->u0:Lq8/O7;

    .line 236
    .line 237
    invoke-virtual {v0, v11}, Lq8/O7;->setCaption(Ljava/lang/String;)V

    .line 238
    .line 239
    .line 240
    :cond_8
    if-eqz v33, :cond_9

    .line 241
    .line 242
    iget-object v0, v1, Lq8/ac;->u0:Lq8/O7;

    .line 243
    .line 244
    invoke-virtual {v0, v4}, Lq8/O7;->q0(Ljava/lang/Integer;)V

    .line 245
    .line 246
    .line 247
    :cond_9
    if-eqz v35, :cond_a

    .line 248
    .line 249
    iget-object v0, v1, Lq8/ac;->u0:Lq8/O7;

    .line 250
    .line 251
    invoke-virtual {v0, v2}, Lq8/O7;->setTitle(Ljava/lang/String;)V

    .line 252
    .line 253
    .line 254
    :cond_a
    if-eqz v27, :cond_b

    .line 255
    .line 256
    iget-object v0, v1, Lq8/ac;->u0:Lq8/O7;

    .line 257
    .line 258
    invoke-virtual {v0, v10}, Lq8/O7;->A0(Ljava/lang/String;)V

    .line 259
    .line 260
    .line 261
    :cond_b
    if-eqz v37, :cond_c

    .line 262
    .line 263
    iget-object v0, v1, Lq8/ac;->u0:Lq8/O7;

    .line 264
    .line 265
    invoke-virtual {v0, v9}, Lq8/O7;->B0(Ljava/lang/Integer;)V

    .line 266
    .line 267
    .line 268
    :cond_c
    if-eqz v16, :cond_d

    .line 269
    .line 270
    iget-object v0, v1, Lq8/ac;->u0:Lq8/O7;

    .line 271
    .line 272
    invoke-virtual {v0, v6}, Lq8/O7;->x0(Ljava/lang/String;)V

    .line 273
    .line 274
    .line 275
    :cond_d
    if-eqz v32, :cond_e

    .line 276
    .line 277
    iget-object v0, v1, Lq8/ac;->u0:Lq8/O7;

    .line 278
    .line 279
    invoke-virtual {v0, v15}, Lq8/O7;->y0(Ljava/lang/Integer;)V

    .line 280
    .line 281
    .line 282
    :cond_e
    if-eqz v34, :cond_f

    .line 283
    .line 284
    iget-object v0, v1, Lq8/ac;->u0:Lq8/O7;

    .line 285
    .line 286
    move-object/from16 v2, v17

    .line 287
    .line 288
    invoke-virtual {v0, v2}, Lq8/O7;->s0(Ljava/lang/Integer;)V

    .line 289
    .line 290
    .line 291
    :cond_f
    if-eqz v23, :cond_10

    .line 292
    .line 293
    iget-object v0, v1, Lq8/ac;->u0:Lq8/O7;

    .line 294
    .line 295
    move/from16 v2, v21

    .line 296
    .line 297
    invoke-virtual {v0, v2}, Lq8/O7;->v0(Z)V

    .line 298
    .line 299
    .line 300
    :cond_10
    if-eqz v26, :cond_11

    .line 301
    .line 302
    iget-object v0, v1, Lq8/ac;->u0:Lq8/O7;

    .line 303
    .line 304
    move-object/from16 v2, v20

    .line 305
    .line 306
    invoke-virtual {v0, v2}, Lq8/O7;->p0(Ljava/util/List;)V

    .line 307
    .line 308
    .line 309
    :cond_11
    iget-object v0, v1, Lq8/ac;->u0:Lq8/O7;

    .line 310
    .line 311
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->m()V

    .line 312
    .line 313
    .line 314
    return-void

    .line 315
    :catchall_0
    move-exception v0

    .line 316
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 317
    throw v0
.end method

.method public final v()Z
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-wide v0, p0, Lq8/ac;->v0:J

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
    iget-object p0, p0, Lq8/ac;->u0:Lq8/O7;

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
    const-wide/32 v0, 0x20000

    .line 3
    .line 4
    .line 5
    :try_start_0
    iput-wide v0, p0, Lq8/ac;->v0:J

    .line 6
    .line 7
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 8
    iget-object v0, p0, Lq8/ac;->u0:Lq8/O7;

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
