.class public final Lq8/U;
.super Lq8/S;
.source "MusicApp"

# interfaces
.implements LU8/b$a;


# static fields
.field public static final r0:Landroid/util/SparseIntArray;


# instance fields
.field public final p0:LU8/b;

.field public q0:J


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
    sput-object v0, Lq8/U;->r0:Landroid/util/SparseIntArray;

    .line 7
    .line 8
    const v1, 0x7f0a0746

    .line 9
    .line 10
    .line 11
    const/4 v2, 0x6

    .line 12
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 13
    .line 14
    .line 15
    const v1, 0x7f0a0156

    .line 16
    .line 17
    .line 18
    const/4 v2, 0x7

    .line 19
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 20
    .line 21
    .line 22
    const v1, 0x7f0a02af

    .line 23
    .line 24
    .line 25
    const/16 v2, 0x8

    .line 26
    .line 27
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 28
    .line 29
    .line 30
    const v1, 0x7f0a0826

    .line 31
    .line 32
    .line 33
    const/16 v2, 0x9

    .line 34
    .line 35
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 36
    .line 37
    .line 38
    const v1, 0x7f0a0afc

    .line 39
    .line 40
    .line 41
    const/16 v2, 0xa

    .line 42
    .line 43
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 44
    .line 45
    .line 46
    const v1, 0x7f0a02ff

    .line 47
    .line 48
    .line 49
    const/16 v2, 0xb

    .line 50
    .line 51
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 52
    .line 53
    .line 54
    return-void
.end method

