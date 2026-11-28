.class public final Lq8/W9;
.super Lq8/V9;
.source "MusicApp"

# interfaces
.implements LU8/c$a;
.implements LU8/b$a;


# static fields
.field public static final A0:Landroid/util/SparseIntArray;


# instance fields
.field public final v0:LU8/c;

.field public final w0:LU8/b;

.field public final x0:LU8/b;

.field public final y0:LU8/b;

.field public z0:J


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
    sput-object v0, Lq8/W9;->A0:Landroid/util/SparseIntArray;

    .line 7
    .line 8
    const v1, 0x7f0a0b4b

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
    const v1, 0x7f0a0797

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
    const v1, 0x7f0a01b2

    .line 25
    .line 26
    .line 27
    const/16 v2, 0xa

    .line 28
    .line 29
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 30
    .line 31
    .line 32
    return-void
.end method

.method public constructor <init>(Landroidx/databinding/f;Landroid/view/View;)V
    .locals 21

    .line 1
    move-object/from16 v2, p2

    .line 2
    .line 3
    sget-object v0, Lq8/W9;->A0:Landroid/util/SparseIntArray;

    .line 4
    .line 5
    const/16 v1, 0xb

    .line 6
    .line 7
    const/4 v3, 0x0

    .line 8
    move-object/from16 v4, p1

    .line 9
    .line 10
    invoke-static {v4, v2, v1, v3, v0}, Landroidx/databinding/ViewDataBinding;->C(Landroidx/databinding/f;Landroid/view/View;ILandroidx/databinding/ViewDataBinding$f;Landroid/util/SparseIntArray;)[Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    const/16 v1, 0xa

    .line 15
    .line 16
    aget-object v1, v0, v1

    .line 17
    .line 18
    check-cast v1, Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 19
    .line 20
    const/4 v1, 0x5

    .line 21
    aget-object v1, v0, v1

    .line 22
    .line 23
    move-object v6, v1

    .line 24
    check-cast v6, Lcom/apple/android/music/common/views/CustomTextView;

    .line 25
    .line 26
    const/4 v1, 0x1

    .line 27
    aget-object v5, v0, v1

    .line 28
    .line 29
    move-object v8, v5

    .line 30
    check-cast v8, Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 31
    .line 32
    const/4 v5, 0x7

    .line 33
    aget-object v5, v0, v5

    .line 34
    .line 35
    move-object v9, v5

    .line 36
    check-cast v9, Landroid/view/View;

    .line 37
    .line 38
    const/4 v5, 0x6

    .line 39
    aget-object v5, v0, v5

    .line 40
    .line 41
    move-object v10, v5

    .line 42
    check-cast v10, Landroid/view/View;

    .line 43
    .line 44
    const/4 v5, 0x4

    .line 45
    aget-object v7, v0, v5

    .line 46
    .line 47
    move-object v11, v7

    .line 48
    check-cast v11, Lcom/apple/android/music/common/views/CustomTextView;

    .line 49
    .line 50
    const/4 v7, 0x0

    .line 51
    aget-object v7, v0, v7

    .line 52
    .line 53
    move-object v12, v7

    .line 54
    check-cast v12, Landroid/widget/FrameLayout;

    .line 55
    .line 56
    const/4 v7, 0x3

    .line 57
    aget-object v13, v0, v7

    .line 58
    .line 59
    check-cast v13, Lcom/apple/android/music/common/views/CustomTextView;

    .line 60
    .line 61
    const/16 v14, 0x9

    .line 62
    .line 63
    aget-object v14, v0, v14

    .line 64
    .line 65
    check-cast v14, Lcom/apple/android/music/common/views/MaxFontScaleLinearLayout;

    .line 66
    .line 67
    const/4 v14, 0x2

    .line 68
    aget-object v15, v0, v14

    .line 69
    .line 70
    move-object/from16 v16, v15

    .line 71
    .line 72
    check-cast v16, Lcom/apple/android/music/player/NowPlayingContentView;

    .line 73
    .line 74
    const/16 v15, 0x8

    .line 75
    .line 76
    aget-object v0, v0, v15

    .line 77
    .line 78
    move-object/from16 v17, v0

    .line 79
    .line 80
    check-cast v17, Landroidx/cardview/widget/CardView;

    .line 81
    .line 82
    move v0, v5

    .line 83
    const/4 v5, 0x0

    .line 84
    move v15, v7

    .line 85
    const/4 v7, 0x0

    .line 86
    move-object/from16 v18, v3

    .line 87
    .line 88
    const/4 v3, 0x0

    .line 89
    const/4 v4, 0x0

    .line 90
    move/from16 v19, v14

    .line 91
    .line 92
    const/4 v14, 0x0

    .line 93
    move/from16 v20, v15

    .line 94
    .line 95
    const/4 v15, 0x0

    .line 96
    move-object/from16 v0, p0

    .line 97
    .line 98
    move-object/from16 v1, p1

    .line 99
    .line 100
    invoke-direct/range {v0 .. v17}, Lq8/V9;-><init>(Landroidx/databinding/f;Landroid/view/View;Landroid/widget/ImageView;Landroid/widget/ImageView;Landroid/widget/ImageView;Lcom/apple/android/music/common/views/CustomTextView;Landroid/widget/ImageView;Landroidx/constraintlayout/widget/ConstraintLayout;Landroid/view/View;Landroid/view/View;Lcom/apple/android/music/common/views/CustomTextView;Landroid/widget/FrameLayout;Lcom/apple/android/music/common/views/CustomTextView;Landroid/widget/ImageView;Landroid/widget/ImageView;Lcom/apple/android/music/player/NowPlayingContentView;Landroidx/cardview/widget/CardView;)V

    .line 101
    .line 102
    .line 103
    const-wide/16 v3, -0x1

    .line 104
    .line 105
    iput-wide v3, v0, Lq8/W9;->z0:J

    .line 106
    .line 107
    const-class v1, Lq8/kb;

    .line 108
    .line 109
    invoke-virtual {v0, v1}, Landroidx/databinding/ViewDataBinding;->k(Ljava/lang/Class;)V

    .line 110
    .line 111
    .line 112
    iget-object v1, v0, Lq8/V9;->a0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 113
    .line 114
    const/4 v3, 0x0

    .line 115
    invoke-virtual {v1, v3}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 116
    .line 117
    .line 118
    iget-object v1, v0, Lq8/V9;->c0:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 119
    .line 120
    invoke-virtual {v1, v3}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 121
    .line 122
    .line 123
    iget-object v1, v0, Lq8/V9;->d0:Landroid/view/View;

    .line 124
    .line 125
    invoke-virtual {v1, v3}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 126
    .line 127
    .line 128
    iget-object v1, v0, Lq8/V9;->e0:Landroid/view/View;

    .line 129
    .line 130
    invoke-virtual {v1, v3}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 131
    .line 132
    .line 133
    iget-object v1, v0, Lq8/V9;->f0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 134
    .line 135
    invoke-virtual {v1, v3}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 136
    .line 137
    .line 138
    iget-object v1, v0, Lq8/V9;->g0:Landroid/widget/FrameLayout;

    .line 139
    .line 140
    invoke-virtual {v1, v3}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 141
    .line 142
    .line 143
    iget-object v1, v0, Lq8/V9;->h0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 144
    .line 145
    invoke-virtual {v1, v3}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 146
    .line 147
    .line 148
    iget-object v1, v0, Lq8/V9;->k0:Lcom/apple/android/music/player/NowPlayingContentView;

    .line 149
    .line 150
    invoke-virtual {v1, v3}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 151
    .line 152
    .line 153
    const v1, 0x7f0a02dc

    .line 154
    .line 155
    .line 156
    invoke-virtual {v2, v1, v0}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 157
    .line 158
    .line 159
    new-instance v1, LU8/c;

    .line 160
    .line 161
    const/4 v2, 0x2

    .line 162
    invoke-direct {v1, v0, v2}, LU8/c;-><init>(LU8/c$a;I)V

    .line 163
    .line 164
    .line 165
    iput-object v1, v0, Lq8/W9;->v0:LU8/c;

    .line 166
    .line 167
    new-instance v1, LU8/b;

    .line 168
    .line 169
    const/4 v15, 0x3

    .line 170
    invoke-direct {v1, v0, v15}, LU8/b;-><init>(LU8/b$a;I)V

    .line 171
    .line 172
    .line 173
    iput-object v1, v0, Lq8/W9;->w0:LU8/b;

    .line 174
    .line 175
    new-instance v1, LU8/b;

    .line 176
    .line 177
    const/4 v2, 0x4

    .line 178
    invoke-direct {v1, v0, v2}, LU8/b;-><init>(LU8/b$a;I)V

    .line 179
    .line 180
    .line 181
    iput-object v1, v0, Lq8/W9;->x0:LU8/b;

    .line 182
    .line 183
    new-instance v1, LU8/b;

    .line 184
    .line 185
    const/4 v2, 0x1

    .line 186
    invoke-direct {v1, v0, v2}, LU8/b;-><init>(LU8/b$a;I)V

    .line 187
    .line 188
    .line 189
    iput-object v1, v0, Lq8/W9;->y0:LU8/b;

    .line 190
    .line 191
    invoke-virtual {v0}, Lq8/W9;->x()V

    .line 192
    .line 193
    .line 194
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
    if-eq p1, v0, :cond_1

    .line 5
    .line 6
    const/4 v1, 0x2

    .line 7
    if-eq p1, v1, :cond_0

    .line 8
    .line 9
    goto/16 :goto_0

    .line 10
    .line 11
    :cond_0
    check-cast p3, Lcom/apple/android/music/model/CollectionItemView;

    .line 12
    .line 13
    if-nez p2, :cond_8

    .line 14
    .line 15
    monitor-enter p0

    .line 16
    :try_start_0
    iget-wide p1, p0, Lq8/W9;->z0:J

    .line 17
    .line 18
    const-wide/16 v1, 0x4

    .line 19
    .line 20
    or-long/2addr p1, v1

    .line 21
    iput-wide p1, p0, Lq8/W9;->z0:J

    .line 22
    .line 23
    monitor-exit p0

    .line 24
    return v0

    .line 25
    :catchall_0
    move-exception p1

    .line 26
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 27
    throw p1

    .line 28
    :cond_1
    check-cast p3, Lcom/apple/android/music/model/PlaybackItem;

    .line 29
    .line 30
    if-nez p2, :cond_2

    .line 31
    .line 32
    monitor-enter p0

    .line 33
    :try_start_1
    iget-wide p1, p0, Lq8/W9;->z0:J

    .line 34
    .line 35
    const-wide/16 v1, 0x2

    .line 36
    .line 37
    or-long/2addr p1, v1

    .line 38
    iput-wide p1, p0, Lq8/W9;->z0:J

    .line 39
    .line 40
    monitor-exit p0

    .line 41
    return v0

    .line 42
    :catchall_1
    move-exception p1

    .line 43
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 44
    throw p1

    .line 45
    :cond_2
    const/16 p1, 0xbe

    .line 46
    .line 47
    if-ne p2, p1, :cond_3

    .line 48
    .line 49
    monitor-enter p0

    .line 50
    :try_start_2
    iget-wide p1, p0, Lq8/W9;->z0:J

    .line 51
    .line 52
    const-wide/16 v1, 0x800

    .line 53
    .line 54
    or-long/2addr p1, v1

    .line 55
    iput-wide p1, p0, Lq8/W9;->z0:J

    .line 56
    .line 57
    monitor-exit p0

    .line 58
    return v0

    .line 59
    :catchall_2
    move-exception p1

    .line 60
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 61
    throw p1

    .line 62
    :cond_3
    const/16 p1, 0x1b9

    .line 63
    .line 64
    if-ne p2, p1, :cond_4

    .line 65
    .line 66
    monitor-enter p0

    .line 67
    :try_start_3
    iget-wide p1, p0, Lq8/W9;->z0:J

    .line 68
    .line 69
    const-wide/16 v1, 0x1000

    .line 70
    .line 71
    or-long/2addr p1, v1

    .line 72
    iput-wide p1, p0, Lq8/W9;->z0:J

    .line 73
    .line 74
    monitor-exit p0

    .line 75
    return v0

    .line 76
    :catchall_3
    move-exception p1

    .line 77
    monitor-exit p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_3

    .line 78
    throw p1

    .line 79
    :cond_4
    const/16 p1, 0x89

    .line 80
    .line 81
    if-ne p2, p1, :cond_8

    .line 82
    .line 83
    monitor-enter p0

    .line 84
    :try_start_4
    iget-wide p1, p0, Lq8/W9;->z0:J

    .line 85
    .line 86
    const-wide/16 v1, 0x2000

    .line 87
    .line 88
    or-long/2addr p1, v1

    .line 89
    iput-wide p1, p0, Lq8/W9;->z0:J

    .line 90
    .line 91
    monitor-exit p0

    .line 92
    return v0

    .line 93
    :catchall_4
    move-exception p1

    .line 94
    monitor-exit p0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_4

    .line 95
    throw p1

    .line 96
    :cond_5
    check-cast p3, Lcom/apple/android/music/player/Y0;

    .line 97
    .line 98
    if-nez p2, :cond_6

    .line 99
    .line 100
    monitor-enter p0

    .line 101
    :try_start_5
    iget-wide p1, p0, Lq8/W9;->z0:J

    .line 102
    .line 103
    const-wide/16 v1, 0x1

    .line 104
    .line 105
    or-long/2addr p1, v1

    .line 106
    iput-wide p1, p0, Lq8/W9;->z0:J

    .line 107
    .line 108
    monitor-exit p0

    .line 109
    return v0

    .line 110
    :catchall_5
    move-exception p1

    .line 111
    monitor-exit p0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_5

    .line 112
    throw p1

    .line 113
    :cond_6
    const/16 p1, 0x113

    .line 114
    .line 115
    if-ne p2, p1, :cond_7

    .line 116
    .line 117
    monitor-enter p0

    .line 118
    :try_start_6
    iget-wide p1, p0, Lq8/W9;->z0:J

    .line 119
    .line 120
    const-wide/16 v1, 0x200

    .line 121
    .line 122
    or-long/2addr p1, v1

    .line 123
    iput-wide p1, p0, Lq8/W9;->z0:J

    .line 124
    .line 125
    monitor-exit p0

    .line 126
    return v0

    .line 127
    :catchall_6
    move-exception p1

    .line 128
    monitor-exit p0
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_6

    .line 129
    throw p1

    .line 130
    :cond_7
    const/16 p1, 0x146

    .line 131
    .line 132
    if-ne p2, p1, :cond_8

    .line 133
    .line 134
    monitor-enter p0

    .line 135
    :try_start_7
    iget-wide p1, p0, Lq8/W9;->z0:J

    .line 136
    .line 137
    const-wide/16 v1, 0x400

    .line 138
    .line 139
    or-long/2addr p1, v1

    .line 140
    iput-wide p1, p0, Lq8/W9;->z0:J

    .line 141
    .line 142
    monitor-exit p0

    .line 143
    return v0

    .line 144
    :catchall_7
    move-exception p1

    .line 145
    monitor-exit p0
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_7

    .line 146
    throw p1

    .line 147
    :cond_8
    :goto_0
    const/4 p0, 0x0

    .line 148
    return p0
.end method

.method public final a(Landroid/view/View;I)V
    .locals 0

    .line 1
    const/4 p1, 0x1

    .line 2
    if-eq p2, p1, :cond_2

    .line 3
    .line 4
    const/4 p1, 0x3

    .line 5
    if-eq p2, p1, :cond_1

    .line 6
    .line 7
    const/4 p1, 0x4

    .line 8
    if-eq p2, p1, :cond_0

    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    iget-object p1, p0, Lq8/V9;->m0:Lcom/apple/android/music/player/e1;

    .line 12
    .line 13
    iget-object p0, p0, Lq8/V9;->n0:Lcom/apple/android/music/model/PlaybackItem;

    .line 14
    .line 15
    if-eqz p1, :cond_3

    .line 16
    .line 17
    invoke-virtual {p1, p0}, Lcom/apple/android/music/player/e1;->C0(Lcom/apple/android/music/model/CollectionItemView;)V

    .line 18
    .line 19
    .line 20
    return-void

    .line 21
    :cond_1
    iget-object p1, p0, Lq8/V9;->m0:Lcom/apple/android/music/player/e1;

    .line 22
    .line 23
    iget-object p0, p0, Lq8/V9;->n0:Lcom/apple/android/music/model/PlaybackItem;

    .line 24
    .line 25
    if-eqz p1, :cond_3

    .line 26
    .line 27
    invoke-virtual {p1, p0}, Lcom/apple/android/music/player/e1;->D0(Lcom/apple/android/music/model/CollectionItemView;)V

    .line 28
    .line 29
    .line 30
    return-void

    .line 31
    :cond_2
    iget-object p0, p0, Lq8/V9;->m0:Lcom/apple/android/music/player/e1;

    .line 32
    .line 33
    if-eqz p0, :cond_3

    .line 34
    .line 35
    invoke-virtual {p0}, Lcom/apple/android/music/player/e1;->z0()V

    .line 36
    .line 37
    .line 38
    :cond_3
    :goto_0
    return-void
.end method

.method public final c(Landroid/view/View;)Z
    .locals 2

    .line 1
    iget-object v0, p0, Lq8/V9;->m0:Lcom/apple/android/music/player/e1;

    .line 2
    .line 3
    iget-object p0, p0, Lq8/V9;->n0:Lcom/apple/android/music/model/PlaybackItem;

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-virtual {v0, v1, p1, p0}, Lcom/apple/android/music/common/r;->s(ILandroid/view/View;Lcom/apple/android/music/model/CollectionItemView;)Z

    .line 9
    .line 10
    .line 11
    move-result p0

    .line 12
    return p0

    .line 13
    :cond_0
    return v1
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
    invoke-virtual {p0, p2}, Lq8/W9;->u0(Lcom/apple/android/music/player/Y0;)V

    .line 9
    .line 10
    .line 11
    return v1

    .line 12
    :cond_0
    const/16 v0, 0x1c5

    .line 13
    .line 14
    if-ne v0, p1, :cond_1

    .line 15
    .line 16
    check-cast p2, Landroid/content/res/ColorStateList;

    .line 17
    .line 18
    invoke-virtual {p0, p2}, Lq8/W9;->w0(Landroid/content/res/ColorStateList;)V

    .line 19
    .line 20
    .line 21
    return v1

    .line 22
    :cond_1
    const/16 v0, 0x5c

    .line 23
    .line 24
    if-ne v0, p1, :cond_2

    .line 25
    .line 26
    check-cast p2, Lcom/apple/android/music/model/PlaybackItem;

    .line 27
    .line 28
    invoke-virtual {p0, p2}, Lq8/W9;->p0(Lcom/apple/android/music/model/PlaybackItem;)V

    .line 29
    .line 30
    .line 31
    return v1

    .line 32
    :cond_2
    const/16 v0, 0x171

    .line 33
    .line 34
    if-ne v0, p1, :cond_3

    .line 35
    .line 36
    check-cast p2, Ljava/lang/Integer;

    .line 37
    .line 38
    invoke-virtual {p0, p2}, Lq8/W9;->v0(Ljava/lang/Integer;)V

    .line 39
    .line 40
    .line 41
    return v1

    .line 42
    :cond_3
    const/16 v0, 0x132

    .line 43
    .line 44
    if-ne v0, p1, :cond_4

    .line 45
    .line 46
    check-cast p2, Ljava/lang/String;

    .line 47
    .line 48
    invoke-virtual {p0, p2}, Lq8/W9;->s0(Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    return v1

    .line 52
    :cond_4
    const/16 v0, 0x5b

    .line 53
    .line 54
    if-ne v0, p1, :cond_5

    .line 55
    .line 56
    check-cast p2, Lcom/apple/android/music/model/CollectionItemView;

    .line 57
    .line 58
    invoke-virtual {p0, p2}, Lq8/W9;->o0(Lcom/apple/android/music/model/CollectionItemView;)V

    .line 59
    .line 60
    .line 61
    return v1

    .line 62
    :cond_5
    const/16 v0, 0x133

    .line 63
    .line 64
    if-ne v0, p1, :cond_6

    .line 65
    .line 66
    check-cast p2, Ljava/lang/String;

    .line 67
    .line 68
    invoke-virtual {p0, p2}, Lq8/W9;->t0(Ljava/lang/String;)V

    .line 69
    .line 70
    .line 71
    return v1

    .line 72
    :cond_6
    const/16 v0, 0x5f

    .line 73
    .line 74
    if-ne v0, p1, :cond_7

    .line 75
    .line 76
    check-cast p2, Lcom/apple/android/music/player/e1;

    .line 77
    .line 78
    invoke-virtual {p0, p2}, Lq8/W9;->q0(Lcom/apple/android/music/player/e1;)V

    .line 79
    .line 80
    .line 81
    return v1

    .line 82
    :cond_7
    const/16 v0, 0x10b

    .line 83
    .line 84
    if-ne v0, p1, :cond_8

    .line 85
    .line 86
    check-cast p2, Ljava/lang/Integer;

    .line 87
    .line 88
    invoke-virtual {p0, p2}, Lq8/W9;->r0(Ljava/lang/Integer;)V

    .line 89
    .line 90
    .line 91
    return v1

    .line 92
    :cond_8
    const/4 p0, 0x0

    .line 93
    return p0
.end method

.method public final l()V
    .locals 63

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v2, v1, Lq8/W9;->z0:J

    .line 5
    .line 6
    const-wide/16 v4, 0x0

    .line 7
    .line 8
    iput-wide v4, v1, Lq8/W9;->z0:J

    .line 9
    .line 10
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    iget-object v0, v1, Lq8/V9;->p0:Lcom/apple/android/music/player/Y0;

    .line 12
    .line 13
    iget-object v6, v1, Lq8/V9;->u0:Landroid/content/res/ColorStateList;

    .line 14
    .line 15
    iget-object v10, v1, Lq8/V9;->n0:Lcom/apple/android/music/model/PlaybackItem;

    .line 16
    .line 17
    iget-object v7, v1, Lq8/V9;->t0:Ljava/lang/Integer;

    .line 18
    .line 19
    iget-object v8, v1, Lq8/V9;->q0:Ljava/lang/String;

    .line 20
    .line 21
    iget-object v9, v1, Lq8/V9;->o0:Lcom/apple/android/music/model/CollectionItemView;

    .line 22
    .line 23
    iget-object v11, v1, Lq8/V9;->r0:Ljava/lang/String;

    .line 24
    .line 25
    iget-object v12, v1, Lq8/V9;->s0:Ljava/lang/Integer;

    .line 26
    .line 27
    const-wide/16 v13, 0x4607

    .line 28
    .line 29
    and-long/2addr v13, v2

    .line 30
    cmp-long v13, v13, v4

    .line 31
    .line 32
    const-wide/16 v14, 0x4601

    .line 33
    .line 34
    const/16 v16, 0x0

    .line 35
    .line 36
    if-eqz v13, :cond_0

    .line 37
    .line 38
    and-long v17, v2, v14

    .line 39
    .line 40
    cmp-long v13, v17, v4

    .line 41
    .line 42
    if-eqz v13, :cond_0

    .line 43
    .line 44
    if-eqz v0, :cond_0

    .line 45
    .line 46
    iget v13, v0, Lcom/apple/android/music/player/Y0;->d:I

    .line 47
    .line 48
    move-wide/from16 v17, v4

    .line 49
    .line 50
    iget-boolean v4, v0, Lcom/apple/android/music/player/Y0;->a:Z

    .line 51
    .line 52
    goto :goto_0

    .line 53
    :cond_0
    move-wide/from16 v17, v4

    .line 54
    .line 55
    move/from16 v4, v16

    .line 56
    .line 57
    move v13, v4

    .line 58
    :goto_0
    const-wide/16 v19, 0x4008

    .line 59
    .line 60
    and-long v21, v2, v19

    .line 61
    .line 62
    cmp-long v5, v21, v17

    .line 63
    .line 64
    const/16 v21, 0x1

    .line 65
    .line 66
    if-eqz v5, :cond_3

    .line 67
    .line 68
    if-nez v6, :cond_1

    .line 69
    .line 70
    move/from16 v22, v21

    .line 71
    .line 72
    goto :goto_1

    .line 73
    :cond_1
    move/from16 v22, v16

    .line 74
    .line 75
    :goto_1
    if-eqz v5, :cond_4

    .line 76
    .line 77
    if-eqz v22, :cond_2

    .line 78
    .line 79
    const-wide v23, 0x140000000L

    .line 80
    .line 81
    .line 82
    .line 83
    .line 84
    :goto_2
    or-long v2, v2, v23

    .line 85
    .line 86
    goto :goto_3

    .line 87
    :cond_2
    const-wide v23, 0xa0000000L

    .line 88
    .line 89
    .line 90
    .line 91
    .line 92
    goto :goto_2

    .line 93
    :cond_3
    move/from16 v22, v16

    .line 94
    .line 95
    :cond_4
    :goto_3
    const-wide/16 v23, 0x7827

    .line 96
    .line 97
    and-long v23, v2, v23

    .line 98
    .line 99
    cmp-long v5, v23, v17

    .line 100
    .line 101
    const-wide/32 v23, 0x80000

    .line 102
    .line 103
    .line 104
    const-wide/16 v25, 0x4802

    .line 105
    .line 106
    const-wide/16 v27, 0x7002

    .line 107
    .line 108
    const-wide/32 v29, 0x10000000

    .line 109
    .line 110
    .line 111
    const-wide/16 v31, 0x4022

    .line 112
    .line 113
    const-wide/16 v33, 0x4002

    .line 114
    .line 115
    const/16 v35, 0x0

    .line 116
    .line 117
    if-eqz v5, :cond_13

    .line 118
    .line 119
    and-long v36, v2, v31

    .line 120
    .line 121
    cmp-long v5, v36, v17

    .line 122
    .line 123
    if-eqz v5, :cond_7

    .line 124
    .line 125
    if-eqz v10, :cond_5

    .line 126
    .line 127
    invoke-interface {v10}, Lcom/apple/android/music/model/PlaybackItem;->getArtistName()Ljava/lang/String;

    .line 128
    .line 129
    .line 130
    move-result-object v36

    .line 131
    goto :goto_4

    .line 132
    :cond_5
    move-object/from16 v36, v35

    .line 133
    .line 134
    :goto_4
    invoke-static/range {v36 .. v36}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 135
    .line 136
    .line 137
    move-result v37

    .line 138
    xor-int/lit8 v38, v37, 0x1

    .line 139
    .line 140
    if-eqz v5, :cond_8

    .line 141
    .line 142
    if-nez v37, :cond_6

    .line 143
    .line 144
    or-long v2, v2, v29

    .line 145
    .line 146
    goto :goto_5

    .line 147
    :cond_6
    const-wide/32 v39, 0x8000000

    .line 148
    .line 149
    .line 150
    or-long v2, v2, v39

    .line 151
    .line 152
    goto :goto_5

    .line 153
    :cond_7
    move/from16 v38, v16

    .line 154
    .line 155
    move-object/from16 v36, v35

    .line 156
    .line 157
    :cond_8
    :goto_5
    and-long v39, v2, v27

    .line 158
    .line 159
    cmp-long v5, v39, v17

    .line 160
    .line 161
    if-eqz v5, :cond_9

    .line 162
    .line 163
    if-eqz v10, :cond_9

    .line 164
    .line 165
    invoke-interface {v10}, Lcom/apple/android/music/model/CollectionItemView;->isExplicit()Z

    .line 166
    .line 167
    .line 168
    move-result v5

    .line 169
    invoke-interface {v10}, Lcom/apple/android/music/model/CollectionItemView;->getTitle()Ljava/lang/String;

    .line 170
    .line 171
    .line 172
    move-result-object v37

    .line 173
    goto :goto_6

    .line 174
    :cond_9
    move/from16 v5, v16

    .line 175
    .line 176
    move-object/from16 v37, v35

    .line 177
    .line 178
    :goto_6
    and-long v39, v2, v25

    .line 179
    .line 180
    cmp-long v39, v39, v17

    .line 181
    .line 182
    if-eqz v39, :cond_a

    .line 183
    .line 184
    if-eqz v10, :cond_a

    .line 185
    .line 186
    invoke-interface {v10}, Lcom/apple/android/music/model/CollectionItemView;->getImageUrl()Ljava/lang/String;

    .line 187
    .line 188
    .line 189
    move-result-object v39

    .line 190
    goto :goto_7

    .line 191
    :cond_a
    move-object/from16 v39, v35

    .line 192
    .line 193
    :goto_7
    and-long v40, v2, v33

    .line 194
    .line 195
    cmp-long v40, v40, v17

    .line 196
    .line 197
    if-eqz v40, :cond_12

    .line 198
    .line 199
    if-eqz v10, :cond_b

    .line 200
    .line 201
    invoke-interface {v10}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    .line 202
    .line 203
    .line 204
    move-result-object v41

    .line 205
    invoke-interface {v10}, Lcom/apple/android/music/model/CollectionItemView;->getArtworkBGColor()Ljava/lang/String;

    .line 206
    .line 207
    .line 208
    move-result-object v42

    .line 209
    goto :goto_8

    .line 210
    :cond_b
    move-object/from16 v41, v35

    .line 211
    .line 212
    move-object/from16 v42, v41

    .line 213
    .line 214
    :goto_8
    if-eqz v41, :cond_c

    .line 215
    .line 216
    move/from16 v41, v21

    .line 217
    .line 218
    :goto_9
    move-wide/from16 v43, v14

    .line 219
    .line 220
    goto :goto_a

    .line 221
    :cond_c
    move/from16 v41, v16

    .line 222
    .line 223
    goto :goto_9

    .line 224
    :goto_a
    invoke-static/range {v42 .. v42}, Lcom/apple/android/music/utils/F;->o(Ljava/lang/String;)I

    .line 225
    .line 226
    .line 227
    move-result v14

    .line 228
    if-eqz v40, :cond_e

    .line 229
    .line 230
    if-eqz v41, :cond_d

    .line 231
    .line 232
    const-wide/32 v45, 0x100000

    .line 233
    .line 234
    .line 235
    or-long v2, v2, v45

    .line 236
    .line 237
    goto :goto_b

    .line 238
    :cond_d
    or-long v2, v2, v23

    .line 239
    .line 240
    :cond_e
    :goto_b
    const/4 v15, -0x1

    .line 241
    if-eq v14, v15, :cond_f

    .line 242
    .line 243
    move/from16 v14, v21

    .line 244
    .line 245
    goto :goto_c

    .line 246
    :cond_f
    move/from16 v14, v16

    .line 247
    .line 248
    :goto_c
    and-long v45, v2, v33

    .line 249
    .line 250
    cmp-long v15, v45, v17

    .line 251
    .line 252
    if-eqz v15, :cond_10

    .line 253
    .line 254
    if-eqz v14, :cond_11

    .line 255
    .line 256
    const-wide/32 v45, 0x4000000

    .line 257
    .line 258
    .line 259
    :goto_d
    or-long v2, v2, v45

    .line 260
    .line 261
    :cond_10
    :goto_e
    move-object/from16 v15, v36

    .line 262
    .line 263
    move-wide/from16 v61, v2

    .line 264
    .line 265
    move-object/from16 v2, v37

    .line 266
    .line 267
    move-wide/from16 v36, v61

    .line 268
    .line 269
    goto :goto_f

    .line 270
    :cond_11
    const-wide/32 v45, 0x2000000

    .line 271
    .line 272
    .line 273
    goto :goto_d

    .line 274
    :cond_12
    move-wide/from16 v43, v14

    .line 275
    .line 276
    move/from16 v14, v16

    .line 277
    .line 278
    move/from16 v41, v14

    .line 279
    .line 280
    move-object/from16 v42, v35

    .line 281
    .line 282
    goto :goto_e

    .line 283
    :cond_13
    move-wide/from16 v43, v14

    .line 284
    .line 285
    move-wide/from16 v36, v2

    .line 286
    .line 287
    move/from16 v5, v16

    .line 288
    .line 289
    move v14, v5

    .line 290
    move/from16 v38, v14

    .line 291
    .line 292
    move/from16 v41, v38

    .line 293
    .line 294
    move-object/from16 v2, v35

    .line 295
    .line 296
    move-object v15, v2

    .line 297
    move-object/from16 v39, v15

    .line 298
    .line 299
    move-object/from16 v42, v39

    .line 300
    .line 301
    :goto_f
    const-wide/16 v45, 0x4010

    .line 302
    .line 303
    and-long v47, v36, v45

    .line 304
    .line 305
    cmp-long v3, v47, v17

    .line 306
    .line 307
    if-eqz v3, :cond_16

    .line 308
    .line 309
    if-nez v7, :cond_14

    .line 310
    .line 311
    move/from16 v40, v21

    .line 312
    .line 313
    goto :goto_10

    .line 314
    :cond_14
    move/from16 v40, v16

    .line 315
    .line 316
    :goto_10
    if-eqz v3, :cond_17

    .line 317
    .line 318
    if-eqz v40, :cond_15

    .line 319
    .line 320
    const-wide/32 v47, 0x1000000

    .line 321
    .line 322
    .line 323
    :goto_11
    or-long v36, v36, v47

    .line 324
    .line 325
    goto :goto_12

    .line 326
    :cond_15
    const-wide/32 v47, 0x800000

    .line 327
    .line 328
    .line 329
    goto :goto_11

    .line 330
    :cond_16
    move/from16 v40, v16

    .line 331
    .line 332
    :cond_17
    :goto_12
    const-wide/16 v47, 0x4020

    .line 333
    .line 334
    and-long v49, v36, v47

    .line 335
    .line 336
    cmp-long v3, v49, v17

    .line 337
    .line 338
    const/16 v49, 0x8

    .line 339
    .line 340
    const-wide/32 v50, 0x20000

    .line 341
    .line 342
    .line 343
    const-wide/32 v52, 0x40000

    .line 344
    .line 345
    .line 346
    if-eqz v3, :cond_1b

    .line 347
    .line 348
    invoke-static {v8}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 349
    .line 350
    .line 351
    move-result v54

    .line 352
    if-eqz v3, :cond_19

    .line 353
    .line 354
    if-eqz v54, :cond_18

    .line 355
    .line 356
    or-long v36, v36, v52

    .line 357
    .line 358
    goto :goto_13

    .line 359
    :cond_18
    or-long v36, v36, v50

    .line 360
    .line 361
    :cond_19
    :goto_13
    if-eqz v54, :cond_1a

    .line 362
    .line 363
    move/from16 v3, v49

    .line 364
    .line 365
    goto :goto_14

    .line 366
    :cond_1a
    move/from16 v3, v16

    .line 367
    .line 368
    goto :goto_14

    .line 369
    :cond_1b
    move/from16 v3, v16

    .line 370
    .line 371
    move/from16 v54, v3

    .line 372
    .line 373
    :goto_14
    const-wide/16 v55, 0x4100

    .line 374
    .line 375
    and-long v57, v36, v55

    .line 376
    .line 377
    cmp-long v57, v57, v17

    .line 378
    .line 379
    if-eqz v57, :cond_1e

    .line 380
    .line 381
    if-nez v12, :cond_1c

    .line 382
    .line 383
    move/from16 v58, v21

    .line 384
    .line 385
    goto :goto_15

    .line 386
    :cond_1c
    move/from16 v58, v16

    .line 387
    .line 388
    :goto_15
    if-eqz v57, :cond_1f

    .line 389
    .line 390
    if-eqz v58, :cond_1d

    .line 391
    .line 392
    const-wide/32 v59, 0x10000

    .line 393
    .line 394
    .line 395
    :goto_16
    or-long v36, v36, v59

    .line 396
    .line 397
    goto :goto_17

    .line 398
    :cond_1d
    const-wide/32 v59, 0x8000

    .line 399
    .line 400
    .line 401
    goto :goto_16

    .line 402
    :cond_1e
    move/from16 v58, v16

    .line 403
    .line 404
    :cond_1f
    :goto_17
    and-long v23, v36, v23

    .line 405
    .line 406
    cmp-long v23, v23, v17

    .line 407
    .line 408
    if-eqz v23, :cond_21

    .line 409
    .line 410
    if-eqz v10, :cond_20

    .line 411
    .line 412
    invoke-interface {v10}, Lcom/apple/android/music/model/PlaybackItem;->getPersistentId()J

    .line 413
    .line 414
    .line 415
    move-result-wide v23

    .line 416
    goto :goto_18

    .line 417
    :cond_20
    move-wide/from16 v23, v17

    .line 418
    .line 419
    :goto_18
    cmp-long v23, v23, v17

    .line 420
    .line 421
    if-eqz v23, :cond_21

    .line 422
    .line 423
    move/from16 v23, v21

    .line 424
    .line 425
    goto :goto_19

    .line 426
    :cond_21
    move/from16 v23, v16

    .line 427
    .line 428
    :goto_19
    and-long v59, v36, v55

    .line 429
    .line 430
    cmp-long v24, v59, v17

    .line 431
    .line 432
    if-eqz v24, :cond_23

    .line 433
    .line 434
    if-eqz v58, :cond_22

    .line 435
    .line 436
    iget-object v12, v1, Lq8/V9;->f0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 437
    .line 438
    move-object/from16 v24, v6

    .line 439
    .line 440
    const v6, 0x7f06010f

    .line 441
    .line 442
    .line 443
    invoke-static {v12, v6}, Landroidx/databinding/ViewDataBinding;->p(Landroid/view/View;I)I

    .line 444
    .line 445
    .line 446
    move-result v6

    .line 447
    goto :goto_1a

    .line 448
    :cond_22
    move-object/from16 v24, v6

    .line 449
    .line 450
    invoke-virtual {v12}, Ljava/lang/Integer;->intValue()I

    .line 451
    .line 452
    .line 453
    move-result v6

    .line 454
    goto :goto_1a

    .line 455
    :cond_23
    move-object/from16 v24, v6

    .line 456
    .line 457
    move/from16 v6, v16

    .line 458
    .line 459
    :goto_1a
    and-long v29, v36, v29

    .line 460
    .line 461
    cmp-long v12, v29, v17

    .line 462
    .line 463
    if-eqz v12, :cond_25

    .line 464
    .line 465
    invoke-static {v8}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 466
    .line 467
    .line 468
    move-result v54

    .line 469
    and-long v29, v36, v47

    .line 470
    .line 471
    cmp-long v8, v29, v17

    .line 472
    .line 473
    if-eqz v8, :cond_25

    .line 474
    .line 475
    if-eqz v54, :cond_24

    .line 476
    .line 477
    or-long v36, v36, v52

    .line 478
    .line 479
    goto :goto_1b

    .line 480
    :cond_24
    or-long v36, v36, v50

    .line 481
    .line 482
    :cond_25
    :goto_1b
    and-long v29, v36, v45

    .line 483
    .line 484
    cmp-long v8, v29, v17

    .line 485
    .line 486
    if-eqz v8, :cond_27

    .line 487
    .line 488
    if-eqz v40, :cond_26

    .line 489
    .line 490
    iget-object v7, v1, Lq8/V9;->a0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 491
    .line 492
    const v8, 0x7f0603f2

    .line 493
    .line 494
    .line 495
    invoke-static {v7, v8}, Landroidx/databinding/ViewDataBinding;->p(Landroid/view/View;I)I

    .line 496
    .line 497
    .line 498
    move-result v7

    .line 499
    goto :goto_1c

    .line 500
    :cond_26
    invoke-virtual {v7}, Ljava/lang/Integer;->intValue()I

    .line 501
    .line 502
    .line 503
    move-result v7

    .line 504
    goto :goto_1c

    .line 505
    :cond_27
    move/from16 v7, v16

    .line 506
    .line 507
    :goto_1c
    and-long v29, v36, v33

    .line 508
    .line 509
    cmp-long v8, v29, v17

    .line 510
    .line 511
    if-eqz v8, :cond_29

    .line 512
    .line 513
    if-eqz v14, :cond_28

    .line 514
    .line 515
    move-object v14, v11

    .line 516
    goto :goto_1d

    .line 517
    :cond_28
    iget-object v12, v1, Lq8/V9;->k0:Lcom/apple/android/music/player/NowPlayingContentView;

    .line 518
    .line 519
    const v14, 0x7f06002e

    .line 520
    .line 521
    .line 522
    invoke-static {v12, v14}, Landroidx/databinding/ViewDataBinding;->p(Landroid/view/View;I)I

    .line 523
    .line 524
    .line 525
    move-result v12

    .line 526
    move-object v14, v11

    .line 527
    int-to-long v11, v12

    .line 528
    invoke-static {v11, v12}, Lcom/apple/android/music/utils/F;->j(J)Ljava/lang/String;

    .line 529
    .line 530
    .line 531
    move-result-object v42

    .line 532
    :goto_1d
    move-object/from16 v11, v42

    .line 533
    .line 534
    goto :goto_1e

    .line 535
    :cond_29
    move-object v14, v11

    .line 536
    move-object/from16 v11, v35

    .line 537
    .line 538
    :goto_1e
    and-long v29, v36, v19

    .line 539
    .line 540
    cmp-long v12, v29, v17

    .line 541
    .line 542
    if-eqz v12, :cond_2c

    .line 543
    .line 544
    if-eqz v22, :cond_2a

    .line 545
    .line 546
    iget-object v12, v1, Lq8/V9;->d0:Landroid/view/View;

    .line 547
    .line 548
    invoke-virtual {v12}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 549
    .line 550
    .line 551
    move-result-object v12

    .line 552
    move/from16 v30, v8

    .line 553
    .line 554
    const v8, 0x7f0603c2

    .line 555
    .line 556
    .line 557
    invoke-static {v12, v8}, Ll2/a;->b(Landroid/content/Context;I)Landroid/content/res/ColorStateList;

    .line 558
    .line 559
    .line 560
    move-result-object v12

    .line 561
    move-object/from16 v35, v12

    .line 562
    .line 563
    goto :goto_1f

    .line 564
    :cond_2a
    move/from16 v30, v8

    .line 565
    .line 566
    const v8, 0x7f0603c2

    .line 567
    .line 568
    .line 569
    move-object/from16 v35, v24

    .line 570
    .line 571
    :goto_1f
    if-eqz v22, :cond_2b

    .line 572
    .line 573
    iget-object v12, v1, Lq8/V9;->e0:Landroid/view/View;

    .line 574
    .line 575
    invoke-virtual {v12}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 576
    .line 577
    .line 578
    move-result-object v12

    .line 579
    invoke-static {v12, v8}, Ll2/a;->b(Landroid/content/Context;I)Landroid/content/res/ColorStateList;

    .line 580
    .line 581
    .line 582
    move-result-object v8

    .line 583
    goto :goto_20

    .line 584
    :cond_2b
    move-object/from16 v8, v24

    .line 585
    .line 586
    :goto_20
    move-object v12, v8

    .line 587
    move-object/from16 v8, v35

    .line 588
    .line 589
    goto :goto_21

    .line 590
    :cond_2c
    move/from16 v30, v8

    .line 591
    .line 592
    move-object/from16 v8, v35

    .line 593
    .line 594
    move-object v12, v8

    .line 595
    :goto_21
    if-eqz v30, :cond_2e

    .line 596
    .line 597
    if-eqz v41, :cond_2d

    .line 598
    .line 599
    goto :goto_22

    .line 600
    :cond_2d
    move/from16 v21, v23

    .line 601
    .line 602
    :goto_22
    move/from16 v61, v21

    .line 603
    .line 604
    move-object/from16 v21, v14

    .line 605
    .line 606
    move/from16 v14, v61

    .line 607
    .line 608
    goto :goto_23

    .line 609
    :cond_2e
    move-object/from16 v21, v14

    .line 610
    .line 611
    move/from16 v14, v16

    .line 612
    .line 613
    :goto_23
    and-long v22, v36, v31

    .line 614
    .line 615
    cmp-long v22, v22, v17

    .line 616
    .line 617
    if-eqz v22, :cond_33

    .line 618
    .line 619
    if-eqz v38, :cond_2f

    .line 620
    .line 621
    goto :goto_24

    .line 622
    :cond_2f
    move/from16 v54, v16

    .line 623
    .line 624
    :goto_24
    if-eqz v22, :cond_31

    .line 625
    .line 626
    if-eqz v54, :cond_30

    .line 627
    .line 628
    const-wide/32 v22, 0x400000

    .line 629
    .line 630
    .line 631
    :goto_25
    or-long v36, v36, v22

    .line 632
    .line 633
    goto :goto_26

    .line 634
    :cond_30
    const-wide/32 v22, 0x200000

    .line 635
    .line 636
    .line 637
    goto :goto_25

    .line 638
    :cond_31
    :goto_26
    if-eqz v54, :cond_32

    .line 639
    .line 640
    goto :goto_27

    .line 641
    :cond_32
    move/from16 v16, v49

    .line 642
    .line 643
    :cond_33
    :goto_27
    move/from16 v22, v3

    .line 644
    .line 645
    move/from16 v3, v16

    .line 646
    .line 647
    and-long v23, v36, v45

    .line 648
    .line 649
    cmp-long v16, v23, v17

    .line 650
    .line 651
    if-eqz v16, :cond_34

    .line 652
    .line 653
    move/from16 v16, v5

    .line 654
    .line 655
    iget-object v5, v1, Lq8/V9;->a0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 656
    .line 657
    invoke-virtual {v5, v7}, Landroid/widget/TextView;->setTextColor(I)V

    .line 658
    .line 659
    .line 660
    goto :goto_28

    .line 661
    :cond_34
    move/from16 v16, v5

    .line 662
    .line 663
    :goto_28
    and-long v23, v36, v33

    .line 664
    .line 665
    cmp-long v5, v23, v17

    .line 666
    .line 667
    if-eqz v5, :cond_35

    .line 668
    .line 669
    iget-object v5, v1, Lq8/V9;->a0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 670
    .line 671
    invoke-static {v5, v15}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 672
    .line 673
    .line 674
    iget-object v5, v1, Lq8/V9;->e0:Landroid/view/View;

    .line 675
    .line 676
    check-cast v5, Lcom/apple/android/music/common/views/TintableImageView;

    .line 677
    .line 678
    invoke-virtual {v5, v14}, Landroid/view/View;->setEnabled(Z)V

    .line 679
    .line 680
    .line 681
    iget-object v5, v1, Lq8/V9;->k0:Lcom/apple/android/music/player/NowPlayingContentView;

    .line 682
    .line 683
    invoke-virtual {v5, v11}, Lcom/apple/android/music/player/NowPlayingContentView;->setBackgroundColor(Ljava/lang/String;)V

    .line 684
    .line 685
    .line 686
    :cond_35
    and-long v14, v36, v31

    .line 687
    .line 688
    cmp-long v5, v14, v17

    .line 689
    .line 690
    if-eqz v5, :cond_36

    .line 691
    .line 692
    iget-object v5, v1, Lq8/V9;->a0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 693
    .line 694
    invoke-virtual {v5, v3}, Landroid/view/View;->setVisibility(I)V

    .line 695
    .line 696
    .line 697
    :cond_36
    const-wide/16 v14, 0x4000

    .line 698
    .line 699
    and-long v14, v36, v14

    .line 700
    .line 701
    cmp-long v3, v14, v17

    .line 702
    .line 703
    if-eqz v3, :cond_37

    .line 704
    .line 705
    iget-object v3, v1, Lq8/V9;->c0:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 706
    .line 707
    iget-object v5, v1, Lq8/W9;->y0:LU8/b;

    .line 708
    .line 709
    invoke-virtual {v3, v5}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 710
    .line 711
    .line 712
    iget-object v3, v1, Lq8/V9;->c0:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 713
    .line 714
    iget-object v5, v1, Lq8/W9;->v0:LU8/c;

    .line 715
    .line 716
    invoke-virtual {v3, v5}, Landroid/view/View;->setOnLongClickListener(Landroid/view/View$OnLongClickListener;)V

    .line 717
    .line 718
    .line 719
    iget-object v3, v1, Lq8/V9;->d0:Landroid/view/View;

    .line 720
    .line 721
    check-cast v3, Lcom/apple/android/music/common/views/TintableImageView;

    .line 722
    .line 723
    iget-object v5, v1, Lq8/W9;->x0:LU8/b;

    .line 724
    .line 725
    invoke-virtual {v3, v5}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 726
    .line 727
    .line 728
    iget-object v3, v1, Lq8/V9;->e0:Landroid/view/View;

    .line 729
    .line 730
    check-cast v3, Lcom/apple/android/music/common/views/TintableImageView;

    .line 731
    .line 732
    iget-object v5, v1, Lq8/W9;->w0:LU8/b;

    .line 733
    .line 734
    invoke-virtual {v3, v5}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 735
    .line 736
    .line 737
    :cond_37
    and-long v14, v36, v19

    .line 738
    .line 739
    cmp-long v3, v14, v17

    .line 740
    .line 741
    if-eqz v3, :cond_38

    .line 742
    .line 743
    sget v3, Landroidx/databinding/ViewDataBinding;->L:I

    .line 744
    .line 745
    const/16 v5, 0x15

    .line 746
    .line 747
    if-lt v3, v5, :cond_38

    .line 748
    .line 749
    iget-object v3, v1, Lq8/V9;->d0:Landroid/view/View;

    .line 750
    .line 751
    check-cast v3, Lcom/apple/android/music/common/views/TintableImageView;

    .line 752
    .line 753
    invoke-virtual {v3, v8}, Landroid/widget/ImageView;->setImageTintList(Landroid/content/res/ColorStateList;)V

    .line 754
    .line 755
    .line 756
    iget-object v3, v1, Lq8/V9;->e0:Landroid/view/View;

    .line 757
    .line 758
    check-cast v3, Lcom/apple/android/music/common/views/TintableImageView;

    .line 759
    .line 760
    invoke-virtual {v3, v12}, Landroid/widget/ImageView;->setImageTintList(Landroid/content/res/ColorStateList;)V

    .line 761
    .line 762
    .line 763
    :cond_38
    const-wide/16 v7, 0x4007

    .line 764
    .line 765
    and-long v7, v36, v7

    .line 766
    .line 767
    cmp-long v3, v7, v17

    .line 768
    .line 769
    if-eqz v3, :cond_39

    .line 770
    .line 771
    iget-object v3, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 772
    .line 773
    invoke-interface {v3}, Landroidx/databinding/f;->o()Lq8/kb;

    .line 774
    .line 775
    .line 776
    move-result-object v3

    .line 777
    iget-object v5, v1, Lq8/V9;->d0:Landroid/view/View;

    .line 778
    .line 779
    check-cast v5, Lcom/apple/android/music/common/views/TintableImageView;

    .line 780
    .line 781
    check-cast v3, Lcom/apple/android/music/player/E0;

    .line 782
    .line 783
    invoke-virtual {v3, v5, v0, v10, v9}, Lcom/apple/android/music/player/E0;->Q(Landroid/widget/ImageView;Lcom/apple/android/music/player/Y0;Lcom/apple/android/music/model/PlaybackItem;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 784
    .line 785
    .line 786
    :cond_39
    and-long v7, v36, v43

    .line 787
    .line 788
    cmp-long v0, v7, v17

    .line 789
    .line 790
    if-eqz v0, :cond_3a

    .line 791
    .line 792
    iget-object v0, v1, Lq8/V9;->e0:Landroid/view/View;

    .line 793
    .line 794
    check-cast v0, Lcom/apple/android/music/common/views/TintableImageView;

    .line 795
    .line 796
    invoke-static {v0, v4, v13}, Lcom/apple/android/music/player/e1;->w0(Landroid/widget/ImageView;ZI)V

    .line 797
    .line 798
    .line 799
    :cond_3a
    and-long v3, v36, v55

    .line 800
    .line 801
    cmp-long v0, v3, v17

    .line 802
    .line 803
    if-eqz v0, :cond_3b

    .line 804
    .line 805
    iget-object v0, v1, Lq8/V9;->f0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 806
    .line 807
    invoke-virtual {v0, v6}, Landroid/widget/TextView;->setTextColor(I)V

    .line 808
    .line 809
    .line 810
    :cond_3b
    const-wide/16 v3, 0x5002

    .line 811
    .line 812
    and-long v3, v36, v3

    .line 813
    .line 814
    cmp-long v0, v3, v17

    .line 815
    .line 816
    if-eqz v0, :cond_3c

    .line 817
    .line 818
    iget-object v0, v1, Lq8/V9;->f0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 819
    .line 820
    invoke-static {v0, v2}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 821
    .line 822
    .line 823
    :cond_3c
    and-long v3, v36, v27

    .line 824
    .line 825
    cmp-long v0, v3, v17

    .line 826
    .line 827
    if-eqz v0, :cond_3d

    .line 828
    .line 829
    iget-object v0, v1, Lq8/V9;->f0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 830
    .line 831
    move/from16 v5, v16

    .line 832
    .line 833
    invoke-static {v0, v5, v2}, Lq8/T1;->b(Lcom/apple/android/music/common/views/CustomTextView;ZLjava/lang/CharSequence;)V

    .line 834
    .line 835
    .line 836
    :cond_3d
    const-wide/16 v2, 0x4040

    .line 837
    .line 838
    and-long v2, v36, v2

    .line 839
    .line 840
    cmp-long v0, v2, v17

    .line 841
    .line 842
    if-eqz v0, :cond_3e

    .line 843
    .line 844
    iget-object v0, v1, Lq8/V9;->h0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 845
    .line 846
    move-object/from16 v14, v21

    .line 847
    .line 848
    invoke-static {v0, v14}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 849
    .line 850
    .line 851
    :cond_3e
    and-long v2, v36, v47

    .line 852
    .line 853
    cmp-long v0, v2, v17

    .line 854
    .line 855
    if-eqz v0, :cond_3f

    .line 856
    .line 857
    iget-object v0, v1, Lq8/V9;->h0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 858
    .line 859
    move/from16 v3, v22

    .line 860
    .line 861
    invoke-virtual {v0, v3}, Landroid/view/View;->setVisibility(I)V

    .line 862
    .line 863
    .line 864
    :cond_3f
    and-long v2, v36, v25

    .line 865
    .line 866
    cmp-long v0, v2, v17

    .line 867
    .line 868
    if-eqz v0, :cond_40

    .line 869
    .line 870
    iget-object v0, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 871
    .line 872
    move-object v7, v0

    .line 873
    check-cast v7, Lq8/w0;

    .line 874
    .line 875
    iget-object v8, v1, Lq8/V9;->k0:Lcom/apple/android/music/player/NowPlayingContentView;

    .line 876
    .line 877
    const/4 v14, 0x0

    .line 878
    const/4 v15, 0x0

    .line 879
    const/4 v11, 0x0

    .line 880
    const/4 v12, 0x0

    .line 881
    const/4 v13, 0x0

    .line 882
    const/16 v16, 0x0

    .line 883
    .line 884
    const/16 v17, 0x0

    .line 885
    .line 886
    move-object/from16 v9, v39

    .line 887
    .line 888
    invoke-static/range {v7 .. v17}, Lq8/G0;->m(Lq8/w0;Landroid/view/View;Ljava/lang/String;Lcom/apple/android/music/model/CollectionItemView;Lj7/a;Lcom/apple/android/music/i0;[Ljava/lang/String;Ljava/lang/Integer;Lq8/G0$c;FLcom/apple/android/music/model/ArtworkVariantType;)V

    .line 889
    .line 890
    .line 891
    :cond_40
    return-void

    .line 892
    :catchall_0
    move-exception v0

    .line 893
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 894
    throw v0
.end method

.method public final o0(Lcom/apple/android/music/model/CollectionItemView;)V
    .locals 4

    .line 1
    const/4 v0, 0x2

    .line 2
    invoke-virtual {p0, v0, p1}, Landroidx/databinding/ViewDataBinding;->n0(ILandroidx/databinding/h;)V

    .line 3
    .line 4
    .line 5
    iput-object p1, p0, Lq8/V9;->o0:Lcom/apple/android/music/model/CollectionItemView;

    .line 6
    .line 7
    monitor-enter p0

    .line 8
    :try_start_0
    iget-wide v0, p0, Lq8/W9;->z0:J

    .line 9
    .line 10
    const-wide/16 v2, 0x4

    .line 11
    .line 12
    or-long/2addr v0, v2

    .line 13
    iput-wide v0, p0, Lq8/W9;->z0:J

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
    iput-object p1, p0, Lq8/V9;->n0:Lcom/apple/android/music/model/PlaybackItem;

    .line 6
    .line 7
    monitor-enter p0

    .line 8
    :try_start_0
    iget-wide v0, p0, Lq8/W9;->z0:J

    .line 9
    .line 10
    const-wide/16 v2, 0x2

    .line 11
    .line 12
    or-long/2addr v0, v2

    .line 13
    iput-wide v0, p0, Lq8/W9;->z0:J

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
    iput-object p1, p0, Lq8/V9;->m0:Lcom/apple/android/music/player/e1;

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/W9;->z0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x80

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/W9;->z0:J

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

.method public final r0(Ljava/lang/Integer;)V
    .locals 4

    .line 1
    iput-object p1, p0, Lq8/V9;->s0:Ljava/lang/Integer;

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/W9;->z0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x100

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/W9;->z0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    const/16 p1, 0x10b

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

.method public final s0(Ljava/lang/String;)V
    .locals 4

    .line 1
    iput-object p1, p0, Lq8/V9;->q0:Ljava/lang/String;

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/W9;->z0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x20

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/W9;->z0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    const/16 p1, 0x132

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

.method public final t0(Ljava/lang/String;)V
    .locals 4

    .line 1
    iput-object p1, p0, Lq8/V9;->r0:Ljava/lang/String;

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/W9;->z0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x40

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/W9;->z0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    const/16 p1, 0x133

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

.method public final u0(Lcom/apple/android/music/player/Y0;)V
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, v0, p1}, Landroidx/databinding/ViewDataBinding;->n0(ILandroidx/databinding/h;)V

    .line 3
    .line 4
    .line 5
    iput-object p1, p0, Lq8/V9;->p0:Lcom/apple/android/music/player/Y0;

    .line 6
    .line 7
    monitor-enter p0

    .line 8
    :try_start_0
    iget-wide v0, p0, Lq8/W9;->z0:J

    .line 9
    .line 10
    const-wide/16 v2, 0x1

    .line 11
    .line 12
    or-long/2addr v0, v2

    .line 13
    iput-wide v0, p0, Lq8/W9;->z0:J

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

.method public final v()Z
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-wide v0, p0, Lq8/W9;->z0:J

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

.method public final v0(Ljava/lang/Integer;)V
    .locals 4

    .line 1
    iput-object p1, p0, Lq8/V9;->t0:Ljava/lang/Integer;

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/W9;->z0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x10

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/W9;->z0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    const/16 p1, 0x171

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

.method public final w0(Landroid/content/res/ColorStateList;)V
    .locals 4

    .line 1
    iput-object p1, p0, Lq8/V9;->u0:Landroid/content/res/ColorStateList;

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/W9;->z0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x8

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/W9;->z0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    const/16 p1, 0x1c5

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

.method public final x()V
    .locals 2

    .line 1
    monitor-enter p0

    .line 2
    const-wide/16 v0, 0x4000

    .line 3
    .line 4
    :try_start_0
    iput-wide v0, p0, Lq8/W9;->z0:J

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
