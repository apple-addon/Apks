.class public final Lq8/yc;
.super Lq8/xc;
.source "MusicApp"


# static fields
.field public static final m0:Landroid/util/SparseIntArray;


# instance fields
.field public l0:J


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
    sput-object v0, Lq8/yc;->m0:Landroid/util/SparseIntArray;

    .line 7
    .line 8
    const v1, 0x7f0a02d6

    .line 9
    .line 10
    .line 11
    const/4 v2, 0x5

    .line 12
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 13
    .line 14
    .line 15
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
    const/16 v1, 0xfd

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
    iput-boolean p1, p0, Lq8/xc;->h0:Z

    .line 13
    .line 14
    monitor-enter p0

    .line 15
    :try_start_0
    iget-wide p1, p0, Lq8/yc;->l0:J

    .line 16
    .line 17
    const-wide/16 v2, 0x1

    .line 18
    .line 19
    or-long/2addr p1, v2

    .line 20
    iput-wide p1, p0, Lq8/yc;->l0:J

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
    const/16 v1, 0xea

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
    iput-boolean p1, p0, Lq8/xc;->e0:Z

    .line 44
    .line 45
    monitor-enter p0

    .line 46
    :try_start_2
    iget-wide p1, p0, Lq8/yc;->l0:J

    .line 47
    .line 48
    const-wide/16 v2, 0x2

    .line 49
    .line 50
    or-long/2addr p1, v2

    .line 51
    iput-wide p1, p0, Lq8/yc;->l0:J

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
    const/16 v1, 0x11a

    .line 65
    .line 66
    if-ne v1, p1, :cond_2

    .line 67
    .line 68
    check-cast p2, Ljava/lang/Float;

    .line 69
    .line 70
    invoke-virtual {p2}, Ljava/lang/Float;->floatValue()F

    .line 71
    .line 72
    .line 73
    move-result p1

    .line 74
    iput p1, p0, Lq8/xc;->k0:F

    .line 75
    .line 76
    monitor-enter p0

    .line 77
    :try_start_4
    iget-wide p1, p0, Lq8/yc;->l0:J

    .line 78
    .line 79
    const-wide/16 v2, 0x4

    .line 80
    .line 81
    or-long/2addr p1, v2

    .line 82
    iput-wide p1, p0, Lq8/yc;->l0:J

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
    const/16 v1, 0x11b

    .line 96
    .line 97
    if-ne v1, p1, :cond_3

    .line 98
    .line 99
    check-cast p2, Ljava/lang/Float;

    .line 100
    .line 101
    invoke-virtual {p2}, Ljava/lang/Float;->floatValue()F

    .line 102
    .line 103
    .line 104
    move-result p1

    .line 105
    iput p1, p0, Lq8/xc;->j0:F

    .line 106
    .line 107
    monitor-enter p0

    .line 108
    :try_start_6
    iget-wide p1, p0, Lq8/yc;->l0:J

    .line 109
    .line 110
    const-wide/16 v2, 0x8

    .line 111
    .line 112
    or-long/2addr p1, v2

    .line 113
    iput-wide p1, p0, Lq8/yc;->l0:J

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
    const/16 v1, 0xe1

    .line 127
    .line 128
    if-ne v1, p1, :cond_4

    .line 129
    .line 130
    check-cast p2, Ljava/lang/Boolean;

    .line 131
    .line 132
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 133
    .line 134
    .line 135
    move-result p1

    .line 136
    iput-boolean p1, p0, Lq8/xc;->d0:Z

    .line 137
    .line 138
    monitor-enter p0

    .line 139
    :try_start_8
    iget-wide p1, p0, Lq8/yc;->l0:J

    .line 140
    .line 141
    const-wide/16 v2, 0x10

    .line 142
    .line 143
    or-long/2addr p1, v2

    .line 144
    iput-wide p1, p0, Lq8/yc;->l0:J

    .line 145
    .line 146
    monitor-exit p0
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_4

    .line 147
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 148
    .line 149
    .line 150
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 151
    .line 152
    .line 153
    return v0

    .line 154
    :catchall_4
    move-exception p1

    .line 155
    :try_start_9
    monitor-exit p0
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_4

    .line 156
    throw p1

    .line 157
    :cond_4
    const/16 v1, 0xcc

    .line 158
    .line 159
    if-ne v1, p1, :cond_5

    .line 160
    .line 161
    check-cast p2, Ljava/lang/Boolean;

    .line 162
    .line 163
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 164
    .line 165
    .line 166
    move-result p1

    .line 167
    iput-boolean p1, p0, Lq8/xc;->g0:Z

    .line 168
    .line 169
    monitor-enter p0

    .line 170
    :try_start_a
    iget-wide p1, p0, Lq8/yc;->l0:J

    .line 171
    .line 172
    const-wide/16 v2, 0x20

    .line 173
    .line 174
    or-long/2addr p1, v2

    .line 175
    iput-wide p1, p0, Lq8/yc;->l0:J

    .line 176
    .line 177
    monitor-exit p0
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_5

    .line 178
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 179
    .line 180
    .line 181
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 182
    .line 183
    .line 184
    return v0

    .line 185
    :catchall_5
    move-exception p1

    .line 186
    :try_start_b
    monitor-exit p0
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_5

    .line 187
    throw p1

    .line 188
    :cond_5
    const/16 v1, 0x13a

    .line 189
    .line 190
    if-ne v1, p1, :cond_6

    .line 191
    .line 192
    check-cast p2, Ljava/lang/Integer;

    .line 193
    .line 194
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 195
    .line 196
    .line 197
    return v0

    .line 198
    :cond_6
    const/16 v1, 0x111

    .line 199
    .line 200
    if-ne v1, p1, :cond_7

    .line 201
    .line 202
    check-cast p2, Ljava/lang/String;

    .line 203
    .line 204
    iput-object p2, p0, Lq8/xc;->f0:Ljava/lang/String;

    .line 205
    .line 206
    monitor-enter p0

    .line 207
    :try_start_c
    iget-wide p1, p0, Lq8/yc;->l0:J

    .line 208
    .line 209
    const-wide/16 v2, 0x80

    .line 210
    .line 211
    or-long/2addr p1, v2

    .line 212
    iput-wide p1, p0, Lq8/yc;->l0:J

    .line 213
    .line 214
    monitor-exit p0
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_6

    .line 215
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 216
    .line 217
    .line 218
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 219
    .line 220
    .line 221
    return v0

    .line 222
    :catchall_6
    move-exception p1

    .line 223
    :try_start_d
    monitor-exit p0
    :try_end_d
    .catchall {:try_start_d .. :try_end_d} :catchall_6

    .line 224
    throw p1

    .line 225
    :cond_7
    const/16 v1, 0x11c

    .line 226
    .line 227
    if-ne v1, p1, :cond_8

    .line 228
    .line 229
    check-cast p2, Ljava/lang/Integer;

    .line 230
    .line 231
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 232
    .line 233
    .line 234
    return v0

    .line 235
    :cond_8
    const/16 v1, 0x11d

    .line 236
    .line 237
    if-ne v1, p1, :cond_9

    .line 238
    .line 239
    check-cast p2, Ljava/lang/Integer;

    .line 240
    .line 241
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 242
    .line 243
    .line 244
    move-result p1

    .line 245
    iput p1, p0, Lq8/xc;->i0:I

    .line 246
    .line 247
    monitor-enter p0

    .line 248
    :try_start_e
    iget-wide p1, p0, Lq8/yc;->l0:J

    .line 249
    .line 250
    const-wide/16 v2, 0x200

    .line 251
    .line 252
    or-long/2addr p1, v2

    .line 253
    iput-wide p1, p0, Lq8/yc;->l0:J

    .line 254
    .line 255
    monitor-exit p0
    :try_end_e
    .catchall {:try_start_e .. :try_end_e} :catchall_7

    .line 256
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 257
    .line 258
    .line 259
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 260
    .line 261
    .line 262
    return v0

    .line 263
    :catchall_7
    move-exception p1

    .line 264
    :try_start_f
    monitor-exit p0
    :try_end_f
    .catchall {:try_start_f .. :try_end_f} :catchall_7

    .line 265
    throw p1

    .line 266
    :cond_9
    const/4 p0, 0x0

    .line 267
    return p0
