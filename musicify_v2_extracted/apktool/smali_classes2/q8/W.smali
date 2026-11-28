.class public final Lq8/W;
.super Lq8/V;
.source "MusicApp"


# static fields
.field public static final i0:Landroidx/databinding/ViewDataBinding$f;

.field public static final j0:Landroid/util/SparseIntArray;


# instance fields
.field public final f0:Lq8/K0;

.field public final g0:Landroid/widget/TextView;

.field public h0:J


# direct methods
.method static constructor <clinit>()V
    .locals 5

    .line 1
    new-instance v0, Landroidx/databinding/ViewDataBinding$f;

    .line 2
    .line 3
    const/4 v1, 0x7

    .line 4
    invoke-direct {v0, v1}, Landroidx/databinding/ViewDataBinding$f;-><init>(I)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lq8/W;->i0:Landroidx/databinding/ViewDataBinding$f;

    .line 8
    .line 9
    const-string v1, "toolbar_collapsing_actionbar"

    .line 10
    .line 11
    const-string v2, "bottom_navigation"

    .line 12
    .line 13
    filled-new-array {v1, v2}, [Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    const/4 v2, 0x3

    .line 18
    const/4 v3, 0x4

    .line 19
    filled-new-array {v2, v3}, [I

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    const v3, 0x7f0d078d

    .line 24
    .line 25
    .line 26
    const v4, 0x7f0d0085

    .line 27
    .line 28
    .line 29
    filled-new-array {v3, v4}, [I

    .line 30
    .line 31
    .line 32
    move-result-object v3

    .line 33
    const/4 v4, 0x0

    .line 34
    invoke-virtual {v0, v4, v1, v2, v3}, Landroidx/databinding/ViewDataBinding$f;->a(I[Ljava/lang/String;[I[I)V

    .line 35
    .line 36
    .line 37
    new-instance v0, Landroid/util/SparseIntArray;

    .line 38
    .line 39
    invoke-direct {v0}, Landroid/util/SparseIntArray;-><init>()V

    .line 40
    .line 41
    .line 42
    sput-object v0, Lq8/W;->j0:Landroid/util/SparseIntArray;

    .line 43
    .line 44
    const v1, 0x7f0a02fe

    .line 45
    .line 46
    .line 47
    const/4 v2, 0x5

    .line 48
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 49
    .line 50
    .line 51
    const v1, 0x7f0a0291

    .line 52
    .line 53
    .line 54
    const/4 v2, 0x6

    .line 55
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 56
    .line 57
    .line 58
    return-void
.end method

.method public constructor <init>(Landroidx/databinding/f;Landroid/view/View;)V
    .locals 10

    .line 1
    sget-object v0, Lq8/W;->i0:Landroidx/databinding/ViewDataBinding$f;

    .line 2
    .line 3
    sget-object v1, Lq8/W;->j0:Landroid/util/SparseIntArray;

    .line 4
    .line 5
    const/4 v2, 0x7

    .line 6
    invoke-static {p1, p2, v2, v0, v1}, Landroidx/databinding/ViewDataBinding;->C(Landroidx/databinding/f;Landroid/view/View;ILandroidx/databinding/ViewDataBinding$f;Landroid/util/SparseIntArray;)[Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    const/4 v1, 0x3

    .line 11
    aget-object v1, v0, v1

    .line 12
    .line 13
    move-object v5, v1

    .line 14
    check-cast v5, Lq8/yf;

    .line 15
    .line 16
    const/4 v1, 0x6

    .line 17
    aget-object v1, v0, v1

    .line 18
    .line 19
    move-object v6, v1

    .line 20
    check-cast v6, Landroidx/compose/ui/platform/ComposeView;

    .line 21
    .line 22
    const/4 v1, 0x0

    .line 23
    aget-object v1, v0, v1

    .line 24
    .line 25
    move-object v7, v1

    .line 26
    check-cast v7, Landroidx/coordinatorlayout/widget/CoordinatorLayout;

    .line 27
    .line 28
    const/4 v1, 0x5

    .line 29
    aget-object v1, v0, v1

    .line 30
    .line 31
    move-object v8, v1

    .line 32
    check-cast v8, Lcom/apple/android/music/common/views/DialogFrameLayout;

    .line 33
    .line 34
    const/4 v1, 0x1

    .line 35
    aget-object v1, v0, v1

    .line 36
    .line 37
    move-object v9, v1

    .line 38
    check-cast v9, Landroid/widget/FrameLayout;

    .line 39
    .line 40
    move-object v2, p0

    .line 41
    move-object v3, p1

    .line 42
    move-object v4, p2

    .line 43
    invoke-direct/range {v2 .. v9}, Lq8/V;-><init>(Landroidx/databinding/f;Landroid/view/View;Lq8/yf;Landroidx/compose/ui/platform/ComposeView;Landroidx/coordinatorlayout/widget/CoordinatorLayout;Lcom/apple/android/music/common/views/DialogFrameLayout;Landroid/widget/FrameLayout;)V

    .line 44
    .line 45
    .line 46
    const-wide/16 p0, -0x1

    .line 47
    .line 48
    iput-wide p0, v2, Lq8/W;->h0:J

    .line 49
    .line 50
    iget-object p0, v2, Lq8/V;->X:Lq8/yf;

    .line 51
    .line 52
    if-eqz p0, :cond_0

    .line 53
    .line 54
    iput-object v2, p0, Landroidx/databinding/ViewDataBinding;->l:Landroidx/databinding/ViewDataBinding;

    .line 55
    .line 56
    :cond_0
    iget-object p0, v2, Lq8/V;->Z:Landroidx/coordinatorlayout/widget/CoordinatorLayout;

    .line 57
    .line 58
    const/4 p1, 0x0

    .line 59
    invoke-virtual {p0, p1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 60
    .line 61
    .line 62
    const/4 p0, 0x4

    .line 63
    aget-object p0, v0, p0

    .line 64
    .line 65
    check-cast p0, Lq8/K0;

    .line 66
    .line 67
    iput-object p0, v2, Lq8/W;->f0:Lq8/K0;

    .line 68
    .line 69
    if-eqz p0, :cond_1

    .line 70
    .line 71
    iput-object v2, p0, Landroidx/databinding/ViewDataBinding;->l:Landroidx/databinding/ViewDataBinding;

    .line 72
    .line 73
    :cond_1
    const/4 p0, 0x2

    .line 74
    aget-object p0, v0, p0

    .line 75
    .line 76
    check-cast p0, Landroid/widget/TextView;

    .line 77
    .line 78
    iput-object p0, v2, Lq8/W;->g0:Landroid/widget/TextView;

    .line 79
    .line 80
    invoke-virtual {p0, p1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 81
    .line 82
    .line 83
    iget-object p0, v2, Lq8/V;->b0:Landroid/widget/FrameLayout;

    .line 84
    .line 85
    invoke-virtual {p0, p1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 86
    .line 87
    .line 88
    const p0, 0x7f0a02dc

    .line 89
    .line 90
    .line 91
    invoke-virtual {v4, p0, v2}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 92
    .line 93
    .line 94
    invoke-virtual {v2}, Lq8/W;->x()V

    .line 95
    .line 96
    .line 97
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
    check-cast p3, Lq8/yf;

    .line 11
    .line 12
    if-nez p2, :cond_3

    .line 13
    .line 14
    monitor-enter p0

    .line 15
    :try_start_0
    iget-wide p1, p0, Lq8/W;->h0:J

    .line 16
    .line 17
    const-wide/16 v1, 0x4

    .line 18
    .line 19
    or-long/2addr p1, v1

    .line 20
    iput-wide p1, p0, Lq8/W;->h0:J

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
    iget-wide p1, p0, Lq8/W;->h0:J

    .line 33
    .line 34
    const-wide/16 v1, 0x2

    .line 35
    .line 36
    or-long/2addr p1, v1

    .line 37
    iput-wide p1, p0, Lq8/W;->h0:J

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
    iget-wide p1, p0, Lq8/W;->h0:J

    .line 50
    .line 51
    const-wide/16 v1, 0x1

    .line 52
    .line 53
    or-long/2addr p1, v1

    .line 54
    iput-wide p1, p0, Lq8/W;->h0:J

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

.method public final g0(Landroidx/lifecycle/C;)V
    .locals 1

    .line 1
    invoke-super {p0, p1}, Landroidx/databinding/ViewDataBinding;->g0(Landroidx/lifecycle/C;)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lq8/V;->X:Lq8/yf;

    .line 5
    .line 6
    invoke-virtual {v0, p1}, Landroidx/databinding/ViewDataBinding;->g0(Landroidx/lifecycle/C;)V

    .line 7
    .line 8
    .line 9
    iget-object p0, p0, Lq8/W;->f0:Lq8/K0;

    .line 10
    .line 11
    invoke-virtual {p0, p1}, Landroidx/databinding/ViewDataBinding;->g0(Landroidx/lifecycle/C;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final j0(ILjava/lang/Object;)Z
    .locals 4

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
    invoke-virtual {p0, p2}, Lq8/W;->o0(Landroidx/lifecycle/H;)V

    .line 9
    .line 10
    .line 11
    return v1

    .line 12
    :cond_0
    const/16 v0, 0x185

    .line 13
    .line 14
    if-ne v0, p1, :cond_1

    .line 15
    .line 16
    check-cast p2, Ljava/lang/Boolean;

    .line 17
    .line 18
    return v1

    .line 19
    :cond_1
    const/16 v0, 0x1a2

    .line 20
    .line 21
    if-ne v0, p1, :cond_2

    .line 22
    .line 23
    check-cast p2, Landroidx/lifecycle/H;

    .line 24
    .line 25
    invoke-virtual {p0, p2}, Lq8/W;->p0(Landroidx/lifecycle/H;)V

    .line 26
    .line 27
    .line 28
    return v1

    .line 29
    :cond_2
    const/16 v0, 0x11f

    .line 30
    .line 31
    if-ne v0, p1, :cond_3

    .line 32
    .line 33
    check-cast p2, Ljava/lang/String;

    .line 34
    .line 35
    iput-object p2, p0, Lq8/V;->e0:Ljava/lang/String;

    .line 36
    .line 37
    monitor-enter p0

    .line 38
    :try_start_0
    iget-wide p1, p0, Lq8/W;->h0:J

    .line 39
    .line 40
    const-wide/16 v2, 0x10

    .line 41
    .line 42
    or-long/2addr p1, v2

    .line 43
    iput-wide p1, p0, Lq8/W;->h0:J

    .line 44
    .line 45
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 46
    invoke-virtual {p0, v0}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 47
    .line 48
    .line 49
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 50
    .line 51
    .line 52
    return v1

    .line 53
    :catchall_0
    move-exception p1

    .line 54
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 55
    throw p1

    .line 56
    :cond_3
    const/4 p0, 0x0

    .line 57
    return p0
.end method

.method public final l()V
    .locals 19

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v2, v1, Lq8/W;->h0:J

    .line 5
    .line 6
    const-wide/16 v4, 0x0

    .line 7
    .line 8
    iput-wide v4, v1, Lq8/W;->h0:J

    .line 9
    .line 10
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    iget-object v0, v1, Lq8/V;->d0:Landroidx/lifecycle/H;

    .line 12
    .line 13
    iget-object v6, v1, Lq8/V;->c0:Landroidx/lifecycle/H;

    .line 14
    .line 15
    iget-object v7, v1, Lq8/V;->e0:Ljava/lang/String;

    .line 16
    .line 17
    const-wide/16 v8, 0x21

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
    if-eqz v10, :cond_1

    .line 25
    .line 26
    if-eqz v0, :cond_0

    .line 27
    .line 28
    invoke-virtual {v0}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    check-cast v0, Ljava/lang/Integer;

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_0
    const/4 v0, 0x0

    .line 36
    :goto_0
    invoke-static {v0}, Landroidx/databinding/ViewDataBinding;->e0(Ljava/lang/Integer;)I

    .line 37
    .line 38
    .line 39
    move-result v0

    .line 40
    goto :goto_1

    .line 41
    :cond_1
    move v0, v11

    .line 42
    :goto_1
    const-wide/16 v12, 0x22

    .line 43
    .line 44
    and-long v14, v2, v12

    .line 45
    .line 46
    cmp-long v10, v14, v4

    .line 47
    .line 48
    if-eqz v10, :cond_2

    .line 49
    .line 50
    if-eqz v6, :cond_2

    .line 51
    .line 52
    invoke-virtual {v6}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 53
    .line 54
    .line 55
    move-result-object v10

    .line 56
    check-cast v10, Ljava/lang/Integer;

    .line 57
    .line 58
    :cond_2
    const-wide/16 v14, 0x30

    .line 59
    .line 60
    and-long v16, v2, v14

    .line 61
    .line 62
    cmp-long v10, v16, v4

    .line 63
    .line 64
    if-eqz v10, :cond_7

    .line 65
    .line 66
    if-eqz v7, :cond_3

    .line 67
    .line 68
    const/16 v16, 0x1

    .line 69
    .line 70
    goto :goto_2

    .line 71
    :cond_3
    move/from16 v16, v11

    .line 72
    .line 73
    :goto_2
    if-eqz v10, :cond_5

    .line 74
    .line 75
    if-eqz v16, :cond_4

    .line 76
    .line 77
    const-wide/16 v17, 0x80

    .line 78
    .line 79
    :goto_3
    or-long v2, v2, v17

    .line 80
    .line 81
    goto :goto_4

    .line 82
    :cond_4
    const-wide/16 v17, 0x40

    .line 83
    .line 84
    goto :goto_3

    .line 85
    :cond_5
    :goto_4
    if-eqz v16, :cond_6

    .line 86
    .line 87
    goto :goto_5

    .line 88
    :cond_6
    const/16 v11, 0x8

    .line 89
    .line 90
    :cond_7
    :goto_5
    and-long/2addr v12, v2

    .line 91
    cmp-long v10, v12, v4

    .line 92
    .line 93
    if-eqz v10, :cond_8

    .line 94
    .line 95
    iget-object v10, v1, Lq8/V;->X:Lq8/yf;

    .line 96
    .line 97
    invoke-virtual {v10, v6}, Lq8/yf;->o0(Landroidx/lifecycle/H;)V

    .line 98
    .line 99
    .line 100
    :cond_8
    and-long/2addr v8, v2

    .line 101
    cmp-long v6, v8, v4

    .line 102
    .line 103
    if-eqz v6, :cond_9

    .line 104
    .line 105
    iget-object v6, v1, Lq8/W;->f0:Lq8/K0;

    .line 106
    .line 107
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 108
    .line 109
    .line 110
    iget-object v6, v1, Lq8/V;->b0:Landroid/widget/FrameLayout;

    .line 111
    .line 112
    const/4 v8, 0x0

    .line 113
    int-to-float v0, v0

    .line 114
    invoke-static {v6, v8, v0}, Lq8/G0;->A(Landroid/view/View;FF)V

    .line 115
    .line 116
    .line 117
    :cond_9
    and-long/2addr v2, v14

    .line 118
    cmp-long v0, v2, v4

    .line 119
    .line 120
    if-eqz v0, :cond_a

    .line 121
    .line 122
    iget-object v0, v1, Lq8/W;->g0:Landroid/widget/TextView;

    .line 123
    .line 124
    invoke-virtual {v0, v11}, Landroid/view/View;->setVisibility(I)V

    .line 125
    .line 126
    .line 127
    iget-object v0, v1, Lq8/W;->g0:Landroid/widget/TextView;

    .line 128
    .line 129
    invoke-static {v0, v7}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 130
    .line 131
    .line 132
    :cond_a
    iget-object v0, v1, Lq8/V;->X:Lq8/yf;

    .line 133
    .line 134
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->m()V

    .line 135
    .line 136
    .line 137
    iget-object v0, v1, Lq8/W;->f0:Lq8/K0;

    .line 138
    .line 139
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->m()V

    .line 140
    .line 141
    .line 142
    return-void

    .line 143
    :catchall_0
    move-exception v0

    .line 144
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 145
    throw v0
.end method

.method public final o0(Landroidx/lifecycle/H;)V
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
    iput-object p1, p0, Lq8/V;->d0:Landroidx/lifecycle/H;

    .line 6
    .line 7
    monitor-enter p0

    .line 8
    :try_start_0
    iget-wide v0, p0, Lq8/W;->h0:J

    .line 9
    .line 10
    const-wide/16 v2, 0x1

    .line 11
    .line 12
    or-long/2addr v0, v2

    .line 13
    iput-wide v0, p0, Lq8/W;->h0:J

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
    iput-object p1, p0, Lq8/V;->c0:Landroidx/lifecycle/H;

    .line 6
    .line 7
    monitor-enter p0

    .line 8
    :try_start_0
    iget-wide v0, p0, Lq8/W;->h0:J

    .line 9
    .line 10
    const-wide/16 v2, 0x2

    .line 11
    .line 12
    or-long/2addr v0, v2

    .line 13
    iput-wide v0, p0, Lq8/W;->h0:J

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
    iget-wide v0, p0, Lq8/W;->h0:J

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
    iget-object v0, p0, Lq8/V;->X:Lq8/yf;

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
    iget-object p0, p0, Lq8/W;->f0:Lq8/K0;

    .line 26
    .line 27
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->v()Z

    .line 28
    .line 29
    .line 30
    move-result p0

    .line 31
    if-eqz p0, :cond_2

    .line 32
    .line 33
    return v1

    .line 34
    :cond_2
    const/4 p0, 0x0

    .line 35
    return p0

    .line 36
    :goto_0
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 37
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
    iput-wide v0, p0, Lq8/W;->h0:J

    .line 5
    .line 6
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 7
    iget-object v0, p0, Lq8/V;->X:Lq8/yf;

    .line 8
    .line 9
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->x()V

    .line 10
    .line 11
    .line 12
    iget-object v0, p0, Lq8/W;->f0:Lq8/K0;

    .line 13
    .line 14
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->x()V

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
    move-exception v0

    .line 22
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 23
    throw v0
.end method
