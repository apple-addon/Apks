.class public final Lq8/Z9;
.super Lq8/V9;
.source "MusicApp"

# interfaces
.implements LU8/b$a;
.implements LU8/c$a;


# static fields
.field public static final G0:Landroid/util/SparseIntArray;


# instance fields
.field public final A0:LU8/c;

.field public final B0:LU8/b;

.field public final C0:LU8/b;

.field public final D0:LU8/b;

.field public final E0:LU8/b;

.field public F0:J

.field public final v0:LU8/b;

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
    sput-object v0, Lq8/Z9;->G0:Landroid/util/SparseIntArray;

    .line 7
    .line 8
    const v1, 0x7f0a01b2

    .line 9
    .line 10
    .line 11
    const/16 v2, 0xe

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
    const/16 v2, 0xf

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
    const/16 v2, 0x10

    .line 28
    .line 29
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 30
    .line 31
    .line 32
    return-void
.end method

.method public constructor <init>(Landroidx/databinding/f;Landroid/view/View;)V
    .locals 26

    .line 1
    move-object/from16 v2, p2

    .line 2
    .line 3
    sget-object v0, Lq8/Z9;->G0:Landroid/util/SparseIntArray;

    .line 4
    .line 5
    const/16 v1, 0x11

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
    const/16 v8, 0xe

    .line 25
    .line 26
    aget-object v8, v0, v8

    .line 27
    .line 28
    check-cast v8, Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 29
    .line 30
    const/16 v8, 0xc

    .line 31
    .line 32
    aget-object v8, v0, v8

    .line 33
    .line 34
    check-cast v8, Landroid/widget/ImageView;

    .line 35
    .line 36
    const/16 v9, 0xa

    .line 37
    .line 38
    aget-object v10, v0, v9

    .line 39
    .line 40
    check-cast v10, Lcom/apple/android/music/common/views/CustomTextView;

    .line 41
    .line 42
    const/4 v11, 0x3

    .line 43
    aget-object v12, v0, v11

    .line 44
    .line 45
    check-cast v12, Landroid/widget/ImageView;

    .line 46
    .line 47
    const/4 v13, 0x1

    .line 48
    aget-object v14, v0, v13

    .line 49
    .line 50
    check-cast v14, Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 51
    .line 52
    const/4 v15, 0x5

    .line 53
    aget-object v16, v0, v15

    .line 54
    .line 55
    check-cast v16, Landroid/view/View;

    .line 56
    .line 57
    move-object/from16 v17, v0

    .line 58
    .line 59
    const/4 v0, 0x4

    .line 60
    aget-object v18, v17, v0

    .line 61
    .line 62
    check-cast v18, Landroid/view/View;

    .line 63
    .line 64
    const/16 v0, 0x9

    .line 65
    .line 66
    aget-object v19, v17, v0

    .line 67
    .line 68
    check-cast v19, Lcom/apple/android/music/common/views/CustomTextView;

    .line 69
    .line 70
    const/16 v20, 0x0

    .line 71
    .line 72
    aget-object v20, v17, v20

    .line 73
    .line 74
    check-cast v20, Landroid/widget/FrameLayout;

    .line 75
    .line 76
    const/16 v0, 0x8

    .line 77
    .line 78
    aget-object v21, v17, v0

    .line 79
    .line 80
    check-cast v21, Lcom/apple/android/music/common/views/CustomTextView;

    .line 81
    .line 82
    const/16 v22, 0x10

    .line 83
    .line 84
    aget-object v22, v17, v22

    .line 85
    .line 86
    check-cast v22, Lcom/apple/android/music/common/views/MaxFontScaleLinearLayout;

    .line 87
    .line 88
    const/16 v22, 0xb

    .line 89
    .line 90
    aget-object v22, v17, v22

    .line 91
    .line 92
    check-cast v22, Landroid/widget/ImageView;

    .line 93
    .line 94
    const/16 v23, 0xd

    .line 95
    .line 96
    aget-object v23, v17, v23

    .line 97
    .line 98
    check-cast v23, Landroid/widget/ImageView;

    .line 99
    .line 100
    const/4 v0, 0x7

    .line 101
    aget-object v24, v17, v0

    .line 102
    .line 103
    check-cast v24, Lcom/apple/android/music/player/NowPlayingContentView;

    .line 104
    .line 105
    const/16 v25, 0xf

    .line 106
    .line 107
    aget-object v17, v17, v25

    .line 108
    .line 109
    check-cast v17, Landroidx/cardview/widget/CardView;

    .line 110
    .line 111
    move-object/from16 v0, p0

    .line 112
    .line 113
    move-object v1, v4

    .line 114
    move-object v3, v5

    .line 115
    move-object v4, v7

    .line 116
    move-object v5, v8

    .line 117
    move-object v6, v10

    .line 118
    move-object v7, v12

    .line 119
    move-object v8, v14

    .line 120
    move-object/from16 v9, v16

    .line 121
    .line 122
    move-object/from16 v10, v18

    .line 123
    .line 124
    move-object/from16 v11, v19

    .line 125
    .line 126
    move-object/from16 v12, v20

    .line 127
    .line 128
    move-object/from16 v13, v21

    .line 129
    .line 130
    move-object/from16 v14, v22

    .line 131
    .line 132
    move-object/from16 v15, v23

    .line 133
    .line 134
    move-object/from16 v16, v24

    .line 135
    .line 136
    invoke-direct/range {v0 .. v17}, Lq8/V9;-><init>(Landroidx/databinding/f;Landroid/view/View;Landroid/widget/ImageView;Landroid/widget/ImageView;Landroid/widget/ImageView;Lcom/apple/android/music/common/views/CustomTextView;Landroid/widget/ImageView;Landroidx/constraintlayout/widget/ConstraintLayout;Landroid/view/View;Landroid/view/View;Lcom/apple/android/music/common/views/CustomTextView;Landroid/widget/FrameLayout;Lcom/apple/android/music/common/views/CustomTextView;Landroid/widget/ImageView;Landroid/widget/ImageView;Lcom/apple/android/music/player/NowPlayingContentView;Landroidx/cardview/widget/CardView;)V

    .line 137
    .line 138
    .line 139
    const-wide/16 v3, -0x1

    .line 140
    .line 141
    iput-wide v3, v0, Lq8/Z9;->F0:J

    .line 142
    .line 143
    const-class v1, Lq8/kb;

    .line 144
    .line 145
    invoke-virtual {v0, v1}, Landroidx/databinding/ViewDataBinding;->k(Ljava/lang/Class;)V

    .line 146
    .line 147
    .line 148
    iget-object v1, v0, Lq8/V9;->X:Landroid/widget/ImageView;

    .line 149
    .line 150
    const/4 v3, 0x0

    .line 151
    invoke-virtual {v1, v3}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 152
    .line 153
    .line 154
    iget-object v1, v0, Lq8/V9;->Y:Landroid/widget/ImageView;

    .line 155
    .line 156
    invoke-virtual {v1, v3}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 157
    .line 158
    .line 159
    iget-object v1, v0, Lq8/V9;->Z:Landroid/widget/ImageView;

    .line 160
    .line 161
    invoke-virtual {v1, v3}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 162
    .line 163
    .line 164
    iget-object v1, v0, Lq8/V9;->a0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 165
    .line 166
    invoke-virtual {v1, v3}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 167
    .line 168
    .line 169
    iget-object v1, v0, Lq8/V9;->b0:Landroid/widget/ImageView;

    .line 170
    .line 171
    invoke-virtual {v1, v3}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 172
    .line 173
    .line 174
    iget-object v1, v0, Lq8/V9;->c0:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 175
    .line 176
    invoke-virtual {v1, v3}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 177
    .line 178
    .line 179
    iget-object v1, v0, Lq8/V9;->d0:Landroid/view/View;

    .line 180
    .line 181
    invoke-virtual {v1, v3}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 182
    .line 183
    .line 184
    iget-object v1, v0, Lq8/V9;->e0:Landroid/view/View;

    .line 185
    .line 186
    invoke-virtual {v1, v3}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 187
    .line 188
    .line 189
    iget-object v1, v0, Lq8/V9;->f0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 190
    .line 191
    invoke-virtual {v1, v3}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 192
    .line 193
    .line 194
    iget-object v1, v0, Lq8/V9;->g0:Landroid/widget/FrameLayout;

    .line 195
    .line 196
    invoke-virtual {v1, v3}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 197
    .line 198
    .line 199
    iget-object v1, v0, Lq8/V9;->h0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 200
    .line 201
    invoke-virtual {v1, v3}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 202
    .line 203
    .line 204
    iget-object v1, v0, Lq8/V9;->i0:Landroid/widget/ImageView;

    .line 205
    .line 206
    invoke-virtual {v1, v3}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 207
    .line 208
    .line 209
    iget-object v1, v0, Lq8/V9;->j0:Landroid/widget/ImageView;

    .line 210
    .line 211
    invoke-virtual {v1, v3}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 212
    .line 213
    .line 214
    iget-object v1, v0, Lq8/V9;->k0:Lcom/apple/android/music/player/NowPlayingContentView;

    .line 215
    .line 216
    invoke-virtual {v1, v3}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 217
    .line 218
    .line 219
    const v1, 0x7f0a02dc

    .line 220
    .line 221
    .line 222
    invoke-virtual {v2, v1, v0}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 223
    .line 224
    .line 225
    new-instance v1, LU8/b;

    .line 226
    .line 227
    const/16 v2, 0x8

    .line 228
    .line 229
    invoke-direct {v1, v0, v2}, LU8/b;-><init>(LU8/b$a;I)V

    .line 230
    .line 231
    .line 232
    iput-object v1, v0, Lq8/Z9;->v0:LU8/b;

    .line 233
    .line 234
    new-instance v1, LU8/b;

    .line 235
    .line 236
    const/16 v2, 0x9

    .line 237
    .line 238
    invoke-direct {v1, v0, v2}, LU8/b;-><init>(LU8/b$a;I)V

    .line 239
    .line 240
    .line 241
    iput-object v1, v0, Lq8/Z9;->w0:LU8/b;

    .line 242
    .line 243
    new-instance v1, LU8/b;

    .line 244
    .line 245
    const/4 v2, 0x6

    .line 246
    invoke-direct {v1, v0, v2}, LU8/b;-><init>(LU8/b$a;I)V

    .line 247
    .line 248
    .line 249
    iput-object v1, v0, Lq8/Z9;->x0:LU8/b;

    .line 250
    .line 251
    new-instance v1, LU8/b;

    .line 252
    .line 253
    const/4 v2, 0x1

    .line 254
    invoke-direct {v1, v0, v2}, LU8/b;-><init>(LU8/b$a;I)V

    .line 255
    .line 256
    .line 257
    iput-object v1, v0, Lq8/Z9;->y0:LU8/b;

    .line 258
    .line 259
    new-instance v1, LU8/b;

    .line 260
    .line 261
    const/4 v2, 0x7

    .line 262
    invoke-direct {v1, v0, v2}, LU8/b;-><init>(LU8/b$a;I)V

    .line 263
    .line 264
    .line 265
    iput-object v1, v0, Lq8/Z9;->z0:LU8/b;

    .line 266
    .line 267
    new-instance v1, LU8/c;

    .line 268
    .line 269
    const/4 v2, 0x2

    .line 270
    invoke-direct {v1, v0, v2}, LU8/c;-><init>(LU8/c$a;I)V

    .line 271
    .line 272
    .line 273
    iput-object v1, v0, Lq8/Z9;->A0:LU8/c;

    .line 274
    .line 275
    new-instance v1, LU8/b;

    .line 276
    .line 277
    const/4 v2, 0x4

    .line 278
    invoke-direct {v1, v0, v2}, LU8/b;-><init>(LU8/b$a;I)V

    .line 279
    .line 280
    .line 281
    iput-object v1, v0, Lq8/Z9;->B0:LU8/b;

    .line 282
    .line 283
    new-instance v1, LU8/b;

    .line 284
    .line 285
    const/4 v2, 0x5

    .line 286
    invoke-direct {v1, v0, v2}, LU8/b;-><init>(LU8/b$a;I)V

    .line 287
    .line 288
    .line 289
    iput-object v1, v0, Lq8/Z9;->C0:LU8/b;

    .line 290
    .line 291
    new-instance v1, LU8/b;

    .line 292
    .line 293
    const/16 v2, 0xa

    .line 294
    .line 295
    invoke-direct {v1, v0, v2}, LU8/b;-><init>(LU8/b$a;I)V

    .line 296
    .line 297
    .line 298
    iput-object v1, v0, Lq8/Z9;->D0:LU8/b;

    .line 299
    .line 300
    new-instance v1, LU8/b;

    .line 301
    .line 302
    const/4 v2, 0x3

    .line 303
    invoke-direct {v1, v0, v2}, LU8/b;-><init>(LU8/b$a;I)V

    .line 304
    .line 305
    .line 306
    iput-object v1, v0, Lq8/Z9;->E0:LU8/b;

    .line 307
    .line 308
    invoke-virtual {v0}, Lq8/Z9;->x()V

    .line 309
    .line 310
    .line 311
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
    iget-wide p1, p0, Lq8/Z9;->F0:J

    .line 17
    .line 18
    const-wide/16 v1, 0x4

    .line 19
    .line 20
    or-long/2addr p1, v1

    .line 21
    iput-wide p1, p0, Lq8/Z9;->F0:J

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
    iget-wide p1, p0, Lq8/Z9;->F0:J

    .line 34
    .line 35
    const-wide/16 v1, 0x2

    .line 36
    .line 37
    or-long/2addr p1, v1

    .line 38
    iput-wide p1, p0, Lq8/Z9;->F0:J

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
    iget-wide p1, p0, Lq8/Z9;->F0:J

    .line 51
    .line 52
    const-wide/16 v1, 0x800

    .line 53
    .line 54
    or-long/2addr p1, v1

    .line 55
    iput-wide p1, p0, Lq8/Z9;->F0:J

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
    iget-wide p1, p0, Lq8/Z9;->F0:J

    .line 68
    .line 69
    const-wide/16 v1, 0x1000

    .line 70
    .line 71
    or-long/2addr p1, v1

    .line 72
    iput-wide p1, p0, Lq8/Z9;->F0:J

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
    iget-wide p1, p0, Lq8/Z9;->F0:J

    .line 85
    .line 86
    const-wide/16 v1, 0x2000

    .line 87
    .line 88
    or-long/2addr p1, v1

    .line 89
    iput-wide p1, p0, Lq8/Z9;->F0:J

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
    iget-wide p1, p0, Lq8/Z9;->F0:J

    .line 102
    .line 103
    const-wide/16 v1, 0x1

    .line 104
    .line 105
    or-long/2addr p1, v1

    .line 106
    iput-wide p1, p0, Lq8/Z9;->F0:J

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
    iget-wide p1, p0, Lq8/Z9;->F0:J

    .line 119
    .line 120
    const-wide/16 v1, 0x200

    .line 121
    .line 122
    or-long/2addr p1, v1

    .line 123
    iput-wide p1, p0, Lq8/Z9;->F0:J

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
    iget-wide p1, p0, Lq8/Z9;->F0:J

    .line 136
    .line 137
    const-wide/16 v1, 0x400

    .line 138
    .line 139
    or-long/2addr p1, v1

    .line 140
    iput-wide p1, p0, Lq8/Z9;->F0:J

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
    iget-object v0, p0, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 2
    .line 3
    packed-switch p2, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    :pswitch_0
    goto :goto_0

    .line 7
    :pswitch_1
    iget-object p0, p0, Lq8/V9;->m0:Lcom/apple/android/music/player/e1;

    .line 8
    .line 9
    if-eqz p0, :cond_0

    .line 10
    .line 11
    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    invoke-static {p0}, Lcom/apple/android/music/player/e1;->x0(Landroid/content/Context;)Lcom/apple/android/music/common/fragment/MusicContentFragment;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    if-eqz p0, :cond_0

    .line 20
    .line 21
    invoke-virtual {p0}, Lcom/apple/android/music/common/fragment/MusicContentFragment;->p1()V

    .line 22
    .line 23
    .line 24
    return-void

    .line 25
    :pswitch_2
    iget-object p0, p0, Lq8/V9;->m0:Lcom/apple/android/music/player/e1;

    .line 26
    .line 27
    if-eqz p0, :cond_0

    .line 28
    .line 29
    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    invoke-static {p0}, Lcom/apple/android/music/player/e1;->x0(Landroid/content/Context;)Lcom/apple/android/music/common/fragment/MusicContentFragment;

    .line 34
    .line 35
    .line 36
    move-result-object p0

    .line 37
    if-eqz p0, :cond_0

    .line 38
    .line 39
    invoke-virtual {p0}, Lcom/apple/android/music/common/fragment/MusicContentFragment;->o1()V

    .line 40
    .line 41
    .line 42
    return-void

    .line 43
    :pswitch_3
    iget-object p1, p0, Lq8/V9;->m0:Lcom/apple/android/music/player/e1;

    .line 44
    .line 45
    iget-object p2, p0, Lq8/V9;->o0:Lcom/apple/android/music/model/CollectionItemView;

    .line 46
    .line 47
    iget-object p0, p0, Lq8/V9;->n0:Lcom/apple/android/music/model/PlaybackItem;

    .line 48
    .line 49
    if-eqz p1, :cond_0

    .line 50
    .line 51
    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    invoke-virtual {p1, v0, p0, p2}, Lcom/apple/android/music/player/e1;->B0(Landroid/content/Context;Lcom/apple/android/music/model/CollectionItemView;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 56
    .line 57
    .line 58
    return-void

    .line 59
    :pswitch_4
    iget-object p0, p0, Lq8/V9;->m0:Lcom/apple/android/music/player/e1;

    .line 60
    .line 61
    if-eqz p0, :cond_0

    .line 62
    .line 63
    invoke-virtual {p0, p1}, Lcom/apple/android/music/player/e1;->h(Landroid/view/View;)V

    .line 64
    .line 65
    .line 66
    return-void

    .line 67
    :pswitch_5
    iget-object p1, p0, Lq8/V9;->m0:Lcom/apple/android/music/player/e1;

    .line 68
    .line 69
    iget-object p0, p0, Lq8/V9;->n0:Lcom/apple/android/music/model/PlaybackItem;

    .line 70
    .line 71
    if-eqz p1, :cond_0

    .line 72
    .line 73
    invoke-virtual {p1, p0}, Lcom/apple/android/music/player/e1;->C0(Lcom/apple/android/music/model/CollectionItemView;)V

    .line 74
    .line 75
    .line 76
    return-void

    .line 77
    :pswitch_6
    iget-object p1, p0, Lq8/V9;->m0:Lcom/apple/android/music/player/e1;

    .line 78
    .line 79
    iget-object p0, p0, Lq8/V9;->n0:Lcom/apple/android/music/model/PlaybackItem;

    .line 80
    .line 81
    if-eqz p1, :cond_0

    .line 82
    .line 83
    invoke-virtual {p1, p0}, Lcom/apple/android/music/player/e1;->D0(Lcom/apple/android/music/model/CollectionItemView;)V

    .line 84
    .line 85
    .line 86
    return-void

    .line 87
    :pswitch_7
    iget-object p1, p0, Lq8/V9;->m0:Lcom/apple/android/music/player/e1;

    .line 88
    .line 89
    iget-object p0, p0, Lq8/V9;->n0:Lcom/apple/android/music/model/PlaybackItem;

    .line 90
    .line 91
    if-eqz p1, :cond_0

    .line 92
    .line 93
    invoke-virtual {p1, p0}, Lcom/apple/android/music/player/e1;->E0(Lcom/apple/android/music/model/CollectionItemView;)V

    .line 94
    .line 95
    .line 96
    return-void

    .line 97
    :pswitch_8
    iget-object p0, p0, Lq8/V9;->m0:Lcom/apple/android/music/player/e1;

    .line 98
    .line 99
    if-eqz p0, :cond_0

    .line 100
    .line 101
    invoke-virtual {p0, p1}, Lcom/apple/android/music/player/e1;->h(Landroid/view/View;)V

    .line 102
    .line 103
    .line 104
    return-void

    .line 105
    :pswitch_9
    iget-object p0, p0, Lq8/V9;->m0:Lcom/apple/android/music/player/e1;

    .line 106
    .line 107
    if-eqz p0, :cond_0

    .line 108
    .line 109
    invoke-virtual {p0}, Lcom/apple/android/music/player/e1;->z0()V

    .line 110
    .line 111
    .line 112
    :cond_0
    :goto_0
    return-void

    .line 113
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_9
        :pswitch_0
        :pswitch_8
        :pswitch_7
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
    const/16 v0, 0x171

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-ne v0, p1, :cond_0

    .line 5
    .line 6
    check-cast p2, Ljava/lang/Integer;

    .line 7
    .line 8
    invoke-virtual {p0, p2}, Lq8/Z9;->v0(Ljava/lang/Integer;)V

    .line 9
    .line 10
    .line 11
    return v1

    .line 12
    :cond_0
    const/16 v0, 0x132

    .line 13
    .line 14
    if-ne v0, p1, :cond_1

    .line 15
    .line 16
    check-cast p2, Ljava/lang/String;

    .line 17
    .line 18
    invoke-virtual {p0, p2}, Lq8/Z9;->s0(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    return v1

    .line 22
    :cond_1
    const/16 v0, 0x133

    .line 23
    .line 24
    if-ne v0, p1, :cond_2

    .line 25
    .line 26
    check-cast p2, Ljava/lang/String;

    .line 27
    .line 28
    invoke-virtual {p0, p2}, Lq8/Z9;->t0(Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    return v1

    .line 32
    :cond_2
    const/16 v0, 0x10b

    .line 33
    .line 34
    if-ne v0, p1, :cond_3

    .line 35
    .line 36
    check-cast p2, Ljava/lang/Integer;

    .line 37
    .line 38
    invoke-virtual {p0, p2}, Lq8/Z9;->r0(Ljava/lang/Integer;)V

    .line 39
    .line 40
    .line 41
    return v1

    .line 42
    :cond_3
    const/16 v0, 0x14a

    .line 43
    .line 44
    if-ne v0, p1, :cond_4

    .line 45
    .line 46
    check-cast p2, Lcom/apple/android/music/player/Y0;

    .line 47
    .line 48
    invoke-virtual {p0, p2}, Lq8/Z9;->u0(Lcom/apple/android/music/player/Y0;)V

    .line 49
    .line 50
    .line 51
    return v1

    .line 52
    :cond_4
    const/16 v0, 0x1c5

    .line 53
    .line 54
    if-ne v0, p1, :cond_5

    .line 55
    .line 56
    check-cast p2, Landroid/content/res/ColorStateList;

    .line 57
    .line 58
    invoke-virtual {p0, p2}, Lq8/Z9;->w0(Landroid/content/res/ColorStateList;)V

    .line 59
    .line 60
    .line 61
    return v1

    .line 62
    :cond_5
    const/16 v0, 0x5c

    .line 63
    .line 64
    if-ne v0, p1, :cond_6

    .line 65
    .line 66
    check-cast p2, Lcom/apple/android/music/model/PlaybackItem;

    .line 67
    .line 68
    invoke-virtual {p0, p2}, Lq8/Z9;->p0(Lcom/apple/android/music/model/PlaybackItem;)V

    .line 69
    .line 70
    .line 71
    return v1

    .line 72
    :cond_6
    const/16 v0, 0x5b

    .line 73
    .line 74
    if-ne v0, p1, :cond_7

    .line 75
    .line 76
    check-cast p2, Lcom/apple/android/music/model/CollectionItemView;

    .line 77
    .line 78
    invoke-virtual {p0, p2}, Lq8/Z9;->o0(Lcom/apple/android/music/model/CollectionItemView;)V

    .line 79
    .line 80
    .line 81
    return v1

    .line 82
    :cond_7
    const/16 v0, 0x5f

    .line 83
    .line 84
    if-ne v0, p1, :cond_8

    .line 85
    .line 86
    check-cast p2, Lcom/apple/android/music/player/e1;

    .line 87
    .line 88
    invoke-virtual {p0, p2}, Lq8/Z9;->q0(Lcom/apple/android/music/player/e1;)V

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
    .locals 71

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v2, v1, Lq8/Z9;->F0:J

    .line 5
    .line 6
    const-wide/16 v4, 0x0

    .line 7
    .line 8
    iput-wide v4, v1, Lq8/Z9;->F0:J

    .line 9
    .line 10
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    iget-object v0, v1, Lq8/V9;->t0:Ljava/lang/Integer;

    .line 12
    .line 13
    iget-object v6, v1, Lq8/V9;->q0:Ljava/lang/String;

    .line 14
    .line 15
    iget-object v7, v1, Lq8/V9;->r0:Ljava/lang/String;

    .line 16
    .line 17
    iget-object v8, v1, Lq8/V9;->s0:Ljava/lang/Integer;

    .line 18
    .line 19
    iget-object v9, v1, Lq8/V9;->p0:Lcom/apple/android/music/player/Y0;

    .line 20
    .line 21
    iget-object v10, v1, Lq8/V9;->u0:Landroid/content/res/ColorStateList;

    .line 22
    .line 23
    iget-object v14, v1, Lq8/V9;->n0:Lcom/apple/android/music/model/PlaybackItem;

    .line 24
    .line 25
    iget-object v11, v1, Lq8/V9;->o0:Lcom/apple/android/music/model/CollectionItemView;

    .line 26
    .line 27
    const-wide/16 v12, 0x4008

    .line 28
    .line 29
    and-long v15, v2, v12

    .line 30
    .line 31
    cmp-long v15, v15, v4

    .line 32
    .line 33
    const/16 v16, 0x0

    .line 34
    .line 35
    const/16 v17, 0x1

    .line 36
    .line 37
    if-eqz v15, :cond_2

    .line 38
    .line 39
    if-nez v0, :cond_0

    .line 40
    .line 41
    move/from16 v18, v17

    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_0
    move/from16 v18, v16

    .line 45
    .line 46
    :goto_0
    if-eqz v15, :cond_3

    .line 47
    .line 48
    if-eqz v18, :cond_1

    .line 49
    .line 50
    const-wide v19, 0x400000000000L

    .line 51
    .line 52
    .line 53
    .line 54
    .line 55
    :goto_1
    or-long v2, v2, v19

    .line 56
    .line 57
    goto :goto_2

    .line 58
    :cond_1
    const-wide v19, 0x200000000000L

    .line 59
    .line 60
    .line 61
    .line 62
    .line 63
    goto :goto_1

    .line 64
    :cond_2
    move/from16 v18, v16

    .line 65
    .line 66
    :cond_3
    :goto_2
    const-wide/16 v19, 0x4010

    .line 67
    .line 68
    and-long v21, v2, v19

    .line 69
    .line 70
    cmp-long v15, v21, v4

    .line 71
    .line 72
    const/16 v21, 0x8

    .line 73
    .line 74
    const-wide v22, 0x8000000000L

    .line 75
    .line 76
    .line 77
    .line 78
    .line 79
    const-wide v24, 0x10000000000L

    .line 80
    .line 81
    .line 82
    .line 83
    .line 84
    if-eqz v15, :cond_7

    .line 85
    .line 86
    invoke-static {v6}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 87
    .line 88
    .line 89
    move-result v26

    .line 90
    if-eqz v15, :cond_5

    .line 91
    .line 92
    if-eqz v26, :cond_4

    .line 93
    .line 94
    or-long v2, v2, v24

    .line 95
    .line 96
    goto :goto_3

    .line 97
    :cond_4
    or-long v2, v2, v22

    .line 98
    .line 99
    :cond_5
    :goto_3
    if-eqz v26, :cond_6

    .line 100
    .line 101
    move/from16 v15, v21

    .line 102
    .line 103
    goto :goto_4

    .line 104
    :cond_6
    move/from16 v15, v16

    .line 105
    .line 106
    goto :goto_4

    .line 107
    :cond_7
    move/from16 v15, v16

    .line 108
    .line 109
    move/from16 v26, v15

    .line 110
    .line 111
    :goto_4
    const-wide/16 v27, 0x4040

    .line 112
    .line 113
    and-long v29, v2, v27

    .line 114
    .line 115
    cmp-long v29, v29, v4

    .line 116
    .line 117
    if-eqz v29, :cond_a

    .line 118
    .line 119
    if-nez v8, :cond_8

    .line 120
    .line 121
    move/from16 v30, v17

    .line 122
    .line 123
    goto :goto_5

    .line 124
    :cond_8
    move/from16 v30, v16

    .line 125
    .line 126
    :goto_5
    if-eqz v29, :cond_b

    .line 127
    .line 128
    if-eqz v30, :cond_9

    .line 129
    .line 130
    const-wide v31, 0x1000000000L

    .line 131
    .line 132
    .line 133
    .line 134
    .line 135
    :goto_6
    or-long v2, v2, v31

    .line 136
    .line 137
    goto :goto_7

    .line 138
    :cond_9
    const-wide v31, 0x800000000L

    .line 139
    .line 140
    .line 141
    .line 142
    .line 143
    goto :goto_6

    .line 144
    :cond_a
    move/from16 v30, v16

    .line 145
    .line 146
    :cond_b
    :goto_7
    const-wide/16 v31, 0x4607

    .line 147
    .line 148
    and-long v31, v2, v31

    .line 149
    .line 150
    cmp-long v29, v31, v4

    .line 151
    .line 152
    const-wide/16 v31, 0x4601

    .line 153
    .line 154
    if-eqz v29, :cond_c

    .line 155
    .line 156
    and-long v33, v2, v31

    .line 157
    .line 158
    cmp-long v29, v33, v4

    .line 159
    .line 160
    if-eqz v29, :cond_c

    .line 161
    .line 162
    if-eqz v9, :cond_c

    .line 163
    .line 164
    move-wide/from16 v33, v4

    .line 165
    .line 166
    iget v4, v9, Lcom/apple/android/music/player/Y0;->d:I

    .line 167
    .line 168
    iget-boolean v5, v9, Lcom/apple/android/music/player/Y0;->a:Z

    .line 169
    .line 170
    goto :goto_8

    .line 171
    :cond_c
    move-wide/from16 v33, v4

    .line 172
    .line 173
    move/from16 v4, v16

    .line 174
    .line 175
    move v5, v4

    .line 176
    :goto_8
    const-wide/16 v35, 0x4080

    .line 177
    .line 178
    and-long v37, v2, v35

    .line 179
    .line 180
    cmp-long v29, v37, v33

    .line 181
    .line 182
    if-eqz v29, :cond_f

    .line 183
    .line 184
    if-nez v10, :cond_d

    .line 185
    .line 186
    move/from16 v37, v17

    .line 187
    .line 188
    goto :goto_9

    .line 189
    :cond_d
    move/from16 v37, v16

    .line 190
    .line 191
    :goto_9
    if-eqz v29, :cond_10

    .line 192
    .line 193
    if-eqz v37, :cond_e

    .line 194
    .line 195
    const-wide v38, 0x4051550000L

    .line 196
    .line 197
    .line 198
    .line 199
    .line 200
    :goto_a
    or-long v2, v2, v38

    .line 201
    .line 202
    goto :goto_b

    .line 203
    :cond_e
    const-wide v38, 0x2028aa8000L

    .line 204
    .line 205
    .line 206
    .line 207
    .line 208
    goto :goto_a

    .line 209
    :cond_f
    move/from16 v37, v16

    .line 210
    .line 211
    :cond_10
    :goto_b
    const-wide/16 v38, 0x7817

    .line 212
    .line 213
    and-long v38, v2, v38

    .line 214
    .line 215
    cmp-long v29, v38, v33

    .line 216
    .line 217
    const-wide/16 v38, 0x4802

    .line 218
    .line 219
    const-wide/16 v40, 0x7002

    .line 220
    .line 221
    const-wide v42, 0x20000000000L

    .line 222
    .line 223
    .line 224
    .line 225
    .line 226
    const-wide/32 v44, 0x4000000

    .line 227
    .line 228
    .line 229
    const-wide/16 v46, 0x4012

    .line 230
    .line 231
    const-wide/16 v48, 0x4002

    .line 232
    .line 233
    const/16 v50, 0x0

    .line 234
    .line 235
    if-eqz v29, :cond_1f

    .line 236
    .line 237
    and-long v51, v2, v46

    .line 238
    .line 239
    cmp-long v29, v51, v33

    .line 240
    .line 241
    if-eqz v29, :cond_13

    .line 242
    .line 243
    if-eqz v14, :cond_11

    .line 244
    .line 245
    invoke-interface {v14}, Lcom/apple/android/music/model/PlaybackItem;->getArtistName()Ljava/lang/String;

    .line 246
    .line 247
    .line 248
    move-result-object v51

    .line 249
    goto :goto_c

    .line 250
    :cond_11
    move-object/from16 v51, v50

    .line 251
    .line 252
    :goto_c
    invoke-static/range {v51 .. v51}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 253
    .line 254
    .line 255
    move-result v52

    .line 256
    xor-int/lit8 v53, v52, 0x1

    .line 257
    .line 258
    if-eqz v29, :cond_14

    .line 259
    .line 260
    if-nez v52, :cond_12

    .line 261
    .line 262
    or-long v2, v2, v44

    .line 263
    .line 264
    goto :goto_d

    .line 265
    :cond_12
    const-wide/32 v54, 0x2000000

    .line 266
    .line 267
    .line 268
    or-long v2, v2, v54

    .line 269
    .line 270
    goto :goto_d

    .line 271
    :cond_13
    move/from16 v53, v16

    .line 272
    .line 273
    move-object/from16 v51, v50

    .line 274
    .line 275
    :cond_14
    :goto_d
    and-long v54, v2, v48

    .line 276
    .line 277
    cmp-long v29, v54, v33

    .line 278
    .line 279
    if-eqz v29, :cond_1b

    .line 280
    .line 281
    if-eqz v14, :cond_15

    .line 282
    .line 283
    invoke-interface {v14}, Lcom/apple/android/music/model/CollectionItemView;->getArtworkBGColor()Ljava/lang/String;

    .line 284
    .line 285
    .line 286
    move-result-object v52

    .line 287
    invoke-interface {v14}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    .line 288
    .line 289
    .line 290
    move-result-object v54

    .line 291
    :goto_e
    move-wide/from16 v55, v12

    .line 292
    .line 293
    goto :goto_f

    .line 294
    :cond_15
    move-object/from16 v52, v50

    .line 295
    .line 296
    move-object/from16 v54, v52

    .line 297
    .line 298
    goto :goto_e

    .line 299
    :goto_f
    invoke-static/range {v52 .. v52}, Lcom/apple/android/music/utils/F;->o(Ljava/lang/String;)I

    .line 300
    .line 301
    .line 302
    move-result v12

    .line 303
    if-eqz v54, :cond_16

    .line 304
    .line 305
    move/from16 v13, v17

    .line 306
    .line 307
    goto :goto_10

    .line 308
    :cond_16
    move/from16 v13, v16

    .line 309
    .line 310
    :goto_10
    if-eqz v29, :cond_17

    .line 311
    .line 312
    if-eqz v13, :cond_18

    .line 313
    .line 314
    const-wide v57, 0x40000000000L

    .line 315
    .line 316
    .line 317
    .line 318
    .line 319
    or-long v2, v2, v57

    .line 320
    .line 321
    :cond_17
    :goto_11
    move-object/from16 v29, v0

    .line 322
    .line 323
    goto :goto_12

    .line 324
    :cond_18
    or-long v2, v2, v42

    .line 325
    .line 326
    goto :goto_11

    .line 327
    :goto_12
    const/4 v0, -0x1

    .line 328
    if-eq v12, v0, :cond_19

    .line 329
    .line 330
    move/from16 v0, v17

    .line 331
    .line 332
    goto :goto_13

    .line 333
    :cond_19
    move/from16 v0, v16

    .line 334
    .line 335
    :goto_13
    and-long v57, v2, v48

    .line 336
    .line 337
    cmp-long v12, v57, v33

    .line 338
    .line 339
    if-eqz v12, :cond_1c

    .line 340
    .line 341
    if-eqz v0, :cond_1a

    .line 342
    .line 343
    const-wide/high16 v57, 0x1000000000000L

    .line 344
    .line 345
    :goto_14
    or-long v2, v2, v57

    .line 346
    .line 347
    goto :goto_15

    .line 348
    :cond_1a
    const-wide v57, 0x800000000000L

    .line 349
    .line 350
    .line 351
    .line 352
    .line 353
    goto :goto_14

    .line 354
    :cond_1b
    move-object/from16 v29, v0

    .line 355
    .line 356
    move-wide/from16 v55, v12

    .line 357
    .line 358
    move/from16 v0, v16

    .line 359
    .line 360
    move v13, v0

    .line 361
    move-object/from16 v52, v50

    .line 362
    .line 363
    :cond_1c
    :goto_15
    and-long v57, v2, v40

    .line 364
    .line 365
    cmp-long v12, v57, v33

    .line 366
    .line 367
    if-eqz v12, :cond_1d

    .line 368
    .line 369
    if-eqz v14, :cond_1d

    .line 370
    .line 371
    invoke-interface {v14}, Lcom/apple/android/music/model/CollectionItemView;->isExplicit()Z

    .line 372
    .line 373
    .line 374
    move-result v12

    .line 375
    invoke-interface {v14}, Lcom/apple/android/music/model/CollectionItemView;->getTitle()Ljava/lang/String;

    .line 376
    .line 377
    .line 378
    move-result-object v54

    .line 379
    goto :goto_16

    .line 380
    :cond_1d
    move/from16 v12, v16

    .line 381
    .line 382
    move-object/from16 v54, v50

    .line 383
    .line 384
    :goto_16
    and-long v57, v2, v38

    .line 385
    .line 386
    cmp-long v57, v57, v33

    .line 387
    .line 388
    if-eqz v57, :cond_1e

    .line 389
    .line 390
    if-eqz v14, :cond_1e

    .line 391
    .line 392
    invoke-interface {v14}, Lcom/apple/android/music/model/CollectionItemView;->getImageUrl()Ljava/lang/String;

    .line 393
    .line 394
    .line 395
    move-result-object v57

    .line 396
    move-object/from16 v58, v51

    .line 397
    .line 398
    move/from16 v51, v0

    .line 399
    .line 400
    move-object/from16 v0, v58

    .line 401
    .line 402
    move-wide/from16 v69, v2

    .line 403
    .line 404
    move-object/from16 v3, v57

    .line 405
    .line 406
    move-wide/from16 v57, v69

    .line 407
    .line 408
    :goto_17
    move-object/from16 v2, v54

    .line 409
    .line 410
    goto :goto_18

    .line 411
    :cond_1e
    move-object/from16 v57, v51

    .line 412
    .line 413
    move/from16 v51, v0

    .line 414
    .line 415
    move-object/from16 v0, v57

    .line 416
    .line 417
    move-wide/from16 v57, v2

    .line 418
    .line 419
    move-object/from16 v3, v50

    .line 420
    .line 421
    goto :goto_17

    .line 422
    :cond_1f
    move-object/from16 v29, v0

    .line 423
    .line 424
    move-wide/from16 v55, v12

    .line 425
    .line 426
    move-wide/from16 v57, v2

    .line 427
    .line 428
    move/from16 v12, v16

    .line 429
    .line 430
    move v13, v12

    .line 431
    move/from16 v51, v13

    .line 432
    .line 433
    move/from16 v53, v51

    .line 434
    .line 435
    move-object/from16 v0, v50

    .line 436
    .line 437
    move-object v2, v0

    .line 438
    move-object v3, v2

    .line 439
    move-object/from16 v52, v3

    .line 440
    .line 441
    :goto_18
    and-long v59, v57, v48

    .line 442
    .line 443
    cmp-long v54, v59, v33

    .line 444
    .line 445
    const-wide/high16 v59, 0x4000000000000L

    .line 446
    .line 447
    if-eqz v54, :cond_21

    .line 448
    .line 449
    if-eqz v54, :cond_21

    .line 450
    .line 451
    invoke-static {}, Lgc/d;->d()Lgc/d;

    .line 452
    .line 453
    .line 454
    move-result-object v54

    .line 455
    move-object/from16 v61, v3

    .line 456
    .line 457
    iget-object v3, v1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 458
    .line 459
    invoke-virtual {v3}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 460
    .line 461
    .line 462
    move-result-object v3

    .line 463
    invoke-virtual/range {v54 .. v54}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 464
    .line 465
    .line 466
    invoke-static {v3}, Lgc/d;->c(Landroid/content/Context;)Z

    .line 467
    .line 468
    .line 469
    move-result v3

    .line 470
    if-nez v3, :cond_20

    .line 471
    .line 472
    or-long v57, v57, v59

    .line 473
    .line 474
    goto :goto_19

    .line 475
    :cond_20
    const-wide/high16 v62, 0x2000000000000L

    .line 476
    .line 477
    or-long v57, v57, v62

    .line 478
    .line 479
    goto :goto_19

    .line 480
    :cond_21
    move-object/from16 v61, v3

    .line 481
    .line 482
    :goto_19
    and-long v62, v57, v35

    .line 483
    .line 484
    cmp-long v3, v62, v33

    .line 485
    .line 486
    if-eqz v3, :cond_2a

    .line 487
    .line 488
    if-eqz v37, :cond_22

    .line 489
    .line 490
    iget-object v3, v1, Lq8/V9;->i0:Landroid/widget/ImageView;

    .line 491
    .line 492
    invoke-virtual {v3}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 493
    .line 494
    .line 495
    move-result-object v3

    .line 496
    move-object/from16 v62, v6

    .line 497
    .line 498
    const v6, 0x7f0603c2

    .line 499
    .line 500
    .line 501
    invoke-static {v3, v6}, Ll2/a;->b(Landroid/content/Context;I)Landroid/content/res/ColorStateList;

    .line 502
    .line 503
    .line 504
    move-result-object v3

    .line 505
    goto :goto_1a

    .line 506
    :cond_22
    move-object/from16 v62, v6

    .line 507
    .line 508
    const v6, 0x7f0603c2

    .line 509
    .line 510
    .line 511
    move-object v3, v10

    .line 512
    :goto_1a
    if-eqz v37, :cond_23

    .line 513
    .line 514
    iget-object v6, v1, Lq8/V9;->X:Landroid/widget/ImageView;

    .line 515
    .line 516
    invoke-virtual {v6}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 517
    .line 518
    .line 519
    move-result-object v6

    .line 520
    move-object/from16 v63, v3

    .line 521
    .line 522
    const v3, 0x7f0603c2

    .line 523
    .line 524
    .line 525
    invoke-static {v6, v3}, Ll2/a;->b(Landroid/content/Context;I)Landroid/content/res/ColorStateList;

    .line 526
    .line 527
    .line 528
    move-result-object v6

    .line 529
    goto :goto_1b

    .line 530
    :cond_23
    move-object/from16 v63, v3

    .line 531
    .line 532
    move v3, v6

    .line 533
    move-object v6, v10

    .line 534
    :goto_1b
    if-eqz v37, :cond_24

    .line 535
    .line 536
    iget-object v3, v1, Lq8/V9;->j0:Landroid/widget/ImageView;

    .line 537
    .line 538
    invoke-virtual {v3}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 539
    .line 540
    .line 541
    move-result-object v3

    .line 542
    move-object/from16 v64, v6

    .line 543
    .line 544
    const v6, 0x7f0603c2

    .line 545
    .line 546
    .line 547
    invoke-static {v3, v6}, Ll2/a;->b(Landroid/content/Context;I)Landroid/content/res/ColorStateList;

    .line 548
    .line 549
    .line 550
    move-result-object v3

    .line 551
    goto :goto_1c

    .line 552
    :cond_24
    move-object/from16 v64, v6

    .line 553
    .line 554
    move v6, v3

    .line 555
    move-object v3, v10

    .line 556
    :goto_1c
    if-eqz v37, :cond_25

    .line 557
    .line 558
    iget-object v6, v1, Lq8/V9;->Z:Landroid/widget/ImageView;

    .line 559
    .line 560
    invoke-virtual {v6}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 561
    .line 562
    .line 563
    move-result-object v6

    .line 564
    move-object/from16 v65, v3

    .line 565
    .line 566
    const v3, 0x7f0603c2

    .line 567
    .line 568
    .line 569
    invoke-static {v6, v3}, Ll2/a;->b(Landroid/content/Context;I)Landroid/content/res/ColorStateList;

    .line 570
    .line 571
    .line 572
    move-result-object v6

    .line 573
    goto :goto_1d

    .line 574
    :cond_25
    move-object/from16 v65, v3

    .line 575
    .line 576
    move v3, v6

    .line 577
    move-object v6, v10

    .line 578
    :goto_1d
    if-eqz v37, :cond_26

    .line 579
    .line 580
    iget-object v3, v1, Lq8/V9;->Y:Landroid/widget/ImageView;

    .line 581
    .line 582
    invoke-virtual {v3}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 583
    .line 584
    .line 585
    move-result-object v3

    .line 586
    move-object/from16 v66, v6

    .line 587
    .line 588
    const v6, 0x7f0603c2

    .line 589
    .line 590
    .line 591
    invoke-static {v3, v6}, Ll2/a;->b(Landroid/content/Context;I)Landroid/content/res/ColorStateList;

    .line 592
    .line 593
    .line 594
    move-result-object v3

    .line 595
    goto :goto_1e

    .line 596
    :cond_26
    move-object/from16 v66, v6

    .line 597
    .line 598
    move v6, v3

    .line 599
    move-object v3, v10

    .line 600
    :goto_1e
    if-eqz v37, :cond_27

    .line 601
    .line 602
    iget-object v6, v1, Lq8/V9;->d0:Landroid/view/View;

    .line 603
    .line 604
    invoke-virtual {v6}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 605
    .line 606
    .line 607
    move-result-object v6

    .line 608
    move-object/from16 v67, v3

    .line 609
    .line 610
    const v3, 0x7f0603c2

    .line 611
    .line 612
    .line 613
    invoke-static {v6, v3}, Ll2/a;->b(Landroid/content/Context;I)Landroid/content/res/ColorStateList;

    .line 614
    .line 615
    .line 616
    move-result-object v6

    .line 617
    goto :goto_1f

    .line 618
    :cond_27
    move-object/from16 v67, v3

    .line 619
    .line 620
    move v3, v6

    .line 621
    move-object v6, v10

    .line 622
    :goto_1f
    if-eqz v37, :cond_28

    .line 623
    .line 624
    iget-object v3, v1, Lq8/V9;->e0:Landroid/view/View;

    .line 625
    .line 626
    invoke-virtual {v3}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 627
    .line 628
    .line 629
    move-result-object v3

    .line 630
    move-object/from16 v68, v6

    .line 631
    .line 632
    const v6, 0x7f0603c2

    .line 633
    .line 634
    .line 635
    invoke-static {v3, v6}, Ll2/a;->b(Landroid/content/Context;I)Landroid/content/res/ColorStateList;

    .line 636
    .line 637
    .line 638
    move-result-object v3

    .line 639
    goto :goto_20

    .line 640
    :cond_28
    move-object/from16 v68, v6

    .line 641
    .line 642
    move v6, v3

    .line 643
    move-object v3, v10

    .line 644
    :goto_20
    if-eqz v37, :cond_29

    .line 645
    .line 646
    iget-object v10, v1, Lq8/V9;->b0:Landroid/widget/ImageView;

    .line 647
    .line 648
    invoke-virtual {v10}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 649
    .line 650
    .line 651
    move-result-object v10

    .line 652
    invoke-static {v10, v6}, Ll2/a;->b(Landroid/content/Context;I)Landroid/content/res/ColorStateList;

    .line 653
    .line 654
    .line 655
    move-result-object v10

    .line 656
    :cond_29
    move-object/from16 v37, v8

    .line 657
    .line 658
    move/from16 v54, v13

    .line 659
    .line 660
    move-object/from16 v13, v64

    .line 661
    .line 662
    move-object/from16 v6, v65

    .line 663
    .line 664
    move-object v8, v3

    .line 665
    move-object/from16 v64, v7

    .line 666
    .line 667
    move/from16 v65, v12

    .line 668
    .line 669
    move-object/from16 v3, v63

    .line 670
    .line 671
    move-object/from16 v7, v68

    .line 672
    .line 673
    move-object v12, v10

    .line 674
    move/from16 v63, v15

    .line 675
    .line 676
    move-object/from16 v15, v66

    .line 677
    .line 678
    move-object/from16 v10, v67

    .line 679
    .line 680
    goto :goto_21

    .line 681
    :cond_2a
    move-object/from16 v62, v6

    .line 682
    .line 683
    move-object/from16 v64, v7

    .line 684
    .line 685
    move-object/from16 v37, v8

    .line 686
    .line 687
    move/from16 v65, v12

    .line 688
    .line 689
    move/from16 v54, v13

    .line 690
    .line 691
    move/from16 v63, v15

    .line 692
    .line 693
    move-object/from16 v3, v50

    .line 694
    .line 695
    move-object v6, v3

    .line 696
    move-object v7, v6

    .line 697
    move-object v8, v7

    .line 698
    move-object v10, v8

    .line 699
    move-object v12, v10

    .line 700
    move-object v13, v12

    .line 701
    move-object v15, v13

    .line 702
    :goto_21
    and-long v59, v57, v59

    .line 703
    .line 704
    cmp-long v59, v59, v33

    .line 705
    .line 706
    if-eqz v59, :cond_2b

    .line 707
    .line 708
    if-eqz v14, :cond_2b

    .line 709
    .line 710
    invoke-interface {v14}, Lcom/apple/android/music/model/PlaybackItem;->hasOfflineLyrics()Z

    .line 711
    .line 712
    .line 713
    move-result v59

    .line 714
    goto :goto_22

    .line 715
    :cond_2b
    move/from16 v59, v16

    .line 716
    .line 717
    :goto_22
    and-long v44, v57, v44

    .line 718
    .line 719
    cmp-long v44, v44, v33

    .line 720
    .line 721
    if-eqz v44, :cond_2d

    .line 722
    .line 723
    invoke-static/range {v62 .. v62}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 724
    .line 725
    .line 726
    move-result v26

    .line 727
    and-long v44, v57, v19

    .line 728
    .line 729
    cmp-long v44, v44, v33

    .line 730
    .line 731
    if-eqz v44, :cond_2d

    .line 732
    .line 733
    if-eqz v26, :cond_2c

    .line 734
    .line 735
    or-long v57, v57, v24

    .line 736
    .line 737
    goto :goto_23

    .line 738
    :cond_2c
    or-long v57, v57, v22

    .line 739
    .line 740
    :cond_2d
    :goto_23
    and-long v22, v57, v42

    .line 741
    .line 742
    cmp-long v22, v22, v33

    .line 743
    .line 744
    if-eqz v22, :cond_2f

    .line 745
    .line 746
    if-eqz v14, :cond_2e

    .line 747
    .line 748
    invoke-interface {v14}, Lcom/apple/android/music/model/PlaybackItem;->getPersistentId()J

    .line 749
    .line 750
    .line 751
    move-result-wide v22

    .line 752
    goto :goto_24

    .line 753
    :cond_2e
    move-wide/from16 v22, v33

    .line 754
    .line 755
    :goto_24
    cmp-long v22, v22, v33

    .line 756
    .line 757
    if-eqz v22, :cond_2f

    .line 758
    .line 759
    move/from16 v22, v17

    .line 760
    .line 761
    goto :goto_25

    .line 762
    :cond_2f
    move/from16 v22, v16

    .line 763
    .line 764
    :goto_25
    and-long v23, v57, v27

    .line 765
    .line 766
    cmp-long v23, v23, v33

    .line 767
    .line 768
    if-eqz v23, :cond_31

    .line 769
    .line 770
    move-object/from16 v23, v2

    .line 771
    .line 772
    if-eqz v30, :cond_30

    .line 773
    .line 774
    iget-object v2, v1, Lq8/V9;->f0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 775
    .line 776
    move/from16 v24, v4

    .line 777
    .line 778
    const v4, 0x7f06010f

    .line 779
    .line 780
    .line 781
    invoke-static {v2, v4}, Landroidx/databinding/ViewDataBinding;->p(Landroid/view/View;I)I

    .line 782
    .line 783
    .line 784
    move-result v2

    .line 785
    goto :goto_26

    .line 786
    :cond_30
    move/from16 v24, v4

    .line 787
    .line 788
    invoke-virtual/range {v37 .. v37}, Ljava/lang/Integer;->intValue()I

    .line 789
    .line 790
    .line 791
    move-result v2

    .line 792
    goto :goto_26

    .line 793
    :cond_31
    move-object/from16 v23, v2

    .line 794
    .line 795
    move/from16 v24, v4

    .line 796
    .line 797
    move/from16 v2, v16

    .line 798
    .line 799
    :goto_26
    and-long v42, v57, v55

    .line 800
    .line 801
    cmp-long v4, v42, v33

    .line 802
    .line 803
    if-eqz v4, :cond_33

    .line 804
    .line 805
    if-eqz v18, :cond_32

    .line 806
    .line 807
    iget-object v4, v1, Lq8/V9;->a0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 808
    .line 809
    move/from16 v18, v2

    .line 810
    .line 811
    const v2, 0x7f0603f2

    .line 812
    .line 813
    .line 814
    invoke-static {v4, v2}, Landroidx/databinding/ViewDataBinding;->p(Landroid/view/View;I)I

    .line 815
    .line 816
    .line 817
    move-result v2

    .line 818
    goto :goto_27

    .line 819
    :cond_32
    move/from16 v18, v2

    .line 820
    .line 821
    invoke-virtual/range {v29 .. v29}, Ljava/lang/Integer;->intValue()I

    .line 822
    .line 823
    .line 824
    move-result v2

    .line 825
    goto :goto_27

    .line 826
    :cond_33
    move/from16 v18, v2

    .line 827
    .line 828
    move/from16 v2, v16

    .line 829
    .line 830
    :goto_27
    and-long v29, v57, v48

    .line 831
    .line 832
    cmp-long v4, v29, v33

    .line 833
    .line 834
    if-eqz v4, :cond_35

    .line 835
    .line 836
    if-eqz v51, :cond_34

    .line 837
    .line 838
    move/from16 v25, v5

    .line 839
    .line 840
    move-object/from16 v50, v52

    .line 841
    .line 842
    goto :goto_28

    .line 843
    :cond_34
    iget-object v4, v1, Lq8/V9;->k0:Lcom/apple/android/music/player/NowPlayingContentView;

    .line 844
    .line 845
    move/from16 v25, v5

    .line 846
    .line 847
    const v5, 0x7f06002e

    .line 848
    .line 849
    .line 850
    invoke-static {v4, v5}, Landroidx/databinding/ViewDataBinding;->p(Landroid/view/View;I)I

    .line 851
    .line 852
    .line 853
    move-result v4

    .line 854
    int-to-long v4, v4

    .line 855
    invoke-static {v4, v5}, Lcom/apple/android/music/utils/F;->j(J)Ljava/lang/String;

    .line 856
    .line 857
    .line 858
    move-result-object v4

    .line 859
    move-object/from16 v50, v4

    .line 860
    .line 861
    :goto_28
    move-object/from16 v4, v50

    .line 862
    .line 863
    goto :goto_29

    .line 864
    :cond_35
    move/from16 v25, v5

    .line 865
    .line 866
    goto :goto_28

    .line 867
    :goto_29
    and-long v29, v57, v46

    .line 868
    .line 869
    cmp-long v5, v29, v33

    .line 870
    .line 871
    if-eqz v5, :cond_3a

    .line 872
    .line 873
    if-eqz v53, :cond_36

    .line 874
    .line 875
    goto :goto_2a

    .line 876
    :cond_36
    move/from16 v26, v16

    .line 877
    .line 878
    :goto_2a
    if-eqz v5, :cond_38

    .line 879
    .line 880
    if-eqz v26, :cond_37

    .line 881
    .line 882
    const-wide v29, 0x100000000000L

    .line 883
    .line 884
    .line 885
    .line 886
    .line 887
    :goto_2b
    or-long v57, v57, v29

    .line 888
    .line 889
    goto :goto_2c

    .line 890
    :cond_37
    const-wide v29, 0x80000000000L

    .line 891
    .line 892
    .line 893
    .line 894
    .line 895
    goto :goto_2b

    .line 896
    :cond_38
    :goto_2c
    if-eqz v26, :cond_39

    .line 897
    .line 898
    move/from16 v21, v16

    .line 899
    .line 900
    :cond_39
    move/from16 v5, v21

    .line 901
    .line 902
    goto :goto_2d

    .line 903
    :cond_3a
    move/from16 v5, v16

    .line 904
    .line 905
    :goto_2d
    and-long v29, v57, v48

    .line 906
    .line 907
    cmp-long v21, v29, v33

    .line 908
    .line 909
    const-wide v29, 0x100000000L

    .line 910
    .line 911
    .line 912
    .line 913
    .line 914
    if-eqz v21, :cond_42

    .line 915
    .line 916
    if-eqz v54, :cond_3b

    .line 917
    .line 918
    move/from16 v22, v17

    .line 919
    .line 920
    :cond_3b
    invoke-static {}, Lgc/d;->d()Lgc/d;

    .line 921
    .line 922
    .line 923
    move-result-object v26

    .line 924
    move-object/from16 v37, v11

    .line 925
    .line 926
    iget-object v11, v1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 927
    .line 928
    invoke-virtual {v11}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 929
    .line 930
    .line 931
    move-result-object v11

    .line 932
    invoke-virtual/range {v26 .. v26}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 933
    .line 934
    .line 935
    invoke-static {v11}, Lgc/d;->c(Landroid/content/Context;)Z

    .line 936
    .line 937
    .line 938
    move-result v11

    .line 939
    if-nez v11, :cond_3c

    .line 940
    .line 941
    goto :goto_2e

    .line 942
    :cond_3c
    move/from16 v59, v16

    .line 943
    .line 944
    :goto_2e
    if-eqz v21, :cond_3e

    .line 945
    .line 946
    if-eqz v59, :cond_3d

    .line 947
    .line 948
    const-wide v42, 0x400000000L

    .line 949
    .line 950
    .line 951
    .line 952
    .line 953
    :goto_2f
    or-long v57, v57, v42

    .line 954
    .line 955
    goto :goto_30

    .line 956
    :cond_3d
    const-wide v42, 0x200000000L

    .line 957
    .line 958
    .line 959
    .line 960
    .line 961
    goto :goto_2f

    .line 962
    :cond_3e
    :goto_30
    if-eqz v59, :cond_3f

    .line 963
    .line 964
    goto :goto_31

    .line 965
    :cond_3f
    invoke-static {}, Lgc/d;->d()Lgc/d;

    .line 966
    .line 967
    .line 968
    move-result-object v11

    .line 969
    move-object/from16 v17, v11

    .line 970
    .line 971
    iget-object v11, v1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 972
    .line 973
    invoke-virtual {v11}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 974
    .line 975
    .line 976
    move-result-object v11

    .line 977
    invoke-virtual/range {v17 .. v17}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 978
    .line 979
    .line 980
    invoke-static {v11}, Lgc/d;->c(Landroid/content/Context;)Z

    .line 981
    .line 982
    .line 983
    move-result v17

    .line 984
    :goto_31
    and-long v42, v57, v48

    .line 985
    .line 986
    cmp-long v11, v42, v33

    .line 987
    .line 988
    if-eqz v11, :cond_40

    .line 989
    .line 990
    if-eqz v17, :cond_41

    .line 991
    .line 992
    or-long v57, v57, v29

    .line 993
    .line 994
    :cond_40
    :goto_32
    move/from16 v11, v22

    .line 995
    .line 996
    goto :goto_33

    .line 997
    :cond_41
    const-wide v42, 0x80000000L

    .line 998
    .line 999
    .line 1000
    .line 1001
    .line 1002
    or-long v57, v57, v42

    .line 1003
    .line 1004
    goto :goto_32

    .line 1005
    :cond_42
    move-object/from16 v37, v11

    .line 1006
    .line 1007
    move/from16 v11, v16

    .line 1008
    .line 1009
    move/from16 v17, v11

    .line 1010
    .line 1011
    :goto_33
    and-long v21, v57, v29

    .line 1012
    .line 1013
    cmp-long v21, v21, v33

    .line 1014
    .line 1015
    if-eqz v21, :cond_43

    .line 1016
    .line 1017
    invoke-static {v14}, Lcom/apple/android/music/player/f1;->i(Lcom/apple/android/music/model/PlaybackItem;)Z

    .line 1018
    .line 1019
    .line 1020
    move-result v21

    .line 1021
    goto :goto_34

    .line 1022
    :cond_43
    move/from16 v21, v16

    .line 1023
    .line 1024
    :goto_34
    and-long v29, v57, v48

    .line 1025
    .line 1026
    cmp-long v22, v29, v33

    .line 1027
    .line 1028
    if-eqz v22, :cond_44

    .line 1029
    .line 1030
    if-eqz v17, :cond_44

    .line 1031
    .line 1032
    move/from16 v16, v21

    .line 1033
    .line 1034
    :cond_44
    move-object/from16 v17, v14

    .line 1035
    .line 1036
    move/from16 v14, v16

    .line 1037
    .line 1038
    const-wide/16 v29, 0x4000

    .line 1039
    .line 1040
    and-long v29, v57, v29

    .line 1041
    .line 1042
    cmp-long v16, v29, v33

    .line 1043
    .line 1044
    if-eqz v16, :cond_45

    .line 1045
    .line 1046
    move/from16 v16, v5

    .line 1047
    .line 1048
    iget-object v5, v1, Lq8/V9;->X:Landroid/widget/ImageView;

    .line 1049
    .line 1050
    move/from16 v21, v2

    .line 1051
    .line 1052
    iget-object v2, v1, Lq8/Z9;->z0:LU8/b;

    .line 1053
    .line 1054
    invoke-virtual {v5, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 1055
    .line 1056
    .line 1057
    iget-object v2, v1, Lq8/V9;->Y:Landroid/widget/ImageView;

    .line 1058
    .line 1059
    iget-object v5, v1, Lq8/Z9;->E0:LU8/b;

    .line 1060
    .line 1061
    invoke-virtual {v2, v5}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 1062
    .line 1063
    .line 1064
    iget-object v2, v1, Lq8/V9;->Z:Landroid/widget/ImageView;

    .line 1065
    .line 1066
    iget-object v5, v1, Lq8/Z9;->w0:LU8/b;

    .line 1067
    .line 1068
    invoke-virtual {v2, v5}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 1069
    .line 1070
    .line 1071
    iget-object v2, v1, Lq8/V9;->b0:Landroid/widget/ImageView;

    .line 1072
    .line 1073
    iget-object v5, v1, Lq8/Z9;->B0:LU8/b;

    .line 1074
    .line 1075
    invoke-virtual {v2, v5}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 1076
    .line 1077
    .line 1078
    iget-object v2, v1, Lq8/V9;->c0:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 1079
    .line 1080
    iget-object v5, v1, Lq8/Z9;->y0:LU8/b;

    .line 1081
    .line 1082
    invoke-virtual {v2, v5}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 1083
    .line 1084
    .line 1085
    iget-object v2, v1, Lq8/V9;->c0:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 1086
    .line 1087
    iget-object v5, v1, Lq8/Z9;->A0:LU8/c;

    .line 1088
    .line 1089
    invoke-virtual {v2, v5}, Landroid/view/View;->setOnLongClickListener(Landroid/view/View$OnLongClickListener;)V

    .line 1090
    .line 1091
    .line 1092
    iget-object v2, v1, Lq8/V9;->d0:Landroid/view/View;

    .line 1093
    .line 1094
    check-cast v2, Landroid/widget/ImageView;

    .line 1095
    .line 1096
    iget-object v5, v1, Lq8/Z9;->x0:LU8/b;

    .line 1097
    .line 1098
    invoke-virtual {v2, v5}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 1099
    .line 1100
    .line 1101
    iget-object v2, v1, Lq8/V9;->e0:Landroid/view/View;

    .line 1102
    .line 1103
    check-cast v2, Landroid/widget/ImageView;

    .line 1104
    .line 1105
    iget-object v5, v1, Lq8/Z9;->C0:LU8/b;

    .line 1106
    .line 1107
    invoke-virtual {v2, v5}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 1108
    .line 1109
    .line 1110
    iget-object v2, v1, Lq8/V9;->i0:Landroid/widget/ImageView;

    .line 1111
    .line 1112
    iget-object v5, v1, Lq8/Z9;->v0:LU8/b;

    .line 1113
    .line 1114
    invoke-virtual {v2, v5}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 1115
    .line 1116
    .line 1117
    iget-object v2, v1, Lq8/V9;->j0:Landroid/widget/ImageView;

    .line 1118
    .line 1119
    iget-object v5, v1, Lq8/Z9;->D0:LU8/b;

    .line 1120
    .line 1121
    invoke-virtual {v2, v5}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 1122
    .line 1123
    .line 1124
    goto :goto_35

    .line 1125
    :cond_45
    move/from16 v21, v2

    .line 1126
    .line 1127
    move/from16 v16, v5

    .line 1128
    .line 1129
    :goto_35
    and-long v29, v57, v35

    .line 1130
    .line 1131
    cmp-long v2, v29, v33

    .line 1132
    .line 1133
    if-eqz v2, :cond_46

    .line 1134
    .line 1135
    sget v2, Landroidx/databinding/ViewDataBinding;->L:I

    .line 1136
    .line 1137
    const/16 v5, 0x15

    .line 1138
    .line 1139
    if-lt v2, v5, :cond_46

    .line 1140
    .line 1141
    iget-object v2, v1, Lq8/V9;->X:Landroid/widget/ImageView;

    .line 1142
    .line 1143
    invoke-virtual {v2, v13}, Landroid/widget/ImageView;->setImageTintList(Landroid/content/res/ColorStateList;)V

    .line 1144
    .line 1145
    .line 1146
    iget-object v2, v1, Lq8/V9;->Y:Landroid/widget/ImageView;

    .line 1147
    .line 1148
    invoke-virtual {v2, v10}, Landroid/widget/ImageView;->setImageTintList(Landroid/content/res/ColorStateList;)V

    .line 1149
    .line 1150
    .line 1151
    iget-object v2, v1, Lq8/V9;->Z:Landroid/widget/ImageView;

    .line 1152
    .line 1153
    invoke-virtual {v2, v15}, Landroid/widget/ImageView;->setImageTintList(Landroid/content/res/ColorStateList;)V

    .line 1154
    .line 1155
    .line 1156
    iget-object v2, v1, Lq8/V9;->b0:Landroid/widget/ImageView;

    .line 1157
    .line 1158
    invoke-virtual {v2, v12}, Landroid/widget/ImageView;->setImageTintList(Landroid/content/res/ColorStateList;)V

    .line 1159
    .line 1160
    .line 1161
    iget-object v2, v1, Lq8/V9;->d0:Landroid/view/View;

    .line 1162
    .line 1163
    check-cast v2, Landroid/widget/ImageView;

    .line 1164
    .line 1165
    invoke-virtual {v2, v7}, Landroid/widget/ImageView;->setImageTintList(Landroid/content/res/ColorStateList;)V

    .line 1166
    .line 1167
    .line 1168
    iget-object v2, v1, Lq8/V9;->e0:Landroid/view/View;

    .line 1169
    .line 1170
    check-cast v2, Landroid/widget/ImageView;

    .line 1171
    .line 1172
    invoke-virtual {v2, v8}, Landroid/widget/ImageView;->setImageTintList(Landroid/content/res/ColorStateList;)V

    .line 1173
    .line 1174
    .line 1175
    iget-object v2, v1, Lq8/V9;->i0:Landroid/widget/ImageView;

    .line 1176
    .line 1177
    invoke-virtual {v2, v3}, Landroid/widget/ImageView;->setImageTintList(Landroid/content/res/ColorStateList;)V

    .line 1178
    .line 1179
    .line 1180
    iget-object v2, v1, Lq8/V9;->j0:Landroid/widget/ImageView;

    .line 1181
    .line 1182
    invoke-virtual {v2, v6}, Landroid/widget/ImageView;->setImageTintList(Landroid/content/res/ColorStateList;)V

    .line 1183
    .line 1184
    .line 1185
    :cond_46
    const-wide/16 v2, 0x4001

    .line 1186
    .line 1187
    and-long v2, v57, v2

    .line 1188
    .line 1189
    cmp-long v2, v2, v33

    .line 1190
    .line 1191
    if-eqz v2, :cond_47

    .line 1192
    .line 1193
    iget-object v2, v1, Lq8/V9;->X:Landroid/widget/ImageView;

    .line 1194
    .line 1195
    invoke-static {v2, v9}, Lcom/apple/android/music/player/e1;->I0(Landroid/view/View;Lcom/apple/android/music/player/Y0;)V

    .line 1196
    .line 1197
    .line 1198
    iget-object v2, v1, Lq8/V9;->Y:Landroid/widget/ImageView;

    .line 1199
    .line 1200
    invoke-static {v2, v9}, Lcom/apple/android/music/player/e1;->J0(Landroid/view/View;Lcom/apple/android/music/player/Y0;)V

    .line 1201
    .line 1202
    .line 1203
    :cond_47
    if-eqz v22, :cond_48

    .line 1204
    .line 1205
    iget-object v2, v1, Lq8/V9;->Z:Landroid/widget/ImageView;

    .line 1206
    .line 1207
    invoke-virtual {v2, v14}, Landroid/view/View;->setEnabled(Z)V

    .line 1208
    .line 1209
    .line 1210
    iget-object v2, v1, Lq8/V9;->a0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 1211
    .line 1212
    invoke-static {v2, v0}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 1213
    .line 1214
    .line 1215
    iget-object v0, v1, Lq8/V9;->e0:Landroid/view/View;

    .line 1216
    .line 1217
    check-cast v0, Landroid/widget/ImageView;

    .line 1218
    .line 1219
    invoke-virtual {v0, v11}, Landroid/view/View;->setEnabled(Z)V

    .line 1220
    .line 1221
    .line 1222
    iget-object v0, v1, Lq8/V9;->k0:Lcom/apple/android/music/player/NowPlayingContentView;

    .line 1223
    .line 1224
    invoke-virtual {v0, v4}, Lcom/apple/android/music/player/NowPlayingContentView;->setBackgroundColor(Ljava/lang/String;)V

    .line 1225
    .line 1226
    .line 1227
    :cond_48
    and-long v2, v57, v55

    .line 1228
    .line 1229
    cmp-long v0, v2, v33

    .line 1230
    .line 1231
    if-eqz v0, :cond_49

    .line 1232
    .line 1233
    iget-object v0, v1, Lq8/V9;->a0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 1234
    .line 1235
    move/from16 v2, v21

    .line 1236
    .line 1237
    invoke-virtual {v0, v2}, Landroid/widget/TextView;->setTextColor(I)V

    .line 1238
    .line 1239
    .line 1240
    :cond_49
    and-long v2, v57, v46

    .line 1241
    .line 1242
    cmp-long v0, v2, v33

    .line 1243
    .line 1244
    if-eqz v0, :cond_4a

    .line 1245
    .line 1246
    iget-object v0, v1, Lq8/V9;->a0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 1247
    .line 1248
    move/from16 v2, v16

    .line 1249
    .line 1250
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 1251
    .line 1252
    .line 1253
    :cond_4a
    const-wide/16 v2, 0x4007

    .line 1254
    .line 1255
    and-long v2, v57, v2

    .line 1256
    .line 1257
    cmp-long v0, v2, v33

    .line 1258
    .line 1259
    if-eqz v0, :cond_4b

    .line 1260
    .line 1261
    iget-object v0, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 1262
    .line 1263
    invoke-interface {v0}, Landroidx/databinding/f;->o()Lq8/kb;

    .line 1264
    .line 1265
    .line 1266
    move-result-object v0

    .line 1267
    iget-object v2, v1, Lq8/V9;->b0:Landroid/widget/ImageView;

    .line 1268
    .line 1269
    check-cast v0, Lcom/apple/android/music/player/E0;

    .line 1270
    .line 1271
    move-object/from16 v14, v17

    .line 1272
    .line 1273
    move-object/from16 v3, v37

    .line 1274
    .line 1275
    invoke-virtual {v0, v2, v9, v14, v3}, Lcom/apple/android/music/player/E0;->Q(Landroid/widget/ImageView;Lcom/apple/android/music/player/Y0;Lcom/apple/android/music/model/PlaybackItem;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 1276
    .line 1277
    .line 1278
    iget-object v0, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 1279
    .line 1280
    invoke-interface {v0}, Landroidx/databinding/f;->o()Lq8/kb;

    .line 1281
    .line 1282
    .line 1283
    move-result-object v0

    .line 1284
    iget-object v2, v1, Lq8/V9;->d0:Landroid/view/View;

    .line 1285
    .line 1286
    check-cast v2, Landroid/widget/ImageView;

    .line 1287
    .line 1288
    check-cast v0, Lcom/apple/android/music/player/E0;

    .line 1289
    .line 1290
    invoke-virtual {v0, v2, v9, v14, v3}, Lcom/apple/android/music/player/E0;->Q(Landroid/widget/ImageView;Lcom/apple/android/music/player/Y0;Lcom/apple/android/music/model/PlaybackItem;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 1291
    .line 1292
    .line 1293
    goto :goto_36

    .line 1294
    :cond_4b
    move-object/from16 v14, v17

    .line 1295
    .line 1296
    :goto_36
    and-long v2, v57, v31

    .line 1297
    .line 1298
    cmp-long v0, v2, v33

    .line 1299
    .line 1300
    if-eqz v0, :cond_4c

    .line 1301
    .line 1302
    iget-object v0, v1, Lq8/V9;->e0:Landroid/view/View;

    .line 1303
    .line 1304
    check-cast v0, Landroid/widget/ImageView;

    .line 1305
    .line 1306
    move/from16 v4, v24

    .line 1307
    .line 1308
    move/from16 v5, v25

    .line 1309
    .line 1310
    invoke-static {v0, v5, v4}, Lcom/apple/android/music/player/e1;->w0(Landroid/widget/ImageView;ZI)V

    .line 1311
    .line 1312
    .line 1313
    :cond_4c
    and-long v2, v57, v27

    .line 1314
    .line 1315
    cmp-long v0, v2, v33

    .line 1316
    .line 1317
    if-eqz v0, :cond_4d

    .line 1318
    .line 1319
    iget-object v0, v1, Lq8/V9;->f0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 1320
    .line 1321
    move/from16 v2, v18

    .line 1322
    .line 1323
    invoke-virtual {v0, v2}, Landroid/widget/TextView;->setTextColor(I)V

    .line 1324
    .line 1325
    .line 1326
    :cond_4d
    const-wide/16 v2, 0x5002

    .line 1327
    .line 1328
    and-long v2, v57, v2

    .line 1329
    .line 1330
    cmp-long v0, v2, v33

    .line 1331
    .line 1332
    if-eqz v0, :cond_4e

    .line 1333
    .line 1334
    iget-object v0, v1, Lq8/V9;->f0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 1335
    .line 1336
    move-object/from16 v2, v23

    .line 1337
    .line 1338
    invoke-static {v0, v2}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 1339
    .line 1340
    .line 1341
    goto :goto_37

    .line 1342
    :cond_4e
    move-object/from16 v2, v23

    .line 1343
    .line 1344
    :goto_37
    and-long v3, v57, v40

    .line 1345
    .line 1346
    cmp-long v0, v3, v33

    .line 1347
    .line 1348
    if-eqz v0, :cond_4f

    .line 1349
    .line 1350
    iget-object v0, v1, Lq8/V9;->f0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 1351
    .line 1352
    move/from16 v12, v65

    .line 1353
    .line 1354
    invoke-static {v0, v12, v2}, Lq8/T1;->b(Lcom/apple/android/music/common/views/CustomTextView;ZLjava/lang/CharSequence;)V

    .line 1355
    .line 1356
    .line 1357
    :cond_4f
    const-wide/16 v2, 0x4020

    .line 1358
    .line 1359
    and-long v2, v57, v2

    .line 1360
    .line 1361
    cmp-long v0, v2, v33

    .line 1362
    .line 1363
    if-eqz v0, :cond_50

    .line 1364
    .line 1365
    iget-object v0, v1, Lq8/V9;->h0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 1366
    .line 1367
    move-object/from16 v2, v64

    .line 1368
    .line 1369
    invoke-static {v0, v2}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 1370
    .line 1371
    .line 1372
    :cond_50
    and-long v2, v57, v19

    .line 1373
    .line 1374
    cmp-long v0, v2, v33

    .line 1375
    .line 1376
    if-eqz v0, :cond_51

    .line 1377
    .line 1378
    iget-object v0, v1, Lq8/V9;->h0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 1379
    .line 1380
    move/from16 v15, v63

    .line 1381
    .line 1382
    invoke-virtual {v0, v15}, Landroid/view/View;->setVisibility(I)V

    .line 1383
    .line 1384
    .line 1385
    :cond_51
    and-long v2, v57, v38

    .line 1386
    .line 1387
    cmp-long v0, v2, v33

    .line 1388
    .line 1389
    if-eqz v0, :cond_52

    .line 1390
    .line 1391
    iget-object v0, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 1392
    .line 1393
    move-object v11, v0

    .line 1394
    check-cast v11, Lq8/w0;

    .line 1395
    .line 1396
    iget-object v12, v1, Lq8/V9;->k0:Lcom/apple/android/music/player/NowPlayingContentView;

    .line 1397
    .line 1398
    const/16 v18, 0x0

    .line 1399
    .line 1400
    const/16 v19, 0x0

    .line 1401
    .line 1402
    const/4 v15, 0x0

    .line 1403
    const/16 v16, 0x0

    .line 1404
    .line 1405
    const/16 v17, 0x0

    .line 1406
    .line 1407
    const/16 v20, 0x0

    .line 1408
    .line 1409
    const/16 v21, 0x0

    .line 1410
    .line 1411
    move-object/from16 v13, v61

    .line 1412
    .line 1413
    invoke-static/range {v11 .. v21}, Lq8/G0;->m(Lq8/w0;Landroid/view/View;Ljava/lang/String;Lcom/apple/android/music/model/CollectionItemView;Lj7/a;Lcom/apple/android/music/i0;[Ljava/lang/String;Ljava/lang/Integer;Lq8/G0$c;FLcom/apple/android/music/model/ArtworkVariantType;)V

    .line 1414
    .line 1415
    .line 1416
    :cond_52
    return-void

    .line 1417
    :catchall_0
    move-exception v0

    .line 1418
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 1419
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
    iget-wide v0, p0, Lq8/Z9;->F0:J

    .line 9
    .line 10
    const-wide/16 v2, 0x4

    .line 11
    .line 12
    or-long/2addr v0, v2

    .line 13
    iput-wide v0, p0, Lq8/Z9;->F0:J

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
    iget-wide v0, p0, Lq8/Z9;->F0:J

    .line 9
    .line 10
    const-wide/16 v2, 0x2

    .line 11
    .line 12
    or-long/2addr v0, v2

    .line 13
    iput-wide v0, p0, Lq8/Z9;->F0:J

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
    iget-wide v0, p0, Lq8/Z9;->F0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x100

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/Z9;->F0:J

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
    iget-wide v0, p0, Lq8/Z9;->F0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x40

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/Z9;->F0:J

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
    iget-wide v0, p0, Lq8/Z9;->F0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x10

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/Z9;->F0:J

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
    iget-wide v0, p0, Lq8/Z9;->F0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x20

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/Z9;->F0:J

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
    iget-wide v0, p0, Lq8/Z9;->F0:J

    .line 9
    .line 10
    const-wide/16 v2, 0x1

    .line 11
    .line 12
    or-long/2addr v0, v2

    .line 13
    iput-wide v0, p0, Lq8/Z9;->F0:J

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
    iget-wide v0, p0, Lq8/Z9;->F0:J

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
    iget-wide v0, p0, Lq8/Z9;->F0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x8

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/Z9;->F0:J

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
    iget-wide v0, p0, Lq8/Z9;->F0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x80

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/Z9;->F0:J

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
    iput-wide v0, p0, Lq8/Z9;->F0:J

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
