.class public final Lq8/S4;
.super Lq8/Q4;
.source "MusicApp"


# static fields
.field public static final m0:Landroid/util/SparseIntArray;


# instance fields
.field public l0:J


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
    sput-object v0, Lq8/S4;->m0:Landroid/util/SparseIntArray;

    .line 7
    .line 8
    const v1, 0x7f0a0156

    .line 9
    .line 10
    .line 11
    const/4 v2, 0x4

    .line 12
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 13
    .line 14
    .line 15
    const v1, 0x7f0a0a9d

    .line 16
    .line 17
    .line 18
    const/4 v2, 0x5

    .line 19
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 20
    .line 21
    .line 22
    const v1, 0x7f0a0afc

    .line 23
    .line 24
    .line 25
    const/4 v2, 0x6

    .line 26
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 27
    .line 28
    .line 29
    const v1, 0x7f0a08be

    .line 30
    .line 31
    .line 32
    const/4 v2, 0x7

    .line 33
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 34
    .line 35
    .line 36
    const v1, 0x7f0a08c5

    .line 37
    .line 38
    .line 39
    const/16 v2, 0x8

    .line 40
    .line 41
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 42
    .line 43
    .line 44
    return-void
.end method


# virtual methods
.method public final S(IILjava/lang/Object;)Z
    .locals 3

    .line 1
    const/4 v0, 0x1

    .line 2
    if-eqz p1, :cond_2

    .line 3
    .line 4
    if-eq p1, v0, :cond_1

    .line 5
    .line 6
    const/4 v1, 0x2

    .line 7
    if-eq p1, v1, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    check-cast p3, Landroidx/lifecycle/H;

    .line 11
    .line 12
    if-nez p2, :cond_3

    .line 13
    .line 14
    monitor-enter p0

    .line 15
    :try_start_0
    iget-wide p1, p0, Lq8/S4;->l0:J

    .line 16
    .line 17
    const-wide/16 v1, 0x4

    .line 18
    .line 19
    or-long/2addr p1, v1

    .line 20
    iput-wide p1, p0, Lq8/S4;->l0:J

    .line 21
    .line 22
    monitor-exit p0

    .line 23
    return v0

    .line 24
    :catchall_0
    move-exception p1

    .line 25
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 26
    throw p1

    .line 27
    :cond_1
    check-cast p3, Landroidx/lifecycle/H;

    .line 28
    .line 29
    if-nez p2, :cond_3

    .line 30
    .line 31
    monitor-enter p0

    .line 32
    :try_start_1
    iget-wide p1, p0, Lq8/S4;->l0:J

    .line 33
    .line 34
    const-wide/16 v1, 0x2

    .line 35
    .line 36
    or-long/2addr p1, v1

    .line 37
    iput-wide p1, p0, Lq8/S4;->l0:J

    .line 38
    .line 39
    monitor-exit p0

    .line 40
    return v0

    .line 41
    :catchall_1
    move-exception p1

    .line 42
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 43
    throw p1

    .line 44
    :cond_2
    check-cast p3, Landroidx/lifecycle/H;

    .line 45
    .line 46
    if-nez p2, :cond_3

    .line 47
    .line 48
    monitor-enter p0

    .line 49
    :try_start_2
    iget-wide p1, p0, Lq8/S4;->l0:J

    .line 50
    .line 51
    const-wide/16 v1, 0x1

    .line 52
    .line 53
    or-long/2addr p1, v1

    .line 54
    iput-wide p1, p0, Lq8/S4;->l0:J

    .line 55
    .line 56
    monitor-exit p0

    .line 57
    return v0

    .line 58
    :catchall_2
    move-exception p1

    .line 59
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 60
    throw p1

    .line 61
    :cond_3
    :goto_0
    const/4 p0, 0x0

    .line 62
    return p0
.end method

