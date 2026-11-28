.class public final Lq8/f6;
.super Lq8/F3;
.source "MusicApp"


# static fields
.field public static final f0:Landroidx/databinding/ViewDataBinding$f;


# instance fields
.field public final b0:Landroid/widget/LinearLayout;

.field public final c0:Lq8/J6;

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
    sput-object v0, Lq8/f6;->f0:Landroidx/databinding/ViewDataBinding$f;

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
    sget-object v0, Lq8/f6;->f0:Landroidx/databinding/ViewDataBinding$f;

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
    iput-wide v3, p0, Lq8/f6;->e0:J

    .line 16
    .line 17
    const/4 p1, 0x0

    .line 18
    aget-object p1, v0, p1

    .line 19
    .line 20
    check-cast p1, Landroid/widget/LinearLayout;

    .line 21
    .line 22
    iput-object p1, p0, Lq8/f6;->b0:Landroid/widget/LinearLayout;

    .line 23
    .line 24
    invoke-virtual {p1, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 25
    .line 26
    .line 27
    const/4 p1, 0x2

    .line 28
    aget-object p1, v0, p1

    .line 29
    .line 30
    check-cast p1, Lq8/J6;

    .line 31
    .line 32
    iput-object p1, p0, Lq8/f6;->c0:Lq8/J6;

    .line 33
    .line 34
    if-eqz p1, :cond_0

    .line 35
    .line 36
    iput-object p0, p1, Landroidx/databinding/ViewDataBinding;->l:Landroidx/databinding/ViewDataBinding;

    .line 37
    .line 38
    :cond_0
    aget-object p1, v0, v1

    .line 39
    .line 40
    check-cast p1, Lcom/apple/android/music/common/recyclerview/AbsolutePeekCarousel;

    .line 41
    .line 42
    iput-object p1, p0, Lq8/f6;->d0:Lcom/apple/android/music/common/recyclerview/AbsolutePeekCarousel;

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
    invoke-virtual {p0}, Lq8/f6;->x()V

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
    iget-wide p1, p0, Lq8/f6;->e0:J

    .line 10
    .line 11
    const-wide/16 v0, 0x1

    .line 12
    .line 13
    or-long/2addr p1, v0

    .line 14
    iput-wide p1, p0, Lq8/f6;->e0:J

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
    iget-wide p1, p0, Lq8/f6;->e0:J

    .line 12
    .line 13
    const-wide/16 v2, 0x2

    .line 14
    .line 15
    or-long/2addr p1, v2

    .line 16
    iput-wide p1, p0, Lq8/f6;->e0:J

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
    iget-wide p1, p0, Lq8/f6;->e0:J

    .line 39
    .line 40
    const-wide/16 v2, 0x4

    .line 41
    .line 42
    or-long/2addr p1, v2

    .line 43
    iput-wide p1, p0, Lq8/f6;->e0:J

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
    iget-wide p1, p0, Lq8/f6;->e0:J

    .line 70
    .line 71
    const-wide/16 v2, 0x8

    .line 72
    .line 73
    or-long/2addr p1, v2

    .line 74
    iput-wide p1, p0, Lq8/f6;->e0:J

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
    iget-wide p1, p0, Lq8/f6;->e0:J

    .line 101
    .line 102
    const-wide/16 v3, 0x1

    .line 103
    .line 104
    or-long/2addr p1, v3

    .line 105
    iput-wide p1, p0, Lq8/f6;->e0:J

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
    .locals 17

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v2, v1, Lq8/f6;->e0:J

    .line 5
    .line 6
    const-wide/16 v4, 0x0

    .line 7
    .line 8
    iput-wide v4, v1, Lq8/f6;->e0:J

    .line 9
    .line 10
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    iget-object v0, v1, Lq8/F3;->Y:Lcom/apple/android/music/common/R0;

    .line 12
    .line 13
    iget-object v9, v1, Lq8/F3;->Z:Lf8/g;

    .line 14
    .line 15
    iget v12, v1, Lq8/F3;->a0:I

    .line 16
    .line 17
    iget-object v8, v1, Lq8/F3;->X:Lcom/apple/android/music/model/PageModule;

    .line 18
    .line 19
    const-wide/16 v6, 0x1d

    .line 20
    .line 21
    and-long v10, v2, v6

    .line 22
    .line 23
    cmp-long v10, v10, v4

    .line 24
    .line 25
    const-wide/16 v13, 0x11

    .line 26
    .line 27
    const/4 v11, 0x0

    .line 28
    if-eqz v10, :cond_4

    .line 29
    .line 30
    and-long v15, v2, v13

    .line 31
    .line 32
    cmp-long v10, v15, v4

    .line 33
    .line 34
    if-eqz v10, :cond_4

    .line 35
    .line 36
    if-eqz v8, :cond_0

    .line 37
    .line 38
    invoke-virtual {v8}, Lcom/apple/android/music/model/PageModule;->getHasExtraBackgroundColor()Z

    .line 39
    .line 40
    .line 41
    move-result v11

    .line 42
    :cond_0
    if-eqz v10, :cond_2

    .line 43
    .line 44
    if-eqz v11, :cond_1

    .line 45
    .line 46
    const-wide/16 v15, 0x40

    .line 47
    .line 48
    :goto_0
    or-long/2addr v2, v15

    .line 49
    goto :goto_1

    .line 50
    :cond_1
    const-wide/16 v15, 0x20

    .line 51
    .line 52
    goto :goto_0

    .line 53
    :cond_2
    :goto_1
    iget-object v10, v1, Lq8/f6;->b0:Landroid/widget/LinearLayout;

    .line 54
    .line 55
    if-eqz v11, :cond_3

    .line 56
    .line 57
    const v11, 0x7f0603f0

    .line 58
    .line 59
    .line 60
    :goto_2
    invoke-static {v10, v11}, Landroidx/databinding/ViewDataBinding;->p(Landroid/view/View;I)I

    .line 61
    .line 62
    .line 63
    move-result v10

    .line 64
    move v11, v10

    .line 65
    goto :goto_3

    .line 66
    :cond_3
    const v11, 0x7f060031

    .line 67
    .line 68
    .line 69
    goto :goto_2

    .line 70
    :cond_4
    :goto_3
    and-long/2addr v13, v2

    .line 71
    cmp-long v10, v13, v4

    .line 72
    .line 73
    if-eqz v10, :cond_5

    .line 74
    .line 75
    iget-object v10, v1, Lq8/f6;->b0:Landroid/widget/LinearLayout;

    .line 76
    .line 77
    new-instance v13, Landroid/graphics/drawable/ColorDrawable;

    .line 78
    .line 79
    invoke-direct {v13, v11}, Landroid/graphics/drawable/ColorDrawable;-><init>(I)V

    .line 80
    .line 81
    .line 82
    invoke-virtual {v10, v13}, Landroid/view/View;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 83
    .line 84
    .line 85
    iget-object v10, v1, Lq8/f6;->c0:Lq8/J6;

    .line 86
    .line 87
    invoke-virtual {v10, v8}, Lq8/J6;->o0(Lcom/apple/android/music/model/CollectionItemView;)V

    .line 88
    .line 89
    .line 90
    :cond_5
    const-wide/16 v10, 0x12

    .line 91
    .line 92
    and-long/2addr v10, v2

    .line 93
    cmp-long v10, v10, v4

    .line 94
    .line 95
    if-eqz v10, :cond_6

    .line 96
    .line 97
    iget-object v10, v1, Lq8/f6;->c0:Lq8/J6;

    .line 98
    .line 99
    invoke-virtual {v10, v0}, Lq8/J6;->p0(Lcom/apple/android/music/common/R0;)V

    .line 100
    .line 101
    .line 102
    :cond_6
    and-long/2addr v2, v6

    .line 103
    cmp-long v0, v2, v4

    .line 104
    .line 105
    if-eqz v0, :cond_7

    .line 106
    .line 107
    iget-object v0, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 108
    .line 109
    move-object v6, v0

    .line 110
    check-cast v6, Lq8/w0;

    .line 111
    .line 112
    iget-object v7, v1, Lq8/f6;->d0:Lcom/apple/android/music/common/recyclerview/AbsolutePeekCarousel;

    .line 113
    .line 114
    const/4 v10, 0x0

    .line 115
    const/16 v11, 0x1c

    .line 116
    .line 117
    invoke-static/range {v6 .. v12}, Lq8/G0;->E(Lq8/w0;Landroidx/recyclerview/widget/RecyclerView;LZ6/f;Lf8/g;Landroidx/recyclerview/widget/RecyclerView$t;II)V

    .line 118
    .line 119
    .line 120
    :cond_7
    iget-object v0, v1, Lq8/f6;->c0:Lq8/J6;

    .line 121
    .line 122
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->m()V

    .line 123
    .line 124
    .line 125
    return-void

    .line 126
    :catchall_0
    move-exception v0

    .line 127
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 128
    throw v0
.end method

.method public final v()Z
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-wide v0, p0, Lq8/f6;->e0:J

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
    iget-object p0, p0, Lq8/f6;->c0:Lq8/J6;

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
    iput-wide v0, p0, Lq8/f6;->e0:J

    .line 5
    .line 6
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 7
    iget-object v0, p0, Lq8/f6;->c0:Lq8/J6;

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
