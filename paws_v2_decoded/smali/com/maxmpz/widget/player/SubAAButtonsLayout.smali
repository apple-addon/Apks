.class public final Lcom/maxmpz/widget/player/SubAAButtonsLayout;
.super Lcom/maxmpz/widget/base/SceneFastLayout;
.source "_"

# interfaces
.implements Lׅ/cm1;
.implements Lׅ/xv;
.implements Lcom/maxmpz/widget/StateBus;
.implements Lcom/maxmpz/widget/MsgBusSubscriber;
.implements Lׅ/xb;
.implements Lׅ/q72;


# static fields
.field public static final synthetic k0:I


# instance fields
.field public final D:I

.field public final E:I

.field public final F:I

.field public G:I

.field public final I:I

.field public final J:Landroid/graphics/drawable/Drawable;

.field public final L:I

.field public final M:Landroid/graphics/drawable/Drawable;

.field public N:Lׅ/r72;

.field public final Q:I

.field public final R:I

.field public final S:I

.field public T:Lcom/maxmpz/widget/MsgBus;

.field public U:Z

.field public V:Z

.field public W:Z

.field public final a0:Z

.field public b0:Z

.field public final c0:Ljava/util/ArrayList;

.field public d0:I

.field public e0:I

.field public f0:Z

.field public g0:F

.field public h0:F

.field public i0:F

.field public j0:F

.field public v:Lׅ/dy1;

.field public final w:Ljava/util/ArrayList;

