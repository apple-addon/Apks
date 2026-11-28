.class public final Lq8/ib;
.super Lq8/cb;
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
    .locals 4

    .line 1
    const/4 v0, 0x1

    .line 2
    const/16 v1, 0x44

    .line 3
    .line 4
    if-ne v1, p1, :cond_0

    .line 5
    .line 6
    check-cast p2, Ljava/lang/String;

    .line 7
    .line 8
    iput-object p2, p0, Lq8/cb;->d0:Ljava/io/Serializable;

    .line 9
    .line 10
    monitor-enter p0

    .line 11
    :try_start_0
    iget-wide p1, p0, Lq8/ib;->e0:J

    .line 12
    .line 13
    const-wide/16 v2, 0x1

    .line 14
    .line 15
    or-long/2addr p1, v2

    .line 16
    iput-wide p1, p0, Lq8/ib;->e0:J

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
    const/16 v1, 0xaa

    .line 30
    .line 31
    if-ne v1, p1, :cond_1

    .line 32
    .line 33
    check-cast p2, Ljava/lang/Boolean;

    .line 34
    .line 35
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 36
    .line 37
    .line 38
    move-result p1

    .line 39
    iput-boolean p1, p0, Lq8/cb;->Z:Z

    .line 40
    .line 41
    monitor-enter p0

    .line 42
    :try_start_2
    iget-wide p1, p0, Lq8/ib;->e0:J

    .line 43
    .line 44
    const-wide/16 v2, 0x2

    .line 45
    .line 46
    or-long/2addr p1, v2

    .line 47
    iput-wide p1, p0, Lq8/ib;->e0:J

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
    const/16 v1, 0xae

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
    iput-boolean p1, p0, Lq8/cb;->a0:Z

    .line 71
    .line 72
    monitor-enter p0

    .line 73
    :try_start_4
    iget-wide p1, p0, Lq8/ib;->e0:J

    .line 74
    .line 75
    const-wide/16 v2, 0x4

    .line 76
    .line 77
    or-long/2addr p1, v2

    .line 78
    iput-wide p1, p0, Lq8/ib;->e0:J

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
    const/16 v1, 0x6c

    .line 92
    .line 93
    if-ne v1, p1, :cond_3

    .line 94
    .line 95
    check-cast p2, Ljava/lang/String;

    .line 96
    .line 97
    iput-object p2, p0, Lq8/cb;->c0:Ljava/lang/Object;

    .line 98
    .line 99
    monitor-enter p0

    .line 100
    :try_start_6
    iget-wide p1, p0, Lq8/ib;->e0:J

    .line 101
    .line 102
    const-wide/16 v2, 0x8

    .line 103
    .line 104
    or-long/2addr p1, v2

    .line 105
    iput-wide p1, p0, Lq8/ib;->e0:J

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
    const/4 p0, 0x0

    .line 119
    return p0
.end method

