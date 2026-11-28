.class public final Lq8/md;
.super Lq8/ld;
.source "MusicApp"

# interfaces
.implements LU8/b$a;
.implements LU8/c$a;


# static fields
.field public static final o0:Landroid/util/SparseIntArray;


# instance fields
.field public final j0:Lcom/apple/android/music/common/views/CustomTextView;

.field public final k0:LU8/b;

.field public final l0:LU8/b;

.field public final m0:LU8/c;

.field public n0:J


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Landroid/util/SparseIntArray;

    .line 2
    .line 3
    invoke-direct {v0}, Landroid/util/SparseIntArray;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lq8/md;->o0:Landroid/util/SparseIntArray;

    .line 7
    .line 8
    const v1, 0x7f0a030c

    .line 9
    .line 10
    .line 11
    const/4 v2, 0x5

    .line 12
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 13
    .line 14
    .line 15
    const v1, 0x7f0a0686

    .line 16
    .line 17
    .line 18
    const/4 v2, 0x6

    .line 19
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 20
    .line 21
    .line 22
    const v1, 0x7f0a0ac5

    .line 23
    .line 24
    .line 25
    const/4 v2, 0x7

    .line 26
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 27
    .line 28
    .line 29
    return-void
.end method

.method public constructor <init>(Landroidx/databinding/f;Landroid/view/View;)V
    .locals 12

    .line 1
    sget-object v0, Lq8/md;->o0:Landroid/util/SparseIntArray;

    .line 2
    .line 3
    const/16 v1, 0x8

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-static {p1, p2, v1, v2, v0}, Landroidx/databinding/ViewDataBinding;->C(Landroidx/databinding/f;Landroid/view/View;ILandroidx/databinding/ViewDataBinding$f;Landroid/util/SparseIntArray;)[Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    const/4 v1, 0x5

    .line 11
    aget-object v1, v0, v1

    .line 12
    .line 13
    move-object v6, v1

    .line 14
    check-cast v6, Landroid/view/View;

    .line 15
    .line 16
    const/4 v1, 0x1

    .line 17
    aget-object v3, v0, v1

    .line 18
    .line 19
    move-object v7, v3

    .line 20
    check-cast v7, Lcom/apple/android/music/common/CustomImageView;

    .line 21
    .line 22
    const/4 v3, 0x6

    .line 23
    aget-object v3, v0, v3

    .line 24
    .line 25
    check-cast v3, Landroid/widget/FrameLayout;

    .line 26
    .line 27
    const/4 v3, 0x4

    .line 28
    aget-object v3, v0, v3

    .line 29
    .line 30
    move-object v8, v3

    .line 31
    check-cast v8, Lcom/apple/android/music/common/TrackDownloadButton;

    .line 32
    .line 33
    const/4 v3, 0x0

    .line 34
    aget-object v3, v0, v3

    .line 35
    .line 36
    move-object v9, v3

    .line 37
    check-cast v9, Landroid/widget/FrameLayout;

    .line 38
    .line 39
    const/4 v3, 0x7

    .line 40
    aget-object v3, v0, v3

    .line 41
    .line 42
    check-cast v3, Landroid/widget/LinearLayout;

    .line 43
    .line 44
    const/4 v11, 0x2

    .line 45
    aget-object v3, v0, v11

    .line 46
    .line 47
    move-object v10, v3

    .line 48
    check-cast v10, Lcom/apple/android/music/common/views/CustomTextView;

    .line 49
    .line 50
    move-object v3, p0

    .line 51
    move-object v4, p1

    .line 52
    move-object v5, p2

    .line 53
    invoke-direct/range {v3 .. v10}, Lq8/ld;-><init>(Landroidx/databinding/f;Landroid/view/View;Landroid/view/View;Lcom/apple/android/music/common/CustomImageView;Lcom/apple/android/music/common/TrackDownloadButton;Landroid/widget/FrameLayout;Lcom/apple/android/music/common/views/CustomTextView;)V

    .line 54
    .line 55
    .line 56
    const-wide/16 p0, -0x1

    .line 57
    .line 58
    iput-wide p0, v3, Lq8/md;->n0:J

    .line 59
    .line 60
    const-class p0, Lq8/w0;

    .line 61
    .line 62
    invoke-virtual {v3, p0}, Landroidx/databinding/ViewDataBinding;->k(Ljava/lang/Class;)V

    .line 63
    .line 64
    .line 65
    iget-object p0, v3, Lq8/ld;->Y:Lcom/apple/android/music/common/CustomImageView;

    .line 66
    .line 67
    invoke-virtual {p0, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 68
    .line 69
    .line 70
    iget-object p0, v3, Lq8/ld;->Z:Lcom/apple/android/music/common/TrackDownloadButton;

    .line 71
    .line 72
    invoke-virtual {p0, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 73
    .line 74
    .line 75
    const/4 p0, 0x3

    .line 76
    aget-object p1, v0, p0

    .line 77
    .line 78
    check-cast p1, Lcom/apple/android/music/common/views/CustomTextView;

    .line 79
    .line 80
    iput-object p1, v3, Lq8/md;->j0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 81
    .line 82
    invoke-virtual {p1, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 83
    .line 84
    .line 85
    iget-object p1, v3, Lq8/ld;->a0:Landroid/widget/FrameLayout;

    .line 86
    .line 87
    invoke-virtual {p1, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 88
    .line 89
    .line 90
    iget-object p1, v3, Lq8/ld;->b0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 91
    .line 92
    invoke-virtual {p1, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 93
    .line 94
    .line 95
    const p1, 0x7f0a02dc

    .line 96
    .line 97
    .line 98
    invoke-virtual {v5, p1, v3}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 99
    .line 100
    .line 101
    new-instance p1, LU8/b;

    .line 102
    .line 103
    invoke-direct {p1, v3, p0}, LU8/b;-><init>(LU8/b$a;I)V

    .line 104
    .line 105
    .line 106
    iput-object p1, v3, Lq8/md;->k0:LU8/b;

    .line 107
    .line 108
    new-instance p0, LU8/b;

    .line 109
    .line 110
    invoke-direct {p0, v3, v1}, LU8/b;-><init>(LU8/b$a;I)V

    .line 111
    .line 112
    .line 113
    iput-object p0, v3, Lq8/md;->l0:LU8/b;

    .line 114
    .line 115
    new-instance p0, LU8/c;

    .line 116
    .line 117
    invoke-direct {p0, v3, v11}, LU8/c;-><init>(LU8/c$a;I)V

    .line 118
    .line 119
    .line 120
    iput-object p0, v3, Lq8/md;->m0:LU8/c;

    .line 121
    .line 122
    invoke-virtual {v3}, Lq8/md;->x()V

    .line 123
    .line 124
    .line 125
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
    const/4 p1, 0x1

    .line 7
    if-nez p2, :cond_1

    .line 8
    .line 9
    monitor-enter p0

    .line 10
    :try_start_0
    iget-wide p2, p0, Lq8/md;->n0:J

    .line 11
    .line 12
    const-wide/16 v0, 0x1

    .line 13
    .line 14
    or-long/2addr p2, v0

    .line 15
    iput-wide p2, p0, Lq8/md;->n0:J

    .line 16
    .line 17
    monitor-exit p0

    .line 18
    return p1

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
    const/16 p3, 0xbe

    .line 23
    .line 24
    if-ne p2, p3, :cond_2

    .line 25
    .line 26
    monitor-enter p0

    .line 27
    :try_start_1
    iget-wide p2, p0, Lq8/md;->n0:J

    .line 28
    .line 29
    const-wide/16 v0, 0x80

    .line 30
    .line 31
    or-long/2addr p2, v0

    .line 32
    iput-wide p2, p0, Lq8/md;->n0:J

    .line 33
    .line 34
    monitor-exit p0

    .line 35
    return p1

    .line 36
    :catchall_1
    move-exception p1

    .line 37
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 38
    throw p1

    .line 39
    :cond_2
    const/16 p3, 0xbf

    .line 40
    .line 41
    if-ne p2, p3, :cond_3

    .line 42
    .line 43
    monitor-enter p0

    .line 44
    :try_start_2
    iget-wide p2, p0, Lq8/md;->n0:J

    .line 45
    .line 46
    const-wide/16 v0, 0x100

    .line 47
    .line 48
    or-long/2addr p2, v0

    .line 49
    iput-wide p2, p0, Lq8/md;->n0:J

    .line 50
    .line 51
    monitor-exit p0

    .line 52
    return p1

    .line 53
    :catchall_2
    move-exception p1

    .line 54
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 55
    throw p1

    .line 56
    :cond_3
    const/16 p3, 0x1b9

    .line 57
    .line 58
    if-ne p2, p3, :cond_4

    .line 59
    .line 60
    monitor-enter p0

    .line 61
    :try_start_3
    iget-wide p2, p0, Lq8/md;->n0:J

    .line 62
    .line 63
    const-wide/16 v0, 0x200

    .line 64
    .line 65
    or-long/2addr p2, v0

    .line 66
    iput-wide p2, p0, Lq8/md;->n0:J

    .line 67
    .line 68
    monitor-exit p0

    .line 69
    return p1

    .line 70
    :catchall_3
    move-exception p1

    .line 71
    monitor-exit p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_3

    .line 72
    throw p1

    .line 73
    :cond_4
    const/16 p3, 0x89

    .line 74
    .line 75
    if-ne p2, p3, :cond_5

    .line 76
    .line 77
    monitor-enter p0

    .line 78
    :try_start_4
    iget-wide p2, p0, Lq8/md;->n0:J

    .line 79
    .line 80
    const-wide/16 v0, 0x400

    .line 81
    .line 82
    or-long/2addr p2, v0

    .line 83
    iput-wide p2, p0, Lq8/md;->n0:J

    .line 84
    .line 85
    monitor-exit p0

    .line 86
    return p1

    .line 87
    :catchall_4
    move-exception p1

    .line 88
    monitor-exit p0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_4

    .line 89
    throw p1

    .line 90
    :cond_5
    const/16 p3, 0x1a7

    .line 91
    .line 92
    if-ne p2, p3, :cond_6

    .line 93
    .line 94
    monitor-enter p0

    .line 95
    :try_start_5
    iget-wide p2, p0, Lq8/md;->n0:J

    .line 96
    .line 97
    const-wide/16 v0, 0x800

    .line 98
    .line 99
    or-long/2addr p2, v0

    .line 100
    iput-wide p2, p0, Lq8/md;->n0:J

    .line 101
    .line 102
    monitor-exit p0

    .line 103
    return p1

    .line 104
    :catchall_5
    move-exception p1

    .line 105
    monitor-exit p0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_5

    .line 106
    throw p1

    .line 107
    :cond_6
    :goto_0
    const/4 p0, 0x0

    .line 108
    return p0
.end method

.method public final a(Landroid/view/View;I)V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    if-eq p2, v0, :cond_1

    .line 3
    .line 4
    const/4 v0, 0x3

    .line 5
    if-eq p2, v0, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    iget-object p2, p0, Lq8/ld;->d0:Lcom/apple/android/music/common/R0;

    .line 9
    .line 10
    iget-object p0, p0, Lq8/ld;->c0:Lcom/apple/android/music/model/CollectionItemView;

    .line 11
    .line 12
    if-eqz p2, :cond_2

    .line 13
    .line 14
    invoke-interface {p2, p1, p0}, Lcom/apple/android/music/common/R0;->t(Landroid/view/View;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 15
    .line 16
    .line 17
    return-void

    .line 18
    :cond_1
    iget-object p2, p0, Lq8/ld;->d0:Lcom/apple/android/music/common/R0;

    .line 19
    .line 20
    iget v0, p0, Lq8/ld;->e0:I

    .line 21
    .line 22
    iget-object p0, p0, Lq8/ld;->c0:Lcom/apple/android/music/model/CollectionItemView;

    .line 23
    .line 24
    if-eqz p2, :cond_2

    .line 25
    .line 26
    invoke-interface {p2, v0, p1, p0}, Lcom/apple/android/music/common/R0;->z(ILandroid/view/View;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 27
    .line 28
    .line 29
    :cond_2
    :goto_0
    return-void
.end method

.method public final c(Landroid/view/View;)Z
    .locals 2

    .line 1
    iget-object v0, p0, Lq8/ld;->d0:Lcom/apple/android/music/common/R0;

    .line 2
    .line 3
    iget v1, p0, Lq8/ld;->e0:I

    .line 4
    .line 5
    iget-object p0, p0, Lq8/ld;->c0:Lcom/apple/android/music/model/CollectionItemView;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-interface {v0, v1, p1, p0}, Lcom/apple/android/music/common/R0;->s(ILandroid/view/View;Lcom/apple/android/music/model/CollectionItemView;)Z

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    return p0

    .line 14
    :cond_0
    const/4 p0, 0x0

    .line 15
    return p0
.end method

.method public final j0(ILjava/lang/Object;)Z
    .locals 5

    .line 1
    const/4 v0, 0x1

    .line 2
    const/16 v1, 0xdb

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
    iput-boolean p1, p0, Lq8/ld;->g0:Z

    .line 13
    .line 14
    monitor-enter p0

    .line 15
    :try_start_0
    iget-wide p1, p0, Lq8/md;->n0:J

    .line 16
    .line 17
    const-wide/16 v2, 0x2

    .line 18
    .line 19
    or-long/2addr p1, v2

    .line 20
    iput-wide p1, p0, Lq8/md;->n0:J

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
    const/16 v1, 0xd

    .line 34
    .line 35
    if-ne v1, p1, :cond_1

    .line 36
    .line 37
    check-cast p2, Ljava/lang/Boolean;

    .line 38
    .line 39
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 40
    .line 41
    .line 42
    move-result p1

    .line 43
    iput-boolean p1, p0, Lq8/ld;->h0:Z

    .line 44
    .line 45
    monitor-enter p0

    .line 46
    :try_start_2
    iget-wide p1, p0, Lq8/md;->n0:J

    .line 47
    .line 48
    const-wide/16 v2, 0x4

    .line 49
    .line 50
    or-long/2addr p1, v2

    .line 51
    iput-wide p1, p0, Lq8/md;->n0:J

    .line 52
    .line 53
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 54
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 55
    .line 56
    .line 57
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 58
    .line 59
    .line 60
    return v0

    .line 61
    :catchall_1
    move-exception p1

    .line 62
    :try_start_3
    monitor-exit p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 63
    throw p1

    .line 64
    :cond_1
    const/16 v1, 0x150

    .line 65
    .line 66
    if-ne v1, p1, :cond_2

    .line 67
    .line 68
    check-cast p2, Ljava/lang/Integer;

    .line 69
    .line 70
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 71
    .line 72
    .line 73
    move-result p1

    .line 74
    iput p1, p0, Lq8/ld;->e0:I

    .line 75
    .line 76
    monitor-enter p0

    .line 77
    :try_start_4
    iget-wide p1, p0, Lq8/md;->n0:J

    .line 78
    .line 79
    const-wide/16 v2, 0x8

    .line 80
    .line 81
    or-long/2addr p1, v2

    .line 82
    iput-wide p1, p0, Lq8/md;->n0:J

    .line 83
    .line 84
    monitor-exit p0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 85
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 86
    .line 87
    .line 88
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 89
    .line 90
    .line 91
    return v0

    .line 92
    :catchall_2
    move-exception p1

    .line 93
    :try_start_5
    monitor-exit p0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    .line 94
    throw p1

    .line 95
    :cond_2
    const/16 v1, 0x2d

    .line 96
    .line 97
    if-ne v1, p1, :cond_3

    .line 98
    .line 99
    check-cast p2, Lq8/w0;

    .line 100
    .line 101
    iput-object p2, p0, Lq8/ld;->i0:Lq8/w0;

    .line 102
    .line 103
    monitor-enter p0

    .line 104
    :try_start_6
    iget-wide p1, p0, Lq8/md;->n0:J

    .line 105
    .line 106
    const-wide/16 v2, 0x10

    .line 107
    .line 108
    or-long/2addr p1, v2

    .line 109
    iput-wide p1, p0, Lq8/md;->n0:J

    .line 110
    .line 111
    monitor-exit p0
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_3

    .line 112
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 113
    .line 114
    .line 115
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 116
    .line 117
    .line 118
    return v0

    .line 119
    :catchall_3
    move-exception p1

    .line 120
    :try_start_7
    monitor-exit p0
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_3

    .line 121
    throw p1

    .line 122
    :cond_3
    const/16 v1, 0xe9

    .line 123
    .line 124
    if-ne v1, p1, :cond_4

    .line 125
    .line 126
    check-cast p2, Ljava/lang/Boolean;

    .line 127
    .line 128
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 129
    .line 130
    .line 131
    move-result p1

    .line 132
    iput-boolean p1, p0, Lq8/ld;->f0:Z

    .line 133
    .line 134
    monitor-enter p0

    .line 135
    :try_start_8
    iget-wide p1, p0, Lq8/md;->n0:J

    .line 136
    .line 137
    const-wide/16 v2, 0x20

    .line 138
    .line 139
    or-long/2addr p1, v2

    .line 140
    iput-wide p1, p0, Lq8/md;->n0:J

    .line 141
    .line 142
    monitor-exit p0
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_4

    .line 143
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 144
    .line 145
    .line 146
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 147
    .line 148
    .line 149
    return v0

    .line 150
    :catchall_4
    move-exception p1

    .line 151
    :try_start_9
    monitor-exit p0
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_4

    .line 152
    throw p1

    .line 153
    :cond_4
    const/4 v1, 0x0

    .line 154
    const/16 v2, 0x5c

    .line 155
    .line 156
    if-ne v2, p1, :cond_5

    .line 157
    .line 158
    check-cast p2, Lcom/apple/android/music/model/CollectionItemView;

    .line 159
    .line 160
    invoke-virtual {p0, v1, p2}, Landroidx/databinding/ViewDataBinding;->n0(ILandroidx/databinding/h;)V

    .line 161
    .line 162
    .line 163
    iput-object p2, p0, Lq8/ld;->c0:Lcom/apple/android/music/model/CollectionItemView;

    .line 164
    .line 165
    monitor-enter p0

    .line 166
    :try_start_a
    iget-wide p1, p0, Lq8/md;->n0:J

    .line 167
    .line 168
    const-wide/16 v3, 0x1

    .line 169
    .line 170
    or-long/2addr p1, v3

    .line 171
    iput-wide p1, p0, Lq8/md;->n0:J

    .line 172
    .line 173
    monitor-exit p0
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_5

    .line 174
    invoke-virtual {p0, v2}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 175
    .line 176
    .line 177
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 178
    .line 179
    .line 180
    return v0

    .line 181
    :catchall_5
    move-exception p1

    .line 182
    :try_start_b
    monitor-exit p0
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_5

    .line 183
    throw p1

    .line 184
    :cond_5
    const/16 v2, 0x5f

    .line 185
    .line 186
    if-ne v2, p1, :cond_6

    .line 187
    .line 188
    check-cast p2, Lcom/apple/android/music/common/R0;

    .line 189
    .line 190
    iput-object p2, p0, Lq8/ld;->d0:Lcom/apple/android/music/common/R0;

    .line 191
    .line 192
    monitor-enter p0

    .line 193
    :try_start_c
    iget-wide p1, p0, Lq8/md;->n0:J

    .line 194
    .line 195
    const-wide/16 v3, 0x40

    .line 196
    .line 197
    or-long/2addr p1, v3

    .line 198
    iput-wide p1, p0, Lq8/md;->n0:J

    .line 199
    .line 200
    monitor-exit p0
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_6

    .line 201
    invoke-virtual {p0, v2}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 202
    .line 203
    .line 204
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 205
    .line 206
    .line 207
    return v0

    .line 208
    :catchall_6
    move-exception p1

    .line 209
    :try_start_d
    monitor-exit p0
    :try_end_d
    .catchall {:try_start_d .. :try_end_d} :catchall_6

    .line 210
    throw p1

    .line 211
    :cond_6
    return v1
.end method

.method public final l()V
    .locals 36

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v2, v1, Lq8/md;->n0:J

    .line 5
    .line 6
    const-wide/16 v4, 0x0

    .line 7
    .line 8
    iput-wide v4, v1, Lq8/md;->n0:J

    .line 9
    .line 10
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    iget-boolean v10, v1, Lq8/ld;->g0:Z

    .line 12
    .line 13
    iget-boolean v11, v1, Lq8/ld;->h0:Z

    .line 14
    .line 15
    iget v13, v1, Lq8/ld;->e0:I

    .line 16
    .line 17
    iget-object v8, v1, Lq8/ld;->i0:Lq8/w0;

    .line 18
    .line 19
    iget-boolean v12, v1, Lq8/ld;->f0:Z

    .line 20
    .line 21
    iget-object v7, v1, Lq8/ld;->c0:Lcom/apple/android/music/model/CollectionItemView;

    .line 22
    .line 23
    iget-object v9, v1, Lq8/ld;->d0:Lcom/apple/android/music/common/R0;

    .line 24
    .line 25
    const-wide/16 v14, 0x1fff

    .line 26
    .line 27
    and-long/2addr v14, v2

    .line 28
    cmp-long v0, v14, v4

    .line 29
    .line 30
    const-wide/16 v14, 0x1181

    .line 31
    .line 32
    const-wide/16 v25, 0x1601

    .line 33
    .line 34
    const-wide/16 v16, 0x1001

    .line 35
    .line 36
    const-wide/16 v27, 0x1801

    .line 37
    .line 38
    const/4 v6, 0x0

    .line 39
    move-wide/from16 v29, v4

    .line 40
    .line 41
    const/4 v5, 0x0

    .line 42
    if-eqz v0, :cond_9

    .line 43
    .line 44
    and-long v18, v2, v27

    .line 45
    .line 46
    cmp-long v0, v18, v29

    .line 47
    .line 48
    if-eqz v0, :cond_4

    .line 49
    .line 50
    if-eqz v7, :cond_0

    .line 51
    .line 52
    invoke-interface {v7}, Lcom/apple/android/music/model/CollectionItemView;->getSubTitle()Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object v18

    .line 56
    goto :goto_0

    .line 57
    :cond_0
    move-object/from16 v18, v6

    .line 58
    .line 59
    :goto_0
    if-nez v18, :cond_1

    .line 60
    .line 61
    const/16 v18, 0x1

    .line 62
    .line 63
    goto :goto_1

    .line 64
    :cond_1
    const/16 v18, 0x0

    .line 65
    .line 66
    :goto_1
    if-eqz v0, :cond_3

    .line 67
    .line 68
    if-eqz v18, :cond_2

    .line 69
    .line 70
    const-wide/16 v19, 0x4000

    .line 71
    .line 72
    :goto_2
    or-long v2, v2, v19

    .line 73
    .line 74
    goto :goto_3

    .line 75
    :cond_2
    const-wide/16 v19, 0x2000

    .line 76
    .line 77
    goto :goto_2

    .line 78
    :cond_3
    :goto_3
    if-eqz v18, :cond_4

    .line 79
    .line 80
    const/16 v0, 0x8

    .line 81
    .line 82
    goto :goto_4

    .line 83
    :cond_4
    const/4 v0, 0x0

    .line 84
    :goto_4
    and-long v18, v2, v16

    .line 85
    .line 86
    cmp-long v18, v18, v29

    .line 87
    .line 88
    if-eqz v18, :cond_5

    .line 89
    .line 90
    invoke-static {v7}, Lq8/I8;->I(Lcom/apple/android/music/model/CollectionItemView;)I

    .line 91
    .line 92
    .line 93
    move-result v18

    .line 94
    if-eqz v7, :cond_6

    .line 95
    .line 96
    invoke-interface {v7}, Lcom/apple/android/music/model/CollectionItemView;->getImageAspectRatio()F

    .line 97
    .line 98
    .line 99
    move-result v5

    .line 100
    goto :goto_5

    .line 101
    :cond_5
    const/16 v18, 0x0

    .line 102
    .line 103
    :cond_6
    :goto_5
    and-long v19, v2, v25

    .line 104
    .line 105
    cmp-long v19, v19, v29

    .line 106
    .line 107
    if-eqz v19, :cond_7

    .line 108
    .line 109
    if-eqz v7, :cond_7

    .line 110
    .line 111
    invoke-interface {v7}, Lcom/apple/android/music/model/CollectionItemView;->isExplicit()Z

    .line 112
    .line 113
    .line 114
    move-result v19

    .line 115
    invoke-interface {v7}, Lcom/apple/android/music/model/CollectionItemView;->getTitle()Ljava/lang/String;

    .line 116
    .line 117
    .line 118
    move-result-object v20

    .line 119
    goto :goto_6

    .line 120
    :cond_7
    move-object/from16 v20, v6

    .line 121
    .line 122
    const/16 v19, 0x0

    .line 123
    .line 124
    :goto_6
    and-long v21, v2, v14

    .line 125
    .line 126
    cmp-long v21, v21, v29

    .line 127
    .line 128
    if-eqz v21, :cond_8

    .line 129
    .line 130
    if-eqz v7, :cond_8

    .line 131
    .line 132
    invoke-interface {v7}, Lcom/apple/android/music/model/CollectionItemView;->getImageUrl()Ljava/lang/String;

    .line 133
    .line 134
    .line 135
    move-result-object v6

    .line 136
    invoke-interface {v7}, Lcom/apple/android/music/model/CollectionItemView;->getImageUrls()[Ljava/lang/String;

    .line 137
    .line 138
    .line 139
    move-result-object v21

    .line 140
    move-object/from16 v31, v20

    .line 141
    .line 142
    move-object/from16 v20, v21

    .line 143
    .line 144
    :goto_7
    move-wide/from16 v34, v14

    .line 145
    .line 146
    move/from16 v14, v18

    .line 147
    .line 148
    move/from16 v15, v19

    .line 149
    .line 150
    move-wide/from16 v18, v34

    .line 151
    .line 152
    goto :goto_8

    .line 153
    :cond_8
    move-object/from16 v31, v20

    .line 154
    .line 155
    move-object/from16 v20, v6

    .line 156
    .line 157
    goto :goto_7

    .line 158
    :cond_9
    move-object/from16 v20, v6

    .line 159
    .line 160
    move-object/from16 v31, v20

    .line 161
    .line 162
    move-wide/from16 v18, v14

    .line 163
    .line 164
    const/4 v0, 0x0

    .line 165
    const/4 v14, 0x0

    .line 166
    const/4 v15, 0x0

    .line 167
    :goto_8
    and-long v16, v2, v16

    .line 168
    .line 169
    cmp-long v16, v16, v29

    .line 170
    .line 171
    if-eqz v16, :cond_a

    .line 172
    .line 173
    iget-object v4, v1, Lq8/ld;->Y:Lcom/apple/android/music/common/CustomImageView;

    .line 174
    .line 175
    invoke-virtual {v4, v5}, Lcom/apple/android/music/common/CustomImageView;->setAspectRatio(F)V

    .line 176
    .line 177
    .line 178
    iget-object v4, v1, Lq8/ld;->i0:Lq8/w0;

    .line 179
    .line 180
    invoke-interface {v4}, Landroidx/databinding/f;->p()Lq8/W2;

    .line 181
    .line 182
    .line 183
    move-result-object v4

    .line 184
    iget-object v5, v1, Lq8/md;->j0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 185
    .line 186
    invoke-interface {v4, v5, v7}, Lq8/w0;->m(Landroid/widget/TextView;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 187
    .line 188
    .line 189
    iget-object v4, v1, Lq8/ld;->i0:Lq8/w0;

    .line 190
    .line 191
    invoke-interface {v4}, Landroidx/databinding/f;->p()Lq8/W2;

    .line 192
    .line 193
    .line 194
    move-result-object v4

    .line 195
    iget-object v5, v1, Lq8/md;->j0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 196
    .line 197
    move-wide/from16 v32, v2

    .line 198
    .line 199
    const/4 v2, 0x0

    .line 200
    invoke-interface {v4, v5, v7, v2}, Lq8/w0;->d(Landroid/widget/TextView;Lcom/apple/android/music/model/CollectionItemView;Z)V

    .line 201
    .line 202
    .line 203
    iget-object v2, v1, Lq8/ld;->b0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 204
    .line 205
    invoke-virtual {v2, v14}, Landroid/widget/TextView;->setMaxLines(I)V

    .line 206
    .line 207
    .line 208
    iget-object v2, v1, Lq8/ld;->b0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 209
    .line 210
    invoke-static {v2, v7}, Lq8/G0;->w(Landroid/widget/TextView;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 211
    .line 212
    .line 213
    iget-object v2, v1, Lq8/ld;->i0:Lq8/w0;

    .line 214
    .line 215
    invoke-interface {v2}, Landroidx/databinding/f;->p()Lq8/W2;

    .line 216
    .line 217
    .line 218
    move-result-object v2

    .line 219
    iget-object v3, v1, Lq8/ld;->b0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 220
    .line 221
    invoke-interface {v2, v3, v7}, Lq8/w0;->s(Landroid/widget/TextView;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 222
    .line 223
    .line 224
    iget-object v2, v1, Lq8/ld;->b0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 225
    .line 226
    invoke-static {v2, v7}, Lq8/G0;->t(Landroid/widget/TextView;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 227
    .line 228
    .line 229
    goto :goto_9

    .line 230
    :cond_a
    move-wide/from16 v32, v2

    .line 231
    .line 232
    :goto_9
    and-long v2, v32, v18

    .line 233
    .line 234
    cmp-long v2, v2, v29

    .line 235
    .line 236
    if-eqz v2, :cond_b

    .line 237
    .line 238
    iget-object v14, v1, Lq8/ld;->i0:Lq8/w0;

    .line 239
    .line 240
    move/from16 v19, v15

    .line 241
    .line 242
    iget-object v15, v1, Lq8/ld;->Y:Lcom/apple/android/music/common/CustomImageView;

    .line 243
    .line 244
    const/16 v21, 0x0

    .line 245
    .line 246
    const/16 v22, 0x0

    .line 247
    .line 248
    const/16 v18, 0x0

    .line 249
    .line 250
    move/from16 v4, v19

    .line 251
    .line 252
    const/16 v19, 0x0

    .line 253
    .line 254
    const/16 v23, 0x0

    .line 255
    .line 256
    const/16 v24, 0x0

    .line 257
    .line 258
    move-object/from16 v16, v6

    .line 259
    .line 260
    move-object/from16 v17, v7

    .line 261
    .line 262
    invoke-static/range {v14 .. v24}, Lq8/G0;->m(Lq8/w0;Landroid/view/View;Ljava/lang/String;Lcom/apple/android/music/model/CollectionItemView;Lj7/a;Lcom/apple/android/music/i0;[Ljava/lang/String;Ljava/lang/Integer;Lq8/G0$c;FLcom/apple/android/music/model/ArtworkVariantType;)V

    .line 263
    .line 264
    .line 265
    goto :goto_a

    .line 266
    :cond_b
    move-object/from16 v17, v7

    .line 267
    .line 268
    move v4, v15

    .line 269
    :goto_a
    const-wide/16 v2, 0x1000

    .line 270
    .line 271
    and-long v2, v32, v2

    .line 272
    .line 273
    cmp-long v2, v2, v29

    .line 274
    .line 275
    if-eqz v2, :cond_c

    .line 276
    .line 277
    iget-object v2, v1, Lq8/ld;->Z:Lcom/apple/android/music/common/TrackDownloadButton;

    .line 278
    .line 279
    iget-object v3, v1, Lq8/md;->k0:LU8/b;

    .line 280
    .line 281
    invoke-virtual {v2, v3}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 282
    .line 283
    .line 284
    iget-object v2, v1, Lq8/ld;->a0:Landroid/widget/FrameLayout;

    .line 285
    .line 286
    iget-object v3, v1, Lq8/md;->l0:LU8/b;

    .line 287
    .line 288
    invoke-virtual {v2, v3}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 289
    .line 290
    .line 291
    iget-object v2, v1, Lq8/ld;->a0:Landroid/widget/FrameLayout;

    .line 292
    .line 293
    iget-object v3, v1, Lq8/md;->m0:LU8/c;

    .line 294
    .line 295
    invoke-virtual {v2, v3}, Landroid/view/View;->setOnLongClickListener(Landroid/view/View$OnLongClickListener;)V

    .line 296
    .line 297
    .line 298
    :cond_c
    const-wide/16 v2, 0x107f

    .line 299
    .line 300
    and-long v2, v32, v2

    .line 301
    .line 302
    cmp-long v2, v2, v29

    .line 303
    .line 304
    if-eqz v2, :cond_d

    .line 305
    .line 306
    iget-object v6, v1, Lq8/ld;->Z:Lcom/apple/android/music/common/TrackDownloadButton;

    .line 307
    .line 308
    const/16 v16, 0x0

    .line 309
    .line 310
    const/4 v14, 0x0

    .line 311
    const/4 v15, 0x0

    .line 312
    move-object/from16 v7, v17

    .line 313
    .line 314
    invoke-static/range {v6 .. v16}, Lcom/apple/android/music/common/a;->a(Lcom/apple/android/music/common/a;Lcom/apple/android/music/model/CollectionItemView;Lq8/w0;Lcom/apple/android/music/common/R0;ZZZIZZZ)V

    .line 315
    .line 316
    .line 317
    :cond_d
    and-long v2, v32, v27

    .line 318
    .line 319
    cmp-long v2, v2, v29

    .line 320
    .line 321
    if-eqz v2, :cond_e

    .line 322
    .line 323
    iget-object v2, v1, Lq8/md;->j0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 324
    .line 325
    invoke-virtual {v2, v0}, Landroid/view/View;->setVisibility(I)V

    .line 326
    .line 327
    .line 328
    :cond_e
    const-wide/16 v2, 0x1201

    .line 329
    .line 330
    and-long v2, v32, v2

    .line 331
    .line 332
    cmp-long v0, v2, v29

    .line 333
    .line 334
    if-eqz v0, :cond_f

    .line 335
    .line 336
    iget-object v0, v1, Lq8/ld;->b0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 337
    .line 338
    move-object/from16 v6, v31

    .line 339
    .line 340
    invoke-static {v0, v6}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 341
    .line 342
    .line 343
    goto :goto_b

    .line 344
    :cond_f
    move-object/from16 v6, v31

    .line 345
    .line 346
    :goto_b
    and-long v2, v32, v25

    .line 347
    .line 348
    cmp-long v0, v2, v29

    .line 349
    .line 350
    if-eqz v0, :cond_10

    .line 351
    .line 352
    iget-object v0, v1, Lq8/ld;->b0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 353
    .line 354
    invoke-static {v0, v4, v6}, Lq8/T1;->b(Lcom/apple/android/music/common/views/CustomTextView;ZLjava/lang/CharSequence;)V

    .line 355
    .line 356
    .line 357
    :cond_10
    return-void

    .line 358
    :catchall_0
    move-exception v0

    .line 359
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 360
    throw v0
.end method

.method public final v()Z
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-wide v0, p0, Lq8/md;->n0:J

    .line 3
    .line 4
    const-wide/16 v2, 0x0

    .line 5
    .line 6
    cmp-long v0, v0, v2

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    const/4 v0, 0x1

    .line 11
    monitor-exit p0

    .line 12
    return v0

    .line 13
    :catchall_0
    move-exception v0

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    monitor-exit p0

    .line 16
    const/4 p0, 0x0

    .line 17
    return p0

    .line 18
    :goto_0
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 19
    throw v0
.end method

.method public final x()V
    .locals 2

    .line 1
    monitor-enter p0

    .line 2
    const-wide/16 v0, 0x1000

    .line 3
    .line 4
    :try_start_0
    iput-wide v0, p0, Lq8/md;->n0:J

    .line 5
    .line 6
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 7
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 8
    .line 9
    .line 10
    return-void

    .line 11
    :catchall_0
    move-exception v0

    .line 12
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 13
    throw v0
.end method
