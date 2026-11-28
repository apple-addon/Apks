.class public final Lq8/Y9;
.super Lq8/V9;
.source "MusicApp"

# interfaces
.implements LU8/c$a;
.implements LU8/b$a;


# static fields
.field public static final E0:Landroid/util/SparseIntArray;


# instance fields
.field public final A0:LU8/b;

.field public final B0:LU8/b;

.field public final C0:LU8/b;

.field public D0:J

.field public final v0:LU8/c;

.field public final w0:LU8/b;

.field public final x0:LU8/b;

.field public final y0:LU8/b;

.field public final z0:LU8/b;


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
    sput-object v0, Lq8/Y9;->E0:Landroid/util/SparseIntArray;

    .line 7
    .line 8
    const v1, 0x7f0a01b2

    .line 9
    .line 10
    .line 11
    const/16 v2, 0xc

    .line 12
    .line 13
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 14
    .line 15
    .line 16
    const v1, 0x7f0a0b4b

    .line 17
    .line 18
    .line 19
    const/16 v2, 0xd

    .line 20
    .line 21
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 22
    .line 23
    .line 24
    const v1, 0x7f0a0797

    .line 25
    .line 26
    .line 27
    const/16 v2, 0xe

    .line 28
    .line 29
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 30
    .line 31
    .line 32
    return-void
.end method

