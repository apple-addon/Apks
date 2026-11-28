.class public final Lq8/N9;
.super Lq8/M9;
.source "MusicApp"


# static fields
.field public static final k0:Landroid/util/SparseIntArray;


# instance fields
.field public j0:J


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
    sput-object v0, Lq8/N9;->k0:Landroid/util/SparseIntArray;

    .line 7
    .line 8
    const v1, 0x7f0a0687

    .line 9
    .line 10
    .line 11
    const/4 v2, 0x6

    .line 12
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 13
    .line 14
    .line 15
    const v1, 0x7f0a06f0

    .line 16
    .line 17
    .line 18
    const/4 v2, 0x7

    .line 19
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 20
    .line 21
    .line 22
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
    iget-wide p1, p0, Lq8/N9;->j0:J

    .line 10
    .line 11
    const-wide/16 v0, 0x1

    .line 12
    .line 13
    or-long/2addr p1, v0

    .line 14
    iput-wide p1, p0, Lq8/N9;->j0:J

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
    const/16 v1, 0x189

    .line 3
    .line 4
    if-ne v1, p1, :cond_0

    .line 5
    .line 6
    check-cast p2, Ljava/lang/Boolean;

    .line 7
    .line 8
    iput-object p2, p0, Lq8/M9;->i0:Ljava/lang/Boolean;

    .line 9
    .line 10
    monitor-enter p0

    .line 11
    :try_start_0
    iget-wide p1, p0, Lq8/N9;->j0:J

    .line 12
    .line 13
    const-wide/16 v2, 0x2

    .line 14
    .line 15
    or-long/2addr p1, v2

    .line 16
    iput-wide p1, p0, Lq8/N9;->j0:J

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
    const/16 v1, 0x50

    .line 30
    .line 31
    if-ne v1, p1, :cond_1

    .line 32
    .line 33
    check-cast p2, Ljava/lang/String;

    .line 34
    .line 35
    iput-object p2, p0, Lq8/M9;->f0:Ljava/lang/String;

    .line 36
    .line 37
    monitor-enter p0

    .line 38
    :try_start_2
    iget-wide p1, p0, Lq8/N9;->j0:J

    .line 39
    .line 40
    const-wide/16 v2, 0x4

    .line 41
    .line 42
    or-long/2addr p1, v2

    .line 43
    iput-wide p1, p0, Lq8/N9;->j0:J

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
    const/16 v1, 0xd0

    .line 57
    .line 58
    if-ne v1, p1, :cond_2

    .line 59
    .line 60
    check-cast p2, Ljava/lang/Boolean;

    .line 61
    .line 62
    iput-object p2, p0, Lq8/M9;->h0:Ljava/lang/Boolean;

    .line 63
    .line 64
    monitor-enter p0

    .line 65
    :try_start_4
    iget-wide p1, p0, Lq8/N9;->j0:J

    .line 66
    .line 67
    const-wide/16 v2, 0x8

    .line 68
    .line 69
    or-long/2addr p1, v2

    .line 70
    iput-wide p1, p0, Lq8/N9;->j0:J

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
    const/16 v1, 0x87

    .line 84
    .line 85
    if-ne v1, p1, :cond_3

    .line 86
    .line 87
    check-cast p2, Landroid/text/SpannableString;

    .line 88
    .line 89
    iput-object p2, p0, Lq8/M9;->g0:Landroid/text/SpannableString;

    .line 90
    .line 91
    monitor-enter p0

    .line 92
    :try_start_6
    iget-wide p1, p0, Lq8/N9;->j0:J

    .line 93
    .line 94
    const-wide/16 v2, 0x10

    .line 95
    .line 96
    or-long/2addr p1, v2

    .line 97
    iput-wide p1, p0, Lq8/N9;->j0:J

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
    const/16 v1, 0x83

    .line 111
    .line 112
    if-ne v1, p1, :cond_4

    .line 113
    .line 114
    check-cast p2, Ljava/lang/Integer;

    .line 115
    .line 116
    iput-object p2, p0, Lq8/M9;->e0:Ljava/lang/Integer;

    .line 117
    .line 118
    monitor-enter p0

    .line 119
    :try_start_8
    iget-wide p1, p0, Lq8/N9;->j0:J

    .line 120
    .line 121
    const-wide/16 v2, 0x20

    .line 122
    .line 123
    or-long/2addr p1, v2

    .line 124
    iput-wide p1, p0, Lq8/N9;->j0:J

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
    iput-object p2, p0, Lq8/M9;->d0:Ljava/lang/String;

    .line 144
    .line 145
    monitor-enter p0

    .line 146
    :try_start_a
    iget-wide p1, p0, Lq8/N9;->j0:J

    .line 147
    .line 148
    const-wide/16 v2, 0x40

    .line 149
    .line 150
    or-long/2addr p1, v2

    .line 151
    iput-wide p1, p0, Lq8/N9;->j0:J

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
    const/4 v1, 0x0

    .line 165
    const/16 v2, 0xbf

    .line 166
    .line 167
    if-ne v2, p1, :cond_6

    .line 168
    .line 169
    check-cast p2, Landroidx/lifecycle/H;

    .line 170
    .line 171
    invoke-virtual {p0, v1, p2}, Landroidx/databinding/ViewDataBinding;->m0(ILandroidx/lifecycle/H;)V

    .line 172
    .line 173
    .line 174
    iput-object p2, p0, Lq8/M9;->c0:Landroidx/lifecycle/H;

    .line 175
    .line 176
    monitor-enter p0

    .line 177
    :try_start_c
    iget-wide p1, p0, Lq8/N9;->j0:J

    .line 178
    .line 179
    const-wide/16 v3, 0x1

    .line 180
    .line 181
    or-long/2addr p1, v3

    .line 182
    iput-wide p1, p0, Lq8/N9;->j0:J

    .line 183
    .line 184
    monitor-exit p0
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_6

    .line 185
    invoke-virtual {p0, v2}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 186
    .line 187
    .line 188
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 189
    .line 190
    .line 191
    return v0

    .line 192
    :catchall_6
    move-exception p1

    .line 193
    :try_start_d
    monitor-exit p0
    :try_end_d
    .catchall {:try_start_d .. :try_end_d} :catchall_6

    .line 194
    throw p1

    .line 195
    :cond_6
    return v1
