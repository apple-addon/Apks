.class public final Lq8/Gd;
.super Lq8/Fd;
.source "MusicApp"

# interfaces
.implements LU8/b$a;


# static fields
.field public static final m0:Landroid/util/SparseIntArray;


# instance fields
.field public final h0:Landroid/widget/FrameLayout;

.field public final i0:Lcom/apple/android/music/common/views/CustomTextView;

.field public final j0:Lcom/apple/android/music/common/views/CustomTextView;

.field public final k0:LU8/b;

.field public l0:J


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
    sput-object v0, Lq8/Gd;->m0:Landroid/util/SparseIntArray;

    .line 7
    .line 8
    const v1, 0x7f0a06f7

    .line 9
    .line 10
    .line 11
    const/4 v2, 0x1

    .line 12
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 13
    .line 14
    .line 15
    const v1, 0x7f0a030c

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
    .locals 10

    .line 1
    sget-object v0, Lq8/Gd;->m0:Landroid/util/SparseIntArray;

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
    const/4 v1, 0x6

    .line 11
    aget-object v1, v0, v1

    .line 12
    .line 13
    move-object v6, v1

    .line 14
    check-cast v6, Landroid/view/View;

    .line 15
    .line 16
    const/4 v1, 0x2

    .line 17
    aget-object v1, v0, v1

    .line 18
    .line 19
    move-object v7, v1

    .line 20
    check-cast v7, Lcom/apple/android/music/common/CustomImageView;

    .line 21
    .line 22
    new-instance v8, Landroidx/databinding/p;

    .line 23
    .line 24
    const/4 v1, 0x1

    .line 25
    aget-object v3, v0, v1

    .line 26
    .line 27
    check-cast v3, Landroid/view/ViewStub;

    .line 28
    .line 29
    invoke-direct {v8, v3}, Landroidx/databinding/p;-><init>(Landroid/view/ViewStub;)V

    .line 30
    .line 31
    .line 32
    const/4 v3, 0x5

    .line 33
    aget-object v3, v0, v3

    .line 34
    .line 35
    move-object v9, v3

    .line 36
    check-cast v9, Lcom/apple/android/music/common/views/CustomTextView;

    .line 37
    .line 38
    const/4 v3, 0x7

    .line 39
    aget-object v3, v0, v3

    .line 40
    .line 41
    check-cast v3, Landroid/widget/LinearLayout;

    .line 42
    .line 43
    move-object v3, p0

    .line 44
    move-object v4, p1

    .line 45
    move-object v5, p2

    .line 46
    invoke-direct/range {v3 .. v9}, Lq8/Fd;-><init>(Landroidx/databinding/f;Landroid/view/View;Landroid/view/View;Lcom/apple/android/music/common/CustomImageView;Landroidx/databinding/p;Lcom/apple/android/music/common/views/CustomTextView;)V

    .line 47
    .line 48
    .line 49
    const-wide/16 p0, -0x1

    .line 50
    .line 51
    iput-wide p0, v3, Lq8/Gd;->l0:J

    .line 52
    .line 53
    const-class p0, Lq8/w0;

    .line 54
    .line 55
    invoke-virtual {v3, p0}, Landroidx/databinding/ViewDataBinding;->k(Ljava/lang/Class;)V

    .line 56
    .line 57
    .line 58
    iget-object p0, v3, Lq8/Fd;->Y:Lcom/apple/android/music/common/CustomImageView;

    .line 59
    .line 60
    invoke-virtual {p0, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 61
    .line 62
    .line 63
    iget-object p0, v3, Lq8/Fd;->Z:Landroidx/databinding/p;

    .line 64
    .line 65
    iput-object v3, p0, Landroidx/databinding/p;->e:Landroidx/databinding/ViewDataBinding;

    .line 66
    .line 67
    iget-object p0, v3, Lq8/Fd;->a0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 68
    .line 69
    invoke-virtual {p0, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 70
    .line 71
    .line 72
    const/4 p0, 0x0

    .line 73
    aget-object p0, v0, p0

    .line 74
    .line 75
    check-cast p0, Landroid/widget/FrameLayout;

    .line 76
    .line 77
    iput-object p0, v3, Lq8/Gd;->h0:Landroid/widget/FrameLayout;

    .line 78
    .line 79
    invoke-virtual {p0, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 80
    .line 81
    .line 82
    const/4 p0, 0x3

    .line 83
    aget-object p0, v0, p0

    .line 84
    .line 85
    check-cast p0, Lcom/apple/android/music/common/views/CustomTextView;

    .line 86
    .line 87
    iput-object p0, v3, Lq8/Gd;->i0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 88
    .line 89
    invoke-virtual {p0, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 90
    .line 91
    .line 92
    const/4 p0, 0x4

    .line 93
    aget-object p0, v0, p0

    .line 94
    .line 95
    check-cast p0, Lcom/apple/android/music/common/views/CustomTextView;

    .line 96
    .line 97
    iput-object p0, v3, Lq8/Gd;->j0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 98
    .line 99
    invoke-virtual {p0, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 100
    .line 101
    .line 102
    const p0, 0x7f0a02dc

    .line 103
    .line 104
    .line 105
    invoke-virtual {v5, p0, v3}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 106
    .line 107
    .line 108
    new-instance p0, LU8/b;

    .line 109
    .line 110
    invoke-direct {p0, v3, v1}, LU8/b;-><init>(LU8/b$a;I)V

    .line 111
    .line 112
    .line 113
    iput-object p0, v3, Lq8/Gd;->k0:LU8/b;

    .line 114
    .line 115
    invoke-virtual {v3}, Lq8/Gd;->x()V

    .line 116
    .line 117
    .line 118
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
    iget-wide p2, p0, Lq8/Gd;->l0:J

    .line 11
    .line 12
    const-wide/16 v0, 0x1

    .line 13
    .line 14
    or-long/2addr p2, v0

    .line 15
    iput-wide p2, p0, Lq8/Gd;->l0:J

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
    iget-wide p2, p0, Lq8/Gd;->l0:J

    .line 28
    .line 29
    const-wide/16 v0, 0x40

    .line 30
    .line 31
    or-long/2addr p2, v0

    .line 32
    iput-wide p2, p0, Lq8/Gd;->l0:J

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
    const/16 p3, 0x1b9

    .line 40
    .line 41
    if-ne p2, p3, :cond_3

    .line 42
    .line 43
    monitor-enter p0

    .line 44
    :try_start_2
    iget-wide p2, p0, Lq8/Gd;->l0:J

    .line 45
    .line 46
    const-wide/16 v0, 0x80

    .line 47
    .line 48
    or-long/2addr p2, v0

    .line 49
    iput-wide p2, p0, Lq8/Gd;->l0:J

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
    const/16 p3, 0x89

    .line 57
    .line 58
    if-ne p2, p3, :cond_4

    .line 59
    .line 60
    monitor-enter p0

    .line 61
    :try_start_3
    iget-wide p2, p0, Lq8/Gd;->l0:J

    .line 62
    .line 63
    const-wide/16 v0, 0x100

    .line 64
    .line 65
    or-long/2addr p2, v0

    .line 66
    iput-wide p2, p0, Lq8/Gd;->l0:J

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
    const/16 p3, 0x1a7

    .line 74
    .line 75
    if-ne p2, p3, :cond_5

    .line 76
    .line 77
    monitor-enter p0

    .line 78
    :try_start_4
    iget-wide p2, p0, Lq8/Gd;->l0:J

    .line 79
    .line 80
    const-wide/16 v0, 0x200

    .line 81
    .line 82
    or-long/2addr p2, v0

    .line 83
    iput-wide p2, p0, Lq8/Gd;->l0:J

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
    const/16 p3, 0x172

    .line 91
    .line 92
    if-ne p2, p3, :cond_6

    .line 93
    .line 94
    monitor-enter p0

    .line 95
    :try_start_5
    iget-wide p2, p0, Lq8/Gd;->l0:J

    .line 96
    .line 97
    const-wide/16 v0, 0x400

    .line 98
    .line 99
    or-long/2addr p2, v0

    .line 100
    iput-wide p2, p0, Lq8/Gd;->l0:J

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
    iget-object p2, p0, Lq8/Fd;->c0:Lcom/apple/android/music/common/R0;

    .line 2
    .line 3
    iget v0, p0, Lq8/Fd;->d0:I

    .line 4
    .line 5
    iget-object p0, p0, Lq8/Fd;->b0:Lcom/apple/android/music/model/CollectionItemView;

    .line 6
    .line 7
    if-eqz p2, :cond_0

    .line 8
    .line 9
    invoke-interface {p2, v0, p1, p0}, Lcom/apple/android/music/common/R0;->z(ILandroid/view/View;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 10
    .line 11
    .line 12
    :cond_0
    return-void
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
    iput-boolean p1, p0, Lq8/Fd;->f0:Z

    .line 13
    .line 14
    monitor-enter p0

    .line 15
    :try_start_0
    iget-wide p1, p0, Lq8/Gd;->l0:J

    .line 16
    .line 17
    const-wide/16 v2, 0x2

    .line 18
    .line 19
    or-long/2addr p1, v2

    .line 20
    iput-wide p1, p0, Lq8/Gd;->l0:J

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
    move-result p1

    .line 43
    iput p1, p0, Lq8/Fd;->d0:I

    .line 44
    .line 45
    monitor-enter p0

    .line 46
    :try_start_2
    iget-wide p1, p0, Lq8/Gd;->l0:J

    .line 47
    .line 48
    const-wide/16 v2, 0x4

    .line 49
    .line 50
    or-long/2addr p1, v2

    .line 51
    iput-wide p1, p0, Lq8/Gd;->l0:J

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
    const/16 v1, 0x2d

    .line 65
    .line 66
    if-ne v1, p1, :cond_2

    .line 67
    .line 68
    check-cast p2, Lq8/w0;

    .line 69
    .line 70
    iput-object p2, p0, Lq8/Fd;->g0:Lq8/w0;

    .line 71
    .line 72
    return v0

    .line 73
    :cond_2
    const/16 v1, 0xe9

    .line 74
    .line 75
    if-ne v1, p1, :cond_3

    .line 76
    .line 77
    check-cast p2, Ljava/lang/Boolean;

    .line 78
    .line 79
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 80
    .line 81
    .line 82
    move-result p1

    .line 83
    iput-boolean p1, p0, Lq8/Fd;->e0:Z

    .line 84
    .line 85
    monitor-enter p0

    .line 86
    :try_start_4
    iget-wide p1, p0, Lq8/Gd;->l0:J

    .line 87
    .line 88
    const-wide/16 v2, 0x10

    .line 89
    .line 90
    or-long/2addr p1, v2

    .line 91
    iput-wide p1, p0, Lq8/Gd;->l0:J

    .line 92
    .line 93
    monitor-exit p0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 94
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 95
    .line 96
    .line 97
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 98
    .line 99
    .line 100
    return v0

    .line 101
    :catchall_2
    move-exception p1

    .line 102
    :try_start_5
    monitor-exit p0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    .line 103
    throw p1

    .line 104
    :cond_3
    const/4 v1, 0x0

    .line 105
    const/16 v2, 0x5c

    .line 106
    .line 107
    if-ne v2, p1, :cond_4

    .line 108
    .line 109
    check-cast p2, Lcom/apple/android/music/model/CollectionItemView;

    .line 110
    .line 111
    invoke-virtual {p0, v1, p2}, Landroidx/databinding/ViewDataBinding;->n0(ILandroidx/databinding/h;)V

    .line 112
    .line 113
    .line 114
    iput-object p2, p0, Lq8/Fd;->b0:Lcom/apple/android/music/model/CollectionItemView;

    .line 115
    .line 116
    monitor-enter p0

    .line 117
    :try_start_6
    iget-wide p1, p0, Lq8/Gd;->l0:J

    .line 118
    .line 119
    const-wide/16 v3, 0x1

    .line 120
    .line 121
    or-long/2addr p1, v3

    .line 122
    iput-wide p1, p0, Lq8/Gd;->l0:J

    .line 123
    .line 124
    monitor-exit p0
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_3

    .line 125
    invoke-virtual {p0, v2}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 126
    .line 127
    .line 128
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 129
    .line 130
    .line 131
    return v0

    .line 132
    :catchall_3
    move-exception p1

    .line 133
    :try_start_7
    monitor-exit p0
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_3

    .line 134
    throw p1

    .line 135
    :cond_4
    const/16 v2, 0x5f

    .line 136
    .line 137
    if-ne v2, p1, :cond_5

    .line 138
    .line 139
    check-cast p2, Lcom/apple/android/music/common/R0;

    .line 140
    .line 141
    iput-object p2, p0, Lq8/Fd;->c0:Lcom/apple/android/music/common/R0;

    .line 142
    .line 143
    monitor-enter p0

    .line 144
    :try_start_8
    iget-wide p1, p0, Lq8/Gd;->l0:J

    .line 145
    .line 146
    const-wide/16 v3, 0x20

    .line 147
    .line 148
    or-long/2addr p1, v3

    .line 149
    iput-wide p1, p0, Lq8/Gd;->l0:J

    .line 150
    .line 151
    monitor-exit p0
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_4

    .line 152
    invoke-virtual {p0, v2}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 153
    .line 154
    .line 155
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 156
    .line 157
    .line 158
    return v0

    .line 159
    :catchall_4
    move-exception p1

    .line 160
    :try_start_9
    monitor-exit p0
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_4

    .line 161
    throw p1

    .line 162
    :cond_5
    return v1
.end method

.method public final l()V
    .locals 38

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v2, v1, Lq8/Gd;->l0:J

    .line 5
    .line 6
    const-wide/16 v4, 0x0

    .line 7
    .line 8
    iput-wide v4, v1, Lq8/Gd;->l0:J

    .line 9
    .line 10
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    iget-boolean v0, v1, Lq8/Fd;->f0:Z

    .line 12
    .line 13
    iget v6, v1, Lq8/Fd;->d0:I

    .line 14
    .line 15
    iget-boolean v7, v1, Lq8/Fd;->e0:Z

    .line 16
    .line 17
    iget-object v11, v1, Lq8/Fd;->b0:Lcom/apple/android/music/model/CollectionItemView;

    .line 18
    .line 19
    iget-object v8, v1, Lq8/Fd;->c0:Lcom/apple/android/music/common/R0;

    .line 20
    .line 21
    const-wide/16 v19, 0x802

    .line 22
    .line 23
    and-long v9, v2, v19

    .line 24
    .line 25
    cmp-long v9, v9, v4

    .line 26
    .line 27
    if-eqz v9, :cond_1

    .line 28
    .line 29
    sget v9, Lq8/I8;->b:I

    .line 30
    .line 31
    if-eqz v0, :cond_0

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_0
    const/16 v9, 0x8

    .line 35
    .line 36
    goto :goto_1

    .line 37
    :cond_1
    :goto_0
    const/4 v9, 0x0

    .line 38
    :goto_1
    const-wide/16 v12, 0xfc1

    .line 39
    .line 40
    and-long/2addr v12, v2

    .line 41
    cmp-long v12, v12, v4

    .line 42
    .line 43
    const-wide/16 v13, 0x841

    .line 44
    .line 45
    const-wide/16 v21, 0x981

    .line 46
    .line 47
    const-wide/16 v23, 0xc01

    .line 48
    .line 49
    const-wide/16 v15, 0x801

    .line 50
    .line 51
    const-wide/16 v25, 0xa01

    .line 52
    .line 53
    const/16 v17, 0x0

    .line 54
    .line 55
    const/16 v18, 0x0

    .line 56
    .line 57
    if-eqz v12, :cond_a

    .line 58
    .line 59
    and-long v27, v2, v25

    .line 60
    .line 61
    cmp-long v12, v27, v4

    .line 62
    .line 63
    if-eqz v12, :cond_2

    .line 64
    .line 65
    if-eqz v11, :cond_2

    .line 66
    .line 67
    invoke-interface {v11}, Lcom/apple/android/music/model/CollectionItemView;->getSubTitle()Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object v12

    .line 71
    goto :goto_2

    .line 72
    :cond_2
    move-object/from16 v12, v17

    .line 73
    .line 74
    :goto_2
    and-long v27, v2, v15

    .line 75
    .line 76
    cmp-long v27, v27, v4

    .line 77
    .line 78
    if-eqz v27, :cond_6

    .line 79
    .line 80
    invoke-static {v11}, Lq8/I8;->I(Lcom/apple/android/music/model/CollectionItemView;)I

    .line 81
    .line 82
    .line 83
    move-result v18

    .line 84
    invoke-static {v11}, Lq8/I8;->J(Lcom/apple/android/music/model/CollectionItemView;)Z

    .line 85
    .line 86
    .line 87
    move-result v28

    .line 88
    move-wide/from16 v29, v4

    .line 89
    .line 90
    iget-object v4, v1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 91
    .line 92
    invoke-virtual {v4}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 93
    .line 94
    .line 95
    move-result-object v4

    .line 96
    invoke-static {v4, v11}, Lq8/I8;->H(Landroid/content/Context;Lcom/apple/android/music/model/CollectionItemView;)Landroid/graphics/drawable/Drawable;

    .line 97
    .line 98
    .line 99
    move-result-object v4

    .line 100
    invoke-interface {v11}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 101
    .line 102
    .line 103
    move-result v5

    .line 104
    invoke-interface {v11}, Lcom/apple/android/music/model/CollectionItemView;->getImageAspectRatio()F

    .line 105
    .line 106
    .line 107
    move-result v31

    .line 108
    const/4 v10, 0x6

    .line 109
    if-ne v5, v10, :cond_3

    .line 110
    .line 111
    const/4 v5, 0x1

    .line 112
    goto :goto_3

    .line 113
    :cond_3
    const/4 v5, 0x0

    .line 114
    :goto_3
    if-eqz v27, :cond_5

    .line 115
    .line 116
    if-eqz v5, :cond_4

    .line 117
    .line 118
    const-wide/16 v33, 0x2000

    .line 119
    .line 120
    :goto_4
    or-long v2, v2, v33

    .line 121
    .line 122
    goto :goto_5

    .line 123
    :cond_4
    const-wide/16 v33, 0x1000

    .line 124
    .line 125
    goto :goto_4

    .line 126
    :cond_5
    :goto_5
    move/from16 v10, v18

    .line 127
    .line 128
    move/from16 v18, v31

    .line 129
    .line 130
    goto :goto_6

    .line 131
    :cond_6
    move-wide/from16 v29, v4

    .line 132
    .line 133
    move-object/from16 v4, v17

    .line 134
    .line 135
    const/4 v5, 0x0

    .line 136
    const/4 v10, 0x0

    .line 137
    const/16 v28, 0x0

    .line 138
    .line 139
    :goto_6
    and-long v33, v2, v23

    .line 140
    .line 141
    cmp-long v27, v33, v29

    .line 142
    .line 143
    if-eqz v27, :cond_7

    .line 144
    .line 145
    if-eqz v11, :cond_7

    .line 146
    .line 147
    invoke-interface {v11}, Lcom/apple/android/music/model/CollectionItemView;->getSecondarySubTitle()Ljava/lang/String;

    .line 148
    .line 149
    .line 150
    move-result-object v27

    .line 151
    goto :goto_7

    .line 152
    :cond_7
    move-object/from16 v27, v17

    .line 153
    .line 154
    :goto_7
    and-long v33, v2, v21

    .line 155
    .line 156
    cmp-long v31, v33, v29

    .line 157
    .line 158
    if-eqz v31, :cond_8

    .line 159
    .line 160
    if-eqz v11, :cond_8

    .line 161
    .line 162
    invoke-interface {v11}, Lcom/apple/android/music/model/CollectionItemView;->isExplicit()Z

    .line 163
    .line 164
    .line 165
    move-result v31

    .line 166
    invoke-interface {v11}, Lcom/apple/android/music/model/CollectionItemView;->getTitle()Ljava/lang/String;

    .line 167
    .line 168
    .line 169
    move-result-object v32

    .line 170
    goto :goto_8

    .line 171
    :cond_8
    move-object/from16 v32, v17

    .line 172
    .line 173
    const/16 v31, 0x0

    .line 174
    .line 175
    :goto_8
    and-long v33, v2, v13

    .line 176
    .line 177
    cmp-long v33, v33, v29

    .line 178
    .line 179
    if-eqz v33, :cond_9

    .line 180
    .line 181
    if-eqz v11, :cond_9

    .line 182
    .line 183
    invoke-interface {v11}, Lcom/apple/android/music/model/CollectionItemView;->getImageUrl()Ljava/lang/String;

    .line 184
    .line 185
    .line 186
    move-result-object v17

    .line 187
    :cond_9
    move-object/from16 v37, v12

    .line 188
    .line 189
    move-object/from16 v35, v27

    .line 190
    .line 191
    move-object/from16 v36, v32

    .line 192
    .line 193
    move-object v12, v4

    .line 194
    move v4, v10

    .line 195
    move v10, v5

    .line 196
    move/from16 v5, v28

    .line 197
    .line 198
    move-wide/from16 v27, v13

    .line 199
    .line 200
    move/from16 v13, v18

    .line 201
    .line 202
    goto :goto_9

    .line 203
    :cond_a
    move-wide/from16 v29, v4

    .line 204
    .line 205
    move-wide/from16 v27, v13

    .line 206
    .line 207
    move-object/from16 v12, v17

    .line 208
    .line 209
    move-object/from16 v35, v12

    .line 210
    .line 211
    move-object/from16 v36, v35

    .line 212
    .line 213
    move-object/from16 v37, v36

    .line 214
    .line 215
    move/from16 v13, v18

    .line 216
    .line 217
    const/4 v4, 0x0

    .line 218
    const/4 v5, 0x0

    .line 219
    const/4 v10, 0x0

    .line 220
    const/16 v31, 0x0

    .line 221
    .line 222
    :goto_9
    const-wide/16 v32, 0x820

    .line 223
    .line 224
    and-long v32, v2, v32

    .line 225
    .line 226
    cmp-long v32, v32, v29

    .line 227
    .line 228
    and-long v14, v2, v15

    .line 229
    .line 230
    cmp-long v14, v14, v29

    .line 231
    .line 232
    if-eqz v14, :cond_c

    .line 233
    .line 234
    iget-object v14, v1, Lq8/Fd;->Y:Lcom/apple/android/music/common/CustomImageView;

    .line 235
    .line 236
    invoke-virtual {v14, v13}, Lcom/apple/android/music/common/CustomImageView;->setAspectRatio(F)V

    .line 237
    .line 238
    .line 239
    iget-object v13, v1, Lq8/Fd;->Y:Lcom/apple/android/music/common/CustomImageView;

    .line 240
    .line 241
    invoke-virtual {v13, v10}, Lcom/apple/android/music/common/CustomImageView;->setCircularImage(Z)V

    .line 242
    .line 243
    .line 244
    iget-object v10, v1, Lq8/Fd;->Z:Landroidx/databinding/p;

    .line 245
    .line 246
    invoke-virtual {v10}, Landroidx/databinding/p;->a()Z

    .line 247
    .line 248
    .line 249
    move-result v10

    .line 250
    if-eqz v10, :cond_b

    .line 251
    .line 252
    iget-object v10, v1, Lq8/Fd;->Z:Landroidx/databinding/p;

    .line 253
    .line 254
    iget-object v10, v10, Landroidx/databinding/p;->b:Landroidx/databinding/ViewDataBinding;

    .line 255
    .line 256
    const/16 v13, 0x4b

    .line 257
    .line 258
    invoke-virtual {v10, v13, v11}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 259
    .line 260
    .line 261
    :cond_b
    iget-object v10, v1, Lq8/Gd;->h0:Landroid/widget/FrameLayout;

    .line 262
    .line 263
    invoke-virtual {v10, v12}, Landroid/view/View;->setForeground(Landroid/graphics/drawable/Drawable;)V

    .line 264
    .line 265
    .line 266
    iget-object v10, v1, Lq8/Gd;->h0:Landroid/widget/FrameLayout;

    .line 267
    .line 268
    iget-object v12, v1, Lq8/Gd;->k0:LU8/b;

    .line 269
    .line 270
    invoke-static {v10, v12, v5}, LI2/f;->b(Landroid/view/View;LU8/b;Z)V

    .line 271
    .line 272
    .line 273
    iget-object v5, v1, Lq8/Gd;->i0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 274
    .line 275
    invoke-virtual {v5, v4}, Landroid/widget/TextView;->setMaxLines(I)V

    .line 276
    .line 277
    .line 278
    iget-object v4, v1, Lq8/Gd;->i0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 279
    .line 280
    invoke-static {v4, v11}, Lq8/G0;->w(Landroid/widget/TextView;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 281
    .line 282
    .line 283
    iget-object v4, v1, Lq8/Fd;->g0:Lq8/w0;

    .line 284
    .line 285
    invoke-interface {v4}, Landroidx/databinding/f;->p()Lq8/W2;

    .line 286
    .line 287
    .line 288
    move-result-object v4

    .line 289
    iget-object v5, v1, Lq8/Gd;->i0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 290
    .line 291
    invoke-interface {v4, v5, v11}, Lq8/w0;->s(Landroid/widget/TextView;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 292
    .line 293
    .line 294
    iget-object v4, v1, Lq8/Gd;->i0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 295
    .line 296
    invoke-static {v4, v11}, Lq8/G0;->t(Landroid/widget/TextView;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 297
    .line 298
    .line 299
    iget-object v4, v1, Lq8/Fd;->g0:Lq8/w0;

    .line 300
    .line 301
    invoke-interface {v4}, Landroidx/databinding/f;->p()Lq8/W2;

    .line 302
    .line 303
    .line 304
    move-result-object v4

    .line 305
    iget-object v5, v1, Lq8/Gd;->j0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 306
    .line 307
    invoke-virtual {v4, v5, v11}, Lq8/W2;->H(Lcom/apple/android/music/common/views/CustomTextView;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 308
    .line 309
    .line 310
    iget-object v4, v1, Lq8/Gd;->j0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 311
    .line 312
    invoke-static {v4, v11}, Lq8/G0;->t(Landroid/widget/TextView;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 313
    .line 314
    .line 315
    iget-object v4, v1, Lq8/Fd;->g0:Lq8/w0;

    .line 316
    .line 317
    invoke-interface {v4}, Landroidx/databinding/f;->p()Lq8/W2;

    .line 318
    .line 319
    .line 320
    move-result-object v4

    .line 321
    iget-object v5, v1, Lq8/Gd;->j0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 322
    .line 323
    invoke-interface {v4, v5, v11}, Lq8/w0;->m(Landroid/widget/TextView;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 324
    .line 325
    .line 326
    :cond_c
    and-long v4, v2, v27

    .line 327
    .line 328
    cmp-long v4, v4, v29

    .line 329
    .line 330
    if-eqz v4, :cond_d

    .line 331
    .line 332
    move-object v4, v8

    .line 333
    iget-object v8, v1, Lq8/Fd;->g0:Lq8/w0;

    .line 334
    .line 335
    move v10, v9

    .line 336
    iget-object v9, v1, Lq8/Fd;->Y:Lcom/apple/android/music/common/CustomImageView;

    .line 337
    .line 338
    const/4 v15, 0x0

    .line 339
    const/16 v16, 0x0

    .line 340
    .line 341
    const/4 v12, 0x0

    .line 342
    const/4 v13, 0x0

    .line 343
    const/4 v14, 0x0

    .line 344
    move v5, v10

    .line 345
    move-object/from16 v10, v17

    .line 346
    .line 347
    const/16 v17, 0x0

    .line 348
    .line 349
    const/16 v18, 0x0

    .line 350
    .line 351
    move/from16 v27, v0

    .line 352
    .line 353
    move/from16 v0, v31

    .line 354
    .line 355
    invoke-static/range {v8 .. v18}, Lq8/G0;->m(Lq8/w0;Landroid/view/View;Ljava/lang/String;Lcom/apple/android/music/model/CollectionItemView;Lj7/a;Lcom/apple/android/music/i0;[Ljava/lang/String;Ljava/lang/Integer;Lq8/G0$c;FLcom/apple/android/music/model/ArtworkVariantType;)V

    .line 356
    .line 357
    .line 358
    goto :goto_a

    .line 359
    :cond_d
    move/from16 v27, v0

    .line 360
    .line 361
    move-object v4, v8

    .line 362
    move v5, v9

    .line 363
    move/from16 v0, v31

    .line 364
    .line 365
    :goto_a
    if-eqz v32, :cond_e

    .line 366
    .line 367
    iget-object v8, v1, Lq8/Fd;->Z:Landroidx/databinding/p;

    .line 368
    .line 369
    invoke-virtual {v8}, Landroidx/databinding/p;->a()Z

    .line 370
    .line 371
    .line 372
    move-result v8

    .line 373
    if-eqz v8, :cond_e

    .line 374
    .line 375
    iget-object v8, v1, Lq8/Fd;->Z:Landroidx/databinding/p;

    .line 376
    .line 377
    iget-object v8, v8, Landroidx/databinding/p;->b:Landroidx/databinding/ViewDataBinding;

    .line 378
    .line 379
    const/16 v9, 0x5f

    .line 380
    .line 381
    invoke-virtual {v8, v9, v4}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 382
    .line 383
    .line 384
    :cond_e
    and-long v8, v2, v19

    .line 385
    .line 386
    cmp-long v4, v8, v29

    .line 387
    .line 388
    if-eqz v4, :cond_11

    .line 389
    .line 390
    iget-object v4, v1, Lq8/Fd;->Z:Landroidx/databinding/p;

    .line 391
    .line 392
    invoke-virtual {v4}, Landroidx/databinding/p;->a()Z

    .line 393
    .line 394
    .line 395
    move-result v4

    .line 396
    if-eqz v4, :cond_f

    .line 397
    .line 398
    iget-object v4, v1, Lq8/Fd;->Z:Landroidx/databinding/p;

    .line 399
    .line 400
    iget-object v4, v4, Landroidx/databinding/p;->b:Landroidx/databinding/ViewDataBinding;

    .line 401
    .line 402
    invoke-static/range {v27 .. v27}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 403
    .line 404
    .line 405
    move-result-object v8

    .line 406
    const/16 v9, 0xdb

    .line 407
    .line 408
    invoke-virtual {v4, v9, v8}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 409
    .line 410
    .line 411
    :cond_f
    iget-object v4, v1, Lq8/Fd;->Z:Landroidx/databinding/p;

    .line 412
    .line 413
    invoke-virtual {v4}, Landroidx/databinding/p;->a()Z

    .line 414
    .line 415
    .line 416
    move-result v4

    .line 417
    if-eqz v4, :cond_10

    .line 418
    .line 419
    iget-object v4, v1, Lq8/Fd;->Z:Landroidx/databinding/p;

    .line 420
    .line 421
    iget-object v4, v4, Landroidx/databinding/p;->b:Landroidx/databinding/ViewDataBinding;

    .line 422
    .line 423
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 424
    .line 425
    .line 426
    move-result-object v8

    .line 427
    const/16 v9, 0x4d

    .line 428
    .line 429
    invoke-virtual {v4, v9, v8}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 430
    .line 431
    .line 432
    :cond_10
    iget-object v4, v1, Lq8/Fd;->Z:Landroidx/databinding/p;

    .line 433
    .line 434
    invoke-virtual {v4}, Landroidx/databinding/p;->a()Z

    .line 435
    .line 436
    .line 437
    move-result v4

    .line 438
    if-nez v4, :cond_11

    .line 439
    .line 440
    iget-object v4, v1, Lq8/Fd;->Z:Landroidx/databinding/p;

    .line 441
    .line 442
    iget-object v4, v4, Landroidx/databinding/p;->a:Landroid/view/ViewStub;

    .line 443
    .line 444
    invoke-virtual {v4, v5}, Landroid/view/ViewStub;->setVisibility(I)V

    .line 445
    .line 446
    .line 447
    :cond_11
    const-wide/16 v4, 0x804

    .line 448
    .line 449
    and-long/2addr v4, v2

    .line 450
    cmp-long v4, v4, v29

    .line 451
    .line 452
    if-eqz v4, :cond_12

    .line 453
    .line 454
    iget-object v4, v1, Lq8/Fd;->Z:Landroidx/databinding/p;

    .line 455
    .line 456
    invoke-virtual {v4}, Landroidx/databinding/p;->a()Z

    .line 457
    .line 458
    .line 459
    move-result v4

    .line 460
    if-eqz v4, :cond_12

    .line 461
    .line 462
    iget-object v4, v1, Lq8/Fd;->Z:Landroidx/databinding/p;

    .line 463
    .line 464
    iget-object v4, v4, Landroidx/databinding/p;->b:Landroidx/databinding/ViewDataBinding;

    .line 465
    .line 466
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 467
    .line 468
    .line 469
    move-result-object v5

    .line 470
    const/16 v6, 0x4c

    .line 471
    .line 472
    invoke-virtual {v4, v6, v5}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 473
    .line 474
    .line 475
    :cond_12
    const-wide/16 v4, 0x810

    .line 476
    .line 477
    and-long/2addr v4, v2

    .line 478
    cmp-long v4, v4, v29

    .line 479
    .line 480
    if-eqz v4, :cond_13

    .line 481
    .line 482
    iget-object v4, v1, Lq8/Fd;->Z:Landroidx/databinding/p;

    .line 483
    .line 484
    invoke-virtual {v4}, Landroidx/databinding/p;->a()Z

    .line 485
    .line 486
    .line 487
    move-result v4

    .line 488
    if-eqz v4, :cond_13

    .line 489
    .line 490
    iget-object v4, v1, Lq8/Fd;->Z:Landroidx/databinding/p;

    .line 491
    .line 492
    iget-object v4, v4, Landroidx/databinding/p;->b:Landroidx/databinding/ViewDataBinding;

    .line 493
    .line 494
    invoke-static {v7}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 495
    .line 496
    .line 497
    move-result-object v5

    .line 498
    const/16 v6, 0xe9

    .line 499
    .line 500
    invoke-virtual {v4, v6, v5}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 501
    .line 502
    .line 503
    :cond_13
    and-long v4, v2, v23

    .line 504
    .line 505
    cmp-long v4, v4, v29

    .line 506
    .line 507
    if-eqz v4, :cond_14

    .line 508
    .line 509
    iget-object v4, v1, Lq8/Fd;->a0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 510
    .line 511
    move-object/from16 v5, v35

    .line 512
    .line 513
    invoke-static {v4, v5}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 514
    .line 515
    .line 516
    :cond_14
    const-wide/16 v4, 0x881

    .line 517
    .line 518
    and-long/2addr v4, v2

    .line 519
    cmp-long v4, v4, v29

    .line 520
    .line 521
    if-eqz v4, :cond_15

    .line 522
    .line 523
    iget-object v4, v1, Lq8/Gd;->i0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 524
    .line 525
    move-object/from16 v5, v36

    .line 526
    .line 527
    invoke-static {v4, v5}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 528
    .line 529
    .line 530
    goto :goto_b

    .line 531
    :cond_15
    move-object/from16 v5, v36

    .line 532
    .line 533
    :goto_b
    and-long v6, v2, v21

    .line 534
    .line 535
    cmp-long v4, v6, v29

    .line 536
    .line 537
    if-eqz v4, :cond_16

    .line 538
    .line 539
    iget-object v4, v1, Lq8/Gd;->i0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 540
    .line 541
    invoke-static {v4, v0, v5}, Lq8/T1;->b(Lcom/apple/android/music/common/views/CustomTextView;ZLjava/lang/CharSequence;)V

    .line 542
    .line 543
    .line 544
    :cond_16
    and-long v2, v2, v25

    .line 545
    .line 546
    cmp-long v0, v2, v29

    .line 547
    .line 548
    if-eqz v0, :cond_17

    .line 549
    .line 550
    iget-object v0, v1, Lq8/Gd;->j0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 551
    .line 552
    move-object/from16 v12, v37

    .line 553
    .line 554
    invoke-static {v0, v12}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 555
    .line 556
    .line 557
    :cond_17
    iget-object v0, v1, Lq8/Fd;->Z:Landroidx/databinding/p;

    .line 558
    .line 559
    iget-object v0, v0, Landroidx/databinding/p;->b:Landroidx/databinding/ViewDataBinding;

    .line 560
    .line 561
    if-eqz v0, :cond_18

    .line 562
    .line 563
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->m()V

    .line 564
    .line 565
    .line 566
    :cond_18
    return-void

    .line 567
    :catchall_0
    move-exception v0

    .line 568
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 569
    throw v0
.end method

.method public final v()Z
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-wide v0, p0, Lq8/Gd;->l0:J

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
    const-wide/16 v0, 0x800

    .line 3
    .line 4
    :try_start_0
    iput-wide v0, p0, Lq8/Gd;->l0:J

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
