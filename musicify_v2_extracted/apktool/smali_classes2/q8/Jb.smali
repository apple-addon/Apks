.class public final Lq8/Jb;
.super Lq8/Ib;
.source "MusicApp"


# static fields
.field public static final c0:Landroidx/databinding/ViewDataBinding$f;


# instance fields
.field public final a0:Lq8/Gb;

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
    sput-object v0, Lq8/Jb;->c0:Landroidx/databinding/ViewDataBinding$f;

    .line 8
    .line 9
    const-string v1, "profile_list_item"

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
    const v3, 0x7f0d04cd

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
    sget-object v0, Lq8/Jb;->c0:Landroidx/databinding/ViewDataBinding$f;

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
    iput-wide v3, p0, Lq8/Jb;->b0:J

    .line 16
    .line 17
    aget-object p1, v0, v1

    .line 18
    .line 19
    check-cast p1, Lq8/Gb;

    .line 20
    .line 21
    iput-object p1, p0, Lq8/Jb;->a0:Lq8/Gb;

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
    invoke-virtual {p0}, Lq8/Jb;->x()V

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
    check-cast p3, Lcom/apple/android/music/model/SocialProfile;

    .line 5
    .line 6
    if-nez p2, :cond_1

    .line 7
    .line 8
    monitor-enter p0

    .line 9
    :try_start_0
    iget-wide p1, p0, Lq8/Jb;->b0:J

    .line 10
    .line 11
    const-wide/16 v0, 0x1

    .line 12
    .line 13
    or-long/2addr p1, v0

    .line 14
    iput-wide p1, p0, Lq8/Jb;->b0:J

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
    iput-object p2, p0, Lq8/Ib;->X:Lcom/apple/android/music/common/R0;

    .line 9
    .line 10
    monitor-enter p0

    .line 11
    :try_start_0
    iget-wide p1, p0, Lq8/Jb;->b0:J

    .line 12
    .line 13
    const-wide/16 v2, 0x2

    .line 14
    .line 15
    or-long/2addr p1, v2

    .line 16
    iput-wide p1, p0, Lq8/Jb;->b0:J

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
    const/16 v1, 0xc4

    .line 30
    .line 31
    if-ne v1, p1, :cond_1

    .line 32
    .line 33
    check-cast p2, Ljava/lang/Float;

    .line 34
    .line 35
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 36
    .line 37
    .line 38
    return v0

    .line 39
    :cond_1
    const/16 v1, 0x150

    .line 40
    .line 41
    if-ne v1, p1, :cond_2

    .line 42
    .line 43
    check-cast p2, Ljava/lang/Integer;

    .line 44
    .line 45
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 46
    .line 47
    .line 48
    move-result p1

    .line 49
    iput p1, p0, Lq8/Ib;->Y:I

    .line 50
    .line 51
    monitor-enter p0

    .line 52
    :try_start_2
    iget-wide p1, p0, Lq8/Jb;->b0:J

    .line 53
    .line 54
    const-wide/16 v2, 0x8

    .line 55
    .line 56
    or-long/2addr p1, v2

    .line 57
    iput-wide p1, p0, Lq8/Jb;->b0:J

    .line 58
    .line 59
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 60
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 61
    .line 62
    .line 63
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 64
    .line 65
    .line 66
    return v0

    .line 67
    :catchall_1
    move-exception p1

    .line 68
    :try_start_3
    monitor-exit p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 69
    throw p1

    .line 70
    :cond_2
    const/4 v1, 0x0

    .line 71
    const/16 v2, 0x5c

    .line 72
    .line 73
    if-ne v2, p1, :cond_3

    .line 74
    .line 75
    check-cast p2, Lcom/apple/android/music/model/SocialProfile;

    .line 76
    .line 77
    invoke-virtual {p0, v1, p2}, Landroidx/databinding/ViewDataBinding;->n0(ILandroidx/databinding/h;)V

    .line 78
    .line 79
    .line 80
    iput-object p2, p0, Lq8/Ib;->Z:Lcom/apple/android/music/model/BaseContentItem;

    .line 81
    .line 82
    monitor-enter p0

    .line 83
    :try_start_4
    iget-wide p1, p0, Lq8/Jb;->b0:J

    .line 84
    .line 85
    const-wide/16 v3, 0x1

    .line 86
    .line 87
    or-long/2addr p1, v3

    .line 88
    iput-wide p1, p0, Lq8/Jb;->b0:J

    .line 89
    .line 90
    monitor-exit p0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 91
    invoke-virtual {p0, v2}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 92
    .line 93
    .line 94
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 95
    .line 96
    .line 97
    return v0

    .line 98
    :catchall_2
    move-exception p1

    .line 99
    :try_start_5
    monitor-exit p0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    .line 100
    throw p1

    .line 101
    :cond_3
    return v1
