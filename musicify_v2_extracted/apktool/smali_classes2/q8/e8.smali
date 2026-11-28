.class public final Lq8/e8;
.super Lq8/d8;
.source "MusicApp"

# interfaces
.implements LU8/b$a;


# static fields
.field public static final n0:Landroid/util/SparseIntArray;


# instance fields
.field public final j0:LU8/b;

.field public final k0:LU8/b;

.field public final l0:LU8/b;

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
    sput-object v0, Lq8/e8;->n0:Landroid/util/SparseIntArray;

    .line 7
    .line 8
    const v1, 0x7f0a0b4a

    .line 9
    .line 10
    .line 11
    const/4 v2, 0x7

    .line 12
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 13
    .line 14
    .line 15
    const v1, 0x7f0a0ac7

    .line 16
    .line 17
    .line 18
    const/16 v2, 0x8

    .line 19
    .line 20
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 21
    .line 22
    .line 23
    return-void
.end method

.method public constructor <init>(Landroidx/databinding/f;Landroid/view/View;)V
    .locals 16

    .line 1
    move-object/from16 v2, p2

    .line 2
    .line 3
    sget-object v0, Lq8/e8;->n0:Landroid/util/SparseIntArray;

    .line 4
    .line 5
    const/16 v1, 0x9

    .line 6
    .line 7
    const/4 v11, 0x0

    .line 8
    move-object/from16 v3, p1

    .line 9
    .line 10
    invoke-static {v3, v2, v1, v11, v0}, Landroidx/databinding/ViewDataBinding;->C(Landroidx/databinding/f;Landroid/view/View;ILandroidx/databinding/ViewDataBinding$f;Landroid/util/SparseIntArray;)[Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object v12

    .line 14
    const/4 v0, 0x5

    .line 15
    aget-object v0, v12, v0

    .line 16
    .line 17
    check-cast v0, Landroid/widget/ImageView;

    .line 18
    .line 19
    const/4 v1, 0x6

    .line 20
    aget-object v1, v12, v1

    .line 21
    .line 22
    move-object v4, v1

    .line 23
    check-cast v4, Landroid/widget/ImageView;

    .line 24
    .line 25
    const/4 v1, 0x4

    .line 26
    aget-object v1, v12, v1

    .line 27
    .line 28
    move-object v5, v1

    .line 29
    check-cast v5, Lcom/apple/android/music/common/views/CustomTextView;

    .line 30
    .line 31
    const/4 v13, 0x3

    .line 32
    aget-object v1, v12, v13

    .line 33
    .line 34
    move-object v6, v1

    .line 35
    check-cast v6, Lcom/apple/android/music/common/views/CustomTextView;

    .line 36
    .line 37
    const/4 v14, 0x1

    .line 38
    aget-object v1, v12, v14

    .line 39
    .line 40
    move-object v7, v1

    .line 41
    check-cast v7, Lcom/google/android/material/card/MaterialCardView;

    .line 42
    .line 43
    const/16 v1, 0x8

    .line 44
    .line 45
    aget-object v1, v12, v1

    .line 46
    .line 47
    move-object v8, v1

    .line 48
    check-cast v8, Landroid/widget/LinearLayout;

    .line 49
    .line 50
    const/4 v15, 0x2

    .line 51
    aget-object v1, v12, v15

    .line 52
    .line 53
    move-object v9, v1

    .line 54
    check-cast v9, Lcom/apple/android/music/player/PlayerTransitionImageView;

    .line 55
    .line 56
    const/4 v1, 0x7

    .line 57
    aget-object v1, v12, v1

    .line 58
    .line 59
    move-object v10, v1

    .line 60
    check-cast v10, Landroid/view/TextureView;

    .line 61
    .line 62
    move-object v1, v3

    .line 63
    move-object v3, v0

    .line 64
    move-object/from16 v0, p0

    .line 65
    .line 66
    invoke-direct/range {v0 .. v10}, Lq8/d8;-><init>(Landroidx/databinding/f;Landroid/view/View;Landroid/widget/ImageView;Landroid/widget/ImageView;Lcom/apple/android/music/common/views/CustomTextView;Lcom/apple/android/music/common/views/CustomTextView;Lcom/google/android/material/card/MaterialCardView;Landroid/widget/LinearLayout;Lcom/apple/android/music/player/PlayerTransitionImageView;Landroid/view/TextureView;)V

    .line 67
    .line 68
    .line 69
    const-wide/16 v3, -0x1

    .line 70
    .line 71
    iput-wide v3, v0, Lq8/e8;->m0:J

    .line 72
    .line 73
    iget-object v1, v0, Lq8/d8;->X:Landroid/widget/ImageView;

    .line 74
    .line 75
    invoke-virtual {v1, v11}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 76
    .line 77
    .line 78
    iget-object v1, v0, Lq8/d8;->Y:Landroid/widget/ImageView;

    .line 79
    .line 80
    invoke-virtual {v1, v11}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 81
    .line 82
    .line 83
    const/4 v1, 0x0

    .line 84
    aget-object v1, v12, v1

    .line 85
    .line 86
    check-cast v1, Landroid/widget/LinearLayout;

    .line 87
    .line 88
    invoke-virtual {v1, v11}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 89
    .line 90
    .line 91
    iget-object v1, v0, Lq8/d8;->Z:Lcom/apple/android/music/common/views/CustomTextView;

    .line 92
    .line 93
    invoke-virtual {v1, v11}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 94
    .line 95
    .line 96
    iget-object v1, v0, Lq8/d8;->a0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 97
    .line 98
    invoke-virtual {v1, v11}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 99
    .line 100
    .line 101
    iget-object v1, v0, Lq8/d8;->b0:Lcom/google/android/material/card/MaterialCardView;

    .line 102
    .line 103
    invoke-virtual {v1, v11}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 104
    .line 105
    .line 106
    iget-object v1, v0, Lq8/d8;->d0:Lcom/apple/android/music/player/PlayerTransitionImageView;

    .line 107
    .line 108
    invoke-virtual {v1, v11}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 109
    .line 110
    .line 111
    const v1, 0x7f0a02dc

    .line 112
    .line 113
    .line 114
    invoke-virtual {v2, v1, v0}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 115
    .line 116
    .line 117
    new-instance v1, LU8/b;

    .line 118
    .line 119
    invoke-direct {v1, v0, v15}, LU8/b;-><init>(LU8/b$a;I)V

    .line 120
    .line 121
    .line 122
    iput-object v1, v0, Lq8/e8;->j0:LU8/b;

    .line 123
    .line 124
    new-instance v1, LU8/b;

    .line 125
    .line 126
    invoke-direct {v1, v0, v13}, LU8/b;-><init>(LU8/b$a;I)V

    .line 127
    .line 128
    .line 129
    iput-object v1, v0, Lq8/e8;->k0:LU8/b;

    .line 130
    .line 131
    new-instance v1, LU8/b;

    .line 132
    .line 133
    invoke-direct {v1, v0, v14}, LU8/b;-><init>(LU8/b$a;I)V

    .line 134
    .line 135
    .line 136
    iput-object v1, v0, Lq8/e8;->l0:LU8/b;

    .line 137
    .line 138
    invoke-virtual {v0}, Lq8/e8;->x()V

    .line 139
    .line 140
    .line 141
    return-void
.end method


# virtual methods
.method public final S(IILjava/lang/Object;)Z
    .locals 3

    .line 1
    const/4 v0, 0x1

    .line 2
    if-eqz p1, :cond_4

    .line 3
    .line 4
    if-eq p1, v0, :cond_0

    .line 5
    .line 6
    goto :goto_0

    .line 7
    :cond_0
    check-cast p3, Lcom/apple/android/music/model/PlaybackItem;

    .line 8
    .line 9
    if-nez p2, :cond_1

    .line 10
    .line 11
    monitor-enter p0

    .line 12
    :try_start_0
    iget-wide p1, p0, Lq8/e8;->m0:J

    .line 13
    .line 14
    const-wide/16 v1, 0x2

    .line 15
    .line 16
    or-long/2addr p1, v1

    .line 17
    iput-wide p1, p0, Lq8/e8;->m0:J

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
    const/16 p1, 0x1b9

    .line 25
    .line 26
    if-ne p2, p1, :cond_2

    .line 27
    .line 28
    monitor-enter p0

    .line 29
    :try_start_1
    iget-wide p1, p0, Lq8/e8;->m0:J

    .line 30
    .line 31
    const-wide/16 v1, 0x10

    .line 32
    .line 33
    or-long/2addr p1, v1

    .line 34
    iput-wide p1, p0, Lq8/e8;->m0:J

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
    const/16 p1, 0x89

    .line 42
    .line 43
    if-ne p2, p1, :cond_3

    .line 44
    .line 45
    monitor-enter p0

    .line 46
    :try_start_2
    iget-wide p1, p0, Lq8/e8;->m0:J

    .line 47
    .line 48
    const-wide/16 v1, 0x20

    .line 49
    .line 50
    or-long/2addr p1, v1

    .line 51
    iput-wide p1, p0, Lq8/e8;->m0:J

    .line 52
    .line 53
    monitor-exit p0

    .line 54
    return v0

    .line 55
    :catchall_2
    move-exception p1

    .line 56
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 57
    throw p1

    .line 58
    :cond_3
    const/16 p1, 0x10f

    .line 59
    .line 60
    if-ne p2, p1, :cond_5

    .line 61
    .line 62
    monitor-enter p0

    .line 63
    :try_start_3
    iget-wide p1, p0, Lq8/e8;->m0:J

    .line 64
    .line 65
    const-wide/16 v1, 0x40

    .line 66
    .line 67
    or-long/2addr p1, v1

    .line 68
    iput-wide p1, p0, Lq8/e8;->m0:J

    .line 69
    .line 70
    monitor-exit p0

    .line 71
    return v0

    .line 72
    :catchall_3
    move-exception p1

    .line 73
    monitor-exit p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_3

    .line 74
    throw p1

    .line 75
    :cond_4
    check-cast p3, Lcom/apple/android/music/model/CollectionItemView;

    .line 76
    .line 77
    if-nez p2, :cond_5

    .line 78
    .line 79
    monitor-enter p0

    .line 80
    :try_start_4
    iget-wide p1, p0, Lq8/e8;->m0:J

    .line 81
    .line 82
    const-wide/16 v1, 0x1

    .line 83
    .line 84
    or-long/2addr p1, v1

    .line 85
    iput-wide p1, p0, Lq8/e8;->m0:J

    .line 86
    .line 87
    monitor-exit p0

    .line 88
    return v0

    .line 89
    :catchall_4
    move-exception p1

    .line 90
    monitor-exit p0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_4

    .line 91
    throw p1

    .line 92
    :cond_5
    :goto_0
    const/4 p0, 0x0

    .line 93
    return p0
.end method

.method public final a(Landroid/view/View;I)V
    .locals 6

    .line 1
    const/4 v0, 0x1

    .line 2
    iget-object v1, p0, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 3
    .line 4
    if-eq p2, v0, :cond_2

    .line 5
    .line 6
    const/4 p1, 0x2

    .line 7
    if-eq p2, p1, :cond_1

    .line 8
    .line 9
    const/4 p1, 0x3

    .line 10
    if-eq p2, p1, :cond_0

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    iget-object p1, p0, Lq8/d8;->f0:Lcom/apple/android/music/player/e1;

    .line 14
    .line 15
    iget-object p2, p0, Lq8/d8;->h0:Lcom/apple/android/music/model/CollectionItemView;

    .line 16
    .line 17
    iget-object p0, p0, Lq8/d8;->g0:Lcom/apple/android/music/model/PlaybackItem;

    .line 18
    .line 19
    if-eqz p1, :cond_3

    .line 20
    .line 21
    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-virtual {p1, v0, p0, p2}, Lcom/apple/android/music/player/e1;->B0(Landroid/content/Context;Lcom/apple/android/music/model/CollectionItemView;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 26
    .line 27
    .line 28
    return-void

    .line 29
    :cond_1
    iget-object p1, p0, Lq8/d8;->f0:Lcom/apple/android/music/player/e1;

    .line 30
    .line 31
    iget-object p0, p0, Lq8/d8;->g0:Lcom/apple/android/music/model/PlaybackItem;

    .line 32
    .line 33
    if-eqz p1, :cond_3

    .line 34
    .line 35
    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 36
    .line 37
    .line 38
    move-result-object p2

    .line 39
    invoke-virtual {p1, p2, p0}, Lcom/apple/android/music/player/e1;->A0(Landroid/content/Context;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 40
    .line 41
    .line 42
    return-void

    .line 43
    :cond_2
    iget-object v0, p0, Lq8/d8;->f0:Lcom/apple/android/music/player/e1;

    .line 44
    .line 45
    iget-object v2, p0, Lq8/d8;->h0:Lcom/apple/android/music/model/CollectionItemView;

    .line 46
    .line 47
    move-object p2, v1

    .line 48
    iget-object v1, p0, Lq8/d8;->g0:Lcom/apple/android/music/model/PlaybackItem;

    .line 49
    .line 50
    iget-object v3, p0, Lq8/d8;->i0:Ljava/lang/String;

    .line 51
    .line 52
    if-eqz v0, :cond_3

    .line 53
    .line 54
    invoke-virtual {p2}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 55
    .line 56
    .line 57
    move-result-object v4

    .line 58
    move-object v5, p1

    .line 59
    invoke-virtual/range {v0 .. v5}, Lcom/apple/android/music/player/e1;->G0(Lcom/apple/android/music/model/PlaybackItem;Lcom/apple/android/music/model/CollectionItemView;Ljava/lang/String;Landroid/content/Context;Landroid/view/View;)V

    .line 60
    .line 61
    .line 62
    :cond_3
    :goto_0
    return-void
.end method

.method public final j0(ILjava/lang/Object;)Z
    .locals 2

    .line 1
    const/16 v0, 0x5b

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-ne v0, p1, :cond_0

    .line 5
    .line 6
    check-cast p2, Lcom/apple/android/music/model/CollectionItemView;

    .line 7
    .line 8
    invoke-virtual {p0, p2}, Lq8/e8;->o0(Lcom/apple/android/music/model/CollectionItemView;)V

    .line 9
    .line 10
    .line 11
    return v1

    .line 12
    :cond_0
    const/16 v0, 0x5c

    .line 13
    .line 14
    if-ne v0, p1, :cond_1

    .line 15
    .line 16
    check-cast p2, Lcom/apple/android/music/model/PlaybackItem;

    .line 17
    .line 18
    invoke-virtual {p0, p2}, Lq8/e8;->p0(Lcom/apple/android/music/model/PlaybackItem;)V

    .line 19
    .line 20
    .line 21
    return v1

    .line 22
    :cond_1
    const/16 v0, 0x5f

    .line 23
    .line 24
    if-ne v0, p1, :cond_2

    .line 25
    .line 26
    check-cast p2, Lcom/apple/android/music/player/e1;

    .line 27
    .line 28
    invoke-virtual {p0, p2}, Lq8/e8;->q0(Lcom/apple/android/music/player/e1;)V

    .line 29
    .line 30
    .line 31
    return v1

    .line 32
    :cond_2
    const/16 v0, 0x15

    .line 33
    .line 34
    if-ne v0, p1, :cond_3

    .line 35
    .line 36
    check-cast p2, Ljava/lang/String;

    .line 37
    .line 38
    invoke-virtual {p0, p2}, Lq8/e8;->setArtistId(Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    return v1

    .line 42
    :cond_3
    const/4 p0, 0x0

    .line 43
    return p0
.end method

.method public final l()V
    .locals 28

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v2, v1, Lq8/e8;->m0:J

    .line 5
    .line 6
    const-wide/16 v4, 0x0

    .line 7
    .line 8
    iput-wide v4, v1, Lq8/e8;->m0:J

    .line 9
    .line 10
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    iget-object v0, v1, Lq8/d8;->g0:Lcom/apple/android/music/model/PlaybackItem;

    .line 12
    .line 13
    iget-object v6, v1, Lq8/d8;->f0:Lcom/apple/android/music/player/e1;

    .line 14
    .line 15
    const-wide/16 v7, 0xf6

    .line 16
    .line 17
    and-long/2addr v7, v2

    .line 18
    cmp-long v7, v7, v4

    .line 19
    .line 20
    const-wide/16 v8, 0xc2

    .line 21
    .line 22
    const-wide/16 v10, 0xb2

    .line 23
    .line 24
    const-wide/16 v12, 0x82

    .line 25
    .line 26
    const/4 v14, 0x0

    .line 27
    const/4 v15, 0x0

    .line 28
    const/16 v16, 0x0

    .line 29
    .line 30
    if-eqz v7, :cond_10

    .line 31
    .line 32
    and-long v17, v2, v10

    .line 33
    .line 34
    cmp-long v7, v17, v4

    .line 35
    .line 36
    if-eqz v7, :cond_0

    .line 37
    .line 38
    if-eqz v0, :cond_0

    .line 39
    .line 40
    invoke-interface {v0}, Lcom/apple/android/music/model/CollectionItemView;->isExplicit()Z

    .line 41
    .line 42
    .line 43
    move-result v7

    .line 44
    invoke-interface {v0}, Lcom/apple/android/music/model/CollectionItemView;->getTitle()Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v17

    .line 48
    goto :goto_0

    .line 49
    :cond_0
    move-object/from16 v17, v14

    .line 50
    .line 51
    move v7, v15

    .line 52
    :goto_0
    and-long v18, v2, v8

    .line 53
    .line 54
    cmp-long v18, v18, v4

    .line 55
    .line 56
    const/16 v19, 0x1

    .line 57
    .line 58
    if-eqz v18, :cond_6

    .line 59
    .line 60
    if-eqz v0, :cond_1

    .line 61
    .line 62
    invoke-interface {v0}, Lcom/apple/android/music/model/CollectionItemView;->getLikeState()I

    .line 63
    .line 64
    .line 65
    move-result v20

    .line 66
    move-wide/from16 v26, v4

    .line 67
    .line 68
    move/from16 v4, v20

    .line 69
    .line 70
    move-wide/from16 v20, v26

    .line 71
    .line 72
    goto :goto_1

    .line 73
    :cond_1
    move-wide/from16 v20, v4

    .line 74
    .line 75
    move v4, v15

    .line 76
    :goto_1
    const/4 v5, 0x2

    .line 77
    if-ne v4, v5, :cond_2

    .line 78
    .line 79
    move/from16 v4, v19

    .line 80
    .line 81
    goto :goto_2

    .line 82
    :cond_2
    move v4, v15

    .line 83
    :goto_2
    if-eqz v18, :cond_4

    .line 84
    .line 85
    if-eqz v4, :cond_3

    .line 86
    .line 87
    const-wide/32 v22, 0x8000

    .line 88
    .line 89
    .line 90
    :goto_3
    or-long v2, v2, v22

    .line 91
    .line 92
    goto :goto_4

    .line 93
    :cond_3
    const-wide/16 v22, 0x4000

    .line 94
    .line 95
    goto :goto_3

    .line 96
    :cond_4
    :goto_4
    if-eqz v4, :cond_5

    .line 97
    .line 98
    iget-object v4, v1, Lq8/d8;->X:Landroid/widget/ImageView;

    .line 99
    .line 100
    invoke-virtual {v4}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 101
    .line 102
    .line 103
    move-result-object v4

    .line 104
    const v5, 0x7f0805f8

    .line 105
    .line 106
    .line 107
    :goto_5
    invoke-static {v4, v5}, LBj/a;->f(Landroid/content/Context;I)Landroid/graphics/drawable/Drawable;

    .line 108
    .line 109
    .line 110
    move-result-object v4

    .line 111
    goto :goto_6

    .line 112
    :cond_5
    iget-object v4, v1, Lq8/d8;->X:Landroid/widget/ImageView;

    .line 113
    .line 114
    invoke-virtual {v4}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 115
    .line 116
    .line 117
    move-result-object v4

    .line 118
    const v5, 0x7f0805f7

    .line 119
    .line 120
    .line 121
    goto :goto_5

    .line 122
    :cond_6
    move-wide/from16 v20, v4

    .line 123
    .line 124
    move-object v4, v14

    .line 125
    :goto_6
    and-long v22, v2, v12

    .line 126
    .line 127
    cmp-long v5, v22, v20

    .line 128
    .line 129
    if-eqz v5, :cond_f

    .line 130
    .line 131
    if-eqz v0, :cond_7

    .line 132
    .line 133
    invoke-interface {v0}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 134
    .line 135
    .line 136
    move-result v16

    .line 137
    invoke-interface {v0}, Lcom/apple/android/music/model/CollectionItemView;->getArtworkBGColor()Ljava/lang/String;

    .line 138
    .line 139
    .line 140
    move-result-object v18

    .line 141
    goto :goto_7

    .line 142
    :cond_7
    move-object/from16 v18, v14

    .line 143
    .line 144
    move/from16 v16, v15

    .line 145
    .line 146
    :goto_7
    invoke-static/range {v16 .. v16}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 147
    .line 148
    .line 149
    move-result-object v16

    .line 150
    invoke-static/range {v16 .. v16}, Lcom/apple/android/music/collection/mediaapi/controller/b$c;->a(Ljava/lang/Integer;)Z

    .line 151
    .line 152
    .line 153
    move-result v16

    .line 154
    move-wide/from16 v22, v8

    .line 155
    .line 156
    invoke-static/range {v18 .. v18}, Lcom/apple/android/music/utils/F;->o(Ljava/lang/String;)I

    .line 157
    .line 158
    .line 159
    move-result v8

    .line 160
    if-eqz v5, :cond_9

    .line 161
    .line 162
    if-eqz v16, :cond_8

    .line 163
    .line 164
    const-wide/32 v24, 0x20200

    .line 165
    .line 166
    .line 167
    :goto_8
    or-long v2, v2, v24

    .line 168
    .line 169
    goto :goto_9

    .line 170
    :cond_8
    const-wide/32 v24, 0x10100

    .line 171
    .line 172
    .line 173
    goto :goto_8

    .line 174
    :cond_9
    :goto_9
    if-eqz v16, :cond_a

    .line 175
    .line 176
    move v5, v15

    .line 177
    goto :goto_a

    .line 178
    :cond_a
    const/16 v5, 0x8

    .line 179
    .line 180
    :goto_a
    if-eqz v16, :cond_b

    .line 181
    .line 182
    iget-object v9, v1, Lq8/d8;->Y:Landroid/widget/ImageView;

    .line 183
    .line 184
    invoke-virtual {v9}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 185
    .line 186
    .line 187
    move-result-object v9

    .line 188
    move-wide/from16 v24, v10

    .line 189
    .line 190
    const v10, 0x7f070616

    .line 191
    .line 192
    .line 193
    :goto_b
    invoke-virtual {v9, v10}, Landroid/content/res/Resources;->getDimension(I)F

    .line 194
    .line 195
    .line 196
    move-result v9

    .line 197
    move/from16 v16, v9

    .line 198
    .line 199
    goto :goto_c

    .line 200
    :cond_b
    move-wide/from16 v24, v10

    .line 201
    .line 202
    iget-object v9, v1, Lq8/d8;->Y:Landroid/widget/ImageView;

    .line 203
    .line 204
    invoke-virtual {v9}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 205
    .line 206
    .line 207
    move-result-object v9

    .line 208
    const v10, 0x7f0700e6

    .line 209
    .line 210
    .line 211
    goto :goto_b

    .line 212
    :goto_c
    const/4 v9, -0x1

    .line 213
    if-eq v8, v9, :cond_c

    .line 214
    .line 215
    goto :goto_d

    .line 216
    :cond_c
    move/from16 v19, v15

    .line 217
    .line 218
    :goto_d
    and-long v9, v2, v12

    .line 219
    .line 220
    cmp-long v9, v9, v20

    .line 221
    .line 222
    if-eqz v9, :cond_d

    .line 223
    .line 224
    if-eqz v19, :cond_e

    .line 225
    .line 226
    const-wide/16 v9, 0x2800

    .line 227
    .line 228
    :goto_e
    or-long/2addr v2, v9

    .line 229
    :cond_d
    :goto_f
    move/from16 v9, v16

    .line 230
    .line 231
    move-object/from16 v10, v17

    .line 232
    .line 233
    goto :goto_10

    .line 234
    :cond_e
    const-wide/16 v9, 0x1400

    .line 235
    .line 236
    goto :goto_e

    .line 237
    :cond_f
    move-wide/from16 v22, v8

    .line 238
    .line 239
    move-wide/from16 v24, v10

    .line 240
    .line 241
    move v5, v15

    .line 242
    move v8, v5

    .line 243
    move/from16 v19, v8

    .line 244
    .line 245
    goto :goto_f

    .line 246
    :cond_10
    move-wide/from16 v20, v4

    .line 247
    .line 248
    move-wide/from16 v22, v8

    .line 249
    .line 250
    move-wide/from16 v24, v10

    .line 251
    .line 252
    move-object v4, v14

    .line 253
    move-object v10, v4

    .line 254
    move v5, v15

    .line 255
    move v7, v5

    .line 256
    move v8, v7

    .line 257
    move/from16 v19, v8

    .line 258
    .line 259
    move/from16 v9, v16

    .line 260
    .line 261
    :goto_10
    const-wide/16 v16, 0x86

    .line 262
    .line 263
    and-long v16, v2, v16

    .line 264
    .line 265
    cmp-long v11, v16, v20

    .line 266
    .line 267
    if-eqz v11, :cond_11

    .line 268
    .line 269
    if-eqz v6, :cond_11

    .line 270
    .line 271
    invoke-static {v0}, Lcom/apple/android/music/player/e1;->y0(Lcom/apple/android/music/model/PlaybackItem;)Ljava/lang/String;

    .line 272
    .line 273
    .line 274
    move-result-object v14

    .line 275
    :cond_11
    and-long/2addr v12, v2

    .line 276
    cmp-long v0, v12, v20

    .line 277
    .line 278
    if-eqz v0, :cond_14

    .line 279
    .line 280
    const v6, 0x7f06002e

    .line 281
    .line 282
    .line 283
    if-eqz v19, :cond_12

    .line 284
    .line 285
    move v12, v8

    .line 286
    goto :goto_11

    .line 287
    :cond_12
    iget-object v12, v1, Lq8/d8;->b0:Lcom/google/android/material/card/MaterialCardView;

    .line 288
    .line 289
    invoke-static {v12, v6}, Landroidx/databinding/ViewDataBinding;->p(Landroid/view/View;I)I

    .line 290
    .line 291
    .line 292
    move-result v12

    .line 293
    :goto_11
    if-eqz v19, :cond_13

    .line 294
    .line 295
    goto :goto_12

    .line 296
    :cond_13
    iget-object v8, v1, Lq8/d8;->d0:Lcom/apple/android/music/player/PlayerTransitionImageView;

    .line 297
    .line 298
    invoke-static {v8, v6}, Landroidx/databinding/ViewDataBinding;->p(Landroid/view/View;I)I

    .line 299
    .line 300
    .line 301
    move-result v8

    .line 302
    goto :goto_12

    .line 303
    :cond_14
    move v8, v15

    .line 304
    move v12, v8

    .line 305
    :goto_12
    const-wide/16 v16, 0x80

    .line 306
    .line 307
    and-long v16, v2, v16

    .line 308
    .line 309
    cmp-long v6, v16, v20

    .line 310
    .line 311
    if-eqz v6, :cond_15

    .line 312
    .line 313
    iget-object v6, v1, Lq8/d8;->X:Landroid/widget/ImageView;

    .line 314
    .line 315
    iget-object v13, v1, Lq8/e8;->j0:LU8/b;

    .line 316
    .line 317
    invoke-virtual {v6, v13}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 318
    .line 319
    .line 320
    iget-object v6, v1, Lq8/d8;->Y:Landroid/widget/ImageView;

    .line 321
    .line 322
    iget-object v13, v1, Lq8/e8;->k0:LU8/b;

    .line 323
    .line 324
    invoke-virtual {v6, v13}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 325
    .line 326
    .line 327
    iget-object v6, v1, Lq8/d8;->Z:Lcom/apple/android/music/common/views/CustomTextView;

    .line 328
    .line 329
    iget-object v13, v1, Lq8/e8;->l0:LU8/b;

    .line 330
    .line 331
    invoke-virtual {v6, v13}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 332
    .line 333
    .line 334
    iget-object v6, v1, Lq8/d8;->d0:Lcom/apple/android/music/player/PlayerTransitionImageView;

    .line 335
    .line 336
    invoke-virtual {v6, v15}, Lcom/apple/android/music/common/CustomImageView;->setDefaultBackgroundVisible(Z)V

    .line 337
    .line 338
    .line 339
    :cond_15
    if-eqz v0, :cond_16

    .line 340
    .line 341
    iget-object v0, v1, Lq8/d8;->X:Landroid/widget/ImageView;

    .line 342
    .line 343
    invoke-virtual {v0, v5}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 344
    .line 345
    .line 346
    iget-object v0, v1, Lq8/d8;->Y:Landroid/widget/ImageView;

    .line 347
    .line 348
    invoke-static {v0, v9}, LI2/f;->e(Landroid/view/View;F)V

    .line 349
    .line 350
    .line 351
    iget-object v0, v1, Lq8/d8;->b0:Lcom/google/android/material/card/MaterialCardView;

    .line 352
    .line 353
    invoke-virtual {v0, v12}, Lcom/google/android/material/card/MaterialCardView;->setCardBackgroundColor(I)V

    .line 354
    .line 355
    .line 356
    iget-object v0, v1, Lq8/d8;->d0:Lcom/apple/android/music/player/PlayerTransitionImageView;

    .line 357
    .line 358
    new-instance v5, Landroid/graphics/drawable/ColorDrawable;

    .line 359
    .line 360
    invoke-direct {v5, v8}, Landroid/graphics/drawable/ColorDrawable;-><init>(I)V

    .line 361
    .line 362
    .line 363
    invoke-virtual {v0, v5}, Landroid/view/View;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 364
    .line 365
    .line 366
    :cond_16
    and-long v5, v2, v22

    .line 367
    .line 368
    cmp-long v0, v5, v20

    .line 369
    .line 370
    if-eqz v0, :cond_17

    .line 371
    .line 372
    iget-object v0, v1, Lq8/d8;->X:Landroid/widget/ImageView;

    .line 373
    .line 374
    invoke-virtual {v0, v4}, Landroid/widget/ImageView;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 375
    .line 376
    .line 377
    :cond_17
    if-eqz v11, :cond_18

    .line 378
    .line 379
    iget-object v0, v1, Lq8/d8;->Z:Lcom/apple/android/music/common/views/CustomTextView;

    .line 380
    .line 381
    invoke-static {v0, v14}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 382
    .line 383
    .line 384
    :cond_18
    const-wide/16 v4, 0x92

    .line 385
    .line 386
    and-long/2addr v4, v2

    .line 387
    cmp-long v0, v4, v20

    .line 388
    .line 389
    if-eqz v0, :cond_19

    .line 390
    .line 391
    iget-object v0, v1, Lq8/d8;->a0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 392
    .line 393
    invoke-static {v0, v10}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 394
    .line 395
    .line 396
    :cond_19
    and-long v2, v2, v24

    .line 397
    .line 398
    cmp-long v0, v2, v20

    .line 399
    .line 400
    if-eqz v0, :cond_1a

    .line 401
    .line 402
    iget-object v0, v1, Lq8/d8;->a0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 403
    .line 404
    invoke-static {v0, v7, v10}, Lq8/T1;->b(Lcom/apple/android/music/common/views/CustomTextView;ZLjava/lang/CharSequence;)V

    .line 405
    .line 406
    .line 407
    :cond_1a
    return-void

    .line 408
    :catchall_0
    move-exception v0

    .line 409
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 410
    throw v0
.end method

.method public final o0(Lcom/apple/android/music/model/CollectionItemView;)V
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, v0, p1}, Landroidx/databinding/ViewDataBinding;->n0(ILandroidx/databinding/h;)V

    .line 3
    .line 4
    .line 5
    iput-object p1, p0, Lq8/d8;->h0:Lcom/apple/android/music/model/CollectionItemView;

    .line 6
    .line 7
    monitor-enter p0

    .line 8
    :try_start_0
    iget-wide v0, p0, Lq8/e8;->m0:J

    .line 9
    .line 10
    const-wide/16 v2, 0x1

    .line 11
    .line 12
    or-long/2addr v0, v2

    .line 13
    iput-wide v0, p0, Lq8/e8;->m0:J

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
    const/4 v0, 0x1

    .line 2
    invoke-virtual {p0, v0, p1}, Landroidx/databinding/ViewDataBinding;->n0(ILandroidx/databinding/h;)V

    .line 3
    .line 4
    .line 5
    iput-object p1, p0, Lq8/d8;->g0:Lcom/apple/android/music/model/PlaybackItem;

    .line 6
    .line 7
    monitor-enter p0

    .line 8
    :try_start_0
    iget-wide v0, p0, Lq8/e8;->m0:J

    .line 9
    .line 10
    const-wide/16 v2, 0x2

    .line 11
    .line 12
    or-long/2addr v0, v2

    .line 13
    iput-wide v0, p0, Lq8/e8;->m0:J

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
    iput-object p1, p0, Lq8/d8;->f0:Lcom/apple/android/music/player/e1;

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/e8;->m0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x4

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/e8;->m0:J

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

.method public final setArtistId(Ljava/lang/String;)V
    .locals 4

    .line 1
    iput-object p1, p0, Lq8/d8;->i0:Ljava/lang/String;

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/e8;->m0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x8

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/e8;->m0:J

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
    iget-wide v0, p0, Lq8/e8;->m0:J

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
    const-wide/16 v0, 0x80

    .line 3
    .line 4
    :try_start_0
    iput-wide v0, p0, Lq8/e8;->m0:J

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
