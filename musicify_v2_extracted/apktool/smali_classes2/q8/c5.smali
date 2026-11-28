.class public final Lq8/c5;
.super Lq8/b5;
.source "MusicApp"

# interfaces
.implements LU8/b$a;


# static fields
.field public static final q0:Landroidx/databinding/ViewDataBinding$f;

.field public static final r0:Landroid/util/SparseIntArray;


# instance fields
.field public final m0:LU8/b;

.field public final n0:LU8/b;

.field public final o0:LU8/b;

.field public p0:J


# direct methods
.method static constructor <clinit>()V
    .locals 5

    .line 1
    new-instance v0, Landroidx/databinding/ViewDataBinding$f;

    .line 2
    .line 3
    const/16 v1, 0x11

    .line 4
    .line 5
    invoke-direct {v0, v1}, Landroidx/databinding/ViewDataBinding$f;-><init>(I)V

    .line 6
    .line 7
    .line 8
    sput-object v0, Lq8/c5;->q0:Landroidx/databinding/ViewDataBinding$f;

    .line 9
    .line 10
    const-string v1, "layout_player_buttons"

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
    const v3, 0x7f0d03ef

    .line 23
    .line 24
    .line 25
    filled-new-array {v3}, [I

    .line 26
    .line 27
    .line 28
    move-result-object v3

    .line 29
    const/4 v4, 0x0

    .line 30
    invoke-virtual {v0, v4, v1, v2, v3}, Landroidx/databinding/ViewDataBinding$f;->a(I[Ljava/lang/String;[I[I)V

    .line 31
    .line 32
    .line 33
    const-string v1, "constraint_player_media_controls"

    .line 34
    .line 35
    filled-new-array {v1}, [Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    const/16 v2, 0x9

    .line 40
    .line 41
    filled-new-array {v2}, [I

    .line 42
    .line 43
    .line 44
    move-result-object v2

    .line 45
    const v3, 0x7f0d01e1

    .line 46
    .line 47
    .line 48
    filled-new-array {v3}, [I

    .line 49
    .line 50
    .line 51
    move-result-object v3

    .line 52
    const/4 v4, 0x7

    .line 53
    invoke-virtual {v0, v4, v1, v2, v3}, Landroidx/databinding/ViewDataBinding$f;->a(I[Ljava/lang/String;[I[I)V

    .line 54
    .line 55
    .line 56
    new-instance v0, Landroid/util/SparseIntArray;

    .line 57
    .line 58
    invoke-direct {v0}, Landroid/util/SparseIntArray;-><init>()V

    .line 59
    .line 60
    .line 61
    sput-object v0, Lq8/c5;->r0:Landroid/util/SparseIntArray;

    .line 62
    .line 63
    const v1, 0x7f0a02ce

    .line 64
    .line 65
    .line 66
    const/16 v2, 0xa

    .line 67
    .line 68
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 69
    .line 70
    .line 71
    const v1, 0x7f0a0b4a

    .line 72
    .line 73
    .line 74
    const/16 v2, 0xb

    .line 75
    .line 76
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 77
    .line 78
    .line 79
    const v1, 0x7f0a0ac7

    .line 80
    .line 81
    .line 82
    const/16 v2, 0xc

    .line 83
    .line 84
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 85
    .line 86
    .line 87
    const v1, 0x7f0a0a57

    .line 88
    .line 89
    .line 90
    const/16 v2, 0xd

    .line 91
    .line 92
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 93
    .line 94
    .line 95
    const v1, 0x7f0a0a58

    .line 96
    .line 97
    .line 98
    const/16 v2, 0xe

    .line 99
    .line 100
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 101
    .line 102
    .line 103
    const v1, 0x7f0a0938

    .line 104
    .line 105
    .line 106
    const/16 v2, 0xf

    .line 107
    .line 108
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 109
    .line 110
    .line 111
    const v1, 0x7f0a0919

    .line 112
    .line 113
    .line 114
    const/16 v2, 0x10

    .line 115
    .line 116
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 117
    .line 118
    .line 119
    return-void
.end method

.method public constructor <init>(Landroidx/databinding/f;Landroid/view/View;)V
    .locals 17

    .line 1
    move-object/from16 v2, p2

    .line 2
    .line 3
    sget-object v0, Lq8/c5;->q0:Landroidx/databinding/ViewDataBinding$f;

    .line 4
    .line 5
    sget-object v1, Lq8/c5;->r0:Landroid/util/SparseIntArray;

    .line 6
    .line 7
    const/16 v3, 0x11

    .line 8
    .line 9
    move-object/from16 v4, p1

    .line 10
    .line 11
    invoke-static {v4, v2, v3, v0, v1}, Landroidx/databinding/ViewDataBinding;->C(Landroidx/databinding/f;Landroid/view/View;ILandroidx/databinding/ViewDataBinding$f;Landroid/util/SparseIntArray;)[Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    const/4 v1, 0x0

    .line 16
    aget-object v1, v0, v1

    .line 17
    .line 18
    move-object v3, v1

    .line 19
    check-cast v3, Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 20
    .line 21
    const/4 v1, 0x7

    .line 22
    aget-object v1, v0, v1

    .line 23
    .line 24
    check-cast v1, Landroid/widget/FrameLayout;

    .line 25
    .line 26
    const/16 v5, 0xa

    .line 27
    .line 28
    aget-object v5, v0, v5

    .line 29
    .line 30
    check-cast v5, Landroid/widget/LinearLayout;

    .line 31
    .line 32
    const/4 v5, 0x5

    .line 33
    aget-object v5, v0, v5

    .line 34
    .line 35
    check-cast v5, Landroid/widget/ImageView;

    .line 36
    .line 37
    const/4 v6, 0x6

    .line 38
    aget-object v6, v0, v6

    .line 39
    .line 40
    check-cast v6, Landroid/widget/ImageView;

    .line 41
    .line 42
    const/4 v7, 0x4

    .line 43
    aget-object v7, v0, v7

    .line 44
    .line 45
    check-cast v7, Lcom/apple/android/music/common/views/CustomTextView;

    .line 46
    .line 47
    const/4 v13, 0x3

    .line 48
    aget-object v8, v0, v13

    .line 49
    .line 50
    check-cast v8, Lcom/apple/android/music/common/views/CustomTextView;

    .line 51
    .line 52
    const/16 v9, 0x8

    .line 53
    .line 54
    aget-object v9, v0, v9

    .line 55
    .line 56
    check-cast v9, Lq8/h8;

    .line 57
    .line 58
    const/16 v10, 0x9

    .line 59
    .line 60
    aget-object v10, v0, v10

    .line 61
    .line 62
    check-cast v10, Lq8/t2;

    .line 63
    .line 64
    const/16 v11, 0x10

    .line 65
    .line 66
    aget-object v11, v0, v11

    .line 67
    .line 68
    check-cast v11, Landroidx/recyclerview/widget/RecyclerView;

    .line 69
    .line 70
    const/4 v14, 0x1

    .line 71
    aget-object v11, v0, v14

    .line 72
    .line 73
    check-cast v11, Lcom/google/android/material/card/MaterialCardView;

    .line 74
    .line 75
    const/16 v12, 0xf

    .line 76
    .line 77
    aget-object v12, v0, v12

    .line 78
    .line 79
    check-cast v12, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;

    .line 80
    .line 81
    const/16 v12, 0xd

    .line 82
    .line 83
    aget-object v12, v0, v12

    .line 84
    .line 85
    check-cast v12, Landroid/widget/FrameLayout;

    .line 86
    .line 87
    const/16 v12, 0xe

    .line 88
    .line 89
    aget-object v12, v0, v12

    .line 90
    .line 91
    check-cast v12, Landroid/widget/FrameLayout;

    .line 92
    .line 93
    const/16 v12, 0xc

    .line 94
    .line 95
    aget-object v12, v0, v12

    .line 96
    .line 97
    check-cast v12, Landroid/widget/LinearLayout;

    .line 98
    .line 99
    const/4 v15, 0x2

    .line 100
    aget-object v12, v0, v15

    .line 101
    .line 102
    check-cast v12, Lcom/apple/android/music/player/PlayerTransitionImageView;

    .line 103
    .line 104
    const/16 v16, 0xb

    .line 105
    .line 106
    aget-object v0, v0, v16

    .line 107
    .line 108
    check-cast v0, Landroid/view/TextureView;

    .line 109
    .line 110
    move-object v0, v4

    .line 111
    move-object v4, v1

    .line 112
    move-object v1, v0

    .line 113
    move-object/from16 v0, p0

    .line 114
    .line 115
    invoke-direct/range {v0 .. v12}, Lq8/b5;-><init>(Landroidx/databinding/f;Landroid/view/View;Landroidx/constraintlayout/widget/ConstraintLayout;Landroid/widget/FrameLayout;Landroid/widget/ImageView;Landroid/widget/ImageView;Lcom/apple/android/music/common/views/CustomTextView;Lcom/apple/android/music/common/views/CustomTextView;Lq8/h8;Lq8/t2;Lcom/google/android/material/card/MaterialCardView;Lcom/apple/android/music/player/PlayerTransitionImageView;)V

    .line 116
    .line 117
    .line 118
    const-wide/16 v3, -0x1

    .line 119
    .line 120
    iput-wide v3, v0, Lq8/c5;->p0:J

    .line 121
    .line 122
    iget-object v1, v0, Lq8/b5;->X:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 123
    .line 124
    const/4 v3, 0x0

    .line 125
    invoke-virtual {v1, v3}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 126
    .line 127
    .line 128
    iget-object v1, v0, Lq8/b5;->Y:Landroid/widget/FrameLayout;

    .line 129
    .line 130
    invoke-virtual {v1, v3}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 131
    .line 132
    .line 133
    iget-object v1, v0, Lq8/b5;->Z:Landroid/widget/ImageView;

    .line 134
    .line 135
    invoke-virtual {v1, v3}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 136
    .line 137
    .line 138
    iget-object v1, v0, Lq8/b5;->a0:Landroid/widget/ImageView;

    .line 139
    .line 140
    invoke-virtual {v1, v3}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 141
    .line 142
    .line 143
    iget-object v1, v0, Lq8/b5;->b0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 144
    .line 145
    invoke-virtual {v1, v3}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 146
    .line 147
    .line 148
    iget-object v1, v0, Lq8/b5;->c0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 149
    .line 150
    invoke-virtual {v1, v3}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 151
    .line 152
    .line 153
    iget-object v1, v0, Lq8/b5;->d0:Lq8/h8;

    .line 154
    .line 155
    if-eqz v1, :cond_0

    .line 156
    .line 157
    iput-object v0, v1, Landroidx/databinding/ViewDataBinding;->l:Landroidx/databinding/ViewDataBinding;

    .line 158
    .line 159
    :cond_0
    iget-object v1, v0, Lq8/b5;->e0:Lq8/t2;

    .line 160
    .line 161
    if-eqz v1, :cond_1

    .line 162
    .line 163
    iput-object v0, v1, Landroidx/databinding/ViewDataBinding;->l:Landroidx/databinding/ViewDataBinding;

    .line 164
    .line 165
    :cond_1
    iget-object v1, v0, Lq8/b5;->f0:Lcom/google/android/material/card/MaterialCardView;

    .line 166
    .line 167
    invoke-virtual {v1, v3}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 168
    .line 169
    .line 170
    iget-object v1, v0, Lq8/b5;->g0:Lcom/apple/android/music/player/PlayerTransitionImageView;

    .line 171
    .line 172
    invoke-virtual {v1, v3}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 173
    .line 174
    .line 175
    const v1, 0x7f0a02dc

    .line 176
    .line 177
    .line 178
    invoke-virtual {v2, v1, v0}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 179
    .line 180
    .line 181
    new-instance v1, LU8/b;

    .line 182
    .line 183
    invoke-direct {v1, v0, v14}, LU8/b;-><init>(LU8/b$a;I)V

    .line 184
    .line 185
    .line 186
    iput-object v1, v0, Lq8/c5;->m0:LU8/b;

    .line 187
    .line 188
    new-instance v1, LU8/b;

    .line 189
    .line 190
    invoke-direct {v1, v0, v15}, LU8/b;-><init>(LU8/b$a;I)V

    .line 191
    .line 192
    .line 193
    iput-object v1, v0, Lq8/c5;->n0:LU8/b;

    .line 194
    .line 195
    new-instance v1, LU8/b;

    .line 196
    .line 197
    invoke-direct {v1, v0, v13}, LU8/b;-><init>(LU8/b$a;I)V

    .line 198
    .line 199
    .line 200
    iput-object v1, v0, Lq8/c5;->o0:LU8/b;

    .line 201
    .line 202
    invoke-virtual {v0}, Lq8/c5;->x()V

    .line 203
    .line 204
    .line 205
    return-void
.end method


# virtual methods
.method public final S(IILjava/lang/Object;)Z
    .locals 3

    .line 1
    const/4 v0, 0x1

    .line 2
    if-eqz p1, :cond_7

    .line 3
    .line 4
    if-eq p1, v0, :cond_6

    .line 5
    .line 6
    const/4 v1, 0x2

    .line 7
    if-eq p1, v1, :cond_2

    .line 8
    .line 9
    const/4 v1, 0x3

    .line 10
    if-eq p1, v1, :cond_1

    .line 11
    .line 12
    const/4 v1, 0x4

    .line 13
    if-eq p1, v1, :cond_0

    .line 14
    .line 15
    goto/16 :goto_0

    .line 16
    .line 17
    :cond_0
    check-cast p3, Lq8/t2;

    .line 18
    .line 19
    if-nez p2, :cond_8

    .line 20
    .line 21
    monitor-enter p0

    .line 22
    :try_start_0
    iget-wide p1, p0, Lq8/c5;->p0:J

    .line 23
    .line 24
    const-wide/16 v1, 0x10

    .line 25
    .line 26
    or-long/2addr p1, v1

    .line 27
    iput-wide p1, p0, Lq8/c5;->p0:J

    .line 28
    .line 29
    monitor-exit p0

    .line 30
    return v0

    .line 31
    :catchall_0
    move-exception p1

    .line 32
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 33
    throw p1

    .line 34
    :cond_1
    check-cast p3, Lcom/apple/android/music/model/CollectionItemView;

    .line 35
    .line 36
    if-nez p2, :cond_8

    .line 37
    .line 38
    monitor-enter p0

    .line 39
    :try_start_1
    iget-wide p1, p0, Lq8/c5;->p0:J

    .line 40
    .line 41
    const-wide/16 v1, 0x8

    .line 42
    .line 43
    or-long/2addr p1, v1

    .line 44
    iput-wide p1, p0, Lq8/c5;->p0:J

    .line 45
    .line 46
    monitor-exit p0

    .line 47
    return v0

    .line 48
    :catchall_1
    move-exception p1

    .line 49
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 50
    throw p1

    .line 51
    :cond_2
    check-cast p3, Lcom/apple/android/music/model/PlaybackItem;

    .line 52
    .line 53
    if-nez p2, :cond_3

    .line 54
    .line 55
    monitor-enter p0

    .line 56
    :try_start_2
    iget-wide p1, p0, Lq8/c5;->p0:J

    .line 57
    .line 58
    const-wide/16 v1, 0x4

    .line 59
    .line 60
    or-long/2addr p1, v1

    .line 61
    iput-wide p1, p0, Lq8/c5;->p0:J

    .line 62
    .line 63
    monitor-exit p0

    .line 64
    return v0

    .line 65
    :catchall_2
    move-exception p1

    .line 66
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 67
    throw p1

    .line 68
    :cond_3
    const/16 p1, 0x1b9

    .line 69
    .line 70
    if-ne p2, p1, :cond_4

    .line 71
    .line 72
    monitor-enter p0

    .line 73
    :try_start_3
    iget-wide p1, p0, Lq8/c5;->p0:J

    .line 74
    .line 75
    const-wide/16 v1, 0x80

    .line 76
    .line 77
    or-long/2addr p1, v1

    .line 78
    iput-wide p1, p0, Lq8/c5;->p0:J

    .line 79
    .line 80
    monitor-exit p0

    .line 81
    return v0

    .line 82
    :catchall_3
    move-exception p1

    .line 83
    monitor-exit p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_3

    .line 84
    throw p1

    .line 85
    :cond_4
    const/16 p1, 0x89

    .line 86
    .line 87
    if-ne p2, p1, :cond_5

    .line 88
    .line 89
    monitor-enter p0

    .line 90
    :try_start_4
    iget-wide p1, p0, Lq8/c5;->p0:J

    .line 91
    .line 92
    const-wide/16 v1, 0x100

    .line 93
    .line 94
    or-long/2addr p1, v1

    .line 95
    iput-wide p1, p0, Lq8/c5;->p0:J

    .line 96
    .line 97
    monitor-exit p0

    .line 98
    return v0

    .line 99
    :catchall_4
    move-exception p1

    .line 100
    monitor-exit p0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_4

    .line 101
    throw p1

    .line 102
    :cond_5
    const/16 p1, 0x10f

    .line 103
    .line 104
    if-ne p2, p1, :cond_8

    .line 105
    .line 106
    monitor-enter p0

    .line 107
    :try_start_5
    iget-wide p1, p0, Lq8/c5;->p0:J

    .line 108
    .line 109
    const-wide/16 v1, 0x200

    .line 110
    .line 111
    or-long/2addr p1, v1

    .line 112
    iput-wide p1, p0, Lq8/c5;->p0:J

    .line 113
    .line 114
    monitor-exit p0

    .line 115
    return v0

    .line 116
    :catchall_5
    move-exception p1

    .line 117
    monitor-exit p0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_5

    .line 118
    throw p1

    .line 119
    :cond_6
    check-cast p3, Lq8/h8;

    .line 120
    .line 121
    if-nez p2, :cond_8

    .line 122
    .line 123
    monitor-enter p0

    .line 124
    :try_start_6
    iget-wide p1, p0, Lq8/c5;->p0:J

    .line 125
    .line 126
    const-wide/16 v1, 0x2

    .line 127
    .line 128
    or-long/2addr p1, v1

    .line 129
    iput-wide p1, p0, Lq8/c5;->p0:J

    .line 130
    .line 131
    monitor-exit p0

    .line 132
    return v0

    .line 133
    :catchall_6
    move-exception p1

    .line 134
    monitor-exit p0
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_6

    .line 135
    throw p1

    .line 136
    :cond_7
    check-cast p3, Lcom/apple/android/music/player/Y0;

    .line 137
    .line 138
    if-nez p2, :cond_8

    .line 139
    .line 140
    monitor-enter p0

    .line 141
    :try_start_7
    iget-wide p1, p0, Lq8/c5;->p0:J

    .line 142
    .line 143
    const-wide/16 v1, 0x1

    .line 144
    .line 145
    or-long/2addr p1, v1

    .line 146
    iput-wide p1, p0, Lq8/c5;->p0:J

    .line 147
    .line 148
    monitor-exit p0

    .line 149
    return v0

    .line 150
    :catchall_7
    move-exception p1

    .line 151
    monitor-exit p0
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_7

    .line 152
    throw p1

    .line 153
    :cond_8
    :goto_0
    const/4 p0, 0x0

    .line 154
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
    iget-object p1, p0, Lq8/b5;->h0:Lcom/apple/android/music/player/e1;

    .line 14
    .line 15
    iget-object p2, p0, Lq8/b5;->j0:Lcom/apple/android/music/model/CollectionItemView;

    .line 16
    .line 17
    iget-object p0, p0, Lq8/b5;->i0:Lcom/apple/android/music/model/PlaybackItem;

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
    iget-object p1, p0, Lq8/b5;->h0:Lcom/apple/android/music/player/e1;

    .line 30
    .line 31
    iget-object p0, p0, Lq8/b5;->i0:Lcom/apple/android/music/model/PlaybackItem;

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
    iget-object v0, p0, Lq8/b5;->h0:Lcom/apple/android/music/player/e1;

    .line 44
    .line 45
    iget-object v2, p0, Lq8/b5;->j0:Lcom/apple/android/music/model/CollectionItemView;

    .line 46
    .line 47
    move-object p2, v1

    .line 48
    iget-object v1, p0, Lq8/b5;->i0:Lcom/apple/android/music/model/PlaybackItem;

    .line 49
    .line 50
    iget-object v3, p0, Lq8/b5;->l0:Ljava/lang/String;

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
    .locals 5

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    const/16 v2, 0x14a

    .line 4
    .line 5
    if-ne v2, p1, :cond_0

    .line 6
    .line 7
    check-cast p2, Lcom/apple/android/music/player/Y0;

    .line 8
    .line 9
    invoke-virtual {p0, v0, p2}, Landroidx/databinding/ViewDataBinding;->n0(ILandroidx/databinding/h;)V

    .line 10
    .line 11
    .line 12
    iput-object p2, p0, Lq8/b5;->k0:Lcom/apple/android/music/player/Y0;

    .line 13
    .line 14
    monitor-enter p0

    .line 15
    :try_start_0
    iget-wide p1, p0, Lq8/c5;->p0:J

    .line 16
    .line 17
    const-wide/16 v3, 0x1

    .line 18
    .line 19
    or-long/2addr p1, v3

    .line 20
    iput-wide p1, p0, Lq8/c5;->p0:J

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
    const/16 v2, 0x5c

    .line 34
    .line 35
    if-ne v2, p1, :cond_1

    .line 36
    .line 37
    check-cast p2, Lcom/apple/android/music/model/PlaybackItem;

    .line 38
    .line 39
    const/4 p1, 0x2

    .line 40
    invoke-virtual {p0, p1, p2}, Landroidx/databinding/ViewDataBinding;->n0(ILandroidx/databinding/h;)V

    .line 41
    .line 42
    .line 43
    iput-object p2, p0, Lq8/b5;->i0:Lcom/apple/android/music/model/PlaybackItem;

    .line 44
    .line 45
    monitor-enter p0

    .line 46
    :try_start_2
    iget-wide p1, p0, Lq8/c5;->p0:J

    .line 47
    .line 48
    const-wide/16 v3, 0x4

    .line 49
    .line 50
    or-long/2addr p1, v3

    .line 51
    iput-wide p1, p0, Lq8/c5;->p0:J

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
    const/16 v2, 0x5b

    .line 65
    .line 66
    if-ne v2, p1, :cond_2

    .line 67
    .line 68
    check-cast p2, Lcom/apple/android/music/model/CollectionItemView;

    .line 69
    .line 70
    const/4 p1, 0x3

    .line 71
    invoke-virtual {p0, p1, p2}, Landroidx/databinding/ViewDataBinding;->n0(ILandroidx/databinding/h;)V

    .line 72
    .line 73
    .line 74
    iput-object p2, p0, Lq8/b5;->j0:Lcom/apple/android/music/model/CollectionItemView;

    .line 75
    .line 76
    monitor-enter p0

    .line 77
    :try_start_4
    iget-wide p1, p0, Lq8/c5;->p0:J

    .line 78
    .line 79
    const-wide/16 v3, 0x8

    .line 80
    .line 81
    or-long/2addr p1, v3

    .line 82
    iput-wide p1, p0, Lq8/c5;->p0:J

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
    return v1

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
    check-cast p2, Lcom/apple/android/music/player/e1;

    .line 100
    .line 101
    iput-object p2, p0, Lq8/b5;->h0:Lcom/apple/android/music/player/e1;

    .line 102
    .line 103
    monitor-enter p0

    .line 104
    :try_start_6
    iget-wide p1, p0, Lq8/c5;->p0:J

    .line 105
    .line 106
    const-wide/16 v3, 0x20

    .line 107
    .line 108
    or-long/2addr p1, v3

    .line 109
    iput-wide p1, p0, Lq8/c5;->p0:J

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
    return v1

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
    const/16 v2, 0x15

    .line 123
    .line 124
    if-ne v2, p1, :cond_4

    .line 125
    .line 126
    check-cast p2, Ljava/lang/String;

    .line 127
    .line 128
    iput-object p2, p0, Lq8/b5;->l0:Ljava/lang/String;

    .line 129
    .line 130
    monitor-enter p0

    .line 131
    :try_start_8
    iget-wide p1, p0, Lq8/c5;->p0:J

    .line 132
    .line 133
    const-wide/16 v3, 0x40

    .line 134
    .line 135
    or-long/2addr p1, v3

    .line 136
    iput-wide p1, p0, Lq8/c5;->p0:J

    .line 137
    .line 138
    monitor-exit p0
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_4

    .line 139
    invoke-virtual {p0, v2}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 140
    .line 141
    .line 142
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 143
    .line 144
    .line 145
    return v1

    .line 146
    :catchall_4
    move-exception p1

    .line 147
    :try_start_9
    monitor-exit p0
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_4

    .line 148
    throw p1

    .line 149
    :cond_4
    return v0
.end method

.method public final l()V
    .locals 30

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v2, v1, Lq8/c5;->p0:J

    .line 5
    .line 6
    const-wide/16 v4, 0x0

    .line 7
    .line 8
    iput-wide v4, v1, Lq8/c5;->p0:J

    .line 9
    .line 10
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    iget-object v0, v1, Lq8/b5;->k0:Lcom/apple/android/music/player/Y0;

    .line 12
    .line 13
    iget-object v6, v1, Lq8/b5;->i0:Lcom/apple/android/music/model/PlaybackItem;

    .line 14
    .line 15
    iget-object v7, v1, Lq8/b5;->j0:Lcom/apple/android/music/model/CollectionItemView;

    .line 16
    .line 17
    iget-object v8, v1, Lq8/b5;->h0:Lcom/apple/android/music/player/e1;

    .line 18
    .line 19
    const-wide/16 v9, 0x7a4

    .line 20
    .line 21
    and-long/2addr v9, v2

    .line 22
    cmp-long v9, v9, v4

    .line 23
    .line 24
    const-wide/16 v10, 0x604

    .line 25
    .line 26
    const-wide/16 v12, 0x584

    .line 27
    .line 28
    const-wide/16 v14, 0x404

    .line 29
    .line 30
    const/16 v16, 0x0

    .line 31
    .line 32
    move-wide/from16 v17, v4

    .line 33
    .line 34
    if-eqz v9, :cond_11

    .line 35
    .line 36
    and-long v19, v2, v12

    .line 37
    .line 38
    cmp-long v9, v19, v17

    .line 39
    .line 40
    if-eqz v9, :cond_0

    .line 41
    .line 42
    if-eqz v6, :cond_0

    .line 43
    .line 44
    invoke-interface {v6}, Lcom/apple/android/music/model/CollectionItemView;->isExplicit()Z

    .line 45
    .line 46
    .line 47
    move-result v9

    .line 48
    invoke-interface {v6}, Lcom/apple/android/music/model/CollectionItemView;->getTitle()Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object v19

    .line 52
    goto :goto_0

    .line 53
    :cond_0
    move-object/from16 v19, v16

    .line 54
    .line 55
    const/4 v9, 0x0

    .line 56
    :goto_0
    and-long v20, v2, v10

    .line 57
    .line 58
    cmp-long v20, v20, v17

    .line 59
    .line 60
    const/16 v21, 0x1

    .line 61
    .line 62
    if-eqz v20, :cond_7

    .line 63
    .line 64
    if-eqz v6, :cond_1

    .line 65
    .line 66
    invoke-interface {v6}, Lcom/apple/android/music/model/CollectionItemView;->getLikeState()I

    .line 67
    .line 68
    .line 69
    move-result v22

    .line 70
    move/from16 v5, v22

    .line 71
    .line 72
    :goto_1
    move-wide/from16 v23, v10

    .line 73
    .line 74
    goto :goto_2

    .line 75
    :cond_1
    const/4 v5, 0x0

    .line 76
    goto :goto_1

    .line 77
    :goto_2
    const/4 v10, 0x2

    .line 78
    if-ne v5, v10, :cond_2

    .line 79
    .line 80
    move/from16 v5, v21

    .line 81
    .line 82
    goto :goto_3

    .line 83
    :cond_2
    const/4 v5, 0x0

    .line 84
    :goto_3
    if-eqz v20, :cond_4

    .line 85
    .line 86
    if-eqz v5, :cond_3

    .line 87
    .line 88
    const-wide/32 v10, 0x140000

    .line 89
    .line 90
    .line 91
    :goto_4
    or-long/2addr v2, v10

    .line 92
    goto :goto_5

    .line 93
    :cond_3
    const-wide/32 v10, 0xa0000

    .line 94
    .line 95
    .line 96
    goto :goto_4

    .line 97
    :cond_4
    :goto_5
    iget-object v10, v1, Lq8/b5;->Z:Landroid/widget/ImageView;

    .line 98
    .line 99
    invoke-virtual {v10}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 100
    .line 101
    .line 102
    move-result-object v10

    .line 103
    if-eqz v5, :cond_5

    .line 104
    .line 105
    const v11, 0x7f0805f8

    .line 106
    .line 107
    .line 108
    :goto_6
    invoke-static {v10, v11}, LBj/a;->f(Landroid/content/Context;I)Landroid/graphics/drawable/Drawable;

    .line 109
    .line 110
    .line 111
    move-result-object v10

    .line 112
    goto :goto_7

    .line 113
    :cond_5
    const v11, 0x7f0805f7

    .line 114
    .line 115
    .line 116
    goto :goto_6

    .line 117
    :goto_7
    if-eqz v5, :cond_6

    .line 118
    .line 119
    iget-object v5, v1, Lq8/b5;->Z:Landroid/widget/ImageView;

    .line 120
    .line 121
    invoke-virtual {v5}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 122
    .line 123
    .line 124
    move-result-object v5

    .line 125
    const v11, 0x7f140b6e

    .line 126
    .line 127
    .line 128
    :goto_8
    invoke-virtual {v5, v11}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 129
    .line 130
    .line 131
    move-result-object v5

    .line 132
    goto :goto_9

    .line 133
    :cond_6
    iget-object v5, v1, Lq8/b5;->Z:Landroid/widget/ImageView;

    .line 134
    .line 135
    invoke-virtual {v5}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 136
    .line 137
    .line 138
    move-result-object v5

    .line 139
    const v11, 0x7f140558

    .line 140
    .line 141
    .line 142
    goto :goto_8

    .line 143
    :cond_7
    move-wide/from16 v23, v10

    .line 144
    .line 145
    move-object/from16 v5, v16

    .line 146
    .line 147
    move-object v10, v5

    .line 148
    :goto_9
    and-long v25, v2, v14

    .line 149
    .line 150
    cmp-long v11, v25, v17

    .line 151
    .line 152
    if-eqz v11, :cond_10

    .line 153
    .line 154
    if-eqz v6, :cond_8

    .line 155
    .line 156
    invoke-interface {v6}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 157
    .line 158
    .line 159
    move-result v20

    .line 160
    invoke-interface {v6}, Lcom/apple/android/music/model/CollectionItemView;->getArtworkBGColor()Ljava/lang/String;

    .line 161
    .line 162
    .line 163
    move-result-object v22

    .line 164
    goto :goto_a

    .line 165
    :cond_8
    move-object/from16 v22, v16

    .line 166
    .line 167
    const/16 v20, 0x0

    .line 168
    .line 169
    :goto_a
    invoke-static/range {v20 .. v20}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 170
    .line 171
    .line 172
    move-result-object v20

    .line 173
    invoke-static/range {v20 .. v20}, Lcom/apple/android/music/collection/mediaapi/controller/b$c;->a(Ljava/lang/Integer;)Z

    .line 174
    .line 175
    .line 176
    move-result v20

    .line 177
    move-wide/from16 v25, v12

    .line 178
    .line 179
    invoke-static/range {v22 .. v22}, Lcom/apple/android/music/utils/F;->o(Ljava/lang/String;)I

    .line 180
    .line 181
    .line 182
    move-result v12

    .line 183
    if-eqz v11, :cond_a

    .line 184
    .line 185
    if-eqz v20, :cond_9

    .line 186
    .line 187
    const-wide/32 v27, 0x401000

    .line 188
    .line 189
    .line 190
    :goto_b
    or-long v2, v2, v27

    .line 191
    .line 192
    goto :goto_c

    .line 193
    :cond_9
    const-wide/32 v27, 0x200800

    .line 194
    .line 195
    .line 196
    goto :goto_b

    .line 197
    :cond_a
    :goto_c
    if-eqz v20, :cond_b

    .line 198
    .line 199
    const/4 v11, 0x0

    .line 200
    goto :goto_d

    .line 201
    :cond_b
    const/16 v11, 0x8

    .line 202
    .line 203
    :goto_d
    if-eqz v20, :cond_c

    .line 204
    .line 205
    iget-object v13, v1, Lq8/b5;->a0:Landroid/widget/ImageView;

    .line 206
    .line 207
    invoke-virtual {v13}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 208
    .line 209
    .line 210
    move-result-object v13

    .line 211
    move-wide/from16 v27, v14

    .line 212
    .line 213
    const v14, 0x7f070616

    .line 214
    .line 215
    .line 216
    :goto_e
    invoke-virtual {v13, v14}, Landroid/content/res/Resources;->getDimension(I)F

    .line 217
    .line 218
    .line 219
    move-result v13

    .line 220
    goto :goto_f

    .line 221
    :cond_c
    move-wide/from16 v27, v14

    .line 222
    .line 223
    iget-object v13, v1, Lq8/b5;->a0:Landroid/widget/ImageView;

    .line 224
    .line 225
    invoke-virtual {v13}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 226
    .line 227
    .line 228
    move-result-object v13

    .line 229
    const v14, 0x7f0700e6

    .line 230
    .line 231
    .line 232
    goto :goto_e

    .line 233
    :goto_f
    const/4 v14, -0x1

    .line 234
    if-eq v12, v14, :cond_d

    .line 235
    .line 236
    goto :goto_10

    .line 237
    :cond_d
    const/16 v21, 0x0

    .line 238
    .line 239
    :goto_10
    and-long v14, v2, v27

    .line 240
    .line 241
    cmp-long v14, v14, v17

    .line 242
    .line 243
    if-eqz v14, :cond_e

    .line 244
    .line 245
    if-eqz v21, :cond_f

    .line 246
    .line 247
    const-wide/32 v14, 0x14000

    .line 248
    .line 249
    .line 250
    :goto_11
    or-long/2addr v2, v14

    .line 251
    :cond_e
    move v14, v9

    .line 252
    move-object v9, v5

    .line 253
    move v5, v13

    .line 254
    move v13, v12

    .line 255
    move v12, v11

    .line 256
    move-object v11, v10

    .line 257
    move v10, v14

    .line 258
    move-object/from16 v14, v19

    .line 259
    .line 260
    goto :goto_12

    .line 261
    :cond_f
    const-wide/32 v14, 0xa000

    .line 262
    .line 263
    .line 264
    goto :goto_11

    .line 265
    :cond_10
    move-wide/from16 v25, v12

    .line 266
    .line 267
    move-wide/from16 v27, v14

    .line 268
    .line 269
    move-object v11, v10

    .line 270
    move-object/from16 v14, v19

    .line 271
    .line 272
    const/4 v12, 0x0

    .line 273
    const/4 v13, 0x0

    .line 274
    const/16 v21, 0x0

    .line 275
    .line 276
    move v10, v9

    .line 277
    move-object v9, v5

    .line 278
    const/4 v5, 0x0

    .line 279
    goto :goto_12

    .line 280
    :cond_11
    move-wide/from16 v23, v10

    .line 281
    .line 282
    move-wide/from16 v25, v12

    .line 283
    .line 284
    move-wide/from16 v27, v14

    .line 285
    .line 286
    move-object/from16 v9, v16

    .line 287
    .line 288
    move-object v11, v9

    .line 289
    move-object v14, v11

    .line 290
    const/4 v5, 0x0

    .line 291
    const/4 v10, 0x0

    .line 292
    const/4 v12, 0x0

    .line 293
    const/4 v13, 0x0

    .line 294
    const/16 v21, 0x0

    .line 295
    .line 296
    :goto_12
    const-wide/16 v19, 0x408

    .line 297
    .line 298
    and-long v19, v2, v19

    .line 299
    .line 300
    cmp-long v15, v19, v17

    .line 301
    .line 302
    const-wide/16 v19, 0x424

    .line 303
    .line 304
    and-long v19, v2, v19

    .line 305
    .line 306
    cmp-long v19, v19, v17

    .line 307
    .line 308
    if-eqz v19, :cond_12

    .line 309
    .line 310
    if-eqz v8, :cond_12

    .line 311
    .line 312
    invoke-static {v6}, Lcom/apple/android/music/player/e1;->y0(Lcom/apple/android/music/model/PlaybackItem;)Ljava/lang/String;

    .line 313
    .line 314
    .line 315
    move-result-object v16

    .line 316
    :cond_12
    move-object/from16 v29, v16

    .line 317
    .line 318
    and-long v27, v2, v27

    .line 319
    .line 320
    cmp-long v16, v27, v17

    .line 321
    .line 322
    if-eqz v16, :cond_15

    .line 323
    .line 324
    const v4, 0x7f06002e

    .line 325
    .line 326
    .line 327
    move-wide/from16 v27, v2

    .line 328
    .line 329
    if-eqz v21, :cond_13

    .line 330
    .line 331
    move v2, v13

    .line 332
    goto :goto_13

    .line 333
    :cond_13
    iget-object v2, v1, Lq8/b5;->f0:Lcom/google/android/material/card/MaterialCardView;

    .line 334
    .line 335
    invoke-static {v2, v4}, Landroidx/databinding/ViewDataBinding;->p(Landroid/view/View;I)I

    .line 336
    .line 337
    .line 338
    move-result v2

    .line 339
    :goto_13
    if-eqz v21, :cond_14

    .line 340
    .line 341
    goto :goto_14

    .line 342
    :cond_14
    iget-object v3, v1, Lq8/b5;->g0:Lcom/apple/android/music/player/PlayerTransitionImageView;

    .line 343
    .line 344
    invoke-static {v3, v4}, Landroidx/databinding/ViewDataBinding;->p(Landroid/view/View;I)I

    .line 345
    .line 346
    .line 347
    move-result v13

    .line 348
    goto :goto_14

    .line 349
    :cond_15
    move-wide/from16 v27, v2

    .line 350
    .line 351
    const/4 v2, 0x0

    .line 352
    const/4 v13, 0x0

    .line 353
    :goto_14
    and-long v3, v27, v23

    .line 354
    .line 355
    cmp-long v3, v3, v17

    .line 356
    .line 357
    if-eqz v3, :cond_17

    .line 358
    .line 359
    sget v3, Landroidx/databinding/ViewDataBinding;->L:I

    .line 360
    .line 361
    const/4 v4, 0x4

    .line 362
    if-lt v3, v4, :cond_16

    .line 363
    .line 364
    iget-object v3, v1, Lq8/b5;->Z:Landroid/widget/ImageView;

    .line 365
    .line 366
    invoke-virtual {v3, v9}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 367
    .line 368
    .line 369
    :cond_16
    iget-object v3, v1, Lq8/b5;->Z:Landroid/widget/ImageView;

    .line 370
    .line 371
    invoke-virtual {v3, v11}, Landroid/widget/ImageView;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 372
    .line 373
    .line 374
    :cond_17
    const-wide/16 v3, 0x400

    .line 375
    .line 376
    and-long v3, v27, v3

    .line 377
    .line 378
    cmp-long v3, v3, v17

    .line 379
    .line 380
    if-eqz v3, :cond_18

    .line 381
    .line 382
    iget-object v3, v1, Lq8/b5;->Z:Landroid/widget/ImageView;

    .line 383
    .line 384
    iget-object v4, v1, Lq8/c5;->n0:LU8/b;

    .line 385
    .line 386
    invoke-virtual {v3, v4}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 387
    .line 388
    .line 389
    iget-object v3, v1, Lq8/b5;->a0:Landroid/widget/ImageView;

    .line 390
    .line 391
    iget-object v4, v1, Lq8/c5;->o0:LU8/b;

    .line 392
    .line 393
    invoke-virtual {v3, v4}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 394
    .line 395
    .line 396
    iget-object v3, v1, Lq8/b5;->b0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 397
    .line 398
    iget-object v4, v1, Lq8/c5;->m0:LU8/b;

    .line 399
    .line 400
    invoke-virtual {v3, v4}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 401
    .line 402
    .line 403
    iget-object v3, v1, Lq8/b5;->g0:Lcom/apple/android/music/player/PlayerTransitionImageView;

    .line 404
    .line 405
    const/4 v4, 0x0

    .line 406
    invoke-virtual {v3, v4}, Lcom/apple/android/music/common/CustomImageView;->setDefaultBackgroundVisible(Z)V

    .line 407
    .line 408
    .line 409
    :cond_18
    if-eqz v16, :cond_19

    .line 410
    .line 411
    iget-object v3, v1, Lq8/b5;->Z:Landroid/widget/ImageView;

    .line 412
    .line 413
    invoke-virtual {v3, v12}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 414
    .line 415
    .line 416
    iget-object v3, v1, Lq8/b5;->a0:Landroid/widget/ImageView;

    .line 417
    .line 418
    invoke-static {v3, v5}, LI2/f;->e(Landroid/view/View;F)V

    .line 419
    .line 420
    .line 421
    iget-object v3, v1, Lq8/b5;->e0:Lq8/t2;

    .line 422
    .line 423
    invoke-virtual {v3, v6}, Lq8/t2;->p0(Lcom/apple/android/music/model/PlaybackItem;)V

    .line 424
    .line 425
    .line 426
    iget-object v3, v1, Lq8/b5;->f0:Lcom/google/android/material/card/MaterialCardView;

    .line 427
    .line 428
    invoke-virtual {v3, v2}, Lcom/google/android/material/card/MaterialCardView;->setCardBackgroundColor(I)V

    .line 429
    .line 430
    .line 431
    iget-object v2, v1, Lq8/b5;->g0:Lcom/apple/android/music/player/PlayerTransitionImageView;

    .line 432
    .line 433
    new-instance v3, Landroid/graphics/drawable/ColorDrawable;

    .line 434
    .line 435
    invoke-direct {v3, v13}, Landroid/graphics/drawable/ColorDrawable;-><init>(I)V

    .line 436
    .line 437
    .line 438
    invoke-virtual {v2, v3}, Landroid/view/View;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 439
    .line 440
    .line 441
    :cond_19
    if-eqz v19, :cond_1a

    .line 442
    .line 443
    iget-object v2, v1, Lq8/b5;->b0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 444
    .line 445
    move-object/from16 v3, v29

    .line 446
    .line 447
    invoke-static {v2, v3}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 448
    .line 449
    .line 450
    :cond_1a
    const-wide/16 v2, 0x484

    .line 451
    .line 452
    and-long v2, v27, v2

    .line 453
    .line 454
    cmp-long v2, v2, v17

    .line 455
    .line 456
    if-eqz v2, :cond_1b

    .line 457
    .line 458
    iget-object v2, v1, Lq8/b5;->c0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 459
    .line 460
    invoke-static {v2, v14}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 461
    .line 462
    .line 463
    :cond_1b
    and-long v2, v27, v25

    .line 464
    .line 465
    cmp-long v2, v2, v17

    .line 466
    .line 467
    if-eqz v2, :cond_1c

    .line 468
    .line 469
    iget-object v2, v1, Lq8/b5;->c0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 470
    .line 471
    invoke-static {v2, v10, v14}, Lq8/T1;->b(Lcom/apple/android/music/common/views/CustomTextView;ZLjava/lang/CharSequence;)V

    .line 472
    .line 473
    .line 474
    :cond_1c
    const-wide/16 v2, 0x420

    .line 475
    .line 476
    and-long v2, v27, v2

    .line 477
    .line 478
    cmp-long v2, v2, v17

    .line 479
    .line 480
    if-eqz v2, :cond_1d

    .line 481
    .line 482
    iget-object v2, v1, Lq8/b5;->d0:Lq8/h8;

    .line 483
    .line 484
    invoke-virtual {v2, v8}, Lq8/h8;->o0(Lcom/apple/android/music/player/e1;)V

    .line 485
    .line 486
    .line 487
    iget-object v2, v1, Lq8/b5;->e0:Lq8/t2;

    .line 488
    .line 489
    invoke-virtual {v2, v8}, Lq8/t2;->q0(Lcom/apple/android/music/player/e1;)V

    .line 490
    .line 491
    .line 492
    :cond_1d
    const-wide/16 v2, 0x401

    .line 493
    .line 494
    and-long v2, v27, v2

    .line 495
    .line 496
    cmp-long v2, v2, v17

    .line 497
    .line 498
    if-eqz v2, :cond_1e

    .line 499
    .line 500
    iget-object v2, v1, Lq8/b5;->d0:Lq8/h8;

    .line 501
    .line 502
    invoke-virtual {v2, v0}, Lq8/h8;->p0(Lcom/apple/android/music/player/Y0;)V

    .line 503
    .line 504
    .line 505
    iget-object v2, v1, Lq8/b5;->e0:Lq8/t2;

    .line 506
    .line 507
    invoke-virtual {v2, v0}, Lq8/t2;->w0(Lcom/apple/android/music/player/Y0;)V

    .line 508
    .line 509
    .line 510
    :cond_1e
    if-eqz v15, :cond_1f

    .line 511
    .line 512
    iget-object v0, v1, Lq8/b5;->e0:Lq8/t2;

    .line 513
    .line 514
    invoke-virtual {v0, v7}, Lq8/t2;->o0(Lcom/apple/android/music/model/CollectionItemView;)V

    .line 515
    .line 516
    .line 517
    :cond_1f
    iget-object v0, v1, Lq8/b5;->d0:Lq8/h8;

    .line 518
    .line 519
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->m()V

    .line 520
    .line 521
    .line 522
    iget-object v0, v1, Lq8/b5;->e0:Lq8/t2;

    .line 523
    .line 524
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->m()V

    .line 525
    .line 526
    .line 527
    return-void

    .line 528
    :catchall_0
    move-exception v0

    .line 529
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 530
    throw v0
.end method

.method public final v()Z
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-wide v0, p0, Lq8/c5;->p0:J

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
    iget-object v0, p0, Lq8/b5;->d0:Lq8/h8;

    .line 17
    .line 18
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->v()Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-eqz v0, :cond_1

    .line 23
    .line 24
    return v1

    .line 25
    :cond_1
    iget-object p0, p0, Lq8/b5;->e0:Lq8/t2;

    .line 26
    .line 27
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->v()Z

    .line 28
    .line 29
    .line 30
    move-result p0

    .line 31
    if-eqz p0, :cond_2

    .line 32
    .line 33
    return v1

    .line 34
    :cond_2
    const/4 p0, 0x0

    .line 35
    return p0

    .line 36
    :goto_0
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 37
    throw v0
.end method

.method public final x()V
    .locals 2

    .line 1
    monitor-enter p0

    .line 2
    const-wide/16 v0, 0x400

    .line 3
    .line 4
    :try_start_0
    iput-wide v0, p0, Lq8/c5;->p0:J

    .line 5
    .line 6
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 7
    iget-object v0, p0, Lq8/b5;->d0:Lq8/h8;

    .line 8
    .line 9
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->x()V

    .line 10
    .line 11
    .line 12
    iget-object v0, p0, Lq8/b5;->e0:Lq8/t2;

    .line 13
    .line 14
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->x()V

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
    move-exception v0

    .line 22
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 23
    throw v0
.end method
