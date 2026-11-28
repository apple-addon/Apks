.class public final Lq8/x9;
.super Lq8/w9;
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
    .locals 2

    .line 1
    const/16 v0, 0xf9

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
    invoke-virtual {p0, p1}, Lq8/x9;->p0(Z)V

    .line 13
    .line 14
    .line 15
    return v1

    .line 16
    :cond_0
    const/16 v0, 0xee

    .line 17
    .line 18
    if-ne v0, p1, :cond_1

    .line 19
    .line 20
    check-cast p2, Ljava/lang/Boolean;

    .line 21
    .line 22
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 23
    .line 24
    .line 25
    move-result p1

    .line 26
    invoke-virtual {p0, p1}, Lq8/x9;->o0(Z)V

    .line 27
    .line 28
    .line 29
    return v1

    .line 30
    :cond_1
    const/4 p0, 0x0

    .line 31
    return p0
.end method

.method public final l()V
    .locals 14

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-wide v0, p0, Lq8/x9;->c0:J

    .line 3
    .line 4
    const-wide/16 v2, 0x0

    .line 5
    .line 6
    iput-wide v2, p0, Lq8/x9;->c0:J

    .line 7
    .line 8
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 9
    iget-boolean v4, p0, Lq8/w9;->b0:Z

    .line 10
    .line 11
    iget-boolean v5, p0, Lq8/w9;->a0:Z

    .line 12
    .line 13
    const-wide/16 v6, 0x5

    .line 14
    .line 15
    and-long v8, v0, v6

    .line 16
    .line 17
    cmp-long v8, v8, v2

    .line 18
    .line 19
    const/4 v9, 0x0

    .line 20
    if-eqz v8, :cond_1

    .line 21
    .line 22
    if-eqz v8, :cond_2

    .line 23
    .line 24
    if-eqz v4, :cond_0

    .line 25
    .line 26
    const-wide/16 v10, 0x10

    .line 27
    .line 28
    :goto_0
    or-long/2addr v0, v10

    .line 29
    goto :goto_1

    .line 30
    :cond_0
    const-wide/16 v10, 0x8

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_1
    move v4, v9

    .line 34
    :cond_2
    :goto_1
    const-wide/16 v10, 0x6

    .line 35
    .line 36
    and-long v12, v0, v10

    .line 37
    .line 38
    cmp-long v8, v12, v2

    .line 39
    .line 40
    if-eqz v8, :cond_4

    .line 41
    .line 42
    if-eqz v8, :cond_5

    .line 43
    .line 44
    if-eqz v5, :cond_3

    .line 45
    .line 46
    const-wide/16 v8, 0x40

    .line 47
    .line 48
    :goto_2
    or-long/2addr v0, v8

    .line 49
    goto :goto_3

    .line 50
    :cond_3
    const-wide/16 v8, 0x20

    .line 51
    .line 52
    goto :goto_2

    .line 53
    :cond_4
    move v5, v9

    .line 54
    :cond_5
    :goto_3
    and-long v8, v0, v10

    .line 55
    .line 56
    cmp-long v8, v8, v2

    .line 57
    .line 58
    const/16 v9, 0x11

    .line 59
    .line 60
    if-eqz v8, :cond_6

    .line 61
    .line 62
    sget v8, Landroidx/databinding/ViewDataBinding;->L:I

    .line 63
    .line 64
    if-lt v8, v9, :cond_6

    .line 65
    .line 66
    iget-object v8, p0, Lq8/w9;->Y:Landroid/widget/LinearLayout;

    .line 67
    .line 68
    invoke-virtual {v8, v5}, Landroid/view/View;->setLayoutDirection(I)V

    .line 69
    .line 70
    .line 71
    :cond_6
    and-long/2addr v0, v6

    .line 72
    cmp-long v0, v0, v2

    .line 73
    .line 74
    if-eqz v0, :cond_7

    .line 75
    .line 76
    sget v0, Landroidx/databinding/ViewDataBinding;->L:I

    .line 77
    .line 78
    if-lt v0, v9, :cond_7

    .line 79
    .line 80
    iget-object p0, p0, Lq8/w9;->Z:Landroid/widget/LinearLayout;

    .line 81
    .line 82
    invoke-virtual {p0, v4}, Landroid/view/View;->setLayoutDirection(I)V

    .line 83
    .line 84
    .line 85
    :cond_7
    return-void

    .line 86
    :catchall_0
    move-exception v0

    .line 87
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 88
    throw v0
.end method

.method public final o0(Z)V
    .locals 4

    .line 1
    iput-boolean p1, p0, Lq8/w9;->a0:Z

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/x9;->c0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x2

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/x9;->c0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    const/16 p1, 0xee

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
    iput-boolean p1, p0, Lq8/w9;->b0:Z

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/x9;->c0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x1

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/x9;->c0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    const/16 p1, 0xf9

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
    iget-wide v0, p0, Lq8/x9;->c0:J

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
    iput-wide v0, p0, Lq8/x9;->c0:J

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
