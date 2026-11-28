.class public final Lq8/Rc;
.super Lq8/Qc;
.source "MusicApp"


# instance fields
.field public d0:J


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
    check-cast p3, Lcom/apple/android/music/model/BaseShow;

    .line 5
    .line 6
    if-nez p2, :cond_1

    .line 7
    .line 8
    monitor-enter p0

    .line 9
    :try_start_0
    iget-wide p1, p0, Lq8/Rc;->d0:J

    .line 10
    .line 11
    const-wide/16 v0, 0x1

    .line 12
    .line 13
    or-long/2addr p1, v0

    .line 14
    iput-wide p1, p0, Lq8/Rc;->d0:J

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
    .locals 1

    .line 1
    const/16 v0, 0x5c

    .line 2
    .line 3
    if-ne v0, p1, :cond_0

    .line 4
    .line 5
    check-cast p2, Lcom/apple/android/music/model/BaseShow;

    .line 6
    .line 7
    invoke-virtual {p0, p2}, Lq8/Rc;->o0(Lcom/apple/android/music/model/BaseShow;)V

    .line 8
    .line 9
    .line 10
    const/4 p0, 0x1

    .line 11
    return p0

    .line 12
    :cond_0
    const/4 p0, 0x0

    .line 13
    return p0
.end method

.method public final l()V
    .locals 17

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v2, v1, Lq8/Rc;->d0:J

    .line 5
    .line 6
    const-wide/16 v4, 0x0

    .line 7
    .line 8
    iput-wide v4, v1, Lq8/Rc;->d0:J

    .line 9
    .line 10
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    iget-object v0, v1, Lq8/Qc;->c0:Lcom/apple/android/music/model/BaseShow;

    .line 12
    .line 13
    const-wide/16 v6, 0x3

    .line 14
    .line 15
    and-long v8, v2, v6

    .line 16
    .line 17
    cmp-long v8, v8, v4

    .line 18
    .line 19
    const/4 v9, 0x0

    .line 20
    const/4 v10, 0x0

    .line 21
    if-eqz v8, :cond_b

    .line 22
    .line 23
    if-eqz v0, :cond_0

    .line 24
    .line 25
    invoke-virtual {v0}, Lcom/apple/android/music/model/BaseShow;->getDurationInMins()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v9

    .line 29
    invoke-virtual {v0}, Lcom/apple/android/music/model/BaseShow;->hasHD()Z

    .line 30
    .line 31
    .line 32
    move-result v11

    .line 33
    invoke-virtual {v0}, Lcom/apple/android/music/model/BaseShow;->hasCC()Z

    .line 34
    .line 35
    .line 36
    move-result v12

    .line 37
    invoke-virtual {v0}, Lcom/apple/android/music/model/BaseShow;->getGenreYearDescription()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v13

    .line 41
    invoke-virtual {v0}, Lcom/apple/android/music/model/BaseShow;->getRatingName()Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    goto :goto_0

    .line 46
    :cond_0
    move-object v0, v9

    .line 47
    move-object v13, v0

    .line 48
    move v11, v10

    .line 49
    move v12, v11

    .line 50
    :goto_0
    if-eqz v8, :cond_2

    .line 51
    .line 52
    if-eqz v11, :cond_1

    .line 53
    .line 54
    const-wide/16 v14, 0x8

    .line 55
    .line 56
    :goto_1
    or-long/2addr v2, v14

    .line 57
    goto :goto_2

    .line 58
    :cond_1
    const-wide/16 v14, 0x4

    .line 59
    .line 60
    goto :goto_1

    .line 61
    :cond_2
    :goto_2
    and-long v14, v2, v6

    .line 62
    .line 63
    cmp-long v8, v14, v4

    .line 64
    .line 65
    if-eqz v8, :cond_4

    .line 66
    .line 67
    if-eqz v12, :cond_3

    .line 68
    .line 69
    const-wide/16 v14, 0x80

    .line 70
    .line 71
    :goto_3
    or-long/2addr v2, v14

    .line 72
    goto :goto_4

    .line 73
    :cond_3
    const-wide/16 v14, 0x40

    .line 74
    .line 75
    goto :goto_3

    .line 76
    :cond_4
    :goto_4
    if-eqz v9, :cond_5

    .line 77
    .line 78
    const/4 v8, 0x1

    .line 79
    goto :goto_5

    .line 80
    :cond_5
    move v8, v10

    .line 81
    :goto_5
    const/16 v14, 0x8

    .line 82
    .line 83
    if-eqz v11, :cond_6

    .line 84
    .line 85
    move v11, v10

    .line 86
    goto :goto_6

    .line 87
    :cond_6
    move v11, v14

    .line 88
    :goto_6
    if-eqz v12, :cond_7

    .line 89
    .line 90
    move v12, v10

    .line 91
    goto :goto_7

    .line 92
    :cond_7
    move v12, v14

    .line 93
    :goto_7
    and-long v15, v2, v6

    .line 94
    .line 95
    cmp-long v15, v15, v4

    .line 96
    .line 97
    if-eqz v15, :cond_9

    .line 98
    .line 99
    if-eqz v8, :cond_8

    .line 100
    .line 101
    const-wide/16 v15, 0x20

    .line 102
    .line 103
    :goto_8
    or-long/2addr v2, v15

    .line 104
    goto :goto_9

    .line 105
    :cond_8
    const-wide/16 v15, 0x10

    .line 106
    .line 107
    goto :goto_8

    .line 108
    :cond_9
    :goto_9
    if-eqz v8, :cond_a

    .line 109
    .line 110
    goto :goto_a

    .line 111
    :cond_a
    move v10, v14

    .line 112
    :goto_a
    move v8, v10

    .line 113
    move v10, v12

    .line 114
    goto :goto_b

    .line 115
    :cond_b
    move-object v0, v9

    .line 116
    move-object v13, v0

    .line 117
    move v8, v10

    .line 118
    move v11, v8

    .line 119
    :goto_b
    and-long/2addr v2, v6

    .line 120
    cmp-long v2, v2, v4

    .line 121
    .line 122
    if-eqz v2, :cond_c

    .line 123
    .line 124
    iget-object v2, v1, Lq8/Qc;->X:Lcom/apple/android/music/common/views/CustomTextView;

    .line 125
    .line 126
    invoke-virtual {v2, v10}, Landroid/view/View;->setVisibility(I)V

    .line 127
    .line 128
    .line 129
    iget-object v2, v1, Lq8/Qc;->Y:Lcom/apple/android/music/common/views/CustomTextView;

    .line 130
    .line 131
    invoke-virtual {v2, v11}, Landroid/view/View;->setVisibility(I)V

    .line 132
    .line 133
    .line 134
    iget-object v2, v1, Lq8/Qc;->Z:Lcom/apple/android/music/common/views/CustomTextView;

    .line 135
    .line 136
    invoke-static {v2, v9}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 137
    .line 138
    .line 139
    iget-object v2, v1, Lq8/Qc;->Z:Lcom/apple/android/music/common/views/CustomTextView;

    .line 140
    .line 141
    invoke-virtual {v2, v8}, Landroid/view/View;->setVisibility(I)V

    .line 142
    .line 143
    .line 144
    iget-object v2, v1, Lq8/Qc;->a0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 145
    .line 146
    invoke-static {v2, v13}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 147
    .line 148
    .line 149
    iget-object v1, v1, Lq8/Qc;->b0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 150
    .line 151
    invoke-static {v1, v0}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 152
    .line 153
    .line 154
    :cond_c
    return-void

    .line 155
    :catchall_0
    move-exception v0

    .line 156
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 157
    throw v0