.method public constructor <init>(Landroidx/databinding/f;Landroid/view/View;)V
    .locals 25

    .line 1
    move-object/from16 v2, p2

    .line 2
    .line 3
    sget-object v0, Lq8/Y9;->E0:Landroid/util/SparseIntArray;

    .line 4
    .line 5
    const/16 v1, 0xf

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
    const/4 v1, 0x6

    .line 15
    aget-object v5, v0, v1

    .line 16
    .line 17
    check-cast v5, Landroid/widget/ImageView;

    .line 18
    .line 19
    const/4 v6, 0x2

    .line 20
    aget-object v7, v0, v6

    .line 21
    .line 22
    check-cast v7, Landroid/widget/ImageView;

    .line 23
    .line 24
    const/16 v8, 0xc

    .line 25
    .line 26
    aget-object v8, v0, v8

    .line 27
    .line 28
    check-cast v8, Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 29
    .line 30
    const/16 v8, 0xa

    .line 31
    .line 32
    aget-object v8, v0, v8

    .line 33
    .line 34
    check-cast v8, Lcom/apple/android/music/common/views/CustomTextView;

    .line 35
    .line 36
    const/4 v9, 0x3

    .line 37
    aget-object v10, v0, v9

    .line 38
    .line 39
    check-cast v10, Landroid/widget/ImageView;

    .line 40
    .line 41
    const/4 v11, 0x1

    .line 42
    aget-object v12, v0, v11

    .line 43
    .line 44
    check-cast v12, Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 45
    .line 46
    const/4 v13, 0x5

    .line 47
    aget-object v14, v0, v13

    .line 48
    .line 49
    check-cast v14, Landroid/view/View;

    .line 50
    .line 51
    const/4 v15, 0x4

    .line 52
    aget-object v16, v0, v15

    .line 53
    .line 54
    check-cast v16, Landroid/view/View;

    .line 55
    .line 56
    const/16 v17, 0x9

    .line 57
    .line 58
    aget-object v17, v0, v17

    .line 59
    .line 60
    check-cast v17, Lcom/apple/android/music/common/views/CustomTextView;

    .line 61
    .line 62
    const/16 v18, 0x0

    .line 63
    .line 64
    aget-object v18, v0, v18

    .line 65
    .line 66
    check-cast v18, Landroid/widget/FrameLayout;

    .line 67
    .line 68
    move-object/from16 v19, v5

    .line 69
    .line 70
    const/16 v5, 0x8

    .line 71
    .line 72
    aget-object v20, v0, v5

    .line 73
    .line 74
    check-cast v20, Lcom/apple/android/music/common/views/CustomTextView;

    .line 75
    .line 76
    const/16 v21, 0xe

    .line 77
    .line 78
    aget-object v21, v0, v21

    .line 79
    .line 80
    check-cast v21, Lcom/apple/android/music/common/views/MaxFontScaleLinearLayout;

    .line 81
    .line 82
    const/16 v21, 0xb

    .line 83
    .line 84
    aget-object v21, v0, v21

    .line 85
    .line 86
    check-cast v21, Landroid/widget/ImageView;

    .line 87
    .line 88
    const/4 v5, 0x7

    .line 89
    aget-object v22, v0, v5

    .line 90
    .line 91
    check-cast v22, Lcom/apple/android/music/player/NowPlayingContentView;

    .line 92
    .line 93
    const/16 v23, 0xd

    .line 94
    .line 95
    aget-object v0, v0, v23

    .line 96
    .line 97
    check-cast v0, Landroidx/cardview/widget/CardView;

    .line 98
    .line 99
    move/from16 v23, v5

    .line 100
    .line 101
    const/4 v5, 0x0

    .line 102
    move/from16 v24, v15

    .line 103
    .line 104
    const/4 v15, 0x0

    .line 105
    move-object v1, v4

    .line 106
    move-object v4, v7

    .line 107
    move-object v6, v8

    .line 108
    move-object v7, v10

    .line 109
    move-object v8, v12

    .line 110
    move-object v9, v14

    .line 111
    move-object/from16 v10, v16

    .line 112
    .line 113
    move-object/from16 v11, v17

    .line 114
    .line 115
    move-object/from16 v12, v18

    .line 116
    .line 117
    move-object/from16 v3, v19

    .line 118
    .line 119
    move-object/from16 v13, v20

    .line 120
    .line 121
    move-object/from16 v14, v21

    .line 122
    .line 123
    move-object/from16 v16, v22

    .line 124
    .line 125
    move-object/from16 v17, v0

    .line 126
    .line 127
    move-object/from16 v0, p0

    .line 128
    .line 129
    invoke-direct/range {v0 .. v17}, Lq8/V9;-><init>(Landroidx/databinding/f;Landroid/view/View;Landroid/widget/ImageView;Landroid/widget/ImageView;Landroid/widget/ImageView;Lcom/apple/android/music/common/views/CustomTextView;Landroid/widget/ImageView;Landroidx/constraintlayout/widget/ConstraintLayout;Landroid/view/View;Landroid/view/View;Lcom/apple/android/music/common/views/CustomTextView;Landroid/widget/FrameLayout;Lcom/apple/android/music/common/views/CustomTextView;Landroid/widget/ImageView;Landroid/widget/ImageView;Lcom/apple/android/music/player/NowPlayingContentView;Landroidx/cardview/widget/CardView;)V

    .line 130
    .line 131
    .line 132
    const-wide/16 v3, -0x1

    .line 133
    .line 134
    iput-wide v3, v0, Lq8/Y9;->D0:J

    .line 135
    .line 136
    const-class v1, Lq8/kb;

    .line 137
    .line 138
    invoke-virtual {v0, v1}, Landroidx/databinding/ViewDataBinding;->k(Ljava/lang/Class;)V

    .line 139
    .line 140
    .line 141
    iget-object v1, v0, Lq8/V9;->X:Landroid/widget/ImageView;

    .line 142
    .line 143
    const/4 v3, 0x0

    .line 144
    invoke-virtual {v1, v3}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 145
    .line 146
    .line 147
    iget-object v1, v0, Lq8/V9;->Y:Landroid/widget/ImageView;

    .line 148
    .line 149
    invoke-virtual {v1, v3}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 150
    .line 151
    .line 152
    iget-object v1, v0, Lq8/V9;->a0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 153
    .line 154
    invoke-virtual {v1, v3}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 155
    .line 156
    .line 157
    iget-object v1, v0, Lq8/V9;->b0:Landroid/widget/ImageView;

    .line 158
    .line 159
    invoke-virtual {v1, v3}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 160
    .line 161
    .line 162
    iget-object v1, v0, Lq8/V9;->c0:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 163
    .line 164
    invoke-virtual {v1, v3}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 165
    .line 166
    .line 167
    iget-object v1, v0, Lq8/V9;->d0:Landroid/view/View;

    .line 168
    .line 169
    invoke-virtual {v1, v3}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 170
    .line 171
    .line 172
    iget-object v1, v0, Lq8/V9;->e0:Landroid/view/View;

    .line 173
    .line 174
    invoke-virtual {v1, v3}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 175
    .line 176
    .line 177
    iget-object v1, v0, Lq8/V9;->f0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 178
    .line 179
    invoke-virtual {v1, v3}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 180
    .line 181
    .line 182
    iget-object v1, v0, Lq8/V9;->g0:Landroid/widget/FrameLayout;

    .line 183
    .line 184
    invoke-virtual {v1, v3}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 185
    .line 186
    .line 187
    iget-object v1, v0, Lq8/V9;->h0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 188
    .line 189
    invoke-virtual {v1, v3}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 190
    .line 191
    .line 192
    iget-object v1, v0, Lq8/V9;->i0:Landroid/widget/ImageView;

    .line 193
    .line 194
    invoke-virtual {v1, v3}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 195
    .line 196
    .line 197
    iget-object v1, v0, Lq8/V9;->k0:Lcom/apple/android/music/player/NowPlayingContentView;

    .line 198
    .line 199
    invoke-virtual {v1, v3}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 200
    .line 201
    .line 202
    const v1, 0x7f0a02dc

    .line 203
    .line 204
    .line 205
    invoke-virtual {v2, v1, v0}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 206
    .line 207
    .line 208
    new-instance v1, LU8/c;

    .line 209
    .line 210
    const/4 v2, 0x2

    .line 211
    invoke-direct {v1, v0, v2}, LU8/c;-><init>(LU8/c$a;I)V

    .line 212
    .line 213
    .line 214
    iput-object v1, v0, Lq8/Y9;->v0:LU8/c;

    .line 215
    .line 216
    new-instance v1, LU8/b;

    .line 217
    .line 218
    const/4 v2, 0x6

    .line 219
    invoke-direct {v1, v0, v2}, LU8/b;-><init>(LU8/b$a;I)V

    .line 220
    .line 221
    .line 222
    iput-object v1, v0, Lq8/Y9;->w0:LU8/b;

    .line 223
    .line 224
    new-instance v1, LU8/b;

    .line 225
    .line 226
    const/4 v2, 0x3

    .line 227
    invoke-direct {v1, v0, v2}, LU8/b;-><init>(LU8/b$a;I)V

    .line 228
    .line 229
    .line 230
    iput-object v1, v0, Lq8/Y9;->x0:LU8/b;

    .line 231
    .line 232
    new-instance v1, LU8/b;

    .line 233
    .line 234
    const/4 v2, 0x7

    .line 235
    invoke-direct {v1, v0, v2}, LU8/b;-><init>(LU8/b$a;I)V

    .line 236
    .line 237
    .line 238
    iput-object v1, v0, Lq8/Y9;->y0:LU8/b;

    .line 239
    .line 240
    new-instance v1, LU8/b;

    .line 241
    .line 242
    const/4 v2, 0x4

    .line 243
    invoke-direct {v1, v0, v2}, LU8/b;-><init>(LU8/b$a;I)V

    .line 244
    .line 245
    .line 246
    iput-object v1, v0, Lq8/Y9;->z0:LU8/b;

    .line 247
    .line 248
    new-instance v1, LU8/b;

    .line 249
    .line 250
    const/16 v2, 0x8

    .line 251
    .line 252
    invoke-direct {v1, v0, v2}, LU8/b;-><init>(LU8/b$a;I)V

    .line 253
    .line 254
    .line 255
    iput-object v1, v0, Lq8/Y9;->A0:LU8/b;

    .line 256
    .line 257
    new-instance v1, LU8/b;

    .line 258
    .line 259
    const/4 v2, 0x5

    .line 260
    invoke-direct {v1, v0, v2}, LU8/b;-><init>(LU8/b$a;I)V

    .line 261
    .line 262
    .line 263
    iput-object v1, v0, Lq8/Y9;->B0:LU8/b;

    .line 264
    .line 265
    new-instance v1, LU8/b;

    .line 266
    .line 267
    const/4 v2, 0x1

    .line 268
    invoke-direct {v1, v0, v2}, LU8/b;-><init>(LU8/b$a;I)V

    .line 269
    .line 270
    .line 271
    iput-object v1, v0, Lq8/Y9;->C0:LU8/b;

    .line 272
    .line 273
    invoke-virtual {v0}, Lq8/Y9;->x()V

    .line 274
    .line 275
    .line 276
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
    iget-wide p1, p0, Lq8/Y9;->D0:J

    .line 17
    .line 18
    const-wide/16 v1, 0x4

    .line 19
    .line 20
    or-long/2addr p1, v1

    .line 21
    iput-wide p1, p0, Lq8/Y9;->D0:J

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
    iget-wide p1, p0, Lq8/Y9;->D0:J

    .line 34
    .line 35
    const-wide/16 v1, 0x2

    .line 36
    .line 37
    or-long/2addr p1, v1

    .line 38
    iput-wide p1, p0, Lq8/Y9;->D0:J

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
    iget-wide p1, p0, Lq8/Y9;->D0:J

    .line 51
    .line 52
    const-wide/16 v1, 0x800

    .line 53
    .line 54
    or-long/2addr p1, v1

    .line 55
    iput-wide p1, p0, Lq8/Y9;->D0:J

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
    iget-wide p1, p0, Lq8/Y9;->D0:J

    .line 68
    .line 69
    const-wide/16 v1, 0x1000

    .line 70
    .line 71
    or-long/2addr p1, v1

    .line 72
    iput-wide p1, p0, Lq8/Y9;->D0:J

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
    iget-wide p1, p0, Lq8/Y9;->D0:J

    .line 85
    .line 86
    const-wide/16 v1, 0x2000

    .line 87
    .line 88
    or-long/2addr p1, v1

    .line 89
    iput-wide p1, p0, Lq8/Y9;->D0:J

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
    iget-wide p1, p0, Lq8/Y9;->D0:J

    .line 102
    .line 103
    const-wide/16 v1, 0x1

    .line 104
    .line 105
    or-long/2addr p1, v1

    .line 106
    iput-wide p1, p0, Lq8/Y9;->D0:J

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
    iget-wide p1, p0, Lq8/Y9;->D0:J

    .line 119
    .line 120
    const-wide/16 v1, 0x200

    .line 121
    .line 122
    or-long/2addr p1, v1

    .line 123
    iput-wide p1, p0, Lq8/Y9;->D0:J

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
    iget-wide p1, p0, Lq8/Y9;->D0:J

    .line 136
    .line 137
    const-wide/16 v1, 0x400

    .line 138
    .line 139
    or-long/2addr p1, v1

    .line 140
    iput-wide p1, p0, Lq8/Y9;->D0:J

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
    .locals 1

    .line 1
    packed-switch p2, :pswitch_data_0

    .line 2
    .line 3
    .line 4
    :pswitch_0
    goto :goto_0

    .line 5
    :pswitch_1
    iget-object p1, p0, Lq8/V9;->m0:Lcom/apple/android/music/player/e1;

    .line 6
    .line 7
    iget-object p2, p0, Lq8/V9;->o0:Lcom/apple/android/music/model/CollectionItemView;

    .line 8
    .line 9
    iget-object v0, p0, Lq8/V9;->n0:Lcom/apple/android/music/model/PlaybackItem;

    .line 10
    .line 11
    if-eqz p1, :cond_0

    .line 12
    .line 13
    iget-object p0, p0, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 14
    .line 15
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    invoke-virtual {p1, p0, v0, p2}, Lcom/apple/android/music/player/e1;->B0(Landroid/content/Context;Lcom/apple/android/music/model/CollectionItemView;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 20
    .line 21
    .line 22
    return-void

    .line 23
    :pswitch_2
    iget-object p0, p0, Lq8/V9;->m0:Lcom/apple/android/music/player/e1;

    .line 24
    .line 25
    if-eqz p0, :cond_0

    .line 26
    .line 27
    invoke-virtual {p0, p1}, Lcom/apple/android/music/player/e1;->h(Landroid/view/View;)V

    .line 28
    .line 29
    .line 30
    return-void

    .line 31
    :pswitch_3
    iget-object p1, p0, Lq8/V9;->m0:Lcom/apple/android/music/player/e1;

    .line 32
    .line 33
    iget-object p0, p0, Lq8/V9;->n0:Lcom/apple/android/music/model/PlaybackItem;

    .line 34
    .line 35
    if-eqz p1, :cond_0

    .line 36
    .line 37
    invoke-virtual {p1, p0}, Lcom/apple/android/music/player/e1;->C0(Lcom/apple/android/music/model/CollectionItemView;)V

    .line 38
    .line 39
    .line 40
    return-void

    .line 41
    :pswitch_4
    iget-object p1, p0, Lq8/V9;->m0:Lcom/apple/android/music/player/e1;

    .line 42
    .line 43
    iget-object p0, p0, Lq8/V9;->n0:Lcom/apple/android/music/model/PlaybackItem;

    .line 44
    .line 45
    if-eqz p1, :cond_0

    .line 46
    .line 47
    invoke-virtual {p1, p0}, Lcom/apple/android/music/player/e1;->D0(Lcom/apple/android/music/model/CollectionItemView;)V

    .line 48
    .line 49
    .line 50
    return-void

    .line 51
    :pswitch_5
    iget-object p1, p0, Lq8/V9;->m0:Lcom/apple/android/music/player/e1;

    .line 52
    .line 53
    iget-object p0, p0, Lq8/V9;->n0:Lcom/apple/android/music/model/PlaybackItem;

    .line 54
    .line 55
    if-eqz p1, :cond_0

    .line 56
    .line 57
    invoke-virtual {p1, p0}, Lcom/apple/android/music/player/e1;->E0(Lcom/apple/android/music/model/CollectionItemView;)V

    .line 58
    .line 59
    .line 60
    return-void

    .line 61
    :pswitch_6
    iget-object p0, p0, Lq8/V9;->m0:Lcom/apple/android/music/player/e1;

    .line 62
    .line 63
    if-eqz p0, :cond_0

    .line 64
    .line 65
    invoke-virtual {p0, p1}, Lcom/apple/android/music/player/e1;->h(Landroid/view/View;)V

    .line 66
    .line 67
    .line 68
    return-void

    .line 69
    :pswitch_7
    iget-object p0, p0, Lq8/V9;->m0:Lcom/apple/android/music/player/e1;

    .line 70
    .line 71
    if-eqz p0, :cond_0

    .line 72
    .line 73
    invoke-virtual {p0}, Lcom/apple/android/music/player/e1;->z0()V

    .line 74
    .line 75
    .line 76
    :cond_0
    :goto_0
    return-void

    .line 77
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_7
        :pswitch_0
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
    .end packed-switch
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
    invoke-virtual {p0, p2}, Lq8/Y9;->u0(Lcom/apple/android/music/player/Y0;)V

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
    invoke-virtual {p0, p2}, Lq8/Y9;->w0(Landroid/content/res/ColorStateList;)V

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
    invoke-virtual {p0, p2}, Lq8/Y9;->p0(Lcom/apple/android/music/model/PlaybackItem;)V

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
    invoke-virtual {p0, p2}, Lq8/Y9;->v0(Ljava/lang/Integer;)V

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
    invoke-virtual {p0, p2}, Lq8/Y9;->s0(Ljava/lang/String;)V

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
    invoke-virtual {p0, p2}, Lq8/Y9;->o0(Lcom/apple/android/music/model/CollectionItemView;)V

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
    invoke-virtual {p0, p2}, Lq8/Y9;->t0(Ljava/lang/String;)V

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
    invoke-virtual {p0, p2}, Lq8/Y9;->q0(Lcom/apple/android/music/player/e1;)V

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
    invoke-virtual {p0, p2}, Lq8/Y9;->r0(Ljava/lang/Integer;)V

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
    .locals 67

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v2, v1, Lq8/Y9;->D0:J

    .line 5
    .line 6
    const-wide/16 v4, 0x0

    .line 7
    .line 8
    iput-wide v4, v1, Lq8/Y9;->D0:J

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
    const-wide v23, 0x14100510000L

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
    const-wide v23, 0xa080288000L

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
    const-wide/32 v23, 0x2000000

    .line 102
    .line 103
    .line 104
    const-wide/16 v25, 0x4802

    .line 105
    .line 106
    const-wide/16 v27, 0x7002

    .line 107
    .line 108
    const-wide v29, 0x1000000000L

    .line 109
    .line 110
    .line 111
    .line 112
    .line 113
    const-wide/16 v31, 0x4022

    .line 114
    .line 115
    const-wide/16 v33, 0x4002

    .line 116
    .line 117
    const/16 v35, 0x0

    .line 118
    .line 119
    if-eqz v5, :cond_13

    .line 120
    .line 121
    and-long v36, v2, v31

    .line 122
    .line 123
    cmp-long v5, v36, v17

    .line 124
    .line 125
    if-eqz v5, :cond_7

    .line 126
    .line 127
    if-eqz v10, :cond_5

    .line 128
    .line 129
    invoke-interface {v10}, Lcom/apple/android/music/model/PlaybackItem;->getArtistName()Ljava/lang/String;

    .line 130
    .line 131
    .line 132
    move-result-object v36

    .line 133
    goto :goto_4

    .line 134
    :cond_5
    move-object/from16 v36, v35

    .line 135
    .line 136
    :goto_4
    invoke-static/range {v36 .. v36}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 137
    .line 138
    .line 139
    move-result v37

    .line 140
    xor-int/lit8 v38, v37, 0x1

    .line 141
    .line 142
    if-eqz v5, :cond_8

    .line 143
    .line 144
    if-nez v37, :cond_6

    .line 145
    .line 146
    or-long v2, v2, v29

    .line 147
    .line 148
    goto :goto_5

    .line 149
    :cond_6
    const-wide v39, 0x800000000L

    .line 150
    .line 151
    .line 152
    .line 153
    .line 154
    or-long v2, v2, v39

    .line 155
    .line 156
    goto :goto_5

    .line 157
    :cond_7
    move/from16 v38, v16

    .line 158
    .line 159
    move-object/from16 v36, v35

    .line 160
    .line 161
    :cond_8
    :goto_5
    and-long v39, v2, v27

    .line 162
    .line 163
    cmp-long v5, v39, v17

    .line 164
    .line 165
    if-eqz v5, :cond_9

    .line 166
    .line 167
    if-eqz v10, :cond_9

    .line 168
    .line 169
    invoke-interface {v10}, Lcom/apple/android/music/model/CollectionItemView;->isExplicit()Z

    .line 170
    .line 171
    .line 172
    move-result v5

    .line 173
    invoke-interface {v10}, Lcom/apple/android/music/model/CollectionItemView;->getTitle()Ljava/lang/String;

    .line 174
    .line 175
    .line 176
    move-result-object v37

    .line 177
    goto :goto_6

    .line 178
    :cond_9
    move/from16 v5, v16

    .line 179
    .line 180
    move-object/from16 v37, v35

    .line 181
    .line 182
    :goto_6
    and-long v39, v2, v25

    .line 183
    .line 184
    cmp-long v39, v39, v17

    .line 185
    .line 186
    if-eqz v39, :cond_a

    .line 187
    .line 188
    if-eqz v10, :cond_a

    .line 189
    .line 190
    invoke-interface {v10}, Lcom/apple/android/music/model/CollectionItemView;->getImageUrl()Ljava/lang/String;

    .line 191
    .line 192
    .line 193
    move-result-object v39

    .line 194
    goto :goto_7

    .line 195
    :cond_a
    move-object/from16 v39, v35

    .line 196
    .line 197
    :goto_7
    and-long v40, v2, v33

    .line 198
    .line 199
    cmp-long v40, v40, v17

    .line 200
    .line 201
    if-eqz v40, :cond_12

    .line 202
    .line 203
    if-eqz v10, :cond_b

    .line 204
    .line 205
    invoke-interface {v10}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    .line 206
    .line 207
    .line 208
    move-result-object v41

    .line 209
    invoke-interface {v10}, Lcom/apple/android/music/model/CollectionItemView;->getArtworkBGColor()Ljava/lang/String;

    .line 210
    .line 211
    .line 212
    move-result-object v42

    .line 213
    goto :goto_8

    .line 214
    :cond_b
    move-object/from16 v41, v35

    .line 215
    .line 216
    move-object/from16 v42, v41

    .line 217
    .line 218
    :goto_8
    if-eqz v41, :cond_c

    .line 219
    .line 220
    move/from16 v41, v21

    .line 221
    .line 222
    :goto_9
    move-wide/from16 v43, v14

    .line 223
    .line 224
    goto :goto_a

    .line 225
    :cond_c
    move/from16 v41, v16

    .line 226
    .line 227
    goto :goto_9

    .line 228
    :goto_a
    invoke-static/range {v42 .. v42}, Lcom/apple/android/music/utils/F;->o(Ljava/lang/String;)I

    .line 229
    .line 230
    .line 231
    move-result v14

    .line 232
    if-eqz v40, :cond_e

    .line 233
    .line 234
    if-eqz v41, :cond_d

    .line 235
    .line 236
    const-wide/32 v45, 0x4000000

    .line 237
    .line 238
    .line 239
    or-long v2, v2, v45

    .line 240
    .line 241
    goto :goto_b

    .line 242
    :cond_d
    or-long v2, v2, v23

    .line 243
    .line 244
    :cond_e
    :goto_b
    const/4 v15, -0x1

    .line 245
    if-eq v14, v15, :cond_f

    .line 246
    .line 247
    move/from16 v14, v21

    .line 248
    .line 249
    goto :goto_c

    .line 250
    :cond_f
    move/from16 v14, v16

    .line 251
    .line 252
    :goto_c
    and-long v45, v2, v33

    .line 253
    .line 254
    cmp-long v15, v45, v17

    .line 255
    .line 256
    if-eqz v15, :cond_10

    .line 257
    .line 258
    if-eqz v14, :cond_11

    .line 259
    .line 260
    const-wide v45, 0x400000000L

    .line 261
    .line 262
    .line 263
    .line 264
    .line 265
    :goto_d
    or-long v2, v2, v45

    .line 266
    .line 267
    :cond_10
    :goto_e
    move-object/from16 v15, v36

    .line 268
    .line 269
    move-wide/from16 v65, v2

    .line 270
    .line 271
    move-object/from16 v2, v37

    .line 272
    .line 273
    move-wide/from16 v36, v65

    .line 274
    .line 275
    goto :goto_f

    .line 276
    :cond_11
    const-wide v45, 0x200000000L

    .line 277
    .line 278
    .line 279
    .line 280
    .line 281
    goto :goto_d

    .line 282
    :cond_12
    move-wide/from16 v43, v14

    .line 283
    .line 284
    move/from16 v14, v16

    .line 285
    .line 286
    move/from16 v41, v14

    .line 287
    .line 288
    move-object/from16 v42, v35

    .line 289
    .line 290
    goto :goto_e

    .line 291
    :cond_13
    move-wide/from16 v43, v14

    .line 292
    .line 293
    move-wide/from16 v36, v2

    .line 294
    .line 295
    move/from16 v5, v16

    .line 296
    .line 297
    move v14, v5

    .line 298
    move/from16 v38, v14

    .line 299
    .line 300
    move/from16 v41, v38

    .line 301
    .line 302
    move-object/from16 v2, v35

    .line 303
    .line 304
    move-object v15, v2

    .line 305
    move-object/from16 v39, v15

    .line 306
    .line 307
    move-object/from16 v42, v39

    .line 308
    .line 309
    :goto_f
    const-wide/16 v45, 0x4010

    .line 310
    .line 311
    and-long v47, v36, v45

    .line 312
    .line 313
    cmp-long v3, v47, v17

    .line 314
    .line 315
    if-eqz v3, :cond_16

    .line 316
    .line 317
    if-nez v7, :cond_14

    .line 318
    .line 319
    move/from16 v40, v21

    .line 320
    .line 321
    goto :goto_10

    .line 322
    :cond_14
    move/from16 v40, v16

    .line 323
    .line 324
    :goto_10
    if-eqz v3, :cond_17

    .line 325
    .line 326
    if-eqz v40, :cond_15

    .line 327
    .line 328
    const-wide/32 v47, 0x40000000

    .line 329
    .line 330
    .line 331
    :goto_11
    or-long v36, v36, v47

    .line 332
    .line 333
    goto :goto_12

    .line 334
    :cond_15
    const-wide/32 v47, 0x20000000

    .line 335
    .line 336
    .line 337
    goto :goto_11

    .line 338
    :cond_16
    move/from16 v40, v16

    .line 339
    .line 340
    :cond_17
    :goto_12
    const-wide/16 v47, 0x4020

    .line 341
    .line 342
    and-long v49, v36, v47

    .line 343
    .line 344
    cmp-long v3, v49, v17

    .line 345
    .line 346
    const/16 v49, 0x8

    .line 347
    .line 348
    const-wide/32 v50, 0x800000

    .line 349
    .line 350
    .line 351
    const-wide/32 v52, 0x1000000

    .line 352
    .line 353
    .line 354
    if-eqz v3, :cond_1b

    .line 355
    .line 356
    invoke-static {v8}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 357
    .line 358
    .line 359
    move-result v54

    .line 360
    if-eqz v3, :cond_19

    .line 361
    .line 362
    if-eqz v54, :cond_18

    .line 363
    .line 364
    or-long v36, v36, v52

    .line 365
    .line 366
    goto :goto_13

    .line 367
    :cond_18
    or-long v36, v36, v50

    .line 368
    .line 369
    :cond_19
    :goto_13
    if-eqz v54, :cond_1a

    .line 370
    .line 371
    move/from16 v3, v49

    .line 372
    .line 373
    goto :goto_14

    .line 374
    :cond_1a
    move/from16 v3, v16

    .line 375
    .line 376
    goto :goto_14

    .line 377
    :cond_1b
    move/from16 v3, v16

    .line 378
    .line 379
    move/from16 v54, v3

    .line 380
    .line 381
    :goto_14
    const-wide/16 v55, 0x4100

    .line 382
    .line 383
    and-long v57, v36, v55

    .line 384
    .line 385
    cmp-long v57, v57, v17

    .line 386
    .line 387
    if-eqz v57, :cond_1e

    .line 388
    .line 389
    if-nez v12, :cond_1c

    .line 390
    .line 391
    move/from16 v58, v21

    .line 392
    .line 393
    goto :goto_15

    .line 394
    :cond_1c
    move/from16 v58, v16

    .line 395
    .line 396
    :goto_15
    if-eqz v57, :cond_1f

    .line 397
    .line 398
    if-eqz v58, :cond_1d

    .line 399
    .line 400
    const-wide/32 v59, 0x40000

    .line 401
    .line 402
    .line 403
    :goto_16
    or-long v36, v36, v59

    .line 404
    .line 405
    goto :goto_17

    .line 406
    :cond_1d
    const-wide/32 v59, 0x20000

    .line 407
    .line 408
    .line 409
    goto :goto_16

    .line 410
    :cond_1e
    move/from16 v58, v16

    .line 411
    .line 412
    :cond_1f
    :goto_17
    and-long v59, v36, v19

    .line 413
    .line 414
    cmp-long v57, v59, v17

    .line 415
    .line 416
    if-eqz v57, :cond_26

    .line 417
    .line 418
    move-object/from16 v57, v6

    .line 419
    .line 420
    if-eqz v22, :cond_20

    .line 421
    .line 422
    iget-object v6, v1, Lq8/V9;->i0:Landroid/widget/ImageView;

    .line 423
    .line 424
    invoke-virtual {v6}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 425
    .line 426
    .line 427
    move-result-object v6

    .line 428
    move-object/from16 v60, v7

    .line 429
    .line 430
    const v7, 0x7f0603c2

    .line 431
    .line 432
    .line 433
    invoke-static {v6, v7}, Ll2/a;->b(Landroid/content/Context;I)Landroid/content/res/ColorStateList;

    .line 434
    .line 435
    .line 436
    move-result-object v6

    .line 437
    goto :goto_18

    .line 438
    :cond_20
    move-object/from16 v60, v7

    .line 439
    .line 440
    const v7, 0x7f0603c2

    .line 441
    .line 442
    .line 443
    move-object/from16 v6, v57

    .line 444
    .line 445
    :goto_18
    if-eqz v22, :cond_21

    .line 446
    .line 447
    iget-object v7, v1, Lq8/V9;->b0:Landroid/widget/ImageView;

    .line 448
    .line 449
    invoke-virtual {v7}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 450
    .line 451
    .line 452
    move-result-object v7

    .line 453
    move-object/from16 v61, v6

    .line 454
    .line 455
    const v6, 0x7f0603c2

    .line 456
    .line 457
    .line 458
    invoke-static {v7, v6}, Ll2/a;->b(Landroid/content/Context;I)Landroid/content/res/ColorStateList;

    .line 459
    .line 460
    .line 461
    move-result-object v7

    .line 462
    goto :goto_19

    .line 463
    :cond_21
    move-object/from16 v61, v6

    .line 464
    .line 465
    move v6, v7

    .line 466
    move-object/from16 v7, v57

    .line 467
    .line 468
    :goto_19
    if-eqz v22, :cond_22

    .line 469
    .line 470
    iget-object v6, v1, Lq8/V9;->X:Landroid/widget/ImageView;

    .line 471
    .line 472
    invoke-virtual {v6}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 473
    .line 474
    .line 475
    move-result-object v6

    .line 476
    move-object/from16 v62, v7

    .line 477
    .line 478
    const v7, 0x7f0603c2

    .line 479
    .line 480
    .line 481
    invoke-static {v6, v7}, Ll2/a;->b(Landroid/content/Context;I)Landroid/content/res/ColorStateList;

    .line 482
    .line 483
    .line 484
    move-result-object v6

    .line 485
    goto :goto_1a

    .line 486
    :cond_22
    move-object/from16 v62, v7

    .line 487
    .line 488
    move v7, v6

    .line 489
    move-object/from16 v6, v57

    .line 490
    .line 491
    :goto_1a
    if-eqz v22, :cond_23

    .line 492
    .line 493
    iget-object v7, v1, Lq8/V9;->Y:Landroid/widget/ImageView;

    .line 494
    .line 495
    invoke-virtual {v7}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 496
    .line 497
    .line 498
    move-result-object v7

    .line 499
    move-object/from16 v63, v6

    .line 500
    .line 501
    const v6, 0x7f0603c2

    .line 502
    .line 503
    .line 504
    invoke-static {v7, v6}, Ll2/a;->b(Landroid/content/Context;I)Landroid/content/res/ColorStateList;

    .line 505
    .line 506
    .line 507
    move-result-object v7

    .line 508
    goto :goto_1b

    .line 509
    :cond_23
    move-object/from16 v63, v6

    .line 510
    .line 511
    move v6, v7

    .line 512
    move-object/from16 v7, v57

    .line 513
    .line 514
    :goto_1b
    if-eqz v22, :cond_24

    .line 515
    .line 516
    iget-object v6, v1, Lq8/V9;->d0:Landroid/view/View;

    .line 517
    .line 518
    invoke-virtual {v6}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 519
    .line 520
    .line 521
    move-result-object v6

    .line 522
    move-object/from16 v64, v7

    .line 523
    .line 524
    const v7, 0x7f0603c2

    .line 525
    .line 526
    .line 527
    invoke-static {v6, v7}, Ll2/a;->b(Landroid/content/Context;I)Landroid/content/res/ColorStateList;

    .line 528
    .line 529
    .line 530
    move-result-object v6

    .line 531
    goto :goto_1c

    .line 532
    :cond_24
    move-object/from16 v64, v7

    .line 533
    .line 534
    move v7, v6

    .line 535
    move-object/from16 v6, v57

    .line 536
    .line 537
    :goto_1c
    if-eqz v22, :cond_25

    .line 538
    .line 539
    iget-object v7, v1, Lq8/V9;->e0:Landroid/view/View;

    .line 540
    .line 541
    invoke-virtual {v7}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 542
    .line 543
    .line 544
    move-result-object v7

    .line 545
    move-object/from16 v22, v6

    .line 546
    .line 547
    const v6, 0x7f0603c2

    .line 548
    .line 549
    .line 550
    invoke-static {v7, v6}, Ll2/a;->b(Landroid/content/Context;I)Landroid/content/res/ColorStateList;

    .line 551
    .line 552
    .line 553
    move-result-object v6

    .line 554
    goto :goto_1d

    .line 555
    :cond_25
    move-object/from16 v22, v6

    .line 556
    .line 557
    move-object/from16 v6, v57

    .line 558
    .line 559
    :goto_1d
    move-object/from16 v57, v12

    .line 560
    .line 561
    move/from16 v59, v14

    .line 562
    .line 563
    move-object/from16 v7, v22

    .line 564
    .line 565
    move-object/from16 v12, v63

    .line 566
    .line 567
    move-object/from16 v14, v64

    .line 568
    .line 569
    move-object/from16 v22, v8

    .line 570
    .line 571
    move-object v8, v6

    .line 572
    move-object/from16 v6, v61

    .line 573
    .line 574
    move/from16 v61, v3

    .line 575
    .line 576
    move-object/from16 v3, v62

    .line 577
    .line 578
    goto :goto_1e

    .line 579
    :cond_26
    move-object/from16 v60, v7

    .line 580
    .line 581
    move/from16 v61, v3

    .line 582
    .line 583
    move-object/from16 v22, v8

    .line 584
    .line 585
    move-object/from16 v57, v12

    .line 586
    .line 587
    move/from16 v59, v14

    .line 588
    .line 589
    move-object/from16 v3, v35

    .line 590
    .line 591
    move-object v6, v3

    .line 592
    move-object v7, v6

    .line 593
    move-object v8, v7

    .line 594
    move-object v12, v8

    .line 595
    move-object v14, v12

    .line 596
    :goto_1e
    and-long v23, v36, v23

    .line 597
    .line 598
    cmp-long v23, v23, v17

    .line 599
    .line 600
    if-eqz v23, :cond_28

    .line 601
    .line 602
    if-eqz v10, :cond_27

    .line 603
    .line 604
    invoke-interface {v10}, Lcom/apple/android/music/model/PlaybackItem;->getPersistentId()J

    .line 605
    .line 606
    .line 607
    move-result-wide v23

    .line 608
    goto :goto_1f

    .line 609
    :cond_27
    move-wide/from16 v23, v17

    .line 610
    .line 611
    :goto_1f
    cmp-long v23, v23, v17

    .line 612
    .line 613
    if-eqz v23, :cond_28

    .line 614
    .line 615
    move/from16 v23, v21

    .line 616
    .line 617
    goto :goto_20

    .line 618
    :cond_28
    move/from16 v23, v16

    .line 619
    .line 620
    :goto_20
    and-long v62, v36, v55

    .line 621
    .line 622
    cmp-long v24, v62, v17

    .line 623
    .line 624
    if-eqz v24, :cond_2a

    .line 625
    .line 626
    if-eqz v58, :cond_29

    .line 627
    .line 628
    move-object/from16 v24, v11

    .line 629
    .line 630
    iget-object v11, v1, Lq8/V9;->f0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 631
    .line 632
    move/from16 v58, v5

    .line 633
    .line 634
    const v5, 0x7f06010f

    .line 635
    .line 636
    .line 637
    invoke-static {v11, v5}, Landroidx/databinding/ViewDataBinding;->p(Landroid/view/View;I)I

    .line 638
    .line 639
    .line 640
    move-result v5

    .line 641
    goto :goto_21

    .line 642
    :cond_29
    move/from16 v58, v5

    .line 643
    .line 644
    move-object/from16 v24, v11

    .line 645
    .line 646
    invoke-virtual/range {v57 .. v57}, Ljava/lang/Integer;->intValue()I

    .line 647
    .line 648
    .line 649
    move-result v5

    .line 650
    goto :goto_21

    .line 651
    :cond_2a
    move/from16 v58, v5

    .line 652
    .line 653
    move-object/from16 v24, v11

    .line 654
    .line 655
    move/from16 v5, v16

    .line 656
    .line 657
    :goto_21
    and-long v29, v36, v29

    .line 658
    .line 659
    cmp-long v11, v29, v17

    .line 660
    .line 661
    if-eqz v11, :cond_2c

    .line 662
    .line 663
    invoke-static/range {v22 .. v22}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 664
    .line 665
    .line 666
    move-result v54

    .line 667
    and-long v29, v36, v47

    .line 668
    .line 669
    cmp-long v11, v29, v17

    .line 670
    .line 671
    if-eqz v11, :cond_2c

    .line 672
    .line 673
    if-eqz v54, :cond_2b

    .line 674
    .line 675
    or-long v36, v36, v52

    .line 676
    .line 677
    goto :goto_22

    .line 678
    :cond_2b
    or-long v36, v36, v50

    .line 679
    .line 680
    :cond_2c
    :goto_22
    and-long v29, v36, v45

    .line 681
    .line 682
    cmp-long v11, v29, v17

    .line 683
    .line 684
    if-eqz v11, :cond_2e

    .line 685
    .line 686
    if-eqz v40, :cond_2d

    .line 687
    .line 688
    iget-object v11, v1, Lq8/V9;->a0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 689
    .line 690
    move-object/from16 v22, v2

    .line 691
    .line 692
    const v2, 0x7f0603f2

    .line 693
    .line 694
    .line 695
    invoke-static {v11, v2}, Landroidx/databinding/ViewDataBinding;->p(Landroid/view/View;I)I

    .line 696
    .line 697
    .line 698
    move-result v2

    .line 699
    goto :goto_23

    .line 700
    :cond_2d
    move-object/from16 v22, v2

    .line 701
    .line 702
    invoke-virtual/range {v60 .. v60}, Ljava/lang/Integer;->intValue()I

    .line 703
    .line 704
    .line 705
    move-result v2

    .line 706
    goto :goto_23

    .line 707
    :cond_2e
    move-object/from16 v22, v2

    .line 708
    .line 709
    move/from16 v2, v16

    .line 710
    .line 711
    :goto_23
    and-long v29, v36, v33

    .line 712
    .line 713
    cmp-long v11, v29, v17

    .line 714
    .line 715
    if-eqz v11, :cond_30

    .line 716
    .line 717
    if-eqz v59, :cond_2f

    .line 718
    .line 719
    move/from16 v30, v5

    .line 720
    .line 721
    move/from16 v29, v11

    .line 722
    .line 723
    move-object/from16 v35, v42

    .line 724
    .line 725
    goto :goto_25

    .line 726
    :cond_2f
    move/from16 v29, v11

    .line 727
    .line 728
    iget-object v11, v1, Lq8/V9;->k0:Lcom/apple/android/music/player/NowPlayingContentView;

    .line 729
    .line 730
    move/from16 v30, v5

    .line 731
    .line 732
    const v5, 0x7f06002e

    .line 733
    .line 734
    .line 735
    invoke-static {v11, v5}, Landroidx/databinding/ViewDataBinding;->p(Landroid/view/View;I)I

    .line 736
    .line 737
    .line 738
    move-result v5

    .line 739
    move v11, v4

    .line 740
    int-to-long v4, v5

    .line 741
    invoke-static {v4, v5}, Lcom/apple/android/music/utils/F;->j(J)Ljava/lang/String;

    .line 742
    .line 743
    .line 744
    move-result-object v4

    .line 745
    move-object/from16 v35, v4

    .line 746
    .line 747
    :goto_24
    move-object/from16 v4, v35

    .line 748
    .line 749
    goto :goto_26

    .line 750
    :cond_30
    move/from16 v30, v5

    .line 751
    .line 752
    move/from16 v29, v11

    .line 753
    .line 754
    :goto_25
    move v11, v4

    .line 755
    goto :goto_24

    .line 756
    :goto_26
    if-eqz v29, :cond_32

    .line 757
    .line 758
    if-eqz v41, :cond_31

    .line 759
    .line 760
    goto :goto_27

    .line 761
    :cond_31
    move/from16 v21, v23

    .line 762
    .line 763
    :goto_27
    move/from16 v5, v21

    .line 764
    .line 765
    goto :goto_28

    .line 766
    :cond_32
    move/from16 v5, v16

    .line 767
    .line 768
    :goto_28
    and-long v40, v36, v31

    .line 769
    .line 770
    cmp-long v21, v40, v17

    .line 771
    .line 772
    if-eqz v21, :cond_37

    .line 773
    .line 774
    if-eqz v38, :cond_33

    .line 775
    .line 776
    goto :goto_29

    .line 777
    :cond_33
    move/from16 v54, v16

    .line 778
    .line 779
    :goto_29
    if-eqz v21, :cond_35

    .line 780
    .line 781
    if-eqz v54, :cond_34

    .line 782
    .line 783
    const-wide/32 v40, 0x10000000

    .line 784
    .line 785
    .line 786
    :goto_2a
    or-long v36, v36, v40

    .line 787
    .line 788
    goto :goto_2b

    .line 789
    :cond_34
    const-wide/32 v40, 0x8000000

    .line 790
    .line 791
    .line 792
    goto :goto_2a

    .line 793
    :cond_35
    :goto_2b
    if-eqz v54, :cond_36

    .line 794
    .line 795
    goto :goto_2c

    .line 796
    :cond_36
    move/from16 v16, v49

    .line 797
    .line 798
    :cond_37
    :goto_2c
    move/from16 v21, v11

    .line 799
    .line 800
    move/from16 v11, v16

    .line 801
    .line 802
    const-wide/16 v40, 0x4000

    .line 803
    .line 804
    and-long v40, v36, v40

    .line 805
    .line 806
    cmp-long v16, v40, v17

    .line 807
    .line 808
    if-eqz v16, :cond_38

    .line 809
    .line 810
    move/from16 v16, v13

    .line 811
    .line 812
    iget-object v13, v1, Lq8/V9;->X:Landroid/widget/ImageView;

    .line 813
    .line 814
    move-object/from16 v23, v9

    .line 815
    .line 816
    iget-object v9, v1, Lq8/Y9;->y0:LU8/b;

    .line 817
    .line 818
    invoke-virtual {v13, v9}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 819
    .line 820
    .line 821
    iget-object v9, v1, Lq8/V9;->Y:Landroid/widget/ImageView;

    .line 822
    .line 823
    iget-object v13, v1, Lq8/Y9;->x0:LU8/b;

    .line 824
    .line 825
    invoke-virtual {v9, v13}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 826
    .line 827
    .line 828
    iget-object v9, v1, Lq8/V9;->b0:Landroid/widget/ImageView;

    .line 829
    .line 830
    iget-object v13, v1, Lq8/Y9;->z0:LU8/b;

    .line 831
    .line 832
    invoke-virtual {v9, v13}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 833
    .line 834
    .line 835
    iget-object v9, v1, Lq8/V9;->c0:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 836
    .line 837
    iget-object v13, v1, Lq8/Y9;->C0:LU8/b;

    .line 838
    .line 839
    invoke-virtual {v9, v13}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 840
    .line 841
    .line 842
    iget-object v9, v1, Lq8/V9;->c0:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 843
    .line 844
    iget-object v13, v1, Lq8/Y9;->v0:LU8/c;

    .line 845
    .line 846
    invoke-virtual {v9, v13}, Landroid/view/View;->setOnLongClickListener(Landroid/view/View$OnLongClickListener;)V

    .line 847
    .line 848
    .line 849
    iget-object v9, v1, Lq8/V9;->d0:Landroid/view/View;

    .line 850
    .line 851
    check-cast v9, Landroid/widget/ImageView;

    .line 852
    .line 853
    iget-object v13, v1, Lq8/Y9;->w0:LU8/b;

    .line 854
    .line 855
    invoke-virtual {v9, v13}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 856
    .line 857
    .line 858
    iget-object v9, v1, Lq8/V9;->e0:Landroid/view/View;

    .line 859
    .line 860
    check-cast v9, Landroid/widget/ImageView;

    .line 861
    .line 862
    iget-object v13, v1, Lq8/Y9;->B0:LU8/b;

    .line 863
    .line 864
    invoke-virtual {v9, v13}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 865
    .line 866
    .line 867
    iget-object v9, v1, Lq8/V9;->i0:Landroid/widget/ImageView;

    .line 868
    .line 869
    iget-object v13, v1, Lq8/Y9;->A0:LU8/b;

    .line 870
    .line 871
    invoke-virtual {v9, v13}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 872
    .line 873
    .line 874
    goto :goto_2d

    .line 875
    :cond_38
    move-object/from16 v23, v9

    .line 876
    .line 877
    move/from16 v16, v13

    .line 878
    .line 879
    :goto_2d
    and-long v19, v36, v19

    .line 880
    .line 881
    cmp-long v9, v19, v17

    .line 882
    .line 883
    if-eqz v9, :cond_39

    .line 884
    .line 885
    sget v9, Landroidx/databinding/ViewDataBinding;->L:I

    .line 886
    .line 887
    const/16 v13, 0x15

    .line 888
    .line 889
    if-lt v9, v13, :cond_39

    .line 890
    .line 891
    iget-object v9, v1, Lq8/V9;->X:Landroid/widget/ImageView;

    .line 892
    .line 893
    invoke-virtual {v9, v12}, Landroid/widget/ImageView;->setImageTintList(Landroid/content/res/ColorStateList;)V

    .line 894
    .line 895
    .line 896
    iget-object v9, v1, Lq8/V9;->Y:Landroid/widget/ImageView;

    .line 897
    .line 898
    invoke-virtual {v9, v14}, Landroid/widget/ImageView;->setImageTintList(Landroid/content/res/ColorStateList;)V

    .line 899
    .line 900
    .line 901
    iget-object v9, v1, Lq8/V9;->b0:Landroid/widget/ImageView;

    .line 902
    .line 903
    invoke-virtual {v9, v3}, Landroid/widget/ImageView;->setImageTintList(Landroid/content/res/ColorStateList;)V

    .line 904
    .line 905
    .line 906
    iget-object v3, v1, Lq8/V9;->d0:Landroid/view/View;

    .line 907
    .line 908
    check-cast v3, Landroid/widget/ImageView;

    .line 909
    .line 910
    invoke-virtual {v3, v7}, Landroid/widget/ImageView;->setImageTintList(Landroid/content/res/ColorStateList;)V

    .line 911
    .line 912
    .line 913
    iget-object v3, v1, Lq8/V9;->e0:Landroid/view/View;

    .line 914
    .line 915
    check-cast v3, Landroid/widget/ImageView;

    .line 916
    .line 917
    invoke-virtual {v3, v8}, Landroid/widget/ImageView;->setImageTintList(Landroid/content/res/ColorStateList;)V

    .line 918
    .line 919
    .line 920
    iget-object v3, v1, Lq8/V9;->i0:Landroid/widget/ImageView;

    .line 921
    .line 922
    invoke-virtual {v3, v6}, Landroid/widget/ImageView;->setImageTintList(Landroid/content/res/ColorStateList;)V

    .line 923
    .line 924
    .line 925
    :cond_39
    const-wide/16 v6, 0x4001

    .line 926
    .line 927
    and-long v6, v36, v6

    .line 928
    .line 929
    cmp-long v3, v6, v17

    .line 930
    .line 931
    if-eqz v3, :cond_3a

    .line 932
    .line 933
    iget-object v3, v1, Lq8/V9;->X:Landroid/widget/ImageView;

    .line 934
    .line 935
    invoke-static {v3, v0}, Lcom/apple/android/music/player/e1;->I0(Landroid/view/View;Lcom/apple/android/music/player/Y0;)V

    .line 936
    .line 937
    .line 938
    iget-object v3, v1, Lq8/V9;->Y:Landroid/widget/ImageView;

    .line 939
    .line 940
    invoke-static {v3, v0}, Lcom/apple/android/music/player/e1;->J0(Landroid/view/View;Lcom/apple/android/music/player/Y0;)V

    .line 941
    .line 942
    .line 943
    :cond_3a
    and-long v6, v36, v45

    .line 944
    .line 945
    cmp-long v3, v6, v17

    .line 946
    .line 947
    if-eqz v3, :cond_3b

    .line 948
    .line 949
    iget-object v3, v1, Lq8/V9;->a0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 950
    .line 951
    invoke-virtual {v3, v2}, Landroid/widget/TextView;->setTextColor(I)V

    .line 952
    .line 953
    .line 954
    :cond_3b
    and-long v2, v36, v33

    .line 955
    .line 956
    cmp-long v2, v2, v17

    .line 957
    .line 958
    if-eqz v2, :cond_3c

    .line 959
    .line 960
    iget-object v2, v1, Lq8/V9;->a0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 961
    .line 962
    invoke-static {v2, v15}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 963
    .line 964
    .line 965
    iget-object v2, v1, Lq8/V9;->e0:Landroid/view/View;

    .line 966
    .line 967
    check-cast v2, Landroid/widget/ImageView;

    .line 968
    .line 969
    invoke-virtual {v2, v5}, Landroid/view/View;->setEnabled(Z)V

    .line 970
    .line 971
    .line 972
    iget-object v2, v1, Lq8/V9;->k0:Lcom/apple/android/music/player/NowPlayingContentView;

    .line 973
    .line 974
    invoke-virtual {v2, v4}, Lcom/apple/android/music/player/NowPlayingContentView;->setBackgroundColor(Ljava/lang/String;)V

    .line 975
    .line 976
    .line 977
    :cond_3c
    and-long v2, v36, v31

    .line 978
    .line 979
    cmp-long v2, v2, v17

    .line 980
    .line 981
    if-eqz v2, :cond_3d

    .line 982
    .line 983
    iget-object v2, v1, Lq8/V9;->a0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 984
    .line 985
    invoke-virtual {v2, v11}, Landroid/view/View;->setVisibility(I)V

    .line 986
    .line 987
    .line 988
    :cond_3d
    const-wide/16 v2, 0x4007

    .line 989
    .line 990
    and-long v2, v36, v2

    .line 991
    .line 992
    cmp-long v2, v2, v17

    .line 993
    .line 994
    if-eqz v2, :cond_3e

    .line 995
    .line 996
    iget-object v2, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 997
    .line 998
    invoke-interface {v2}, Landroidx/databinding/f;->o()Lq8/kb;

    .line 999
    .line 1000
    .line 1001
    move-result-object v2

    .line 1002
    iget-object v3, v1, Lq8/V9;->b0:Landroid/widget/ImageView;

    .line 1003
    .line 1004
    check-cast v2, Lcom/apple/android/music/player/E0;

    .line 1005
    .line 1006
    move-object/from16 v4, v23

    .line 1007
    .line 1008
    invoke-virtual {v2, v3, v0, v10, v4}, Lcom/apple/android/music/player/E0;->Q(Landroid/widget/ImageView;Lcom/apple/android/music/player/Y0;Lcom/apple/android/music/model/PlaybackItem;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 1009
    .line 1010
    .line 1011
    iget-object v2, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 1012
    .line 1013
    invoke-interface {v2}, Landroidx/databinding/f;->o()Lq8/kb;

    .line 1014
    .line 1015
    .line 1016
    move-result-object v2

    .line 1017
    iget-object v3, v1, Lq8/V9;->d0:Landroid/view/View;

    .line 1018
    .line 1019
    check-cast v3, Landroid/widget/ImageView;

    .line 1020
    .line 1021
    check-cast v2, Lcom/apple/android/music/player/E0;

    .line 1022
    .line 1023
    invoke-virtual {v2, v3, v0, v10, v4}, Lcom/apple/android/music/player/E0;->Q(Landroid/widget/ImageView;Lcom/apple/android/music/player/Y0;Lcom/apple/android/music/model/PlaybackItem;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 1024
    .line 1025
    .line 1026
    :cond_3e
    and-long v2, v36, v43

    .line 1027
    .line 1028
    cmp-long v0, v2, v17

    .line 1029
    .line 1030
    if-eqz v0, :cond_3f

    .line 1031
    .line 1032
    iget-object v0, v1, Lq8/V9;->e0:Landroid/view/View;

    .line 1033
    .line 1034
    check-cast v0, Landroid/widget/ImageView;

    .line 1035
    .line 1036
    move/from16 v13, v16

    .line 1037
    .line 1038
    move/from16 v11, v21

    .line 1039
    .line 1040
    invoke-static {v0, v11, v13}, Lcom/apple/android/music/player/e1;->w0(Landroid/widget/ImageView;ZI)V

    .line 1041
    .line 1042
    .line 1043
    :cond_3f
    and-long v2, v36, v55

    .line 1044
    .line 1045
    cmp-long v0, v2, v17

    .line 1046
    .line 1047
    if-eqz v0, :cond_40

    .line 1048
    .line 1049
    iget-object v0, v1, Lq8/V9;->f0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 1050
    .line 1051
    move/from16 v5, v30

    .line 1052
    .line 1053
    invoke-virtual {v0, v5}, Landroid/widget/TextView;->setTextColor(I)V

    .line 1054
    .line 1055
    .line 1056
    :cond_40
    const-wide/16 v2, 0x5002

    .line 1057
    .line 1058
    and-long v2, v36, v2

    .line 1059
    .line 1060
    cmp-long v0, v2, v17

    .line 1061
    .line 1062
    if-eqz v0, :cond_41

    .line 1063
    .line 1064
    iget-object v0, v1, Lq8/V9;->f0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 1065
    .line 1066
    move-object/from16 v2, v22

    .line 1067
    .line 1068
    invoke-static {v0, v2}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 1069
    .line 1070
    .line 1071
    goto :goto_2e

    .line 1072
    :cond_41
    move-object/from16 v2, v22

    .line 1073
    .line 1074
    :goto_2e
    and-long v3, v36, v27

    .line 1075
    .line 1076
    cmp-long v0, v3, v17

    .line 1077
    .line 1078
    if-eqz v0, :cond_42

    .line 1079
    .line 1080
    iget-object v0, v1, Lq8/V9;->f0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 1081
    .line 1082
    move/from16 v5, v58

    .line 1083
    .line 1084
    invoke-static {v0, v5, v2}, Lq8/T1;->b(Lcom/apple/android/music/common/views/CustomTextView;ZLjava/lang/CharSequence;)V

    .line 1085
    .line 1086
    .line 1087
    :cond_42
    const-wide/16 v2, 0x4040

    .line 1088
    .line 1089
    and-long v2, v36, v2

    .line 1090
    .line 1091
    cmp-long v0, v2, v17

    .line 1092
    .line 1093
    if-eqz v0, :cond_43

    .line 1094
    .line 1095
    iget-object v0, v1, Lq8/V9;->h0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 1096
    .line 1097
    move-object/from16 v2, v24

    .line 1098
    .line 1099
    invoke-static {v0, v2}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 1100
    .line 1101
    .line 1102
    :cond_43
    and-long v2, v36, v47

    .line 1103
    .line 1104
    cmp-long v0, v2, v17

    .line 1105
    .line 1106
    if-eqz v0, :cond_44

    .line 1107
    .line 1108
    iget-object v0, v1, Lq8/V9;->h0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 1109
    .line 1110
    move/from16 v3, v61

    .line 1111
    .line 1112
    invoke-virtual {v0, v3}, Landroid/view/View;->setVisibility(I)V

    .line 1113
    .line 1114
    .line 1115
    :cond_44
    and-long v2, v36, v25

    .line 1116
    .line 1117
    cmp-long v0, v2, v17

    .line 1118
    .line 1119
    if-eqz v0, :cond_45

    .line 1120
    .line 1121
    iget-object v0, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 1122
    .line 1123
    move-object v7, v0

    .line 1124
    check-cast v7, Lq8/w0;

    .line 1125
    .line 1126
    iget-object v8, v1, Lq8/V9;->k0:Lcom/apple/android/music/player/NowPlayingContentView;

    .line 1127
    .line 1128
    const/4 v14, 0x0

    .line 1129
    const/4 v15, 0x0

    .line 1130
    const/4 v11, 0x0

    .line 1131
    const/4 v12, 0x0

    .line 1132
    const/4 v13, 0x0

    .line 1133
    const/16 v16, 0x0

    .line 1134
    .line 1135
    const/16 v17, 0x0

    .line 1136
    .line 1137
    move-object/from16 v9, v39

    .line 1138
    .line 1139
    invoke-static/range {v7 .. v17}, Lq8/G0;->m(Lq8/w0;Landroid/view/View;Ljava/lang/String;Lcom/apple/android/music/model/CollectionItemView;Lj7/a;Lcom/apple/android/music/i0;[Ljava/lang/String;Ljava/lang/Integer;Lq8/G0$c;FLcom/apple/android/music/model/ArtworkVariantType;)V

    .line 1140
    .line 1141
    .line 1142
    :cond_45
    return-void

    .line 1143
    :catchall_0
    move-exception v0

    .line 1144
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 1145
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
    iget-wide v0, p0, Lq8/Y9;->D0:J

    .line 9
    .line 10
    const-wide/16 v2, 0x4

    .line 11
    .line 12
    or-long/2addr v0, v2

    .line 13
    iput-wide v0, p0, Lq8/Y9;->D0:J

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
    iget-wide v0, p0, Lq8/Y9;->D0:J

    .line 9
    .line 10
    const-wide/16 v2, 0x2

    .line 11
    .line 12
    or-long/2addr v0, v2

    .line 13
    iput-wide v0, p0, Lq8/Y9;->D0:J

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
    iget-wide v0, p0, Lq8/Y9;->D0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x80

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/Y9;->D0:J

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
    iget-wide v0, p0, Lq8/Y9;->D0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x100

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/Y9;->D0:J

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
    iget-wide v0, p0, Lq8/Y9;->D0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x20

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/Y9;->D0:J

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
    iget-wide v0, p0, Lq8/Y9;->D0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x40

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/Y9;->D0:J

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
    iget-wide v0, p0, Lq8/Y9;->D0:J

    .line 9
    .line 10
    const-wide/16 v2, 0x1

    .line 11
    .line 12
    or-long/2addr v0, v2

    .line 13
    iput-wide v0, p0, Lq8/Y9;->D0:J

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
    iget-wide v0, p0, Lq8/Y9;->D0:J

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
    iget-wide v0, p0, Lq8/Y9;->D0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x10

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/Y9;->D0:J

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
    iget-wide v0, p0, Lq8/Y9;->D0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x8

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/Y9;->D0:J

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
    iput-wide v0, p0, Lq8/Y9;->D0:J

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
