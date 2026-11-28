.class public final Lq8/Kd;
.super Lq8/Jd;
.source "MusicApp"

# interfaces
.implements LU8/b$a;
.implements LU8/c$a;


# instance fields
.field public final i0:LU8/b;

.field public final j0:LU8/c;

.field public k0:J


# direct methods
.method public constructor <init>(Landroidx/databinding/f;Landroid/view/View;)V
    .locals 14

    .line 1
    move-object/from16 v2, p2

    .line 2
    .line 3
    const/16 v0, 0x8

    .line 4
    .line 5
    const/4 v11, 0x0

    .line 6
    invoke-static {p1, v2, v0, v11, v11}, Landroidx/databinding/ViewDataBinding;->C(Landroidx/databinding/f;Landroid/view/View;ILandroidx/databinding/ViewDataBinding$f;Landroid/util/SparseIntArray;)[Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    const/4 v1, 0x6

    .line 11
    aget-object v1, v0, v1

    .line 12
    .line 13
    move-object v3, v1

    .line 14
    check-cast v3, Landroid/widget/ImageView;

    .line 15
    .line 16
    const/4 v1, 0x5

    .line 17
    aget-object v1, v0, v1

    .line 18
    .line 19
    move-object v4, v1

    .line 20
    check-cast v4, Lcom/apple/android/music/common/views/TintableImageView;

    .line 21
    .line 22
    const/4 v1, 0x7

    .line 23
    aget-object v1, v0, v1

    .line 24
    .line 25
    move-object v5, v1

    .line 26
    check-cast v5, Landroid/widget/ImageView;

    .line 27
    .line 28
    const/4 v1, 0x0

    .line 29
    aget-object v1, v0, v1

    .line 30
    .line 31
    move-object v6, v1

    .line 32
    check-cast v6, Landroid/widget/LinearLayout;

    .line 33
    .line 34
    const/4 v12, 0x1

    .line 35
    aget-object v1, v0, v12

    .line 36
    .line 37
    move-object v7, v1

    .line 38
    check-cast v7, Lcom/apple/android/music/common/views/TintableImageView;

    .line 39
    .line 40
    const/4 v1, 0x4

    .line 41
    aget-object v1, v0, v1

    .line 42
    .line 43
    move-object v8, v1

    .line 44
    check-cast v8, Lcom/apple/android/music/common/views/CustomTextView;

    .line 45
    .line 46
    const/4 v13, 0x2

    .line 47
    aget-object v1, v0, v13

    .line 48
    .line 49
    move-object v9, v1

    .line 50
    check-cast v9, Lcom/apple/android/music/common/views/CustomTextView;

    .line 51
    .line 52
    const/4 v1, 0x3

    .line 53
    aget-object v0, v0, v1

    .line 54
    .line 55
    move-object v10, v0

    .line 56
    check-cast v10, Lcom/apple/android/music/common/views/CustomTextView;

    .line 57
    .line 58
    move-object v0, p0

    .line 59
    move-object v1, p1

    .line 60
    invoke-direct/range {v0 .. v10}, Lq8/Jd;-><init>(Landroidx/databinding/f;Landroid/view/View;Landroid/widget/ImageView;Lcom/apple/android/music/common/views/TintableImageView;Landroid/widget/ImageView;Landroid/widget/LinearLayout;Lcom/apple/android/music/common/views/TintableImageView;Lcom/apple/android/music/common/views/CustomTextView;Lcom/apple/android/music/common/views/CustomTextView;Lcom/apple/android/music/common/views/CustomTextView;)V

    .line 61
    .line 62
    .line 63
    const-wide/16 v3, -0x1

    .line 64
    .line 65
    iput-wide v3, p0, Lq8/Kd;->k0:J

    .line 66
    .line 67
    const-class p1, Lq8/w0;

    .line 68
    .line 69
    invoke-virtual {p0, p1}, Landroidx/databinding/ViewDataBinding;->k(Ljava/lang/Class;)V

    .line 70
    .line 71
    .line 72
    iget-object p1, p0, Lq8/Jd;->X:Landroid/widget/ImageView;

    .line 73
    .line 74
    invoke-virtual {p1, v11}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 75
    .line 76
    .line 77
    iget-object p1, p0, Lq8/Jd;->Y:Lcom/apple/android/music/common/views/TintableImageView;

    .line 78
    .line 79
    invoke-virtual {p1, v11}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 80
    .line 81
    .line 82
    iget-object p1, p0, Lq8/Jd;->Z:Landroid/widget/ImageView;

    .line 83
    .line 84
    invoke-virtual {p1, v11}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 85
    .line 86
    .line 87
    iget-object p1, p0, Lq8/Jd;->a0:Landroid/widget/LinearLayout;

    .line 88
    .line 89
    invoke-virtual {p1, v11}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 90
    .line 91
    .line 92
    iget-object p1, p0, Lq8/Jd;->b0:Lcom/apple/android/music/common/views/TintableImageView;

    .line 93
    .line 94
    invoke-virtual {p1, v11}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 95
    .line 96
    .line 97
    iget-object p1, p0, Lq8/Jd;->c0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 98
    .line 99
    invoke-virtual {p1, v11}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 100
    .line 101
    .line 102
    iget-object p1, p0, Lq8/Jd;->d0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 103
    .line 104
    invoke-virtual {p1, v11}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 105
    .line 106
    .line 107
    iget-object p1, p0, Lq8/Jd;->e0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 108
    .line 109
    invoke-virtual {p1, v11}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 110
    .line 111
    .line 112
    const p1, 0x7f0a02dc

    .line 113
    .line 114
    .line 115
    invoke-virtual {v2, p1, p0}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 116
    .line 117
    .line 118
    new-instance p1, LU8/b;

    .line 119
    .line 120
    invoke-direct {p1, p0, v12}, LU8/b;-><init>(LU8/b$a;I)V

    .line 121
    .line 122
    .line 123
    iput-object p1, p0, Lq8/Kd;->i0:LU8/b;

    .line 124
    .line 125
    new-instance p1, LU8/c;

    .line 126
    .line 127
    invoke-direct {p1, p0, v13}, LU8/c;-><init>(LU8/c$a;I)V

    .line 128
    .line 129
    .line 130
    iput-object p1, p0, Lq8/Kd;->j0:LU8/c;

    .line 131
    .line 132
    invoke-virtual {p0}, Lq8/Kd;->x()V

    .line 133
    .line 134
    .line 135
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
    iget-wide p2, p0, Lq8/Kd;->k0:J

    .line 11
    .line 12
    const-wide/16 v0, 0x1

    .line 13
    .line 14
    or-long/2addr p2, v0

    .line 15
    iput-wide p2, p0, Lq8/Kd;->k0:J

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
    iget-wide p2, p0, Lq8/Kd;->k0:J

    .line 28
    .line 29
    const-wide/16 v0, 0x8

    .line 30
    .line 31
    or-long/2addr p2, v0

    .line 32
    iput-wide p2, p0, Lq8/Kd;->k0:J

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
    const/16 p3, 0x1a7

    .line 40
    .line 41
    if-ne p2, p3, :cond_3

    .line 42
    .line 43
    monitor-enter p0

    .line 44
    :try_start_2
    iget-wide p2, p0, Lq8/Kd;->k0:J

    .line 45
    .line 46
    const-wide/16 v0, 0x10

    .line 47
    .line 48
    or-long/2addr p2, v0

    .line 49
    iput-wide p2, p0, Lq8/Kd;->k0:J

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
    iget-object p2, p0, Lq8/Jd;->g0:Lcom/apple/android/music/common/R0;

    .line 2
    .line 3
    iget v0, p0, Lq8/Jd;->h0:I

    .line 4
    .line 5
    iget-object p0, p0, Lq8/Jd;->f0:Lcom/apple/android/music/model/CollectionItemView;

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

.method public final c(Landroid/view/View;)Z
    .locals 2

    .line 1
    iget-object v0, p0, Lq8/Jd;->g0:Lcom/apple/android/music/common/R0;

    .line 2
    .line 3
    iget v1, p0, Lq8/Jd;->h0:I

    .line 4
    .line 5
    iget-object p0, p0, Lq8/Jd;->f0:Lcom/apple/android/music/model/CollectionItemView;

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
    iput p1, p0, Lq8/Jd;->h0:I

    .line 13
    .line 14
    monitor-enter p0

    .line 15
    :try_start_0
    iget-wide p1, p0, Lq8/Kd;->k0:J

    .line 16
    .line 17
    const-wide/16 v2, 0x2

    .line 18
    .line 19
    or-long/2addr p1, v2

    .line 20
    iput-wide p1, p0, Lq8/Kd;->k0:J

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
    iput-object p2, p0, Lq8/Jd;->f0:Lcom/apple/android/music/model/CollectionItemView;

    .line 44
    .line 45
    monitor-enter p0

    .line 46
    :try_start_2
    iget-wide p1, p0, Lq8/Kd;->k0:J

    .line 47
    .line 48
    const-wide/16 v3, 0x1

    .line 49
    .line 50
    or-long/2addr p1, v3

    .line 51
    iput-wide p1, p0, Lq8/Kd;->k0:J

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
    iput-object p2, p0, Lq8/Jd;->g0:Lcom/apple/android/music/common/R0;

    .line 71
    .line 72
    monitor-enter p0

    .line 73
    :try_start_4
    iget-wide p1, p0, Lq8/Kd;->k0:J

    .line 74
    .line 75
    const-wide/16 v3, 0x4

    .line 76
    .line 77
    or-long/2addr p1, v3

    .line 78
    iput-wide p1, p0, Lq8/Kd;->k0:J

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
    .locals 32

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v2, v1, Lq8/Kd;->k0:J

    .line 5
    .line 6
    const-wide/16 v4, 0x0

    .line 7
    .line 8
    iput-wide v4, v1, Lq8/Kd;->k0:J

    .line 9
    .line 10
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    iget-object v0, v1, Lq8/Jd;->f0:Lcom/apple/android/music/model/CollectionItemView;

    .line 12
    .line 13
    const-wide/16 v6, 0x39

    .line 14
    .line 15
    and-long/2addr v6, v2

    .line 16
    cmp-long v6, v6, v4

    .line 17
    .line 18
    const/4 v7, 0x0

    .line 19
    const-wide/16 v8, 0x29

    .line 20
    .line 21
    const-wide/16 v10, 0x21

    .line 22
    .line 23
    const-wide/16 v12, 0x31

    .line 24
    .line 25
    if-eqz v6, :cond_18

    .line 26
    .line 27
    and-long v15, v2, v12

    .line 28
    .line 29
    cmp-long v6, v15, v4

    .line 30
    .line 31
    const/16 v15, 0x8

    .line 32
    .line 33
    const/16 v16, 0x1

    .line 34
    .line 35
    if-eqz v6, :cond_8

    .line 36
    .line 37
    if-eqz v0, :cond_0

    .line 38
    .line 39
    invoke-interface {v0}, Lcom/apple/android/music/model/CollectionItemView;->getSubTitle()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v17

    .line 43
    goto :goto_0

    .line 44
    :cond_0
    const/16 v17, 0x0

    .line 45
    .line 46
    :goto_0
    if-eqz v17, :cond_1

    .line 47
    .line 48
    move/from16 v18, v16

    .line 49
    .line 50
    goto :goto_1

    .line 51
    :cond_1
    move/from16 v18, v7

    .line 52
    .line 53
    :goto_1
    if-nez v17, :cond_2

    .line 54
    .line 55
    move/from16 v19, v16

    .line 56
    .line 57
    goto :goto_2

    .line 58
    :cond_2
    move/from16 v19, v7

    .line 59
    .line 60
    :goto_2
    if-eqz v6, :cond_4

    .line 61
    .line 62
    if-eqz v18, :cond_3

    .line 63
    .line 64
    const-wide/16 v20, 0x200

    .line 65
    .line 66
    :goto_3
    or-long v2, v2, v20

    .line 67
    .line 68
    goto :goto_4

    .line 69
    :cond_3
    const-wide/16 v20, 0x100

    .line 70
    .line 71
    goto :goto_3

    .line 72
    :cond_4
    :goto_4
    and-long v20, v2, v12

    .line 73
    .line 74
    cmp-long v6, v20, v4

    .line 75
    .line 76
    if-eqz v6, :cond_6

    .line 77
    .line 78
    if-eqz v19, :cond_5

    .line 79
    .line 80
    const-wide/16 v20, 0x800

    .line 81
    .line 82
    :goto_5
    or-long v2, v2, v20

    .line 83
    .line 84
    goto :goto_6

    .line 85
    :cond_5
    const-wide/16 v20, 0x400

    .line 86
    .line 87
    goto :goto_5

    .line 88
    :cond_6
    :goto_6
    if-eqz v18, :cond_7

    .line 89
    .line 90
    move v6, v7

    .line 91
    goto :goto_7

    .line 92
    :cond_7
    move v6, v15

    .line 93
    goto :goto_7

    .line 94
    :cond_8
    move v6, v7

    .line 95
    move/from16 v19, v6

    .line 96
    .line 97
    const/16 v17, 0x0

    .line 98
    .line 99
    :goto_7
    and-long v20, v2, v10

    .line 100
    .line 101
    cmp-long v18, v20, v4

    .line 102
    .line 103
    if-eqz v18, :cond_16

    .line 104
    .line 105
    sget v20, Lq8/I8;->b:I

    .line 106
    .line 107
    move-wide/from16 v20, v4

    .line 108
    .line 109
    instance-of v4, v0, Lcom/apple/android/music/model/CommonHeaderCollectionItem;

    .line 110
    .line 111
    if-eqz v4, :cond_9

    .line 112
    .line 113
    move-object v5, v0

    .line 114
    check-cast v5, Lcom/apple/android/music/model/CommonHeaderCollectionItem;

    .line 115
    .line 116
    invoke-virtual {v5}, Lcom/apple/android/music/model/CommonHeaderCollectionItem;->isShowChevronIcon()Z

    .line 117
    .line 118
    .line 119
    move-result v5

    .line 120
    if-eqz v5, :cond_9

    .line 121
    .line 122
    move v5, v7

    .line 123
    goto :goto_8

    .line 124
    :cond_9
    move v5, v15

    .line 125
    :goto_8
    if-eqz v4, :cond_a

    .line 126
    .line 127
    move-object/from16 v22, v0

    .line 128
    .line 129
    check-cast v22, Lcom/apple/android/music/model/CommonHeaderCollectionItem;

    .line 130
    .line 131
    invoke-virtual/range {v22 .. v22}, Lcom/apple/android/music/model/CommonHeaderCollectionItem;->isSubMenuExpanded()Z

    .line 132
    .line 133
    .line 134
    move-result v22

    .line 135
    if-eqz v22, :cond_a

    .line 136
    .line 137
    const v22, 0x7f08032c

    .line 138
    .line 139
    .line 140
    goto :goto_9

    .line 141
    :cond_a
    const v22, 0x7f08032d

    .line 142
    .line 143
    .line 144
    :goto_9
    if-eqz v4, :cond_b

    .line 145
    .line 146
    move-object/from16 v23, v0

    .line 147
    .line 148
    check-cast v23, Lcom/apple/android/music/model/CommonHeaderCollectionItem;

    .line 149
    .line 150
    invoke-virtual/range {v23 .. v23}, Lcom/apple/android/music/model/CommonHeaderCollectionItem;->isShowCheckMark()Z

    .line 151
    .line 152
    .line 153
    move-result v23

    .line 154
    if-eqz v23, :cond_b

    .line 155
    .line 156
    move/from16 v23, v7

    .line 157
    .line 158
    goto :goto_a

    .line 159
    :cond_b
    move/from16 v23, v15

    .line 160
    .line 161
    :goto_a
    if-eqz v4, :cond_c

    .line 162
    .line 163
    move-object/from16 v24, v0

    .line 164
    .line 165
    check-cast v24, Lcom/apple/android/music/model/CommonHeaderCollectionItem;

    .line 166
    .line 167
    invoke-virtual/range {v24 .. v24}, Lcom/apple/android/music/model/CommonHeaderCollectionItem;->isShowArrowUpForward()Z

    .line 168
    .line 169
    .line 170
    move-result v24

    .line 171
    if-eqz v24, :cond_c

    .line 172
    .line 173
    move/from16 v24, v7

    .line 174
    .line 175
    goto :goto_b

    .line 176
    :cond_c
    move/from16 v24, v15

    .line 177
    .line 178
    :goto_b
    if-eqz v4, :cond_d

    .line 179
    .line 180
    move-object v4, v0

    .line 181
    check-cast v4, Lcom/apple/android/music/model/CommonHeaderCollectionItem;

    .line 182
    .line 183
    invoke-virtual {v4}, Lcom/apple/android/music/model/CommonHeaderCollectionItem;->getSubmenuItemSubTitle()Ljava/lang/String;

    .line 184
    .line 185
    .line 186
    move-result-object v4

    .line 187
    goto :goto_c

    .line 188
    :cond_d
    const/4 v4, 0x0

    .line 189
    :goto_c
    if-eqz v0, :cond_e

    .line 190
    .line 191
    invoke-interface {v0}, Lcom/apple/android/music/model/CollectionItemView;->getIconDrawable()Landroid/graphics/drawable/Drawable;

    .line 192
    .line 193
    .line 194
    move-result-object v25

    .line 195
    goto :goto_d

    .line 196
    :cond_e
    const/16 v25, 0x0

    .line 197
    .line 198
    :goto_d
    if-nez v4, :cond_f

    .line 199
    .line 200
    move/from16 v26, v16

    .line 201
    .line 202
    goto :goto_e

    .line 203
    :cond_f
    move/from16 v26, v7

    .line 204
    .line 205
    :goto_e
    if-eqz v4, :cond_10

    .line 206
    .line 207
    goto :goto_f

    .line 208
    :cond_10
    move/from16 v16, v7

    .line 209
    .line 210
    :goto_f
    if-eqz v18, :cond_12

    .line 211
    .line 212
    if-eqz v26, :cond_11

    .line 213
    .line 214
    const-wide/16 v27, 0x2000

    .line 215
    .line 216
    :goto_10
    or-long v2, v2, v27

    .line 217
    .line 218
    goto :goto_11

    .line 219
    :cond_11
    const-wide/16 v27, 0x1000

    .line 220
    .line 221
    goto :goto_10

    .line 222
    :cond_12
    :goto_11
    and-long v27, v2, v10

    .line 223
    .line 224
    cmp-long v18, v27, v20

    .line 225
    .line 226
    if-eqz v18, :cond_14

    .line 227
    .line 228
    if-eqz v16, :cond_13

    .line 229
    .line 230
    const-wide/16 v27, 0x80

    .line 231
    .line 232
    :goto_12
    or-long v2, v2, v27

    .line 233
    .line 234
    goto :goto_13

    .line 235
    :cond_13
    const-wide/16 v27, 0x40

    .line 236
    .line 237
    goto :goto_12

    .line 238
    :cond_14
    :goto_13
    if-eqz v16, :cond_15

    .line 239
    .line 240
    goto :goto_14

    .line 241
    :cond_15
    move v7, v15

    .line 242
    :goto_14
    move v15, v7

    .line 243
    move/from16 v7, v26

    .line 244
    .line 245
    goto :goto_15

    .line 246
    :cond_16
    move-wide/from16 v20, v4

    .line 247
    .line 248
    move v5, v7

    .line 249
    move v15, v5

    .line 250
    move/from16 v22, v15

    .line 251
    .line 252
    move/from16 v23, v22

    .line 253
    .line 254
    move/from16 v24, v23

    .line 255
    .line 256
    const/4 v4, 0x0

    .line 257
    const/16 v25, 0x0

    .line 258
    .line 259
    :goto_15
    and-long v26, v2, v8

    .line 260
    .line 261
    cmp-long v16, v26, v20

    .line 262
    .line 263
    if-eqz v16, :cond_17

    .line 264
    .line 265
    if-eqz v0, :cond_17

    .line 266
    .line 267
    invoke-interface {v0}, Lcom/apple/android/music/model/CollectionItemView;->getTitle()Ljava/lang/String;

    .line 268
    .line 269
    .line 270
    move-result-object v16

    .line 271
    move-object/from16 v14, v25

    .line 272
    .line 273
    move/from16 v29, v15

    .line 274
    .line 275
    move v15, v5

    .line 276
    move v5, v7

    .line 277
    move/from16 v7, v19

    .line 278
    .line 279
    move-wide/from16 v18, v10

    .line 280
    .line 281
    move/from16 v10, v23

    .line 282
    .line 283
    move v11, v6

    .line 284
    move/from16 v6, v24

    .line 285
    .line 286
    move-wide/from16 v30, v8

    .line 287
    .line 288
    move/from16 v9, v29

    .line 289
    .line 290
    move/from16 v8, v22

    .line 291
    .line 292
    move-wide/from16 v22, v12

    .line 293
    .line 294
    move-object/from16 v12, v16

    .line 295
    .line 296
    move-object/from16 v13, v17

    .line 297
    .line 298
    :goto_16
    move-wide/from16 v16, v30

    .line 299
    .line 300
    goto :goto_17

    .line 301
    :cond_17
    move-object/from16 v14, v25

    .line 302
    .line 303
    move/from16 v29, v15

    .line 304
    .line 305
    move v15, v5

    .line 306
    move v5, v7

    .line 307
    move/from16 v7, v19

    .line 308
    .line 309
    move-wide/from16 v18, v10

    .line 310
    .line 311
    move/from16 v10, v23

    .line 312
    .line 313
    move v11, v6

    .line 314
    move/from16 v6, v24

    .line 315
    .line 316
    move-wide/from16 v30, v8

    .line 317
    .line 318
    move/from16 v9, v29

    .line 319
    .line 320
    move/from16 v8, v22

    .line 321
    .line 322
    move-wide/from16 v22, v12

    .line 323
    .line 324
    move-object/from16 v13, v17

    .line 325
    .line 326
    const/4 v12, 0x0

    .line 327
    goto :goto_16

    .line 328
    :cond_18
    move-wide/from16 v20, v4

    .line 329
    .line 330
    move v5, v7

    .line 331
    move v6, v5

    .line 332
    move v15, v6

    .line 333
    move-wide/from16 v16, v8

    .line 334
    .line 335
    move-wide/from16 v18, v10

    .line 336
    .line 337
    move-wide/from16 v22, v12

    .line 338
    .line 339
    const/4 v4, 0x0

    .line 340
    const/4 v12, 0x0

    .line 341
    const/4 v13, 0x0

    .line 342
    const/4 v14, 0x0

    .line 343
    move v8, v15

    .line 344
    move v9, v8

    .line 345
    move v10, v9

    .line 346
    move v11, v10

    .line 347
    :goto_17
    and-long v22, v2, v22

    .line 348
    .line 349
    cmp-long v22, v22, v20

    .line 350
    .line 351
    if-eqz v22, :cond_1a

    .line 352
    .line 353
    if-eqz v7, :cond_19

    .line 354
    .line 355
    const-string v13, ""

    .line 356
    .line 357
    :cond_19
    invoke-static {v13}, Landroid/text/Html;->fromHtml(Ljava/lang/String;)Landroid/text/Spanned;

    .line 358
    .line 359
    .line 360
    move-result-object v7

    .line 361
    goto :goto_18

    .line 362
    :cond_1a
    const/4 v7, 0x0

    .line 363
    :goto_18
    and-long v18, v2, v18

    .line 364
    .line 365
    cmp-long v13, v18, v20

    .line 366
    .line 367
    if-eqz v13, :cond_1c

    .line 368
    .line 369
    if-eqz v5, :cond_1b

    .line 370
    .line 371
    const-string v4, ""

    .line 372
    .line 373
    :cond_1b
    invoke-static {v4}, Landroid/text/Html;->fromHtml(Ljava/lang/String;)Landroid/text/Spanned;

    .line 374
    .line 375
    .line 376
    move-result-object v4

    .line 377
    goto :goto_19

    .line 378
    :cond_1c
    const/4 v4, 0x0

    .line 379
    :goto_19
    if-eqz v13, :cond_1f

    .line 380
    .line 381
    iget-object v5, v1, Lq8/Jd;->X:Landroid/widget/ImageView;

    .line 382
    .line 383
    invoke-virtual {v5, v6}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 384
    .line 385
    .line 386
    iget-object v5, v1, Lq8/Jd;->Y:Lcom/apple/android/music/common/views/TintableImageView;

    .line 387
    .line 388
    invoke-virtual {v5, v10}, Landroid/view/View;->setVisibility(I)V

    .line 389
    .line 390
    .line 391
    iget-object v5, v1, Lq8/Jd;->Z:Landroid/widget/ImageView;

    .line 392
    .line 393
    sget-object v6, Lq8/G0;->a:Ljava/text/DateFormat;

    .line 394
    .line 395
    invoke-virtual {v5, v8}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 396
    .line 397
    .line 398
    iget-object v5, v1, Lq8/Jd;->Z:Landroid/widget/ImageView;

    .line 399
    .line 400
    invoke-virtual {v5, v15}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 401
    .line 402
    .line 403
    iget-object v5, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 404
    .line 405
    invoke-interface {v5}, Landroidx/databinding/f;->p()Lq8/W2;

    .line 406
    .line 407
    .line 408
    iget-object v5, v1, Lq8/Jd;->b0:Lcom/apple/android/music/common/views/TintableImageView;

    .line 409
    .line 410
    invoke-virtual {v5, v14}, Lq/o;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 411
    .line 412
    .line 413
    iget-object v5, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 414
    .line 415
    invoke-interface {v5}, Landroidx/databinding/f;->p()Lq8/W2;

    .line 416
    .line 417
    .line 418
    iget-object v5, v1, Lq8/Jd;->b0:Lcom/apple/android/music/common/views/TintableImageView;

    .line 419
    .line 420
    instance-of v6, v0, Lcom/apple/android/music/model/CommonHeaderCollectionItem;

    .line 421
    .line 422
    if-eqz v6, :cond_1d

    .line 423
    .line 424
    move-object v6, v0

    .line 425
    check-cast v6, Lcom/apple/android/music/model/CommonHeaderCollectionItem;

    .line 426
    .line 427
    invoke-virtual {v6}, Lcom/apple/android/music/model/CommonHeaderCollectionItem;->isEnabled()Z

    .line 428
    .line 429
    .line 430
    move-result v6

    .line 431
    if-nez v6, :cond_1e

    .line 432
    .line 433
    invoke-virtual {v5}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 434
    .line 435
    .line 436
    move-result-object v6

    .line 437
    invoke-virtual {v6}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 438
    .line 439
    .line 440
    move-result-object v6

    .line 441
    const v8, 0x7f0603f2

    .line 442
    .line 443
    .line 444
    invoke-virtual {v6, v8}, Landroid/content/res/Resources;->getColor(I)I

    .line 445
    .line 446
    .line 447
    move-result v6

    .line 448
    invoke-virtual {v5, v6}, Lcom/apple/android/music/common/views/TintableImageView;->setTintColor(I)V

    .line 449
    .line 450
    .line 451
    goto :goto_1a

    .line 452
    :cond_1d
    invoke-interface {v0}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 453
    .line 454
    .line 455
    move-result v6

    .line 456
    if-nez v6, :cond_1e

    .line 457
    .line 458
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 459
    .line 460
    .line 461
    const v6, -0x10100a7

    .line 462
    .line 463
    .line 464
    filled-new-array {v6}, [I

    .line 465
    .line 466
    .line 467
    move-result-object v6

    .line 468
    const v8, 0x10100a7

    .line 469
    .line 470
    .line 471
    filled-new-array {v8}, [I

    .line 472
    .line 473
    .line 474
    move-result-object v8

    .line 475
    filled-new-array {v6, v8}, [[I

    .line 476
    .line 477
    .line 478
    move-result-object v6

    .line 479
    const v8, 0xffffff

    .line 480
    .line 481
    .line 482
    filled-new-array {v8, v8}, [I

    .line 483
    .line 484
    .line 485
    move-result-object v8

    .line 486
    new-instance v10, Landroid/content/res/ColorStateList;

    .line 487
    .line 488
    invoke-direct {v10, v6, v8}, Landroid/content/res/ColorStateList;-><init>([[I[I)V

    .line 489
    .line 490
    .line 491
    invoke-virtual {v5, v10}, Lcom/apple/android/music/common/views/TintableImageView;->setColorFilter(Landroid/content/res/ColorStateList;)V

    .line 492
    .line 493
    .line 494
    :cond_1e
    :goto_1a
    iget-object v5, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 495
    .line 496
    invoke-interface {v5}, Landroidx/databinding/f;->p()Lq8/W2;

    .line 497
    .line 498
    .line 499
    iget-object v5, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 500
    .line 501
    invoke-interface {v5}, Landroidx/databinding/f;->p()Lq8/W2;

    .line 502
    .line 503
    .line 504
    move-result-object v5

    .line 505
    iget-object v6, v1, Lq8/Jd;->d0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 506
    .line 507
    invoke-interface {v5, v6, v0}, Lq8/w0;->s(Landroid/widget/TextView;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 508
    .line 509
    .line 510
    iget-object v0, v1, Lq8/Jd;->e0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 511
    .line 512
    invoke-static {v0, v4}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 513
    .line 514
    .line 515
    iget-object v0, v1, Lq8/Jd;->e0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 516
    .line 517
    invoke-virtual {v0, v9}, Landroid/view/View;->setVisibility(I)V

    .line 518
    .line 519
    .line 520
    :cond_1f
    const-wide/16 v4, 0x20

    .line 521
    .line 522
    and-long/2addr v4, v2

    .line 523
    cmp-long v0, v4, v20

    .line 524
    .line 525
    if-eqz v0, :cond_20

    .line 526
    .line 527
    iget-object v0, v1, Lq8/Jd;->a0:Landroid/widget/LinearLayout;

    .line 528
    .line 529
    iget-object v4, v1, Lq8/Kd;->i0:LU8/b;

    .line 530
    .line 531
    invoke-virtual {v0, v4}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 532
    .line 533
    .line 534
    iget-object v0, v1, Lq8/Jd;->a0:Landroid/widget/LinearLayout;

    .line 535
    .line 536
    iget-object v4, v1, Lq8/Kd;->j0:LU8/c;

    .line 537
    .line 538
    invoke-virtual {v0, v4}, Landroid/view/View;->setOnLongClickListener(Landroid/view/View$OnLongClickListener;)V

    .line 539
    .line 540
    .line 541
    :cond_20
    if-eqz v22, :cond_21

    .line 542
    .line 543
    iget-object v0, v1, Lq8/Jd;->c0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 544
    .line 545
    invoke-static {v0, v7}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 546
    .line 547
    .line 548
    iget-object v0, v1, Lq8/Jd;->c0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 549
    .line 550
    invoke-virtual {v0, v11}, Landroid/view/View;->setVisibility(I)V

    .line 551
    .line 552
    .line 553
    :cond_21
    and-long v2, v2, v16

    .line 554
    .line 555
    cmp-long v0, v2, v20

    .line 556
    .line 557
    if-eqz v0, :cond_22

    .line 558
    .line 559
    iget-object v0, v1, Lq8/Jd;->d0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 560
    .line 561
    invoke-static {v0, v12}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 562
    .line 563
    .line 564
    :cond_22
    return-void

    .line 565
    :catchall_0
    move-exception v0

    .line 566
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 567
    throw v0
.end method

.method public final v()Z
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-wide v0, p0, Lq8/Kd;->k0:J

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
    const-wide/16 v0, 0x20

    .line 3
    .line 4
    :try_start_0
    iput-wide v0, p0, Lq8/Kd;->k0:J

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
