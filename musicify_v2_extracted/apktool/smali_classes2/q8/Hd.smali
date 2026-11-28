.class public final Lq8/Hd;
.super Lq8/F7;
.source "MusicApp"

# interfaces
.implements LU8/c$a;
.implements LU8/b$a;


# instance fields
.field public final g0:LU8/c;

.field public final h0:LU8/b;

.field public final i0:LU8/b;

.field public j0:J


# direct methods
.method public constructor <init>(Landroidx/databinding/f;Landroid/view/View;)V
    .locals 12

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
    const/4 v3, 0x2

    .line 14
    aget-object v4, v0, v3

    .line 15
    .line 16
    move-object v8, v4

    .line 17
    check-cast v8, Landroid/widget/ImageView;

    .line 18
    .line 19
    const/4 v11, 0x3

    .line 20
    aget-object v4, v0, v11

    .line 21
    .line 22
    move-object v9, v4

    .line 23
    check-cast v9, Lcom/apple/android/music/common/views/CustomTextView;

    .line 24
    .line 25
    const/4 v4, 0x0

    .line 26
    aget-object v0, v0, v4

    .line 27
    .line 28
    move-object v10, v0

    .line 29
    check-cast v10, Landroid/widget/FrameLayout;

    .line 30
    .line 31
    move-object v4, p0

    .line 32
    move-object v5, p1

    .line 33
    move-object v6, p2

    .line 34
    invoke-direct/range {v4 .. v10}, Lq8/F7;-><init>(Landroidx/databinding/f;Landroid/view/View;Landroid/view/View;Landroid/widget/ImageView;Lcom/apple/android/music/common/views/CustomTextView;Landroid/widget/FrameLayout;)V

    .line 35
    .line 36
    .line 37
    const-wide/16 p0, -0x1

    .line 38
    .line 39
    iput-wide p0, v4, Lq8/Hd;->j0:J

    .line 40
    .line 41
    const-class p0, Lq8/w0;

    .line 42
    .line 43
    invoke-virtual {v4, p0}, Landroidx/databinding/ViewDataBinding;->k(Ljava/lang/Class;)V

    .line 44
    .line 45
    .line 46
    iget-object p0, v4, Lq8/F7;->X:Landroid/view/View;

    .line 47
    .line 48
    invoke-virtual {p0, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 49
    .line 50
    .line 51
    iget-object p0, v4, Lq8/F7;->Y:Landroid/widget/ImageView;

    .line 52
    .line 53
    invoke-virtual {p0, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 54
    .line 55
    .line 56
    iget-object p0, v4, Lq8/F7;->e0:Landroid/view/View;

    .line 57
    .line 58
    check-cast p0, Lcom/apple/android/music/common/views/CustomTextView;

    .line 59
    .line 60
    invoke-virtual {p0, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 61
    .line 62
    .line 63
    iget-object p0, v4, Lq8/F7;->f0:Landroid/view/View;

    .line 64
    .line 65
    check-cast p0, Landroid/widget/FrameLayout;

    .line 66
    .line 67
    invoke-virtual {p0, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 68
    .line 69
    .line 70
    const p0, 0x7f0a02dc

    .line 71
    .line 72
    .line 73
    invoke-virtual {v6, p0, v4}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 74
    .line 75
    .line 76
    new-instance p0, LU8/c;

    .line 77
    .line 78
    invoke-direct {p0, v4, v11}, LU8/c;-><init>(LU8/c$a;I)V

    .line 79
    .line 80
    .line 81
    iput-object p0, v4, Lq8/Hd;->g0:LU8/c;

    .line 82
    .line 83
    new-instance p0, LU8/b;

    .line 84
    .line 85
    invoke-direct {p0, v4, v2}, LU8/b;-><init>(LU8/b$a;I)V

    .line 86
    .line 87
    .line 88
    iput-object p0, v4, Lq8/Hd;->h0:LU8/b;

    .line 89
    .line 90
    new-instance p0, LU8/b;

    .line 91
    .line 92
    invoke-direct {p0, v4, v3}, LU8/b;-><init>(LU8/b$a;I)V

    .line 93
    .line 94
    .line 95
    iput-object p0, v4, Lq8/Hd;->i0:LU8/b;

    .line 96
    .line 97
    invoke-virtual {v4}, Lq8/Hd;->x()V

    .line 98
    .line 99
    .line 100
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
    iget-wide p2, p0, Lq8/Hd;->j0:J

    .line 11
    .line 12
    const-wide/16 v0, 0x1

    .line 13
    .line 14
    or-long/2addr p2, v0

    .line 15
    iput-wide p2, p0, Lq8/Hd;->j0:J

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
    iget-wide p2, p0, Lq8/Hd;->j0:J

    .line 28
    .line 29
    const-wide/16 v0, 0x20

    .line 30
    .line 31
    or-long/2addr p2, v0

    .line 32
    iput-wide p2, p0, Lq8/Hd;->j0:J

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

.method public final a(Landroid/view/View;I)V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    if-eq p2, v0, :cond_1

    .line 3
    .line 4
    const/4 v0, 0x2

    .line 5
    if-eq p2, v0, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    iget-object p2, p0, Lq8/F7;->a0:Lcom/apple/android/music/common/R0;

    .line 9
    .line 10
    iget v0, p0, Lq8/F7;->b0:I

    .line 11
    .line 12
    iget-object p0, p0, Lq8/F7;->Z:Lcom/apple/android/music/model/CollectionItemView;

    .line 13
    .line 14
    if-eqz p2, :cond_2

    .line 15
    .line 16
    invoke-interface {p2, v0, p1, p0}, Lcom/apple/android/music/common/R0;->z(ILandroid/view/View;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 17
    .line 18
    .line 19
    return-void

    .line 20
    :cond_1
    iget-object p2, p0, Lq8/F7;->a0:Lcom/apple/android/music/common/R0;

    .line 21
    .line 22
    iget v0, p0, Lq8/F7;->b0:I

    .line 23
    .line 24
    iget-object p0, p0, Lq8/F7;->Z:Lcom/apple/android/music/model/CollectionItemView;

    .line 25
    .line 26
    if-eqz p2, :cond_2

    .line 27
    .line 28
    invoke-interface {p2, v0, p1, p0}, Lcom/apple/android/music/common/R0;->z(ILandroid/view/View;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 29
    .line 30
    .line 31
    :cond_2
    :goto_0
    return-void
.end method

.method public final c(Landroid/view/View;)Z
    .locals 2

    .line 1
    iget-object v0, p0, Lq8/F7;->a0:Lcom/apple/android/music/common/R0;

    .line 2
    .line 3
    iget v1, p0, Lq8/F7;->b0:I

    .line 4
    .line 5
    iget-object p0, p0, Lq8/F7;->Z:Lcom/apple/android/music/model/CollectionItemView;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-interface {v0, v1, p1, p0}, Lcom/apple/android/music/common/R0;->s(ILandroid/view/View;Lcom/apple/android/music/model/CollectionItemView;)Z

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    return p0

    .line 14
    :cond_0
    const/4 p0, 0x0

    .line 15
    return p0
.end method

.method public final j0(ILjava/lang/Object;)Z
    .locals 5

    .line 1
    const/4 v0, 0x1

    .line 2
    const/16 v1, 0xdb

    .line 3
    .line 4
    if-ne v1, p1, :cond_0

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
    iput-boolean p1, p0, Lq8/F7;->c0:Z

    .line 13
    .line 14
    monitor-enter p0

    .line 15
    :try_start_0
    iget-wide p1, p0, Lq8/Hd;->j0:J

    .line 16
    .line 17
    const-wide/16 v2, 0x2

    .line 18
    .line 19
    or-long/2addr p1, v2

    .line 20
    iput-wide p1, p0, Lq8/Hd;->j0:J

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
    const/16 v1, 0x150

    .line 34
    .line 35
    if-ne v1, p1, :cond_1

    .line 36
    .line 37
    check-cast p2, Ljava/lang/Integer;

    .line 38
    .line 39
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 40
    .line 41
    .line 42
    move-result p1

    .line 43
    iput p1, p0, Lq8/F7;->b0:I

    .line 44
    .line 45
    monitor-enter p0

    .line 46
    :try_start_2
    iget-wide p1, p0, Lq8/Hd;->j0:J

    .line 47
    .line 48
    const-wide/16 v2, 0x4

    .line 49
    .line 50
    or-long/2addr p1, v2

    .line 51
    iput-wide p1, p0, Lq8/Hd;->j0:J

    .line 52
    .line 53
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 54
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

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
    const/16 v1, 0x5f

    .line 65
    .line 66
    if-ne v1, p1, :cond_2

    .line 67
    .line 68
    check-cast p2, Lcom/apple/android/music/common/R0;

    .line 69
    .line 70
    iput-object p2, p0, Lq8/F7;->a0:Lcom/apple/android/music/common/R0;

    .line 71
    .line 72
    monitor-enter p0

    .line 73
    :try_start_4
    iget-wide p1, p0, Lq8/Hd;->j0:J

    .line 74
    .line 75
    const-wide/16 v2, 0x8

    .line 76
    .line 77
    or-long/2addr p1, v2

    .line 78
    iput-wide p1, p0, Lq8/Hd;->j0:J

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
    const/4 v1, 0x0

    .line 92
    const/16 v2, 0x5c

    .line 93
    .line 94
    if-ne v2, p1, :cond_3

    .line 95
    .line 96
    check-cast p2, Lcom/apple/android/music/model/CollectionItemView;

    .line 97
    .line 98
    invoke-virtual {p0, v1, p2}, Landroidx/databinding/ViewDataBinding;->n0(ILandroidx/databinding/h;)V

    .line 99
    .line 100
    .line 101
    iput-object p2, p0, Lq8/F7;->Z:Lcom/apple/android/music/model/CollectionItemView;

    .line 102
    .line 103
    monitor-enter p0

    .line 104
    :try_start_6
    iget-wide p1, p0, Lq8/Hd;->j0:J

    .line 105
    .line 106
    const-wide/16 v3, 0x1

    .line 107
    .line 108
    or-long/2addr p1, v3

    .line 109
    iput-wide p1, p0, Lq8/Hd;->j0:J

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
    iput p1, p0, Lq8/F7;->d0:I

    .line 133
    .line 134
    monitor-enter p0

    .line 135
    :try_start_8
    iget-wide p1, p0, Lq8/Hd;->j0:J

    .line 136
    .line 137
    const-wide/16 v3, 0x10

    .line 138
    .line 139
    or-long/2addr p1, v3

    .line 140
    iput-wide p1, p0, Lq8/Hd;->j0:J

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
    .locals 24

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v2, v1, Lq8/Hd;->j0:J

    .line 5
    .line 6
    const-wide/16 v4, 0x0

    .line 7
    .line 8
    iput-wide v4, v1, Lq8/Hd;->j0:J

    .line 9
    .line 10
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    iget-boolean v0, v1, Lq8/F7;->c0:Z

    .line 12
    .line 13
    iget v6, v1, Lq8/F7;->b0:I

    .line 14
    .line 15
    iget-object v7, v1, Lq8/F7;->Z:Lcom/apple/android/music/model/CollectionItemView;

    .line 16
    .line 17
    iget v8, v1, Lq8/F7;->d0:I

    .line 18
    .line 19
    const-wide/16 v9, 0x42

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
    if-eqz v11, :cond_3

    .line 29
    .line 30
    if-eqz v11, :cond_1

    .line 31
    .line 32
    if-eqz v0, :cond_0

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
    if-eqz v0, :cond_2

    .line 42
    .line 43
    goto :goto_2

    .line 44
    :cond_2
    move v0, v12

    .line 45
    goto :goto_3

    .line 46
    :cond_3
    :goto_2
    move v0, v13

    .line 47
    :goto_3
    const-wide/16 v14, 0x54

    .line 48
    .line 49
    and-long v16, v2, v14

    .line 50
    .line 51
    cmp-long v11, v16, v4

    .line 52
    .line 53
    if-eqz v11, :cond_7

    .line 54
    .line 55
    if-ne v6, v8, :cond_4

    .line 56
    .line 57
    const/4 v6, 0x1

    .line 58
    goto :goto_4

    .line 59
    :cond_4
    move v6, v13

    .line 60
    :goto_4
    if-eqz v11, :cond_6

    .line 61
    .line 62
    if-eqz v6, :cond_5

    .line 63
    .line 64
    const-wide/16 v16, 0x100

    .line 65
    .line 66
    :goto_5
    or-long v2, v2, v16

    .line 67
    .line 68
    goto :goto_6

    .line 69
    :cond_5
    const-wide/16 v16, 0x80

    .line 70
    .line 71
    goto :goto_5

    .line 72
    :cond_6
    :goto_6
    if-eqz v6, :cond_7

    .line 73
    .line 74
    goto :goto_7

    .line 75
    :cond_7
    move v12, v13

    .line 76
    :goto_7
    const-wide/16 v16, 0x61

    .line 77
    .line 78
    and-long v16, v2, v16

    .line 79
    .line 80
    cmp-long v6, v16, v4

    .line 81
    .line 82
    const-wide/16 v16, 0x41

    .line 83
    .line 84
    const/4 v8, 0x0

    .line 85
    if-eqz v6, :cond_9

    .line 86
    .line 87
    if-eqz v7, :cond_8

    .line 88
    .line 89
    invoke-interface {v7}, Lcom/apple/android/music/model/CollectionItemView;->getTitle()Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    move-result-object v8

    .line 93
    :cond_8
    and-long v18, v2, v16

    .line 94
    .line 95
    cmp-long v7, v18, v4

    .line 96
    .line 97
    if-eqz v7, :cond_9

    .line 98
    .line 99
    iget-object v7, v1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 100
    .line 101
    invoke-virtual {v7}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 102
    .line 103
    .line 104
    move-result-object v7

    .line 105
    sget v11, Lq8/I8;->b:I

    .line 106
    .line 107
    const v11, 0x7f06010f

    .line 108
    .line 109
    .line 110
    invoke-virtual {v7, v11}, Landroid/content/Context;->getColor(I)I

    .line 111
    .line 112
    .line 113
    move-result v13

    .line 114
    :cond_9
    and-long/2addr v14, v2

    .line 115
    cmp-long v7, v14, v4

    .line 116
    .line 117
    if-eqz v7, :cond_a

    .line 118
    .line 119
    iget-object v7, v1, Lq8/F7;->X:Landroid/view/View;

    .line 120
    .line 121
    invoke-virtual {v7, v12}, Landroid/view/View;->setVisibility(I)V

    .line 122
    .line 123
    .line 124
    :cond_a
    const-wide/16 v11, 0x40

    .line 125
    .line 126
    and-long/2addr v11, v2

    .line 127
    cmp-long v7, v11, v4

    .line 128
    .line 129
    if-eqz v7, :cond_b

    .line 130
    .line 131
    iget-object v7, v1, Lq8/F7;->Y:Landroid/widget/ImageView;

    .line 132
    .line 133
    iget-object v11, v1, Lq8/Hd;->h0:LU8/b;

    .line 134
    .line 135
    invoke-virtual {v7, v11}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 136
    .line 137
    .line 138
    iget-object v7, v1, Lq8/F7;->e0:Landroid/view/View;

    .line 139
    .line 140
    check-cast v7, Lcom/apple/android/music/common/views/CustomTextView;

    .line 141
    .line 142
    iget-object v11, v1, Lq8/Hd;->i0:LU8/b;

    .line 143
    .line 144
    invoke-virtual {v7, v11}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 145
    .line 146
    .line 147
    iget-object v7, v1, Lq8/F7;->e0:Landroid/view/View;

    .line 148
    .line 149
    check-cast v7, Lcom/apple/android/music/common/views/CustomTextView;

    .line 150
    .line 151
    iget-object v11, v1, Lq8/Hd;->g0:LU8/c;

    .line 152
    .line 153
    invoke-virtual {v7, v11}, Landroid/view/View;->setOnLongClickListener(Landroid/view/View$OnLongClickListener;)V

    .line 154
    .line 155
    .line 156
    iget-object v7, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 157
    .line 158
    invoke-interface {v7}, Landroidx/databinding/f;->p()Lq8/W2;

    .line 159
    .line 160
    .line 161
    move-result-object v18

    .line 162
    iget-object v7, v1, Lq8/F7;->f0:Landroid/view/View;

    .line 163
    .line 164
    move-object/from16 v19, v7

    .line 165
    .line 166
    check-cast v19, Landroid/widget/FrameLayout;

    .line 167
    .line 168
    invoke-virtual/range {v19 .. v19}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 169
    .line 170
    .line 171
    move-result-object v7

    .line 172
    const v11, 0x7f07013a

    .line 173
    .line 174
    .line 175
    invoke-virtual {v7, v11}, Landroid/content/res/Resources;->getDimension(I)F

    .line 176
    .line 177
    .line 178
    move-result v20

    .line 179
    iget-object v7, v1, Lq8/F7;->f0:Landroid/view/View;

    .line 180
    .line 181
    check-cast v7, Landroid/widget/FrameLayout;

    .line 182
    .line 183
    invoke-virtual {v7}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 184
    .line 185
    .line 186
    move-result-object v7

    .line 187
    invoke-virtual {v7, v11}, Landroid/content/res/Resources;->getDimension(I)F

    .line 188
    .line 189
    .line 190
    move-result v21

    .line 191
    const/16 v22, 0x0

    .line 192
    .line 193
    const/16 v23, 0x0

    .line 194
    .line 195
    invoke-interface/range {v18 .. v23}, Lq8/w0;->u(Landroid/view/View;FFLcom/apple/android/music/model/CollectionItemView;I)V

    .line 196
    .line 197
    .line 198
    :cond_b
    and-long/2addr v9, v2

    .line 199
    cmp-long v7, v9, v4

    .line 200
    .line 201
    if-eqz v7, :cond_c

    .line 202
    .line 203
    iget-object v7, v1, Lq8/F7;->Y:Landroid/widget/ImageView;

    .line 204
    .line 205
    invoke-virtual {v7, v0}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 206
    .line 207
    .line 208
    :cond_c
    if-eqz v6, :cond_d

    .line 209
    .line 210
    iget-object v0, v1, Lq8/F7;->e0:Landroid/view/View;

    .line 211
    .line 212
    check-cast v0, Lcom/apple/android/music/common/views/CustomTextView;

    .line 213
    .line 214
    invoke-static {v0, v8}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 215
    .line 216
    .line 217
    :cond_d
    and-long v2, v2, v16

    .line 218
    .line 219
    cmp-long v0, v2, v4

    .line 220
    .line 221
    if-eqz v0, :cond_e

    .line 222
    .line 223
    iget-object v0, v1, Lq8/F7;->e0:Landroid/view/View;

    .line 224
    .line 225
    check-cast v0, Lcom/apple/android/music/common/views/CustomTextView;

    .line 226
    .line 227
    invoke-virtual {v0, v13}, Landroid/widget/TextView;->setTextColor(I)V

    .line 228
    .line 229
    .line 230
    :cond_e
    return-void

    .line 231
    :catchall_0
    move-exception v0

    .line 232
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 233
    throw v0
.end method

.method public final v()Z
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-wide v0, p0, Lq8/Hd;->j0:J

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
    iput-wide v0, p0, Lq8/Hd;->j0:J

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
