.class public final synthetic LF7/g;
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
    iput p2, p0, LF7/g;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LF7/g;->b:Ljava/lang/Object;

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
    .locals 18

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v1, v0, LF7/g;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iget v0, v0, LF7/g;->a:I

    .line 6
    .line 7
    packed-switch v0, :pswitch_data_0

    .line 8
    .line 9
    .line 10
    check-cast v1, Lm0/q;

    .line 11
    .line 12
    iget-object v0, v1, Lm0/q;->a:Ll0/m1;

    .line 13
    .line 14
    invoke-virtual {v0}, Ll0/m1;->d()Lk0/b;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    iget-wide v2, v0, Lk0/b;->d:J

    .line 19
    .line 20
    invoke-static {v2, v3}, Lz1/W;->d(J)Z

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    iget-object v2, v1, Lm0/q;->t:Lz0/C0;

    .line 25
    .line 26
    if-eqz v0, :cond_0

    .line 27
    .line 28
    invoke-virtual {v2}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object v3

    .line 32
    check-cast v3, Lm0/L;

    .line 33
    .line 34
    sget-object v4, Lm0/L;->Cursor:Lm0/L;

    .line 35
    .line 36
    if-eq v3, v4, :cond_1

    .line 37
    .line 38
    :cond_0
    if-nez v0, :cond_7

    .line 39
    .line 40
    invoke-virtual {v2}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    check-cast v0, Lm0/L;

    .line 45
    .line 46
    sget-object v2, Lm0/L;->Selection:Lm0/L;

    .line 47
    .line 48
    if-ne v0, v2, :cond_7

    .line 49
    .line 50
    :cond_1
    invoke-virtual {v1}, Lm0/q;->l()Lb0/F0;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    if-nez v0, :cond_7

    .line 55
    .line 56
    iget-object v0, v1, Lm0/q;->l:Lz0/C0;

    .line 57
    .line 58
    invoke-virtual {v0}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    check-cast v0, Ljava/lang/Boolean;

    .line 63
    .line 64
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 65
    .line 66
    .line 67
    move-result v0

    .line 68
    if-eqz v0, :cond_7

    .line 69
    .line 70
    invoke-virtual {v1}, Lm0/q;->q()Lm1/A;

    .line 71
    .line 72
    .line 73
    move-result-object v0

    .line 74
    if-nez v0, :cond_2

    .line 75
    .line 76
    goto/16 :goto_1

    .line 77
    .line 78
    :cond_2
    invoke-static {v0}, Lp0/Y;->b(Lm1/A;)LU0/d;

    .line 79
    .line 80
    .line 81
    move-result-object v2

    .line 82
    invoke-virtual {v2}, LU0/d;->f()J

    .line 83
    .line 84
    .line 85
    move-result-wide v3

    .line 86
    invoke-interface {v0, v3, v4}, Lm1/A;->I(J)J

    .line 87
    .line 88
    .line 89
    move-result-wide v3

    .line 90
    invoke-virtual {v2}, LU0/d;->e()J

    .line 91
    .line 92
    .line 93
    move-result-wide v5

    .line 94
    invoke-static {v3, v4, v5, v6}, LL0/a;->e(JJ)LU0/d;

    .line 95
    .line 96
    .line 97
    move-result-object v0

    .line 98
    invoke-virtual {v1}, Lm0/q;->q()Lm1/A;

    .line 99
    .line 100
    .line 101
    move-result-object v2

    .line 102
    if-eqz v2, :cond_6

    .line 103
    .line 104
    iget-object v3, v1, Lm0/q;->a:Ll0/m1;

    .line 105
    .line 106
    invoke-virtual {v3}, Ll0/m1;->d()Lk0/b;

    .line 107
    .line 108
    .line 109
    move-result-object v3

    .line 110
    iget-wide v4, v3, Lk0/b;->d:J

    .line 111
    .line 112
    invoke-static {v4, v5}, Lz1/W;->d(J)Z

    .line 113
    .line 114
    .line 115
    move-result v4

    .line 116
    if-eqz v4, :cond_3

    .line 117
    .line 118
    invoke-virtual {v1}, Lm0/q;->k()LU0/d;

    .line 119
    .line 120
    .line 121
    move-result-object v1

    .line 122
    invoke-virtual {v1}, LU0/d;->f()J

    .line 123
    .line 124
    .line 125
    move-result-wide v3

    .line 126
    invoke-interface {v2, v3, v4}, Lm1/A;->I(J)J

    .line 127
    .line 128
    .line 129
    move-result-wide v2

    .line 130
    invoke-virtual {v1}, LU0/d;->e()J

    .line 131
    .line 132
    .line 133
    move-result-wide v4

    .line 134
    invoke-static {v2, v3, v4, v5}, LL0/a;->e(JJ)LU0/d;

    .line 135
    .line 136
    .line 137
    move-result-object v1

    .line 138
    goto/16 :goto_0

    .line 139
    .line 140
    :cond_3
    const/4 v4, 0x1

    .line 141
    invoke-virtual {v1, v4}, Lm0/q;->o(Z)J

    .line 142
    .line 143
    .line 144
    move-result-wide v4

    .line 145
    invoke-interface {v2, v4, v5}, Lm1/A;->I(J)J

    .line 146
    .line 147
    .line 148
    move-result-wide v4

    .line 149
    const/4 v6, 0x0

    .line 150
    invoke-virtual {v1, v6}, Lm0/q;->o(Z)J

    .line 151
    .line 152
    .line 153
    move-result-wide v6

    .line 154
    invoke-interface {v2, v6, v7}, Lm1/A;->I(J)J

    .line 155
    .line 156
    .line 157
    move-result-wide v6

    .line 158
    iget-object v1, v1, Lm0/q;->b:Ll0/l1;

    .line 159
    .line 160
    invoke-virtual {v1}, Ll0/l1;->c()Lz1/Q;

    .line 161
    .line 162
    .line 163
    move-result-object v1

    .line 164
    if-nez v1, :cond_4

    .line 165
    .line 166
    sget-object v1, LU0/d;->e:LU0/d;

    .line 167
    .line 168
    goto/16 :goto_0

    .line 169
    .line 170
    :cond_4
    iget-wide v8, v3, Lk0/b;->d:J

    .line 171
    .line 172
    const/16 v3, 0x20

    .line 173
    .line 174
    shr-long v10, v8, v3

    .line 175
    .line 176
    long-to-int v10, v10

    .line 177
    invoke-virtual {v1, v10}, Lz1/Q;->c(I)LU0/d;

    .line 178
    .line 179
    .line 180
    move-result-object v10

    .line 181
    const/4 v11, 0x0

    .line 182
    invoke-static {v11}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 183
    .line 184
    .line 185
    move-result v12

    .line 186
    int-to-long v12, v12

    .line 187
    iget v10, v10, LU0/d;->b:F

    .line 188
    .line 189
    invoke-static {v10}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 190
    .line 191
    .line 192
    move-result v10

    .line 193
    int-to-long v14, v10

    .line 194
    shl-long/2addr v12, v3

    .line 195
    const-wide v16, 0xffffffffL

    .line 196
    .line 197
    .line 198
    .line 199
    .line 200
    and-long v14, v14, v16

    .line 201
    .line 202
    or-long/2addr v12, v14

    .line 203
    invoke-interface {v2, v12, v13}, Lm1/A;->I(J)J

    .line 204
    .line 205
    .line 206
    move-result-wide v12

    .line 207
    and-long v12, v12, v16

    .line 208
    .line 209
    long-to-int v10, v12

    .line 210
    invoke-static {v10}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 211
    .line 212
    .line 213
    move-result v10

    .line 214
    and-long v8, v8, v16

    .line 215
    .line 216
    long-to-int v8, v8

    .line 217
    invoke-virtual {v1, v8}, Lz1/Q;->c(I)LU0/d;

    .line 218
    .line 219
    .line 220
    move-result-object v1

    .line 221
    invoke-static {v11}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 222
    .line 223
    .line 224
    move-result v8

    .line 225
    int-to-long v8, v8

    .line 226
    iget v1, v1, LU0/d;->b:F

    .line 227
    .line 228
    invoke-static {v1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 229
    .line 230
    .line 231
    move-result v1

    .line 232
    int-to-long v11, v1

    .line 233
    shl-long/2addr v8, v3

    .line 234
    and-long v11, v11, v16

    .line 235
    .line 236
    or-long/2addr v8, v11

    .line 237
    invoke-interface {v2, v8, v9}, Lm1/A;->I(J)J

    .line 238
    .line 239
    .line 240
    move-result-wide v1

    .line 241
    and-long v1, v1, v16

    .line 242
    .line 243
    long-to-int v1, v1

    .line 244
    invoke-static {v1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 245
    .line 246
    .line 247
    move-result v1

    .line 248
    shr-long v8, v4, v3

    .line 249
    .line 250
    long-to-int v2, v8

    .line 251
    invoke-static {v2}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 252
    .line 253
    .line 254
    move-result v8

    .line 255
    shr-long v11, v6, v3

    .line 256
    .line 257
    long-to-int v3, v11

    .line 258
    invoke-static {v3}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 259
    .line 260
    .line 261
    move-result v9

    .line 262
    invoke-static {v8, v9}, Ljava/lang/Math;->min(FF)F

    .line 263
    .line 264
    .line 265
    move-result v8

    .line 266
    invoke-static {v2}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 267
    .line 268
    .line 269
    move-result v2

    .line 270
    invoke-static {v3}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 271
    .line 272
    .line 273
    move-result v3

    .line 274
    invoke-static {v2, v3}, Ljava/lang/Math;->max(FF)F

    .line 275
    .line 276
    .line 277
    move-result v2

    .line 278
    invoke-static {v10, v1}, Ljava/lang/Math;->min(FF)F

    .line 279
    .line 280
    .line 281
    move-result v1

    .line 282
    and-long v3, v4, v16

    .line 283
    .line 284
    long-to-int v3, v3

    .line 285
    invoke-static {v3}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 286
    .line 287
    .line 288
    move-result v3

    .line 289
    and-long v4, v6, v16

    .line 290
    .line 291
    long-to-int v4, v4

    .line 292
    invoke-static {v4}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 293
    .line 294
    .line 295
    move-result v4

    .line 296
    invoke-static {v3, v4}, Ljava/lang/Math;->max(FF)F

    .line 297
    .line 298
    .line 299
    move-result v3

    .line 300
    new-instance v4, LU0/d;

    .line 301
    .line 302
    invoke-direct {v4, v8, v1, v2, v3}, LU0/d;-><init>(FFFF)V

    .line 303
    .line 304
    .line 305
    move-object v1, v4

    .line 306
    :goto_0
    invoke-virtual {v1, v0}, LU0/d;->i(LU0/d;)Z

    .line 307
    .line 308
    .line 309
    move-result v2

    .line 310
    if-nez v2, :cond_5

    .line 311
    .line 312
    goto :goto_1

    .line 313
    :cond_5
    invoke-virtual {v1, v0}, LU0/d;->g(LU0/d;)LU0/d;

    .line 314
    .line 315
    .line 316
    move-result-object v0

    .line 317
    goto :goto_2

    .line 318
    :cond_6
    const-string v0, "textLayoutCoordinates should not be null."

    .line 319
    .line 320
    invoke-static {v0}, LR/d;->d(Ljava/lang/String;)Ljava/lang/Void;

    .line 321
    .line 322
    .line 323
    new-instance v0, Lai/h;

    .line 324
    .line 325
    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    .line 326
    .line 327
    .line 328
    throw v0

    .line 329
    :cond_7
    :goto_1
    const/4 v0, 0x0

    .line 330
    :goto_2
    return-object v0

    .line 331
    :pswitch_0
    check-cast v1, Llb/b;

    .line 332
    .line 333
    iget-object v0, v1, Llb/b;->h:Lai/t;

    .line 334
    .line 335
    invoke-virtual {v0}, Lai/t;->getValue()Ljava/lang/Object;

    .line 336
    .line 337
    .line 338
    move-result-object v0

    .line 339
    check-cast v0, Lcom/apple/android/music/storeapi/stores/EncryptedKeyStore;

    .line 340
    .line 341
    return-object v0

    .line 342
    :pswitch_1
    check-cast v1, Ll0/b1;

    .line 343
    .line 344
    invoke-virtual {v1}, Ll0/b1;->w2()Z

    .line 345
    .line 346
    .line 347
    move-result v0

    .line 348
    if-nez v0, :cond_8

    .line 349
    .line 350
    iget-object v0, v1, Ll0/b1;->c0:LK/l0;

    .line 351
    .line 352
    iget-boolean v2, v0, LO0/i$c;->H:Z

    .line 353
    .line 354
    if-eqz v2, :cond_8

    .line 355
    .line 356
    const/4 v2, 0x7

    .line 357
    iget-object v0, v0, LK/l0;->X:LT0/I;

    .line 358
    .line 359
    invoke-interface {v0, v2}, LT0/I;->v(I)Z

    .line 360
    .line 361
    .line 362
    :cond_8
    iget-object v0, v1, Ll0/b1;->U:Lm0/q;

    .line 363
    .line 364
    sget-object v1, Lm0/L;->Selection:Lm0/L;

    .line 365
    .line 366
    invoke-virtual {v0, v1}, Lm0/q;->w(Lm0/L;)V

    .line 367
    .line 368
    .line 369
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 370
    .line 371
    return-object v0

    .line 372
    :pswitch_2
    check-cast v1, Loi/a;

    .line 373
    .line 374
    invoke-interface {v1}, Loi/a;->invoke()Ljava/lang/Object;

    .line 375
    .line 376
    .line 377
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 378
    .line 379
    return-object v0

    .line 380
    :pswitch_3
    sget v0, Lcom/apple/android/music/social/fragments/SocialProfileFragment;->g:I

    .line 381
    .line 382
    check-cast v1, Lcom/apple/android/music/social/fragments/SocialProfileFragment;

    .line 383
    .line 384
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 385
    .line 386
    iget-object v1, v1, Lcom/apple/android/music/social/fragments/SocialProfileFragment;->c:Lz0/C0;

    .line 387
    .line 388
    invoke-virtual {v1, v0}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 389
    .line 390
    .line 391
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 392
    .line 393
    return-object v0

    .line 394
    :pswitch_4
    check-cast v1, Lcom/apple/android/music/settings2/fragment/AccountSettingsSubscriptionFragment;

    .line 395
    .line 396
    iget-object v0, v1, Lcom/apple/android/music/settings2/fragment/AccountSettingsSubscriptionFragment;->b:Lcom/apple/android/music/commerce/subscription/ManageSubscriptionsBaseVM;

    .line 397
    .line 398
    if-eqz v0, :cond_9

    .line 399
    .line 400
    invoke-virtual {v1}, Landroidx/fragment/app/o;->requireActivity()Landroidx/fragment/app/t;

    .line 401
    .line 402
    .line 403
    move-result-object v1

    .line 404
    const-string v2, "requireActivity(...)"

    .line 405
    .line 406
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 407
    .line 408
    .line 409
    invoke-virtual {v0, v1}, Lcom/apple/android/music/commerce/subscription/ManageSubscriptionsBaseVM;->onCancelSubClicked(Landroid/app/Activity;)V

    .line 410
    .line 411
    .line 412
    :cond_9
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 413
    .line 414
    return-object v0

    .line 415
    :pswitch_5
    sget v0, Lcom/apple/android/music/search/fragments/viewpager/Search2LibraryFragment;->o0:I

    .line 416
    .line 417
    new-instance v0, Lic/a;

    .line 418
    .line 419
    check-cast v1, Lcom/apple/android/music/search/fragments/viewpager/Search2LibraryFragment;

    .line 420
    .line 421
    invoke-virtual {v1}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 422
    .line 423
    .line 424
    move-result-object v2

    .line 425
    invoke-virtual {v1}, Landroidx/fragment/app/o;->getParentFragment()Landroidx/fragment/app/o;

    .line 426
    .line 427
    .line 428
    invoke-direct {v0, v2}, Lic/a;-><init>(Landroidx/fragment/app/t;)V

    .line 429
    .line 430
    .line 431
    return-object v0

    .line 432
    :pswitch_6
    sget v0, Lcom/apple/android/music/library2/LibraryRecyclerContentFragment;->d0:I

    .line 433
    .line 434
    check-cast v1, Lcom/apple/android/music/library2/LibraryRecyclerContentFragment;

    .line 435
    .line 436
    invoke-interface {v1}, Lcom/apple/android/music/library2/J;->B0()V

    .line 437
    .line 438
    .line 439
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 440
    .line 441
    return-object v0

    .line 442
    :pswitch_7
    sget v0, Lcom/apple/android/music/connect/fragments/ReportConcernFragment;->c:I

    .line 443
    .line 444
    check-cast v1, Lcom/apple/android/music/connect/fragments/ReportConcernFragment;

    .line 445
    .line 446
    invoke-virtual {v1}, Lcom/apple/android/music/common/fragment/a;->finish()V

    .line 447
    .line 448
    .line 449
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 450
    .line 451
    return-object v0

    .line 452
    :pswitch_8
    sget-object v0, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 453
    .line 454
    new-instance v0, Lja/E0;

    .line 455
    .line 456
    sget-object v2, Lja/C0;->a:[Lvi/l;

    .line 457
    .line 458
    check-cast v1, Lcom/apple/android/music/AppleMusicApplication;

    .line 459
    .line 460
    sget-object v2, Lja/C0;->d:LN2/c;

    .line 461
    .line 462
    sget-object v3, Lja/C0;->a:[Lvi/l;

    .line 463
    .line 464
    const/4 v4, 0x2

    .line 465
    aget-object v3, v3, v4

    .line 466
    .line 467
    invoke-virtual {v2, v1, v3}, LN2/c;->a(Ljava/lang/Object;Lvi/l;)Ljava/lang/Object;

    .line 468
    .line 469
    .line 470
    move-result-object v1

    .line 471
    check-cast v1, LK2/i;

    .line 472
    .line 473
    invoke-direct {v0, v1}, Lja/E0;-><init>(LK2/i;)V

    .line 474
    .line 475
    .line 476
    return-object v0

    .line 477
    :pswitch_9
    check-cast v1, Landroidx/work/Worker;

    .line 478
    .line 479
    invoke-static {v1}, Landroidx/work/Worker;->e(Landroidx/work/Worker;)LM5/k;

    .line 480
    .line 481
    .line 482
    move-result-object v0

    .line 483
    return-object v0

    .line 484
    :pswitch_a
    check-cast v1, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;

    .line 485
    .line 486
    invoke-static {v1}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->k(Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;)LQj/g;

    .line 487
    .line 488
    .line 489
    move-result-object v0

    .line 490
    return-object v0

    .line 491
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_a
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
