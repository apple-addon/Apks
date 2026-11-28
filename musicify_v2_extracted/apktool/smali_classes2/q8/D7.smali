.class public final Lq8/D7;
.super Lq8/C7;
.source "MusicApp"

# interfaces
.implements LU8/b$a;


# static fields
.field public static final j0:Landroid/util/SparseIntArray;


# instance fields
.field public final e0:Landroid/widget/FrameLayout;

.field public final f0:Landroid/view/View;

.field public final g0:Lcom/apple/android/music/common/views/CustomTextView;

.field public final h0:LU8/b;

.field public i0:J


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
    sput-object v0, Lq8/D7;->j0:Landroid/util/SparseIntArray;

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
    sget-object v0, Lq8/D7;->j0:Landroid/util/SparseIntArray;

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
    invoke-direct {p0, p1, p2, v1, v3}, Lq8/C7;-><init>(Landroidx/databinding/f;Landroid/view/View;Landroidx/databinding/p;Landroid/widget/ImageView;)V

    .line 25
    .line 26
    .line 27
    const-wide/16 v3, -0x1

    .line 28
    .line 29
    iput-wide v3, p0, Lq8/D7;->i0:J

    .line 30
    .line 31
    const-class p1, Lq8/w0;

    .line 32
    .line 33
    invoke-virtual {p0, p1}, Landroidx/databinding/ViewDataBinding;->k(Ljava/lang/Class;)V

    .line 34
    .line 35
    .line 36
    iget-object p1, p0, Lq8/C7;->X:Landroidx/databinding/p;

    .line 37
    .line 38
    iput-object p0, p1, Landroidx/databinding/p;->e:Landroidx/databinding/ViewDataBinding;

    .line 39
    .line 40
    iget-object p1, p0, Lq8/C7;->Y:Landroid/widget/ImageView;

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
    iput-object p1, p0, Lq8/D7;->e0:Landroid/widget/FrameLayout;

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
    iput-object v1, p0, Lq8/D7;->f0:Landroid/view/View;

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
    iput-object v0, p0, Lq8/D7;->g0:Lcom/apple/android/music/common/views/CustomTextView;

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
    iput-object p2, p0, Lq8/D7;->h0:LU8/b;

    .line 87
    .line 88
    invoke-virtual {p0}, Lq8/D7;->x()V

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
    iget-wide p2, p0, Lq8/D7;->i0:J

    .line 11
    .line 12
    const-wide/16 v0, 0x1

    .line 13
    .line 14
    or-long/2addr p2, v0

    .line 15
    iput-wide p2, p0, Lq8/D7;->i0:J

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
    iget-wide p2, p0, Lq8/D7;->i0:J

    .line 28
    .line 29
    const-wide/16 v0, 0x20

    .line 30
    .line 31
    or-long/2addr p2, v0

    .line 32
    iput-wide p2, p0, Lq8/D7;->i0:J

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
    iget-object p2, p0, Lq8/C7;->b0:Lcom/apple/android/music/common/R0;

    .line 2
    .line 3
    iget v0, p0, Lq8/C7;->c0:I

    .line 4
    .line 5
    iget-object p0, p0, Lq8/C7;->Z:Lcom/apple/android/music/model/CollectionItemView;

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
    iput-boolean p1, p0, Lq8/C7;->a0:Z

    .line 13
    .line 14
    monitor-enter p0

    .line 15
    :try_start_0
    iget-wide p1, p0, Lq8/D7;->i0:J

    .line 16
    .line 17
    const-wide/16 v2, 0x2

    .line 18
    .line 19
    or-long/2addr p1, v2

    .line 20
    iput-wide p1, p0, Lq8/D7;->i0:J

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
    iput p1, p0, Lq8/C7;->c0:I

    .line 44
    .line 45
    monitor-enter p0

    .line 46
    :try_start_2
    iget-wide p1, p0, Lq8/D7;->i0:J

    .line 47
    .line 48
    const-wide/16 v2, 0x4

    .line 49
    .line 50
    or-long/2addr p1, v2

    .line 51
    iput-wide p1, p0, Lq8/D7;->i0:J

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
    iput-object p2, p0, Lq8/C7;->b0:Lcom/apple/android/music/common/R0;

    .line 71
    .line 72
    monitor-enter p0

    .line 73
    :try_start_4
    iget-wide p1, p0, Lq8/D7;->i0:J

    .line 74
    .line 75
    const-wide/16 v2, 0x8

    .line 76
    .line 77
    or-long/2addr p1, v2

    .line 78
    iput-wide p1, p0, Lq8/D7;->i0:J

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
    iput-object p2, p0, Lq8/C7;->Z:Lcom/apple/android/music/model/CollectionItemView;

    .line 102
    .line 103
    monitor-enter p0

    .line 104
    :try_start_6
    iget-wide p1, p0, Lq8/D7;->i0:J

    .line 105
    .line 106
    const-wide/16 v3, 0x1

    .line 107
    .line 108
    or-long/2addr p1, v3

    .line 109
    iput-wide p1, p0, Lq8/D7;->i0:J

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
    const/16 v2, 0xaf

    .line 123
    .line 124
    if-ne v2, p1, :cond_4

    .line 125
    .line 126
    check-cast p2, Ljava/lang/Integer;

    .line 127
    .line 128
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 129
    .line 130
    .line 131
    move-result p1

    .line 132
    iput p1, p0, Lq8/C7;->d0:I

    .line 133
    .line 134
    monitor-enter p0

    .line 135
    :try_start_8
    iget-wide p1, p0, Lq8/D7;->i0:J

    .line 136
    .line 137
    const-wide/16 v3, 0x10

    .line 138
    .line 139
    or-long/2addr p1, v3

    .line 140
    iput-wide p1, p0, Lq8/D7;->i0:J

    .line 141
    .line 142
    monitor-exit p0
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_4

    .line 143
    invoke-virtual {p0, v2}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 144
    .line 145
    .line 146
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 147
    .line 148
    .line 149
    return v0

    .line 150
    :catchall_4
    move-exception p1

    .line 151
    :try_start_9
    monitor-exit p0
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_4

    .line 152
    throw p1

    .line 153
    :cond_4
    return v1