.end method

.method public final l()V
    .locals 11

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-wide v0, p0, Lq8/Jb;->b0:J

    .line 3
    .line 4
    const-wide/16 v2, 0x0

    .line 5
    .line 6
    iput-wide v2, p0, Lq8/Jb;->b0:J

    .line 7
    .line 8
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 9
    iget-object v4, p0, Lq8/Ib;->X:Lcom/apple/android/music/common/R0;

    .line 10
    .line 11
    iget v5, p0, Lq8/Ib;->Y:I

    .line 12
    .line 13
    iget-object v6, p0, Lq8/Ib;->Z:Lcom/apple/android/music/model/BaseContentItem;

    .line 14
    .line 15
    check-cast v6, Lcom/apple/android/music/model/SocialProfile;

    .line 16
    .line 17
    const-wide/16 v7, 0x12

    .line 18
    .line 19
    and-long/2addr v7, v0

    .line 20
    cmp-long v7, v7, v2

    .line 21
    .line 22
    const-wide/16 v8, 0x18

    .line 23
    .line 24
    and-long/2addr v8, v0

    .line 25
    cmp-long v8, v8, v2

    .line 26
    .line 27
    const-wide/16 v9, 0x11

    .line 28
    .line 29
    and-long/2addr v9, v0

    .line 30
    cmp-long v9, v9, v2

    .line 31
    .line 32
    if-eqz v7, :cond_0

    .line 33
    .line 34
    iget-object v7, p0, Lq8/Jb;->a0:Lq8/Gb;

    .line 35
    .line 36
    invoke-virtual {v7, v4}, Lq8/Gb;->p0(Lcom/apple/android/music/common/R0;)V

    .line 37
    .line 38
    .line 39
    :cond_0
    if-eqz v8, :cond_1

    .line 40
    .line 41
    iget-object v4, p0, Lq8/Jb;->a0:Lq8/Gb;

    .line 42
    .line 43
    invoke-virtual {v4, v5}, Lq8/Gb;->setPosition(I)V

    .line 44
    .line 45
    .line 46
    :cond_1
    const-wide/16 v4, 0x10

    .line 47
    .line 48
    and-long/2addr v0, v4

    .line 49
    cmp-long v0, v0, v2

    .line 50
    .line 51
    if-eqz v0, :cond_2

    .line 52
    .line 53
    iget-object v0, p0, Lq8/Jb;->a0:Lq8/Gb;

    .line 54
    .line 55
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 56
    .line 57
    .line 58
    iget-object v0, p0, Lq8/Jb;->a0:Lq8/Gb;

    .line 59
    .line 60
    iget-object v1, p0, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 61
    .line 62
    invoke-virtual {v1}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 63
    .line 64
    .line 65
    move-result-object v1

    .line 66
    const v2, 0x7f0703c3

    .line 67
    .line 68
    .line 69
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getDimension(I)F

    .line 70
    .line 71
    .line 72
    move-result v1

    .line 73
    invoke-virtual {v0, v1}, Lq8/Gb;->q0(F)V

    .line 74
    .line 75
    .line 76
    :cond_2
    if-eqz v9, :cond_3

    .line 77
    .line 78
    iget-object v0, p0, Lq8/Jb;->a0:Lq8/Gb;

    .line 79
    .line 80
    invoke-virtual {v0, v6}, Lq8/Gb;->o0(Lcom/apple/android/music/model/SocialProfile;)V

    .line 81
    .line 82
    .line 83
    :cond_3
    iget-object p0, p0, Lq8/Jb;->a0:Lq8/Gb;

    .line 84
    .line 85
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->m()V

    .line 86
    .line 87
    .line 88
    return-void

    .line 89
    :catchall_0
    move-exception v0

    .line 90
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 91
    throw v0
.end method

.method public final v()Z
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-wide v0, p0, Lq8/Jb;->b0:J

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
    iget-object p0, p0, Lq8/Jb;->a0:Lq8/Gb;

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
    iput-wide v0, p0, Lq8/Jb;->b0:J

    .line 5
    .line 6
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 7
    iget-object v0, p0, Lq8/Jb;->a0:Lq8/Gb;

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
