.class public final Lq8/l5;
.super Lq8/k5;
.source "MusicApp"


# static fields
.field public static final n0:Landroidx/databinding/ViewDataBinding$f;

.field public static final o0:Landroid/util/SparseIntArray;


# instance fields
.field public final l0:Lq8/Vf;

.field public m0:J


# direct methods
.method static constructor <clinit>()V
    .locals 6

    .line 1
    new-instance v0, Landroidx/databinding/ViewDataBinding$f;

    .line 2
    .line 3
    const/16 v1, 0x9

    .line 4
    .line 5
    invoke-direct {v0, v1}, Landroidx/databinding/ViewDataBinding$f;-><init>(I)V

    .line 6
    .line 7
    .line 8
    sput-object v0, Lq8/l5;->n0:Landroidx/databinding/ViewDataBinding$f;

    .line 9
    .line 10
    const-string v1, "search_layout"

    .line 11
    .line 12
    filled-new-array {v1}, [Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    const/4 v2, 0x3

    .line 17
    filled-new-array {v2}, [I

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    const v3, 0x7f0d0716

    .line 22
    .line 23
    .line 24
    filled-new-array {v3}, [I

    .line 25
    .line 26
    .line 27
    move-result-object v3

    .line 28
    const/4 v4, 0x0

    .line 29
    invoke-virtual {v0, v4, v1, v2, v3}, Landroidx/databinding/ViewDataBinding$f;->a(I[Ljava/lang/String;[I[I)V

    .line 30
    .line 31
    .line 32
    const-string v1, "view_loader_include"

    .line 33
    .line 34
    const-string v2, "search_custom_no_content_available"

    .line 35
    .line 36
    const-string v3, "content_layout_search2_results"

    .line 37
    .line 38
    filled-new-array {v3, v1, v2}, [Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    const/4 v2, 0x6

    .line 43
    const/4 v3, 0x7

    .line 44
    const/4 v4, 0x5

    .line 45
    filled-new-array {v4, v2, v3}, [I

    .line 46
    .line 47
    .line 48
    move-result-object v2

    .line 49
    const v3, 0x7f0d07a8

    .line 50
    .line 51
    .line 52
    const v4, 0x7f0d0711

    .line 53
    .line 54
    .line 55
    const v5, 0x7f0d01e6

    .line 56
    .line 57
    .line 58
    filled-new-array {v5, v3, v4}, [I

    .line 59
    .line 60
    .line 61
    move-result-object v3

    .line 62
    const/4 v4, 0x1

    .line 63
    invoke-virtual {v0, v4, v1, v2, v3}, Landroidx/databinding/ViewDataBinding$f;->a(I[Ljava/lang/String;[I[I)V

    .line 64
    .line 65
    .line 66
    const-string v1, "query_summarization_search_layout"

    .line 67
    .line 68
    filled-new-array {v1}, [Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object v1

    .line 72
    const/4 v2, 0x4

    .line 73
    filled-new-array {v2}, [I

    .line 74
    .line 75
    .line 76
    move-result-object v2

    .line 77
    const v3, 0x7f0d04d1

    .line 78
    .line 79
    .line 80
    filled-new-array {v3}, [I

    .line 81
    .line 82
    .line 83
    move-result-object v3

    .line 84
    const/4 v4, 0x2

    .line 85
    invoke-virtual {v0, v4, v1, v2, v3}, Landroidx/databinding/ViewDataBinding$f;->a(I[Ljava/lang/String;[I[I)V

    .line 86
    .line 87
    .line 88
    new-instance v0, Landroid/util/SparseIntArray;

    .line 89
    .line 90
    invoke-direct {v0}, Landroid/util/SparseIntArray;-><init>()V

    .line 91
    .line 92
    .line 93
    sput-object v0, Lq8/l5;->o0:Landroid/util/SparseIntArray;

    .line 94
    .line 95
    const v1, 0x7f0a0911

    .line 96
    .line 97
    .line 98
    const/16 v2, 0x8

    .line 99
    .line 100
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 101
    .line 102
    .line 103
    return-void
.end method

.method public constructor <init>(Landroidx/databinding/f;Landroid/view/View;)V
    .locals 11

    .line 1
    sget-object v0, Lq8/l5;->n0:Landroidx/databinding/ViewDataBinding$f;

    .line 2
    .line 3
    sget-object v1, Lq8/l5;->o0:Landroid/util/SparseIntArray;

    .line 4
    .line 5
    const/16 v2, 0x9

    .line 6
    .line 7
    invoke-static {p1, p2, v2, v0, v1}, Landroidx/databinding/ViewDataBinding;->C(Landroidx/databinding/f;Landroid/view/View;ILandroidx/databinding/ViewDataBinding$f;Landroid/util/SparseIntArray;)[Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    const/4 v1, 0x0

    .line 12
    aget-object v1, v0, v1

    .line 13
    .line 14
    move-object v5, v1

    .line 15
    check-cast v5, Landroid/widget/LinearLayout;

    .line 16
    .line 17
    const/4 v1, 0x2

    .line 18
    aget-object v1, v0, v1

    .line 19
    .line 20
    move-object v6, v1

    .line 21
    check-cast v6, Landroid/widget/LinearLayout;

    .line 22
    .line 23
    const/16 v1, 0x8

    .line 24
    .line 25
    aget-object v1, v0, v1

    .line 26
    .line 27
    check-cast v1, Lcom/google/android/material/appbar/AppBarLayout;

    .line 28
    .line 29
    const/4 v1, 0x4

    .line 30
    aget-object v1, v0, v1

    .line 31
    .line 32
    move-object v7, v1

    .line 33
    check-cast v7, Lq8/Mb;

    .line 34
    .line 35
    const/4 v1, 0x5

    .line 36
    aget-object v1, v0, v1

    .line 37
    .line 38
    move-object v8, v1

    .line 39
    check-cast v8, Lq8/C2;

    .line 40
    .line 41
    const/4 v1, 0x3

    .line 42
    aget-object v1, v0, v1

    .line 43
    .line 44
    move-object v9, v1

    .line 45
    check-cast v9, Lq8/lc;

    .line 46
    .line 47
    const/4 v1, 0x7

    .line 48
    aget-object v1, v0, v1

    .line 49
    .line 50
    move-object v10, v1

    .line 51
    check-cast v10, Lq8/fc;

    .line 52
    .line 53
    move-object v2, p0

    .line 54
    move-object v3, p1

    .line 55
    move-object v4, p2

    .line 56
    invoke-direct/range {v2 .. v10}, Lq8/k5;-><init>(Landroidx/databinding/f;Landroid/view/View;Landroid/widget/LinearLayout;Landroid/widget/LinearLayout;Lq8/Mb;Lq8/C2;Lq8/lc;Lq8/fc;)V

    .line 57
    .line 58
    .line 59
    const-wide/16 p0, -0x1

    .line 60
    .line 61
    iput-wide p0, v2, Lq8/l5;->m0:J

    .line 62
    .line 63
    iget-object p0, v2, Lq8/k5;->X:Landroid/widget/LinearLayout;

    .line 64
    .line 65
    const/4 p1, 0x0

    .line 66
    invoke-virtual {p0, p1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 67
    .line 68
    .line 69
    const/4 p0, 0x1

    .line 70
    aget-object p0, v0, p0

    .line 71
    .line 72
    check-cast p0, Landroidx/coordinatorlayout/widget/CoordinatorLayout;

    .line 73
    .line 74
    invoke-virtual {p0, p1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 75
    .line 76
    .line 77
    const/4 p0, 0x6

    .line 78
    aget-object p0, v0, p0

    .line 79
    .line 80
    check-cast p0, Lq8/Vf;

    .line 81
    .line 82
    iput-object p0, v2, Lq8/l5;->l0:Lq8/Vf;

    .line 83
    .line 84
    if-eqz p0, :cond_0

    .line 85
    .line 86
    iput-object v2, p0, Landroidx/databinding/ViewDataBinding;->l:Landroidx/databinding/ViewDataBinding;

    .line 87
    .line 88
    :cond_0
    iget-object p0, v2, Lq8/k5;->Y:Landroid/widget/LinearLayout;

    .line 89
    .line 90
    invoke-virtual {p0, p1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 91
    .line 92
    .line 93
    iget-object p0, v2, Lq8/k5;->Z:Lq8/Mb;

    .line 94
    .line 95
    if-eqz p0, :cond_1

    .line 96
    .line 97
    iput-object v2, p0, Landroidx/databinding/ViewDataBinding;->l:Landroidx/databinding/ViewDataBinding;

    .line 98
    .line 99
    :cond_1
    iget-object p0, v2, Lq8/k5;->a0:Lq8/C2;

    .line 100
    .line 101
    if-eqz p0, :cond_2

    .line 102
    .line 103
    iput-object v2, p0, Landroidx/databinding/ViewDataBinding;->l:Landroidx/databinding/ViewDataBinding;

    .line 104
    .line 105
    :cond_2
    iget-object p0, v2, Lq8/k5;->b0:Lq8/lc;

    .line 106
    .line 107
    if-eqz p0, :cond_3

    .line 108
    .line 109
    iput-object v2, p0, Landroidx/databinding/ViewDataBinding;->l:Landroidx/databinding/ViewDataBinding;

    .line 110
    .line 111
    :cond_3
    iget-object p0, v2, Lq8/k5;->c0:Lq8/fc;

    .line 112
    .line 113
    if-eqz p0, :cond_4

    .line 114
    .line 115
    iput-object v2, p0, Landroidx/databinding/ViewDataBinding;->l:Landroidx/databinding/ViewDataBinding;

    .line 116
    .line 117
    :cond_4
    const p0, 0x7f0a02dc

    .line 118
    .line 119
    .line 120
    invoke-virtual {v4, p0, v2}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 121
    .line 122
    .line 123
    invoke-virtual {v2}, Lq8/l5;->x()V

    .line 124
    .line 125
    .line 126
    return-void
.end method


# virtual methods
.method public final S(IILjava/lang/Object;)Z
    .locals 3

    .line 1
    const/4 v0, 0x1

    .line 2
    if-eqz p1, :cond_4

    .line 3
    .line 4
    if-eq p1, v0, :cond_3

    .line 5
    .line 6
    const/4 v1, 0x2

    .line 7
    if-eq p1, v1, :cond_2

    .line 8
    .line 9
    const/4 v1, 0x3

    .line 10
    if-eq p1, v1, :cond_1

    .line 11
    .line 12
    const/4 v1, 0x4

    .line 13
    if-eq p1, v1, :cond_0

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    check-cast p3, Lq8/lc;

    .line 17
    .line 18
    if-nez p2, :cond_5

    .line 19
    .line 20
    monitor-enter p0

    .line 21
    :try_start_0
    iget-wide p1, p0, Lq8/l5;->m0:J

    .line 22
    .line 23
    const-wide/16 v1, 0x10

    .line 24
    .line 25
    or-long/2addr p1, v1

    .line 26
    iput-wide p1, p0, Lq8/l5;->m0:J

    .line 27
    .line 28
    monitor-exit p0

    .line 29
    return v0

    .line 30
    :catchall_0
    move-exception p1

    .line 31
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 32
    throw p1

    .line 33
    :cond_1
    check-cast p3, Landroidx/lifecycle/H;

    .line 34
    .line 35
    if-nez p2, :cond_5

    .line 36
    .line 37
    monitor-enter p0

    .line 38
    :try_start_1
    iget-wide p1, p0, Lq8/l5;->m0:J

    .line 39
    .line 40
    const-wide/16 v1, 0x8

    .line 41
    .line 42
    or-long/2addr p1, v1

    .line 43
    iput-wide p1, p0, Lq8/l5;->m0:J

    .line 44
    .line 45
    monitor-exit p0

    .line 46
    return v0

    .line 47
    :catchall_1
    move-exception p1

    .line 48
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 49
    throw p1

    .line 50
    :cond_2
    check-cast p3, Lq8/fc;

    .line 51
    .line 52
    if-nez p2, :cond_5

    .line 53
    .line 54
    monitor-enter p0

    .line 55
    :try_start_2
    iget-wide p1, p0, Lq8/l5;->m0:J

    .line 56
    .line 57
    const-wide/16 v1, 0x4

    .line 58
    .line 59
    or-long/2addr p1, v1

    .line 60
    iput-wide p1, p0, Lq8/l5;->m0:J

    .line 61
    .line 62
    monitor-exit p0

    .line 63
    return v0

    .line 64
    :catchall_2
    move-exception p1

    .line 65
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 66
    throw p1

    .line 67
    :cond_3
    check-cast p3, Lq8/Mb;

    .line 68
    .line 69
    if-nez p2, :cond_5

    .line 70
    .line 71
    monitor-enter p0

    .line 72
    :try_start_3
    iget-wide p1, p0, Lq8/l5;->m0:J

    .line 73
    .line 74
    const-wide/16 v1, 0x2

    .line 75
    .line 76
    or-long/2addr p1, v1

    .line 77
    iput-wide p1, p0, Lq8/l5;->m0:J

    .line 78
    .line 79
    monitor-exit p0

    .line 80
    return v0

    .line 81
    :catchall_3
    move-exception p1

    .line 82
    monitor-exit p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_3

    .line 83
    throw p1

    .line 84
    :cond_4
    check-cast p3, Lq8/C2;

    .line 85
    .line 86
    if-nez p2, :cond_5

    .line 87
    .line 88
    monitor-enter p0

    .line 89
    :try_start_4
    iget-wide p1, p0, Lq8/l5;->m0:J

    .line 90
    .line 91
    const-wide/16 v1, 0x1

    .line 92
    .line 93
    or-long/2addr p1, v1

    .line 94
    iput-wide p1, p0, Lq8/l5;->m0:J

    .line 95
    .line 96
    monitor-exit p0

    .line 97
    return v0

    .line 98
    :catchall_4
    move-exception p1

    .line 99
    monitor-exit p0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_4

    .line 100
    throw p1

    .line 101
    :cond_5
    :goto_0
    const/4 p0, 0x0

    .line 102
    return p0
.end method

.method public final g0(Landroidx/lifecycle/C;)V
    .locals 1

    .line 1
    invoke-super {p0, p1}, Landroidx/databinding/ViewDataBinding;->g0(Landroidx/lifecycle/C;)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lq8/k5;->b0:Lq8/lc;

    .line 5
    .line 6
    invoke-virtual {v0, p1}, Landroidx/databinding/ViewDataBinding;->g0(Landroidx/lifecycle/C;)V

    .line 7
    .line 8
    .line 9
    iget-object v0, p0, Lq8/k5;->Z:Lq8/Mb;

    .line 10
    .line 11
    invoke-virtual {v0, p1}, Landroidx/databinding/ViewDataBinding;->g0(Landroidx/lifecycle/C;)V

    .line 12
    .line 13
    .line 14
    iget-object v0, p0, Lq8/k5;->a0:Lq8/C2;

    .line 15
    .line 16
    invoke-virtual {v0, p1}, Landroidx/databinding/ViewDataBinding;->g0(Landroidx/lifecycle/C;)V

    .line 17
    .line 18
    .line 19
    iget-object v0, p0, Lq8/l5;->l0:Lq8/Vf;

    .line 20
    .line 21
    invoke-virtual {v0, p1}, Landroidx/databinding/ViewDataBinding;->g0(Landroidx/lifecycle/C;)V

    .line 22
    .line 23
    .line 24
    iget-object p0, p0, Lq8/k5;->c0:Lq8/fc;

    .line 25
    .line 26
    invoke-virtual {p0, p1}, Landroidx/databinding/ViewDataBinding;->g0(Landroidx/lifecycle/C;)V

    .line 27
    .line 28
    .line 29
    return-void
.end method

.method public final j0(ILjava/lang/Object;)Z
    .locals 2

    .line 1
    const/4 v0, 0x2

    .line 2
    const/4 v1, 0x1

    .line 3
    if-ne v0, p1, :cond_0

    .line 4
    .line 5
    check-cast p2, Ljava/lang/Integer;

    .line 6
    .line 7
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    invoke-virtual {p0, p1}, Lq8/l5;->o0(I)V

    .line 12
    .line 13
    .line 14
    return v1

    .line 15
    :cond_0
    const/16 v0, 0xb5

    .line 16
    .line 17
    if-ne v0, p1, :cond_1

    .line 18
    .line 19
    check-cast p2, Ljava/lang/Float;

    .line 20
    .line 21
    invoke-virtual {p0, p2}, Lq8/l5;->p0(Ljava/lang/Float;)V

    .line 22
    .line 23
    .line 24
    return v1

    .line 25
    :cond_1
    const/16 v0, 0x15d

    .line 26
    .line 27
    if-ne v0, p1, :cond_2

    .line 28
    .line 29
    check-cast p2, Ljava/lang/String;

    .line 30
    .line 31
    invoke-virtual {p0, p2}, Lq8/l5;->u0(Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    return v1

    .line 35
    :cond_2
    const/16 v0, 0xcd

    .line 36
    .line 37
    if-ne v0, p1, :cond_3

    .line 38
    .line 39
    check-cast p2, Ljava/lang/Boolean;

    .line 40
    .line 41
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 42
    .line 43
    .line 44
    move-result p1

    .line 45
    invoke-virtual {p0, p1}, Lq8/l5;->q0(Z)V

    .line 46
    .line 47
    .line 48
    return v1

    .line 49
    :cond_3
    const/16 v0, 0x15b

    .line 50
    .line 51
    if-ne v0, p1, :cond_4

    .line 52
    .line 53
    check-cast p2, Ljava/lang/String;

    .line 54
    .line 55
    invoke-virtual {p0, p2}, Lq8/l5;->s0(Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    return v1

    .line 59
    :cond_4
    const/16 v0, 0x15a

    .line 60
    .line 61
    if-ne v0, p1, :cond_5

    .line 62
    .line 63
    check-cast p2, Ljava/lang/CharSequence;

    .line 64
    .line 65
    invoke-virtual {p0, p2}, Lq8/l5;->r0(Ljava/lang/CharSequence;)V

    .line 66
    .line 67
    .line 68
    return v1

    .line 69
    :cond_5
    const/16 v0, 0x1a2

    .line 70
    .line 71
    if-ne v0, p1, :cond_6

    .line 72
    .line 73
    check-cast p2, Landroidx/lifecycle/H;

    .line 74
    .line 75
    invoke-virtual {p0, p2}, Lq8/l5;->v0(Landroidx/lifecycle/H;)V

    .line 76
    .line 77
    .line 78
    return v1

    .line 79
    :cond_6
    const/16 v0, 0x15c

    .line 80
    .line 81
    if-ne v0, p1, :cond_7

    .line 82
    .line 83
    check-cast p2, Ljava/lang/String;

    .line 84
    .line 85
    invoke-virtual {p0, p2}, Lq8/l5;->t0(Ljava/lang/String;)V

    .line 86
    .line 87
    .line 88
    return v1

    .line 89
    :cond_7
    const/4 p0, 0x0

    .line 90
    return p0
.end method

.method public final l()V
    .locals 26

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v2, v1, Lq8/l5;->m0:J

    .line 5
    .line 6
    const-wide/16 v4, 0x0

    .line 7
    .line 8
    iput-wide v4, v1, Lq8/l5;->m0:J

    .line 9
    .line 10
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    iget v0, v1, Lq8/k5;->f0:I

    .line 12
    .line 13
    iget-object v6, v1, Lq8/k5;->k0:Ljava/lang/Float;

    .line 14
    .line 15
    iget-object v7, v1, Lq8/k5;->g0:Ljava/lang/String;

    .line 16
    .line 17
    iget-boolean v8, v1, Lq8/k5;->d0:Z

    .line 18
    .line 19
    iget-object v9, v1, Lq8/k5;->i0:Ljava/lang/String;

    .line 20
    .line 21
    iget-object v10, v1, Lq8/k5;->j0:Ljava/lang/CharSequence;

    .line 22
    .line 23
    iget-object v11, v1, Lq8/k5;->e0:Landroidx/lifecycle/H;

    .line 24
    .line 25
    iget-object v12, v1, Lq8/k5;->h0:Ljava/lang/String;

    .line 26
    .line 27
    const-wide/16 v13, 0x1880

    .line 28
    .line 29
    and-long v15, v2, v13

    .line 30
    .line 31
    cmp-long v15, v15, v4

    .line 32
    .line 33
    const-wide/32 v16, 0x10000

    .line 34
    .line 35
    .line 36
    const/16 v18, 0x0

    .line 37
    .line 38
    if-eqz v15, :cond_1

    .line 39
    .line 40
    invoke-static {v7}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 41
    .line 42
    .line 43
    move-result v19

    .line 44
    if-eqz v15, :cond_2

    .line 45
    .line 46
    if-eqz v19, :cond_0

    .line 47
    .line 48
    or-long v2, v2, v16

    .line 49
    .line 50
    goto :goto_0

    .line 51
    :cond_0
    const-wide/32 v20, 0x8000

    .line 52
    .line 53
    .line 54
    or-long v2, v2, v20

    .line 55
    .line 56
    goto :goto_0

    .line 57
    :cond_1
    move/from16 v19, v18

    .line 58
    .line 59
    :cond_2
    :goto_0
    const-wide/16 v20, 0x1128

    .line 60
    .line 61
    and-long v22, v2, v20

    .line 62
    .line 63
    cmp-long v15, v22, v4

    .line 64
    .line 65
    const-wide/16 v22, 0x2000

    .line 66
    .line 67
    if-eqz v15, :cond_4

    .line 68
    .line 69
    if-eqz v15, :cond_4

    .line 70
    .line 71
    if-eqz v8, :cond_3

    .line 72
    .line 73
    const-wide/16 v24, 0x4000

    .line 74
    .line 75
    or-long v2, v2, v24

    .line 76
    .line 77
    goto :goto_1

    .line 78
    :cond_3
    or-long v2, v2, v22

    .line 79
    .line 80
    :cond_4
    :goto_1
    and-long v22, v2, v22

    .line 81
    .line 82
    cmp-long v15, v22, v4

    .line 83
    .line 84
    if-eqz v15, :cond_6

    .line 85
    .line 86
    if-eqz v11, :cond_5

    .line 87
    .line 88
    invoke-virtual {v11}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 89
    .line 90
    .line 91
    move-result-object v11

    .line 92
    check-cast v11, Ljava/lang/Integer;

    .line 93
    .line 94
    goto :goto_2

    .line 95
    :cond_5
    const/4 v11, 0x0

    .line 96
    :goto_2
    invoke-static {v11}, Landroidx/databinding/ViewDataBinding;->e0(Ljava/lang/Integer;)I

    .line 97
    .line 98
    .line 99
    move-result v11

    .line 100
    add-int/2addr v11, v0

    .line 101
    goto :goto_3

    .line 102
    :cond_6
    move/from16 v11, v18

    .line 103
    .line 104
    :goto_3
    and-long v15, v2, v16

    .line 105
    .line 106
    cmp-long v0, v15, v4

    .line 107
    .line 108
    if-eqz v0, :cond_7

    .line 109
    .line 110
    invoke-static {v12}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 111
    .line 112
    .line 113
    move-result v0

    .line 114
    goto :goto_4

    .line 115
    :cond_7
    move/from16 v0, v18

    .line 116
    .line 117
    :goto_4
    and-long v15, v2, v20

    .line 118
    .line 119
    cmp-long v15, v15, v4

    .line 120
    .line 121
    const/16 v16, 0x0

    .line 122
    .line 123
    if-eqz v15, :cond_9

    .line 124
    .line 125
    if-eqz v8, :cond_8

    .line 126
    .line 127
    goto :goto_5

    .line 128
    :cond_8
    int-to-float v8, v11

    .line 129
    move/from16 v16, v8

    .line 130
    .line 131
    :cond_9
    :goto_5
    move/from16 v8, v16

    .line 132
    .line 133
    and-long v15, v2, v13

    .line 134
    .line 135
    cmp-long v11, v15, v4

    .line 136
    .line 137
    if-eqz v11, :cond_d

    .line 138
    .line 139
    if-eqz v19, :cond_a

    .line 140
    .line 141
    goto :goto_6

    .line 142
    :cond_a
    move/from16 v0, v18

    .line 143
    .line 144
    :goto_6
    if-eqz v11, :cond_c

    .line 145
    .line 146
    if-eqz v0, :cond_b

    .line 147
    .line 148
    const-wide/32 v15, 0x40000

    .line 149
    .line 150
    .line 151
    :goto_7
    or-long/2addr v2, v15

    .line 152
    goto :goto_8

    .line 153
    :cond_b
    const-wide/32 v15, 0x20000

    .line 154
    .line 155
    .line 156
    goto :goto_7

    .line 157
    :cond_c
    :goto_8
    if-eqz v0, :cond_d

    .line 158
    .line 159
    const/16 v18, 0x8

    .line 160
    .line 161
    :cond_d
    move/from16 v0, v18

    .line 162
    .line 163
    and-long v15, v2, v20

    .line 164
    .line 165
    cmp-long v11, v15, v4

    .line 166
    .line 167
    if-eqz v11, :cond_e

    .line 168
    .line 169
    iget-object v11, v1, Lq8/k5;->X:Landroid/widget/LinearLayout;

    .line 170
    .line 171
    invoke-static {v11, v8}, LI2/f;->f(Landroid/view/View;F)V

    .line 172
    .line 173
    .line 174
    :cond_e
    and-long/2addr v13, v2

    .line 175
    cmp-long v8, v13, v4

    .line 176
    .line 177
    if-eqz v8, :cond_f

    .line 178
    .line 179
    iget-object v8, v1, Lq8/k5;->Y:Landroid/widget/LinearLayout;

    .line 180
    .line 181
    invoke-virtual {v8, v0}, Landroid/view/View;->setVisibility(I)V

    .line 182
    .line 183
    .line 184
    :cond_f
    const-wide/16 v13, 0x1040

    .line 185
    .line 186
    and-long/2addr v13, v2

    .line 187
    cmp-long v0, v13, v4

    .line 188
    .line 189
    if-eqz v0, :cond_10

    .line 190
    .line 191
    iget-object v0, v1, Lq8/k5;->Z:Lq8/Mb;

    .line 192
    .line 193
    invoke-virtual {v0, v6}, Lq8/Mb;->o0(Ljava/lang/Float;)V

    .line 194
    .line 195
    .line 196
    iget-object v0, v1, Lq8/k5;->a0:Lq8/C2;

    .line 197
    .line 198
    invoke-virtual {v0, v6}, Lq8/C2;->o0(Ljava/lang/Float;)V

    .line 199
    .line 200
    .line 201
    iget-object v0, v1, Lq8/k5;->b0:Lq8/lc;

    .line 202
    .line 203
    invoke-virtual {v0, v6}, Lq8/lc;->o0(Ljava/lang/Float;)V

    .line 204
    .line 205
    .line 206
    iget-object v0, v1, Lq8/k5;->c0:Lq8/fc;

    .line 207
    .line 208
    invoke-virtual {v0, v6}, Lq8/fc;->o0(Ljava/lang/Float;)V

    .line 209
    .line 210
    .line 211
    :cond_10
    const-wide/16 v13, 0x1200

    .line 212
    .line 213
    and-long/2addr v13, v2

    .line 214
    cmp-long v0, v13, v4

    .line 215
    .line 216
    if-eqz v0, :cond_11

    .line 217
    .line 218
    iget-object v0, v1, Lq8/k5;->Z:Lq8/Mb;

    .line 219
    .line 220
    invoke-virtual {v0, v9}, Lq8/Mb;->q0(Ljava/lang/String;)V

    .line 221
    .line 222
    .line 223
    :cond_11
    const-wide/16 v8, 0x1800

    .line 224
    .line 225
    and-long/2addr v8, v2

    .line 226
    cmp-long v0, v8, v4

    .line 227
    .line 228
    if-eqz v0, :cond_12

    .line 229
    .line 230
    iget-object v0, v1, Lq8/k5;->Z:Lq8/Mb;

    .line 231
    .line 232
    invoke-virtual {v0, v12}, Lq8/Mb;->r0(Ljava/lang/String;)V

    .line 233
    .line 234
    .line 235
    :cond_12
    const-wide/16 v8, 0x1080

    .line 236
    .line 237
    and-long/2addr v8, v2

    .line 238
    cmp-long v0, v8, v4

    .line 239
    .line 240
    if-eqz v0, :cond_13

    .line 241
    .line 242
    iget-object v0, v1, Lq8/k5;->Z:Lq8/Mb;

    .line 243
    .line 244
    invoke-virtual {v0, v7}, Lq8/Mb;->s0(Ljava/lang/String;)V

    .line 245
    .line 246
    .line 247
    :cond_13
    const-wide/16 v6, 0x1400

    .line 248
    .line 249
    and-long/2addr v2, v6

    .line 250
    cmp-long v0, v2, v4

    .line 251
    .line 252
    if-eqz v0, :cond_14

    .line 253
    .line 254
    iget-object v0, v1, Lq8/k5;->Z:Lq8/Mb;

    .line 255
    .line 256
    invoke-virtual {v0, v10}, Lq8/Mb;->p0(Ljava/lang/CharSequence;)V

    .line 257
    .line 258
    .line 259
    :cond_14
    iget-object v0, v1, Lq8/k5;->b0:Lq8/lc;

    .line 260
    .line 261
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->m()V

    .line 262
    .line 263
    .line 264
    iget-object v0, v1, Lq8/k5;->Z:Lq8/Mb;

    .line 265
    .line 266
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->m()V

    .line 267
    .line 268
    .line 269
    iget-object v0, v1, Lq8/k5;->a0:Lq8/C2;

    .line 270
    .line 271
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->m()V

    .line 272
    .line 273
    .line 274
    iget-object v0, v1, Lq8/l5;->l0:Lq8/Vf;

    .line 275
    .line 276
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->m()V

    .line 277
    .line 278
    .line 279
    iget-object v0, v1, Lq8/k5;->c0:Lq8/fc;

    .line 280
    .line 281
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->m()V

    .line 282
    .line 283
    .line 284
    return-void

    .line 285
    :catchall_0
    move-exception v0

    .line 286
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 287
    throw v0
.end method

.method public final o0(I)V
    .locals 4

    .line 1
    iput p1, p0, Lq8/k5;->f0:I

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/l5;->m0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x20

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/l5;->m0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    const/4 p1, 0x2

    .line 13
    invoke-virtual {p0, p1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 17
    .line 18
    .line 19
    return-void

    .line 20
    :catchall_0
    move-exception p1

    .line 21
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 22
    throw p1
.end method

.method public final p0(Ljava/lang/Float;)V
    .locals 4

    .line 1
    iput-object p1, p0, Lq8/k5;->k0:Ljava/lang/Float;

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/l5;->m0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x40

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/l5;->m0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    const/16 p1, 0xb5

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

.method public final q0(Z)V
    .locals 4

    .line 1
    iput-boolean p1, p0, Lq8/k5;->d0:Z

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/l5;->m0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x100

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/l5;->m0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    const/16 p1, 0xcd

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

.method public final r0(Ljava/lang/CharSequence;)V
    .locals 4

    .line 1
    iput-object p1, p0, Lq8/k5;->j0:Ljava/lang/CharSequence;

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/l5;->m0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x400

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/l5;->m0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    const/16 p1, 0x15a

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

.method public final s0(Ljava/lang/String;)V
    .locals 4

    .line 1
    iput-object p1, p0, Lq8/k5;->i0:Ljava/lang/String;

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/l5;->m0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x200

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/l5;->m0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    const/16 p1, 0x15b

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

.method public final t0(Ljava/lang/String;)V
    .locals 4

    .line 1
    iput-object p1, p0, Lq8/k5;->h0:Ljava/lang/String;

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/l5;->m0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x800

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/l5;->m0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    const/16 p1, 0x15c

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

.method public final u0(Ljava/lang/String;)V
    .locals 4

    .line 1
    iput-object p1, p0, Lq8/k5;->g0:Ljava/lang/String;

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/l5;->m0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x80

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/l5;->m0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    const/16 p1, 0x15d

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

.method public final v()Z
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-wide v0, p0, Lq8/l5;->m0:J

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
    iget-object v0, p0, Lq8/k5;->b0:Lq8/lc;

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
    iget-object v0, p0, Lq8/k5;->Z:Lq8/Mb;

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
    iget-object v0, p0, Lq8/k5;->a0:Lq8/C2;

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
    iget-object v0, p0, Lq8/l5;->l0:Lq8/Vf;

    .line 44
    .line 45
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->v()Z

    .line 46
    .line 47
    .line 48
    move-result v0

    .line 49
    if-eqz v0, :cond_4

    .line 50
    .line 51
    return v1

    .line 52
    :cond_4
    iget-object p0, p0, Lq8/k5;->c0:Lq8/fc;

    .line 53
    .line 54
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->v()Z

    .line 55
    .line 56
    .line 57
    move-result p0

    .line 58
    if-eqz p0, :cond_5

    .line 59
    .line 60
    return v1

    .line 61
    :cond_5
    const/4 p0, 0x0

    .line 62
    return p0

    .line 63
    :goto_0
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 64
    throw v0
.end method

.method public final v0(Landroidx/lifecycle/H;)V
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
    iput-object p1, p0, Lq8/k5;->e0:Landroidx/lifecycle/H;

    .line 6
    .line 7
    monitor-enter p0

    .line 8
    :try_start_0
    iget-wide v0, p0, Lq8/l5;->m0:J

    .line 9
    .line 10
    const-wide/16 v2, 0x8

    .line 11
    .line 12
    or-long/2addr v0, v2

    .line 13
    iput-wide v0, p0, Lq8/l5;->m0:J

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

.method public final x()V
    .locals 2

    .line 1
    monitor-enter p0

    .line 2
    const-wide/16 v0, 0x1000

    .line 3
    .line 4
    :try_start_0
    iput-wide v0, p0, Lq8/l5;->m0:J

    .line 5
    .line 6
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 7
    iget-object v0, p0, Lq8/k5;->b0:Lq8/lc;

    .line 8
    .line 9
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->x()V

    .line 10
    .line 11
    .line 12
    iget-object v0, p0, Lq8/k5;->Z:Lq8/Mb;

    .line 13
    .line 14
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->x()V

    .line 15
    .line 16
    .line 17
    iget-object v0, p0, Lq8/k5;->a0:Lq8/C2;

    .line 18
    .line 19
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->x()V

    .line 20
    .line 21
    .line 22
    iget-object v0, p0, Lq8/l5;->l0:Lq8/Vf;

    .line 23
    .line 24
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->x()V

    .line 25
    .line 26
    .line 27
    iget-object v0, p0, Lq8/k5;->c0:Lq8/fc;

    .line 28
    .line 29
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->x()V

    .line 30
    .line 31
    .line 32
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 33
    .line 34
    .line 35
    return-void

    .line 36
    :catchall_0
    move-exception v0

    .line 37
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 38
    throw v0
.end method
