.class public final Lq8/ee;
.super Lq8/de;
.source "MusicApp"

# interfaces
.implements LU8/c$a;
.implements LU8/b$a;


# static fields
.field public static final n0:Landroidx/databinding/ViewDataBinding$f;

.field public static final o0:Landroid/util/SparseIntArray;


# instance fields
.field public final i0:Lq8/Oc;

.field public final j0:LU8/c;

.field public final k0:LU8/b;

.field public final l0:LU8/b;

.field public m0:J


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
    sput-object v0, Lq8/ee;->n0:Landroidx/databinding/ViewDataBinding$f;

    .line 9
    .line 10
    const-string v1, "shows_bookmark_bar"

    .line 11
    .line 12
    filled-new-array {v1}, [Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    const/16 v2, 0x8

    .line 17
    .line 18
    filled-new-array {v2}, [I

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    const v3, 0x7f0d072d

    .line 23
    .line 24
    .line 25
    filled-new-array {v3}, [I

    .line 26
    .line 27
    .line 28
    move-result-object v3

    .line 29
    const/4 v4, 0x2

    .line 30
    invoke-virtual {v0, v4, v1, v2, v3}, Landroidx/databinding/ViewDataBinding$f;->a(I[Ljava/lang/String;[I[I)V

    .line 31
    .line 32
    .line 33
    new-instance v0, Landroid/util/SparseIntArray;

    .line 34
    .line 35
    invoke-direct {v0}, Landroid/util/SparseIntArray;-><init>()V

    .line 36
    .line 37
    .line 38
    sput-object v0, Lq8/ee;->o0:Landroid/util/SparseIntArray;

    .line 39
    .line 40
    const v1, 0x7f0a016f

    .line 41
    .line 42
    .line 43
    const/16 v2, 0x9

    .line 44
    .line 45
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 46
    .line 47
    .line 48
    return-void
.end method

.method public constructor <init>(Landroidx/databinding/f;Landroid/view/View;)V
    .locals 15

    .line 1
    move-object/from16 v2, p2

    .line 2
    .line 3
    sget-object v0, Lq8/ee;->n0:Landroidx/databinding/ViewDataBinding$f;

    .line 4
    .line 5
    sget-object v1, Lq8/ee;->o0:Landroid/util/SparseIntArray;

    .line 6
    .line 7
    const/16 v3, 0xa

    .line 8
    .line 9
    move-object/from16 v4, p1

    .line 10
    .line 11
    invoke-static {v4, v2, v3, v0, v1}, Landroidx/databinding/ViewDataBinding;->C(Landroidx/databinding/f;Landroid/view/View;ILandroidx/databinding/ViewDataBinding$f;Landroid/util/SparseIntArray;)[Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v11

    .line 15
    const/16 v0, 0x9

    .line 16
    .line 17
    aget-object v0, v11, v0

    .line 18
    .line 19
    check-cast v0, Landroid/widget/ImageView;

    .line 20
    .line 21
    const/4 v12, 0x1

    .line 22
    aget-object v0, v11, v12

    .line 23
    .line 24
    move-object v3, v0

    .line 25
    check-cast v3, Landroid/view/View;

    .line 26
    .line 27
    const/4 v0, 0x7

    .line 28
    aget-object v0, v11, v0

    .line 29
    .line 30
    check-cast v0, Lcom/apple/android/music/common/views/CustomTextView;

    .line 31
    .line 32
    const/4 v1, 0x6

    .line 33
    aget-object v1, v11, v1

    .line 34
    .line 35
    move-object v5, v1

    .line 36
    check-cast v5, Lcom/apple/android/music/common/views/CustomTextView;

    .line 37
    .line 38
    const/4 v1, 0x5

    .line 39
    aget-object v1, v11, v1

    .line 40
    .line 41
    move-object v6, v1

    .line 42
    check-cast v6, Lcom/apple/android/music/common/views/CustomTextView;

    .line 43
    .line 44
    const/4 v13, 0x2

    .line 45
    aget-object v1, v11, v13

    .line 46
    .line 47
    move-object v7, v1

    .line 48
    check-cast v7, Landroid/widget/FrameLayout;

    .line 49
    .line 50
    const/4 v1, 0x4

    .line 51
    aget-object v1, v11, v1

    .line 52
    .line 53
    move-object v8, v1

    .line 54
    check-cast v8, Landroid/widget/ImageView;

    .line 55
    .line 56
    const/4 v14, 0x3

    .line 57
    aget-object v1, v11, v14

    .line 58
    .line 59
    move-object v9, v1

    .line 60
    check-cast v9, Lcom/apple/android/music/common/CustomImageView;

    .line 61
    .line 62
    const/4 v1, 0x0

    .line 63
    aget-object v1, v11, v1

    .line 64
    .line 65
    move-object v10, v1

    .line 66
    check-cast v10, Landroid/widget/LinearLayout;

    .line 67
    .line 68
    move-object v1, v4

    .line 69
    move-object v4, v0

    .line 70
    move-object v0, p0

    .line 71
    invoke-direct/range {v0 .. v10}, Lq8/de;-><init>(Landroidx/databinding/f;Landroid/view/View;Landroid/view/View;Lcom/apple/android/music/common/views/CustomTextView;Lcom/apple/android/music/common/views/CustomTextView;Lcom/apple/android/music/common/views/CustomTextView;Landroid/widget/FrameLayout;Landroid/widget/ImageView;Lcom/apple/android/music/common/CustomImageView;Landroid/widget/LinearLayout;)V

    .line 72
    .line 73
    .line 74
    const-wide/16 v3, -0x1

    .line 75
    .line 76
    iput-wide v3, p0, Lq8/ee;->m0:J

    .line 77
    .line 78
    const-class v1, Lq8/w0;

    .line 79
    .line 80
    invoke-virtual {p0, v1}, Landroidx/databinding/ViewDataBinding;->k(Ljava/lang/Class;)V

    .line 81
    .line 82
    .line 83
    iget-object v1, p0, Lq8/de;->X:Landroid/view/View;

    .line 84
    .line 85
    const/4 v3, 0x0

    .line 86
    invoke-virtual {v1, v3}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 87
    .line 88
    .line 89
    iget-object v1, p0, Lq8/de;->Y:Lcom/apple/android/music/common/views/CustomTextView;

    .line 90
    .line 91
    invoke-virtual {v1, v3}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 92
    .line 93
    .line 94
    iget-object v1, p0, Lq8/de;->Z:Lcom/apple/android/music/common/views/CustomTextView;

    .line 95
    .line 96
    invoke-virtual {v1, v3}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 97
    .line 98
    .line 99
    iget-object v1, p0, Lq8/de;->a0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 100
    .line 101
    invoke-virtual {v1, v3}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 102
    .line 103
    .line 104
    iget-object v1, p0, Lq8/de;->b0:Landroid/widget/FrameLayout;

    .line 105
    .line 106
    invoke-virtual {v1, v3}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 107
    .line 108
    .line 109
    iget-object v1, p0, Lq8/de;->c0:Landroid/widget/ImageView;

    .line 110
    .line 111
    invoke-virtual {v1, v3}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 112
    .line 113
    .line 114
    iget-object v1, p0, Lq8/de;->d0:Lcom/apple/android/music/common/CustomImageView;

    .line 115
    .line 116
    invoke-virtual {v1, v3}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 117
    .line 118
    .line 119
    const/16 v1, 0x8

    .line 120
    .line 121
    aget-object v1, v11, v1

    .line 122
    .line 123
    check-cast v1, Lq8/Oc;

    .line 124
    .line 125
    iput-object v1, p0, Lq8/ee;->i0:Lq8/Oc;

    .line 126
    .line 127
    if-eqz v1, :cond_0

    .line 128
    .line 129
    iput-object p0, v1, Landroidx/databinding/ViewDataBinding;->l:Landroidx/databinding/ViewDataBinding;

    .line 130
    .line 131
    :cond_0
    iget-object v1, p0, Lq8/de;->e0:Landroid/widget/LinearLayout;

    .line 132
    .line 133
    invoke-virtual {v1, v3}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 134
    .line 135
    .line 136
    const v1, 0x7f0a02dc

    .line 137
    .line 138
    .line 139
    invoke-virtual {v2, v1, p0}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 140
    .line 141
    .line 142
    new-instance v1, LU8/c;

    .line 143
    .line 144
    invoke-direct {v1, p0, v13}, LU8/c;-><init>(LU8/c$a;I)V

    .line 145
    .line 146
    .line 147
    iput-object v1, p0, Lq8/ee;->j0:LU8/c;

    .line 148
    .line 149
    new-instance v1, LU8/b;

    .line 150
    .line 151
    invoke-direct {v1, p0, v12}, LU8/b;-><init>(LU8/b$a;I)V

    .line 152
    .line 153
    .line 154
    iput-object v1, p0, Lq8/ee;->k0:LU8/b;

    .line 155
    .line 156
    new-instance v1, LU8/b;

    .line 157
    .line 158
    invoke-direct {v1, p0, v14}, LU8/b;-><init>(LU8/b$a;I)V

    .line 159
    .line 160
    .line 161
    iput-object v1, p0, Lq8/ee;->l0:LU8/b;

    .line 162
    .line 163
    invoke-virtual {p0}, Lq8/ee;->x()V

    .line 164
    .line 165
    .line 166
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
    check-cast p3, Lcom/apple/android/music/model/TvEpisode;

    .line 5
    .line 6
    if-nez p2, :cond_1

    .line 7
    .line 8
    monitor-enter p0

    .line 9
    :try_start_0
    iget-wide p1, p0, Lq8/ee;->m0:J

    .line 10
    .line 11
    const-wide/16 v0, 0x1

    .line 12
    .line 13
    or-long/2addr p1, v0

    .line 14
    iput-wide p1, p0, Lq8/ee;->m0:J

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
    iget-object p2, p0, Lq8/de;->f0:Lcom/apple/android/music/common/R0;

    .line 9
    .line 10
    iget-object p0, p0, Lq8/de;->g0:Lcom/apple/android/music/model/TvEpisode;

    .line 11
    .line 12
    if-eqz p2, :cond_2

    .line 13
    .line 14
    invoke-interface {p2, p1, p0}, Lcom/apple/android/music/common/R0;->b(Landroid/view/View;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 15
    .line 16
    .line 17
    return-void

    .line 18
    :cond_1
    iget-object p2, p0, Lq8/de;->f0:Lcom/apple/android/music/common/R0;

    .line 19
    .line 20
    iget v0, p0, Lq8/de;->h0:I

    .line 21
    .line 22
    iget-object p0, p0, Lq8/de;->g0:Lcom/apple/android/music/model/TvEpisode;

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
    iget-object v0, p0, Lq8/de;->f0:Lcom/apple/android/music/common/R0;

    .line 2
    .line 3
    iget v1, p0, Lq8/de;->h0:I

    .line 4
    .line 5
    iget-object p0, p0, Lq8/de;->g0:Lcom/apple/android/music/model/TvEpisode;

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
    const/16 v1, 0x150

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
    iput p1, p0, Lq8/de;->h0:I

    .line 13
    .line 14
    monitor-enter p0

    .line 15
    :try_start_0
    iget-wide p1, p0, Lq8/ee;->m0:J

    .line 16
    .line 17
    const-wide/16 v2, 0x2

    .line 18
    .line 19
    or-long/2addr p1, v2

    .line 20
    iput-wide p1, p0, Lq8/ee;->m0:J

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
    check-cast p2, Lcom/apple/android/music/model/TvEpisode;

    .line 39
    .line 40
    invoke-virtual {p0, v1, p2}, Landroidx/databinding/ViewDataBinding;->n0(ILandroidx/databinding/h;)V

    .line 41
    .line 42
    .line 43
    iput-object p2, p0, Lq8/de;->g0:Lcom/apple/android/music/model/TvEpisode;

    .line 44
    .line 45
    monitor-enter p0

    .line 46
    :try_start_2
    iget-wide p1, p0, Lq8/ee;->m0:J

    .line 47
    .line 48
    const-wide/16 v3, 0x1

    .line 49
    .line 50
    or-long/2addr p1, v3

    .line 51
    iput-wide p1, p0, Lq8/ee;->m0:J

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
    const/16 v2, 0x5f

    .line 65
    .line 66
    if-ne v2, p1, :cond_2

    .line 67
    .line 68
    check-cast p2, Lcom/apple/android/music/common/R0;

    .line 69
    .line 70
    iput-object p2, p0, Lq8/de;->f0:Lcom/apple/android/music/common/R0;

    .line 71
    .line 72
    monitor-enter p0

    .line 73
    :try_start_4
    iget-wide p1, p0, Lq8/ee;->m0:J

    .line 74
    .line 75
    const-wide/16 v3, 0x4

    .line 76
    .line 77
    or-long/2addr p1, v3

    .line 78
    iput-wide p1, p0, Lq8/ee;->m0:J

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
    return v0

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
    return v1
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
    iget-wide v2, v1, Lq8/ee;->m0:J

    .line 5
    .line 6
    const-wide/16 v4, 0x0

    .line 7
    .line 8
    iput-wide v4, v1, Lq8/ee;->m0:J

    .line 9
    .line 10
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    iget v0, v1, Lq8/de;->h0:I

    .line 12
    .line 13
    iget-object v6, v1, Lq8/de;->g0:Lcom/apple/android/music/model/TvEpisode;

    .line 14
    .line 15
    const-wide/16 v7, 0xb

    .line 16
    .line 17
    and-long v9, v2, v7

    .line 18
    .line 19
    cmp-long v9, v9, v4

    .line 20
    .line 21
    const-wide/16 v10, 0x9

    .line 22
    .line 23
    const/4 v12, 0x0

    .line 24
    const/4 v13, 0x0

    .line 25
    if-eqz v9, :cond_7

    .line 26
    .line 27
    and-long v14, v2, v10

    .line 28
    .line 29
    cmp-long v9, v14, v4

    .line 30
    .line 31
    if-eqz v9, :cond_7

    .line 32
    .line 33
    if-eqz v6, :cond_0

    .line 34
    .line 35
    invoke-virtual {v6}, Lcom/apple/android/music/model/TvEpisode;->getDescription()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v14

    .line 39
    invoke-virtual {v6}, Lcom/apple/android/music/model/TvEpisode;->getTitle()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v15

    .line 43
    invoke-virtual {v6}, Lcom/apple/android/music/model/TvEpisode;->getSecondarySubTitle()Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v16

    .line 47
    invoke-virtual {v6}, Lcom/apple/android/music/model/TvEpisode;->getImageUrl()Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v17

    .line 51
    goto :goto_0

    .line 52
    :cond_0
    move-object v14, v13

    .line 53
    move-object v15, v14

    .line 54
    move-object/from16 v16, v15

    .line 55
    .line 56
    move-object/from16 v17, v16

    .line 57
    .line 58
    :goto_0
    const/16 v18, 0x1

    .line 59
    .line 60
    if-nez v14, :cond_1

    .line 61
    .line 62
    move/from16 v19, v18

    .line 63
    .line 64
    goto :goto_1

    .line 65
    :cond_1
    move/from16 v19, v12

    .line 66
    .line 67
    :goto_1
    if-nez v16, :cond_2

    .line 68
    .line 69
    move/from16 v12, v18

    .line 70
    .line 71
    :cond_2
    if-eqz v9, :cond_4

    .line 72
    .line 73
    if-eqz v19, :cond_3

    .line 74
    .line 75
    const-wide/16 v20, 0x20

    .line 76
    .line 77
    :goto_2
    or-long v2, v2, v20

    .line 78
    .line 79
    goto :goto_3

    .line 80
    :cond_3
    const-wide/16 v20, 0x10

    .line 81
    .line 82
    goto :goto_2

    .line 83
    :cond_4
    :goto_3
    and-long v20, v2, v10

    .line 84
    .line 85
    cmp-long v9, v20, v4

    .line 86
    .line 87
    if-eqz v9, :cond_5

    .line 88
    .line 89
    if-eqz v12, :cond_6

    .line 90
    .line 91
    const-wide/16 v20, 0x80

    .line 92
    .line 93
    :goto_4
    or-long v2, v2, v20

    .line 94
    .line 95
    :cond_5
    move v9, v12

    .line 96
    move/from16 v12, v19

    .line 97
    .line 98
    move-object/from16 v19, v17

    .line 99
    .line 100
    goto :goto_5

    .line 101
    :cond_6
    const-wide/16 v20, 0x40

    .line 102
    .line 103
    goto :goto_4

    .line 104
    :cond_7
    move v9, v12

    .line 105
    move-object v14, v13

    .line 106
    move-object v15, v14

    .line 107
    move-object/from16 v16, v15

    .line 108
    .line 109
    move-object/from16 v19, v16

    .line 110
    .line 111
    :goto_5
    and-long/2addr v10, v2

    .line 112
    cmp-long v10, v10, v4

    .line 113
    .line 114
    if-eqz v10, :cond_a

    .line 115
    .line 116
    if-eqz v12, :cond_8

    .line 117
    .line 118
    const-string v14, ""

    .line 119
    .line 120
    :cond_8
    if-eqz v9, :cond_9

    .line 121
    .line 122
    const-string v16, ""

    .line 123
    .line 124
    :cond_9
    invoke-static {v14}, Landroid/text/Html;->fromHtml(Ljava/lang/String;)Landroid/text/Spanned;

    .line 125
    .line 126
    .line 127
    move-result-object v13

    .line 128
    invoke-static/range {v16 .. v16}, Landroid/text/Html;->fromHtml(Ljava/lang/String;)Landroid/text/Spanned;

    .line 129
    .line 130
    .line 131
    move-result-object v9

    .line 132
    goto :goto_6

    .line 133
    :cond_a
    move-object v9, v13

    .line 134
    :goto_6
    and-long/2addr v7, v2

    .line 135
    cmp-long v7, v7, v4

    .line 136
    .line 137
    if-eqz v7, :cond_b

    .line 138
    .line 139
    iget-object v7, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 140
    .line 141
    invoke-interface {v7}, Landroidx/databinding/f;->p()Lq8/W2;

    .line 142
    .line 143
    .line 144
    move-result-object v7

    .line 145
    iget-object v8, v1, Lq8/de;->X:Landroid/view/View;

    .line 146
    .line 147
    invoke-interface {v7, v0, v8, v6}, Lq8/w0;->a(ILandroid/view/View;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 148
    .line 149
    .line 150
    :cond_b
    if-eqz v10, :cond_c

    .line 151
    .line 152
    iget-object v0, v1, Lq8/de;->Y:Lcom/apple/android/music/common/views/CustomTextView;

    .line 153
    .line 154
    invoke-static {v0, v13}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 155
    .line 156
    .line 157
    iget-object v0, v1, Lq8/de;->Z:Lcom/apple/android/music/common/views/CustomTextView;

    .line 158
    .line 159
    invoke-static {v0, v15}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 160
    .line 161
    .line 162
    iget-object v0, v1, Lq8/de;->a0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 163
    .line 164
    invoke-static {v0, v9}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 165
    .line 166
    .line 167
    iget-object v0, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 168
    .line 169
    move-object/from16 v17, v0

    .line 170
    .line 171
    check-cast v17, Lq8/w0;

    .line 172
    .line 173
    iget-object v0, v1, Lq8/de;->d0:Lcom/apple/android/music/common/CustomImageView;

    .line 174
    .line 175
    sget-object v21, Lj7/a;->SPECIFIC_RECTANGLE:Lj7/a;

    .line 176
    .line 177
    const/16 v24, 0x0

    .line 178
    .line 179
    const/16 v25, 0x0

    .line 180
    .line 181
    const/16 v20, 0x0

    .line 182
    .line 183
    const/16 v22, 0x0

    .line 184
    .line 185
    const/16 v23, 0x0

    .line 186
    .line 187
    const/16 v26, 0x0

    .line 188
    .line 189
    const/16 v27, 0x0

    .line 190
    .line 191
    move-object/from16 v18, v0

    .line 192
    .line 193
    invoke-static/range {v17 .. v27}, Lq8/G0;->m(Lq8/w0;Landroid/view/View;Ljava/lang/String;Lcom/apple/android/music/model/CollectionItemView;Lj7/a;Lcom/apple/android/music/i0;[Ljava/lang/String;Ljava/lang/Integer;Lq8/G0$c;FLcom/apple/android/music/model/ArtworkVariantType;)V

    .line 194
    .line 195
    .line 196
    iget-object v0, v1, Lq8/ee;->i0:Lq8/Oc;

    .line 197
    .line 198
    invoke-virtual {v0, v6}, Lq8/Oc;->o0(Lcom/apple/android/music/model/BaseShow;)V

    .line 199
    .line 200
    .line 201
    :cond_c
    const-wide/16 v6, 0x8

    .line 202
    .line 203
    and-long/2addr v2, v6

    .line 204
    cmp-long v0, v2, v4

    .line 205
    .line 206
    if-eqz v0, :cond_d

    .line 207
    .line 208
    iget-object v0, v1, Lq8/de;->c0:Landroid/widget/ImageView;

    .line 209
    .line 210
    iget-object v2, v1, Lq8/ee;->l0:LU8/b;

    .line 211
    .line 212
    invoke-virtual {v0, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 213
    .line 214
    .line 215
    iget-object v0, v1, Lq8/de;->e0:Landroid/widget/LinearLayout;

    .line 216
    .line 217
    iget-object v2, v1, Lq8/ee;->k0:LU8/b;

    .line 218
    .line 219
    invoke-virtual {v0, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 220
    .line 221
    .line 222
    iget-object v0, v1, Lq8/de;->e0:Landroid/widget/LinearLayout;

    .line 223
    .line 224
    iget-object v2, v1, Lq8/ee;->j0:LU8/c;

    .line 225
    .line 226
    invoke-virtual {v0, v2}, Landroid/view/View;->setOnLongClickListener(Landroid/view/View$OnLongClickListener;)V

    .line 227
    .line 228
    .line 229
    iget-object v0, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 230
    .line 231
    invoke-interface {v0}, Landroidx/databinding/f;->p()Lq8/W2;

    .line 232
    .line 233
    .line 234
    move-result-object v2

    .line 235
    iget-object v3, v1, Lq8/de;->e0:Landroid/widget/LinearLayout;

    .line 236
    .line 237
    invoke-virtual {v3}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 238
    .line 239
    .line 240
    move-result-object v0

    .line 241
    const v4, 0x7f07013a

    .line 242
    .line 243
    .line 244
    invoke-virtual {v0, v4}, Landroid/content/res/Resources;->getDimension(I)F

    .line 245
    .line 246
    .line 247
    move-result v0

    .line 248
    iget-object v5, v1, Lq8/de;->e0:Landroid/widget/LinearLayout;

    .line 249
    .line 250
    invoke-virtual {v5}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 251
    .line 252
    .line 253
    move-result-object v5

    .line 254
    invoke-virtual {v5, v4}, Landroid/content/res/Resources;->getDimension(I)F

    .line 255
    .line 256
    .line 257
    move-result v5

    .line 258
    const/4 v6, 0x0

    .line 259
    const/4 v7, 0x0

    .line 260
    move v4, v0

    .line 261
    invoke-interface/range {v2 .. v7}, Lq8/w0;->u(Landroid/view/View;FFLcom/apple/android/music/model/CollectionItemView;I)V

    .line 262
    .line 263
    .line 264
    :cond_d
    iget-object v0, v1, Lq8/ee;->i0:Lq8/Oc;

    .line 265
    .line 266
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->m()V

    .line 267
    .line 268
    .line 269
    return-void

    .line 270
    :catchall_0
    move-exception v0

    .line 271
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 272
    throw v0
.end method

.method public final v()Z
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-wide v0, p0, Lq8/ee;->m0:J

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
    iget-object p0, p0, Lq8/ee;->i0:Lq8/Oc;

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
    iput-wide v0, p0, Lq8/ee;->m0:J

    .line 5
    .line 6
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 7
    iget-object v0, p0, Lq8/ee;->i0:Lq8/Oc;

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
