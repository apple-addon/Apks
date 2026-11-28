.class public final Lq8/r8;
.super Lq8/E1;
.source "MusicApp"


# static fields
.field public static final f0:Landroidx/databinding/ViewDataBinding$f;


# instance fields
.field public final c0:Lq8/p1;

.field public final d0:Lcom/apple/android/music/common/views/CustomTextView;

.field public e0:J


# direct methods
.method static constructor <clinit>()V
    .locals 5

    .line 1
    new-instance v0, Landroidx/databinding/ViewDataBinding$f;

    .line 2
    .line 3
    const/4 v1, 0x5

    .line 4
    invoke-direct {v0, v1}, Landroidx/databinding/ViewDataBinding$f;-><init>(I)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lq8/r8;->f0:Landroidx/databinding/ViewDataBinding$f;

    .line 8
    .line 9
    const-string v1, "button_group_play_shuffle"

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
    const v3, 0x7f0d015c

    .line 21
    .line 22
    .line 23
    filled-new-array {v3}, [I

    .line 24
    .line 25
    .line 26
    move-result-object v3

    .line 27
    const/4 v4, 0x1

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
    sget-object v0, Lq8/r8;->f0:Landroidx/databinding/ViewDataBinding$f;

    .line 2
    .line 3
    const/4 v1, 0x5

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
    check-cast v1, Landroid/widget/LinearLayout;

    .line 13
    .line 14
    const/4 v3, 0x3

    .line 15
    aget-object v3, v0, v3

    .line 16
    .line 17
    check-cast v3, Landroid/view/View;

    .line 18
    .line 19
    invoke-direct {p0, p1, p2, v1, v3}, Lq8/E1;-><init>(Landroidx/databinding/f;Landroid/view/View;Landroid/view/View;Landroid/view/View;)V

    .line 20
    .line 21
    .line 22
    const-wide/16 v3, -0x1

    .line 23
    .line 24
    iput-wide v3, p0, Lq8/r8;->e0:J

    .line 25
    .line 26
    const-class p1, Lq8/w0;

    .line 27
    .line 28
    invoke-virtual {p0, p1}, Landroidx/databinding/ViewDataBinding;->k(Ljava/lang/Class;)V

    .line 29
    .line 30
    .line 31
    iget-object p1, p0, Lq8/E1;->X:Landroid/view/View;

    .line 32
    .line 33
    check-cast p1, Landroid/widget/LinearLayout;

    .line 34
    .line 35
    invoke-virtual {p1, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 36
    .line 37
    .line 38
    const/4 p1, 0x1

    .line 39
    aget-object p1, v0, p1

    .line 40
    .line 41
    check-cast p1, Landroid/widget/FrameLayout;

    .line 42
    .line 43
    invoke-virtual {p1, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 44
    .line 45
    .line 46
    const/4 p1, 0x4

    .line 47
    aget-object p1, v0, p1

    .line 48
    .line 49
    check-cast p1, Lq8/p1;

    .line 50
    .line 51
    iput-object p1, p0, Lq8/r8;->c0:Lq8/p1;

    .line 52
    .line 53
    if-eqz p1, :cond_0

    .line 54
    .line 55
    iput-object p0, p1, Landroidx/databinding/ViewDataBinding;->l:Landroidx/databinding/ViewDataBinding;

    .line 56
    .line 57
    :cond_0
    const/4 p1, 0x2

    .line 58
    aget-object p1, v0, p1

    .line 59
    .line 60
    check-cast p1, Lcom/apple/android/music/common/views/CustomTextView;

    .line 61
    .line 62
    iput-object p1, p0, Lq8/r8;->d0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 63
    .line 64
    invoke-virtual {p1, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 65
    .line 66
    .line 67
    iget-object p1, p0, Lq8/E1;->a0:Landroid/view/View;

    .line 68
    .line 69
    invoke-virtual {p1, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 70
    .line 71
    .line 72
    const p1, 0x7f0a02dc

    .line 73
    .line 74
    .line 75
    invoke-virtual {p2, p1, p0}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 76
    .line 77
    .line 78
    invoke-virtual {p0}, Lq8/r8;->x()V

    .line 79
    .line 80
    .line 81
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
    check-cast p3, Lcom/apple/android/music/model/CommonHeaderCollectionItem;

    .line 5
    .line 6
    if-nez p2, :cond_1

    .line 7
    .line 8
    monitor-enter p0

    .line 9
    :try_start_0
    iget-wide p1, p0, Lq8/r8;->e0:J

    .line 10
    .line 11
    const-wide/16 v0, 0x1

    .line 12
    .line 13
    or-long/2addr p1, v0

    .line 14
    iput-wide p1, p0, Lq8/r8;->e0:J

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
    const/16 v1, 0x150

    .line 3
    .line 4
    if-ne v1, p1, :cond_0

    .line 5
    .line 6
    check-cast p2, Ljava/lang/Integer;

    .line 7
    .line 8
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    iput p1, p0, Lq8/E1;->Z:I

    .line 13
    .line 14
    monitor-enter p0

    .line 15
    :try_start_0
    iget-wide p1, p0, Lq8/r8;->e0:J

    .line 16
    .line 17
    const-wide/16 v2, 0x2

    .line 18
    .line 19
    or-long/2addr p1, v2

    .line 20
    iput-wide p1, p0, Lq8/r8;->e0:J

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
    const/16 v1, 0x5f

    .line 34
    .line 35
    if-ne v1, p1, :cond_1

    .line 36
    .line 37
    check-cast p2, Lcom/apple/android/music/common/R0;

    .line 38
    .line 39
    iput-object p2, p0, Lq8/E1;->Y:Ljava/lang/Object;

    .line 40
    .line 41
    monitor-enter p0

    .line 42
    :try_start_2
    iget-wide p1, p0, Lq8/r8;->e0:J

    .line 43
    .line 44
    const-wide/16 v2, 0x4

    .line 45
    .line 46
    or-long/2addr p1, v2

    .line 47
    iput-wide p1, p0, Lq8/r8;->e0:J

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
    const/4 v1, 0x0

    .line 61
    const/16 v2, 0x5c

    .line 62
    .line 63
    if-ne v2, p1, :cond_2

    .line 64
    .line 65
    check-cast p2, Lcom/apple/android/music/model/CommonHeaderCollectionItem;

    .line 66
    .line 67
    invoke-virtual {p0, v1, p2}, Landroidx/databinding/ViewDataBinding;->n0(ILandroidx/databinding/h;)V

    .line 68
    .line 69
    .line 70
    iput-object p2, p0, Lq8/E1;->b0:Ljava/lang/Object;

    .line 71
    .line 72
    monitor-enter p0

    .line 73
    :try_start_4
    iget-wide p1, p0, Lq8/r8;->e0:J

    .line 74
    .line 75
    const-wide/16 v3, 0x1

    .line 76
    .line 77
    or-long/2addr p1, v3

    .line 78
    iput-wide p1, p0, Lq8/r8;->e0:J

    .line 79
    .line 80
    monitor-exit p0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 81
    invoke-virtual {p0, v2}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 82
    .line 83
    .line 84
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 85
    .line 86
    .line 87
    return v0

    .line 88
    :catchall_2
    move-exception p1

    .line 89
    :try_start_5
    monitor-exit p0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    .line 90
    throw p1

    .line 91
    :cond_2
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
    iget-wide v2, v1, Lq8/r8;->e0:J

    .line 5
    .line 6
    const-wide/16 v4, 0x0

    .line 7
    .line 8
    iput-wide v4, v1, Lq8/r8;->e0:J

    .line 9
    .line 10
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    iget v0, v1, Lq8/E1;->Z:I

    .line 12
    .line 13
    iget-object v6, v1, Lq8/E1;->Y:Ljava/lang/Object;

    .line 14
    .line 15
    check-cast v6, Lcom/apple/android/music/common/R0;

    .line 16
    .line 17
    iget-object v7, v1, Lq8/E1;->b0:Ljava/lang/Object;

    .line 18
    .line 19
    check-cast v7, Lcom/apple/android/music/model/CommonHeaderCollectionItem;

    .line 20
    .line 21
    const-wide/16 v8, 0xb

    .line 22
    .line 23
    and-long v10, v2, v8

    .line 24
    .line 25
    cmp-long v10, v10, v4

    .line 26
    .line 27
    const-wide/16 v11, 0x9

    .line 28
    .line 29
    const/4 v13, 0x0

    .line 30
    const/4 v14, 0x0

    .line 31
    if-eqz v10, :cond_4

    .line 32
    .line 33
    and-long v15, v2, v11

    .line 34
    .line 35
    cmp-long v10, v15, v4

    .line 36
    .line 37
    if-eqz v10, :cond_4

    .line 38
    .line 39
    if-eqz v7, :cond_0

    .line 40
    .line 41
    invoke-virtual {v7}, Lcom/apple/android/music/model/CommonHeaderCollectionItem;->isShowPlayShuffle()Z

    .line 42
    .line 43
    .line 44
    move-result v14

    .line 45
    invoke-virtual {v7}, Lcom/apple/android/music/model/CommonHeaderCollectionItem;->getSubTitle()Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v15

    .line 49
    goto :goto_0

    .line 50
    :cond_0
    move-object v15, v14

    .line 51
    move v14, v13

    .line 52
    :goto_0
    if-eqz v10, :cond_2

    .line 53
    .line 54
    if-eqz v14, :cond_1

    .line 55
    .line 56
    const-wide/16 v16, 0x20

    .line 57
    .line 58
    :goto_1
    or-long v2, v2, v16

    .line 59
    .line 60
    goto :goto_2

    .line 61
    :cond_1
    const-wide/16 v16, 0x10

    .line 62
    .line 63
    goto :goto_1

    .line 64
    :cond_2
    :goto_2
    if-eqz v14, :cond_3

    .line 65
    .line 66
    goto :goto_3

    .line 67
    :cond_3
    const/16 v13, 0x8

    .line 68
    .line 69
    :goto_3
    move-object v14, v15

    .line 70
    :cond_4
    const-wide/16 v15, 0xc

    .line 71
    .line 72
    and-long/2addr v15, v2

    .line 73
    cmp-long v10, v15, v4

    .line 74
    .line 75
    if-eqz v10, :cond_5

    .line 76
    .line 77
    iget-object v10, v1, Lq8/r8;->c0:Lq8/p1;

    .line 78
    .line 79
    invoke-virtual {v10, v6}, Lq8/p1;->o0(Lcom/apple/android/music/common/R0;)V

    .line 80
    .line 81
    .line 82
    :cond_5
    const-wide/16 v15, 0xa

    .line 83
    .line 84
    and-long/2addr v15, v2

    .line 85
    cmp-long v6, v15, v4

    .line 86
    .line 87
    if-eqz v6, :cond_6

    .line 88
    .line 89
    iget-object v6, v1, Lq8/r8;->c0:Lq8/p1;

    .line 90
    .line 91
    invoke-virtual {v6, v0}, Lq8/p1;->setPosition(I)V

    .line 92
    .line 93
    .line 94
    :cond_6
    and-long v10, v2, v11

    .line 95
    .line 96
    cmp-long v6, v10, v4

    .line 97
    .line 98
    if-eqz v6, :cond_7

    .line 99
    .line 100
    iget-object v6, v1, Lq8/r8;->c0:Lq8/p1;

    .line 101
    .line 102
    iget-object v6, v6, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 103
    .line 104
    invoke-virtual {v6, v13}, Landroid/view/View;->setVisibility(I)V

    .line 105
    .line 106
    .line 107
    iget-object v6, v1, Lq8/r8;->d0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 108
    .line 109
    invoke-static {v6, v14}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 110
    .line 111
    .line 112
    sget v6, Landroidx/databinding/ViewDataBinding;->L:I

    .line 113
    .line 114
    const/4 v10, 0x4

    .line 115
    if-lt v6, v10, :cond_7

    .line 116
    .line 117
    iget-object v6, v1, Lq8/r8;->d0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 118
    .line 119
    invoke-virtual {v6, v14}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 120
    .line 121
    .line 122
    :cond_7
    and-long/2addr v2, v8

    .line 123
    cmp-long v2, v2, v4

    .line 124
    .line 125
    if-eqz v2, :cond_8

    .line 126
    .line 127
    iget-object v2, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 128
    .line 129
    invoke-interface {v2}, Landroidx/databinding/f;->p()Lq8/W2;

    .line 130
    .line 131
    .line 132
    move-result-object v2

    .line 133
    iget-object v3, v1, Lq8/E1;->a0:Landroid/view/View;

    .line 134
    .line 135
    invoke-interface {v2, v0, v3, v7}, Lq8/w0;->a(ILandroid/view/View;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 136
    .line 137
    .line 138
    :cond_8
    iget-object v0, v1, Lq8/r8;->c0:Lq8/p1;

    .line 139
    .line 140
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->m()V

    .line 141
    .line 142
    .line 143
    return-void

    .line 144
    :catchall_0
    move-exception v0

    .line 145
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 146
    throw v0
.end method

.method public final v()Z
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-wide v0, p0, Lq8/r8;->e0:J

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
    iget-object p0, p0, Lq8/r8;->c0:Lq8/p1;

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
    const-wide/16 v0, 0x8

    .line 3
    .line 4
    :try_start_0
    iput-wide v0, p0, Lq8/r8;->e0:J

    .line 5
    .line 6
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 7
    iget-object v0, p0, Lq8/r8;->c0:Lq8/p1;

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
