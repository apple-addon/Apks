.class public final Lq8/B0;
.super Lq8/A0;
.source "MusicApp"


# static fields
.field public static final i0:Landroidx/databinding/ViewDataBinding$f;


# instance fields
.field public final d0:Landroid/widget/FrameLayout;

.field public final e0:Lq8/Ua;

.field public final f0:Landroid/widget/FrameLayout;

.field public final g0:Lq8/Ya;

.field public h0:J


# direct methods
.method static constructor <clinit>()V
    .locals 5

    .line 1
    new-instance v0, Landroidx/databinding/ViewDataBinding$f;

    .line 2
    .line 3
    const/4 v1, 0x7

    .line 4
    invoke-direct {v0, v1}, Landroidx/databinding/ViewDataBinding$f;-><init>(I)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lq8/B0;->i0:Landroidx/databinding/ViewDataBinding$f;

    .line 8
    .line 9
    const-string v1, "paragraph_a2_body_layout"

    .line 10
    .line 11
    filled-new-array {v1}, [Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    const/4 v2, 0x5

    .line 16
    filled-new-array {v2}, [I

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    const v3, 0x7f0d04a2

    .line 21
    .line 22
    .line 23
    filled-new-array {v3}, [I

    .line 24
    .line 25
    .line 26
    move-result-object v3

    .line 27
    const/4 v4, 0x3

    .line 28
    invoke-virtual {v0, v4, v1, v2, v3}, Landroidx/databinding/ViewDataBinding$f;->a(I[Ljava/lang/String;[I[I)V

    .line 29
    .line 30
    .line 31
    const-string v1, "paragraph_a2_description_layout"

    .line 32
    .line 33
    filled-new-array {v1}, [Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    const/4 v2, 0x6

    .line 38
    filled-new-array {v2}, [I

    .line 39
    .line 40
    .line 41
    move-result-object v2

    .line 42
    const v3, 0x7f0d04a4

    .line 43
    .line 44
    .line 45
    filled-new-array {v3}, [I

    .line 46
    .line 47
    .line 48
    move-result-object v3

    .line 49
    const/4 v4, 0x4

    .line 50
    invoke-virtual {v0, v4, v1, v2, v3}, Landroidx/databinding/ViewDataBinding$f;->a(I[Ljava/lang/String;[I[I)V

    .line 51
    .line 52
    .line 53
    return-void
.end method

.method public constructor <init>(Landroidx/databinding/f;Landroid/view/View;)V
    .locals 5

    .line 1
    sget-object v0, Lq8/B0;->i0:Landroidx/databinding/ViewDataBinding$f;

    .line 2
    .line 3
    const/4 v1, 0x7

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
    aget-object v1, v0, v1

    .line 11
    .line 12
    check-cast v1, Landroid/view/View;

    .line 13
    .line 14
    const/4 v3, 0x2

    .line 15
    aget-object v3, v0, v3

    .line 16
    .line 17
    check-cast v3, Lcom/apple/android/music/common/views/CustomTextView;

    .line 18
    .line 19
    invoke-direct {p0, p1, p2, v1, v3}, Lq8/A0;-><init>(Landroidx/databinding/f;Landroid/view/View;Landroid/view/View;Lcom/apple/android/music/common/views/CustomTextView;)V

    .line 20
    .line 21
    .line 22
    const-wide/16 v3, -0x1

    .line 23
    .line 24
    iput-wide v3, p0, Lq8/B0;->h0:J

    .line 25
    .line 26
    const-class p1, Lq8/w0;

    .line 27
    .line 28
    invoke-virtual {p0, p1}, Landroidx/databinding/ViewDataBinding;->k(Ljava/lang/Class;)V

    .line 29
    .line 30
    .line 31
    iget-object p1, p0, Lq8/A0;->X:Landroid/view/View;

    .line 32
    .line 33
    invoke-virtual {p1, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 34
    .line 35
    .line 36
    const/4 p1, 0x0

    .line 37
    aget-object p1, v0, p1

    .line 38
    .line 39
    check-cast p1, Landroid/widget/LinearLayout;

    .line 40
    .line 41
    invoke-virtual {p1, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 42
    .line 43
    .line 44
    const/4 p1, 0x3

    .line 45
    aget-object p1, v0, p1

    .line 46
    .line 47
    check-cast p1, Landroid/widget/FrameLayout;

    .line 48
    .line 49
    iput-object p1, p0, Lq8/B0;->d0:Landroid/widget/FrameLayout;

    .line 50
    .line 51
    invoke-virtual {p1, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 52
    .line 53
    .line 54
    const/4 p1, 0x5

    .line 55
    aget-object p1, v0, p1

    .line 56
    .line 57
    check-cast p1, Lq8/Ua;

    .line 58
    .line 59
    iput-object p1, p0, Lq8/B0;->e0:Lq8/Ua;

    .line 60
    .line 61
    if-eqz p1, :cond_0

    .line 62
    .line 63
    iput-object p0, p1, Landroidx/databinding/ViewDataBinding;->l:Landroidx/databinding/ViewDataBinding;

    .line 64
    .line 65
    :cond_0
    const/4 p1, 0x4

    .line 66
    aget-object p1, v0, p1

    .line 67
    .line 68
    check-cast p1, Landroid/widget/FrameLayout;

    .line 69
    .line 70
    iput-object p1, p0, Lq8/B0;->f0:Landroid/widget/FrameLayout;

    .line 71
    .line 72
    invoke-virtual {p1, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 73
    .line 74
    .line 75
    const/4 p1, 0x6

    .line 76
    aget-object p1, v0, p1

    .line 77
    .line 78
    check-cast p1, Lq8/Ya;

    .line 79
    .line 80
    iput-object p1, p0, Lq8/B0;->g0:Lq8/Ya;

    .line 81
    .line 82
    if-eqz p1, :cond_1

    .line 83
    .line 84
    iput-object p0, p1, Landroidx/databinding/ViewDataBinding;->l:Landroidx/databinding/ViewDataBinding;

    .line 85
    .line 86
    :cond_1
    iget-object p1, p0, Lq8/A0;->Y:Lcom/apple/android/music/common/views/CustomTextView;

    .line 87
    .line 88
    invoke-virtual {p1, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 89
    .line 90
    .line 91
    const p1, 0x7f0a02dc

    .line 92
    .line 93
    .line 94
    invoke-virtual {p2, p1, p0}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 95
    .line 96
    .line 97
    invoke-virtual {p0}, Lq8/B0;->x()V

    .line 98
    .line 99
    .line 100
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
    iget-wide p1, p0, Lq8/B0;->h0:J

    .line 10
    .line 11
    const-wide/16 v0, 0x1

    .line 12
    .line 13
    or-long/2addr p1, v0

    .line 14
    iput-wide p1, p0, Lq8/B0;->h0:J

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
    const/16 v1, 0xaa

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
    iput-boolean p1, p0, Lq8/A0;->b0:Z

    .line 13
    .line 14
    monitor-enter p0

    .line 15
    :try_start_0
    iget-wide p1, p0, Lq8/B0;->h0:J

    .line 16
    .line 17
    const-wide/16 v2, 0x2

    .line 18
    .line 19
    or-long/2addr p1, v2

    .line 20
    iput-wide p1, p0, Lq8/B0;->h0:J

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
    const/16 v1, 0x150

    .line 34
    .line 35
    if-ne v1, p1, :cond_1

    .line 36
    .line 37
    check-cast p2, Ljava/lang/Integer;

    .line 38
    .line 39
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 40
    .line 41
    .line 42
    monitor-enter p0

    .line 43
    :try_start_2
    iget-wide p1, p0, Lq8/B0;->h0:J

    .line 44
    .line 45
    const-wide/16 v2, 0x4

    .line 46
    .line 47
    or-long/2addr p1, v2

    .line 48
    iput-wide p1, p0, Lq8/B0;->h0:J

    .line 49
    .line 50
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 51
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 52
    .line 53
    .line 54
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 55
    .line 56
    .line 57
    return v0

    .line 58
    :catchall_1
    move-exception p1

    .line 59
    :try_start_3
    monitor-exit p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 60
    throw p1

    .line 61
    :cond_1
    const/16 v1, 0x5f

    .line 62
    .line 63
    if-ne v1, p1, :cond_2

    .line 64
    .line 65
    check-cast p2, Lcom/apple/android/music/common/R0;

    .line 66
    .line 67
    iput-object p2, p0, Lq8/A0;->a0:Lcom/apple/android/music/common/R0;

    .line 68
    .line 69
    monitor-enter p0

    .line 70
    :try_start_4
    iget-wide p1, p0, Lq8/B0;->h0:J

    .line 71
    .line 72
    const-wide/16 v2, 0x8

    .line 73
    .line 74
    or-long/2addr p1, v2

    .line 75
    iput-wide p1, p0, Lq8/B0;->h0:J

    .line 76
    .line 77
    monitor-exit p0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 78
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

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
    const/16 v1, 0xae

    .line 89
    .line 90
    if-ne v1, p1, :cond_3

    .line 91
    .line 92
    check-cast p2, Ljava/lang/Boolean;

    .line 93
    .line 94
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 95
    .line 96
    .line 97
    move-result p1

    .line 98
    iput-boolean p1, p0, Lq8/A0;->c0:Z

    .line 99
    .line 100
    monitor-enter p0

    .line 101
    :try_start_6
    iget-wide p1, p0, Lq8/B0;->h0:J

    .line 102
    .line 103
    const-wide/16 v2, 0x10

    .line 104
    .line 105
    or-long/2addr p1, v2

    .line 106
    iput-wide p1, p0, Lq8/B0;->h0:J

    .line 107
    .line 108
    monitor-exit p0
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_3

    .line 109
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 110
    .line 111
    .line 112
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 113
    .line 114
    .line 115
    return v0

    .line 116
    :catchall_3
    move-exception p1

    .line 117
    :try_start_7
    monitor-exit p0
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_3

    .line 118
    throw p1

    .line 119
    :cond_3
    const/4 v1, 0x0

    .line 120
    const/16 v2, 0x5c

    .line 121
    .line 122
    if-ne v2, p1, :cond_4

    .line 123
    .line 124
    check-cast p2, Lcom/apple/android/music/model/CollectionItemView;

    .line 125
    .line 126
    invoke-virtual {p0, v1, p2}, Landroidx/databinding/ViewDataBinding;->n0(ILandroidx/databinding/h;)V

    .line 127
    .line 128
    .line 129
    iput-object p2, p0, Lq8/A0;->Z:Lcom/apple/android/music/model/CollectionItemView;

    .line 130
    .line 131
    monitor-enter p0

    .line 132
    :try_start_8
    iget-wide p1, p0, Lq8/B0;->h0:J

    .line 133
    .line 134
    const-wide/16 v3, 0x1

    .line 135
    .line 136
    or-long/2addr p1, v3

    .line 137
    iput-wide p1, p0, Lq8/B0;->h0:J

    .line 138
    .line 139
    monitor-exit p0
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_4

    .line 140
    invoke-virtual {p0, v2}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 141
    .line 142
    .line 143
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 144
    .line 145
    .line 146
    return v0

    .line 147
    :catchall_4
    move-exception p1

    .line 148
    :try_start_9
    monitor-exit p0
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_4

    .line 149
    throw p1

    .line 150
    :cond_4
    return v1
.end method

.method public final l()V
    .locals 15

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-wide v0, p0, Lq8/B0;->h0:J

    .line 3
    .line 4
    const-wide/16 v2, 0x0

    .line 5
    .line 6
    iput-wide v2, p0, Lq8/B0;->h0:J

    .line 7
    .line 8
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 9
    iget-boolean v4, p0, Lq8/A0;->b0:Z

    .line 10
    .line 11
    iget-object v5, p0, Lq8/A0;->a0:Lcom/apple/android/music/common/R0;

    .line 12
    .line 13
    iget-boolean v6, p0, Lq8/A0;->c0:Z

    .line 14
    .line 15
    iget-object v7, p0, Lq8/A0;->Z:Lcom/apple/android/music/model/CollectionItemView;

    .line 16
    .line 17
    const-wide/16 v8, 0x31

    .line 18
    .line 19
    and-long v10, v0, v8

    .line 20
    .line 21
    cmp-long v10, v10, v2

    .line 22
    .line 23
    const-wide/16 v11, 0x40

    .line 24
    .line 25
    if-eqz v10, :cond_1

    .line 26
    .line 27
    if-eqz v10, :cond_1

    .line 28
    .line 29
    if-eqz v6, :cond_0

    .line 30
    .line 31
    const-wide/16 v13, 0x80

    .line 32
    .line 33
    or-long/2addr v0, v13

    .line 34
    goto :goto_0

    .line 35
    :cond_0
    or-long/2addr v0, v11

    .line 36
    :cond_1
    :goto_0
    const-wide/16 v13, 0x21

    .line 37
    .line 38
    and-long/2addr v13, v0

    .line 39
    cmp-long v10, v13, v2

    .line 40
    .line 41
    and-long/2addr v11, v0

    .line 42
    cmp-long v11, v11, v2

    .line 43
    .line 44
    const/4 v12, 0x0

    .line 45
    if-eqz v11, :cond_2

    .line 46
    .line 47
    invoke-static {v7}, Lq8/G0;->b(Lcom/apple/android/music/model/CollectionItemView;)I

    .line 48
    .line 49
    .line 50
    move-result v11

    .line 51
    goto :goto_1

    .line 52
    :cond_2
    move v11, v12

    .line 53
    :goto_1
    and-long/2addr v8, v0

    .line 54
    cmp-long v8, v8, v2

    .line 55
    .line 56
    if-eqz v8, :cond_4

    .line 57
    .line 58
    if-eqz v6, :cond_3

    .line 59
    .line 60
    const/16 v6, 0x8

    .line 61
    .line 62
    move v12, v6

    .line 63
    goto :goto_2

    .line 64
    :cond_3
    move v12, v11

    .line 65
    :cond_4
    :goto_2
    if-eqz v8, :cond_5

    .line 66
    .line 67
    iget-object v6, p0, Lq8/A0;->X:Landroid/view/View;

    .line 68
    .line 69
    invoke-virtual {v6, v12}, Landroid/view/View;->setVisibility(I)V

    .line 70
    .line 71
    .line 72
    :cond_5
    if-eqz v10, :cond_6

    .line 73
    .line 74
    iget-object v6, p0, Lq8/B0;->d0:Landroid/widget/FrameLayout;

    .line 75
    .line 76
    invoke-virtual {v6}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 77
    .line 78
    .line 79
    move-result-object v8

    .line 80
    invoke-virtual {v8}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 81
    .line 82
    .line 83
    move-result-object v8

    .line 84
    const v9, 0x7f0b001f

    .line 85
    .line 86
    .line 87
    invoke-virtual {v8, v9}, Landroid/content/res/Resources;->getInteger(I)I

    .line 88
    .line 89
    .line 90
    move-result v8

    .line 91
    invoke-virtual {v6}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 92
    .line 93
    .line 94
    move-result-object v6

    .line 95
    const/4 v10, 0x2

    .line 96
    invoke-static {v8, v10}, Lcom/apple/android/music/utils/f1;->o(II)I

    .line 97
    .line 98
    .line 99
    move-result v8

    .line 100
    iput v8, v6, Landroid/view/ViewGroup$LayoutParams;->width:I

    .line 101
    .line 102
    iget-object v6, p0, Lq8/B0;->e0:Lq8/Ua;

    .line 103
    .line 104
    invoke-virtual {v6, v7}, Lq8/Ua;->o0(Lcom/apple/android/music/model/CollectionItemView;)V

    .line 105
    .line 106
    .line 107
    iget-object v6, p0, Lq8/B0;->f0:Landroid/widget/FrameLayout;

    .line 108
    .line 109
    invoke-virtual {v6}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 110
    .line 111
    .line 112
    move-result-object v8

    .line 113
    invoke-virtual {v8}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 114
    .line 115
    .line 116
    move-result-object v8

    .line 117
    invoke-virtual {v8, v9}, Landroid/content/res/Resources;->getInteger(I)I

    .line 118
    .line 119
    .line 120
    move-result v8

    .line 121
    invoke-virtual {v6}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 122
    .line 123
    .line 124
    move-result-object v9

    .line 125
    add-int/lit8 v10, v8, -0x2

    .line 126
    .line 127
    invoke-static {v8, v10}, Lcom/apple/android/music/utils/f1;->o(II)I

    .line 128
    .line 129
    .line 130
    move-result v8

    .line 131
    invoke-virtual {v6}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 132
    .line 133
    .line 134
    move-result-object v10

    .line 135
    invoke-virtual {v10}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 136
    .line 137
    .line 138
    move-result-object v10

    .line 139
    const v11, 0x7f0703f3

    .line 140
    .line 141
    .line 142
    invoke-virtual {v10, v11}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 143
    .line 144
    .line 145
    move-result v10

    .line 146
    add-int/2addr v10, v8

    .line 147
    invoke-virtual {v6}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 148
    .line 149
    .line 150
    move-result-object v6

    .line 151
    invoke-virtual {v6}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 152
    .line 153
    .line 154
    move-result-object v6

    .line 155
    const v8, 0x7f07013a

    .line 156
    .line 157
    .line 158
    invoke-virtual {v6, v8}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 159
    .line 160
    .line 161
    move-result v6

    .line 162
    add-int/2addr v6, v10

    .line 163
    iput v6, v9, Landroid/view/ViewGroup$LayoutParams;->width:I

    .line 164
    .line 165
    iget-object v6, p0, Lq8/B0;->g0:Lq8/Ya;

    .line 166
    .line 167
    invoke-virtual {v6, v7}, Lq8/Ya;->o0(Lcom/apple/android/music/model/CollectionItemView;)V

    .line 168
    .line 169
    .line 170
    iget-object v6, p0, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 171
    .line 172
    invoke-interface {v6}, Landroidx/databinding/f;->p()Lq8/W2;

    .line 173
    .line 174
    .line 175
    move-result-object v6

    .line 176
    iget-object v8, p0, Lq8/A0;->Y:Lcom/apple/android/music/common/views/CustomTextView;

    .line 177
    .line 178
    invoke-interface {v6, v8, v7}, Lq8/w0;->c(Lcom/apple/android/music/common/views/CustomTextView;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 179
    .line 180
    .line 181
    :cond_6
    const-wide/16 v6, 0x28

    .line 182
    .line 183
    and-long/2addr v6, v0

    .line 184
    cmp-long v6, v6, v2

    .line 185
    .line 186
    if-eqz v6, :cond_7

    .line 187
    .line 188
    iget-object v6, p0, Lq8/B0;->e0:Lq8/Ua;

    .line 189
    .line 190
    invoke-virtual {v6, v5}, Lq8/Ua;->p0(Lcom/apple/android/music/common/R0;)V

    .line 191
    .line 192
    .line 193
    iget-object v6, p0, Lq8/B0;->g0:Lq8/Ya;

    .line 194
    .line 195
    invoke-virtual {v6, v5}, Lq8/Ya;->p0(Lcom/apple/android/music/common/R0;)V

    .line 196
    .line 197
    .line 198
    :cond_7
    const-wide/16 v5, 0x22

    .line 199
    .line 200
    and-long/2addr v5, v0

    .line 201
    cmp-long v5, v5, v2

    .line 202
    .line 203
    if-eqz v5, :cond_8

    .line 204
    .line 205
    iget-object v5, p0, Lq8/B0;->e0:Lq8/Ua;

    .line 206
    .line 207
    invoke-virtual {v5, v4}, Lq8/Ua;->q0(Z)V

    .line 208
    .line 209
    .line 210
    iget-object v4, p0, Lq8/B0;->g0:Lq8/Ya;

    .line 211
    .line 212
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 213
    .line 214
    .line 215
    :cond_8
    const-wide/16 v4, 0x30

    .line 216
    .line 217
    and-long/2addr v4, v0

    .line 218
    cmp-long v4, v4, v2

    .line 219
    .line 220
    if-eqz v4, :cond_9

    .line 221
    .line 222
    iget-object v4, p0, Lq8/B0;->e0:Lq8/Ua;

    .line 223
    .line 224
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 225
    .line 226
    .line 227
    iget-object v4, p0, Lq8/B0;->g0:Lq8/Ya;

    .line 228
    .line 229
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 230
    .line 231
    .line 232
    :cond_9
    const-wide/16 v4, 0x24

    .line 233
    .line 234
    and-long/2addr v0, v4

    .line 235
    cmp-long v0, v0, v2

    .line 236
    .line 237
    if-eqz v0, :cond_a

    .line 238
    .line 239
    iget-object v0, p0, Lq8/B0;->e0:Lq8/Ua;

    .line 240
    .line 241
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 242
    .line 243
    .line 244
    iget-object v0, p0, Lq8/B0;->g0:Lq8/Ya;

    .line 245
    .line 246
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 247
    .line 248
    .line 249
    :cond_a
    iget-object v0, p0, Lq8/B0;->e0:Lq8/Ua;

    .line 250
    .line 251
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->m()V

    .line 252
    .line 253
    .line 254
    iget-object p0, p0, Lq8/B0;->g0:Lq8/Ya;

    .line 255
    .line 256
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->m()V

    .line 257
    .line 258
    .line 259
    return-void

    .line 260
    :catchall_0
    move-exception v0

    .line 261
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 262
    throw v0
.end method

.method public final v()Z
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-wide v0, p0, Lq8/B0;->h0:J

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
    iget-object v0, p0, Lq8/B0;->e0:Lq8/Ua;

    .line 17
    .line 18
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->v()Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-eqz v0, :cond_1

    .line 23
    .line 24
    return v1

    .line 25
    :cond_1
    iget-object p0, p0, Lq8/B0;->g0:Lq8/Ya;

    .line 26
    .line 27
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->v()Z

    .line 28
    .line 29
    .line 30
    move-result p0

    .line 31
    if-eqz p0, :cond_2

    .line 32
    .line 33
    return v1

    .line 34
    :cond_2
    const/4 p0, 0x0

    .line 35
    return p0

    .line 36
    :goto_0
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 37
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
    iput-wide v0, p0, Lq8/B0;->h0:J

    .line 5
    .line 6
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 7
    iget-object v0, p0, Lq8/B0;->e0:Lq8/Ua;

    .line 8
    .line 9
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->x()V

    .line 10
    .line 11
    .line 12
    iget-object v0, p0, Lq8/B0;->g0:Lq8/Ya;

    .line 13
    .line 14
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->x()V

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
    move-exception v0

    .line 22
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 23
    throw v0
.end method
