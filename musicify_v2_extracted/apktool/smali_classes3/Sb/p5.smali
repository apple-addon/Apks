.class public final synthetic LSb/p5;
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
    iput p2, p0, LSb/p5;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LSb/p5;->b:Ljava/lang/Object;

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
    .locals 6

    .line 1
    const/high16 v0, 0x3f800000    # 1.0f

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x0

    .line 5
    const/4 v3, 0x1

    .line 6
    const/4 v4, 0x0

    .line 7
    iget v5, p0, LSb/p5;->a:I

    .line 8
    .line 9
    packed-switch v5, :pswitch_data_0

    .line 10
    .line 11
    .line 12
    check-cast p1, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 13
    .line 14
    const-string v0, "year"

    .line 15
    .line 16
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    sget v0, Lcom/apple/android/music/replayinapp/ReplayInAppFragment;->e:I

    .line 20
    .line 21
    iget-object p0, p0, LSb/p5;->b:Ljava/lang/Object;

    .line 22
    .line 23
    check-cast p0, Lcom/apple/android/music/replayinapp/ReplayInAppFragment;

    .line 24
    .line 25
    invoke-virtual {p0}, Lcom/apple/android/music/replayinapp/ReplayInAppFragment;->t1()Lcom/apple/android/music/replayinapp/ReplayInAppViewModel;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    invoke-virtual {v0, p1}, Lcom/apple/android/music/replayinapp/ReplayInAppViewModel;->onYearSelected(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 30
    .line 31
    .line 32
    invoke-virtual {p0}, Landroidx/fragment/app/o;->requireContext()Landroid/content/Context;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    sget-object v0, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->button:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    .line 37
    .line 38
    sget-object v1, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;->NAVIGATE:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;

    .line 39
    .line 40
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    if-eqz p1, :cond_0

    .line 45
    .line 46
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getYear()Ljava/lang/Integer;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    goto :goto_0

    .line 51
    :cond_0
    move-object p1, v4

    .line 52
    :goto_0
    invoke-static {p1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    invoke-static {p0, v0, v1, p1, v4}, Lcom/apple/android/music/metrics/b;->v(Landroid/content/Context;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;Ljava/lang/String;Ljava/util/ArrayList;)V

    .line 57
    .line 58
    .line 59
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 60
    .line 61
    return-object p0

    .line 62
    :pswitch_0
    check-cast p1, LV0/M;

    .line 63
    .line 64
    iget-object p0, p0, LSb/p5;->b:Ljava/lang/Object;

    .line 65
    .line 66
    check-cast p0, LI/c;

    .line 67
    .line 68
    invoke-virtual {p0}, LI/c;->d()Ljava/lang/Object;

    .line 69
    .line 70
    .line 71
    move-result-object p0

    .line 72
    check-cast p0, Ljava/lang/Number;

    .line 73
    .line 74
    invoke-virtual {p0}, Ljava/lang/Number;->floatValue()F

    .line 75
    .line 76
    .line 77
    move-result p0

    .line 78
    invoke-static {p1, p0}, Lw0/N2;->d(LV0/M;F)F

    .line 79
    .line 80
    .line 81
    move-result v2

    .line 82
    invoke-static {p1, p0}, Lw0/N2;->e(LV0/M;F)F

    .line 83
    .line 84
    .line 85
    move-result p0

    .line 86
    cmpg-float v1, p0, v1

    .line 87
    .line 88
    if-nez v1, :cond_1

    .line 89
    .line 90
    goto :goto_1

    .line 91
    :cond_1
    div-float v0, v2, p0

    .line 92
    .line 93
    :goto_1
    invoke-interface {p1, v0}, LV0/M;->f1(F)V

    .line 94
    .line 95
    .line 96
    sget-wide v0, Lw0/N2;->c:J

    .line 97
    .line 98
    invoke-interface {p1, v0, v1}, LV0/M;->y0(J)V

    .line 99
    .line 100
    .line 101
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 102
    .line 103
    return-object p0

    .line 104
    :pswitch_1
    check-cast p1, LV0/M;

    .line 105
    .line 106
    iget-object p0, p0, LSb/p5;->b:Ljava/lang/Object;

    .line 107
    .line 108
    check-cast p0, Lw0/n4;

    .line 109
    .line 110
    iget-object v2, p0, Lw0/n4;->d:Lx0/v;

    .line 111
    .line 112
    iget-object v2, v2, Lx0/v;->j:Lz0/z0;

    .line 113
    .line 114
    invoke-virtual {v2}, Lz0/p1;->a()F

    .line 115
    .line 116
    .line 117
    move-result v2

    .line 118
    iget-object p0, p0, Lw0/n4;->d:Lx0/v;

    .line 119
    .line 120
    invoke-virtual {p0}, Lx0/v;->e()Lx0/V;

    .line 121
    .line 122
    .line 123
    move-result-object p0

    .line 124
    invoke-interface {p0}, Lx0/V;->d()F

    .line 125
    .line 126
    .line 127
    move-result p0

    .line 128
    cmpg-float v3, v2, p0

    .line 129
    .line 130
    if-gez v3, :cond_2

    .line 131
    .line 132
    sub-float/2addr p0, v2

    .line 133
    goto :goto_2

    .line 134
    :cond_2
    move p0, v1

    .line 135
    :goto_2
    cmpl-float v2, p0, v1

    .line 136
    .line 137
    if-lez v2, :cond_3

    .line 138
    .line 139
    invoke-interface {p1}, LV0/M;->c()J

    .line 140
    .line 141
    .line 142
    move-result-wide v2

    .line 143
    const-wide v4, 0xffffffffL

    .line 144
    .line 145
    .line 146
    .line 147
    .line 148
    and-long/2addr v2, v4

    .line 149
    long-to-int v0, v2

    .line 150
    invoke-static {v0}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 151
    .line 152
    .line 153
    move-result v0

    .line 154
    add-float/2addr v0, p0

    .line 155
    invoke-interface {p1}, LV0/M;->c()J

    .line 156
    .line 157
    .line 158
    move-result-wide v2

    .line 159
    and-long/2addr v2, v4

    .line 160
    long-to-int p0, v2

    .line 161
    invoke-static {p0}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 162
    .line 163
    .line 164
    move-result p0

    .line 165
    div-float/2addr v0, p0

    .line 166
    :cond_3
    invoke-interface {p1, v0}, LV0/M;->f1(F)V

    .line 167
    .line 168
    .line 169
    const/high16 p0, 0x3f000000    # 0.5f

    .line 170
    .line 171
    invoke-static {p0, v1}, LV0/q;->a(FF)J

    .line 172
    .line 173
    .line 174
    move-result-wide v0

    .line 175
    invoke-interface {p1, v0, v1}, LV0/M;->y0(J)V

    .line 176
    .line 177
    .line 178
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 179
    .line 180
    return-object p0

    .line 181
    :pswitch_2
    check-cast p1, LX0/e;

    .line 182
    .line 183
    const-string v0, "$this$record"

    .line 184
    .line 185
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 186
    .line 187
    .line 188
    iget-object p0, p0, LSb/p5;->b:Ljava/lang/Object;

    .line 189
    .line 190
    check-cast p0, LX0/c;

    .line 191
    .line 192
    invoke-interface {p0}, LX0/c;->Z1()V

    .line 193
    .line 194
    .line 195
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 196
    .line 197
    return-object p0

    .line 198
    :pswitch_3
    check-cast p1, Ljava/lang/Boolean;

    .line 199
    .line 200
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 201
    .line 202
    .line 203
    move-result p1

    .line 204
    sget v0, Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment;->l0:I

    .line 205
    .line 206
    iget-object p0, p0, LSb/p5;->b:Ljava/lang/Object;

    .line 207
    .line 208
    check-cast p0, Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment;

    .line 209
    .line 210
    invoke-static {}, Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment;->u1()Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;

    .line 211
    .line 212
    .line 213
    move-result-object v0

    .line 214
    invoke-virtual {v0, p1}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->setForceCellularDataSaverEnabled(Z)V

    .line 215
    .line 216
    .line 217
    if-nez p1, :cond_5

    .line 218
    .line 219
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 220
    .line 221
    .line 222
    move-result-object p0

    .line 223
    if-eqz p0, :cond_5

    .line 224
    .line 225
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 226
    .line 227
    .line 228
    move-result-object p0

    .line 229
    if-eqz p0, :cond_5

    .line 230
    .line 231
    invoke-static {}, Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment;->u1()Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;

    .line 232
    .line 233
    .line 234
    move-result-object p1

    .line 235
    invoke-virtual {p1, p0}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->getUseCellularData(Landroid/content/Context;)Z

    .line 236
    .line 237
    .line 238
    move-result p1

    .line 239
    if-eqz p1, :cond_4

    .line 240
    .line 241
    invoke-static {}, Lgc/d;->d()Lgc/d;

    .line 242
    .line 243
    .line 244
    move-result-object p1

    .line 245
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 246
    .line 247
    .line 248
    invoke-static {p0}, Lgc/d;->h(Landroid/content/Context;)Z

    .line 249
    .line 250
    .line 251
    move-result p0

    .line 252
    if-eqz p0, :cond_4

    .line 253
    .line 254
    move v2, v3

    .line 255
    :cond_4
    invoke-static {}, Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment;->u1()Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;

    .line 256
    .line 257
    .line 258
    move-result-object p0

    .line 259
    invoke-virtual {p0, v2}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->setCellularDataSaverEnabled(Z)V

    .line 260
    .line 261
    .line 262
    :cond_5
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 263
    .line 264
    return-object p0

    .line 265
    :pswitch_4
    check-cast p1, Landroidx/databinding/ViewDataBinding;

    .line 266
    .line 267
    const-string v0, "$this$splitIntoCharacters"

    .line 268
    .line 269
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 270
    .line 271
    .line 272
    iget-object p0, p0, LSb/p5;->b:Ljava/lang/Object;

    .line 273
    .line 274
    check-cast p0, Lcom/apple/android/music/player/A;

    .line 275
    .line 276
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 277
    .line 278
    .line 279
    invoke-static {p1}, Lcom/apple/android/music/player/A;->w0(Landroidx/databinding/ViewDataBinding;)Lcom/apple/android/music/common/views/CustomTextView;

    .line 280
    .line 281
    .line 282
    move-result-object p0

    .line 283
    return-object p0

    .line 284
    :pswitch_5
    iget-object p0, p0, LSb/p5;->b:Ljava/lang/Object;

    .line 285
    .line 286
    check-cast p0, Lcom/apple/android/music/common/fragment/a;

    .line 287
    .line 288
    check-cast p1, LP9/a;

    .line 289
    .line 290
    invoke-static {p0, p1}, Lcom/apple/android/music/common/fragment/a;->d1(Lcom/apple/android/music/common/fragment/a;LP9/a;)Lkotlin/Unit;

    .line 291
    .line 292
    .line 293
    move-result-object p0

    .line 294
    return-object p0

    .line 295
    :pswitch_6
    check-cast p1, Ljava/lang/String;

    .line 296
    .line 297
    iget-object p0, p0, LSb/p5;->b:Ljava/lang/Object;

    .line 298
    .line 299
    check-cast p0, Lcom/apple/android/music/commerce/fragments/WelcomeUpsellFragment;

    .line 300
    .line 301
    if-nez p1, :cond_7

    .line 302
    .line 303
    invoke-virtual {p0, v2, v2}, Lcom/apple/android/music/commerce/fragments/p;->showLoader(ZZ)V

    .line 304
    .line 305
    .line 306
    iget-object p1, p0, Lcom/apple/android/music/commerce/fragments/WelcomeUpsellFragment;->f:Lcom/apple/android/music/common/views/CustomTextView;

    .line 307
    .line 308
    if-eqz p1, :cond_6

    .line 309
    .line 310
    invoke-virtual {p1, v3}, Lcom/apple/android/music/common/views/CustomTextView;->setEnabled(Z)V

    .line 311
    .line 312
    .line 313
    :cond_6
    iget-object p0, p0, Lcom/apple/android/music/commerce/fragments/WelcomeUpsellFragment;->g:Lcom/apple/android/music/common/views/CustomTextButton;

    .line 314
    .line 315
    if-eqz p0, :cond_a

    .line 316
    .line 317
    invoke-virtual {p0, v3}, Landroid/view/View;->setEnabled(Z)V

    .line 318
    .line 319
    .line 320
    goto :goto_3

    .line 321
    :cond_7
    const-string v0, "cip_code_engagementCheckInProgress"

    .line 322
    .line 323
    invoke-virtual {p1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 324
    .line 325
    .line 326
    move-result p1

    .line 327
    if-eqz p1, :cond_9

    .line 328
    .line 329
    invoke-virtual {p0, v3, v2}, Lcom/apple/android/music/commerce/fragments/p;->showLoader(ZZ)V

    .line 330
    .line 331
    .line 332
    iget-object p1, p0, Lcom/apple/android/music/commerce/fragments/WelcomeUpsellFragment;->f:Lcom/apple/android/music/common/views/CustomTextView;

    .line 333
    .line 334
    if-eqz p1, :cond_8

    .line 335
    .line 336
    invoke-virtual {p1, v2}, Lcom/apple/android/music/common/views/CustomTextView;->setEnabled(Z)V

    .line 337
    .line 338
    .line 339
    :cond_8
    iget-object p0, p0, Lcom/apple/android/music/commerce/fragments/WelcomeUpsellFragment;->g:Lcom/apple/android/music/common/views/CustomTextButton;

    .line 340
    .line 341
    if-eqz p0, :cond_a

    .line 342
    .line 343
    invoke-virtual {p0, v2}, Landroid/view/View;->setEnabled(Z)V

    .line 344
    .line 345
    .line 346
    goto :goto_3

    .line 347
    :cond_9
    invoke-static {p0, v3}, Lcom/apple/android/music/commerce/fragments/p;->d1(Lcom/apple/android/music/commerce/fragments/p;I)V

    .line 348
    .line 349
    .line 350
    :cond_a
    :goto_3
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 351
    .line 352
    return-object p0

    .line 353
    :pswitch_7
    check-cast p1, Ljava/lang/Boolean;

    .line 354
    .line 355
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 356
    .line 357
    .line 358
    iget-object p0, p0, LSb/p5;->b:Ljava/lang/Object;

    .line 359
    .line 360
    check-cast p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;

    .line 361
    .line 362
    iget-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->g:Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;

    .line 363
    .line 364
    if-eqz p1, :cond_c

    .line 365
    .line 366
    invoke-virtual {p1}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->getHasNoSearchResults()Z

    .line 367
    .line 368
    .line 369
    move-result p1

    .line 370
    if-eqz p1, :cond_b

    .line 371
    .line 372
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->B1()Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;

    .line 373
    .line 374
    .line 375
    move-result-object p0

    .line 376
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->refreshData()V

    .line 377
    .line 378
    .line 379
    :cond_b
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 380
    .line 381
    return-object p0

    .line 382
    :cond_c
    const-string p0, "playlistPageController"

    .line 383
    .line 384
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 385
    .line 386
    .line 387
    throw v4

    .line 388
    :pswitch_8
    iget-object p0, p0, LSb/p5;->b:Ljava/lang/Object;

    .line 389
    .line 390
    check-cast p0, LSb/i5;

    .line 391
    .line 392
    check-cast p1, Lz0/S;

    .line 393
    .line 394
    const-string v0, "$this$DisposableEffect"

    .line 395
    .line 396
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 397
    .line 398
    .line 399
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 400
    .line 401
    .line 402
    new-instance p1, Landroid/os/Handler;

    .line 403
    .line 404
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 405
    .line 406
    .line 407
    move-result-object v0

    .line 408
    invoke-direct {p1, v0}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 409
    .line 410
    .line 411
    iput-object p1, p0, LSb/i5;->m:Landroid/os/Handler;

    .line 412
    .line 413
    iget-boolean p1, p0, LSb/i5;->g:Z

    .line 414
    .line 415
    if-eqz p1, :cond_d

    .line 416
    .line 417
    goto :goto_4

    .line 418
    :cond_d
    :try_start_0
    invoke-static {}, Llh/b;->b()Llh/b;

    .line 419
    .line 420
    .line 421
    move-result-object p1

    .line 422
    invoke-virtual {p1, p0}, Llh/b;->e(Ljava/lang/Object;)Z

    .line 423
    .line 424
    .line 425
    move-result p1

    .line 426
    if-nez p1, :cond_e

    .line 427
    .line 428
    invoke-static {}, Llh/b;->b()Llh/b;

    .line 429
    .line 430
    .line 431
    move-result-object p1

    .line 432
    invoke-virtual {p1, v2, p0, v2}, Llh/b;->j(ILjava/lang/Object;Z)V

    .line 433
    .line 434
    .line 435
    :cond_e
    iput-boolean v3, p0, LSb/i5;->g:Z
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 436
    .line 437
    goto :goto_4

    .line 438
    :catch_0
    iput-boolean v2, p0, LSb/i5;->g:Z

    .line 439
    .line 440
    :goto_4
    iget-object p1, p0, LSb/i5;->f:LSb/l5;

    .line 441
    .line 442
    if-nez p1, :cond_f

    .line 443
    .line 444
    new-instance p1, LSb/l5;

    .line 445
    .line 446
    invoke-direct {p1, p0}, LSb/l5;-><init>(LSb/i5;)V

    .line 447
    .line 448
    .line 449
    iput-object p1, p0, LSb/i5;->f:LSb/l5;

    .line 450
    .line 451
    :cond_f
    invoke-static {p1}, Lcom/apple/android/music/download/controller/a;->u(Lt8/c;)V

    .line 452
    .line 453
    .line 454
    invoke-static {p1}, Lcom/apple/android/music/download/controller/a;->q(Lt8/c;)V

    .line 455
    .line 456
    .line 457
    iget-object p1, p0, LSb/i5;->i:LUj/d;

    .line 458
    .line 459
    if-eqz p1, :cond_10

    .line 460
    .line 461
    invoke-static {p1}, LNj/H;->g(LNj/G;)Z

    .line 462
    .line 463
    .line 464
    move-result p1

    .line 465
    if-ne p1, v3, :cond_10

    .line 466
    .line 467
    goto :goto_5

    .line 468
    :cond_10
    sget-object p1, LNj/Y;->a:LXj/c;

    .line 469
    .line 470
    sget-object p1, LUj/q;->a:LOj/e;

    .line 471
    .line 472
    invoke-static {}, LGj/p;->c()LNj/L0;

    .line 473
    .line 474
    .line 475
    move-result-object v0

    .line 476
    invoke-virtual {p1, v0}, Lei/a;->plus(Lei/e;)Lei/e;

    .line 477
    .line 478
    .line 479
    move-result-object p1

    .line 480
    invoke-static {p1}, LNj/H;->a(Lei/e;)LUj/d;

    .line 481
    .line 482
    .line 483
    move-result-object p1

    .line 484
    iput-object p1, p0, LSb/i5;->i:LUj/d;

    .line 485
    .line 486
    new-instance v0, LSb/o5;

    .line 487
    .line 488
    invoke-direct {v0, p0, v4}, LSb/o5;-><init>(LSb/i5;Lkotlin/coroutines/Continuation;)V

    .line 489
    .line 490
    .line 491
    const/4 v1, 0x3

    .line 492
    invoke-static {p1, v4, v4, v0, v1}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 493
    .line 494
    .line 495
    move-result-object p1

    .line 496
    iput-object p1, p0, LSb/i5;->j:LNj/J0;

    .line 497
    .line 498
    :goto_5
    new-instance p1, LSb/r5;

    .line 499
    .line 500
    invoke-direct {p1, p0}, LSb/r5;-><init>(LSb/i5;)V

    .line 501
    .line 502
    .line 503
    return-object p1

    .line 504
    nop

    .line 505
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
