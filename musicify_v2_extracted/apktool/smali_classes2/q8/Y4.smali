.class public final Lq8/Y4;
.super Lq8/X4;
.source "MusicApp"

# interfaces
.implements LU8/b$a;


# static fields
.field public static final C0:Landroidx/databinding/ViewDataBinding$f;

.field public static final D0:Landroid/util/SparseIntArray;


# instance fields
.field public final A0:LU8/b;

.field public B0:J

.field public final y0:LU8/b;

.field public final z0:LU8/b;


# direct methods
.method static constructor <clinit>()V
    .locals 5

    .line 1
    new-instance v0, Landroidx/databinding/ViewDataBinding$f;

    .line 2
    .line 3
    const/16 v1, 0x17

    .line 4
    .line 5
    invoke-direct {v0, v1}, Landroidx/databinding/ViewDataBinding$f;-><init>(I)V

    .line 6
    .line 7
    .line 8
    sput-object v0, Lq8/Y4;->C0:Landroidx/databinding/ViewDataBinding$f;

    .line 9
    .line 10
    const-string v1, "bubble_tip_standard"

    .line 11
    .line 12
    filled-new-array {v1, v1}, [Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    const/16 v2, 0x9

    .line 17
    .line 18
    const/16 v3, 0xa

    .line 19
    .line 20
    filled-new-array {v2, v3}, [I

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    const v3, 0x7f0d0152

    .line 25
    .line 26
    .line 27
    filled-new-array {v3, v3}, [I

    .line 28
    .line 29
    .line 30
    move-result-object v3

    .line 31
    const/4 v4, 0x0

    .line 32
    invoke-virtual {v0, v4, v1, v2, v3}, Landroidx/databinding/ViewDataBinding$f;->a(I[Ljava/lang/String;[I[I)V

    .line 33
    .line 34
    .line 35
    const-string v1, "constraint_player_media_controls"

    .line 36
    .line 37
    filled-new-array {v1}, [Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    const/16 v2, 0x8

    .line 42
    .line 43
    filled-new-array {v2}, [I

    .line 44
    .line 45
    .line 46
    move-result-object v2

    .line 47
    const v3, 0x7f0d01e1

    .line 48
    .line 49
    .line 50
    filled-new-array {v3}, [I

    .line 51
    .line 52
    .line 53
    move-result-object v3

    .line 54
    const/4 v4, 0x7

    .line 55
    invoke-virtual {v0, v4, v1, v2, v3}, Landroidx/databinding/ViewDataBinding$f;->a(I[Ljava/lang/String;[I[I)V

    .line 56
    .line 57
    .line 58
    new-instance v0, Landroid/util/SparseIntArray;

    .line 59
    .line 60
    invoke-direct {v0}, Landroid/util/SparseIntArray;-><init>()V

    .line 61
    .line 62
    .line 63
    sput-object v0, Lq8/Y4;->D0:Landroid/util/SparseIntArray;

    .line 64
    .line 65
    const v1, 0x7f0a02ce

    .line 66
    .line 67
    .line 68
    const/16 v2, 0xb

    .line 69
    .line 70
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 71
    .line 72
    .line 73
    const v1, 0x7f0a0b4a

    .line 74
    .line 75
    .line 76
    const/16 v2, 0xc

    .line 77
    .line 78
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 79
    .line 80
    .line 81
    const v1, 0x7f0a0ac7

    .line 82
    .line 83
    .line 84
    const/16 v2, 0xd

    .line 85
    .line 86
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 87
    .line 88
    .line 89
    const v1, 0x7f0a0938

    .line 90
    .line 91
    .line 92
    const/16 v2, 0xe

    .line 93
    .line 94
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 95
    .line 96
    .line 97
    const v1, 0x7f0a0736

    .line 98
    .line 99
    .line 100
    const/16 v2, 0xf

    .line 101
    .line 102
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 103
    .line 104
    .line 105
    const v1, 0x7f0a0aae

    .line 106
    .line 107
    .line 108
    const/16 v2, 0x10

    .line 109
    .line 110
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 111
    .line 112
    .line 113
    const v1, 0x7f0a02bb

    .line 114
    .line 115
    .line 116
    const/16 v2, 0x11

    .line 117
    .line 118
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 119
    .line 120
    .line 121
    const v1, 0x7f0a0b22

    .line 122
    .line 123
    .line 124
    const/16 v2, 0x12

    .line 125
    .line 126
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 127
    .line 128
    .line 129
    const v1, 0x7f0a0b66

    .line 130
    .line 131
    .line 132
    const/16 v2, 0x13

    .line 133
    .line 134
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 135
    .line 136
    .line 137
    const v1, 0x7f0a0b67

    .line 138
    .line 139
    .line 140
    const/16 v2, 0x14

    .line 141
    .line 142
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 143
    .line 144
    .line 145
    const v1, 0x7f0a0843

    .line 146
    .line 147
    .line 148
    const/16 v2, 0x15

    .line 149
    .line 150
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 151
    .line 152
    .line 153
    const v1, 0x7f0a0729

    .line 154
    .line 155
    .line 156
    const/16 v2, 0x16

    .line 157
    .line 158
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 159
    .line 160
    .line 161
    return-void
.end method

.method public constructor <init>(Landroidx/databinding/f;Landroid/view/View;)V
    .locals 28

    .line 1
    move-object/from16 v2, p2

    .line 2
    .line 3
    sget-object v0, Lq8/Y4;->C0:Landroidx/databinding/ViewDataBinding$f;

    .line 4
    .line 5
    sget-object v1, Lq8/Y4;->D0:Landroid/util/SparseIntArray;

    .line 6
    .line 7
    const/16 v3, 0x17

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
    const/16 v5, 0x11

    .line 27
    .line 28
    aget-object v5, v0, v5

    .line 29
    .line 30
    check-cast v5, Landroid/view/View;

    .line 31
    .line 32
    const/16 v6, 0xb

    .line 33
    .line 34
    aget-object v6, v0, v6

    .line 35
    .line 36
    check-cast v6, Landroid/widget/LinearLayout;

    .line 37
    .line 38
    const/4 v6, 0x5

    .line 39
    aget-object v6, v0, v6

    .line 40
    .line 41
    check-cast v6, Landroid/widget/ImageView;

    .line 42
    .line 43
    const/4 v7, 0x6

    .line 44
    aget-object v7, v0, v7

    .line 45
    .line 46
    check-cast v7, Landroid/widget/ImageView;

    .line 47
    .line 48
    const/16 v8, 0x16

    .line 49
    .line 50
    aget-object v8, v0, v8

    .line 51
    .line 52
    check-cast v8, Landroid/widget/FrameLayout;

    .line 53
    .line 54
    const/16 v9, 0xf

    .line 55
    .line 56
    aget-object v9, v0, v9

    .line 57
    .line 58
    check-cast v9, Landroidx/recyclerview/widget/RecyclerView;

    .line 59
    .line 60
    const/4 v10, 0x1

    .line 61
    aget-object v11, v0, v10

    .line 62
    .line 63
    check-cast v11, Lcom/google/android/material/card/MaterialCardView;

    .line 64
    .line 65
    const/4 v12, 0x4

    .line 66
    aget-object v12, v0, v12

    .line 67
    .line 68
    check-cast v12, Lcom/apple/android/music/common/views/CustomTextView;

    .line 69
    .line 70
    const/4 v13, 0x3

    .line 71
    aget-object v14, v0, v13

    .line 72
    .line 73
    check-cast v14, Lcom/apple/android/music/common/views/CustomTextView;

    .line 74
    .line 75
    const/16 v15, 0x15

    .line 76
    .line 77
    aget-object v15, v0, v15

    .line 78
    .line 79
    check-cast v15, Lcom/apple/android/music/common/views/CustomTextView;

    .line 80
    .line 81
    const/16 v16, 0x8

    .line 82
    .line 83
    aget-object v16, v0, v16

    .line 84
    .line 85
    check-cast v16, Lq8/t2;

    .line 86
    .line 87
    const/16 v17, 0xe

    .line 88
    .line 89
    aget-object v17, v0, v17

    .line 90
    .line 91
    check-cast v17, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;

    .line 92
    .line 93
    const/16 v18, 0x10

    .line 94
    .line 95
    aget-object v18, v0, v18

    .line 96
    .line 97
    check-cast v18, Landroidx/constraintlayout/widget/Guideline;

    .line 98
    .line 99
    const/16 v19, 0xd

    .line 100
    .line 101
    aget-object v19, v0, v19

    .line 102
    .line 103
    check-cast v19, Landroid/widget/LinearLayout;

    .line 104
    .line 105
    move-object/from16 v20, v0

    .line 106
    .line 107
    const/4 v0, 0x2

    .line 108
    aget-object v21, v20, v0

    .line 109
    .line 110
    check-cast v21, Lcom/apple/android/music/player/PlayerTransitionImageView;

    .line 111
    .line 112
    const/16 v22, 0xa

    .line 113
    .line 114
    aget-object v22, v20, v22

    .line 115
    .line 116
    check-cast v22, Lq8/T0;

    .line 117
    .line 118
    const/16 v23, 0x12

    .line 119
    .line 120
    aget-object v23, v20, v23

    .line 121
    .line 122
    check-cast v23, Landroid/widget/ImageView;

    .line 123
    .line 124
    const/16 v24, 0x9

    .line 125
    .line 126
    aget-object v24, v20, v24

    .line 127
    .line 128
    check-cast v24, Lq8/T0;

    .line 129
    .line 130
    const/16 v25, 0xc

    .line 131
    .line 132
    aget-object v25, v20, v25

    .line 133
    .line 134
    check-cast v25, Landroid/view/TextureView;

    .line 135
    .line 136
    const/16 v26, 0x13

    .line 137
    .line 138
    aget-object v26, v20, v26

    .line 139
    .line 140
    check-cast v26, Lcom/apple/android/music/common/views/VocalAttenuationControl;

    .line 141
    .line 142
    const/16 v27, 0x14

    .line 143
    .line 144
    aget-object v20, v20, v27

    .line 145
    .line 146
    check-cast v20, Landroid/view/View;

    .line 147
    .line 148
    move-object v0, v4

    .line 149
    move-object v4, v1

    .line 150
    move-object v1, v0

    .line 151
    move-object/from16 v0, p0

    .line 152
    .line 153
    move-object v10, v11

    .line 154
    move-object v11, v12

    .line 155
    move-object v12, v14

    .line 156
    move-object v13, v15

    .line 157
    move-object/from16 v14, v16

    .line 158
    .line 159
    move-object/from16 v15, v17

    .line 160
    .line 161
    move-object/from16 v16, v18

    .line 162
    .line 163
    move-object/from16 v17, v19

    .line 164
    .line 165
    move-object/from16 v18, v21

    .line 166
    .line 167
    move-object/from16 v19, v22

    .line 168
    .line 169
    move-object/from16 v21, v24

    .line 170
    .line 171
    move-object/from16 v22, v25

    .line 172
    .line 173
    move-object/from16 v24, v20

    .line 174
    .line 175
    move-object/from16 v20, v23

    .line 176
    .line 177
    move-object/from16 v23, v26

    .line 178
    .line 179
    invoke-direct/range {v0 .. v24}, Lq8/X4;-><init>(Landroidx/databinding/f;Landroid/view/View;Landroidx/constraintlayout/widget/ConstraintLayout;Landroid/widget/FrameLayout;Landroid/view/View;Landroid/widget/ImageView;Landroid/widget/ImageView;Landroid/widget/FrameLayout;Landroidx/recyclerview/widget/RecyclerView;Lcom/google/android/material/card/MaterialCardView;Lcom/apple/android/music/common/views/CustomTextView;Lcom/apple/android/music/common/views/CustomTextView;Lcom/apple/android/music/common/views/CustomTextView;Lq8/t2;Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;Landroidx/constraintlayout/widget/Guideline;Landroid/widget/LinearLayout;Lcom/apple/android/music/player/PlayerTransitionImageView;Lq8/T0;Landroid/widget/ImageView;Lq8/T0;Landroid/view/TextureView;Lcom/apple/android/music/common/views/VocalAttenuationControl;Landroid/view/View;)V

    .line 180
    .line 181
    .line 182
    const-wide/16 v3, -0x1

    .line 183
    .line 184
    iput-wide v3, v0, Lq8/Y4;->B0:J

    .line 185
    .line 186
    iget-object v1, v0, Lq8/X4;->X:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 187
    .line 188
    const/4 v3, 0x0

    .line 189
    invoke-virtual {v1, v3}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 190
    .line 191
    .line 192
    iget-object v1, v0, Lq8/X4;->Y:Landroid/widget/FrameLayout;

    .line 193
    .line 194
    invoke-virtual {v1, v3}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 195
    .line 196
    .line 197
    iget-object v1, v0, Lq8/X4;->a0:Landroid/widget/ImageView;

    .line 198
    .line 199
    invoke-virtual {v1, v3}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 200
    .line 201
    .line 202
    iget-object v1, v0, Lq8/X4;->b0:Landroid/widget/ImageView;

    .line 203
    .line 204
    invoke-virtual {v1, v3}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 205
    .line 206
    .line 207
    iget-object v1, v0, Lq8/X4;->e0:Lcom/google/android/material/card/MaterialCardView;

    .line 208
    .line 209
    invoke-virtual {v1, v3}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 210
    .line 211
    .line 212
    iget-object v1, v0, Lq8/X4;->f0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 213
    .line 214
    invoke-virtual {v1, v3}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 215
    .line 216
    .line 217
    iget-object v1, v0, Lq8/X4;->g0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 218
    .line 219
    invoke-virtual {v1, v3}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 220
    .line 221
    .line 222
    iget-object v1, v0, Lq8/X4;->i0:Lq8/t2;

    .line 223
    .line 224
    if-eqz v1, :cond_0

    .line 225
    .line 226
    iput-object v0, v1, Landroidx/databinding/ViewDataBinding;->l:Landroidx/databinding/ViewDataBinding;

    .line 227
    .line 228
    :cond_0
    iget-object v1, v0, Lq8/X4;->m0:Lcom/apple/android/music/player/PlayerTransitionImageView;

    .line 229
    .line 230
    invoke-virtual {v1, v3}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 231
    .line 232
    .line 233
    iget-object v1, v0, Lq8/X4;->n0:Lq8/T0;

    .line 234
    .line 235
    if-eqz v1, :cond_1

    .line 236
    .line 237
    iput-object v0, v1, Landroidx/databinding/ViewDataBinding;->l:Landroidx/databinding/ViewDataBinding;

    .line 238
    .line 239
    :cond_1
    iget-object v1, v0, Lq8/X4;->p0:Lq8/T0;

    .line 240
    .line 241
    if-eqz v1, :cond_2

    .line 242
    .line 243
    iput-object v0, v1, Landroidx/databinding/ViewDataBinding;->l:Landroidx/databinding/ViewDataBinding;

    .line 244
    .line 245
    :cond_2
    const v1, 0x7f0a02dc

    .line 246
    .line 247
    .line 248
    invoke-virtual {v2, v1, v0}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 249
    .line 250
    .line 251
    new-instance v1, LU8/b;

    .line 252
    .line 253
    const/4 v2, 0x2

    .line 254
    invoke-direct {v1, v0, v2}, LU8/b;-><init>(LU8/b$a;I)V

    .line 255
    .line 256
    .line 257
    iput-object v1, v0, Lq8/Y4;->y0:LU8/b;

    .line 258
    .line 259
    new-instance v1, LU8/b;

    .line 260
    .line 261
    const/4 v2, 0x3

    .line 262
    invoke-direct {v1, v0, v2}, LU8/b;-><init>(LU8/b$a;I)V

    .line 263
    .line 264
    .line 265
    iput-object v1, v0, Lq8/Y4;->z0:LU8/b;

    .line 266
    .line 267
    new-instance v1, LU8/b;

    .line 268
    .line 269
    const/4 v2, 0x1

    .line 270
    invoke-direct {v1, v0, v2}, LU8/b;-><init>(LU8/b$a;I)V

    .line 271
    .line 272
    .line 273
    iput-object v1, v0, Lq8/Y4;->A0:LU8/b;

    .line 274
    .line 275
    invoke-virtual {v0}, Lq8/Y4;->x()V

    .line 276
    .line 277
    .line 278
    return-void
.end method


# virtual methods
.method public final S(IILjava/lang/Object;)Z
    .locals 3

    .line 1
    const/4 v0, 0x1

    .line 2
    if-eqz p1, :cond_8

    .line 3
    .line 4
    if-eq p1, v0, :cond_7

    .line 5
    .line 6
    const/4 v1, 0x2

    .line 7
    if-eq p1, v1, :cond_3

    .line 8
    .line 9
    const/4 v1, 0x3

    .line 10
    if-eq p1, v1, :cond_2

    .line 11
    .line 12
    const/4 v1, 0x4

    .line 13
    if-eq p1, v1, :cond_1

    .line 14
    .line 15
    const/4 v1, 0x5

    .line 16
    if-eq p1, v1, :cond_0

    .line 17
    .line 18
    goto/16 :goto_0

    .line 19
    .line 20
    :cond_0
    check-cast p3, Lq8/t2;

    .line 21
    .line 22
    if-nez p2, :cond_9

    .line 23
    .line 24
    monitor-enter p0

    .line 25
    :try_start_0
    iget-wide p1, p0, Lq8/Y4;->B0:J

    .line 26
    .line 27
    const-wide/16 v1, 0x20

    .line 28
    .line 29
    or-long/2addr p1, v1

    .line 30
    iput-wide p1, p0, Lq8/Y4;->B0:J

    .line 31
    .line 32
    monitor-exit p0

    .line 33
    return v0

    .line 34
    :catchall_0
    move-exception p1

    .line 35
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 36
    throw p1

    .line 37
    :cond_1
    check-cast p3, Lcom/apple/android/music/model/CollectionItemView;

    .line 38
    .line 39
    if-nez p2, :cond_9

    .line 40
    .line 41
    monitor-enter p0

    .line 42
    :try_start_1
    iget-wide p1, p0, Lq8/Y4;->B0:J

    .line 43
    .line 44
    const-wide/16 v1, 0x10

    .line 45
    .line 46
    or-long/2addr p1, v1

    .line 47
    iput-wide p1, p0, Lq8/Y4;->B0:J

    .line 48
    .line 49
    monitor-exit p0

    .line 50
    return v0

    .line 51
    :catchall_1
    move-exception p1

    .line 52
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 53
    throw p1

    .line 54
    :cond_2
    check-cast p3, Lq8/T0;

    .line 55
    .line 56
    if-nez p2, :cond_9

    .line 57
    .line 58
    monitor-enter p0

    .line 59
    :try_start_2
    iget-wide p1, p0, Lq8/Y4;->B0:J

    .line 60
    .line 61
    const-wide/16 v1, 0x8

    .line 62
    .line 63
    or-long/2addr p1, v1

    .line 64
    iput-wide p1, p0, Lq8/Y4;->B0:J

    .line 65
    .line 66
    monitor-exit p0

    .line 67
    return v0

    .line 68
    :catchall_2
    move-exception p1

    .line 69
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 70
    throw p1

    .line 71
    :cond_3
    check-cast p3, Lcom/apple/android/music/model/PlaybackItem;

    .line 72
    .line 73
    if-nez p2, :cond_4

    .line 74
    .line 75
    monitor-enter p0

    .line 76
    :try_start_3
    iget-wide p1, p0, Lq8/Y4;->B0:J

    .line 77
    .line 78
    const-wide/16 v1, 0x4

    .line 79
    .line 80
    or-long/2addr p1, v1

    .line 81
    iput-wide p1, p0, Lq8/Y4;->B0:J

    .line 82
    .line 83
    monitor-exit p0

    .line 84
    return v0

    .line 85
    :catchall_3
    move-exception p1

    .line 86
    monitor-exit p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_3

    .line 87
    throw p1

    .line 88
    :cond_4
    const/16 p1, 0x1b9

    .line 89
    .line 90
    if-ne p2, p1, :cond_5

    .line 91
    .line 92
    monitor-enter p0

    .line 93
    :try_start_4
    iget-wide p1, p0, Lq8/Y4;->B0:J

    .line 94
    .line 95
    const-wide/16 v1, 0x100

    .line 96
    .line 97
    or-long/2addr p1, v1

    .line 98
    iput-wide p1, p0, Lq8/Y4;->B0:J

    .line 99
    .line 100
    monitor-exit p0

    .line 101
    return v0

    .line 102
    :catchall_4
    move-exception p1

    .line 103
    monitor-exit p0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_4

    .line 104
    throw p1

    .line 105
    :cond_5
    const/16 p1, 0x89

    .line 106
    .line 107
    if-ne p2, p1, :cond_6

    .line 108
    .line 109
    monitor-enter p0

    .line 110
    :try_start_5
    iget-wide p1, p0, Lq8/Y4;->B0:J

    .line 111
    .line 112
    const-wide/16 v1, 0x200

    .line 113
    .line 114
    or-long/2addr p1, v1

    .line 115
    iput-wide p1, p0, Lq8/Y4;->B0:J

    .line 116
    .line 117
    monitor-exit p0

    .line 118
    return v0

    .line 119
    :catchall_5
    move-exception p1

    .line 120
    monitor-exit p0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_5

    .line 121
    throw p1

    .line 122
    :cond_6
    const/16 p1, 0x10f

    .line 123
    .line 124
    if-ne p2, p1, :cond_9

    .line 125
    .line 126
    monitor-enter p0

    .line 127
    :try_start_6
    iget-wide p1, p0, Lq8/Y4;->B0:J

    .line 128
    .line 129
    const-wide/16 v1, 0x400

    .line 130
    .line 131
    or-long/2addr p1, v1

    .line 132
    iput-wide p1, p0, Lq8/Y4;->B0:J

    .line 133
    .line 134
    monitor-exit p0

    .line 135
    return v0

    .line 136
    :catchall_6
    move-exception p1

    .line 137
    monitor-exit p0
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_6

    .line 138
    throw p1

    .line 139
    :cond_7
    check-cast p3, Lq8/T0;

    .line 140
    .line 141
    if-nez p2, :cond_9

    .line 142
    .line 143
    monitor-enter p0

    .line 144
    :try_start_7
    iget-wide p1, p0, Lq8/Y4;->B0:J

    .line 145
    .line 146
    const-wide/16 v1, 0x2

    .line 147
    .line 148
    or-long/2addr p1, v1

    .line 149
    iput-wide p1, p0, Lq8/Y4;->B0:J

    .line 150
    .line 151
    monitor-exit p0

    .line 152
    return v0

    .line 153
    :catchall_7
    move-exception p1

    .line 154
    monitor-exit p0
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_7

    .line 155
    throw p1

    .line 156
    :cond_8
    check-cast p3, Lcom/apple/android/music/player/Y0;

    .line 157
    .line 158
    if-nez p2, :cond_9

    .line 159
    .line 160
    monitor-enter p0

    .line 161
    :try_start_8
    iget-wide p1, p0, Lq8/Y4;->B0:J

    .line 162
    .line 163
    const-wide/16 v1, 0x1

    .line 164
    .line 165
    or-long/2addr p1, v1

    .line 166
    iput-wide p1, p0, Lq8/Y4;->B0:J

    .line 167
    .line 168
    monitor-exit p0

    .line 169
    return v0

    .line 170
    :catchall_8
    move-exception p1

    .line 171
    monitor-exit p0
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_8

    .line 172
    throw p1

    .line 173
    :cond_9
    :goto_0
    const/4 p0, 0x0

    .line 174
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
    iget-object p1, p0, Lq8/X4;->t0:Lcom/apple/android/music/player/e1;

    .line 14
    .line 15
    iget-object p2, p0, Lq8/X4;->v0:Lcom/apple/android/music/model/CollectionItemView;

    .line 16
    .line 17
    iget-object p0, p0, Lq8/X4;->u0:Lcom/apple/android/music/model/PlaybackItem;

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
    iget-object p1, p0, Lq8/X4;->t0:Lcom/apple/android/music/player/e1;

    .line 30
    .line 31
    iget-object p0, p0, Lq8/X4;->u0:Lcom/apple/android/music/model/PlaybackItem;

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
    iget-object v0, p0, Lq8/X4;->t0:Lcom/apple/android/music/player/e1;

    .line 44
    .line 45
    iget-object v2, p0, Lq8/X4;->v0:Lcom/apple/android/music/model/CollectionItemView;

    .line 46
    .line 47
    move-object p2, v1

    .line 48
    iget-object v1, p0, Lq8/X4;->u0:Lcom/apple/android/music/model/PlaybackItem;

    .line 49
    .line 50
    iget-object v3, p0, Lq8/X4;->x0:Ljava/lang/String;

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
    invoke-virtual {p0, p2}, Lq8/Y4;->r0(Lcom/apple/android/music/player/Y0;)V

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
    invoke-virtual {p0, p2}, Lq8/Y4;->p0(Lcom/apple/android/music/model/PlaybackItem;)V

    .line 19
    .line 20
    .line 21
    return v1

    .line 22
    :cond_1
    const/16 v0, 0x5b

    .line 23
    .line 24
    if-ne v0, p1, :cond_2

    .line 25
    .line 26
    check-cast p2, Lcom/apple/android/music/model/CollectionItemView;

    .line 27
    .line 28
    invoke-virtual {p0, p2}, Lq8/Y4;->o0(Lcom/apple/android/music/model/CollectionItemView;)V

    .line 29
    .line 30
    .line 31
    return v1

    .line 32
    :cond_2
    const/16 v0, 0x5f

    .line 33
    .line 34
    if-ne v0, p1, :cond_3

    .line 35
    .line 36
    check-cast p2, Lcom/apple/android/music/player/e1;

    .line 37
    .line 38
    invoke-virtual {p0, p2}, Lq8/Y4;->q0(Lcom/apple/android/music/player/e1;)V

    .line 39
    .line 40
    .line 41
    return v1

    .line 42
    :cond_3
    const/16 v0, 0x15

    .line 43
    .line 44
    if-ne v0, p1, :cond_4

    .line 45
    .line 46
    check-cast p2, Ljava/lang/String;

    .line 47
    .line 48
    invoke-virtual {p0, p2}, Lq8/Y4;->setArtistId(Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    return v1

    .line 52
    :cond_4
    const/4 p0, 0x0

    .line 53
    return p0
.end method

.method public final l()V
    .locals 32

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v2, v1, Lq8/Y4;->B0:J

    .line 5
    .line 6
    const-wide/16 v4, 0x0

    .line 7
    .line 8
    iput-wide v4, v1, Lq8/Y4;->B0:J

    .line 9
    .line 10
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    iget-object v0, v1, Lq8/X4;->w0:Lcom/apple/android/music/player/Y0;

    .line 12
    .line 13
    iget-object v6, v1, Lq8/X4;->u0:Lcom/apple/android/music/model/PlaybackItem;

    .line 14
    .line 15
    iget-object v7, v1, Lq8/X4;->v0:Lcom/apple/android/music/model/CollectionItemView;

    .line 16
    .line 17
    iget-object v8, v1, Lq8/X4;->t0:Lcom/apple/android/music/player/e1;

    .line 18
    .line 19
    const-wide/16 v9, 0xf04

    .line 20
    .line 21
    and-long/2addr v9, v2

    .line 22
    cmp-long v9, v9, v4

    .line 23
    .line 24
    const v14, 0x7f0700e6

    .line 25
    .line 26
    .line 27
    const-wide/16 v15, 0x804

    .line 28
    .line 29
    move-wide/from16 v17, v4

    .line 30
    .line 31
    const/16 v20, 0x0

    .line 32
    .line 33
    if-eqz v9, :cond_11

    .line 34
    .line 35
    and-long v21, v2, v15

    .line 36
    .line 37
    cmp-long v9, v21, v17

    .line 38
    .line 39
    if-eqz v9, :cond_7

    .line 40
    .line 41
    if-eqz v6, :cond_0

    .line 42
    .line 43
    invoke-interface {v6}, Lcom/apple/android/music/model/PlaybackItem;->getArtistName()Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v20

    .line 47
    invoke-interface {v6}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 48
    .line 49
    .line 50
    move-result v21

    .line 51
    invoke-interface {v6}, Lcom/apple/android/music/model/CollectionItemView;->getArtworkBGColor()Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v22

    .line 55
    goto :goto_0

    .line 56
    :cond_0
    const/16 v20, 0x0

    .line 57
    .line 58
    const/16 v21, 0x0

    .line 59
    .line 60
    const/16 v22, 0x0

    .line 61
    .line 62
    :goto_0
    invoke-static/range {v21 .. v21}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 63
    .line 64
    .line 65
    move-result-object v21

    .line 66
    invoke-static/range {v21 .. v21}, Lcom/apple/android/music/collection/mediaapi/controller/b$c;->a(Ljava/lang/Integer;)Z

    .line 67
    .line 68
    .line 69
    move-result v21

    .line 70
    const-wide/16 v23, 0xc04

    .line 71
    .line 72
    invoke-static/range {v22 .. v22}, Lcom/apple/android/music/utils/F;->o(Ljava/lang/String;)I

    .line 73
    .line 74
    .line 75
    move-result v10

    .line 76
    if-eqz v9, :cond_2

    .line 77
    .line 78
    if-eqz v21, :cond_1

    .line 79
    .line 80
    const-wide/32 v25, 0x802000

    .line 81
    .line 82
    .line 83
    :goto_1
    or-long v2, v2, v25

    .line 84
    .line 85
    goto :goto_2

    .line 86
    :cond_1
    const-wide/32 v25, 0x401000

    .line 87
    .line 88
    .line 89
    goto :goto_1

    .line 90
    :cond_2
    :goto_2
    if-eqz v21, :cond_3

    .line 91
    .line 92
    const/4 v9, 0x0

    .line 93
    goto :goto_3

    .line 94
    :cond_3
    const/16 v9, 0x8

    .line 95
    .line 96
    :goto_3
    if-eqz v21, :cond_4

    .line 97
    .line 98
    iget-object v11, v1, Lq8/X4;->b0:Landroid/widget/ImageView;

    .line 99
    .line 100
    invoke-virtual {v11}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 101
    .line 102
    .line 103
    move-result-object v11

    .line 104
    const-wide/16 v21, 0xb04

    .line 105
    .line 106
    const v12, 0x7f070616

    .line 107
    .line 108
    .line 109
    invoke-virtual {v11, v12}, Landroid/content/res/Resources;->getDimension(I)F

    .line 110
    .line 111
    .line 112
    move-result v11

    .line 113
    goto :goto_4

    .line 114
    :cond_4
    const-wide/16 v21, 0xb04

    .line 115
    .line 116
    iget-object v11, v1, Lq8/X4;->b0:Landroid/widget/ImageView;

    .line 117
    .line 118
    invoke-virtual {v11}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 119
    .line 120
    .line 121
    move-result-object v11

    .line 122
    invoke-virtual {v11, v14}, Landroid/content/res/Resources;->getDimension(I)F

    .line 123
    .line 124
    .line 125
    move-result v11

    .line 126
    :goto_4
    const/4 v12, -0x1

    .line 127
    if-eq v10, v12, :cond_5

    .line 128
    .line 129
    const/4 v12, 0x1

    .line 130
    goto :goto_5

    .line 131
    :cond_5
    const/4 v12, 0x0

    .line 132
    :goto_5
    and-long v25, v2, v15

    .line 133
    .line 134
    cmp-long v13, v25, v17

    .line 135
    .line 136
    if-eqz v13, :cond_8

    .line 137
    .line 138
    if-eqz v12, :cond_6

    .line 139
    .line 140
    const-wide/32 v25, 0x208000

    .line 141
    .line 142
    .line 143
    :goto_6
    or-long v2, v2, v25

    .line 144
    .line 145
    goto :goto_7

    .line 146
    :cond_6
    const-wide/32 v25, 0x104000

    .line 147
    .line 148
    .line 149
    goto :goto_6

    .line 150
    :cond_7
    const-wide/16 v21, 0xb04

    .line 151
    .line 152
    const-wide/16 v23, 0xc04

    .line 153
    .line 154
    move/from16 v11, v20

    .line 155
    .line 156
    const/4 v9, 0x0

    .line 157
    const/4 v10, 0x0

    .line 158
    const/4 v12, 0x0

    .line 159
    const/16 v20, 0x0

    .line 160
    .line 161
    :cond_8
    :goto_7
    and-long v25, v2, v21

    .line 162
    .line 163
    cmp-long v13, v25, v17

    .line 164
    .line 165
    if-eqz v13, :cond_9

    .line 166
    .line 167
    if-eqz v6, :cond_9

    .line 168
    .line 169
    invoke-interface {v6}, Lcom/apple/android/music/model/CollectionItemView;->isExplicit()Z

    .line 170
    .line 171
    .line 172
    move-result v13

    .line 173
    invoke-interface {v6}, Lcom/apple/android/music/model/CollectionItemView;->getTitle()Ljava/lang/String;

    .line 174
    .line 175
    .line 176
    move-result-object v25

    .line 177
    goto :goto_8

    .line 178
    :cond_9
    const/4 v13, 0x0

    .line 179
    const/16 v25, 0x0

    .line 180
    .line 181
    :goto_8
    and-long v26, v2, v23

    .line 182
    .line 183
    cmp-long v26, v26, v17

    .line 184
    .line 185
    if-eqz v26, :cond_10

    .line 186
    .line 187
    if-eqz v6, :cond_a

    .line 188
    .line 189
    invoke-interface {v6}, Lcom/apple/android/music/model/CollectionItemView;->getLikeState()I

    .line 190
    .line 191
    .line 192
    move-result v19

    .line 193
    move-wide/from16 v27, v15

    .line 194
    .line 195
    move/from16 v15, v19

    .line 196
    .line 197
    goto :goto_9

    .line 198
    :cond_a
    move-wide/from16 v27, v15

    .line 199
    .line 200
    const/4 v15, 0x0

    .line 201
    :goto_9
    const/4 v4, 0x2

    .line 202
    if-ne v15, v4, :cond_b

    .line 203
    .line 204
    const/4 v4, 0x1

    .line 205
    goto :goto_a

    .line 206
    :cond_b
    const/4 v4, 0x0

    .line 207
    :goto_a
    if-eqz v26, :cond_d

    .line 208
    .line 209
    if-eqz v4, :cond_c

    .line 210
    .line 211
    const-wide/32 v29, 0xa0000

    .line 212
    .line 213
    .line 214
    :goto_b
    or-long v2, v2, v29

    .line 215
    .line 216
    goto :goto_c

    .line 217
    :cond_c
    const-wide/32 v29, 0x50000

    .line 218
    .line 219
    .line 220
    goto :goto_b

    .line 221
    :cond_d
    :goto_c
    if-eqz v4, :cond_e

    .line 222
    .line 223
    iget-object v15, v1, Lq8/X4;->a0:Landroid/widget/ImageView;

    .line 224
    .line 225
    invoke-virtual {v15}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 226
    .line 227
    .line 228
    move-result-object v15

    .line 229
    const v14, 0x7f0805f8

    .line 230
    .line 231
    .line 232
    invoke-static {v15, v14}, LBj/a;->f(Landroid/content/Context;I)Landroid/graphics/drawable/Drawable;

    .line 233
    .line 234
    .line 235
    move-result-object v14

    .line 236
    goto :goto_d

    .line 237
    :cond_e
    iget-object v14, v1, Lq8/X4;->a0:Landroid/widget/ImageView;

    .line 238
    .line 239
    invoke-virtual {v14}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 240
    .line 241
    .line 242
    move-result-object v14

    .line 243
    const v15, 0x7f0805f7

    .line 244
    .line 245
    .line 246
    invoke-static {v14, v15}, LBj/a;->f(Landroid/content/Context;I)Landroid/graphics/drawable/Drawable;

    .line 247
    .line 248
    .line 249
    move-result-object v14

    .line 250
    :goto_d
    if-eqz v4, :cond_f

    .line 251
    .line 252
    iget-object v4, v1, Lq8/X4;->a0:Landroid/widget/ImageView;

    .line 253
    .line 254
    invoke-virtual {v4}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 255
    .line 256
    .line 257
    move-result-object v4

    .line 258
    const v15, 0x7f140b6e

    .line 259
    .line 260
    .line 261
    :goto_e
    invoke-virtual {v4, v15}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 262
    .line 263
    .line 264
    move-result-object v4

    .line 265
    goto :goto_f

    .line 266
    :cond_f
    iget-object v4, v1, Lq8/X4;->a0:Landroid/widget/ImageView;

    .line 267
    .line 268
    invoke-virtual {v4}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 269
    .line 270
    .line 271
    move-result-object v4

    .line 272
    const v15, 0x7f140558

    .line 273
    .line 274
    .line 275
    goto :goto_e

    .line 276
    :goto_f
    move/from16 v31, v11

    .line 277
    .line 278
    move v15, v13

    .line 279
    move v11, v9

    .line 280
    move v13, v12

    .line 281
    move-object/from16 v9, v25

    .line 282
    .line 283
    move v12, v10

    .line 284
    move-object v10, v4

    .line 285
    move-object/from16 v4, v20

    .line 286
    .line 287
    goto :goto_10

    .line 288
    :cond_10
    move-wide/from16 v27, v15

    .line 289
    .line 290
    move/from16 v31, v11

    .line 291
    .line 292
    move v15, v13

    .line 293
    move-object/from16 v4, v20

    .line 294
    .line 295
    const/4 v14, 0x0

    .line 296
    move v11, v9

    .line 297
    move v13, v12

    .line 298
    move-object/from16 v9, v25

    .line 299
    .line 300
    move v12, v10

    .line 301
    const/4 v10, 0x0

    .line 302
    goto :goto_10

    .line 303
    :cond_11
    move-wide/from16 v27, v15

    .line 304
    .line 305
    const-wide/16 v21, 0xb04

    .line 306
    .line 307
    const-wide/16 v23, 0xc04

    .line 308
    .line 309
    move/from16 v31, v20

    .line 310
    .line 311
    const/4 v4, 0x0

    .line 312
    const/4 v9, 0x0

    .line 313
    const/4 v10, 0x0

    .line 314
    const/4 v11, 0x0

    .line 315
    const/4 v12, 0x0

    .line 316
    const/4 v13, 0x0

    .line 317
    const/4 v14, 0x0

    .line 318
    const/4 v15, 0x0

    .line 319
    :goto_10
    const-wide/16 v19, 0x810

    .line 320
    .line 321
    and-long v19, v2, v19

    .line 322
    .line 323
    cmp-long v19, v19, v17

    .line 324
    .line 325
    const-wide/16 v29, 0x840

    .line 326
    .line 327
    and-long v29, v2, v29

    .line 328
    .line 329
    cmp-long v20, v29, v17

    .line 330
    .line 331
    and-long v27, v2, v27

    .line 332
    .line 333
    cmp-long v25, v27, v17

    .line 334
    .line 335
    if-eqz v25, :cond_14

    .line 336
    .line 337
    const v5, 0x7f06002e

    .line 338
    .line 339
    .line 340
    move-wide/from16 v28, v2

    .line 341
    .line 342
    if-eqz v13, :cond_12

    .line 343
    .line 344
    move v2, v12

    .line 345
    goto :goto_11

    .line 346
    :cond_12
    iget-object v2, v1, Lq8/X4;->m0:Lcom/apple/android/music/player/PlayerTransitionImageView;

    .line 347
    .line 348
    invoke-static {v2, v5}, Landroidx/databinding/ViewDataBinding;->p(Landroid/view/View;I)I

    .line 349
    .line 350
    .line 351
    move-result v2

    .line 352
    :goto_11
    if-eqz v13, :cond_13

    .line 353
    .line 354
    goto :goto_12

    .line 355
    :cond_13
    iget-object v3, v1, Lq8/X4;->e0:Lcom/google/android/material/card/MaterialCardView;

    .line 356
    .line 357
    invoke-static {v3, v5}, Landroidx/databinding/ViewDataBinding;->p(Landroid/view/View;I)I

    .line 358
    .line 359
    .line 360
    move-result v12

    .line 361
    goto :goto_12

    .line 362
    :cond_14
    move-wide/from16 v28, v2

    .line 363
    .line 364
    const/4 v2, 0x0

    .line 365
    const/4 v12, 0x0

    .line 366
    :goto_12
    and-long v23, v28, v23

    .line 367
    .line 368
    cmp-long v3, v23, v17

    .line 369
    .line 370
    if-eqz v3, :cond_16

    .line 371
    .line 372
    sget v3, Landroidx/databinding/ViewDataBinding;->L:I

    .line 373
    .line 374
    const/4 v5, 0x4

    .line 375
    if-lt v3, v5, :cond_15

    .line 376
    .line 377
    iget-object v3, v1, Lq8/X4;->a0:Landroid/widget/ImageView;

    .line 378
    .line 379
    invoke-virtual {v3, v10}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 380
    .line 381
    .line 382
    :cond_15
    iget-object v3, v1, Lq8/X4;->a0:Landroid/widget/ImageView;

    .line 383
    .line 384
    invoke-virtual {v3, v14}, Landroid/widget/ImageView;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 385
    .line 386
    .line 387
    :cond_16
    const-wide/16 v13, 0x800

    .line 388
    .line 389
    and-long v13, v28, v13

    .line 390
    .line 391
    cmp-long v3, v13, v17

    .line 392
    .line 393
    if-eqz v3, :cond_17

    .line 394
    .line 395
    iget-object v3, v1, Lq8/X4;->a0:Landroid/widget/ImageView;

    .line 396
    .line 397
    iget-object v5, v1, Lq8/Y4;->y0:LU8/b;

    .line 398
    .line 399
    invoke-virtual {v3, v5}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 400
    .line 401
    .line 402
    iget-object v3, v1, Lq8/X4;->b0:Landroid/widget/ImageView;

    .line 403
    .line 404
    iget-object v5, v1, Lq8/Y4;->z0:LU8/b;

    .line 405
    .line 406
    invoke-virtual {v3, v5}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 407
    .line 408
    .line 409
    iget-object v3, v1, Lq8/X4;->f0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 410
    .line 411
    iget-object v5, v1, Lq8/Y4;->A0:LU8/b;

    .line 412
    .line 413
    invoke-virtual {v3, v5}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 414
    .line 415
    .line 416
    iget-object v3, v1, Lq8/X4;->m0:Lcom/apple/android/music/player/PlayerTransitionImageView;

    .line 417
    .line 418
    const/4 v5, 0x0

    .line 419
    invoke-virtual {v3, v5}, Lcom/apple/android/music/common/CustomImageView;->setDefaultBackgroundVisible(Z)V

    .line 420
    .line 421
    .line 422
    iget-object v3, v1, Lq8/X4;->n0:Lq8/T0;

    .line 423
    .line 424
    iget-object v5, v1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 425
    .line 426
    invoke-virtual {v5}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 427
    .line 428
    .line 429
    move-result-object v5

    .line 430
    const v10, 0x7f0700e6

    .line 431
    .line 432
    .line 433
    invoke-virtual {v5, v10}, Landroid/content/res/Resources;->getDimension(I)F

    .line 434
    .line 435
    .line 436
    move-result v5

    .line 437
    invoke-virtual {v3, v5}, Lq8/T0;->o0(F)V

    .line 438
    .line 439
    .line 440
    iget-object v3, v1, Lq8/X4;->n0:Lq8/T0;

    .line 441
    .line 442
    iget-object v5, v1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 443
    .line 444
    invoke-virtual {v5}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 445
    .line 446
    .line 447
    move-result-object v5

    .line 448
    const v10, 0x7f0705e8

    .line 449
    .line 450
    .line 451
    invoke-virtual {v5, v10}, Landroid/content/res/Resources;->getDimension(I)F

    .line 452
    .line 453
    .line 454
    move-result v5

    .line 455
    invoke-virtual {v3, v5}, Lq8/T0;->v0(F)V

    .line 456
    .line 457
    .line 458
    iget-object v3, v1, Lq8/X4;->n0:Lq8/T0;

    .line 459
    .line 460
    const/high16 v5, -0x40800000    # -1.0f

    .line 461
    .line 462
    invoke-virtual {v3, v5}, Lq8/T0;->u0(F)V

    .line 463
    .line 464
    .line 465
    iget-object v3, v1, Lq8/X4;->n0:Lq8/T0;

    .line 466
    .line 467
    const/4 v13, 0x1

    .line 468
    invoke-virtual {v3, v13}, Lq8/T0;->A0(Z)V

    .line 469
    .line 470
    .line 471
    iget-object v3, v1, Lq8/X4;->n0:Lq8/T0;

    .line 472
    .line 473
    iget-object v13, v1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 474
    .line 475
    invoke-virtual {v13}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 476
    .line 477
    .line 478
    move-result-object v13

    .line 479
    const v14, 0x7f14027e

    .line 480
    .line 481
    .line 482
    invoke-virtual {v13, v14}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 483
    .line 484
    .line 485
    move-result-object v13

    .line 486
    invoke-virtual {v3, v13}, Lq8/T0;->setTitle(Ljava/lang/String;)V

    .line 487
    .line 488
    .line 489
    iget-object v3, v1, Lq8/X4;->n0:Lq8/T0;

    .line 490
    .line 491
    iget-object v13, v1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 492
    .line 493
    invoke-virtual {v13}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 494
    .line 495
    .line 496
    move-result-object v13

    .line 497
    const v14, 0x7f14027d

    .line 498
    .line 499
    .line 500
    invoke-virtual {v13, v14}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 501
    .line 502
    .line 503
    move-result-object v13

    .line 504
    invoke-virtual {v3, v13}, Lq8/T0;->w0(Ljava/lang/String;)V

    .line 505
    .line 506
    .line 507
    iget-object v3, v1, Lq8/X4;->p0:Lq8/T0;

    .line 508
    .line 509
    iget-object v13, v1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 510
    .line 511
    invoke-virtual {v13}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 512
    .line 513
    .line 514
    move-result-object v13

    .line 515
    const v14, 0x7f0700e6

    .line 516
    .line 517
    .line 518
    invoke-virtual {v13, v14}, Landroid/content/res/Resources;->getDimension(I)F

    .line 519
    .line 520
    .line 521
    move-result v13

    .line 522
    invoke-virtual {v3, v13}, Lq8/T0;->o0(F)V

    .line 523
    .line 524
    .line 525
    iget-object v3, v1, Lq8/X4;->p0:Lq8/T0;

    .line 526
    .line 527
    iget-object v13, v1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 528
    .line 529
    invoke-virtual {v13}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 530
    .line 531
    .line 532
    move-result-object v13

    .line 533
    invoke-virtual {v13, v10}, Landroid/content/res/Resources;->getDimension(I)F

    .line 534
    .line 535
    .line 536
    move-result v10

    .line 537
    invoke-virtual {v3, v10}, Lq8/T0;->v0(F)V

    .line 538
    .line 539
    .line 540
    iget-object v3, v1, Lq8/X4;->p0:Lq8/T0;

    .line 541
    .line 542
    invoke-virtual {v3, v5}, Lq8/T0;->u0(F)V

    .line 543
    .line 544
    .line 545
    iget-object v3, v1, Lq8/X4;->p0:Lq8/T0;

    .line 546
    .line 547
    const/4 v13, 0x1

    .line 548
    invoke-virtual {v3, v13}, Lq8/T0;->A0(Z)V

    .line 549
    .line 550
    .line 551
    iget-object v3, v1, Lq8/X4;->p0:Lq8/T0;

    .line 552
    .line 553
    iget-object v5, v1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 554
    .line 555
    invoke-virtual {v5}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 556
    .line 557
    .line 558
    move-result-object v5

    .line 559
    const v10, 0x7f0705f9

    .line 560
    .line 561
    .line 562
    invoke-virtual {v5, v10}, Landroid/content/res/Resources;->getDimension(I)F

    .line 563
    .line 564
    .line 565
    move-result v5

    .line 566
    invoke-virtual {v3, v5}, Lq8/T0;->s0(F)V

    .line 567
    .line 568
    .line 569
    iget-object v3, v1, Lq8/X4;->p0:Lq8/T0;

    .line 570
    .line 571
    iget-object v5, v1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 572
    .line 573
    invoke-virtual {v5}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 574
    .line 575
    .line 576
    move-result-object v5

    .line 577
    const v10, 0x7f0705f8

    .line 578
    .line 579
    .line 580
    invoke-virtual {v5, v10}, Landroid/content/res/Resources;->getDimension(I)F

    .line 581
    .line 582
    .line 583
    move-result v5

    .line 584
    invoke-virtual {v3, v5}, Lq8/T0;->p0(F)V

    .line 585
    .line 586
    .line 587
    iget-object v3, v1, Lq8/X4;->p0:Lq8/T0;

    .line 588
    .line 589
    iget-object v5, v1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 590
    .line 591
    invoke-virtual {v5}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 592
    .line 593
    .line 594
    move-result-object v5

    .line 595
    const v10, 0x7f0804e6

    .line 596
    .line 597
    .line 598
    invoke-static {v5, v10}, LBj/a;->f(Landroid/content/Context;I)Landroid/graphics/drawable/Drawable;

    .line 599
    .line 600
    .line 601
    move-result-object v5

    .line 602
    invoke-virtual {v3, v5}, Lq8/T0;->q0(Landroid/graphics/drawable/Drawable;)V

    .line 603
    .line 604
    .line 605
    iget-object v3, v1, Lq8/X4;->p0:Lq8/T0;

    .line 606
    .line 607
    iget-object v5, v1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 608
    .line 609
    invoke-virtual {v5}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 610
    .line 611
    .line 612
    move-result-object v5

    .line 613
    const v10, 0x7f140282

    .line 614
    .line 615
    .line 616
    invoke-virtual {v5, v10}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 617
    .line 618
    .line 619
    move-result-object v5

    .line 620
    invoke-virtual {v3, v5}, Lq8/T0;->setTitle(Ljava/lang/String;)V

    .line 621
    .line 622
    .line 623
    iget-object v3, v1, Lq8/X4;->p0:Lq8/T0;

    .line 624
    .line 625
    iget-object v5, v1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 626
    .line 627
    invoke-virtual {v5}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 628
    .line 629
    .line 630
    move-result-object v5

    .line 631
    const v10, 0x7f140281

    .line 632
    .line 633
    .line 634
    invoke-virtual {v5, v10}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 635
    .line 636
    .line 637
    move-result-object v5

    .line 638
    invoke-virtual {v3, v5}, Lq8/T0;->w0(Ljava/lang/String;)V

    .line 639
    .line 640
    .line 641
    :cond_17
    if-eqz v25, :cond_18

    .line 642
    .line 643
    iget-object v3, v1, Lq8/X4;->a0:Landroid/widget/ImageView;

    .line 644
    .line 645
    invoke-virtual {v3, v11}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 646
    .line 647
    .line 648
    iget-object v3, v1, Lq8/X4;->b0:Landroid/widget/ImageView;

    .line 649
    .line 650
    move/from16 v11, v31

    .line 651
    .line 652
    invoke-static {v3, v11}, LI2/f;->e(Landroid/view/View;F)V

    .line 653
    .line 654
    .line 655
    iget-object v3, v1, Lq8/X4;->e0:Lcom/google/android/material/card/MaterialCardView;

    .line 656
    .line 657
    invoke-virtual {v3, v12}, Lcom/google/android/material/card/MaterialCardView;->setCardBackgroundColor(I)V

    .line 658
    .line 659
    .line 660
    iget-object v3, v1, Lq8/X4;->f0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 661
    .line 662
    invoke-static {v3, v4}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 663
    .line 664
    .line 665
    iget-object v3, v1, Lq8/X4;->i0:Lq8/t2;

    .line 666
    .line 667
    invoke-virtual {v3, v6}, Lq8/t2;->p0(Lcom/apple/android/music/model/PlaybackItem;)V

    .line 668
    .line 669
    .line 670
    iget-object v3, v1, Lq8/X4;->m0:Lcom/apple/android/music/player/PlayerTransitionImageView;

    .line 671
    .line 672
    new-instance v4, Landroid/graphics/drawable/ColorDrawable;

    .line 673
    .line 674
    invoke-direct {v4, v2}, Landroid/graphics/drawable/ColorDrawable;-><init>(I)V

    .line 675
    .line 676
    .line 677
    invoke-virtual {v3, v4}, Landroid/view/View;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 678
    .line 679
    .line 680
    :cond_18
    const-wide/16 v2, 0x904

    .line 681
    .line 682
    and-long v2, v28, v2

    .line 683
    .line 684
    cmp-long v2, v2, v17

    .line 685
    .line 686
    if-eqz v2, :cond_19

    .line 687
    .line 688
    iget-object v2, v1, Lq8/X4;->g0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 689
    .line 690
    invoke-static {v2, v9}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 691
    .line 692
    .line 693
    :cond_19
    and-long v2, v28, v21

    .line 694
    .line 695
    cmp-long v2, v2, v17

    .line 696
    .line 697
    if-eqz v2, :cond_1a

    .line 698
    .line 699
    iget-object v2, v1, Lq8/X4;->g0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 700
    .line 701
    invoke-static {v2, v15, v9}, Lq8/T1;->b(Lcom/apple/android/music/common/views/CustomTextView;ZLjava/lang/CharSequence;)V

    .line 702
    .line 703
    .line 704
    :cond_1a
    if-eqz v19, :cond_1b

    .line 705
    .line 706
    iget-object v2, v1, Lq8/X4;->i0:Lq8/t2;

    .line 707
    .line 708
    invoke-virtual {v2, v7}, Lq8/t2;->o0(Lcom/apple/android/music/model/CollectionItemView;)V

    .line 709
    .line 710
    .line 711
    :cond_1b
    if-eqz v20, :cond_1c

    .line 712
    .line 713
    iget-object v2, v1, Lq8/X4;->i0:Lq8/t2;

    .line 714
    .line 715
    invoke-virtual {v2, v8}, Lq8/t2;->q0(Lcom/apple/android/music/player/e1;)V

    .line 716
    .line 717
    .line 718
    :cond_1c
    const-wide/16 v2, 0x801

    .line 719
    .line 720
    and-long v2, v28, v2

    .line 721
    .line 722
    cmp-long v2, v2, v17

    .line 723
    .line 724
    if-eqz v2, :cond_1d

    .line 725
    .line 726
    iget-object v2, v1, Lq8/X4;->i0:Lq8/t2;

    .line 727
    .line 728
    invoke-virtual {v2, v0}, Lq8/t2;->w0(Lcom/apple/android/music/player/Y0;)V

    .line 729
    .line 730
    .line 731
    :cond_1d
    iget-object v0, v1, Lq8/X4;->i0:Lq8/t2;

    .line 732
    .line 733
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->m()V

    .line 734
    .line 735
    .line 736
    iget-object v0, v1, Lq8/X4;->p0:Lq8/T0;

    .line 737
    .line 738
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->m()V

    .line 739
    .line 740
    .line 741
    iget-object v0, v1, Lq8/X4;->n0:Lq8/T0;

    .line 742
    .line 743
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->m()V

    .line 744
    .line 745
    .line 746
    return-void

    .line 747
    :catchall_0
    move-exception v0

    .line 748
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 749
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
    iput-object p1, p0, Lq8/X4;->v0:Lcom/apple/android/music/model/CollectionItemView;

    .line 6
    .line 7
    monitor-enter p0

    .line 8
    :try_start_0
    iget-wide v0, p0, Lq8/Y4;->B0:J

    .line 9
    .line 10
    const-wide/16 v2, 0x10

    .line 11
    .line 12
    or-long/2addr v0, v2

    .line 13
    iput-wide v0, p0, Lq8/Y4;->B0:J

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
    iput-object p1, p0, Lq8/X4;->u0:Lcom/apple/android/music/model/PlaybackItem;

    .line 6
    .line 7
    monitor-enter p0

    .line 8
    :try_start_0
    iget-wide v0, p0, Lq8/Y4;->B0:J

    .line 9
    .line 10
    const-wide/16 v2, 0x4

    .line 11
    .line 12
    or-long/2addr v0, v2

    .line 13
    iput-wide v0, p0, Lq8/Y4;->B0:J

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
    iput-object p1, p0, Lq8/X4;->t0:Lcom/apple/android/music/player/e1;

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/Y4;->B0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x40

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/Y4;->B0:J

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

.method public final r0(Lcom/apple/android/music/player/Y0;)V
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, v0, p1}, Landroidx/databinding/ViewDataBinding;->n0(ILandroidx/databinding/h;)V

    .line 3
    .line 4
    .line 5
    iput-object p1, p0, Lq8/X4;->w0:Lcom/apple/android/music/player/Y0;

    .line 6
    .line 7
    monitor-enter p0

    .line 8
    :try_start_0
    iget-wide v0, p0, Lq8/Y4;->B0:J

    .line 9
    .line 10
    const-wide/16 v2, 0x1

    .line 11
    .line 12
    or-long/2addr v0, v2

    .line 13
    iput-wide v0, p0, Lq8/Y4;->B0:J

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

.method public final setArtistId(Ljava/lang/String;)V
    .locals 4

    .line 1
    iput-object p1, p0, Lq8/X4;->x0:Ljava/lang/String;

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/Y4;->B0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x80

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/Y4;->B0:J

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
    iget-wide v0, p0, Lq8/Y4;->B0:J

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
    iget-object v0, p0, Lq8/X4;->i0:Lq8/t2;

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
    iget-object v0, p0, Lq8/X4;->p0:Lq8/T0;

    .line 26
    .line 27
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->v()Z

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    if-eqz v0, :cond_2

    .line 32
    .line 33
    return v1

    .line 34
    :cond_2
    iget-object p0, p0, Lq8/X4;->n0:Lq8/T0;

    .line 35
    .line 36
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->v()Z

    .line 37
    .line 38
    .line 39
    move-result p0

    .line 40
    if-eqz p0, :cond_3

    .line 41
    .line 42
    return v1

    .line 43
    :cond_3
    const/4 p0, 0x0

    .line 44
    return p0

    .line 45
    :goto_0
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 46
    throw v0
.end method

.method public final x()V
    .locals 2

    .line 1
    monitor-enter p0

    .line 2
    const-wide/16 v0, 0x800

    .line 3
    .line 4
    :try_start_0
    iput-wide v0, p0, Lq8/Y4;->B0:J

    .line 5
    .line 6
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 7
    iget-object v0, p0, Lq8/X4;->i0:Lq8/t2;

    .line 8
    .line 9
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->x()V

    .line 10
    .line 11
    .line 12
    iget-object v0, p0, Lq8/X4;->p0:Lq8/T0;

    .line 13
    .line 14
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->x()V

    .line 15
    .line 16
    .line 17
    iget-object v0, p0, Lq8/X4;->n0:Lq8/T0;

    .line 18
    .line 19
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->x()V

    .line 20
    .line 21
    .line 22
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 23
    .line 24
    .line 25
    return-void

    .line 26
    :catchall_0
    move-exception v0

    .line 27
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 28
    throw v0
.end method