.method public final j0(ILjava/lang/Object;)Z
    .locals 2

    .line 1
    const/16 v0, 0x129

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-ne v0, p1, :cond_0

    .line 5
    .line 6
    check-cast p2, Landroidx/lifecycle/H;

    .line 7
    .line 8
    invoke-virtual {p0, p2}, Lq8/S4;->p0(Landroidx/lifecycle/H;)V

    .line 9
    .line 10
    .line 11
    return v1

    .line 12
    :cond_0
    const/16 v0, 0x12a

    .line 13
    .line 14
    if-ne v0, p1, :cond_1

    .line 15
    .line 16
    check-cast p2, Landroidx/lifecycle/H;

    .line 17
    .line 18
    iput-object p2, p0, Lq8/Q4;->j0:Landroidx/lifecycle/H;

    .line 19
    .line 20
    return v1

    .line 21
    :cond_1
    const/16 v0, 0x1a2

    .line 22
    .line 23
    if-ne v0, p1, :cond_2

    .line 24
    .line 25
    check-cast p2, Landroidx/lifecycle/H;

    .line 26
    .line 27
    invoke-virtual {p0, p2}, Lq8/S4;->r0(Landroidx/lifecycle/H;)V

    .line 28
    .line 29
    .line 30
    return v1

    .line 31
    :cond_2
    const/16 v0, 0x33

    .line 32
    .line 33
    if-ne v0, p1, :cond_3

    .line 34
    .line 35
    check-cast p2, Landroid/content/res/ColorStateList;

    .line 36
    .line 37
    iput-object p2, p0, Lq8/Q4;->k0:Landroid/content/res/ColorStateList;

    .line 38
    .line 39
    return v1

    .line 40
    :cond_3
    const/4 p0, 0x0

    .line 41
    return p0
.end method

.method public final l()V
    .locals 12

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-wide v0, p0, Lq8/S4;->l0:J

    .line 3
    .line 4
    const-wide/16 v2, 0x0

    .line 5
    .line 6
    iput-wide v2, p0, Lq8/S4;->l0:J

    .line 7
    .line 8
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 9
    iget-object v4, p0, Lq8/Q4;->i0:Landroidx/lifecycle/H;

    .line 10
    .line 11
    iget-object v5, p0, Lq8/Q4;->h0:Landroidx/lifecycle/H;

    .line 12
    .line 13
    const-wide/16 v6, 0x11

    .line 14
    .line 15
    and-long/2addr v6, v0

    .line 16
    cmp-long v6, v6, v2

    .line 17
    .line 18
    const/4 v7, 0x0

    .line 19
    const/4 v8, 0x0

    .line 20
    if-eqz v6, :cond_1

    .line 21
    .line 22
    if-eqz v4, :cond_0

    .line 23
    .line 24
    invoke-virtual {v4}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object v4

    .line 28
    check-cast v4, Ljava/lang/Integer;

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_0
    move-object v4, v7

    .line 32
    :goto_0
    invoke-static {v4}, Landroidx/databinding/ViewDataBinding;->e0(Ljava/lang/Integer;)I

    .line 33
    .line 34
    .line 35
    move-result v4

    .line 36
    int-to-float v4, v4

    .line 37
    iget-object v9, p0, Lq8/Q4;->b0:Leightbitlab/com/blurview/BlurView;

    .line 38
    .line 39
    invoke-virtual {v9}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 40
    .line 41
    .line 42
    move-result-object v9

    .line 43
    const v10, 0x7f070407

    .line 44
    .line 45
    .line 46
    invoke-virtual {v9, v10}, Landroid/content/res/Resources;->getDimension(I)F

    .line 47
    .line 48
    .line 49
    move-result v9

    .line 50
    add-float/2addr v9, v4

    .line 51
    goto :goto_1

    .line 52
    :cond_1
    move v9, v8

    .line 53
    :goto_1
    const-wide/16 v10, 0x14

    .line 54
    .line 55
    and-long/2addr v10, v0

    .line 56
    cmp-long v4, v10, v2

    .line 57
    .line 58
    if-eqz v4, :cond_3

    .line 59
    .line 60
    if-eqz v5, :cond_2

    .line 61
    .line 62
    invoke-virtual {v5}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 63
    .line 64
    .line 65
    move-result-object v5

    .line 66
    move-object v7, v5

    .line 67
    check-cast v7, Ljava/lang/Integer;

    .line 68
    .line 69
    :cond_2
    invoke-static {v7}, Landroidx/databinding/ViewDataBinding;->e0(Ljava/lang/Integer;)I

    .line 70
    .line 71
    .line 72
    move-result v5

    .line 73
    goto :goto_2

    .line 74
    :cond_3
    const/4 v5, 0x0

    .line 75
    :goto_2
    const-wide/16 v10, 0x10

    .line 76
    .line 77
    and-long/2addr v0, v10

    .line 78
    cmp-long v0, v0, v2

    .line 79
    .line 80
    if-eqz v0, :cond_4

    .line 81
    .line 82
    sget v0, Landroidx/databinding/ViewDataBinding;->L:I

    .line 83
    .line 84
    const/16 v1, 0x15

    .line 85
    .line 86
    if-lt v0, v1, :cond_4

    .line 87
    .line 88
    iget-object v0, p0, Lq8/Q4;->b0:Leightbitlab/com/blurview/BlurView;

    .line 89
    .line 90
    const/4 v1, 0x1

    .line 91
    invoke-virtual {v0, v1}, Landroid/view/View;->setClipToOutline(Z)V

    .line 92
    .line 93
    .line 94
    iget-object v0, p0, Lq8/Q4;->f0:Leightbitlab/com/blurview/BlurView;

    .line 95
    .line 96
    invoke-virtual {v0, v1}, Landroid/view/View;->setClipToOutline(Z)V

    .line 97
    .line 98
    .line 99
    :cond_4
    if-eqz v6, :cond_5

    .line 100
    .line 101
    iget-object v0, p0, Lq8/Q4;->b0:Leightbitlab/com/blurview/BlurView;

    .line 102
    .line 103
    invoke-static {v0, v8, v9}, Lq8/G0;->A(Landroid/view/View;FF)V

    .line 104
    .line 105
    .line 106
    :cond_5
    if-eqz v4, :cond_6

    .line 107
    .line 108
    iget-object p0, p0, Lq8/Q4;->g0:Landroidx/compose/ui/platform/ComposeView;

    .line 109
    .line 110
    int-to-float v0, v5

    .line 111
    invoke-static {p0, v0, v8}, Lq8/G0;->A(Landroid/view/View;FF)V

    .line 112
    .line 113
    .line 114
    :cond_6
    return-void

    .line 115
    :catchall_0
    move-exception v0

    .line 116
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 117
    throw v0
