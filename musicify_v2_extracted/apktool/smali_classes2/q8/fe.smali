.class public final Lq8/fe;
.super Lq8/y8;
.source "MusicApp"

# interfaces
.implements LU8/c$a;
.implements LU8/b$a;


# static fields
.field public static final l0:Landroid/util/SparseIntArray;


# instance fields
.field public final f0:Landroid/widget/FrameLayout;

.field public final g0:Lcom/apple/android/music/common/views/CustomTextView;

.field public final h0:LU8/c;

.field public final i0:LU8/b;

.field public final j0:LU8/b;

.field public k0:J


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
    sput-object v0, Lq8/fe;->l0:Landroid/util/SparseIntArray;

    .line 7
    .line 8
    const v1, 0x7f0a0630

    .line 9
    .line 10
    .line 11
    const/4 v2, 0x7

    .line 12
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public constructor <init>(Landroidx/databinding/f;Landroid/view/View;)V
    .locals 13

    .line 1
    sget-object v0, Lq8/fe;->l0:Landroid/util/SparseIntArray;

    .line 2
    .line 3
    const/16 v1, 0x8

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-static {p1, p2, v1, v2, v0}, Landroidx/databinding/ViewDataBinding;->C(Landroidx/databinding/f;Landroid/view/View;ILandroidx/databinding/ViewDataBinding$f;Landroid/util/SparseIntArray;)[Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    const/4 v1, 0x3

    .line 11
    aget-object v3, v0, v1

    .line 12
    .line 13
    move-object v9, v3

    .line 14
    check-cast v9, Lcom/apple/android/music/common/views/CustomTextView;

    .line 15
    .line 16
    const/4 v3, 0x5

    .line 17
    aget-object v3, v0, v3

    .line 18
    .line 19
    move-object v10, v3

    .line 20
    check-cast v10, Lcom/apple/android/music/common/views/CustomTextView;

    .line 21
    .line 22
    const/4 v3, 0x4

    .line 23
    aget-object v3, v0, v3

    .line 24
    .line 25
    move-object v11, v3

    .line 26
    check-cast v11, Lcom/apple/android/music/common/views/CustomTextView;

    .line 27
    .line 28
    const/4 v3, 0x7

    .line 29
    aget-object v3, v0, v3

    .line 30
    .line 31
    check-cast v3, Landroid/widget/FrameLayout;

    .line 32
    .line 33
    const/4 v3, 0x2

    .line 34
    aget-object v4, v0, v3

    .line 35
    .line 36
    move-object v6, v4

    .line 37
    check-cast v6, Landroid/widget/ImageView;

    .line 38
    .line 39
    const/4 v12, 0x1

    .line 40
    aget-object v4, v0, v12

    .line 41
    .line 42
    move-object v8, v4

    .line 43
    check-cast v8, Lcom/apple/android/music/common/CustomImageView;

    .line 44
    .line 45
    move-object v4, p0

    .line 46
    move-object v7, p1

    .line 47
    move-object v5, p2

    .line 48
    invoke-direct/range {v4 .. v11}, Lq8/y8;-><init>(Landroid/view/View;Landroid/widget/ImageView;Landroidx/databinding/f;Lcom/apple/android/music/common/CustomImageView;Lcom/apple/android/music/common/views/CustomTextView;Lcom/apple/android/music/common/views/CustomTextView;Lcom/apple/android/music/common/views/CustomTextView;)V

    .line 49
    .line 50
    .line 51
    const-wide/16 p0, -0x1

    .line 52
    .line 53
    iput-wide p0, v4, Lq8/fe;->k0:J

    .line 54
    .line 55
    const-class p0, Lq8/w0;

    .line 56
    .line 57
    invoke-virtual {v4, p0}, Landroidx/databinding/ViewDataBinding;->k(Ljava/lang/Class;)V

    .line 58
    .line 59
    .line 60
    iget-object p0, v4, Lq8/y8;->a0:Landroid/view/View;

    .line 61
    .line 62
    check-cast p0, Lcom/apple/android/music/common/views/CustomTextView;

    .line 63
    .line 64
    invoke-virtual {p0, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 65
    .line 66
    .line 67
    iget-object p0, v4, Lq8/y8;->Z:Landroid/view/View;

    .line 68
    .line 69
    check-cast p0, Lcom/apple/android/music/common/views/CustomTextView;

    .line 70
    .line 71
    invoke-virtual {p0, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 72
    .line 73
    .line 74
    iget-object p0, v4, Lq8/y8;->b0:Landroid/view/View;

    .line 75
    .line 76
    check-cast p0, Lcom/apple/android/music/common/views/CustomTextView;

    .line 77
    .line 78
    invoke-virtual {p0, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 79
    .line 80
    .line 81
    iget-object p0, v4, Lq8/y8;->c0:Landroid/view/View;

    .line 82
    .line 83
    check-cast p0, Landroid/widget/ImageView;

    .line 84
    .line 85
    invoke-virtual {p0, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 86
    .line 87
    .line 88
    iget-object p0, v4, Lq8/y8;->d0:Landroid/view/View;

    .line 89
    .line 90
    check-cast p0, Lcom/apple/android/music/common/CustomImageView;

    .line 91
    .line 92
    invoke-virtual {p0, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 93
    .line 94
    .line 95
    const/4 p0, 0x0

    .line 96
    aget-object p0, v0, p0

    .line 97
    .line 98
    check-cast p0, Landroid/widget/FrameLayout;

    .line 99
    .line 100
    iput-object p0, v4, Lq8/fe;->f0:Landroid/widget/FrameLayout;

    .line 101
    .line 102
    invoke-virtual {p0, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 103
    .line 104
    .line 105
    const/4 p0, 0x6

    .line 106
    aget-object p0, v0, p0

    .line 107
    .line 108
    check-cast p0, Lcom/apple/android/music/common/views/CustomTextView;

    .line 109
    .line 110
    iput-object p0, v4, Lq8/fe;->g0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 111
    .line 112
    invoke-virtual {p0, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 113
    .line 114
    .line 115
    const p0, 0x7f0a02dc

    .line 116
    .line 117
    .line 118
    invoke-virtual {v5, p0, v4}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 119
    .line 120
    .line 121
    new-instance p0, LU8/c;

    .line 122
    .line 123
    invoke-direct {p0, v4, v3}, LU8/c;-><init>(LU8/c$a;I)V

    .line 124
    .line 125
    .line 126
    iput-object p0, v4, Lq8/fe;->h0:LU8/c;

    .line 127
    .line 128
    new-instance p0, LU8/b;

    .line 129
    .line 130
    invoke-direct {p0, v4, v1}, LU8/b;-><init>(LU8/b$a;I)V

    .line 131
    .line 132
    .line 133
    iput-object p0, v4, Lq8/fe;->i0:LU8/b;

    .line 134
    .line 135
    new-instance p0, LU8/b;

    .line 136
    .line 137
    invoke-direct {p0, v4, v12}, LU8/b;-><init>(LU8/b$a;I)V

    .line 138
    .line 139
    .line 140
    iput-object p0, v4, Lq8/fe;->j0:LU8/b;

    .line 141
    .line 142
    invoke-virtual {v4}, Lq8/fe;->x()V

    .line 143
    .line 144
    .line 145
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
    iget-wide p2, p0, Lq8/fe;->k0:J

    .line 11
    .line 12
    const-wide/16 v0, 0x1

    .line 13
    .line 14
    or-long/2addr p2, v0

    .line 15
    iput-wide p2, p0, Lq8/fe;->k0:J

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
    iget-wide p2, p0, Lq8/fe;->k0:J

    .line 28
    .line 29
    const-wide/16 v0, 0x8

    .line 30
    .line 31
    or-long/2addr p2, v0

    .line 32
    iput-wide p2, p0, Lq8/fe;->k0:J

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
    const/16 p3, 0x172

    .line 40
    .line 41
    if-ne p2, p3, :cond_3

    .line 42
    .line 43
    monitor-enter p0

    .line 44
    :try_start_2
    iget-wide p2, p0, Lq8/fe;->k0:J

    .line 45
    .line 46
    const-wide/16 v0, 0x10

    .line 47
    .line 48
    or-long/2addr p2, v0

    .line 49
    iput-wide p2, p0, Lq8/fe;->k0:J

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
    const/16 p3, 0x1b9

    .line 57
    .line 58
    if-ne p2, p3, :cond_4

    .line 59
    .line 60
    monitor-enter p0

    .line 61
    :try_start_3
    iget-wide p2, p0, Lq8/fe;->k0:J

    .line 62
    .line 63
    const-wide/16 v0, 0x20

    .line 64
    .line 65
    or-long/2addr p2, v0

    .line 66
    iput-wide p2, p0, Lq8/fe;->k0:J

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
    const/4 v0, 0x1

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
    iget-object p2, p0, Lq8/y8;->X:Lcom/apple/android/music/common/R0;

    .line 9
    .line 10
    iget-object p0, p0, Lq8/y8;->e0:Lcom/apple/android/music/model/CollectionItemView;

    .line 11
    .line 12
    if-eqz p2, :cond_2

    .line 13
    .line 14
    invoke-interface {p2, p1, p0}, Lcom/apple/android/music/common/R0;->b(Landroid/view/View;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 15
    .line 16
    .line 17
    return-void

    .line 18
    :cond_1
    iget-object p2, p0, Lq8/y8;->X:Lcom/apple/android/music/common/R0;

    .line 19
    .line 20
    iget v0, p0, Lq8/y8;->Y:I

    .line 21
    .line 22
    iget-object p0, p0, Lq8/y8;->e0:Lcom/apple/android/music/model/CollectionItemView;

    .line 23
    .line 24
    if-eqz p2, :cond_2

    .line 25
    .line 26
    invoke-interface {p2, v0, p1, p0}, Lcom/apple/android/music/common/R0;->z(ILandroid/view/View;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 27
    .line 28
    .line 29
    :cond_2
    :goto_0
    return-void
.end method

.method public final c(Landroid/view/View;)Z
    .locals 2

    .line 1
    iget-object v0, p0, Lq8/y8;->X:Lcom/apple/android/music/common/R0;

    .line 2
    .line 3
    iget v1, p0, Lq8/y8;->Y:I

    .line 4
    .line 5
    iget-object p0, p0, Lq8/y8;->e0:Lcom/apple/android/music/model/CollectionItemView;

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
    iput p1, p0, Lq8/y8;->Y:I

    .line 13
    .line 14
    monitor-enter p0

    .line 15
    :try_start_0
    iget-wide p1, p0, Lq8/fe;->k0:J

    .line 16
    .line 17
    const-wide/16 v2, 0x2

    .line 18
    .line 19
    or-long/2addr p1, v2

    .line 20
    iput-wide p1, p0, Lq8/fe;->k0:J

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
    iput-object p2, p0, Lq8/y8;->e0:Lcom/apple/android/music/model/CollectionItemView;

    .line 44
    .line 45
    monitor-enter p0

    .line 46
    :try_start_2
    iget-wide p1, p0, Lq8/fe;->k0:J

    .line 47
    .line 48
    const-wide/16 v3, 0x1

    .line 49
    .line 50
    or-long/2addr p1, v3

    .line 51
    iput-wide p1, p0, Lq8/fe;->k0:J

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
    iput-object p2, p0, Lq8/y8;->X:Lcom/apple/android/music/common/R0;

    .line 71
    .line 72
    monitor-enter p0

    .line 73
    :try_start_4
    iget-wide p1, p0, Lq8/fe;->k0:J

    .line 74
    .line 75
    const-wide/16 v3, 0x4

    .line 76
    .line 77
    or-long/2addr p1, v3

    .line 78
    iput-wide p1, p0, Lq8/fe;->k0:J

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
    iget-wide v2, v1, Lq8/fe;->k0:J

    .line 5
    .line 6
    const-wide/16 v4, 0x0

    .line 7
    .line 8
    iput-wide v4, v1, Lq8/fe;->k0:J

    .line 9
    .line 10
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    iget-object v0, v1, Lq8/y8;->e0:Lcom/apple/android/music/model/CollectionItemView;

    .line 12
    .line 13
    const-wide/16 v6, 0x79

    .line 14
    .line 15
    and-long/2addr v6, v2

    .line 16
    cmp-long v6, v6, v4

    .line 17
    .line 18
    const-wide/16 v7, 0x41

    .line 19
    .line 20
    const-wide/16 v9, 0x49

    .line 21
    .line 22
    const-wide/16 v11, 0x61

    .line 23
    .line 24
    const-wide/16 v13, 0x51

    .line 25
    .line 26
    const/4 v15, 0x0

    .line 27
    const/16 v16, 0x0

    .line 28
    .line 29
    const/16 v17, 0x0

    .line 30
    .line 31
    if-eqz v6, :cond_10

    .line 32
    .line 33
    and-long v18, v2, v13

    .line 34
    .line 35
    cmp-long v6, v18, v4

    .line 36
    .line 37
    const/16 v18, 0x1

    .line 38
    .line 39
    if-eqz v6, :cond_8

    .line 40
    .line 41
    if-eqz v0, :cond_0

    .line 42
    .line 43
    invoke-interface {v0}, Lcom/apple/android/music/model/CollectionItemView;->getSecondarySubTitle()Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v19

    .line 47
    goto :goto_0

    .line 48
    :cond_0
    move-object/from16 v19, v15

    .line 49
    .line 50
    :goto_0
    if-nez v19, :cond_1

    .line 51
    .line 52
    move/from16 v20, v18

    .line 53
    .line 54
    goto :goto_1

    .line 55
    :cond_1
    move/from16 v20, v16

    .line 56
    .line 57
    :goto_1
    if-eqz v19, :cond_2

    .line 58
    .line 59
    move/from16 v21, v18

    .line 60
    .line 61
    goto :goto_2

    .line 62
    :cond_2
    move/from16 v21, v16

    .line 63
    .line 64
    :goto_2
    if-eqz v6, :cond_4

    .line 65
    .line 66
    if-eqz v20, :cond_3

    .line 67
    .line 68
    const-wide/16 v22, 0x400

    .line 69
    .line 70
    :goto_3
    or-long v2, v2, v22

    .line 71
    .line 72
    goto :goto_4

    .line 73
    :cond_3
    const-wide/16 v22, 0x200

    .line 74
    .line 75
    goto :goto_3

    .line 76
    :cond_4
    :goto_4
    and-long v22, v2, v13

    .line 77
    .line 78
    cmp-long v6, v22, v4

    .line 79
    .line 80
    if-eqz v6, :cond_6

    .line 81
    .line 82
    if-eqz v21, :cond_5

    .line 83
    .line 84
    const-wide/16 v22, 0x100

    .line 85
    .line 86
    :goto_5
    or-long v2, v2, v22

    .line 87
    .line 88
    goto :goto_6

    .line 89
    :cond_5
    const-wide/16 v22, 0x80

    .line 90
    .line 91
    goto :goto_5

    .line 92
    :cond_6
    :goto_6
    if-eqz v21, :cond_7

    .line 93
    .line 94
    move/from16 v6, v16

    .line 95
    .line 96
    goto :goto_7

    .line 97
    :cond_7
    const/16 v6, 0x8

    .line 98
    .line 99
    goto :goto_7

    .line 100
    :cond_8
    move-object/from16 v19, v15

    .line 101
    .line 102
    move/from16 v6, v16

    .line 103
    .line 104
    move/from16 v20, v6

    .line 105
    .line 106
    :goto_7
    and-long v21, v2, v11

    .line 107
    .line 108
    cmp-long v21, v21, v4

    .line 109
    .line 110
    if-eqz v21, :cond_9

    .line 111
    .line 112
    if-eqz v0, :cond_9

    .line 113
    .line 114
    invoke-interface {v0}, Lcom/apple/android/music/model/CollectionItemView;->getTitle()Ljava/lang/String;

    .line 115
    .line 116
    .line 117
    move-result-object v21

    .line 118
    goto :goto_8

    .line 119
    :cond_9
    move-object/from16 v21, v15

    .line 120
    .line 121
    :goto_8
    and-long v22, v2, v9

    .line 122
    .line 123
    cmp-long v22, v22, v4

    .line 124
    .line 125
    if-eqz v22, :cond_a

    .line 126
    .line 127
    if-eqz v0, :cond_a

    .line 128
    .line 129
    invoke-interface {v0}, Lcom/apple/android/music/model/CollectionItemView;->getImageUrl()Ljava/lang/String;

    .line 130
    .line 131
    .line 132
    move-result-object v22

    .line 133
    goto :goto_9

    .line 134
    :cond_a
    move-object/from16 v22, v15

    .line 135
    .line 136
    :goto_9
    and-long v23, v2, v7

    .line 137
    .line 138
    cmp-long v23, v23, v4

    .line 139
    .line 140
    if-eqz v23, :cond_f

    .line 141
    .line 142
    if-eqz v0, :cond_b

    .line 143
    .line 144
    invoke-interface {v0}, Lcom/apple/android/music/model/CollectionItemView;->getImageAspectRatio()F

    .line 145
    .line 146
    .line 147
    move-result v17

    .line 148
    invoke-interface {v0}, Lcom/apple/android/music/model/CollectionItemView;->getSubTitle()Ljava/lang/String;

    .line 149
    .line 150
    .line 151
    move-result-object v24

    .line 152
    goto :goto_a

    .line 153
    :cond_b
    move-object/from16 v24, v15

    .line 154
    .line 155
    :goto_a
    if-nez v24, :cond_c

    .line 156
    .line 157
    move/from16 v16, v18

    .line 158
    .line 159
    :cond_c
    if-eqz v23, :cond_d

    .line 160
    .line 161
    if-eqz v16, :cond_e

    .line 162
    .line 163
    const-wide/16 v25, 0x1000

    .line 164
    .line 165
    :goto_b
    or-long v2, v2, v25

    .line 166
    .line 167
    :cond_d
    move-wide/from16 v33, v4

    .line 168
    .line 169
    move/from16 v5, v17

    .line 170
    .line 171
    move-wide/from16 v17, v33

    .line 172
    .line 173
    move v4, v6

    .line 174
    move/from16 v6, v16

    .line 175
    .line 176
    move/from16 v16, v20

    .line 177
    .line 178
    move-wide/from16 v33, v7

    .line 179
    .line 180
    move-object/from16 v7, v21

    .line 181
    .line 182
    move-wide/from16 v20, v33

    .line 183
    .line 184
    move-object/from16 v8, v24

    .line 185
    .line 186
    move-object/from16 v24, v22

    .line 187
    .line 188
    goto :goto_c

    .line 189
    :cond_e
    const-wide/16 v25, 0x800

    .line 190
    .line 191
    goto :goto_b

    .line 192
    :cond_f
    move-wide/from16 v33, v4

    .line 193
    .line 194
    move/from16 v5, v17

    .line 195
    .line 196
    move-wide/from16 v17, v33

    .line 197
    .line 198
    move v4, v6

    .line 199
    move/from16 v6, v16

    .line 200
    .line 201
    move/from16 v16, v20

    .line 202
    .line 203
    move-object/from16 v24, v22

    .line 204
    .line 205
    move-wide/from16 v33, v7

    .line 206
    .line 207
    move-object v8, v15

    .line 208
    move-object/from16 v7, v21

    .line 209
    .line 210
    move-wide/from16 v20, v33

    .line 211
    .line 212
    goto :goto_c

    .line 213
    :cond_10
    move-wide/from16 v19, v4

    .line 214
    .line 215
    move/from16 v5, v17

    .line 216
    .line 217
    move-wide/from16 v17, v19

    .line 218
    .line 219
    move-wide/from16 v20, v7

    .line 220
    .line 221
    move-object v7, v15

    .line 222
    move-object v8, v7

    .line 223
    move-object/from16 v19, v8

    .line 224
    .line 225
    move-object/from16 v24, v19

    .line 226
    .line 227
    move/from16 v4, v16

    .line 228
    .line 229
    move v6, v4

    .line 230
    :goto_c
    and-long/2addr v13, v2

    .line 231
    cmp-long v13, v13, v17

    .line 232
    .line 233
    if-eqz v13, :cond_12

    .line 234
    .line 235
    if-eqz v16, :cond_11

    .line 236
    .line 237
    const-string v19, ""

    .line 238
    .line 239
    :cond_11
    invoke-static/range {v19 .. v19}, Landroid/text/Html;->fromHtml(Ljava/lang/String;)Landroid/text/Spanned;

    .line 240
    .line 241
    .line 242
    move-result-object v14

    .line 243
    goto :goto_d

    .line 244
    :cond_12
    move-object v14, v15

    .line 245
    :goto_d
    and-long v19, v2, v20

    .line 246
    .line 247
    cmp-long v16, v19, v17

    .line 248
    .line 249
    if-eqz v16, :cond_14

    .line 250
    .line 251
    if-eqz v6, :cond_13

    .line 252
    .line 253
    const-string v8, ""

    .line 254
    .line 255
    :cond_13
    invoke-static {v8}, Landroid/text/Html;->fromHtml(Ljava/lang/String;)Landroid/text/Spanned;

    .line 256
    .line 257
    .line 258
    move-result-object v15

    .line 259
    :cond_14
    if-eqz v13, :cond_15

    .line 260
    .line 261
    iget-object v6, v1, Lq8/y8;->a0:Landroid/view/View;

    .line 262
    .line 263
    check-cast v6, Lcom/apple/android/music/common/views/CustomTextView;

    .line 264
    .line 265
    invoke-static {v6, v14}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 266
    .line 267
    .line 268
    iget-object v6, v1, Lq8/y8;->a0:Landroid/view/View;

    .line 269
    .line 270
    check-cast v6, Lcom/apple/android/music/common/views/CustomTextView;

    .line 271
    .line 272
    invoke-virtual {v6, v4}, Landroid/view/View;->setVisibility(I)V

    .line 273
    .line 274
    .line 275
    :cond_15
    if-eqz v16, :cond_16

    .line 276
    .line 277
    iget-object v4, v1, Lq8/y8;->Z:Landroid/view/View;

    .line 278
    .line 279
    check-cast v4, Lcom/apple/android/music/common/views/CustomTextView;

    .line 280
    .line 281
    invoke-static {v4, v15}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 282
    .line 283
    .line 284
    iget-object v4, v1, Lq8/y8;->d0:Landroid/view/View;

    .line 285
    .line 286
    check-cast v4, Lcom/apple/android/music/common/CustomImageView;

    .line 287
    .line 288
    invoke-virtual {v4, v5}, Lcom/apple/android/music/common/CustomImageView;->setAspectRatio(F)V

    .line 289
    .line 290
    .line 291
    iget-object v4, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 292
    .line 293
    invoke-interface {v4}, Landroidx/databinding/f;->p()Lq8/W2;

    .line 294
    .line 295
    .line 296
    move-result-object v4

    .line 297
    iget-object v5, v1, Lq8/fe;->g0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 298
    .line 299
    invoke-virtual {v4, v5, v0}, Lq8/W2;->E(Lcom/apple/android/music/common/views/CustomTextView;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 300
    .line 301
    .line 302
    :cond_16
    and-long v4, v2, v11

    .line 303
    .line 304
    cmp-long v0, v4, v17

    .line 305
    .line 306
    if-eqz v0, :cond_17

    .line 307
    .line 308
    iget-object v0, v1, Lq8/y8;->b0:Landroid/view/View;

    .line 309
    .line 310
    check-cast v0, Lcom/apple/android/music/common/views/CustomTextView;

    .line 311
    .line 312
    invoke-static {v0, v7}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 313
    .line 314
    .line 315
    :cond_17
    const-wide/16 v4, 0x40

    .line 316
    .line 317
    and-long/2addr v4, v2

    .line 318
    cmp-long v0, v4, v17

    .line 319
    .line 320
    if-eqz v0, :cond_18

    .line 321
    .line 322
    iget-object v0, v1, Lq8/y8;->c0:Landroid/view/View;

    .line 323
    .line 324
    check-cast v0, Landroid/widget/ImageView;

    .line 325
    .line 326
    iget-object v4, v1, Lq8/fe;->i0:LU8/b;

    .line 327
    .line 328
    invoke-virtual {v0, v4}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 329
    .line 330
    .line 331
    iget-object v0, v1, Lq8/fe;->f0:Landroid/widget/FrameLayout;

    .line 332
    .line 333
    iget-object v4, v1, Lq8/fe;->j0:LU8/b;

    .line 334
    .line 335
    invoke-virtual {v0, v4}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 336
    .line 337
    .line 338
    iget-object v0, v1, Lq8/fe;->f0:Landroid/widget/FrameLayout;

    .line 339
    .line 340
    iget-object v4, v1, Lq8/fe;->h0:LU8/c;

    .line 341
    .line 342
    invoke-virtual {v0, v4}, Landroid/view/View;->setOnLongClickListener(Landroid/view/View$OnLongClickListener;)V

    .line 343
    .line 344
    .line 345
    :cond_18
    and-long/2addr v2, v9

    .line 346
    cmp-long v0, v2, v17

    .line 347
    .line 348
    if-eqz v0, :cond_19

    .line 349
    .line 350
    iget-object v0, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 351
    .line 352
    move-object/from16 v22, v0

    .line 353
    .line 354
    check-cast v22, Lq8/w0;

    .line 355
    .line 356
    iget-object v0, v1, Lq8/y8;->d0:Landroid/view/View;

    .line 357
    .line 358
    move-object/from16 v23, v0

    .line 359
    .line 360
    check-cast v23, Lcom/apple/android/music/common/CustomImageView;

    .line 361
    .line 362
    sget-object v26, Lj7/a;->SPECIFIC_RECTANGLE:Lj7/a;

    .line 363
    .line 364
    const/16 v29, 0x0

    .line 365
    .line 366
    const/16 v30, 0x0

    .line 367
    .line 368
    const/16 v25, 0x0

    .line 369
    .line 370
    const/16 v27, 0x0

    .line 371
    .line 372
    const/16 v28, 0x0

    .line 373
    .line 374
    const/16 v31, 0x0

    .line 375
    .line 376
    const/16 v32, 0x0

    .line 377
    .line 378
    invoke-static/range {v22 .. v32}, Lq8/G0;->m(Lq8/w0;Landroid/view/View;Ljava/lang/String;Lcom/apple/android/music/model/CollectionItemView;Lj7/a;Lcom/apple/android/music/i0;[Ljava/lang/String;Ljava/lang/Integer;Lq8/G0$c;FLcom/apple/android/music/model/ArtworkVariantType;)V

    .line 379
    .line 380
    .line 381
    :cond_19
    return-void

    .line 382
    :catchall_0
    move-exception v0

    .line 383
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 384
    throw v0
.end method

.method public final v()Z
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-wide v0, p0, Lq8/fe;->k0:J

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
    iput-wide v0, p0, Lq8/fe;->k0:J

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
