.class public final Lq8/F8;
.super Lq8/E8;
.source "MusicApp"

# interfaces
.implements LU8/b$a;


# static fields
.field public static final i0:Landroid/util/SparseIntArray;


# instance fields
.field public final d0:Landroid/widget/FrameLayout;

.field public final e0:Landroid/view/View;

.field public final f0:Lcom/apple/android/music/common/views/CustomTextView;

.field public final g0:LU8/b;

.field public h0:J


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Landroid/util/SparseIntArray;

    .line 2
    .line 3
    invoke-direct {v0}, Landroid/util/SparseIntArray;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lq8/F8;->i0:Landroid/util/SparseIntArray;

    .line 7
    .line 8
    const v1, 0x7f0a06f7

    .line 9
    .line 10
    .line 11
    const/4 v2, 0x2

    .line 12
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public constructor <init>(Landroidx/databinding/f;Landroid/view/View;)V
    .locals 5

    .line 1
    sget-object v0, Lq8/F8;->i0:Landroid/util/SparseIntArray;

    .line 2
    .line 3
    const/4 v1, 0x5

    .line 4
    const/4 v2, 0x0

    .line 5
    invoke-static {p1, p2, v1, v2, v0}, Landroidx/databinding/ViewDataBinding;->C(Landroidx/databinding/f;Landroid/view/View;ILandroidx/databinding/ViewDataBinding$f;Landroid/util/SparseIntArray;)[Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    new-instance v1, Landroidx/databinding/p;

    .line 10
    .line 11
    const/4 v3, 0x2

    .line 12
    aget-object v3, v0, v3

    .line 13
    .line 14
    check-cast v3, Landroid/view/ViewStub;

    .line 15
    .line 16
    invoke-direct {v1, v3}, Landroidx/databinding/p;-><init>(Landroid/view/ViewStub;)V

    .line 17
    .line 18
    .line 19
    const/4 v3, 0x4

    .line 20
    aget-object v3, v0, v3

    .line 21
    .line 22
    check-cast v3, Landroid/widget/ImageView;

    .line 23
    .line 24
    invoke-direct {p0, p1, p2, v1, v3}, Lq8/E8;-><init>(Landroidx/databinding/f;Landroid/view/View;Landroidx/databinding/p;Landroid/widget/ImageView;)V

    .line 25
    .line 26
    .line 27
    const-wide/16 v3, -0x1

    .line 28
    .line 29
    iput-wide v3, p0, Lq8/F8;->h0:J

    .line 30
    .line 31
    const-class p1, Lq8/w0;

    .line 32
    .line 33
    invoke-virtual {p0, p1}, Landroidx/databinding/ViewDataBinding;->k(Ljava/lang/Class;)V

    .line 34
    .line 35
    .line 36
    iget-object p1, p0, Lq8/E8;->X:Landroidx/databinding/p;

    .line 37
    .line 38
    iput-object p0, p1, Landroidx/databinding/p;->e:Landroidx/databinding/ViewDataBinding;

    .line 39
    .line 40
    iget-object p1, p0, Lq8/E8;->Y:Landroid/widget/ImageView;

    .line 41
    .line 42
    invoke-virtual {p1, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 43
    .line 44
    .line 45
    const/4 p1, 0x0

    .line 46
    aget-object p1, v0, p1

    .line 47
    .line 48
    check-cast p1, Landroid/widget/FrameLayout;

    .line 49
    .line 50
    iput-object p1, p0, Lq8/F8;->d0:Landroid/widget/FrameLayout;

    .line 51
    .line 52
    invoke-virtual {p1, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 53
    .line 54
    .line 55
    const/4 p1, 0x1

    .line 56
    aget-object v1, v0, p1

    .line 57
    .line 58
    check-cast v1, Landroid/view/View;

    .line 59
    .line 60
    iput-object v1, p0, Lq8/F8;->e0:Landroid/view/View;

    .line 61
    .line 62
    invoke-virtual {v1, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 63
    .line 64
    .line 65
    const/4 v1, 0x3

    .line 66
    aget-object v0, v0, v1

    .line 67
    .line 68
    check-cast v0, Lcom/apple/android/music/common/views/CustomTextView;

    .line 69
    .line 70
    iput-object v0, p0, Lq8/F8;->f0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 71
    .line 72
    invoke-virtual {v0, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 73
    .line 74
    .line 75
    const v0, 0x7f0a02dc

    .line 76
    .line 77
    .line 78
    invoke-virtual {p2, v0, p0}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 79
    .line 80
    .line 81
    new-instance p2, LU8/b;

    .line 82
    .line 83
    invoke-direct {p2, p0, p1}, LU8/b;-><init>(LU8/b$a;I)V

    .line 84
    .line 85
    .line 86
    iput-object p2, p0, Lq8/F8;->g0:LU8/b;

    .line 87
    .line 88
    invoke-virtual {p0}, Lq8/F8;->x()V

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
    iget-wide p2, p0, Lq8/F8;->h0:J

    .line 11
    .line 12
    const-wide/16 v0, 0x1

    .line 13
    .line 14
    or-long/2addr p2, v0

    .line 15
    iput-wide p2, p0, Lq8/F8;->h0:J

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
    iget-wide p2, p0, Lq8/F8;->h0:J

    .line 28
    .line 29
    const-wide/16 v0, 0x10

    .line 30
    .line 31
    or-long/2addr p2, v0

    .line 32
    iput-wide p2, p0, Lq8/F8;->h0:J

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
    iget-object p2, p0, Lq8/E8;->b0:Lcom/apple/android/music/common/R0;

    .line 2
    .line 3
    iget v0, p0, Lq8/E8;->c0:I

    .line 4
    .line 5
    iget-object p0, p0, Lq8/E8;->Z:Lcom/apple/android/music/model/CollectionItemView;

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
    iput-boolean p1, p0, Lq8/E8;->a0:Z

    .line 13
    .line 14
    monitor-enter p0

    .line 15
    :try_start_0
    iget-wide p1, p0, Lq8/F8;->h0:J

    .line 16
    .line 17
    const-wide/16 v2, 0x2

    .line 18
    .line 19
    or-long/2addr p1, v2

    .line 20
    iput-wide p1, p0, Lq8/F8;->h0:J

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
    iput p1, p0, Lq8/E8;->c0:I

    .line 44
    .line 45
    monitor-enter p0

    .line 46
    :try_start_2
    iget-wide p1, p0, Lq8/F8;->h0:J

    .line 47
    .line 48
    const-wide/16 v2, 0x4

    .line 49
    .line 50
    or-long/2addr p1, v2

    .line 51
    iput-wide p1, p0, Lq8/F8;->h0:J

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
    iput-object p2, p0, Lq8/E8;->b0:Lcom/apple/android/music/common/R0;

    .line 71
    .line 72
    monitor-enter p0

    .line 73
    :try_start_4
    iget-wide p1, p0, Lq8/F8;->h0:J

    .line 74
    .line 75
    const-wide/16 v2, 0x8

    .line 76
    .line 77
    or-long/2addr p1, v2

    .line 78
    iput-wide p1, p0, Lq8/F8;->h0:J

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
    iput-object p2, p0, Lq8/E8;->Z:Lcom/apple/android/music/model/CollectionItemView;

    .line 102
    .line 103
    monitor-enter p0

    .line 104
    :try_start_6
    iget-wide p1, p0, Lq8/F8;->h0:J

    .line 105
    .line 106
    const-wide/16 v3, 0x1

    .line 107
    .line 108
    or-long/2addr p1, v3

    .line 109
    iput-wide p1, p0, Lq8/F8;->h0:J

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
    .locals 21

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v2, v1, Lq8/F8;->h0:J

    .line 5
    .line 6
    const-wide/16 v4, 0x0

    .line 7
    .line 8
    iput-wide v4, v1, Lq8/F8;->h0:J

    .line 9
    .line 10
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    iget-boolean v0, v1, Lq8/E8;->a0:Z

    .line 12
    .line 13
    iget v6, v1, Lq8/E8;->c0:I

    .line 14
    .line 15
    iget-object v7, v1, Lq8/E8;->b0:Lcom/apple/android/music/common/R0;

    .line 16
    .line 17
    iget-object v8, v1, Lq8/E8;->Z:Lcom/apple/android/music/model/CollectionItemView;

    .line 18
    .line 19
    const-wide/16 v9, 0x22

    .line 20
    .line 21
    and-long/2addr v9, v2

    .line 22
    cmp-long v9, v9, v4

    .line 23
    .line 24
    const/4 v10, 0x0

    .line 25
    if-eqz v9, :cond_1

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
    const/16 v11, 0x8

    .line 33
    .line 34
    goto :goto_1

    .line 35
    :cond_1
    :goto_0
    move v11, v10

    .line 36
    :goto_1
    const-wide/16 v12, 0x24

    .line 37
    .line 38
    and-long/2addr v12, v2

    .line 39
    cmp-long v12, v12, v4

    .line 40
    .line 41
    const-wide/16 v13, 0x28

    .line 42
    .line 43
    and-long/2addr v13, v2

    .line 44
    cmp-long v13, v13, v4

    .line 45
    .line 46
    const-wide/16 v14, 0x31

    .line 47
    .line 48
    and-long/2addr v14, v2

    .line 49
    cmp-long v14, v14, v4

    .line 50
    .line 51
    const-wide/16 v15, 0x21

    .line 52
    .line 53
    if-eqz v14, :cond_4

    .line 54
    .line 55
    and-long v17, v2, v15

    .line 56
    .line 57
    cmp-long v17, v17, v4

    .line 58
    .line 59
    if-eqz v17, :cond_2

    .line 60
    .line 61
    invoke-static {v8}, Lq8/G0;->b(Lcom/apple/android/music/model/CollectionItemView;)I

    .line 62
    .line 63
    .line 64
    move-result v17

    .line 65
    goto :goto_2

    .line 66
    :cond_2
    move/from16 v17, v10

    .line 67
    .line 68
    :goto_2
    if-eqz v8, :cond_3

    .line 69
    .line 70
    invoke-interface {v8}, Lcom/apple/android/music/model/CollectionItemView;->isInLibrary()Z

    .line 71
    .line 72
    .line 73
    move-result v10

    .line 74
    :cond_3
    move/from16 v20, v17

    .line 75
    .line 76
    move/from16 v17, v10

    .line 77
    .line 78
    move/from16 v10, v20

    .line 79
    .line 80
    goto :goto_3

    .line 81
    :cond_4
    move/from16 v17, v10

    .line 82
    .line 83
    :goto_3
    and-long/2addr v15, v2

    .line 84
    cmp-long v15, v15, v4

    .line 85
    .line 86
    if-eqz v15, :cond_6

    .line 87
    .line 88
    iget-object v15, v1, Lq8/E8;->X:Landroidx/databinding/p;

    .line 89
    .line 90
    invoke-virtual {v15}, Landroidx/databinding/p;->a()Z

    .line 91
    .line 92
    .line 93
    move-result v15

    .line 94
    if-eqz v15, :cond_5

    .line 95
    .line 96
    iget-object v15, v1, Lq8/E8;->X:Landroidx/databinding/p;

    .line 97
    .line 98
    iget-object v15, v15, Landroidx/databinding/p;->b:Landroidx/databinding/ViewDataBinding;

    .line 99
    .line 100
    move-wide/from16 v18, v4

    .line 101
    .line 102
    const/16 v4, 0x4b

    .line 103
    .line 104
    invoke-virtual {v15, v4, v8}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 105
    .line 106
    .line 107
    goto :goto_4

    .line 108
    :cond_5
    move-wide/from16 v18, v4

    .line 109
    .line 110
    :goto_4
    iget-object v4, v1, Lq8/F8;->e0:Landroid/view/View;

    .line 111
    .line 112
    invoke-virtual {v4, v10}, Landroid/view/View;->setVisibility(I)V

    .line 113
    .line 114
    .line 115
    iget-object v4, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 116
    .line 117
    invoke-interface {v4}, Landroidx/databinding/f;->p()Lq8/W2;

    .line 118
    .line 119
    .line 120
    move-result-object v4

    .line 121
    iget-object v5, v1, Lq8/F8;->f0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 122
    .line 123
    invoke-interface {v4, v5, v8}, Lq8/w0;->c(Lcom/apple/android/music/common/views/CustomTextView;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 124
    .line 125
    .line 126
    goto :goto_5

    .line 127
    :cond_6
    move-wide/from16 v18, v4

    .line 128
    .line 129
    :goto_5
    if-eqz v13, :cond_7

    .line 130
    .line 131
    iget-object v4, v1, Lq8/E8;->X:Landroidx/databinding/p;

    .line 132
    .line 133
    invoke-virtual {v4}, Landroidx/databinding/p;->a()Z

    .line 134
    .line 135
    .line 136
    move-result v4

    .line 137
    if-eqz v4, :cond_7

    .line 138
    .line 139
    iget-object v4, v1, Lq8/E8;->X:Landroidx/databinding/p;

    .line 140
    .line 141
    iget-object v4, v4, Landroidx/databinding/p;->b:Landroidx/databinding/ViewDataBinding;

    .line 142
    .line 143
    const/16 v5, 0x5f

    .line 144
    .line 145
    invoke-virtual {v4, v5, v7}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 146
    .line 147
    .line 148
    :cond_7
    if-eqz v9, :cond_a

    .line 149
    .line 150
    iget-object v4, v1, Lq8/E8;->X:Landroidx/databinding/p;

    .line 151
    .line 152
    invoke-virtual {v4}, Landroidx/databinding/p;->a()Z

    .line 153
    .line 154
    .line 155
    move-result v4

    .line 156
    if-eqz v4, :cond_8

    .line 157
    .line 158
    iget-object v4, v1, Lq8/E8;->X:Landroidx/databinding/p;

    .line 159
    .line 160
    iget-object v4, v4, Landroidx/databinding/p;->b:Landroidx/databinding/ViewDataBinding;

    .line 161
    .line 162
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 163
    .line 164
    .line 165
    move-result-object v0

    .line 166
    const/16 v5, 0xdb

    .line 167
    .line 168
    invoke-virtual {v4, v5, v0}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 169
    .line 170
    .line 171
    :cond_8
    iget-object v0, v1, Lq8/E8;->X:Landroidx/databinding/p;

    .line 172
    .line 173
    invoke-virtual {v0}, Landroidx/databinding/p;->a()Z

    .line 174
    .line 175
    .line 176
    move-result v0

    .line 177
    if-nez v0, :cond_9

    .line 178
    .line 179
    iget-object v0, v1, Lq8/E8;->X:Landroidx/databinding/p;

    .line 180
    .line 181
    iget-object v0, v0, Landroidx/databinding/p;->a:Landroid/view/ViewStub;

    .line 182
    .line 183
    invoke-virtual {v0, v11}, Landroid/view/ViewStub;->setVisibility(I)V

    .line 184
    .line 185
    .line 186
    :cond_9
    iget-object v0, v1, Lq8/E8;->Y:Landroid/widget/ImageView;

    .line 187
    .line 188
    invoke-virtual {v0, v11}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 189
    .line 190
    .line 191
    :cond_a
    if-eqz v12, :cond_b

    .line 192
    .line 193
    iget-object v0, v1, Lq8/E8;->X:Landroidx/databinding/p;

    .line 194
    .line 195
    invoke-virtual {v0}, Landroidx/databinding/p;->a()Z

    .line 196
    .line 197
    .line 198
    move-result v0

    .line 199
    if-eqz v0, :cond_b

    .line 200
    .line 201
    iget-object v0, v1, Lq8/E8;->X:Landroidx/databinding/p;

    .line 202
    .line 203
    iget-object v0, v0, Landroidx/databinding/p;->b:Landroidx/databinding/ViewDataBinding;

    .line 204
    .line 205
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 206
    .line 207
    .line 208
    move-result-object v4

    .line 209
    const/16 v5, 0x4c

    .line 210
    .line 211
    invoke-virtual {v0, v5, v4}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 212
    .line 213
    .line 214
    :cond_b
    if-eqz v14, :cond_c

    .line 215
    .line 216
    iget-object v0, v1, Lq8/E8;->X:Landroidx/databinding/p;

    .line 217
    .line 218
    invoke-virtual {v0}, Landroidx/databinding/p;->a()Z

    .line 219
    .line 220
    .line 221
    move-result v0

    .line 222
    if-eqz v0, :cond_c

    .line 223
    .line 224
    iget-object v0, v1, Lq8/E8;->X:Landroidx/databinding/p;

    .line 225
    .line 226
    iget-object v0, v0, Landroidx/databinding/p;->b:Landroidx/databinding/ViewDataBinding;

    .line 227
    .line 228
    invoke-static/range {v17 .. v17}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 229
    .line 230
    .line 231
    move-result-object v4

    .line 232
    const/16 v5, 0xe9

    .line 233
    .line 234
    invoke-virtual {v0, v5, v4}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 235
    .line 236
    .line 237
    :cond_c
    const-wide/16 v4, 0x20

    .line 238
    .line 239
    and-long/2addr v2, v4

    .line 240
    cmp-long v0, v2, v18

    .line 241
    .line 242
    if-eqz v0, :cond_d

    .line 243
    .line 244
    iget-object v0, v1, Lq8/F8;->d0:Landroid/widget/FrameLayout;

    .line 245
    .line 246
    iget-object v2, v1, Lq8/F8;->g0:LU8/b;

    .line 247
    .line 248
    invoke-virtual {v0, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 249
    .line 250
    .line 251
    :cond_d
    iget-object v0, v1, Lq8/E8;->X:Landroidx/databinding/p;

    .line 252
    .line 253
    iget-object v0, v0, Landroidx/databinding/p;->b:Landroidx/databinding/ViewDataBinding;

    .line 254
    .line 255
    if-eqz v0, :cond_e

    .line 256
    .line 257
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->m()V

    .line 258
    .line 259
    .line 260
    :cond_e
    return-void

    .line 261
    :catchall_0
    move-exception v0

    .line 262
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 263
    throw v0
.end method

.method public final v()Z
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-wide v0, p0, Lq8/F8;->h0:J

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
    iput-wide v0, p0, Lq8/F8;->h0:J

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
