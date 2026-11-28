.class public final Lq8/C4;
.super Lq8/B4;
.source "MusicApp"


# static fields
.field public static final k0:Landroidx/databinding/ViewDataBinding$f;

.field public static final l0:Landroid/util/SparseIntArray;


# instance fields
.field public final i0:Lq8/Vf;

.field public j0:J


# direct methods
.method static constructor <clinit>()V
    .locals 7

    .line 1
    new-instance v0, Landroidx/databinding/ViewDataBinding$f;

    .line 2
    .line 3
    const/16 v1, 0xa

    .line 4
    .line 5
    invoke-direct {v0, v1}, Landroidx/databinding/ViewDataBinding$f;-><init>(I)V

    .line 6
    .line 7
    .line 8
    sput-object v0, Lq8/C4;->k0:Landroidx/databinding/ViewDataBinding$f;

    .line 9
    .line 10
    const-string v1, "view_loader_include"

    .line 11
    .line 12
    const-string v2, "search_offline_layout"

    .line 13
    .line 14
    const-string v3, "listen_now_page_header_c2_profile"

    .line 15
    .line 16
    const-string v4, "search_layout"

    .line 17
    .line 18
    filled-new-array {v3, v4, v1, v2}, [Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    const/4 v2, 0x5

    .line 23
    const/4 v3, 0x6

    .line 24
    const/4 v4, 0x3

    .line 25
    const/4 v5, 0x4

    .line 26
    filled-new-array {v4, v5, v2, v3}, [I

    .line 27
    .line 28
    .line 29
    move-result-object v2

    .line 30
    const v3, 0x7f0d07a8

    .line 31
    .line 32
    .line 33
    const v4, 0x7f0d071b

    .line 34
    .line 35
    .line 36
    const v5, 0x7f0d0409

    .line 37
    .line 38
    .line 39
    const v6, 0x7f0d0716

    .line 40
    .line 41
    .line 42
    filled-new-array {v5, v6, v3, v4}, [I

    .line 43
    .line 44
    .line 45
    move-result-object v3

    .line 46
    const/4 v4, 0x0

    .line 47
    invoke-virtual {v0, v4, v1, v2, v3}, Landroidx/databinding/ViewDataBinding$f;->a(I[Ljava/lang/String;[I[I)V

    .line 48
    .line 49
    .line 50
    new-instance v0, Landroid/util/SparseIntArray;

    .line 51
    .line 52
    invoke-direct {v0}, Landroid/util/SparseIntArray;-><init>()V

    .line 53
    .line 54
    .line 55
    sput-object v0, Lq8/C4;->l0:Landroid/util/SparseIntArray;

    .line 56
    .line 57
    const v1, 0x7f0a0156

    .line 58
    .line 59
    .line 60
    const/4 v2, 0x7

    .line 61
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 62
    .line 63
    .line 64
    const v1, 0x7f0a06b6

    .line 65
    .line 66
    .line 67
    const/16 v2, 0x8

    .line 68
    .line 69
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 70
    .line 71
    .line 72
    const v1, 0x7f0a03f4

    .line 73
    .line 74
    .line 75
    const/16 v2, 0x9

    .line 76
    .line 77
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 78
    .line 79
    .line 80
    return-void
.end method

.method public constructor <init>(Landroidx/databinding/f;Landroid/view/View;)V
    .locals 13

    .line 1
    sget-object v0, Lq8/C4;->k0:Landroidx/databinding/ViewDataBinding$f;

    .line 2
    .line 3
    sget-object v1, Lq8/C4;->l0:Landroid/util/SparseIntArray;

    .line 4
    .line 5
    const/16 v3, 0xa

    .line 6
    .line 7
    invoke-static {p1, p2, v3, v0, v1}, Landroidx/databinding/ViewDataBinding;->C(Landroidx/databinding/f;Landroid/view/View;ILandroidx/databinding/ViewDataBinding$f;Landroid/util/SparseIntArray;)[Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v12

    .line 11
    const/4 v0, 0x7

    .line 12
    aget-object v0, v12, v0

    .line 13
    .line 14
    move-object v3, v0

    .line 15
    check-cast v3, Leightbitlab/com/blurview/BlurTarget;

    .line 16
    .line 17
    const/16 v0, 0x9

    .line 18
    .line 19
    aget-object v0, v12, v0

    .line 20
    .line 21
    check-cast v0, Landroidx/compose/ui/platform/ComposeView;

    .line 22
    .line 23
    const/4 v1, 0x4

    .line 24
    aget-object v1, v12, v1

    .line 25
    .line 26
    move-object v5, v1

    .line 27
    check-cast v5, Lq8/lc;

    .line 28
    .line 29
    const/4 v1, 0x2

    .line 30
    aget-object v1, v12, v1

    .line 31
    .line 32
    move-object v6, v1

    .line 33
    check-cast v6, Leightbitlab/com/blurview/BlurView;

    .line 34
    .line 35
    const/16 v1, 0x8

    .line 36
    .line 37
    aget-object v1, v12, v1

    .line 38
    .line 39
    move-object v7, v1

    .line 40
    check-cast v7, Lcom/apple/android/music/common/recyclerview/ExclusiveViewPoolEpoxyRecyclerView;

    .line 41
    .line 42
    const/4 v1, 0x0

    .line 43
    aget-object v1, v12, v1

    .line 44
    .line 45
    move-object v8, v1

    .line 46
    check-cast v8, Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 47
    .line 48
    const/4 v1, 0x6

    .line 49
    aget-object v1, v12, v1

    .line 50
    .line 51
    move-object v9, v1

    .line 52
    check-cast v9, Lq8/qc;

    .line 53
    .line 54
    const/4 v1, 0x1

    .line 55
    aget-object v1, v12, v1

    .line 56
    .line 57
    move-object v10, v1

    .line 58
    check-cast v10, Landroid/widget/Space;

    .line 59
    .line 60
    const/4 v1, 0x3

    .line 61
    aget-object v1, v12, v1

    .line 62
    .line 63
    move-object v11, v1

    .line 64
    check-cast v11, Lq8/S8;

    .line 65
    .line 66
    move-object v1, p1

    .line 67
    move-object v2, p2

    .line 68
    move-object v4, v0

    .line 69
    move-object v0, p0

    .line 70
    invoke-direct/range {v0 .. v11}, Lq8/B4;-><init>(Landroidx/databinding/f;Landroid/view/View;Leightbitlab/com/blurview/BlurTarget;Landroidx/compose/ui/platform/ComposeView;Lq8/lc;Leightbitlab/com/blurview/BlurView;Lcom/apple/android/music/common/recyclerview/ExclusiveViewPoolEpoxyRecyclerView;Landroidx/constraintlayout/widget/ConstraintLayout;Lq8/qc;Landroid/widget/Space;Lq8/S8;)V

    .line 71
    .line 72
    .line 73
    const-wide/16 v3, -0x1

    .line 74
    .line 75
    iput-wide v3, p0, Lq8/C4;->j0:J

    .line 76
    .line 77
    iget-object v1, p0, Lq8/B4;->Z:Lq8/lc;

    .line 78
    .line 79
    if-eqz v1, :cond_0

    .line 80
    .line 81
    iput-object p0, v1, Landroidx/databinding/ViewDataBinding;->l:Landroidx/databinding/ViewDataBinding;

    .line 82
    .line 83
    :cond_0
    iget-object v1, p0, Lq8/B4;->a0:Leightbitlab/com/blurview/BlurView;

    .line 84
    .line 85
    const/4 v3, 0x0

    .line 86
    invoke-virtual {v1, v3}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 87
    .line 88
    .line 89
    iget-object v1, p0, Lq8/B4;->c0:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 90
    .line 91
    invoke-virtual {v1, v3}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 92
    .line 93
    .line 94
    const/4 v1, 0x5

    .line 95
    aget-object v1, v12, v1

    .line 96
    .line 97
    check-cast v1, Lq8/Vf;

    .line 98
    .line 99
    iput-object v1, p0, Lq8/C4;->i0:Lq8/Vf;

    .line 100
    .line 101
    if-eqz v1, :cond_1

    .line 102
    .line 103
    iput-object p0, v1, Landroidx/databinding/ViewDataBinding;->l:Landroidx/databinding/ViewDataBinding;

    .line 104
    .line 105
    :cond_1
    iget-object v1, p0, Lq8/B4;->d0:Lq8/qc;

    .line 106
    .line 107
    if-eqz v1, :cond_2

    .line 108
    .line 109
    iput-object p0, v1, Landroidx/databinding/ViewDataBinding;->l:Landroidx/databinding/ViewDataBinding;

    .line 110
    .line 111
    :cond_2
    iget-object v1, p0, Lq8/B4;->e0:Landroid/widget/Space;

    .line 112
    .line 113
    invoke-virtual {v1, v3}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 114
    .line 115
    .line 116
    iget-object v1, p0, Lq8/B4;->f0:Lq8/S8;

    .line 117
    .line 118
    if-eqz v1, :cond_3

    .line 119
    .line 120
    iput-object p0, v1, Landroidx/databinding/ViewDataBinding;->l:Landroidx/databinding/ViewDataBinding;

    .line 121
    .line 122
    :cond_3
    const v1, 0x7f0a02dc

    .line 123
    .line 124
    .line 125
    invoke-virtual {p2, v1, p0}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 126
    .line 127
    .line 128
    invoke-virtual {p0}, Lq8/C4;->x()V

    .line 129
    .line 130
    .line 131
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
    check-cast p3, Lq8/lc;

    .line 14
    .line 15
    if-nez p2, :cond_4

    .line 16
    .line 17
    monitor-enter p0

    .line 18
    :try_start_0
    iget-wide p1, p0, Lq8/C4;->j0:J

    .line 19
    .line 20
    const-wide/16 v1, 0x8

    .line 21
    .line 22
    or-long/2addr p1, v1

    .line 23
    iput-wide p1, p0, Lq8/C4;->j0:J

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
    check-cast p3, Lq8/S8;

    .line 31
    .line 32
    if-nez p2, :cond_4

    .line 33
    .line 34
    monitor-enter p0

    .line 35
    :try_start_1
    iget-wide p1, p0, Lq8/C4;->j0:J

    .line 36
    .line 37
    const-wide/16 v1, 0x4

    .line 38
    .line 39
    or-long/2addr p1, v1

    .line 40
    iput-wide p1, p0, Lq8/C4;->j0:J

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
    check-cast p3, Landroidx/lifecycle/H;

    .line 48
    .line 49
    if-nez p2, :cond_4

    .line 50
    .line 51
    monitor-enter p0

    .line 52
    :try_start_2
    iget-wide p1, p0, Lq8/C4;->j0:J

    .line 53
    .line 54
    const-wide/16 v1, 0x2

    .line 55
    .line 56
    or-long/2addr p1, v1

    .line 57
    iput-wide p1, p0, Lq8/C4;->j0:J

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
    check-cast p3, Lq8/qc;

    .line 65
    .line 66
    if-nez p2, :cond_4

    .line 67
    .line 68
    monitor-enter p0

    .line 69
    :try_start_3
    iget-wide p1, p0, Lq8/C4;->j0:J

    .line 70
    .line 71
    const-wide/16 v1, 0x1

    .line 72
    .line 73
    or-long/2addr p1, v1

    .line 74
    iput-wide p1, p0, Lq8/C4;->j0:J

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

.method public final g0(Landroidx/lifecycle/C;)V
    .locals 1

    .line 1
    invoke-super {p0, p1}, Landroidx/databinding/ViewDataBinding;->g0(Landroidx/lifecycle/C;)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lq8/B4;->f0:Lq8/S8;

    .line 5
    .line 6
    invoke-virtual {v0, p1}, Landroidx/databinding/ViewDataBinding;->g0(Landroidx/lifecycle/C;)V

    .line 7
    .line 8
    .line 9
    iget-object v0, p0, Lq8/B4;->Z:Lq8/lc;

    .line 10
    .line 11
    invoke-virtual {v0, p1}, Landroidx/databinding/ViewDataBinding;->g0(Landroidx/lifecycle/C;)V

    .line 12
    .line 13
    .line 14
    iget-object v0, p0, Lq8/C4;->i0:Lq8/Vf;

    .line 15
    .line 16
    invoke-virtual {v0, p1}, Landroidx/databinding/ViewDataBinding;->g0(Landroidx/lifecycle/C;)V

    .line 17
    .line 18
    .line 19
    iget-object p0, p0, Lq8/B4;->d0:Lq8/qc;

    .line 20
    .line 21
    invoke-virtual {p0, p1}, Landroidx/databinding/ViewDataBinding;->g0(Landroidx/lifecycle/C;)V

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method public final j0(ILjava/lang/Object;)Z
    .locals 2

    .line 1
    const/16 v0, 0xe2

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-ne v0, p1, :cond_0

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
    invoke-virtual {p0, p1}, Lq8/C4;->o0(Z)V

    .line 13
    .line 14
    .line 15
    return v1

    .line 16
    :cond_0
    const/16 v0, 0x1a2

    .line 17
    .line 18
    if-ne v0, p1, :cond_1

    .line 19
    .line 20
    check-cast p2, Landroidx/lifecycle/H;

    .line 21
    .line 22
    invoke-virtual {p0, p2}, Lq8/C4;->p0(Landroidx/lifecycle/H;)V

    .line 23
    .line 24
    .line 25
    return v1

    .line 26
    :cond_1
    const/4 p0, 0x0

    .line 27
    return p0
.end method

.method public final l()V
    .locals 12

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-wide v0, p0, Lq8/C4;->j0:J

    .line 3
    .line 4
    const-wide/16 v2, 0x0

    .line 5
    .line 6
    iput-wide v2, p0, Lq8/C4;->j0:J

    .line 7
    .line 8
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 9
    iget-boolean v4, p0, Lq8/B4;->h0:Z

    .line 10
    .line 11
    iget-object v5, p0, Lq8/B4;->g0:Landroidx/lifecycle/H;

    .line 12
    .line 13
    const-wide/16 v6, 0x30

    .line 14
    .line 15
    and-long v8, v0, v6

    .line 16
    .line 17
    cmp-long v8, v8, v2

    .line 18
    .line 19
    const/4 v9, 0x0

    .line 20
    if-eqz v8, :cond_2

    .line 21
    .line 22
    if-eqz v8, :cond_1

    .line 23
    .line 24
    if-eqz v4, :cond_0

    .line 25
    .line 26
    const-wide/16 v10, 0x80

    .line 27
    .line 28
    :goto_0
    or-long/2addr v0, v10

    .line 29
    goto :goto_1

    .line 30
    :cond_0
    const-wide/16 v10, 0x40

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_1
    :goto_1
    if-eqz v4, :cond_2

    .line 34
    .line 35
    const/16 v4, 0x8

    .line 36
    .line 37
    goto :goto_2

    .line 38
    :cond_2
    move v4, v9

    .line 39
    :goto_2
    const-wide/16 v10, 0x22

    .line 40
    .line 41
    and-long/2addr v10, v0

    .line 42
    cmp-long v8, v10, v2

    .line 43
    .line 44
    if-eqz v8, :cond_4

    .line 45
    .line 46
    if-eqz v5, :cond_3

    .line 47
    .line 48
    invoke-virtual {v5}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    move-result-object v5

    .line 52
    check-cast v5, Ljava/lang/Integer;

    .line 53
    .line 54
    goto :goto_3

    .line 55
    :cond_3
    const/4 v5, 0x0

    .line 56
    :goto_3
    invoke-static {v5}, Landroidx/databinding/ViewDataBinding;->e0(Ljava/lang/Integer;)I

    .line 57
    .line 58
    .line 59
    move-result v9

    .line 60
    :cond_4
    and-long v5, v0, v6

    .line 61
    .line 62
    cmp-long v5, v5, v2

    .line 63
    .line 64
    if-eqz v5, :cond_5

    .line 65
    .line 66
    iget-object v5, p0, Lq8/B4;->Z:Lq8/lc;

    .line 67
    .line 68
    iget-object v5, v5, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 69
    .line 70
    invoke-virtual {v5, v4}, Landroid/view/View;->setVisibility(I)V

    .line 71
    .line 72
    .line 73
    iget-object v5, p0, Lq8/B4;->a0:Leightbitlab/com/blurview/BlurView;

    .line 74
    .line 75
    invoke-virtual {v5, v4}, Landroid/view/View;->setVisibility(I)V

    .line 76
    .line 77
    .line 78
    :cond_5
    const-wide/16 v4, 0x20

    .line 79
    .line 80
    and-long/2addr v0, v4

    .line 81
    cmp-long v0, v0, v2

    .line 82
    .line 83
    const/4 v1, 0x0

    .line 84
    if-eqz v0, :cond_7

    .line 85
    .line 86
    sget v0, Landroidx/databinding/ViewDataBinding;->L:I

    .line 87
    .line 88
    const/16 v2, 0x15

    .line 89
    .line 90
    if-lt v0, v2, :cond_6

    .line 91
    .line 92
    iget-object v0, p0, Lq8/B4;->a0:Leightbitlab/com/blurview/BlurView;

    .line 93
    .line 94
    const/4 v2, 0x1

    .line 95
    invoke-virtual {v0, v2}, Landroid/view/View;->setClipToOutline(Z)V

    .line 96
    .line 97
    .line 98
    :cond_6
    iget-object v0, p0, Lq8/B4;->f0:Lq8/S8;

    .line 99
    .line 100
    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 101
    .line 102
    .line 103
    move-result-object v2

    .line 104
    invoke-virtual {v0, v2}, Lq8/S8;->o0(Ljava/lang/Float;)V

    .line 105
    .line 106
    .line 107
    :cond_7
    if-eqz v8, :cond_8

    .line 108
    .line 109
    iget-object v0, p0, Lq8/B4;->e0:Landroid/widget/Space;

    .line 110
    .line 111
    int-to-float v2, v9

    .line 112
    invoke-static {v0, v2, v1}, Lq8/G0;->A(Landroid/view/View;FF)V

    .line 113
    .line 114
    .line 115
    :cond_8
    iget-object v0, p0, Lq8/B4;->f0:Lq8/S8;

    .line 116
    .line 117
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->m()V

    .line 118
    .line 119
    .line 120
    iget-object v0, p0, Lq8/B4;->Z:Lq8/lc;

    .line 121
    .line 122
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->m()V

    .line 123
    .line 124
    .line 125
    iget-object v0, p0, Lq8/C4;->i0:Lq8/Vf;

    .line 126
    .line 127
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->m()V

    .line 128
    .line 129
    .line 130
    iget-object p0, p0, Lq8/B4;->d0:Lq8/qc;

    .line 131
    .line 132
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->m()V

    .line 133
    .line 134
    .line 135
    return-void

    .line 136
    :catchall_0
    move-exception v0

    .line 137
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 138
    throw v0
.end method

.method public final o0(Z)V
    .locals 4

    .line 1
    iput-boolean p1, p0, Lq8/B4;->h0:Z

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/C4;->j0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x10

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/C4;->j0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    const/16 p1, 0xe2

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
    const/4 v0, 0x1

    .line 2
    invoke-virtual {p0, v0, p1}, Landroidx/databinding/ViewDataBinding;->m0(ILandroidx/lifecycle/H;)V

    .line 3
    .line 4
    .line 5
    iput-object p1, p0, Lq8/B4;->g0:Landroidx/lifecycle/H;

    .line 6
    .line 7
    monitor-enter p0

    .line 8
    :try_start_0
    iget-wide v0, p0, Lq8/C4;->j0:J

    .line 9
    .line 10
    const-wide/16 v2, 0x2

    .line 11
    .line 12
    or-long/2addr v0, v2

    .line 13
    iput-wide v0, p0, Lq8/C4;->j0:J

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
    iget-wide v0, p0, Lq8/C4;->j0:J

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
    iget-object v0, p0, Lq8/B4;->f0:Lq8/S8;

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
    iget-object v0, p0, Lq8/B4;->Z:Lq8/lc;

    .line 26
    .line 27
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->v()Z

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    if-eqz v0, :cond_2

    .line 32
    .line 33
    return v1

    .line 34
    :cond_2
    iget-object v0, p0, Lq8/C4;->i0:Lq8/Vf;

    .line 35
    .line 36
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->v()Z

    .line 37
    .line 38
    .line 39
    move-result v0

    .line 40
    if-eqz v0, :cond_3

    .line 41
    .line 42
    return v1

    .line 43
    :cond_3
    iget-object p0, p0, Lq8/B4;->d0:Lq8/qc;

    .line 44
    .line 45
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->v()Z

    .line 46
    .line 47
    .line 48
    move-result p0

    .line 49
    if-eqz p0, :cond_4

    .line 50
    .line 51
    return v1

    .line 52
    :cond_4
    const/4 p0, 0x0

    .line 53
    return p0

    .line 54
    :goto_0
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 55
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
    iput-wide v0, p0, Lq8/C4;->j0:J

    .line 5
    .line 6
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 7
    iget-object v0, p0, Lq8/B4;->f0:Lq8/S8;

    .line 8
    .line 9
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->x()V

    .line 10
    .line 11
    .line 12
    iget-object v0, p0, Lq8/B4;->Z:Lq8/lc;

    .line 13
    .line 14
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->x()V

    .line 15
    .line 16
    .line 17
    iget-object v0, p0, Lq8/C4;->i0:Lq8/Vf;

    .line 18
    .line 19
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->x()V

    .line 20
    .line 21
    .line 22
    iget-object v0, p0, Lq8/B4;->d0:Lq8/qc;

    .line 23
    .line 24
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->x()V

    .line 25
    .line 26
    .line 27
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 28
    .line 29
    .line 30
    return-void

    .line 31
    :catchall_0
    move-exception v0

    .line 32
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 33
    throw v0
.end method
