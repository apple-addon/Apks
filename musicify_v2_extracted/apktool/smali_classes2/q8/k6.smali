.class public final Lq8/k6;
.super Lq8/j6;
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
    const/16 v0, 0x1b9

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
    invoke-virtual {p0, p2}, Lq8/k6;->setTitle(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    return v1

    .line 12
    :cond_0
    const/16 v0, 0x167

    .line 13
    .line 14
    if-ne v0, p1, :cond_1

    .line 15
    .line 16
    check-cast p2, Ljava/lang/Boolean;

    .line 17
    .line 18
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 19
    .line 20
    .line 21
    move-result p1

    .line 22
    invoke-virtual {p0, p1}, Lq8/k6;->o0(Z)V

    .line 23
    .line 24
    .line 25
    return v1

    .line 26
    :cond_1
    const/16 v0, 0x6c

    .line 27
    .line 28
    if-ne v0, p1, :cond_2

    .line 29
    .line 30
    check-cast p2, Ljava/lang/String;

    .line 31
    .line 32
    invoke-virtual {p0, p2}, Lq8/k6;->setDescription(Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    return v1

    .line 36
    :cond_2
    const/16 v0, 0x180

    .line 37
    .line 38
    if-ne v0, p1, :cond_3

    .line 39
    .line 40
    check-cast p2, Ljava/lang/Boolean;

    .line 41
    .line 42
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 43
    .line 44
    .line 45
    move-result p1

    .line 46
    invoke-virtual {p0, p1}, Lq8/k6;->p0(Z)V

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
    .locals 21

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v2, v1, Lq8/k6;->f0:J

    .line 5
    .line 6
    const-wide/16 v4, 0x0

    .line 7
    .line 8
    iput-wide v4, v1, Lq8/k6;->f0:J

    .line 9
    .line 10
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    iget-object v0, v1, Lq8/j6;->e0:Ljava/lang/String;

    .line 12
    .line 13
    iget-boolean v6, v1, Lq8/j6;->b0:Z

    .line 14
    .line 15
    iget-object v7, v1, Lq8/j6;->d0:Ljava/lang/String;

    .line 16
    .line 17
    iget-boolean v8, v1, Lq8/j6;->c0:Z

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
    const/16 v12, 0x8

    .line 26
    .line 27
    const/4 v13, 0x0

    .line 28
    if-eqz v11, :cond_2

    .line 29
    .line 30
    if-eqz v11, :cond_1

    .line 31
    .line 32
    if-eqz v6, :cond_0

    .line 33
    .line 34
    const-wide/16 v14, 0x400

    .line 35
    .line 36
    :goto_0
    or-long/2addr v2, v14

    .line 37
    goto :goto_1

    .line 38
    :cond_0
    const-wide/16 v14, 0x200

    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_1
    :goto_1
    if-eqz v6, :cond_2

    .line 42
    .line 43
    move v6, v12

    .line 44
    goto :goto_2

    .line 45
    :cond_2
    move v6, v13

    .line 46
    :goto_2
    const-wide/16 v14, 0x14

    .line 47
    .line 48
    and-long v16, v2, v14

    .line 49
    .line 50
    cmp-long v11, v16, v4

    .line 51
    .line 52
    if-eqz v11, :cond_5

    .line 53
    .line 54
    if-nez v7, :cond_3

    .line 55
    .line 56
    const/16 v16, 0x1

    .line 57
    .line 58
    goto :goto_3

    .line 59
    :cond_3
    move/from16 v16, v13

    .line 60
    .line 61
    :goto_3
    if-eqz v11, :cond_6

    .line 62
    .line 63
    if-eqz v16, :cond_4

    .line 64
    .line 65
    const-wide/16 v17, 0x100

    .line 66
    .line 67
    :goto_4
    or-long v2, v2, v17

    .line 68
    .line 69
    goto :goto_5

    .line 70
    :cond_4
    const-wide/16 v17, 0x80

    .line 71
    .line 72
    goto :goto_4

    .line 73
    :cond_5
    move/from16 v16, v13

    .line 74
    .line 75
    :cond_6
    :goto_5
    const-wide/16 v17, 0x18

    .line 76
    .line 77
    and-long v19, v2, v17

    .line 78
    .line 79
    cmp-long v11, v19, v4

    .line 80
    .line 81
    if-eqz v11, :cond_a

    .line 82
    .line 83
    if-eqz v11, :cond_8

    .line 84
    .line 85
    if-eqz v8, :cond_7

    .line 86
    .line 87
    const-wide/16 v19, 0x40

    .line 88
    .line 89
    :goto_6
    or-long v2, v2, v19

    .line 90
    .line 91
    goto :goto_7

    .line 92
    :cond_7
    const-wide/16 v19, 0x20

    .line 93
    .line 94
    goto :goto_6

    .line 95
    :cond_8
    :goto_7
    if-eqz v8, :cond_9

    .line 96
    .line 97
    move v12, v13

    .line 98
    :cond_9
    move v13, v12

    .line 99
    :cond_a
    and-long v11, v2, v14

    .line 100
    .line 101
    cmp-long v8, v11, v4

    .line 102
    .line 103
    if-eqz v8, :cond_c

    .line 104
    .line 105
    if-eqz v16, :cond_b

    .line 106
    .line 107
    const-string v7, ""

    .line 108
    .line 109
    :cond_b
    invoke-static {v7}, Landroid/text/Html;->fromHtml(Ljava/lang/String;)Landroid/text/Spanned;

    .line 110
    .line 111
    .line 112
    move-result-object v7

    .line 113
    goto :goto_8

    .line 114
    :cond_c
    const/4 v7, 0x0

    .line 115
    :goto_8
    if-eqz v8, :cond_d

    .line 116
    .line 117
    iget-object v8, v1, Lq8/j6;->X:Lcom/apple/android/music/common/views/CustomTextView;

    .line 118
    .line 119
    invoke-static {v8, v7}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 120
    .line 121
    .line 122
    :cond_d
    and-long v7, v2, v17

    .line 123
    .line 124
    cmp-long v7, v7, v4

    .line 125
    .line 126
    if-eqz v7, :cond_e

    .line 127
    .line 128
    iget-object v7, v1, Lq8/j6;->X:Lcom/apple/android/music/common/views/CustomTextView;

    .line 129
    .line 130
    invoke-virtual {v7, v13}, Landroid/view/View;->setVisibility(I)V

    .line 131
    .line 132
    .line 133
    :cond_e
    and-long v7, v2, v9

    .line 134
    .line 135
    cmp-long v7, v7, v4

    .line 136
    .line 137
    if-eqz v7, :cond_f

    .line 138
    .line 139
    iget-object v7, v1, Lq8/j6;->Y:Landroid/widget/ImageView;

    .line 140
    .line 141
    invoke-virtual {v7, v6}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 142
    .line 143
    .line 144
    :cond_f
    const-wide/16 v6, 0x11

    .line 145
    .line 146
    and-long/2addr v2, v6

    .line 147
    cmp-long v2, v2, v4

    .line 148
    .line 149
    if-eqz v2, :cond_10

    .line 150
    .line 151
    iget-object v1, v1, Lq8/j6;->a0:Lcom/apple/android/music/common/views/AutosizeTextView;

    .line 152
    .line 153
    invoke-static {v1, v0}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 154
    .line 155
    .line 156
    :cond_10
    return-void

    .line 157
    :catchall_0
    move-exception v0

    .line 158
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 159
    throw v0
.end method

.method public final o0(Z)V
    .locals 4

    .line 1
    iput-boolean p1, p0, Lq8/j6;->b0:Z

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/k6;->f0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x2

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/k6;->f0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    const/16 p1, 0x167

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

.method public final p0(Z)V
    .locals 4

    .line 1
    iput-boolean p1, p0, Lq8/j6;->c0:Z

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/k6;->f0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x8

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/k6;->f0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    const/16 p1, 0x180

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

.method public final setDescription(Ljava/lang/String;)V
    .locals 4

    .line 1
    iput-object p1, p0, Lq8/j6;->d0:Ljava/lang/String;

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/k6;->f0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x4

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/k6;->f0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    const/16 p1, 0x6c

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

.method public final setTitle(Ljava/lang/String;)V
    .locals 4

    .line 1
    iput-object p1, p0, Lq8/j6;->e0:Ljava/lang/String;

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/k6;->f0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x1

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/k6;->f0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    const/16 p1, 0x1b9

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
    iget-wide v0, p0, Lq8/k6;->f0:J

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
    iput-wide v0, p0, Lq8/k6;->f0:J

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
