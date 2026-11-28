.class public final Lq8/ka;
.super Lq8/b1;
.source "MusicApp"


# static fields
.field public static final c0:Landroidx/databinding/ViewDataBinding$f;


# instance fields
.field public final a0:Lq8/M5;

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
    sput-object v0, Lq8/ka;->c0:Landroidx/databinding/ViewDataBinding$f;

    .line 8
    .line 9
    const-string v1, "grid_a_c"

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
    const v3, 0x7f0d0396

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
    sget-object v0, Lq8/ka;->c0:Landroidx/databinding/ViewDataBinding$f;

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
    iput-wide v3, p0, Lq8/ka;->b0:J

    .line 16
    .line 17
    aget-object p1, v0, v1

    .line 18
    .line 19
    check-cast p1, Lq8/M5;

    .line 20
    .line 21
    iput-object p1, p0, Lq8/ka;->a0:Lq8/M5;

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
    invoke-virtual {p0}, Lq8/ka;->x()V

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
    iget-wide p1, p0, Lq8/ka;->b0:J

    .line 10
    .line 11
    const-wide/16 v0, 0x1

    .line 12
    .line 13
    or-long/2addr p1, v0

    .line 14
    iput-wide p1, p0, Lq8/ka;->b0:J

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
    const/16 v1, 0xeb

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
    monitor-enter p0

    .line 12
    :try_start_0
    iget-wide p1, p0, Lq8/ka;->b0:J

    .line 13
    .line 14
    const-wide/16 v2, 0x2

    .line 15
    .line 16
    or-long/2addr p1, v2

    .line 17
    iput-wide p1, p0, Lq8/ka;->b0:J

    .line 18
    .line 19
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 20
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 24
    .line 25
    .line 26
    return v0

    .line 27
    :catchall_0
    move-exception p1

    .line 28
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 29
    throw p1

    .line 30
    :cond_0
    const/16 v1, 0x150

    .line 31
    .line 32
    if-ne v1, p1, :cond_1

    .line 33
    .line 34
    check-cast p2, Ljava/lang/Integer;

    .line 35
    .line 36
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 37
    .line 38
    .line 39
    move-result p1

    .line 40
    iput p1, p0, Lq8/b1;->Z:I

    .line 41
    .line 42
    monitor-enter p0

    .line 43
    :try_start_2
    iget-wide p1, p0, Lq8/ka;->b0:J

    .line 44
    .line 45
    const-wide/16 v2, 0x4

    .line 46
    .line 47
    or-long/2addr p1, v2

    .line 48
    iput-wide p1, p0, Lq8/ka;->b0:J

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
    iput-object p2, p0, Lq8/b1;->Y:Lcom/apple/android/music/common/R0;

    .line 68
    .line 69
    monitor-enter p0

    .line 70
    :try_start_4
    iget-wide p1, p0, Lq8/ka;->b0:J

    .line 71
    .line 72
    const-wide/16 v2, 0x8

    .line 73
    .line 74
    or-long/2addr p1, v2

    .line 75
    iput-wide p1, p0, Lq8/ka;->b0:J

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
    const/16 v1, 0x126

    .line 89
    .line 90
    if-ne v1, p1, :cond_3

    .line 91
    .line 92
    check-cast p2, Ljava/lang/Integer;

    .line 93
    .line 94
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 95
    .line 96
    .line 97
    monitor-enter p0

    .line 98
    :try_start_6
    iget-wide p1, p0, Lq8/ka;->b0:J

    .line 99
    .line 100
    const-wide/16 v2, 0x10

    .line 101
    .line 102
    or-long/2addr p1, v2

    .line 103
    iput-wide p1, p0, Lq8/ka;->b0:J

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
    iput-object p2, p0, Lq8/b1;->X:Lcom/apple/android/music/model/CollectionItemView;

    .line 127
    .line 128
    monitor-enter p0

    .line 129
    :try_start_8
    iget-wide p1, p0, Lq8/ka;->b0:J

    .line 130
    .line 131
    const-wide/16 v3, 0x1

    .line 132
    .line 133
    or-long/2addr p1, v3

    .line 134
    iput-wide p1, p0, Lq8/ka;->b0:J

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
    .locals 13

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-wide v0, p0, Lq8/ka;->b0:J

    .line 3
    .line 4
    const-wide/16 v2, 0x0

    .line 5
    .line 6
    iput-wide v2, p0, Lq8/ka;->b0:J

    .line 7
    .line 8
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 9
    iget v4, p0, Lq8/b1;->Z:I

    .line 10
    .line 11
    iget-object v5, p0, Lq8/b1;->Y:Lcom/apple/android/music/common/R0;

    .line 12
    .line 13
    iget-object v6, p0, Lq8/b1;->X:Lcom/apple/android/music/model/CollectionItemView;

    .line 14
    .line 15
    const-wide/16 v7, 0x22

    .line 16
    .line 17
    and-long/2addr v7, v0

    .line 18
    cmp-long v7, v7, v2

    .line 19
    .line 20
    const-wide/16 v8, 0x24

    .line 21
    .line 22
    and-long/2addr v8, v0

    .line 23
    cmp-long v8, v8, v2

    .line 24
    .line 25
    const-wide/16 v9, 0x28

    .line 26
    .line 27
    and-long/2addr v9, v0

    .line 28
    cmp-long v9, v9, v2

    .line 29
    .line 30
    const-wide/16 v10, 0x30

    .line 31
    .line 32
    and-long/2addr v10, v0

    .line 33
    cmp-long v10, v10, v2

    .line 34
    .line 35
    const-wide/16 v11, 0x21

    .line 36
    .line 37
    and-long/2addr v0, v11

    .line 38
    cmp-long v0, v0, v2

    .line 39
    .line 40
    if-eqz v0, :cond_0

    .line 41
    .line 42
    iget-object v0, p0, Lq8/ka;->a0:Lq8/M5;

    .line 43
    .line 44
    invoke-virtual {v0, v6}, Lq8/M5;->o0(Lcom/apple/android/music/model/CollectionItemView;)V

    .line 45
    .line 46
    .line 47
    :cond_0
    if-eqz v9, :cond_1

    .line 48
    .line 49
    iget-object v0, p0, Lq8/ka;->a0:Lq8/M5;

    .line 50
    .line 51
    invoke-virtual {v0, v5}, Lq8/M5;->p0(Lcom/apple/android/music/common/R0;)V

    .line 52
    .line 53
    .line 54
    :cond_1
    if-eqz v7, :cond_2

    .line 55
    .line 56
    iget-object v0, p0, Lq8/ka;->a0:Lq8/M5;

    .line 57
    .line 58
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 59
    .line 60
    .line 61
    :cond_2
    if-eqz v10, :cond_3

    .line 62
    .line 63
    iget-object v0, p0, Lq8/ka;->a0:Lq8/M5;

    .line 64
    .line 65
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 66
    .line 67
    .line 68
    :cond_3
    if-eqz v8, :cond_4

    .line 69
    .line 70
    iget-object v0, p0, Lq8/ka;->a0:Lq8/M5;

    .line 71
    .line 72
    invoke-virtual {v0, v4}, Lq8/M5;->setPosition(I)V

    .line 73
    .line 74
    .line 75
    :cond_4
    iget-object p0, p0, Lq8/ka;->a0:Lq8/M5;

    .line 76
    .line 77
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->m()V

    .line 78
    .line 79
    .line 80
    return-void

    .line 81
    :catchall_0
    move-exception v0

    .line 82
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 83
    throw v0
.end method

.method public final v()Z
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-wide v0, p0, Lq8/ka;->b0:J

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
    iget-object p0, p0, Lq8/ka;->a0:Lq8/M5;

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
    iput-wide v0, p0, Lq8/ka;->b0:J

    .line 5
    .line 6
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 7
    iget-object v0, p0, Lq8/ka;->a0:Lq8/M5;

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
