.class public abstract Lq7/f;
.super Lc8/h;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lq7/f$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lc8/h<",
        "Lq7/f$a;",
        ">;"
    }
.end annotation


# instance fields
.field public H:Ljava/lang/String;

.field public L:Z

.field public M:I

.field public Q:Z

.field public T:Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;

.field public final x:Lcom/apple/android/music/mediaapi/models/MediaEntity;

.field public y:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lc8/h;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lq7/f;->x:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 5
    .line 6
    return-void
.end method

.method public static K(Lq7/f$a;)V
    .locals 2

    .line 1
    const-string v0, "holder"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lq7/f$a;->b()Lcom/apple/android/music/common/CustomImageView;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    const/4 v1, 0x0

    .line 11
    invoke-virtual {v0, v1}, Lcom/apple/android/music/common/CustomImageView;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p0}, Lq7/f$a;->b()Lcom/apple/android/music/common/CustomImageView;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-virtual {v0}, Lcom/apple/android/music/common/CustomImageView;->k()V

    .line 19
    .line 20
    .line 21
    invoke-virtual {p0}, Lq7/f$a;->d()Lcom/apple/android/music/common/CustomImageView;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-virtual {v0, v1}, Lcom/apple/android/music/common/CustomImageView;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {p0}, Lq7/f$a;->d()Lcom/apple/android/music/common/CustomImageView;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    invoke-virtual {p0}, Lcom/apple/android/music/common/CustomImageView;->k()V

    .line 33
    .line 34
    .line 35
    return-void
.end method


