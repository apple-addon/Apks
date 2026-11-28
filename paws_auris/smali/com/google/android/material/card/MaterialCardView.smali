.class public Lcom/google/android/material/card/MaterialCardView;
.super Lׅ/mj;
.source "_"

# interfaces
.implements Landroid/widget/Checkable;
.implements Lׅ/wu1;


# static fields
.field public static final p:[I

.field public static final О:[I


# instance fields
.field public final P:Z

.field public final Р:Lׅ/hq0;

.field public р:Z


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const v0, 0x101009f

    .line 2
    .line 3
    .line 4
    filled-new-array {v0}, [I

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    sput-object v0, Lcom/google/android/material/card/MaterialCardView;->p:[I

    .line 9
    .line 10
    const v0, 0x10100a0

    .line 11
    .line 12
    .line 13
    filled-new-array {v0}, [I

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    sput-object v0, Lcom/google/android/material/card/MaterialCardView;->О:[I

    .line 18
    .line 19
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 12

    .line 1
    const v0, 0x7f0e0a58

    .line 2
    .line 3
    .line 4
    const v4, 0x7f010b44

    .line 5
    .line 6
    .line 7
    invoke-static {p1, p2, v4, v0}, Lׅ/u31;->v(Landroid/content/Context;Landroid/util/AttributeSet;II)Landroid/content/Context;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-direct {p0, p1, p2}, Lׅ/mj;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    .line 12
    .line 13
    .line 14
    const/4 p1, 0x0

    .line 15
    iput-boolean p1, p0, Lcom/google/android/material/card/MaterialCardView;->р:Z

    .line 16
    .line 17
    const/4 v0, 0x1

    .line 18
    iput-boolean v0, p0, Lcom/google/android/material/card/MaterialCardView;->P:Z

    .line 19
    .line 20
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    const v5, 0x7f0e0a58

    .line 25
    .line 26
    .line 27
    new-array v6, p1, [I

    .line 28
    .line 29
    sget-object v3, Lׅ/va1;->p:[I

    .line 30
    .line 31
    move-object v2, p2

    .line 32
    invoke-static/range {v1 .. v6}, Lׅ/uh;->T(Landroid/content/Context;Landroid/util/AttributeSet;[III[I)Landroid/content/res/TypedArray;

    .line 33
    .line 34
    .line 35
    move-result-object p2

    .line 36
    new-instance v1, Lׅ/hq0;

    .line 37
    .line 38
    invoke-direct {v1, p0, v2}, Lׅ/hq0;-><init>(Lcom/google/android/material/card/MaterialCardView;Landroid/util/AttributeSet;)V

    .line 39
    .line 40
    .line 41
    iput-object v1, p0, Lcom/google/android/material/card/MaterialCardView;->Р:Lׅ/hq0;

    .line 42
    .line 43
    iget-object v2, p0, Lׅ/mj;->K:Lׅ/i7;

    .line 44
    .line 45
    iget-object v2, v2, Lׅ/i7;->A:Ljava/lang/Object;

    .line 46
    .line 47
    check-cast v2, Landroid/graphics/drawable/Drawable;

    .line 48
    .line 49
    check-cast v2, Lׅ/uk1;

    .line 50
    .line 51
    iget-object v2, v2, Lׅ/uk1;->x:Landroid/content/res/ColorStateList;

    .line 52
    .line 53
    iget-object v3, v1, Lׅ/hq0;->А:Lׅ/nq0;

    .line 54
    .line 55
    invoke-virtual {v3, v2}, Lׅ/nq0;->К(Landroid/content/res/ColorStateList;)V

    .line 56
    .line 57
    .line 58
    iget-object v2, p0, Lׅ/mj;->x:Landroid/graphics/Rect;

    .line 59
    .line 60
    iget v4, v2, Landroid/graphics/Rect;->left:I

    .line 61
    .line 62
    iget v5, v2, Landroid/graphics/Rect;->top:I

    .line 63
    .line 64
    iget v6, v2, Landroid/graphics/Rect;->right:I

    .line 65
    .line 66
    iget v2, v2, Landroid/graphics/Rect;->bottom:I

    .line 67
    .line 68
    iget-object v7, v1, Lׅ/hq0;->B:Landroid/graphics/Rect;

    .line 69
    .line 70
    invoke-virtual {v7, v4, v5, v6, v2}, Landroid/graphics/Rect;->set(IIII)V

    .line 71
    .line 72
    .line 73
    iget-object v2, v1, Lׅ/hq0;->В:Lcom/google/android/material/card/MaterialCardView;

    .line 74
    .line 75
    iget-boolean v4, v2, Lׅ/mj;->A:Z

    .line 76
    .line 77
    iget-object v5, v2, Lׅ/mj;->K:Lׅ/i7;

    .line 78
    .line 79
    const/4 v6, 0x0

    .line 80
    if-eqz v4, :cond_0

    .line 81
    .line 82
    iget-object v4, v3, Lׅ/nq0;->B:Lׅ/mq0;

    .line 83
    .line 84
    iget-object v4, v4, Lׅ/mq0;->В:Lׅ/lu1;

    .line 85
    .line 86
    invoke-virtual {v3}, Lׅ/nq0;->X()Landroid/graphics/RectF;

    .line 87
    .line 88
    .line 89
    move-result-object v8

    .line 90
    invoke-virtual {v4, v8}, Lׅ/lu1;->х(Landroid/graphics/RectF;)Z

    .line 91
    .line 92
    .line 93
    move-result v4

    .line 94
    if-nez v4, :cond_0

    .line 95
    .line 96
    goto :goto_0

    .line 97
    :cond_0
    invoke-virtual {v1}, Lׅ/hq0;->Х()Z

    .line 98
    .line 99
    .line 100
    move-result v4

    .line 101
    if-eqz v4, :cond_1

    .line 102
    .line 103
    :goto_0
    invoke-virtual {v1}, Lׅ/hq0;->В()F

    .line 104
    .line 105
    .line 106
    move-result v4

    .line 107
    goto :goto_1

    .line 108
    :cond_1
    const/4 v4, 0x0

    .line 109
    :goto_1
    iget-boolean v8, v2, Lׅ/mj;->A:Z

    .line 110
    .line 111
    if-eqz v8, :cond_2

    .line 112
    .line 113
    iget-boolean v8, v2, Lׅ/mj;->B:Z

    .line 114
    .line 115
    if-eqz v8, :cond_2

    .line 116
    .line 117
    const-wide/high16 v8, 0x3ff0000000000000L    # 1.0

    .line 118
    .line 119
    sget-wide v10, Lׅ/hq0;->О:D

    .line 120
    .line 121
    sub-double/2addr v8, v10

    .line 122
    iget-object v6, v5, Lׅ/i7;->A:Ljava/lang/Object;

    .line 123
    .line 124
    check-cast v6, Landroid/graphics/drawable/Drawable;

    .line 125
    .line 126
    check-cast v6, Lׅ/uk1;

    .line 127
    .line 128
    iget v6, v6, Lׅ/uk1;->В:F

    .line 129
    .line 130
    float-to-double v10, v6

    .line 131
    mul-double v8, v8, v10

    .line 132
    .line 133
    double-to-float v6, v8

    .line 134
    :cond_2
    sub-float/2addr v4, v6

    .line 135
    float-to-int v4, v4

    .line 136
    iget v6, v7, Landroid/graphics/Rect;->left:I

    .line 137
    .line 138
    add-int/2addr v6, v4

    .line 139
    iget v8, v7, Landroid/graphics/Rect;->top:I

    .line 140
    .line 141
    add-int/2addr v8, v4

    .line 142
    iget v9, v7, Landroid/graphics/Rect;->right:I

    .line 143
    .line 144
    add-int/2addr v9, v4

    .line 145
    iget v7, v7, Landroid/graphics/Rect;->bottom:I

    .line 146
    .line 147
    add-int/2addr v7, v4

    .line 148
    iget-object v4, v2, Lׅ/mj;->x:Landroid/graphics/Rect;

    .line 149
    .line 150
    invoke-virtual {v4, v6, v8, v9, v7}, Landroid/graphics/Rect;->set(IIII)V

    .line 151
    .line 152
    .line 153
    iget-object v4, v5, Lׅ/i7;->X:Ljava/lang/Object;

    .line 154
    .line 155
    check-cast v4, Lׅ/mj;

    .line 156
    .line 157
    iget-boolean v6, v4, Lׅ/mj;->B:Z

    .line 158
    .line 159
    if-nez v6, :cond_3

    .line 160
    .line 161
    invoke-virtual {v5, p1, p1, p1, p1}, Lׅ/i7;->h(IIII)V

    .line 162
    .line 163
    .line 164
    goto :goto_2

    .line 165
    :cond_3
    iget-object v6, v5, Lׅ/i7;->A:Ljava/lang/Object;

    .line 166
    .line 167
    check-cast v6, Landroid/graphics/drawable/Drawable;

    .line 168
    .line 169
    check-cast v6, Lׅ/uk1;

    .line 170
    .line 171
    iget v7, v6, Lׅ/uk1;->х:F

    .line 172
    .line 173
    iget v6, v6, Lׅ/uk1;->В:F

    .line 174
    .line 175
    iget-boolean v4, v4, Lׅ/mj;->A:Z

    .line 176
    .line 177
    invoke-static {v7, v6, v4}, Lׅ/vk1;->В(FFZ)F

    .line 178
    .line 179
    .line 180
    move-result v4

    .line 181
    float-to-double v8, v4

    .line 182
    invoke-static {v8, v9}, Ljava/lang/Math;->ceil(D)D

    .line 183
    .line 184
    .line 185
    move-result-wide v8

    .line 186
    double-to-int v4, v8

    .line 187
    iget-object v8, v5, Lׅ/i7;->X:Ljava/lang/Object;

    .line 188
    .line 189
    check-cast v8, Lׅ/mj;

    .line 190
    .line 191
    iget-boolean v8, v8, Lׅ/mj;->A:Z

    .line 192
    .line 193
    invoke-static {v7, v6, v8}, Lׅ/vk1;->B(FFZ)F

    .line 194
    .line 195
    .line 196
    move-result v6

    .line 197
    float-to-double v6, v6

    .line 198
    invoke-static {v6, v7}, Ljava/lang/Math;->ceil(D)D

    .line 199
    .line 200
    .line 201
    move-result-wide v6

    .line 202
    double-to-int v6, v6

    .line 203
    invoke-virtual {v5, v4, v6, v4, v6}, Lׅ/i7;->h(IIII)V

    .line 204
    .line 205
    .line 206
    :goto_2
    invoke-virtual {v2}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 207
    .line 208
    .line 209
    move-result-object v4

    .line 210
    const/4 v5, 0x2

    .line 211
    invoke-static {v5, v4, p2}, Lׅ/qq0;->с(ILandroid/content/Context;Landroid/content/res/TypedArray;)Landroid/content/res/ColorStateList;

    .line 212
    .line 213
    .line 214
    move-result-object v4

    .line 215
    iput-object v4, v1, Lׅ/hq0;->Н:Landroid/content/res/ColorStateList;

    .line 216
    .line 217
    if-nez v4, :cond_4

    .line 218
    .line 219
    const/4 v4, -0x1

    .line 220
    invoke-static {v4}, Landroid/content/res/ColorStateList;->valueOf(I)Landroid/content/res/ColorStateList;

    .line 221
    .line 222
    .line 223
    move-result-object v4

    .line 224
    iput-object v4, v1, Lׅ/hq0;->Н:Landroid/content/res/ColorStateList;

    .line 225
    .line 226
    :cond_4
    invoke-virtual {p2, v0, p1}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 227
    .line 228
    .line 229
    move-result v0

    .line 230
    iput v0, v1, Lׅ/hq0;->X:I

    .line 231
    .line 232
    invoke-virtual {p2, p1, p1}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    .line 233
    .line 234
    .line 235
    move-result v0

    .line 236
    iput-boolean v0, v1, Lׅ/hq0;->p:Z

    .line 237
    .line 238
    invoke-virtual {v2, v0}, Landroid/view/View;->setLongClickable(Z)V

    .line 239
    .line 240
    .line 241
    invoke-virtual {v2}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 242
    .line 243
    .line 244
    move-result-object v0

    .line 245
    const/4 v4, 0x7

    .line 246
    invoke-static {v4, v0, p2}, Lׅ/qq0;->с(ILandroid/content/Context;Landroid/content/res/TypedArray;)Landroid/content/res/ColorStateList;

    .line 247
    .line 248
    .line 249
    move-result-object v0

    .line 250
    iput-object v0, v1, Lׅ/hq0;->К:Landroid/content/res/ColorStateList;

    .line 251
    .line 252
    invoke-virtual {v2}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 253
    .line 254
    .line 255
    move-result-object v0

    .line 256
    const/4 v4, 0x4

    .line 257
    invoke-static {v4, v0, p2}, Lׅ/qq0;->g(ILandroid/content/Context;Landroid/content/res/TypedArray;)Landroid/graphics/drawable/Drawable;

    .line 258
    .line 259
    .line 260
    move-result-object v0

    .line 261
    iput-object v0, v1, Lׅ/hq0;->y:Landroid/graphics/drawable/Drawable;

    .line 262
    .line 263
    if-eqz v0, :cond_6

    .line 264
    .line 265
    invoke-static {v0}, Lׅ/cm2;->E(Landroid/graphics/drawable/Drawable;)Landroid/graphics/drawable/Drawable;

    .line 266
    .line 267
    .line 268
    move-result-object v0

    .line 269
    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->mutate()Landroid/graphics/drawable/Drawable;

    .line 270
    .line 271
    .line 272
    move-result-object v0

    .line 273
    iput-object v0, v1, Lׅ/hq0;->y:Landroid/graphics/drawable/Drawable;

    .line 274
    .line 275
    iget-object v4, v1, Lׅ/hq0;->К:Landroid/content/res/ColorStateList;

    .line 276
    .line 277
    invoke-virtual {v0, v4}, Landroid/graphics/drawable/Drawable;->setTintList(Landroid/content/res/ColorStateList;)V

    .line 278
    .line 279
    .line 280
    iget-boolean v0, v2, Lcom/google/android/material/card/MaterialCardView;->р:Z

    .line 281
    .line 282
    iget-object v4, v1, Lׅ/hq0;->y:Landroid/graphics/drawable/Drawable;

    .line 283
    .line 284
    if-eqz v4, :cond_6

    .line 285
    .line 286
    if-eqz v0, :cond_5

    .line 287
    .line 288
    const/16 v0, 0xff

    .line 289
    .line 290
    goto :goto_3

    .line 291
    :cond_5
    const/4 v0, 0x0

    .line 292
    :goto_3
    invoke-virtual {v4, v0}, Landroid/graphics/drawable/Drawable;->setAlpha(I)V

    .line 293
    .line 294
    .line 295
    :cond_6
    iget-object v0, v1, Lׅ/hq0;->Р:Landroid/graphics/drawable/LayerDrawable;

    .line 296
    .line 297
    if-eqz v0, :cond_7

    .line 298
    .line 299
    const v4, 0x7f0d063a

    .line 300
    .line 301
    .line 302
    iget-object v5, v1, Lׅ/hq0;->y:Landroid/graphics/drawable/Drawable;

    .line 303
    .line 304
    invoke-virtual {v0, v4, v5}, Landroid/graphics/drawable/LayerDrawable;->setDrawableByLayerId(ILandroid/graphics/drawable/Drawable;)Z

    .line 305
    .line 306
    .line 307
    :cond_7
    const/4 v0, 0x6

    .line 308
    invoke-virtual {p2, v0, p1}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 309
    .line 310
    .line 311
    move-result v0

    .line 312
    iput v0, v1, Lׅ/hq0;->Х:I

    .line 313
    .line 314
    const/4 v0, 0x5

    .line 315
    invoke-virtual {p2, v0, p1}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 316
    .line 317
    .line 318
    move-result v0

    .line 319
    iput v0, v1, Lׅ/hq0;->х:I

    .line 320
    .line 321
    invoke-virtual {v2}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 322
    .line 323
    .line 324
    move-result-object v0

    .line 325
    const/16 v4, 0x8

    .line 326
    .line 327
    invoke-static {v4, v0, p2}, Lׅ/qq0;->с(ILandroid/content/Context;Landroid/content/res/TypedArray;)Landroid/content/res/ColorStateList;

    .line 328
    .line 329
    .line 330
    move-result-object v0

    .line 331
    iput-object v0, v1, Lׅ/hq0;->у:Landroid/content/res/ColorStateList;

    .line 332
    .line 333
    if-nez v0, :cond_8

    .line 334
    .line 335
    const v0, 0x7f010058

    .line 336
    .line 337
    .line 338
    invoke-static {v2, v0}, Lׅ/vs;->р(Landroid/view/View;I)I

    .line 339
    .line 340
    .line 341
    move-result v0

    .line 342
    invoke-static {v0}, Landroid/content/res/ColorStateList;->valueOf(I)Landroid/content/res/ColorStateList;

    .line 343
    .line 344
    .line 345
    move-result-object v0

    .line 346
    iput-object v0, v1, Lׅ/hq0;->у:Landroid/content/res/ColorStateList;

    .line 347
    .line 348
    :cond_8
    invoke-virtual {v2}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 349
    .line 350
    .line 351
    move-result-object v0

    .line 352
    const/4 v4, 0x3

    .line 353
    invoke-static {v4, v0, p2}, Lׅ/qq0;->с(ILandroid/content/Context;Landroid/content/res/TypedArray;)Landroid/content/res/ColorStateList;

    .line 354
    .line 355
    .line 356
    move-result-object v0

    .line 357
    if-nez v0, :cond_9

    .line 358
    .line 359
    invoke-static {p1}, Landroid/content/res/ColorStateList;->valueOf(I)Landroid/content/res/ColorStateList;

    .line 360
    .line 361
    .line 362
    move-result-object v0

    .line 363
    :cond_9
    iget-object p1, v1, Lׅ/hq0;->A:Lׅ/nq0;

    .line 364
    .line 365
    invoke-virtual {p1, v0}, Lׅ/nq0;->К(Landroid/content/res/ColorStateList;)V

    .line 366
    .line 367
    .line 368
    sget-object v0, Lׅ/mk1;->В:[I

    .line 369
    .line 370
    iget-object v0, v1, Lׅ/hq0;->H:Landroid/graphics/drawable/RippleDrawable;

    .line 371
    .line 372
    if-eqz v0, :cond_a

    .line 373
    .line 374
    iget-object v4, v1, Lׅ/hq0;->у:Landroid/content/res/ColorStateList;

    .line 375
    .line 376
    invoke-virtual {v0, v4}, Landroid/graphics/drawable/RippleDrawable;->setColor(Landroid/content/res/ColorStateList;)V

    .line 377
    .line 378
    .line 379
    :cond_a
    iget-object v0, v2, Lׅ/mj;->K:Lׅ/i7;

    .line 380
    .line 381
    iget-object v0, v0, Lׅ/i7;->X:Ljava/lang/Object;

    .line 382
    .line 383
    check-cast v0, Lׅ/mj;

    .line 384
    .line 385
    invoke-virtual {v0}, Landroid/view/View;->getElevation()F

    .line 386
    .line 387
    .line 388
    move-result v0

    .line 389
    invoke-virtual {v3, v0}, Lׅ/nq0;->у(F)V

    .line 390
    .line 391
    .line 392
    iget v0, v1, Lׅ/hq0;->X:I

    .line 393
    .line 394
    int-to-float v0, v0

    .line 395
    iget-object v4, v1, Lׅ/hq0;->Н:Landroid/content/res/ColorStateList;

    .line 396
    .line 397
    iget-object v5, p1, Lׅ/nq0;->B:Lׅ/mq0;

    .line 398
    .line 399
    iput v0, v5, Lׅ/mq0;->у:F

    .line 400
    .line 401
    invoke-virtual {p1}, Lׅ/nq0;->invalidateSelf()V

    .line 402
    .line 403
    .line 404
    iget-object v0, p1, Lׅ/nq0;->B:Lׅ/mq0;

    .line 405
    .line 406
    iget-object v5, v0, Lׅ/mq0;->A:Landroid/content/res/ColorStateList;

    .line 407
    .line 408
    if-eq v5, v4, :cond_b

    .line 409
    .line 410
    iput-object v4, v0, Lׅ/mq0;->A:Landroid/content/res/ColorStateList;

    .line 411
    .line 412
    invoke-virtual {p1}, Landroid/graphics/drawable/Drawable;->getState()[I

    .line 413
    .line 414
    .line 415
    move-result-object v0

    .line 416
    invoke-virtual {p1, v0}, Lׅ/nq0;->onStateChange([I)Z

    .line 417
    .line 418
    .line 419
    :cond_b
    invoke-virtual {v1, v3}, Lׅ/hq0;->A(Landroid/graphics/drawable/Drawable;)Lׅ/gq0;

    .line 420
    .line 421
    .line 422
    move-result-object v0

    .line 423
    invoke-super {v2, v0}, Landroid/widget/FrameLayout;->setBackgroundDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 424
    .line 425
    .line 426
    invoke-virtual {v2}, Landroid/view/View;->isClickable()Z

    .line 427
    .line 428
    .line 429
    move-result v0

    .line 430
    if-eqz v0, :cond_c

    .line 431
    .line 432
    invoke-virtual {v1}, Lׅ/hq0;->А()Landroid/graphics/drawable/LayerDrawable;

    .line 433
    .line 434
    .line 435
    move-result-object p1

    .line 436
    :cond_c
    iput-object p1, v1, Lׅ/hq0;->x:Landroid/graphics/drawable/Drawable;

    .line 437
    .line 438
    invoke-virtual {v1, p1}, Lׅ/hq0;->A(Landroid/graphics/drawable/Drawable;)Lׅ/gq0;

    .line 439
    .line 440
    .line 441
    move-result-object p1

    .line 442
    invoke-virtual {v2, p1}, Landroid/widget/FrameLayout;->setForeground(Landroid/graphics/drawable/Drawable;)V

    .line 443
    .line 444
    .line 445
    invoke-virtual {p2}, Landroid/content/res/TypedArray;->recycle()V

    .line 446
    .line 447
    .line 448
    return-void
.end method


# virtual methods
.method public final isChecked()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/google/android/material/card/MaterialCardView;->р:Z

    .line 2
    .line 3
    return v0
.end method

.method public final onAttachedToWindow()V
    .locals 1

    .line 1
    invoke-super {p0}, Landroid/widget/FrameLayout;->onAttachedToWindow()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/google/android/material/card/MaterialCardView;->Р:Lׅ/hq0;

    .line 5
    .line 6
    iget-object v0, v0, Lׅ/hq0;->А:Lׅ/nq0;

    .line 7
    .line 8
    invoke-static {p0, v0}, Lׅ/yu0;->E(Landroid/view/View;Lׅ/nq0;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final onCreateDrawableState(I)[I
    .locals 1

    .line 1
    add-int/lit8 p1, p1, 0x3

    .line 2
    .line 3
    invoke-super {p0, p1}, Landroid/widget/FrameLayout;->onCreateDrawableState(I)[I

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    iget-object v0, p0, Lcom/google/android/material/card/MaterialCardView;->Р:Lׅ/hq0;

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-boolean v0, v0, Lׅ/hq0;->p:Z

    .line 12
    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    sget-object v0, Lcom/google/android/material/card/MaterialCardView;->p:[I

    .line 16
    .line 17
    invoke-static {p1, v0}, Landroid/view/View;->mergeDrawableStates([I[I)[I

    .line 18
    .line 19
    .line 20
    :cond_0
    iget-boolean v0, p0, Lcom/google/android/material/card/MaterialCardView;->р:Z

    .line 21
    .line 22
    if-eqz v0, :cond_1

    .line 23
    .line 24
    sget-object v0, Lcom/google/android/material/card/MaterialCardView;->О:[I

    .line 25
    .line 26
    invoke-static {p1, v0}, Landroid/view/View;->mergeDrawableStates([I[I)[I

    .line 27
    .line 28
    .line 29
    :cond_1
    return-object p1
.end method

.method public final onInitializeAccessibilityEvent(Landroid/view/accessibility/AccessibilityEvent;)V
    .locals 1

    .line 1
    invoke-super {p0, p1}, Landroid/widget/FrameLayout;->onInitializeAccessibilityEvent(Landroid/view/accessibility/AccessibilityEvent;)V

    .line 2
    .line 3
    .line 4
    const-string v0, "androidx.cardview.widget.CardView"

    .line 5
    .line 6
    invoke-virtual {p1, v0}, Landroid/view/accessibility/AccessibilityRecord;->setClassName(Ljava/lang/CharSequence;)V

    .line 7
    .line 8
    .line 9
    iget-boolean v0, p0, Lcom/google/android/material/card/MaterialCardView;->р:Z

    .line 10
    .line 11
    invoke-virtual {p1, v0}, Landroid/view/accessibility/AccessibilityRecord;->setChecked(Z)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final onInitializeAccessibilityNodeInfo(Landroid/view/accessibility/AccessibilityNodeInfo;)V
    .locals 1

    .line 1
    invoke-super {p0, p1}, Landroid/widget/FrameLayout;->onInitializeAccessibilityNodeInfo(Landroid/view/accessibility/AccessibilityNodeInfo;)V

    .line 2
    .line 3
    .line 4
    const-string v0, "androidx.cardview.widget.CardView"

    .line 5
    .line 6
    invoke-virtual {p1, v0}, Landroid/view/accessibility/AccessibilityNodeInfo;->setClassName(Ljava/lang/CharSequence;)V

    .line 7
    .line 8
    .line 9
    iget-object v0, p0, Lcom/google/android/material/card/MaterialCardView;->Р:Lׅ/hq0;

    .line 10
    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    iget-boolean v0, v0, Lׅ/hq0;->p:Z

    .line 14
    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    const/4 v0, 0x1

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    const/4 v0, 0x0

    .line 20
    :goto_0
    invoke-virtual {p1, v0}, Landroid/view/accessibility/AccessibilityNodeInfo;->setCheckable(Z)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {p0}, Landroid/view/View;->isClickable()Z

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    invoke-virtual {p1, v0}, Landroid/view/accessibility/AccessibilityNodeInfo;->setClickable(Z)V

    .line 28
    .line 29
    .line 30
    iget-boolean v0, p0, Lcom/google/android/material/card/MaterialCardView;->р:Z

    .line 31
    .line 32
    invoke-virtual {p1, v0}, Landroid/view/accessibility/AccessibilityNodeInfo;->setChecked(Z)V

    .line 33
    .line 34
    .line 35
    return-void
.end method

.method public final onMeasure(II)V
    .locals 8

    .line 1
    invoke-super {p0, p1, p2}, Lׅ/mj;->onMeasure(II)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Landroid/view/View;->getMeasuredWidth()I

    .line 5
    .line 6
    .line 7
    move-result p1

    .line 8
    invoke-virtual {p0}, Landroid/view/View;->getMeasuredHeight()I

    .line 9
    .line 10
    .line 11
    move-result p2

    .line 12
    iget-object v0, p0, Lcom/google/android/material/card/MaterialCardView;->Р:Lׅ/hq0;

    .line 13
    .line 14
    iget-object v1, v0, Lׅ/hq0;->В:Lcom/google/android/material/card/MaterialCardView;

    .line 15
    .line 16
    iget-object v2, v0, Lׅ/hq0;->Р:Landroid/graphics/drawable/LayerDrawable;

    .line 17
    .line 18
    if-eqz v2, :cond_4

    .line 19
    .line 20
    iget v2, v0, Lׅ/hq0;->х:I

    .line 21
    .line 22
    sub-int/2addr p1, v2

    .line 23
    iget v3, v0, Lׅ/hq0;->Х:I

    .line 24
    .line 25
    sub-int/2addr p1, v3

    .line 26
    sub-int/2addr p2, v2

    .line 27
    sub-int/2addr p2, v3

    .line 28
    iget-boolean v2, v1, Lׅ/mj;->B:Z

    .line 29
    .line 30
    if-eqz v2, :cond_2

    .line 31
    .line 32
    iget-object v2, v1, Lׅ/mj;->K:Lׅ/i7;

    .line 33
    .line 34
    iget-object v2, v2, Lׅ/i7;->A:Ljava/lang/Object;

    .line 35
    .line 36
    check-cast v2, Landroid/graphics/drawable/Drawable;

    .line 37
    .line 38
    check-cast v2, Lׅ/uk1;

    .line 39
    .line 40
    iget v2, v2, Lׅ/uk1;->х:F

    .line 41
    .line 42
    const/high16 v3, 0x3fc00000    # 1.5f

    .line 43
    .line 44
    mul-float v2, v2, v3

    .line 45
    .line 46
    invoke-virtual {v0}, Lׅ/hq0;->Х()Z

    .line 47
    .line 48
    .line 49
    move-result v3

    .line 50
    const/4 v4, 0x0

    .line 51
    if-eqz v3, :cond_0

    .line 52
    .line 53
    invoke-virtual {v0}, Lׅ/hq0;->В()F

    .line 54
    .line 55
    .line 56
    move-result v3

    .line 57
    goto :goto_0

    .line 58
    :cond_0
    const/4 v3, 0x0

    .line 59
    :goto_0
    add-float/2addr v2, v3

    .line 60
    const/high16 v3, 0x40000000    # 2.0f

    .line 61
    .line 62
    mul-float v2, v2, v3

    .line 63
    .line 64
    float-to-double v5, v2

    .line 65
    invoke-static {v5, v6}, Ljava/lang/Math;->ceil(D)D

    .line 66
    .line 67
    .line 68
    move-result-wide v5

    .line 69
    double-to-int v2, v5

    .line 70
    sub-int/2addr p2, v2

    .line 71
    iget-object v2, v0, Lׅ/hq0;->В:Lcom/google/android/material/card/MaterialCardView;

    .line 72
    .line 73
    iget-object v2, v2, Lׅ/mj;->K:Lׅ/i7;

    .line 74
    .line 75
    iget-object v2, v2, Lׅ/i7;->A:Ljava/lang/Object;

    .line 76
    .line 77
    check-cast v2, Landroid/graphics/drawable/Drawable;

    .line 78
    .line 79
    check-cast v2, Lׅ/uk1;

    .line 80
    .line 81
    iget v2, v2, Lׅ/uk1;->х:F

    .line 82
    .line 83
    invoke-virtual {v0}, Lׅ/hq0;->Х()Z

    .line 84
    .line 85
    .line 86
    move-result v5

    .line 87
    if-eqz v5, :cond_1

    .line 88
    .line 89
    invoke-virtual {v0}, Lׅ/hq0;->В()F

    .line 90
    .line 91
    .line 92
    move-result v4

    .line 93
    :cond_1
    add-float/2addr v2, v4

    .line 94
    mul-float v2, v2, v3

    .line 95
    .line 96
    float-to-double v2, v2

    .line 97
    invoke-static {v2, v3}, Ljava/lang/Math;->ceil(D)D

    .line 98
    .line 99
    .line 100
    move-result-wide v2

    .line 101
    double-to-int v2, v2

    .line 102
    sub-int/2addr p1, v2

    .line 103
    :cond_2
    move v7, p2

    .line 104
    iget p2, v0, Lׅ/hq0;->х:I

    .line 105
    .line 106
    sget-object v2, Lׅ/t72;->В:Ljava/lang/reflect/Method;

    .line 107
    .line 108
    invoke-virtual {v1}, Landroid/view/View;->getLayoutDirection()I

    .line 109
    .line 110
    .line 111
    move-result v1

    .line 112
    const/4 v2, 0x1

    .line 113
    if-ne v1, v2, :cond_3

    .line 114
    .line 115
    move v6, p1

    .line 116
    move v4, p2

    .line 117
    goto :goto_1

    .line 118
    :cond_3
    move v4, p1

    .line 119
    move v6, p2

    .line 120
    :goto_1
    iget-object v2, v0, Lׅ/hq0;->Р:Landroid/graphics/drawable/LayerDrawable;

    .line 121
    .line 122
    const/4 v3, 0x2

    .line 123
    iget v5, v0, Lׅ/hq0;->х:I

    .line 124
    .line 125
    invoke-virtual/range {v2 .. v7}, Landroid/graphics/drawable/LayerDrawable;->setLayerInset(IIIII)V

    .line 126
    .line 127
    .line 128
    :cond_4
    return-void
.end method

.method public final setBackground(Landroid/graphics/drawable/Drawable;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/google/android/material/card/MaterialCardView;->setBackgroundDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final setBackgroundDrawable(Landroid/graphics/drawable/Drawable;)V
    .locals 3

    .line 1
    iget-boolean v0, p0, Lcom/google/android/material/card/MaterialCardView;->P:Z

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    iget-object v0, p0, Lcom/google/android/material/card/MaterialCardView;->Р:Lׅ/hq0;

    .line 6
    .line 7
    iget-boolean v1, v0, Lׅ/hq0;->р:Z

    .line 8
    .line 9
    if-nez v1, :cond_0

    .line 10
    .line 11
    const-string v1, "MaterialCardView"

    .line 12
    .line 13
    const-string v2, "Setting a custom background is not supported."

    .line 14
    .line 15
    invoke-static {v1, v2}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 16
    .line 17
    .line 18
    const/4 v1, 0x1

    .line 19
    iput-boolean v1, v0, Lׅ/hq0;->р:Z

    .line 20
    .line 21
    :cond_0
    invoke-super {p0, p1}, Landroid/widget/FrameLayout;->setBackgroundDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 22
    .line 23
    .line 24
    :cond_1
    return-void
.end method

.method public final setChecked(Z)V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/google/android/material/card/MaterialCardView;->р:Z

    .line 2
    .line 3
    if-eq v0, p1, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/google/android/material/card/MaterialCardView;->toggle()V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public final setClickable(Z)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Landroid/widget/FrameLayout;->setClickable(Z)V

    .line 2
    .line 3
    .line 4
    iget-object p1, p0, Lcom/google/android/material/card/MaterialCardView;->Р:Lׅ/hq0;

    .line 5
    .line 6
    if-eqz p1, :cond_0

    .line 7
    .line 8
    invoke-virtual {p1}, Lׅ/hq0;->X()V

    .line 9
    .line 10
    .line 11
    :cond_0
    return-void
.end method

.method public final toggle()V
    .locals 8

    .line 1
    iget-object v0, p0, Lcom/google/android/material/card/MaterialCardView;->Р:Lׅ/hq0;

    .line 2
    .line 3
    if-eqz v0, :cond_2

    .line 4
    .line 5
    iget-boolean v1, v0, Lׅ/hq0;->p:Z

    .line 6
    .line 7
    if-eqz v1, :cond_2

    .line 8
    .line 9
    invoke-virtual {p0}, Landroid/view/View;->isEnabled()Z

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    if-eqz v1, :cond_2

    .line 14
    .line 15
    iget-boolean v1, p0, Lcom/google/android/material/card/MaterialCardView;->р:Z

    .line 16
    .line 17
    xor-int/lit8 v1, v1, 0x1

    .line 18
    .line 19
    iput-boolean v1, p0, Lcom/google/android/material/card/MaterialCardView;->р:Z

    .line 20
    .line 21
    invoke-virtual {p0}, Landroid/view/View;->refreshDrawableState()V

    .line 22
    .line 23
    .line 24
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 25
    .line 26
    const/16 v2, 0x1a

    .line 27
    .line 28
    if-le v1, v2, :cond_0

    .line 29
    .line 30
    iget-object v1, v0, Lׅ/hq0;->H:Landroid/graphics/drawable/RippleDrawable;

    .line 31
    .line 32
    if-eqz v1, :cond_0

    .line 33
    .line 34
    invoke-virtual {v1}, Landroid/graphics/drawable/Drawable;->getBounds()Landroid/graphics/Rect;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    iget v2, v1, Landroid/graphics/Rect;->bottom:I

    .line 39
    .line 40
    iget-object v3, v0, Lׅ/hq0;->H:Landroid/graphics/drawable/RippleDrawable;

    .line 41
    .line 42
    iget v4, v1, Landroid/graphics/Rect;->left:I

    .line 43
    .line 44
    iget v5, v1, Landroid/graphics/Rect;->top:I

    .line 45
    .line 46
    iget v6, v1, Landroid/graphics/Rect;->right:I

    .line 47
    .line 48
    add-int/lit8 v7, v2, -0x1

    .line 49
    .line 50
    invoke-virtual {v3, v4, v5, v6, v7}, Landroid/graphics/drawable/Drawable;->setBounds(IIII)V

    .line 51
    .line 52
    .line 53
    iget-object v3, v0, Lׅ/hq0;->H:Landroid/graphics/drawable/RippleDrawable;

    .line 54
    .line 55
    iget v4, v1, Landroid/graphics/Rect;->left:I

    .line 56
    .line 57
    iget v5, v1, Landroid/graphics/Rect;->top:I

    .line 58
    .line 59
    iget v1, v1, Landroid/graphics/Rect;->right:I

    .line 60
    .line 61
    invoke-virtual {v3, v4, v5, v1, v2}, Landroid/graphics/drawable/Drawable;->setBounds(IIII)V

    .line 62
    .line 63
    .line 64
    :cond_0
    iget-boolean v1, p0, Lcom/google/android/material/card/MaterialCardView;->р:Z

    .line 65
    .line 66
    iget-object v0, v0, Lׅ/hq0;->y:Landroid/graphics/drawable/Drawable;

    .line 67
    .line 68
    if-eqz v0, :cond_2

    .line 69
    .line 70
    if-eqz v1, :cond_1

    .line 71
    .line 72
    const/16 v1, 0xff

    .line 73
    .line 74
    goto :goto_0

    .line 75
    :cond_1
    const/4 v1, 0x0

    .line 76
    :goto_0
    invoke-virtual {v0, v1}, Landroid/graphics/drawable/Drawable;->setAlpha(I)V

    .line 77
    .line 78
    .line 79
    :cond_2
    return-void
.end method

.method public final В(Lׅ/lu1;)V
    .locals 3

    .line 1
    new-instance v0, Landroid/graphics/RectF;

    .line 2
    .line 3
    invoke-direct {v0}, Landroid/graphics/RectF;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Lcom/google/android/material/card/MaterialCardView;->Р:Lׅ/hq0;

    .line 7
    .line 8
    iget-object v2, v1, Lׅ/hq0;->А:Lׅ/nq0;

    .line 9
    .line 10
    invoke-virtual {v2}, Landroid/graphics/drawable/Drawable;->getBounds()Landroid/graphics/Rect;

    .line 11
    .line 12
    .line 13
    move-result-object v2

    .line 14
    invoke-virtual {v0, v2}, Landroid/graphics/RectF;->set(Landroid/graphics/Rect;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p1, v0}, Lׅ/lu1;->х(Landroid/graphics/RectF;)Z

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    invoke-virtual {p0, v0}, Landroid/view/View;->setClipToOutline(Z)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {v1, p1}, Lׅ/hq0;->х(Lׅ/lu1;)V

    .line 25
    .line 26
    .line 27
    return-void
.end method