.end method

.method public final l()V
    .locals 34

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v2, v1, Lq8/N9;->j0:J

    .line 5
    .line 6
    const-wide/16 v4, 0x0

    .line 7
    .line 8
    iput-wide v4, v1, Lq8/N9;->j0:J

    .line 9
    .line 10
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    iget-object v0, v1, Lq8/M9;->i0:Ljava/lang/Boolean;

    .line 12
    .line 13
    iget-object v10, v1, Lq8/M9;->f0:Ljava/lang/String;

    .line 14
    .line 15
    iget-object v6, v1, Lq8/M9;->h0:Ljava/lang/Boolean;

    .line 16
    .line 17
    iget-object v7, v1, Lq8/M9;->g0:Landroid/text/SpannableString;

    .line 18
    .line 19
    iget-object v8, v1, Lq8/M9;->e0:Ljava/lang/Integer;

    .line 20
    .line 21
    iget-object v9, v1, Lq8/M9;->d0:Ljava/lang/String;

    .line 22
    .line 23
    iget-object v11, v1, Lq8/M9;->c0:Landroidx/lifecycle/H;

    .line 24
    .line 25
    const-wide/16 v17, 0x82

    .line 26
    .line 27
    and-long v12, v2, v17

    .line 28
    .line 29
    cmp-long v12, v12, v4

    .line 30
    .line 31
    const/16 v13, 0x8

    .line 32
    .line 33
    const/4 v14, 0x0

    .line 34
    if-eqz v12, :cond_3

    .line 35
    .line 36
    invoke-static {v0}, Landroidx/databinding/ViewDataBinding;->f0(Ljava/lang/Boolean;)Z

    .line 37
    .line 38
    .line 39
    move-result v0

    .line 40
    if-eqz v12, :cond_1

    .line 41
    .line 42
    if-eqz v0, :cond_0

    .line 43
    .line 44
    const-wide/16 v15, 0x2000

    .line 45
    .line 46
    :goto_0
    or-long/2addr v2, v15

    .line 47
    goto :goto_1

    .line 48
    :cond_0
    const-wide/16 v15, 0x1000

    .line 49
    .line 50
    goto :goto_0

    .line 51
    :cond_1
    :goto_1
    if-eqz v0, :cond_2

    .line 52
    .line 53
    goto :goto_2

    .line 54
    :cond_2
    move v0, v13

    .line 55
    goto :goto_3

    .line 56
    :cond_3
    :goto_2
    move v0, v14

    .line 57
    :goto_3
    const-wide/16 v15, 0xa5

    .line 58
    .line 59
    and-long v19, v2, v15

    .line 60
    .line 61
    cmp-long v12, v19, v4

    .line 62
    .line 63
    const-wide/32 v19, 0x8000

    .line 64
    .line 65
    .line 66
    move-wide/from16 v21, v4

    .line 67
    .line 68
    const/4 v4, 0x1

    .line 69
    if-eqz v12, :cond_b

    .line 70
    .line 71
    invoke-static {v8}, Landroidx/databinding/ViewDataBinding;->e0(Ljava/lang/Integer;)I

    .line 72
    .line 73
    .line 74
    move-result v8

    .line 75
    if-eqz v11, :cond_4

    .line 76
    .line 77
    invoke-virtual {v11}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 78
    .line 79
    .line 80
    move-result-object v11

    .line 81
    check-cast v11, [Ljava/lang/String;

    .line 82
    .line 83
    goto :goto_4

    .line 84
    :cond_4
    const/4 v11, 0x0

    .line 85
    :goto_4
    if-eqz v11, :cond_5

    .line 86
    .line 87
    array-length v5, v11

    .line 88
    goto :goto_5

    .line 89
    :cond_5
    move v5, v14

    .line 90
    :goto_5
    if-le v5, v4, :cond_6

    .line 91
    .line 92
    move/from16 v23, v4

    .line 93
    .line 94
    goto :goto_6

    .line 95
    :cond_6
    move/from16 v23, v14

    .line 96
    .line 97
    :goto_6
    if-ne v5, v4, :cond_7

    .line 98
    .line 99
    move v5, v4

    .line 100
    goto :goto_7

    .line 101
    :cond_7
    move v5, v14

    .line 102
    :goto_7
    if-eqz v12, :cond_9

    .line 103
    .line 104
    if-eqz v23, :cond_8

    .line 105
    .line 106
    const-wide/16 v24, 0x200

    .line 107
    .line 108
    :goto_8
    or-long v2, v2, v24

    .line 109
    .line 110
    goto :goto_9

    .line 111
    :cond_8
    const-wide/16 v24, 0x100

    .line 112
    .line 113
    goto :goto_8

    .line 114
    :cond_9
    :goto_9
    and-long v24, v2, v15

    .line 115
    .line 116
    cmp-long v12, v24, v21

    .line 117
    .line 118
    if-eqz v12, :cond_c

    .line 119
    .line 120
    if-eqz v5, :cond_a

    .line 121
    .line 122
    or-long v2, v2, v19

    .line 123
    .line 124
    goto :goto_a

    .line 125
    :cond_a
    const-wide/16 v24, 0x4000

    .line 126
    .line 127
    or-long v2, v2, v24

    .line 128
    .line 129
    goto :goto_a

    .line 130
    :cond_b
    move v5, v14

    .line 131
    move v8, v5

    .line 132
    move/from16 v23, v8

    .line 133
    .line 134
    const/4 v11, 0x0

    .line 135
    :cond_c
    :goto_a
    const-wide/16 v24, 0x88

    .line 136
    .line 137
    and-long v26, v2, v24

    .line 138
    .line 139
    cmp-long v12, v26, v21

    .line 140
    .line 141
    if-eqz v12, :cond_d

    .line 142
    .line 143
    invoke-static {v6}, Landroidx/databinding/ViewDataBinding;->f0(Ljava/lang/Boolean;)Z

    .line 144
    .line 145
    .line 146
    move-result v6

    .line 147
    goto :goto_b

    .line 148
    :cond_d
    move v6, v14

    .line 149
    :goto_b
    const-wide/16 v26, 0x90

    .line 150
    .line 151
    and-long v28, v2, v26

    .line 152
    .line 153
    cmp-long v12, v28, v21

    .line 154
    .line 155
    if-eqz v12, :cond_12

    .line 156
    .line 157
    if-nez v7, :cond_e

    .line 158
    .line 159
    goto :goto_c

    .line 160
    :cond_e
    move v4, v14

    .line 161
    :goto_c
    if-eqz v12, :cond_10

    .line 162
    .line 163
    if-eqz v4, :cond_f

    .line 164
    .line 165
    const-wide/16 v28, 0x800

    .line 166
    .line 167
    :goto_d
    or-long v2, v2, v28

    .line 168
    .line 169
    goto :goto_e

    .line 170
    :cond_f
    const-wide/16 v28, 0x400

    .line 171
    .line 172
    goto :goto_d

    .line 173
    :cond_10
    :goto_e
    if-eqz v4, :cond_11

    .line 174
    .line 175
    goto :goto_f

    .line 176
    :cond_11
    move v13, v14

    .line 177
    :goto_f
    move v4, v13

    .line 178
    goto :goto_10

    .line 179
    :cond_12
    move v4, v14

    .line 180
    :goto_10
    const-wide/16 v12, 0xc0

    .line 181
    .line 182
    and-long/2addr v12, v2

    .line 183
    cmp-long v28, v12, v21

    .line 184
    .line 185
    and-long v12, v2, v15

    .line 186
    .line 187
    cmp-long v12, v12, v21

    .line 188
    .line 189
    if-eqz v12, :cond_13

    .line 190
    .line 191
    if-eqz v23, :cond_13

    .line 192
    .line 193
    move-object v13, v11

    .line 194
    goto :goto_11

    .line 195
    :cond_13
    const/4 v13, 0x0

    .line 196
    :goto_11
    and-long v14, v2, v19

    .line 197
    .line 198
    cmp-long v14, v14, v21

    .line 199
    .line 200
    if-eqz v14, :cond_14

    .line 201
    .line 202
    if-eqz v11, :cond_14

    .line 203
    .line 204
    invoke-static {v11}, Landroidx/databinding/ViewDataBinding;->r([Ljava/lang/Object;)Ljava/lang/Object;

    .line 205
    .line 206
    .line 207
    move-result-object v11

    .line 208
    check-cast v11, Ljava/lang/String;

    .line 209
    .line 210
    goto :goto_12

    .line 211
    :cond_14
    const/4 v11, 0x0

    .line 212
    :goto_12
    if-eqz v12, :cond_15

    .line 213
    .line 214
    if-eqz v5, :cond_15

    .line 215
    .line 216
    move-object v5, v11

    .line 217
    goto :goto_13

    .line 218
    :cond_15
    const/4 v5, 0x0

    .line 219
    :goto_13
    if-eqz v12, :cond_16

    .line 220
    .line 221
    iget-object v11, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 222
    .line 223
    check-cast v11, Lq8/w0;

    .line 224
    .line 225
    move-object v12, v7

    .line 226
    iget-object v7, v1, Lq8/M9;->X:Lcom/apple/android/music/common/CustomImageView;

    .line 227
    .line 228
    move-object v14, v12

    .line 229
    sget-object v12, Lj7/a;->BOUNDED_BOX:Lj7/a;

    .line 230
    .line 231
    move-object v15, v9

    .line 232
    move-object v9, v13

    .line 233
    sget-object v13, Lcom/apple/android/music/i0;->SQUARE:Lcom/apple/android/music/i0;

    .line 234
    .line 235
    move/from16 v16, v6

    .line 236
    .line 237
    move-object v6, v11

    .line 238
    const/4 v11, 0x0

    .line 239
    move-object/from16 v19, v14

    .line 240
    .line 241
    const/4 v14, 0x0

    .line 242
    move/from16 v20, v16

    .line 243
    .line 244
    const/16 v16, 0x0

    .line 245
    .line 246
    move/from16 v30, v8

    .line 247
    .line 248
    move-object v8, v5

    .line 249
    move-object/from16 v5, v19

    .line 250
    .line 251
    move-object/from16 v31, v15

    .line 252
    .line 253
    move/from16 v15, v30

    .line 254
    .line 255
    move-wide/from16 v32, v2

    .line 256
    .line 257
    move-object/from16 v2, v31

    .line 258
    .line 259
    move/from16 v3, v20

    .line 260
    .line 261
    move-wide/from16 v19, v32

    .line 262
    .line 263
    invoke-static/range {v6 .. v16}, Lq8/G0;->n(Lq8/w0;Landroid/view/View;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;ZLj7/a;Lcom/apple/android/music/i0;Ljava/lang/Integer;IZ)V

    .line 264
    .line 265
    .line 266
    goto :goto_14

    .line 267
    :cond_16
    move-wide/from16 v19, v2

    .line 268
    .line 269
    move v3, v6

    .line 270
    move-object v5, v7

    .line 271
    move-object v2, v9

    .line 272
    :goto_14
    and-long v6, v19, v24

    .line 273
    .line 274
    cmp-long v6, v6, v21

    .line 275
    .line 276
    if-eqz v6, :cond_17

    .line 277
    .line 278
    iget-object v6, v1, Lq8/M9;->Y:Lcom/apple/android/music/common/views/CustomTextButton;

    .line 279
    .line 280
    invoke-virtual {v6, v3}, Landroid/view/View;->setEnabled(Z)V

    .line 281
    .line 282
    .line 283
    iget-object v6, v1, Lq8/M9;->Z:Lcom/apple/android/music/common/views/CustomTextButton;

    .line 284
    .line 285
    invoke-virtual {v6, v3}, Landroid/view/View;->setEnabled(Z)V

    .line 286
    .line 287
    .line 288
    :cond_17
    and-long v6, v19, v17

    .line 289
    .line 290
    cmp-long v3, v6, v21

    .line 291
    .line 292
    if-eqz v3, :cond_18

    .line 293
    .line 294
    iget-object v3, v1, Lq8/M9;->Y:Lcom/apple/android/music/common/views/CustomTextButton;

    .line 295
    .line 296
    invoke-virtual {v3, v0}, Landroid/view/View;->setVisibility(I)V

    .line 297
    .line 298
    .line 299
    iget-object v3, v1, Lq8/M9;->Z:Lcom/apple/android/music/common/views/CustomTextButton;

    .line 300
    .line 301
    invoke-virtual {v3, v0}, Landroid/view/View;->setVisibility(I)V

    .line 302
    .line 303
    .line 304
    :cond_18
    and-long v6, v19, v26

    .line 305
    .line 306
    cmp-long v0, v6, v21

    .line 307
    .line 308
    if-eqz v0, :cond_19

    .line 309
    .line 310
    iget-object v0, v1, Lq8/M9;->a0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 311
    .line 312
    invoke-static {v0, v5}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 313
    .line 314
    .line 315
    iget-object v0, v1, Lq8/M9;->a0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 316
    .line 317
    invoke-virtual {v0, v4}, Landroid/view/View;->setVisibility(I)V

    .line 318
    .line 319
    .line 320
    :cond_19
    if-eqz v28, :cond_1a

    .line 321
    .line 322
    iget-object v0, v1, Lq8/M9;->b0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 323
    .line 324
    invoke-static {v0, v2}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 325
    .line 326
    .line 327
    :cond_1a
    return-void

    .line 328
    :catchall_0
    move-exception v0

    .line 329
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 330
    throw v0
.end method

.method public final v()Z
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-wide v0, p0, Lq8/N9;->j0:J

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
    iput-wide v0, p0, Lq8/N9;->j0:J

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
