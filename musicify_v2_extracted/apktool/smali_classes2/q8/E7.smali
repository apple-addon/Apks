.class public final Lq8/E7;
.super Lq8/u7;
.source "MusicApp"

# interfaces
.implements LU8/b$a;
.implements LU8/a$a;


# instance fields
.field public final f0:Landroidx/constraintlayout/widget/ConstraintLayout;

.field public final g0:Landroid/view/View;

.field public final h0:LU8/b;

.field public final i0:LU8/a;

.field public j0:J


# direct methods
.method public constructor <init>(Landroidx/databinding/f;Landroid/view/View;)V
    .locals 10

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
    const/4 v2, 0x3

    .line 8
    aget-object v2, v0, v2

    .line 9
    .line 10
    move-object v6, v2

    .line 11
    check-cast v6, Landroid/widget/ImageView;

    .line 12
    .line 13
    const/4 v2, 0x4

    .line 14
    aget-object v2, v0, v2

    .line 15
    .line 16
    move-object v7, v2

    .line 17
    check-cast v7, Lcom/apple/android/music/common/views/CustomTextView;

    .line 18
    .line 19
    const/4 v2, 0x2

    .line 20
    aget-object v3, v0, v2

    .line 21
    .line 22
    move-object v8, v3

    .line 23
    check-cast v8, Lcom/apple/android/music/common/views/CustomCheckBox;

    .line 24
    .line 25
    const/4 v3, 0x5

    .line 26
    aget-object v3, v0, v3

    .line 27
    .line 28
    move-object v9, v3

    .line 29
    check-cast v9, Landroid/widget/ImageView;

    .line 30
    .line 31
    move-object v3, p0

    .line 32
    move-object v4, p1

    .line 33
    move-object v5, p2

    .line 34
    invoke-direct/range {v3 .. v9}, Lq8/u7;-><init>(Landroidx/databinding/f;Landroid/view/View;Landroid/widget/ImageView;Lcom/apple/android/music/common/views/CustomTextView;Lcom/apple/android/music/common/views/CustomCheckBox;Landroid/widget/ImageView;)V

    .line 35
    .line 36
    .line 37
    const-wide/16 p0, -0x1

    .line 38
    .line 39
    iput-wide p0, v3, Lq8/E7;->j0:J

    .line 40
    .line 41
    const-class p0, Lq8/w0;

    .line 42
    .line 43
    invoke-virtual {v3, p0}, Landroidx/databinding/ViewDataBinding;->k(Ljava/lang/Class;)V

    .line 44
    .line 45
    .line 46
    iget-object p0, v3, Lq8/u7;->c0:Landroid/view/View;

    .line 47
    .line 48
    check-cast p0, Landroid/widget/ImageView;

    .line 49
    .line 50
    invoke-virtual {p0, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    iget-object p0, v3, Lq8/u7;->d0:Landroid/view/View;

    .line 54
    .line 55
    check-cast p0, Lcom/apple/android/music/common/views/CustomTextView;

    .line 56
    .line 57
    invoke-virtual {p0, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 58
    .line 59
    .line 60
    iget-object p0, v3, Lq8/u7;->X:Lcom/apple/android/music/common/views/CustomCheckBox;

    .line 61
    .line 62
    invoke-virtual {p0, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 63
    .line 64
    .line 65
    iget-object p0, v3, Lq8/u7;->e0:Ljava/lang/Object;

    .line 66
    .line 67
    check-cast p0, Landroid/widget/ImageView;

    .line 68
    .line 69
    invoke-virtual {p0, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 70
    .line 71
    .line 72
    const/4 p0, 0x0

    .line 73
    aget-object p0, v0, p0

    .line 74
    .line 75
    check-cast p0, Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 76
    .line 77
    iput-object p0, v3, Lq8/E7;->f0:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 78
    .line 79
    invoke-virtual {p0, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 80
    .line 81
    .line 82
    const/4 p0, 0x1

    .line 83
    aget-object p1, v0, p0

    .line 84
    .line 85
    check-cast p1, Landroid/view/View;

    .line 86
    .line 87
    iput-object p1, v3, Lq8/E7;->g0:Landroid/view/View;

    .line 88
    .line 89
    invoke-virtual {p1, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 90
    .line 91
    .line 92
    const p1, 0x7f0a02dc

    .line 93
    .line 94
    .line 95
    invoke-virtual {v5, p1, v3}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 96
    .line 97
    .line 98
    new-instance p1, LU8/b;

    .line 99
    .line 100
    invoke-direct {p1, v3, p0}, LU8/b;-><init>(LU8/b$a;I)V

    .line 101
    .line 102
    .line 103
    iput-object p1, v3, Lq8/E7;->h0:LU8/b;

    .line 104
    .line 105
    new-instance p0, LU8/a;

    .line 106
    .line 107
    invoke-direct {p0, v3, v2}, LU8/a;-><init>(LU8/a$a;I)V

    .line 108
    .line 109
    .line 110
    iput-object p0, v3, Lq8/E7;->i0:LU8/a;

    .line 111
    .line 112
    invoke-virtual {v3}, Lq8/E7;->x()V

    .line 113
    .line 114
    .line 115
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
    iget-wide p2, p0, Lq8/E7;->j0:J

    .line 11
    .line 12
    const-wide/16 v0, 0x1

    .line 13
    .line 14
    or-long/2addr p2, v0

    .line 15
    iput-wide p2, p0, Lq8/E7;->j0:J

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
    const/16 p3, 0xc3

    .line 23
    .line 24
    if-ne p2, p3, :cond_2

    .line 25
    .line 26
    monitor-enter p0

    .line 27
    :try_start_1
    iget-wide p2, p0, Lq8/E7;->j0:J

    .line 28
    .line 29
    const-wide/16 v0, 0x20

    .line 30
    .line 31
    or-long/2addr p2, v0

    .line 32
    iput-wide p2, p0, Lq8/E7;->j0:J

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
    iget-wide p2, p0, Lq8/E7;->j0:J

    .line 45
    .line 46
    const-wide/16 v0, 0x40

    .line 47
    .line 48
    or-long/2addr p2, v0

    .line 49
    iput-wide p2, p0, Lq8/E7;->j0:J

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
    .locals 1

    .line 1
    iget-object p2, p0, Lq8/u7;->a0:Lcom/apple/android/music/common/R0;

    .line 2
    .line 3
    iget v0, p0, Lq8/u7;->b0:I

    .line 4
    .line 5
    iget-object p0, p0, Lq8/u7;->Y:Lcom/apple/android/music/model/CollectionItemView;

    .line 6
    .line 7
    if-eqz p2, :cond_0

    .line 8
    .line 9
    invoke-interface {p2, v0, p1, p0}, Lcom/apple/android/music/common/R0;->z(ILandroid/view/View;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 10
    .line 11
    .line 12
    :cond_0
    return-void
.end method

.method public final i(ILandroid/widget/CompoundButton;Z)V
    .locals 1

    .line 1
    iget-object p1, p0, Lq8/u7;->a0:Lcom/apple/android/music/common/R0;

    .line 2
    .line 3
    iget v0, p0, Lq8/u7;->b0:I

    .line 4
    .line 5
    iget-object p0, p0, Lq8/u7;->Y:Lcom/apple/android/music/model/CollectionItemView;

    .line 6
    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    invoke-interface {p1, p2, p3, p0, v0}, Lcom/apple/android/music/common/R0;->e(Landroid/widget/CompoundButton;ZLcom/apple/android/music/model/CollectionItemView;I)V

    .line 10
    .line 11
    .line 12
    :cond_0
    return-void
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
    iput-boolean p1, p0, Lq8/u7;->Z:Z

    .line 13
    .line 14
    monitor-enter p0

    .line 15
    :try_start_0
    iget-wide p1, p0, Lq8/E7;->j0:J

    .line 16
    .line 17
    const-wide/16 v2, 0x2

    .line 18
    .line 19
    or-long/2addr p1, v2

    .line 20
    iput-wide p1, p0, Lq8/E7;->j0:J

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
    const/16 v1, 0xd

    .line 34
    .line 35
    if-ne v1, p1, :cond_1

    .line 36
    .line 37
    check-cast p2, Ljava/lang/Boolean;

    .line 38
    .line 39
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 40
    .line 41
    .line 42
    return v0

    .line 43
    :cond_1
    const/16 v1, 0x150

    .line 44
    .line 45
    if-ne v1, p1, :cond_2

    .line 46
    .line 47
    check-cast p2, Ljava/lang/Integer;

    .line 48
    .line 49
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 50
    .line 51
    .line 52
    move-result p1

    .line 53
    iput p1, p0, Lq8/u7;->b0:I

    .line 54
    .line 55
    monitor-enter p0

    .line 56
    :try_start_2
    iget-wide p1, p0, Lq8/E7;->j0:J

    .line 57
    .line 58
    const-wide/16 v2, 0x8

    .line 59
    .line 60
    or-long/2addr p1, v2

    .line 61
    iput-wide p1, p0, Lq8/E7;->j0:J

    .line 62
    .line 63
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 64
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 65
    .line 66
    .line 67
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 68
    .line 69
    .line 70
    return v0

    .line 71
    :catchall_1
    move-exception p1

    .line 72
    :try_start_3
    monitor-exit p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 73
    throw p1

    .line 74
    :cond_2
    const/4 v1, 0x0

    .line 75
    const/16 v2, 0x5c

    .line 76
    .line 77
    if-ne v2, p1, :cond_3

    .line 78
    .line 79
    check-cast p2, Lcom/apple/android/music/model/CollectionItemView;

    .line 80
    .line 81
    invoke-virtual {p0, v1, p2}, Landroidx/databinding/ViewDataBinding;->n0(ILandroidx/databinding/h;)V

    .line 82
    .line 83
    .line 84
    iput-object p2, p0, Lq8/u7;->Y:Lcom/apple/android/music/model/CollectionItemView;

    .line 85
    .line 86
    monitor-enter p0

    .line 87
    :try_start_4
    iget-wide p1, p0, Lq8/E7;->j0:J

    .line 88
    .line 89
    const-wide/16 v3, 0x1

    .line 90
    .line 91
    or-long/2addr p1, v3

    .line 92
    iput-wide p1, p0, Lq8/E7;->j0:J

    .line 93
    .line 94
    monitor-exit p0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 95
    invoke-virtual {p0, v2}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 96
    .line 97
    .line 98
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 99
    .line 100
    .line 101
    return v0

    .line 102
    :catchall_2
    move-exception p1

    .line 103
    :try_start_5
    monitor-exit p0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    .line 104
    throw p1

    .line 105
    :cond_3
    const/16 v2, 0x5f

    .line 106
    .line 107
    if-ne v2, p1, :cond_4

    .line 108
    .line 109
    check-cast p2, Lcom/apple/android/music/common/R0;

    .line 110
    .line 111
    iput-object p2, p0, Lq8/u7;->a0:Lcom/apple/android/music/common/R0;

    .line 112
    .line 113
    monitor-enter p0

    .line 114
    :try_start_6
    iget-wide p1, p0, Lq8/E7;->j0:J

    .line 115
    .line 116
    const-wide/16 v3, 0x10

    .line 117
    .line 118
    or-long/2addr p1, v3

    .line 119
    iput-wide p1, p0, Lq8/E7;->j0:J

    .line 120
    .line 121
    monitor-exit p0
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_3

    .line 122
    invoke-virtual {p0, v2}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 123
    .line 124
    .line 125
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 126
    .line 127
    .line 128
    return v0

    .line 129
    :catchall_3
    move-exception p1

    .line 130
    :try_start_7
    monitor-exit p0
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_3

    .line 131
    throw p1

    .line 132
    :cond_4
    return v1
.end method

.method public final l()V
    .locals 26

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v2, v1, Lq8/E7;->j0:J

    .line 5
    .line 6
    const-wide/16 v4, 0x0

    .line 7
    .line 8
    iput-wide v4, v1, Lq8/E7;->j0:J

    .line 9
    .line 10
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    iget-boolean v0, v1, Lq8/u7;->Z:Z

    .line 12
    .line 13
    iget v6, v1, Lq8/u7;->b0:I

    .line 14
    .line 15
    iget-object v7, v1, Lq8/u7;->Y:Lcom/apple/android/music/model/CollectionItemView;

    .line 16
    .line 17
    const-wide/16 v8, 0x82

    .line 18
    .line 19
    and-long/2addr v8, v2

    .line 20
    cmp-long v8, v8, v4

    .line 21
    .line 22
    const/16 v9, 0x8

    .line 23
    .line 24
    const/4 v10, 0x0

    .line 25
    if-eqz v8, :cond_1

    .line 26
    .line 27
    sget v11, Lq8/I8;->b:I

    .line 28
    .line 29
    if-eqz v0, :cond_0

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_0
    move v0, v9

    .line 33
    goto :goto_1

    .line 34
    :cond_1
    :goto_0
    move v0, v10

    .line 35
    :goto_1
    const-wide/16 v11, 0x89

    .line 36
    .line 37
    and-long/2addr v11, v2

    .line 38
    cmp-long v11, v11, v4

    .line 39
    .line 40
    const-wide/16 v12, 0xe9

    .line 41
    .line 42
    and-long/2addr v12, v2

    .line 43
    cmp-long v12, v12, v4

    .line 44
    .line 45
    const-wide/16 v13, 0xa1

    .line 46
    .line 47
    const-wide/16 v15, 0xc1

    .line 48
    .line 49
    const/16 v17, 0x0

    .line 50
    .line 51
    if-eqz v12, :cond_5

    .line 52
    .line 53
    and-long v18, v2, v15

    .line 54
    .line 55
    cmp-long v12, v18, v4

    .line 56
    .line 57
    if-eqz v12, :cond_3

    .line 58
    .line 59
    if-eqz v7, :cond_2

    .line 60
    .line 61
    invoke-interface {v7}, Lcom/apple/android/music/model/CollectionItemView;->getTitle()Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object v17

    .line 65
    :cond_2
    iget-object v12, v1, Lq8/u7;->e0:Ljava/lang/Object;

    .line 66
    .line 67
    check-cast v12, Landroid/widget/ImageView;

    .line 68
    .line 69
    invoke-virtual {v12}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 70
    .line 71
    .line 72
    move-result-object v12

    .line 73
    move-wide/from16 v18, v4

    .line 74
    .line 75
    const v4, 0x7f14023a

    .line 76
    .line 77
    .line 78
    filled-new-array/range {v17 .. v17}, [Ljava/lang/Object;

    .line 79
    .line 80
    .line 81
    move-result-object v5

    .line 82
    invoke-virtual {v12, v4, v5}, Landroid/content/res/Resources;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    move-result-object v17

    .line 86
    goto :goto_2

    .line 87
    :cond_3
    move-wide/from16 v18, v4

    .line 88
    .line 89
    :goto_2
    and-long v4, v2, v13

    .line 90
    .line 91
    cmp-long v4, v4, v18

    .line 92
    .line 93
    if-eqz v4, :cond_4

    .line 94
    .line 95
    if-eqz v7, :cond_4

    .line 96
    .line 97
    invoke-interface {v7}, Lcom/apple/android/music/model/CollectionItemView;->isInLibrary()Z

    .line 98
    .line 99
    .line 100
    move-result v4

    .line 101
    :goto_3
    move-object/from16 v5, v17

    .line 102
    .line 103
    goto :goto_5

    .line 104
    :cond_4
    :goto_4
    move v4, v10

    .line 105
    goto :goto_3

    .line 106
    :cond_5
    move-wide/from16 v18, v4

    .line 107
    .line 108
    goto :goto_4

    .line 109
    :goto_5
    const-wide/16 v20, 0x81

    .line 110
    .line 111
    and-long v20, v2, v20

    .line 112
    .line 113
    cmp-long v12, v20, v18

    .line 114
    .line 115
    if-eqz v12, :cond_7

    .line 116
    .line 117
    iget-object v12, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 118
    .line 119
    invoke-interface {v12}, Landroidx/databinding/f;->p()Lq8/W2;

    .line 120
    .line 121
    .line 122
    iget-object v12, v1, Lq8/u7;->c0:Landroid/view/View;

    .line 123
    .line 124
    check-cast v12, Landroid/widget/ImageView;

    .line 125
    .line 126
    invoke-interface {v7}, Lcom/apple/android/music/model/CollectionItemView;->getIconDrawable()Landroid/graphics/drawable/Drawable;

    .line 127
    .line 128
    .line 129
    move-result-object v17

    .line 130
    if-eqz v17, :cond_6

    .line 131
    .line 132
    invoke-virtual {v12, v10}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 133
    .line 134
    .line 135
    invoke-interface {v7}, Lcom/apple/android/music/model/CollectionItemView;->getIconDrawable()Landroid/graphics/drawable/Drawable;

    .line 136
    .line 137
    .line 138
    move-result-object v9

    .line 139
    invoke-virtual {v12, v9}, Landroid/widget/ImageView;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 140
    .line 141
    .line 142
    goto :goto_6

    .line 143
    :cond_6
    invoke-virtual {v12, v9}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 144
    .line 145
    .line 146
    :goto_6
    iget-object v9, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 147
    .line 148
    invoke-interface {v9}, Landroidx/databinding/f;->p()Lq8/W2;

    .line 149
    .line 150
    .line 151
    move-result-object v9

    .line 152
    iget-object v10, v1, Lq8/u7;->d0:Landroid/view/View;

    .line 153
    .line 154
    check-cast v10, Lcom/apple/android/music/common/views/CustomTextView;

    .line 155
    .line 156
    invoke-interface {v9, v10, v7}, Lq8/w0;->c(Lcom/apple/android/music/common/views/CustomTextView;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 157
    .line 158
    .line 159
    :cond_7
    and-long v9, v2, v13

    .line 160
    .line 161
    cmp-long v9, v9, v18

    .line 162
    .line 163
    if-eqz v9, :cond_8

    .line 164
    .line 165
    iget-object v9, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 166
    .line 167
    invoke-interface {v9}, Landroidx/databinding/f;->p()Lq8/W2;

    .line 168
    .line 169
    .line 170
    move-result-object v9

    .line 171
    iget-object v10, v1, Lq8/u7;->X:Lcom/apple/android/music/common/views/CustomCheckBox;

    .line 172
    .line 173
    invoke-virtual {v9, v10, v4}, Lq8/W2;->D(Landroid/widget/CheckBox;Z)V

    .line 174
    .line 175
    .line 176
    :cond_8
    if-eqz v8, :cond_9

    .line 177
    .line 178
    iget-object v4, v1, Lq8/u7;->X:Lcom/apple/android/music/common/views/CustomCheckBox;

    .line 179
    .line 180
    invoke-virtual {v4, v0}, Landroid/view/View;->setVisibility(I)V

    .line 181
    .line 182
    .line 183
    iget-object v4, v1, Lq8/u7;->e0:Ljava/lang/Object;

    .line 184
    .line 185
    check-cast v4, Landroid/widget/ImageView;

    .line 186
    .line 187
    invoke-virtual {v4, v0}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 188
    .line 189
    .line 190
    :cond_9
    const-wide/16 v8, 0x80

    .line 191
    .line 192
    and-long/2addr v8, v2

    .line 193
    cmp-long v0, v8, v18

    .line 194
    .line 195
    if-eqz v0, :cond_a

    .line 196
    .line 197
    iget-object v0, v1, Lq8/u7;->X:Lcom/apple/android/music/common/views/CustomCheckBox;

    .line 198
    .line 199
    iget-object v4, v1, Lq8/E7;->i0:LU8/a;

    .line 200
    .line 201
    invoke-virtual {v0, v4}, Lcom/apple/android/music/common/views/CustomCheckBox;->setOnCheckedChangeListener(Landroid/widget/CompoundButton$OnCheckedChangeListener;)V

    .line 202
    .line 203
    .line 204
    iget-object v0, v1, Lq8/E7;->f0:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 205
    .line 206
    iget-object v4, v1, Lq8/E7;->h0:LU8/b;

    .line 207
    .line 208
    invoke-virtual {v0, v4}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 209
    .line 210
    .line 211
    iget-object v0, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 212
    .line 213
    invoke-interface {v0}, Landroidx/databinding/f;->p()Lq8/W2;

    .line 214
    .line 215
    .line 216
    move-result-object v20

    .line 217
    iget-object v0, v1, Lq8/E7;->f0:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 218
    .line 219
    invoke-virtual {v0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 220
    .line 221
    .line 222
    move-result-object v4

    .line 223
    const v8, 0x7f07013a

    .line 224
    .line 225
    .line 226
    invoke-virtual {v4, v8}, Landroid/content/res/Resources;->getDimension(I)F

    .line 227
    .line 228
    .line 229
    move-result v22

    .line 230
    const/16 v25, 0x0

    .line 231
    .line 232
    const/16 v23, 0x0

    .line 233
    .line 234
    const/16 v24, 0x0

    .line 235
    .line 236
    move-object/from16 v21, v0

    .line 237
    .line 238
    invoke-interface/range {v20 .. v25}, Lq8/w0;->u(Landroid/view/View;FFLcom/apple/android/music/model/CollectionItemView;I)V

    .line 239
    .line 240
    .line 241
    :cond_a
    and-long/2addr v2, v15

    .line 242
    cmp-long v0, v2, v18

    .line 243
    .line 244
    if-eqz v0, :cond_b

    .line 245
    .line 246
    sget v0, Landroidx/databinding/ViewDataBinding;->L:I

    .line 247
    .line 248
    const/4 v2, 0x4

    .line 249
    if-lt v0, v2, :cond_b

    .line 250
    .line 251
    iget-object v0, v1, Lq8/u7;->e0:Ljava/lang/Object;

    .line 252
    .line 253
    check-cast v0, Landroid/widget/ImageView;

    .line 254
    .line 255
    invoke-virtual {v0, v5}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 256
    .line 257
    .line 258
    :cond_b
    if-eqz v11, :cond_c

    .line 259
    .line 260
    iget-object v0, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 261
    .line 262
    invoke-interface {v0}, Landroidx/databinding/f;->p()Lq8/W2;

    .line 263
    .line 264
    .line 265
    move-result-object v0

    .line 266
    iget-object v1, v1, Lq8/E7;->g0:Landroid/view/View;

    .line 267
    .line 268
    invoke-interface {v0, v6, v1, v7}, Lq8/w0;->a(ILandroid/view/View;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 269
    .line 270
    .line 271
    :cond_c
    return-void

    .line 272
    :catchall_0
    move-exception v0

    .line 273
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 274
    throw v0
.end method

.method public final v()Z
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-wide v0, p0, Lq8/E7;->j0:J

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
    iput-wide v0, p0, Lq8/E7;->j0:J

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
