.class public final Lq8/H;
.super Lq8/G;
.source "MusicApp"


# static fields
.field public static final g0:Landroid/util/SparseIntArray;


# instance fields
.field public f0:J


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
    sput-object v0, Lq8/H;->g0:Landroid/util/SparseIntArray;

    .line 7
    .line 8
    const v1, 0x7f0a0a75

    .line 9
    .line 10
    .line 11
    const/4 v2, 0x4

    .line 12
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 13
    .line 14
    .line 15
    return-void
.end method


# virtual methods
.method public final S(IILjava/lang/Object;)Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public final j0(ILjava/lang/Object;)Z
    .locals 4

    .line 1
    const/4 v0, 0x1

    .line 2
    const/16 v1, 0xf2

    .line 3
    .line 4
    if-ne v1, p1, :cond_0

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
    iput-boolean p1, p0, Lq8/G;->c0:Z

    .line 13
    .line 14
    monitor-enter p0

    .line 15
    :try_start_0
    iget-wide p1, p0, Lq8/H;->f0:J

    .line 16
    .line 17
    const-wide/16 v2, 0x1

    .line 18
    .line 19
    or-long/2addr p1, v2

    .line 20
    iput-wide p1, p0, Lq8/H;->f0:J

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
    const/16 v1, 0x102

    .line 34
    .line 35
    if-ne v1, p1, :cond_1

    .line 36
    .line 37
    check-cast p2, Ljava/lang/Boolean;

    .line 38
    .line 39
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 40
    .line 41
    .line 42
    move-result p1

    .line 43
    invoke-virtual {p0, p1}, Lq8/H;->p0(Z)V

    .line 44
    .line 45
    .line 46
    return v0

    .line 47
    :cond_1
    const/16 v1, 0x6d

    .line 48
    .line 49
    if-ne v1, p1, :cond_2

    .line 50
    .line 51
    check-cast p2, Ljava/lang/String;

    .line 52
    .line 53
    invoke-virtual {p0, p2}, Lq8/H;->o0(Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    return v0

    .line 57
    :cond_2
    const/4 p0, 0x0

    .line 58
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
    iget-wide v2, v1, Lq8/H;->f0:J

    .line 5
    .line 6
    const-wide/16 v4, 0x0

    .line 7
    .line 8
    iput-wide v4, v1, Lq8/H;->f0:J

    .line 9
    .line 10
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    iget-boolean v0, v1, Lq8/G;->c0:Z

    .line 12
    .line 13
    iget-boolean v6, v1, Lq8/G;->e0:Z

    .line 14
    .line 15
    iget-object v7, v1, Lq8/G;->d0:Ljava/lang/String;

    .line 16
    .line 17
    const-wide/16 v8, 0x9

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
    if-eqz v10, :cond_2

    .line 25
    .line 26
    if-eqz v10, :cond_1

    .line 27
    .line 28
    if-eqz v0, :cond_0

    .line 29
    .line 30
    const-wide/16 v12, 0x20

    .line 31
    .line 32
    :goto_0
    or-long/2addr v2, v12

    .line 33
    goto :goto_1

    .line 34
    :cond_0
    const-wide/16 v12, 0x10

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_1
    :goto_1
    if-eqz v0, :cond_2

    .line 38
    .line 39
    const/16 v11, 0x8

    .line 40
    .line 41
    :cond_2
    const-wide/16 v12, 0xa

    .line 42
    .line 43
    and-long v14, v2, v12

    .line 44
    .line 45
    cmp-long v0, v14, v4

    .line 46
    .line 47
    const/4 v10, 0x0

    .line 48
    if-eqz v0, :cond_8

    .line 49
    .line 50
    if-eqz v0, :cond_4

    .line 51
    .line 52
    if-eqz v6, :cond_3

    .line 53
    .line 54
    const-wide/16 v14, 0xa80

    .line 55
    .line 56
    :goto_2
    or-long/2addr v2, v14

    .line 57
    goto :goto_3

    .line 58
    :cond_3
    const-wide/16 v14, 0x540

    .line 59
    .line 60
    goto :goto_2

    .line 61
    :cond_4
    :goto_3
    const/high16 v0, 0x3f800000    # 1.0f

    .line 62
    .line 63
    const/high16 v14, 0x3f000000    # 0.5f

    .line 64
    .line 65
    if-eqz v6, :cond_5

    .line 66
    .line 67
    move v15, v0

    .line 68
    goto :goto_4

    .line 69
    :cond_5
    move v15, v14

    .line 70
    :goto_4
    if-eqz v6, :cond_6

    .line 71
    .line 72
    move v0, v14

    .line 73
    :cond_6
    if-eqz v6, :cond_7

    .line 74
    .line 75
    goto :goto_5

    .line 76
    :cond_7
    move v10, v14

    .line 77
    :goto_5
    move/from16 v18, v10

    .line 78
    .line 79
    move v10, v0

    .line 80
    move/from16 v0, v18

    .line 81
    .line 82
    goto :goto_6

    .line 83
    :cond_8
    move v0, v10

    .line 84
    move v15, v0

    .line 85
    :goto_6
    const-wide/16 v16, 0xc

    .line 86
    .line 87
    and-long v16, v2, v16

    .line 88
    .line 89
    cmp-long v6, v16, v4

    .line 90
    .line 91
    and-long/2addr v8, v2

    .line 92
    cmp-long v8, v8, v4

    .line 93
    .line 94
    if-eqz v8, :cond_9

    .line 95
    .line 96
    iget-object v8, v1, Lq8/G;->Y:Landroidx/compose/ui/platform/ComposeView;

    .line 97
    .line 98
    invoke-virtual {v8, v11}, Landroid/view/View;->setVisibility(I)V

    .line 99
    .line 100
    .line 101
    :cond_9
    and-long/2addr v2, v12

    .line 102
    cmp-long v2, v2, v4

    .line 103
    .line 104
    if-eqz v2, :cond_a

    .line 105
    .line 106
    iget-object v2, v1, Lq8/G;->Y:Landroidx/compose/ui/platform/ComposeView;

    .line 107
    .line 108
    invoke-static {v10}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 109
    .line 110
    .line 111
    move-result-object v3

    .line 112
    invoke-static {v2, v3}, Lq8/T1;->n(Landroid/view/View;Ljava/lang/Float;)V

    .line 113
    .line 114
    .line 115
    iget-object v2, v1, Lq8/G;->Y:Landroidx/compose/ui/platform/ComposeView;

    .line 116
    .line 117
    invoke-static {v2, v15}, Lq8/T1;->r(Landroid/view/View;F)V

    .line 118
    .line 119
    .line 120
    iget-object v2, v1, Lq8/G;->a0:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 121
    .line 122
    invoke-static {v10}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 123
    .line 124
    .line 125
    move-result-object v3

    .line 126
    invoke-static {v2, v3}, Lq8/T1;->n(Landroid/view/View;Ljava/lang/Float;)V

    .line 127
    .line 128
    .line 129
    iget-object v2, v1, Lq8/G;->a0:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 130
    .line 131
    invoke-static {v2, v0}, Lq8/T1;->r(Landroid/view/View;F)V

    .line 132
    .line 133
    .line 134
    :cond_a
    if-eqz v6, :cond_b

    .line 135
    .line 136
    iget-object v0, v1, Lq8/G;->b0:Landroid/view/SurfaceView;

    .line 137
    .line 138
    invoke-static {v0, v7}, Lq8/G0;->a(Landroid/view/View;Ljava/lang/String;)V

    .line 139
    .line 140
    .line 141
    :cond_b
    return-void

    .line 142
    :catchall_0
    move-exception v0

    .line 143
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 144
    throw v0
.end method

.method public final o0(Ljava/lang/String;)V
    .locals 4

    .line 1
    iput-object p1, p0, Lq8/G;->d0:Ljava/lang/String;

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/H;->f0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x4

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/H;->f0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    const/16 p1, 0x6d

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

.method public final p0(Z)V
    .locals 4

    .line 1
    iput-boolean p1, p0, Lq8/G;->e0:Z

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/H;->f0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x2

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/H;->f0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    const/16 p1, 0x102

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
    iget-wide v0, p0, Lq8/H;->f0:J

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
    iput-wide v0, p0, Lq8/H;->f0:J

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
