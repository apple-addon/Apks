.class public final Lq8/Va;
.super Lq8/Ua;
.source "MusicApp"


# instance fields
.field public b0:J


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
    iget-wide p2, p0, Lq8/Va;->b0:J

    .line 11
    .line 12
    const-wide/16 v0, 0x1

    .line 13
    .line 14
    or-long/2addr p2, v0

    .line 15
    iput-wide p2, p0, Lq8/Va;->b0:J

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
    const/16 p3, 0x6c

    .line 23
    .line 24
    if-ne p2, p3, :cond_2

    .line 25
    .line 26
    monitor-enter p0

    .line 27
    :try_start_1
    iget-wide p2, p0, Lq8/Va;->b0:J

    .line 28
    .line 29
    const-wide/16 v0, 0x20

    .line 30
    .line 31
    or-long/2addr p2, v0

    .line 32
    iput-wide p2, p0, Lq8/Va;->b0:J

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
    :goto_0
    const/4 p0, 0x0

    .line 40
    return p0
.end method

.method public final j0(ILjava/lang/Object;)Z
    .locals 2

    .line 1
    const/16 v0, 0xaa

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
    invoke-virtual {p0, p1}, Lq8/Va;->q0(Z)V

    .line 13
    .line 14
    .line 15
    return v1

    .line 16
    :cond_0
    const/16 v0, 0x150

    .line 17
    .line 18
    if-ne v0, p1, :cond_1

    .line 19
    .line 20
    check-cast p2, Ljava/lang/Integer;

    .line 21
    .line 22
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 23
    .line 24
    .line 25
    return v1

    .line 26
    :cond_1
    const/16 v0, 0x5f

    .line 27
    .line 28
    if-ne v0, p1, :cond_2

    .line 29
    .line 30
    check-cast p2, Lcom/apple/android/music/common/R0;

    .line 31
    .line 32
    iput-object p2, p0, Lq8/Ua;->Z:Lcom/apple/android/music/common/R0;

    .line 33
    .line 34
    return v1

    .line 35
    :cond_2
    const/16 v0, 0xae

    .line 36
    .line 37
    if-ne v0, p1, :cond_3

    .line 38
    .line 39
    check-cast p2, Ljava/lang/Boolean;

    .line 40
    .line 41
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 42
    .line 43
    .line 44
    return v1

    .line 45
    :cond_3
    const/16 v0, 0x5c

    .line 46
    .line 47
    if-ne v0, p1, :cond_4

    .line 48
    .line 49
    check-cast p2, Lcom/apple/android/music/model/CollectionItemView;

    .line 50
    .line 51
    invoke-virtual {p0, p2}, Lq8/Va;->o0(Lcom/apple/android/music/model/CollectionItemView;)V

    .line 52
    .line 53
    .line 54
    return v1

    .line 55
    :cond_4
    const/4 p0, 0x0

    .line 56
    return p0
.end method

