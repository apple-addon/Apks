.class public final synthetic LI/t0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, LI/t0;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LI/t0;->b:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    .line 1
    const/4 v0, 0x0

    .line 2
    iget-object v1, p0, LI/t0;->b:Ljava/lang/Object;

    .line 3
    .line 4
    iget p0, p0, LI/t0;->a:I

    .line 5
    .line 6
    packed-switch p0, :pswitch_data_0

    .line 7
    .line 8
    .line 9
    check-cast p1, Ljava/io/File;

    .line 10
    .line 11
    sget p0, Lcom/apple/android/music/replayinapp/ReplayInAppFragment;->e:I

    .line 12
    .line 13
    const-string p0, "assetFile"

    .line 14
    .line 15
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    check-cast v1, Lcom/apple/android/music/replayinapp/ReplayInAppFragment;

    .line 19
    .line 20
    invoke-virtual {v1}, LYb/f;->dismissAlertDialog()V

    .line 21
    .line 22
    .line 23
    sget-object p0, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 24
    .line 25
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    new-instance v0, LK/j0;

    .line 30
    .line 31
    const/4 v2, 0x2

    .line 32
    invoke-direct {v0, v1, v2, p1}, LK/j0;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 33
    .line 34
    .line 35
    invoke-static {p0, p1, v0}, Lcom/apple/android/music/replayinapp/q;->a(Landroid/content/Context;Ljava/io/File;Loi/l;)Lcom/apple/android/music/ui/modal/d1;

    .line 36
    .line 37
    .line 38
    move-result-object p0

    .line 39
    invoke-virtual {v1, p0}, LYb/f;->showModalBottomSheet(Lcom/apple/android/music/ui/modal/O0;)V

    .line 40
    .line 41
    .line 42
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 43
    .line 44
    return-object p0

    .line 45
    :pswitch_0
    check-cast p1, Ljava/lang/Long;

    .line 46
    .line 47
    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    .line 48
    .line 49
    .line 50
    move-result-wide p0

    .line 51
    check-cast v1, Lw0/p1;

    .line 52
    .line 53
    invoke-virtual {v1, p0, p1}, Lw0/p1;->e(J)V

    .line 54
    .line 55
    .line 56
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 57
    .line 58
    return-object p0

    .line 59
    :pswitch_1
    check-cast p1, LS0/f;

    .line 60
    .line 61
    const-string p0, "$this$drawWithCache"

    .line 62
    .line 63
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 64
    .line 65
    .line 66
    iget-object p0, p1, LS0/f;->a:LS0/b;

    .line 67
    .line 68
    invoke-interface {p0}, LS0/b;->c()J

    .line 69
    .line 70
    .line 71
    move-result-wide v2

    .line 72
    const/16 p0, 0x20

    .line 73
    .line 74
    shr-long/2addr v2, p0

    .line 75
    long-to-int v0, v2

    .line 76
    invoke-static {v0}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 77
    .line 78
    .line 79
    move-result v0

    .line 80
    invoke-static {v0}, Lqi/a;->b(F)I

    .line 81
    .line 82
    .line 83
    move-result v0

    .line 84
    iget-object v2, p1, LS0/f;->a:LS0/b;

    .line 85
    .line 86
    invoke-interface {v2}, LS0/b;->c()J

    .line 87
    .line 88
    .line 89
    move-result-wide v2

    .line 90
    const-wide v4, 0xffffffffL

    .line 91
    .line 92
    .line 93
    .line 94
    .line 95
    and-long/2addr v2, v4

    .line 96
    long-to-int v2, v2

    .line 97
    invoke-static {v2}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 98
    .line 99
    .line 100
    move-result v2

    .line 101
    invoke-static {v2}, Lqi/a;->b(F)I

    .line 102
    .line 103
    .line 104
    move-result v2

    .line 105
    int-to-long v6, v0

    .line 106
    shl-long/2addr v6, p0

    .line 107
    int-to-long v2, v2

    .line 108
    and-long/2addr v2, v4

    .line 109
    or-long/2addr v2, v6

    .line 110
    new-instance p0, Lla/n0;

    .line 111
    .line 112
    check-cast v1, LY0/e;

    .line 113
    .line 114
    invoke-direct {p0, v1, v2, v3}, Lla/n0;-><init>(LY0/e;J)V

    .line 115
    .line 116
    .line 117
    invoke-virtual {p1, p0}, LS0/f;->d(Loi/l;)Llh/f;

    .line 118
    .line 119
    .line 120
    move-result-object p0

    .line 121
    return-object p0

    .line 122
    :pswitch_2
    check-cast p1, Ljava/lang/String;

    .line 123
    .line 124
    const-string p0, "id"

    .line 125
    .line 126
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 127
    .line 128
    .line 129
    sget p0, Lcom/apple/android/music/social/fragments/SocialProfileFollowRequestsFragment;->b:I

    .line 130
    .line 131
    check-cast v1, Lcom/apple/android/music/social/fragments/SocialProfileFollowRequestsFragment;

    .line 132
    .line 133
    invoke-virtual {v1}, Lcom/apple/android/music/social/fragments/SocialProfileFollowRequestsFragment;->r1()Lcom/apple/android/music/social/viewmodel/SocialProfileFollowViewModel;

    .line 134
    .line 135
    .line 136
    move-result-object p0

    .line 137
    invoke-virtual {p0, p1}, Lcom/apple/android/music/social/viewmodel/SocialProfileFollowViewModel;->decline(Ljava/lang/String;)V

    .line 138
    .line 139
    .line 140
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 141
    .line 142
    return-object p0

    .line 143
    :pswitch_3
    check-cast p1, Lcom/apple/android/music/common/T0;

    .line 144
    .line 145
    sget p0, Lcom/apple/android/music/search2/RecentlySearchedFragment;->m0:I

    .line 146
    .line 147
    iget-object p0, p1, Lcom/apple/android/music/common/T0;->c:Ljava/lang/Object;

    .line 148
    .line 149
    check-cast p0, Lcom/apple/android/music/search2/RecentlySearchedViewModel$a;

    .line 150
    .line 151
    if-eqz p0, :cond_0

    .line 152
    .line 153
    iget-object p0, p0, Lcom/apple/android/music/search2/RecentlySearchedViewModel$a;->a:Ljava/util/List;

    .line 154
    .line 155
    goto :goto_0

    .line 156
    :cond_0
    move-object p0, v0

    .line 157
    :goto_0
    check-cast v1, Lcom/apple/android/music/search2/RecentlySearchedFragment;

    .line 158
    .line 159
    invoke-virtual {v1}, Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment;->isAddMusicToPlaylistMode()Z

    .line 160
    .line 161
    .line 162
    move-result p1

    .line 163
    if-eqz p1, :cond_4

    .line 164
    .line 165
    if-eqz p0, :cond_3

    .line 166
    .line 167
    check-cast p0, Ljava/lang/Iterable;

    .line 168
    .line 169
    new-instance p1, Ljava/util/ArrayList;

    .line 170
    .line 171
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 172
    .line 173
    .line 174
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 175
    .line 176
    .line 177
    move-result-object p0

    .line 178
    :cond_1
    :goto_1
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 179
    .line 180
    .line 181
    move-result v2

    .line 182
    if-eqz v2, :cond_2

    .line 183
    .line 184
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 185
    .line 186
    .line 187
    move-result-object v2

    .line 188
    move-object v3, v2

    .line 189
    check-cast v3, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 190
    .line 191
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 192
    .line 193
    .line 194
    move-result v3

    .line 195
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 196
    .line 197
    .line 198
    move-result-object v3

    .line 199
    iget-object v4, v1, Lcom/apple/android/music/search2/RecentlySearchedFragment;->k0:Ljava/util/Set;

    .line 200
    .line 201
    invoke-interface {v4, v3}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 202
    .line 203
    .line 204
    move-result v3

    .line 205
    if-eqz v3, :cond_1

    .line 206
    .line 207
    invoke-virtual {p1, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 208
    .line 209
    .line 210
    goto :goto_1

    .line 211
    :cond_2
    move-object p0, p1

    .line 212
    goto :goto_2

    .line 213
    :cond_3
    move-object p0, v0

    .line 214
    :cond_4
    :goto_2
    invoke-virtual {v1}, Lcom/apple/android/music/common/fragment/a;->canLoadContent()Z

    .line 215
    .line 216
    .line 217
    move-result p1

    .line 218
    if-eqz p1, :cond_5

    .line 219
    .line 220
    move-object v0, p0

    .line 221
    goto :goto_4

    .line 222
    :cond_5
    if-eqz p0, :cond_7

    .line 223
    .line 224
    check-cast p0, Ljava/lang/Iterable;

    .line 225
    .line 226
    new-instance v0, Ljava/util/ArrayList;

    .line 227
    .line 228
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 229
    .line 230
    .line 231
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 232
    .line 233
    .line 234
    move-result-object p0

    .line 235
    :cond_6
    :goto_3
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 236
    .line 237
    .line 238
    move-result p1

    .line 239
    if-eqz p1, :cond_7

    .line 240
    .line 241
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 242
    .line 243
    .line 244
    move-result-object p1

    .line 245
    move-object v2, p1

    .line 246
    check-cast v2, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 247
    .line 248
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->isFromLibrary()Ljava/lang/Boolean;

    .line 249
    .line 250
    .line 251
    move-result-object v2

    .line 252
    sget-object v3, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 253
    .line 254
    invoke-static {v2, v3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 255
    .line 256
    .line 257
    move-result v2

    .line 258
    if-eqz v2, :cond_6

    .line 259
    .line 260
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 261
    .line 262
    .line 263
    goto :goto_3

    .line 264
    :cond_7
    :goto_4
    iget-object p0, v1, Lcom/apple/android/music/search2/RecentlySearchedFragment;->g0:Lcom/apple/android/music/search2/RecentlySearchedEpoxyController;

    .line 265
    .line 266
    if-eqz p0, :cond_8

    .line 267
    .line 268
    invoke-virtual {p0, v0}, Lcom/apple/android/music/search2/RecentlySearchedEpoxyController;->setData(Ljava/util/List;)V

    .line 269
    .line 270
    .line 271
    :cond_8
    invoke-virtual {v1}, Lcom/apple/android/music/common/fragment/a;->isFragmentFinishing()Z

    .line 272
    .line 273
    .line 274
    move-result p0

    .line 275
    if-nez p0, :cond_9

    .line 276
    .line 277
    invoke-virtual {v1}, Landroidx/fragment/app/o;->getView()Landroid/view/View;

    .line 278
    .line 279
    .line 280
    move-result-object p0

    .line 281
    if-eqz p0, :cond_9

    .line 282
    .line 283
    new-instance p1, LA3/b;

    .line 284
    .line 285
    const/4 v0, 0x4

    .line 286
    invoke-direct {p1, v1, v0}, LA3/b;-><init>(Ljava/lang/Object;I)V

    .line 287
    .line 288
    .line 289
    invoke-virtual {p0, p1}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    .line 290
    .line 291
    .line 292
    :cond_9
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 293
    .line 294
    return-object p0

    .line 295
    :pswitch_4
    check-cast p1, Lcom/apple/android/music/common/T0;

    .line 296
    .line 297
    sget p0, Lcom/apple/android/music/connect/fragments/ReportConcernFragment;->c:I

    .line 298
    .line 299
    iget-object p0, p1, Lcom/apple/android/music/common/T0;->a:Lcom/apple/android/music/common/U0;

    .line 300
    .line 301
    sget-object p1, Lcom/apple/android/music/common/U0;->SUCCESS:Lcom/apple/android/music/common/U0;

    .line 302
    .line 303
    check-cast v1, Lcom/apple/android/music/connect/fragments/ReportConcernFragment;

    .line 304
    .line 305
    if-ne p0, p1, :cond_a

    .line 306
    .line 307
    new-instance p0, Lcom/apple/android/music/ui/modal/a;

    .line 308
    .line 309
    const p1, 0x7f1408b1

    .line 310
    .line 311
    .line 312
    invoke-virtual {v1, p1}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 313
    .line 314
    .line 315
    move-result-object p1

    .line 316
    new-instance v2, LF7/f;

    .line 317
    .line 318
    const/16 v3, 0x8

    .line 319
    .line 320
    invoke-direct {v2, v1, v3}, LF7/f;-><init>(Ljava/lang/Object;I)V

    .line 321
    .line 322
    .line 323
    invoke-direct {p0, p1, v0, v2}, Lcom/apple/android/music/ui/modal/a;-><init>(Ljava/lang/String;Ljava/lang/String;Loi/a;)V

    .line 324
    .line 325
    .line 326
    invoke-virtual {v1, p0}, LYb/f;->showAlertDialog(Lcom/apple/android/music/ui/modal/a;)V

    .line 327
    .line 328
    .line 329
    goto :goto_5

    .line 330
    :cond_a
    sget-object p1, Lcom/apple/android/music/common/U0;->LOADING:Lcom/apple/android/music/common/U0;

    .line 331
    .line 332
    if-eq p0, p1, :cond_b

    .line 333
    .line 334
    new-instance p0, Lcom/apple/android/music/ui/modal/a;

    .line 335
    .line 336
    const p1, 0x7f140783

    .line 337
    .line 338
    .line 339
    invoke-virtual {v1, p1}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 340
    .line 341
    .line 342
    move-result-object p1

    .line 343
    const v0, 0x7f1409ad

    .line 344
    .line 345
    .line 346
    invoke-virtual {v1, v0}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 347
    .line 348
    .line 349
    move-result-object v0

    .line 350
    new-instance v2, LF7/g;

    .line 351
    .line 352
    const/4 v3, 0x3

    .line 353
    invoke-direct {v2, v1, v3}, LF7/g;-><init>(Ljava/lang/Object;I)V

    .line 354
    .line 355
    .line 356
    invoke-direct {p0, p1, v0, v2}, Lcom/apple/android/music/ui/modal/a;-><init>(Ljava/lang/String;Ljava/lang/String;Loi/a;)V

    .line 357
    .line 358
    .line 359
    invoke-virtual {v1, p0}, LYb/f;->showAlertDialog(Lcom/apple/android/music/ui/modal/a;)V

    .line 360
    .line 361
    .line 362
    :cond_b
    :goto_5
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 363
    .line 364
    return-object p0

    .line 365
    :pswitch_5
    check-cast p1, [Ljava/lang/String;

    .line 366
    .line 367
    if-eqz p1, :cond_d

    .line 368
    .line 369
    array-length p0, p1

    .line 370
    if-nez p0, :cond_c

    .line 371
    .line 372
    goto :goto_6

    .line 373
    :cond_c
    invoke-static {p1}, Lbi/n;->m0([Ljava/lang/Object;)Ljava/util/List;

    .line 374
    .line 375
    .line 376
    move-result-object p0

    .line 377
    check-cast v1, Lz0/t0;

    .line 378
    .line 379
    invoke-interface {v1, p0}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 380
    .line 381
    .line 382
    :cond_d
    :goto_6
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 383
    .line 384
    return-object p0

    .line 385
    :pswitch_6
    check-cast p1, Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyMemberDetailsResponse;

    .line 386
    .line 387
    sget p0, Lcom/apple/android/music/icloud2/fragment/IcloudMemberInviteOptionsFragment;->f:I

    .line 388
    .line 389
    const-string p0, "it"

    .line 390
    .line 391
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 392
    .line 393
    .line 394
    check-cast v1, Lcom/apple/android/music/icloud2/fragment/IcloudMemberInviteOptionsFragment;

    .line 395
    .line 396
    invoke-virtual {v1}, Lb9/Z;->t1()Lcom/apple/android/music/common/viewmodel/FamilyViewModel;

    .line 397
    .line 398
    .line 399
    move-result-object p0

    .line 400
    invoke-virtual {p0}, Lcom/apple/android/music/common/viewmodel/FamilyViewModel;->refreshFamilyMemberDetails()V

    .line 401
    .line 402
    .line 403
    invoke-virtual {v1}, Lcom/apple/android/music/common/fragment/a;->finish()V

    .line 404
    .line 405
    .line 406
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 407
    .line 408
    return-object p0

    .line 409
    :pswitch_7
    check-cast v1, Landroidx/lifecycle/CoroutineLiveData;

    .line 410
    .line 411
    invoke-virtual {v1, p1}, Landroidx/lifecycle/MutableLiveData;->setValue(Ljava/lang/Object;)V

    .line 412
    .line 413
    .line 414
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 415
    .line 416
    return-object p0

    .line 417
    :pswitch_8
    check-cast p1, Lm1/y0$a;

    .line 418
    .line 419
    check-cast v1, Lm1/y0;

    .line 420
    .line 421
    const/4 p0, 0x0

    .line 422
    invoke-static {p1, v1, p0, p0}, Lm1/y0$a;->k(Lm1/y0$a;Lm1/y0;II)V

    .line 423
    .line 424
    .line 425
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 426
    .line 427
    return-object p0

    .line 428
    :pswitch_9
    check-cast p1, Ljava/lang/Long;

    .line 429
    .line 430
    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    .line 431
    .line 432
    .line 433
    check-cast v1, Loi/l;

    .line 434
    .line 435
    invoke-interface {v1, p1}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 436
    .line 437
    .line 438
    move-result-object p0

    .line 439
    return-object p0

    .line 440
    nop

    .line 441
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
