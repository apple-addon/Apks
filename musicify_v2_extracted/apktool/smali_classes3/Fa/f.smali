.class public abstract LFa/f;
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
.field public H:I

.field public L:Z

.field public M:Z

.field public Q:Z

.field public T:F

.field public U:Ljava/lang/String;

.field public V:Z

.field public W:Ljava/lang/String;

.field public X:Z

.field public x:Lcom/apple/android/music/mediaapi/models/MediaEntity;

.field public y:Ljava/lang/String;


# virtual methods
.method public final bridge synthetic C(Lcom/airbnb/epoxy/u;)V
    .locals 0

    .line 1
    check-cast p1, LFa/c;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LFa/f;->J(LFa/c;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final J(LFa/c;)V
    .locals 16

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
    iget-object v2, v0, LFa/f;->x:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 14
    .line 15
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getPersistentId()Ljava/lang/Long;

    .line 22
    .line 23
    .line 24
    invoke-virtual {v0}, LFa/f;->L()Z

    .line 25
    .line 26
    .line 27
    move-result v3

    .line 28
    const/4 v4, 0x4

    .line 29
    const/4 v5, 0x0

    .line 30
    if-eqz v3, :cond_0

    .line 31
    .line 32
    invoke-virtual {v1}, LFa/c;->f()Landroid/widget/ImageView;

    .line 33
    .line 34
    .line 35
    move-result-object v3

    .line 36
    invoke-virtual {v3, v5}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 37
    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_0
    invoke-virtual {v1}, LFa/c;->f()Landroid/widget/ImageView;

    .line 41
    .line 42
    .line 43
    move-result-object v3

    .line 44
    invoke-virtual {v3, v4}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 45
    .line 46
    .line 47
    :goto_0
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 48
    .line 49
    .line 50
    move-result v3

    .line 51
    const/16 v6, 0x25

    .line 52
    .line 53
    const/4 v7, 0x7

    .line 54
    const/4 v8, 0x0

    .line 55
    const/16 v9, 0x8

    .line 56
    .line 57
    if-ne v3, v7, :cond_1

    .line 58
    .line 59
    invoke-virtual {v1}, LFa/c;->h()Landroid/widget/FrameLayout;

    .line 60
    .line 61
    .line 62
    move-result-object v3

    .line 63
    invoke-virtual {v3, v9}, Landroid/view/View;->setVisibility(I)V

    .line 64
    .line 65
    .line 66
    goto :goto_1

    .line 67
    :cond_1
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 68
    .line 69
    .line 70
    move-result v3

    .line 71
    if-ne v3, v6, :cond_3

    .line 72
    .line 73
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getImageUrl()Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object v3

    .line 77
    if-eqz v3, :cond_2

    .line 78
    .line 79
    invoke-static {v3}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 80
    .line 81
    .line 82
    move-result v3

    .line 83
    if-eqz v3, :cond_3

    .line 84
    .line 85
    :cond_2
    invoke-virtual {v1}, LFa/c;->g()Lcom/apple/android/music/common/CustomImageView;

    .line 86
    .line 87
    .line 88
    move-result-object v3

    .line 89
    invoke-virtual {v3, v9}, Landroid/view/View;->setVisibility(I)V

    .line 90
    .line 91
    .line 92
    invoke-virtual {v1}, LFa/c;->j()Lcom/apple/android/music/common/views/Monogram;

    .line 93
    .line 94
    .line 95
    move-result-object v3

    .line 96
    invoke-virtual {v3, v5}, Landroid/view/View;->setVisibility(I)V

    .line 97
    .line 98
    .line 99
    invoke-virtual {v1}, LFa/c;->j()Lcom/apple/android/music/common/views/Monogram;

    .line 100
    .line 101
    .line 102
    move-result-object v3

    .line 103
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 104
    .line 105
    .line 106
    move-result-object v10

    .line 107
    invoke-virtual {v3, v10}, Lcom/apple/android/music/common/views/Monogram;->setUserName(Ljava/lang/String;)V

    .line 108
    .line 109
    .line 110
    goto :goto_1

    .line 111
    :cond_3
    invoke-virtual {v1}, LFa/c;->h()Landroid/widget/FrameLayout;

    .line 112
    .line 113
    .line 114
    move-result-object v3

    .line 115
    invoke-virtual {v3, v5}, Landroid/view/View;->setVisibility(I)V

    .line 116
    .line 117
    .line 118
    invoke-virtual {v1}, LFa/c;->g()Lcom/apple/android/music/common/CustomImageView;

    .line 119
    .line 120
    .line 121
    move-result-object v3

    .line 122
    invoke-virtual {v3, v5}, Landroid/view/View;->setVisibility(I)V

    .line 123
    .line 124
    .line 125
    invoke-virtual {v1}, LFa/c;->j()Lcom/apple/android/music/common/views/Monogram;

    .line 126
    .line 127
    .line 128
    move-result-object v3

    .line 129
    invoke-virtual {v3, v9}, Landroid/view/View;->setVisibility(I)V

    .line 130
    .line 131
    .line 132
    invoke-virtual {v2, v8}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->toCollectionItemView(Landroid/os/Bundle;)Lcom/apple/android/music/model/CollectionItemView;

    .line 133
    .line 134
    .line 135
    move-result-object v3

    .line 136
    if-eqz v3, :cond_4

    .line 137
    .line 138
    invoke-virtual {v1}, LFa/c;->g()Lcom/apple/android/music/common/CustomImageView;

    .line 139
    .line 140
    .line 141
    move-result-object v10

    .line 142
    invoke-interface {v3}, Lcom/apple/android/music/model/CollectionItemView;->getImageAspectRatio()F

    .line 143
    .line 144
    .line 145
    move-result v11

    .line 146
    invoke-virtual {v10, v11}, Lcom/apple/android/music/common/CustomImageView;->setAspectRatio(F)V

    .line 147
    .line 148
    .line 149
    invoke-interface {v3}, Lcom/apple/android/music/model/CollectionItemView;->getImageAspectRatio()F

    .line 150
    .line 151
    .line 152
    move-result v10

    .line 153
    new-instance v11, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;

    .line 154
    .line 155
    invoke-direct {v11, v3}, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;-><init>(Lcom/apple/android/music/model/CollectionItemView;)V

    .line 156
    .line 157
    .line 158
    invoke-virtual {v11}, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;->getLiveImageUrls()Landroidx/lifecycle/H;

    .line 159
    .line 160
    .line 161
    move-result-object v3

    .line 162
    new-instance v12, Lcom/apple/android/music/common/MLArtworkObserver;

    .line 163
    .line 164
    invoke-virtual {v1}, LFa/c;->g()Lcom/apple/android/music/common/CustomImageView;

    .line 165
    .line 166
    .line 167
    move-result-object v13

    .line 168
    sget-object v14, Lj7/a;->BOUNDED_BOX:Lj7/a;

    .line 169
    .line 170
    invoke-direct {v12, v13, v11, v14}, Lcom/apple/android/music/common/MLArtworkObserver;-><init>(Landroid/widget/ImageView;Lcom/apple/android/music/model/CollectionItemView;Lj7/a;)V

    .line 171
    .line 172
    .line 173
    invoke-virtual {v3, v0, v12}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 174
    .line 175
    .line 176
    invoke-virtual {v11}, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;->notifyInitialImageUrl()V

    .line 177
    .line 178
    .line 179
    goto :goto_2

    .line 180
    :cond_4
    :goto_1
    const/high16 v10, 0x3f800000    # 1.0f

    .line 181
    .line 182
    :goto_2
    invoke-virtual {v1}, LFa/c;->e()Lcom/apple/android/music/common/views/CustomTextView;

    .line 183
    .line 184
    .line 185
    move-result-object v3

    .line 186
    iget-object v11, v0, LFa/f;->W:Ljava/lang/String;

    .line 187
    .line 188
    if-eqz v11, :cond_5

    .line 189
    .line 190
    invoke-static {v11, v5}, Landroid/text/Html;->fromHtml(Ljava/lang/String;I)Landroid/text/Spanned;

    .line 191
    .line 192
    .line 193
    move-result-object v11

    .line 194
    goto :goto_3

    .line 195
    :cond_5
    move-object v11, v8

    .line 196
    :goto_3
    invoke-virtual {v3, v11}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 197
    .line 198
    .line 199
    invoke-virtual {v1}, LFa/c;->e()Lcom/apple/android/music/common/views/CustomTextView;

    .line 200
    .line 201
    .line 202
    move-result-object v3

    .line 203
    iget-object v11, v0, LFa/f;->W:Ljava/lang/String;

    .line 204
    .line 205
    if-eqz v11, :cond_7

    .line 206
    .line 207
    invoke-static {v11}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 208
    .line 209
    .line 210
    move-result v11

    .line 211
    if-eqz v11, :cond_6

    .line 212
    .line 213
    goto :goto_4

    .line 214
    :cond_6
    move v11, v5

    .line 215
    goto :goto_5

    .line 216
    :cond_7
    :goto_4
    move v11, v9

    .line 217
    :goto_5
    invoke-virtual {v3, v11}, Landroid/view/View;->setVisibility(I)V

    .line 218
    .line 219
    .line 220
    invoke-virtual {v1}, LFa/c;->m()Lcom/apple/android/music/common/views/CustomTextView;

    .line 221
    .line 222
    .line 223
    move-result-object v3

    .line 224
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 225
    .line 226
    .line 227
    move-result-object v11

    .line 228
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->isExplicit()Z

    .line 229
    .line 230
    .line 231
    move-result v12

    .line 232
    invoke-static {v3, v11, v12}, Lcom/apple/android/music/utils/i1;->s(Lcom/apple/android/music/common/views/CustomTextView;Ljava/lang/String;Z)V

    .line 233
    .line 234
    .line 235
    invoke-virtual {v1}, LFa/c;->m()Lcom/apple/android/music/common/views/CustomTextView;

    .line 236
    .line 237
    .line 238
    move-result-object v3

    .line 239
    invoke-static {}, LOc/c;->h()Llb/a;

    .line 240
    .line 241
    .line 242
    move-result-object v11

    .line 243
    invoke-virtual {v11}, Llb/a;->f()Lmb/a;

    .line 244
    .line 245
    .line 246
    move-result-object v11

    .line 247
    invoke-virtual {v1}, LFa/c;->m()Lcom/apple/android/music/common/views/CustomTextView;

    .line 248
    .line 249
    .line 250
    move-result-object v12

    .line 251
    invoke-virtual {v12}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 252
    .line 253
    .line 254
    move-result-object v12

    .line 255
    check-cast v11, Lmb/b;

    .line 256
    .line 257
    invoke-virtual {v11, v12}, Lmb/b;->h(Landroid/content/Context;)Z

    .line 258
    .line 259
    .line 260
    move-result v11

    .line 261
    const/4 v12, 0x1

    .line 262
    xor-int/2addr v11, v12

    .line 263
    invoke-static {v3, v2, v11}, Lq8/G0;->s(Landroid/widget/TextView;Lcom/apple/android/music/mediaapi/models/MediaEntity;Z)V

    .line 264
    .line 265
    .line 266
    invoke-virtual {v1}, LFa/c;->m()Lcom/apple/android/music/common/views/CustomTextView;

    .line 267
    .line 268
    .line 269
    move-result-object v3

    .line 270
    iget-boolean v11, v0, LFa/f;->M:Z

    .line 271
    .line 272
    invoke-static {v3, v11}, Lq8/G0;->u(Landroid/widget/TextView;Z)V

    .line 273
    .line 274
    .line 275
    invoke-virtual {v1}, LFa/c;->d()Lcom/apple/android/music/common/views/CustomCheckBox;

    .line 276
    .line 277
    .line 278
    move-result-object v3

    .line 279
    iget-boolean v11, v0, LFa/f;->M:Z

    .line 280
    .line 281
    xor-int/2addr v11, v12

    .line 282
    invoke-virtual {v3, v11}, Landroid/view/View;->setEnabled(Z)V

    .line 283
    .line 284
    .line 285
    invoke-virtual {v1}, LFa/c;->m()Lcom/apple/android/music/common/views/CustomTextView;

    .line 286
    .line 287
    .line 288
    move-result-object v3

    .line 289
    invoke-virtual {v3}, Lq/A;->getText()Ljava/lang/CharSequence;

    .line 290
    .line 291
    .line 292
    move-result-object v3

    .line 293
    if-eqz v3, :cond_9

    .line 294
    .line 295
    invoke-interface {v3}, Ljava/lang/CharSequence;->length()I

    .line 296
    .line 297
    .line 298
    move-result v3

    .line 299
    if-nez v3, :cond_8

    .line 300
    .line 301
    goto :goto_6

    .line 302
    :cond_8
    invoke-virtual {v1}, LFa/c;->m()Lcom/apple/android/music/common/views/CustomTextView;

    .line 303
    .line 304
    .line 305
    move-result-object v3

    .line 306
    invoke-virtual {v3, v5}, Landroid/view/View;->setVisibility(I)V

    .line 307
    .line 308
    .line 309
    goto :goto_7

    .line 310
    :cond_9
    :goto_6
    invoke-virtual {v1}, LFa/c;->m()Lcom/apple/android/music/common/views/CustomTextView;

    .line 311
    .line 312
    .line 313
    move-result-object v3

    .line 314
    invoke-virtual {v3, v4}, Landroid/view/View;->setVisibility(I)V

    .line 315
    .line 316
    .line 317
    :goto_7
    invoke-virtual {v1}, LFa/c;->l()Landroid/widget/TextView;

    .line 318
    .line 319
    .line 320
    move-result-object v3

    .line 321
    invoke-virtual {v3}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 322
    .line 323
    .line 324
    move-result-object v3

    .line 325
    const-string v11, "getContext(...)"

    .line 326
    .line 327
    invoke-static {v3, v11}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 328
    .line 329
    .line 330
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 331
    .line 332
    .line 333
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 334
    .line 335
    .line 336
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 337
    .line 338
    .line 339
    move-result v13

    .line 340
    invoke-static {v13}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 341
    .line 342
    .line 343
    move-result-object v13

    .line 344
    invoke-virtual {v13}, Ljava/lang/Integer;->intValue()I

    .line 345
    .line 346
    .line 347
    move-result v14

    .line 348
    const/4 v15, 0x6

    .line 349
    const-string v8, "getString(...)"

    .line 350
    .line 351
    const/16 v9, 0x1e

    .line 352
    .line 353
    const/16 v5, 0x1b

    .line 354
    .line 355
    const/16 v7, 0xe

    .line 356
    .line 357
    const/4 v6, 0x2

    .line 358
    if-ne v14, v15, :cond_a

    .line 359
    .line 360
    const v13, 0x7f140b3e

    .line 361
    .line 362
    .line 363
    invoke-virtual {v3, v13}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 364
    .line 365
    .line 366
    move-result-object v3

    .line 367
    invoke-static {v3, v8}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 368
    .line 369
    .line 370
    :goto_8
    move-object v8, v3

    .line 371
    goto/16 :goto_9

    .line 372
    .line 373
    :cond_a
    invoke-virtual {v13}, Ljava/lang/Integer;->intValue()I

    .line 374
    .line 375
    .line 376
    move-result v14

    .line 377
    const/4 v15, 0x3

    .line 378
    if-ne v14, v15, :cond_b

    .line 379
    .line 380
    invoke-static {v3, v2}, Lcom/apple/android/music/search/fragments/viewpager/F$a;->c(Landroid/content/Context;Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/lang/String;

    .line 381
    .line 382
    .line 383
    move-result-object v8

    .line 384
    goto/16 :goto_9

    .line 385
    .line 386
    :cond_b
    invoke-virtual {v13}, Ljava/lang/Integer;->intValue()I

    .line 387
    .line 388
    .line 389
    move-result v14

    .line 390
    if-ne v14, v12, :cond_c

    .line 391
    .line 392
    invoke-static {v3, v2}, Lcom/apple/android/music/search/fragments/viewpager/F$a;->j(Landroid/content/Context;Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/lang/String;

    .line 393
    .line 394
    .line 395
    move-result-object v8

    .line 396
    goto/16 :goto_9

    .line 397
    .line 398
    :cond_c
    invoke-virtual {v13}, Ljava/lang/Integer;->intValue()I

    .line 399
    .line 400
    .line 401
    move-result v14

    .line 402
    if-ne v14, v4, :cond_d

    .line 403
    .line 404
    invoke-static {v3, v2}, Lcom/apple/android/music/search/fragments/viewpager/F$a;->g(Landroid/content/Context;Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/lang/String;

    .line 405
    .line 406
    .line 407
    move-result-object v8

    .line 408
    goto/16 :goto_9

    .line 409
    .line 410
    :cond_d
    invoke-virtual {v13}, Ljava/lang/Integer;->intValue()I

    .line 411
    .line 412
    .line 413
    move-result v14

    .line 414
    const/16 v15, 0xb

    .line 415
    .line 416
    if-ne v14, v15, :cond_e

    .line 417
    .line 418
    invoke-static {v3, v2}, Lcom/apple/android/music/search/fragments/viewpager/F$a;->d(Landroid/content/Context;Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/lang/String;

    .line 419
    .line 420
    .line 421
    move-result-object v8

    .line 422
    goto/16 :goto_9

    .line 423
    .line 424
    :cond_e
    invoke-virtual {v13}, Ljava/lang/Integer;->intValue()I

    .line 425
    .line 426
    .line 427
    move-result v14

    .line 428
    const/16 v15, 0xc

    .line 429
    .line 430
    if-ne v14, v15, :cond_f

    .line 431
    .line 432
    invoke-static {v3, v2}, Lcom/apple/android/music/search/fragments/viewpager/F$a;->d(Landroid/content/Context;Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/lang/String;

    .line 433
    .line 434
    .line 435
    move-result-object v8

    .line 436
    goto/16 :goto_9

    .line 437
    .line 438
    :cond_f
    invoke-virtual {v13}, Ljava/lang/Integer;->intValue()I

    .line 439
    .line 440
    .line 441
    move-result v14

    .line 442
    const/16 v15, 0x9

    .line 443
    .line 444
    if-ne v14, v15, :cond_10

    .line 445
    .line 446
    invoke-static {v3, v2}, Lcom/apple/android/music/search/fragments/viewpager/F$a;->k(Landroid/content/Context;Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/lang/String;

    .line 447
    .line 448
    .line 449
    move-result-object v8

    .line 450
    goto/16 :goto_9

    .line 451
    .line 452
    :cond_10
    invoke-virtual {v13}, Ljava/lang/Integer;->intValue()I

    .line 453
    .line 454
    .line 455
    move-result v14

    .line 456
    if-ne v14, v6, :cond_11

    .line 457
    .line 458
    invoke-static {v3, v2}, Lcom/apple/android/music/search/fragments/viewpager/F$a;->m(Landroid/content/Context;Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/lang/String;

    .line 459
    .line 460
    .line 461
    move-result-object v8

    .line 462
    goto/16 :goto_9

    .line 463
    .line 464
    :cond_11
    invoke-virtual {v13}, Ljava/lang/Integer;->intValue()I

    .line 465
    .line 466
    .line 467
    move-result v14

    .line 468
    if-ne v14, v7, :cond_12

    .line 469
    .line 470
    invoke-static {v3, v2}, Lcom/apple/android/music/search/fragments/viewpager/F$a;->l(Landroid/content/Context;Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/lang/String;

    .line 471
    .line 472
    .line 473
    move-result-object v8

    .line 474
    goto/16 :goto_9

    .line 475
    .line 476
    :cond_12
    invoke-virtual {v13}, Ljava/lang/Integer;->intValue()I

    .line 477
    .line 478
    .line 479
    move-result v14

    .line 480
    const/16 v15, 0x21

    .line 481
    .line 482
    if-ne v14, v15, :cond_13

    .line 483
    .line 484
    invoke-static {v3, v2}, Lcom/apple/android/music/search/fragments/viewpager/F$a;->h(Landroid/content/Context;Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/lang/String;

    .line 485
    .line 486
    .line 487
    move-result-object v8

    .line 488
    goto/16 :goto_9

    .line 489
    .line 490
    :cond_13
    invoke-virtual {v13}, Ljava/lang/Integer;->intValue()I

    .line 491
    .line 492
    .line 493
    move-result v14

    .line 494
    if-ne v14, v5, :cond_14

    .line 495
    .line 496
    invoke-static {v3, v2}, Lcom/apple/android/music/search/fragments/viewpager/F$a;->e(Landroid/content/Context;Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/lang/String;

    .line 497
    .line 498
    .line 499
    move-result-object v8

    .line 500
    goto :goto_9

    .line 501
    :cond_14
    invoke-virtual {v13}, Ljava/lang/Integer;->intValue()I

    .line 502
    .line 503
    .line 504
    move-result v14

    .line 505
    if-ne v14, v9, :cond_15

    .line 506
    .line 507
    invoke-static {v3, v2}, Lcom/apple/android/music/search/fragments/viewpager/F$a;->f(Landroid/content/Context;Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/lang/String;

    .line 508
    .line 509
    .line 510
    move-result-object v8

    .line 511
    goto :goto_9

    .line 512
    :cond_15
    invoke-virtual {v13}, Ljava/lang/Integer;->intValue()I

    .line 513
    .line 514
    .line 515
    move-result v14

    .line 516
    const/16 v15, 0xa

    .line 517
    .line 518
    const v7, 0x7f140b3f

    .line 519
    .line 520
    .line 521
    if-ne v14, v15, :cond_16

    .line 522
    .line 523
    invoke-virtual {v3, v7}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 524
    .line 525
    .line 526
    move-result-object v3

    .line 527
    invoke-static {v3, v8}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 528
    .line 529
    .line 530
    goto/16 :goto_8

    .line 531
    .line 532
    :cond_16
    invoke-virtual {v13}, Ljava/lang/Integer;->intValue()I

    .line 533
    .line 534
    .line 535
    move-result v8

    .line 536
    const/16 v14, 0xf

    .line 537
    .line 538
    if-ne v8, v14, :cond_17

    .line 539
    .line 540
    invoke-virtual {v3, v7}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 541
    .line 542
    .line 543
    move-result-object v8

    .line 544
    goto :goto_9

    .line 545
    :cond_17
    invoke-virtual {v13}, Ljava/lang/Integer;->intValue()I

    .line 546
    .line 547
    .line 548
    move-result v7

    .line 549
    const/16 v8, 0x25

    .line 550
    .line 551
    if-ne v7, v8, :cond_18

    .line 552
    .line 553
    invoke-static {v3, v2}, Lcom/apple/android/music/search/fragments/viewpager/F$a;->i(Landroid/content/Context;Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/lang/String;

    .line 554
    .line 555
    .line 556
    move-result-object v8

    .line 557
    goto :goto_9

    .line 558
    :cond_18
    invoke-virtual {v13}, Ljava/lang/Integer;->intValue()I

    .line 559
    .line 560
    .line 561
    move-result v7

    .line 562
    const/4 v8, 0x7

    .line 563
    if-ne v7, v8, :cond_19

    .line 564
    .line 565
    const v7, 0x7f140b40

    .line 566
    .line 567
    .line 568
    invoke-virtual {v3, v7}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 569
    .line 570
    .line 571
    move-result-object v8

    .line 572
    goto :goto_9

    .line 573
    :cond_19
    invoke-virtual {v13}, Ljava/lang/Integer;->intValue()I

    .line 574
    .line 575
    .line 576
    move-result v7

    .line 577
    const/16 v8, 0x2d

    .line 578
    .line 579
    if-ne v7, v8, :cond_1a

    .line 580
    .line 581
    const v7, 0x7f140b47

    .line 582
    .line 583
    .line 584
    invoke-virtual {v3, v7}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 585
    .line 586
    .line 587
    move-result-object v8

    .line 588
    goto :goto_9

    .line 589
    :cond_1a
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 590
    .line 591
    .line 592
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 593
    .line 594
    .line 595
    const/4 v8, 0x0

    .line 596
    :goto_9
    if-eqz v8, :cond_1c

    .line 597
    .line 598
    invoke-virtual {v8}, Ljava/lang/String;->length()I

    .line 599
    .line 600
    .line 601
    move-result v3

    .line 602
    if-nez v3, :cond_1b

    .line 603
    .line 604
    goto :goto_a

    .line 605
    :cond_1b
    invoke-virtual {v1}, LFa/c;->l()Landroid/widget/TextView;

    .line 606
    .line 607
    .line 608
    move-result-object v3

    .line 609
    sget-object v7, Lcom/apple/android/music/utils/i;->a:Lcom/apple/android/music/utils/i;

    .line 610
    .line 611
    const/4 v7, 0x0

    .line 612
    invoke-static {v8, v7}, Landroid/text/Html;->fromHtml(Ljava/lang/String;I)Landroid/text/Spanned;

    .line 613
    .line 614
    .line 615
    move-result-object v8

    .line 616
    invoke-virtual {v3, v8}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 617
    .line 618
    .line 619
    invoke-virtual {v1}, LFa/c;->l()Landroid/widget/TextView;

    .line 620
    .line 621
    .line 622
    move-result-object v3

    .line 623
    invoke-virtual {v3, v7}, Landroid/view/View;->setVisibility(I)V

    .line 624
    .line 625
    .line 626
    goto :goto_b

    .line 627
    :cond_1c
    :goto_a
    invoke-virtual {v1}, LFa/c;->l()Landroid/widget/TextView;

    .line 628
    .line 629
    .line 630
    move-result-object v3

    .line 631
    const/16 v7, 0x8

    .line 632
    .line 633
    invoke-virtual {v3, v7}, Landroid/view/View;->setVisibility(I)V

    .line 634
    .line 635
    .line 636
    :goto_b
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 637
    .line 638
    .line 639
    move-result v3

    .line 640
    if-eq v3, v12, :cond_1d

    .line 641
    .line 642
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 643
    .line 644
    .line 645
    move-result v3

    .line 646
    if-ne v3, v6, :cond_1f

    .line 647
    .line 648
    :cond_1d
    invoke-virtual {v0}, LFa/f;->K()Z

    .line 649
    .line 650
    .line 651
    move-result v3

    .line 652
    if-nez v3, :cond_1f

    .line 653
    .line 654
    invoke-virtual {v1}, LFa/c;->c()Lcom/apple/android/music/download/views/DownloadProgressButton;

    .line 655
    .line 656
    .line 657
    move-result-object v3

    .line 658
    invoke-virtual {v3, v4}, Landroid/view/View;->setVisibility(I)V

    .line 659
    .line 660
    .line 661
    invoke-virtual {v1}, LFa/c;->n()Lcom/apple/android/music/common/views/TintableImageView;

    .line 662
    .line 663
    .line 664
    move-result-object v3

    .line 665
    const/4 v7, 0x0

    .line 666
    invoke-virtual {v3, v7}, Landroid/view/View;->setVisibility(I)V

    .line 667
    .line 668
    .line 669
    sget-object v3, Lcom/apple/android/music/download/controller/a;->a:Lcom/apple/android/music/download/controller/a;

    .line 670
    .line 671
    iget v7, v0, LFa/f;->H:I

    .line 672
    .line 673
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 674
    .line 675
    .line 676
    invoke-static {v7}, Lcom/apple/android/music/download/controller/a;->h(I)I

    .line 677
    .line 678
    .line 679
    move-result v3

    .line 680
    if-eqz v3, :cond_1e

    .line 681
    .line 682
    invoke-virtual {v1}, LFa/c;->n()Lcom/apple/android/music/common/views/TintableImageView;

    .line 683
    .line 684
    .line 685
    move-result-object v7

    .line 686
    invoke-virtual {v7}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 687
    .line 688
    .line 689
    move-result-object v7

    .line 690
    invoke-virtual {v7, v3}, Landroid/content/Context;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    .line 691
    .line 692
    .line 693
    move-result-object v3

    .line 694
    invoke-virtual {v1}, LFa/c;->n()Lcom/apple/android/music/common/views/TintableImageView;

    .line 695
    .line 696
    .line 697
    move-result-object v7

    .line 698
    invoke-virtual {v7, v3}, Lq/o;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 699
    .line 700
    .line 701
    invoke-virtual {v1}, LFa/c;->n()Lcom/apple/android/music/common/views/TintableImageView;

    .line 702
    .line 703
    .line 704
    move-result-object v3

    .line 705
    sget-object v7, LL7/b;->a:LL7/b;

    .line 706
    .line 707
    invoke-virtual {v1}, LFa/c;->n()Lcom/apple/android/music/common/views/TintableImageView;

    .line 708
    .line 709
    .line 710
    move-result-object v8

    .line 711
    invoke-virtual {v8}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 712
    .line 713
    .line 714
    move-result-object v8

    .line 715
    invoke-static {v8, v11}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 716
    .line 717
    .line 718
    iget v11, v0, LFa/f;->H:I

    .line 719
    .line 720
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 721
    .line 722
    .line 723
    invoke-static {v8, v11}, LL7/b;->a(Landroid/content/Context;I)Ljava/lang/String;

    .line 724
    .line 725
    .line 726
    move-result-object v7

    .line 727
    invoke-virtual {v3, v7}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 728
    .line 729
    .line 730
    invoke-virtual {v1}, LFa/c;->n()Lcom/apple/android/music/common/views/TintableImageView;

    .line 731
    .line 732
    .line 733
    move-result-object v3

    .line 734
    invoke-static {v3}, LL7/b;->b(Landroid/widget/ImageView;)V

    .line 735
    .line 736
    .line 737
    goto :goto_c

    .line 738
    :cond_1e
    invoke-virtual {v1}, LFa/c;->n()Lcom/apple/android/music/common/views/TintableImageView;

    .line 739
    .line 740
    .line 741
    move-result-object v3

    .line 742
    invoke-virtual {v3, v4}, Landroid/view/View;->setVisibility(I)V

    .line 743
    .line 744
    .line 745
    goto :goto_c

    .line 746
    :cond_1f
    invoke-virtual {v1}, LFa/c;->n()Lcom/apple/android/music/common/views/TintableImageView;

    .line 747
    .line 748
    .line 749
    move-result-object v3

    .line 750
    const/16 v7, 0x8

    .line 751
    .line 752
    invoke-virtual {v3, v7}, Landroid/view/View;->setVisibility(I)V

    .line 753
    .line 754
    .line 755
    :goto_c
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 756
    .line 757
    .line 758
    move-result v3

    .line 759
    if-eq v3, v12, :cond_20

    .line 760
    .line 761
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 762
    .line 763
    .line 764
    move-result v3

    .line 765
    if-ne v3, v6, :cond_21

    .line 766
    .line 767
    :cond_20
    invoke-virtual {v0}, LFa/f;->K()Z

    .line 768
    .line 769
    .line 770
    move-result v3

    .line 771
    if-eqz v3, :cond_21

    .line 772
    .line 773
    iget-boolean v3, v0, LFa/f;->M:Z

    .line 774
    .line 775
    if-nez v3, :cond_21

    .line 776
    .line 777
    invoke-virtual {v1}, LFa/c;->d()Lcom/apple/android/music/common/views/CustomCheckBox;

    .line 778
    .line 779
    .line 780
    move-result-object v3

    .line 781
    const/4 v7, 0x0

    .line 782
    invoke-virtual {v3, v7}, Landroid/view/View;->setVisibility(I)V

    .line 783
    .line 784
    .line 785
    invoke-virtual {v1}, LFa/c;->d()Lcom/apple/android/music/common/views/CustomCheckBox;

    .line 786
    .line 787
    .line 788
    move-result-object v3

    .line 789
    invoke-virtual {v0}, LFa/f;->N()Z

    .line 790
    .line 791
    .line 792
    move-result v7

    .line 793
    invoke-virtual {v3, v7}, Lcom/apple/android/music/common/views/CustomCheckBox;->setChecked(Z)V

    .line 794
    .line 795
    .line 796
    goto :goto_d

    .line 797
    :cond_21
    invoke-virtual {v1}, LFa/c;->d()Lcom/apple/android/music/common/views/CustomCheckBox;

    .line 798
    .line 799
    .line 800
    move-result-object v3

    .line 801
    const/16 v7, 0x8

    .line 802
    .line 803
    invoke-virtual {v3, v7}, Landroid/view/View;->setVisibility(I)V

    .line 804
    .line 805
    .line 806
    :goto_d
    invoke-virtual {v0}, LFa/f;->K()Z

    .line 807
    .line 808
    .line 809
    move-result v3

    .line 810
    if-nez v3, :cond_22

    .line 811
    .line 812
    iget v3, v0, LFa/f;->H:I

    .line 813
    .line 814
    if-ne v3, v6, :cond_22

    .line 815
    .line 816
    iget v3, v0, LFa/f;->T:F

    .line 817
    .line 818
    float-to-double v7, v3

    .line 819
    const-wide/16 v13, 0x0

    .line 820
    .line 821
    cmpl-double v3, v7, v13

    .line 822
    .line 823
    if-lez v3, :cond_22

    .line 824
    .line 825
    invoke-virtual {v1}, LFa/c;->n()Lcom/apple/android/music/common/views/TintableImageView;

    .line 826
    .line 827
    .line 828
    move-result-object v3

    .line 829
    invoke-virtual {v3, v4}, Landroid/view/View;->setVisibility(I)V

    .line 830
    .line 831
    .line 832
    invoke-virtual {v1}, LFa/c;->c()Lcom/apple/android/music/download/views/DownloadProgressButton;

    .line 833
    .line 834
    .line 835
    move-result-object v3

    .line 836
    const/4 v7, 0x0

    .line 837
    invoke-virtual {v3, v7}, Landroid/view/View;->setVisibility(I)V

    .line 838
    .line 839
    .line 840
    invoke-virtual {v1}, LFa/c;->c()Lcom/apple/android/music/download/views/DownloadProgressButton;

    .line 841
    .line 842
    .line 843
    move-result-object v3

    .line 844
    iget v4, v0, LFa/f;->T:F

    .line 845
    .line 846
    invoke-virtual {v3, v4}, Lcom/apple/android/music/download/views/DownloadProgressButton;->setDownloadProgress(F)V

    .line 847
    .line 848
    .line 849
    invoke-virtual {v1}, LFa/c;->c()Lcom/apple/android/music/download/views/DownloadProgressButton;

    .line 850
    .line 851
    .line 852
    move-result-object v3

    .line 853
    invoke-virtual {v1}, LFa/c;->c()Lcom/apple/android/music/download/views/DownloadProgressButton;

    .line 854
    .line 855
    .line 856
    move-result-object v4

    .line 857
    invoke-virtual {v4}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 858
    .line 859
    .line 860
    move-result-object v4

    .line 861
    iget v7, v0, LFa/f;->T:F

    .line 862
    .line 863
    invoke-static {v7, v4}, Lcom/apple/android/music/common/TrackActionButton;->i(FLandroid/content/Context;)Ljava/lang/String;

    .line 864
    .line 865
    .line 866
    move-result-object v4

    .line 867
    invoke-virtual {v3, v4}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 868
    .line 869
    .line 870
    goto :goto_e

    .line 871
    :cond_22
    invoke-virtual {v1}, LFa/c;->c()Lcom/apple/android/music/download/views/DownloadProgressButton;

    .line 872
    .line 873
    .line 874
    move-result-object v3

    .line 875
    const/16 v7, 0x8

    .line 876
    .line 877
    invoke-virtual {v3, v7}, Landroid/view/View;->setVisibility(I)V

    .line 878
    .line 879
    .line 880
    :goto_e
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 881
    .line 882
    .line 883
    move-result v3

    .line 884
    if-eq v3, v12, :cond_23

    .line 885
    .line 886
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 887
    .line 888
    .line 889
    move-result v3

    .line 890
    if-eq v3, v6, :cond_23

    .line 891
    .line 892
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 893
    .line 894
    .line 895
    move-result v3

    .line 896
    if-eq v3, v9, :cond_23

    .line 897
    .line 898
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 899
    .line 900
    .line 901
    move-result v3

    .line 902
    if-eq v3, v5, :cond_23

    .line 903
    .line 904
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 905
    .line 906
    .line 907
    move-result v2

    .line 908
    const/16 v3, 0xe

    .line 909
    .line 910
    if-ne v2, v3, :cond_24

    .line 911
    .line 912
    :cond_23
    invoke-virtual {v0}, LFa/f;->K()Z

    .line 913
    .line 914
    .line 915
    move-result v2

    .line 916
    if-nez v2, :cond_24

    .line 917
    .line 918
    invoke-virtual {v1}, LFa/c;->i()Landroid/widget/ImageView;

    .line 919
    .line 920
    .line 921
    move-result-object v2

    .line 922
    const/4 v7, 0x0

    .line 923
    invoke-virtual {v2, v7}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 924
    .line 925
    .line 926
    goto :goto_f

    .line 927
    :cond_24
    invoke-virtual {v1}, LFa/c;->i()Landroid/widget/ImageView;

    .line 928
    .line 929
    .line 930
    move-result-object v2

    .line 931
    const/16 v7, 0x8

    .line 932
    .line 933
    invoke-virtual {v2, v7}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 934
    .line 935
    .line 936
    :goto_f
    invoke-virtual {v0}, LFa/f;->M()Z

    .line 937
    .line 938
    .line 939
    move-result v0

    .line 940
    invoke-virtual {v1, v10, v0}, LFa/c;->b(FZ)V

    .line 941
    .line 942
    .line 943
    return-void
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
    invoke-virtual {p0, p1}, LFa/f;->J(LFa/c;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final l()I
    .locals 0

    .line 1
    const p0, 0x7f0d0717

    .line 2
    .line 3
    .line 4
    return p0
.end method
