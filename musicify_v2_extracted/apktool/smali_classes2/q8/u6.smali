.class public final Lq8/u6;
.super Lq8/s6;
.source "MusicApp"

# interfaces
.implements LU8/b$a;


# static fields
.field public static final j0:Landroidx/databinding/ViewDataBinding$f;

.field public static final k0:Landroid/util/SparseIntArray;


# instance fields
.field public final f0:Lq8/Qc;

.field public final g0:LU8/b;

.field public final h0:LU8/b;

.field public i0:J


# direct methods
.method static constructor <clinit>()V
    .locals 5

    .line 1
    new-instance v0, Landroidx/databinding/ViewDataBinding$f;

    .line 2
    .line 3
    const/16 v1, 0xa

    .line 4
    .line 5
    invoke-direct {v0, v1}, Landroidx/databinding/ViewDataBinding$f;-><init>(I)V

    .line 6
    .line 7
    .line 8
    sput-object v0, Lq8/u6;->j0:Landroidx/databinding/ViewDataBinding$f;

    .line 9
    .line 10
    const-string v1, "shows_header_page_bottom"

    .line 11
    .line 12
    filled-new-array {v1}, [Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    const/4 v2, 0x7

    .line 17
    filled-new-array {v2}, [I

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    const v3, 0x7f0d072e

    .line 22
    .line 23
    .line 24
    filled-new-array {v3}, [I

    .line 25
    .line 26
    .line 27
    move-result-object v3

    .line 28
    const/4 v4, 0x2

    .line 29
    invoke-virtual {v0, v4, v1, v2, v3}, Landroidx/databinding/ViewDataBinding$f;->a(I[Ljava/lang/String;[I[I)V

    .line 30
    .line 31
    .line 32
    new-instance v0, Landroid/util/SparseIntArray;

    .line 33
    .line 34
    invoke-direct {v0}, Landroid/util/SparseIntArray;-><init>()V

    .line 35
    .line 36
    .line 37
    sput-object v0, Lq8/u6;->k0:Landroid/util/SparseIntArray;

    .line 38
    .line 39
    const v1, 0x7f0a0642

    .line 40
    .line 41
    .line 42
    const/16 v2, 0x8

    .line 43
    .line 44
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 45
    .line 46
    .line 47
    const v1, 0x7f0a0639

    .line 48
    .line 49
    .line 50
    const/16 v2, 0x9

    .line 51
    .line 52
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 53
    .line 54
    .line 55
    return-void
.end method

.method public constructor <init>(Landroidx/databinding/f;Landroid/view/View;)V
    .locals 11

    .line 1
    sget-object v0, Lq8/u6;->j0:Landroidx/databinding/ViewDataBinding$f;

    .line 2
    .line 3
    sget-object v1, Lq8/u6;->k0:Landroid/util/SparseIntArray;

    .line 4
    .line 5
    const/16 v2, 0xa

    .line 6
    .line 7
    invoke-static {p1, p2, v2, v0, v1}, Landroidx/databinding/ViewDataBinding;->C(Landroidx/databinding/f;Landroid/view/View;ILandroidx/databinding/ViewDataBinding$f;Landroid/util/SparseIntArray;)[Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    const/4 v1, 0x6

    .line 12
    aget-object v1, v0, v1

    .line 13
    .line 14
    move-object v5, v1

    .line 15
    check-cast v5, Lcom/apple/android/music/common/views/TintableImageView;

    .line 16
    .line 17
    const/4 v1, 0x0

    .line 18
    aget-object v1, v0, v1

    .line 19
    .line 20
    move-object v6, v1

    .line 21
    check-cast v6, Landroid/widget/LinearLayout;

    .line 22
    .line 23
    const/16 v1, 0x9

    .line 24
    .line 25
    aget-object v1, v0, v1

    .line 26
    .line 27
    check-cast v1, Landroid/widget/LinearLayout;

    .line 28
    .line 29
    const/4 v1, 0x5

    .line 30
    aget-object v1, v0, v1

    .line 31
    .line 32
    move-object v7, v1

    .line 33
    check-cast v7, Lcom/apple/android/music/common/views/CustomTextView;

    .line 34
    .line 35
    const/4 v1, 0x3

    .line 36
    aget-object v1, v0, v1

    .line 37
    .line 38
    move-object v8, v1

    .line 39
    check-cast v8, Lcom/apple/android/music/common/views/ExpandCollapseTextView;

    .line 40
    .line 41
    const/16 v1, 0x8

    .line 42
    .line 43
    aget-object v1, v0, v1

    .line 44
    .line 45
    check-cast v1, Landroid/widget/Space;

    .line 46
    .line 47
    const/4 v1, 0x1

    .line 48
    aget-object v2, v0, v1

    .line 49
    .line 50
    move-object v9, v2

    .line 51
    check-cast v9, Lcom/apple/android/music/common/CustomImageView;

    .line 52
    .line 53
    const/4 v2, 0x4

    .line 54
    aget-object v2, v0, v2

    .line 55
    .line 56
    move-object v10, v2

    .line 57
    check-cast v10, Landroid/widget/ImageView;

    .line 58
    .line 59
    move-object v2, p0

    .line 60
    move-object v3, p1

    .line 61
    move-object v4, p2

    .line 62
    invoke-direct/range {v2 .. v10}, Lq8/s6;-><init>(Landroidx/databinding/f;Landroid/view/View;Lcom/apple/android/music/common/views/TintableImageView;Landroid/widget/LinearLayout;Lcom/apple/android/music/common/views/CustomTextView;Lcom/apple/android/music/common/views/ExpandCollapseTextView;Lcom/apple/android/music/common/CustomImageView;Landroid/widget/ImageView;)V

    .line 63
    .line 64
    .line 65
    const-wide/16 p0, -0x1

    .line 66
    .line 67
    iput-wide p0, v2, Lq8/u6;->i0:J

    .line 68
    .line 69
    iget-object p0, v2, Lq8/s6;->Y:Landroid/view/View;

    .line 70
    .line 71
    check-cast p0, Lcom/apple/android/music/common/views/TintableImageView;

    .line 72
    .line 73
    const/4 p1, 0x0

    .line 74
    invoke-virtual {p0, p1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 75
    .line 76
    .line 77
    iget-object p0, v2, Lq8/s6;->Z:Landroid/view/View;

    .line 78
    .line 79
    check-cast p0, Landroid/widget/LinearLayout;

    .line 80
    .line 81
    invoke-virtual {p0, p1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 82
    .line 83
    .line 84
    iget-object p0, v2, Lq8/s6;->X:Lcom/apple/android/music/common/views/CustomTextView;

    .line 85
    .line 86
    invoke-virtual {p0, p1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 87
    .line 88
    .line 89
    iget-object p0, v2, Lq8/s6;->a0:Landroid/view/View;

    .line 90
    .line 91
    check-cast p0, Lcom/apple/android/music/common/views/ExpandCollapseTextView;

    .line 92
    .line 93
    invoke-virtual {p0, p1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 94
    .line 95
    .line 96
    iget-object p0, v2, Lq8/s6;->b0:Ljava/lang/Object;

    .line 97
    .line 98
    check-cast p0, Lcom/apple/android/music/common/CustomImageView;

    .line 99
    .line 100
    invoke-virtual {p0, p1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 101
    .line 102
    .line 103
    iget-object p0, v2, Lq8/s6;->c0:Ljava/lang/Object;

    .line 104
    .line 105
    check-cast p0, Landroid/widget/ImageView;

    .line 106
    .line 107
    invoke-virtual {p0, p1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 108
    .line 109
    .line 110
    const/4 p0, 0x2

    .line 111
    aget-object p2, v0, p0

    .line 112
    .line 113
    check-cast p2, Landroid/widget/LinearLayout;

    .line 114
    .line 115
    invoke-virtual {p2, p1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 116
    .line 117
    .line 118
    const/4 p1, 0x7

    .line 119
    aget-object p1, v0, p1

    .line 120
    .line 121
    check-cast p1, Lq8/Qc;

    .line 122
    .line 123
    iput-object p1, v2, Lq8/u6;->f0:Lq8/Qc;

    .line 124
    .line 125
    if-eqz p1, :cond_0

    .line 126
    .line 127
    iput-object v2, p1, Landroidx/databinding/ViewDataBinding;->l:Landroidx/databinding/ViewDataBinding;

    .line 128
    .line 129
    :cond_0
    const p1, 0x7f0a02dc

    .line 130
    .line 131
    .line 132
    invoke-virtual {v4, p1, v2}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 133
    .line 134
    .line 135
    new-instance p1, LU8/b;

    .line 136
    .line 137
    invoke-direct {p1, v2, v1}, LU8/b;-><init>(LU8/b$a;I)V

    .line 138
    .line 139
    .line 140
    iput-object p1, v2, Lq8/u6;->g0:LU8/b;

    .line 141
    .line 142
    new-instance p1, LU8/b;

    .line 143
    .line 144
    invoke-direct {p1, v2, p0}, LU8/b;-><init>(LU8/b$a;I)V

    .line 145
    .line 146
    .line 147
    iput-object p1, v2, Lq8/u6;->h0:LU8/b;

    .line 148
    .line 149
    invoke-virtual {v2}, Lq8/u6;->x()V

    .line 150
    .line 151
    .line 152
    return-void
.end method


# virtual methods
.method public final S(IILjava/lang/Object;)Z
    .locals 3

    .line 1
    const/4 v0, 0x1

    .line 2
    if-eqz p1, :cond_1

    .line 3
    .line 4
    if-eq p1, v0, :cond_0

    .line 5
    .line 6
    goto :goto_0

    .line 7
    :cond_0
    check-cast p3, Lcom/apple/android/music/model/Show;

    .line 8
    .line 9
    if-nez p2, :cond_2

    .line 10
    .line 11
    monitor-enter p0

    .line 12
    :try_start_0
    iget-wide p1, p0, Lq8/u6;->i0:J

    .line 13
    .line 14
    const-wide/16 v1, 0x2

    .line 15
    .line 16
    or-long/2addr p1, v1

    .line 17
    iput-wide p1, p0, Lq8/u6;->i0:J

    .line 18
    .line 19
    monitor-exit p0

    .line 20
    return v0

    .line 21
    :catchall_0
    move-exception p1

    .line 22
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 23
    throw p1

    .line 24
    :cond_1
    check-cast p3, Lcom/apple/android/music/model/CollectionItemView;

    .line 25
    .line 26
    if-nez p2, :cond_2

    .line 27
    .line 28
    monitor-enter p0

    .line 29
    :try_start_1
    iget-wide p1, p0, Lq8/u6;->i0:J

    .line 30
    .line 31
    const-wide/16 v1, 0x1

    .line 32
    .line 33
    or-long/2addr p1, v1

    .line 34
    iput-wide p1, p0, Lq8/u6;->i0:J

    .line 35
    .line 36
    monitor-exit p0

    .line 37
    return v0

    .line 38
    :catchall_1
    move-exception p1

    .line 39
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 40
    throw p1

    .line 41
    :cond_2
    :goto_0
    const/4 p0, 0x0

    .line 42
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
    const/4 v0, 0x2

    .line 5
    if-eq p2, v0, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    iget-object p2, p0, Lq8/s6;->d0:Ljava/lang/Object;

    .line 9
    .line 10
    check-cast p2, Lcom/apple/android/music/common/R0;

    .line 11
    .line 12
    iget-object p0, p0, Lq8/s6;->e0:Ljava/io/Serializable;

    .line 13
    .line 14
    check-cast p0, Lcom/apple/android/music/model/Show;

    .line 15
    .line 16
    if-eqz p2, :cond_2

    .line 17
    .line 18
    if-eqz p0, :cond_2

    .line 19
    .line 20
    invoke-virtual {p0}, Lcom/apple/android/music/model/BaseShow;->getBookmarkEpisodeToPlay()Lcom/apple/android/music/model/CollectionItemView;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    invoke-interface {p2, p1, p0}, Lcom/apple/android/music/common/R0;->f(Landroid/view/View;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 25
    .line 26
    .line 27
    return-void

    .line 28
    :cond_1
    iget-object p2, p0, Lq8/s6;->d0:Ljava/lang/Object;

    .line 29
    .line 30
    check-cast p2, Lcom/apple/android/music/common/R0;

    .line 31
    .line 32
    iget-object p0, p0, Lq8/s6;->e0:Ljava/io/Serializable;

    .line 33
    .line 34
    check-cast p0, Lcom/apple/android/music/model/Show;

    .line 35
    .line 36
    if-eqz p2, :cond_2

    .line 37
    .line 38
    if-eqz p0, :cond_2

    .line 39
    .line 40
    invoke-virtual {p0}, Lcom/apple/android/music/model/BaseShow;->getBookmarkEpisodeToPlay()Lcom/apple/android/music/model/CollectionItemView;

    .line 41
    .line 42
    .line 43
    move-result-object p0

    .line 44
    invoke-interface {p2, p1, p0}, Lcom/apple/android/music/common/R0;->b(Landroid/view/View;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 45
    .line 46
    .line 47
    :cond_2
    :goto_0
    return-void
.end method

.method public final j0(ILjava/lang/Object;)Z
    .locals 4

    .line 1
    const/4 v0, 0x1

    .line 2
    const/16 v1, 0x5c

    .line 3
    .line 4
    if-ne v1, p1, :cond_0

    .line 5
    .line 6
    check-cast p2, Lcom/apple/android/music/model/Show;

    .line 7
    .line 8
    invoke-virtual {p0, v0, p2}, Landroidx/databinding/ViewDataBinding;->n0(ILandroidx/databinding/h;)V

    .line 9
    .line 10
    .line 11
    iput-object p2, p0, Lq8/s6;->e0:Ljava/io/Serializable;

    .line 12
    .line 13
    monitor-enter p0

    .line 14
    :try_start_0
    iget-wide p1, p0, Lq8/u6;->i0:J

    .line 15
    .line 16
    const-wide/16 v2, 0x2

    .line 17
    .line 18
    or-long/2addr p1, v2

    .line 19
    iput-wide p1, p0, Lq8/u6;->i0:J

    .line 20
    .line 21
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 22
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 26
    .line 27
    .line 28
    return v0

    .line 29
    :catchall_0
    move-exception p1

    .line 30
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 31
    throw p1

    .line 32
    :cond_0
    const/16 v1, 0x5f

    .line 33
    .line 34
    if-ne v1, p1, :cond_1

    .line 35
    .line 36
    check-cast p2, Lcom/apple/android/music/common/R0;

    .line 37
    .line 38
    iput-object p2, p0, Lq8/s6;->d0:Ljava/lang/Object;

    .line 39
    .line 40
    monitor-enter p0

    .line 41
    :try_start_2
    iget-wide p1, p0, Lq8/u6;->i0:J

    .line 42
    .line 43
    const-wide/16 v2, 0x4

    .line 44
    .line 45
    or-long/2addr p1, v2

    .line 46
    iput-wide p1, p0, Lq8/u6;->i0:J

    .line 47
    .line 48
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 49
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 50
    .line 51
    .line 52
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 53
    .line 54
    .line 55
    return v0

    .line 56
    :catchall_1
    move-exception p1

    .line 57
    :try_start_3
    monitor-exit p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 58
    throw p1

    .line 59
    :cond_1
    const/4 p0, 0x0

    .line 60
    return p0
.end method

.method public final l()V
    .locals 27

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v2, v1, Lq8/u6;->i0:J

    .line 5
    .line 6
    const-wide/16 v4, 0x0

    .line 7
    .line 8
    iput-wide v4, v1, Lq8/u6;->i0:J

    .line 9
    .line 10
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    iget-object v0, v1, Lq8/s6;->e0:Ljava/io/Serializable;

    .line 12
    .line 13
    check-cast v0, Lcom/apple/android/music/model/Show;

    .line 14
    .line 15
    const-wide/16 v6, 0xb

    .line 16
    .line 17
    and-long v8, v2, v6

    .line 18
    .line 19
    cmp-long v8, v8, v4

    .line 20
    .line 21
    const-wide/16 v9, 0xa

    .line 22
    .line 23
    const/4 v11, 0x1

    .line 24
    const/4 v12, 0x0

    .line 25
    const/4 v13, 0x0

    .line 26
    if-eqz v8, :cond_5

    .line 27
    .line 28
    if-eqz v0, :cond_0

    .line 29
    .line 30
    invoke-virtual {v0}, Lcom/apple/android/music/model/BaseShow;->getBookmarkEpisodeToPlay()Lcom/apple/android/music/model/CollectionItemView;

    .line 31
    .line 32
    .line 33
    move-result-object v14

    .line 34
    goto :goto_0

    .line 35
    :cond_0
    move-object v14, v13

    .line 36
    :goto_0
    invoke-virtual {v1, v12, v14}, Landroidx/databinding/ViewDataBinding;->n0(ILandroidx/databinding/h;)V

    .line 37
    .line 38
    .line 39
    if-nez v14, :cond_1

    .line 40
    .line 41
    move v14, v11

    .line 42
    goto :goto_1

    .line 43
    :cond_1
    move v14, v12

    .line 44
    :goto_1
    if-eqz v8, :cond_3

    .line 45
    .line 46
    if-eqz v14, :cond_2

    .line 47
    .line 48
    const-wide/16 v15, 0x20

    .line 49
    .line 50
    :goto_2
    or-long/2addr v2, v15

    .line 51
    goto :goto_3

    .line 52
    :cond_2
    const-wide/16 v15, 0x10

    .line 53
    .line 54
    goto :goto_2

    .line 55
    :cond_3
    :goto_3
    if-eqz v14, :cond_4

    .line 56
    .line 57
    const/16 v12, 0x8

    .line 58
    .line 59
    :cond_4
    and-long v14, v2, v9

    .line 60
    .line 61
    cmp-long v8, v14, v4

    .line 62
    .line 63
    if-eqz v8, :cond_5

    .line 64
    .line 65
    if-eqz v0, :cond_5

    .line 66
    .line 67
    invoke-virtual {v0}, Lcom/apple/android/music/model/BaseShow;->getTitleEpisodeBookmark()Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object v13

    .line 71
    const-string v8, "subscriptionCover"

    .line 72
    .line 73
    const-string v14, "subscriptionHero"

    .line 74
    .line 75
    filled-new-array {v8, v14}, [Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object v8

    .line 79
    invoke-virtual {v0, v8}, Lcom/apple/android/music/model/BaseContentItem;->getImageUrlWithEditorialType([Ljava/lang/String;)Ljava/lang/String;

    .line 80
    .line 81
    .line 82
    move-result-object v8

    .line 83
    invoke-virtual {v0}, Lcom/apple/android/music/model/BaseContentItem;->getTitle()Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move-result-object v14

    .line 87
    invoke-virtual {v0}, Lcom/apple/android/music/model/Show;->getDescription()Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    move-result-object v15

    .line 91
    move-object/from16 v16, v8

    .line 92
    .line 93
    move-object v8, v13

    .line 94
    move-object v13, v14

    .line 95
    goto :goto_4

    .line 96
    :cond_5
    move-object v8, v13

    .line 97
    move-object v15, v8

    .line 98
    move-object/from16 v16, v15

    .line 99
    .line 100
    :goto_4
    const-wide/16 v17, 0x8

    .line 101
    .line 102
    and-long v17, v2, v17

    .line 103
    .line 104
    cmp-long v14, v17, v4

    .line 105
    .line 106
    if-eqz v14, :cond_6

    .line 107
    .line 108
    iget-object v14, v1, Lq8/s6;->Y:Landroid/view/View;

    .line 109
    .line 110
    check-cast v14, Lcom/apple/android/music/common/views/TintableImageView;

    .line 111
    .line 112
    move-wide/from16 v25, v4

    .line 113
    .line 114
    iget-object v4, v1, Lq8/u6;->h0:LU8/b;

    .line 115
    .line 116
    invoke-virtual {v14, v4}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 117
    .line 118
    .line 119
    iget-object v4, v1, Lq8/s6;->b0:Ljava/lang/Object;

    .line 120
    .line 121
    check-cast v4, Lcom/apple/android/music/common/CustomImageView;

    .line 122
    .line 123
    invoke-virtual {v4, v11}, Lcom/apple/android/music/common/CustomImageView;->setGradientMask(Z)V

    .line 124
    .line 125
    .line 126
    iget-object v4, v1, Lq8/s6;->c0:Ljava/lang/Object;

    .line 127
    .line 128
    check-cast v4, Landroid/widget/ImageView;

    .line 129
    .line 130
    iget-object v5, v1, Lq8/u6;->g0:LU8/b;

    .line 131
    .line 132
    invoke-virtual {v4, v5}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 133
    .line 134
    .line 135
    goto :goto_5

    .line 136
    :cond_6
    move-wide/from16 v25, v4

    .line 137
    .line 138
    :goto_5
    and-long v4, v2, v9

    .line 139
    .line 140
    cmp-long v4, v4, v25

    .line 141
    .line 142
    if-eqz v4, :cond_8

    .line 143
    .line 144
    sget v4, Landroidx/databinding/ViewDataBinding;->L:I

    .line 145
    .line 146
    const/4 v5, 0x4

    .line 147
    if-lt v4, v5, :cond_7

    .line 148
    .line 149
    iget-object v4, v1, Lq8/s6;->Z:Landroid/view/View;

    .line 150
    .line 151
    check-cast v4, Landroid/widget/LinearLayout;

    .line 152
    .line 153
    invoke-virtual {v4, v13}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 154
    .line 155
    .line 156
    :cond_7
    iget-object v4, v1, Lq8/s6;->X:Lcom/apple/android/music/common/views/CustomTextView;

    .line 157
    .line 158
    invoke-static {v4, v8}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 159
    .line 160
    .line 161
    iget-object v4, v1, Lq8/s6;->a0:Landroid/view/View;

    .line 162
    .line 163
    check-cast v4, Lcom/apple/android/music/common/views/ExpandCollapseTextView;

    .line 164
    .line 165
    invoke-static {v4, v15}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 166
    .line 167
    .line 168
    iget-object v4, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 169
    .line 170
    move-object v14, v4

    .line 171
    check-cast v14, Lq8/w0;

    .line 172
    .line 173
    iget-object v4, v1, Lq8/s6;->b0:Ljava/lang/Object;

    .line 174
    .line 175
    move-object v15, v4

    .line 176
    check-cast v15, Lcom/apple/android/music/common/CustomImageView;

    .line 177
    .line 178
    sget-object v18, Lj7/a;->SPECIFIC_RECTANGLE:Lj7/a;

    .line 179
    .line 180
    const/16 v21, 0x0

    .line 181
    .line 182
    const/16 v22, 0x0

    .line 183
    .line 184
    const/16 v17, 0x0

    .line 185
    .line 186
    const/16 v19, 0x0

    .line 187
    .line 188
    const/16 v20, 0x0

    .line 189
    .line 190
    const/16 v23, 0x0

    .line 191
    .line 192
    const/16 v24, 0x0

    .line 193
    .line 194
    invoke-static/range {v14 .. v24}, Lq8/G0;->m(Lq8/w0;Landroid/view/View;Ljava/lang/String;Lcom/apple/android/music/model/CollectionItemView;Lj7/a;Lcom/apple/android/music/i0;[Ljava/lang/String;Ljava/lang/Integer;Lq8/G0$c;FLcom/apple/android/music/model/ArtworkVariantType;)V

    .line 195
    .line 196
    .line 197
    iget-object v4, v1, Lq8/u6;->f0:Lq8/Qc;

    .line 198
    .line 199
    invoke-virtual {v4, v0}, Lq8/Qc;->o0(Lcom/apple/android/music/model/BaseShow;)V

    .line 200
    .line 201
    .line 202
    :cond_8
    and-long/2addr v2, v6

    .line 203
    cmp-long v0, v2, v25

    .line 204
    .line 205
    if-eqz v0, :cond_9

    .line 206
    .line 207
    iget-object v0, v1, Lq8/s6;->c0:Ljava/lang/Object;

    .line 208
    .line 209
    check-cast v0, Landroid/widget/ImageView;

    .line 210
    .line 211
    invoke-virtual {v0, v12}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 212
    .line 213
    .line 214
    :cond_9
    iget-object v0, v1, Lq8/u6;->f0:Lq8/Qc;

    .line 215
    .line 216
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->m()V

    .line 217
    .line 218
    .line 219
    return-void

    .line 220
    :catchall_0
    move-exception v0

    .line 221
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 222
    throw v0
.end method

.method public final v()Z
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-wide v0, p0, Lq8/u6;->i0:J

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
    iget-object p0, p0, Lq8/u6;->f0:Lq8/Qc;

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
    iput-wide v0, p0, Lq8/u6;->i0:J

    .line 5
    .line 6
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 7
    iget-object v0, p0, Lq8/u6;->f0:Lq8/Qc;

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
