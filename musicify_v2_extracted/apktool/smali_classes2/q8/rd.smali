.class public final Lq8/rd;
.super Lq8/qd;
.source "MusicApp"


# static fields
.field public static final i0:Landroidx/databinding/ViewDataBinding$f;


# instance fields
.field public final g0:Lq8/fd;

.field public h0:J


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
    sput-object v0, Lq8/rd;->i0:Landroidx/databinding/ViewDataBinding$f;

    .line 8
    .line 9
    const-string v1, "small_list_d_item"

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
    const v3, 0x7f0d073d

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
    .locals 5

    .line 1
    sget-object v0, Lq8/rd;->i0:Landroidx/databinding/ViewDataBinding$f;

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
    const/4 v1, 0x1

    .line 10
    invoke-direct {p0, p1, p2, v1}, Landroidx/databinding/ViewDataBinding;-><init>(Ljava/lang/Object;Landroid/view/View;I)V

    .line 11
    .line 12
    .line 13
    const-wide/16 v3, -0x1

    .line 14
    .line 15
    iput-wide v3, p0, Lq8/rd;->h0:J

    .line 16
    .line 17
    aget-object p1, v0, v1

    .line 18
    .line 19
    check-cast p1, Lq8/fd;

    .line 20
    .line 21
    iput-object p1, p0, Lq8/rd;->g0:Lq8/fd;

    .line 22
    .line 23
    if-eqz p1, :cond_0

    .line 24
    .line 25
    iput-object p0, p1, Landroidx/databinding/ViewDataBinding;->l:Landroidx/databinding/ViewDataBinding;

    .line 26
    .line 27
    :cond_0
    const/4 p1, 0x0

    .line 28
    aget-object p1, v0, p1

    .line 29
    .line 30
    check-cast p1, Landroid/widget/FrameLayout;

    .line 31
    .line 32
    invoke-virtual {p1, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 33
    .line 34
    .line 35
    const p1, 0x7f0a02dc

    .line 36
    .line 37
    .line 38
    invoke-virtual {p2, p1, p0}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    invoke-virtual {p0}, Lq8/rd;->x()V

    .line 42
    .line 43
    .line 44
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
    if-nez p2, :cond_1

    .line 7
    .line 8
    monitor-enter p0

    .line 9
    :try_start_0
    iget-wide p1, p0, Lq8/rd;->h0:J

    .line 10
    .line 11
    const-wide/16 v0, 0x1

    .line 12
    .line 13
    or-long/2addr p1, v0

    .line 14
    iput-wide p1, p0, Lq8/rd;->h0:J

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
    const/16 v1, 0xdb

    .line 3
    .line 4
    if-ne v1, p1, :cond_0

    .line 5
    .line 6
    check-cast p2, Ljava/lang/Boolean;

    .line 7
    .line 8
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    iput-boolean p1, p0, Lq8/qd;->b0:Z

    .line 13
    .line 14
    monitor-enter p0

    .line 15
    :try_start_0
    iget-wide p1, p0, Lq8/rd;->h0:J

    .line 16
    .line 17
    const-wide/16 v2, 0x2

    .line 18
    .line 19
    or-long/2addr p1, v2

    .line 20
    iput-wide p1, p0, Lq8/rd;->h0:J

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
    const/16 v1, 0xfe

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
    iput-boolean p1, p0, Lq8/qd;->e0:Z

    .line 44
    .line 45
    monitor-enter p0

    .line 46
    :try_start_2
    iget-wide p1, p0, Lq8/rd;->h0:J

    .line 47
    .line 48
    const-wide/16 v2, 0x4

    .line 49
    .line 50
    or-long/2addr p1, v2

    .line 51
    iput-wide p1, p0, Lq8/rd;->h0:J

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
    const/16 v1, 0xd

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
    iput-boolean p1, p0, Lq8/qd;->c0:Z

    .line 75
    .line 76
    monitor-enter p0

    .line 77
    :try_start_4
    iget-wide p1, p0, Lq8/rd;->h0:J

    .line 78
    .line 79
    const-wide/16 v2, 0x8

    .line 80
    .line 81
    or-long/2addr p1, v2

    .line 82
    iput-wide p1, p0, Lq8/rd;->h0:J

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
    const/16 v1, 0x150

    .line 96
    .line 97
    if-ne v1, p1, :cond_3

    .line 98
    .line 99
    check-cast p2, Ljava/lang/Integer;

    .line 100
    .line 101
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 102
    .line 103
    .line 104
    move-result p1

    .line 105
    iput p1, p0, Lq8/qd;->Z:I

    .line 106
    .line 107
    monitor-enter p0

    .line 108
    :try_start_6
    iget-wide p1, p0, Lq8/rd;->h0:J

    .line 109
    .line 110
    const-wide/16 v2, 0x10

    .line 111
    .line 112
    or-long/2addr p1, v2

    .line 113
    iput-wide p1, p0, Lq8/rd;->h0:J

    .line 114
    .line 115
    monitor-exit p0
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_3

    .line 116
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 117
    .line 118
    .line 119
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 120
    .line 121
    .line 122
    return v0

    .line 123
    :catchall_3
    move-exception p1

    .line 124
    :try_start_7
    monitor-exit p0
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_3

    .line 125
    throw p1

    .line 126
    :cond_3
    const/16 v1, 0x25

    .line 127
    .line 128
    if-ne v1, p1, :cond_4

    .line 129
    .line 130
    check-cast p2, Ljava/lang/Integer;

    .line 131
    .line 132
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 133
    .line 134
    .line 135
    return v0

    .line 136
    :cond_4
    const/16 v1, 0x5f

    .line 137
    .line 138
    if-ne v1, p1, :cond_5

    .line 139
    .line 140
    check-cast p2, Lcom/apple/android/music/common/R0;

    .line 141
    .line 142
    iput-object p2, p0, Lq8/qd;->Y:Lcom/apple/android/music/common/R0;

    .line 143
    .line 144
    monitor-enter p0

    .line 145
    :try_start_8
    iget-wide p1, p0, Lq8/rd;->h0:J

    .line 146
    .line 147
    const-wide/16 v2, 0x40

    .line 148
    .line 149
    or-long/2addr p1, v2

    .line 150
    iput-wide p1, p0, Lq8/rd;->h0:J

    .line 151
    .line 152
    monitor-exit p0
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_4

    .line 153
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 154
    .line 155
    .line 156
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 157
    .line 158
    .line 159
    return v0

    .line 160
    :catchall_4
    move-exception p1

    .line 161
    :try_start_9
    monitor-exit p0
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_4

    .line 162
    throw p1

    .line 163
    :cond_5
    const/16 v1, 0x2d

    .line 164
    .line 165
    if-ne v1, p1, :cond_6

    .line 166
    .line 167
    check-cast p2, Lq8/w0;

    .line 168
    .line 169
    iput-object p2, p0, Lq8/qd;->d0:Lq8/w0;

    .line 170
    .line 171
    monitor-enter p0

    .line 172
    :try_start_a
    iget-wide p1, p0, Lq8/rd;->h0:J

    .line 173
    .line 174
    const-wide/16 v2, 0x80

    .line 175
    .line 176
    or-long/2addr p1, v2

    .line 177
    iput-wide p1, p0, Lq8/rd;->h0:J

    .line 178
    .line 179
    monitor-exit p0
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_5

    .line 180
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 181
    .line 182
    .line 183
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 184
    .line 185
    .line 186
    return v0

    .line 187
    :catchall_5
    move-exception p1

    .line 188
    :try_start_b
    monitor-exit p0
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_5

    .line 189
    throw p1

    .line 190
    :cond_6
    const/16 v1, 0xe9

    .line 191
    .line 192
    if-ne v1, p1, :cond_7

    .line 193
    .line 194
    check-cast p2, Ljava/lang/Boolean;

    .line 195
    .line 196
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 197
    .line 198
    .line 199
    move-result p1

    .line 200
    iput-boolean p1, p0, Lq8/qd;->a0:Z

    .line 201
    .line 202
    monitor-enter p0

    .line 203
    :try_start_c
    iget-wide p1, p0, Lq8/rd;->h0:J

    .line 204
    .line 205
    const-wide/16 v2, 0x100

    .line 206
    .line 207
    or-long/2addr p1, v2

    .line 208
    iput-wide p1, p0, Lq8/rd;->h0:J

    .line 209
    .line 210
    monitor-exit p0
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_6

    .line 211
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 212
    .line 213
    .line 214
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 215
    .line 216
    .line 217
    return v0

    .line 218
    :catchall_6
    move-exception p1

    .line 219
    :try_start_d
    monitor-exit p0
    :try_end_d
    .catchall {:try_start_d .. :try_end_d} :catchall_6

    .line 220
    throw p1

    .line 221
    :cond_7
    const/4 v1, 0x0

    .line 222
    const/16 v2, 0x5c

    .line 223
    .line 224
    if-ne v2, p1, :cond_8

    .line 225
    .line 226
    check-cast p2, Lcom/apple/android/music/model/CollectionItemView;

    .line 227
    .line 228
    invoke-virtual {p0, v1, p2}, Landroidx/databinding/ViewDataBinding;->n0(ILandroidx/databinding/h;)V

    .line 229
    .line 230
    .line 231
    iput-object p2, p0, Lq8/qd;->X:Lcom/apple/android/music/model/CollectionItemView;

    .line 232
    .line 233
    monitor-enter p0

    .line 234
    :try_start_e
    iget-wide p1, p0, Lq8/rd;->h0:J

    .line 235
    .line 236
    const-wide/16 v3, 0x1

    .line 237
    .line 238
    or-long/2addr p1, v3

    .line 239
    iput-wide p1, p0, Lq8/rd;->h0:J

    .line 240
    .line 241
    monitor-exit p0
    :try_end_e
    .catchall {:try_start_e .. :try_end_e} :catchall_7

    .line 242
    invoke-virtual {p0, v2}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 243
    .line 244
    .line 245
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 246
    .line 247
    .line 248
    return v0

    .line 249
    :catchall_7
    move-exception p1

    .line 250
    :try_start_f
    monitor-exit p0
    :try_end_f
    .catchall {:try_start_f .. :try_end_f} :catchall_7

    .line 251
    throw p1

    .line 252
    :cond_8
    const/16 v2, 0xce

    .line 253
    .line 254
    if-ne v2, p1, :cond_9

    .line 255
    .line 256
    check-cast p2, Ljava/lang/Boolean;

    .line 257
    .line 258
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 259
    .line 260
    .line 261
    move-result p1

    .line 262
    iput-boolean p1, p0, Lq8/qd;->f0:Z

    .line 263
    .line 264
    monitor-enter p0

    .line 265
    :try_start_10
    iget-wide p1, p0, Lq8/rd;->h0:J

    .line 266
    .line 267
    const-wide/16 v3, 0x200

    .line 268
    .line 269
    or-long/2addr p1, v3

    .line 270
    iput-wide p1, p0, Lq8/rd;->h0:J

    .line 271
    .line 272
    monitor-exit p0
    :try_end_10
    .catchall {:try_start_10 .. :try_end_10} :catchall_8

    .line 273
    invoke-virtual {p0, v2}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 274
    .line 275
    .line 276
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 277
    .line 278
    .line 279
    return v0

    .line 280
    :catchall_8
    move-exception p1

    .line 281
    :try_start_11
    monitor-exit p0
    :try_end_11
    .catchall {:try_start_11 .. :try_end_11} :catchall_8

    .line 282
    throw p1

    .line 283
    :cond_9
    return v1
.end method

.method public final l()V
    .locals 25

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v2, v1, Lq8/rd;->h0:J

    .line 5
    .line 6
    const-wide/16 v4, 0x0

    .line 7
    .line 8
    iput-wide v4, v1, Lq8/rd;->h0:J

    .line 9
    .line 10
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    iget-boolean v0, v1, Lq8/qd;->b0:Z

    .line 12
    .line 13
    iget-boolean v6, v1, Lq8/qd;->e0:Z

    .line 14
    .line 15
    iget-boolean v7, v1, Lq8/qd;->c0:Z

    .line 16
    .line 17
    iget v8, v1, Lq8/qd;->Z:I

    .line 18
    .line 19
    iget-object v9, v1, Lq8/qd;->Y:Lcom/apple/android/music/common/R0;

    .line 20
    .line 21
    iget-object v10, v1, Lq8/qd;->d0:Lq8/w0;

    .line 22
    .line 23
    iget-boolean v11, v1, Lq8/qd;->a0:Z

    .line 24
    .line 25
    iget-object v12, v1, Lq8/qd;->X:Lcom/apple/android/music/model/CollectionItemView;

    .line 26
    .line 27
    iget-boolean v13, v1, Lq8/qd;->f0:Z

    .line 28
    .line 29
    const-wide/16 v14, 0x402

    .line 30
    .line 31
    and-long/2addr v14, v2

    .line 32
    cmp-long v14, v14, v4

    .line 33
    .line 34
    const-wide/16 v15, 0x404

    .line 35
    .line 36
    and-long/2addr v15, v2

    .line 37
    cmp-long v15, v15, v4

    .line 38
    .line 39
    const-wide/16 v16, 0x408

    .line 40
    .line 41
    and-long v16, v2, v16

    .line 42
    .line 43
    cmp-long v16, v16, v4

    .line 44
    .line 45
    const-wide/16 v17, 0x410

    .line 46
    .line 47
    and-long v17, v2, v17

    .line 48
    .line 49
    cmp-long v17, v17, v4

    .line 50
    .line 51
    const-wide/16 v18, 0x440

    .line 52
    .line 53
    and-long v18, v2, v18

    .line 54
    .line 55
    cmp-long v18, v18, v4

    .line 56
    .line 57
    const-wide/16 v19, 0x480

    .line 58
    .line 59
    and-long v19, v2, v19

    .line 60
    .line 61
    cmp-long v19, v19, v4

    .line 62
    .line 63
    const-wide/16 v20, 0x500

    .line 64
    .line 65
    and-long v20, v2, v20

    .line 66
    .line 67
    cmp-long v20, v20, v4

    .line 68
    .line 69
    const-wide/16 v21, 0x401

    .line 70
    .line 71
    and-long v21, v2, v21

    .line 72
    .line 73
    cmp-long v21, v21, v4

    .line 74
    .line 75
    const-wide/16 v22, 0x600

    .line 76
    .line 77
    and-long v22, v2, v22

    .line 78
    .line 79
    cmp-long v22, v22, v4

    .line 80
    .line 81
    move-wide/from16 v23, v4

    .line 82
    .line 83
    if-eqz v16, :cond_0

    .line 84
    .line 85
    iget-object v4, v1, Lq8/rd;->g0:Lq8/fd;

    .line 86
    .line 87
    invoke-virtual {v4, v7}, Lq8/fd;->o0(Z)V

    .line 88
    .line 89
    .line 90
    :cond_0
    const-wide/16 v4, 0x400

    .line 91
    .line 92
    and-long/2addr v2, v4

    .line 93
    cmp-long v2, v2, v23

    .line 94
    .line 95
    if-eqz v2, :cond_1

    .line 96
    .line 97
    iget-object v2, v1, Lq8/rd;->g0:Lq8/fd;

    .line 98
    .line 99
    iget-object v3, v1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 100
    .line 101
    const v4, 0x7f060032

    .line 102
    .line 103
    .line 104
    invoke-static {v3, v4}, Landroidx/databinding/ViewDataBinding;->p(Landroid/view/View;I)I

    .line 105
    .line 106
    .line 107
    move-result v3

    .line 108
    invoke-virtual {v2, v3}, Lq8/fd;->p0(I)V

    .line 109
    .line 110
    .line 111
    iget-object v2, v1, Lq8/rd;->g0:Lq8/fd;

    .line 112
    .line 113
    iget-object v3, v1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 114
    .line 115
    invoke-virtual {v3}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 116
    .line 117
    .line 118
    move-result-object v3

    .line 119
    const v4, 0x7f0703c3

    .line 120
    .line 121
    .line 122
    invoke-virtual {v3, v4}, Landroid/content/res/Resources;->getDimension(I)F

    .line 123
    .line 124
    .line 125
    move-result v3

    .line 126
    invoke-virtual {v2, v3}, Lq8/fd;->t0(F)V

    .line 127
    .line 128
    .line 129
    :cond_1
    if-eqz v19, :cond_2

    .line 130
    .line 131
    iget-object v2, v1, Lq8/rd;->g0:Lq8/fd;

    .line 132
    .line 133
    invoke-virtual {v2, v10}, Lq8/fd;->q0(Lq8/w0;)V

    .line 134
    .line 135
    .line 136
    :cond_2
    if-eqz v21, :cond_3

    .line 137
    .line 138
    iget-object v2, v1, Lq8/rd;->g0:Lq8/fd;

    .line 139
    .line 140
    invoke-virtual {v2, v12}, Lq8/fd;->r0(Lcom/apple/android/music/model/CollectionItemView;)V

    .line 141
    .line 142
    .line 143
    :cond_3
    if-eqz v18, :cond_4

    .line 144
    .line 145
    iget-object v2, v1, Lq8/rd;->g0:Lq8/fd;

    .line 146
    .line 147
    invoke-virtual {v2, v9}, Lq8/fd;->s0(Lcom/apple/android/music/common/R0;)V

    .line 148
    .line 149
    .line 150
    :cond_4
    if-eqz v14, :cond_5

    .line 151
    .line 152
    iget-object v2, v1, Lq8/rd;->g0:Lq8/fd;

    .line 153
    .line 154
    invoke-virtual {v2, v0}, Lq8/fd;->v0(Z)V

    .line 155
    .line 156
    .line 157
    :cond_5
    if-eqz v20, :cond_6

    .line 158
    .line 159
    iget-object v0, v1, Lq8/rd;->g0:Lq8/fd;

    .line 160
    .line 161
    invoke-virtual {v0, v11}, Lq8/fd;->w0(Z)V

    .line 162
    .line 163
    .line 164
    :cond_6
    if-eqz v22, :cond_7

    .line 165
    .line 166
    iget-object v0, v1, Lq8/rd;->g0:Lq8/fd;

    .line 167
    .line 168
    invoke-virtual {v0, v13}, Lq8/fd;->u0(Z)V

    .line 169
    .line 170
    .line 171
    :cond_7
    if-eqz v15, :cond_8

    .line 172
    .line 173
    iget-object v0, v1, Lq8/rd;->g0:Lq8/fd;

    .line 174
    .line 175
    invoke-virtual {v0, v6}, Lq8/fd;->x0(Z)V

    .line 176
    .line 177
    .line 178
    :cond_8
    if-eqz v17, :cond_9

    .line 179
    .line 180
    iget-object v0, v1, Lq8/rd;->g0:Lq8/fd;

    .line 181
    .line 182
    invoke-virtual {v0, v8}, Lq8/fd;->setPosition(I)V

    .line 183
    .line 184
    .line 185
    :cond_9
    iget-object v0, v1, Lq8/rd;->g0:Lq8/fd;

    .line 186
    .line 187
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->m()V

    .line 188
    .line 189
    .line 190
    return-void

    .line 191
    :catchall_0
    move-exception v0

    .line 192
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 193
    throw v0
.end method

.method public final v()Z
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-wide v0, p0, Lq8/rd;->h0:J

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
    iget-object p0, p0, Lq8/rd;->g0:Lq8/fd;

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
    const-wide/16 v0, 0x400

    .line 3
    .line 4
    :try_start_0
    iput-wide v0, p0, Lq8/rd;->h0:J

    .line 5
    .line 6
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 7
    iget-object v0, p0, Lq8/rd;->g0:Lq8/fd;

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
