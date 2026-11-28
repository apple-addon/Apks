.class public final Lq8/h9;
.super Lq8/g9;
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
    check-cast p3, Lcom/apple/android/music/model/CollectionItemView;

    .line 5
    .line 6
    const/4 p1, 0x1

    .line 7
    if-nez p2, :cond_1

    .line 8
    .line 9
    monitor-enter p0

    .line 10
    :try_start_0
    iget-wide p2, p0, Lq8/h9;->d0:J

    .line 11
    .line 12
    const-wide/16 v0, 0x1

    .line 13
    .line 14
    or-long/2addr p2, v0

    .line 15
    iput-wide p2, p0, Lq8/h9;->d0:J

    .line 16
    .line 17
    monitor-exit p0

    .line 18
    return p1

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
    const/16 p3, 0xbe

    .line 23
    .line 24
    if-ne p2, p3, :cond_2

    .line 25
    .line 26
    monitor-enter p0

    .line 27
    :try_start_1
    iget-wide p2, p0, Lq8/h9;->d0:J

    .line 28
    .line 29
    const-wide/16 v0, 0x2

    .line 30
    .line 31
    or-long/2addr p2, v0

    .line 32
    iput-wide p2, p0, Lq8/h9;->d0:J

    .line 33
    .line 34
    monitor-exit p0

    .line 35
    return p1

    .line 36
    :catchall_1
    move-exception p1

    .line 37
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 38
    throw p1

    .line 39
    :cond_2
    const/16 p3, 0x1b9

    .line 40
    .line 41
    if-ne p2, p3, :cond_3

    .line 42
    .line 43
    monitor-enter p0

    .line 44
    :try_start_2
    iget-wide p2, p0, Lq8/h9;->d0:J

    .line 45
    .line 46
    const-wide/16 v0, 0x4

    .line 47
    .line 48
    or-long/2addr p2, v0

    .line 49
    iput-wide p2, p0, Lq8/h9;->d0:J

    .line 50
    .line 51
    monitor-exit p0

    .line 52
    return p1

    .line 53
    :catchall_2
    move-exception p1

    .line 54
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 55
    throw p1

    .line 56
    :cond_3
    const/16 p3, 0x1a7

    .line 57
    .line 58
    if-ne p2, p3, :cond_4

    .line 59
    .line 60
    monitor-enter p0

    .line 61
    :try_start_3
    iget-wide p2, p0, Lq8/h9;->d0:J

    .line 62
    .line 63
    const-wide/16 v0, 0x8

    .line 64
    .line 65
    or-long/2addr p2, v0

    .line 66
    iput-wide p2, p0, Lq8/h9;->d0:J

    .line 67
    .line 68
    monitor-exit p0

    .line 69
    return p1

    .line 70
    :catchall_3
    move-exception p1

    .line 71
    monitor-exit p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_3

    .line 72
    throw p1

    .line 73
    :cond_4
    :goto_0
    const/4 p0, 0x0

    .line 74
    return p0
.end method

.method public final j0(ILjava/lang/Object;)Z
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    const/16 v1, 0x5c

    .line 3
    .line 4
    if-ne v1, p1, :cond_0

    .line 5
    .line 6
    check-cast p2, Lcom/apple/android/music/model/CollectionItemView;

    .line 7
    .line 8
    invoke-virtual {p0, v0, p2}, Landroidx/databinding/ViewDataBinding;->n0(ILandroidx/databinding/h;)V

    .line 9
    .line 10
    .line 11
    iput-object p2, p0, Lq8/g9;->b0:Lcom/apple/android/music/model/CollectionItemView;

    .line 12
    .line 13
    monitor-enter p0

    .line 14
    :try_start_0
    iget-wide p1, p0, Lq8/h9;->d0:J

    .line 15
    .line 16
    const-wide/16 v2, 0x1

    .line 17
    .line 18
    or-long/2addr p1, v2

    .line 19
    iput-wide p1, p0, Lq8/h9;->d0:J

    .line 20
    .line 21
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 22
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 26
    .line 27
    .line 28
    const/4 p0, 0x1

    .line 29
    return p0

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
    return v0
.end method

