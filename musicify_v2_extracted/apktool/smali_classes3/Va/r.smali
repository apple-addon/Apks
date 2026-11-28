.class public final synthetic LVa/r;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/io/Serializable;

.field public final synthetic c:Ljava/lang/Object;

.field public final synthetic d:Ljava/lang/Object;

.field public final synthetic e:Ljava/lang/Object;

.field public final synthetic f:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(ILjava/io/Serializable;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput p1, p0, LVa/r;->a:I

    .line 2
    .line 3
    iput-object p2, p0, LVa/r;->b:Ljava/io/Serializable;

    .line 4
    .line 5
    iput-object p3, p0, LVa/r;->c:Ljava/lang/Object;

    .line 6
    .line 7
    iput-object p4, p0, LVa/r;->d:Ljava/lang/Object;

    .line 8
    .line 9
    iput-object p5, p0, LVa/r;->e:Ljava/lang/Object;

    .line 10
    .line 11
    iput-object p6, p0, LVa/r;->f:Ljava/lang/Object;

    .line 12
    .line 13
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 14
    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 16

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v1, v0, LVa/r;->f:Ljava/lang/Object;

    .line 4
    .line 5
    iget-object v2, v0, LVa/r;->e:Ljava/lang/Object;

    .line 6
    .line 7
    iget-object v3, v0, LVa/r;->d:Ljava/lang/Object;

    .line 8
    .line 9
    iget-object v4, v0, LVa/r;->c:Ljava/lang/Object;

    .line 10
    .line 11
    iget-object v5, v0, LVa/r;->b:Ljava/io/Serializable;

    .line 12
    .line 13
    iget v0, v0, LVa/r;->a:I

    .line 14
    .line 15
    packed-switch v0, :pswitch_data_0

    .line 16
    .line 17
    .line 18
    move-object/from16 v0, p1

    .line 19
    .line 20
    check-cast v0, Lcom/airbnb/epoxy/X;

    .line 21
    .line 22
    const-string v6, "$this$accumulator"

    .line 23
    .line 24
    invoke-static {v0, v6}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 28
    .line 29
    .line 30
    move-result-object v6

    .line 31
    const/4 v7, 0x0

    .line 32
    if-eqz v6, :cond_0

    .line 33
    .line 34
    check-cast v6, Lcom/apple/android/medialibrary/library/a;

    .line 35
    .line 36
    invoke-virtual {v6}, Lcom/apple/android/medialibrary/library/a;->r()Z

    .line 37
    .line 38
    .line 39
    move-result v6

    .line 40
    goto :goto_0

    .line 41
    :cond_0
    move v6, v7

    .line 42
    :goto_0
    move-object v10, v5

    .line 43
    check-cast v10, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 44
    .line 45
    invoke-virtual {v10}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 46
    .line 47
    .line 48
    move-result v5

    .line 49
    move-object v9, v4

    .line 50
    check-cast v9, Lya/k;

    .line 51
    .line 52
    move-object v11, v3

    .line 53
    check-cast v11, Lcom/apple/android/music/common/t0;

    .line 54
    .line 55
    const/4 v3, 0x6

    .line 56
    const/4 v8, 0x0

    .line 57
    if-ne v5, v3, :cond_2

    .line 58
    .line 59
    sget-object v3, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 60
    .line 61
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 62
    .line 63
    .line 64
    move-result-object v3

    .line 65
    invoke-static {v3}, Lcom/apple/android/music/utils/f1;->j(Landroid/content/Context;)Z

    .line 66
    .line 67
    .line 68
    move-result v3

    .line 69
    if-nez v3, :cond_2

    .line 70
    .line 71
    invoke-virtual {v10}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 72
    .line 73
    .line 74
    move-result-object v1

    .line 75
    if-eqz v1, :cond_1

    .line 76
    .line 77
    new-instance v1, Lcom/apple/android/music/R0;

    .line 78
    .line 79
    invoke-direct {v1}, Lcom/apple/android/music/R0;-><init>()V

    .line 80
    .line 81
    .line 82
    invoke-virtual {v9, v10}, Lya/k;->a(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    move-result-object v2

    .line 86
    invoke-virtual {v1, v2}, Lcom/airbnb/epoxy/w;->p(Ljava/lang/CharSequence;)V

    .line 87
    .line 88
    .line 89
    invoke-virtual {v10}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getArtworkBGColor()Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    move-result-object v2

    .line 93
    invoke-virtual {v1}, Lcom/airbnb/epoxy/w;->t()V

    .line 94
    .line 95
    .line 96
    iput-object v2, v1, Lcom/apple/android/music/R0;->L:Ljava/lang/String;

    .line 97
    .line 98
    invoke-virtual {v10}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 99
    .line 100
    .line 101
    move-result v2

    .line 102
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 103
    .line 104
    .line 105
    move-result-object v2

    .line 106
    invoke-virtual {v1}, Lcom/airbnb/epoxy/w;->t()V

    .line 107
    .line 108
    .line 109
    iput-object v2, v1, Lcom/apple/android/music/R0;->H:Ljava/lang/Integer;

    .line 110
    .line 111
    invoke-virtual {v10}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getImageUrl()Ljava/lang/String;

    .line 112
    .line 113
    .line 114
    move-result-object v2

    .line 115
    invoke-virtual {v1}, Lcom/airbnb/epoxy/w;->t()V

    .line 116
    .line 117
    .line 118
    iput-object v2, v1, Lcom/apple/android/music/R0;->l:Ljava/lang/String;

    .line 119
    .line 120
    invoke-static {v10}, Lcom/apple/android/music/collection/mediaapi/controller/b$c;->g(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z

    .line 121
    .line 122
    .line 123
    move-result v2

    .line 124
    invoke-virtual {v1}, Lcom/airbnb/epoxy/w;->t()V

    .line 125
    .line 126
    .line 127
    iput-boolean v2, v1, Lcom/apple/android/music/R0;->T:Z

    .line 128
    .line 129
    invoke-virtual {v10}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getImageAspectRatio()F

    .line 130
    .line 131
    .line 132
    move-result v2

    .line 133
    invoke-virtual {v1}, Lcom/airbnb/epoxy/w;->t()V

    .line 134
    .line 135
    .line 136
    iput v2, v1, Lcom/apple/android/music/R0;->y:F

    .line 137
    .line 138
    iget-object v2, v9, Lya/k;->c:Lq8/W2;

    .line 139
    .line 140
    invoke-virtual {v10, v8}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->toCollectionItemView(Landroid/os/Bundle;)Lcom/apple/android/music/model/CollectionItemView;

    .line 141
    .line 142
    .line 143
    move-result-object v3

    .line 144
    invoke-virtual {v2, v3}, Lq8/W2;->b(Lcom/apple/android/music/model/ContentTypeAware;)I

    .line 145
    .line 146
    .line 147
    move-result v2

    .line 148
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 149
    .line 150
    .line 151
    move-result-object v2

    .line 152
    invoke-virtual {v1}, Lcom/airbnb/epoxy/w;->t()V

    .line 153
    .line 154
    .line 155
    iput-object v2, v1, Lcom/apple/android/music/R0;->M:Ljava/lang/Integer;

    .line 156
    .line 157
    invoke-virtual {v10}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 158
    .line 159
    .line 160
    move-result-object v2

    .line 161
    invoke-virtual {v1}, Lcom/airbnb/epoxy/w;->t()V

    .line 162
    .line 163
    .line 164
    iput-object v2, v1, Lcom/apple/android/music/R0;->x:Ljava/lang/String;

    .line 165
    .line 166
    invoke-virtual {v10}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->isExplicit()Z

    .line 167
    .line 168
    .line 169
    move-result v2

    .line 170
    invoke-virtual {v1}, Lcom/airbnb/epoxy/w;->t()V

    .line 171
    .line 172
    .line 173
    iput-boolean v2, v1, Lcom/apple/android/music/R0;->Q:Z

    .line 174
    .line 175
    new-instance v2, Lya/a;

    .line 176
    .line 177
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    .line 178
    .line 179
    .line 180
    iput-object v2, v1, Lcom/airbnb/epoxy/w;->h:Lcom/airbnb/epoxy/w$b;

    .line 181
    .line 182
    new-instance v2, Lya/d;

    .line 183
    .line 184
    invoke-direct {v2, v9, v11, v10}, Lya/d;-><init>(Lya/k;Lcom/apple/android/music/common/t0;Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 185
    .line 186
    .line 187
    invoke-virtual {v1}, Lcom/airbnb/epoxy/w;->t()V

    .line 188
    .line 189
    .line 190
    iput-object v2, v1, Lcom/apple/android/music/R0;->k:Lya/d;

    .line 191
    .line 192
    invoke-interface {v0, v1}, Lcom/airbnb/epoxy/X;->add(Lcom/airbnb/epoxy/w;)V

    .line 193
    .line 194
    .line 195
    :cond_1
    const/16 p0, 0x1

    .line 196
    .line 197
    goto/16 :goto_d

    .line 198
    .line 199
    :cond_2
    invoke-static {v10}, LC9/G;->j(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z

    .line 200
    .line 201
    .line 202
    move-result v3

    .line 203
    check-cast v2, Ljava/util/Map;

    .line 204
    .line 205
    move-object v12, v1

    .line 206
    check-cast v12, Ljava/lang/String;

    .line 207
    .line 208
    if-nez v3, :cond_12

    .line 209
    .line 210
    invoke-virtual {v10}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 211
    .line 212
    .line 213
    move-result-object v1

    .line 214
    if-eqz v1, :cond_1

    .line 215
    .line 216
    iget-object v1, v9, Lya/k;->a:LXa/b;

    .line 217
    .line 218
    invoke-virtual {v1, v10, v2}, LXa/b;->b(Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/util/Map;)Ljava/util/List;

    .line 219
    .line 220
    .line 221
    move-result-object v1

    .line 222
    instance-of v2, v10, Lcom/apple/android/music/mediaapi/models/Album;

    .line 223
    .line 224
    if-eqz v2, :cond_4

    .line 225
    .line 226
    iget-boolean v2, v9, Lya/k;->h:Z

    .line 227
    .line 228
    if-eqz v2, :cond_4

    .line 229
    .line 230
    sget-object v2, Lka/d;->a:Lai/t;

    .line 231
    .line 232
    invoke-virtual {v10}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 233
    .line 234
    .line 235
    move-result-object v2

    .line 236
    if-eqz v2, :cond_3

    .line 237
    .line 238
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getReleaseDate()Ljava/util/Date;

    .line 239
    .line 240
    .line 241
    move-result-object v2

    .line 242
    goto :goto_1

    .line 243
    :cond_3
    move-object v2, v8

    .line 244
    :goto_1
    invoke-static {v2}, Lka/d$a;->f(Ljava/util/Date;)Ljava/lang/String;

    .line 245
    .line 246
    .line 247
    move-result-object v2

    .line 248
    goto :goto_2

    .line 249
    :cond_4
    instance-of v2, v10, Lcom/apple/android/music/mediaapi/models/Concert;

    .line 250
    .line 251
    if-eqz v2, :cond_6

    .line 252
    .line 253
    move-object v2, v10

    .line 254
    check-cast v2, Lcom/apple/android/music/mediaapi/models/Concert;

    .line 255
    .line 256
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/Concert;->getVenue()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 257
    .line 258
    .line 259
    move-result-object v2

    .line 260
    if-eqz v2, :cond_5

    .line 261
    .line 262
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 263
    .line 264
    .line 265
    move-result-object v2

    .line 266
    goto :goto_2

    .line 267
    :cond_5
    move-object v2, v8

    .line 268
    goto :goto_2

    .line 269
    :cond_6
    instance-of v2, v10, Lcom/apple/android/music/mediaapi/models/RadioStation;

    .line 270
    .line 271
    if-eqz v2, :cond_7

    .line 272
    .line 273
    move-object v2, v10

    .line 274
    check-cast v2, Lcom/apple/android/music/mediaapi/models/RadioStation;

    .line 275
    .line 276
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/RadioStation;->getSubtitle()Ljava/lang/String;

    .line 277
    .line 278
    .line 279
    move-result-object v2

    .line 280
    if-nez v2, :cond_8

    .line 281
    .line 282
    sget-object v2, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 283
    .line 284
    const v2, 0x7f14085a

    .line 285
    .line 286
    .line 287
    const-string v3, "getString(...)"

    .line 288
    .line 289
    invoke-static {v2, v3}, LJ3/r;->e(ILjava/lang/String;)Ljava/lang/String;

    .line 290
    .line 291
    .line 292
    move-result-object v2

    .line 293
    goto :goto_2

    .line 294
    :cond_7
    invoke-virtual {v10}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getSubtitle()Ljava/lang/String;

    .line 295
    .line 296
    .line 297
    move-result-object v2

    .line 298
    :cond_8
    :goto_2
    instance-of v3, v10, Lcom/apple/android/music/mediaapi/models/Concert;

    .line 299
    .line 300
    if-eqz v3, :cond_9

    .line 301
    .line 302
    move-object v5, v10

    .line 303
    check-cast v5, Lcom/apple/android/music/mediaapi/models/Concert;

    .line 304
    .line 305
    goto :goto_3

    .line 306
    :cond_9
    move-object v5, v8

    .line 307
    :goto_3
    if-eqz v5, :cond_a

    .line 308
    .line 309
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/Concert;->getArtist()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 310
    .line 311
    .line 312
    move-result-object v6

    .line 313
    goto :goto_4

    .line 314
    :cond_a
    move-object v6, v8

    .line 315
    :goto_4
    if-eqz v5, :cond_b

    .line 316
    .line 317
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/Concert;->getStartLocalDateTime()Ljava/time/LocalDateTime;

    .line 318
    .line 319
    .line 320
    move-result-object v13

    .line 321
    goto :goto_5

    .line 322
    :cond_b
    move-object v13, v8

    .line 323
    :goto_5
    if-eqz v13, :cond_c

    .line 324
    .line 325
    invoke-virtual {v13}, Ljava/time/LocalDateTime;->getMonth()Ljava/time/Month;

    .line 326
    .line 327
    .line 328
    move-result-object v14

    .line 329
    if-eqz v14, :cond_c

    .line 330
    .line 331
    sget-object v15, Ljava/time/format/TextStyle;->SHORT_STANDALONE:Ljava/time/format/TextStyle;

    .line 332
    .line 333
    const/16 p0, 0x1

    .line 334
    .line 335
    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    .line 336
    .line 337
    .line 338
    move-result-object v4

    .line 339
    invoke-virtual {v14, v15, v4}, Ljava/time/Month;->getDisplayName(Ljava/time/format/TextStyle;Ljava/util/Locale;)Ljava/lang/String;

    .line 340
    .line 341
    .line 342
    move-result-object v4

    .line 343
    goto :goto_6

    .line 344
    :cond_c
    const/16 p0, 0x1

    .line 345
    .line 346
    move-object v4, v8

    .line 347
    :goto_6
    if-eqz v13, :cond_d

    .line 348
    .line 349
    invoke-virtual {v13}, Ljava/time/LocalDateTime;->getDayOfMonth()I

    .line 350
    .line 351
    .line 352
    move-result v13

    .line 353
    invoke-static {v13}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 354
    .line 355
    .line 356
    move-result-object v13

    .line 357
    invoke-virtual {v13}, Ljava/lang/Integer;->toString()Ljava/lang/String;

    .line 358
    .line 359
    .line 360
    move-result-object v13

    .line 361
    goto :goto_7

    .line 362
    :cond_d
    move-object v13, v8

    .line 363
    :goto_7
    sget-object v14, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 364
    .line 365
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 366
    .line 367
    .line 368
    move-result-object v14

    .line 369
    invoke-static {v14, v5, v7}, Lcom/apple/android/music/collection/mediaapi/controller/b$c;->b(Landroid/content/Context;Lcom/apple/android/music/mediaapi/models/MediaEntity;Z)Ljava/lang/String;

    .line 370
    .line 371
    .line 372
    move-result-object v5

    .line 373
    if-eqz v3, :cond_f

    .line 374
    .line 375
    if-eqz v6, :cond_e

    .line 376
    .line 377
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getImageUrl()Ljava/lang/String;

    .line 378
    .line 379
    .line 380
    move-result-object v14

    .line 381
    goto :goto_8

    .line 382
    :cond_e
    move-object v14, v8

    .line 383
    goto :goto_8

    .line 384
    :cond_f
    invoke-virtual {v10}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getImageUrl()Ljava/lang/String;

    .line 385
    .line 386
    .line 387
    move-result-object v14

    .line 388
    :goto_8
    if-eqz v3, :cond_11

    .line 389
    .line 390
    if-eqz v6, :cond_10

    .line 391
    .line 392
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 393
    .line 394
    .line 395
    move-result-object v3

    .line 396
    goto :goto_9

    .line 397
    :cond_10
    move-object v3, v8

    .line 398
    goto :goto_9

    .line 399
    :cond_11
    invoke-virtual {v10}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 400
    .line 401
    .line 402
    move-result-object v3

    .line 403
    :goto_9
    new-instance v6, Lcom/apple/android/music/v1;

    .line 404
    .line 405
    invoke-direct {v6}, Lcom/apple/android/music/v1;-><init>()V

    .line 406
    .line 407
    .line 408
    invoke-virtual {v9, v10}, Lya/k;->a(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/lang/String;

    .line 409
    .line 410
    .line 411
    move-result-object v15

    .line 412
    invoke-virtual {v6, v15}, Lcom/airbnb/epoxy/w;->p(Ljava/lang/CharSequence;)V

    .line 413
    .line 414
    .line 415
    invoke-virtual {v10}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getArtworkBGColor()Ljava/lang/String;

    .line 416
    .line 417
    .line 418
    move-result-object v15

    .line 419
    invoke-virtual {v6}, Lcom/airbnb/epoxy/w;->t()V

    .line 420
    .line 421
    .line 422
    iput-object v15, v6, Lcom/apple/android/music/v1;->H:Ljava/lang/String;

    .line 423
    .line 424
    invoke-virtual {v10}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 425
    .line 426
    .line 427
    move-result v15

    .line 428
    invoke-static {v15}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 429
    .line 430
    .line 431
    move-result-object v15

    .line 432
    invoke-virtual {v6}, Lcom/airbnb/epoxy/w;->t()V

    .line 433
    .line 434
    .line 435
    iput-object v15, v6, Lcom/apple/android/music/v1;->V:Ljava/lang/Integer;

    .line 436
    .line 437
    invoke-virtual {v6}, Lcom/airbnb/epoxy/w;->t()V

    .line 438
    .line 439
    .line 440
    iput-object v14, v6, Lcom/apple/android/music/v1;->y:Ljava/lang/String;

    .line 441
    .line 442
    invoke-virtual {v10}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getImageAspectRatio()F

    .line 443
    .line 444
    .line 445
    move-result v14

    .line 446
    invoke-virtual {v6}, Lcom/airbnb/epoxy/w;->t()V

    .line 447
    .line 448
    .line 449
    iput v14, v6, Lcom/apple/android/music/v1;->W:F

    .line 450
    .line 451
    iget-object v14, v9, Lya/k;->c:Lq8/W2;

    .line 452
    .line 453
    invoke-virtual {v10, v8}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->toCollectionItemView(Landroid/os/Bundle;)Lcom/apple/android/music/model/CollectionItemView;

    .line 454
    .line 455
    .line 456
    move-result-object v8

    .line 457
    invoke-virtual {v14, v8}, Lq8/W2;->b(Lcom/apple/android/music/model/ContentTypeAware;)I

    .line 458
    .line 459
    .line 460
    move-result v8

    .line 461
    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 462
    .line 463
    .line 464
    move-result-object v8

    .line 465
    invoke-virtual {v6}, Lcom/airbnb/epoxy/w;->t()V

    .line 466
    .line 467
    .line 468
    iput-object v8, v6, Lcom/apple/android/music/v1;->L:Ljava/lang/Integer;

    .line 469
    .line 470
    invoke-static {v10}, Lcom/apple/android/music/i0;->a(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Lcom/apple/android/music/i0;

    .line 471
    .line 472
    .line 473
    move-result-object v8

    .line 474
    invoke-virtual {v6}, Lcom/airbnb/epoxy/w;->t()V

    .line 475
    .line 476
    .line 477
    iput-object v8, v6, Lcom/apple/android/music/v1;->M:Lcom/apple/android/music/i0;

    .line 478
    .line 479
    invoke-virtual {v6}, Lcom/airbnb/epoxy/w;->t()V

    .line 480
    .line 481
    .line 482
    iput-object v3, v6, Lcom/apple/android/music/v1;->Q:Ljava/lang/String;

    .line 483
    .line 484
    invoke-virtual {v10}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->isExplicit()Z

    .line 485
    .line 486
    .line 487
    move-result v3

    .line 488
    invoke-virtual {v6}, Lcom/airbnb/epoxy/w;->t()V

    .line 489
    .line 490
    .line 491
    iput-boolean v3, v6, Lcom/apple/android/music/v1;->Y:Z

    .line 492
    .line 493
    invoke-static {v10}, Lcom/apple/android/music/collection/mediaapi/controller/b$c;->g(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z

    .line 494
    .line 495
    .line 496
    move-result v3

    .line 497
    invoke-virtual {v6}, Lcom/airbnb/epoxy/w;->t()V

    .line 498
    .line 499
    .line 500
    iput-boolean v3, v6, Lcom/apple/android/music/v1;->Z:Z

    .line 501
    .line 502
    invoke-virtual {v6}, Lcom/airbnb/epoxy/w;->t()V

    .line 503
    .line 504
    .line 505
    iput-object v2, v6, Lcom/apple/android/music/v1;->T:Ljava/lang/String;

    .line 506
    .line 507
    invoke-virtual {v6}, Lcom/airbnb/epoxy/w;->t()V

    .line 508
    .line 509
    .line 510
    iput-object v5, v6, Lcom/apple/android/music/v1;->U:Ljava/lang/String;

    .line 511
    .line 512
    invoke-virtual {v6}, Lcom/airbnb/epoxy/w;->t()V

    .line 513
    .line 514
    .line 515
    iput-object v13, v6, Lcom/apple/android/music/v1;->b0:Ljava/lang/String;

    .line 516
    .line 517
    invoke-virtual {v6}, Lcom/airbnb/epoxy/w;->t()V

    .line 518
    .line 519
    .line 520
    iput-object v4, v6, Lcom/apple/android/music/v1;->a0:Ljava/lang/String;

    .line 521
    .line 522
    invoke-virtual {v6}, Lcom/airbnb/epoxy/w;->t()V

    .line 523
    .line 524
    .line 525
    iput-object v1, v6, Lcom/apple/android/music/v1;->X:Ljava/util/List;

    .line 526
    .line 527
    new-instance v1, Lya/e;

    .line 528
    .line 529
    invoke-direct {v1, v9, v11, v10, v12}, Lya/e;-><init>(Lya/k;Lcom/apple/android/music/common/t0;Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;)V

    .line 530
    .line 531
    .line 532
    invoke-virtual {v6}, Lcom/airbnb/epoxy/w;->t()V

    .line 533
    .line 534
    .line 535
    iput-object v1, v6, Lcom/apple/android/music/v1;->k:Lcom/airbnb/epoxy/b0;

    .line 536
    .line 537
    new-instance v1, Lya/f;

    .line 538
    .line 539
    invoke-direct {v1, v9, v10}, Lya/f;-><init>(Lya/k;Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 540
    .line 541
    .line 542
    invoke-virtual {v6}, Lcom/airbnb/epoxy/w;->t()V

    .line 543
    .line 544
    .line 545
    iput-object v1, v6, Lcom/apple/android/music/v1;->x:Lcom/airbnb/epoxy/i0;

    .line 546
    .line 547
    invoke-interface {v0, v6}, Lcom/airbnb/epoxy/X;->add(Lcom/airbnb/epoxy/w;)V

    .line 548
    .line 549
    .line 550
    goto/16 :goto_d

    .line 551
    .line 552
    :cond_12
    const/16 p0, 0x1

    .line 553
    .line 554
    if-eqz v6, :cond_17

    .line 555
    .line 556
    invoke-virtual {v10}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 557
    .line 558
    .line 559
    move-result-object v1

    .line 560
    if-eqz v1, :cond_18

    .line 561
    .line 562
    iget-object v1, v9, Lya/k;->a:LXa/b;

    .line 563
    .line 564
    invoke-virtual {v1, v10, v2}, LXa/b;->b(Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/util/Map;)Ljava/util/List;

    .line 565
    .line 566
    .line 567
    move-result-object v1

    .line 568
    new-instance v13, Landroidx/lifecycle/MutableLiveData;

    .line 569
    .line 570
    invoke-direct {v13}, Landroidx/lifecycle/MutableLiveData;-><init>()V

    .line 571
    .line 572
    .line 573
    invoke-virtual {v10}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getImageUrl()Ljava/lang/String;

    .line 574
    .line 575
    .line 576
    move-result-object v2

    .line 577
    if-eqz v2, :cond_13

    .line 578
    .line 579
    filled-new-array {v2}, [Ljava/lang/String;

    .line 580
    .line 581
    .line 582
    move-result-object v2

    .line 583
    invoke-virtual {v13, v2}, Landroidx/lifecycle/MutableLiveData;->setValue(Ljava/lang/Object;)V

    .line 584
    .line 585
    .line 586
    :cond_13
    instance-of v2, v10, Lcom/apple/android/music/mediaapi/models/Album;

    .line 587
    .line 588
    if-eqz v2, :cond_15

    .line 589
    .line 590
    iget-boolean v2, v9, Lya/k;->h:Z

    .line 591
    .line 592
    if-eqz v2, :cond_15

    .line 593
    .line 594
    sget-object v2, Lka/d;->a:Lai/t;

    .line 595
    .line 596
    invoke-virtual {v10}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 597
    .line 598
    .line 599
    move-result-object v2

    .line 600
    if-eqz v2, :cond_14

    .line 601
    .line 602
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getReleaseDate()Ljava/util/Date;

    .line 603
    .line 604
    .line 605
    move-result-object v2

    .line 606
    goto :goto_a

    .line 607
    :cond_14
    move-object v2, v8

    .line 608
    :goto_a
    invoke-static {v2}, Lka/d$a;->f(Ljava/util/Date;)Ljava/lang/String;

    .line 609
    .line 610
    .line 611
    move-result-object v2

    .line 612
    goto :goto_b

    .line 613
    :cond_15
    invoke-virtual {v10}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getSubtitle()Ljava/lang/String;

    .line 614
    .line 615
    .line 616
    move-result-object v2

    .line 617
    :goto_b
    new-instance v3, Lcom/apple/android/music/w1;

    .line 618
    .line 619
    invoke-direct {v3}, Lcom/apple/android/music/w1;-><init>()V

    .line 620
    .line 621
    .line 622
    invoke-virtual {v9, v10}, Lya/k;->a(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/lang/String;

    .line 623
    .line 624
    .line 625
    move-result-object v4

    .line 626
    invoke-virtual {v3, v4}, Lcom/airbnb/epoxy/w;->p(Ljava/lang/CharSequence;)V

    .line 627
    .line 628
    .line 629
    invoke-virtual {v10}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getArtworkBGColor()Ljava/lang/String;

    .line 630
    .line 631
    .line 632
    move-result-object v4

    .line 633
    invoke-virtual {v3}, Lcom/airbnb/epoxy/w;->t()V

    .line 634
    .line 635
    .line 636
    iput-object v4, v3, Lcom/apple/android/music/w1;->M:Ljava/lang/String;

    .line 637
    .line 638
    invoke-virtual {v10}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 639
    .line 640
    .line 641
    move-result v4

    .line 642
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 643
    .line 644
    .line 645
    move-result-object v4

    .line 646
    invoke-virtual {v3}, Lcom/airbnb/epoxy/w;->t()V

    .line 647
    .line 648
    .line 649
    iput-object v4, v3, Lcom/apple/android/music/w1;->W:Ljava/lang/Integer;

    .line 650
    .line 651
    invoke-virtual {v3}, Lcom/airbnb/epoxy/w;->t()V

    .line 652
    .line 653
    .line 654
    iput-object v13, v3, Lcom/apple/android/music/w1;->y:Landroidx/lifecycle/MutableLiveData;

    .line 655
    .line 656
    invoke-virtual {v10}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getImageAspectRatio()F

    .line 657
    .line 658
    .line 659
    move-result v4

    .line 660
    invoke-virtual {v3}, Lcom/airbnb/epoxy/w;->t()V

    .line 661
    .line 662
    .line 663
    iput v4, v3, Lcom/apple/android/music/w1;->X:F

    .line 664
    .line 665
    iget-object v4, v9, Lya/k;->c:Lq8/W2;

    .line 666
    .line 667
    invoke-virtual {v10, v8}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->toCollectionItemView(Landroid/os/Bundle;)Lcom/apple/android/music/model/CollectionItemView;

    .line 668
    .line 669
    .line 670
    move-result-object v5

    .line 671
    invoke-virtual {v4, v5}, Lq8/W2;->b(Lcom/apple/android/music/model/ContentTypeAware;)I

    .line 672
    .line 673
    .line 674
    move-result v4

    .line 675
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 676
    .line 677
    .line 678
    move-result-object v4

    .line 679
    invoke-virtual {v3}, Lcom/airbnb/epoxy/w;->t()V

    .line 680
    .line 681
    .line 682
    iput-object v4, v3, Lcom/apple/android/music/w1;->Q:Ljava/lang/Integer;

    .line 683
    .line 684
    invoke-static {v10}, Lcom/apple/android/music/i0;->a(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Lcom/apple/android/music/i0;

    .line 685
    .line 686
    .line 687
    move-result-object v4

    .line 688
    invoke-virtual {v3}, Lcom/airbnb/epoxy/w;->t()V

    .line 689
    .line 690
    .line 691
    iput-object v4, v3, Lcom/apple/android/music/w1;->T:Lcom/apple/android/music/i0;

    .line 692
    .line 693
    invoke-static {v10}, Lcom/apple/android/music/collection/mediaapi/viewmodel/UtilsKt;->a(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/lang/String;

    .line 694
    .line 695
    .line 696
    move-result-object v4

    .line 697
    invoke-virtual {v3}, Lcom/airbnb/epoxy/w;->t()V

    .line 698
    .line 699
    .line 700
    iput-object v4, v3, Lcom/apple/android/music/w1;->H:Ljava/lang/String;

    .line 701
    .line 702
    invoke-virtual {v10}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getUniversalCloudLibraryId()Ljava/lang/String;

    .line 703
    .line 704
    .line 705
    move-result-object v4

    .line 706
    if-eqz v4, :cond_16

    .line 707
    .line 708
    move/from16 v4, p0

    .line 709
    .line 710
    goto :goto_c

    .line 711
    :cond_16
    move v4, v7

    .line 712
    :goto_c
    invoke-virtual {v3}, Lcom/airbnb/epoxy/w;->t()V

    .line 713
    .line 714
    .line 715
    iput-boolean v4, v3, Lcom/apple/android/music/w1;->L:Z

    .line 716
    .line 717
    invoke-virtual {v10}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 718
    .line 719
    .line 720
    move-result-object v4

    .line 721
    invoke-virtual {v3}, Lcom/airbnb/epoxy/w;->t()V

    .line 722
    .line 723
    .line 724
    iput-object v4, v3, Lcom/apple/android/music/w1;->U:Ljava/lang/String;

    .line 725
    .line 726
    invoke-virtual {v10}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->isExplicit()Z

    .line 727
    .line 728
    .line 729
    move-result v4

    .line 730
    invoke-virtual {v3}, Lcom/airbnb/epoxy/w;->t()V

    .line 731
    .line 732
    .line 733
    iput-boolean v4, v3, Lcom/apple/android/music/w1;->Z:Z

    .line 734
    .line 735
    invoke-static {v10}, Lcom/apple/android/music/collection/mediaapi/controller/b$c;->g(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z

    .line 736
    .line 737
    .line 738
    move-result v4

    .line 739
    invoke-virtual {v3}, Lcom/airbnb/epoxy/w;->t()V

    .line 740
    .line 741
    .line 742
    iput-boolean v4, v3, Lcom/apple/android/music/w1;->Y:Z

    .line 743
    .line 744
    invoke-virtual {v3}, Lcom/airbnb/epoxy/w;->t()V

    .line 745
    .line 746
    .line 747
    iput-object v2, v3, Lcom/apple/android/music/w1;->V:Ljava/lang/String;

    .line 748
    .line 749
    invoke-virtual {v3}, Lcom/airbnb/epoxy/w;->t()V

    .line 750
    .line 751
    .line 752
    iput-object v1, v3, Lcom/apple/android/music/w1;->a0:Ljava/util/List;

    .line 753
    .line 754
    new-instance v8, Lya/i;

    .line 755
    .line 756
    invoke-direct/range {v8 .. v13}, Lya/i;-><init>(Lya/k;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/common/t0;Ljava/lang/String;Landroidx/lifecycle/MutableLiveData;)V

    .line 757
    .line 758
    .line 759
    invoke-virtual {v3}, Lcom/airbnb/epoxy/w;->t()V

    .line 760
    .line 761
    .line 762
    iput-object v8, v3, Lcom/apple/android/music/w1;->k:Lcom/airbnb/epoxy/b0;

    .line 763
    .line 764
    new-instance v1, Lya/j;

    .line 765
    .line 766
    invoke-direct {v1, v9, v10}, Lya/j;-><init>(Lya/k;Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 767
    .line 768
    .line 769
    invoke-virtual {v3}, Lcom/airbnb/epoxy/w;->t()V

    .line 770
    .line 771
    .line 772
    iput-object v1, v3, Lcom/apple/android/music/w1;->x:Lcom/airbnb/epoxy/i0;

    .line 773
    .line 774
    invoke-interface {v0, v3}, Lcom/airbnb/epoxy/X;->add(Lcom/airbnb/epoxy/w;)V

    .line 775
    .line 776
    .line 777
    goto :goto_d

    .line 778
    :cond_17
    move/from16 v7, p0

    .line 779
    .line 780
    :cond_18
    :goto_d
    xor-int/lit8 v0, v7, 0x1

    .line 781
    .line 782
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 783
    .line 784
    .line 785
    move-result-object v0

    .line 786
    return-object v0

    .line 787
    :pswitch_0
    move-object v6, v2

    .line 788
    check-cast v6, LV0/v;

    .line 789
    .line 790
    check-cast v1, LV0/v;

    .line 791
    .line 792
    move-object/from16 v7, p1

    .line 793
    .line 794
    check-cast v7, LX0/c;

    .line 795
    .line 796
    const-string v0, "$this$drawWithContent"

    .line 797
    .line 798
    invoke-static {v7, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 799
    .line 800
    .line 801
    move-object v0, v5

    .line 802
    check-cast v0, Lkotlin/Pair;

    .line 803
    .line 804
    invoke-virtual {v0}, Lkotlin/Pair;->getFirst()Ljava/lang/Object;

    .line 805
    .line 806
    .line 807
    move-result-object v2

    .line 808
    check-cast v2, Ljava/lang/Number;

    .line 809
    .line 810
    invoke-virtual {v2}, Ljava/lang/Number;->floatValue()F

    .line 811
    .line 812
    .line 813
    move-result v2

    .line 814
    const v5, 0x3dcccccd    # 0.1f

    .line 815
    .line 816
    .line 817
    mul-float/2addr v2, v5

    .line 818
    invoke-interface {v7}, LX0/e;->E1()LX0/a$b;

    .line 819
    .line 820
    .line 821
    move-result-object v5

    .line 822
    iget-object v5, v5, LX0/a$b;->a:LX0/b;

    .line 823
    .line 824
    const/4 v13, 0x0

    .line 825
    invoke-virtual {v5, v2, v13}, LX0/b;->a(FF)V

    .line 826
    .line 827
    .line 828
    const/4 v10, 0x0

    .line 829
    const/16 v11, 0xe

    .line 830
    .line 831
    const/16 v12, 0x3e

    .line 832
    .line 833
    const/high16 v15, -0x80000000

    .line 834
    .line 835
    move-object v5, v7

    .line 836
    const/4 v7, 0x0

    .line 837
    const-wide/16 v8, 0x0

    .line 838
    .line 839
    :try_start_0
    invoke-static/range {v5 .. v12}, LX0/e;->M1(LX0/e;LV0/v;FJLX0/i;II)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 840
    .line 841
    .line 842
    move-object v7, v5

    .line 843
    invoke-interface {v7}, LX0/e;->E1()LX0/a$b;

    .line 844
    .line 845
    .line 846
    move-result-object v5

    .line 847
    iget-object v5, v5, LX0/a$b;->a:LX0/b;

    .line 848
    .line 849
    neg-float v2, v2

    .line 850
    invoke-virtual {v5, v2, v15}, LX0/b;->a(FF)V

    .line 851
    .line 852
    .line 853
    invoke-virtual {v0}, Lkotlin/Pair;->getFirst()Ljava/lang/Object;

    .line 854
    .line 855
    .line 856
    move-result-object v0

    .line 857
    check-cast v0, Ljava/lang/Number;

    .line 858
    .line 859
    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    .line 860
    .line 861
    .line 862
    move-result v0

    .line 863
    const v2, -0x42333333    # -0.1f

    .line 864
    .line 865
    .line 866
    mul-float/2addr v2, v0

    .line 867
    invoke-interface {v7}, LX0/e;->E1()LX0/a$b;

    .line 868
    .line 869
    .line 870
    move-result-object v0

    .line 871
    iget-object v0, v0, LX0/a$b;->a:LX0/b;

    .line 872
    .line 873
    invoke-virtual {v0, v2, v13}, LX0/b;->a(FF)V

    .line 874
    .line 875
    .line 876
    const/4 v12, 0x0

    .line 877
    const/16 v13, 0xe

    .line 878
    .line 879
    const/16 v14, 0x3e

    .line 880
    .line 881
    const/4 v9, 0x0

    .line 882
    const-wide/16 v10, 0x0

    .line 883
    .line 884
    move-object v8, v1

    .line 885
    :try_start_1
    invoke-static/range {v7 .. v14}, LX0/e;->M1(LX0/e;LV0/v;FJLX0/i;II)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 886
    .line 887
    .line 888
    invoke-interface {v7}, LX0/e;->E1()LX0/a$b;

    .line 889
    .line 890
    .line 891
    move-result-object v0

    .line 892
    iget-object v0, v0, LX0/a$b;->a:LX0/b;

    .line 893
    .line 894
    neg-float v1, v2

    .line 895
    invoke-virtual {v0, v1, v15}, LX0/b;->a(FF)V

    .line 896
    .line 897
    .line 898
    const/4 v12, 0x0

    .line 899
    const/4 v13, 0x0

    .line 900
    move-object v8, v4

    .line 901
    check-cast v8, LV0/v;

    .line 902
    .line 903
    const/4 v9, 0x0

    .line 904
    const-wide/16 v10, 0x0

    .line 905
    .line 906
    const/16 v14, 0x7e

    .line 907
    .line 908
    invoke-static/range {v7 .. v14}, LX0/e;->M1(LX0/e;LV0/v;FJLX0/i;II)V

    .line 909
    .line 910
    .line 911
    const/16 v13, 0xe

    .line 912
    .line 913
    move-object v8, v3

    .line 914
    check-cast v8, LV0/v;

    .line 915
    .line 916
    const/16 v14, 0x3e

    .line 917
    .line 918
    invoke-static/range {v7 .. v14}, LX0/e;->M1(LX0/e;LV0/v;FJLX0/i;II)V

    .line 919
    .line 920
    .line 921
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 922
    .line 923
    return-object v0

    .line 924
    :catchall_0
    move-exception v0

    .line 925
    invoke-interface {v7}, LX0/e;->E1()LX0/a$b;

    .line 926
    .line 927
    .line 928
    move-result-object v1

    .line 929
    iget-object v1, v1, LX0/a$b;->a:LX0/b;

    .line 930
    .line 931
    neg-float v2, v2

    .line 932
    invoke-virtual {v1, v2, v15}, LX0/b;->a(FF)V

    .line 933
    .line 934
    .line 935
    throw v0

    .line 936
    :catchall_1
    move-exception v0

    .line 937
    move-object v7, v5

    .line 938
    invoke-interface {v7}, LX0/e;->E1()LX0/a$b;

    .line 939
    .line 940
    .line 941
    move-result-object v1

    .line 942
    iget-object v1, v1, LX0/a$b;->a:LX0/b;

    .line 943
    .line 944
    neg-float v2, v2

    .line 945
    invoke-virtual {v1, v2, v15}, LX0/b;->a(FF)V

    .line 946
    .line 947
    .line 948
    throw v0

    .line 949
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