.end method

.method public final o0(Landroid/content/res/ColorStateList;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lq8/Q4;->k0:Landroid/content/res/ColorStateList;

    .line 2
    .line 3
    return-void
.end method

.method public final p0(Landroidx/lifecycle/H;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/lifecycle/H<",
            "Ljava/lang/Integer;",
            ">;)V"
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, v0, p1}, Landroidx/databinding/ViewDataBinding;->m0(ILandroidx/lifecycle/H;)V

    .line 3
    .line 4
    .line 5
    iput-object p1, p0, Lq8/Q4;->i0:Landroidx/lifecycle/H;

    .line 6
    .line 7
    monitor-enter p0

    .line 8
    :try_start_0
    iget-wide v0, p0, Lq8/S4;->l0:J

    .line 9
    .line 10
    const-wide/16 v2, 0x1

    .line 11
    .line 12
    or-long/2addr v0, v2

    .line 13
    iput-wide v0, p0, Lq8/S4;->l0:J

    .line 14
    .line 15
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 16
    const/16 p1, 0x129

    .line 17
    .line 18
    invoke-virtual {p0, p1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 22
    .line 23
    .line 24
    return-void

    .line 25
    :catchall_0
    move-exception p1

    .line 26
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 27
    throw p1
.end method

.method public final q0(Landroidx/lifecycle/H;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/lifecycle/H<",
            "Ljava/lang/Integer;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lq8/Q4;->j0:Landroidx/lifecycle/H;

    .line 2
    .line 3
    return-void
.end method

.method public final r0(Landroidx/lifecycle/H;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/lifecycle/H<",
            "Ljava/lang/Integer;",
            ">;)V"
        }
    .end annotation

    .line 1
    const/4 v0, 0x2

    .line 2
    invoke-virtual {p0, v0, p1}, Landroidx/databinding/ViewDataBinding;->m0(ILandroidx/lifecycle/H;)V

    .line 3
    .line 4
    .line 5
    iput-object p1, p0, Lq8/Q4;->h0:Landroidx/lifecycle/H;

    .line 6
    .line 7
    monitor-enter p0

    .line 8
    :try_start_0
    iget-wide v0, p0, Lq8/S4;->l0:J

    .line 9
    .line 10
    const-wide/16 v2, 0x4

    .line 11
    .line 12
    or-long/2addr v0, v2

    .line 13
    iput-wide v0, p0, Lq8/S4;->l0:J

    .line 14
    .line 15
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 16
    const/16 p1, 0x1a2

    .line 17
    .line 18
    invoke-virtual {p0, p1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 22
    .line 23
    .line 24
    return-void

    .line 25
    :catchall_0
    move-exception p1

    .line 26
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 27
    throw p1
.end method

.method public final v()Z
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-wide v0, p0, Lq8/S4;->l0:J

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
    const-wide/16 v0, 0x10

    .line 3
    .line 4
    :try_start_0
    iput-wide v0, p0, Lq8/S4;->l0:J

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
