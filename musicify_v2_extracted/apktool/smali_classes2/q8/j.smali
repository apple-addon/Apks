.class public final Lq8/j;
.super Lq8/i;
.source "MusicApp"

# interfaces
.implements LU8/b$a;


# static fields
.field public static final m0:Landroid/util/SparseIntArray;


# instance fields
.field public final b0:Landroid/widget/RelativeLayout;

.field public final c0:Lcom/apple/android/music/common/CustomImageView;

.field public final d0:Lcom/apple/android/music/common/views/Monogram;

.field public final e0:Landroid/widget/ImageView;

.field public final f0:Lcom/apple/android/music/common/views/CustomTextView;

.field public final g0:Lcom/apple/android/music/common/views/CustomTextView;

.field public final h0:Lcom/apple/android/music/common/views/CustomTextView;

.field public final i0:LU8/b;

.field public final j0:LU8/b;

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
    sput-object v0, Lq8/j;->m0:Landroid/util/SparseIntArray;

    .line 7
    .line 8
    const v1, 0x7f0a0116

    .line 9
    .line 10
    .line 11
    const/16 v2, 0x8

    .line 12
    .line 13
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 14
    .line 15
    .line 16
    const v1, 0x7f0a0aba

    .line 17
    .line 18
    .line 19
    const/16 v2, 0x9

    .line 20
    .line 21
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method public constructor <init>(Landroidx/databinding/f;Landroid/view/View;)V
    .locals 5

    .line 1
    sget-object v0, Lq8/j;->m0:Landroid/util/SparseIntArray;

    .line 2
    .line 3
    const/16 v1, 0xa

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
    const/16 v1, 0x8

    .line 11
    .line 12
    aget-object v1, v0, v1

    .line 13
    .line 14
    check-cast v1, Landroid/widget/FrameLayout;

    .line 15
    .line 16
    const/4 v1, 0x7

    .line 17
    aget-object v1, v0, v1

    .line 18
    .line 19
    check-cast v1, Lcom/apple/android/music/common/CustomImageView;

    .line 20
    .line 21
    const/16 v3, 0x9

    .line 22
    .line 23
    aget-object v3, v0, v3

    .line 24
    .line 25
    check-cast v3, Landroid/widget/LinearLayout;

    .line 26
    .line 27
    invoke-direct {p0, p1, p2, v1}, Lq8/i;-><init>(Landroidx/databinding/f;Landroid/view/View;Lcom/apple/android/music/common/CustomImageView;)V

    .line 28
    .line 29
    .line 30
    const-wide/16 v3, -0x1

    .line 31
    .line 32
    iput-wide v3, p0, Lq8/j;->l0:J

    .line 33
    .line 34
    const-class p1, Lq8/w0;

    .line 35
    .line 36
    invoke-virtual {p0, p1}, Landroidx/databinding/ViewDataBinding;->k(Ljava/lang/Class;)V

    .line 37
    .line 38
    .line 39
    iget-object p1, p0, Lq8/i;->X:Lcom/apple/android/music/common/CustomImageView;

    .line 40
    .line 41
    invoke-virtual {p1, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 42
    .line 43
    .line 44
    const/4 p1, 0x0

    .line 45
    aget-object p1, v0, p1

    .line 46
    .line 47
    check-cast p1, Landroid/widget/RelativeLayout;

    .line 48
    .line 49
    iput-object p1, p0, Lq8/j;->b0:Landroid/widget/RelativeLayout;

    .line 50
    .line 51
    invoke-virtual {p1, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 52
    .line 53
    .line 54
    const/4 p1, 0x1

    .line 55
    aget-object v1, v0, p1

    .line 56
    .line 57
    check-cast v1, Lcom/apple/android/music/common/CustomImageView;

    .line 58
    .line 59
    iput-object v1, p0, Lq8/j;->c0:Lcom/apple/android/music/common/CustomImageView;

    .line 60
    .line 61
    invoke-virtual {v1, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 62
    .line 63
    .line 64
    const/4 v1, 0x2

    .line 65
    aget-object v3, v0, v1

    .line 66
    .line 67
    check-cast v3, Lcom/apple/android/music/common/views/Monogram;

    .line 68
    .line 69
    iput-object v3, p0, Lq8/j;->d0:Lcom/apple/android/music/common/views/Monogram;

    .line 70
    .line 71
    invoke-virtual {v3, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 72
    .line 73
    .line 74
    const/4 v3, 0x3

    .line 75
    aget-object v4, v0, v3

    .line 76
    .line 77
    check-cast v4, Landroid/widget/ImageView;

    .line 78
    .line 79
    iput-object v4, p0, Lq8/j;->e0:Landroid/widget/ImageView;

    .line 80
    .line 81
    invoke-virtual {v4, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 82
    .line 83
    .line 84
    const/4 v4, 0x4

    .line 85
    aget-object v4, v0, v4

    .line 86
    .line 87
    check-cast v4, Lcom/apple/android/music/common/views/CustomTextView;

    .line 88
    .line 89
    iput-object v4, p0, Lq8/j;->f0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 90
    .line 91
    invoke-virtual {v4, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 92
    .line 93
    .line 94
    const/4 v4, 0x5

    .line 95
    aget-object v4, v0, v4

    .line 96
    .line 97
    check-cast v4, Lcom/apple/android/music/common/views/CustomTextView;

    .line 98
    .line 99
    iput-object v4, p0, Lq8/j;->g0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 100
    .line 101
    invoke-virtual {v4, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 102
    .line 103
    .line 104
    const/4 v4, 0x6

    .line 105
    aget-object v0, v0, v4

    .line 106
    .line 107
    check-cast v0, Lcom/apple/android/music/common/views/CustomTextView;

    .line 108
    .line 109
    iput-object v0, p0, Lq8/j;->h0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 110
    .line 111
    invoke-virtual {v0, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 112
    .line 113
    .line 114
    const v0, 0x7f0a02dc

    .line 115
    .line 116
    .line 117
    invoke-virtual {p2, v0, p0}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 118
    .line 119
    .line 120
    new-instance p2, LU8/b;

    .line 121
    .line 122
    invoke-direct {p2, p0, v3}, LU8/b;-><init>(LU8/b$a;I)V

    .line 123
    .line 124
    .line 125
    iput-object p2, p0, Lq8/j;->i0:LU8/b;

    .line 126
    .line 127
    new-instance p2, LU8/b;

    .line 128
    .line 129
    invoke-direct {p2, p0, p1}, LU8/b;-><init>(LU8/b$a;I)V

    .line 130
    .line 131
    .line 132
    iput-object p2, p0, Lq8/j;->j0:LU8/b;

    .line 133
    .line 134
    new-instance p1, LU8/b;

    .line 135
    .line 136
    invoke-direct {p1, p0, v1}, LU8/b;-><init>(LU8/b$a;I)V

    .line 137
    .line 138
    .line 139
    iput-object p1, p0, Lq8/j;->k0:LU8/b;

    .line 140
    .line 141
    invoke-virtual {p0}, Lq8/j;->x()V

    .line 142
    .line 143
    .line 144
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
    iget-wide p2, p0, Lq8/j;->l0:J

    .line 11
    .line 12
    const-wide/16 v0, 0x1

    .line 13
    .line 14
    or-long/2addr p2, v0

    .line 15
    iput-wide p2, p0, Lq8/j;->l0:J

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
    const/16 p3, 0x1b9

    .line 23
    .line 24
    if-ne p2, p3, :cond_2

    .line 25
    .line 26
    monitor-enter p0

    .line 27
    :try_start_1
    iget-wide p2, p0, Lq8/j;->l0:J

    .line 28
    .line 29
    const-wide/16 v0, 0x8

    .line 30
    .line 31
    or-long/2addr p2, v0

    .line 32
    iput-wide p2, p0, Lq8/j;->l0:J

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
    const/16 p3, 0xbe

    .line 40
    .line 41
    if-ne p2, p3, :cond_3

    .line 42
    .line 43
    monitor-enter p0

    .line 44
    :try_start_2
    iget-wide p2, p0, Lq8/j;->l0:J

    .line 45
    .line 46
    const-wide/16 v0, 0x10

    .line 47
    .line 48
    or-long/2addr p2, v0

    .line 49
    iput-wide p2, p0, Lq8/j;->l0:J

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
    const/16 p3, 0xbf

    .line 57
    .line 58
    if-ne p2, p3, :cond_4

    .line 59
    .line 60
    monitor-enter p0

    .line 61
    :try_start_3
    iget-wide p2, p0, Lq8/j;->l0:J

    .line 62
    .line 63
    const-wide/16 v0, 0x20

    .line 64
    .line 65
    or-long/2addr p2, v0

    .line 66
    iput-wide p2, p0, Lq8/j;->l0:J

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
    iget-wide p2, p0, Lq8/j;->l0:J

    .line 79
    .line 80
    const-wide/16 v0, 0x40

    .line 81
    .line 82
    or-long/2addr p2, v0

    .line 83
    iput-wide p2, p0, Lq8/j;->l0:J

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
    iget-wide p2, p0, Lq8/j;->l0:J

    .line 96
    .line 97
    const-wide/16 v0, 0x80

    .line 98
    .line 99
    or-long/2addr p2, v0

    .line 100
    iput-wide p2, p0, Lq8/j;->l0:J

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
    if-eq p2, v0, :cond_2

    .line 3
    .line 4
    const/4 v0, 0x2

    .line 5
    if-eq p2, v0, :cond_1

    .line 6
    .line 7
    const/4 v0, 0x3

    .line 8
    if-eq p2, v0, :cond_0

    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    iget-object p2, p0, Lq8/i;->Z:Lcom/apple/android/music/common/R0;

    .line 12
    .line 13
    iget-object p0, p0, Lq8/i;->Y:Lcom/apple/android/music/model/CollectionItemView;

    .line 14
    .line 15
    if-eqz p2, :cond_3

    .line 16
    .line 17
    invoke-interface {p2, p1, p0}, Lcom/apple/android/music/common/R0;->x(Landroid/view/View;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 18
    .line 19
    .line 20
    return-void

    .line 21
    :cond_1
    iget-object p2, p0, Lq8/i;->Z:Lcom/apple/android/music/common/R0;

    .line 22
    .line 23
    iget-object p0, p0, Lq8/i;->Y:Lcom/apple/android/music/model/CollectionItemView;

    .line 24
    .line 25
    if-eqz p2, :cond_3

    .line 26
    .line 27
    invoke-interface {p2, p1, p0}, Lcom/apple/android/music/common/R0;->b(Landroid/view/View;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 28
    .line 29
    .line 30
    return-void

    .line 31
    :cond_2
    iget-object p2, p0, Lq8/i;->Z:Lcom/apple/android/music/common/R0;

    .line 32
    .line 33
    iget v0, p0, Lq8/i;->a0:I

    .line 34
    .line 35
    iget-object p0, p0, Lq8/i;->Y:Lcom/apple/android/music/model/CollectionItemView;

    .line 36
    .line 37
    if-eqz p2, :cond_3

    .line 38
    .line 39
    invoke-interface {p2, v0, p1, p0}, Lcom/apple/android/music/common/R0;->z(ILandroid/view/View;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 40
    .line 41
    .line 42
    :cond_3
    :goto_0
    return-void
.end method

.method public final j0(ILjava/lang/Object;)Z
    .locals 5

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    const/16 v2, 0x5c

    .line 4
    .line 5
    if-ne v2, p1, :cond_0

    .line 6
    .line 7
    check-cast p2, Lcom/apple/android/music/model/CollectionItemView;

    .line 8
    .line 9
    invoke-virtual {p0, v0, p2}, Landroidx/databinding/ViewDataBinding;->n0(ILandroidx/databinding/h;)V

    .line 10
    .line 11
    .line 12
    iput-object p2, p0, Lq8/i;->Y:Lcom/apple/android/music/model/CollectionItemView;

    .line 13
    .line 14
    monitor-enter p0

    .line 15
    :try_start_0
    iget-wide p1, p0, Lq8/j;->l0:J

    .line 16
    .line 17
    const-wide/16 v3, 0x1

    .line 18
    .line 19
    or-long/2addr p1, v3

    .line 20
    iput-wide p1, p0, Lq8/j;->l0:J

    .line 21
    .line 22
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 23
    invoke-virtual {p0, v2}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 27
    .line 28
    .line 29
    return v1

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
    const/16 v2, 0x150

    .line 34
    .line 35
    if-ne v2, p1, :cond_1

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
    iput p1, p0, Lq8/i;->a0:I

    .line 44
    .line 45
    monitor-enter p0

    .line 46
    :try_start_2
    iget-wide p1, p0, Lq8/j;->l0:J

    .line 47
    .line 48
    const-wide/16 v3, 0x2

    .line 49
    .line 50
    or-long/2addr p1, v3

    .line 51
    iput-wide p1, p0, Lq8/j;->l0:J

    .line 52
    .line 53
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 54
    invoke-virtual {p0, v2}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 55
    .line 56
    .line 57
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 58
    .line 59
    .line 60
    return v1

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
    const/16 v2, 0x5f

    .line 65
    .line 66
    if-ne v2, p1, :cond_2

    .line 67
    .line 68
    check-cast p2, Lcom/apple/android/music/common/R0;

    .line 69
    .line 70
    iput-object p2, p0, Lq8/i;->Z:Lcom/apple/android/music/common/R0;

    .line 71
    .line 72
    monitor-enter p0

    .line 73
    :try_start_4
    iget-wide p1, p0, Lq8/j;->l0:J

    .line 74
    .line 75
    const-wide/16 v3, 0x4

    .line 76
    .line 77
    or-long/2addr p1, v3

    .line 78
    iput-wide p1, p0, Lq8/j;->l0:J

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
    return v1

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
    return v0
.end method

.method public final l()V
    .locals 41

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v2, v1, Lq8/j;->l0:J

    .line 5
    .line 6
    const-wide/16 v4, 0x0

    .line 7
    .line 8
    iput-wide v4, v1, Lq8/j;->l0:J

    .line 9
    .line 10
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    iget-object v9, v1, Lq8/i;->Y:Lcom/apple/android/music/model/CollectionItemView;

    .line 12
    .line 13
    const-wide/16 v6, 0x1f9

    .line 14
    .line 15
    and-long/2addr v6, v2

    .line 16
    cmp-long v0, v6, v4

    .line 17
    .line 18
    const-wide/16 v10, 0x4000

    .line 19
    .line 20
    const-wide/16 v12, 0x131

    .line 21
    .line 22
    const-wide/16 v14, 0x109

    .line 23
    .line 24
    const-wide/16 v17, 0x149

    .line 25
    .line 26
    const-wide/16 v19, 0x181

    .line 27
    .line 28
    const-wide/16 v21, 0x111

    .line 29
    .line 30
    const-wide/16 v23, 0x101

    .line 31
    .line 32
    const/16 v16, 0x0

    .line 33
    .line 34
    const/16 v25, 0x0

    .line 35
    .line 36
    const/16 v26, 0x0

    .line 37
    .line 38
    if-eqz v0, :cond_1e

    .line 39
    .line 40
    and-long v27, v2, v17

    .line 41
    .line 42
    cmp-long v0, v27, v4

    .line 43
    .line 44
    if-eqz v0, :cond_2

    .line 45
    .line 46
    if-eqz v9, :cond_0

    .line 47
    .line 48
    invoke-interface {v9}, Lcom/apple/android/music/model/CollectionItemView;->isExplicit()Z

    .line 49
    .line 50
    .line 51
    move-result v0

    .line 52
    invoke-interface {v9}, Lcom/apple/android/music/model/CollectionItemView;->getTitle()Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object v27

    .line 56
    goto :goto_0

    .line 57
    :cond_0
    move-object/from16 v27, v16

    .line 58
    .line 59
    move/from16 v0, v25

    .line 60
    .line 61
    :goto_0
    and-long v28, v2, v14

    .line 62
    .line 63
    cmp-long v28, v28, v4

    .line 64
    .line 65
    if-eqz v28, :cond_1

    .line 66
    .line 67
    move-wide/from16 v28, v4

    .line 68
    .line 69
    iget-object v4, v1, Lq8/j;->b0:Landroid/widget/RelativeLayout;

    .line 70
    .line 71
    invoke-virtual {v4}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 72
    .line 73
    .line 74
    move-result-object v4

    .line 75
    const v5, 0x7f1409d6

    .line 76
    .line 77
    .line 78
    invoke-virtual {v4, v5}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object v4

    .line 82
    filled-new-array/range {v27 .. v27}, [Ljava/lang/Object;

    .line 83
    .line 84
    .line 85
    move-result-object v5

    .line 86
    invoke-static {v4, v5}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 87
    .line 88
    .line 89
    move-result-object v4

    .line 90
    goto :goto_1

    .line 91
    :cond_1
    move-wide/from16 v28, v4

    .line 92
    .line 93
    move-object/from16 v4, v16

    .line 94
    .line 95
    goto :goto_1

    .line 96
    :cond_2
    move-wide/from16 v28, v4

    .line 97
    .line 98
    move-object/from16 v4, v16

    .line 99
    .line 100
    move-object/from16 v27, v4

    .line 101
    .line 102
    move/from16 v0, v25

    .line 103
    .line 104
    :goto_1
    and-long v30, v2, v12

    .line 105
    .line 106
    cmp-long v5, v30, v28

    .line 107
    .line 108
    if-eqz v5, :cond_7

    .line 109
    .line 110
    if-eqz v9, :cond_3

    .line 111
    .line 112
    invoke-interface {v9}, Lcom/apple/android/music/model/CollectionItemView;->getImageUrl()Ljava/lang/String;

    .line 113
    .line 114
    .line 115
    move-result-object v5

    .line 116
    invoke-interface {v9}, Lcom/apple/android/music/model/CollectionItemView;->getImageUrls()[Ljava/lang/String;

    .line 117
    .line 118
    .line 119
    move-result-object v30

    .line 120
    goto :goto_2

    .line 121
    :cond_3
    move-object/from16 v5, v16

    .line 122
    .line 123
    move-object/from16 v30, v5

    .line 124
    .line 125
    :goto_2
    and-long v31, v2, v21

    .line 126
    .line 127
    cmp-long v31, v31, v28

    .line 128
    .line 129
    if-eqz v31, :cond_6

    .line 130
    .line 131
    if-nez v5, :cond_4

    .line 132
    .line 133
    const/16 v32, 0x1

    .line 134
    .line 135
    goto :goto_3

    .line 136
    :cond_4
    move/from16 v32, v25

    .line 137
    .line 138
    :goto_3
    if-eqz v31, :cond_8

    .line 139
    .line 140
    if-eqz v32, :cond_5

    .line 141
    .line 142
    or-long/2addr v2, v10

    .line 143
    goto :goto_5

    .line 144
    :cond_5
    const-wide/16 v33, 0x2000

    .line 145
    .line 146
    or-long v2, v2, v33

    .line 147
    .line 148
    goto :goto_5

    .line 149
    :cond_6
    :goto_4
    move/from16 v32, v25

    .line 150
    .line 151
    goto :goto_5

    .line 152
    :cond_7
    move-object/from16 v5, v16

    .line 153
    .line 154
    move-object/from16 v30, v5

    .line 155
    .line 156
    goto :goto_4

    .line 157
    :cond_8
    :goto_5
    and-long v33, v2, v19

    .line 158
    .line 159
    cmp-long v31, v33, v28

    .line 160
    .line 161
    if-eqz v31, :cond_c

    .line 162
    .line 163
    if-eqz v9, :cond_9

    .line 164
    .line 165
    invoke-interface {v9}, Lcom/apple/android/music/model/CollectionItemView;->getSecondarySubTitle()Ljava/lang/String;

    .line 166
    .line 167
    .line 168
    move-result-object v33

    .line 169
    goto :goto_6

    .line 170
    :cond_9
    move-object/from16 v33, v16

    .line 171
    .line 172
    :goto_6
    if-nez v33, :cond_a

    .line 173
    .line 174
    const/16 v34, 0x1

    .line 175
    .line 176
    goto :goto_7

    .line 177
    :cond_a
    move/from16 v34, v25

    .line 178
    .line 179
    :goto_7
    if-eqz v31, :cond_d

    .line 180
    .line 181
    if-eqz v34, :cond_b

    .line 182
    .line 183
    const-wide/32 v35, 0x100000

    .line 184
    .line 185
    .line 186
    :goto_8
    or-long v2, v2, v35

    .line 187
    .line 188
    goto :goto_9

    .line 189
    :cond_b
    const-wide/32 v35, 0x80000

    .line 190
    .line 191
    .line 192
    goto :goto_8

    .line 193
    :cond_c
    move-object/from16 v33, v16

    .line 194
    .line 195
    move/from16 v34, v25

    .line 196
    .line 197
    :cond_d
    :goto_9
    and-long v35, v2, v23

    .line 198
    .line 199
    cmp-long v31, v35, v28

    .line 200
    .line 201
    if-eqz v31, :cond_1d

    .line 202
    .line 203
    const-wide/16 v35, 0x400

    .line 204
    .line 205
    iget-object v6, v1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 206
    .line 207
    invoke-virtual {v6}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 208
    .line 209
    .line 210
    move-result-object v6

    .line 211
    instance-of v7, v6, Landroid/content/ContextWrapper;

    .line 212
    .line 213
    if-eqz v7, :cond_e

    .line 214
    .line 215
    check-cast v6, Landroid/content/ContextWrapper;

    .line 216
    .line 217
    invoke-virtual {v6}, Landroid/content/ContextWrapper;->getBaseContext()Landroid/content/Context;

    .line 218
    .line 219
    .line 220
    move-result-object v6

    .line 221
    :cond_e
    instance-of v6, v6, Lcom/apple/android/music/common/activity/TopNavigationActivity;

    .line 222
    .line 223
    if-eqz v6, :cond_f

    .line 224
    .line 225
    instance-of v6, v9, Lcom/apple/android/music/model/TvEpisode;

    .line 226
    .line 227
    if-eqz v6, :cond_10

    .line 228
    .line 229
    :cond_f
    move/from16 v6, v25

    .line 230
    .line 231
    goto :goto_c

    .line 232
    :cond_10
    instance-of v6, v9, Lcom/apple/android/music/model/Album;

    .line 233
    .line 234
    if-nez v6, :cond_11

    .line 235
    .line 236
    instance-of v7, v9, Lcom/apple/android/music/model/Playlist;

    .line 237
    .line 238
    if-eqz v7, :cond_15

    .line 239
    .line 240
    :cond_11
    sget-object v7, Lq8/G0;->a:Ljava/text/DateFormat;

    .line 241
    .line 242
    if-eqz v6, :cond_12

    .line 243
    .line 244
    move-object v6, v9

    .line 245
    check-cast v6, Lcom/apple/android/music/model/Album;

    .line 246
    .line 247
    invoke-virtual {v6}, Lcom/apple/android/music/model/Album;->isHasPrimaryArtist()Z

    .line 248
    .line 249
    .line 250
    move-result v6

    .line 251
    if-eqz v6, :cond_12

    .line 252
    .line 253
    goto :goto_a

    .line 254
    :cond_12
    instance-of v6, v9, Lcom/apple/android/music/model/Playlist;

    .line 255
    .line 256
    if-eqz v6, :cond_13

    .line 257
    .line 258
    move-object v6, v9

    .line 259
    check-cast v6, Lcom/apple/android/music/model/Playlist;

    .line 260
    .line 261
    invoke-virtual {v6}, Lcom/apple/android/music/model/PlaylistCollectionItem;->getCuratorUrl()Ljava/lang/String;

    .line 262
    .line 263
    .line 264
    move-result-object v7

    .line 265
    if-eqz v7, :cond_13

    .line 266
    .line 267
    invoke-virtual {v6}, Lcom/apple/android/music/model/PlaylistCollectionItem;->getPlaylistCuratorType()Ljava/lang/String;

    .line 268
    .line 269
    .line 270
    move-result-object v6

    .line 271
    sget-object v7, Lcom/apple/android/music/model/PlaylistCollectionItem;->EXTERNAL:Ljava/lang/String;

    .line 272
    .line 273
    invoke-virtual {v7, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 274
    .line 275
    .line 276
    move-result v7

    .line 277
    if-nez v7, :cond_14

    .line 278
    .line 279
    sget-object v7, Lcom/apple/android/music/model/PlaylistCollectionItem;->EDITORIAL:Ljava/lang/String;

    .line 280
    .line 281
    invoke-virtual {v7, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 282
    .line 283
    .line 284
    move-result v6

    .line 285
    if-eqz v6, :cond_15

    .line 286
    .line 287
    goto :goto_a

    .line 288
    :cond_13
    move-object v6, v9

    .line 289
    check-cast v6, Lcom/apple/android/music/model/BaseContentItem;

    .line 290
    .line 291
    invoke-virtual {v6}, Lcom/apple/android/music/model/BaseContentItem;->getSocialProfileId()Ljava/lang/String;

    .line 292
    .line 293
    .line 294
    move-result-object v6

    .line 295
    if-eqz v6, :cond_15

    .line 296
    .line 297
    :cond_14
    :goto_a
    invoke-static {v9}, LB3/h;->i(Lcom/apple/android/music/model/CollectionItemView;)Lcom/apple/android/music/model/BaseContentItem;

    .line 298
    .line 299
    .line 300
    move-result-object v6

    .line 301
    if-eqz v6, :cond_f

    .line 302
    .line 303
    :goto_b
    const/4 v6, 0x1

    .line 304
    goto :goto_c

    .line 305
    :cond_15
    invoke-static {v9}, LB3/h;->i(Lcom/apple/android/music/model/CollectionItemView;)Lcom/apple/android/music/model/BaseContentItem;

    .line 306
    .line 307
    .line 308
    move-result-object v6

    .line 309
    if-eqz v6, :cond_f

    .line 310
    .line 311
    goto :goto_b

    .line 312
    :goto_c
    if-eqz v31, :cond_17

    .line 313
    .line 314
    if-eqz v6, :cond_16

    .line 315
    .line 316
    const-wide/16 v37, 0x1000

    .line 317
    .line 318
    :goto_d
    or-long v2, v2, v37

    .line 319
    .line 320
    goto :goto_e

    .line 321
    :cond_16
    const-wide/16 v37, 0x800

    .line 322
    .line 323
    goto :goto_d

    .line 324
    :cond_17
    :goto_e
    if-eqz v9, :cond_18

    .line 325
    .line 326
    invoke-interface {v9}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 327
    .line 328
    .line 329
    move-result v7

    .line 330
    invoke-interface {v9}, Lcom/apple/android/music/model/CollectionItemView;->getImageAspectRatio()F

    .line 331
    .line 332
    .line 333
    move-result v26

    .line 334
    goto :goto_f

    .line 335
    :cond_18
    move/from16 v7, v25

    .line 336
    .line 337
    :goto_f
    if-eqz v6, :cond_19

    .line 338
    .line 339
    iget-object v8, v1, Lq8/j;->g0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 340
    .line 341
    move-wide/from16 v37, v10

    .line 342
    .line 343
    const v10, 0x7f06010f

    .line 344
    .line 345
    .line 346
    :goto_10
    invoke-static {v8, v10}, Landroidx/databinding/ViewDataBinding;->p(Landroid/view/View;I)I

    .line 347
    .line 348
    .line 349
    move-result v8

    .line 350
    goto :goto_11

    .line 351
    :cond_19
    move-wide/from16 v37, v10

    .line 352
    .line 353
    iget-object v8, v1, Lq8/j;->g0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 354
    .line 355
    const v10, 0x7f06042c

    .line 356
    .line 357
    .line 358
    goto :goto_10

    .line 359
    :goto_11
    const/4 v10, 0x2

    .line 360
    if-ne v7, v10, :cond_1a

    .line 361
    .line 362
    const/4 v10, 0x1

    .line 363
    goto :goto_12

    .line 364
    :cond_1a
    move/from16 v10, v25

    .line 365
    .line 366
    :goto_12
    and-long v39, v2, v23

    .line 367
    .line 368
    cmp-long v11, v39, v28

    .line 369
    .line 370
    if-eqz v11, :cond_1b

    .line 371
    .line 372
    if-eqz v10, :cond_1c

    .line 373
    .line 374
    or-long v2, v2, v35

    .line 375
    .line 376
    :cond_1b
    :goto_13
    move v11, v8

    .line 377
    move-object v8, v5

    .line 378
    move v5, v11

    .line 379
    move/from16 v11, v26

    .line 380
    .line 381
    move/from16 v26, v10

    .line 382
    .line 383
    move-object/from16 v10, v27

    .line 384
    .line 385
    goto :goto_14

    .line 386
    :cond_1c
    const-wide/16 v39, 0x200

    .line 387
    .line 388
    or-long v2, v2, v39

    .line 389
    .line 390
    goto :goto_13

    .line 391
    :cond_1d
    move-wide/from16 v37, v10

    .line 392
    .line 393
    const-wide/16 v35, 0x400

    .line 394
    .line 395
    move-object v8, v5

    .line 396
    move/from16 v5, v25

    .line 397
    .line 398
    move v6, v5

    .line 399
    move v7, v6

    .line 400
    move/from16 v11, v26

    .line 401
    .line 402
    move-object/from16 v10, v27

    .line 403
    .line 404
    move/from16 v26, v7

    .line 405
    .line 406
    goto :goto_14

    .line 407
    :cond_1e
    move-wide/from16 v28, v4

    .line 408
    .line 409
    move-wide/from16 v37, v10

    .line 410
    .line 411
    const-wide/16 v35, 0x400

    .line 412
    .line 413
    move-object/from16 v4, v16

    .line 414
    .line 415
    move-object v8, v4

    .line 416
    move-object v10, v8

    .line 417
    move-object/from16 v30, v10

    .line 418
    .line 419
    move-object/from16 v33, v30

    .line 420
    .line 421
    move/from16 v0, v25

    .line 422
    .line 423
    move v5, v0

    .line 424
    move v6, v5

    .line 425
    move v7, v6

    .line 426
    move/from16 v32, v7

    .line 427
    .line 428
    move/from16 v34, v32

    .line 429
    .line 430
    move/from16 v11, v26

    .line 431
    .line 432
    move/from16 v26, v34

    .line 433
    .line 434
    :goto_14
    and-long v35, v2, v35

    .line 435
    .line 436
    cmp-long v27, v35, v28

    .line 437
    .line 438
    if-eqz v27, :cond_20

    .line 439
    .line 440
    if-eqz v9, :cond_1f

    .line 441
    .line 442
    invoke-interface {v9}, Lcom/apple/android/music/model/CollectionItemView;->getCollectionId()Ljava/lang/String;

    .line 443
    .line 444
    .line 445
    move-result-object v27

    .line 446
    move-wide/from16 v35, v12

    .line 447
    .line 448
    move-object/from16 v12, v27

    .line 449
    .line 450
    goto :goto_15

    .line 451
    :cond_1f
    move-wide/from16 v35, v12

    .line 452
    .line 453
    move-object/from16 v12, v16

    .line 454
    .line 455
    :goto_15
    sget-object v13, Lq8/G0;->a:Ljava/text/DateFormat;

    .line 456
    .line 457
    if-eqz v12, :cond_21

    .line 458
    .line 459
    const-string v13, "0"

    .line 460
    .line 461
    invoke-virtual {v13, v12}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 462
    .line 463
    .line 464
    move-result v12

    .line 465
    if-nez v12, :cond_21

    .line 466
    .line 467
    const/4 v12, 0x1

    .line 468
    goto :goto_16

    .line 469
    :cond_20
    move-wide/from16 v35, v12

    .line 470
    .line 471
    :cond_21
    move/from16 v12, v25

    .line 472
    .line 473
    :goto_16
    and-long v39, v2, v19

    .line 474
    .line 475
    cmp-long v13, v39, v28

    .line 476
    .line 477
    if-eqz v13, :cond_23

    .line 478
    .line 479
    if-eqz v34, :cond_22

    .line 480
    .line 481
    const-string v33, ""

    .line 482
    .line 483
    :cond_22
    invoke-static/range {v33 .. v33}, Landroid/text/Html;->fromHtml(Ljava/lang/String;)Landroid/text/Spanned;

    .line 484
    .line 485
    .line 486
    move-result-object v16

    .line 487
    :cond_23
    and-long v33, v2, v37

    .line 488
    .line 489
    cmp-long v13, v33, v28

    .line 490
    .line 491
    move-wide/from16 v33, v14

    .line 492
    .line 493
    const/16 v14, 0x25

    .line 494
    .line 495
    if-eqz v13, :cond_25

    .line 496
    .line 497
    if-eqz v9, :cond_24

    .line 498
    .line 499
    invoke-interface {v9}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 500
    .line 501
    .line 502
    move-result v7

    .line 503
    :cond_24
    if-ne v7, v14, :cond_25

    .line 504
    .line 505
    const/16 v31, 0x1

    .line 506
    .line 507
    goto :goto_17

    .line 508
    :cond_25
    move/from16 v31, v25

    .line 509
    .line 510
    :goto_17
    and-long v37, v2, v23

    .line 511
    .line 512
    cmp-long v7, v37, v28

    .line 513
    .line 514
    if-eqz v7, :cond_2a

    .line 515
    .line 516
    if-eqz v26, :cond_26

    .line 517
    .line 518
    goto :goto_18

    .line 519
    :cond_26
    move/from16 v12, v25

    .line 520
    .line 521
    :goto_18
    if-eqz v7, :cond_28

    .line 522
    .line 523
    if-eqz v12, :cond_27

    .line 524
    .line 525
    const-wide/32 v26, 0x10000

    .line 526
    .line 527
    .line 528
    :goto_19
    or-long v2, v2, v26

    .line 529
    .line 530
    goto :goto_1a

    .line 531
    :cond_27
    const-wide/32 v26, 0x8000

    .line 532
    .line 533
    .line 534
    goto :goto_19

    .line 535
    :cond_28
    :goto_1a
    if-eqz v12, :cond_29

    .line 536
    .line 537
    goto :goto_1b

    .line 538
    :cond_29
    const/16 v7, 0x8

    .line 539
    .line 540
    goto :goto_1c

    .line 541
    :cond_2a
    :goto_1b
    move/from16 v7, v25

    .line 542
    .line 543
    :goto_1c
    and-long v26, v2, v21

    .line 544
    .line 545
    cmp-long v12, v26, v28

    .line 546
    .line 547
    if-eqz v12, :cond_2f

    .line 548
    .line 549
    if-eqz v32, :cond_2b

    .line 550
    .line 551
    goto :goto_1d

    .line 552
    :cond_2b
    move/from16 v31, v25

    .line 553
    .line 554
    :goto_1d
    if-eqz v12, :cond_2d

    .line 555
    .line 556
    if-eqz v31, :cond_2c

    .line 557
    .line 558
    const-wide/32 v26, 0x40000

    .line 559
    .line 560
    .line 561
    :goto_1e
    or-long v2, v2, v26

    .line 562
    .line 563
    goto :goto_1f

    .line 564
    :cond_2c
    const-wide/32 v26, 0x20000

    .line 565
    .line 566
    .line 567
    goto :goto_1e

    .line 568
    :cond_2d
    :goto_1f
    if-eqz v31, :cond_2e

    .line 569
    .line 570
    goto :goto_20

    .line 571
    :cond_2e
    const/16 v12, 0x8

    .line 572
    .line 573
    goto :goto_21

    .line 574
    :cond_2f
    :goto_20
    move/from16 v12, v25

    .line 575
    .line 576
    :goto_21
    and-long v23, v2, v23

    .line 577
    .line 578
    cmp-long v15, v23, v28

    .line 579
    .line 580
    if-eqz v15, :cond_3a

    .line 581
    .line 582
    iget-object v15, v1, Lq8/i;->X:Lcom/apple/android/music/common/CustomImageView;

    .line 583
    .line 584
    invoke-virtual {v15, v7}, Landroid/view/View;->setVisibility(I)V

    .line 585
    .line 586
    .line 587
    iget-object v7, v1, Lq8/j;->b0:Landroid/widget/RelativeLayout;

    .line 588
    .line 589
    invoke-virtual {v7, v6}, Landroid/view/View;->setEnabled(Z)V

    .line 590
    .line 591
    .line 592
    iget-object v7, v1, Lq8/j;->c0:Lcom/apple/android/music/common/CustomImageView;

    .line 593
    .line 594
    invoke-virtual {v7, v11}, Lcom/apple/android/music/common/CustomImageView;->setAspectRatio(F)V

    .line 595
    .line 596
    .line 597
    iget-object v7, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 598
    .line 599
    invoke-interface {v7}, Landroidx/databinding/f;->p()Lq8/W2;

    .line 600
    .line 601
    .line 602
    move-result-object v7

    .line 603
    iget-object v11, v1, Lq8/j;->e0:Landroid/widget/ImageView;

    .line 604
    .line 605
    invoke-interface {v7, v11, v9}, Lq8/w0;->y(Landroid/widget/ImageView;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 606
    .line 607
    .line 608
    iget-object v7, v1, Lq8/j;->f0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 609
    .line 610
    invoke-static {v7, v9}, Lq8/G0;->w(Landroid/widget/TextView;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 611
    .line 612
    .line 613
    iget-object v7, v1, Lq8/j;->f0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 614
    .line 615
    invoke-static {v7, v9}, Lq8/G0;->t(Landroid/widget/TextView;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 616
    .line 617
    .line 618
    iget-object v7, v1, Lq8/j;->g0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 619
    .line 620
    invoke-virtual {v7, v5}, Landroid/widget/TextView;->setTextColor(I)V

    .line 621
    .line 622
    .line 623
    iget-object v5, v1, Lq8/j;->g0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 624
    .line 625
    invoke-virtual {v5, v6}, Lcom/apple/android/music/common/views/CustomTextView;->setEnabled(Z)V

    .line 626
    .line 627
    .line 628
    iget-object v5, v1, Lq8/j;->g0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 629
    .line 630
    instance-of v6, v9, Lcom/apple/android/music/model/Show;

    .line 631
    .line 632
    if-eqz v6, :cond_30

    .line 633
    .line 634
    move-object v7, v9

    .line 635
    check-cast v7, Lcom/apple/android/music/model/Show;

    .line 636
    .line 637
    invoke-virtual {v7}, Lcom/apple/android/music/model/Show;->getTagline()Ljava/lang/String;

    .line 638
    .line 639
    .line 640
    move-result-object v7

    .line 641
    goto :goto_22

    .line 642
    :cond_30
    instance-of v7, v9, Lcom/apple/android/music/model/Movie;

    .line 643
    .line 644
    if-eqz v7, :cond_31

    .line 645
    .line 646
    move-object v7, v9

    .line 647
    check-cast v7, Lcom/apple/android/music/model/Movie;

    .line 648
    .line 649
    invoke-virtual {v7}, Lcom/apple/android/music/model/Movie;->getTagline()Ljava/lang/String;

    .line 650
    .line 651
    .line 652
    move-result-object v7

    .line 653
    goto :goto_22

    .line 654
    :cond_31
    invoke-interface {v9}, Lcom/apple/android/music/model/CollectionItemView;->getSubTitle()Ljava/lang/String;

    .line 655
    .line 656
    .line 657
    move-result-object v7

    .line 658
    :goto_22
    invoke-virtual {v5, v7}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 659
    .line 660
    .line 661
    iget-object v5, v1, Lq8/j;->g0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 662
    .line 663
    if-eqz v6, :cond_32

    .line 664
    .line 665
    move-object v6, v9

    .line 666
    check-cast v6, Lcom/apple/android/music/model/Show;

    .line 667
    .line 668
    invoke-virtual {v6}, Lcom/apple/android/music/model/Show;->getTagline()Ljava/lang/String;

    .line 669
    .line 670
    .line 671
    move-result-object v6

    .line 672
    goto :goto_23

    .line 673
    :cond_32
    instance-of v6, v9, Lcom/apple/android/music/model/Movie;

    .line 674
    .line 675
    if-eqz v6, :cond_33

    .line 676
    .line 677
    move-object v6, v9

    .line 678
    check-cast v6, Lcom/apple/android/music/model/Movie;

    .line 679
    .line 680
    invoke-virtual {v6}, Lcom/apple/android/music/model/Movie;->getTagline()Ljava/lang/String;

    .line 681
    .line 682
    .line 683
    move-result-object v6

    .line 684
    goto :goto_23

    .line 685
    :cond_33
    invoke-interface {v9}, Lcom/apple/android/music/model/CollectionItemView;->getSubTitle()Ljava/lang/String;

    .line 686
    .line 687
    .line 688
    move-result-object v6

    .line 689
    :goto_23
    invoke-interface {v9}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 690
    .line 691
    .line 692
    move-result v7

    .line 693
    const/16 v11, 0x21

    .line 694
    .line 695
    const/16 v15, 0x1e

    .line 696
    .line 697
    const/4 v13, 0x6

    .line 698
    if-eq v7, v13, :cond_36

    .line 699
    .line 700
    if-eq v7, v15, :cond_36

    .line 701
    .line 702
    if-eq v7, v11, :cond_36

    .line 703
    .line 704
    if-eq v7, v14, :cond_36

    .line 705
    .line 706
    packed-switch v7, :pswitch_data_0

    .line 707
    .line 708
    .line 709
    if-eqz v6, :cond_35

    .line 710
    .line 711
    invoke-virtual {v6}, Ljava/lang/String;->isEmpty()Z

    .line 712
    .line 713
    .line 714
    move-result v6

    .line 715
    if-eqz v6, :cond_34

    .line 716
    .line 717
    goto :goto_24

    .line 718
    :cond_34
    move/from16 v6, v25

    .line 719
    .line 720
    goto :goto_25

    .line 721
    :cond_35
    :goto_24
    const/16 v6, 0x8

    .line 722
    .line 723
    :goto_25
    invoke-virtual {v5, v6}, Landroid/view/View;->setVisibility(I)V

    .line 724
    .line 725
    .line 726
    goto :goto_26

    .line 727
    :cond_36
    :pswitch_0
    const/16 v6, 0x8

    .line 728
    .line 729
    invoke-virtual {v5, v6}, Landroid/view/View;->setVisibility(I)V

    .line 730
    .line 731
    .line 732
    :goto_26
    iget-object v5, v1, Lq8/j;->g0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 733
    .line 734
    invoke-static {v5, v9}, Lq8/G0;->t(Landroid/widget/TextView;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 735
    .line 736
    .line 737
    iget-object v5, v1, Lq8/j;->h0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 738
    .line 739
    invoke-interface {v9}, Lcom/apple/android/music/model/CollectionItemView;->getSecondarySubTitle()Ljava/lang/String;

    .line 740
    .line 741
    .line 742
    move-result-object v6

    .line 743
    invoke-interface {v9}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 744
    .line 745
    .line 746
    move-result v7

    .line 747
    const/4 v14, 0x4

    .line 748
    if-eq v7, v14, :cond_39

    .line 749
    .line 750
    if-eq v7, v13, :cond_39

    .line 751
    .line 752
    if-eq v7, v15, :cond_39

    .line 753
    .line 754
    if-eq v7, v11, :cond_39

    .line 755
    .line 756
    packed-switch v7, :pswitch_data_1

    .line 757
    .line 758
    .line 759
    if-eqz v6, :cond_38

    .line 760
    .line 761
    invoke-virtual {v6}, Ljava/lang/String;->isEmpty()Z

    .line 762
    .line 763
    .line 764
    move-result v6

    .line 765
    if-eqz v6, :cond_37

    .line 766
    .line 767
    goto :goto_27

    .line 768
    :cond_37
    move/from16 v6, v25

    .line 769
    .line 770
    goto :goto_28

    .line 771
    :cond_38
    :goto_27
    const/16 v6, 0x8

    .line 772
    .line 773
    :goto_28
    invoke-virtual {v5, v6}, Landroid/view/View;->setVisibility(I)V

    .line 774
    .line 775
    .line 776
    goto :goto_29

    .line 777
    :cond_39
    :pswitch_1
    const/16 v6, 0x8

    .line 778
    .line 779
    invoke-virtual {v5, v6}, Landroid/view/View;->setVisibility(I)V

    .line 780
    .line 781
    .line 782
    :goto_29
    iget-object v5, v1, Lq8/j;->h0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 783
    .line 784
    invoke-static {v5, v9}, Lq8/G0;->t(Landroid/widget/TextView;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 785
    .line 786
    .line 787
    :cond_3a
    const-wide/16 v5, 0x100

    .line 788
    .line 789
    and-long/2addr v5, v2

    .line 790
    cmp-long v5, v5, v28

    .line 791
    .line 792
    if-eqz v5, :cond_3b

    .line 793
    .line 794
    iget-object v5, v1, Lq8/j;->b0:Landroid/widget/RelativeLayout;

    .line 795
    .line 796
    iget-object v6, v1, Lq8/j;->j0:LU8/b;

    .line 797
    .line 798
    invoke-virtual {v5, v6}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 799
    .line 800
    .line 801
    iget-object v5, v1, Lq8/j;->e0:Landroid/widget/ImageView;

    .line 802
    .line 803
    iget-object v6, v1, Lq8/j;->k0:LU8/b;

    .line 804
    .line 805
    invoke-virtual {v5, v6}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 806
    .line 807
    .line 808
    iget-object v5, v1, Lq8/j;->g0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 809
    .line 810
    iget-object v6, v1, Lq8/j;->i0:LU8/b;

    .line 811
    .line 812
    invoke-virtual {v5, v6}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 813
    .line 814
    .line 815
    :cond_3b
    and-long v5, v2, v33

    .line 816
    .line 817
    cmp-long v5, v5, v28

    .line 818
    .line 819
    if-eqz v5, :cond_3d

    .line 820
    .line 821
    sget v5, Landroidx/databinding/ViewDataBinding;->L:I

    .line 822
    .line 823
    const/4 v14, 0x4

    .line 824
    if-lt v5, v14, :cond_3c

    .line 825
    .line 826
    iget-object v5, v1, Lq8/j;->b0:Landroid/widget/RelativeLayout;

    .line 827
    .line 828
    invoke-virtual {v5, v4}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 829
    .line 830
    .line 831
    :cond_3c
    iget-object v4, v1, Lq8/j;->d0:Lcom/apple/android/music/common/views/Monogram;

    .line 832
    .line 833
    invoke-virtual {v4, v10}, Lcom/apple/android/music/common/views/Monogram;->setUserName(Ljava/lang/String;)V

    .line 834
    .line 835
    .line 836
    iget-object v4, v1, Lq8/j;->f0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 837
    .line 838
    invoke-static {v4, v10}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 839
    .line 840
    .line 841
    :cond_3d
    and-long v4, v2, v35

    .line 842
    .line 843
    cmp-long v4, v4, v28

    .line 844
    .line 845
    if-eqz v4, :cond_3e

    .line 846
    .line 847
    iget-object v4, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 848
    .line 849
    move-object v6, v4

    .line 850
    check-cast v6, Lq8/w0;

    .line 851
    .line 852
    iget-object v7, v1, Lq8/j;->c0:Lcom/apple/android/music/common/CustomImageView;

    .line 853
    .line 854
    const/4 v13, 0x0

    .line 855
    const/4 v14, 0x0

    .line 856
    move-object/from16 v27, v10

    .line 857
    .line 858
    const/4 v10, 0x0

    .line 859
    const/4 v11, 0x0

    .line 860
    const/4 v15, 0x0

    .line 861
    move-object/from16 v4, v16

    .line 862
    .line 863
    const/16 v16, 0x0

    .line 864
    .line 865
    move-wide/from16 v23, v2

    .line 866
    .line 867
    move-object v5, v4

    .line 868
    move v2, v12

    .line 869
    move-object/from16 v4, v27

    .line 870
    .line 871
    move-object/from16 v12, v30

    .line 872
    .line 873
    invoke-static/range {v6 .. v16}, Lq8/G0;->m(Lq8/w0;Landroid/view/View;Ljava/lang/String;Lcom/apple/android/music/model/CollectionItemView;Lj7/a;Lcom/apple/android/music/i0;[Ljava/lang/String;Ljava/lang/Integer;Lq8/G0$c;FLcom/apple/android/music/model/ArtworkVariantType;)V

    .line 874
    .line 875
    .line 876
    goto :goto_2a

    .line 877
    :cond_3e
    move-wide/from16 v23, v2

    .line 878
    .line 879
    move-object v4, v10

    .line 880
    move v2, v12

    .line 881
    move-object/from16 v5, v16

    .line 882
    .line 883
    :goto_2a
    and-long v6, v23, v21

    .line 884
    .line 885
    cmp-long v3, v6, v28

    .line 886
    .line 887
    if-eqz v3, :cond_3f

    .line 888
    .line 889
    iget-object v3, v1, Lq8/j;->d0:Lcom/apple/android/music/common/views/Monogram;

    .line 890
    .line 891
    invoke-virtual {v3, v2}, Landroid/view/View;->setVisibility(I)V

    .line 892
    .line 893
    .line 894
    :cond_3f
    and-long v2, v23, v17

    .line 895
    .line 896
    cmp-long v2, v2, v28

    .line 897
    .line 898
    if-eqz v2, :cond_40

    .line 899
    .line 900
    iget-object v2, v1, Lq8/j;->f0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 901
    .line 902
    invoke-static {v2, v0, v4}, Lq8/T1;->b(Lcom/apple/android/music/common/views/CustomTextView;ZLjava/lang/CharSequence;)V

    .line 903
    .line 904
    .line 905
    :cond_40
    and-long v2, v23, v19

    .line 906
    .line 907
    cmp-long v0, v2, v28

    .line 908
    .line 909
    if-eqz v0, :cond_41

    .line 910
    .line 911
    iget-object v0, v1, Lq8/j;->h0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 912
    .line 913
    invoke-static {v0, v5}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 914
    .line 915
    .line 916
    :cond_41
    return-void

    .line 917
    :catchall_0
    move-exception v0

    .line 918
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 919
    throw v0

    .line 920
    nop

    .line 921
    :pswitch_data_0
    .packed-switch 0x9
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
    .end packed-switch

    .line 922
    .line 923
    .line 924
    .line 925
    .line 926
    .line 927
    .line 928
    .line 929
    .line 930
    .line 931
    .line 932
    .line 933
    :pswitch_data_1
    .packed-switch 0x9
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
    .end packed-switch
.end method

.method public final v()Z
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-wide v0, p0, Lq8/j;->l0:J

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
    const-wide/16 v0, 0x100

    .line 3
    .line 4
    :try_start_0
    iput-wide v0, p0, Lq8/j;->l0:J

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
