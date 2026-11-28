.class public final synthetic LCc/a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:I


# direct methods
.method public synthetic constructor <init>(I)V
    .locals 0

    .line 1
    iput p1, p0, LCc/a;->a:I

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 84

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    const-string v1, "it"

    .line 4
    .line 5
    const/4 v2, 0x2

    .line 6
    const/4 v4, 0x1

    .line 7
    const/4 v5, 0x0

    .line 8
    move-object/from16 v6, p0

    .line 9
    .line 10
    iget v6, v6, LCc/a;->a:I

    .line 11
    .line 12
    packed-switch v6, :pswitch_data_0

    .line 13
    .line 14
    .line 15
    const-string v1, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>"

    .line 16
    .line 17
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    check-cast v0, Ljava/util/List;

    .line 21
    .line 22
    new-instance v6, Lz1/y;

    .line 23
    .line 24
    invoke-interface {v0, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    sget-object v5, Lz1/H;->s:Lz1/I;

    .line 29
    .line 30
    sget-object v7, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 31
    .line 32
    invoke-static {v1, v7}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 33
    .line 34
    .line 35
    if-eqz v1, :cond_0

    .line 36
    .line 37
    iget-object v5, v5, Lz1/I;->b:Loi/l;

    .line 38
    .line 39
    invoke-interface {v5, v1}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    check-cast v1, LK1/h;

    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_0
    const/4 v1, 0x0

    .line 47
    :goto_0
    invoke-static {v1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 48
    .line 49
    .line 50
    invoke-interface {v0, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 51
    .line 52
    .line 53
    move-result-object v4

    .line 54
    sget-object v5, Lz1/H;->t:Lz1/I;

    .line 55
    .line 56
    invoke-static {v4, v7}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 57
    .line 58
    .line 59
    if-eqz v4, :cond_1

    .line 60
    .line 61
    iget-object v5, v5, Lz1/I;->b:Loi/l;

    .line 62
    .line 63
    invoke-interface {v5, v4}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 64
    .line 65
    .line 66
    move-result-object v4

    .line 67
    check-cast v4, LK1/j;

    .line 68
    .line 69
    goto :goto_1

    .line 70
    :cond_1
    const/4 v4, 0x0

    .line 71
    :goto_1
    invoke-static {v4}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 72
    .line 73
    .line 74
    invoke-interface {v0, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 75
    .line 76
    .line 77
    move-result-object v2

    .line 78
    sget-object v5, LO1/p;->b:[LO1/r;

    .line 79
    .line 80
    sget-object v5, Lz1/H;->x:Lz1/I;

    .line 81
    .line 82
    invoke-static {v2, v7}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 83
    .line 84
    .line 85
    if-eqz v2, :cond_2

    .line 86
    .line 87
    iget-object v5, v5, Lz1/I;->b:Loi/l;

    .line 88
    .line 89
    invoke-interface {v5, v2}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 90
    .line 91
    .line 92
    move-result-object v2

    .line 93
    check-cast v2, LO1/p;

    .line 94
    .line 95
    goto :goto_2

    .line 96
    :cond_2
    const/4 v2, 0x0

    .line 97
    :goto_2
    invoke-static {v2}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 98
    .line 99
    .line 100
    const/4 v5, 0x3

    .line 101
    invoke-interface {v0, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 102
    .line 103
    .line 104
    move-result-object v5

    .line 105
    sget-object v8, LK1/m;->c:LK1/m;

    .line 106
    .line 107
    sget-object v8, Lz1/H;->m:LL0/u;

    .line 108
    .line 109
    invoke-static {v5, v7}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 110
    .line 111
    .line 112
    move-result v9

    .line 113
    if-eqz v9, :cond_4

    .line 114
    .line 115
    :cond_3
    const/4 v11, 0x0

    .line 116
    goto :goto_3

    .line 117
    :cond_4
    if-eqz v5, :cond_3

    .line 118
    .line 119
    iget-object v8, v8, LL0/u;->b:Ljava/lang/Object;

    .line 120
    .line 121
    check-cast v8, Loi/l;

    .line 122
    .line 123
    invoke-interface {v8, v5}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 124
    .line 125
    .line 126
    move-result-object v5

    .line 127
    check-cast v5, LK1/m;

    .line 128
    .line 129
    move-object v11, v5

    .line 130
    :goto_3
    const/4 v5, 0x4

    .line 131
    invoke-interface {v0, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 132
    .line 133
    .line 134
    move-result-object v5

    .line 135
    sget-object v8, Lz1/B;->c:Lz1/B;

    .line 136
    .line 137
    sget-object v8, Lz1/K;->a:LL0/u;

    .line 138
    .line 139
    invoke-static {v5, v7}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 140
    .line 141
    .line 142
    move-result v9

    .line 143
    if-eqz v9, :cond_6

    .line 144
    .line 145
    :cond_5
    const/4 v12, 0x0

    .line 146
    goto :goto_4

    .line 147
    :cond_6
    if-eqz v5, :cond_5

    .line 148
    .line 149
    iget-object v8, v8, LL0/u;->b:Ljava/lang/Object;

    .line 150
    .line 151
    check-cast v8, Loi/l;

    .line 152
    .line 153
    invoke-interface {v8, v5}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 154
    .line 155
    .line 156
    move-result-object v5

    .line 157
    check-cast v5, Lz1/B;

    .line 158
    .line 159
    move-object v12, v5

    .line 160
    :goto_4
    const/4 v5, 0x5

    .line 161
    invoke-interface {v0, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 162
    .line 163
    .line 164
    move-result-object v5

    .line 165
    sget-object v8, LK1/f;->d:LK1/f;

    .line 166
    .line 167
    sget-object v8, Lz1/H;->C:LL0/u;

    .line 168
    .line 169
    invoke-static {v5, v7}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 170
    .line 171
    .line 172
    move-result v9

    .line 173
    if-eqz v9, :cond_8

    .line 174
    .line 175
    :cond_7
    const/4 v13, 0x0

    .line 176
    goto :goto_5

    .line 177
    :cond_8
    if-eqz v5, :cond_7

    .line 178
    .line 179
    iget-object v8, v8, LL0/u;->b:Ljava/lang/Object;

    .line 180
    .line 181
    check-cast v8, Loi/l;

    .line 182
    .line 183
    invoke-interface {v8, v5}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 184
    .line 185
    .line 186
    move-result-object v5

    .line 187
    check-cast v5, LK1/f;

    .line 188
    .line 189
    move-object v13, v5

    .line 190
    :goto_5
    const/4 v5, 0x6

    .line 191
    invoke-interface {v0, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 192
    .line 193
    .line 194
    move-result-object v5

    .line 195
    sget-object v8, Lz1/K;->c:LL0/u;

    .line 196
    .line 197
    invoke-static {v5, v7}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 198
    .line 199
    .line 200
    move-result v9

    .line 201
    if-eqz v9, :cond_a

    .line 202
    .line 203
    :cond_9
    const/4 v5, 0x0

    .line 204
    goto :goto_6

    .line 205
    :cond_a
    if-eqz v5, :cond_9

    .line 206
    .line 207
    iget-object v8, v8, LL0/u;->b:Ljava/lang/Object;

    .line 208
    .line 209
    check-cast v8, Loi/l;

    .line 210
    .line 211
    invoke-interface {v8, v5}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 212
    .line 213
    .line 214
    move-result-object v5

    .line 215
    check-cast v5, LK1/e;

    .line 216
    .line 217
    :goto_6
    invoke-static {v5}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 218
    .line 219
    .line 220
    const/4 v8, 0x7

    .line 221
    invoke-interface {v0, v8}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 222
    .line 223
    .line 224
    move-result-object v8

    .line 225
    sget-object v9, Lz1/H;->u:Lz1/I;

    .line 226
    .line 227
    invoke-static {v8, v7}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 228
    .line 229
    .line 230
    if-eqz v8, :cond_b

    .line 231
    .line 232
    iget-object v9, v9, Lz1/I;->b:Loi/l;

    .line 233
    .line 234
    invoke-interface {v9, v8}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 235
    .line 236
    .line 237
    move-result-object v8

    .line 238
    check-cast v8, LK1/d;

    .line 239
    .line 240
    goto :goto_7

    .line 241
    :cond_b
    const/4 v8, 0x0

    .line 242
    :goto_7
    invoke-static {v8}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 243
    .line 244
    .line 245
    const/16 v9, 0x8

    .line 246
    .line 247
    invoke-interface {v0, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 248
    .line 249
    .line 250
    move-result-object v0

    .line 251
    sget-object v9, Lz1/K;->d:LL0/u;

    .line 252
    .line 253
    invoke-static {v0, v7}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 254
    .line 255
    .line 256
    move-result v7

    .line 257
    if-eqz v7, :cond_d

    .line 258
    .line 259
    :cond_c
    const/16 v16, 0x0

    .line 260
    .line 261
    goto :goto_8

    .line 262
    :cond_d
    if-eqz v0, :cond_c

    .line 263
    .line 264
    iget-object v3, v9, LL0/u;->b:Ljava/lang/Object;

    .line 265
    .line 266
    check-cast v3, Loi/l;

    .line 267
    .line 268
    invoke-interface {v3, v0}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 269
    .line 270
    .line 271
    move-result-object v0

    .line 272
    move-object v3, v0

    .line 273
    check-cast v3, LK1/n;

    .line 274
    .line 275
    move-object/from16 v16, v3

    .line 276
    .line 277
    :goto_8
    iget v14, v5, LK1/e;->a:I

    .line 278
    .line 279
    iget v15, v8, LK1/d;->a:I

    .line 280
    .line 281
    iget v7, v1, LK1/h;->a:I

    .line 282
    .line 283
    iget v8, v4, LK1/j;->a:I

    .line 284
    .line 285
    iget-wide v9, v2, LO1/p;->a:J

    .line 286
    .line 287
    invoke-direct/range {v6 .. v16}, Lz1/y;-><init>(IIJLK1/m;Lz1/B;LK1/f;IILK1/n;)V

    .line 288
    .line 289
    .line 290
    return-object v6

    .line 291
    :pswitch_0
    check-cast v0, Lm7/d;

    .line 292
    .line 293
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 294
    .line 295
    .line 296
    iget v0, v0, Lm7/d;->a:I

    .line 297
    .line 298
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 299
    .line 300
    .line 301
    move-result-object v0

    .line 302
    return-object v0

    .line 303
    :pswitch_1
    check-cast v0, Ljava/lang/Integer;

    .line 304
    .line 305
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 306
    .line 307
    .line 308
    move-result v0

    .line 309
    invoke-static {v0}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBarKt;->d(I)I

    .line 310
    .line 311
    .line 312
    move-result v0

    .line 313
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 314
    .line 315
    .line 316
    move-result-object v0

    .line 317
    return-object v0

    .line 318
    :pswitch_2
    check-cast v0, Ljava/lang/Float;

    .line 319
    .line 320
    invoke-virtual {v0}, Ljava/lang/Float;->floatValue()F

    .line 321
    .line 322
    .line 323
    move-result v0

    .line 324
    const v1, 0x3c1118c2    # 0.008856f

    .line 325
    .line 326
    .line 327
    cmpl-float v1, v0, v1

    .line 328
    .line 329
    if-lez v1, :cond_e

    .line 330
    .line 331
    float-to-double v0, v0

    .line 332
    const/high16 v2, 0x40400000    # 3.0f

    .line 333
    .line 334
    float-to-double v2, v2

    .line 335
    invoke-static {v0, v1, v2, v3}, Ljava/lang/Math;->pow(DD)D

    .line 336
    .line 337
    .line 338
    move-result-wide v0

    .line 339
    double-to-float v0, v0

    .line 340
    goto :goto_9

    .line 341
    :cond_e
    const v1, 0x3e0d3dcb

    .line 342
    .line 343
    .line 344
    sub-float/2addr v0, v1

    .line 345
    const v1, 0x40f92f1b    # 7.787f

    .line 346
    .line 347
    .line 348
    div-float/2addr v0, v1

    .line 349
    :goto_9
    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 350
    .line 351
    .line 352
    move-result-object v0

    .line 353
    return-object v0

    .line 354
    :pswitch_3
    check-cast v0, Lcom/apple/android/music/storeapi/model/Cookie;

    .line 355
    .line 356
    invoke-static {v0}, Lcom/apple/android/music/storeapi/stores/CookieStore;->b(Lcom/apple/android/music/storeapi/model/Cookie;)Z

    .line 357
    .line 358
    .line 359
    move-result v0

    .line 360
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 361
    .line 362
    .line 363
    move-result-object v0

    .line 364
    return-object v0

    .line 365
    :pswitch_4
    check-cast v0, Ljava/util/Map$Entry;

    .line 366
    .line 367
    invoke-static {v0}, Lcom/apple/android/music/playback/player/mediasource/PurchaseAssetUtils;->a(Ljava/util/Map$Entry;)Z

    .line 368
    .line 369
    .line 370
    move-result v0

    .line 371
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 372
    .line 373
    .line 374
    move-result-object v0

    .line 375
    return-object v0

    .line 376
    :pswitch_5
    check-cast v0, LV/x;

    .line 377
    .line 378
    sget v1, Lcom/apple/android/music/library3/LibraryComposeContentFragment;->U:I

    .line 379
    .line 380
    const-string v1, "$this$item"

    .line 381
    .line 382
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 383
    .line 384
    .line 385
    const/16 v0, 0xc

    .line 386
    .line 387
    invoke-static {v0}, LGj/a;->b(I)J

    .line 388
    .line 389
    .line 390
    move-result-wide v0

    .line 391
    new-instance v2, LV/c;

    .line 392
    .line 393
    invoke-direct {v2, v0, v1}, LV/c;-><init>(J)V

    .line 394
    .line 395
    .line 396
    return-object v2

    .line 397
    :pswitch_6
    check-cast v0, Ljava/util/List;

    .line 398
    .line 399
    new-instance v1, Lb0/J1;

    .line 400
    .line 401
    invoke-interface {v0, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 402
    .line 403
    .line 404
    move-result-object v2

    .line 405
    const-string v3, "null cannot be cast to non-null type kotlin.Boolean"

    .line 406
    .line 407
    invoke-static {v2, v3}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 408
    .line 409
    .line 410
    check-cast v2, Ljava/lang/Boolean;

    .line 411
    .line 412
    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 413
    .line 414
    .line 415
    move-result v2

    .line 416
    if-eqz v2, :cond_f

    .line 417
    .line 418
    sget-object v2, LO/D0;->Vertical:LO/D0;

    .line 419
    .line 420
    goto :goto_a

    .line 421
    :cond_f
    sget-object v2, LO/D0;->Horizontal:LO/D0;

    .line 422
    .line 423
    :goto_a
    invoke-interface {v0, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 424
    .line 425
    .line 426
    move-result-object v0

    .line 427
    const-string v3, "null cannot be cast to non-null type kotlin.Float"

    .line 428
    .line 429
    invoke-static {v0, v3}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 430
    .line 431
    .line 432
    check-cast v0, Ljava/lang/Float;

    .line 433
    .line 434
    invoke-virtual {v0}, Ljava/lang/Float;->floatValue()F

    .line 435
    .line 436
    .line 437
    move-result v0

    .line 438
    invoke-direct {v1, v2, v0}, Lb0/J1;-><init>(LO/D0;F)V

    .line 439
    .line 440
    .line 441
    return-object v1

    .line 442
    :pswitch_7
    check-cast v0, Lo5/a;

    .line 443
    .line 444
    const-string v1, "_connection"

    .line 445
    .line 446
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 447
    .line 448
    .line 449
    const-string v1, "SELECT * FROM workspec WHERE state=1"

    .line 450
    .line 451
    invoke-interface {v0, v1}, Lo5/a;->J0(Ljava/lang/String;)Lo5/c;

    .line 452
    .line 453
    .line 454
    move-result-object v1

    .line 455
    :try_start_0
    const-string v0, "id"

    .line 456
    .line 457
    invoke-static {v1, v0}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 458
    .line 459
    .line 460
    move-result v0

    .line 461
    const-string v2, "state"

    .line 462
    .line 463
    invoke-static {v1, v2}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 464
    .line 465
    .line 466
    move-result v2

    .line 467
    const-string v6, "worker_class_name"

    .line 468
    .line 469
    invoke-static {v1, v6}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 470
    .line 471
    .line 472
    move-result v6

    .line 473
    const-string v7, "input_merger_class_name"

    .line 474
    .line 475
    invoke-static {v1, v7}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 476
    .line 477
    .line 478
    move-result v7

    .line 479
    const-string v8, "input"

    .line 480
    .line 481
    invoke-static {v1, v8}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 482
    .line 483
    .line 484
    move-result v8

    .line 485
    const-string v9, "output"

    .line 486
    .line 487
    invoke-static {v1, v9}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 488
    .line 489
    .line 490
    move-result v9

    .line 491
    const-string v10, "initial_delay"

    .line 492
    .line 493
    invoke-static {v1, v10}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 494
    .line 495
    .line 496
    move-result v10

    .line 497
    const-string v11, "interval_duration"

    .line 498
    .line 499
    invoke-static {v1, v11}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 500
    .line 501
    .line 502
    move-result v11

    .line 503
    const-string v12, "flex_duration"

    .line 504
    .line 505
    invoke-static {v1, v12}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 506
    .line 507
    .line 508
    move-result v12

    .line 509
    const-string v13, "run_attempt_count"

    .line 510
    .line 511
    invoke-static {v1, v13}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 512
    .line 513
    .line 514
    move-result v13

    .line 515
    const-string v14, "backoff_policy"

    .line 516
    .line 517
    invoke-static {v1, v14}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 518
    .line 519
    .line 520
    move-result v14

    .line 521
    const-string v15, "backoff_delay_duration"

    .line 522
    .line 523
    invoke-static {v1, v15}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 524
    .line 525
    .line 526
    move-result v15

    .line 527
    const-string v3, "last_enqueue_time"

    .line 528
    .line 529
    invoke-static {v1, v3}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 530
    .line 531
    .line 532
    move-result v3

    .line 533
    move/from16 v17, v4

    .line 534
    .line 535
    const-string v4, "minimum_retention_duration"

    .line 536
    .line 537
    invoke-static {v1, v4}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 538
    .line 539
    .line 540
    move-result v4

    .line 541
    const-string v5, "schedule_requested_at"

    .line 542
    .line 543
    invoke-static {v1, v5}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 544
    .line 545
    .line 546
    move-result v5

    .line 547
    move/from16 p0, v5

    .line 548
    .line 549
    const-string v5, "run_in_foreground"

    .line 550
    .line 551
    invoke-static {v1, v5}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 552
    .line 553
    .line 554
    move-result v5

    .line 555
    move/from16 p1, v5

    .line 556
    .line 557
    const-string v5, "out_of_quota_policy"

    .line 558
    .line 559
    invoke-static {v1, v5}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 560
    .line 561
    .line 562
    move-result v5

    .line 563
    move/from16 v18, v5

    .line 564
    .line 565
    const-string v5, "period_count"

    .line 566
    .line 567
    invoke-static {v1, v5}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 568
    .line 569
    .line 570
    move-result v5

    .line 571
    move/from16 v19, v5

    .line 572
    .line 573
    const-string v5, "generation"

    .line 574
    .line 575
    invoke-static {v1, v5}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 576
    .line 577
    .line 578
    move-result v5

    .line 579
    move/from16 v20, v5

    .line 580
    .line 581
    const-string v5, "next_schedule_time_override"

    .line 582
    .line 583
    invoke-static {v1, v5}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 584
    .line 585
    .line 586
    move-result v5

    .line 587
    move/from16 v21, v5

    .line 588
    .line 589
    const-string v5, "next_schedule_time_override_generation"

    .line 590
    .line 591
    invoke-static {v1, v5}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 592
    .line 593
    .line 594
    move-result v5

    .line 595
    move/from16 v22, v5

    .line 596
    .line 597
    const-string v5, "stop_reason"

    .line 598
    .line 599
    invoke-static {v1, v5}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 600
    .line 601
    .line 602
    move-result v5

    .line 603
    move/from16 v23, v5

    .line 604
    .line 605
    const-string v5, "trace_tag"

    .line 606
    .line 607
    invoke-static {v1, v5}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 608
    .line 609
    .line 610
    move-result v5

    .line 611
    move/from16 v24, v5

    .line 612
    .line 613
    const-string v5, "backoff_on_system_interruptions"

    .line 614
    .line 615
    invoke-static {v1, v5}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 616
    .line 617
    .line 618
    move-result v5

    .line 619
    move/from16 v25, v5

    .line 620
    .line 621
    const-string v5, "required_network_type"

    .line 622
    .line 623
    invoke-static {v1, v5}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 624
    .line 625
    .line 626
    move-result v5

    .line 627
    move/from16 v26, v5

    .line 628
    .line 629
    const-string v5, "required_network_request"

    .line 630
    .line 631
    invoke-static {v1, v5}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 632
    .line 633
    .line 634
    move-result v5

    .line 635
    move/from16 v27, v5

    .line 636
    .line 637
    const-string v5, "requires_charging"

    .line 638
    .line 639
    invoke-static {v1, v5}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 640
    .line 641
    .line 642
    move-result v5

    .line 643
    move/from16 v28, v5

    .line 644
    .line 645
    const-string v5, "requires_device_idle"

    .line 646
    .line 647
    invoke-static {v1, v5}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 648
    .line 649
    .line 650
    move-result v5

    .line 651
    move/from16 v29, v5

    .line 652
    .line 653
    const-string v5, "requires_battery_not_low"

    .line 654
    .line 655
    invoke-static {v1, v5}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 656
    .line 657
    .line 658
    move-result v5

    .line 659
    move/from16 v30, v5

    .line 660
    .line 661
    const-string v5, "requires_storage_not_low"

    .line 662
    .line 663
    invoke-static {v1, v5}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 664
    .line 665
    .line 666
    move-result v5

    .line 667
    move/from16 v31, v5

    .line 668
    .line 669
    const-string v5, "trigger_content_update_delay"

    .line 670
    .line 671
    invoke-static {v1, v5}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 672
    .line 673
    .line 674
    move-result v5

    .line 675
    move/from16 v32, v5

    .line 676
    .line 677
    const-string v5, "trigger_max_content_delay"

    .line 678
    .line 679
    invoke-static {v1, v5}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 680
    .line 681
    .line 682
    move-result v5

    .line 683
    move/from16 v33, v5

    .line 684
    .line 685
    const-string v5, "content_uri_triggers"

    .line 686
    .line 687
    invoke-static {v1, v5}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 688
    .line 689
    .line 690
    move-result v5

    .line 691
    move/from16 v34, v5

    .line 692
    .line 693
    new-instance v5, Ljava/util/ArrayList;

    .line 694
    .line 695
    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    .line 696
    .line 697
    .line 698
    :goto_b
    invoke-interface {v1}, Lo5/c;->H0()Z

    .line 699
    .line 700
    .line 701
    move-result v35

    .line 702
    if-eqz v35, :cond_19

    .line 703
    .line 704
    invoke-interface {v1, v0}, Lo5/c;->y0(I)Ljava/lang/String;

    .line 705
    .line 706
    .line 707
    move-result-object v37

    .line 708
    move/from16 v35, v4

    .line 709
    .line 710
    move-object/from16 v70, v5

    .line 711
    .line 712
    invoke-interface {v1, v2}, Lo5/c;->n0(I)J

    .line 713
    .line 714
    .line 715
    move-result-wide v4

    .line 716
    long-to-int v4, v4

    .line 717
    invoke-static {v4}, LU5/X;->f(I)LM5/C$b;

    .line 718
    .line 719
    .line 720
    move-result-object v38

    .line 721
    invoke-interface {v1, v6}, Lo5/c;->y0(I)Ljava/lang/String;

    .line 722
    .line 723
    .line 724
    move-result-object v39

    .line 725
    invoke-interface {v1, v7}, Lo5/c;->y0(I)Ljava/lang/String;

    .line 726
    .line 727
    .line 728
    move-result-object v40

    .line 729
    invoke-interface {v1, v8}, Lo5/c;->i0(I)[B

    .line 730
    .line 731
    .line 732
    move-result-object v4

    .line 733
    sget-object v5, Landroidx/work/b;->b:Landroidx/work/b;

    .line 734
    .line 735
    invoke-static {v4}, Landroidx/work/b$b;->a([B)Landroidx/work/b;

    .line 736
    .line 737
    .line 738
    move-result-object v41

    .line 739
    invoke-interface {v1, v9}, Lo5/c;->i0(I)[B

    .line 740
    .line 741
    .line 742
    move-result-object v4

    .line 743
    invoke-static {v4}, Landroidx/work/b$b;->a([B)Landroidx/work/b;

    .line 744
    .line 745
    .line 746
    move-result-object v42

    .line 747
    invoke-interface {v1, v10}, Lo5/c;->n0(I)J

    .line 748
    .line 749
    .line 750
    move-result-wide v43

    .line 751
    invoke-interface {v1, v11}, Lo5/c;->n0(I)J

    .line 752
    .line 753
    .line 754
    move-result-wide v45

    .line 755
    invoke-interface {v1, v12}, Lo5/c;->n0(I)J

    .line 756
    .line 757
    .line 758
    move-result-wide v47

    .line 759
    invoke-interface {v1, v13}, Lo5/c;->n0(I)J

    .line 760
    .line 761
    .line 762
    move-result-wide v4

    .line 763
    long-to-int v4, v4

    .line 764
    move/from16 v50, v4

    .line 765
    .line 766
    invoke-interface {v1, v14}, Lo5/c;->n0(I)J

    .line 767
    .line 768
    .line 769
    move-result-wide v4

    .line 770
    long-to-int v4, v4

    .line 771
    invoke-static {v4}, LU5/X;->c(I)LM5/a;

    .line 772
    .line 773
    .line 774
    move-result-object v51

    .line 775
    invoke-interface {v1, v15}, Lo5/c;->n0(I)J

    .line 776
    .line 777
    .line 778
    move-result-wide v52

    .line 779
    invoke-interface {v1, v3}, Lo5/c;->n0(I)J

    .line 780
    .line 781
    .line 782
    move-result-wide v54

    .line 783
    move/from16 v4, v35

    .line 784
    .line 785
    invoke-interface {v1, v4}, Lo5/c;->n0(I)J

    .line 786
    .line 787
    .line 788
    move-result-wide v56

    .line 789
    move/from16 v5, p0

    .line 790
    .line 791
    invoke-interface {v1, v5}, Lo5/c;->n0(I)J

    .line 792
    .line 793
    .line 794
    move-result-wide v58

    .line 795
    move/from16 p0, v0

    .line 796
    .line 797
    move/from16 v35, v3

    .line 798
    .line 799
    move/from16 v0, p1

    .line 800
    .line 801
    move/from16 p1, v2

    .line 802
    .line 803
    invoke-interface {v1, v0}, Lo5/c;->n0(I)J

    .line 804
    .line 805
    .line 806
    move-result-wide v2

    .line 807
    long-to-int v2, v2

    .line 808
    if-eqz v2, :cond_10

    .line 809
    .line 810
    move/from16 v60, v17

    .line 811
    .line 812
    :goto_c
    move/from16 v2, v18

    .line 813
    .line 814
    move/from16 v18, v4

    .line 815
    .line 816
    goto :goto_d

    .line 817
    :cond_10
    const/16 v60, 0x0

    .line 818
    .line 819
    goto :goto_c

    .line 820
    :goto_d
    invoke-interface {v1, v2}, Lo5/c;->n0(I)J

    .line 821
    .line 822
    .line 823
    move-result-wide v3

    .line 824
    long-to-int v3, v3

    .line 825
    invoke-static {v3}, LU5/X;->e(I)LM5/A;

    .line 826
    .line 827
    .line 828
    move-result-object v61

    .line 829
    move/from16 v3, v19

    .line 830
    .line 831
    move/from16 v19, v5

    .line 832
    .line 833
    invoke-interface {v1, v3}, Lo5/c;->n0(I)J

    .line 834
    .line 835
    .line 836
    move-result-wide v4

    .line 837
    long-to-int v4, v4

    .line 838
    move/from16 v71, v3

    .line 839
    .line 840
    move/from16 v5, v20

    .line 841
    .line 842
    move/from16 v20, v2

    .line 843
    .line 844
    invoke-interface {v1, v5}, Lo5/c;->n0(I)J

    .line 845
    .line 846
    .line 847
    move-result-wide v2

    .line 848
    long-to-int v2, v2

    .line 849
    move/from16 v3, v21

    .line 850
    .line 851
    invoke-interface {v1, v3}, Lo5/c;->n0(I)J

    .line 852
    .line 853
    .line 854
    move-result-wide v64

    .line 855
    move/from16 v21, v0

    .line 856
    .line 857
    move/from16 v63, v2

    .line 858
    .line 859
    move/from16 v0, v22

    .line 860
    .line 861
    move/from16 v22, v3

    .line 862
    .line 863
    invoke-interface {v1, v0}, Lo5/c;->n0(I)J

    .line 864
    .line 865
    .line 866
    move-result-wide v2

    .line 867
    long-to-int v2, v2

    .line 868
    move/from16 v62, v4

    .line 869
    .line 870
    move/from16 v3, v23

    .line 871
    .line 872
    move/from16 v23, v5

    .line 873
    .line 874
    invoke-interface {v1, v3}, Lo5/c;->n0(I)J

    .line 875
    .line 876
    .line 877
    move-result-wide v4

    .line 878
    long-to-int v4, v4

    .line 879
    move/from16 v5, v24

    .line 880
    .line 881
    invoke-interface {v1, v5}, Lo5/c;->N(I)Z

    .line 882
    .line 883
    .line 884
    move-result v24

    .line 885
    if-eqz v24, :cond_11

    .line 886
    .line 887
    const/16 v68, 0x0

    .line 888
    .line 889
    :goto_e
    move/from16 v24, v0

    .line 890
    .line 891
    move/from16 v0, v25

    .line 892
    .line 893
    goto :goto_f

    .line 894
    :cond_11
    invoke-interface {v1, v5}, Lo5/c;->y0(I)Ljava/lang/String;

    .line 895
    .line 896
    .line 897
    move-result-object v24

    .line 898
    move-object/from16 v68, v24

    .line 899
    .line 900
    goto :goto_e

    .line 901
    :goto_f
    invoke-interface {v1, v0}, Lo5/c;->N(I)Z

    .line 902
    .line 903
    .line 904
    move-result v25

    .line 905
    if-eqz v25, :cond_12

    .line 906
    .line 907
    move/from16 v66, v2

    .line 908
    .line 909
    move/from16 v25, v3

    .line 910
    .line 911
    const/4 v2, 0x0

    .line 912
    goto :goto_10

    .line 913
    :cond_12
    move/from16 v66, v2

    .line 914
    .line 915
    move/from16 v25, v3

    .line 916
    .line 917
    invoke-interface {v1, v0}, Lo5/c;->n0(I)J

    .line 918
    .line 919
    .line 920
    move-result-wide v2

    .line 921
    long-to-int v2, v2

    .line 922
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 923
    .line 924
    .line 925
    move-result-object v2

    .line 926
    :goto_10
    if-eqz v2, :cond_14

    .line 927
    .line 928
    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    .line 929
    .line 930
    .line 931
    move-result v2

    .line 932
    if-eqz v2, :cond_13

    .line 933
    .line 934
    move/from16 v2, v17

    .line 935
    .line 936
    goto :goto_11

    .line 937
    :cond_13
    const/4 v2, 0x0

    .line 938
    :goto_11
    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 939
    .line 940
    .line 941
    move-result-object v2

    .line 942
    move-object/from16 v69, v2

    .line 943
    .line 944
    :goto_12
    move/from16 v67, v4

    .line 945
    .line 946
    move/from16 v2, v26

    .line 947
    .line 948
    goto :goto_13

    .line 949
    :catchall_0
    move-exception v0

    .line 950
    move-object/from16 v32, v1

    .line 951
    .line 952
    goto/16 :goto_1c

    .line 953
    .line 954
    :cond_14
    const/16 v69, 0x0

    .line 955
    .line 956
    goto :goto_12

    .line 957
    :goto_13
    invoke-interface {v1, v2}, Lo5/c;->n0(I)J

    .line 958
    .line 959
    .line 960
    move-result-wide v3

    .line 961
    long-to-int v3, v3

    .line 962
    invoke-static {v3}, LU5/X;->d(I)LM5/s;

    .line 963
    .line 964
    .line 965
    move-result-object v74

    .line 966
    move/from16 v3, v27

    .line 967
    .line 968
    invoke-interface {v1, v3}, Lo5/c;->i0(I)[B

    .line 969
    .line 970
    .line 971
    move-result-object v4

    .line 972
    invoke-static {v4}, LU5/X;->j([B)Landroidx/work/impl/utils/h;

    .line 973
    .line 974
    .line 975
    move-result-object v73

    .line 976
    move/from16 v26, v2

    .line 977
    .line 978
    move/from16 v27, v3

    .line 979
    .line 980
    move/from16 v4, v28

    .line 981
    .line 982
    invoke-interface {v1, v4}, Lo5/c;->n0(I)J

    .line 983
    .line 984
    .line 985
    move-result-wide v2

    .line 986
    long-to-int v2, v2

    .line 987
    if-eqz v2, :cond_15

    .line 988
    .line 989
    move/from16 v75, v17

    .line 990
    .line 991
    :goto_14
    move/from16 v28, v4

    .line 992
    .line 993
    move/from16 v2, v29

    .line 994
    .line 995
    goto :goto_15

    .line 996
    :cond_15
    const/16 v75, 0x0

    .line 997
    .line 998
    goto :goto_14

    .line 999
    :goto_15
    invoke-interface {v1, v2}, Lo5/c;->n0(I)J

    .line 1000
    .line 1001
    .line 1002
    move-result-wide v3

    .line 1003
    long-to-int v3, v3

    .line 1004
    if-eqz v3, :cond_16

    .line 1005
    .line 1006
    move/from16 v76, v17

    .line 1007
    .line 1008
    :goto_16
    move/from16 v29, v5

    .line 1009
    .line 1010
    move/from16 v3, v30

    .line 1011
    .line 1012
    goto :goto_17

    .line 1013
    :cond_16
    const/16 v76, 0x0

    .line 1014
    .line 1015
    goto :goto_16

    .line 1016
    :goto_17
    invoke-interface {v1, v3}, Lo5/c;->n0(I)J

    .line 1017
    .line 1018
    .line 1019
    move-result-wide v4

    .line 1020
    long-to-int v4, v4

    .line 1021
    if-eqz v4, :cond_17

    .line 1022
    .line 1023
    move/from16 v77, v17

    .line 1024
    .line 1025
    :goto_18
    move v5, v2

    .line 1026
    move/from16 v30, v3

    .line 1027
    .line 1028
    move/from16 v4, v31

    .line 1029
    .line 1030
    goto :goto_19

    .line 1031
    :cond_17
    const/16 v77, 0x0

    .line 1032
    .line 1033
    goto :goto_18

    .line 1034
    :goto_19
    invoke-interface {v1, v4}, Lo5/c;->n0(I)J

    .line 1035
    .line 1036
    .line 1037
    move-result-wide v2

    .line 1038
    long-to-int v2, v2

    .line 1039
    if-eqz v2, :cond_18

    .line 1040
    .line 1041
    move/from16 v78, v17

    .line 1042
    .line 1043
    :goto_1a
    move/from16 v2, v32

    .line 1044
    .line 1045
    goto :goto_1b

    .line 1046
    :cond_18
    const/16 v78, 0x0

    .line 1047
    .line 1048
    goto :goto_1a

    .line 1049
    :goto_1b
    invoke-interface {v1, v2}, Lo5/c;->n0(I)J

    .line 1050
    .line 1051
    .line 1052
    move-result-wide v79

    .line 1053
    move/from16 v3, v33

    .line 1054
    .line 1055
    invoke-interface {v1, v3}, Lo5/c;->n0(I)J

    .line 1056
    .line 1057
    .line 1058
    move-result-wide v81

    .line 1059
    move/from16 v31, v0

    .line 1060
    .line 1061
    move/from16 v0, v34

    .line 1062
    .line 1063
    invoke-interface {v1, v0}, Lo5/c;->i0(I)[B

    .line 1064
    .line 1065
    .line 1066
    move-result-object v32

    .line 1067
    invoke-static/range {v32 .. v32}, LU5/X;->a([B)Ljava/util/LinkedHashSet;

    .line 1068
    .line 1069
    .line 1070
    move-result-object v83

    .line 1071
    new-instance v49, LM5/e;

    .line 1072
    .line 1073
    move-object/from16 v72, v49

    .line 1074
    .line 1075
    invoke-direct/range {v72 .. v83}, LM5/e;-><init>(Landroidx/work/impl/utils/h;LM5/s;ZZZZJJLjava/util/Set;)V

    .line 1076
    .line 1077
    .line 1078
    move-object/from16 v49, v72

    .line 1079
    .line 1080
    new-instance v36, LU5/z;

    .line 1081
    .line 1082
    invoke-direct/range {v36 .. v69}, LU5/z;-><init>(Ljava/lang/String;LM5/C$b;Ljava/lang/String;Ljava/lang/String;Landroidx/work/b;Landroidx/work/b;JJJLM5/e;ILM5/a;JJJJZLM5/A;IIJIILjava/lang/String;Ljava/lang/Boolean;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 1083
    .line 1084
    .line 1085
    move/from16 v34, v0

    .line 1086
    .line 1087
    move-object/from16 v0, v36

    .line 1088
    .line 1089
    move-object/from16 v32, v1

    .line 1090
    .line 1091
    move-object/from16 v1, v70

    .line 1092
    .line 1093
    :try_start_1
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 1094
    .line 1095
    .line 1096
    move v0, v2

    .line 1097
    move/from16 v2, p1

    .line 1098
    .line 1099
    move/from16 p1, v21

    .line 1100
    .line 1101
    move/from16 v21, v22

    .line 1102
    .line 1103
    move/from16 v22, v24

    .line 1104
    .line 1105
    move/from16 v24, v29

    .line 1106
    .line 1107
    move/from16 v29, v5

    .line 1108
    .line 1109
    move-object v5, v1

    .line 1110
    move-object/from16 v1, v32

    .line 1111
    .line 1112
    move/from16 v32, v0

    .line 1113
    .line 1114
    move/from16 v0, v31

    .line 1115
    .line 1116
    move/from16 v31, v4

    .line 1117
    .line 1118
    move/from16 v4, v18

    .line 1119
    .line 1120
    move/from16 v18, v20

    .line 1121
    .line 1122
    move/from16 v20, v23

    .line 1123
    .line 1124
    move/from16 v23, v25

    .line 1125
    .line 1126
    move/from16 v25, v0

    .line 1127
    .line 1128
    move/from16 v0, p0

    .line 1129
    .line 1130
    move/from16 v33, v3

    .line 1131
    .line 1132
    move/from16 p0, v19

    .line 1133
    .line 1134
    move/from16 v3, v35

    .line 1135
    .line 1136
    move/from16 v19, v71

    .line 1137
    .line 1138
    goto/16 :goto_b

    .line 1139
    .line 1140
    :catchall_1
    move-exception v0

    .line 1141
    goto :goto_1c

    .line 1142
    :cond_19
    move-object/from16 v32, v1

    .line 1143
    .line 1144
    move-object v1, v5

    .line 1145
    invoke-interface/range {v32 .. v32}, Ljava/lang/AutoCloseable;->close()V

    .line 1146
    .line 1147
    .line 1148
    return-object v1

    .line 1149
    :goto_1c
    invoke-interface/range {v32 .. v32}, Ljava/lang/AutoCloseable;->close()V

    .line 1150
    .line 1151
    .line 1152
    throw v0

    .line 1153
    :pswitch_8
    check-cast v0, Ljava/lang/Boolean;

    .line 1154
    .line 1155
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 1156
    .line 1157
    .line 1158
    move-result v0

    .line 1159
    invoke-static {v0}, Lcom/apple/android/music/settings2/model/InternalDebugSettingsViewModel;->y(Z)Lkotlin/Unit;

    .line 1160
    .line 1161
    .line 1162
    move-result-object v0

    .line 1163
    return-object v0

    .line 1164
    :pswitch_9
    check-cast v0, Landroid/content/Context;

    .line 1165
    .line 1166
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1167
    .line 1168
    .line 1169
    instance-of v1, v0, Landroid/content/ContextWrapper;

    .line 1170
    .line 1171
    if-eqz v1, :cond_1a

    .line 1172
    .line 1173
    check-cast v0, Landroid/content/ContextWrapper;

    .line 1174
    .line 1175
    invoke-virtual {v0}, Landroid/content/ContextWrapper;->getBaseContext()Landroid/content/Context;

    .line 1176
    .line 1177
    .line 1178
    move-result-object v3

    .line 1179
    goto :goto_1d

    .line 1180
    :cond_1a
    const/4 v3, 0x0

    .line 1181
    :goto_1d
    return-object v3

    .line 1182
    :pswitch_a
    move/from16 v17, v4

    .line 1183
    .line 1184
    check-cast v0, Li1/I;

    .line 1185
    .line 1186
    if-nez v0, :cond_1c

    .line 1187
    .line 1188
    :cond_1b
    const/4 v5, 0x0

    .line 1189
    goto :goto_1e

    .line 1190
    :cond_1c
    iget v0, v0, Li1/I;->a:I

    .line 1191
    .line 1192
    if-ne v0, v2, :cond_1b

    .line 1193
    .line 1194
    move/from16 v5, v17

    .line 1195
    .line 1196
    :goto_1e
    xor-int/lit8 v0, v5, 0x1

    .line 1197
    .line 1198
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 1199
    .line 1200
    .line 1201
    move-result-object v0

    .line 1202
    return-object v0

    .line 1203
    :pswitch_b
    check-cast v0, Ljava/lang/Long;

    .line 1204
    .line 1205
    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    .line 1206
    .line 1207
    .line 1208
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 1209
    .line 1210
    return-object v0

    .line 1211
    :pswitch_c
    check-cast v0, Lcom/apple/mediaservices/amskit/bindings/DialogResult;

    .line 1212
    .line 1213
    invoke-static {v0}, Lcom/apple/mediaservices/amskit/dialoghandling/DialogResult$Companion;->a(Lcom/apple/mediaservices/amskit/bindings/DialogResult;)Lcom/apple/mediaservices/amskit/dialoghandling/DialogResult;

    .line 1214
    .line 1215
    .line 1216
    move-result-object v0

    .line 1217
    return-object v0

    .line 1218
    nop

    .line 1219
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_c
        :pswitch_b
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
