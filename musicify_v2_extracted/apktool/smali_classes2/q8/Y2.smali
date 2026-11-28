.class public final Lq8/Y2;
.super Lq8/X2;
.source "MusicApp"


# instance fields
.field public f0:J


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
    const/16 v0, 0x199

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-ne v0, p1, :cond_0

    .line 5
    .line 6
    check-cast p2, Ljava/lang/String;

    .line 7
    .line 8
    invoke-virtual {p0, p2}, Lq8/Y2;->q0(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    return v1

    .line 12
    :cond_0
    const/16 v0, 0x76

    .line 13
    .line 14
    if-ne v0, p1, :cond_1

    .line 15
    .line 16
    check-cast p2, Ljava/lang/Integer;

    .line 17
    .line 18
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 19
    .line 20
    .line 21
    move-result p1

    .line 22
    invoke-virtual {p0, p1}, Lq8/Y2;->o0(I)V

    .line 23
    .line 24
    .line 25
    return v1

    .line 26
    :cond_1
    const/16 v0, 0x1bb

    .line 27
    .line 28
    if-ne v0, p1, :cond_2

    .line 29
    .line 30
    check-cast p2, Ljava/lang/Integer;

    .line 31
    .line 32
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 33
    .line 34
    .line 35
    move-result p1

    .line 36
    invoke-virtual {p0, p1}, Lq8/Y2;->r0(I)V

    .line 37
    .line 38
    .line 39
    return v1

    .line 40
    :cond_2
    const/16 v0, 0x80

    .line 41
    .line 42
    if-ne v0, p1, :cond_3

    .line 43
    .line 44
    check-cast p2, Ljava/lang/String;

    .line 45
    .line 46
    invoke-virtual {p0, p2}, Lq8/Y2;->p0(Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    return v1

    .line 50
    :cond_3
    const/4 p0, 0x0

    .line 51
    return p0
.end method

.method public final l()V
    .locals 22

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v2, v1, Lq8/Y2;->f0:J

    .line 5
    .line 6
    const-wide/16 v4, 0x0

    .line 7
    .line 8
    iput-wide v4, v1, Lq8/Y2;->f0:J

    .line 9
    .line 10
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    iget-object v0, v1, Lq8/X2;->e0:Ljava/lang/String;

    .line 12
    .line 13
    iget v6, v1, Lq8/X2;->b0:I

    .line 14
    .line 15
    iget v7, v1, Lq8/X2;->c0:I

    .line 16
    .line 17
    iget-object v8, v1, Lq8/X2;->d0:Ljava/lang/String;

    .line 18
    .line 19
    const-wide/16 v9, 0x11

    .line 20
    .line 21
    and-long v11, v2, v9

    .line 22
    .line 23
    cmp-long v11, v11, v4

    .line 24
    .line 25
    const/16 v12, 0x8

    .line 26
    .line 27
    const/4 v13, 0x1

    .line 28
    const/4 v14, 0x0

    .line 29
    const/4 v15, 0x0

    .line 30
    if-eqz v11, :cond_8

    .line 31
    .line 32
    if-eqz v0, :cond_0

    .line 33
    .line 34
    move/from16 v16, v13

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_0
    move/from16 v16, v15

    .line 38
    .line 39
    :goto_0
    if-nez v0, :cond_1

    .line 40
    .line 41
    move/from16 v17, v13

    .line 42
    .line 43
    goto :goto_1

    .line 44
    :cond_1
    move/from16 v17, v15

    .line 45
    .line 46
    :goto_1
    if-eqz v11, :cond_3

    .line 47
    .line 48
    if-eqz v16, :cond_2

    .line 49
    .line 50
    const-wide/16 v18, 0x400

    .line 51
    .line 52
    :goto_2
    or-long v2, v2, v18

    .line 53
    .line 54
    goto :goto_3

    .line 55
    :cond_2
    const-wide/16 v18, 0x200

    .line 56
    .line 57
    goto :goto_2

    .line 58
    :cond_3
    :goto_3
    and-long v18, v2, v9

    .line 59
    .line 60
    cmp-long v11, v18, v4

    .line 61
    .line 62
    if-eqz v11, :cond_5

    .line 63
    .line 64
    if-eqz v17, :cond_4

    .line 65
    .line 66
    const-wide/16 v18, 0x100

    .line 67
    .line 68
    :goto_4
    or-long v2, v2, v18

    .line 69
    .line 70
    goto :goto_5

    .line 71
    :cond_4
    const-wide/16 v18, 0x80

    .line 72
    .line 73
    goto :goto_4

    .line 74
    :cond_5
    :goto_5
    if-eqz v16, :cond_6

    .line 75
    .line 76
    move v11, v15

    .line 77
    goto :goto_6

    .line 78
    :cond_6
    move v11, v12

    .line 79
    :goto_6
    if-eqz v17, :cond_7

    .line 80
    .line 81
    move-wide/from16 v16, v4

    .line 82
    .line 83
    iget-object v4, v1, Lq8/X2;->Z:Lcom/apple/android/music/common/views/CustomTextView;

    .line 84
    .line 85
    invoke-virtual {v4}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 86
    .line 87
    .line 88
    move-result-object v4

    .line 89
    const v5, 0x7f070556

    .line 90
    .line 91
    .line 92
    invoke-virtual {v4, v5}, Landroid/content/res/Resources;->getDimension(I)F

    .line 93
    .line 94
    .line 95
    move-result v4

    .line 96
    goto :goto_7

    .line 97
    :cond_7
    move-wide/from16 v16, v4

    .line 98
    .line 99
    move v4, v14

    .line 100
    goto :goto_7

    .line 101
    :cond_8
    move-wide/from16 v16, v4

    .line 102
    .line 103
    move v4, v14

    .line 104
    move v11, v15

    .line 105
    :goto_7
    const-wide/16 v18, 0x18

    .line 106
    .line 107
    and-long v20, v2, v18

    .line 108
    .line 109
    cmp-long v5, v20, v16

    .line 110
    .line 111
    if-eqz v5, :cond_d

    .line 112
    .line 113
    if-eqz v8, :cond_9

    .line 114
    .line 115
    goto :goto_8

    .line 116
    :cond_9
    move v13, v15

    .line 117
    :goto_8
    if-eqz v5, :cond_b

    .line 118
    .line 119
    if-eqz v13, :cond_a

    .line 120
    .line 121
    const-wide/16 v20, 0x40

    .line 122
    .line 123
    :goto_9
    or-long v2, v2, v20

    .line 124
    .line 125
    goto :goto_a

    .line 126
    :cond_a
    const-wide/16 v20, 0x20

    .line 127
    .line 128
    goto :goto_9

    .line 129
    :cond_b
    :goto_a
    if-eqz v13, :cond_c

    .line 130
    .line 131
    move v12, v15

    .line 132
    :cond_c
    move v15, v12

    .line 133
    :cond_d
    const-wide/16 v12, 0x12

    .line 134
    .line 135
    and-long/2addr v12, v2

    .line 136
    cmp-long v5, v12, v16

    .line 137
    .line 138
    if-eqz v5, :cond_e

    .line 139
    .line 140
    iget-object v5, v1, Lq8/X2;->X:Landroid/widget/ImageView;

    .line 141
    .line 142
    sget-object v12, Lq8/G0;->a:Ljava/text/DateFormat;

    .line 143
    .line 144
    invoke-virtual {v5, v6}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 145
    .line 146
    .line 147
    :cond_e
    const-wide/16 v5, 0x14

    .line 148
    .line 149
    and-long/2addr v5, v2

    .line 150
    cmp-long v5, v5, v16

    .line 151
    .line 152
    if-eqz v5, :cond_f

    .line 153
    .line 154
    iget-object v5, v1, Lq8/X2;->Y:Lcom/apple/android/music/common/views/CustomTextView;

    .line 155
    .line 156
    invoke-virtual {v5, v7}, Landroid/widget/TextView;->setText(I)V

    .line 157
    .line 158
    .line 159
    :cond_f
    and-long v5, v2, v18

    .line 160
    .line 161
    cmp-long v5, v5, v16

    .line 162
    .line 163
    if-eqz v5, :cond_10

    .line 164
    .line 165
    iget-object v5, v1, Lq8/X2;->Z:Lcom/apple/android/music/common/views/CustomTextView;

    .line 166
    .line 167
    invoke-static {v5, v8}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 168
    .line 169
    .line 170
    iget-object v5, v1, Lq8/X2;->Z:Lcom/apple/android/music/common/views/CustomTextView;

    .line 171
    .line 172
    invoke-virtual {v5, v15}, Landroid/view/View;->setVisibility(I)V

    .line 173
    .line 174
    .line 175
    :cond_10
    and-long/2addr v2, v9

    .line 176
    cmp-long v2, v2, v16

    .line 177
    .line 178
    if-eqz v2, :cond_11

    .line 179
    .line 180
    iget-object v2, v1, Lq8/X2;->Z:Lcom/apple/android/music/common/views/CustomTextView;

    .line 181
    .line 182
    invoke-static {v2, v14, v4}, Lq8/G0;->A(Landroid/view/View;FF)V

    .line 183
    .line 184
    .line 185
    iget-object v2, v1, Lq8/X2;->a0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 186
    .line 187
    invoke-static {v2, v0}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 188
    .line 189
    .line 190
    iget-object v0, v1, Lq8/X2;->a0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 191
    .line 192
    invoke-virtual {v0, v11}, Landroid/view/View;->setVisibility(I)V

    .line 193
    .line 194
    .line 195
    :cond_11
    return-void

    .line 196
    :catchall_0
    move-exception v0

    .line 197
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 198
    throw v0
.end method

.method public final o0(I)V
    .locals 4

    .line 1
    iput p1, p0, Lq8/X2;->b0:I

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/Y2;->f0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x2

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/Y2;->f0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    const/16 p1, 0x76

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
    iput-object p1, p0, Lq8/X2;->d0:Ljava/lang/String;

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/Y2;->f0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x8

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/Y2;->f0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    const/16 p1, 0x80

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
    iput-object p1, p0, Lq8/X2;->e0:Ljava/lang/String;

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/Y2;->f0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x1

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/Y2;->f0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    const/16 p1, 0x199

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

.method public final r0(I)V
    .locals 4

    .line 1
    iput p1, p0, Lq8/X2;->c0:I

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/Y2;->f0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x4

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/Y2;->f0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    const/16 p1, 0x1bb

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
    iget-wide v0, p0, Lq8/Y2;->f0:J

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
    iput-wide v0, p0, Lq8/Y2;->f0:J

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
