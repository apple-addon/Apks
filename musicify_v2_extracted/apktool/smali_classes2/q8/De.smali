.class public final Lq8/De;
.super Lq8/Ce;
.source "MusicApp"


# static fields
.field public static final g0:Landroidx/databinding/ViewDataBinding$f;


# instance fields
.field public final c0:Lq8/J6;

.field public final d0:Landroid/widget/LinearLayout;

.field public final e0:Lcom/apple/android/music/common/recyclerview/AbsolutePeekCarousel;

.field public f0:J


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
    sput-object v0, Lq8/De;->g0:Landroidx/databinding/ViewDataBinding$f;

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
    sget-object v0, Lq8/De;->g0:Landroidx/databinding/ViewDataBinding$f;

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
    iput-wide v3, p0, Lq8/De;->f0:J

    .line 16
    .line 17
    const/4 p1, 0x2

    .line 18
    aget-object p1, v0, p1

    .line 19
    .line 20
    check-cast p1, Lq8/J6;

    .line 21
    .line 22
    iput-object p1, p0, Lq8/De;->c0:Lq8/J6;

    .line 23
    .line 24
    if-eqz p1, :cond_0

    .line 25
    .line 26
    iput-object p0, p1, Landroidx/databinding/ViewDataBinding;->l:Landroidx/databinding/ViewDataBinding;

    .line 27
    .line 28
    :cond_0
    const/4 p1, 0x0

    .line 29
    aget-object p1, v0, p1

    .line 30
    .line 31
    check-cast p1, Landroid/widget/LinearLayout;

    .line 32
    .line 33
    iput-object p1, p0, Lq8/De;->d0:Landroid/widget/LinearLayout;

    .line 34
    .line 35
    invoke-virtual {p1, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 36
    .line 37
    .line 38
    aget-object p1, v0, v1

    .line 39
    .line 40
    check-cast p1, Lcom/apple/android/music/common/recyclerview/AbsolutePeekCarousel;

    .line 41
    .line 42
    iput-object p1, p0, Lq8/De;->e0:Lcom/apple/android/music/common/recyclerview/AbsolutePeekCarousel;

    .line 43
    .line 44
    invoke-virtual {p1, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 45
    .line 46
    .line 47
    const p1, 0x7f0a02dc

    .line 48
    .line 49
    .line 50
    invoke-virtual {p2, p1, p0}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    invoke-virtual {p0}, Lq8/De;->x()V

    .line 54
    .line 55
    .line 56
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
    iget-wide p1, p0, Lq8/De;->f0:J

    .line 10
    .line 11
    const-wide/16 v0, 0x1

    .line 12
    .line 13
    or-long/2addr p1, v0

    .line 14
    iput-wide p1, p0, Lq8/De;->f0:J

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
    iput-object p2, p0, Lq8/Ce;->Y:Lcom/apple/android/music/common/R0;

    .line 9
    .line 10
    monitor-enter p0

    .line 11
    :try_start_0
    iget-wide p1, p0, Lq8/De;->f0:J

    .line 12
    .line 13
    const-wide/16 v2, 0x2

    .line 14
    .line 15
    or-long/2addr p1, v2

    .line 16
    iput-wide p1, p0, Lq8/De;->f0:J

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
    iput-object p2, p0, Lq8/Ce;->Z:Lf8/g;

    .line 36
    .line 37
    monitor-enter p0

    .line 38
    :try_start_2
    iget-wide p1, p0, Lq8/De;->f0:J

    .line 39
    .line 40
    const-wide/16 v2, 0x4

    .line 41
    .line 42
    or-long/2addr p1, v2

    .line 43
    iput-wide p1, p0, Lq8/De;->f0:J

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
    iput p1, p0, Lq8/Ce;->a0:I

    .line 67
    .line 68
    monitor-enter p0

    .line 69
    :try_start_4
    iget-wide p1, p0, Lq8/De;->f0:J

    .line 70
    .line 71
    const-wide/16 v2, 0x8

    .line 72
    .line 73
    or-long/2addr p1, v2

    .line 74
    iput-wide p1, p0, Lq8/De;->f0:J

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
    iput-object p2, p0, Lq8/Ce;->X:Lcom/apple/android/music/model/PageModule;

    .line 98
    .line 99
    monitor-enter p0

    .line 100
    :try_start_6
    iget-wide p1, p0, Lq8/De;->f0:J

    .line 101
    .line 102
    const-wide/16 v3, 0x1

    .line 103
    .line 104
    or-long/2addr p1, v3

    .line 105
    iput-wide p1, p0, Lq8/De;->f0:J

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
    const/16 v2, 0x165

    .line 119
    .line 120
    if-ne v2, p1, :cond_4

    .line 121
    .line 122
    check-cast p2, Landroidx/recyclerview/widget/RecyclerView$t;

    .line 123
    .line 124
    iput-object p2, p0, Lq8/Ce;->b0:Landroidx/recyclerview/widget/RecyclerView$t;

    .line 125
    .line 126
    monitor-enter p0

    .line 127
    :try_start_8
    iget-wide p1, p0, Lq8/De;->f0:J

    .line 128
    .line 129
    const-wide/16 v3, 0x10

    .line 130
    .line 131
    or-long/2addr p1, v3

    .line 132
    iput-wide p1, p0, Lq8/De;->f0:J

    .line 133
    .line 134
    monitor-exit p0
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_4

    .line 135
    invoke-virtual {p0, v2}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 136
    .line 137
    .line 138
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 139
    .line 140
    .line 141
    return v0

    .line 142
    :catchall_4
    move-exception p1

    .line 143
    :try_start_9
    monitor-exit p0
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_4

    .line 144
    throw p1

    .line 145
    :cond_4
    return v1
.end method

.method public final l()V
    .locals 17

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v2, v1, Lq8/De;->f0:J

    .line 5
    .line 6
    const-wide/16 v4, 0x0

    .line 7
    .line 8
    iput-wide v4, v1, Lq8/De;->f0:J

    .line 9
    .line 10
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    iget-object v0, v1, Lq8/Ce;->Y:Lcom/apple/android/music/common/R0;

    .line 12
    .line 13
    iget-object v9, v1, Lq8/Ce;->Z:Lf8/g;

    .line 14
    .line 15
    iget v12, v1, Lq8/Ce;->a0:I

    .line 16
    .line 17
    iget-object v8, v1, Lq8/Ce;->X:Lcom/apple/android/music/model/PageModule;

    .line 18
    .line 19
    iget-object v10, v1, Lq8/Ce;->b0:Landroidx/recyclerview/widget/RecyclerView$t;

    .line 20
    .line 21
    const-wide/16 v6, 0x22

    .line 22
    .line 23
    and-long/2addr v6, v2

    .line 24
    cmp-long v6, v6, v4

    .line 25
    .line 26
    const-wide/16 v13, 0x3d

    .line 27
    .line 28
    and-long/2addr v13, v2

    .line 29
    cmp-long v7, v13, v4

    .line 30
    .line 31
    const-wide/16 v13, 0x21

    .line 32
    .line 33
    if-eqz v7, :cond_0

    .line 34
    .line 35
    and-long v15, v2, v13

    .line 36
    .line 37
    cmp-long v11, v15, v4

    .line 38
    .line 39
    if-eqz v11, :cond_0

    .line 40
    .line 41
    if-eqz v8, :cond_0

    .line 42
    .line 43
    invoke-virtual {v8}, Lcom/apple/android/music/model/PageModule;->getBackgroundColor()I

    .line 44
    .line 45
    .line 46
    move-result v11

    .line 47
    goto :goto_0

    .line 48
    :cond_0
    const/4 v11, 0x0

    .line 49
    :goto_0
    if-eqz v6, :cond_1

    .line 50
    .line 51
    iget-object v6, v1, Lq8/De;->c0:Lq8/J6;

    .line 52
    .line 53
    invoke-virtual {v6, v0}, Lq8/J6;->p0(Lcom/apple/android/music/common/R0;)V

    .line 54
    .line 55
    .line 56
    :cond_1
    and-long/2addr v2, v13

    .line 57
    cmp-long v0, v2, v4

    .line 58
    .line 59
    if-eqz v0, :cond_2

    .line 60
    .line 61
    iget-object v0, v1, Lq8/De;->c0:Lq8/J6;

    .line 62
    .line 63
    invoke-virtual {v0, v8}, Lq8/J6;->o0(Lcom/apple/android/music/model/CollectionItemView;)V

    .line 64
    .line 65
    .line 66
    iget-object v0, v1, Lq8/De;->d0:Landroid/widget/LinearLayout;

    .line 67
    .line 68
    new-instance v2, Landroid/graphics/drawable/ColorDrawable;

    .line 69
    .line 70
    invoke-direct {v2, v11}, Landroid/graphics/drawable/ColorDrawable;-><init>(I)V

    .line 71
    .line 72
    .line 73
    invoke-virtual {v0, v2}, Landroid/view/View;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 74
    .line 75
    .line 76
    :cond_2
    if-eqz v7, :cond_3

    .line 77
    .line 78
    iget-object v0, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 79
    .line 80
    move-object v6, v0

    .line 81
    check-cast v6, Lq8/w0;

    .line 82
    .line 83
    iget-object v7, v1, Lq8/De;->e0:Lcom/apple/android/music/common/recyclerview/AbsolutePeekCarousel;

    .line 84
    .line 85
    const/4 v11, 0x6

    .line 86
    invoke-static/range {v6 .. v12}, Lq8/G0;->E(Lq8/w0;Landroidx/recyclerview/widget/RecyclerView;LZ6/f;Lf8/g;Landroidx/recyclerview/widget/RecyclerView$t;II)V

    .line 87
    .line 88
    .line 89
    :cond_3
    iget-object v0, v1, Lq8/De;->c0:Lq8/J6;

    .line 90
    .line 91
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->m()V

    .line 92
    .line 93
    .line 94
    return-void

    .line 95
    :catchall_0
    move-exception v0

    .line 96
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 97
    throw v0
.end method

.method public final v()Z
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-wide v0, p0, Lq8/De;->f0:J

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
    iget-object p0, p0, Lq8/De;->c0:Lq8/J6;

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
    const-wide/16 v0, 0x20

    .line 3
    .line 4
    :try_start_0
    iput-wide v0, p0, Lq8/De;->f0:J

    .line 5
    .line 6
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 7
    iget-object v0, p0, Lq8/De;->c0:Lq8/J6;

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
