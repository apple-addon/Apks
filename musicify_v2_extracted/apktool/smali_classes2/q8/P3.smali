.class public final Lq8/P3;
.super Lq8/O3;
.source "MusicApp"

# interfaces
.implements LU8/b$a;
.implements LU8/c$a;


# instance fields
.field public final g0:LU8/b;

.field public final h0:LU8/c;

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
    invoke-direct/range {v4 .. v10}, Lq8/O3;-><init>(Landroidx/databinding/f;Landroid/view/View;Landroid/view/View;Landroid/widget/ImageView;Lcom/apple/android/music/common/views/CustomTextView;Landroid/widget/FrameLayout;)V

    .line 35
    .line 36
    .line 37
    const-wide/16 p0, -0x1

    .line 38
    .line 39
    iput-wide p0, v4, Lq8/P3;->j0:J

    .line 40
    .line 41
    iget-object p0, v4, Lq8/O3;->X:Landroid/view/View;

    .line 42
    .line 43
    invoke-virtual {p0, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 44
    .line 45
    .line 46
    iget-object p0, v4, Lq8/O3;->Y:Landroid/widget/ImageView;

    .line 47
    .line 48
    invoke-virtual {p0, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 49
    .line 50
    .line 51
    iget-object p0, v4, Lq8/O3;->Z:Lcom/apple/android/music/common/views/CustomTextView;

    .line 52
    .line 53
    invoke-virtual {p0, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 54
    .line 55
    .line 56
    iget-object p0, v4, Lq8/O3;->a0:Landroid/widget/FrameLayout;

    .line 57
    .line 58
    invoke-virtual {p0, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 59
    .line 60
    .line 61
    const p0, 0x7f0a02dc

    .line 62
    .line 63
    .line 64
    invoke-virtual {v6, p0, v4}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 65
    .line 66
    .line 67
    new-instance p0, LU8/b;

    .line 68
    .line 69
    invoke-direct {p0, v4, v2}, LU8/b;-><init>(LU8/b$a;I)V

    .line 70
    .line 71
    .line 72
    iput-object p0, v4, Lq8/P3;->g0:LU8/b;

    .line 73
    .line 74
    new-instance p0, LU8/c;

    .line 75
    .line 76
    invoke-direct {p0, v4, v11}, LU8/c;-><init>(LU8/c$a;I)V

    .line 77
    .line 78
    .line 79
    iput-object p0, v4, Lq8/P3;->h0:LU8/c;

    .line 80
    .line 81
    new-instance p0, LU8/b;

    .line 82
    .line 83
    invoke-direct {p0, v4, v3}, LU8/b;-><init>(LU8/b$a;I)V

    .line 84
    .line 85
    .line 86
    iput-object p0, v4, Lq8/P3;->i0:LU8/b;

    .line 87
    .line 88
    invoke-virtual {v4}, Lq8/P3;->x()V

    .line 89
    .line 90
    .line 91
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
    iget-wide p2, p0, Lq8/P3;->j0:J

    .line 11
    .line 12
    const-wide/16 v0, 0x1

    .line 13
    .line 14
    or-long/2addr p2, v0

    .line 15
    iput-wide p2, p0, Lq8/P3;->j0:J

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
    iget-wide p2, p0, Lq8/P3;->j0:J

    .line 28
    .line 29
    const-wide/16 v0, 0x20

    .line 30
    .line 31
    or-long/2addr p2, v0

    .line 32
    iput-wide p2, p0, Lq8/P3;->j0:J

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
    iget-object p2, p0, Lq8/O3;->c0:Lcom/apple/android/music/common/R0;

    .line 9
    .line 10
    iget v0, p0, Lq8/O3;->d0:I

    .line 11
    .line 12
    iget-object p0, p0, Lq8/O3;->b0:Lcom/apple/android/music/model/CollectionItemView;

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
    iget-object p2, p0, Lq8/O3;->c0:Lcom/apple/android/music/common/R0;

    .line 21
    .line 22
    iget v0, p0, Lq8/O3;->d0:I

    .line 23
    .line 24
    iget-object p0, p0, Lq8/O3;->b0:Lcom/apple/android/music/model/CollectionItemView;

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
    iget-object v0, p0, Lq8/O3;->c0:Lcom/apple/android/music/common/R0;

    .line 2
    .line 3
    iget v1, p0, Lq8/O3;->d0:I

    .line 4
    .line 5
    iget-object p0, p0, Lq8/O3;->b0:Lcom/apple/android/music/model/CollectionItemView;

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
    .locals 4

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
    iput-boolean p1, p0, Lq8/O3;->e0:Z

    .line 13
    .line 14
    monitor-enter p0

    .line 15
    :try_start_0
    iget-wide p1, p0, Lq8/P3;->j0:J

    .line 16
    .line 17
    const-wide/16 v2, 0x2

    .line 18
    .line 19
    or-long/2addr p1, v2

    .line 20
    iput-wide p1, p0, Lq8/P3;->j0:J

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
    iput p1, p0, Lq8/O3;->d0:I

    .line 44
    .line 45
    monitor-enter p0

    .line 46
    :try_start_2
    iget-wide p1, p0, Lq8/P3;->j0:J

    .line 47
    .line 48
    const-wide/16 v2, 0x4

    .line 49
    .line 50
    or-long/2addr p1, v2

    .line 51
    iput-wide p1, p0, Lq8/P3;->j0:J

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
    const/16 v1, 0x5c

    .line 65
    .line 66
    if-ne v1, p1, :cond_2

    .line 67
    .line 68
    check-cast p2, Lcom/apple/android/music/model/CollectionItemView;

    .line 69
    .line 70
    invoke-virtual {p0, p2}, Lq8/P3;->o0(Lcom/apple/android/music/model/CollectionItemView;)V

    .line 71
    .line 72
    .line 73
    return v0

    .line 74
    :cond_2
    const/16 v1, 0x5f

    .line 75
    .line 76
    if-ne v1, p1, :cond_3

    .line 77
    .line 78
    check-cast p2, Lcom/apple/android/music/common/R0;

    .line 79
    .line 80
    invoke-virtual {p0, p2}, Lq8/P3;->p0(Lcom/apple/android/music/common/R0;)V

    .line 81
    .line 82
    .line 83
    return v0

    .line 84
    :cond_3
    const/16 v1, 0xd3

    .line 85
    .line 86
    if-ne v1, p1, :cond_4

    .line 87
    .line 88
    check-cast p2, Ljava/lang/Boolean;

    .line 89
    .line 90
    iput-object p2, p0, Lq8/O3;->f0:Ljava/lang/Boolean;

    .line 91
    .line 92
    monitor-enter p0

    .line 93
    :try_start_4
    iget-wide p1, p0, Lq8/P3;->j0:J

    .line 94
    .line 95
    const-wide/16 v2, 0x10

    .line 96
    .line 97
    or-long/2addr p1, v2

    .line 98
    iput-wide p1, p0, Lq8/P3;->j0:J

    .line 99
    .line 100
    monitor-exit p0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 101
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 102
    .line 103
    .line 104
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 105
    .line 106
    .line 107
    return v0

    .line 108
    :catchall_2
    move-exception p1

    .line 109
    :try_start_5
    monitor-exit p0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    .line 110
    throw p1

    .line 111
    :cond_4
    const/4 p0, 0x0

    .line 112
    return p0
.end method

.method public final l()V
    .locals 13

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-wide v0, p0, Lq8/P3;->j0:J

    .line 3
    .line 4
    const-wide/16 v2, 0x0

    .line 5
    .line 6
    iput-wide v2, p0, Lq8/P3;->j0:J

    .line 7
    .line 8
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 9
    iget-boolean v4, p0, Lq8/O3;->e0:Z

    .line 10
    .line 11
    iget-object v5, p0, Lq8/O3;->b0:Lcom/apple/android/music/model/CollectionItemView;

    .line 12
    .line 13
    iget-object v6, p0, Lq8/O3;->f0:Ljava/lang/Boolean;

    .line 14
    .line 15
    const-wide/16 v7, 0x42

    .line 16
    .line 17
    and-long v9, v0, v7

    .line 18
    .line 19
    cmp-long v9, v9, v2

    .line 20
    .line 21
    const/4 v10, 0x0

    .line 22
    if-eqz v9, :cond_4

    .line 23
    .line 24
    if-eqz v9, :cond_1

    .line 25
    .line 26
    if-eqz v4, :cond_0

    .line 27
    .line 28
    const-wide/16 v11, 0x500

    .line 29
    .line 30
    :goto_0
    or-long/2addr v0, v11

    .line 31
    goto :goto_1

    .line 32
    :cond_0
    const-wide/16 v11, 0x280

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_1
    :goto_1
    iget-object v9, p0, Lq8/O3;->Z:Lcom/apple/android/music/common/views/CustomTextView;

    .line 36
    .line 37
    invoke-virtual {v9}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 38
    .line 39
    .line 40
    move-result-object v9

    .line 41
    if-eqz v4, :cond_2

    .line 42
    .line 43
    const v11, 0x7f0705a3

    .line 44
    .line 45
    .line 46
    :goto_2
    invoke-virtual {v9, v11}, Landroid/content/res/Resources;->getDimension(I)F

    .line 47
    .line 48
    .line 49
    move-result v9

    .line 50
    goto :goto_3

    .line 51
    :cond_2
    const v11, 0x7f07013a

    .line 52
    .line 53
    .line 54
    goto :goto_2

    .line 55
    :goto_3
    if-eqz v4, :cond_3

    .line 56
    .line 57
    goto :goto_4

    .line 58
    :cond_3
    const/16 v10, 0x8

    .line 59
    .line 60
    goto :goto_4

    .line 61
    :cond_4
    const/4 v9, 0x0

    .line 62
    :goto_4
    const-wide/16 v11, 0x61

    .line 63
    .line 64
    and-long/2addr v11, v0

    .line 65
    cmp-long v4, v11, v2

    .line 66
    .line 67
    if-eqz v4, :cond_5

    .line 68
    .line 69
    if-eqz v5, :cond_5

    .line 70
    .line 71
    invoke-interface {v5}, Lcom/apple/android/music/model/CollectionItemView;->getTitle()Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object v5

    .line 75
    goto :goto_5

    .line 76
    :cond_5
    const/4 v5, 0x0

    .line 77
    :goto_5
    const-wide/16 v11, 0x50

    .line 78
    .line 79
    and-long/2addr v11, v0

    .line 80
    cmp-long v11, v11, v2

    .line 81
    .line 82
    if-eqz v11, :cond_6

    .line 83
    .line 84
    iget-object v11, p0, Lq8/O3;->X:Landroid/view/View;

    .line 85
    .line 86
    invoke-static {v11, v6}, Lq8/T1;->i(Landroid/view/View;Ljava/lang/Boolean;)V

    .line 87
    .line 88
    .line 89
    iget-object v11, p0, Lq8/O3;->Z:Lcom/apple/android/music/common/views/CustomTextView;

    .line 90
    .line 91
    invoke-static {v11, v6}, Lq8/T1;->j(Landroid/widget/TextView;Ljava/lang/Boolean;)V

    .line 92
    .line 93
    .line 94
    iget-object v11, p0, Lq8/O3;->Z:Lcom/apple/android/music/common/views/CustomTextView;

    .line 95
    .line 96
    invoke-static {v11, v6}, Lq8/T1;->g(Landroid/view/View;Ljava/lang/Boolean;)V

    .line 97
    .line 98
    .line 99
    iget-object v11, p0, Lq8/O3;->a0:Landroid/widget/FrameLayout;

    .line 100
    .line 101
    invoke-static {v11, v6}, Lq8/T1;->g(Landroid/view/View;Ljava/lang/Boolean;)V

    .line 102
    .line 103
    .line 104
    :cond_6
    const-wide/16 v11, 0x40

    .line 105
    .line 106
    and-long/2addr v11, v0

    .line 107
    cmp-long v6, v11, v2

    .line 108
    .line 109
    if-eqz v6, :cond_7

    .line 110
    .line 111
    iget-object v6, p0, Lq8/O3;->Y:Landroid/widget/ImageView;

    .line 112
    .line 113
    iget-object v11, p0, Lq8/P3;->g0:LU8/b;

    .line 114
    .line 115
    invoke-virtual {v6, v11}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 116
    .line 117
    .line 118
    iget-object v6, p0, Lq8/O3;->Z:Lcom/apple/android/music/common/views/CustomTextView;

    .line 119
    .line 120
    iget-object v11, p0, Lq8/P3;->i0:LU8/b;

    .line 121
    .line 122
    invoke-virtual {v6, v11}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 123
    .line 124
    .line 125
    iget-object v6, p0, Lq8/O3;->Z:Lcom/apple/android/music/common/views/CustomTextView;

    .line 126
    .line 127
    iget-object v11, p0, Lq8/P3;->h0:LU8/c;

    .line 128
    .line 129
    invoke-virtual {v6, v11}, Landroid/view/View;->setOnLongClickListener(Landroid/view/View$OnLongClickListener;)V

    .line 130
    .line 131
    .line 132
    :cond_7
    and-long/2addr v0, v7

    .line 133
    cmp-long v0, v0, v2

    .line 134
    .line 135
    if-eqz v0, :cond_8

    .line 136
    .line 137
    iget-object v0, p0, Lq8/O3;->Y:Landroid/widget/ImageView;

    .line 138
    .line 139
    invoke-virtual {v0, v10}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 140
    .line 141
    .line 142
    iget-object v0, p0, Lq8/O3;->Z:Lcom/apple/android/music/common/views/CustomTextView;

    .line 143
    .line 144
    invoke-static {v0, v9}, LI2/f;->e(Landroid/view/View;F)V

    .line 145
    .line 146
    .line 147
    :cond_8
    if-eqz v4, :cond_9

    .line 148
    .line 149
    iget-object p0, p0, Lq8/O3;->Z:Lcom/apple/android/music/common/views/CustomTextView;

    .line 150
    .line 151
    invoke-static {p0, v5}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 152
    .line 153
    .line 154
    :cond_9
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

.method public final o0(Lcom/apple/android/music/model/CollectionItemView;)V
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, v0, p1}, Landroidx/databinding/ViewDataBinding;->n0(ILandroidx/databinding/h;)V

    .line 3
    .line 4
    .line 5
    iput-object p1, p0, Lq8/O3;->b0:Lcom/apple/android/music/model/CollectionItemView;

    .line 6
    .line 7
    monitor-enter p0

    .line 8
    :try_start_0
    iget-wide v0, p0, Lq8/P3;->j0:J

    .line 9
    .line 10
    const-wide/16 v2, 0x1

    .line 11
    .line 12
    or-long/2addr v0, v2

    .line 13
    iput-wide v0, p0, Lq8/P3;->j0:J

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
    .locals 4

    .line 1
    iput-object p1, p0, Lq8/O3;->c0:Lcom/apple/android/music/common/R0;

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/P3;->j0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x8

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/P3;->j0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    const/16 p1, 0x5f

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
    iget-wide v0, p0, Lq8/P3;->j0:J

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
    iput-wide v0, p0, Lq8/P3;->j0:J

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
