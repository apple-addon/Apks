.class public final synthetic LE5/a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, LE5/a;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LE5/a;->b:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x1

    .line 5
    iget-object v3, v0, LE5/a;->b:Ljava/lang/Object;

    .line 6
    .line 7
    iget v0, v0, LE5/a;->a:I

    .line 8
    .line 9
    packed-switch v0, :pswitch_data_0

    .line 10
    .line 11
    .line 12
    check-cast v3, Lcom/apple/android/music/replayinapp/ReplayRoomFragment;

    .line 13
    .line 14
    invoke-static {v3}, Lcom/apple/android/music/replayinapp/ReplayRoomFragment;->E1(Lcom/apple/android/music/replayinapp/ReplayRoomFragment;)Lkotlin/Unit;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    return-object v0

    .line 19
    :pswitch_0
    check-cast v3, Lw0/N4;

    .line 20
    .line 21
    invoke-interface {v3}, Lw0/N4;->b()V

    .line 22
    .line 23
    .line 24
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 25
    .line 26
    return-object v0

    .line 27
    :pswitch_1
    check-cast v3, Lcom/apple/mediaservices/amskit/network/HTTPResponse;

    .line 28
    .line 29
    invoke-static {v3}, Lcom/apple/mediaservices/amskit/network/HTTPResponse;->j(Lcom/apple/mediaservices/amskit/network/HTTPResponse;)I

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    return-object v0

    .line 38
    :pswitch_2
    check-cast v3, Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl;

    .line 39
    .line 40
    invoke-static {v3}, Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl;->j(Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl;)Lcom/apple/mediaservices/amskit/idms/IdMSBagService$Environment;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    return-object v0

    .line 45
    :pswitch_3
    sget v0, Lcom/apple/android/music/room/MultiRoomFragment;->f:I

    .line 46
    .line 47
    check-cast v3, Lcom/apple/android/music/room/MultiRoomFragment;

    .line 48
    .line 49
    invoke-virtual {v3}, Lcom/apple/android/music/common/BaseActivityFragment;->getFloatingElementsViewModel()Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    invoke-virtual {v0, v2}, Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;->setTopGradientVisible(Z)V

    .line 54
    .line 55
    .line 56
    invoke-virtual {v3}, Lcom/apple/android/music/common/BaseActivityFragment;->getFloatingElementsViewModel()Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    sget-object v1, Lcom/apple/android/music/viewmodel/h;->AUTO:Lcom/apple/android/music/viewmodel/h;

    .line 61
    .line 62
    invoke-virtual {v0, v1}, Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;->setSystemBarAppearance(Lcom/apple/android/music/viewmodel/h;)V

    .line 63
    .line 64
    .line 65
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 66
    .line 67
    return-object v0

    .line 68
    :pswitch_4
    check-cast v3, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 69
    .line 70
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 71
    .line 72
    .line 73
    move-result-object v0

    .line 74
    if-eqz v0, :cond_0

    .line 75
    .line 76
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->getPinAction()I

    .line 77
    .line 78
    .line 79
    move-result v1

    .line 80
    :cond_0
    new-instance v0, Lz0/A0;

    .line 81
    .line 82
    invoke-direct {v0, v1}, Lz0/A0;-><init>(I)V

    .line 83
    .line 84
    .line 85
    return-object v0

    .line 86
    :pswitch_5
    check-cast v3, Landroidx/navigation/fragment/NavHostFragment;

    .line 87
    .line 88
    invoke-virtual {v3}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 89
    .line 90
    .line 91
    move-result-object v0

    .line 92
    if-eqz v0, :cond_18

    .line 93
    .line 94
    new-instance v4, LO4/J;

    .line 95
    .line 96
    invoke-direct {v4, v0}, LO4/w;-><init>(Landroid/content/Context;)V

    .line 97
    .line 98
    .line 99
    iget-object v5, v4, LO4/w;->b:LR4/m;

    .line 100
    .line 101
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 102
    .line 103
    .line 104
    iget-object v6, v5, LR4/m;->n:Landroidx/lifecycle/C;

    .line 105
    .line 106
    invoke-virtual {v3, v6}, Landroidx/fragment/app/o;->equals(Ljava/lang/Object;)Z

    .line 107
    .line 108
    .line 109
    move-result v6

    .line 110
    if-eqz v6, :cond_1

    .line 111
    .line 112
    goto :goto_0

    .line 113
    :cond_1
    iget-object v6, v5, LR4/m;->n:Landroidx/lifecycle/C;

    .line 114
    .line 115
    iget-object v7, v5, LR4/m;->r:LR4/g;

    .line 116
    .line 117
    if-eqz v6, :cond_2

    .line 118
    .line 119
    invoke-interface {v6}, Landroidx/lifecycle/C;->getLifecycle()Landroidx/lifecycle/u;

    .line 120
    .line 121
    .line 122
    move-result-object v6

    .line 123
    if-eqz v6, :cond_2

    .line 124
    .line 125
    invoke-virtual {v6, v7}, Landroidx/lifecycle/u;->d(Landroidx/lifecycle/B;)V

    .line 126
    .line 127
    .line 128
    :cond_2
    iput-object v3, v5, LR4/m;->n:Landroidx/lifecycle/C;

    .line 129
    .line 130
    invoke-interface {v3}, Landroidx/lifecycle/C;->getLifecycle()Landroidx/lifecycle/u;

    .line 131
    .line 132
    .line 133
    move-result-object v6

    .line 134
    invoke-virtual {v6, v7}, Landroidx/lifecycle/u;->a(Landroidx/lifecycle/B;)V

    .line 135
    .line 136
    .line 137
    :goto_0
    invoke-virtual {v3}, Landroidx/fragment/app/o;->getViewModelStore()Landroidx/lifecycle/f0;

    .line 138
    .line 139
    .line 140
    move-result-object v6

    .line 141
    const-string v7, "<get-viewModelStore>(...)"

    .line 142
    .line 143
    invoke-static {v6, v7}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 144
    .line 145
    .line 146
    iget-object v7, v5, LR4/m;->o:Landroidx/navigation/NavControllerViewModel;

    .line 147
    .line 148
    sget-object v8, Landroidx/navigation/NavControllerViewModel;->Companion:Landroidx/navigation/NavControllerViewModel$a;

    .line 149
    .line 150
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 151
    .line 152
    .line 153
    invoke-static {v6}, Landroidx/navigation/NavControllerViewModel$a;->a(Landroidx/lifecycle/f0;)Landroidx/navigation/NavControllerViewModel;

    .line 154
    .line 155
    .line 156
    move-result-object v8

    .line 157
    invoke-static {v7, v8}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 158
    .line 159
    .line 160
    move-result v7

    .line 161
    if-eqz v7, :cond_3

    .line 162
    .line 163
    goto :goto_1

    .line 164
    :cond_3
    iget-object v7, v5, LR4/m;->f:Lbi/l;

    .line 165
    .line 166
    invoke-virtual {v7}, Lbi/l;->isEmpty()Z

    .line 167
    .line 168
    .line 169
    move-result v7

    .line 170
    if-eqz v7, :cond_17

    .line 171
    .line 172
    invoke-static {v6}, Landroidx/navigation/NavControllerViewModel$a;->a(Landroidx/lifecycle/f0;)Landroidx/navigation/NavControllerViewModel;

    .line 173
    .line 174
    .line 175
    move-result-object v6

    .line 176
    iput-object v6, v5, LR4/m;->o:Landroidx/navigation/NavControllerViewModel;

    .line 177
    .line 178
    :goto_1
    new-instance v6, Landroidx/navigation/fragment/b;

    .line 179
    .line 180
    invoke-virtual {v3}, Landroidx/fragment/app/o;->requireContext()Landroid/content/Context;

    .line 181
    .line 182
    .line 183
    move-result-object v7

    .line 184
    const-string v8, "requireContext(...)"

    .line 185
    .line 186
    invoke-static {v7, v8}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 187
    .line 188
    .line 189
    invoke-virtual {v3}, Landroidx/fragment/app/o;->getChildFragmentManager()Landroidx/fragment/app/G;

    .line 190
    .line 191
    .line 192
    move-result-object v9

    .line 193
    const-string v10, "getChildFragmentManager(...)"

    .line 194
    .line 195
    invoke-static {v9, v10}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 196
    .line 197
    .line 198
    invoke-direct {v6, v7, v9}, Landroidx/navigation/fragment/b;-><init>(Landroid/content/Context;Landroidx/fragment/app/G;)V

    .line 199
    .line 200
    .line 201
    iget-object v7, v5, LR4/m;->s:LO4/T;

    .line 202
    .line 203
    invoke-virtual {v7, v6}, LO4/T;->a(LO4/S;)V

    .line 204
    .line 205
    .line 206
    new-instance v6, Landroidx/navigation/fragment/FragmentNavigator;

    .line 207
    .line 208
    invoke-virtual {v3}, Landroidx/fragment/app/o;->requireContext()Landroid/content/Context;

    .line 209
    .line 210
    .line 211
    move-result-object v9

    .line 212
    invoke-static {v9, v8}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 213
    .line 214
    .line 215
    invoke-virtual {v3}, Landroidx/fragment/app/o;->getChildFragmentManager()Landroidx/fragment/app/G;

    .line 216
    .line 217
    .line 218
    move-result-object v8

    .line 219
    invoke-static {v8, v10}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 220
    .line 221
    .line 222
    invoke-virtual {v3}, Landroidx/fragment/app/o;->getId()I

    .line 223
    .line 224
    .line 225
    move-result v10

    .line 226
    if-eqz v10, :cond_4

    .line 227
    .line 228
    const/4 v11, -0x1

    .line 229
    if-eq v10, v11, :cond_4

    .line 230
    .line 231
    goto :goto_2

    .line 232
    :cond_4
    const v10, 0x7f0a0827

    .line 233
    .line 234
    .line 235
    :goto_2
    invoke-direct {v6, v9, v8, v10}, Landroidx/navigation/fragment/FragmentNavigator;-><init>(Landroid/content/Context;Landroidx/fragment/app/G;I)V

    .line 236
    .line 237
    .line 238
    invoke-virtual {v7, v6}, LO4/T;->a(LO4/S;)V

    .line 239
    .line 240
    .line 241
    invoke-virtual {v3}, Landroidx/fragment/app/o;->getSavedStateRegistry()Lk5/c;

    .line 242
    .line 243
    .line 244
    move-result-object v6

    .line 245
    const-string v7, "android-support-nav:fragment:navControllerState"

    .line 246
    .line 247
    invoke-virtual {v6, v7}, Lk5/c;->a(Ljava/lang/String;)Landroid/os/Bundle;

    .line 248
    .line 249
    .line 250
    move-result-object v6

    .line 251
    if-eqz v6, :cond_11

    .line 252
    .line 253
    invoke-virtual {v0}, Landroid/content/Context;->getClassLoader()Ljava/lang/ClassLoader;

    .line 254
    .line 255
    .line 256
    move-result-object v0

    .line 257
    invoke-virtual {v6, v0}, Landroid/os/Bundle;->setClassLoader(Ljava/lang/ClassLoader;)V

    .line 258
    .line 259
    .line 260
    const-string v0, "android-support-nav:controller:navigatorState"

    .line 261
    .line 262
    invoke-virtual {v6, v0}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 263
    .line 264
    .line 265
    move-result v9

    .line 266
    if-eqz v9, :cond_5

    .line 267
    .line 268
    invoke-static {v0, v6}, Lk5/b;->b(Ljava/lang/String;Landroid/os/Bundle;)Landroid/os/Bundle;

    .line 269
    .line 270
    .line 271
    move-result-object v0

    .line 272
    goto :goto_3

    .line 273
    :cond_5
    const/4 v0, 0x0

    .line 274
    :goto_3
    iput-object v0, v5, LR4/m;->d:Landroid/os/Bundle;

    .line 275
    .line 276
    const-string v0, "android-support-nav:controller:backStack"

    .line 277
    .line 278
    invoke-virtual {v6, v0}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 279
    .line 280
    .line 281
    move-result v9

    .line 282
    if-eqz v9, :cond_6

    .line 283
    .line 284
    invoke-static {v0, v6}, Lk5/b;->c(Ljava/lang/String;Landroid/os/Bundle;)Ljava/util/ArrayList;

    .line 285
    .line 286
    .line 287
    move-result-object v0

    .line 288
    new-array v9, v1, [Landroid/os/Bundle;

    .line 289
    .line 290
    invoke-interface {v0, v9}, Ljava/util/Collection;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 291
    .line 292
    .line 293
    move-result-object v0

    .line 294
    check-cast v0, [Landroid/os/Bundle;

    .line 295
    .line 296
    goto :goto_4

    .line 297
    :cond_6
    const/4 v0, 0x0

    .line 298
    :goto_4
    iput-object v0, v5, LR4/m;->e:[Landroid/os/Bundle;

    .line 299
    .line 300
    iget-object v0, v5, LR4/m;->m:Ljava/util/LinkedHashMap;

    .line 301
    .line 302
    invoke-virtual {v0}, Ljava/util/LinkedHashMap;->clear()V

    .line 303
    .line 304
    .line 305
    const-string v9, "android-support-nav:controller:backStackDestIds"

    .line 306
    .line 307
    invoke-virtual {v6, v9}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 308
    .line 309
    .line 310
    move-result v10

    .line 311
    if-eqz v10, :cond_8

    .line 312
    .line 313
    const-string v10, "android-support-nav:controller:backStackIds"

    .line 314
    .line 315
    invoke-virtual {v6, v10}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 316
    .line 317
    .line 318
    move-result v11

    .line 319
    if-eqz v11, :cond_8

    .line 320
    .line 321
    invoke-virtual {v6, v9}, Landroid/os/BaseBundle;->getIntArray(Ljava/lang/String;)[I

    .line 322
    .line 323
    .line 324
    move-result-object v11

    .line 325
    if-eqz v11, :cond_a

    .line 326
    .line 327
    invoke-virtual {v6, v10}, Landroid/os/Bundle;->getStringArrayList(Ljava/lang/String;)Ljava/util/ArrayList;

    .line 328
    .line 329
    .line 330
    move-result-object v9

    .line 331
    if-eqz v9, :cond_9

    .line 332
    .line 333
    array-length v10, v11

    .line 334
    move v12, v1

    .line 335
    move v13, v12

    .line 336
    :goto_5
    if-ge v12, v10, :cond_8

    .line 337
    .line 338
    aget v14, v11, v12

    .line 339
    .line 340
    add-int/lit8 v15, v13, 0x1

    .line 341
    .line 342
    invoke-static {v14}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 343
    .line 344
    .line 345
    move-result-object v14

    .line 346
    const/16 p0, 0x0

    .line 347
    .line 348
    iget-object v8, v5, LR4/m;->l:Ljava/util/LinkedHashMap;

    .line 349
    .line 350
    move/from16 v16, v2

    .line 351
    .line 352
    invoke-interface {v9, v13}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 353
    .line 354
    .line 355
    move-result-object v2

    .line 356
    const-string v1, ""

    .line 357
    .line 358
    invoke-static {v2, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 359
    .line 360
    .line 361
    move-result v1

    .line 362
    if-nez v1, :cond_7

    .line 363
    .line 364
    invoke-interface {v9, v13}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 365
    .line 366
    .line 367
    move-result-object v1

    .line 368
    check-cast v1, Ljava/lang/String;

    .line 369
    .line 370
    goto :goto_6

    .line 371
    :cond_7
    move-object/from16 v1, p0

    .line 372
    .line 373
    :goto_6
    invoke-interface {v8, v14, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 374
    .line 375
    .line 376
    add-int/lit8 v12, v12, 0x1

    .line 377
    .line 378
    move v13, v15

    .line 379
    move/from16 v2, v16

    .line 380
    .line 381
    const/4 v1, 0x0

    .line 382
    goto :goto_5

    .line 383
    :cond_8
    move/from16 v16, v2

    .line 384
    .line 385
    const/16 p0, 0x0

    .line 386
    .line 387
    goto :goto_7

    .line 388
    :cond_9
    const/16 p0, 0x0

    .line 389
    .line 390
    invoke-static {v10}, LB3/h;->n(Ljava/lang/String;)V

    .line 391
    .line 392
    .line 393
    throw p0

    .line 394
    :cond_a
    const/16 p0, 0x0

    .line 395
    .line 396
    invoke-static {v9}, LB3/h;->n(Ljava/lang/String;)V

    .line 397
    .line 398
    .line 399
    throw p0

    .line 400
    :goto_7
    const-string v1, "android-support-nav:controller:backStackStates"

    .line 401
    .line 402
    invoke-virtual {v6, v1}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 403
    .line 404
    .line 405
    move-result v2

    .line 406
    if-eqz v2, :cond_e

    .line 407
    .line 408
    invoke-virtual {v6, v1}, Landroid/os/Bundle;->getStringArrayList(Ljava/lang/String;)Ljava/util/ArrayList;

    .line 409
    .line 410
    .line 411
    move-result-object v2

    .line 412
    if-eqz v2, :cond_d

    .line 413
    .line 414
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 415
    .line 416
    .line 417
    move-result-object v1

    .line 418
    :cond_b
    :goto_8
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 419
    .line 420
    .line 421
    move-result v2

    .line 422
    if-eqz v2, :cond_e

    .line 423
    .line 424
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 425
    .line 426
    .line 427
    move-result-object v2

    .line 428
    check-cast v2, Ljava/lang/String;

    .line 429
    .line 430
    new-instance v8, Ljava/lang/StringBuilder;

    .line 431
    .line 432
    const-string v9, "android-support-nav:controller:backStackStates:"

    .line 433
    .line 434
    invoke-direct {v8, v9}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 435
    .line 436
    .line 437
    invoke-virtual {v8, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 438
    .line 439
    .line 440
    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 441
    .line 442
    .line 443
    move-result-object v8

    .line 444
    const-string v10, "key"

    .line 445
    .line 446
    invoke-static {v8, v10}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 447
    .line 448
    .line 449
    invoke-virtual {v6, v8}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 450
    .line 451
    .line 452
    move-result v8

    .line 453
    if-eqz v8, :cond_b

    .line 454
    .line 455
    new-instance v8, Ljava/lang/StringBuilder;

    .line 456
    .line 457
    invoke-direct {v8, v9}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 458
    .line 459
    .line 460
    invoke-virtual {v8, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 461
    .line 462
    .line 463
    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 464
    .line 465
    .line 466
    move-result-object v8

    .line 467
    invoke-static {v8, v6}, Lk5/b;->c(Ljava/lang/String;Landroid/os/Bundle;)Ljava/util/ArrayList;

    .line 468
    .line 469
    .line 470
    move-result-object v8

    .line 471
    new-instance v9, Lbi/l;

    .line 472
    .line 473
    invoke-interface {v8}, Ljava/util/List;->size()I

    .line 474
    .line 475
    .line 476
    move-result v10

    .line 477
    invoke-direct {v9, v10}, Lbi/l;-><init>(I)V

    .line 478
    .line 479
    .line 480
    invoke-interface {v8}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 481
    .line 482
    .line 483
    move-result-object v8

    .line 484
    :goto_9
    invoke-interface {v8}, Ljava/util/Iterator;->hasNext()Z

    .line 485
    .line 486
    .line 487
    move-result v10

    .line 488
    if-eqz v10, :cond_c

    .line 489
    .line 490
    invoke-interface {v8}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 491
    .line 492
    .line 493
    move-result-object v10

    .line 494
    check-cast v10, Landroid/os/Bundle;

    .line 495
    .line 496
    new-instance v11, LO4/t;

    .line 497
    .line 498
    invoke-direct {v11, v10}, LO4/t;-><init>(Landroid/os/Bundle;)V

    .line 499
    .line 500
    .line 501
    invoke-virtual {v9, v11}, Lbi/l;->addLast(Ljava/lang/Object;)V

    .line 502
    .line 503
    .line 504
    goto :goto_9

    .line 505
    :cond_c
    invoke-interface {v0, v2, v9}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 506
    .line 507
    .line 508
    goto :goto_8

    .line 509
    :cond_d
    invoke-static {v1}, LB3/h;->n(Ljava/lang/String;)V

    .line 510
    .line 511
    .line 512
    throw p0

    .line 513
    :cond_e
    const-string v0, "android-support-nav:controller:deepLinkHandled"

    .line 514
    .line 515
    const/4 v1, 0x0

    .line 516
    invoke-virtual {v6, v0, v1}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;Z)Z

    .line 517
    .line 518
    .line 519
    move-result v2

    .line 520
    if-nez v2, :cond_f

    .line 521
    .line 522
    move/from16 v1, v16

    .line 523
    .line 524
    invoke-virtual {v6, v0, v1}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;Z)Z

    .line 525
    .line 526
    .line 527
    move-result v0

    .line 528
    if-ne v0, v1, :cond_f

    .line 529
    .line 530
    move-object/from16 v0, p0

    .line 531
    .line 532
    goto :goto_a

    .line 533
    :cond_f
    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 534
    .line 535
    .line 536
    move-result-object v0

    .line 537
    :goto_a
    if-eqz v0, :cond_10

    .line 538
    .line 539
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 540
    .line 541
    .line 542
    move-result v0

    .line 543
    goto :goto_b

    .line 544
    :cond_10
    const/4 v0, 0x0

    .line 545
    :goto_b
    iput-boolean v0, v4, LO4/w;->e:Z

    .line 546
    .line 547
    goto :goto_c

    .line 548
    :cond_11
    const/16 p0, 0x0

    .line 549
    .line 550
    :goto_c
    invoke-virtual {v3}, Landroidx/fragment/app/o;->getSavedStateRegistry()Lk5/c;

    .line 551
    .line 552
    .line 553
    move-result-object v0

    .line 554
    new-instance v1, Landroidx/navigation/fragment/h;

    .line 555
    .line 556
    invoke-direct {v1, v4}, Landroidx/navigation/fragment/h;-><init>(LO4/J;)V

    .line 557
    .line 558
    .line 559
    invoke-virtual {v0, v7, v1}, Lk5/c;->c(Ljava/lang/String;Lk5/c$b;)V

    .line 560
    .line 561
    .line 562
    invoke-virtual {v3}, Landroidx/fragment/app/o;->getSavedStateRegistry()Lk5/c;

    .line 563
    .line 564
    .line 565
    move-result-object v0

    .line 566
    const-string v1, "android-support-nav:fragment:graphId"

    .line 567
    .line 568
    invoke-virtual {v0, v1}, Lk5/c;->a(Ljava/lang/String;)Landroid/os/Bundle;

    .line 569
    .line 570
    .line 571
    move-result-object v0

    .line 572
    if-eqz v0, :cond_12

    .line 573
    .line 574
    invoke-virtual {v0, v1}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 575
    .line 576
    .line 577
    move-result v0

    .line 578
    iput v0, v3, Landroidx/navigation/fragment/NavHostFragment;->c:I

    .line 579
    .line 580
    :cond_12
    invoke-virtual {v3}, Landroidx/fragment/app/o;->getSavedStateRegistry()Lk5/c;

    .line 581
    .line 582
    .line 583
    move-result-object v0

    .line 584
    new-instance v2, Landroidx/navigation/fragment/i;

    .line 585
    .line 586
    invoke-direct {v2, v3}, Landroidx/navigation/fragment/i;-><init>(Landroidx/navigation/fragment/NavHostFragment;)V

    .line 587
    .line 588
    .line 589
    invoke-virtual {v0, v1, v2}, Lk5/c;->c(Ljava/lang/String;Lk5/c$b;)V

    .line 590
    .line 591
    .line 592
    iget v0, v3, Landroidx/navigation/fragment/NavHostFragment;->c:I

    .line 593
    .line 594
    if-eqz v0, :cond_13

    .line 595
    .line 596
    invoke-virtual {v4}, LO4/w;->c()LO4/K;

    .line 597
    .line 598
    .line 599
    move-result-object v1

    .line 600
    invoke-virtual {v1, v0}, LO4/K;->b(I)LO4/H;

    .line 601
    .line 602
    .line 603
    move-result-object v0

    .line 604
    move-object/from16 v2, p0

    .line 605
    .line 606
    invoke-virtual {v5, v0, v2}, LR4/m;->r(LO4/H;Landroid/os/Bundle;)V

    .line 607
    .line 608
    .line 609
    goto :goto_f

    .line 610
    :cond_13
    move-object/from16 v2, p0

    .line 611
    .line 612
    invoke-virtual {v3}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 613
    .line 614
    .line 615
    move-result-object v0

    .line 616
    if-eqz v0, :cond_14

    .line 617
    .line 618
    invoke-virtual {v0, v1}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 619
    .line 620
    .line 621
    move-result v1

    .line 622
    goto :goto_d

    .line 623
    :cond_14
    const/4 v1, 0x0

    .line 624
    :goto_d
    if-eqz v0, :cond_15

    .line 625
    .line 626
    const-string v2, "android-support-nav:fragment:startDestinationArgs"

    .line 627
    .line 628
    invoke-virtual {v0, v2}, Landroid/os/Bundle;->getBundle(Ljava/lang/String;)Landroid/os/Bundle;

    .line 629
    .line 630
    .line 631
    move-result-object v8

    .line 632
    goto :goto_e

    .line 633
    :cond_15
    move-object v8, v2

    .line 634
    :goto_e
    if-eqz v1, :cond_16

    .line 635
    .line 636
    invoke-virtual {v4}, LO4/w;->c()LO4/K;

    .line 637
    .line 638
    .line 639
    move-result-object v0

    .line 640
    invoke-virtual {v0, v1}, LO4/K;->b(I)LO4/H;

    .line 641
    .line 642
    .line 643
    move-result-object v0

    .line 644
    invoke-virtual {v5, v0, v8}, LR4/m;->r(LO4/H;Landroid/os/Bundle;)V

    .line 645
    .line 646
    .line 647
    :cond_16
    :goto_f
    return-object v4

    .line 648
    :cond_17
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 649
    .line 650
    const-string v1, "ViewModelStore should be set before setGraph call"

    .line 651
    .line 652
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 653
    .line 654
    .line 655
    throw v0

    .line 656
    :cond_18
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 657
    .line 658
    const-string v1, "NavController cannot be created before the fragment is attached"

    .line 659
    .line 660
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 661
    .line 662
    .line 663
    throw v0

    .line 664
    :pswitch_6
    check-cast v3, LWb/A;

    .line 665
    .line 666
    iget-object v0, v3, LWb/A;->e:Lz0/z0;

    .line 667
    .line 668
    invoke-virtual {v0}, Lz0/p1;->a()F

    .line 669
    .line 670
    .line 671
    move-result v0

    .line 672
    neg-float v0, v0

    .line 673
    iget-object v1, v3, LWb/A;->c:Lz0/A0;

    .line 674
    .line 675
    invoke-virtual {v1}, Lz0/q1;->p()I

    .line 676
    .line 677
    .line 678
    move-result v1

    .line 679
    invoke-virtual {v3}, LWb/A;->e()F

    .line 680
    .line 681
    .line 682
    move-result v2

    .line 683
    const/4 v4, 0x0

    .line 684
    cmpg-float v2, v2, v4

    .line 685
    .line 686
    if-nez v2, :cond_19

    .line 687
    .line 688
    const/4 v1, 0x0

    .line 689
    goto :goto_10

    .line 690
    :cond_19
    invoke-virtual {v3}, LWb/A;->e()F

    .line 691
    .line 692
    .line 693
    move-result v2

    .line 694
    div-float/2addr v0, v2

    .line 695
    float-to-int v0, v0

    .line 696
    const/4 v2, 0x0

    .line 697
    invoke-static {v0, v2, v1}, Lui/j;->h(III)I

    .line 698
    .line 699
    .line 700
    move-result v1

    .line 701
    :goto_10
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 702
    .line 703
    .line 704
    move-result-object v0

    .line 705
    return-object v0

    .line 706
    :pswitch_7
    check-cast v3, Lz0/t0;

    .line 707
    .line 708
    invoke-interface {v3}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 709
    .line 710
    .line 711
    move-result-object v0

    .line 712
    check-cast v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/j;

    .line 713
    .line 714
    return-object v0

    .line 715
    :pswitch_8
    check-cast v3, Lcom/apple/android/music/settings2/model/CrossfadeSettingsViewModel;

    .line 716
    .line 717
    invoke-static {v3}, Lcom/apple/android/music/settings2/model/CrossfadeSettingsViewModel;->c(Lcom/apple/android/music/settings2/model/CrossfadeSettingsViewModel;)Lkotlin/Unit;

    .line 718
    .line 719
    .line 720
    move-result-object v0

    .line 721
    return-object v0

    .line 722
    :pswitch_9
    move v1, v2

    .line 723
    check-cast v3, LE5/b;

    .line 724
    .line 725
    iget-object v0, v3, LE5/b;->a:Ljava/lang/Object;

    .line 726
    .line 727
    check-cast v0, Ljava/lang/ClassLoader;

    .line 728
    .line 729
    const-string v2, "androidx.window.extensions.WindowExtensionsProvider"

    .line 730
    .line 731
    invoke-virtual {v0, v2}, Ljava/lang/ClassLoader;->loadClass(Ljava/lang/String;)Ljava/lang/Class;

    .line 732
    .line 733
    .line 734
    move-result-object v0

    .line 735
    const-string v2, "loadClass(...)"

    .line 736
    .line 737
    invoke-static {v0, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 738
    .line 739
    .line 740
    const/4 v4, 0x0

    .line 741
    new-array v5, v4, [Ljava/lang/Class;

    .line 742
    .line 743
    const-string v6, "getWindowExtensions"

    .line 744
    .line 745
    invoke-virtual {v0, v6, v5}, Ljava/lang/Class;->getDeclaredMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 746
    .line 747
    .line 748
    move-result-object v0

    .line 749
    iget-object v3, v3, LE5/b;->a:Ljava/lang/Object;

    .line 750
    .line 751
    check-cast v3, Ljava/lang/ClassLoader;

    .line 752
    .line 753
    const-string v5, "androidx.window.extensions.WindowExtensions"

    .line 754
    .line 755
    invoke-virtual {v3, v5}, Ljava/lang/ClassLoader;->loadClass(Ljava/lang/String;)Ljava/lang/Class;

    .line 756
    .line 757
    .line 758
    move-result-object v3

    .line 759
    invoke-static {v3, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 760
    .line 761
    .line 762
    invoke-static {v0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 763
    .line 764
    .line 765
    invoke-virtual {v0}, Ljava/lang/reflect/Method;->getReturnType()Ljava/lang/Class;

    .line 766
    .line 767
    .line 768
    move-result-object v2

    .line 769
    invoke-virtual {v2, v3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 770
    .line 771
    .line 772
    move-result v2

    .line 773
    if-eqz v2, :cond_1a

    .line 774
    .line 775
    invoke-virtual {v0}, Ljava/lang/reflect/Method;->getModifiers()I

    .line 776
    .line 777
    .line 778
    move-result v0

    .line 779
    invoke-static {v0}, Ljava/lang/reflect/Modifier;->isPublic(I)Z

    .line 780
    .line 781
    .line 782
    move-result v0

    .line 783
    if-eqz v0, :cond_1a

    .line 784
    .line 785
    goto :goto_11

    .line 786
    :cond_1a
    move v1, v4

    .line 787
    :goto_11
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 788
    .line 789
    .line 790
    move-result-object v0

    .line 791
    return-object v0

    .line 792
    nop

    .line 793
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
