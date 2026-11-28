.class public final Lq8/H1;
.super Lq8/G1;
.source "MusicApp"

# interfaces
.implements LU8/b$a;
.implements LU8/c$a;


# static fields
.field public static final j0:Landroid/util/SparseIntArray;


# instance fields
.field public final e0:Lcom/apple/android/music/common/views/CustomTextView;

.field public final f0:Lcom/apple/android/music/common/views/TintableImageView;

.field public final g0:LU8/b;

.field public final h0:LU8/c;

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
    sput-object v0, Lq8/H1;->j0:Landroid/util/SparseIntArray;

    .line 7
    .line 8
    const v1, 0x7f0a030c

    .line 9
    .line 10
    .line 11
    const/4 v2, 0x6

    .line 12
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public constructor <init>(Landroidx/databinding/f;Landroid/view/View;)V
    .locals 11

    .line 1
    sget-object v0, Lq8/H1;->j0:Landroid/util/SparseIntArray;

    .line 2
    .line 3
    const/4 v1, 0x7

    .line 4
    const/4 v2, 0x0

    .line 5
    invoke-static {p1, p2, v1, v2, v0}, Landroidx/databinding/ViewDataBinding;->C(Landroidx/databinding/f;Landroid/view/View;ILandroidx/databinding/ViewDataBinding$f;Landroid/util/SparseIntArray;)[Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const/4 v1, 0x6

    .line 10
    aget-object v1, v0, v1

    .line 11
    .line 12
    move-object v6, v1

    .line 13
    check-cast v6, Landroid/view/View;

    .line 14
    .line 15
    const/4 v1, 0x1

    .line 16
    aget-object v3, v0, v1

    .line 17
    .line 18
    move-object v7, v3

    .line 19
    check-cast v7, Landroid/widget/LinearLayout;

    .line 20
    .line 21
    const/4 v10, 0x2

    .line 22
    aget-object v3, v0, v10

    .line 23
    .line 24
    move-object v8, v3

    .line 25
    check-cast v8, Lcom/apple/android/music/common/views/TintableImageView;

    .line 26
    .line 27
    const/4 v3, 0x3

    .line 28
    aget-object v3, v0, v3

    .line 29
    .line 30
    move-object v9, v3

    .line 31
    check-cast v9, Lcom/apple/android/music/common/views/CustomTextView;

    .line 32
    .line 33
    move-object v3, p0

    .line 34
    move-object v4, p1

    .line 35
    move-object v5, p2

    .line 36
    invoke-direct/range {v3 .. v9}, Lq8/G1;-><init>(Landroidx/databinding/f;Landroid/view/View;Landroid/view/View;Landroid/widget/LinearLayout;Lcom/apple/android/music/common/views/TintableImageView;Lcom/apple/android/music/common/views/CustomTextView;)V

    .line 37
    .line 38
    .line 39
    const-wide/16 p0, -0x1

    .line 40
    .line 41
    iput-wide p0, v3, Lq8/H1;->i0:J

    .line 42
    .line 43
    const-class p0, Lq8/w0;

    .line 44
    .line 45
    invoke-virtual {v3, p0}, Landroidx/databinding/ViewDataBinding;->k(Ljava/lang/Class;)V

    .line 46
    .line 47
    .line 48
    iget-object p0, v3, Lq8/G1;->c0:Landroid/view/View;

    .line 49
    .line 50
    check-cast p0, Landroid/widget/LinearLayout;

    .line 51
    .line 52
    invoke-virtual {p0, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 53
    .line 54
    .line 55
    iget-object p0, v3, Lq8/G1;->d0:Landroid/view/View;

    .line 56
    .line 57
    check-cast p0, Lcom/apple/android/music/common/views/TintableImageView;

    .line 58
    .line 59
    invoke-virtual {p0, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 60
    .line 61
    .line 62
    iget-object p0, v3, Lq8/G1;->X:Lcom/apple/android/music/common/views/CustomTextView;

    .line 63
    .line 64
    invoke-virtual {p0, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 65
    .line 66
    .line 67
    const/4 p0, 0x0

    .line 68
    aget-object p0, v0, p0

    .line 69
    .line 70
    check-cast p0, Landroid/widget/FrameLayout;

    .line 71
    .line 72
    invoke-virtual {p0, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 73
    .line 74
    .line 75
    const/4 p0, 0x4

    .line 76
    aget-object p0, v0, p0

    .line 77
    .line 78
    check-cast p0, Lcom/apple/android/music/common/views/CustomTextView;

    .line 79
    .line 80
    iput-object p0, v3, Lq8/H1;->e0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 81
    .line 82
    invoke-virtual {p0, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 83
    .line 84
    .line 85
    const/4 p0, 0x5

    .line 86
    aget-object p0, v0, p0

    .line 87
    .line 88
    check-cast p0, Lcom/apple/android/music/common/views/TintableImageView;

    .line 89
    .line 90
    iput-object p0, v3, Lq8/H1;->f0:Lcom/apple/android/music/common/views/TintableImageView;

    .line 91
    .line 92
    invoke-virtual {p0, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 93
    .line 94
    .line 95
    const p0, 0x7f0a02dc

    .line 96
    .line 97
    .line 98
    invoke-virtual {v5, p0, v3}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 99
    .line 100
    .line 101
    new-instance p0, LU8/b;

    .line 102
    .line 103
    invoke-direct {p0, v3, v1}, LU8/b;-><init>(LU8/b$a;I)V

    .line 104
    .line 105
    .line 106
    iput-object p0, v3, Lq8/H1;->g0:LU8/b;

    .line 107
    .line 108
    new-instance p0, LU8/c;

    .line 109
    .line 110
    invoke-direct {p0, v3, v10}, LU8/c;-><init>(LU8/c$a;I)V

    .line 111
    .line 112
    .line 113
    iput-object p0, v3, Lq8/H1;->h0:LU8/c;

    .line 114
    .line 115
    invoke-virtual {v3}, Lq8/H1;->x()V

    .line 116
    .line 117
    .line 118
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
    iget-wide p2, p0, Lq8/H1;->i0:J

    .line 11
    .line 12
    const-wide/16 v0, 0x1

    .line 13
    .line 14
    or-long/2addr p2, v0

    .line 15
    iput-wide p2, p0, Lq8/H1;->i0:J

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
    iget-wide p2, p0, Lq8/H1;->i0:J

    .line 28
    .line 29
    const-wide/16 v0, 0x8

    .line 30
    .line 31
    or-long/2addr p2, v0

    .line 32
    iput-wide p2, p0, Lq8/H1;->i0:J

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
    iget-wide p2, p0, Lq8/H1;->i0:J

    .line 45
    .line 46
    const-wide/16 v0, 0x10

    .line 47
    .line 48
    or-long/2addr p2, v0

    .line 49
    iput-wide p2, p0, Lq8/H1;->i0:J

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

.method public final c(Landroid/view/View;)Z
    .locals 2

    .line 1
    iget-object v0, p0, Lq8/G1;->a0:Lcom/apple/android/music/common/R0;

    .line 2
    .line 3
    iget v1, p0, Lq8/G1;->b0:I

    .line 4
    .line 5
    iget-object p0, p0, Lq8/G1;->Z:Lcom/apple/android/music/model/CollectionItemView;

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
    iput p1, p0, Lq8/G1;->b0:I

    .line 13
    .line 14
    monitor-enter p0

    .line 15
    :try_start_0
    iget-wide p1, p0, Lq8/H1;->i0:J

    .line 16
    .line 17
    const-wide/16 v2, 0x2

    .line 18
    .line 19
    or-long/2addr p1, v2

    .line 20
    iput-wide p1, p0, Lq8/H1;->i0:J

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
    iget-wide p1, p0, Lq8/H1;->i0:J

    .line 47
    .line 48
    const-wide/16 v3, 0x1

    .line 49
    .line 50
    or-long/2addr p1, v3

    .line 51
    iput-wide p1, p0, Lq8/H1;->i0:J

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
    iget-wide p1, p0, Lq8/H1;->i0:J

    .line 74
    .line 75
    const-wide/16 v3, 0x4

    .line 76
    .line 77
    or-long/2addr p1, v3

    .line 78
    iput-wide p1, p0, Lq8/H1;->i0:J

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
    .locals 22

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v2, v1, Lq8/H1;->i0:J

    .line 5
    .line 6
    const-wide/16 v4, 0x0

    .line 7
    .line 8
    iput-wide v4, v1, Lq8/H1;->i0:J

    .line 9
    .line 10
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    iget-object v0, v1, Lq8/G1;->Z:Lcom/apple/android/music/model/CollectionItemView;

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
    const/4 v14, 0x0

    .line 26
    if-eqz v6, :cond_d

    .line 27
    .line 28
    and-long v15, v2, v12

    .line 29
    .line 30
    cmp-long v6, v15, v4

    .line 31
    .line 32
    const/16 v15, 0x8

    .line 33
    .line 34
    if-eqz v6, :cond_8

    .line 35
    .line 36
    if-eqz v0, :cond_0

    .line 37
    .line 38
    invoke-interface {v0}, Lcom/apple/android/music/model/CollectionItemView;->getSubTitle()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v16

    .line 42
    goto :goto_0

    .line 43
    :cond_0
    move-object/from16 v16, v14

    .line 44
    .line 45
    :goto_0
    const/16 v17, 0x1

    .line 46
    .line 47
    if-eqz v16, :cond_1

    .line 48
    .line 49
    move/from16 v18, v17

    .line 50
    .line 51
    goto :goto_1

    .line 52
    :cond_1
    move/from16 v18, v7

    .line 53
    .line 54
    :goto_1
    if-nez v16, :cond_2

    .line 55
    .line 56
    goto :goto_2

    .line 57
    :cond_2
    move/from16 v17, v7

    .line 58
    .line 59
    :goto_2
    if-eqz v6, :cond_4

    .line 60
    .line 61
    if-eqz v18, :cond_3

    .line 62
    .line 63
    const-wide/16 v19, 0x80

    .line 64
    .line 65
    :goto_3
    or-long v2, v2, v19

    .line 66
    .line 67
    goto :goto_4

    .line 68
    :cond_3
    const-wide/16 v19, 0x40

    .line 69
    .line 70
    goto :goto_3

    .line 71
    :cond_4
    :goto_4
    and-long v19, v2, v12

    .line 72
    .line 73
    cmp-long v6, v19, v4

    .line 74
    .line 75
    if-eqz v6, :cond_6

    .line 76
    .line 77
    if-eqz v17, :cond_5

    .line 78
    .line 79
    const-wide/16 v19, 0x200

    .line 80
    .line 81
    :goto_5
    or-long v2, v2, v19

    .line 82
    .line 83
    goto :goto_6

    .line 84
    :cond_5
    const-wide/16 v19, 0x100

    .line 85
    .line 86
    goto :goto_5

    .line 87
    :cond_6
    :goto_6
    if-eqz v18, :cond_7

    .line 88
    .line 89
    move v6, v7

    .line 90
    goto :goto_7

    .line 91
    :cond_7
    move v6, v15

    .line 92
    goto :goto_7

    .line 93
    :cond_8
    move v6, v7

    .line 94
    move/from16 v17, v6

    .line 95
    .line 96
    move-object/from16 v16, v14

    .line 97
    .line 98
    :goto_7
    and-long v18, v2, v10

    .line 99
    .line 100
    cmp-long v18, v18, v4

    .line 101
    .line 102
    if-eqz v18, :cond_b

    .line 103
    .line 104
    sget v18, Lq8/I8;->b:I

    .line 105
    .line 106
    move-wide/from16 v18, v4

    .line 107
    .line 108
    instance-of v4, v0, Lcom/apple/android/music/model/CommonHeaderCollectionItem;

    .line 109
    .line 110
    if-eqz v4, :cond_9

    .line 111
    .line 112
    move-object v4, v0

    .line 113
    check-cast v4, Lcom/apple/android/music/model/CommonHeaderCollectionItem;

    .line 114
    .line 115
    invoke-virtual {v4}, Lcom/apple/android/music/model/CommonHeaderCollectionItem;->isShowCheckMark()Z

    .line 116
    .line 117
    .line 118
    move-result v4

    .line 119
    if-eqz v4, :cond_9

    .line 120
    .line 121
    goto :goto_8

    .line 122
    :cond_9
    move v7, v15

    .line 123
    :goto_8
    if-eqz v0, :cond_a

    .line 124
    .line 125
    invoke-interface {v0}, Lcom/apple/android/music/model/CollectionItemView;->getIconDrawable()Landroid/graphics/drawable/Drawable;

    .line 126
    .line 127
    .line 128
    move-result-object v4

    .line 129
    goto :goto_a

    .line 130
    :cond_a
    :goto_9
    move-object v4, v14

    .line 131
    goto :goto_a

    .line 132
    :cond_b
    move-wide/from16 v18, v4

    .line 133
    .line 134
    goto :goto_9

    .line 135
    :goto_a
    and-long v20, v2, v8

    .line 136
    .line 137
    cmp-long v5, v20, v18

    .line 138
    .line 139
    if-eqz v5, :cond_c

    .line 140
    .line 141
    if-eqz v0, :cond_c

    .line 142
    .line 143
    invoke-interface {v0}, Lcom/apple/android/music/model/CollectionItemView;->getTitle()Ljava/lang/String;

    .line 144
    .line 145
    .line 146
    move-result-object v5

    .line 147
    move v15, v6

    .line 148
    move v6, v7

    .line 149
    :goto_b
    move/from16 v7, v17

    .line 150
    .line 151
    goto :goto_c

    .line 152
    :cond_c
    move v15, v6

    .line 153
    move v6, v7

    .line 154
    move-object v5, v14

    .line 155
    goto :goto_b

    .line 156
    :cond_d
    move-wide/from16 v18, v4

    .line 157
    .line 158
    move v6, v7

    .line 159
    move v15, v6

    .line 160
    move-object v4, v14

    .line 161
    move-object v5, v4

    .line 162
    move-object/from16 v16, v5

    .line 163
    .line 164
    :goto_c
    and-long/2addr v12, v2

    .line 165
    cmp-long v12, v12, v18

    .line 166
    .line 167
    if-eqz v12, :cond_f

    .line 168
    .line 169
    if-eqz v7, :cond_e

    .line 170
    .line 171
    const-string v16, ""

    .line 172
    .line 173
    :cond_e
    invoke-static/range {v16 .. v16}, Landroid/text/Html;->fromHtml(Ljava/lang/String;)Landroid/text/Spanned;

    .line 174
    .line 175
    .line 176
    move-result-object v14

    .line 177
    :cond_f
    const-wide/16 v16, 0x20

    .line 178
    .line 179
    and-long v16, v2, v16

    .line 180
    .line 181
    cmp-long v7, v16, v18

    .line 182
    .line 183
    if-eqz v7, :cond_10

    .line 184
    .line 185
    iget-object v7, v1, Lq8/G1;->c0:Landroid/view/View;

    .line 186
    .line 187
    check-cast v7, Landroid/widget/LinearLayout;

    .line 188
    .line 189
    iget-object v13, v1, Lq8/H1;->g0:LU8/b;

    .line 190
    .line 191
    invoke-virtual {v7, v13}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 192
    .line 193
    .line 194
    iget-object v7, v1, Lq8/G1;->c0:Landroid/view/View;

    .line 195
    .line 196
    check-cast v7, Landroid/widget/LinearLayout;

    .line 197
    .line 198
    iget-object v13, v1, Lq8/H1;->h0:LU8/c;

    .line 199
    .line 200
    invoke-virtual {v7, v13}, Landroid/view/View;->setOnLongClickListener(Landroid/view/View$OnLongClickListener;)V

    .line 201
    .line 202
    .line 203
    :cond_10
    and-long/2addr v10, v2

    .line 204
    cmp-long v7, v10, v18

    .line 205
    .line 206
    if-eqz v7, :cond_12

    .line 207
    .line 208
    iget-object v7, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 209
    .line 210
    invoke-interface {v7}, Landroidx/databinding/f;->p()Lq8/W2;

    .line 211
    .line 212
    .line 213
    iget-object v7, v1, Lq8/G1;->d0:Landroid/view/View;

    .line 214
    .line 215
    check-cast v7, Lcom/apple/android/music/common/views/TintableImageView;

    .line 216
    .line 217
    invoke-virtual {v7, v4}, Lq/o;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 218
    .line 219
    .line 220
    iget-object v4, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 221
    .line 222
    invoke-interface {v4}, Landroidx/databinding/f;->p()Lq8/W2;

    .line 223
    .line 224
    .line 225
    iget-object v4, v1, Lq8/G1;->X:Lcom/apple/android/music/common/views/CustomTextView;

    .line 226
    .line 227
    sget-object v7, Lq8/G0;->a:Ljava/text/DateFormat;

    .line 228
    .line 229
    instance-of v7, v0, Lcom/apple/android/music/model/CommonHeaderCollectionItem;

    .line 230
    .line 231
    if-eqz v7, :cond_11

    .line 232
    .line 233
    check-cast v0, Lcom/apple/android/music/model/CommonHeaderCollectionItem;

    .line 234
    .line 235
    invoke-virtual {v0}, Lcom/apple/android/music/model/CommonHeaderCollectionItem;->isShowCheckMark()Z

    .line 236
    .line 237
    .line 238
    move-result v0

    .line 239
    if-eqz v0, :cond_11

    .line 240
    .line 241
    invoke-virtual {v4}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 242
    .line 243
    .line 244
    move-result-object v0

    .line 245
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 246
    .line 247
    .line 248
    move-result-object v0

    .line 249
    const v7, 0x7f060081

    .line 250
    .line 251
    .line 252
    invoke-virtual {v0, v7}, Landroid/content/res/Resources;->getColor(I)I

    .line 253
    .line 254
    .line 255
    move-result v0

    .line 256
    goto :goto_d

    .line 257
    :cond_11
    invoke-virtual {v4}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 258
    .line 259
    .line 260
    move-result-object v0

    .line 261
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 262
    .line 263
    .line 264
    move-result-object v0

    .line 265
    const v7, 0x7f06010f

    .line 266
    .line 267
    .line 268
    invoke-virtual {v0, v7}, Landroid/content/res/Resources;->getColor(I)I

    .line 269
    .line 270
    .line 271
    move-result v0

    .line 272
    :goto_d
    invoke-virtual {v4, v0}, Landroid/widget/TextView;->setTextColor(I)V

    .line 273
    .line 274
    .line 275
    iget-object v0, v1, Lq8/H1;->f0:Lcom/apple/android/music/common/views/TintableImageView;

    .line 276
    .line 277
    invoke-virtual {v0, v6}, Landroid/view/View;->setVisibility(I)V

    .line 278
    .line 279
    .line 280
    :cond_12
    and-long/2addr v2, v8

    .line 281
    cmp-long v0, v2, v18

    .line 282
    .line 283
    if-eqz v0, :cond_13

    .line 284
    .line 285
    iget-object v0, v1, Lq8/G1;->X:Lcom/apple/android/music/common/views/CustomTextView;

    .line 286
    .line 287
    invoke-static {v0, v5}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 288
    .line 289
    .line 290
    :cond_13
    if-eqz v12, :cond_14

    .line 291
    .line 292
    iget-object v0, v1, Lq8/H1;->e0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 293
    .line 294
    invoke-static {v0, v14}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 295
    .line 296
    .line 297
    iget-object v0, v1, Lq8/H1;->e0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 298
    .line 299
    invoke-virtual {v0, v15}, Landroid/view/View;->setVisibility(I)V

    .line 300
    .line 301
    .line 302
    :cond_14
    return-void

    .line 303
    :catchall_0
    move-exception v0

    .line 304
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 305
    throw v0
.end method

.method public final v()Z
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-wide v0, p0, Lq8/H1;->i0:J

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
    iput-wide v0, p0, Lq8/H1;->i0:J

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