.end method

.method public final l()V
    .locals 31

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v2, v1, Lq8/D7;->i0:J

    .line 5
    .line 6
    const-wide/16 v4, 0x0

    .line 7
    .line 8
    iput-wide v4, v1, Lq8/D7;->i0:J

    .line 9
    .line 10
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    iget-boolean v0, v1, Lq8/C7;->a0:Z

    .line 12
    .line 13
    iget v6, v1, Lq8/C7;->c0:I

    .line 14
    .line 15
    iget-object v7, v1, Lq8/C7;->b0:Lcom/apple/android/music/common/R0;

    .line 16
    .line 17
    iget-object v11, v1, Lq8/C7;->Z:Lcom/apple/android/music/model/CollectionItemView;

    .line 18
    .line 19
    iget v8, v1, Lq8/C7;->d0:I

    .line 20
    .line 21
    const-wide/16 v19, 0x42

    .line 22
    .line 23
    and-long v9, v2, v19

    .line 24
    .line 25
    cmp-long v9, v9, v4

    .line 26
    .line 27
    const/16 v10, 0x8

    .line 28
    .line 29
    const/4 v12, 0x0

    .line 30
    if-eqz v9, :cond_1

    .line 31
    .line 32
    sget v9, Lq8/I8;->b:I

    .line 33
    .line 34
    if-eqz v0, :cond_0

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_0
    move v9, v10

    .line 38
    goto :goto_1

    .line 39
    :cond_1
    :goto_0
    move v9, v12

    .line 40
    :goto_1
    const-wide/16 v21, 0x54

    .line 41
    .line 42
    and-long v13, v2, v21

    .line 43
    .line 44
    cmp-long v13, v13, v4

    .line 45
    .line 46
    if-eqz v13, :cond_5

    .line 47
    .line 48
    if-ne v6, v8, :cond_2

    .line 49
    .line 50
    const/4 v8, 0x1

    .line 51
    goto :goto_2

    .line 52
    :cond_2
    move v8, v12

    .line 53
    :goto_2
    if-eqz v13, :cond_4

    .line 54
    .line 55
    if-eqz v8, :cond_3

    .line 56
    .line 57
    const-wide/16 v13, 0x100

    .line 58
    .line 59
    :goto_3
    or-long/2addr v2, v13

    .line 60
    goto :goto_4

    .line 61
    :cond_3
    const-wide/16 v13, 0x80

    .line 62
    .line 63
    goto :goto_3

    .line 64
    :cond_4
    :goto_4
    if-eqz v8, :cond_5

    .line 65
    .line 66
    goto :goto_5

    .line 67
    :cond_5
    move v10, v12

    .line 68
    :goto_5
    const-wide/16 v13, 0x48

    .line 69
    .line 70
    and-long/2addr v13, v2

    .line 71
    cmp-long v23, v13, v4

    .line 72
    .line 73
    const-wide/16 v13, 0x61

    .line 74
    .line 75
    and-long/2addr v13, v2

    .line 76
    cmp-long v24, v13, v4

    .line 77
    .line 78
    if-eqz v24, :cond_6

    .line 79
    .line 80
    if-eqz v11, :cond_6

    .line 81
    .line 82
    invoke-interface {v11}, Lcom/apple/android/music/model/CollectionItemView;->isInLibrary()Z

    .line 83
    .line 84
    .line 85
    move-result v12

    .line 86
    :cond_6
    move/from16 v25, v12

    .line 87
    .line 88
    const-wide/16 v12, 0x41

    .line 89
    .line 90
    and-long/2addr v12, v2

    .line 91
    cmp-long v8, v12, v4

    .line 92
    .line 93
    if-eqz v8, :cond_8

    .line 94
    .line 95
    iget-object v8, v1, Lq8/C7;->X:Landroidx/databinding/p;

    .line 96
    .line 97
    invoke-virtual {v8}, Landroidx/databinding/p;->a()Z

    .line 98
    .line 99
    .line 100
    move-result v8

    .line 101
    if-eqz v8, :cond_7

    .line 102
    .line 103
    iget-object v8, v1, Lq8/C7;->X:Landroidx/databinding/p;

    .line 104
    .line 105
    iget-object v8, v8, Landroidx/databinding/p;->b:Landroidx/databinding/ViewDataBinding;

    .line 106
    .line 107
    const/16 v12, 0x4b

    .line 108
    .line 109
    invoke-virtual {v8, v12, v11}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 110
    .line 111
    .line 112
    :cond_7
    iget-object v8, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 113
    .line 114
    check-cast v8, Lq8/w0;

    .line 115
    .line 116
    move v12, v9

    .line 117
    iget-object v9, v1, Lq8/D7;->f0:Landroid/view/View;

    .line 118
    .line 119
    const/4 v15, 0x0

    .line 120
    const/16 v16, 0x0

    .line 121
    .line 122
    move v13, v10

    .line 123
    const/4 v10, 0x0

    .line 124
    move v14, v12

    .line 125
    const/4 v12, 0x0

    .line 126
    move/from16 v17, v13

    .line 127
    .line 128
    const/4 v13, 0x0

    .line 129
    move/from16 v18, v14

    .line 130
    .line 131
    const/4 v14, 0x0

    .line 132
    move/from16 v26, v17

    .line 133
    .line 134
    const/16 v17, 0x0

    .line 135
    .line 136
    move/from16 v27, v18

    .line 137
    .line 138
    const/16 v18, 0x0

    .line 139
    .line 140
    move/from16 v28, v27

    .line 141
    .line 142
    move-wide/from16 v29, v4

    .line 143
    .line 144
    move/from16 v4, v26

    .line 145
    .line 146
    move-wide/from16 v26, v29

    .line 147
    .line 148
    invoke-static/range {v8 .. v18}, Lq8/G0;->m(Lq8/w0;Landroid/view/View;Ljava/lang/String;Lcom/apple/android/music/model/CollectionItemView;Lj7/a;Lcom/apple/android/music/i0;[Ljava/lang/String;Ljava/lang/Integer;Lq8/G0$c;FLcom/apple/android/music/model/ArtworkVariantType;)V

    .line 149
    .line 150
    .line 151
    iget-object v5, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 152
    .line 153
    invoke-interface {v5}, Landroidx/databinding/f;->p()Lq8/W2;

    .line 154
    .line 155
    .line 156
    move-result-object v5

    .line 157
    iget-object v8, v1, Lq8/D7;->g0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 158
    .line 159
    invoke-interface {v5, v8, v11}, Lq8/w0;->c(Lcom/apple/android/music/common/views/CustomTextView;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 160
    .line 161
    .line 162
    goto :goto_6

    .line 163
    :cond_8
    move-wide/from16 v26, v4

    .line 164
    .line 165
    move/from16 v28, v9

    .line 166
    .line 167
    move v4, v10

    .line 168
    :goto_6
    if-eqz v23, :cond_9

    .line 169
    .line 170
    iget-object v5, v1, Lq8/C7;->X:Landroidx/databinding/p;

    .line 171
    .line 172
    invoke-virtual {v5}, Landroidx/databinding/p;->a()Z

    .line 173
    .line 174
    .line 175
    move-result v5

    .line 176
    if-eqz v5, :cond_9

    .line 177
    .line 178
    iget-object v5, v1, Lq8/C7;->X:Landroidx/databinding/p;

    .line 179
    .line 180
    iget-object v5, v5, Landroidx/databinding/p;->b:Landroidx/databinding/ViewDataBinding;

    .line 181
    .line 182
    const/16 v8, 0x5f

    .line 183
    .line 184
    invoke-virtual {v5, v8, v7}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 185
    .line 186
    .line 187
    :cond_9
    const-wide/16 v7, 0x44

    .line 188
    .line 189
    and-long/2addr v7, v2

    .line 190
    cmp-long v5, v7, v26

    .line 191
    .line 192
    if-eqz v5, :cond_a

    .line 193
    .line 194
    iget-object v5, v1, Lq8/C7;->X:Landroidx/databinding/p;

    .line 195
    .line 196
    invoke-virtual {v5}, Landroidx/databinding/p;->a()Z

    .line 197
    .line 198
    .line 199
    move-result v5

    .line 200
    if-eqz v5, :cond_a

    .line 201
    .line 202
    iget-object v5, v1, Lq8/C7;->X:Landroidx/databinding/p;

    .line 203
    .line 204
    iget-object v5, v5, Landroidx/databinding/p;->b:Landroidx/databinding/ViewDataBinding;

    .line 205
    .line 206
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 207
    .line 208
    .line 209
    move-result-object v6

    .line 210
    const/16 v7, 0x4c

    .line 211
    .line 212
    invoke-virtual {v5, v7, v6}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 213
    .line 214
    .line 215
    :cond_a
    and-long v5, v2, v19

    .line 216
    .line 217
    cmp-long v5, v5, v26

    .line 218
    .line 219
    if-eqz v5, :cond_e

    .line 220
    .line 221
    iget-object v5, v1, Lq8/C7;->X:Landroidx/databinding/p;

    .line 222
    .line 223
    invoke-virtual {v5}, Landroidx/databinding/p;->a()Z

    .line 224
    .line 225
    .line 226
    move-result v5

    .line 227
    if-eqz v5, :cond_b

    .line 228
    .line 229
    iget-object v5, v1, Lq8/C7;->X:Landroidx/databinding/p;

    .line 230
    .line 231
    iget-object v5, v5, Landroidx/databinding/p;->b:Landroidx/databinding/ViewDataBinding;

    .line 232
    .line 233
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 234
    .line 235
    .line 236
    move-result-object v0

    .line 237
    const/16 v6, 0xdb

    .line 238
    .line 239
    invoke-virtual {v5, v6, v0}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 240
    .line 241
    .line 242
    :cond_b
    iget-object v0, v1, Lq8/C7;->X:Landroidx/databinding/p;

    .line 243
    .line 244
    invoke-virtual {v0}, Landroidx/databinding/p;->a()Z

    .line 245
    .line 246
    .line 247
    move-result v0

    .line 248
    if-eqz v0, :cond_c

    .line 249
    .line 250
    iget-object v0, v1, Lq8/C7;->X:Landroidx/databinding/p;

    .line 251
    .line 252
    iget-object v0, v0, Landroidx/databinding/p;->b:Landroidx/databinding/ViewDataBinding;

    .line 253
    .line 254
    invoke-static/range {v28 .. v28}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 255
    .line 256
    .line 257
    move-result-object v5

    .line 258
    const/16 v6, 0x4d

    .line 259
    .line 260
    invoke-virtual {v0, v6, v5}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 261
    .line 262
    .line 263
    :cond_c
    iget-object v0, v1, Lq8/C7;->X:Landroidx/databinding/p;

    .line 264
    .line 265
    invoke-virtual {v0}, Landroidx/databinding/p;->a()Z

    .line 266
    .line 267
    .line 268
    move-result v0

    .line 269
    if-nez v0, :cond_d

    .line 270
    .line 271
    iget-object v0, v1, Lq8/C7;->X:Landroidx/databinding/p;

    .line 272
    .line 273
    iget-object v0, v0, Landroidx/databinding/p;->a:Landroid/view/ViewStub;

    .line 274
    .line 275
    move/from16 v12, v28

    .line 276
    .line 277
    invoke-virtual {v0, v12}, Landroid/view/ViewStub;->setVisibility(I)V

    .line 278
    .line 279
    .line 280
    goto :goto_7

    .line 281
    :cond_d
    move/from16 v12, v28

    .line 282
    .line 283
    :goto_7
    iget-object v0, v1, Lq8/C7;->Y:Landroid/widget/ImageView;

    .line 284
    .line 285
    invoke-virtual {v0, v12}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 286
    .line 287
    .line 288
    :cond_e
    if-eqz v24, :cond_f

    .line 289
    .line 290
    iget-object v0, v1, Lq8/C7;->X:Landroidx/databinding/p;

    .line 291
    .line 292
    invoke-virtual {v0}, Landroidx/databinding/p;->a()Z

    .line 293
    .line 294
    .line 295
    move-result v0

    .line 296
    if-eqz v0, :cond_f

    .line 297
    .line 298
    iget-object v0, v1, Lq8/C7;->X:Landroidx/databinding/p;

    .line 299
    .line 300
    iget-object v0, v0, Landroidx/databinding/p;->b:Landroidx/databinding/ViewDataBinding;

    .line 301
    .line 302
    invoke-static/range {v25 .. v25}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 303
    .line 304
    .line 305
    move-result-object v5

    .line 306
    const/16 v6, 0xe9

    .line 307
    .line 308
    invoke-virtual {v0, v6, v5}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 309
    .line 310
    .line 311
    :cond_f
    const-wide/16 v5, 0x40

    .line 312
    .line 313
    and-long/2addr v5, v2

    .line 314
    cmp-long v0, v5, v26

    .line 315
    .line 316
    if-eqz v0, :cond_10

    .line 317
    .line 318
    iget-object v0, v1, Lq8/D7;->e0:Landroid/widget/FrameLayout;

    .line 319
    .line 320
    iget-object v5, v1, Lq8/D7;->h0:LU8/b;

    .line 321
    .line 322
    invoke-virtual {v0, v5}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 323
    .line 324
    .line 325
    iget-object v0, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 326
    .line 327
    invoke-interface {v0}, Landroidx/databinding/f;->p()Lq8/W2;

    .line 328
    .line 329
    .line 330
    move-result-object v5

    .line 331
    iget-object v6, v1, Lq8/D7;->e0:Landroid/widget/FrameLayout;

    .line 332
    .line 333
    invoke-virtual {v6}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 334
    .line 335
    .line 336
    move-result-object v0

    .line 337
    const v7, 0x7f07013a

    .line 338
    .line 339
    .line 340
    invoke-virtual {v0, v7}, Landroid/content/res/Resources;->getDimension(I)F

    .line 341
    .line 342
    .line 343
    move-result v7

    .line 344
    const/4 v10, 0x0

    .line 345
    const/4 v8, 0x0

    .line 346
    const/4 v9, 0x0

    .line 347
    invoke-interface/range {v5 .. v10}, Lq8/w0;->u(Landroid/view/View;FFLcom/apple/android/music/model/CollectionItemView;I)V

    .line 348
    .line 349
    .line 350
    :cond_10
    and-long v2, v2, v21

    .line 351
    .line 352
    cmp-long v0, v2, v26

    .line 353
    .line 354
    if-eqz v0, :cond_11

    .line 355
    .line 356
    iget-object v0, v1, Lq8/D7;->f0:Landroid/view/View;

    .line 357
    .line 358
    invoke-virtual {v0, v4}, Landroid/view/View;->setVisibility(I)V

    .line 359
    .line 360
    .line 361
    :cond_11
    iget-object v0, v1, Lq8/C7;->X:Landroidx/databinding/p;

    .line 362
    .line 363
    iget-object v0, v0, Landroidx/databinding/p;->b:Landroidx/databinding/ViewDataBinding;

    .line 364
    .line 365
    if-eqz v0, :cond_12

    .line 366
    .line 367
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->m()V

    .line 368
    .line 369
    .line 370
    :cond_12
    return-void

    .line 371
    :catchall_0
    move-exception v0

    .line 372
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 373
    throw v0
.end method

.method public final v()Z
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-wide v0, p0, Lq8/D7;->i0:J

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
    iput-wide v0, p0, Lq8/D7;->i0:J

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
