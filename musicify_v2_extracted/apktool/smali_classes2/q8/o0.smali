.class public final Lq8/o0;
.super Lq8/n0;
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
    sput-object v0, Lq8/o0;->n0:Landroid/util/SparseIntArray;

    .line 7
    .line 8
    const v1, 0x7f0a0ad1

    .line 9
    .line 10
    .line 11
    const/4 v2, 0x6

    .line 12
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 13
    .line 14
    .line 15
    const v1, 0x7f0a030c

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
    iget-wide p1, p0, Lq8/o0;->m0:J

    .line 10
    .line 11
    const-wide/16 v0, 0x1

    .line 12
    .line 13
    or-long/2addr p1, v0

    .line 14
    iput-wide p1, p0, Lq8/o0;->m0:J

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
    const/16 v0, 0xcd

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-ne v0, p1, :cond_0

    .line 5
    .line 6
    check-cast p2, Ljava/lang/Boolean;

    .line 7
    .line 8
    return v1

    .line 9
    :cond_0
    const/16 v0, 0x1a8

    .line 10
    .line 11
    if-ne v0, p1, :cond_1

    .line 12
    .line 13
    check-cast p2, Ljava/lang/String;

    .line 14
    .line 15
    iput-object p2, p0, Lq8/n0;->i0:Ljava/lang/String;

    .line 16
    .line 17
    monitor-enter p0

    .line 18
    :try_start_0
    iget-wide p1, p0, Lq8/o0;->m0:J

    .line 19
    .line 20
    const-wide/16 v2, 0x4

    .line 21
    .line 22
    or-long/2addr p1, v2

    .line 23
    iput-wide p1, p0, Lq8/o0;->m0:J

    .line 24
    .line 25
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 26
    invoke-virtual {p0, v0}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 30
    .line 31
    .line 32
    return v1

    .line 33
    :catchall_0
    move-exception p1

    .line 34
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 35
    throw p1

    .line 36
    :cond_1
    const/16 v0, 0x143

    .line 37
    .line 38
    if-ne v0, p1, :cond_2

    .line 39
    .line 40
    check-cast p2, Ljava/lang/Integer;

    .line 41
    .line 42
    iput-object p2, p0, Lq8/n0;->g0:Ljava/lang/Integer;

    .line 43
    .line 44
    monitor-enter p0

    .line 45
    :try_start_2
    iget-wide p1, p0, Lq8/o0;->m0:J

    .line 46
    .line 47
    const-wide/16 v2, 0x8

    .line 48
    .line 49
    or-long/2addr p1, v2

    .line 50
    iput-wide p1, p0, Lq8/o0;->m0:J

    .line 51
    .line 52
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 53
    invoke-virtual {p0, v0}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 54
    .line 55
    .line 56
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 57
    .line 58
    .line 59
    return v1

    .line 60
    :catchall_1
    move-exception p1

    .line 61
    :try_start_3
    monitor-exit p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 62
    throw p1

    .line 63
    :cond_2
    const/16 v0, 0xfc

    .line 64
    .line 65
    if-ne v0, p1, :cond_3

    .line 66
    .line 67
    check-cast p2, Ljava/lang/Boolean;

    .line 68
    .line 69
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 70
    .line 71
    .line 72
    move-result p1

    .line 73
    iput-boolean p1, p0, Lq8/n0;->j0:Z

    .line 74
    .line 75
    monitor-enter p0

    .line 76
    :try_start_4
    iget-wide p1, p0, Lq8/o0;->m0:J

    .line 77
    .line 78
    const-wide/16 v2, 0x10

    .line 79
    .line 80
    or-long/2addr p1, v2

    .line 81
    iput-wide p1, p0, Lq8/o0;->m0:J

    .line 82
    .line 83
    monitor-exit p0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 84
    invoke-virtual {p0, v0}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 85
    .line 86
    .line 87
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 88
    .line 89
    .line 90
    return v1

    .line 91
    :catchall_2
    move-exception p1

    .line 92
    :try_start_5
    monitor-exit p0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    .line 93
    throw p1

    .line 94
    :cond_3
    const/16 v0, 0x1a

    .line 95
    .line 96
    if-ne v0, p1, :cond_4

    .line 97
    .line 98
    check-cast p2, Ljava/lang/Integer;

    .line 99
    .line 100
    iput-object p2, p0, Lq8/n0;->f0:Ljava/lang/Integer;

    .line 101
    .line 102
    monitor-enter p0

    .line 103
    :try_start_6
    iget-wide p1, p0, Lq8/o0;->m0:J

    .line 104
    .line 105
    const-wide/16 v2, 0x20

    .line 106
    .line 107
    or-long/2addr p1, v2

    .line 108
    iput-wide p1, p0, Lq8/o0;->m0:J

    .line 109
    .line 110
    monitor-exit p0
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_3

    .line 111
    invoke-virtual {p0, v0}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 112
    .line 113
    .line 114
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 115
    .line 116
    .line 117
    return v1

    .line 118
    :catchall_3
    move-exception p1

    .line 119
    :try_start_7
    monitor-exit p0
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_3

    .line 120
    throw p1

    .line 121
    :cond_4
    const/16 v0, 0x135

    .line 122
    .line 123
    if-ne v0, p1, :cond_5

    .line 124
    .line 125
    check-cast p2, Ljava/lang/String;

    .line 126
    .line 127
    iput-object p2, p0, Lq8/n0;->k0:Ljava/lang/String;

    .line 128
    .line 129
    monitor-enter p0

    .line 130
    :try_start_8
    iget-wide p1, p0, Lq8/o0;->m0:J

    .line 131
    .line 132
    const-wide/16 v2, 0x40

    .line 133
    .line 134
    or-long/2addr p1, v2

    .line 135
    iput-wide p1, p0, Lq8/o0;->m0:J

    .line 136
    .line 137
    monitor-exit p0
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_4

    .line 138
    invoke-virtual {p0, v0}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 139
    .line 140
    .line 141
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 142
    .line 143
    .line 144
    return v1

    .line 145
    :catchall_4
    move-exception p1

    .line 146
    :try_start_9
    monitor-exit p0
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_4

    .line 147
    throw p1

    .line 148
    :cond_5
    const/16 v0, 0x1b9

    .line 149
    .line 150
    if-ne v0, p1, :cond_6

    .line 151
    .line 152
    check-cast p2, Ljava/lang/String;

    .line 153
    .line 154
    iput-object p2, p0, Lq8/n0;->h0:Ljava/lang/String;

    .line 155
    .line 156
    monitor-enter p0

    .line 157
    :try_start_a
    iget-wide p1, p0, Lq8/o0;->m0:J

    .line 158
    .line 159
    const-wide/16 v2, 0x80

    .line 160
    .line 161
    or-long/2addr p1, v2

    .line 162
    iput-wide p1, p0, Lq8/o0;->m0:J

    .line 163
    .line 164
    monitor-exit p0
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_5

    .line 165
    invoke-virtual {p0, v0}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 166
    .line 167
    .line 168
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 169
    .line 170
    .line 171
    return v1

    .line 172
    :catchall_5
    move-exception p1

    .line 173
    :try_start_b
    monitor-exit p0
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_5

    .line 174
    throw p1

    .line 175
    :cond_6
    const/16 v0, 0xf5

    .line 176
    .line 177
    if-ne v0, p1, :cond_7

    .line 178
    .line 179
    check-cast p2, Ljava/lang/Boolean;

    .line 180
    .line 181
    iput-object p2, p0, Lq8/n0;->l0:Ljava/lang/Boolean;

    .line 182
    .line 183
    monitor-enter p0

    .line 184
    :try_start_c
    iget-wide p1, p0, Lq8/o0;->m0:J

    .line 185
    .line 186
    const-wide/16 v2, 0x100

    .line 187
    .line 188
    or-long/2addr p1, v2

    .line 189
    iput-wide p1, p0, Lq8/o0;->m0:J

    .line 190
    .line 191
    monitor-exit p0
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_6

    .line 192
    invoke-virtual {p0, v0}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 193
    .line 194
    .line 195
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 196
    .line 197
    .line 198
    return v1

    .line 199
    :catchall_6
    move-exception p1

    .line 200
    :try_start_d
    monitor-exit p0
    :try_end_d
    .catchall {:try_start_d .. :try_end_d} :catchall_6

    .line 201
    throw p1

    .line 202
    :cond_7
    const/4 v0, 0x0

    .line 203
    const/16 v2, 0xbf

    .line 204
    .line 205
    if-ne v2, p1, :cond_8

    .line 206
    .line 207
    check-cast p2, Landroidx/lifecycle/H;

    .line 208
    .line 209
    invoke-virtual {p0, v0, p2}, Landroidx/databinding/ViewDataBinding;->m0(ILandroidx/lifecycle/H;)V

    .line 210
    .line 211
    .line 212
    iput-object p2, p0, Lq8/n0;->e0:Landroidx/lifecycle/H;

    .line 213
    .line 214
    monitor-enter p0

    .line 215
    :try_start_e
    iget-wide p1, p0, Lq8/o0;->m0:J

    .line 216
    .line 217
    const-wide/16 v3, 0x1

    .line 218
    .line 219
    or-long/2addr p1, v3

    .line 220
    iput-wide p1, p0, Lq8/o0;->m0:J

    .line 221
    .line 222
    monitor-exit p0
    :try_end_e
    .catchall {:try_start_e .. :try_end_e} :catchall_7

    .line 223
    invoke-virtual {p0, v2}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 224
    .line 225
    .line 226
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 227
    .line 228
    .line 229
    return v1

    .line 230
    :catchall_7
    move-exception p1

    .line 231
    :try_start_f
    monitor-exit p0
    :try_end_f
    .catchall {:try_start_f .. :try_end_f} :catchall_7

    .line 232
    throw p1

    .line 233
    :cond_8
    return v0
