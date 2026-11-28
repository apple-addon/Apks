.class public final Lq8/w7;
.super Lq8/I2;
.source "MusicApp"


# instance fields
.field public final c0:Lcom/apple/android/music/common/views/CustomTextView;

.field public d0:J


# direct methods
.method public constructor <init>(Landroidx/databinding/f;Landroid/view/View;)V
    .locals 4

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
    aget-object v2, v0, v2

    .line 9
    .line 10
    check-cast v2, Lcom/apple/android/music/common/CustomImageView;

    .line 11
    .line 12
    const/4 v3, 0x2

    .line 13
    aget-object v3, v0, v3

    .line 14
    .line 15
    check-cast v3, Lcom/apple/android/music/common/views/CustomTextView;

    .line 16
    .line 17
    invoke-direct {p0, p1, p2, v2, v3}, Lq8/I2;-><init>(Landroidx/databinding/f;Landroid/view/View;Lcom/apple/android/music/common/CustomImageView;Lcom/apple/android/music/common/views/CustomTextView;)V

    .line 18
    .line 19
    .line 20
    const-wide/16 v2, -0x1

    .line 21
    .line 22
    iput-wide v2, p0, Lq8/w7;->d0:J

    .line 23
    .line 24
    const/4 p1, 0x0

    .line 25
    aget-object p1, v0, p1

    .line 26
    .line 27
    check-cast p1, Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 28
    .line 29
    invoke-virtual {p1, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 30
    .line 31
    .line 32
    const/4 p1, 0x3

    .line 33
    aget-object p1, v0, p1

    .line 34
    .line 35
    check-cast p1, Lcom/apple/android/music/common/views/CustomTextView;

    .line 36
    .line 37
    iput-object p1, p0, Lq8/w7;->c0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 38
    .line 39
    invoke-virtual {p1, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 40
    .line 41
    .line 42
    iget-object p1, p0, Lq8/I2;->Z:Landroid/view/View;

    .line 43
    .line 44
    check-cast p1, Lcom/apple/android/music/common/CustomImageView;

    .line 45
    .line 46
    invoke-virtual {p1, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 47
    .line 48
    .line 49
    iget-object p1, p0, Lq8/I2;->X:Landroid/view/View;

    .line 50
    .line 51
    check-cast p1, Lcom/apple/android/music/common/views/CustomTextView;

    .line 52
    .line 53
    invoke-virtual {p1, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 54
    .line 55
    .line 56
    const p1, 0x7f0a02dc

    .line 57
    .line 58
    .line 59
    invoke-virtual {p2, p1, p0}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 60
    .line 61
    .line 62
    invoke-virtual {p0}, Lq8/w7;->x()V

    .line 63
    .line 64
    .line 65
    return-void
.end method


# virtual methods
.method public final S(IILjava/lang/Object;)Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public final j0(ILjava/lang/Object;)Z
    .locals 4

    .line 1
    const/4 v0, 0x1

    .line 2
    const/16 v1, 0xb9

    .line 3
    .line 4
    if-ne v1, p1, :cond_0

    .line 5
    .line 6
    check-cast p2, Landroid/graphics/drawable/Drawable;

    .line 7
    .line 8
    iput-object p2, p0, Lq8/I2;->b0:Ljava/lang/Object;

    .line 9
    .line 10
    monitor-enter p0

    .line 11
    :try_start_0
    iget-wide p1, p0, Lq8/w7;->d0:J

    .line 12
    .line 13
    const-wide/16 v2, 0x1

    .line 14
    .line 15
    or-long/2addr p1, v2

    .line 16
    iput-wide p1, p0, Lq8/w7;->d0:J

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
    const/16 v1, 0x1b9

    .line 30
    .line 31
    if-ne v1, p1, :cond_1

    .line 32
    .line 33
    check-cast p2, Ljava/lang/String;

    .line 34
    .line 35
    iput-object p2, p0, Lq8/I2;->Y:Ljava/io/Serializable;

    .line 36
    .line 37
    monitor-enter p0

    .line 38
    :try_start_2
    iget-wide p1, p0, Lq8/w7;->d0:J

    .line 39
    .line 40
    const-wide/16 v2, 0x2

    .line 41
    .line 42
    or-long/2addr p1, v2

    .line 43
    iput-wide p1, p0, Lq8/w7;->d0:J

    .line 44
    .line 45
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 46
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 47
    .line 48
    .line 49
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 50
    .line 51
    .line 52
    return v0

    .line 53
    :catchall_1
    move-exception p1

    .line 54
    :try_start_3
    monitor-exit p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 55
    throw p1

    .line 56
    :cond_1
    const/16 v1, 0x1a8

    .line 57
    .line 58
    if-ne v1, p1, :cond_2

    .line 59
    .line 60
    check-cast p2, Ljava/lang/String;

    .line 61
    .line 62
    iput-object p2, p0, Lq8/I2;->a0:Ljava/lang/Object;

    .line 63
    .line 64
    monitor-enter p0

    .line 65
    :try_start_4
    iget-wide p1, p0, Lq8/w7;->d0:J

    .line 66
    .line 67
    const-wide/16 v2, 0x4

    .line 68
    .line 69
    or-long/2addr p1, v2

    .line 70
    iput-wide p1, p0, Lq8/w7;->d0:J

    .line 71
    .line 72
    monitor-exit p0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 73
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 74
    .line 75
    .line 76
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 77
    .line 78
    .line 79
    return v0

    .line 80
    :catchall_2
    move-exception p1

    .line 81
    :try_start_5
    monitor-exit p0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    .line 82
    throw p1

    .line 83
    :cond_2
    const/4 p0, 0x0

    .line 84
    return p0
.end method

.method public final l()V
    .locals 18

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v2, v1, Lq8/w7;->d0:J

    .line 5
    .line 6
    const-wide/16 v4, 0x0

    .line 7
    .line 8
    iput-wide v4, v1, Lq8/w7;->d0:J

    .line 9
    .line 10
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    iget-object v0, v1, Lq8/I2;->b0:Ljava/lang/Object;

    .line 12
    .line 13
    check-cast v0, Landroid/graphics/drawable/Drawable;

    .line 14
    .line 15
    iget-object v6, v1, Lq8/I2;->Y:Ljava/io/Serializable;

    .line 16
    .line 17
    check-cast v6, Ljava/lang/String;

    .line 18
    .line 19
    iget-object v7, v1, Lq8/I2;->a0:Ljava/lang/Object;

    .line 20
    .line 21
    check-cast v7, Ljava/lang/String;

    .line 22
    .line 23
    const-wide/16 v8, 0x9

    .line 24
    .line 25
    and-long v10, v2, v8

    .line 26
    .line 27
    cmp-long v10, v10, v4

    .line 28
    .line 29
    const/16 v11, 0x8

    .line 30
    .line 31
    const/4 v12, 0x1

    .line 32
    const/4 v13, 0x0

    .line 33
    if-eqz v10, :cond_4

    .line 34
    .line 35
    if-eqz v0, :cond_0

    .line 36
    .line 37
    move v14, v12

    .line 38
    goto :goto_0

    .line 39
    :cond_0
    move v14, v13

    .line 40
    :goto_0
    if-eqz v10, :cond_2

    .line 41
    .line 42
    if-eqz v14, :cond_1

    .line 43
    .line 44
    const-wide/16 v15, 0x80

    .line 45
    .line 46
    :goto_1
    or-long/2addr v2, v15

    .line 47
    goto :goto_2

    .line 48
    :cond_1
    const-wide/16 v15, 0x40

    .line 49
    .line 50
    goto :goto_1

    .line 51
    :cond_2
    :goto_2
    if-eqz v14, :cond_3

    .line 52
    .line 53
    goto :goto_3

    .line 54
    :cond_3
    move v10, v11

    .line 55
    goto :goto_4

    .line 56
    :cond_4
    :goto_3
    move v10, v13

    .line 57
    :goto_4
    const-wide/16 v14, 0xc

    .line 58
    .line 59
    and-long v16, v2, v14

    .line 60
    .line 61
    cmp-long v16, v16, v4

    .line 62
    .line 63
    if-eqz v16, :cond_9

    .line 64
    .line 65
    if-nez v7, :cond_5

    .line 66
    .line 67
    goto :goto_5

    .line 68
    :cond_5
    move v12, v13

    .line 69
    :goto_5
    if-eqz v16, :cond_7

    .line 70
    .line 71
    if-eqz v12, :cond_6

    .line 72
    .line 73
    const-wide/16 v16, 0x20

    .line 74
    .line 75
    :goto_6
    or-long v2, v2, v16

    .line 76
    .line 77
    goto :goto_7

    .line 78
    :cond_6
    const-wide/16 v16, 0x10

    .line 79
    .line 80
    goto :goto_6

    .line 81
    :cond_7
    :goto_7
    if-eqz v12, :cond_8

    .line 82
    .line 83
    goto :goto_8

    .line 84
    :cond_8
    move v11, v13

    .line 85
    :goto_8
    move v13, v11

    .line 86
    :cond_9
    and-long v11, v2, v14

    .line 87
    .line 88
    cmp-long v11, v11, v4

    .line 89
    .line 90
    if-eqz v11, :cond_a

    .line 91
    .line 92
    iget-object v11, v1, Lq8/w7;->c0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 93
    .line 94
    invoke-static {v11, v7}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 95
    .line 96
    .line 97
    iget-object v7, v1, Lq8/w7;->c0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 98
    .line 99
    invoke-virtual {v7, v13}, Landroid/view/View;->setVisibility(I)V

    .line 100
    .line 101
    .line 102
    :cond_a
    and-long v7, v2, v8

    .line 103
    .line 104
    cmp-long v7, v7, v4

    .line 105
    .line 106
    if-eqz v7, :cond_b

    .line 107
    .line 108
    iget-object v7, v1, Lq8/I2;->Z:Landroid/view/View;

    .line 109
    .line 110
    check-cast v7, Lcom/apple/android/music/common/CustomImageView;

    .line 111
    .line 112
    invoke-virtual {v7, v10}, Landroid/view/View;->setVisibility(I)V

    .line 113
    .line 114
    .line 115
    iget-object v7, v1, Lq8/I2;->Z:Landroid/view/View;

    .line 116
    .line 117
    check-cast v7, Lcom/apple/android/music/common/CustomImageView;

    .line 118
    .line 119
    invoke-virtual {v7, v0}, Lcom/apple/android/music/common/CustomImageView;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 120
    .line 121
    .line 122
    :cond_b
    const-wide/16 v7, 0xa

    .line 123
    .line 124
    and-long/2addr v2, v7

    .line 125
    cmp-long v0, v2, v4

    .line 126
    .line 127
    if-eqz v0, :cond_c

    .line 128
    .line 129
    iget-object v0, v1, Lq8/I2;->X:Landroid/view/View;

    .line 130
    .line 131
    check-cast v0, Lcom/apple/android/music/common/views/CustomTextView;

    .line 132
    .line 133
    invoke-static {v0, v6}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 134
    .line 135
    .line 136
    :cond_c
    return-void

    .line 137
    :catchall_0
    move-exception v0

    .line 138
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 139
    throw v0
.end method

.method public final v()Z
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-wide v0, p0, Lq8/w7;->d0:J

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
    iput-wide v0, p0, Lq8/w7;->d0:J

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
