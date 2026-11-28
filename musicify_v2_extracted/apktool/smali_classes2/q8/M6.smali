.class public final Lq8/M6;
.super Lq8/L6;
.source "MusicApp"

# interfaces
.implements LU8/b$a;


# instance fields
.field public final h0:LU8/b;

.field public i0:J


# direct methods
.method public constructor <init>(Landroidx/databinding/f;Landroid/view/View;)V
    .locals 12

    .line 1
    const/4 v0, 0x5

    .line 2
    const/4 v1, 0x0

    .line 3
    invoke-static {p1, p2, v0, v1, v1}, Landroidx/databinding/ViewDataBinding;->C(Landroidx/databinding/f;Landroid/view/View;ILandroidx/databinding/ViewDataBinding$f;Landroid/util/SparseIntArray;)[Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const/4 v2, 0x1

    .line 8
    aget-object v3, v0, v2

    .line 9
    .line 10
    move-object v7, v3

    .line 11
    check-cast v7, Landroid/view/View;

    .line 12
    .line 13
    const/4 v3, 0x3

    .line 14
    aget-object v3, v0, v3

    .line 15
    .line 16
    move-object v8, v3

    .line 17
    check-cast v8, Lcom/apple/android/music/common/views/CustomTextView;

    .line 18
    .line 19
    const/4 v3, 0x4

    .line 20
    aget-object v3, v0, v3

    .line 21
    .line 22
    move-object v9, v3

    .line 23
    check-cast v9, Lcom/apple/android/music/common/views/CustomTextView;

    .line 24
    .line 25
    const/4 v3, 0x0

    .line 26
    aget-object v3, v0, v3

    .line 27
    .line 28
    move-object v10, v3

    .line 29
    check-cast v10, Landroid/widget/RelativeLayout;

    .line 30
    .line 31
    const/4 v3, 0x2

    .line 32
    aget-object v0, v0, v3

    .line 33
    .line 34
    move-object v11, v0

    .line 35
    check-cast v11, Landroid/widget/LinearLayout;

    .line 36
    .line 37
    move-object v4, p0

    .line 38
    move-object v5, p1

    .line 39
    move-object v6, p2

    .line 40
    invoke-direct/range {v4 .. v11}, Lq8/L6;-><init>(Landroidx/databinding/f;Landroid/view/View;Landroid/view/View;Lcom/apple/android/music/common/views/CustomTextView;Lcom/apple/android/music/common/views/CustomTextView;Landroid/widget/RelativeLayout;Landroid/widget/LinearLayout;)V

    .line 41
    .line 42
    .line 43
    const-wide/16 p0, -0x1

    .line 44
    .line 45
    iput-wide p0, v4, Lq8/M6;->i0:J

    .line 46
    .line 47
    const-class p0, Lq8/w0;

    .line 48
    .line 49
    invoke-virtual {v4, p0}, Landroidx/databinding/ViewDataBinding;->k(Ljava/lang/Class;)V

    .line 50
    .line 51
    .line 52
    iget-object p0, v4, Lq8/L6;->X:Landroid/view/View;

    .line 53
    .line 54
    invoke-virtual {p0, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 55
    .line 56
    .line 57
    iget-object p0, v4, Lq8/L6;->Y:Lcom/apple/android/music/common/views/CustomTextView;

    .line 58
    .line 59
    invoke-virtual {p0, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 60
    .line 61
    .line 62
    iget-object p0, v4, Lq8/L6;->Z:Lcom/apple/android/music/common/views/CustomTextView;

    .line 63
    .line 64
    invoke-virtual {p0, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 65
    .line 66
    .line 67
    iget-object p0, v4, Lq8/L6;->a0:Landroid/widget/RelativeLayout;

    .line 68
    .line 69
    invoke-virtual {p0, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 70
    .line 71
    .line 72
    iget-object p0, v4, Lq8/L6;->b0:Landroid/widget/LinearLayout;

    .line 73
    .line 74
    invoke-virtual {p0, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 75
    .line 76
    .line 77
    const p0, 0x7f0a02dc

    .line 78
    .line 79
    .line 80
    invoke-virtual {v6, p0, v4}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 81
    .line 82
    .line 83
    new-instance p0, LU8/b;

    .line 84
    .line 85
    invoke-direct {p0, v4, v2}, LU8/b;-><init>(LU8/b$a;I)V

    .line 86
    .line 87
    .line 88
    iput-object p0, v4, Lq8/M6;->h0:LU8/b;

    .line 89
    .line 90
    invoke-virtual {v4}, Lq8/M6;->x()V

    .line 91
    .line 92
    .line 93
    return-void
.end method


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
    iget-wide p2, p0, Lq8/M6;->i0:J

    .line 11
    .line 12
    const-wide/16 v0, 0x1

    .line 13
    .line 14
    or-long/2addr p2, v0

    .line 15
    iput-wide p2, p0, Lq8/M6;->i0:J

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
    const/16 p3, 0x1b9

    .line 23
    .line 24
    if-ne p2, p3, :cond_2

    .line 25
    .line 26
    monitor-enter p0

    .line 27
    :try_start_1
    iget-wide p2, p0, Lq8/M6;->i0:J

    .line 28
    .line 29
    const-wide/16 v0, 0x20

    .line 30
    .line 31
    or-long/2addr p2, v0

    .line 32
    iput-wide p2, p0, Lq8/M6;->i0:J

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
    const/16 p3, 0x172

    .line 40
    .line 41
    if-ne p2, p3, :cond_3

    .line 42
    .line 43
    monitor-enter p0

    .line 44
    :try_start_2
    iget-wide p2, p0, Lq8/M6;->i0:J

    .line 45
    .line 46
    const-wide/16 v0, 0x40

    .line 47
    .line 48
    or-long/2addr p2, v0

    .line 49
    iput-wide p2, p0, Lq8/M6;->i0:J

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
    :goto_0
    const/4 p0, 0x0

    .line 57
    return p0
.end method

.method public final a(Landroid/view/View;I)V
    .locals 0

    .line 1
    iget-object p2, p0, Lq8/L6;->f0:Lcom/apple/android/music/common/R0;

    .line 2
    .line 3
    iget-object p0, p0, Lq8/L6;->c0:Lcom/apple/android/music/model/CollectionItemView;

    .line 4
    .line 5
    if-eqz p2, :cond_0

    .line 6
    .line 7
    invoke-interface {p2, p1, p0}, Lcom/apple/android/music/common/R0;->x(Landroid/view/View;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 8
    .line 9
    .line 10
    :cond_0
    return-void
.end method

.method public final j0(ILjava/lang/Object;)Z
    .locals 5

    .line 1
    const/4 v0, 0x1

    .line 2
    const/16 v1, 0x150

    .line 3
    .line 4
    if-ne v1, p1, :cond_0

    .line 5
    .line 6
    check-cast p2, Ljava/lang/Integer;

    .line 7
    .line 8
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    iput p1, p0, Lq8/L6;->e0:I

    .line 13
    .line 14
    monitor-enter p0

    .line 15
    :try_start_0
    iget-wide p1, p0, Lq8/M6;->i0:J

    .line 16
    .line 17
    const-wide/16 v2, 0x2

    .line 18
    .line 19
    or-long/2addr p1, v2

    .line 20
    iput-wide p1, p0, Lq8/M6;->i0:J

    .line 21
    .line 22
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 23
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 27
    .line 28
    .line 29
    return v0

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
    const/4 v1, 0x0

    .line 34
    const/16 v2, 0x5c

    .line 35
    .line 36
    if-ne v2, p1, :cond_1

    .line 37
    .line 38
    check-cast p2, Lcom/apple/android/music/model/CollectionItemView;

    .line 39
    .line 40
    invoke-virtual {p0, v1, p2}, Landroidx/databinding/ViewDataBinding;->n0(ILandroidx/databinding/h;)V

    .line 41
    .line 42
    .line 43
    iput-object p2, p0, Lq8/L6;->c0:Lcom/apple/android/music/model/CollectionItemView;

    .line 44
    .line 45
    monitor-enter p0

    .line 46
    :try_start_2
    iget-wide p1, p0, Lq8/M6;->i0:J

    .line 47
    .line 48
    const-wide/16 v3, 0x1

    .line 49
    .line 50
    or-long/2addr p1, v3

    .line 51
    iput-wide p1, p0, Lq8/M6;->i0:J

    .line 52
    .line 53
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 54
    invoke-virtual {p0, v2}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 55
    .line 56
    .line 57
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 58
    .line 59
    .line 60
    return v0

    .line 61
    :catchall_1
    move-exception p1

    .line 62
    :try_start_3
    monitor-exit p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 63
    throw p1

    .line 64
    :cond_1
    const/16 v2, 0xfa

    .line 65
    .line 66
    if-ne v2, p1, :cond_2

    .line 67
    .line 68
    check-cast p2, Ljava/lang/Boolean;

    .line 69
    .line 70
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 71
    .line 72
    .line 73
    move-result p1

    .line 74
    iput-boolean p1, p0, Lq8/L6;->d0:Z

    .line 75
    .line 76
    monitor-enter p0

    .line 77
    :try_start_4
    iget-wide p1, p0, Lq8/M6;->i0:J

    .line 78
    .line 79
    const-wide/16 v3, 0x4

    .line 80
    .line 81
    or-long/2addr p1, v3

    .line 82
    iput-wide p1, p0, Lq8/M6;->i0:J

    .line 83
    .line 84
    monitor-exit p0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 85
    invoke-virtual {p0, v2}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 86
    .line 87
    .line 88
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 89
    .line 90
    .line 91
    return v0

    .line 92
    :catchall_2
    move-exception p1

    .line 93
    :try_start_5
    monitor-exit p0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    .line 94
    throw p1

    .line 95
    :cond_2
    const/16 v2, 0x5f

    .line 96
    .line 97
    if-ne v2, p1, :cond_3

    .line 98
    .line 99
    check-cast p2, Lcom/apple/android/music/common/R0;

    .line 100
    .line 101
    iput-object p2, p0, Lq8/L6;->f0:Lcom/apple/android/music/common/R0;

    .line 102
    .line 103
    monitor-enter p0

    .line 104
    :try_start_6
    iget-wide p1, p0, Lq8/M6;->i0:J

    .line 105
    .line 106
    const-wide/16 v3, 0x8

    .line 107
    .line 108
    or-long/2addr p1, v3

    .line 109
    iput-wide p1, p0, Lq8/M6;->i0:J

    .line 110
    .line 111
    monitor-exit p0
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_3

    .line 112
    invoke-virtual {p0, v2}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 113
    .line 114
    .line 115
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 116
    .line 117
    .line 118
    return v0

    .line 119
    :catchall_3
    move-exception p1

    .line 120
    :try_start_7
    monitor-exit p0
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_3

    .line 121
    throw p1

    .line 122
    :cond_3
    const/16 v2, 0xaf

    .line 123
    .line 124
    if-ne v2, p1, :cond_4

    .line 125
    .line 126
    check-cast p2, Ljava/lang/Integer;

    .line 127
    .line 128
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 129
    .line 130
    .line 131
    move-result p1

    .line 132
    iput p1, p0, Lq8/L6;->g0:I

    .line 133
    .line 134
    monitor-enter p0

    .line 135
    :try_start_8
    iget-wide p1, p0, Lq8/M6;->i0:J

    .line 136
    .line 137
    const-wide/16 v3, 0x10

    .line 138
    .line 139
    or-long/2addr p1, v3

    .line 140
    iput-wide p1, p0, Lq8/M6;->i0:J

    .line 141
    .line 142
    monitor-exit p0
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_4

    .line 143
    invoke-virtual {p0, v2}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 144
    .line 145
    .line 146
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 147
    .line 148
    .line 149
    return v0

    .line 150
    :catchall_4
    move-exception p1

    .line 151
    :try_start_9
    monitor-exit p0
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_4

    .line 152
    throw p1

    .line 153
    :cond_4
    return v1
.end method

.method public final l()V
    .locals 30

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v2, v1, Lq8/M6;->i0:J

    .line 5
    .line 6
    const-wide/16 v4, 0x0

    .line 7
    .line 8
    iput-wide v4, v1, Lq8/M6;->i0:J

    .line 9
    .line 10
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    iget v0, v1, Lq8/L6;->e0:I

    .line 12
    .line 13
    iget-object v9, v1, Lq8/L6;->c0:Lcom/apple/android/music/model/CollectionItemView;

    .line 14
    .line 15
    iget-boolean v6, v1, Lq8/L6;->d0:Z

    .line 16
    .line 17
    iget v7, v1, Lq8/L6;->g0:I

    .line 18
    .line 19
    const-wide/16 v10, 0x92

    .line 20
    .line 21
    and-long v12, v2, v10

    .line 22
    .line 23
    cmp-long v8, v12, v4

    .line 24
    .line 25
    const/16 v12, 0x8

    .line 26
    .line 27
    const/4 v13, 0x1

    .line 28
    const/4 v14, 0x0

    .line 29
    if-eqz v8, :cond_3

    .line 30
    .line 31
    if-ne v0, v7, :cond_0

    .line 32
    .line 33
    move v0, v13

    .line 34
    goto :goto_0

    .line 35
    :cond_0
    move v0, v14

    .line 36
    :goto_0
    if-eqz v8, :cond_2

    .line 37
    .line 38
    if-eqz v0, :cond_1

    .line 39
    .line 40
    const-wide/16 v7, 0x200

    .line 41
    .line 42
    :goto_1
    or-long/2addr v2, v7

    .line 43
    goto :goto_2

    .line 44
    :cond_1
    const-wide/16 v7, 0x100

    .line 45
    .line 46
    goto :goto_1

    .line 47
    :cond_2
    :goto_2
    if-eqz v0, :cond_3

    .line 48
    .line 49
    move v0, v12

    .line 50
    goto :goto_3

    .line 51
    :cond_3
    move v0, v14

    .line 52
    :goto_3
    const-wide/16 v17, 0xa1

    .line 53
    .line 54
    and-long v7, v2, v17

    .line 55
    .line 56
    cmp-long v7, v7, v4

    .line 57
    .line 58
    const-wide/16 v15, 0x81

    .line 59
    .line 60
    if-eqz v7, :cond_a

    .line 61
    .line 62
    and-long v19, v2, v15

    .line 63
    .line 64
    cmp-long v19, v19, v4

    .line 65
    .line 66
    if-eqz v19, :cond_4

    .line 67
    .line 68
    invoke-static {v9}, Lq8/G0;->j(Lcom/apple/android/music/model/CollectionItemView;)Z

    .line 69
    .line 70
    .line 71
    move-result v19

    .line 72
    goto :goto_4

    .line 73
    :cond_4
    move/from16 v19, v14

    .line 74
    .line 75
    :goto_4
    if-eqz v9, :cond_5

    .line 76
    .line 77
    invoke-interface {v9}, Lcom/apple/android/music/model/CollectionItemView;->getTitle()Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object v20

    .line 81
    :goto_5
    move-wide/from16 v21, v4

    .line 82
    .line 83
    goto :goto_6

    .line 84
    :cond_5
    const/16 v20, 0x0

    .line 85
    .line 86
    goto :goto_5

    .line 87
    :goto_6
    iget-object v4, v1, Lq8/L6;->Y:Lcom/apple/android/music/common/views/CustomTextView;

    .line 88
    .line 89
    invoke-virtual {v4}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 90
    .line 91
    .line 92
    move-result-object v4

    .line 93
    const v5, 0x7f14024d

    .line 94
    .line 95
    .line 96
    filled-new-array/range {v20 .. v20}, [Ljava/lang/Object;

    .line 97
    .line 98
    .line 99
    move-result-object v8

    .line 100
    invoke-virtual {v4, v5, v8}, Landroid/content/res/Resources;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 101
    .line 102
    .line 103
    move-result-object v4

    .line 104
    if-nez v20, :cond_6

    .line 105
    .line 106
    move v5, v13

    .line 107
    goto :goto_7

    .line 108
    :cond_6
    move v5, v14

    .line 109
    :goto_7
    if-eqz v7, :cond_8

    .line 110
    .line 111
    if-eqz v5, :cond_7

    .line 112
    .line 113
    const-wide/16 v7, 0x2000

    .line 114
    .line 115
    :goto_8
    or-long/2addr v2, v7

    .line 116
    goto :goto_9

    .line 117
    :cond_7
    const-wide/16 v7, 0x1000

    .line 118
    .line 119
    goto :goto_8

    .line 120
    :cond_8
    :goto_9
    if-eqz v5, :cond_9

    .line 121
    .line 122
    move v5, v12

    .line 123
    goto :goto_a

    .line 124
    :cond_9
    move v5, v14

    .line 125
    goto :goto_a

    .line 126
    :cond_a
    move-wide/from16 v21, v4

    .line 127
    .line 128
    move v5, v14

    .line 129
    move/from16 v19, v5

    .line 130
    .line 131
    const/4 v4, 0x0

    .line 132
    :goto_a
    const-wide/16 v23, 0xc5

    .line 133
    .line 134
    and-long v7, v2, v23

    .line 135
    .line 136
    cmp-long v7, v7, v21

    .line 137
    .line 138
    const-wide/16 v25, 0x4000

    .line 139
    .line 140
    if-eqz v7, :cond_c

    .line 141
    .line 142
    if-eqz v7, :cond_c

    .line 143
    .line 144
    if-eqz v6, :cond_b

    .line 145
    .line 146
    const-wide/32 v7, 0x8000

    .line 147
    .line 148
    .line 149
    or-long/2addr v2, v7

    .line 150
    goto :goto_b

    .line 151
    :cond_b
    or-long v2, v2, v25

    .line 152
    .line 153
    :cond_c
    :goto_b
    and-long v7, v2, v25

    .line 154
    .line 155
    cmp-long v7, v7, v21

    .line 156
    .line 157
    if-eqz v7, :cond_e

    .line 158
    .line 159
    if-eqz v9, :cond_d

    .line 160
    .line 161
    invoke-interface {v9}, Lcom/apple/android/music/model/CollectionItemView;->getSecondarySubTitle()Ljava/lang/String;

    .line 162
    .line 163
    .line 164
    move-result-object v8

    .line 165
    goto :goto_c

    .line 166
    :cond_d
    const/4 v8, 0x0

    .line 167
    :goto_c
    if-nez v8, :cond_e

    .line 168
    .line 169
    move v7, v13

    .line 170
    goto :goto_d

    .line 171
    :cond_e
    move v7, v14

    .line 172
    :goto_d
    and-long v25, v2, v23

    .line 173
    .line 174
    cmp-long v8, v25, v21

    .line 175
    .line 176
    if-eqz v8, :cond_13

    .line 177
    .line 178
    if-eqz v6, :cond_f

    .line 179
    .line 180
    goto :goto_e

    .line 181
    :cond_f
    move v13, v7

    .line 182
    :goto_e
    if-eqz v8, :cond_11

    .line 183
    .line 184
    if-eqz v13, :cond_10

    .line 185
    .line 186
    const-wide/16 v6, 0x800

    .line 187
    .line 188
    :goto_f
    or-long/2addr v2, v6

    .line 189
    goto :goto_10

    .line 190
    :cond_10
    const-wide/16 v6, 0x400

    .line 191
    .line 192
    goto :goto_f

    .line 193
    :cond_11
    :goto_10
    if-eqz v13, :cond_12

    .line 194
    .line 195
    goto :goto_11

    .line 196
    :cond_12
    move v12, v14

    .line 197
    :goto_11
    move v14, v12

    .line 198
    :cond_13
    and-long v6, v2, v10

    .line 199
    .line 200
    cmp-long v6, v6, v21

    .line 201
    .line 202
    if-eqz v6, :cond_14

    .line 203
    .line 204
    iget-object v6, v1, Lq8/L6;->X:Landroid/view/View;

    .line 205
    .line 206
    invoke-virtual {v6, v0}, Landroid/view/View;->setVisibility(I)V

    .line 207
    .line 208
    .line 209
    :cond_14
    and-long v6, v2, v15

    .line 210
    .line 211
    cmp-long v0, v6, v21

    .line 212
    .line 213
    const v6, 0x7f07013a

    .line 214
    .line 215
    .line 216
    if-eqz v0, :cond_15

    .line 217
    .line 218
    iget-object v0, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 219
    .line 220
    check-cast v0, Lq8/w0;

    .line 221
    .line 222
    iget-object v7, v1, Lq8/L6;->X:Landroid/view/View;

    .line 223
    .line 224
    const/4 v13, 0x0

    .line 225
    move v12, v14

    .line 226
    const/4 v14, 0x0

    .line 227
    const/4 v8, 0x0

    .line 228
    const/4 v10, 0x0

    .line 229
    const/4 v11, 0x0

    .line 230
    move v15, v12

    .line 231
    const/4 v12, 0x0

    .line 232
    move/from16 v16, v15

    .line 233
    .line 234
    const/4 v15, 0x0

    .line 235
    move/from16 v20, v16

    .line 236
    .line 237
    const/16 v16, 0x0

    .line 238
    .line 239
    move/from16 v27, v6

    .line 240
    .line 241
    move-object v6, v0

    .line 242
    move/from16 v0, v19

    .line 243
    .line 244
    move-wide/from16 v28, v2

    .line 245
    .line 246
    move/from16 v3, v27

    .line 247
    .line 248
    move/from16 v2, v20

    .line 249
    .line 250
    move-wide/from16 v19, v28

    .line 251
    .line 252
    invoke-static/range {v6 .. v16}, Lq8/G0;->m(Lq8/w0;Landroid/view/View;Ljava/lang/String;Lcom/apple/android/music/model/CollectionItemView;Lj7/a;Lcom/apple/android/music/i0;[Ljava/lang/String;Ljava/lang/Integer;Lq8/G0$c;FLcom/apple/android/music/model/ArtworkVariantType;)V

    .line 253
    .line 254
    .line 255
    iget-object v6, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 256
    .line 257
    invoke-interface {v6}, Landroidx/databinding/f;->p()Lq8/W2;

    .line 258
    .line 259
    .line 260
    move-result-object v6

    .line 261
    iget-object v7, v1, Lq8/L6;->Y:Lcom/apple/android/music/common/views/CustomTextView;

    .line 262
    .line 263
    invoke-virtual {v6, v7, v9, v0}, Lq8/W2;->G(Landroid/widget/TextView;Lcom/apple/android/music/model/CollectionItemView;Z)V

    .line 264
    .line 265
    .line 266
    iget-object v6, v1, Lq8/L6;->Y:Lcom/apple/android/music/common/views/CustomTextView;

    .line 267
    .line 268
    iget-object v7, v1, Lq8/M6;->h0:LU8/b;

    .line 269
    .line 270
    invoke-static {v6, v7, v0}, LI2/f;->b(Landroid/view/View;LU8/b;Z)V

    .line 271
    .line 272
    .line 273
    iget-object v0, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 274
    .line 275
    invoke-interface {v0}, Landroidx/databinding/f;->p()Lq8/W2;

    .line 276
    .line 277
    .line 278
    move-result-object v0

    .line 279
    iget-object v6, v1, Lq8/L6;->Z:Lcom/apple/android/music/common/views/CustomTextView;

    .line 280
    .line 281
    invoke-virtual {v0, v6, v9}, Lq8/W2;->L(Landroid/widget/TextView;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 282
    .line 283
    .line 284
    iget-object v0, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 285
    .line 286
    invoke-interface {v0}, Landroidx/databinding/f;->p()Lq8/W2;

    .line 287
    .line 288
    .line 289
    move-result-object v6

    .line 290
    iget-object v7, v1, Lq8/L6;->a0:Landroid/widget/RelativeLayout;

    .line 291
    .line 292
    invoke-virtual {v7}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 293
    .line 294
    .line 295
    move-result-object v0

    .line 296
    invoke-virtual {v0, v3}, Landroid/content/res/Resources;->getDimension(I)F

    .line 297
    .line 298
    .line 299
    move-result v8

    .line 300
    move-object v10, v9

    .line 301
    const/4 v9, 0x0

    .line 302
    const/4 v11, 0x0

    .line 303
    invoke-interface/range {v6 .. v11}, Lq8/w0;->u(Landroid/view/View;FFLcom/apple/android/music/model/CollectionItemView;I)V

    .line 304
    .line 305
    .line 306
    goto :goto_12

    .line 307
    :cond_15
    move-wide/from16 v19, v2

    .line 308
    .line 309
    move v3, v6

    .line 310
    move v2, v14

    .line 311
    :goto_12
    and-long v6, v19, v17

    .line 312
    .line 313
    cmp-long v0, v6, v21

    .line 314
    .line 315
    if-eqz v0, :cond_17

    .line 316
    .line 317
    sget v0, Landroidx/databinding/ViewDataBinding;->L:I

    .line 318
    .line 319
    const/4 v6, 0x4

    .line 320
    if-lt v0, v6, :cond_16

    .line 321
    .line 322
    iget-object v0, v1, Lq8/L6;->Y:Lcom/apple/android/music/common/views/CustomTextView;

    .line 323
    .line 324
    invoke-virtual {v0, v4}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 325
    .line 326
    .line 327
    :cond_16
    iget-object v0, v1, Lq8/L6;->a0:Landroid/widget/RelativeLayout;

    .line 328
    .line 329
    invoke-virtual {v0, v5}, Landroid/view/View;->setVisibility(I)V

    .line 330
    .line 331
    .line 332
    iget-object v0, v1, Lq8/L6;->b0:Landroid/widget/LinearLayout;

    .line 333
    .line 334
    invoke-virtual {v0, v5}, Landroid/view/View;->setVisibility(I)V

    .line 335
    .line 336
    .line 337
    :cond_17
    and-long v4, v19, v23

    .line 338
    .line 339
    cmp-long v0, v4, v21

    .line 340
    .line 341
    if-eqz v0, :cond_18

    .line 342
    .line 343
    iget-object v0, v1, Lq8/L6;->Z:Lcom/apple/android/music/common/views/CustomTextView;

    .line 344
    .line 345
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 346
    .line 347
    .line 348
    :cond_18
    const-wide/16 v4, 0x80

    .line 349
    .line 350
    and-long v4, v19, v4

    .line 351
    .line 352
    cmp-long v0, v4, v21

    .line 353
    .line 354
    if-eqz v0, :cond_19

    .line 355
    .line 356
    iget-object v0, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 357
    .line 358
    invoke-interface {v0}, Landroidx/databinding/f;->p()Lq8/W2;

    .line 359
    .line 360
    .line 361
    move-result-object v4

    .line 362
    iget-object v5, v1, Lq8/L6;->b0:Landroid/widget/LinearLayout;

    .line 363
    .line 364
    invoke-virtual {v5}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 365
    .line 366
    .line 367
    move-result-object v0

    .line 368
    invoke-virtual {v0, v3}, Landroid/content/res/Resources;->getDimension(I)F

    .line 369
    .line 370
    .line 371
    move-result v7

    .line 372
    const/4 v9, 0x0

    .line 373
    const/4 v6, 0x0

    .line 374
    const/4 v8, 0x0

    .line 375
    invoke-interface/range {v4 .. v9}, Lq8/w0;->u(Landroid/view/View;FFLcom/apple/android/music/model/CollectionItemView;I)V

    .line 376
    .line 377
    .line 378
    :cond_19
    return-void

    .line 379
    :catchall_0
    move-exception v0

    .line 380
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 381
    throw v0
.end method

.method public final v()Z
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-wide v0, p0, Lq8/M6;->i0:J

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
    const-wide/16 v0, 0x80

    .line 3
    .line 4
    :try_start_0
    iput-wide v0, p0, Lq8/M6;->i0:J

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
