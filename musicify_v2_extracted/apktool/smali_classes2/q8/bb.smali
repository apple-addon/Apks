.class public final Lq8/bb;
.super Lq8/Pa;
.source "MusicApp"


# static fields
.field public static final f0:Landroidx/databinding/ViewDataBinding$f;


# instance fields
.field public final b0:Lq8/Ua;

.field public final c0:Lq8/Ya;

.field public final d0:Landroid/widget/Space;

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
    sput-object v0, Lq8/bb;->f0:Landroidx/databinding/ViewDataBinding$f;

    .line 8
    .line 9
    const-string v1, "paragraph_a2_body_layout"

    .line 10
    .line 11
    const-string v2, "paragraph_a2_description_layout"

    .line 12
    .line 13
    filled-new-array {v1, v2}, [Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    const/4 v2, 0x3

    .line 18
    const/4 v3, 0x4

    .line 19
    filled-new-array {v2, v3}, [I

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    const v3, 0x7f0d04a2

    .line 24
    .line 25
    .line 26
    const v4, 0x7f0d04a4

    .line 27
    .line 28
    .line 29
    filled-new-array {v3, v4}, [I

    .line 30
    .line 31
    .line 32
    move-result-object v3

    .line 33
    const/4 v4, 0x0

    .line 34
    invoke-virtual {v0, v4, v1, v2, v3}, Landroidx/databinding/ViewDataBinding$f;->a(I[Ljava/lang/String;[I[I)V

    .line 35
    .line 36
    .line 37
    return-void
.end method

.method public constructor <init>(Landroidx/databinding/f;Landroid/view/View;)V
    .locals 5

    .line 1
    sget-object v0, Lq8/bb;->f0:Landroidx/databinding/ViewDataBinding$f;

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
    const/4 v1, 0x1

    .line 10
    aget-object v1, v0, v1

    .line 11
    .line 12
    check-cast v1, Lcom/apple/android/music/common/views/CustomTextView;

    .line 13
    .line 14
    const/4 v3, 0x1

    .line 15
    invoke-direct {p0, p1, p2, v1, v3}, Lq8/Pa;-><init>(Landroidx/databinding/f;Landroid/view/View;Lcom/apple/android/music/common/views/CustomTextView;I)V

    .line 16
    .line 17
    .line 18
    const-wide/16 v3, -0x1

    .line 19
    .line 20
    iput-wide v3, p0, Lq8/bb;->e0:J

    .line 21
    .line 22
    const-class p1, Lq8/w0;

    .line 23
    .line 24
    invoke-virtual {p0, p1}, Landroidx/databinding/ViewDataBinding;->k(Ljava/lang/Class;)V

    .line 25
    .line 26
    .line 27
    const/4 p1, 0x0

    .line 28
    aget-object p1, v0, p1

    .line 29
    .line 30
    check-cast p1, Landroid/widget/LinearLayout;

    .line 31
    .line 32
    invoke-virtual {p1, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 33
    .line 34
    .line 35
    const/4 p1, 0x3

    .line 36
    aget-object p1, v0, p1

    .line 37
    .line 38
    check-cast p1, Lq8/Ua;

    .line 39
    .line 40
    iput-object p1, p0, Lq8/bb;->b0:Lq8/Ua;

    .line 41
    .line 42
    if-eqz p1, :cond_0

    .line 43
    .line 44
    iput-object p0, p1, Landroidx/databinding/ViewDataBinding;->l:Landroidx/databinding/ViewDataBinding;

    .line 45
    .line 46
    :cond_0
    const/4 p1, 0x4

    .line 47
    aget-object p1, v0, p1

    .line 48
    .line 49
    check-cast p1, Lq8/Ya;

    .line 50
    .line 51
    iput-object p1, p0, Lq8/bb;->c0:Lq8/Ya;

    .line 52
    .line 53
    if-eqz p1, :cond_1

    .line 54
    .line 55
    iput-object p0, p1, Landroidx/databinding/ViewDataBinding;->l:Landroidx/databinding/ViewDataBinding;

    .line 56
    .line 57
    :cond_1
    const/4 p1, 0x2

    .line 58
    aget-object p1, v0, p1

    .line 59
    .line 60
    check-cast p1, Landroid/widget/Space;

    .line 61
    .line 62
    iput-object p1, p0, Lq8/bb;->d0:Landroid/widget/Space;

    .line 63
    .line 64
    invoke-virtual {p1, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 65
    .line 66
    .line 67
    iget-object p1, p0, Lq8/Pa;->X:Lcom/apple/android/music/common/views/CustomTextView;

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
    invoke-virtual {p0}, Lq8/bb;->x()V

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
    check-cast p3, Lcom/apple/android/music/model/CollectionItemView;

    .line 5
    .line 6
    if-nez p2, :cond_1

    .line 7
    .line 8
    monitor-enter p0

    .line 9
    :try_start_0
    iget-wide p1, p0, Lq8/bb;->e0:J

    .line 10
    .line 11
    const-wide/16 v0, 0x1

    .line 12
    .line 13
    or-long/2addr p1, v0

    .line 14
    iput-wide p1, p0, Lq8/bb;->e0:J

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
    iput-boolean p1, p0, Lq8/Pa;->Y:Z

    .line 13
    .line 14
    monitor-enter p0

    .line 15
    :try_start_0
    iget-wide p1, p0, Lq8/bb;->e0:J

    .line 16
    .line 17
    const-wide/16 v2, 0x2

    .line 18
    .line 19
    or-long/2addr p1, v2

    .line 20
    iput-wide p1, p0, Lq8/bb;->e0:J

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
    iget-wide p1, p0, Lq8/bb;->e0:J

    .line 44
    .line 45
    const-wide/16 v2, 0x4

    .line 46
    .line 47
    or-long/2addr p1, v2

    .line 48
    iput-wide p1, p0, Lq8/bb;->e0:J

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
    iput-object p2, p0, Lq8/Pa;->a0:Ljava/lang/Object;

    .line 68
    .line 69
    monitor-enter p0

    .line 70
    :try_start_4
    iget-wide p1, p0, Lq8/bb;->e0:J

    .line 71
    .line 72
    const-wide/16 v2, 0x8

    .line 73
    .line 74
    or-long/2addr p1, v2

    .line 75
    iput-wide p1, p0, Lq8/bb;->e0:J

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
    monitor-enter p0

    .line 98
    :try_start_6
    iget-wide p1, p0, Lq8/bb;->e0:J

    .line 99
    .line 100
    const-wide/16 v2, 0x10

    .line 101
    .line 102
    or-long/2addr p1, v2

    .line 103
    iput-wide p1, p0, Lq8/bb;->e0:J

    .line 104
    .line 105
    monitor-exit p0
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_3

    .line 106
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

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
    const/4 v1, 0x0

    .line 117
    const/16 v2, 0x5c

    .line 118
    .line 119
    if-ne v2, p1, :cond_4

    .line 120
    .line 121
    check-cast p2, Lcom/apple/android/music/model/CollectionItemView;

    .line 122
    .line 123
    invoke-virtual {p0, v1, p2}, Landroidx/databinding/ViewDataBinding;->n0(ILandroidx/databinding/h;)V

    .line 124
    .line 125
    .line 126
    iput-object p2, p0, Lq8/Pa;->Z:Ljava/io/Serializable;

    .line 127
    .line 128
    monitor-enter p0

    .line 129
    :try_start_8
    iget-wide p1, p0, Lq8/bb;->e0:J

    .line 130
    .line 131
    const-wide/16 v3, 0x1

    .line 132
    .line 133
    or-long/2addr p1, v3

    .line 134
    iput-wide p1, p0, Lq8/bb;->e0:J

    .line 135
    .line 136
    monitor-exit p0
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_4

    .line 137
    invoke-virtual {p0, v2}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 138
    .line 139
    .line 140
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 141
    .line 142
    .line 143
    return v0

    .line 144
    :catchall_4
    move-exception p1

    .line 145
    :try_start_9
    monitor-exit p0
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_4

    .line 146
    throw p1

    .line 147
    :cond_4
    return v1
.end method

.method public final l()V
    .locals 14

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-wide v0, p0, Lq8/bb;->e0:J

    .line 3
    .line 4
    const-wide/16 v2, 0x0

    .line 5
    .line 6
    iput-wide v2, p0, Lq8/bb;->e0:J

    .line 7
    .line 8
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 9
    iget-boolean v4, p0, Lq8/Pa;->Y:Z

    .line 10
    .line 11
    iget-object v5, p0, Lq8/Pa;->a0:Ljava/lang/Object;

    .line 12
    .line 13
    check-cast v5, Lcom/apple/android/music/common/R0;

    .line 14
    .line 15
    iget-object v6, p0, Lq8/Pa;->Z:Ljava/io/Serializable;

    .line 16
    .line 17
    check-cast v6, Lcom/apple/android/music/model/CollectionItemView;

    .line 18
    .line 19
    const-wide/16 v7, 0x21

    .line 20
    .line 21
    and-long v9, v0, v7

    .line 22
    .line 23
    cmp-long v9, v9, v2

    .line 24
    .line 25
    const/4 v10, 0x0

    .line 26
    if-eqz v9, :cond_5

    .line 27
    .line 28
    if-eqz v6, :cond_0

    .line 29
    .line 30
    invoke-interface {v6}, Lcom/apple/android/music/model/CollectionItemView;->getContentTitle1()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v11

    .line 34
    goto :goto_0

    .line 35
    :cond_0
    const/4 v11, 0x0

    .line 36
    :goto_0
    if-eqz v11, :cond_1

    .line 37
    .line 38
    const/4 v11, 0x1

    .line 39
    goto :goto_1

    .line 40
    :cond_1
    move v11, v10

    .line 41
    :goto_1
    if-eqz v9, :cond_3

    .line 42
    .line 43
    if-eqz v11, :cond_2

    .line 44
    .line 45
    const-wide/16 v12, 0x80

    .line 46
    .line 47
    :goto_2
    or-long/2addr v0, v12

    .line 48
    goto :goto_3

    .line 49
    :cond_2
    const-wide/16 v12, 0x40

    .line 50
    .line 51
    goto :goto_2

    .line 52
    :cond_3
    :goto_3
    if-eqz v11, :cond_4

    .line 53
    .line 54
    goto :goto_4

    .line 55
    :cond_4
    const/16 v10, 0x8

    .line 56
    .line 57
    :cond_5
    :goto_4
    and-long/2addr v7, v0

    .line 58
    cmp-long v7, v7, v2

    .line 59
    .line 60
    if-eqz v7, :cond_6

    .line 61
    .line 62
    iget-object v7, p0, Lq8/bb;->b0:Lq8/Ua;

    .line 63
    .line 64
    invoke-virtual {v7, v6}, Lq8/Ua;->o0(Lcom/apple/android/music/model/CollectionItemView;)V

    .line 65
    .line 66
    .line 67
    iget-object v7, p0, Lq8/bb;->c0:Lq8/Ya;

    .line 68
    .line 69
    invoke-virtual {v7, v6}, Lq8/Ya;->o0(Lcom/apple/android/music/model/CollectionItemView;)V

    .line 70
    .line 71
    .line 72
    iget-object v7, p0, Lq8/bb;->d0:Landroid/widget/Space;

    .line 73
    .line 74
    invoke-virtual {v7, v10}, Landroid/view/View;->setVisibility(I)V

    .line 75
    .line 76
    .line 77
    iget-object v7, p0, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 78
    .line 79
    invoke-interface {v7}, Landroidx/databinding/f;->p()Lq8/W2;

    .line 80
    .line 81
    .line 82
    move-result-object v7

    .line 83
    iget-object v8, p0, Lq8/Pa;->X:Lcom/apple/android/music/common/views/CustomTextView;

    .line 84
    .line 85
    invoke-interface {v7, v8, v6}, Lq8/w0;->c(Lcom/apple/android/music/common/views/CustomTextView;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 86
    .line 87
    .line 88
    :cond_6
    const-wide/16 v6, 0x28

    .line 89
    .line 90
    and-long/2addr v6, v0

    .line 91
    cmp-long v6, v6, v2

    .line 92
    .line 93
    if-eqz v6, :cond_7

    .line 94
    .line 95
    iget-object v6, p0, Lq8/bb;->b0:Lq8/Ua;

    .line 96
    .line 97
    invoke-virtual {v6, v5}, Lq8/Ua;->p0(Lcom/apple/android/music/common/R0;)V

    .line 98
    .line 99
    .line 100
    iget-object v6, p0, Lq8/bb;->c0:Lq8/Ya;

    .line 101
    .line 102
    invoke-virtual {v6, v5}, Lq8/Ya;->p0(Lcom/apple/android/music/common/R0;)V

    .line 103
    .line 104
    .line 105
    :cond_7
    const-wide/16 v5, 0x24

    .line 106
    .line 107
    and-long/2addr v5, v0

    .line 108
    cmp-long v5, v5, v2

    .line 109
    .line 110
    if-eqz v5, :cond_8

    .line 111
    .line 112
    iget-object v5, p0, Lq8/bb;->b0:Lq8/Ua;

    .line 113
    .line 114
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 115
    .line 116
    .line 117
    iget-object v5, p0, Lq8/bb;->c0:Lq8/Ya;

    .line 118
    .line 119
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 120
    .line 121
    .line 122
    :cond_8
    const-wide/16 v5, 0x22

    .line 123
    .line 124
    and-long/2addr v5, v0

    .line 125
    cmp-long v5, v5, v2

    .line 126
    .line 127
    if-eqz v5, :cond_9

    .line 128
    .line 129
    iget-object v5, p0, Lq8/bb;->b0:Lq8/Ua;

    .line 130
    .line 131
    invoke-virtual {v5, v4}, Lq8/Ua;->q0(Z)V

    .line 132
    .line 133
    .line 134
    iget-object v4, p0, Lq8/bb;->c0:Lq8/Ya;

    .line 135
    .line 136
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 137
    .line 138
    .line 139
    :cond_9
    const-wide/16 v4, 0x30

    .line 140
    .line 141
    and-long/2addr v0, v4

    .line 142
    cmp-long v0, v0, v2

    .line 143
    .line 144
    if-eqz v0, :cond_a

    .line 145
    .line 146
    iget-object v0, p0, Lq8/bb;->b0:Lq8/Ua;

    .line 147
    .line 148
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 149
    .line 150
    .line 151
    iget-object v0, p0, Lq8/bb;->c0:Lq8/Ya;

    .line 152
    .line 153
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 154
    .line 155
    .line 156
    :cond_a
    iget-object v0, p0, Lq8/bb;->b0:Lq8/Ua;

    .line 157
    .line 158
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->m()V

    .line 159
    .line 160
    .line 161
    iget-object p0, p0, Lq8/bb;->c0:Lq8/Ya;

    .line 162
    .line 163
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->m()V

    .line 164
    .line 165
    .line 166
    return-void

    .line 167
    :catchall_0
    move-exception v0

    .line 168
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 169
    throw v0
.end method

.method public final v()Z
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-wide v0, p0, Lq8/bb;->e0:J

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
    iget-object v0, p0, Lq8/bb;->b0:Lq8/Ua;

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
    iget-object p0, p0, Lq8/bb;->c0:Lq8/Ya;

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
    iput-wide v0, p0, Lq8/bb;->e0:J

    .line 5
    .line 6
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 7
    iget-object v0, p0, Lq8/bb;->b0:Lq8/Ua;

    .line 8
    .line 9
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->x()V

    .line 10
    .line 11
    .line 12
    iget-object v0, p0, Lq8/bb;->c0:Lq8/Ya;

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
