.class public final Lq8/m2;
.super Lq8/l2;
.source "MusicApp"

# interfaces
.implements LU8/b$a;


# instance fields
.field public final d0:LU8/b;

.field public final e0:LU8/b;

.field public final f0:LU8/b;

.field public g0:J


# direct methods
.method public constructor <init>(Landroidx/databinding/f;Landroid/view/View;)V
    .locals 11

    .line 1
    const/4 v0, 0x4

    .line 2
    const/4 v1, 0x0

    .line 3
    invoke-static {p1, p2, v0, v1, v1}, Landroidx/databinding/ViewDataBinding;->C(Landroidx/databinding/f;Landroid/view/View;ILandroidx/databinding/ViewDataBinding$f;Landroid/util/SparseIntArray;)[Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const/4 v2, 0x2

    .line 8
    aget-object v3, v0, v2

    .line 9
    .line 10
    move-object v7, v3

    .line 11
    check-cast v7, Lcom/apple/android/music/common/views/CustomTextButton;

    .line 12
    .line 13
    const/4 v3, 0x1

    .line 14
    aget-object v4, v0, v3

    .line 15
    .line 16
    move-object v8, v4

    .line 17
    check-cast v8, Lcom/apple/android/music/common/views/CustomTextToggleButton;

    .line 18
    .line 19
    const/4 v10, 0x3

    .line 20
    aget-object v4, v0, v10

    .line 21
    .line 22
    move-object v9, v4

    .line 23
    check-cast v9, Lcom/apple/android/music/common/views/CustomTextButton;

    .line 24
    .line 25
    move-object v4, p0

    .line 26
    move-object v5, p1

    .line 27
    move-object v6, p2

    .line 28
    invoke-direct/range {v4 .. v9}, Lq8/l2;-><init>(Landroidx/databinding/f;Landroid/view/View;Lcom/apple/android/music/common/views/CustomTextButton;Lcom/apple/android/music/common/views/CustomTextToggleButton;Lcom/apple/android/music/common/views/CustomTextButton;)V

    .line 29
    .line 30
    .line 31
    const-wide/16 p0, -0x1

    .line 32
    .line 33
    iput-wide p0, v4, Lq8/m2;->g0:J

    .line 34
    .line 35
    iget-object p0, v4, Lq8/l2;->X:Landroid/view/View;

    .line 36
    .line 37
    check-cast p0, Lcom/apple/android/music/common/views/CustomTextButton;

    .line 38
    .line 39
    invoke-virtual {p0, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 40
    .line 41
    .line 42
    iget-object p0, v4, Lq8/l2;->b0:Landroid/view/View;

    .line 43
    .line 44
    check-cast p0, Lcom/apple/android/music/common/views/CustomTextToggleButton;

    .line 45
    .line 46
    invoke-virtual {p0, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 47
    .line 48
    .line 49
    const/4 p0, 0x0

    .line 50
    aget-object p0, v0, p0

    .line 51
    .line 52
    check-cast p0, Landroid/widget/LinearLayout;

    .line 53
    .line 54
    invoke-virtual {p0, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 55
    .line 56
    .line 57
    iget-object p0, v4, Lq8/l2;->a0:Landroid/view/View;

    .line 58
    .line 59
    check-cast p0, Lcom/apple/android/music/common/views/CustomTextButton;

    .line 60
    .line 61
    invoke-virtual {p0, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 62
    .line 63
    .line 64
    const p0, 0x7f0a02dc

    .line 65
    .line 66
    .line 67
    invoke-virtual {v6, p0, v4}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 68
    .line 69
    .line 70
    new-instance p0, LU8/b;

    .line 71
    .line 72
    invoke-direct {p0, v4, v10}, LU8/b;-><init>(LU8/b$a;I)V

    .line 73
    .line 74
    .line 75
    iput-object p0, v4, Lq8/m2;->d0:LU8/b;

    .line 76
    .line 77
    new-instance p0, LU8/b;

    .line 78
    .line 79
    invoke-direct {p0, v4, v3}, LU8/b;-><init>(LU8/b$a;I)V

    .line 80
    .line 81
    .line 82
    iput-object p0, v4, Lq8/m2;->e0:LU8/b;

    .line 83
    .line 84
    new-instance p0, LU8/b;

    .line 85
    .line 86
    invoke-direct {p0, v4, v2}, LU8/b;-><init>(LU8/b$a;I)V

    .line 87
    .line 88
    .line 89
    iput-object p0, v4, Lq8/m2;->f0:LU8/b;

    .line 90
    .line 91
    invoke-virtual {v4}, Lq8/m2;->x()V

    .line 92
    .line 93
    .line 94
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
    check-cast p3, Lcom/apple/android/music/model/ConnectPost;

    .line 5
    .line 6
    if-nez p2, :cond_1

    .line 7
    .line 8
    monitor-enter p0

    .line 9
    :try_start_0
    iget-wide p1, p0, Lq8/m2;->g0:J

    .line 10
    .line 11
    const-wide/16 v0, 0x1

    .line 12
    .line 13
    or-long/2addr p1, v0

    .line 14
    iput-wide p1, p0, Lq8/m2;->g0:J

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

.method public final a(Landroid/view/View;I)V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    if-eq p2, v0, :cond_2

    .line 3
    .line 4
    const/4 v0, 0x2

    .line 5
    if-eq p2, v0, :cond_1

    .line 6
    .line 7
    const/4 v0, 0x3

    .line 8
    if-eq p2, v0, :cond_0

    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    iget-object p2, p0, Lq8/l2;->Y:Lcom/apple/android/music/common/R0;

    .line 12
    .line 13
    iget v0, p0, Lq8/l2;->Z:I

    .line 14
    .line 15
    iget-object p0, p0, Lq8/l2;->c0:Lcom/apple/android/music/model/CollectionItemView;

    .line 16
    .line 17
    check-cast p0, Lcom/apple/android/music/model/ConnectPost;

    .line 18
    .line 19
    if-eqz p2, :cond_3

    .line 20
    .line 21
    invoke-interface {p2, v0, p1, p0}, Lcom/apple/android/music/common/R0;->z(ILandroid/view/View;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 22
    .line 23
    .line 24
    return-void

    .line 25
    :cond_1
    iget-object p2, p0, Lq8/l2;->Y:Lcom/apple/android/music/common/R0;

    .line 26
    .line 27
    iget v0, p0, Lq8/l2;->Z:I

    .line 28
    .line 29
    iget-object p0, p0, Lq8/l2;->c0:Lcom/apple/android/music/model/CollectionItemView;

    .line 30
    .line 31
    check-cast p0, Lcom/apple/android/music/model/ConnectPost;

    .line 32
    .line 33
    if-eqz p2, :cond_3

    .line 34
    .line 35
    invoke-interface {p2, v0, p1, p0}, Lcom/apple/android/music/common/R0;->z(ILandroid/view/View;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 36
    .line 37
    .line 38
    return-void

    .line 39
    :cond_2
    iget-object p2, p0, Lq8/l2;->Y:Lcom/apple/android/music/common/R0;

    .line 40
    .line 41
    iget v0, p0, Lq8/l2;->Z:I

    .line 42
    .line 43
    iget-object p0, p0, Lq8/l2;->c0:Lcom/apple/android/music/model/CollectionItemView;

    .line 44
    .line 45
    check-cast p0, Lcom/apple/android/music/model/ConnectPost;

    .line 46
    .line 47
    if-eqz p2, :cond_3

    .line 48
    .line 49
    invoke-interface {p2, v0, p1, p0}, Lcom/apple/android/music/common/R0;->z(ILandroid/view/View;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 50
    .line 51
    .line 52
    :cond_3
    :goto_0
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
    iput p1, p0, Lq8/l2;->Z:I

    .line 13
    .line 14
    monitor-enter p0

    .line 15
    :try_start_0
    iget-wide p1, p0, Lq8/m2;->g0:J

    .line 16
    .line 17
    const-wide/16 v2, 0x2

    .line 18
    .line 19
    or-long/2addr p1, v2

    .line 20
    iput-wide p1, p0, Lq8/m2;->g0:J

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
    check-cast p2, Lcom/apple/android/music/model/ConnectPost;

    .line 39
    .line 40
    invoke-virtual {p0, v1, p2}, Landroidx/databinding/ViewDataBinding;->n0(ILandroidx/databinding/h;)V

    .line 41
    .line 42
    .line 43
    iput-object p2, p0, Lq8/l2;->c0:Lcom/apple/android/music/model/CollectionItemView;

    .line 44
    .line 45
    monitor-enter p0

    .line 46
    :try_start_2
    iget-wide p1, p0, Lq8/m2;->g0:J

    .line 47
    .line 48
    const-wide/16 v3, 0x1

    .line 49
    .line 50
    or-long/2addr p1, v3

    .line 51
    iput-wide p1, p0, Lq8/m2;->g0:J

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
    const/16 v2, 0x5f

    .line 65
    .line 66
    if-ne v2, p1, :cond_2

    .line 67
    .line 68
    check-cast p2, Lcom/apple/android/music/common/R0;

    .line 69
    .line 70
    iput-object p2, p0, Lq8/l2;->Y:Lcom/apple/android/music/common/R0;

    .line 71
    .line 72
    monitor-enter p0

    .line 73
    :try_start_4
    iget-wide p1, p0, Lq8/m2;->g0:J

    .line 74
    .line 75
    const-wide/16 v3, 0x4

    .line 76
    .line 77
    or-long/2addr p1, v3

    .line 78
    iput-wide p1, p0, Lq8/m2;->g0:J

    .line 79
    .line 80
    monitor-exit p0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 81
    invoke-virtual {p0, v2}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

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
    return v1
.end method

.method public final l()V
    .locals 13

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-wide v0, p0, Lq8/m2;->g0:J

    .line 3
    .line 4
    const-wide/16 v2, 0x0

    .line 5
    .line 6
    iput-wide v2, p0, Lq8/m2;->g0:J

    .line 7
    .line 8
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 9
    iget-object v4, p0, Lq8/l2;->c0:Lcom/apple/android/music/model/CollectionItemView;

    .line 10
    .line 11
    check-cast v4, Lcom/apple/android/music/model/ConnectPost;

    .line 12
    .line 13
    const-wide/16 v5, 0x8

    .line 14
    .line 15
    and-long v7, v0, v5

    .line 16
    .line 17
    cmp-long v7, v7, v2

    .line 18
    .line 19
    const/4 v8, 0x0

    .line 20
    if-eqz v7, :cond_3

    .line 21
    .line 22
    sget v9, Lq8/s2;->b:I

    .line 23
    .line 24
    invoke-static {}, LH/a;->b()Lcom/apple/android/music/storeapi/model/BagConfig;

    .line 25
    .line 26
    .line 27
    move-result-object v9

    .line 28
    if-eqz v9, :cond_0

    .line 29
    .line 30
    invoke-virtual {v9}, Lcom/apple/android/music/storeapi/model/BagConfig;->getHasConnectRestrictions()Z

    .line 31
    .line 32
    .line 33
    move-result v9

    .line 34
    goto :goto_0

    .line 35
    :cond_0
    move v9, v8

    .line 36
    :goto_0
    if-eqz v7, :cond_2

    .line 37
    .line 38
    if-eqz v9, :cond_1

    .line 39
    .line 40
    const-wide/16 v10, 0x20

    .line 41
    .line 42
    :goto_1
    or-long/2addr v0, v10

    .line 43
    goto :goto_2

    .line 44
    :cond_1
    const-wide/16 v10, 0x10

    .line 45
    .line 46
    goto :goto_1

    .line 47
    :cond_2
    :goto_2
    if-eqz v9, :cond_3

    .line 48
    .line 49
    const/16 v7, 0x8

    .line 50
    .line 51
    goto :goto_3

    .line 52
    :cond_3
    move v7, v8

    .line 53
    :goto_3
    const-wide/16 v9, 0x9

    .line 54
    .line 55
    and-long v11, v0, v9

    .line 56
    .line 57
    cmp-long v11, v11, v2

    .line 58
    .line 59
    if-eqz v11, :cond_7

    .line 60
    .line 61
    if-eqz v4, :cond_4

    .line 62
    .line 63
    invoke-virtual {v4}, Lcom/apple/android/music/model/BaseCollectionItemView;->getLikeState()I

    .line 64
    .line 65
    .line 66
    move-result v4

    .line 67
    goto :goto_4

    .line 68
    :cond_4
    move v4, v8

    .line 69
    :goto_4
    const/4 v12, 0x2

    .line 70
    if-ne v4, v12, :cond_5

    .line 71
    .line 72
    const/4 v8, 0x1

    .line 73
    :cond_5
    if-eqz v11, :cond_7

    .line 74
    .line 75
    if-eqz v8, :cond_6

    .line 76
    .line 77
    const-wide/16 v11, 0x80

    .line 78
    .line 79
    :goto_5
    or-long/2addr v0, v11

    .line 80
    goto :goto_6

    .line 81
    :cond_6
    const-wide/16 v11, 0x40

    .line 82
    .line 83
    goto :goto_5

    .line 84
    :cond_7
    :goto_6
    and-long v4, v0, v5

    .line 85
    .line 86
    cmp-long v4, v4, v2

    .line 87
    .line 88
    if-eqz v4, :cond_8

    .line 89
    .line 90
    iget-object v4, p0, Lq8/l2;->X:Landroid/view/View;

    .line 91
    .line 92
    check-cast v4, Lcom/apple/android/music/common/views/CustomTextButton;

    .line 93
    .line 94
    iget-object v5, p0, Lq8/m2;->f0:LU8/b;

    .line 95
    .line 96
    invoke-virtual {v4, v5}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 97
    .line 98
    .line 99
    iget-object v4, p0, Lq8/l2;->X:Landroid/view/View;

    .line 100
    .line 101
    check-cast v4, Lcom/apple/android/music/common/views/CustomTextButton;

    .line 102
    .line 103
    const-string v5, "comment"

    .line 104
    .line 105
    invoke-virtual {v4, v5}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 106
    .line 107
    .line 108
    iget-object v4, p0, Lq8/l2;->X:Landroid/view/View;

    .line 109
    .line 110
    check-cast v4, Lcom/apple/android/music/common/views/CustomTextButton;

    .line 111
    .line 112
    invoke-virtual {v4, v7}, Landroid/view/View;->setVisibility(I)V

    .line 113
    .line 114
    .line 115
    iget-object v4, p0, Lq8/l2;->b0:Landroid/view/View;

    .line 116
    .line 117
    check-cast v4, Lcom/apple/android/music/common/views/CustomTextToggleButton;

    .line 118
    .line 119
    iget-object v5, p0, Lq8/m2;->e0:LU8/b;

    .line 120
    .line 121
    invoke-virtual {v4, v5}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 122
    .line 123
    .line 124
    iget-object v4, p0, Lq8/l2;->b0:Landroid/view/View;

    .line 125
    .line 126
    check-cast v4, Lcom/apple/android/music/common/views/CustomTextToggleButton;

    .line 127
    .line 128
    const-string v5, "like"

    .line 129
    .line 130
    invoke-virtual {v4, v5}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 131
    .line 132
    .line 133
    iget-object v4, p0, Lq8/l2;->a0:Landroid/view/View;

    .line 134
    .line 135
    check-cast v4, Lcom/apple/android/music/common/views/CustomTextButton;

    .line 136
    .line 137
    iget-object v5, p0, Lq8/m2;->d0:LU8/b;

    .line 138
    .line 139
    invoke-virtual {v4, v5}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 140
    .line 141
    .line 142
    iget-object v4, p0, Lq8/l2;->a0:Landroid/view/View;

    .line 143
    .line 144
    check-cast v4, Lcom/apple/android/music/common/views/CustomTextButton;

    .line 145
    .line 146
    const-string v5, "share"

    .line 147
    .line 148
    invoke-virtual {v4, v5}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 149
    .line 150
    .line 151
    :cond_8
    and-long/2addr v0, v9

    .line 152
    cmp-long v0, v0, v2

    .line 153
    .line 154
    if-eqz v0, :cond_9

    .line 155
    .line 156
    iget-object p0, p0, Lq8/l2;->b0:Landroid/view/View;

    .line 157
    .line 158
    check-cast p0, Lcom/apple/android/music/common/views/CustomTextToggleButton;

    .line 159
    .line 160
    invoke-static {p0, v8}, LI2/a;->a(Landroid/widget/CompoundButton;Z)V

    .line 161
    .line 162
    .line 163
    :cond_9
    return-void

    .line 164
    :catchall_0
    move-exception v0

    .line 165
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 166
    throw v0
.end method

.method public final v()Z
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-wide v0, p0, Lq8/m2;->g0:J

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
    iput-wide v0, p0, Lq8/m2;->g0:J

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
