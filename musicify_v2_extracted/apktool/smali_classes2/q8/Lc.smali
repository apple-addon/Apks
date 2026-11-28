.class public final Lq8/Lc;
.super Lq8/Kc;
.source "MusicApp"


# static fields
.field public static final t0:Landroid/util/SparseIntArray;


# instance fields
.field public s0:J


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
    sput-object v0, Lq8/Lc;->t0:Landroid/util/SparseIntArray;

    .line 7
    .line 8
    const v1, 0x7f0a03b0

    .line 9
    .line 10
    .line 11
    const/16 v2, 0xa

    .line 12
    .line 13
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 14
    .line 15
    .line 16
    const v1, 0x7f0a09dc

    .line 17
    .line 18
    .line 19
    const/16 v2, 0xb

    .line 20
    .line 21
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 22
    .line 23
    .line 24
    const v1, 0x7f0a09e2

    .line 25
    .line 26
    .line 27
    const/16 v2, 0xc

    .line 28
    .line 29
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 30
    .line 31
    .line 32
    const v1, 0x7f0a0a44

    .line 33
    .line 34
    .line 35
    const/16 v2, 0xd

    .line 36
    .line 37
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 38
    .line 39
    .line 40
    const v1, 0x7f0a0355

    .line 41
    .line 42
    .line 43
    const/16 v2, 0xe

    .line 44
    .line 45
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 46
    .line 47
    .line 48
    const v1, 0x7f0a0160

    .line 49
    .line 50
    .line 51
    const/16 v2, 0xf

    .line 52
    .line 53
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 54
    .line 55
    .line 56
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
    const/16 v1, 0x1cc

    .line 3
    .line 4
    if-ne v1, p1, :cond_0

    .line 5
    .line 6
    check-cast p2, Ljava/lang/String;

    .line 7
    .line 8
    iput-object p2, p0, Lq8/Kc;->n0:Ljava/lang/String;

    .line 9
    .line 10
    monitor-enter p0

    .line 11
    :try_start_0
    iget-wide p1, p0, Lq8/Lc;->s0:J

    .line 12
    .line 13
    const-wide/16 v2, 0x1

    .line 14
    .line 15
    or-long/2addr p1, v2

    .line 16
    iput-wide p1, p0, Lq8/Lc;->s0:J

    .line 17
    .line 18
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 19
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 23
    .line 24
    .line 25
    return v0

    .line 26
    :catchall_0
    move-exception p1

    .line 27
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 28
    throw p1

    .line 29
    :cond_0
    const/16 v1, 0x44

    .line 30
    .line 31
    if-ne v1, p1, :cond_1

    .line 32
    .line 33
    check-cast p2, Ljava/lang/String;

    .line 34
    .line 35
    iput-object p2, p0, Lq8/Kc;->i0:Ljava/lang/String;

    .line 36
    .line 37
    monitor-enter p0

    .line 38
    :try_start_2
    iget-wide p1, p0, Lq8/Lc;->s0:J

    .line 39
    .line 40
    const-wide/16 v2, 0x2

    .line 41
    .line 42
    or-long/2addr p1, v2

    .line 43
    iput-wide p1, p0, Lq8/Lc;->s0:J

    .line 44
    .line 45
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 46
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 47
    .line 48
    .line 49
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 50
    .line 51
    .line 52
    return v0

    .line 53
    :catchall_1
    move-exception p1

    .line 54
    :try_start_3
    monitor-exit p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 55
    throw p1

    .line 56
    :cond_1
    const/16 v1, 0xa5

    .line 57
    .line 58
    if-ne v1, p1, :cond_2

    .line 59
    .line 60
    check-cast p2, Ljava/lang/String;

    .line 61
    .line 62
    iput-object p2, p0, Lq8/Kc;->p0:Ljava/lang/String;

    .line 63
    .line 64
    monitor-enter p0

    .line 65
    :try_start_4
    iget-wide p1, p0, Lq8/Lc;->s0:J

    .line 66
    .line 67
    const-wide/16 v2, 0x4

    .line 68
    .line 69
    or-long/2addr p1, v2

    .line 70
    iput-wide p1, p0, Lq8/Lc;->s0:J

    .line 71
    .line 72
    monitor-exit p0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 73
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 74
    .line 75
    .line 76
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 77
    .line 78
    .line 79
    return v0

    .line 80
    :catchall_2
    move-exception p1

    .line 81
    :try_start_5
    monitor-exit p0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    .line 82
    throw p1

    .line 83
    :cond_2
    const/16 v1, 0x1a8

    .line 84
    .line 85
    if-ne v1, p1, :cond_3

    .line 86
    .line 87
    check-cast p2, Ljava/lang/String;

    .line 88
    .line 89
    iput-object p2, p0, Lq8/Kc;->k0:Ljava/lang/String;

    .line 90
    .line 91
    monitor-enter p0

    .line 92
    :try_start_6
    iget-wide p1, p0, Lq8/Lc;->s0:J

    .line 93
    .line 94
    const-wide/16 v2, 0x8

    .line 95
    .line 96
    or-long/2addr p1, v2

    .line 97
    iput-wide p1, p0, Lq8/Lc;->s0:J

    .line 98
    .line 99
    monitor-exit p0
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_3

    .line 100
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 101
    .line 102
    .line 103
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 104
    .line 105
    .line 106
    return v0

    .line 107
    :catchall_3
    move-exception p1

    .line 108
    :try_start_7
    monitor-exit p0
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_3

    .line 109
    throw p1

    .line 110
    :cond_3
    const/16 v1, 0xa6

    .line 111
    .line 112
    if-ne v1, p1, :cond_4

    .line 113
    .line 114
    check-cast p2, Ljava/lang/String;

    .line 115
    .line 116
    iput-object p2, p0, Lq8/Kc;->o0:Ljava/lang/String;

    .line 117
    .line 118
    monitor-enter p0

    .line 119
    :try_start_8
    iget-wide p1, p0, Lq8/Lc;->s0:J

    .line 120
    .line 121
    const-wide/16 v2, 0x10

    .line 122
    .line 123
    or-long/2addr p1, v2

    .line 124
    iput-wide p1, p0, Lq8/Lc;->s0:J

    .line 125
    .line 126
    monitor-exit p0
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_4

    .line 127
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 128
    .line 129
    .line 130
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 131
    .line 132
    .line 133
    return v0

    .line 134
    :catchall_4
    move-exception p1

    .line 135
    :try_start_9
    monitor-exit p0
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_4

    .line 136
    throw p1

    .line 137
    :cond_4
    const/16 v1, 0x1b1

    .line 138
    .line 139
    if-ne v1, p1, :cond_5

    .line 140
    .line 141
    check-cast p2, Ljava/lang/String;

    .line 142
    .line 143
    iput-object p2, p0, Lq8/Kc;->r0:Ljava/lang/String;

    .line 144
    .line 145
    monitor-enter p0

    .line 146
    :try_start_a
    iget-wide p1, p0, Lq8/Lc;->s0:J

    .line 147
    .line 148
    const-wide/16 v2, 0x20

    .line 149
    .line 150
    or-long/2addr p1, v2

    .line 151
    iput-wide p1, p0, Lq8/Lc;->s0:J

    .line 152
    .line 153
    monitor-exit p0
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_5

    .line 154
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 155
    .line 156
    .line 157
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 158
    .line 159
    .line 160
    return v0

    .line 161
    :catchall_5
    move-exception p1

    .line 162
    :try_start_b
    monitor-exit p0
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_5

    .line 163
    throw p1

    .line 164
    :cond_5
    const/16 v1, 0xa3

    .line 165
    .line 166
    if-ne v1, p1, :cond_6

    .line 167
    .line 168
    check-cast p2, Ljava/lang/String;

    .line 169
    .line 170
    iput-object p2, p0, Lq8/Kc;->m0:Ljava/lang/String;

    .line 171
    .line 172
    monitor-enter p0

    .line 173
    :try_start_c
    iget-wide p1, p0, Lq8/Lc;->s0:J

    .line 174
    .line 175
    const-wide/16 v2, 0x40

    .line 176
    .line 177
    or-long/2addr p1, v2

    .line 178
    iput-wide p1, p0, Lq8/Lc;->s0:J

    .line 179
    .line 180
    monitor-exit p0
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_6

    .line 181
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 182
    .line 183
    .line 184
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 185
    .line 186
    .line 187
    return v0

    .line 188
    :catchall_6
    move-exception p1

    .line 189
    :try_start_d
    monitor-exit p0
    :try_end_d
    .catchall {:try_start_d .. :try_end_d} :catchall_6

    .line 190
    throw p1

    .line 191
    :cond_6
    const/16 v1, 0x1b2

    .line 192
    .line 193
    if-ne v1, p1, :cond_7

    .line 194
    .line 195
    check-cast p2, Ljava/lang/String;

    .line 196
    .line 197
    iput-object p2, p0, Lq8/Kc;->q0:Ljava/lang/String;

    .line 198
    .line 199
    monitor-enter p0

    .line 200
    :try_start_e
    iget-wide p1, p0, Lq8/Lc;->s0:J

    .line 201
    .line 202
    const-wide/16 v2, 0x80

    .line 203
    .line 204
    or-long/2addr p1, v2

    .line 205
    iput-wide p1, p0, Lq8/Lc;->s0:J

    .line 206
    .line 207
    monitor-exit p0
    :try_end_e
    .catchall {:try_start_e .. :try_end_e} :catchall_7

    .line 208
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 209
    .line 210
    .line 211
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 212
    .line 213
    .line 214
    return v0

    .line 215
    :catchall_7
    move-exception p1

    .line 216
    :try_start_f
    monitor-exit p0
    :try_end_f
    .catchall {:try_start_f .. :try_end_f} :catchall_7

    .line 217
    throw p1

    .line 218
    :cond_7
    const/16 v1, 0x1b9

    .line 219
    .line 220
    if-ne v1, p1, :cond_8

    .line 221
    .line 222
    check-cast p2, Ljava/lang/String;

    .line 223
    .line 224
    iput-object p2, p0, Lq8/Kc;->j0:Ljava/lang/String;

    .line 225
    .line 226
    monitor-enter p0

    .line 227
    :try_start_10
    iget-wide p1, p0, Lq8/Lc;->s0:J

    .line 228
    .line 229
    const-wide/16 v2, 0x100

    .line 230
    .line 231
    or-long/2addr p1, v2

    .line 232
    iput-wide p1, p0, Lq8/Lc;->s0:J

    .line 233
    .line 234
    monitor-exit p0
    :try_end_10
    .catchall {:try_start_10 .. :try_end_10} :catchall_8

    .line 235
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 236
    .line 237
    .line 238
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 239
    .line 240
    .line 241
    return v0

    .line 242
    :catchall_8
    move-exception p1

    .line 243
    :try_start_11
    monitor-exit p0
    :try_end_11
    .catchall {:try_start_11 .. :try_end_11} :catchall_8

    .line 244
    throw p1

    .line 245
    :cond_8
    const/16 v1, 0xa4

    .line 246
    .line 247
    if-ne v1, p1, :cond_9

    .line 248
    .line 249
    check-cast p2, Ljava/lang/String;

    .line 250
    .line 251
    iput-object p2, p0, Lq8/Kc;->l0:Ljava/lang/String;

    .line 252
    .line 253
    monitor-enter p0

    .line 254
    :try_start_12
    iget-wide p1, p0, Lq8/Lc;->s0:J

    .line 255
    .line 256
    const-wide/16 v2, 0x200

    .line 257
    .line 258
    or-long/2addr p1, v2

    .line 259
    iput-wide p1, p0, Lq8/Lc;->s0:J

    .line 260
    .line 261
    monitor-exit p0
    :try_end_12
    .catchall {:try_start_12 .. :try_end_12} :catchall_9

    .line 262
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 263
    .line 264
    .line 265
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 266
    .line 267
    .line 268
    return v0

    .line 269
    :catchall_9
    move-exception p1

    .line 270
    :try_start_13
    monitor-exit p0
    :try_end_13
    .catchall {:try_start_13 .. :try_end_13} :catchall_9

    .line 271
    throw p1

    .line 272
    :cond_9
    const/4 p0, 0x0

    .line 273
    return p0
