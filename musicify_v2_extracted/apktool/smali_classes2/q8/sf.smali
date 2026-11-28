.class public final Lq8/sf;
.super Lq8/q2;
.source "MusicApp"


# static fields
.field public static final b0:Landroidx/databinding/ViewDataBinding$f;


# instance fields
.field public final Z:Lq8/S6;

.field public a0:J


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
    sput-object v0, Lq8/sf;->b0:Landroidx/databinding/ViewDataBinding$f;

    .line 8
    .line 9
    const-string v1, "header_section_b2"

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
    const v3, 0x7f0d03bd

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
    sget-object v0, Lq8/sf;->b0:Landroidx/databinding/ViewDataBinding$f;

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
    const/4 v1, 0x1

    .line 10
    invoke-direct {p0, p1, p2, v1}, Landroidx/databinding/ViewDataBinding;-><init>(Ljava/lang/Object;Landroid/view/View;I)V

    .line 11
    .line 12
    .line 13
    const-wide/16 v3, -0x1

    .line 14
    .line 15
    iput-wide v3, p0, Lq8/sf;->a0:J

    .line 16
    .line 17
    aget-object p1, v0, v1

    .line 18
    .line 19
    check-cast p1, Lq8/S6;

    .line 20
    .line 21
    iput-object p1, p0, Lq8/sf;->Z:Lq8/S6;

    .line 22
    .line 23
    if-eqz p1, :cond_0

    .line 24
    .line 25
    iput-object p0, p1, Landroidx/databinding/ViewDataBinding;->l:Landroidx/databinding/ViewDataBinding;

    .line 26
    .line 27
    :cond_0
    const/4 p1, 0x0

    .line 28
    aget-object p1, v0, p1

    .line 29
    .line 30
    check-cast p1, Landroid/widget/FrameLayout;

    .line 31
    .line 32
    invoke-virtual {p1, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 33
    .line 34
    .line 35
    const p1, 0x7f0a02dc

    .line 36
    .line 37
    .line 38
    invoke-virtual {p2, p1, p0}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    invoke-virtual {p0}, Lq8/sf;->x()V

    .line 42
    .line 43
    .line 44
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
    iget-wide p1, p0, Lq8/sf;->a0:J

    .line 10
    .line 11
    const-wide/16 v0, 0x1

    .line 12
    .line 13
    or-long/2addr p1, v0

    .line 14
    iput-wide p1, p0, Lq8/sf;->a0:J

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
    iput-object p2, p0, Lq8/q2;->Y:Lcom/apple/android/music/common/R0;

    .line 9
    .line 10
    monitor-enter p0

    .line 11
    :try_start_0
    iget-wide p1, p0, Lq8/sf;->a0:J

    .line 12
    .line 13
    const-wide/16 v2, 0x2

    .line 14
    .line 15
    or-long/2addr p1, v2

    .line 16
    iput-wide p1, p0, Lq8/sf;->a0:J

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
    monitor-enter p0

    .line 39
    :try_start_2
    iget-wide p1, p0, Lq8/sf;->a0:J

    .line 40
    .line 41
    const-wide/16 v2, 0x4

    .line 42
    .line 43
    or-long/2addr p1, v2

    .line 44
    iput-wide p1, p0, Lq8/sf;->a0:J

    .line 45
    .line 46
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 47
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 48
    .line 49
    .line 50
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 51
    .line 52
    .line 53
    return v0

    .line 54
    :catchall_1
    move-exception p1

    .line 55
    :try_start_3
    monitor-exit p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 56
    throw p1

    .line 57
    :cond_1
    const/4 v1, 0x0

    .line 58
    const/16 v2, 0x5c

    .line 59
    .line 60
    if-ne v2, p1, :cond_2

    .line 61
    .line 62
    check-cast p2, Lcom/apple/android/music/model/CollectionItemView;

    .line 63
    .line 64
    invoke-virtual {p0, v1, p2}, Landroidx/databinding/ViewDataBinding;->n0(ILandroidx/databinding/h;)V

    .line 65
    .line 66
    .line 67
    iput-object p2, p0, Lq8/q2;->X:Lcom/apple/android/music/model/CollectionItemView;

    .line 68
    .line 69
    monitor-enter p0

    .line 70
    :try_start_4
    iget-wide p1, p0, Lq8/sf;->a0:J

    .line 71
    .line 72
    const-wide/16 v3, 0x1

    .line 73
    .line 74
    or-long/2addr p1, v3

    .line 75
    iput-wide p1, p0, Lq8/sf;->a0:J

    .line 76
    .line 77
    monitor-exit p0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 78
    invoke-virtual {p0, v2}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 79
    .line 80
    .line 81
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 82
    .line 83
    .line 84
    return v0

    .line 85
    :catchall_2
    move-exception p1

    .line 86
    :try_start_5
    monitor-exit p0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    .line 87
    throw p1

    .line 88
    :cond_2
    const/16 v2, 0xfa

    .line 89
    .line 90
    if-ne v2, p1, :cond_3

    .line 91
    .line 92
    check-cast p2, Ljava/lang/Boolean;

    .line 93
    .line 94
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 95
    .line 96
    .line 97
    monitor-enter p0

    .line 98
    :try_start_6
    iget-wide p1, p0, Lq8/sf;->a0:J

    .line 99
    .line 100
    const-wide/16 v3, 0x8

    .line 101
    .line 102
    or-long/2addr p1, v3

    .line 103
    iput-wide p1, p0, Lq8/sf;->a0:J

    .line 104
    .line 105
    monitor-exit p0
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_3

    .line 106
    invoke-virtual {p0, v2}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 107
    .line 108
    .line 109
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 110
    .line 111
    .line 112
    return v0

    .line 113
    :catchall_3
    move-exception p1

    .line 114
    :try_start_7
    monitor-exit p0
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_3

    .line 115
    throw p1

    .line 116
    :cond_3
    return v1
.end method

.method public final l()V
    .locals 12

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-wide v0, p0, Lq8/sf;->a0:J

    .line 3
    .line 4
    const-wide/16 v2, 0x0

    .line 5
    .line 6
    iput-wide v2, p0, Lq8/sf;->a0:J

    .line 7
    .line 8
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 9
    iget-object v4, p0, Lq8/q2;->Y:Lcom/apple/android/music/common/R0;

    .line 10
    .line 11
    iget-object v5, p0, Lq8/q2;->X:Lcom/apple/android/music/model/CollectionItemView;

    .line 12
    .line 13
    const-wide/16 v6, 0x12

    .line 14
    .line 15
    and-long/2addr v6, v0

    .line 16
    cmp-long v6, v6, v2

    .line 17
    .line 18
    const-wide/16 v7, 0x14

    .line 19
    .line 20
    and-long/2addr v7, v0

    .line 21
    cmp-long v7, v7, v2

    .line 22
    .line 23
    const-wide/16 v8, 0x11

    .line 24
    .line 25
    and-long/2addr v8, v0

    .line 26
    cmp-long v8, v8, v2

    .line 27
    .line 28
    const-wide/16 v9, 0x18

    .line 29
    .line 30
    and-long/2addr v9, v0

    .line 31
    cmp-long v9, v9, v2

    .line 32
    .line 33
    const-wide/16 v10, 0x10

    .line 34
    .line 35
    and-long/2addr v0, v10

    .line 36
    cmp-long v0, v0, v2

    .line 37
    .line 38
    if-eqz v0, :cond_0

    .line 39
    .line 40
    iget-object v0, p0, Lq8/sf;->Z:Lq8/S6;

    .line 41
    .line 42
    iget-object v1, p0, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 43
    .line 44
    const v2, 0x7f060031

    .line 45
    .line 46
    .line 47
    invoke-static {v1, v2}, Landroidx/databinding/ViewDataBinding;->p(Landroid/view/View;I)I

    .line 48
    .line 49
    .line 50
    move-result v1

    .line 51
    invoke-virtual {v0, v1}, Lq8/S6;->o0(I)V

    .line 52
    .line 53
    .line 54
    iget-object v0, p0, Lq8/sf;->Z:Lq8/S6;

    .line 55
    .line 56
    iget-object v1, p0, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 57
    .line 58
    invoke-virtual {v1}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 59
    .line 60
    .line 61
    move-result-object v1

    .line 62
    const v2, 0x7f0700e6

    .line 63
    .line 64
    .line 65
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getDimension(I)F

    .line 66
    .line 67
    .line 68
    move-result v1

    .line 69
    invoke-virtual {v0, v1}, Lq8/S6;->r0(F)V

    .line 70
    .line 71
    .line 72
    :cond_0
    if-eqz v8, :cond_1

    .line 73
    .line 74
    iget-object v0, p0, Lq8/sf;->Z:Lq8/S6;

    .line 75
    .line 76
    invoke-virtual {v0, v5}, Lq8/S6;->p0(Lcom/apple/android/music/model/CollectionItemView;)V

    .line 77
    .line 78
    .line 79
    :cond_1
    if-eqz v6, :cond_2

    .line 80
    .line 81
    iget-object v0, p0, Lq8/sf;->Z:Lq8/S6;

    .line 82
    .line 83
    invoke-virtual {v0, v4}, Lq8/S6;->q0(Lcom/apple/android/music/common/R0;)V

    .line 84
    .line 85
    .line 86
    :cond_2
    if-eqz v9, :cond_3

    .line 87
    .line 88
    iget-object v0, p0, Lq8/sf;->Z:Lq8/S6;

    .line 89
    .line 90
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 91
    .line 92
    .line 93
    :cond_3
    if-eqz v7, :cond_4

    .line 94
    .line 95
    iget-object v0, p0, Lq8/sf;->Z:Lq8/S6;

    .line 96
    .line 97
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 98
    .line 99
    .line 100
    :cond_4
    iget-object p0, p0, Lq8/sf;->Z:Lq8/S6;

    .line 101
    .line 102
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->m()V

    .line 103
    .line 104
    .line 105
    return-void

    .line 106
    :catchall_0
    move-exception v0

    .line 107
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 108
    throw v0
.end method

.method public final v()Z
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-wide v0, p0, Lq8/sf;->a0:J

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
    iget-object p0, p0, Lq8/sf;->Z:Lq8/S6;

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
    const-wide/16 v0, 0x10

    .line 3
    .line 4
    :try_start_0
    iput-wide v0, p0, Lq8/sf;->a0:J

    .line 5
    .line 6
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 7
    iget-object v0, p0, Lq8/sf;->Z:Lq8/S6;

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
