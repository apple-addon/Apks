.class public final Lq8/P5;
.super Lq8/b1;
.source "MusicApp"

# interfaces
.implements LU8/c$a;
.implements LU8/b$a;


# instance fields
.field public final a0:Landroid/widget/LinearLayout;

.field public final b0:Lcom/apple/android/music/common/CustomImageView;

.field public final c0:Lcom/apple/android/music/common/views/Monogram;

.field public final d0:Landroid/widget/ImageView;

.field public final e0:Landroid/widget/ImageView;

.field public final f0:Lcom/apple/android/music/common/views/CustomTextView;

.field public final g0:Lcom/apple/android/music/common/views/CustomTextView;

.field public final h0:Lcom/apple/android/music/common/views/CustomTextView;

.field public final i0:LU8/c;

.field public final j0:LU8/b;

.field public k0:J


# direct methods
.method public constructor <init>(Landroidx/databinding/f;Landroid/view/View;)V
    .locals 5

    .line 1
    const/16 v0, 0x8

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-static {p1, p2, v0, v1, v1}, Landroidx/databinding/ViewDataBinding;->C(Landroidx/databinding/f;Landroid/view/View;ILandroidx/databinding/ViewDataBinding$f;Landroid/util/SparseIntArray;)[Ljava/lang/Object;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    const/4 v2, 0x1

    .line 9
    invoke-direct {p0, p1, p2, v2}, Landroidx/databinding/ViewDataBinding;-><init>(Ljava/lang/Object;Landroid/view/View;I)V

    .line 10
    .line 11
    .line 12
    const-wide/16 v3, -0x1

    .line 13
    .line 14
    iput-wide v3, p0, Lq8/P5;->k0:J

    .line 15
    .line 16
    const-class p1, Lq8/w0;

    .line 17
    .line 18
    invoke-virtual {p0, p1}, Landroidx/databinding/ViewDataBinding;->k(Ljava/lang/Class;)V

    .line 19
    .line 20
    .line 21
    const/4 p1, 0x0

    .line 22
    aget-object p1, v0, p1

    .line 23
    .line 24
    check-cast p1, Landroid/widget/LinearLayout;

    .line 25
    .line 26
    iput-object p1, p0, Lq8/P5;->a0:Landroid/widget/LinearLayout;

    .line 27
    .line 28
    invoke-virtual {p1, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 29
    .line 30
    .line 31
    aget-object p1, v0, v2

    .line 32
    .line 33
    check-cast p1, Lcom/apple/android/music/common/CustomImageView;

    .line 34
    .line 35
    iput-object p1, p0, Lq8/P5;->b0:Lcom/apple/android/music/common/CustomImageView;

    .line 36
    .line 37
    invoke-virtual {p1, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 38
    .line 39
    .line 40
    const/4 p1, 0x2

    .line 41
    aget-object v3, v0, p1

    .line 42
    .line 43
    check-cast v3, Lcom/apple/android/music/common/views/Monogram;

    .line 44
    .line 45
    iput-object v3, p0, Lq8/P5;->c0:Lcom/apple/android/music/common/views/Monogram;

    .line 46
    .line 47
    invoke-virtual {v3, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 48
    .line 49
    .line 50
    const/4 v3, 0x3

    .line 51
    aget-object v3, v0, v3

    .line 52
    .line 53
    check-cast v3, Landroid/widget/ImageView;

    .line 54
    .line 55
    iput-object v3, p0, Lq8/P5;->d0:Landroid/widget/ImageView;

    .line 56
    .line 57
    invoke-virtual {v3, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 58
    .line 59
    .line 60
    const/4 v3, 0x4

    .line 61
    aget-object v3, v0, v3

    .line 62
    .line 63
    check-cast v3, Landroid/widget/ImageView;

    .line 64
    .line 65
    iput-object v3, p0, Lq8/P5;->e0:Landroid/widget/ImageView;

    .line 66
    .line 67
    invoke-virtual {v3, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 68
    .line 69
    .line 70
    const/4 v3, 0x5

    .line 71
    aget-object v3, v0, v3

    .line 72
    .line 73
    check-cast v3, Lcom/apple/android/music/common/views/CustomTextView;

    .line 74
    .line 75
    iput-object v3, p0, Lq8/P5;->f0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 76
    .line 77
    invoke-virtual {v3, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 78
    .line 79
    .line 80
    const/4 v3, 0x6

    .line 81
    aget-object v3, v0, v3

    .line 82
    .line 83
    check-cast v3, Lcom/apple/android/music/common/views/CustomTextView;

    .line 84
    .line 85
    iput-object v3, p0, Lq8/P5;->g0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 86
    .line 87
    invoke-virtual {v3, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 88
    .line 89
    .line 90
    const/4 v3, 0x7

    .line 91
    aget-object v0, v0, v3

    .line 92
    .line 93
    check-cast v0, Lcom/apple/android/music/common/views/CustomTextView;

    .line 94
    .line 95
    iput-object v0, p0, Lq8/P5;->h0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 96
    .line 97
    invoke-virtual {v0, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 98
    .line 99
    .line 100
    const v0, 0x7f0a02dc

    .line 101
    .line 102
    .line 103
    invoke-virtual {p2, v0, p0}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 104
    .line 105
    .line 106
    new-instance p2, LU8/c;

    .line 107
    .line 108
    invoke-direct {p2, p0, p1}, LU8/c;-><init>(LU8/c$a;I)V

    .line 109
    .line 110
    .line 111
    iput-object p2, p0, Lq8/P5;->i0:LU8/c;

    .line 112
    .line 113
    new-instance p1, LU8/b;

    .line 114
    .line 115
    invoke-direct {p1, p0, v2}, LU8/b;-><init>(LU8/b$a;I)V

    .line 116
    .line 117
    .line 118
    iput-object p1, p0, Lq8/P5;->j0:LU8/b;

    .line 119
    .line 120
    invoke-virtual {p0}, Lq8/P5;->x()V

    .line 121
    .line 122
    .line 123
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
    iget-wide p2, p0, Lq8/P5;->k0:J

    .line 11
    .line 12
    const-wide/16 v0, 0x1

    .line 13
    .line 14
    or-long/2addr p2, v0

    .line 15
    iput-wide p2, p0, Lq8/P5;->k0:J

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
    iget-wide p2, p0, Lq8/P5;->k0:J

    .line 28
    .line 29
    const-wide/16 v0, 0x8

    .line 30
    .line 31
    or-long/2addr p2, v0

    .line 32
    iput-wide p2, p0, Lq8/P5;->k0:J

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
    iget-wide p2, p0, Lq8/P5;->k0:J

    .line 45
    .line 46
    const-wide/16 v0, 0x10

    .line 47
    .line 48
    or-long/2addr p2, v0

    .line 49
    iput-wide p2, p0, Lq8/P5;->k0:J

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
    iget-wide p2, p0, Lq8/P5;->k0:J

    .line 62
    .line 63
    const-wide/16 v0, 0x20

    .line 64
    .line 65
    or-long/2addr p2, v0

    .line 66
    iput-wide p2, p0, Lq8/P5;->k0:J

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
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    const/16 v2, 0x5c

    .line 4
    .line 5
    if-ne v2, p1, :cond_0

    .line 6
    .line 7
    check-cast p2, Lcom/apple/android/music/model/CollectionItemView;

    .line 8
    .line 9
    invoke-virtual {p0, v0, p2}, Landroidx/databinding/ViewDataBinding;->n0(ILandroidx/databinding/h;)V

    .line 10
    .line 11
    .line 12
    iput-object p2, p0, Lq8/b1;->X:Lcom/apple/android/music/model/CollectionItemView;

    .line 13
    .line 14
    monitor-enter p0

    .line 15
    :try_start_0
    iget-wide p1, p0, Lq8/P5;->k0:J

    .line 16
    .line 17
    const-wide/16 v3, 0x1

    .line 18
    .line 19
    or-long/2addr p1, v3

    .line 20
    iput-wide p1, p0, Lq8/P5;->k0:J

    .line 21
    .line 22
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 23
    invoke-virtual {p0, v2}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 27
    .line 28
    .line 29
    return v1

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
    const/16 v2, 0x150

    .line 34
    .line 35
    if-ne v2, p1, :cond_1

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
    iput p1, p0, Lq8/b1;->Z:I

    .line 44
    .line 45
    monitor-enter p0

    .line 46
    :try_start_2
    iget-wide p1, p0, Lq8/P5;->k0:J

    .line 47
    .line 48
    const-wide/16 v3, 0x2

    .line 49
    .line 50
    or-long/2addr p1, v3

    .line 51
    iput-wide p1, p0, Lq8/P5;->k0:J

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
    return v1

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
    iput-object p2, p0, Lq8/b1;->Y:Lcom/apple/android/music/common/R0;

    .line 71
    .line 72
    monitor-enter p0

    .line 73
    :try_start_4
    iget-wide p1, p0, Lq8/P5;->k0:J

    .line 74
    .line 75
    const-wide/16 v3, 0x4

    .line 76
    .line 77
    or-long/2addr p1, v3

    .line 78
    iput-wide p1, p0, Lq8/P5;->k0:J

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
    return v1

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
    return v0
.end method

.method public final l()V
    .locals 42

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v2, v1, Lq8/P5;->k0:J

    .line 5
    .line 6
    const-wide/16 v4, 0x0

    .line 7
    .line 8
    iput-wide v4, v1, Lq8/P5;->k0:J

    .line 9
    .line 10
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    iget-object v9, v1, Lq8/b1;->X:Lcom/apple/android/music/model/CollectionItemView;

    .line 12
    .line 13
    iget v0, v1, Lq8/b1;->Z:I

    .line 14
    .line 15
    const-wide/16 v6, 0x7b

    .line 16
    .line 17
    and-long/2addr v6, v2

    .line 18
    cmp-long v6, v6, v4

    .line 19
    .line 20
    const-wide/32 v10, 0x20000

    .line 21
    .line 22
    .line 23
    const/16 v12, 0x25

    .line 24
    .line 25
    const-wide/16 v17, 0x71

    .line 26
    .line 27
    const-wide/16 v15, 0x49

    .line 28
    .line 29
    const-wide/16 v19, 0x41

    .line 30
    .line 31
    const/16 v21, 0x1

    .line 32
    .line 33
    move-wide/from16 v22, v4

    .line 34
    .line 35
    const/4 v4, 0x0

    .line 36
    const/4 v5, 0x0

    .line 37
    if-eqz v6, :cond_1d

    .line 38
    .line 39
    and-long v24, v2, v19

    .line 40
    .line 41
    cmp-long v6, v24, v22

    .line 42
    .line 43
    const/16 v24, 0x2

    .line 44
    .line 45
    if-eqz v6, :cond_b

    .line 46
    .line 47
    invoke-static {v9}, Lq8/G0;->G(Lcom/apple/android/music/model/CollectionItemView;)Z

    .line 48
    .line 49
    .line 50
    move-result v25

    .line 51
    invoke-static {v9}, Lq8/G0;->e(Lcom/apple/android/music/model/CollectionItemView;)I

    .line 52
    .line 53
    .line 54
    move-result v26

    .line 55
    if-eqz v6, :cond_1

    .line 56
    .line 57
    if-eqz v25, :cond_0

    .line 58
    .line 59
    const-wide/32 v27, 0x1000000

    .line 60
    .line 61
    .line 62
    :goto_0
    or-long v2, v2, v27

    .line 63
    .line 64
    goto :goto_1

    .line 65
    :cond_0
    const-wide/32 v27, 0x800000

    .line 66
    .line 67
    .line 68
    goto :goto_0

    .line 69
    :cond_1
    :goto_1
    if-eqz v9, :cond_2

    .line 70
    .line 71
    invoke-interface {v9}, Lcom/apple/android/music/model/CollectionItemView;->isHiddenOnSocialProfile()Z

    .line 72
    .line 73
    .line 74
    move-result v5

    .line 75
    invoke-interface {v9}, Lcom/apple/android/music/model/CollectionItemView;->getPosition()I

    .line 76
    .line 77
    .line 78
    move-result v6

    .line 79
    invoke-interface {v9}, Lcom/apple/android/music/model/CollectionItemView;->getImageAspectRatio()F

    .line 80
    .line 81
    .line 82
    move-result v27

    .line 83
    goto :goto_2

    .line 84
    :cond_2
    move v6, v4

    .line 85
    move/from16 v27, v5

    .line 86
    .line 87
    move v5, v6

    .line 88
    :goto_2
    and-long v28, v2, v19

    .line 89
    .line 90
    cmp-long v28, v28, v22

    .line 91
    .line 92
    if-eqz v28, :cond_4

    .line 93
    .line 94
    if-eqz v5, :cond_3

    .line 95
    .line 96
    const-wide/16 v28, 0x400

    .line 97
    .line 98
    :goto_3
    or-long v2, v2, v28

    .line 99
    .line 100
    goto :goto_4

    .line 101
    :cond_3
    const-wide/16 v28, 0x200

    .line 102
    .line 103
    goto :goto_3

    .line 104
    :cond_4
    :goto_4
    if-eqz v25, :cond_5

    .line 105
    .line 106
    move/from16 v25, v4

    .line 107
    .line 108
    goto :goto_5

    .line 109
    :cond_5
    const/16 v25, 0x8

    .line 110
    .line 111
    :goto_5
    if-eqz v5, :cond_6

    .line 112
    .line 113
    move v5, v4

    .line 114
    goto :goto_6

    .line 115
    :cond_6
    const/4 v5, 0x4

    .line 116
    :goto_6
    if-lez v6, :cond_7

    .line 117
    .line 118
    move/from16 v6, v21

    .line 119
    .line 120
    goto :goto_7

    .line 121
    :cond_7
    move v6, v4

    .line 122
    :goto_7
    and-long v28, v2, v19

    .line 123
    .line 124
    cmp-long v28, v28, v22

    .line 125
    .line 126
    if-eqz v28, :cond_9

    .line 127
    .line 128
    if-eqz v6, :cond_8

    .line 129
    .line 130
    const-wide/16 v28, 0x100

    .line 131
    .line 132
    :goto_8
    or-long v2, v2, v28

    .line 133
    .line 134
    goto :goto_9

    .line 135
    :cond_8
    const-wide/16 v28, 0x80

    .line 136
    .line 137
    goto :goto_8

    .line 138
    :cond_9
    :goto_9
    if-eqz v6, :cond_a

    .line 139
    .line 140
    move/from16 v6, v21

    .line 141
    .line 142
    goto :goto_a

    .line 143
    :cond_a
    move/from16 v6, v24

    .line 144
    .line 145
    goto :goto_a

    .line 146
    :cond_b
    move v6, v4

    .line 147
    move/from16 v25, v6

    .line 148
    .line 149
    move/from16 v26, v25

    .line 150
    .line 151
    move/from16 v27, v5

    .line 152
    .line 153
    move/from16 v5, v26

    .line 154
    .line 155
    :goto_a
    and-long v28, v2, v17

    .line 156
    .line 157
    cmp-long v28, v28, v22

    .line 158
    .line 159
    if-eqz v28, :cond_c

    .line 160
    .line 161
    if-eqz v9, :cond_c

    .line 162
    .line 163
    invoke-interface {v9}, Lcom/apple/android/music/model/CollectionItemView;->isExplicit()Z

    .line 164
    .line 165
    .line 166
    move-result v28

    .line 167
    invoke-interface {v9}, Lcom/apple/android/music/model/CollectionItemView;->getTitle()Ljava/lang/String;

    .line 168
    .line 169
    .line 170
    move-result-object v29

    .line 171
    goto :goto_b

    .line 172
    :cond_c
    move/from16 v28, v4

    .line 173
    .line 174
    const/16 v29, 0x0

    .line 175
    .line 176
    :goto_b
    and-long v30, v2, v15

    .line 177
    .line 178
    cmp-long v30, v30, v22

    .line 179
    .line 180
    if-eqz v30, :cond_1c

    .line 181
    .line 182
    if-eqz v9, :cond_d

    .line 183
    .line 184
    invoke-interface {v9}, Lcom/apple/android/music/model/CollectionItemView;->getImageUrl()Ljava/lang/String;

    .line 185
    .line 186
    .line 187
    move-result-object v30

    .line 188
    invoke-interface {v9}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 189
    .line 190
    .line 191
    move-result v31

    .line 192
    move/from16 v7, v31

    .line 193
    .line 194
    :goto_c
    const-wide/32 v31, 0x8000

    .line 195
    .line 196
    .line 197
    goto :goto_d

    .line 198
    :cond_d
    move v7, v4

    .line 199
    const/16 v30, 0x0

    .line 200
    .line 201
    goto :goto_c

    .line 202
    :goto_d
    const/16 v8, 0xb

    .line 203
    .line 204
    if-ne v7, v8, :cond_e

    .line 205
    .line 206
    move/from16 v8, v21

    .line 207
    .line 208
    goto :goto_e

    .line 209
    :cond_e
    move v8, v4

    .line 210
    :goto_e
    if-eq v7, v12, :cond_f

    .line 211
    .line 212
    move/from16 v33, v21

    .line 213
    .line 214
    goto :goto_f

    .line 215
    :cond_f
    move/from16 v33, v4

    .line 216
    .line 217
    :goto_f
    and-long v34, v2, v19

    .line 218
    .line 219
    cmp-long v34, v34, v22

    .line 220
    .line 221
    if-eqz v34, :cond_11

    .line 222
    .line 223
    if-eqz v8, :cond_10

    .line 224
    .line 225
    const-wide/16 v34, 0x4000

    .line 226
    .line 227
    :goto_10
    or-long v2, v2, v34

    .line 228
    .line 229
    goto :goto_11

    .line 230
    :cond_10
    const-wide/16 v34, 0x2000

    .line 231
    .line 232
    goto :goto_10

    .line 233
    :cond_11
    :goto_11
    and-long v34, v2, v15

    .line 234
    .line 235
    cmp-long v34, v34, v22

    .line 236
    .line 237
    if-eqz v34, :cond_13

    .line 238
    .line 239
    if-eqz v8, :cond_12

    .line 240
    .line 241
    const-wide/32 v34, 0x40000

    .line 242
    .line 243
    .line 244
    or-long v2, v2, v34

    .line 245
    .line 246
    goto :goto_12

    .line 247
    :cond_12
    or-long/2addr v2, v10

    .line 248
    :cond_13
    :goto_12
    and-long v34, v2, v15

    .line 249
    .line 250
    cmp-long v34, v34, v22

    .line 251
    .line 252
    if-eqz v34, :cond_15

    .line 253
    .line 254
    if-eqz v33, :cond_14

    .line 255
    .line 256
    const-wide/32 v34, 0x10000

    .line 257
    .line 258
    .line 259
    or-long v2, v2, v34

    .line 260
    .line 261
    goto :goto_13

    .line 262
    :cond_14
    or-long v2, v2, v31

    .line 263
    .line 264
    :cond_15
    :goto_13
    and-long v34, v2, v19

    .line 265
    .line 266
    cmp-long v34, v34, v22

    .line 267
    .line 268
    if-eqz v34, :cond_16

    .line 269
    .line 270
    if-eqz v8, :cond_16

    .line 271
    .line 272
    move/from16 v35, v24

    .line 273
    .line 274
    goto :goto_14

    .line 275
    :cond_16
    move/from16 v35, v4

    .line 276
    .line 277
    :goto_14
    move-wide/from16 v36, v10

    .line 278
    .line 279
    if-eqz v34, :cond_1b

    .line 280
    .line 281
    const/4 v10, 0x6

    .line 282
    if-ne v7, v10, :cond_17

    .line 283
    .line 284
    move/from16 v10, v21

    .line 285
    .line 286
    goto :goto_15

    .line 287
    :cond_17
    move v10, v4

    .line 288
    :goto_15
    if-eqz v34, :cond_19

    .line 289
    .line 290
    if-eqz v10, :cond_18

    .line 291
    .line 292
    const-wide/32 v38, 0x100000

    .line 293
    .line 294
    .line 295
    :goto_16
    or-long v2, v2, v38

    .line 296
    .line 297
    goto :goto_17

    .line 298
    :cond_18
    const-wide/32 v38, 0x80000

    .line 299
    .line 300
    .line 301
    goto :goto_16

    .line 302
    :cond_19
    :goto_17
    if-eqz v10, :cond_1a

    .line 303
    .line 304
    goto :goto_18

    .line 305
    :cond_1a
    move/from16 v24, v4

    .line 306
    .line 307
    :goto_18
    move v10, v8

    .line 308
    move/from16 v11, v24

    .line 309
    .line 310
    :goto_19
    move/from16 v13, v25

    .line 311
    .line 312
    move/from16 v14, v26

    .line 313
    .line 314
    move/from16 v40, v28

    .line 315
    .line 316
    move-object/from16 v41, v29

    .line 317
    .line 318
    move v8, v7

    .line 319
    move v7, v6

    .line 320
    move/from16 v6, v27

    .line 321
    .line 322
    move-wide/from16 v26, v15

    .line 323
    .line 324
    move/from16 v15, v35

    .line 325
    .line 326
    goto :goto_1a

    .line 327
    :cond_1b
    move v11, v4

    .line 328
    move v10, v8

    .line 329
    goto :goto_19

    .line 330
    :cond_1c
    move-wide/from16 v36, v10

    .line 331
    .line 332
    const-wide/32 v31, 0x8000

    .line 333
    .line 334
    .line 335
    move v8, v4

    .line 336
    move v10, v8

    .line 337
    move v11, v10

    .line 338
    move/from16 v33, v11

    .line 339
    .line 340
    move v7, v6

    .line 341
    move/from16 v13, v25

    .line 342
    .line 343
    move/from16 v14, v26

    .line 344
    .line 345
    move/from16 v6, v27

    .line 346
    .line 347
    move/from16 v40, v28

    .line 348
    .line 349
    move-object/from16 v41, v29

    .line 350
    .line 351
    const/16 v30, 0x0

    .line 352
    .line 353
    move-wide/from16 v26, v15

    .line 354
    .line 355
    move/from16 v15, v33

    .line 356
    .line 357
    goto :goto_1a

    .line 358
    :cond_1d
    move-wide/from16 v36, v10

    .line 359
    .line 360
    const-wide/32 v31, 0x8000

    .line 361
    .line 362
    .line 363
    move v7, v4

    .line 364
    move v8, v7

    .line 365
    move v10, v8

    .line 366
    move v11, v10

    .line 367
    move v13, v11

    .line 368
    move v14, v13

    .line 369
    move/from16 v33, v14

    .line 370
    .line 371
    move/from16 v40, v33

    .line 372
    .line 373
    move v6, v5

    .line 374
    move-wide/from16 v26, v15

    .line 375
    .line 376
    const/16 v30, 0x0

    .line 377
    .line 378
    const/16 v41, 0x0

    .line 379
    .line 380
    move/from16 v5, v40

    .line 381
    .line 382
    move v15, v5

    .line 383
    :goto_1a
    and-long v28, v2, v31

    .line 384
    .line 385
    cmp-long v16, v28, v22

    .line 386
    .line 387
    if-eqz v16, :cond_1e

    .line 388
    .line 389
    if-eqz v30, :cond_1e

    .line 390
    .line 391
    move/from16 v16, v21

    .line 392
    .line 393
    goto :goto_1b

    .line 394
    :cond_1e
    move/from16 v16, v4

    .line 395
    .line 396
    :goto_1b
    and-long v28, v2, v36

    .line 397
    .line 398
    cmp-long v28, v28, v22

    .line 399
    .line 400
    if-eqz v28, :cond_1f

    .line 401
    .line 402
    if-ne v8, v12, :cond_1f

    .line 403
    .line 404
    move/from16 v8, v21

    .line 405
    .line 406
    goto :goto_1c

    .line 407
    :cond_1f
    move v8, v4

    .line 408
    :goto_1c
    and-long v28, v2, v26

    .line 409
    .line 410
    cmp-long v12, v28, v22

    .line 411
    .line 412
    if-eqz v12, :cond_28

    .line 413
    .line 414
    if-eqz v33, :cond_20

    .line 415
    .line 416
    move/from16 v16, v21

    .line 417
    .line 418
    :cond_20
    if-eqz v10, :cond_21

    .line 419
    .line 420
    goto :goto_1d

    .line 421
    :cond_21
    move/from16 v21, v8

    .line 422
    .line 423
    :goto_1d
    if-eqz v12, :cond_23

    .line 424
    .line 425
    if-eqz v16, :cond_22

    .line 426
    .line 427
    const-wide/16 v28, 0x1000

    .line 428
    .line 429
    :goto_1e
    or-long v2, v2, v28

    .line 430
    .line 431
    goto :goto_1f

    .line 432
    :cond_22
    const-wide/16 v28, 0x800

    .line 433
    .line 434
    goto :goto_1e

    .line 435
    :cond_23
    :goto_1f
    and-long v28, v2, v26

    .line 436
    .line 437
    cmp-long v8, v28, v22

    .line 438
    .line 439
    if-eqz v8, :cond_25

    .line 440
    .line 441
    if-eqz v21, :cond_24

    .line 442
    .line 443
    const-wide/32 v28, 0x400000

    .line 444
    .line 445
    .line 446
    :goto_20
    or-long v2, v2, v28

    .line 447
    .line 448
    goto :goto_21

    .line 449
    :cond_24
    const-wide/32 v28, 0x200000

    .line 450
    .line 451
    .line 452
    goto :goto_20

    .line 453
    :cond_25
    :goto_21
    if-eqz v16, :cond_26

    .line 454
    .line 455
    const/16 v24, 0x8

    .line 456
    .line 457
    goto :goto_22

    .line 458
    :cond_26
    move/from16 v24, v4

    .line 459
    .line 460
    :goto_22
    if-eqz v21, :cond_27

    .line 461
    .line 462
    sget-object v8, Lcom/apple/android/music/i0;->CIRCLE:Lcom/apple/android/music/i0;

    .line 463
    .line 464
    goto :goto_23

    .line 465
    :cond_27
    sget-object v8, Lcom/apple/android/music/i0;->SQUARE:Lcom/apple/android/music/i0;

    .line 466
    .line 467
    goto :goto_23

    .line 468
    :cond_28
    move/from16 v24, v4

    .line 469
    .line 470
    const/4 v8, 0x0

    .line 471
    :goto_23
    const-wide/16 v28, 0x40

    .line 472
    .line 473
    and-long v28, v2, v28

    .line 474
    .line 475
    cmp-long v10, v28, v22

    .line 476
    .line 477
    if-eqz v10, :cond_29

    .line 478
    .line 479
    iget-object v10, v1, Lq8/P5;->a0:Landroid/widget/LinearLayout;

    .line 480
    .line 481
    iget-object v12, v1, Lq8/P5;->j0:LU8/b;

    .line 482
    .line 483
    invoke-virtual {v10, v12}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 484
    .line 485
    .line 486
    iget-object v10, v1, Lq8/P5;->a0:Landroid/widget/LinearLayout;

    .line 487
    .line 488
    iget-object v12, v1, Lq8/P5;->i0:LU8/c;

    .line 489
    .line 490
    invoke-virtual {v10, v12}, Landroid/view/View;->setOnLongClickListener(Landroid/view/View$OnLongClickListener;)V

    .line 491
    .line 492
    .line 493
    :cond_29
    and-long v19, v2, v19

    .line 494
    .line 495
    cmp-long v10, v19, v22

    .line 496
    .line 497
    if-eqz v10, :cond_2a

    .line 498
    .line 499
    iget-object v10, v1, Lq8/P5;->b0:Lcom/apple/android/music/common/CustomImageView;

    .line 500
    .line 501
    invoke-virtual {v10, v6}, Lcom/apple/android/music/common/CustomImageView;->setAspectRatio(F)V

    .line 502
    .line 503
    .line 504
    iget-object v6, v1, Lq8/P5;->b0:Lcom/apple/android/music/common/CustomImageView;

    .line 505
    .line 506
    invoke-virtual {v6, v9}, Lcom/apple/android/music/common/CustomImageView;->setBadgeContentItem(Lcom/apple/android/music/model/CollectionItemView;)V

    .line 507
    .line 508
    .line 509
    iget-object v6, v1, Lq8/P5;->d0:Landroid/widget/ImageView;

    .line 510
    .line 511
    invoke-virtual {v6, v5}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 512
    .line 513
    .line 514
    iget-object v5, v1, Lq8/P5;->e0:Landroid/widget/ImageView;

    .line 515
    .line 516
    sget-object v6, Lq8/G0;->a:Ljava/text/DateFormat;

    .line 517
    .line 518
    invoke-virtual {v5, v14}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 519
    .line 520
    .line 521
    iget-object v5, v1, Lq8/P5;->e0:Landroid/widget/ImageView;

    .line 522
    .line 523
    invoke-virtual {v5, v13}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 524
    .line 525
    .line 526
    iget-object v5, v1, Lq8/P5;->f0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 527
    .line 528
    invoke-virtual {v5, v7}, Landroid/widget/TextView;->setMaxLines(I)V

    .line 529
    .line 530
    .line 531
    iget-object v5, v1, Lq8/P5;->f0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 532
    .line 533
    invoke-virtual {v5, v15}, Landroid/widget/TextView;->setMinLines(I)V

    .line 534
    .line 535
    .line 536
    iget-object v5, v1, Lq8/P5;->f0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 537
    .line 538
    invoke-static {v5, v9}, Lq8/G0;->w(Landroid/widget/TextView;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 539
    .line 540
    .line 541
    iget-object v5, v1, Lq8/P5;->f0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 542
    .line 543
    invoke-static {v5, v9}, Lq8/G0;->t(Landroid/widget/TextView;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 544
    .line 545
    .line 546
    iget-object v5, v1, Lq8/P5;->g0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 547
    .line 548
    invoke-virtual {v5, v11}, Landroid/widget/TextView;->setMinLines(I)V

    .line 549
    .line 550
    .line 551
    iget-object v5, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 552
    .line 553
    invoke-interface {v5}, Landroidx/databinding/f;->p()Lq8/W2;

    .line 554
    .line 555
    .line 556
    move-result-object v5

    .line 557
    iget-object v6, v1, Lq8/P5;->g0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 558
    .line 559
    invoke-interface {v5, v6, v9, v4}, Lq8/w0;->d(Landroid/widget/TextView;Lcom/apple/android/music/model/CollectionItemView;Z)V

    .line 560
    .line 561
    .line 562
    iget-object v4, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 563
    .line 564
    invoke-interface {v4}, Landroidx/databinding/f;->p()Lq8/W2;

    .line 565
    .line 566
    .line 567
    move-result-object v4

    .line 568
    iget-object v5, v1, Lq8/P5;->h0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 569
    .line 570
    invoke-virtual {v4, v5, v9}, Lq8/W2;->E(Lcom/apple/android/music/common/views/CustomTextView;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 571
    .line 572
    .line 573
    :cond_2a
    and-long v4, v2, v26

    .line 574
    .line 575
    cmp-long v4, v4, v22

    .line 576
    .line 577
    if-eqz v4, :cond_2b

    .line 578
    .line 579
    iget-object v4, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 580
    .line 581
    move-object v6, v4

    .line 582
    check-cast v6, Lq8/w0;

    .line 583
    .line 584
    iget-object v7, v1, Lq8/P5;->b0:Lcom/apple/android/music/common/CustomImageView;

    .line 585
    .line 586
    const/4 v13, 0x0

    .line 587
    const/4 v14, 0x0

    .line 588
    const/4 v10, 0x0

    .line 589
    const/4 v12, 0x0

    .line 590
    const/4 v15, 0x0

    .line 591
    const/16 v16, 0x0

    .line 592
    .line 593
    move-object v11, v8

    .line 594
    move/from16 v4, v24

    .line 595
    .line 596
    move-object/from16 v8, v30

    .line 597
    .line 598
    invoke-static/range {v6 .. v16}, Lq8/G0;->m(Lq8/w0;Landroid/view/View;Ljava/lang/String;Lcom/apple/android/music/model/CollectionItemView;Lj7/a;Lcom/apple/android/music/i0;[Ljava/lang/String;Ljava/lang/Integer;Lq8/G0$c;FLcom/apple/android/music/model/ArtworkVariantType;)V

    .line 599
    .line 600
    .line 601
    iget-object v5, v1, Lq8/P5;->c0:Lcom/apple/android/music/common/views/Monogram;

    .line 602
    .line 603
    invoke-virtual {v5, v4}, Landroid/view/View;->setVisibility(I)V

    .line 604
    .line 605
    .line 606
    :cond_2b
    const-wide/16 v4, 0x51

    .line 607
    .line 608
    and-long/2addr v4, v2

    .line 609
    cmp-long v4, v4, v22

    .line 610
    .line 611
    if-eqz v4, :cond_2c

    .line 612
    .line 613
    iget-object v4, v1, Lq8/P5;->c0:Lcom/apple/android/music/common/views/Monogram;

    .line 614
    .line 615
    move-object/from16 v14, v41

    .line 616
    .line 617
    invoke-virtual {v4, v14}, Lcom/apple/android/music/common/views/Monogram;->setUserName(Ljava/lang/String;)V

    .line 618
    .line 619
    .line 620
    iget-object v4, v1, Lq8/P5;->f0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 621
    .line 622
    invoke-static {v4, v14}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 623
    .line 624
    .line 625
    goto :goto_24

    .line 626
    :cond_2c
    move-object/from16 v14, v41

    .line 627
    .line 628
    :goto_24
    and-long v4, v2, v17

    .line 629
    .line 630
    cmp-long v4, v4, v22

    .line 631
    .line 632
    if-eqz v4, :cond_2d

    .line 633
    .line 634
    iget-object v4, v1, Lq8/P5;->f0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 635
    .line 636
    move/from16 v5, v40

    .line 637
    .line 638
    invoke-static {v4, v5, v14}, Lq8/T1;->b(Lcom/apple/android/music/common/views/CustomTextView;ZLjava/lang/CharSequence;)V

    .line 639
    .line 640
    .line 641
    :cond_2d
    const-wide/16 v4, 0x43

    .line 642
    .line 643
    and-long/2addr v2, v4

    .line 644
    cmp-long v2, v2, v22

    .line 645
    .line 646
    if-eqz v2, :cond_2e

    .line 647
    .line 648
    iget-object v2, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 649
    .line 650
    invoke-interface {v2}, Landroidx/databinding/f;->p()Lq8/W2;

    .line 651
    .line 652
    .line 653
    move-result-object v2

    .line 654
    iget-object v1, v1, Lq8/P5;->g0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 655
    .line 656
    invoke-interface {v2, v0, v1, v9}, Lq8/w0;->a(ILandroid/view/View;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 657
    .line 658
    .line 659
    :cond_2e
    return-void

    .line 660
    :catchall_0
    move-exception v0

    .line 661
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 662
    throw v0
.end method

.method public final v()Z
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-wide v0, p0, Lq8/P5;->k0:J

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
    iput-wide v0, p0, Lq8/P5;->k0:J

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