.end method

.method public final l()V
    .locals 56

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v2, v1, Lq8/Lc;->s0:J

    .line 5
    .line 6
    const-wide/16 v4, 0x0

    .line 7
    .line 8
    iput-wide v4, v1, Lq8/Lc;->s0:J

    .line 9
    .line 10
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    iget-object v0, v1, Lq8/Kc;->n0:Ljava/lang/String;

    .line 12
    .line 13
    iget-object v6, v1, Lq8/Kc;->i0:Ljava/lang/String;

    .line 14
    .line 15
    iget-object v7, v1, Lq8/Kc;->p0:Ljava/lang/String;

    .line 16
    .line 17
    iget-object v8, v1, Lq8/Kc;->k0:Ljava/lang/String;

    .line 18
    .line 19
    iget-object v9, v1, Lq8/Kc;->o0:Ljava/lang/String;

    .line 20
    .line 21
    iget-object v10, v1, Lq8/Kc;->r0:Ljava/lang/String;

    .line 22
    .line 23
    iget-object v11, v1, Lq8/Kc;->m0:Ljava/lang/String;

    .line 24
    .line 25
    iget-object v14, v1, Lq8/Kc;->q0:Ljava/lang/String;

    .line 26
    .line 27
    iget-object v12, v1, Lq8/Kc;->j0:Ljava/lang/String;

    .line 28
    .line 29
    iget-object v13, v1, Lq8/Kc;->l0:Ljava/lang/String;

    .line 30
    .line 31
    const-wide/16 v26, 0x401

    .line 32
    .line 33
    and-long v15, v2, v26

    .line 34
    .line 35
    cmp-long v15, v15, v4

    .line 36
    .line 37
    const/16 v16, 0x8

    .line 38
    .line 39
    move-wide/from16 v28, v4

    .line 40
    .line 41
    if-eqz v15, :cond_2

    .line 42
    .line 43
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 44
    .line 45
    .line 46
    move-result v0

    .line 47
    if-eqz v15, :cond_1

    .line 48
    .line 49
    if-eqz v0, :cond_0

    .line 50
    .line 51
    const-wide/32 v17, 0x10000

    .line 52
    .line 53
    .line 54
    :goto_0
    or-long v2, v2, v17

    .line 55
    .line 56
    goto :goto_1

    .line 57
    :cond_0
    const-wide/32 v17, 0x8000

    .line 58
    .line 59
    .line 60
    goto :goto_0

    .line 61
    :cond_1
    :goto_1
    if-eqz v0, :cond_2

    .line 62
    .line 63
    move/from16 v0, v16

    .line 64
    .line 65
    goto :goto_2

    .line 66
    :cond_2
    const/4 v0, 0x0

    .line 67
    :goto_2
    const-wide/16 v30, 0x404

    .line 68
    .line 69
    and-long v17, v2, v30

    .line 70
    .line 71
    cmp-long v5, v17, v28

    .line 72
    .line 73
    const-wide/32 v17, 0x2000000

    .line 74
    .line 75
    .line 76
    const-wide/32 v19, 0x4000000

    .line 77
    .line 78
    .line 79
    if-eqz v5, :cond_6

    .line 80
    .line 81
    invoke-static {v7}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 82
    .line 83
    .line 84
    move-result v15

    .line 85
    if-eqz v5, :cond_4

    .line 86
    .line 87
    if-eqz v15, :cond_3

    .line 88
    .line 89
    or-long v2, v2, v19

    .line 90
    .line 91
    goto :goto_3

    .line 92
    :cond_3
    or-long v2, v2, v17

    .line 93
    .line 94
    :cond_4
    :goto_3
    if-eqz v15, :cond_5

    .line 95
    .line 96
    move/from16 v5, v16

    .line 97
    .line 98
    goto :goto_4

    .line 99
    :cond_5
    const/4 v5, 0x0

    .line 100
    goto :goto_4

    .line 101
    :cond_6
    const/4 v5, 0x0

    .line 102
    const/4 v15, 0x0

    .line 103
    :goto_4
    const-wide/16 v32, 0x408

    .line 104
    .line 105
    and-long v21, v2, v32

    .line 106
    .line 107
    cmp-long v21, v21, v28

    .line 108
    .line 109
    if-eqz v21, :cond_a

    .line 110
    .line 111
    invoke-static {v8}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 112
    .line 113
    .line 114
    move-result v22

    .line 115
    if-eqz v21, :cond_8

    .line 116
    .line 117
    if-eqz v22, :cond_7

    .line 118
    .line 119
    const-wide/32 v23, 0x10000000

    .line 120
    .line 121
    .line 122
    :goto_5
    or-long v2, v2, v23

    .line 123
    .line 124
    goto :goto_6

    .line 125
    :cond_7
    const-wide/32 v23, 0x8000000

    .line 126
    .line 127
    .line 128
    goto :goto_5

    .line 129
    :cond_8
    :goto_6
    if-eqz v22, :cond_9

    .line 130
    .line 131
    move/from16 v21, v16

    .line 132
    .line 133
    goto :goto_7

    .line 134
    :cond_9
    const/16 v21, 0x0

    .line 135
    .line 136
    :goto_7
    move/from16 v34, v21

    .line 137
    .line 138
    goto :goto_8

    .line 139
    :cond_a
    const/16 v34, 0x0

    .line 140
    .line 141
    :goto_8
    const-wide/16 v35, 0x494

    .line 142
    .line 143
    and-long v21, v2, v35

    .line 144
    .line 145
    cmp-long v21, v21, v28

    .line 146
    .line 147
    const-wide/16 v22, 0x1000

    .line 148
    .line 149
    const-wide/16 v37, 0x410

    .line 150
    .line 151
    if-eqz v21, :cond_11

    .line 152
    .line 153
    invoke-static {v9}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 154
    .line 155
    .line 156
    move-result v24

    .line 157
    if-eqz v21, :cond_c

    .line 158
    .line 159
    if-eqz v24, :cond_b

    .line 160
    .line 161
    or-long v2, v2, v22

    .line 162
    .line 163
    goto :goto_9

    .line 164
    :cond_b
    const-wide/16 v39, 0x800

    .line 165
    .line 166
    or-long v2, v2, v39

    .line 167
    .line 168
    :cond_c
    :goto_9
    and-long v39, v2, v37

    .line 169
    .line 170
    cmp-long v21, v39, v28

    .line 171
    .line 172
    if-eqz v21, :cond_e

    .line 173
    .line 174
    if-eqz v24, :cond_d

    .line 175
    .line 176
    const-wide/32 v39, 0x400000

    .line 177
    .line 178
    .line 179
    :goto_a
    or-long v2, v2, v39

    .line 180
    .line 181
    goto :goto_b

    .line 182
    :cond_d
    const-wide/32 v39, 0x200000

    .line 183
    .line 184
    .line 185
    goto :goto_a

    .line 186
    :cond_e
    :goto_b
    and-long v39, v2, v37

    .line 187
    .line 188
    cmp-long v21, v39, v28

    .line 189
    .line 190
    if-eqz v21, :cond_10

    .line 191
    .line 192
    if-eqz v24, :cond_f

    .line 193
    .line 194
    move/from16 v21, v16

    .line 195
    .line 196
    goto :goto_c

    .line 197
    :cond_f
    const/16 v21, 0x0

    .line 198
    .line 199
    :goto_c
    move/from16 v41, v21

    .line 200
    .line 201
    goto :goto_e

    .line 202
    :cond_10
    :goto_d
    const/16 v41, 0x0

    .line 203
    .line 204
    goto :goto_e

    .line 205
    :cond_11
    const/16 v24, 0x0

    .line 206
    .line 207
    goto :goto_d

    .line 208
    :goto_e
    const-wide/16 v39, 0x420

    .line 209
    .line 210
    and-long v42, v2, v39

    .line 211
    .line 212
    cmp-long v21, v42, v28

    .line 213
    .line 214
    const/16 v25, 0x1

    .line 215
    .line 216
    const/4 v4, -0x1

    .line 217
    move-wide/from16 v43, v2

    .line 218
    .line 219
    if-eqz v21, :cond_15

    .line 220
    .line 221
    invoke-static {v10}, Lcom/apple/android/music/utils/F;->o(Ljava/lang/String;)I

    .line 222
    .line 223
    .line 224
    move-result v2

    .line 225
    if-eq v2, v4, :cond_12

    .line 226
    .line 227
    move/from16 v2, v25

    .line 228
    .line 229
    goto :goto_f

    .line 230
    :cond_12
    const/4 v2, 0x0

    .line 231
    :goto_f
    if-eqz v21, :cond_13

    .line 232
    .line 233
    if-eqz v2, :cond_14

    .line 234
    .line 235
    const-wide/32 v45, 0x100000

    .line 236
    .line 237
    .line 238
    :goto_10
    or-long v43, v43, v45

    .line 239
    .line 240
    :cond_13
    move/from16 v21, v2

    .line 241
    .line 242
    move-wide/from16 v2, v43

    .line 243
    .line 244
    goto :goto_11

    .line 245
    :cond_14
    const-wide/32 v45, 0x80000

    .line 246
    .line 247
    .line 248
    goto :goto_10

    .line 249
    :cond_15
    const/16 v21, 0x0

    .line 250
    .line 251
    :goto_11
    const-wide/16 v43, 0x440

    .line 252
    .line 253
    and-long v45, v2, v43

    .line 254
    .line 255
    cmp-long v45, v45, v28

    .line 256
    .line 257
    if-eqz v45, :cond_18

    .line 258
    .line 259
    invoke-static {v11}, Lcom/apple/android/music/utils/F;->o(Ljava/lang/String;)I

    .line 260
    .line 261
    .line 262
    move-result v11

    .line 263
    if-eq v11, v4, :cond_16

    .line 264
    .line 265
    goto :goto_12

    .line 266
    :cond_16
    const/16 v25, 0x0

    .line 267
    .line 268
    :goto_12
    if-eqz v45, :cond_19

    .line 269
    .line 270
    if-eqz v25, :cond_17

    .line 271
    .line 272
    const-wide/32 v45, 0x1000000

    .line 273
    .line 274
    .line 275
    :goto_13
    or-long v2, v2, v45

    .line 276
    .line 277
    goto :goto_14

    .line 278
    :cond_17
    const-wide/32 v45, 0x800000

    .line 279
    .line 280
    .line 281
    goto :goto_13

    .line 282
    :cond_18
    const/4 v11, 0x0

    .line 283
    const/16 v25, 0x0

    .line 284
    .line 285
    :cond_19
    :goto_14
    const-wide/16 v45, 0x480

    .line 286
    .line 287
    and-long v47, v2, v45

    .line 288
    .line 289
    cmp-long v4, v47, v28

    .line 290
    .line 291
    const-wide/16 v47, 0x2000

    .line 292
    .line 293
    const-wide/16 v49, 0x4000

    .line 294
    .line 295
    if-eqz v4, :cond_1d

    .line 296
    .line 297
    invoke-static {v14}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 298
    .line 299
    .line 300
    move-result v51

    .line 301
    if-eqz v4, :cond_1b

    .line 302
    .line 303
    if-eqz v51, :cond_1a

    .line 304
    .line 305
    or-long v2, v2, v49

    .line 306
    .line 307
    goto :goto_15

    .line 308
    :cond_1a
    or-long v2, v2, v47

    .line 309
    .line 310
    :cond_1b
    :goto_15
    if-eqz v51, :cond_1c

    .line 311
    .line 312
    move/from16 v4, v16

    .line 313
    .line 314
    goto :goto_16

    .line 315
    :cond_1c
    const/4 v4, 0x0

    .line 316
    goto :goto_16

    .line 317
    :cond_1d
    const/4 v4, 0x0

    .line 318
    const/16 v51, 0x0

    .line 319
    .line 320
    :goto_16
    and-long v52, v2, v39

    .line 321
    .line 322
    cmp-long v52, v52, v28

    .line 323
    .line 324
    move-wide/from16 v53, v2

    .line 325
    .line 326
    const v2, 0x7f06002e

    .line 327
    .line 328
    .line 329
    if-eqz v52, :cond_1f

    .line 330
    .line 331
    if-eqz v21, :cond_1e

    .line 332
    .line 333
    move-object v2, v10

    .line 334
    goto :goto_17

    .line 335
    :cond_1e
    iget-object v3, v1, Lq8/Kc;->f0:Lcom/apple/android/music/common/CustomImageView;

    .line 336
    .line 337
    invoke-static {v3, v2}, Landroidx/databinding/ViewDataBinding;->p(Landroid/view/View;I)I

    .line 338
    .line 339
    .line 340
    move-result v3

    .line 341
    int-to-long v2, v3

    .line 342
    invoke-static {v2, v3}, Lcom/apple/android/music/utils/F;->j(J)Ljava/lang/String;

    .line 343
    .line 344
    .line 345
    move-result-object v2

    .line 346
    goto :goto_17

    .line 347
    :cond_1f
    const/4 v2, 0x0

    .line 348
    :goto_17
    and-long v21, v53, v22

    .line 349
    .line 350
    cmp-long v3, v21, v28

    .line 351
    .line 352
    if-eqz v3, :cond_21

    .line 353
    .line 354
    invoke-static {v7}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 355
    .line 356
    .line 357
    move-result v15

    .line 358
    and-long v21, v53, v30

    .line 359
    .line 360
    cmp-long v3, v21, v28

    .line 361
    .line 362
    if-eqz v3, :cond_21

    .line 363
    .line 364
    if-eqz v15, :cond_20

    .line 365
    .line 366
    or-long v17, v53, v19

    .line 367
    .line 368
    goto :goto_18

    .line 369
    :cond_20
    or-long v17, v53, v17

    .line 370
    .line 371
    goto :goto_18

    .line 372
    :cond_21
    move-wide/from16 v17, v53

    .line 373
    .line 374
    :goto_18
    and-long v19, v17, v43

    .line 375
    .line 376
    cmp-long v3, v19, v28

    .line 377
    .line 378
    if-eqz v3, :cond_23

    .line 379
    .line 380
    if-eqz v25, :cond_22

    .line 381
    .line 382
    goto :goto_19

    .line 383
    :cond_22
    iget-object v3, v1, Lq8/Kc;->Y:Lcom/apple/android/music/common/CustomImageView;

    .line 384
    .line 385
    const v10, 0x7f06002e

    .line 386
    .line 387
    .line 388
    invoke-static {v3, v10}, Landroidx/databinding/ViewDataBinding;->p(Landroid/view/View;I)I

    .line 389
    .line 390
    .line 391
    move-result v11

    .line 392
    goto :goto_19

    .line 393
    :cond_23
    const/4 v11, 0x0

    .line 394
    :goto_19
    and-long v19, v17, v35

    .line 395
    .line 396
    cmp-long v3, v19, v28

    .line 397
    .line 398
    const-wide/32 v19, 0x40000000

    .line 399
    .line 400
    .line 401
    if-eqz v3, :cond_26

    .line 402
    .line 403
    if-eqz v24, :cond_24

    .line 404
    .line 405
    goto :goto_1a

    .line 406
    :cond_24
    const/4 v15, 0x0

    .line 407
    :goto_1a
    if-eqz v3, :cond_27

    .line 408
    .line 409
    if-eqz v15, :cond_25

    .line 410
    .line 411
    or-long v17, v17, v19

    .line 412
    .line 413
    goto :goto_1b

    .line 414
    :cond_25
    const-wide/32 v21, 0x20000000

    .line 415
    .line 416
    .line 417
    or-long v17, v17, v21

    .line 418
    .line 419
    goto :goto_1b

    .line 420
    :cond_26
    const/4 v15, 0x0

    .line 421
    :cond_27
    :goto_1b
    and-long v19, v17, v19

    .line 422
    .line 423
    cmp-long v3, v19, v28

    .line 424
    .line 425
    if-eqz v3, :cond_29

    .line 426
    .line 427
    invoke-static {v14}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 428
    .line 429
    .line 430
    move-result v51

    .line 431
    and-long v19, v17, v45

    .line 432
    .line 433
    cmp-long v3, v19, v28

    .line 434
    .line 435
    if-eqz v3, :cond_29

    .line 436
    .line 437
    if-eqz v51, :cond_28

    .line 438
    .line 439
    or-long v17, v17, v49

    .line 440
    .line 441
    goto :goto_1c

    .line 442
    :cond_28
    or-long v17, v17, v47

    .line 443
    .line 444
    :cond_29
    :goto_1c
    and-long v19, v17, v35

    .line 445
    .line 446
    cmp-long v3, v19, v28

    .line 447
    .line 448
    if-eqz v3, :cond_2e

    .line 449
    .line 450
    if-eqz v15, :cond_2a

    .line 451
    .line 452
    goto :goto_1d

    .line 453
    :cond_2a
    const/16 v51, 0x0

    .line 454
    .line 455
    :goto_1d
    if-eqz v3, :cond_2c

    .line 456
    .line 457
    if-eqz v51, :cond_2b

    .line 458
    .line 459
    const-wide/32 v19, 0x40000

    .line 460
    .line 461
    .line 462
    :goto_1e
    or-long v17, v17, v19

    .line 463
    .line 464
    goto :goto_1f

    .line 465
    :cond_2b
    const-wide/32 v19, 0x20000

    .line 466
    .line 467
    .line 468
    goto :goto_1e

    .line 469
    :cond_2c
    :goto_1f
    if-eqz v51, :cond_2d

    .line 470
    .line 471
    goto :goto_20

    .line 472
    :cond_2d
    const/16 v16, 0x0

    .line 473
    .line 474
    :goto_20
    move/from16 v3, v16

    .line 475
    .line 476
    :goto_21
    move-wide/from16 v47, v17

    .line 477
    .line 478
    goto :goto_22

    .line 479
    :cond_2e
    const/4 v3, 0x0

    .line 480
    goto :goto_21

    .line 481
    :goto_22
    const-wide/16 v15, 0x402

    .line 482
    .line 483
    and-long v15, v47, v15

    .line 484
    .line 485
    cmp-long v10, v15, v28

    .line 486
    .line 487
    if-eqz v10, :cond_2f

    .line 488
    .line 489
    iget-object v10, v1, Lq8/Kc;->X:Lcom/apple/android/music/common/views/CustomTextView;

    .line 490
    .line 491
    invoke-static {v10, v6}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 492
    .line 493
    .line 494
    :cond_2f
    and-long v15, v47, v43

    .line 495
    .line 496
    cmp-long v6, v15, v28

    .line 497
    .line 498
    if-eqz v6, :cond_30

    .line 499
    .line 500
    iget-object v6, v1, Lq8/Kc;->Y:Lcom/apple/android/music/common/CustomImageView;

    .line 501
    .line 502
    new-instance v10, Landroid/graphics/drawable/ColorDrawable;

    .line 503
    .line 504
    invoke-direct {v10, v11}, Landroid/graphics/drawable/ColorDrawable;-><init>(I)V

    .line 505
    .line 506
    .line 507
    invoke-virtual {v6, v10}, Landroid/view/View;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 508
    .line 509
    .line 510
    :cond_30
    const-wide/16 v10, 0x400

    .line 511
    .line 512
    and-long v10, v47, v10

    .line 513
    .line 514
    cmp-long v6, v10, v28

    .line 515
    .line 516
    if-eqz v6, :cond_31

    .line 517
    .line 518
    iget-object v6, v1, Lq8/Kc;->Y:Lcom/apple/android/music/common/CustomImageView;

    .line 519
    .line 520
    const/4 v10, 0x0

    .line 521
    invoke-virtual {v6, v10}, Lcom/apple/android/music/common/CustomImageView;->setDefaultBackgroundVisible(Z)V

    .line 522
    .line 523
    .line 524
    :cond_31
    const-wide/16 v10, 0x600

    .line 525
    .line 526
    and-long v10, v47, v10

    .line 527
    .line 528
    cmp-long v6, v10, v28

    .line 529
    .line 530
    if-eqz v6, :cond_32

    .line 531
    .line 532
    iget-object v6, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 533
    .line 534
    move-object v15, v6

    .line 535
    check-cast v15, Lq8/w0;

    .line 536
    .line 537
    iget-object v6, v1, Lq8/Kc;->Y:Lcom/apple/android/music/common/CustomImageView;

    .line 538
    .line 539
    sget-object v19, Lj7/a;->SPECIFIC_RECTANGLE:Lj7/a;

    .line 540
    .line 541
    const/16 v24, 0x0

    .line 542
    .line 543
    const/16 v25, 0x0

    .line 544
    .line 545
    const/16 v18, 0x0

    .line 546
    .line 547
    const/16 v20, 0x0

    .line 548
    .line 549
    const/16 v21, 0x0

    .line 550
    .line 551
    const/16 v22, 0x0

    .line 552
    .line 553
    const/16 v23, 0x0

    .line 554
    .line 555
    move-object/from16 v16, v6

    .line 556
    .line 557
    move-object/from16 v17, v13

    .line 558
    .line 559
    invoke-static/range {v15 .. v25}, Lq8/G0;->m(Lq8/w0;Landroid/view/View;Ljava/lang/String;Lcom/apple/android/music/model/CollectionItemView;Lj7/a;Lcom/apple/android/music/i0;[Ljava/lang/String;Ljava/lang/Integer;Lq8/G0$c;FLcom/apple/android/music/model/ArtworkVariantType;)V

    .line 560
    .line 561
    .line 562
    :cond_32
    and-long v10, v47, v30

    .line 563
    .line 564
    cmp-long v6, v10, v28

    .line 565
    .line 566
    if-eqz v6, :cond_33

    .line 567
    .line 568
    iget-object v6, v1, Lq8/Kc;->Z:Lcom/apple/android/music/common/views/CustomTextView;

    .line 569
    .line 570
    invoke-static {v6, v7}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 571
    .line 572
    .line 573
    iget-object v6, v1, Lq8/Kc;->Z:Lcom/apple/android/music/common/views/CustomTextView;

    .line 574
    .line 575
    invoke-virtual {v6, v5}, Landroid/view/View;->setVisibility(I)V

    .line 576
    .line 577
    .line 578
    :cond_33
    and-long v5, v47, v37

    .line 579
    .line 580
    cmp-long v5, v5, v28

    .line 581
    .line 582
    if-eqz v5, :cond_34

    .line 583
    .line 584
    iget-object v5, v1, Lq8/Kc;->a0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 585
    .line 586
    invoke-static {v5, v9}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 587
    .line 588
    .line 589
    iget-object v5, v1, Lq8/Kc;->a0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 590
    .line 591
    move/from16 v6, v41

    .line 592
    .line 593
    invoke-virtual {v5, v6}, Landroid/view/View;->setVisibility(I)V

    .line 594
    .line 595
    .line 596
    :cond_34
    and-long v5, v47, v35

    .line 597
    .line 598
    cmp-long v5, v5, v28

    .line 599
    .line 600
    if-eqz v5, :cond_35

    .line 601
    .line 602
    iget-object v5, v1, Lq8/Kc;->b0:Landroid/view/View;

    .line 603
    .line 604
    invoke-virtual {v5, v3}, Landroid/view/View;->setVisibility(I)V

    .line 605
    .line 606
    .line 607
    :cond_35
    and-long v5, v47, v32

    .line 608
    .line 609
    cmp-long v3, v5, v28

    .line 610
    .line 611
    if-eqz v3, :cond_36

    .line 612
    .line 613
    iget-object v3, v1, Lq8/Kc;->e0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 614
    .line 615
    invoke-static {v3, v8}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 616
    .line 617
    .line 618
    iget-object v3, v1, Lq8/Kc;->e0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 619
    .line 620
    move/from16 v5, v34

    .line 621
    .line 622
    invoke-virtual {v3, v5}, Landroid/view/View;->setVisibility(I)V

    .line 623
    .line 624
    .line 625
    :cond_36
    and-long v5, v47, v45

    .line 626
    .line 627
    cmp-long v3, v5, v28

    .line 628
    .line 629
    if-eqz v3, :cond_37

    .line 630
    .line 631
    iget-object v3, v1, Lq8/Kc;->f0:Lcom/apple/android/music/common/CustomImageView;

    .line 632
    .line 633
    invoke-virtual {v3, v4}, Landroid/view/View;->setVisibility(I)V

    .line 634
    .line 635
    .line 636
    iget-object v3, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 637
    .line 638
    check-cast v3, Lq8/w0;

    .line 639
    .line 640
    iget-object v13, v1, Lq8/Kc;->f0:Lcom/apple/android/music/common/CustomImageView;

    .line 641
    .line 642
    const/16 v21, 0x0

    .line 643
    .line 644
    const/16 v22, 0x0

    .line 645
    .line 646
    const/4 v15, 0x0

    .line 647
    const/16 v16, 0x0

    .line 648
    .line 649
    const/16 v17, 0x0

    .line 650
    .line 651
    const/16 v18, 0x0

    .line 652
    .line 653
    const/16 v19, 0x0

    .line 654
    .line 655
    const/16 v20, 0x0

    .line 656
    .line 657
    move-object/from16 v55, v12

    .line 658
    .line 659
    move-object v12, v3

    .line 660
    move-object/from16 v3, v55

    .line 661
    .line 662
    invoke-static/range {v12 .. v22}, Lq8/G0;->m(Lq8/w0;Landroid/view/View;Ljava/lang/String;Lcom/apple/android/music/model/CollectionItemView;Lj7/a;Lcom/apple/android/music/i0;[Ljava/lang/String;Ljava/lang/Integer;Lq8/G0$c;FLcom/apple/android/music/model/ArtworkVariantType;)V

    .line 663
    .line 664
    .line 665
    goto :goto_23

    .line 666
    :cond_37
    move-object v3, v12

    .line 667
    :goto_23
    and-long v4, v47, v39

    .line 668
    .line 669
    cmp-long v4, v4, v28

    .line 670
    .line 671
    if-eqz v4, :cond_38

    .line 672
    .line 673
    iget-object v4, v1, Lq8/Kc;->f0:Lcom/apple/android/music/common/CustomImageView;

    .line 674
    .line 675
    invoke-virtual {v4, v2}, Lcom/apple/android/music/common/CustomImageView;->setBackgroundColor(Ljava/lang/String;)V

    .line 676
    .line 677
    .line 678
    :cond_38
    const-wide/16 v4, 0x500

    .line 679
    .line 680
    and-long v4, v47, v4

    .line 681
    .line 682
    cmp-long v2, v4, v28

    .line 683
    .line 684
    if-eqz v2, :cond_39

    .line 685
    .line 686
    iget-object v2, v1, Lq8/Kc;->g0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 687
    .line 688
    invoke-static {v2, v3}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 689
    .line 690
    .line 691
    :cond_39
    and-long v2, v47, v26

    .line 692
    .line 693
    cmp-long v2, v2, v28

    .line 694
    .line 695
    if-eqz v2, :cond_3a

    .line 696
    .line 697
    iget-object v1, v1, Lq8/Kc;->h0:Landroid/view/TextureView;

    .line 698
    .line 699
    invoke-virtual {v1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 700
    .line 701
    .line 702
    :cond_3a
    return-void

    .line 703
    :catchall_0
    move-exception v0

    .line 704
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 705
    throw v0
.end method

.method public final v()Z
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-wide v0, p0, Lq8/Lc;->s0:J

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
    const-wide/16 v0, 0x400

    .line 3
    .line 4
    :try_start_0
    iput-wide v0, p0, Lq8/Lc;->s0:J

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
