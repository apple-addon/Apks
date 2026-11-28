.class public final Lq8/b2;
.super Lq8/a2;
.source "MusicApp"


# static fields
.field public static final l0:Landroid/util/SparseIntArray;


# instance fields
.field public k0:J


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
    sput-object v0, Lq8/b2;->l0:Landroid/util/SparseIntArray;

    .line 7
    .line 8
    const v1, 0x7f0a0142

    .line 9
    .line 10
    .line 11
    const/4 v2, 0x6

    .line 12
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 13
    .line 14
    .line 15
    const v1, 0x7f0a0afe

    .line 16
    .line 17
    .line 18
    const/4 v2, 0x7

    .line 19
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 20
    .line 21
    .line 22
    const v1, 0x7f0a015f

    .line 23
    .line 24
    .line 25
    const/16 v2, 0x8

    .line 26
    .line 27
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 28
    .line 29
    .line 30
    const v1, 0x7f0a0a43

    .line 31
    .line 32
    .line 33
    const/16 v2, 0x9

    .line 34
    .line 35
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 36
    .line 37
    .line 38
    const v1, 0x7f0a0354

    .line 39
    .line 40
    .line 41
    const/16 v2, 0xa

    .line 42
    .line 43
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 44
    .line 45
    .line 46
    const v1, 0x7f0a015d

    .line 47
    .line 48
    .line 49
    const/16 v2, 0xb

    .line 50
    .line 51
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 52
    .line 53
    .line 54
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
    const/16 v1, 0x17f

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
    iput-boolean p1, p0, Lq8/a2;->i0:Z

    .line 13
    .line 14
    monitor-enter p0

    .line 15
    :try_start_0
    iget-wide p1, p0, Lq8/b2;->k0:J

    .line 16
    .line 17
    const-wide/16 v2, 0x1

    .line 18
    .line 19
    or-long/2addr p1, v2

    .line 20
    iput-wide p1, p0, Lq8/b2;->k0:J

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
    const/16 v1, 0x6c

    .line 34
    .line 35
    if-ne v1, p1, :cond_1

    .line 36
    .line 37
    check-cast p2, Ljava/lang/String;

    .line 38
    .line 39
    iput-object p2, p0, Lq8/a2;->g0:Ljava/lang/String;

    .line 40
    .line 41
    monitor-enter p0

    .line 42
    :try_start_2
    iget-wide p1, p0, Lq8/b2;->k0:J

    .line 43
    .line 44
    const-wide/16 v2, 0x2

    .line 45
    .line 46
    or-long/2addr p1, v2

    .line 47
    iput-wide p1, p0, Lq8/b2;->k0:J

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
    const/16 v1, 0xbd

    .line 61
    .line 62
    if-ne v1, p1, :cond_2

    .line 63
    .line 64
    check-cast p2, Ljava/lang/Integer;

    .line 65
    .line 66
    iput-object p2, p0, Lq8/a2;->e0:Ljava/lang/Integer;

    .line 67
    .line 68
    monitor-enter p0

    .line 69
    :try_start_4
    iget-wide p1, p0, Lq8/b2;->k0:J

    .line 70
    .line 71
    const-wide/16 v2, 0x4

    .line 72
    .line 73
    or-long/2addr p1, v2

    .line 74
    iput-wide p1, p0, Lq8/b2;->k0:J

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
    const/16 v1, 0x1ac

    .line 88
    .line 89
    if-ne v1, p1, :cond_3

    .line 90
    .line 91
    check-cast p2, Ljava/lang/Integer;

    .line 92
    .line 93
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 94
    .line 95
    .line 96
    move-result p1

    .line 97
    iput p1, p0, Lq8/a2;->j0:I

    .line 98
    .line 99
    monitor-enter p0

    .line 100
    :try_start_6
    iget-wide p1, p0, Lq8/b2;->k0:J

    .line 101
    .line 102
    const-wide/16 v2, 0x8

    .line 103
    .line 104
    or-long/2addr p1, v2

    .line 105
    iput-wide p1, p0, Lq8/b2;->k0:J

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
    const/16 v1, 0xb4

    .line 119
    .line 120
    if-ne v1, p1, :cond_4

    .line 121
    .line 122
    check-cast p2, Ljava/lang/Float;

    .line 123
    .line 124
    invoke-virtual {p2}, Ljava/lang/Float;->floatValue()F

    .line 125
    .line 126
    .line 127
    move-result p1

    .line 128
    iput p1, p0, Lq8/a2;->d0:F

    .line 129
    .line 130
    monitor-enter p0

    .line 131
    :try_start_8
    iget-wide p1, p0, Lq8/b2;->k0:J

    .line 132
    .line 133
    const-wide/16 v2, 0x10

    .line 134
    .line 135
    or-long/2addr p1, v2

    .line 136
    iput-wide p1, p0, Lq8/b2;->k0:J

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
    const/16 v1, 0xc

    .line 150
    .line 151
    if-ne v1, p1, :cond_5

    .line 152
    .line 153
    check-cast p2, Ljava/lang/String;

    .line 154
    .line 155
    iput-object p2, p0, Lq8/a2;->h0:Ljava/lang/String;

    .line 156
    .line 157
    monitor-enter p0

    .line 158
    :try_start_a
    iget-wide p1, p0, Lq8/b2;->k0:J

    .line 159
    .line 160
    const-wide/16 v2, 0x20

    .line 161
    .line 162
    or-long/2addr p1, v2

    .line 163
    iput-wide p1, p0, Lq8/b2;->k0:J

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
    const/16 v1, 0x1b9

    .line 177
    .line 178
    if-ne v1, p1, :cond_6

    .line 179
    .line 180
    check-cast p2, Ljava/lang/String;

    .line 181
    .line 182
    iput-object p2, p0, Lq8/a2;->f0:Ljava/lang/String;

    .line 183
    .line 184
    monitor-enter p0

    .line 185
    :try_start_c
    iget-wide p1, p0, Lq8/b2;->k0:J

    .line 186
    .line 187
    const-wide/16 v2, 0x40

    .line 188
    .line 189
    or-long/2addr p1, v2

    .line 190
    iput-wide p1, p0, Lq8/b2;->k0:J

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
    const/16 p0, 0x8

    .line 204
    .line 205
    if-ne p0, p1, :cond_7

    .line 206
    .line 207
    check-cast p2, Landroid/view/View$OnClickListener;

    .line 208
    .line 209
    return v0

    .line 210
    :cond_7
    const/16 p0, 0xbc

    .line 211
    .line 212
    if-ne p0, p1, :cond_8

    .line 213
    .line 214
    check-cast p2, Landroid/graphics/drawable/Drawable;

    .line 215
    .line 216
    return v0

    .line 217
    :cond_8
    const/4 p0, 0x0

    .line 218
    return p0
