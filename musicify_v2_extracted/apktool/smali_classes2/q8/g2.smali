.class public final Lq8/g2;
.super Lq8/b1;
.source "MusicApp"

# interfaces
.implements LU8/b$a;


# instance fields
.field public final a0:Lcom/apple/android/music/common/ConnectSharedContentImageView;

.field public final b0:LU8/b;

.field public c0:J


# direct methods
.method public constructor <init>(Landroidx/databinding/f;Landroid/view/View;)V
    .locals 5

    .line 1
    const/4 v0, 0x2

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
    invoke-direct {p0, p1, p2, v2}, Landroidx/databinding/ViewDataBinding;-><init>(Ljava/lang/Object;Landroid/view/View;I)V

    .line 9
    .line 10
    .line 11
    const-wide/16 v3, -0x1

    .line 12
    .line 13
    iput-wide v3, p0, Lq8/g2;->c0:J

    .line 14
    .line 15
    const/4 p1, 0x0

    .line 16
    aget-object p1, v0, p1

    .line 17
    .line 18
    check-cast p1, Landroid/widget/LinearLayout;

    .line 19
    .line 20
    invoke-virtual {p1, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 21
    .line 22
    .line 23
    aget-object p1, v0, v2

    .line 24
    .line 25
    check-cast p1, Lcom/apple/android/music/common/ConnectSharedContentImageView;

    .line 26
    .line 27
    iput-object p1, p0, Lq8/g2;->a0:Lcom/apple/android/music/common/ConnectSharedContentImageView;

    .line 28
    .line 29
    invoke-virtual {p1, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 30
    .line 31
    .line 32
    const p1, 0x7f0a02dc

    .line 33
    .line 34
    .line 35
    invoke-virtual {p2, p1, p0}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 36
    .line 37
    .line 38
    new-instance p1, LU8/b;

    .line 39
    .line 40
    invoke-direct {p1, p0, v2}, LU8/b;-><init>(LU8/b$a;I)V

    .line 41
    .line 42
    .line 43
    iput-object p1, p0, Lq8/g2;->b0:LU8/b;

    .line 44
    .line 45
    invoke-virtual {p0}, Lq8/g2;->x()V

    .line 46
    .line 47
    .line 48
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
    if-nez p2, :cond_1

    .line 7
    .line 8
    monitor-enter p0

    .line 9
    :try_start_0
    iget-wide p1, p0, Lq8/g2;->c0:J

    .line 10
    .line 11
    const-wide/16 v0, 0x1

    .line 12
    .line 13
    or-long/2addr p1, v0

    .line 14
    iput-wide p1, p0, Lq8/g2;->c0:J

    .line 15
    .line 16
    monitor-exit p0

    .line 17
    const/4 p0, 0x1

    .line 18
    return p0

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
    :goto_0
    const/4 p0, 0x0

    .line 23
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

.method public final j0(ILjava/lang/Object;)Z
    .locals 5

    .line 1
    const/4 v0, 0x1

    .line 2
    const/16 v1, 0x5f

    .line 3
    .line 4
    if-ne v1, p1, :cond_0

    .line 5
    .line 6
    check-cast p2, Lcom/apple/android/music/common/R0;

    .line 7
    .line 8
    iput-object p2, p0, Lq8/b1;->Y:Lcom/apple/android/music/common/R0;

    .line 9
    .line 10
    monitor-enter p0

    .line 11
    :try_start_0
    iget-wide p1, p0, Lq8/g2;->c0:J

    .line 12
    .line 13
    const-wide/16 v2, 0x2

    .line 14
    .line 15
    or-long/2addr p1, v2

    .line 16
    iput-wide p1, p0, Lq8/g2;->c0:J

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
    const/16 v1, 0x150

    .line 30
    .line 31
    if-ne v1, p1, :cond_1

    .line 32
    .line 33
    check-cast p2, Ljava/lang/Integer;

    .line 34
    .line 35
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 36
    .line 37
    .line 38
    move-result p1

    .line 39
    iput p1, p0, Lq8/b1;->Z:I

    .line 40
    .line 41
    monitor-enter p0

    .line 42
    :try_start_2
    iget-wide p1, p0, Lq8/g2;->c0:J

    .line 43
    .line 44
    const-wide/16 v2, 0x4

    .line 45
    .line 46
    or-long/2addr p1, v2

    .line 47
    iput-wide p1, p0, Lq8/g2;->c0:J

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
    iput-object p2, p0, Lq8/b1;->X:Lcom/apple/android/music/model/CollectionItemView;

    .line 71
    .line 72
    monitor-enter p0

    .line 73
    :try_start_4
    iget-wide p1, p0, Lq8/g2;->c0:J

    .line 74
    .line 75
    const-wide/16 v3, 0x1

    .line 76
    .line 77
    or-long/2addr p1, v3

    .line 78
    iput-wide p1, p0, Lq8/g2;->c0:J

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
    .locals 20

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v2, v1, Lq8/g2;->c0:J

    .line 5
    .line 6
    const-wide/16 v4, 0x0

    .line 7
    .line 8
    iput-wide v4, v1, Lq8/g2;->c0:J

    .line 9
    .line 10
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    iget-object v0, v1, Lq8/b1;->X:Lcom/apple/android/music/model/CollectionItemView;

    .line 12
    .line 13
    const-wide/16 v6, 0x9

    .line 14
    .line 15
    and-long/2addr v6, v2

    .line 16
    cmp-long v6, v6, v4

    .line 17
    .line 18
    const/4 v7, 0x0

    .line 19
    const/4 v8, 0x0

    .line 20
    if-eqz v6, :cond_1

    .line 21
    .line 22
    if-eqz v0, :cond_0

    .line 23
    .line 24
    invoke-interface {v0}, Lcom/apple/android/music/model/CollectionItemView;->getImageUrl()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v7

    .line 28
    invoke-interface {v0}, Lcom/apple/android/music/model/CollectionItemView;->getImageAspectRatio()F

    .line 29
    .line 30
    .line 31
    move-result v8

    .line 32
    :cond_0
    iget-object v9, v1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 33
    .line 34
    invoke-virtual {v9}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 35
    .line 36
    .line 37
    move-result-object v9

    .line 38
    invoke-static {v9, v0}, Lq8/s2;->H(Landroid/content/Context;Lcom/apple/android/music/model/CollectionItemView;)Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    move-object v11, v7

    .line 43
    move-object v7, v0

    .line 44
    goto :goto_0

    .line 45
    :cond_1
    move-object v11, v7

    .line 46
    :goto_0
    if-eqz v6, :cond_2

    .line 47
    .line 48
    iget-object v0, v1, Lq8/g2;->a0:Lcom/apple/android/music/common/ConnectSharedContentImageView;

    .line 49
    .line 50
    invoke-virtual {v0, v8}, Lcom/apple/android/music/common/ConnectSharedContentImageView;->setAspectRatio(F)V

    .line 51
    .line 52
    .line 53
    iget-object v0, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 54
    .line 55
    move-object v9, v0

    .line 56
    check-cast v9, Lq8/w0;

    .line 57
    .line 58
    iget-object v10, v1, Lq8/g2;->a0:Lcom/apple/android/music/common/ConnectSharedContentImageView;

    .line 59
    .line 60
    const/16 v16, 0x0

    .line 61
    .line 62
    const/16 v17, 0x0

    .line 63
    .line 64
    const/4 v12, 0x0

    .line 65
    const/4 v13, 0x0

    .line 66
    const/4 v14, 0x0

    .line 67
    const/4 v15, 0x0

    .line 68
    const/16 v18, 0x0

    .line 69
    .line 70
    const/16 v19, 0x0

    .line 71
    .line 72
    invoke-static/range {v9 .. v19}, Lq8/G0;->m(Lq8/w0;Landroid/view/View;Ljava/lang/String;Lcom/apple/android/music/model/CollectionItemView;Lj7/a;Lcom/apple/android/music/i0;[Ljava/lang/String;Ljava/lang/Integer;Lq8/G0$c;FLcom/apple/android/music/model/ArtworkVariantType;)V

    .line 73
    .line 74
    .line 75
    sget v0, Landroidx/databinding/ViewDataBinding;->L:I

    .line 76
    .line 77
    const/4 v6, 0x4

    .line 78
    if-lt v0, v6, :cond_2

    .line 79
    .line 80
    iget-object v0, v1, Lq8/g2;->a0:Lcom/apple/android/music/common/ConnectSharedContentImageView;

    .line 81
    .line 82
    invoke-virtual {v0, v7}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 83
    .line 84
    .line 85
    :cond_2
    const-wide/16 v6, 0x8

    .line 86
    .line 87
    and-long/2addr v2, v6

    .line 88
    cmp-long v0, v2, v4

    .line 89
    .line 90
    if-eqz v0, :cond_3

    .line 91
    .line 92
    iget-object v0, v1, Lq8/g2;->a0:Lcom/apple/android/music/common/ConnectSharedContentImageView;

    .line 93
    .line 94
    iget-object v1, v1, Lq8/g2;->b0:LU8/b;

    .line 95
    .line 96
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 97
    .line 98
    .line 99
    :cond_3
    return-void

    .line 100
    :catchall_0
    move-exception v0

    .line 101
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 102
    throw v0
.end method

.method public final v()Z
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-wide v0, p0, Lq8/g2;->c0:J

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
    iput-wide v0, p0, Lq8/g2;->c0:J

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
