.class public final Lq8/rf;
.super Lq8/qf;
.source "MusicApp"


# static fields
.field public static final n0:Landroid/util/SparseIntArray;


# instance fields
.field public m0:J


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
    sput-object v0, Lq8/rf;->n0:Landroid/util/SparseIntArray;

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
    const v1, 0x7f0a065c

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
    const v1, 0x7f0a0684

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
    iput p1, p0, Lq8/qf;->i0:I

    .line 13
    .line 14
    monitor-enter p0

    .line 15
    :try_start_0
    iget-wide p1, p0, Lq8/rf;->m0:J

    .line 16
    .line 17
    const-wide/16 v2, 0x1

    .line 18
    .line 19
    or-long/2addr p1, v2

    .line 20
    iput-wide p1, p0, Lq8/rf;->m0:J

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
    const/16 v1, 0x8a

    .line 34
    .line 35
    if-ne v1, p1, :cond_1

    .line 36
    .line 37
    check-cast p2, Ljava/lang/String;

    .line 38
    .line 39
    iput-object p2, p0, Lq8/qf;->j0:Ljava/lang/String;

    .line 40
    .line 41
    monitor-enter p0

    .line 42
    :try_start_2
    iget-wide p1, p0, Lq8/rf;->m0:J

    .line 43
    .line 44
    const-wide/16 v2, 0x2

    .line 45
    .line 46
    or-long/2addr p1, v2

    .line 47
    iput-wide p1, p0, Lq8/rf;->m0:J

    .line 48
    .line 49
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 50
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 51
    .line 52
    .line 53
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 54
    .line 55
    .line 56
    return v0

    .line 57
    :catchall_1
    move-exception p1

    .line 58
    :try_start_3
    monitor-exit p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 59
    throw p1

    .line 60
    :cond_1
    const/16 v1, 0xbe

    .line 61
    .line 62
    if-ne v1, p1, :cond_2

    .line 63
    .line 64
    check-cast p2, Ljava/lang/String;

    .line 65
    .line 66
    iput-object p2, p0, Lq8/qf;->k0:Ljava/lang/String;

    .line 67
    .line 68
    monitor-enter p0

    .line 69
    :try_start_4
    iget-wide p1, p0, Lq8/rf;->m0:J

    .line 70
    .line 71
    const-wide/16 v2, 0x4

    .line 72
    .line 73
    or-long/2addr p1, v2

    .line 74
    iput-wide p1, p0, Lq8/rf;->m0:J

    .line 75
    .line 76
    monitor-exit p0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 77
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 78
    .line 79
    .line 80
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 81
    .line 82
    .line 83
    return v0

    .line 84
    :catchall_2
    move-exception p1

    .line 85
    :try_start_5
    monitor-exit p0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    .line 86
    throw p1

    .line 87
    :cond_2
    const/16 v1, 0xdf

    .line 88
    .line 89
    if-ne v1, p1, :cond_3

    .line 90
    .line 91
    check-cast p2, Ljava/lang/Boolean;

    .line 92
    .line 93
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 94
    .line 95
    .line 96
    move-result p1

    .line 97
    iput-boolean p1, p0, Lq8/qf;->h0:Z

    .line 98
    .line 99
    monitor-enter p0

    .line 100
    :try_start_6
    iget-wide p1, p0, Lq8/rf;->m0:J

    .line 101
    .line 102
    const-wide/16 v2, 0x8

    .line 103
    .line 104
    or-long/2addr p1, v2

    .line 105
    iput-wide p1, p0, Lq8/rf;->m0:J

    .line 106
    .line 107
    monitor-exit p0
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_3

    .line 108
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 109
    .line 110
    .line 111
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 112
    .line 113
    .line 114
    return v0

    .line 115
    :catchall_3
    move-exception p1

    .line 116
    :try_start_7
    monitor-exit p0
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_3

    .line 117
    throw p1

    .line 118
    :cond_3
    const/16 v1, 0x172

    .line 119
    .line 120
    if-ne v1, p1, :cond_4

    .line 121
    .line 122
    check-cast p2, Ljava/lang/String;

    .line 123
    .line 124
    iput-object p2, p0, Lq8/qf;->d0:Ljava/lang/String;

    .line 125
    .line 126
    monitor-enter p0

    .line 127
    :try_start_8
    iget-wide p1, p0, Lq8/rf;->m0:J

    .line 128
    .line 129
    const-wide/16 v2, 0x10

    .line 130
    .line 131
    or-long/2addr p1, v2

    .line 132
    iput-wide p1, p0, Lq8/rf;->m0:J

    .line 133
    .line 134
    monitor-exit p0
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_4

    .line 135
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 136
    .line 137
    .line 138
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 139
    .line 140
    .line 141
    return v0

    .line 142
    :catchall_4
    move-exception p1

    .line 143
    :try_start_9
    monitor-exit p0
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_4

    .line 144
    throw p1

    .line 145
    :cond_4
    const/16 v1, 0x1a8

    .line 146
    .line 147
    if-ne v1, p1, :cond_5

    .line 148
    .line 149
    check-cast p2, Ljava/lang/String;

    .line 150
    .line 151
    iput-object p2, p0, Lq8/qf;->f0:Ljava/lang/String;

    .line 152
    .line 153
    monitor-enter p0

    .line 154
    :try_start_a
    iget-wide p1, p0, Lq8/rf;->m0:J

    .line 155
    .line 156
    const-wide/16 v2, 0x20

    .line 157
    .line 158
    or-long/2addr p1, v2

    .line 159
    iput-wide p1, p0, Lq8/rf;->m0:J

    .line 160
    .line 161
    monitor-exit p0
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_5

    .line 162
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 163
    .line 164
    .line 165
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 166
    .line 167
    .line 168
    return v0

    .line 169
    :catchall_5
    move-exception p1

    .line 170
    :try_start_b
    monitor-exit p0
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_5

    .line 171
    throw p1

    .line 172
    :cond_5
    const/16 v1, 0x1a

    .line 173
    .line 174
    if-ne v1, p1, :cond_6

    .line 175
    .line 176
    check-cast p2, Ljava/lang/String;

    .line 177
    .line 178
    iput-object p2, p0, Lq8/qf;->l0:Ljava/lang/String;

    .line 179
    .line 180
    monitor-enter p0

    .line 181
    :try_start_c
    iget-wide p1, p0, Lq8/rf;->m0:J

    .line 182
    .line 183
    const-wide/16 v2, 0x40

    .line 184
    .line 185
    or-long/2addr p1, v2

    .line 186
    iput-wide p1, p0, Lq8/rf;->m0:J

    .line 187
    .line 188
    monitor-exit p0
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_6

    .line 189
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 190
    .line 191
    .line 192
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 193
    .line 194
    .line 195
    return v0

    .line 196
    :catchall_6
    move-exception p1

    .line 197
    :try_start_d
    monitor-exit p0
    :try_end_d
    .catchall {:try_start_d .. :try_end_d} :catchall_6

    .line 198
    throw p1

    .line 199
    :cond_6
    const/16 v1, 0x1b9

    .line 200
    .line 201
    if-ne v1, p1, :cond_7

    .line 202
    .line 203
    check-cast p2, Ljava/lang/String;

    .line 204
    .line 205
    iput-object p2, p0, Lq8/qf;->e0:Ljava/lang/String;

    .line 206
    .line 207
    monitor-enter p0

    .line 208
    :try_start_e
    iget-wide p1, p0, Lq8/rf;->m0:J

    .line 209
    .line 210
    const-wide/16 v2, 0x80

    .line 211
    .line 212
    or-long/2addr p1, v2

    .line 213
    iput-wide p1, p0, Lq8/rf;->m0:J

    .line 214
    .line 215
    monitor-exit p0
    :try_end_e
    .catchall {:try_start_e .. :try_end_e} :catchall_7

    .line 216
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 217
    .line 218
    .line 219
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 220
    .line 221
    .line 222
    return v0

    .line 223
    :catchall_7
    move-exception p1

    .line 224
    :try_start_f
    monitor-exit p0
    :try_end_f
    .catchall {:try_start_f .. :try_end_f} :catchall_7

    .line 225
    throw p1

    .line 226
    :cond_7
    const/16 v1, 0x187

    .line 227
    .line 228
    if-ne v1, p1, :cond_8

    .line 229
    .line 230
    check-cast p2, Ljava/lang/String;

    .line 231
    .line 232
    iput-object p2, p0, Lq8/qf;->g0:Ljava/lang/String;

    .line 233
    .line 234
    monitor-enter p0

    .line 235
    :try_start_10
    iget-wide p1, p0, Lq8/rf;->m0:J

    .line 236
    .line 237
    const-wide/16 v2, 0x100

    .line 238
    .line 239
    or-long/2addr p1, v2

    .line 240
    iput-wide p1, p0, Lq8/rf;->m0:J

    .line 241
    .line 242
    monitor-exit p0
    :try_end_10
    .catchall {:try_start_10 .. :try_end_10} :catchall_8

    .line 243
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 244
    .line 245
    .line 246
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 247
    .line 248
    .line 249
    return v0

    .line 250
    :catchall_8
    move-exception p1

    .line 251
    :try_start_11
    monitor-exit p0
    :try_end_11
    .catchall {:try_start_11 .. :try_end_11} :catchall_8

    .line 252
    throw p1

    .line 253
    :cond_8
    const/4 p0, 0x0

    .line 254
    return p0
