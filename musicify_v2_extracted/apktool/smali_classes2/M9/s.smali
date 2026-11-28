.class public final LM9/s;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LM9/s$a;
    }
.end annotation

.annotation runtime Ljava/lang/Deprecated;
.end annotation


# static fields
.field public static final synthetic a:I


# direct methods
.method public static a(Landroid/content/Context;LM9/s$a;)Z
    .locals 14

    .line 1
    const/4 v4, 0x0

    .line 2
    if-eqz p0, :cond_15

    .line 3
    .line 4
    if-nez p1, :cond_0

    .line 5
    .line 6
    goto/16 :goto_b

    .line 7
    .line 8
    :cond_0
    iget-object v0, p1, LM9/s$a;->a:Landroid/os/Bundle;

    .line 9
    .line 10
    const/4 v10, 0x1

    .line 11
    const v1, 0x7f0a02f3

    .line 12
    .line 13
    .line 14
    const-string v2, "intent_destination_id"

    .line 15
    .line 16
    if-eqz v0, :cond_6

    .line 17
    .line 18
    invoke-static {p0}, LD1/v;->j(Landroid/content/Context;)Lcom/apple/android/music/common/activity/BaseActivity;

    .line 19
    .line 20
    .line 21
    move-result-object v3

    .line 22
    instance-of v5, v3, Lcom/apple/android/music/common/MainContentActivity;

    .line 23
    .line 24
    if-eqz v5, :cond_6

    .line 25
    .line 26
    const-string v5, "intent_key_ignore_downloadd_mode"

    .line 27
    .line 28
    invoke-virtual {v0, v5, v4}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;Z)Z

    .line 29
    .line 30
    .line 31
    move-result v5

    .line 32
    if-nez v5, :cond_6

    .line 33
    .line 34
    invoke-virtual {v0, v2, v1}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 35
    .line 36
    .line 37
    move-result v5

    .line 38
    check-cast v3, Lcom/apple/android/music/common/MainContentActivity;

    .line 39
    .line 40
    const v6, 0x7f0a0071

    .line 41
    .line 42
    .line 43
    if-ne v5, v6, :cond_2

    .line 44
    .line 45
    :cond_1
    :goto_0
    move v3, v10

    .line 46
    goto :goto_2

    .line 47
    :cond_2
    iget-object v7, v3, Lcom/apple/android/music/common/activity/BaseActivity;->o0:Lcom/apple/android/music/library2/LibraryViewModel;

    .line 48
    .line 49
    invoke-virtual {v7}, Lcom/apple/android/music/library2/LibraryViewModel;->getCurrentLibraryState()Lcom/apple/android/music/library/model/LibraryState;

    .line 50
    .line 51
    .line 52
    move-result-object v7

    .line 53
    invoke-static {v7}, Lcom/apple/android/music/library/model/LibraryStateInterpretor;->generateState(Lcom/apple/android/music/library/model/LibraryState;)Lcom/apple/android/music/library/model/LibraryStateInterpretor$State;

    .line 54
    .line 55
    .line 56
    move-result-object v7

    .line 57
    invoke-virtual {v7}, Lcom/apple/android/music/library/model/LibraryStateInterpretor$State;->isDownloadMode()Z

    .line 58
    .line 59
    .line 60
    move-result v7

    .line 61
    const v8, 0x7f0a06c8

    .line 62
    .line 63
    .line 64
    if-ne v5, v8, :cond_3

    .line 65
    .line 66
    if-eqz v7, :cond_3

    .line 67
    .line 68
    goto :goto_0

    .line 69
    :cond_3
    const v9, 0x7f0a0059

    .line 70
    .line 71
    .line 72
    if-eq v5, v9, :cond_5

    .line 73
    .line 74
    const v9, 0x7f0a0085

    .line 75
    .line 76
    .line 77
    if-ne v5, v9, :cond_4

    .line 78
    .line 79
    goto :goto_1

    .line 80
    :catch_0
    :cond_4
    move v3, v4

    .line 81
    goto :goto_2

    .line 82
    :cond_5
    :goto_1
    :try_start_0
    invoke-virtual {v3}, Lcom/apple/android/music/common/MainContentActivity;->b()Landroidx/navigation/fragment/NavHostFragment;

    .line 83
    .line 84
    .line 85
    move-result-object v3

    .line 86
    invoke-virtual {v3}, Landroidx/navigation/fragment/NavHostFragment;->d1()LO4/J;

    .line 87
    .line 88
    .line 89
    move-result-object v3

    .line 90
    iget-object v3, v3, LO4/w;->b:LR4/m;

    .line 91
    .line 92
    invoke-virtual {v3}, LR4/m;->f()LO4/G;

    .line 93
    .line 94
    .line 95
    move-result-object v3

    .line 96
    iget-object v3, v3, LO4/G;->b:LR4/o;

    .line 97
    .line 98
    iget v3, v3, LR4/o;->e:I
    :try_end_0
    .catch Ljava/lang/NullPointerException; {:try_start_0 .. :try_end_0} :catch_0

    .line 99
    .line 100
    if-eq v3, v6, :cond_1

    .line 101
    .line 102
    if-ne v3, v8, :cond_4

    .line 103
    .line 104
    if-eqz v7, :cond_4

    .line 105
    .line 106
    goto :goto_0

    .line 107
    :goto_2
    const-string v5, "intent_key_show_offline_banner"

    .line 108
    .line 109
    invoke-virtual {v0, v5, v3}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 110
    .line 111
    .line 112
    :cond_6
    invoke-static {}, LM9/o;->b()LM9/o;

    .line 113
    .line 114
    .line 115
    move-result-object v0

    .line 116
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 117
    .line 118
    .line 119
    iget-object p1, p1, LM9/s$a;->a:Landroid/os/Bundle;

    .line 120
    .line 121
    if-eqz p1, :cond_7

    .line 122
    .line 123
    invoke-virtual {p1, v2, v1}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 124
    .line 125
    .line 126
    move-result v1

    .line 127
    :cond_7
    move v11, v1

    .line 128
    sparse-switch v11, :sswitch_data_0

    .line 129
    .line 130
    .line 131
    goto :goto_3

    .line 132
    :sswitch_0
    invoke-static {p1}, Lcom/apple/android/music/room/BaseRoomViewModel;->canLaunchFragment(Landroid/os/Bundle;)Z

    .line 133
    .line 134
    .line 135
    move-result v0

    .line 136
    if-nez v0, :cond_8

    .line 137
    .line 138
    :sswitch_1
    const/4 v10, 0x0

    .line 139
    goto/16 :goto_a

    .line 140
    .line 141
    :cond_8
    :goto_3
    invoke-static {p0}, LD1/v;->j(Landroid/content/Context;)Lcom/apple/android/music/common/activity/BaseActivity;

    .line 142
    .line 143
    .line 144
    move-result-object v0

    .line 145
    if-eqz v0, :cond_9

    .line 146
    .line 147
    invoke-virtual {v0}, Landroidx/fragment/app/t;->M()Landroidx/fragment/app/H;

    .line 148
    .line 149
    .line 150
    move-result-object v0

    .line 151
    invoke-virtual {v0}, Landroidx/fragment/app/G;->Q()Z

    .line 152
    .line 153
    .line 154
    move-result v0

    .line 155
    if-eqz v0, :cond_9

    .line 156
    .line 157
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 158
    .line 159
    .line 160
    move-result-object p0

    .line 161
    invoke-virtual {p0, v11}, Landroid/content/res/Resources;->getResourceName(I)Ljava/lang/String;

    .line 162
    .line 163
    .line 164
    goto/16 :goto_a

    .line 165
    .line 166
    :cond_9
    invoke-static {p0}, LM9/p;->g(Landroid/content/Context;)Landroidx/navigation/fragment/NavHostFragment;

    .line 167
    .line 168
    .line 169
    move-result-object v12

    .line 170
    if-nez v12, :cond_a

    .line 171
    .line 172
    goto/16 :goto_a

    .line 173
    .line 174
    :cond_a
    invoke-virtual {v12}, Landroidx/fragment/app/o;->getChildFragmentManager()Landroidx/fragment/app/G;

    .line 175
    .line 176
    .line 177
    move-result-object v0

    .line 178
    invoke-virtual {v0}, Landroidx/fragment/app/G;->Q()Z

    .line 179
    .line 180
    .line 181
    move-result v0

    .line 182
    if-eqz v0, :cond_b

    .line 183
    .line 184
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 185
    .line 186
    .line 187
    move-result-object p0

    .line 188
    invoke-virtual {p0, v11}, Landroid/content/res/Resources;->getResourceName(I)Ljava/lang/String;

    .line 189
    .line 190
    .line 191
    goto/16 :goto_a

    .line 192
    .line 193
    :cond_b
    const-string v0, "intentFlag"

    .line 194
    .line 195
    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 196
    .line 197
    .line 198
    move-result v1

    .line 199
    const/4 v2, 0x0

    .line 200
    if-eqz v1, :cond_c

    .line 201
    .line 202
    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 203
    .line 204
    .line 205
    move-result v0

    .line 206
    new-instance v1, LO4/b$b;

    .line 207
    .line 208
    invoke-direct {v1, v0}, LO4/b$b;-><init>(I)V

    .line 209
    .line 210
    .line 211
    move-object v13, v1

    .line 212
    goto :goto_4

    .line 213
    :cond_c
    move-object v13, v2

    .line 214
    :goto_4
    invoke-virtual {v12}, Landroidx/navigation/fragment/NavHostFragment;->d1()LO4/J;

    .line 215
    .line 216
    .line 217
    move-result-object v0

    .line 218
    iget-object v0, v0, LO4/w;->b:LR4/m;

    .line 219
    .line 220
    invoke-virtual {v0}, LR4/m;->f()LO4/G;

    .line 221
    .line 222
    .line 223
    move-result-object v0

    .line 224
    if-eqz v0, :cond_11

    .line 225
    .line 226
    invoke-virtual {v12}, Landroidx/navigation/fragment/NavHostFragment;->d1()LO4/J;

    .line 227
    .line 228
    .line 229
    move-result-object v0

    .line 230
    iget-object v0, v0, LO4/w;->b:LR4/m;

    .line 231
    .line 232
    invoke-virtual {v0}, LR4/m;->f()LO4/G;

    .line 233
    .line 234
    .line 235
    move-result-object v0

    .line 236
    iget-object v0, v0, LO4/G;->b:LR4/o;

    .line 237
    .line 238
    iget v3, v0, LR4/o;->e:I

    .line 239
    .line 240
    const-string v0, "key_enter_anim"

    .line 241
    .line 242
    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 243
    .line 244
    .line 245
    move-result v1

    .line 246
    const/4 v2, -0x1

    .line 247
    if-eqz v1, :cond_d

    .line 248
    .line 249
    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 250
    .line 251
    .line 252
    move-result v0

    .line 253
    move v6, v0

    .line 254
    goto :goto_5

    .line 255
    :cond_d
    move v6, v2

    .line 256
    :goto_5
    const-string v0, "key_exit_anim"

    .line 257
    .line 258
    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 259
    .line 260
    .line 261
    move-result v1

    .line 262
    if-eqz v1, :cond_e

    .line 263
    .line 264
    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 265
    .line 266
    .line 267
    move-result v0

    .line 268
    move v7, v0

    .line 269
    goto :goto_6

    .line 270
    :cond_e
    move v7, v2

    .line 271
    :goto_6
    const-string v0, "key_pop_enter_anim"

    .line 272
    .line 273
    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 274
    .line 275
    .line 276
    move-result v1

    .line 277
    if-eqz v1, :cond_f

    .line 278
    .line 279
    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 280
    .line 281
    .line 282
    move-result v0

    .line 283
    move v8, v0

    .line 284
    goto :goto_7

    .line 285
    :cond_f
    move v8, v2

    .line 286
    :goto_7
    const-string v0, "key_pop_exit_anim"

    .line 287
    .line 288
    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 289
    .line 290
    .line 291
    move-result v1

    .line 292
    if-eqz v1, :cond_10

    .line 293
    .line 294
    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 295
    .line 296
    .line 297
    move-result v2

    .line 298
    :cond_10
    move v9, v2

    .line 299
    new-instance v0, LO4/L;

    .line 300
    .line 301
    const/4 v2, 0x0

    .line 302
    const/4 v5, 0x0

    .line 303
    const/4 v1, 0x0

    .line 304
    invoke-direct/range {v0 .. v9}, LO4/L;-><init>(ZZIZZIIII)V

    .line 305
    .line 306
    .line 307
    move-object v2, v0

    .line 308
    goto :goto_8

    .line 309
    :cond_11
    invoke-virtual {v12}, Landroidx/fragment/app/o;->toString()Ljava/lang/String;

    .line 310
    .line 311
    .line 312
    :goto_8
    invoke-static {p1}, Lcom/apple/android/music/collection/fragment/DialogHostFragmentKt;->c(Landroid/os/Bundle;)Z

    .line 313
    .line 314
    .line 315
    move-result v0

    .line 316
    if-eqz v0, :cond_14

    .line 317
    .line 318
    const-string v0, "playActivityFeatureName"

    .line 319
    .line 320
    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 321
    .line 322
    .line 323
    invoke-virtual {v12}, Landroidx/navigation/fragment/NavHostFragment;->d1()LO4/J;

    .line 324
    .line 325
    .line 326
    move-result-object v0

    .line 327
    iget-object v0, v0, LO4/w;->b:LR4/m;

    .line 328
    .line 329
    invoke-virtual {v0}, LR4/m;->g()LO4/H;

    .line 330
    .line 331
    .line 332
    move-result-object v0

    .line 333
    invoke-virtual {v0, v11}, LO4/H;->y(I)LO4/G;

    .line 334
    .line 335
    .line 336
    move-result-object v0

    .line 337
    new-instance v1, Ljava/lang/StringBuilder;

    .line 338
    .line 339
    const-string v3, "Unable to find navigation node for nav id: "

    .line 340
    .line 341
    invoke-direct {v1, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 342
    .line 343
    .line 344
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 345
    .line 346
    .line 347
    move-result-object v3

    .line 348
    invoke-virtual {v3, v11}, Landroid/content/res/Resources;->getResourceName(I)Ljava/lang/String;

    .line 349
    .line 350
    .line 351
    move-result-object v3

    .line 352
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 353
    .line 354
    .line 355
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 356
    .line 357
    .line 358
    move-result-object v1

    .line 359
    invoke-static {v0, v1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 360
    .line 361
    .line 362
    instance-of v1, v0, Landroidx/navigation/fragment/FragmentNavigator$a;

    .line 363
    .line 364
    const-string v3, "No concrete class found: "

    .line 365
    .line 366
    if-eqz v1, :cond_12

    .line 367
    .line 368
    check-cast v0, Landroidx/navigation/fragment/FragmentNavigator$a;

    .line 369
    .line 370
    invoke-virtual {v0}, Landroidx/navigation/fragment/FragmentNavigator$a;->u()Ljava/lang/String;

    .line 371
    .line 372
    .line 373
    move-result-object p0

    .line 374
    :try_start_1
    invoke-static {p0}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    .line 375
    .line 376
    .line 377
    move-result-object v0

    .line 378
    invoke-static {p1, v0}, Lcom/apple/android/music/collection/fragment/DialogHostFragmentKt;->a(Landroid/os/Bundle;Ljava/lang/Class;)V
    :try_end_1
    .catch Ljava/lang/ClassNotFoundException; {:try_start_1 .. :try_end_1} :catch_1

    .line 379
    .line 380
    .line 381
    const v11, 0x7f0a0067

    .line 382
    .line 383
    .line 384
    goto :goto_9

    .line 385
    :catch_1
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 386
    .line 387
    invoke-virtual {v3, p0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 388
    .line 389
    .line 390
    move-result-object p0

    .line 391
    invoke-direct {p1, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 392
    .line 393
    .line 394
    throw p1

    .line 395
    :cond_12
    instance-of v1, v0, Landroidx/navigation/fragment/b$a;

    .line 396
    .line 397
    if-eqz v1, :cond_14

    .line 398
    .line 399
    const-class v1, Lcom/apple/android/music/collection/fragment/DialogHostFragment;

    .line 400
    .line 401
    invoke-virtual {v1}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 402
    .line 403
    .line 404
    move-result-object v1

    .line 405
    move-object v4, v0

    .line 406
    check-cast v4, Landroidx/navigation/fragment/b$a;

    .line 407
    .line 408
    invoke-virtual {v4}, Landroidx/navigation/fragment/b$a;->u()Ljava/lang/String;

    .line 409
    .line 410
    .line 411
    move-result-object v5

    .line 412
    invoke-virtual {v1, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 413
    .line 414
    .line 415
    move-result v1

    .line 416
    if-eqz v1, :cond_13

    .line 417
    .line 418
    iget-object v0, v0, LO4/G;->d:Ljava/lang/CharSequence;

    .line 419
    .line 420
    new-instance v1, Ljava/lang/StringBuilder;

    .line 421
    .line 422
    const-string v4, "Unable to find class name label for nav id: "

    .line 423
    .line 424
    invoke-direct {v1, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 425
    .line 426
    .line 427
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 428
    .line 429
    .line 430
    move-result-object p0

    .line 431
    invoke-virtual {p0, v11}, Landroid/content/res/Resources;->getResourceName(I)Ljava/lang/String;

    .line 432
    .line 433
    .line 434
    move-result-object p0

    .line 435
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 436
    .line 437
    .line 438
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 439
    .line 440
    .line 441
    move-result-object p0

    .line 442
    invoke-static {v0, p0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 443
    .line 444
    .line 445
    invoke-interface {v0}, Ljava/lang/CharSequence;->toString()Ljava/lang/String;

    .line 446
    .line 447
    .line 448
    move-result-object p0

    .line 449
    :try_start_2
    invoke-static {p0}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    .line 450
    .line 451
    .line 452
    move-result-object v0

    .line 453
    invoke-static {p1, v0}, Lcom/apple/android/music/collection/fragment/DialogHostFragmentKt;->a(Landroid/os/Bundle;Ljava/lang/Class;)V
    :try_end_2
    .catch Ljava/lang/ClassNotFoundException; {:try_start_2 .. :try_end_2} :catch_2

    .line 454
    .line 455
    .line 456
    goto :goto_9

    .line 457
    :catch_2
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 458
    .line 459
    invoke-static {v3, p0}, LA/b;->e(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 460
    .line 461
    .line 462
    move-result-object p0

    .line 463
    invoke-direct {p1, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 464
    .line 465
    .line 466
    throw p1

    .line 467
    :cond_13
    invoke-virtual {v4}, Landroidx/navigation/fragment/b$a;->u()Ljava/lang/String;

    .line 468
    .line 469
    .line 470
    new-instance p0, Ljava/lang/Throwable;

    .line 471
    .line 472
    invoke-direct {p0}, Ljava/lang/Throwable;-><init>()V

    .line 473
    .line 474
    .line 475
    invoke-virtual {p0}, Ljava/lang/Throwable;->fillInStackTrace()Ljava/lang/Throwable;

    .line 476
    .line 477
    .line 478
    :cond_14
    :goto_9
    invoke-virtual {v12}, Landroidx/navigation/fragment/NavHostFragment;->d1()LO4/J;

    .line 479
    .line 480
    .line 481
    move-result-object p0

    .line 482
    invoke-virtual {p0, v11, p1, v2, v13}, LO4/w;->e(ILandroid/os/Bundle;LO4/L;LO4/S$a;)V

    .line 483
    .line 484
    .line 485
    :goto_a
    return v10

    .line 486
    :cond_15
    :goto_b
    return v4

    .line 487
    :sswitch_data_0
    .sparse-switch
        0x7f0a007e -> :sswitch_0
        0x7f0a0089 -> :sswitch_0
        0x7f0a0097 -> :sswitch_0
        0x7f0a009c -> :sswitch_0
        0x7f0a02f3 -> :sswitch_1
    .end sparse-switch
.end method
