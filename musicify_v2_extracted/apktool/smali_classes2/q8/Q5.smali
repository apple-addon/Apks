.class public final Lq8/Q5;
.super Lq8/q;
.source "MusicApp"

# interfaces
.implements LU8/b$a;
.implements LU8/c$a;


# instance fields
.field public final e0:Lcom/apple/android/music/common/CustomImageView;

.field public final f0:Lcom/apple/android/music/common/PageHeaderActionButton;

.field public final g0:LU8/b;

.field public final h0:LU8/b;

.field public final i0:LU8/c;

.field public j0:J


# direct methods
.method public constructor <init>(Landroidx/databinding/f;Landroid/view/View;)V
    .locals 11

    .line 1
    const/4 v0, 0x6

    .line 2
    const/4 v1, 0x0

    .line 3
    invoke-static {p1, p2, v0, v1, v1}, Landroidx/databinding/ViewDataBinding;->C(Landroidx/databinding/f;Landroid/view/View;ILandroidx/databinding/ViewDataBinding$f;Landroid/util/SparseIntArray;)[Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const/4 v2, 0x0

    .line 8
    aget-object v2, v0, v2

    .line 9
    .line 10
    move-object v6, v2

    .line 11
    check-cast v6, Landroid/widget/LinearLayout;

    .line 12
    .line 13
    const/4 v2, 0x2

    .line 14
    aget-object v3, v0, v2

    .line 15
    .line 16
    move-object v7, v3

    .line 17
    check-cast v7, Lcom/apple/android/music/common/views/CustomTextView;

    .line 18
    .line 19
    const/4 v3, 0x4

    .line 20
    aget-object v3, v0, v3

    .line 21
    .line 22
    move-object v8, v3

    .line 23
    check-cast v8, Lcom/apple/android/music/common/views/CustomTextView;

    .line 24
    .line 25
    const/4 v10, 0x3

    .line 26
    aget-object v3, v0, v10

    .line 27
    .line 28
    move-object v9, v3

    .line 29
    check-cast v9, Lcom/apple/android/music/common/views/CustomTextView;

    .line 30
    .line 31
    move-object v3, p0

    .line 32
    move-object v4, p1

    .line 33
    move-object v5, p2

    .line 34
    invoke-direct/range {v3 .. v9}, Lq8/q;-><init>(Landroidx/databinding/f;Landroid/view/View;Landroid/widget/LinearLayout;Lcom/apple/android/music/common/views/CustomTextView;Lcom/apple/android/music/common/views/CustomTextView;Lcom/apple/android/music/common/views/CustomTextView;)V

    .line 35
    .line 36
    .line 37
    const-wide/16 p0, -0x1

    .line 38
    .line 39
    iput-wide p0, v3, Lq8/Q5;->j0:J

    .line 40
    .line 41
    const-class p0, Lq8/w0;

    .line 42
    .line 43
    invoke-virtual {v3, p0}, Landroidx/databinding/ViewDataBinding;->k(Ljava/lang/Class;)V

    .line 44
    .line 45
    .line 46
    iget-object p0, v3, Lq8/q;->X:Landroid/view/View;

    .line 47
    .line 48
    check-cast p0, Landroid/widget/LinearLayout;

    .line 49
    .line 50
    invoke-virtual {p0, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    iget-object p0, v3, Lq8/q;->a0:Landroid/view/View;

    .line 54
    .line 55
    check-cast p0, Lcom/apple/android/music/common/views/CustomTextView;

    .line 56
    .line 57
    invoke-virtual {p0, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 58
    .line 59
    .line 60
    const/4 p0, 0x1

    .line 61
    aget-object p1, v0, p0

    .line 62
    .line 63
    check-cast p1, Lcom/apple/android/music/common/CustomImageView;

    .line 64
    .line 65
    iput-object p1, v3, Lq8/Q5;->e0:Lcom/apple/android/music/common/CustomImageView;

    .line 66
    .line 67
    invoke-virtual {p1, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 68
    .line 69
    .line 70
    const/4 p1, 0x5

    .line 71
    aget-object p1, v0, p1

    .line 72
    .line 73
    check-cast p1, Lcom/apple/android/music/common/PageHeaderActionButton;

    .line 74
    .line 75
    iput-object p1, v3, Lq8/Q5;->f0:Lcom/apple/android/music/common/PageHeaderActionButton;

    .line 76
    .line 77
    invoke-virtual {p1, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 78
    .line 79
    .line 80
    iget-object p1, v3, Lq8/q;->b0:Landroid/view/View;

    .line 81
    .line 82
    check-cast p1, Lcom/apple/android/music/common/views/CustomTextView;

    .line 83
    .line 84
    invoke-virtual {p1, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 85
    .line 86
    .line 87
    iget-object p1, v3, Lq8/q;->c0:Landroid/view/View;

    .line 88
    .line 89
    check-cast p1, Lcom/apple/android/music/common/views/CustomTextView;

    .line 90
    .line 91
    invoke-virtual {p1, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 92
    .line 93
    .line 94
    const p1, 0x7f0a02dc

    .line 95
    .line 96
    .line 97
    invoke-virtual {v5, p1, v3}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 98
    .line 99
    .line 100
    new-instance p1, LU8/b;

    .line 101
    .line 102
    invoke-direct {p1, v3, v2}, LU8/b;-><init>(LU8/b$a;I)V

    .line 103
    .line 104
    .line 105
    iput-object p1, v3, Lq8/Q5;->g0:LU8/b;

    .line 106
    .line 107
    new-instance p1, LU8/b;

    .line 108
    .line 109
    invoke-direct {p1, v3, v10}, LU8/b;-><init>(LU8/b$a;I)V

    .line 110
    .line 111
    .line 112
    iput-object p1, v3, Lq8/Q5;->h0:LU8/b;

    .line 113
    .line 114
    new-instance p1, LU8/c;

    .line 115
    .line 116
    invoke-direct {p1, v3, p0}, LU8/c;-><init>(LU8/c$a;I)V

    .line 117
    .line 118
    .line 119
    iput-object p1, v3, Lq8/Q5;->i0:LU8/c;

    .line 120
    .line 121
    invoke-virtual {v3}, Lq8/Q5;->x()V

    .line 122
    .line 123
    .line 124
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
    iget-wide p2, p0, Lq8/Q5;->j0:J

    .line 11
    .line 12
    const-wide/16 v0, 0x1

    .line 13
    .line 14
    or-long/2addr p2, v0

    .line 15
    iput-wide p2, p0, Lq8/Q5;->j0:J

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
    iget-wide p2, p0, Lq8/Q5;->j0:J

    .line 28
    .line 29
    const-wide/16 v0, 0x8

    .line 30
    .line 31
    or-long/2addr p2, v0

    .line 32
    iput-wide p2, p0, Lq8/Q5;->j0:J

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
    iget-wide p2, p0, Lq8/Q5;->j0:J

    .line 45
    .line 46
    const-wide/16 v0, 0x10

    .line 47
    .line 48
    or-long/2addr p2, v0

    .line 49
    iput-wide p2, p0, Lq8/Q5;->j0:J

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
    const/16 p3, 0x89

    .line 57
    .line 58
    if-ne p2, p3, :cond_4

    .line 59
    .line 60
    monitor-enter p0

    .line 61
    :try_start_3
    iget-wide p2, p0, Lq8/Q5;->j0:J

    .line 62
    .line 63
    const-wide/16 v0, 0x20

    .line 64
    .line 65
    or-long/2addr p2, v0

    .line 66
    iput-wide p2, p0, Lq8/Q5;->j0:J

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

.method public final a(Landroid/view/View;I)V
    .locals 1

    .line 1
    const/4 v0, 0x2

    .line 2
    if-eq p2, v0, :cond_1

    .line 3
    .line 4
    const/4 v0, 0x3

    .line 5
    if-eq p2, v0, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    iget-object p2, p0, Lq8/q;->Z:Ljava/lang/Object;

    .line 9
    .line 10
    check-cast p2, Lcom/apple/android/music/common/R0;

    .line 11
    .line 12
    iget-object p0, p0, Lq8/q;->Y:Ljava/io/Serializable;

    .line 13
    .line 14
    check-cast p0, Lcom/apple/android/music/model/CollectionItemView;

    .line 15
    .line 16
    if-eqz p2, :cond_2

    .line 17
    .line 18
    invoke-interface {p2, p1, p0}, Lcom/apple/android/music/common/R0;->t(Landroid/view/View;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 19
    .line 20
    .line 21
    return-void

    .line 22
    :cond_1
    iget-object p2, p0, Lq8/q;->Z:Ljava/lang/Object;

    .line 23
    .line 24
    check-cast p2, Lcom/apple/android/music/common/R0;

    .line 25
    .line 26
    iget-object p0, p0, Lq8/q;->Y:Ljava/io/Serializable;

    .line 27
    .line 28
    check-cast p0, Lcom/apple/android/music/model/CollectionItemView;

    .line 29
    .line 30
    if-eqz p2, :cond_2

    .line 31
    .line 32
    const/4 v0, 0x0

    .line 33
    invoke-interface {p2, v0, p1, p0}, Lcom/apple/android/music/common/R0;->z(ILandroid/view/View;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 34
    .line 35
    .line 36
    :cond_2
    :goto_0
    return-void
.end method

.method public final c(Landroid/view/View;)Z
    .locals 2

    .line 1
    iget-object v0, p0, Lq8/q;->Z:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lcom/apple/android/music/common/R0;

    .line 4
    .line 5
    iget-object p0, p0, Lq8/q;->Y:Ljava/io/Serializable;

    .line 6
    .line 7
    check-cast p0, Lcom/apple/android/music/model/CollectionItemView;

    .line 8
    .line 9
    const/4 v1, 0x0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    invoke-interface {v0, v1, p1, p0}, Lcom/apple/android/music/common/R0;->s(ILandroid/view/View;Lcom/apple/android/music/model/CollectionItemView;)Z

    .line 13
    .line 14
    .line 15
    move-result p0

    .line 16
    return p0

    .line 17
    :cond_0
    return v1
.end method

.method public final j0(ILjava/lang/Object;)Z
    .locals 5

    .line 1
    const/4 v0, 0x1

    .line 2
    const/16 v1, 0x2d

    .line 3
    .line 4
    if-ne v1, p1, :cond_0

    .line 5
    .line 6
    check-cast p2, Lq8/w0;

    .line 7
    .line 8
    iput-object p2, p0, Lq8/q;->d0:Ljava/lang/Object;

    .line 9
    .line 10
    monitor-enter p0

    .line 11
    :try_start_0
    iget-wide p1, p0, Lq8/Q5;->j0:J

    .line 12
    .line 13
    const-wide/16 v2, 0x2

    .line 14
    .line 15
    or-long/2addr p1, v2

    .line 16
    iput-wide p1, p0, Lq8/Q5;->j0:J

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
    const/4 v1, 0x0

    .line 30
    const/16 v2, 0x5c

    .line 31
    .line 32
    if-ne v2, p1, :cond_1

    .line 33
    .line 34
    check-cast p2, Lcom/apple/android/music/model/CollectionItemView;

    .line 35
    .line 36
    invoke-virtual {p0, v1, p2}, Landroidx/databinding/ViewDataBinding;->n0(ILandroidx/databinding/h;)V

    .line 37
    .line 38
    .line 39
    iput-object p2, p0, Lq8/q;->Y:Ljava/io/Serializable;

    .line 40
    .line 41
    monitor-enter p0

    .line 42
    :try_start_2
    iget-wide p1, p0, Lq8/Q5;->j0:J

    .line 43
    .line 44
    const-wide/16 v3, 0x1

    .line 45
    .line 46
    or-long/2addr p1, v3

    .line 47
    iput-wide p1, p0, Lq8/Q5;->j0:J

    .line 48
    .line 49
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 50
    invoke-virtual {p0, v2}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 51
    .line 52
    .line 53
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 54
    .line 55
    .line 56
    return v0

    .line 57
    :catchall_1
    move-exception p1

    .line 58
    :try_start_3
    monitor-exit p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 59
    throw p1

    .line 60
    :cond_1
    const/16 v2, 0x5f

    .line 61
    .line 62
    if-ne v2, p1, :cond_2

    .line 63
    .line 64
    check-cast p2, Lcom/apple/android/music/common/R0;

    .line 65
    .line 66
    iput-object p2, p0, Lq8/q;->Z:Ljava/lang/Object;

    .line 67
    .line 68
    monitor-enter p0

    .line 69
    :try_start_4
    iget-wide p1, p0, Lq8/Q5;->j0:J

    .line 70
    .line 71
    const-wide/16 v3, 0x4

    .line 72
    .line 73
    or-long/2addr p1, v3

    .line 74
    iput-wide p1, p0, Lq8/Q5;->j0:J

    .line 75
    .line 76
    monitor-exit p0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 77
    invoke-virtual {p0, v2}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 78
    .line 79
    .line 80
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 81
    .line 82
    .line 83
    return v0

    .line 84
    :catchall_2
    move-exception p1

    .line 85
    :try_start_5
    monitor-exit p0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    .line 86
    throw p1

    .line 87
    :cond_2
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
    iget-wide v2, v1, Lq8/Q5;->j0:J

    .line 5
    .line 6
    const-wide/16 v4, 0x0

    .line 7
    .line 8
    iput-wide v4, v1, Lq8/Q5;->j0:J

    .line 9
    .line 10
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    iget-object v0, v1, Lq8/q;->d0:Ljava/lang/Object;

    .line 12
    .line 13
    move-object v8, v0

    .line 14
    check-cast v8, Lq8/w0;

    .line 15
    .line 16
    iget-object v0, v1, Lq8/q;->Y:Ljava/io/Serializable;

    .line 17
    .line 18
    move-object v7, v0

    .line 19
    check-cast v7, Lcom/apple/android/music/model/CollectionItemView;

    .line 20
    .line 21
    const-wide/16 v9, 0x7b

    .line 22
    .line 23
    and-long/2addr v9, v2

    .line 24
    cmp-long v0, v9, v4

    .line 25
    .line 26
    const-wide/16 v9, 0x49

    .line 27
    .line 28
    const-wide/16 v11, 0x41

    .line 29
    .line 30
    const-wide/16 v20, 0x71

    .line 31
    .line 32
    const/4 v6, 0x0

    .line 33
    const/4 v13, 0x0

    .line 34
    const/4 v14, 0x0

    .line 35
    if-eqz v0, :cond_8

    .line 36
    .line 37
    and-long v15, v2, v20

    .line 38
    .line 39
    cmp-long v0, v15, v4

    .line 40
    .line 41
    if-eqz v0, :cond_0

    .line 42
    .line 43
    if-eqz v7, :cond_0

    .line 44
    .line 45
    invoke-interface {v7}, Lcom/apple/android/music/model/CollectionItemView;->isExplicit()Z

    .line 46
    .line 47
    .line 48
    move-result v0

    .line 49
    invoke-interface {v7}, Lcom/apple/android/music/model/CollectionItemView;->getTitle()Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v15

    .line 53
    goto :goto_0

    .line 54
    :cond_0
    move v0, v6

    .line 55
    move-object v15, v13

    .line 56
    :goto_0
    and-long v16, v2, v11

    .line 57
    .line 58
    cmp-long v16, v16, v4

    .line 59
    .line 60
    if-eqz v16, :cond_1

    .line 61
    .line 62
    if-eqz v7, :cond_1

    .line 63
    .line 64
    invoke-interface {v7}, Lcom/apple/android/music/model/CollectionItemView;->getImageAspectRatio()F

    .line 65
    .line 66
    .line 67
    move-result v14

    .line 68
    :cond_1
    and-long v16, v2, v9

    .line 69
    .line 70
    cmp-long v16, v16, v4

    .line 71
    .line 72
    if-eqz v16, :cond_7

    .line 73
    .line 74
    if-eqz v7, :cond_2

    .line 75
    .line 76
    invoke-interface {v7}, Lcom/apple/android/music/model/CollectionItemView;->getImageUrl()Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object v17

    .line 80
    invoke-interface {v7}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 81
    .line 82
    .line 83
    move-result v18

    .line 84
    move-wide/from16 v22, v4

    .line 85
    .line 86
    move/from16 v4, v18

    .line 87
    .line 88
    goto :goto_1

    .line 89
    :cond_2
    move-wide/from16 v22, v4

    .line 90
    .line 91
    move v4, v6

    .line 92
    move-object/from16 v17, v13

    .line 93
    .line 94
    :goto_1
    const/16 v5, 0xc

    .line 95
    .line 96
    if-ne v4, v5, :cond_3

    .line 97
    .line 98
    const/4 v4, 0x1

    .line 99
    goto :goto_2

    .line 100
    :cond_3
    move v4, v6

    .line 101
    :goto_2
    if-eqz v16, :cond_5

    .line 102
    .line 103
    if-eqz v4, :cond_4

    .line 104
    .line 105
    const-wide/16 v18, 0x100

    .line 106
    .line 107
    :goto_3
    or-long v2, v2, v18

    .line 108
    .line 109
    goto :goto_4

    .line 110
    :cond_4
    const-wide/16 v18, 0x80

    .line 111
    .line 112
    goto :goto_3

    .line 113
    :cond_5
    :goto_4
    if-eqz v4, :cond_6

    .line 114
    .line 115
    sget-object v13, Lcom/apple/android/music/i0;->SQUARE:Lcom/apple/android/music/i0;

    .line 116
    .line 117
    :cond_6
    move v5, v14

    .line 118
    move-object v4, v15

    .line 119
    move-object v14, v13

    .line 120
    move-object/from16 v13, v17

    .line 121
    .line 122
    goto :goto_5

    .line 123
    :cond_7
    move-wide/from16 v22, v4

    .line 124
    .line 125
    move v5, v14

    .line 126
    move-object v4, v15

    .line 127
    move-object v14, v13

    .line 128
    goto :goto_5

    .line 129
    :cond_8
    move-wide/from16 v22, v4

    .line 130
    .line 131
    move v0, v6

    .line 132
    move-object v4, v13

    .line 133
    move v5, v14

    .line 134
    move-object v14, v4

    .line 135
    :goto_5
    const-wide/16 v15, 0x40

    .line 136
    .line 137
    and-long/2addr v15, v2

    .line 138
    cmp-long v15, v15, v22

    .line 139
    .line 140
    if-eqz v15, :cond_9

    .line 141
    .line 142
    iget-object v15, v1, Lq8/q;->X:Landroid/view/View;

    .line 143
    .line 144
    check-cast v15, Landroid/widget/LinearLayout;

    .line 145
    .line 146
    move-wide/from16 v16, v9

    .line 147
    .line 148
    iget-object v9, v1, Lq8/Q5;->i0:LU8/c;

    .line 149
    .line 150
    invoke-virtual {v15, v9}, Landroid/view/View;->setOnLongClickListener(Landroid/view/View$OnLongClickListener;)V

    .line 151
    .line 152
    .line 153
    iget-object v9, v1, Lq8/q;->X:Landroid/view/View;

    .line 154
    .line 155
    check-cast v9, Landroid/widget/LinearLayout;

    .line 156
    .line 157
    iget-object v10, v1, Lq8/Q5;->g0:LU8/b;

    .line 158
    .line 159
    invoke-virtual {v9, v10}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 160
    .line 161
    .line 162
    iget-object v9, v1, Lq8/Q5;->f0:Lcom/apple/android/music/common/PageHeaderActionButton;

    .line 163
    .line 164
    iget-object v10, v1, Lq8/Q5;->h0:LU8/b;

    .line 165
    .line 166
    invoke-virtual {v9, v10}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 167
    .line 168
    .line 169
    goto :goto_6

    .line 170
    :cond_9
    move-wide/from16 v16, v9

    .line 171
    .line 172
    :goto_6
    and-long v9, v2, v11

    .line 173
    .line 174
    cmp-long v9, v9, v22

    .line 175
    .line 176
    if-eqz v9, :cond_a

    .line 177
    .line 178
    iget-object v9, v1, Lq8/q;->d0:Ljava/lang/Object;

    .line 179
    .line 180
    check-cast v9, Lq8/w0;

    .line 181
    .line 182
    invoke-interface {v9}, Landroidx/databinding/f;->p()Lq8/W2;

    .line 183
    .line 184
    .line 185
    move-result-object v9

    .line 186
    iget-object v10, v1, Lq8/q;->a0:Landroid/view/View;

    .line 187
    .line 188
    check-cast v10, Lcom/apple/android/music/common/views/CustomTextView;

    .line 189
    .line 190
    invoke-virtual {v9, v10, v7}, Lq8/W2;->L(Landroid/widget/TextView;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 191
    .line 192
    .line 193
    iget-object v9, v1, Lq8/Q5;->e0:Lcom/apple/android/music/common/CustomImageView;

    .line 194
    .line 195
    invoke-virtual {v9, v5}, Lcom/apple/android/music/common/CustomImageView;->setAspectRatio(F)V

    .line 196
    .line 197
    .line 198
    iget-object v5, v1, Lq8/q;->b0:Landroid/view/View;

    .line 199
    .line 200
    check-cast v5, Lcom/apple/android/music/common/views/CustomTextView;

    .line 201
    .line 202
    invoke-static {v5, v7}, Lq8/G0;->t(Landroid/widget/TextView;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 203
    .line 204
    .line 205
    iget-object v5, v1, Lq8/q;->d0:Ljava/lang/Object;

    .line 206
    .line 207
    check-cast v5, Lq8/w0;

    .line 208
    .line 209
    invoke-interface {v5}, Landroidx/databinding/f;->p()Lq8/W2;

    .line 210
    .line 211
    .line 212
    iget-object v5, v1, Lq8/q;->d0:Ljava/lang/Object;

    .line 213
    .line 214
    check-cast v5, Lq8/w0;

    .line 215
    .line 216
    invoke-interface {v5}, Landroidx/databinding/f;->p()Lq8/W2;

    .line 217
    .line 218
    .line 219
    move-result-object v5

    .line 220
    iget-object v9, v1, Lq8/q;->b0:Landroid/view/View;

    .line 221
    .line 222
    check-cast v9, Lcom/apple/android/music/common/views/CustomTextView;

    .line 223
    .line 224
    invoke-interface {v5, v9, v7, v6}, Lq8/w0;->d(Landroid/widget/TextView;Lcom/apple/android/music/model/CollectionItemView;Z)V

    .line 225
    .line 226
    .line 227
    iget-object v5, v1, Lq8/q;->c0:Landroid/view/View;

    .line 228
    .line 229
    check-cast v5, Lcom/apple/android/music/common/views/CustomTextView;

    .line 230
    .line 231
    invoke-static {v5, v7}, Lq8/G0;->w(Landroid/widget/TextView;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 232
    .line 233
    .line 234
    iget-object v5, v1, Lq8/q;->c0:Landroid/view/View;

    .line 235
    .line 236
    check-cast v5, Lcom/apple/android/music/common/views/CustomTextView;

    .line 237
    .line 238
    invoke-static {v5, v7}, Lq8/G0;->t(Landroid/widget/TextView;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 239
    .line 240
    .line 241
    :cond_a
    and-long v5, v2, v16

    .line 242
    .line 243
    cmp-long v5, v5, v22

    .line 244
    .line 245
    if-eqz v5, :cond_b

    .line 246
    .line 247
    iget-object v5, v1, Lq8/q;->d0:Ljava/lang/Object;

    .line 248
    .line 249
    move-object v9, v5

    .line 250
    check-cast v9, Lq8/w0;

    .line 251
    .line 252
    iget-object v10, v1, Lq8/Q5;->e0:Lcom/apple/android/music/common/CustomImageView;

    .line 253
    .line 254
    const/16 v16, 0x0

    .line 255
    .line 256
    const/16 v17, 0x0

    .line 257
    .line 258
    move-object v11, v13

    .line 259
    const/4 v13, 0x0

    .line 260
    const/4 v15, 0x0

    .line 261
    const/16 v18, 0x0

    .line 262
    .line 263
    const/16 v19, 0x0

    .line 264
    .line 265
    move-object v12, v7

    .line 266
    invoke-static/range {v9 .. v19}, Lq8/G0;->m(Lq8/w0;Landroid/view/View;Ljava/lang/String;Lcom/apple/android/music/model/CollectionItemView;Lj7/a;Lcom/apple/android/music/i0;[Ljava/lang/String;Ljava/lang/Integer;Lq8/G0$c;FLcom/apple/android/music/model/ArtworkVariantType;)V

    .line 267
    .line 268
    .line 269
    :cond_b
    const-wide/16 v5, 0x43

    .line 270
    .line 271
    and-long/2addr v5, v2

    .line 272
    cmp-long v5, v5, v22

    .line 273
    .line 274
    if-eqz v5, :cond_c

    .line 275
    .line 276
    iget-object v6, v1, Lq8/Q5;->f0:Lcom/apple/android/music/common/PageHeaderActionButton;

    .line 277
    .line 278
    const/4 v13, 0x0

    .line 279
    const/4 v14, 0x0

    .line 280
    const/4 v9, 0x0

    .line 281
    const/4 v10, 0x0

    .line 282
    const/4 v11, 0x0

    .line 283
    const/4 v12, 0x0

    .line 284
    const/4 v15, 0x0

    .line 285
    const/16 v16, 0x0

    .line 286
    .line 287
    invoke-static/range {v6 .. v16}, Lcom/apple/android/music/common/a;->a(Lcom/apple/android/music/common/a;Lcom/apple/android/music/model/CollectionItemView;Lq8/w0;Lcom/apple/android/music/common/R0;ZZZIZZZ)V

    .line 288
    .line 289
    .line 290
    :cond_c
    const-wide/16 v5, 0x51

    .line 291
    .line 292
    and-long/2addr v5, v2

    .line 293
    cmp-long v5, v5, v22

    .line 294
    .line 295
    if-eqz v5, :cond_d

    .line 296
    .line 297
    iget-object v5, v1, Lq8/q;->c0:Landroid/view/View;

    .line 298
    .line 299
    check-cast v5, Lcom/apple/android/music/common/views/CustomTextView;

    .line 300
    .line 301
    invoke-static {v5, v4}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 302
    .line 303
    .line 304
    :cond_d
    and-long v2, v2, v20

    .line 305
    .line 306
    cmp-long v2, v2, v22

    .line 307
    .line 308
    if-eqz v2, :cond_e

    .line 309
    .line 310
    iget-object v1, v1, Lq8/q;->c0:Landroid/view/View;

    .line 311
    .line 312
    check-cast v1, Lcom/apple/android/music/common/views/CustomTextView;

    .line 313
    .line 314
    invoke-static {v1, v0, v4}, Lq8/T1;->b(Lcom/apple/android/music/common/views/CustomTextView;ZLjava/lang/CharSequence;)V

    .line 315
    .line 316
    .line 317
    :cond_e
    return-void

    .line 318
    :catchall_0
    move-exception v0

    .line 319
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 320
    throw v0
.end method

.method public final v()Z
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-wide v0, p0, Lq8/Q5;->j0:J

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
    iput-wide v0, p0, Lq8/Q5;->j0:J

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
