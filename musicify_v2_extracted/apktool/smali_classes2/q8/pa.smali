.class public final Lq8/pa;
.super Lq8/oa;
.source "MusicApp"


# static fields
.field public static final m0:Landroidx/databinding/ViewDataBinding$f;

.field public static final n0:Landroid/util/SparseIntArray;


# instance fields
.field public l0:J


# direct methods
.method static constructor <clinit>()V
    .locals 5

    .line 1
    new-instance v0, Landroidx/databinding/ViewDataBinding$f;

    .line 2
    .line 3
    const/16 v1, 0x9

    .line 4
    .line 5
    invoke-direct {v0, v1}, Landroidx/databinding/ViewDataBinding$f;-><init>(I)V

    .line 6
    .line 7
    .line 8
    sput-object v0, Lq8/pa;->m0:Landroidx/databinding/ViewDataBinding$f;

    .line 9
    .line 10
    const-string v1, "layout_currently_playing_header"

    .line 11
    .line 12
    const-string v2, "layout_player_buttons"

    .line 13
    .line 14
    filled-new-array {v1, v2}, [Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    const/4 v2, 0x2

    .line 19
    const/4 v3, 0x3

    .line 20
    filled-new-array {v2, v3}, [I

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    const v3, 0x7f0d03ec

    .line 25
    .line 26
    .line 27
    const v4, 0x7f0d03ef

    .line 28
    .line 29
    .line 30
    filled-new-array {v3, v4}, [I

    .line 31
    .line 32
    .line 33
    move-result-object v3

    .line 34
    const/4 v4, 0x0

    .line 35
    invoke-virtual {v0, v4, v1, v2, v3}, Landroidx/databinding/ViewDataBinding$f;->a(I[Ljava/lang/String;[I[I)V

    .line 36
    .line 37
    .line 38
    const-string v1, "constraint_player_media_controls"

    .line 39
    .line 40
    filled-new-array {v1}, [Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v1

    .line 44
    const/4 v2, 0x4

    .line 45
    filled-new-array {v2}, [I

    .line 46
    .line 47
    .line 48
    move-result-object v2

    .line 49
    const v3, 0x7f0d01e1

    .line 50
    .line 51
    .line 52
    filled-new-array {v3}, [I

    .line 53
    .line 54
    .line 55
    move-result-object v3

    .line 56
    const/4 v4, 0x1

    .line 57
    invoke-virtual {v0, v4, v1, v2, v3}, Landroidx/databinding/ViewDataBinding$f;->a(I[Ljava/lang/String;[I[I)V

    .line 58
    .line 59
    .line 60
    new-instance v0, Landroid/util/SparseIntArray;

    .line 61
    .line 62
    invoke-direct {v0}, Landroid/util/SparseIntArray;-><init>()V

    .line 63
    .line 64
    .line 65
    sput-object v0, Lq8/pa;->n0:Landroid/util/SparseIntArray;

    .line 66
    .line 67
    const v1, 0x7f0a0a57

    .line 68
    .line 69
    .line 70
    const/4 v2, 0x5

    .line 71
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 72
    .line 73
    .line 74
    const v1, 0x7f0a0a58

    .line 75
    .line 76
    .line 77
    const/4 v2, 0x6

    .line 78
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 79
    .line 80
    .line 81
    const v1, 0x7f0a0938

    .line 82
    .line 83
    .line 84
    const/4 v2, 0x7

    .line 85
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 86
    .line 87
    .line 88
    const v1, 0x7f0a0919

    .line 89
    .line 90
    .line 91
    const/16 v2, 0x8

    .line 92
    .line 93
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 94
    .line 95
    .line 96
    return-void
.end method


# virtual methods
.method public final S(IILjava/lang/Object;)Z
    .locals 3

    .line 1
    const/4 v0, 0x1

    .line 2
    if-eqz p1, :cond_5

    .line 3
    .line 4
    if-eq p1, v0, :cond_4

    .line 5
    .line 6
    const/4 v1, 0x2

    .line 7
    if-eq p1, v1, :cond_3

    .line 8
    .line 9
    const/4 v1, 0x3

    .line 10
    if-eq p1, v1, :cond_2

    .line 11
    .line 12
    const/4 v1, 0x4

    .line 13
    if-eq p1, v1, :cond_1

    .line 14
    .line 15
    const/4 v1, 0x5

    .line 16
    if-eq p1, v1, :cond_0

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    check-cast p3, Lcom/apple/android/music/model/PlaybackItem;

    .line 20
    .line 21
    if-nez p2, :cond_6

    .line 22
    .line 23
    monitor-enter p0

    .line 24
    :try_start_0
    iget-wide p1, p0, Lq8/pa;->l0:J

    .line 25
    .line 26
    const-wide/16 v1, 0x20

    .line 27
    .line 28
    or-long/2addr p1, v1

    .line 29
    iput-wide p1, p0, Lq8/pa;->l0:J

    .line 30
    .line 31
    monitor-exit p0

    .line 32
    return v0

    .line 33
    :catchall_0
    move-exception p1

    .line 34
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 35
    throw p1

    .line 36
    :cond_1
    check-cast p3, Lcom/apple/android/music/model/CollectionItemView;

    .line 37
    .line 38
    if-nez p2, :cond_6

    .line 39
    .line 40
    monitor-enter p0

    .line 41
    :try_start_1
    iget-wide p1, p0, Lq8/pa;->l0:J

    .line 42
    .line 43
    const-wide/16 v1, 0x10

    .line 44
    .line 45
    or-long/2addr p1, v1

    .line 46
    iput-wide p1, p0, Lq8/pa;->l0:J

    .line 47
    .line 48
    monitor-exit p0

    .line 49
    return v0

    .line 50
    :catchall_1
    move-exception p1

    .line 51
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 52
    throw p1

    .line 53
    :cond_2
    check-cast p3, Lq8/t2;

    .line 54
    .line 55
    if-nez p2, :cond_6

    .line 56
    .line 57
    monitor-enter p0

    .line 58
    :try_start_2
    iget-wide p1, p0, Lq8/pa;->l0:J

    .line 59
    .line 60
    const-wide/16 v1, 0x8

    .line 61
    .line 62
    or-long/2addr p1, v1

    .line 63
    iput-wide p1, p0, Lq8/pa;->l0:J

    .line 64
    .line 65
    monitor-exit p0

    .line 66
    return v0

    .line 67
    :catchall_2
    move-exception p1

    .line 68
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 69
    throw p1

    .line 70
    :cond_3
    check-cast p3, Lq8/d8;

    .line 71
    .line 72
    if-nez p2, :cond_6

    .line 73
    .line 74
    monitor-enter p0

    .line 75
    :try_start_3
    iget-wide p1, p0, Lq8/pa;->l0:J

    .line 76
    .line 77
    const-wide/16 v1, 0x4

    .line 78
    .line 79
    or-long/2addr p1, v1

    .line 80
    iput-wide p1, p0, Lq8/pa;->l0:J

    .line 81
    .line 82
    monitor-exit p0

    .line 83
    return v0

    .line 84
    :catchall_3
    move-exception p1

    .line 85
    monitor-exit p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_3

    .line 86
    throw p1

    .line 87
    :cond_4
    check-cast p3, Lq8/h8;

    .line 88
    .line 89
    if-nez p2, :cond_6

    .line 90
    .line 91
    monitor-enter p0

    .line 92
    :try_start_4
    iget-wide p1, p0, Lq8/pa;->l0:J

    .line 93
    .line 94
    const-wide/16 v1, 0x2

    .line 95
    .line 96
    or-long/2addr p1, v1

    .line 97
    iput-wide p1, p0, Lq8/pa;->l0:J

    .line 98
    .line 99
    monitor-exit p0

    .line 100
    return v0

    .line 101
    :catchall_4
    move-exception p1

    .line 102
    monitor-exit p0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_4

    .line 103
    throw p1

    .line 104
    :cond_5
    check-cast p3, Lcom/apple/android/music/player/Y0;

    .line 105
    .line 106
    if-nez p2, :cond_6

    .line 107
    .line 108
    monitor-enter p0

    .line 109
    :try_start_5
    iget-wide p1, p0, Lq8/pa;->l0:J

    .line 110
    .line 111
    const-wide/16 v1, 0x1

    .line 112
    .line 113
    or-long/2addr p1, v1

    .line 114
    iput-wide p1, p0, Lq8/pa;->l0:J

    .line 115
    .line 116
    monitor-exit p0

    .line 117
    return v0

    .line 118
    :catchall_5
    move-exception p1

    .line 119
    monitor-exit p0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_5

    .line 120
    throw p1

    .line 121
    :cond_6
    :goto_0
    const/4 p0, 0x0

    .line 122
    return p0
.end method

.method public final j0(ILjava/lang/Object;)Z
    .locals 2

    .line 1
    const/16 v0, 0x14a

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-ne v0, p1, :cond_0

    .line 5
    .line 6
    check-cast p2, Lcom/apple/android/music/player/Y0;

    .line 7
    .line 8
    invoke-virtual {p0, p2}, Lq8/pa;->r0(Lcom/apple/android/music/player/Y0;)V

    .line 9
    .line 10
    .line 11
    return v1

    .line 12
    :cond_0
    const/16 v0, 0x5f

    .line 13
    .line 14
    if-ne v0, p1, :cond_1

    .line 15
    .line 16
    check-cast p2, Lcom/apple/android/music/player/e1;

    .line 17
    .line 18
    invoke-virtual {p0, p2}, Lq8/pa;->q0(Lcom/apple/android/music/player/e1;)V

    .line 19
    .line 20
    .line 21
    return v1

    .line 22
    :cond_1
    const/16 v0, 0x5b

    .line 23
    .line 24
    if-ne v0, p1, :cond_2

    .line 25
    .line 26
    check-cast p2, Lcom/apple/android/music/model/CollectionItemView;

    .line 27
    .line 28
    invoke-virtual {p0, p2}, Lq8/pa;->o0(Lcom/apple/android/music/model/CollectionItemView;)V

    .line 29
    .line 30
    .line 31
    return v1

    .line 32
    :cond_2
    const/16 v0, 0x5c

    .line 33
    .line 34
    if-ne v0, p1, :cond_3

    .line 35
    .line 36
    check-cast p2, Lcom/apple/android/music/model/PlaybackItem;

    .line 37
    .line 38
    invoke-virtual {p0, p2}, Lq8/pa;->p0(Lcom/apple/android/music/model/PlaybackItem;)V

    .line 39
    .line 40
    .line 41
    return v1

    .line 42
    :cond_3
    const/16 v0, 0x15

    .line 43
    .line 44
    if-ne v0, p1, :cond_4

    .line 45
    .line 46
    check-cast p2, Ljava/lang/String;

    .line 47
    .line 48
    invoke-virtual {p0, p2}, Lq8/pa;->setArtistId(Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    return v1

    .line 52
    :cond_4
    const/4 p0, 0x0

    .line 53
    return p0
.end method

.method public final l()V
    .locals 15

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-wide v0, p0, Lq8/pa;->l0:J

    .line 3
    .line 4
    const-wide/16 v2, 0x0

    .line 5
    .line 6
    iput-wide v2, p0, Lq8/pa;->l0:J

    .line 7
    .line 8
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 9
    iget-object v4, p0, Lq8/oa;->j0:Lcom/apple/android/music/player/Y0;

    .line 10
    .line 11
    iget-object v5, p0, Lq8/oa;->g0:Lcom/apple/android/music/player/e1;

    .line 12
    .line 13
    iget-object v6, p0, Lq8/oa;->i0:Lcom/apple/android/music/model/CollectionItemView;

    .line 14
    .line 15
    iget-object v7, p0, Lq8/oa;->h0:Lcom/apple/android/music/model/PlaybackItem;

    .line 16
    .line 17
    iget-object v8, p0, Lq8/oa;->k0:Ljava/lang/String;

    .line 18
    .line 19
    const-wide/16 v9, 0x101

    .line 20
    .line 21
    and-long/2addr v9, v0

    .line 22
    cmp-long v9, v9, v2

    .line 23
    .line 24
    const-wide/16 v10, 0x140

    .line 25
    .line 26
    and-long/2addr v10, v0

    .line 27
    cmp-long v10, v10, v2

    .line 28
    .line 29
    const-wide/16 v11, 0x110

    .line 30
    .line 31
    and-long/2addr v11, v0

    .line 32
    cmp-long v11, v11, v2

    .line 33
    .line 34
    const-wide/16 v12, 0x120

    .line 35
    .line 36
    and-long/2addr v12, v0

    .line 37
    cmp-long v12, v12, v2

    .line 38
    .line 39
    const-wide/16 v13, 0x180

    .line 40
    .line 41
    and-long/2addr v0, v13

    .line 42
    cmp-long v0, v0, v2

    .line 43
    .line 44
    if-eqz v11, :cond_0

    .line 45
    .line 46
    iget-object v1, p0, Lq8/oa;->Z:Lq8/d8;

    .line 47
    .line 48
    invoke-virtual {v1, v6}, Lq8/d8;->o0(Lcom/apple/android/music/model/CollectionItemView;)V

    .line 49
    .line 50
    .line 51
    iget-object v1, p0, Lq8/oa;->b0:Lq8/t2;

    .line 52
    .line 53
    invoke-virtual {v1, v6}, Lq8/t2;->o0(Lcom/apple/android/music/model/CollectionItemView;)V

    .line 54
    .line 55
    .line 56
    :cond_0
    if-eqz v12, :cond_1

    .line 57
    .line 58
    iget-object v1, p0, Lq8/oa;->Z:Lq8/d8;

    .line 59
    .line 60
    invoke-virtual {v1, v7}, Lq8/d8;->p0(Lcom/apple/android/music/model/PlaybackItem;)V

    .line 61
    .line 62
    .line 63
    iget-object v1, p0, Lq8/oa;->b0:Lq8/t2;

    .line 64
    .line 65
    invoke-virtual {v1, v7}, Lq8/t2;->p0(Lcom/apple/android/music/model/PlaybackItem;)V

    .line 66
    .line 67
    .line 68
    :cond_1
    if-eqz v10, :cond_2

    .line 69
    .line 70
    iget-object v1, p0, Lq8/oa;->Z:Lq8/d8;

    .line 71
    .line 72
    invoke-virtual {v1, v5}, Lq8/d8;->q0(Lcom/apple/android/music/player/e1;)V

    .line 73
    .line 74
    .line 75
    iget-object v1, p0, Lq8/oa;->a0:Lq8/h8;

    .line 76
    .line 77
    invoke-virtual {v1, v5}, Lq8/h8;->o0(Lcom/apple/android/music/player/e1;)V

    .line 78
    .line 79
    .line 80
    iget-object v1, p0, Lq8/oa;->b0:Lq8/t2;

    .line 81
    .line 82
    invoke-virtual {v1, v5}, Lq8/t2;->q0(Lcom/apple/android/music/player/e1;)V

    .line 83
    .line 84
    .line 85
    :cond_2
    if-eqz v0, :cond_3

    .line 86
    .line 87
    iget-object v0, p0, Lq8/oa;->Z:Lq8/d8;

    .line 88
    .line 89
    invoke-virtual {v0, v8}, Lq8/d8;->setArtistId(Ljava/lang/String;)V

    .line 90
    .line 91
    .line 92
    :cond_3
    if-eqz v9, :cond_4

    .line 93
    .line 94
    iget-object v0, p0, Lq8/oa;->a0:Lq8/h8;

    .line 95
    .line 96
    invoke-virtual {v0, v4}, Lq8/h8;->p0(Lcom/apple/android/music/player/Y0;)V

    .line 97
    .line 98
    .line 99
    iget-object v0, p0, Lq8/oa;->b0:Lq8/t2;

    .line 100
    .line 101
    invoke-virtual {v0, v4}, Lq8/t2;->w0(Lcom/apple/android/music/player/Y0;)V

    .line 102
    .line 103
    .line 104
    :cond_4
    iget-object v0, p0, Lq8/oa;->Z:Lq8/d8;

    .line 105
    .line 106
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->m()V

    .line 107
    .line 108
    .line 109
    iget-object v0, p0, Lq8/oa;->a0:Lq8/h8;

    .line 110
    .line 111
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->m()V

    .line 112
    .line 113
    .line 114
    iget-object p0, p0, Lq8/oa;->b0:Lq8/t2;

    .line 115
    .line 116
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->m()V

    .line 117
    .line 118
    .line 119
    return-void

    .line 120
    :catchall_0
    move-exception v0

    .line 121
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 122
    throw v0
.end method

.method public final o0(Lcom/apple/android/music/model/CollectionItemView;)V
    .locals 4

    .line 1
    const/4 v0, 0x4

    .line 2
    invoke-virtual {p0, v0, p1}, Landroidx/databinding/ViewDataBinding;->n0(ILandroidx/databinding/h;)V

    .line 3
    .line 4
    .line 5
    iput-object p1, p0, Lq8/oa;->i0:Lcom/apple/android/music/model/CollectionItemView;

    .line 6
    .line 7
    monitor-enter p0

    .line 8
    :try_start_0
    iget-wide v0, p0, Lq8/pa;->l0:J

    .line 9
    .line 10
    const-wide/16 v2, 0x10

    .line 11
    .line 12
    or-long/2addr v0, v2

    .line 13
    iput-wide v0, p0, Lq8/pa;->l0:J

    .line 14
    .line 15
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 16
    const/16 p1, 0x5b

    .line 17
    .line 18
    invoke-virtual {p0, p1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 22
    .line 23
    .line 24
    return-void

    .line 25
    :catchall_0
    move-exception p1

    .line 26
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 27
    throw p1
.end method

.method public final p0(Lcom/apple/android/music/model/PlaybackItem;)V
    .locals 4

    .line 1
    const/4 v0, 0x5

    .line 2
    invoke-virtual {p0, v0, p1}, Landroidx/databinding/ViewDataBinding;->n0(ILandroidx/databinding/h;)V

    .line 3
    .line 4
    .line 5
    iput-object p1, p0, Lq8/oa;->h0:Lcom/apple/android/music/model/PlaybackItem;

    .line 6
    .line 7
    monitor-enter p0

    .line 8
    :try_start_0
    iget-wide v0, p0, Lq8/pa;->l0:J

    .line 9
    .line 10
    const-wide/16 v2, 0x20

    .line 11
    .line 12
    or-long/2addr v0, v2

    .line 13
    iput-wide v0, p0, Lq8/pa;->l0:J

    .line 14
    .line 15
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 16
    const/16 p1, 0x5c

    .line 17
    .line 18
    invoke-virtual {p0, p1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 22
    .line 23
    .line 24
    return-void

    .line 25
    :catchall_0
    move-exception p1

    .line 26
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 27
    throw p1
.end method

.method public final q0(Lcom/apple/android/music/player/e1;)V
    .locals 4

    .line 1
    iput-object p1, p0, Lq8/oa;->g0:Lcom/apple/android/music/player/e1;

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/pa;->l0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x40

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/pa;->l0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    const/16 p1, 0x5f

    .line 13
    .line 14
    invoke-virtual {p0, p1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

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
    move-exception p1

    .line 22
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 23
    throw p1
.end method

.method public final r0(Lcom/apple/android/music/player/Y0;)V
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, v0, p1}, Landroidx/databinding/ViewDataBinding;->n0(ILandroidx/databinding/h;)V

    .line 3
    .line 4
    .line 5
    iput-object p1, p0, Lq8/oa;->j0:Lcom/apple/android/music/player/Y0;

    .line 6
    .line 7
    monitor-enter p0

    .line 8
    :try_start_0
    iget-wide v0, p0, Lq8/pa;->l0:J

    .line 9
    .line 10
    const-wide/16 v2, 0x1

    .line 11
    .line 12
    or-long/2addr v0, v2

    .line 13
    iput-wide v0, p0, Lq8/pa;->l0:J

    .line 14
    .line 15
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 16
    const/16 p1, 0x14a

    .line 17
    .line 18
    invoke-virtual {p0, p1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 22
    .line 23
    .line 24
    return-void

    .line 25
    :catchall_0
    move-exception p1

    .line 26
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 27
    throw p1
.end method

.method public final setArtistId(Ljava/lang/String;)V
    .locals 4

    .line 1
    iput-object p1, p0, Lq8/oa;->k0:Ljava/lang/String;

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/pa;->l0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x80

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/pa;->l0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    const/16 p1, 0x15

    .line 13
    .line 14
    invoke-virtual {p0, p1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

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
    move-exception p1

    .line 22
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 23
    throw p1
.end method

.method public final v()Z
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-wide v0, p0, Lq8/pa;->l0:J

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
    iget-object v0, p0, Lq8/oa;->Z:Lq8/d8;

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
    iget-object v0, p0, Lq8/oa;->a0:Lq8/h8;

    .line 26
    .line 27
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->v()Z

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    if-eqz v0, :cond_2

    .line 32
    .line 33
    return v1

    .line 34
    :cond_2
    iget-object p0, p0, Lq8/oa;->b0:Lq8/t2;

    .line 35
    .line 36
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->v()Z

    .line 37
    .line 38
    .line 39
    move-result p0

    .line 40
    if-eqz p0, :cond_3

    .line 41
    .line 42
    return v1

    .line 43
    :cond_3
    const/4 p0, 0x0

    .line 44
    return p0

    .line 45
    :goto_0
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 46
    throw v0
.end method

.method public final x()V
    .locals 2

    .line 1
    monitor-enter p0

    .line 2
    const-wide/16 v0, 0x100

    .line 3
    .line 4
    :try_start_0
    iput-wide v0, p0, Lq8/pa;->l0:J

    .line 5
    .line 6
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 7
    iget-object v0, p0, Lq8/oa;->Z:Lq8/d8;

    .line 8
    .line 9
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->x()V

    .line 10
    .line 11
    .line 12
    iget-object v0, p0, Lq8/oa;->a0:Lq8/h8;

    .line 13
    .line 14
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->x()V

    .line 15
    .line 16
    .line 17
    iget-object v0, p0, Lq8/oa;->b0:Lq8/t2;

    .line 18
    .line 19
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->x()V

    .line 20
    .line 21
    .line 22
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 23
    .line 24
    .line 25
    return-void

    .line 26
    :catchall_0
    move-exception v0

    .line 27
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 28
    throw v0
.end method
