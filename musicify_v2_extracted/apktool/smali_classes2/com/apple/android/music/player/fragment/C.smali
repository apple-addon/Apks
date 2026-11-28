.class public final Lcom/apple/android/music/player/fragment/C;
.super Landroidx/recyclerview/widget/RecyclerView$s;
.source "MusicApp"


# instance fields
.field public final a:I

.field public final b:I

.field public c:I

.field public final synthetic d:Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/player/fragment/C;->d:Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;

    .line 2
    .line 3
    invoke-direct {p0}, Landroidx/recyclerview/widget/RecyclerView$s;-><init>()V

    .line 4
    .line 5
    .line 6
    const p1, 0x7f0a0918

    .line 7
    .line 8
    .line 9
    iput p1, p0, Lcom/apple/android/music/player/fragment/C;->a:I

    .line 10
    .line 11
    const p1, 0x7f0a091a

    .line 12
    .line 13
    .line 14
    iput p1, p0, Lcom/apple/android/music/player/fragment/C;->b:I

    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public final c(Landroidx/recyclerview/widget/RecyclerView;II)V
    .locals 12

    .line 1
    const/4 p2, -0x1

    .line 2
    const/4 p3, 0x1

    .line 3
    const-string v0, "recyclerView"

    .line 4
    .line 5
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/C;->d:Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;

    .line 9
    .line 10
    iget-boolean v1, v0, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;->x0:Z

    .line 11
    .line 12
    const/4 v2, 0x0

    .line 13
    if-eqz v1, :cond_0

    .line 14
    .line 15
    iput-boolean v2, v0, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;->x0:Z

    .line 16
    .line 17
    return-void

    .line 18
    :cond_0
    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView;->getLayoutManager()Landroidx/recyclerview/widget/RecyclerView$n;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    if-eqz v1, :cond_21

    .line 23
    .line 24
    invoke-virtual {v1, v2}, Landroidx/recyclerview/widget/RecyclerView$n;->I(I)Landroid/view/View;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    if-nez v1, :cond_1

    .line 29
    .line 30
    goto/16 :goto_d

    .line 31
    .line 32
    :cond_1
    invoke-static {v1}, Landroidx/recyclerview/widget/RecyclerView;->M(Landroid/view/View;)I

    .line 33
    .line 34
    .line 35
    move-result v1

    .line 36
    if-ne v1, p2, :cond_2

    .line 37
    .line 38
    goto/16 :goto_d

    .line 39
    .line 40
    :cond_2
    iget-object v3, v0, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;->t0:Lea/a;

    .line 41
    .line 42
    const/4 v4, 0x0

    .line 43
    const-string v5, "adapter"

    .line 44
    .line 45
    if-eqz v3, :cond_20

    .line 46
    .line 47
    sub-int/2addr v1, p3

    .line 48
    :cond_3
    if-gez v1, :cond_4

    .line 49
    .line 50
    move v6, p3

    .line 51
    goto :goto_0

    .line 52
    :cond_4
    invoke-virtual {v3, v1}, Landroidx/recyclerview/widget/v;->w(I)Ljava/lang/Object;

    .line 53
    .line 54
    .line 55
    move-result-object v6

    .line 56
    instance-of v6, v6, Lfa/c;

    .line 57
    .line 58
    :goto_0
    if-eqz v6, :cond_5

    .line 59
    .line 60
    goto :goto_1

    .line 61
    :cond_5
    add-int/2addr v1, p2

    .line 62
    if-gez v1, :cond_3

    .line 63
    .line 64
    move v1, v2

    .line 65
    :goto_1
    iget-object p2, v0, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;->r0:Lq8/oa;

    .line 66
    .line 67
    const-string v3, "queueSheetBinding"

    .line 68
    .line 69
    if-eqz p2, :cond_1f

    .line 70
    .line 71
    iget-object p2, p2, Lq8/oa;->f0:Landroid/widget/FrameLayout;

    .line 72
    .line 73
    invoke-virtual {p2, v2}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 74
    .line 75
    .line 76
    move-result-object p2

    .line 77
    iget v6, p0, Lcom/apple/android/music/player/fragment/C;->a:I

    .line 78
    .line 79
    if-eqz p2, :cond_a

    .line 80
    .line 81
    iget-object v7, v0, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;->t0:Lea/a;

    .line 82
    .line 83
    if-eqz v7, :cond_9

    .line 84
    .line 85
    invoke-virtual {v7, v1}, Lea/a;->y(I)Ljava/lang/Integer;

    .line 86
    .line 87
    .line 88
    move-result-object v7

    .line 89
    invoke-virtual {p2, v6}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 90
    .line 91
    .line 92
    move-result-object v8

    .line 93
    invoke-virtual {v7, v8}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 94
    .line 95
    .line 96
    move-result v7

    .line 97
    if-eqz v7, :cond_6

    .line 98
    .line 99
    goto :goto_2

    .line 100
    :cond_6
    new-array p2, v2, [I

    .line 101
    .line 102
    invoke-virtual {p0, v1, p1, p2}, Lcom/apple/android/music/player/fragment/C;->e(ILandroidx/recyclerview/widget/RecyclerView;[I)Landroid/view/View;

    .line 103
    .line 104
    .line 105
    move-result-object p2

    .line 106
    iget-object v7, v0, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;->r0:Lq8/oa;

    .line 107
    .line 108
    if-eqz v7, :cond_8

    .line 109
    .line 110
    iget-object v7, v7, Lq8/oa;->f0:Landroid/widget/FrameLayout;

    .line 111
    .line 112
    invoke-virtual {v7}, Landroid/view/ViewGroup;->removeAllViews()V

    .line 113
    .line 114
    .line 115
    iget-object v7, v0, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;->r0:Lq8/oa;

    .line 116
    .line 117
    if-eqz v7, :cond_7

    .line 118
    .line 119
    iget-object v7, v7, Lq8/oa;->f0:Landroid/widget/FrameLayout;

    .line 120
    .line 121
    invoke-virtual {v7, p2}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 122
    .line 123
    .line 124
    invoke-virtual {p2, v6}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 125
    .line 126
    .line 127
    move-result-object v6

    .line 128
    invoke-static {p3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 129
    .line 130
    .line 131
    move-result-object v7

    .line 132
    invoke-static {v6, v7}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 133
    .line 134
    .line 135
    move-result v6

    .line 136
    iput-boolean v6, v0, Lcom/apple/android/music/player/fragment/e;->g0:Z

    .line 137
    .line 138
    iput v2, v0, Lcom/apple/android/music/player/fragment/e;->i0:I

    .line 139
    .line 140
    goto :goto_2

    .line 141
    :cond_7
    invoke-static {v3}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 142
    .line 143
    .line 144
    throw v4

    .line 145
    :cond_8
    invoke-static {v3}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 146
    .line 147
    .line 148
    throw v4

    .line 149
    :cond_9
    invoke-static {v5}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 150
    .line 151
    .line 152
    throw v4

    .line 153
    :cond_a
    new-array p2, v2, [I

    .line 154
    .line 155
    invoke-virtual {p0, v1, p1, p2}, Lcom/apple/android/music/player/fragment/C;->e(ILandroidx/recyclerview/widget/RecyclerView;[I)Landroid/view/View;

    .line 156
    .line 157
    .line 158
    move-result-object p2

    .line 159
    iget-object v7, v0, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;->r0:Lq8/oa;

    .line 160
    .line 161
    if-eqz v7, :cond_1e

    .line 162
    .line 163
    iget-object v7, v7, Lq8/oa;->f0:Landroid/widget/FrameLayout;

    .line 164
    .line 165
    invoke-virtual {v7}, Landroid/view/ViewGroup;->removeAllViews()V

    .line 166
    .line 167
    .line 168
    iget-object v7, v0, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;->r0:Lq8/oa;

    .line 169
    .line 170
    if-eqz v7, :cond_1d

    .line 171
    .line 172
    iget-object v7, v7, Lq8/oa;->f0:Landroid/widget/FrameLayout;

    .line 173
    .line 174
    invoke-virtual {v7, p2}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 175
    .line 176
    .line 177
    invoke-virtual {p2, v6}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 178
    .line 179
    .line 180
    move-result-object v6

    .line 181
    invoke-static {p3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 182
    .line 183
    .line 184
    move-result-object v7

    .line 185
    invoke-static {v6, v7}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 186
    .line 187
    .line 188
    move-result v6

    .line 189
    iput-boolean v6, v0, Lcom/apple/android/music/player/fragment/e;->g0:Z

    .line 190
    .line 191
    iput v2, v0, Lcom/apple/android/music/player/fragment/e;->i0:I

    .line 192
    .line 193
    :goto_2
    invoke-virtual {p1}, Landroid/view/View;->getWidth()I

    .line 194
    .line 195
    .line 196
    move-result v6

    .line 197
    const/high16 v7, 0x40000000    # 2.0f

    .line 198
    .line 199
    invoke-static {v6, v7}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 200
    .line 201
    .line 202
    move-result v6

    .line 203
    invoke-virtual {p1}, Landroid/view/View;->getHeight()I

    .line 204
    .line 205
    .line 206
    move-result v7

    .line 207
    invoke-static {v7, v2}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 208
    .line 209
    .line 210
    move-result v7

    .line 211
    invoke-virtual {p1}, Landroid/view/View;->getPaddingLeft()I

    .line 212
    .line 213
    .line 214
    move-result v8

    .line 215
    invoke-virtual {p1}, Landroid/view/View;->getPaddingRight()I

    .line 216
    .line 217
    .line 218
    move-result v9

    .line 219
    add-int/2addr v9, v8

    .line 220
    invoke-virtual {p2}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 221
    .line 222
    .line 223
    move-result-object v8

    .line 224
    iget v8, v8, Landroid/view/ViewGroup$LayoutParams;->width:I

    .line 225
    .line 226
    invoke-static {v6, v9, v8}, Landroid/view/ViewGroup;->getChildMeasureSpec(III)I

    .line 227
    .line 228
    .line 229
    move-result v6

    .line 230
    invoke-virtual {p1}, Landroid/view/View;->getPaddingTop()I

    .line 231
    .line 232
    .line 233
    move-result v8

    .line 234
    invoke-virtual {p1}, Landroid/view/View;->getPaddingBottom()I

    .line 235
    .line 236
    .line 237
    move-result v9

    .line 238
    add-int/2addr v9, v8

    .line 239
    invoke-virtual {p2}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 240
    .line 241
    .line 242
    move-result-object v8

    .line 243
    iget v8, v8, Landroid/view/ViewGroup$LayoutParams;->height:I

    .line 244
    .line 245
    invoke-static {v7, v9, v8}, Landroid/view/ViewGroup;->getChildMeasureSpec(III)I

    .line 246
    .line 247
    .line 248
    move-result v7

    .line 249
    invoke-virtual {p2, v6, v7}, Landroid/view/View;->measure(II)V

    .line 250
    .line 251
    .line 252
    invoke-virtual {p2}, Landroid/view/View;->getMeasuredWidth()I

    .line 253
    .line 254
    .line 255
    move-result v6

    .line 256
    invoke-virtual {p2}, Landroid/view/View;->getMeasuredHeight()I

    .line 257
    .line 258
    .line 259
    move-result v7

    .line 260
    iput v7, p0, Lcom/apple/android/music/player/fragment/C;->c:I

    .line 261
    .line 262
    sget-object v8, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 263
    .line 264
    invoke-virtual {p2, v2, v2, v6, v7}, Landroid/view/View;->layout(IIII)V

    .line 265
    .line 266
    .line 267
    invoke-virtual {p1}, Landroid/view/ViewGroup;->getChildCount()I

    .line 268
    .line 269
    .line 270
    move-result v6

    .line 271
    move v7, v2

    .line 272
    :goto_3
    if-ge v7, v6, :cond_11

    .line 273
    .line 274
    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView;->getLayoutManager()Landroidx/recyclerview/widget/RecyclerView$n;

    .line 275
    .line 276
    .line 277
    move-result-object v8

    .line 278
    if-eqz v8, :cond_10

    .line 279
    .line 280
    invoke-virtual {v8, v7}, Landroidx/recyclerview/widget/RecyclerView$n;->I(I)Landroid/view/View;

    .line 281
    .line 282
    .line 283
    move-result-object v8

    .line 284
    if-eqz v8, :cond_10

    .line 285
    .line 286
    if-eq v1, v7, :cond_d

    .line 287
    .line 288
    iget-object v9, v0, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;->t0:Lea/a;

    .line 289
    .line 290
    if-eqz v9, :cond_c

    .line 291
    .line 292
    invoke-static {v8}, Landroidx/recyclerview/widget/RecyclerView;->M(Landroid/view/View;)I

    .line 293
    .line 294
    .line 295
    move-result v10

    .line 296
    if-gez v10, :cond_b

    .line 297
    .line 298
    move v9, p3

    .line 299
    goto :goto_4

    .line 300
    :cond_b
    invoke-virtual {v9, v10}, Landroidx/recyclerview/widget/v;->w(I)Ljava/lang/Object;

    .line 301
    .line 302
    .line 303
    move-result-object v9

    .line 304
    instance-of v9, v9, Lfa/c;

    .line 305
    .line 306
    :goto_4
    if-eqz v9, :cond_d

    .line 307
    .line 308
    iget v9, p0, Lcom/apple/android/music/player/fragment/C;->c:I

    .line 309
    .line 310
    invoke-virtual {v8}, Landroid/view/View;->getHeight()I

    .line 311
    .line 312
    .line 313
    move-result v10

    .line 314
    sub-int/2addr v9, v10

    .line 315
    goto :goto_5

    .line 316
    :cond_c
    invoke-static {v5}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 317
    .line 318
    .line 319
    throw v4

    .line 320
    :cond_d
    move v9, v2

    .line 321
    :goto_5
    invoke-virtual {v8}, Landroid/view/View;->getTop()I

    .line 322
    .line 323
    .line 324
    move-result v10

    .line 325
    if-lez v10, :cond_e

    .line 326
    .line 327
    invoke-virtual {v8}, Landroid/view/View;->getBottom()I

    .line 328
    .line 329
    .line 330
    move-result v10

    .line 331
    add-int/2addr v10, v9

    .line 332
    goto :goto_6

    .line 333
    :cond_e
    invoke-virtual {v8}, Landroid/view/View;->getBottom()I

    .line 334
    .line 335
    .line 336
    move-result v10

    .line 337
    :goto_6
    if-lez v10, :cond_f

    .line 338
    .line 339
    invoke-virtual {v8}, Landroid/view/View;->getTop()I

    .line 340
    .line 341
    .line 342
    move-result v9

    .line 343
    if-gtz v9, :cond_f

    .line 344
    .line 345
    goto :goto_7

    .line 346
    :cond_f
    add-int/2addr v7, p3

    .line 347
    goto :goto_3

    .line 348
    :cond_10
    new-instance p0, Ljava/lang/Exception;

    .line 349
    .line 350
    const-string p1, "child is null"

    .line 351
    .line 352
    invoke-direct {p0, p1}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 353
    .line 354
    .line 355
    throw p0

    .line 356
    :cond_11
    move-object v8, v4

    .line 357
    :goto_7
    if-nez v8, :cond_12

    .line 358
    .line 359
    goto/16 :goto_d

    .line 360
    .line 361
    :cond_12
    invoke-static {v8}, Landroidx/recyclerview/widget/RecyclerView;->M(Landroid/view/View;)I

    .line 362
    .line 363
    .line 364
    move-result v1

    .line 365
    iget-object v6, v0, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;->r0:Lq8/oa;

    .line 366
    .line 367
    if-eqz v6, :cond_1c

    .line 368
    .line 369
    iget-object v6, v6, Lq8/oa;->f0:Landroid/widget/FrameLayout;

    .line 370
    .line 371
    const-string v7, "stickyHeaderContainer"

    .line 372
    .line 373
    invoke-static {v6, v7}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 374
    .line 375
    .line 376
    invoke-virtual {v6}, Landroid/view/ViewGroup;->getChildCount()I

    .line 377
    .line 378
    .line 379
    move-result v7

    .line 380
    :goto_8
    iget v9, p0, Lcom/apple/android/music/player/fragment/C;->b:I

    .line 381
    .line 382
    if-ge v2, v7, :cond_14

    .line 383
    .line 384
    invoke-virtual {v6, v2}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 385
    .line 386
    .line 387
    move-result-object v10

    .line 388
    invoke-virtual {v10, v9}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 389
    .line 390
    .line 391
    move-result-object v11

    .line 392
    if-eqz v11, :cond_13

    .line 393
    .line 394
    goto :goto_9

    .line 395
    :cond_13
    add-int/2addr v2, p3

    .line 396
    goto :goto_8

    .line 397
    :cond_14
    move-object v10, v4

    .line 398
    :goto_9
    iget-object v2, v0, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;->t0:Lea/a;

    .line 399
    .line 400
    if-eqz v2, :cond_1b

    .line 401
    .line 402
    if-gez v1, :cond_15

    .line 403
    .line 404
    goto :goto_a

    .line 405
    :cond_15
    invoke-virtual {v2, v1}, Landroidx/recyclerview/widget/v;->w(I)Ljava/lang/Object;

    .line 406
    .line 407
    .line 408
    move-result-object p3

    .line 409
    instance-of p3, p3, Lfa/c;

    .line 410
    .line 411
    :goto_a
    if-eqz p3, :cond_18

    .line 412
    .line 413
    if-nez v10, :cond_17

    .line 414
    .line 415
    filled-new-array {v9}, [I

    .line 416
    .line 417
    .line 418
    move-result-object p3

    .line 419
    invoke-virtual {p0, v1, p1, p3}, Lcom/apple/android/music/player/fragment/C;->e(ILandroidx/recyclerview/widget/RecyclerView;[I)Landroid/view/View;

    .line 420
    .line 421
    .line 422
    move-result-object v10

    .line 423
    iget-object p0, v0, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;->r0:Lq8/oa;

    .line 424
    .line 425
    if-eqz p0, :cond_16

    .line 426
    .line 427
    iget-object p0, p0, Lq8/oa;->f0:Landroid/widget/FrameLayout;

    .line 428
    .line 429
    invoke-virtual {p0, v10}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 430
    .line 431
    .line 432
    goto :goto_b

    .line 433
    :cond_16
    invoke-static {v3}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 434
    .line 435
    .line 436
    throw v4

    .line 437
    :cond_17
    :goto_b
    invoke-virtual {v8}, Landroid/view/View;->getTop()I

    .line 438
    .line 439
    .line 440
    move-result p0

    .line 441
    int-to-float p0, p0

    .line 442
    invoke-virtual {p2, p0}, Landroid/view/View;->setTranslationY(F)V

    .line 443
    .line 444
    .line 445
    invoke-virtual {v8}, Landroid/view/View;->getTop()I

    .line 446
    .line 447
    .line 448
    move-result p0

    .line 449
    int-to-float p0, p0

    .line 450
    invoke-virtual {p2}, Landroid/view/View;->getHeight()I

    .line 451
    .line 452
    .line 453
    move-result p1

    .line 454
    int-to-float p1, p1

    .line 455
    add-float/2addr p0, p1

    .line 456
    invoke-virtual {v10, p0}, Landroid/view/View;->setTranslationY(F)V

    .line 457
    .line 458
    .line 459
    return-void

    .line 460
    :cond_18
    invoke-virtual {p2}, Landroid/view/View;->getTranslationY()F

    .line 461
    .line 462
    .line 463
    move-result p0

    .line 464
    const/4 p1, 0x0

    .line 465
    cmpg-float p0, p0, p1

    .line 466
    .line 467
    if-nez p0, :cond_19

    .line 468
    .line 469
    goto :goto_c

    .line 470
    :cond_19
    invoke-virtual {p2, p1}, Landroid/view/View;->setTranslationY(F)V

    .line 471
    .line 472
    .line 473
    :goto_c
    if-eqz v10, :cond_21

    .line 474
    .line 475
    iget-object p0, v0, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;->r0:Lq8/oa;

    .line 476
    .line 477
    if-eqz p0, :cond_1a

    .line 478
    .line 479
    iget-object p0, p0, Lq8/oa;->f0:Landroid/widget/FrameLayout;

    .line 480
    .line 481
    invoke-virtual {p0, v10}, Landroid/view/ViewGroup;->removeView(Landroid/view/View;)V

    .line 482
    .line 483
    .line 484
    return-void

    .line 485
    :cond_1a
    invoke-static {v3}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 486
    .line 487
    .line 488
    throw v4

    .line 489
    :cond_1b
    invoke-static {v5}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 490
    .line 491
    .line 492
    throw v4

    .line 493
    :cond_1c
    invoke-static {v3}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 494
    .line 495
    .line 496
    throw v4

    .line 497
    :cond_1d
    invoke-static {v3}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 498
    .line 499
    .line 500
    throw v4

    .line 501
    :cond_1e
    invoke-static {v3}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 502
    .line 503
    .line 504
    throw v4

    .line 505
    :cond_1f
    invoke-static {v3}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 506
    .line 507
    .line 508
    throw v4

    .line 509
    :cond_20
    invoke-static {v5}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 510
    .line 511
    .line 512
    throw v4

    .line 513
    :cond_21
    :goto_d
    return-void
.end method

.method public final varargs e(ILandroidx/recyclerview/widget/RecyclerView;[I)Landroid/view/View;
    .locals 18

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move/from16 v1, p1

    .line 4
    .line 5
    move-object/from16 v2, p2

    .line 6
    .line 7
    move-object/from16 v3, p3

    .line 8
    .line 9
    iget-object v4, v0, Lcom/apple/android/music/player/fragment/C;->d:Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;

    .line 10
    .line 11
    iget-object v5, v4, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;->t0:Lea/a;

    .line 12
    .line 13
    const-string v7, "adapter"

    .line 14
    .line 15
    if-eqz v5, :cond_e

    .line 16
    .line 17
    const-string v8, " is a header case not supported as sticky header"

    .line 18
    .line 19
    const/4 v9, 0x4

    .line 20
    const/4 v10, 0x3

    .line 21
    const/4 v11, 0x2

    .line 22
    const/4 v12, 0x0

    .line 23
    const v13, 0x7f0d03b4

    .line 24
    .line 25
    .line 26
    const-string v14, "inflate(...)"

    .line 27
    .line 28
    iget-object v15, v5, Lea/a;->i:Landroid/view/LayoutInflater;

    .line 29
    .line 30
    if-gez v1, :cond_0

    .line 31
    .line 32
    sget-object v5, Landroidx/databinding/g;->b:Lq8/W2;

    .line 33
    .line 34
    invoke-static {v15, v13, v2, v12, v5}, Landroidx/databinding/g;->d(Landroid/view/LayoutInflater;ILandroid/view/ViewGroup;ZLandroidx/databinding/f;)Landroidx/databinding/ViewDataBinding;

    .line 35
    .line 36
    .line 37
    move-result-object v2

    .line 38
    invoke-static {v2, v14}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    const/16 v17, 0x0

    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_0
    invoke-virtual {v5, v1}, Landroidx/recyclerview/widget/v;->w(I)Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object v16

    .line 48
    const/16 v17, 0x0

    .line 49
    .line 50
    move-object/from16 v6, v16

    .line 51
    .line 52
    check-cast v6, Lfa/a;

    .line 53
    .line 54
    instance-of v13, v6, Lfa/c;

    .line 55
    .line 56
    if-eqz v13, :cond_4

    .line 57
    .line 58
    check-cast v6, Lfa/c;

    .line 59
    .line 60
    iget v13, v6, Lfa/c;->b:I

    .line 61
    .line 62
    iget-object v5, v5, Lea/a;->j:Lcom/apple/android/music/player/E0;

    .line 63
    .line 64
    if-eq v13, v11, :cond_3

    .line 65
    .line 66
    if-eq v13, v10, :cond_2

    .line 67
    .line 68
    if-ne v13, v9, :cond_1

    .line 69
    .line 70
    const v6, 0x7f0d03b3

    .line 71
    .line 72
    .line 73
    invoke-static {v15, v6, v2, v12, v5}, Landroidx/databinding/g;->d(Landroid/view/LayoutInflater;ILandroid/view/ViewGroup;ZLandroidx/databinding/f;)Landroidx/databinding/ViewDataBinding;

    .line 74
    .line 75
    .line 76
    move-result-object v2

    .line 77
    invoke-static {v2, v14}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 78
    .line 79
    .line 80
    goto :goto_0

    .line 81
    :cond_1
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 82
    .line 83
    new-instance v1, Ljava/lang/StringBuilder;

    .line 84
    .line 85
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 86
    .line 87
    .line 88
    iget v2, v6, Lfa/c;->b:I

    .line 89
    .line 90
    invoke-static {v2, v8, v1}, LG8/m;->b(ILjava/lang/String;Ljava/lang/StringBuilder;)Ljava/lang/String;

    .line 91
    .line 92
    .line 93
    move-result-object v1

    .line 94
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 95
    .line 96
    .line 97
    throw v0

    .line 98
    :cond_2
    const v6, 0x7f0d03b6

    .line 99
    .line 100
    .line 101
    invoke-static {v15, v6, v2, v12, v5}, Landroidx/databinding/g;->d(Landroid/view/LayoutInflater;ILandroid/view/ViewGroup;ZLandroidx/databinding/f;)Landroidx/databinding/ViewDataBinding;

    .line 102
    .line 103
    .line 104
    move-result-object v2

    .line 105
    invoke-static {v2, v14}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 106
    .line 107
    .line 108
    goto :goto_0

    .line 109
    :cond_3
    const v6, 0x7f0d03b5

    .line 110
    .line 111
    .line 112
    invoke-static {v15, v6, v2, v12, v5}, Landroidx/databinding/g;->d(Landroid/view/LayoutInflater;ILandroid/view/ViewGroup;ZLandroidx/databinding/f;)Landroidx/databinding/ViewDataBinding;

    .line 113
    .line 114
    .line 115
    move-result-object v2

    .line 116
    invoke-static {v2, v14}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 117
    .line 118
    .line 119
    goto :goto_0

    .line 120
    :cond_4
    sget-object v5, Landroidx/databinding/g;->b:Lq8/W2;

    .line 121
    .line 122
    const v6, 0x7f0d03b4

    .line 123
    .line 124
    .line 125
    invoke-static {v15, v6, v2, v12, v5}, Landroidx/databinding/g;->d(Landroid/view/LayoutInflater;ILandroid/view/ViewGroup;ZLandroidx/databinding/f;)Landroidx/databinding/ViewDataBinding;

    .line 126
    .line 127
    .line 128
    move-result-object v2

    .line 129
    invoke-static {v2, v14}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 130
    .line 131
    .line 132
    :goto_0
    iget-object v5, v4, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;->t0:Lea/a;

    .line 133
    .line 134
    if-eqz v5, :cond_d

    .line 135
    .line 136
    iget-object v6, v5, Lea/a;->g:Lcom/apple/android/music/player/e1;

    .line 137
    .line 138
    if-gez v1, :cond_5

    .line 139
    .line 140
    move-object v5, v2

    .line 141
    check-cast v5, Lq8/D6;

    .line 142
    .line 143
    invoke-virtual {v5, v6}, Lq8/D6;->o0(Lcom/apple/android/music/player/e1;)V

    .line 144
    .line 145
    .line 146
    goto :goto_1

    .line 147
    :cond_5
    invoke-virtual {v5, v1}, Landroidx/recyclerview/widget/v;->w(I)Ljava/lang/Object;

    .line 148
    .line 149
    .line 150
    move-result-object v5

    .line 151
    check-cast v5, Lfa/a;

    .line 152
    .line 153
    instance-of v13, v5, Lfa/c;

    .line 154
    .line 155
    if-eqz v13, :cond_a

    .line 156
    .line 157
    move-object v13, v5

    .line 158
    check-cast v13, Lfa/c;

    .line 159
    .line 160
    iget v13, v13, Lfa/c;->b:I

    .line 161
    .line 162
    if-eq v13, v11, :cond_9

    .line 163
    .line 164
    if-eq v13, v10, :cond_7

    .line 165
    .line 166
    if-ne v13, v9, :cond_6

    .line 167
    .line 168
    goto :goto_1

    .line 169
    :cond_6
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 170
    .line 171
    new-instance v1, Ljava/lang/StringBuilder;

    .line 172
    .line 173
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 174
    .line 175
    .line 176
    invoke-virtual {v1, v13}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 177
    .line 178
    .line 179
    invoke-virtual {v1, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 180
    .line 181
    .line 182
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 183
    .line 184
    .line 185
    move-result-object v1

    .line 186
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 187
    .line 188
    .line 189
    throw v0

    .line 190
    :cond_7
    instance-of v6, v5, Lfa/b;

    .line 191
    .line 192
    if-eqz v6, :cond_8

    .line 193
    .line 194
    move-object v6, v2

    .line 195
    check-cast v6, Lq8/H6;

    .line 196
    .line 197
    check-cast v5, Lfa/b;

    .line 198
    .line 199
    iget-object v5, v5, Lfa/b;->c:Landroidx/lifecycle/H;

    .line 200
    .line 201
    invoke-virtual {v6, v5}, Lq8/H6;->o0(Landroidx/lifecycle/H;)V

    .line 202
    .line 203
    .line 204
    goto :goto_1

    .line 205
    :cond_8
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 206
    .line 207
    new-instance v1, Ljava/lang/StringBuilder;

    .line 208
    .line 209
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 210
    .line 211
    .line 212
    invoke-virtual {v1, v13}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 213
    .line 214
    .line 215
    const-string v2, " is not a ContinuePlayingHeaderItem"

    .line 216
    .line 217
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 218
    .line 219
    .line 220
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 221
    .line 222
    .line 223
    move-result-object v1

    .line 224
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 225
    .line 226
    .line 227
    throw v0

    .line 228
    :cond_9
    move-object v5, v2

    .line 229
    check-cast v5, Lq8/F6;

    .line 230
    .line 231
    invoke-virtual {v5, v6}, Lq8/F6;->o0(Lcom/apple/android/music/player/e1;)V

    .line 232
    .line 233
    .line 234
    goto :goto_1

    .line 235
    :cond_a
    move-object v5, v2

    .line 236
    check-cast v5, Lq8/D6;

    .line 237
    .line 238
    invoke-virtual {v5, v6}, Lq8/D6;->o0(Lcom/apple/android/music/player/e1;)V

    .line 239
    .line 240
    .line 241
    :goto_1
    iget-object v2, v2, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 242
    .line 243
    const-string v5, "getRoot(...)"

    .line 244
    .line 245
    invoke-static {v2, v5}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 246
    .line 247
    .line 248
    iget-object v4, v4, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;->t0:Lea/a;

    .line 249
    .line 250
    if-eqz v4, :cond_c

    .line 251
    .line 252
    invoke-virtual {v4, v1}, Lea/a;->y(I)Ljava/lang/Integer;

    .line 253
    .line 254
    .line 255
    move-result-object v1

    .line 256
    iget v0, v0, Lcom/apple/android/music/player/fragment/C;->a:I

    .line 257
    .line 258
    invoke-virtual {v2, v0, v1}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 259
    .line 260
    .line 261
    array-length v0, v3

    .line 262
    if-nez v0, :cond_b

    .line 263
    .line 264
    return-object v2

    .line 265
    :cond_b
    aget v0, v3, v12

    .line 266
    .line 267
    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 268
    .line 269
    invoke-virtual {v2, v0, v1}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 270
    .line 271
    .line 272
    return-object v2

    .line 273
    :cond_c
    invoke-static {v7}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 274
    .line 275
    .line 276
    throw v17

    .line 277
    :cond_d
    invoke-static {v7}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 278
    .line 279
    .line 280
    throw v17

    .line 281
    :cond_e
    const/16 v17, 0x0

    .line 282
    .line 283
    invoke-static {v7}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 284
    .line 285
    .line 286
    throw v17
.end method
