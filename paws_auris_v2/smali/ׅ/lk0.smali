.class public final Lׅ/lk0;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public A:Z

.field public B:Landroidx/recyclerview/widget/RecyclerView;

.field public H:F

.field public final K:Landroid/util/DisplayMetrics;

.field public P:I

.field public final X:Lׅ/e30;

.field public x:Z

.field public final y:Landroid/view/animation/LinearInterpolator;

.field public А:Lׅ/za1;

.field public В:I

.field public К:Landroid/graphics/PointF;

.field public Н:Z

.field public Р:I

.field public Х:Landroid/view/View;

.field public final у:Landroid/view/animation/DecelerateInterpolator;

.field public х:Z


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 3

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, -0x1

    .line 5
    iput v0, p0, Lׅ/lk0;->В:I

    .line 6
    .line 7
    new-instance v1, Lׅ/e30;

    .line 8
    .line 9
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 10
    .line 11
    .line 12
    iput v0, v1, Lׅ/e30;->A:I

    .line 13
    .line 14
    const/4 v0, 0x0

    .line 15
    iput-boolean v0, v1, Lׅ/e30;->х:Z

    .line 16
    .line 17
    iput v0, v1, Lׅ/e30;->Х:I

    .line 18
    .line 19
    iput v0, v1, Lׅ/e30;->В:I

    .line 20
    .line 21
    iput v0, v1, Lׅ/e30;->B:I

    .line 22
    .line 23
    const/high16 v2, -0x80000000

    .line 24
    .line 25
    iput v2, v1, Lׅ/e30;->А:I

    .line 26
    .line 27
    const/4 v2, 0x0

    .line 28
    iput-object v2, v1, Lׅ/e30;->X:Ljava/lang/Object;

    .line 29
    .line 30
    iput-object v1, p0, Lׅ/lk0;->X:Lׅ/e30;

    .line 31
    .line 32
    new-instance v1, Landroid/view/animation/LinearInterpolator;

    .line 33
    .line 34
    invoke-direct {v1}, Landroid/view/animation/LinearInterpolator;-><init>()V

    .line 35
    .line 36
    .line 37
    iput-object v1, p0, Lׅ/lk0;->y:Landroid/view/animation/LinearInterpolator;

    .line 38
    .line 39
    new-instance v1, Landroid/view/animation/DecelerateInterpolator;

    .line 40
    .line 41
    invoke-direct {v1}, Landroid/view/animation/DecelerateInterpolator;-><init>()V

    .line 42
    .line 43
    .line 44
    iput-object v1, p0, Lׅ/lk0;->у:Landroid/view/animation/DecelerateInterpolator;

    .line 45
    .line 46
    iput-boolean v0, p0, Lׅ/lk0;->Н:Z

    .line 47
    .line 48
    iput v0, p0, Lׅ/lk0;->Р:I

    .line 49
    .line 50
    iput v0, p0, Lׅ/lk0;->P:I

    .line 51
    .line 52
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    invoke-virtual {p1}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 57
    .line 58
    .line 59
    move-result-object p1

    .line 60
    iput-object p1, p0, Lׅ/lk0;->K:Landroid/util/DisplayMetrics;

    .line 61
    .line 62
    return-void
.end method

.method public static В(IIIII)I
    .locals 1

    .line 1
    const/4 v0, -0x1

    .line 2
    if-eq p4, v0, :cond_4

    .line 3
    .line 4
    if-eqz p4, :cond_1

    .line 5
    .line 6
    const/4 p0, 0x1

    .line 7
    if-ne p4, p0, :cond_0

    .line 8
    .line 9
    sub-int/2addr p3, p1

    .line 10
    return p3

    .line 11
    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 12
    .line 13
    const-string p1, "snap preference should be one of the constants defined in SmoothScroller, starting with SNAP_"

    .line 14
    .line 15
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    throw p0

    .line 19
    :cond_1
    sub-int/2addr p2, p0

    .line 20
    if-lez p2, :cond_2

    .line 21
    .line 22
    return p2

    .line 23
    :cond_2
    sub-int/2addr p3, p1

    .line 24
    if-gez p3, :cond_3

    .line 25
    .line 26
    return p3

    .line 27
    :cond_3
    const/4 p0, 0x0

    .line 28
    return p0

    .line 29
    :cond_4
    sub-int/2addr p2, p0

    .line 30
    return p2
