.class public final Lq8/u2;
.super Lq8/t2;
.source "MusicApp"

# interfaces
.implements LU8/b$a;


# static fields
.field public static final E0:Landroidx/databinding/ViewDataBinding$f;

.field public static final F0:Landroid/util/SparseIntArray;


# instance fields
.field public final A0:LU8/b;

.field public final B0:LU8/b;

.field public final C0:LU8/b;

.field public D0:J

.field public final y0:LU8/b;

.field public final z0:LU8/b;


# direct methods
.method static constructor <clinit>()V
    .locals 5

    .line 1
    new-instance v0, Landroidx/databinding/ViewDataBinding$f;

    .line 2
    .line 3
    const/16 v1, 0xf

    .line 4
    .line 5
    invoke-direct {v0, v1}, Landroidx/databinding/ViewDataBinding$f;-><init>(I)V

    .line 6
    .line 7
    .line 8
    sput-object v0, Lq8/u2;->E0:Landroidx/databinding/ViewDataBinding$f;

    .line 9
    .line 10
    const-string v1, "player_progress_seek_bar"

    .line 11
    .line 12
    const-string v2, "player_live_radio_seek_bar"

    .line 13
    .line 14
    filled-new-array {v1, v2}, [Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    const/16 v2, 0xc

    .line 19
    .line 20
    const/16 v3, 0xd

    .line 21
    .line 22
    filled-new-array {v2, v3}, [I

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    const v3, 0x7f0d04ae

    .line 27
    .line 28
    .line 29
    const v4, 0x7f0d04ad

    .line 30
    .line 31
    .line 32
    filled-new-array {v3, v4}, [I

    .line 33
    .line 34
    .line 35
    move-result-object v3

    .line 36
    const/4 v4, 0x0

    .line 37
    invoke-virtual {v0, v4, v1, v2, v3}, Landroidx/databinding/ViewDataBinding$f;->a(I[Ljava/lang/String;[I[I)V

    .line 38
    .line 39
    .line 40
    new-instance v0, Landroid/util/SparseIntArray;

    .line 41
    .line 42
    invoke-direct {v0}, Landroid/util/SparseIntArray;-><init>()V

    .line 43
    .line 44
    .line 45
    sput-object v0, Lq8/u2;->F0:Landroid/util/SparseIntArray;

    .line 46
    .line 47
    const v1, 0x7f0a09d0

    .line 48
    .line 49
    .line 50
    const/16 v2, 0xe

    .line 51
    .line 52
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 53
    .line 54
    .line 55
    return-void
.end method

.method public constructor <init>(Landroidx/databinding/f;Landroid/view/View;)V
    .locals 21

    .line 1
    move-object/from16 v2, p2

    .line 2
    .line 3
    sget-object v0, Lq8/u2;->E0:Landroidx/databinding/ViewDataBinding$f;

    .line 4
    .line 5
    sget-object v1, Lq8/u2;->F0:Landroid/util/SparseIntArray;

    .line 6
    .line 7
    const/16 v3, 0xf

    .line 8
    .line 9
    move-object/from16 v4, p1

    .line 10
    .line 11
    invoke-static {v4, v2, v3, v0, v1}, Landroidx/databinding/ViewDataBinding;->C(Landroidx/databinding/f;Landroid/view/View;ILandroidx/databinding/ViewDataBinding$f;Landroid/util/SparseIntArray;)[Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v16

    .line 15
    const/4 v0, 0x6

    .line 16
    aget-object v0, v16, v0

    .line 17
    .line 18
    move-object v3, v0

    .line 19
    check-cast v3, Landroid/widget/ImageView;

    .line 20
    .line 21
    const/16 v0, 0xd

    .line 22
    .line 23
    aget-object v0, v16, v0

    .line 24
    .line 25
    check-cast v0, Lq8/nb;

    .line 26
    .line 27
    const/16 v1, 0x8

    .line 28
    .line 29
    aget-object v1, v16, v1

    .line 30
    .line 31
    move-object v5, v1

    .line 32
    check-cast v5, Lcom/apple/android/music/player/mediarouter/cast/CustomMediaRouteButton;

    .line 33
    .line 34
    const/4 v1, 0x3

    .line 35
    aget-object v6, v16, v1

    .line 36
    .line 37
    check-cast v6, Lcom/apple/android/music/common/views/TintableImageView;

    .line 38
    .line 39
    const/16 v7, 0xa

    .line 40
    .line 41
    aget-object v7, v16, v7

    .line 42
    .line 43
    check-cast v7, Lcom/apple/android/music/common/views/CustomTextView;

    .line 44
    .line 45
    const/4 v8, 0x1

    .line 46
    aget-object v9, v16, v8

    .line 47
    .line 48
    check-cast v9, Landroid/widget/ImageView;

    .line 49
    .line 50
    const/4 v10, 0x4

    .line 51
    aget-object v11, v16, v10

    .line 52
    .line 53
    check-cast v11, Landroid/widget/ImageView;

    .line 54
    .line 55
    const/4 v12, 0x5

    .line 56
    aget-object v13, v16, v12

    .line 57
    .line 58
    check-cast v13, Landroid/widget/ImageView;

    .line 59
    .line 60
    const/4 v14, 0x2

    .line 61
    aget-object v15, v16, v14

    .line 62
    .line 63
    check-cast v15, Lcom/apple/android/music/common/views/TintableImageView;

    .line 64
    .line 65
    const/16 v17, 0xb

    .line 66
    .line 67
    aget-object v17, v16, v17

    .line 68
    .line 69
    check-cast v17, Lcom/apple/android/music/common/views/CustomTextView;

    .line 70
    .line 71
    const/16 v18, 0xc

    .line 72
    .line 73
    aget-object v18, v16, v18

    .line 74
    .line 75
    check-cast v18, Lq8/pb;

    .line 76
    .line 77
    const/16 v19, 0x9

    .line 78
    .line 79
    aget-object v19, v16, v19

    .line 80
    .line 81
    check-cast v19, Landroid/widget/LinearLayout;

    .line 82
    .line 83
    const/16 v20, 0xe

    .line 84
    .line 85
    aget-object v20, v16, v20

    .line 86
    .line 87
    check-cast v20, Landroid/widget/ImageView;

    .line 88
    .line 89
    const/16 v20, 0x7

    .line 90
    .line 91
    aget-object v20, v16, v20

    .line 92
    .line 93
    check-cast v20, Landroid/widget/ImageView;

    .line 94
    .line 95
    move-object v1, v4

    .line 96
    move-object v8, v9

    .line 97
    move-object v9, v11

    .line 98
    move-object v10, v13

    .line 99
    move-object v11, v15

    .line 100
    move-object/from16 v12, v17

    .line 101
    .line 102
    move-object/from16 v13, v18

    .line 103
    .line 104
    move-object/from16 v14, v19

    .line 105
    .line 106
    move-object/from16 v15, v20

    .line 107
    .line 108
    move-object v4, v0

    .line 109
    move-object/from16 v0, p0

    .line 110
    .line 111
    invoke-direct/range {v0 .. v15}, Lq8/t2;-><init>(Landroidx/databinding/f;Landroid/view/View;Landroid/widget/ImageView;Lq8/nb;Lcom/apple/android/music/player/mediarouter/cast/CustomMediaRouteButton;Lcom/apple/android/music/common/views/TintableImageView;Lcom/apple/android/music/common/views/CustomTextView;Landroid/widget/ImageView;Landroid/widget/ImageView;Landroid/widget/ImageView;Lcom/apple/android/music/common/views/TintableImageView;Lcom/apple/android/music/common/views/CustomTextView;Lq8/pb;Landroid/widget/LinearLayout;Landroid/widget/ImageView;)V

    .line 112
    .line 113
    .line 114
    const-wide/16 v3, -0x1

    .line 115
    .line 116
    iput-wide v3, v0, Lq8/u2;->D0:J

    .line 117
    .line 118
    const-class v1, Lq8/kb;

    .line 119
    .line 120
    invoke-virtual {v0, v1}, Landroidx/databinding/ViewDataBinding;->k(Ljava/lang/Class;)V

    .line 121
    .line 122
    .line 123
    iget-object v1, v0, Lq8/t2;->X:Landroid/widget/ImageView;

    .line 124
    .line 125
    const/4 v3, 0x0

    .line 126
    invoke-virtual {v1, v3}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 127
    .line 128
    .line 129
    iget-object v1, v0, Lq8/t2;->Y:Lq8/nb;

    .line 130
    .line 131
    if-eqz v1, :cond_0

    .line 132
    .line 133
    iput-object v0, v1, Landroidx/databinding/ViewDataBinding;->l:Landroidx/databinding/ViewDataBinding;

    .line 134
    .line 135
    :cond_0
    const/4 v1, 0x0

    .line 136
    aget-object v1, v16, v1

    .line 137
    .line 138
    check-cast v1, Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 139
    .line 140
    invoke-virtual {v1, v3}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 141
    .line 142
    .line 143
    iget-object v1, v0, Lq8/t2;->Z:Lcom/apple/android/music/player/mediarouter/cast/CustomMediaRouteButton;

    .line 144
    .line 145
    invoke-virtual {v1, v3}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 146
    .line 147
    .line 148
    iget-object v1, v0, Lq8/t2;->a0:Lcom/apple/android/music/common/views/TintableImageView;

    .line 149
    .line 150
    invoke-virtual {v1, v3}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 151
    .line 152
    .line 153
    iget-object v1, v0, Lq8/t2;->b0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 154
    .line 155
    invoke-virtual {v1, v3}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 156
    .line 157
    .line 158
    iget-object v1, v0, Lq8/t2;->c0:Landroid/widget/ImageView;

    .line 159
    .line 160
    invoke-virtual {v1, v3}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 161
    .line 162
    .line 163
    iget-object v1, v0, Lq8/t2;->d0:Landroid/widget/ImageView;

    .line 164
    .line 165
    invoke-virtual {v1, v3}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 166
    .line 167
    .line 168
    iget-object v1, v0, Lq8/t2;->e0:Landroid/widget/ImageView;

    .line 169
    .line 170
    invoke-virtual {v1, v3}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 171
    .line 172
    .line 173
    iget-object v1, v0, Lq8/t2;->f0:Lcom/apple/android/music/common/views/TintableImageView;

    .line 174
    .line 175
    invoke-virtual {v1, v3}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 176
    .line 177
    .line 178
    iget-object v1, v0, Lq8/t2;->g0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 179
    .line 180
    invoke-virtual {v1, v3}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 181
    .line 182
    .line 183
    iget-object v1, v0, Lq8/t2;->h0:Lq8/pb;

    .line 184
    .line 185
    if-eqz v1, :cond_1

    .line 186
    .line 187
    iput-object v0, v1, Landroidx/databinding/ViewDataBinding;->l:Landroidx/databinding/ViewDataBinding;

    .line 188
    .line 189
    :cond_1
    iget-object v1, v0, Lq8/t2;->i0:Landroid/widget/LinearLayout;

    .line 190
    .line 191
    invoke-virtual {v1, v3}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 192
    .line 193
    .line 194
    iget-object v1, v0, Lq8/t2;->j0:Landroid/widget/ImageView;

    .line 195
    .line 196
    invoke-virtual {v1, v3}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 197
    .line 198
    .line 199
    const v1, 0x7f0a02dc

    .line 200
    .line 201
    .line 202
    invoke-virtual {v2, v1, v0}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 203
    .line 204
    .line 205
    new-instance v1, LU8/b;

    .line 206
    .line 207
    const/4 v2, 0x2

    .line 208
    invoke-direct {v1, v0, v2}, LU8/b;-><init>(LU8/b$a;I)V

    .line 209
    .line 210
    .line 211
    iput-object v1, v0, Lq8/u2;->y0:LU8/b;

    .line 212
    .line 213
    new-instance v1, LU8/b;

    .line 214
    .line 215
    const/4 v2, 0x5

    .line 216
    invoke-direct {v1, v0, v2}, LU8/b;-><init>(LU8/b$a;I)V

    .line 217
    .line 218
    .line 219
    iput-object v1, v0, Lq8/u2;->z0:LU8/b;

    .line 220
    .line 221
    new-instance v1, LU8/b;

    .line 222
    .line 223
    const/4 v2, 0x3

    .line 224
    invoke-direct {v1, v0, v2}, LU8/b;-><init>(LU8/b$a;I)V

    .line 225
    .line 226
    .line 227
    iput-object v1, v0, Lq8/u2;->A0:LU8/b;

    .line 228
    .line 229
    new-instance v1, LU8/b;

    .line 230
    .line 231
    const/4 v2, 0x1

    .line 232
    invoke-direct {v1, v0, v2}, LU8/b;-><init>(LU8/b$a;I)V

    .line 233
    .line 234
    .line 235
    iput-object v1, v0, Lq8/u2;->B0:LU8/b;

    .line 236
    .line 237
    new-instance v1, LU8/b;

    .line 238
    .line 239
    const/4 v2, 0x4

    .line 240
    invoke-direct {v1, v0, v2}, LU8/b;-><init>(LU8/b$a;I)V

    .line 241
    .line 242
    .line 243
    iput-object v1, v0, Lq8/u2;->C0:LU8/b;

    .line 244
    .line 245
    invoke-virtual {v0}, Lq8/u2;->x()V

    .line 246
    .line 247
    .line 248
    return-void
.end method


# virtual methods
.method public final S(IILjava/lang/Object;)Z
    .locals 3

    .line 1
    const/4 v0, 0x1

    .line 2
    if-eqz p1, :cond_6

    .line 3
    .line 4
    if-eq p1, v0, :cond_3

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
    check-cast p3, Lcom/apple/android/music/model/CollectionItemView;

    .line 18
    .line 19
    if-nez p2, :cond_7

    .line 20
    .line 21
    monitor-enter p0

    .line 22
    :try_start_0
    iget-wide p1, p0, Lq8/u2;->D0:J

    .line 23
    .line 24
    const-wide/16 v1, 0x10

    .line 25
    .line 26
    or-long/2addr p1, v1

    .line 27
    iput-wide p1, p0, Lq8/u2;->D0:J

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
    check-cast p3, Lq8/pb;

    .line 35
    .line 36
    if-nez p2, :cond_7

    .line 37
    .line 38
    monitor-enter p0

    .line 39
    :try_start_1
    iget-wide p1, p0, Lq8/u2;->D0:J

    .line 40
    .line 41
    const-wide/16 v1, 0x8

    .line 42
    .line 43
    or-long/2addr p1, v1

    .line 44
    iput-wide p1, p0, Lq8/u2;->D0:J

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
    if-nez p2, :cond_7

    .line 54
    .line 55
    monitor-enter p0

    .line 56
    :try_start_2
    iget-wide p1, p0, Lq8/u2;->D0:J

    .line 57
    .line 58
    const-wide/16 v1, 0x4

    .line 59
    .line 60
    or-long/2addr p1, v1

    .line 61
    iput-wide p1, p0, Lq8/u2;->D0:J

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
    check-cast p3, Lcom/apple/android/music/player/Y0;

    .line 69
    .line 70
    if-nez p2, :cond_4

    .line 71
    .line 72
    monitor-enter p0

    .line 73
    :try_start_3
    iget-wide p1, p0, Lq8/u2;->D0:J

    .line 74
    .line 75
    const-wide/16 v1, 0x2

    .line 76
    .line 77
    or-long/2addr p1, v1

    .line 78
    iput-wide p1, p0, Lq8/u2;->D0:J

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
    const/16 p1, 0x113

    .line 86
    .line 87
    if-ne p2, p1, :cond_5

    .line 88
    .line 89
    monitor-enter p0

    .line 90
    :try_start_4
    iget-wide p1, p0, Lq8/u2;->D0:J

    .line 91
    .line 92
    const-wide/32 v1, 0x20000

    .line 93
    .line 94
    .line 95
    or-long/2addr p1, v1

    .line 96
    iput-wide p1, p0, Lq8/u2;->D0:J

    .line 97
    .line 98
    monitor-exit p0

    .line 99
    return v0

    .line 100
    :catchall_4
    move-exception p1

    .line 101
    monitor-exit p0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_4

    .line 102
    throw p1

    .line 103
    :cond_5
    const/16 p1, 0x146

    .line 104
    .line 105
    if-ne p2, p1, :cond_7

    .line 106
    .line 107
    monitor-enter p0

    .line 108
    :try_start_5
    iget-wide p1, p0, Lq8/u2;->D0:J

    .line 109
    .line 110
    const-wide/32 v1, 0x40000

    .line 111
    .line 112
    .line 113
    or-long/2addr p1, v1

    .line 114
    iput-wide p1, p0, Lq8/u2;->D0:J

    .line 115
    .line 116
    monitor-exit p0

    .line 117
    return v0

    .line 118
    :catchall_5
    move-exception p1

    .line 119
    monitor-exit p0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_5

    .line 120
    throw p1

    .line 121
    :cond_6
    check-cast p3, Lq8/nb;

    .line 122
    .line 123
    if-nez p2, :cond_7

    .line 124
    .line 125
    monitor-enter p0

    .line 126
    :try_start_6
    iget-wide p1, p0, Lq8/u2;->D0:J

    .line 127
    .line 128
    const-wide/16 v1, 0x1

    .line 129
    .line 130
    or-long/2addr p1, v1

    .line 131
    iput-wide p1, p0, Lq8/u2;->D0:J

    .line 132
    .line 133
    monitor-exit p0

    .line 134
    return v0

    .line 135
    :catchall_6
    move-exception p1

    .line 136
    monitor-exit p0
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_6

    .line 137
    throw p1

    .line 138
    :cond_7
    :goto_0
    const/4 p0, 0x0

    .line 139
    return p0
.end method

.method public final a(Landroid/view/View;I)V
    .locals 2

    .line 1
    const/4 v0, 0x1

    .line 2
    if-eq p2, v0, :cond_5

    .line 3
    .line 4
    const/4 v0, 0x2

    .line 5
    if-eq p2, v0, :cond_4

    .line 6
    .line 7
    const/4 v0, 0x3

    .line 8
    if-eq p2, v0, :cond_3

    .line 9
    .line 10
    const/4 v0, 0x4

    .line 11
    iget-object v1, p0, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 12
    .line 13
    if-eq p2, v0, :cond_1

    .line 14
    .line 15
    const/4 p1, 0x5

    .line 16
    if-eq p2, p1, :cond_0

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    iget-object p0, p0, Lq8/t2;->k0:Lcom/apple/android/music/player/e1;

    .line 20
    .line 21
    if-eqz p0, :cond_6

    .line 22
    .line 23
    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    invoke-static {p0}, Lcom/apple/android/music/player/e1;->M0(Landroid/content/Context;)V

    .line 28
    .line 29
    .line 30
    return-void

    .line 31
    :cond_1
    iget-object p2, p0, Lq8/t2;->k0:Lcom/apple/android/music/player/e1;

    .line 32
    .line 33
    iget-object p0, p0, Lq8/t2;->t0:Landroid/view/View$OnClickListener;

    .line 34
    .line 35
    if-nez p0, :cond_2

    .line 36
    .line 37
    if-eqz p2, :cond_6

    .line 38
    .line 39
    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    invoke-static {p0}, Lcom/apple/android/music/player/e1;->L0(Landroid/content/Context;)V

    .line 44
    .line 45
    .line 46
    return-void

    .line 47
    :cond_2
    invoke-interface {p0, p1}, Landroid/view/View$OnClickListener;->onClick(Landroid/view/View;)V

    .line 48
    .line 49
    .line 50
    return-void

    .line 51
    :cond_3
    iget-object p1, p0, Lq8/t2;->k0:Lcom/apple/android/music/player/e1;

    .line 52
    .line 53
    iget-object p0, p0, Lq8/t2;->l0:Lcom/apple/android/music/model/PlaybackItem;

    .line 54
    .line 55
    if-eqz p1, :cond_6

    .line 56
    .line 57
    invoke-virtual {p1, p0}, Lcom/apple/android/music/player/e1;->C0(Lcom/apple/android/music/model/CollectionItemView;)V

    .line 58
    .line 59
    .line 60
    return-void

    .line 61
    :cond_4
    iget-object p1, p0, Lq8/t2;->k0:Lcom/apple/android/music/player/e1;

    .line 62
    .line 63
    iget-object p0, p0, Lq8/t2;->l0:Lcom/apple/android/music/model/PlaybackItem;

    .line 64
    .line 65
    if-eqz p1, :cond_6

    .line 66
    .line 67
    invoke-virtual {p1, p0}, Lcom/apple/android/music/player/e1;->E0(Lcom/apple/android/music/model/CollectionItemView;)V

    .line 68
    .line 69
    .line 70
    return-void

    .line 71
    :cond_5
    iget-object p1, p0, Lq8/t2;->k0:Lcom/apple/android/music/player/e1;

    .line 72
    .line 73
    iget-object p0, p0, Lq8/t2;->l0:Lcom/apple/android/music/model/PlaybackItem;

    .line 74
    .line 75
    if-eqz p1, :cond_6

    .line 76
    .line 77
    invoke-virtual {p1, p0}, Lcom/apple/android/music/player/e1;->D0(Lcom/apple/android/music/model/CollectionItemView;)V

    .line 78
    .line 79
    .line 80
    :cond_6
    :goto_0
    return-void
.end method

.method public final j0(ILjava/lang/Object;)Z
    .locals 4

    .line 1
    const/4 v0, 0x1

    .line 2
    const/16 v1, 0x2a

    .line 3
    .line 4
    if-ne v1, p1, :cond_0

    .line 5
    .line 6
    check-cast p2, Ljava/lang/Integer;

    .line 7
    .line 8
    iput-object p2, p0, Lq8/t2;->q0:Ljava/lang/Integer;

    .line 9
    .line 10
    monitor-enter p0

    .line 11
    :try_start_0
    iget-wide p1, p0, Lq8/u2;->D0:J

    .line 12
    .line 13
    const-wide/16 v2, 0x20

    .line 14
    .line 15
    or-long/2addr p1, v2

    .line 16
    iput-wide p1, p0, Lq8/u2;->D0:J

    .line 17
    .line 18
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 19
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 23
    .line 24
    .line 25
    return v0

    .line 26
    :catchall_0
    move-exception p1

    .line 27
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 28
    throw p1

    .line 29
    :cond_0
    const/16 v1, 0x117

    .line 30
    .line 31
    if-ne v1, p1, :cond_1

    .line 32
    .line 33
    check-cast p2, Landroid/view/View$OnClickListener;

    .line 34
    .line 35
    invoke-virtual {p0, p2}, Lq8/u2;->s0(Landroid/view/View$OnClickListener;)V

    .line 36
    .line 37
    .line 38
    return v0

    .line 39
    :cond_1
    const/16 v1, 0x132

    .line 40
    .line 41
    if-ne v1, p1, :cond_2

    .line 42
    .line 43
    check-cast p2, Ljava/lang/String;

    .line 44
    .line 45
    invoke-virtual {p0, p2}, Lq8/u2;->t0(Ljava/lang/String;)V

    .line 46
    .line 47
    .line 48
    return v0

    .line 49
    :cond_2
    const/16 v1, 0x133

    .line 50
    .line 51
    if-ne v1, p1, :cond_3

    .line 52
    .line 53
    check-cast p2, Ljava/lang/String;

    .line 54
    .line 55
    invoke-virtual {p0, p2}, Lq8/u2;->u0(Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    return v0

    .line 59
    :cond_3
    const/16 v1, 0x176

    .line 60
    .line 61
    if-ne v1, p1, :cond_4

    .line 62
    .line 63
    check-cast p2, Ljava/lang/Float;

    .line 64
    .line 65
    invoke-virtual {p0, p2}, Lq8/u2;->x0(Ljava/lang/Float;)V

    .line 66
    .line 67
    .line 68
    return v0

    .line 69
    :cond_4
    const/16 v1, 0x28

    .line 70
    .line 71
    if-ne v1, p1, :cond_5

    .line 72
    .line 73
    check-cast p2, Ljava/lang/Integer;

    .line 74
    .line 75
    iput-object p2, p0, Lq8/t2;->r0:Ljava/lang/Integer;

    .line 76
    .line 77
    monitor-enter p0

    .line 78
    :try_start_2
    iget-wide p1, p0, Lq8/u2;->D0:J

    .line 79
    .line 80
    const-wide/16 v2, 0x400

    .line 81
    .line 82
    or-long/2addr p1, v2

    .line 83
    iput-wide p1, p0, Lq8/u2;->D0:J

    .line 84
    .line 85
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 86
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 87
    .line 88
    .line 89
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 90
    .line 91
    .line 92
    return v0

    .line 93
    :catchall_1
    move-exception p1

    .line 94
    :try_start_3
    monitor-exit p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 95
    throw p1

    .line 96
    :cond_5
    const/16 v1, 0x93

    .line 97
    .line 98
    if-ne v1, p1, :cond_6

    .line 99
    .line 100
    check-cast p2, Ljava/lang/Boolean;

    .line 101
    .line 102
    invoke-virtual {p0, p2}, Lq8/u2;->r0(Ljava/lang/Boolean;)V

    .line 103
    .line 104
    .line 105
    return v0

    .line 106
    :cond_6
    const/16 v1, 0x14a

    .line 107
    .line 108
    if-ne v1, p1, :cond_7

    .line 109
    .line 110
    check-cast p2, Lcom/apple/android/music/player/Y0;

    .line 111
    .line 112
    invoke-virtual {p0, p2}, Lq8/u2;->w0(Lcom/apple/android/music/player/Y0;)V

    .line 113
    .line 114
    .line 115
    return v0

    .line 116
    :cond_7
    const/16 v1, 0x1c5

    .line 117
    .line 118
    if-ne v1, p1, :cond_8

    .line 119
    .line 120
    check-cast p2, Landroid/content/res/ColorStateList;

    .line 121
    .line 122
    iput-object p2, p0, Lq8/t2;->o0:Landroid/content/res/ColorStateList;

    .line 123
    .line 124
    monitor-enter p0

    .line 125
    :try_start_4
    iget-wide p1, p0, Lq8/u2;->D0:J

    .line 126
    .line 127
    const-wide/16 v2, 0x1000

    .line 128
    .line 129
    or-long/2addr p1, v2

    .line 130
    iput-wide p1, p0, Lq8/u2;->D0:J

    .line 131
    .line 132
    monitor-exit p0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 133
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 134
    .line 135
    .line 136
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 137
    .line 138
    .line 139
    return v0

    .line 140
    :catchall_2
    move-exception p1

    .line 141
    :try_start_5
    monitor-exit p0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    .line 142
    throw p1

    .line 143
    :cond_8
    const/16 v1, 0x5c

    .line 144
    .line 145
    if-ne v1, p1, :cond_9

    .line 146
    .line 147
    check-cast p2, Lcom/apple/android/music/model/PlaybackItem;

    .line 148
    .line 149
    invoke-virtual {p0, p2}, Lq8/u2;->p0(Lcom/apple/android/music/model/PlaybackItem;)V

    .line 150
    .line 151
    .line 152
    return v0

    .line 153
    :cond_9
    const/16 v1, 0x145

    .line 154
    .line 155
    if-ne v1, p1, :cond_a

    .line 156
    .line 157
    check-cast p2, Ljava/lang/String;

    .line 158
    .line 159
    invoke-virtual {p0, p2}, Lq8/u2;->v0(Ljava/lang/String;)V

    .line 160
    .line 161
    .line 162
    return v0

    .line 163
    :cond_a
    const/16 v1, 0x13c

    .line 164
    .line 165
    if-ne v1, p1, :cond_b

    .line 166
    .line 167
    check-cast p2, Landroid/content/res/ColorStateList;

    .line 168
    .line 169
    iput-object p2, p0, Lq8/t2;->p0:Landroid/content/res/ColorStateList;

    .line 170
    .line 171
    monitor-enter p0

    .line 172
    :try_start_6
    iget-wide p1, p0, Lq8/u2;->D0:J

    .line 173
    .line 174
    const-wide/16 v2, 0x4000

    .line 175
    .line 176
    or-long/2addr p1, v2

    .line 177
    iput-wide p1, p0, Lq8/u2;->D0:J

    .line 178
    .line 179
    monitor-exit p0
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_3

    .line 180
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 181
    .line 182
    .line 183
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 184
    .line 185
    .line 186
    return v0

    .line 187
    :catchall_3
    move-exception p1

    .line 188
    :try_start_7
    monitor-exit p0
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_3

    .line 189
    throw p1

    .line 190
    :cond_b
    const/16 v1, 0x5b

    .line 191
    .line 192
    if-ne v1, p1, :cond_c

    .line 193
    .line 194
    check-cast p2, Lcom/apple/android/music/model/CollectionItemView;

    .line 195
    .line 196
    invoke-virtual {p0, p2}, Lq8/u2;->o0(Lcom/apple/android/music/model/CollectionItemView;)V

    .line 197
    .line 198
    .line 199
    return v0

    .line 200
    :cond_c
    const/16 v1, 0x144

    .line 201
    .line 202
    if-ne v1, p1, :cond_d

    .line 203
    .line 204
    check-cast p2, Ljava/lang/Integer;

    .line 205
    .line 206
    return v0

    .line 207
    :cond_d
    const/16 v1, 0x5f

    .line 208
    .line 209
    if-ne v1, p1, :cond_e

    .line 210
    .line 211
    check-cast p2, Lcom/apple/android/music/player/e1;

    .line 212
    .line 213
    invoke-virtual {p0, p2}, Lq8/u2;->q0(Lcom/apple/android/music/player/e1;)V

    .line 214
    .line 215
    .line 216
    return v0

    .line 217
    :cond_e
    const/4 p0, 0x0

    .line 218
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
    iget-wide v2, v1, Lq8/u2;->D0:J

    .line 5
    .line 6
    const-wide/16 v4, 0x0

    .line 7
    .line 8
    iput-wide v4, v1, Lq8/u2;->D0:J

    .line 9
    .line 10
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    iget-object v0, v1, Lq8/t2;->q0:Ljava/lang/Integer;

    .line 12
    .line 13
    iget-object v6, v1, Lq8/t2;->u0:Ljava/lang/String;

    .line 14
    .line 15
    iget-object v7, v1, Lq8/t2;->v0:Ljava/lang/String;

    .line 16
    .line 17
    iget-object v8, v1, Lq8/t2;->x0:Ljava/lang/Float;

    .line 18
    .line 19
    iget-object v9, v1, Lq8/t2;->r0:Ljava/lang/Integer;

    .line 20
    .line 21
    iget-object v10, v1, Lq8/t2;->s0:Ljava/lang/Boolean;

    .line 22
    .line 23
    iget-object v11, v1, Lq8/t2;->n0:Lcom/apple/android/music/player/Y0;

    .line 24
    .line 25
    iget-object v12, v1, Lq8/t2;->o0:Landroid/content/res/ColorStateList;

    .line 26
    .line 27
    iget-object v13, v1, Lq8/t2;->l0:Lcom/apple/android/music/model/PlaybackItem;

    .line 28
    .line 29
    iget-object v14, v1, Lq8/t2;->w0:Ljava/lang/String;

    .line 30
    .line 31
    iget-object v15, v1, Lq8/t2;->p0:Landroid/content/res/ColorStateList;

    .line 32
    .line 33
    move-wide/from16 v16, v4

    .line 34
    .line 35
    iget-object v4, v1, Lq8/t2;->m0:Lcom/apple/android/music/model/CollectionItemView;

    .line 36
    .line 37
    iget-object v5, v1, Lq8/t2;->k0:Lcom/apple/android/music/player/e1;

    .line 38
    .line 39
    const-wide/32 v18, 0x80020

    .line 40
    .line 41
    .line 42
    and-long v20, v2, v18

    .line 43
    .line 44
    cmp-long v20, v20, v16

    .line 45
    .line 46
    const/16 v21, 0x0

    .line 47
    .line 48
    move-object/from16 v22, v0

    .line 49
    .line 50
    if-eqz v20, :cond_2

    .line 51
    .line 52
    invoke-static/range {v22 .. v22}, Landroidx/databinding/ViewDataBinding;->e0(Ljava/lang/Integer;)I

    .line 53
    .line 54
    .line 55
    move-result v23

    .line 56
    if-eqz v23, :cond_0

    .line 57
    .line 58
    const/16 v23, 0x1

    .line 59
    .line 60
    goto :goto_0

    .line 61
    :cond_0
    move/from16 v23, v21

    .line 62
    .line 63
    :goto_0
    if-eqz v20, :cond_3

    .line 64
    .line 65
    if-eqz v23, :cond_1

    .line 66
    .line 67
    const-wide/32 v24, 0x8000000

    .line 68
    .line 69
    .line 70
    :goto_1
    or-long v2, v2, v24

    .line 71
    .line 72
    goto :goto_2

    .line 73
    :cond_1
    const-wide/32 v24, 0x4000000

    .line 74
    .line 75
    .line 76
    goto :goto_1

    .line 77
    :cond_2
    move/from16 v23, v21

    .line 78
    .line 79
    :cond_3
    :goto_2
    const-wide/32 v24, 0x80080

    .line 80
    .line 81
    .line 82
    and-long v26, v2, v24

    .line 83
    .line 84
    cmp-long v20, v26, v16

    .line 85
    .line 86
    if-eqz v20, :cond_9

    .line 87
    .line 88
    if-nez v6, :cond_4

    .line 89
    .line 90
    const/4 v6, 0x1

    .line 91
    goto :goto_3

    .line 92
    :cond_4
    move/from16 v6, v21

    .line 93
    .line 94
    :goto_3
    if-eqz v20, :cond_6

    .line 95
    .line 96
    if-eqz v6, :cond_5

    .line 97
    .line 98
    const-wide v26, 0x20002000000L

    .line 99
    .line 100
    .line 101
    .line 102
    .line 103
    :goto_4
    or-long v2, v2, v26

    .line 104
    .line 105
    goto :goto_5

    .line 106
    :cond_5
    const-wide v26, 0x10001000000L

    .line 107
    .line 108
    .line 109
    .line 110
    .line 111
    goto :goto_4

    .line 112
    :cond_6
    :goto_5
    const/16 v20, 0x8

    .line 113
    .line 114
    if-eqz v6, :cond_7

    .line 115
    .line 116
    move/from16 v26, v21

    .line 117
    .line 118
    goto :goto_6

    .line 119
    :cond_7
    move/from16 v26, v20

    .line 120
    .line 121
    :goto_6
    if-eqz v6, :cond_8

    .line 122
    .line 123
    goto :goto_7

    .line 124
    :cond_8
    move/from16 v20, v21

    .line 125
    .line 126
    :goto_7
    move/from16 v6, v20

    .line 127
    .line 128
    move/from16 v0, v26

    .line 129
    .line 130
    goto :goto_8

    .line 131
    :cond_9
    move/from16 v0, v21

    .line 132
    .line 133
    move v6, v0

    .line 134
    :goto_8
    const-wide/32 v26, 0x80200

    .line 135
    .line 136
    .line 137
    and-long v28, v2, v26

    .line 138
    .line 139
    cmp-long v28, v28, v16

    .line 140
    .line 141
    if-eqz v28, :cond_c

    .line 142
    .line 143
    if-nez v8, :cond_a

    .line 144
    .line 145
    const/16 v29, 0x1

    .line 146
    .line 147
    goto :goto_9

    .line 148
    :cond_a
    move/from16 v29, v21

    .line 149
    .line 150
    :goto_9
    if-eqz v28, :cond_d

    .line 151
    .line 152
    if-eqz v29, :cond_b

    .line 153
    .line 154
    const-wide/high16 v30, 0x2000000000000L

    .line 155
    .line 156
    :goto_a
    or-long v2, v2, v30

    .line 157
    .line 158
    goto :goto_b

    .line 159
    :cond_b
    const-wide/high16 v30, 0x1000000000000L

    .line 160
    .line 161
    goto :goto_a

    .line 162
    :cond_c
    move/from16 v29, v21

    .line 163
    .line 164
    :cond_d
    :goto_b
    const-wide/32 v30, 0x80400

    .line 165
    .line 166
    .line 167
    and-long v32, v2, v30

    .line 168
    .line 169
    cmp-long v28, v32, v16

    .line 170
    .line 171
    if-eqz v28, :cond_10

    .line 172
    .line 173
    invoke-static {v9}, Landroidx/databinding/ViewDataBinding;->e0(Ljava/lang/Integer;)I

    .line 174
    .line 175
    .line 176
    move-result v32

    .line 177
    if-eqz v32, :cond_e

    .line 178
    .line 179
    const/16 v32, 0x1

    .line 180
    .line 181
    goto :goto_c

    .line 182
    :cond_e
    move/from16 v32, v21

    .line 183
    .line 184
    :goto_c
    if-eqz v28, :cond_11

    .line 185
    .line 186
    if-eqz v32, :cond_f

    .line 187
    .line 188
    const-wide/32 v33, 0x20000000

    .line 189
    .line 190
    .line 191
    :goto_d
    or-long v2, v2, v33

    .line 192
    .line 193
    goto :goto_e

    .line 194
    :cond_f
    const-wide/32 v33, 0x10000000

    .line 195
    .line 196
    .line 197
    goto :goto_d

    .line 198
    :cond_10
    move/from16 v32, v21

    .line 199
    .line 200
    :cond_11
    :goto_e
    const-wide/32 v33, 0x80804

    .line 201
    .line 202
    .line 203
    and-long v35, v2, v33

    .line 204
    .line 205
    cmp-long v28, v35, v16

    .line 206
    .line 207
    const-wide v35, 0x100000000000L

    .line 208
    .line 209
    .line 210
    .line 211
    .line 212
    if-eqz v28, :cond_13

    .line 213
    .line 214
    invoke-static {v10}, Landroidx/databinding/ViewDataBinding;->f0(Ljava/lang/Boolean;)Z

    .line 215
    .line 216
    .line 217
    move-result v10

    .line 218
    if-eqz v28, :cond_14

    .line 219
    .line 220
    if-eqz v10, :cond_12

    .line 221
    .line 222
    const-wide v37, 0x200000000000L

    .line 223
    .line 224
    .line 225
    .line 226
    .line 227
    or-long v2, v2, v37

    .line 228
    .line 229
    goto :goto_f

    .line 230
    :cond_12
    or-long v2, v2, v35

    .line 231
    .line 232
    goto :goto_f

    .line 233
    :cond_13
    move/from16 v10, v21

    .line 234
    .line 235
    :cond_14
    :goto_f
    const-wide/32 v37, 0xe0016

    .line 236
    .line 237
    .line 238
    and-long v37, v2, v37

    .line 239
    .line 240
    cmp-long v28, v37, v16

    .line 241
    .line 242
    const-wide/32 v37, 0xe0002

    .line 243
    .line 244
    .line 245
    const-wide/32 v39, 0xa0002

    .line 246
    .line 247
    .line 248
    if-eqz v28, :cond_1a

    .line 249
    .line 250
    and-long v41, v2, v37

    .line 251
    .line 252
    cmp-long v28, v41, v16

    .line 253
    .line 254
    if-eqz v28, :cond_1a

    .line 255
    .line 256
    move-wide/from16 v41, v2

    .line 257
    .line 258
    if-eqz v11, :cond_15

    .line 259
    .line 260
    iget v2, v11, Lcom/apple/android/music/player/Y0;->d:I

    .line 261
    .line 262
    iget-boolean v3, v11, Lcom/apple/android/music/player/Y0;->a:Z

    .line 263
    .line 264
    goto :goto_10

    .line 265
    :cond_15
    move/from16 v2, v21

    .line 266
    .line 267
    move v3, v2

    .line 268
    :goto_10
    and-long v43, v41, v39

    .line 269
    .line 270
    cmp-long v28, v43, v16

    .line 271
    .line 272
    if-eqz v28, :cond_17

    .line 273
    .line 274
    if-eqz v3, :cond_16

    .line 275
    .line 276
    const-wide v43, 0x80000000000L

    .line 277
    .line 278
    .line 279
    .line 280
    .line 281
    :goto_11
    or-long v41, v41, v43

    .line 282
    .line 283
    goto :goto_12

    .line 284
    :cond_16
    const-wide v43, 0x40000000000L

    .line 285
    .line 286
    .line 287
    .line 288
    .line 289
    goto :goto_11

    .line 290
    :cond_17
    :goto_12
    and-long v43, v41, v39

    .line 291
    .line 292
    cmp-long v28, v43, v16

    .line 293
    .line 294
    if-eqz v28, :cond_19

    .line 295
    .line 296
    if-eqz v3, :cond_18

    .line 297
    .line 298
    const/16 v28, 0x4

    .line 299
    .line 300
    goto :goto_13

    .line 301
    :cond_18
    move/from16 v28, v21

    .line 302
    .line 303
    :goto_13
    move/from16 v62, v28

    .line 304
    .line 305
    move/from16 v28, v3

    .line 306
    .line 307
    move/from16 v3, v62

    .line 308
    .line 309
    goto :goto_14

    .line 310
    :cond_19
    move/from16 v28, v3

    .line 311
    .line 312
    move/from16 v3, v21

    .line 313
    .line 314
    goto :goto_14

    .line 315
    :cond_1a
    move-wide/from16 v41, v2

    .line 316
    .line 317
    move/from16 v2, v21

    .line 318
    .line 319
    move v3, v2

    .line 320
    move/from16 v28, v3

    .line 321
    .line 322
    :goto_14
    const-wide/32 v43, 0x81000

    .line 323
    .line 324
    .line 325
    and-long v45, v41, v43

    .line 326
    .line 327
    cmp-long v45, v45, v16

    .line 328
    .line 329
    if-eqz v45, :cond_1d

    .line 330
    .line 331
    if-nez v12, :cond_1b

    .line 332
    .line 333
    const/16 v46, 0x1

    .line 334
    .line 335
    goto :goto_15

    .line 336
    :cond_1b
    move/from16 v46, v21

    .line 337
    .line 338
    :goto_15
    if-eqz v45, :cond_1e

    .line 339
    .line 340
    if-eqz v46, :cond_1c

    .line 341
    .line 342
    const-wide v47, 0xa00200000L

    .line 343
    .line 344
    .line 345
    .line 346
    .line 347
    :goto_16
    or-long v41, v41, v47

    .line 348
    .line 349
    goto :goto_17

    .line 350
    :cond_1c
    const-wide v47, 0x500100000L

    .line 351
    .line 352
    .line 353
    .line 354
    .line 355
    goto :goto_16

    .line 356
    :cond_1d
    move/from16 v46, v21

    .line 357
    .line 358
    :cond_1e
    :goto_17
    const-wide/32 v47, 0x80016

    .line 359
    .line 360
    .line 361
    and-long v49, v41, v47

    .line 362
    .line 363
    cmp-long v45, v49, v16

    .line 364
    .line 365
    const-wide v49, 0x400000000000L

    .line 366
    .line 367
    .line 368
    .line 369
    .line 370
    const-wide/32 v51, 0x80004

    .line 371
    .line 372
    .line 373
    const/16 v53, 0x0

    .line 374
    .line 375
    if-eqz v45, :cond_22

    .line 376
    .line 377
    and-long v54, v41, v51

    .line 378
    .line 379
    cmp-long v45, v54, v16

    .line 380
    .line 381
    if-eqz v45, :cond_22

    .line 382
    .line 383
    if-eqz v13, :cond_1f

    .line 384
    .line 385
    invoke-interface {v13}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    .line 386
    .line 387
    .line 388
    move-result-object v54

    .line 389
    goto :goto_18

    .line 390
    :cond_1f
    move-object/from16 v54, v53

    .line 391
    .line 392
    :goto_18
    if-eqz v54, :cond_20

    .line 393
    .line 394
    const/16 v54, 0x1

    .line 395
    .line 396
    goto :goto_19

    .line 397
    :cond_20
    move/from16 v54, v21

    .line 398
    .line 399
    :goto_19
    if-eqz v45, :cond_23

    .line 400
    .line 401
    if-eqz v54, :cond_21

    .line 402
    .line 403
    const-wide v55, 0x800000000000L

    .line 404
    .line 405
    .line 406
    .line 407
    .line 408
    or-long v41, v41, v55

    .line 409
    .line 410
    goto :goto_1a

    .line 411
    :cond_21
    or-long v41, v41, v49

    .line 412
    .line 413
    goto :goto_1a

    .line 414
    :cond_22
    move/from16 v54, v21

    .line 415
    .line 416
    :cond_23
    :goto_1a
    const-wide/32 v55, 0x84000

    .line 417
    .line 418
    .line 419
    and-long v57, v41, v55

    .line 420
    .line 421
    cmp-long v45, v57, v16

    .line 422
    .line 423
    if-eqz v45, :cond_26

    .line 424
    .line 425
    if-nez v15, :cond_24

    .line 426
    .line 427
    const/16 v57, 0x1

    .line 428
    .line 429
    goto :goto_1b

    .line 430
    :cond_24
    move/from16 v57, v21

    .line 431
    .line 432
    :goto_1b
    if-eqz v45, :cond_27

    .line 433
    .line 434
    if-eqz v57, :cond_25

    .line 435
    .line 436
    const-wide v58, 0x80800000L

    .line 437
    .line 438
    .line 439
    .line 440
    .line 441
    :goto_1c
    or-long v41, v41, v58

    .line 442
    .line 443
    goto :goto_1d

    .line 444
    :cond_25
    const-wide/32 v58, 0x40400000

    .line 445
    .line 446
    .line 447
    goto :goto_1c

    .line 448
    :cond_26
    move/from16 v57, v21

    .line 449
    .line 450
    :cond_27
    :goto_1d
    and-long v58, v41, v43

    .line 451
    .line 452
    cmp-long v45, v58, v16

    .line 453
    .line 454
    if-eqz v45, :cond_2b

    .line 455
    .line 456
    move-object/from16 v45, v8

    .line 457
    .line 458
    if-eqz v46, :cond_28

    .line 459
    .line 460
    iget-object v8, v1, Lq8/t2;->a0:Lcom/apple/android/music/common/views/TintableImageView;

    .line 461
    .line 462
    invoke-virtual {v8}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 463
    .line 464
    .line 465
    move-result-object v8

    .line 466
    move-object/from16 v59, v9

    .line 467
    .line 468
    const v9, 0x7f0603c5

    .line 469
    .line 470
    .line 471
    invoke-static {v8, v9}, Ll2/a;->b(Landroid/content/Context;I)Landroid/content/res/ColorStateList;

    .line 472
    .line 473
    .line 474
    move-result-object v8

    .line 475
    goto :goto_1e

    .line 476
    :cond_28
    move-object/from16 v59, v9

    .line 477
    .line 478
    const v9, 0x7f0603c5

    .line 479
    .line 480
    .line 481
    move-object v8, v12

    .line 482
    :goto_1e
    if-eqz v46, :cond_29

    .line 483
    .line 484
    iget-object v9, v1, Lq8/t2;->c0:Landroid/widget/ImageView;

    .line 485
    .line 486
    invoke-virtual {v9}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 487
    .line 488
    .line 489
    move-result-object v9

    .line 490
    move-object/from16 v60, v8

    .line 491
    .line 492
    const v8, 0x7f0603c5

    .line 493
    .line 494
    .line 495
    invoke-static {v9, v8}, Ll2/a;->b(Landroid/content/Context;I)Landroid/content/res/ColorStateList;

    .line 496
    .line 497
    .line 498
    move-result-object v9

    .line 499
    goto :goto_1f

    .line 500
    :cond_29
    move-object/from16 v60, v8

    .line 501
    .line 502
    move v8, v9

    .line 503
    move-object v9, v12

    .line 504
    :goto_1f
    if-eqz v46, :cond_2a

    .line 505
    .line 506
    iget-object v12, v1, Lq8/t2;->f0:Lcom/apple/android/music/common/views/TintableImageView;

    .line 507
    .line 508
    invoke-virtual {v12}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 509
    .line 510
    .line 511
    move-result-object v12

    .line 512
    invoke-static {v12, v8}, Ll2/a;->b(Landroid/content/Context;I)Landroid/content/res/ColorStateList;

    .line 513
    .line 514
    .line 515
    move-result-object v12

    .line 516
    :cond_2a
    move-object/from16 v8, v60

    .line 517
    .line 518
    goto :goto_20

    .line 519
    :cond_2b
    move-object/from16 v45, v8

    .line 520
    .line 521
    move-object/from16 v59, v9

    .line 522
    .line 523
    move-object/from16 v8, v53

    .line 524
    .line 525
    move-object v9, v8

    .line 526
    move-object v12, v9

    .line 527
    :goto_20
    and-long v60, v41, v55

    .line 528
    .line 529
    cmp-long v46, v60, v16

    .line 530
    .line 531
    if-eqz v46, :cond_2e

    .line 532
    .line 533
    move/from16 v46, v10

    .line 534
    .line 535
    if-eqz v57, :cond_2c

    .line 536
    .line 537
    iget-object v10, v1, Lq8/t2;->e0:Landroid/widget/ImageView;

    .line 538
    .line 539
    invoke-virtual {v10}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 540
    .line 541
    .line 542
    move-result-object v10

    .line 543
    move-object/from16 v60, v15

    .line 544
    .line 545
    const v15, 0x7f0603ca

    .line 546
    .line 547
    .line 548
    invoke-static {v10, v15}, Ll2/a;->b(Landroid/content/Context;I)Landroid/content/res/ColorStateList;

    .line 549
    .line 550
    .line 551
    move-result-object v10

    .line 552
    goto :goto_21

    .line 553
    :cond_2c
    move-object/from16 v60, v15

    .line 554
    .line 555
    const v15, 0x7f0603ca

    .line 556
    .line 557
    .line 558
    move-object/from16 v10, v60

    .line 559
    .line 560
    :goto_21
    if-eqz v57, :cond_2d

    .line 561
    .line 562
    iget-object v15, v1, Lq8/t2;->d0:Landroid/widget/ImageView;

    .line 563
    .line 564
    invoke-virtual {v15}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 565
    .line 566
    .line 567
    move-result-object v15

    .line 568
    move-object/from16 v57, v10

    .line 569
    .line 570
    const v10, 0x7f0603ca

    .line 571
    .line 572
    .line 573
    invoke-static {v15, v10}, Ll2/a;->b(Landroid/content/Context;I)Landroid/content/res/ColorStateList;

    .line 574
    .line 575
    .line 576
    move-result-object v15

    .line 577
    goto :goto_22

    .line 578
    :cond_2d
    move-object/from16 v57, v10

    .line 579
    .line 580
    move-object/from16 v15, v60

    .line 581
    .line 582
    :goto_22
    move-object/from16 v10, v57

    .line 583
    .line 584
    goto :goto_23

    .line 585
    :cond_2e
    move/from16 v46, v10

    .line 586
    .line 587
    move-object/from16 v10, v53

    .line 588
    .line 589
    move-object v15, v10

    .line 590
    :goto_23
    and-long v57, v41, v18

    .line 591
    .line 592
    cmp-long v57, v57, v16

    .line 593
    .line 594
    if-eqz v57, :cond_30

    .line 595
    .line 596
    if-eqz v23, :cond_2f

    .line 597
    .line 598
    invoke-virtual/range {v22 .. v22}, Ljava/lang/Integer;->intValue()I

    .line 599
    .line 600
    .line 601
    move-result v22

    .line 602
    move/from16 v23, v22

    .line 603
    .line 604
    move-object/from16 v22, v5

    .line 605
    .line 606
    move/from16 v5, v23

    .line 607
    .line 608
    move-object/from16 v23, v14

    .line 609
    .line 610
    goto :goto_24

    .line 611
    :cond_2f
    move-object/from16 v22, v5

    .line 612
    .line 613
    iget-object v5, v1, Lq8/t2;->j0:Landroid/widget/ImageView;

    .line 614
    .line 615
    move-object/from16 v23, v14

    .line 616
    .line 617
    const v14, 0x7f0603d0

    .line 618
    .line 619
    .line 620
    invoke-static {v5, v14}, Landroidx/databinding/ViewDataBinding;->p(Landroid/view/View;I)I

    .line 621
    .line 622
    .line 623
    move-result v5

    .line 624
    :goto_24
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 625
    .line 626
    .line 627
    move-result-object v5

    .line 628
    goto :goto_25

    .line 629
    :cond_30
    move-object/from16 v22, v5

    .line 630
    .line 631
    move-object/from16 v23, v14

    .line 632
    .line 633
    move-object/from16 v5, v53

    .line 634
    .line 635
    :goto_25
    and-long v57, v41, v30

    .line 636
    .line 637
    cmp-long v14, v57, v16

    .line 638
    .line 639
    if-eqz v14, :cond_32

    .line 640
    .line 641
    if-eqz v32, :cond_31

    .line 642
    .line 643
    invoke-virtual/range {v59 .. v59}, Ljava/lang/Integer;->intValue()I

    .line 644
    .line 645
    .line 646
    move-result v14

    .line 647
    move-object/from16 v32, v5

    .line 648
    .line 649
    goto :goto_26

    .line 650
    :cond_31
    iget-object v14, v1, Lq8/t2;->X:Landroid/widget/ImageView;

    .line 651
    .line 652
    move-object/from16 v32, v5

    .line 653
    .line 654
    const v5, 0x7f06043e

    .line 655
    .line 656
    .line 657
    invoke-static {v14, v5}, Landroidx/databinding/ViewDataBinding;->p(Landroid/view/View;I)I

    .line 658
    .line 659
    .line 660
    move-result v14

    .line 661
    :goto_26
    invoke-static {v14}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 662
    .line 663
    .line 664
    move-result-object v53

    .line 665
    goto :goto_27

    .line 666
    :cond_32
    move-object/from16 v32, v5

    .line 667
    .line 668
    :goto_27
    and-long v49, v41, v49

    .line 669
    .line 670
    cmp-long v5, v49, v16

    .line 671
    .line 672
    if-eqz v5, :cond_34

    .line 673
    .line 674
    if-eqz v13, :cond_33

    .line 675
    .line 676
    invoke-interface {v13}, Lcom/apple/android/music/model/PlaybackItem;->getPersistentId()J

    .line 677
    .line 678
    .line 679
    move-result-wide v49

    .line 680
    goto :goto_28

    .line 681
    :cond_33
    move-wide/from16 v49, v16

    .line 682
    .line 683
    :goto_28
    cmp-long v5, v49, v16

    .line 684
    .line 685
    if-eqz v5, :cond_34

    .line 686
    .line 687
    const/4 v5, 0x1

    .line 688
    goto :goto_29

    .line 689
    :cond_34
    move/from16 v5, v21

    .line 690
    .line 691
    :goto_29
    and-long v49, v41, v35

    .line 692
    .line 693
    cmp-long v14, v49, v16

    .line 694
    .line 695
    const-wide/high16 v49, 0x8000000000000L

    .line 696
    .line 697
    if-eqz v14, :cond_36

    .line 698
    .line 699
    if-eqz v14, :cond_36

    .line 700
    .line 701
    invoke-static {}, Lgc/d;->d()Lgc/d;

    .line 702
    .line 703
    .line 704
    move-result-object v14

    .line 705
    move/from16 v57, v5

    .line 706
    .line 707
    iget-object v5, v1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 708
    .line 709
    invoke-virtual {v5}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 710
    .line 711
    .line 712
    move-result-object v5

    .line 713
    invoke-virtual {v14}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 714
    .line 715
    .line 716
    invoke-static {v5}, Lgc/d;->c(Landroid/content/Context;)Z

    .line 717
    .line 718
    .line 719
    move-result v5

    .line 720
    if-nez v5, :cond_35

    .line 721
    .line 722
    or-long v41, v41, v49

    .line 723
    .line 724
    goto :goto_2a

    .line 725
    :cond_35
    const-wide/high16 v58, 0x4000000000000L

    .line 726
    .line 727
    or-long v41, v41, v58

    .line 728
    .line 729
    goto :goto_2a

    .line 730
    :cond_36
    move/from16 v57, v5

    .line 731
    .line 732
    :goto_2a
    and-long v58, v41, v26

    .line 733
    .line 734
    cmp-long v5, v58, v16

    .line 735
    .line 736
    if-eqz v5, :cond_38

    .line 737
    .line 738
    if-eqz v29, :cond_37

    .line 739
    .line 740
    iget-object v5, v1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 741
    .line 742
    invoke-virtual {v5}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 743
    .line 744
    .line 745
    move-result-object v5

    .line 746
    const v14, 0x7f07051a

    .line 747
    .line 748
    .line 749
    invoke-virtual {v5, v14}, Landroid/content/res/Resources;->getDimension(I)F

    .line 750
    .line 751
    .line 752
    move-result v5

    .line 753
    goto :goto_2b

    .line 754
    :cond_37
    invoke-virtual/range {v45 .. v45}, Ljava/lang/Float;->floatValue()F

    .line 755
    .line 756
    .line 757
    move-result v5

    .line 758
    goto :goto_2b

    .line 759
    :cond_38
    const/4 v5, 0x0

    .line 760
    :goto_2b
    and-long v58, v41, v51

    .line 761
    .line 762
    cmp-long v14, v58, v16

    .line 763
    .line 764
    if-eqz v14, :cond_3a

    .line 765
    .line 766
    if-eqz v54, :cond_39

    .line 767
    .line 768
    const/16 v57, 0x1

    .line 769
    .line 770
    :cond_39
    move/from16 v14, v57

    .line 771
    .line 772
    goto :goto_2c

    .line 773
    :cond_3a
    move/from16 v14, v21

    .line 774
    .line 775
    :goto_2c
    and-long v49, v41, v49

    .line 776
    .line 777
    cmp-long v29, v49, v16

    .line 778
    .line 779
    if-eqz v29, :cond_3b

    .line 780
    .line 781
    if-eqz v13, :cond_3b

    .line 782
    .line 783
    invoke-interface {v13}, Lcom/apple/android/music/model/PlaybackItem;->hasOfflineLyrics()Z

    .line 784
    .line 785
    .line 786
    move-result v29

    .line 787
    goto :goto_2d

    .line 788
    :cond_3b
    move/from16 v29, v21

    .line 789
    .line 790
    :goto_2d
    and-long v49, v41, v35

    .line 791
    .line 792
    cmp-long v45, v49, v16

    .line 793
    .line 794
    const-wide v49, 0x2000000000L

    .line 795
    .line 796
    .line 797
    .line 798
    .line 799
    if-eqz v45, :cond_41

    .line 800
    .line 801
    invoke-static {}, Lgc/d;->d()Lgc/d;

    .line 802
    .line 803
    .line 804
    move-result-object v54

    .line 805
    move/from16 v57, v5

    .line 806
    .line 807
    iget-object v5, v1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 808
    .line 809
    invoke-virtual {v5}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 810
    .line 811
    .line 812
    move-result-object v5

    .line 813
    invoke-virtual/range {v54 .. v54}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 814
    .line 815
    .line 816
    invoke-static {v5}, Lgc/d;->c(Landroid/content/Context;)Z

    .line 817
    .line 818
    .line 819
    move-result v5

    .line 820
    if-nez v5, :cond_3c

    .line 821
    .line 822
    goto :goto_2e

    .line 823
    :cond_3c
    move/from16 v29, v21

    .line 824
    .line 825
    :goto_2e
    if-eqz v45, :cond_3e

    .line 826
    .line 827
    if-eqz v29, :cond_3d

    .line 828
    .line 829
    const-wide v58, 0x8000000000L

    .line 830
    .line 831
    .line 832
    .line 833
    .line 834
    :goto_2f
    or-long v41, v41, v58

    .line 835
    .line 836
    goto :goto_30

    .line 837
    :cond_3d
    const-wide v58, 0x4000000000L

    .line 838
    .line 839
    .line 840
    .line 841
    .line 842
    goto :goto_2f

    .line 843
    :cond_3e
    :goto_30
    if-eqz v29, :cond_3f

    .line 844
    .line 845
    const/4 v5, 0x1

    .line 846
    goto :goto_31

    .line 847
    :cond_3f
    invoke-static {}, Lgc/d;->d()Lgc/d;

    .line 848
    .line 849
    .line 850
    move-result-object v5

    .line 851
    move-object/from16 v29, v5

    .line 852
    .line 853
    iget-object v5, v1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 854
    .line 855
    invoke-virtual {v5}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 856
    .line 857
    .line 858
    move-result-object v5

    .line 859
    invoke-virtual/range {v29 .. v29}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 860
    .line 861
    .line 862
    invoke-static {v5}, Lgc/d;->c(Landroid/content/Context;)Z

    .line 863
    .line 864
    .line 865
    move-result v5

    .line 866
    :goto_31
    and-long v58, v41, v35

    .line 867
    .line 868
    cmp-long v29, v58, v16

    .line 869
    .line 870
    if-eqz v29, :cond_42

    .line 871
    .line 872
    if-eqz v5, :cond_40

    .line 873
    .line 874
    or-long v41, v41, v49

    .line 875
    .line 876
    goto :goto_32

    .line 877
    :cond_40
    const-wide v58, 0x1000000000L

    .line 878
    .line 879
    .line 880
    .line 881
    .line 882
    or-long v41, v41, v58

    .line 883
    .line 884
    goto :goto_32

    .line 885
    :cond_41
    move/from16 v57, v5

    .line 886
    .line 887
    move/from16 v5, v21

    .line 888
    .line 889
    :cond_42
    :goto_32
    and-long v49, v41, v49

    .line 890
    .line 891
    cmp-long v29, v49, v16

    .line 892
    .line 893
    if-eqz v29, :cond_43

    .line 894
    .line 895
    invoke-static {v13}, Lcom/apple/android/music/player/f1;->i(Lcom/apple/android/music/model/PlaybackItem;)Z

    .line 896
    .line 897
    .line 898
    move-result v29

    .line 899
    goto :goto_33

    .line 900
    :cond_43
    move/from16 v29, v21

    .line 901
    .line 902
    :goto_33
    and-long v35, v41, v35

    .line 903
    .line 904
    cmp-long v35, v35, v16

    .line 905
    .line 906
    if-eqz v35, :cond_44

    .line 907
    .line 908
    if-eqz v5, :cond_44

    .line 909
    .line 910
    goto :goto_34

    .line 911
    :cond_44
    move/from16 v29, v21

    .line 912
    .line 913
    :goto_34
    and-long v33, v41, v33

    .line 914
    .line 915
    cmp-long v5, v33, v16

    .line 916
    .line 917
    if-eqz v5, :cond_46

    .line 918
    .line 919
    if-eqz v46, :cond_45

    .line 920
    .line 921
    const/16 v21, 0x1

    .line 922
    .line 923
    goto :goto_35

    .line 924
    :cond_45
    move/from16 v21, v29

    .line 925
    .line 926
    :cond_46
    :goto_35
    move/from16 v29, v5

    .line 927
    .line 928
    move/from16 v5, v21

    .line 929
    .line 930
    and-long v30, v41, v30

    .line 931
    .line 932
    cmp-long v21, v30, v16

    .line 933
    .line 934
    move/from16 v30, v5

    .line 935
    .line 936
    const/16 v5, 0x15

    .line 937
    .line 938
    if-eqz v21, :cond_47

    .line 939
    .line 940
    move-object/from16 v21, v10

    .line 941
    .line 942
    sget v10, Landroidx/databinding/ViewDataBinding;->L:I

    .line 943
    .line 944
    if-lt v10, v5, :cond_48

    .line 945
    .line 946
    iget-object v10, v1, Lq8/t2;->X:Landroid/widget/ImageView;

    .line 947
    .line 948
    invoke-virtual/range {v53 .. v53}, Ljava/lang/Integer;->intValue()I

    .line 949
    .line 950
    .line 951
    move-result v31

    .line 952
    invoke-static/range {v31 .. v31}, Landroid/content/res/ColorStateList;->valueOf(I)Landroid/content/res/ColorStateList;

    .line 953
    .line 954
    .line 955
    move-result-object v5

    .line 956
    invoke-virtual {v10, v5}, Landroid/widget/ImageView;->setImageTintList(Landroid/content/res/ColorStateList;)V

    .line 957
    .line 958
    .line 959
    goto :goto_36

    .line 960
    :cond_47
    move-object/from16 v21, v10

    .line 961
    .line 962
    :cond_48
    :goto_36
    and-long v26, v41, v26

    .line 963
    .line 964
    cmp-long v5, v26, v16

    .line 965
    .line 966
    if-eqz v5, :cond_49

    .line 967
    .line 968
    iget-object v5, v1, Lq8/t2;->Y:Lq8/nb;

    .line 969
    .line 970
    invoke-static/range {v57 .. v57}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 971
    .line 972
    .line 973
    move-result-object v10

    .line 974
    invoke-virtual {v5, v10}, Lq8/nb;->o0(Ljava/lang/Float;)V

    .line 975
    .line 976
    .line 977
    iget-object v5, v1, Lq8/t2;->h0:Lq8/pb;

    .line 978
    .line 979
    invoke-static/range {v57 .. v57}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 980
    .line 981
    .line 982
    move-result-object v10

    .line 983
    invoke-virtual {v5, v10}, Lq8/pb;->p0(Ljava/lang/Float;)V

    .line 984
    .line 985
    .line 986
    :cond_49
    const-wide/32 v26, 0x80002

    .line 987
    .line 988
    .line 989
    and-long v26, v41, v26

    .line 990
    .line 991
    cmp-long v5, v26, v16

    .line 992
    .line 993
    if-eqz v5, :cond_4a

    .line 994
    .line 995
    iget-object v5, v1, Lq8/t2;->Y:Lq8/nb;

    .line 996
    .line 997
    invoke-virtual {v5, v11}, Lq8/nb;->p0(Lcom/apple/android/music/player/Y0;)V

    .line 998
    .line 999
    .line 1000
    iget-object v5, v1, Lq8/t2;->h0:Lq8/pb;

    .line 1001
    .line 1002
    invoke-virtual {v5, v11}, Lq8/pb;->q0(Lcom/apple/android/music/player/Y0;)V

    .line 1003
    .line 1004
    .line 1005
    :cond_4a
    and-long v24, v41, v24

    .line 1006
    .line 1007
    cmp-long v5, v24, v16

    .line 1008
    .line 1009
    if-eqz v5, :cond_4b

    .line 1010
    .line 1011
    iget-object v5, v1, Lq8/t2;->Z:Lcom/apple/android/music/player/mediarouter/cast/CustomMediaRouteButton;

    .line 1012
    .line 1013
    invoke-virtual {v5, v0}, Landroidx/mediarouter/app/c;->setVisibility(I)V

    .line 1014
    .line 1015
    .line 1016
    iget-object v0, v1, Lq8/t2;->g0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 1017
    .line 1018
    invoke-virtual {v0, v6}, Landroid/view/View;->setVisibility(I)V

    .line 1019
    .line 1020
    .line 1021
    iget-object v0, v1, Lq8/t2;->i0:Landroid/widget/LinearLayout;

    .line 1022
    .line 1023
    invoke-virtual {v0, v6}, Landroid/view/View;->setVisibility(I)V

    .line 1024
    .line 1025
    .line 1026
    :cond_4b
    const-wide/32 v5, 0x80000

    .line 1027
    .line 1028
    .line 1029
    and-long v5, v41, v5

    .line 1030
    .line 1031
    cmp-long v0, v5, v16

    .line 1032
    .line 1033
    if-eqz v0, :cond_4c

    .line 1034
    .line 1035
    iget-object v0, v1, Lq8/t2;->a0:Lcom/apple/android/music/common/views/TintableImageView;

    .line 1036
    .line 1037
    iget-object v5, v1, Lq8/u2;->A0:LU8/b;

    .line 1038
    .line 1039
    invoke-virtual {v0, v5}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 1040
    .line 1041
    .line 1042
    iget-object v0, v1, Lq8/t2;->c0:Landroid/widget/ImageView;

    .line 1043
    .line 1044
    iget-object v5, v1, Lq8/u2;->B0:LU8/b;

    .line 1045
    .line 1046
    invoke-virtual {v0, v5}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 1047
    .line 1048
    .line 1049
    iget-object v0, v1, Lq8/t2;->d0:Landroid/widget/ImageView;

    .line 1050
    .line 1051
    iget-object v5, v1, Lq8/u2;->C0:LU8/b;

    .line 1052
    .line 1053
    invoke-virtual {v0, v5}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 1054
    .line 1055
    .line 1056
    iget-object v0, v1, Lq8/t2;->e0:Landroid/widget/ImageView;

    .line 1057
    .line 1058
    iget-object v5, v1, Lq8/u2;->z0:LU8/b;

    .line 1059
    .line 1060
    invoke-virtual {v0, v5}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 1061
    .line 1062
    .line 1063
    iget-object v0, v1, Lq8/t2;->f0:Lcom/apple/android/music/common/views/TintableImageView;

    .line 1064
    .line 1065
    iget-object v5, v1, Lq8/u2;->y0:LU8/b;

    .line 1066
    .line 1067
    invoke-virtual {v0, v5}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 1068
    .line 1069
    .line 1070
    :cond_4c
    and-long v5, v41, v43

    .line 1071
    .line 1072
    cmp-long v0, v5, v16

    .line 1073
    .line 1074
    if-eqz v0, :cond_4d

    .line 1075
    .line 1076
    sget v0, Landroidx/databinding/ViewDataBinding;->L:I

    .line 1077
    .line 1078
    const/16 v5, 0x15

    .line 1079
    .line 1080
    if-lt v0, v5, :cond_4d

    .line 1081
    .line 1082
    iget-object v0, v1, Lq8/t2;->a0:Lcom/apple/android/music/common/views/TintableImageView;

    .line 1083
    .line 1084
    invoke-virtual {v0, v8}, Landroid/widget/ImageView;->setImageTintList(Landroid/content/res/ColorStateList;)V

    .line 1085
    .line 1086
    .line 1087
    iget-object v0, v1, Lq8/t2;->c0:Landroid/widget/ImageView;

    .line 1088
    .line 1089
    invoke-virtual {v0, v9}, Landroid/widget/ImageView;->setImageTintList(Landroid/content/res/ColorStateList;)V

    .line 1090
    .line 1091
    .line 1092
    iget-object v0, v1, Lq8/t2;->f0:Lcom/apple/android/music/common/views/TintableImageView;

    .line 1093
    .line 1094
    invoke-virtual {v0, v12}, Landroid/widget/ImageView;->setImageTintList(Landroid/content/res/ColorStateList;)V

    .line 1095
    .line 1096
    .line 1097
    :cond_4d
    and-long v5, v41, v39

    .line 1098
    .line 1099
    cmp-long v0, v5, v16

    .line 1100
    .line 1101
    if-eqz v0, :cond_4e

    .line 1102
    .line 1103
    iget-object v0, v1, Lq8/t2;->a0:Lcom/apple/android/music/common/views/TintableImageView;

    .line 1104
    .line 1105
    invoke-virtual {v0, v3}, Landroid/view/View;->setVisibility(I)V

    .line 1106
    .line 1107
    .line 1108
    iget-object v0, v1, Lq8/t2;->f0:Lcom/apple/android/music/common/views/TintableImageView;

    .line 1109
    .line 1110
    invoke-virtual {v0, v3}, Landroid/view/View;->setVisibility(I)V

    .line 1111
    .line 1112
    .line 1113
    :cond_4e
    and-long v5, v41, v47

    .line 1114
    .line 1115
    cmp-long v0, v5, v16

    .line 1116
    .line 1117
    if-eqz v0, :cond_4f

    .line 1118
    .line 1119
    iget-object v0, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 1120
    .line 1121
    invoke-interface {v0}, Landroidx/databinding/f;->o()Lq8/kb;

    .line 1122
    .line 1123
    .line 1124
    move-result-object v0

    .line 1125
    iget-object v3, v1, Lq8/t2;->a0:Lcom/apple/android/music/common/views/TintableImageView;

    .line 1126
    .line 1127
    check-cast v0, Lcom/apple/android/music/player/E0;

    .line 1128
    .line 1129
    invoke-virtual {v0, v3, v11, v13, v4}, Lcom/apple/android/music/player/E0;->Q(Landroid/widget/ImageView;Lcom/apple/android/music/player/Y0;Lcom/apple/android/music/model/PlaybackItem;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 1130
    .line 1131
    .line 1132
    iget-object v0, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 1133
    .line 1134
    invoke-interface {v0}, Landroidx/databinding/f;->o()Lq8/kb;

    .line 1135
    .line 1136
    .line 1137
    move-result-object v0

    .line 1138
    iget-object v3, v1, Lq8/t2;->f0:Lcom/apple/android/music/common/views/TintableImageView;

    .line 1139
    .line 1140
    check-cast v0, Lcom/apple/android/music/player/E0;

    .line 1141
    .line 1142
    invoke-virtual {v0, v3, v11, v13, v4}, Lcom/apple/android/music/player/E0;->Q(Landroid/widget/ImageView;Lcom/apple/android/music/player/Y0;Lcom/apple/android/music/model/PlaybackItem;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 1143
    .line 1144
    .line 1145
    :cond_4f
    const-wide/32 v3, 0x80100

    .line 1146
    .line 1147
    .line 1148
    and-long v3, v41, v3

    .line 1149
    .line 1150
    cmp-long v0, v3, v16

    .line 1151
    .line 1152
    if-eqz v0, :cond_50

    .line 1153
    .line 1154
    iget-object v0, v1, Lq8/t2;->b0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 1155
    .line 1156
    invoke-static {v0, v7}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 1157
    .line 1158
    .line 1159
    :cond_50
    and-long v3, v41, v51

    .line 1160
    .line 1161
    cmp-long v0, v3, v16

    .line 1162
    .line 1163
    if-eqz v0, :cond_51

    .line 1164
    .line 1165
    iget-object v0, v1, Lq8/t2;->c0:Landroid/widget/ImageView;

    .line 1166
    .line 1167
    invoke-virtual {v0, v14}, Landroid/view/View;->setEnabled(Z)V

    .line 1168
    .line 1169
    .line 1170
    :cond_51
    and-long v3, v41, v37

    .line 1171
    .line 1172
    cmp-long v0, v3, v16

    .line 1173
    .line 1174
    if-eqz v0, :cond_55

    .line 1175
    .line 1176
    iget-object v0, v1, Lq8/t2;->c0:Landroid/widget/ImageView;

    .line 1177
    .line 1178
    if-nez v2, :cond_52

    .line 1179
    .line 1180
    goto :goto_38

    .line 1181
    :cond_52
    const/4 v3, 0x1

    .line 1182
    if-ne v2, v3, :cond_54

    .line 1183
    .line 1184
    if-eqz v28, :cond_53

    .line 1185
    .line 1186
    const v2, 0x7f080621

    .line 1187
    .line 1188
    .line 1189
    const v3, 0x7f140ad3

    .line 1190
    .line 1191
    .line 1192
    goto :goto_37

    .line 1193
    :cond_53
    const v2, 0x7f080614

    .line 1194
    .line 1195
    .line 1196
    const v3, 0x7f1407b7

    .line 1197
    .line 1198
    .line 1199
    goto :goto_37

    .line 1200
    :cond_54
    const v2, 0x7f080615

    .line 1201
    .line 1202
    .line 1203
    const v3, 0x7f1407d1

    .line 1204
    .line 1205
    .line 1206
    :goto_37
    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 1207
    .line 1208
    .line 1209
    move-result-object v4

    .line 1210
    invoke-virtual {v4, v2}, Landroid/content/Context;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    .line 1211
    .line 1212
    .line 1213
    move-result-object v2

    .line 1214
    invoke-virtual {v0, v2}, Landroid/widget/ImageView;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 1215
    .line 1216
    .line 1217
    invoke-virtual {v0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 1218
    .line 1219
    .line 1220
    move-result-object v2

    .line 1221
    invoke-virtual {v2, v3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 1222
    .line 1223
    .line 1224
    move-result-object v2

    .line 1225
    invoke-virtual {v0, v2}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 1226
    .line 1227
    .line 1228
    :cond_55
    :goto_38
    and-long v2, v41, v55

    .line 1229
    .line 1230
    cmp-long v0, v2, v16

    .line 1231
    .line 1232
    if-eqz v0, :cond_56

    .line 1233
    .line 1234
    sget v0, Landroidx/databinding/ViewDataBinding;->L:I

    .line 1235
    .line 1236
    const/16 v5, 0x15

    .line 1237
    .line 1238
    if-lt v0, v5, :cond_56

    .line 1239
    .line 1240
    iget-object v0, v1, Lq8/t2;->d0:Landroid/widget/ImageView;

    .line 1241
    .line 1242
    invoke-virtual {v0, v15}, Landroid/widget/ImageView;->setImageTintList(Landroid/content/res/ColorStateList;)V

    .line 1243
    .line 1244
    .line 1245
    iget-object v0, v1, Lq8/t2;->e0:Landroid/widget/ImageView;

    .line 1246
    .line 1247
    move-object/from16 v2, v21

    .line 1248
    .line 1249
    invoke-virtual {v0, v2}, Landroid/widget/ImageView;->setImageTintList(Landroid/content/res/ColorStateList;)V

    .line 1250
    .line 1251
    .line 1252
    :cond_56
    if-eqz v29, :cond_57

    .line 1253
    .line 1254
    iget-object v0, v1, Lq8/t2;->d0:Landroid/widget/ImageView;

    .line 1255
    .line 1256
    move/from16 v2, v30

    .line 1257
    .line 1258
    invoke-virtual {v0, v2}, Landroid/view/View;->setEnabled(Z)V

    .line 1259
    .line 1260
    .line 1261
    :cond_57
    const-wide/32 v2, 0x82000

    .line 1262
    .line 1263
    .line 1264
    and-long v2, v41, v2

    .line 1265
    .line 1266
    cmp-long v0, v2, v16

    .line 1267
    .line 1268
    if-eqz v0, :cond_58

    .line 1269
    .line 1270
    iget-object v0, v1, Lq8/t2;->g0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 1271
    .line 1272
    move-object/from16 v2, v23

    .line 1273
    .line 1274
    invoke-static {v0, v2}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 1275
    .line 1276
    .line 1277
    :cond_58
    const-wide/32 v2, 0x90000

    .line 1278
    .line 1279
    .line 1280
    and-long v2, v41, v2

    .line 1281
    .line 1282
    cmp-long v0, v2, v16

    .line 1283
    .line 1284
    if-eqz v0, :cond_59

    .line 1285
    .line 1286
    iget-object v0, v1, Lq8/t2;->h0:Lq8/pb;

    .line 1287
    .line 1288
    move-object/from16 v2, v22

    .line 1289
    .line 1290
    invoke-virtual {v0, v2}, Lq8/pb;->o0(Lcom/apple/android/music/player/e1;)V

    .line 1291
    .line 1292
    .line 1293
    :cond_59
    and-long v2, v41, v18

    .line 1294
    .line 1295
    cmp-long v0, v2, v16

    .line 1296
    .line 1297
    if-eqz v0, :cond_5a

    .line 1298
    .line 1299
    sget v0, Landroidx/databinding/ViewDataBinding;->L:I

    .line 1300
    .line 1301
    const/16 v5, 0x15

    .line 1302
    .line 1303
    if-lt v0, v5, :cond_5a

    .line 1304
    .line 1305
    iget-object v0, v1, Lq8/t2;->j0:Landroid/widget/ImageView;

    .line 1306
    .line 1307
    invoke-virtual/range {v32 .. v32}, Ljava/lang/Integer;->intValue()I

    .line 1308
    .line 1309
    .line 1310
    move-result v2

    .line 1311
    invoke-static {v2}, Landroid/content/res/ColorStateList;->valueOf(I)Landroid/content/res/ColorStateList;

    .line 1312
    .line 1313
    .line 1314
    move-result-object v2

    .line 1315
    invoke-virtual {v0, v2}, Landroid/widget/ImageView;->setImageTintList(Landroid/content/res/ColorStateList;)V

    .line 1316
    .line 1317
    .line 1318
    :cond_5a
    iget-object v0, v1, Lq8/t2;->h0:Lq8/pb;

    .line 1319
    .line 1320
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->m()V

    .line 1321
    .line 1322
    .line 1323
    iget-object v0, v1, Lq8/t2;->Y:Lq8/nb;

    .line 1324
    .line 1325
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->m()V

    .line 1326
    .line 1327
    .line 1328
    return-void

    .line 1329
    :catchall_0
    move-exception v0

    .line 1330
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 1331
    throw v0
.end method

.method public final o0(Lcom/apple/android/music/model/CollectionItemView;)V
    .locals 4

    .line 1
    const/4 v0, 0x4

    .line 2
    invoke-virtual {p0, v0, p1}, Landroidx/databinding/ViewDataBinding;->n0(ILandroidx/databinding/h;)V

    .line 3
    .line 4
    .line 5
    iput-object p1, p0, Lq8/t2;->m0:Lcom/apple/android/music/model/CollectionItemView;

    .line 6
    .line 7
    monitor-enter p0

    .line 8
    :try_start_0
    iget-wide v0, p0, Lq8/u2;->D0:J

    .line 9
    .line 10
    const-wide/16 v2, 0x10

    .line 11
    .line 12
    or-long/2addr v0, v2

    .line 13
    iput-wide v0, p0, Lq8/u2;->D0:J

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
    const/4 v0, 0x2

    .line 2
    invoke-virtual {p0, v0, p1}, Landroidx/databinding/ViewDataBinding;->n0(ILandroidx/databinding/h;)V

    .line 3
    .line 4
    .line 5
    iput-object p1, p0, Lq8/t2;->l0:Lcom/apple/android/music/model/PlaybackItem;

    .line 6
    .line 7
    monitor-enter p0

    .line 8
    :try_start_0
    iget-wide v0, p0, Lq8/u2;->D0:J

    .line 9
    .line 10
    const-wide/16 v2, 0x4

    .line 11
    .line 12
    or-long/2addr v0, v2

    .line 13
    iput-wide v0, p0, Lq8/u2;->D0:J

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
    iput-object p1, p0, Lq8/t2;->k0:Lcom/apple/android/music/player/e1;

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/u2;->D0:J

    .line 5
    .line 6
    const-wide/32 v2, 0x10000

    .line 7
    .line 8
    .line 9
    or-long/2addr v0, v2

    .line 10
    iput-wide v0, p0, Lq8/u2;->D0:J

    .line 11
    .line 12
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 13
    const/16 p1, 0x5f

    .line 14
    .line 15
    invoke-virtual {p0, p1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 19
    .line 20
    .line 21
    return-void

    .line 22
    :catchall_0
    move-exception p1

    .line 23
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 24
    throw p1
.end method

.method public final r0(Ljava/lang/Boolean;)V
    .locals 4

    .line 1
    iput-object p1, p0, Lq8/t2;->s0:Ljava/lang/Boolean;

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/u2;->D0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x800

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/u2;->D0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    const/16 p1, 0x93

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

.method public final s0(Landroid/view/View$OnClickListener;)V
    .locals 4

    .line 1
    iput-object p1, p0, Lq8/t2;->t0:Landroid/view/View$OnClickListener;

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/u2;->D0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x40

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/u2;->D0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    const/16 p1, 0x117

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
    iput-object p1, p0, Lq8/t2;->u0:Ljava/lang/String;

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/u2;->D0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x80

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/u2;->D0:J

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

.method public final u0(Ljava/lang/String;)V
    .locals 4

    .line 1
    iput-object p1, p0, Lq8/t2;->v0:Ljava/lang/String;

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/u2;->D0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x100

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/u2;->D0:J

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

.method public final v()Z
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-wide v0, p0, Lq8/u2;->D0:J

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
    iget-object v0, p0, Lq8/t2;->h0:Lq8/pb;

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
    iget-object p0, p0, Lq8/t2;->Y:Lq8/nb;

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

.method public final v0(Ljava/lang/String;)V
    .locals 4

    .line 1
    iput-object p1, p0, Lq8/t2;->w0:Ljava/lang/String;

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/u2;->D0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x2000

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/u2;->D0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    const/16 p1, 0x145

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

.method public final w0(Lcom/apple/android/music/player/Y0;)V
    .locals 4

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-virtual {p0, v0, p1}, Landroidx/databinding/ViewDataBinding;->n0(ILandroidx/databinding/h;)V

    .line 3
    .line 4
    .line 5
    iput-object p1, p0, Lq8/t2;->n0:Lcom/apple/android/music/player/Y0;

    .line 6
    .line 7
    monitor-enter p0

    .line 8
    :try_start_0
    iget-wide v0, p0, Lq8/u2;->D0:J

    .line 9
    .line 10
    const-wide/16 v2, 0x2

    .line 11
    .line 12
    or-long/2addr v0, v2

    .line 13
    iput-wide v0, p0, Lq8/u2;->D0:J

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

.method public final x()V
    .locals 2

    .line 1
    monitor-enter p0

    .line 2
    const-wide/32 v0, 0x80000

    .line 3
    .line 4
    .line 5
    :try_start_0
    iput-wide v0, p0, Lq8/u2;->D0:J

    .line 6
    .line 7
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 8
    iget-object v0, p0, Lq8/t2;->h0:Lq8/pb;

    .line 9
    .line 10
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->x()V

    .line 11
    .line 12
    .line 13
    iget-object v0, p0, Lq8/t2;->Y:Lq8/nb;

    .line 14
    .line 15
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->x()V

    .line 16
    .line 17
    .line 18
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 19
    .line 20
    .line 21
    return-void

    .line 22
    :catchall_0
    move-exception v0

    .line 23
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 24
    throw v0
.end method

.method public final x0(Ljava/lang/Float;)V
    .locals 4

    .line 1
    iput-object p1, p0, Lq8/t2;->x0:Ljava/lang/Float;

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/u2;->D0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x200

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/u2;->D0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    const/16 p1, 0x176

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
