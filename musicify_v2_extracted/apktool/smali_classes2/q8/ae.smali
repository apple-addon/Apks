.class public final Lq8/ae;
.super Lq8/i0;
.source "MusicApp"


# static fields
.field public static final c0:Landroidx/databinding/ViewDataBinding$f;


# instance fields
.field public final a0:Lq8/Bd;

.field public b0:J


# direct methods
.method static constructor <clinit>()V
    .locals 5

    .line 1
    new-instance v0, Landroidx/databinding/ViewDataBinding$f;

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    invoke-direct {v0, v1}, Landroidx/databinding/ViewDataBinding$f;-><init>(I)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lq8/ae;->c0:Landroidx/databinding/ViewDataBinding$f;

    .line 8
    .line 9
    const-string v1, "small_list_d_upnext_item"

    .line 10
    .line 11
    filled-new-array {v1}, [Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    const/4 v2, 0x1

    .line 16
    filled-new-array {v2}, [I

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    const v3, 0x7f0d0746

    .line 21
    .line 22
    .line 23
    filled-new-array {v3}, [I

    .line 24
    .line 25
    .line 26
    move-result-object v3

    .line 27
    const/4 v4, 0x0

    .line 28
    invoke-virtual {v0, v4, v1, v2, v3}, Landroidx/databinding/ViewDataBinding$f;->a(I[Ljava/lang/String;[I[I)V

    .line 29
    .line 30
    .line 31
    return-void
.end method

.method public constructor <init>(Landroidx/databinding/f;Landroid/view/View;)V
    .locals 5

    .line 1
    sget-object v0, Lq8/ae;->c0:Landroidx/databinding/ViewDataBinding$f;

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    const/4 v2, 0x0

    .line 5
    invoke-static {p1, p2, v1, v0, v2}, Landroidx/databinding/ViewDataBinding;->C(Landroidx/databinding/f;Landroid/view/View;ILandroidx/databinding/ViewDataBinding$f;Landroid/util/SparseIntArray;)[Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const/4 v1, 0x0

    .line 10
    aget-object v1, v0, v1

    .line 11
    .line 12
    check-cast v1, Landroid/widget/FrameLayout;

    .line 13
    .line 14
    const/4 v3, 0x2

    .line 15
    invoke-direct {p0, p1, p2, v3}, Landroidx/databinding/ViewDataBinding;-><init>(Ljava/lang/Object;Landroid/view/View;I)V

    .line 16
    .line 17
    .line 18
    iput-object v1, p0, Lq8/i0;->X:Ljava/lang/Object;

    .line 19
    .line 20
    const-wide/16 v3, -0x1

    .line 21
    .line 22
    iput-wide v3, p0, Lq8/ae;->b0:J

    .line 23
    .line 24
    iget-object p1, p0, Lq8/i0;->X:Ljava/lang/Object;

    .line 25
    .line 26
    check-cast p1, Landroid/widget/FrameLayout;

    .line 27
    .line 28
    invoke-virtual {p1, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 29
    .line 30
    .line 31
    const/4 p1, 0x1

    .line 32
    aget-object p1, v0, p1

    .line 33
    .line 34
    check-cast p1, Lq8/Bd;

    .line 35
    .line 36
    iput-object p1, p0, Lq8/ae;->a0:Lq8/Bd;

    .line 37
    .line 38
    if-eqz p1, :cond_0

    .line 39
    .line 40
    iput-object p0, p1, Landroidx/databinding/ViewDataBinding;->l:Landroidx/databinding/ViewDataBinding;

    .line 41
    .line 42
    :cond_0
    const p1, 0x7f0a02dc

    .line 43
    .line 44
    .line 45
    invoke-virtual {p2, p1, p0}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 46
    .line 47
    .line 48
    invoke-virtual {p0}, Lq8/ae;->x()V

    .line 49
    .line 50
    .line 51
    return-void
.end method


# virtual methods
.method public final S(IILjava/lang/Object;)Z
    .locals 3

    .line 1
    const/4 v0, 0x1

    .line 2
    if-eqz p1, :cond_1

    .line 3
    .line 4
    if-eq p1, v0, :cond_0

    .line 5
    .line 6
    goto :goto_0

    .line 7
    :cond_0
    check-cast p3, Landroidx/lifecycle/H;

    .line 8
    .line 9
    if-nez p2, :cond_2

    .line 10
    .line 11
    monitor-enter p0

    .line 12
    :try_start_0
    iget-wide p1, p0, Lq8/ae;->b0:J

    .line 13
    .line 14
    const-wide/16 v1, 0x2

    .line 15
    .line 16
    or-long/2addr p1, v1

    .line 17
    iput-wide p1, p0, Lq8/ae;->b0:J

    .line 18
    .line 19
    monitor-exit p0

    .line 20
    return v0

    .line 21
    :catchall_0
    move-exception p1

    .line 22
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 23
    throw p1

    .line 24
    :cond_1
    check-cast p3, Landroidx/lifecycle/H;

    .line 25
    .line 26
    if-nez p2, :cond_2

    .line 27
    .line 28
    monitor-enter p0

    .line 29
    :try_start_1
    iget-wide p1, p0, Lq8/ae;->b0:J

    .line 30
    .line 31
    const-wide/16 v1, 0x1

    .line 32
    .line 33
    or-long/2addr p1, v1

    .line 34
    iput-wide p1, p0, Lq8/ae;->b0:J

    .line 35
    .line 36
    monitor-exit p0

    .line 37
    return v0

    .line 38
    :catchall_1
    move-exception p1

    .line 39
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 40
    throw p1

    .line 41
    :cond_2
    :goto_0
    const/4 p0, 0x0

    .line 42
    return p0
.end method

.method public final j0(ILjava/lang/Object;)Z
    .locals 5

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    const/16 v2, 0xd5

    .line 4
    .line 5
    if-ne v2, p1, :cond_0

    .line 6
    .line 7
    check-cast p2, Landroidx/lifecycle/H;

    .line 8
    .line 9
    invoke-virtual {p0, v0, p2}, Landroidx/databinding/ViewDataBinding;->m0(ILandroidx/lifecycle/H;)V

    .line 10
    .line 11
    .line 12
    iput-object p2, p0, Lq8/i0;->Y:Ljava/lang/Object;

    .line 13
    .line 14
    monitor-enter p0

    .line 15
    :try_start_0
    iget-wide p1, p0, Lq8/ae;->b0:J

    .line 16
    .line 17
    const-wide/16 v3, 0x1

    .line 18
    .line 19
    or-long/2addr p1, v3

    .line 20
    iput-wide p1, p0, Lq8/ae;->b0:J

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
    const/16 v2, 0x19a

    .line 34
    .line 35
    if-ne v2, p1, :cond_1

    .line 36
    .line 37
    check-cast p2, Landroidx/lifecycle/H;

    .line 38
    .line 39
    invoke-virtual {p0, v1, p2}, Landroidx/databinding/ViewDataBinding;->m0(ILandroidx/lifecycle/H;)V

    .line 40
    .line 41
    .line 42
    iput-object p2, p0, Lq8/i0;->Z:Ljava/lang/Object;

    .line 43
    .line 44
    monitor-enter p0

    .line 45
    :try_start_2
    iget-wide p1, p0, Lq8/ae;->b0:J

    .line 46
    .line 47
    const-wide/16 v3, 0x2

    .line 48
    .line 49
    or-long/2addr p1, v3

    .line 50
    iput-wide p1, p0, Lq8/ae;->b0:J

    .line 51
    .line 52
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 53
    invoke-virtual {p0, v2}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 54
    .line 55
    .line 56
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 57
    .line 58
    .line 59
    return v1

    .line 60
    :catchall_1
    move-exception p1

    .line 61
    :try_start_3
    monitor-exit p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 62
    throw p1

    .line 63
    :cond_1
    return v0
.end method

.method public final l()V
    .locals 13

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-wide v0, p0, Lq8/ae;->b0:J

    .line 3
    .line 4
    const-wide/16 v2, 0x0

    .line 5
    .line 6
    iput-wide v2, p0, Lq8/ae;->b0:J

    .line 7
    .line 8
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 9
    iget-object v4, p0, Lq8/i0;->Y:Ljava/lang/Object;

    .line 10
    .line 11
    check-cast v4, Landroidx/lifecycle/H;

    .line 12
    .line 13
    iget-object v5, p0, Lq8/i0;->Z:Ljava/lang/Object;

    .line 14
    .line 15
    check-cast v5, Landroidx/lifecycle/H;

    .line 16
    .line 17
    const-wide/16 v6, 0x5

    .line 18
    .line 19
    and-long v8, v0, v6

    .line 20
    .line 21
    cmp-long v8, v8, v2

    .line 22
    .line 23
    const/4 v9, 0x0

    .line 24
    const/4 v10, 0x0

    .line 25
    if-eqz v8, :cond_4

    .line 26
    .line 27
    if-eqz v4, :cond_0

    .line 28
    .line 29
    invoke-virtual {v4}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v4

    .line 33
    check-cast v4, Ljava/lang/Boolean;

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_0
    move-object v4, v9

    .line 37
    :goto_0
    invoke-static {v4}, Landroidx/databinding/ViewDataBinding;->f0(Ljava/lang/Boolean;)Z

    .line 38
    .line 39
    .line 40
    move-result v4

    .line 41
    if-eqz v8, :cond_2

    .line 42
    .line 43
    if-eqz v4, :cond_1

    .line 44
    .line 45
    const-wide/16 v11, 0x10

    .line 46
    .line 47
    :goto_1
    or-long/2addr v0, v11

    .line 48
    goto :goto_2

    .line 49
    :cond_1
    const-wide/16 v11, 0x8

    .line 50
    .line 51
    goto :goto_1

    .line 52
    :cond_2
    :goto_2
    if-eqz v4, :cond_3

    .line 53
    .line 54
    iget-object v4, p0, Lq8/i0;->X:Ljava/lang/Object;

    .line 55
    .line 56
    check-cast v4, Landroid/widget/FrameLayout;

    .line 57
    .line 58
    const v8, 0x7f06003c

    .line 59
    .line 60
    .line 61
    :goto_3
    invoke-static {v4, v8}, Landroidx/databinding/ViewDataBinding;->p(Landroid/view/View;I)I

    .line 62
    .line 63
    .line 64
    move-result v4

    .line 65
    goto :goto_4

    .line 66
    :cond_3
    iget-object v4, p0, Lq8/i0;->X:Ljava/lang/Object;

    .line 67
    .line 68
    check-cast v4, Landroid/widget/FrameLayout;

    .line 69
    .line 70
    const v8, 0x7f0603e9

    .line 71
    .line 72
    .line 73
    goto :goto_3

    .line 74
    :cond_4
    move v4, v10

    .line 75
    :goto_4
    const-wide/16 v11, 0x6

    .line 76
    .line 77
    and-long/2addr v11, v0

    .line 78
    cmp-long v8, v11, v2

    .line 79
    .line 80
    if-eqz v8, :cond_6

    .line 81
    .line 82
    if-eqz v5, :cond_5

    .line 83
    .line 84
    invoke-virtual {v5}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 85
    .line 86
    .line 87
    move-result-object v5

    .line 88
    move-object v9, v5

    .line 89
    check-cast v9, Ljava/lang/Integer;

    .line 90
    .line 91
    :cond_5
    invoke-static {v9}, Landroidx/databinding/ViewDataBinding;->e0(Ljava/lang/Integer;)I

    .line 92
    .line 93
    .line 94
    move-result v10

    .line 95
    :cond_6
    if-eqz v8, :cond_7

    .line 96
    .line 97
    iget-object v5, p0, Lq8/i0;->X:Ljava/lang/Object;

    .line 98
    .line 99
    check-cast v5, Landroid/widget/FrameLayout;

    .line 100
    .line 101
    int-to-float v8, v10

    .line 102
    invoke-static {v5, v8}, LI2/f;->c(Landroid/view/View;F)V

    .line 103
    .line 104
    .line 105
    :cond_7
    and-long/2addr v0, v6

    .line 106
    cmp-long v0, v0, v2

    .line 107
    .line 108
    if-eqz v0, :cond_8

    .line 109
    .line 110
    iget-object v0, p0, Lq8/i0;->X:Ljava/lang/Object;

    .line 111
    .line 112
    check-cast v0, Landroid/widget/FrameLayout;

    .line 113
    .line 114
    new-instance v1, Landroid/graphics/drawable/ColorDrawable;

    .line 115
    .line 116
    invoke-direct {v1, v4}, Landroid/graphics/drawable/ColorDrawable;-><init>(I)V

    .line 117
    .line 118
    .line 119
    invoke-virtual {v0, v1}, Landroid/view/View;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 120
    .line 121
    .line 122
    :cond_8
    iget-object p0, p0, Lq8/ae;->a0:Lq8/Bd;

    .line 123
    .line 124
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->m()V

    .line 125
    .line 126
    .line 127
    return-void

    .line 128
    :catchall_0
    move-exception v0

    .line 129
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 130
    throw v0
.end method

.method public final v()Z
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-wide v0, p0, Lq8/ae;->b0:J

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
    iget-object p0, p0, Lq8/ae;->a0:Lq8/Bd;

    .line 17
    .line 18
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->v()Z

    .line 19
    .line 20
    .line 21
    move-result p0

    .line 22
    if-eqz p0, :cond_1

    .line 23
    .line 24
    return v1

    .line 25
    :cond_1
    const/4 p0, 0x0

    .line 26
    return p0

    .line 27
    :goto_0
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 28
    throw v0
.end method

.method public final x()V
    .locals 2

    .line 1
    monitor-enter p0

    .line 2
    const-wide/16 v0, 0x4

    .line 3
    .line 4
    :try_start_0
    iput-wide v0, p0, Lq8/ae;->b0:J

    .line 5
    .line 6
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 7
    iget-object v0, p0, Lq8/ae;->a0:Lq8/Bd;

    .line 8
    .line 9
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->x()V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 13
    .line 14
    .line 15
    return-void

    .line 16
    :catchall_0
    move-exception v0

    .line 17
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 18
    throw v0
.end method