.end method

.method public final l()V
    .locals 28

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v2, v1, Lq8/b2;->k0:J

    .line 5
    .line 6
    const-wide/16 v4, 0x0

    .line 7
    .line 8
    iput-wide v4, v1, Lq8/b2;->k0:J

    .line 9
    .line 10
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    iget-boolean v0, v1, Lq8/a2;->i0:Z

    .line 12
    .line 13
    iget-object v6, v1, Lq8/a2;->g0:Ljava/lang/String;

    .line 14
    .line 15
    iget-object v7, v1, Lq8/a2;->e0:Ljava/lang/Integer;

    .line 16
    .line 17
    iget v8, v1, Lq8/a2;->j0:I

    .line 18
    .line 19
    iget v9, v1, Lq8/a2;->d0:F

    .line 20
    .line 21
    iget-object v10, v1, Lq8/a2;->h0:Ljava/lang/String;

    .line 22
    .line 23
    iget-object v11, v1, Lq8/a2;->f0:Ljava/lang/String;

    .line 24
    .line 25
    const-wide/16 v12, 0x201

    .line 26
    .line 27
    and-long v14, v2, v12

    .line 28
    .line 29
    cmp-long v14, v14, v4

    .line 30
    .line 31
    const/4 v15, 0x4

    .line 32
    const/16 v16, 0x0

    .line 33
    .line 34
    if-eqz v14, :cond_3

    .line 35
    .line 36
    if-eqz v14, :cond_1

    .line 37
    .line 38
    if-eqz v0, :cond_0

    .line 39
    .line 40
    const-wide/32 v17, 0x20000

    .line 41
    .line 42
    .line 43
    :goto_0
    or-long v2, v2, v17

    .line 44
    .line 45
    goto :goto_1

    .line 46
    :cond_0
    const-wide/32 v17, 0x10000

    .line 47
    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_1
    :goto_1
    if-eqz v0, :cond_2

    .line 51
    .line 52
    goto :goto_2

    .line 53
    :cond_2
    move v0, v15

    .line 54
    goto :goto_3

    .line 55
    :cond_3
    :goto_2
    move/from16 v0, v16

    .line 56
    .line 57
    :goto_3
    const-wide/16 v17, 0x204

    .line 58
    .line 59
    and-long v19, v2, v17

    .line 60
    .line 61
    cmp-long v14, v19, v4

    .line 62
    .line 63
    const/16 v19, 0x1

    .line 64
    .line 65
    if-eqz v14, :cond_b

    .line 66
    .line 67
    if-nez v7, :cond_4

    .line 68
    .line 69
    move/from16 v20, v19

    .line 70
    .line 71
    goto :goto_4

    .line 72
    :cond_4
    move/from16 v20, v16

    .line 73
    .line 74
    :goto_4
    if-eqz v7, :cond_5

    .line 75
    .line 76
    move/from16 v21, v19

    .line 77
    .line 78
    goto :goto_5

    .line 79
    :cond_5
    move/from16 v21, v16

    .line 80
    .line 81
    :goto_5
    if-eqz v14, :cond_7

    .line 82
    .line 83
    if-eqz v20, :cond_6

    .line 84
    .line 85
    const-wide/16 v22, 0x800

    .line 86
    .line 87
    :goto_6
    or-long v2, v2, v22

    .line 88
    .line 89
    goto :goto_7

    .line 90
    :cond_6
    const-wide/16 v22, 0x400

    .line 91
    .line 92
    goto :goto_6

    .line 93
    :cond_7
    :goto_7
    and-long v22, v2, v17

    .line 94
    .line 95
    cmp-long v14, v22, v4

    .line 96
    .line 97
    if-eqz v14, :cond_9

    .line 98
    .line 99
    if-eqz v21, :cond_8

    .line 100
    .line 101
    const-wide/32 v22, 0x8000

    .line 102
    .line 103
    .line 104
    :goto_8
    or-long v2, v2, v22

    .line 105
    .line 106
    goto :goto_9

    .line 107
    :cond_8
    const-wide/16 v22, 0x4000

    .line 108
    .line 109
    goto :goto_8

    .line 110
    :cond_9
    :goto_9
    if-eqz v21, :cond_a

    .line 111
    .line 112
    sget-object v14, Landroid/graphics/PorterDuff$Mode;->SRC_IN:Landroid/graphics/PorterDuff$Mode;

    .line 113
    .line 114
    goto :goto_a

    .line 115
    :cond_a
    sget-object v14, Landroid/graphics/PorterDuff$Mode;->SRC_ATOP:Landroid/graphics/PorterDuff$Mode;

    .line 116
    .line 117
    goto :goto_a

    .line 118
    :cond_b
    const/4 v14, 0x0

    .line 119
    move/from16 v20, v16

    .line 120
    .line 121
    :goto_a
    const-wide/16 v21, 0x208

    .line 122
    .line 123
    and-long v23, v2, v21

    .line 124
    .line 125
    cmp-long v23, v23, v4

    .line 126
    .line 127
    if-eqz v23, :cond_10

    .line 128
    .line 129
    if-lez v8, :cond_c

    .line 130
    .line 131
    goto :goto_b

    .line 132
    :cond_c
    move/from16 v19, v16

    .line 133
    .line 134
    :goto_b
    if-eqz v23, :cond_e

    .line 135
    .line 136
    if-eqz v19, :cond_d

    .line 137
    .line 138
    const-wide/16 v23, 0x2000

    .line 139
    .line 140
    :goto_c
    or-long v2, v2, v23

    .line 141
    .line 142
    goto :goto_d

    .line 143
    :cond_d
    const-wide/16 v23, 0x1000

    .line 144
    .line 145
    goto :goto_c

    .line 146
    :cond_e
    :goto_d
    if-eqz v19, :cond_f

    .line 147
    .line 148
    move/from16 v19, v16

    .line 149
    .line 150
    goto :goto_e

    .line 151
    :cond_f
    const/16 v19, 0x8

    .line 152
    .line 153
    :goto_e
    move-wide/from16 v23, v4

    .line 154
    .line 155
    move/from16 v4, v19

    .line 156
    .line 157
    goto :goto_f

    .line 158
    :cond_10
    move-wide/from16 v23, v4

    .line 159
    .line 160
    move/from16 v4, v16

    .line 161
    .line 162
    :goto_f
    const-wide/16 v25, 0x210

    .line 163
    .line 164
    and-long v25, v2, v25

    .line 165
    .line 166
    cmp-long v5, v25, v23

    .line 167
    .line 168
    const-wide/16 v25, 0x220

    .line 169
    .line 170
    and-long v25, v2, v25

    .line 171
    .line 172
    cmp-long v19, v25, v23

    .line 173
    .line 174
    const-wide/16 v25, 0x240

    .line 175
    .line 176
    and-long v25, v2, v25

    .line 177
    .line 178
    cmp-long v25, v25, v23

    .line 179
    .line 180
    and-long v17, v2, v17

    .line 181
    .line 182
    cmp-long v17, v17, v23

    .line 183
    .line 184
    if-eqz v17, :cond_12

    .line 185
    .line 186
    if-eqz v20, :cond_11

    .line 187
    .line 188
    goto :goto_10

    .line 189
    :cond_11
    invoke-virtual {v7}, Ljava/lang/Integer;->intValue()I

    .line 190
    .line 191
    .line 192
    move-result v16

    .line 193
    :cond_12
    :goto_10
    if-eqz v5, :cond_13

    .line 194
    .line 195
    iget-object v5, v1, Lq8/a2;->X:Lcom/google/android/material/card/MaterialCardView;

    .line 196
    .line 197
    invoke-static {v5, v9}, Lq8/I8;->z(Landroid/view/View;F)V

    .line 198
    .line 199
    .line 200
    iget-object v5, v1, Lq8/a2;->X:Lcom/google/android/material/card/MaterialCardView;

    .line 201
    .line 202
    invoke-static {v5, v9}, Lq8/I8;->y(Landroid/view/View;F)V

    .line 203
    .line 204
    .line 205
    :cond_13
    const-wide/16 v26, 0x202

    .line 206
    .line 207
    and-long v26, v2, v26

    .line 208
    .line 209
    cmp-long v5, v26, v23

    .line 210
    .line 211
    if-eqz v5, :cond_14

    .line 212
    .line 213
    iget-object v5, v1, Lq8/a2;->Y:Lcom/apple/android/music/common/views/CustomTextView;

    .line 214
    .line 215
    invoke-static {v5, v6}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 216
    .line 217
    .line 218
    :cond_14
    and-long v5, v2, v21

    .line 219
    .line 220
    cmp-long v5, v5, v23

    .line 221
    .line 222
    if-eqz v5, :cond_15

    .line 223
    .line 224
    iget-object v5, v1, Lq8/a2;->Z:Landroid/widget/ImageView;

    .line 225
    .line 226
    sget-object v6, Lq8/G0;->a:Ljava/text/DateFormat;

    .line 227
    .line 228
    invoke-virtual {v5, v8}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 229
    .line 230
    .line 231
    iget-object v5, v1, Lq8/a2;->Z:Landroid/widget/ImageView;

    .line 232
    .line 233
    invoke-virtual {v5, v4}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 234
    .line 235
    .line 236
    :cond_15
    if-eqz v17, :cond_17

    .line 237
    .line 238
    sget v4, Landroidx/databinding/ViewDataBinding;->L:I

    .line 239
    .line 240
    const/16 v5, 0x15

    .line 241
    .line 242
    if-lt v4, v5, :cond_16

    .line 243
    .line 244
    iget-object v4, v1, Lq8/a2;->Z:Landroid/widget/ImageView;

    .line 245
    .line 246
    invoke-static/range {v16 .. v16}, Landroid/content/res/ColorStateList;->valueOf(I)Landroid/content/res/ColorStateList;

    .line 247
    .line 248
    .line 249
    move-result-object v5

    .line 250
    invoke-virtual {v4, v5}, Landroid/widget/ImageView;->setImageTintList(Landroid/content/res/ColorStateList;)V

    .line 251
    .line 252
    .line 253
    :cond_16
    iget-object v4, v1, Lq8/a2;->Z:Landroid/widget/ImageView;

    .line 254
    .line 255
    invoke-virtual {v4, v14}, Landroid/widget/ImageView;->setImageTintMode(Landroid/graphics/PorterDuff$Mode;)V

    .line 256
    .line 257
    .line 258
    :cond_17
    if-eqz v25, :cond_18

    .line 259
    .line 260
    iget-object v4, v1, Lq8/a2;->a0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 261
    .line 262
    invoke-static {v4, v11}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 263
    .line 264
    .line 265
    :cond_18
    if-eqz v19, :cond_1a

    .line 266
    .line 267
    sget v4, Landroidx/databinding/ViewDataBinding;->L:I

    .line 268
    .line 269
    if-lt v4, v15, :cond_19

    .line 270
    .line 271
    iget-object v4, v1, Lq8/a2;->b0:Lcom/apple/android/music/common/views/CustomTextButton;

    .line 272
    .line 273
    invoke-virtual {v4, v10}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 274
    .line 275
    .line 276
    :cond_19
    iget-object v4, v1, Lq8/a2;->b0:Lcom/apple/android/music/common/views/CustomTextButton;

    .line 277
    .line 278
    invoke-static {v4, v10}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 279
    .line 280
    .line 281
    :cond_1a
    and-long/2addr v2, v12

    .line 282
    cmp-long v2, v2, v23

    .line 283
    .line 284
    if-eqz v2, :cond_1b

    .line 285
    .line 286
    iget-object v1, v1, Lq8/a2;->c0:Landroid/widget/ImageView;

    .line 287
    .line 288
    invoke-virtual {v1, v0}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 289
    .line 290
    .line 291
    :cond_1b
    return-void

    .line 292
    :catchall_0
    move-exception v0

    .line 293
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 294
    throw v0
.end method

.method public final v()Z
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-wide v0, p0, Lq8/b2;->k0:J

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
    iput-wide v0, p0, Lq8/b2;->k0:J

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
