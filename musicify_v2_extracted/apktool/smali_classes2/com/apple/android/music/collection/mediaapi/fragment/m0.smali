.class public final synthetic Lcom/apple/android/music/collection/mediaapi/fragment/m0;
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
    iput p2, p0, Lcom/apple/android/music/collection/mediaapi/fragment/m0;->a:I

    .line 2
    .line 3
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/m0;->b:Ljava/lang/Object;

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
    .locals 12

    .line 1
    const/4 v0, 0x2

    .line 2
    const/4 v1, 0x0

    .line 3
    const/4 v2, 0x0

    .line 4
    const/4 v3, 0x1

    .line 5
    iget-object v4, p0, Lcom/apple/android/music/collection/mediaapi/fragment/m0;->b:Ljava/lang/Object;

    .line 6
    .line 7
    iget p0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/m0;->a:I

    .line 8
    .line 9
    packed-switch p0, :pswitch_data_0

    .line 10
    .line 11
    .line 12
    check-cast p1, LS0/f;

    .line 13
    .line 14
    check-cast v4, Lw0/T1;

    .line 15
    .line 16
    iget-object p0, v4, Lw0/T1;->c0:LI/c;

    .line 17
    .line 18
    invoke-virtual {p0}, LI/c;->d()Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    check-cast p0, LO1/f;

    .line 23
    .line 24
    iget p0, p0, LO1/f;->a:F

    .line 25
    .line 26
    invoke-virtual {p1}, LS0/f;->getDensity()F

    .line 27
    .line 28
    .line 29
    move-result v1

    .line 30
    mul-float/2addr v1, p0

    .line 31
    invoke-static {}, LV0/m;->a()LV0/k;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    iget-object v2, v4, Lw0/T1;->b0:LV0/f0;

    .line 36
    .line 37
    if-nez v2, :cond_0

    .line 38
    .line 39
    sget-object v2, Lw0/d4;->a:Lz0/E1;

    .line 40
    .line 41
    invoke-static {v4, v2}, Lo1/i;->a(Lo1/h;Lz0/C;)Ljava/lang/Object;

    .line 42
    .line 43
    .line 44
    move-result-object v2

    .line 45
    check-cast v2, Lw0/c4;

    .line 46
    .line 47
    sget-object v5, Ly0/t;->d:Ly0/J;

    .line 48
    .line 49
    invoke-static {v2, v5}, Lw0/d4;->a(Lw0/c4;Ly0/J;)LV0/f0;

    .line 50
    .line 51
    .line 52
    move-result-object v2

    .line 53
    :cond_0
    iget-object v5, p1, LS0/f;->a:LS0/b;

    .line 54
    .line 55
    invoke-interface {v5}, LS0/b;->c()J

    .line 56
    .line 57
    .line 58
    move-result-wide v5

    .line 59
    iget-object v7, p1, LS0/f;->a:LS0/b;

    .line 60
    .line 61
    invoke-interface {v7}, LS0/b;->getLayoutDirection()LO1/n;

    .line 62
    .line 63
    .line 64
    move-result-object v7

    .line 65
    invoke-interface {v2, v5, v6, v7, p1}, LV0/f0;->a(JLO1/n;LO1/c;)LV0/U;

    .line 66
    .line 67
    .line 68
    move-result-object v2

    .line 69
    invoke-static {p0, v2}, LV0/V;->a(LV0/k;LV0/U;)V

    .line 70
    .line 71
    .line 72
    invoke-static {}, LV0/m;->a()LV0/k;

    .line 73
    .line 74
    .line 75
    move-result-object v2

    .line 76
    new-instance v5, LU0/d;

    .line 77
    .line 78
    iget-object v6, p1, LS0/f;->a:LS0/b;

    .line 79
    .line 80
    invoke-interface {v6}, LS0/b;->c()J

    .line 81
    .line 82
    .line 83
    move-result-wide v6

    .line 84
    const-wide v8, 0xffffffffL

    .line 85
    .line 86
    .line 87
    .line 88
    .line 89
    and-long/2addr v6, v8

    .line 90
    long-to-int v6, v6

    .line 91
    invoke-static {v6}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 92
    .line 93
    .line 94
    move-result v6

    .line 95
    sub-float/2addr v6, v1

    .line 96
    iget-object v1, p1, LS0/f;->a:LS0/b;

    .line 97
    .line 98
    invoke-interface {v1}, LS0/b;->c()J

    .line 99
    .line 100
    .line 101
    move-result-wide v10

    .line 102
    const/16 v1, 0x20

    .line 103
    .line 104
    shr-long/2addr v10, v1

    .line 105
    long-to-int v1, v10

    .line 106
    invoke-static {v1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 107
    .line 108
    .line 109
    move-result v1

    .line 110
    iget-object v7, p1, LS0/f;->a:LS0/b;

    .line 111
    .line 112
    invoke-interface {v7}, LS0/b;->c()J

    .line 113
    .line 114
    .line 115
    move-result-wide v10

    .line 116
    and-long v7, v10, v8

    .line 117
    .line 118
    long-to-int v7, v7

    .line 119
    invoke-static {v7}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 120
    .line 121
    .line 122
    move-result v7

    .line 123
    const/4 v8, 0x0

    .line 124
    invoke-direct {v5, v8, v6, v1, v7}, LU0/d;-><init>(FFFF)V

    .line 125
    .line 126
    .line 127
    invoke-static {v2, v5}, LV0/X;->H(LV0/X;LU0/d;)V

    .line 128
    .line 129
    .line 130
    invoke-static {}, LV0/m;->a()LV0/k;

    .line 131
    .line 132
    .line 133
    move-result-object v1

    .line 134
    invoke-virtual {v1, v2, p0, v3}, LV0/k;->b(LV0/X;LV0/X;I)Z

    .line 135
    .line 136
    .line 137
    new-instance p0, Lcom/apple/android/music/collection/mediaapi/fragment/a1;

    .line 138
    .line 139
    invoke-direct {p0, v1, v0, v4}, Lcom/apple/android/music/collection/mediaapi/fragment/a1;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 140
    .line 141
    .line 142
    invoke-virtual {p1, p0}, LS0/f;->d(Loi/l;)Llh/f;

    .line 143
    .line 144
    .line 145
    move-result-object p0

    .line 146
    return-object p0

    .line 147
    :pswitch_0
    check-cast p1, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 148
    .line 149
    const-string p0, "it"

    .line 150
    .line 151
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 152
    .line 153
    .line 154
    check-cast v4, Lo7/B;

    .line 155
    .line 156
    iget-object p0, v4, Lo7/B;->d:LJ9/a;

    .line 157
    .line 158
    if-eqz p0, :cond_3

    .line 159
    .line 160
    invoke-interface {p0}, LJ9/a;->C()Z

    .line 161
    .line 162
    .line 163
    move-result p0

    .line 164
    if-ne p0, v3, :cond_3

    .line 165
    .line 166
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 167
    .line 168
    .line 169
    move-result-object p0

    .line 170
    instance-of p1, p0, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;

    .line 171
    .line 172
    if-eqz p1, :cond_1

    .line 173
    .line 174
    move-object v2, p0

    .line 175
    check-cast v2, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;

    .line 176
    .line 177
    :cond_1
    if-eqz v2, :cond_3

    .line 178
    .line 179
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;->getEndPointType()Ljava/lang/Integer;

    .line 180
    .line 181
    .line 182
    move-result-object p0

    .line 183
    if-nez p0, :cond_2

    .line 184
    .line 185
    goto :goto_0

    .line 186
    :cond_2
    invoke-virtual {p0}, Ljava/lang/Integer;->intValue()I

    .line 187
    .line 188
    .line 189
    move-result p0

    .line 190
    if-ne p0, v0, :cond_3

    .line 191
    .line 192
    goto :goto_1

    .line 193
    :cond_3
    :goto_0
    move v1, v3

    .line 194
    :goto_1
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 195
    .line 196
    .line 197
    move-result-object p0

    .line 198
    return-object p0

    .line 199
    :pswitch_1
    check-cast p1, LU/E;

    .line 200
    .line 201
    sget p0, Lcom/apple/android/music/concerts/ConcertHubRoomFragment;->e:I

    .line 202
    .line 203
    const-string p0, "$this$StackedListScreen"

    .line 204
    .line 205
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 206
    .line 207
    .line 208
    new-instance p0, Lcom/apple/android/music/concerts/ConcertHubRoomFragment$b;

    .line 209
    .line 210
    check-cast v4, Ljava/lang/String;

    .line 211
    .line 212
    invoke-direct {p0, v4}, Lcom/apple/android/music/concerts/ConcertHubRoomFragment$b;-><init>(Ljava/lang/String;)V

    .line 213
    .line 214
    .line 215
    new-instance v0, LH0/h;

    .line 216
    .line 217
    const v1, 0x2f7943b0

    .line 218
    .line 219
    .line 220
    invoke-direct {v0, v1, p0, v3}, LH0/h;-><init>(ILjava/lang/Object;Z)V

    .line 221
    .line 222
    .line 223
    const/4 p0, 0x3

    .line 224
    invoke-static {p1, v2, v0, p0}, LU/E;->f(LU/E;Ljava/lang/String;Loi/q;I)V

    .line 225
    .line 226
    .line 227
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 228
    .line 229
    return-object p0

    .line 230
    :pswitch_2
    check-cast p1, LU0/c;

    .line 231
    .line 232
    check-cast v4, LT0/o;

    .line 233
    .line 234
    invoke-interface {v4, v1}, LT0/o;->x(Z)V

    .line 235
    .line 236
    .line 237
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 238
    .line 239
    return-object p0

    .line 240
    :pswitch_3
    check-cast p1, Ljava/io/Serializable;

    .line 241
    .line 242
    const-string p0, "value"

    .line 243
    .line 244
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 245
    .line 246
    .line 247
    instance-of p0, p1, Lcom/apple/android/music/playback/model/AudioQuality;

    .line 248
    .line 249
    if-eqz p0, :cond_4

    .line 250
    .line 251
    move-object v2, p1

    .line 252
    check-cast v2, Lcom/apple/android/music/playback/model/AudioQuality;

    .line 253
    .line 254
    :cond_4
    if-eqz v2, :cond_5

    .line 255
    .line 256
    sget p0, Lcom/apple/android/music/settings2/fragment/AudioQualityOptionsSettingsFragment;->c:I

    .line 257
    .line 258
    check-cast v4, Lcom/apple/android/music/settings2/fragment/AudioQualityOptionsSettingsFragment;

    .line 259
    .line 260
    invoke-virtual {v4}, Lcom/apple/android/music/settings2/fragment/AudioQualityOptionsSettingsFragment;->s1()Lcom/apple/android/music/settings2/model/AudioQualityOptionsViewModel;

    .line 261
    .line 262
    .line 263
    move-result-object p0

    .line 264
    invoke-virtual {p0, v2}, Lcom/apple/android/music/settings2/model/AudioQualityOptionsViewModel;->onQualitySelected(Lcom/apple/android/music/playback/model/AudioQuality;)V

    .line 265
    .line 266
    .line 267
    :cond_5
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 268
    .line 269
    return-object p0

    .line 270
    :pswitch_4
    check-cast p1, Ljava/lang/Throwable;

    .line 271
    .line 272
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 273
    .line 274
    .line 275
    instance-of p0, p1, Lcom/apple/android/music/model/ServerException;

    .line 276
    .line 277
    check-cast v4, Lcom/apple/android/music/settings/fragment/GiftCardRedeemDialog;

    .line 278
    .line 279
    if-eqz p0, :cond_8

    .line 280
    .line 281
    check-cast p1, Lcom/apple/android/music/model/ServerException;

    .line 282
    .line 283
    invoke-virtual {p1}, Lcom/apple/android/music/model/ServerException;->getErrorCode()I

    .line 284
    .line 285
    .line 286
    invoke-virtual {p1}, Lcom/apple/android/music/model/ServerException;->getErrorResponse()Lcom/apple/android/music/model/BaseResponse;

    .line 287
    .line 288
    .line 289
    move-result-object p0

    .line 290
    invoke-virtual {p1}, Lcom/apple/android/music/model/ServerException;->getErrorResponse()Lcom/apple/android/music/model/BaseResponse;

    .line 291
    .line 292
    .line 293
    move-result-object v0

    .line 294
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 295
    .line 296
    .line 297
    if-eqz p0, :cond_9

    .line 298
    .line 299
    invoke-virtual {p0}, Lcom/apple/android/music/model/BaseResponse;->getDialog()Ljava/lang/Object;

    .line 300
    .line 301
    .line 302
    move-result-object v0

    .line 303
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 304
    .line 305
    .line 306
    invoke-virtual {p0}, Lcom/apple/android/music/model/BaseResponse;->getDialog()Ljava/lang/Object;

    .line 307
    .line 308
    .line 309
    move-result-object v0

    .line 310
    if-nez v0, :cond_7

    .line 311
    .line 312
    invoke-virtual {v4}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 313
    .line 314
    .line 315
    move-result-object v0

    .line 316
    instance-of v0, v0, Lcom/apple/android/music/common/activity/BaseActivity;

    .line 317
    .line 318
    if-eqz v0, :cond_7

    .line 319
    .line 320
    invoke-virtual {v4}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 321
    .line 322
    .line 323
    move-result-object v0

    .line 324
    check-cast v0, Lcom/apple/android/music/common/activity/BaseActivity;

    .line 325
    .line 326
    invoke-virtual {v4, v1}, Lcom/apple/android/music/settings/fragment/GiftCardRedeemDialog;->e1(Z)V

    .line 327
    .line 328
    .line 329
    new-instance v5, Ljava/util/ArrayList;

    .line 330
    .line 331
    invoke-direct {v5, v3}, Ljava/util/ArrayList;-><init>(I)V

    .line 332
    .line 333
    .line 334
    new-instance v6, Lcom/apple/android/music/commerce/fragments/b$d;

    .line 335
    .line 336
    invoke-virtual {v4}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 337
    .line 338
    .line 339
    move-result-object v7

    .line 340
    if-eqz v7, :cond_6

    .line 341
    .line 342
    const v8, 0x7f1407a7

    .line 343
    .line 344
    .line 345
    invoke-virtual {v7, v8}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 346
    .line 347
    .line 348
    move-result-object v7

    .line 349
    goto :goto_2

    .line 350
    :cond_6
    move-object v7, v2

    .line 351
    :goto_2
    new-instance v8, Lcom/apple/android/music/search/fragments/viewpager/k;

    .line 352
    .line 353
    invoke-direct {v8, v4, v3}, Lcom/apple/android/music/search/fragments/viewpager/k;-><init>(Landroidx/fragment/app/o;I)V

    .line 354
    .line 355
    .line 356
    invoke-direct {v6, v7, v8}, Lcom/apple/android/music/commerce/fragments/b$d;-><init>(Ljava/lang/String;Landroid/view/View$OnClickListener;)V

    .line 357
    .line 358
    .line 359
    invoke-virtual {v5, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 360
    .line 361
    .line 362
    if-eqz v0, :cond_7

    .line 363
    .line 364
    new-instance v3, Lcom/apple/android/music/commerce/fragments/b$c;

    .line 365
    .line 366
    invoke-direct {v3}, Lcom/apple/android/music/commerce/fragments/b$c;-><init>()V

    .line 367
    .line 368
    .line 369
    iput-object v2, v3, Lcom/apple/android/music/commerce/fragments/b$c;->a:Ljava/lang/String;

    .line 370
    .line 371
    invoke-virtual {p0}, Lcom/apple/android/music/model/BaseResponse;->getUserPresentableErrorMessage()Ljava/lang/String;

    .line 372
    .line 373
    .line 374
    move-result-object p0

    .line 375
    iput-object p0, v3, Lcom/apple/android/music/commerce/fragments/b$c;->b:Ljava/lang/String;

    .line 376
    .line 377
    invoke-virtual {v0, v3}, Lcom/apple/android/music/commerce/activities/StoreBaseActivity;->l0(Lcom/apple/android/music/commerce/fragments/b$c;)V

    .line 378
    .line 379
    .line 380
    :cond_7
    invoke-virtual {p1}, Lcom/apple/android/music/model/ServerException;->getErrorCode()I

    .line 381
    .line 382
    .line 383
    move-result p0

    .line 384
    if-eqz p0, :cond_9

    .line 385
    .line 386
    invoke-virtual {v4, v1}, Lcom/apple/android/music/settings/fragment/GiftCardRedeemDialog;->e1(Z)V

    .line 387
    .line 388
    .line 389
    goto :goto_3

    .line 390
    :cond_8
    invoke-virtual {v4, v1}, Lcom/apple/android/music/settings/fragment/GiftCardRedeemDialog;->e1(Z)V

    .line 391
    .line 392
    .line 393
    :cond_9
    :goto_3
    invoke-virtual {v4}, Lcom/apple/android/music/settings/fragment/GiftCardRedeemDialog;->d1()Lcom/apple/android/music/amplify/AmplifyLoadingViewModel;

    .line 394
    .line 395
    .line 396
    move-result-object p0

    .line 397
    invoke-virtual {p0}, Lcom/apple/android/music/amplify/AmplifyLoadingViewModel;->getDismissOnError()Z

    .line 398
    .line 399
    .line 400
    move-result p0

    .line 401
    if-eqz p0, :cond_a

    .line 402
    .line 403
    invoke-static {v4}, Lcom/apple/android/music/utils/ExtensionsKt;->w(Landroidx/fragment/app/DialogFragment;)V

    .line 404
    .line 405
    .line 406
    :cond_a
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 407
    .line 408
    return-object p0

    .line 409
    :pswitch_5
    check-cast p1, Lcom/apple/android/music/storeapi/model/BagConfig;

    .line 410
    .line 411
    sget p0, Lcom/apple/android/music/search/fragments/viewpager/SearchActivityBaseFragment;->x:I

    .line 412
    .line 413
    const-string p0, "storeConfig"

    .line 414
    .line 415
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 416
    .line 417
    .line 418
    check-cast v4, Lcom/apple/android/music/search/fragments/viewpager/SearchActivityBaseFragment;

    .line 419
    .line 420
    invoke-virtual {v4}, Lcom/apple/android/music/common/fragment/a;->canLoadContent()Z

    .line 421
    .line 422
    .line 423
    move-result p0

    .line 424
    if-eqz p0, :cond_11

    .line 425
    .line 426
    iget-object p0, v4, Lcom/apple/android/music/search/fragments/viewpager/SearchActivityBaseFragment;->b:Lcom/apple/android/music/common/views/CustomSearchView;

    .line 427
    .line 428
    if-eqz p0, :cond_b

    .line 429
    .line 430
    invoke-virtual {p0}, Landroidx/appcompat/widget/SearchView;->getQuery()Ljava/lang/CharSequence;

    .line 431
    .line 432
    .line 433
    move-result-object p0

    .line 434
    goto :goto_4

    .line 435
    :cond_b
    move-object p0, v2

    .line 436
    :goto_4
    if-eqz p0, :cond_11

    .line 437
    .line 438
    invoke-static {p0}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 439
    .line 440
    .line 441
    move-result p0

    .line 442
    if-eqz p0, :cond_c

    .line 443
    .line 444
    goto :goto_5

    .line 445
    :cond_c
    iget-object p0, v4, Lcom/apple/android/music/search/fragments/viewpager/SearchActivityBaseFragment;->b:Lcom/apple/android/music/common/views/CustomSearchView;

    .line 446
    .line 447
    if-eqz p0, :cond_d

    .line 448
    .line 449
    invoke-virtual {p0}, Landroidx/appcompat/widget/SearchView;->getQuery()Ljava/lang/CharSequence;

    .line 450
    .line 451
    .line 452
    move-result-object v2

    .line 453
    :cond_d
    invoke-static {v2}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 454
    .line 455
    .line 456
    move-result-object p0

    .line 457
    invoke-virtual {v4}, Lcom/apple/android/music/search/fragments/viewpager/SearchActivityBaseFragment;->v1()Landroidx/viewpager2/widget/ViewPager2;

    .line 458
    .line 459
    .line 460
    move-result-object p1

    .line 461
    if-eqz p1, :cond_f

    .line 462
    .line 463
    invoke-virtual {p1}, Landroidx/viewpager2/widget/ViewPager2;->getCurrentItem()I

    .line 464
    .line 465
    .line 466
    move-result p1

    .line 467
    if-nez p1, :cond_f

    .line 468
    .line 469
    invoke-virtual {v4}, Lcom/apple/android/music/search/fragments/viewpager/SearchActivityBaseFragment;->t1()Lcom/apple/android/music/search/fragments/viewpager/b;

    .line 470
    .line 471
    .line 472
    move-result-object p1

    .line 473
    if-eqz p1, :cond_e

    .line 474
    .line 475
    iput-boolean v3, p1, Lcom/apple/android/music/search/fragments/viewpager/b;->g0:Z

    .line 476
    .line 477
    :cond_e
    invoke-virtual {v4}, Lcom/apple/android/music/search/fragments/viewpager/SearchActivityBaseFragment;->t1()Lcom/apple/android/music/search/fragments/viewpager/b;

    .line 478
    .line 479
    .line 480
    move-result-object p1

    .line 481
    if-eqz p1, :cond_11

    .line 482
    .line 483
    invoke-virtual {p1, p0}, Lcom/apple/android/music/search/fragments/viewpager/b;->K1(Ljava/lang/String;)V

    .line 484
    .line 485
    .line 486
    goto :goto_5

    .line 487
    :cond_f
    invoke-virtual {v4}, Lcom/apple/android/music/search/fragments/viewpager/SearchActivityBaseFragment;->s1()Lcom/apple/android/music/search/fragments/viewpager/Search2LibraryFragment;

    .line 488
    .line 489
    .line 490
    move-result-object p1

    .line 491
    if-eqz p1, :cond_10

    .line 492
    .line 493
    iput-boolean v3, p1, Lcom/apple/android/music/search/fragments/viewpager/Search2LibraryFragment;->h0:Z

    .line 494
    .line 495
    :cond_10
    invoke-virtual {v4}, Lcom/apple/android/music/search/fragments/viewpager/SearchActivityBaseFragment;->s1()Lcom/apple/android/music/search/fragments/viewpager/Search2LibraryFragment;

    .line 496
    .line 497
    .line 498
    move-result-object p1

    .line 499
    if-eqz p1, :cond_11

    .line 500
    .line 501
    invoke-virtual {p1, p0}, Lcom/apple/android/music/search/fragments/viewpager/Search2LibraryFragment;->K1(Ljava/lang/String;)V

    .line 502
    .line 503
    .line 504
    :cond_11
    :goto_5
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 505
    .line 506
    return-object p0

    .line 507
    :pswitch_6
    check-cast p1, Landroid/os/Bundle;

    .line 508
    .line 509
    const-string p0, "com.apple.android.music.playback.metadata.LIKE_STATE"

    .line 510
    .line 511
    check-cast v4, Lcom/apple/android/medialibrary/library/MediaLibrary$f;

    .line 512
    .line 513
    invoke-virtual {v4}, Lcom/apple/android/medialibrary/library/MediaLibrary$f;->e()I

    .line 514
    .line 515
    .line 516
    move-result v0

    .line 517
    invoke-virtual {p1, p0, v0}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 518
    .line 519
    .line 520
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 521
    .line 522
    return-object p0

    .line 523
    :pswitch_7
    check-cast v4, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;

    .line 524
    .line 525
    check-cast p1, Ljava/lang/Throwable;

    .line 526
    .line 527
    invoke-static {v4, p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;->b(Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;Ljava/lang/Throwable;)Lcom/apple/android/medialibrary/results/l;

    .line 528
    .line 529
    .line 530
    move-result-object p0

    .line 531
    return-object p0

    .line 532
    :pswitch_8
    check-cast p1, Ljava/lang/String;

    .line 533
    .line 534
    check-cast v4, Loi/l;

    .line 535
    .line 536
    invoke-interface {v4, p1}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 537
    .line 538
    .line 539
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 540
    .line 541
    return-object p0

    .line 542
    nop

    .line 543
    :pswitch_data_0
    .packed-switch 0x0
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
