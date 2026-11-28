.class public final Lq8/c0;
.super Lq8/b0;
.source "MusicApp"


# static fields
.field public static final b0:Landroidx/databinding/ViewDataBinding$f;

.field public static final c0:Landroid/util/SparseIntArray;


# instance fields
.field public final Z:Lq8/Vf;

.field public a0:J


# direct methods
.method static constructor <clinit>()V
    .locals 5

    .line 1
    new-instance v0, Landroidx/databinding/ViewDataBinding$f;

    .line 2
    .line 3
    const/4 v1, 0x6

    .line 4
    invoke-direct {v0, v1}, Landroidx/databinding/ViewDataBinding$f;-><init>(I)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lq8/c0;->b0:Landroidx/databinding/ViewDataBinding$f;

    .line 8
    .line 9
    const-string v1, "view_loader_include"

    .line 10
    .line 11
    filled-new-array {v1}, [Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    const/4 v2, 0x4

    .line 16
    filled-new-array {v2}, [I

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    const v3, 0x7f0d07a8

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
    const-string v1, "button_a"

    .line 32
    .line 33
    const-string v2, "button_a_inverse"

    .line 34
    .line 35
    filled-new-array {v1, v2}, [Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    const/4 v2, 0x2

    .line 40
    const/4 v3, 0x3

    .line 41
    filled-new-array {v2, v3}, [I

    .line 42
    .line 43
    .line 44
    move-result-object v2

    .line 45
    const v3, 0x7f0d0153

    .line 46
    .line 47
    .line 48
    const v4, 0x7f0d0154

    .line 49
    .line 50
    .line 51
    filled-new-array {v3, v4}, [I

    .line 52
    .line 53
    .line 54
    move-result-object v3

    .line 55
    const/4 v4, 0x1

    .line 56
    invoke-virtual {v0, v4, v1, v2, v3}, Landroidx/databinding/ViewDataBinding$f;->a(I[Ljava/lang/String;[I[I)V

    .line 57
    .line 58
    .line 59
    new-instance v0, Landroid/util/SparseIntArray;

    .line 60
    .line 61
    invoke-direct {v0}, Landroid/util/SparseIntArray;-><init>()V

    .line 62
    .line 63
    .line 64
    sput-object v0, Lq8/c0;->c0:Landroid/util/SparseIntArray;

    .line 65
    .line 66
    const v1, 0x7f0a02a9

    .line 67
    .line 68
    .line 69
    const/4 v2, 0x5

    .line 70
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 71
    .line 72
    .line 73
    return-void
.end method

.method public constructor <init>(Landroidx/databinding/f;Landroid/view/View;)V
    .locals 4

    .line 1
    sget-object v0, Lq8/c0;->b0:Landroidx/databinding/ViewDataBinding$f;

    .line 2
    .line 3
    sget-object v1, Lq8/c0;->c0:Landroid/util/SparseIntArray;

    .line 4
    .line 5
    const/4 v2, 0x6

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
    check-cast v1, Lq8/X0;

    .line 14
    .line 15
    const/4 v2, 0x2

    .line 16
    aget-object v2, v0, v2

    .line 17
    .line 18
    check-cast v2, Lq8/V0;

    .line 19
    .line 20
    const/4 v3, 0x5

    .line 21
    aget-object v3, v0, v3

    .line 22
    .line 23
    check-cast v3, Landroid/widget/LinearLayout;

    .line 24
    .line 25
    const/4 v3, 0x2

    .line 26
    invoke-direct {p0, p1, p2, v3}, Landroidx/databinding/ViewDataBinding;-><init>(Ljava/lang/Object;Landroid/view/View;I)V

    .line 27
    .line 28
    .line 29
    iput-object v1, p0, Lq8/b0;->X:Ljava/lang/Object;

    .line 30
    .line 31
    iput-object v2, p0, Lq8/b0;->Y:Ljava/lang/Object;

    .line 32
    .line 33
    const-wide/16 v1, -0x1

    .line 34
    .line 35
    iput-wide v1, p0, Lq8/c0;->a0:J

    .line 36
    .line 37
    iget-object p1, p0, Lq8/b0;->X:Ljava/lang/Object;

    .line 38
    .line 39
    check-cast p1, Lq8/X0;

    .line 40
    .line 41
    if-eqz p1, :cond_0

    .line 42
    .line 43
    iput-object p0, p1, Landroidx/databinding/ViewDataBinding;->l:Landroidx/databinding/ViewDataBinding;

    .line 44
    .line 45
    :cond_0
    iget-object p1, p0, Lq8/b0;->Y:Ljava/lang/Object;

    .line 46
    .line 47
    check-cast p1, Lq8/V0;

    .line 48
    .line 49
    if-eqz p1, :cond_1

    .line 50
    .line 51
    iput-object p0, p1, Landroidx/databinding/ViewDataBinding;->l:Landroidx/databinding/ViewDataBinding;

    .line 52
    .line 53
    :cond_1
    const/4 p1, 0x0

    .line 54
    aget-object p1, v0, p1

    .line 55
    .line 56
    check-cast p1, Landroid/widget/FrameLayout;

    .line 57
    .line 58
    const/4 v1, 0x0

    .line 59
    invoke-virtual {p1, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 60
    .line 61
    .line 62
    const/4 p1, 0x4

    .line 63
    aget-object p1, v0, p1

    .line 64
    .line 65
    check-cast p1, Lq8/Vf;

    .line 66
    .line 67
    iput-object p1, p0, Lq8/c0;->Z:Lq8/Vf;

    .line 68
    .line 69
    if-eqz p1, :cond_2

    .line 70
    .line 71
    iput-object p0, p1, Landroidx/databinding/ViewDataBinding;->l:Landroidx/databinding/ViewDataBinding;

    .line 72
    .line 73
    :cond_2
    const/4 p1, 0x1

    .line 74
    aget-object p1, v0, p1

    .line 75
    .line 76
    check-cast p1, Landroid/widget/RelativeLayout;

    .line 77
    .line 78
    invoke-virtual {p1, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 79
    .line 80
    .line 81
    const p1, 0x7f0a02dc

    .line 82
    .line 83
    .line 84
    invoke-virtual {p2, p1, p0}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 85
    .line 86
    .line 87
    invoke-virtual {p0}, Lq8/c0;->x()V

    .line 88
    .line 89
    .line 90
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
    check-cast p3, Lq8/V0;

    .line 8
    .line 9
    if-nez p2, :cond_2

    .line 10
    .line 11
    monitor-enter p0

    .line 12
    :try_start_0
    iget-wide p1, p0, Lq8/c0;->a0:J

    .line 13
    .line 14
    const-wide/16 v1, 0x2

    .line 15
    .line 16
    or-long/2addr p1, v1

    .line 17
    iput-wide p1, p0, Lq8/c0;->a0:J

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
    check-cast p3, Lq8/X0;

    .line 25
    .line 26
    if-nez p2, :cond_2

    .line 27
    .line 28
    monitor-enter p0

    .line 29
    :try_start_1
    iget-wide p1, p0, Lq8/c0;->a0:J

    .line 30
    .line 31
    const-wide/16 v1, 0x1

    .line 32
    .line 33
    or-long/2addr p1, v1

    .line 34
    iput-wide p1, p0, Lq8/c0;->a0:J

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
    .locals 0

    .line 1
    const/4 p0, 0x1

    .line 2
    return p0
.end method

.method public final l()V
    .locals 2

    .line 1
    monitor-enter p0

    .line 2
    const-wide/16 v0, 0x0

    .line 3
    .line 4
    :try_start_0
    iput-wide v0, p0, Lq8/c0;->a0:J

    .line 5
    .line 6
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 7
    iget-object v0, p0, Lq8/b0;->Y:Ljava/lang/Object;

    .line 8
    .line 9
    check-cast v0, Lq8/V0;

    .line 10
    .line 11
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->m()V

    .line 12
    .line 13
    .line 14
    iget-object v0, p0, Lq8/b0;->X:Ljava/lang/Object;

    .line 15
    .line 16
    check-cast v0, Lq8/X0;

    .line 17
    .line 18
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->m()V

    .line 19
    .line 20
    .line 21
    iget-object p0, p0, Lq8/c0;->Z:Lq8/Vf;

    .line 22
    .line 23
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->m()V

    .line 24
    .line 25
    .line 26
    return-void

    .line 27
    :catchall_0
    move-exception v0

    .line 28
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 29
    throw v0
.end method

.method public final v()Z
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-wide v0, p0, Lq8/c0;->a0:J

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
    iget-object v0, p0, Lq8/b0;->Y:Ljava/lang/Object;

    .line 17
    .line 18
    check-cast v0, Lq8/V0;

    .line 19
    .line 20
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->v()Z

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    if-eqz v0, :cond_1

    .line 25
    .line 26
    return v1

    .line 27
    :cond_1
    iget-object v0, p0, Lq8/b0;->X:Ljava/lang/Object;

    .line 28
    .line 29
    check-cast v0, Lq8/X0;

    .line 30
    .line 31
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->v()Z

    .line 32
    .line 33
    .line 34
    move-result v0

    .line 35
    if-eqz v0, :cond_2

    .line 36
    .line 37
    return v1

    .line 38
    :cond_2
    iget-object p0, p0, Lq8/c0;->Z:Lq8/Vf;

    .line 39
    .line 40
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->v()Z

    .line 41
    .line 42
    .line 43
    move-result p0

    .line 44
    if-eqz p0, :cond_3

    .line 45
    .line 46
    return v1

    .line 47
    :cond_3
    const/4 p0, 0x0

    .line 48
    return p0

    .line 49
    :goto_0
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 50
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
    iput-wide v0, p0, Lq8/c0;->a0:J

    .line 5
    .line 6
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 7
    iget-object v0, p0, Lq8/b0;->Y:Ljava/lang/Object;

    .line 8
    .line 9
    check-cast v0, Lq8/V0;

    .line 10
    .line 11
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->x()V

    .line 12
    .line 13
    .line 14
    iget-object v0, p0, Lq8/b0;->X:Ljava/lang/Object;

    .line 15
    .line 16
    check-cast v0, Lq8/X0;

    .line 17
    .line 18
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->x()V

    .line 19
    .line 20
    .line 21
    iget-object v0, p0, Lq8/c0;->Z:Lq8/Vf;

    .line 22
    .line 23
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->x()V

    .line 24
    .line 25
    .line 26
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 27
    .line 28
    .line 29
    return-void

    .line 30
    :catchall_0
    move-exception v0

    .line 31
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 32
    throw v0
.end method
