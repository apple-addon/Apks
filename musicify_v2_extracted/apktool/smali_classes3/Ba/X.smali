.class public final synthetic LBa/X;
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
    iput p2, p0, LBa/X;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LBa/X;->b:Ljava/lang/Object;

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
    .locals 21

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    const/4 v1, 0x3

    .line 4
    const/4 v2, 0x1

    .line 5
    const/4 v3, 0x0

    .line 6
    const/4 v4, 0x0

    .line 7
    iget-object v5, v0, LBa/X;->b:Ljava/lang/Object;

    .line 8
    .line 9
    iget v0, v0, LBa/X;->a:I

    .line 10
    .line 11
    packed-switch v0, :pswitch_data_0

    .line 12
    .line 13
    .line 14
    move-object/from16 v0, p1

    .line 15
    .line 16
    check-cast v0, Lw1/L;

    .line 17
    .line 18
    check-cast v5, Lkotlin/Pair;

    .line 19
    .line 20
    invoke-virtual {v5}, Lkotlin/Pair;->getFirst()Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    check-cast v1, Ljava/lang/String;

    .line 25
    .line 26
    invoke-static {v1, v0}, Lw1/H;->h(Ljava/lang/String;Lw1/L;)V

    .line 27
    .line 28
    .line 29
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 30
    .line 31
    return-object v0

    .line 32
    :pswitch_0
    move-object/from16 v0, p1

    .line 33
    .line 34
    check-cast v0, LV0/M;

    .line 35
    .line 36
    const-string v2, "$this$graphicsLayer"

    .line 37
    .line 38
    invoke-static {v0, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    check-cast v5, Loi/a;

    .line 42
    .line 43
    invoke-interface {v5}, Loi/a;->invoke()Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    move-result-object v2

    .line 47
    check-cast v2, Lt7/b;

    .line 48
    .line 49
    iget v3, v2, Lt7/b;->c:F

    .line 50
    .line 51
    invoke-interface {v0, v3}, LV0/M;->r(F)V

    .line 52
    .line 53
    .line 54
    iget v2, v2, Lt7/b;->d:F

    .line 55
    .line 56
    const/4 v3, 0x0

    .line 57
    cmpl-float v3, v2, v3

    .line 58
    .line 59
    if-lez v3, :cond_0

    .line 60
    .line 61
    const/16 v3, 0x32

    .line 62
    .line 63
    int-to-float v3, v3

    .line 64
    mul-float/2addr v3, v2

    .line 65
    invoke-interface {v0, v3}, LO1/c;->A1(F)F

    .line 66
    .line 67
    .line 68
    move-result v2

    .line 69
    new-instance v4, LV0/u;

    .line 70
    .line 71
    invoke-direct {v4, v2, v2, v1}, LV0/u;-><init>(FFI)V

    .line 72
    .line 73
    .line 74
    :cond_0
    invoke-interface {v0, v4}, LV0/M;->L(LV0/b0;)V

    .line 75
    .line 76
    .line 77
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 78
    .line 79
    return-object v0

    .line 80
    :pswitch_1
    move-object/from16 v0, p1

    .line 81
    .line 82
    check-cast v0, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 83
    .line 84
    sget v1, Lcom/apple/android/music/profiles2/ArtistFragment;->f:I

    .line 85
    .line 86
    const-string v1, "it"

    .line 87
    .line 88
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 89
    .line 90
    .line 91
    check-cast v5, Lcom/apple/android/music/profiles2/ArtistFragment;

    .line 92
    .line 93
    invoke-virtual {v5}, Lcom/apple/android/music/common/fragment/a;->isFragmentFinishing()Z

    .line 94
    .line 95
    .line 96
    move-result v1

    .line 97
    if-eqz v1, :cond_1

    .line 98
    .line 99
    goto/16 :goto_f

    .line 100
    .line 101
    :cond_1
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 102
    .line 103
    .line 104
    move-result-object v1

    .line 105
    invoke-static {v0}, Lla/f0;->c(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 106
    .line 107
    .line 108
    move-result-object v2

    .line 109
    sget-object v6, Lla/e0;->a:Lla/e0;

    .line 110
    .line 111
    invoke-static {v0, v6}, Lla/f0;->s(Lcom/apple/android/music/mediaapi/models/MediaEntity;Loi/l;)[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 112
    .line 113
    .line 114
    move-result-object v6

    .line 115
    if-eqz v6, :cond_2

    .line 116
    .line 117
    invoke-static {v6}, Lbi/n;->S([Ljava/lang/Object;)Ljava/lang/Object;

    .line 118
    .line 119
    .line 120
    move-result-object v6

    .line 121
    check-cast v6, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 122
    .line 123
    goto :goto_0

    .line 124
    :cond_2
    move-object v6, v4

    .line 125
    :goto_0
    new-instance v7, Lla/U0;

    .line 126
    .line 127
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 128
    .line 129
    .line 130
    move-result-object v8

    .line 131
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 132
    .line 133
    .line 134
    move-result-object v9

    .line 135
    iget-object v10, v5, Lcom/apple/android/music/profiles2/ArtistFragment;->d:Lai/t;

    .line 136
    .line 137
    invoke-virtual {v10}, Lai/t;->getValue()Ljava/lang/Object;

    .line 138
    .line 139
    .line 140
    move-result-object v11

    .line 141
    check-cast v11, Lcom/apple/android/music/collection/mediaapi/controller/b;

    .line 142
    .line 143
    invoke-virtual {v11}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 144
    .line 145
    .line 146
    sget-object v11, Lcom/apple/android/music/mediaapi/models/internals/Artwork$EditorialFlavor;->VIP_SQUARE:Lcom/apple/android/music/mediaapi/models/internals/Artwork$EditorialFlavor;

    .line 147
    .line 148
    const/4 v12, 0x2

    .line 149
    invoke-static {v0, v11, v3, v12, v4}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getEditorialArtwork$default(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/internals/Artwork$EditorialFlavor;ZILjava/lang/Object;)Lcom/apple/android/music/mediaapi/models/internals/Artwork;

    .line 150
    .line 151
    .line 152
    move-result-object v13

    .line 153
    if-nez v13, :cond_4

    .line 154
    .line 155
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 156
    .line 157
    .line 158
    move-result-object v13

    .line 159
    if-eqz v13, :cond_3

    .line 160
    .line 161
    invoke-virtual {v13}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getHero()Lcom/apple/android/music/mediaapi/models/internals/Artwork;

    .line 162
    .line 163
    .line 164
    move-result-object v13

    .line 165
    goto :goto_1

    .line 166
    :cond_3
    move-object v13, v4

    .line 167
    :cond_4
    :goto_1
    if-eqz v13, :cond_5

    .line 168
    .line 169
    invoke-virtual {v13}, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->getUrl()Ljava/lang/String;

    .line 170
    .line 171
    .line 172
    move-result-object v13

    .line 173
    goto :goto_2

    .line 174
    :cond_5
    move-object v13, v4

    .line 175
    :goto_2
    if-eqz v1, :cond_6

    .line 176
    .line 177
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getBornOrFormed()Ljava/lang/String;

    .line 178
    .line 179
    .line 180
    move-result-object v14

    .line 181
    goto :goto_3

    .line 182
    :cond_6
    move-object v14, v4

    .line 183
    :goto_3
    if-eqz v1, :cond_7

    .line 184
    .line 185
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->isGroup()Ljava/lang/Boolean;

    .line 186
    .line 187
    .line 188
    move-result-object v15

    .line 189
    goto :goto_4

    .line 190
    :cond_7
    move-object v15, v4

    .line 191
    :goto_4
    if-eqz v1, :cond_8

    .line 192
    .line 193
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getOrigin()Ljava/lang/String;

    .line 194
    .line 195
    .line 196
    move-result-object v16

    .line 197
    goto :goto_5

    .line 198
    :cond_8
    move-object/from16 v16, v4

    .line 199
    .line 200
    :goto_5
    if-eqz v1, :cond_9

    .line 201
    .line 202
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getGenreNames()[Ljava/lang/String;

    .line 203
    .line 204
    .line 205
    move-result-object v17

    .line 206
    if-eqz v17, :cond_9

    .line 207
    .line 208
    invoke-static/range {v17 .. v17}, Lbi/n;->m0([Ljava/lang/Object;)Ljava/util/List;

    .line 209
    .line 210
    .line 211
    move-result-object v17

    .line 212
    goto :goto_6

    .line 213
    :cond_9
    move-object/from16 v17, v4

    .line 214
    .line 215
    :goto_6
    if-eqz v2, :cond_a

    .line 216
    .line 217
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 218
    .line 219
    .line 220
    move-result-object v18

    .line 221
    if-eqz v18, :cond_a

    .line 222
    .line 223
    invoke-virtual/range {v18 .. v18}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getTitle()Lcom/apple/android/music/mediaapi/models/internals/Title;

    .line 224
    .line 225
    .line 226
    move-result-object v18

    .line 227
    if-eqz v18, :cond_a

    .line 228
    .line 229
    invoke-virtual/range {v18 .. v18}, Lcom/apple/android/music/mediaapi/models/internals/Title;->getStringForDisplay()Ljava/lang/String;

    .line 230
    .line 231
    .line 232
    move-result-object v18

    .line 233
    goto :goto_7

    .line 234
    :cond_a
    move-object/from16 v18, v4

    .line 235
    .line 236
    :goto_7
    if-eqz v2, :cond_b

    .line 237
    .line 238
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 239
    .line 240
    .line 241
    move-result-object v2

    .line 242
    if-eqz v2, :cond_b

    .line 243
    .line 244
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getText()Ljava/lang/String;

    .line 245
    .line 246
    .line 247
    move-result-object v2

    .line 248
    goto :goto_8

    .line 249
    :cond_b
    move-object v2, v4

    .line 250
    :goto_8
    if-eqz v6, :cond_c

    .line 251
    .line 252
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getArtworkBGColor()Ljava/lang/String;

    .line 253
    .line 254
    .line 255
    move-result-object v19

    .line 256
    goto :goto_9

    .line 257
    :cond_c
    move-object/from16 v19, v4

    .line 258
    .line 259
    :goto_9
    if-eqz v6, :cond_d

    .line 260
    .line 261
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getImageUrl()Ljava/lang/String;

    .line 262
    .line 263
    .line 264
    move-result-object v6

    .line 265
    goto :goto_a

    .line 266
    :cond_d
    move-object v6, v4

    .line 267
    :goto_a
    invoke-virtual {v10}, Lai/t;->getValue()Ljava/lang/Object;

    .line 268
    .line 269
    .line 270
    move-result-object v10

    .line 271
    check-cast v10, Lcom/apple/android/music/collection/mediaapi/controller/b;

    .line 272
    .line 273
    invoke-virtual {v10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 274
    .line 275
    .line 276
    invoke-static {v0, v11, v3, v12, v4}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getEditorialArtwork$default(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/internals/Artwork$EditorialFlavor;ZILjava/lang/Object;)Lcom/apple/android/music/mediaapi/models/internals/Artwork;

    .line 277
    .line 278
    .line 279
    move-result-object v3

    .line 280
    if-nez v3, :cond_f

    .line 281
    .line 282
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 283
    .line 284
    .line 285
    move-result-object v0

    .line 286
    if-eqz v0, :cond_e

    .line 287
    .line 288
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getHero()Lcom/apple/android/music/mediaapi/models/internals/Artwork;

    .line 289
    .line 290
    .line 291
    move-result-object v3

    .line 292
    goto :goto_b

    .line 293
    :cond_e
    move-object v3, v4

    .line 294
    :cond_f
    :goto_b
    if-eqz v3, :cond_10

    .line 295
    .line 296
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->getBgColor()Ljava/lang/String;

    .line 297
    .line 298
    .line 299
    move-result-object v0

    .line 300
    goto :goto_c

    .line 301
    :cond_10
    move-object v0, v4

    .line 302
    :goto_c
    if-eqz v1, :cond_11

    .line 303
    .line 304
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getKeyColor()Ljava/lang/String;

    .line 305
    .line 306
    .line 307
    move-result-object v1

    .line 308
    move-object/from16 v20, v1

    .line 309
    .line 310
    :goto_d
    move-object v10, v13

    .line 311
    move-object v11, v14

    .line 312
    move-object v12, v15

    .line 313
    move-object/from16 v13, v16

    .line 314
    .line 315
    move-object/from16 v14, v17

    .line 316
    .line 317
    move-object/from16 v15, v18

    .line 318
    .line 319
    move-object/from16 v17, v19

    .line 320
    .line 321
    move-object/from16 v19, v0

    .line 322
    .line 323
    move-object/from16 v16, v2

    .line 324
    .line 325
    move-object/from16 v18, v6

    .line 326
    .line 327
    goto :goto_e

    .line 328
    :cond_11
    move-object/from16 v20, v4

    .line 329
    .line 330
    goto :goto_d

    .line 331
    :goto_e
    invoke-direct/range {v7 .. v20}, Lla/U0;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 332
    .line 333
    .line 334
    invoke-virtual {v5}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 335
    .line 336
    .line 337
    move-result-object v0

    .line 338
    if-eqz v0, :cond_12

    .line 339
    .line 340
    sget-object v1, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->button:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    .line 341
    .line 342
    sget-object v2, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;->NAVIGATE:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;

    .line 343
    .line 344
    const-string v3, "ArtistBiography"

    .line 345
    .line 346
    invoke-static {v0, v1, v2, v3, v4}, Lcom/apple/android/music/metrics/b;->v(Landroid/content/Context;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;Ljava/lang/String;Ljava/util/ArrayList;)V

    .line 347
    .line 348
    .line 349
    :cond_12
    invoke-static {v5}, LE1/M;->g(Landroidx/fragment/app/o;)LO4/w;

    .line 350
    .line 351
    .line 352
    move-result-object v8

    .line 353
    new-instance v0, Lkotlin/Pair;

    .line 354
    .line 355
    const-string v1, "artist_info_data"

    .line 356
    .line 357
    invoke-direct {v0, v1, v7}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 358
    .line 359
    .line 360
    filled-new-array {v0}, [Lkotlin/Pair;

    .line 361
    .line 362
    .line 363
    move-result-object v0

    .line 364
    invoke-static {v0}, Lr2/c;->a([Lkotlin/Pair;)Landroid/os/Bundle;

    .line 365
    .line 366
    .line 367
    move-result-object v10

    .line 368
    new-instance v12, LM9/n$a;

    .line 369
    .line 370
    sget-object v0, LM9/n$b;->ADD:LM9/n$b;

    .line 371
    .line 372
    invoke-direct {v12, v0}, LM9/n$a;-><init>(LM9/n$b;)V

    .line 373
    .line 374
    .line 375
    const/4 v11, 0x0

    .line 376
    const/4 v13, 0x4

    .line 377
    const v9, 0x7f0a010a

    .line 378
    .line 379
    .line 380
    invoke-static/range {v8 .. v13}, LM9/p;->p(LO4/w;ILandroid/os/Bundle;LO4/L;LM9/n$a;I)V

    .line 381
    .line 382
    .line 383
    :goto_f
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 384
    .line 385
    return-object v0

    .line 386
    :pswitch_2
    check-cast v5, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/BarImage$SFDrawable;

    .line 387
    .line 388
    move-object/from16 v0, p1

    .line 389
    .line 390
    check-cast v0, Lw1/L;

    .line 391
    .line 392
    invoke-static {v5, v0}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/BarImage$SFDrawable;->b(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/BarImage$SFDrawable;Lw1/L;)Lkotlin/Unit;

    .line 393
    .line 394
    .line 395
    move-result-object v0

    .line 396
    return-object v0

    .line 397
    :pswitch_3
    move-object/from16 v0, p1

    .line 398
    .line 399
    check-cast v0, LO1/c;

    .line 400
    .line 401
    const-string v1, "$this$offset"

    .line 402
    .line 403
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 404
    .line 405
    .line 406
    check-cast v5, LI/c;

    .line 407
    .line 408
    invoke-virtual {v5}, LI/c;->d()Ljava/lang/Object;

    .line 409
    .line 410
    .line 411
    move-result-object v0

    .line 412
    check-cast v0, Ljava/lang/Number;

    .line 413
    .line 414
    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    .line 415
    .line 416
    .line 417
    move-result v0

    .line 418
    invoke-static {v0}, Lqi/a;->b(F)I

    .line 419
    .line 420
    .line 421
    move-result v0

    .line 422
    int-to-long v0, v0

    .line 423
    const/16 v2, 0x20

    .line 424
    .line 425
    shl-long/2addr v0, v2

    .line 426
    int-to-long v2, v3

    .line 427
    const-wide v4, 0xffffffffL

    .line 428
    .line 429
    .line 430
    .line 431
    .line 432
    and-long/2addr v2, v4

    .line 433
    or-long/2addr v0, v2

    .line 434
    new-instance v2, LO1/j;

    .line 435
    .line 436
    invoke-direct {v2, v0, v1}, LO1/j;-><init>(J)V

    .line 437
    .line 438
    .line 439
    return-object v2

    .line 440
    :pswitch_4
    move-object/from16 v0, p1

    .line 441
    .line 442
    check-cast v0, Ljava/lang/String;

    .line 443
    .line 444
    const-string v1, "result"

    .line 445
    .line 446
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 447
    .line 448
    .line 449
    check-cast v5, Loi/l;

    .line 450
    .line 451
    invoke-interface {v5, v0}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 452
    .line 453
    .line 454
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 455
    .line 456
    return-object v0

    .line 457
    :pswitch_5
    check-cast v5, LN6/h$b;

    .line 458
    .line 459
    move-object/from16 v0, p1

    .line 460
    .line 461
    check-cast v0, Ljava/lang/Throwable;

    .line 462
    .line 463
    invoke-static {v5, v0}, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder;->b(LN6/h$b;Ljava/lang/Throwable;)Lcom/apple/android/medialibrary/results/l;

    .line 464
    .line 465
    .line 466
    move-result-object v0

    .line 467
    return-object v0

    .line 468
    :pswitch_6
    move-object/from16 v0, p1

    .line 469
    .line 470
    check-cast v0, LU/E;

    .line 471
    .line 472
    const-string v3, "$this$LazyColumn"

    .line 473
    .line 474
    invoke-static {v0, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 475
    .line 476
    .line 477
    check-cast v5, Lcom/apple/android/music/library3/H;

    .line 478
    .line 479
    iget-object v3, v5, Lcom/apple/android/music/library3/H;->a:Ljava/lang/String;

    .line 480
    .line 481
    if-eqz v3, :cond_14

    .line 482
    .line 483
    invoke-static {v3}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 484
    .line 485
    .line 486
    move-result v3

    .line 487
    if-eqz v3, :cond_13

    .line 488
    .line 489
    goto :goto_10

    .line 490
    :cond_13
    new-instance v3, Lcom/apple/android/music/library3/v0$a;

    .line 491
    .line 492
    invoke-direct {v3, v5}, Lcom/apple/android/music/library3/v0$a;-><init>(Lcom/apple/android/music/library3/H;)V

    .line 493
    .line 494
    .line 495
    new-instance v6, LH0/h;

    .line 496
    .line 497
    const v7, 0x3fbcc928

    .line 498
    .line 499
    .line 500
    invoke-direct {v6, v7, v3, v2}, LH0/h;-><init>(ILjava/lang/Object;Z)V

    .line 501
    .line 502
    .line 503
    invoke-static {v0, v4, v6, v1}, LU/E;->f(LU/E;Ljava/lang/String;Loi/q;I)V

    .line 504
    .line 505
    .line 506
    :cond_14
    :goto_10
    iget-object v3, v5, Lcom/apple/android/music/library3/H;->b:Ljava/lang/String;

    .line 507
    .line 508
    if-eqz v3, :cond_16

    .line 509
    .line 510
    invoke-static {v3}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 511
    .line 512
    .line 513
    move-result v3

    .line 514
    if-eqz v3, :cond_15

    .line 515
    .line 516
    goto :goto_11

    .line 517
    :cond_15
    new-instance v3, Lcom/apple/android/music/library3/v0$b;

    .line 518
    .line 519
    invoke-direct {v3, v5}, Lcom/apple/android/music/library3/v0$b;-><init>(Lcom/apple/android/music/library3/H;)V

    .line 520
    .line 521
    .line 522
    new-instance v6, LH0/h;

    .line 523
    .line 524
    const v7, 0x501980d1

    .line 525
    .line 526
    .line 527
    invoke-direct {v6, v7, v3, v2}, LH0/h;-><init>(ILjava/lang/Object;Z)V

    .line 528
    .line 529
    .line 530
    invoke-static {v0, v4, v6, v1}, LU/E;->f(LU/E;Ljava/lang/String;Loi/q;I)V

    .line 531
    .line 532
    .line 533
    :cond_16
    :goto_11
    iget-object v3, v5, Lcom/apple/android/music/library3/H;->d:Ljava/lang/String;

    .line 534
    .line 535
    if-eqz v3, :cond_18

    .line 536
    .line 537
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    .line 538
    .line 539
    .line 540
    move-result v3

    .line 541
    if-nez v3, :cond_17

    .line 542
    .line 543
    goto :goto_12

    .line 544
    :cond_17
    new-instance v3, Lcom/apple/android/music/library3/v0$c;

    .line 545
    .line 546
    invoke-direct {v3, v5}, Lcom/apple/android/music/library3/v0$c;-><init>(Lcom/apple/android/music/library3/H;)V

    .line 547
    .line 548
    .line 549
    new-instance v5, LH0/h;

    .line 550
    .line 551
    const v6, 0x3b8a81b0

    .line 552
    .line 553
    .line 554
    invoke-direct {v5, v6, v3, v2}, LH0/h;-><init>(ILjava/lang/Object;Z)V

    .line 555
    .line 556
    .line 557
    invoke-static {v0, v4, v5, v1}, LU/E;->f(LU/E;Ljava/lang/String;Loi/q;I)V

    .line 558
    .line 559
    .line 560
    :cond_18
    :goto_12
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 561
    .line 562
    return-object v0

    .line 563
    :pswitch_7
    move-object/from16 v0, p1

    .line 564
    .line 565
    check-cast v0, Lcom/apple/android/music/commerce/model/FuseSkuDetailsResponse;

    .line 566
    .line 567
    check-cast v5, Lcom/apple/android/music/commerce/fragments/PlayBillingFragment;

    .line 568
    .line 569
    if-eqz v0, :cond_19

    .line 570
    .line 571
    invoke-virtual {v0}, Lcom/apple/android/music/commerce/model/FuseSkuDetailsResponse;->getSkuList()Ljava/util/List;

    .line 572
    .line 573
    .line 574
    move-result-object v1

    .line 575
    goto :goto_13

    .line 576
    :cond_19
    move-object v1, v4

    .line 577
    :goto_13
    invoke-virtual {v5}, Landroidx/fragment/app/o;->toString()Ljava/lang/String;

    .line 578
    .line 579
    .line 580
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 581
    .line 582
    .line 583
    invoke-static {v1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 584
    .line 585
    .line 586
    invoke-virtual {v5}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 587
    .line 588
    .line 589
    move-result-object v1

    .line 590
    if-eqz v1, :cond_1a

    .line 591
    .line 592
    const-string v2, "pageParams"

    .line 593
    .line 594
    invoke-virtual {v1, v2}, Landroid/os/Bundle;->getSerializable(Ljava/lang/String;)Ljava/io/Serializable;

    .line 595
    .line 596
    .line 597
    move-result-object v1

    .line 598
    goto :goto_14

    .line 599
    :cond_1a
    move-object v1, v4

    .line 600
    :goto_14
    instance-of v2, v1, Ljava/util/HashMap;

    .line 601
    .line 602
    if-eqz v2, :cond_1b

    .line 603
    .line 604
    check-cast v1, Ljava/util/HashMap;

    .line 605
    .line 606
    goto :goto_15

    .line 607
    :cond_1b
    move-object v1, v4

    .line 608
    :goto_15
    const-string v2, "sku_to_buy"

    .line 609
    .line 610
    if-eqz v1, :cond_1c

    .line 611
    .line 612
    invoke-virtual {v1, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 613
    .line 614
    .line 615
    move-result-object v6

    .line 616
    check-cast v6, Ljava/lang/String;

    .line 617
    .line 618
    goto :goto_16

    .line 619
    :cond_1c
    move-object v6, v4

    .line 620
    :goto_16
    invoke-virtual {v5}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 621
    .line 622
    .line 623
    move-result-object v7

    .line 624
    if-eqz v7, :cond_1d

    .line 625
    .line 626
    invoke-virtual {v7, v2}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 627
    .line 628
    .line 629
    move-result-object v2

    .line 630
    goto :goto_17

    .line 631
    :cond_1d
    move-object v2, v4

    .line 632
    :goto_17
    if-eqz v0, :cond_1e

    .line 633
    .line 634
    invoke-virtual {v0}, Lcom/apple/android/music/commerce/model/FuseSkuDetailsResponse;->getSkuList()Ljava/util/List;

    .line 635
    .line 636
    .line 637
    move-result-object v7

    .line 638
    if-eqz v7, :cond_1e

    .line 639
    .line 640
    invoke-interface {v7}, Ljava/util/List;->size()I

    .line 641
    .line 642
    .line 643
    :cond_1e
    if-eqz v6, :cond_22

    .line 644
    .line 645
    if-eqz v0, :cond_25

    .line 646
    .line 647
    invoke-virtual {v0}, Lcom/apple/android/music/commerce/model/FuseSkuDetailsResponse;->getSkuList()Ljava/util/List;

    .line 648
    .line 649
    .line 650
    move-result-object v1

    .line 651
    if-eqz v1, :cond_25

    .line 652
    .line 653
    check-cast v1, Ljava/lang/Iterable;

    .line 654
    .line 655
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 656
    .line 657
    .line 658
    move-result-object v1

    .line 659
    :cond_1f
    :goto_18
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 660
    .line 661
    .line 662
    move-result v7

    .line 663
    if-eqz v7, :cond_25

    .line 664
    .line 665
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 666
    .line 667
    .line 668
    move-result-object v7

    .line 669
    check-cast v7, Lcom/apple/android/music/commerce/model/FuseSkuDetails;

    .line 670
    .line 671
    invoke-static {v7}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 672
    .line 673
    .line 674
    invoke-interface {v7}, Lcom/apple/android/music/commerce/model/FuseSkuDetails;->getSku()Ljava/lang/String;

    .line 675
    .line 676
    .line 677
    const-string v8, "family"

    .line 678
    .line 679
    invoke-virtual {v6, v8}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 680
    .line 681
    .line 682
    move-result v8

    .line 683
    if-eqz v8, :cond_20

    .line 684
    .line 685
    invoke-interface {v7}, Lcom/apple/android/music/commerce/model/FuseSkuDetails;->isFamily()Z

    .line 686
    .line 687
    .line 688
    move-result v8

    .line 689
    if-eqz v8, :cond_1f

    .line 690
    .line 691
    goto :goto_19

    .line 692
    :cond_20
    invoke-virtual {v0}, Lcom/apple/android/music/commerce/model/FuseSkuDetailsResponse;->getDefaultSkuId()Ljava/lang/String;

    .line 693
    .line 694
    .line 695
    move-result-object v8

    .line 696
    invoke-interface {v7}, Lcom/apple/android/music/commerce/model/FuseSkuDetails;->getSku()Ljava/lang/String;

    .line 697
    .line 698
    .line 699
    move-result-object v9

    .line 700
    invoke-static {v8, v9, v3}, LGj/w;->y(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 701
    .line 702
    .line 703
    move-result v8

    .line 704
    if-eqz v8, :cond_21

    .line 705
    .line 706
    goto :goto_19

    .line 707
    :cond_21
    if-eqz v2, :cond_1f

    .line 708
    .line 709
    invoke-interface {v7}, Lcom/apple/android/music/commerce/model/FuseSkuDetails;->getSku()Ljava/lang/String;

    .line 710
    .line 711
    .line 712
    move-result-object v8

    .line 713
    invoke-virtual {v2, v8}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 714
    .line 715
    .line 716
    move-result v8

    .line 717
    if-eqz v8, :cond_1f

    .line 718
    .line 719
    invoke-interface {v7}, Lcom/apple/android/music/commerce/model/FuseSkuDetails;->getSku()Ljava/lang/String;

    .line 720
    .line 721
    .line 722
    invoke-virtual {v7}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 723
    .line 724
    .line 725
    :goto_19
    move-object v4, v7

    .line 726
    goto :goto_18

    .line 727
    :cond_22
    if-eqz v1, :cond_23

    .line 728
    .line 729
    const-string v2, "adamId_to_buy"

    .line 730
    .line 731
    invoke-virtual {v1, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 732
    .line 733
    .line 734
    move-result-object v1

    .line 735
    check-cast v1, Ljava/lang/String;

    .line 736
    .line 737
    goto :goto_1a

    .line 738
    :cond_23
    move-object v1, v4

    .line 739
    :goto_1a
    if-eqz v0, :cond_25

    .line 740
    .line 741
    invoke-virtual {v0}, Lcom/apple/android/music/commerce/model/FuseSkuDetailsResponse;->getSkuList()Ljava/util/List;

    .line 742
    .line 743
    .line 744
    move-result-object v0

    .line 745
    if-eqz v0, :cond_25

    .line 746
    .line 747
    check-cast v0, Ljava/lang/Iterable;

    .line 748
    .line 749
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 750
    .line 751
    .line 752
    move-result-object v0

    .line 753
    :cond_24
    :goto_1b
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 754
    .line 755
    .line 756
    move-result v2

    .line 757
    if-eqz v2, :cond_25

    .line 758
    .line 759
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 760
    .line 761
    .line 762
    move-result-object v2

    .line 763
    check-cast v2, Lcom/apple/android/music/commerce/model/FuseSkuDetails;

    .line 764
    .line 765
    invoke-interface {v2}, Lcom/apple/android/music/commerce/model/FuseSkuDetails;->getId()Ljava/lang/String;

    .line 766
    .line 767
    .line 768
    invoke-interface {v2}, Lcom/apple/android/music/commerce/model/FuseSkuDetails;->getSku()Ljava/lang/String;

    .line 769
    .line 770
    .line 771
    invoke-interface {v2}, Lcom/apple/android/music/commerce/model/FuseSkuDetails;->getId()Ljava/lang/String;

    .line 772
    .line 773
    .line 774
    move-result-object v6

    .line 775
    invoke-static {v6, v1, v3}, LGj/w;->y(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 776
    .line 777
    .line 778
    move-result v6

    .line 779
    if-eqz v6, :cond_24

    .line 780
    .line 781
    invoke-interface {v2}, Lcom/apple/android/music/commerce/model/FuseSkuDetails;->getSku()Ljava/lang/String;

    .line 782
    .line 783
    .line 784
    move-object v4, v2

    .line 785
    goto :goto_1b

    .line 786
    :cond_25
    invoke-virtual {v5}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 787
    .line 788
    .line 789
    move-result-object v0

    .line 790
    if-eqz v0, :cond_26

    .line 791
    .line 792
    const-string v1, "externa_offer_id"

    .line 793
    .line 794
    invoke-virtual {v0, v1}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 795
    .line 796
    .line 797
    move-result-object v0

    .line 798
    if-eqz v0, :cond_26

    .line 799
    .line 800
    if-eqz v4, :cond_26

    .line 801
    .line 802
    invoke-interface {v4, v0}, Lcom/apple/android/music/commerce/model/FuseSkuDetails;->setExternalOfferId(Ljava/lang/String;)V

    .line 803
    .line 804
    .line 805
    :cond_26
    if-eqz v4, :cond_27

    .line 806
    .line 807
    invoke-interface {v4}, Lcom/apple/android/music/commerce/model/FuseSkuDetails;->getExternalOfferId()Ljava/lang/String;

    .line 808
    .line 809
    .line 810
    :cond_27
    invoke-static {v4}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 811
    .line 812
    .line 813
    if-eqz v4, :cond_28

    .line 814
    .line 815
    invoke-interface {v4}, Lcom/apple/android/music/commerce/model/FuseSkuDetails;->getExternalOfferId()Ljava/lang/String;

    .line 816
    .line 817
    .line 818
    :cond_28
    invoke-virtual {v5}, Lcom/apple/android/music/commerce/fragments/PlayBillingFragment;->n1()Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;

    .line 819
    .line 820
    .line 821
    move-result-object v0

    .line 822
    invoke-virtual {v0}, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;->getSelectedOffer()Lcom/apple/android/music/commerce/model/FuseSkuDetails;

    .line 823
    .line 824
    .line 825
    move-result-object v0

    .line 826
    if-eqz v0, :cond_29

    .line 827
    .line 828
    invoke-interface {v0}, Lcom/apple/android/music/commerce/model/FuseSkuDetails;->getSku()Ljava/lang/String;

    .line 829
    .line 830
    .line 831
    :cond_29
    if-eqz v4, :cond_2a

    .line 832
    .line 833
    invoke-interface {v4}, Lcom/apple/android/music/commerce/model/FuseSkuDetails;->getProrationMode()I

    .line 834
    .line 835
    .line 836
    :cond_2a
    invoke-virtual {v5}, Lcom/apple/android/music/commerce/fragments/PlayBillingFragment;->n1()Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;

    .line 837
    .line 838
    .line 839
    move-result-object v0

    .line 840
    invoke-virtual {v0, v4}, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;->setSelectedOffer(Lcom/apple/android/music/commerce/model/FuseSkuDetails;)V

    .line 841
    .line 842
    .line 843
    invoke-virtual {v5}, Lcom/apple/android/music/commerce/fragments/PlayBillingFragment;->n1()Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;

    .line 844
    .line 845
    .line 846
    move-result-object v0

    .line 847
    invoke-virtual {v0}, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;->getSelectedOffer()Lcom/apple/android/music/commerce/model/FuseSkuDetails;

    .line 848
    .line 849
    .line 850
    move-result-object v0

    .line 851
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 852
    .line 853
    .line 854
    invoke-virtual {v5}, Lcom/apple/android/music/commerce/fragments/PlayBillingFragment;->n1()Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;

    .line 855
    .line 856
    .line 857
    move-result-object v0

    .line 858
    invoke-virtual {v0}, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;->getSelectedOffer()Lcom/apple/android/music/commerce/model/FuseSkuDetails;

    .line 859
    .line 860
    .line 861
    move-result-object v0

    .line 862
    if-eqz v0, :cond_2d

    .line 863
    .line 864
    invoke-virtual {v5}, Lcom/apple/android/music/commerce/fragments/PlayBillingFragment;->n1()Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;

    .line 865
    .line 866
    .line 867
    move-result-object v0

    .line 868
    invoke-virtual {v0}, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;->getSelectedOffer()Lcom/apple/android/music/commerce/model/FuseSkuDetails;

    .line 869
    .line 870
    .line 871
    move-result-object v0

    .line 872
    if-eqz v0, :cond_2b

    .line 873
    .line 874
    invoke-interface {v0}, Lcom/apple/android/music/commerce/model/FuseSkuDetails;->getSku()Ljava/lang/String;

    .line 875
    .line 876
    .line 877
    :cond_2b
    if-eqz v4, :cond_2c

    .line 878
    .line 879
    invoke-interface {v4}, Lcom/apple/android/music/commerce/model/FuseSkuDetails;->getProrationMode()I

    .line 880
    .line 881
    .line 882
    :cond_2c
    invoke-virtual {v5}, Lcom/apple/android/music/commerce/fragments/PlayBillingFragment;->n1()Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;

    .line 883
    .line 884
    .line 885
    move-result-object v0

    .line 886
    invoke-virtual {v5}, Landroidx/fragment/app/o;->requireActivity()Landroidx/fragment/app/t;

    .line 887
    .line 888
    .line 889
    move-result-object v1

    .line 890
    const-string v2, "requireActivity(...)"

    .line 891
    .line 892
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 893
    .line 894
    .line 895
    invoke-virtual {v5}, Lcom/apple/android/music/commerce/fragments/PlayBillingFragment;->n1()Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;

    .line 896
    .line 897
    .line 898
    move-result-object v2

    .line 899
    invoke-virtual {v2}, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;->getSelectedOffer()Lcom/apple/android/music/commerce/model/FuseSkuDetails;

    .line 900
    .line 901
    .line 902
    move-result-object v2

    .line 903
    invoke-static {v2}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 904
    .line 905
    .line 906
    invoke-virtual {v5}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 907
    .line 908
    .line 909
    move-result-object v3

    .line 910
    invoke-virtual {v0, v1, v2, v3}, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;->launchBillingFlow(Landroid/app/Activity;Lcom/apple/android/music/commerce/model/FuseSkuDetails;Landroid/os/Bundle;)V

    .line 911
    .line 912
    .line 913
    goto :goto_1c

    .line 914
    :cond_2d
    invoke-virtual {v5, v3, v3}, Lcom/apple/android/music/commerce/fragments/p;->j1(ZZ)V

    .line 915
    .line 916
    .line 917
    :goto_1c
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 918
    .line 919
    return-object v0

    .line 920
    :pswitch_8
    move-object/from16 v0, p1

    .line 921
    .line 922
    check-cast v0, Lcom/apple/android/music/model/Link;

    .line 923
    .line 924
    const-string v1, "selectedGenre"

    .line 925
    .line 926
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 927
    .line 928
    .line 929
    check-cast v5, Lcom/apple/android/music/browse/TopChartsFragment;

    .line 930
    .line 931
    iget-object v1, v5, Lcom/apple/android/music/browse/TopChartsFragment;->d:Lcom/apple/android/music/browse/TopChartViewModel;

    .line 932
    .line 933
    invoke-virtual {v0}, Lcom/apple/android/music/model/Link;->getUrl()Ljava/lang/String;

    .line 934
    .line 935
    .line 936
    move-result-object v2

    .line 937
    invoke-virtual {v1, v2}, Lcom/apple/android/music/browse/TopChartViewModel;->setUrl(Ljava/lang/String;)V

    .line 938
    .line 939
    .line 940
    iget-object v1, v5, Lcom/apple/android/music/browse/TopChartsFragment;->d:Lcom/apple/android/music/browse/TopChartViewModel;

    .line 941
    .line 942
    invoke-virtual {v1, v0}, Lcom/apple/android/music/browse/TopChartViewModel;->setSelectedChartGenre(Lcom/apple/android/music/model/Link;)V

    .line 943
    .line 944
    .line 945
    iget-object v0, v5, Lcom/apple/android/music/browse/TopChartsFragment;->d:Lcom/apple/android/music/browse/TopChartViewModel;

    .line 946
    .line 947
    invoke-virtual {v0}, Lcom/apple/android/music/browse/TopChartViewModel;->invalidate()V

    .line 948
    .line 949
    .line 950
    iput-object v4, v5, Lcom/apple/android/music/browse/TopChartsFragment;->j:Lcom/apple/android/music/browse/q;

    .line 951
    .line 952
    invoke-virtual {v5}, Lcom/apple/android/music/browse/TopChartsFragment;->reload()V

    .line 953
    .line 954
    .line 955
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 956
    .line 957
    return-object v0

    .line 958
    :pswitch_9
    check-cast v5, Ljava/lang/String;

    .line 959
    .line 960
    move-object/from16 v0, p1

    .line 961
    .line 962
    check-cast v0, Lo5/a;

    .line 963
    .line 964
    const-string v1, "_connection"

    .line 965
    .line 966
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 967
    .line 968
    .line 969
    const-string v1, "SELECT DISTINCT tag FROM worktag WHERE work_spec_id=?"

    .line 970
    .line 971
    invoke-interface {v0, v1}, Lo5/a;->J0(Ljava/lang/String;)Lo5/c;

    .line 972
    .line 973
    .line 974
    move-result-object v1

    .line 975
    :try_start_0
    invoke-interface {v1, v2, v5}, Lo5/c;->J(ILjava/lang/String;)V

    .line 976
    .line 977
    .line 978
    new-instance v0, Ljava/util/ArrayList;

    .line 979
    .line 980
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 981
    .line 982
    .line 983
    :goto_1d
    invoke-interface {v1}, Lo5/c;->H0()Z

    .line 984
    .line 985
    .line 986
    move-result v2

    .line 987
    if-eqz v2, :cond_2e

    .line 988
    .line 989
    invoke-interface {v1, v3}, Lo5/c;->y0(I)Ljava/lang/String;

    .line 990
    .line 991
    .line 992
    move-result-object v2

    .line 993
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 994
    .line 995
    .line 996
    goto :goto_1d

    .line 997
    :catchall_0
    move-exception v0

    .line 998
    goto :goto_1e

    .line 999
    :cond_2e
    invoke-interface {v1}, Ljava/lang/AutoCloseable;->close()V

    .line 1000
    .line 1001
    .line 1002
    return-object v0

    .line 1003
    :goto_1e
    invoke-interface {v1}, Ljava/lang/AutoCloseable;->close()V

    .line 1004
    .line 1005
    .line 1006
    throw v0

    .line 1007
    :pswitch_a
    move-object/from16 v0, p1

    .line 1008
    .line 1009
    check-cast v0, Ljava/lang/String;

    .line 1010
    .line 1011
    const-string v1, "key"

    .line 1012
    .line 1013
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1014
    .line 1015
    .line 1016
    const-string v1, "source"

    .line 1017
    .line 1018
    check-cast v5, Landroid/os/Bundle;

    .line 1019
    .line 1020
    invoke-static {v5, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1021
    .line 1022
    .line 1023
    invoke-virtual {v5, v0}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 1024
    .line 1025
    .line 1026
    move-result v0

    .line 1027
    xor-int/2addr v0, v2

    .line 1028
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 1029
    .line 1030
    .line 1031
    move-result-object v0

    .line 1032
    return-object v0

    .line 1033
    :pswitch_b
    move-object/from16 v0, p1

    .line 1034
    .line 1035
    check-cast v0, Ljava/lang/Boolean;

    .line 1036
    .line 1037
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 1038
    .line 1039
    .line 1040
    move-result v0

    .line 1041
    xor-int/2addr v0, v2

    .line 1042
    check-cast v5, Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;

    .line 1043
    .line 1044
    invoke-virtual {v5, v0}, Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;->setBottomGradientVisible(Z)V

    .line 1045
    .line 1046
    .line 1047
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 1048
    .line 1049
    return-object v0

    .line 1050
    nop

    .line 1051
    :pswitch_data_0
    .packed-switch 0x0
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
