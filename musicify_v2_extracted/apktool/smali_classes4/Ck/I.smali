.class public final synthetic LCk/I;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p2, p0, LCk/I;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LCk/I;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p3, p0, LCk/I;->c:Ljava/lang/Object;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 11

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    iget-object v2, p0, LCk/I;->c:Ljava/lang/Object;

    .line 4
    .line 5
    iget-object v3, p0, LCk/I;->b:Ljava/lang/Object;

    .line 6
    .line 7
    iget p0, p0, LCk/I;->a:I

    .line 8
    .line 9
    packed-switch p0, :pswitch_data_0

    .line 10
    .line 11
    .line 12
    check-cast p1, Ljava/lang/String;

    .line 13
    .line 14
    check-cast v3, Lcom/apple/android/music/replayinapp/ReplayRoomFragment;

    .line 15
    .line 16
    check-cast v2, Ljava/io/File;

    .line 17
    .line 18
    invoke-static {v3, v2, p1}, Lcom/apple/android/music/replayinapp/ReplayRoomFragment;->J1(Lcom/apple/android/music/replayinapp/ReplayRoomFragment;Ljava/io/File;Ljava/lang/String;)Lkotlin/Unit;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    return-object p0

    .line 23
    :pswitch_0
    check-cast p1, Lz0/S;

    .line 24
    .line 25
    const-string p0, "$this$DisposableEffect"

    .line 26
    .line 27
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    new-instance p0, Lk8/g1;

    .line 31
    .line 32
    check-cast v2, Lcom/apple/android/music/concerts/ConcertHubLocationPickerFragment$c;

    .line 33
    .line 34
    invoke-direct {p0, v2}, Lk8/g1;-><init>(Lcom/apple/android/music/concerts/ConcertHubLocationPickerFragment$c;)V

    .line 35
    .line 36
    .line 37
    check-cast v3, Landroidx/lifecycle/C;

    .line 38
    .line 39
    invoke-interface {v3}, Landroidx/lifecycle/C;->getLifecycle()Landroidx/lifecycle/u;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    invoke-virtual {p1, p0}, Landroidx/lifecycle/u;->a(Landroidx/lifecycle/B;)V

    .line 44
    .line 45
    .line 46
    new-instance p1, LI0/c;

    .line 47
    .line 48
    invoke-direct {p1, v3, v1, p0}, LI0/c;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 49
    .line 50
    .line 51
    return-object p1

    .line 52
    :pswitch_1
    check-cast p1, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 53
    .line 54
    sget p0, Lcom/apple/android/music/room/MultiRoomFragment;->f:I

    .line 55
    .line 56
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    check-cast v3, Lcom/apple/android/music/room/MultiRoomFragment;

    .line 60
    .line 61
    invoke-virtual {v3, v0}, Lcom/apple/android/music/common/fragment/a;->showLoader(Z)V

    .line 62
    .line 63
    .line 64
    if-eqz p1, :cond_4

    .line 65
    .line 66
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 67
    .line 68
    .line 69
    move-result-object p0

    .line 70
    if-eqz p0, :cond_5

    .line 71
    .line 72
    invoke-static {p0}, Lbi/n;->S([Ljava/lang/Object;)Ljava/lang/Object;

    .line 73
    .line 74
    .line 75
    move-result-object p0

    .line 76
    check-cast p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 77
    .line 78
    if-eqz p0, :cond_5

    .line 79
    .line 80
    check-cast v2, Lcom/apple/android/music/room/MultiRoomEpoxyController;

    .line 81
    .line 82
    invoke-virtual {v2, p0}, Lcom/airbnb/epoxy/TypedEpoxyController;->setData(Ljava/lang/Object;)V

    .line 83
    .line 84
    .line 85
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 86
    .line 87
    .line 88
    move-result-object p1

    .line 89
    if-eqz p1, :cond_0

    .line 90
    .line 91
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getName()Ljava/lang/String;

    .line 92
    .line 93
    .line 94
    :cond_0
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 95
    .line 96
    .line 97
    move-result-object p1

    .line 98
    if-eqz p1, :cond_1

    .line 99
    .line 100
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getTitle()Lcom/apple/android/music/mediaapi/models/internals/Title;

    .line 101
    .line 102
    .line 103
    move-result-object p1

    .line 104
    if-eqz p1, :cond_1

    .line 105
    .line 106
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/Title;->getStringForDisplay()Ljava/lang/String;

    .line 107
    .line 108
    .line 109
    :cond_1
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->hasUber()Z

    .line 110
    .line 111
    .line 112
    move-result p1

    .line 113
    const-string v2, "getViewLifecycleOwner(...)"

    .line 114
    .line 115
    if-eqz p1, :cond_2

    .line 116
    .line 117
    iget-object p1, v3, Lcom/apple/android/music/room/MultiRoomFragment;->a:Lcom/apple/android/music/common/recyclerview/ScrollInterceptingEpoxyRecyclerView;

    .line 118
    .line 119
    if-eqz p1, :cond_3

    .line 120
    .line 121
    invoke-virtual {v3}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 122
    .line 123
    .line 124
    move-result-object v1

    .line 125
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 126
    .line 127
    .line 128
    invoke-virtual {v3}, Lcom/apple/android/music/common/BaseActivityFragment;->getFloatingElementsViewModel()Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;

    .line 129
    .line 130
    .line 131
    move-result-object v2

    .line 132
    invoke-virtual {v2}, Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;->getContainerBottomGradientOverlayColor()Landroidx/lifecycle/H;

    .line 133
    .line 134
    .line 135
    move-result-object v2

    .line 136
    const/16 v4, 0x18

    .line 137
    .line 138
    invoke-static {p1, v1, v2, v0, v4}, Lcom/apple/android/music/common/recyclerview/epoxyDataBindingLayouts/a;->c(Landroidx/recyclerview/widget/RecyclerView;Landroidx/lifecycle/C;Landroidx/lifecycle/H;ZI)V

    .line 139
    .line 140
    .line 141
    goto :goto_0

    .line 142
    :cond_2
    iget-object p1, v3, Lcom/apple/android/music/room/MultiRoomFragment;->a:Lcom/apple/android/music/common/recyclerview/ScrollInterceptingEpoxyRecyclerView;

    .line 143
    .line 144
    if-eqz p1, :cond_3

    .line 145
    .line 146
    invoke-virtual {v3}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 147
    .line 148
    .line 149
    move-result-object v0

    .line 150
    invoke-static {v0, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 151
    .line 152
    .line 153
    invoke-virtual {v3}, Lcom/apple/android/music/common/BaseActivityFragment;->getFloatingElementsViewModel()Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;

    .line 154
    .line 155
    .line 156
    move-result-object v2

    .line 157
    invoke-virtual {v2}, Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;->getContainerBottomGradientOverlayColor()Landroidx/lifecycle/H;

    .line 158
    .line 159
    .line 160
    move-result-object v2

    .line 161
    invoke-static {p1, v0, v2, v1}, Lcom/apple/android/music/common/recyclerview/epoxyDataBindingLayouts/a;->d(Landroidx/recyclerview/widget/RecyclerView;Landroidx/lifecycle/C;Landroidx/lifecycle/H;Z)V

    .line 162
    .line 163
    .line 164
    :cond_3
    :goto_0
    invoke-virtual {v3, p0}, Lcom/apple/android/music/room/MultiRoomFragment;->s1(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 165
    .line 166
    .line 167
    goto :goto_1

    .line 168
    :cond_4
    invoke-virtual {v3, v1}, Lcom/apple/android/music/common/fragment/a;->showResponseErrorPage(Z)V

    .line 169
    .line 170
    .line 171
    :cond_5
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 172
    .line 173
    return-object p0

    .line 174
    :pswitch_2
    check-cast p1, Ljava/lang/Boolean;

    .line 175
    .line 176
    sget p0, Lcom/apple/android/music/common/activity/BaseActivity;->R0:I

    .line 177
    .line 178
    move-object v4, v3

    .line 179
    check-cast v4, Lcom/apple/android/music/common/activity/BaseActivity;

    .line 180
    .line 181
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 182
    .line 183
    .line 184
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 185
    .line 186
    .line 187
    move-result p0

    .line 188
    check-cast v2, Lcom/apple/android/music/utils/K0;

    .line 189
    .line 190
    const/4 p1, 0x0

    .line 191
    if-eqz p0, :cond_6

    .line 192
    .line 193
    iget-object p0, v2, Lcom/apple/android/music/utils/K0;->a:Ljava/lang/String;

    .line 194
    .line 195
    invoke-static {p0}, Lcom/apple/android/music/utils/J0;->i(Ljava/lang/String;)Z

    .line 196
    .line 197
    .line 198
    move-result p0

    .line 199
    if-eqz p0, :cond_6

    .line 200
    .line 201
    goto/16 :goto_4

    .line 202
    .line 203
    :cond_6
    iget-object p0, v2, Lcom/apple/android/music/utils/K0;->a:Ljava/lang/String;

    .line 204
    .line 205
    invoke-static {p0}, Lcom/apple/android/music/utils/J0;->i(Ljava/lang/String;)Z

    .line 206
    .line 207
    .line 208
    move-result p0

    .line 209
    if-eqz p0, :cond_7

    .line 210
    .line 211
    invoke-static {}, Lcom/apple/android/music/utils/i;->s()Lcom/apple/android/music/utils/x;

    .line 212
    .line 213
    .line 214
    move-result-object p0

    .line 215
    sget-object v0, Lcom/apple/android/music/utils/x;->HAS_CIP_LINKED_INDICATOR:Lcom/apple/android/music/utils/x;

    .line 216
    .line 217
    if-ne p0, v0, :cond_7

    .line 218
    .line 219
    sget-object p0, Lcom/apple/android/music/utils/StoreListener;->a:Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;

    .line 220
    .line 221
    new-instance p0, Lcom/apple/android/music/utils/StoreListener$c;

    .line 222
    .line 223
    invoke-direct {p0}, Lcom/apple/android/music/utils/StoreListener$c;-><init>()V

    .line 224
    .line 225
    .line 226
    invoke-static {p0}, Lcom/apple/android/music/utils/StoreListener;->c(Lcom/apple/android/music/utils/StoreListener$c;)V

    .line 227
    .line 228
    .line 229
    goto/16 :goto_4

    .line 230
    .line 231
    :cond_7
    iget-object p0, v2, Lcom/apple/android/music/utils/K0;->a:Ljava/lang/String;

    .line 232
    .line 233
    invoke-static {v4, p0}, Lcom/apple/android/music/utils/J0;->h(Landroid/content/Context;Ljava/lang/String;)Z

    .line 234
    .line 235
    .line 236
    move-result v0

    .line 237
    if-eqz v0, :cond_8

    .line 238
    .line 239
    invoke-virtual {v4, v2}, Lcom/apple/android/music/commerce/activities/p;->W(Lcom/apple/android/music/utils/K0;)V

    .line 240
    .line 241
    .line 242
    goto/16 :goto_4

    .line 243
    .line 244
    :cond_8
    invoke-static {}, Lgc/d;->d()Lgc/d;

    .line 245
    .line 246
    .line 247
    move-result-object v0

    .line 248
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 249
    .line 250
    .line 251
    invoke-static {v4}, Lgc/d;->f(Landroid/content/Context;)Z

    .line 252
    .line 253
    .line 254
    move-result v0

    .line 255
    if-eqz v0, :cond_13

    .line 256
    .line 257
    invoke-virtual {v4}, Landroidx/fragment/app/t;->M()Landroidx/fragment/app/H;

    .line 258
    .line 259
    .line 260
    move-result-object v0

    .line 261
    invoke-virtual {v0}, Landroidx/fragment/app/G;->Q()Z

    .line 262
    .line 263
    .line 264
    move-result v0

    .line 265
    if-nez v0, :cond_14

    .line 266
    .line 267
    const-string v0, "subscribe"

    .line 268
    .line 269
    invoke-virtual {v0, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 270
    .line 271
    .line 272
    move-result v0

    .line 273
    const-string v1, "reason"

    .line 274
    .line 275
    const-string v3, "request_params"

    .line 276
    .line 277
    if-eqz v0, :cond_a

    .line 278
    .line 279
    new-instance v9, Ljava/util/HashMap;

    .line 280
    .line 281
    invoke-direct {v9}, Ljava/util/HashMap;-><init>()V

    .line 282
    .line 283
    .line 284
    const-string p0, "splash"

    .line 285
    .line 286
    const-string v6, "splash"

    .line 287
    .line 288
    if-ne v6, p0, :cond_9

    .line 289
    .line 290
    const-string p0, "welcomeAppLaunch"

    .line 291
    .line 292
    invoke-virtual {v9, v1, p0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 293
    .line 294
    .line 295
    :cond_9
    const-string v8, "welcome"

    .line 296
    .line 297
    const-string v5, "subscribe"

    .line 298
    .line 299
    const/4 v7, 0x0

    .line 300
    invoke-static/range {v4 .. v9}, Lcom/apple/android/music/utils/J0;->e(Landroid/app/Activity;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/HashMap;)Landroid/content/Intent;

    .line 301
    .line 302
    .line 303
    move-result-object p0

    .line 304
    invoke-virtual {p0}, Landroid/content/Intent;->getExtras()Landroid/os/Bundle;

    .line 305
    .line 306
    .line 307
    move-result-object p0

    .line 308
    goto :goto_3

    .line 309
    :cond_a
    const-string v0, "redeemsrv_success"

    .line 310
    .line 311
    invoke-virtual {v0, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 312
    .line 313
    .line 314
    move-result v0

    .line 315
    if-eqz v0, :cond_b

    .line 316
    .line 317
    iget-object p0, v4, Lcom/apple/android/music/commerce/activities/StoreBaseActivity;->j0:Lcom/apple/android/music/utils/J0;

    .line 318
    .line 319
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 320
    .line 321
    .line 322
    const/4 v8, 0x0

    .line 323
    const/4 v10, 0x0

    .line 324
    const/4 v5, 0x0

    .line 325
    const/4 v6, 0x0

    .line 326
    const-string v7, "upsell"

    .line 327
    .line 328
    const/4 v9, 0x0

    .line 329
    invoke-static/range {v5 .. v10}, Lcom/apple/android/music/utils/J0;->d(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/HashMap;)Landroid/content/Intent;

    .line 330
    .line 331
    .line 332
    move-result-object p0

    .line 333
    invoke-virtual {p0}, Landroid/content/Intent;->getExtras()Landroid/os/Bundle;

    .line 334
    .line 335
    .line 336
    move-result-object p0

    .line 337
    goto :goto_3

    .line 338
    :cond_b
    iget-object v0, v2, Lcom/apple/android/music/utils/K0;->c:Ljava/lang/String;

    .line 339
    .line 340
    iget-object v5, v2, Lcom/apple/android/music/utils/K0;->b:Ljava/lang/String;

    .line 341
    .line 342
    const-string v6, "sonosauth"

    .line 343
    .line 344
    invoke-virtual {p0, v6}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 345
    .line 346
    .line 347
    move-result v7

    .line 348
    const-string v8, "bag_key"

    .line 349
    .line 350
    if-eqz v7, :cond_c

    .line 351
    .line 352
    new-instance p0, Landroid/os/Bundle;

    .line 353
    .line 354
    invoke-direct {p0}, Landroid/os/Bundle;-><init>()V

    .line 355
    .line 356
    .line 357
    invoke-virtual {p0, v8, v6}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 358
    .line 359
    .line 360
    invoke-virtual {p0, v3, p1}, Landroid/os/Bundle;->putSerializable(Ljava/lang/String;Ljava/io/Serializable;)V

    .line 361
    .line 362
    .line 363
    goto :goto_2

    .line 364
    :cond_c
    const-string v7, "welcome-carrier"

    .line 365
    .line 366
    invoke-virtual {p0, v7}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 367
    .line 368
    .line 369
    move-result v7

    .line 370
    if-eqz v7, :cond_d

    .line 371
    .line 372
    new-instance p0, Landroid/os/Bundle;

    .line 373
    .line 374
    invoke-direct {p0}, Landroid/os/Bundle;-><init>()V

    .line 375
    .line 376
    .line 377
    invoke-virtual {p0, v8, v6}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 378
    .line 379
    .line 380
    invoke-virtual {p0, v3, p1}, Landroid/os/Bundle;->putSerializable(Ljava/lang/String;Ljava/io/Serializable;)V

    .line 381
    .line 382
    .line 383
    new-instance p0, Landroid/os/Bundle;

    .line 384
    .line 385
    invoke-direct {p0}, Landroid/os/Bundle;-><init>()V

    .line 386
    .line 387
    .line 388
    invoke-virtual {p0, v8, v6}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 389
    .line 390
    .line 391
    invoke-virtual {p0, v3, p1}, Landroid/os/Bundle;->putSerializable(Ljava/lang/String;Ljava/io/Serializable;)V

    .line 392
    .line 393
    .line 394
    goto :goto_2

    .line 395
    :cond_d
    const-string v6, "pipl_required"

    .line 396
    .line 397
    invoke-virtual {p0, v6}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 398
    .line 399
    .line 400
    move-result v6

    .line 401
    if-eqz v6, :cond_e

    .line 402
    .line 403
    const-string p0, "https://apps.mzstatic.com/content/e522f431ae254056b615da223530d623/privacy-consent"

    .line 404
    .line 405
    invoke-static {p1, p0, v0}, Lcom/apple/android/music/utils/J0;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Landroid/os/Bundle;

    .line 406
    .line 407
    .line 408
    move-result-object p0

    .line 409
    goto :goto_2

    .line 410
    :cond_e
    invoke-static {p0, p1, v0}, Lcom/apple/android/music/utils/J0;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Landroid/os/Bundle;

    .line 411
    .line 412
    .line 413
    move-result-object p0

    .line 414
    :goto_2
    if-eqz v5, :cond_f

    .line 415
    .line 416
    invoke-virtual {p0, v1, v5}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 417
    .line 418
    .line 419
    :cond_f
    :goto_3
    if-eqz p0, :cond_12

    .line 420
    .line 421
    const-string v0, "isTablet"

    .line 422
    .line 423
    invoke-static {v4}, Lcom/apple/android/music/utils/f1;->j(Landroid/content/Context;)Z

    .line 424
    .line 425
    .line 426
    move-result v1

    .line 427
    invoke-virtual {p0, v0, v1}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 428
    .line 429
    .line 430
    const-string v0, "fragment_requestcode"

    .line 431
    .line 432
    const/16 v1, 0x3e9

    .line 433
    .line 434
    invoke-virtual {p0, v0, v1}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 435
    .line 436
    .line 437
    iget-object v0, v2, Lcom/apple/android/music/utils/K0;->d:Ljava/util/HashMap;

    .line 438
    .line 439
    iget-object v1, v2, Lcom/apple/android/music/utils/K0;->e:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 440
    .line 441
    if-eqz v1, :cond_11

    .line 442
    .line 443
    if-nez v0, :cond_10

    .line 444
    .line 445
    new-instance v0, Ljava/util/HashMap;

    .line 446
    .line 447
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 448
    .line 449
    .line 450
    :cond_10
    iget-object v1, v2, Lcom/apple/android/music/utils/K0;->e:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 451
    .line 452
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 453
    .line 454
    .line 455
    move-result-object v1

    .line 456
    const-string v2, "adamId"

    .line 457
    .line 458
    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 459
    .line 460
    .line 461
    :cond_11
    if-eqz v0, :cond_12

    .line 462
    .line 463
    invoke-virtual {p0, v3, v0}, Landroid/os/Bundle;->putSerializable(Ljava/lang/String;Ljava/io/Serializable;)V

    .line 464
    .line 465
    .line 466
    :cond_12
    const v0, 0x7f0a0a5b

    .line 467
    .line 468
    .line 469
    invoke-static {v4, v0, p0}, LM9/p;->b(Landroid/content/Context;ILandroid/os/Bundle;)V

    .line 470
    .line 471
    .line 472
    goto :goto_4

    .line 473
    :cond_13
    invoke-virtual {v4}, Lcom/apple/android/music/common/activity/BaseActivity;->Q0()V

    .line 474
    .line 475
    .line 476
    :cond_14
    :goto_4
    return-object p1

    .line 477
    :pswitch_3
    check-cast p1, Lm1/y0$a;

    .line 478
    .line 479
    check-cast v2, Lb0/X0;

    .line 480
    .line 481
    iget-object p0, v2, Lb0/X0;->a:Loi/a;

    .line 482
    .line 483
    check-cast v3, Ljava/util/List;

    .line 484
    .line 485
    invoke-static {v3, p0}, Lb0/S;->d(Ljava/util/List;Loi/a;)Ljava/util/ArrayList;

    .line 486
    .line 487
    .line 488
    move-result-object p0

    .line 489
    if-eqz p0, :cond_16

    .line 490
    .line 491
    invoke-virtual {p0}, Ljava/util/ArrayList;->size()I

    .line 492
    .line 493
    .line 494
    move-result v2

    .line 495
    :goto_5
    if-ge v0, v2, :cond_16

    .line 496
    .line 497
    invoke-virtual {p0, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 498
    .line 499
    .line 500
    move-result-object v3

    .line 501
    check-cast v3, Lkotlin/Pair;

    .line 502
    .line 503
    invoke-virtual {v3}, Lkotlin/Pair;->component1()Ljava/lang/Object;

    .line 504
    .line 505
    .line 506
    move-result-object v4

    .line 507
    check-cast v4, Lm1/y0;

    .line 508
    .line 509
    invoke-virtual {v3}, Lkotlin/Pair;->component2()Ljava/lang/Object;

    .line 510
    .line 511
    .line 512
    move-result-object v3

    .line 513
    check-cast v3, Loi/a;

    .line 514
    .line 515
    if-eqz v3, :cond_15

    .line 516
    .line 517
    invoke-interface {v3}, Loi/a;->invoke()Ljava/lang/Object;

    .line 518
    .line 519
    .line 520
    move-result-object v3

    .line 521
    check-cast v3, LO1/j;

    .line 522
    .line 523
    iget-wide v5, v3, LO1/j;->a:J

    .line 524
    .line 525
    goto :goto_6

    .line 526
    :cond_15
    const-wide/16 v5, 0x0

    .line 527
    .line 528
    :goto_6
    invoke-static {p1, v4, v5, v6}, Lm1/y0$a;->j(Lm1/y0$a;Lm1/y0;J)V

    .line 529
    .line 530
    .line 531
    add-int/2addr v0, v1

    .line 532
    goto :goto_5

    .line 533
    :cond_16
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 534
    .line 535
    return-object p0

    .line 536
    :pswitch_4
    check-cast v3, Loi/l;

    .line 537
    .line 538
    invoke-interface {v3, p1}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 539
    .line 540
    .line 541
    check-cast v2, Loi/l;

    .line 542
    .line 543
    invoke-interface {v2, p1}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 544
    .line 545
    .line 546
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 547
    .line 548
    return-object p0

    .line 549
    :pswitch_5
    check-cast p1, LCk/l;

    .line 550
    .line 551
    const-string p0, "item"

    .line 552
    .line 553
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 554
    .line 555
    .line 556
    check-cast v3, LCk/K;

    .line 557
    .line 558
    iget-object p0, v3, LCk/K;->r:Ljava/util/HashSet;

    .line 559
    .line 560
    invoke-interface {p1}, LCk/l;->getKey()Ljava/lang/Object;

    .line 561
    .line 562
    .line 563
    move-result-object v4

    .line 564
    invoke-virtual {p0, v4}, Ljava/util/HashSet;->contains(Ljava/lang/Object;)Z

    .line 565
    .line 566
    .line 567
    move-result p0

    .line 568
    if-eqz p0, :cond_1b

    .line 569
    .line 570
    sget-object p0, LCk/K$a;->d:[I

    .line 571
    .line 572
    iget-object v4, v3, LCk/K;->g:LCk/t0;

    .line 573
    .line 574
    invoke-virtual {v4}, Ljava/lang/Enum;->ordinal()I

    .line 575
    .line 576
    .line 577
    move-result v4

    .line 578
    aget p0, p0, v4

    .line 579
    .line 580
    const/4 v4, 0x2

    .line 581
    if-eq p0, v1, :cond_18

    .line 582
    .line 583
    if-ne p0, v4, :cond_17

    .line 584
    .line 585
    goto :goto_7

    .line 586
    :cond_17
    new-instance p0, Lai/n;

    .line 587
    .line 588
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 589
    .line 590
    .line 591
    throw p0

    .line 592
    :cond_18
    invoke-virtual {v3}, LCk/K;->f()LO/D0;

    .line 593
    .line 594
    .line 595
    move-result-object p0

    .line 596
    sget-object v3, LCk/K$a;->a:[I

    .line 597
    .line 598
    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    .line 599
    .line 600
    .line 601
    move-result p0

    .line 602
    aget p0, v3, p0

    .line 603
    .line 604
    check-cast v2, LCk/l;

    .line 605
    .line 606
    if-eq p0, v1, :cond_1a

    .line 607
    .line 608
    if-ne p0, v4, :cond_19

    .line 609
    .line 610
    invoke-interface {p1}, LCk/l;->d()J

    .line 611
    .line 612
    .line 613
    move-result-wide p0

    .line 614
    const-wide v3, 0xffffffffL

    .line 615
    .line 616
    .line 617
    .line 618
    .line 619
    and-long/2addr p0, v3

    .line 620
    long-to-int p0, p0

    .line 621
    invoke-interface {v2}, LCk/l;->d()J

    .line 622
    .line 623
    .line 624
    move-result-wide v5

    .line 625
    and-long v2, v5, v3

    .line 626
    .line 627
    long-to-int p1, v2

    .line 628
    if-ne p0, p1, :cond_1b

    .line 629
    .line 630
    goto :goto_7

    .line 631
    :cond_19
    new-instance p0, Lai/n;

    .line 632
    .line 633
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 634
    .line 635
    .line 636
    throw p0

    .line 637
    :cond_1a
    invoke-interface {p1}, LCk/l;->d()J

    .line 638
    .line 639
    .line 640
    move-result-wide p0

    .line 641
    const/16 v3, 0x20

    .line 642
    .line 643
    shr-long/2addr p0, v3

    .line 644
    long-to-int p0, p0

    .line 645
    invoke-interface {v2}, LCk/l;->d()J

    .line 646
    .line 647
    .line 648
    move-result-wide v4

    .line 649
    shr-long v2, v4, v3

    .line 650
    .line 651
    long-to-int p1, v2

    .line 652
    if-ne p0, p1, :cond_1b

    .line 653
    .line 654
    :goto_7
    move v0, v1

    .line 655
    :cond_1b
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 656
    .line 657
    .line 658
    move-result-object p0

    .line 659
    return-object p0

    .line 660
    nop

    .line 661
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
