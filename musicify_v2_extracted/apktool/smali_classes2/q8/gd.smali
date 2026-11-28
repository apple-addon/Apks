.class public final Lq8/gd;
.super Lq8/fd;
.source "MusicApp"

# interfaces
.implements LU8/a$a;
.implements LU8/b$a;
.implements LU8/c$a;


# static fields
.field public static final G0:Landroid/util/SparseIntArray;


# instance fields
.field public final A0:Lcom/apple/android/music/common/views/ContentArtDancingBarView;

.field public final B0:LU8/a;

.field public final C0:LU8/b;

.field public final D0:LU8/b;

.field public final E0:LU8/c;

.field public F0:J

.field public final v0:Lcom/apple/android/music/social/views/SocialBadgeView;

.field public final w0:Lcom/apple/android/music/common/views/CustomTextView;

.field public final x0:Landroid/widget/FrameLayout;

.field public final y0:Lcom/apple/android/music/common/views/ContentArtDancingBarView;

.field public final z0:Lcom/apple/android/music/common/CustomImageView;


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
    sput-object v0, Lq8/gd;->G0:Landroid/util/SparseIntArray;

    .line 7
    .line 8
    const v1, 0x7f0a0686

    .line 9
    .line 10
    .line 11
    const/16 v2, 0x10

    .line 12
    .line 13
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 14
    .line 15
    .line 16
    const v1, 0x7f0a0ac5

    .line 17
    .line 18
    .line 19
    const/16 v2, 0x11

    .line 20
    .line 21
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 22
    .line 23
    .line 24
    const v1, 0x7f0a0707

    .line 25
    .line 26
    .line 27
    const/16 v2, 0x12

    .line 28
    .line 29
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 30
    .line 31
    .line 32
    return-void
.end method

