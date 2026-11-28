.class public final Lq8/yd;
.super Lq8/xd;
.source "MusicApp"


# static fields
.field public static final q0:Landroid/util/SparseIntArray;


# instance fields
.field public final j0:Landroid/widget/FrameLayout;

.field public final k0:Lcom/apple/android/music/common/views/ContentArtDancingBarView;

.field public final l0:Lcom/apple/android/music/common/CustomImageView;

.field public final m0:Lcom/apple/android/music/common/views/ContentArtDancingBarView;

.field public final n0:Lcom/apple/android/music/social/views/SocialBadgeView;

.field public final o0:Lcom/apple/android/music/common/views/CustomTextView;

.field public p0:J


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
    sput-object v0, Lq8/yd;->q0:Landroid/util/SparseIntArray;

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
    .locals 10

    .line 1
    sget-object v0, Lq8/yd;->q0:Landroid/util/SparseIntArray;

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
    const/4 v1, 0x5

    .line 18
    aget-object v1, v0, v1

    .line 19
    .line 20
    move-object v7, v1

    .line 21
    check-cast v7, Landroid/widget/FrameLayout;

    .line 22
    .line 23
    const/4 v1, 0x3

    .line 24
    aget-object v1, v0, v1

    .line 25
    .line 26
    move-object v8, v1

    .line 27
    check-cast v8, Lcom/apple/android/music/common/CustomImageView;

    .line 28
    .line 29
    const/16 v1, 0xb

    .line 30
    .line 31
    aget-object v1, v0, v1

    .line 32
    .line 33
    check-cast v1, Landroid/widget/FrameLayout;

    .line 34
    .line 35
    new-instance v9, Landroidx/databinding/p;

    .line 36
    .line 37
    const/4 v1, 0x1

    .line 38
    aget-object v1, v0, v1

    .line 39
    .line 40
    check-cast v1, Landroid/view/ViewStub;

    .line 41
    .line 42
    invoke-direct {v9, v1}, Landroidx/databinding/p;-><init>(Landroid/view/ViewStub;)V

    .line 43
    .line 44
    .line 45
    const/16 v1, 0xc

    .line 46
    .line 47
    aget-object v1, v0, v1

    .line 48
    .line 49
    check-cast v1, Landroid/widget/LinearLayout;

    .line 50
    .line 51
    move-object v3, p0

    .line 52
    move-object v4, p1

    .line 53
    move-object v5, p2

    .line 54
    invoke-direct/range {v3 .. v9}, Lq8/xd;-><init>(Landroidx/databinding/f;Landroid/view/View;Lcom/apple/android/music/common/views/CustomTextView;Landroid/widget/FrameLayout;Lcom/apple/android/music/common/CustomImageView;Landroidx/databinding/p;)V

    .line 55
    .line 56
    .line 57
    const-wide/16 p0, -0x1

    .line 58
    .line 59
    iput-wide p0, v3, Lq8/yd;->p0:J

    .line 60
    .line 61
    const-class p0, Lq8/w0;

    .line 62
    .line 63
    invoke-virtual {v3, p0}, Landroidx/databinding/ViewDataBinding;->k(Ljava/lang/Class;)V

    .line 64
    .line 65
    .line 66
    iget-object p0, v3, Lq8/xd;->X:Lcom/apple/android/music/common/views/CustomTextView;

    .line 67
    .line 68
    invoke-virtual {p0, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 69
    .line 70
    .line 71
    iget-object p0, v3, Lq8/xd;->Y:Landroid/widget/FrameLayout;

    .line 72
    .line 73
    invoke-virtual {p0, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 74
    .line 75
    .line 76
    iget-object p0, v3, Lq8/xd;->Z:Lcom/apple/android/music/common/CustomImageView;

    .line 77
    .line 78
    invoke-virtual {p0, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 79
    .line 80
    .line 81
    iget-object p0, v3, Lq8/xd;->a0:Landroidx/databinding/p;

    .line 82
    .line 83
    iput-object v3, p0, Landroidx/databinding/p;->e:Landroidx/databinding/ViewDataBinding;

    .line 84
    .line 85
    const/4 p0, 0x0

    .line 86
    aget-object p0, v0, p0

    .line 87
    .line 88
    check-cast p0, Landroid/widget/RelativeLayout;

    .line 89
    .line 90
    invoke-virtual {p0, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 91
    .line 92
    .line 93
    const/4 p0, 0x2

    .line 94
    aget-object p0, v0, p0

    .line 95
    .line 96
    check-cast p0, Landroid/widget/FrameLayout;

    .line 97
    .line 98
    iput-object p0, v3, Lq8/yd;->j0:Landroid/widget/FrameLayout;

    .line 99
    .line 100
    invoke-virtual {p0, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 101
    .line 102
    .line 103
    const/4 p0, 0x4

    .line 104
    aget-object p0, v0, p0

    .line 105
    .line 106
    check-cast p0, Lcom/apple/android/music/common/views/ContentArtDancingBarView;

    .line 107
    .line 108
    iput-object p0, v3, Lq8/yd;->k0:Lcom/apple/android/music/common/views/ContentArtDancingBarView;

    .line 109
    .line 110
    invoke-virtual {p0, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 111
    .line 112
    .line 113
    const/4 p0, 0x6

    .line 114
    aget-object p0, v0, p0

    .line 115
    .line 116
    check-cast p0, Lcom/apple/android/music/common/CustomImageView;

    .line 117
    .line 118
    iput-object p0, v3, Lq8/yd;->l0:Lcom/apple/android/music/common/CustomImageView;

    .line 119
    .line 120
    invoke-virtual {p0, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 121
    .line 122
    .line 123
    const/4 p0, 0x7

    .line 124
    aget-object p0, v0, p0

    .line 125
    .line 126
    check-cast p0, Lcom/apple/android/music/common/views/ContentArtDancingBarView;

    .line 127
    .line 128
    iput-object p0, v3, Lq8/yd;->m0:Lcom/apple/android/music/common/views/ContentArtDancingBarView;

    .line 129
    .line 130
    invoke-virtual {p0, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 131
    .line 132
    .line 133
    const/16 p0, 0x8

    .line 134
    .line 135
    aget-object p0, v0, p0

    .line 136
    .line 137
    check-cast p0, Lcom/apple/android/music/social/views/SocialBadgeView;

    .line 138
    .line 139
    iput-object p0, v3, Lq8/yd;->n0:Lcom/apple/android/music/social/views/SocialBadgeView;

    .line 140
    .line 141
    invoke-virtual {p0, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 142
    .line 143
    .line 144
    const/16 p0, 0x9

    .line 145
    .line 146
    aget-object p0, v0, p0

    .line 147
    .line 148
    check-cast p0, Lcom/apple/android/music/common/views/CustomTextView;

    .line 149
    .line 150
    iput-object p0, v3, Lq8/yd;->o0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 151
    .line 152
    invoke-virtual {p0, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 153
    .line 154
    .line 155
    const p0, 0x7f0a02dc

    .line 156
    .line 157
    .line 158
    invoke-virtual {v5, p0, v3}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 159
    .line 160
    .line 161
    invoke-virtual {v3}, Lq8/yd;->x()V

    .line 162
    .line 163
    .line 164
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
    iget-wide p2, p0, Lq8/yd;->p0:J

    .line 11
    .line 12
    const-wide/16 v0, 0x1

    .line 13
    .line 14
    or-long/2addr p2, v0

    .line 15
    iput-wide p2, p0, Lq8/yd;->p0:J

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
    iget-wide p2, p0, Lq8/yd;->p0:J

    .line 28
    .line 29
    const-wide/16 v0, 0x200

    .line 30
    .line 31
    or-long/2addr p2, v0

    .line 32
    iput-wide p2, p0, Lq8/yd;->p0:J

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
    iget-wide p2, p0, Lq8/yd;->p0:J

    .line 45
    .line 46
    const-wide/16 v0, 0x400

    .line 47
    .line 48
    or-long/2addr p2, v0

    .line 49
    iput-wide p2, p0, Lq8/yd;->p0:J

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
    iget-wide p2, p0, Lq8/yd;->p0:J

    .line 62
    .line 63
    const-wide/16 v0, 0x800

    .line 64
    .line 65
    or-long/2addr p2, v0

    .line 66
    iput-wide p2, p0, Lq8/yd;->p0:J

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
    iget-wide p2, p0, Lq8/yd;->p0:J

    .line 79
    .line 80
    const-wide/16 v0, 0x1000

    .line 81
    .line 82
    or-long/2addr p2, v0

    .line 83
    iput-wide p2, p0, Lq8/yd;->p0:J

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
    iput-object p2, p0, Lq8/xd;->h0:Lq8/w0;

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
    invoke-virtual {p0, p2}, Lq8/yd;->q0(Lcom/apple/android/music/model/CollectionItemView;)V

    .line 18
    .line 19
    .line 20
    return v1

    .line 21
    :cond_1
    const/16 v0, 0xce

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
    invoke-virtual {p0, p1}, Lq8/yd;->s0(Z)V

    .line 32
    .line 33
    .line 34
    return v1

    .line 35
    :cond_2
    const/16 v0, 0xdb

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
    invoke-virtual {p0, p1}, Lq8/yd;->t0(Z)V

    .line 46
    .line 47
    .line 48
    return v1

    .line 49
    :cond_3
    const/16 v0, 0xd

    .line 50
    .line 51
    if-ne v0, p1, :cond_4

    .line 52
    .line 53
    check-cast p2, Ljava/lang/Boolean;

    .line 54
    .line 55
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 56
    .line 57
    .line 58
    move-result p1

    .line 59
    invoke-virtual {p0, p1}, Lq8/yd;->o0(Z)V

    .line 60
    .line 61
    .line 62
    return v1

    .line 63
    :cond_4
    const/16 v0, 0x150

    .line 64
    .line 65
    if-ne v0, p1, :cond_5

    .line 66
    .line 67
    check-cast p2, Ljava/lang/Integer;

    .line 68
    .line 69
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 70
    .line 71
    .line 72
    move-result p1

    .line 73
    invoke-virtual {p0, p1}, Lq8/yd;->setPosition(I)V

    .line 74
    .line 75
    .line 76
    return v1

    .line 77
    :cond_5
    const/16 v0, 0xe9

    .line 78
    .line 79
    if-ne v0, p1, :cond_6

    .line 80
    .line 81
    check-cast p2, Ljava/lang/Boolean;

    .line 82
    .line 83
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 84
    .line 85
    .line 86
    move-result p1

    .line 87
    invoke-virtual {p0, p1}, Lq8/yd;->u0(Z)V

    .line 88
    .line 89
    .line 90
    return v1

    .line 91
    :cond_6
    const/16 v0, 0xc4

    .line 92
    .line 93
    if-ne v0, p1, :cond_7

    .line 94
    .line 95
    check-cast p2, Ljava/lang/Float;

    .line 96
    .line 97
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 98
    .line 99
    .line 100
    return v1

    .line 101
    :cond_7
    const/16 v0, 0x5f

    .line 102
    .line 103
    if-ne v0, p1, :cond_8

    .line 104
    .line 105
    check-cast p2, Lcom/apple/android/music/common/R0;

    .line 106
    .line 107
    invoke-virtual {p0, p2}, Lq8/yd;->r0(Lcom/apple/android/music/common/R0;)V

    .line 108
    .line 109
    .line 110
    return v1

    .line 111
    :cond_8
    const/4 p0, 0x0

    .line 112
    return p0
.end method

.method public final l()V
    .locals 45

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v2, v1, Lq8/yd;->p0:J

    .line 5
    .line 6
    const-wide/16 v4, 0x0

    .line 7
    .line 8
    iput-wide v4, v1, Lq8/yd;->p0:J

    .line 9
    .line 10
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    iget-object v9, v1, Lq8/xd;->b0:Lcom/apple/android/music/model/CollectionItemView;

    .line 12
    .line 13
    iget-boolean v0, v1, Lq8/xd;->i0:Z

    .line 14
    .line 15
    iget-boolean v6, v1, Lq8/xd;->f0:Z

    .line 16
    .line 17
    iget-boolean v7, v1, Lq8/xd;->g0:Z

    .line 18
    .line 19
    iget v8, v1, Lq8/xd;->d0:I

    .line 20
    .line 21
    iget-boolean v10, v1, Lq8/xd;->e0:Z

    .line 22
    .line 23
    iget-object v11, v1, Lq8/xd;->c0:Lcom/apple/android/music/common/R0;

    .line 24
    .line 25
    const-wide/16 v12, 0x5e01

    .line 26
    .line 27
    and-long/2addr v12, v2

    .line 28
    cmp-long v12, v12, v4

    .line 29
    .line 30
    const-wide/16 v13, 0x4601

    .line 31
    .line 32
    const-wide/16 v17, 0x5801

    .line 33
    .line 34
    const-wide/32 v15, 0x400000

    .line 35
    .line 36
    .line 37
    const/16 v19, 0x1

    .line 38
    .line 39
    const/16 v20, 0x0

    .line 40
    .line 41
    const/16 v21, 0x8

    .line 42
    .line 43
    const-wide/16 v22, 0x4001

    .line 44
    .line 45
    move-wide/from16 v24, v4

    .line 46
    .line 47
    const/4 v5, 0x0

    .line 48
    if-eqz v12, :cond_a

    .line 49
    .line 50
    and-long v26, v2, v22

    .line 51
    .line 52
    cmp-long v12, v26, v24

    .line 53
    .line 54
    if-eqz v12, :cond_6

    .line 55
    .line 56
    invoke-static {v9}, Lq8/I8;->I(Lcom/apple/android/music/model/CollectionItemView;)I

    .line 57
    .line 58
    .line 59
    move-result v26

    .line 60
    if-eqz v9, :cond_0

    .line 61
    .line 62
    invoke-interface {v9}, Lcom/apple/android/music/model/CollectionItemView;->getSocialProfiles()Ljava/util/Collection;

    .line 63
    .line 64
    .line 65
    move-result-object v5

    .line 66
    invoke-interface {v9}, Lcom/apple/android/music/model/CollectionItemView;->isPlaying()Z

    .line 67
    .line 68
    .line 69
    move-result v27

    .line 70
    invoke-interface {v9}, Lcom/apple/android/music/model/CollectionItemView;->getImageAspectRatio()F

    .line 71
    .line 72
    .line 73
    move-result v28

    .line 74
    goto :goto_0

    .line 75
    :cond_0
    move/from16 v28, v5

    .line 76
    .line 77
    move-object/from16 v5, v20

    .line 78
    .line 79
    const/16 v27, 0x0

    .line 80
    .line 81
    :goto_0
    if-eqz v12, :cond_2

    .line 82
    .line 83
    if-eqz v27, :cond_1

    .line 84
    .line 85
    const-wide/32 v29, 0x100000

    .line 86
    .line 87
    .line 88
    :goto_1
    or-long v2, v2, v29

    .line 89
    .line 90
    goto :goto_2

    .line 91
    :cond_1
    const-wide/32 v29, 0x80000

    .line 92
    .line 93
    .line 94
    goto :goto_1

    .line 95
    :cond_2
    :goto_2
    if-eqz v5, :cond_3

    .line 96
    .line 97
    move/from16 v12, v19

    .line 98
    .line 99
    goto :goto_3

    .line 100
    :cond_3
    const/4 v12, 0x0

    .line 101
    :goto_3
    if-eqz v27, :cond_4

    .line 102
    .line 103
    const/16 v29, 0x0

    .line 104
    .line 105
    goto :goto_4

    .line 106
    :cond_4
    move/from16 v29, v21

    .line 107
    .line 108
    :goto_4
    and-long v30, v2, v22

    .line 109
    .line 110
    cmp-long v30, v30, v24

    .line 111
    .line 112
    if-eqz v30, :cond_7

    .line 113
    .line 114
    if-eqz v12, :cond_5

    .line 115
    .line 116
    or-long/2addr v2, v15

    .line 117
    goto :goto_5

    .line 118
    :cond_5
    const-wide/32 v30, 0x200000

    .line 119
    .line 120
    .line 121
    or-long v2, v2, v30

    .line 122
    .line 123
    goto :goto_5

    .line 124
    :cond_6
    move/from16 v28, v5

    .line 125
    .line 126
    move-object/from16 v5, v20

    .line 127
    .line 128
    const/4 v12, 0x0

    .line 129
    const/16 v26, 0x0

    .line 130
    .line 131
    const/16 v27, 0x0

    .line 132
    .line 133
    const/16 v29, 0x0

    .line 134
    .line 135
    :cond_7
    :goto_5
    and-long v30, v2, v17

    .line 136
    .line 137
    cmp-long v30, v30, v24

    .line 138
    .line 139
    if-eqz v30, :cond_8

    .line 140
    .line 141
    if-eqz v9, :cond_8

    .line 142
    .line 143
    invoke-interface {v9}, Lcom/apple/android/music/model/CollectionItemView;->isExplicit()Z

    .line 144
    .line 145
    .line 146
    move-result v30

    .line 147
    invoke-interface {v9}, Lcom/apple/android/music/model/CollectionItemView;->getTitle()Ljava/lang/String;

    .line 148
    .line 149
    .line 150
    move-result-object v31

    .line 151
    goto :goto_6

    .line 152
    :cond_8
    move-object/from16 v31, v20

    .line 153
    .line 154
    const/16 v30, 0x0

    .line 155
    .line 156
    :goto_6
    and-long v32, v2, v13

    .line 157
    .line 158
    cmp-long v32, v32, v24

    .line 159
    .line 160
    if-eqz v32, :cond_9

    .line 161
    .line 162
    if-eqz v9, :cond_9

    .line 163
    .line 164
    invoke-interface {v9}, Lcom/apple/android/music/model/CollectionItemView;->getImageUrl()Ljava/lang/String;

    .line 165
    .line 166
    .line 167
    move-result-object v20

    .line 168
    invoke-interface {v9}, Lcom/apple/android/music/model/CollectionItemView;->getImageUrls()[Ljava/lang/String;

    .line 169
    .line 170
    .line 171
    move-result-object v32

    .line 172
    move/from16 v35, v30

    .line 173
    .line 174
    move-object/from16 v34, v31

    .line 175
    .line 176
    move-object/from16 v42, v20

    .line 177
    .line 178
    move-object/from16 v20, v5

    .line 179
    .line 180
    move/from16 v5, v28

    .line 181
    .line 182
    move-wide/from16 v43, v15

    .line 183
    .line 184
    move/from16 v16, v8

    .line 185
    .line 186
    move-object/from16 v8, v42

    .line 187
    .line 188
    move/from16 v15, v29

    .line 189
    .line 190
    move-wide/from16 v28, v43

    .line 191
    .line 192
    :goto_7
    move-wide/from16 v42, v13

    .line 193
    .line 194
    move/from16 v13, v26

    .line 195
    .line 196
    move/from16 v14, v27

    .line 197
    .line 198
    move-wide/from16 v26, v42

    .line 199
    .line 200
    goto :goto_8

    .line 201
    :cond_9
    move-object/from16 v32, v20

    .line 202
    .line 203
    move/from16 v35, v30

    .line 204
    .line 205
    move-object/from16 v34, v31

    .line 206
    .line 207
    move-object/from16 v20, v5

    .line 208
    .line 209
    move/from16 v5, v28

    .line 210
    .line 211
    move-wide/from16 v42, v15

    .line 212
    .line 213
    move/from16 v16, v8

    .line 214
    .line 215
    move-object/from16 v8, v32

    .line 216
    .line 217
    move/from16 v15, v29

    .line 218
    .line 219
    move-wide/from16 v28, v42

    .line 220
    .line 221
    goto :goto_7

    .line 222
    :cond_a
    move-wide/from16 v26, v13

    .line 223
    .line 224
    move-wide/from16 v28, v15

    .line 225
    .line 226
    move-object/from16 v32, v20

    .line 227
    .line 228
    move-object/from16 v34, v32

    .line 229
    .line 230
    const/4 v12, 0x0

    .line 231
    const/4 v13, 0x0

    .line 232
    const/4 v14, 0x0

    .line 233
    const/4 v15, 0x0

    .line 234
    const/16 v35, 0x0

    .line 235
    .line 236
    move/from16 v16, v8

    .line 237
    .line 238
    move-object/from16 v8, v34

    .line 239
    .line 240
    :goto_8
    const-wide/16 v30, 0x4008

    .line 241
    .line 242
    and-long v36, v2, v30

    .line 243
    .line 244
    cmp-long v33, v36, v24

    .line 245
    .line 246
    if-eqz v33, :cond_e

    .line 247
    .line 248
    if-eqz v33, :cond_c

    .line 249
    .line 250
    if-eqz v6, :cond_b

    .line 251
    .line 252
    const-wide/32 v36, 0x40000000

    .line 253
    .line 254
    .line 255
    :goto_9
    or-long v2, v2, v36

    .line 256
    .line 257
    goto :goto_a

    .line 258
    :cond_b
    const-wide/32 v36, 0x20000000

    .line 259
    .line 260
    .line 261
    goto :goto_9

    .line 262
    :cond_c
    :goto_a
    if-eqz v6, :cond_d

    .line 263
    .line 264
    const/16 v33, 0x0

    .line 265
    .line 266
    goto :goto_b

    .line 267
    :cond_d
    move/from16 v33, v21

    .line 268
    .line 269
    :goto_b
    move/from16 v38, v33

    .line 270
    .line 271
    goto :goto_c

    .line 272
    :cond_e
    const/16 v38, 0x0

    .line 273
    .line 274
    :goto_c
    and-long v28, v2, v28

    .line 275
    .line 276
    cmp-long v28, v28, v24

    .line 277
    .line 278
    if-eqz v28, :cond_10

    .line 279
    .line 280
    if-eqz v20, :cond_f

    .line 281
    .line 282
    invoke-interface/range {v20 .. v20}, Ljava/util/Collection;->size()I

    .line 283
    .line 284
    .line 285
    move-result v20

    .line 286
    goto :goto_d

    .line 287
    :cond_f
    const/16 v20, 0x0

    .line 288
    .line 289
    :goto_d
    if-lez v20, :cond_10

    .line 290
    .line 291
    move/from16 v20, v19

    .line 292
    .line 293
    goto :goto_e

    .line 294
    :cond_10
    const/16 v20, 0x0

    .line 295
    .line 296
    :goto_e
    and-long v28, v2, v22

    .line 297
    .line 298
    cmp-long v28, v28, v24

    .line 299
    .line 300
    if-eqz v28, :cond_1a

    .line 301
    .line 302
    if-eqz v12, :cond_11

    .line 303
    .line 304
    goto :goto_f

    .line 305
    :cond_11
    const/16 v20, 0x0

    .line 306
    .line 307
    :goto_f
    if-eqz v28, :cond_13

    .line 308
    .line 309
    if-eqz v20, :cond_12

    .line 310
    .line 311
    const-wide/32 v28, 0x1010000

    .line 312
    .line 313
    .line 314
    :goto_10
    or-long v2, v2, v28

    .line 315
    .line 316
    goto :goto_11

    .line 317
    :cond_12
    const-wide/32 v28, 0x808000

    .line 318
    .line 319
    .line 320
    goto :goto_10

    .line 321
    :cond_13
    :goto_11
    if-eqz v20, :cond_14

    .line 322
    .line 323
    move/from16 v12, v21

    .line 324
    .line 325
    goto :goto_12

    .line 326
    :cond_14
    const/4 v12, 0x0

    .line 327
    :goto_12
    if-eqz v20, :cond_15

    .line 328
    .line 329
    const/16 v20, 0x0

    .line 330
    .line 331
    goto :goto_13

    .line 332
    :cond_15
    move/from16 v20, v21

    .line 333
    .line 334
    :goto_13
    if-nez v20, :cond_16

    .line 335
    .line 336
    goto :goto_14

    .line 337
    :cond_16
    const/16 v19, 0x0

    .line 338
    .line 339
    :goto_14
    and-long v28, v2, v22

    .line 340
    .line 341
    cmp-long v28, v28, v24

    .line 342
    .line 343
    if-eqz v28, :cond_18

    .line 344
    .line 345
    if-eqz v19, :cond_17

    .line 346
    .line 347
    const-wide/32 v28, 0x4040000

    .line 348
    .line 349
    .line 350
    :goto_15
    or-long v2, v2, v28

    .line 351
    .line 352
    goto :goto_16

    .line 353
    :cond_17
    const-wide/32 v28, 0x2020000

    .line 354
    .line 355
    .line 356
    goto :goto_15

    .line 357
    :cond_18
    :goto_16
    if-eqz v19, :cond_19

    .line 358
    .line 359
    const/16 v28, 0x0

    .line 360
    .line 361
    goto :goto_17

    .line 362
    :cond_19
    move/from16 v28, v21

    .line 363
    .line 364
    :goto_17
    move/from16 v39, v20

    .line 365
    .line 366
    move/from16 v40, v28

    .line 367
    .line 368
    goto :goto_18

    .line 369
    :cond_1a
    const/4 v12, 0x0

    .line 370
    const/16 v19, 0x0

    .line 371
    .line 372
    const/16 v39, 0x0

    .line 373
    .line 374
    const/16 v40, 0x0

    .line 375
    .line 376
    :goto_18
    and-long v28, v2, v22

    .line 377
    .line 378
    cmp-long v20, v28, v24

    .line 379
    .line 380
    if-eqz v20, :cond_1f

    .line 381
    .line 382
    if-eqz v19, :cond_1b

    .line 383
    .line 384
    move/from16 v19, v14

    .line 385
    .line 386
    goto :goto_19

    .line 387
    :cond_1b
    const/16 v19, 0x0

    .line 388
    .line 389
    :goto_19
    if-eqz v20, :cond_1d

    .line 390
    .line 391
    if-eqz v19, :cond_1c

    .line 392
    .line 393
    const-wide/32 v28, 0x10000000

    .line 394
    .line 395
    .line 396
    :goto_1a
    or-long v2, v2, v28

    .line 397
    .line 398
    goto :goto_1b

    .line 399
    :cond_1c
    const-wide/32 v28, 0x8000000

    .line 400
    .line 401
    .line 402
    goto :goto_1a

    .line 403
    :cond_1d
    :goto_1b
    if-eqz v19, :cond_1e

    .line 404
    .line 405
    const/16 v21, 0x0

    .line 406
    .line 407
    :cond_1e
    move/from16 v41, v21

    .line 408
    .line 409
    goto :goto_1c

    .line 410
    :cond_1f
    const/16 v41, 0x0

    .line 411
    .line 412
    :goto_1c
    and-long v19, v2, v22

    .line 413
    .line 414
    cmp-long v19, v19, v24

    .line 415
    .line 416
    if-eqz v19, :cond_21

    .line 417
    .line 418
    iget-object v4, v1, Lq8/xd;->X:Lcom/apple/android/music/common/views/CustomTextView;

    .line 419
    .line 420
    invoke-static {v4, v9}, Lq8/G0;->t(Landroid/widget/TextView;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 421
    .line 422
    .line 423
    iget-object v4, v1, Lq8/xd;->h0:Lq8/w0;

    .line 424
    .line 425
    invoke-interface {v4}, Landroidx/databinding/f;->p()Lq8/W2;

    .line 426
    .line 427
    .line 428
    move-result-object v4

    .line 429
    move/from16 v20, v0

    .line 430
    .line 431
    iget-object v0, v1, Lq8/xd;->X:Lcom/apple/android/music/common/views/CustomTextView;

    .line 432
    .line 433
    invoke-interface {v4, v0, v9}, Lq8/w0;->m(Landroid/widget/TextView;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 434
    .line 435
    .line 436
    iget-object v0, v1, Lq8/xd;->h0:Lq8/w0;

    .line 437
    .line 438
    invoke-interface {v0}, Landroidx/databinding/f;->p()Lq8/W2;

    .line 439
    .line 440
    .line 441
    move-result-object v0

    .line 442
    iget-object v4, v1, Lq8/xd;->X:Lcom/apple/android/music/common/views/CustomTextView;

    .line 443
    .line 444
    move-wide/from16 v21, v2

    .line 445
    .line 446
    const/4 v2, 0x0

    .line 447
    invoke-interface {v0, v4, v9, v2}, Lq8/w0;->d(Landroid/widget/TextView;Lcom/apple/android/music/model/CollectionItemView;Z)V

    .line 448
    .line 449
    .line 450
    iget-object v0, v1, Lq8/xd;->Y:Landroid/widget/FrameLayout;

    .line 451
    .line 452
    move/from16 v4, v39

    .line 453
    .line 454
    invoke-virtual {v0, v4}, Landroid/view/View;->setVisibility(I)V

    .line 455
    .line 456
    .line 457
    iget-object v0, v1, Lq8/xd;->Z:Lcom/apple/android/music/common/CustomImageView;

    .line 458
    .line 459
    invoke-virtual {v0, v5}, Lcom/apple/android/music/common/CustomImageView;->setAspectRatio(F)V

    .line 460
    .line 461
    .line 462
    iget-object v0, v1, Lq8/xd;->a0:Landroidx/databinding/p;

    .line 463
    .line 464
    invoke-virtual {v0}, Landroidx/databinding/p;->a()Z

    .line 465
    .line 466
    .line 467
    move-result v0

    .line 468
    if-eqz v0, :cond_20

    .line 469
    .line 470
    iget-object v0, v1, Lq8/xd;->a0:Landroidx/databinding/p;

    .line 471
    .line 472
    iget-object v0, v0, Landroidx/databinding/p;->b:Landroidx/databinding/ViewDataBinding;

    .line 473
    .line 474
    const/16 v2, 0x4b

    .line 475
    .line 476
    invoke-virtual {v0, v2, v9}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 477
    .line 478
    .line 479
    :cond_20
    iget-object v0, v1, Lq8/yd;->j0:Landroid/widget/FrameLayout;

    .line 480
    .line 481
    invoke-virtual {v0, v12}, Landroid/view/View;->setVisibility(I)V

    .line 482
    .line 483
    .line 484
    iget-object v0, v1, Lq8/yd;->k0:Lcom/apple/android/music/common/views/ContentArtDancingBarView;

    .line 485
    .line 486
    invoke-virtual {v0, v15}, Landroid/view/View;->setVisibility(I)V

    .line 487
    .line 488
    .line 489
    iget-object v0, v1, Lq8/yd;->k0:Lcom/apple/android/music/common/views/ContentArtDancingBarView;

    .line 490
    .line 491
    invoke-virtual {v0, v5}, Lcom/apple/android/music/common/views/ContentArtDancingBarView;->setAspectRatio(F)V

    .line 492
    .line 493
    .line 494
    iget-object v0, v1, Lq8/yd;->k0:Lcom/apple/android/music/common/views/ContentArtDancingBarView;

    .line 495
    .line 496
    invoke-virtual {v0, v9}, Lcom/apple/android/music/common/views/ContentArtDancingBarView;->setContentItemForDancingBar(Lcom/apple/android/music/model/CollectionItemView;)V

    .line 497
    .line 498
    .line 499
    iget-object v0, v1, Lq8/yd;->k0:Lcom/apple/android/music/common/views/ContentArtDancingBarView;

    .line 500
    .line 501
    invoke-virtual {v0, v14}, Lcom/apple/android/music/common/views/N;->setPlaying(Z)V

    .line 502
    .line 503
    .line 504
    iget-object v0, v1, Lq8/yd;->l0:Lcom/apple/android/music/common/CustomImageView;

    .line 505
    .line 506
    invoke-virtual {v0, v5}, Lcom/apple/android/music/common/CustomImageView;->setAspectRatio(F)V

    .line 507
    .line 508
    .line 509
    iget-object v0, v1, Lq8/yd;->l0:Lcom/apple/android/music/common/CustomImageView;

    .line 510
    .line 511
    move/from16 v4, v40

    .line 512
    .line 513
    invoke-virtual {v0, v4}, Landroid/view/View;->setVisibility(I)V

    .line 514
    .line 515
    .line 516
    iget-object v0, v1, Lq8/yd;->m0:Lcom/apple/android/music/common/views/ContentArtDancingBarView;

    .line 517
    .line 518
    move/from16 v2, v41

    .line 519
    .line 520
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 521
    .line 522
    .line 523
    iget-object v0, v1, Lq8/yd;->m0:Lcom/apple/android/music/common/views/ContentArtDancingBarView;

    .line 524
    .line 525
    invoke-virtual {v0, v5}, Lcom/apple/android/music/common/views/ContentArtDancingBarView;->setAspectRatio(F)V

    .line 526
    .line 527
    .line 528
    iget-object v0, v1, Lq8/yd;->m0:Lcom/apple/android/music/common/views/ContentArtDancingBarView;

    .line 529
    .line 530
    invoke-virtual {v0, v9}, Lcom/apple/android/music/common/views/ContentArtDancingBarView;->setContentItemForDancingBar(Lcom/apple/android/music/model/CollectionItemView;)V

    .line 531
    .line 532
    .line 533
    iget-object v0, v1, Lq8/yd;->m0:Lcom/apple/android/music/common/views/ContentArtDancingBarView;

    .line 534
    .line 535
    invoke-virtual {v0, v14}, Lcom/apple/android/music/common/views/N;->setPlaying(Z)V

    .line 536
    .line 537
    .line 538
    iget-object v0, v1, Lq8/yd;->n0:Lcom/apple/android/music/social/views/SocialBadgeView;

    .line 539
    .line 540
    invoke-virtual {v0, v9}, Lcom/apple/android/music/social/views/SocialBadgeView;->setBadgeContentItem(Lcom/apple/android/music/model/CollectionItemView;)V

    .line 541
    .line 542
    .line 543
    iget-object v0, v1, Lq8/yd;->n0:Lcom/apple/android/music/social/views/SocialBadgeView;

    .line 544
    .line 545
    invoke-virtual {v0, v4}, Landroid/view/View;->setVisibility(I)V

    .line 546
    .line 547
    .line 548
    iget-object v0, v1, Lq8/yd;->o0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 549
    .line 550
    invoke-virtual {v0, v13}, Landroid/widget/TextView;->setMaxLines(I)V

    .line 551
    .line 552
    .line 553
    iget-object v0, v1, Lq8/xd;->h0:Lq8/w0;

    .line 554
    .line 555
    invoke-interface {v0}, Landroidx/databinding/f;->p()Lq8/W2;

    .line 556
    .line 557
    .line 558
    move-result-object v0

    .line 559
    iget-object v2, v1, Lq8/yd;->o0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 560
    .line 561
    invoke-interface {v0, v2, v9}, Lq8/w0;->s(Landroid/widget/TextView;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 562
    .line 563
    .line 564
    iget-object v0, v1, Lq8/yd;->o0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 565
    .line 566
    invoke-static {v0, v9}, Lq8/G0;->t(Landroid/widget/TextView;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 567
    .line 568
    .line 569
    goto :goto_1d

    .line 570
    :cond_21
    move/from16 v20, v0

    .line 571
    .line 572
    move-wide/from16 v21, v2

    .line 573
    .line 574
    :goto_1d
    and-long v2, v21, v26

    .line 575
    .line 576
    cmp-long v0, v2, v24

    .line 577
    .line 578
    if-eqz v0, :cond_22

    .line 579
    .line 580
    move v0, v6

    .line 581
    iget-object v6, v1, Lq8/xd;->h0:Lq8/w0;

    .line 582
    .line 583
    move v2, v7

    .line 584
    iget-object v7, v1, Lq8/xd;->Z:Lcom/apple/android/music/common/CustomImageView;

    .line 585
    .line 586
    const/4 v13, 0x0

    .line 587
    const/4 v14, 0x0

    .line 588
    move v3, v10

    .line 589
    const/4 v10, 0x0

    .line 590
    move-object v4, v11

    .line 591
    const/4 v11, 0x0

    .line 592
    const/4 v15, 0x0

    .line 593
    move/from16 v5, v16

    .line 594
    .line 595
    const/16 v16, 0x0

    .line 596
    .line 597
    move-object/from16 v12, v32

    .line 598
    .line 599
    invoke-static/range {v6 .. v16}, Lq8/G0;->m(Lq8/w0;Landroid/view/View;Ljava/lang/String;Lcom/apple/android/music/model/CollectionItemView;Lj7/a;Lcom/apple/android/music/i0;[Ljava/lang/String;Ljava/lang/Integer;Lq8/G0$c;FLcom/apple/android/music/model/ArtworkVariantType;)V

    .line 600
    .line 601
    .line 602
    iget-object v6, v1, Lq8/xd;->h0:Lq8/w0;

    .line 603
    .line 604
    iget-object v7, v1, Lq8/yd;->l0:Lcom/apple/android/music/common/CustomImageView;

    .line 605
    .line 606
    invoke-static/range {v6 .. v16}, Lq8/G0;->m(Lq8/w0;Landroid/view/View;Ljava/lang/String;Lcom/apple/android/music/model/CollectionItemView;Lj7/a;Lcom/apple/android/music/i0;[Ljava/lang/String;Ljava/lang/Integer;Lq8/G0$c;FLcom/apple/android/music/model/ArtworkVariantType;)V

    .line 607
    .line 608
    .line 609
    goto :goto_1e

    .line 610
    :cond_22
    move v0, v6

    .line 611
    move v2, v7

    .line 612
    move v3, v10

    .line 613
    move-object v4, v11

    .line 614
    move/from16 v5, v16

    .line 615
    .line 616
    :goto_1e
    const-wide/16 v6, 0x4100

    .line 617
    .line 618
    and-long v6, v21, v6

    .line 619
    .line 620
    cmp-long v6, v6, v24

    .line 621
    .line 622
    if-eqz v6, :cond_23

    .line 623
    .line 624
    iget-object v6, v1, Lq8/xd;->a0:Landroidx/databinding/p;

    .line 625
    .line 626
    invoke-virtual {v6}, Landroidx/databinding/p;->a()Z

    .line 627
    .line 628
    .line 629
    move-result v6

    .line 630
    if-eqz v6, :cond_23

    .line 631
    .line 632
    iget-object v6, v1, Lq8/xd;->a0:Landroidx/databinding/p;

    .line 633
    .line 634
    iget-object v6, v6, Landroidx/databinding/p;->b:Landroidx/databinding/ViewDataBinding;

    .line 635
    .line 636
    const/16 v7, 0x5f

    .line 637
    .line 638
    invoke-virtual {v6, v7, v4}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 639
    .line 640
    .line 641
    :cond_23
    and-long v6, v21, v30

    .line 642
    .line 643
    cmp-long v4, v6, v24

    .line 644
    .line 645
    if-eqz v4, :cond_25

    .line 646
    .line 647
    iget-object v4, v1, Lq8/xd;->a0:Landroidx/databinding/p;

    .line 648
    .line 649
    invoke-virtual {v4}, Landroidx/databinding/p;->a()Z

    .line 650
    .line 651
    .line 652
    move-result v4

    .line 653
    if-eqz v4, :cond_24

    .line 654
    .line 655
    iget-object v4, v1, Lq8/xd;->a0:Landroidx/databinding/p;

    .line 656
    .line 657
    iget-object v4, v4, Landroidx/databinding/p;->b:Landroidx/databinding/ViewDataBinding;

    .line 658
    .line 659
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 660
    .line 661
    .line 662
    move-result-object v0

    .line 663
    const/16 v6, 0xdb

    .line 664
    .line 665
    invoke-virtual {v4, v6, v0}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 666
    .line 667
    .line 668
    :cond_24
    iget-object v0, v1, Lq8/xd;->a0:Landroidx/databinding/p;

    .line 669
    .line 670
    invoke-virtual {v0}, Landroidx/databinding/p;->a()Z

    .line 671
    .line 672
    .line 673
    move-result v0

    .line 674
    if-nez v0, :cond_25

    .line 675
    .line 676
    iget-object v0, v1, Lq8/xd;->a0:Landroidx/databinding/p;

    .line 677
    .line 678
    iget-object v0, v0, Landroidx/databinding/p;->a:Landroid/view/ViewStub;

    .line 679
    .line 680
    move/from16 v4, v38

    .line 681
    .line 682
    invoke-virtual {v0, v4}, Landroid/view/ViewStub;->setVisibility(I)V

    .line 683
    .line 684
    .line 685
    :cond_25
    const-wide/16 v6, 0x4004

    .line 686
    .line 687
    and-long v6, v21, v6

    .line 688
    .line 689
    cmp-long v0, v6, v24

    .line 690
    .line 691
    if-eqz v0, :cond_26

    .line 692
    .line 693
    iget-object v0, v1, Lq8/xd;->a0:Landroidx/databinding/p;

    .line 694
    .line 695
    invoke-virtual {v0}, Landroidx/databinding/p;->a()Z

    .line 696
    .line 697
    .line 698
    move-result v0

    .line 699
    if-eqz v0, :cond_26

    .line 700
    .line 701
    iget-object v0, v1, Lq8/xd;->a0:Landroidx/databinding/p;

    .line 702
    .line 703
    iget-object v0, v0, Landroidx/databinding/p;->b:Landroidx/databinding/ViewDataBinding;

    .line 704
    .line 705
    invoke-static/range {v20 .. v20}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 706
    .line 707
    .line 708
    move-result-object v4

    .line 709
    const/16 v6, 0xce

    .line 710
    .line 711
    invoke-virtual {v0, v6, v4}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 712
    .line 713
    .line 714
    :cond_26
    const-wide/16 v6, 0x4010

    .line 715
    .line 716
    and-long v6, v21, v6

    .line 717
    .line 718
    cmp-long v0, v6, v24

    .line 719
    .line 720
    if-eqz v0, :cond_27

    .line 721
    .line 722
    iget-object v0, v1, Lq8/xd;->a0:Landroidx/databinding/p;

    .line 723
    .line 724
    invoke-virtual {v0}, Landroidx/databinding/p;->a()Z

    .line 725
    .line 726
    .line 727
    move-result v0

    .line 728
    if-eqz v0, :cond_27

    .line 729
    .line 730
    iget-object v0, v1, Lq8/xd;->a0:Landroidx/databinding/p;

    .line 731
    .line 732
    iget-object v0, v0, Landroidx/databinding/p;->b:Landroidx/databinding/ViewDataBinding;

    .line 733
    .line 734
    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 735
    .line 736
    .line 737
    move-result-object v2

    .line 738
    const/16 v4, 0xd

    .line 739
    .line 740
    invoke-virtual {v0, v4, v2}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 741
    .line 742
    .line 743
    :cond_27
    const-wide/16 v6, 0x4020

    .line 744
    .line 745
    and-long v6, v21, v6

    .line 746
    .line 747
    cmp-long v0, v6, v24

    .line 748
    .line 749
    if-eqz v0, :cond_28

    .line 750
    .line 751
    iget-object v0, v1, Lq8/xd;->a0:Landroidx/databinding/p;

    .line 752
    .line 753
    invoke-virtual {v0}, Landroidx/databinding/p;->a()Z

    .line 754
    .line 755
    .line 756
    move-result v0

    .line 757
    if-eqz v0, :cond_28

    .line 758
    .line 759
    iget-object v0, v1, Lq8/xd;->a0:Landroidx/databinding/p;

    .line 760
    .line 761
    iget-object v0, v0, Landroidx/databinding/p;->b:Landroidx/databinding/ViewDataBinding;

    .line 762
    .line 763
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 764
    .line 765
    .line 766
    move-result-object v2

    .line 767
    const/16 v4, 0x4c

    .line 768
    .line 769
    invoke-virtual {v0, v4, v2}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 770
    .line 771
    .line 772
    :cond_28
    const-wide/16 v4, 0x4040

    .line 773
    .line 774
    and-long v4, v21, v4

    .line 775
    .line 776
    cmp-long v0, v4, v24

    .line 777
    .line 778
    if-eqz v0, :cond_29

    .line 779
    .line 780
    iget-object v0, v1, Lq8/xd;->a0:Landroidx/databinding/p;

    .line 781
    .line 782
    invoke-virtual {v0}, Landroidx/databinding/p;->a()Z

    .line 783
    .line 784
    .line 785
    move-result v0

    .line 786
    if-eqz v0, :cond_29

    .line 787
    .line 788
    iget-object v0, v1, Lq8/xd;->a0:Landroidx/databinding/p;

    .line 789
    .line 790
    iget-object v0, v0, Landroidx/databinding/p;->b:Landroidx/databinding/ViewDataBinding;

    .line 791
    .line 792
    invoke-static {v3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 793
    .line 794
    .line 795
    move-result-object v2

    .line 796
    const/16 v3, 0xe9

    .line 797
    .line 798
    invoke-virtual {v0, v3, v2}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 799
    .line 800
    .line 801
    :cond_29
    const-wide/16 v2, 0x4801

    .line 802
    .line 803
    and-long v2, v21, v2

    .line 804
    .line 805
    cmp-long v0, v2, v24

    .line 806
    .line 807
    if-eqz v0, :cond_2a

    .line 808
    .line 809
    iget-object v0, v1, Lq8/yd;->o0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 810
    .line 811
    move-object/from16 v2, v34

    .line 812
    .line 813
    invoke-static {v0, v2}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 814
    .line 815
    .line 816
    goto :goto_1f

    .line 817
    :cond_2a
    move-object/from16 v2, v34

    .line 818
    .line 819
    :goto_1f
    and-long v3, v21, v17

    .line 820
    .line 821
    cmp-long v0, v3, v24

    .line 822
    .line 823
    if-eqz v0, :cond_2b

    .line 824
    .line 825
    iget-object v0, v1, Lq8/yd;->o0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 826
    .line 827
    move/from16 v4, v35

    .line 828
    .line 829
    invoke-static {v0, v4, v2}, Lq8/T1;->b(Lcom/apple/android/music/common/views/CustomTextView;ZLjava/lang/CharSequence;)V

    .line 830
    .line 831
    .line 832
    :cond_2b
    iget-object v0, v1, Lq8/xd;->a0:Landroidx/databinding/p;

    .line 833
    .line 834
    iget-object v0, v0, Landroidx/databinding/p;->b:Landroidx/databinding/ViewDataBinding;

    .line 835
    .line 836
    if-eqz v0, :cond_2c

    .line 837
    .line 838
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->m()V

    .line 839
    .line 840
    .line 841
    :cond_2c
    return-void

    .line 842
    :catchall_0
    move-exception v0

    .line 843
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 844
    throw v0
.end method

.method public final o0(Z)V
    .locals 4

    .line 1
    iput-boolean p1, p0, Lq8/xd;->g0:Z

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/yd;->p0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x10

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/yd;->p0:J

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
    iput-object p1, p0, Lq8/xd;->h0:Lq8/w0;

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
    iput-object p1, p0, Lq8/xd;->b0:Lcom/apple/android/music/model/CollectionItemView;

    .line 6
    .line 7
    monitor-enter p0

    .line 8
    :try_start_0
    iget-wide v0, p0, Lq8/yd;->p0:J

    .line 9
    .line 10
    const-wide/16 v2, 0x1

    .line 11
    .line 12
    or-long/2addr v0, v2

    .line 13
    iput-wide v0, p0, Lq8/yd;->p0:J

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
    iput-object p1, p0, Lq8/xd;->c0:Lcom/apple/android/music/common/R0;

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/yd;->p0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x100

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/yd;->p0:J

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
    iput-boolean p1, p0, Lq8/xd;->i0:Z

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/yd;->p0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x4

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/yd;->p0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    const/16 p1, 0xce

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
    iput p1, p0, Lq8/xd;->d0:I

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/yd;->p0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x20

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/yd;->p0:J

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
    iput-boolean p1, p0, Lq8/xd;->f0:Z

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/yd;->p0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x8

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/yd;->p0:J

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

.method public final u0(Z)V
    .locals 4

    .line 1
    iput-boolean p1, p0, Lq8/xd;->e0:Z

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/yd;->p0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x40

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/yd;->p0:J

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
    iget-wide v0, p0, Lq8/yd;->p0:J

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
    const-wide/16 v0, 0x4000

    .line 3
    .line 4
    :try_start_0
    iput-wide v0, p0, Lq8/yd;->p0:J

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
