.class public final Lq8/R8;
.super Lq8/P8;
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
    const/16 v1, 0xbe

    .line 3
    .line 4
    if-ne v1, p1, :cond_0

    .line 5
    .line 6
    check-cast p2, Ljava/lang/String;

    .line 7
    .line 8
    iput-object p2, p0, Lq8/P8;->d0:Ljava/lang/String;

    .line 9
    .line 10
    monitor-enter p0

    .line 11
    :try_start_0
    iget-wide p1, p0, Lq8/R8;->e0:J

    .line 12
    .line 13
    const-wide/16 v2, 0x1

    .line 14
    .line 15
    or-long/2addr p1, v2

    .line 16
    iput-wide p1, p0, Lq8/R8;->e0:J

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
    iput-object p2, p0, Lq8/P8;->b0:Ljava/lang/String;

    .line 36
    .line 37
    monitor-enter p0

    .line 38
    :try_start_2
    iget-wide p1, p0, Lq8/R8;->e0:J

    .line 39
    .line 40
    const-wide/16 v2, 0x2

    .line 41
    .line 42
    or-long/2addr p1, v2

    .line 43
    iput-wide p1, p0, Lq8/R8;->e0:J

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
    const/16 v1, 0x160

    .line 57
    .line 58
    if-ne v1, p1, :cond_2

    .line 59
    .line 60
    check-cast p2, Ljava/lang/String;

    .line 61
    .line 62
    iput-object p2, p0, Lq8/P8;->c0:Ljava/lang/String;

    .line 63
    .line 64
    monitor-enter p0

    .line 65
    :try_start_4
    iget-wide p1, p0, Lq8/R8;->e0:J

    .line 66
    .line 67
    const-wide/16 v2, 0x4

    .line 68
    .line 69
    or-long/2addr p1, v2

    .line 70
    iput-wide p1, p0, Lq8/R8;->e0:J

    .line 71
    .line 72
    monitor-exit p0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 73
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 74
    .line 75
    .line 76
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 77
    .line 78
    .line 79
    return v0

    .line 80
    :catchall_2
    move-exception p1

    .line 81
    :try_start_5
    monitor-exit p0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    .line 82
    throw p1

    .line 83
    :cond_2
    const/4 p0, 0x0

    .line 84
    return p0
.end method

.method public final l()V
    .locals 19

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v2, v1, Lq8/R8;->e0:J

    .line 5
    .line 6
    const-wide/16 v4, 0x0

    .line 7
    .line 8
    iput-wide v4, v1, Lq8/R8;->e0:J

    .line 9
    .line 10
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    iget-object v8, v1, Lq8/P8;->d0:Ljava/lang/String;

    .line 12
    .line 13
    iget-object v0, v1, Lq8/P8;->b0:Ljava/lang/String;

    .line 14
    .line 15
    iget-object v6, v1, Lq8/P8;->c0:Ljava/lang/String;

    .line 16
    .line 17
    const-wide/16 v9, 0x9

    .line 18
    .line 19
    and-long v11, v2, v9

    .line 20
    .line 21
    cmp-long v7, v11, v4

    .line 22
    .line 23
    const/4 v11, 0x0

    .line 24
    if-eqz v7, :cond_4

    .line 25
    .line 26
    if-eqz v8, :cond_0

    .line 27
    .line 28
    const/4 v12, 0x1

    .line 29
    goto :goto_0

    .line 30
    :cond_0
    move v12, v11

    .line 31
    :goto_0
    if-eqz v7, :cond_2

    .line 32
    .line 33
    if-eqz v12, :cond_1

    .line 34
    .line 35
    const-wide/16 v13, 0x20

    .line 36
    .line 37
    :goto_1
    or-long/2addr v2, v13

    .line 38
    goto :goto_2

    .line 39
    :cond_1
    const-wide/16 v13, 0x10

    .line 40
    .line 41
    goto :goto_1

    .line 42
    :cond_2
    :goto_2
    if-eqz v12, :cond_3

    .line 43
    .line 44
    goto :goto_3

    .line 45
    :cond_3
    const/16 v11, 0x8

    .line 46
    .line 47
    :cond_4
    :goto_3
    const-wide/16 v12, 0xa

    .line 48
    .line 49
    and-long/2addr v12, v2

    .line 50
    cmp-long v7, v12, v4

    .line 51
    .line 52
    const-wide/16 v12, 0xc

    .line 53
    .line 54
    and-long/2addr v12, v2

    .line 55
    cmp-long v17, v12, v4

    .line 56
    .line 57
    if-eqz v7, :cond_5

    .line 58
    .line 59
    iget-object v7, v1, Lq8/P8;->X:Lcom/apple/android/music/common/views/Monogram;

    .line 60
    .line 61
    invoke-virtual {v7, v0}, Lcom/apple/android/music/common/views/Monogram;->setUserName(Ljava/lang/String;)V

    .line 62
    .line 63
    .line 64
    iget-object v7, v1, Lq8/P8;->a0:Lcom/apple/android/music/common/views/AutosizeTextView;

    .line 65
    .line 66
    invoke-static {v7, v0}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 67
    .line 68
    .line 69
    :cond_5
    and-long/2addr v2, v9

    .line 70
    cmp-long v0, v2, v4

    .line 71
    .line 72
    if-eqz v0, :cond_6

    .line 73
    .line 74
    iget-object v0, v1, Lq8/P8;->Y:Lcom/apple/android/music/common/CustomImageView;

    .line 75
    .line 76
    invoke-virtual {v0, v11}, Landroid/view/View;->setVisibility(I)V

    .line 77
    .line 78
    .line 79
    iget-object v0, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 80
    .line 81
    check-cast v0, Lq8/w0;

    .line 82
    .line 83
    iget-object v7, v1, Lq8/P8;->Y:Lcom/apple/android/music/common/CustomImageView;

    .line 84
    .line 85
    const/4 v15, 0x0

    .line 86
    const/16 v16, 0x0

    .line 87
    .line 88
    const/4 v9, 0x0

    .line 89
    const/4 v10, 0x0

    .line 90
    const/4 v11, 0x0

    .line 91
    const/4 v12, 0x0

    .line 92
    const/4 v13, 0x0

    .line 93
    const/4 v14, 0x0

    .line 94
    move-object/from16 v18, v6

    .line 95
    .line 96
    move-object v6, v0

    .line 97
    move-object/from16 v0, v18

    .line 98
    .line 99
    invoke-static/range {v6 .. v16}, Lq8/G0;->m(Lq8/w0;Landroid/view/View;Ljava/lang/String;Lcom/apple/android/music/model/CollectionItemView;Lj7/a;Lcom/apple/android/music/i0;[Ljava/lang/String;Ljava/lang/Integer;Lq8/G0$c;FLcom/apple/android/music/model/ArtworkVariantType;)V

    .line 100
    .line 101
    .line 102
    goto :goto_4

    .line 103
    :cond_6
    move-object v0, v6

    .line 104
    :goto_4
    if-eqz v17, :cond_7

    .line 105
    .line 106
    iget-object v1, v1, Lq8/P8;->Z:Lcom/apple/android/music/common/views/CustomTextView;

    .line 107
    .line 108
    invoke-static {v1, v0}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 109
    .line 110
    .line 111
    :cond_7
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
    iget-wide v0, p0, Lq8/R8;->e0:J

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
    const-wide/16 v0, 0x8

    .line 3
    .line 4
    :try_start_0
    iput-wide v0, p0, Lq8/R8;->e0:J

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
