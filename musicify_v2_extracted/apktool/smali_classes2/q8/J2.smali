.class public final Lq8/J2;
.super Lq8/I2;
.source "MusicApp"


# instance fields
.field public c0:J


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
    const/16 v1, 0x62

    .line 3
    .line 4
    if-ne v1, p1, :cond_0

    .line 5
    .line 6
    check-cast p2, Ljava/util/List;

    .line 7
    .line 8
    iput-object p2, p0, Lq8/I2;->b0:Ljava/lang/Object;

    .line 9
    .line 10
    monitor-enter p0

    .line 11
    :try_start_0
    iget-wide p1, p0, Lq8/J2;->c0:J

    .line 12
    .line 13
    const-wide/16 v2, 0x1

    .line 14
    .line 15
    or-long/2addr p1, v2

    .line 16
    iput-wide p1, p0, Lq8/J2;->c0:J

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
    const/16 v1, 0x1b9

    .line 30
    .line 31
    if-ne v1, p1, :cond_1

    .line 32
    .line 33
    check-cast p2, Ljava/lang/String;

    .line 34
    .line 35
    iput-object p2, p0, Lq8/I2;->Y:Ljava/io/Serializable;

    .line 36
    .line 37
    monitor-enter p0

    .line 38
    :try_start_2
    iget-wide p1, p0, Lq8/J2;->c0:J

    .line 39
    .line 40
    const-wide/16 v2, 0x2

    .line 41
    .line 42
    or-long/2addr p1, v2

    .line 43
    iput-wide p1, p0, Lq8/J2;->c0:J

    .line 44
    .line 45
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 46
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 47
    .line 48
    .line 49
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 50
    .line 51
    .line 52
    return v0

    .line 53
    :catchall_1
    move-exception p1

    .line 54
    :try_start_3
    monitor-exit p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 55
    throw p1

    .line 56
    :cond_1
    const/4 p0, 0x0

    .line 57
    return p0
.end method

.method public final l()V
    .locals 14

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-wide v0, p0, Lq8/J2;->c0:J

    .line 3
    .line 4
    const-wide/16 v2, 0x0

    .line 5
    .line 6
    iput-wide v2, p0, Lq8/J2;->c0:J

    .line 7
    .line 8
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 9
    iget-object v4, p0, Lq8/I2;->b0:Ljava/lang/Object;

    .line 10
    .line 11
    check-cast v4, Ljava/util/List;

    .line 12
    .line 13
    iget-object v5, p0, Lq8/I2;->Y:Ljava/io/Serializable;

    .line 14
    .line 15
    check-cast v5, Ljava/lang/String;

    .line 16
    .line 17
    const-wide/16 v6, 0x6

    .line 18
    .line 19
    and-long v8, v0, v6

    .line 20
    .line 21
    cmp-long v8, v8, v2

    .line 22
    .line 23
    const/4 v9, 0x0

    .line 24
    if-eqz v8, :cond_2

    .line 25
    .line 26
    invoke-static {v5}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 27
    .line 28
    .line 29
    move-result v10

    .line 30
    iget-object v11, p0, Lq8/I2;->X:Landroid/view/View;

    .line 31
    .line 32
    check-cast v11, Lcom/apple/android/music/common/views/CustomTextView;

    .line 33
    .line 34
    invoke-virtual {v11}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 35
    .line 36
    .line 37
    move-result-object v11

    .line 38
    const v12, 0x7f14024d

    .line 39
    .line 40
    .line 41
    filled-new-array {v5}, [Ljava/lang/Object;

    .line 42
    .line 43
    .line 44
    move-result-object v13

    .line 45
    invoke-virtual {v11, v12, v13}, Landroid/content/res/Resources;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v11

    .line 49
    if-eqz v8, :cond_1

    .line 50
    .line 51
    if-eqz v10, :cond_0

    .line 52
    .line 53
    const-wide/16 v12, 0x10

    .line 54
    .line 55
    :goto_0
    or-long/2addr v0, v12

    .line 56
    goto :goto_1

    .line 57
    :cond_0
    const-wide/16 v12, 0x8

    .line 58
    .line 59
    goto :goto_0

    .line 60
    :cond_1
    :goto_1
    if-eqz v10, :cond_3

    .line 61
    .line 62
    const/16 v9, 0x8

    .line 63
    .line 64
    goto :goto_2

    .line 65
    :cond_2
    const/4 v11, 0x0

    .line 66
    :cond_3
    :goto_2
    const-wide/16 v12, 0x5

    .line 67
    .line 68
    and-long/2addr v12, v0

    .line 69
    cmp-long v8, v12, v2

    .line 70
    .line 71
    if-eqz v8, :cond_4

    .line 72
    .line 73
    iget-object v8, p0, Lq8/I2;->a0:Ljava/lang/Object;

    .line 74
    .line 75
    check-cast v8, Landroid/widget/LinearLayout;

    .line 76
    .line 77
    invoke-static {v8, v4}, Lq8/T1;->s(Landroid/view/View;Ljava/util/List;)V

    .line 78
    .line 79
    .line 80
    :cond_4
    and-long/2addr v0, v6

    .line 81
    cmp-long v0, v0, v2

    .line 82
    .line 83
    if-eqz v0, :cond_6

    .line 84
    .line 85
    sget v0, Landroidx/databinding/ViewDataBinding;->L:I

    .line 86
    .line 87
    const/4 v1, 0x4

    .line 88
    if-lt v0, v1, :cond_5

    .line 89
    .line 90
    iget-object v0, p0, Lq8/I2;->X:Landroid/view/View;

    .line 91
    .line 92
    check-cast v0, Lcom/apple/android/music/common/views/CustomTextView;

    .line 93
    .line 94
    invoke-virtual {v0, v11}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 95
    .line 96
    .line 97
    :cond_5
    iget-object v0, p0, Lq8/I2;->X:Landroid/view/View;

    .line 98
    .line 99
    check-cast v0, Lcom/apple/android/music/common/views/CustomTextView;

    .line 100
    .line 101
    invoke-static {v0, v5}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 102
    .line 103
    .line 104
    iget-object p0, p0, Lq8/I2;->X:Landroid/view/View;

    .line 105
    .line 106
    check-cast p0, Lcom/apple/android/music/common/views/CustomTextView;

    .line 107
    .line 108
    invoke-virtual {p0, v9}, Landroid/view/View;->setVisibility(I)V

    .line 109
    .line 110
    .line 111
    :cond_6
    return-void

    .line 112
    :catchall_0
    move-exception v0

    .line 113
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 114
    throw v0
.end method

.method public final v()Z
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-wide v0, p0, Lq8/J2;->c0:J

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
    const-wide/16 v0, 0x4

    .line 3
    .line 4
    :try_start_0
    iput-wide v0, p0, Lq8/J2;->c0:J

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