.end method

.method public final l()V
    .locals 33

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v2, v1, Lq8/rf;->m0:J

    .line 5
    .line 6
    const-wide/16 v4, 0x0

    .line 7
    .line 8
    iput-wide v4, v1, Lq8/rf;->m0:J

    .line 9
    .line 10
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    iget v0, v1, Lq8/qf;->i0:I

    .line 12
    .line 13
    iget-object v6, v1, Lq8/qf;->j0:Ljava/lang/String;

    .line 14
    .line 15
    iget-object v9, v1, Lq8/qf;->k0:Ljava/lang/String;

    .line 16
    .line 17
    iget-boolean v7, v1, Lq8/qf;->h0:Z

    .line 18
    .line 19
    iget-object v8, v1, Lq8/qf;->d0:Ljava/lang/String;

    .line 20
    .line 21
    iget-object v10, v1, Lq8/qf;->f0:Ljava/lang/String;

    .line 22
    .line 23
    iget-object v11, v1, Lq8/qf;->l0:Ljava/lang/String;

    .line 24
    .line 25
    iget-object v12, v1, Lq8/qf;->e0:Ljava/lang/String;

    .line 26
    .line 27
    iget-object v13, v1, Lq8/qf;->g0:Ljava/lang/String;

    .line 28
    .line 29
    const-wide/16 v14, 0x201

    .line 30
    .line 31
    and-long v16, v2, v14

    .line 32
    .line 33
    cmp-long v16, v16, v4

    .line 34
    .line 35
    const/16 v17, 0x1

    .line 36
    .line 37
    const/16 v18, 0x8

    .line 38
    .line 39
    const/16 v19, 0x0

    .line 40
    .line 41
    if-eqz v16, :cond_3

    .line 42
    .line 43
    if-nez v0, :cond_0

    .line 44
    .line 45
    move/from16 v0, v17

    .line 46
    .line 47
    goto :goto_0

    .line 48
    :cond_0
    move/from16 v0, v19

    .line 49
    .line 50
    :goto_0
    if-eqz v16, :cond_2

    .line 51
    .line 52
    if-eqz v0, :cond_1

    .line 53
    .line 54
    const-wide/32 v20, 0x80000

    .line 55
    .line 56
    .line 57
    :goto_1
    or-long v2, v2, v20

    .line 58
    .line 59
    goto :goto_2

    .line 60
    :cond_1
    const-wide/32 v20, 0x40000

    .line 61
    .line 62
    .line 63
    goto :goto_1

    .line 64
    :cond_2
    :goto_2
    if-eqz v0, :cond_3

    .line 65
    .line 66
    move/from16 v0, v18

    .line 67
    .line 68
    goto :goto_3

    .line 69
    :cond_3
    move/from16 v0, v19

    .line 70
    .line 71
    :goto_3
    const-wide/16 v20, 0x210

    .line 72
    .line 73
    and-long v22, v2, v20

    .line 74
    .line 75
    cmp-long v16, v22, v4

    .line 76
    .line 77
    if-eqz v16, :cond_7

    .line 78
    .line 79
    invoke-static {v8}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 80
    .line 81
    .line 82
    move-result v22

    .line 83
    if-eqz v16, :cond_5

    .line 84
    .line 85
    if-eqz v22, :cond_4

    .line 86
    .line 87
    const-wide/16 v23, 0x2000

    .line 88
    .line 89
    :goto_4
    or-long v2, v2, v23

    .line 90
    .line 91
    goto :goto_5

    .line 92
    :cond_4
    const-wide/16 v23, 0x1000

    .line 93
    .line 94
    goto :goto_4

    .line 95
    :cond_5
    :goto_5
    if-eqz v22, :cond_6

    .line 96
    .line 97
    move/from16 v16, v18

    .line 98
    .line 99
    goto :goto_6

    .line 100
    :cond_6
    move/from16 v16, v19

    .line 101
    .line 102
    :goto_6
    move-wide/from16 v22, v4

    .line 103
    .line 104
    move/from16 v4, v16

    .line 105
    .line 106
    goto :goto_7

    .line 107
    :cond_7
    move-wide/from16 v22, v4

    .line 108
    .line 109
    move/from16 v4, v19

    .line 110
    .line 111
    :goto_7
    const-wide/16 v24, 0x220

    .line 112
    .line 113
    and-long v26, v2, v24

    .line 114
    .line 115
    cmp-long v5, v26, v22

    .line 116
    .line 117
    if-eqz v5, :cond_e

    .line 118
    .line 119
    if-nez v10, :cond_8

    .line 120
    .line 121
    move/from16 v16, v17

    .line 122
    .line 123
    goto :goto_8

    .line 124
    :cond_8
    move/from16 v16, v19

    .line 125
    .line 126
    :goto_8
    invoke-static {v10}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 127
    .line 128
    .line 129
    move-result v26

    .line 130
    if-eqz v5, :cond_a

    .line 131
    .line 132
    if-eqz v16, :cond_9

    .line 133
    .line 134
    const-wide/32 v27, 0x8000

    .line 135
    .line 136
    .line 137
    :goto_9
    or-long v2, v2, v27

    .line 138
    .line 139
    goto :goto_a

    .line 140
    :cond_9
    const-wide/16 v27, 0x4000

    .line 141
    .line 142
    goto :goto_9

    .line 143
    :cond_a
    :goto_a
    and-long v27, v2, v24

    .line 144
    .line 145
    cmp-long v5, v27, v22

    .line 146
    .line 147
    if-eqz v5, :cond_c

    .line 148
    .line 149
    if-eqz v26, :cond_b

    .line 150
    .line 151
    const-wide/16 v27, 0x800

    .line 152
    .line 153
    :goto_b
    or-long v2, v2, v27

    .line 154
    .line 155
    goto :goto_c

    .line 156
    :cond_b
    const-wide/16 v27, 0x400

    .line 157
    .line 158
    goto :goto_b

    .line 159
    :cond_c
    :goto_c
    if-eqz v26, :cond_d

    .line 160
    .line 161
    move/from16 v5, v18

    .line 162
    .line 163
    goto :goto_d

    .line 164
    :cond_d
    move/from16 v5, v19

    .line 165
    .line 166
    goto :goto_d

    .line 167
    :cond_e
    move/from16 v5, v19

    .line 168
    .line 169
    move/from16 v16, v5

    .line 170
    .line 171
    :goto_d
    const-wide/16 v26, 0x300

    .line 172
    .line 173
    and-long v28, v2, v26

    .line 174
    .line 175
    cmp-long v28, v28, v22

    .line 176
    .line 177
    if-eqz v28, :cond_15

    .line 178
    .line 179
    invoke-static {v13}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 180
    .line 181
    .line 182
    move-result v29

    .line 183
    if-nez v13, :cond_f

    .line 184
    .line 185
    goto :goto_e

    .line 186
    :cond_f
    move/from16 v17, v19

    .line 187
    .line 188
    :goto_e
    if-eqz v28, :cond_11

    .line 189
    .line 190
    if-eqz v29, :cond_10

    .line 191
    .line 192
    const-wide/32 v30, 0x200000

    .line 193
    .line 194
    .line 195
    :goto_f
    or-long v2, v2, v30

    .line 196
    .line 197
    goto :goto_10

    .line 198
    :cond_10
    const-wide/32 v30, 0x100000

    .line 199
    .line 200
    .line 201
    goto :goto_f

    .line 202
    :cond_11
    :goto_10
    and-long v30, v2, v26

    .line 203
    .line 204
    cmp-long v28, v30, v22

    .line 205
    .line 206
    if-eqz v28, :cond_13

    .line 207
    .line 208
    if-eqz v17, :cond_12

    .line 209
    .line 210
    const-wide/32 v30, 0x20000

    .line 211
    .line 212
    .line 213
    :goto_11
    or-long v2, v2, v30

    .line 214
    .line 215
    goto :goto_12

    .line 216
    :cond_12
    const-wide/32 v30, 0x10000

    .line 217
    .line 218
    .line 219
    goto :goto_11

    .line 220
    :cond_13
    :goto_12
    if-eqz v29, :cond_14

    .line 221
    .line 222
    goto :goto_13

    .line 223
    :cond_14
    move/from16 v18, v19

    .line 224
    .line 225
    :goto_13
    move/from16 v19, v17

    .line 226
    .line 227
    move/from16 v32, v18

    .line 228
    .line 229
    goto :goto_14

    .line 230
    :cond_15
    move/from16 v32, v19

    .line 231
    .line 232
    :goto_14
    and-long v17, v2, v24

    .line 233
    .line 234
    cmp-long v17, v17, v22

    .line 235
    .line 236
    const/16 v18, 0x0

    .line 237
    .line 238
    if-eqz v17, :cond_17

    .line 239
    .line 240
    if-eqz v16, :cond_16

    .line 241
    .line 242
    const-string v10, ""

    .line 243
    .line 244
    :cond_16
    invoke-static {v10}, Landroid/text/Html;->fromHtml(Ljava/lang/String;)Landroid/text/Spanned;

    .line 245
    .line 246
    .line 247
    move-result-object v10

    .line 248
    goto :goto_15

    .line 249
    :cond_17
    move-object/from16 v10, v18

    .line 250
    .line 251
    :goto_15
    and-long v24, v2, v26

    .line 252
    .line 253
    cmp-long v24, v24, v22

    .line 254
    .line 255
    if-eqz v24, :cond_19

    .line 256
    .line 257
    if-eqz v19, :cond_18

    .line 258
    .line 259
    const-string v13, ""

    .line 260
    .line 261
    :cond_18
    invoke-static {v13}, Landroid/text/Html;->fromHtml(Ljava/lang/String;)Landroid/text/Spanned;

    .line 262
    .line 263
    .line 264
    move-result-object v18

    .line 265
    :cond_19
    and-long v19, v2, v20

    .line 266
    .line 267
    cmp-long v13, v19, v22

    .line 268
    .line 269
    if-eqz v13, :cond_1a

    .line 270
    .line 271
    iget-object v13, v1, Lq8/qf;->X:Lcom/apple/android/music/common/views/CustomTextView;

    .line 272
    .line 273
    invoke-static {v13, v8}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 274
    .line 275
    .line 276
    iget-object v8, v1, Lq8/qf;->X:Lcom/apple/android/music/common/views/CustomTextView;

    .line 277
    .line 278
    invoke-virtual {v8, v4}, Landroid/view/View;->setVisibility(I)V

    .line 279
    .line 280
    .line 281
    :cond_1a
    if-eqz v17, :cond_1b

    .line 282
    .line 283
    iget-object v4, v1, Lq8/qf;->Y:Lcom/apple/android/music/common/views/CustomTextView;

    .line 284
    .line 285
    invoke-static {v4, v10}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 286
    .line 287
    .line 288
    iget-object v4, v1, Lq8/qf;->Y:Lcom/apple/android/music/common/views/CustomTextView;

    .line 289
    .line 290
    invoke-virtual {v4, v5}, Landroid/view/View;->setVisibility(I)V

    .line 291
    .line 292
    .line 293
    :cond_1b
    and-long v4, v2, v14

    .line 294
    .line 295
    cmp-long v4, v4, v22

    .line 296
    .line 297
    if-eqz v4, :cond_1c

    .line 298
    .line 299
    iget-object v4, v1, Lq8/qf;->Z:Landroid/view/View;

    .line 300
    .line 301
    invoke-virtual {v4, v0}, Landroid/view/View;->setVisibility(I)V

    .line 302
    .line 303
    .line 304
    :cond_1c
    const-wide/16 v4, 0x240

    .line 305
    .line 306
    and-long/2addr v4, v2

    .line 307
    cmp-long v0, v4, v22

    .line 308
    .line 309
    if-eqz v0, :cond_1d

    .line 310
    .line 311
    iget-object v0, v1, Lq8/qf;->a0:Lcom/apple/android/music/common/CustomImageView;

    .line 312
    .line 313
    invoke-virtual {v0, v11}, Lcom/apple/android/music/common/CustomImageView;->setBackgroundColor(Ljava/lang/String;)V

    .line 314
    .line 315
    .line 316
    :cond_1d
    const-wide/16 v4, 0x204

    .line 317
    .line 318
    and-long/2addr v4, v2

    .line 319
    cmp-long v0, v4, v22

    .line 320
    .line 321
    if-eqz v0, :cond_1e

    .line 322
    .line 323
    iget-object v0, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 324
    .line 325
    check-cast v0, Lq8/w0;

    .line 326
    .line 327
    iget-object v8, v1, Lq8/qf;->a0:Lcom/apple/android/music/common/CustomImageView;

    .line 328
    .line 329
    sget-object v11, Lj7/a;->SPECIFIC_RECTANGLE:Lj7/a;

    .line 330
    .line 331
    const/16 v16, 0x0

    .line 332
    .line 333
    const/16 v17, 0x0

    .line 334
    .line 335
    const/4 v10, 0x0

    .line 336
    move-object v4, v12

    .line 337
    const/4 v12, 0x0

    .line 338
    const/4 v13, 0x0

    .line 339
    const/4 v14, 0x0

    .line 340
    const/4 v15, 0x0

    .line 341
    move v5, v7

    .line 342
    move-object v7, v0

    .line 343
    move v0, v5

    .line 344
    move-object/from16 v5, v18

    .line 345
    .line 346
    invoke-static/range {v7 .. v17}, Lq8/G0;->m(Lq8/w0;Landroid/view/View;Ljava/lang/String;Lcom/apple/android/music/model/CollectionItemView;Lj7/a;Lcom/apple/android/music/i0;[Ljava/lang/String;Ljava/lang/Integer;Lq8/G0$c;FLcom/apple/android/music/model/ArtworkVariantType;)V

    .line 347
    .line 348
    .line 349
    goto :goto_16

    .line 350
    :cond_1e
    move v0, v7

    .line 351
    move-object v4, v12

    .line 352
    move-object/from16 v5, v18

    .line 353
    .line 354
    :goto_16
    if-eqz v24, :cond_1f

    .line 355
    .line 356
    iget-object v7, v1, Lq8/qf;->b0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 357
    .line 358
    invoke-static {v7, v5}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 359
    .line 360
    .line 361
    iget-object v5, v1, Lq8/qf;->b0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 362
    .line 363
    move/from16 v7, v32

    .line 364
    .line 365
    invoke-virtual {v5, v7}, Landroid/view/View;->setVisibility(I)V

    .line 366
    .line 367
    .line 368
    :cond_1f
    const-wide/16 v7, 0x280

    .line 369
    .line 370
    and-long/2addr v7, v2

    .line 371
    cmp-long v5, v7, v22

    .line 372
    .line 373
    if-eqz v5, :cond_20

    .line 374
    .line 375
    iget-object v5, v1, Lq8/qf;->c0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 376
    .line 377
    invoke-static {v5, v4}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 378
    .line 379
    .line 380
    :cond_20
    const-wide/16 v7, 0x202

    .line 381
    .line 382
    and-long/2addr v7, v2

    .line 383
    cmp-long v5, v7, v22

    .line 384
    .line 385
    if-eqz v5, :cond_21

    .line 386
    .line 387
    sget v5, Landroidx/databinding/ViewDataBinding;->L:I

    .line 388
    .line 389
    const/4 v7, 0x4

    .line 390
    if-lt v5, v7, :cond_21

    .line 391
    .line 392
    iget-object v5, v1, Lq8/qf;->c0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 393
    .line 394
    invoke-virtual {v5, v6}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 395
    .line 396
    .line 397
    :cond_21
    const-wide/16 v5, 0x288

    .line 398
    .line 399
    and-long/2addr v2, v5

    .line 400
    cmp-long v2, v2, v22

    .line 401
    .line 402
    if-eqz v2, :cond_22

    .line 403
    .line 404
    iget-object v1, v1, Lq8/qf;->c0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 405
    .line 406
    invoke-static {v1, v0, v4}, Lq8/T1;->b(Lcom/apple/android/music/common/views/CustomTextView;ZLjava/lang/CharSequence;)V

    .line 407
    .line 408
    .line 409
    :cond_22
    return-void

    .line 410
    :catchall_0
    move-exception v0

    .line 411
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 412
    throw v0
.end method

.method public final v()Z
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-wide v0, p0, Lq8/rf;->m0:J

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
    const-wide/16 v0, 0x200

    .line 3
    .line 4
    :try_start_0
    iput-wide v0, p0, Lq8/rf;->m0:J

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