.method public final l()V
    .locals 24

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v2, v1, Lq8/ib;->e0:J

    .line 5
    .line 6
    const-wide/16 v4, 0x0

    .line 7
    .line 8
    iput-wide v4, v1, Lq8/ib;->e0:J

    .line 9
    .line 10
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    iget-object v0, v1, Lq8/cb;->d0:Ljava/io/Serializable;

    .line 12
    .line 13
    check-cast v0, Ljava/lang/String;

    .line 14
    .line 15
    iget-boolean v6, v1, Lq8/cb;->Z:Z

    .line 16
    .line 17
    iget-boolean v7, v1, Lq8/cb;->a0:Z

    .line 18
    .line 19
    iget-object v8, v1, Lq8/cb;->c0:Ljava/lang/Object;

    .line 20
    .line 21
    check-cast v8, Ljava/lang/String;

    .line 22
    .line 23
    const-wide/16 v9, 0x11

    .line 24
    .line 25
    and-long v11, v2, v9

    .line 26
    .line 27
    cmp-long v11, v11, v4

    .line 28
    .line 29
    const/16 v12, 0x8

    .line 30
    .line 31
    const/4 v13, 0x0

    .line 32
    if-eqz v11, :cond_2

    .line 33
    .line 34
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 35
    .line 36
    .line 37
    move-result v14

    .line 38
    if-eqz v11, :cond_1

    .line 39
    .line 40
    if-eqz v14, :cond_0

    .line 41
    .line 42
    const-wide/16 v15, 0x100

    .line 43
    .line 44
    :goto_0
    or-long/2addr v2, v15

    .line 45
    goto :goto_1

    .line 46
    :cond_0
    const-wide/16 v15, 0x80

    .line 47
    .line 48
    goto :goto_0

    .line 49
    :cond_1
    :goto_1
    if-eqz v14, :cond_2

    .line 50
    .line 51
    move v11, v12

    .line 52
    goto :goto_2

    .line 53
    :cond_2
    move v11, v13

    .line 54
    :goto_2
    const-wide/16 v14, 0x12

    .line 55
    .line 56
    and-long v16, v2, v14

    .line 57
    .line 58
    cmp-long v16, v16, v4

    .line 59
    .line 60
    if-eqz v16, :cond_3

    .line 61
    .line 62
    xor-int/lit8 v6, v6, 0x1

    .line 63
    .line 64
    goto :goto_3

    .line 65
    :cond_3
    move v6, v13

    .line 66
    :goto_3
    const-wide/16 v16, 0x14

    .line 67
    .line 68
    and-long v18, v2, v16

    .line 69
    .line 70
    cmp-long v18, v18, v4

    .line 71
    .line 72
    if-eqz v18, :cond_6

    .line 73
    .line 74
    if-eqz v18, :cond_5

    .line 75
    .line 76
    if-eqz v7, :cond_4

    .line 77
    .line 78
    const-wide/16 v18, 0x40

    .line 79
    .line 80
    :goto_4
    or-long v2, v2, v18

    .line 81
    .line 82
    goto :goto_5

    .line 83
    :cond_4
    const-wide/16 v18, 0x20

    .line 84
    .line 85
    goto :goto_4

    .line 86
    :cond_5
    :goto_5
    if-eqz v7, :cond_6

    .line 87
    .line 88
    move v7, v12

    .line 89
    goto :goto_6

    .line 90
    :cond_6
    move v7, v13

    .line 91
    :goto_6
    const-wide/16 v18, 0x18

    .line 92
    .line 93
    and-long v20, v2, v18

    .line 94
    .line 95
    cmp-long v20, v20, v4

    .line 96
    .line 97
    if-eqz v20, :cond_a

    .line 98
    .line 99
    invoke-static {v8}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 100
    .line 101
    .line 102
    move-result v21

    .line 103
    if-eqz v20, :cond_8

    .line 104
    .line 105
    if-eqz v21, :cond_7

    .line 106
    .line 107
    const-wide/16 v22, 0x400

    .line 108
    .line 109
    :goto_7
    or-long v2, v2, v22

    .line 110
    .line 111
    goto :goto_8

    .line 112
    :cond_7
    const-wide/16 v22, 0x200

    .line 113
    .line 114
    goto :goto_7

    .line 115
    :cond_8
    :goto_8
    if-eqz v21, :cond_9

    .line 116
    .line 117
    goto :goto_9

    .line 118
    :cond_9
    move v12, v13

    .line 119
    :goto_9
    move v13, v12

    .line 120
    :cond_a
    and-long v16, v2, v16

    .line 121
    .line 122
    cmp-long v12, v16, v4

    .line 123
    .line 124
    if-eqz v12, :cond_b

    .line 125
    .line 126
    iget-object v12, v1, Lq8/cb;->X:Landroid/view/View;

    .line 127
    .line 128
    invoke-virtual {v12, v7}, Landroid/view/View;->setVisibility(I)V

    .line 129
    .line 130
    .line 131
    :cond_b
    and-long v16, v2, v18

    .line 132
    .line 133
    cmp-long v7, v16, v4

    .line 134
    .line 135
    if-eqz v7, :cond_c

    .line 136
    .line 137
    iget-object v7, v1, Lq8/cb;->Y:Lcom/apple/android/music/common/views/ExpandCollapseTextView;

    .line 138
    .line 139
    invoke-static {v7, v8}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 140
    .line 141
    .line 142
    iget-object v7, v1, Lq8/cb;->Y:Lcom/apple/android/music/common/views/ExpandCollapseTextView;

    .line 143
    .line 144
    invoke-virtual {v7, v13}, Landroid/view/View;->setVisibility(I)V

    .line 145
    .line 146
    .line 147
    :cond_c
    and-long v7, v2, v14

    .line 148
    .line 149
    cmp-long v7, v7, v4

    .line 150
    .line 151
    if-eqz v7, :cond_d

    .line 152
    .line 153
    iget-object v7, v1, Lq8/cb;->Y:Lcom/apple/android/music/common/views/ExpandCollapseTextView;

    .line 154
    .line 155
    invoke-virtual {v7, v6}, Lcom/apple/android/music/common/views/ExpandCollapseTextView;->setEllipsizeEnabled(Z)V

    .line 156
    .line 157
    .line 158
    iget-object v7, v1, Lq8/cb;->b0:Landroid/view/View;

    .line 159
    .line 160
    check-cast v7, Lcom/apple/android/music/common/views/ExpandCollapseTextView;

    .line 161
    .line 162
    invoke-virtual {v7, v6}, Lcom/apple/android/music/common/views/ExpandCollapseTextView;->setEllipsizeEnabled(Z)V

    .line 163
    .line 164
    .line 165
    :cond_d
    and-long/2addr v2, v9

    .line 166
    cmp-long v2, v2, v4

    .line 167
    .line 168
    if-eqz v2, :cond_e

    .line 169
    .line 170
    iget-object v2, v1, Lq8/cb;->b0:Landroid/view/View;

    .line 171
    .line 172
    check-cast v2, Lcom/apple/android/music/common/views/ExpandCollapseTextView;

    .line 173
    .line 174
    invoke-static {v2, v0}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 175
    .line 176
    .line 177
    iget-object v0, v1, Lq8/cb;->b0:Landroid/view/View;

    .line 178
    .line 179
    check-cast v0, Lcom/apple/android/music/common/views/ExpandCollapseTextView;

    .line 180
    .line 181
    invoke-virtual {v0, v11}, Landroid/view/View;->setVisibility(I)V

    .line 182
    .line 183
    .line 184
    :cond_e
    return-void

    .line 185
    :catchall_0
    move-exception v0

    .line 186
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 187
    throw v0
.end method

.method public final v()Z
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-wide v0, p0, Lq8/ib;->e0:J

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
    iput-wide v0, p0, Lq8/ib;->e0:J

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
