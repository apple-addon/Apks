.class public final Lq8/h;
.super Lq8/g;
.source "MusicApp"


# static fields
.field public static final k0:Landroidx/databinding/ViewDataBinding$f;

.field public static final l0:Landroid/util/SparseIntArray;


# instance fields
.field public j0:J


# direct methods
.method static constructor <clinit>()V
    .locals 5

    .line 1
    new-instance v0, Landroidx/databinding/ViewDataBinding$f;

    .line 2
    .line 3
    const/16 v1, 0x8

    .line 4
    .line 5
    invoke-direct {v0, v1}, Landroidx/databinding/ViewDataBinding$f;-><init>(I)V

    .line 6
    .line 7
    .line 8
    sput-object v0, Lq8/h;->k0:Landroidx/databinding/ViewDataBinding$f;

    .line 9
    .line 10
    const-string v1, "small_list_h_item_centered"

    .line 11
    .line 12
    filled-new-array {v1, v1}, [Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    const/4 v2, 0x2

    .line 17
    const/4 v3, 0x3

    .line 18
    filled-new-array {v2, v3}, [I

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    const v3, 0x7f0d074c

    .line 23
    .line 24
    .line 25
    filled-new-array {v3, v3}, [I

    .line 26
    .line 27
    .line 28
    move-result-object v3

    .line 29
    const/4 v4, 0x1

    .line 30
    invoke-virtual {v0, v4, v1, v2, v3}, Landroidx/databinding/ViewDataBinding$f;->a(I[Ljava/lang/String;[I[I)V

    .line 31
    .line 32
    .line 33
    new-instance v0, Landroid/util/SparseIntArray;

    .line 34
    .line 35
    invoke-direct {v0}, Landroid/util/SparseIntArray;-><init>()V

    .line 36
    .line 37
    .line 38
    sput-object v0, Lq8/h;->l0:Landroid/util/SparseIntArray;

    .line 39
    .line 40
    const v1, 0x7f0a0095

    .line 41
    .line 42
    .line 43
    const/4 v2, 0x4

    .line 44
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 45
    .line 46
    .line 47
    const v1, 0x7f0a0094

    .line 48
    .line 49
    .line 50
    const/4 v2, 0x5

    .line 51
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 52
    .line 53
    .line 54
    const v1, 0x7f0a008d

    .line 55
    .line 56
    .line 57
    const/4 v2, 0x6

    .line 58
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 59
    .line 60
    .line 61
    const v1, 0x7f0a0091

    .line 62
    .line 63
    .line 64
    const/4 v2, 0x7

    .line 65
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 66
    .line 67
    .line 68
    return-void
.end method


# virtual methods
.method public final S(IILjava/lang/Object;)Z
    .locals 3

    .line 1
    const/4 v0, 0x1

    .line 2
    if-eqz p1, :cond_3

    .line 3
    .line 4
    if-eq p1, v0, :cond_2

    .line 5
    .line 6
    const/4 v1, 0x2

    .line 7
    if-eq p1, v1, :cond_1

    .line 8
    .line 9
    const/4 v1, 0x3

    .line 10
    if-eq p1, v1, :cond_0

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    check-cast p3, Lq8/Ld;

    .line 14
    .line 15
    if-nez p2, :cond_4

    .line 16
    .line 17
    monitor-enter p0

    .line 18
    :try_start_0
    iget-wide p1, p0, Lq8/h;->j0:J

    .line 19
    .line 20
    const-wide/16 v1, 0x8

    .line 21
    .line 22
    or-long/2addr p1, v1

    .line 23
    iput-wide p1, p0, Lq8/h;->j0:J

    .line 24
    .line 25
    monitor-exit p0

    .line 26
    return v0

    .line 27
    :catchall_0
    move-exception p1

    .line 28
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 29
    throw p1

    .line 30
    :cond_1
    check-cast p3, Lcom/apple/android/music/model/CollectionItemView;

    .line 31
    .line 32
    if-nez p2, :cond_4

    .line 33
    .line 34
    monitor-enter p0

    .line 35
    :try_start_1
    iget-wide p1, p0, Lq8/h;->j0:J

    .line 36
    .line 37
    const-wide/16 v1, 0x4

    .line 38
    .line 39
    or-long/2addr p1, v1

    .line 40
    iput-wide p1, p0, Lq8/h;->j0:J

    .line 41
    .line 42
    monitor-exit p0

    .line 43
    return v0

    .line 44
    :catchall_1
    move-exception p1

    .line 45
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 46
    throw p1

    .line 47
    :cond_2
    check-cast p3, Lq8/Ld;

    .line 48
    .line 49
    if-nez p2, :cond_4

    .line 50
    .line 51
    monitor-enter p0

    .line 52
    :try_start_2
    iget-wide p1, p0, Lq8/h;->j0:J

    .line 53
    .line 54
    const-wide/16 v1, 0x2

    .line 55
    .line 56
    or-long/2addr p1, v1

    .line 57
    iput-wide p1, p0, Lq8/h;->j0:J

    .line 58
    .line 59
    monitor-exit p0

    .line 60
    return v0

    .line 61
    :catchall_2
    move-exception p1

    .line 62
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 63
    throw p1

    .line 64
    :cond_3
    check-cast p3, Lcom/apple/android/music/model/CollectionItemView;

    .line 65
    .line 66
    if-nez p2, :cond_4

    .line 67
    .line 68
    monitor-enter p0

    .line 69
    :try_start_3
    iget-wide p1, p0, Lq8/h;->j0:J

    .line 70
    .line 71
    const-wide/16 v1, 0x1

    .line 72
    .line 73
    or-long/2addr p1, v1

    .line 74
    iput-wide p1, p0, Lq8/h;->j0:J

    .line 75
    .line 76
    monitor-exit p0

    .line 77
    return v0

    .line 78
    :catchall_3
    move-exception p1

    .line 79
    monitor-exit p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_3

    .line 80
    throw p1

    .line 81
    :cond_4
    :goto_0
    const/4 p0, 0x0

    .line 82
    return p0
.end method

.method public final j0(ILjava/lang/Object;)Z
    .locals 2

    .line 1
    const/16 v0, 0x142

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-ne v0, p1, :cond_0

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
    invoke-virtual {p0, p1}, Lq8/h;->q0(I)V

    .line 13
    .line 14
    .line 15
    return v1

    .line 16
    :cond_0
    const/16 v0, 0x5f

    .line 17
    .line 18
    if-ne v0, p1, :cond_1

    .line 19
    .line 20
    check-cast p2, Lcom/apple/android/music/common/R0;

    .line 21
    .line 22
    invoke-virtual {p0, p2}, Lq8/h;->o0(Lcom/apple/android/music/common/R0;)V

    .line 23
    .line 24
    .line 25
    return v1

    .line 26
    :cond_1
    const/16 v0, 0x141

    .line 27
    .line 28
    if-ne v0, p1, :cond_2

    .line 29
    .line 30
    check-cast p2, Ljava/util/List;

    .line 31
    .line 32
    invoke-virtual {p0, p2}, Lq8/h;->p0(Ljava/util/List;)V

    .line 33
    .line 34
    .line 35
    return v1

    .line 36
    :cond_2
    const/4 p0, 0x0

    .line 37
    return p0
.end method

.method public final l()V
    .locals 20

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v2, v1, Lq8/h;->j0:J

    .line 5
    .line 6
    const-wide/16 v4, 0x0

    .line 7
    .line 8
    iput-wide v4, v1, Lq8/h;->j0:J

    .line 9
    .line 10
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    iget v0, v1, Lq8/g;->g0:I

    .line 12
    .line 13
    iget-object v6, v1, Lq8/g;->h0:Lcom/apple/android/music/common/R0;

    .line 14
    .line 15
    iget-object v7, v1, Lq8/g;->f0:Ljava/util/List;

    .line 16
    .line 17
    const-wide/16 v8, 0x90

    .line 18
    .line 19
    and-long/2addr v8, v2

    .line 20
    cmp-long v8, v8, v4

    .line 21
    .line 22
    const/4 v9, 0x0

    .line 23
    if-eqz v8, :cond_0

    .line 24
    .line 25
    add-int/lit8 v10, v0, 0x1

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    move v10, v9

    .line 29
    :goto_0
    const-wide/16 v11, 0xa0

    .line 30
    .line 31
    and-long/2addr v11, v2

    .line 32
    cmp-long v11, v11, v4

    .line 33
    .line 34
    const-wide/16 v12, 0xc5

    .line 35
    .line 36
    and-long/2addr v12, v2

    .line 37
    cmp-long v12, v12, v4

    .line 38
    .line 39
    const-wide/16 v13, 0xc4

    .line 40
    .line 41
    const-wide/16 v15, 0xc1

    .line 42
    .line 43
    const/16 v17, 0x0

    .line 44
    .line 45
    if-eqz v12, :cond_5

    .line 46
    .line 47
    and-long v18, v2, v15

    .line 48
    .line 49
    cmp-long v12, v18, v4

    .line 50
    .line 51
    if-eqz v12, :cond_2

    .line 52
    .line 53
    if-eqz v7, :cond_1

    .line 54
    .line 55
    const/4 v12, 0x1

    .line 56
    invoke-static {v12, v7}, Landroidx/databinding/ViewDataBinding;->t(ILjava/util/List;)Ljava/lang/Object;

    .line 57
    .line 58
    .line 59
    move-result-object v12

    .line 60
    check-cast v12, Lcom/apple/android/music/model/CollectionItemView;

    .line 61
    .line 62
    goto :goto_1

    .line 63
    :cond_1
    move-object/from16 v12, v17

    .line 64
    .line 65
    :goto_1
    invoke-virtual {v1, v9, v12}, Landroidx/databinding/ViewDataBinding;->n0(ILandroidx/databinding/h;)V

    .line 66
    .line 67
    .line 68
    goto :goto_2

    .line 69
    :cond_2
    move-object/from16 v12, v17

    .line 70
    .line 71
    :goto_2
    and-long v18, v2, v13

    .line 72
    .line 73
    cmp-long v18, v18, v4

    .line 74
    .line 75
    if-eqz v18, :cond_4

    .line 76
    .line 77
    if-eqz v7, :cond_3

    .line 78
    .line 79
    invoke-static {v9, v7}, Landroidx/databinding/ViewDataBinding;->t(ILjava/util/List;)Ljava/lang/Object;

    .line 80
    .line 81
    .line 82
    move-result-object v7

    .line 83
    move-object/from16 v17, v7

    .line 84
    .line 85
    check-cast v17, Lcom/apple/android/music/model/CollectionItemView;

    .line 86
    .line 87
    :cond_3
    move-object/from16 v7, v17

    .line 88
    .line 89
    const/4 v9, 0x2

    .line 90
    invoke-virtual {v1, v9, v7}, Landroidx/databinding/ViewDataBinding;->n0(ILandroidx/databinding/h;)V

    .line 91
    .line 92
    .line 93
    goto :goto_3

    .line 94
    :cond_4
    move-object/from16 v7, v17

    .line 95
    .line 96
    goto :goto_3

    .line 97
    :cond_5
    move-object/from16 v7, v17

    .line 98
    .line 99
    move-object v12, v7

    .line 100
    :goto_3
    and-long/2addr v13, v2

    .line 101
    cmp-long v9, v13, v4

    .line 102
    .line 103
    if-eqz v9, :cond_6

    .line 104
    .line 105
    iget-object v9, v1, Lq8/g;->Z:Lq8/Ld;

    .line 106
    .line 107
    invoke-virtual {v9, v7}, Lq8/Ld;->o0(Lcom/apple/android/music/model/CollectionItemView;)V

    .line 108
    .line 109
    .line 110
    :cond_6
    if-eqz v11, :cond_7

    .line 111
    .line 112
    iget-object v7, v1, Lq8/g;->Z:Lq8/Ld;

    .line 113
    .line 114
    invoke-virtual {v7, v6}, Lq8/Ld;->p0(Lcom/apple/android/music/common/R0;)V

    .line 115
    .line 116
    .line 117
    iget-object v7, v1, Lq8/g;->a0:Lq8/Ld;

    .line 118
    .line 119
    invoke-virtual {v7, v6}, Lq8/Ld;->p0(Lcom/apple/android/music/common/R0;)V

    .line 120
    .line 121
    .line 122
    :cond_7
    if-eqz v8, :cond_8

    .line 123
    .line 124
    iget-object v6, v1, Lq8/g;->Z:Lq8/Ld;

    .line 125
    .line 126
    invoke-virtual {v6, v0}, Lq8/Ld;->setPosition(I)V

    .line 127
    .line 128
    .line 129
    iget-object v0, v1, Lq8/g;->a0:Lq8/Ld;

    .line 130
    .line 131
    invoke-virtual {v0, v10}, Lq8/Ld;->setPosition(I)V

    .line 132
    .line 133
    .line 134
    :cond_8
    and-long/2addr v2, v15

    .line 135
    cmp-long v0, v2, v4

    .line 136
    .line 137
    if-eqz v0, :cond_9

    .line 138
    .line 139
    iget-object v0, v1, Lq8/g;->a0:Lq8/Ld;

    .line 140
    .line 141
    invoke-virtual {v0, v12}, Lq8/Ld;->o0(Lcom/apple/android/music/model/CollectionItemView;)V

    .line 142
    .line 143
    .line 144
    :cond_9
    iget-object v0, v1, Lq8/g;->Z:Lq8/Ld;

    .line 145
    .line 146
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->m()V

    .line 147
    .line 148
    .line 149
    iget-object v0, v1, Lq8/g;->a0:Lq8/Ld;

    .line 150
    .line 151
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->m()V

    .line 152
    .line 153
    .line 154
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

.method public final o0(Lcom/apple/android/music/common/R0;)V
    .locals 4

    .line 1
    iput-object p1, p0, Lq8/g;->h0:Lcom/apple/android/music/common/R0;

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/h;->j0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x20

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/h;->j0:J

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

.method public final p0(Ljava/util/List;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/apple/android/music/model/CollectionItemView;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lq8/g;->f0:Ljava/util/List;

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/h;->j0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x40

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/h;->j0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    const/16 p1, 0x141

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

.method public final q0(I)V
    .locals 4

    .line 1
    iput p1, p0, Lq8/g;->g0:I

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/h;->j0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x10

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/h;->j0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    const/16 p1, 0x142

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
    iget-wide v0, p0, Lq8/h;->j0:J

    .line 3
    .line 4
    const-wide/16 v2, 0x0

    .line 5
    .line 6
    cmp-long v0, v0, v2

    .line 7
    .line 8
    const/4 v1, 0x1

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    monitor-exit p0

    .line 12
    return v1

    .line 13
    :catchall_0
    move-exception v0

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 16
    iget-object v0, p0, Lq8/g;->Z:Lq8/Ld;

    .line 17
    .line 18
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->v()Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-eqz v0, :cond_1

    .line 23
    .line 24
    return v1

    .line 25
    :cond_1
    iget-object p0, p0, Lq8/g;->a0:Lq8/Ld;

    .line 26
    .line 27
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->v()Z

    .line 28
    .line 29
    .line 30
    move-result p0

    .line 31
    if-eqz p0, :cond_2

    .line 32
    .line 33
    return v1

    .line 34
    :cond_2
    const/4 p0, 0x0

    .line 35
    return p0

    .line 36
    :goto_0
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 37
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
    iput-wide v0, p0, Lq8/h;->j0:J

    .line 5
    .line 6
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 7
    iget-object v0, p0, Lq8/g;->Z:Lq8/Ld;

    .line 8
    .line 9
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->x()V

    .line 10
    .line 11
    .line 12
    iget-object v0, p0, Lq8/g;->a0:Lq8/Ld;

    .line 13
    .line 14
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->x()V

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
    move-exception v0

    .line 22
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 23
    throw v0
.end method