.field public final z:I


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 12

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/maxmpz/widget/base/SceneFastLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/ArrayList;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/maxmpz/widget/player/SubAAButtonsLayout;->w:Ljava/util/ArrayList;

    .line 10
    .line 11
    sget-object v0, Lcom/maxmpz/widget/MsgBus;->В:Lׅ/qw0;

    .line 12
    .line 13
    iput-object v0, p0, Lcom/maxmpz/widget/player/SubAAButtonsLayout;->T:Lcom/maxmpz/widget/MsgBus;

    .line 14
    .line 15
    sget-object v0, Lׅ/mi0;->В:Ljava/nio/ByteBuffer;

    .line 16
    .line 17
    const/4 v1, 0x2

    .line 18
    invoke-static {v0, v1}, Lׅ/ik1;->В(Ljava/nio/ByteBuffer;I)I

    .line 19
    .line 20
    .line 21
    move-result v2

    .line 22
    const/4 v3, 0x4

    .line 23
    const/4 v4, 0x0

    .line 24
    const/4 v5, 0x1

    .line 25
    if-lt v2, v5, :cond_0

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    invoke-virtual {v0, v3}, Ljava/nio/ByteBuffer;->getInt(I)I

    .line 29
    .line 30
    .line 31
    move-result v2

    .line 32
    if-ne v2, v3, :cond_1

    .line 33
    .line 34
    :goto_0
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 35
    .line 36
    .line 37
    move-result-object v2

    .line 38
    invoke-static {v2}, Lׅ/h0;->p(Landroid/content/Context;)Z

    .line 39
    .line 40
    .line 41
    move-result v2

    .line 42
    if-eqz v2, :cond_3

    .line 43
    .line 44
    sget-object v2, Lׅ/q20;->G0:Lׅ/ci0;

    .line 45
    .line 46
    iget v2, v2, Lׅ/zf0;->А:I

    .line 47
    .line 48
    if-nez v2, :cond_2

    .line 49
    .line 50
    :cond_1
    :goto_1
    const/4 v2, 0x1

    .line 51
    goto :goto_2

    .line 52
    :cond_2
    const/4 v2, 0x0

    .line 53
    goto :goto_2

    .line 54
    :cond_3
    sget-object v2, Lׅ/q20;->H0:Lׅ/ci0;

    .line 55
    .line 56
    iget v2, v2, Lׅ/zf0;->А:I

    .line 57
    .line 58
    if-nez v2, :cond_2

    .line 59
    .line 60
    goto :goto_1

    .line 61
    :goto_2
    iput-boolean v2, p0, Lcom/maxmpz/widget/player/SubAAButtonsLayout;->U:Z

    .line 62
    .line 63
    const/16 v2, 0x8

    .line 64
    .line 65
    invoke-virtual {v0, v2}, Ljava/nio/ByteBuffer;->getInt(I)I

    .line 66
    .line 67
    .line 68
    move-result v6

    .line 69
    if-lt v6, v5, :cond_4

    .line 70
    .line 71
    goto :goto_3

    .line 72
    :cond_4
    invoke-virtual {v0, v3}, Ljava/nio/ByteBuffer;->getInt(I)I

    .line 73
    .line 74
    .line 75
    move-result v6

    .line 76
    if-ne v6, v3, :cond_6

    .line 77
    .line 78
    :goto_3
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 79
    .line 80
    .line 81
    move-result-object v6

    .line 82
    invoke-static {v6}, Lׅ/h0;->p(Landroid/content/Context;)Z

    .line 83
    .line 84
    .line 85
    move-result v6

    .line 86
    if-eqz v6, :cond_5

    .line 87
    .line 88
    sget-object v6, Lׅ/q20;->J0:Lׅ/zh0;

    .line 89
    .line 90
    iget-boolean v6, v6, Lׅ/hh;->А:Z

    .line 91
    .line 92
    goto :goto_4

    .line 93
    :cond_5
    sget-object v6, Lׅ/q20;->K0:Lׅ/zh0;

    .line 94
    .line 95
    iget-boolean v6, v6, Lׅ/hh;->А:Z

    .line 96
    .line 97
    goto :goto_4

    .line 98
    :cond_6
    const/4 v6, 0x0

    .line 99
    :goto_4
    iput-boolean v6, p0, Lcom/maxmpz/widget/player/SubAAButtonsLayout;->V:Z

    .line 100
    .line 101
    invoke-virtual {v0, v2}, Ljava/nio/ByteBuffer;->getInt(I)I

    .line 102
    .line 103
    .line 104
    move-result v6

    .line 105
    if-lt v6, v5, :cond_7

    .line 106
    .line 107
    goto :goto_5

    .line 108
    :cond_7
    invoke-virtual {v0, v3}, Ljava/nio/ByteBuffer;->getInt(I)I

    .line 109
    .line 110
    .line 111
    move-result v6

    .line 112
    if-ne v6, v3, :cond_8

    .line 113
    .line 114
    :goto_5
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 115
    .line 116
    .line 117
    move-result-object v6

    .line 118
    invoke-static {v6}, Lׅ/h0;->p(Landroid/content/Context;)Z

    .line 119
    .line 120
    .line 121
    move-result v6

    .line 122
    if-eqz v6, :cond_9

    .line 123
    .line 124
    sget-object v6, Lׅ/q20;->N0:Lׅ/ci0;

    .line 125
    .line 126
    iget v6, v6, Lׅ/zf0;->А:I

    .line 127
    .line 128
    if-ne v6, v1, :cond_8

    .line 129
    .line 130
    :goto_6
    const/4 v6, 0x1

    .line 131
    goto :goto_7

    .line 132
    :cond_8
    const/4 v6, 0x0

    .line 133
    goto :goto_7

    .line 134
    :cond_9
    sget-object v6, Lׅ/q20;->O0:Lׅ/ci0;

    .line 135
    .line 136
    iget v6, v6, Lׅ/zf0;->А:I

    .line 137
    .line 138
    if-ne v6, v1, :cond_8

    .line 139
    .line 140
    goto :goto_6

    .line 141
    :goto_7
    iput-boolean v6, p0, Lcom/maxmpz/widget/player/SubAAButtonsLayout;->W:Z

    .line 142
    .line 143
    sget-object v6, Lׅ/q20;->R0:Lׅ/mt1;

    .line 144
    .line 145
    iget-boolean v6, v6, Lׅ/hh;->А:Z

    .line 146
    .line 147
    iput-boolean v6, p0, Lcom/maxmpz/widget/player/SubAAButtonsLayout;->a0:Z

    .line 148
    .line 149
    new-instance v6, Ljava/util/ArrayList;

    .line 150
    .line 151
    invoke-direct {v6}, Ljava/util/ArrayList;-><init>()V

    .line 152
    .line 153
    .line 154
    iput-object v6, p0, Lcom/maxmpz/widget/player/SubAAButtonsLayout;->c0:Ljava/util/ArrayList;

    .line 155
    .line 156
    sget-object v7, Lׅ/m91;->D0:[I

    .line 157
    .line 158
    invoke-virtual {p1, p2, v7}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[I)Landroid/content/res/TypedArray;

    .line 159
    .line 160
    .line 161
    move-result-object p2

    .line 162
    const/16 v7, 0x9

    .line 163
    .line 164
    const/4 v8, -0x1

    .line 165
    invoke-virtual {p2, v7, v8}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 166
    .line 167
    .line 168
    move-result v7

    .line 169
    iput v7, p0, Lcom/maxmpz/widget/player/SubAAButtonsLayout;->z:I

    .line 170
    .line 171
    const/high16 v9, 0x40800000    # 4.0f

    .line 172
    .line 173
    if-ne v7, v8, :cond_a

    .line 174
    .line 175
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 176
    .line 177
    .line 178
    move-result-object v7

    .line 179
    invoke-virtual {v7}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 180
    .line 181
    .line 182
    move-result-object v7

    .line 183
    iget v7, v7, Landroid/util/DisplayMetrics;->density:F

    .line 184
    .line 185
    mul-float v7, v7, v9

    .line 186
    .line 187
    invoke-static {v7}, Lkotlin/math/MathKt;->А(F)I

    .line 188
    .line 189
    .line 190
    move-result v7

    .line 191
    iput v7, p0, Lcom/maxmpz/widget/player/SubAAButtonsLayout;->z:I

    .line 192
    .line 193
    :cond_a
    const/16 v7, 0xa

    .line 194
    .line 195
    invoke-virtual {p2, v7, v8}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 196
    .line 197
    .line 198
    move-result v7

    .line 199
    iput v7, p0, Lcom/maxmpz/widget/player/SubAAButtonsLayout;->E:I

    .line 200
    .line 201
    if-ne v7, v8, :cond_b

    .line 202
    .line 203
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 204
    .line 205
    .line 206
    move-result-object v7

    .line 207
    const v10, 0x7f0b00af

    .line 208
    .line 209
    .line 210
    invoke-virtual {v7, v10}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 211
    .line 212
    .line 213
    move-result v7

    .line 214
    iput v7, p0, Lcom/maxmpz/widget/player/SubAAButtonsLayout;->E:I

    .line 215
    .line 216
    :cond_b
    const/16 v7, 0xb

    .line 217
    .line 218
    invoke-virtual {p2, v7, v8}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 219
    .line 220
    .line 221
    move-result v7

    .line 222
    iput v7, p0, Lcom/maxmpz/widget/player/SubAAButtonsLayout;->F:I

    .line 223
    .line 224
    const v10, 0x7f0b00b0

    .line 225
    .line 226
    .line 227
    if-ne v7, v8, :cond_c

    .line 228
    .line 229
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 230
    .line 231
    .line 232
    move-result-object v7

    .line 233
    invoke-virtual {v7, v10}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 234
    .line 235
    .line 236
    move-result v7

    .line 237
    iput v7, p0, Lcom/maxmpz/widget/player/SubAAButtonsLayout;->F:I

    .line 238
    .line 239
    :cond_c
    invoke-virtual {p2, v2, v8}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 240
    .line 241
    .line 242
    move-result v7

    .line 243
    iput v7, p0, Lcom/maxmpz/widget/player/SubAAButtonsLayout;->D:I

    .line 244
    .line 245
    if-ne v7, v8, :cond_d

    .line 246
    .line 247
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 248
    .line 249
    .line 250
    move-result-object v7

    .line 251
    invoke-virtual {v7}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 252
    .line 253
    .line 254
    move-result-object v7

    .line 255
    iget v7, v7, Landroid/util/DisplayMetrics;->density:F

    .line 256
    .line 257
    mul-float v7, v7, v9

    .line 258
    .line 259
    invoke-static {v7}, Lkotlin/math/MathKt;->А(F)I

    .line 260
    .line 261
    .line 262
    move-result v7

    .line 263
    iput v7, p0, Lcom/maxmpz/widget/player/SubAAButtonsLayout;->z:I

    .line 264
    .line 265
    :cond_d
    const/4 v7, 0x7

    .line 266
    invoke-virtual {p2, v7, v8}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 267
    .line 268
    .line 269
    move-result v7

    .line 270
    iput v7, p0, Lcom/maxmpz/widget/player/SubAAButtonsLayout;->I:I

    .line 271
    .line 272
    if-ne v7, v8, :cond_e

    .line 273
    .line 274
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 275
    .line 276
    .line 277
    move-result-object v7

    .line 278
    invoke-virtual {v7, v10}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 279
    .line 280
    .line 281
    move-result v7

    .line 282
    iput v7, p0, Lcom/maxmpz/widget/player/SubAAButtonsLayout;->I:I

    .line 283
    .line 284
    :cond_e
    const/4 v7, 0x6

    .line 285
    invoke-virtual {p2, v7}, Landroid/content/res/TypedArray;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    .line 286
    .line 287
    .line 288
    move-result-object v7

    .line 289
    iput-object v7, p0, Lcom/maxmpz/widget/player/SubAAButtonsLayout;->J:Landroid/graphics/drawable/Drawable;

    .line 290
    .line 291
    if-nez v7, :cond_f

    .line 292
    .line 293
    const v7, 0x7f02053c

    .line 294
    .line 295
    .line 296
    invoke-virtual {p1, v7}, Landroid/content/Context;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    .line 297
    .line 298
    .line 299
    move-result-object v7

    .line 300
    iput-object v7, p0, Lcom/maxmpz/widget/player/SubAAButtonsLayout;->J:Landroid/graphics/drawable/Drawable;

    .line 301
    .line 302
    :cond_f
    const/4 v7, 0x3

    .line 303
    invoke-virtual {p2, v7}, Landroid/content/res/TypedArray;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    .line 304
    .line 305
    .line 306
    move-result-object v7

    .line 307
    iput-object v7, p0, Lcom/maxmpz/widget/player/SubAAButtonsLayout;->M:Landroid/graphics/drawable/Drawable;

    .line 308
    .line 309
    if-nez v7, :cond_10

    .line 310
    .line 311
    const v7, 0x7f02053d

    .line 312
    .line 313
    .line 314
    invoke-virtual {p1, v7}, Landroid/content/Context;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    .line 315
    .line 316
    .line 317
    move-result-object p1

    .line 318
    iput-object p1, p0, Lcom/maxmpz/widget/player/SubAAButtonsLayout;->M:Landroid/graphics/drawable/Drawable;

    .line 319
    .line 320
    :cond_10
    invoke-virtual {p2, v3, v8}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 321
    .line 322
    .line 323
    move-result p1

    .line 324
    iput p1, p0, Lcom/maxmpz/widget/player/SubAAButtonsLayout;->L:I

    .line 325
    .line 326
    if-ne p1, v8, :cond_11

    .line 327
    .line 328
    const p1, 0x7f0d04a2

    .line 329
    .line 330
    .line 331
    iput p1, p0, Lcom/maxmpz/widget/player/SubAAButtonsLayout;->L:I

    .line 332
    .line 333
    :cond_11
    invoke-virtual {p2, v1, v4}, Landroid/content/res/TypedArray;->getInteger(II)I

    .line 334
    .line 335
    .line 336
    move-result p1

    .line 337
    iput p1, p0, Lcom/maxmpz/widget/player/SubAAButtonsLayout;->Q:I

    .line 338
    .line 339
    const/16 p1, 0xc

    .line 340
    .line 341
    invoke-virtual {p2, p1, v4}, Landroid/content/res/TypedArray;->getInteger(II)I

    .line 342
    .line 343
    .line 344
    move-result p1

    .line 345
    iput p1, p0, Lcom/maxmpz/widget/player/SubAAButtonsLayout;->R:I

    .line 346
    .line 347
    const/4 p1, 0x5

    .line 348
    invoke-virtual {p2, p1, v4}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 349
    .line 350
    .line 351
    move-result p1

    .line 352
    iput p1, p0, Lcom/maxmpz/widget/player/SubAAButtonsLayout;->S:I

    .line 353
    .line 354
    invoke-virtual {p2, v4, v4}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    .line 355
    .line 356
    .line 357
    move-result p1

    .line 358
    if-eqz p1, :cond_15

    .line 359
    .line 360
    sget-object p1, Lׅ/kx1;->х:[I

    .line 361
    .line 362
    aput v4, p1, v4

    .line 363
    .line 364
    aput v4, p1, v5

    .line 365
    .line 366
    const v7, 0x7f010401

    .line 367
    .line 368
    .line 369
    invoke-virtual {p0, p1, v7}, Lcom/maxmpz/widget/player/SubAAButtonsLayout;->v1([II)V

    .line 370
    .line 371
    .line 372
    const v7, 0x7f010404

    .line 373
    .line 374
    .line 375
    invoke-virtual {p0, p1, v7}, Lcom/maxmpz/widget/player/SubAAButtonsLayout;->v1([II)V

    .line 376
    .line 377
    .line 378
    aget v7, p1, v4

    .line 379
    .line 380
    invoke-virtual {p0}, Landroid/view/View;->getPaddingTop()I

    .line 381
    .line 382
    .line 383
    move-result v9

    .line 384
    sub-int/2addr v7, v9

    .line 385
    if-gez v7, :cond_12

    .line 386
    .line 387
    const/4 v7, 0x0

    .line 388
    :cond_12
    aget p1, p1, v5

    .line 389
    .line 390
    invoke-virtual {p0}, Landroid/view/View;->getPaddingBottom()I

    .line 391
    .line 392
    .line 393
    move-result v9

    .line 394
    sub-int/2addr p1, v9

    .line 395
    if-gez p1, :cond_13

    .line 396
    .line 397
    const/4 p1, 0x0

    .line 398
    :cond_13
    if-gtz v7, :cond_14

    .line 399
    .line 400
    if-lez p1, :cond_15

    .line 401
    .line 402
    :cond_14
    invoke-virtual {p0}, Landroid/view/View;->getPaddingLeft()I

    .line 403
    .line 404
    .line 405
    move-result v9

    .line 406
    invoke-virtual {p0}, Landroid/view/View;->getPaddingTop()I

    .line 407
    .line 408
    .line 409
    move-result v10

    .line 410
    add-int/2addr v10, v7

    .line 411
    invoke-virtual {p0}, Landroid/view/View;->getPaddingRight()I

    .line 412
    .line 413
    .line 414
    move-result v7

    .line 415
    invoke-virtual {p0}, Landroid/view/View;->getPaddingBottom()I

    .line 416
    .line 417
    .line 418
    move-result v11

    .line 419
    add-int/2addr v11, p1

    .line 420
    invoke-virtual {p0, v9, v10, v7, v11}, Landroid/view/View;->setPadding(IIII)V

    .line 421
    .line 422
    .line 423
    :cond_15
    invoke-virtual {p0, v4}, Landroid/view/View;->setWillNotDraw(Z)V

    .line 424
    .line 425
    .line 426
    invoke-virtual {p0, v5}, Landroid/view/View;->setLongClickable(Z)V

    .line 427
    .line 428
    .line 429
    invoke-virtual {p2}, Landroid/content/res/TypedArray;->recycle()V

    .line 430
    .line 431
    .line 432
    invoke-virtual {v0, v2}, Ljava/nio/ByteBuffer;->getInt(I)I

    .line 433
    .line 434
    .line 435
    move-result p1

    .line 436
    if-lt p1, v5, :cond_16

    .line 437
    .line 438
    goto :goto_8

    .line 439
    :cond_16
    invoke-virtual {v0, v3}, Ljava/nio/ByteBuffer;->getInt(I)I

    .line 440
    .line 441
    .line 442
    move-result p1

    .line 443
    if-ne p1, v3, :cond_18

    .line 444
    .line 445
    :goto_8
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 446
    .line 447
    .line 448
    move-result-object p1

    .line 449
    invoke-static {p1}, Lׅ/h0;->p(Landroid/content/Context;)Z

    .line 450
    .line 451
    .line 452
    move-result p1

    .line 453
    if-eqz p1, :cond_17

    .line 454
    .line 455
    sget-object p1, Lׅ/q20;->F0:Lׅ/bi0;

    .line 456
    .line 457
    sget-object p2, Lׅ/q20;->Н:[Lkotlin/reflect/KProperty;

    .line 458
    .line 459
    aget-object p2, p2, v5

    .line 460
    .line 461
    iget-object p1, p1, Lׅ/bi0;->А:[I

    .line 462
    .line 463
    if-nez p1, :cond_19

    .line 464
    .line 465
    sget-object p1, Lׅ/q20;->INSTANCE:Lׅ/q20;

    .line 466
    .line 467
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 468
    .line 469
    .line 470
    invoke-static {}, Lׅ/q20;->f()[I

    .line 471
    .line 472
    .line 473
    move-result-object p1

    .line 474
    goto :goto_9

    .line 475
    :cond_17
    sget-object p1, Lׅ/q20;->P0:Lׅ/bi0;

    .line 476
    .line 477
    sget-object p2, Lׅ/q20;->Н:[Lkotlin/reflect/KProperty;

    .line 478
    .line 479
    aget-object p2, p2, v1

    .line 480
    .line 481
    iget-object p1, p1, Lׅ/bi0;->А:[I

    .line 482
    .line 483
    if-nez p1, :cond_19

    .line 484
    .line 485
    sget-object p1, Lׅ/q20;->INSTANCE:Lׅ/q20;

    .line 486
    .line 487
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 488
    .line 489
    .line 490
    invoke-static {}, Lׅ/q20;->f()[I

    .line 491
    .line 492
    .line 493
    move-result-object p1

    .line 494
    goto :goto_9

    .line 495
    :cond_18
    sget-object p1, Lׅ/q20;->INSTANCE:Lׅ/q20;

    .line 496
    .line 497
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 498
    .line 499
    .line 500
    invoke-static {}, Lׅ/q20;->f()[I

    .line 501
    .line 502
    .line 503
    move-result-object p1

    .line 504
    :cond_19
    :goto_9
    array-length p2, p1

    .line 505
    const/4 v0, 0x0

    .line 506
    const/4 v1, 0x0

    .line 507
    :goto_a
    if-ge v0, p2, :cond_1c

    .line 508
    .line 509
    aget v2, p1, v0

    .line 510
    .line 511
    if-eqz v2, :cond_1b

    .line 512
    .line 513
    :try_start_0
    invoke-static {v2, p0, p0, v4}, Lׅ/th;->у(ILcom/maxmpz/widget/base/FastLayout;Lׅ/u81;Z)Landroid/view/View;

    .line 514
    .line 515
    .line 516
    move-result-object v3

    .line 517
    invoke-virtual {v6, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 518
    .line 519
    .line 520
    goto :goto_c

    .line 521
    :catchall_0
    move-exception v3

    .line 522
    if-eqz v2, :cond_1a

    .line 523
    .line 524
    if-eq v2, v8, :cond_1a

    .line 525
    .line 526
    :try_start_1
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 527
    .line 528
    .line 529
    move-result-object v7

    .line 530
    invoke-virtual {v7, v2}, Landroid/content/res/Resources;->getResourceEntryName(I)Ljava/lang/String;

    .line 531
    .line 532
    .line 533
    move-result-object v2

    .line 534
    goto :goto_b

    .line 535
    :cond_1a
    invoke-static {}, Lkotlin/text/HexFormat;->access$getDefault$cp()Lkotlin/text/HexFormat;

    .line 536
    .line 537
    .line 538
    move-result-object v7

    .line 539
    invoke-static {v2, v7}, Lkotlin/text/HexExtensionsKt;->toHexString(ILkotlin/text/HexFormat;)Ljava/lang/String;

    .line 540
    .line 541
    .line 542
    move-result-object v7

    .line 543
    new-instance v9, Ljava/lang/StringBuilder;

    .line 544
    .line 545
    invoke-direct {v9}, Ljava/lang/StringBuilder;-><init>()V

    .line 546
    .line 547
    .line 548
    const-string v10, "0x"

    .line 549
    .line 550
    invoke-virtual {v9, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 551
    .line 552
    .line 553
    invoke-virtual {v9, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 554
    .line 555
    .line 556
    invoke-virtual {v9}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 557
    .line 558
    .line 559
    move-result-object v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 560
    goto :goto_b

    .line 561
    :catchall_1
    invoke-static {}, Lkotlin/text/HexFormat;->access$getDefault$cp()Lkotlin/text/HexFormat;

    .line 562
    .line 563
    .line 564
    move-result-object v7

    .line 565
    invoke-static {v2, v7}, Lkotlin/text/HexExtensionsKt;->toHexString(ILkotlin/text/HexFormat;)Ljava/lang/String;

    .line 566
    .line 567
    .line 568
    move-result-object v2

    .line 569
    const-string v7, "<failed> 0x"

    .line 570
    .line 571
    invoke-static {v7, v2}, Lׅ/hw1;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 572
    .line 573
    .line 574
    move-result-object v2

    .line 575
    :goto_b
    new-instance v7, Ljava/lang/StringBuilder;

    .line 576
    .line 577
    const-string v9, "FAIL resId="

    .line 578
    .line 579
    invoke-direct {v7, v9}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 580
    .line 581
    .line 582
    invoke-virtual {v7, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 583
    .line 584
    .line 585
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 586
    .line 587
    .line 588
    move-result-object v2

    .line 589
    const-string v7, "SubAAButtonsLayout"

    .line 590
    .line 591
    invoke-static {v7, v2, v3}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 592
    .line 593
    .line 594
    goto :goto_c

    .line 595
    :cond_1b
    const/4 v2, 0x0

    .line 596
    invoke-virtual {v6, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 597
    .line 598
    .line 599
    :goto_c
    add-int/2addr v1, v5

    .line 600
    const/16 v2, 0x20

    .line 601
    .line 602
    if-ge v1, v2, :cond_1c

    .line 603
    .line 604
    add-int/lit8 v0, v0, 0x1

    .line 605
    .line 606
    goto :goto_a

    .line 607
    :cond_1c
    return-void
.end method

.method public static y1(Lcom/maxmpz/widget/player/SubAAButtonsLayout;Z)V
    .locals 3

    .line 1
    iget-boolean v0, p0, Lcom/maxmpz/widget/player/SubAAButtonsLayout;->U:Z

    .line 2
    .line 3
    if-ne v0, p1, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    new-instance v0, Lׅ/cy1;

    .line 7
    .line 8
    const/4 v1, 0x2

    .line 9
    invoke-direct {v0, p0, p1, v1}, Lׅ/cy1;-><init>(Lcom/maxmpz/widget/player/SubAAButtonsLayout;ZI)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0, v0}, Lcom/maxmpz/widget/player/SubAAButtonsLayout;->B1(Lkotlin/jvm/functions/Function0;)V

    .line 13
    .line 14
    .line 15
    xor-int/lit8 v0, p1, 0x1

    .line 16
    .line 17
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    invoke-static {v1}, Lׅ/h0;->p(Landroid/content/Context;)Z

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    if-eqz v1, :cond_1

    .line 26
    .line 27
    sget-object v1, Lׅ/q20;->G0:Lׅ/ci0;

    .line 28
    .line 29
    invoke-virtual {v1, v0}, Lׅ/zf0;->у(I)V

    .line 30
    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_1
    sget-object v1, Lׅ/q20;->H0:Lׅ/ci0;

    .line 34
    .line 35
    invoke-virtual {v1, v0}, Lׅ/zf0;->у(I)V

    .line 36
    .line 37
    .line 38
    :goto_0
    iget-object p0, p0, Lcom/maxmpz/widget/player/SubAAButtonsLayout;->T:Lcom/maxmpz/widget/MsgBus;

    .line 39
    .line 40
    const/4 v0, 0x0

    .line 41
    const/4 v1, 0x0

    .line 42
    const v2, 0x7f0d074a

    .line 43
    .line 44
    .line 45
    invoke-interface {p0, v2, p1, v0, v1}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 46
    .line 47
    .line 48
    return-void
.end method


# virtual methods
.method public final A1(Z)V
    .locals 9

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/player/SubAAButtonsLayout;->v:Lׅ/dy1;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_4

    .line 5
    .line 6
    iget-object v2, v0, Lׅ/dy1;->x:Lׅ/ey1;

    .line 7
    .line 8
    if-eqz v2, :cond_0

    .line 9
    .line 10
    invoke-virtual {v2}, Lׅ/e5;->B()Lׅ/e5;

    .line 11
    .line 12
    .line 13
    :cond_0
    iget-object v2, v0, Lׅ/dy1;->Х:Lcom/maxmpz/widget/MsgBus;

    .line 14
    .line 15
    const v3, 0x7f0d0059

    .line 16
    .line 17
    .line 18
    invoke-virtual {p0}, Landroid/view/View;->getId()I

    .line 19
    .line 20
    .line 21
    move-result v4

    .line 22
    const/4 v5, 0x0

    .line 23
    invoke-interface {v2, v3, v4, v5, v1}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 24
    .line 25
    .line 26
    iget-object v2, v0, Lׅ/dy1;->Х:Lcom/maxmpz/widget/MsgBus;

    .line 27
    .line 28
    invoke-static {v2, p0}, Lcom/maxmpz/widget/MsgBusHelper;->А(Lcom/maxmpz/widget/MsgBus;Lcom/maxmpz/widget/MsgBusSubscriber;)V

    .line 29
    .line 30
    .line 31
    sget-object v2, Lcom/maxmpz/widget/MsgBus;->В:Lׅ/qw0;

    .line 32
    .line 33
    iput-object v2, v0, Lׅ/dy1;->Х:Lcom/maxmpz/widget/MsgBus;

    .line 34
    .line 35
    iget-object v2, v0, Lׅ/dy1;->X:Lcom/maxmpz/widget/player/LoadableDraggableButtonsBehavior;

    .line 36
    .line 37
    if-eqz v2, :cond_4

    .line 38
    .line 39
    new-instance v3, Lׅ/yb0;

    .line 40
    .line 41
    const/16 v4, 0xb

    .line 42
    .line 43
    invoke-direct {v3, p0, v4, v0}, Lׅ/yb0;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 44
    .line 45
    .line 46
    iget-object v0, v2, Lcom/maxmpz/widget/player/LoadableDraggableButtonsBehavior;->o:Lcom/maxmpz/widget/base/Shim;

    .line 47
    .line 48
    const/4 v4, 0x0

    .line 49
    if-eqz v0, :cond_1

    .line 50
    .line 51
    new-instance v6, Lׅ/g4;

    .line 52
    .line 53
    invoke-direct {v6, v0, v4, v1}, Lׅ/g4;-><init>(Landroid/view/View;FLkotlin/jvm/functions/Function0;)V

    .line 54
    .line 55
    .line 56
    const-wide/16 v7, 0xfa

    .line 57
    .line 58
    long-to-int v0, v7

    .line 59
    invoke-static {v0}, Lcom/maxmpz/widget/player/AnimTimeHelper;->В(I)I

    .line 60
    .line 61
    .line 62
    move-result v0

    .line 63
    int-to-long v7, v0

    .line 64
    invoke-virtual {v6, v7, v8}, Lׅ/e5;->X(J)V

    .line 65
    .line 66
    .line 67
    :cond_1
    iget-object v0, v2, Lcom/maxmpz/widget/player/LoadableDraggableButtonsBehavior;->o:Lcom/maxmpz/widget/base/Shim;

    .line 68
    .line 69
    if-eqz v0, :cond_2

    .line 70
    .line 71
    iget-object v6, v0, Lcom/maxmpz/widget/base/Shim;->B:Lׅ/vt1;

    .line 72
    .line 73
    if-ne v6, v2, :cond_2

    .line 74
    .line 75
    iput-object v1, v0, Lcom/maxmpz/widget/base/Shim;->B:Lׅ/vt1;

    .line 76
    .line 77
    :cond_2
    iget-object v0, v2, Lcom/maxmpz/widget/player/LoadableDraggableButtonsBehavior;->о:Lcom/maxmpz/widget/base/SceneFastLayout;

    .line 78
    .line 79
    if-eqz v0, :cond_4

    .line 80
    .line 81
    iget-object v0, v0, Lcom/maxmpz/widget/base/SceneFastLayout;->u:Lׅ/rm1;

    .line 82
    .line 83
    if-eqz v0, :cond_4

    .line 84
    .line 85
    if-eqz p1, :cond_3

    .line 86
    .line 87
    const/high16 p1, 0x3e800000    # 0.25f

    .line 88
    .line 89
    const/4 v4, 0x1

    .line 90
    invoke-static {p1, v4}, Lcom/maxmpz/widget/player/AnimTimeHelper;->calcAnimTime(FZ)F

    .line 91
    .line 92
    .line 93
    move-result v4

    .line 94
    :cond_3
    new-instance p1, Lׅ/o10;

    .line 95
    .line 96
    const/4 v6, 0x3

    .line 97
    invoke-direct {p1, v2, v6, v3}, Lׅ/o10;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 98
    .line 99
    .line 100
    invoke-virtual {v0, v5, v4, v5, p1}, Lׅ/rm1;->X(IFZLׅ/gm1;)Z

    .line 101
    .line 102
    .line 103
    :cond_4
    iput-object v1, p0, Lcom/maxmpz/widget/player/SubAAButtonsLayout;->v:Lׅ/dy1;

    .line 104
    .line 105
    return-void
.end method

.method public final B1(Lkotlin/jvm/functions/Function0;)V
    .locals 13

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/player/SubAAButtonsLayout;->c0:Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    const/4 v2, 0x0

    .line 8
    const/4 v3, 0x0

    .line 9
    :goto_0
    const v4, 0x7f0d0291

    .line 10
    .line 11
    .line 12
    const/4 v5, 0x1

    .line 13
    if-ge v3, v1, :cond_2

    .line 14
    .line 15
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v6

    .line 19
    add-int/lit8 v3, v3, 0x1

    .line 20
    .line 21
    check-cast v6, Lׅ/tx;

    .line 22
    .line 23
    if-eqz v6, :cond_1

    .line 24
    .line 25
    move-object v10, v6

    .line 26
    check-cast v10, Landroid/view/View;

    .line 27
    .line 28
    invoke-virtual {v10, v4}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object v4

    .line 32
    if-eqz v4, :cond_0

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_0
    new-instance v11, Lׅ/f4;

    .line 36
    .line 37
    invoke-direct {v11, v10, v5}, Lׅ/f4;-><init>(Landroid/view/View;I)V

    .line 38
    .line 39
    .line 40
    const/16 v12, 0xb

    .line 41
    .line 42
    const/4 v9, 0x0

    .line 43
    move-object v8, p0

    .line 44
    move-object v7, p0

    .line 45
    invoke-static/range {v7 .. v12}, Lׅ/cz0;->c(Lׅ/u81;Landroid/view/View;ILandroid/view/View;Lkotlin/jvm/functions/Function1;I)Lׅ/nm1;

    .line 46
    .line 47
    .line 48
    new-instance v11, Lׅ/f4;

    .line 49
    .line 50
    const/4 v4, 0x2

    .line 51
    invoke-direct {v11, v10, v4}, Lׅ/f4;-><init>(Landroid/view/View;I)V

    .line 52
    .line 53
    .line 54
    invoke-static/range {v7 .. v12}, Lׅ/cz0;->c(Lׅ/u81;Landroid/view/View;ILandroid/view/View;Lkotlin/jvm/functions/Function1;I)Lׅ/nm1;

    .line 55
    .line 56
    .line 57
    goto :goto_0

    .line 58
    :cond_1
    move-object v7, p0

    .line 59
    goto :goto_0

    .line 60
    :cond_2
    move-object v7, p0

    .line 61
    iget-boolean v0, v7, Lcom/maxmpz/widget/player/SubAAButtonsLayout;->b0:Z

    .line 62
    .line 63
    if-nez v0, :cond_3

    .line 64
    .line 65
    goto :goto_1

    .line 66
    :cond_3
    const v4, 0x7f0d0725

    .line 67
    .line 68
    .line 69
    :goto_1
    xor-int/2addr v0, v5

    .line 70
    iput-boolean v0, v7, Lcom/maxmpz/widget/player/SubAAButtonsLayout;->b0:Z

    .line 71
    .line 72
    iget-object v0, v7, Lcom/maxmpz/widget/player/SubAAButtonsLayout;->w:Ljava/util/ArrayList;

    .line 73
    .line 74
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 75
    .line 76
    .line 77
    move-result v1

    .line 78
    const/4 v3, 0x0

    .line 79
    :goto_2
    if-ge v3, v1, :cond_4

    .line 80
    .line 81
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 82
    .line 83
    .line 84
    move-result-object v6

    .line 85
    add-int/lit8 v3, v3, 0x1

    .line 86
    .line 87
    check-cast v6, Lׅ/fy1;

    .line 88
    .line 89
    iget-object v8, v6, Lׅ/fy1;->A:Landroid/graphics/Rect;

    .line 90
    .line 91
    iget-object v6, v6, Lׅ/fy1;->А:Landroid/graphics/Rect;

    .line 92
    .line 93
    invoke-virtual {v8, v6}, Landroid/graphics/Rect;->set(Landroid/graphics/Rect;)V

    .line 94
    .line 95
    .line 96
    goto :goto_2

    .line 97
    :cond_4
    invoke-interface {p1}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 98
    .line 99
    .line 100
    new-instance p1, Lׅ/gy1;

    .line 101
    .line 102
    invoke-direct {p1, p0}, Lׅ/gy1;-><init>(Lcom/maxmpz/widget/player/SubAAButtonsLayout;)V

    .line 103
    .line 104
    .line 105
    iget-object v0, v7, Lcom/maxmpz/widget/base/SceneFastLayout;->u:Lׅ/rm1;

    .line 106
    .line 107
    invoke-virtual {v0, p1}, Lׅ/rm1;->В(Lׅ/em1;)V

    .line 108
    .line 109
    .line 110
    invoke-virtual {v0, v4, v2}, Lׅ/rm1;->р(IZ)Z

    .line 111
    .line 112
    .line 113
    const/high16 p1, 0x3f000000    # 0.5f

    .line 114
    .line 115
    invoke-static {p1, v5}, Lcom/maxmpz/widget/player/AnimTimeHelper;->calcAnimTime(FZ)F

    .line 116
    .line 117
    .line 118
    move-result p1

    .line 119
    const/4 v1, 0x0

    .line 120
    invoke-virtual {v0, v5, p1, v1}, Lׅ/rm1;->Х(ZFLׅ/gm1;)V

    .line 121
    .line 122
    .line 123
    return-void
.end method

.method public final C1(IZ)V
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-ge p1, v0, :cond_0

    .line 6
    .line 7
    move p1, v0

    .line 8
    :cond_0
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    sub-int/2addr p1, v0

    .line 13
    const/4 v0, 0x0

    .line 14
    if-gez p1, :cond_1

    .line 15
    .line 16
    const/4 p1, 0x0

    .line 17
    :cond_1
    invoke-virtual {p0}, Landroid/view/View;->getScrollX()I

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    if-le v1, p1, :cond_3

    .line 22
    .line 23
    if-eqz p2, :cond_2

    .line 24
    .line 25
    invoke-virtual {p0}, Lcom/maxmpz/widget/player/SubAAButtonsLayout;->E1()V

    .line 26
    .line 27
    .line 28
    new-instance p2, Lׅ/ey1;

    .line 29
    .line 30
    invoke-virtual {p0}, Landroid/view/View;->getScrollX()I

    .line 31
    .line 32
    .line 33
    move-result v1

    .line 34
    sub-int/2addr v1, p1

    .line 35
    invoke-direct {p2, p0, v0, v1}, Lׅ/ey1;-><init>(Lcom/maxmpz/widget/player/SubAAButtonsLayout;ZI)V

    .line 36
    .line 37
    .line 38
    const-wide/16 v0, 0xfa

    .line 39
    .line 40
    long-to-int p1, v0

    .line 41
    invoke-static {p1}, Lcom/maxmpz/widget/player/AnimTimeHelper;->В(I)I

    .line 42
    .line 43
    .line 44
    move-result p1

    .line 45
    int-to-long v0, p1

    .line 46
    invoke-virtual {p2, v0, v1}, Lׅ/e5;->X(J)V

    .line 47
    .line 48
    .line 49
    return-void

    .line 50
    :cond_2
    invoke-virtual {p0, p1}, Landroid/view/View;->setScrollX(I)V

    .line 51
    .line 52
    .line 53
    invoke-virtual {p0}, Lcom/maxmpz/widget/player/SubAAButtonsLayout;->F1()V

    .line 54
    .line 55
    .line 56
    :cond_3
    return-void
.end method

.method public final D1(ZLׅ/dy1;)V
    .locals 12

    .line 1
    iget-object v0, p2, Lׅ/dy1;->x:Lׅ/ey1;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-boolean v0, v0, Lׅ/ey1;->P:Z

    .line 6
    .line 7
    if-ne v0, p1, :cond_0

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    invoke-virtual {p0}, Landroid/view/View;->getPaddingLeft()I

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    sub-int/2addr v0, v1

    .line 19
    invoke-virtual {p0}, Landroid/view/View;->getPaddingRight()I

    .line 20
    .line 21
    .line 22
    move-result v1

    .line 23
    sub-int/2addr v0, v1

    .line 24
    iget v1, p0, Lcom/maxmpz/widget/base/FastLayout;->B:I

    .line 25
    .line 26
    sub-int/2addr v1, v0

    .line 27
    if-eqz p1, :cond_1

    .line 28
    .line 29
    invoke-virtual {p0}, Landroid/view/View;->getScrollX()I

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    sub-int/2addr v1, v0

    .line 34
    goto :goto_0

    .line 35
    :cond_1
    invoke-virtual {p0}, Landroid/view/View;->getScrollX()I

    .line 36
    .line 37
    .line 38
    move-result v1

    .line 39
    :goto_0
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    invoke-virtual {v0}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    iget v0, v0, Landroid/util/DisplayMetrics;->density:F

    .line 48
    .line 49
    const/high16 v2, 0x43af0000    # 350.0f

    .line 50
    .line 51
    mul-float v0, v0, v2

    .line 52
    .line 53
    int-to-float v2, v1

    .line 54
    div-float/2addr v2, v0

    .line 55
    const/high16 v0, 0x447a0000    # 1000.0f

    .line 56
    .line 57
    mul-float v2, v2, v0

    .line 58
    .line 59
    float-to-double v2, v2

    .line 60
    invoke-static {v2, v3}, Lkotlin/math/MathKt;->A(D)J

    .line 61
    .line 62
    .line 63
    move-result-wide v2

    .line 64
    const-wide/16 v4, 0xfa

    .line 65
    .line 66
    cmp-long v0, v2, v4

    .line 67
    .line 68
    if-gez v0, :cond_2

    .line 69
    .line 70
    move-wide v7, v4

    .line 71
    goto :goto_1

    .line 72
    :cond_2
    move-wide v7, v2

    .line 73
    :goto_1
    iget-object v0, p2, Lׅ/dy1;->x:Lׅ/ey1;

    .line 74
    .line 75
    if-eqz v0, :cond_3

    .line 76
    .line 77
    invoke-virtual {v0}, Lׅ/e5;->B()Lׅ/e5;

    .line 78
    .line 79
    .line 80
    :cond_3
    new-instance v6, Lׅ/ey1;

    .line 81
    .line 82
    invoke-direct {v6, p0, p1, v1}, Lׅ/ey1;-><init>(Lcom/maxmpz/widget/player/SubAAButtonsLayout;ZI)V

    .line 83
    .line 84
    .line 85
    const/4 v9, 0x1

    .line 86
    const-wide/16 v10, 0x0

    .line 87
    .line 88
    invoke-virtual/range {v6 .. v11}, Lׅ/e5;->y(JZD)V

    .line 89
    .line 90
    .line 91
    iput-object v6, p2, Lׅ/dy1;->x:Lׅ/ey1;

    .line 92
    .line 93
    return-void
.end method

.method public final E1()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/player/SubAAButtonsLayout;->v:Lׅ/dy1;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, v0, Lׅ/dy1;->x:Lׅ/ey1;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {v0}, Lׅ/e5;->B()Lׅ/e5;

    .line 10
    .line 11
    .line 12
    :cond_0
    iget-object v0, p0, Lcom/maxmpz/widget/player/SubAAButtonsLayout;->v:Lׅ/dy1;

    .line 13
    .line 14
    if-eqz v0, :cond_1

    .line 15
    .line 16
    const/4 v1, 0x0

    .line 17
    iput-object v1, v0, Lׅ/dy1;->x:Lׅ/ey1;

    .line 18
    .line 19
    :cond_1
    invoke-virtual {p0}, Lcom/maxmpz/widget/player/SubAAButtonsLayout;->F1()V

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public final F1()V
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getScrollX()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-static {v1}, Lׅ/h0;->p(Landroid/content/Context;)Z

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    if-eqz v1, :cond_0

    .line 14
    .line 15
    sget-object v1, Lׅ/q20;->L0:Lׅ/yf0;

    .line 16
    .line 17
    invoke-virtual {v1, v0}, Lׅ/zf0;->у(I)V

    .line 18
    .line 19
    .line 20
    return-void

    .line 21
    :cond_0
    sget-object v1, Lׅ/q20;->M0:Lׅ/yf0;

    .line 22
    .line 23
    invoke-virtual {v1, v0}, Lׅ/zf0;->у(I)V

    .line 24
    .line 25
    .line 26
    return-void
.end method

.method public final G1()Z
    .locals 12

    .line 1
    sget-object v0, Lׅ/mi0;->В:Ljava/nio/ByteBuffer;

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    invoke-static {v0, v1}, Lׅ/ik1;->В(Ljava/nio/ByteBuffer;I)I

    .line 5
    .line 6
    .line 7
    move-result v2

    .line 8
    const/4 v3, 0x0

    .line 9
    const/4 v4, 0x1

    .line 10
    if-lt v2, v4, :cond_0

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const/4 v2, 0x4

    .line 14
    invoke-virtual {v0, v2}, Ljava/nio/ByteBuffer;->getInt(I)I

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    if-ne v0, v2, :cond_e

    .line 19
    .line 20
    :goto_0
    iget-object v0, p0, Lcom/maxmpz/widget/player/SubAAButtonsLayout;->v:Lׅ/dy1;

    .line 21
    .line 22
    if-eqz v0, :cond_1

    .line 23
    .line 24
    goto/16 :goto_4

    .line 25
    .line 26
    :cond_1
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    const v2, 0x7f0d015d

    .line 31
    .line 32
    .line 33
    invoke-static {v0, v2}, Lcom/maxmpz/widget/StateBusHelper;->fromContextMainTh(Landroid/content/Context;I)Lcom/maxmpz/widget/StateBus;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    if-nez v0, :cond_2

    .line 38
    .line 39
    goto/16 :goto_4

    .line 40
    .line 41
    :cond_2
    const v5, 0x7f0d03d2

    .line 42
    .line 43
    .line 44
    invoke-interface {v0, v5}, Lcom/maxmpz/widget/StateBus;->getBooleanState(I)Z

    .line 45
    .line 46
    .line 47
    move-result v5

    .line 48
    if-eqz v5, :cond_3

    .line 49
    .line 50
    goto/16 :goto_4

    .line 51
    .line 52
    :cond_3
    const v5, 0x7f0d0087

    .line 53
    .line 54
    .line 55
    invoke-interface {v0, v5}, Lcom/maxmpz/widget/StateBus;->getIntState(I)I

    .line 56
    .line 57
    .line 58
    move-result v5

    .line 59
    if-eqz v5, :cond_4

    .line 60
    .line 61
    goto/16 :goto_4

    .line 62
    .line 63
    :cond_4
    const v5, 0x7f0d0038

    .line 64
    .line 65
    .line 66
    invoke-interface {v0, v5}, Lcom/maxmpz/widget/StateBus;->getIntState(I)I

    .line 67
    .line 68
    .line 69
    move-result v0

    .line 70
    const v5, 0x7f0d0053

    .line 71
    .line 72
    .line 73
    if-eq v0, v5, :cond_5

    .line 74
    .line 75
    goto/16 :goto_4

    .line 76
    .line 77
    :cond_5
    new-instance v7, Lׅ/dy1;

    .line 78
    .line 79
    invoke-direct {v7}, Lׅ/dy1;-><init>()V

    .line 80
    .line 81
    .line 82
    iput-object v7, p0, Lcom/maxmpz/widget/player/SubAAButtonsLayout;->v:Lׅ/dy1;

    .line 83
    .line 84
    iget-object v0, v7, Lׅ/dy1;->А:Landroid/graphics/PointF;

    .line 85
    .line 86
    invoke-static {p0, v0}, Lcom/maxmpz/utils/AUtils;->e(Landroid/view/View;Landroid/graphics/PointF;)V

    .line 87
    .line 88
    .line 89
    invoke-virtual {p0}, Landroid/view/View;->getTranslationZ()F

    .line 90
    .line 91
    .line 92
    move-result v0

    .line 93
    iput v0, v7, Lׅ/dy1;->Н:F

    .line 94
    .line 95
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 96
    .line 97
    .line 98
    move-result-object v0

    .line 99
    const v5, 0x7f01015c

    .line 100
    .line 101
    .line 102
    invoke-static {v0, v5}, Lcom/maxmpz/utils/AUtils;->v(Landroid/content/Context;I)I

    .line 103
    .line 104
    .line 105
    move-result v0

    .line 106
    int-to-float v0, v0

    .line 107
    invoke-virtual {p0, v0}, Landroid/view/View;->setTranslationZ(F)V

    .line 108
    .line 109
    .line 110
    sget-boolean v0, Lׅ/zb;->Р:Z

    .line 111
    .line 112
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 113
    .line 114
    .line 115
    move-result-object v0

    .line 116
    invoke-static {v0}, Lׅ/mr;->b(Landroid/content/Context;)Lׅ/zb;

    .line 117
    .line 118
    .line 119
    move-result-object v0

    .line 120
    const/4 v5, 0x0

    .line 121
    if-eqz v0, :cond_6

    .line 122
    .line 123
    invoke-virtual {v0, p0}, Lׅ/zb;->B(Lׅ/xb;)V

    .line 124
    .line 125
    .line 126
    goto :goto_1

    .line 127
    :cond_6
    move-object v0, v5

    .line 128
    :goto_1
    iput-object v0, v7, Lׅ/dy1;->В:Lׅ/zb;

    .line 129
    .line 130
    iget-object v0, v7, Lׅ/dy1;->A:Lׅ/f80;

    .line 131
    .line 132
    if-eqz v0, :cond_7

    .line 133
    .line 134
    invoke-virtual {v0}, Lׅ/e5;->B()Lׅ/e5;

    .line 135
    .line 136
    .line 137
    :cond_7
    new-instance v0, Lׅ/f80;

    .line 138
    .line 139
    iget v6, v7, Lׅ/dy1;->х:F

    .line 140
    .line 141
    new-instance v8, Lׅ/by1;

    .line 142
    .line 143
    invoke-direct {v8, v7, p0, v3}, Lׅ/by1;-><init>(Lׅ/dy1;Lcom/maxmpz/widget/player/SubAAButtonsLayout;I)V

    .line 144
    .line 145
    .line 146
    const/high16 v3, 0x3f800000    # 1.0f

    .line 147
    .line 148
    invoke-direct {v0, v6, v3, v8}, Lׅ/f80;-><init>(FFLkotlin/jvm/functions/Function1;)V

    .line 149
    .line 150
    .line 151
    const-wide/16 v8, 0xfa

    .line 152
    .line 153
    long-to-int v3, v8

    .line 154
    invoke-static {v3}, Lcom/maxmpz/widget/player/AnimTimeHelper;->В(I)I

    .line 155
    .line 156
    .line 157
    move-result v3

    .line 158
    int-to-long v8, v3

    .line 159
    invoke-virtual {v0, v8, v9}, Lׅ/e5;->X(J)V

    .line 160
    .line 161
    .line 162
    iput-object v0, v7, Lׅ/dy1;->A:Lׅ/f80;

    .line 163
    .line 164
    const/4 v0, -0x1

    .line 165
    iget v3, p0, Lcom/maxmpz/widget/player/SubAAButtonsLayout;->L:I

    .line 166
    .line 167
    if-eq v3, v0, :cond_d

    .line 168
    .line 169
    invoke-virtual {p0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 170
    .line 171
    .line 172
    move-result-object v6

    .line 173
    const-string v8, "null cannot be cast to non-null type android.view.ViewGroup"

    .line 174
    .line 175
    invoke-static {v6, v8}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 176
    .line 177
    .line 178
    check-cast v6, Landroid/view/ViewGroup;

    .line 179
    .line 180
    const-class v8, Lcom/maxmpz/widget/player/LoadableDraggableButtonsBehavior;

    .line 181
    .line 182
    invoke-static {v8, v6, v3}, Lׅ/tt0;->p(Ljava/lang/Class;Landroid/view/View;I)Lׅ/jg;

    .line 183
    .line 184
    .line 185
    move-result-object v3

    .line 186
    check-cast v3, Lcom/maxmpz/widget/player/LoadableDraggableButtonsBehavior;

    .line 187
    .line 188
    iput-object v3, v7, Lׅ/dy1;->X:Lcom/maxmpz/widget/player/LoadableDraggableButtonsBehavior;

    .line 189
    .line 190
    invoke-virtual {v3, v0}, Lcom/maxmpz/widget/base/LoadableBehavior;->А(I)V

    .line 191
    .line 192
    .line 193
    iget-object v0, v3, Lcom/maxmpz/widget/base/LoadableBehavior;->K:Landroid/view/ViewGroup;

    .line 194
    .line 195
    invoke-virtual {v0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 196
    .line 197
    .line 198
    move-result v6

    .line 199
    if-ge v6, v1, :cond_8

    .line 200
    .line 201
    goto :goto_3

    .line 202
    :cond_8
    invoke-virtual {v0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 203
    .line 204
    .line 205
    move-result v6

    .line 206
    sub-int/2addr v6, v4

    .line 207
    invoke-virtual {v0, v6}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 208
    .line 209
    .line 210
    move-result-object v6

    .line 211
    instance-of v8, v6, Lcom/maxmpz/widget/base/SceneFastLayout;

    .line 212
    .line 213
    if-eqz v8, :cond_9

    .line 214
    .line 215
    check-cast v6, Lcom/maxmpz/widget/base/SceneFastLayout;

    .line 216
    .line 217
    goto :goto_2

    .line 218
    :cond_9
    move-object v6, v5

    .line 219
    :goto_2
    if-nez v6, :cond_a

    .line 220
    .line 221
    goto :goto_3

    .line 222
    :cond_a
    iput-object v6, v3, Lcom/maxmpz/widget/player/LoadableDraggableButtonsBehavior;->о:Lcom/maxmpz/widget/base/SceneFastLayout;

    .line 223
    .line 224
    invoke-virtual {v0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 225
    .line 226
    .line 227
    move-result v6

    .line 228
    sub-int/2addr v6, v1

    .line 229
    invoke-virtual {v0, v6}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 230
    .line 231
    .line 232
    move-result-object v1

    .line 233
    instance-of v6, v1, Lcom/maxmpz/widget/base/Shim;

    .line 234
    .line 235
    if-eqz v6, :cond_b

    .line 236
    .line 237
    move-object v5, v1

    .line 238
    check-cast v5, Lcom/maxmpz/widget/base/Shim;

    .line 239
    .line 240
    :cond_b
    if-nez v5, :cond_c

    .line 241
    .line 242
    goto :goto_3

    .line 243
    :cond_c
    const/4 v1, 0x0

    .line 244
    invoke-virtual {v5, v1}, Lcom/maxmpz/widget/base/Shim;->setAlpha(F)V

    .line 245
    .line 246
    .line 247
    iput-object v5, v3, Lcom/maxmpz/widget/player/LoadableDraggableButtonsBehavior;->o:Lcom/maxmpz/widget/base/Shim;

    .line 248
    .line 249
    iput-object v3, v5, Lcom/maxmpz/widget/base/Shim;->B:Lׅ/vt1;

    .line 250
    .line 251
    new-instance v1, Lׅ/ka;

    .line 252
    .line 253
    const/16 v6, 0x11

    .line 254
    .line 255
    invoke-direct {v1, v3, v6, v5}, Lׅ/ka;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 256
    .line 257
    .line 258
    invoke-virtual {v0, v1}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    .line 259
    .line 260
    .line 261
    :cond_d
    :goto_3
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 262
    .line 263
    .line 264
    move-result-object v0

    .line 265
    iget-object v1, v7, Lׅ/dy1;->Х:Lcom/maxmpz/widget/MsgBus;

    .line 266
    .line 267
    invoke-static {v0, v1, v2, p0}, Lcom/maxmpz/widget/MsgBusHelper;->В(Landroid/content/Context;Lcom/maxmpz/widget/MsgBus;ILcom/maxmpz/widget/MsgBusSubscriber;)Lcom/maxmpz/widget/MsgBus;

    .line 268
    .line 269
    .line 270
    move-result-object v6

    .line 271
    iput-object v6, v7, Lׅ/dy1;->Х:Lcom/maxmpz/widget/MsgBus;

    .line 272
    .line 273
    invoke-virtual {p0}, Landroid/view/View;->getId()I

    .line 274
    .line 275
    .line 276
    move-result v9

    .line 277
    const/4 v10, 0x0

    .line 278
    const/4 v11, 0x0

    .line 279
    const v8, 0x7f0d0058

    .line 280
    .line 281
    .line 282
    invoke-interface/range {v6 .. v11}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 283
    .line 284
    .line 285
    invoke-virtual {p0}, Lcom/maxmpz/widget/base/SceneFastLayout;->requestLayout()V

    .line 286
    .line 287
    .line 288
    return v4

    .line 289
    :cond_e
    :goto_4
    return v3
.end method

.method public final H1(Z)V
    .locals 6

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/player/SubAAButtonsLayout;->v:Lׅ/dy1;

    .line 2
    .line 3
    if-eqz v0, :cond_3

    .line 4
    .line 5
    iget-object v1, v0, Lׅ/dy1;->В:Lׅ/zb;

    .line 6
    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    invoke-virtual {v1, p0}, Lׅ/zb;->х(Lׅ/xb;)V

    .line 10
    .line 11
    .line 12
    :cond_0
    iget-object v1, v0, Lׅ/dy1;->A:Lׅ/f80;

    .line 13
    .line 14
    if-eqz v1, :cond_1

    .line 15
    .line 16
    invoke-virtual {v1}, Lׅ/e5;->B()Lׅ/e5;

    .line 17
    .line 18
    .line 19
    :cond_1
    const/4 v1, 0x0

    .line 20
    if-eqz p1, :cond_2

    .line 21
    .line 22
    new-instance v2, Lׅ/f80;

    .line 23
    .line 24
    iget v3, v0, Lׅ/dy1;->х:F

    .line 25
    .line 26
    new-instance v4, Lׅ/by1;

    .line 27
    .line 28
    const/4 v5, 0x1

    .line 29
    invoke-direct {v4, v0, p0, v5}, Lׅ/by1;-><init>(Lׅ/dy1;Lcom/maxmpz/widget/player/SubAAButtonsLayout;I)V

    .line 30
    .line 31
    .line 32
    invoke-direct {v2, v3, v1, v4}, Lׅ/f80;-><init>(FFLkotlin/jvm/functions/Function1;)V

    .line 33
    .line 34
    .line 35
    const-wide/16 v3, 0xfa

    .line 36
    .line 37
    long-to-int v1, v3

    .line 38
    invoke-static {v1}, Lcom/maxmpz/widget/player/AnimTimeHelper;->В(I)I

    .line 39
    .line 40
    .line 41
    move-result v1

    .line 42
    int-to-long v3, v1

    .line 43
    invoke-virtual {v2, v3, v4}, Lׅ/e5;->X(J)V

    .line 44
    .line 45
    .line 46
    iput-object v2, v0, Lׅ/dy1;->A:Lׅ/f80;

    .line 47
    .line 48
    goto :goto_0

    .line 49
    :cond_2
    iput v1, v0, Lׅ/dy1;->х:F

    .line 50
    .line 51
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 52
    .line 53
    .line 54
    :goto_0
    invoke-virtual {p0, p1}, Lcom/maxmpz/widget/player/SubAAButtonsLayout;->A1(Z)V

    .line 55
    .line 56
    .line 57
    :cond_3
    invoke-virtual {p0, p1}, Lcom/maxmpz/widget/player/SubAAButtonsLayout;->u1(Z)V

    .line 58
    .line 59
    .line 60
    iget-object p1, p0, Lcom/maxmpz/widget/player/SubAAButtonsLayout;->c0:Ljava/util/ArrayList;

    .line 61
    .line 62
    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    .line 63
    .line 64
    .line 65
    move-result v0

    .line 66
    invoke-virtual {p1, v0}, Ljava/util/ArrayList;->listIterator(I)Ljava/util/ListIterator;

    .line 67
    .line 68
    .line 69
    move-result-object v0

    .line 70
    :cond_4
    invoke-interface {v0}, Ljava/util/ListIterator;->hasPrevious()Z

    .line 71
    .line 72
    .line 73
    move-result v1

    .line 74
    if-eqz v1, :cond_5

    .line 75
    .line 76
    invoke-interface {v0}, Ljava/util/ListIterator;->previous()Ljava/lang/Object;

    .line 77
    .line 78
    .line 79
    move-result-object v1

    .line 80
    check-cast v1, Lׅ/tx;

    .line 81
    .line 82
    if-eqz v1, :cond_4

    .line 83
    .line 84
    invoke-interface {v0}, Ljava/util/ListIterator;->nextIndex()I

    .line 85
    .line 86
    .line 87
    move-result v0

    .line 88
    goto :goto_1

    .line 89
    :cond_5
    const/4 v0, -0x1

    .line 90
    :goto_1
    add-int/lit8 v1, v0, 0x1

    .line 91
    .line 92
    new-array v1, v1, [I

    .line 93
    .line 94
    const/4 v2, 0x0

    .line 95
    if-ltz v0, :cond_7

    .line 96
    .line 97
    const/4 v3, 0x0

    .line 98
    :goto_2
    invoke-virtual {p1, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 99
    .line 100
    .line 101
    move-result-object v4

    .line 102
    check-cast v4, Lׅ/tx;

    .line 103
    .line 104
    if-eqz v4, :cond_6

    .line 105
    .line 106
    invoke-interface {v4}, Lׅ/tx;->K()I

    .line 107
    .line 108
    .line 109
    move-result v4

    .line 110
    aput v4, v1, v3

    .line 111
    .line 112
    :cond_6
    if-eq v3, v0, :cond_7

    .line 113
    .line 114
    add-int/lit8 v3, v3, 0x1

    .line 115
    .line 116
    goto :goto_2

    .line 117
    :cond_7
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 118
    .line 119
    .line 120
    move-result-object p1

    .line 121
    invoke-static {p1}, Lׅ/h0;->p(Landroid/content/Context;)Z

    .line 122
    .line 123
    .line 124
    move-result p1

    .line 125
    if-eqz p1, :cond_8

    .line 126
    .line 127
    sget-object p1, Lׅ/q20;->F0:Lׅ/bi0;

    .line 128
    .line 129
    sget-object v0, Lׅ/q20;->Н:[Lkotlin/reflect/KProperty;

    .line 130
    .line 131
    const/4 v3, 0x1

    .line 132
    aget-object v0, v0, v3

    .line 133
    .line 134
    invoke-virtual {p1, v1}, Lׅ/bi0;->К([I)V

    .line 135
    .line 136
    .line 137
    goto :goto_3

    .line 138
    :cond_8
    sget-object p1, Lׅ/q20;->P0:Lׅ/bi0;

    .line 139
    .line 140
    sget-object v0, Lׅ/q20;->Н:[Lkotlin/reflect/KProperty;

    .line 141
    .line 142
    const/4 v3, 0x2

    .line 143
    aget-object v0, v0, v3

    .line 144
    .line 145
    invoke-virtual {p1, v1}, Lׅ/bi0;->К([I)V

    .line 146
    .line 147
    .line 148
    :goto_3
    sget-object p1, Lׅ/q20;->INSTANCE:Lׅ/q20;

    .line 149
    .line 150
    invoke-virtual {p1, v2}, Lׅ/m30;->c(Z)V

    .line 151
    .line 152
    .line 153
    return-void
.end method

.method public final synthetic U(FFZ)V
    .locals 0

    .line 1
    return-void
.end method

.method public final synthetic W(FFZ)Z
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public final dispatchTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getAlpha()F

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    cmpg-float v0, v0, v1

    .line 7
    .line 8
    if-nez v0, :cond_0

    .line 9
    .line 10
    const/4 p1, 0x0

    .line 11
    return p1

    .line 12
    :cond_0
    invoke-super {p0, p1}, Landroid/view/ViewGroup;->dispatchTouchEvent(Landroid/view/MotionEvent;)Z

    .line 13
    .line 14
    .line 15
    move-result p1

    .line 16
    return p1
.end method

.method public final g1(Lׅ/f30;IIIIIZ)I
    .locals 0

    .line 1
    const/high16 p2, 0x40000000    # 2.0f

    .line 2
    .line 3
    iget p1, p1, Lׅ/f30;->O:F

    .line 4
    .line 5
    iget p3, p0, Lcom/maxmpz/widget/player/SubAAButtonsLayout;->I:I

    .line 6
    .line 7
    invoke-static {p3, p2, p7, p1}, Lcom/maxmpz/widget/base/FastLayout;->s1(IIZF)I

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    return p1
.end method

.method public final getBooleanState(I)Z
    .locals 1

    .line 1
    const v0, 0x7f0d074a

    .line 2
    .line 3
    .line 4
    if-ne p1, v0, :cond_0

    .line 5
    .line 6
    iget-boolean p1, p0, Lcom/maxmpz/widget/player/SubAAButtonsLayout;->U:Z

    .line 7
    .line 8
    return p1

    .line 9
    :cond_0
    const v0, 0x7f0d0709

    .line 10
    .line 11
    .line 12
    if-ne p1, v0, :cond_1

    .line 13
    .line 14
    iget-boolean p1, p0, Lcom/maxmpz/widget/player/SubAAButtonsLayout;->V:Z

    .line 15
    .line 16
    return p1

    .line 17
    :cond_1
    const v0, 0x7f0d074e

    .line 18
    .line 19
    .line 20
    if-ne p1, v0, :cond_2

    .line 21
    .line 22
    iget-boolean p1, p0, Lcom/maxmpz/widget/player/SubAAButtonsLayout;->W:Z

    .line 23
    .line 24
    return p1

    .line 25
    :cond_2
    const/4 p1, 0x0

    .line 26
    return p1
.end method

.method public final getFloatState(I)F
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public final getIntState(I)I
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public final getLongState(I)J
    .locals 2

    .line 1
    const-wide/16 v0, 0x0

    .line 2
    .line 3
    return-wide v0
.end method

.method public final getObjectState(I)Ljava/lang/Object;
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return-object p1
.end method

.method public final getStateMsgBus()Lcom/maxmpz/widget/MsgBus;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/player/SubAAButtonsLayout;->T:Lcom/maxmpz/widget/MsgBus;

    .line 2
    .line 3
    return-object v0
.end method

.method public final getStringState(I)Ljava/lang/String;
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return-object p1
.end method

.method public final getSuggestedMinimumHeight()I
    .locals 2

    .line 1
    iget-boolean v0, p0, Lcom/maxmpz/widget/player/SubAAButtonsLayout;->W:Z

    .line 2
    .line 3
    iget v1, p0, Lcom/maxmpz/widget/player/SubAAButtonsLayout;->I:I

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget v0, p0, Lcom/maxmpz/widget/player/SubAAButtonsLayout;->D:I

    .line 8
    .line 9
    add-int/2addr v0, v1

    .line 10
    add-int/2addr v1, v0

    .line 11
    :cond_0
    invoke-virtual {p0}, Landroid/view/View;->getPaddingTop()I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    add-int/2addr v0, v1

    .line 16
    invoke-virtual {p0}, Landroid/view/View;->getPaddingBottom()I

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    add-int/2addr v1, v0

    .line 21
    return v1
.end method

.method public final synthetic h0(FF)V
    .locals 0

    .line 1
    return-void
.end method

.method public final h1(Lׅ/f30;IIIIIZLandroid/view/View;)I
    .locals 0

    .line 1
    iget p2, p0, Lcom/maxmpz/widget/player/SubAAButtonsLayout;->G:I

    .line 2
    .line 3
    const/high16 p3, 0x40000000    # 2.0f

    .line 4
    .line 5
    iget p1, p1, Lׅ/f30;->O:F

    .line 6
    .line 7
    invoke-static {p2, p3, p7, p1}, Lcom/maxmpz/widget/base/FastLayout;->s1(IIZF)I

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    return p1
.end method

.method public final onAttachedToWindow()V
    .locals 3

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lcom/maxmpz/widget/player/SubAAButtonsLayout;->T:Lcom/maxmpz/widget/MsgBus;

    .line 6
    .line 7
    invoke-virtual {p0}, Landroid/view/View;->getId()I

    .line 8
    .line 9
    .line 10
    move-result v2

    .line 11
    invoke-static {v0, v1, v2, p0}, Lcom/maxmpz/widget/MsgBusHelper;->В(Landroid/content/Context;Lcom/maxmpz/widget/MsgBus;ILcom/maxmpz/widget/MsgBusSubscriber;)Lcom/maxmpz/widget/MsgBus;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    iput-object v0, p0, Lcom/maxmpz/widget/player/SubAAButtonsLayout;->T:Lcom/maxmpz/widget/MsgBus;

    .line 16
    .line 17
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    invoke-static {v0}, Lׅ/cx1;->В(Landroid/content/Context;)Lׅ/bx1;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-interface {v0}, Lׅ/bx1;->A()Lׅ/bx1;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    invoke-interface {v0, p0}, Lׅ/bx1;->А(Lcom/maxmpz/widget/StateBus;)V

    .line 30
    .line 31
    .line 32
    invoke-super {p0}, Landroid/view/ViewGroup;->onAttachedToWindow()V

    .line 33
    .line 34
    .line 35
    return-void
.end method

.method public final onBusMsg(Lcom/maxmpz/widget/MsgBus;IIILjava/lang/Object;)V
    .locals 7

    .line 1
    const p1, 0x7f0d0529

    .line 2
    .line 3
    .line 4
    if-ne p2, p1, :cond_0

    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/maxmpz/widget/player/SubAAButtonsLayout;->G1()Z

    .line 7
    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    const p1, 0x7f0d052a

    .line 11
    .line 12
    .line 13
    const/4 v6, 0x1

    .line 14
    if-ne p2, p1, :cond_1

    .line 15
    .line 16
    invoke-virtual {p0, v6}, Lcom/maxmpz/widget/player/SubAAButtonsLayout;->H1(Z)V

    .line 17
    .line 18
    .line 19
    return-void

    .line 20
    :cond_1
    const p1, 0x7f0d005a

    .line 21
    .line 22
    .line 23
    const/4 p4, 0x0

    .line 24
    if-ne p2, p1, :cond_3

    .line 25
    .line 26
    if-ne p3, v6, :cond_2

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_2
    const/4 v6, 0x0

    .line 30
    :goto_0
    invoke-virtual {p0, v6}, Lcom/maxmpz/widget/player/SubAAButtonsLayout;->H1(Z)V

    .line 31
    .line 32
    .line 33
    return-void

    .line 34
    :cond_3
    const p1, 0x7f0d0532

    .line 35
    .line 36
    .line 37
    if-ne p2, p1, :cond_4

    .line 38
    .line 39
    invoke-static {p0, v6}, Lcom/maxmpz/widget/player/SubAAButtonsLayout;->y1(Lcom/maxmpz/widget/player/SubAAButtonsLayout;Z)V

    .line 40
    .line 41
    .line 42
    return-void

    .line 43
    :cond_4
    const p1, 0x7f0d0534

    .line 44
    .line 45
    .line 46
    if-ne p2, p1, :cond_5

    .line 47
    .line 48
    invoke-static {p0, p4}, Lcom/maxmpz/widget/player/SubAAButtonsLayout;->y1(Lcom/maxmpz/widget/player/SubAAButtonsLayout;Z)V

    .line 49
    .line 50
    .line 51
    return-void

    .line 52
    :cond_5
    const p1, 0x7f0d0510

    .line 53
    .line 54
    .line 55
    const/4 p5, 0x0

    .line 56
    if-ne p2, p1, :cond_8

    .line 57
    .line 58
    if-ne p3, v6, :cond_6

    .line 59
    .line 60
    goto :goto_1

    .line 61
    :cond_6
    const/4 v6, 0x0

    .line 62
    :goto_1
    iget-boolean p1, p0, Lcom/maxmpz/widget/player/SubAAButtonsLayout;->V:Z

    .line 63
    .line 64
    if-eq p1, v6, :cond_d

    .line 65
    .line 66
    new-instance p1, Lׅ/cy1;

    .line 67
    .line 68
    invoke-direct {p1, p0, v6, p4}, Lׅ/cy1;-><init>(Lcom/maxmpz/widget/player/SubAAButtonsLayout;ZI)V

    .line 69
    .line 70
    .line 71
    invoke-virtual {p0, p1}, Lcom/maxmpz/widget/player/SubAAButtonsLayout;->B1(Lkotlin/jvm/functions/Function0;)V

    .line 72
    .line 73
    .line 74
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 75
    .line 76
    .line 77
    move-result-object p1

    .line 78
    invoke-static {p1}, Lׅ/h0;->p(Landroid/content/Context;)Z

    .line 79
    .line 80
    .line 81
    move-result p1

    .line 82
    if-eqz p1, :cond_7

    .line 83
    .line 84
    sget-object p1, Lׅ/q20;->J0:Lׅ/zh0;

    .line 85
    .line 86
    invoke-virtual {p1, v6}, Lׅ/hh;->у(Z)V

    .line 87
    .line 88
    .line 89
    goto :goto_2

    .line 90
    :cond_7
    sget-object p1, Lׅ/q20;->K0:Lׅ/zh0;

    .line 91
    .line 92
    invoke-virtual {p1, v6}, Lׅ/hh;->у(Z)V

    .line 93
    .line 94
    .line 95
    :goto_2
    iget-object p1, p0, Lcom/maxmpz/widget/player/SubAAButtonsLayout;->T:Lcom/maxmpz/widget/MsgBus;

    .line 96
    .line 97
    const p2, 0x7f0d0709

    .line 98
    .line 99
    .line 100
    invoke-interface {p1, p2, v6, p4, p5}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 101
    .line 102
    .line 103
    return-void

    .line 104
    :cond_8
    const p1, 0x7f0d0540

    .line 105
    .line 106
    .line 107
    if-ne p2, p1, :cond_d

    .line 108
    .line 109
    if-ne p3, v6, :cond_9

    .line 110
    .line 111
    const/4 p1, 0x1

    .line 112
    goto :goto_3

    .line 113
    :cond_9
    const/4 p1, 0x0

    .line 114
    :goto_3
    iget-boolean p2, p0, Lcom/maxmpz/widget/player/SubAAButtonsLayout;->W:Z

    .line 115
    .line 116
    if-eq p2, p1, :cond_d

    .line 117
    .line 118
    invoke-virtual {p0}, Landroid/view/View;->getRootView()Landroid/view/View;

    .line 119
    .line 120
    .line 121
    move-result-object p2

    .line 122
    const p3, 0x7f0d0207

    .line 123
    .line 124
    .line 125
    invoke-virtual {p2, p3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 126
    .line 127
    .line 128
    move-result-object p2

    .line 129
    invoke-static {p2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 130
    .line 131
    .line 132
    check-cast p2, Lcom/maxmpz/widget/base/SceneFastLayout;

    .line 133
    .line 134
    iget-object v0, p2, Lcom/maxmpz/widget/base/SceneFastLayout;->u:Lׅ/rm1;

    .line 135
    .line 136
    iget p2, v0, Lׅ/rm1;->B:I

    .line 137
    .line 138
    if-nez p2, :cond_a

    .line 139
    .line 140
    new-instance p2, Lׅ/cy1;

    .line 141
    .line 142
    const/4 p3, 0x1

    .line 143
    invoke-direct {p2, p0, p1, p3}, Lׅ/cy1;-><init>(Lcom/maxmpz/widget/player/SubAAButtonsLayout;ZI)V

    .line 144
    .line 145
    .line 146
    invoke-virtual {p0, p2}, Lcom/maxmpz/widget/player/SubAAButtonsLayout;->B1(Lkotlin/jvm/functions/Function0;)V

    .line 147
    .line 148
    .line 149
    iget v1, v0, Lׅ/rm1;->X:I

    .line 150
    .line 151
    const/4 v4, -0x1

    .line 152
    const/4 v5, -0x1

    .line 153
    const/4 v2, 0x0

    .line 154
    const/4 v3, 0x0

    .line 155
    invoke-virtual/range {v0 .. v6}, Lׅ/rm1;->p(IZZIIZ)I

    .line 156
    .line 157
    .line 158
    const/high16 p2, 0x3f000000    # 0.5f

    .line 159
    .line 160
    invoke-static {p2, p3}, Lcom/maxmpz/widget/player/AnimTimeHelper;->calcAnimTime(FZ)F

    .line 161
    .line 162
    .line 163
    move-result p2

    .line 164
    invoke-virtual {v0, v6, p2, p5}, Lׅ/rm1;->Х(ZFLׅ/gm1;)V

    .line 165
    .line 166
    .line 167
    goto :goto_4

    .line 168
    :cond_a
    iput-boolean p1, p0, Lcom/maxmpz/widget/player/SubAAButtonsLayout;->W:Z

    .line 169
    .line 170
    invoke-virtual {p0}, Lcom/maxmpz/widget/base/SceneFastLayout;->requestLayout()V

    .line 171
    .line 172
    .line 173
    :goto_4
    if-eqz p1, :cond_b

    .line 174
    .line 175
    const/4 v6, 0x2

    .line 176
    :cond_b
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 177
    .line 178
    .line 179
    move-result-object p2

    .line 180
    invoke-static {p2}, Lׅ/h0;->p(Landroid/content/Context;)Z

    .line 181
    .line 182
    .line 183
    move-result p2

    .line 184
    if-eqz p2, :cond_c

    .line 185
    .line 186
    sget-object p2, Lׅ/q20;->N0:Lׅ/ci0;

    .line 187
    .line 188
    invoke-virtual {p2, v6}, Lׅ/zf0;->у(I)V

    .line 189
    .line 190
    .line 191
    goto :goto_5

    .line 192
    :cond_c
    sget-object p2, Lׅ/q20;->O0:Lׅ/ci0;

    .line 193
    .line 194
    invoke-virtual {p2, v6}, Lׅ/zf0;->у(I)V

    .line 195
    .line 196
    .line 197
    :goto_5
    iget-object p2, p0, Lcom/maxmpz/widget/player/SubAAButtonsLayout;->T:Lcom/maxmpz/widget/MsgBus;

    .line 198
    .line 199
    const p3, 0x7f0d074e

    .line 200
    .line 201
    .line 202
    invoke-interface {p2, p3, p1, p4, p5}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 203
    .line 204
    .line 205
    :cond_d
    return-void
.end method

.method public final onDetachedFromWindow()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-virtual {p0, v0}, Lcom/maxmpz/widget/player/SubAAButtonsLayout;->A1(Z)V

    .line 3
    .line 4
    .line 5
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-static {v0}, Lׅ/cx1;->В(Landroid/content/Context;)Lׅ/bx1;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-interface {v0}, Lׅ/bx1;->A()Lׅ/bx1;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-interface {v0, p0}, Lׅ/bx1;->В(Lcom/maxmpz/widget/StateBus;)V

    .line 18
    .line 19
    .line 20
    iget-object v0, p0, Lcom/maxmpz/widget/player/SubAAButtonsLayout;->T:Lcom/maxmpz/widget/MsgBus;

    .line 21
    .line 22
    invoke-static {v0, p0}, Lcom/maxmpz/widget/MsgBusHelper;->А(Lcom/maxmpz/widget/MsgBus;Lcom/maxmpz/widget/MsgBusSubscriber;)V

    .line 23
    .line 24
    .line 25
    sget-object v0, Lcom/maxmpz/widget/MsgBus;->В:Lׅ/qw0;

    .line 26
    .line 27
    iput-object v0, p0, Lcom/maxmpz/widget/player/SubAAButtonsLayout;->T:Lcom/maxmpz/widget/MsgBus;

    .line 28
    .line 29
    invoke-super {p0}, Lcom/maxmpz/widget/base/SceneFastLayout;->onDetachedFromWindow()V

    .line 30
    .line 31
    .line 32
    return-void
.end method

.method public final onDraw(Landroid/graphics/Canvas;)V
    .locals 12

    .line 1
    invoke-super {p0, p1}, Landroid/view/ViewGroup;->onDraw(Landroid/graphics/Canvas;)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/maxmpz/widget/player/SubAAButtonsLayout;->v:Lׅ/dy1;

    .line 5
    .line 6
    if-eqz v0, :cond_3

    .line 7
    .line 8
    iget-object v1, p0, Lcom/maxmpz/widget/base/SceneFastLayout;->u:Lׅ/rm1;

    .line 9
    .line 10
    iget v1, v1, Lׅ/rm1;->A:F

    .line 11
    .line 12
    iget-object v2, p0, Lcom/maxmpz/widget/player/SubAAButtonsLayout;->w:Ljava/util/ArrayList;

    .line 13
    .line 14
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 15
    .line 16
    .line 17
    move-result v3

    .line 18
    const/4 v4, 0x0

    .line 19
    :cond_0
    :goto_0
    if-ge v4, v3, :cond_3

    .line 20
    .line 21
    invoke-virtual {v2, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v5

    .line 25
    add-int/lit8 v4, v4, 0x1

    .line 26
    .line 27
    check-cast v5, Lׅ/fy1;

    .line 28
    .line 29
    if-eqz v5, :cond_0

    .line 30
    .line 31
    iget-boolean v6, v5, Lׅ/fy1;->B:Z

    .line 32
    .line 33
    iget-object v7, v5, Lׅ/fy1;->А:Landroid/graphics/Rect;

    .line 34
    .line 35
    iget-object v5, v5, Lׅ/fy1;->A:Landroid/graphics/Rect;

    .line 36
    .line 37
    if-eqz v6, :cond_1

    .line 38
    .line 39
    iget-object v6, p0, Lcom/maxmpz/widget/player/SubAAButtonsLayout;->M:Landroid/graphics/drawable/Drawable;

    .line 40
    .line 41
    goto :goto_1

    .line 42
    :cond_1
    iget-object v6, p0, Lcom/maxmpz/widget/player/SubAAButtonsLayout;->J:Landroid/graphics/drawable/Drawable;

    .line 43
    .line 44
    :goto_1
    if-eqz v6, :cond_0

    .line 45
    .line 46
    const/high16 v8, 0x437f0000    # 255.0f

    .line 47
    .line 48
    iget v9, v0, Lׅ/dy1;->х:F

    .line 49
    .line 50
    mul-float v9, v9, v8

    .line 51
    .line 52
    invoke-static {v9}, Lkotlin/math/MathKt;->А(F)I

    .line 53
    .line 54
    .line 55
    move-result v8

    .line 56
    invoke-virtual {v6, v8}, Landroid/graphics/drawable/Drawable;->setAlpha(I)V

    .line 57
    .line 58
    .line 59
    invoke-virtual {v5}, Landroid/graphics/Rect;->isEmpty()Z

    .line 60
    .line 61
    .line 62
    move-result v8

    .line 63
    if-nez v8, :cond_2

    .line 64
    .line 65
    iget v8, v5, Landroid/graphics/Rect;->left:I

    .line 66
    .line 67
    iget v9, v7, Landroid/graphics/Rect;->left:I

    .line 68
    .line 69
    invoke-static {v8, v9, v1}, Lcom/maxmpz/utils/Utils;->X(IIF)I

    .line 70
    .line 71
    .line 72
    move-result v8

    .line 73
    iget v9, v5, Landroid/graphics/Rect;->top:I

    .line 74
    .line 75
    iget v10, v7, Landroid/graphics/Rect;->top:I

    .line 76
    .line 77
    invoke-static {v9, v10, v1}, Lcom/maxmpz/utils/Utils;->X(IIF)I

    .line 78
    .line 79
    .line 80
    move-result v9

    .line 81
    iget v10, v5, Landroid/graphics/Rect;->right:I

    .line 82
    .line 83
    iget v11, v7, Landroid/graphics/Rect;->right:I

    .line 84
    .line 85
    invoke-static {v10, v11, v1}, Lcom/maxmpz/utils/Utils;->X(IIF)I

    .line 86
    .line 87
    .line 88
    move-result v10

    .line 89
    iget v5, v5, Landroid/graphics/Rect;->bottom:I

    .line 90
    .line 91
    iget v7, v7, Landroid/graphics/Rect;->bottom:I

    .line 92
    .line 93
    invoke-static {v5, v7, v1}, Lcom/maxmpz/utils/Utils;->X(IIF)I

    .line 94
    .line 95
    .line 96
    move-result v5

    .line 97
    invoke-virtual {v6, v8, v9, v10, v5}, Landroid/graphics/drawable/Drawable;->setBounds(IIII)V

    .line 98
    .line 99
    .line 100
    goto :goto_2

    .line 101
    :cond_2
    invoke-virtual {v6, v7}, Landroid/graphics/drawable/Drawable;->setBounds(Landroid/graphics/Rect;)V

    .line 102
    .line 103
    .line 104
    :goto_2
    invoke-virtual {v6, p1}, Landroid/graphics/drawable/Drawable;->draw(Landroid/graphics/Canvas;)V

    .line 105
    .line 106
    .line 107
    goto :goto_0

    .line 108
    :cond_3
    return-void
.end method

.method public final onInterceptTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/player/SubAAButtonsLayout;->N:Lׅ/r72;

    .line 2
    .line 3
    if-eqz v0, :cond_2

    .line 4
    .line 5
    iget-object v0, v0, Lׅ/gn1;->A:Lׅ/m0;

    .line 6
    .line 7
    invoke-virtual {v0, p1}, Lׅ/m0;->х(Landroid/view/MotionEvent;)I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_1

    .line 12
    .line 13
    const/4 v1, 0x1

    .line 14
    if-eq v0, v1, :cond_0

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    return v1

    .line 18
    :cond_1
    const/4 p1, 0x0

    .line 19
    return p1

    .line 20
    :cond_2
    :goto_0
    invoke-super {p0, p1}, Lcom/maxmpz/widget/base/FastLayout;->onInterceptTouchEvent(Landroid/view/MotionEvent;)Z

    .line 21
    .line 22
    .line 23
    move-result p1

    .line 24
    return p1
.end method

.method public final onLayout(ZIIII)V
    .locals 26

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    iget-object v0, v1, Lcom/maxmpz/widget/base/SceneFastLayout;->u:Lׅ/rm1;

    .line 4
    .line 5
    iget-boolean v2, v0, Lׅ/rm1;->i:Z

    .line 6
    .line 7
    const/4 v3, 0x1

    .line 8
    if-nez v2, :cond_1

    .line 9
    .line 10
    iget v2, v0, Lׅ/rm1;->B:I

    .line 11
    .line 12
    if-eq v2, v3, :cond_0

    .line 13
    .line 14
    iget v0, v0, Lׅ/rm1;->f:I

    .line 15
    .line 16
    if-eqz v0, :cond_1

    .line 17
    .line 18
    :cond_0
    return-void

    .line 19
    :cond_1
    iget-object v0, v1, Lcom/maxmpz/widget/player/SubAAButtonsLayout;->v:Lׅ/dy1;

    .line 20
    .line 21
    if-eqz v0, :cond_2

    .line 22
    .line 23
    if-eqz v0, :cond_2

    .line 24
    .line 25
    iget-object v0, v0, Lׅ/dy1;->А:Landroid/graphics/PointF;

    .line 26
    .line 27
    invoke-static {v1, v0}, Lcom/maxmpz/utils/AUtils;->e(Landroid/view/View;Landroid/graphics/PointF;)V

    .line 28
    .line 29
    .line 30
    :cond_2
    sub-int v0, p4, p2

    .line 31
    .line 32
    invoke-virtual {v1}, Landroid/view/View;->getPaddingLeft()I

    .line 33
    .line 34
    .line 35
    move-result v2

    .line 36
    sub-int/2addr v0, v2

    .line 37
    invoke-virtual {v1}, Landroid/view/View;->getPaddingRight()I

    .line 38
    .line 39
    .line 40
    move-result v2

    .line 41
    sub-int/2addr v0, v2

    .line 42
    iget-boolean v2, v1, Lcom/maxmpz/widget/player/SubAAButtonsLayout;->U:Z

    .line 43
    .line 44
    iget v4, v1, Lcom/maxmpz/widget/player/SubAAButtonsLayout;->G:I

    .line 45
    .line 46
    invoke-virtual {v1}, Landroid/view/View;->getWidth()I

    .line 47
    .line 48
    .line 49
    move-result v5

    .line 50
    invoke-virtual {v1}, Landroid/view/View;->getPaddingRight()I

    .line 51
    .line 52
    .line 53
    move-result v6

    .line 54
    sub-int/2addr v5, v6

    .line 55
    invoke-virtual {v1}, Landroid/view/View;->getPaddingTop()I

    .line 56
    .line 57
    .line 58
    move-result v6

    .line 59
    iget v7, v1, Lcom/maxmpz/widget/player/SubAAButtonsLayout;->I:I

    .line 60
    .line 61
    add-int v8, v6, v7

    .line 62
    .line 63
    sub-int v9, v0, v4

    .line 64
    .line 65
    const/4 v10, 0x2

    .line 66
    div-int/2addr v9, v10

    .line 67
    iget v11, v1, Lcom/maxmpz/widget/player/SubAAButtonsLayout;->z:I

    .line 68
    .line 69
    add-int v12, v4, v11

    .line 70
    .line 71
    div-int/2addr v9, v12

    .line 72
    invoke-virtual {v1}, Landroid/view/View;->getPaddingLeft()I

    .line 73
    .line 74
    .line 75
    move-result v13

    .line 76
    div-int/2addr v0, v10

    .line 77
    add-int/2addr v0, v13

    .line 78
    iget-boolean v13, v1, Lcom/maxmpz/widget/player/SubAAButtonsLayout;->W:Z

    .line 79
    .line 80
    if-eqz v13, :cond_3

    .line 81
    .line 82
    const/16 v13, 0x10

    .line 83
    .line 84
    goto :goto_0

    .line 85
    :cond_3
    const v13, 0x7fffffff

    .line 86
    .line 87
    .line 88
    :goto_0
    if-eqz v2, :cond_4

    .line 89
    .line 90
    add-int v14, v5, v11

    .line 91
    .line 92
    goto :goto_1

    .line 93
    :cond_4
    add-int/lit8 v14, v9, 0x1

    .line 94
    .line 95
    add-int/2addr v14, v9

    .line 96
    mul-int v14, v14, v12

    .line 97
    .line 98
    :goto_1
    const/16 v16, 0x20

    .line 99
    .line 100
    move/from16 v17, v9

    .line 101
    .line 102
    move/from16 v18, v17

    .line 103
    .line 104
    move v3, v14

    .line 105
    move/from16 v20, v3

    .line 106
    .line 107
    const/4 v15, 0x0

    .line 108
    const/16 v19, 0x0

    .line 109
    .line 110
    const/16 v21, 0x0

    .line 111
    .line 112
    :goto_2
    add-int/lit8 v22, v16, -0x1

    .line 113
    .line 114
    iget-object v10, v1, Lcom/maxmpz/widget/player/SubAAButtonsLayout;->w:Ljava/util/ArrayList;

    .line 115
    .line 116
    if-lez v16, :cond_11

    .line 117
    .line 118
    move/from16 v16, v0

    .line 119
    .line 120
    if-ne v15, v13, :cond_5

    .line 121
    .line 122
    iget v0, v1, Lcom/maxmpz/widget/player/SubAAButtonsLayout;->D:I

    .line 123
    .line 124
    add-int/2addr v0, v7

    .line 125
    add-int/2addr v6, v0

    .line 126
    add-int/2addr v8, v0

    .line 127
    move/from16 v17, v9

    .line 128
    .line 129
    move/from16 v18, v17

    .line 130
    .line 131
    move v0, v14

    .line 132
    const/16 v19, 0x0

    .line 133
    .line 134
    const/16 v21, 0x0

    .line 135
    .line 136
    goto :goto_3

    .line 137
    :cond_5
    move/from16 v0, v20

    .line 138
    .line 139
    :goto_3
    if-lt v15, v13, :cond_6

    .line 140
    .line 141
    sub-int v20, v15, v13

    .line 142
    .line 143
    move/from16 v25, v20

    .line 144
    .line 145
    move/from16 v20, v2

    .line 146
    .line 147
    move/from16 v2, v25

    .line 148
    .line 149
    goto :goto_4

    .line 150
    :cond_6
    move/from16 v20, v2

    .line 151
    .line 152
    move v2, v15

    .line 153
    :goto_4
    move/from16 v23, v4

    .line 154
    .line 155
    if-ltz v15, :cond_7

    .line 156
    .line 157
    invoke-virtual {v10}, Ljava/util/ArrayList;->size()I

    .line 158
    .line 159
    .line 160
    move-result v4

    .line 161
    if-ge v15, v4, :cond_7

    .line 162
    .line 163
    invoke-virtual {v10, v15}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 164
    .line 165
    .line 166
    move-result-object v4

    .line 167
    goto :goto_5

    .line 168
    :cond_7
    new-instance v4, Lׅ/fy1;

    .line 169
    .line 170
    invoke-direct {v4, v15}, Lׅ/fy1;-><init>(I)V

    .line 171
    .line 172
    .line 173
    invoke-virtual {v10, v15, v4}, Ljava/util/ArrayList;->add(ILjava/lang/Object;)V

    .line 174
    .line 175
    .line 176
    :goto_5
    check-cast v4, Lׅ/fy1;

    .line 177
    .line 178
    iget-object v4, v4, Lׅ/fy1;->А:Landroid/graphics/Rect;

    .line 179
    .line 180
    iput v6, v4, Landroid/graphics/Rect;->top:I

    .line 181
    .line 182
    iput v8, v4, Landroid/graphics/Rect;->bottom:I

    .line 183
    .line 184
    const/4 v10, 0x2

    .line 185
    if-ne v2, v10, :cond_9

    .line 186
    .line 187
    if-eqz v20, :cond_8

    .line 188
    .line 189
    div-int/lit8 v2, v23, 0x2

    .line 190
    .line 191
    sub-int v2, v16, v2

    .line 192
    .line 193
    iput v2, v4, Landroid/graphics/Rect;->left:I

    .line 194
    .line 195
    add-int v2, v2, v23

    .line 196
    .line 197
    iput v2, v4, Landroid/graphics/Rect;->right:I

    .line 198
    .line 199
    goto :goto_6

    .line 200
    :cond_8
    mul-int v2, v12, v9

    .line 201
    .line 202
    iput v2, v4, Landroid/graphics/Rect;->left:I

    .line 203
    .line 204
    add-int v2, v2, v23

    .line 205
    .line 206
    iput v2, v4, Landroid/graphics/Rect;->right:I

    .line 207
    .line 208
    :goto_6
    move/from16 v24, v6

    .line 209
    .line 210
    goto :goto_9

    .line 211
    :cond_9
    const/4 v10, 0x4

    .line 212
    move/from16 v24, v6

    .line 213
    .line 214
    const/4 v6, 0x2

    .line 215
    if-lez v17, :cond_b

    .line 216
    .line 217
    if-lt v2, v6, :cond_a

    .line 218
    .line 219
    if-le v2, v10, :cond_b

    .line 220
    .line 221
    :cond_a
    mul-int v2, v12, v19

    .line 222
    .line 223
    iput v2, v4, Landroid/graphics/Rect;->left:I

    .line 224
    .line 225
    add-int v2, v2, v23

    .line 226
    .line 227
    iput v2, v4, Landroid/graphics/Rect;->right:I

    .line 228
    .line 229
    add-int/lit8 v19, v19, 0x1

    .line 230
    .line 231
    add-int/lit8 v17, v17, -0x1

    .line 232
    .line 233
    goto :goto_9

    .line 234
    :cond_b
    if-lez v18, :cond_f

    .line 235
    .line 236
    const/4 v6, 0x3

    .line 237
    if-gt v6, v2, :cond_c

    .line 238
    .line 239
    if-gt v2, v10, :cond_c

    .line 240
    .line 241
    goto :goto_7

    .line 242
    :cond_c
    if-le v2, v10, :cond_f

    .line 243
    .line 244
    :goto_7
    if-eqz v20, :cond_d

    .line 245
    .line 246
    mul-int v2, v12, v21

    .line 247
    .line 248
    sub-int v6, v5, v23

    .line 249
    .line 250
    sub-int/2addr v6, v2

    .line 251
    iput v6, v4, Landroid/graphics/Rect;->left:I

    .line 252
    .line 253
    sub-int v2, v5, v2

    .line 254
    .line 255
    iput v2, v4, Landroid/graphics/Rect;->right:I

    .line 256
    .line 257
    goto :goto_8

    .line 258
    :cond_d
    add-int v2, v9, v18

    .line 259
    .line 260
    mul-int v2, v2, v12

    .line 261
    .line 262
    iput v2, v4, Landroid/graphics/Rect;->left:I

    .line 263
    .line 264
    add-int v2, v2, v23

    .line 265
    .line 266
    iput v2, v4, Landroid/graphics/Rect;->right:I

    .line 267
    .line 268
    add-int/2addr v2, v11

    .line 269
    if-le v2, v0, :cond_e

    .line 270
    .line 271
    move v0, v2

    .line 272
    :cond_e
    :goto_8
    add-int/lit8 v21, v21, 0x1

    .line 273
    .line 274
    add-int/lit8 v18, v18, -0x1

    .line 275
    .line 276
    goto :goto_9

    .line 277
    :cond_f
    iput v0, v4, Landroid/graphics/Rect;->left:I

    .line 278
    .line 279
    add-int v2, v0, v23

    .line 280
    .line 281
    iput v2, v4, Landroid/graphics/Rect;->right:I

    .line 282
    .line 283
    add-int/2addr v0, v12

    .line 284
    :goto_9
    if-le v0, v3, :cond_10

    .line 285
    .line 286
    move v3, v0

    .line 287
    :cond_10
    add-int/lit8 v15, v15, 0x1

    .line 288
    .line 289
    move/from16 v2, v20

    .line 290
    .line 291
    move/from16 v4, v23

    .line 292
    .line 293
    move/from16 v6, v24

    .line 294
    .line 295
    const/4 v10, 0x2

    .line 296
    move/from16 v20, v0

    .line 297
    .line 298
    move/from16 v0, v16

    .line 299
    .line 300
    move/from16 v16, v22

    .line 301
    .line 302
    goto/16 :goto_2

    .line 303
    .line 304
    :cond_11
    sub-int/2addr v3, v11

    .line 305
    if-ge v3, v5, :cond_12

    .line 306
    .line 307
    goto :goto_a

    .line 308
    :cond_12
    move v5, v3

    .line 309
    :goto_a
    iput v5, v1, Lcom/maxmpz/widget/player/SubAAButtonsLayout;->d0:I

    .line 310
    .line 311
    iget-object v0, v1, Lcom/maxmpz/widget/player/SubAAButtonsLayout;->c0:Ljava/util/ArrayList;

    .line 312
    .line 313
    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 314
    .line 315
    .line 316
    move-result-object v0

    .line 317
    const/4 v2, 0x0

    .line 318
    const/4 v3, 0x0

    .line 319
    :goto_b
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 320
    .line 321
    .line 322
    move-result v4

    .line 323
    if-eqz v4, :cond_14

    .line 324
    .line 325
    add-int/lit8 v4, v3, 0x1

    .line 326
    .line 327
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 328
    .line 329
    .line 330
    move-result-object v5

    .line 331
    check-cast v5, Lׅ/tx;

    .line 332
    .line 333
    instance-of v6, v5, Landroid/view/View;

    .line 334
    .line 335
    if-eqz v6, :cond_13

    .line 336
    .line 337
    invoke-virtual {v10}, Ljava/util/ArrayList;->size()I

    .line 338
    .line 339
    .line 340
    move-result v6

    .line 341
    if-ge v3, v6, :cond_13

    .line 342
    .line 343
    invoke-virtual {v10, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 344
    .line 345
    .line 346
    move-result-object v3

    .line 347
    check-cast v3, Lׅ/fy1;

    .line 348
    .line 349
    if-eqz v3, :cond_13

    .line 350
    .line 351
    check-cast v5, Landroid/view/View;

    .line 352
    .line 353
    invoke-virtual {v5}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 354
    .line 355
    .line 356
    move-result-object v5

    .line 357
    const-string v6, "null cannot be cast to non-null type com.maxmpz.widget.base.FastLayoutParams"

    .line 358
    .line 359
    invoke-static {v5, v6}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 360
    .line 361
    .line 362
    check-cast v5, Lׅ/f30;

    .line 363
    .line 364
    iget-object v3, v3, Lׅ/fy1;->А:Landroid/graphics/Rect;

    .line 365
    .line 366
    iget v6, v3, Landroid/graphics/Rect;->left:I

    .line 367
    .line 368
    iget v7, v3, Landroid/graphics/Rect;->top:I

    .line 369
    .line 370
    iget v8, v3, Landroid/graphics/Rect;->right:I

    .line 371
    .line 372
    iget v3, v3, Landroid/graphics/Rect;->bottom:I

    .line 373
    .line 374
    iput v6, v5, Lׅ/f30;->j:I

    .line 375
    .line 376
    iput v7, v5, Lׅ/f30;->k:I

    .line 377
    .line 378
    iput v8, v5, Lׅ/f30;->l:I

    .line 379
    .line 380
    iput v3, v5, Lׅ/f30;->m:I

    .line 381
    .line 382
    iput v8, v5, Lׅ/f30;->n:I

    .line 383
    .line 384
    iput v3, v5, Lׅ/f30;->q:I

    .line 385
    .line 386
    if-le v8, v2, :cond_13

    .line 387
    .line 388
    move v3, v4

    .line 389
    move v2, v8

    .line 390
    goto :goto_b

    .line 391
    :cond_13
    move v3, v4

    .line 392
    goto :goto_b

    .line 393
    :cond_14
    iput v2, v1, Lcom/maxmpz/widget/player/SubAAButtonsLayout;->e0:I

    .line 394
    .line 395
    const/4 v0, 0x0

    .line 396
    invoke-virtual {v1, v0}, Lcom/maxmpz/widget/player/SubAAButtonsLayout;->u1(Z)V

    .line 397
    .line 398
    .line 399
    invoke-super/range {p0 .. p5}, Lcom/maxmpz/widget/base/SceneFastLayout;->onLayout(ZIIII)V

    .line 400
    .line 401
    .line 402
    iget-boolean v0, v1, Lcom/maxmpz/widget/player/SubAAButtonsLayout;->f0:Z

    .line 403
    .line 404
    if-nez v0, :cond_16

    .line 405
    .line 406
    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 407
    .line 408
    .line 409
    move-result-object v0

    .line 410
    invoke-static {v0}, Lׅ/h0;->p(Landroid/content/Context;)Z

    .line 411
    .line 412
    .line 413
    move-result v0

    .line 414
    if-eqz v0, :cond_15

    .line 415
    .line 416
    sget-object v0, Lׅ/q20;->L0:Lׅ/yf0;

    .line 417
    .line 418
    iget v0, v0, Lׅ/zf0;->А:I

    .line 419
    .line 420
    goto :goto_c

    .line 421
    :cond_15
    sget-object v0, Lׅ/q20;->M0:Lׅ/yf0;

    .line 422
    .line 423
    iget v0, v0, Lׅ/zf0;->А:I

    .line 424
    .line 425
    :goto_c
    invoke-virtual {v1, v0}, Landroid/view/View;->setScrollX(I)V

    .line 426
    .line 427
    .line 428
    const/4 v0, 0x1

    .line 429
    iput-boolean v0, v1, Lcom/maxmpz/widget/player/SubAAButtonsLayout;->f0:Z

    .line 430
    .line 431
    :cond_16
    iget-object v0, v1, Lcom/maxmpz/widget/player/SubAAButtonsLayout;->N:Lׅ/r72;

    .line 432
    .line 433
    if-eqz v0, :cond_17

    .line 434
    .line 435
    invoke-virtual {v1}, Landroid/view/View;->getLeft()I

    .line 436
    .line 437
    .line 438
    move-result v2

    .line 439
    invoke-virtual {v1}, Landroid/view/View;->getTop()I

    .line 440
    .line 441
    .line 442
    move-result v3

    .line 443
    invoke-virtual {v1}, Landroid/view/View;->getRight()I

    .line 444
    .line 445
    .line 446
    move-result v4

    .line 447
    invoke-virtual {v1}, Landroid/view/View;->getBottom()I

    .line 448
    .line 449
    .line 450
    move-result v5

    .line 451
    const/4 v8, -0x1

    .line 452
    const/4 v9, -0x1

    .line 453
    const/4 v6, -0x1

    .line 454
    const/4 v7, -0x1

    .line 455
    invoke-virtual/range {v0 .. v9}, Lׅ/gn1;->onLayoutChange(Landroid/view/View;IIIIIIII)V

    .line 456
    .line 457
    .line 458
    :cond_17
    return-void
.end method

.method public final onMeasure(II)V
    .locals 9

    .line 1
    iget-boolean v0, p0, Lcom/maxmpz/widget/player/SubAAButtonsLayout;->V:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget v1, p0, Lcom/maxmpz/widget/player/SubAAButtonsLayout;->F:I

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    iget v1, p0, Lcom/maxmpz/widget/player/SubAAButtonsLayout;->E:I

    .line 9
    .line 10
    :goto_0
    if-eqz v0, :cond_1

    .line 11
    .line 12
    iget v0, p0, Lcom/maxmpz/widget/player/SubAAButtonsLayout;->R:I

    .line 13
    .line 14
    goto :goto_1

    .line 15
    :cond_1
    iget v0, p0, Lcom/maxmpz/widget/player/SubAAButtonsLayout;->Q:I

    .line 16
    .line 17
    :goto_1
    iget v2, p0, Lcom/maxmpz/widget/player/SubAAButtonsLayout;->S:I

    .line 18
    .line 19
    if-le v2, v1, :cond_2

    .line 20
    .line 21
    move v2, v1

    .line 22
    :cond_2
    iget-boolean v3, p0, Lcom/maxmpz/widget/player/SubAAButtonsLayout;->U:Z

    .line 23
    .line 24
    if-eqz v3, :cond_6

    .line 25
    .line 26
    invoke-static {p1}, Landroid/view/View$MeasureSpec;->getSize(I)I

    .line 27
    .line 28
    .line 29
    move-result v3

    .line 30
    const/4 v4, 0x1

    .line 31
    iget v5, p0, Lcom/maxmpz/widget/player/SubAAButtonsLayout;->z:I

    .line 32
    .line 33
    if-le v0, v4, :cond_3

    .line 34
    .line 35
    add-int/lit8 v6, v0, -0x1

    .line 36
    .line 37
    mul-int v6, v6, v5

    .line 38
    .line 39
    sub-int v6, v3, v6

    .line 40
    .line 41
    div-int/2addr v6, v0

    .line 42
    invoke-static {v6, v2, v1}, Lkotlin/text/CharsKt;->А(III)I

    .line 43
    .line 44
    .line 45
    move-result v1

    .line 46
    :cond_3
    iget-boolean v0, p0, Lcom/maxmpz/widget/player/SubAAButtonsLayout;->a0:Z

    .line 47
    .line 48
    if-eqz v0, :cond_6

    .line 49
    .line 50
    int-to-float v0, v3

    .line 51
    const/high16 v3, 0x40000000    # 2.0f

    .line 52
    .line 53
    div-float/2addr v0, v3

    .line 54
    int-to-float v6, v1

    .line 55
    div-float v3, v6, v3

    .line 56
    .line 57
    sub-float v3, v0, v3

    .line 58
    .line 59
    add-int/2addr v1, v5

    .line 60
    int-to-float v1, v1

    .line 61
    div-float/2addr v3, v1

    .line 62
    float-to-double v7, v3

    .line 63
    invoke-static {v7, v8}, Ljava/lang/Math;->floor(D)D

    .line 64
    .line 65
    .line 66
    move-result-wide v7

    .line 67
    double-to-float v1, v7

    .line 68
    int-to-float v3, v4

    .line 69
    add-float/2addr v3, v1

    .line 70
    int-to-float v4, v5

    .line 71
    mul-float v4, v4, v3

    .line 72
    .line 73
    sub-float v4, v0, v4

    .line 74
    .line 75
    const/high16 v7, 0x3f000000    # 0.5f

    .line 76
    .line 77
    add-float/2addr v3, v7

    .line 78
    div-float/2addr v4, v3

    .line 79
    const v3, 0x3f4ccccd    # 0.8f

    .line 80
    .line 81
    .line 82
    mul-float v6, v6, v3

    .line 83
    .line 84
    invoke-static {v6}, Lkotlin/math/MathKt;->А(F)I

    .line 85
    .line 86
    .line 87
    move-result v3

    .line 88
    if-ge v3, v2, :cond_4

    .line 89
    .line 90
    goto :goto_2

    .line 91
    :cond_4
    move v2, v3

    .line 92
    :goto_2
    int-to-float v2, v2

    .line 93
    cmpl-float v2, v4, v2

    .line 94
    .line 95
    if-ltz v2, :cond_5

    .line 96
    .line 97
    float-to-int v0, v4

    .line 98
    :goto_3
    move v1, v0

    .line 99
    goto :goto_4

    .line 100
    :cond_5
    int-to-float v2, v5

    .line 101
    mul-float v2, v2, v1

    .line 102
    .line 103
    sub-float/2addr v0, v2

    .line 104
    add-float/2addr v1, v7

    .line 105
    div-float/2addr v0, v1

    .line 106
    float-to-int v0, v0

    .line 107
    goto :goto_3

    .line 108
    :cond_6
    :goto_4
    iput v1, p0, Lcom/maxmpz/widget/player/SubAAButtonsLayout;->G:I

    .line 109
    .line 110
    invoke-super {p0, p1, p2}, Lcom/maxmpz/widget/base/FastLayout;->onMeasure(II)V

    .line 111
    .line 112
    .line 113
    return-void
.end method

.method public final onTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/player/SubAAButtonsLayout;->N:Lׅ/r72;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-eqz v0, :cond_4

    .line 5
    .line 6
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getAction()I

    .line 7
    .line 8
    .line 9
    move-result v2

    .line 10
    if-nez v2, :cond_0

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    iget-object v0, v0, Lׅ/gn1;->A:Lׅ/m0;

    .line 14
    .line 15
    invoke-virtual {v0, p1}, Lׅ/m0;->х(Landroid/view/MotionEvent;)I

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-nez v0, :cond_1

    .line 20
    .line 21
    :goto_0
    const/4 v0, -0x1

    .line 22
    :cond_1
    if-eqz v0, :cond_3

    .line 23
    .line 24
    if-eq v0, v1, :cond_2

    .line 25
    .line 26
    goto :goto_1

    .line 27
    :cond_2
    return v1

    .line 28
    :cond_3
    const/4 p1, 0x0

    .line 29
    return p1

    .line 30
    :cond_4
    :goto_1
    invoke-super {p0, p1}, Landroid/view/ViewGroup;->onTouchEvent(Landroid/view/MotionEvent;)Z

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getActionMasked()I

    .line 35
    .line 36
    .line 37
    move-result v2

    .line 38
    if-eqz v2, :cond_7

    .line 39
    .line 40
    if-eq v2, v1, :cond_6

    .line 41
    .line 42
    const/4 v1, 0x2

    .line 43
    if-eq v2, v1, :cond_5

    .line 44
    .line 45
    const/4 p1, 0x3

    .line 46
    if-eq v2, p1, :cond_6

    .line 47
    .line 48
    return v0

    .line 49
    :cond_5
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    .line 50
    .line 51
    .line 52
    move-result v1

    .line 53
    iput v1, p0, Lcom/maxmpz/widget/player/SubAAButtonsLayout;->h0:F

    .line 54
    .line 55
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    .line 56
    .line 57
    .line 58
    move-result p1

    .line 59
    iput p1, p0, Lcom/maxmpz/widget/player/SubAAButtonsLayout;->g0:F

    .line 60
    .line 61
    return v0

    .line 62
    :cond_6
    invoke-virtual {p0}, Lcom/maxmpz/widget/player/SubAAButtonsLayout;->F1()V

    .line 63
    .line 64
    .line 65
    return v0

    .line 66
    :cond_7
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    .line 67
    .line 68
    .line 69
    move-result v1

    .line 70
    iput v1, p0, Lcom/maxmpz/widget/player/SubAAButtonsLayout;->j0:F

    .line 71
    .line 72
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    .line 73
    .line 74
    .line 75
    move-result p1

    .line 76
    iput p1, p0, Lcom/maxmpz/widget/player/SubAAButtonsLayout;->i0:F

    .line 77
    .line 78
    iget v1, p0, Lcom/maxmpz/widget/player/SubAAButtonsLayout;->j0:F

    .line 79
    .line 80
    iput v1, p0, Lcom/maxmpz/widget/player/SubAAButtonsLayout;->h0:F

    .line 81
    .line 82
    iput p1, p0, Lcom/maxmpz/widget/player/SubAAButtonsLayout;->g0:F

    .line 83
    .line 84
    return v0
.end method

.method public final performLongClick()Z
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/player/SubAAButtonsLayout;->N:Lׅ/r72;

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    const/4 v2, 0x0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-object v0, v0, Lׅ/gn1;->A:Lׅ/m0;

    .line 8
    .line 9
    const-string v3, "null cannot be cast to non-null type com.maxmpz.widget.base.TouchHandler<*>"

    .line 10
    .line 11
    invoke-static {v0, v3}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    check-cast v0, Lׅ/z12;

    .line 15
    .line 16
    iget v3, v0, Lׅ/m0;->р:I

    .line 17
    .line 18
    if-eq v3, v1, :cond_5

    .line 19
    .line 20
    iget-object v0, v0, Lׅ/m0;->B:Lׅ/r61;

    .line 21
    .line 22
    check-cast v0, Lׅ/fc;

    .line 23
    .line 24
    invoke-virtual {v0, v2}, Lׅ/fc;->a(Z)Z

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    if-eqz v0, :cond_0

    .line 29
    .line 30
    goto :goto_1

    .line 31
    :cond_0
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    invoke-static {v0}, Landroid/view/ViewConfiguration;->get(Landroid/content/Context;)Landroid/view/ViewConfiguration;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    invoke-virtual {v0}, Landroid/view/ViewConfiguration;->getScaledTouchSlop()I

    .line 40
    .line 41
    .line 42
    move-result v0

    .line 43
    iget v3, p0, Lcom/maxmpz/widget/player/SubAAButtonsLayout;->h0:F

    .line 44
    .line 45
    iget v4, p0, Lcom/maxmpz/widget/player/SubAAButtonsLayout;->j0:F

    .line 46
    .line 47
    sub-float/2addr v3, v4

    .line 48
    invoke-static {v3}, Ljava/lang/Math;->abs(F)F

    .line 49
    .line 50
    .line 51
    move-result v3

    .line 52
    int-to-float v0, v0

    .line 53
    cmpl-float v3, v3, v0

    .line 54
    .line 55
    if-gtz v3, :cond_5

    .line 56
    .line 57
    iget v3, p0, Lcom/maxmpz/widget/player/SubAAButtonsLayout;->g0:F

    .line 58
    .line 59
    iget v4, p0, Lcom/maxmpz/widget/player/SubAAButtonsLayout;->i0:F

    .line 60
    .line 61
    sub-float/2addr v3, v4

    .line 62
    invoke-static {v3}, Ljava/lang/Math;->abs(F)F

    .line 63
    .line 64
    .line 65
    move-result v3

    .line 66
    cmpl-float v0, v3, v0

    .line 67
    .line 68
    if-lez v0, :cond_1

    .line 69
    .line 70
    goto :goto_1

    .line 71
    :cond_1
    iget-object v0, p0, Lcom/maxmpz/widget/player/SubAAButtonsLayout;->v:Lׅ/dy1;

    .line 72
    .line 73
    if-nez v0, :cond_4

    .line 74
    .line 75
    sget-object v0, Lׅ/q20;->I0:Lׅ/mt1;

    .line 76
    .line 77
    iget-boolean v0, v0, Lׅ/hh;->А:Z

    .line 78
    .line 79
    if-nez v0, :cond_4

    .line 80
    .line 81
    sget-object v0, Lׅ/mi0;->В:Ljava/nio/ByteBuffer;

    .line 82
    .line 83
    invoke-static {v0, v1}, Lׅ/ik1;->В(Ljava/nio/ByteBuffer;I)I

    .line 84
    .line 85
    .line 86
    move-result v1

    .line 87
    const/4 v2, 0x1

    .line 88
    if-lt v1, v2, :cond_2

    .line 89
    .line 90
    goto :goto_0

    .line 91
    :cond_2
    const/4 v1, 0x4

    .line 92
    invoke-virtual {v0, v1}, Ljava/nio/ByteBuffer;->getInt(I)I

    .line 93
    .line 94
    .line 95
    move-result v0

    .line 96
    if-ne v0, v1, :cond_4

    .line 97
    .line 98
    :goto_0
    invoke-virtual {p0}, Lcom/maxmpz/widget/player/SubAAButtonsLayout;->G1()Z

    .line 99
    .line 100
    .line 101
    move-result v0

    .line 102
    if-eqz v0, :cond_3

    .line 103
    .line 104
    const/4 v0, 0x3

    .line 105
    invoke-static {p0, v0}, Lׅ/h0;->О(Landroid/view/View;I)V

    .line 106
    .line 107
    .line 108
    :cond_3
    return v2

    .line 109
    :cond_4
    invoke-super {p0}, Landroid/view/ViewGroup;->performLongClick()Z

    .line 110
    .line 111
    .line 112
    move-result v0

    .line 113
    return v0

    .line 114
    :cond_5
    :goto_1
    return v2
.end method

.method public final s0()Z
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-virtual {p0, v0}, Lcom/maxmpz/widget/player/SubAAButtonsLayout;->H1(Z)V

    .line 3
    .line 4
    .line 5
    return v0
.end method

.method public final u1(Z)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/player/SubAAButtonsLayout;->v:Lׅ/dy1;

    .line 2
    .line 3
    if-nez v0, :cond_3

    .line 4
    .line 5
    iget v0, p0, Lcom/maxmpz/widget/player/SubAAButtonsLayout;->e0:I

    .line 6
    .line 7
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-ge v0, v1, :cond_0

    .line 12
    .line 13
    move v0, v1

    .line 14
    :cond_0
    invoke-virtual {p0, v0, p1}, Lcom/maxmpz/widget/player/SubAAButtonsLayout;->C1(IZ)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 18
    .line 19
    .line 20
    move-result p1

    .line 21
    if-gt v0, p1, :cond_2

    .line 22
    .line 23
    iget-object p1, p0, Lcom/maxmpz/widget/player/SubAAButtonsLayout;->N:Lׅ/r72;

    .line 24
    .line 25
    if-eqz p1, :cond_4

    .line 26
    .line 27
    const/4 p1, 0x2

    .line 28
    invoke-virtual {p0, p1}, Landroid/view/View;->setOverScrollMode(I)V

    .line 29
    .line 30
    .line 31
    const/4 p1, 0x0

    .line 32
    invoke-virtual {p0, p1}, Landroid/view/View;->setHorizontalScrollBarEnabled(Z)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {p0, p1, p1}, Landroid/view/View;->scrollTo(II)V

    .line 36
    .line 37
    .line 38
    invoke-virtual {p0, p1}, Landroid/view/View;->setClipToOutline(Z)V

    .line 39
    .line 40
    .line 41
    iget-object p1, p0, Lcom/maxmpz/widget/player/SubAAButtonsLayout;->N:Lׅ/r72;

    .line 42
    .line 43
    if-eqz p1, :cond_1

    .line 44
    .line 45
    invoke-virtual {p1}, Lׅ/gn1;->C()V

    .line 46
    .line 47
    .line 48
    :cond_1
    const/4 p1, 0x0

    .line 49
    iput-object p1, p0, Lcom/maxmpz/widget/player/SubAAButtonsLayout;->N:Lׅ/r72;

    .line 50
    .line 51
    iput-object p1, p0, Lcom/maxmpz/widget/base/FastLayout;->O:Lׅ/gn1;

    .line 52
    .line 53
    goto :goto_0

    .line 54
    :cond_2
    invoke-virtual {p0}, Lcom/maxmpz/widget/player/SubAAButtonsLayout;->w1()V

    .line 55
    .line 56
    .line 57
    goto :goto_0

    .line 58
    :cond_3
    invoke-virtual {p0}, Lcom/maxmpz/widget/player/SubAAButtonsLayout;->w1()V

    .line 59
    .line 60
    .line 61
    iget v0, p0, Lcom/maxmpz/widget/player/SubAAButtonsLayout;->d0:I

    .line 62
    .line 63
    invoke-virtual {p0, v0, p1}, Lcom/maxmpz/widget/player/SubAAButtonsLayout;->C1(IZ)V

    .line 64
    .line 65
    .line 66
    iget v0, p0, Lcom/maxmpz/widget/player/SubAAButtonsLayout;->d0:I

    .line 67
    .line 68
    :cond_4
    :goto_0
    iput v0, p0, Lcom/maxmpz/widget/base/FastLayout;->B:I

    .line 69
    .line 70
    return-void
.end method

.method public final v1([II)V
    .locals 6

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    sget-object v2, Lׅ/m91;->E0:[I

    .line 7
    .line 8
    const/4 v3, 0x0

    .line 9
    invoke-virtual {v0, v1, v2, p2, v3}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    .line 10
    .line 11
    .line 12
    move-result-object p2

    .line 13
    const/4 v0, 0x2

    .line 14
    invoke-virtual {p2, v0, v3}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    const/4 v1, 0x3

    .line 19
    invoke-virtual {p2, v1, v3}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 20
    .line 21
    .line 22
    move-result v1

    .line 23
    invoke-virtual {p2, v3, v3}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 24
    .line 25
    .line 26
    move-result v2

    .line 27
    if-gez v2, :cond_0

    .line 28
    .line 29
    const/4 v2, 0x0

    .line 30
    :cond_0
    const/4 v4, 0x1

    .line 31
    invoke-virtual {p2, v4, v3}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 32
    .line 33
    .line 34
    move-result v5

    .line 35
    if-gez v5, :cond_1

    .line 36
    .line 37
    const/4 v5, 0x0

    .line 38
    :cond_1
    add-int/2addr v0, v2

    .line 39
    add-int/2addr v1, v5

    .line 40
    aget v2, p1, v3

    .line 41
    .line 42
    if-le v0, v2, :cond_2

    .line 43
    .line 44
    aput v0, p1, v3

    .line 45
    .line 46
    :cond_2
    aget v0, p1, v4

    .line 47
    .line 48
    if-le v1, v0, :cond_3

    .line 49
    .line 50
    aput v1, p1, v4

    .line 51
    .line 52
    :cond_3
    invoke-virtual {p2}, Landroid/content/res/TypedArray;->recycle()V

    .line 53
    .line 54
    .line 55
    return-void
.end method

.method public final w1()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/player/SubAAButtonsLayout;->N:Lׅ/r72;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    invoke-virtual {p0, v0}, Landroid/view/View;->setOverScrollMode(I)V

    .line 7
    .line 8
    .line 9
    const/4 v0, 0x1

    .line 10
    invoke-virtual {p0, v0}, Landroid/view/View;->setHorizontalScrollBarEnabled(Z)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    const v2, 0x7f0107db

    .line 18
    .line 19
    .line 20
    invoke-static {v1, v2}, Lcom/maxmpz/utils/AUtils;->v(Landroid/content/Context;I)I

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    new-instance v2, Lׅ/r72;

    .line 25
    .line 26
    invoke-direct {v2, v1, p0, v0}, Lׅ/r72;-><init>(ILandroid/view/View;Z)V

    .line 27
    .line 28
    .line 29
    iput-object v2, p0, Lcom/maxmpz/widget/player/SubAAButtonsLayout;->N:Lׅ/r72;

    .line 30
    .line 31
    iput-object v2, p0, Lcom/maxmpz/widget/base/FastLayout;->i:Ljava/lang/Object;

    .line 32
    .line 33
    iput-object v2, p0, Lcom/maxmpz/widget/base/FastLayout;->O:Lׅ/gn1;

    .line 34
    .line 35
    invoke-virtual {p0, v0}, Landroid/view/View;->setClipToOutline(Z)V

    .line 36
    .line 37
    .line 38
    :cond_0
    return-void
.end method

.method public final x1()Ljava/util/ArrayList;
    .locals 5

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    iget-object v1, p0, Lcom/maxmpz/widget/player/SubAAButtonsLayout;->c0:Ljava/util/ArrayList;

    .line 4
    .line 5
    invoke-static {v1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    new-instance v0, Ljava/util/ArrayList;

    .line 9
    .line 10
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 11
    .line 12
    .line 13
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 14
    .line 15
    .line 16
    move-result v2

    .line 17
    const/4 v3, 0x0

    .line 18
    :cond_0
    :goto_0
    if-ge v3, v2, :cond_1

    .line 19
    .line 20
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v4

    .line 24
    add-int/lit8 v3, v3, 0x1

    .line 25
    .line 26
    if-eqz v4, :cond_0

    .line 27
    .line 28
    invoke-virtual {v0, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_1
    return-object v0
.end method

.method public final z1(FFFF)V
    .locals 11

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/player/SubAAButtonsLayout;->v:Lׅ/dy1;

    .line 2
    .line 3
    if-eqz v0, :cond_a

    .line 4
    .line 5
    iget-object v1, v0, Lׅ/dy1;->А:Landroid/graphics/PointF;

    .line 6
    .line 7
    iput p1, v0, Lׅ/dy1;->y:F

    .line 8
    .line 9
    iput p2, v0, Lׅ/dy1;->у:F

    .line 10
    .line 11
    iput p3, v0, Lׅ/dy1;->К:F

    .line 12
    .line 13
    iput p4, v0, Lׅ/dy1;->K:F

    .line 14
    .line 15
    iget v2, v1, Landroid/graphics/PointF;->x:F

    .line 16
    .line 17
    sub-float v2, p1, v2

    .line 18
    .line 19
    invoke-static {v2}, Lkotlin/math/MathKt;->А(F)I

    .line 20
    .line 21
    .line 22
    move-result v2

    .line 23
    iget v1, v1, Landroid/graphics/PointF;->y:F

    .line 24
    .line 25
    sub-float v1, p2, v1

    .line 26
    .line 27
    invoke-static {v1}, Lkotlin/math/MathKt;->А(F)I

    .line 28
    .line 29
    .line 30
    move-result v1

    .line 31
    sub-float/2addr p3, p1

    .line 32
    invoke-static {p3}, Lkotlin/math/MathKt;->А(F)I

    .line 33
    .line 34
    .line 35
    move-result p1

    .line 36
    add-int/2addr p1, v2

    .line 37
    sub-float/2addr p4, p2

    .line 38
    invoke-static {p4}, Lkotlin/math/MathKt;->А(F)I

    .line 39
    .line 40
    .line 41
    move-result p2

    .line 42
    add-int/2addr p2, v1

    .line 43
    iget-object p3, v0, Lׅ/dy1;->B:Lׅ/fy1;

    .line 44
    .line 45
    invoke-virtual {p0}, Landroid/view/View;->getScrollX()I

    .line 46
    .line 47
    .line 48
    move-result p4

    .line 49
    invoke-virtual {p0}, Landroid/view/View;->getScrollY()I

    .line 50
    .line 51
    .line 52
    move-result v3

    .line 53
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 54
    .line 55
    .line 56
    move-result-object v4

    .line 57
    invoke-virtual {v4}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 58
    .line 59
    .line 60
    move-result-object v4

    .line 61
    iget v4, v4, Landroid/util/DisplayMetrics;->density:F

    .line 62
    .line 63
    const/high16 v5, 0x3f800000    # 1.0f

    .line 64
    .line 65
    mul-float v4, v4, v5

    .line 66
    .line 67
    invoke-static {v4}, Lkotlin/math/MathKt;->А(F)I

    .line 68
    .line 69
    .line 70
    move-result v4

    .line 71
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 72
    .line 73
    .line 74
    move-result v5

    .line 75
    sub-int/2addr v5, v4

    .line 76
    const/4 v6, 0x1

    .line 77
    const/4 v7, 0x0

    .line 78
    if-lt p1, v5, :cond_0

    .line 79
    .line 80
    invoke-virtual {p0, v6, v0}, Lcom/maxmpz/widget/player/SubAAButtonsLayout;->D1(ZLׅ/dy1;)V

    .line 81
    .line 82
    .line 83
    goto :goto_0

    .line 84
    :cond_0
    if-gt v2, v4, :cond_1

    .line 85
    .line 86
    invoke-virtual {p0, v7, v0}, Lcom/maxmpz/widget/player/SubAAButtonsLayout;->D1(ZLׅ/dy1;)V

    .line 87
    .line 88
    .line 89
    goto :goto_0

    .line 90
    :cond_1
    invoke-virtual {p0}, Lcom/maxmpz/widget/player/SubAAButtonsLayout;->E1()V

    .line 91
    .line 92
    .line 93
    :goto_0
    const/4 v4, 0x0

    .line 94
    if-ltz v2, :cond_2

    .line 95
    .line 96
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 97
    .line 98
    .line 99
    move-result v5

    .line 100
    if-ge v2, v5, :cond_2

    .line 101
    .line 102
    goto :goto_1

    .line 103
    :cond_2
    if-ltz p1, :cond_9

    .line 104
    .line 105
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 106
    .line 107
    .line 108
    move-result v5

    .line 109
    if-ge p1, v5, :cond_9

    .line 110
    .line 111
    :goto_1
    if-ltz v1, :cond_3

    .line 112
    .line 113
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 114
    .line 115
    .line 116
    move-result v5

    .line 117
    if-ge v1, v5, :cond_3

    .line 118
    .line 119
    goto :goto_2

    .line 120
    :cond_3
    if-ltz p2, :cond_9

    .line 121
    .line 122
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 123
    .line 124
    .line 125
    move-result v5

    .line 126
    if-ge p2, v5, :cond_9

    .line 127
    .line 128
    :goto_2
    add-int/2addr v2, p4

    .line 129
    add-int/2addr v1, v3

    .line 130
    add-int/2addr p1, p4

    .line 131
    add-int/2addr p2, v3

    .line 132
    sub-int/2addr p1, v2

    .line 133
    div-int/lit8 p1, p1, 0x2

    .line 134
    .line 135
    add-int/2addr p1, v2

    .line 136
    iget-object p4, p0, Lcom/maxmpz/widget/player/SubAAButtonsLayout;->w:Ljava/util/ArrayList;

    .line 137
    .line 138
    invoke-virtual {p4}, Ljava/util/ArrayList;->size()I

    .line 139
    .line 140
    .line 141
    move-result v2

    .line 142
    const/4 v3, 0x0

    .line 143
    :cond_4
    if-ge v3, v2, :cond_7

    .line 144
    .line 145
    invoke-virtual {p4, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 146
    .line 147
    .line 148
    move-result-object v5

    .line 149
    add-int/lit8 v3, v3, 0x1

    .line 150
    .line 151
    check-cast v5, Lׅ/fy1;

    .line 152
    .line 153
    if-eqz v5, :cond_4

    .line 154
    .line 155
    iget-object v8, v5, Lׅ/fy1;->А:Landroid/graphics/Rect;

    .line 156
    .line 157
    iget v9, v8, Landroid/graphics/Rect;->top:I

    .line 158
    .line 159
    if-lt v1, v9, :cond_5

    .line 160
    .line 161
    iget v10, v8, Landroid/graphics/Rect;->bottom:I

    .line 162
    .line 163
    if-lt v1, v10, :cond_6

    .line 164
    .line 165
    :cond_5
    if-lt p2, v9, :cond_4

    .line 166
    .line 167
    iget v9, v8, Landroid/graphics/Rect;->bottom:I

    .line 168
    .line 169
    if-ge p2, v9, :cond_4

    .line 170
    .line 171
    :cond_6
    iget v9, v8, Landroid/graphics/Rect;->left:I

    .line 172
    .line 173
    if-le p1, v9, :cond_4

    .line 174
    .line 175
    iget v8, v8, Landroid/graphics/Rect;->right:I

    .line 176
    .line 177
    if-ge p1, v8, :cond_4

    .line 178
    .line 179
    iput-boolean v6, v5, Lׅ/fy1;->B:Z

    .line 180
    .line 181
    move-object v4, v5

    .line 182
    :cond_7
    invoke-static {p3, v4}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 183
    .line 184
    .line 185
    move-result p1

    .line 186
    if-nez p1, :cond_a

    .line 187
    .line 188
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 189
    .line 190
    .line 191
    if-eqz p3, :cond_8

    .line 192
    .line 193
    iput-boolean v7, p3, Lׅ/fy1;->B:Z

    .line 194
    .line 195
    :cond_8
    iput-object v4, v0, Lׅ/dy1;->B:Lׅ/fy1;

    .line 196
    .line 197
    if-eqz v4, :cond_a

    .line 198
    .line 199
    const/4 p1, 0x3

    .line 200
    invoke-static {p0, p1}, Lׅ/h0;->О(Landroid/view/View;I)V

    .line 201
    .line 202
    .line 203
    return-void

    .line 204
    :cond_9
    if-eqz p3, :cond_a

    .line 205
    .line 206
    iput-boolean v7, p3, Lׅ/fy1;->B:Z

    .line 207
    .line 208
    iput-object v4, v0, Lׅ/dy1;->B:Lׅ/fy1;

    .line 209
    .line 210
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 211
    .line 212
    .line 213
    :cond_a
    return-void
.end method