.end method

.method public final l()V
    .locals 31

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v2, v1, Lq8/o0;->m0:J

    .line 5
    .line 6
    const-wide/16 v4, 0x0

    .line 7
    .line 8
    iput-wide v4, v1, Lq8/o0;->m0:J

    .line 9
    .line 10
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    iget-object v0, v1, Lq8/n0;->i0:Ljava/lang/String;

    .line 12
    .line 13
    iget-object v13, v1, Lq8/n0;->g0:Ljava/lang/Integer;

    .line 14
    .line 15
    iget-boolean v6, v1, Lq8/n0;->j0:Z

    .line 16
    .line 17
    iget-object v7, v1, Lq8/n0;->f0:Ljava/lang/Integer;

    .line 18
    .line 19
    iget-object v8, v1, Lq8/n0;->k0:Ljava/lang/String;

    .line 20
    .line 21
    iget-object v9, v1, Lq8/n0;->h0:Ljava/lang/String;

    .line 22
    .line 23
    iget-object v10, v1, Lq8/n0;->l0:Ljava/lang/Boolean;

    .line 24
    .line 25
    iget-object v11, v1, Lq8/n0;->e0:Landroidx/lifecycle/H;

    .line 26
    .line 27
    const-wide/16 v14, 0x204

    .line 28
    .line 29
    and-long v16, v2, v14

    .line 30
    .line 31
    cmp-long v12, v16, v4

    .line 32
    .line 33
    move-wide/from16 v17, v4

    .line 34
    .line 35
    const/4 v4, 0x1

    .line 36
    if-eqz v12, :cond_4

    .line 37
    .line 38
    if-nez v0, :cond_0

    .line 39
    .line 40
    move/from16 v16, v4

    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_0
    const/16 v16, 0x0

    .line 44
    .line 45
    :goto_0
    if-eqz v12, :cond_2

    .line 46
    .line 47
    if-eqz v16, :cond_1

    .line 48
    .line 49
    const-wide/32 v19, 0x8000

    .line 50
    .line 51
    .line 52
    :goto_1
    or-long v2, v2, v19

    .line 53
    .line 54
    goto :goto_2

    .line 55
    :cond_1
    const-wide/16 v19, 0x4000

    .line 56
    .line 57
    goto :goto_1

    .line 58
    :cond_2
    :goto_2
    if-eqz v16, :cond_3

    .line 59
    .line 60
    const/4 v12, 0x2

    .line 61
    goto :goto_3

    .line 62
    :cond_3
    move v12, v4

    .line 63
    goto :goto_3

    .line 64
    :cond_4
    const/4 v12, 0x0

    .line 65
    :goto_3
    const-wide/16 v19, 0x209

    .line 66
    .line 67
    and-long v21, v2, v19

    .line 68
    .line 69
    cmp-long v16, v21, v17

    .line 70
    .line 71
    const-wide/32 v21, 0x20000

    .line 72
    .line 73
    .line 74
    const/16 v23, 0x0

    .line 75
    .line 76
    if-eqz v16, :cond_c

    .line 77
    .line 78
    if-eqz v11, :cond_5

    .line 79
    .line 80
    invoke-virtual {v11}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 81
    .line 82
    .line 83
    move-result-object v11

    .line 84
    check-cast v11, [Ljava/lang/String;

    .line 85
    .line 86
    goto :goto_4

    .line 87
    :cond_5
    move-object/from16 v11, v23

    .line 88
    .line 89
    :goto_4
    if-eqz v11, :cond_6

    .line 90
    .line 91
    array-length v5, v11

    .line 92
    goto :goto_5

    .line 93
    :cond_6
    const/4 v5, 0x0

    .line 94
    :goto_5
    if-le v5, v4, :cond_7

    .line 95
    .line 96
    move/from16 v24, v4

    .line 97
    .line 98
    goto :goto_6

    .line 99
    :cond_7
    const/16 v24, 0x0

    .line 100
    .line 101
    :goto_6
    if-ne v5, v4, :cond_8

    .line 102
    .line 103
    goto :goto_7

    .line 104
    :cond_8
    const/4 v4, 0x0

    .line 105
    :goto_7
    if-eqz v16, :cond_a

    .line 106
    .line 107
    if-eqz v24, :cond_9

    .line 108
    .line 109
    const-wide/16 v25, 0x800

    .line 110
    .line 111
    :goto_8
    or-long v2, v2, v25

    .line 112
    .line 113
    goto :goto_9

    .line 114
    :cond_9
    const-wide/16 v25, 0x400

    .line 115
    .line 116
    goto :goto_8

    .line 117
    :cond_a
    :goto_9
    and-long v25, v2, v19

    .line 118
    .line 119
    cmp-long v5, v25, v17

    .line 120
    .line 121
    if-eqz v5, :cond_d

    .line 122
    .line 123
    if-eqz v4, :cond_b

    .line 124
    .line 125
    or-long v2, v2, v21

    .line 126
    .line 127
    goto :goto_a

    .line 128
    :cond_b
    const-wide/32 v25, 0x10000

    .line 129
    .line 130
    .line 131
    or-long v2, v2, v25

    .line 132
    .line 133
    goto :goto_a

    .line 134
    :cond_c
    move-object/from16 v11, v23

    .line 135
    .line 136
    const/4 v4, 0x0

    .line 137
    const/16 v24, 0x0

    .line 138
    .line 139
    :cond_d
    :goto_a
    const-wide/16 v25, 0x220

    .line 140
    .line 141
    and-long v27, v2, v25

    .line 142
    .line 143
    cmp-long v5, v27, v17

    .line 144
    .line 145
    if-eqz v5, :cond_e

    .line 146
    .line 147
    invoke-static {v7}, Landroidx/databinding/ViewDataBinding;->e0(Ljava/lang/Integer;)I

    .line 148
    .line 149
    .line 150
    move-result v5

    .line 151
    goto :goto_b

    .line 152
    :cond_e
    const/4 v5, 0x0

    .line 153
    :goto_b
    const-wide/16 v27, 0x300

    .line 154
    .line 155
    and-long v29, v2, v27

    .line 156
    .line 157
    cmp-long v7, v29, v17

    .line 158
    .line 159
    if-eqz v7, :cond_12

    .line 160
    .line 161
    invoke-static {v10}, Landroidx/databinding/ViewDataBinding;->f0(Ljava/lang/Boolean;)Z

    .line 162
    .line 163
    .line 164
    move-result v10

    .line 165
    if-eqz v7, :cond_10

    .line 166
    .line 167
    if-eqz v10, :cond_f

    .line 168
    .line 169
    const-wide/16 v29, 0x2000

    .line 170
    .line 171
    :goto_c
    or-long v2, v2, v29

    .line 172
    .line 173
    goto :goto_d

    .line 174
    :cond_f
    const-wide/16 v29, 0x1000

    .line 175
    .line 176
    goto :goto_c

    .line 177
    :cond_10
    :goto_d
    iget-object v7, v1, Lq8/n0;->X:Lcom/apple/android/music/common/views/CustomTextView;

    .line 178
    .line 179
    if-eqz v10, :cond_11

    .line 180
    .line 181
    const v10, 0x7f0603f2

    .line 182
    .line 183
    .line 184
    :goto_e
    invoke-static {v7, v10}, Landroidx/databinding/ViewDataBinding;->p(Landroid/view/View;I)I

    .line 185
    .line 186
    .line 187
    move-result v7

    .line 188
    goto :goto_f

    .line 189
    :cond_11
    const v10, 0x7f060081

    .line 190
    .line 191
    .line 192
    goto :goto_e

    .line 193
    :cond_12
    const/4 v7, 0x0

    .line 194
    :goto_f
    and-long v19, v2, v19

    .line 195
    .line 196
    cmp-long v10, v19, v17

    .line 197
    .line 198
    if-eqz v10, :cond_13

    .line 199
    .line 200
    if-eqz v24, :cond_13

    .line 201
    .line 202
    move-object/from16 v16, v11

    .line 203
    .line 204
    goto :goto_10

    .line 205
    :cond_13
    move-object/from16 v16, v23

    .line 206
    .line 207
    :goto_10
    and-long v19, v2, v21

    .line 208
    .line 209
    cmp-long v19, v19, v17

    .line 210
    .line 211
    if-eqz v19, :cond_14

    .line 212
    .line 213
    if-eqz v11, :cond_14

    .line 214
    .line 215
    invoke-static {v11}, Landroidx/databinding/ViewDataBinding;->r([Ljava/lang/Object;)Ljava/lang/Object;

    .line 216
    .line 217
    .line 218
    move-result-object v11

    .line 219
    check-cast v11, Ljava/lang/String;

    .line 220
    .line 221
    goto :goto_11

    .line 222
    :cond_14
    move-object/from16 v11, v23

    .line 223
    .line 224
    :goto_11
    if-eqz v10, :cond_15

    .line 225
    .line 226
    if-eqz v4, :cond_15

    .line 227
    .line 228
    move-object/from16 v23, v11

    .line 229
    .line 230
    :cond_15
    and-long/2addr v14, v2

    .line 231
    cmp-long v4, v14, v17

    .line 232
    .line 233
    if-eqz v4, :cond_17

    .line 234
    .line 235
    sget v4, Landroidx/databinding/ViewDataBinding;->L:I

    .line 236
    .line 237
    const/16 v11, 0x10

    .line 238
    .line 239
    if-lt v4, v11, :cond_16

    .line 240
    .line 241
    iget-object v4, v1, Lq8/n0;->X:Lcom/apple/android/music/common/views/CustomTextView;

    .line 242
    .line 243
    invoke-virtual {v4, v12}, Landroid/view/View;->setImportantForAccessibility(I)V

    .line 244
    .line 245
    .line 246
    :cond_16
    iget-object v4, v1, Lq8/n0;->X:Lcom/apple/android/music/common/views/CustomTextView;

    .line 247
    .line 248
    invoke-static {v4, v0}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 249
    .line 250
    .line 251
    :cond_17
    and-long v11, v2, v27

    .line 252
    .line 253
    cmp-long v0, v11, v17

    .line 254
    .line 255
    if-eqz v0, :cond_18

    .line 256
    .line 257
    iget-object v0, v1, Lq8/n0;->X:Lcom/apple/android/music/common/views/CustomTextView;

    .line 258
    .line 259
    invoke-virtual {v0, v7}, Landroid/widget/TextView;->setTextColor(I)V

    .line 260
    .line 261
    .line 262
    :cond_18
    and-long v11, v2, v25

    .line 263
    .line 264
    cmp-long v0, v11, v17

    .line 265
    .line 266
    if-eqz v0, :cond_19

    .line 267
    .line 268
    iget-object v0, v1, Lq8/n0;->Y:Lcom/apple/android/music/common/CustomImageView;

    .line 269
    .line 270
    invoke-virtual {v0, v5}, Landroid/view/View;->setBackgroundColor(I)V

    .line 271
    .line 272
    .line 273
    :cond_19
    if-eqz v10, :cond_1a

    .line 274
    .line 275
    iget-object v0, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 276
    .line 277
    check-cast v0, Lq8/w0;

    .line 278
    .line 279
    iget-object v7, v1, Lq8/n0;->Y:Lcom/apple/android/music/common/CustomImageView;

    .line 280
    .line 281
    sget-object v11, Lcom/apple/android/music/i0;->SQUARE:Lcom/apple/android/music/i0;

    .line 282
    .line 283
    const/4 v10, 0x0

    .line 284
    const/4 v14, 0x0

    .line 285
    move-object v4, v9

    .line 286
    const/4 v9, 0x0

    .line 287
    const/4 v15, 0x0

    .line 288
    move-object/from16 v12, v16

    .line 289
    .line 290
    const/16 v16, 0x0

    .line 291
    .line 292
    move v5, v6

    .line 293
    move-object v6, v0

    .line 294
    move v0, v5

    .line 295
    move-object v5, v4

    .line 296
    move-object v4, v8

    .line 297
    move-object/from16 v8, v23

    .line 298
    .line 299
    invoke-static/range {v6 .. v16}, Lq8/G0;->m(Lq8/w0;Landroid/view/View;Ljava/lang/String;Lcom/apple/android/music/model/CollectionItemView;Lj7/a;Lcom/apple/android/music/i0;[Ljava/lang/String;Ljava/lang/Integer;Lq8/G0$c;FLcom/apple/android/music/model/ArtworkVariantType;)V

    .line 300
    .line 301
    .line 302
    goto :goto_12

    .line 303
    :cond_1a
    move v0, v6

    .line 304
    move-object v4, v8

    .line 305
    move-object v5, v9

    .line 306
    :goto_12
    const-wide/16 v6, 0x280

    .line 307
    .line 308
    and-long/2addr v6, v2

    .line 309
    cmp-long v6, v6, v17

    .line 310
    .line 311
    if-eqz v6, :cond_1b

    .line 312
    .line 313
    iget-object v6, v1, Lq8/n0;->Z:Lcom/apple/android/music/common/views/CustomTextView;

    .line 314
    .line 315
    invoke-static {v6, v5}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 316
    .line 317
    .line 318
    :cond_1b
    const-wide/16 v5, 0x210

    .line 319
    .line 320
    and-long/2addr v5, v2

    .line 321
    cmp-long v5, v5, v17

    .line 322
    .line 323
    if-eqz v5, :cond_1c

    .line 324
    .line 325
    iget-object v5, v1, Lq8/n0;->c0:Lcom/apple/android/music/common/views/CustomCheckBox;

    .line 326
    .line 327
    invoke-static {v5, v0}, LI2/a;->a(Landroid/widget/CompoundButton;Z)V

    .line 328
    .line 329
    .line 330
    :cond_1c
    const-wide/16 v5, 0x240

    .line 331
    .line 332
    and-long/2addr v2, v5

    .line 333
    cmp-long v0, v2, v17

    .line 334
    .line 335
    if-eqz v0, :cond_1d

    .line 336
    .line 337
    iget-object v0, v1, Lq8/n0;->d0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 338
    .line 339
    invoke-static {v0, v4}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 340
    .line 341
    .line 342
    :cond_1d
    return-void

    .line 343
    :catchall_0
    move-exception v0

    .line 344
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 345
    throw v0
.end method

.method public final v()Z
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-wide v0, p0, Lq8/o0;->m0:J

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
    iput-wide v0, p0, Lq8/o0;->m0:J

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