.method public final l()V
    .locals 20

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v2, v1, Lq8/Va;->b0:J

    .line 5
    .line 6
    const-wide/16 v4, 0x0

    .line 7
    .line 8
    iput-wide v4, v1, Lq8/Va;->b0:J

    .line 9
    .line 10
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    iget-boolean v0, v1, Lq8/Ua;->a0:Z

    .line 12
    .line 13
    iget-object v6, v1, Lq8/Ua;->Y:Lcom/apple/android/music/model/CollectionItemView;

    .line 14
    .line 15
    const-wide/16 v7, 0x42

    .line 16
    .line 17
    and-long v9, v2, v7

    .line 18
    .line 19
    cmp-long v9, v9, v4

    .line 20
    .line 21
    const/4 v10, 0x1

    .line 22
    const/4 v11, 0x0

    .line 23
    if-eqz v9, :cond_0

    .line 24
    .line 25
    xor-int/2addr v0, v10

    .line 26
    goto :goto_0

    .line 27
    :cond_0
    move v0, v11

    .line 28
    :goto_0
    const-wide/16 v12, 0x61

    .line 29
    .line 30
    and-long v14, v2, v12

    .line 31
    .line 32
    cmp-long v9, v14, v4

    .line 33
    .line 34
    const-wide/16 v14, 0x41

    .line 35
    .line 36
    const/16 v16, 0x0

    .line 37
    .line 38
    if-eqz v9, :cond_9

    .line 39
    .line 40
    and-long v17, v2, v14

    .line 41
    .line 42
    cmp-long v9, v17, v4

    .line 43
    .line 44
    if-eqz v9, :cond_4

    .line 45
    .line 46
    if-eqz v6, :cond_1

    .line 47
    .line 48
    invoke-interface {v6}, Lcom/apple/android/music/model/CollectionItemView;->isCompact()Z

    .line 49
    .line 50
    .line 51
    move-result v17

    .line 52
    goto :goto_1

    .line 53
    :cond_1
    move/from16 v17, v11

    .line 54
    .line 55
    :goto_1
    if-eqz v9, :cond_3

    .line 56
    .line 57
    if-eqz v17, :cond_2

    .line 58
    .line 59
    const-wide/16 v18, 0x400

    .line 60
    .line 61
    :goto_2
    or-long v2, v2, v18

    .line 62
    .line 63
    goto :goto_3

    .line 64
    :cond_2
    const-wide/16 v18, 0x200

    .line 65
    .line 66
    goto :goto_2

    .line 67
    :cond_3
    :goto_3
    if-eqz v17, :cond_4

    .line 68
    .line 69
    const/16 v9, 0x8

    .line 70
    .line 71
    goto :goto_4

    .line 72
    :cond_4
    move v9, v11

    .line 73
    :goto_4
    if-eqz v6, :cond_5

    .line 74
    .line 75
    invoke-interface {v6}, Lcom/apple/android/music/model/CollectionItemView;->getDescription()Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object v6

    .line 79
    goto :goto_5

    .line 80
    :cond_5
    move-object/from16 v6, v16

    .line 81
    .line 82
    :goto_5
    if-nez v6, :cond_6

    .line 83
    .line 84
    goto :goto_6

    .line 85
    :cond_6
    move v10, v11

    .line 86
    :goto_6
    and-long v17, v2, v12

    .line 87
    .line 88
    cmp-long v11, v17, v4

    .line 89
    .line 90
    if-eqz v11, :cond_7

    .line 91
    .line 92
    if-eqz v10, :cond_8

    .line 93
    .line 94
    const-wide/16 v17, 0x100

    .line 95
    .line 96
    :goto_7
    or-long v2, v2, v17

    .line 97
    .line 98
    :cond_7
    move v11, v10

    .line 99
    goto :goto_8

    .line 100
    :cond_8
    const-wide/16 v17, 0x80

    .line 101
    .line 102
    goto :goto_7

    .line 103
    :cond_9
    move v9, v11

    .line 104
    move-object/from16 v6, v16

    .line 105
    .line 106
    :goto_8
    and-long/2addr v12, v2

    .line 107
    cmp-long v10, v12, v4

    .line 108
    .line 109
    if-eqz v10, :cond_b

    .line 110
    .line 111
    if-eqz v11, :cond_a

    .line 112
    .line 113
    const-string v6, ""

    .line 114
    .line 115
    :cond_a
    invoke-static {v6}, Landroid/text/Html;->fromHtml(Ljava/lang/String;)Landroid/text/Spanned;

    .line 116
    .line 117
    .line 118
    move-result-object v16

    .line 119
    :cond_b
    move-object/from16 v6, v16

    .line 120
    .line 121
    if-eqz v10, :cond_c

    .line 122
    .line 123
    iget-object v10, v1, Lq8/Ua;->X:Lcom/apple/android/music/common/views/ExpandCollapseTextView;

    .line 124
    .line 125
    invoke-static {v10, v6}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 126
    .line 127
    .line 128
    :cond_c
    and-long v10, v2, v14

    .line 129
    .line 130
    cmp-long v6, v10, v4

    .line 131
    .line 132
    if-eqz v6, :cond_d

    .line 133
    .line 134
    iget-object v6, v1, Lq8/Ua;->X:Lcom/apple/android/music/common/views/ExpandCollapseTextView;

    .line 135
    .line 136
    invoke-virtual {v6, v9}, Landroid/view/View;->setVisibility(I)V

    .line 137
    .line 138
    .line 139
    :cond_d
    and-long/2addr v2, v7

    .line 140
    cmp-long v2, v2, v4

    .line 141
    .line 142
    if-eqz v2, :cond_e

    .line 143
    .line 144
    iget-object v1, v1, Lq8/Ua;->X:Lcom/apple/android/music/common/views/ExpandCollapseTextView;

    .line 145
    .line 146
    invoke-virtual {v1, v0}, Lcom/apple/android/music/common/views/ExpandCollapseTextView;->setEllipsizeEnabled(Z)V

    .line 147
    .line 148
    .line 149
    :cond_e
    return-void

    .line 150
    :catchall_0
    move-exception v0

    .line 151
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 152
    throw v0
.end method

.method public final o0(Lcom/apple/android/music/model/CollectionItemView;)V
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, v0, p1}, Landroidx/databinding/ViewDataBinding;->n0(ILandroidx/databinding/h;)V

    .line 3
    .line 4
    .line 5
    iput-object p1, p0, Lq8/Ua;->Y:Lcom/apple/android/music/model/CollectionItemView;

    .line 6
    .line 7
    monitor-enter p0

    .line 8
    :try_start_0
    iget-wide v0, p0, Lq8/Va;->b0:J

    .line 9
    .line 10
    const-wide/16 v2, 0x1

    .line 11
    .line 12
    or-long/2addr v0, v2

    .line 13
    iput-wide v0, p0, Lq8/Va;->b0:J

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

.method public final p0(Lcom/apple/android/music/common/R0;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lq8/Ua;->Z:Lcom/apple/android/music/common/R0;

    .line 2
    .line 3
    return-void
.end method

.method public final q0(Z)V
    .locals 4

    .line 1
    iput-boolean p1, p0, Lq8/Ua;->a0:Z

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/Va;->b0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x2

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/Va;->b0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    const/16 p1, 0xaa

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
    iget-wide v0, p0, Lq8/Va;->b0:J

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
    iput-wide v0, p0, Lq8/Va;->b0:J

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
