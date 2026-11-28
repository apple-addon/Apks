.class public final Lq8/I3;
.super Lq8/H3;
.source "MusicApp"


# instance fields
.field public h0:J


# direct methods
.method public constructor <init>(Landroidx/databinding/f;[Landroid/view/View;)V
    .locals 10

    .line 1
    const/4 v0, 0x4

    .line 2
    const/4 v1, 0x0

    .line 3
    invoke-static {p1, p2, v0, v1}, Landroidx/databinding/ViewDataBinding;->G(Landroidx/databinding/f;[Landroid/view/View;ILandroid/util/SparseIntArray;)[Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const/4 v2, 0x0

    .line 8
    aget-object v5, p2, v2

    .line 9
    .line 10
    const/4 v3, 0x3

    .line 11
    aget-object v3, v0, v3

    .line 12
    .line 13
    move-object v6, v3

    .line 14
    check-cast v6, Lcom/apple/android/music/common/views/CustomTextView;

    .line 15
    .line 16
    const/4 v3, 0x1

    .line 17
    aget-object v3, v0, v3

    .line 18
    .line 19
    move-object v7, v3

    .line 20
    check-cast v7, Lcom/apple/android/music/common/views/CustomTextView;

    .line 21
    .line 22
    const/4 v3, 0x2

    .line 23
    aget-object v3, v0, v3

    .line 24
    .line 25
    move-object v8, v3

    .line 26
    check-cast v8, Lcom/apple/android/music/common/views/CustomTextView;

    .line 27
    .line 28
    aget-object v0, v0, v2

    .line 29
    .line 30
    move-object v9, v0

    .line 31
    check-cast v9, Lcom/apple/android/music/common/views/CustomTextView;

    .line 32
    .line 33
    move-object v3, p0

    .line 34
    move-object v4, p1

    .line 35
    invoke-direct/range {v3 .. v9}, Lq8/H3;-><init>(Landroidx/databinding/f;Landroid/view/View;Lcom/apple/android/music/common/views/CustomTextView;Lcom/apple/android/music/common/views/CustomTextView;Lcom/apple/android/music/common/views/CustomTextView;Lcom/apple/android/music/common/views/CustomTextView;)V

    .line 36
    .line 37
    .line 38
    const-wide/16 p0, -0x1

    .line 39
    .line 40
    iput-wide p0, v3, Lq8/I3;->h0:J

    .line 41
    .line 42
    iget-object p0, v3, Lq8/H3;->X:Lcom/apple/android/music/common/views/CustomTextView;

    .line 43
    .line 44
    invoke-virtual {p0, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 45
    .line 46
    .line 47
    iget-object p0, v3, Lq8/H3;->Y:Lcom/apple/android/music/common/views/CustomTextView;

    .line 48
    .line 49
    invoke-virtual {p0, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 50
    .line 51
    .line 52
    iget-object p0, v3, Lq8/H3;->Z:Lcom/apple/android/music/common/views/CustomTextView;

    .line 53
    .line 54
    invoke-virtual {p0, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 55
    .line 56
    .line 57
    iget-object p0, v3, Lq8/H3;->a0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 58
    .line 59
    invoke-virtual {p0, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 60
    .line 61
    .line 62
    invoke-virtual {v3, p2}, Landroidx/databinding/ViewDataBinding;->i0([Landroid/view/View;)V

    .line 63
    .line 64
    .line 65
    invoke-virtual {v3}, Lq8/I3;->x()V

    .line 66
    .line 67
    .line 68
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
    .locals 2

    .line 1
    const/16 v0, 0xd8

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
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    invoke-virtual {p0, p1}, Lq8/I3;->r0(Z)V

    .line 13
    .line 14
    .line 15
    return v1

    .line 16
    :cond_0
    const/16 v0, 0x60

    .line 17
    .line 18
    if-ne v0, p1, :cond_1

    .line 19
    .line 20
    check-cast p2, Ljava/lang/String;

    .line 21
    .line 22
    invoke-virtual {p0, p2}, Lq8/I3;->setCopyright(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    return v1

    .line 26
    :cond_1
    const/16 v0, 0x1a

    .line 27
    .line 28
    if-ne v0, p1, :cond_2

    .line 29
    .line 30
    check-cast p2, Ljava/lang/Integer;

    .line 31
    .line 32
    invoke-virtual {p0, p2}, Lq8/I3;->o0(Ljava/lang/Integer;)V

    .line 33
    .line 34
    .line 35
    return v1

    .line 36
    :cond_2
    const/16 v0, 0x77

    .line 37
    .line 38
    if-ne v0, p1, :cond_3

    .line 39
    .line 40
    check-cast p2, Ljava/lang/String;

    .line 41
    .line 42
    invoke-virtual {p0, p2}, Lq8/I3;->p0(Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    return v1

    .line 46
    :cond_3
    const/16 v0, 0xd3

    .line 47
    .line 48
    if-ne v0, p1, :cond_4

    .line 49
    .line 50
    check-cast p2, Ljava/lang/Boolean;

    .line 51
    .line 52
    invoke-virtual {p0, p2}, Lq8/I3;->q0(Ljava/lang/Boolean;)V

    .line 53
    .line 54
    .line 55
    return v1

    .line 56
    :cond_4
    const/16 v0, 0x166

    .line 57
    .line 58
    if-ne v0, p1, :cond_5

    .line 59
    .line 60
    check-cast p2, Ljava/lang/String;

    .line 61
    .line 62
    invoke-virtual {p0, p2}, Lq8/I3;->s0(Ljava/lang/String;)V

    .line 63
    .line 64
    .line 65
    return v1

    .line 66
    :cond_5
    const/4 p0, 0x0

    .line 67
    return p0
.end method

.method public final l()V
    .locals 26

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v2, v1, Lq8/I3;->h0:J

    .line 5
    .line 6
    const-wide/16 v4, 0x0

    .line 7
    .line 8
    iput-wide v4, v1, Lq8/I3;->h0:J

    .line 9
    .line 10
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    iget-boolean v0, v1, Lq8/H3;->b0:Z

    .line 12
    .line 13
    iget-object v6, v1, Lq8/H3;->g0:Ljava/lang/String;

    .line 14
    .line 15
    iget-object v7, v1, Lq8/H3;->d0:Ljava/lang/Integer;

    .line 16
    .line 17
    iget-object v8, v1, Lq8/H3;->e0:Ljava/lang/String;

    .line 18
    .line 19
    iget-object v9, v1, Lq8/H3;->c0:Ljava/lang/Boolean;

    .line 20
    .line 21
    iget-object v10, v1, Lq8/H3;->f0:Ljava/lang/String;

    .line 22
    .line 23
    const-wide/16 v11, 0x41

    .line 24
    .line 25
    and-long v13, v2, v11

    .line 26
    .line 27
    cmp-long v13, v13, v4

    .line 28
    .line 29
    const/16 v14, 0x8

    .line 30
    .line 31
    const/4 v15, 0x0

    .line 32
    if-eqz v13, :cond_3

    .line 33
    .line 34
    if-eqz v13, :cond_1

    .line 35
    .line 36
    if-eqz v0, :cond_0

    .line 37
    .line 38
    const-wide/16 v16, 0x100

    .line 39
    .line 40
    :goto_0
    or-long v2, v2, v16

    .line 41
    .line 42
    goto :goto_1

    .line 43
    :cond_0
    const-wide/16 v16, 0x80

    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_1
    :goto_1
    if-eqz v0, :cond_2

    .line 47
    .line 48
    goto :goto_2

    .line 49
    :cond_2
    move v13, v14

    .line 50
    goto :goto_3

    .line 51
    :cond_3
    :goto_2
    move v13, v15

    .line 52
    :goto_3
    const-wide/16 v16, 0x42

    .line 53
    .line 54
    and-long v18, v2, v16

    .line 55
    .line 56
    cmp-long v18, v18, v4

    .line 57
    .line 58
    const/16 v19, 0x1

    .line 59
    .line 60
    if-eqz v18, :cond_8

    .line 61
    .line 62
    if-nez v6, :cond_4

    .line 63
    .line 64
    move/from16 v20, v19

    .line 65
    .line 66
    goto :goto_4

    .line 67
    :cond_4
    move/from16 v20, v15

    .line 68
    .line 69
    :goto_4
    if-eqz v18, :cond_6

    .line 70
    .line 71
    if-eqz v20, :cond_5

    .line 72
    .line 73
    const-wide/16 v21, 0x1000

    .line 74
    .line 75
    :goto_5
    or-long v2, v2, v21

    .line 76
    .line 77
    goto :goto_6

    .line 78
    :cond_5
    const-wide/16 v21, 0x800

    .line 79
    .line 80
    goto :goto_5

    .line 81
    :cond_6
    :goto_6
    if-eqz v20, :cond_7

    .line 82
    .line 83
    move/from16 v18, v14

    .line 84
    .line 85
    goto :goto_7

    .line 86
    :cond_7
    move/from16 v18, v15

    .line 87
    .line 88
    :goto_7
    move-wide/from16 v20, v4

    .line 89
    .line 90
    move/from16 v4, v18

    .line 91
    .line 92
    goto :goto_8

    .line 93
    :cond_8
    move-wide/from16 v20, v4

    .line 94
    .line 95
    move v4, v15

    .line 96
    :goto_8
    const-wide/16 v22, 0x60

    .line 97
    .line 98
    and-long v24, v2, v22

    .line 99
    .line 100
    cmp-long v5, v24, v20

    .line 101
    .line 102
    if-eqz v5, :cond_d

    .line 103
    .line 104
    if-nez v10, :cond_9

    .line 105
    .line 106
    goto :goto_9

    .line 107
    :cond_9
    move/from16 v19, v15

    .line 108
    .line 109
    :goto_9
    if-eqz v5, :cond_b

    .line 110
    .line 111
    if-eqz v19, :cond_a

    .line 112
    .line 113
    const-wide/16 v24, 0x400

    .line 114
    .line 115
    :goto_a
    or-long v2, v2, v24

    .line 116
    .line 117
    goto :goto_b

    .line 118
    :cond_a
    const-wide/16 v24, 0x200

    .line 119
    .line 120
    goto :goto_a

    .line 121
    :cond_b
    :goto_b
    if-eqz v19, :cond_c

    .line 122
    .line 123
    goto :goto_c

    .line 124
    :cond_c
    move v14, v15

    .line 125
    :goto_c
    move v15, v14

    .line 126
    :cond_d
    and-long v16, v2, v16

    .line 127
    .line 128
    cmp-long v5, v16, v20

    .line 129
    .line 130
    if-eqz v5, :cond_e

    .line 131
    .line 132
    iget-object v5, v1, Lq8/H3;->X:Lcom/apple/android/music/common/views/CustomTextView;

    .line 133
    .line 134
    invoke-static {v5, v6}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 135
    .line 136
    .line 137
    iget-object v5, v1, Lq8/H3;->X:Lcom/apple/android/music/common/views/CustomTextView;

    .line 138
    .line 139
    invoke-virtual {v5, v4}, Landroid/view/View;->setVisibility(I)V

    .line 140
    .line 141
    .line 142
    :cond_e
    const-wide/16 v4, 0x54

    .line 143
    .line 144
    and-long/2addr v4, v2

    .line 145
    cmp-long v4, v4, v20

    .line 146
    .line 147
    if-eqz v4, :cond_f

    .line 148
    .line 149
    iget-object v4, v1, Lq8/H3;->X:Lcom/apple/android/music/common/views/CustomTextView;

    .line 150
    .line 151
    invoke-static {v4, v9, v7}, Lq8/T1;->k(Landroid/widget/TextView;Ljava/lang/Boolean;Ljava/lang/Integer;)V

    .line 152
    .line 153
    .line 154
    iget-object v4, v1, Lq8/H3;->Y:Lcom/apple/android/music/common/views/CustomTextView;

    .line 155
    .line 156
    invoke-static {v4, v9, v7}, Lq8/T1;->k(Landroid/widget/TextView;Ljava/lang/Boolean;Ljava/lang/Integer;)V

    .line 157
    .line 158
    .line 159
    iget-object v4, v1, Lq8/H3;->Z:Lcom/apple/android/music/common/views/CustomTextView;

    .line 160
    .line 161
    invoke-static {v4, v9, v7}, Lq8/T1;->k(Landroid/widget/TextView;Ljava/lang/Boolean;Ljava/lang/Integer;)V

    .line 162
    .line 163
    .line 164
    iget-object v4, v1, Lq8/H3;->a0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 165
    .line 166
    invoke-static {v4, v9, v7}, Lq8/T1;->k(Landroid/widget/TextView;Ljava/lang/Boolean;Ljava/lang/Integer;)V

    .line 167
    .line 168
    .line 169
    iget-object v4, v1, Lq8/H3;->a0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 170
    .line 171
    invoke-static {v4, v9, v7}, Lq8/T1;->h(Landroid/widget/TextView;Ljava/lang/Boolean;Ljava/lang/Integer;)V

    .line 172
    .line 173
    .line 174
    :cond_f
    and-long v4, v2, v22

    .line 175
    .line 176
    cmp-long v4, v4, v20

    .line 177
    .line 178
    if-eqz v4, :cond_10

    .line 179
    .line 180
    iget-object v4, v1, Lq8/H3;->Y:Lcom/apple/android/music/common/views/CustomTextView;

    .line 181
    .line 182
    invoke-static {v4, v10}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 183
    .line 184
    .line 185
    iget-object v4, v1, Lq8/H3;->Y:Lcom/apple/android/music/common/views/CustomTextView;

    .line 186
    .line 187
    invoke-virtual {v4, v15}, Landroid/view/View;->setVisibility(I)V

    .line 188
    .line 189
    .line 190
    :cond_10
    const-wide/16 v4, 0x48

    .line 191
    .line 192
    and-long/2addr v4, v2

    .line 193
    cmp-long v4, v4, v20

    .line 194
    .line 195
    if-eqz v4, :cond_11

    .line 196
    .line 197
    iget-object v4, v1, Lq8/H3;->Z:Lcom/apple/android/music/common/views/CustomTextView;

    .line 198
    .line 199
    invoke-static {v4, v8}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 200
    .line 201
    .line 202
    :cond_11
    and-long/2addr v2, v11

    .line 203
    cmp-long v2, v2, v20

    .line 204
    .line 205
    if-eqz v2, :cond_12

    .line 206
    .line 207
    iget-object v2, v1, Lq8/H3;->a0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 208
    .line 209
    invoke-virtual {v2, v13}, Landroid/view/View;->setVisibility(I)V

    .line 210
    .line 211
    .line 212
    iget-object v1, v1, Lq8/H3;->a0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 213
    .line 214
    invoke-virtual {v1, v0}, Lcom/apple/android/music/common/views/CustomTextView;->setEnabled(Z)V

    .line 215
    .line 216
    .line 217
    :cond_12
    return-void

    .line 218
    :catchall_0
    move-exception v0

    .line 219
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 220
    throw v0
.end method

.method public final o0(Ljava/lang/Integer;)V
    .locals 4

    .line 1
    iput-object p1, p0, Lq8/H3;->d0:Ljava/lang/Integer;

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/I3;->h0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x4

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/I3;->h0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    const/16 p1, 0x1a

    .line 13
    .line 14
    invoke-virtual {p0, p1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 18
    .line 19
    .line 20
    return-void

    .line 21
    :catchall_0
    move-exception p1

    .line 22
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 23
    throw p1
.end method

.method public final p0(Ljava/lang/String;)V
    .locals 4

    .line 1
    iput-object p1, p0, Lq8/H3;->e0:Ljava/lang/String;

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/I3;->h0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x8

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/I3;->h0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    const/16 p1, 0x77

    .line 13
    .line 14
    invoke-virtual {p0, p1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 18
    .line 19
    .line 20
    return-void

    .line 21
    :catchall_0
    move-exception p1

    .line 22
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 23
    throw p1
.end method

.method public final q0(Ljava/lang/Boolean;)V
    .locals 4

    .line 1
    iput-object p1, p0, Lq8/H3;->c0:Ljava/lang/Boolean;

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/I3;->h0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x10

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/I3;->h0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    const/16 p1, 0xd3

    .line 13
    .line 14
    invoke-virtual {p0, p1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 18
    .line 19
    .line 20
    return-void

    .line 21
    :catchall_0
    move-exception p1

    .line 22
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 23
    throw p1
.end method

.method public final r0(Z)V
    .locals 4

    .line 1
    iput-boolean p1, p0, Lq8/H3;->b0:Z

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/I3;->h0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x1

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/I3;->h0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    const/16 p1, 0xd8

    .line 13
    .line 14
    invoke-virtual {p0, p1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 18
    .line 19
    .line 20
    return-void

    .line 21
    :catchall_0
    move-exception p1

    .line 22
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 23
    throw p1
.end method

.method public final s0(Ljava/lang/String;)V
    .locals 4

    .line 1
    iput-object p1, p0, Lq8/H3;->f0:Ljava/lang/String;

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/I3;->h0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x20

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/I3;->h0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    const/16 p1, 0x166

    .line 13
    .line 14
    invoke-virtual {p0, p1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 18
    .line 19
    .line 20
    return-void

    .line 21
    :catchall_0
    move-exception p1

    .line 22
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 23
    throw p1
.end method

.method public final setCopyright(Ljava/lang/String;)V
    .locals 4

    .line 1
    iput-object p1, p0, Lq8/H3;->g0:Ljava/lang/String;

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/I3;->h0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x2

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/I3;->h0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    const/16 p1, 0x60

    .line 13
    .line 14
    invoke-virtual {p0, p1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 18
    .line 19
    .line 20
    return-void

    .line 21
    :catchall_0
    move-exception p1

    .line 22
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 23
    throw p1
.end method

.method public final v()Z
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-wide v0, p0, Lq8/I3;->h0:J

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
    const-wide/16 v0, 0x40

    .line 3
    .line 4
    :try_start_0
    iput-wide v0, p0, Lq8/I3;->h0:J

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