.method public final l()V
    .locals 18

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v2, v1, Lq8/h9;->d0:J

    .line 5
    .line 6
    const-wide/16 v4, 0x0

    .line 7
    .line 8
    iput-wide v4, v1, Lq8/h9;->d0:J

    .line 9
    .line 10
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    iget-object v9, v1, Lq8/g9;->b0:Lcom/apple/android/music/model/CollectionItemView;

    .line 12
    .line 13
    const-wide/16 v6, 0x1f

    .line 14
    .line 15
    and-long/2addr v6, v2

    .line 16
    cmp-long v0, v6, v4

    .line 17
    .line 18
    const-wide/16 v6, 0x15

    .line 19
    .line 20
    const-wide/16 v10, 0x13

    .line 21
    .line 22
    const-wide/16 v12, 0x19

    .line 23
    .line 24
    const/4 v8, 0x0

    .line 25
    if-eqz v0, :cond_3

    .line 26
    .line 27
    and-long v14, v2, v12

    .line 28
    .line 29
    cmp-long v0, v14, v4

    .line 30
    .line 31
    if-eqz v0, :cond_0

    .line 32
    .line 33
    if-eqz v9, :cond_0

    .line 34
    .line 35
    invoke-interface {v9}, Lcom/apple/android/music/model/CollectionItemView;->getSubTitle()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    goto :goto_0

    .line 40
    :cond_0
    move-object v0, v8

    .line 41
    :goto_0
    and-long v14, v2, v10

    .line 42
    .line 43
    cmp-long v14, v14, v4

    .line 44
    .line 45
    if-eqz v14, :cond_1

    .line 46
    .line 47
    if-eqz v9, :cond_1

    .line 48
    .line 49
    invoke-interface {v9}, Lcom/apple/android/music/model/CollectionItemView;->getImageUrl()Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v14

    .line 53
    goto :goto_1

    .line 54
    :cond_1
    move-object v14, v8

    .line 55
    :goto_1
    and-long v15, v2, v6

    .line 56
    .line 57
    cmp-long v15, v15, v4

    .line 58
    .line 59
    if-eqz v15, :cond_2

    .line 60
    .line 61
    if-eqz v9, :cond_2

    .line 62
    .line 63
    invoke-interface {v9}, Lcom/apple/android/music/model/CollectionItemView;->getTitle()Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object v8

    .line 67
    :cond_2
    move-object/from16 v17, v8

    .line 68
    .line 69
    move-object v8, v0

    .line 70
    move-object/from16 v0, v17

    .line 71
    .line 72
    goto :goto_2

    .line 73
    :cond_3
    move-object v0, v8

    .line 74
    move-object v14, v0

    .line 75
    :goto_2
    and-long/2addr v12, v2

    .line 76
    cmp-long v12, v12, v4

    .line 77
    .line 78
    if-eqz v12, :cond_4

    .line 79
    .line 80
    iget-object v12, v1, Lq8/g9;->X:Lcom/apple/android/music/common/views/CustomTextView;

    .line 81
    .line 82
    invoke-static {v12, v8}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 83
    .line 84
    .line 85
    :cond_4
    and-long/2addr v6, v2

    .line 86
    cmp-long v6, v6, v4

    .line 87
    .line 88
    if-eqz v6, :cond_5

    .line 89
    .line 90
    iget-object v6, v1, Lq8/g9;->Z:Lcom/apple/android/music/common/views/CustomTextView;

    .line 91
    .line 92
    invoke-static {v6, v0}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 93
    .line 94
    .line 95
    :cond_5
    and-long/2addr v2, v10

    .line 96
    cmp-long v0, v2, v4

    .line 97
    .line 98
    if-eqz v0, :cond_6

    .line 99
    .line 100
    iget-object v0, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 101
    .line 102
    move-object v6, v0

    .line 103
    check-cast v6, Lq8/w0;

    .line 104
    .line 105
    iget-object v7, v1, Lq8/g9;->a0:Lcom/apple/android/music/player/NowPlayingContentView;

    .line 106
    .line 107
    const/4 v15, 0x0

    .line 108
    const/16 v16, 0x0

    .line 109
    .line 110
    const/4 v10, 0x0

    .line 111
    const/4 v11, 0x0

    .line 112
    const/4 v12, 0x0

    .line 113
    const/4 v13, 0x0

    .line 114
    move-object v8, v14

    .line 115
    const/4 v14, 0x0

    .line 116
    invoke-static/range {v6 .. v16}, Lq8/G0;->m(Lq8/w0;Landroid/view/View;Ljava/lang/String;Lcom/apple/android/music/model/CollectionItemView;Lj7/a;Lcom/apple/android/music/i0;[Ljava/lang/String;Ljava/lang/Integer;Lq8/G0$c;FLcom/apple/android/music/model/ArtworkVariantType;)V

    .line 117
    .line 118
    .line 119
    :cond_6
    return-void

    .line 120
    :catchall_0
    move-exception v0

    .line 121
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 122
    throw v0
.end method

.method public final v()Z
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-wide v0, p0, Lq8/h9;->d0:J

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
    iput-wide v0, p0, Lq8/h9;->d0:J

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
