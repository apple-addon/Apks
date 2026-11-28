.class public final Lq8/kf;
.super Lq8/jf;
.source "MusicApp"


# instance fields
.field public final h0:Lcom/apple/android/music/common/CustomImageView;

.field public final i0:Lcom/apple/android/music/common/views/CustomTextView;

.field public j0:J


# direct methods
.method public constructor <init>(Landroidx/databinding/f;Landroid/view/View;)V
    .locals 4

    .line 1
    const/4 v0, 0x5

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
    check-cast v2, Lcom/apple/android/music/common/views/CustomTextView;

    .line 11
    .line 12
    const/4 v3, 0x4

    .line 13
    aget-object v3, v0, v3

    .line 14
    .line 15
    check-cast v3, Lcom/apple/android/music/common/views/CustomTextView;

    .line 16
    .line 17
    invoke-direct {p0, p1, p2, v2, v3}, Lq8/jf;-><init>(Landroidx/databinding/f;Landroid/view/View;Lcom/apple/android/music/common/views/CustomTextView;Lcom/apple/android/music/common/views/CustomTextView;)V

    .line 18
    .line 19
    .line 20
    const-wide/16 v2, -0x1

    .line 21
    .line 22
    iput-wide v2, p0, Lq8/kf;->j0:J

    .line 23
    .line 24
    iget-object p1, p0, Lq8/jf;->X:Lcom/apple/android/music/common/views/CustomTextView;

    .line 25
    .line 26
    invoke-virtual {p1, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 27
    .line 28
    .line 29
    iget-object p1, p0, Lq8/jf;->Y:Lcom/apple/android/music/common/views/CustomTextView;

    .line 30
    .line 31
    invoke-virtual {p1, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 32
    .line 33
    .line 34
    const/4 p1, 0x0

    .line 35
    aget-object p1, v0, p1

    .line 36
    .line 37
    check-cast p1, Landroid/widget/LinearLayout;

    .line 38
    .line 39
    invoke-virtual {p1, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 40
    .line 41
    .line 42
    const/4 p1, 0x1

    .line 43
    aget-object p1, v0, p1

    .line 44
    .line 45
    check-cast p1, Lcom/apple/android/music/common/CustomImageView;

    .line 46
    .line 47
    iput-object p1, p0, Lq8/kf;->h0:Lcom/apple/android/music/common/CustomImageView;

    .line 48
    .line 49
    invoke-virtual {p1, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 50
    .line 51
    .line 52
    const/4 p1, 0x2

    .line 53
    aget-object p1, v0, p1

    .line 54
    .line 55
    check-cast p1, Lcom/apple/android/music/common/views/CustomTextView;

    .line 56
    .line 57
    iput-object p1, p0, Lq8/kf;->i0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 58
    .line 59
    invoke-virtual {p1, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 60
    .line 61
    .line 62
    const p1, 0x7f0a02dc

    .line 63
    .line 64
    .line 65
    invoke-virtual {p2, p1, p0}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 66
    .line 67
    .line 68
    invoke-virtual {p0}, Lq8/kf;->x()V

    .line 69
    .line 70
    .line 71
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
    iput p1, p0, Lq8/jf;->Z:F

    .line 13
    .line 14
    monitor-enter p0

    .line 15
    :try_start_0
    iget-wide p1, p0, Lq8/kf;->j0:J

    .line 16
    .line 17
    const-wide/16 v2, 0x1

    .line 18
    .line 19
    or-long/2addr p1, v2

    .line 20
    iput-wide p1, p0, Lq8/kf;->j0:J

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
    iput-object p2, p0, Lq8/jf;->c0:Ljava/lang/String;

    .line 40
    .line 41
    monitor-enter p0

    .line 42
    :try_start_2
    iget-wide p1, p0, Lq8/kf;->j0:J

    .line 43
    .line 44
    const-wide/16 v2, 0x2

    .line 45
    .line 46
    or-long/2addr p1, v2

    .line 47
    iput-wide p1, p0, Lq8/kf;->j0:J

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
    iput-object p2, p0, Lq8/jf;->g0:Ljava/lang/String;

    .line 67
    .line 68
    monitor-enter p0

    .line 69
    :try_start_4
    iget-wide p1, p0, Lq8/kf;->j0:J

    .line 70
    .line 71
    const-wide/16 v2, 0x4

    .line 72
    .line 73
    or-long/2addr p1, v2

    .line 74
    iput-wide p1, p0, Lq8/kf;->j0:J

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
    const/16 v1, 0x89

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
    iput-boolean p1, p0, Lq8/jf;->b0:Z

    .line 98
    .line 99
    monitor-enter p0

    .line 100
    :try_start_6
    iget-wide p1, p0, Lq8/kf;->j0:J

    .line 101
    .line 102
    const-wide/16 v2, 0x8

    .line 103
    .line 104
    or-long/2addr p1, v2

    .line 105
    iput-wide p1, p0, Lq8/kf;->j0:J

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
    const/16 v1, 0x5d

    .line 119
    .line 120
    if-ne v1, p1, :cond_4

    .line 121
    .line 122
    check-cast p2, Ljava/lang/Integer;

    .line 123
    .line 124
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 125
    .line 126
    .line 127
    move-result p1

    .line 128
    iput p1, p0, Lq8/jf;->f0:I

    .line 129
    .line 130
    monitor-enter p0

    .line 131
    :try_start_8
    iget-wide p1, p0, Lq8/kf;->j0:J

    .line 132
    .line 133
    const-wide/16 v2, 0x10

    .line 134
    .line 135
    or-long/2addr p1, v2

    .line 136
    iput-wide p1, p0, Lq8/kf;->j0:J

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
    const/16 v1, 0x6c

    .line 150
    .line 151
    if-ne v1, p1, :cond_5

    .line 152
    .line 153
    check-cast p2, Ljava/lang/String;

    .line 154
    .line 155
    iput-object p2, p0, Lq8/jf;->e0:Ljava/lang/String;

    .line 156
    .line 157
    monitor-enter p0

    .line 158
    :try_start_a
    iget-wide p1, p0, Lq8/kf;->j0:J

    .line 159
    .line 160
    const-wide/16 v2, 0x20

    .line 161
    .line 162
    or-long/2addr p1, v2

    .line 163
    iput-wide p1, p0, Lq8/kf;->j0:J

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
    const/16 v1, 0x1a8

    .line 177
    .line 178
    if-ne v1, p1, :cond_6

    .line 179
    .line 180
    check-cast p2, Ljava/lang/String;

    .line 181
    .line 182
    iput-object p2, p0, Lq8/jf;->d0:Ljava/lang/String;

    .line 183
    .line 184
    monitor-enter p0

    .line 185
    :try_start_c
    iget-wide p1, p0, Lq8/kf;->j0:J

    .line 186
    .line 187
    const-wide/16 v2, 0x40

    .line 188
    .line 189
    or-long/2addr p1, v2

    .line 190
    iput-wide p1, p0, Lq8/kf;->j0:J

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
    iput-object p2, p0, Lq8/jf;->a0:Ljava/lang/String;

    .line 210
    .line 211
    monitor-enter p0

    .line 212
    :try_start_e
    iget-wide p1, p0, Lq8/kf;->j0:J

    .line 213
    .line 214
    const-wide/16 v2, 0x80

    .line 215
    .line 216
    or-long/2addr p1, v2

    .line 217
    iput-wide p1, p0, Lq8/kf;->j0:J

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
    const/4 p0, 0x0

    .line 231
    return p0
.end method

.method public final l()V
    .locals 27

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v2, v1, Lq8/kf;->j0:J

    .line 5
    .line 6
    const-wide/16 v4, 0x0

    .line 7
    .line 8
    iput-wide v4, v1, Lq8/kf;->j0:J

    .line 9
    .line 10
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    iget v0, v1, Lq8/jf;->Z:F

    .line 12
    .line 13
    iget-object v6, v1, Lq8/jf;->c0:Ljava/lang/String;

    .line 14
    .line 15
    iget-object v9, v1, Lq8/jf;->g0:Ljava/lang/String;

    .line 16
    .line 17
    iget-boolean v7, v1, Lq8/jf;->b0:Z

    .line 18
    .line 19
    iget v8, v1, Lq8/jf;->f0:I

    .line 20
    .line 21
    iget-object v10, v1, Lq8/jf;->e0:Ljava/lang/String;

    .line 22
    .line 23
    iget-object v11, v1, Lq8/jf;->d0:Ljava/lang/String;

    .line 24
    .line 25
    iget-object v12, v1, Lq8/jf;->a0:Ljava/lang/String;

    .line 26
    .line 27
    const-wide/16 v13, 0x114

    .line 28
    .line 29
    and-long v15, v2, v13

    .line 30
    .line 31
    cmp-long v15, v15, v4

    .line 32
    .line 33
    const/16 v16, 0x0

    .line 34
    .line 35
    move-wide/from16 v18, v4

    .line 36
    .line 37
    if-eqz v15, :cond_4

    .line 38
    .line 39
    const/4 v4, 0x6

    .line 40
    if-ne v8, v4, :cond_0

    .line 41
    .line 42
    const/4 v4, 0x1

    .line 43
    goto :goto_0

    .line 44
    :cond_0
    move/from16 v4, v16

    .line 45
    .line 46
    :goto_0
    if-eqz v15, :cond_2

    .line 47
    .line 48
    if-eqz v4, :cond_1

    .line 49
    .line 50
    const-wide/16 v20, 0x4000

    .line 51
    .line 52
    :goto_1
    or-long v2, v2, v20

    .line 53
    .line 54
    goto :goto_2

    .line 55
    :cond_1
    const-wide/16 v20, 0x2000

    .line 56
    .line 57
    goto :goto_1

    .line 58
    :cond_2
    :goto_2
    if-eqz v4, :cond_3

    .line 59
    .line 60
    sget-object v4, Lcom/apple/android/music/i0;->CIRCLE:Lcom/apple/android/music/i0;

    .line 61
    .line 62
    goto :goto_3

    .line 63
    :cond_3
    sget-object v4, Lcom/apple/android/music/i0;->SQUARE:Lcom/apple/android/music/i0;

    .line 64
    .line 65
    goto :goto_3

    .line 66
    :cond_4
    const/4 v4, 0x0

    .line 67
    :goto_3
    const-wide/16 v20, 0x120

    .line 68
    .line 69
    and-long v22, v2, v20

    .line 70
    .line 71
    cmp-long v5, v22, v18

    .line 72
    .line 73
    const/16 v8, 0x8

    .line 74
    .line 75
    if-eqz v5, :cond_7

    .line 76
    .line 77
    invoke-static {v10}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 78
    .line 79
    .line 80
    move-result v15

    .line 81
    if-eqz v5, :cond_6

    .line 82
    .line 83
    if-eqz v15, :cond_5

    .line 84
    .line 85
    const-wide/16 v22, 0x1000

    .line 86
    .line 87
    :goto_4
    or-long v2, v2, v22

    .line 88
    .line 89
    goto :goto_5

    .line 90
    :cond_5
    const-wide/16 v22, 0x800

    .line 91
    .line 92
    goto :goto_4

    .line 93
    :cond_6
    :goto_5
    if-eqz v15, :cond_7

    .line 94
    .line 95
    move v5, v8

    .line 96
    goto :goto_6

    .line 97
    :cond_7
    move/from16 v5, v16

    .line 98
    .line 99
    :goto_6
    const-wide/16 v22, 0x140

    .line 100
    .line 101
    and-long v24, v2, v22

    .line 102
    .line 103
    cmp-long v15, v24, v18

    .line 104
    .line 105
    if-eqz v15, :cond_a

    .line 106
    .line 107
    invoke-static {v11}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 108
    .line 109
    .line 110
    move-result v17

    .line 111
    if-eqz v15, :cond_9

    .line 112
    .line 113
    if-eqz v17, :cond_8

    .line 114
    .line 115
    const-wide/16 v24, 0x400

    .line 116
    .line 117
    :goto_7
    or-long v2, v2, v24

    .line 118
    .line 119
    goto :goto_8

    .line 120
    :cond_8
    const-wide/16 v24, 0x200

    .line 121
    .line 122
    goto :goto_7

    .line 123
    :cond_9
    :goto_8
    if-eqz v17, :cond_a

    .line 124
    .line 125
    move/from16 v16, v8

    .line 126
    .line 127
    :cond_a
    move/from16 v8, v16

    .line 128
    .line 129
    and-long v15, v2, v22

    .line 130
    .line 131
    cmp-long v15, v15, v18

    .line 132
    .line 133
    if-eqz v15, :cond_b

    .line 134
    .line 135
    iget-object v15, v1, Lq8/jf;->X:Lcom/apple/android/music/common/views/CustomTextView;

    .line 136
    .line 137
    invoke-static {v15, v11}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 138
    .line 139
    .line 140
    iget-object v11, v1, Lq8/jf;->X:Lcom/apple/android/music/common/views/CustomTextView;

    .line 141
    .line 142
    invoke-virtual {v11, v8}, Landroid/view/View;->setVisibility(I)V

    .line 143
    .line 144
    .line 145
    :cond_b
    and-long v15, v2, v20

    .line 146
    .line 147
    cmp-long v8, v15, v18

    .line 148
    .line 149
    if-eqz v8, :cond_c

    .line 150
    .line 151
    iget-object v8, v1, Lq8/jf;->Y:Lcom/apple/android/music/common/views/CustomTextView;

    .line 152
    .line 153
    invoke-static {v8, v10}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 154
    .line 155
    .line 156
    iget-object v8, v1, Lq8/jf;->Y:Lcom/apple/android/music/common/views/CustomTextView;

    .line 157
    .line 158
    invoke-virtual {v8, v5}, Landroid/view/View;->setVisibility(I)V

    .line 159
    .line 160
    .line 161
    :cond_c
    const-wide/16 v10, 0x101

    .line 162
    .line 163
    and-long/2addr v10, v2

    .line 164
    cmp-long v5, v10, v18

    .line 165
    .line 166
    if-eqz v5, :cond_d

    .line 167
    .line 168
    iget-object v5, v1, Lq8/kf;->h0:Lcom/apple/android/music/common/CustomImageView;

    .line 169
    .line 170
    invoke-virtual {v5, v0}, Lcom/apple/android/music/common/CustomImageView;->setAspectRatio(F)V

    .line 171
    .line 172
    .line 173
    :cond_d
    and-long v10, v2, v13

    .line 174
    .line 175
    cmp-long v0, v10, v18

    .line 176
    .line 177
    if-eqz v0, :cond_e

    .line 178
    .line 179
    iget-object v0, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 180
    .line 181
    check-cast v0, Lq8/w0;

    .line 182
    .line 183
    iget-object v8, v1, Lq8/kf;->h0:Lcom/apple/android/music/common/CustomImageView;

    .line 184
    .line 185
    const/16 v16, 0x0

    .line 186
    .line 187
    const/16 v17, 0x0

    .line 188
    .line 189
    const/4 v10, 0x0

    .line 190
    const/4 v11, 0x0

    .line 191
    const/4 v13, 0x0

    .line 192
    const/4 v14, 0x0

    .line 193
    const/4 v15, 0x0

    .line 194
    move/from16 v26, v7

    .line 195
    .line 196
    move-object v7, v0

    .line 197
    move/from16 v0, v26

    .line 198
    .line 199
    move-object/from16 v26, v12

    .line 200
    .line 201
    move-object v12, v4

    .line 202
    move-object/from16 v4, v26

    .line 203
    .line 204
    invoke-static/range {v7 .. v17}, Lq8/G0;->m(Lq8/w0;Landroid/view/View;Ljava/lang/String;Lcom/apple/android/music/model/CollectionItemView;Lj7/a;Lcom/apple/android/music/i0;[Ljava/lang/String;Ljava/lang/Integer;Lq8/G0$c;FLcom/apple/android/music/model/ArtworkVariantType;)V

    .line 205
    .line 206
    .line 207
    goto :goto_9

    .line 208
    :cond_e
    move v0, v7

    .line 209
    move-object v4, v12

    .line 210
    :goto_9
    const-wide/16 v7, 0x180

    .line 211
    .line 212
    and-long/2addr v7, v2

    .line 213
    cmp-long v5, v7, v18

    .line 214
    .line 215
    if-eqz v5, :cond_f

    .line 216
    .line 217
    iget-object v5, v1, Lq8/kf;->i0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 218
    .line 219
    invoke-static {v5, v4}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 220
    .line 221
    .line 222
    :cond_f
    const-wide/16 v7, 0x102

    .line 223
    .line 224
    and-long/2addr v7, v2

    .line 225
    cmp-long v5, v7, v18

    .line 226
    .line 227
    if-eqz v5, :cond_10

    .line 228
    .line 229
    sget v5, Landroidx/databinding/ViewDataBinding;->L:I

    .line 230
    .line 231
    const/4 v7, 0x4

    .line 232
    if-lt v5, v7, :cond_10

    .line 233
    .line 234
    iget-object v5, v1, Lq8/kf;->i0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 235
    .line 236
    invoke-virtual {v5, v6}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 237
    .line 238
    .line 239
    :cond_10
    const-wide/16 v5, 0x188

    .line 240
    .line 241
    and-long/2addr v2, v5

    .line 242
    cmp-long v2, v2, v18

    .line 243
    .line 244
    if-eqz v2, :cond_11

    .line 245
    .line 246
    iget-object v1, v1, Lq8/kf;->i0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 247
    .line 248
    invoke-static {v1, v0, v4}, Lq8/T1;->b(Lcom/apple/android/music/common/views/CustomTextView;ZLjava/lang/CharSequence;)V

    .line 249
    .line 250
    .line 251
    :cond_11
    return-void

    .line 252
    :catchall_0
    move-exception v0

    .line 253
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 254
    throw v0
.end method

.method public final v()Z
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-wide v0, p0, Lq8/kf;->j0:J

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
    const-wide/16 v0, 0x100

    .line 3
    .line 4
    :try_start_0
    iput-wide v0, p0, Lq8/kf;->j0:J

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
