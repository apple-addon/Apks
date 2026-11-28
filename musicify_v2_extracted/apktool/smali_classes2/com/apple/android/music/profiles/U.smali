.class public final synthetic Lcom/apple/android/music/profiles/U;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroidx/lifecycle/K;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/profiles/GenericProfileFragment;


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/profiles/GenericProfileFragment;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/profiles/U;->a:Lcom/apple/android/music/profiles/GenericProfileFragment;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final onChanged(Ljava/lang/Object;)V
    .locals 8

    .line 1
    const/4 v0, 0x3

    .line 2
    const/4 v1, 0x1

    .line 3
    check-cast p1, Lcom/apple/android/music/common/T0;

    .line 4
    .line 5
    sget v2, Lcom/apple/android/music/profiles/GenericProfileFragment;->y:I

    .line 6
    .line 7
    const-string v2, "profileResult"

    .line 8
    .line 9
    invoke-static {p1, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    iget-object v2, p1, Lcom/apple/android/music/common/T0;->a:Lcom/apple/android/music/common/U0;

    .line 13
    .line 14
    if-nez v2, :cond_0

    .line 15
    .line 16
    const/4 v2, -0x1

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    sget-object v3, Lcom/apple/android/music/profiles/GenericProfileFragment$a;->a:[I

    .line 19
    .line 20
    invoke-virtual {v2}, Ljava/lang/Enum;->ordinal()I

    .line 21
    .line 22
    .line 23
    move-result v2

    .line 24
    aget v2, v3, v2

    .line 25
    .line 26
    :goto_0
    iget-object p0, p0, Lcom/apple/android/music/profiles/U;->a:Lcom/apple/android/music/profiles/GenericProfileFragment;

    .line 27
    .line 28
    const/4 v3, 0x0

    .line 29
    if-eq v2, v1, :cond_7

    .line 30
    .line 31
    const/4 v4, 0x2

    .line 32
    if-eq v2, v4, :cond_7

    .line 33
    .line 34
    if-eq v2, v0, :cond_5

    .line 35
    .line 36
    const/4 p1, 0x4

    .line 37
    if-eq v2, p1, :cond_3

    .line 38
    .line 39
    const/4 p1, 0x5

    .line 40
    if-eq v2, p1, :cond_1

    .line 41
    .line 42
    invoke-static {}, LC3/k;->e()V

    .line 43
    .line 44
    .line 45
    return-void

    .line 46
    :cond_1
    invoke-virtual {p0}, Lcom/apple/android/music/common/fragment/a;->getLoader()Lcom/apple/android/music/common/views/Loader;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    invoke-virtual {p1}, Lcom/apple/android/music/common/views/Loader;->b()V

    .line 51
    .line 52
    .line 53
    invoke-virtual {p0}, Lcom/apple/android/music/profiles/GenericProfileFragment;->v1()Z

    .line 54
    .line 55
    .line 56
    move-result p1

    .line 57
    if-nez p1, :cond_2

    .line 58
    .line 59
    invoke-virtual {p0, v1}, Lcom/apple/android/music/common/fragment/a;->showResponseErrorPage(Z)V

    .line 60
    .line 61
    .line 62
    return-void

    .line 63
    :cond_2
    invoke-static {}, LC3/k;->e()V

    .line 64
    .line 65
    .line 66
    return-void

    .line 67
    :cond_3
    invoke-virtual {p0}, Lcom/apple/android/music/common/fragment/a;->getLoader()Lcom/apple/android/music/common/views/Loader;

    .line 68
    .line 69
    .line 70
    move-result-object p1

    .line 71
    invoke-virtual {p1}, Lcom/apple/android/music/common/views/Loader;->b()V

    .line 72
    .line 73
    .line 74
    invoke-virtual {p0}, Lcom/apple/android/music/profiles/GenericProfileFragment;->v1()Z

    .line 75
    .line 76
    .line 77
    move-result p1

    .line 78
    if-nez p1, :cond_4

    .line 79
    .line 80
    invoke-virtual {p0, v3}, Lcom/apple/android/music/common/fragment/a;->showResponseErrorPage(Z)V

    .line 81
    .line 82
    .line 83
    return-void

    .line 84
    :cond_4
    invoke-static {}, LC3/k;->e()V

    .line 85
    .line 86
    .line 87
    return-void

    .line 88
    :cond_5
    invoke-virtual {p0}, Lcom/apple/android/music/common/fragment/a;->getLoader()Lcom/apple/android/music/common/views/Loader;

    .line 89
    .line 90
    .line 91
    move-result-object p1

    .line 92
    invoke-virtual {p1}, Lcom/apple/android/music/common/views/Loader;->b()V

    .line 93
    .line 94
    .line 95
    invoke-virtual {p0}, Lcom/apple/android/music/profiles/GenericProfileFragment;->v1()Z

    .line 96
    .line 97
    .line 98
    move-result p1

    .line 99
    if-nez p1, :cond_6

    .line 100
    .line 101
    invoke-virtual {p0}, Lcom/apple/android/music/common/fragment/a;->showNetworkErrorPage()V

    .line 102
    .line 103
    .line 104
    return-void

    .line 105
    :cond_6
    invoke-static {}, LC3/k;->e()V

    .line 106
    .line 107
    .line 108
    return-void

    .line 109
    :cond_7
    iget-object p1, p1, Lcom/apple/android/music/common/T0;->c:Ljava/lang/Object;

    .line 110
    .line 111
    move-object v2, p1

    .line 112
    check-cast v2, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 113
    .line 114
    const/4 v4, 0x0

    .line 115
    if-eqz v2, :cond_8

    .line 116
    .line 117
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 118
    .line 119
    .line 120
    move-result-object v5

    .line 121
    goto :goto_1

    .line 122
    :cond_8
    move-object v5, v4

    .line 123
    :goto_1
    invoke-virtual {p0}, Lcom/apple/android/music/profiles/GenericProfileFragment;->getVm()Lcom/apple/android/music/profiles/GenericProfileViewModel;

    .line 124
    .line 125
    .line 126
    move-result-object v6

    .line 127
    invoke-virtual {v6}, Lcom/apple/android/music/profiles/GenericProfileViewModel;->getId()Ljava/lang/String;

    .line 128
    .line 129
    .line 130
    move-result-object v6

    .line 131
    invoke-static {v5, v6}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 132
    .line 133
    .line 134
    move-result v5

    .line 135
    if-eqz v5, :cond_b

    .line 136
    .line 137
    invoke-virtual {p0}, Lcom/apple/android/music/common/fragment/a;->getLoader()Lcom/apple/android/music/common/views/Loader;

    .line 138
    .line 139
    .line 140
    move-result-object v5

    .line 141
    invoke-virtual {v5}, Lcom/apple/android/music/common/views/Loader;->b()V

    .line 142
    .line 143
    .line 144
    iget-object v5, p0, Lcom/apple/android/music/profiles/GenericProfileFragment;->e:Lcom/apple/android/music/profiles/BaseProfileEpoxyController;

    .line 145
    .line 146
    if-eqz v5, :cond_a

    .line 147
    .line 148
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->isAddMusicMode()Z

    .line 149
    .line 150
    .line 151
    move-result v6

    .line 152
    invoke-static {v6}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 153
    .line 154
    .line 155
    move-result-object v6

    .line 156
    invoke-virtual {p0}, Lcom/apple/android/music/profiles/GenericProfileFragment;->getVm()Lcom/apple/android/music/profiles/GenericProfileViewModel;

    .line 157
    .line 158
    .line 159
    move-result-object v7

    .line 160
    invoke-virtual {v7}, Lcom/apple/android/music/profiles/GenericProfileViewModel;->getSelectedItemIds()Ljava/util/Set;

    .line 161
    .line 162
    .line 163
    move-result-object v7

    .line 164
    invoke-virtual {v5, p1, v6, v7}, Lcom/airbnb/epoxy/Typed3EpoxyController;->setData(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 165
    .line 166
    .line 167
    invoke-virtual {p0, v2}, Lcom/apple/android/music/profiles/GenericProfileFragment;->A1(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 168
    .line 169
    .line 170
    sget-object p1, Lcom/apple/android/music/metrics/b;->INSTANCE:Lcom/apple/android/music/metrics/b;

    .line 171
    .line 172
    invoke-static {p0, v4}, Lcom/apple/android/music/metrics/c;->i(Ljava/lang/Object;Ljava/util/Map;)V

    .line 173
    .line 174
    .line 175
    invoke-virtual {p0}, Lcom/apple/android/music/profiles/GenericProfileFragment;->getVm()Lcom/apple/android/music/profiles/GenericProfileViewModel;

    .line 176
    .line 177
    .line 178
    move-result-object p1

    .line 179
    invoke-virtual {p1}, Lcom/apple/android/music/profiles/GenericProfileViewModel;->getData()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 180
    .line 181
    .line 182
    move-result-object p1

    .line 183
    if-eqz p1, :cond_9

    .line 184
    .line 185
    invoke-virtual {p0}, Lcom/apple/android/music/profiles/GenericProfileFragment;->getVm()Lcom/apple/android/music/profiles/GenericProfileViewModel;

    .line 186
    .line 187
    .line 188
    move-result-object v2

    .line 189
    invoke-virtual {v2}, Lcom/apple/android/music/profiles/GenericProfileViewModel;->getInvalidateMenuOptions()Landroidx/lifecycle/MutableLiveData;

    .line 190
    .line 191
    .line 192
    move-result-object v2

    .line 193
    sget-object v5, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 194
    .line 195
    invoke-virtual {v2, v5}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 196
    .line 197
    .line 198
    invoke-virtual {p0}, Lcom/apple/android/music/profiles/GenericProfileFragment;->getVm()Lcom/apple/android/music/profiles/GenericProfileViewModel;

    .line 199
    .line 200
    .line 201
    move-result-object v2

    .line 202
    invoke-virtual {v2, p1}, Lcom/apple/android/music/profiles/GenericProfileViewModel;->getArtistInFavorites(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 203
    .line 204
    .line 205
    :cond_9
    invoke-virtual {p0}, Lcom/apple/android/music/profiles/GenericProfileFragment;->getVm()Lcom/apple/android/music/profiles/GenericProfileViewModel;

    .line 206
    .line 207
    .line 208
    move-result-object p1

    .line 209
    sget-object v2, Lcom/apple/android/music/profiles/GenericProfileViewModel$a;->PLAYABLE_DEFAULT_CONTENT:Lcom/apple/android/music/profiles/GenericProfileViewModel$a;

    .line 210
    .line 211
    invoke-virtual {p1, v2}, Lcom/apple/android/music/profiles/GenericProfileViewModel;->getPageResponse(Lcom/apple/android/music/profiles/GenericProfileViewModel$a;)V

    .line 212
    .line 213
    .line 214
    goto :goto_2

    .line 215
    :cond_a
    const-string p0, "controller"

    .line 216
    .line 217
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 218
    .line 219
    .line 220
    throw v4

    .line 221
    :cond_b
    :goto_2
    invoke-static {}, Lja/c;->c()Z

    .line 222
    .line 223
    .line 224
    move-result p1

    .line 225
    const-string v2, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams"

    .line 226
    .line 227
    const-string v5, "mBinding"

    .line 228
    .line 229
    if-nez p1, :cond_10

    .line 230
    .line 231
    invoke-virtual {p0}, Lcom/apple/android/music/profiles/GenericProfileFragment;->getVm()Lcom/apple/android/music/profiles/GenericProfileViewModel;

    .line 232
    .line 233
    .line 234
    move-result-object p1

    .line 235
    invoke-virtual {p1}, Lcom/apple/android/music/profiles/GenericProfileViewModel;->getData()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 236
    .line 237
    .line 238
    move-result-object p1

    .line 239
    invoke-virtual {p0, p1}, Lcom/apple/android/music/profiles/GenericProfileFragment;->t1(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z

    .line 240
    .line 241
    .line 242
    move-result p1

    .line 243
    if-eqz p1, :cond_c

    .line 244
    .line 245
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getMainViewModel()Lcom/apple/android/music/common/MainActivityViewModel;

    .line 246
    .line 247
    .line 248
    move-result-object p1

    .line 249
    invoke-virtual {p1}, Lcom/apple/android/music/common/SystemBarsAwareViewModel;->getLiveStatusBarHeight()Landroidx/lifecycle/MutableLiveData;

    .line 250
    .line 251
    .line 252
    move-result-object p1

    .line 253
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 254
    .line 255
    .line 256
    move-result-object v6

    .line 257
    new-instance v7, Lb9/m;

    .line 258
    .line 259
    invoke-direct {v7, p0, v0}, Lb9/m;-><init>(Ljava/lang/Object;I)V

    .line 260
    .line 261
    .line 262
    new-instance v0, Lcom/apple/android/music/profiles/GenericProfileFragment$sam$androidx_lifecycle_Observer$0;

    .line 263
    .line 264
    invoke-direct {v0, v7}, Lcom/apple/android/music/profiles/GenericProfileFragment$sam$androidx_lifecycle_Observer$0;-><init>(Loi/l;)V

    .line 265
    .line 266
    .line 267
    invoke-virtual {p1, v6, v0}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 268
    .line 269
    .line 270
    goto :goto_3

    .line 271
    :cond_c
    iget-object p1, p0, Lcom/apple/android/music/profiles/GenericProfileFragment;->d:Landroid/view/View;

    .line 272
    .line 273
    if-eqz p1, :cond_f

    .line 274
    .line 275
    invoke-virtual {p1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 276
    .line 277
    .line 278
    move-result-object v0

    .line 279
    if-eqz v0, :cond_e

    .line 280
    .line 281
    check-cast v0, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 282
    .line 283
    iput v3, v0, Landroid/view/ViewGroup$MarginLayoutParams;->topMargin:I

    .line 284
    .line 285
    invoke-virtual {p1, v0}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 286
    .line 287
    .line 288
    :goto_3
    iget-object p1, p0, Lcom/apple/android/music/profiles/GenericProfileFragment;->a:Lq8/I0;

    .line 289
    .line 290
    if-eqz p1, :cond_d

    .line 291
    .line 292
    iget-object p1, p1, Lq8/I0;->Z:Lq8/T0;

    .line 293
    .line 294
    iget-object p1, p1, Lq8/T0;->Y:Landroid/widget/ImageView;

    .line 295
    .line 296
    new-instance v0, Lbb/c;

    .line 297
    .line 298
    invoke-direct {v0, p0, v1}, Lbb/c;-><init>(Ljava/lang/Object;I)V

    .line 299
    .line 300
    .line 301
    invoke-virtual {p1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 302
    .line 303
    .line 304
    goto :goto_4

    .line 305
    :cond_d
    invoke-static {v5}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 306
    .line 307
    .line 308
    throw v4

    .line 309
    :cond_e
    new-instance p0, Ljava/lang/NullPointerException;

    .line 310
    .line 311
    invoke-direct {p0, v2}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 312
    .line 313
    .line 314
    throw p0

    .line 315
    :cond_f
    const-string p0, "classicalPrestoTooltipViewLayout"

    .line 316
    .line 317
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 318
    .line 319
    .line 320
    throw v4

    .line 321
    :cond_10
    :goto_4
    invoke-static {}, Lja/c;->d()Z

    .line 322
    .line 323
    .line 324
    move-result p1

    .line 325
    if-nez p1, :cond_15

    .line 326
    .line 327
    invoke-virtual {p0}, Lcom/apple/android/music/profiles/GenericProfileFragment;->getVm()Lcom/apple/android/music/profiles/GenericProfileViewModel;

    .line 328
    .line 329
    .line 330
    move-result-object p1

    .line 331
    invoke-virtual {p1}, Lcom/apple/android/music/profiles/GenericProfileViewModel;->getData()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 332
    .line 333
    .line 334
    move-result-object p1

    .line 335
    invoke-virtual {p0, p1}, Lcom/apple/android/music/profiles/GenericProfileFragment;->t1(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z

    .line 336
    .line 337
    .line 338
    move-result p1

    .line 339
    if-eqz p1, :cond_11

    .line 340
    .line 341
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getMainViewModel()Lcom/apple/android/music/common/MainActivityViewModel;

    .line 342
    .line 343
    .line 344
    move-result-object p1

    .line 345
    invoke-virtual {p1}, Lcom/apple/android/music/common/SystemBarsAwareViewModel;->getLiveStatusBarHeight()Landroidx/lifecycle/MutableLiveData;

    .line 346
    .line 347
    .line 348
    move-result-object p1

    .line 349
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 350
    .line 351
    .line 352
    move-result-object v0

    .line 353
    new-instance v2, LU5/G;

    .line 354
    .line 355
    const/4 v3, 0x6

    .line 356
    invoke-direct {v2, p0, v3}, LU5/G;-><init>(Ljava/lang/Object;I)V

    .line 357
    .line 358
    .line 359
    new-instance v3, Lcom/apple/android/music/profiles/GenericProfileFragment$sam$androidx_lifecycle_Observer$0;

    .line 360
    .line 361
    invoke-direct {v3, v2}, Lcom/apple/android/music/profiles/GenericProfileFragment$sam$androidx_lifecycle_Observer$0;-><init>(Loi/l;)V

    .line 362
    .line 363
    .line 364
    invoke-virtual {p1, v0, v3}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 365
    .line 366
    .line 367
    goto :goto_5

    .line 368
    :cond_11
    iget-object p1, p0, Lcom/apple/android/music/profiles/GenericProfileFragment;->c:Landroid/view/View;

    .line 369
    .line 370
    if-eqz p1, :cond_14

    .line 371
    .line 372
    invoke-virtual {p1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 373
    .line 374
    .line 375
    move-result-object v0

    .line 376
    if-eqz v0, :cond_13

    .line 377
    .line 378
    check-cast v0, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 379
    .line 380
    iput v3, v0, Landroid/view/ViewGroup$MarginLayoutParams;->topMargin:I

    .line 381
    .line 382
    invoke-virtual {p1, v0}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 383
    .line 384
    .line 385
    :goto_5
    iget-object p1, p0, Lcom/apple/android/music/profiles/GenericProfileFragment;->a:Lq8/I0;

    .line 386
    .line 387
    if-eqz p1, :cond_12

    .line 388
    .line 389
    iget-object p1, p1, Lq8/I0;->Y:Lq8/T0;

    .line 390
    .line 391
    iget-object p1, p1, Lq8/T0;->Y:Landroid/widget/ImageView;

    .line 392
    .line 393
    new-instance v0, Lcom/apple/android/music/library2/w;

    .line 394
    .line 395
    invoke-direct {v0, p0, v1}, Lcom/apple/android/music/library2/w;-><init>(Ljava/lang/Object;I)V

    .line 396
    .line 397
    .line 398
    invoke-virtual {p1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 399
    .line 400
    .line 401
    return-void

    .line 402
    :cond_12
    invoke-static {v5}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 403
    .line 404
    .line 405
    throw v4

    .line 406
    :cond_13
    new-instance p0, Ljava/lang/NullPointerException;

    .line 407
    .line 408
    invoke-direct {p0, v2}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 409
    .line 410
    .line 411
    throw p0

    .line 412
    :cond_14
    const-string p0, "favoriteToolbarTooltipViewLayout"

    .line 413
    .line 414
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 415
    .line 416
    .line 417
    throw v4

    .line 418
    :cond_15
    return-void
.end method