.method public constructor <init>(Landroidx/databinding/f;Landroid/view/View;)V
    .locals 18

    .line 1
    move-object/from16 v2, p2

    .line 2
    .line 3
    sget-object v0, Lq8/gd;->G0:Landroid/util/SparseIntArray;

    .line 4
    .line 5
    const/16 v1, 0x13

    .line 6
    .line 7
    const/4 v15, 0x0

    .line 8
    move-object/from16 v3, p1

    .line 9
    .line 10
    invoke-static {v3, v2, v1, v15, v0}, Landroidx/databinding/ViewDataBinding;->C(Landroidx/databinding/f;Landroid/view/View;ILandroidx/databinding/ViewDataBinding$f;Landroid/util/SparseIntArray;)[Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object v16

    .line 14
    const/16 v0, 0xb

    .line 15
    .line 16
    aget-object v0, v16, v0

    .line 17
    .line 18
    move-object v4, v0

    .line 19
    check-cast v4, Lcom/apple/android/music/common/views/CustomTextView;

    .line 20
    .line 21
    const/4 v0, 0x1

    .line 22
    aget-object v1, v16, v0

    .line 23
    .line 24
    move-object v5, v1

    .line 25
    check-cast v5, Landroid/view/View;

    .line 26
    .line 27
    const/4 v1, 0x7

    .line 28
    aget-object v1, v16, v1

    .line 29
    .line 30
    move-object v7, v1

    .line 31
    check-cast v7, Landroid/widget/FrameLayout;

    .line 32
    .line 33
    const/4 v1, 0x5

    .line 34
    aget-object v1, v16, v1

    .line 35
    .line 36
    move-object v8, v1

    .line 37
    check-cast v8, Lcom/apple/android/music/common/CustomImageView;

    .line 38
    .line 39
    const/16 v1, 0x10

    .line 40
    .line 41
    aget-object v1, v16, v1

    .line 42
    .line 43
    check-cast v1, Landroid/widget/FrameLayout;

    .line 44
    .line 45
    const/4 v1, 0x2

    .line 46
    aget-object v6, v16, v1

    .line 47
    .line 48
    move-object v9, v6

    .line 49
    check-cast v9, Lcom/apple/android/music/common/views/CustomCheckBox;

    .line 50
    .line 51
    const/4 v6, 0x3

    .line 52
    aget-object v10, v16, v6

    .line 53
    .line 54
    check-cast v10, Landroid/widget/ImageView;

    .line 55
    .line 56
    const/16 v11, 0xf

    .line 57
    .line 58
    aget-object v11, v16, v11

    .line 59
    .line 60
    check-cast v11, Lcom/apple/android/music/common/views/TintableImageView;

    .line 61
    .line 62
    const/16 v12, 0xe

    .line 63
    .line 64
    aget-object v12, v16, v12

    .line 65
    .line 66
    check-cast v12, Lcom/apple/android/music/common/TrackActionButton;

    .line 67
    .line 68
    const/16 v13, 0x12

    .line 69
    .line 70
    aget-object v13, v16, v13

    .line 71
    .line 72
    check-cast v13, Landroid/widget/LinearLayout;

    .line 73
    .line 74
    const/4 v13, 0x0

    .line 75
    aget-object v13, v16, v13

    .line 76
    .line 77
    check-cast v13, Landroid/widget/FrameLayout;

    .line 78
    .line 79
    const/16 v14, 0x11

    .line 80
    .line 81
    aget-object v14, v16, v14

    .line 82
    .line 83
    check-cast v14, Landroid/widget/LinearLayout;

    .line 84
    .line 85
    const/16 v14, 0xc

    .line 86
    .line 87
    aget-object v14, v16, v14

    .line 88
    .line 89
    check-cast v14, Lcom/apple/android/music/common/views/CustomTextView;

    .line 90
    .line 91
    const/4 v3, 0x0

    .line 92
    move/from16 v17, v6

    .line 93
    .line 94
    const/4 v6, 0x0

    .line 95
    move-object/from16 v0, p0

    .line 96
    .line 97
    move-object/from16 v1, p1

    .line 98
    .line 99
    invoke-direct/range {v0 .. v14}, Lq8/fd;-><init>(Landroidx/databinding/f;Landroid/view/View;Landroid/widget/LinearLayout;Lcom/apple/android/music/common/views/CustomTextView;Landroid/view/View;Lq8/nd;Landroid/widget/FrameLayout;Lcom/apple/android/music/common/CustomImageView;Lcom/apple/android/music/common/views/CustomCheckBox;Landroid/widget/ImageView;Lcom/apple/android/music/common/views/TintableImageView;Lcom/apple/android/music/common/TrackActionButton;Landroid/widget/FrameLayout;Lcom/apple/android/music/common/views/CustomTextView;)V

    .line 100
    .line 101
    .line 102
    const-wide/16 v3, -0x1

    .line 103
    .line 104
    iput-wide v3, v0, Lq8/gd;->F0:J

    .line 105
    .line 106
    const-class v1, Lq8/w0;

    .line 107
    .line 108
    invoke-virtual {v0, v1}, Landroidx/databinding/ViewDataBinding;->k(Ljava/lang/Class;)V

    .line 109
    .line 110
    .line 111
    iget-object v1, v0, Lq8/fd;->Y:Lcom/apple/android/music/common/views/CustomTextView;

    .line 112
    .line 113
    invoke-virtual {v1, v15}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 114
    .line 115
    .line 116
    iget-object v1, v0, Lq8/fd;->Z:Landroid/view/View;

    .line 117
    .line 118
    invoke-virtual {v1, v15}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 119
    .line 120
    .line 121
    iget-object v1, v0, Lq8/fd;->b0:Landroid/widget/FrameLayout;

    .line 122
    .line 123
    invoke-virtual {v1, v15}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 124
    .line 125
    .line 126
    iget-object v1, v0, Lq8/fd;->c0:Lcom/apple/android/music/common/CustomImageView;

    .line 127
    .line 128
    invoke-virtual {v1, v15}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 129
    .line 130
    .line 131
    iget-object v1, v0, Lq8/fd;->d0:Lcom/apple/android/music/common/views/CustomCheckBox;

    .line 132
    .line 133
    invoke-virtual {v1, v15}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 134
    .line 135
    .line 136
    iget-object v1, v0, Lq8/fd;->e0:Landroid/widget/ImageView;

    .line 137
    .line 138
    invoke-virtual {v1, v15}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 139
    .line 140
    .line 141
    iget-object v1, v0, Lq8/fd;->f0:Lcom/apple/android/music/common/views/TintableImageView;

    .line 142
    .line 143
    invoke-virtual {v1, v15}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 144
    .line 145
    .line 146
    iget-object v1, v0, Lq8/fd;->g0:Lcom/apple/android/music/common/TrackActionButton;

    .line 147
    .line 148
    invoke-virtual {v1, v15}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 149
    .line 150
    .line 151
    const/16 v1, 0xa

    .line 152
    .line 153
    aget-object v1, v16, v1

    .line 154
    .line 155
    check-cast v1, Lcom/apple/android/music/social/views/SocialBadgeView;

    .line 156
    .line 157
    iput-object v1, v0, Lq8/gd;->v0:Lcom/apple/android/music/social/views/SocialBadgeView;

    .line 158
    .line 159
    invoke-virtual {v1, v15}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 160
    .line 161
    .line 162
    const/16 v1, 0xd

    .line 163
    .line 164
    aget-object v1, v16, v1

    .line 165
    .line 166
    check-cast v1, Lcom/apple/android/music/common/views/CustomTextView;

    .line 167
    .line 168
    iput-object v1, v0, Lq8/gd;->w0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 169
    .line 170
    invoke-virtual {v1, v15}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 171
    .line 172
    .line 173
    const/4 v1, 0x4

    .line 174
    aget-object v3, v16, v1

    .line 175
    .line 176
    check-cast v3, Landroid/widget/FrameLayout;

    .line 177
    .line 178
    iput-object v3, v0, Lq8/gd;->x0:Landroid/widget/FrameLayout;

    .line 179
    .line 180
    invoke-virtual {v3, v15}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 181
    .line 182
    .line 183
    const/4 v3, 0x6

    .line 184
    aget-object v3, v16, v3

    .line 185
    .line 186
    check-cast v3, Lcom/apple/android/music/common/views/ContentArtDancingBarView;

    .line 187
    .line 188
    iput-object v3, v0, Lq8/gd;->y0:Lcom/apple/android/music/common/views/ContentArtDancingBarView;

    .line 189
    .line 190
    invoke-virtual {v3, v15}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 191
    .line 192
    .line 193
    const/16 v3, 0x8

    .line 194
    .line 195
    aget-object v3, v16, v3

    .line 196
    .line 197
    check-cast v3, Lcom/apple/android/music/common/CustomImageView;

    .line 198
    .line 199
    iput-object v3, v0, Lq8/gd;->z0:Lcom/apple/android/music/common/CustomImageView;

    .line 200
    .line 201
    invoke-virtual {v3, v15}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 202
    .line 203
    .line 204
    const/16 v3, 0x9

    .line 205
    .line 206
    aget-object v3, v16, v3

    .line 207
    .line 208
    check-cast v3, Lcom/apple/android/music/common/views/ContentArtDancingBarView;

    .line 209
    .line 210
    iput-object v3, v0, Lq8/gd;->A0:Lcom/apple/android/music/common/views/ContentArtDancingBarView;

    .line 211
    .line 212
    invoke-virtual {v3, v15}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 213
    .line 214
    .line 215
    iget-object v3, v0, Lq8/fd;->h0:Landroid/widget/FrameLayout;

    .line 216
    .line 217
    invoke-virtual {v3, v15}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 218
    .line 219
    .line 220
    iget-object v3, v0, Lq8/fd;->i0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 221
    .line 222
    invoke-virtual {v3, v15}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 223
    .line 224
    .line 225
    const v3, 0x7f0a02dc

    .line 226
    .line 227
    .line 228
    invoke-virtual {v2, v3, v0}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 229
    .line 230
    .line 231
    new-instance v2, LU8/a;

    .line 232
    .line 233
    const/4 v3, 0x3

    .line 234
    invoke-direct {v2, v0, v3}, LU8/a;-><init>(LU8/a$a;I)V

    .line 235
    .line 236
    .line 237
    iput-object v2, v0, Lq8/gd;->B0:LU8/a;

    .line 238
    .line 239
    new-instance v2, LU8/b;

    .line 240
    .line 241
    invoke-direct {v2, v0, v1}, LU8/b;-><init>(LU8/b$a;I)V

    .line 242
    .line 243
    .line 244
    iput-object v2, v0, Lq8/gd;->C0:LU8/b;

    .line 245
    .line 246
    new-instance v1, LU8/b;

    .line 247
    .line 248
    const/4 v2, 0x1

    .line 249
    invoke-direct {v1, v0, v2}, LU8/b;-><init>(LU8/b$a;I)V

    .line 250
    .line 251
    .line 252
    iput-object v1, v0, Lq8/gd;->D0:LU8/b;

    .line 253
    .line 254
    new-instance v1, LU8/c;

    .line 255
    .line 256
    const/4 v2, 0x2

    .line 257
    invoke-direct {v1, v0, v2}, LU8/c;-><init>(LU8/c$a;I)V

    .line 258
    .line 259
    .line 260
    iput-object v1, v0, Lq8/gd;->E0:LU8/c;

    .line 261
    .line 262
    invoke-virtual {v0}, Lq8/gd;->x()V

    .line 263
    .line 264
    .line 265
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
    goto/16 :goto_0

    .line 7
    .line 8
    :cond_0
    check-cast p3, Lq8/nd;

    .line 9
    .line 10
    if-nez p2, :cond_7

    .line 11
    .line 12
    monitor-enter p0

    .line 13
    :try_start_0
    iget-wide p1, p0, Lq8/gd;->F0:J

    .line 14
    .line 15
    const-wide/16 v1, 0x2

    .line 16
    .line 17
    or-long/2addr p1, v1

    .line 18
    iput-wide p1, p0, Lq8/gd;->F0:J

    .line 19
    .line 20
    monitor-exit p0

    .line 21
    return v0

    .line 22
    :catchall_0
    move-exception p1

    .line 23
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 24
    throw p1

    .line 25
    :cond_1
    check-cast p3, Lcom/apple/android/music/model/CollectionItemView;

    .line 26
    .line 27
    if-nez p2, :cond_2

    .line 28
    .line 29
    monitor-enter p0

    .line 30
    :try_start_1
    iget-wide p1, p0, Lq8/gd;->F0:J

    .line 31
    .line 32
    const-wide/16 v1, 0x1

    .line 33
    .line 34
    or-long/2addr p1, v1

    .line 35
    iput-wide p1, p0, Lq8/gd;->F0:J

    .line 36
    .line 37
    monitor-exit p0

    .line 38
    return v0

    .line 39
    :catchall_1
    move-exception p1

    .line 40
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 41
    throw p1

    .line 42
    :cond_2
    const/16 p1, 0xbe

    .line 43
    .line 44
    if-ne p2, p1, :cond_3

    .line 45
    .line 46
    monitor-enter p0

    .line 47
    :try_start_2
    iget-wide p1, p0, Lq8/gd;->F0:J

    .line 48
    .line 49
    const-wide/16 v1, 0x2000

    .line 50
    .line 51
    or-long/2addr p1, v1

    .line 52
    iput-wide p1, p0, Lq8/gd;->F0:J

    .line 53
    .line 54
    monitor-exit p0

    .line 55
    return v0

    .line 56
    :catchall_2
    move-exception p1

    .line 57
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 58
    throw p1

    .line 59
    :cond_3
    const/16 p1, 0xbf

    .line 60
    .line 61
    if-ne p2, p1, :cond_4

    .line 62
    .line 63
    monitor-enter p0

    .line 64
    :try_start_3
    iget-wide p1, p0, Lq8/gd;->F0:J

    .line 65
    .line 66
    const-wide/16 v1, 0x4000

    .line 67
    .line 68
    or-long/2addr p1, v1

    .line 69
    iput-wide p1, p0, Lq8/gd;->F0:J

    .line 70
    .line 71
    monitor-exit p0

    .line 72
    return v0

    .line 73
    :catchall_3
    move-exception p1

    .line 74
    monitor-exit p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_3

    .line 75
    throw p1

    .line 76
    :cond_4
    const/16 p1, 0x1b9

    .line 77
    .line 78
    if-ne p2, p1, :cond_5

    .line 79
    .line 80
    monitor-enter p0

    .line 81
    :try_start_4
    iget-wide p1, p0, Lq8/gd;->F0:J

    .line 82
    .line 83
    const-wide/32 v1, 0x8000

    .line 84
    .line 85
    .line 86
    or-long/2addr p1, v1

    .line 87
    iput-wide p1, p0, Lq8/gd;->F0:J

    .line 88
    .line 89
    monitor-exit p0

    .line 90
    return v0

    .line 91
    :catchall_4
    move-exception p1

    .line 92
    monitor-exit p0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_4

    .line 93
    throw p1

    .line 94
    :cond_5
    const/16 p1, 0x89

    .line 95
    .line 96
    if-ne p2, p1, :cond_6

    .line 97
    .line 98
    monitor-enter p0

    .line 99
    :try_start_5
    iget-wide p1, p0, Lq8/gd;->F0:J

    .line 100
    .line 101
    const-wide/32 v1, 0x10000

    .line 102
    .line 103
    .line 104
    or-long/2addr p1, v1

    .line 105
    iput-wide p1, p0, Lq8/gd;->F0:J

    .line 106
    .line 107
    monitor-exit p0

    .line 108
    return v0

    .line 109
    :catchall_5
    move-exception p1

    .line 110
    monitor-exit p0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_5

    .line 111
    throw p1

    .line 112
    :cond_6
    const/16 p1, 0x1a7

    .line 113
    .line 114
    if-ne p2, p1, :cond_7

    .line 115
    .line 116
    monitor-enter p0

    .line 117
    :try_start_6
    iget-wide p1, p0, Lq8/gd;->F0:J

    .line 118
    .line 119
    const-wide/32 v1, 0x20000

    .line 120
    .line 121
    .line 122
    or-long/2addr p1, v1

    .line 123
    iput-wide p1, p0, Lq8/gd;->F0:J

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
    :goto_0
    const/4 p0, 0x0

    .line 131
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
    const/4 v0, 0x4

    .line 5
    if-eq p2, v0, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    iget-object p2, p0, Lq8/fd;->k0:Lcom/apple/android/music/common/R0;

    .line 9
    .line 10
    iget v0, p0, Lq8/fd;->l0:I

    .line 11
    .line 12
    iget-object p0, p0, Lq8/fd;->j0:Lcom/apple/android/music/model/CollectionItemView;

    .line 13
    .line 14
    if-eqz p2, :cond_2

    .line 15
    .line 16
    invoke-interface {p2, v0, p1, p0}, Lcom/apple/android/music/common/R0;->s(ILandroid/view/View;Lcom/apple/android/music/model/CollectionItemView;)Z

    .line 17
    .line 18
    .line 19
    return-void

    .line 20
    :cond_1
    iget-object p2, p0, Lq8/fd;->k0:Lcom/apple/android/music/common/R0;

    .line 21
    .line 22
    iget v0, p0, Lq8/fd;->l0:I

    .line 23
    .line 24
    iget-object p0, p0, Lq8/fd;->j0:Lcom/apple/android/music/model/CollectionItemView;

    .line 25
    .line 26
    if-eqz p2, :cond_2

    .line 27
    .line 28
    invoke-interface {p2, v0, p1, p0}, Lcom/apple/android/music/common/R0;->z(ILandroid/view/View;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 29
    .line 30
    .line 31
    :cond_2
    :goto_0
    return-void
.end method

.method public final c(Landroid/view/View;)Z
    .locals 2

    .line 1
    iget-object v0, p0, Lq8/fd;->k0:Lcom/apple/android/music/common/R0;

    .line 2
    .line 3
    iget v1, p0, Lq8/fd;->l0:I

    .line 4
    .line 5
    iget-object p0, p0, Lq8/fd;->j0:Lcom/apple/android/music/model/CollectionItemView;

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

.method public final i(ILandroid/widget/CompoundButton;Z)V
    .locals 1

    .line 1
    iget-object p1, p0, Lq8/fd;->k0:Lcom/apple/android/music/common/R0;

    .line 2
    .line 3
    iget v0, p0, Lq8/fd;->l0:I

    .line 4
    .line 5
    iget-object p0, p0, Lq8/fd;->j0:Lcom/apple/android/music/model/CollectionItemView;

    .line 6
    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    invoke-interface {p1, p2, p3, p0, v0}, Lcom/apple/android/music/common/R0;->e(Landroid/widget/CompoundButton;ZLcom/apple/android/music/model/CollectionItemView;I)V

    .line 10
    .line 11
    .line 12
    :cond_0
    return-void
.end method

.method public final j0(ILjava/lang/Object;)Z
    .locals 4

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
    invoke-virtual {p0, p2}, Lq8/gd;->q0(Lq8/w0;)V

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
    check-cast p2, Lcom/apple/android/music/model/CollectionItemView;

    .line 17
    .line 18
    invoke-virtual {p0, p2}, Lq8/gd;->r0(Lcom/apple/android/music/model/CollectionItemView;)V

    .line 19
    .line 20
    .line 21
    return v1

    .line 22
    :cond_1
    const/16 v0, 0xce

    .line 23
    .line 24
    if-ne v0, p1, :cond_2

    .line 25
    .line 26
    check-cast p2, Ljava/lang/Boolean;

    .line 27
    .line 28
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 29
    .line 30
    .line 31
    move-result p1

    .line 32
    invoke-virtual {p0, p1}, Lq8/gd;->u0(Z)V

    .line 33
    .line 34
    .line 35
    return v1

    .line 36
    :cond_2
    const/16 v0, 0x25

    .line 37
    .line 38
    if-ne v0, p1, :cond_3

    .line 39
    .line 40
    check-cast p2, Ljava/lang/Integer;

    .line 41
    .line 42
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 43
    .line 44
    .line 45
    move-result p1

    .line 46
    iput p1, p0, Lq8/fd;->r0:I

    .line 47
    .line 48
    return v1

    .line 49
    :cond_3
    const/16 v0, 0xdb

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
    invoke-virtual {p0, p1}, Lq8/gd;->v0(Z)V

    .line 60
    .line 61
    .line 62
    return v1

    .line 63
    :cond_4
    const/16 v0, 0xfe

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
    invoke-virtual {p0, p1}, Lq8/gd;->x0(Z)V

    .line 74
    .line 75
    .line 76
    return v1

    .line 77
    :cond_5
    const/16 v0, 0xd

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
    invoke-virtual {p0, p1}, Lq8/gd;->o0(Z)V

    .line 88
    .line 89
    .line 90
    return v1

    .line 91
    :cond_6
    const/16 v0, 0x150

    .line 92
    .line 93
    if-ne v0, p1, :cond_7

    .line 94
    .line 95
    check-cast p2, Ljava/lang/Integer;

    .line 96
    .line 97
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 98
    .line 99
    .line 100
    move-result p1

    .line 101
    invoke-virtual {p0, p1}, Lq8/gd;->setPosition(I)V

    .line 102
    .line 103
    .line 104
    return v1

    .line 105
    :cond_7
    const/16 v0, 0xe9

    .line 106
    .line 107
    if-ne v0, p1, :cond_8

    .line 108
    .line 109
    check-cast p2, Ljava/lang/Boolean;

    .line 110
    .line 111
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 112
    .line 113
    .line 114
    move-result p1

    .line 115
    invoke-virtual {p0, p1}, Lq8/gd;->w0(Z)V

    .line 116
    .line 117
    .line 118
    return v1

    .line 119
    :cond_8
    const/16 v0, 0xc4

    .line 120
    .line 121
    if-ne v0, p1, :cond_9

    .line 122
    .line 123
    check-cast p2, Ljava/lang/Float;

    .line 124
    .line 125
    invoke-virtual {p2}, Ljava/lang/Float;->floatValue()F

    .line 126
    .line 127
    .line 128
    move-result p1

    .line 129
    invoke-virtual {p0, p1}, Lq8/gd;->t0(F)V

    .line 130
    .line 131
    .line 132
    return v1

    .line 133
    :cond_9
    const/16 v0, 0x5f

    .line 134
    .line 135
    if-ne v0, p1, :cond_a

    .line 136
    .line 137
    check-cast p2, Lcom/apple/android/music/common/R0;

    .line 138
    .line 139
    invoke-virtual {p0, p2}, Lq8/gd;->s0(Lcom/apple/android/music/common/R0;)V

    .line 140
    .line 141
    .line 142
    return v1

    .line 143
    :cond_a
    const/16 v0, 0xaf

    .line 144
    .line 145
    if-ne v0, p1, :cond_b

    .line 146
    .line 147
    check-cast p2, Ljava/lang/Integer;

    .line 148
    .line 149
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 150
    .line 151
    .line 152
    move-result p1

    .line 153
    iput p1, p0, Lq8/fd;->t0:I

    .line 154
    .line 155
    monitor-enter p0

    .line 156
    :try_start_0
    iget-wide p1, p0, Lq8/gd;->F0:J

    .line 157
    .line 158
    const-wide/16 v2, 0x1000

    .line 159
    .line 160
    or-long/2addr p1, v2

    .line 161
    iput-wide p1, p0, Lq8/gd;->F0:J

    .line 162
    .line 163
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 164
    invoke-virtual {p0, v0}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 165
    .line 166
    .line 167
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 168
    .line 169
    .line 170
    return v1

    .line 171
    :catchall_0
    move-exception p1

    .line 172
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 173
    throw p1

    .line 174
    :cond_b
    const/4 p0, 0x0

    .line 175
    return p0
.end method

.method public final l()V
    .locals 66

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v2, v1, Lq8/gd;->F0:J

    .line 5
    .line 6
    const-wide/16 v4, 0x0

    .line 7
    .line 8
    iput-wide v4, v1, Lq8/gd;->F0:J

    .line 9
    .line 10
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    iget-object v8, v1, Lq8/fd;->p0:Lq8/w0;

    .line 12
    .line 13
    iget-object v12, v1, Lq8/fd;->j0:Lcom/apple/android/music/model/CollectionItemView;

    .line 14
    .line 15
    iget-boolean v0, v1, Lq8/fd;->u0:Z

    .line 16
    .line 17
    iget-boolean v6, v1, Lq8/fd;->n0:Z

    .line 18
    .line 19
    iget-boolean v7, v1, Lq8/fd;->s0:Z

    .line 20
    .line 21
    iget-boolean v9, v1, Lq8/fd;->o0:Z

    .line 22
    .line 23
    iget v10, v1, Lq8/fd;->l0:I

    .line 24
    .line 25
    iget-boolean v11, v1, Lq8/fd;->m0:Z

    .line 26
    .line 27
    iget v13, v1, Lq8/fd;->q0:F

    .line 28
    .line 29
    iget-object v14, v1, Lq8/fd;->k0:Lcom/apple/android/music/common/R0;

    .line 30
    .line 31
    iget v15, v1, Lq8/fd;->t0:I

    .line 32
    .line 33
    const-wide/32 v20, 0x80bed

    .line 34
    .line 35
    .line 36
    and-long v16, v2, v20

    .line 37
    .line 38
    cmp-long v16, v16, v4

    .line 39
    .line 40
    const-wide/32 v22, 0x80080

    .line 41
    .line 42
    .line 43
    const-wide/32 v17, 0x800a1

    .line 44
    .line 45
    .line 46
    const-wide/32 v24, 0x80020

    .line 47
    .line 48
    .line 49
    const/16 v19, 0x8

    .line 50
    .line 51
    move-wide/from16 v26, v4

    .line 52
    .line 53
    if-eqz v16, :cond_a

    .line 54
    .line 55
    and-long v28, v2, v24

    .line 56
    .line 57
    cmp-long v5, v28, v26

    .line 58
    .line 59
    if-eqz v5, :cond_1

    .line 60
    .line 61
    if-eqz v6, :cond_0

    .line 62
    .line 63
    const-wide v28, 0x2000080000000L

    .line 64
    .line 65
    .line 66
    .line 67
    .line 68
    :goto_0
    or-long v2, v2, v28

    .line 69
    .line 70
    goto :goto_1

    .line 71
    :cond_0
    const-wide v28, 0x1000040000000L

    .line 72
    .line 73
    .line 74
    .line 75
    .line 76
    goto :goto_0

    .line 77
    :cond_1
    :goto_1
    and-long v28, v2, v17

    .line 78
    .line 79
    cmp-long v5, v28, v26

    .line 80
    .line 81
    if-eqz v5, :cond_3

    .line 82
    .line 83
    if-eqz v6, :cond_2

    .line 84
    .line 85
    const-wide v28, 0x800000000L

    .line 86
    .line 87
    .line 88
    .line 89
    .line 90
    :goto_2
    or-long v2, v2, v28

    .line 91
    .line 92
    goto :goto_3

    .line 93
    :cond_2
    const-wide v28, 0x400000000L

    .line 94
    .line 95
    .line 96
    .line 97
    .line 98
    goto :goto_2

    .line 99
    :cond_3
    :goto_3
    and-long v28, v2, v22

    .line 100
    .line 101
    cmp-long v5, v28, v26

    .line 102
    .line 103
    if-eqz v5, :cond_5

    .line 104
    .line 105
    if-eqz v9, :cond_4

    .line 106
    .line 107
    const-wide/32 v28, 0x20000000

    .line 108
    .line 109
    .line 110
    :goto_4
    or-long v2, v2, v28

    .line 111
    .line 112
    goto :goto_5

    .line 113
    :cond_4
    const-wide/32 v28, 0x10000000

    .line 114
    .line 115
    .line 116
    goto :goto_4

    .line 117
    :cond_5
    :goto_5
    and-long v28, v2, v24

    .line 118
    .line 119
    cmp-long v5, v28, v26

    .line 120
    .line 121
    if-eqz v5, :cond_7

    .line 122
    .line 123
    if-eqz v6, :cond_6

    .line 124
    .line 125
    const/4 v5, 0x0

    .line 126
    goto :goto_6

    .line 127
    :cond_6
    move/from16 v5, v19

    .line 128
    .line 129
    :goto_6
    move/from16 v16, v6

    .line 130
    .line 131
    goto :goto_7

    .line 132
    :cond_7
    const/4 v5, 0x0

    .line 133
    const/16 v16, 0x0

    .line 134
    .line 135
    :goto_7
    and-long v28, v2, v22

    .line 136
    .line 137
    cmp-long v28, v28, v26

    .line 138
    .line 139
    if-eqz v28, :cond_9

    .line 140
    .line 141
    if-eqz v9, :cond_8

    .line 142
    .line 143
    move/from16 v28, v19

    .line 144
    .line 145
    goto :goto_8

    .line 146
    :cond_8
    const/16 v28, 0x0

    .line 147
    .line 148
    :goto_8
    move/from16 v30, v16

    .line 149
    .line 150
    move/from16 v31, v28

    .line 151
    .line 152
    goto :goto_a

    .line 153
    :cond_9
    move/from16 v30, v16

    .line 154
    .line 155
    :goto_9
    const/16 v31, 0x0

    .line 156
    .line 157
    goto :goto_a

    .line 158
    :cond_a
    const/4 v5, 0x0

    .line 159
    const/16 v30, 0x0

    .line 160
    .line 161
    goto :goto_9

    .line 162
    :goto_a
    const-wide/32 v28, 0xbebed

    .line 163
    .line 164
    .line 165
    and-long v28, v2, v28

    .line 166
    .line 167
    cmp-long v16, v28, v26

    .line 168
    .line 169
    const-wide/32 v28, 0x86001

    .line 170
    .line 171
    .line 172
    const-wide/32 v32, 0x98001

    .line 173
    .line 174
    .line 175
    const-wide v34, 0x80000000000L

    .line 176
    .line 177
    .line 178
    .line 179
    .line 180
    const-wide v36, 0x200000000L

    .line 181
    .line 182
    .line 183
    .line 184
    .line 185
    const-wide/32 v38, 0xa0001

    .line 186
    .line 187
    .line 188
    const/16 v40, 0x1

    .line 189
    .line 190
    const-wide/32 v41, 0x80001

    .line 191
    .line 192
    .line 193
    const/16 v43, 0x0

    .line 194
    .line 195
    const/16 v44, 0x0

    .line 196
    .line 197
    if-eqz v16, :cond_1c

    .line 198
    .line 199
    and-long v45, v2, v38

    .line 200
    .line 201
    cmp-long v16, v45, v26

    .line 202
    .line 203
    if-eqz v16, :cond_f

    .line 204
    .line 205
    if-eqz v12, :cond_b

    .line 206
    .line 207
    invoke-interface {v12}, Lcom/apple/android/music/model/CollectionItemView;->getSubTitle()Ljava/lang/String;

    .line 208
    .line 209
    .line 210
    move-result-object v45

    .line 211
    goto :goto_b

    .line 212
    :cond_b
    move-object/from16 v45, v43

    .line 213
    .line 214
    :goto_b
    if-nez v45, :cond_c

    .line 215
    .line 216
    move/from16 v45, v40

    .line 217
    .line 218
    goto :goto_c

    .line 219
    :cond_c
    const/16 v45, 0x0

    .line 220
    .line 221
    :goto_c
    if-eqz v16, :cond_e

    .line 222
    .line 223
    if-eqz v45, :cond_d

    .line 224
    .line 225
    const-wide/32 v46, 0x8000000

    .line 226
    .line 227
    .line 228
    :goto_d
    or-long v2, v2, v46

    .line 229
    .line 230
    goto :goto_e

    .line 231
    :cond_d
    const-wide/32 v46, 0x4000000

    .line 232
    .line 233
    .line 234
    goto :goto_d

    .line 235
    :cond_e
    :goto_e
    if-eqz v45, :cond_f

    .line 236
    .line 237
    move/from16 v16, v19

    .line 238
    .line 239
    goto :goto_f

    .line 240
    :cond_f
    const/16 v16, 0x0

    .line 241
    .line 242
    :goto_f
    and-long v45, v2, v41

    .line 243
    .line 244
    cmp-long v45, v45, v26

    .line 245
    .line 246
    if-eqz v45, :cond_18

    .line 247
    .line 248
    invoke-static {v12}, Lq8/I8;->I(Lcom/apple/android/music/model/CollectionItemView;)I

    .line 249
    .line 250
    .line 251
    move-result v46

    .line 252
    if-eqz v12, :cond_10

    .line 253
    .line 254
    invoke-interface {v12}, Lcom/apple/android/music/model/CollectionItemView;->getSocialProfiles()Ljava/util/Collection;

    .line 255
    .line 256
    .line 257
    move-result-object v44

    .line 258
    invoke-interface {v12}, Lcom/apple/android/music/model/CollectionItemView;->isPlaying()Z

    .line 259
    .line 260
    .line 261
    move-result v47

    .line 262
    invoke-interface {v12}, Lcom/apple/android/music/model/CollectionItemView;->getPositionInPlaylist()I

    .line 263
    .line 264
    .line 265
    move-result v48

    .line 266
    invoke-interface {v12}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 267
    .line 268
    .line 269
    move-result v49

    .line 270
    invoke-interface {v12}, Lcom/apple/android/music/model/CollectionItemView;->getImageAspectRatio()F

    .line 271
    .line 272
    .line 273
    move-result v50

    .line 274
    goto :goto_10

    .line 275
    :cond_10
    move/from16 v50, v44

    .line 276
    .line 277
    const/16 v47, 0x0

    .line 278
    .line 279
    const/16 v48, 0x0

    .line 280
    .line 281
    const/16 v49, 0x0

    .line 282
    .line 283
    move-object/from16 v44, v43

    .line 284
    .line 285
    :goto_10
    if-eqz v45, :cond_12

    .line 286
    .line 287
    if-eqz v47, :cond_11

    .line 288
    .line 289
    const-wide/32 v51, 0x2000000

    .line 290
    .line 291
    .line 292
    :goto_11
    or-long v2, v2, v51

    .line 293
    .line 294
    goto :goto_12

    .line 295
    :cond_11
    const-wide/32 v51, 0x1000000

    .line 296
    .line 297
    .line 298
    goto :goto_11

    .line 299
    :cond_12
    :goto_12
    if-eqz v44, :cond_13

    .line 300
    .line 301
    move/from16 v45, v40

    .line 302
    .line 303
    goto :goto_13

    .line 304
    :cond_13
    const/16 v45, 0x0

    .line 305
    .line 306
    :goto_13
    if-eqz v47, :cond_14

    .line 307
    .line 308
    const/16 v51, 0x0

    .line 309
    .line 310
    goto :goto_14

    .line 311
    :cond_14
    move/from16 v51, v19

    .line 312
    .line 313
    :goto_14
    invoke-static/range {v49 .. v49}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 314
    .line 315
    .line 316
    move-result-object v49

    .line 317
    invoke-static/range {v49 .. v49}, Lcom/apple/android/music/collection/mediaapi/controller/b$c;->a(Ljava/lang/Integer;)Z

    .line 318
    .line 319
    .line 320
    move-result v49

    .line 321
    and-long v52, v2, v41

    .line 322
    .line 323
    cmp-long v52, v52, v26

    .line 324
    .line 325
    if-eqz v52, :cond_16

    .line 326
    .line 327
    if-eqz v45, :cond_15

    .line 328
    .line 329
    or-long v2, v2, v36

    .line 330
    .line 331
    goto :goto_15

    .line 332
    :cond_15
    const-wide v52, 0x100000000L

    .line 333
    .line 334
    .line 335
    .line 336
    .line 337
    or-long v2, v2, v52

    .line 338
    .line 339
    :cond_16
    :goto_15
    and-long v52, v2, v41

    .line 340
    .line 341
    cmp-long v52, v52, v26

    .line 342
    .line 343
    if-eqz v52, :cond_19

    .line 344
    .line 345
    if-eqz v49, :cond_17

    .line 346
    .line 347
    or-long v2, v2, v34

    .line 348
    .line 349
    goto :goto_16

    .line 350
    :cond_17
    const-wide v52, 0x40000000000L

    .line 351
    .line 352
    .line 353
    .line 354
    .line 355
    or-long v2, v2, v52

    .line 356
    .line 357
    goto :goto_16

    .line 358
    :cond_18
    move/from16 v50, v44

    .line 359
    .line 360
    const/16 v45, 0x0

    .line 361
    .line 362
    const/16 v46, 0x0

    .line 363
    .line 364
    const/16 v47, 0x0

    .line 365
    .line 366
    const/16 v48, 0x0

    .line 367
    .line 368
    const/16 v49, 0x0

    .line 369
    .line 370
    const/16 v51, 0x0

    .line 371
    .line 372
    move-object/from16 v44, v43

    .line 373
    .line 374
    :cond_19
    :goto_16
    and-long v52, v2, v32

    .line 375
    .line 376
    cmp-long v52, v52, v26

    .line 377
    .line 378
    if-eqz v52, :cond_1a

    .line 379
    .line 380
    if-eqz v12, :cond_1a

    .line 381
    .line 382
    invoke-interface {v12}, Lcom/apple/android/music/model/CollectionItemView;->isExplicit()Z

    .line 383
    .line 384
    .line 385
    move-result v52

    .line 386
    invoke-interface {v12}, Lcom/apple/android/music/model/CollectionItemView;->getTitle()Ljava/lang/String;

    .line 387
    .line 388
    .line 389
    move-result-object v53

    .line 390
    goto :goto_17

    .line 391
    :cond_1a
    move-object/from16 v53, v43

    .line 392
    .line 393
    const/16 v52, 0x0

    .line 394
    .line 395
    :goto_17
    and-long v54, v2, v28

    .line 396
    .line 397
    cmp-long v54, v54, v26

    .line 398
    .line 399
    if-eqz v54, :cond_1b

    .line 400
    .line 401
    if-eqz v12, :cond_1b

    .line 402
    .line 403
    invoke-interface {v12}, Lcom/apple/android/music/model/CollectionItemView;->getImageUrl()Ljava/lang/String;

    .line 404
    .line 405
    .line 406
    move-result-object v54

    .line 407
    invoke-interface {v12}, Lcom/apple/android/music/model/CollectionItemView;->getImageUrls()[Ljava/lang/String;

    .line 408
    .line 409
    .line 410
    move-result-object v55

    .line 411
    move/from16 v4, v46

    .line 412
    .line 413
    move/from16 v46, v0

    .line 414
    .line 415
    move v0, v4

    .line 416
    move/from16 v56, v16

    .line 417
    .line 418
    :goto_18
    move/from16 v4, v50

    .line 419
    .line 420
    move/from16 v57, v52

    .line 421
    .line 422
    move-object/from16 v58, v53

    .line 423
    .line 424
    move/from16 v50, v6

    .line 425
    .line 426
    move/from16 v6, v51

    .line 427
    .line 428
    move-wide/from16 v64, v2

    .line 429
    .line 430
    move/from16 v2, v47

    .line 431
    .line 432
    move/from16 v3, v48

    .line 433
    .line 434
    move-wide/from16 v47, v64

    .line 435
    .line 436
    goto :goto_19

    .line 437
    :cond_1b
    move/from16 v4, v46

    .line 438
    .line 439
    move/from16 v46, v0

    .line 440
    .line 441
    move v0, v4

    .line 442
    move/from16 v56, v16

    .line 443
    .line 444
    move-object/from16 v54, v43

    .line 445
    .line 446
    move-object/from16 v55, v54

    .line 447
    .line 448
    goto :goto_18

    .line 449
    :cond_1c
    move/from16 v46, v0

    .line 450
    .line 451
    move-wide/from16 v47, v2

    .line 452
    .line 453
    move/from16 v50, v6

    .line 454
    .line 455
    move-object/from16 v54, v43

    .line 456
    .line 457
    move-object/from16 v55, v54

    .line 458
    .line 459
    move-object/from16 v58, v55

    .line 460
    .line 461
    move/from16 v4, v44

    .line 462
    .line 463
    const/4 v0, 0x0

    .line 464
    const/4 v2, 0x0

    .line 465
    const/4 v3, 0x0

    .line 466
    const/4 v6, 0x0

    .line 467
    const/16 v45, 0x0

    .line 468
    .line 469
    const/16 v49, 0x0

    .line 470
    .line 471
    const/16 v56, 0x0

    .line 472
    .line 473
    const/16 v57, 0x0

    .line 474
    .line 475
    move-object/from16 v44, v58

    .line 476
    .line 477
    :goto_19
    const-wide/32 v51, 0x81100

    .line 478
    .line 479
    .line 480
    and-long v59, v47, v51

    .line 481
    .line 482
    cmp-long v53, v59, v26

    .line 483
    .line 484
    if-eqz v53, :cond_20

    .line 485
    .line 486
    if-ne v10, v15, :cond_1d

    .line 487
    .line 488
    move/from16 v15, v40

    .line 489
    .line 490
    goto :goto_1a

    .line 491
    :cond_1d
    const/4 v15, 0x0

    .line 492
    :goto_1a
    if-eqz v53, :cond_1f

    .line 493
    .line 494
    if-eqz v15, :cond_1e

    .line 495
    .line 496
    const-wide v59, 0x8000000000L

    .line 497
    .line 498
    .line 499
    .line 500
    .line 501
    :goto_1b
    or-long v47, v47, v59

    .line 502
    .line 503
    goto :goto_1c

    .line 504
    :cond_1e
    const-wide v59, 0x4000000000L

    .line 505
    .line 506
    .line 507
    .line 508
    .line 509
    goto :goto_1b

    .line 510
    :cond_1f
    :goto_1c
    if-eqz v15, :cond_20

    .line 511
    .line 512
    move/from16 v15, v19

    .line 513
    .line 514
    goto :goto_1d

    .line 515
    :cond_20
    const/4 v15, 0x0

    .line 516
    :goto_1d
    and-long v59, v47, v17

    .line 517
    .line 518
    cmp-long v53, v59, v26

    .line 519
    .line 520
    const-wide v59, 0x2000000000L

    .line 521
    .line 522
    .line 523
    .line 524
    .line 525
    if-eqz v53, :cond_23

    .line 526
    .line 527
    if-eqz v50, :cond_21

    .line 528
    .line 529
    move/from16 v61, v40

    .line 530
    .line 531
    goto :goto_1e

    .line 532
    :cond_21
    move/from16 v61, v9

    .line 533
    .line 534
    :goto_1e
    if-eqz v53, :cond_24

    .line 535
    .line 536
    if-eqz v61, :cond_22

    .line 537
    .line 538
    or-long v47, v47, v59

    .line 539
    .line 540
    goto :goto_1f

    .line 541
    :cond_22
    const-wide v62, 0x1000000000L

    .line 542
    .line 543
    .line 544
    .line 545
    .line 546
    or-long v47, v47, v62

    .line 547
    .line 548
    goto :goto_1f

    .line 549
    :cond_23
    const/16 v61, 0x0

    .line 550
    .line 551
    :cond_24
    :goto_1f
    and-long v34, v47, v34

    .line 552
    .line 553
    cmp-long v34, v34, v26

    .line 554
    .line 555
    move/from16 v35, v13

    .line 556
    .line 557
    if-eqz v34, :cond_28

    .line 558
    .line 559
    invoke-static {v12}, Lcom/apple/android/music/collection/mediaapi/controller/b;->p(Lcom/apple/android/music/model/CollectionItemView;)Z

    .line 560
    .line 561
    .line 562
    move-result v53

    .line 563
    if-eqz v34, :cond_26

    .line 564
    .line 565
    if-eqz v53, :cond_25

    .line 566
    .line 567
    const-wide/high16 v62, 0x8000000000000L

    .line 568
    .line 569
    :goto_20
    or-long v47, v47, v62

    .line 570
    .line 571
    goto :goto_21

    .line 572
    :cond_25
    const-wide/high16 v62, 0x4000000000000L

    .line 573
    .line 574
    goto :goto_20

    .line 575
    :cond_26
    :goto_21
    if-eqz v53, :cond_27

    .line 576
    .line 577
    goto :goto_22

    .line 578
    :cond_27
    const/16 v34, 0x4

    .line 579
    .line 580
    goto :goto_23

    .line 581
    :cond_28
    :goto_22
    const/16 v34, 0x0

    .line 582
    .line 583
    :goto_23
    and-long v36, v47, v36

    .line 584
    .line 585
    cmp-long v36, v36, v26

    .line 586
    .line 587
    if-eqz v36, :cond_2a

    .line 588
    .line 589
    if-eqz v44, :cond_29

    .line 590
    .line 591
    invoke-interface/range {v44 .. v44}, Ljava/util/Collection;->size()I

    .line 592
    .line 593
    .line 594
    move-result v36

    .line 595
    goto :goto_24

    .line 596
    :cond_29
    const/16 v36, 0x0

    .line 597
    .line 598
    :goto_24
    if-lez v36, :cond_2a

    .line 599
    .line 600
    move/from16 v36, v40

    .line 601
    .line 602
    goto :goto_25

    .line 603
    :cond_2a
    const/16 v36, 0x0

    .line 604
    .line 605
    :goto_25
    and-long v62, v47, v41

    .line 606
    .line 607
    cmp-long v37, v62, v26

    .line 608
    .line 609
    if-eqz v37, :cond_35

    .line 610
    .line 611
    if-eqz v45, :cond_2b

    .line 612
    .line 613
    goto :goto_26

    .line 614
    :cond_2b
    const/16 v36, 0x0

    .line 615
    .line 616
    :goto_26
    if-eqz v49, :cond_2c

    .line 617
    .line 618
    goto :goto_27

    .line 619
    :cond_2c
    move/from16 v34, v19

    .line 620
    .line 621
    :goto_27
    if-eqz v37, :cond_2e

    .line 622
    .line 623
    if-eqz v36, :cond_2d

    .line 624
    .line 625
    const-wide v44, 0x20000200000L

    .line 626
    .line 627
    .line 628
    .line 629
    .line 630
    :goto_28
    or-long v47, v47, v44

    .line 631
    .line 632
    goto :goto_29

    .line 633
    :cond_2d
    const-wide v44, 0x10000100000L

    .line 634
    .line 635
    .line 636
    .line 637
    .line 638
    goto :goto_28

    .line 639
    :cond_2e
    :goto_29
    if-eqz v36, :cond_2f

    .line 640
    .line 641
    move/from16 v37, v19

    .line 642
    .line 643
    goto :goto_2a

    .line 644
    :cond_2f
    const/16 v37, 0x0

    .line 645
    .line 646
    :goto_2a
    if-eqz v36, :cond_30

    .line 647
    .line 648
    const/16 v36, 0x0

    .line 649
    .line 650
    goto :goto_2b

    .line 651
    :cond_30
    move/from16 v36, v19

    .line 652
    .line 653
    :goto_2b
    if-nez v36, :cond_31

    .line 654
    .line 655
    goto :goto_2c

    .line 656
    :cond_31
    const/16 v40, 0x0

    .line 657
    .line 658
    :goto_2c
    and-long v44, v47, v41

    .line 659
    .line 660
    cmp-long v44, v44, v26

    .line 661
    .line 662
    if-eqz v44, :cond_33

    .line 663
    .line 664
    if-eqz v40, :cond_32

    .line 665
    .line 666
    const-wide v44, 0x200000800000L

    .line 667
    .line 668
    .line 669
    .line 670
    .line 671
    :goto_2d
    or-long v44, v47, v44

    .line 672
    .line 673
    move-wide/from16 v47, v44

    .line 674
    .line 675
    goto :goto_2e

    .line 676
    :cond_32
    const-wide v44, 0x100000400000L

    .line 677
    .line 678
    .line 679
    .line 680
    .line 681
    goto :goto_2d

    .line 682
    :cond_33
    :goto_2e
    if-eqz v40, :cond_34

    .line 683
    .line 684
    const/16 v44, 0x0

    .line 685
    .line 686
    goto :goto_2f

    .line 687
    :cond_34
    move/from16 v44, v19

    .line 688
    .line 689
    :goto_2f
    move/from16 v13, v36

    .line 690
    .line 691
    move/from16 v36, v7

    .line 692
    .line 693
    move v7, v13

    .line 694
    move/from16 v13, v37

    .line 695
    .line 696
    move-object/from16 v37, v8

    .line 697
    .line 698
    move v8, v13

    .line 699
    move/from16 v13, v44

    .line 700
    .line 701
    move/from16 v44, v9

    .line 702
    .line 703
    move v9, v13

    .line 704
    move/from16 v13, v34

    .line 705
    .line 706
    goto :goto_30

    .line 707
    :cond_35
    move/from16 v36, v7

    .line 708
    .line 709
    move-object/from16 v37, v8

    .line 710
    .line 711
    move/from16 v44, v9

    .line 712
    .line 713
    const/4 v7, 0x0

    .line 714
    const/4 v8, 0x0

    .line 715
    const/4 v9, 0x0

    .line 716
    const/4 v13, 0x0

    .line 717
    const/16 v40, 0x0

    .line 718
    .line 719
    :goto_30
    and-long v62, v47, v41

    .line 720
    .line 721
    cmp-long v45, v62, v26

    .line 722
    .line 723
    if-eqz v45, :cond_3a

    .line 724
    .line 725
    if-eqz v40, :cond_36

    .line 726
    .line 727
    move/from16 v40, v2

    .line 728
    .line 729
    goto :goto_31

    .line 730
    :cond_36
    const/16 v40, 0x0

    .line 731
    .line 732
    :goto_31
    if-eqz v45, :cond_38

    .line 733
    .line 734
    if-eqz v40, :cond_37

    .line 735
    .line 736
    const-wide v62, 0x800000000000L

    .line 737
    .line 738
    .line 739
    .line 740
    .line 741
    :goto_32
    or-long v47, v47, v62

    .line 742
    .line 743
    goto :goto_33

    .line 744
    :cond_37
    const-wide v62, 0x400000000000L

    .line 745
    .line 746
    .line 747
    .line 748
    .line 749
    goto :goto_32

    .line 750
    :cond_38
    :goto_33
    if-eqz v40, :cond_39

    .line 751
    .line 752
    const/16 v19, 0x0

    .line 753
    .line 754
    :cond_39
    move/from16 v64, v19

    .line 755
    .line 756
    move/from16 v19, v10

    .line 757
    .line 758
    move/from16 v10, v64

    .line 759
    .line 760
    goto :goto_34

    .line 761
    :cond_3a
    move/from16 v19, v10

    .line 762
    .line 763
    const/4 v10, 0x0

    .line 764
    :goto_34
    and-long v59, v47, v59

    .line 765
    .line 766
    cmp-long v40, v59, v26

    .line 767
    .line 768
    if-eqz v40, :cond_3c

    .line 769
    .line 770
    if-eqz v12, :cond_3b

    .line 771
    .line 772
    invoke-interface {v12}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 773
    .line 774
    .line 775
    move-result v40

    .line 776
    move/from16 v45, v40

    .line 777
    .line 778
    move/from16 v40, v11

    .line 779
    .line 780
    move/from16 v11, v45

    .line 781
    .line 782
    :goto_35
    move-object/from16 v45, v14

    .line 783
    .line 784
    goto :goto_36

    .line 785
    :cond_3b
    move/from16 v40, v11

    .line 786
    .line 787
    const/4 v11, 0x0

    .line 788
    goto :goto_35

    .line 789
    :goto_36
    iget-object v14, v1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 790
    .line 791
    invoke-virtual {v14}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 792
    .line 793
    .line 794
    move-result-object v14

    .line 795
    invoke-static {v14, v11}, Lcom/apple/android/music/utils/L0;->b(Landroid/content/Context;I)Ljava/lang/String;

    .line 796
    .line 797
    .line 798
    move-result-object v11

    .line 799
    goto :goto_37

    .line 800
    :cond_3c
    move/from16 v40, v11

    .line 801
    .line 802
    move-object/from16 v45, v14

    .line 803
    .line 804
    move-object/from16 v11, v43

    .line 805
    .line 806
    :goto_37
    and-long v17, v47, v17

    .line 807
    .line 808
    cmp-long v49, v17, v26

    .line 809
    .line 810
    if-eqz v49, :cond_3e

    .line 811
    .line 812
    if-eqz v61, :cond_3d

    .line 813
    .line 814
    :goto_38
    move-object/from16 v43, v11

    .line 815
    .line 816
    goto :goto_39

    .line 817
    :cond_3d
    iget-object v11, v1, Lq8/fd;->d0:Lcom/apple/android/music/common/views/CustomCheckBox;

    .line 818
    .line 819
    invoke-virtual {v11}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 820
    .line 821
    .line 822
    move-result-object v11

    .line 823
    const v14, 0x7f140910

    .line 824
    .line 825
    .line 826
    invoke-virtual {v11, v14}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 827
    .line 828
    .line 829
    move-result-object v11

    .line 830
    goto :goto_38

    .line 831
    :cond_3e
    :goto_39
    and-long v17, v47, v41

    .line 832
    .line 833
    cmp-long v11, v17, v26

    .line 834
    .line 835
    if-eqz v11, :cond_3f

    .line 836
    .line 837
    iget-object v11, v1, Lq8/fd;->p0:Lq8/w0;

    .line 838
    .line 839
    invoke-interface {v11}, Landroidx/databinding/f;->p()Lq8/W2;

    .line 840
    .line 841
    .line 842
    move-result-object v11

    .line 843
    iget-object v14, v1, Lq8/fd;->Y:Lcom/apple/android/music/common/views/CustomTextView;

    .line 844
    .line 845
    invoke-interface {v11, v14, v3}, Lq8/w0;->j(Lcom/apple/android/music/common/views/CustomTextView;I)V

    .line 846
    .line 847
    .line 848
    iget-object v3, v1, Lq8/fd;->b0:Landroid/widget/FrameLayout;

    .line 849
    .line 850
    invoke-virtual {v3, v7}, Landroid/view/View;->setVisibility(I)V

    .line 851
    .line 852
    .line 853
    iget-object v3, v1, Lq8/fd;->c0:Lcom/apple/android/music/common/CustomImageView;

    .line 854
    .line 855
    invoke-virtual {v3, v4}, Lcom/apple/android/music/common/CustomImageView;->setAspectRatio(F)V

    .line 856
    .line 857
    .line 858
    iget-object v3, v1, Lq8/fd;->e0:Landroid/widget/ImageView;

    .line 859
    .line 860
    invoke-virtual {v3, v13}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 861
    .line 862
    .line 863
    iget-object v3, v1, Lq8/gd;->v0:Lcom/apple/android/music/social/views/SocialBadgeView;

    .line 864
    .line 865
    invoke-virtual {v3, v9}, Landroid/view/View;->setVisibility(I)V

    .line 866
    .line 867
    .line 868
    iget-object v3, v1, Lq8/gd;->v0:Lcom/apple/android/music/social/views/SocialBadgeView;

    .line 869
    .line 870
    invoke-virtual {v3, v12}, Lcom/apple/android/music/social/views/SocialBadgeView;->setBadgeContentItem(Lcom/apple/android/music/model/CollectionItemView;)V

    .line 871
    .line 872
    .line 873
    iget-object v3, v1, Lq8/fd;->p0:Lq8/w0;

    .line 874
    .line 875
    invoke-interface {v3}, Landroidx/databinding/f;->p()Lq8/W2;

    .line 876
    .line 877
    .line 878
    move-result-object v3

    .line 879
    iget-object v7, v1, Lq8/gd;->w0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 880
    .line 881
    invoke-interface {v3, v7, v12}, Lq8/w0;->m(Landroid/widget/TextView;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 882
    .line 883
    .line 884
    iget-object v3, v1, Lq8/fd;->p0:Lq8/w0;

    .line 885
    .line 886
    invoke-interface {v3}, Landroidx/databinding/f;->p()Lq8/W2;

    .line 887
    .line 888
    .line 889
    move-result-object v3

    .line 890
    iget-object v7, v1, Lq8/gd;->w0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 891
    .line 892
    const/4 v11, 0x0

    .line 893
    invoke-interface {v3, v7, v12, v11}, Lq8/w0;->d(Landroid/widget/TextView;Lcom/apple/android/music/model/CollectionItemView;Z)V

    .line 894
    .line 895
    .line 896
    iget-object v3, v1, Lq8/gd;->x0:Landroid/widget/FrameLayout;

    .line 897
    .line 898
    invoke-virtual {v3, v8}, Landroid/view/View;->setVisibility(I)V

    .line 899
    .line 900
    .line 901
    iget-object v3, v1, Lq8/gd;->y0:Lcom/apple/android/music/common/views/ContentArtDancingBarView;

    .line 902
    .line 903
    invoke-virtual {v3, v6}, Landroid/view/View;->setVisibility(I)V

    .line 904
    .line 905
    .line 906
    iget-object v3, v1, Lq8/gd;->y0:Lcom/apple/android/music/common/views/ContentArtDancingBarView;

    .line 907
    .line 908
    invoke-virtual {v3, v4}, Lcom/apple/android/music/common/views/ContentArtDancingBarView;->setAspectRatio(F)V

    .line 909
    .line 910
    .line 911
    iget-object v3, v1, Lq8/gd;->y0:Lcom/apple/android/music/common/views/ContentArtDancingBarView;

    .line 912
    .line 913
    invoke-virtual {v3, v12}, Lcom/apple/android/music/common/views/ContentArtDancingBarView;->setContentItemForDancingBar(Lcom/apple/android/music/model/CollectionItemView;)V

    .line 914
    .line 915
    .line 916
    iget-object v3, v1, Lq8/gd;->y0:Lcom/apple/android/music/common/views/ContentArtDancingBarView;

    .line 917
    .line 918
    invoke-virtual {v3, v2}, Lcom/apple/android/music/common/views/N;->setPlaying(Z)V

    .line 919
    .line 920
    .line 921
    iget-object v3, v1, Lq8/gd;->z0:Lcom/apple/android/music/common/CustomImageView;

    .line 922
    .line 923
    invoke-virtual {v3, v9}, Landroid/view/View;->setVisibility(I)V

    .line 924
    .line 925
    .line 926
    iget-object v3, v1, Lq8/gd;->z0:Lcom/apple/android/music/common/CustomImageView;

    .line 927
    .line 928
    invoke-virtual {v3, v4}, Lcom/apple/android/music/common/CustomImageView;->setAspectRatio(F)V

    .line 929
    .line 930
    .line 931
    iget-object v3, v1, Lq8/gd;->A0:Lcom/apple/android/music/common/views/ContentArtDancingBarView;

    .line 932
    .line 933
    invoke-virtual {v3, v10}, Landroid/view/View;->setVisibility(I)V

    .line 934
    .line 935
    .line 936
    iget-object v3, v1, Lq8/gd;->A0:Lcom/apple/android/music/common/views/ContentArtDancingBarView;

    .line 937
    .line 938
    invoke-virtual {v3, v4}, Lcom/apple/android/music/common/views/ContentArtDancingBarView;->setAspectRatio(F)V

    .line 939
    .line 940
    .line 941
    iget-object v3, v1, Lq8/gd;->A0:Lcom/apple/android/music/common/views/ContentArtDancingBarView;

    .line 942
    .line 943
    invoke-virtual {v3, v12}, Lcom/apple/android/music/common/views/ContentArtDancingBarView;->setContentItemForDancingBar(Lcom/apple/android/music/model/CollectionItemView;)V

    .line 944
    .line 945
    .line 946
    iget-object v3, v1, Lq8/gd;->A0:Lcom/apple/android/music/common/views/ContentArtDancingBarView;

    .line 947
    .line 948
    invoke-virtual {v3, v2}, Lcom/apple/android/music/common/views/N;->setPlaying(Z)V

    .line 949
    .line 950
    .line 951
    iget-object v2, v1, Lq8/fd;->i0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 952
    .line 953
    invoke-virtual {v2, v0}, Landroid/widget/TextView;->setMaxLines(I)V

    .line 954
    .line 955
    .line 956
    iget-object v0, v1, Lq8/fd;->i0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 957
    .line 958
    invoke-static {v0, v12}, Lq8/G0;->w(Landroid/widget/TextView;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 959
    .line 960
    .line 961
    iget-object v0, v1, Lq8/fd;->p0:Lq8/w0;

    .line 962
    .line 963
    invoke-interface {v0}, Landroidx/databinding/f;->p()Lq8/W2;

    .line 964
    .line 965
    .line 966
    move-result-object v0

    .line 967
    iget-object v2, v1, Lq8/fd;->i0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 968
    .line 969
    invoke-interface {v0, v2, v12}, Lq8/w0;->s(Landroid/widget/TextView;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 970
    .line 971
    .line 972
    iget-object v0, v1, Lq8/fd;->i0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 973
    .line 974
    invoke-static {v0, v12}, Lq8/G0;->t(Landroid/widget/TextView;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 975
    .line 976
    .line 977
    :cond_3f
    and-long v2, v47, v51

    .line 978
    .line 979
    cmp-long v0, v2, v26

    .line 980
    .line 981
    if-eqz v0, :cond_40

    .line 982
    .line 983
    iget-object v0, v1, Lq8/fd;->Z:Landroid/view/View;

    .line 984
    .line 985
    invoke-virtual {v0, v15}, Landroid/view/View;->setVisibility(I)V

    .line 986
    .line 987
    .line 988
    :cond_40
    and-long v2, v47, v28

    .line 989
    .line 990
    cmp-long v0, v2, v26

    .line 991
    .line 992
    if-eqz v0, :cond_41

    .line 993
    .line 994
    iget-object v9, v1, Lq8/fd;->p0:Lq8/w0;

    .line 995
    .line 996
    iget-object v10, v1, Lq8/fd;->c0:Lcom/apple/android/music/common/CustomImageView;

    .line 997
    .line 998
    const/16 v16, 0x0

    .line 999
    .line 1000
    const/16 v17, 0x0

    .line 1001
    .line 1002
    const/4 v13, 0x0

    .line 1003
    const/4 v14, 0x0

    .line 1004
    const/16 v18, 0x0

    .line 1005
    .line 1006
    move/from16 v0, v19

    .line 1007
    .line 1008
    const/16 v19, 0x0

    .line 1009
    .line 1010
    move/from16 v3, v35

    .line 1011
    .line 1012
    move/from16 v2, v40

    .line 1013
    .line 1014
    move-object/from16 v6, v43

    .line 1015
    .line 1016
    move-object/from16 v11, v54

    .line 1017
    .line 1018
    move-object/from16 v15, v55

    .line 1019
    .line 1020
    const/4 v4, 0x4

    .line 1021
    invoke-static/range {v9 .. v19}, Lq8/G0;->m(Lq8/w0;Landroid/view/View;Ljava/lang/String;Lcom/apple/android/music/model/CollectionItemView;Lj7/a;Lcom/apple/android/music/i0;[Ljava/lang/String;Ljava/lang/Integer;Lq8/G0$c;FLcom/apple/android/music/model/ArtworkVariantType;)V

    .line 1022
    .line 1023
    .line 1024
    iget-object v9, v1, Lq8/fd;->p0:Lq8/w0;

    .line 1025
    .line 1026
    iget-object v10, v1, Lq8/gd;->z0:Lcom/apple/android/music/common/CustomImageView;

    .line 1027
    .line 1028
    invoke-static/range {v9 .. v19}, Lq8/G0;->m(Lq8/w0;Landroid/view/View;Ljava/lang/String;Lcom/apple/android/music/model/CollectionItemView;Lj7/a;Lcom/apple/android/music/i0;[Ljava/lang/String;Ljava/lang/Integer;Lq8/G0$c;FLcom/apple/android/music/model/ArtworkVariantType;)V

    .line 1029
    .line 1030
    .line 1031
    goto :goto_3a

    .line 1032
    :cond_41
    move/from16 v0, v19

    .line 1033
    .line 1034
    move/from16 v3, v35

    .line 1035
    .line 1036
    move/from16 v2, v40

    .line 1037
    .line 1038
    move-object/from16 v6, v43

    .line 1039
    .line 1040
    const/4 v4, 0x4

    .line 1041
    :goto_3a
    const-wide/32 v7, 0x80200

    .line 1042
    .line 1043
    .line 1044
    and-long v7, v47, v7

    .line 1045
    .line 1046
    cmp-long v7, v7, v26

    .line 1047
    .line 1048
    if-eqz v7, :cond_42

    .line 1049
    .line 1050
    iget-object v7, v1, Lq8/fd;->p0:Lq8/w0;

    .line 1051
    .line 1052
    invoke-interface {v7}, Landroidx/databinding/f;->p()Lq8/W2;

    .line 1053
    .line 1054
    .line 1055
    move-result-object v7

    .line 1056
    iget-object v8, v1, Lq8/fd;->d0:Lcom/apple/android/music/common/views/CustomCheckBox;

    .line 1057
    .line 1058
    invoke-virtual {v7, v8, v2}, Lq8/W2;->D(Landroid/widget/CheckBox;Z)V

    .line 1059
    .line 1060
    .line 1061
    :cond_42
    if-eqz v49, :cond_43

    .line 1062
    .line 1063
    sget v7, Landroidx/databinding/ViewDataBinding;->L:I

    .line 1064
    .line 1065
    if-lt v7, v4, :cond_43

    .line 1066
    .line 1067
    iget-object v4, v1, Lq8/fd;->d0:Lcom/apple/android/music/common/views/CustomCheckBox;

    .line 1068
    .line 1069
    invoke-virtual {v4, v6}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 1070
    .line 1071
    .line 1072
    :cond_43
    and-long v6, v47, v24

    .line 1073
    .line 1074
    cmp-long v4, v6, v26

    .line 1075
    .line 1076
    if-eqz v4, :cond_44

    .line 1077
    .line 1078
    iget-object v4, v1, Lq8/fd;->d0:Lcom/apple/android/music/common/views/CustomCheckBox;

    .line 1079
    .line 1080
    move/from16 v6, v30

    .line 1081
    .line 1082
    invoke-virtual {v4, v6}, Landroid/view/View;->setEnabled(Z)V

    .line 1083
    .line 1084
    .line 1085
    iget-object v4, v1, Lq8/fd;->d0:Lcom/apple/android/music/common/views/CustomCheckBox;

    .line 1086
    .line 1087
    invoke-virtual {v4, v5}, Landroid/view/View;->setVisibility(I)V

    .line 1088
    .line 1089
    .line 1090
    :cond_44
    const-wide/32 v4, 0x80000

    .line 1091
    .line 1092
    .line 1093
    and-long v4, v47, v4

    .line 1094
    .line 1095
    cmp-long v4, v4, v26

    .line 1096
    .line 1097
    if-eqz v4, :cond_45

    .line 1098
    .line 1099
    iget-object v4, v1, Lq8/fd;->d0:Lcom/apple/android/music/common/views/CustomCheckBox;

    .line 1100
    .line 1101
    iget-object v5, v1, Lq8/gd;->B0:LU8/a;

    .line 1102
    .line 1103
    invoke-virtual {v4, v5}, Lcom/apple/android/music/common/views/CustomCheckBox;->setOnCheckedChangeListener(Landroid/widget/CompoundButton$OnCheckedChangeListener;)V

    .line 1104
    .line 1105
    .line 1106
    iget-object v4, v1, Lq8/fd;->f0:Lcom/apple/android/music/common/views/TintableImageView;

    .line 1107
    .line 1108
    iget-object v5, v1, Lq8/gd;->C0:LU8/b;

    .line 1109
    .line 1110
    invoke-virtual {v4, v5}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 1111
    .line 1112
    .line 1113
    iget-object v4, v1, Lq8/fd;->h0:Landroid/widget/FrameLayout;

    .line 1114
    .line 1115
    iget-object v5, v1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 1116
    .line 1117
    invoke-virtual {v5}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 1118
    .line 1119
    .line 1120
    move-result-object v5

    .line 1121
    iget-object v6, v1, Lq8/fd;->h0:Landroid/widget/FrameLayout;

    .line 1122
    .line 1123
    invoke-virtual {v6}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 1124
    .line 1125
    .line 1126
    move-result-object v6

    .line 1127
    const v7, 0x7f070194

    .line 1128
    .line 1129
    .line 1130
    invoke-virtual {v6, v7}, Landroid/content/res/Resources;->getDimension(I)F

    .line 1131
    .line 1132
    .line 1133
    move-result v6

    .line 1134
    invoke-static {v6, v5}, Lq8/G0;->c(FLandroid/content/Context;)F

    .line 1135
    .line 1136
    .line 1137
    move-result v5

    .line 1138
    invoke-static {v4, v5}, LI2/f;->e(Landroid/view/View;F)V

    .line 1139
    .line 1140
    .line 1141
    iget-object v4, v1, Lq8/fd;->h0:Landroid/widget/FrameLayout;

    .line 1142
    .line 1143
    iget-object v5, v1, Lq8/gd;->D0:LU8/b;

    .line 1144
    .line 1145
    invoke-virtual {v4, v5}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 1146
    .line 1147
    .line 1148
    iget-object v4, v1, Lq8/fd;->h0:Landroid/widget/FrameLayout;

    .line 1149
    .line 1150
    iget-object v5, v1, Lq8/gd;->E0:LU8/c;

    .line 1151
    .line 1152
    invoke-virtual {v4, v5}, Landroid/view/View;->setOnLongClickListener(Landroid/view/View$OnLongClickListener;)V

    .line 1153
    .line 1154
    .line 1155
    iget-object v4, v1, Lq8/fd;->p0:Lq8/w0;

    .line 1156
    .line 1157
    invoke-interface {v4}, Landroidx/databinding/f;->p()Lq8/W2;

    .line 1158
    .line 1159
    .line 1160
    move-result-object v5

    .line 1161
    iget-object v6, v1, Lq8/fd;->h0:Landroid/widget/FrameLayout;

    .line 1162
    .line 1163
    const/4 v7, 0x0

    .line 1164
    const/4 v8, 0x0

    .line 1165
    const/4 v9, 0x0

    .line 1166
    const/4 v10, 0x0

    .line 1167
    invoke-interface/range {v5 .. v10}, Lq8/w0;->u(Landroid/view/View;FFLcom/apple/android/music/model/CollectionItemView;I)V

    .line 1168
    .line 1169
    .line 1170
    :cond_45
    and-long v4, v47, v22

    .line 1171
    .line 1172
    cmp-long v4, v4, v26

    .line 1173
    .line 1174
    if-eqz v4, :cond_46

    .line 1175
    .line 1176
    iget-object v4, v1, Lq8/fd;->f0:Lcom/apple/android/music/common/views/TintableImageView;

    .line 1177
    .line 1178
    move/from16 v5, v31

    .line 1179
    .line 1180
    invoke-virtual {v4, v5}, Landroid/view/View;->setVisibility(I)V

    .line 1181
    .line 1182
    .line 1183
    :cond_46
    and-long v4, v47, v20

    .line 1184
    .line 1185
    cmp-long v4, v4, v26

    .line 1186
    .line 1187
    if-eqz v4, :cond_47

    .line 1188
    .line 1189
    iget-object v6, v1, Lq8/fd;->g0:Lcom/apple/android/music/common/TrackActionButton;

    .line 1190
    .line 1191
    const/4 v15, 0x1

    .line 1192
    move v13, v0

    .line 1193
    move-object v7, v12

    .line 1194
    move/from16 v14, v36

    .line 1195
    .line 1196
    move-object/from16 v8, v37

    .line 1197
    .line 1198
    move/from16 v11, v44

    .line 1199
    .line 1200
    move-object/from16 v9, v45

    .line 1201
    .line 1202
    move/from16 v16, v46

    .line 1203
    .line 1204
    move/from16 v10, v50

    .line 1205
    .line 1206
    move v12, v2

    .line 1207
    invoke-static/range {v6 .. v16}, Lcom/apple/android/music/common/a;->a(Lcom/apple/android/music/common/a;Lcom/apple/android/music/model/CollectionItemView;Lq8/w0;Lcom/apple/android/music/common/R0;ZZZIZZZ)V

    .line 1208
    .line 1209
    .line 1210
    :cond_47
    and-long v4, v47, v38

    .line 1211
    .line 1212
    cmp-long v0, v4, v26

    .line 1213
    .line 1214
    if-eqz v0, :cond_48

    .line 1215
    .line 1216
    iget-object v0, v1, Lq8/gd;->w0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 1217
    .line 1218
    move/from16 v4, v56

    .line 1219
    .line 1220
    invoke-virtual {v0, v4}, Landroid/view/View;->setVisibility(I)V

    .line 1221
    .line 1222
    .line 1223
    :cond_48
    const-wide/32 v4, 0x80400

    .line 1224
    .line 1225
    .line 1226
    and-long v4, v47, v4

    .line 1227
    .line 1228
    cmp-long v0, v4, v26

    .line 1229
    .line 1230
    if-eqz v0, :cond_49

    .line 1231
    .line 1232
    iget-object v0, v1, Lq8/fd;->h0:Landroid/widget/FrameLayout;

    .line 1233
    .line 1234
    invoke-static {v0, v3}, Lq8/G0;->z(Landroid/view/View;F)V

    .line 1235
    .line 1236
    .line 1237
    iget-object v0, v1, Lq8/fd;->h0:Landroid/widget/FrameLayout;

    .line 1238
    .line 1239
    invoke-static {v0, v3}, Lq8/G0;->y(Landroid/view/View;F)V

    .line 1240
    .line 1241
    .line 1242
    :cond_49
    const-wide/32 v2, 0x88001

    .line 1243
    .line 1244
    .line 1245
    and-long v2, v47, v2

    .line 1246
    .line 1247
    cmp-long v0, v2, v26

    .line 1248
    .line 1249
    if-eqz v0, :cond_4a

    .line 1250
    .line 1251
    iget-object v0, v1, Lq8/fd;->i0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 1252
    .line 1253
    move-object/from16 v2, v58

    .line 1254
    .line 1255
    invoke-static {v0, v2}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 1256
    .line 1257
    .line 1258
    goto :goto_3b

    .line 1259
    :cond_4a
    move-object/from16 v2, v58

    .line 1260
    .line 1261
    :goto_3b
    and-long v3, v47, v32

    .line 1262
    .line 1263
    cmp-long v0, v3, v26

    .line 1264
    .line 1265
    if-eqz v0, :cond_4b

    .line 1266
    .line 1267
    iget-object v0, v1, Lq8/fd;->i0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 1268
    .line 1269
    move/from16 v4, v57

    .line 1270
    .line 1271
    invoke-static {v0, v4, v2}, Lq8/T1;->b(Lcom/apple/android/music/common/views/CustomTextView;ZLjava/lang/CharSequence;)V

    .line 1272
    .line 1273
    .line 1274
    :cond_4b
    return-void

    .line 1275
    :catchall_0
    move-exception v0

    .line 1276
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 1277
    throw v0
.end method

.method public final o0(Z)V
    .locals 4

    .line 1
    iput-boolean p1, p0, Lq8/fd;->o0:Z

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/gd;->F0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x80

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/gd;->F0:J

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

.method public final p0(I)V
    .locals 0

    .line 1
    iput p1, p0, Lq8/fd;->r0:I

    .line 2
    .line 3
    return-void
.end method

.method public final q0(Lq8/w0;)V
    .locals 4

    .line 1
    iput-object p1, p0, Lq8/fd;->p0:Lq8/w0;

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/gd;->F0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x4

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/gd;->F0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    const/16 p1, 0x2d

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

.method public final r0(Lcom/apple/android/music/model/CollectionItemView;)V
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, v0, p1}, Landroidx/databinding/ViewDataBinding;->n0(ILandroidx/databinding/h;)V

    .line 3
    .line 4
    .line 5
    iput-object p1, p0, Lq8/fd;->j0:Lcom/apple/android/music/model/CollectionItemView;

    .line 6
    .line 7
    monitor-enter p0

    .line 8
    :try_start_0
    iget-wide v0, p0, Lq8/gd;->F0:J

    .line 9
    .line 10
    const-wide/16 v2, 0x1

    .line 11
    .line 12
    or-long/2addr v0, v2

    .line 13
    iput-wide v0, p0, Lq8/gd;->F0:J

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

.method public final s0(Lcom/apple/android/music/common/R0;)V
    .locals 4

    .line 1
    iput-object p1, p0, Lq8/fd;->k0:Lcom/apple/android/music/common/R0;

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/gd;->F0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x800

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/gd;->F0:J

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

.method public final setPosition(I)V
    .locals 4

    .line 1
    iput p1, p0, Lq8/fd;->l0:I

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/gd;->F0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x100

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/gd;->F0:J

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

.method public final t0(F)V
    .locals 4

    .line 1
    iput p1, p0, Lq8/fd;->q0:F

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/gd;->F0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x400

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/gd;->F0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    const/16 p1, 0xc4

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
    iput-boolean p1, p0, Lq8/fd;->u0:Z

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/gd;->F0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x8

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/gd;->F0:J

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

.method public final v()Z
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-wide v0, p0, Lq8/gd;->F0:J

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

.method public final v0(Z)V
    .locals 4

    .line 1
    iput-boolean p1, p0, Lq8/fd;->n0:Z

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/gd;->F0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x20

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/gd;->F0:J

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

.method public final w0(Z)V
    .locals 4

    .line 1
    iput-boolean p1, p0, Lq8/fd;->m0:Z

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/gd;->F0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x200

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/gd;->F0:J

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
    iput-wide v0, p0, Lq8/gd;->F0:J

    .line 6
    .line 7
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 8
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 9
    .line 10
    .line 11
    return-void

    .line 12
    :catchall_0
    move-exception v0

    .line 13
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 14
    throw v0
.end method

.method public final x0(Z)V
    .locals 4

    .line 1
    iput-boolean p1, p0, Lq8/fd;->s0:Z

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/gd;->F0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x40

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/gd;->F0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    const/16 p1, 0xfe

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
