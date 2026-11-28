.class public final Lq8/b6;
.super Lq8/a6;
.source "MusicApp"


# static fields
.field public static final g0:Landroidx/databinding/ViewDataBinding$f;


# instance fields
.field public final c0:Landroid/widget/LinearLayout;

.field public final d0:Lq8/J6;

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
    sput-object v0, Lq8/b6;->g0:Landroidx/databinding/ViewDataBinding$f;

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
    sget-object v0, Lq8/b6;->g0:Landroidx/databinding/ViewDataBinding$f;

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
    iput-wide v3, p0, Lq8/b6;->f0:J

    .line 16
    .line 17
    const-class p1, Lq8/w0;

    .line 18
    .line 19
    invoke-virtual {p0, p1}, Landroidx/databinding/ViewDataBinding;->k(Ljava/lang/Class;)V

    .line 20
    .line 21
    .line 22
    const/4 p1, 0x0

    .line 23
    aget-object p1, v0, p1

    .line 24
    .line 25
    check-cast p1, Landroid/widget/LinearLayout;

    .line 26
    .line 27
    iput-object p1, p0, Lq8/b6;->c0:Landroid/widget/LinearLayout;

    .line 28
    .line 29
    invoke-virtual {p1, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 30
    .line 31
    .line 32
    const/4 p1, 0x2

    .line 33
    aget-object p1, v0, p1

    .line 34
    .line 35
    check-cast p1, Lq8/J6;

    .line 36
    .line 37
    iput-object p1, p0, Lq8/b6;->d0:Lq8/J6;

    .line 38
    .line 39
    if-eqz p1, :cond_0

    .line 40
    .line 41
    iput-object p0, p1, Landroidx/databinding/ViewDataBinding;->l:Landroidx/databinding/ViewDataBinding;

    .line 42
    .line 43
    :cond_0
    aget-object p1, v0, v1

    .line 44
    .line 45
    check-cast p1, Lcom/apple/android/music/common/recyclerview/AbsolutePeekCarousel;

    .line 46
    .line 47
    iput-object p1, p0, Lq8/b6;->e0:Lcom/apple/android/music/common/recyclerview/AbsolutePeekCarousel;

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
    invoke-virtual {p0}, Lq8/b6;->x()V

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
    iget-wide p1, p0, Lq8/b6;->f0:J

    .line 10
    .line 11
    const-wide/16 v0, 0x1

    .line 12
    .line 13
    or-long/2addr p1, v0

    .line 14
    iput-wide p1, p0, Lq8/b6;->f0:J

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
    const/16 v1, 0x1a4

    .line 3
    .line 4
    if-ne v1, p1, :cond_0

    .line 5
    .line 6
    check-cast p2, Lf8/g;

    .line 7
    .line 8
    iput-object p2, p0, Lq8/a6;->Z:Lf8/g;

    .line 9
    .line 10
    monitor-enter p0

    .line 11
    :try_start_0
    iget-wide p1, p0, Lq8/b6;->f0:J

    .line 12
    .line 13
    const-wide/16 v2, 0x2

    .line 14
    .line 15
    or-long/2addr p1, v2

    .line 16
    iput-wide p1, p0, Lq8/b6;->f0:J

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
    move-result p1

    .line 39
    iput p1, p0, Lq8/a6;->a0:I

    .line 40
    .line 41
    monitor-enter p0

    .line 42
    :try_start_2
    iget-wide p1, p0, Lq8/b6;->f0:J

    .line 43
    .line 44
    const-wide/16 v2, 0x4

    .line 45
    .line 46
    or-long/2addr p1, v2

    .line 47
    iput-wide p1, p0, Lq8/b6;->f0:J

    .line 48
    .line 49
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 50
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 51
    .line 52
    .line 53
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 54
    .line 55
    .line 56
    return v0

    .line 57
    :catchall_1
    move-exception p1

    .line 58
    :try_start_3
    monitor-exit p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 59
    throw p1

    .line 60
    :cond_1
    const/16 v1, 0x5f

    .line 61
    .line 62
    if-ne v1, p1, :cond_2

    .line 63
    .line 64
    check-cast p2, Lcom/apple/android/music/common/R0;

    .line 65
    .line 66
    iput-object p2, p0, Lq8/a6;->Y:Lcom/apple/android/music/common/R0;

    .line 67
    .line 68
    monitor-enter p0

    .line 69
    :try_start_4
    iget-wide p1, p0, Lq8/b6;->f0:J

    .line 70
    .line 71
    const-wide/16 v2, 0x8

    .line 72
    .line 73
    or-long/2addr p1, v2

    .line 74
    iput-wide p1, p0, Lq8/b6;->f0:J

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
    iput-object p2, p0, Lq8/a6;->X:Lcom/apple/android/music/model/PageModule;

    .line 98
    .line 99
    monitor-enter p0

    .line 100
    :try_start_6
    iget-wide p1, p0, Lq8/b6;->f0:J

    .line 101
    .line 102
    const-wide/16 v3, 0x1

    .line 103
    .line 104
    or-long/2addr p1, v3

    .line 105
    iput-wide p1, p0, Lq8/b6;->f0:J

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
    iput-object p2, p0, Lq8/a6;->b0:Landroidx/recyclerview/widget/RecyclerView$t;

    .line 125
    .line 126
    monitor-enter p0

    .line 127
    :try_start_8
    iget-wide p1, p0, Lq8/b6;->f0:J

    .line 128
    .line 129
    const-wide/16 v3, 0x10

    .line 130
    .line 131
    or-long/2addr p1, v3

    .line 132
    iput-wide p1, p0, Lq8/b6;->f0:J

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
    .locals 18

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v2, v1, Lq8/b6;->f0:J

    .line 5
    .line 6
    const-wide/16 v4, 0x0

    .line 7
    .line 8
    iput-wide v4, v1, Lq8/b6;->f0:J

    .line 9
    .line 10
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    iget-object v9, v1, Lq8/a6;->Z:Lf8/g;

    .line 12
    .line 13
    iget v12, v1, Lq8/a6;->a0:I

    .line 14
    .line 15
    iget-object v0, v1, Lq8/a6;->Y:Lcom/apple/android/music/common/R0;

    .line 16
    .line 17
    iget-object v8, v1, Lq8/a6;->X:Lcom/apple/android/music/model/PageModule;

    .line 18
    .line 19
    iget-object v10, v1, Lq8/a6;->b0:Landroidx/recyclerview/widget/RecyclerView$t;

    .line 20
    .line 21
    const-wide/16 v6, 0x37

    .line 22
    .line 23
    and-long v13, v2, v6

    .line 24
    .line 25
    cmp-long v11, v13, v4

    .line 26
    .line 27
    const-wide/16 v13, 0x21

    .line 28
    .line 29
    const/4 v15, 0x0

    .line 30
    if-eqz v11, :cond_4

    .line 31
    .line 32
    and-long v16, v2, v13

    .line 33
    .line 34
    cmp-long v11, v16, v4

    .line 35
    .line 36
    if-eqz v11, :cond_4

    .line 37
    .line 38
    if-eqz v8, :cond_0

    .line 39
    .line 40
    invoke-virtual {v8}, Lcom/apple/android/music/model/PageModule;->getHasExtraBackgroundColor()Z

    .line 41
    .line 42
    .line 43
    move-result v15

    .line 44
    :cond_0
    if-eqz v11, :cond_2

    .line 45
    .line 46
    if-eqz v15, :cond_1

    .line 47
    .line 48
    const-wide/16 v16, 0x80

    .line 49
    .line 50
    :goto_0
    or-long v2, v2, v16

    .line 51
    .line 52
    goto :goto_1

    .line 53
    :cond_1
    const-wide/16 v16, 0x40

    .line 54
    .line 55
    goto :goto_0

    .line 56
    :cond_2
    :goto_1
    iget-object v11, v1, Lq8/b6;->c0:Landroid/widget/LinearLayout;

    .line 57
    .line 58
    if-eqz v15, :cond_3

    .line 59
    .line 60
    const v15, 0x7f0603f0

    .line 61
    .line 62
    .line 63
    :goto_2
    invoke-static {v11, v15}, Landroidx/databinding/ViewDataBinding;->p(Landroid/view/View;I)I

    .line 64
    .line 65
    .line 66
    move-result v11

    .line 67
    move v15, v11

    .line 68
    goto :goto_3

    .line 69
    :cond_3
    const v15, 0x7f060031

    .line 70
    .line 71
    .line 72
    goto :goto_2

    .line 73
    :cond_4
    :goto_3
    const-wide/16 v16, 0x28

    .line 74
    .line 75
    and-long v16, v2, v16

    .line 76
    .line 77
    cmp-long v11, v16, v4

    .line 78
    .line 79
    and-long/2addr v13, v2

    .line 80
    cmp-long v13, v13, v4

    .line 81
    .line 82
    if-eqz v13, :cond_5

    .line 83
    .line 84
    iget-object v13, v1, Lq8/b6;->c0:Landroid/widget/LinearLayout;

    .line 85
    .line 86
    new-instance v14, Landroid/graphics/drawable/ColorDrawable;

    .line 87
    .line 88
    invoke-direct {v14, v15}, Landroid/graphics/drawable/ColorDrawable;-><init>(I)V

    .line 89
    .line 90
    .line 91
    invoke-virtual {v13, v14}, Landroid/view/View;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 92
    .line 93
    .line 94
    iget-object v13, v1, Lq8/b6;->d0:Lq8/J6;

    .line 95
    .line 96
    invoke-virtual {v13, v8}, Lq8/J6;->o0(Lcom/apple/android/music/model/CollectionItemView;)V

    .line 97
    .line 98
    .line 99
    iget-object v13, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 100
    .line 101
    invoke-interface {v13}, Landroidx/databinding/f;->p()Lq8/W2;

    .line 102
    .line 103
    .line 104
    :cond_5
    if-eqz v11, :cond_6

    .line 105
    .line 106
    iget-object v11, v1, Lq8/b6;->d0:Lq8/J6;

    .line 107
    .line 108
    invoke-virtual {v11, v0}, Lq8/J6;->p0(Lcom/apple/android/music/common/R0;)V

    .line 109
    .line 110
    .line 111
    :cond_6
    const-wide/16 v13, 0x24

    .line 112
    .line 113
    and-long/2addr v13, v2

    .line 114
    cmp-long v0, v13, v4

    .line 115
    .line 116
    if-eqz v0, :cond_7

    .line 117
    .line 118
    iget-object v0, v1, Lq8/b6;->d0:Lq8/J6;

    .line 119
    .line 120
    invoke-virtual {v0, v12}, Lq8/J6;->setPosition(I)V

    .line 121
    .line 122
    .line 123
    :cond_7
    and-long/2addr v2, v6

    .line 124
    cmp-long v0, v2, v4

    .line 125
    .line 126
    if-eqz v0, :cond_8

    .line 127
    .line 128
    iget-object v0, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 129
    .line 130
    move-object v6, v0

    .line 131
    check-cast v6, Lq8/w0;

    .line 132
    .line 133
    iget-object v7, v1, Lq8/b6;->e0:Lcom/apple/android/music/common/recyclerview/AbsolutePeekCarousel;

    .line 134
    .line 135
    const/4 v11, 0x1

    .line 136
    invoke-static/range {v6 .. v12}, Lq8/G0;->E(Lq8/w0;Landroidx/recyclerview/widget/RecyclerView;LZ6/f;Lf8/g;Landroidx/recyclerview/widget/RecyclerView$t;II)V

    .line 137
    .line 138
    .line 139
    :cond_8
    iget-object v0, v1, Lq8/b6;->d0:Lq8/J6;

    .line 140
    .line 141
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->m()V

    .line 142
    .line 143
    .line 144
    return-void

    .line 145
    :catchall_0
    move-exception v0

    .line 146
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 147
    throw v0
.end method

.method public final v()Z
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-wide v0, p0, Lq8/b6;->f0:J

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
    iget-object p0, p0, Lq8/b6;->d0:Lq8/J6;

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
    iput-wide v0, p0, Lq8/b6;->f0:J

    .line 5
    .line 6
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 7
    iget-object v0, p0, Lq8/b6;->d0:Lq8/J6;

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
