.class public final synthetic Lcom/apple/android/music/library2/y;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroidx/lifecycle/K;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Lcom/apple/android/music/common/BaseActivityFragment;


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/common/BaseActivityFragment;I)V
    .locals 0

    .line 1
    iput p2, p0, Lcom/apple/android/music/library2/y;->a:I

    .line 2
    .line 3
    iput-object p1, p0, Lcom/apple/android/music/library2/y;->b:Lcom/apple/android/music/common/BaseActivityFragment;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onChanged(Ljava/lang/Object;)V
    .locals 12

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x0

    .line 3
    const/4 v2, -0x1

    .line 4
    const/4 v3, 0x1

    .line 5
    iget-object v4, p0, Lcom/apple/android/music/library2/y;->b:Lcom/apple/android/music/common/BaseActivityFragment;

    .line 6
    .line 7
    iget p0, p0, Lcom/apple/android/music/library2/y;->a:I

    .line 8
    .line 9
    packed-switch p0, :pswitch_data_0

    .line 10
    .line 11
    .line 12
    check-cast v4, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPagerFragment;

    .line 13
    .line 14
    check-cast p1, Lcom/apple/android/music/common/T0;

    .line 15
    .line 16
    invoke-static {v4, p1}, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPagerFragment;->I1(Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPagerFragment;Lcom/apple/android/music/common/T0;)V

    .line 17
    .line 18
    .line 19
    return-void

    .line 20
    :pswitch_0
    check-cast p1, Lcom/apple/android/music/common/T0;

    .line 21
    .line 22
    sget-object p0, Lcom/apple/android/music/radio2/w;->U:Lcom/apple/android/music/model/notifications/BannerTargetLocation;

    .line 23
    .line 24
    const-string p0, "radioStationQueryResult"

    .line 25
    .line 26
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    iget-object p0, p1, Lcom/apple/android/music/common/T0;->a:Lcom/apple/android/music/common/U0;

    .line 30
    .line 31
    if-nez p0, :cond_0

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_0
    sget-object v0, Lcom/apple/android/music/radio2/w$a;->a:[I

    .line 35
    .line 36
    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    .line 37
    .line 38
    .line 39
    move-result v2

    .line 40
    aget v2, v0, v2

    .line 41
    .line 42
    :goto_0
    if-ne v2, v3, :cond_3

    .line 43
    .line 44
    iget-object p0, p1, Lcom/apple/android/music/common/T0;->c:Ljava/lang/Object;

    .line 45
    .line 46
    check-cast p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 47
    .line 48
    if-eqz p0, :cond_1

    .line 49
    .line 50
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    :cond_1
    if-eqz p0, :cond_2

    .line 54
    .line 55
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    :cond_2
    if-eqz p0, :cond_4

    .line 59
    .line 60
    invoke-virtual {p0, v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->toCollectionItemView(Landroid/os/Bundle;)Lcom/apple/android/music/model/CollectionItemView;

    .line 61
    .line 62
    .line 63
    move-result-object p0

    .line 64
    check-cast v4, Lcom/apple/android/music/radio2/w;

    .line 65
    .line 66
    invoke-virtual {v4}, Landroidx/fragment/app/o;->requireContext()Landroid/content/Context;

    .line 67
    .line 68
    .line 69
    move-result-object p1

    .line 70
    const-string v0, "requireContext(...)"

    .line 71
    .line 72
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 73
    .line 74
    .line 75
    invoke-static {p1, p0, v3}, Lcom/apple/android/music/player/L0;->G(Landroid/content/Context;Lcom/apple/android/music/model/CollectionItemView;Z)V

    .line 76
    .line 77
    .line 78
    goto :goto_1

    .line 79
    :cond_3
    invoke-static {p0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 80
    .line 81
    .line 82
    :cond_4
    :goto_1
    return-void

    .line 83
    :pswitch_1
    check-cast p1, LQ7/e;

    .line 84
    .line 85
    sget p0, Lcom/apple/android/music/library2/LibraryTabbedContentFragment;->W:I

    .line 86
    .line 87
    check-cast v4, Lcom/apple/android/music/library2/LibraryTabbedContentFragment;

    .line 88
    .line 89
    invoke-virtual {v4}, Lcom/apple/android/music/common/BaseActivityFragment;->getLibraryViewModel()Lcom/apple/android/music/library2/LibraryViewModel;

    .line 90
    .line 91
    .line 92
    move-result-object p0

    .line 93
    invoke-virtual {p0}, Lcom/apple/android/music/library2/LibraryViewModel;->getCurrentLibraryState()Lcom/apple/android/music/library/model/LibraryState;

    .line 94
    .line 95
    .line 96
    move-result-object p0

    .line 97
    sget-object v5, Lcom/apple/android/music/library/model/LibraryState;->LIBRARY_EDIT_CATEGORIES:Lcom/apple/android/music/library/model/LibraryState;

    .line 98
    .line 99
    if-eq p0, v5, :cond_22

    .line 100
    .line 101
    if-eqz p1, :cond_5

    .line 102
    .line 103
    iget-object p0, p1, LQ7/e;->a:LQ7/e$a;

    .line 104
    .line 105
    goto :goto_2

    .line 106
    :cond_5
    move-object p0, v1

    .line 107
    :goto_2
    if-nez p0, :cond_6

    .line 108
    .line 109
    move p0, v2

    .line 110
    goto :goto_3

    .line 111
    :cond_6
    sget-object v5, Lcom/apple/android/music/library2/LibraryTabbedContentFragment$a;->b:[I

    .line 112
    .line 113
    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    .line 114
    .line 115
    .line 116
    move-result p0

    .line 117
    aget p0, v5, p0

    .line 118
    .line 119
    :goto_3
    const/4 v5, 0x4

    .line 120
    const/4 v6, 0x3

    .line 121
    const/4 v7, 0x2

    .line 122
    if-eq p0, v2, :cond_8

    .line 123
    .line 124
    if-eq p0, v3, :cond_8

    .line 125
    .line 126
    if-eq p0, v7, :cond_8

    .line 127
    .line 128
    if-eq p0, v6, :cond_8

    .line 129
    .line 130
    if-ne p0, v5, :cond_7

    .line 131
    .line 132
    goto :goto_4

    .line 133
    :cond_7
    new-instance p0, Lai/n;

    .line 134
    .line 135
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 136
    .line 137
    .line 138
    throw p0

    .line 139
    :cond_8
    :goto_4
    invoke-virtual {v4}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 140
    .line 141
    .line 142
    move-result-object p0

    .line 143
    if-nez p0, :cond_9

    .line 144
    .line 145
    sget-object p0, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 146
    .line 147
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 148
    .line 149
    .line 150
    move-result-object p0

    .line 151
    :cond_9
    iget-object v8, v4, Lcom/apple/android/music/library2/LibraryTabbedContentFragment;->f:Lq8/H4;

    .line 152
    .line 153
    const-string v9, "binding"

    .line 154
    .line 155
    if-eqz v8, :cond_21

    .line 156
    .line 157
    iget-object v8, v8, Lq8/H4;->X:Landroid/widget/FrameLayout;

    .line 158
    .line 159
    const-string v10, "bannerHost"

    .line 160
    .line 161
    invoke-static {v8, v10}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 162
    .line 163
    .line 164
    invoke-virtual {v8}, Landroid/view/ViewGroup;->getChildCount()I

    .line 165
    .line 166
    .line 167
    move-result v8

    .line 168
    if-eqz v8, :cond_b

    .line 169
    .line 170
    iget-object v8, v4, Lcom/apple/android/music/library2/LibraryTabbedContentFragment;->f:Lq8/H4;

    .line 171
    .line 172
    if-eqz v8, :cond_a

    .line 173
    .line 174
    iget-object v8, v8, Lq8/H4;->X:Landroid/widget/FrameLayout;

    .line 175
    .line 176
    invoke-static {v8, v10}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 177
    .line 178
    .line 179
    invoke-static {v8}, Lx2/K;->a(Landroid/view/ViewGroup;)Landroid/view/View;

    .line 180
    .line 181
    .line 182
    move-result-object v8

    .line 183
    sget-object v10, Landroidx/databinding/g;->a:Landroidx/databinding/DataBinderMapperImpl;

    .line 184
    .line 185
    invoke-static {v8}, Landroidx/databinding/ViewDataBinding;->o(Landroid/view/View;)Landroidx/databinding/ViewDataBinding;

    .line 186
    .line 187
    .line 188
    move-result-object v8

    .line 189
    goto :goto_5

    .line 190
    :cond_a
    invoke-static {v9}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 191
    .line 192
    .line 193
    throw v1

    .line 194
    :cond_b
    move-object v8, v1

    .line 195
    :goto_5
    if-eqz p1, :cond_c

    .line 196
    .line 197
    iget-object v10, p1, LQ7/e;->a:LQ7/e$a;

    .line 198
    .line 199
    goto :goto_6

    .line 200
    :cond_c
    move-object v10, v1

    .line 201
    :goto_6
    if-nez v10, :cond_d

    .line 202
    .line 203
    move v10, v2

    .line 204
    goto :goto_7

    .line 205
    :cond_d
    sget-object v11, Lcom/apple/android/music/library2/LibraryTabbedContentFragment$a;->b:[I

    .line 206
    .line 207
    invoke-virtual {v10}, Ljava/lang/Enum;->ordinal()I

    .line 208
    .line 209
    .line 210
    move-result v10

    .line 211
    aget v10, v11, v10

    .line 212
    .line 213
    :goto_7
    if-eq v10, v2, :cond_1b

    .line 214
    .line 215
    const v2, 0x7f07013a

    .line 216
    .line 217
    .line 218
    if-eq v10, v3, :cond_18

    .line 219
    .line 220
    const v3, 0x7f060448

    .line 221
    .line 222
    .line 223
    if-eq v10, v7, :cond_14

    .line 224
    .line 225
    if-eq v10, v6, :cond_11

    .line 226
    .line 227
    if-eq v10, v5, :cond_e

    .line 228
    .line 229
    iget-object p0, p1, LQ7/e;->a:LQ7/e$a;

    .line 230
    .line 231
    invoke-static {p0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 232
    .line 233
    .line 234
    goto/16 :goto_d

    .line 235
    .line 236
    :cond_e
    instance-of v3, v8, Lq8/W1;

    .line 237
    .line 238
    if-nez v3, :cond_10

    .line 239
    .line 240
    invoke-static {p0}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 241
    .line 242
    .line 243
    move-result-object v3

    .line 244
    iget-object v5, v4, Lcom/apple/android/music/library2/LibraryTabbedContentFragment;->f:Lq8/H4;

    .line 245
    .line 246
    if-eqz v5, :cond_f

    .line 247
    .line 248
    sget-object v6, Landroidx/databinding/g;->b:Lq8/W2;

    .line 249
    .line 250
    const v7, 0x7f0d01c0

    .line 251
    .line 252
    .line 253
    iget-object v5, v5, Lq8/H4;->X:Landroid/widget/FrameLayout;

    .line 254
    .line 255
    invoke-static {v3, v7, v5, v0, v6}, Landroidx/databinding/g;->d(Landroid/view/LayoutInflater;ILandroid/view/ViewGroup;ZLandroidx/databinding/f;)Landroidx/databinding/ViewDataBinding;

    .line 256
    .line 257
    .line 258
    move-result-object v3

    .line 259
    invoke-static {v3}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 260
    .line 261
    .line 262
    check-cast v3, Lq8/W1;

    .line 263
    .line 264
    move-object v8, v3

    .line 265
    goto :goto_8

    .line 266
    :cond_f
    invoke-static {v9}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 267
    .line 268
    .line 269
    throw v1

    .line 270
    :cond_10
    check-cast v8, Lq8/W1;

    .line 271
    .line 272
    :goto_8
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 273
    .line 274
    .line 275
    move-result-object p0

    .line 276
    invoke-virtual {p0, v2}, Landroid/content/res/Resources;->getDimension(I)F

    .line 277
    .line 278
    .line 279
    move-result p0

    .line 280
    invoke-virtual {v8, p0}, Lq8/W1;->r0(F)V

    .line 281
    .line 282
    .line 283
    iget-object p0, p1, LQ7/e;->b:Ljava/lang/String;

    .line 284
    .line 285
    invoke-virtual {v8, p0}, Lq8/W1;->setTitle(Ljava/lang/String;)V

    .line 286
    .line 287
    .line 288
    iget-object p0, p1, LQ7/e;->d:Ljava/lang/String;

    .line 289
    .line 290
    invoke-virtual {v8, p0}, Lq8/W1;->setDescription(Ljava/lang/String;)V

    .line 291
    .line 292
    .line 293
    iget-object p0, p1, LQ7/e;->e:Ljava/lang/String;

    .line 294
    .line 295
    invoke-virtual {v8, p0}, Lq8/W1;->p0(Ljava/lang/String;)V

    .line 296
    .line 297
    .line 298
    new-instance p0, Lcom/apple/android/music/library2/v;

    .line 299
    .line 300
    invoke-direct {p0, v4, p1}, Lcom/apple/android/music/library2/v;-><init>(Lcom/apple/android/music/library2/LibraryTabbedContentFragment;LQ7/e;)V

    .line 301
    .line 302
    .line 303
    invoke-virtual {v8, p0}, Lq8/W1;->o0(Landroid/view/View$OnClickListener;)V

    .line 304
    .line 305
    .line 306
    new-instance p0, Lcom/apple/android/music/library2/w;

    .line 307
    .line 308
    invoke-direct {p0, p1, v0}, Lcom/apple/android/music/library2/w;-><init>(Ljava/lang/Object;I)V

    .line 309
    .line 310
    .line 311
    invoke-virtual {v8, p0}, Lq8/W1;->q0(Landroid/view/View$OnClickListener;)V

    .line 312
    .line 313
    .line 314
    goto/16 :goto_d

    .line 315
    .line 316
    :cond_11
    instance-of v5, v8, Lq8/Ia;

    .line 317
    .line 318
    if-nez v5, :cond_13

    .line 319
    .line 320
    invoke-static {p0}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 321
    .line 322
    .line 323
    move-result-object v5

    .line 324
    iget-object v6, v4, Lcom/apple/android/music/library2/LibraryTabbedContentFragment;->f:Lq8/H4;

    .line 325
    .line 326
    if-eqz v6, :cond_12

    .line 327
    .line 328
    sget-object v7, Landroidx/databinding/g;->b:Lq8/W2;

    .line 329
    .line 330
    const v8, 0x7f0d0499

    .line 331
    .line 332
    .line 333
    iget-object v6, v6, Lq8/H4;->X:Landroid/widget/FrameLayout;

    .line 334
    .line 335
    invoke-static {v5, v8, v6, v0, v7}, Landroidx/databinding/g;->d(Landroid/view/LayoutInflater;ILandroid/view/ViewGroup;ZLandroidx/databinding/f;)Landroidx/databinding/ViewDataBinding;

    .line 336
    .line 337
    .line 338
    move-result-object v0

    .line 339
    invoke-static {v0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 340
    .line 341
    .line 342
    check-cast v0, Lq8/Ia;

    .line 343
    .line 344
    move-object v8, v0

    .line 345
    goto :goto_9

    .line 346
    :cond_12
    invoke-static {v9}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 347
    .line 348
    .line 349
    throw v1

    .line 350
    :cond_13
    check-cast v8, Lq8/Ia;

    .line 351
    .line 352
    :goto_9
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 353
    .line 354
    .line 355
    move-result-object p0

    .line 356
    invoke-virtual {p0, v2}, Landroid/content/res/Resources;->getDimension(I)F

    .line 357
    .line 358
    .line 359
    move-result p0

    .line 360
    invoke-virtual {v8, p0}, Lq8/Ia;->o0(F)V

    .line 361
    .line 362
    .line 363
    iget-object p0, p1, LQ7/e;->b:Ljava/lang/String;

    .line 364
    .line 365
    invoke-virtual {v8, p0}, Lq8/Ia;->setTitle(Ljava/lang/String;)V

    .line 366
    .line 367
    .line 368
    iget-object p0, p1, LQ7/e;->d:Ljava/lang/String;

    .line 369
    .line 370
    invoke-virtual {v8, p0}, Lq8/Ia;->q0(Ljava/lang/String;)V

    .line 371
    .line 372
    .line 373
    invoke-virtual {v8, v3}, Lq8/Ia;->p0(I)V

    .line 374
    .line 375
    .line 376
    goto/16 :goto_d

    .line 377
    .line 378
    :cond_14
    instance-of v5, v8, Lq8/Kb;

    .line 379
    .line 380
    if-nez v5, :cond_16

    .line 381
    .line 382
    invoke-static {p0}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 383
    .line 384
    .line 385
    move-result-object v5

    .line 386
    iget-object v6, v4, Lcom/apple/android/music/library2/LibraryTabbedContentFragment;->f:Lq8/H4;

    .line 387
    .line 388
    if-eqz v6, :cond_15

    .line 389
    .line 390
    sget-object v7, Landroidx/databinding/g;->b:Lq8/W2;

    .line 391
    .line 392
    const v8, 0x7f0d04d0

    .line 393
    .line 394
    .line 395
    iget-object v6, v6, Lq8/H4;->X:Landroid/widget/FrameLayout;

    .line 396
    .line 397
    invoke-static {v5, v8, v6, v0, v7}, Landroidx/databinding/g;->d(Landroid/view/LayoutInflater;ILandroid/view/ViewGroup;ZLandroidx/databinding/f;)Landroidx/databinding/ViewDataBinding;

    .line 398
    .line 399
    .line 400
    move-result-object v0

    .line 401
    invoke-static {v0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 402
    .line 403
    .line 404
    check-cast v0, Lq8/Kb;

    .line 405
    .line 406
    move-object v8, v0

    .line 407
    goto :goto_a

    .line 408
    :cond_15
    invoke-static {v9}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 409
    .line 410
    .line 411
    throw v1

    .line 412
    :cond_16
    check-cast v8, Lq8/Kb;

    .line 413
    .line 414
    :goto_a
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 415
    .line 416
    .line 417
    move-result-object p0

    .line 418
    invoke-virtual {p0, v2}, Landroid/content/res/Resources;->getDimension(I)F

    .line 419
    .line 420
    .line 421
    move-result p0

    .line 422
    invoke-virtual {v8, p0}, Lq8/Kb;->o0(F)V

    .line 423
    .line 424
    .line 425
    iget-object p0, p1, LQ7/e;->b:Ljava/lang/String;

    .line 426
    .line 427
    invoke-virtual {v8, p0}, Lq8/Kb;->q0(Ljava/lang/String;)V

    .line 428
    .line 429
    .line 430
    iget-object p0, p1, LQ7/e;->f:Ljava/lang/Float;

    .line 431
    .line 432
    invoke-virtual {v8, p0}, Lq8/Kb;->r0(Ljava/lang/Float;)V

    .line 433
    .line 434
    .line 435
    if-eqz p0, :cond_1c

    .line 436
    .line 437
    invoke-virtual {p0}, Ljava/lang/Number;->floatValue()F

    .line 438
    .line 439
    .line 440
    move-result p0

    .line 441
    const/4 p1, 0x0

    .line 442
    cmpg-float p0, p0, p1

    .line 443
    .line 444
    if-gtz p0, :cond_17

    .line 445
    .line 446
    goto :goto_b

    .line 447
    :cond_17
    const v3, 0x7f06010f

    .line 448
    .line 449
    .line 450
    :goto_b
    invoke-virtual {v8, v3}, Lq8/Kb;->p0(I)V

    .line 451
    .line 452
    .line 453
    goto/16 :goto_d

    .line 454
    .line 455
    :cond_18
    instance-of v5, v8, Lq8/e;

    .line 456
    .line 457
    if-nez v5, :cond_1a

    .line 458
    .line 459
    invoke-static {p0}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 460
    .line 461
    .line 462
    move-result-object v5

    .line 463
    iget-object v6, v4, Lcom/apple/android/music/library2/LibraryTabbedContentFragment;->f:Lq8/H4;

    .line 464
    .line 465
    if-eqz v6, :cond_19

    .line 466
    .line 467
    sget-object v7, Landroidx/databinding/g;->b:Lq8/W2;

    .line 468
    .line 469
    const v8, 0x7f0d001e

    .line 470
    .line 471
    .line 472
    iget-object v6, v6, Lq8/H4;->X:Landroid/widget/FrameLayout;

    .line 473
    .line 474
    invoke-static {v5, v8, v6, v0, v7}, Landroidx/databinding/g;->d(Landroid/view/LayoutInflater;ILandroid/view/ViewGroup;ZLandroidx/databinding/f;)Landroidx/databinding/ViewDataBinding;

    .line 475
    .line 476
    .line 477
    move-result-object v0

    .line 478
    invoke-static {v0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 479
    .line 480
    .line 481
    check-cast v0, Lq8/e;

    .line 482
    .line 483
    move-object v8, v0

    .line 484
    goto :goto_c

    .line 485
    :cond_19
    invoke-static {v9}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 486
    .line 487
    .line 488
    throw v1

    .line 489
    :cond_1a
    check-cast v8, Lq8/e;

    .line 490
    .line 491
    :goto_c
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 492
    .line 493
    .line 494
    move-result-object v0

    .line 495
    invoke-virtual {v0, v2}, Landroid/content/res/Resources;->getDimension(I)F

    .line 496
    .line 497
    .line 498
    move-result v0

    .line 499
    invoke-virtual {v8, v0}, Lq8/e;->r0(F)V

    .line 500
    .line 501
    .line 502
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 503
    .line 504
    .line 505
    move-result-object v0

    .line 506
    const v2, 0x7f0705f8

    .line 507
    .line 508
    .line 509
    invoke-virtual {v0, v2}, Landroid/content/res/Resources;->getDimension(I)F

    .line 510
    .line 511
    .line 512
    move-result v0

    .line 513
    invoke-virtual {v8, v0}, Lq8/e;->v0(F)V

    .line 514
    .line 515
    .line 516
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 517
    .line 518
    .line 519
    move-result-object v0

    .line 520
    invoke-virtual {v0, v2}, Landroid/content/res/Resources;->getDimension(I)F

    .line 521
    .line 522
    .line 523
    move-result v0

    .line 524
    invoke-virtual {v8, v0}, Lq8/e;->s0(F)V

    .line 525
    .line 526
    .line 527
    iget v0, p1, LQ7/e;->c:I

    .line 528
    .line 529
    invoke-virtual {p0, v0}, Landroid/content/Context;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    .line 530
    .line 531
    .line 532
    move-result-object v0

    .line 533
    invoke-virtual {v8, v0}, Lq8/e;->t0(Landroid/graphics/drawable/Drawable;)V

    .line 534
    .line 535
    .line 536
    const v0, 0x7f0603f2

    .line 537
    .line 538
    .line 539
    invoke-virtual {p0, v0}, Landroid/content/Context;->getColor(I)I

    .line 540
    .line 541
    .line 542
    move-result p0

    .line 543
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 544
    .line 545
    .line 546
    move-result-object p0

    .line 547
    invoke-virtual {v8, p0}, Lq8/e;->u0(Ljava/lang/Integer;)V

    .line 548
    .line 549
    .line 550
    iget-object p0, p1, LQ7/e;->b:Ljava/lang/String;

    .line 551
    .line 552
    invoke-virtual {v8, p0}, Lq8/e;->setTitle(Ljava/lang/String;)V

    .line 553
    .line 554
    .line 555
    iget-object p0, p1, LQ7/e;->d:Ljava/lang/String;

    .line 556
    .line 557
    invoke-virtual {v8, p0}, Lq8/e;->setDescription(Ljava/lang/String;)V

    .line 558
    .line 559
    .line 560
    iget-object p0, p1, LQ7/e;->e:Ljava/lang/String;

    .line 561
    .line 562
    invoke-virtual {v8, p0}, Lq8/e;->p0(Ljava/lang/String;)V

    .line 563
    .line 564
    .line 565
    new-instance p0, Lcom/apple/android/music/commerce/fragments/g;

    .line 566
    .line 567
    invoke-direct {p0, p1, v3, v4}, Lcom/apple/android/music/commerce/fragments/g;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 568
    .line 569
    .line 570
    invoke-virtual {v8, p0}, Lq8/e;->o0(Landroid/view/View$OnClickListener;)V

    .line 571
    .line 572
    .line 573
    new-instance p0, Lcom/apple/android/music/library2/z;

    .line 574
    .line 575
    invoke-direct {p0, p1}, Lcom/apple/android/music/library2/z;-><init>(LQ7/e;)V

    .line 576
    .line 577
    .line 578
    invoke-virtual {v8, p0}, Lq8/e;->q0(Landroid/view/View$OnClickListener;)V

    .line 579
    .line 580
    .line 581
    goto :goto_d

    .line 582
    :cond_1b
    move-object v8, v1

    .line 583
    :cond_1c
    :goto_d
    if-eqz v8, :cond_1d

    .line 584
    .line 585
    iget-object p0, v8, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 586
    .line 587
    if-eqz p0, :cond_1d

    .line 588
    .line 589
    invoke-virtual {p0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 590
    .line 591
    .line 592
    move-result-object p0

    .line 593
    goto :goto_e

    .line 594
    :cond_1d
    move-object p0, v1

    .line 595
    :goto_e
    iget-object p1, v4, Lcom/apple/android/music/library2/LibraryTabbedContentFragment;->f:Lq8/H4;

    .line 596
    .line 597
    if-eqz p1, :cond_20

    .line 598
    .line 599
    iget-object p1, p1, Lq8/H4;->X:Landroid/widget/FrameLayout;

    .line 600
    .line 601
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 602
    .line 603
    .line 604
    move-result p0

    .line 605
    if-nez p0, :cond_22

    .line 606
    .line 607
    iget-object p0, v4, Lcom/apple/android/music/library2/LibraryTabbedContentFragment;->f:Lq8/H4;

    .line 608
    .line 609
    if-eqz p0, :cond_1f

    .line 610
    .line 611
    iget-object p0, p0, Lq8/H4;->X:Landroid/widget/FrameLayout;

    .line 612
    .line 613
    invoke-virtual {p0}, Landroid/view/ViewGroup;->removeAllViews()V

    .line 614
    .line 615
    .line 616
    if-eqz v8, :cond_22

    .line 617
    .line 618
    iget-object p0, v4, Lcom/apple/android/music/library2/LibraryTabbedContentFragment;->f:Lq8/H4;

    .line 619
    .line 620
    if-eqz p0, :cond_1e

    .line 621
    .line 622
    iget-object p0, p0, Lq8/H4;->X:Landroid/widget/FrameLayout;

    .line 623
    .line 624
    iget-object p1, v8, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 625
    .line 626
    invoke-virtual {p0, p1}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 627
    .line 628
    .line 629
    goto :goto_f

    .line 630
    :cond_1e
    invoke-static {v9}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 631
    .line 632
    .line 633
    throw v1

    .line 634
    :cond_1f
    invoke-static {v9}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 635
    .line 636
    .line 637
    throw v1

    .line 638
    :cond_20
    invoke-static {v9}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 639
    .line 640
    .line 641
    throw v1

    .line 642
    :cond_21
    invoke-static {v9}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 643
    .line 644
    .line 645
    throw v1

    .line 646
    :cond_22
    :goto_f
    return-void

    .line 647
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
