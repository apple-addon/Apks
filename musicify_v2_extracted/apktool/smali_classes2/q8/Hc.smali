.class public final Lq8/Hc;
.super Lq8/Gc;
.source "MusicApp"

# interfaces
.implements LU8/b$a;
.implements LU8/c$a;


# static fields
.field public static final n0:Landroid/util/SparseIntArray;


# instance fields
.field public final d0:Landroid/widget/LinearLayout;

.field public final e0:Lcom/apple/android/music/common/views/CustomTextView;

.field public final f0:Lcom/apple/android/music/common/views/CustomTextView;

.field public final g0:Lcom/apple/android/music/common/views/CustomTextView;

.field public final h0:Lcom/apple/android/music/common/CustomImageView;

.field public final i0:Lcom/apple/android/music/common/views/CustomTextView;

.field public final j0:Lcom/apple/android/music/common/views/CustomTextView;

.field public final k0:LU8/b;

.field public final l0:LU8/c;

.field public m0:J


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
    sput-object v0, Lq8/Hc;->n0:Landroid/util/SparseIntArray;

    .line 7
    .line 8
    const v1, 0x7f0a030c

    .line 9
    .line 10
    .line 11
    const/16 v2, 0x9

    .line 12
    .line 13
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public constructor <init>(Landroidx/databinding/f;Landroid/view/View;)V
    .locals 5

    .line 1
    sget-object v0, Lq8/Hc;->n0:Landroid/util/SparseIntArray;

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
    check-cast v1, Lcom/apple/android/music/common/CustomImageView;

    .line 15
    .line 16
    const/16 v3, 0x9

    .line 17
    .line 18
    aget-object v3, v0, v3

    .line 19
    .line 20
    check-cast v3, Landroid/view/View;

    .line 21
    .line 22
    invoke-direct {p0, p2, v3, p1, v1}, Lq8/Gc;-><init>(Landroid/view/View;Landroid/view/View;Landroidx/databinding/f;Lcom/apple/android/music/common/CustomImageView;)V

    .line 23
    .line 24
    .line 25
    const-wide/16 v3, -0x1

    .line 26
    .line 27
    iput-wide v3, p0, Lq8/Hc;->m0:J

    .line 28
    .line 29
    const-class p1, Lq8/w0;

    .line 30
    .line 31
    invoke-virtual {p0, p1}, Landroidx/databinding/ViewDataBinding;->k(Ljava/lang/Class;)V

    .line 32
    .line 33
    .line 34
    iget-object p1, p0, Lq8/Gc;->X:Lcom/apple/android/music/common/CustomImageView;

    .line 35
    .line 36
    invoke-virtual {p1, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 37
    .line 38
    .line 39
    const/4 p1, 0x0

    .line 40
    aget-object p1, v0, p1

    .line 41
    .line 42
    check-cast p1, Landroid/widget/LinearLayout;

    .line 43
    .line 44
    iput-object p1, p0, Lq8/Hc;->d0:Landroid/widget/LinearLayout;

    .line 45
    .line 46
    invoke-virtual {p1, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 47
    .line 48
    .line 49
    const/4 p1, 0x1

    .line 50
    aget-object v1, v0, p1

    .line 51
    .line 52
    check-cast v1, Lcom/apple/android/music/common/views/CustomTextView;

    .line 53
    .line 54
    iput-object v1, p0, Lq8/Hc;->e0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 55
    .line 56
    invoke-virtual {v1, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 57
    .line 58
    .line 59
    const/4 v1, 0x2

    .line 60
    aget-object v3, v0, v1

    .line 61
    .line 62
    check-cast v3, Lcom/apple/android/music/common/views/CustomTextView;

    .line 63
    .line 64
    iput-object v3, p0, Lq8/Hc;->f0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 65
    .line 66
    invoke-virtual {v3, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 67
    .line 68
    .line 69
    const/4 v3, 0x3

    .line 70
    aget-object v3, v0, v3

    .line 71
    .line 72
    check-cast v3, Lcom/apple/android/music/common/views/CustomTextView;

    .line 73
    .line 74
    iput-object v3, p0, Lq8/Hc;->g0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 75
    .line 76
    invoke-virtual {v3, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 77
    .line 78
    .line 79
    const/4 v3, 0x4

    .line 80
    aget-object v3, v0, v3

    .line 81
    .line 82
    check-cast v3, Lcom/apple/android/music/common/CustomImageView;

    .line 83
    .line 84
    iput-object v3, p0, Lq8/Hc;->h0:Lcom/apple/android/music/common/CustomImageView;

    .line 85
    .line 86
    invoke-virtual {v3, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 87
    .line 88
    .line 89
    const/4 v3, 0x5

    .line 90
    aget-object v3, v0, v3

    .line 91
    .line 92
    check-cast v3, Landroid/widget/LinearLayout;

    .line 93
    .line 94
    invoke-virtual {v3, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 95
    .line 96
    .line 97
    const/4 v3, 0x6

    .line 98
    aget-object v3, v0, v3

    .line 99
    .line 100
    check-cast v3, Lcom/apple/android/music/common/views/CustomTextView;

    .line 101
    .line 102
    iput-object v3, p0, Lq8/Hc;->i0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 103
    .line 104
    invoke-virtual {v3, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 105
    .line 106
    .line 107
    const/4 v3, 0x7

    .line 108
    aget-object v0, v0, v3

    .line 109
    .line 110
    check-cast v0, Lcom/apple/android/music/common/views/CustomTextView;

    .line 111
    .line 112
    iput-object v0, p0, Lq8/Hc;->j0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 113
    .line 114
    invoke-virtual {v0, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 115
    .line 116
    .line 117
    const v0, 0x7f0a02dc

    .line 118
    .line 119
    .line 120
    invoke-virtual {p2, v0, p0}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 121
    .line 122
    .line 123
    new-instance p2, LU8/b;

    .line 124
    .line 125
    invoke-direct {p2, p0, p1}, LU8/b;-><init>(LU8/b$a;I)V

    .line 126
    .line 127
    .line 128
    iput-object p2, p0, Lq8/Hc;->k0:LU8/b;

    .line 129
    .line 130
    new-instance p1, LU8/c;

    .line 131
    .line 132
    invoke-direct {p1, p0, v1}, LU8/c;-><init>(LU8/c$a;I)V

    .line 133
    .line 134
    .line 135
    iput-object p1, p0, Lq8/Hc;->l0:LU8/c;

    .line 136
    .line 137
    invoke-virtual {p0}, Lq8/Hc;->x()V

    .line 138
    .line 139
    .line 140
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
    iget-wide p2, p0, Lq8/Hc;->m0:J

    .line 11
    .line 12
    const-wide/16 v0, 0x1

    .line 13
    .line 14
    or-long/2addr p2, v0

    .line 15
    iput-wide p2, p0, Lq8/Hc;->m0:J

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
    const/16 p3, 0x44

    .line 23
    .line 24
    if-ne p2, p3, :cond_2

    .line 25
    .line 26
    monitor-enter p0

    .line 27
    :try_start_1
    iget-wide p2, p0, Lq8/Hc;->m0:J

    .line 28
    .line 29
    const-wide/16 v0, 0x10

    .line 30
    .line 31
    or-long/2addr p2, v0

    .line 32
    iput-wide p2, p0, Lq8/Hc;->m0:J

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
    const/16 p3, 0x172

    .line 40
    .line 41
    if-ne p2, p3, :cond_3

    .line 42
    .line 43
    monitor-enter p0

    .line 44
    :try_start_2
    iget-wide p2, p0, Lq8/Hc;->m0:J

    .line 45
    .line 46
    const-wide/16 v0, 0x20

    .line 47
    .line 48
    or-long/2addr p2, v0

    .line 49
    iput-wide p2, p0, Lq8/Hc;->m0:J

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
    :goto_0
    const/4 p0, 0x0

    .line 57
    return p0
.end method

.method public final a(Landroid/view/View;I)V
    .locals 1

    .line 1
    iget-object p2, p0, Lq8/Gc;->a0:Lcom/apple/android/music/common/R0;

    .line 2
    .line 3
    iget v0, p0, Lq8/Gc;->b0:I

    .line 4
    .line 5
    iget-object p0, p0, Lq8/Gc;->Z:Lcom/apple/android/music/model/CollectionItemView;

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

.method public final c(Landroid/view/View;)Z
    .locals 2

    .line 1
    iget-object v0, p0, Lq8/Gc;->a0:Lcom/apple/android/music/common/R0;

    .line 2
    .line 3
    iget v1, p0, Lq8/Gc;->b0:I

    .line 4
    .line 5
    iget-object p0, p0, Lq8/Gc;->Z:Lcom/apple/android/music/model/CollectionItemView;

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
    const/16 v1, 0x126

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
    iput p1, p0, Lq8/Gc;->c0:I

    .line 13
    .line 14
    monitor-enter p0

    .line 15
    :try_start_0
    iget-wide p1, p0, Lq8/Hc;->m0:J

    .line 16
    .line 17
    const-wide/16 v2, 0x2

    .line 18
    .line 19
    or-long/2addr p1, v2

    .line 20
    iput-wide p1, p0, Lq8/Hc;->m0:J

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
    const/4 v1, 0x0

    .line 34
    const/16 v2, 0x5c

    .line 35
    .line 36
    if-ne v2, p1, :cond_1

    .line 37
    .line 38
    check-cast p2, Lcom/apple/android/music/model/CollectionItemView;

    .line 39
    .line 40
    invoke-virtual {p0, v1, p2}, Landroidx/databinding/ViewDataBinding;->n0(ILandroidx/databinding/h;)V

    .line 41
    .line 42
    .line 43
    iput-object p2, p0, Lq8/Gc;->Z:Lcom/apple/android/music/model/CollectionItemView;

    .line 44
    .line 45
    monitor-enter p0

    .line 46
    :try_start_2
    iget-wide p1, p0, Lq8/Hc;->m0:J

    .line 47
    .line 48
    const-wide/16 v3, 0x1

    .line 49
    .line 50
    or-long/2addr p1, v3

    .line 51
    iput-wide p1, p0, Lq8/Hc;->m0:J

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
    const/16 v2, 0x150

    .line 65
    .line 66
    if-ne v2, p1, :cond_2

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
    iput p1, p0, Lq8/Gc;->b0:I

    .line 75
    .line 76
    monitor-enter p0

    .line 77
    :try_start_4
    iget-wide p1, p0, Lq8/Hc;->m0:J

    .line 78
    .line 79
    const-wide/16 v3, 0x4

    .line 80
    .line 81
    or-long/2addr p1, v3

    .line 82
    iput-wide p1, p0, Lq8/Hc;->m0:J

    .line 83
    .line 84
    monitor-exit p0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 85
    invoke-virtual {p0, v2}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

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
    const/16 v2, 0x5f

    .line 96
    .line 97
    if-ne v2, p1, :cond_3

    .line 98
    .line 99
    check-cast p2, Lcom/apple/android/music/common/R0;

    .line 100
    .line 101
    iput-object p2, p0, Lq8/Gc;->a0:Lcom/apple/android/music/common/R0;

    .line 102
    .line 103
    monitor-enter p0

    .line 104
    :try_start_6
    iget-wide p1, p0, Lq8/Hc;->m0:J

    .line 105
    .line 106
    const-wide/16 v3, 0x8

    .line 107
    .line 108
    or-long/2addr p1, v3

    .line 109
    iput-wide p1, p0, Lq8/Hc;->m0:J

    .line 110
    .line 111
    monitor-exit p0
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_3

    .line 112
    invoke-virtual {p0, v2}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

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
    return v1
.end method

.method public final l()V
    .locals 37

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v2, v1, Lq8/Hc;->m0:J

    .line 5
    .line 6
    const-wide/16 v4, 0x0

    .line 7
    .line 8
    iput-wide v4, v1, Lq8/Hc;->m0:J

    .line 9
    .line 10
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    iget v0, v1, Lq8/Gc;->c0:I

    .line 12
    .line 13
    iget-object v9, v1, Lq8/Gc;->Z:Lcom/apple/android/music/model/CollectionItemView;

    .line 14
    .line 15
    const-wide/16 v6, 0x73

    .line 16
    .line 17
    and-long/2addr v6, v2

    .line 18
    cmp-long v6, v6, v4

    .line 19
    .line 20
    const/16 v17, 0x0

    .line 21
    .line 22
    const/16 v8, 0x8

    .line 23
    .line 24
    const/4 v10, 0x0

    .line 25
    const-wide/16 v11, 0x200

    .line 26
    .line 27
    const-wide/16 v18, 0x51

    .line 28
    .line 29
    const-wide/16 v20, 0x61

    .line 30
    .line 31
    const-wide/16 v13, 0x41

    .line 32
    .line 33
    if-eqz v6, :cond_14

    .line 34
    .line 35
    and-long v15, v2, v13

    .line 36
    .line 37
    cmp-long v6, v15, v4

    .line 38
    .line 39
    if-eqz v6, :cond_8

    .line 40
    .line 41
    if-eqz v9, :cond_0

    .line 42
    .line 43
    const-string v15, "subscriptionHero"

    .line 44
    .line 45
    move-wide/from16 v22, v4

    .line 46
    .line 47
    const-string v4, "subscriptionCover"

    .line 48
    .line 49
    filled-new-array {v15, v4}, [Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v4

    .line 53
    invoke-interface {v9, v4}, Lcom/apple/android/music/model/CollectionItemView;->getImageUrlWithEditorialType([Ljava/lang/String;)Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object v4

    .line 57
    invoke-interface {v9}, Lcom/apple/android/music/model/CollectionItemView;->getSecondaryImageUrl()Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object v5

    .line 61
    invoke-interface {v9}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 62
    .line 63
    .line 64
    move-result v15

    .line 65
    goto :goto_0

    .line 66
    :cond_0
    move-wide/from16 v22, v4

    .line 67
    .line 68
    move v15, v10

    .line 69
    move-object/from16 v4, v17

    .line 70
    .line 71
    move-object v5, v4

    .line 72
    :goto_0
    if-nez v5, :cond_1

    .line 73
    .line 74
    const/16 v16, 0x1

    .line 75
    .line 76
    goto :goto_1

    .line 77
    :cond_1
    move/from16 v16, v10

    .line 78
    .line 79
    :goto_1
    const/16 v7, 0x1e

    .line 80
    .line 81
    if-ne v15, v7, :cond_2

    .line 82
    .line 83
    const/4 v7, 0x1

    .line 84
    goto :goto_2

    .line 85
    :cond_2
    move v7, v10

    .line 86
    :goto_2
    if-eqz v6, :cond_4

    .line 87
    .line 88
    if-eqz v16, :cond_3

    .line 89
    .line 90
    const-wide/32 v24, 0x40000

    .line 91
    .line 92
    .line 93
    :goto_3
    or-long v2, v2, v24

    .line 94
    .line 95
    goto :goto_4

    .line 96
    :cond_3
    const-wide/32 v24, 0x20000

    .line 97
    .line 98
    .line 99
    goto :goto_3

    .line 100
    :cond_4
    :goto_4
    and-long v24, v2, v13

    .line 101
    .line 102
    cmp-long v6, v24, v22

    .line 103
    .line 104
    if-eqz v6, :cond_6

    .line 105
    .line 106
    if-eqz v7, :cond_5

    .line 107
    .line 108
    const-wide/16 v24, 0x400

    .line 109
    .line 110
    or-long v2, v2, v24

    .line 111
    .line 112
    goto :goto_5

    .line 113
    :cond_5
    or-long/2addr v2, v11

    .line 114
    :cond_6
    :goto_5
    if-eqz v16, :cond_7

    .line 115
    .line 116
    move v6, v8

    .line 117
    goto :goto_6

    .line 118
    :cond_7
    move v6, v10

    .line 119
    goto :goto_6

    .line 120
    :cond_8
    move-wide/from16 v22, v4

    .line 121
    .line 122
    move v6, v10

    .line 123
    move v7, v6

    .line 124
    move v15, v7

    .line 125
    move-object/from16 v4, v17

    .line 126
    .line 127
    move-object v5, v4

    .line 128
    :goto_6
    and-long v24, v2, v20

    .line 129
    .line 130
    cmp-long v16, v24, v22

    .line 131
    .line 132
    if-eqz v16, :cond_e

    .line 133
    .line 134
    if-eqz v9, :cond_9

    .line 135
    .line 136
    invoke-interface {v9}, Lcom/apple/android/music/model/CollectionItemView;->getSecondarySubTitle()Ljava/lang/String;

    .line 137
    .line 138
    .line 139
    move-result-object v24

    .line 140
    goto :goto_7

    .line 141
    :cond_9
    move-object/from16 v24, v17

    .line 142
    .line 143
    :goto_7
    if-nez v24, :cond_a

    .line 144
    .line 145
    const/16 v25, 0x1

    .line 146
    .line 147
    goto :goto_8

    .line 148
    :cond_a
    move/from16 v25, v10

    .line 149
    .line 150
    :goto_8
    if-eqz v16, :cond_c

    .line 151
    .line 152
    if-eqz v25, :cond_b

    .line 153
    .line 154
    const-wide/32 v26, 0x11000

    .line 155
    .line 156
    .line 157
    :goto_9
    or-long v2, v2, v26

    .line 158
    .line 159
    goto :goto_a

    .line 160
    :cond_b
    const-wide/32 v26, 0x8800

    .line 161
    .line 162
    .line 163
    goto :goto_9

    .line 164
    :cond_c
    :goto_a
    if-eqz v25, :cond_d

    .line 165
    .line 166
    move/from16 v16, v8

    .line 167
    .line 168
    goto :goto_b

    .line 169
    :cond_d
    move/from16 v16, v10

    .line 170
    .line 171
    goto :goto_b

    .line 172
    :cond_e
    move/from16 v16, v10

    .line 173
    .line 174
    move/from16 v25, v16

    .line 175
    .line 176
    move-object/from16 v24, v17

    .line 177
    .line 178
    :goto_b
    and-long v26, v2, v18

    .line 179
    .line 180
    cmp-long v26, v26, v22

    .line 181
    .line 182
    if-eqz v26, :cond_13

    .line 183
    .line 184
    if-eqz v9, :cond_f

    .line 185
    .line 186
    invoke-interface {v9}, Lcom/apple/android/music/model/CollectionItemView;->getCaption()Ljava/lang/String;

    .line 187
    .line 188
    .line 189
    move-result-object v27

    .line 190
    goto :goto_c

    .line 191
    :cond_f
    move-object/from16 v27, v17

    .line 192
    .line 193
    :goto_c
    if-nez v27, :cond_10

    .line 194
    .line 195
    const/16 v28, 0x1

    .line 196
    .line 197
    goto :goto_d

    .line 198
    :cond_10
    move/from16 v28, v10

    .line 199
    .line 200
    :goto_d
    if-eqz v26, :cond_11

    .line 201
    .line 202
    if-eqz v28, :cond_12

    .line 203
    .line 204
    const-wide/16 v29, 0x100

    .line 205
    .line 206
    :goto_e
    or-long v2, v2, v29

    .line 207
    .line 208
    :cond_11
    move-object/from16 v26, v4

    .line 209
    .line 210
    move/from16 v4, v16

    .line 211
    .line 212
    goto :goto_f

    .line 213
    :cond_12
    const-wide/16 v29, 0x80

    .line 214
    .line 215
    goto :goto_e

    .line 216
    :cond_13
    move-object/from16 v26, v4

    .line 217
    .line 218
    move/from16 v28, v10

    .line 219
    .line 220
    move/from16 v4, v16

    .line 221
    .line 222
    move-object/from16 v27, v17

    .line 223
    .line 224
    goto :goto_f

    .line 225
    :cond_14
    move-wide/from16 v22, v4

    .line 226
    .line 227
    move v4, v10

    .line 228
    move v6, v4

    .line 229
    move v7, v6

    .line 230
    move v15, v7

    .line 231
    move/from16 v25, v15

    .line 232
    .line 233
    move/from16 v28, v25

    .line 234
    .line 235
    move-object/from16 v5, v17

    .line 236
    .line 237
    move-object/from16 v24, v5

    .line 238
    .line 239
    move-object/from16 v26, v24

    .line 240
    .line 241
    move-object/from16 v27, v26

    .line 242
    .line 243
    :goto_f
    and-long v29, v2, v18

    .line 244
    .line 245
    cmp-long v16, v29, v22

    .line 246
    .line 247
    if-eqz v16, :cond_16

    .line 248
    .line 249
    if-eqz v28, :cond_15

    .line 250
    .line 251
    const-string v27, ""

    .line 252
    .line 253
    :cond_15
    invoke-static/range {v27 .. v27}, Landroid/text/Html;->fromHtml(Ljava/lang/String;)Landroid/text/Spanned;

    .line 254
    .line 255
    .line 256
    move-result-object v16

    .line 257
    move-object/from16 v35, v16

    .line 258
    .line 259
    goto :goto_10

    .line 260
    :cond_16
    move-object/from16 v35, v17

    .line 261
    .line 262
    :goto_10
    and-long/2addr v11, v2

    .line 263
    cmp-long v11, v11, v22

    .line 264
    .line 265
    if-eqz v11, :cond_17

    .line 266
    .line 267
    const/16 v11, 0x1b

    .line 268
    .line 269
    if-ne v15, v11, :cond_17

    .line 270
    .line 271
    const/4 v11, 0x1

    .line 272
    goto :goto_11

    .line 273
    :cond_17
    move v11, v10

    .line 274
    :goto_11
    and-long v15, v2, v20

    .line 275
    .line 276
    cmp-long v12, v15, v22

    .line 277
    .line 278
    if-eqz v12, :cond_19

    .line 279
    .line 280
    if-eqz v25, :cond_18

    .line 281
    .line 282
    const-string v24, ""

    .line 283
    .line 284
    :cond_18
    invoke-static/range {v24 .. v24}, Landroid/text/Html;->fromHtml(Ljava/lang/String;)Landroid/text/Spanned;

    .line 285
    .line 286
    .line 287
    move-result-object v12

    .line 288
    goto :goto_12

    .line 289
    :cond_19
    move-object/from16 v12, v17

    .line 290
    .line 291
    :goto_12
    and-long v15, v2, v13

    .line 292
    .line 293
    cmp-long v15, v15, v22

    .line 294
    .line 295
    const-wide/16 v24, 0x2000

    .line 296
    .line 297
    if-eqz v15, :cond_1c

    .line 298
    .line 299
    if-eqz v7, :cond_1a

    .line 300
    .line 301
    const/4 v11, 0x1

    .line 302
    :cond_1a
    if-eqz v15, :cond_1d

    .line 303
    .line 304
    if-eqz v11, :cond_1b

    .line 305
    .line 306
    const-wide/16 v15, 0x4000

    .line 307
    .line 308
    or-long/2addr v2, v15

    .line 309
    goto :goto_13

    .line 310
    :cond_1b
    or-long v2, v2, v24

    .line 311
    .line 312
    goto :goto_13

    .line 313
    :cond_1c
    move v11, v10

    .line 314
    :cond_1d
    :goto_13
    and-long v15, v2, v24

    .line 315
    .line 316
    cmp-long v7, v15, v22

    .line 317
    .line 318
    const/4 v15, 0x0

    .line 319
    if-eqz v7, :cond_1e

    .line 320
    .line 321
    if-eqz v9, :cond_1e

    .line 322
    .line 323
    invoke-interface {v9}, Lcom/apple/android/music/model/CollectionItemView;->getImageAspectRatio()F

    .line 324
    .line 325
    .line 326
    move-result v7

    .line 327
    goto :goto_14

    .line 328
    :cond_1e
    move v7, v15

    .line 329
    :goto_14
    and-long/2addr v13, v2

    .line 330
    cmp-long v13, v13, v22

    .line 331
    .line 332
    if-eqz v13, :cond_20

    .line 333
    .line 334
    if-eqz v11, :cond_1f

    .line 335
    .line 336
    const/high16 v7, 0x3f800000    # 1.0f

    .line 337
    .line 338
    :cond_1f
    move v15, v7

    .line 339
    :cond_20
    if-eqz v13, :cond_21

    .line 340
    .line 341
    iget-object v7, v1, Lq8/Gc;->X:Lcom/apple/android/music/common/CustomImageView;

    .line 342
    .line 343
    invoke-virtual {v7, v6}, Landroid/view/View;->setVisibility(I)V

    .line 344
    .line 345
    .line 346
    iget-object v6, v1, Lq8/Gc;->X:Lcom/apple/android/music/common/CustomImageView;

    .line 347
    .line 348
    invoke-virtual {v6, v15}, Lcom/apple/android/music/common/CustomImageView;->setAspectRatio(F)V

    .line 349
    .line 350
    .line 351
    iget-object v6, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 352
    .line 353
    check-cast v6, Lq8/w0;

    .line 354
    .line 355
    iget-object v7, v1, Lq8/Gc;->X:Lcom/apple/android/music/common/CustomImageView;

    .line 356
    .line 357
    const/4 v13, 0x0

    .line 358
    const/4 v14, 0x0

    .line 359
    move v11, v10

    .line 360
    const/4 v10, 0x0

    .line 361
    move v15, v11

    .line 362
    const/4 v11, 0x0

    .line 363
    move-object/from16 v16, v12

    .line 364
    .line 365
    const/4 v12, 0x0

    .line 366
    move/from16 v24, v15

    .line 367
    .line 368
    const/4 v15, 0x0

    .line 369
    move-object/from16 v25, v16

    .line 370
    .line 371
    const/16 v16, 0x0

    .line 372
    .line 373
    move-object v8, v5

    .line 374
    move/from16 v5, v24

    .line 375
    .line 376
    move-object/from16 v36, v25

    .line 377
    .line 378
    invoke-static/range {v6 .. v16}, Lq8/G0;->m(Lq8/w0;Landroid/view/View;Ljava/lang/String;Lcom/apple/android/music/model/CollectionItemView;Lj7/a;Lcom/apple/android/music/i0;[Ljava/lang/String;Ljava/lang/Integer;Lq8/G0$c;FLcom/apple/android/music/model/ArtworkVariantType;)V

    .line 379
    .line 380
    .line 381
    iget-object v6, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 382
    .line 383
    invoke-interface {v6}, Landroidx/databinding/f;->p()Lq8/W2;

    .line 384
    .line 385
    .line 386
    move-result-object v6

    .line 387
    iget-object v7, v1, Lq8/Hc;->f0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 388
    .line 389
    invoke-virtual {v6, v7, v9}, Lq8/W2;->M(Lcom/apple/android/music/common/views/CustomTextView;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 390
    .line 391
    .line 392
    iget-object v6, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 393
    .line 394
    move-object/from16 v24, v6

    .line 395
    .line 396
    check-cast v24, Lq8/w0;

    .line 397
    .line 398
    iget-object v6, v1, Lq8/Hc;->h0:Lcom/apple/android/music/common/CustomImageView;

    .line 399
    .line 400
    sget-object v28, Lj7/a;->SPECIFIC_RECTANGLE:Lj7/a;

    .line 401
    .line 402
    const/16 v31, 0x0

    .line 403
    .line 404
    const/16 v32, 0x0

    .line 405
    .line 406
    const/16 v27, 0x0

    .line 407
    .line 408
    const/16 v29, 0x0

    .line 409
    .line 410
    const/16 v30, 0x0

    .line 411
    .line 412
    const/16 v33, 0x0

    .line 413
    .line 414
    const/16 v34, 0x0

    .line 415
    .line 416
    move-object/from16 v25, v6

    .line 417
    .line 418
    invoke-static/range {v24 .. v34}, Lq8/G0;->m(Lq8/w0;Landroid/view/View;Ljava/lang/String;Lcom/apple/android/music/model/CollectionItemView;Lj7/a;Lcom/apple/android/music/i0;[Ljava/lang/String;Ljava/lang/Integer;Lq8/G0$c;FLcom/apple/android/music/model/ArtworkVariantType;)V

    .line 419
    .line 420
    .line 421
    goto :goto_15

    .line 422
    :cond_21
    move v5, v10

    .line 423
    move-object/from16 v36, v12

    .line 424
    .line 425
    :goto_15
    const-wide/16 v6, 0x40

    .line 426
    .line 427
    and-long/2addr v6, v2

    .line 428
    cmp-long v6, v6, v22

    .line 429
    .line 430
    if-eqz v6, :cond_22

    .line 431
    .line 432
    iget-object v6, v1, Lq8/Hc;->d0:Landroid/widget/LinearLayout;

    .line 433
    .line 434
    iget-object v7, v1, Lq8/Hc;->k0:LU8/b;

    .line 435
    .line 436
    invoke-virtual {v6, v7}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 437
    .line 438
    .line 439
    iget-object v6, v1, Lq8/Hc;->d0:Landroid/widget/LinearLayout;

    .line 440
    .line 441
    iget-object v7, v1, Lq8/Hc;->l0:LU8/c;

    .line 442
    .line 443
    invoke-virtual {v6, v7}, Landroid/view/View;->setOnLongClickListener(Landroid/view/View$OnLongClickListener;)V

    .line 444
    .line 445
    .line 446
    :cond_22
    and-long v6, v2, v18

    .line 447
    .line 448
    cmp-long v6, v6, v22

    .line 449
    .line 450
    if-eqz v6, :cond_23

    .line 451
    .line 452
    iget-object v6, v1, Lq8/Hc;->e0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 453
    .line 454
    move-object/from16 v7, v35

    .line 455
    .line 456
    invoke-static {v6, v7}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 457
    .line 458
    .line 459
    :cond_23
    const-wide/16 v6, 0x43

    .line 460
    .line 461
    and-long/2addr v6, v2

    .line 462
    cmp-long v6, v6, v22

    .line 463
    .line 464
    if-eqz v6, :cond_2e

    .line 465
    .line 466
    iget-object v6, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 467
    .line 468
    invoke-interface {v6}, Landroidx/databinding/f;->p()Lq8/W2;

    .line 469
    .line 470
    .line 471
    iget-object v6, v1, Lq8/Hc;->g0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 472
    .line 473
    invoke-interface {v9}, Lcom/apple/android/music/model/CollectionItemView;->getTitle()Ljava/lang/String;

    .line 474
    .line 475
    .line 476
    move-result-object v7

    .line 477
    instance-of v8, v9, Lcom/apple/android/music/model/Show;

    .line 478
    .line 479
    if-eqz v8, :cond_24

    .line 480
    .line 481
    move-object v8, v9

    .line 482
    check-cast v8, Lcom/apple/android/music/model/Show;

    .line 483
    .line 484
    invoke-virtual {v8}, Lcom/apple/android/music/model/Show;->getTagline()Ljava/lang/String;

    .line 485
    .line 486
    .line 487
    move-result-object v8

    .line 488
    goto :goto_16

    .line 489
    :cond_24
    instance-of v8, v9, Lcom/apple/android/music/model/Movie;

    .line 490
    .line 491
    if-eqz v8, :cond_25

    .line 492
    .line 493
    move-object v8, v9

    .line 494
    check-cast v8, Lcom/apple/android/music/model/Movie;

    .line 495
    .line 496
    invoke-virtual {v8}, Lcom/apple/android/music/model/Movie;->getTagline()Ljava/lang/String;

    .line 497
    .line 498
    .line 499
    move-result-object v8

    .line 500
    goto :goto_16

    .line 501
    :cond_25
    invoke-interface {v9}, Lcom/apple/android/music/model/CollectionItemView;->getSubTitle()Ljava/lang/String;

    .line 502
    .line 503
    .line 504
    move-result-object v8

    .line 505
    :goto_16
    invoke-static {v9}, Lq8/G0;->l(Lcom/apple/android/music/model/CollectionItemView;)Z

    .line 506
    .line 507
    .line 508
    move-result v10

    .line 509
    if-eqz v10, :cond_26

    .line 510
    .line 511
    move-object v7, v8

    .line 512
    :cond_26
    const/16 v10, 0x140

    .line 513
    .line 514
    if-eqz v8, :cond_27

    .line 515
    .line 516
    invoke-static {v9}, Lq8/G0;->l(Lcom/apple/android/music/model/CollectionItemView;)Z

    .line 517
    .line 518
    .line 519
    move-result v8

    .line 520
    if-eqz v8, :cond_28

    .line 521
    .line 522
    :cond_27
    const/16 v7, 0x8

    .line 523
    .line 524
    goto :goto_19

    .line 525
    :cond_28
    invoke-virtual {v6, v5}, Landroid/view/View;->setVisibility(I)V

    .line 526
    .line 527
    .line 528
    if-ne v0, v10, :cond_29

    .line 529
    .line 530
    if-nez v7, :cond_29

    .line 531
    .line 532
    const/4 v7, 0x2

    .line 533
    invoke-virtual {v6, v7}, Landroid/widget/TextView;->setMaxLines(I)V

    .line 534
    .line 535
    .line 536
    invoke-virtual {v6}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 537
    .line 538
    .line 539
    move-result-object v7

    .line 540
    invoke-virtual {v7}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 541
    .line 542
    .line 543
    move-result-object v7

    .line 544
    const v8, 0x7f06010f

    .line 545
    .line 546
    .line 547
    invoke-virtual {v7, v8}, Landroid/content/res/Resources;->getColor(I)I

    .line 548
    .line 549
    .line 550
    move-result v7

    .line 551
    invoke-virtual {v6, v7}, Landroid/widget/TextView;->setTextColor(I)V

    .line 552
    .line 553
    .line 554
    goto :goto_17

    .line 555
    :cond_29
    const/4 v7, 0x1

    .line 556
    invoke-virtual {v6, v7}, Landroid/widget/TextView;->setMaxLines(I)V

    .line 557
    .line 558
    .line 559
    invoke-virtual {v6}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 560
    .line 561
    .line 562
    move-result-object v7

    .line 563
    invoke-virtual {v7}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 564
    .line 565
    .line 566
    move-result-object v7

    .line 567
    const v8, 0x7f0603f2

    .line 568
    .line 569
    .line 570
    invoke-virtual {v7, v8}, Landroid/content/res/Resources;->getColor(I)I

    .line 571
    .line 572
    .line 573
    move-result v7

    .line 574
    invoke-virtual {v6, v7}, Landroid/widget/TextView;->setTextColor(I)V

    .line 575
    .line 576
    .line 577
    :goto_17
    invoke-interface {v9}, Lcom/apple/android/music/model/CollectionItemView;->getSubTitle()Ljava/lang/String;

    .line 578
    .line 579
    .line 580
    move-result-object v7

    .line 581
    if-nez v7, :cond_2a

    .line 582
    .line 583
    const-string v7, ""

    .line 584
    .line 585
    goto :goto_18

    .line 586
    :cond_2a
    invoke-interface {v9}, Lcom/apple/android/music/model/CollectionItemView;->getSubTitle()Ljava/lang/String;

    .line 587
    .line 588
    .line 589
    move-result-object v7

    .line 590
    :goto_18
    invoke-static {v7, v5}, Landroid/text/Html;->fromHtml(Ljava/lang/String;I)Landroid/text/Spanned;

    .line 591
    .line 592
    .line 593
    move-result-object v7

    .line 594
    invoke-virtual {v6, v7}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 595
    .line 596
    .line 597
    const/16 v7, 0x8

    .line 598
    .line 599
    goto :goto_1a

    .line 600
    :goto_19
    invoke-virtual {v6, v7}, Landroid/view/View;->setVisibility(I)V

    .line 601
    .line 602
    .line 603
    :goto_1a
    iget-object v6, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 604
    .line 605
    invoke-interface {v6}, Landroidx/databinding/f;->p()Lq8/W2;

    .line 606
    .line 607
    .line 608
    iget-object v6, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 609
    .line 610
    invoke-interface {v6}, Landroidx/databinding/f;->p()Lq8/W2;

    .line 611
    .line 612
    .line 613
    iget-object v6, v1, Lq8/Hc;->j0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 614
    .line 615
    const/16 v8, 0x13c

    .line 616
    .line 617
    if-ne v0, v8, :cond_2e

    .line 618
    .line 619
    instance-of v0, v9, Lcom/apple/android/music/model/PageModule;

    .line 620
    .line 621
    if-eqz v0, :cond_2e

    .line 622
    .line 623
    move-object v0, v9

    .line 624
    check-cast v0, Lcom/apple/android/music/model/PageModule;

    .line 625
    .line 626
    invoke-virtual {v0, v5}, Lcom/apple/android/music/model/PageModule;->getItemAtIndex(I)Lcom/apple/android/music/model/CollectionItemView;

    .line 627
    .line 628
    .line 629
    move-result-object v8

    .line 630
    instance-of v8, v8, Lcom/apple/android/music/model/RadioStation;

    .line 631
    .line 632
    if-eqz v8, :cond_2e

    .line 633
    .line 634
    invoke-virtual {v0, v5}, Lcom/apple/android/music/model/PageModule;->getItemAtIndex(I)Lcom/apple/android/music/model/CollectionItemView;

    .line 635
    .line 636
    .line 637
    move-result-object v0

    .line 638
    check-cast v0, Lcom/apple/android/music/model/RadioStation;

    .line 639
    .line 640
    invoke-virtual {v0}, Lcom/apple/android/music/model/BaseContentItem;->getNotes()Lcom/apple/android/music/model/Notes;

    .line 641
    .line 642
    .line 643
    move-result-object v8

    .line 644
    if-eqz v8, :cond_2b

    .line 645
    .line 646
    invoke-virtual {v0}, Lcom/apple/android/music/model/BaseContentItem;->getNotes()Lcom/apple/android/music/model/Notes;

    .line 647
    .line 648
    .line 649
    move-result-object v0

    .line 650
    invoke-virtual {v0}, Lcom/apple/android/music/model/Notes;->getShortNotes()Ljava/lang/String;

    .line 651
    .line 652
    .line 653
    move-result-object v17

    .line 654
    :cond_2b
    if-eqz v17, :cond_2d

    .line 655
    .line 656
    invoke-interface {v9}, Lcom/apple/android/music/model/CollectionItemView;->getKind()I

    .line 657
    .line 658
    .line 659
    move-result v0

    .line 660
    if-ne v0, v10, :cond_2c

    .line 661
    .line 662
    goto :goto_1b

    .line 663
    :cond_2c
    invoke-virtual {v6, v5}, Landroid/view/View;->setVisibility(I)V

    .line 664
    .line 665
    .line 666
    invoke-static/range {v17 .. v17}, Landroid/text/Html;->fromHtml(Ljava/lang/String;)Landroid/text/Spanned;

    .line 667
    .line 668
    .line 669
    move-result-object v0

    .line 670
    invoke-virtual {v6, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 671
    .line 672
    .line 673
    goto :goto_1c

    .line 674
    :cond_2d
    :goto_1b
    invoke-virtual {v6, v7}, Landroid/view/View;->setVisibility(I)V

    .line 675
    .line 676
    .line 677
    :cond_2e
    :goto_1c
    and-long v2, v2, v20

    .line 678
    .line 679
    cmp-long v0, v2, v22

    .line 680
    .line 681
    if-eqz v0, :cond_2f

    .line 682
    .line 683
    iget-object v0, v1, Lq8/Hc;->i0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 684
    .line 685
    move-object/from16 v12, v36

    .line 686
    .line 687
    invoke-static {v0, v12}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 688
    .line 689
    .line 690
    iget-object v0, v1, Lq8/Hc;->i0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 691
    .line 692
    invoke-virtual {v0, v4}, Landroid/view/View;->setVisibility(I)V

    .line 693
    .line 694
    .line 695
    :cond_2f
    return-void

    .line 696
    :catchall_0
    move-exception v0

    .line 697
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 698
    throw v0
.end method

.method public final v()Z
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-wide v0, p0, Lq8/Hc;->m0:J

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
    const-wide/16 v0, 0x40

    .line 3
    .line 4
    :try_start_0
    iput-wide v0, p0, Lq8/Hc;->m0:J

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
