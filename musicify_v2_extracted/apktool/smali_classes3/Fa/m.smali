.class public abstract LFa/m;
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

.field public Q:F

.field public T:Z

.field public U:Z

.field public V:Z

.field public x:Lcom/apple/android/music/mediaapi/models/MediaEntity;

.field public y:Ljava/lang/String;


# virtual methods
.method public final bridge synthetic C(Lcom/airbnb/epoxy/u;)V
    .locals 0

    .line 1
    check-cast p1, LFa/c;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LFa/m;->J(LFa/c;)V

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
    iget-object v2, v0, LFa/m;->x:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 14
    .line 15
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 16
    .line 17
    .line 18
    move-result-object v3

    .line 19
    if-eqz v3, :cond_0

    .line 20
    .line 21
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getArtwork()Lcom/apple/android/music/mediaapi/models/internals/Artwork;

    .line 22
    .line 23
    .line 24
    move-result-object v3

    .line 25
    if-eqz v3, :cond_0

    .line 26
    .line 27
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->getBgColor()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v3

    .line 31
    if-eqz v3, :cond_0

    .line 32
    .line 33
    invoke-virtual {v1}, LFa/c;->g()Lcom/apple/android/music/common/CustomImageView;

    .line 34
    .line 35
    .line 36
    move-result-object v4

    .line 37
    invoke-virtual {v4, v3}, Lcom/apple/android/music/common/CustomImageView;->setBackgroundColor(Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    :cond_0
    invoke-virtual {v0}, LFa/m;->L()Z

    .line 41
    .line 42
    .line 43
    move-result v3

    .line 44
    const/4 v4, 0x4

    .line 45
    const/4 v5, 0x0

    .line 46
    if-eqz v3, :cond_1

    .line 47
    .line 48
    invoke-virtual {v1}, LFa/c;->f()Landroid/widget/ImageView;

    .line 49
    .line 50
    .line 51
    move-result-object v3

    .line 52
    invoke-virtual {v3, v5}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 53
    .line 54
    .line 55
    goto :goto_0

    .line 56
    :cond_1
    invoke-virtual {v1}, LFa/c;->f()Landroid/widget/ImageView;

    .line 57
    .line 58
    .line 59
    move-result-object v3

    .line 60
    invoke-virtual {v3, v4}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 61
    .line 62
    .line 63
    :goto_0
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 64
    .line 65
    .line 66
    move-result v3

    .line 67
    const/4 v6, 0x0

    .line 68
    const/16 v7, 0x25

    .line 69
    .line 70
    const/4 v8, 0x7

    .line 71
    const/16 v9, 0x8

    .line 72
    .line 73
    if-ne v3, v8, :cond_2

    .line 74
    .line 75
    invoke-virtual {v1}, LFa/c;->h()Landroid/widget/FrameLayout;

    .line 76
    .line 77
    .line 78
    move-result-object v3

    .line 79
    invoke-virtual {v3, v9}, Landroid/view/View;->setVisibility(I)V

    .line 80
    .line 81
    .line 82
    goto :goto_1

    .line 83
    :cond_2
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 84
    .line 85
    .line 86
    move-result v3

    .line 87
    if-ne v3, v7, :cond_4

    .line 88
    .line 89
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getImageUrl()Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    move-result-object v3

    .line 93
    if-eqz v3, :cond_3

    .line 94
    .line 95
    invoke-static {v3}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 96
    .line 97
    .line 98
    move-result v3

    .line 99
    if-eqz v3, :cond_4

    .line 100
    .line 101
    :cond_3
    invoke-virtual {v1}, LFa/c;->g()Lcom/apple/android/music/common/CustomImageView;

    .line 102
    .line 103
    .line 104
    move-result-object v3

    .line 105
    invoke-virtual {v3, v9}, Landroid/view/View;->setVisibility(I)V

    .line 106
    .line 107
    .line 108
    invoke-virtual {v1}, LFa/c;->j()Lcom/apple/android/music/common/views/Monogram;

    .line 109
    .line 110
    .line 111
    move-result-object v3

    .line 112
    invoke-virtual {v3, v5}, Landroid/view/View;->setVisibility(I)V

    .line 113
    .line 114
    .line 115
    invoke-virtual {v1}, LFa/c;->j()Lcom/apple/android/music/common/views/Monogram;

    .line 116
    .line 117
    .line 118
    move-result-object v3

    .line 119
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 120
    .line 121
    .line 122
    move-result-object v10

    .line 123
    invoke-virtual {v3, v10}, Lcom/apple/android/music/common/views/Monogram;->setUserName(Ljava/lang/String;)V

    .line 124
    .line 125
    .line 126
    goto :goto_1

    .line 127
    :cond_4
    invoke-virtual {v1}, LFa/c;->h()Landroid/widget/FrameLayout;

    .line 128
    .line 129
    .line 130
    move-result-object v3

    .line 131
    invoke-virtual {v3, v5}, Landroid/view/View;->setVisibility(I)V

    .line 132
    .line 133
    .line 134
    invoke-virtual {v1}, LFa/c;->g()Lcom/apple/android/music/common/CustomImageView;

    .line 135
    .line 136
    .line 137
    move-result-object v3

    .line 138
    invoke-virtual {v3, v5}, Landroid/view/View;->setVisibility(I)V

    .line 139
    .line 140
    .line 141
    invoke-virtual {v1}, LFa/c;->j()Lcom/apple/android/music/common/views/Monogram;

    .line 142
    .line 143
    .line 144
    move-result-object v3

    .line 145
    invoke-virtual {v3, v9}, Landroid/view/View;->setVisibility(I)V

    .line 146
    .line 147
    .line 148
    invoke-virtual {v2, v6}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->toCollectionItemView(Landroid/os/Bundle;)Lcom/apple/android/music/model/CollectionItemView;

    .line 149
    .line 150
    .line 151
    move-result-object v3

    .line 152
    if-eqz v3, :cond_5

    .line 153
    .line 154
    invoke-virtual {v1}, LFa/c;->g()Lcom/apple/android/music/common/CustomImageView;

    .line 155
    .line 156
    .line 157
    move-result-object v10

    .line 158
    invoke-interface {v3}, Lcom/apple/android/music/model/CollectionItemView;->getImageAspectRatio()F

    .line 159
    .line 160
    .line 161
    move-result v11

    .line 162
    invoke-virtual {v10, v11}, Lcom/apple/android/music/common/CustomImageView;->setAspectRatio(F)V

    .line 163
    .line 164
    .line 165
    invoke-interface {v3}, Lcom/apple/android/music/model/CollectionItemView;->getImageAspectRatio()F

    .line 166
    .line 167
    .line 168
    move-result v10

    .line 169
    new-instance v11, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;

    .line 170
    .line 171
    invoke-direct {v11, v3}, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;-><init>(Lcom/apple/android/music/model/CollectionItemView;)V

    .line 172
    .line 173
    .line 174
    invoke-virtual {v11}, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;->getLiveImageUrls()Landroidx/lifecycle/H;

    .line 175
    .line 176
    .line 177
    move-result-object v3

    .line 178
    new-instance v12, Lcom/apple/android/music/common/MLArtworkObserver;

    .line 179
    .line 180
    invoke-virtual {v1}, LFa/c;->g()Lcom/apple/android/music/common/CustomImageView;

    .line 181
    .line 182
    .line 183
    move-result-object v13

    .line 184
    sget-object v14, Lj7/a;->CONSTRAINED_WIDTH:Lj7/a;

    .line 185
    .line 186
    invoke-direct {v12, v13, v11, v14}, Lcom/apple/android/music/common/MLArtworkObserver;-><init>(Landroid/widget/ImageView;Lcom/apple/android/music/model/CollectionItemView;Lj7/a;)V

    .line 187
    .line 188
    .line 189
    invoke-virtual {v3, v0, v12}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 190
    .line 191
    .line 192
    invoke-virtual {v11}, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;->notifyInitialImageUrl()V

    .line 193
    .line 194
    .line 195
    goto :goto_2

    .line 196
    :cond_5
    :goto_1
    const/high16 v10, 0x3f800000    # 1.0f

    .line 197
    .line 198
    :goto_2
    invoke-virtual {v1}, LFa/c;->e()Lcom/apple/android/music/common/views/CustomTextView;

    .line 199
    .line 200
    .line 201
    move-result-object v3

    .line 202
    invoke-virtual {v3}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 203
    .line 204
    .line 205
    move-result-object v3

    .line 206
    const-string v11, "getContext(...)"

    .line 207
    .line 208
    invoke-static {v3, v11}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 209
    .line 210
    .line 211
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 212
    .line 213
    .line 214
    move-result-object v12

    .line 215
    if-eqz v12, :cond_6

    .line 216
    .line 217
    invoke-virtual {v12}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getAirTime()Lcom/apple/android/music/mediaapi/models/internals/AirTime;

    .line 218
    .line 219
    .line 220
    move-result-object v12

    .line 221
    if-eqz v12, :cond_6

    .line 222
    .line 223
    invoke-virtual {v12}, Lcom/apple/android/music/mediaapi/models/internals/AirTime;->getStartTime()Ljava/util/Date;

    .line 224
    .line 225
    .line 226
    move-result-object v12

    .line 227
    goto :goto_3

    .line 228
    :cond_6
    move-object v12, v6

    .line 229
    :goto_3
    if-eqz v12, :cond_7

    .line 230
    .line 231
    sget-object v13, Lcom/apple/android/music/utils/J$a;->MONTH_DAY_YEAR:Lcom/apple/android/music/utils/J$a;

    .line 232
    .line 233
    invoke-static {v3, v12, v13, v6}, Lcom/apple/android/music/utils/J;->s(Landroid/content/Context;Ljava/util/Date;Lcom/apple/android/music/utils/J$a;Ljava/time/ZoneId;)Ljava/lang/String;

    .line 234
    .line 235
    .line 236
    move-result-object v3

    .line 237
    sget-object v12, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 238
    .line 239
    invoke-virtual {v3, v12}, Ljava/lang/String;->toUpperCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 240
    .line 241
    .line 242
    move-result-object v3

    .line 243
    const-string v12, "toUpperCase(...)"

    .line 244
    .line 245
    invoke-static {v3, v12}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 246
    .line 247
    .line 248
    goto :goto_4

    .line 249
    :cond_7
    move-object v3, v6

    .line 250
    :goto_4
    if-eqz v3, :cond_9

    .line 251
    .line 252
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    .line 253
    .line 254
    .line 255
    move-result v12

    .line 256
    if-nez v12, :cond_8

    .line 257
    .line 258
    goto :goto_5

    .line 259
    :cond_8
    invoke-virtual {v1}, LFa/c;->e()Lcom/apple/android/music/common/views/CustomTextView;

    .line 260
    .line 261
    .line 262
    move-result-object v12

    .line 263
    sget-object v13, Lcom/apple/android/music/utils/i;->a:Lcom/apple/android/music/utils/i;

    .line 264
    .line 265
    invoke-static {v3, v5}, Landroid/text/Html;->fromHtml(Ljava/lang/String;I)Landroid/text/Spanned;

    .line 266
    .line 267
    .line 268
    move-result-object v3

    .line 269
    invoke-virtual {v12, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 270
    .line 271
    .line 272
    invoke-virtual {v1}, LFa/c;->e()Lcom/apple/android/music/common/views/CustomTextView;

    .line 273
    .line 274
    .line 275
    move-result-object v3

    .line 276
    invoke-virtual {v3, v5}, Landroid/view/View;->setVisibility(I)V

    .line 277
    .line 278
    .line 279
    goto :goto_6

    .line 280
    :cond_9
    :goto_5
    invoke-virtual {v1}, LFa/c;->e()Lcom/apple/android/music/common/views/CustomTextView;

    .line 281
    .line 282
    .line 283
    move-result-object v3

    .line 284
    invoke-virtual {v3, v9}, Landroid/view/View;->setVisibility(I)V

    .line 285
    .line 286
    .line 287
    :goto_6
    invoke-virtual {v1}, LFa/c;->m()Lcom/apple/android/music/common/views/CustomTextView;

    .line 288
    .line 289
    .line 290
    move-result-object v3

    .line 291
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 292
    .line 293
    .line 294
    move-result-object v12

    .line 295
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->isExplicit()Z

    .line 296
    .line 297
    .line 298
    move-result v13

    .line 299
    invoke-static {v3, v12, v13}, Lcom/apple/android/music/utils/i1;->s(Lcom/apple/android/music/common/views/CustomTextView;Ljava/lang/String;Z)V

    .line 300
    .line 301
    .line 302
    invoke-virtual {v1}, LFa/c;->m()Lcom/apple/android/music/common/views/CustomTextView;

    .line 303
    .line 304
    .line 305
    move-result-object v3

    .line 306
    invoke-static {}, Lgc/d;->d()Lgc/d;

    .line 307
    .line 308
    .line 309
    move-result-object v12

    .line 310
    invoke-virtual {v1}, LFa/c;->m()Lcom/apple/android/music/common/views/CustomTextView;

    .line 311
    .line 312
    .line 313
    move-result-object v13

    .line 314
    invoke-virtual {v13}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 315
    .line 316
    .line 317
    move-result-object v13

    .line 318
    invoke-virtual {v12}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 319
    .line 320
    .line 321
    invoke-static {v13}, Lgc/d;->c(Landroid/content/Context;)Z

    .line 322
    .line 323
    .line 324
    move-result v12

    .line 325
    const/4 v13, 0x1

    .line 326
    xor-int/2addr v12, v13

    .line 327
    invoke-static {v3, v2, v12}, Lq8/G0;->s(Landroid/widget/TextView;Lcom/apple/android/music/mediaapi/models/MediaEntity;Z)V

    .line 328
    .line 329
    .line 330
    iget-boolean v3, v0, LFa/m;->U:Z

    .line 331
    .line 332
    if-eqz v3, :cond_a

    .line 333
    .line 334
    invoke-virtual {v1}, LFa/c;->m()Lcom/apple/android/music/common/views/CustomTextView;

    .line 335
    .line 336
    .line 337
    move-result-object v3

    .line 338
    invoke-virtual {v3}, Landroid/widget/TextView;->getCurrentTextColor()I

    .line 339
    .line 340
    .line 341
    move-result v3

    .line 342
    const v12, 0xffffff

    .line 343
    .line 344
    .line 345
    and-int/2addr v3, v12

    .line 346
    const/high16 v12, 0x7f000000

    .line 347
    .line 348
    or-int/2addr v3, v12

    .line 349
    invoke-virtual {v1}, LFa/c;->m()Lcom/apple/android/music/common/views/CustomTextView;

    .line 350
    .line 351
    .line 352
    move-result-object v12

    .line 353
    invoke-virtual {v12, v3}, Landroid/widget/TextView;->setTextColor(I)V

    .line 354
    .line 355
    .line 356
    invoke-virtual {v1}, LFa/c;->d()Lcom/apple/android/music/common/views/CustomCheckBox;

    .line 357
    .line 358
    .line 359
    move-result-object v3

    .line 360
    invoke-virtual {v3, v5}, Landroid/view/View;->setEnabled(Z)V

    .line 361
    .line 362
    .line 363
    goto :goto_7

    .line 364
    :cond_a
    invoke-virtual {v1}, LFa/c;->d()Lcom/apple/android/music/common/views/CustomCheckBox;

    .line 365
    .line 366
    .line 367
    move-result-object v3

    .line 368
    invoke-virtual {v3, v13}, Landroid/view/View;->setEnabled(Z)V

    .line 369
    .line 370
    .line 371
    :goto_7
    invoke-virtual {v1}, LFa/c;->l()Landroid/widget/TextView;

    .line 372
    .line 373
    .line 374
    move-result-object v3

    .line 375
    invoke-virtual {v3}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 376
    .line 377
    .line 378
    move-result-object v3

    .line 379
    invoke-static {v3, v11}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 380
    .line 381
    .line 382
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 383
    .line 384
    .line 385
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 386
    .line 387
    .line 388
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 389
    .line 390
    .line 391
    move-result v12

    .line 392
    invoke-static {v12}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 393
    .line 394
    .line 395
    move-result-object v12

    .line 396
    invoke-virtual {v12}, Ljava/lang/Integer;->intValue()I

    .line 397
    .line 398
    .line 399
    move-result v14

    .line 400
    const/4 v15, 0x6

    .line 401
    const/16 v6, 0x1e

    .line 402
    .line 403
    const/16 v9, 0x1b

    .line 404
    .line 405
    const/16 v8, 0xe

    .line 406
    .line 407
    const/4 v7, 0x2

    .line 408
    if-ne v14, v15, :cond_c

    .line 409
    .line 410
    :cond_b
    :goto_8
    const/4 v3, 0x0

    .line 411
    goto/16 :goto_19

    .line 412
    .line 413
    :cond_c
    invoke-virtual {v12}, Ljava/lang/Integer;->intValue()I

    .line 414
    .line 415
    .line 416
    move-result v14

    .line 417
    const/4 v15, 0x3

    .line 418
    if-ne v14, v15, :cond_11

    .line 419
    .line 420
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 421
    .line 422
    .line 423
    move-result-object v12

    .line 424
    if-eqz v12, :cond_d

    .line 425
    .line 426
    invoke-virtual {v12}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getReleaseDate()Ljava/util/Date;

    .line 427
    .line 428
    .line 429
    move-result-object v12

    .line 430
    goto :goto_9

    .line 431
    :cond_d
    const/4 v12, 0x0

    .line 432
    :goto_9
    if-eqz v12, :cond_e

    .line 433
    .line 434
    invoke-static {}, Ljava/util/Calendar;->getInstance()Ljava/util/Calendar;

    .line 435
    .line 436
    .line 437
    move-result-object v14

    .line 438
    invoke-virtual {v14, v12}, Ljava/util/Calendar;->setTime(Ljava/util/Date;)V

    .line 439
    .line 440
    .line 441
    invoke-virtual {v14, v13}, Ljava/util/Calendar;->get(I)I

    .line 442
    .line 443
    .line 444
    move-result v12

    .line 445
    goto :goto_a

    .line 446
    :cond_e
    move v12, v5

    .line 447
    :goto_a
    if-nez v12, :cond_f

    .line 448
    .line 449
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 450
    .line 451
    .line 452
    move-result-object v3

    .line 453
    if-eqz v3, :cond_b

    .line 454
    .line 455
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getArtistName()Ljava/lang/String;

    .line 456
    .line 457
    .line 458
    move-result-object v3

    .line 459
    goto/16 :goto_19

    .line 460
    .line 461
    :cond_f
    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    .line 462
    .line 463
    .line 464
    move-result-object v14

    .line 465
    invoke-static {v14}, Ljava/text/NumberFormat;->getInstance(Ljava/util/Locale;)Ljava/text/NumberFormat;

    .line 466
    .line 467
    .line 468
    move-result-object v14

    .line 469
    invoke-virtual {v14, v5}, Ljava/text/NumberFormat;->setGroupingUsed(Z)V

    .line 470
    .line 471
    .line 472
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 473
    .line 474
    .line 475
    move-result-object v15

    .line 476
    if-eqz v15, :cond_10

    .line 477
    .line 478
    invoke-virtual {v15}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getArtistName()Ljava/lang/String;

    .line 479
    .line 480
    .line 481
    move-result-object v15

    .line 482
    goto :goto_b

    .line 483
    :cond_10
    const/4 v15, 0x0

    .line 484
    :goto_b
    invoke-static {v12}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 485
    .line 486
    .line 487
    move-result-object v12

    .line 488
    invoke-virtual {v14, v12}, Ljava/text/Format;->format(Ljava/lang/Object;)Ljava/lang/String;

    .line 489
    .line 490
    .line 491
    move-result-object v12

    .line 492
    invoke-virtual {v12}, Ljava/lang/String;->toString()Ljava/lang/String;

    .line 493
    .line 494
    .line 495
    move-result-object v12

    .line 496
    filled-new-array {v15, v12}, [Ljava/lang/Object;

    .line 497
    .line 498
    .line 499
    move-result-object v12

    .line 500
    const v14, 0x7f140832

    .line 501
    .line 502
    .line 503
    invoke-virtual {v3, v14, v12}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 504
    .line 505
    .line 506
    move-result-object v3

    .line 507
    goto/16 :goto_19

    .line 508
    .line 509
    :cond_11
    invoke-virtual {v12}, Ljava/lang/Integer;->intValue()I

    .line 510
    .line 511
    .line 512
    move-result v14

    .line 513
    if-ne v14, v13, :cond_12

    .line 514
    .line 515
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 516
    .line 517
    .line 518
    move-result-object v3

    .line 519
    if-eqz v3, :cond_b

    .line 520
    .line 521
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getArtistName()Ljava/lang/String;

    .line 522
    .line 523
    .line 524
    move-result-object v3

    .line 525
    goto/16 :goto_19

    .line 526
    .line 527
    :cond_12
    invoke-virtual {v12}, Ljava/lang/Integer;->intValue()I

    .line 528
    .line 529
    .line 530
    move-result v14

    .line 531
    const-string v15, "@"

    .line 532
    .line 533
    if-ne v14, v4, :cond_17

    .line 534
    .line 535
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 536
    .line 537
    .line 538
    move-result-object v3

    .line 539
    if-eqz v3, :cond_13

    .line 540
    .line 541
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getPlaylistType()Ljava/lang/String;

    .line 542
    .line 543
    .line 544
    move-result-object v3

    .line 545
    goto :goto_c

    .line 546
    :cond_13
    const/4 v3, 0x0

    .line 547
    :goto_c
    const-string v12, "user-shared"

    .line 548
    .line 549
    invoke-static {v3, v12}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 550
    .line 551
    .line 552
    move-result v3

    .line 553
    if-eqz v3, :cond_16

    .line 554
    .line 555
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 556
    .line 557
    .line 558
    move-result-object v3

    .line 559
    if-eqz v3, :cond_14

    .line 560
    .line 561
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getCuratorSocialHandle()Ljava/lang/String;

    .line 562
    .line 563
    .line 564
    move-result-object v3

    .line 565
    goto :goto_d

    .line 566
    :cond_14
    const/4 v3, 0x0

    .line 567
    :goto_d
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 568
    .line 569
    .line 570
    move-result-object v12

    .line 571
    if-eqz v12, :cond_15

    .line 572
    .line 573
    invoke-virtual {v12}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getCuratorName()Ljava/lang/String;

    .line 574
    .line 575
    .line 576
    move-result-object v12

    .line 577
    goto :goto_e

    .line 578
    :cond_15
    const/4 v12, 0x0

    .line 579
    :goto_e
    const-string v14, "("

    .line 580
    .line 581
    const-string v4, ")"

    .line 582
    .line 583
    invoke-static {v15, v3, v14, v12, v4}, LJ3/j;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 584
    .line 585
    .line 586
    move-result-object v3

    .line 587
    goto/16 :goto_19

    .line 588
    .line 589
    :cond_16
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 590
    .line 591
    .line 592
    move-result-object v3

    .line 593
    if-eqz v3, :cond_b

    .line 594
    .line 595
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getCuratorName()Ljava/lang/String;

    .line 596
    .line 597
    .line 598
    move-result-object v3

    .line 599
    goto/16 :goto_19

    .line 600
    .line 601
    :cond_17
    invoke-virtual {v12}, Ljava/lang/Integer;->intValue()I

    .line 602
    .line 603
    .line 604
    move-result v4

    .line 605
    const/16 v14, 0xb

    .line 606
    .line 607
    if-ne v4, v14, :cond_18

    .line 608
    .line 609
    invoke-static {v3, v2}, Lcom/apple/android/music/search/fragments/viewpager/F$a;->d(Landroid/content/Context;Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/lang/String;

    .line 610
    .line 611
    .line 612
    move-result-object v3

    .line 613
    goto/16 :goto_19

    .line 614
    .line 615
    :cond_18
    invoke-virtual {v12}, Ljava/lang/Integer;->intValue()I

    .line 616
    .line 617
    .line 618
    move-result v4

    .line 619
    const/16 v14, 0xc

    .line 620
    .line 621
    if-ne v4, v14, :cond_19

    .line 622
    .line 623
    invoke-static {v3, v2}, Lcom/apple/android/music/search/fragments/viewpager/F$a;->d(Landroid/content/Context;Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/lang/String;

    .line 624
    .line 625
    .line 626
    move-result-object v3

    .line 627
    goto/16 :goto_19

    .line 628
    .line 629
    :cond_19
    invoke-virtual {v12}, Ljava/lang/Integer;->intValue()I

    .line 630
    .line 631
    .line 632
    move-result v4

    .line 633
    const/16 v14, 0x9

    .line 634
    .line 635
    if-ne v4, v14, :cond_26

    .line 636
    .line 637
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 638
    .line 639
    .line 640
    move-result-object v3

    .line 641
    if-eqz v3, :cond_1a

    .line 642
    .line 643
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getStreamingRadioSubType()Ljava/lang/String;

    .line 644
    .line 645
    .line 646
    move-result-object v3

    .line 647
    goto :goto_f

    .line 648
    :cond_1a
    const/4 v3, 0x0

    .line 649
    :goto_f
    const-string v4, "Episode"

    .line 650
    .line 651
    invoke-static {v3, v4}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 652
    .line 653
    .line 654
    move-result v3

    .line 655
    if-eqz v3, :cond_1b

    .line 656
    .line 657
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 658
    .line 659
    .line 660
    move-result-object v3

    .line 661
    if-eqz v3, :cond_b

    .line 662
    .line 663
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getEditorialNotes()Lcom/apple/android/music/mediaapi/models/internals/EditorialNotes;

    .line 664
    .line 665
    .line 666
    move-result-object v3

    .line 667
    if-eqz v3, :cond_b

    .line 668
    .line 669
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/internals/EditorialNotes;->getStandard()Ljava/lang/String;

    .line 670
    .line 671
    .line 672
    move-result-object v3

    .line 673
    goto/16 :goto_19

    .line 674
    .line 675
    :cond_1b
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 676
    .line 677
    .line 678
    move-result-object v3

    .line 679
    if-eqz v3, :cond_1c

    .line 680
    .line 681
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getArtistName()Ljava/lang/String;

    .line 682
    .line 683
    .line 684
    move-result-object v3

    .line 685
    goto :goto_10

    .line 686
    :cond_1c
    const/4 v3, 0x0

    .line 687
    :goto_10
    if-eqz v3, :cond_22

    .line 688
    .line 689
    invoke-static {v3}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 690
    .line 691
    .line 692
    move-result v3

    .line 693
    if-eqz v3, :cond_1d

    .line 694
    .line 695
    goto :goto_14

    .line 696
    :cond_1d
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 697
    .line 698
    .line 699
    move-result-object v3

    .line 700
    if-eqz v3, :cond_1e

    .line 701
    .line 702
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getStationProviderName()Ljava/lang/String;

    .line 703
    .line 704
    .line 705
    move-result-object v3

    .line 706
    goto :goto_11

    .line 707
    :cond_1e
    const/4 v3, 0x0

    .line 708
    :goto_11
    if-eqz v3, :cond_22

    .line 709
    .line 710
    invoke-static {v3}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 711
    .line 712
    .line 713
    move-result v3

    .line 714
    if-eqz v3, :cond_1f

    .line 715
    .line 716
    goto :goto_14

    .line 717
    :cond_1f
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 718
    .line 719
    .line 720
    move-result-object v3

    .line 721
    if-eqz v3, :cond_20

    .line 722
    .line 723
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getArtistName()Ljava/lang/String;

    .line 724
    .line 725
    .line 726
    move-result-object v3

    .line 727
    goto :goto_12

    .line 728
    :cond_20
    const/4 v3, 0x0

    .line 729
    :goto_12
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 730
    .line 731
    .line 732
    move-result-object v4

    .line 733
    if-eqz v4, :cond_21

    .line 734
    .line 735
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getStationProviderName()Ljava/lang/String;

    .line 736
    .line 737
    .line 738
    move-result-object v4

    .line 739
    goto :goto_13

    .line 740
    :cond_21
    const/4 v4, 0x0

    .line 741
    :goto_13
    const-string v12, "/"

    .line 742
    .line 743
    invoke-static {v3, v12, v4}, LJ3/e;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 744
    .line 745
    .line 746
    move-result-object v3

    .line 747
    goto/16 :goto_19

    .line 748
    .line 749
    :cond_22
    :goto_14
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 750
    .line 751
    .line 752
    move-result-object v3

    .line 753
    if-eqz v3, :cond_23

    .line 754
    .line 755
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getStationProviderName()Ljava/lang/String;

    .line 756
    .line 757
    .line 758
    move-result-object v3

    .line 759
    goto :goto_15

    .line 760
    :cond_23
    const/4 v3, 0x0

    .line 761
    :goto_15
    if-eqz v3, :cond_25

    .line 762
    .line 763
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    .line 764
    .line 765
    .line 766
    move-result v3

    .line 767
    if-nez v3, :cond_24

    .line 768
    .line 769
    goto :goto_16

    .line 770
    :cond_24
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 771
    .line 772
    .line 773
    move-result-object v3

    .line 774
    if-eqz v3, :cond_b

    .line 775
    .line 776
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getStationProviderName()Ljava/lang/String;

    .line 777
    .line 778
    .line 779
    move-result-object v3

    .line 780
    goto/16 :goto_19

    .line 781
    .line 782
    :cond_25
    :goto_16
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 783
    .line 784
    .line 785
    move-result-object v3

    .line 786
    if-eqz v3, :cond_b

    .line 787
    .line 788
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getArtistName()Ljava/lang/String;

    .line 789
    .line 790
    .line 791
    move-result-object v3

    .line 792
    goto/16 :goto_19

    .line 793
    .line 794
    :cond_26
    invoke-virtual {v12}, Ljava/lang/Integer;->intValue()I

    .line 795
    .line 796
    .line 797
    move-result v4

    .line 798
    if-ne v4, v7, :cond_27

    .line 799
    .line 800
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 801
    .line 802
    .line 803
    move-result-object v3

    .line 804
    if-eqz v3, :cond_b

    .line 805
    .line 806
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getArtistName()Ljava/lang/String;

    .line 807
    .line 808
    .line 809
    move-result-object v3

    .line 810
    goto/16 :goto_19

    .line 811
    .line 812
    :cond_27
    invoke-virtual {v12}, Ljava/lang/Integer;->intValue()I

    .line 813
    .line 814
    .line 815
    move-result v4

    .line 816
    if-ne v4, v8, :cond_28

    .line 817
    .line 818
    invoke-static {v3, v2}, Lcom/apple/android/music/search/fragments/viewpager/F$a;->l(Landroid/content/Context;Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/lang/String;

    .line 819
    .line 820
    .line 821
    move-result-object v3

    .line 822
    goto/16 :goto_19

    .line 823
    .line 824
    :cond_28
    invoke-virtual {v12}, Ljava/lang/Integer;->intValue()I

    .line 825
    .line 826
    .line 827
    move-result v4

    .line 828
    const/16 v14, 0x21

    .line 829
    .line 830
    if-ne v4, v14, :cond_29

    .line 831
    .line 832
    invoke-static {v3, v2}, Lcom/apple/android/music/search/fragments/viewpager/F$a;->h(Landroid/content/Context;Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/lang/String;

    .line 833
    .line 834
    .line 835
    move-result-object v3

    .line 836
    goto/16 :goto_19

    .line 837
    .line 838
    :cond_29
    invoke-virtual {v12}, Ljava/lang/Integer;->intValue()I

    .line 839
    .line 840
    .line 841
    move-result v4

    .line 842
    if-ne v4, v9, :cond_2a

    .line 843
    .line 844
    invoke-static {v3, v2}, Lcom/apple/android/music/search/fragments/viewpager/F$a;->e(Landroid/content/Context;Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/lang/String;

    .line 845
    .line 846
    .line 847
    move-result-object v3

    .line 848
    goto/16 :goto_19

    .line 849
    .line 850
    :cond_2a
    invoke-virtual {v12}, Ljava/lang/Integer;->intValue()I

    .line 851
    .line 852
    .line 853
    move-result v4

    .line 854
    if-ne v4, v6, :cond_2b

    .line 855
    .line 856
    invoke-static {v3, v2}, Lcom/apple/android/music/search/fragments/viewpager/F$a;->f(Landroid/content/Context;Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/lang/String;

    .line 857
    .line 858
    .line 859
    move-result-object v3

    .line 860
    goto :goto_19

    .line 861
    :cond_2b
    invoke-virtual {v12}, Ljava/lang/Integer;->intValue()I

    .line 862
    .line 863
    .line 864
    move-result v3

    .line 865
    const/16 v4, 0xa

    .line 866
    .line 867
    if-ne v3, v4, :cond_2c

    .line 868
    .line 869
    goto/16 :goto_8

    .line 870
    .line 871
    :cond_2c
    invoke-virtual {v12}, Ljava/lang/Integer;->intValue()I

    .line 872
    .line 873
    .line 874
    move-result v3

    .line 875
    const/16 v4, 0xf

    .line 876
    .line 877
    if-ne v3, v4, :cond_2d

    .line 878
    .line 879
    goto/16 :goto_8

    .line 880
    .line 881
    :cond_2d
    invoke-virtual {v12}, Ljava/lang/Integer;->intValue()I

    .line 882
    .line 883
    .line 884
    move-result v3

    .line 885
    const/16 v4, 0x25

    .line 886
    .line 887
    if-ne v3, v4, :cond_31

    .line 888
    .line 889
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 890
    .line 891
    .line 892
    move-result-object v3

    .line 893
    if-eqz v3, :cond_2e

    .line 894
    .line 895
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getHandle()Ljava/lang/String;

    .line 896
    .line 897
    .line 898
    move-result-object v3

    .line 899
    goto :goto_17

    .line 900
    :cond_2e
    const/4 v3, 0x0

    .line 901
    :goto_17
    if-eqz v3, :cond_b

    .line 902
    .line 903
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    .line 904
    .line 905
    .line 906
    move-result v3

    .line 907
    if-nez v3, :cond_2f

    .line 908
    .line 909
    goto/16 :goto_8

    .line 910
    .line 911
    :cond_2f
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 912
    .line 913
    .line 914
    move-result-object v3

    .line 915
    if-eqz v3, :cond_30

    .line 916
    .line 917
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getHandle()Ljava/lang/String;

    .line 918
    .line 919
    .line 920
    move-result-object v3

    .line 921
    goto :goto_18

    .line 922
    :cond_30
    const/4 v3, 0x0

    .line 923
    :goto_18
    invoke-static {v15, v3}, LA/b;->e(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 924
    .line 925
    .line 926
    move-result-object v3

    .line 927
    goto :goto_19

    .line 928
    :cond_31
    invoke-virtual {v12}, Ljava/lang/Integer;->intValue()I

    .line 929
    .line 930
    .line 931
    move-result v3

    .line 932
    const/4 v4, 0x7

    .line 933
    if-ne v3, v4, :cond_32

    .line 934
    .line 935
    goto/16 :goto_8

    .line 936
    .line 937
    :cond_32
    invoke-virtual {v12}, Ljava/lang/Integer;->intValue()I

    .line 938
    .line 939
    .line 940
    move-result v3

    .line 941
    const/16 v4, 0x2d

    .line 942
    .line 943
    if-ne v3, v4, :cond_33

    .line 944
    .line 945
    goto/16 :goto_8

    .line 946
    .line 947
    :cond_33
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 948
    .line 949
    .line 950
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 951
    .line 952
    .line 953
    goto/16 :goto_8

    .line 954
    .line 955
    :goto_19
    if-eqz v3, :cond_35

    .line 956
    .line 957
    invoke-static {v3}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 958
    .line 959
    .line 960
    move-result v4

    .line 961
    if-eqz v4, :cond_34

    .line 962
    .line 963
    goto :goto_1a

    .line 964
    :cond_34
    invoke-virtual {v1}, LFa/c;->l()Landroid/widget/TextView;

    .line 965
    .line 966
    .line 967
    move-result-object v4

    .line 968
    invoke-virtual {v4, v5}, Landroid/view/View;->setVisibility(I)V

    .line 969
    .line 970
    .line 971
    invoke-virtual {v1}, LFa/c;->l()Landroid/widget/TextView;

    .line 972
    .line 973
    .line 974
    move-result-object v4

    .line 975
    sget-object v12, Lcom/apple/android/music/utils/i;->a:Lcom/apple/android/music/utils/i;

    .line 976
    .line 977
    invoke-static {v3, v5}, Landroid/text/Html;->fromHtml(Ljava/lang/String;I)Landroid/text/Spanned;

    .line 978
    .line 979
    .line 980
    move-result-object v3

    .line 981
    invoke-virtual {v4, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 982
    .line 983
    .line 984
    goto :goto_1b

    .line 985
    :cond_35
    :goto_1a
    invoke-virtual {v1}, LFa/c;->l()Landroid/widget/TextView;

    .line 986
    .line 987
    .line 988
    move-result-object v3

    .line 989
    const/16 v4, 0x8

    .line 990
    .line 991
    invoke-virtual {v3, v4}, Landroid/view/View;->setVisibility(I)V

    .line 992
    .line 993
    .line 994
    :goto_1b
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 995
    .line 996
    .line 997
    move-result v3

    .line 998
    if-ne v13, v3, :cond_3d

    .line 999
    .line 1000
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getMeta()Lcom/apple/android/music/mediaapi/models/internals/Meta;

    .line 1001
    .line 1002
    .line 1003
    move-result-object v3

    .line 1004
    if-eqz v3, :cond_36

    .line 1005
    .line 1006
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/internals/Meta;->getSnippets()Ljava/util/List;

    .line 1007
    .line 1008
    .line 1009
    move-result-object v3

    .line 1010
    goto :goto_1c

    .line 1011
    :cond_36
    const/4 v3, 0x0

    .line 1012
    :goto_1c
    check-cast v3, Ljava/util/Collection;

    .line 1013
    .line 1014
    if-eqz v3, :cond_3d

    .line 1015
    .line 1016
    invoke-interface {v3}, Ljava/util/Collection;->isEmpty()Z

    .line 1017
    .line 1018
    .line 1019
    move-result v3

    .line 1020
    if-eqz v3, :cond_37

    .line 1021
    .line 1022
    goto :goto_20

    .line 1023
    :cond_37
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getMeta()Lcom/apple/android/music/mediaapi/models/internals/Meta;

    .line 1024
    .line 1025
    .line 1026
    move-result-object v3

    .line 1027
    if-eqz v3, :cond_38

    .line 1028
    .line 1029
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/internals/Meta;->getSnippets()Ljava/util/List;

    .line 1030
    .line 1031
    .line 1032
    move-result-object v3

    .line 1033
    goto :goto_1d

    .line 1034
    :cond_38
    const/4 v3, 0x0

    .line 1035
    :goto_1d
    move-object v4, v3

    .line 1036
    check-cast v4, Ljava/util/Collection;

    .line 1037
    .line 1038
    if-eqz v4, :cond_3c

    .line 1039
    .line 1040
    invoke-interface {v4}, Ljava/util/Collection;->isEmpty()Z

    .line 1041
    .line 1042
    .line 1043
    move-result v4

    .line 1044
    if-eqz v4, :cond_39

    .line 1045
    .line 1046
    goto :goto_1f

    .line 1047
    :cond_39
    invoke-interface {v3, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 1048
    .line 1049
    .line 1050
    move-result-object v4

    .line 1051
    check-cast v4, Lcom/apple/android/music/mediaapi/models/internals/Snippet;

    .line 1052
    .line 1053
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/internals/Snippet;->getText()Ljava/lang/String;

    .line 1054
    .line 1055
    .line 1056
    move-result-object v4

    .line 1057
    if-eqz v4, :cond_3c

    .line 1058
    .line 1059
    invoke-static {v4}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 1060
    .line 1061
    .line 1062
    move-result v4

    .line 1063
    if-eqz v4, :cond_3a

    .line 1064
    .line 1065
    goto :goto_1f

    .line 1066
    :cond_3a
    invoke-virtual {v1}, LFa/c;->k()Lcom/apple/android/music/common/views/CustomTextView;

    .line 1067
    .line 1068
    .line 1069
    move-result-object v4

    .line 1070
    invoke-virtual {v4, v5}, Landroid/view/View;->setVisibility(I)V

    .line 1071
    .line 1072
    .line 1073
    invoke-virtual {v1}, LFa/c;->k()Lcom/apple/android/music/common/views/CustomTextView;

    .line 1074
    .line 1075
    .line 1076
    move-result-object v4

    .line 1077
    invoke-virtual {v1}, LFa/c;->k()Lcom/apple/android/music/common/views/CustomTextView;

    .line 1078
    .line 1079
    .line 1080
    move-result-object v12

    .line 1081
    invoke-virtual {v12}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 1082
    .line 1083
    .line 1084
    move-result-object v12

    .line 1085
    invoke-static {v12, v11}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1086
    .line 1087
    .line 1088
    invoke-interface {v3, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 1089
    .line 1090
    .line 1091
    move-result-object v3

    .line 1092
    check-cast v3, Lcom/apple/android/music/mediaapi/models/internals/Snippet;

    .line 1093
    .line 1094
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/internals/Snippet;->getText()Ljava/lang/String;

    .line 1095
    .line 1096
    .line 1097
    move-result-object v3

    .line 1098
    invoke-static {v12, v3}, Lcom/apple/android/music/search/fragments/viewpager/F$a;->a(Landroid/content/Context;Ljava/lang/String;)Landroid/text/Spanned;

    .line 1099
    .line 1100
    .line 1101
    move-result-object v3

    .line 1102
    if-eqz v3, :cond_3b

    .line 1103
    .line 1104
    goto :goto_1e

    .line 1105
    :cond_3b
    const-string v3, ""

    .line 1106
    .line 1107
    :goto_1e
    invoke-virtual {v4, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 1108
    .line 1109
    .line 1110
    goto :goto_21

    .line 1111
    :cond_3c
    :goto_1f
    invoke-virtual {v1}, LFa/c;->k()Lcom/apple/android/music/common/views/CustomTextView;

    .line 1112
    .line 1113
    .line 1114
    move-result-object v3

    .line 1115
    const/16 v4, 0x8

    .line 1116
    .line 1117
    invoke-virtual {v3, v4}, Landroid/view/View;->setVisibility(I)V

    .line 1118
    .line 1119
    .line 1120
    goto :goto_21

    .line 1121
    :cond_3d
    :goto_20
    const/16 v4, 0x8

    .line 1122
    .line 1123
    invoke-virtual {v1}, LFa/c;->k()Lcom/apple/android/music/common/views/CustomTextView;

    .line 1124
    .line 1125
    .line 1126
    move-result-object v3

    .line 1127
    invoke-virtual {v3, v4}, Landroid/view/View;->setVisibility(I)V

    .line 1128
    .line 1129
    .line 1130
    :goto_21
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 1131
    .line 1132
    .line 1133
    move-result v3

    .line 1134
    if-eq v3, v13, :cond_3e

    .line 1135
    .line 1136
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 1137
    .line 1138
    .line 1139
    move-result v3

    .line 1140
    if-ne v3, v7, :cond_40

    .line 1141
    .line 1142
    :cond_3e
    invoke-virtual {v0}, LFa/m;->K()Z

    .line 1143
    .line 1144
    .line 1145
    move-result v3

    .line 1146
    if-nez v3, :cond_40

    .line 1147
    .line 1148
    invoke-virtual {v1}, LFa/c;->c()Lcom/apple/android/music/download/views/DownloadProgressButton;

    .line 1149
    .line 1150
    .line 1151
    move-result-object v3

    .line 1152
    const/4 v4, 0x4

    .line 1153
    invoke-virtual {v3, v4}, Landroid/view/View;->setVisibility(I)V

    .line 1154
    .line 1155
    .line 1156
    invoke-virtual {v1}, LFa/c;->n()Lcom/apple/android/music/common/views/TintableImageView;

    .line 1157
    .line 1158
    .line 1159
    move-result-object v3

    .line 1160
    invoke-virtual {v3, v5}, Landroid/view/View;->setVisibility(I)V

    .line 1161
    .line 1162
    .line 1163
    sget-object v3, Lcom/apple/android/music/download/controller/a;->a:Lcom/apple/android/music/download/controller/a;

    .line 1164
    .line 1165
    iget v4, v0, LFa/m;->H:I

    .line 1166
    .line 1167
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1168
    .line 1169
    .line 1170
    invoke-static {v4}, Lcom/apple/android/music/download/controller/a;->h(I)I

    .line 1171
    .line 1172
    .line 1173
    move-result v3

    .line 1174
    if-eqz v3, :cond_3f

    .line 1175
    .line 1176
    invoke-virtual {v1}, LFa/c;->n()Lcom/apple/android/music/common/views/TintableImageView;

    .line 1177
    .line 1178
    .line 1179
    move-result-object v4

    .line 1180
    sget-object v12, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 1181
    .line 1182
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 1183
    .line 1184
    .line 1185
    move-result-object v12

    .line 1186
    invoke-virtual {v12, v3}, Landroid/content/Context;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    .line 1187
    .line 1188
    .line 1189
    move-result-object v3

    .line 1190
    invoke-virtual {v4, v3}, Lq/o;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 1191
    .line 1192
    .line 1193
    invoke-virtual {v1}, LFa/c;->n()Lcom/apple/android/music/common/views/TintableImageView;

    .line 1194
    .line 1195
    .line 1196
    move-result-object v3

    .line 1197
    sget-object v4, LL7/b;->a:LL7/b;

    .line 1198
    .line 1199
    invoke-virtual {v1}, LFa/c;->n()Lcom/apple/android/music/common/views/TintableImageView;

    .line 1200
    .line 1201
    .line 1202
    move-result-object v12

    .line 1203
    invoke-virtual {v12}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 1204
    .line 1205
    .line 1206
    move-result-object v12

    .line 1207
    invoke-static {v12, v11}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1208
    .line 1209
    .line 1210
    iget v11, v0, LFa/m;->H:I

    .line 1211
    .line 1212
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1213
    .line 1214
    .line 1215
    invoke-static {v12, v11}, LL7/b;->a(Landroid/content/Context;I)Ljava/lang/String;

    .line 1216
    .line 1217
    .line 1218
    move-result-object v4

    .line 1219
    invoke-virtual {v3, v4}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 1220
    .line 1221
    .line 1222
    invoke-virtual {v1}, LFa/c;->n()Lcom/apple/android/music/common/views/TintableImageView;

    .line 1223
    .line 1224
    .line 1225
    move-result-object v3

    .line 1226
    invoke-static {v3}, LL7/b;->b(Landroid/widget/ImageView;)V

    .line 1227
    .line 1228
    .line 1229
    goto :goto_22

    .line 1230
    :cond_3f
    invoke-virtual {v1}, LFa/c;->n()Lcom/apple/android/music/common/views/TintableImageView;

    .line 1231
    .line 1232
    .line 1233
    move-result-object v3

    .line 1234
    const/4 v4, 0x4

    .line 1235
    invoke-virtual {v3, v4}, Landroid/view/View;->setVisibility(I)V

    .line 1236
    .line 1237
    .line 1238
    goto :goto_22

    .line 1239
    :cond_40
    invoke-virtual {v1}, LFa/c;->n()Lcom/apple/android/music/common/views/TintableImageView;

    .line 1240
    .line 1241
    .line 1242
    move-result-object v3

    .line 1243
    const/16 v4, 0x8

    .line 1244
    .line 1245
    invoke-virtual {v3, v4}, Landroid/view/View;->setVisibility(I)V

    .line 1246
    .line 1247
    .line 1248
    :goto_22
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 1249
    .line 1250
    .line 1251
    move-result v3

    .line 1252
    if-eq v3, v13, :cond_41

    .line 1253
    .line 1254
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 1255
    .line 1256
    .line 1257
    move-result v3

    .line 1258
    if-ne v3, v7, :cond_42

    .line 1259
    .line 1260
    :cond_41
    invoke-virtual {v0}, LFa/m;->K()Z

    .line 1261
    .line 1262
    .line 1263
    move-result v3

    .line 1264
    if-eqz v3, :cond_42

    .line 1265
    .line 1266
    iget-boolean v3, v0, LFa/m;->U:Z

    .line 1267
    .line 1268
    if-nez v3, :cond_42

    .line 1269
    .line 1270
    invoke-virtual {v1}, LFa/c;->d()Lcom/apple/android/music/common/views/CustomCheckBox;

    .line 1271
    .line 1272
    .line 1273
    move-result-object v3

    .line 1274
    invoke-virtual {v3, v5}, Landroid/view/View;->setVisibility(I)V

    .line 1275
    .line 1276
    .line 1277
    invoke-virtual {v1}, LFa/c;->d()Lcom/apple/android/music/common/views/CustomCheckBox;

    .line 1278
    .line 1279
    .line 1280
    move-result-object v3

    .line 1281
    invoke-virtual {v0}, LFa/m;->N()Z

    .line 1282
    .line 1283
    .line 1284
    move-result v4

    .line 1285
    invoke-virtual {v3, v4}, Lcom/apple/android/music/common/views/CustomCheckBox;->setChecked(Z)V

    .line 1286
    .line 1287
    .line 1288
    goto :goto_23

    .line 1289
    :cond_42
    invoke-virtual {v1}, LFa/c;->d()Lcom/apple/android/music/common/views/CustomCheckBox;

    .line 1290
    .line 1291
    .line 1292
    move-result-object v3

    .line 1293
    const/16 v4, 0x8

    .line 1294
    .line 1295
    invoke-virtual {v3, v4}, Landroid/view/View;->setVisibility(I)V

    .line 1296
    .line 1297
    .line 1298
    :goto_23
    invoke-virtual {v0}, LFa/m;->K()Z

    .line 1299
    .line 1300
    .line 1301
    move-result v3

    .line 1302
    if-nez v3, :cond_43

    .line 1303
    .line 1304
    iget v3, v0, LFa/m;->H:I

    .line 1305
    .line 1306
    if-ne v3, v7, :cond_43

    .line 1307
    .line 1308
    invoke-virtual {v1}, LFa/c;->n()Lcom/apple/android/music/common/views/TintableImageView;

    .line 1309
    .line 1310
    .line 1311
    move-result-object v3

    .line 1312
    const/4 v4, 0x4

    .line 1313
    invoke-virtual {v3, v4}, Landroid/view/View;->setVisibility(I)V

    .line 1314
    .line 1315
    .line 1316
    invoke-virtual {v1}, LFa/c;->c()Lcom/apple/android/music/download/views/DownloadProgressButton;

    .line 1317
    .line 1318
    .line 1319
    move-result-object v3

    .line 1320
    invoke-virtual {v3, v5}, Landroid/view/View;->setVisibility(I)V

    .line 1321
    .line 1322
    .line 1323
    invoke-virtual {v1}, LFa/c;->c()Lcom/apple/android/music/download/views/DownloadProgressButton;

    .line 1324
    .line 1325
    .line 1326
    move-result-object v3

    .line 1327
    iget v4, v0, LFa/m;->Q:F

    .line 1328
    .line 1329
    invoke-virtual {v3, v4}, Lcom/apple/android/music/download/views/DownloadProgressButton;->setDownloadProgress(F)V

    .line 1330
    .line 1331
    .line 1332
    invoke-virtual {v1}, LFa/c;->c()Lcom/apple/android/music/download/views/DownloadProgressButton;

    .line 1333
    .line 1334
    .line 1335
    move-result-object v3

    .line 1336
    invoke-virtual {v1}, LFa/c;->c()Lcom/apple/android/music/download/views/DownloadProgressButton;

    .line 1337
    .line 1338
    .line 1339
    move-result-object v4

    .line 1340
    invoke-virtual {v4}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 1341
    .line 1342
    .line 1343
    move-result-object v4

    .line 1344
    iget v11, v0, LFa/m;->Q:F

    .line 1345
    .line 1346
    invoke-static {v11, v4}, Lcom/apple/android/music/common/TrackActionButton;->i(FLandroid/content/Context;)Ljava/lang/String;

    .line 1347
    .line 1348
    .line 1349
    move-result-object v4

    .line 1350
    invoke-virtual {v3, v4}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 1351
    .line 1352
    .line 1353
    goto :goto_24

    .line 1354
    :cond_43
    invoke-virtual {v1}, LFa/c;->c()Lcom/apple/android/music/download/views/DownloadProgressButton;

    .line 1355
    .line 1356
    .line 1357
    move-result-object v3

    .line 1358
    const/16 v4, 0x8

    .line 1359
    .line 1360
    invoke-virtual {v3, v4}, Landroid/view/View;->setVisibility(I)V

    .line 1361
    .line 1362
    .line 1363
    :goto_24
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 1364
    .line 1365
    .line 1366
    move-result v3

    .line 1367
    if-eq v3, v13, :cond_44

    .line 1368
    .line 1369
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 1370
    .line 1371
    .line 1372
    move-result v3

    .line 1373
    if-eq v3, v7, :cond_44

    .line 1374
    .line 1375
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 1376
    .line 1377
    .line 1378
    move-result v3

    .line 1379
    if-eq v3, v6, :cond_44

    .line 1380
    .line 1381
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 1382
    .line 1383
    .line 1384
    move-result v3

    .line 1385
    if-eq v3, v9, :cond_44

    .line 1386
    .line 1387
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 1388
    .line 1389
    .line 1390
    move-result v2

    .line 1391
    if-ne v2, v8, :cond_45

    .line 1392
    .line 1393
    :cond_44
    invoke-virtual {v0}, LFa/m;->K()Z

    .line 1394
    .line 1395
    .line 1396
    move-result v2

    .line 1397
    if-nez v2, :cond_45

    .line 1398
    .line 1399
    invoke-virtual {v1}, LFa/c;->i()Landroid/widget/ImageView;

    .line 1400
    .line 1401
    .line 1402
    move-result-object v2

    .line 1403
    invoke-virtual {v2, v5}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 1404
    .line 1405
    .line 1406
    goto :goto_25

    .line 1407
    :cond_45
    invoke-virtual {v1}, LFa/c;->i()Landroid/widget/ImageView;

    .line 1408
    .line 1409
    .line 1410
    move-result-object v2

    .line 1411
    const/16 v4, 0x8

    .line 1412
    .line 1413
    invoke-virtual {v2, v4}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 1414
    .line 1415
    .line 1416
    :goto_25
    invoke-virtual {v0}, LFa/m;->M()Z

    .line 1417
    .line 1418
    .line 1419
    move-result v0

    .line 1420
    invoke-virtual {v1, v10, v0}, LFa/c;->b(FZ)V

    .line 1421
    .line 1422
    .line 1423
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
    invoke-virtual {p0, p1}, LFa/m;->J(LFa/c;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
