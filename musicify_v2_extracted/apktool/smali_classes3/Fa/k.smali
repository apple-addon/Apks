.class public abstract LFa/k;
.super Lc8/h;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lc8/h<",
        "LFa/c;",
        ">;"
    }
.end annotation


# instance fields
.field public H:Z

.field public L:Z

.field public M:Z

.field public Q:I

.field public T:F

.field public U:Z

.field public V:Ljava/lang/Integer;

.field public W:Z

.field public x:Lcom/apple/android/music/mediaapi/models/MediaEntity;

.field public y:Ljava/lang/String;


# virtual methods
.method public final bridge synthetic C(Lcom/airbnb/epoxy/u;)V
    .locals 0

    .line 1
    check-cast p1, LFa/c;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LFa/k;->J(LFa/c;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final J(LFa/c;)V
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    const-string v2, "holder"

    .line 6
    .line 7
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    invoke-super/range {p0 .. p1}, Lc8/h;->C(Lcom/airbnb/epoxy/u;)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {v0}, LFa/k;->L()Z

    .line 14
    .line 15
    .line 16
    move-result v2

    .line 17
    const/4 v3, 0x4

    .line 18
    const/4 v4, 0x0

    .line 19
    if-eqz v2, :cond_0

    .line 20
    .line 21
    invoke-virtual {v1}, LFa/c;->f()Landroid/widget/ImageView;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    invoke-virtual {v2, v4}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 26
    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    invoke-virtual {v1}, LFa/c;->f()Landroid/widget/ImageView;

    .line 30
    .line 31
    .line 32
    move-result-object v2

    .line 33
    invoke-virtual {v2, v3}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 34
    .line 35
    .line 36
    :goto_0
    iget-object v2, v0, LFa/k;->x:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 37
    .line 38
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 39
    .line 40
    .line 41
    move-result v5

    .line 42
    const/4 v6, 0x0

    .line 43
    const/16 v7, 0x25

    .line 44
    .line 45
    const/4 v8, 0x7

    .line 46
    const/16 v9, 0x8

    .line 47
    .line 48
    if-ne v5, v8, :cond_1

    .line 49
    .line 50
    invoke-virtual {v1}, LFa/c;->h()Landroid/widget/FrameLayout;

    .line 51
    .line 52
    .line 53
    move-result-object v5

    .line 54
    invoke-virtual {v5, v9}, Landroid/view/View;->setVisibility(I)V

    .line 55
    .line 56
    .line 57
    goto :goto_1

    .line 58
    :cond_1
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 59
    .line 60
    .line 61
    move-result v5

    .line 62
    if-ne v5, v7, :cond_3

    .line 63
    .line 64
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getImageUrl()Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object v5

    .line 68
    if-eqz v5, :cond_2

    .line 69
    .line 70
    invoke-static {v5}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 71
    .line 72
    .line 73
    move-result v5

    .line 74
    if-eqz v5, :cond_3

    .line 75
    .line 76
    :cond_2
    invoke-virtual {v1}, LFa/c;->g()Lcom/apple/android/music/common/CustomImageView;

    .line 77
    .line 78
    .line 79
    move-result-object v5

    .line 80
    invoke-virtual {v5, v9}, Landroid/view/View;->setVisibility(I)V

    .line 81
    .line 82
    .line 83
    invoke-virtual {v1}, LFa/c;->j()Lcom/apple/android/music/common/views/Monogram;

    .line 84
    .line 85
    .line 86
    move-result-object v5

    .line 87
    invoke-virtual {v5, v4}, Landroid/view/View;->setVisibility(I)V

    .line 88
    .line 89
    .line 90
    invoke-virtual {v1}, LFa/c;->j()Lcom/apple/android/music/common/views/Monogram;

    .line 91
    .line 92
    .line 93
    move-result-object v5

    .line 94
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 95
    .line 96
    .line 97
    move-result-object v10

    .line 98
    invoke-virtual {v5, v10}, Lcom/apple/android/music/common/views/Monogram;->setUserName(Ljava/lang/String;)V

    .line 99
    .line 100
    .line 101
    goto :goto_1

    .line 102
    :cond_3
    invoke-virtual {v1}, LFa/c;->h()Landroid/widget/FrameLayout;

    .line 103
    .line 104
    .line 105
    move-result-object v5

    .line 106
    invoke-virtual {v5, v4}, Landroid/view/View;->setVisibility(I)V

    .line 107
    .line 108
    .line 109
    invoke-virtual {v1}, LFa/c;->g()Lcom/apple/android/music/common/CustomImageView;

    .line 110
    .line 111
    .line 112
    move-result-object v5

    .line 113
    invoke-virtual {v5, v4}, Landroid/view/View;->setVisibility(I)V

    .line 114
    .line 115
    .line 116
    invoke-virtual {v1}, LFa/c;->j()Lcom/apple/android/music/common/views/Monogram;

    .line 117
    .line 118
    .line 119
    move-result-object v5

    .line 120
    invoke-virtual {v5, v9}, Landroid/view/View;->setVisibility(I)V

    .line 121
    .line 122
    .line 123
    invoke-virtual {v2, v6}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->toCollectionItemView(Landroid/os/Bundle;)Lcom/apple/android/music/model/CollectionItemView;

    .line 124
    .line 125
    .line 126
    move-result-object v5

    .line 127
    if-eqz v5, :cond_4

    .line 128
    .line 129
    invoke-virtual {v1}, LFa/c;->g()Lcom/apple/android/music/common/CustomImageView;

    .line 130
    .line 131
    .line 132
    move-result-object v10

    .line 133
    invoke-interface {v5}, Lcom/apple/android/music/model/CollectionItemView;->getImageAspectRatio()F

    .line 134
    .line 135
    .line 136
    move-result v11

    .line 137
    invoke-virtual {v10, v11}, Lcom/apple/android/music/common/CustomImageView;->setAspectRatio(F)V

    .line 138
    .line 139
    .line 140
    invoke-interface {v5}, Lcom/apple/android/music/model/CollectionItemView;->getImageAspectRatio()F

    .line 141
    .line 142
    .line 143
    move-result v10

    .line 144
    new-instance v11, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;

    .line 145
    .line 146
    invoke-direct {v11, v5}, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;-><init>(Lcom/apple/android/music/model/CollectionItemView;)V

    .line 147
    .line 148
    .line 149
    invoke-virtual {v11}, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;->getLiveImageUrls()Landroidx/lifecycle/H;

    .line 150
    .line 151
    .line 152
    move-result-object v5

    .line 153
    new-instance v12, Lcom/apple/android/music/common/MLArtworkObserver;

    .line 154
    .line 155
    invoke-virtual {v1}, LFa/c;->g()Lcom/apple/android/music/common/CustomImageView;

    .line 156
    .line 157
    .line 158
    move-result-object v13

    .line 159
    sget-object v14, Lj7/a;->BOUNDED_BOX:Lj7/a;

    .line 160
    .line 161
    invoke-direct {v12, v13, v11, v14}, Lcom/apple/android/music/common/MLArtworkObserver;-><init>(Landroid/widget/ImageView;Lcom/apple/android/music/model/CollectionItemView;Lj7/a;)V

    .line 162
    .line 163
    .line 164
    invoke-virtual {v5, v0, v12}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 165
    .line 166
    .line 167
    invoke-virtual {v11}, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;->notifyInitialImageUrl()V

    .line 168
    .line 169
    .line 170
    goto :goto_2

    .line 171
    :cond_4
    :goto_1
    const/high16 v10, 0x3f800000    # 1.0f

    .line 172
    .line 173
    :goto_2
    invoke-virtual {v1}, LFa/c;->e()Lcom/apple/android/music/common/views/CustomTextView;

    .line 174
    .line 175
    .line 176
    move-result-object v5

    .line 177
    invoke-virtual {v5, v9}, Landroid/view/View;->setVisibility(I)V

    .line 178
    .line 179
    .line 180
    invoke-virtual {v1}, LFa/c;->m()Lcom/apple/android/music/common/views/CustomTextView;

    .line 181
    .line 182
    .line 183
    move-result-object v5

    .line 184
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 185
    .line 186
    .line 187
    move-result-object v11

    .line 188
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->isExplicit()Z

    .line 189
    .line 190
    .line 191
    move-result v12

    .line 192
    invoke-static {v5, v11, v12}, Lcom/apple/android/music/utils/i1;->s(Lcom/apple/android/music/common/views/CustomTextView;Ljava/lang/String;Z)V

    .line 193
    .line 194
    .line 195
    invoke-virtual {v1}, LFa/c;->m()Lcom/apple/android/music/common/views/CustomTextView;

    .line 196
    .line 197
    .line 198
    move-result-object v5

    .line 199
    invoke-static {}, Lgc/d;->d()Lgc/d;

    .line 200
    .line 201
    .line 202
    move-result-object v11

    .line 203
    invoke-virtual {v1}, LFa/c;->m()Lcom/apple/android/music/common/views/CustomTextView;

    .line 204
    .line 205
    .line 206
    move-result-object v12

    .line 207
    invoke-virtual {v12}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 208
    .line 209
    .line 210
    move-result-object v12

    .line 211
    invoke-virtual {v11}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 212
    .line 213
    .line 214
    invoke-static {v12}, Lgc/d;->c(Landroid/content/Context;)Z

    .line 215
    .line 216
    .line 217
    move-result v11

    .line 218
    const/4 v12, 0x1

    .line 219
    xor-int/2addr v11, v12

    .line 220
    invoke-static {v5, v2, v11}, Lq8/G0;->s(Landroid/widget/TextView;Lcom/apple/android/music/mediaapi/models/MediaEntity;Z)V

    .line 221
    .line 222
    .line 223
    invoke-virtual {v1}, LFa/c;->m()Lcom/apple/android/music/common/views/CustomTextView;

    .line 224
    .line 225
    .line 226
    move-result-object v5

    .line 227
    iget-boolean v11, v0, LFa/k;->L:Z

    .line 228
    .line 229
    invoke-static {v5, v11}, Lq8/G0;->u(Landroid/widget/TextView;Z)V

    .line 230
    .line 231
    .line 232
    invoke-virtual {v1}, LFa/c;->d()Lcom/apple/android/music/common/views/CustomCheckBox;

    .line 233
    .line 234
    .line 235
    move-result-object v5

    .line 236
    iget-boolean v11, v0, LFa/k;->L:Z

    .line 237
    .line 238
    xor-int/2addr v11, v12

    .line 239
    invoke-virtual {v5, v11}, Landroid/view/View;->setEnabled(Z)V

    .line 240
    .line 241
    .line 242
    invoke-virtual {v1}, LFa/c;->l()Landroid/widget/TextView;

    .line 243
    .line 244
    .line 245
    move-result-object v5

    .line 246
    invoke-virtual {v5}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 247
    .line 248
    .line 249
    move-result-object v5

    .line 250
    const-string v11, "getContext(...)"

    .line 251
    .line 252
    invoke-static {v5, v11}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 253
    .line 254
    .line 255
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 256
    .line 257
    .line 258
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 259
    .line 260
    .line 261
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 262
    .line 263
    .line 264
    move-result v13

    .line 265
    invoke-static {v13}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 266
    .line 267
    .line 268
    move-result-object v13

    .line 269
    invoke-virtual {v13}, Ljava/lang/Integer;->intValue()I

    .line 270
    .line 271
    .line 272
    move-result v14

    .line 273
    const/4 v15, 0x6

    .line 274
    move-object/from16 v16, v6

    .line 275
    .line 276
    const-string v6, "getString(...)"

    .line 277
    .line 278
    const/16 v9, 0x1e

    .line 279
    .line 280
    const/16 v4, 0x1b

    .line 281
    .line 282
    const/16 v8, 0xe

    .line 283
    .line 284
    const/4 v7, 0x2

    .line 285
    if-ne v14, v15, :cond_5

    .line 286
    .line 287
    const v13, 0x7f140b3e

    .line 288
    .line 289
    .line 290
    invoke-virtual {v5, v13}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 291
    .line 292
    .line 293
    move-result-object v5

    .line 294
    invoke-static {v5, v6}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 295
    .line 296
    .line 297
    goto/16 :goto_3

    .line 298
    .line 299
    :cond_5
    invoke-virtual {v13}, Ljava/lang/Integer;->intValue()I

    .line 300
    .line 301
    .line 302
    move-result v14

    .line 303
    const/4 v15, 0x3

    .line 304
    if-ne v14, v15, :cond_6

    .line 305
    .line 306
    invoke-static {v5, v2}, Lcom/apple/android/music/search/fragments/viewpager/F$a;->c(Landroid/content/Context;Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/lang/String;

    .line 307
    .line 308
    .line 309
    move-result-object v5

    .line 310
    goto/16 :goto_3

    .line 311
    .line 312
    :cond_6
    invoke-virtual {v13}, Ljava/lang/Integer;->intValue()I

    .line 313
    .line 314
    .line 315
    move-result v14

    .line 316
    if-ne v14, v12, :cond_7

    .line 317
    .line 318
    invoke-static {v5, v2}, Lcom/apple/android/music/search/fragments/viewpager/F$a;->j(Landroid/content/Context;Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/lang/String;

    .line 319
    .line 320
    .line 321
    move-result-object v5

    .line 322
    goto/16 :goto_3

    .line 323
    .line 324
    :cond_7
    invoke-virtual {v13}, Ljava/lang/Integer;->intValue()I

    .line 325
    .line 326
    .line 327
    move-result v14

    .line 328
    if-ne v14, v3, :cond_8

    .line 329
    .line 330
    invoke-static {v5, v2}, Lcom/apple/android/music/search/fragments/viewpager/F$a;->g(Landroid/content/Context;Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/lang/String;

    .line 331
    .line 332
    .line 333
    move-result-object v5

    .line 334
    goto/16 :goto_3

    .line 335
    .line 336
    :cond_8
    invoke-virtual {v13}, Ljava/lang/Integer;->intValue()I

    .line 337
    .line 338
    .line 339
    move-result v14

    .line 340
    const/16 v15, 0xb

    .line 341
    .line 342
    if-ne v14, v15, :cond_9

    .line 343
    .line 344
    invoke-static {v5, v2}, Lcom/apple/android/music/search/fragments/viewpager/F$a;->d(Landroid/content/Context;Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/lang/String;

    .line 345
    .line 346
    .line 347
    move-result-object v5

    .line 348
    goto/16 :goto_3

    .line 349
    .line 350
    :cond_9
    invoke-virtual {v13}, Ljava/lang/Integer;->intValue()I

    .line 351
    .line 352
    .line 353
    move-result v14

    .line 354
    const/16 v15, 0xc

    .line 355
    .line 356
    if-ne v14, v15, :cond_a

    .line 357
    .line 358
    invoke-static {v5, v2}, Lcom/apple/android/music/search/fragments/viewpager/F$a;->d(Landroid/content/Context;Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/lang/String;

    .line 359
    .line 360
    .line 361
    move-result-object v5

    .line 362
    goto/16 :goto_3

    .line 363
    .line 364
    :cond_a
    invoke-virtual {v13}, Ljava/lang/Integer;->intValue()I

    .line 365
    .line 366
    .line 367
    move-result v14

    .line 368
    const/16 v15, 0x9

    .line 369
    .line 370
    if-ne v14, v15, :cond_b

    .line 371
    .line 372
    invoke-static {v5, v2}, Lcom/apple/android/music/search/fragments/viewpager/F$a;->k(Landroid/content/Context;Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/lang/String;

    .line 373
    .line 374
    .line 375
    move-result-object v5

    .line 376
    goto/16 :goto_3

    .line 377
    .line 378
    :cond_b
    invoke-virtual {v13}, Ljava/lang/Integer;->intValue()I

    .line 379
    .line 380
    .line 381
    move-result v14

    .line 382
    if-ne v14, v7, :cond_c

    .line 383
    .line 384
    invoke-static {v5, v2}, Lcom/apple/android/music/search/fragments/viewpager/F$a;->m(Landroid/content/Context;Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/lang/String;

    .line 385
    .line 386
    .line 387
    move-result-object v5

    .line 388
    goto/16 :goto_3

    .line 389
    .line 390
    :cond_c
    invoke-virtual {v13}, Ljava/lang/Integer;->intValue()I

    .line 391
    .line 392
    .line 393
    move-result v14

    .line 394
    if-ne v14, v8, :cond_d

    .line 395
    .line 396
    invoke-static {v5, v2}, Lcom/apple/android/music/search/fragments/viewpager/F$a;->l(Landroid/content/Context;Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/lang/String;

    .line 397
    .line 398
    .line 399
    move-result-object v5

    .line 400
    goto/16 :goto_3

    .line 401
    .line 402
    :cond_d
    invoke-virtual {v13}, Ljava/lang/Integer;->intValue()I

    .line 403
    .line 404
    .line 405
    move-result v14

    .line 406
    const/16 v15, 0x21

    .line 407
    .line 408
    if-ne v14, v15, :cond_e

    .line 409
    .line 410
    invoke-static {v5, v2}, Lcom/apple/android/music/search/fragments/viewpager/F$a;->h(Landroid/content/Context;Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/lang/String;

    .line 411
    .line 412
    .line 413
    move-result-object v5

    .line 414
    goto/16 :goto_3

    .line 415
    .line 416
    :cond_e
    invoke-virtual {v13}, Ljava/lang/Integer;->intValue()I

    .line 417
    .line 418
    .line 419
    move-result v14

    .line 420
    if-ne v14, v4, :cond_f

    .line 421
    .line 422
    invoke-static {v5, v2}, Lcom/apple/android/music/search/fragments/viewpager/F$a;->e(Landroid/content/Context;Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/lang/String;

    .line 423
    .line 424
    .line 425
    move-result-object v5

    .line 426
    goto :goto_3

    .line 427
    :cond_f
    invoke-virtual {v13}, Ljava/lang/Integer;->intValue()I

    .line 428
    .line 429
    .line 430
    move-result v14

    .line 431
    if-ne v14, v9, :cond_10

    .line 432
    .line 433
    invoke-static {v5, v2}, Lcom/apple/android/music/search/fragments/viewpager/F$a;->f(Landroid/content/Context;Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/lang/String;

    .line 434
    .line 435
    .line 436
    move-result-object v5

    .line 437
    goto :goto_3

    .line 438
    :cond_10
    invoke-virtual {v13}, Ljava/lang/Integer;->intValue()I

    .line 439
    .line 440
    .line 441
    move-result v14

    .line 442
    const/16 v15, 0xa

    .line 443
    .line 444
    const v8, 0x7f140b3f

    .line 445
    .line 446
    .line 447
    if-ne v14, v15, :cond_11

    .line 448
    .line 449
    invoke-virtual {v5, v8}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 450
    .line 451
    .line 452
    move-result-object v5

    .line 453
    invoke-static {v5, v6}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 454
    .line 455
    .line 456
    goto :goto_3

    .line 457
    :cond_11
    invoke-virtual {v13}, Ljava/lang/Integer;->intValue()I

    .line 458
    .line 459
    .line 460
    move-result v6

    .line 461
    const/16 v14, 0xf

    .line 462
    .line 463
    if-ne v6, v14, :cond_12

    .line 464
    .line 465
    invoke-virtual {v5, v8}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 466
    .line 467
    .line 468
    move-result-object v5

    .line 469
    goto :goto_3

    .line 470
    :cond_12
    invoke-virtual {v13}, Ljava/lang/Integer;->intValue()I

    .line 471
    .line 472
    .line 473
    move-result v6

    .line 474
    const/16 v8, 0x25

    .line 475
    .line 476
    if-ne v6, v8, :cond_13

    .line 477
    .line 478
    invoke-static {v5, v2}, Lcom/apple/android/music/search/fragments/viewpager/F$a;->i(Landroid/content/Context;Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/lang/String;

    .line 479
    .line 480
    .line 481
    move-result-object v5

    .line 482
    goto :goto_3

    .line 483
    :cond_13
    invoke-virtual {v13}, Ljava/lang/Integer;->intValue()I

    .line 484
    .line 485
    .line 486
    move-result v6

    .line 487
    const/4 v8, 0x7

    .line 488
    if-ne v6, v8, :cond_14

    .line 489
    .line 490
    const v6, 0x7f140b40

    .line 491
    .line 492
    .line 493
    invoke-virtual {v5, v6}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 494
    .line 495
    .line 496
    move-result-object v5

    .line 497
    goto :goto_3

    .line 498
    :cond_14
    invoke-virtual {v13}, Ljava/lang/Integer;->intValue()I

    .line 499
    .line 500
    .line 501
    move-result v6

    .line 502
    const/16 v8, 0x2d

    .line 503
    .line 504
    if-ne v6, v8, :cond_15

    .line 505
    .line 506
    const v6, 0x7f140b47

    .line 507
    .line 508
    .line 509
    invoke-virtual {v5, v6}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 510
    .line 511
    .line 512
    move-result-object v5

    .line 513
    goto :goto_3

    .line 514
    :cond_15
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 515
    .line 516
    .line 517
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 518
    .line 519
    .line 520
    move-object/from16 v5, v16

    .line 521
    .line 522
    :goto_3
    if-eqz v5, :cond_16

    .line 523
    .line 524
    invoke-virtual {v5}, Ljava/lang/String;->length()I

    .line 525
    .line 526
    .line 527
    move-result v6

    .line 528
    if-nez v6, :cond_17

    .line 529
    .line 530
    :cond_16
    const/4 v8, 0x0

    .line 531
    goto :goto_4

    .line 532
    :cond_17
    invoke-virtual {v1}, LFa/c;->l()Landroid/widget/TextView;

    .line 533
    .line 534
    .line 535
    move-result-object v6

    .line 536
    sget-object v8, Lcom/apple/android/music/utils/i;->a:Lcom/apple/android/music/utils/i;

    .line 537
    .line 538
    const/4 v8, 0x0

    .line 539
    invoke-static {v5, v8}, Landroid/text/Html;->fromHtml(Ljava/lang/String;I)Landroid/text/Spanned;

    .line 540
    .line 541
    .line 542
    move-result-object v5

    .line 543
    invoke-virtual {v6, v5}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 544
    .line 545
    .line 546
    invoke-virtual {v1}, LFa/c;->l()Landroid/widget/TextView;

    .line 547
    .line 548
    .line 549
    move-result-object v5

    .line 550
    invoke-virtual {v5, v8}, Landroid/view/View;->setVisibility(I)V

    .line 551
    .line 552
    .line 553
    goto :goto_5

    .line 554
    :goto_4
    invoke-virtual {v1}, LFa/c;->l()Landroid/widget/TextView;

    .line 555
    .line 556
    .line 557
    move-result-object v5

    .line 558
    const/16 v6, 0x8

    .line 559
    .line 560
    invoke-virtual {v5, v6}, Landroid/view/View;->setVisibility(I)V

    .line 561
    .line 562
    .line 563
    :goto_5
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->isFromLibrary()Ljava/lang/Boolean;

    .line 564
    .line 565
    .line 566
    move-result-object v5

    .line 567
    sget-object v6, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 568
    .line 569
    invoke-static {v5, v6}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 570
    .line 571
    .line 572
    move-result v5

    .line 573
    if-eqz v5, :cond_18

    .line 574
    .line 575
    invoke-virtual {v1}, LFa/c;->k()Lcom/apple/android/music/common/views/CustomTextView;

    .line 576
    .line 577
    .line 578
    move-result-object v5

    .line 579
    invoke-virtual {v5, v8}, Landroid/view/View;->setVisibility(I)V

    .line 580
    .line 581
    .line 582
    invoke-virtual {v1}, LFa/c;->k()Lcom/apple/android/music/common/views/CustomTextView;

    .line 583
    .line 584
    .line 585
    move-result-object v5

    .line 586
    invoke-virtual {v1}, LFa/c;->k()Lcom/apple/android/music/common/views/CustomTextView;

    .line 587
    .line 588
    .line 589
    move-result-object v8

    .line 590
    invoke-virtual {v8}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 591
    .line 592
    .line 593
    move-result-object v8

    .line 594
    const v13, 0x7f140868

    .line 595
    .line 596
    .line 597
    invoke-virtual {v8, v13}, Landroid/content/Context;->getText(I)Ljava/lang/CharSequence;

    .line 598
    .line 599
    .line 600
    move-result-object v8

    .line 601
    invoke-virtual {v5, v8}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 602
    .line 603
    .line 604
    goto :goto_6

    .line 605
    :cond_18
    invoke-virtual {v1}, LFa/c;->k()Lcom/apple/android/music/common/views/CustomTextView;

    .line 606
    .line 607
    .line 608
    move-result-object v5

    .line 609
    const/16 v8, 0x8

    .line 610
    .line 611
    invoke-virtual {v5, v8}, Landroid/view/View;->setVisibility(I)V

    .line 612
    .line 613
    .line 614
    :goto_6
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 615
    .line 616
    .line 617
    move-result v5

    .line 618
    if-ne v12, v5, :cond_20

    .line 619
    .line 620
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getMeta()Lcom/apple/android/music/mediaapi/models/internals/Meta;

    .line 621
    .line 622
    .line 623
    move-result-object v5

    .line 624
    if-eqz v5, :cond_19

    .line 625
    .line 626
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/internals/Meta;->getSnippets()Ljava/util/List;

    .line 627
    .line 628
    .line 629
    move-result-object v5

    .line 630
    goto :goto_7

    .line 631
    :cond_19
    move-object/from16 v5, v16

    .line 632
    .line 633
    :goto_7
    check-cast v5, Ljava/util/Collection;

    .line 634
    .line 635
    if-eqz v5, :cond_20

    .line 636
    .line 637
    invoke-interface {v5}, Ljava/util/Collection;->isEmpty()Z

    .line 638
    .line 639
    .line 640
    move-result v5

    .line 641
    if-eqz v5, :cond_1a

    .line 642
    .line 643
    goto/16 :goto_b

    .line 644
    .line 645
    :cond_1a
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->isFromLibrary()Ljava/lang/Boolean;

    .line 646
    .line 647
    .line 648
    move-result-object v5

    .line 649
    invoke-static {v5, v6}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 650
    .line 651
    .line 652
    move-result v5

    .line 653
    if-nez v5, :cond_20

    .line 654
    .line 655
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getMeta()Lcom/apple/android/music/mediaapi/models/internals/Meta;

    .line 656
    .line 657
    .line 658
    move-result-object v5

    .line 659
    if-eqz v5, :cond_1b

    .line 660
    .line 661
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/internals/Meta;->getSnippets()Ljava/util/List;

    .line 662
    .line 663
    .line 664
    move-result-object v5

    .line 665
    goto :goto_8

    .line 666
    :cond_1b
    move-object/from16 v5, v16

    .line 667
    .line 668
    :goto_8
    move-object v6, v5

    .line 669
    check-cast v6, Ljava/util/Collection;

    .line 670
    .line 671
    if-eqz v6, :cond_1f

    .line 672
    .line 673
    invoke-interface {v6}, Ljava/util/Collection;->isEmpty()Z

    .line 674
    .line 675
    .line 676
    move-result v6

    .line 677
    if-eqz v6, :cond_1c

    .line 678
    .line 679
    goto :goto_a

    .line 680
    :cond_1c
    const/4 v8, 0x0

    .line 681
    invoke-interface {v5, v8}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 682
    .line 683
    .line 684
    move-result-object v6

    .line 685
    check-cast v6, Lcom/apple/android/music/mediaapi/models/internals/Snippet;

    .line 686
    .line 687
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/internals/Snippet;->getText()Ljava/lang/String;

    .line 688
    .line 689
    .line 690
    move-result-object v6

    .line 691
    if-eqz v6, :cond_1f

    .line 692
    .line 693
    invoke-static {v6}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 694
    .line 695
    .line 696
    move-result v6

    .line 697
    if-eqz v6, :cond_1d

    .line 698
    .line 699
    goto :goto_a

    .line 700
    :cond_1d
    invoke-virtual {v1}, LFa/c;->k()Lcom/apple/android/music/common/views/CustomTextView;

    .line 701
    .line 702
    .line 703
    move-result-object v6

    .line 704
    invoke-virtual {v6, v8}, Landroid/view/View;->setVisibility(I)V

    .line 705
    .line 706
    .line 707
    invoke-virtual {v1}, LFa/c;->k()Lcom/apple/android/music/common/views/CustomTextView;

    .line 708
    .line 709
    .line 710
    move-result-object v6

    .line 711
    invoke-virtual {v1}, LFa/c;->k()Lcom/apple/android/music/common/views/CustomTextView;

    .line 712
    .line 713
    .line 714
    move-result-object v13

    .line 715
    invoke-virtual {v13}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 716
    .line 717
    .line 718
    move-result-object v13

    .line 719
    invoke-static {v13, v11}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 720
    .line 721
    .line 722
    invoke-interface {v5, v8}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 723
    .line 724
    .line 725
    move-result-object v5

    .line 726
    check-cast v5, Lcom/apple/android/music/mediaapi/models/internals/Snippet;

    .line 727
    .line 728
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/internals/Snippet;->getText()Ljava/lang/String;

    .line 729
    .line 730
    .line 731
    move-result-object v5

    .line 732
    invoke-static {v13, v5}, Lcom/apple/android/music/search/fragments/viewpager/F$a;->a(Landroid/content/Context;Ljava/lang/String;)Landroid/text/Spanned;

    .line 733
    .line 734
    .line 735
    move-result-object v5

    .line 736
    if-eqz v5, :cond_1e

    .line 737
    .line 738
    goto :goto_9

    .line 739
    :cond_1e
    const-string v5, ""

    .line 740
    .line 741
    :goto_9
    invoke-virtual {v6, v5}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 742
    .line 743
    .line 744
    const/16 v8, 0x8

    .line 745
    .line 746
    goto :goto_c

    .line 747
    :cond_1f
    :goto_a
    invoke-virtual {v1}, LFa/c;->k()Lcom/apple/android/music/common/views/CustomTextView;

    .line 748
    .line 749
    .line 750
    move-result-object v5

    .line 751
    const/16 v8, 0x8

    .line 752
    .line 753
    invoke-virtual {v5, v8}, Landroid/view/View;->setVisibility(I)V

    .line 754
    .line 755
    .line 756
    goto :goto_c

    .line 757
    :cond_20
    :goto_b
    const/16 v8, 0x8

    .line 758
    .line 759
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->isFromLibrary()Ljava/lang/Boolean;

    .line 760
    .line 761
    .line 762
    move-result-object v5

    .line 763
    invoke-static {v5, v6}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 764
    .line 765
    .line 766
    move-result v5

    .line 767
    if-nez v5, :cond_21

    .line 768
    .line 769
    invoke-virtual {v1}, LFa/c;->k()Lcom/apple/android/music/common/views/CustomTextView;

    .line 770
    .line 771
    .line 772
    move-result-object v5

    .line 773
    invoke-virtual {v5, v8}, Landroid/view/View;->setVisibility(I)V

    .line 774
    .line 775
    .line 776
    :cond_21
    :goto_c
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 777
    .line 778
    .line 779
    move-result v5

    .line 780
    if-eq v5, v12, :cond_23

    .line 781
    .line 782
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 783
    .line 784
    .line 785
    move-result v5

    .line 786
    if-ne v5, v7, :cond_22

    .line 787
    .line 788
    goto :goto_d

    .line 789
    :cond_22
    invoke-virtual {v1}, LFa/c;->n()Lcom/apple/android/music/common/views/TintableImageView;

    .line 790
    .line 791
    .line 792
    move-result-object v5

    .line 793
    invoke-virtual {v5, v8}, Landroid/view/View;->setVisibility(I)V

    .line 794
    .line 795
    .line 796
    goto :goto_e

    .line 797
    :cond_23
    :goto_d
    invoke-virtual {v1}, LFa/c;->c()Lcom/apple/android/music/download/views/DownloadProgressButton;

    .line 798
    .line 799
    .line 800
    move-result-object v5

    .line 801
    invoke-virtual {v5, v3}, Landroid/view/View;->setVisibility(I)V

    .line 802
    .line 803
    .line 804
    invoke-virtual {v1}, LFa/c;->n()Lcom/apple/android/music/common/views/TintableImageView;

    .line 805
    .line 806
    .line 807
    move-result-object v5

    .line 808
    const/4 v8, 0x0

    .line 809
    invoke-virtual {v5, v8}, Landroid/view/View;->setVisibility(I)V

    .line 810
    .line 811
    .line 812
    sget-object v5, Lcom/apple/android/music/download/controller/a;->a:Lcom/apple/android/music/download/controller/a;

    .line 813
    .line 814
    iget v6, v0, LFa/k;->Q:I

    .line 815
    .line 816
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 817
    .line 818
    .line 819
    invoke-static {v6}, Lcom/apple/android/music/download/controller/a;->h(I)I

    .line 820
    .line 821
    .line 822
    move-result v5

    .line 823
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 824
    .line 825
    .line 826
    if-eqz v5, :cond_24

    .line 827
    .line 828
    invoke-virtual {v1}, LFa/c;->n()Lcom/apple/android/music/common/views/TintableImageView;

    .line 829
    .line 830
    .line 831
    move-result-object v6

    .line 832
    invoke-virtual {v6}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 833
    .line 834
    .line 835
    move-result-object v6

    .line 836
    invoke-static {v6, v5}, LBj/a;->f(Landroid/content/Context;I)Landroid/graphics/drawable/Drawable;

    .line 837
    .line 838
    .line 839
    move-result-object v5

    .line 840
    invoke-virtual {v1}, LFa/c;->n()Lcom/apple/android/music/common/views/TintableImageView;

    .line 841
    .line 842
    .line 843
    move-result-object v6

    .line 844
    invoke-virtual {v6, v5}, Lq/o;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 845
    .line 846
    .line 847
    invoke-virtual {v1}, LFa/c;->n()Lcom/apple/android/music/common/views/TintableImageView;

    .line 848
    .line 849
    .line 850
    move-result-object v5

    .line 851
    sget-object v6, LL7/b;->a:LL7/b;

    .line 852
    .line 853
    invoke-virtual {v1}, LFa/c;->n()Lcom/apple/android/music/common/views/TintableImageView;

    .line 854
    .line 855
    .line 856
    move-result-object v8

    .line 857
    invoke-virtual {v8}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 858
    .line 859
    .line 860
    move-result-object v8

    .line 861
    invoke-static {v8, v11}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 862
    .line 863
    .line 864
    iget v11, v0, LFa/k;->Q:I

    .line 865
    .line 866
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 867
    .line 868
    .line 869
    invoke-static {v8, v11}, LL7/b;->a(Landroid/content/Context;I)Ljava/lang/String;

    .line 870
    .line 871
    .line 872
    move-result-object v6

    .line 873
    invoke-virtual {v5, v6}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 874
    .line 875
    .line 876
    invoke-virtual {v1}, LFa/c;->n()Lcom/apple/android/music/common/views/TintableImageView;

    .line 877
    .line 878
    .line 879
    move-result-object v5

    .line 880
    invoke-static {v5}, LL7/b;->b(Landroid/widget/ImageView;)V

    .line 881
    .line 882
    .line 883
    goto :goto_e

    .line 884
    :cond_24
    invoke-virtual {v1}, LFa/c;->n()Lcom/apple/android/music/common/views/TintableImageView;

    .line 885
    .line 886
    .line 887
    move-result-object v5

    .line 888
    invoke-virtual {v5, v3}, Landroid/view/View;->setVisibility(I)V

    .line 889
    .line 890
    .line 891
    :goto_e
    iget v5, v0, LFa/k;->Q:I

    .line 892
    .line 893
    if-ne v5, v7, :cond_25

    .line 894
    .line 895
    invoke-virtual {v1}, LFa/c;->n()Lcom/apple/android/music/common/views/TintableImageView;

    .line 896
    .line 897
    .line 898
    move-result-object v5

    .line 899
    invoke-virtual {v5, v3}, Landroid/view/View;->setVisibility(I)V

    .line 900
    .line 901
    .line 902
    invoke-virtual {v1}, LFa/c;->c()Lcom/apple/android/music/download/views/DownloadProgressButton;

    .line 903
    .line 904
    .line 905
    move-result-object v3

    .line 906
    const/4 v8, 0x0

    .line 907
    invoke-virtual {v3, v8}, Landroid/view/View;->setVisibility(I)V

    .line 908
    .line 909
    .line 910
    invoke-virtual {v1}, LFa/c;->c()Lcom/apple/android/music/download/views/DownloadProgressButton;

    .line 911
    .line 912
    .line 913
    move-result-object v3

    .line 914
    iget v5, v0, LFa/k;->T:F

    .line 915
    .line 916
    invoke-virtual {v3, v5}, Lcom/apple/android/music/download/views/DownloadProgressButton;->setDownloadProgress(F)V

    .line 917
    .line 918
    .line 919
    invoke-virtual {v1}, LFa/c;->c()Lcom/apple/android/music/download/views/DownloadProgressButton;

    .line 920
    .line 921
    .line 922
    move-result-object v3

    .line 923
    invoke-virtual {v1}, LFa/c;->c()Lcom/apple/android/music/download/views/DownloadProgressButton;

    .line 924
    .line 925
    .line 926
    move-result-object v5

    .line 927
    invoke-virtual {v5}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 928
    .line 929
    .line 930
    move-result-object v5

    .line 931
    iget v6, v0, LFa/k;->T:F

    .line 932
    .line 933
    invoke-static {v6, v5}, Lcom/apple/android/music/common/TrackActionButton;->i(FLandroid/content/Context;)Ljava/lang/String;

    .line 934
    .line 935
    .line 936
    move-result-object v5

    .line 937
    invoke-virtual {v3, v5}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 938
    .line 939
    .line 940
    goto :goto_f

    .line 941
    :cond_25
    invoke-virtual {v1}, LFa/c;->c()Lcom/apple/android/music/download/views/DownloadProgressButton;

    .line 942
    .line 943
    .line 944
    move-result-object v3

    .line 945
    const/16 v8, 0x8

    .line 946
    .line 947
    invoke-virtual {v3, v8}, Landroid/view/View;->setVisibility(I)V

    .line 948
    .line 949
    .line 950
    :goto_f
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 951
    .line 952
    .line 953
    move-result v3

    .line 954
    if-eq v3, v12, :cond_26

    .line 955
    .line 956
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 957
    .line 958
    .line 959
    move-result v3

    .line 960
    if-eq v3, v7, :cond_26

    .line 961
    .line 962
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 963
    .line 964
    .line 965
    move-result v3

    .line 966
    if-eq v3, v9, :cond_26

    .line 967
    .line 968
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 969
    .line 970
    .line 971
    move-result v3

    .line 972
    if-eq v3, v4, :cond_26

    .line 973
    .line 974
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 975
    .line 976
    .line 977
    move-result v3

    .line 978
    const/16 v4, 0xe

    .line 979
    .line 980
    if-ne v3, v4, :cond_27

    .line 981
    .line 982
    :cond_26
    invoke-virtual {v0}, LFa/k;->K()Z

    .line 983
    .line 984
    .line 985
    move-result v3

    .line 986
    if-nez v3, :cond_27

    .line 987
    .line 988
    invoke-virtual {v1}, LFa/c;->i()Landroid/widget/ImageView;

    .line 989
    .line 990
    .line 991
    move-result-object v3

    .line 992
    const/4 v8, 0x0

    .line 993
    invoke-virtual {v3, v8}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 994
    .line 995
    .line 996
    goto :goto_10

    .line 997
    :cond_27
    invoke-virtual {v1}, LFa/c;->i()Landroid/widget/ImageView;

    .line 998
    .line 999
    .line 1000
    move-result-object v3

    .line 1001
    const/16 v8, 0x8

    .line 1002
    .line 1003
    invoke-virtual {v3, v8}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 1004
    .line 1005
    .line 1006
    :goto_10
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 1007
    .line 1008
    .line 1009
    move-result v3

    .line 1010
    if-eq v3, v12, :cond_28

    .line 1011
    .line 1012
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 1013
    .line 1014
    .line 1015
    move-result v2

    .line 1016
    if-ne v2, v7, :cond_29

    .line 1017
    .line 1018
    :cond_28
    invoke-virtual {v0}, LFa/k;->K()Z

    .line 1019
    .line 1020
    .line 1021
    move-result v2

    .line 1022
    if-eqz v2, :cond_29

    .line 1023
    .line 1024
    iget-boolean v2, v0, LFa/k;->L:Z

    .line 1025
    .line 1026
    if-nez v2, :cond_29

    .line 1027
    .line 1028
    invoke-virtual {v1}, LFa/c;->d()Lcom/apple/android/music/common/views/CustomCheckBox;

    .line 1029
    .line 1030
    .line 1031
    move-result-object v2

    .line 1032
    const/4 v8, 0x0

    .line 1033
    invoke-virtual {v2, v8}, Landroid/view/View;->setVisibility(I)V

    .line 1034
    .line 1035
    .line 1036
    invoke-virtual {v1}, LFa/c;->d()Lcom/apple/android/music/common/views/CustomCheckBox;

    .line 1037
    .line 1038
    .line 1039
    move-result-object v2

    .line 1040
    invoke-virtual {v0}, LFa/k;->N()Z

    .line 1041
    .line 1042
    .line 1043
    move-result v3

    .line 1044
    invoke-virtual {v2, v3}, Lcom/apple/android/music/common/views/CustomCheckBox;->setChecked(Z)V

    .line 1045
    .line 1046
    .line 1047
    goto :goto_11

    .line 1048
    :cond_29
    invoke-virtual {v1}, LFa/c;->d()Lcom/apple/android/music/common/views/CustomCheckBox;

    .line 1049
    .line 1050
    .line 1051
    move-result-object v2

    .line 1052
    const/16 v8, 0x8

    .line 1053
    .line 1054
    invoke-virtual {v2, v8}, Landroid/view/View;->setVisibility(I)V

    .line 1055
    .line 1056
    .line 1057
    :goto_11
    iget-object v2, v1, LFa/c;->n:Landroid/view/View;

    .line 1058
    .line 1059
    if-eqz v2, :cond_2c

    .line 1060
    .line 1061
    invoke-virtual {v2}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 1062
    .line 1063
    .line 1064
    move-result-object v3

    .line 1065
    if-eqz v3, :cond_2b

    .line 1066
    .line 1067
    check-cast v3, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 1068
    .line 1069
    iget-object v4, v0, LFa/k;->V:Ljava/lang/Integer;

    .line 1070
    .line 1071
    if-eqz v4, :cond_2a

    .line 1072
    .line 1073
    invoke-virtual {v4}, Ljava/lang/Number;->intValue()I

    .line 1074
    .line 1075
    .line 1076
    move-result v4

    .line 1077
    invoke-virtual {v3, v4}, Landroid/view/ViewGroup$MarginLayoutParams;->setMarginStart(I)V

    .line 1078
    .line 1079
    .line 1080
    invoke-virtual {v3, v4}, Landroid/view/ViewGroup$MarginLayoutParams;->setMarginEnd(I)V

    .line 1081
    .line 1082
    .line 1083
    goto :goto_12

    .line 1084
    :cond_2a
    const/4 v8, 0x0

    .line 1085
    invoke-virtual {v3, v8}, Landroid/view/ViewGroup$MarginLayoutParams;->setMarginStart(I)V

    .line 1086
    .line 1087
    .line 1088
    invoke-virtual {v3, v8}, Landroid/view/ViewGroup$MarginLayoutParams;->setMarginEnd(I)V

    .line 1089
    .line 1090
    .line 1091
    :goto_12
    invoke-virtual {v2, v3}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 1092
    .line 1093
    .line 1094
    invoke-virtual {v0}, LFa/k;->M()Z

    .line 1095
    .line 1096
    .line 1097
    move-result v0

    .line 1098
    invoke-virtual {v1, v10, v0}, LFa/c;->b(FZ)V

    .line 1099
    .line 1100
    .line 1101
    return-void

    .line 1102
    :cond_2b
    new-instance v0, Ljava/lang/NullPointerException;

    .line 1103
    .line 1104
    const-string v1, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams"

    .line 1105
    .line 1106
    invoke-direct {v0, v1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 1107
    .line 1108
    .line 1109
    throw v0

    .line 1110
    :cond_2c
    const-string v0, "root"

    .line 1111
    .line 1112
    invoke-static {v0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 1113
    .line 1114
    .line 1115
    throw v16
.end method

.method public abstract K()Z
.end method

.method public abstract L()Z
.end method

.method public abstract M()Z
.end method

.method public abstract N()Z
.end method

.method public final bridge synthetic i(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, LFa/c;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LFa/k;->J(LFa/c;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