# virtual methods
.method public final bridge synthetic C(Lcom/airbnb/epoxy/u;)V
    .locals 0

    .line 1
    check-cast p1, Lq7/f$a;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lq7/f;->J(Lq7/f$a;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final J(Lq7/f$a;)V
    .locals 20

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
    iget-object v2, v0, Lq7/f;->x:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 14
    .line 15
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->isAvailable()Z

    .line 16
    .line 17
    .line 18
    move-result v3

    .line 19
    const-string v4, "itemTitle"

    .line 20
    .line 21
    const-string v5, "title"

    .line 22
    .line 23
    const/4 v6, 0x1

    .line 24
    const/4 v7, 0x0

    .line 25
    const/4 v8, 0x0

    .line 26
    if-eqz v3, :cond_4

    .line 27
    .line 28
    iget-object v3, v1, Lq7/f$a;->b:Lcom/apple/android/music/common/views/CustomTextView;

    .line 29
    .line 30
    if-eqz v3, :cond_3

    .line 31
    .line 32
    iget-object v9, v0, Lq7/f;->y:Ljava/lang/String;

    .line 33
    .line 34
    if-eqz v9, :cond_2

    .line 35
    .line 36
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->isExplicit()Z

    .line 37
    .line 38
    .line 39
    move-result v4

    .line 40
    invoke-static {v3, v9, v4}, Lcom/apple/android/music/utils/i1;->s(Lcom/apple/android/music/common/views/CustomTextView;Ljava/lang/String;Z)V

    .line 41
    .line 42
    .line 43
    iget-object v3, v1, Lq7/f$a;->b:Lcom/apple/android/music/common/views/CustomTextView;

    .line 44
    .line 45
    if-eqz v3, :cond_1

    .line 46
    .line 47
    invoke-static {}, Lgc/d;->d()Lgc/d;

    .line 48
    .line 49
    .line 50
    move-result-object v4

    .line 51
    iget-object v9, v1, Lq7/f$a;->b:Lcom/apple/android/music/common/views/CustomTextView;

    .line 52
    .line 53
    if-eqz v9, :cond_0

    .line 54
    .line 55
    invoke-virtual {v9}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 56
    .line 57
    .line 58
    move-result-object v5

    .line 59
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 60
    .line 61
    .line 62
    invoke-static {v5}, Lgc/d;->c(Landroid/content/Context;)Z

    .line 63
    .line 64
    .line 65
    move-result v4

    .line 66
    xor-int/2addr v4, v6

    .line 67
    invoke-static {v3, v2, v4}, Lq8/G0;->s(Landroid/widget/TextView;Lcom/apple/android/music/mediaapi/models/MediaEntity;Z)V

    .line 68
    .line 69
    .line 70
    goto :goto_0

    .line 71
    :cond_0
    invoke-static {v5}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 72
    .line 73
    .line 74
    throw v8

    .line 75
    :cond_1
    invoke-static {v5}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 76
    .line 77
    .line 78
    throw v8

    .line 79
    :cond_2
    invoke-static {v4}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 80
    .line 81
    .line 82
    throw v8

    .line 83
    :cond_3
    invoke-static {v5}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 84
    .line 85
    .line 86
    throw v8

    .line 87
    :cond_4
    iget-object v3, v1, Lq7/f$a;->b:Lcom/apple/android/music/common/views/CustomTextView;

    .line 88
    .line 89
    if-eqz v3, :cond_16

    .line 90
    .line 91
    iget-object v5, v0, Lq7/f;->y:Ljava/lang/String;

    .line 92
    .line 93
    if-eqz v5, :cond_15

    .line 94
    .line 95
    invoke-virtual {v3, v5}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 96
    .line 97
    .line 98
    iget-object v3, v1, Lq7/f$a;->a:Landroid/view/View;

    .line 99
    .line 100
    if-eqz v3, :cond_14

    .line 101
    .line 102
    invoke-virtual {v3, v7}, Landroid/view/View;->setEnabled(Z)V

    .line 103
    .line 104
    .line 105
    :goto_0
    iget-object v3, v1, Lq7/f$a;->c:Landroid/widget/TextView;

    .line 106
    .line 107
    if-eqz v3, :cond_13

    .line 108
    .line 109
    iget-object v4, v0, Lq7/f;->H:Ljava/lang/String;

    .line 110
    .line 111
    if-eqz v4, :cond_12

    .line 112
    .line 113
    invoke-virtual {v3, v4}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 114
    .line 115
    .line 116
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getMeta()Lcom/apple/android/music/mediaapi/models/internals/Meta;

    .line 117
    .line 118
    .line 119
    move-result-object v3

    .line 120
    const-string v4, "trackBadgeMonogram"

    .line 121
    .line 122
    const/16 v5, 0x8

    .line 123
    .line 124
    if-eqz v3, :cond_8

    .line 125
    .line 126
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/internals/Meta;->getAssociations()Ljava/util/Map;

    .line 127
    .line 128
    .line 129
    move-result-object v3

    .line 130
    if-eqz v3, :cond_8

    .line 131
    .line 132
    const-string v9, "collaborators"

    .line 133
    .line 134
    invoke-interface {v3, v9}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 135
    .line 136
    .line 137
    move-result-object v3

    .line 138
    check-cast v3, Lcom/apple/android/music/mediaapi/models/internals/Association;

    .line 139
    .line 140
    if-eqz v3, :cond_8

    .line 141
    .line 142
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/internals/Association;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 143
    .line 144
    .line 145
    move-result-object v3

    .line 146
    if-eqz v3, :cond_8

    .line 147
    .line 148
    invoke-static {v7, v3}, Lbi/n;->W(I[Ljava/lang/Object;)Ljava/lang/Object;

    .line 149
    .line 150
    .line 151
    move-result-object v3

    .line 152
    check-cast v3, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 153
    .line 154
    if-eqz v3, :cond_8

    .line 155
    .line 156
    invoke-static {v3, v8, v6, v8}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->toCollectionItemView$default(Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/os/Bundle;ILjava/lang/Object;)Lcom/apple/android/music/model/CollectionItemView;

    .line 157
    .line 158
    .line 159
    move-result-object v12

    .line 160
    if-eqz v12, :cond_8

    .line 161
    .line 162
    invoke-static {}, Lcom/apple/android/music/utils/i;->t()Z

    .line 163
    .line 164
    .line 165
    move-result v3

    .line 166
    invoke-static {v1}, Lq7/f;->K(Lq7/f$a;)V

    .line 167
    .line 168
    .line 169
    invoke-virtual {v1}, Lq7/f$a;->b()Lcom/apple/android/music/common/CustomImageView;

    .line 170
    .line 171
    .line 172
    move-result-object v6

    .line 173
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getImageAspectRatio()F

    .line 174
    .line 175
    .line 176
    move-result v9

    .line 177
    invoke-virtual {v6, v9}, Lcom/apple/android/music/common/CustomImageView;->setAspectRatio(F)V

    .line 178
    .line 179
    .line 180
    invoke-interface {v12}, Lcom/apple/android/music/model/CollectionItemView;->getImageUrl()Ljava/lang/String;

    .line 181
    .line 182
    .line 183
    move-result-object v11

    .line 184
    if-nez v11, :cond_7

    .line 185
    .line 186
    invoke-virtual {v1}, Lq7/f$a;->d()Lcom/apple/android/music/common/CustomImageView;

    .line 187
    .line 188
    .line 189
    move-result-object v6

    .line 190
    invoke-virtual {v6, v5}, Landroid/view/View;->setVisibility(I)V

    .line 191
    .line 192
    .line 193
    iget-object v6, v1, Lq7/f$a;->h:Lcom/apple/android/music/common/views/Monogram;

    .line 194
    .line 195
    if-eqz v6, :cond_6

    .line 196
    .line 197
    invoke-virtual {v6, v7}, Landroid/view/View;->setVisibility(I)V

    .line 198
    .line 199
    .line 200
    iget-object v6, v1, Lq7/f$a;->h:Lcom/apple/android/music/common/views/Monogram;

    .line 201
    .line 202
    if-eqz v6, :cond_5

    .line 203
    .line 204
    invoke-interface {v12}, Lcom/apple/android/music/model/CollectionItemView;->getTitle()Ljava/lang/String;

    .line 205
    .line 206
    .line 207
    move-result-object v7

    .line 208
    invoke-virtual {v6, v7}, Lcom/apple/android/music/common/views/Monogram;->setUserName(Ljava/lang/String;)V

    .line 209
    .line 210
    .line 211
    goto :goto_1

    .line 212
    :cond_5
    invoke-static {v4}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 213
    .line 214
    .line 215
    throw v8

    .line 216
    :cond_6
    invoke-static {v4}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 217
    .line 218
    .line 219
    throw v8

    .line 220
    :cond_7
    invoke-virtual {v1}, Lq7/f$a;->d()Lcom/apple/android/music/common/CustomImageView;

    .line 221
    .line 222
    .line 223
    move-result-object v6

    .line 224
    invoke-virtual {v6, v7}, Landroid/view/View;->setVisibility(I)V

    .line 225
    .line 226
    .line 227
    new-instance v9, Le9/a;

    .line 228
    .line 229
    invoke-direct {v9}, Lq8/W2;-><init>()V

    .line 230
    .line 231
    .line 232
    invoke-virtual {v1}, Lq7/f$a;->d()Lcom/apple/android/music/common/CustomImageView;

    .line 233
    .line 234
    .line 235
    move-result-object v10

    .line 236
    sget-object v13, Lj7/a;->BOUNDED_BOX:Lj7/a;

    .line 237
    .line 238
    sget-object v14, Lcom/apple/android/music/i0;->CIRCLE:Lcom/apple/android/music/i0;

    .line 239
    .line 240
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 241
    .line 242
    .line 243
    move-result-object v16

    .line 244
    const/4 v15, 0x0

    .line 245
    const/16 v17, 0x0

    .line 246
    .line 247
    const/16 v18, 0x0

    .line 248
    .line 249
    const/16 v19, 0x0

    .line 250
    .line 251
    invoke-static/range {v9 .. v19}, Lq8/G0;->m(Lq8/w0;Landroid/view/View;Ljava/lang/String;Lcom/apple/android/music/model/CollectionItemView;Lj7/a;Lcom/apple/android/music/i0;[Ljava/lang/String;Ljava/lang/Integer;Lq8/G0$c;FLcom/apple/android/music/model/ArtworkVariantType;)V

    .line 252
    .line 253
    .line 254
    :goto_1
    move v7, v3

    .line 255
    goto :goto_2

    .line 256
    :cond_8
    invoke-static {v1}, Lq7/f;->K(Lq7/f$a;)V

    .line 257
    .line 258
    .line 259
    :goto_2
    const-string v3, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams"

    .line 260
    .line 261
    if-nez v7, :cond_b

    .line 262
    .line 263
    invoke-virtual {v1}, Lq7/f$a;->b()Lcom/apple/android/music/common/CustomImageView;

    .line 264
    .line 265
    .line 266
    move-result-object v6

    .line 267
    invoke-virtual {v6}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 268
    .line 269
    .line 270
    move-result-object v7

    .line 271
    if-eqz v7, :cond_a

    .line 272
    .line 273
    check-cast v7, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 274
    .line 275
    sget-object v3, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 276
    .line 277
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 278
    .line 279
    .line 280
    move-result-object v3

    .line 281
    invoke-virtual {v3}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 282
    .line 283
    .line 284
    move-result-object v3

    .line 285
    const v9, 0x7f0705a1

    .line 286
    .line 287
    .line 288
    invoke-virtual {v3, v9}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 289
    .line 290
    .line 291
    move-result v3

    .line 292
    iput v3, v7, Landroid/view/ViewGroup$MarginLayoutParams;->height:I

    .line 293
    .line 294
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 295
    .line 296
    .line 297
    move-result-object v3

    .line 298
    invoke-virtual {v3}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 299
    .line 300
    .line 301
    move-result-object v3

    .line 302
    const v10, 0x7f0705a0

    .line 303
    .line 304
    .line 305
    invoke-virtual {v3, v10}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 306
    .line 307
    .line 308
    move-result v3

    .line 309
    invoke-virtual {v7, v3}, Landroid/view/ViewGroup$MarginLayoutParams;->setMarginEnd(I)V

    .line 310
    .line 311
    .line 312
    invoke-virtual {v6, v7}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 313
    .line 314
    .line 315
    invoke-virtual {v1}, Lq7/f$a;->c()Lcom/apple/android/music/common/views/ContentArtDancingBarView;

    .line 316
    .line 317
    .line 318
    move-result-object v3

    .line 319
    invoke-virtual {v3}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 320
    .line 321
    .line 322
    move-result-object v3

    .line 323
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 324
    .line 325
    .line 326
    move-result-object v6

    .line 327
    invoke-virtual {v6}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 328
    .line 329
    .line 330
    move-result-object v6

    .line 331
    invoke-virtual {v6, v9}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 332
    .line 333
    .line 334
    move-result v6

    .line 335
    iput v6, v3, Landroid/view/ViewGroup$LayoutParams;->height:I

    .line 336
    .line 337
    invoke-virtual {v1}, Lq7/f$a;->d()Lcom/apple/android/music/common/CustomImageView;

    .line 338
    .line 339
    .line 340
    move-result-object v3

    .line 341
    invoke-virtual {v3, v5}, Landroid/view/View;->setVisibility(I)V

    .line 342
    .line 343
    .line 344
    iget-object v3, v1, Lq7/f$a;->h:Lcom/apple/android/music/common/views/Monogram;

    .line 345
    .line 346
    if-eqz v3, :cond_9

    .line 347
    .line 348
    invoke-virtual {v3, v5}, Landroid/view/View;->setVisibility(I)V

    .line 349
    .line 350
    .line 351
    goto :goto_3

    .line 352
    :cond_9
    invoke-static {v4}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 353
    .line 354
    .line 355
    throw v8

    .line 356
    :cond_a
    new-instance v0, Ljava/lang/NullPointerException;

    .line 357
    .line 358
    invoke-direct {v0, v3}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 359
    .line 360
    .line 361
    throw v0

    .line 362
    :cond_b
    invoke-virtual {v1}, Lq7/f$a;->b()Lcom/apple/android/music/common/CustomImageView;

    .line 363
    .line 364
    .line 365
    move-result-object v4

    .line 366
    invoke-virtual {v4}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 367
    .line 368
    .line 369
    move-result-object v5

    .line 370
    if-eqz v5, :cond_11

    .line 371
    .line 372
    check-cast v5, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 373
    .line 374
    sget-object v3, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 375
    .line 376
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 377
    .line 378
    .line 379
    move-result-object v3

    .line 380
    invoke-virtual {v3}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 381
    .line 382
    .line 383
    move-result-object v3

    .line 384
    const v6, 0x7f0705af

    .line 385
    .line 386
    .line 387
    invoke-virtual {v3, v6}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 388
    .line 389
    .line 390
    move-result v3

    .line 391
    iput v3, v5, Landroid/view/ViewGroup$MarginLayoutParams;->height:I

    .line 392
    .line 393
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 394
    .line 395
    .line 396
    move-result-object v3

    .line 397
    invoke-virtual {v3}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 398
    .line 399
    .line 400
    move-result-object v3

    .line 401
    const v7, 0x7f0700e6

    .line 402
    .line 403
    .line 404
    invoke-virtual {v3, v7}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 405
    .line 406
    .line 407
    move-result v3

    .line 408
    invoke-virtual {v5, v3}, Landroid/view/ViewGroup$MarginLayoutParams;->setMarginEnd(I)V

    .line 409
    .line 410
    .line 411
    invoke-virtual {v4, v5}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 412
    .line 413
    .line 414
    invoke-virtual {v1}, Lq7/f$a;->c()Lcom/apple/android/music/common/views/ContentArtDancingBarView;

    .line 415
    .line 416
    .line 417
    move-result-object v3

    .line 418
    invoke-virtual {v3}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 419
    .line 420
    .line 421
    move-result-object v3

    .line 422
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 423
    .line 424
    .line 425
    move-result-object v4

    .line 426
    invoke-virtual {v4}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 427
    .line 428
    .line 429
    move-result-object v4

    .line 430
    invoke-virtual {v4, v6}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 431
    .line 432
    .line 433
    move-result v4

    .line 434
    iput v4, v3, Landroid/view/ViewGroup$LayoutParams;->height:I

    .line 435
    .line 436
    :goto_3
    invoke-virtual {v2, v8}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->toCollectionItemView(Landroid/os/Bundle;)Lcom/apple/android/music/model/CollectionItemView;

    .line 437
    .line 438
    .line 439
    move-result-object v2

    .line 440
    if-eqz v2, :cond_f

    .line 441
    .line 442
    iget-object v3, v0, Lq7/f;->T:Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;

    .line 443
    .line 444
    if-nez v3, :cond_c

    .line 445
    .line 446
    new-instance v3, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;

    .line 447
    .line 448
    invoke-direct {v3, v2}, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;-><init>(Lcom/apple/android/music/model/CollectionItemView;)V

    .line 449
    .line 450
    .line 451
    goto :goto_4

    .line 452
    :cond_c
    invoke-virtual {v3}, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;->getLiveImageUrls()Landroidx/lifecycle/H;

    .line 453
    .line 454
    .line 455
    move-result-object v3

    .line 456
    if-eqz v3, :cond_d

    .line 457
    .line 458
    invoke-virtual {v3, v0}, Landroidx/lifecycle/H;->removeObservers(Landroidx/lifecycle/C;)V

    .line 459
    .line 460
    .line 461
    :cond_d
    new-instance v3, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;

    .line 462
    .line 463
    invoke-direct {v3, v2}, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;-><init>(Lcom/apple/android/music/model/CollectionItemView;)V

    .line 464
    .line 465
    .line 466
    :goto_4
    iput-object v3, v0, Lq7/f;->T:Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;

    .line 467
    .line 468
    invoke-virtual {v3}, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;->getLiveImageUrls()Landroidx/lifecycle/H;

    .line 469
    .line 470
    .line 471
    move-result-object v2

    .line 472
    if-eqz v2, :cond_e

    .line 473
    .line 474
    new-instance v3, Lcom/apple/android/music/common/MLArtworkObserver;

    .line 475
    .line 476
    invoke-virtual {v1}, Lq7/f$a;->b()Lcom/apple/android/music/common/CustomImageView;

    .line 477
    .line 478
    .line 479
    move-result-object v4

    .line 480
    iget-object v5, v0, Lq7/f;->T:Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;

    .line 481
    .line 482
    invoke-static {v5}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 483
    .line 484
    .line 485
    sget-object v6, Lj7/a;->BOUNDED_BOX:Lj7/a;

    .line 486
    .line 487
    invoke-direct {v3, v4, v5, v6}, Lcom/apple/android/music/common/MLArtworkObserver;-><init>(Landroid/widget/ImageView;Lcom/apple/android/music/model/CollectionItemView;Lj7/a;)V

    .line 488
    .line 489
    .line 490
    invoke-virtual {v2, v0, v3}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 491
    .line 492
    .line 493
    :cond_e
    iget-object v2, v0, Lq7/f;->T:Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;

    .line 494
    .line 495
    if-eqz v2, :cond_f

    .line 496
    .line 497
    invoke-virtual {v2}, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;->notifyInitialImageUrl()V

    .line 498
    .line 499
    .line 500
    :cond_f
    iget-object v1, v1, Lq7/f$a;->f:Lcom/apple/android/music/common/views/CustomCheckBox;

    .line 501
    .line 502
    if-eqz v1, :cond_10

    .line 503
    .line 504
    invoke-virtual {v0}, Lq7/f;->L()Z

    .line 505
    .line 506
    .line 507
    move-result v0

    .line 508
    invoke-virtual {v1, v0}, Lcom/apple/android/music/common/views/CustomCheckBox;->setChecked(Z)V

    .line 509
    .line 510
    .line 511
    return-void

    .line 512
    :cond_10
    const-string v0, "checkBox"

    .line 513
    .line 514
    invoke-static {v0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 515
    .line 516
    .line 517
    throw v8

    .line 518
    :cond_11
    new-instance v0, Ljava/lang/NullPointerException;

    .line 519
    .line 520
    invoke-direct {v0, v3}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 521
    .line 522
    .line 523
    throw v0

    .line 524
    :cond_12
    const-string v0, "itemSubTitle"

    .line 525
    .line 526
    invoke-static {v0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 527
    .line 528
    .line 529
    throw v8

    .line 530
    :cond_13
    const-string v0, "subtitle"

    .line 531
    .line 532
    invoke-static {v0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 533
    .line 534
    .line 535
    throw v8

    .line 536
    :cond_14
    const-string v0, "view"

    .line 537
    .line 538
    invoke-static {v0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 539
    .line 540
    .line 541
    throw v8

    .line 542
    :cond_15
    invoke-static {v4}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 543
    .line 544
    .line 545
    throw v8

    .line 546
    :cond_16
    invoke-static {v5}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 547
    .line 548
    .line 549
    throw v8
.end method

.method public L()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lq7/f;->Q:Z

    .line 2
    .line 3
    return p0
.end method

.method public final bridge synthetic i(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lq7/f$a;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lq7/f;->J(Lq7/f$a;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
