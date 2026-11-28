.class public final Lׅ/rc1;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public A:I

.field public B:I

.field public final synthetic H:Landroidx/recyclerview/widget/RecyclerView;

.field public K:Z

.field public X:Landroid/widget/OverScroller;

.field public x:Landroid/view/animation/Interpolator;

.field public y:Z


# direct methods
.method public constructor <init>(Landroidx/recyclerview/widget/RecyclerView;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lׅ/rc1;->H:Landroidx/recyclerview/widget/RecyclerView;

    .line 5
    .line 6
    sget-object v0, Landroidx/recyclerview/widget/RecyclerView;->v0:Lׅ/bc1;

    .line 7
    .line 8
    iput-object v0, p0, Lׅ/rc1;->x:Landroid/view/animation/Interpolator;

    .line 9
    .line 10
    const/4 v1, 0x0

    .line 11
    iput-boolean v1, p0, Lׅ/rc1;->y:Z

    .line 12
    .line 13
    iput-boolean v1, p0, Lׅ/rc1;->K:Z

    .line 14
    .line 15
    new-instance v1, Landroid/widget/OverScroller;

    .line 16
    .line 17
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    invoke-direct {v1, p1, v0}, Landroid/widget/OverScroller;-><init>(Landroid/content/Context;Landroid/view/animation/Interpolator;)V

    .line 22
    .line 23
    .line 24
    iput-object v1, p0, Lׅ/rc1;->X:Landroid/widget/OverScroller;

    .line 25
    .line 26
    return-void
.end method


# virtual methods
.method public final B(IIILandroid/view/animation/Interpolator;)V
    .locals 9

    .line 1
    const/high16 v0, -0x80000000

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    iget-object v2, p0, Lׅ/rc1;->H:Landroidx/recyclerview/widget/RecyclerView;

    .line 5
    .line 6
    if-ne p3, v0, :cond_3

    .line 7
    .line 8
    invoke-static {p1}, Ljava/lang/Math;->abs(I)I

    .line 9
    .line 10
    .line 11
    move-result p3

    .line 12
    invoke-static {p2}, Ljava/lang/Math;->abs(I)I

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-le p3, v0, :cond_0

    .line 17
    .line 18
    const/4 v3, 0x1

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    const/4 v3, 0x0

    .line 21
    :goto_0
    if-eqz v3, :cond_1

    .line 22
    .line 23
    invoke-virtual {v2}, Landroid/view/View;->getWidth()I

    .line 24
    .line 25
    .line 26
    move-result v4

    .line 27
    goto :goto_1

    .line 28
    :cond_1
    invoke-virtual {v2}, Landroid/view/View;->getHeight()I

    .line 29
    .line 30
    .line 31
    move-result v4

    .line 32
    :goto_1
    if-eqz v3, :cond_2

    .line 33
    .line 34
    goto :goto_2

    .line 35
    :cond_2
    move p3, v0

    .line 36
    :goto_2
    int-to-float p3, p3

    .line 37
    int-to-float v0, v4

    .line 38
    div-float/2addr p3, v0

    .line 39
    const/high16 v0, 0x3f800000    # 1.0f

    .line 40
    .line 41
    add-float/2addr p3, v0

    .line 42
    const/high16 v0, 0x43960000    # 300.0f

    .line 43
    .line 44
    mul-float p3, p3, v0

    .line 45
    .line 46
    float-to-int p3, p3

    .line 47
    const/16 v0, 0x7d0

    .line 48
    .line 49
    invoke-static {p3, v0}, Ljava/lang/Math;->min(II)I

    .line 50
    .line 51
    .line 52
    move-result p3

    .line 53
    :cond_3
    move v8, p3

    .line 54
    if-nez p4, :cond_4

    .line 55
    .line 56
    sget-object p4, Landroidx/recyclerview/widget/RecyclerView;->v0:Lׅ/bc1;

    .line 57
    .line 58
    :cond_4
    iget-object p3, p0, Lׅ/rc1;->x:Landroid/view/animation/Interpolator;

    .line 59
    .line 60
    if-eq p3, p4, :cond_5

    .line 61
    .line 62
    iput-object p4, p0, Lׅ/rc1;->x:Landroid/view/animation/Interpolator;

    .line 63
    .line 64
    new-instance p3, Landroid/widget/OverScroller;

    .line 65
    .line 66
    invoke-virtual {v2}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 67
    .line 68
    .line 69
    move-result-object v0

    .line 70
    invoke-direct {p3, v0, p4}, Landroid/widget/OverScroller;-><init>(Landroid/content/Context;Landroid/view/animation/Interpolator;)V

    .line 71
    .line 72
    .line 73
    iput-object p3, p0, Lׅ/rc1;->X:Landroid/widget/OverScroller;

    .line 74
    .line 75
    :cond_5
    iput v1, p0, Lׅ/rc1;->A:I

    .line 76
    .line 77
    iput v1, p0, Lׅ/rc1;->B:I

    .line 78
    .line 79
    const/4 p3, 0x2

    .line 80
    invoke-virtual {v2, p3}, Landroidx/recyclerview/widget/RecyclerView;->Q(I)V

    .line 81
    .line 82
    .line 83
    iget-object v3, p0, Lׅ/rc1;->X:Landroid/widget/OverScroller;

    .line 84
    .line 85
    const/4 v4, 0x0

    .line 86
    const/4 v5, 0x0

    .line 87
    move v6, p1

    .line 88
    move v7, p2

    .line 89
    invoke-virtual/range {v3 .. v8}, Landroid/widget/OverScroller;->startScroll(IIIII)V

    .line 90
    .line 91
    .line 92
    sget p1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 93
    .line 94
    const/16 p2, 0x17

    .line 95
    .line 96
    if-ge p1, p2, :cond_6

    .line 97
    .line 98
    iget-object p1, p0, Lׅ/rc1;->X:Landroid/widget/OverScroller;

    .line 99
    .line 100
    invoke-virtual {p1}, Landroid/widget/OverScroller;->computeScrollOffset()Z

    .line 101
    .line 102
    .line 103
    :cond_6
    invoke-virtual {p0}, Lׅ/rc1;->В()V

    .line 104
    .line 105
    .line 106
    return-void
.end method

.method public final run()V
    .locals 21

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v1, v0, Lׅ/rc1;->H:Landroidx/recyclerview/widget/RecyclerView;

    .line 4
    .line 5
    iget-object v2, v1, Landroidx/recyclerview/widget/RecyclerView;->j0:[I

    .line 6
    .line 7
    iget-object v3, v1, Landroidx/recyclerview/widget/RecyclerView;->о:Lׅ/kc1;

    .line 8
    .line 9
    if-nez v3, :cond_0

    .line 10
    .line 11
    invoke-virtual {v1, v0}, Landroid/view/View;->removeCallbacks(Ljava/lang/Runnable;)Z

    .line 12
    .line 13
    .line 14
    iget-object v1, v0, Lׅ/rc1;->X:Landroid/widget/OverScroller;

    .line 15
    .line 16
    invoke-virtual {v1}, Landroid/widget/OverScroller;->abortAnimation()V

    .line 17
    .line 18
    .line 19
    return-void

    .line 20
    :cond_0
    const/4 v3, 0x0

    .line 21
    iput-boolean v3, v0, Lׅ/rc1;->K:Z

    .line 22
    .line 23
    const/4 v4, 0x1

    .line 24
    iput-boolean v4, v0, Lׅ/rc1;->y:Z

    .line 25
    .line 26
    invoke-virtual {v1}, Landroidx/recyclerview/widget/RecyclerView;->Н()V

    .line 27
    .line 28
    .line 29
    iget-object v5, v0, Lׅ/rc1;->X:Landroid/widget/OverScroller;

    .line 30
    .line 31
    invoke-virtual {v5}, Landroid/widget/OverScroller;->computeScrollOffset()Z

    .line 32
    .line 33
    .line 34
    move-result v6

    .line 35
    if-eqz v6, :cond_1d

    .line 36
    .line 37
    invoke-virtual {v5}, Landroid/widget/OverScroller;->getCurrX()I

    .line 38
    .line 39
    .line 40
    move-result v6

    .line 41
    invoke-virtual {v5}, Landroid/widget/OverScroller;->getCurrY()I

    .line 42
    .line 43
    .line 44
    move-result v7

    .line 45
    iget v8, v0, Lׅ/rc1;->B:I

    .line 46
    .line 47
    sub-int v10, v6, v8

    .line 48
    .line 49
    iget v8, v0, Lׅ/rc1;->A:I

    .line 50
    .line 51
    sub-int v11, v7, v8

    .line 52
    .line 53
    iput v6, v0, Lׅ/rc1;->B:I

    .line 54
    .line 55
    iput v7, v0, Lׅ/rc1;->A:I

    .line 56
    .line 57
    iget-object v13, v1, Landroidx/recyclerview/widget/RecyclerView;->j0:[I

    .line 58
    .line 59
    aput v3, v13, v3

    .line 60
    .line 61
    aput v3, v13, v4

    .line 62
    .line 63
    const/4 v12, 0x1

    .line 64
    invoke-virtual {v1}, Landroidx/recyclerview/widget/RecyclerView;->k()Lׅ/kx0;

    .line 65
    .line 66
    .line 67
    move-result-object v9

    .line 68
    const/4 v14, 0x0

    .line 69
    invoke-virtual/range {v9 .. v14}, Lׅ/kx0;->х(III[I[I)Z

    .line 70
    .line 71
    .line 72
    move-result v6

    .line 73
    if-eqz v6, :cond_1

    .line 74
    .line 75
    aget v6, v2, v3

    .line 76
    .line 77
    sub-int/2addr v10, v6

    .line 78
    aget v6, v2, v4

    .line 79
    .line 80
    sub-int/2addr v11, v6

    .line 81
    :cond_1
    invoke-virtual {v1}, Landroid/view/View;->getOverScrollMode()I

    .line 82
    .line 83
    .line 84
    move-result v6

    .line 85
    const/4 v7, 0x2

    .line 86
    if-eq v6, v7, :cond_2

    .line 87
    .line 88
    invoke-virtual {v1, v10, v11}, Landroidx/recyclerview/widget/RecyclerView;->K(II)V

    .line 89
    .line 90
    .line 91
    :cond_2
    iget-object v6, v1, Landroidx/recyclerview/widget/RecyclerView;->O:Lׅ/ec1;

    .line 92
    .line 93
    if-eqz v6, :cond_6

    .line 94
    .line 95
    aput v3, v2, v3

    .line 96
    .line 97
    aput v3, v2, v4

    .line 98
    .line 99
    invoke-virtual {v1, v10, v11, v2}, Landroidx/recyclerview/widget/RecyclerView;->I(II[I)V

    .line 100
    .line 101
    .line 102
    aget v6, v2, v3

    .line 103
    .line 104
    aget v8, v2, v4

    .line 105
    .line 106
    sub-int/2addr v10, v6

    .line 107
    sub-int/2addr v11, v8

    .line 108
    iget-object v9, v1, Landroidx/recyclerview/widget/RecyclerView;->о:Lׅ/kc1;

    .line 109
    .line 110
    iget-object v9, v9, Lׅ/kc1;->х:Lׅ/dl0;

    .line 111
    .line 112
    if-eqz v9, :cond_5

    .line 113
    .line 114
    iget-boolean v12, v9, Lׅ/dl0;->A:Z

    .line 115
    .line 116
    if-nez v12, :cond_5

    .line 117
    .line 118
    iget-boolean v12, v9, Lׅ/dl0;->х:Z

    .line 119
    .line 120
    if-eqz v12, :cond_5

    .line 121
    .line 122
    iget-object v12, v1, Landroidx/recyclerview/widget/RecyclerView;->W:Lׅ/qc1;

    .line 123
    .line 124
    invoke-virtual {v12}, Lׅ/qc1;->B()I

    .line 125
    .line 126
    .line 127
    move-result v12

    .line 128
    if-nez v12, :cond_3

    .line 129
    .line 130
    invoke-virtual {v9}, Lׅ/dl0;->X()V

    .line 131
    .line 132
    .line 133
    goto :goto_0

    .line 134
    :cond_3
    iget v13, v9, Lׅ/dl0;->В:I

    .line 135
    .line 136
    if-lt v13, v12, :cond_4

    .line 137
    .line 138
    sub-int/2addr v12, v4

    .line 139
    iput v12, v9, Lׅ/dl0;->В:I

    .line 140
    .line 141
    invoke-virtual {v9, v6, v8}, Lׅ/dl0;->х(II)V

    .line 142
    .line 143
    .line 144
    goto :goto_0

    .line 145
    :cond_4
    invoke-virtual {v9, v6, v8}, Lׅ/dl0;->х(II)V

    .line 146
    .line 147
    .line 148
    :cond_5
    :goto_0
    move v14, v6

    .line 149
    move v15, v8

    .line 150
    :goto_1
    move/from16 v16, v10

    .line 151
    .line 152
    move/from16 v17, v11

    .line 153
    .line 154
    goto :goto_2

    .line 155
    :cond_6
    const/4 v14, 0x0

    .line 156
    const/4 v15, 0x0

    .line 157
    goto :goto_1

    .line 158
    :goto_2
    iget-object v6, v1, Landroidx/recyclerview/widget/RecyclerView;->C:Ljava/util/ArrayList;

    .line 159
    .line 160
    invoke-virtual {v6}, Ljava/util/ArrayList;->isEmpty()Z

    .line 161
    .line 162
    .line 163
    move-result v6

    .line 164
    if-nez v6, :cond_7

    .line 165
    .line 166
    invoke-virtual {v1}, Landroid/view/View;->invalidate()V

    .line 167
    .line 168
    .line 169
    :cond_7
    iget-object v6, v1, Landroidx/recyclerview/widget/RecyclerView;->j0:[I

    .line 170
    .line 171
    aput v3, v6, v3

    .line 172
    .line 173
    aput v3, v6, v4

    .line 174
    .line 175
    const/16 v19, 0x1

    .line 176
    .line 177
    invoke-virtual {v1}, Landroidx/recyclerview/widget/RecyclerView;->k()Lׅ/kx0;

    .line 178
    .line 179
    .line 180
    move-result-object v13

    .line 181
    const/16 v18, 0x0

    .line 182
    .line 183
    move-object/from16 v20, v6

    .line 184
    .line 185
    invoke-virtual/range {v13 .. v20}, Lׅ/kx0;->Х(IIII[II[I)Z

    .line 186
    .line 187
    .line 188
    aget v6, v2, v3

    .line 189
    .line 190
    sub-int v16, v16, v6

    .line 191
    .line 192
    aget v2, v2, v4

    .line 193
    .line 194
    sub-int v17, v17, v2

    .line 195
    .line 196
    if-nez v14, :cond_8

    .line 197
    .line 198
    if-eqz v15, :cond_9

    .line 199
    .line 200
    :cond_8
    invoke-virtual {v1, v14, v15}, Landroidx/recyclerview/widget/RecyclerView;->p(II)V

    .line 201
    .line 202
    .line 203
    :cond_9
    invoke-static {v1}, Landroidx/recyclerview/widget/RecyclerView;->A(Landroidx/recyclerview/widget/RecyclerView;)Z

    .line 204
    .line 205
    .line 206
    move-result v2

    .line 207
    if-nez v2, :cond_a

    .line 208
    .line 209
    invoke-virtual {v1}, Landroid/view/View;->invalidate()V

    .line 210
    .line 211
    .line 212
    :cond_a
    invoke-virtual {v5}, Landroid/widget/OverScroller;->getCurrX()I

    .line 213
    .line 214
    .line 215
    move-result v2

    .line 216
    invoke-virtual {v5}, Landroid/widget/OverScroller;->getFinalX()I

    .line 217
    .line 218
    .line 219
    move-result v6

    .line 220
    if-ne v2, v6, :cond_b

    .line 221
    .line 222
    const/4 v2, 0x1

    .line 223
    goto :goto_3

    .line 224
    :cond_b
    const/4 v2, 0x0

    .line 225
    :goto_3
    invoke-virtual {v5}, Landroid/widget/OverScroller;->getCurrY()I

    .line 226
    .line 227
    .line 228
    move-result v6

    .line 229
    invoke-virtual {v5}, Landroid/widget/OverScroller;->getFinalY()I

    .line 230
    .line 231
    .line 232
    move-result v8

    .line 233
    if-ne v6, v8, :cond_c

    .line 234
    .line 235
    const/4 v6, 0x1

    .line 236
    goto :goto_4

    .line 237
    :cond_c
    const/4 v6, 0x0

    .line 238
    :goto_4
    invoke-virtual {v5}, Landroid/widget/OverScroller;->isFinished()Z

    .line 239
    .line 240
    .line 241
    move-result v8

    .line 242
    if-nez v8, :cond_f

    .line 243
    .line 244
    if-nez v2, :cond_d

    .line 245
    .line 246
    if-eqz v16, :cond_e

    .line 247
    .line 248
    :cond_d
    if-nez v6, :cond_f

    .line 249
    .line 250
    if-eqz v17, :cond_e

    .line 251
    .line 252
    goto :goto_5

    .line 253
    :cond_e
    const/4 v2, 0x0

    .line 254
    goto :goto_6

    .line 255
    :cond_f
    :goto_5
    const/4 v2, 0x1

    .line 256
    :goto_6
    iget-object v6, v1, Landroidx/recyclerview/widget/RecyclerView;->о:Lׅ/kc1;

    .line 257
    .line 258
    iget-object v6, v6, Lׅ/kc1;->х:Lׅ/dl0;

    .line 259
    .line 260
    if-eqz v6, :cond_10

    .line 261
    .line 262
    iget-boolean v6, v6, Lׅ/dl0;->A:Z

    .line 263
    .line 264
    if-eqz v6, :cond_10

    .line 265
    .line 266
    goto/16 :goto_b

    .line 267
    .line 268
    :cond_10
    if-eqz v2, :cond_1c

    .line 269
    .line 270
    invoke-virtual {v1}, Landroid/view/View;->getOverScrollMode()I

    .line 271
    .line 272
    .line 273
    move-result v2

    .line 274
    if-eq v2, v7, :cond_1a

    .line 275
    .line 276
    invoke-virtual {v5}, Landroid/widget/OverScroller;->getCurrVelocity()F

    .line 277
    .line 278
    .line 279
    move-result v2

    .line 280
    float-to-int v2, v2

    .line 281
    if-gez v16, :cond_11

    .line 282
    .line 283
    neg-int v5, v2

    .line 284
    goto :goto_7

    .line 285
    :cond_11
    if-lez v16, :cond_12

    .line 286
    .line 287
    move v5, v2

    .line 288
    goto :goto_7

    .line 289
    :cond_12
    const/4 v5, 0x0

    .line 290
    :goto_7
    if-gez v17, :cond_13

    .line 291
    .line 292
    neg-int v2, v2

    .line 293
    goto :goto_8

    .line 294
    :cond_13
    if-lez v17, :cond_14

    .line 295
    .line 296
    goto :goto_8

    .line 297
    :cond_14
    const/4 v2, 0x0

    .line 298
    :goto_8
    if-gez v5, :cond_15

    .line 299
    .line 300
    invoke-virtual {v1}, Landroidx/recyclerview/widget/RecyclerView;->O()V

    .line 301
    .line 302
    .line 303
    iget-object v6, v1, Landroidx/recyclerview/widget/RecyclerView;->r:Landroid/widget/EdgeEffect;

    .line 304
    .line 305
    invoke-virtual {v6}, Landroid/widget/EdgeEffect;->isFinished()Z

    .line 306
    .line 307
    .line 308
    move-result v6

    .line 309
    if-eqz v6, :cond_16

    .line 310
    .line 311
    iget-object v6, v1, Landroidx/recyclerview/widget/RecyclerView;->r:Landroid/widget/EdgeEffect;

    .line 312
    .line 313
    neg-int v7, v5

    .line 314
    invoke-virtual {v6, v7}, Landroid/widget/EdgeEffect;->onAbsorb(I)V

    .line 315
    .line 316
    .line 317
    goto :goto_9

    .line 318
    :cond_15
    if-lez v5, :cond_16

    .line 319
    .line 320
    invoke-virtual {v1}, Landroidx/recyclerview/widget/RecyclerView;->о()V

    .line 321
    .line 322
    .line 323
    iget-object v6, v1, Landroidx/recyclerview/widget/RecyclerView;->t:Landroid/widget/EdgeEffect;

    .line 324
    .line 325
    invoke-virtual {v6}, Landroid/widget/EdgeEffect;->isFinished()Z

    .line 326
    .line 327
    .line 328
    move-result v6

    .line 329
    if-eqz v6, :cond_16

    .line 330
    .line 331
    iget-object v6, v1, Landroidx/recyclerview/widget/RecyclerView;->t:Landroid/widget/EdgeEffect;

    .line 332
    .line 333
    invoke-virtual {v6, v5}, Landroid/widget/EdgeEffect;->onAbsorb(I)V

    .line 334
    .line 335
    .line 336
    :cond_16
    :goto_9
    if-gez v2, :cond_17

    .line 337
    .line 338
    invoke-virtual {v1}, Landroidx/recyclerview/widget/RecyclerView;->o()V

    .line 339
    .line 340
    .line 341
    iget-object v6, v1, Landroidx/recyclerview/widget/RecyclerView;->s:Landroid/widget/EdgeEffect;

    .line 342
    .line 343
    invoke-virtual {v6}, Landroid/widget/EdgeEffect;->isFinished()Z

    .line 344
    .line 345
    .line 346
    move-result v6

    .line 347
    if-eqz v6, :cond_18

    .line 348
    .line 349
    iget-object v6, v1, Landroidx/recyclerview/widget/RecyclerView;->s:Landroid/widget/EdgeEffect;

    .line 350
    .line 351
    neg-int v7, v2

    .line 352
    invoke-virtual {v6, v7}, Landroid/widget/EdgeEffect;->onAbsorb(I)V

    .line 353
    .line 354
    .line 355
    goto :goto_a

    .line 356
    :cond_17
    if-lez v2, :cond_18

    .line 357
    .line 358
    invoke-virtual {v1}, Landroidx/recyclerview/widget/RecyclerView;->О()V

    .line 359
    .line 360
    .line 361
    iget-object v6, v1, Landroidx/recyclerview/widget/RecyclerView;->u:Landroid/widget/EdgeEffect;

    .line 362
    .line 363
    invoke-virtual {v6}, Landroid/widget/EdgeEffect;->isFinished()Z

    .line 364
    .line 365
    .line 366
    move-result v6

    .line 367
    if-eqz v6, :cond_18

    .line 368
    .line 369
    iget-object v6, v1, Landroidx/recyclerview/widget/RecyclerView;->u:Landroid/widget/EdgeEffect;

    .line 370
    .line 371
    invoke-virtual {v6, v2}, Landroid/widget/EdgeEffect;->onAbsorb(I)V

    .line 372
    .line 373
    .line 374
    :cond_18
    :goto_a
    if-nez v5, :cond_19

    .line 375
    .line 376
    if-eqz v2, :cond_1a

    .line 377
    .line 378
    :cond_19
    sget-object v2, Lׅ/t72;->В:Ljava/lang/reflect/Method;

    .line 379
    .line 380
    invoke-virtual {v1}, Landroid/view/View;->postInvalidateOnAnimation()V

    .line 381
    .line 382
    .line 383
    :cond_1a
    sget-boolean v2, Landroidx/recyclerview/widget/RecyclerView;->t0:Z

    .line 384
    .line 385
    if-eqz v2, :cond_1d

    .line 386
    .line 387
    iget-object v2, v1, Landroidx/recyclerview/widget/RecyclerView;->V:Lׅ/k90;

    .line 388
    .line 389
    iget-object v5, v2, Lׅ/k90;->А:[I

    .line 390
    .line 391
    if-eqz v5, :cond_1b

    .line 392
    .line 393
    const/4 v6, -0x1

    .line 394
    invoke-static {v5, v6}, Ljava/util/Arrays;->fill([II)V

    .line 395
    .line 396
    .line 397
    :cond_1b
    iput v3, v2, Lׅ/k90;->A:I

    .line 398
    .line 399
    goto :goto_c

    .line 400
    :cond_1c
    :goto_b
    invoke-virtual {v0}, Lׅ/rc1;->В()V

    .line 401
    .line 402
    .line 403
    iget-object v2, v1, Landroidx/recyclerview/widget/RecyclerView;->U:Lׅ/m90;

    .line 404
    .line 405
    if-eqz v2, :cond_1d

    .line 406
    .line 407
    invoke-virtual {v2, v1, v14, v15}, Lׅ/m90;->В(Landroidx/recyclerview/widget/RecyclerView;II)V

    .line 408
    .line 409
    .line 410
    :cond_1d
    :goto_c
    iget-object v2, v1, Landroidx/recyclerview/widget/RecyclerView;->о:Lׅ/kc1;

    .line 411
    .line 412
    iget-object v2, v2, Lׅ/kc1;->х:Lׅ/dl0;

    .line 413
    .line 414
    if-eqz v2, :cond_1e

    .line 415
    .line 416
    iget-boolean v5, v2, Lׅ/dl0;->A:Z

    .line 417
    .line 418
    if-eqz v5, :cond_1e

    .line 419
    .line 420
    invoke-virtual {v2, v3, v3}, Lׅ/dl0;->х(II)V

    .line 421
    .line 422
    .line 423
    :cond_1e
    iput-boolean v3, v0, Lׅ/rc1;->y:Z

    .line 424
    .line 425
    iget-boolean v2, v0, Lׅ/rc1;->K:Z

    .line 426
    .line 427
    if-eqz v2, :cond_1f

    .line 428
    .line 429
    invoke-virtual {v1, v0}, Landroid/view/View;->removeCallbacks(Ljava/lang/Runnable;)Z

    .line 430
    .line 431
    .line 432
    sget-object v2, Lׅ/t72;->В:Ljava/lang/reflect/Method;

    .line 433
    .line 434
    invoke-virtual {v1, v0}, Landroid/view/View;->postOnAnimation(Ljava/lang/Runnable;)V

    .line 435
    .line 436
    .line 437
    return-void

    .line 438
    :cond_1f
    invoke-virtual {v1, v3}, Landroidx/recyclerview/widget/RecyclerView;->Q(I)V

    .line 439
    .line 440
    .line 441
    invoke-virtual {v1}, Landroidx/recyclerview/widget/RecyclerView;->k()Lׅ/kx0;

    .line 442
    .line 443
    .line 444
    move-result-object v1

    .line 445
    invoke-virtual {v1, v4}, Lׅ/kx0;->Н(I)V

    .line 446
    .line 447
    .line 448
    return-void
.end method

.method public final В()V
    .locals 2

    .line 1
    iget-boolean v0, p0, Lׅ/rc1;->y:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    iput-boolean v0, p0, Lׅ/rc1;->K:Z

    .line 7
    .line 8
    return-void

    .line 9
    :cond_0
    iget-object v0, p0, Lׅ/rc1;->H:Landroidx/recyclerview/widget/RecyclerView;

    .line 10
    .line 11
    invoke-virtual {v0, p0}, Landroid/view/View;->removeCallbacks(Ljava/lang/Runnable;)Z

    .line 12
    .line 13
    .line 14
    sget-object v1, Lׅ/t72;->В:Ljava/lang/reflect/Method;

    .line 15
    .line 16
    invoke-virtual {v0, p0}, Landroid/view/View;->postOnAnimation(Ljava/lang/Runnable;)V

    .line 17
    .line 18
    .line 19
    return-void
.end method
