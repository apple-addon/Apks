.class public final synthetic LVb/A0;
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
    iput p2, p0, LVb/A0;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LVb/A0;->b:Ljava/lang/Object;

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
    .locals 18

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const-string v2, "$this$graphicsLayer"

    .line 5
    .line 6
    const/4 v3, 0x0

    .line 7
    const/4 v4, 0x1

    .line 8
    const/4 v5, 0x0

    .line 9
    iget-object v6, v0, LVb/A0;->b:Ljava/lang/Object;

    .line 10
    .line 11
    iget v0, v0, LVb/A0;->a:I

    .line 12
    .line 13
    packed-switch v0, :pswitch_data_0

    .line 14
    .line 15
    .line 16
    move-object/from16 v0, p1

    .line 17
    .line 18
    check-cast v0, LV0/M;

    .line 19
    .line 20
    invoke-static {v0, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    check-cast v6, Lz0/q0;

    .line 24
    .line 25
    invoke-interface {v6}, Lz0/W;->a()F

    .line 26
    .line 27
    .line 28
    move-result v1

    .line 29
    invoke-interface {v0, v1}, LV0/M;->F(F)V

    .line 30
    .line 31
    .line 32
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 33
    .line 34
    return-object v0

    .line 35
    :pswitch_0
    move-object/from16 v0, p1

    .line 36
    .line 37
    check-cast v0, LV0/M;

    .line 38
    .line 39
    invoke-static {v0, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    check-cast v6, Loi/a;

    .line 43
    .line 44
    invoke-interface {v6}, Loi/a;->invoke()Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object v2

    .line 48
    check-cast v2, Ljava/lang/Number;

    .line 49
    .line 50
    invoke-virtual {v2}, Ljava/lang/Number;->floatValue()F

    .line 51
    .line 52
    .line 53
    move-result v2

    .line 54
    const v3, 0x3d4ccccd    # 0.05f

    .line 55
    .line 56
    .line 57
    mul-float/2addr v3, v2

    .line 58
    const/high16 v4, 0x3f800000    # 1.0f

    .line 59
    .line 60
    add-float/2addr v3, v4

    .line 61
    invoke-interface {v0, v3}, LV0/M;->r0(F)V

    .line 62
    .line 63
    .line 64
    invoke-interface {v0, v3}, LV0/M;->f1(F)V

    .line 65
    .line 66
    .line 67
    sub-float v2, v4, v2

    .line 68
    .line 69
    invoke-static {v2, v1, v4}, Lui/j;->g(FFF)F

    .line 70
    .line 71
    .line 72
    move-result v1

    .line 73
    invoke-interface {v0, v1}, LV0/M;->r(F)V

    .line 74
    .line 75
    .line 76
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 77
    .line 78
    return-object v0

    .line 79
    :pswitch_1
    move-object/from16 v0, p1

    .line 80
    .line 81
    check-cast v0, Ljava/lang/Boolean;

    .line 82
    .line 83
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 84
    .line 85
    .line 86
    move-result v0

    .line 87
    sget v1, Lcom/apple/android/music/settings2/fragment/SettingsFragment;->Y:I

    .line 88
    .line 89
    if-eqz v0, :cond_0

    .line 90
    .line 91
    check-cast v6, Lcom/apple/android/music/settings2/fragment/SettingsFragment;

    .line 92
    .line 93
    invoke-static {v6}, LE/a;->g(Landroidx/lifecycle/C;)Landroidx/lifecycle/x;

    .line 94
    .line 95
    .line 96
    move-result-object v0

    .line 97
    new-instance v1, Lcom/apple/android/music/settings2/fragment/SettingsFragment$f;

    .line 98
    .line 99
    invoke-direct {v1, v6, v5}, Lcom/apple/android/music/settings2/fragment/SettingsFragment$f;-><init>(Lcom/apple/android/music/settings2/fragment/SettingsFragment;Lkotlin/coroutines/Continuation;)V

    .line 100
    .line 101
    .line 102
    const/4 v2, 0x3

    .line 103
    invoke-static {v0, v5, v5, v1, v2}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 104
    .line 105
    .line 106
    :cond_0
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 107
    .line 108
    return-object v0

    .line 109
    :pswitch_2
    move-object/from16 v0, p1

    .line 110
    .line 111
    check-cast v0, Lcom/apple/android/music/storeapi/model/responses/commerce/RedeemCodeResponse;

    .line 112
    .line 113
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 114
    .line 115
    .line 116
    check-cast v6, Lcom/apple/android/music/settings/fragment/GiftCardRedeemDialog;

    .line 117
    .line 118
    if-eqz v0, :cond_1

    .line 119
    .line 120
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/model/responses/commerce/RedeemCodeResponse;->isSuccess()Z

    .line 121
    .line 122
    .line 123
    move-result v1

    .line 124
    if-eqz v1, :cond_1

    .line 125
    .line 126
    invoke-virtual {v6}, Lcom/apple/android/music/settings/fragment/GiftCardRedeemDialog;->d1()Lcom/apple/android/music/amplify/AmplifyLoadingViewModel;

    .line 127
    .line 128
    .line 129
    move-result-object v0

    .line 130
    invoke-virtual {v0}, Lcom/apple/android/music/amplify/AmplifyLoadingViewModel;->postRedeemCodeDetails()V

    .line 131
    .line 132
    .line 133
    goto :goto_2

    .line 134
    :cond_1
    new-instance v1, Ljava/util/ArrayList;

    .line 135
    .line 136
    invoke-direct {v1, v4}, Ljava/util/ArrayList;-><init>(I)V

    .line 137
    .line 138
    .line 139
    new-instance v2, Lcom/apple/android/music/commerce/fragments/b$d;

    .line 140
    .line 141
    invoke-virtual {v6}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 142
    .line 143
    .line 144
    move-result-object v7

    .line 145
    if-eqz v7, :cond_2

    .line 146
    .line 147
    const v8, 0x7f1407a7

    .line 148
    .line 149
    .line 150
    invoke-virtual {v7, v8}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 151
    .line 152
    .line 153
    move-result-object v7

    .line 154
    goto :goto_0

    .line 155
    :cond_2
    move-object v7, v5

    .line 156
    :goto_0
    new-instance v8, Lcom/apple/android/music/search/fragments/viewpager/l;

    .line 157
    .line 158
    invoke-direct {v8, v6, v4}, Lcom/apple/android/music/search/fragments/viewpager/l;-><init>(Landroidx/fragment/app/o;I)V

    .line 159
    .line 160
    .line 161
    invoke-direct {v2, v7, v8}, Lcom/apple/android/music/commerce/fragments/b$d;-><init>(Ljava/lang/String;Landroid/view/View$OnClickListener;)V

    .line 162
    .line 163
    .line 164
    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 165
    .line 166
    .line 167
    invoke-virtual {v6}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 168
    .line 169
    .line 170
    move-result-object v2

    .line 171
    instance-of v4, v2, Lcom/apple/android/music/common/activity/BaseActivity;

    .line 172
    .line 173
    if-eqz v4, :cond_3

    .line 174
    .line 175
    check-cast v2, Lcom/apple/android/music/common/activity/BaseActivity;

    .line 176
    .line 177
    goto :goto_1

    .line 178
    :cond_3
    move-object v2, v5

    .line 179
    :goto_1
    if-eqz v0, :cond_4

    .line 180
    .line 181
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/model/responses/commerce/RedeemCodeResponse;->getUserPresentableErrorMessage()Ljava/lang/String;

    .line 182
    .line 183
    .line 184
    :cond_4
    invoke-virtual {v6, v3}, Lcom/apple/android/music/settings/fragment/GiftCardRedeemDialog;->e1(Z)V

    .line 185
    .line 186
    .line 187
    if-eqz v2, :cond_6

    .line 188
    .line 189
    new-instance v4, Lcom/apple/android/music/commerce/fragments/b$c;

    .line 190
    .line 191
    invoke-direct {v4}, Lcom/apple/android/music/commerce/fragments/b$c;-><init>()V

    .line 192
    .line 193
    .line 194
    iput-object v5, v4, Lcom/apple/android/music/commerce/fragments/b$c;->a:Ljava/lang/String;

    .line 195
    .line 196
    iput-object v1, v4, Lcom/apple/android/music/commerce/fragments/b$c;->c:Ljava/util/ArrayList;

    .line 197
    .line 198
    if-eqz v0, :cond_5

    .line 199
    .line 200
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/model/responses/commerce/RedeemCodeResponse;->getUserPresentableErrorMessage()Ljava/lang/String;

    .line 201
    .line 202
    .line 203
    move-result-object v5

    .line 204
    :cond_5
    iput-object v5, v4, Lcom/apple/android/music/commerce/fragments/b$c;->b:Ljava/lang/String;

    .line 205
    .line 206
    iput-boolean v3, v4, Lcom/apple/android/music/commerce/fragments/b$c;->d:Z

    .line 207
    .line 208
    invoke-virtual {v2, v4}, Lcom/apple/android/music/commerce/activities/StoreBaseActivity;->l0(Lcom/apple/android/music/commerce/fragments/b$c;)V

    .line 209
    .line 210
    .line 211
    :cond_6
    :goto_2
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 212
    .line 213
    return-object v0

    .line 214
    :pswitch_3
    check-cast v6, Lcom/apple/android/music/playback/queue/LibraryItemListPlaybackQueueItemProvider;

    .line 215
    .line 216
    move-object/from16 v0, p1

    .line 217
    .line 218
    check-cast v0, Lcom/apple/android/music/common/v0;

    .line 219
    .line 220
    invoke-static {v6, v0}, Lcom/apple/android/music/playback/queue/LibraryItemListPlaybackQueueItemProvider;->a(Lcom/apple/android/music/playback/queue/LibraryItemListPlaybackQueueItemProvider;Lcom/apple/android/music/common/v0;)Lkotlin/Unit;

    .line 221
    .line 222
    .line 223
    move-result-object v0

    .line 224
    return-object v0

    .line 225
    :pswitch_4
    move-object/from16 v0, p1

    .line 226
    .line 227
    check-cast v0, Lz0/S;

    .line 228
    .line 229
    new-instance v0, Lb0/H;

    .line 230
    .line 231
    check-cast v6, Lm0/q;

    .line 232
    .line 233
    invoke-direct {v0, v6}, Lb0/H;-><init>(Lm0/q;)V

    .line 234
    .line 235
    .line 236
    return-object v0

    .line 237
    :pswitch_5
    move-object/from16 v0, p1

    .line 238
    .line 239
    check-cast v0, Ljava/lang/Float;

    .line 240
    .line 241
    invoke-virtual {v0}, Ljava/lang/Float;->floatValue()F

    .line 242
    .line 243
    .line 244
    move-result v2

    .line 245
    check-cast v6, LX/U;

    .line 246
    .line 247
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 248
    .line 249
    .line 250
    invoke-static {v6}, LJ2/a;->c(LX/U;)J

    .line 251
    .line 252
    .line 253
    move-result-wide v7

    .line 254
    iget v9, v6, LX/U;->i:F

    .line 255
    .line 256
    add-float/2addr v9, v2

    .line 257
    float-to-double v10, v9

    .line 258
    invoke-static {v10, v11}, Lqi/a;->c(D)J

    .line 259
    .line 260
    .line 261
    move-result-wide v10

    .line 262
    long-to-float v12, v10

    .line 263
    sub-float/2addr v9, v12

    .line 264
    iput v9, v6, LX/U;->i:F

    .line 265
    .line 266
    invoke-static {v2}, Ljava/lang/Math;->abs(F)F

    .line 267
    .line 268
    .line 269
    move-result v9

    .line 270
    const v12, 0x38d1b717    # 1.0E-4f

    .line 271
    .line 272
    .line 273
    cmpg-float v9, v9, v12

    .line 274
    .line 275
    if-gez v9, :cond_7

    .line 276
    .line 277
    goto/16 :goto_7

    .line 278
    .line 279
    :cond_7
    add-long v12, v7, v10

    .line 280
    .line 281
    iget-wide v14, v6, LX/U;->h:J

    .line 282
    .line 283
    iget-wide v9, v6, LX/U;->g:J

    .line 284
    .line 285
    move-wide/from16 v16, v9

    .line 286
    .line 287
    invoke-static/range {v12 .. v17}, Lui/j;->j(JJJ)J

    .line 288
    .line 289
    .line 290
    move-result-wide v9

    .line 291
    cmp-long v2, v12, v9

    .line 292
    .line 293
    if-eqz v2, :cond_8

    .line 294
    .line 295
    move v2, v4

    .line 296
    goto :goto_3

    .line 297
    :cond_8
    move v2, v3

    .line 298
    :goto_3
    sub-long/2addr v9, v7

    .line 299
    long-to-float v7, v9

    .line 300
    iput v7, v6, LX/U;->j:F

    .line 301
    .line 302
    invoke-static {v9, v10}, Ljava/lang/Math;->abs(J)J

    .line 303
    .line 304
    .line 305
    move-result-wide v11

    .line 306
    const-wide/16 v13, 0x0

    .line 307
    .line 308
    cmp-long v8, v11, v13

    .line 309
    .line 310
    if-eqz v8, :cond_b

    .line 311
    .line 312
    cmpl-float v8, v7, v1

    .line 313
    .line 314
    if-lez v8, :cond_9

    .line 315
    .line 316
    move v8, v4

    .line 317
    goto :goto_4

    .line 318
    :cond_9
    move v8, v3

    .line 319
    :goto_4
    invoke-static {v8}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 320
    .line 321
    .line 322
    move-result-object v8

    .line 323
    iget-object v11, v6, LX/U;->H:Lz0/C0;

    .line 324
    .line 325
    invoke-virtual {v11, v8}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 326
    .line 327
    .line 328
    cmpg-float v7, v7, v1

    .line 329
    .line 330
    if-gez v7, :cond_a

    .line 331
    .line 332
    move v3, v4

    .line 333
    :cond_a
    invoke-static {v3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 334
    .line 335
    .line 336
    move-result-object v3

    .line 337
    iget-object v7, v6, LX/U;->I:Lz0/C0;

    .line 338
    .line 339
    invoke-virtual {v7, v3}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 340
    .line 341
    .line 342
    :cond_b
    iget-object v3, v6, LX/U;->p:Lz0/C0;

    .line 343
    .line 344
    invoke-virtual {v3}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 345
    .line 346
    .line 347
    move-result-object v3

    .line 348
    check-cast v3, LX/J;

    .line 349
    .line 350
    long-to-int v7, v9

    .line 351
    neg-int v8, v7

    .line 352
    invoke-virtual {v3, v8}, LX/J;->m(I)LX/J;

    .line 353
    .line 354
    .line 355
    move-result-object v3

    .line 356
    if-eqz v3, :cond_c

    .line 357
    .line 358
    iget-object v11, v6, LX/U;->b:LX/J;

    .line 359
    .line 360
    if-eqz v11, :cond_c

    .line 361
    .line 362
    invoke-virtual {v11, v8}, LX/J;->m(I)LX/J;

    .line 363
    .line 364
    .line 365
    move-result-object v8

    .line 366
    if-eqz v8, :cond_d

    .line 367
    .line 368
    iput-object v8, v6, LX/U;->b:LX/J;

    .line 369
    .line 370
    :cond_c
    move-object v5, v3

    .line 371
    :cond_d
    if-eqz v5, :cond_e

    .line 372
    .line 373
    iget-boolean v1, v6, LX/U;->a:Z

    .line 374
    .line 375
    invoke-virtual {v6, v5, v1, v4}, LX/U;->h(LX/J;ZZ)V

    .line 376
    .line 377
    .line 378
    iget-object v1, v6, LX/U;->D:Lz0/t0;

    .line 379
    .line 380
    invoke-static {v1}, LW/B0;->b(Lz0/t0;)V

    .line 381
    .line 382
    .line 383
    goto :goto_6

    .line 384
    :cond_e
    iget-object v3, v6, LX/U;->d:LX/M;

    .line 385
    .line 386
    iget-object v4, v3, LX/M;->a:LX/U;

    .line 387
    .line 388
    invoke-virtual {v4}, LX/U;->q()I

    .line 389
    .line 390
    .line 391
    move-result v5

    .line 392
    if-nez v5, :cond_f

    .line 393
    .line 394
    goto :goto_5

    .line 395
    :cond_f
    int-to-float v1, v7

    .line 396
    invoke-virtual {v4}, LX/U;->q()I

    .line 397
    .line 398
    .line 399
    move-result v4

    .line 400
    int-to-float v4, v4

    .line 401
    div-float/2addr v1, v4

    .line 402
    :goto_5
    iget-object v3, v3, LX/M;->c:Lz0/z0;

    .line 403
    .line 404
    invoke-virtual {v3}, Lz0/p1;->a()F

    .line 405
    .line 406
    .line 407
    move-result v4

    .line 408
    add-float/2addr v4, v1

    .line 409
    invoke-virtual {v3, v4}, Lz0/p1;->o(F)V

    .line 410
    .line 411
    .line 412
    iget-object v1, v6, LX/U;->z:Lz0/C0;

    .line 413
    .line 414
    invoke-virtual {v1}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 415
    .line 416
    .line 417
    move-result-object v1

    .line 418
    check-cast v1, Lm1/C0;

    .line 419
    .line 420
    if-eqz v1, :cond_10

    .line 421
    .line 422
    invoke-interface {v1}, Lm1/C0;->f()V

    .line 423
    .line 424
    .line 425
    :cond_10
    :goto_6
    if-eqz v2, :cond_11

    .line 426
    .line 427
    invoke-static {v9, v10}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 428
    .line 429
    .line 430
    move-result-object v0

    .line 431
    :cond_11
    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    .line 432
    .line 433
    .line 434
    move-result v2

    .line 435
    :goto_7
    invoke-static {v2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 436
    .line 437
    .line 438
    move-result-object v0

    .line 439
    return-object v0

    .line 440
    :pswitch_6
    move-object/from16 v0, p1

    .line 441
    .line 442
    check-cast v0, Lw1/L;

    .line 443
    .line 444
    const-string v1, "$this$semantics"

    .line 445
    .line 446
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 447
    .line 448
    .line 449
    invoke-static {v0, v3}, Lw1/H;->n(Lw1/L;I)V

    .line 450
    .line 451
    .line 452
    check-cast v6, Ljava/lang/String;

    .line 453
    .line 454
    invoke-static {v6, v0}, Lw1/H;->h(Ljava/lang/String;Lw1/L;)V

    .line 455
    .line 456
    .line 457
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 458
    .line 459
    return-object v0

    .line 460
    nop

    .line 461
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
