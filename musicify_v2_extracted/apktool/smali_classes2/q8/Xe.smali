.class public final Lq8/Xe;
.super Lq8/We;
.source "MusicApp"


# instance fields
.field public final l0:Lcom/apple/android/music/common/CustomImageView;

.field public m0:J


# direct methods
.method public constructor <init>(Landroidx/databinding/f;Landroid/view/View;)V
    .locals 11

    .line 1
    const/4 v0, 0x7

    .line 2
    const/4 v1, 0x0

    .line 3
    invoke-static {p1, p2, v0, v1, v1}, Landroidx/databinding/ViewDataBinding;->C(Landroidx/databinding/f;Landroid/view/View;ILandroidx/databinding/ViewDataBinding$f;Landroid/util/SparseIntArray;)[Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const/4 v2, 0x3

    .line 8
    aget-object v2, v0, v2

    .line 9
    .line 10
    move-object v6, v2

    .line 11
    check-cast v6, Lcom/apple/android/music/common/views/CustomTextView;

    .line 12
    .line 13
    const/4 v2, 0x6

    .line 14
    aget-object v2, v0, v2

    .line 15
    .line 16
    move-object v7, v2

    .line 17
    check-cast v7, Lcom/apple/android/music/common/SwipingPageHeaderActionButton;

    .line 18
    .line 19
    const/4 v2, 0x1

    .line 20
    aget-object v2, v0, v2

    .line 21
    .line 22
    move-object v8, v2

    .line 23
    check-cast v8, Landroid/widget/ImageView;

    .line 24
    .line 25
    const/4 v2, 0x5

    .line 26
    aget-object v2, v0, v2

    .line 27
    .line 28
    move-object v9, v2

    .line 29
    check-cast v9, Lcom/apple/android/music/common/views/CustomTextView;

    .line 30
    .line 31
    const/4 v2, 0x4

    .line 32
    aget-object v2, v0, v2

    .line 33
    .line 34
    move-object v10, v2

    .line 35
    check-cast v10, Lcom/apple/android/music/common/views/CustomTextView;

    .line 36
    .line 37
    move-object v3, p0

    .line 38
    move-object v4, p1

    .line 39
    move-object v5, p2

    .line 40
    invoke-direct/range {v3 .. v10}, Lq8/We;-><init>(Landroidx/databinding/f;Landroid/view/View;Lcom/apple/android/music/common/views/CustomTextView;Lcom/apple/android/music/common/SwipingPageHeaderActionButton;Landroid/widget/ImageView;Lcom/apple/android/music/common/views/CustomTextView;Lcom/apple/android/music/common/views/CustomTextView;)V

    .line 41
    .line 42
    .line 43
    const-wide/16 p0, -0x1

    .line 44
    .line 45
    iput-wide p0, v3, Lq8/Xe;->m0:J

    .line 46
    .line 47
    iget-object p0, v3, Lq8/We;->X:Lcom/apple/android/music/common/views/CustomTextView;

    .line 48
    .line 49
    invoke-virtual {p0, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 50
    .line 51
    .line 52
    iget-object p0, v3, Lq8/We;->Y:Lcom/apple/android/music/common/SwipingPageHeaderActionButton;

    .line 53
    .line 54
    invoke-virtual {p0, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 55
    .line 56
    .line 57
    iget-object p0, v3, Lq8/We;->Z:Landroid/widget/ImageView;

    .line 58
    .line 59
    invoke-virtual {p0, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 60
    .line 61
    .line 62
    const/4 p0, 0x0

    .line 63
    aget-object p0, v0, p0

    .line 64
    .line 65
    check-cast p0, Landroid/widget/LinearLayout;

    .line 66
    .line 67
    invoke-virtual {p0, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 68
    .line 69
    .line 70
    const/4 p0, 0x2

    .line 71
    aget-object p0, v0, p0

    .line 72
    .line 73
    check-cast p0, Lcom/apple/android/music/common/CustomImageView;

    .line 74
    .line 75
    iput-object p0, v3, Lq8/Xe;->l0:Lcom/apple/android/music/common/CustomImageView;

    .line 76
    .line 77
    invoke-virtual {p0, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 78
    .line 79
    .line 80
    iget-object p0, v3, Lq8/We;->a0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 81
    .line 82
    invoke-virtual {p0, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 83
    .line 84
    .line 85
    iget-object p0, v3, Lq8/We;->b0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 86
    .line 87
    invoke-virtual {p0, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 88
    .line 89
    .line 90
    const p0, 0x7f0a02dc

    .line 91
    .line 92
    .line 93
    invoke-virtual {v5, p0, v3}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 94
    .line 95
    .line 96
    invoke-virtual {v3}, Lq8/Xe;->x()V

    .line 97
    .line 98
    .line 99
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
    move-result p1

    .line 12
    iput p1, p0, Lq8/We;->f0:F

    .line 13
    .line 14
    monitor-enter p0

    .line 15
    :try_start_0
    iget-wide p1, p0, Lq8/Xe;->m0:J

    .line 16
    .line 17
    const-wide/16 v2, 0x1

    .line 18
    .line 19
    or-long/2addr p1, v2

    .line 20
    iput-wide p1, p0, Lq8/Xe;->m0:J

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
    const/16 v1, 0x173

    .line 34
    .line 35
    if-ne v1, p1, :cond_1

    .line 36
    .line 37
    check-cast p2, Ljava/lang/String;

    .line 38
    .line 39
    iput-object p2, p0, Lq8/We;->c0:Ljava/lang/String;

    .line 40
    .line 41
    monitor-enter p0

    .line 42
    :try_start_2
    iget-wide p1, p0, Lq8/Xe;->m0:J

    .line 43
    .line 44
    const-wide/16 v2, 0x2

    .line 45
    .line 46
    or-long/2addr p1, v2

    .line 47
    iput-wide p1, p0, Lq8/Xe;->m0:J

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
    const/16 v1, 0xe0

    .line 61
    .line 62
    if-ne v1, p1, :cond_2

    .line 63
    .line 64
    check-cast p2, Ljava/lang/Boolean;

    .line 65
    .line 66
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 67
    .line 68
    .line 69
    move-result p1

    .line 70
    iput-boolean p1, p0, Lq8/We;->j0:Z

    .line 71
    .line 72
    monitor-enter p0

    .line 73
    :try_start_4
    iget-wide p1, p0, Lq8/Xe;->m0:J

    .line 74
    .line 75
    const-wide/16 v2, 0x4

    .line 76
    .line 77
    or-long/2addr p1, v2

    .line 78
    iput-wide p1, p0, Lq8/Xe;->m0:J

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
    const/16 v1, 0xbe

    .line 92
    .line 93
    if-ne v1, p1, :cond_3

    .line 94
    .line 95
    check-cast p2, Ljava/lang/String;

    .line 96
    .line 97
    iput-object p2, p0, Lq8/We;->g0:Ljava/lang/String;

    .line 98
    .line 99
    monitor-enter p0

    .line 100
    :try_start_6
    iget-wide p1, p0, Lq8/Xe;->m0:J

    .line 101
    .line 102
    const-wide/16 v2, 0x8

    .line 103
    .line 104
    or-long/2addr p1, v2

    .line 105
    iput-wide p1, p0, Lq8/Xe;->m0:J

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
    const/16 v1, 0xdf

    .line 119
    .line 120
    if-ne v1, p1, :cond_4

    .line 121
    .line 122
    check-cast p2, Ljava/lang/Boolean;

    .line 123
    .line 124
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 125
    .line 126
    .line 127
    move-result p1

    .line 128
    iput-boolean p1, p0, Lq8/We;->k0:Z

    .line 129
    .line 130
    monitor-enter p0

    .line 131
    :try_start_8
    iget-wide p1, p0, Lq8/Xe;->m0:J

    .line 132
    .line 133
    const-wide/16 v2, 0x10

    .line 134
    .line 135
    or-long/2addr p1, v2

    .line 136
    iput-wide p1, p0, Lq8/Xe;->m0:J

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
    iput-object p2, p0, Lq8/We;->e0:Ljava/lang/String;

    .line 156
    .line 157
    monitor-enter p0

    .line 158
    :try_start_a
    iget-wide p1, p0, Lq8/Xe;->m0:J

    .line 159
    .line 160
    const-wide/16 v2, 0x20

    .line 161
    .line 162
    or-long/2addr p1, v2

    .line 163
    iput-wide p1, p0, Lq8/Xe;->m0:J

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
    const/16 v1, 0x1a

    .line 177
    .line 178
    if-ne v1, p1, :cond_6

    .line 179
    .line 180
    check-cast p2, Ljava/lang/String;

    .line 181
    .line 182
    iput-object p2, p0, Lq8/We;->h0:Ljava/lang/String;

    .line 183
    .line 184
    monitor-enter p0

    .line 185
    :try_start_c
    iget-wide p1, p0, Lq8/Xe;->m0:J

    .line 186
    .line 187
    const-wide/16 v2, 0x40

    .line 188
    .line 189
    or-long/2addr p1, v2

    .line 190
    iput-wide p1, p0, Lq8/Xe;->m0:J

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
    const/16 v1, 0x1b9

    .line 204
    .line 205
    if-ne v1, p1, :cond_7

    .line 206
    .line 207
    check-cast p2, Ljava/lang/String;

    .line 208
    .line 209
    iput-object p2, p0, Lq8/We;->d0:Ljava/lang/String;

    .line 210
    .line 211
    monitor-enter p0

    .line 212
    :try_start_e
    iget-wide p1, p0, Lq8/Xe;->m0:J

    .line 213
    .line 214
    const-wide/16 v2, 0x80

    .line 215
    .line 216
    or-long/2addr p1, v2

    .line 217
    iput-wide p1, p0, Lq8/Xe;->m0:J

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
    const/16 v1, 0x38

    .line 231
    .line 232
    if-ne v1, p1, :cond_8

    .line 233
    .line 234
    check-cast p2, Ljava/lang/Integer;

    .line 235
    .line 236
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 237
    .line 238
    .line 239
    move-result p1

    .line 240
    iput p1, p0, Lq8/We;->i0:I

    .line 241
    .line 242
    monitor-enter p0

    .line 243
    :try_start_10
    iget-wide p1, p0, Lq8/Xe;->m0:J

    .line 244
    .line 245
    const-wide/16 v2, 0x100

    .line 246
    .line 247
    or-long/2addr p1, v2

    .line 248
    iput-wide p1, p0, Lq8/Xe;->m0:J

    .line 249
    .line 250
    monitor-exit p0
    :try_end_10
    .catchall {:try_start_10 .. :try_end_10} :catchall_8

    .line 251
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 252
    .line 253
    .line 254
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 255
    .line 256
    .line 257
    return v0

    .line 258
    :catchall_8
    move-exception p1

    .line 259
    :try_start_11
    monitor-exit p0
    :try_end_11
    .catchall {:try_start_11 .. :try_end_11} :catchall_8

    .line 260
    throw p1

    .line 261
    :cond_8
    const/4 p0, 0x0

    .line 262
    return p0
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
    iget-wide v2, v1, Lq8/Xe;->m0:J

    .line 5
    .line 6
    const-wide/16 v4, 0x0

    .line 7
    .line 8
    iput-wide v4, v1, Lq8/Xe;->m0:J

    .line 9
    .line 10
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    iget v0, v1, Lq8/We;->f0:F

    .line 12
    .line 13
    iget-object v6, v1, Lq8/We;->c0:Ljava/lang/String;

    .line 14
    .line 15
    iget-boolean v7, v1, Lq8/We;->j0:Z

    .line 16
    .line 17
    iget-object v10, v1, Lq8/We;->g0:Ljava/lang/String;

    .line 18
    .line 19
    iget-boolean v8, v1, Lq8/We;->k0:Z

    .line 20
    .line 21
    iget-object v9, v1, Lq8/We;->e0:Ljava/lang/String;

    .line 22
    .line 23
    iget-object v11, v1, Lq8/We;->h0:Ljava/lang/String;

    .line 24
    .line 25
    iget-object v12, v1, Lq8/We;->d0:Ljava/lang/String;

    .line 26
    .line 27
    iget v13, v1, Lq8/We;->i0:I

    .line 28
    .line 29
    const-wide/16 v14, 0x204

    .line 30
    .line 31
    and-long v16, v2, v14

    .line 32
    .line 33
    cmp-long v16, v16, v4

    .line 34
    .line 35
    move-wide/from16 v17, v14

    .line 36
    .line 37
    const/4 v14, 0x0

    .line 38
    if-eqz v16, :cond_3

    .line 39
    .line 40
    if-eqz v16, :cond_1

    .line 41
    .line 42
    if-eqz v7, :cond_0

    .line 43
    .line 44
    const-wide/16 v15, 0x800

    .line 45
    .line 46
    :goto_0
    or-long/2addr v2, v15

    .line 47
    goto :goto_1

    .line 48
    :cond_0
    const-wide/16 v15, 0x400

    .line 49
    .line 50
    goto :goto_0

    .line 51
    :cond_1
    :goto_1
    if-eqz v7, :cond_2

    .line 52
    .line 53
    goto :goto_2

    .line 54
    :cond_2
    const/4 v7, 0x4

    .line 55
    goto :goto_3

    .line 56
    :cond_3
    :goto_2
    move v7, v14

    .line 57
    :goto_3
    const-wide/16 v15, 0x208

    .line 58
    .line 59
    and-long/2addr v15, v2

    .line 60
    cmp-long v15, v15, v4

    .line 61
    .line 62
    const-wide/16 v19, 0x290

    .line 63
    .line 64
    and-long v19, v2, v19

    .line 65
    .line 66
    cmp-long v19, v19, v4

    .line 67
    .line 68
    const-wide/16 v20, 0x220

    .line 69
    .line 70
    and-long v20, v2, v20

    .line 71
    .line 72
    cmp-long v20, v20, v4

    .line 73
    .line 74
    const-wide/16 v21, 0x240

    .line 75
    .line 76
    and-long v21, v2, v21

    .line 77
    .line 78
    cmp-long v16, v21, v4

    .line 79
    .line 80
    const-wide/16 v21, 0x300

    .line 81
    .line 82
    and-long v21, v2, v21

    .line 83
    .line 84
    cmp-long v21, v21, v4

    .line 85
    .line 86
    const-wide/16 v22, 0x202

    .line 87
    .line 88
    and-long v22, v2, v22

    .line 89
    .line 90
    cmp-long v22, v22, v4

    .line 91
    .line 92
    if-eqz v22, :cond_4

    .line 93
    .line 94
    iget-object v4, v1, Lq8/We;->X:Lcom/apple/android/music/common/views/CustomTextView;

    .line 95
    .line 96
    invoke-static {v4, v6}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 97
    .line 98
    .line 99
    :cond_4
    if-eqz v21, :cond_5

    .line 100
    .line 101
    iget-object v4, v1, Lq8/We;->Y:Lcom/apple/android/music/common/SwipingPageHeaderActionButton;

    .line 102
    .line 103
    const-wide/16 v5, 0x0

    .line 104
    .line 105
    invoke-static {v4, v13, v14, v5, v6}, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->d(Lcom/apple/android/music/common/SwipingAddDownloadStateButton;IIJ)V

    .line 106
    .line 107
    .line 108
    goto :goto_4

    .line 109
    :cond_5
    const-wide/16 v5, 0x0

    .line 110
    .line 111
    :goto_4
    and-long v13, v2, v17

    .line 112
    .line 113
    cmp-long v4, v13, v5

    .line 114
    .line 115
    if-eqz v4, :cond_6

    .line 116
    .line 117
    iget-object v4, v1, Lq8/We;->Z:Landroid/widget/ImageView;

    .line 118
    .line 119
    invoke-virtual {v4, v7}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 120
    .line 121
    .line 122
    :cond_6
    if-eqz v16, :cond_7

    .line 123
    .line 124
    iget-object v4, v1, Lq8/Xe;->l0:Lcom/apple/android/music/common/CustomImageView;

    .line 125
    .line 126
    invoke-virtual {v4, v11}, Lcom/apple/android/music/common/CustomImageView;->setBackgroundColor(Ljava/lang/String;)V

    .line 127
    .line 128
    .line 129
    :cond_7
    const-wide/16 v4, 0x201

    .line 130
    .line 131
    and-long/2addr v4, v2

    .line 132
    const-wide/16 v22, 0x0

    .line 133
    .line 134
    cmp-long v4, v4, v22

    .line 135
    .line 136
    if-eqz v4, :cond_8

    .line 137
    .line 138
    iget-object v4, v1, Lq8/Xe;->l0:Lcom/apple/android/music/common/CustomImageView;

    .line 139
    .line 140
    invoke-virtual {v4, v0}, Lcom/apple/android/music/common/CustomImageView;->setAspectRatio(F)V

    .line 141
    .line 142
    .line 143
    :cond_8
    if-eqz v15, :cond_9

    .line 144
    .line 145
    iget-object v0, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 146
    .line 147
    check-cast v0, Lq8/w0;

    .line 148
    .line 149
    move-object v4, v9

    .line 150
    iget-object v9, v1, Lq8/Xe;->l0:Lcom/apple/android/music/common/CustomImageView;

    .line 151
    .line 152
    sget-object v15, Lcom/apple/android/music/i0;->SQUARE:Lcom/apple/android/music/i0;

    .line 153
    .line 154
    const/4 v14, 0x0

    .line 155
    const/16 v16, 0x0

    .line 156
    .line 157
    const/4 v11, 0x0

    .line 158
    move-object v5, v12

    .line 159
    const/4 v12, 0x0

    .line 160
    const/4 v13, 0x0

    .line 161
    const/16 v17, 0x0

    .line 162
    .line 163
    const/16 v18, 0x0

    .line 164
    .line 165
    move/from16 v24, v8

    .line 166
    .line 167
    move-object v8, v0

    .line 168
    move/from16 v0, v24

    .line 169
    .line 170
    invoke-static/range {v8 .. v18}, Lq8/G0;->n(Lq8/w0;Landroid/view/View;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;ZLj7/a;Lcom/apple/android/music/i0;Ljava/lang/Integer;IZ)V

    .line 171
    .line 172
    .line 173
    goto :goto_5

    .line 174
    :cond_9
    move v0, v8

    .line 175
    move-object v4, v9

    .line 176
    move-object v5, v12

    .line 177
    :goto_5
    if-eqz v20, :cond_a

    .line 178
    .line 179
    iget-object v6, v1, Lq8/We;->a0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 180
    .line 181
    invoke-static {v6, v4}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 182
    .line 183
    .line 184
    :cond_a
    const-wide/16 v6, 0x280

    .line 185
    .line 186
    and-long/2addr v2, v6

    .line 187
    const-wide/16 v22, 0x0

    .line 188
    .line 189
    cmp-long v2, v2, v22

    .line 190
    .line 191
    if-eqz v2, :cond_b

    .line 192
    .line 193
    iget-object v2, v1, Lq8/We;->b0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 194
    .line 195
    invoke-static {v2, v5}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 196
    .line 197
    .line 198
    :cond_b
    if-eqz v19, :cond_c

    .line 199
    .line 200
    iget-object v1, v1, Lq8/We;->b0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 201
    .line 202
    invoke-static {v1, v0, v5}, Lq8/T1;->b(Lcom/apple/android/music/common/views/CustomTextView;ZLjava/lang/CharSequence;)V

    .line 203
    .line 204
    .line 205
    :cond_c
    return-void

    .line 206
    :catchall_0
    move-exception v0

    .line 207
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 208
    throw v0
.end method

.method public final v()Z
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-wide v0, p0, Lq8/Xe;->m0:J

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
    iput-wide v0, p0, Lq8/Xe;->m0:J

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
