.class public final Lq8/Ec;
.super Lq8/Dc;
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
    sput-object v0, Lq8/Ec;->n0:Landroid/util/SparseIntArray;

    .line 7
    .line 8
    const v1, 0x7f0a0682

    .line 9
    .line 10
    .line 11
    const/16 v2, 0x8

    .line 12
    .line 13
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 14
    .line 15
    .line 16
    const v1, 0x7f0a0abf

    .line 17
    .line 18
    .line 19
    const/16 v2, 0x9

    .line 20
    .line 21
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 22
    .line 23
    .line 24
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
    const/16 v1, 0x18f

    .line 3
    .line 4
    if-ne v1, p1, :cond_0

    .line 5
    .line 6
    check-cast p2, Ljava/lang/Integer;

    .line 7
    .line 8
    iput-object p2, p0, Lq8/Dc;->f0:Ljava/lang/Integer;

    .line 9
    .line 10
    monitor-enter p0

    .line 11
    :try_start_0
    iget-wide p1, p0, Lq8/Ec;->m0:J

    .line 12
    .line 13
    const-wide/16 v2, 0x1

    .line 14
    .line 15
    or-long/2addr p1, v2

    .line 16
    iput-wide p1, p0, Lq8/Ec;->m0:J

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
    const/16 v1, 0x1a8

    .line 30
    .line 31
    if-ne v1, p1, :cond_1

    .line 32
    .line 33
    check-cast p2, Ljava/lang/String;

    .line 34
    .line 35
    iput-object p2, p0, Lq8/Dc;->h0:Ljava/lang/String;

    .line 36
    .line 37
    monitor-enter p0

    .line 38
    :try_start_2
    iget-wide p1, p0, Lq8/Ec;->m0:J

    .line 39
    .line 40
    const-wide/16 v2, 0x2

    .line 41
    .line 42
    or-long/2addr p1, v2

    .line 43
    iput-wide p1, p0, Lq8/Ec;->m0:J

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
    const/16 v1, 0x156

    .line 57
    .line 58
    if-ne v1, p1, :cond_2

    .line 59
    .line 60
    check-cast p2, Ljava/lang/String;

    .line 61
    .line 62
    iput-object p2, p0, Lq8/Dc;->l0:Ljava/lang/String;

    .line 63
    .line 64
    monitor-enter p0

    .line 65
    :try_start_4
    iget-wide p1, p0, Lq8/Ec;->m0:J

    .line 66
    .line 67
    const-wide/16 v2, 0x4

    .line 68
    .line 69
    or-long/2addr p1, v2

    .line 70
    iput-wide p1, p0, Lq8/Ec;->m0:J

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
    const/16 v1, 0x40

    .line 84
    .line 85
    if-ne v1, p1, :cond_3

    .line 86
    .line 87
    check-cast p2, Ljava/lang/Boolean;

    .line 88
    .line 89
    iput-object p2, p0, Lq8/Dc;->i0:Ljava/lang/Boolean;

    .line 90
    .line 91
    monitor-enter p0

    .line 92
    :try_start_6
    iget-wide p1, p0, Lq8/Ec;->m0:J

    .line 93
    .line 94
    const-wide/16 v2, 0x8

    .line 95
    .line 96
    or-long/2addr p1, v2

    .line 97
    iput-wide p1, p0, Lq8/Ec;->m0:J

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
    const/16 v1, 0x155

    .line 111
    .line 112
    if-ne v1, p1, :cond_4

    .line 113
    .line 114
    check-cast p2, Ljava/lang/String;

    .line 115
    .line 116
    iput-object p2, p0, Lq8/Dc;->k0:Ljava/lang/String;

    .line 117
    .line 118
    monitor-enter p0

    .line 119
    :try_start_8
    iget-wide p1, p0, Lq8/Ec;->m0:J

    .line 120
    .line 121
    const-wide/16 v2, 0x10

    .line 122
    .line 123
    or-long/2addr p1, v2

    .line 124
    iput-wide p1, p0, Lq8/Ec;->m0:J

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
    const/16 v1, 0x1b9

    .line 138
    .line 139
    if-ne v1, p1, :cond_5

    .line 140
    .line 141
    check-cast p2, Ljava/lang/String;

    .line 142
    .line 143
    iput-object p2, p0, Lq8/Dc;->g0:Ljava/lang/String;

    .line 144
    .line 145
    monitor-enter p0

    .line 146
    :try_start_a
    iget-wide p1, p0, Lq8/Ec;->m0:J

    .line 147
    .line 148
    const-wide/16 v2, 0x20

    .line 149
    .line 150
    or-long/2addr p1, v2

    .line 151
    iput-wide p1, p0, Lq8/Ec;->m0:J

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
    const/16 v1, 0x31

    .line 165
    .line 166
    if-ne v1, p1, :cond_6

    .line 167
    .line 168
    check-cast p2, Ljava/lang/Boolean;

    .line 169
    .line 170
    iput-object p2, p0, Lq8/Dc;->j0:Ljava/lang/Boolean;

    .line 171
    .line 172
    monitor-enter p0

    .line 173
    :try_start_c
    iget-wide p1, p0, Lq8/Ec;->m0:J

    .line 174
    .line 175
    const-wide/16 v2, 0x40

    .line 176
    .line 177
    or-long/2addr p1, v2

    .line 178
    iput-wide p1, p0, Lq8/Ec;->m0:J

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
    const/4 p0, 0x0

    .line 192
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
    iget-wide v2, v1, Lq8/Ec;->m0:J

    .line 5
    .line 6
    const-wide/16 v4, 0x0

    .line 7
    .line 8
    iput-wide v4, v1, Lq8/Ec;->m0:J

    .line 9
    .line 10
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    iget-object v0, v1, Lq8/Dc;->f0:Ljava/lang/Integer;

    .line 12
    .line 13
    iget-object v6, v1, Lq8/Dc;->h0:Ljava/lang/String;

    .line 14
    .line 15
    iget-object v7, v1, Lq8/Dc;->l0:Ljava/lang/String;

    .line 16
    .line 17
    iget-object v8, v1, Lq8/Dc;->i0:Ljava/lang/Boolean;

    .line 18
    .line 19
    iget-object v11, v1, Lq8/Dc;->k0:Ljava/lang/String;

    .line 20
    .line 21
    iget-object v9, v1, Lq8/Dc;->g0:Ljava/lang/String;

    .line 22
    .line 23
    iget-object v10, v1, Lq8/Dc;->j0:Ljava/lang/Boolean;

    .line 24
    .line 25
    const-wide/16 v12, 0x85

    .line 26
    .line 27
    and-long v14, v2, v12

    .line 28
    .line 29
    cmp-long v14, v14, v4

    .line 30
    .line 31
    const-wide/16 v15, 0x200

    .line 32
    .line 33
    const-wide/16 v20, 0x81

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
    if-eqz v14, :cond_7

    .line 42
    .line 43
    if-nez v0, :cond_0

    .line 44
    .line 45
    move/from16 v22, v17

    .line 46
    .line 47
    goto :goto_0

    .line 48
    :cond_0
    move/from16 v22, v19

    .line 49
    .line 50
    :goto_0
    if-eqz v14, :cond_2

    .line 51
    .line 52
    if-eqz v22, :cond_1

    .line 53
    .line 54
    or-long/2addr v2, v15

    .line 55
    goto :goto_1

    .line 56
    :cond_1
    const-wide/16 v23, 0x100

    .line 57
    .line 58
    or-long v2, v2, v23

    .line 59
    .line 60
    :cond_2
    :goto_1
    and-long v23, v2, v20

    .line 61
    .line 62
    cmp-long v14, v23, v4

    .line 63
    .line 64
    if-eqz v14, :cond_4

    .line 65
    .line 66
    if-eqz v22, :cond_3

    .line 67
    .line 68
    const-wide/16 v23, 0x2000

    .line 69
    .line 70
    :goto_2
    or-long v2, v2, v23

    .line 71
    .line 72
    goto :goto_3

    .line 73
    :cond_3
    const-wide/16 v23, 0x1000

    .line 74
    .line 75
    goto :goto_2

    .line 76
    :cond_4
    :goto_3
    and-long v23, v2, v20

    .line 77
    .line 78
    cmp-long v14, v23, v4

    .line 79
    .line 80
    if-eqz v14, :cond_5

    .line 81
    .line 82
    if-eqz v22, :cond_5

    .line 83
    .line 84
    move/from16 v23, v18

    .line 85
    .line 86
    goto :goto_4

    .line 87
    :cond_5
    move/from16 v23, v19

    .line 88
    .line 89
    :goto_4
    if-eqz v14, :cond_6

    .line 90
    .line 91
    invoke-static {v0}, Landroidx/databinding/ViewDataBinding;->e0(Ljava/lang/Integer;)I

    .line 92
    .line 93
    .line 94
    move-result v0

    .line 95
    goto :goto_5

    .line 96
    :cond_6
    move/from16 v0, v19

    .line 97
    .line 98
    goto :goto_5

    .line 99
    :cond_7
    move/from16 v0, v19

    .line 100
    .line 101
    move/from16 v22, v0

    .line 102
    .line 103
    move/from16 v23, v22

    .line 104
    .line 105
    :goto_5
    const-wide/16 v24, 0x82

    .line 106
    .line 107
    and-long v26, v2, v24

    .line 108
    .line 109
    cmp-long v14, v26, v4

    .line 110
    .line 111
    if-eqz v14, :cond_b

    .line 112
    .line 113
    if-nez v6, :cond_8

    .line 114
    .line 115
    move/from16 v26, v17

    .line 116
    .line 117
    goto :goto_6

    .line 118
    :cond_8
    move/from16 v26, v19

    .line 119
    .line 120
    :goto_6
    if-eqz v14, :cond_a

    .line 121
    .line 122
    if-eqz v26, :cond_9

    .line 123
    .line 124
    const-wide/16 v27, 0x800

    .line 125
    .line 126
    :goto_7
    or-long v2, v2, v27

    .line 127
    .line 128
    goto :goto_8

    .line 129
    :cond_9
    const-wide/16 v27, 0x400

    .line 130
    .line 131
    goto :goto_7

    .line 132
    :cond_a
    :goto_8
    if-eqz v26, :cond_b

    .line 133
    .line 134
    move/from16 v14, v18

    .line 135
    .line 136
    goto :goto_9

    .line 137
    :cond_b
    move/from16 v14, v19

    .line 138
    .line 139
    :goto_9
    const-wide/16 v26, 0x88

    .line 140
    .line 141
    and-long v28, v2, v26

    .line 142
    .line 143
    cmp-long v28, v28, v4

    .line 144
    .line 145
    if-eqz v28, :cond_f

    .line 146
    .line 147
    invoke-static {v8}, Landroidx/databinding/ViewDataBinding;->f0(Ljava/lang/Boolean;)Z

    .line 148
    .line 149
    .line 150
    move-result v8

    .line 151
    if-eqz v28, :cond_d

    .line 152
    .line 153
    if-eqz v8, :cond_c

    .line 154
    .line 155
    const-wide/32 v28, 0x20000

    .line 156
    .line 157
    .line 158
    :goto_a
    or-long v2, v2, v28

    .line 159
    .line 160
    goto :goto_b

    .line 161
    :cond_c
    const-wide/32 v28, 0x10000

    .line 162
    .line 163
    .line 164
    goto :goto_a

    .line 165
    :cond_d
    :goto_b
    if-eqz v8, :cond_e

    .line 166
    .line 167
    goto :goto_c

    .line 168
    :cond_e
    move/from16 v8, v18

    .line 169
    .line 170
    goto :goto_d

    .line 171
    :cond_f
    :goto_c
    move/from16 v8, v19

    .line 172
    .line 173
    :goto_d
    const-wide/16 v28, 0x90

    .line 174
    .line 175
    and-long v30, v2, v28

    .line 176
    .line 177
    cmp-long v30, v30, v4

    .line 178
    .line 179
    if-eqz v30, :cond_14

    .line 180
    .line 181
    if-nez v11, :cond_10

    .line 182
    .line 183
    move/from16 v31, v17

    .line 184
    .line 185
    goto :goto_e

    .line 186
    :cond_10
    move/from16 v31, v19

    .line 187
    .line 188
    :goto_e
    if-eqz v30, :cond_12

    .line 189
    .line 190
    if-eqz v31, :cond_11

    .line 191
    .line 192
    const-wide/32 v32, 0x80000

    .line 193
    .line 194
    .line 195
    :goto_f
    or-long v2, v2, v32

    .line 196
    .line 197
    goto :goto_10

    .line 198
    :cond_11
    const-wide/32 v32, 0x40000

    .line 199
    .line 200
    .line 201
    goto :goto_f

    .line 202
    :cond_12
    :goto_10
    if-eqz v31, :cond_13

    .line 203
    .line 204
    move/from16 v30, v18

    .line 205
    .line 206
    goto :goto_11

    .line 207
    :cond_13
    move/from16 v30, v19

    .line 208
    .line 209
    :goto_11
    move-wide/from16 v36, v4

    .line 210
    .line 211
    move/from16 v4, v30

    .line 212
    .line 213
    move-wide/from16 v30, v36

    .line 214
    .line 215
    goto :goto_12

    .line 216
    :cond_14
    move-wide/from16 v30, v4

    .line 217
    .line 218
    move/from16 v4, v19

    .line 219
    .line 220
    :goto_12
    const-wide/16 v32, 0xc0

    .line 221
    .line 222
    and-long v34, v2, v32

    .line 223
    .line 224
    cmp-long v5, v34, v30

    .line 225
    .line 226
    if-eqz v5, :cond_17

    .line 227
    .line 228
    invoke-static {v10}, Landroidx/databinding/ViewDataBinding;->f0(Ljava/lang/Boolean;)Z

    .line 229
    .line 230
    .line 231
    move-result v10

    .line 232
    if-eqz v5, :cond_16

    .line 233
    .line 234
    if-eqz v10, :cond_15

    .line 235
    .line 236
    const-wide/32 v34, 0x8000

    .line 237
    .line 238
    .line 239
    :goto_13
    or-long v2, v2, v34

    .line 240
    .line 241
    goto :goto_14

    .line 242
    :cond_15
    const-wide/16 v34, 0x4000

    .line 243
    .line 244
    goto :goto_13

    .line 245
    :cond_16
    :goto_14
    if-eqz v10, :cond_17

    .line 246
    .line 247
    move/from16 v5, v18

    .line 248
    .line 249
    goto :goto_15

    .line 250
    :cond_17
    move/from16 v5, v19

    .line 251
    .line 252
    :goto_15
    and-long/2addr v15, v2

    .line 253
    cmp-long v10, v15, v30

    .line 254
    .line 255
    if-eqz v10, :cond_1b

    .line 256
    .line 257
    if-nez v7, :cond_18

    .line 258
    .line 259
    goto :goto_16

    .line 260
    :cond_18
    move/from16 v17, v19

    .line 261
    .line 262
    :goto_16
    if-eqz v10, :cond_1a

    .line 263
    .line 264
    if-eqz v17, :cond_19

    .line 265
    .line 266
    const-wide/32 v15, 0x200000

    .line 267
    .line 268
    .line 269
    :goto_17
    or-long/2addr v2, v15

    .line 270
    goto :goto_18

    .line 271
    :cond_19
    const-wide/32 v15, 0x100000

    .line 272
    .line 273
    .line 274
    goto :goto_17

    .line 275
    :cond_1a
    :goto_18
    if-eqz v17, :cond_1b

    .line 276
    .line 277
    move/from16 v10, v18

    .line 278
    .line 279
    goto :goto_19

    .line 280
    :cond_1b
    move/from16 v10, v19

    .line 281
    .line 282
    :goto_19
    and-long/2addr v12, v2

    .line 283
    cmp-long v12, v12, v30

    .line 284
    .line 285
    if-eqz v12, :cond_1d

    .line 286
    .line 287
    if-eqz v22, :cond_1c

    .line 288
    .line 289
    move/from16 v18, v10

    .line 290
    .line 291
    :cond_1c
    move/from16 v10, v18

    .line 292
    .line 293
    goto :goto_1a

    .line 294
    :cond_1d
    move/from16 v10, v19

    .line 295
    .line 296
    :goto_1a
    and-long v15, v2, v32

    .line 297
    .line 298
    cmp-long v13, v15, v30

    .line 299
    .line 300
    if-eqz v13, :cond_1e

    .line 301
    .line 302
    iget-object v13, v1, Lq8/Dc;->X:Lcom/apple/android/music/settings/view/DividerView;

    .line 303
    .line 304
    invoke-virtual {v13, v5}, Landroid/view/View;->setVisibility(I)V

    .line 305
    .line 306
    .line 307
    :cond_1e
    and-long v15, v2, v26

    .line 308
    .line 309
    cmp-long v5, v15, v30

    .line 310
    .line 311
    if-eqz v5, :cond_1f

    .line 312
    .line 313
    iget-object v5, v1, Lq8/Dc;->Y:Lcom/apple/android/music/common/views/CustomTextButton;

    .line 314
    .line 315
    invoke-virtual {v5, v8}, Landroid/view/View;->setVisibility(I)V

    .line 316
    .line 317
    .line 318
    :cond_1f
    const-wide/16 v15, 0x84

    .line 319
    .line 320
    and-long/2addr v15, v2

    .line 321
    cmp-long v5, v15, v30

    .line 322
    .line 323
    if-eqz v5, :cond_20

    .line 324
    .line 325
    iget-object v5, v1, Lq8/Dc;->Z:Lcom/apple/android/music/common/views/Monogram;

    .line 326
    .line 327
    invoke-virtual {v5, v7}, Lcom/apple/android/music/common/views/Monogram;->setUserName(Ljava/lang/String;)V

    .line 328
    .line 329
    .line 330
    :cond_20
    if-eqz v12, :cond_21

    .line 331
    .line 332
    iget-object v5, v1, Lq8/Dc;->Z:Lcom/apple/android/music/common/views/Monogram;

    .line 333
    .line 334
    invoke-virtual {v5, v10}, Landroid/view/View;->setVisibility(I)V

    .line 335
    .line 336
    .line 337
    :cond_21
    and-long v7, v2, v28

    .line 338
    .line 339
    cmp-long v5, v7, v30

    .line 340
    .line 341
    if-eqz v5, :cond_22

    .line 342
    .line 343
    iget-object v5, v1, Lq8/Dc;->a0:Lcom/apple/android/music/common/CustomImageView;

    .line 344
    .line 345
    invoke-virtual {v5, v4}, Landroid/view/View;->setVisibility(I)V

    .line 346
    .line 347
    .line 348
    iget-object v4, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 349
    .line 350
    check-cast v4, Lq8/w0;

    .line 351
    .line 352
    iget-object v10, v1, Lq8/Dc;->a0:Lcom/apple/android/music/common/CustomImageView;

    .line 353
    .line 354
    sget-object v15, Lj7/a;->SQUARE_CENTER_CROP:Lj7/a;

    .line 355
    .line 356
    sget-object v16, Lcom/apple/android/music/i0;->CIRCLE:Lcom/apple/android/music/i0;

    .line 357
    .line 358
    move/from16 v19, v14

    .line 359
    .line 360
    const/4 v14, 0x0

    .line 361
    const/16 v17, 0x0

    .line 362
    .line 363
    const/4 v12, 0x0

    .line 364
    const/4 v13, 0x0

    .line 365
    const/16 v18, 0x25

    .line 366
    .line 367
    move/from16 v5, v19

    .line 368
    .line 369
    const/16 v19, 0x0

    .line 370
    .line 371
    move-object v7, v9

    .line 372
    move-object v9, v4

    .line 373
    move-object v4, v7

    .line 374
    move v7, v5

    .line 375
    move/from16 v5, v23

    .line 376
    .line 377
    invoke-static/range {v9 .. v19}, Lq8/G0;->n(Lq8/w0;Landroid/view/View;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;ZLj7/a;Lcom/apple/android/music/i0;Ljava/lang/Integer;IZ)V

    .line 378
    .line 379
    .line 380
    goto :goto_1b

    .line 381
    :cond_22
    move-object v4, v9

    .line 382
    move v7, v14

    .line 383
    move/from16 v5, v23

    .line 384
    .line 385
    :goto_1b
    and-long v8, v2, v20

    .line 386
    .line 387
    cmp-long v8, v8, v30

    .line 388
    .line 389
    if-eqz v8, :cond_23

    .line 390
    .line 391
    iget-object v8, v1, Lq8/Dc;->b0:Landroid/widget/ImageView;

    .line 392
    .line 393
    invoke-virtual {v8, v0}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 394
    .line 395
    .line 396
    iget-object v0, v1, Lq8/Dc;->b0:Landroid/widget/ImageView;

    .line 397
    .line 398
    invoke-virtual {v0, v5}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 399
    .line 400
    .line 401
    :cond_23
    and-long v8, v2, v24

    .line 402
    .line 403
    cmp-long v0, v8, v30

    .line 404
    .line 405
    if-eqz v0, :cond_24

    .line 406
    .line 407
    iget-object v0, v1, Lq8/Dc;->d0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 408
    .line 409
    invoke-static {v0, v6}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 410
    .line 411
    .line 412
    iget-object v0, v1, Lq8/Dc;->d0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 413
    .line 414
    invoke-virtual {v0, v7}, Landroid/view/View;->setVisibility(I)V

    .line 415
    .line 416
    .line 417
    :cond_24
    const-wide/16 v5, 0xa0

    .line 418
    .line 419
    and-long/2addr v2, v5

    .line 420
    cmp-long v0, v2, v30

    .line 421
    .line 422
    if-eqz v0, :cond_25

    .line 423
    .line 424
    iget-object v0, v1, Lq8/Dc;->e0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 425
    .line 426
    invoke-static {v0, v4}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 427
    .line 428
    .line 429
    :cond_25
    return-void

    .line 430
    :catchall_0
    move-exception v0

    .line 431
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 432
    throw v0
.end method

.method public final v()Z
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-wide v0, p0, Lq8/Ec;->m0:J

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
    const-wide/16 v0, 0x80

    .line 3
    .line 4
    :try_start_0
    iput-wide v0, p0, Lq8/Ec;->m0:J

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
