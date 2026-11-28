.class public final synthetic LK/l1;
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
    iput p2, p0, LK/l1;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LK/l1;->b:Ljava/lang/Object;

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
    .locals 14

    .line 1
    const/4 v0, 0x0

    .line 2
    iget-object v1, p0, LK/l1;->b:Ljava/lang/Object;

    .line 3
    .line 4
    iget p0, p0, LK/l1;->a:I

    .line 5
    .line 6
    packed-switch p0, :pswitch_data_0

    .line 7
    .line 8
    .line 9
    check-cast v1, Lz0/q;

    .line 10
    .line 11
    invoke-virtual {v1}, Lz0/q;->V()LN0/a;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0

    .line 16
    :pswitch_0
    check-cast v1, Lq0/j;

    .line 17
    .line 18
    invoke-virtual {v1}, Lq0/j;->b()Lq0/J;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    return-object p0

    .line 23
    :pswitch_1
    sget p0, Lcom/apple/android/music/social/fragments/SocialProfileFragment;->g:I

    .line 24
    .line 25
    check-cast v1, Lcom/apple/android/music/social/fragments/SocialProfileFragment;

    .line 26
    .line 27
    invoke-virtual {v1, v0}, Lcom/apple/android/music/social/fragments/SocialProfileFragment;->v1(Z)V

    .line 28
    .line 29
    .line 30
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 31
    .line 32
    return-object p0

    .line 33
    :pswitch_2
    sget p0, Lcom/apple/android/music/settings2/fragment/SettingsFragment;->Y:I

    .line 34
    .line 35
    check-cast v1, Lcom/apple/android/music/settings2/fragment/SettingsFragment;

    .line 36
    .line 37
    invoke-static {v1}, LE1/M;->g(Landroidx/fragment/app/o;)LO4/w;

    .line 38
    .line 39
    .line 40
    move-result-object v2

    .line 41
    iget-object v5, v1, Lcom/apple/android/music/settings2/fragment/SettingsFragment;->d:LO4/L;

    .line 42
    .line 43
    const/4 v6, 0x0

    .line 44
    const v3, 0x7f0a09bb

    .line 45
    .line 46
    .line 47
    const/4 v4, 0x0

    .line 48
    const/16 v7, 0xa

    .line 49
    .line 50
    invoke-static/range {v2 .. v7}, LM9/p;->p(LO4/w;ILandroid/os/Bundle;LO4/L;LM9/n$a;I)V

    .line 51
    .line 52
    .line 53
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 54
    .line 55
    return-object p0

    .line 56
    :pswitch_3
    sget p0, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;->k:I

    .line 57
    .line 58
    check-cast v1, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;

    .line 59
    .line 60
    invoke-virtual {v1}, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;->y1()Lcom/apple/android/music/collection2/viewmodel/AlbumViewModel;

    .line 61
    .line 62
    .line 63
    move-result-object p0

    .line 64
    invoke-virtual {p0}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->getData()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 65
    .line 66
    .line 67
    move-result-object p0

    .line 68
    check-cast p0, Lcom/apple/android/music/mediaapi/models/Album;

    .line 69
    .line 70
    if-nez p0, :cond_0

    .line 71
    .line 72
    goto/16 :goto_6

    .line 73
    .line 74
    :cond_0
    invoke-virtual {v1}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 75
    .line 76
    .line 77
    move-result-object v2

    .line 78
    if-nez v2, :cond_1

    .line 79
    .line 80
    goto/16 :goto_6

    .line 81
    .line 82
    :cond_1
    invoke-virtual {v1}, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;->y1()Lcom/apple/android/music/collection2/viewmodel/AlbumViewModel;

    .line 83
    .line 84
    .line 85
    move-result-object v3

    .line 86
    invoke-virtual {v3}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->getContainerState()LQj/x0;

    .line 87
    .line 88
    .line 89
    move-result-object v3

    .line 90
    invoke-interface {v3}, LQj/x0;->getValue()Ljava/lang/Object;

    .line 91
    .line 92
    .line 93
    move-result-object v3

    .line 94
    check-cast v3, LB7/i;

    .line 95
    .line 96
    iget-object v3, v3, LB7/i;->b:LB7/h;

    .line 97
    .line 98
    sget-object v4, LE7/g;->a:LE7/g;

    .line 99
    .line 100
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 101
    .line 102
    .line 103
    const-string v4, "state"

    .line 104
    .line 105
    invoke-static {v3, v4}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 106
    .line 107
    .line 108
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 109
    .line 110
    .line 111
    move-result-object v4

    .line 112
    const/4 v5, 0x1

    .line 113
    if-eqz v4, :cond_7

    .line 114
    .line 115
    check-cast v4, Lcom/apple/android/medialibrary/library/a;

    .line 116
    .line 117
    invoke-virtual {v4}, Lcom/apple/android/medialibrary/library/a;->isReady()Z

    .line 118
    .line 119
    .line 120
    move-result v4

    .line 121
    if-ne v4, v5, :cond_7

    .line 122
    .line 123
    sget-object v4, LB7/h$e;->a:LB7/h$e;

    .line 124
    .line 125
    invoke-virtual {v3, v4}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 126
    .line 127
    .line 128
    move-result v4

    .line 129
    if-eqz v4, :cond_2

    .line 130
    .line 131
    sget-object v4, LE7/t;->a:LE7/t;

    .line 132
    .line 133
    goto :goto_0

    .line 134
    :cond_2
    sget-object v4, LB7/h$c;->a:LB7/h$c;

    .line 135
    .line 136
    invoke-virtual {v3, v4}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 137
    .line 138
    .line 139
    move-result v4

    .line 140
    if-eqz v4, :cond_3

    .line 141
    .line 142
    sget-object v4, LE7/u;->a:LE7/u;

    .line 143
    .line 144
    goto :goto_0

    .line 145
    :cond_3
    sget-object v4, LB7/h$b;->a:LB7/h$b;

    .line 146
    .line 147
    invoke-virtual {v3, v4}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 148
    .line 149
    .line 150
    move-result v4

    .line 151
    if-eqz v4, :cond_4

    .line 152
    .line 153
    sget-object v4, LE7/x;->a:LE7/x;

    .line 154
    .line 155
    goto :goto_0

    .line 156
    :cond_4
    sget-object v4, LB7/h$a;->a:LB7/h$a;

    .line 157
    .line 158
    invoke-virtual {v3, v4}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 159
    .line 160
    .line 161
    move-result v4

    .line 162
    if-eqz v4, :cond_5

    .line 163
    .line 164
    sget-object v4, LE7/y;->a:LE7/y;

    .line 165
    .line 166
    goto :goto_0

    .line 167
    :cond_5
    sget-object v4, LB7/h$d;->a:LB7/h$d;

    .line 168
    .line 169
    invoke-virtual {v3, v4}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 170
    .line 171
    .line 172
    move-result v4

    .line 173
    if-eqz v4, :cond_6

    .line 174
    .line 175
    sget-object v4, LE7/v;->a:LE7/v;

    .line 176
    .line 177
    goto :goto_0

    .line 178
    :cond_6
    new-instance p0, Lai/n;

    .line 179
    .line 180
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 181
    .line 182
    .line 183
    throw p0

    .line 184
    :cond_7
    sget-object v4, LE7/w;->a:LE7/w;

    .line 185
    .line 186
    :goto_0
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 187
    .line 188
    .line 189
    invoke-virtual {v3}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 190
    .line 191
    .line 192
    invoke-static {v4}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 193
    .line 194
    .line 195
    sget-object v3, LE7/t;->a:LE7/t;

    .line 196
    .line 197
    invoke-static {v4, v3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 198
    .line 199
    .line 200
    move-result v3

    .line 201
    iget-object v6, v1, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;->c:LE7/i;

    .line 202
    .line 203
    const/4 v7, 0x0

    .line 204
    if-eqz v3, :cond_c

    .line 205
    .line 206
    invoke-virtual {v1}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 207
    .line 208
    .line 209
    move-result-object v0

    .line 210
    if-nez v0, :cond_8

    .line 211
    .line 212
    goto :goto_1

    .line 213
    :cond_8
    invoke-static {}, Lgc/d;->d()Lgc/d;

    .line 214
    .line 215
    .line 216
    move-result-object v3

    .line 217
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 218
    .line 219
    .line 220
    invoke-static {v0}, Lgc/d;->f(Landroid/content/Context;)Z

    .line 221
    .line 222
    .line 223
    move-result v3

    .line 224
    if-eqz v3, :cond_b

    .line 225
    .line 226
    :goto_1
    invoke-virtual {p0, v7}, Lcom/apple/android/music/mediaapi/models/Album;->toCollectionItemView(Landroid/os/Bundle;)Lcom/apple/android/music/model/CollectionItemView;

    .line 227
    .line 228
    .line 229
    move-result-object p0

    .line 230
    instance-of v0, p0, Lcom/apple/android/music/model/BaseContentItem;

    .line 231
    .line 232
    if-eqz v0, :cond_9

    .line 233
    .line 234
    move-object v7, p0

    .line 235
    check-cast v7, Lcom/apple/android/music/model/BaseContentItem;

    .line 236
    .line 237
    :cond_9
    if-nez v7, :cond_a

    .line 238
    .line 239
    goto/16 :goto_6

    .line 240
    .line 241
    :cond_a
    sget-object p0, LD7/d$a;->a:LD7/d$a;

    .line 242
    .line 243
    invoke-virtual {v1}, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;->y1()Lcom/apple/android/music/collection2/viewmodel/AlbumViewModel;

    .line 244
    .line 245
    .line 246
    move-result-object v0

    .line 247
    invoke-virtual {v0, p0}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->dispatchContainer(LD7/d;)Z

    .line 248
    .line 249
    .line 250
    move-result p0

    .line 251
    if-eqz p0, :cond_1d

    .line 252
    .line 253
    invoke-static {v2, v7}, Lcom/apple/android/music/metrics/b;->r(Landroid/content/Context;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 254
    .line 255
    .line 256
    invoke-static {v7, v2}, LF9/o;->a(Lcom/apple/android/music/model/BaseContentItem;Landroid/content/Context;)V

    .line 257
    .line 258
    .line 259
    goto/16 :goto_6

    .line 260
    .line 261
    :cond_b
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 262
    .line 263
    .line 264
    invoke-static {}, Lgc/d;->d()Lgc/d;

    .line 265
    .line 266
    .line 267
    move-result-object p0

    .line 268
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 269
    .line 270
    .line 271
    invoke-static {v0}, Lgc/d;->i(Landroid/content/Context;)V

    .line 272
    .line 273
    .line 274
    goto/16 :goto_6

    .line 275
    .line 276
    :cond_c
    sget-object v3, LE7/u;->a:LE7/u;

    .line 277
    .line 278
    invoke-static {v4, v3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 279
    .line 280
    .line 281
    move-result v3

    .line 282
    if-eqz v3, :cond_11

    .line 283
    .line 284
    invoke-virtual {v1}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 285
    .line 286
    .line 287
    move-result-object v3

    .line 288
    if-nez v3, :cond_d

    .line 289
    .line 290
    goto :goto_2

    .line 291
    :cond_d
    invoke-static {}, Lgc/d;->d()Lgc/d;

    .line 292
    .line 293
    .line 294
    move-result-object v4

    .line 295
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 296
    .line 297
    .line 298
    invoke-static {v3}, Lgc/d;->f(Landroid/content/Context;)Z

    .line 299
    .line 300
    .line 301
    move-result v4

    .line 302
    if-eqz v4, :cond_10

    .line 303
    .line 304
    :goto_2
    invoke-virtual {p0, v7}, Lcom/apple/android/music/mediaapi/models/Album;->toCollectionItemView(Landroid/os/Bundle;)Lcom/apple/android/music/model/CollectionItemView;

    .line 305
    .line 306
    .line 307
    move-result-object p0

    .line 308
    instance-of v3, p0, Lcom/apple/android/music/model/BaseContentItem;

    .line 309
    .line 310
    if-eqz v3, :cond_e

    .line 311
    .line 312
    move-object v7, p0

    .line 313
    check-cast v7, Lcom/apple/android/music/model/BaseContentItem;

    .line 314
    .line 315
    :cond_e
    if-nez v7, :cond_f

    .line 316
    .line 317
    goto/16 :goto_6

    .line 318
    .line 319
    :cond_f
    sget-object p0, LD7/d$b;->a:LD7/d$b;

    .line 320
    .line 321
    invoke-virtual {v1}, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;->y1()Lcom/apple/android/music/collection2/viewmodel/AlbumViewModel;

    .line 322
    .line 323
    .line 324
    move-result-object v1

    .line 325
    invoke-virtual {v1, p0}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->dispatchContainer(LD7/d;)Z

    .line 326
    .line 327
    .line 328
    move-result p0

    .line 329
    if-eqz p0, :cond_1d

    .line 330
    .line 331
    const-string p0, "button"

    .line 332
    .line 333
    invoke-static {v2, v7, p0}, Lcom/apple/android/music/metrics/b;->z(Landroid/content/Context;Lcom/apple/android/music/model/CollectionItemView;Ljava/lang/String;)V

    .line 334
    .line 335
    .line 336
    const/16 p0, 0x14

    .line 337
    .line 338
    invoke-static {v2, v7, v0, p0}, Lcom/apple/android/music/download/controller/a;->d(Landroid/content/Context;Lcom/apple/android/music/model/BaseContentItem;ZI)V

    .line 339
    .line 340
    .line 341
    goto/16 :goto_6

    .line 342
    .line 343
    :cond_10
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 344
    .line 345
    .line 346
    invoke-static {}, Lgc/d;->d()Lgc/d;

    .line 347
    .line 348
    .line 349
    move-result-object p0

    .line 350
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 351
    .line 352
    .line 353
    invoke-static {v3}, Lgc/d;->i(Landroid/content/Context;)V

    .line 354
    .line 355
    .line 356
    goto/16 :goto_6

    .line 357
    .line 358
    :cond_11
    sget-object v2, LE7/x;->a:LE7/x;

    .line 359
    .line 360
    invoke-static {v4, v2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 361
    .line 362
    .line 363
    move-result v2

    .line 364
    if-eqz v2, :cond_12

    .line 365
    .line 366
    new-instance v10, Landroid/os/Bundle;

    .line 367
    .line 368
    invoke-direct {v10}, Landroid/os/Bundle;-><init>()V

    .line 369
    .line 370
    .line 371
    invoke-static {v10}, Lcom/apple/android/music/collection/fragment/DialogHostFragmentKt;->b(Landroid/os/Bundle;)V

    .line 372
    .line 373
    .line 374
    invoke-static {v1}, LE1/M;->g(Landroidx/fragment/app/o;)LO4/w;

    .line 375
    .line 376
    .line 377
    move-result-object v8

    .line 378
    const v9, 0x7f0a0319

    .line 379
    .line 380
    .line 381
    const/16 v13, 0xc

    .line 382
    .line 383
    const/4 v11, 0x0

    .line 384
    const/4 v12, 0x0

    .line 385
    invoke-static/range {v8 .. v13}, LM9/p;->p(LO4/w;ILandroid/os/Bundle;LO4/L;LM9/n$a;I)V

    .line 386
    .line 387
    .line 388
    goto/16 :goto_6

    .line 389
    .line 390
    :cond_12
    sget-object v2, LE7/y;->a:LE7/y;

    .line 391
    .line 392
    invoke-static {v4, v2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 393
    .line 394
    .line 395
    move-result v2

    .line 396
    if-eqz v2, :cond_1a

    .line 397
    .line 398
    invoke-virtual {v1}, Landroidx/fragment/app/o;->requireActivity()Landroidx/fragment/app/t;

    .line 399
    .line 400
    .line 401
    move-result-object v2

    .line 402
    instance-of v3, v2, Lcom/apple/android/music/common/activity/BaseActivity;

    .line 403
    .line 404
    if-eqz v3, :cond_13

    .line 405
    .line 406
    check-cast v2, Lcom/apple/android/music/common/activity/BaseActivity;

    .line 407
    .line 408
    goto :goto_3

    .line 409
    :cond_13
    move-object v2, v7

    .line 410
    :goto_3
    if-nez v2, :cond_14

    .line 411
    .line 412
    goto/16 :goto_6

    .line 413
    .line 414
    :cond_14
    sget-object v3, Lcom/apple/android/music/settings/services/MediaTransferService;->f:Lcom/apple/android/music/settings/services/MediaTransferService$b;

    .line 415
    .line 416
    sget-object v4, Lcom/apple/android/music/settings/services/MediaTransferService$b;->ONGOING:Lcom/apple/android/music/settings/services/MediaTransferService$b;

    .line 417
    .line 418
    if-ne v3, v4, :cond_16

    .line 419
    .line 420
    sget-object p0, Lcom/apple/android/music/settings/services/MediaTransferService;->e:Lcom/apple/android/music/download/g;

    .line 421
    .line 422
    sget-object v0, Lcom/apple/android/music/download/g;->SDCARD:Lcom/apple/android/music/download/g;

    .line 423
    .line 424
    if-ne p0, v0, :cond_15

    .line 425
    .line 426
    const p0, 0x7f140700

    .line 427
    .line 428
    .line 429
    invoke-virtual {v1, p0}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 430
    .line 431
    .line 432
    move-result-object p0

    .line 433
    goto :goto_4

    .line 434
    :cond_15
    const p0, 0x7f1406fe

    .line 435
    .line 436
    .line 437
    invoke-virtual {v1, p0}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 438
    .line 439
    .line 440
    move-result-object p0

    .line 441
    :goto_4
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 442
    .line 443
    .line 444
    new-instance v0, Lcom/apple/android/music/commerce/fragments/b$c;

    .line 445
    .line 446
    invoke-direct {v0}, Lcom/apple/android/music/commerce/fragments/b$c;-><init>()V

    .line 447
    .line 448
    .line 449
    const v3, 0x7f140702

    .line 450
    .line 451
    .line 452
    invoke-virtual {v1, v3}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 453
    .line 454
    .line 455
    move-result-object v1

    .line 456
    iput-object v1, v0, Lcom/apple/android/music/commerce/fragments/b$c;->a:Ljava/lang/String;

    .line 457
    .line 458
    iput-object p0, v0, Lcom/apple/android/music/commerce/fragments/b$c;->b:Ljava/lang/String;

    .line 459
    .line 460
    invoke-virtual {v2, v0}, Lcom/apple/android/music/commerce/activities/StoreBaseActivity;->l0(Lcom/apple/android/music/commerce/fragments/b$c;)V

    .line 461
    .line 462
    .line 463
    goto :goto_6

    .line 464
    :cond_16
    invoke-virtual {p0, v7}, Lcom/apple/android/music/mediaapi/models/Album;->toCollectionItemView(Landroid/os/Bundle;)Lcom/apple/android/music/model/CollectionItemView;

    .line 465
    .line 466
    .line 467
    move-result-object p0

    .line 468
    instance-of v3, p0, Lcom/apple/android/music/model/BaseContentItem;

    .line 469
    .line 470
    if-eqz v3, :cond_17

    .line 471
    .line 472
    move-object v7, p0

    .line 473
    check-cast v7, Lcom/apple/android/music/model/BaseContentItem;

    .line 474
    .line 475
    :cond_17
    if-nez v7, :cond_18

    .line 476
    .line 477
    goto :goto_6

    .line 478
    :cond_18
    invoke-virtual {v1}, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;->y1()Lcom/apple/android/music/collection2/viewmodel/AlbumViewModel;

    .line 479
    .line 480
    .line 481
    move-result-object p0

    .line 482
    invoke-virtual {p0}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->getLaunchMode()I

    .line 483
    .line 484
    .line 485
    move-result p0

    .line 486
    if-ne p0, v5, :cond_19

    .line 487
    .line 488
    goto :goto_5

    .line 489
    :cond_19
    move v5, v0

    .line 490
    :goto_5
    const/16 p0, 0x30

    .line 491
    .line 492
    invoke-static {v2, v7, v5, v0, p0}, Lcom/apple/android/music/common/actionsheet/s;->f(Lcom/apple/android/music/common/activity/BaseActivity;Lcom/apple/android/music/model/BaseContentItem;ZZI)V

    .line 493
    .line 494
    .line 495
    goto :goto_6

    .line 496
    :cond_1a
    sget-object v0, LE7/w;->a:LE7/w;

    .line 497
    .line 498
    invoke-static {v4, v0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 499
    .line 500
    .line 501
    move-result v0

    .line 502
    if-eqz v0, :cond_1c

    .line 503
    .line 504
    sget-object v0, LQb/a;->a:LQb/a;

    .line 505
    .line 506
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 507
    .line 508
    .line 509
    invoke-static {}, LQb/a;->h()Z

    .line 510
    .line 511
    .line 512
    move-result v0

    .line 513
    if-eqz v0, :cond_1b

    .line 514
    .line 515
    invoke-virtual {v1}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 516
    .line 517
    .line 518
    move-result-object p0

    .line 519
    if-eqz p0, :cond_1d

    .line 520
    .line 521
    invoke-static {p0}, Lcom/apple/android/music/common/r;->u0(Landroid/app/Activity;)V

    .line 522
    .line 523
    .line 524
    goto :goto_6

    .line 525
    :cond_1b
    invoke-virtual {v1, p0}, Lcom/apple/android/music/common/BaseActivityFragment;->showContextualUpsell(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 526
    .line 527
    .line 528
    goto :goto_6

    .line 529
    :cond_1c
    sget-object p0, LE7/v;->a:LE7/v;

    .line 530
    .line 531
    invoke-static {v4, p0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 532
    .line 533
    .line 534
    move-result p0

    .line 535
    if-eqz p0, :cond_1e

    .line 536
    .line 537
    :cond_1d
    :goto_6
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 538
    .line 539
    return-object p0

    .line 540
    :cond_1e
    new-instance p0, Lai/n;

    .line 541
    .line 542
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 543
    .line 544
    .line 545
    throw p0

    .line 546
    :pswitch_4
    new-instance p0, Lb0/J1;

    .line 547
    .line 548
    check-cast v1, LO/D0;

    .line 549
    .line 550
    invoke-direct {p0, v1}, Lb0/J1;-><init>(LO/D0;)V

    .line 551
    .line 552
    .line 553
    return-object p0

    .line 554
    :pswitch_5
    check-cast v1, LK/m1;

    .line 555
    .line 556
    iget-object p0, v1, LK/m1;->L:LK/p1;

    .line 557
    .line 558
    iget-object p0, p0, LK/p1;->e:Lz0/A0;

    .line 559
    .line 560
    invoke-virtual {p0}, Lz0/q1;->p()I

    .line 561
    .line 562
    .line 563
    move-result p0

    .line 564
    int-to-float p0, p0

    .line 565
    invoke-static {p0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 566
    .line 567
    .line 568
    move-result-object p0

    .line 569
    return-object p0

    .line 570
    nop

    .line 571
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