.end method

.method public final o0(Lcom/apple/android/music/model/BaseShow;)V
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, v0, p1}, Landroidx/databinding/ViewDataBinding;->n0(ILandroidx/databinding/h;)V

    .line 3
    .line 4
    .line 5
    iput-object p1, p0, Lq8/Qc;->c0:Lcom/apple/android/music/model/BaseShow;

    .line 6
    .line 7
    monitor-enter p0

    .line 8
    :try_start_0
    iget-wide v0, p0, Lq8/Rc;->d0:J

    .line 9
    .line 10
    const-wide/16 v2, 0x1

    .line 11
    .line 12
    or-long/2addr v0, v2

    .line 13
    iput-wide v0, p0, Lq8/Rc;->d0:J

    .line 14
    .line 15
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 16
    const/16 p1, 0x5c

    .line 17
    .line 18
    invoke-virtual {p0, p1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 22
    .line 23
    .line 24
    return-void

    .line 25
    :catchall_0
    move-exception p1

    .line 26
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 27
    throw p1
.end method

.method public final v()Z
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-wide v0, p0, Lq8/Rc;->d0:J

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
    const-wide/16 v0, 0x2

    .line 3
    .line 4
    :try_start_0
    iput-wide v0, p0, Lq8/Rc;->d0:J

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
