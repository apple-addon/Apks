.class public final Lq8/e7;
.super Lq8/d7;
.source "MusicApp"


# instance fields
.field public e0:J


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
    const/4 v0, 0x1

    .line 2
    if-ne v0, p1, :cond_0

    .line 3
    .line 4
    check-cast p2, Ljava/lang/String;

    .line 5
    .line 6
    invoke-virtual {p0, p2}, Lq8/e7;->o0(Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    return v0

    .line 10
    :cond_0
    const/16 v1, 0x3b

    .line 11
    .line 12
    if-ne v1, p1, :cond_1

    .line 13
    .line 14
    check-cast p2, Ljava/lang/Integer;

    .line 15
    .line 16
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 17
    .line 18
    .line 19
    move-result p1

    .line 20
    invoke-virtual {p0, p1}, Lq8/e7;->p0(I)V

    .line 21
    .line 22
    .line 23
    return v0

    .line 24
    :cond_1
    const/16 v1, 0x41

    .line 25
    .line 26
    if-ne v1, p1, :cond_2

    .line 27
    .line 28
    check-cast p2, Ljava/lang/String;

    .line 29
    .line 30
    invoke-virtual {p0, p2}, Lq8/e7;->q0(Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    return v0

    .line 34
    :cond_2
    const/16 v1, 0x16c

    .line 35
    .line 36
    if-ne v1, p1, :cond_3

    .line 37
    .line 38
    check-cast p2, Ljava/lang/Boolean;

    .line 39
    .line 40
    invoke-virtual {p0, p2}, Lq8/e7;->r0(Ljava/lang/Boolean;)V

    .line 41
    .line 42
    .line 43
    return v0

    .line 44
    :cond_3
    const/4 p0, 0x0

    .line 45
    return p0
.end method

.method public final l()V
    .locals 23

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v2, v1, Lq8/e7;->e0:J

    .line 5
    .line 6
    const-wide/16 v4, 0x0

    .line 7
    .line 8
    iput-wide v4, v1, Lq8/e7;->e0:J

    .line 9
    .line 10
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    iget-object v0, v1, Lq8/d7;->d0:Ljava/lang/String;

    .line 12
    .line 13
    iget v6, v1, Lq8/d7;->a0:I

    .line 14
    .line 15
    iget-object v7, v1, Lq8/d7;->b0:Ljava/lang/String;

    .line 16
    .line 17
    iget-object v8, v1, Lq8/d7;->c0:Ljava/lang/Boolean;

    .line 18
    .line 19
    const-wide/16 v9, 0x12

    .line 20
    .line 21
    and-long v11, v2, v9

    .line 22
    .line 23
    cmp-long v11, v11, v4

    .line 24
    .line 25
    const/4 v12, 0x0

    .line 26
    if-eqz v11, :cond_5

    .line 27
    .line 28
    if-lez v6, :cond_0

    .line 29
    .line 30
    const/4 v13, 0x1

    .line 31
    goto :goto_0

    .line 32
    :cond_0
    move v13, v12

    .line 33
    :goto_0
    if-eqz v11, :cond_2

    .line 34
    .line 35
    if-eqz v13, :cond_1

    .line 36
    .line 37
    const-wide/16 v14, 0x1400

    .line 38
    .line 39
    :goto_1
    or-long/2addr v2, v14

    .line 40
    goto :goto_2

    .line 41
    :cond_1
    const-wide/16 v14, 0xa00

    .line 42
    .line 43
    goto :goto_1

    .line 44
    :cond_2
    :goto_2
    iget-object v11, v1, Lq8/d7;->Z:Lcom/apple/android/music/common/views/CustomTextView;

    .line 45
    .line 46
    invoke-virtual {v11}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 47
    .line 48
    .line 49
    move-result-object v11

    .line 50
    if-eqz v13, :cond_3

    .line 51
    .line 52
    const v14, 0x7f0705a8

    .line 53
    .line 54
    .line 55
    :goto_3
    invoke-virtual {v11, v14}, Landroid/content/res/Resources;->getDimension(I)F

    .line 56
    .line 57
    .line 58
    move-result v11

    .line 59
    goto :goto_4

    .line 60
    :cond_3
    const v14, 0x7f0705a3

    .line 61
    .line 62
    .line 63
    goto :goto_3

    .line 64
    :goto_4
    if-eqz v13, :cond_4

    .line 65
    .line 66
    goto :goto_5

    .line 67
    :cond_4
    const/16 v13, 0x8

    .line 68
    .line 69
    goto :goto_6

    .line 70
    :cond_5
    const/4 v11, 0x0

    .line 71
    :goto_5
    move v13, v12

    .line 72
    :goto_6
    const-wide/16 v14, 0x14

    .line 73
    .line 74
    and-long v16, v2, v14

    .line 75
    .line 76
    cmp-long v16, v16, v4

    .line 77
    .line 78
    move-wide/from16 v17, v4

    .line 79
    .line 80
    if-eqz v16, :cond_6

    .line 81
    .line 82
    iget-object v4, v1, Lq8/d7;->X:Landroid/widget/LinearLayout;

    .line 83
    .line 84
    invoke-static {v4, v7}, Lq8/G0;->k(Landroid/view/View;Ljava/lang/String;)V

    .line 85
    .line 86
    .line 87
    if-eqz v16, :cond_6

    .line 88
    .line 89
    const-wide/16 v4, 0x80

    .line 90
    .line 91
    or-long/2addr v2, v4

    .line 92
    :cond_6
    const-wide/16 v4, 0x18

    .line 93
    .line 94
    and-long v19, v2, v4

    .line 95
    .line 96
    cmp-long v16, v19, v17

    .line 97
    .line 98
    if-eqz v16, :cond_9

    .line 99
    .line 100
    invoke-static {v8}, Landroidx/databinding/ViewDataBinding;->f0(Ljava/lang/Boolean;)Z

    .line 101
    .line 102
    .line 103
    move-result v8

    .line 104
    if-eqz v16, :cond_8

    .line 105
    .line 106
    if-eqz v8, :cond_7

    .line 107
    .line 108
    const-wide/16 v19, 0x40

    .line 109
    .line 110
    :goto_7
    or-long v2, v2, v19

    .line 111
    .line 112
    goto :goto_8

    .line 113
    :cond_7
    const-wide/16 v19, 0x20

    .line 114
    .line 115
    goto :goto_7

    .line 116
    :cond_8
    :goto_8
    if-eqz v8, :cond_9

    .line 117
    .line 118
    iget-object v8, v1, Lq8/d7;->Y:Landroid/widget/ImageView;

    .line 119
    .line 120
    invoke-virtual {v8}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 121
    .line 122
    .line 123
    move-result-object v8

    .line 124
    move-wide/from16 v19, v4

    .line 125
    .line 126
    const v4, 0x7f0b0083

    .line 127
    .line 128
    .line 129
    invoke-virtual {v8, v4}, Landroid/content/res/Resources;->getInteger(I)I

    .line 130
    .line 131
    .line 132
    move-result v4

    .line 133
    goto :goto_9

    .line 134
    :cond_9
    move-wide/from16 v19, v4

    .line 135
    .line 136
    move v4, v12

    .line 137
    :goto_9
    const-wide/16 v21, 0x11

    .line 138
    .line 139
    and-long v21, v2, v21

    .line 140
    .line 141
    cmp-long v5, v21, v17

    .line 142
    .line 143
    if-eqz v5, :cond_a

    .line 144
    .line 145
    sget v5, Landroidx/databinding/ViewDataBinding;->L:I

    .line 146
    .line 147
    const/4 v8, 0x4

    .line 148
    if-lt v5, v8, :cond_a

    .line 149
    .line 150
    iget-object v5, v1, Lq8/d7;->X:Landroid/widget/LinearLayout;

    .line 151
    .line 152
    invoke-virtual {v5, v0}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 153
    .line 154
    .line 155
    :cond_a
    and-long v8, v2, v9

    .line 156
    .line 157
    cmp-long v0, v8, v17

    .line 158
    .line 159
    if-eqz v0, :cond_b

    .line 160
    .line 161
    iget-object v0, v1, Lq8/d7;->Y:Landroid/widget/ImageView;

    .line 162
    .line 163
    sget-object v5, Lq8/G0;->a:Ljava/text/DateFormat;

    .line 164
    .line 165
    invoke-virtual {v0, v6}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 166
    .line 167
    .line 168
    iget-object v0, v1, Lq8/d7;->Y:Landroid/widget/ImageView;

    .line 169
    .line 170
    invoke-virtual {v0, v13}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 171
    .line 172
    .line 173
    iget-object v0, v1, Lq8/d7;->Z:Lcom/apple/android/music/common/views/CustomTextView;

    .line 174
    .line 175
    invoke-static {v0, v11}, Lq8/G0;->z(Landroid/view/View;F)V

    .line 176
    .line 177
    .line 178
    :cond_b
    and-long v5, v2, v19

    .line 179
    .line 180
    cmp-long v0, v5, v17

    .line 181
    .line 182
    if-eqz v0, :cond_c

    .line 183
    .line 184
    iget-object v0, v1, Lq8/d7;->Y:Landroid/widget/ImageView;

    .line 185
    .line 186
    sget-object v5, Lq8/G0;->a:Ljava/text/DateFormat;

    .line 187
    .line 188
    if-eqz v0, :cond_c

    .line 189
    .line 190
    int-to-float v4, v4

    .line 191
    invoke-virtual {v0, v4}, Landroid/view/View;->setRotationY(F)V

    .line 192
    .line 193
    .line 194
    :cond_c
    and-long/2addr v2, v14

    .line 195
    cmp-long v0, v2, v17

    .line 196
    .line 197
    if-eqz v0, :cond_d

    .line 198
    .line 199
    iget-object v0, v1, Lq8/d7;->Z:Lcom/apple/android/music/common/views/CustomTextView;

    .line 200
    .line 201
    invoke-static {v0, v7}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 202
    .line 203
    .line 204
    iget-object v0, v1, Lq8/d7;->Z:Lcom/apple/android/music/common/views/CustomTextView;

    .line 205
    .line 206
    invoke-virtual {v0, v12}, Landroid/view/View;->setVisibility(I)V

    .line 207
    .line 208
    .line 209
    :cond_d
    return-void

    .line 210
    :catchall_0
    move-exception v0

    .line 211
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 212
    throw v0
.end method

.method public final o0(Ljava/lang/String;)V
    .locals 4

    .line 1
    iput-object p1, p0, Lq8/d7;->d0:Ljava/lang/String;

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/e7;->e0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x1

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/e7;->e0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    const/4 p1, 0x1

    .line 13
    invoke-virtual {p0, p1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 17
    .line 18
    .line 19
    return-void

    .line 20
    :catchall_0
    move-exception p1

    .line 21
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 22
    throw p1
.end method

.method public final p0(I)V
    .locals 4

    .line 1
    iput p1, p0, Lq8/d7;->a0:I

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/e7;->e0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x2

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/e7;->e0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    const/16 p1, 0x3b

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

.method public final q0(Ljava/lang/String;)V
    .locals 4

    .line 1
    iput-object p1, p0, Lq8/d7;->b0:Ljava/lang/String;

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/e7;->e0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x4

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/e7;->e0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    const/16 p1, 0x41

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

.method public final r0(Ljava/lang/Boolean;)V
    .locals 4

    .line 1
    iput-object p1, p0, Lq8/d7;->c0:Ljava/lang/Boolean;

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/e7;->e0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x8

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/e7;->e0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    const/16 p1, 0x16c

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
    iget-wide v0, p0, Lq8/e7;->e0:J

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
    const-wide/16 v0, 0x10

    .line 3
    .line 4
    :try_start_0
    iput-wide v0, p0, Lq8/e7;->e0:J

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
