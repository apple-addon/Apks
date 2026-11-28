.class public final Lq8/Ad;
.super Lq8/zd;
.source "MusicApp"


# static fields
.field public static final p0:Landroid/util/SparseIntArray;


# instance fields
.field public final l0:Lcom/apple/android/music/common/views/ContentArtDancingBarView;

.field public final m0:Lcom/apple/android/music/common/CustomImageView;

.field public final n0:Lcom/apple/android/music/social/views/SocialBadgeView;

.field public o0:J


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
    sput-object v0, Lq8/Ad;->p0:Landroid/util/SparseIntArray;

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
    const v1, 0x7f0a0686

    .line 16
    .line 17
    .line 18
    const/16 v2, 0xb

    .line 19
    .line 20
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 21
    .line 22
    .line 23
    const v1, 0x7f0a0ac5

    .line 24
    .line 25
    .line 26
    const/16 v2, 0xc

    .line 27
    .line 28
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 29
    .line 30
    .line 31
    return-void
.end method

.method public constructor <init>(Landroidx/databinding/f;Landroid/view/View;)V
    .locals 13

    .line 1
    sget-object v0, Lq8/Ad;->p0:Landroid/util/SparseIntArray;

    .line 2
    .line 3
    const/16 v1, 0xd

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
    const/16 v1, 0xa

    .line 11
    .line 12
    aget-object v1, v0, v1

    .line 13
    .line 14
    move-object v6, v1

    .line 15
    check-cast v6, Lcom/apple/android/music/common/views/CustomTextView;

    .line 16
    .line 17
    const/16 v1, 0x8

    .line 18
    .line 19
    aget-object v1, v0, v1

    .line 20
    .line 21
    move-object v7, v1

    .line 22
    check-cast v7, Lcom/apple/android/music/common/views/CustomTextView;

    .line 23
    .line 24
    const/4 v1, 0x4

    .line 25
    aget-object v1, v0, v1

    .line 26
    .line 27
    move-object v8, v1

    .line 28
    check-cast v8, Landroid/widget/FrameLayout;

    .line 29
    .line 30
    const/4 v1, 0x2

    .line 31
    aget-object v1, v0, v1

    .line 32
    .line 33
    move-object v9, v1

    .line 34
    check-cast v9, Lcom/apple/android/music/common/CustomImageView;

    .line 35
    .line 36
    const/16 v1, 0xb

    .line 37
    .line 38
    aget-object v1, v0, v1

    .line 39
    .line 40
    check-cast v1, Landroid/widget/FrameLayout;

    .line 41
    .line 42
    new-instance v10, Landroidx/databinding/p;

    .line 43
    .line 44
    const/4 v1, 0x1

    .line 45
    aget-object v1, v0, v1

    .line 46
    .line 47
    check-cast v1, Landroid/view/ViewStub;

    .line 48
    .line 49
    invoke-direct {v10, v1}, Landroidx/databinding/p;-><init>(Landroid/view/ViewStub;)V

    .line 50
    .line 51
    .line 52
    const/4 v1, 0x6

    .line 53
    aget-object v1, v0, v1

    .line 54
    .line 55
    move-object v11, v1

    .line 56
    check-cast v11, Lcom/apple/android/music/common/views/ContentArtDancingBarView;

    .line 57
    .line 58
    const/16 v1, 0xc

    .line 59
    .line 60
    aget-object v1, v0, v1

    .line 61
    .line 62
    check-cast v1, Landroid/widget/LinearLayout;

    .line 63
    .line 64
    const/16 v1, 0x9

    .line 65
    .line 66
    aget-object v1, v0, v1

    .line 67
    .line 68
    move-object v12, v1

    .line 69
    check-cast v12, Lcom/apple/android/music/common/views/CustomTextView;

    .line 70
    .line 71
    move-object v3, p0

    .line 72
    move-object v4, p1

    .line 73
    move-object v5, p2

    .line 74
    invoke-direct/range {v3 .. v12}, Lq8/zd;-><init>(Landroidx/databinding/f;Landroid/view/View;Lcom/apple/android/music/common/views/CustomTextView;Lcom/apple/android/music/common/views/CustomTextView;Landroid/widget/FrameLayout;Lcom/apple/android/music/common/CustomImageView;Landroidx/databinding/p;Lcom/apple/android/music/common/views/ContentArtDancingBarView;Lcom/apple/android/music/common/views/CustomTextView;)V

    .line 75
    .line 76
    .line 77
    const-wide/16 p0, -0x1

    .line 78
    .line 79
    iput-wide p0, v3, Lq8/Ad;->o0:J

    .line 80
    .line 81
    const-class p0, Lq8/w0;

    .line 82
    .line 83
    invoke-virtual {v3, p0}, Landroidx/databinding/ViewDataBinding;->k(Ljava/lang/Class;)V

    .line 84
    .line 85
    .line 86
    iget-object p0, v3, Lq8/zd;->X:Lcom/apple/android/music/common/views/CustomTextView;

    .line 87
    .line 88
    invoke-virtual {p0, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 89
    .line 90
    .line 91
    iget-object p0, v3, Lq8/zd;->Y:Lcom/apple/android/music/common/views/CustomTextView;

    .line 92
    .line 93
    invoke-virtual {p0, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 94
    .line 95
    .line 96
    iget-object p0, v3, Lq8/zd;->Z:Landroid/widget/FrameLayout;

    .line 97
    .line 98
    invoke-virtual {p0, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 99
    .line 100
    .line 101
    iget-object p0, v3, Lq8/zd;->a0:Lcom/apple/android/music/common/CustomImageView;

    .line 102
    .line 103
    invoke-virtual {p0, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 104
    .line 105
    .line 106
    iget-object p0, v3, Lq8/zd;->b0:Landroidx/databinding/p;

    .line 107
    .line 108
    iput-object v3, p0, Landroidx/databinding/p;->e:Landroidx/databinding/ViewDataBinding;

    .line 109
    .line 110
    iget-object p0, v3, Lq8/zd;->c0:Lcom/apple/android/music/common/views/ContentArtDancingBarView;

    .line 111
    .line 112
    invoke-virtual {p0, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 113
    .line 114
    .line 115
    const/4 p0, 0x0

    .line 116
    aget-object p0, v0, p0

    .line 117
    .line 118
    check-cast p0, Landroid/widget/RelativeLayout;

    .line 119
    .line 120
    invoke-virtual {p0, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 121
    .line 122
    .line 123
    const/4 p0, 0x3

    .line 124
    aget-object p0, v0, p0

    .line 125
    .line 126
    check-cast p0, Lcom/apple/android/music/common/views/ContentArtDancingBarView;

    .line 127
    .line 128
    iput-object p0, v3, Lq8/Ad;->l0:Lcom/apple/android/music/common/views/ContentArtDancingBarView;

    .line 129
    .line 130
    invoke-virtual {p0, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 131
    .line 132
    .line 133
    const/4 p0, 0x5

    .line 134
    aget-object p0, v0, p0

    .line 135
    .line 136
    check-cast p0, Lcom/apple/android/music/common/CustomImageView;

    .line 137
    .line 138
    iput-object p0, v3, Lq8/Ad;->m0:Lcom/apple/android/music/common/CustomImageView;

    .line 139
    .line 140
    invoke-virtual {p0, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 141
    .line 142
    .line 143
    const/4 p0, 0x7

    .line 144
    aget-object p0, v0, p0

    .line 145
    .line 146
    check-cast p0, Lcom/apple/android/music/social/views/SocialBadgeView;

    .line 147
    .line 148
    iput-object p0, v3, Lq8/Ad;->n0:Lcom/apple/android/music/social/views/SocialBadgeView;

    .line 149
    .line 150
    invoke-virtual {p0, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 151
    .line 152
    .line 153
    iget-object p0, v3, Lq8/zd;->d0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 154
    .line 155
    invoke-virtual {p0, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 156
    .line 157
    .line 158
    const p0, 0x7f0a02dc

    .line 159
    .line 160
    .line 161
    invoke-virtual {v5, p0, v3}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 162
    .line 163
    .line 164
    invoke-virtual {v3}, Lq8/Ad;->x()V

    .line 165
    .line 166
    .line 167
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
    iget-wide p2, p0, Lq8/Ad;->o0:J

    .line 11
    .line 12
    const-wide/16 v0, 0x1

    .line 13
    .line 14
    or-long/2addr p2, v0

    .line 15
    iput-wide p2, p0, Lq8/Ad;->o0:J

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
    iget-wide p2, p0, Lq8/Ad;->o0:J

    .line 28
    .line 29
    const-wide/16 v0, 0x100

    .line 30
    .line 31
    or-long/2addr p2, v0

    .line 32
    iput-wide p2, p0, Lq8/Ad;->o0:J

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
    iget-wide p2, p0, Lq8/Ad;->o0:J

    .line 45
    .line 46
    const-wide/16 v0, 0x200

    .line 47
    .line 48
    or-long/2addr p2, v0

    .line 49
    iput-wide p2, p0, Lq8/Ad;->o0:J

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
    iget-wide p2, p0, Lq8/Ad;->o0:J

    .line 62
    .line 63
    const-wide/16 v0, 0x400

    .line 64
    .line 65
    or-long/2addr p2, v0

    .line 66
    iput-wide p2, p0, Lq8/Ad;->o0:J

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
    iget-wide p2, p0, Lq8/Ad;->o0:J

    .line 79
    .line 80
    const-wide/16 v0, 0x800

    .line 81
    .line 82
    or-long/2addr p2, v0

    .line 83
    iput-wide p2, p0, Lq8/Ad;->o0:J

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
    :goto_0
    const/4 p0, 0x0

    .line 91
    return p0
.end method

.method public final j0(ILjava/lang/Object;)Z
    .locals 2

    .line 1
    const/16 v0, 0x2d

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-ne v0, p1, :cond_0

    .line 5
    .line 6
    check-cast p2, Lq8/w0;

    .line 7
    .line 8
    iput-object p2, p0, Lq8/zd;->k0:Lq8/w0;

    .line 9
    .line 10
    return v1

    .line 11
    :cond_0
    const/16 v0, 0x5c

    .line 12
    .line 13
    if-ne v0, p1, :cond_1

    .line 14
    .line 15
    check-cast p2, Lcom/apple/android/music/model/CollectionItemView;

    .line 16
    .line 17
    invoke-virtual {p0, p2}, Lq8/Ad;->q0(Lcom/apple/android/music/model/CollectionItemView;)V

    .line 18
    .line 19
    .line 20
    return v1

    .line 21
    :cond_1
    const/16 v0, 0xdb

    .line 22
    .line 23
    if-ne v0, p1, :cond_2

    .line 24
    .line 25
    check-cast p2, Ljava/lang/Boolean;

    .line 26
    .line 27
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 28
    .line 29
    .line 30
    move-result p1

    .line 31
    invoke-virtual {p0, p1}, Lq8/Ad;->s0(Z)V

    .line 32
    .line 33
    .line 34
    return v1

    .line 35
    :cond_2
    const/16 v0, 0xd

    .line 36
    .line 37
    if-ne v0, p1, :cond_3

    .line 38
    .line 39
    check-cast p2, Ljava/lang/Boolean;

    .line 40
    .line 41
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 42
    .line 43
    .line 44
    move-result p1

    .line 45
    invoke-virtual {p0, p1}, Lq8/Ad;->o0(Z)V

    .line 46
    .line 47
    .line 48
    return v1

    .line 49
    :cond_3
    const/16 v0, 0x150

    .line 50
    .line 51
    if-ne v0, p1, :cond_4

    .line 52
    .line 53
    check-cast p2, Ljava/lang/Integer;

    .line 54
    .line 55
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 56
    .line 57
    .line 58
    move-result p1

    .line 59
    invoke-virtual {p0, p1}, Lq8/Ad;->setPosition(I)V

    .line 60
    .line 61
    .line 62
    return v1

    .line 63
    :cond_4
    const/16 v0, 0xe9

    .line 64
    .line 65
    if-ne v0, p1, :cond_5

    .line 66
    .line 67
    check-cast p2, Ljava/lang/Boolean;

    .line 68
    .line 69
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 70
    .line 71
    .line 72
    move-result p1

    .line 73
    invoke-virtual {p0, p1}, Lq8/Ad;->t0(Z)V

    .line 74
    .line 75
    .line 76
    return v1

    .line 77
    :cond_5
    const/16 v0, 0xc4

    .line 78
    .line 79
    if-ne v0, p1, :cond_6

    .line 80
    .line 81
    check-cast p2, Ljava/lang/Float;

    .line 82
    .line 83
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 84
    .line 85
    .line 86
    return v1

    .line 87
    :cond_6
    const/16 v0, 0x5f

    .line 88
    .line 89
    if-ne v0, p1, :cond_7

    .line 90
    .line 91
    check-cast p2, Lcom/apple/android/music/common/R0;

    .line 92
    .line 93
    invoke-virtual {p0, p2}, Lq8/Ad;->r0(Lcom/apple/android/music/common/R0;)V

    .line 94
    .line 95
    .line 96
    return v1

    .line 97
    :cond_7
    const/4 p0, 0x0

    .line 98
    return p0
.end method

.method public final l()V
    .locals 44

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v2, v1, Lq8/Ad;->o0:J

    .line 5
    .line 6
    const-wide/16 v4, 0x0

    .line 7
    .line 8
    iput-wide v4, v1, Lq8/Ad;->o0:J

    .line 9
    .line 10
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    iget-object v9, v1, Lq8/zd;->e0:Lcom/apple/android/music/model/CollectionItemView;

    .line 12
    .line 13
    iget-boolean v0, v1, Lq8/zd;->i0:Z

    .line 14
    .line 15
    iget-boolean v6, v1, Lq8/zd;->j0:Z

    .line 16
    .line 17
    iget v7, v1, Lq8/zd;->g0:I

    .line 18
    .line 19
    iget-boolean v8, v1, Lq8/zd;->h0:Z

    .line 20
    .line 21
    iget-object v10, v1, Lq8/zd;->f0:Lcom/apple/android/music/common/R0;

    .line 22
    .line 23
    const-wide/16 v11, 0x2f01

    .line 24
    .line 25
    and-long/2addr v11, v2

    .line 26
    cmp-long v11, v11, v4

    .line 27
    .line 28
    const-wide/16 v12, 0x2301

    .line 29
    .line 30
    const-wide/16 v17, 0x2c01

    .line 31
    .line 32
    const-wide/32 v14, 0x80000

    .line 33
    .line 34
    .line 35
    const/16 v16, 0x0

    .line 36
    .line 37
    const/16 v19, 0x1

    .line 38
    .line 39
    const-wide/16 v20, 0x2001

    .line 40
    .line 41
    move-wide/from16 v22, v4

    .line 42
    .line 43
    const/4 v5, 0x0

    .line 44
    if-eqz v11, :cond_7

    .line 45
    .line 46
    and-long v24, v2, v20

    .line 47
    .line 48
    cmp-long v11, v24, v22

    .line 49
    .line 50
    if-eqz v11, :cond_3

    .line 51
    .line 52
    invoke-static {v9}, Lq8/I8;->I(Lcom/apple/android/music/model/CollectionItemView;)I

    .line 53
    .line 54
    .line 55
    move-result v24

    .line 56
    if-eqz v9, :cond_0

    .line 57
    .line 58
    invoke-interface {v9}, Lcom/apple/android/music/model/CollectionItemView;->getSocialProfiles()Ljava/util/Collection;

    .line 59
    .line 60
    .line 61
    move-result-object v5

    .line 62
    invoke-interface {v9}, Lcom/apple/android/music/model/CollectionItemView;->isPlaying()Z

    .line 63
    .line 64
    .line 65
    move-result v25

    .line 66
    invoke-interface {v9}, Lcom/apple/android/music/model/CollectionItemView;->getPositionInPlaylist()I

    .line 67
    .line 68
    .line 69
    move-result v26

    .line 70
    invoke-interface {v9}, Lcom/apple/android/music/model/CollectionItemView;->getImageAspectRatio()F

    .line 71
    .line 72
    .line 73
    move-result v27

    .line 74
    goto :goto_0

    .line 75
    :cond_0
    move/from16 v27, v5

    .line 76
    .line 77
    move-object/from16 v5, v16

    .line 78
    .line 79
    const/16 v25, 0x0

    .line 80
    .line 81
    const/16 v26, 0x0

    .line 82
    .line 83
    :goto_0
    if-eqz v5, :cond_1

    .line 84
    .line 85
    move/from16 v28, v19

    .line 86
    .line 87
    goto :goto_1

    .line 88
    :cond_1
    const/16 v28, 0x0

    .line 89
    .line 90
    :goto_1
    if-eqz v11, :cond_4

    .line 91
    .line 92
    if-eqz v28, :cond_2

    .line 93
    .line 94
    or-long/2addr v2, v14

    .line 95
    goto :goto_2

    .line 96
    :cond_2
    const-wide/32 v29, 0x40000

    .line 97
    .line 98
    .line 99
    or-long v2, v2, v29

    .line 100
    .line 101
    goto :goto_2

    .line 102
    :cond_3
    move/from16 v27, v5

    .line 103
    .line 104
    move-object/from16 v5, v16

    .line 105
    .line 106
    const/16 v24, 0x0

    .line 107
    .line 108
    const/16 v25, 0x0

    .line 109
    .line 110
    const/16 v26, 0x0

    .line 111
    .line 112
    const/16 v28, 0x0

    .line 113
    .line 114
    :cond_4
    :goto_2
    and-long v29, v2, v17

    .line 115
    .line 116
    cmp-long v11, v29, v22

    .line 117
    .line 118
    if-eqz v11, :cond_5

    .line 119
    .line 120
    if-eqz v9, :cond_5

    .line 121
    .line 122
    invoke-interface {v9}, Lcom/apple/android/music/model/CollectionItemView;->isExplicit()Z

    .line 123
    .line 124
    .line 125
    move-result v11

    .line 126
    invoke-interface {v9}, Lcom/apple/android/music/model/CollectionItemView;->getTitle()Ljava/lang/String;

    .line 127
    .line 128
    .line 129
    move-result-object v29

    .line 130
    goto :goto_3

    .line 131
    :cond_5
    move-object/from16 v29, v16

    .line 132
    .line 133
    const/4 v11, 0x0

    .line 134
    :goto_3
    and-long v30, v2, v12

    .line 135
    .line 136
    cmp-long v30, v30, v22

    .line 137
    .line 138
    if-eqz v30, :cond_6

    .line 139
    .line 140
    if-eqz v9, :cond_6

    .line 141
    .line 142
    invoke-interface {v9}, Lcom/apple/android/music/model/CollectionItemView;->getImageUrl()Ljava/lang/String;

    .line 143
    .line 144
    .line 145
    move-result-object v16

    .line 146
    invoke-interface {v9}, Lcom/apple/android/music/model/CollectionItemView;->getImageUrls()[Ljava/lang/String;

    .line 147
    .line 148
    .line 149
    move-result-object v30

    .line 150
    move-object/from16 v32, v29

    .line 151
    .line 152
    move-object/from16 v40, v16

    .line 153
    .line 154
    move-object/from16 v16, v5

    .line 155
    .line 156
    move/from16 v5, v27

    .line 157
    .line 158
    move/from16 v41, v26

    .line 159
    .line 160
    move/from16 v26, v8

    .line 161
    .line 162
    move-object/from16 v8, v40

    .line 163
    .line 164
    move-wide/from16 v42, v12

    .line 165
    .line 166
    move/from16 v13, v24

    .line 167
    .line 168
    move-object/from16 v12, v30

    .line 169
    .line 170
    move-wide/from16 v29, v42

    .line 171
    .line 172
    move-wide/from16 v42, v14

    .line 173
    .line 174
    move/from16 v14, v25

    .line 175
    .line 176
    move-wide/from16 v24, v42

    .line 177
    .line 178
    move/from16 v15, v41

    .line 179
    .line 180
    goto :goto_4

    .line 181
    :cond_6
    move-object/from16 v32, v29

    .line 182
    .line 183
    move-wide/from16 v29, v12

    .line 184
    .line 185
    move-object/from16 v12, v16

    .line 186
    .line 187
    move/from16 v13, v24

    .line 188
    .line 189
    move-object/from16 v16, v5

    .line 190
    .line 191
    move/from16 v5, v27

    .line 192
    .line 193
    move/from16 v40, v26

    .line 194
    .line 195
    move/from16 v26, v8

    .line 196
    .line 197
    move-object v8, v12

    .line 198
    move-wide/from16 v41, v14

    .line 199
    .line 200
    move/from16 v14, v25

    .line 201
    .line 202
    move-wide/from16 v24, v41

    .line 203
    .line 204
    move/from16 v15, v40

    .line 205
    .line 206
    goto :goto_4

    .line 207
    :cond_7
    move/from16 v26, v8

    .line 208
    .line 209
    move-wide/from16 v29, v12

    .line 210
    .line 211
    move-wide/from16 v24, v14

    .line 212
    .line 213
    move-object/from16 v8, v16

    .line 214
    .line 215
    move-object v12, v8

    .line 216
    move-object/from16 v32, v12

    .line 217
    .line 218
    const/4 v11, 0x0

    .line 219
    const/4 v13, 0x0

    .line 220
    const/4 v14, 0x0

    .line 221
    const/4 v15, 0x0

    .line 222
    const/16 v28, 0x0

    .line 223
    .line 224
    :goto_4
    const-wide/16 v33, 0x2004

    .line 225
    .line 226
    and-long v35, v2, v33

    .line 227
    .line 228
    cmp-long v27, v35, v22

    .line 229
    .line 230
    const/16 v31, 0x8

    .line 231
    .line 232
    if-eqz v27, :cond_b

    .line 233
    .line 234
    if-eqz v27, :cond_9

    .line 235
    .line 236
    if-eqz v0, :cond_8

    .line 237
    .line 238
    const-wide/32 v35, 0x800000

    .line 239
    .line 240
    .line 241
    :goto_5
    or-long v2, v2, v35

    .line 242
    .line 243
    goto :goto_6

    .line 244
    :cond_8
    const-wide/32 v35, 0x400000

    .line 245
    .line 246
    .line 247
    goto :goto_5

    .line 248
    :cond_9
    :goto_6
    if-eqz v0, :cond_a

    .line 249
    .line 250
    goto :goto_7

    .line 251
    :cond_a
    move/from16 v27, v31

    .line 252
    .line 253
    goto :goto_8

    .line 254
    :cond_b
    :goto_7
    const/16 v27, 0x0

    .line 255
    .line 256
    :goto_8
    and-long v24, v2, v24

    .line 257
    .line 258
    cmp-long v24, v24, v22

    .line 259
    .line 260
    if-eqz v24, :cond_d

    .line 261
    .line 262
    if-eqz v16, :cond_c

    .line 263
    .line 264
    invoke-interface/range {v16 .. v16}, Ljava/util/Collection;->size()I

    .line 265
    .line 266
    .line 267
    move-result v16

    .line 268
    goto :goto_9

    .line 269
    :cond_c
    const/16 v16, 0x0

    .line 270
    .line 271
    :goto_9
    if-lez v16, :cond_d

    .line 272
    .line 273
    move/from16 v16, v19

    .line 274
    .line 275
    goto :goto_a

    .line 276
    :cond_d
    const/16 v16, 0x0

    .line 277
    .line 278
    :goto_a
    and-long v24, v2, v20

    .line 279
    .line 280
    cmp-long v24, v24, v22

    .line 281
    .line 282
    if-eqz v24, :cond_1e

    .line 283
    .line 284
    if-eqz v28, :cond_e

    .line 285
    .line 286
    goto :goto_b

    .line 287
    :cond_e
    const/16 v16, 0x0

    .line 288
    .line 289
    :goto_b
    if-eqz v24, :cond_10

    .line 290
    .line 291
    if-eqz v16, :cond_f

    .line 292
    .line 293
    const-wide/32 v24, 0x8000

    .line 294
    .line 295
    .line 296
    :goto_c
    or-long v2, v2, v24

    .line 297
    .line 298
    goto :goto_d

    .line 299
    :cond_f
    const-wide/16 v24, 0x4000

    .line 300
    .line 301
    goto :goto_c

    .line 302
    :cond_10
    :goto_d
    if-eqz v16, :cond_11

    .line 303
    .line 304
    move/from16 v16, v31

    .line 305
    .line 306
    goto :goto_e

    .line 307
    :cond_11
    const/16 v16, 0x0

    .line 308
    .line 309
    :goto_e
    if-nez v16, :cond_12

    .line 310
    .line 311
    move/from16 v24, v19

    .line 312
    .line 313
    goto :goto_f

    .line 314
    :cond_12
    const/16 v24, 0x0

    .line 315
    .line 316
    :goto_f
    if-nez v16, :cond_13

    .line 317
    .line 318
    move/from16 v25, v19

    .line 319
    .line 320
    goto :goto_10

    .line 321
    :cond_13
    const/16 v25, 0x0

    .line 322
    .line 323
    :goto_10
    and-long v35, v2, v20

    .line 324
    .line 325
    cmp-long v28, v35, v22

    .line 326
    .line 327
    if-eqz v28, :cond_15

    .line 328
    .line 329
    if-eqz v24, :cond_14

    .line 330
    .line 331
    const-wide/32 v35, 0x2000000

    .line 332
    .line 333
    .line 334
    :goto_11
    or-long v2, v2, v35

    .line 335
    .line 336
    goto :goto_12

    .line 337
    :cond_14
    const-wide/32 v35, 0x1000000

    .line 338
    .line 339
    .line 340
    goto :goto_11

    .line 341
    :cond_15
    :goto_12
    and-long v35, v2, v20

    .line 342
    .line 343
    cmp-long v28, v35, v22

    .line 344
    .line 345
    if-eqz v28, :cond_17

    .line 346
    .line 347
    if-eqz v25, :cond_16

    .line 348
    .line 349
    const-wide/32 v35, 0x20000

    .line 350
    .line 351
    .line 352
    :goto_13
    or-long v2, v2, v35

    .line 353
    .line 354
    goto :goto_14

    .line 355
    :cond_16
    const-wide/32 v35, 0x10000

    .line 356
    .line 357
    .line 358
    goto :goto_13

    .line 359
    :cond_17
    :goto_14
    if-eqz v24, :cond_18

    .line 360
    .line 361
    move/from16 v24, v31

    .line 362
    .line 363
    goto :goto_15

    .line 364
    :cond_18
    const/16 v24, 0x0

    .line 365
    .line 366
    :goto_15
    if-eqz v25, :cond_19

    .line 367
    .line 368
    move/from16 v25, v31

    .line 369
    .line 370
    goto :goto_16

    .line 371
    :cond_19
    const/16 v25, 0x0

    .line 372
    .line 373
    :goto_16
    if-nez v24, :cond_1a

    .line 374
    .line 375
    goto :goto_17

    .line 376
    :cond_1a
    const/16 v19, 0x0

    .line 377
    .line 378
    :goto_17
    and-long v35, v2, v20

    .line 379
    .line 380
    cmp-long v24, v35, v22

    .line 381
    .line 382
    if-eqz v24, :cond_1c

    .line 383
    .line 384
    if-eqz v19, :cond_1b

    .line 385
    .line 386
    const-wide/32 v35, 0x200000

    .line 387
    .line 388
    .line 389
    :goto_18
    or-long v2, v2, v35

    .line 390
    .line 391
    goto :goto_19

    .line 392
    :cond_1b
    const-wide/32 v35, 0x100000

    .line 393
    .line 394
    .line 395
    goto :goto_18

    .line 396
    :cond_1c
    :goto_19
    if-eqz v19, :cond_1d

    .line 397
    .line 398
    const/16 v31, 0x0

    .line 399
    .line 400
    :cond_1d
    move/from16 v37, v16

    .line 401
    .line 402
    move/from16 v38, v25

    .line 403
    .line 404
    move/from16 v39, v31

    .line 405
    .line 406
    goto :goto_1a

    .line 407
    :cond_1e
    const/16 v37, 0x0

    .line 408
    .line 409
    const/16 v38, 0x0

    .line 410
    .line 411
    const/16 v39, 0x0

    .line 412
    .line 413
    :goto_1a
    and-long v19, v2, v20

    .line 414
    .line 415
    cmp-long v16, v19, v22

    .line 416
    .line 417
    if-eqz v16, :cond_20

    .line 418
    .line 419
    iget-object v4, v1, Lq8/zd;->k0:Lq8/w0;

    .line 420
    .line 421
    invoke-interface {v4}, Landroidx/databinding/f;->p()Lq8/W2;

    .line 422
    .line 423
    .line 424
    move-result-object v4

    .line 425
    move/from16 v19, v0

    .line 426
    .line 427
    iget-object v0, v1, Lq8/zd;->X:Lcom/apple/android/music/common/views/CustomTextView;

    .line 428
    .line 429
    invoke-virtual {v4, v0, v9}, Lq8/W2;->H(Lcom/apple/android/music/common/views/CustomTextView;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 430
    .line 431
    .line 432
    iget-object v0, v1, Lq8/zd;->X:Lcom/apple/android/music/common/views/CustomTextView;

    .line 433
    .line 434
    invoke-static {v0, v9}, Lq8/G0;->t(Landroid/widget/TextView;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 435
    .line 436
    .line 437
    iget-object v0, v1, Lq8/zd;->k0:Lq8/w0;

    .line 438
    .line 439
    invoke-interface {v0}, Landroidx/databinding/f;->p()Lq8/W2;

    .line 440
    .line 441
    .line 442
    move-result-object v0

    .line 443
    iget-object v4, v1, Lq8/zd;->X:Lcom/apple/android/music/common/views/CustomTextView;

    .line 444
    .line 445
    invoke-interface {v0, v4, v9}, Lq8/w0;->m(Landroid/widget/TextView;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 446
    .line 447
    .line 448
    iget-object v0, v1, Lq8/zd;->k0:Lq8/w0;

    .line 449
    .line 450
    invoke-interface {v0}, Landroidx/databinding/f;->p()Lq8/W2;

    .line 451
    .line 452
    .line 453
    move-result-object v0

    .line 454
    iget-object v4, v1, Lq8/zd;->X:Lcom/apple/android/music/common/views/CustomTextView;

    .line 455
    .line 456
    move-wide/from16 v20, v2

    .line 457
    .line 458
    const/4 v2, 0x0

    .line 459
    invoke-interface {v0, v4, v9, v2}, Lq8/w0;->d(Landroid/widget/TextView;Lcom/apple/android/music/model/CollectionItemView;Z)V

    .line 460
    .line 461
    .line 462
    iget-object v0, v1, Lq8/zd;->k0:Lq8/w0;

    .line 463
    .line 464
    invoke-interface {v0}, Landroidx/databinding/f;->p()Lq8/W2;

    .line 465
    .line 466
    .line 467
    move-result-object v0

    .line 468
    iget-object v2, v1, Lq8/zd;->Y:Lcom/apple/android/music/common/views/CustomTextView;

    .line 469
    .line 470
    invoke-interface {v0, v2, v15}, Lq8/w0;->j(Lcom/apple/android/music/common/views/CustomTextView;I)V

    .line 471
    .line 472
    .line 473
    iget-object v0, v1, Lq8/zd;->Z:Landroid/widget/FrameLayout;

    .line 474
    .line 475
    move/from16 v4, v38

    .line 476
    .line 477
    invoke-virtual {v0, v4}, Landroid/view/View;->setVisibility(I)V

    .line 478
    .line 479
    .line 480
    iget-object v0, v1, Lq8/zd;->a0:Lcom/apple/android/music/common/CustomImageView;

    .line 481
    .line 482
    move/from16 v4, v37

    .line 483
    .line 484
    invoke-virtual {v0, v4}, Landroid/view/View;->setVisibility(I)V

    .line 485
    .line 486
    .line 487
    iget-object v0, v1, Lq8/zd;->a0:Lcom/apple/android/music/common/CustomImageView;

    .line 488
    .line 489
    invoke-virtual {v0, v5}, Lcom/apple/android/music/common/CustomImageView;->setAspectRatio(F)V

    .line 490
    .line 491
    .line 492
    iget-object v0, v1, Lq8/zd;->b0:Landroidx/databinding/p;

    .line 493
    .line 494
    invoke-virtual {v0}, Landroidx/databinding/p;->a()Z

    .line 495
    .line 496
    .line 497
    move-result v0

    .line 498
    if-eqz v0, :cond_1f

    .line 499
    .line 500
    iget-object v0, v1, Lq8/zd;->b0:Landroidx/databinding/p;

    .line 501
    .line 502
    iget-object v0, v0, Landroidx/databinding/p;->b:Landroidx/databinding/ViewDataBinding;

    .line 503
    .line 504
    const/16 v2, 0x4b

    .line 505
    .line 506
    invoke-virtual {v0, v2, v9}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 507
    .line 508
    .line 509
    :cond_1f
    iget-object v0, v1, Lq8/zd;->c0:Lcom/apple/android/music/common/views/ContentArtDancingBarView;

    .line 510
    .line 511
    move/from16 v2, v39

    .line 512
    .line 513
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 514
    .line 515
    .line 516
    iget-object v0, v1, Lq8/zd;->c0:Lcom/apple/android/music/common/views/ContentArtDancingBarView;

    .line 517
    .line 518
    invoke-virtual {v0, v5}, Lcom/apple/android/music/common/views/ContentArtDancingBarView;->setAspectRatio(F)V

    .line 519
    .line 520
    .line 521
    iget-object v0, v1, Lq8/zd;->c0:Lcom/apple/android/music/common/views/ContentArtDancingBarView;

    .line 522
    .line 523
    invoke-virtual {v0, v9}, Lcom/apple/android/music/common/views/ContentArtDancingBarView;->setContentItemForDancingBar(Lcom/apple/android/music/model/CollectionItemView;)V

    .line 524
    .line 525
    .line 526
    iget-object v0, v1, Lq8/zd;->c0:Lcom/apple/android/music/common/views/ContentArtDancingBarView;

    .line 527
    .line 528
    invoke-virtual {v0, v14}, Lcom/apple/android/music/common/views/N;->setPlaying(Z)V

    .line 529
    .line 530
    .line 531
    iget-object v0, v1, Lq8/Ad;->l0:Lcom/apple/android/music/common/views/ContentArtDancingBarView;

    .line 532
    .line 533
    invoke-virtual {v0, v4}, Landroid/view/View;->setVisibility(I)V

    .line 534
    .line 535
    .line 536
    iget-object v0, v1, Lq8/Ad;->l0:Lcom/apple/android/music/common/views/ContentArtDancingBarView;

    .line 537
    .line 538
    invoke-virtual {v0, v5}, Lcom/apple/android/music/common/views/ContentArtDancingBarView;->setAspectRatio(F)V

    .line 539
    .line 540
    .line 541
    iget-object v0, v1, Lq8/Ad;->l0:Lcom/apple/android/music/common/views/ContentArtDancingBarView;

    .line 542
    .line 543
    invoke-virtual {v0, v9}, Lcom/apple/android/music/common/views/ContentArtDancingBarView;->setContentItemForDancingBar(Lcom/apple/android/music/model/CollectionItemView;)V

    .line 544
    .line 545
    .line 546
    iget-object v0, v1, Lq8/Ad;->l0:Lcom/apple/android/music/common/views/ContentArtDancingBarView;

    .line 547
    .line 548
    invoke-virtual {v0, v14}, Lcom/apple/android/music/common/views/N;->setPlaying(Z)V

    .line 549
    .line 550
    .line 551
    iget-object v0, v1, Lq8/Ad;->m0:Lcom/apple/android/music/common/CustomImageView;

    .line 552
    .line 553
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 554
    .line 555
    .line 556
    iget-object v0, v1, Lq8/Ad;->m0:Lcom/apple/android/music/common/CustomImageView;

    .line 557
    .line 558
    invoke-virtual {v0, v5}, Lcom/apple/android/music/common/CustomImageView;->setAspectRatio(F)V

    .line 559
    .line 560
    .line 561
    iget-object v0, v1, Lq8/Ad;->n0:Lcom/apple/android/music/social/views/SocialBadgeView;

    .line 562
    .line 563
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 564
    .line 565
    .line 566
    iget-object v0, v1, Lq8/Ad;->n0:Lcom/apple/android/music/social/views/SocialBadgeView;

    .line 567
    .line 568
    invoke-virtual {v0, v9}, Lcom/apple/android/music/social/views/SocialBadgeView;->setBadgeContentItem(Lcom/apple/android/music/model/CollectionItemView;)V

    .line 569
    .line 570
    .line 571
    iget-object v0, v1, Lq8/zd;->d0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 572
    .line 573
    invoke-virtual {v0, v13}, Landroid/widget/TextView;->setMaxLines(I)V

    .line 574
    .line 575
    .line 576
    iget-object v0, v1, Lq8/zd;->k0:Lq8/w0;

    .line 577
    .line 578
    invoke-interface {v0}, Landroidx/databinding/f;->p()Lq8/W2;

    .line 579
    .line 580
    .line 581
    move-result-object v0

    .line 582
    iget-object v2, v1, Lq8/zd;->d0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 583
    .line 584
    invoke-interface {v0, v2, v9}, Lq8/w0;->s(Landroid/widget/TextView;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 585
    .line 586
    .line 587
    iget-object v0, v1, Lq8/zd;->d0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 588
    .line 589
    invoke-static {v0, v9}, Lq8/G0;->t(Landroid/widget/TextView;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 590
    .line 591
    .line 592
    goto :goto_1b

    .line 593
    :cond_20
    move/from16 v19, v0

    .line 594
    .line 595
    move-wide/from16 v20, v2

    .line 596
    .line 597
    :goto_1b
    and-long v2, v20, v29

    .line 598
    .line 599
    cmp-long v0, v2, v22

    .line 600
    .line 601
    if-eqz v0, :cond_21

    .line 602
    .line 603
    move v0, v6

    .line 604
    iget-object v6, v1, Lq8/zd;->k0:Lq8/w0;

    .line 605
    .line 606
    move v2, v7

    .line 607
    iget-object v7, v1, Lq8/zd;->a0:Lcom/apple/android/music/common/CustomImageView;

    .line 608
    .line 609
    const/4 v13, 0x0

    .line 610
    const/4 v14, 0x0

    .line 611
    move-object v3, v10

    .line 612
    const/4 v10, 0x0

    .line 613
    move v4, v11

    .line 614
    const/4 v11, 0x0

    .line 615
    const/4 v15, 0x0

    .line 616
    const/16 v16, 0x0

    .line 617
    .line 618
    invoke-static/range {v6 .. v16}, Lq8/G0;->m(Lq8/w0;Landroid/view/View;Ljava/lang/String;Lcom/apple/android/music/model/CollectionItemView;Lj7/a;Lcom/apple/android/music/i0;[Ljava/lang/String;Ljava/lang/Integer;Lq8/G0$c;FLcom/apple/android/music/model/ArtworkVariantType;)V

    .line 619
    .line 620
    .line 621
    iget-object v6, v1, Lq8/zd;->k0:Lq8/w0;

    .line 622
    .line 623
    iget-object v7, v1, Lq8/Ad;->m0:Lcom/apple/android/music/common/CustomImageView;

    .line 624
    .line 625
    invoke-static/range {v6 .. v16}, Lq8/G0;->m(Lq8/w0;Landroid/view/View;Ljava/lang/String;Lcom/apple/android/music/model/CollectionItemView;Lj7/a;Lcom/apple/android/music/i0;[Ljava/lang/String;Ljava/lang/Integer;Lq8/G0$c;FLcom/apple/android/music/model/ArtworkVariantType;)V

    .line 626
    .line 627
    .line 628
    goto :goto_1c

    .line 629
    :cond_21
    move v0, v6

    .line 630
    move v2, v7

    .line 631
    move-object v3, v10

    .line 632
    move v4, v11

    .line 633
    :goto_1c
    const-wide/16 v5, 0x2080

    .line 634
    .line 635
    and-long v5, v20, v5

    .line 636
    .line 637
    cmp-long v5, v5, v22

    .line 638
    .line 639
    if-eqz v5, :cond_22

    .line 640
    .line 641
    iget-object v5, v1, Lq8/zd;->b0:Landroidx/databinding/p;

    .line 642
    .line 643
    invoke-virtual {v5}, Landroidx/databinding/p;->a()Z

    .line 644
    .line 645
    .line 646
    move-result v5

    .line 647
    if-eqz v5, :cond_22

    .line 648
    .line 649
    iget-object v5, v1, Lq8/zd;->b0:Landroidx/databinding/p;

    .line 650
    .line 651
    iget-object v5, v5, Landroidx/databinding/p;->b:Landroidx/databinding/ViewDataBinding;

    .line 652
    .line 653
    const/16 v6, 0x5f

    .line 654
    .line 655
    invoke-virtual {v5, v6, v3}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 656
    .line 657
    .line 658
    :cond_22
    and-long v5, v20, v33

    .line 659
    .line 660
    cmp-long v3, v5, v22

    .line 661
    .line 662
    if-eqz v3, :cond_25

    .line 663
    .line 664
    iget-object v3, v1, Lq8/zd;->b0:Landroidx/databinding/p;

    .line 665
    .line 666
    invoke-virtual {v3}, Landroidx/databinding/p;->a()Z

    .line 667
    .line 668
    .line 669
    move-result v3

    .line 670
    if-eqz v3, :cond_23

    .line 671
    .line 672
    iget-object v3, v1, Lq8/zd;->b0:Landroidx/databinding/p;

    .line 673
    .line 674
    iget-object v3, v3, Landroidx/databinding/p;->b:Landroidx/databinding/ViewDataBinding;

    .line 675
    .line 676
    invoke-static/range {v19 .. v19}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 677
    .line 678
    .line 679
    move-result-object v5

    .line 680
    const/16 v6, 0xdb

    .line 681
    .line 682
    invoke-virtual {v3, v6, v5}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 683
    .line 684
    .line 685
    :cond_23
    iget-object v3, v1, Lq8/zd;->b0:Landroidx/databinding/p;

    .line 686
    .line 687
    invoke-virtual {v3}, Landroidx/databinding/p;->a()Z

    .line 688
    .line 689
    .line 690
    move-result v3

    .line 691
    if-eqz v3, :cond_24

    .line 692
    .line 693
    iget-object v3, v1, Lq8/zd;->b0:Landroidx/databinding/p;

    .line 694
    .line 695
    iget-object v3, v3, Landroidx/databinding/p;->b:Landroidx/databinding/ViewDataBinding;

    .line 696
    .line 697
    invoke-static/range {v27 .. v27}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 698
    .line 699
    .line 700
    move-result-object v5

    .line 701
    const/16 v6, 0x4d

    .line 702
    .line 703
    invoke-virtual {v3, v6, v5}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 704
    .line 705
    .line 706
    :cond_24
    iget-object v3, v1, Lq8/zd;->b0:Landroidx/databinding/p;

    .line 707
    .line 708
    invoke-virtual {v3}, Landroidx/databinding/p;->a()Z

    .line 709
    .line 710
    .line 711
    move-result v3

    .line 712
    if-nez v3, :cond_25

    .line 713
    .line 714
    iget-object v3, v1, Lq8/zd;->b0:Landroidx/databinding/p;

    .line 715
    .line 716
    iget-object v3, v3, Landroidx/databinding/p;->a:Landroid/view/ViewStub;

    .line 717
    .line 718
    move/from16 v5, v27

    .line 719
    .line 720
    invoke-virtual {v3, v5}, Landroid/view/ViewStub;->setVisibility(I)V

    .line 721
    .line 722
    .line 723
    :cond_25
    const-wide/16 v5, 0x2008

    .line 724
    .line 725
    and-long v5, v20, v5

    .line 726
    .line 727
    cmp-long v3, v5, v22

    .line 728
    .line 729
    if-eqz v3, :cond_26

    .line 730
    .line 731
    iget-object v3, v1, Lq8/zd;->b0:Landroidx/databinding/p;

    .line 732
    .line 733
    invoke-virtual {v3}, Landroidx/databinding/p;->a()Z

    .line 734
    .line 735
    .line 736
    move-result v3

    .line 737
    if-eqz v3, :cond_26

    .line 738
    .line 739
    iget-object v3, v1, Lq8/zd;->b0:Landroidx/databinding/p;

    .line 740
    .line 741
    iget-object v3, v3, Landroidx/databinding/p;->b:Landroidx/databinding/ViewDataBinding;

    .line 742
    .line 743
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 744
    .line 745
    .line 746
    move-result-object v0

    .line 747
    const/16 v5, 0xd

    .line 748
    .line 749
    invoke-virtual {v3, v5, v0}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 750
    .line 751
    .line 752
    :cond_26
    const-wide/16 v5, 0x2010

    .line 753
    .line 754
    and-long v5, v20, v5

    .line 755
    .line 756
    cmp-long v0, v5, v22

    .line 757
    .line 758
    if-eqz v0, :cond_27

    .line 759
    .line 760
    iget-object v0, v1, Lq8/zd;->b0:Landroidx/databinding/p;

    .line 761
    .line 762
    invoke-virtual {v0}, Landroidx/databinding/p;->a()Z

    .line 763
    .line 764
    .line 765
    move-result v0

    .line 766
    if-eqz v0, :cond_27

    .line 767
    .line 768
    iget-object v0, v1, Lq8/zd;->b0:Landroidx/databinding/p;

    .line 769
    .line 770
    iget-object v0, v0, Landroidx/databinding/p;->b:Landroidx/databinding/ViewDataBinding;

    .line 771
    .line 772
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 773
    .line 774
    .line 775
    move-result-object v2

    .line 776
    const/16 v3, 0x4c

    .line 777
    .line 778
    invoke-virtual {v0, v3, v2}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 779
    .line 780
    .line 781
    :cond_27
    const-wide/16 v2, 0x2020

    .line 782
    .line 783
    and-long v2, v20, v2

    .line 784
    .line 785
    cmp-long v0, v2, v22

    .line 786
    .line 787
    if-eqz v0, :cond_28

    .line 788
    .line 789
    iget-object v0, v1, Lq8/zd;->b0:Landroidx/databinding/p;

    .line 790
    .line 791
    invoke-virtual {v0}, Landroidx/databinding/p;->a()Z

    .line 792
    .line 793
    .line 794
    move-result v0

    .line 795
    if-eqz v0, :cond_28

    .line 796
    .line 797
    iget-object v0, v1, Lq8/zd;->b0:Landroidx/databinding/p;

    .line 798
    .line 799
    iget-object v0, v0, Landroidx/databinding/p;->b:Landroidx/databinding/ViewDataBinding;

    .line 800
    .line 801
    invoke-static/range {v26 .. v26}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 802
    .line 803
    .line 804
    move-result-object v2

    .line 805
    const/16 v3, 0xe9

    .line 806
    .line 807
    invoke-virtual {v0, v3, v2}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 808
    .line 809
    .line 810
    :cond_28
    const-wide/16 v2, 0x2401

    .line 811
    .line 812
    and-long v2, v20, v2

    .line 813
    .line 814
    cmp-long v0, v2, v22

    .line 815
    .line 816
    if-eqz v0, :cond_29

    .line 817
    .line 818
    iget-object v0, v1, Lq8/zd;->d0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 819
    .line 820
    move-object/from16 v2, v32

    .line 821
    .line 822
    invoke-static {v0, v2}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 823
    .line 824
    .line 825
    goto :goto_1d

    .line 826
    :cond_29
    move-object/from16 v2, v32

    .line 827
    .line 828
    :goto_1d
    and-long v5, v20, v17

    .line 829
    .line 830
    cmp-long v0, v5, v22

    .line 831
    .line 832
    if-eqz v0, :cond_2a

    .line 833
    .line 834
    iget-object v0, v1, Lq8/zd;->d0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 835
    .line 836
    invoke-static {v0, v4, v2}, Lq8/T1;->b(Lcom/apple/android/music/common/views/CustomTextView;ZLjava/lang/CharSequence;)V

    .line 837
    .line 838
    .line 839
    :cond_2a
    iget-object v0, v1, Lq8/zd;->b0:Landroidx/databinding/p;

    .line 840
    .line 841
    iget-object v0, v0, Landroidx/databinding/p;->b:Landroidx/databinding/ViewDataBinding;

    .line 842
    .line 843
    if-eqz v0, :cond_2b

    .line 844
    .line 845
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->m()V

    .line 846
    .line 847
    .line 848
    :cond_2b
    return-void

    .line 849
    :catchall_0
    move-exception v0

    .line 850
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 851
    throw v0
.end method

.method public final o0(Z)V
    .locals 4

    .line 1
    iput-boolean p1, p0, Lq8/zd;->j0:Z

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/Ad;->o0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x8

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/Ad;->o0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    const/16 p1, 0xd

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

.method public final p0(Lq8/w0;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lq8/zd;->k0:Lq8/w0;

    .line 2
    .line 3
    return-void
.end method

.method public final q0(Lcom/apple/android/music/model/CollectionItemView;)V
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, v0, p1}, Landroidx/databinding/ViewDataBinding;->n0(ILandroidx/databinding/h;)V

    .line 3
    .line 4
    .line 5
    iput-object p1, p0, Lq8/zd;->e0:Lcom/apple/android/music/model/CollectionItemView;

    .line 6
    .line 7
    monitor-enter p0

    .line 8
    :try_start_0
    iget-wide v0, p0, Lq8/Ad;->o0:J

    .line 9
    .line 10
    const-wide/16 v2, 0x1

    .line 11
    .line 12
    or-long/2addr v0, v2

    .line 13
    iput-wide v0, p0, Lq8/Ad;->o0:J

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

.method public final r0(Lcom/apple/android/music/common/R0;)V
    .locals 4

    .line 1
    iput-object p1, p0, Lq8/zd;->f0:Lcom/apple/android/music/common/R0;

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/Ad;->o0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x80

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/Ad;->o0:J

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

.method public final s0(Z)V
    .locals 4

    .line 1
    iput-boolean p1, p0, Lq8/zd;->i0:Z

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/Ad;->o0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x4

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/Ad;->o0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    const/16 p1, 0xdb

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

.method public final setPosition(I)V
    .locals 4

    .line 1
    iput p1, p0, Lq8/zd;->g0:I

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/Ad;->o0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x10

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/Ad;->o0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    const/16 p1, 0x150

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

.method public final t0(Z)V
    .locals 4

    .line 1
    iput-boolean p1, p0, Lq8/zd;->h0:Z

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/Ad;->o0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x20

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/Ad;->o0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    const/16 p1, 0xe9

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
    iget-wide v0, p0, Lq8/Ad;->o0:J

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
    const-wide/16 v0, 0x2000

    .line 3
    .line 4
    :try_start_0
    iput-wide v0, p0, Lq8/Ad;->o0:J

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