.method public constructor <init>(Landroidx/databinding/f;Landroid/view/View;)V
    .locals 16

    .line 1
    move-object/from16 v2, p2

    .line 2
    .line 3
    sget-object v0, Lq8/U;->r0:Landroid/util/SparseIntArray;

    .line 4
    .line 5
    const/16 v1, 0xc

    .line 6
    .line 7
    const/4 v14, 0x0

    .line 8
    move-object/from16 v3, p1

    .line 9
    .line 10
    invoke-static {v3, v2, v1, v14, v0}, Landroidx/databinding/ViewDataBinding;->C(Landroidx/databinding/f;Landroid/view/View;ILandroidx/databinding/ViewDataBinding$f;Landroid/util/SparseIntArray;)[Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    const/4 v1, 0x7

    .line 15
    aget-object v1, v0, v1

    .line 16
    .line 17
    check-cast v1, Leightbitlab/com/blurview/BlurTarget;

    .line 18
    .line 19
    const/16 v4, 0x8

    .line 20
    .line 21
    aget-object v4, v0, v4

    .line 22
    .line 23
    check-cast v4, Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 24
    .line 25
    const/16 v4, 0xb

    .line 26
    .line 27
    aget-object v4, v0, v4

    .line 28
    .line 29
    check-cast v4, Landroidx/compose/ui/platform/ComposeView;

    .line 30
    .line 31
    const/4 v5, 0x3

    .line 32
    aget-object v5, v0, v5

    .line 33
    .line 34
    check-cast v5, Leightbitlab/com/blurview/BlurView;

    .line 35
    .line 36
    const/4 v6, 0x5

    .line 37
    aget-object v6, v0, v6

    .line 38
    .line 39
    check-cast v6, Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 40
    .line 41
    const/4 v7, 0x0

    .line 42
    aget-object v7, v0, v7

    .line 43
    .line 44
    check-cast v7, Landroidx/drawerlayout/widget/DrawerLayout;

    .line 45
    .line 46
    const/4 v8, 0x4

    .line 47
    aget-object v8, v0, v8

    .line 48
    .line 49
    check-cast v8, Lcom/google/android/material/navigation/NavigationView;

    .line 50
    .line 51
    const/4 v9, 0x6

    .line 52
    aget-object v9, v0, v9

    .line 53
    .line 54
    check-cast v9, Landroid/view/View;

    .line 55
    .line 56
    const/4 v10, 0x2

    .line 57
    aget-object v10, v0, v10

    .line 58
    .line 59
    check-cast v10, Lcom/apple/android/music/common/views/CustomTextView;

    .line 60
    .line 61
    const/4 v15, 0x1

    .line 62
    aget-object v11, v0, v15

    .line 63
    .line 64
    check-cast v11, Landroidx/appcompat/widget/Toolbar;

    .line 65
    .line 66
    const/16 v12, 0x9

    .line 67
    .line 68
    aget-object v12, v0, v12

    .line 69
    .line 70
    check-cast v12, Landroidx/fragment/app/FragmentContainerView;

    .line 71
    .line 72
    const/16 v13, 0xa

    .line 73
    .line 74
    aget-object v0, v0, v13

    .line 75
    .line 76
    move-object v13, v0

    .line 77
    check-cast v13, Landroidx/compose/ui/platform/ComposeView;

    .line 78
    .line 79
    move-object v0, v3

    .line 80
    move-object v3, v1

    .line 81
    move-object v1, v0

    .line 82
    move-object/from16 v0, p0

    .line 83
    .line 84
    invoke-direct/range {v0 .. v13}, Lq8/S;-><init>(Landroidx/databinding/f;Landroid/view/View;Leightbitlab/com/blurview/BlurTarget;Landroidx/compose/ui/platform/ComposeView;Leightbitlab/com/blurview/BlurView;Landroidx/constraintlayout/widget/ConstraintLayout;Landroidx/drawerlayout/widget/DrawerLayout;Lcom/google/android/material/navigation/NavigationView;Landroid/view/View;Lcom/apple/android/music/common/views/CustomTextView;Landroidx/appcompat/widget/Toolbar;Landroidx/fragment/app/FragmentContainerView;Landroidx/compose/ui/platform/ComposeView;)V

    .line 85
    .line 86
    .line 87
    const-wide/16 v3, -0x1

    .line 88
    .line 89
    iput-wide v3, v0, Lq8/U;->q0:J

    .line 90
    .line 91
    iget-object v1, v0, Lq8/S;->Z:Leightbitlab/com/blurview/BlurView;

    .line 92
    .line 93
    invoke-virtual {v1, v14}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 94
    .line 95
    .line 96
    iget-object v1, v0, Lq8/S;->a0:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 97
    .line 98
    invoke-virtual {v1, v14}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 99
    .line 100
    .line 101
    iget-object v1, v0, Lq8/S;->b0:Landroidx/drawerlayout/widget/DrawerLayout;

    .line 102
    .line 103
    invoke-virtual {v1, v14}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 104
    .line 105
    .line 106
    iget-object v1, v0, Lq8/S;->c0:Lcom/google/android/material/navigation/NavigationView;

    .line 107
    .line 108
    invoke-virtual {v1, v14}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 109
    .line 110
    .line 111
    iget-object v1, v0, Lq8/S;->e0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 112
    .line 113
    invoke-virtual {v1, v14}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 114
    .line 115
    .line 116
    iget-object v1, v0, Lq8/S;->f0:Landroidx/appcompat/widget/Toolbar;

    .line 117
    .line 118
    invoke-virtual {v1, v14}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 119
    .line 120
    .line 121
    const v1, 0x7f0a02dc

    .line 122
    .line 123
    .line 124
    invoke-virtual {v2, v1, v0}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 125
    .line 126
    .line 127
    new-instance v1, LU8/b;

    .line 128
    .line 129
    invoke-direct {v1, v0, v15}, LU8/b;-><init>(LU8/b$a;I)V

    .line 130
    .line 131
    .line 132
    iput-object v1, v0, Lq8/U;->p0:LU8/b;

    .line 133
    .line 134
    invoke-virtual {v0}, Lq8/U;->x()V

    .line 135
    .line 136
    .line 137
    return-void
.end method


# virtual methods
.method public final S(IILjava/lang/Object;)Z
    .locals 3

    .line 1
    const/4 v0, 0x1

    .line 2
    if-eqz p1, :cond_5

    .line 3
    .line 4
    if-eq p1, v0, :cond_4

    .line 5
    .line 6
    const/4 v1, 0x2

    .line 7
    if-eq p1, v1, :cond_3

    .line 8
    .line 9
    const/4 v1, 0x3

    .line 10
    if-eq p1, v1, :cond_2

    .line 11
    .line 12
    const/4 v1, 0x4

    .line 13
    if-eq p1, v1, :cond_1

    .line 14
    .line 15
    const/4 v1, 0x5

    .line 16
    if-eq p1, v1, :cond_0

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    check-cast p3, Landroidx/lifecycle/H;

    .line 20
    .line 21
    if-nez p2, :cond_6

    .line 22
    .line 23
    monitor-enter p0

    .line 24
    :try_start_0
    iget-wide p1, p0, Lq8/U;->q0:J

    .line 25
    .line 26
    const-wide/16 v1, 0x20

    .line 27
    .line 28
    or-long/2addr p1, v1

    .line 29
    iput-wide p1, p0, Lq8/U;->q0:J

    .line 30
    .line 31
    monitor-exit p0

    .line 32
    return v0

    .line 33
    :catchall_0
    move-exception p1

    .line 34
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 35
    throw p1

    .line 36
    :cond_1
    check-cast p3, Landroidx/lifecycle/H;

    .line 37
    .line 38
    if-nez p2, :cond_6

    .line 39
    .line 40
    monitor-enter p0

    .line 41
    :try_start_1
    iget-wide p1, p0, Lq8/U;->q0:J

    .line 42
    .line 43
    const-wide/16 v1, 0x10

    .line 44
    .line 45
    or-long/2addr p1, v1

    .line 46
    iput-wide p1, p0, Lq8/U;->q0:J

    .line 47
    .line 48
    monitor-exit p0

    .line 49
    return v0

    .line 50
    :catchall_1
    move-exception p1

    .line 51
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 52
    throw p1

    .line 53
    :cond_2
    check-cast p3, Landroidx/lifecycle/H;

    .line 54
    .line 55
    if-nez p2, :cond_6

    .line 56
    .line 57
    monitor-enter p0

    .line 58
    :try_start_2
    iget-wide p1, p0, Lq8/U;->q0:J

    .line 59
    .line 60
    const-wide/16 v1, 0x8

    .line 61
    .line 62
    or-long/2addr p1, v1

    .line 63
    iput-wide p1, p0, Lq8/U;->q0:J

    .line 64
    .line 65
    monitor-exit p0

    .line 66
    return v0

    .line 67
    :catchall_2
    move-exception p1

    .line 68
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 69
    throw p1

    .line 70
    :cond_3
    check-cast p3, Landroidx/lifecycle/H;

    .line 71
    .line 72
    if-nez p2, :cond_6

    .line 73
    .line 74
    monitor-enter p0

    .line 75
    :try_start_3
    iget-wide p1, p0, Lq8/U;->q0:J

    .line 76
    .line 77
    const-wide/16 v1, 0x4

    .line 78
    .line 79
    or-long/2addr p1, v1

    .line 80
    iput-wide p1, p0, Lq8/U;->q0:J

    .line 81
    .line 82
    monitor-exit p0

    .line 83
    return v0

    .line 84
    :catchall_3
    move-exception p1

    .line 85
    monitor-exit p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_3

    .line 86
    throw p1

    .line 87
    :cond_4
    check-cast p3, Landroidx/lifecycle/H;

    .line 88
    .line 89
    if-nez p2, :cond_6

    .line 90
    .line 91
    monitor-enter p0

    .line 92
    :try_start_4
    iget-wide p1, p0, Lq8/U;->q0:J

    .line 93
    .line 94
    const-wide/16 v1, 0x2

    .line 95
    .line 96
    or-long/2addr p1, v1

    .line 97
    iput-wide p1, p0, Lq8/U;->q0:J

    .line 98
    .line 99
    monitor-exit p0

    .line 100
    return v0

    .line 101
    :catchall_4
    move-exception p1

    .line 102
    monitor-exit p0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_4

    .line 103
    throw p1

    .line 104
    :cond_5
    check-cast p3, Landroidx/lifecycle/H;

    .line 105
    .line 106
    if-nez p2, :cond_6

    .line 107
    .line 108
    monitor-enter p0

    .line 109
    :try_start_5
    iget-wide p1, p0, Lq8/U;->q0:J

    .line 110
    .line 111
    const-wide/16 v1, 0x1

    .line 112
    .line 113
    or-long/2addr p1, v1

    .line 114
    iput-wide p1, p0, Lq8/U;->q0:J

    .line 115
    .line 116
    monitor-exit p0

    .line 117
    return v0

    .line 118
    :catchall_5
    move-exception p1

    .line 119
    monitor-exit p0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_5

    .line 120
    throw p1

    .line 121
    :cond_6
    :goto_0
    const/4 p0, 0x0

    .line 122
    return p0
.end method

.method public final a(Landroid/view/View;I)V
    .locals 0

    .line 1
    iget-object p0, p0, Lq8/S;->o0:Loi/l;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-interface {p0, p1}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lkotlin/Unit;

    .line 10
    .line 11
    :cond_0
    return-void
.end method

.method public final j0(ILjava/lang/Object;)Z
    .locals 2

    .line 1
    const/4 v0, 0x4

    .line 2
    const/4 v1, 0x1

    .line 3
    if-ne v0, p1, :cond_0

    .line 4
    .line 5
    check-cast p2, Landroidx/lifecycle/H;

    .line 6
    .line 7
    invoke-virtual {p0, p2}, Lq8/U;->p0(Landroidx/lifecycle/H;)V

    .line 8
    .line 9
    .line 10
    return v1

    .line 11
    :cond_0
    const/4 v0, 0x6

    .line 12
    if-ne v0, p1, :cond_1

    .line 13
    .line 14
    check-cast p2, Landroidx/lifecycle/H;

    .line 15
    .line 16
    invoke-virtual {p0, p2}, Lq8/U;->r0(Landroidx/lifecycle/H;)V

    .line 17
    .line 18
    .line 19
    return v1

    .line 20
    :cond_1
    const/4 v0, 0x5

    .line 21
    if-ne v0, p1, :cond_2

    .line 22
    .line 23
    check-cast p2, Landroidx/lifecycle/H;

    .line 24
    .line 25
    invoke-virtual {p0, p2}, Lq8/U;->q0(Landroidx/lifecycle/H;)V

    .line 26
    .line 27
    .line 28
    return v1

    .line 29
    :cond_2
    const/16 v0, 0x91

    .line 30
    .line 31
    if-ne v0, p1, :cond_3

    .line 32
    .line 33
    check-cast p2, Loi/l;

    .line 34
    .line 35
    invoke-virtual {p0, p2}, Lq8/U;->s0(Loi/l;)V

    .line 36
    .line 37
    .line 38
    return v1

    .line 39
    :cond_3
    const/16 v0, 0x129

    .line 40
    .line 41
    if-ne v0, p1, :cond_4

    .line 42
    .line 43
    check-cast p2, Landroidx/lifecycle/H;

    .line 44
    .line 45
    invoke-virtual {p0, p2}, Lq8/U;->t0(Landroidx/lifecycle/H;)V

    .line 46
    .line 47
    .line 48
    return v1

    .line 49
    :cond_4
    const/16 v0, 0x1a2

    .line 50
    .line 51
    if-ne v0, p1, :cond_5

    .line 52
    .line 53
    check-cast p2, Landroidx/lifecycle/H;

    .line 54
    .line 55
    invoke-virtual {p0, p2}, Lq8/U;->u0(Landroidx/lifecycle/H;)V

    .line 56
    .line 57
    .line 58
    return v1

    .line 59
    :cond_5
    const/4 v0, 0x3

    .line 60
    if-ne v0, p1, :cond_6

    .line 61
    .line 62
    check-cast p2, Landroidx/lifecycle/H;

    .line 63
    .line 64
    invoke-virtual {p0, p2}, Lq8/U;->o0(Landroidx/lifecycle/H;)V

    .line 65
    .line 66
    .line 67
    return v1

    .line 68
    :cond_6
    const/4 p0, 0x0

    .line 69
    return p0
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
    iget-wide v2, v1, Lq8/U;->q0:J

    .line 5
    .line 6
    const-wide/16 v4, 0x0

    .line 7
    .line 8
    iput-wide v4, v1, Lq8/U;->q0:J

    .line 9
    .line 10
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    iget-object v0, v1, Lq8/S;->m0:Landroidx/lifecycle/H;

    .line 12
    .line 13
    iget-object v6, v1, Lq8/S;->k0:Landroidx/lifecycle/H;

    .line 14
    .line 15
    iget-object v7, v1, Lq8/S;->l0:Landroidx/lifecycle/H;

    .line 16
    .line 17
    iget-object v8, v1, Lq8/S;->j0:Landroidx/lifecycle/H;

    .line 18
    .line 19
    iget-object v9, v1, Lq8/S;->i0:Landroidx/lifecycle/H;

    .line 20
    .line 21
    iget-object v10, v1, Lq8/S;->n0:Landroidx/lifecycle/H;

    .line 22
    .line 23
    const-wide/16 v11, 0x81

    .line 24
    .line 25
    and-long/2addr v11, v2

    .line 26
    cmp-long v11, v11, v4

    .line 27
    .line 28
    const/4 v12, 0x0

    .line 29
    if-eqz v11, :cond_0

    .line 30
    .line 31
    if-eqz v0, :cond_0

    .line 32
    .line 33
    invoke-virtual {v0}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    check-cast v0, Ljava/lang/String;

    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_0
    move-object v0, v12

    .line 41
    :goto_0
    const-wide/16 v13, 0x82

    .line 42
    .line 43
    and-long/2addr v13, v2

    .line 44
    cmp-long v13, v13, v4

    .line 45
    .line 46
    const/4 v14, 0x0

    .line 47
    if-eqz v13, :cond_2

    .line 48
    .line 49
    if-eqz v6, :cond_1

    .line 50
    .line 51
    invoke-virtual {v6}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 52
    .line 53
    .line 54
    move-result-object v6

    .line 55
    check-cast v6, Ljava/lang/Float;

    .line 56
    .line 57
    goto :goto_1

    .line 58
    :cond_1
    move-object v6, v12

    .line 59
    :goto_1
    invoke-static {v6}, Landroidx/databinding/ViewDataBinding;->c0(Ljava/lang/Float;)F

    .line 60
    .line 61
    .line 62
    move-result v6

    .line 63
    goto :goto_2

    .line 64
    :cond_2
    move v6, v14

    .line 65
    :goto_2
    const-wide/16 v15, 0x84

    .line 66
    .line 67
    and-long/2addr v15, v2

    .line 68
    cmp-long v15, v15, v4

    .line 69
    .line 70
    move-wide/from16 v16, v4

    .line 71
    .line 72
    const/4 v4, 0x0

    .line 73
    if-eqz v15, :cond_4

    .line 74
    .line 75
    if-eqz v7, :cond_3

    .line 76
    .line 77
    invoke-virtual {v7}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 78
    .line 79
    .line 80
    move-result-object v5

    .line 81
    check-cast v5, Ljava/lang/Integer;

    .line 82
    .line 83
    goto :goto_3

    .line 84
    :cond_3
    move-object v5, v12

    .line 85
    :goto_3
    invoke-static {v5}, Landroidx/databinding/ViewDataBinding;->e0(Ljava/lang/Integer;)I

    .line 86
    .line 87
    .line 88
    move-result v5

    .line 89
    goto :goto_4

    .line 90
    :cond_4
    move v5, v4

    .line 91
    :goto_4
    const-wide/16 v18, 0x88

    .line 92
    .line 93
    and-long v18, v2, v18

    .line 94
    .line 95
    cmp-long v7, v18, v16

    .line 96
    .line 97
    if-eqz v7, :cond_6

    .line 98
    .line 99
    if-eqz v8, :cond_5

    .line 100
    .line 101
    invoke-virtual {v8}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 102
    .line 103
    .line 104
    move-result-object v8

    .line 105
    check-cast v8, Ljava/lang/Integer;

    .line 106
    .line 107
    goto :goto_5

    .line 108
    :cond_5
    move-object v8, v12

    .line 109
    :goto_5
    invoke-static {v8}, Landroidx/databinding/ViewDataBinding;->e0(Ljava/lang/Integer;)I

    .line 110
    .line 111
    .line 112
    move-result v8

    .line 113
    goto :goto_6

    .line 114
    :cond_6
    move v8, v4

    .line 115
    :goto_6
    const-wide/16 v18, 0x90

    .line 116
    .line 117
    and-long v18, v2, v18

    .line 118
    .line 119
    cmp-long v18, v18, v16

    .line 120
    .line 121
    if-eqz v18, :cond_8

    .line 122
    .line 123
    if-eqz v9, :cond_7

    .line 124
    .line 125
    invoke-virtual {v9}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 126
    .line 127
    .line 128
    move-result-object v9

    .line 129
    check-cast v9, Ljava/lang/Integer;

    .line 130
    .line 131
    goto :goto_7

    .line 132
    :cond_7
    move-object v9, v12

    .line 133
    :goto_7
    invoke-static {v9}, Landroidx/databinding/ViewDataBinding;->e0(Ljava/lang/Integer;)I

    .line 134
    .line 135
    .line 136
    move-result v9

    .line 137
    goto :goto_8

    .line 138
    :cond_8
    move v9, v4

    .line 139
    :goto_8
    const-wide/16 v19, 0xa0

    .line 140
    .line 141
    and-long v19, v2, v19

    .line 142
    .line 143
    cmp-long v19, v19, v16

    .line 144
    .line 145
    if-eqz v19, :cond_a

    .line 146
    .line 147
    if-eqz v10, :cond_9

    .line 148
    .line 149
    invoke-virtual {v10}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 150
    .line 151
    .line 152
    move-result-object v10

    .line 153
    move-object v12, v10

    .line 154
    check-cast v12, Ljava/lang/Float;

    .line 155
    .line 156
    :cond_9
    invoke-static {v12}, Landroidx/databinding/ViewDataBinding;->c0(Ljava/lang/Float;)F

    .line 157
    .line 158
    .line 159
    move-result v14

    .line 160
    :cond_a
    const-wide/16 v20, 0x80

    .line 161
    .line 162
    and-long v2, v2, v20

    .line 163
    .line 164
    cmp-long v2, v2, v16

    .line 165
    .line 166
    if-eqz v2, :cond_c

    .line 167
    .line 168
    sget v2, Landroidx/databinding/ViewDataBinding;->L:I

    .line 169
    .line 170
    const/16 v3, 0x15

    .line 171
    .line 172
    if-lt v2, v3, :cond_b

    .line 173
    .line 174
    iget-object v2, v1, Lq8/S;->Z:Leightbitlab/com/blurview/BlurView;

    .line 175
    .line 176
    const/4 v3, 0x1

    .line 177
    invoke-virtual {v2, v3}, Landroid/view/View;->setClipToOutline(Z)V

    .line 178
    .line 179
    .line 180
    :cond_b
    iget-object v2, v1, Lq8/S;->a0:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 181
    .line 182
    iget-object v3, v1, Lq8/U;->p0:LU8/b;

    .line 183
    .line 184
    invoke-virtual {v2, v3}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 185
    .line 186
    .line 187
    iget-object v2, v1, Lq8/S;->b0:Landroidx/drawerlayout/widget/DrawerLayout;

    .line 188
    .line 189
    const v3, 0x7f06003e

    .line 190
    .line 191
    .line 192
    invoke-static {v2, v3}, Landroidx/databinding/ViewDataBinding;->p(Landroid/view/View;I)I

    .line 193
    .line 194
    .line 195
    move-result v3

    .line 196
    invoke-virtual {v2, v3}, Landroidx/drawerlayout/widget/DrawerLayout;->setScrimColor(I)V

    .line 197
    .line 198
    .line 199
    :cond_c
    if-eqz v7, :cond_d

    .line 200
    .line 201
    iget-object v2, v1, Lq8/S;->c0:Lcom/google/android/material/navigation/NavigationView;

    .line 202
    .line 203
    int-to-float v3, v8

    .line 204
    invoke-static {v2, v3}, LI2/f;->c(Landroid/view/View;F)V

    .line 205
    .line 206
    .line 207
    :cond_d
    if-eqz v19, :cond_e

    .line 208
    .line 209
    iget-object v2, v1, Lq8/S;->e0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 210
    .line 211
    invoke-virtual {v2, v4, v14}, Landroid/widget/TextView;->setTextSize(IF)V

    .line 212
    .line 213
    .line 214
    :cond_e
    if-eqz v13, :cond_f

    .line 215
    .line 216
    sget v2, Landroidx/databinding/ViewDataBinding;->L:I

    .line 217
    .line 218
    const/16 v3, 0xb

    .line 219
    .line 220
    if-lt v2, v3, :cond_f

    .line 221
    .line 222
    iget-object v2, v1, Lq8/S;->e0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 223
    .line 224
    invoke-virtual {v2, v6}, Landroid/view/View;->setTranslationY(F)V

    .line 225
    .line 226
    .line 227
    :cond_f
    if-eqz v11, :cond_10

    .line 228
    .line 229
    iget-object v2, v1, Lq8/S;->e0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 230
    .line 231
    invoke-static {v2, v0}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 232
    .line 233
    .line 234
    :cond_10
    if-eqz v15, :cond_11

    .line 235
    .line 236
    iget-object v0, v1, Lq8/S;->e0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 237
    .line 238
    invoke-virtual {v0, v5}, Landroid/widget/TextView;->setTextColor(I)V

    .line 239
    .line 240
    .line 241
    :cond_11
    if-eqz v18, :cond_12

    .line 242
    .line 243
    iget-object v0, v1, Lq8/S;->f0:Landroidx/appcompat/widget/Toolbar;

    .line 244
    .line 245
    int-to-float v1, v9

    .line 246
    invoke-static {v0, v1}, LI2/f;->f(Landroid/view/View;F)V

    .line 247
    .line 248
    .line 249
    :cond_12
    return-void

    .line 250
    :catchall_0
    move-exception v0

    .line 251
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 252
    throw v0
.end method

.method public final o0(Landroidx/lifecycle/H;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/lifecycle/H<",
            "Ljava/lang/Float;",
            ">;)V"
        }
    .end annotation

    .line 1
    const/4 v0, 0x5

    .line 2
    invoke-virtual {p0, v0, p1}, Landroidx/databinding/ViewDataBinding;->m0(ILandroidx/lifecycle/H;)V

    .line 3
    .line 4
    .line 5
    iput-object p1, p0, Lq8/S;->n0:Landroidx/lifecycle/H;

    .line 6
    .line 7
    monitor-enter p0

    .line 8
    :try_start_0
    iget-wide v0, p0, Lq8/U;->q0:J

    .line 9
    .line 10
    const-wide/16 v2, 0x20

    .line 11
    .line 12
    or-long/2addr v0, v2

    .line 13
    iput-wide v0, p0, Lq8/U;->q0:J

    .line 14
    .line 15
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 16
    const/4 p1, 0x3

    .line 17
    invoke-virtual {p0, p1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 21
    .line 22
    .line 23
    return-void

    .line 24
    :catchall_0
    move-exception p1

    .line 25
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 26
    throw p1
.end method

.method public final p0(Landroidx/lifecycle/H;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/lifecycle/H<",
            "Ljava/lang/String;",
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
    iput-object p1, p0, Lq8/S;->m0:Landroidx/lifecycle/H;

    .line 6
    .line 7
    monitor-enter p0

    .line 8
    :try_start_0
    iget-wide v0, p0, Lq8/U;->q0:J

    .line 9
    .line 10
    const-wide/16 v2, 0x1

    .line 11
    .line 12
    or-long/2addr v0, v2

    .line 13
    iput-wide v0, p0, Lq8/U;->q0:J

    .line 14
    .line 15
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 16
    const/4 p1, 0x4

    .line 17
    invoke-virtual {p0, p1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 21
    .line 22
    .line 23
    return-void

    .line 24
    :catchall_0
    move-exception p1

    .line 25
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 26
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
    const/4 v0, 0x2

    .line 2
    invoke-virtual {p0, v0, p1}, Landroidx/databinding/ViewDataBinding;->m0(ILandroidx/lifecycle/H;)V

    .line 3
    .line 4
    .line 5
    iput-object p1, p0, Lq8/S;->l0:Landroidx/lifecycle/H;

    .line 6
    .line 7
    monitor-enter p0

    .line 8
    :try_start_0
    iget-wide v0, p0, Lq8/U;->q0:J

    .line 9
    .line 10
    const-wide/16 v2, 0x4

    .line 11
    .line 12
    or-long/2addr v0, v2

    .line 13
    iput-wide v0, p0, Lq8/U;->q0:J

    .line 14
    .line 15
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 16
    const/4 p1, 0x5

    .line 17
    invoke-virtual {p0, p1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 21
    .line 22
    .line 23
    return-void

    .line 24
    :catchall_0
    move-exception p1

    .line 25
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 26
    throw p1
.end method

.method public final r0(Landroidx/lifecycle/H;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/lifecycle/H<",
            "Ljava/lang/Float;",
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
    iput-object p1, p0, Lq8/S;->k0:Landroidx/lifecycle/H;

    .line 6
    .line 7
    monitor-enter p0

    .line 8
    :try_start_0
    iget-wide v0, p0, Lq8/U;->q0:J

    .line 9
    .line 10
    const-wide/16 v2, 0x2

    .line 11
    .line 12
    or-long/2addr v0, v2

    .line 13
    iput-wide v0, p0, Lq8/U;->q0:J

    .line 14
    .line 15
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 16
    const/4 p1, 0x6

    .line 17
    invoke-virtual {p0, p1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 21
    .line 22
    .line 23
    return-void

    .line 24
    :catchall_0
    move-exception p1

    .line 25
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 26
    throw p1
.end method

.method public final s0(Loi/l;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Loi/l<",
            "Landroid/view/View;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lq8/S;->o0:Loi/l;

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/U;->q0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x40

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/U;->q0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    const/16 p1, 0x91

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

.method public final t0(Landroidx/lifecycle/H;)V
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
    iput-object p1, p0, Lq8/S;->j0:Landroidx/lifecycle/H;

    .line 6
    .line 7
    monitor-enter p0

    .line 8
    :try_start_0
    iget-wide v0, p0, Lq8/U;->q0:J

    .line 9
    .line 10
    const-wide/16 v2, 0x8

    .line 11
    .line 12
    or-long/2addr v0, v2

    .line 13
    iput-wide v0, p0, Lq8/U;->q0:J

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

.method public final u0(Landroidx/lifecycle/H;)V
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
    const/4 v0, 0x4

    .line 2
    invoke-virtual {p0, v0, p1}, Landroidx/databinding/ViewDataBinding;->m0(ILandroidx/lifecycle/H;)V

    .line 3
    .line 4
    .line 5
    iput-object p1, p0, Lq8/S;->i0:Landroidx/lifecycle/H;

    .line 6
    .line 7
    monitor-enter p0

    .line 8
    :try_start_0
    iget-wide v0, p0, Lq8/U;->q0:J

    .line 9
    .line 10
    const-wide/16 v2, 0x10

    .line 11
    .line 12
    or-long/2addr v0, v2

    .line 13
    iput-wide v0, p0, Lq8/U;->q0:J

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
    iget-wide v0, p0, Lq8/U;->q0:J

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
    const-wide/16 v0, 0x80

    .line 3
    .line 4
    :try_start_0
    iput-wide v0, p0, Lq8/U;->q0:J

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
