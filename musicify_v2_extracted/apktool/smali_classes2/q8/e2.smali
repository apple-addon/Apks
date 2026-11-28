.class public final Lq8/e2;
.super Lq8/d2;
.source "MusicApp"

# interfaces
.implements LU8/c$a;
.implements LU8/b$a;


# instance fields
.field public final c0:Landroid/widget/FrameLayout;

.field public final d0:Lcom/apple/android/music/common/views/CustomTextView;

.field public final e0:LU8/c;

.field public final f0:LU8/b;

.field public g0:J


# direct methods
.method public constructor <init>(Landroidx/databinding/f;Landroid/view/View;)V
    .locals 7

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
    check-cast v3, Lcom/apple/android/music/common/CustomImageView;

    .line 11
    .line 12
    const/4 v4, 0x2

    .line 13
    aget-object v5, v0, v4

    .line 14
    .line 15
    check-cast v5, Lcom/apple/android/music/common/views/CustomTextView;

    .line 16
    .line 17
    invoke-direct {p0, p1, p2, v3, v5}, Lq8/d2;-><init>(Landroidx/databinding/f;Landroid/view/View;Lcom/apple/android/music/common/CustomImageView;Lcom/apple/android/music/common/views/CustomTextView;)V

    .line 18
    .line 19
    .line 20
    const-wide/16 v5, -0x1

    .line 21
    .line 22
    iput-wide v5, p0, Lq8/e2;->g0:J

    .line 23
    .line 24
    iget-object p1, p0, Lq8/d2;->X:Lcom/apple/android/music/common/CustomImageView;

    .line 25
    .line 26
    invoke-virtual {p1, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 27
    .line 28
    .line 29
    const/4 p1, 0x0

    .line 30
    aget-object p1, v0, p1

    .line 31
    .line 32
    check-cast p1, Landroid/widget/FrameLayout;

    .line 33
    .line 34
    iput-object p1, p0, Lq8/e2;->c0:Landroid/widget/FrameLayout;

    .line 35
    .line 36
    invoke-virtual {p1, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 37
    .line 38
    .line 39
    const/4 p1, 0x3

    .line 40
    aget-object p1, v0, p1

    .line 41
    .line 42
    check-cast p1, Lcom/apple/android/music/common/views/CustomTextView;

    .line 43
    .line 44
    iput-object p1, p0, Lq8/e2;->d0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 45
    .line 46
    invoke-virtual {p1, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 47
    .line 48
    .line 49
    iget-object p1, p0, Lq8/d2;->Y:Lcom/apple/android/music/common/views/CustomTextView;

    .line 50
    .line 51
    invoke-virtual {p1, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 52
    .line 53
    .line 54
    const p1, 0x7f0a02dc

    .line 55
    .line 56
    .line 57
    invoke-virtual {p2, p1, p0}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 58
    .line 59
    .line 60
    new-instance p1, LU8/c;

    .line 61
    .line 62
    invoke-direct {p1, p0, v4}, LU8/c;-><init>(LU8/c$a;I)V

    .line 63
    .line 64
    .line 65
    iput-object p1, p0, Lq8/e2;->e0:LU8/c;

    .line 66
    .line 67
    new-instance p1, LU8/b;

    .line 68
    .line 69
    invoke-direct {p1, p0, v2}, LU8/b;-><init>(LU8/b$a;I)V

    .line 70
    .line 71
    .line 72
    iput-object p1, p0, Lq8/e2;->f0:LU8/b;

    .line 73
    .line 74
    invoke-virtual {p0}, Lq8/e2;->x()V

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
    iget-wide p2, p0, Lq8/e2;->g0:J

    .line 11
    .line 12
    const-wide/16 v0, 0x1

    .line 13
    .line 14
    or-long/2addr p2, v0

    .line 15
    iput-wide p2, p0, Lq8/e2;->g0:J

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
    iget-wide p2, p0, Lq8/e2;->g0:J

    .line 28
    .line 29
    const-wide/16 v0, 0x8

    .line 30
    .line 31
    or-long/2addr p2, v0

    .line 32
    iput-wide p2, p0, Lq8/e2;->g0:J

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
    iget-wide p2, p0, Lq8/e2;->g0:J

    .line 45
    .line 46
    const-wide/16 v0, 0x10

    .line 47
    .line 48
    or-long/2addr p2, v0

    .line 49
    iput-wide p2, p0, Lq8/e2;->g0:J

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
    iget-wide p2, p0, Lq8/e2;->g0:J

    .line 62
    .line 63
    const-wide/16 v0, 0x20

    .line 64
    .line 65
    or-long/2addr p2, v0

    .line 66
    iput-wide p2, p0, Lq8/e2;->g0:J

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
    const/16 p3, 0x6c

    .line 74
    .line 75
    if-ne p2, p3, :cond_5

    .line 76
    .line 77
    monitor-enter p0

    .line 78
    :try_start_4
    iget-wide p2, p0, Lq8/e2;->g0:J

    .line 79
    .line 80
    const-wide/16 v0, 0x40

    .line 81
    .line 82
    or-long/2addr p2, v0

    .line 83
    iput-wide p2, p0, Lq8/e2;->g0:J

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
    iget-object p2, p0, Lq8/d2;->a0:Lcom/apple/android/music/common/R0;

    .line 2
    .line 3
    iget v0, p0, Lq8/d2;->b0:I

    .line 4
    .line 5
    iget-object p0, p0, Lq8/d2;->Z:Lcom/apple/android/music/model/CollectionItemView;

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
    iget-object v0, p0, Lq8/d2;->a0:Lcom/apple/android/music/common/R0;

    .line 2
    .line 3
    iget v1, p0, Lq8/d2;->b0:I

    .line 4
    .line 5
    iget-object p0, p0, Lq8/d2;->Z:Lcom/apple/android/music/model/CollectionItemView;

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
    iput p1, p0, Lq8/d2;->b0:I

    .line 13
    .line 14
    monitor-enter p0

    .line 15
    :try_start_0
    iget-wide p1, p0, Lq8/e2;->g0:J

    .line 16
    .line 17
    const-wide/16 v2, 0x2

    .line 18
    .line 19
    or-long/2addr p1, v2

    .line 20
    iput-wide p1, p0, Lq8/e2;->g0:J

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
    iput-object p2, p0, Lq8/d2;->a0:Lcom/apple/android/music/common/R0;

    .line 40
    .line 41
    monitor-enter p0

    .line 42
    :try_start_2
    iget-wide p1, p0, Lq8/e2;->g0:J

    .line 43
    .line 44
    const-wide/16 v2, 0x4

    .line 45
    .line 46
    or-long/2addr p1, v2

    .line 47
    iput-wide p1, p0, Lq8/e2;->g0:J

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
    iput-object p2, p0, Lq8/d2;->Z:Lcom/apple/android/music/model/CollectionItemView;

    .line 71
    .line 72
    monitor-enter p0

    .line 73
    :try_start_4
    iget-wide p1, p0, Lq8/e2;->g0:J

    .line 74
    .line 75
    const-wide/16 v3, 0x1

    .line 76
    .line 77
    or-long/2addr p1, v3

    .line 78
    iput-wide p1, p0, Lq8/e2;->g0:J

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
    .locals 35

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v2, v1, Lq8/e2;->g0:J

    .line 5
    .line 6
    const-wide/16 v4, 0x0

    .line 7
    .line 8
    iput-wide v4, v1, Lq8/e2;->g0:J

    .line 9
    .line 10
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    iget-object v0, v1, Lq8/d2;->Z:Lcom/apple/android/music/model/CollectionItemView;

    .line 12
    .line 13
    const-wide/16 v6, 0xf9

    .line 14
    .line 15
    and-long/2addr v6, v2

    .line 16
    cmp-long v6, v6, v4

    .line 17
    .line 18
    const-wide/16 v7, 0x81

    .line 19
    .line 20
    const-wide/16 v9, 0x91

    .line 21
    .line 22
    const-wide/16 v11, 0x89

    .line 23
    .line 24
    const-wide/16 v13, 0x200

    .line 25
    .line 26
    const-wide/16 v15, 0xe1

    .line 27
    .line 28
    const/16 v17, 0x0

    .line 29
    .line 30
    const/16 v18, 0x0

    .line 31
    .line 32
    const/16 v19, 0x0

    .line 33
    .line 34
    if-eqz v6, :cond_9

    .line 35
    .line 36
    and-long v20, v2, v15

    .line 37
    .line 38
    cmp-long v6, v20, v4

    .line 39
    .line 40
    if-eqz v6, :cond_3

    .line 41
    .line 42
    if-eqz v0, :cond_0

    .line 43
    .line 44
    invoke-interface {v0}, Lcom/apple/android/music/model/CollectionItemView;->getSubTitle()Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v20

    .line 48
    goto :goto_0

    .line 49
    :cond_0
    move-object/from16 v20, v18

    .line 50
    .line 51
    :goto_0
    if-nez v20, :cond_1

    .line 52
    .line 53
    const/16 v17, 0x1

    .line 54
    .line 55
    :cond_1
    if-eqz v6, :cond_4

    .line 56
    .line 57
    if-eqz v17, :cond_2

    .line 58
    .line 59
    or-long/2addr v2, v13

    .line 60
    goto :goto_1

    .line 61
    :cond_2
    const-wide/16 v21, 0x100

    .line 62
    .line 63
    or-long v2, v2, v21

    .line 64
    .line 65
    goto :goto_1

    .line 66
    :cond_3
    move-object/from16 v20, v18

    .line 67
    .line 68
    :cond_4
    :goto_1
    and-long v21, v2, v11

    .line 69
    .line 70
    cmp-long v6, v21, v4

    .line 71
    .line 72
    if-eqz v6, :cond_5

    .line 73
    .line 74
    if-eqz v0, :cond_5

    .line 75
    .line 76
    invoke-interface {v0}, Lcom/apple/android/music/model/CollectionItemView;->getImageUrl()Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object v6

    .line 80
    goto :goto_2

    .line 81
    :cond_5
    move-object/from16 v6, v18

    .line 82
    .line 83
    :goto_2
    and-long v21, v2, v9

    .line 84
    .line 85
    cmp-long v21, v21, v4

    .line 86
    .line 87
    if-eqz v21, :cond_6

    .line 88
    .line 89
    if-eqz v0, :cond_6

    .line 90
    .line 91
    invoke-interface {v0}, Lcom/apple/android/music/model/CollectionItemView;->getTitle()Ljava/lang/String;

    .line 92
    .line 93
    .line 94
    move-result-object v21

    .line 95
    goto :goto_3

    .line 96
    :cond_6
    move-object/from16 v21, v18

    .line 97
    .line 98
    :goto_3
    and-long v22, v2, v7

    .line 99
    .line 100
    cmp-long v22, v22, v4

    .line 101
    .line 102
    if-eqz v22, :cond_8

    .line 103
    .line 104
    move-wide/from16 v22, v4

    .line 105
    .line 106
    iget-object v4, v1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 107
    .line 108
    invoke-virtual {v4}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 109
    .line 110
    .line 111
    move-result-object v4

    .line 112
    invoke-static {v4, v0}, Lq8/s2;->H(Landroid/content/Context;Lcom/apple/android/music/model/CollectionItemView;)Ljava/lang/String;

    .line 113
    .line 114
    .line 115
    move-result-object v4

    .line 116
    if-eqz v0, :cond_7

    .line 117
    .line 118
    invoke-interface {v0}, Lcom/apple/android/music/model/CollectionItemView;->getImageAspectRatio()F

    .line 119
    .line 120
    .line 121
    move-result v19

    .line 122
    :cond_7
    move-object/from16 v26, v6

    .line 123
    .line 124
    :goto_4
    move/from16 v5, v19

    .line 125
    .line 126
    move-object/from16 v6, v21

    .line 127
    .line 128
    goto :goto_5

    .line 129
    :cond_8
    move-wide/from16 v22, v4

    .line 130
    .line 131
    move-object/from16 v26, v6

    .line 132
    .line 133
    move-object/from16 v4, v18

    .line 134
    .line 135
    goto :goto_4

    .line 136
    :cond_9
    move-wide/from16 v22, v4

    .line 137
    .line 138
    move-object/from16 v4, v18

    .line 139
    .line 140
    move-object v6, v4

    .line 141
    move-object/from16 v20, v6

    .line 142
    .line 143
    move-object/from16 v26, v20

    .line 144
    .line 145
    move/from16 v5, v19

    .line 146
    .line 147
    :goto_5
    and-long/2addr v13, v2

    .line 148
    cmp-long v13, v13, v22

    .line 149
    .line 150
    if-eqz v13, :cond_a

    .line 151
    .line 152
    if-eqz v0, :cond_a

    .line 153
    .line 154
    invoke-interface {v0}, Lcom/apple/android/music/model/CollectionItemView;->getDescription()Ljava/lang/String;

    .line 155
    .line 156
    .line 157
    move-result-object v0

    .line 158
    goto :goto_6

    .line 159
    :cond_a
    move-object/from16 v0, v18

    .line 160
    .line 161
    :goto_6
    and-long v13, v2, v15

    .line 162
    .line 163
    cmp-long v13, v13, v22

    .line 164
    .line 165
    if-eqz v13, :cond_c

    .line 166
    .line 167
    if-eqz v17, :cond_b

    .line 168
    .line 169
    move-object/from16 v18, v0

    .line 170
    .line 171
    goto :goto_7

    .line 172
    :cond_b
    move-object/from16 v18, v20

    .line 173
    .line 174
    :cond_c
    :goto_7
    move-object/from16 v0, v18

    .line 175
    .line 176
    and-long/2addr v7, v2

    .line 177
    cmp-long v7, v7, v22

    .line 178
    .line 179
    if-eqz v7, :cond_d

    .line 180
    .line 181
    iget-object v7, v1, Lq8/d2;->X:Lcom/apple/android/music/common/CustomImageView;

    .line 182
    .line 183
    invoke-virtual {v7, v5}, Lcom/apple/android/music/common/CustomImageView;->setAspectRatio(F)V

    .line 184
    .line 185
    .line 186
    sget v5, Landroidx/databinding/ViewDataBinding;->L:I

    .line 187
    .line 188
    const/4 v7, 0x4

    .line 189
    if-lt v5, v7, :cond_d

    .line 190
    .line 191
    iget-object v5, v1, Lq8/e2;->c0:Landroid/widget/FrameLayout;

    .line 192
    .line 193
    invoke-virtual {v5, v4}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 194
    .line 195
    .line 196
    :cond_d
    and-long v4, v2, v11

    .line 197
    .line 198
    cmp-long v4, v4, v22

    .line 199
    .line 200
    if-eqz v4, :cond_e

    .line 201
    .line 202
    iget-object v4, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 203
    .line 204
    move-object/from16 v24, v4

    .line 205
    .line 206
    check-cast v24, Lq8/w0;

    .line 207
    .line 208
    iget-object v4, v1, Lq8/d2;->X:Lcom/apple/android/music/common/CustomImageView;

    .line 209
    .line 210
    const/16 v31, 0x0

    .line 211
    .line 212
    const/16 v32, 0x0

    .line 213
    .line 214
    const/16 v27, 0x0

    .line 215
    .line 216
    const/16 v28, 0x0

    .line 217
    .line 218
    const/16 v29, 0x0

    .line 219
    .line 220
    const/16 v30, 0x0

    .line 221
    .line 222
    const/16 v33, 0x0

    .line 223
    .line 224
    const/16 v34, 0x0

    .line 225
    .line 226
    move-object/from16 v25, v4

    .line 227
    .line 228
    invoke-static/range {v24 .. v34}, Lq8/G0;->m(Lq8/w0;Landroid/view/View;Ljava/lang/String;Lcom/apple/android/music/model/CollectionItemView;Lj7/a;Lcom/apple/android/music/i0;[Ljava/lang/String;Ljava/lang/Integer;Lq8/G0$c;FLcom/apple/android/music/model/ArtworkVariantType;)V

    .line 229
    .line 230
    .line 231
    :cond_e
    const-wide/16 v4, 0x80

    .line 232
    .line 233
    and-long/2addr v4, v2

    .line 234
    cmp-long v4, v4, v22

    .line 235
    .line 236
    if-eqz v4, :cond_f

    .line 237
    .line 238
    iget-object v4, v1, Lq8/e2;->c0:Landroid/widget/FrameLayout;

    .line 239
    .line 240
    iget-object v5, v1, Lq8/e2;->f0:LU8/b;

    .line 241
    .line 242
    invoke-virtual {v4, v5}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 243
    .line 244
    .line 245
    iget-object v4, v1, Lq8/e2;->c0:Landroid/widget/FrameLayout;

    .line 246
    .line 247
    iget-object v5, v1, Lq8/e2;->e0:LU8/c;

    .line 248
    .line 249
    invoke-virtual {v4, v5}, Landroid/view/View;->setOnLongClickListener(Landroid/view/View$OnLongClickListener;)V

    .line 250
    .line 251
    .line 252
    :cond_f
    if-eqz v13, :cond_10

    .line 253
    .line 254
    iget-object v4, v1, Lq8/e2;->d0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 255
    .line 256
    invoke-static {v4, v0}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 257
    .line 258
    .line 259
    :cond_10
    and-long/2addr v2, v9

    .line 260
    cmp-long v0, v2, v22

    .line 261
    .line 262
    if-eqz v0, :cond_11

    .line 263
    .line 264
    iget-object v0, v1, Lq8/d2;->Y:Lcom/apple/android/music/common/views/CustomTextView;

    .line 265
    .line 266
    invoke-static {v0, v6}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 267
    .line 268
    .line 269
    :cond_11
    return-void

    .line 270
    :catchall_0
    move-exception v0

    .line 271
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 272
    throw v0
.end method

.method public final v()Z
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-wide v0, p0, Lq8/e2;->g0:J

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
    iput-wide v0, p0, Lq8/e2;->g0:J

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
