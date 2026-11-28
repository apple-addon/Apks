.class public final Lq8/ub;
.super Lq8/tb;
.source "MusicApp"


# static fields
.field public static final o0:Landroidx/databinding/ViewDataBinding$f;

.field public static final p0:Landroid/util/SparseIntArray;


# instance fields
.field public final m0:Lq8/Vf;

.field public n0:J


# direct methods
.method static constructor <clinit>()V
    .locals 7

    .line 1
    new-instance v0, Landroidx/databinding/ViewDataBinding$f;

    .line 2
    .line 3
    const/16 v1, 0xd

    .line 4
    .line 5
    invoke-direct {v0, v1}, Landroidx/databinding/ViewDataBinding$f;-><init>(I)V

    .line 6
    .line 7
    .line 8
    sput-object v0, Lq8/ub;->o0:Landroidx/databinding/ViewDataBinding$f;

    .line 9
    .line 10
    const-string v1, "collection_search_layout"

    .line 11
    .line 12
    filled-new-array {v1}, [Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v2

    .line 16
    const/16 v3, 0x8

    .line 17
    .line 18
    filled-new-array {v3}, [I

    .line 19
    .line 20
    .line 21
    move-result-object v3

    .line 22
    const v4, 0x7f0d0174

    .line 23
    .line 24
    .line 25
    filled-new-array {v4}, [I

    .line 26
    .line 27
    .line 28
    move-result-object v5

    .line 29
    const/4 v6, 0x0

    .line 30
    invoke-virtual {v0, v6, v2, v3, v5}, Landroidx/databinding/ViewDataBinding$f;->a(I[Ljava/lang/String;[I[I)V

    .line 31
    .line 32
    .line 33
    const-string v2, "view_loader_include"

    .line 34
    .line 35
    filled-new-array {v2}, [Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v2

    .line 39
    const/4 v3, 0x7

    .line 40
    filled-new-array {v3}, [I

    .line 41
    .line 42
    .line 43
    move-result-object v3

    .line 44
    const v5, 0x7f0d07a8

    .line 45
    .line 46
    .line 47
    filled-new-array {v5}, [I

    .line 48
    .line 49
    .line 50
    move-result-object v5

    .line 51
    const/4 v6, 0x1

    .line 52
    invoke-virtual {v0, v6, v2, v3, v5}, Landroidx/databinding/ViewDataBinding$f;->a(I[Ljava/lang/String;[I[I)V

    .line 53
    .line 54
    .line 55
    filled-new-array {v1}, [Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object v1

    .line 59
    const/4 v2, 0x6

    .line 60
    filled-new-array {v2}, [I

    .line 61
    .line 62
    .line 63
    move-result-object v2

    .line 64
    filled-new-array {v4}, [I

    .line 65
    .line 66
    .line 67
    move-result-object v3

    .line 68
    const/4 v4, 0x3

    .line 69
    invoke-virtual {v0, v4, v1, v2, v3}, Landroidx/databinding/ViewDataBinding$f;->a(I[Ljava/lang/String;[I[I)V

    .line 70
    .line 71
    .line 72
    const-string v1, "bubble_tip_standard"

    .line 73
    .line 74
    filled-new-array {v1}, [Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object v1

    .line 78
    const/16 v2, 0x9

    .line 79
    .line 80
    filled-new-array {v2}, [I

    .line 81
    .line 82
    .line 83
    move-result-object v2

    .line 84
    const v3, 0x7f0d0152

    .line 85
    .line 86
    .line 87
    filled-new-array {v3}, [I

    .line 88
    .line 89
    .line 90
    move-result-object v3

    .line 91
    const/4 v4, 0x5

    .line 92
    invoke-virtual {v0, v4, v1, v2, v3}, Landroidx/databinding/ViewDataBinding$f;->a(I[Ljava/lang/String;[I[I)V

    .line 93
    .line 94
    .line 95
    new-instance v0, Landroid/util/SparseIntArray;

    .line 96
    .line 97
    invoke-direct {v0}, Landroid/util/SparseIntArray;-><init>()V

    .line 98
    .line 99
    .line 100
    sput-object v0, Lq8/ub;->p0:Landroid/util/SparseIntArray;

    .line 101
    .line 102
    const v1, 0x7f0a0156

    .line 103
    .line 104
    .line 105
    const/16 v2, 0xa

    .line 106
    .line 107
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 108
    .line 109
    .line 110
    const v1, 0x7f0a03d5

    .line 111
    .line 112
    .line 113
    const/16 v2, 0xb

    .line 114
    .line 115
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 116
    .line 117
    .line 118
    const v1, 0x7f0a03f4

    .line 119
    .line 120
    .line 121
    const/16 v2, 0xc

    .line 122
    .line 123
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 124
    .line 125
    .line 126
    return-void
.end method

.method public constructor <init>(Landroidx/databinding/f;Landroid/view/View;)V
    .locals 16

    .line 1
    move-object/from16 v2, p2

    .line 2
    .line 3
    sget-object v0, Lq8/ub;->o0:Landroidx/databinding/ViewDataBinding$f;

    .line 4
    .line 5
    sget-object v1, Lq8/ub;->p0:Landroid/util/SparseIntArray;

    .line 6
    .line 7
    const/16 v3, 0xd

    .line 8
    .line 9
    move-object/from16 v4, p1

    .line 10
    .line 11
    invoke-static {v4, v2, v3, v0, v1}, Landroidx/databinding/ViewDataBinding;->C(Landroidx/databinding/f;Landroid/view/View;ILandroidx/databinding/ViewDataBinding$f;Landroid/util/SparseIntArray;)[Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v15

    .line 15
    const/16 v0, 0xa

    .line 16
    .line 17
    aget-object v0, v15, v0

    .line 18
    .line 19
    move-object v3, v0

    .line 20
    check-cast v3, Leightbitlab/com/blurview/BlurTarget;

    .line 21
    .line 22
    const/4 v0, 0x5

    .line 23
    aget-object v0, v15, v0

    .line 24
    .line 25
    check-cast v0, Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 26
    .line 27
    const/16 v1, 0x9

    .line 28
    .line 29
    aget-object v1, v15, v1

    .line 30
    .line 31
    move-object v5, v1

    .line 32
    check-cast v5, Lq8/T0;

    .line 33
    .line 34
    const/4 v1, 0x3

    .line 35
    aget-object v1, v15, v1

    .line 36
    .line 37
    move-object v6, v1

    .line 38
    check-cast v6, Lcom/google/android/material/appbar/CollapsingToolbarLayout;

    .line 39
    .line 40
    const/4 v1, 0x2

    .line 41
    aget-object v1, v15, v1

    .line 42
    .line 43
    move-object v7, v1

    .line 44
    check-cast v7, Lcom/google/android/material/appbar/AppBarLayout;

    .line 45
    .line 46
    const/16 v1, 0xb

    .line 47
    .line 48
    aget-object v1, v15, v1

    .line 49
    .line 50
    move-object v8, v1

    .line 51
    check-cast v8, Lcom/apple/android/music/library/FastScroller;

    .line 52
    .line 53
    const/16 v1, 0xc

    .line 54
    .line 55
    aget-object v1, v15, v1

    .line 56
    .line 57
    move-object v9, v1

    .line 58
    check-cast v9, Landroidx/compose/ui/platform/ComposeView;

    .line 59
    .line 60
    const/4 v1, 0x6

    .line 61
    aget-object v1, v15, v1

    .line 62
    .line 63
    move-object v10, v1

    .line 64
    check-cast v10, Lq8/R1;

    .line 65
    .line 66
    const/4 v1, 0x1

    .line 67
    aget-object v1, v15, v1

    .line 68
    .line 69
    move-object v11, v1

    .line 70
    check-cast v11, Landroidx/coordinatorlayout/widget/CoordinatorLayout;

    .line 71
    .line 72
    const/4 v1, 0x0

    .line 73
    aget-object v1, v15, v1

    .line 74
    .line 75
    move-object v12, v1

    .line 76
    check-cast v12, Landroid/widget/FrameLayout;

    .line 77
    .line 78
    const/4 v1, 0x4

    .line 79
    aget-object v1, v15, v1

    .line 80
    .line 81
    move-object v13, v1

    .line 82
    check-cast v13, Lcom/apple/android/music/common/recyclerview/ExclusiveViewPoolEpoxyRecyclerView;

    .line 83
    .line 84
    const/16 v1, 0x8

    .line 85
    .line 86
    aget-object v1, v15, v1

    .line 87
    .line 88
    move-object v14, v1

    .line 89
    check-cast v14, Lq8/R1;

    .line 90
    .line 91
    move-object v1, v4

    .line 92
    move-object v4, v0

    .line 93
    move-object/from16 v0, p0

    .line 94
    .line 95
    invoke-direct/range {v0 .. v14}, Lq8/tb;-><init>(Landroidx/databinding/f;Landroid/view/View;Leightbitlab/com/blurview/BlurTarget;Landroidx/constraintlayout/widget/ConstraintLayout;Lq8/T0;Lcom/google/android/material/appbar/CollapsingToolbarLayout;Lcom/google/android/material/appbar/AppBarLayout;Lcom/apple/android/music/library/FastScroller;Landroidx/compose/ui/platform/ComposeView;Lq8/R1;Landroidx/coordinatorlayout/widget/CoordinatorLayout;Landroid/widget/FrameLayout;Lcom/apple/android/music/common/recyclerview/ExclusiveViewPoolEpoxyRecyclerView;Lq8/R1;)V

    .line 96
    .line 97
    .line 98
    const-wide/16 v3, -0x1

    .line 99
    .line 100
    iput-wide v3, v0, Lq8/ub;->n0:J

    .line 101
    .line 102
    iget-object v1, v0, Lq8/tb;->Y:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 103
    .line 104
    const/4 v3, 0x0

    .line 105
    invoke-virtual {v1, v3}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 106
    .line 107
    .line 108
    iget-object v1, v0, Lq8/tb;->Z:Lq8/T0;

    .line 109
    .line 110
    if-eqz v1, :cond_0

    .line 111
    .line 112
    iput-object v0, v1, Landroidx/databinding/ViewDataBinding;->l:Landroidx/databinding/ViewDataBinding;

    .line 113
    .line 114
    :cond_0
    iget-object v1, v0, Lq8/tb;->a0:Lcom/google/android/material/appbar/CollapsingToolbarLayout;

    .line 115
    .line 116
    invoke-virtual {v1, v3}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 117
    .line 118
    .line 119
    iget-object v1, v0, Lq8/tb;->b0:Lcom/google/android/material/appbar/AppBarLayout;

    .line 120
    .line 121
    invoke-virtual {v1, v3}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 122
    .line 123
    .line 124
    const/4 v1, 0x7

    .line 125
    aget-object v1, v15, v1

    .line 126
    .line 127
    check-cast v1, Lq8/Vf;

    .line 128
    .line 129
    iput-object v1, v0, Lq8/ub;->m0:Lq8/Vf;

    .line 130
    .line 131
    if-eqz v1, :cond_1

    .line 132
    .line 133
    iput-object v0, v1, Landroidx/databinding/ViewDataBinding;->l:Landroidx/databinding/ViewDataBinding;

    .line 134
    .line 135
    :cond_1
    iget-object v1, v0, Lq8/tb;->e0:Lq8/R1;

    .line 136
    .line 137
    if-eqz v1, :cond_2

    .line 138
    .line 139
    iput-object v0, v1, Landroidx/databinding/ViewDataBinding;->l:Landroidx/databinding/ViewDataBinding;

    .line 140
    .line 141
    :cond_2
    iget-object v1, v0, Lq8/tb;->f0:Landroidx/coordinatorlayout/widget/CoordinatorLayout;

    .line 142
    .line 143
    invoke-virtual {v1, v3}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 144
    .line 145
    .line 146
    iget-object v1, v0, Lq8/tb;->g0:Landroid/widget/FrameLayout;

    .line 147
    .line 148
    invoke-virtual {v1, v3}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 149
    .line 150
    .line 151
    iget-object v1, v0, Lq8/tb;->h0:Lcom/apple/android/music/common/recyclerview/ExclusiveViewPoolEpoxyRecyclerView;

    .line 152
    .line 153
    invoke-virtual {v1, v3}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 154
    .line 155
    .line 156
    iget-object v1, v0, Lq8/tb;->i0:Lq8/R1;

    .line 157
    .line 158
    if-eqz v1, :cond_3

    .line 159
    .line 160
    iput-object v0, v1, Landroidx/databinding/ViewDataBinding;->l:Landroidx/databinding/ViewDataBinding;

    .line 161
    .line 162
    :cond_3
    const v1, 0x7f0a02dc

    .line 163
    .line 164
    .line 165
    invoke-virtual {v2, v1, v0}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 166
    .line 167
    .line 168
    invoke-virtual {v0}, Lq8/ub;->x()V

    .line 169
    .line 170
    .line 171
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
    check-cast p3, Landroidx/lifecycle/H;

    .line 14
    .line 15
    if-nez p2, :cond_4

    .line 16
    .line 17
    monitor-enter p0

    .line 18
    :try_start_0
    iget-wide p1, p0, Lq8/ub;->n0:J

    .line 19
    .line 20
    const-wide/16 v1, 0x8

    .line 21
    .line 22
    or-long/2addr p1, v1

    .line 23
    iput-wide p1, p0, Lq8/ub;->n0:J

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
    check-cast p3, Lq8/R1;

    .line 31
    .line 32
    if-nez p2, :cond_4

    .line 33
    .line 34
    monitor-enter p0

    .line 35
    :try_start_1
    iget-wide p1, p0, Lq8/ub;->n0:J

    .line 36
    .line 37
    const-wide/16 v1, 0x4

    .line 38
    .line 39
    or-long/2addr p1, v1

    .line 40
    iput-wide p1, p0, Lq8/ub;->n0:J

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
    check-cast p3, Lq8/R1;

    .line 48
    .line 49
    if-nez p2, :cond_4

    .line 50
    .line 51
    monitor-enter p0

    .line 52
    :try_start_2
    iget-wide p1, p0, Lq8/ub;->n0:J

    .line 53
    .line 54
    const-wide/16 v1, 0x2

    .line 55
    .line 56
    or-long/2addr p1, v1

    .line 57
    iput-wide p1, p0, Lq8/ub;->n0:J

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
    check-cast p3, Lq8/T0;

    .line 65
    .line 66
    if-nez p2, :cond_4

    .line 67
    .line 68
    monitor-enter p0

    .line 69
    :try_start_3
    iget-wide p1, p0, Lq8/ub;->n0:J

    .line 70
    .line 71
    const-wide/16 v1, 0x1

    .line 72
    .line 73
    or-long/2addr p1, v1

    .line 74
    iput-wide p1, p0, Lq8/ub;->n0:J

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
    iget-object v0, p0, Lq8/tb;->e0:Lq8/R1;

    .line 5
    .line 6
    invoke-virtual {v0, p1}, Landroidx/databinding/ViewDataBinding;->g0(Landroidx/lifecycle/C;)V

    .line 7
    .line 8
    .line 9
    iget-object v0, p0, Lq8/ub;->m0:Lq8/Vf;

    .line 10
    .line 11
    invoke-virtual {v0, p1}, Landroidx/databinding/ViewDataBinding;->g0(Landroidx/lifecycle/C;)V

    .line 12
    .line 13
    .line 14
    iget-object v0, p0, Lq8/tb;->i0:Lq8/R1;

    .line 15
    .line 16
    invoke-virtual {v0, p1}, Landroidx/databinding/ViewDataBinding;->g0(Landroidx/lifecycle/C;)V

    .line 17
    .line 18
    .line 19
    iget-object p0, p0, Lq8/tb;->Z:Lq8/T0;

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
    const/16 v0, 0x16b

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
    invoke-virtual {p0, p1}, Lq8/ub;->p0(I)V

    .line 13
    .line 14
    .line 15
    return v1

    .line 16
    :cond_0
    const/16 v0, 0xe7

    .line 17
    .line 18
    if-ne v0, p1, :cond_1

    .line 19
    .line 20
    check-cast p2, Ljava/lang/Boolean;

    .line 21
    .line 22
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 23
    .line 24
    .line 25
    move-result p1

    .line 26
    invoke-virtual {p0, p1}, Lq8/ub;->o0(Z)V

    .line 27
    .line 28
    .line 29
    return v1

    .line 30
    :cond_1
    const/16 v0, 0x1c3

    .line 31
    .line 32
    if-ne v0, p1, :cond_2

    .line 33
    .line 34
    check-cast p2, Ljava/lang/Boolean;

    .line 35
    .line 36
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 37
    .line 38
    .line 39
    return v1

    .line 40
    :cond_2
    const/16 v0, 0x1a2

    .line 41
    .line 42
    if-ne v0, p1, :cond_3

    .line 43
    .line 44
    check-cast p2, Landroidx/lifecycle/H;

    .line 45
    .line 46
    invoke-virtual {p0, p2}, Lq8/ub;->q0(Landroidx/lifecycle/H;)V

    .line 47
    .line 48
    .line 49
    return v1

    .line 50
    :cond_3
    const/4 p0, 0x0

    .line 51
    return p0
.end method

.method public final l()V
    .locals 18

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v2, v1, Lq8/ub;->n0:J

    .line 5
    .line 6
    const-wide/16 v4, 0x0

    .line 7
    .line 8
    iput-wide v4, v1, Lq8/ub;->n0:J

    .line 9
    .line 10
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    iget v0, v1, Lq8/tb;->k0:I

    .line 12
    .line 13
    iget-boolean v6, v1, Lq8/tb;->l0:Z

    .line 14
    .line 15
    iget-object v7, v1, Lq8/tb;->j0:Landroidx/lifecycle/H;

    .line 16
    .line 17
    const-wide/16 v8, 0x90

    .line 18
    .line 19
    and-long v10, v2, v8

    .line 20
    .line 21
    cmp-long v10, v10, v4

    .line 22
    .line 23
    const/4 v11, 0x0

    .line 24
    if-eqz v10, :cond_0

    .line 25
    .line 26
    neg-int v10, v0

    .line 27
    goto :goto_0

    .line 28
    :cond_0
    move v10, v11

    .line 29
    :goto_0
    const-wide/16 v12, 0xa0

    .line 30
    .line 31
    and-long v14, v2, v12

    .line 32
    .line 33
    cmp-long v14, v14, v4

    .line 34
    .line 35
    if-eqz v14, :cond_4

    .line 36
    .line 37
    if-eqz v14, :cond_2

    .line 38
    .line 39
    if-eqz v6, :cond_1

    .line 40
    .line 41
    const-wide/16 v14, 0x200

    .line 42
    .line 43
    :goto_1
    or-long/2addr v2, v14

    .line 44
    goto :goto_2

    .line 45
    :cond_1
    const-wide/16 v14, 0x100

    .line 46
    .line 47
    goto :goto_1

    .line 48
    :cond_2
    :goto_2
    if-eqz v6, :cond_3

    .line 49
    .line 50
    goto :goto_3

    .line 51
    :cond_3
    const/4 v6, 0x2

    .line 52
    goto :goto_4

    .line 53
    :cond_4
    :goto_3
    move v6, v11

    .line 54
    :goto_4
    const-wide/16 v14, 0x88

    .line 55
    .line 56
    and-long/2addr v14, v2

    .line 57
    cmp-long v14, v14, v4

    .line 58
    .line 59
    if-eqz v14, :cond_6

    .line 60
    .line 61
    if-eqz v7, :cond_5

    .line 62
    .line 63
    invoke-virtual {v7}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 64
    .line 65
    .line 66
    move-result-object v7

    .line 67
    check-cast v7, Ljava/lang/Integer;

    .line 68
    .line 69
    goto :goto_5

    .line 70
    :cond_5
    const/4 v7, 0x0

    .line 71
    :goto_5
    invoke-static {v7}, Landroidx/databinding/ViewDataBinding;->e0(Ljava/lang/Integer;)I

    .line 72
    .line 73
    .line 74
    move-result v7

    .line 75
    iget-object v11, v1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 76
    .line 77
    invoke-virtual {v11}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 78
    .line 79
    .line 80
    move-result-object v11

    .line 81
    invoke-static {v11}, Lcom/apple/android/music/utils/f1;->d(Landroid/content/Context;)I

    .line 82
    .line 83
    .line 84
    move-result v11

    .line 85
    add-int/2addr v11, v7

    .line 86
    :cond_6
    const-wide/16 v15, 0x80

    .line 87
    .line 88
    and-long/2addr v15, v2

    .line 89
    cmp-long v7, v15, v4

    .line 90
    .line 91
    if-eqz v7, :cond_7

    .line 92
    .line 93
    iget-object v7, v1, Lq8/tb;->Z:Lq8/T0;

    .line 94
    .line 95
    iget-object v15, v1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 96
    .line 97
    invoke-virtual {v15}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 98
    .line 99
    .line 100
    move-result-object v15

    .line 101
    move-wide/from16 v16, v4

    .line 102
    .line 103
    const v4, 0x7f07013a

    .line 104
    .line 105
    .line 106
    invoke-virtual {v15, v4}, Landroid/content/res/Resources;->getDimension(I)F

    .line 107
    .line 108
    .line 109
    move-result v4

    .line 110
    invoke-virtual {v7, v4}, Lq8/T0;->o0(F)V

    .line 111
    .line 112
    .line 113
    iget-object v4, v1, Lq8/tb;->Z:Lq8/T0;

    .line 114
    .line 115
    iget-object v5, v1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 116
    .line 117
    invoke-virtual {v5}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 118
    .line 119
    .line 120
    move-result-object v5

    .line 121
    const v7, 0x7f0705f8

    .line 122
    .line 123
    .line 124
    invoke-virtual {v5, v7}, Landroid/content/res/Resources;->getDimension(I)F

    .line 125
    .line 126
    .line 127
    move-result v5

    .line 128
    invoke-virtual {v4, v5}, Lq8/T0;->p0(F)V

    .line 129
    .line 130
    .line 131
    iget-object v4, v1, Lq8/tb;->Z:Lq8/T0;

    .line 132
    .line 133
    iget-object v5, v1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 134
    .line 135
    invoke-virtual {v5}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 136
    .line 137
    .line 138
    move-result-object v5

    .line 139
    const v7, 0x7f0803a0

    .line 140
    .line 141
    .line 142
    invoke-static {v5, v7}, LBj/a;->f(Landroid/content/Context;I)Landroid/graphics/drawable/Drawable;

    .line 143
    .line 144
    .line 145
    move-result-object v5

    .line 146
    invoke-virtual {v4, v5}, Lq8/T0;->q0(Landroid/graphics/drawable/Drawable;)V

    .line 147
    .line 148
    .line 149
    iget-object v4, v1, Lq8/tb;->Z:Lq8/T0;

    .line 150
    .line 151
    iget-object v5, v1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 152
    .line 153
    const v7, 0x7f06010f

    .line 154
    .line 155
    .line 156
    invoke-static {v5, v7}, Landroidx/databinding/ViewDataBinding;->p(Landroid/view/View;I)I

    .line 157
    .line 158
    .line 159
    move-result v5

    .line 160
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 161
    .line 162
    .line 163
    move-result-object v5

    .line 164
    invoke-virtual {v4, v5}, Lq8/T0;->r0(Ljava/lang/Integer;)V

    .line 165
    .line 166
    .line 167
    iget-object v4, v1, Lq8/tb;->Z:Lq8/T0;

    .line 168
    .line 169
    iget-object v5, v1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 170
    .line 171
    invoke-virtual {v5}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 172
    .line 173
    .line 174
    move-result-object v5

    .line 175
    const v7, 0x7f0705f9

    .line 176
    .line 177
    .line 178
    invoke-virtual {v5, v7}, Landroid/content/res/Resources;->getDimension(I)F

    .line 179
    .line 180
    .line 181
    move-result v5

    .line 182
    invoke-virtual {v4, v5}, Lq8/T0;->s0(F)V

    .line 183
    .line 184
    .line 185
    iget-object v4, v1, Lq8/tb;->Z:Lq8/T0;

    .line 186
    .line 187
    const/4 v5, 0x1

    .line 188
    invoke-virtual {v4, v5}, Lq8/T0;->t0(Z)V

    .line 189
    .line 190
    .line 191
    iget-object v4, v1, Lq8/tb;->Z:Lq8/T0;

    .line 192
    .line 193
    const/high16 v7, -0x40800000    # -1.0f

    .line 194
    .line 195
    invoke-virtual {v4, v7}, Lq8/T0;->u0(F)V

    .line 196
    .line 197
    .line 198
    iget-object v4, v1, Lq8/tb;->Z:Lq8/T0;

    .line 199
    .line 200
    iget-object v7, v1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 201
    .line 202
    invoke-virtual {v7}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 203
    .line 204
    .line 205
    move-result-object v7

    .line 206
    const v15, 0x7f0705e8

    .line 207
    .line 208
    .line 209
    invoke-virtual {v7, v15}, Landroid/content/res/Resources;->getDimension(I)F

    .line 210
    .line 211
    .line 212
    move-result v7

    .line 213
    invoke-virtual {v4, v7}, Lq8/T0;->v0(F)V

    .line 214
    .line 215
    .line 216
    iget-object v4, v1, Lq8/tb;->Z:Lq8/T0;

    .line 217
    .line 218
    iget-object v7, v1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 219
    .line 220
    invoke-virtual {v7}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 221
    .line 222
    .line 223
    move-result-object v7

    .line 224
    const v15, 0x7f140b31

    .line 225
    .line 226
    .line 227
    invoke-virtual {v7, v15}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 228
    .line 229
    .line 230
    move-result-object v7

    .line 231
    invoke-virtual {v4, v7}, Lq8/T0;->w0(Ljava/lang/String;)V

    .line 232
    .line 233
    .line 234
    iget-object v4, v1, Lq8/tb;->Z:Lq8/T0;

    .line 235
    .line 236
    iget-object v7, v1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 237
    .line 238
    invoke-virtual {v7}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 239
    .line 240
    .line 241
    move-result-object v7

    .line 242
    const v15, 0x7f140b32

    .line 243
    .line 244
    .line 245
    invoke-virtual {v7, v15}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 246
    .line 247
    .line 248
    move-result-object v7

    .line 249
    invoke-virtual {v4, v7}, Lq8/T0;->setTitle(Ljava/lang/String;)V

    .line 250
    .line 251
    .line 252
    iget-object v4, v1, Lq8/tb;->Z:Lq8/T0;

    .line 253
    .line 254
    invoke-virtual {v4, v5}, Lq8/T0;->A0(Z)V

    .line 255
    .line 256
    .line 257
    iget-object v4, v1, Lq8/tb;->e0:Lq8/R1;

    .line 258
    .line 259
    iget-object v7, v1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 260
    .line 261
    invoke-virtual {v7}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 262
    .line 263
    .line 264
    move-result-object v7

    .line 265
    const v15, 0x7f1408ce

    .line 266
    .line 267
    .line 268
    invoke-virtual {v7, v15}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 269
    .line 270
    .line 271
    move-result-object v7

    .line 272
    invoke-virtual {v4, v7}, Lq8/R1;->q0(Ljava/lang/String;)V

    .line 273
    .line 274
    .line 275
    iget-object v4, v1, Lq8/tb;->i0:Lq8/R1;

    .line 276
    .line 277
    invoke-virtual {v4, v5}, Lq8/R1;->o0(Z)V

    .line 278
    .line 279
    .line 280
    iget-object v4, v1, Lq8/tb;->i0:Lq8/R1;

    .line 281
    .line 282
    iget-object v5, v1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 283
    .line 284
    invoke-virtual {v5}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 285
    .line 286
    .line 287
    move-result-object v5

    .line 288
    invoke-virtual {v5, v15}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 289
    .line 290
    .line 291
    move-result-object v5

    .line 292
    invoke-virtual {v4, v5}, Lq8/R1;->q0(Ljava/lang/String;)V

    .line 293
    .line 294
    .line 295
    goto :goto_6

    .line 296
    :cond_7
    move-wide/from16 v16, v4

    .line 297
    .line 298
    :goto_6
    and-long v4, v2, v8

    .line 299
    .line 300
    cmp-long v4, v4, v16

    .line 301
    .line 302
    if-eqz v4, :cond_8

    .line 303
    .line 304
    iget-object v4, v1, Lq8/tb;->b0:Lcom/google/android/material/appbar/AppBarLayout;

    .line 305
    .line 306
    int-to-float v0, v0

    .line 307
    invoke-static {v4, v0}, LI2/f;->f(Landroid/view/View;F)V

    .line 308
    .line 309
    .line 310
    iget-object v4, v1, Lq8/tb;->h0:Lcom/apple/android/music/common/recyclerview/ExclusiveViewPoolEpoxyRecyclerView;

    .line 311
    .line 312
    invoke-static {v4, v0}, LI2/f;->f(Landroid/view/View;F)V

    .line 313
    .line 314
    .line 315
    iget-object v0, v1, Lq8/tb;->h0:Lcom/apple/android/music/common/recyclerview/ExclusiveViewPoolEpoxyRecyclerView;

    .line 316
    .line 317
    int-to-float v4, v10

    .line 318
    const/4 v5, 0x0

    .line 319
    invoke-static {v0, v4, v5}, Lq8/G0;->A(Landroid/view/View;FF)V

    .line 320
    .line 321
    .line 322
    :cond_8
    and-long/2addr v2, v12

    .line 323
    cmp-long v0, v2, v16

    .line 324
    .line 325
    if-eqz v0, :cond_9

    .line 326
    .line 327
    sget v0, Landroidx/databinding/ViewDataBinding;->L:I

    .line 328
    .line 329
    const/16 v2, 0x9

    .line 330
    .line 331
    if-lt v0, v2, :cond_9

    .line 332
    .line 333
    iget-object v0, v1, Lq8/tb;->h0:Lcom/apple/android/music/common/recyclerview/ExclusiveViewPoolEpoxyRecyclerView;

    .line 334
    .line 335
    invoke-virtual {v0, v6}, Landroid/view/View;->setOverScrollMode(I)V

    .line 336
    .line 337
    .line 338
    :cond_9
    if-eqz v14, :cond_a

    .line 339
    .line 340
    iget-object v0, v1, Lq8/tb;->i0:Lq8/R1;

    .line 341
    .line 342
    invoke-virtual {v0, v11}, Lq8/R1;->p0(I)V

    .line 343
    .line 344
    .line 345
    :cond_a
    iget-object v0, v1, Lq8/tb;->e0:Lq8/R1;

    .line 346
    .line 347
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->m()V

    .line 348
    .line 349
    .line 350
    iget-object v0, v1, Lq8/ub;->m0:Lq8/Vf;

    .line 351
    .line 352
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->m()V

    .line 353
    .line 354
    .line 355
    iget-object v0, v1, Lq8/tb;->i0:Lq8/R1;

    .line 356
    .line 357
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->m()V

    .line 358
    .line 359
    .line 360
    iget-object v0, v1, Lq8/tb;->Z:Lq8/T0;

    .line 361
    .line 362
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->m()V

    .line 363
    .line 364
    .line 365
    return-void

    .line 366
    :catchall_0
    move-exception v0

    .line 367
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 368
    throw v0
.end method

.method public final o0(Z)V
    .locals 4

    .line 1
    iput-boolean p1, p0, Lq8/tb;->l0:Z

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/ub;->n0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x20

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/ub;->n0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    const/16 p1, 0xe7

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

.method public final p0(I)V
    .locals 4

    .line 1
    iput p1, p0, Lq8/tb;->k0:I

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/ub;->n0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x10

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/ub;->n0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    const/16 p1, 0x16b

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

.method public final q0(Landroidx/lifecycle/H;)V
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
    const/4 v0, 0x3

    .line 2
    invoke-virtual {p0, v0, p1}, Landroidx/databinding/ViewDataBinding;->m0(ILandroidx/lifecycle/H;)V

    .line 3
    .line 4
    .line 5
    iput-object p1, p0, Lq8/tb;->j0:Landroidx/lifecycle/H;

    .line 6
    .line 7
    monitor-enter p0

    .line 8
    :try_start_0
    iget-wide v0, p0, Lq8/ub;->n0:J

    .line 9
    .line 10
    const-wide/16 v2, 0x8

    .line 11
    .line 12
    or-long/2addr v0, v2

    .line 13
    iput-wide v0, p0, Lq8/ub;->n0:J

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
    iget-wide v0, p0, Lq8/ub;->n0:J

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
    iget-object v0, p0, Lq8/tb;->e0:Lq8/R1;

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
    iget-object v0, p0, Lq8/ub;->m0:Lq8/Vf;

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
    iget-object v0, p0, Lq8/tb;->i0:Lq8/R1;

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
    iget-object p0, p0, Lq8/tb;->Z:Lq8/T0;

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
    const-wide/16 v0, 0x80

    .line 3
    .line 4
    :try_start_0
    iput-wide v0, p0, Lq8/ub;->n0:J

    .line 5
    .line 6
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 7
    iget-object v0, p0, Lq8/tb;->e0:Lq8/R1;

    .line 8
    .line 9
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->x()V

    .line 10
    .line 11
    .line 12
    iget-object v0, p0, Lq8/ub;->m0:Lq8/Vf;

    .line 13
    .line 14
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->x()V

    .line 15
    .line 16
    .line 17
    iget-object v0, p0, Lq8/tb;->i0:Lq8/R1;

    .line 18
    .line 19
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->x()V

    .line 20
    .line 21
    .line 22
    iget-object v0, p0, Lq8/tb;->Z:Lq8/T0;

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