.end method

.method public final l()V
    .locals 36

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v2, v1, Lq8/yc;->l0:J

    .line 5
    .line 6
    const-wide/16 v4, 0x0

    .line 7
    .line 8
    iput-wide v4, v1, Lq8/yc;->l0:J

    .line 9
    .line 10
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    iget-boolean v0, v1, Lq8/xc;->h0:Z

    .line 12
    .line 13
    iget-boolean v6, v1, Lq8/xc;->e0:Z

    .line 14
    .line 15
    iget v7, v1, Lq8/xc;->k0:F

    .line 16
    .line 17
    iget v8, v1, Lq8/xc;->j0:F

    .line 18
    .line 19
    iget-boolean v9, v1, Lq8/xc;->d0:Z

    .line 20
    .line 21
    iget-boolean v10, v1, Lq8/xc;->g0:Z

    .line 22
    .line 23
    iget-object v11, v1, Lq8/xc;->f0:Ljava/lang/String;

    .line 24
    .line 25
    iget v12, v1, Lq8/xc;->i0:I

    .line 26
    .line 27
    const-wide/16 v13, 0x421

    .line 28
    .line 29
    and-long v15, v2, v13

    .line 30
    .line 31
    cmp-long v15, v15, v4

    .line 32
    .line 33
    const-wide/16 v16, 0x401

    .line 34
    .line 35
    move-wide/from16 v18, v4

    .line 36
    .line 37
    if-eqz v15, :cond_6

    .line 38
    .line 39
    if-eqz v15, :cond_1

    .line 40
    .line 41
    if-eqz v0, :cond_0

    .line 42
    .line 43
    const-wide/16 v20, 0x1000

    .line 44
    .line 45
    :goto_0
    or-long v2, v2, v20

    .line 46
    .line 47
    goto :goto_1

    .line 48
    :cond_0
    const-wide/16 v20, 0x800

    .line 49
    .line 50
    goto :goto_0

    .line 51
    :cond_1
    :goto_1
    and-long v20, v2, v16

    .line 52
    .line 53
    cmp-long v15, v20, v18

    .line 54
    .line 55
    if-eqz v15, :cond_3

    .line 56
    .line 57
    if-eqz v0, :cond_2

    .line 58
    .line 59
    const-wide/32 v20, 0x10100000

    .line 60
    .line 61
    .line 62
    :goto_2
    or-long v2, v2, v20

    .line 63
    .line 64
    goto :goto_3

    .line 65
    :cond_2
    const-wide/32 v20, 0x8080000

    .line 66
    .line 67
    .line 68
    goto :goto_2

    .line 69
    :cond_3
    :goto_3
    and-long v20, v2, v16

    .line 70
    .line 71
    cmp-long v15, v20, v18

    .line 72
    .line 73
    if-eqz v15, :cond_6

    .line 74
    .line 75
    if-eqz v0, :cond_4

    .line 76
    .line 77
    iget-object v15, v1, Lq8/xc;->Z:Lcom/google/android/material/card/MaterialCardView;

    .line 78
    .line 79
    const v5, 0x7f06041a

    .line 80
    .line 81
    .line 82
    invoke-static {v15, v5}, Landroidx/databinding/ViewDataBinding;->p(Landroid/view/View;I)I

    .line 83
    .line 84
    .line 85
    move-result v5

    .line 86
    goto :goto_4

    .line 87
    :cond_4
    iget-object v5, v1, Lq8/xc;->Z:Lcom/google/android/material/card/MaterialCardView;

    .line 88
    .line 89
    const v15, 0x7f060416

    .line 90
    .line 91
    .line 92
    invoke-static {v5, v15}, Landroidx/databinding/ViewDataBinding;->p(Landroid/view/View;I)I

    .line 93
    .line 94
    .line 95
    move-result v5

    .line 96
    :goto_4
    if-eqz v0, :cond_5

    .line 97
    .line 98
    iget-object v15, v1, Lq8/xc;->Z:Lcom/google/android/material/card/MaterialCardView;

    .line 99
    .line 100
    invoke-virtual {v15}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 101
    .line 102
    .line 103
    move-result-object v15

    .line 104
    move-wide/from16 v21, v13

    .line 105
    .line 106
    const v13, 0x7f07058b

    .line 107
    .line 108
    .line 109
    invoke-virtual {v15, v13}, Landroid/content/res/Resources;->getDimension(I)F

    .line 110
    .line 111
    .line 112
    move-result v13

    .line 113
    goto :goto_5

    .line 114
    :cond_5
    move-wide/from16 v21, v13

    .line 115
    .line 116
    iget-object v13, v1, Lq8/xc;->Z:Lcom/google/android/material/card/MaterialCardView;

    .line 117
    .line 118
    invoke-virtual {v13}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 119
    .line 120
    .line 121
    move-result-object v13

    .line 122
    const v14, 0x7f07058a

    .line 123
    .line 124
    .line 125
    invoke-virtual {v13, v14}, Landroid/content/res/Resources;->getDimension(I)F

    .line 126
    .line 127
    .line 128
    move-result v13

    .line 129
    goto :goto_5

    .line 130
    :cond_6
    move-wide/from16 v21, v13

    .line 131
    .line 132
    const/4 v5, 0x0

    .line 133
    const/4 v13, 0x0

    .line 134
    :goto_5
    const-wide/16 v14, 0x412

    .line 135
    .line 136
    and-long v23, v2, v14

    .line 137
    .line 138
    cmp-long v23, v23, v18

    .line 139
    .line 140
    const-wide/16 v24, 0x410

    .line 141
    .line 142
    const-wide/16 v26, 0x402

    .line 143
    .line 144
    if-eqz v23, :cond_17

    .line 145
    .line 146
    and-long v28, v2, v26

    .line 147
    .line 148
    cmp-long v23, v28, v18

    .line 149
    .line 150
    if-eqz v23, :cond_8

    .line 151
    .line 152
    if-eqz v6, :cond_7

    .line 153
    .line 154
    const-wide/32 v28, 0x40000

    .line 155
    .line 156
    .line 157
    :goto_6
    or-long v2, v2, v28

    .line 158
    .line 159
    goto :goto_7

    .line 160
    :cond_7
    const-wide/32 v28, 0x20000

    .line 161
    .line 162
    .line 163
    goto :goto_6

    .line 164
    :cond_8
    :goto_7
    and-long v28, v2, v14

    .line 165
    .line 166
    cmp-long v23, v28, v18

    .line 167
    .line 168
    if-eqz v23, :cond_a

    .line 169
    .line 170
    if-eqz v6, :cond_9

    .line 171
    .line 172
    const-wide/32 v28, 0x41000000

    .line 173
    .line 174
    .line 175
    :goto_8
    or-long v2, v2, v28

    .line 176
    .line 177
    goto :goto_9

    .line 178
    :cond_9
    const-wide/32 v28, 0x20800000

    .line 179
    .line 180
    .line 181
    goto :goto_8

    .line 182
    :cond_a
    :goto_9
    and-long v28, v2, v14

    .line 183
    .line 184
    cmp-long v23, v28, v18

    .line 185
    .line 186
    if-eqz v23, :cond_c

    .line 187
    .line 188
    if-eqz v9, :cond_b

    .line 189
    .line 190
    const-wide/32 v28, 0x4004000

    .line 191
    .line 192
    .line 193
    :goto_a
    or-long v2, v2, v28

    .line 194
    .line 195
    goto :goto_b

    .line 196
    :cond_b
    const-wide/32 v28, 0x2002000

    .line 197
    .line 198
    .line 199
    goto :goto_a

    .line 200
    :cond_c
    :goto_b
    and-long v28, v2, v24

    .line 201
    .line 202
    cmp-long v23, v28, v18

    .line 203
    .line 204
    if-eqz v23, :cond_e

    .line 205
    .line 206
    if-eqz v9, :cond_d

    .line 207
    .line 208
    const-wide/32 v28, 0x10000

    .line 209
    .line 210
    .line 211
    :goto_c
    or-long v2, v2, v28

    .line 212
    .line 213
    goto :goto_d

    .line 214
    :cond_d
    const-wide/32 v28, 0x8000

    .line 215
    .line 216
    .line 217
    goto :goto_c

    .line 218
    :cond_e
    :goto_d
    and-long v28, v2, v26

    .line 219
    .line 220
    cmp-long v23, v28, v18

    .line 221
    .line 222
    move-wide/from16 v28, v14

    .line 223
    .line 224
    const v14, 0x7f0705a8

    .line 225
    .line 226
    .line 227
    const v15, 0x7f07058d

    .line 228
    .line 229
    .line 230
    if-eqz v23, :cond_10

    .line 231
    .line 232
    iget-object v4, v1, Lq8/xc;->a0:Lcom/apple/android/music/common/views/RoundedRectangleMaskingFrameLayout;

    .line 233
    .line 234
    invoke-virtual {v4}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 235
    .line 236
    .line 237
    move-result-object v4

    .line 238
    if-eqz v6, :cond_f

    .line 239
    .line 240
    invoke-virtual {v4, v15}, Landroid/content/res/Resources;->getDimension(I)F

    .line 241
    .line 242
    .line 243
    move-result v4

    .line 244
    goto :goto_e

    .line 245
    :cond_f
    invoke-virtual {v4, v14}, Landroid/content/res/Resources;->getDimension(I)F

    .line 246
    .line 247
    .line 248
    move-result v4

    .line 249
    goto :goto_e

    .line 250
    :cond_10
    const/4 v4, 0x0

    .line 251
    :goto_e
    iget-object v14, v1, Lq8/xc;->c0:Lcom/google/android/material/card/MaterialCardView;

    .line 252
    .line 253
    invoke-virtual {v14}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 254
    .line 255
    .line 256
    move-result-object v14

    .line 257
    if-eqz v6, :cond_11

    .line 258
    .line 259
    invoke-virtual {v14, v15}, Landroid/content/res/Resources;->getDimension(I)F

    .line 260
    .line 261
    .line 262
    move-result v14

    .line 263
    const v15, 0x7f0705a8

    .line 264
    .line 265
    .line 266
    goto :goto_f

    .line 267
    :cond_11
    const v15, 0x7f0705a8

    .line 268
    .line 269
    .line 270
    invoke-virtual {v14, v15}, Landroid/content/res/Resources;->getDimension(I)F

    .line 271
    .line 272
    .line 273
    move-result v14

    .line 274
    :goto_f
    if-eqz v6, :cond_12

    .line 275
    .line 276
    iget-object v6, v1, Lq8/xc;->Z:Lcom/google/android/material/card/MaterialCardView;

    .line 277
    .line 278
    invoke-virtual {v6}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 279
    .line 280
    .line 281
    move-result-object v6

    .line 282
    const v15, 0x7f07058d

    .line 283
    .line 284
    .line 285
    invoke-virtual {v6, v15}, Landroid/content/res/Resources;->getDimension(I)F

    .line 286
    .line 287
    .line 288
    move-result v6

    .line 289
    const v15, 0x7f0705a8

    .line 290
    .line 291
    .line 292
    goto :goto_10

    .line 293
    :cond_12
    const v15, 0x7f07058d

    .line 294
    .line 295
    .line 296
    iget-object v6, v1, Lq8/xc;->Z:Lcom/google/android/material/card/MaterialCardView;

    .line 297
    .line 298
    invoke-virtual {v6}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 299
    .line 300
    .line 301
    move-result-object v6

    .line 302
    const v15, 0x7f0705a8

    .line 303
    .line 304
    .line 305
    invoke-virtual {v6, v15}, Landroid/content/res/Resources;->getDimension(I)F

    .line 306
    .line 307
    .line 308
    move-result v6

    .line 309
    :goto_10
    if-eqz v9, :cond_13

    .line 310
    .line 311
    iget-object v15, v1, Lq8/xc;->c0:Lcom/google/android/material/card/MaterialCardView;

    .line 312
    .line 313
    invoke-virtual {v15}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 314
    .line 315
    .line 316
    move-result-object v15

    .line 317
    move-wide/from16 v32, v2

    .line 318
    .line 319
    const v2, 0x7f07058d

    .line 320
    .line 321
    .line 322
    invoke-virtual {v15, v2}, Landroid/content/res/Resources;->getDimension(I)F

    .line 323
    .line 324
    .line 325
    move-result v3

    .line 326
    const v15, 0x7f0705a8

    .line 327
    .line 328
    .line 329
    goto :goto_11

    .line 330
    :cond_13
    move-wide/from16 v32, v2

    .line 331
    .line 332
    const v2, 0x7f07058d

    .line 333
    .line 334
    .line 335
    iget-object v3, v1, Lq8/xc;->c0:Lcom/google/android/material/card/MaterialCardView;

    .line 336
    .line 337
    invoke-virtual {v3}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 338
    .line 339
    .line 340
    move-result-object v3

    .line 341
    const v15, 0x7f0705a8

    .line 342
    .line 343
    .line 344
    invoke-virtual {v3, v15}, Landroid/content/res/Resources;->getDimension(I)F

    .line 345
    .line 346
    .line 347
    move-result v3

    .line 348
    :goto_11
    if-eqz v9, :cond_14

    .line 349
    .line 350
    iget-object v15, v1, Lq8/xc;->Z:Lcom/google/android/material/card/MaterialCardView;

    .line 351
    .line 352
    invoke-virtual {v15}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 353
    .line 354
    .line 355
    move-result-object v15

    .line 356
    invoke-virtual {v15, v2}, Landroid/content/res/Resources;->getDimension(I)F

    .line 357
    .line 358
    .line 359
    move-result v15

    .line 360
    goto :goto_12

    .line 361
    :cond_14
    iget-object v2, v1, Lq8/xc;->Z:Lcom/google/android/material/card/MaterialCardView;

    .line 362
    .line 363
    invoke-virtual {v2}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 364
    .line 365
    .line 366
    move-result-object v2

    .line 367
    const v15, 0x7f0705a8

    .line 368
    .line 369
    .line 370
    invoke-virtual {v2, v15}, Landroid/content/res/Resources;->getDimension(I)F

    .line 371
    .line 372
    .line 373
    move-result v2

    .line 374
    move v15, v2

    .line 375
    :goto_12
    and-long v34, v32, v24

    .line 376
    .line 377
    cmp-long v2, v34, v18

    .line 378
    .line 379
    if-eqz v2, :cond_16

    .line 380
    .line 381
    iget-object v2, v1, Lq8/xc;->a0:Lcom/apple/android/music/common/views/RoundedRectangleMaskingFrameLayout;

    .line 382
    .line 383
    invoke-virtual {v2}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 384
    .line 385
    .line 386
    move-result-object v2

    .line 387
    if-eqz v9, :cond_15

    .line 388
    .line 389
    const v9, 0x7f07058d

    .line 390
    .line 391
    .line 392
    :goto_13
    invoke-virtual {v2, v9}, Landroid/content/res/Resources;->getDimension(I)F

    .line 393
    .line 394
    .line 395
    move-result v2

    .line 396
    goto :goto_14

    .line 397
    :cond_15
    const v9, 0x7f0705a8

    .line 398
    .line 399
    .line 400
    goto :goto_13

    .line 401
    :goto_14
    move v9, v2

    .line 402
    move v2, v4

    .line 403
    move-wide/from16 v30, v32

    .line 404
    .line 405
    :goto_15
    move v4, v3

    .line 406
    goto :goto_16

    .line 407
    :cond_16
    move v2, v4

    .line 408
    move-wide/from16 v30, v32

    .line 409
    .line 410
    const/4 v9, 0x0

    .line 411
    goto :goto_15

    .line 412
    :cond_17
    move-wide/from16 v28, v14

    .line 413
    .line 414
    move-wide/from16 v30, v2

    .line 415
    .line 416
    const/4 v2, 0x0

    .line 417
    const/4 v4, 0x0

    .line 418
    const/4 v6, 0x0

    .line 419
    const/4 v9, 0x0

    .line 420
    const/4 v14, 0x0

    .line 421
    const/4 v15, 0x0

    .line 422
    :goto_16
    const-wide/16 v32, 0x600

    .line 423
    .line 424
    and-long v34, v30, v32

    .line 425
    .line 426
    cmp-long v3, v34, v18

    .line 427
    .line 428
    if-eqz v3, :cond_18

    .line 429
    .line 430
    iget-object v3, v1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 431
    .line 432
    invoke-virtual {v3}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 433
    .line 434
    .line 435
    move-result-object v3

    .line 436
    move/from16 v20, v10

    .line 437
    .line 438
    const/4 v10, 0x0

    .line 439
    invoke-static {v3, v10, v12}, LBf/j;->a(Landroid/content/Context;II)LBf/j$a;

    .line 440
    .line 441
    .line 442
    move-result-object v3

    .line 443
    invoke-virtual {v3}, LBf/j$a;->a()LBf/j;

    .line 444
    .line 445
    .line 446
    move-result-object v3

    .line 447
    goto :goto_17

    .line 448
    :cond_18
    move/from16 v20, v10

    .line 449
    .line 450
    const/4 v10, 0x0

    .line 451
    const/4 v3, 0x0

    .line 452
    :goto_17
    and-long v34, v30, v21

    .line 453
    .line 454
    cmp-long v12, v34, v18

    .line 455
    .line 456
    if-eqz v12, :cond_1d

    .line 457
    .line 458
    if-eqz v0, :cond_19

    .line 459
    .line 460
    const/16 v23, 0x1

    .line 461
    .line 462
    goto :goto_18

    .line 463
    :cond_19
    move/from16 v23, v20

    .line 464
    .line 465
    :goto_18
    if-eqz v12, :cond_1b

    .line 466
    .line 467
    if-eqz v23, :cond_1a

    .line 468
    .line 469
    const-wide/32 v34, 0x400000

    .line 470
    .line 471
    .line 472
    :goto_19
    or-long v30, v30, v34

    .line 473
    .line 474
    goto :goto_1a

    .line 475
    :cond_1a
    const-wide/32 v34, 0x200000

    .line 476
    .line 477
    .line 478
    goto :goto_19

    .line 479
    :cond_1b
    :goto_1a
    if-eqz v23, :cond_1c

    .line 480
    .line 481
    goto :goto_1b

    .line 482
    :cond_1c
    const/4 v10, 0x4

    .line 483
    :cond_1d
    :goto_1b
    and-long v21, v30, v21

    .line 484
    .line 485
    cmp-long v12, v21, v18

    .line 486
    .line 487
    if-eqz v12, :cond_1e

    .line 488
    .line 489
    iget-object v12, v1, Lq8/xc;->Z:Lcom/google/android/material/card/MaterialCardView;

    .line 490
    .line 491
    invoke-virtual {v12, v10}, Landroid/view/View;->setVisibility(I)V

    .line 492
    .line 493
    .line 494
    :cond_1e
    and-long v16, v30, v16

    .line 495
    .line 496
    cmp-long v10, v16, v18

    .line 497
    .line 498
    if-eqz v10, :cond_20

    .line 499
    .line 500
    sget v10, Landroidx/databinding/ViewDataBinding;->L:I

    .line 501
    .line 502
    const/16 v12, 0x1c

    .line 503
    .line 504
    if-lt v10, v12, :cond_1f

    .line 505
    .line 506
    iget-object v10, v1, Lq8/xc;->Z:Lcom/google/android/material/card/MaterialCardView;

    .line 507
    .line 508
    invoke-virtual {v10, v5}, Landroid/view/View;->setOutlineAmbientShadowColor(I)V

    .line 509
    .line 510
    .line 511
    iget-object v10, v1, Lq8/xc;->Z:Lcom/google/android/material/card/MaterialCardView;

    .line 512
    .line 513
    invoke-virtual {v10, v5}, Landroid/view/View;->setOutlineSpotShadowColor(I)V

    .line 514
    .line 515
    .line 516
    :cond_1f
    iget-object v5, v1, Lq8/xc;->Z:Lcom/google/android/material/card/MaterialCardView;

    .line 517
    .line 518
    invoke-virtual {v5, v13}, Lcom/google/android/material/card/MaterialCardView;->setCardElevation(F)V

    .line 519
    .line 520
    .line 521
    iget-object v5, v1, Lq8/xc;->c0:Lcom/google/android/material/card/MaterialCardView;

    .line 522
    .line 523
    invoke-virtual {v5, v0}, Landroid/view/View;->setSelected(Z)V

    .line 524
    .line 525
    .line 526
    :cond_20
    and-long v12, v30, v32

    .line 527
    .line 528
    cmp-long v0, v12, v18

    .line 529
    .line 530
    if-eqz v0, :cond_21

    .line 531
    .line 532
    iget-object v0, v1, Lq8/xc;->Z:Lcom/google/android/material/card/MaterialCardView;

    .line 533
    .line 534
    invoke-virtual {v0, v3}, Lcom/google/android/material/card/MaterialCardView;->setShapeAppearanceModel(LBf/j;)V

    .line 535
    .line 536
    .line 537
    :cond_21
    and-long v12, v30, v28

    .line 538
    .line 539
    cmp-long v0, v12, v18

    .line 540
    .line 541
    if-eqz v0, :cond_22

    .line 542
    .line 543
    iget-object v0, v1, Lq8/xc;->Z:Lcom/google/android/material/card/MaterialCardView;

    .line 544
    .line 545
    invoke-static {v0, v15, v6}, Lq8/G0;->A(Landroid/view/View;FF)V

    .line 546
    .line 547
    .line 548
    iget-object v0, v1, Lq8/xc;->c0:Lcom/google/android/material/card/MaterialCardView;

    .line 549
    .line 550
    invoke-static {v0, v4, v14}, Lq8/G0;->A(Landroid/view/View;FF)V

    .line 551
    .line 552
    .line 553
    :cond_22
    and-long v3, v30, v24

    .line 554
    .line 555
    cmp-long v0, v3, v18

    .line 556
    .line 557
    if-eqz v0, :cond_23

    .line 558
    .line 559
    iget-object v0, v1, Lq8/xc;->a0:Lcom/apple/android/music/common/views/RoundedRectangleMaskingFrameLayout;

    .line 560
    .line 561
    invoke-virtual {v0, v9}, Lcom/apple/android/music/common/views/RoundedRectangleMaskingFrameLayout;->setMaskInsetTop(F)V

    .line 562
    .line 563
    .line 564
    :cond_23
    and-long v3, v30, v26

    .line 565
    .line 566
    cmp-long v0, v3, v18

    .line 567
    .line 568
    if-eqz v0, :cond_24

    .line 569
    .line 570
    iget-object v0, v1, Lq8/xc;->a0:Lcom/apple/android/music/common/views/RoundedRectangleMaskingFrameLayout;

    .line 571
    .line 572
    invoke-virtual {v0, v2}, Lcom/apple/android/music/common/views/RoundedRectangleMaskingFrameLayout;->setMaskInsetBottom(F)V

    .line 573
    .line 574
    .line 575
    :cond_24
    const-wide/16 v2, 0x408

    .line 576
    .line 577
    and-long v2, v30, v2

    .line 578
    .line 579
    cmp-long v0, v2, v18

    .line 580
    .line 581
    if-eqz v0, :cond_25

    .line 582
    .line 583
    iget-object v0, v1, Lq8/xc;->a0:Lcom/apple/android/music/common/views/RoundedRectangleMaskingFrameLayout;

    .line 584
    .line 585
    invoke-virtual {v0, v8}, Lcom/apple/android/music/common/views/RoundedRectangleMaskingFrameLayout;->setMaskCornerRadiusTop(F)V

    .line 586
    .line 587
    .line 588
    :cond_25
    const-wide/16 v2, 0x404

    .line 589
    .line 590
    and-long v2, v30, v2

    .line 591
    .line 592
    cmp-long v0, v2, v18

    .line 593
    .line 594
    if-eqz v0, :cond_26

    .line 595
    .line 596
    iget-object v0, v1, Lq8/xc;->a0:Lcom/apple/android/music/common/views/RoundedRectangleMaskingFrameLayout;

    .line 597
    .line 598
    invoke-virtual {v0, v7}, Lcom/apple/android/music/common/views/RoundedRectangleMaskingFrameLayout;->setMaskCornerRadiusBottom(F)V

    .line 599
    .line 600
    .line 601
    :cond_26
    const-wide/16 v2, 0x480

    .line 602
    .line 603
    and-long v2, v30, v2

    .line 604
    .line 605
    cmp-long v0, v2, v18

    .line 606
    .line 607
    if-eqz v0, :cond_27

    .line 608
    .line 609
    iget-object v0, v1, Lq8/xc;->b0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 610
    .line 611
    invoke-static {v0, v11}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 612
    .line 613
    .line 614
    :cond_27
    const-wide/16 v2, 0x420

    .line 615
    .line 616
    and-long v2, v30, v2

    .line 617
    .line 618
    cmp-long v0, v2, v18

    .line 619
    .line 620
    if-eqz v0, :cond_28

    .line 621
    .line 622
    sget v0, Landroidx/databinding/ViewDataBinding;->L:I

    .line 623
    .line 624
    const/16 v2, 0xb

    .line 625
    .line 626
    if-lt v0, v2, :cond_28

    .line 627
    .line 628
    iget-object v0, v1, Lq8/xc;->c0:Lcom/google/android/material/card/MaterialCardView;

    .line 629
    .line 630
    move/from16 v1, v20

    .line 631
    .line 632
    invoke-virtual {v0, v1}, Landroid/view/View;->setActivated(Z)V

    .line 633
    .line 634
    .line 635
    :cond_28
    return-void

    .line 636
    :catchall_0
    move-exception v0

    .line 637
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 638
    throw v0
.end method

.method public final v()Z
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-wide v0, p0, Lq8/yc;->l0:J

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
    iput-wide v0, p0, Lq8/yc;->l0:J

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
