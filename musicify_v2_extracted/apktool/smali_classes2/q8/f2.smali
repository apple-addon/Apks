.class public final Lq8/f2;
.super Lq8/b1;
.source "MusicApp"

# interfaces
.implements LU8/c$a;
.implements LU8/b$a;


# instance fields
.field public final a0:Landroid/widget/LinearLayout;

.field public final b0:Lcom/apple/android/music/common/ConnectSharedContentImageView;

.field public final c0:Lcom/apple/android/music/common/views/CustomTextView;

.field public final d0:Lcom/apple/android/music/common/views/CustomTextView;

.field public final e0:LU8/c;

.field public final f0:LU8/b;

.field public g0:J


# direct methods
.method public constructor <init>(Landroidx/databinding/f;Landroid/view/View;)V
    .locals 5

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
    invoke-direct {p0, p1, p2, v2}, Landroidx/databinding/ViewDataBinding;-><init>(Ljava/lang/Object;Landroid/view/View;I)V

    .line 9
    .line 10
    .line 11
    const-wide/16 v3, -0x1

    .line 12
    .line 13
    iput-wide v3, p0, Lq8/f2;->g0:J

    .line 14
    .line 15
    const/4 p1, 0x0

    .line 16
    aget-object p1, v0, p1

    .line 17
    .line 18
    check-cast p1, Landroid/widget/LinearLayout;

    .line 19
    .line 20
    iput-object p1, p0, Lq8/f2;->a0:Landroid/widget/LinearLayout;

    .line 21
    .line 22
    invoke-virtual {p1, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 23
    .line 24
    .line 25
    aget-object p1, v0, v2

    .line 26
    .line 27
    check-cast p1, Lcom/apple/android/music/common/ConnectSharedContentImageView;

    .line 28
    .line 29
    iput-object p1, p0, Lq8/f2;->b0:Lcom/apple/android/music/common/ConnectSharedContentImageView;

    .line 30
    .line 31
    invoke-virtual {p1, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 32
    .line 33
    .line 34
    const/4 p1, 0x2

    .line 35
    aget-object v3, v0, p1

    .line 36
    .line 37
    check-cast v3, Lcom/apple/android/music/common/views/CustomTextView;

    .line 38
    .line 39
    iput-object v3, p0, Lq8/f2;->c0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 40
    .line 41
    invoke-virtual {v3, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 42
    .line 43
    .line 44
    const/4 v3, 0x3

    .line 45
    aget-object v0, v0, v3

    .line 46
    .line 47
    check-cast v0, Lcom/apple/android/music/common/views/CustomTextView;

    .line 48
    .line 49
    iput-object v0, p0, Lq8/f2;->d0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 50
    .line 51
    invoke-virtual {v0, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 52
    .line 53
    .line 54
    const v0, 0x7f0a02dc

    .line 55
    .line 56
    .line 57
    invoke-virtual {p2, v0, p0}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 58
    .line 59
    .line 60
    new-instance p2, LU8/c;

    .line 61
    .line 62
    invoke-direct {p2, p0, p1}, LU8/c;-><init>(LU8/c$a;I)V

    .line 63
    .line 64
    .line 65
    iput-object p2, p0, Lq8/f2;->e0:LU8/c;

    .line 66
    .line 67
    new-instance p1, LU8/b;

    .line 68
    .line 69
    invoke-direct {p1, p0, v2}, LU8/b;-><init>(LU8/b$a;I)V

    .line 70
    .line 71
    .line 72
    iput-object p1, p0, Lq8/f2;->f0:LU8/b;

    .line 73
    .line 74
    invoke-virtual {p0}, Lq8/f2;->x()V

    .line 75
    .line 76
    .line 77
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
    iget-wide p2, p0, Lq8/f2;->g0:J

    .line 11
    .line 12
    const-wide/16 v0, 0x1

    .line 13
    .line 14
    or-long/2addr p2, v0

    .line 15
    iput-wide p2, p0, Lq8/f2;->g0:J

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
    iget-wide p2, p0, Lq8/f2;->g0:J

    .line 28
    .line 29
    const-wide/16 v0, 0x8

    .line 30
    .line 31
    or-long/2addr p2, v0

    .line 32
    iput-wide p2, p0, Lq8/f2;->g0:J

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
    iget-wide p2, p0, Lq8/f2;->g0:J

    .line 45
    .line 46
    const-wide/16 v0, 0x10

    .line 47
    .line 48
    or-long/2addr p2, v0

    .line 49
    iput-wide p2, p0, Lq8/f2;->g0:J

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
    iget-wide p2, p0, Lq8/f2;->g0:J

    .line 62
    .line 63
    const-wide/16 v0, 0x20

    .line 64
    .line 65
    or-long/2addr p2, v0

    .line 66
    iput-wide p2, p0, Lq8/f2;->g0:J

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
    const/16 p3, 0x1a7

    .line 74
    .line 75
    if-ne p2, p3, :cond_5

    .line 76
    .line 77
    monitor-enter p0

    .line 78
    :try_start_4
    iget-wide p2, p0, Lq8/f2;->g0:J

    .line 79
    .line 80
    const-wide/16 v0, 0x40

    .line 81
    .line 82
    or-long/2addr p2, v0

    .line 83
    iput-wide p2, p0, Lq8/f2;->g0:J

    .line 84
    .line 85
    monitor-exit p0

    .line 86
    return p1

    .line 87
    :catchall_4
    move-exception p1

    .line 88
    monitor-exit p0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_4

    .line 89
    throw p1

    .line 90
    :cond_5
    :goto_0
    const/4 p0, 0x0

    .line 91
    return p0
.end method

.method public final a(Landroid/view/View;I)V
    .locals 1

    .line 1
    iget-object p2, p0, Lq8/b1;->Y:Lcom/apple/android/music/common/R0;

    .line 2
    .line 3
    iget v0, p0, Lq8/b1;->Z:I

    .line 4
    .line 5
    iget-object p0, p0, Lq8/b1;->X:Lcom/apple/android/music/model/CollectionItemView;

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
    iget-object v0, p0, Lq8/b1;->Y:Lcom/apple/android/music/common/R0;

    .line 2
    .line 3
    iget v1, p0, Lq8/b1;->Z:I

    .line 4
    .line 5
    iget-object p0, p0, Lq8/b1;->X:Lcom/apple/android/music/model/CollectionItemView;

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
    iput p1, p0, Lq8/b1;->Z:I

    .line 13
    .line 14
    monitor-enter p0

    .line 15
    :try_start_0
    iget-wide p1, p0, Lq8/f2;->g0:J

    .line 16
    .line 17
    const-wide/16 v2, 0x2

    .line 18
    .line 19
    or-long/2addr p1, v2

    .line 20
    iput-wide p1, p0, Lq8/f2;->g0:J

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
    const/16 v1, 0x5f

    .line 34
    .line 35
    if-ne v1, p1, :cond_1

    .line 36
    .line 37
    check-cast p2, Lcom/apple/android/music/common/R0;

    .line 38
    .line 39
    iput-object p2, p0, Lq8/b1;->Y:Lcom/apple/android/music/common/R0;

    .line 40
    .line 41
    monitor-enter p0

    .line 42
    :try_start_2
    iget-wide p1, p0, Lq8/f2;->g0:J

    .line 43
    .line 44
    const-wide/16 v2, 0x4

    .line 45
    .line 46
    or-long/2addr p1, v2

    .line 47
    iput-wide p1, p0, Lq8/f2;->g0:J

    .line 48
    .line 49
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 50
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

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
    const/4 v1, 0x0

    .line 61
    const/16 v2, 0x5c

    .line 62
    .line 63
    if-ne v2, p1, :cond_2

    .line 64
    .line 65
    check-cast p2, Lcom/apple/android/music/model/CollectionItemView;

    .line 66
    .line 67
    invoke-virtual {p0, v1, p2}, Landroidx/databinding/ViewDataBinding;->n0(ILandroidx/databinding/h;)V

    .line 68
    .line 69
    .line 70
    iput-object p2, p0, Lq8/b1;->X:Lcom/apple/android/music/model/CollectionItemView;

    .line 71
    .line 72
    monitor-enter p0

    .line 73
    :try_start_4
    iget-wide p1, p0, Lq8/f2;->g0:J

    .line 74
    .line 75
    const-wide/16 v3, 0x1

    .line 76
    .line 77
    or-long/2addr p1, v3

    .line 78
    iput-wide p1, p0, Lq8/f2;->g0:J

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
    .locals 26

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v2, v1, Lq8/f2;->g0:J

    .line 5
    .line 6
    const-wide/16 v4, 0x0

    .line 7
    .line 8
    iput-wide v4, v1, Lq8/f2;->g0:J

    .line 9
    .line 10
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    iget-object v9, v1, Lq8/b1;->X:Lcom/apple/android/music/model/CollectionItemView;

    .line 12
    .line 13
    const-wide/16 v6, 0xf9

    .line 14
    .line 15
    and-long/2addr v6, v2

    .line 16
    cmp-long v0, v6, v4

    .line 17
    .line 18
    const-wide/16 v17, 0xb1

    .line 19
    .line 20
    const-wide/16 v6, 0x81

    .line 21
    .line 22
    const-wide/16 v10, 0x89

    .line 23
    .line 24
    const-wide/16 v19, 0xc1

    .line 25
    .line 26
    const/4 v8, 0x0

    .line 27
    const/4 v12, 0x0

    .line 28
    const/4 v13, 0x0

    .line 29
    if-eqz v0, :cond_a

    .line 30
    .line 31
    and-long v14, v2, v19

    .line 32
    .line 33
    cmp-long v0, v14, v4

    .line 34
    .line 35
    if-eqz v0, :cond_5

    .line 36
    .line 37
    if-eqz v9, :cond_0

    .line 38
    .line 39
    invoke-interface {v9}, Lcom/apple/android/music/model/CollectionItemView;->getSubTitle()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v14

    .line 43
    goto :goto_0

    .line 44
    :cond_0
    move-object v14, v8

    .line 45
    :goto_0
    if-eqz v14, :cond_1

    .line 46
    .line 47
    const/4 v15, 0x1

    .line 48
    goto :goto_1

    .line 49
    :cond_1
    move v15, v12

    .line 50
    :goto_1
    if-eqz v0, :cond_3

    .line 51
    .line 52
    if-eqz v15, :cond_2

    .line 53
    .line 54
    const-wide/16 v21, 0x200

    .line 55
    .line 56
    :goto_2
    or-long v2, v2, v21

    .line 57
    .line 58
    goto :goto_3

    .line 59
    :cond_2
    const-wide/16 v21, 0x100

    .line 60
    .line 61
    goto :goto_2

    .line 62
    :cond_3
    :goto_3
    if-eqz v15, :cond_4

    .line 63
    .line 64
    goto :goto_4

    .line 65
    :cond_4
    const/16 v0, 0x8

    .line 66
    .line 67
    goto :goto_5

    .line 68
    :cond_5
    move-object v14, v8

    .line 69
    :goto_4
    move v0, v12

    .line 70
    :goto_5
    and-long v15, v2, v10

    .line 71
    .line 72
    cmp-long v15, v15, v4

    .line 73
    .line 74
    if-eqz v15, :cond_6

    .line 75
    .line 76
    if-eqz v9, :cond_6

    .line 77
    .line 78
    invoke-interface {v9}, Lcom/apple/android/music/model/CollectionItemView;->getImageUrl()Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object v15

    .line 82
    goto :goto_6

    .line 83
    :cond_6
    move-object v15, v8

    .line 84
    :goto_6
    and-long v21, v2, v6

    .line 85
    .line 86
    cmp-long v16, v21, v4

    .line 87
    .line 88
    if-eqz v16, :cond_8

    .line 89
    .line 90
    if-eqz v9, :cond_7

    .line 91
    .line 92
    invoke-interface {v9}, Lcom/apple/android/music/model/CollectionItemView;->getBackgroundColor()I

    .line 93
    .line 94
    .line 95
    move-result v13

    .line 96
    invoke-interface {v9}, Lcom/apple/android/music/model/CollectionItemView;->getImageAspectRatio()F

    .line 97
    .line 98
    .line 99
    move-result v16

    .line 100
    :goto_7
    move-wide/from16 v21, v4

    .line 101
    .line 102
    goto :goto_8

    .line 103
    :cond_7
    move/from16 v16, v13

    .line 104
    .line 105
    move v13, v12

    .line 106
    goto :goto_7

    .line 107
    :goto_8
    iget-object v4, v1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 108
    .line 109
    invoke-virtual {v4}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 110
    .line 111
    .line 112
    move-result-object v4

    .line 113
    invoke-static {v4, v9}, Lq8/s2;->H(Landroid/content/Context;Lcom/apple/android/music/model/CollectionItemView;)Ljava/lang/String;

    .line 114
    .line 115
    .line 116
    move-result-object v4

    .line 117
    goto :goto_9

    .line 118
    :cond_8
    move-wide/from16 v21, v4

    .line 119
    .line 120
    move-object v4, v8

    .line 121
    move/from16 v16, v13

    .line 122
    .line 123
    move v13, v12

    .line 124
    :goto_9
    and-long v23, v2, v17

    .line 125
    .line 126
    cmp-long v5, v23, v21

    .line 127
    .line 128
    if-eqz v5, :cond_9

    .line 129
    .line 130
    if-eqz v9, :cond_9

    .line 131
    .line 132
    invoke-interface {v9}, Lcom/apple/android/music/model/CollectionItemView;->isExplicit()Z

    .line 133
    .line 134
    .line 135
    move-result v12

    .line 136
    invoke-interface {v9}, Lcom/apple/android/music/model/CollectionItemView;->getTitle()Ljava/lang/String;

    .line 137
    .line 138
    .line 139
    move-result-object v8

    .line 140
    :cond_9
    move v5, v12

    .line 141
    move v12, v13

    .line 142
    move v13, v0

    .line 143
    move-object v0, v8

    .line 144
    move-object v8, v4

    .line 145
    move-object v4, v14

    .line 146
    move/from16 v14, v16

    .line 147
    .line 148
    goto :goto_a

    .line 149
    :cond_a
    move-wide/from16 v21, v4

    .line 150
    .line 151
    move-object v0, v8

    .line 152
    move-object v4, v0

    .line 153
    move-object v15, v4

    .line 154
    move v5, v12

    .line 155
    move v14, v13

    .line 156
    move v13, v5

    .line 157
    :goto_a
    and-long/2addr v6, v2

    .line 158
    cmp-long v6, v6, v21

    .line 159
    .line 160
    if-eqz v6, :cond_c

    .line 161
    .line 162
    sget v6, Landroidx/databinding/ViewDataBinding;->L:I

    .line 163
    .line 164
    const/4 v7, 0x4

    .line 165
    if-lt v6, v7, :cond_b

    .line 166
    .line 167
    iget-object v6, v1, Lq8/f2;->a0:Landroid/widget/LinearLayout;

    .line 168
    .line 169
    invoke-virtual {v6, v8}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 170
    .line 171
    .line 172
    :cond_b
    iget-object v6, v1, Lq8/f2;->b0:Lcom/apple/android/music/common/ConnectSharedContentImageView;

    .line 173
    .line 174
    invoke-virtual {v6, v14}, Lcom/apple/android/music/common/ConnectSharedContentImageView;->setAspectRatio(F)V

    .line 175
    .line 176
    .line 177
    iget-object v6, v1, Lq8/f2;->b0:Lcom/apple/android/music/common/ConnectSharedContentImageView;

    .line 178
    .line 179
    new-instance v7, Landroid/graphics/drawable/ColorDrawable;

    .line 180
    .line 181
    invoke-direct {v7, v12}, Landroid/graphics/drawable/ColorDrawable;-><init>(I)V

    .line 182
    .line 183
    .line 184
    invoke-virtual {v6, v7}, Landroid/view/View;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 185
    .line 186
    .line 187
    iget-object v6, v1, Lq8/f2;->c0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 188
    .line 189
    invoke-static {v6, v9}, Lq8/G0;->w(Landroid/widget/TextView;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 190
    .line 191
    .line 192
    iget-object v6, v1, Lq8/f2;->c0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 193
    .line 194
    invoke-static {v6, v9}, Lq8/G0;->t(Landroid/widget/TextView;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 195
    .line 196
    .line 197
    :cond_c
    const-wide/16 v6, 0x80

    .line 198
    .line 199
    and-long/2addr v6, v2

    .line 200
    cmp-long v6, v6, v21

    .line 201
    .line 202
    if-eqz v6, :cond_d

    .line 203
    .line 204
    iget-object v6, v1, Lq8/f2;->a0:Landroid/widget/LinearLayout;

    .line 205
    .line 206
    iget-object v7, v1, Lq8/f2;->f0:LU8/b;

    .line 207
    .line 208
    invoke-virtual {v6, v7}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 209
    .line 210
    .line 211
    iget-object v6, v1, Lq8/f2;->a0:Landroid/widget/LinearLayout;

    .line 212
    .line 213
    iget-object v7, v1, Lq8/f2;->e0:LU8/c;

    .line 214
    .line 215
    invoke-virtual {v6, v7}, Landroid/view/View;->setOnLongClickListener(Landroid/view/View$OnLongClickListener;)V

    .line 216
    .line 217
    .line 218
    :cond_d
    and-long v6, v2, v10

    .line 219
    .line 220
    cmp-long v6, v6, v21

    .line 221
    .line 222
    if-eqz v6, :cond_e

    .line 223
    .line 224
    iget-object v6, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 225
    .line 226
    check-cast v6, Lq8/w0;

    .line 227
    .line 228
    iget-object v7, v1, Lq8/f2;->b0:Lcom/apple/android/music/common/ConnectSharedContentImageView;

    .line 229
    .line 230
    move v12, v13

    .line 231
    const/4 v13, 0x0

    .line 232
    const/4 v14, 0x0

    .line 233
    const/4 v10, 0x0

    .line 234
    const/4 v11, 0x0

    .line 235
    move v8, v12

    .line 236
    const/4 v12, 0x0

    .line 237
    move/from16 v16, v8

    .line 238
    .line 239
    move-object v8, v15

    .line 240
    const/4 v15, 0x0

    .line 241
    move/from16 v23, v16

    .line 242
    .line 243
    const/16 v16, 0x0

    .line 244
    .line 245
    move-wide/from16 v24, v2

    .line 246
    .line 247
    move/from16 v2, v23

    .line 248
    .line 249
    invoke-static/range {v6 .. v16}, Lq8/G0;->m(Lq8/w0;Landroid/view/View;Ljava/lang/String;Lcom/apple/android/music/model/CollectionItemView;Lj7/a;Lcom/apple/android/music/i0;[Ljava/lang/String;Ljava/lang/Integer;Lq8/G0$c;FLcom/apple/android/music/model/ArtworkVariantType;)V

    .line 250
    .line 251
    .line 252
    goto :goto_b

    .line 253
    :cond_e
    move-wide/from16 v24, v2

    .line 254
    .line 255
    move v2, v13

    .line 256
    :goto_b
    const-wide/16 v6, 0x91

    .line 257
    .line 258
    and-long v6, v24, v6

    .line 259
    .line 260
    cmp-long v3, v6, v21

    .line 261
    .line 262
    if-eqz v3, :cond_f

    .line 263
    .line 264
    iget-object v3, v1, Lq8/f2;->c0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 265
    .line 266
    invoke-static {v3, v0}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 267
    .line 268
    .line 269
    :cond_f
    and-long v6, v24, v17

    .line 270
    .line 271
    cmp-long v3, v6, v21

    .line 272
    .line 273
    if-eqz v3, :cond_10

    .line 274
    .line 275
    iget-object v3, v1, Lq8/f2;->c0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 276
    .line 277
    invoke-static {v3, v5, v0}, Lq8/T1;->b(Lcom/apple/android/music/common/views/CustomTextView;ZLjava/lang/CharSequence;)V

    .line 278
    .line 279
    .line 280
    :cond_10
    and-long v5, v24, v19

    .line 281
    .line 282
    cmp-long v0, v5, v21

    .line 283
    .line 284
    if-eqz v0, :cond_11

    .line 285
    .line 286
    iget-object v0, v1, Lq8/f2;->d0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 287
    .line 288
    invoke-static {v0, v4}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 289
    .line 290
    .line 291
    iget-object v0, v1, Lq8/f2;->d0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 292
    .line 293
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 294
    .line 295
    .line 296
    :cond_11
    return-void

    .line 297
    :catchall_0
    move-exception v0

    .line 298
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 299
    throw v0
.end method

.method public final v()Z
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-wide v0, p0, Lq8/f2;->g0:J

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
    iput-wide v0, p0, Lq8/f2;->g0:J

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
