.class public final Lq8/ma;
.super Lq8/la;
.source "MusicApp"

# interfaces
.implements LU8/b$a;


# static fields
.field public static final F0:Landroidx/databinding/ViewDataBinding$f;

.field public static final G0:Landroid/util/SparseIntArray;


# instance fields
.field public final A0:LU8/b;

.field public final B0:LU8/b;

.field public final C0:LU8/b;

.field public final D0:LU8/b;

.field public E0:J

.field public final z0:LU8/b;


# direct methods
.method static constructor <clinit>()V
    .locals 6

    .line 1
    new-instance v0, Landroidx/databinding/ViewDataBinding$f;

    .line 2
    .line 3
    const/16 v1, 0x19

    .line 4
    .line 5
    invoke-direct {v0, v1}, Landroidx/databinding/ViewDataBinding$f;-><init>(I)V

    .line 6
    .line 7
    .line 8
    sput-object v0, Lq8/ma;->F0:Landroidx/databinding/ViewDataBinding$f;

    .line 9
    .line 10
    const-string v1, "constraint_player_media_controls"

    .line 11
    .line 12
    const-string v2, "bubble_tip_empty"

    .line 13
    .line 14
    const-string v3, "nowplaying_emoji_button"

    .line 15
    .line 16
    filled-new-array {v3, v1, v2}, [Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    const/16 v2, 0xd

    .line 21
    .line 22
    const/16 v3, 0xe

    .line 23
    .line 24
    const/16 v4, 0xc

    .line 25
    .line 26
    filled-new-array {v4, v2, v3}, [I

    .line 27
    .line 28
    .line 29
    move-result-object v2

    .line 30
    const v3, 0x7f0d01e1

    .line 31
    .line 32
    .line 33
    const v4, 0x7f0d0151

    .line 34
    .line 35
    .line 36
    const v5, 0x7f0d0493

    .line 37
    .line 38
    .line 39
    filled-new-array {v5, v3, v4}, [I

    .line 40
    .line 41
    .line 42
    move-result-object v3

    .line 43
    const/4 v4, 0x0

    .line 44
    invoke-virtual {v0, v4, v1, v2, v3}, Landroidx/databinding/ViewDataBinding$f;->a(I[Ljava/lang/String;[I[I)V

    .line 45
    .line 46
    .line 47
    new-instance v0, Landroid/util/SparseIntArray;

    .line 48
    .line 49
    invoke-direct {v0}, Landroid/util/SparseIntArray;-><init>()V

    .line 50
    .line 51
    .line 52
    sput-object v0, Lq8/ma;->G0:Landroid/util/SparseIntArray;

    .line 53
    .line 54
    const v1, 0x7f0a011c

    .line 55
    .line 56
    .line 57
    const/16 v2, 0xf

    .line 58
    .line 59
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 60
    .line 61
    .line 62
    const v1, 0x7f0a011b

    .line 63
    .line 64
    .line 65
    const/16 v2, 0x10

    .line 66
    .line 67
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 68
    .line 69
    .line 70
    const v1, 0x7f0a0118

    .line 71
    .line 72
    .line 73
    const/16 v2, 0x11

    .line 74
    .line 75
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 76
    .line 77
    .line 78
    const v1, 0x7f0a0b4a

    .line 79
    .line 80
    .line 81
    const/16 v2, 0x12

    .line 82
    .line 83
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 84
    .line 85
    .line 86
    const v1, 0x7f0a035e

    .line 87
    .line 88
    .line 89
    const/16 v2, 0x13

    .line 90
    .line 91
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 92
    .line 93
    .line 94
    const v1, 0x7f0a0780

    .line 95
    .line 96
    .line 97
    const/16 v2, 0x14

    .line 98
    .line 99
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 100
    .line 101
    .line 102
    const v1, 0x7f0a077f

    .line 103
    .line 104
    .line 105
    const/16 v2, 0x15

    .line 106
    .line 107
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 108
    .line 109
    .line 110
    const v1, 0x7f0a077e

    .line 111
    .line 112
    .line 113
    const/16 v2, 0x16

    .line 114
    .line 115
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 116
    .line 117
    .line 118
    const v1, 0x7f0a08f1

    .line 119
    .line 120
    .line 121
    const/16 v2, 0x17

    .line 122
    .line 123
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 124
    .line 125
    .line 126
    const v1, 0x7f0a0346

    .line 127
    .line 128
    .line 129
    const/16 v2, 0x18

    .line 130
    .line 131
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 132
    .line 133
    .line 134
    return-void
.end method

.method public constructor <init>(Landroidx/databinding/f;Landroid/view/View;)V
    .locals 27

    .line 1
    move-object/from16 v2, p2

    .line 2
    .line 3
    sget-object v0, Lq8/ma;->F0:Landroidx/databinding/ViewDataBinding$f;

    .line 4
    .line 5
    sget-object v1, Lq8/ma;->G0:Landroid/util/SparseIntArray;

    .line 6
    .line 7
    const/16 v3, 0x19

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
    const/16 v1, 0x11

    .line 16
    .line 17
    aget-object v1, v0, v1

    .line 18
    .line 19
    move-object v3, v1

    .line 20
    check-cast v3, Landroid/widget/FrameLayout;

    .line 21
    .line 22
    const/16 v1, 0x10

    .line 23
    .line 24
    aget-object v1, v0, v1

    .line 25
    .line 26
    check-cast v1, Landroidx/constraintlayout/widget/Guideline;

    .line 27
    .line 28
    const/16 v1, 0xf

    .line 29
    .line 30
    aget-object v1, v0, v1

    .line 31
    .line 32
    check-cast v1, Landroidx/constraintlayout/widget/Guideline;

    .line 33
    .line 34
    const/4 v1, 0x2

    .line 35
    aget-object v5, v0, v1

    .line 36
    .line 37
    check-cast v5, Lcom/apple/android/music/player/PlayerTransitionImageView;

    .line 38
    .line 39
    const/16 v6, 0x9

    .line 40
    .line 41
    aget-object v6, v0, v6

    .line 42
    .line 43
    check-cast v6, Lcom/apple/android/music/common/views/CustomTextView;

    .line 44
    .line 45
    const/4 v7, 0x6

    .line 46
    aget-object v7, v0, v7

    .line 47
    .line 48
    check-cast v7, Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 49
    .line 50
    const/4 v8, 0x5

    .line 51
    aget-object v9, v0, v8

    .line 52
    .line 53
    check-cast v9, Landroid/view/View;

    .line 54
    .line 55
    const/16 v10, 0xe

    .line 56
    .line 57
    aget-object v10, v0, v10

    .line 58
    .line 59
    check-cast v10, Lq8/R0;

    .line 60
    .line 61
    const/16 v11, 0xc

    .line 62
    .line 63
    aget-object v11, v0, v11

    .line 64
    .line 65
    check-cast v11, Lq8/Aa;

    .line 66
    .line 67
    const/16 v12, 0x18

    .line 68
    .line 69
    aget-object v12, v0, v12

    .line 70
    .line 71
    check-cast v12, Landroid/widget/FrameLayout;

    .line 72
    .line 73
    const/16 v13, 0x13

    .line 74
    .line 75
    aget-object v13, v0, v13

    .line 76
    .line 77
    check-cast v13, Landroid/widget/ImageButton;

    .line 78
    .line 79
    const/4 v14, 0x1

    .line 80
    aget-object v15, v0, v14

    .line 81
    .line 82
    check-cast v15, Lcom/google/android/material/card/MaterialCardView;

    .line 83
    .line 84
    move-object/from16 v16, v0

    .line 85
    .line 86
    const/4 v0, 0x4

    .line 87
    aget-object v17, v16, v0

    .line 88
    .line 89
    check-cast v17, Landroid/widget/ImageView;

    .line 90
    .line 91
    const/4 v0, 0x3

    .line 92
    aget-object v19, v16, v0

    .line 93
    .line 94
    check-cast v19, Landroid/widget/ImageView;

    .line 95
    .line 96
    const/16 v20, 0x16

    .line 97
    .line 98
    aget-object v20, v16, v20

    .line 99
    .line 100
    check-cast v20, Landroidx/constraintlayout/widget/Barrier;

    .line 101
    .line 102
    const/16 v20, 0x15

    .line 103
    .line 104
    aget-object v20, v16, v20

    .line 105
    .line 106
    check-cast v20, Landroidx/constraintlayout/widget/Guideline;

    .line 107
    .line 108
    const/16 v20, 0x14

    .line 109
    .line 110
    aget-object v20, v16, v20

    .line 111
    .line 112
    check-cast v20, Landroidx/constraintlayout/widget/Guideline;

    .line 113
    .line 114
    const/16 v20, 0x7

    .line 115
    .line 116
    aget-object v20, v16, v20

    .line 117
    .line 118
    check-cast v20, Lcom/apple/android/music/common/views/Monogram;

    .line 119
    .line 120
    const/16 v21, 0x0

    .line 121
    .line 122
    aget-object v21, v16, v21

    .line 123
    .line 124
    check-cast v21, Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 125
    .line 126
    const/16 v22, 0xd

    .line 127
    .line 128
    aget-object v22, v16, v22

    .line 129
    .line 130
    check-cast v22, Lq8/t2;

    .line 131
    .line 132
    const/16 v23, 0x17

    .line 133
    .line 134
    aget-object v23, v16, v23

    .line 135
    .line 136
    check-cast v23, Landroidx/constraintlayout/widget/Barrier;

    .line 137
    .line 138
    const/16 v23, 0x8

    .line 139
    .line 140
    aget-object v23, v16, v23

    .line 141
    .line 142
    check-cast v23, Lcom/apple/android/music/common/CustomImageView;

    .line 143
    .line 144
    const/16 v24, 0xb

    .line 145
    .line 146
    aget-object v24, v16, v24

    .line 147
    .line 148
    check-cast v24, Lcom/apple/android/music/common/views/CustomTextView;

    .line 149
    .line 150
    const/16 v25, 0xa

    .line 151
    .line 152
    aget-object v25, v16, v25

    .line 153
    .line 154
    check-cast v25, Lcom/apple/android/music/common/views/CustomTextView;

    .line 155
    .line 156
    const/16 v26, 0x12

    .line 157
    .line 158
    aget-object v16, v16, v26

    .line 159
    .line 160
    check-cast v16, Landroid/view/TextureView;

    .line 161
    .line 162
    move-object/from16 v0, v21

    .line 163
    .line 164
    move-object/from16 v21, v16

    .line 165
    .line 166
    move-object/from16 v16, v0

    .line 167
    .line 168
    move-object/from16 v0, p0

    .line 169
    .line 170
    move-object v1, v4

    .line 171
    move-object v4, v5

    .line 172
    move-object v5, v6

    .line 173
    move-object v6, v7

    .line 174
    move-object v7, v9

    .line 175
    move-object v8, v10

    .line 176
    move-object v9, v11

    .line 177
    move-object v10, v12

    .line 178
    move-object v11, v13

    .line 179
    move-object v12, v15

    .line 180
    move-object/from16 v13, v17

    .line 181
    .line 182
    move-object/from16 v14, v19

    .line 183
    .line 184
    move-object/from16 v15, v20

    .line 185
    .line 186
    move-object/from16 v17, v22

    .line 187
    .line 188
    move-object/from16 v18, v23

    .line 189
    .line 190
    move-object/from16 v19, v24

    .line 191
    .line 192
    move-object/from16 v20, v25

    .line 193
    .line 194
    invoke-direct/range {v0 .. v21}, Lq8/la;-><init>(Landroidx/databinding/f;Landroid/view/View;Landroid/widget/FrameLayout;Lcom/apple/android/music/player/PlayerTransitionImageView;Lcom/apple/android/music/common/views/CustomTextView;Landroidx/constraintlayout/widget/ConstraintLayout;Landroid/view/View;Lq8/R0;Lq8/Aa;Landroid/widget/FrameLayout;Landroid/widget/ImageButton;Lcom/google/android/material/card/MaterialCardView;Landroid/widget/ImageView;Landroid/widget/ImageView;Lcom/apple/android/music/common/views/Monogram;Landroidx/constraintlayout/widget/ConstraintLayout;Lq8/t2;Lcom/apple/android/music/common/CustomImageView;Lcom/apple/android/music/common/views/CustomTextView;Lcom/apple/android/music/common/views/CustomTextView;Landroid/view/TextureView;)V

    .line 195
    .line 196
    .line 197
    const-wide/16 v3, -0x1

    .line 198
    .line 199
    iput-wide v3, v0, Lq8/ma;->E0:J

    .line 200
    .line 201
    const-class v1, Lq8/kb;

    .line 202
    .line 203
    invoke-virtual {v0, v1}, Landroidx/databinding/ViewDataBinding;->k(Ljava/lang/Class;)V

    .line 204
    .line 205
    .line 206
    iget-object v1, v0, Lq8/la;->Y:Lcom/apple/android/music/player/PlayerTransitionImageView;

    .line 207
    .line 208
    const/4 v3, 0x0

    .line 209
    invoke-virtual {v1, v3}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 210
    .line 211
    .line 212
    iget-object v1, v0, Lq8/la;->Z:Lcom/apple/android/music/common/views/CustomTextView;

    .line 213
    .line 214
    invoke-virtual {v1, v3}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 215
    .line 216
    .line 217
    iget-object v1, v0, Lq8/la;->a0:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 218
    .line 219
    invoke-virtual {v1, v3}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 220
    .line 221
    .line 222
    iget-object v1, v0, Lq8/la;->b0:Landroid/view/View;

    .line 223
    .line 224
    invoke-virtual {v1, v3}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 225
    .line 226
    .line 227
    iget-object v1, v0, Lq8/la;->c0:Lq8/R0;

    .line 228
    .line 229
    if-eqz v1, :cond_0

    .line 230
    .line 231
    iput-object v0, v1, Landroidx/databinding/ViewDataBinding;->l:Landroidx/databinding/ViewDataBinding;

    .line 232
    .line 233
    :cond_0
    iget-object v1, v0, Lq8/la;->d0:Lq8/Aa;

    .line 234
    .line 235
    if-eqz v1, :cond_1

    .line 236
    .line 237
    iput-object v0, v1, Landroidx/databinding/ViewDataBinding;->l:Landroidx/databinding/ViewDataBinding;

    .line 238
    .line 239
    :cond_1
    iget-object v1, v0, Lq8/la;->g0:Lcom/google/android/material/card/MaterialCardView;

    .line 240
    .line 241
    invoke-virtual {v1, v3}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 242
    .line 243
    .line 244
    iget-object v1, v0, Lq8/la;->h0:Landroid/widget/ImageView;

    .line 245
    .line 246
    invoke-virtual {v1, v3}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 247
    .line 248
    .line 249
    iget-object v1, v0, Lq8/la;->i0:Landroid/widget/ImageView;

    .line 250
    .line 251
    invoke-virtual {v1, v3}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 252
    .line 253
    .line 254
    iget-object v1, v0, Lq8/la;->j0:Lcom/apple/android/music/common/views/Monogram;

    .line 255
    .line 256
    invoke-virtual {v1, v3}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 257
    .line 258
    .line 259
    iget-object v1, v0, Lq8/la;->k0:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 260
    .line 261
    invoke-virtual {v1, v3}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 262
    .line 263
    .line 264
    iget-object v1, v0, Lq8/la;->l0:Lq8/t2;

    .line 265
    .line 266
    if-eqz v1, :cond_2

    .line 267
    .line 268
    iput-object v0, v1, Landroidx/databinding/ViewDataBinding;->l:Landroidx/databinding/ViewDataBinding;

    .line 269
    .line 270
    :cond_2
    iget-object v1, v0, Lq8/la;->m0:Lcom/apple/android/music/common/CustomImageView;

    .line 271
    .line 272
    invoke-virtual {v1, v3}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 273
    .line 274
    .line 275
    iget-object v1, v0, Lq8/la;->n0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 276
    .line 277
    invoke-virtual {v1, v3}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 278
    .line 279
    .line 280
    iget-object v1, v0, Lq8/la;->o0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 281
    .line 282
    invoke-virtual {v1, v3}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 283
    .line 284
    .line 285
    const v1, 0x7f0a02dc

    .line 286
    .line 287
    .line 288
    invoke-virtual {v2, v1, v0}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 289
    .line 290
    .line 291
    new-instance v1, LU8/b;

    .line 292
    .line 293
    const/4 v2, 0x2

    .line 294
    invoke-direct {v1, v0, v2}, LU8/b;-><init>(LU8/b$a;I)V

    .line 295
    .line 296
    .line 297
    iput-object v1, v0, Lq8/ma;->z0:LU8/b;

    .line 298
    .line 299
    new-instance v1, LU8/b;

    .line 300
    .line 301
    const/4 v2, 0x1

    .line 302
    invoke-direct {v1, v0, v2}, LU8/b;-><init>(LU8/b$a;I)V

    .line 303
    .line 304
    .line 305
    iput-object v1, v0, Lq8/ma;->A0:LU8/b;

    .line 306
    .line 307
    new-instance v1, LU8/b;

    .line 308
    .line 309
    const/4 v2, 0x5

    .line 310
    invoke-direct {v1, v0, v2}, LU8/b;-><init>(LU8/b$a;I)V

    .line 311
    .line 312
    .line 313
    iput-object v1, v0, Lq8/ma;->B0:LU8/b;

    .line 314
    .line 315
    new-instance v1, LU8/b;

    .line 316
    .line 317
    const/4 v2, 0x3

    .line 318
    invoke-direct {v1, v0, v2}, LU8/b;-><init>(LU8/b$a;I)V

    .line 319
    .line 320
    .line 321
    iput-object v1, v0, Lq8/ma;->C0:LU8/b;

    .line 322
    .line 323
    new-instance v1, LU8/b;

    .line 324
    .line 325
    const/4 v2, 0x4

    .line 326
    invoke-direct {v1, v0, v2}, LU8/b;-><init>(LU8/b$a;I)V

    .line 327
    .line 328
    .line 329
    iput-object v1, v0, Lq8/ma;->D0:LU8/b;

    .line 330
    .line 331
    invoke-virtual {v0}, Lq8/ma;->x()V

    .line 332
    .line 333
    .line 334
    return-void
.end method


# virtual methods
.method public final S(IILjava/lang/Object;)Z
    .locals 3

    .line 1
    const/4 v0, 0x1

    .line 2
    packed-switch p1, :pswitch_data_0

    .line 3
    .line 4
    .line 5
    goto/16 :goto_0

    .line 6
    .line 7
    :pswitch_0
    check-cast p3, Lcom/apple/android/music/model/CollectionItemView;

    .line 8
    .line 9
    if-nez p2, :cond_5

    .line 10
    .line 11
    monitor-enter p0

    .line 12
    :try_start_0
    iget-wide p1, p0, Lq8/ma;->E0:J

    .line 13
    .line 14
    const-wide/16 v1, 0x40

    .line 15
    .line 16
    or-long/2addr p1, v1

    .line 17
    iput-wide p1, p0, Lq8/ma;->E0:J

    .line 18
    .line 19
    monitor-exit p0

    .line 20
    return v0

    .line 21
    :catchall_0
    move-exception p1

    .line 22
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 23
    throw p1

    .line 24
    :pswitch_1
    check-cast p3, Lcom/apple/android/music/model/BaseShow;

    .line 25
    .line 26
    if-nez p2, :cond_5

    .line 27
    .line 28
    monitor-enter p0

    .line 29
    :try_start_1
    iget-wide p1, p0, Lq8/ma;->E0:J

    .line 30
    .line 31
    const-wide/16 v1, 0x20

    .line 32
    .line 33
    or-long/2addr p1, v1

    .line 34
    iput-wide p1, p0, Lq8/ma;->E0:J

    .line 35
    .line 36
    monitor-exit p0

    .line 37
    return v0

    .line 38
    :catchall_1
    move-exception p1

    .line 39
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 40
    throw p1

    .line 41
    :pswitch_2
    check-cast p3, Lcom/apple/android/music/model/PlaybackItem;

    .line 42
    .line 43
    if-nez p2, :cond_0

    .line 44
    .line 45
    monitor-enter p0

    .line 46
    :try_start_2
    iget-wide p1, p0, Lq8/ma;->E0:J

    .line 47
    .line 48
    const-wide/16 v1, 0x10

    .line 49
    .line 50
    or-long/2addr p1, v1

    .line 51
    iput-wide p1, p0, Lq8/ma;->E0:J

    .line 52
    .line 53
    monitor-exit p0

    .line 54
    return v0

    .line 55
    :catchall_2
    move-exception p1

    .line 56
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 57
    throw p1

    .line 58
    :cond_0
    const/16 p1, 0x10f

    .line 59
    .line 60
    if-ne p2, p1, :cond_1

    .line 61
    .line 62
    monitor-enter p0

    .line 63
    :try_start_3
    iget-wide p1, p0, Lq8/ma;->E0:J

    .line 64
    .line 65
    const-wide/32 v1, 0x8000

    .line 66
    .line 67
    .line 68
    or-long/2addr p1, v1

    .line 69
    iput-wide p1, p0, Lq8/ma;->E0:J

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
    :cond_1
    const/16 p1, 0x1b9

    .line 77
    .line 78
    if-ne p2, p1, :cond_2

    .line 79
    .line 80
    monitor-enter p0

    .line 81
    :try_start_4
    iget-wide p1, p0, Lq8/ma;->E0:J

    .line 82
    .line 83
    const-wide/32 v1, 0x10000

    .line 84
    .line 85
    .line 86
    or-long/2addr p1, v1

    .line 87
    iput-wide p1, p0, Lq8/ma;->E0:J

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
    :cond_2
    const/16 p1, 0x89

    .line 95
    .line 96
    if-ne p2, p1, :cond_5

    .line 97
    .line 98
    monitor-enter p0

    .line 99
    :try_start_5
    iget-wide p1, p0, Lq8/ma;->E0:J

    .line 100
    .line 101
    const-wide/32 v1, 0x20000

    .line 102
    .line 103
    .line 104
    or-long/2addr p1, v1

    .line 105
    iput-wide p1, p0, Lq8/ma;->E0:J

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
    :pswitch_3
    check-cast p3, Lcom/apple/android/music/player/Y0;

    .line 113
    .line 114
    if-nez p2, :cond_3

    .line 115
    .line 116
    monitor-enter p0

    .line 117
    :try_start_6
    iget-wide p1, p0, Lq8/ma;->E0:J

    .line 118
    .line 119
    const-wide/16 v1, 0x8

    .line 120
    .line 121
    or-long/2addr p1, v1

    .line 122
    iput-wide p1, p0, Lq8/ma;->E0:J

    .line 123
    .line 124
    monitor-exit p0

    .line 125
    return v0

    .line 126
    :catchall_6
    move-exception p1

    .line 127
    monitor-exit p0
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_6

    .line 128
    throw p1

    .line 129
    :cond_3
    const/16 p1, 0x146

    .line 130
    .line 131
    if-ne p2, p1, :cond_4

    .line 132
    .line 133
    monitor-enter p0

    .line 134
    :try_start_7
    iget-wide p1, p0, Lq8/ma;->E0:J

    .line 135
    .line 136
    const-wide/16 v1, 0x2000

    .line 137
    .line 138
    or-long/2addr p1, v1

    .line 139
    iput-wide p1, p0, Lq8/ma;->E0:J

    .line 140
    .line 141
    monitor-exit p0

    .line 142
    return v0

    .line 143
    :catchall_7
    move-exception p1

    .line 144
    monitor-exit p0
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_7

    .line 145
    throw p1

    .line 146
    :cond_4
    const/16 p1, 0x178

    .line 147
    .line 148
    if-ne p2, p1, :cond_5

    .line 149
    .line 150
    monitor-enter p0

    .line 151
    :try_start_8
    iget-wide p1, p0, Lq8/ma;->E0:J

    .line 152
    .line 153
    const-wide/16 v1, 0x4000

    .line 154
    .line 155
    or-long/2addr p1, v1

    .line 156
    iput-wide p1, p0, Lq8/ma;->E0:J

    .line 157
    .line 158
    monitor-exit p0

    .line 159
    return v0

    .line 160
    :catchall_8
    move-exception p1

    .line 161
    monitor-exit p0
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_8

    .line 162
    throw p1

    .line 163
    :pswitch_4
    check-cast p3, Lq8/t2;

    .line 164
    .line 165
    if-nez p2, :cond_5

    .line 166
    .line 167
    monitor-enter p0

    .line 168
    :try_start_9
    iget-wide p1, p0, Lq8/ma;->E0:J

    .line 169
    .line 170
    const-wide/16 v1, 0x4

    .line 171
    .line 172
    or-long/2addr p1, v1

    .line 173
    iput-wide p1, p0, Lq8/ma;->E0:J

    .line 174
    .line 175
    monitor-exit p0

    .line 176
    return v0

    .line 177
    :catchall_9
    move-exception p1

    .line 178
    monitor-exit p0
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_9

    .line 179
    throw p1

    .line 180
    :pswitch_5
    check-cast p3, Lq8/Aa;

    .line 181
    .line 182
    if-nez p2, :cond_5

    .line 183
    .line 184
    monitor-enter p0

    .line 185
    :try_start_a
    iget-wide p1, p0, Lq8/ma;->E0:J

    .line 186
    .line 187
    const-wide/16 v1, 0x2

    .line 188
    .line 189
    or-long/2addr p1, v1

    .line 190
    iput-wide p1, p0, Lq8/ma;->E0:J

    .line 191
    .line 192
    monitor-exit p0

    .line 193
    return v0

    .line 194
    :catchall_a
    move-exception p1

    .line 195
    monitor-exit p0
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_a

    .line 196
    throw p1

    .line 197
    :pswitch_6
    check-cast p3, Lq8/R0;

    .line 198
    .line 199
    if-nez p2, :cond_5

    .line 200
    .line 201
    monitor-enter p0

    .line 202
    :try_start_b
    iget-wide p1, p0, Lq8/ma;->E0:J

    .line 203
    .line 204
    const-wide/16 v1, 0x1

    .line 205
    .line 206
    or-long/2addr p1, v1

    .line 207
    iput-wide p1, p0, Lq8/ma;->E0:J

    .line 208
    .line 209
    monitor-exit p0

    .line 210
    return v0

    .line 211
    :catchall_b
    move-exception p1

    .line 212
    monitor-exit p0
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_b

    .line 213
    throw p1

    .line 214
    :cond_5
    :goto_0
    const/4 p0, 0x0

    .line 215
    return p0

    .line 216
    nop

    .line 217
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final a(Landroid/view/View;I)V
    .locals 13

    .line 1
    const/4 v0, 0x1

    .line 2
    iget-object v1, p0, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 3
    .line 4
    if-eq p2, v0, :cond_4

    .line 5
    .line 6
    const/4 v0, 0x2

    .line 7
    if-eq p2, v0, :cond_3

    .line 8
    .line 9
    const/4 v0, 0x3

    .line 10
    if-eq p2, v0, :cond_2

    .line 11
    .line 12
    const/4 v0, 0x4

    .line 13
    if-eq p2, v0, :cond_1

    .line 14
    .line 15
    const/4 v0, 0x5

    .line 16
    if-eq p2, v0, :cond_0

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    iget-object v2, p0, Lq8/la;->q0:Lcom/apple/android/music/player/e1;

    .line 20
    .line 21
    iget-object v4, p0, Lq8/la;->s0:Lcom/apple/android/music/model/CollectionItemView;

    .line 22
    .line 23
    iget-object v3, p0, Lq8/la;->r0:Lcom/apple/android/music/model/PlaybackItem;

    .line 24
    .line 25
    iget-object v5, p0, Lq8/la;->u0:Ljava/lang/String;

    .line 26
    .line 27
    if-eqz v2, :cond_5

    .line 28
    .line 29
    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 30
    .line 31
    .line 32
    move-result-object v6

    .line 33
    move-object v7, p1

    .line 34
    invoke-virtual/range {v2 .. v7}, Lcom/apple/android/music/player/e1;->G0(Lcom/apple/android/music/model/PlaybackItem;Lcom/apple/android/music/model/CollectionItemView;Ljava/lang/String;Landroid/content/Context;Landroid/view/View;)V

    .line 35
    .line 36
    .line 37
    return-void

    .line 38
    :cond_1
    move-object v7, p1

    .line 39
    iget-object p1, p0, Lq8/la;->q0:Lcom/apple/android/music/player/e1;

    .line 40
    .line 41
    iget-object v9, p0, Lq8/la;->s0:Lcom/apple/android/music/model/CollectionItemView;

    .line 42
    .line 43
    iget-object v8, p0, Lq8/la;->r0:Lcom/apple/android/music/model/PlaybackItem;

    .line 44
    .line 45
    iget-object v10, p0, Lq8/la;->u0:Ljava/lang/String;

    .line 46
    .line 47
    if-eqz p1, :cond_5

    .line 48
    .line 49
    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 50
    .line 51
    .line 52
    move-result-object v11

    .line 53
    move-object v12, v7

    .line 54
    move-object v7, p1

    .line 55
    invoke-virtual/range {v7 .. v12}, Lcom/apple/android/music/player/e1;->G0(Lcom/apple/android/music/model/PlaybackItem;Lcom/apple/android/music/model/CollectionItemView;Ljava/lang/String;Landroid/content/Context;Landroid/view/View;)V

    .line 56
    .line 57
    .line 58
    return-void

    .line 59
    :cond_2
    iget-object p0, p0, Lq8/la;->q0:Lcom/apple/android/music/player/e1;

    .line 60
    .line 61
    if-eqz p0, :cond_5

    .line 62
    .line 63
    iget-object p0, p0, Lcom/apple/android/music/player/e1;->g0:Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;

    .line 64
    .line 65
    invoke-virtual {p0}, Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;->getShowEmojiBarLiveData()Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;

    .line 66
    .line 67
    .line 68
    move-result-object p0

    .line 69
    sget-object p1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 70
    .line 71
    invoke-virtual {p0, p1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 72
    .line 73
    .line 74
    return-void

    .line 75
    :cond_3
    iget-object p1, p0, Lq8/la;->q0:Lcom/apple/android/music/player/e1;

    .line 76
    .line 77
    iget-object p0, p0, Lq8/la;->r0:Lcom/apple/android/music/model/PlaybackItem;

    .line 78
    .line 79
    if-eqz p1, :cond_5

    .line 80
    .line 81
    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 82
    .line 83
    .line 84
    move-result-object p2

    .line 85
    invoke-virtual {p1, p2, p0}, Lcom/apple/android/music/player/e1;->A0(Landroid/content/Context;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 86
    .line 87
    .line 88
    return-void

    .line 89
    :cond_4
    iget-object p1, p0, Lq8/la;->q0:Lcom/apple/android/music/player/e1;

    .line 90
    .line 91
    iget-object p2, p0, Lq8/la;->s0:Lcom/apple/android/music/model/CollectionItemView;

    .line 92
    .line 93
    iget-object p0, p0, Lq8/la;->r0:Lcom/apple/android/music/model/PlaybackItem;

    .line 94
    .line 95
    if-eqz p1, :cond_5

    .line 96
    .line 97
    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 98
    .line 99
    .line 100
    move-result-object v0

    .line 101
    invoke-virtual {p1, v0, p0, p2}, Lcom/apple/android/music/player/e1;->B0(Landroid/content/Context;Lcom/apple/android/music/model/CollectionItemView;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 102
    .line 103
    .line 104
    :cond_5
    :goto_0
    return-void
.end method

.method public final j0(ILjava/lang/Object;)Z
    .locals 2

    .line 1
    const/16 v0, 0x164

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
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    invoke-virtual {p0, p1}, Lq8/ma;->u0(I)V

    .line 13
    .line 14
    .line 15
    return v1

    .line 16
    :cond_0
    const/16 v0, 0x163

    .line 17
    .line 18
    if-ne v0, p1, :cond_1

    .line 19
    .line 20
    check-cast p2, Ljava/lang/String;

    .line 21
    .line 22
    invoke-virtual {p0, p2}, Lq8/ma;->t0(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    return v1

    .line 26
    :cond_1
    const/16 v0, 0x14a

    .line 27
    .line 28
    if-ne v0, p1, :cond_2

    .line 29
    .line 30
    check-cast p2, Lcom/apple/android/music/player/Y0;

    .line 31
    .line 32
    invoke-virtual {p0, p2}, Lq8/ma;->r0(Lcom/apple/android/music/player/Y0;)V

    .line 33
    .line 34
    .line 35
    return v1

    .line 36
    :cond_2
    const/16 v0, 0x5c

    .line 37
    .line 38
    if-ne v0, p1, :cond_3

    .line 39
    .line 40
    check-cast p2, Lcom/apple/android/music/model/PlaybackItem;

    .line 41
    .line 42
    invoke-virtual {p0, p2}, Lq8/ma;->p0(Lcom/apple/android/music/model/PlaybackItem;)V

    .line 43
    .line 44
    .line 45
    return v1

    .line 46
    :cond_3
    const/16 v0, 0x1c2

    .line 47
    .line 48
    if-ne v0, p1, :cond_4

    .line 49
    .line 50
    check-cast p2, Ljava/lang/String;

    .line 51
    .line 52
    invoke-virtual {p0, p2}, Lq8/ma;->v0(Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    return v1

    .line 56
    :cond_4
    const/16 v0, 0x5b

    .line 57
    .line 58
    if-ne v0, p1, :cond_5

    .line 59
    .line 60
    check-cast p2, Lcom/apple/android/music/model/CollectionItemView;

    .line 61
    .line 62
    invoke-virtual {p0, p2}, Lq8/ma;->o0(Lcom/apple/android/music/model/CollectionItemView;)V

    .line 63
    .line 64
    .line 65
    return v1

    .line 66
    :cond_5
    const/16 v0, 0x155

    .line 67
    .line 68
    if-ne v0, p1, :cond_6

    .line 69
    .line 70
    check-cast p2, Ljava/lang/String;

    .line 71
    .line 72
    invoke-virtual {p0, p2}, Lq8/ma;->s0(Ljava/lang/String;)V

    .line 73
    .line 74
    .line 75
    return v1

    .line 76
    :cond_6
    const/16 v0, 0x5f

    .line 77
    .line 78
    if-ne v0, p1, :cond_7

    .line 79
    .line 80
    check-cast p2, Lcom/apple/android/music/player/e1;

    .line 81
    .line 82
    invoke-virtual {p0, p2}, Lq8/ma;->q0(Lcom/apple/android/music/player/e1;)V

    .line 83
    .line 84
    .line 85
    return v1

    .line 86
    :cond_7
    const/16 v0, 0x15

    .line 87
    .line 88
    if-ne v0, p1, :cond_8

    .line 89
    .line 90
    check-cast p2, Ljava/lang/String;

    .line 91
    .line 92
    invoke-virtual {p0, p2}, Lq8/ma;->setArtistId(Ljava/lang/String;)V

    .line 93
    .line 94
    .line 95
    return v1

    .line 96
    :cond_8
    const/4 p0, 0x0

    .line 97
    return p0
.end method

.method public final l()V
    .locals 58

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v2, v1, Lq8/ma;->E0:J

    .line 5
    .line 6
    const-wide/16 v4, 0x0

    .line 7
    .line 8
    iput-wide v4, v1, Lq8/ma;->E0:J

    .line 9
    .line 10
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    iget v0, v1, Lq8/la;->y0:I

    .line 12
    .line 13
    iget-object v6, v1, Lq8/la;->x0:Ljava/lang/String;

    .line 14
    .line 15
    iget-object v7, v1, Lq8/la;->t0:Lcom/apple/android/music/player/Y0;

    .line 16
    .line 17
    iget-object v8, v1, Lq8/la;->r0:Lcom/apple/android/music/model/PlaybackItem;

    .line 18
    .line 19
    iget-object v9, v1, Lq8/la;->v0:Ljava/lang/String;

    .line 20
    .line 21
    iget-object v10, v1, Lq8/la;->s0:Lcom/apple/android/music/model/CollectionItemView;

    .line 22
    .line 23
    iget-object v13, v1, Lq8/la;->w0:Ljava/lang/String;

    .line 24
    .line 25
    iget-object v11, v1, Lq8/la;->q0:Lcom/apple/android/music/player/e1;

    .line 26
    .line 27
    const-wide/32 v14, 0x46008

    .line 28
    .line 29
    .line 30
    and-long v16, v2, v14

    .line 31
    .line 32
    cmp-long v12, v16, v4

    .line 33
    .line 34
    move-wide/from16 v22, v4

    .line 35
    .line 36
    if-eqz v12, :cond_0

    .line 37
    .line 38
    if-eqz v7, :cond_0

    .line 39
    .line 40
    iget-boolean v5, v7, Lcom/apple/android/music/player/Y0;->g:Z

    .line 41
    .line 42
    iget v12, v7, Lcom/apple/android/music/player/Y0;->d:I

    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_0
    const/4 v5, 0x0

    .line 46
    const/4 v12, 0x0

    .line 47
    :goto_0
    const-wide/32 v16, 0x78830

    .line 48
    .line 49
    .line 50
    and-long v16, v2, v16

    .line 51
    .line 52
    cmp-long v16, v16, v22

    .line 53
    .line 54
    const-wide/32 v24, 0x70010

    .line 55
    .line 56
    .line 57
    const-wide/32 v17, 0x48010

    .line 58
    .line 59
    .line 60
    const-wide/32 v19, 0x400000

    .line 61
    .line 62
    .line 63
    const-wide/32 v26, 0x40030

    .line 64
    .line 65
    .line 66
    const-wide/32 v28, 0x40010

    .line 67
    .line 68
    .line 69
    const/16 v21, 0x8

    .line 70
    .line 71
    const/16 v30, 0x1

    .line 72
    .line 73
    const/16 v31, 0x0

    .line 74
    .line 75
    const/16 v32, 0x0

    .line 76
    .line 77
    if-eqz v16, :cond_17

    .line 78
    .line 79
    and-long v33, v2, v26

    .line 80
    .line 81
    cmp-long v16, v33, v22

    .line 82
    .line 83
    if-eqz v16, :cond_4

    .line 84
    .line 85
    if-eqz v8, :cond_1

    .line 86
    .line 87
    invoke-interface {v8}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 88
    .line 89
    .line 90
    move-result v33

    .line 91
    move-wide/from16 v55, v14

    .line 92
    .line 93
    move/from16 v14, v33

    .line 94
    .line 95
    move-wide/from16 v33, v55

    .line 96
    .line 97
    goto :goto_1

    .line 98
    :cond_1
    move-wide/from16 v33, v14

    .line 99
    .line 100
    const/4 v14, 0x0

    .line 101
    :goto_1
    const/16 v15, 0x1e

    .line 102
    .line 103
    if-ne v14, v15, :cond_2

    .line 104
    .line 105
    move/from16 v14, v30

    .line 106
    .line 107
    goto :goto_2

    .line 108
    :cond_2
    const/4 v14, 0x0

    .line 109
    :goto_2
    if-eqz v16, :cond_5

    .line 110
    .line 111
    if-eqz v14, :cond_3

    .line 112
    .line 113
    or-long v2, v2, v19

    .line 114
    .line 115
    goto :goto_3

    .line 116
    :cond_3
    const-wide/32 v15, 0x200000

    .line 117
    .line 118
    .line 119
    or-long/2addr v2, v15

    .line 120
    goto :goto_3

    .line 121
    :cond_4
    move-wide/from16 v33, v14

    .line 122
    .line 123
    const/4 v14, 0x0

    .line 124
    :cond_5
    :goto_3
    and-long v15, v2, v17

    .line 125
    .line 126
    cmp-long v15, v15, v22

    .line 127
    .line 128
    if-eqz v15, :cond_c

    .line 129
    .line 130
    if-eqz v8, :cond_6

    .line 131
    .line 132
    invoke-interface {v8}, Lcom/apple/android/music/model/CollectionItemView;->getLikeState()I

    .line 133
    .line 134
    .line 135
    move-result v16

    .line 136
    move/from16 v4, v16

    .line 137
    .line 138
    :goto_4
    move-wide/from16 v35, v2

    .line 139
    .line 140
    goto :goto_5

    .line 141
    :cond_6
    const/4 v4, 0x0

    .line 142
    goto :goto_4

    .line 143
    :goto_5
    const/4 v2, 0x2

    .line 144
    if-ne v4, v2, :cond_7

    .line 145
    .line 146
    move/from16 v2, v30

    .line 147
    .line 148
    goto :goto_6

    .line 149
    :cond_7
    const/4 v2, 0x0

    .line 150
    :goto_6
    if-eqz v15, :cond_9

    .line 151
    .line 152
    if-eqz v2, :cond_8

    .line 153
    .line 154
    const-wide v3, 0x1001000000L

    .line 155
    .line 156
    .line 157
    .line 158
    .line 159
    :goto_7
    or-long v3, v35, v3

    .line 160
    .line 161
    goto :goto_8

    .line 162
    :cond_8
    const-wide v3, 0x800800000L

    .line 163
    .line 164
    .line 165
    .line 166
    .line 167
    goto :goto_7

    .line 168
    :cond_9
    move-wide/from16 v3, v35

    .line 169
    .line 170
    :goto_8
    if-eqz v2, :cond_a

    .line 171
    .line 172
    iget-object v15, v1, Lq8/la;->h0:Landroid/widget/ImageView;

    .line 173
    .line 174
    invoke-virtual {v15}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 175
    .line 176
    .line 177
    move-result-object v15

    .line 178
    move/from16 v37, v2

    .line 179
    .line 180
    const v2, 0x7f140b6e

    .line 181
    .line 182
    .line 183
    invoke-virtual {v15, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 184
    .line 185
    .line 186
    move-result-object v2

    .line 187
    goto :goto_9

    .line 188
    :cond_a
    move/from16 v37, v2

    .line 189
    .line 190
    iget-object v2, v1, Lq8/la;->h0:Landroid/widget/ImageView;

    .line 191
    .line 192
    invoke-virtual {v2}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 193
    .line 194
    .line 195
    move-result-object v2

    .line 196
    const v15, 0x7f140558

    .line 197
    .line 198
    .line 199
    invoke-virtual {v2, v15}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 200
    .line 201
    .line 202
    move-result-object v2

    .line 203
    :goto_9
    if-eqz v37, :cond_b

    .line 204
    .line 205
    iget-object v15, v1, Lq8/la;->h0:Landroid/widget/ImageView;

    .line 206
    .line 207
    invoke-virtual {v15}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 208
    .line 209
    .line 210
    move-result-object v15

    .line 211
    move-object/from16 v35, v2

    .line 212
    .line 213
    const v2, 0x7f0805f8

    .line 214
    .line 215
    .line 216
    invoke-static {v15, v2}, LBj/a;->f(Landroid/content/Context;I)Landroid/graphics/drawable/Drawable;

    .line 217
    .line 218
    .line 219
    move-result-object v2

    .line 220
    goto :goto_a

    .line 221
    :cond_b
    move-object/from16 v35, v2

    .line 222
    .line 223
    iget-object v2, v1, Lq8/la;->h0:Landroid/widget/ImageView;

    .line 224
    .line 225
    invoke-virtual {v2}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 226
    .line 227
    .line 228
    move-result-object v2

    .line 229
    const v15, 0x7f0805f7

    .line 230
    .line 231
    .line 232
    invoke-static {v2, v15}, LBj/a;->f(Landroid/content/Context;I)Landroid/graphics/drawable/Drawable;

    .line 233
    .line 234
    .line 235
    move-result-object v2

    .line 236
    :goto_a
    move-wide/from16 v55, v3

    .line 237
    .line 238
    move-object v4, v2

    .line 239
    move-wide/from16 v2, v55

    .line 240
    .line 241
    goto :goto_b

    .line 242
    :cond_c
    move-wide/from16 v35, v2

    .line 243
    .line 244
    move-object/from16 v4, v31

    .line 245
    .line 246
    move-object/from16 v35, v4

    .line 247
    .line 248
    :goto_b
    and-long v36, v2, v28

    .line 249
    .line 250
    cmp-long v15, v36, v22

    .line 251
    .line 252
    if-eqz v15, :cond_15

    .line 253
    .line 254
    if-eqz v8, :cond_d

    .line 255
    .line 256
    invoke-interface {v8}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 257
    .line 258
    .line 259
    move-result v32

    .line 260
    invoke-interface {v8}, Lcom/apple/android/music/model/CollectionItemView;->getArtworkBGColor()Ljava/lang/String;

    .line 261
    .line 262
    .line 263
    move-result-object v36

    .line 264
    goto :goto_c

    .line 265
    :cond_d
    move-object/from16 v36, v31

    .line 266
    .line 267
    const/16 v32, 0x0

    .line 268
    .line 269
    :goto_c
    invoke-static/range {v32 .. v32}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 270
    .line 271
    .line 272
    move-result-object v32

    .line 273
    invoke-static/range {v32 .. v32}, Lcom/apple/android/music/collection/mediaapi/controller/b$c;->a(Ljava/lang/Integer;)Z

    .line 274
    .line 275
    .line 276
    move-result v32

    .line 277
    move-wide/from16 v37, v2

    .line 278
    .line 279
    invoke-static/range {v36 .. v36}, Lcom/apple/android/music/utils/F;->o(Ljava/lang/String;)I

    .line 280
    .line 281
    .line 282
    move-result v2

    .line 283
    if-eqz v15, :cond_f

    .line 284
    .line 285
    if-eqz v32, :cond_e

    .line 286
    .line 287
    const-wide v39, 0x400100000L

    .line 288
    .line 289
    .line 290
    .line 291
    .line 292
    :goto_d
    or-long v36, v37, v39

    .line 293
    .line 294
    goto :goto_e

    .line 295
    :cond_e
    const-wide v39, 0x200080000L

    .line 296
    .line 297
    .line 298
    .line 299
    .line 300
    goto :goto_d

    .line 301
    :cond_f
    move-wide/from16 v36, v37

    .line 302
    .line 303
    :goto_e
    if-eqz v32, :cond_10

    .line 304
    .line 305
    const/4 v3, 0x0

    .line 306
    goto :goto_f

    .line 307
    :cond_10
    move/from16 v3, v21

    .line 308
    .line 309
    :goto_f
    if-eqz v32, :cond_11

    .line 310
    .line 311
    iget-object v15, v1, Lq8/la;->i0:Landroid/widget/ImageView;

    .line 312
    .line 313
    invoke-virtual {v15}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 314
    .line 315
    .line 316
    move-result-object v15

    .line 317
    move/from16 v32, v3

    .line 318
    .line 319
    const v3, 0x7f070616

    .line 320
    .line 321
    .line 322
    invoke-virtual {v15, v3}, Landroid/content/res/Resources;->getDimension(I)F

    .line 323
    .line 324
    .line 325
    move-result v3

    .line 326
    goto :goto_10

    .line 327
    :cond_11
    move/from16 v32, v3

    .line 328
    .line 329
    iget-object v3, v1, Lq8/la;->i0:Landroid/widget/ImageView;

    .line 330
    .line 331
    invoke-virtual {v3}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 332
    .line 333
    .line 334
    move-result-object v3

    .line 335
    const v15, 0x7f0700e6

    .line 336
    .line 337
    .line 338
    invoke-virtual {v3, v15}, Landroid/content/res/Resources;->getDimension(I)F

    .line 339
    .line 340
    .line 341
    move-result v3

    .line 342
    :goto_10
    const/4 v15, -0x1

    .line 343
    if-eq v2, v15, :cond_12

    .line 344
    .line 345
    move/from16 v15, v30

    .line 346
    .line 347
    goto :goto_11

    .line 348
    :cond_12
    const/4 v15, 0x0

    .line 349
    :goto_11
    and-long v38, v36, v28

    .line 350
    .line 351
    cmp-long v38, v38, v22

    .line 352
    .line 353
    if-eqz v38, :cond_13

    .line 354
    .line 355
    if-eqz v15, :cond_14

    .line 356
    .line 357
    const-wide/32 v38, 0x50000000

    .line 358
    .line 359
    .line 360
    :goto_12
    or-long v36, v36, v38

    .line 361
    .line 362
    :cond_13
    move/from16 v55, v15

    .line 363
    .line 364
    move v15, v2

    .line 365
    move-wide/from16 v56, v36

    .line 366
    .line 367
    move/from16 v37, v3

    .line 368
    .line 369
    move/from16 v36, v32

    .line 370
    .line 371
    move-wide/from16 v2, v56

    .line 372
    .line 373
    move/from16 v32, v55

    .line 374
    .line 375
    goto :goto_13

    .line 376
    :cond_14
    const-wide/32 v38, 0x28000000

    .line 377
    .line 378
    .line 379
    goto :goto_12

    .line 380
    :cond_15
    move-wide/from16 v37, v2

    .line 381
    .line 382
    const/4 v15, 0x0

    .line 383
    const/16 v36, 0x0

    .line 384
    .line 385
    move/from16 v37, v32

    .line 386
    .line 387
    const/16 v32, 0x0

    .line 388
    .line 389
    :goto_13
    and-long v38, v2, v24

    .line 390
    .line 391
    cmp-long v38, v38, v22

    .line 392
    .line 393
    if-eqz v38, :cond_16

    .line 394
    .line 395
    if-eqz v8, :cond_16

    .line 396
    .line 397
    invoke-interface {v8}, Lcom/apple/android/music/model/CollectionItemView;->isExplicit()Z

    .line 398
    .line 399
    .line 400
    move-result v38

    .line 401
    invoke-interface {v8}, Lcom/apple/android/music/model/CollectionItemView;->getTitle()Ljava/lang/String;

    .line 402
    .line 403
    .line 404
    move-result-object v39

    .line 405
    move/from16 v41, v38

    .line 406
    .line 407
    move-object/from16 v42, v39

    .line 408
    .line 409
    :goto_14
    move/from16 v55, v37

    .line 410
    .line 411
    move-object/from16 v37, v11

    .line 412
    .line 413
    move-object/from16 v11, v35

    .line 414
    .line 415
    move-wide/from16 v56, v2

    .line 416
    .line 417
    move/from16 v2, v36

    .line 418
    .line 419
    move-wide/from16 v35, v56

    .line 420
    .line 421
    move/from16 v3, v55

    .line 422
    .line 423
    goto :goto_15

    .line 424
    :cond_16
    move-object/from16 v42, v31

    .line 425
    .line 426
    const/16 v41, 0x0

    .line 427
    .line 428
    goto :goto_14

    .line 429
    :cond_17
    move-wide/from16 v33, v14

    .line 430
    .line 431
    move-wide/from16 v35, v2

    .line 432
    .line 433
    move-object/from16 v37, v11

    .line 434
    .line 435
    move-object/from16 v4, v31

    .line 436
    .line 437
    move-object v11, v4

    .line 438
    move-object/from16 v42, v11

    .line 439
    .line 440
    move/from16 v3, v32

    .line 441
    .line 442
    const/4 v2, 0x0

    .line 443
    const/4 v14, 0x0

    .line 444
    const/4 v15, 0x0

    .line 445
    const/16 v32, 0x0

    .line 446
    .line 447
    const/16 v41, 0x0

    .line 448
    .line 449
    :goto_15
    const-wide/32 v38, 0x40200

    .line 450
    .line 451
    .line 452
    and-long v43, v35, v38

    .line 453
    .line 454
    cmp-long v40, v43, v22

    .line 455
    .line 456
    if-eqz v40, :cond_1c

    .line 457
    .line 458
    if-nez v9, :cond_18

    .line 459
    .line 460
    move/from16 v43, v30

    .line 461
    .line 462
    goto :goto_16

    .line 463
    :cond_18
    const/16 v43, 0x0

    .line 464
    .line 465
    :goto_16
    if-eqz v40, :cond_1a

    .line 466
    .line 467
    if-eqz v43, :cond_19

    .line 468
    .line 469
    const-wide v44, 0x10000000000L

    .line 470
    .line 471
    .line 472
    .line 473
    .line 474
    :goto_17
    or-long v35, v35, v44

    .line 475
    .line 476
    goto :goto_18

    .line 477
    :cond_19
    const-wide v44, 0x8000000000L

    .line 478
    .line 479
    .line 480
    .line 481
    .line 482
    goto :goto_17

    .line 483
    :cond_1a
    :goto_18
    if-eqz v43, :cond_1b

    .line 484
    .line 485
    move/from16 v40, v21

    .line 486
    .line 487
    goto :goto_19

    .line 488
    :cond_1b
    const/16 v40, 0x0

    .line 489
    .line 490
    :goto_19
    move/from16 v55, v40

    .line 491
    .line 492
    move-object/from16 v40, v13

    .line 493
    .line 494
    move/from16 v13, v55

    .line 495
    .line 496
    goto :goto_1a

    .line 497
    :cond_1c
    move-object/from16 v40, v13

    .line 498
    .line 499
    const/4 v13, 0x0

    .line 500
    :goto_1a
    const-wide/32 v43, 0x40600

    .line 501
    .line 502
    .line 503
    and-long v45, v35, v43

    .line 504
    .line 505
    cmp-long v45, v45, v22

    .line 506
    .line 507
    const-wide/32 v46, 0x40400

    .line 508
    .line 509
    .line 510
    if-eqz v45, :cond_29

    .line 511
    .line 512
    and-long v48, v35, v46

    .line 513
    .line 514
    cmp-long v45, v48, v22

    .line 515
    .line 516
    if-eqz v45, :cond_21

    .line 517
    .line 518
    if-eqz v40, :cond_1d

    .line 519
    .line 520
    move/from16 v48, v30

    .line 521
    .line 522
    goto :goto_1b

    .line 523
    :cond_1d
    const/16 v48, 0x0

    .line 524
    .line 525
    :goto_1b
    if-eqz v45, :cond_1f

    .line 526
    .line 527
    if-eqz v48, :cond_1e

    .line 528
    .line 529
    const-wide v49, 0x100000000L

    .line 530
    .line 531
    .line 532
    .line 533
    .line 534
    :goto_1c
    or-long v35, v35, v49

    .line 535
    .line 536
    goto :goto_1d

    .line 537
    :cond_1e
    const-wide v49, 0x80000000L

    .line 538
    .line 539
    .line 540
    .line 541
    .line 542
    goto :goto_1c

    .line 543
    :cond_1f
    :goto_1d
    if-eqz v48, :cond_20

    .line 544
    .line 545
    goto :goto_1e

    .line 546
    :cond_20
    move/from16 v45, v21

    .line 547
    .line 548
    goto :goto_1f

    .line 549
    :cond_21
    :goto_1e
    const/16 v45, 0x0

    .line 550
    .line 551
    :goto_1f
    if-nez v40, :cond_22

    .line 552
    .line 553
    move/from16 v48, v30

    .line 554
    .line 555
    goto :goto_20

    .line 556
    :cond_22
    const/16 v48, 0x0

    .line 557
    .line 558
    :goto_20
    and-long v49, v35, v46

    .line 559
    .line 560
    cmp-long v49, v49, v22

    .line 561
    .line 562
    if-eqz v49, :cond_24

    .line 563
    .line 564
    if-eqz v48, :cond_23

    .line 565
    .line 566
    const-wide v49, 0x4000000000L

    .line 567
    .line 568
    .line 569
    .line 570
    .line 571
    :goto_21
    or-long v35, v35, v49

    .line 572
    .line 573
    goto :goto_22

    .line 574
    :cond_23
    const-wide v49, 0x2000000000L

    .line 575
    .line 576
    .line 577
    .line 578
    .line 579
    goto :goto_21

    .line 580
    :cond_24
    :goto_22
    and-long v49, v35, v43

    .line 581
    .line 582
    cmp-long v49, v49, v22

    .line 583
    .line 584
    if-eqz v49, :cond_26

    .line 585
    .line 586
    if-eqz v48, :cond_25

    .line 587
    .line 588
    const-wide v49, 0x40000000000L

    .line 589
    .line 590
    .line 591
    .line 592
    .line 593
    :goto_23
    or-long v35, v35, v49

    .line 594
    .line 595
    goto :goto_24

    .line 596
    :cond_25
    const-wide v49, 0x20000000000L

    .line 597
    .line 598
    .line 599
    .line 600
    .line 601
    goto :goto_23

    .line 602
    :cond_26
    :goto_24
    and-long v49, v35, v46

    .line 603
    .line 604
    cmp-long v49, v49, v22

    .line 605
    .line 606
    if-eqz v49, :cond_28

    .line 607
    .line 608
    if-eqz v48, :cond_27

    .line 609
    .line 610
    const/16 v49, 0x0

    .line 611
    .line 612
    goto :goto_25

    .line 613
    :cond_27
    move/from16 v49, v21

    .line 614
    .line 615
    :goto_25
    move/from16 v55, v45

    .line 616
    .line 617
    move/from16 v45, v14

    .line 618
    .line 619
    move/from16 v14, v55

    .line 620
    .line 621
    move/from16 v55, v49

    .line 622
    .line 623
    move/from16 v49, v15

    .line 624
    .line 625
    move/from16 v15, v55

    .line 626
    .line 627
    goto :goto_26

    .line 628
    :cond_28
    move/from16 v49, v45

    .line 629
    .line 630
    move/from16 v45, v14

    .line 631
    .line 632
    move/from16 v14, v49

    .line 633
    .line 634
    move/from16 v49, v15

    .line 635
    .line 636
    const/4 v15, 0x0

    .line 637
    goto :goto_26

    .line 638
    :cond_29
    move/from16 v45, v14

    .line 639
    .line 640
    move/from16 v49, v15

    .line 641
    .line 642
    const/4 v14, 0x0

    .line 643
    const/4 v15, 0x0

    .line 644
    const/16 v48, 0x0

    .line 645
    .line 646
    :goto_26
    const-wide/32 v50, 0x40810

    .line 647
    .line 648
    .line 649
    and-long v52, v35, v50

    .line 650
    .line 651
    cmp-long v52, v52, v22

    .line 652
    .line 653
    if-eqz v52, :cond_2a

    .line 654
    .line 655
    if-eqz v37, :cond_2a

    .line 656
    .line 657
    invoke-static {v8}, Lcom/apple/android/music/player/e1;->y0(Lcom/apple/android/music/model/PlaybackItem;)Ljava/lang/String;

    .line 658
    .line 659
    .line 660
    move-result-object v52

    .line 661
    move-object/from16 v54, v52

    .line 662
    .line 663
    goto :goto_27

    .line 664
    :cond_2a
    move-object/from16 v54, v31

    .line 665
    .line 666
    :goto_27
    and-long v52, v35, v28

    .line 667
    .line 668
    cmp-long v52, v52, v22

    .line 669
    .line 670
    if-eqz v52, :cond_2d

    .line 671
    .line 672
    move-object/from16 v52, v7

    .line 673
    .line 674
    const v7, 0x7f06002e

    .line 675
    .line 676
    .line 677
    move-object/from16 v53, v10

    .line 678
    .line 679
    if-eqz v32, :cond_2b

    .line 680
    .line 681
    move/from16 v10, v49

    .line 682
    .line 683
    goto :goto_28

    .line 684
    :cond_2b
    iget-object v10, v1, Lq8/la;->g0:Lcom/google/android/material/card/MaterialCardView;

    .line 685
    .line 686
    invoke-static {v10, v7}, Landroidx/databinding/ViewDataBinding;->p(Landroid/view/View;I)I

    .line 687
    .line 688
    .line 689
    move-result v10

    .line 690
    :goto_28
    if-eqz v32, :cond_2c

    .line 691
    .line 692
    move/from16 v32, v10

    .line 693
    .line 694
    goto :goto_29

    .line 695
    :cond_2c
    move/from16 v32, v10

    .line 696
    .line 697
    iget-object v10, v1, Lq8/la;->Y:Lcom/apple/android/music/player/PlayerTransitionImageView;

    .line 698
    .line 699
    invoke-static {v10, v7}, Landroidx/databinding/ViewDataBinding;->p(Landroid/view/View;I)I

    .line 700
    .line 701
    .line 702
    move-result v7

    .line 703
    move/from16 v49, v7

    .line 704
    .line 705
    :goto_29
    move/from16 v7, v32

    .line 706
    .line 707
    move/from16 v10, v49

    .line 708
    .line 709
    goto :goto_2a

    .line 710
    :cond_2d
    move-object/from16 v52, v7

    .line 711
    .line 712
    move-object/from16 v53, v10

    .line 713
    .line 714
    const/4 v7, 0x0

    .line 715
    const/4 v10, 0x0

    .line 716
    :goto_2a
    and-long v19, v35, v19

    .line 717
    .line 718
    cmp-long v19, v19, v22

    .line 719
    .line 720
    if-eqz v19, :cond_33

    .line 721
    .line 722
    if-eqz v8, :cond_2e

    .line 723
    .line 724
    move-object/from16 v20, v8

    .line 725
    .line 726
    check-cast v20, Lcom/apple/android/music/model/BaseShow;

    .line 727
    .line 728
    move-object/from16 v32, v20

    .line 729
    .line 730
    move/from16 v20, v14

    .line 731
    .line 732
    move-object/from16 v14, v32

    .line 733
    .line 734
    :goto_2b
    move/from16 v32, v15

    .line 735
    .line 736
    goto :goto_2c

    .line 737
    :cond_2e
    move/from16 v20, v14

    .line 738
    .line 739
    move-object/from16 v14, v31

    .line 740
    .line 741
    goto :goto_2b

    .line 742
    :goto_2c
    const/4 v15, 0x5

    .line 743
    invoke-virtual {v1, v15, v14}, Landroidx/databinding/ViewDataBinding;->n0(ILandroidx/databinding/h;)V

    .line 744
    .line 745
    .line 746
    if-eqz v14, :cond_2f

    .line 747
    .line 748
    invoke-virtual {v14}, Lcom/apple/android/music/model/BaseContentItem;->getArtistId()Ljava/lang/String;

    .line 749
    .line 750
    .line 751
    move-result-object v14

    .line 752
    goto :goto_2d

    .line 753
    :cond_2f
    move-object/from16 v14, v31

    .line 754
    .line 755
    :goto_2d
    if-nez v14, :cond_30

    .line 756
    .line 757
    goto :goto_2e

    .line 758
    :cond_30
    const/16 v30, 0x0

    .line 759
    .line 760
    :goto_2e
    if-eqz v19, :cond_32

    .line 761
    .line 762
    if-eqz v30, :cond_31

    .line 763
    .line 764
    const-wide/32 v14, 0x4000000

    .line 765
    .line 766
    .line 767
    :goto_2f
    or-long v35, v35, v14

    .line 768
    .line 769
    goto :goto_30

    .line 770
    :cond_31
    const-wide/32 v14, 0x2000000

    .line 771
    .line 772
    .line 773
    goto :goto_2f

    .line 774
    :cond_32
    :goto_30
    if-eqz v30, :cond_34

    .line 775
    .line 776
    goto :goto_31

    .line 777
    :cond_33
    move/from16 v20, v14

    .line 778
    .line 779
    move/from16 v32, v15

    .line 780
    .line 781
    :cond_34
    const/16 v21, 0x0

    .line 782
    .line 783
    :goto_31
    and-long v14, v35, v26

    .line 784
    .line 785
    cmp-long v26, v14, v22

    .line 786
    .line 787
    if-eqz v26, :cond_35

    .line 788
    .line 789
    if-eqz v45, :cond_35

    .line 790
    .line 791
    goto :goto_32

    .line 792
    :cond_35
    const/16 v21, 0x0

    .line 793
    .line 794
    :goto_32
    and-long v14, v35, v43

    .line 795
    .line 796
    cmp-long v27, v14, v22

    .line 797
    .line 798
    if-eqz v27, :cond_36

    .line 799
    .line 800
    if-eqz v48, :cond_36

    .line 801
    .line 802
    move-object/from16 v31, v9

    .line 803
    .line 804
    :cond_36
    and-long v14, v35, v28

    .line 805
    .line 806
    cmp-long v14, v14, v22

    .line 807
    .line 808
    if-eqz v14, :cond_37

    .line 809
    .line 810
    iget-object v14, v1, Lq8/la;->Y:Lcom/apple/android/music/player/PlayerTransitionImageView;

    .line 811
    .line 812
    new-instance v15, Landroid/graphics/drawable/ColorDrawable;

    .line 813
    .line 814
    invoke-direct {v15, v10}, Landroid/graphics/drawable/ColorDrawable;-><init>(I)V

    .line 815
    .line 816
    .line 817
    invoke-virtual {v14, v15}, Landroid/view/View;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 818
    .line 819
    .line 820
    iget-object v10, v1, Lq8/la;->g0:Lcom/google/android/material/card/MaterialCardView;

    .line 821
    .line 822
    invoke-virtual {v10, v7}, Lcom/google/android/material/card/MaterialCardView;->setCardBackgroundColor(I)V

    .line 823
    .line 824
    .line 825
    iget-object v7, v1, Lq8/la;->h0:Landroid/widget/ImageView;

    .line 826
    .line 827
    invoke-virtual {v7, v2}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 828
    .line 829
    .line 830
    iget-object v2, v1, Lq8/la;->i0:Landroid/widget/ImageView;

    .line 831
    .line 832
    invoke-static {v2, v3}, LI2/f;->e(Landroid/view/View;F)V

    .line 833
    .line 834
    .line 835
    iget-object v2, v1, Lq8/la;->l0:Lq8/t2;

    .line 836
    .line 837
    invoke-virtual {v2, v8}, Lq8/t2;->p0(Lcom/apple/android/music/model/PlaybackItem;)V

    .line 838
    .line 839
    .line 840
    :cond_37
    const-wide/32 v2, 0x40000

    .line 841
    .line 842
    .line 843
    and-long v2, v35, v2

    .line 844
    .line 845
    cmp-long v2, v2, v22

    .line 846
    .line 847
    if-eqz v2, :cond_38

    .line 848
    .line 849
    iget-object v2, v1, Lq8/la;->Y:Lcom/apple/android/music/player/PlayerTransitionImageView;

    .line 850
    .line 851
    const/4 v3, 0x0

    .line 852
    invoke-virtual {v2, v3}, Lcom/apple/android/music/common/CustomImageView;->setDefaultBackgroundVisible(Z)V

    .line 853
    .line 854
    .line 855
    iget-object v2, v1, Lq8/la;->a0:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 856
    .line 857
    invoke-virtual {v2}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 858
    .line 859
    .line 860
    move-result-object v3

    .line 861
    const v7, 0x7f070508

    .line 862
    .line 863
    .line 864
    invoke-virtual {v3, v7}, Landroid/content/res/Resources;->getDimension(I)F

    .line 865
    .line 866
    .line 867
    move-result v3

    .line 868
    iget-object v7, v1, Lq8/la;->a0:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 869
    .line 870
    invoke-virtual {v7}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 871
    .line 872
    .line 873
    move-result-object v7

    .line 874
    const v8, 0x7f0705a6

    .line 875
    .line 876
    .line 877
    invoke-virtual {v7, v8}, Landroid/content/res/Resources;->getDimension(I)F

    .line 878
    .line 879
    .line 880
    move-result v7

    .line 881
    sub-float/2addr v3, v7

    .line 882
    invoke-static {v2, v3}, Lq8/G0;->z(Landroid/view/View;F)V

    .line 883
    .line 884
    .line 885
    iget-object v2, v1, Lq8/la;->c0:Lq8/R0;

    .line 886
    .line 887
    iget-object v3, v1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 888
    .line 889
    invoke-virtual {v3}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 890
    .line 891
    .line 892
    move-result-object v3

    .line 893
    const v7, 0x7f070134

    .line 894
    .line 895
    .line 896
    invoke-virtual {v3, v7}, Landroid/content/res/Resources;->getDimension(I)F

    .line 897
    .line 898
    .line 899
    move-result v3

    .line 900
    invoke-virtual {v2, v3}, Lq8/R0;->o0(F)V

    .line 901
    .line 902
    .line 903
    iget-object v2, v1, Lq8/la;->c0:Lq8/R0;

    .line 904
    .line 905
    iget-object v3, v1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 906
    .line 907
    invoke-virtual {v3}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 908
    .line 909
    .line 910
    move-result-object v3

    .line 911
    const v7, 0x7f0705e8

    .line 912
    .line 913
    .line 914
    invoke-virtual {v3, v7}, Landroid/content/res/Resources;->getDimension(I)F

    .line 915
    .line 916
    .line 917
    move-result v3

    .line 918
    invoke-virtual {v2, v3}, Lq8/R0;->q0(F)V

    .line 919
    .line 920
    .line 921
    iget-object v2, v1, Lq8/la;->c0:Lq8/R0;

    .line 922
    .line 923
    const/high16 v3, -0x40800000    # -1.0f

    .line 924
    .line 925
    invoke-virtual {v2, v3}, Lq8/R0;->p0(F)V

    .line 926
    .line 927
    .line 928
    iget-object v2, v1, Lq8/la;->c0:Lq8/R0;

    .line 929
    .line 930
    const/4 v3, 0x0

    .line 931
    invoke-virtual {v2, v3}, Lq8/R0;->r0(Z)V

    .line 932
    .line 933
    .line 934
    iget-object v2, v1, Lq8/la;->d0:Lq8/Aa;

    .line 935
    .line 936
    iget-object v2, v2, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 937
    .line 938
    iget-object v3, v1, Lq8/ma;->C0:LU8/b;

    .line 939
    .line 940
    invoke-virtual {v2, v3}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 941
    .line 942
    .line 943
    iget-object v2, v1, Lq8/la;->h0:Landroid/widget/ImageView;

    .line 944
    .line 945
    iget-object v3, v1, Lq8/ma;->z0:LU8/b;

    .line 946
    .line 947
    invoke-virtual {v2, v3}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 948
    .line 949
    .line 950
    iget-object v2, v1, Lq8/la;->i0:Landroid/widget/ImageView;

    .line 951
    .line 952
    iget-object v3, v1, Lq8/ma;->A0:LU8/b;

    .line 953
    .line 954
    invoke-virtual {v2, v3}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 955
    .line 956
    .line 957
    iget-object v2, v1, Lq8/la;->l0:Lq8/t2;

    .line 958
    .line 959
    iget-object v3, v1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 960
    .line 961
    invoke-virtual {v3}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 962
    .line 963
    .line 964
    move-result-object v3

    .line 965
    const v7, 0x7f070509

    .line 966
    .line 967
    .line 968
    invoke-virtual {v3, v7}, Landroid/content/res/Resources;->getDimension(I)F

    .line 969
    .line 970
    .line 971
    move-result v3

    .line 972
    invoke-static {v3}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 973
    .line 974
    .line 975
    move-result-object v3

    .line 976
    invoke-virtual {v2, v3}, Lq8/t2;->x0(Ljava/lang/Float;)V

    .line 977
    .line 978
    .line 979
    iget-object v2, v1, Lq8/la;->n0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 980
    .line 981
    iget-object v3, v1, Lq8/ma;->B0:LU8/b;

    .line 982
    .line 983
    invoke-virtual {v2, v3}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 984
    .line 985
    .line 986
    iget-object v2, v1, Lq8/la;->o0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 987
    .line 988
    iget-object v3, v1, Lq8/ma;->D0:LU8/b;

    .line 989
    .line 990
    invoke-virtual {v2, v3}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 991
    .line 992
    .line 993
    :cond_38
    and-long v2, v35, v38

    .line 994
    .line 995
    cmp-long v2, v2, v22

    .line 996
    .line 997
    if-eqz v2, :cond_39

    .line 998
    .line 999
    iget-object v2, v1, Lq8/la;->Z:Lcom/apple/android/music/common/views/CustomTextView;

    .line 1000
    .line 1001
    invoke-static {v2, v9}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 1002
    .line 1003
    .line 1004
    iget-object v2, v1, Lq8/la;->Z:Lcom/apple/android/music/common/views/CustomTextView;

    .line 1005
    .line 1006
    invoke-virtual {v2, v13}, Landroid/view/View;->setVisibility(I)V

    .line 1007
    .line 1008
    .line 1009
    iget-object v2, v1, Lq8/la;->a0:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 1010
    .line 1011
    invoke-virtual {v2, v13}, Landroid/view/View;->setVisibility(I)V

    .line 1012
    .line 1013
    .line 1014
    iget-object v2, v1, Lq8/la;->b0:Landroid/view/View;

    .line 1015
    .line 1016
    invoke-virtual {v2, v13}, Landroid/view/View;->setVisibility(I)V

    .line 1017
    .line 1018
    .line 1019
    :cond_39
    const-wide/32 v2, 0x40100

    .line 1020
    .line 1021
    .line 1022
    and-long v2, v35, v2

    .line 1023
    .line 1024
    cmp-long v2, v2, v22

    .line 1025
    .line 1026
    if-eqz v2, :cond_3a

    .line 1027
    .line 1028
    iget-object v2, v1, Lq8/la;->d0:Lq8/Aa;

    .line 1029
    .line 1030
    invoke-virtual {v2, v6}, Lq8/Aa;->o0(Ljava/lang/String;)V

    .line 1031
    .line 1032
    .line 1033
    :cond_3a
    const-wide/32 v2, 0x40080

    .line 1034
    .line 1035
    .line 1036
    and-long v2, v35, v2

    .line 1037
    .line 1038
    cmp-long v2, v2, v22

    .line 1039
    .line 1040
    if-eqz v2, :cond_3b

    .line 1041
    .line 1042
    iget-object v2, v1, Lq8/la;->d0:Lq8/Aa;

    .line 1043
    .line 1044
    invoke-virtual {v2, v0}, Lq8/Aa;->p0(I)V

    .line 1045
    .line 1046
    .line 1047
    :cond_3b
    and-long v2, v35, v33

    .line 1048
    .line 1049
    cmp-long v0, v2, v22

    .line 1050
    .line 1051
    if-eqz v0, :cond_3c

    .line 1052
    .line 1053
    iget-object v0, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 1054
    .line 1055
    invoke-interface {v0}, Landroidx/databinding/f;->o()Lq8/kb;

    .line 1056
    .line 1057
    .line 1058
    move-result-object v0

    .line 1059
    iget-object v2, v1, Lq8/la;->g0:Lcom/google/android/material/card/MaterialCardView;

    .line 1060
    .line 1061
    check-cast v0, Lcom/apple/android/music/player/E0;

    .line 1062
    .line 1063
    invoke-virtual {v0, v2, v12, v5}, Lcom/apple/android/music/player/E0;->P(Landroid/view/View;IZ)V

    .line 1064
    .line 1065
    .line 1066
    :cond_3c
    and-long v2, v35, v17

    .line 1067
    .line 1068
    cmp-long v0, v2, v22

    .line 1069
    .line 1070
    if-eqz v0, :cond_3e

    .line 1071
    .line 1072
    sget v0, Landroidx/databinding/ViewDataBinding;->L:I

    .line 1073
    .line 1074
    const/4 v2, 0x4

    .line 1075
    if-lt v0, v2, :cond_3d

    .line 1076
    .line 1077
    iget-object v0, v1, Lq8/la;->h0:Landroid/widget/ImageView;

    .line 1078
    .line 1079
    invoke-virtual {v0, v11}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 1080
    .line 1081
    .line 1082
    :cond_3d
    iget-object v0, v1, Lq8/la;->h0:Landroid/widget/ImageView;

    .line 1083
    .line 1084
    invoke-virtual {v0, v4}, Landroid/widget/ImageView;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 1085
    .line 1086
    .line 1087
    :cond_3e
    and-long v2, v35, v46

    .line 1088
    .line 1089
    cmp-long v0, v2, v22

    .line 1090
    .line 1091
    if-eqz v0, :cond_3f

    .line 1092
    .line 1093
    iget-object v0, v1, Lq8/la;->j0:Lcom/apple/android/music/common/views/Monogram;

    .line 1094
    .line 1095
    move/from16 v2, v32

    .line 1096
    .line 1097
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 1098
    .line 1099
    .line 1100
    iget-object v0, v1, Lq8/la;->m0:Lcom/apple/android/music/common/CustomImageView;

    .line 1101
    .line 1102
    move/from16 v2, v20

    .line 1103
    .line 1104
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 1105
    .line 1106
    .line 1107
    iget-object v0, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 1108
    .line 1109
    move-object v11, v0

    .line 1110
    check-cast v11, Lq8/w0;

    .line 1111
    .line 1112
    iget-object v12, v1, Lq8/la;->m0:Lcom/apple/android/music/common/CustomImageView;

    .line 1113
    .line 1114
    const/16 v18, 0x0

    .line 1115
    .line 1116
    const/16 v19, 0x0

    .line 1117
    .line 1118
    const/4 v14, 0x0

    .line 1119
    const/4 v15, 0x0

    .line 1120
    const/16 v16, 0x0

    .line 1121
    .line 1122
    const/16 v17, 0x0

    .line 1123
    .line 1124
    const/16 v20, 0x0

    .line 1125
    .line 1126
    move/from16 v0, v21

    .line 1127
    .line 1128
    const/16 v21, 0x0

    .line 1129
    .line 1130
    move v2, v0

    .line 1131
    move-object/from16 v3, v31

    .line 1132
    .line 1133
    move-object/from16 v0, v37

    .line 1134
    .line 1135
    move-object/from16 v13, v40

    .line 1136
    .line 1137
    invoke-static/range {v11 .. v21}, Lq8/G0;->m(Lq8/w0;Landroid/view/View;Ljava/lang/String;Lcom/apple/android/music/model/CollectionItemView;Lj7/a;Lcom/apple/android/music/i0;[Ljava/lang/String;Ljava/lang/Integer;Lq8/G0$c;FLcom/apple/android/music/model/ArtworkVariantType;)V

    .line 1138
    .line 1139
    .line 1140
    goto :goto_33

    .line 1141
    :cond_3f
    move/from16 v2, v21

    .line 1142
    .line 1143
    move-object/from16 v3, v31

    .line 1144
    .line 1145
    move-object/from16 v0, v37

    .line 1146
    .line 1147
    :goto_33
    if-eqz v27, :cond_40

    .line 1148
    .line 1149
    iget-object v4, v1, Lq8/la;->j0:Lcom/apple/android/music/common/views/Monogram;

    .line 1150
    .line 1151
    invoke-virtual {v4, v3}, Lcom/apple/android/music/common/views/Monogram;->setUserName(Ljava/lang/String;)V

    .line 1152
    .line 1153
    .line 1154
    :cond_40
    const-wide/32 v3, 0x40800

    .line 1155
    .line 1156
    .line 1157
    and-long v3, v35, v3

    .line 1158
    .line 1159
    cmp-long v3, v3, v22

    .line 1160
    .line 1161
    if-eqz v3, :cond_41

    .line 1162
    .line 1163
    iget-object v3, v1, Lq8/la;->l0:Lq8/t2;

    .line 1164
    .line 1165
    invoke-virtual {v3, v0}, Lq8/t2;->q0(Lcom/apple/android/music/player/e1;)V

    .line 1166
    .line 1167
    .line 1168
    :cond_41
    const-wide/32 v3, 0x40040

    .line 1169
    .line 1170
    .line 1171
    and-long v3, v35, v3

    .line 1172
    .line 1173
    cmp-long v0, v3, v22

    .line 1174
    .line 1175
    if-eqz v0, :cond_42

    .line 1176
    .line 1177
    iget-object v0, v1, Lq8/la;->l0:Lq8/t2;

    .line 1178
    .line 1179
    move-object/from16 v3, v53

    .line 1180
    .line 1181
    invoke-virtual {v0, v3}, Lq8/t2;->o0(Lcom/apple/android/music/model/CollectionItemView;)V

    .line 1182
    .line 1183
    .line 1184
    :cond_42
    const-wide/32 v3, 0x40008

    .line 1185
    .line 1186
    .line 1187
    and-long v3, v35, v3

    .line 1188
    .line 1189
    cmp-long v0, v3, v22

    .line 1190
    .line 1191
    if-eqz v0, :cond_43

    .line 1192
    .line 1193
    iget-object v0, v1, Lq8/la;->l0:Lq8/t2;

    .line 1194
    .line 1195
    move-object/from16 v3, v52

    .line 1196
    .line 1197
    invoke-virtual {v0, v3}, Lq8/t2;->w0(Lcom/apple/android/music/player/Y0;)V

    .line 1198
    .line 1199
    .line 1200
    :cond_43
    and-long v3, v35, v50

    .line 1201
    .line 1202
    cmp-long v0, v3, v22

    .line 1203
    .line 1204
    if-eqz v0, :cond_44

    .line 1205
    .line 1206
    iget-object v0, v1, Lq8/la;->n0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 1207
    .line 1208
    move-object/from16 v3, v54

    .line 1209
    .line 1210
    invoke-static {v0, v3}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 1211
    .line 1212
    .line 1213
    :cond_44
    if-eqz v26, :cond_45

    .line 1214
    .line 1215
    iget-object v0, v1, Lq8/la;->n0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 1216
    .line 1217
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 1218
    .line 1219
    .line 1220
    :cond_45
    const-wide/32 v2, 0x50010

    .line 1221
    .line 1222
    .line 1223
    and-long v2, v35, v2

    .line 1224
    .line 1225
    cmp-long v0, v2, v22

    .line 1226
    .line 1227
    if-eqz v0, :cond_46

    .line 1228
    .line 1229
    iget-object v0, v1, Lq8/la;->o0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 1230
    .line 1231
    move-object/from16 v2, v42

    .line 1232
    .line 1233
    invoke-static {v0, v2}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 1234
    .line 1235
    .line 1236
    goto :goto_34

    .line 1237
    :cond_46
    move-object/from16 v2, v42

    .line 1238
    .line 1239
    :goto_34
    and-long v3, v35, v24

    .line 1240
    .line 1241
    cmp-long v0, v3, v22

    .line 1242
    .line 1243
    if-eqz v0, :cond_47

    .line 1244
    .line 1245
    iget-object v0, v1, Lq8/la;->o0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 1246
    .line 1247
    move/from16 v3, v41

    .line 1248
    .line 1249
    invoke-static {v0, v3, v2}, Lq8/T1;->b(Lcom/apple/android/music/common/views/CustomTextView;ZLjava/lang/CharSequence;)V

    .line 1250
    .line 1251
    .line 1252
    :cond_47
    iget-object v0, v1, Lq8/la;->d0:Lq8/Aa;

    .line 1253
    .line 1254
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->m()V

    .line 1255
    .line 1256
    .line 1257
    iget-object v0, v1, Lq8/la;->l0:Lq8/t2;

    .line 1258
    .line 1259
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->m()V

    .line 1260
    .line 1261
    .line 1262
    iget-object v0, v1, Lq8/la;->c0:Lq8/R0;

    .line 1263
    .line 1264
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->m()V

    .line 1265
    .line 1266
    .line 1267
    return-void

    .line 1268
    :catchall_0
    move-exception v0

    .line 1269
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 1270
    throw v0
.end method

.method public final o0(Lcom/apple/android/music/model/CollectionItemView;)V
    .locals 4

    .line 1
    const/4 v0, 0x6

    .line 2
    invoke-virtual {p0, v0, p1}, Landroidx/databinding/ViewDataBinding;->n0(ILandroidx/databinding/h;)V

    .line 3
    .line 4
    .line 5
    iput-object p1, p0, Lq8/la;->s0:Lcom/apple/android/music/model/CollectionItemView;

    .line 6
    .line 7
    monitor-enter p0

    .line 8
    :try_start_0
    iget-wide v0, p0, Lq8/ma;->E0:J

    .line 9
    .line 10
    const-wide/16 v2, 0x40

    .line 11
    .line 12
    or-long/2addr v0, v2

    .line 13
    iput-wide v0, p0, Lq8/ma;->E0:J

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
    const/4 v0, 0x4

    .line 2
    invoke-virtual {p0, v0, p1}, Landroidx/databinding/ViewDataBinding;->n0(ILandroidx/databinding/h;)V

    .line 3
    .line 4
    .line 5
    iput-object p1, p0, Lq8/la;->r0:Lcom/apple/android/music/model/PlaybackItem;

    .line 6
    .line 7
    monitor-enter p0

    .line 8
    :try_start_0
    iget-wide v0, p0, Lq8/ma;->E0:J

    .line 9
    .line 10
    const-wide/16 v2, 0x10

    .line 11
    .line 12
    or-long/2addr v0, v2

    .line 13
    iput-wide v0, p0, Lq8/ma;->E0:J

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
    iput-object p1, p0, Lq8/la;->q0:Lcom/apple/android/music/player/e1;

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/ma;->E0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x800

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/ma;->E0:J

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
    const/4 v0, 0x3

    .line 2
    invoke-virtual {p0, v0, p1}, Landroidx/databinding/ViewDataBinding;->n0(ILandroidx/databinding/h;)V

    .line 3
    .line 4
    .line 5
    iput-object p1, p0, Lq8/la;->t0:Lcom/apple/android/music/player/Y0;

    .line 6
    .line 7
    monitor-enter p0

    .line 8
    :try_start_0
    iget-wide v0, p0, Lq8/ma;->E0:J

    .line 9
    .line 10
    const-wide/16 v2, 0x8

    .line 11
    .line 12
    or-long/2addr v0, v2

    .line 13
    iput-wide v0, p0, Lq8/ma;->E0:J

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

.method public final s0(Ljava/lang/String;)V
    .locals 4

    .line 1
    iput-object p1, p0, Lq8/la;->w0:Ljava/lang/String;

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/ma;->E0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x400

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/ma;->E0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    const/16 p1, 0x155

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

.method public final setArtistId(Ljava/lang/String;)V
    .locals 4

    .line 1
    iput-object p1, p0, Lq8/la;->u0:Ljava/lang/String;

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/ma;->E0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x1000

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/ma;->E0:J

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

.method public final t0(Ljava/lang/String;)V
    .locals 4

    .line 1
    iput-object p1, p0, Lq8/la;->x0:Ljava/lang/String;

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/ma;->E0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x100

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/ma;->E0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    const/16 p1, 0x163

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

.method public final u0(I)V
    .locals 4

    .line 1
    iput p1, p0, Lq8/la;->y0:I

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/ma;->E0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x80

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/ma;->E0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    const/16 p1, 0x164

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
    iget-wide v0, p0, Lq8/ma;->E0:J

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
    iget-object v0, p0, Lq8/la;->d0:Lq8/Aa;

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
    iget-object v0, p0, Lq8/la;->l0:Lq8/t2;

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
    iget-object p0, p0, Lq8/la;->c0:Lq8/R0;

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

.method public final v0(Ljava/lang/String;)V
    .locals 4

    .line 1
    iput-object p1, p0, Lq8/la;->v0:Ljava/lang/String;

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/ma;->E0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x200

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/ma;->E0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    const/16 p1, 0x1c2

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
    const-wide/32 v0, 0x40000

    .line 3
    .line 4
    .line 5
    :try_start_0
    iput-wide v0, p0, Lq8/ma;->E0:J

    .line 6
    .line 7
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 8
    iget-object v0, p0, Lq8/la;->d0:Lq8/Aa;

    .line 9
    .line 10
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->x()V

    .line 11
    .line 12
    .line 13
    iget-object v0, p0, Lq8/la;->l0:Lq8/t2;

    .line 14
    .line 15
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->x()V

    .line 16
    .line 17
    .line 18
    iget-object v0, p0, Lq8/la;->c0:Lq8/R0;

    .line 19
    .line 20
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->x()V

    .line 21
    .line 22
    .line 23
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 24
    .line 25
    .line 26
    return-void

    .line 27
    :catchall_0
    move-exception v0

    .line 28
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 29
    throw v0
.end method
