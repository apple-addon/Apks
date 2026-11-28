.class public final Lq8/e6;
.super Lq8/F3;
.source "MusicApp"


# static fields
.field public static final f0:Landroidx/databinding/ViewDataBinding$f;


# instance fields
.field public final b0:Lq8/J6;

.field public final c0:Landroid/widget/LinearLayout;

.field public final d0:Lcom/apple/android/music/common/recyclerview/AbsolutePeekCarousel;

.field public e0:J


# direct methods
.method static constructor <clinit>()V
    .locals 5

    .line 1
    new-instance v0, Landroidx/databinding/ViewDataBinding$f;

    .line 2
    .line 3
    const/4 v1, 0x3

    .line 4
    invoke-direct {v0, v1}, Landroidx/databinding/ViewDataBinding$f;-><init>(I)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lq8/e6;->f0:Landroidx/databinding/ViewDataBinding$f;

    .line 8
    .line 9
    const-string v1, "header_section_a"

    .line 10
    .line 11
    filled-new-array {v1}, [Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    const/4 v2, 0x2

    .line 16
    filled-new-array {v2}, [I

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    const v3, 0x7f0d03b7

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
    sget-object v0, Lq8/e6;->f0:Landroidx/databinding/ViewDataBinding$f;

    .line 2
    .line 3
    const/4 v1, 0x3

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
    iput-wide v3, p0, Lq8/e6;->e0:J

    .line 16
    .line 17
    const-class p1, Lq8/w0;

    .line 18
    .line 19
    invoke-virtual {p0, p1}, Landroidx/databinding/ViewDataBinding;->k(Ljava/lang/Class;)V

    .line 20
    .line 21
    .line 22
    const/4 p1, 0x2

    .line 23
    aget-object p1, v0, p1

    .line 24
    .line 25
    check-cast p1, Lq8/J6;

    .line 26
    .line 27
    iput-object p1, p0, Lq8/e6;->b0:Lq8/J6;

    .line 28
    .line 29
    if-eqz p1, :cond_0

    .line 30
    .line 31
    iput-object p0, p1, Landroidx/databinding/ViewDataBinding;->l:Landroidx/databinding/ViewDataBinding;

    .line 32
    .line 33
    :cond_0
    const/4 p1, 0x0

    .line 34
    aget-object p1, v0, p1

    .line 35
    .line 36
    check-cast p1, Landroid/widget/LinearLayout;

    .line 37
    .line 38
    iput-object p1, p0, Lq8/e6;->c0:Landroid/widget/LinearLayout;

    .line 39
    .line 40
    invoke-virtual {p1, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 41
    .line 42
    .line 43
    aget-object p1, v0, v1

    .line 44
    .line 45
    check-cast p1, Lcom/apple/android/music/common/recyclerview/AbsolutePeekCarousel;

    .line 46
    .line 47
    iput-object p1, p0, Lq8/e6;->d0:Lcom/apple/android/music/common/recyclerview/AbsolutePeekCarousel;

    .line 48
    .line 49
    invoke-virtual {p1, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 50
    .line 51
    .line 52
    const p1, 0x7f0a02dc

    .line 53
    .line 54
    .line 55
    invoke-virtual {p2, p1, p0}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 56
    .line 57
    .line 58
    invoke-virtual {p0}, Lq8/e6;->x()V

    .line 59
    .line 60
    .line 61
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
    check-cast p3, Lcom/apple/android/music/model/PageModule;

    .line 5
    .line 6
    if-nez p2, :cond_1

    .line 7
    .line 8
    monitor-enter p0

    .line 9
    :try_start_0
    iget-wide p1, p0, Lq8/e6;->e0:J

    .line 10
    .line 11
    const-wide/16 v0, 0x1

    .line 12
    .line 13
    or-long/2addr p1, v0

    .line 14
    iput-wide p1, p0, Lq8/e6;->e0:J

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
    iput-object p2, p0, Lq8/F3;->Y:Lcom/apple/android/music/common/R0;

    .line 9
    .line 10
    monitor-enter p0

    .line 11
    :try_start_0
    iget-wide p1, p0, Lq8/e6;->e0:J

    .line 12
    .line 13
    const-wide/16 v2, 0x2

    .line 14
    .line 15
    or-long/2addr p1, v2

    .line 16
    iput-wide p1, p0, Lq8/e6;->e0:J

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
    const/16 v1, 0x1a4

    .line 30
    .line 31
    if-ne v1, p1, :cond_1

    .line 32
    .line 33
    check-cast p2, Lf8/g;

    .line 34
    .line 35
    iput-object p2, p0, Lq8/F3;->Z:Lf8/g;

    .line 36
    .line 37
    monitor-enter p0

    .line 38
    :try_start_2
    iget-wide p1, p0, Lq8/e6;->e0:J

    .line 39
    .line 40
    const-wide/16 v2, 0x4

    .line 41
    .line 42
    or-long/2addr p1, v2

    .line 43
    iput-wide p1, p0, Lq8/e6;->e0:J

    .line 44
    .line 45
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 46
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 47
    .line 48
    .line 49
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 50
    .line 51
    .line 52
    return v0

    .line 53
    :catchall_1
    move-exception p1

    .line 54
    :try_start_3
    monitor-exit p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 55
    throw p1

    .line 56
    :cond_1
    const/16 v1, 0x150

    .line 57
    .line 58
    if-ne v1, p1, :cond_2

    .line 59
    .line 60
    check-cast p2, Ljava/lang/Integer;

    .line 61
    .line 62
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 63
    .line 64
    .line 65
    move-result p1

    .line 66
    iput p1, p0, Lq8/F3;->a0:I

    .line 67
    .line 68
    monitor-enter p0

    .line 69
    :try_start_4
    iget-wide p1, p0, Lq8/e6;->e0:J

    .line 70
    .line 71
    const-wide/16 v2, 0x8

    .line 72
    .line 73
    or-long/2addr p1, v2

    .line 74
    iput-wide p1, p0, Lq8/e6;->e0:J

    .line 75
    .line 76
    monitor-exit p0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 77
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 78
    .line 79
    .line 80
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 81
    .line 82
    .line 83
    return v0

    .line 84
    :catchall_2
    move-exception p1

    .line 85
    :try_start_5
    monitor-exit p0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    .line 86
    throw p1

    .line 87
    :cond_2
    const/4 v1, 0x0

    .line 88
    const/16 v2, 0x5c

    .line 89
    .line 90
    if-ne v2, p1, :cond_3

    .line 91
    .line 92
    check-cast p2, Lcom/apple/android/music/model/PageModule;

    .line 93
    .line 94
    invoke-virtual {p0, v1, p2}, Landroidx/databinding/ViewDataBinding;->n0(ILandroidx/databinding/h;)V

    .line 95
    .line 96
    .line 97
    iput-object p2, p0, Lq8/F3;->X:Lcom/apple/android/music/model/PageModule;

    .line 98
    .line 99
    monitor-enter p0

    .line 100
    :try_start_6
    iget-wide p1, p0, Lq8/e6;->e0:J

    .line 101
    .line 102
    const-wide/16 v3, 0x1

    .line 103
    .line 104
    or-long/2addr p1, v3

    .line 105
    iput-wide p1, p0, Lq8/e6;->e0:J

    .line 106
    .line 107
    monitor-exit p0
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_3

    .line 108
    invoke-virtual {p0, v2}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 109
    .line 110
    .line 111
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 112
    .line 113
    .line 114
    return v0

    .line 115
    :catchall_3
    move-exception p1

    .line 116
    :try_start_7
    monitor-exit p0
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_3

    .line 117
    throw p1

    .line 118
    :cond_3
    return v1
.end method

.method public final l()V
    .locals 14

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-wide v0, p0, Lq8/e6;->e0:J

    .line 3
    .line 4
    const-wide/16 v2, 0x0

    .line 5
    .line 6
    iput-wide v2, p0, Lq8/e6;->e0:J

    .line 7
    .line 8
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 9
    iget-object v4, p0, Lq8/F3;->Y:Lcom/apple/android/music/common/R0;

    .line 10
    .line 11
    iget-object v8, p0, Lq8/F3;->Z:Lf8/g;

    .line 12
    .line 13
    iget v11, p0, Lq8/F3;->a0:I

    .line 14
    .line 15
    iget-object v7, p0, Lq8/F3;->X:Lcom/apple/android/music/model/PageModule;

    .line 16
    .line 17
    const-wide/16 v5, 0x12

    .line 18
    .line 19
    and-long/2addr v5, v0

    .line 20
    cmp-long v5, v5, v2

    .line 21
    .line 22
    const-wide/16 v9, 0x1d

    .line 23
    .line 24
    and-long/2addr v9, v0

    .line 25
    cmp-long v6, v9, v2

    .line 26
    .line 27
    const-wide/16 v9, 0x11

    .line 28
    .line 29
    if-eqz v6, :cond_0

    .line 30
    .line 31
    and-long v12, v0, v9

    .line 32
    .line 33
    cmp-long v12, v12, v2

    .line 34
    .line 35
    if-eqz v12, :cond_0

    .line 36
    .line 37
    if-eqz v7, :cond_0

    .line 38
    .line 39
    invoke-virtual {v7}, Lcom/apple/android/music/model/PageModule;->getBackgroundColor()I

    .line 40
    .line 41
    .line 42
    move-result v12

    .line 43
    goto :goto_0

    .line 44
    :cond_0
    const/4 v12, 0x0

    .line 45
    :goto_0
    if-eqz v5, :cond_1

    .line 46
    .line 47
    iget-object v5, p0, Lq8/e6;->b0:Lq8/J6;

    .line 48
    .line 49
    invoke-virtual {v5, v4}, Lq8/J6;->p0(Lcom/apple/android/music/common/R0;)V

    .line 50
    .line 51
    .line 52
    :cond_1
    and-long/2addr v0, v9

    .line 53
    cmp-long v0, v0, v2

    .line 54
    .line 55
    if-eqz v0, :cond_2

    .line 56
    .line 57
    iget-object v0, p0, Lq8/e6;->b0:Lq8/J6;

    .line 58
    .line 59
    invoke-virtual {v0, v7}, Lq8/J6;->o0(Lcom/apple/android/music/model/CollectionItemView;)V

    .line 60
    .line 61
    .line 62
    iget-object v0, p0, Lq8/e6;->c0:Landroid/widget/LinearLayout;

    .line 63
    .line 64
    new-instance v1, Landroid/graphics/drawable/ColorDrawable;

    .line 65
    .line 66
    invoke-direct {v1, v12}, Landroid/graphics/drawable/ColorDrawable;-><init>(I)V

    .line 67
    .line 68
    .line 69
    invoke-virtual {v0, v1}, Landroid/view/View;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 70
    .line 71
    .line 72
    iget-object v0, p0, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 73
    .line 74
    invoke-interface {v0}, Landroidx/databinding/f;->p()Lq8/W2;

    .line 75
    .line 76
    .line 77
    :cond_2
    if-eqz v6, :cond_3

    .line 78
    .line 79
    iget-object v0, p0, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 80
    .line 81
    move-object v5, v0

    .line 82
    check-cast v5, Lq8/w0;

    .line 83
    .line 84
    iget-object v6, p0, Lq8/e6;->d0:Lcom/apple/android/music/common/recyclerview/AbsolutePeekCarousel;

    .line 85
    .line 86
    const/4 v9, 0x0

    .line 87
    const/16 v10, 0x1a

    .line 88
    .line 89
    invoke-static/range {v5 .. v11}, Lq8/G0;->E(Lq8/w0;Landroidx/recyclerview/widget/RecyclerView;LZ6/f;Lf8/g;Landroidx/recyclerview/widget/RecyclerView$t;II)V

    .line 90
    .line 91
    .line 92
    :cond_3
    iget-object p0, p0, Lq8/e6;->b0:Lq8/J6;

    .line 93
    .line 94
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->m()V

    .line 95
    .line 96
    .line 97
    return-void

    .line 98
    :catchall_0
    move-exception v0

    .line 99
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 100
    throw v0
.end method

.method public final v()Z
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-wide v0, p0, Lq8/e6;->e0:J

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
    iget-object p0, p0, Lq8/e6;->b0:Lq8/J6;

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
    iput-wide v0, p0, Lq8/e6;->e0:J

    .line 5
    .line 6
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 7
    iget-object v0, p0, Lq8/e6;->b0:Lq8/J6;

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
