.class public final synthetic Lcom/apple/android/music/common/actionsheet/Q;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Landroidx/fragment/app/o;


# direct methods
.method public synthetic constructor <init>(Landroidx/fragment/app/o;I)V
    .locals 0

    .line 1
    iput p2, p0, Lcom/apple/android/music/common/actionsheet/Q;->a:I

    .line 2
    .line 3
    iput-object p1, p0, Lcom/apple/android/music/common/actionsheet/Q;->b:Landroidx/fragment/app/o;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 7

    .line 1
    const/4 v0, 0x1

    .line 2
    iget v1, p0, Lcom/apple/android/music/common/actionsheet/Q;->a:I

    .line 3
    .line 4
    packed-switch v1, :pswitch_data_0

    .line 5
    .line 6
    .line 7
    iget-object p0, p0, Lcom/apple/android/music/common/actionsheet/Q;->b:Landroidx/fragment/app/o;

    .line 8
    .line 9
    check-cast p0, Lcom/apple/android/music/profiles/GenericProfileFragment;

    .line 10
    .line 11
    sget v1, Lcom/apple/android/music/profiles/GenericProfileFragment;->y:I

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/apple/android/music/profiles/GenericProfileFragment;->getVm()Lcom/apple/android/music/profiles/GenericProfileViewModel;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {v1}, Lcom/apple/android/music/profiles/GenericProfileViewModel;->getData()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    if-eqz v1, :cond_b

    .line 22
    .line 23
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    if-eqz v2, :cond_0

    .line 28
    .line 29
    check-cast v2, Lcom/apple/android/medialibrary/library/a;

    .line 30
    .line 31
    invoke-virtual {v2}, Lcom/apple/android/medialibrary/library/a;->isReady()Z

    .line 32
    .line 33
    .line 34
    move-result v2

    .line 35
    if-nez v2, :cond_0

    .line 36
    .line 37
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    invoke-static {p0}, Lcom/apple/android/music/common/r;->u0(Landroid/app/Activity;)V

    .line 42
    .line 43
    .line 44
    goto/16 :goto_4

    .line 45
    .line 46
    :cond_0
    invoke-virtual {p0, v0}, Lcom/apple/android/music/common/fragment/a;->showLoader(Z)V

    .line 47
    .line 48
    .line 49
    invoke-static {}, Lja/c;->d()Z

    .line 50
    .line 51
    .line 52
    move-result v2

    .line 53
    if-nez v2, :cond_1

    .line 54
    .line 55
    invoke-virtual {p0}, Lcom/apple/android/music/profiles/GenericProfileFragment;->s1()V

    .line 56
    .line 57
    .line 58
    :cond_1
    invoke-virtual {p0}, Lcom/apple/android/music/profiles/GenericProfileFragment;->getVm()Lcom/apple/android/music/profiles/GenericProfileViewModel;

    .line 59
    .line 60
    .line 61
    move-result-object v2

    .line 62
    invoke-virtual {v2}, Lcom/apple/android/music/profiles/GenericProfileViewModel;->isEntityInFavorites()Z

    .line 63
    .line 64
    .line 65
    move-result v2

    .line 66
    if-eqz v2, :cond_2

    .line 67
    .line 68
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 69
    .line 70
    .line 71
    move-result-object p1

    .line 72
    const-string v0, "contextualAction"

    .line 73
    .line 74
    invoke-static {p1, v1, v0}, Lcom/apple/android/music/metrics/b;->S(Landroid/content/Context;Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;)V

    .line 75
    .line 76
    .line 77
    invoke-virtual {p0}, Lcom/apple/android/music/profiles/GenericProfileFragment;->getVm()Lcom/apple/android/music/profiles/GenericProfileViewModel;

    .line 78
    .line 79
    .line 80
    move-result-object p1

    .line 81
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 82
    .line 83
    .line 84
    move-result-object p0

    .line 85
    const-string v0, "getViewLifecycleOwner(...)"

    .line 86
    .line 87
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 88
    .line 89
    .line 90
    invoke-virtual {p1, p0, v1}, Lcom/apple/android/music/profiles/GenericProfileViewModel;->setArtistInFavorites(Landroidx/lifecycle/C;Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 91
    .line 92
    .line 93
    goto/16 :goto_4

    .line 94
    .line 95
    :cond_2
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 96
    .line 97
    .line 98
    move-result-object p1

    .line 99
    const-string v2, "contextualAction"

    .line 100
    .line 101
    invoke-static {p1, v1, v2}, Lcom/apple/android/music/metrics/b;->A(Landroid/content/Context;Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;)V

    .line 102
    .line 103
    .line 104
    invoke-virtual {p0}, Lcom/apple/android/music/profiles/GenericProfileFragment;->getVm()Lcom/apple/android/music/profiles/GenericProfileViewModel;

    .line 105
    .line 106
    .line 107
    move-result-object p1

    .line 108
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 109
    .line 110
    .line 111
    move-result-object v2

    .line 112
    const-string v3, "getViewLifecycleOwner(...)"

    .line 113
    .line 114
    invoke-static {v2, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 115
    .line 116
    .line 117
    invoke-virtual {p1, v2, v1}, Lcom/apple/android/music/profiles/GenericProfileViewModel;->setArtistInFavorites(Landroidx/lifecycle/C;Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 118
    .line 119
    .line 120
    sget-object p1, Lja/c;->a0:Ljava/lang/Boolean;

    .line 121
    .line 122
    if-eqz p1, :cond_3

    .line 123
    .line 124
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 125
    .line 126
    .line 127
    move-result p1

    .line 128
    goto :goto_0

    .line 129
    :cond_3
    sget-object p1, Lja/c;->a:Lja/c;

    .line 130
    .line 131
    monitor-enter p1

    .line 132
    :try_start_0
    sget-object v1, Lja/c;->a0:Ljava/lang/Boolean;

    .line 133
    .line 134
    if-eqz v1, :cond_4

    .line 135
    .line 136
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 137
    .line 138
    .line 139
    move-result v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 140
    monitor-exit p1

    .line 141
    move p1, v1

    .line 142
    goto :goto_0

    .line 143
    :catchall_0
    move-exception p0

    .line 144
    goto/16 :goto_3

    .line 145
    .line 146
    :cond_4
    :try_start_1
    invoke-static {}, Lja/c;->f()Lja/E0;

    .line 147
    .line 148
    .line 149
    move-result-object v1

    .line 150
    sget-object v2, Lja/c;->B:LO2/e$a;

    .line 151
    .line 152
    sget-object v3, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 153
    .line 154
    invoke-virtual {v1, v2, v3}, Lja/E0;->d(LO2/e$a;Ljava/lang/Object;)Ljava/lang/Object;

    .line 155
    .line 156
    .line 157
    move-result-object v1

    .line 158
    check-cast v1, Ljava/lang/Boolean;

    .line 159
    .line 160
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 161
    .line 162
    .line 163
    move-result v2

    .line 164
    sput-object v1, Lja/c;->a0:Ljava/lang/Boolean;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 165
    .line 166
    monitor-exit p1

    .line 167
    move p1, v2

    .line 168
    :goto_0
    if-nez p1, :cond_6

    .line 169
    .line 170
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 171
    .line 172
    .line 173
    move-result-object p0

    .line 174
    instance-of p1, p0, Lcom/apple/android/music/common/activity/BaseActivity;

    .line 175
    .line 176
    if-eqz p1, :cond_5

    .line 177
    .line 178
    check-cast p0, Lcom/apple/android/music/common/activity/BaseActivity;

    .line 179
    .line 180
    goto :goto_1

    .line 181
    :cond_5
    const/4 p0, 0x0

    .line 182
    :goto_1
    if-eqz p0, :cond_b

    .line 183
    .line 184
    invoke-virtual {p0}, Lcom/apple/android/music/common/activity/BaseActivity;->O0()V

    .line 185
    .line 186
    .line 187
    goto/16 :goto_4

    .line 188
    .line 189
    :cond_6
    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 190
    .line 191
    sput-object p1, Lja/c;->a0:Ljava/lang/Boolean;

    .line 192
    .line 193
    sget-object v1, Lja/c;->a:Lja/c;

    .line 194
    .line 195
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 196
    .line 197
    .line 198
    invoke-static {}, Lja/c;->f()Lja/E0;

    .line 199
    .line 200
    .line 201
    move-result-object v1

    .line 202
    sget-object v2, Lja/c;->B:LO2/e$a;

    .line 203
    .line 204
    invoke-virtual {v1, v2, p1}, Lja/E0;->h(LO2/e$a;Ljava/lang/Object;)V

    .line 205
    .line 206
    .line 207
    sget-object p1, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 208
    .line 209
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 210
    .line 211
    .line 212
    move-result-object p1

    .line 213
    invoke-static {p1}, Lcom/apple/android/music/utils/y0$a;->a(Landroid/content/Context;)Z

    .line 214
    .line 215
    .line 216
    move-result v1

    .line 217
    if-eqz v1, :cond_7

    .line 218
    .line 219
    sget-object v1, Lcom/apple/android/music/model/AccountNotificationsStateResponse$PushNotificationType;->NOTIFICATION_SETTING_ARTISTS_SHOWS:Lcom/apple/android/music/model/AccountNotificationsStateResponse$PushNotificationType;

    .line 220
    .line 221
    invoke-virtual {v1}, Lcom/apple/android/music/model/AccountNotificationsStateResponse$PushNotificationType;->getValue()Ljava/lang/String;

    .line 222
    .line 223
    .line 224
    move-result-object v1

    .line 225
    invoke-static {p1, v1}, Lcom/apple/android/music/utils/y0$a;->b(Landroid/content/Context;Ljava/lang/String;)Z

    .line 226
    .line 227
    .line 228
    move-result v1

    .line 229
    if-eqz v1, :cond_7

    .line 230
    .line 231
    goto/16 :goto_4

    .line 232
    .line 233
    :cond_7
    invoke-static {p1}, Lcom/apple/android/music/utils/y0$a;->a(Landroid/content/Context;)Z

    .line 234
    .line 235
    .line 236
    move-result v1

    .line 237
    if-eqz v1, :cond_8

    .line 238
    .line 239
    sget-object v1, Lcom/apple/android/music/model/AccountNotificationsStateResponse$PushNotificationType;->NOTIFICATION_SETTING_ARTISTS_SHOWS:Lcom/apple/android/music/model/AccountNotificationsStateResponse$PushNotificationType;

    .line 240
    .line 241
    invoke-virtual {v1}, Lcom/apple/android/music/model/AccountNotificationsStateResponse$PushNotificationType;->getValue()Ljava/lang/String;

    .line 242
    .line 243
    .line 244
    move-result-object v1

    .line 245
    invoke-static {p1, v1}, Lcom/apple/android/music/utils/y0$a;->b(Landroid/content/Context;Ljava/lang/String;)Z

    .line 246
    .line 247
    .line 248
    move-result v1

    .line 249
    if-nez v1, :cond_8

    .line 250
    .line 251
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 252
    .line 253
    .line 254
    move-result-object p1

    .line 255
    if-eqz p1, :cond_b

    .line 256
    .line 257
    sget-object p1, Lcom/apple/android/music/pushnotifications/fragment/NotificationUpsellType;->NOTIFICATION_UPSELL_ACCOUNT_SETTING_TURN_ON:Lcom/apple/android/music/pushnotifications/fragment/NotificationUpsellType;

    .line 258
    .line 259
    invoke-virtual {p0, p1}, Lcom/apple/android/music/profiles/GenericProfileFragment;->z1(Lcom/apple/android/music/pushnotifications/fragment/NotificationUpsellType;)V

    .line 260
    .line 261
    .line 262
    goto/16 :goto_4

    .line 263
    .line 264
    :cond_8
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 265
    .line 266
    const/16 v2, 0x20

    .line 267
    .line 268
    if-le v1, v2, :cond_9

    .line 269
    .line 270
    move v1, v0

    .line 271
    goto :goto_2

    .line 272
    :cond_9
    const/4 v1, 0x0

    .line 273
    :goto_2
    if-eqz v1, :cond_a

    .line 274
    .line 275
    const-string v1, "android.permission.POST_NOTIFICATIONS"

    .line 276
    .line 277
    invoke-virtual {p0, v1}, Landroidx/fragment/app/o;->shouldShowRequestPermissionRationale(Ljava/lang/String;)Z

    .line 278
    .line 279
    .line 280
    move-result v1

    .line 281
    if-eqz v1, :cond_a

    .line 282
    .line 283
    invoke-static {p1}, Lcom/apple/android/music/utils/y0$a;->a(Landroid/content/Context;)Z

    .line 284
    .line 285
    .line 286
    move-result v1

    .line 287
    if-nez v1, :cond_a

    .line 288
    .line 289
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 290
    .line 291
    .line 292
    move-result-object p1

    .line 293
    if-eqz p1, :cond_b

    .line 294
    .line 295
    sget-object p1, Lcom/apple/android/music/pushnotifications/fragment/NotificationUpsellType;->NOTIFICATION_UPSELL_RUNTIME_PERMISSION_REQUEST:Lcom/apple/android/music/pushnotifications/fragment/NotificationUpsellType;

    .line 296
    .line 297
    invoke-virtual {p0, p1}, Lcom/apple/android/music/profiles/GenericProfileFragment;->z1(Lcom/apple/android/music/pushnotifications/fragment/NotificationUpsellType;)V

    .line 298
    .line 299
    .line 300
    goto :goto_4

    .line 301
    :cond_a
    invoke-static {p1}, Lcom/apple/android/music/utils/y0$a;->a(Landroid/content/Context;)Z

    .line 302
    .line 303
    .line 304
    move-result p1

    .line 305
    if-nez p1, :cond_b

    .line 306
    .line 307
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 308
    .line 309
    .line 310
    move-result-object p0

    .line 311
    if-eqz p0, :cond_b

    .line 312
    .line 313
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 314
    .line 315
    .line 316
    move-result-object p1

    .line 317
    const v1, 0x7f14083c

    .line 318
    .line 319
    .line 320
    invoke-virtual {p1, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 321
    .line 322
    .line 323
    move-result-object p1

    .line 324
    const-string v1, "getString(...)"

    .line 325
    .line 326
    invoke-static {p1, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 327
    .line 328
    .line 329
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 330
    .line 331
    .line 332
    move-result-object v2

    .line 333
    const v3, 0x7f14083b

    .line 334
    .line 335
    .line 336
    invoke-virtual {v2, v3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 337
    .line 338
    .line 339
    move-result-object v2

    .line 340
    invoke-static {v2, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 341
    .line 342
    .line 343
    new-instance v1, Ljava/util/ArrayList;

    .line 344
    .line 345
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 346
    .line 347
    .line 348
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 349
    .line 350
    .line 351
    move-result-object v3

    .line 352
    new-instance v4, Lcom/apple/android/music/commerce/fragments/b$d;

    .line 353
    .line 354
    const v5, 0x7f140287

    .line 355
    .line 356
    .line 357
    invoke-virtual {v3, v5}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 358
    .line 359
    .line 360
    move-result-object v5

    .line 361
    new-instance v6, Lcom/apple/android/music/player/H0;

    .line 362
    .line 363
    invoke-direct {v6, v0}, Lcom/apple/android/music/player/H0;-><init>(I)V

    .line 364
    .line 365
    .line 366
    invoke-direct {v4, v5, v6}, Lcom/apple/android/music/commerce/fragments/b$d;-><init>(Ljava/lang/String;Landroid/view/View$OnClickListener;)V

    .line 367
    .line 368
    .line 369
    invoke-virtual {v1, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 370
    .line 371
    .line 372
    new-instance v4, Lcom/apple/android/music/commerce/fragments/b$d;

    .line 373
    .line 374
    const v5, 0x7f140286

    .line 375
    .line 376
    .line 377
    invoke-virtual {v3, v5}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 378
    .line 379
    .line 380
    move-result-object v3

    .line 381
    new-instance v5, Lcom/apple/android/music/collection/mediaapi/fragment/O;

    .line 382
    .line 383
    invoke-direct {v5, p0, v0}, Lcom/apple/android/music/collection/mediaapi/fragment/O;-><init>(Ljava/lang/Object;I)V

    .line 384
    .line 385
    .line 386
    invoke-direct {v4, v3, v5}, Lcom/apple/android/music/commerce/fragments/b$d;-><init>(Ljava/lang/String;Landroid/view/View$OnClickListener;)V

    .line 387
    .line 388
    .line 389
    invoke-virtual {v1, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 390
    .line 391
    .line 392
    check-cast p0, Lcom/apple/android/music/common/activity/BaseActivity;

    .line 393
    .line 394
    invoke-virtual {p0, p1, v1, v2}, Lcom/apple/android/music/commerce/activities/StoreBaseActivity;->n0(Ljava/lang/String;Ljava/util/ArrayList;Ljava/lang/String;)V

    .line 395
    .line 396
    .line 397
    goto :goto_4

    .line 398
    :goto_3
    monitor-exit p1

    .line 399
    throw p0

    .line 400
    :cond_b
    :goto_4
    return-void

    .line 401
    :pswitch_0
    iget-object p0, p0, Lcom/apple/android/music/common/actionsheet/Q;->b:Landroidx/fragment/app/o;

    .line 402
    .line 403
    check-cast p0, Lcom/apple/android/music/common/actionsheet/S;

    .line 404
    .line 405
    iget-object p1, p0, Lcom/apple/android/music/common/actionsheet/S;->a:LAh/b;

    .line 406
    .line 407
    if-eqz p1, :cond_c

    .line 408
    .line 409
    invoke-interface {p1}, LAh/b;->e()Z

    .line 410
    .line 411
    .line 412
    :cond_c
    iget-object p1, p0, Lcom/apple/android/music/common/actionsheet/S;->a:LAh/b;

    .line 413
    .line 414
    if-eqz p1, :cond_d

    .line 415
    .line 416
    invoke-interface {p1}, LAh/b;->e()Z

    .line 417
    .line 418
    .line 419
    move-result p1

    .line 420
    if-nez p1, :cond_d

    .line 421
    .line 422
    iget-object p1, p0, Lcom/apple/android/music/common/actionsheet/S;->a:LAh/b;

    .line 423
    .line 424
    if-eqz p1, :cond_d

    .line 425
    .line 426
    invoke-interface {p1}, LAh/b;->dispose()V

    .line 427
    .line 428
    .line 429
    :cond_d
    iput-boolean v0, p0, Lcom/apple/android/music/common/actionsheet/S;->g:Z

    .line 430
    .line 431
    invoke-static {p0}, Lcom/apple/android/music/utils/ExtensionsKt;->w(Landroidx/fragment/app/DialogFragment;)V

    .line 432
    .line 433
    .line 434
    return-void

    .line 435
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
