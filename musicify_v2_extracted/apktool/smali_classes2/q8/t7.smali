.class public final Lq8/t7;
.super Lq8/G1;
.source "MusicApp"

# interfaces
.implements LU8/b$a;


# static fields
.field public static final i0:Landroid/util/SparseIntArray;


# instance fields
.field public final e0:Landroid/widget/RelativeLayout;

.field public final f0:Lcom/apple/android/music/common/views/Monogram;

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
    sput-object v0, Lq8/t7;->i0:Landroid/util/SparseIntArray;

    .line 7
    .line 8
    const v1, 0x7f0a0b3a

    .line 9
    .line 10
    .line 11
    const/4 v2, 0x5

    .line 12
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 13
    .line 14
    .line 15
    const v1, 0x7f0a0ac8

    .line 16
    .line 17
    .line 18
    const/4 v2, 0x6

    .line 19
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 20
    .line 21
    .line 22
    const v1, 0x7f0a030c

    .line 23
    .line 24
    .line 25
    const/4 v2, 0x7

    .line 26
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 27
    .line 28
    .line 29
    return-void
.end method

.method public constructor <init>(Landroidx/databinding/f;Landroid/view/View;)V
    .locals 10

    .line 1
    sget-object v0, Lq8/t7;->i0:Landroid/util/SparseIntArray;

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
    const/4 v1, 0x4

    .line 11
    aget-object v1, v0, v1

    .line 12
    .line 13
    move-object v6, v1

    .line 14
    check-cast v6, Lcom/apple/android/music/common/views/CustomTextView;

    .line 15
    .line 16
    const/4 v1, 0x7

    .line 17
    aget-object v1, v0, v1

    .line 18
    .line 19
    move-object v7, v1

    .line 20
    check-cast v7, Landroid/view/View;

    .line 21
    .line 22
    const/4 v1, 0x2

    .line 23
    aget-object v1, v0, v1

    .line 24
    .line 25
    move-object v8, v1

    .line 26
    check-cast v8, Lcom/apple/android/music/common/CustomImageView;

    .line 27
    .line 28
    const/4 v1, 0x6

    .line 29
    aget-object v1, v0, v1

    .line 30
    .line 31
    check-cast v1, Lcom/apple/android/music/common/views/VerticalGroupView;

    .line 32
    .line 33
    const/4 v1, 0x3

    .line 34
    aget-object v1, v0, v1

    .line 35
    .line 36
    move-object v9, v1

    .line 37
    check-cast v9, Lcom/apple/android/music/common/views/CustomTextView;

    .line 38
    .line 39
    const/4 v1, 0x5

    .line 40
    aget-object v1, v0, v1

    .line 41
    .line 42
    check-cast v1, Landroid/widget/FrameLayout;

    .line 43
    .line 44
    move-object v3, p0

    .line 45
    move-object v4, p1

    .line 46
    move-object v5, p2

    .line 47
    invoke-direct/range {v3 .. v9}, Lq8/G1;-><init>(Landroidx/databinding/f;Landroid/view/View;Lcom/apple/android/music/common/views/CustomTextView;Landroid/view/View;Lcom/apple/android/music/common/CustomImageView;Lcom/apple/android/music/common/views/CustomTextView;)V

    .line 48
    .line 49
    .line 50
    const-wide/16 p0, -0x1

    .line 51
    .line 52
    iput-wide p0, v3, Lq8/t7;->h0:J

    .line 53
    .line 54
    iget-object p0, v3, Lq8/G1;->X:Lcom/apple/android/music/common/views/CustomTextView;

    .line 55
    .line 56
    invoke-virtual {p0, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 57
    .line 58
    .line 59
    const/4 p0, 0x0

    .line 60
    aget-object p0, v0, p0

    .line 61
    .line 62
    check-cast p0, Landroid/widget/RelativeLayout;

    .line 63
    .line 64
    iput-object p0, v3, Lq8/t7;->e0:Landroid/widget/RelativeLayout;

    .line 65
    .line 66
    invoke-virtual {p0, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 67
    .line 68
    .line 69
    const/4 p0, 0x1

    .line 70
    aget-object p1, v0, p0

    .line 71
    .line 72
    check-cast p1, Lcom/apple/android/music/common/views/Monogram;

    .line 73
    .line 74
    iput-object p1, v3, Lq8/t7;->f0:Lcom/apple/android/music/common/views/Monogram;

    .line 75
    .line 76
    invoke-virtual {p1, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 77
    .line 78
    .line 79
    iget-object p1, v3, Lq8/G1;->c0:Landroid/view/View;

    .line 80
    .line 81
    check-cast p1, Lcom/apple/android/music/common/CustomImageView;

    .line 82
    .line 83
    invoke-virtual {p1, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 84
    .line 85
    .line 86
    iget-object p1, v3, Lq8/G1;->d0:Landroid/view/View;

    .line 87
    .line 88
    check-cast p1, Lcom/apple/android/music/common/views/CustomTextView;

    .line 89
    .line 90
    invoke-virtual {p1, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 91
    .line 92
    .line 93
    const p1, 0x7f0a02dc

    .line 94
    .line 95
    .line 96
    invoke-virtual {v5, p1, v3}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 97
    .line 98
    .line 99
    new-instance p1, LU8/b;

    .line 100
    .line 101
    invoke-direct {p1, v3, p0}, LU8/b;-><init>(LU8/b$a;I)V

    .line 102
    .line 103
    .line 104
    iput-object p1, v3, Lq8/t7;->g0:LU8/b;

    .line 105
    .line 106
    invoke-virtual {v3}, Lq8/t7;->x()V

    .line 107
    .line 108
    .line 109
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
    iget-wide p2, p0, Lq8/t7;->h0:J

    .line 11
    .line 12
    const-wide/16 v0, 0x1

    .line 13
    .line 14
    or-long/2addr p2, v0

    .line 15
    iput-wide p2, p0, Lq8/t7;->h0:J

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
    iget-wide p2, p0, Lq8/t7;->h0:J

    .line 28
    .line 29
    const-wide/16 v0, 0x8

    .line 30
    .line 31
    or-long/2addr p2, v0

    .line 32
    iput-wide p2, p0, Lq8/t7;->h0:J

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
    iget-wide p2, p0, Lq8/t7;->h0:J

    .line 45
    .line 46
    const-wide/16 v0, 0x10

    .line 47
    .line 48
    or-long/2addr p2, v0

    .line 49
    iput-wide p2, p0, Lq8/t7;->h0:J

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
    const/16 p3, 0x6c

    .line 57
    .line 58
    if-ne p2, p3, :cond_4

    .line 59
    .line 60
    monitor-enter p0

    .line 61
    :try_start_3
    iget-wide p2, p0, Lq8/t7;->h0:J

    .line 62
    .line 63
    const-wide/16 v0, 0x20

    .line 64
    .line 65
    or-long/2addr p2, v0

    .line 66
    iput-wide p2, p0, Lq8/t7;->h0:J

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
    iget-object p2, p0, Lq8/G1;->a0:Lcom/apple/android/music/common/R0;

    .line 2
    .line 3
    iget v0, p0, Lq8/G1;->b0:I

    .line 4
    .line 5
    iget-object p0, p0, Lq8/G1;->Z:Lcom/apple/android/music/model/CollectionItemView;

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
    iput p1, p0, Lq8/G1;->b0:I

    .line 13
    .line 14
    monitor-enter p0

    .line 15
    :try_start_0
    iget-wide p1, p0, Lq8/t7;->h0:J

    .line 16
    .line 17
    const-wide/16 v2, 0x2

    .line 18
    .line 19
    or-long/2addr p1, v2

    .line 20
    iput-wide p1, p0, Lq8/t7;->h0:J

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
    iput-object p2, p0, Lq8/G1;->Z:Lcom/apple/android/music/model/CollectionItemView;

    .line 44
    .line 45
    monitor-enter p0

    .line 46
    :try_start_2
    iget-wide p1, p0, Lq8/t7;->h0:J

    .line 47
    .line 48
    const-wide/16 v3, 0x1

    .line 49
    .line 50
    or-long/2addr p1, v3

    .line 51
    iput-wide p1, p0, Lq8/t7;->h0:J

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
    iput-object p2, p0, Lq8/G1;->a0:Lcom/apple/android/music/common/R0;

    .line 71
    .line 72
    monitor-enter p0

    .line 73
    :try_start_4
    iget-wide p1, p0, Lq8/t7;->h0:J

    .line 74
    .line 75
    const-wide/16 v3, 0x4

    .line 76
    .line 77
    or-long/2addr p1, v3

    .line 78
    iput-wide p1, p0, Lq8/t7;->h0:J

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
    .locals 27

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v2, v1, Lq8/t7;->h0:J

    .line 5
    .line 6
    const-wide/16 v4, 0x0

    .line 7
    .line 8
    iput-wide v4, v1, Lq8/t7;->h0:J

    .line 9
    .line 10
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    iget-object v0, v1, Lq8/G1;->Z:Lcom/apple/android/music/model/CollectionItemView;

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
    const-wide/16 v7, 0x61

    .line 19
    .line 20
    const-wide/16 v9, 0x51

    .line 21
    .line 22
    const-wide/16 v11, 0x49

    .line 23
    .line 24
    const/4 v13, 0x0

    .line 25
    const/4 v14, 0x0

    .line 26
    if-eqz v6, :cond_16

    .line 27
    .line 28
    and-long v15, v2, v9

    .line 29
    .line 30
    cmp-long v6, v15, v4

    .line 31
    .line 32
    const/16 v15, 0x8

    .line 33
    .line 34
    const/16 v16, 0x1

    .line 35
    .line 36
    if-eqz v6, :cond_5

    .line 37
    .line 38
    if-eqz v0, :cond_0

    .line 39
    .line 40
    invoke-interface {v0}, Lcom/apple/android/music/model/CollectionItemView;->getTitle()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v17

    .line 44
    goto :goto_0

    .line 45
    :cond_0
    move-object/from16 v17, v13

    .line 46
    .line 47
    :goto_0
    if-eqz v17, :cond_1

    .line 48
    .line 49
    move/from16 v18, v16

    .line 50
    .line 51
    goto :goto_1

    .line 52
    :cond_1
    move/from16 v18, v14

    .line 53
    .line 54
    :goto_1
    if-eqz v6, :cond_3

    .line 55
    .line 56
    if-eqz v18, :cond_2

    .line 57
    .line 58
    const-wide/16 v19, 0x1000

    .line 59
    .line 60
    :goto_2
    or-long v2, v2, v19

    .line 61
    .line 62
    goto :goto_3

    .line 63
    :cond_2
    const-wide/16 v19, 0x800

    .line 64
    .line 65
    goto :goto_2

    .line 66
    :cond_3
    :goto_3
    if-eqz v18, :cond_4

    .line 67
    .line 68
    goto :goto_4

    .line 69
    :cond_4
    move v6, v15

    .line 70
    goto :goto_5

    .line 71
    :cond_5
    move-object/from16 v17, v13

    .line 72
    .line 73
    :goto_4
    move v6, v14

    .line 74
    :goto_5
    and-long v18, v2, v7

    .line 75
    .line 76
    cmp-long v18, v18, v4

    .line 77
    .line 78
    if-eqz v18, :cond_b

    .line 79
    .line 80
    if-eqz v0, :cond_6

    .line 81
    .line 82
    invoke-interface {v0}, Lcom/apple/android/music/model/CollectionItemView;->getDescription()Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    move-result-object v19

    .line 86
    goto :goto_6

    .line 87
    :cond_6
    move-object/from16 v19, v13

    .line 88
    .line 89
    :goto_6
    if-eqz v19, :cond_7

    .line 90
    .line 91
    move/from16 v20, v16

    .line 92
    .line 93
    goto :goto_7

    .line 94
    :cond_7
    move/from16 v20, v14

    .line 95
    .line 96
    :goto_7
    if-eqz v18, :cond_9

    .line 97
    .line 98
    if-eqz v20, :cond_8

    .line 99
    .line 100
    const-wide/16 v21, 0x100

    .line 101
    .line 102
    :goto_8
    or-long v2, v2, v21

    .line 103
    .line 104
    goto :goto_9

    .line 105
    :cond_8
    const-wide/16 v21, 0x80

    .line 106
    .line 107
    goto :goto_8

    .line 108
    :cond_9
    :goto_9
    if-eqz v20, :cond_a

    .line 109
    .line 110
    goto :goto_a

    .line 111
    :cond_a
    move/from16 v18, v15

    .line 112
    .line 113
    goto :goto_b

    .line 114
    :cond_b
    move-object/from16 v19, v13

    .line 115
    .line 116
    :goto_a
    move/from16 v18, v14

    .line 117
    .line 118
    :goto_b
    and-long v20, v2, v11

    .line 119
    .line 120
    cmp-long v20, v20, v4

    .line 121
    .line 122
    if-eqz v20, :cond_15

    .line 123
    .line 124
    if-eqz v0, :cond_c

    .line 125
    .line 126
    invoke-interface {v0}, Lcom/apple/android/music/model/CollectionItemView;->getImageUrl()Ljava/lang/String;

    .line 127
    .line 128
    .line 129
    move-result-object v13

    .line 130
    :cond_c
    if-nez v13, :cond_d

    .line 131
    .line 132
    move/from16 v0, v16

    .line 133
    .line 134
    goto :goto_c

    .line 135
    :cond_d
    move v0, v14

    .line 136
    :goto_c
    if-eqz v13, :cond_e

    .line 137
    .line 138
    goto :goto_d

    .line 139
    :cond_e
    move/from16 v16, v14

    .line 140
    .line 141
    :goto_d
    if-eqz v20, :cond_10

    .line 142
    .line 143
    if-eqz v0, :cond_f

    .line 144
    .line 145
    const-wide/16 v20, 0x4000

    .line 146
    .line 147
    :goto_e
    or-long v2, v2, v20

    .line 148
    .line 149
    goto :goto_f

    .line 150
    :cond_f
    const-wide/16 v20, 0x2000

    .line 151
    .line 152
    goto :goto_e

    .line 153
    :cond_10
    :goto_f
    and-long v20, v2, v11

    .line 154
    .line 155
    cmp-long v20, v20, v4

    .line 156
    .line 157
    if-eqz v20, :cond_12

    .line 158
    .line 159
    if-eqz v16, :cond_11

    .line 160
    .line 161
    const-wide/16 v20, 0x400

    .line 162
    .line 163
    :goto_10
    or-long v2, v2, v20

    .line 164
    .line 165
    goto :goto_11

    .line 166
    :cond_11
    const-wide/16 v20, 0x200

    .line 167
    .line 168
    goto :goto_10

    .line 169
    :cond_12
    :goto_11
    if-eqz v0, :cond_13

    .line 170
    .line 171
    move v0, v14

    .line 172
    goto :goto_12

    .line 173
    :cond_13
    move v0, v15

    .line 174
    :goto_12
    if-eqz v16, :cond_14

    .line 175
    .line 176
    goto :goto_13

    .line 177
    :cond_14
    move v14, v15

    .line 178
    :goto_13
    move-wide/from16 v25, v4

    .line 179
    .line 180
    move v4, v6

    .line 181
    move-object/from16 v16, v13

    .line 182
    .line 183
    move v15, v14

    .line 184
    move/from16 v14, v18

    .line 185
    .line 186
    move-object/from16 v13, v19

    .line 187
    .line 188
    move v6, v0

    .line 189
    move-object/from16 v0, v17

    .line 190
    .line 191
    goto :goto_14

    .line 192
    :cond_15
    move-wide/from16 v25, v4

    .line 193
    .line 194
    move v4, v6

    .line 195
    move-object/from16 v16, v13

    .line 196
    .line 197
    move v6, v14

    .line 198
    move v15, v6

    .line 199
    move-object/from16 v0, v17

    .line 200
    .line 201
    move/from16 v14, v18

    .line 202
    .line 203
    move-object/from16 v13, v19

    .line 204
    .line 205
    goto :goto_14

    .line 206
    :cond_16
    move-wide/from16 v25, v4

    .line 207
    .line 208
    move-object v0, v13

    .line 209
    move-object/from16 v16, v0

    .line 210
    .line 211
    move v4, v14

    .line 212
    move v6, v4

    .line 213
    move v15, v6

    .line 214
    :goto_14
    and-long/2addr v7, v2

    .line 215
    cmp-long v5, v7, v25

    .line 216
    .line 217
    if-eqz v5, :cond_17

    .line 218
    .line 219
    iget-object v5, v1, Lq8/G1;->X:Lcom/apple/android/music/common/views/CustomTextView;

    .line 220
    .line 221
    invoke-static {v5, v13}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 222
    .line 223
    .line 224
    iget-object v5, v1, Lq8/G1;->X:Lcom/apple/android/music/common/views/CustomTextView;

    .line 225
    .line 226
    invoke-virtual {v5, v14}, Landroid/view/View;->setVisibility(I)V

    .line 227
    .line 228
    .line 229
    :cond_17
    const-wide/16 v7, 0x40

    .line 230
    .line 231
    and-long/2addr v7, v2

    .line 232
    cmp-long v5, v7, v25

    .line 233
    .line 234
    if-eqz v5, :cond_18

    .line 235
    .line 236
    iget-object v5, v1, Lq8/t7;->e0:Landroid/widget/RelativeLayout;

    .line 237
    .line 238
    iget-object v7, v1, Lq8/t7;->g0:LU8/b;

    .line 239
    .line 240
    invoke-virtual {v5, v7}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 241
    .line 242
    .line 243
    :cond_18
    and-long v7, v2, v11

    .line 244
    .line 245
    cmp-long v5, v7, v25

    .line 246
    .line 247
    if-eqz v5, :cond_19

    .line 248
    .line 249
    iget-object v5, v1, Lq8/t7;->f0:Lcom/apple/android/music/common/views/Monogram;

    .line 250
    .line 251
    invoke-virtual {v5, v6}, Landroid/view/View;->setVisibility(I)V

    .line 252
    .line 253
    .line 254
    iget-object v5, v1, Lq8/G1;->c0:Landroid/view/View;

    .line 255
    .line 256
    check-cast v5, Lcom/apple/android/music/common/CustomImageView;

    .line 257
    .line 258
    invoke-virtual {v5, v15}, Landroid/view/View;->setVisibility(I)V

    .line 259
    .line 260
    .line 261
    iget-object v5, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 262
    .line 263
    move-object v14, v5

    .line 264
    check-cast v14, Lq8/w0;

    .line 265
    .line 266
    iget-object v5, v1, Lq8/G1;->c0:Landroid/view/View;

    .line 267
    .line 268
    move-object v15, v5

    .line 269
    check-cast v15, Lcom/apple/android/music/common/CustomImageView;

    .line 270
    .line 271
    const/16 v21, 0x0

    .line 272
    .line 273
    const/16 v22, 0x0

    .line 274
    .line 275
    const/16 v17, 0x0

    .line 276
    .line 277
    const/16 v18, 0x0

    .line 278
    .line 279
    const/16 v19, 0x0

    .line 280
    .line 281
    const/16 v20, 0x0

    .line 282
    .line 283
    const/16 v23, 0x0

    .line 284
    .line 285
    const/16 v24, 0x0

    .line 286
    .line 287
    invoke-static/range {v14 .. v24}, Lq8/G0;->m(Lq8/w0;Landroid/view/View;Ljava/lang/String;Lcom/apple/android/music/model/CollectionItemView;Lj7/a;Lcom/apple/android/music/i0;[Ljava/lang/String;Ljava/lang/Integer;Lq8/G0$c;FLcom/apple/android/music/model/ArtworkVariantType;)V

    .line 288
    .line 289
    .line 290
    :cond_19
    and-long/2addr v2, v9

    .line 291
    cmp-long v2, v2, v25

    .line 292
    .line 293
    if-eqz v2, :cond_1a

    .line 294
    .line 295
    iget-object v2, v1, Lq8/t7;->f0:Lcom/apple/android/music/common/views/Monogram;

    .line 296
    .line 297
    invoke-virtual {v2, v0}, Lcom/apple/android/music/common/views/Monogram;->setUserName(Ljava/lang/String;)V

    .line 298
    .line 299
    .line 300
    iget-object v2, v1, Lq8/G1;->d0:Landroid/view/View;

    .line 301
    .line 302
    check-cast v2, Lcom/apple/android/music/common/views/CustomTextView;

    .line 303
    .line 304
    invoke-static {v2, v0}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 305
    .line 306
    .line 307
    iget-object v0, v1, Lq8/G1;->d0:Landroid/view/View;

    .line 308
    .line 309
    check-cast v0, Lcom/apple/android/music/common/views/CustomTextView;

    .line 310
    .line 311
    invoke-virtual {v0, v4}, Landroid/view/View;->setVisibility(I)V

    .line 312
    .line 313
    .line 314
    :cond_1a
    return-void

    .line 315
    :catchall_0
    move-exception v0

    .line 316
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 317
    throw v0
.end method

.method public final v()Z
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-wide v0, p0, Lq8/t7;->h0:J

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
    iput-wide v0, p0, Lq8/t7;->h0:J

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
