.class public final Lq8/J7;
.super Lq8/I7;
.source "MusicApp"

# interfaces
.implements LU8/b$a;
.implements LU8/c$a;


# instance fields
.field public final c0:Landroid/widget/LinearLayout;

.field public final d0:Landroid/widget/ImageView;

.field public final e0:Lcom/apple/android/music/common/CustomImageView;

.field public final f0:Lcom/apple/android/music/common/views/CustomTextView;

.field public final g0:LU8/b;

.field public final h0:LU8/c;

.field public i0:J


# direct methods
.method public constructor <init>(Landroidx/databinding/f;Landroid/view/View;)V
    .locals 4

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
    const/4 v2, 0x4

    .line 8
    aget-object v2, v0, v2

    .line 9
    .line 10
    check-cast v2, Landroid/view/View;

    .line 11
    .line 12
    invoke-direct {p0, p1, p2, v2}, Lq8/I7;-><init>(Landroidx/databinding/f;Landroid/view/View;Landroid/view/View;)V

    .line 13
    .line 14
    .line 15
    const-wide/16 v2, -0x1

    .line 16
    .line 17
    iput-wide v2, p0, Lq8/J7;->i0:J

    .line 18
    .line 19
    iget-object p1, p0, Lq8/I7;->X:Landroid/view/View;

    .line 20
    .line 21
    invoke-virtual {p1, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 22
    .line 23
    .line 24
    const/4 p1, 0x0

    .line 25
    aget-object p1, v0, p1

    .line 26
    .line 27
    check-cast p1, Landroid/widget/LinearLayout;

    .line 28
    .line 29
    iput-object p1, p0, Lq8/J7;->c0:Landroid/widget/LinearLayout;

    .line 30
    .line 31
    invoke-virtual {p1, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 32
    .line 33
    .line 34
    const/4 p1, 0x1

    .line 35
    aget-object v2, v0, p1

    .line 36
    .line 37
    check-cast v2, Landroid/widget/ImageView;

    .line 38
    .line 39
    iput-object v2, p0, Lq8/J7;->d0:Landroid/widget/ImageView;

    .line 40
    .line 41
    invoke-virtual {v2, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 42
    .line 43
    .line 44
    const/4 v2, 0x2

    .line 45
    aget-object v3, v0, v2

    .line 46
    .line 47
    check-cast v3, Lcom/apple/android/music/common/CustomImageView;

    .line 48
    .line 49
    iput-object v3, p0, Lq8/J7;->e0:Lcom/apple/android/music/common/CustomImageView;

    .line 50
    .line 51
    invoke-virtual {v3, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 52
    .line 53
    .line 54
    const/4 v3, 0x3

    .line 55
    aget-object v0, v0, v3

    .line 56
    .line 57
    check-cast v0, Lcom/apple/android/music/common/views/CustomTextView;

    .line 58
    .line 59
    iput-object v0, p0, Lq8/J7;->f0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 60
    .line 61
    invoke-virtual {v0, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 62
    .line 63
    .line 64
    const v0, 0x7f0a02dc

    .line 65
    .line 66
    .line 67
    invoke-virtual {p2, v0, p0}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 68
    .line 69
    .line 70
    new-instance p2, LU8/b;

    .line 71
    .line 72
    invoke-direct {p2, p0, v2}, LU8/b;-><init>(LU8/b$a;I)V

    .line 73
    .line 74
    .line 75
    iput-object p2, p0, Lq8/J7;->g0:LU8/b;

    .line 76
    .line 77
    new-instance p2, LU8/c;

    .line 78
    .line 79
    invoke-direct {p2, p0, p1}, LU8/c;-><init>(LU8/c$a;I)V

    .line 80
    .line 81
    .line 82
    iput-object p2, p0, Lq8/J7;->h0:LU8/c;

    .line 83
    .line 84
    invoke-virtual {p0}, Lq8/J7;->x()V

    .line 85
    .line 86
    .line 87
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
    iget-wide p2, p0, Lq8/J7;->i0:J

    .line 11
    .line 12
    const-wide/16 v0, 0x1

    .line 13
    .line 14
    or-long/2addr p2, v0

    .line 15
    iput-wide p2, p0, Lq8/J7;->i0:J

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
    iget-wide p2, p0, Lq8/J7;->i0:J

    .line 28
    .line 29
    const-wide/16 v0, 0x10

    .line 30
    .line 31
    or-long/2addr p2, v0

    .line 32
    iput-wide p2, p0, Lq8/J7;->i0:J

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
    iget-wide p2, p0, Lq8/J7;->i0:J

    .line 45
    .line 46
    const-wide/16 v0, 0x20

    .line 47
    .line 48
    or-long/2addr p2, v0

    .line 49
    iput-wide p2, p0, Lq8/J7;->i0:J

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
    iget-object p2, p0, Lq8/I7;->Z:Lcom/apple/android/music/common/R0;

    .line 2
    .line 3
    iget v0, p0, Lq8/I7;->a0:I

    .line 4
    .line 5
    iget-object p0, p0, Lq8/I7;->Y:Lcom/apple/android/music/model/CollectionItemView;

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
    iget-object v0, p0, Lq8/I7;->Z:Lcom/apple/android/music/common/R0;

    .line 2
    .line 3
    iget v1, p0, Lq8/I7;->a0:I

    .line 4
    .line 5
    iget-object p0, p0, Lq8/I7;->Y:Lcom/apple/android/music/model/CollectionItemView;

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
    iput p1, p0, Lq8/I7;->a0:I

    .line 13
    .line 14
    monitor-enter p0

    .line 15
    :try_start_0
    iget-wide p1, p0, Lq8/J7;->i0:J

    .line 16
    .line 17
    const-wide/16 v2, 0x2

    .line 18
    .line 19
    or-long/2addr p1, v2

    .line 20
    iput-wide p1, p0, Lq8/J7;->i0:J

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
    iput-object p2, p0, Lq8/I7;->Y:Lcom/apple/android/music/model/CollectionItemView;

    .line 44
    .line 45
    monitor-enter p0

    .line 46
    :try_start_2
    iget-wide p1, p0, Lq8/J7;->i0:J

    .line 47
    .line 48
    const-wide/16 v3, 0x1

    .line 49
    .line 50
    or-long/2addr p1, v3

    .line 51
    iput-wide p1, p0, Lq8/J7;->i0:J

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
    iput-object p2, p0, Lq8/I7;->Z:Lcom/apple/android/music/common/R0;

    .line 71
    .line 72
    monitor-enter p0

    .line 73
    :try_start_4
    iget-wide p1, p0, Lq8/J7;->i0:J

    .line 74
    .line 75
    const-wide/16 v3, 0x4

    .line 76
    .line 77
    or-long/2addr p1, v3

    .line 78
    iput-wide p1, p0, Lq8/J7;->i0:J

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
    const/16 v2, 0xaf

    .line 92
    .line 93
    if-ne v2, p1, :cond_3

    .line 94
    .line 95
    check-cast p2, Ljava/lang/Integer;

    .line 96
    .line 97
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 98
    .line 99
    .line 100
    move-result p1

    .line 101
    iput p1, p0, Lq8/I7;->b0:I

    .line 102
    .line 103
    monitor-enter p0

    .line 104
    :try_start_6
    iget-wide p1, p0, Lq8/J7;->i0:J

    .line 105
    .line 106
    const-wide/16 v3, 0x8

    .line 107
    .line 108
    or-long/2addr p1, v3

    .line 109
    iput-wide p1, p0, Lq8/J7;->i0:J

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
    return v1
.end method

.method public final l()V
    .locals 27

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v2, v1, Lq8/J7;->i0:J

    .line 5
    .line 6
    const-wide/16 v4, 0x0

    .line 7
    .line 8
    iput-wide v4, v1, Lq8/J7;->i0:J

    .line 9
    .line 10
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    iget v0, v1, Lq8/I7;->a0:I

    .line 12
    .line 13
    iget-object v9, v1, Lq8/I7;->Y:Lcom/apple/android/music/model/CollectionItemView;

    .line 14
    .line 15
    iget v6, v1, Lq8/I7;->b0:I

    .line 16
    .line 17
    const-wide/16 v7, 0x4a

    .line 18
    .line 19
    and-long v10, v2, v7

    .line 20
    .line 21
    cmp-long v10, v10, v4

    .line 22
    .line 23
    const/16 v11, 0x8

    .line 24
    .line 25
    const/4 v12, 0x0

    .line 26
    if-eqz v10, :cond_3

    .line 27
    .line 28
    if-ne v0, v6, :cond_0

    .line 29
    .line 30
    const/4 v0, 0x1

    .line 31
    goto :goto_0

    .line 32
    :cond_0
    move v0, v12

    .line 33
    :goto_0
    if-eqz v10, :cond_2

    .line 34
    .line 35
    if-eqz v0, :cond_1

    .line 36
    .line 37
    const-wide/16 v13, 0x100

    .line 38
    .line 39
    :goto_1
    or-long/2addr v2, v13

    .line 40
    goto :goto_2

    .line 41
    :cond_1
    const-wide/16 v13, 0x80

    .line 42
    .line 43
    goto :goto_1

    .line 44
    :cond_2
    :goto_2
    if-eqz v0, :cond_3

    .line 45
    .line 46
    move v0, v11

    .line 47
    goto :goto_3

    .line 48
    :cond_3
    move v0, v12

    .line 49
    :goto_3
    const-wide/16 v13, 0x71

    .line 50
    .line 51
    and-long/2addr v13, v2

    .line 52
    cmp-long v6, v13, v4

    .line 53
    .line 54
    const-wide/16 v13, 0x51

    .line 55
    .line 56
    const-wide/16 v15, 0x41

    .line 57
    .line 58
    const-wide/16 v17, 0x61

    .line 59
    .line 60
    const/4 v10, 0x0

    .line 61
    const/16 v19, 0x0

    .line 62
    .line 63
    if-eqz v6, :cond_b

    .line 64
    .line 65
    and-long v20, v2, v17

    .line 66
    .line 67
    cmp-long v6, v20, v4

    .line 68
    .line 69
    if-eqz v6, :cond_4

    .line 70
    .line 71
    if-eqz v9, :cond_4

    .line 72
    .line 73
    invoke-interface {v9}, Lcom/apple/android/music/model/CollectionItemView;->getTitle()Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object v6

    .line 77
    goto :goto_4

    .line 78
    :cond_4
    move-object v6, v10

    .line 79
    :goto_4
    and-long v20, v2, v15

    .line 80
    .line 81
    cmp-long v20, v20, v4

    .line 82
    .line 83
    if-eqz v20, :cond_9

    .line 84
    .line 85
    if-eqz v9, :cond_5

    .line 86
    .line 87
    invoke-interface {v9}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 88
    .line 89
    .line 90
    move-result v21

    .line 91
    invoke-interface {v9}, Lcom/apple/android/music/model/CollectionItemView;->getImageAspectRatio()F

    .line 92
    .line 93
    .line 94
    move-result v22

    .line 95
    goto :goto_5

    .line 96
    :cond_5
    move/from16 v21, v12

    .line 97
    .line 98
    move/from16 v22, v19

    .line 99
    .line 100
    :goto_5
    invoke-static/range {v21 .. v21}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 101
    .line 102
    .line 103
    move-result-object v21

    .line 104
    invoke-static/range {v21 .. v21}, Lcom/apple/android/music/collection/mediaapi/controller/b$c;->a(Ljava/lang/Integer;)Z

    .line 105
    .line 106
    .line 107
    move-result v21

    .line 108
    if-eqz v20, :cond_7

    .line 109
    .line 110
    if-eqz v21, :cond_6

    .line 111
    .line 112
    const-wide/16 v23, 0x1400

    .line 113
    .line 114
    :goto_6
    or-long v2, v2, v23

    .line 115
    .line 116
    goto :goto_7

    .line 117
    :cond_6
    const-wide/16 v23, 0xa00

    .line 118
    .line 119
    goto :goto_6

    .line 120
    :cond_7
    :goto_7
    move-wide/from16 v23, v4

    .line 121
    .line 122
    if-eqz v21, :cond_8

    .line 123
    .line 124
    goto :goto_8

    .line 125
    :cond_8
    iget-object v4, v1, Lq8/J7;->c0:Landroid/widget/LinearLayout;

    .line 126
    .line 127
    invoke-virtual {v4}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 128
    .line 129
    .line 130
    move-result-object v4

    .line 131
    const v5, 0x7f07013a

    .line 132
    .line 133
    .line 134
    invoke-virtual {v4, v5}, Landroid/content/res/Resources;->getDimension(I)F

    .line 135
    .line 136
    .line 137
    move-result v19

    .line 138
    goto :goto_8

    .line 139
    :cond_9
    move-wide/from16 v23, v4

    .line 140
    .line 141
    move/from16 v21, v12

    .line 142
    .line 143
    move/from16 v22, v19

    .line 144
    .line 145
    :goto_8
    and-long v4, v2, v13

    .line 146
    .line 147
    cmp-long v4, v4, v23

    .line 148
    .line 149
    if-eqz v4, :cond_a

    .line 150
    .line 151
    if-eqz v9, :cond_a

    .line 152
    .line 153
    invoke-interface {v9}, Lcom/apple/android/music/model/CollectionItemView;->getImageUrl()Ljava/lang/String;

    .line 154
    .line 155
    .line 156
    move-result-object v10

    .line 157
    :cond_a
    move-object v4, v6

    .line 158
    move/from16 v5, v19

    .line 159
    .line 160
    move/from16 v6, v22

    .line 161
    .line 162
    goto :goto_9

    .line 163
    :cond_b
    move-wide/from16 v23, v4

    .line 164
    .line 165
    move-object v4, v10

    .line 166
    move/from16 v21, v12

    .line 167
    .line 168
    move/from16 v5, v19

    .line 169
    .line 170
    move v6, v5

    .line 171
    :goto_9
    const-wide/16 v19, 0x1000

    .line 172
    .line 173
    and-long v19, v2, v19

    .line 174
    .line 175
    cmp-long v19, v19, v23

    .line 176
    .line 177
    if-eqz v19, :cond_f

    .line 178
    .line 179
    invoke-static {v9}, Lcom/apple/android/music/collection/mediaapi/controller/b;->p(Lcom/apple/android/music/model/CollectionItemView;)Z

    .line 180
    .line 181
    .line 182
    move-result v20

    .line 183
    if-eqz v19, :cond_d

    .line 184
    .line 185
    if-eqz v20, :cond_c

    .line 186
    .line 187
    const-wide/16 v25, 0x4000

    .line 188
    .line 189
    :goto_a
    or-long v2, v2, v25

    .line 190
    .line 191
    goto :goto_b

    .line 192
    :cond_c
    const-wide/16 v25, 0x2000

    .line 193
    .line 194
    goto :goto_a

    .line 195
    :cond_d
    :goto_b
    if-eqz v20, :cond_e

    .line 196
    .line 197
    goto :goto_c

    .line 198
    :cond_e
    const/16 v19, 0x4

    .line 199
    .line 200
    goto :goto_d

    .line 201
    :cond_f
    :goto_c
    move/from16 v19, v12

    .line 202
    .line 203
    :goto_d
    and-long/2addr v15, v2

    .line 204
    cmp-long v15, v15, v23

    .line 205
    .line 206
    if-eqz v15, :cond_11

    .line 207
    .line 208
    if-eqz v21, :cond_10

    .line 209
    .line 210
    move/from16 v11, v19

    .line 211
    .line 212
    :cond_10
    move v12, v11

    .line 213
    :cond_11
    and-long/2addr v7, v2

    .line 214
    cmp-long v7, v7, v23

    .line 215
    .line 216
    if-eqz v7, :cond_12

    .line 217
    .line 218
    iget-object v7, v1, Lq8/I7;->X:Landroid/view/View;

    .line 219
    .line 220
    invoke-virtual {v7, v0}, Landroid/view/View;->setVisibility(I)V

    .line 221
    .line 222
    .line 223
    :cond_12
    const-wide/16 v7, 0x40

    .line 224
    .line 225
    and-long/2addr v7, v2

    .line 226
    cmp-long v0, v7, v23

    .line 227
    .line 228
    if-eqz v0, :cond_13

    .line 229
    .line 230
    iget-object v0, v1, Lq8/J7;->c0:Landroid/widget/LinearLayout;

    .line 231
    .line 232
    iget-object v7, v1, Lq8/J7;->h0:LU8/c;

    .line 233
    .line 234
    invoke-virtual {v0, v7}, Landroid/view/View;->setOnLongClickListener(Landroid/view/View$OnLongClickListener;)V

    .line 235
    .line 236
    .line 237
    iget-object v0, v1, Lq8/J7;->c0:Landroid/widget/LinearLayout;

    .line 238
    .line 239
    iget-object v7, v1, Lq8/J7;->g0:LU8/b;

    .line 240
    .line 241
    invoke-virtual {v0, v7}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 242
    .line 243
    .line 244
    :cond_13
    if-eqz v15, :cond_14

    .line 245
    .line 246
    iget-object v0, v1, Lq8/J7;->c0:Landroid/widget/LinearLayout;

    .line 247
    .line 248
    invoke-static {v0, v5}, LI2/f;->e(Landroid/view/View;F)V

    .line 249
    .line 250
    .line 251
    iget-object v0, v1, Lq8/J7;->d0:Landroid/widget/ImageView;

    .line 252
    .line 253
    invoke-virtual {v0, v12}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 254
    .line 255
    .line 256
    iget-object v0, v1, Lq8/J7;->e0:Lcom/apple/android/music/common/CustomImageView;

    .line 257
    .line 258
    invoke-virtual {v0, v6}, Lcom/apple/android/music/common/CustomImageView;->setAspectRatio(F)V

    .line 259
    .line 260
    .line 261
    :cond_14
    and-long v5, v2, v13

    .line 262
    .line 263
    cmp-long v0, v5, v23

    .line 264
    .line 265
    if-eqz v0, :cond_15

    .line 266
    .line 267
    iget-object v0, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 268
    .line 269
    move-object v6, v0

    .line 270
    check-cast v6, Lq8/w0;

    .line 271
    .line 272
    iget-object v7, v1, Lq8/J7;->e0:Lcom/apple/android/music/common/CustomImageView;

    .line 273
    .line 274
    const/4 v13, 0x0

    .line 275
    const/4 v14, 0x0

    .line 276
    move-object v8, v10

    .line 277
    const/4 v10, 0x0

    .line 278
    const/4 v11, 0x0

    .line 279
    const/4 v12, 0x0

    .line 280
    const/4 v15, 0x0

    .line 281
    const/16 v16, 0x0

    .line 282
    .line 283
    invoke-static/range {v6 .. v16}, Lq8/G0;->m(Lq8/w0;Landroid/view/View;Ljava/lang/String;Lcom/apple/android/music/model/CollectionItemView;Lj7/a;Lcom/apple/android/music/i0;[Ljava/lang/String;Ljava/lang/Integer;Lq8/G0$c;FLcom/apple/android/music/model/ArtworkVariantType;)V

    .line 284
    .line 285
    .line 286
    :cond_15
    and-long v2, v2, v17

    .line 287
    .line 288
    cmp-long v0, v2, v23

    .line 289
    .line 290
    if-eqz v0, :cond_16

    .line 291
    .line 292
    iget-object v0, v1, Lq8/J7;->f0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 293
    .line 294
    invoke-static {v0, v4}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 295
    .line 296
    .line 297
    :cond_16
    return-void

    .line 298
    :catchall_0
    move-exception v0

    .line 299
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 300
    throw v0
.end method

.method public final v()Z
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-wide v0, p0, Lq8/J7;->i0:J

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
    iput-wide v0, p0, Lq8/J7;->i0:J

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