.end method


# virtual methods
.method public final A(II)V
    .locals 13

    .line 1
    iget-object v0, p0, Lׅ/lk0;->B:Landroidx/recyclerview/widget/RecyclerView;

    .line 2
    .line 3
    iget v1, p0, Lׅ/lk0;->В:I

    .line 4
    .line 5
    const/4 v2, -0x1

    .line 6
    if-eq v1, v2, :cond_0

    .line 7
    .line 8
    if-nez v0, :cond_1

    .line 9
    .line 10
    :cond_0
    invoke-virtual {p0}, Lׅ/lk0;->х()V

    .line 11
    .line 12
    .line 13
    :cond_1
    iget-boolean v1, p0, Lׅ/lk0;->A:Z

    .line 14
    .line 15
    const/4 v3, 0x0

    .line 16
    const/4 v4, 0x0

    .line 17
    if-eqz v1, :cond_3

    .line 18
    .line 19
    iget-object v1, p0, Lׅ/lk0;->Х:Landroid/view/View;

    .line 20
    .line 21
    if-nez v1, :cond_3

    .line 22
    .line 23
    iget-object v1, p0, Lׅ/lk0;->А:Lׅ/za1;

    .line 24
    .line 25
    if-eqz v1, :cond_3

    .line 26
    .line 27
    iget v1, p0, Lׅ/lk0;->В:I

    .line 28
    .line 29
    invoke-virtual {p0, v1}, Lׅ/lk0;->А(I)Landroid/graphics/PointF;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    if-eqz v1, :cond_3

    .line 34
    .line 35
    iget v5, v1, Landroid/graphics/PointF;->x:F

    .line 36
    .line 37
    cmpl-float v6, v5, v4

    .line 38
    .line 39
    if-nez v6, :cond_2

    .line 40
    .line 41
    iget v6, v1, Landroid/graphics/PointF;->y:F

    .line 42
    .line 43
    cmpl-float v6, v6, v4

    .line 44
    .line 45
    if-eqz v6, :cond_3

    .line 46
    .line 47
    :cond_2
    invoke-static {v5}, Ljava/lang/Math;->signum(F)F

    .line 48
    .line 49
    .line 50
    move-result v5

    .line 51
    float-to-int v5, v5

    .line 52
    iget v1, v1, Landroid/graphics/PointF;->y:F

    .line 53
    .line 54
    invoke-static {v1}, Ljava/lang/Math;->signum(F)F

    .line 55
    .line 56
    .line 57
    move-result v1

    .line 58
    float-to-int v1, v1

    .line 59
    invoke-virtual {v0, v5, v1, v3}, Landroidx/recyclerview/widget/RecyclerView;->F(II[I)V

    .line 60
    .line 61
    .line 62
    :cond_3
    const/4 v1, 0x0

    .line 63
    iput-boolean v1, p0, Lׅ/lk0;->A:Z

    .line 64
    .line 65
    iget-object v5, p0, Lׅ/lk0;->Х:Landroid/view/View;

    .line 66
    .line 67
    const/4 v6, 0x1

    .line 68
    iget-object v7, p0, Lׅ/lk0;->X:Lׅ/e30;

    .line 69
    .line 70
    if-eqz v5, :cond_11

    .line 71
    .line 72
    iget-object v8, p0, Lׅ/lk0;->B:Landroidx/recyclerview/widget/RecyclerView;

    .line 73
    .line 74
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 75
    .line 76
    .line 77
    invoke-static {v5}, Landroidx/recyclerview/widget/RecyclerView;->f(Landroid/view/View;)Lׅ/gb1;

    .line 78
    .line 79
    .line 80
    move-result-object v5

    .line 81
    if-eqz v5, :cond_4

    .line 82
    .line 83
    invoke-virtual {v5}, Lׅ/gb1;->getLayoutPosition()I

    .line 84
    .line 85
    .line 86
    move-result v5

    .line 87
    goto :goto_0

    .line 88
    :cond_4
    const/4 v5, -0x1

    .line 89
    :goto_0
    iget v8, p0, Lׅ/lk0;->В:I

    .line 90
    .line 91
    if-ne v5, v8, :cond_10

    .line 92
    .line 93
    iget-object v3, p0, Lׅ/lk0;->Х:Landroid/view/View;

    .line 94
    .line 95
    iget-object v5, v0, Landroidx/recyclerview/widget/RecyclerView;->T:Lׅ/eb1;

    .line 96
    .line 97
    iget-object v5, p0, Lׅ/lk0;->К:Landroid/graphics/PointF;

    .line 98
    .line 99
    if-eqz v5, :cond_7

    .line 100
    .line 101
    iget v5, v5, Landroid/graphics/PointF;->x:F

    .line 102
    .line 103
    cmpl-float v5, v5, v4

    .line 104
    .line 105
    if-nez v5, :cond_5

    .line 106
    .line 107
    goto :goto_1

    .line 108
    :cond_5
    if-lez v5, :cond_6

    .line 109
    .line 110
    const/4 v5, 0x1

    .line 111
    goto :goto_2

    .line 112
    :cond_6
    const/4 v5, -0x1

    .line 113
    goto :goto_2

    .line 114
    :cond_7
    :goto_1
    const/4 v5, 0x0

    .line 115
    :goto_2
    iget-object v8, p0, Lׅ/lk0;->А:Lׅ/za1;

    .line 116
    .line 117
    if-eqz v8, :cond_9

    .line 118
    .line 119
    invoke-virtual {v8}, Lׅ/za1;->A()Z

    .line 120
    .line 121
    .line 122
    move-result v9

    .line 123
    if-nez v9, :cond_8

    .line 124
    .line 125
    goto :goto_3

    .line 126
    :cond_8
    invoke-virtual {v3}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 127
    .line 128
    .line 129
    move-result-object v9

    .line 130
    check-cast v9, Lׅ/ab1;

    .line 131
    .line 132
    invoke-virtual {v3}, Landroid/view/View;->getLeft()I

    .line 133
    .line 134
    .line 135
    move-result v10

    .line 136
    invoke-virtual {v3}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 137
    .line 138
    .line 139
    move-result-object v11

    .line 140
    check-cast v11, Lׅ/ab1;

    .line 141
    .line 142
    iget-object v11, v11, Lׅ/ab1;->B:Landroid/graphics/Rect;

    .line 143
    .line 144
    iget v11, v11, Landroid/graphics/Rect;->left:I

    .line 145
    .line 146
    sub-int/2addr v10, v11

    .line 147
    iget v11, v9, Landroid/view/ViewGroup$MarginLayoutParams;->leftMargin:I

    .line 148
    .line 149
    sub-int/2addr v10, v11

    .line 150
    invoke-virtual {v3}, Landroid/view/View;->getRight()I

    .line 151
    .line 152
    .line 153
    move-result v11

    .line 154
    invoke-virtual {v3}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 155
    .line 156
    .line 157
    move-result-object v12

    .line 158
    check-cast v12, Lׅ/ab1;

    .line 159
    .line 160
    iget-object v12, v12, Lׅ/ab1;->B:Landroid/graphics/Rect;

    .line 161
    .line 162
    iget v12, v12, Landroid/graphics/Rect;->right:I

    .line 163
    .line 164
    add-int/2addr v11, v12

    .line 165
    iget v9, v9, Landroid/view/ViewGroup$MarginLayoutParams;->rightMargin:I

    .line 166
    .line 167
    add-int/2addr v11, v9

    .line 168
    invoke-virtual {v8}, Lׅ/za1;->a()I

    .line 169
    .line 170
    .line 171
    move-result v9

    .line 172
    iget v12, v8, Lׅ/za1;->H:I

    .line 173
    .line 174
    invoke-virtual {v8}, Lׅ/za1;->b()I

    .line 175
    .line 176
    .line 177
    move-result v8

    .line 178
    sub-int/2addr v12, v8

    .line 179
    invoke-static {v10, v11, v9, v12, v5}, Lׅ/lk0;->В(IIIII)I

    .line 180
    .line 181
    .line 182
    move-result v5

    .line 183
    goto :goto_4

    .line 184
    :cond_9
    :goto_3
    const/4 v5, 0x0

    .line 185
    :goto_4
    iget-object v8, p0, Lׅ/lk0;->К:Landroid/graphics/PointF;

    .line 186
    .line 187
    if-eqz v8, :cond_b

    .line 188
    .line 189
    iget v8, v8, Landroid/graphics/PointF;->y:F

    .line 190
    .line 191
    cmpl-float v8, v8, v4

    .line 192
    .line 193
    if-nez v8, :cond_a

    .line 194
    .line 195
    goto :goto_5

    .line 196
    :cond_a
    if-lez v8, :cond_c

    .line 197
    .line 198
    const/4 v2, 0x1

    .line 199
    goto :goto_6

    .line 200
    :cond_b
    :goto_5
    const/4 v2, 0x0

    .line 201
    :cond_c
    :goto_6
    iget-object v8, p0, Lׅ/lk0;->А:Lׅ/za1;

    .line 202
    .line 203
    if-eqz v8, :cond_e

    .line 204
    .line 205
    invoke-virtual {v8}, Lׅ/za1;->х()Z

    .line 206
    .line 207
    .line 208
    move-result v9

    .line 209
    if-nez v9, :cond_d

    .line 210
    .line 211
    goto :goto_7

    .line 212
    :cond_d
    invoke-virtual {v3}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 213
    .line 214
    .line 215
    move-result-object v9

    .line 216
    check-cast v9, Lׅ/ab1;

    .line 217
    .line 218
    invoke-virtual {v3}, Landroid/view/View;->getTop()I

    .line 219
    .line 220
    .line 221
    move-result v10

    .line 222
    invoke-virtual {v3}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 223
    .line 224
    .line 225
    move-result-object v11

    .line 226
    check-cast v11, Lׅ/ab1;

    .line 227
    .line 228
    iget-object v11, v11, Lׅ/ab1;->B:Landroid/graphics/Rect;

    .line 229
    .line 230
    iget v11, v11, Landroid/graphics/Rect;->top:I

    .line 231
    .line 232
    sub-int/2addr v10, v11

    .line 233
    iget v11, v9, Landroid/view/ViewGroup$MarginLayoutParams;->topMargin:I

    .line 234
    .line 235
    sub-int/2addr v10, v11

    .line 236
    invoke-virtual {v3}, Landroid/view/View;->getBottom()I

    .line 237
    .line 238
    .line 239
    move-result v11

    .line 240
    invoke-virtual {v3}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 241
    .line 242
    .line 243
    move-result-object v3

    .line 244
    check-cast v3, Lׅ/ab1;

    .line 245
    .line 246
    iget-object v3, v3, Lׅ/ab1;->B:Landroid/graphics/Rect;

    .line 247
    .line 248
    iget v3, v3, Landroid/graphics/Rect;->bottom:I

    .line 249
    .line 250
    add-int/2addr v11, v3

    .line 251
    iget v3, v9, Landroid/view/ViewGroup$MarginLayoutParams;->bottomMargin:I

    .line 252
    .line 253
    add-int/2addr v11, v3

    .line 254
    invoke-virtual {v8}, Lׅ/za1;->d()I

    .line 255
    .line 256
    .line 257
    move-result v3

    .line 258
    iget v9, v8, Lׅ/za1;->Р:I

    .line 259
    .line 260
    invoke-virtual {v8}, Lׅ/za1;->с()I

    .line 261
    .line 262
    .line 263
    move-result v8

    .line 264
    sub-int/2addr v9, v8

    .line 265
    invoke-static {v10, v11, v3, v9, v2}, Lׅ/lk0;->В(IIIII)I

    .line 266
    .line 267
    .line 268
    move-result v2

    .line 269
    goto :goto_8

    .line 270
    :cond_e
    :goto_7
    const/4 v2, 0x0

    .line 271
    :goto_8
    mul-int v3, v5, v5

    .line 272
    .line 273
    mul-int v8, v2, v2

    .line 274
    .line 275
    add-int/2addr v8, v3

    .line 276
    int-to-double v8, v8

    .line 277
    invoke-static {v8, v9}, Ljava/lang/Math;->sqrt(D)D

    .line 278
    .line 279
    .line 280
    move-result-wide v8

    .line 281
    double-to-int v3, v8

    .line 282
    invoke-virtual {p0, v3}, Lׅ/lk0;->B(I)I

    .line 283
    .line 284
    .line 285
    move-result v3

    .line 286
    int-to-double v8, v3

    .line 287
    const-wide v10, 0x3fd57a786c22680aL    # 0.3356

    .line 288
    .line 289
    .line 290
    .line 291
    .line 292
    div-double/2addr v8, v10

    .line 293
    invoke-static {v8, v9}, Ljava/lang/Math;->ceil(D)D

    .line 294
    .line 295
    .line 296
    move-result-wide v8

    .line 297
    double-to-int v3, v8

    .line 298
    if-lez v3, :cond_f

    .line 299
    .line 300
    neg-int v5, v5

    .line 301
    neg-int v2, v2

    .line 302
    iput v5, v7, Lׅ/e30;->В:I

    .line 303
    .line 304
    iput v2, v7, Lׅ/e30;->B:I

    .line 305
    .line 306
    iput v3, v7, Lׅ/e30;->А:I

    .line 307
    .line 308
    iget-object v2, p0, Lׅ/lk0;->у:Landroid/view/animation/DecelerateInterpolator;

    .line 309
    .line 310
    iput-object v2, v7, Lׅ/e30;->X:Ljava/lang/Object;

    .line 311
    .line 312
    iput-boolean v6, v7, Lׅ/e30;->х:Z

    .line 313
    .line 314
    :cond_f
    invoke-virtual {v7, v0}, Lׅ/e30;->В(Landroidx/recyclerview/widget/RecyclerView;)V

    .line 315
    .line 316
    .line 317
    invoke-virtual {p0}, Lׅ/lk0;->х()V

    .line 318
    .line 319
    .line 320
    goto :goto_9

    .line 321
    :cond_10
    const-string v2, "RecyclerView"

    .line 322
    .line 323
    const-string v5, "Passed over target position while smooth scrolling."

    .line 324
    .line 325
    invoke-static {v2, v5}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 326
    .line 327
    .line 328
    iput-object v3, p0, Lׅ/lk0;->Х:Landroid/view/View;

    .line 329
    .line 330
    :cond_11
    :goto_9
    iget-boolean v2, p0, Lׅ/lk0;->х:Z

    .line 331
    .line 332
    if-eqz v2, :cond_19

    .line 333
    .line 334
    iget-object v2, v0, Landroidx/recyclerview/widget/RecyclerView;->T:Lׅ/eb1;

    .line 335
    .line 336
    iget-object v2, p0, Lׅ/lk0;->B:Landroidx/recyclerview/widget/RecyclerView;

    .line 337
    .line 338
    iget-object v2, v2, Landroidx/recyclerview/widget/RecyclerView;->O:Lׅ/za1;

    .line 339
    .line 340
    invoke-virtual {v2}, Lׅ/za1;->o()I

    .line 341
    .line 342
    .line 343
    move-result v2

    .line 344
    if-nez v2, :cond_12

    .line 345
    .line 346
    invoke-virtual {p0}, Lׅ/lk0;->х()V

    .line 347
    .line 348
    .line 349
    goto/16 :goto_b

    .line 350
    .line 351
    :cond_12
    iget v2, p0, Lׅ/lk0;->Р:I

    .line 352
    .line 353
    sub-int p1, v2, p1

    .line 354
    .line 355
    mul-int v2, v2, p1

    .line 356
    .line 357
    if-gtz v2, :cond_13

    .line 358
    .line 359
    const/4 p1, 0x0

    .line 360
    :cond_13
    iput p1, p0, Lׅ/lk0;->Р:I

    .line 361
    .line 362
    iget v2, p0, Lׅ/lk0;->P:I

    .line 363
    .line 364
    sub-int p2, v2, p2

    .line 365
    .line 366
    mul-int v2, v2, p2

    .line 367
    .line 368
    if-gtz v2, :cond_14

    .line 369
    .line 370
    const/4 p2, 0x0

    .line 371
    :cond_14
    iput p2, p0, Lׅ/lk0;->P:I

    .line 372
    .line 373
    if-nez p1, :cond_17

    .line 374
    .line 375
    if-nez p2, :cond_17

    .line 376
    .line 377
    iget p1, p0, Lׅ/lk0;->В:I

    .line 378
    .line 379
    invoke-virtual {p0, p1}, Lׅ/lk0;->А(I)Landroid/graphics/PointF;

    .line 380
    .line 381
    .line 382
    move-result-object p1

    .line 383
    if-eqz p1, :cond_16

    .line 384
    .line 385
    iget p2, p1, Landroid/graphics/PointF;->x:F

    .line 386
    .line 387
    cmpl-float v2, p2, v4

    .line 388
    .line 389
    if-nez v2, :cond_15

    .line 390
    .line 391
    iget v2, p1, Landroid/graphics/PointF;->y:F

    .line 392
    .line 393
    cmpl-float v2, v2, v4

    .line 394
    .line 395
    if-nez v2, :cond_15

    .line 396
    .line 397
    goto :goto_a

    .line 398
    :cond_15
    mul-float p2, p2, p2

    .line 399
    .line 400
    iget v2, p1, Landroid/graphics/PointF;->y:F

    .line 401
    .line 402
    mul-float v2, v2, v2

    .line 403
    .line 404
    add-float/2addr v2, p2

    .line 405
    float-to-double v2, v2

    .line 406
    invoke-static {v2, v3}, Ljava/lang/Math;->sqrt(D)D

    .line 407
    .line 408
    .line 409
    move-result-wide v2

    .line 410
    double-to-float p2, v2

    .line 411
    iget v2, p1, Landroid/graphics/PointF;->x:F

    .line 412
    .line 413
    div-float/2addr v2, p2

    .line 414
    iput v2, p1, Landroid/graphics/PointF;->x:F

    .line 415
    .line 416
    iget v3, p1, Landroid/graphics/PointF;->y:F

    .line 417
    .line 418
    div-float/2addr v3, p2

    .line 419
    iput v3, p1, Landroid/graphics/PointF;->y:F

    .line 420
    .line 421
    iput-object p1, p0, Lׅ/lk0;->К:Landroid/graphics/PointF;

    .line 422
    .line 423
    const p1, 0x461c4000    # 10000.0f

    .line 424
    .line 425
    .line 426
    mul-float v2, v2, p1

    .line 427
    .line 428
    float-to-int p2, v2

    .line 429
    iput p2, p0, Lׅ/lk0;->Р:I

    .line 430
    .line 431
    mul-float v3, v3, p1

    .line 432
    .line 433
    float-to-int p1, v3

    .line 434
    iput p1, p0, Lׅ/lk0;->P:I

    .line 435
    .line 436
    const/16 p1, 0x2710

    .line 437
    .line 438
    invoke-virtual {p0, p1}, Lׅ/lk0;->B(I)I

    .line 439
    .line 440
    .line 441
    move-result p1

    .line 442
    iget p2, p0, Lׅ/lk0;->Р:I

    .line 443
    .line 444
    int-to-float p2, p2

    .line 445
    const v2, 0x3f99999a    # 1.2f

    .line 446
    .line 447
    .line 448
    mul-float p2, p2, v2

    .line 449
    .line 450
    float-to-int p2, p2

    .line 451
    iget v3, p0, Lׅ/lk0;->P:I

    .line 452
    .line 453
    int-to-float v3, v3

    .line 454
    mul-float v3, v3, v2

    .line 455
    .line 456
    float-to-int v3, v3

    .line 457
    int-to-float p1, p1

    .line 458
    mul-float p1, p1, v2

    .line 459
    .line 460
    float-to-int p1, p1

    .line 461
    iput p2, v7, Lׅ/e30;->В:I

    .line 462
    .line 463
    iput v3, v7, Lׅ/e30;->B:I

    .line 464
    .line 465
    iput p1, v7, Lׅ/e30;->А:I

    .line 466
    .line 467
    iget-object p1, p0, Lׅ/lk0;->y:Landroid/view/animation/LinearInterpolator;

    .line 468
    .line 469
    iput-object p1, v7, Lׅ/e30;->X:Ljava/lang/Object;

    .line 470
    .line 471
    iput-boolean v6, v7, Lׅ/e30;->х:Z

    .line 472
    .line 473
    goto :goto_b

    .line 474
    :cond_16
    :goto_a
    iget p1, p0, Lׅ/lk0;->В:I

    .line 475
    .line 476
    iput p1, v7, Lׅ/e30;->A:I

    .line 477
    .line 478
    invoke-virtual {p0}, Lׅ/lk0;->х()V

    .line 479
    .line 480
    .line 481
    :cond_17
    :goto_b
    iget p1, v7, Lׅ/e30;->A:I

    .line 482
    .line 483
    if-ltz p1, :cond_18

    .line 484
    .line 485
    const/4 v1, 0x1

    .line 486
    :cond_18
    invoke-virtual {v7, v0}, Lׅ/e30;->В(Landroidx/recyclerview/widget/RecyclerView;)V

    .line 487
    .line 488
    .line 489
    if-eqz v1, :cond_19

    .line 490
    .line 491
    iget-boolean p1, p0, Lׅ/lk0;->х:Z

    .line 492
    .line 493
    if-eqz p1, :cond_19

    .line 494
    .line 495
    iput-boolean v6, p0, Lׅ/lk0;->A:Z

    .line 496
    .line 497
    iget-object p1, v0, Landroidx/recyclerview/widget/RecyclerView;->Q:Lׅ/fb1;

    .line 498
    .line 499
    invoke-virtual {p1}, Lׅ/fb1;->В()V

    .line 500
    .line 501
    .line 502
    :cond_19
    return-void
.end method

.method public final B(I)I
    .locals 2

    .line 1
    invoke-static {p1}, Ljava/lang/Math;->abs(I)I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    int-to-float p1, p1

    .line 6
    iget-boolean v0, p0, Lׅ/lk0;->Н:Z

    .line 7
    .line 8
    if-nez v0, :cond_0

    .line 9
    .line 10
    iget-object v0, p0, Lׅ/lk0;->K:Landroid/util/DisplayMetrics;

    .line 11
    .line 12
    iget v0, v0, Landroid/util/DisplayMetrics;->densityDpi:I

    .line 13
    .line 14
    int-to-float v0, v0

    .line 15
    const/high16 v1, 0x41c80000    # 25.0f

    .line 16
    .line 17
    div-float/2addr v1, v0

    .line 18
    iput v1, p0, Lׅ/lk0;->H:F

    .line 19
    .line 20
    const/4 v0, 0x1

    .line 21
    iput-boolean v0, p0, Lׅ/lk0;->Н:Z

    .line 22
    .line 23
    :cond_0
    iget v0, p0, Lׅ/lk0;->H:F

    .line 24
    .line 25
    mul-float p1, p1, v0

    .line 26
    .line 27
    float-to-double v0, p1

    .line 28
    invoke-static {v0, v1}, Ljava/lang/Math;->ceil(D)D

    .line 29
    .line 30
    .line 31
    move-result-wide v0

    .line 32
    double-to-int p1, v0

    .line 33
    return p1
.end method

.method public final А(I)Landroid/graphics/PointF;
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/lk0;->А:Lׅ/za1;

    .line 2
    .line 3
    instance-of v1, v0, Lׅ/db1;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    check-cast v0, Lׅ/db1;

    .line 8
    .line 9
    invoke-interface {v0, p1}, Lׅ/db1;->В(I)Landroid/graphics/PointF;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1

    .line 14
    :cond_0
    new-instance p1, Ljava/lang/StringBuilder;

    .line 15
    .line 16
    const-string v0, "You should override computeScrollVectorForPosition when the LayoutManager does not implement "

    .line 17
    .line 18
    invoke-direct {p1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    const-class v0, Lׅ/db1;

    .line 22
    .line 23
    invoke-virtual {v0}, Ljava/lang/Class;->getCanonicalName()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    const-string v0, "RecyclerView"

    .line 35
    .line 36
    invoke-static {v0, p1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 37
    .line 38
    .line 39
    const/4 p1, 0x0

    .line 40
    return-object p1
.end method

.method public final х()V
    .locals 4

    .line 1
    iget-boolean v0, p0, Lׅ/lk0;->х:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    const/4 v0, 0x0

    .line 7
    iput-boolean v0, p0, Lׅ/lk0;->х:Z

    .line 8
    .line 9
    iput v0, p0, Lׅ/lk0;->P:I

    .line 10
    .line 11
    iput v0, p0, Lׅ/lk0;->Р:I

    .line 12
    .line 13
    const/4 v1, 0x0

    .line 14
    iput-object v1, p0, Lׅ/lk0;->К:Landroid/graphics/PointF;

    .line 15
    .line 16
    iget-object v2, p0, Lׅ/lk0;->B:Landroidx/recyclerview/widget/RecyclerView;

    .line 17
    .line 18
    iget-object v2, v2, Landroidx/recyclerview/widget/RecyclerView;->T:Lׅ/eb1;

    .line 19
    .line 20
    const/4 v3, -0x1

    .line 21
    iput v3, v2, Lׅ/eb1;->В:I

    .line 22
    .line 23
    iput-object v1, p0, Lׅ/lk0;->Х:Landroid/view/View;

    .line 24
    .line 25
    iput v3, p0, Lׅ/lk0;->В:I

    .line 26
    .line 27
    iput-boolean v0, p0, Lׅ/lk0;->A:Z

    .line 28
    .line 29
    iget-object v0, p0, Lׅ/lk0;->А:Lׅ/za1;

    .line 30
    .line 31
    iget-object v2, v0, Lׅ/za1;->х:Lׅ/lk0;

    .line 32
    .line 33
    if-ne v2, p0, :cond_1

    .line 34
    .line 35
    iput-object v1, v0, Lׅ/za1;->х:Lׅ/lk0;

    .line 36
    .line 37
    :cond_1
    iput-object v1, p0, Lׅ/lk0;->А:Lׅ/za1;

    .line 38
    .line 39
    iput-object v1, p0, Lׅ/lk0;->B:Landroidx/recyclerview/widget/RecyclerView;

    .line 40
    .line 41
    return-void
.end method
