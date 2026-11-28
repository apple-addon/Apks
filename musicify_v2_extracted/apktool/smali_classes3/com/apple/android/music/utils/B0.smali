.class public final Lcom/apple/android/music/utils/B0;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/utils/B0$a;
    }
.end annotation


# static fields
.field public static final a:Lgk/r;

.field public static final b:Lgk/r;

.field public static final c:Lgk/r;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LCk/J;

    .line 2
    .line 3
    const/4 v1, 0x7

    .line 4
    invoke-direct {v0, v1}, LCk/J;-><init>(I)V

    .line 5
    .line 6
    .line 7
    invoke-static {v0}, Lgk/s;->a(Loi/l;)Lgk/r;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    sput-object v0, Lcom/apple/android/music/utils/B0;->a:Lgk/r;

    .line 12
    .line 13
    new-instance v0, LSb/A2;

    .line 14
    .line 15
    const/4 v1, 0x6

    .line 16
    invoke-direct {v0, v1}, LSb/A2;-><init>(I)V

    .line 17
    .line 18
    .line 19
    invoke-static {v0}, Lgk/s;->a(Loi/l;)Lgk/r;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    sput-object v0, Lcom/apple/android/music/utils/B0;->b:Lgk/r;

    .line 24
    .line 25
    new-instance v0, LE7/b;

    .line 26
    .line 27
    const/4 v1, 0x4

    .line 28
    invoke-direct {v0, v1}, LE7/b;-><init>(I)V

    .line 29
    .line 30
    .line 31
    invoke-static {v0}, Lgk/s;->a(Loi/l;)Lgk/r;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    sput-object v0, Lcom/apple/android/music/utils/B0;->c:Lgk/r;

    .line 36
    .line 37
    return-void
.end method

.method public static final a(Lcom/apple/android/music/model/CollectionItemView;)Ljava/lang/String;
    .locals 7

    .line 1
    const-string v0, "item"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lgk/z;

    .line 7
    .line 8
    invoke-direct {v0}, Lgk/z;-><init>()V

    .line 9
    .line 10
    .line 11
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getCaption()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    if-eqz v1, :cond_0

    .line 16
    .line 17
    const-string v2, "caption"

    .line 18
    .line 19
    invoke-static {v0, v2, v1}, LE1/M;->q(Lgk/z;Ljava/lang/String;Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    :cond_0
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 23
    .line 24
    .line 25
    move-result v1

    .line 26
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    invoke-static {v1}, Lgk/m;->b(Ljava/lang/Number;)Lgk/B;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    const-string v2, "contentType"

    .line 35
    .line 36
    invoke-virtual {v0, v1, v2}, Lgk/z;->b(Lgk/l;Ljava/lang/String;)Lgk/l;

    .line 37
    .line 38
    .line 39
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    if-eqz v1, :cond_1

    .line 44
    .line 45
    const-string v2, "id"

    .line 46
    .line 47
    invoke-static {v0, v2, v1}, LE1/M;->q(Lgk/z;Ljava/lang/String;Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    :cond_1
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getImageAspectRatio()F

    .line 51
    .line 52
    .line 53
    move-result v1

    .line 54
    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 55
    .line 56
    .line 57
    move-result-object v1

    .line 58
    invoke-static {v1}, Lgk/m;->b(Ljava/lang/Number;)Lgk/B;

    .line 59
    .line 60
    .line 61
    move-result-object v1

    .line 62
    const-string v2, "imageAspectRatio"

    .line 63
    .line 64
    invoke-virtual {v0, v1, v2}, Lgk/z;->b(Lgk/l;Ljava/lang/String;)Lgk/l;

    .line 65
    .line 66
    .line 67
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getImageUrl()Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object v1

    .line 71
    if-eqz v1, :cond_2

    .line 72
    .line 73
    const-string v2, "imageUrl"

    .line 74
    .line 75
    invoke-static {v0, v2, v1}, LE1/M;->q(Lgk/z;Ljava/lang/String;Ljava/lang/String;)V

    .line 76
    .line 77
    .line 78
    :cond_2
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getImageUrlCacheKey()Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object v1

    .line 82
    if-eqz v1, :cond_3

    .line 83
    .line 84
    const-string v2, "imageUrlCacheKey"

    .line 85
    .line 86
    invoke-static {v0, v2, v1}, LE1/M;->q(Lgk/z;Ljava/lang/String;Ljava/lang/String;)V

    .line 87
    .line 88
    .line 89
    :cond_3
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getSecondaryImageUrl()Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    move-result-object v1

    .line 93
    if-eqz v1, :cond_4

    .line 94
    .line 95
    const-string v2, "secondaryImageUrl"

    .line 96
    .line 97
    invoke-static {v0, v2, v1}, LE1/M;->q(Lgk/z;Ljava/lang/String;Ljava/lang/String;)V

    .line 98
    .line 99
    .line 100
    :cond_4
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getImageUrls()[Ljava/lang/String;

    .line 101
    .line 102
    .line 103
    move-result-object v1

    .line 104
    const/4 v2, 0x0

    .line 105
    if-eqz v1, :cond_6

    .line 106
    .line 107
    new-instance v3, Ljava/util/ArrayList;

    .line 108
    .line 109
    array-length v4, v1

    .line 110
    invoke-direct {v3, v4}, Ljava/util/ArrayList;-><init>(I)V

    .line 111
    .line 112
    .line 113
    array-length v4, v1

    .line 114
    move v5, v2

    .line 115
    :goto_0
    if-ge v5, v4, :cond_5

    .line 116
    .line 117
    aget-object v6, v1, v5

    .line 118
    .line 119
    invoke-static {v6}, Lgk/m;->c(Ljava/lang/String;)Lgk/B;

    .line 120
    .line 121
    .line 122
    move-result-object v6

    .line 123
    invoke-virtual {v3, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 124
    .line 125
    .line 126
    add-int/lit8 v5, v5, 0x1

    .line 127
    .line 128
    goto :goto_0

    .line 129
    :cond_5
    new-instance v1, Lgk/d;

    .line 130
    .line 131
    invoke-direct {v1, v3}, Lgk/d;-><init>(Ljava/util/List;)V

    .line 132
    .line 133
    .line 134
    const-string v3, "imageUrls"

    .line 135
    .line 136
    invoke-virtual {v0, v1, v3}, Lgk/z;->b(Lgk/l;Ljava/lang/String;)Lgk/l;

    .line 137
    .line 138
    .line 139
    :cond_6
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getPosition()I

    .line 140
    .line 141
    .line 142
    move-result v1

    .line 143
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 144
    .line 145
    .line 146
    move-result-object v1

    .line 147
    invoke-static {v1}, Lgk/m;->b(Ljava/lang/Number;)Lgk/B;

    .line 148
    .line 149
    .line 150
    move-result-object v1

    .line 151
    const-string v3, "position"

    .line 152
    .line 153
    invoke-virtual {v0, v1, v3}, Lgk/z;->b(Lgk/l;Ljava/lang/String;)Lgk/l;

    .line 154
    .line 155
    .line 156
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getPositionInPlaylist()I

    .line 157
    .line 158
    .line 159
    move-result v1

    .line 160
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 161
    .line 162
    .line 163
    move-result-object v1

    .line 164
    invoke-static {v1}, Lgk/m;->b(Ljava/lang/Number;)Lgk/B;

    .line 165
    .line 166
    .line 167
    move-result-object v1

    .line 168
    const-string v3, "positionInPlaylist"

    .line 169
    .line 170
    invoke-virtual {v0, v1, v3}, Lgk/z;->b(Lgk/l;Ljava/lang/String;)Lgk/l;

    .line 171
    .line 172
    .line 173
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getPlaylistItemPersistentId()J

    .line 174
    .line 175
    .line 176
    move-result-wide v3

    .line 177
    invoke-static {v3, v4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 178
    .line 179
    .line 180
    move-result-object v1

    .line 181
    invoke-static {v1}, Lgk/m;->b(Ljava/lang/Number;)Lgk/B;

    .line 182
    .line 183
    .line 184
    move-result-object v1

    .line 185
    const-string v3, "playlistItemPersistentId"

    .line 186
    .line 187
    invoke-virtual {v0, v1, v3}, Lgk/z;->b(Lgk/l;Ljava/lang/String;)Lgk/l;

    .line 188
    .line 189
    .line 190
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getShortUrl()Ljava/lang/String;

    .line 191
    .line 192
    .line 193
    move-result-object v1

    .line 194
    if-eqz v1, :cond_7

    .line 195
    .line 196
    const-string v3, "shortUrl"

    .line 197
    .line 198
    invoke-static {v0, v3, v1}, LE1/M;->q(Lgk/z;Ljava/lang/String;Ljava/lang/String;)V

    .line 199
    .line 200
    .line 201
    :cond_7
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getTitle()Ljava/lang/String;

    .line 202
    .line 203
    .line 204
    move-result-object v1

    .line 205
    if-eqz v1, :cond_8

    .line 206
    .line 207
    const-string v3, "title"

    .line 208
    .line 209
    invoke-static {v0, v3, v1}, LE1/M;->q(Lgk/z;Ljava/lang/String;Ljava/lang/String;)V

    .line 210
    .line 211
    .line 212
    :cond_8
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getSubTitle()Ljava/lang/String;

    .line 213
    .line 214
    .line 215
    move-result-object v1

    .line 216
    if-eqz v1, :cond_9

    .line 217
    .line 218
    const-string v3, "subTitle"

    .line 219
    .line 220
    invoke-static {v0, v3, v1}, LE1/M;->q(Lgk/z;Ljava/lang/String;Ljava/lang/String;)V

    .line 221
    .line 222
    .line 223
    :cond_9
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getSecondarySubTitle()Ljava/lang/String;

    .line 224
    .line 225
    .line 226
    move-result-object v1

    .line 227
    if-eqz v1, :cond_a

    .line 228
    .line 229
    const-string v3, "secondarySubTitle"

    .line 230
    .line 231
    invoke-static {v0, v3, v1}, LE1/M;->q(Lgk/z;Ljava/lang/String;Ljava/lang/String;)V

    .line 232
    .line 233
    .line 234
    :cond_a
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getStationProviderName()Ljava/lang/String;

    .line 235
    .line 236
    .line 237
    move-result-object v1

    .line 238
    if-eqz v1, :cond_b

    .line 239
    .line 240
    const-string v3, "stationProviderName"

    .line 241
    .line 242
    invoke-static {v0, v3, v1}, LE1/M;->q(Lgk/z;Ljava/lang/String;Ljava/lang/String;)V

    .line 243
    .line 244
    .line 245
    :cond_b
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getDescription()Ljava/lang/String;

    .line 246
    .line 247
    .line 248
    move-result-object v1

    .line 249
    if-eqz v1, :cond_c

    .line 250
    .line 251
    const-string v3, "description"

    .line 252
    .line 253
    invoke-static {v0, v3, v1}, LE1/M;->q(Lgk/z;Ljava/lang/String;Ljava/lang/String;)V

    .line 254
    .line 255
    .line 256
    :cond_c
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getUrl()Ljava/lang/String;

    .line 257
    .line 258
    .line 259
    move-result-object v1

    .line 260
    if-eqz v1, :cond_d

    .line 261
    .line 262
    const-string v3, "url"

    .line 263
    .line 264
    invoke-static {v0, v3, v1}, LE1/M;->q(Lgk/z;Ljava/lang/String;Ljava/lang/String;)V

    .line 265
    .line 266
    .line 267
    :cond_d
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->isDownloaded()Z

    .line 268
    .line 269
    .line 270
    move-result v1

    .line 271
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 272
    .line 273
    .line 274
    move-result-object v1

    .line 275
    const-string v3, "downloaded"

    .line 276
    .line 277
    invoke-static {v0, v3, v1}, LE1/M;->p(Lgk/z;Ljava/lang/String;Ljava/lang/Boolean;)V

    .line 278
    .line 279
    .line 280
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getLabel()Ljava/lang/String;

    .line 281
    .line 282
    .line 283
    move-result-object v1

    .line 284
    if-eqz v1, :cond_e

    .line 285
    .line 286
    const-string v3, "label"

    .line 287
    .line 288
    invoke-static {v0, v3, v1}, LE1/M;->q(Lgk/z;Ljava/lang/String;Ljava/lang/String;)V

    .line 289
    .line 290
    .line 291
    :cond_e
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->isExplicit()Z

    .line 292
    .line 293
    .line 294
    move-result v1

    .line 295
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 296
    .line 297
    .line 298
    move-result-object v1

    .line 299
    const-string v3, "explicit"

    .line 300
    .line 301
    invoke-static {v0, v3, v1}, LE1/M;->p(Lgk/z;Ljava/lang/String;Ljava/lang/Boolean;)V

    .line 302
    .line 303
    .line 304
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->isPlayableContent()Z

    .line 305
    .line 306
    .line 307
    move-result v1

    .line 308
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 309
    .line 310
    .line 311
    move-result-object v1

    .line 312
    const-string v3, "playableContent"

    .line 313
    .line 314
    invoke-static {v0, v3, v1}, LE1/M;->p(Lgk/z;Ljava/lang/String;Ljava/lang/Boolean;)V

    .line 315
    .line 316
    .line 317
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->isInLibrary()Z

    .line 318
    .line 319
    .line 320
    move-result v1

    .line 321
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 322
    .line 323
    .line 324
    move-result-object v1

    .line 325
    const-string v3, "inLibrary"

    .line 326
    .line 327
    invoke-static {v0, v3, v1}, LE1/M;->p(Lgk/z;Ljava/lang/String;Ljava/lang/Boolean;)V

    .line 328
    .line 329
    .line 330
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getLibraryContainerState()I

    .line 331
    .line 332
    .line 333
    move-result v1

    .line 334
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 335
    .line 336
    .line 337
    move-result-object v1

    .line 338
    invoke-static {v1}, Lgk/m;->b(Ljava/lang/Number;)Lgk/B;

    .line 339
    .line 340
    .line 341
    move-result-object v1

    .line 342
    const-string v3, "libraryContainerState"

    .line 343
    .line 344
    invoke-virtual {v0, v1, v3}, Lgk/z;->b(Lgk/l;Ljava/lang/String;)Lgk/l;

    .line 345
    .line 346
    .line 347
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getPersistentId()J

    .line 348
    .line 349
    .line 350
    move-result-wide v3

    .line 351
    invoke-static {v3, v4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 352
    .line 353
    .line 354
    move-result-object v1

    .line 355
    invoke-static {v1}, Lgk/m;->b(Ljava/lang/Number;)Lgk/B;

    .line 356
    .line 357
    .line 358
    move-result-object v1

    .line 359
    const-string v3, "persistentId"

    .line 360
    .line 361
    invoke-virtual {v0, v1, v3}, Lgk/z;->b(Lgk/l;Ljava/lang/String;)Lgk/l;

    .line 362
    .line 363
    .line 364
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getCollectionPersistentId()J

    .line 365
    .line 366
    .line 367
    move-result-wide v3

    .line 368
    invoke-static {v3, v4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 369
    .line 370
    .line 371
    move-result-object v1

    .line 372
    invoke-static {v1}, Lgk/m;->b(Ljava/lang/Number;)Lgk/B;

    .line 373
    .line 374
    .line 375
    move-result-object v1

    .line 376
    const-string v3, "collectionPersistentId"

    .line 377
    .line 378
    invoke-virtual {v0, v1, v3}, Lgk/z;->b(Lgk/l;Ljava/lang/String;)Lgk/l;

    .line 379
    .line 380
    .line 381
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getLikeState()I

    .line 382
    .line 383
    .line 384
    move-result v1

    .line 385
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 386
    .line 387
    .line 388
    move-result-object v1

    .line 389
    invoke-static {v1}, Lgk/m;->b(Ljava/lang/Number;)Lgk/B;

    .line 390
    .line 391
    .line 392
    move-result-object v1

    .line 393
    const-string v3, "likeState"

    .line 394
    .line 395
    invoke-virtual {v0, v1, v3}, Lgk/z;->b(Lgk/l;Ljava/lang/String;)Lgk/l;

    .line 396
    .line 397
    .line 398
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getProgress()F

    .line 399
    .line 400
    .line 401
    move-result v1

    .line 402
    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 403
    .line 404
    .line 405
    move-result-object v1

    .line 406
    invoke-static {v1}, Lgk/m;->b(Ljava/lang/Number;)Lgk/B;

    .line 407
    .line 408
    .line 409
    move-result-object v1

    .line 410
    const-string v3, "progress"

    .line 411
    .line 412
    invoke-virtual {v0, v1, v3}, Lgk/z;->b(Lgk/l;Ljava/lang/String;)Lgk/l;

    .line 413
    .line 414
    .line 415
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getRoomUrl()Ljava/lang/String;

    .line 416
    .line 417
    .line 418
    move-result-object v1

    .line 419
    if-eqz v1, :cond_f

    .line 420
    .line 421
    const-string v3, "roomUrl"

    .line 422
    .line 423
    invoke-static {v0, v3, v1}, LE1/M;->q(Lgk/z;Ljava/lang/String;Ljava/lang/String;)V

    .line 424
    .line 425
    .line 426
    :cond_f
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getShortDescription()Ljava/lang/String;

    .line 427
    .line 428
    .line 429
    move-result-object v1

    .line 430
    if-eqz v1, :cond_10

    .line 431
    .line 432
    const-string v3, "shortDescription"

    .line 433
    .line 434
    invoke-static {v0, v3, v1}, LE1/M;->q(Lgk/z;Ljava/lang/String;Ljava/lang/String;)V

    .line 435
    .line 436
    .line 437
    :cond_10
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->isFollowing()Z

    .line 438
    .line 439
    .line 440
    move-result v1

    .line 441
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 442
    .line 443
    .line 444
    move-result-object v1

    .line 445
    const-string v3, "following"

    .line 446
    .line 447
    invoke-static {v0, v3, v1}, LE1/M;->p(Lgk/z;Ljava/lang/String;Ljava/lang/Boolean;)V

    .line 448
    .line 449
    .line 450
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->isLoading()Z

    .line 451
    .line 452
    .line 453
    move-result v1

    .line 454
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 455
    .line 456
    .line 457
    move-result-object v1

    .line 458
    const-string v3, "loading"

    .line 459
    .line 460
    invoke-static {v0, v3, v1}, LE1/M;->p(Lgk/z;Ljava/lang/String;Ljava/lang/Boolean;)V

    .line 461
    .line 462
    .line 463
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->isAvailable()Z

    .line 464
    .line 465
    .line 466
    move-result v1

    .line 467
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 468
    .line 469
    .line 470
    move-result-object v1

    .line 471
    const-string v3, "available"

    .line 472
    .line 473
    invoke-static {v0, v3, v1}, LE1/M;->p(Lgk/z;Ljava/lang/String;Ljava/lang/Boolean;)V

    .line 474
    .line 475
    .line 476
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->isFolder()Z

    .line 477
    .line 478
    .line 479
    move-result v1

    .line 480
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 481
    .line 482
    .line 483
    move-result-object v1

    .line 484
    const-string v3, "folder"

    .line 485
    .line 486
    invoke-static {v0, v3, v1}, LE1/M;->p(Lgk/z;Ljava/lang/String;Ljava/lang/Boolean;)V

    .line 487
    .line 488
    .line 489
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getParentPersistentId()J

    .line 490
    .line 491
    .line 492
    move-result-wide v3

    .line 493
    invoke-static {v3, v4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 494
    .line 495
    .line 496
    move-result-object v1

    .line 497
    invoke-static {v1}, Lgk/m;->b(Ljava/lang/Number;)Lgk/B;

    .line 498
    .line 499
    .line 500
    move-result-object v1

    .line 501
    const-string v3, "parentPersistentId"

    .line 502
    .line 503
    invoke-virtual {v0, v1, v3}, Lgk/z;->b(Lgk/l;Ljava/lang/String;)Lgk/l;

    .line 504
    .line 505
    .line 506
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->isLinkExternal()Z

    .line 507
    .line 508
    .line 509
    move-result v1

    .line 510
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 511
    .line 512
    .line 513
    move-result-object v1

    .line 514
    const-string v3, "linkExternal"

    .line 515
    .line 516
    invoke-static {v0, v3, v1}, LE1/M;->p(Lgk/z;Ljava/lang/String;Ljava/lang/Boolean;)V

    .line 517
    .line 518
    .line 519
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->isSmart()Z

    .line 520
    .line 521
    .line 522
    move-result v1

    .line 523
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 524
    .line 525
    .line 526
    move-result-object v1

    .line 527
    const-string v3, "smart"

    .line 528
    .line 529
    invoke-static {v0, v3, v1}, LE1/M;->p(Lgk/z;Ljava/lang/String;Ljava/lang/Boolean;)V

    .line 530
    .line 531
    .line 532
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getRecommendationId()Ljava/lang/String;

    .line 533
    .line 534
    .line 535
    move-result-object v1

    .line 536
    if-eqz v1, :cond_11

    .line 537
    .line 538
    const-string v3, "recommendationId"

    .line 539
    .line 540
    invoke-static {v0, v3, v1}, LE1/M;->q(Lgk/z;Ljava/lang/String;Ljava/lang/String;)V

    .line 541
    .line 542
    .line 543
    :cond_11
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->isCompact()Z

    .line 544
    .line 545
    .line 546
    move-result v1

    .line 547
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 548
    .line 549
    .line 550
    move-result-object v1

    .line 551
    const-string v3, "compact"

    .line 552
    .line 553
    invoke-static {v0, v3, v1}, LE1/M;->p(Lgk/z;Ljava/lang/String;Ljava/lang/Boolean;)V

    .line 554
    .line 555
    .line 556
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->isSmartGenius()Z

    .line 557
    .line 558
    .line 559
    move-result v1

    .line 560
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 561
    .line 562
    .line 563
    move-result-object v1

    .line 564
    const-string v3, "smartGenius"

    .line 565
    .line 566
    invoke-static {v0, v3, v1}, LE1/M;->p(Lgk/z;Ljava/lang/String;Ljava/lang/Boolean;)V

    .line 567
    .line 568
    .line 569
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->isDividerVisible()Z

    .line 570
    .line 571
    .line 572
    move-result v1

    .line 573
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 574
    .line 575
    .line 576
    move-result-object v1

    .line 577
    const-string v3, "dividerVisible"

    .line 578
    .line 579
    invoke-static {v0, v3, v1}, LE1/M;->p(Lgk/z;Ljava/lang/String;Ljava/lang/Boolean;)V

    .line 580
    .line 581
    .line 582
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->isPopular()Z

    .line 583
    .line 584
    .line 585
    move-result v1

    .line 586
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 587
    .line 588
    .line 589
    move-result-object v1

    .line 590
    const-string v3, "popular"

    .line 591
    .line 592
    invoke-static {v0, v3, v1}, LE1/M;->p(Lgk/z;Ljava/lang/String;Ljava/lang/Boolean;)V

    .line 593
    .line 594
    .line 595
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getPopularity()F

    .line 596
    .line 597
    .line 598
    move-result v1

    .line 599
    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 600
    .line 601
    .line 602
    move-result-object v1

    .line 603
    invoke-static {v1}, Lgk/m;->b(Ljava/lang/Number;)Lgk/B;

    .line 604
    .line 605
    .line 606
    move-result-object v1

    .line 607
    const-string v3, "popularity"

    .line 608
    .line 609
    invoke-virtual {v0, v1, v3}, Lgk/z;->b(Lgk/l;Ljava/lang/String;)Lgk/l;

    .line 610
    .line 611
    .line 612
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getWorkName()Ljava/lang/String;

    .line 613
    .line 614
    .line 615
    move-result-object v1

    .line 616
    if-eqz v1, :cond_12

    .line 617
    .line 618
    const-string v3, "workName"

    .line 619
    .line 620
    invoke-static {v0, v3, v1}, LE1/M;->q(Lgk/z;Ljava/lang/String;Ljava/lang/String;)V

    .line 621
    .line 622
    .line 623
    :cond_12
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getMovementName()Ljava/lang/String;

    .line 624
    .line 625
    .line 626
    move-result-object v1

    .line 627
    if-eqz v1, :cond_13

    .line 628
    .line 629
    const-string v3, "movementName"

    .line 630
    .line 631
    invoke-static {v0, v3, v1}, LE1/M;->q(Lgk/z;Ljava/lang/String;Ljava/lang/String;)V

    .line 632
    .line 633
    .line 634
    :cond_13
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getPieceId()Ljava/lang/String;

    .line 635
    .line 636
    .line 637
    move-result-object v1

    .line 638
    if-eqz v1, :cond_14

    .line 639
    .line 640
    const-string v3, "pieceId"

    .line 641
    .line 642
    invoke-static {v0, v3, v1}, LE1/M;->q(Lgk/z;Ljava/lang/String;Ljava/lang/String;)V

    .line 643
    .line 644
    .line 645
    :cond_14
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getShowWorkAsDisplayName()I

    .line 646
    .line 647
    .line 648
    move-result v1

    .line 649
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 650
    .line 651
    .line 652
    move-result-object v1

    .line 653
    invoke-static {v1}, Lgk/m;->b(Ljava/lang/Number;)Lgk/B;

    .line 654
    .line 655
    .line 656
    move-result-object v1

    .line 657
    const-string v3, "showWorkAsDisplayName"

    .line 658
    .line 659
    invoke-virtual {v0, v1, v3}, Lgk/z;->b(Lgk/l;Ljava/lang/String;)Lgk/l;

    .line 660
    .line 661
    .line 662
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->isImpressionEnabled()Z

    .line 663
    .line 664
    .line 665
    move-result v1

    .line 666
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 667
    .line 668
    .line 669
    move-result-object v1

    .line 670
    const-string v3, "impressionEnabled"

    .line 671
    .line 672
    invoke-static {v0, v3, v1}, LE1/M;->p(Lgk/z;Ljava/lang/String;Ljava/lang/Boolean;)V

    .line 673
    .line 674
    .line 675
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getKind()I

    .line 676
    .line 677
    .line 678
    move-result v1

    .line 679
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 680
    .line 681
    .line 682
    move-result-object v1

    .line 683
    invoke-static {v1}, Lgk/m;->b(Ljava/lang/Number;)Lgk/B;

    .line 684
    .line 685
    .line 686
    move-result-object v1

    .line 687
    const-string v3, "kind"

    .line 688
    .line 689
    invoke-virtual {v0, v1, v3}, Lgk/z;->b(Lgk/l;Ljava/lang/String;)Lgk/l;

    .line 690
    .line 691
    .line 692
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getWorkArtistName()Ljava/lang/String;

    .line 693
    .line 694
    .line 695
    move-result-object v1

    .line 696
    if-eqz v1, :cond_15

    .line 697
    .line 698
    const-string v3, "workArtistName"

    .line 699
    .line 700
    invoke-static {v0, v3, v1}, LE1/M;->q(Lgk/z;Ljava/lang/String;Ljava/lang/String;)V

    .line 701
    .line 702
    .line 703
    :cond_15
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getMovementNumber()I

    .line 704
    .line 705
    .line 706
    move-result v1

    .line 707
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 708
    .line 709
    .line 710
    move-result-object v1

    .line 711
    invoke-static {v1}, Lgk/m;->b(Ljava/lang/Number;)Lgk/B;

    .line 712
    .line 713
    .line 714
    move-result-object v1

    .line 715
    const-string v3, "movementNumber"

    .line 716
    .line 717
    invoke-virtual {v0, v1, v3}, Lgk/z;->b(Lgk/l;Ljava/lang/String;)Lgk/l;

    .line 718
    .line 719
    .line 720
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->isGroupedCollection()Z

    .line 721
    .line 722
    .line 723
    move-result v1

    .line 724
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 725
    .line 726
    .line 727
    move-result-object v1

    .line 728
    const-string v3, "groupedCollection"

    .line 729
    .line 730
    invoke-static {v0, v3, v1}, LE1/M;->p(Lgk/z;Ljava/lang/String;Ljava/lang/Boolean;)V

    .line 731
    .line 732
    .line 733
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getSocialProfiles()Ljava/util/Collection;

    .line 734
    .line 735
    .line 736
    move-result-object v1

    .line 737
    if-eqz v1, :cond_19

    .line 738
    .line 739
    check-cast v1, Ljava/lang/Iterable;

    .line 740
    .line 741
    new-instance v3, Ljava/util/ArrayList;

    .line 742
    .line 743
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 744
    .line 745
    .line 746
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 747
    .line 748
    .line 749
    move-result-object v1

    .line 750
    :cond_16
    :goto_1
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 751
    .line 752
    .line 753
    move-result v4

    .line 754
    if-eqz v4, :cond_18

    .line 755
    .line 756
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 757
    .line 758
    .line 759
    move-result-object v4

    .line 760
    check-cast v4, Lcom/apple/android/music/model/CollectionItemView;

    .line 761
    .line 762
    if-eqz v4, :cond_17

    .line 763
    .line 764
    invoke-static {v4}, Lcom/apple/android/music/utils/B0;->a(Lcom/apple/android/music/model/CollectionItemView;)Ljava/lang/String;

    .line 765
    .line 766
    .line 767
    move-result-object v4

    .line 768
    invoke-static {v4}, Lgk/m;->c(Ljava/lang/String;)Lgk/B;

    .line 769
    .line 770
    .line 771
    move-result-object v4

    .line 772
    goto :goto_2

    .line 773
    :cond_17
    const/4 v4, 0x0

    .line 774
    :goto_2
    if-eqz v4, :cond_16

    .line 775
    .line 776
    invoke-virtual {v3, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 777
    .line 778
    .line 779
    goto :goto_1

    .line 780
    :cond_18
    new-instance v1, Lgk/d;

    .line 781
    .line 782
    invoke-direct {v1, v3}, Lgk/d;-><init>(Ljava/util/List;)V

    .line 783
    .line 784
    .line 785
    const-string v3, "socialProfiles"

    .line 786
    .line 787
    invoke-virtual {v0, v1, v3}, Lgk/z;->b(Lgk/l;Ljava/lang/String;)Lgk/l;

    .line 788
    .line 789
    .line 790
    :cond_19
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getBackgroundColor()I

    .line 791
    .line 792
    .line 793
    move-result v1

    .line 794
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 795
    .line 796
    .line 797
    move-result-object v1

    .line 798
    invoke-static {v1}, Lgk/m;->b(Ljava/lang/Number;)Lgk/B;

    .line 799
    .line 800
    .line 801
    move-result-object v1

    .line 802
    const-string v3, "backgroundColor"

    .line 803
    .line 804
    invoke-virtual {v0, v1, v3}, Lgk/z;->b(Lgk/l;Ljava/lang/String;)Lgk/l;

    .line 805
    .line 806
    .line 807
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getArtworkBGColor()Ljava/lang/String;

    .line 808
    .line 809
    .line 810
    move-result-object v1

    .line 811
    if-eqz v1, :cond_1a

    .line 812
    .line 813
    const-string v3, "artworkBGColor"

    .line 814
    .line 815
    invoke-static {v0, v3, v1}, LE1/M;->q(Lgk/z;Ljava/lang/String;Ljava/lang/String;)V

    .line 816
    .line 817
    .line 818
    :cond_1a
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getArtworkJoeColors()[Ljava/lang/String;

    .line 819
    .line 820
    .line 821
    move-result-object v1

    .line 822
    if-eqz v1, :cond_1c

    .line 823
    .line 824
    new-instance v3, Ljava/util/ArrayList;

    .line 825
    .line 826
    array-length v4, v1

    .line 827
    invoke-direct {v3, v4}, Ljava/util/ArrayList;-><init>(I)V

    .line 828
    .line 829
    .line 830
    array-length v4, v1

    .line 831
    move v5, v2

    .line 832
    :goto_3
    if-ge v5, v4, :cond_1b

    .line 833
    .line 834
    aget-object v6, v1, v5

    .line 835
    .line 836
    invoke-static {v6}, Lgk/m;->c(Ljava/lang/String;)Lgk/B;

    .line 837
    .line 838
    .line 839
    move-result-object v6

    .line 840
    invoke-virtual {v3, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 841
    .line 842
    .line 843
    add-int/lit8 v5, v5, 0x1

    .line 844
    .line 845
    goto :goto_3

    .line 846
    :cond_1b
    new-instance v1, Lgk/d;

    .line 847
    .line 848
    invoke-direct {v1, v3}, Lgk/d;-><init>(Ljava/util/List;)V

    .line 849
    .line 850
    .line 851
    const-string v3, "artworkJoeColors"

    .line 852
    .line 853
    invoke-virtual {v0, v1, v3}, Lgk/z;->b(Lgk/l;Ljava/lang/String;)Lgk/l;

    .line 854
    .line 855
    .line 856
    :cond_1c
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getCoverArtworkRecipe()Lcom/apple/android/music/model/CoverArtworkRecipe;

    .line 857
    .line 858
    .line 859
    move-result-object v1

    .line 860
    if-eqz v1, :cond_1d

    .line 861
    .line 862
    sget-object v3, Lcom/apple/android/music/utils/B0;->a:Lgk/r;

    .line 863
    .line 864
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 865
    .line 866
    .line 867
    sget-object v4, Lcom/apple/android/music/model/CoverArtworkRecipe;->Companion:Lcom/apple/android/music/model/CoverArtworkRecipe$Companion;

    .line 868
    .line 869
    invoke-virtual {v4}, Lcom/apple/android/music/model/CoverArtworkRecipe$Companion;->serializer()Lbk/c;

    .line 870
    .line 871
    .line 872
    move-result-object v4

    .line 873
    invoke-virtual {v3, v4, v1}, Lgk/c;->d(Lbk/c;Ljava/lang/Object;)Ljava/lang/String;

    .line 874
    .line 875
    .line 876
    move-result-object v1

    .line 877
    invoke-static {v1}, Lgk/m;->c(Ljava/lang/String;)Lgk/B;

    .line 878
    .line 879
    .line 880
    move-result-object v1

    .line 881
    const-string v3, "coverArtworkRecipe"

    .line 882
    .line 883
    invoke-virtual {v0, v1, v3}, Lgk/z;->b(Lgk/l;Ljava/lang/String;)Lgk/l;

    .line 884
    .line 885
    .line 886
    :cond_1d
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getSocialProfileFollowStatus()Lcom/apple/android/music/model/SocialProfileStatus;

    .line 887
    .line 888
    .line 889
    move-result-object v1

    .line 890
    if-eqz v1, :cond_1e

    .line 891
    .line 892
    invoke-virtual {v1}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 893
    .line 894
    .line 895
    move-result-object v1

    .line 896
    new-instance v3, Ljava/lang/StringBuilder;

    .line 897
    .line 898
    const-string v4, "\""

    .line 899
    .line 900
    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 901
    .line 902
    .line 903
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 904
    .line 905
    .line 906
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 907
    .line 908
    .line 909
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 910
    .line 911
    .line 912
    move-result-object v1

    .line 913
    invoke-static {v1}, Lgk/m;->c(Ljava/lang/String;)Lgk/B;

    .line 914
    .line 915
    .line 916
    move-result-object v1

    .line 917
    const-string v3, "socialProfileFollowStatus"

    .line 918
    .line 919
    invoke-virtual {v0, v1, v3}, Lgk/z;->b(Lgk/l;Ljava/lang/String;)Lgk/l;

    .line 920
    .line 921
    .line 922
    :cond_1e
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->isSharedPlaylist()Z

    .line 923
    .line 924
    .line 925
    move-result v1

    .line 926
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 927
    .line 928
    .line 929
    move-result-object v1

    .line 930
    const-string v3, "sharedPlaylist"

    .line 931
    .line 932
    invoke-static {v0, v3, v1}, LE1/M;->p(Lgk/z;Ljava/lang/String;Ljava/lang/Boolean;)V

    .line 933
    .line 934
    .line 935
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->isEditable()Z

    .line 936
    .line 937
    .line 938
    move-result v1

    .line 939
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 940
    .line 941
    .line 942
    move-result-object v1

    .line 943
    const-string v3, "editable"

    .line 944
    .line 945
    invoke-static {v0, v3, v1}, LE1/M;->p(Lgk/z;Ljava/lang/String;Ljava/lang/Boolean;)V

    .line 946
    .line 947
    .line 948
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->isHiddenOnSocialProfile()Z

    .line 949
    .line 950
    .line 951
    move-result v1

    .line 952
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 953
    .line 954
    .line 955
    move-result-object v1

    .line 956
    const-string v3, "hiddenOnSocialProfile"

    .line 957
    .line 958
    invoke-static {v0, v3, v1}, LE1/M;->p(Lgk/z;Ljava/lang/String;Ljava/lang/Boolean;)V

    .line 959
    .line 960
    .line 961
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getReason()Ljava/lang/String;

    .line 962
    .line 963
    .line 964
    move-result-object v1

    .line 965
    if-eqz v1, :cond_1f

    .line 966
    .line 967
    const-string v3, "reason"

    .line 968
    .line 969
    invoke-static {v0, v3, v1}, LE1/M;->q(Lgk/z;Ljava/lang/String;Ljava/lang/String;)V

    .line 970
    .line 971
    .line 972
    :cond_1f
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getFileSize()J

    .line 973
    .line 974
    .line 975
    move-result-wide v3

    .line 976
    invoke-static {v3, v4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 977
    .line 978
    .line 979
    move-result-object v1

    .line 980
    invoke-static {v1}, Lgk/m;->b(Ljava/lang/Number;)Lgk/B;

    .line 981
    .line 982
    .line 983
    move-result-object v1

    .line 984
    const-string v3, "fileSize"

    .line 985
    .line 986
    invoke-virtual {v0, v1, v3}, Lgk/z;->b(Lgk/l;Ljava/lang/String;)Lgk/l;

    .line 987
    .line 988
    .line 989
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getCropCode()Ljava/lang/String;

    .line 990
    .line 991
    .line 992
    move-result-object v1

    .line 993
    if-eqz v1, :cond_20

    .line 994
    .line 995
    const-string v3, "cropCode"

    .line 996
    .line 997
    invoke-static {v0, v3, v1}, LE1/M;->q(Lgk/z;Ljava/lang/String;Ljava/lang/String;)V

    .line 998
    .line 999
    .line 1000
    :cond_20
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getContentTitle1()Ljava/lang/String;

    .line 1001
    .line 1002
    .line 1003
    move-result-object v1

    .line 1004
    if-eqz v1, :cond_21

    .line 1005
    .line 1006
    const-string v3, "contentTitle1"

    .line 1007
    .line 1008
    invoke-static {v0, v3, v1}, LE1/M;->q(Lgk/z;Ljava/lang/String;Ljava/lang/String;)V

    .line 1009
    .line 1010
    .line 1011
    :cond_21
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getContentBody1()Ljava/lang/String;

    .line 1012
    .line 1013
    .line 1014
    move-result-object v1

    .line 1015
    if-eqz v1, :cond_22

    .line 1016
    .line 1017
    const-string v3, "contentBody1"

    .line 1018
    .line 1019
    invoke-static {v0, v3, v1}, LE1/M;->q(Lgk/z;Ljava/lang/String;Ljava/lang/String;)V

    .line 1020
    .line 1021
    .line 1022
    :cond_22
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getContentTitle2()Ljava/lang/String;

    .line 1023
    .line 1024
    .line 1025
    move-result-object v1

    .line 1026
    if-eqz v1, :cond_23

    .line 1027
    .line 1028
    const-string v3, "contentTitle2"

    .line 1029
    .line 1030
    invoke-static {v0, v3, v1}, LE1/M;->q(Lgk/z;Ljava/lang/String;Ljava/lang/String;)V

    .line 1031
    .line 1032
    .line 1033
    :cond_23
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getContentBody2()Ljava/lang/String;

    .line 1034
    .line 1035
    .line 1036
    move-result-object v1

    .line 1037
    if-eqz v1, :cond_24

    .line 1038
    .line 1039
    const-string v3, "contentBody2"

    .line 1040
    .line 1041
    invoke-static {v0, v3, v1}, LE1/M;->q(Lgk/z;Ljava/lang/String;Ljava/lang/String;)V

    .line 1042
    .line 1043
    .line 1044
    :cond_24
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getContentTitle3()Ljava/lang/String;

    .line 1045
    .line 1046
    .line 1047
    move-result-object v1

    .line 1048
    if-eqz v1, :cond_25

    .line 1049
    .line 1050
    const-string v3, "contentTitle3"

    .line 1051
    .line 1052
    invoke-static {v0, v3, v1}, LE1/M;->q(Lgk/z;Ljava/lang/String;Ljava/lang/String;)V

    .line 1053
    .line 1054
    .line 1055
    :cond_25
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getContentBody3()Ljava/lang/String;

    .line 1056
    .line 1057
    .line 1058
    move-result-object v1

    .line 1059
    if-eqz v1, :cond_26

    .line 1060
    .line 1061
    const-string v3, "contentBody3"

    .line 1062
    .line 1063
    invoke-static {v0, v3, v1}, LE1/M;->q(Lgk/z;Ljava/lang/String;Ljava/lang/String;)V

    .line 1064
    .line 1065
    .line 1066
    :cond_26
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getSectionName()Ljava/lang/String;

    .line 1067
    .line 1068
    .line 1069
    move-result-object v1

    .line 1070
    if-eqz v1, :cond_27

    .line 1071
    .line 1072
    const-string v3, "sectionName"

    .line 1073
    .line 1074
    invoke-static {v0, v3, v1}, LE1/M;->q(Lgk/z;Ljava/lang/String;Ljava/lang/String;)V

    .line 1075
    .line 1076
    .line 1077
    :cond_27
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getSectionTitle()Ljava/lang/String;

    .line 1078
    .line 1079
    .line 1080
    move-result-object v1

    .line 1081
    if-eqz v1, :cond_28

    .line 1082
    .line 1083
    const-string v3, "sectionTitle"

    .line 1084
    .line 1085
    invoke-static {v0, v3, v1}, LE1/M;->q(Lgk/z;Ljava/lang/String;Ljava/lang/String;)V

    .line 1086
    .line 1087
    .line 1088
    :cond_28
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getFormerIds()[Ljava/lang/String;

    .line 1089
    .line 1090
    .line 1091
    move-result-object v1

    .line 1092
    if-eqz v1, :cond_2a

    .line 1093
    .line 1094
    new-instance v3, Ljava/util/ArrayList;

    .line 1095
    .line 1096
    array-length v4, v1

    .line 1097
    invoke-direct {v3, v4}, Ljava/util/ArrayList;-><init>(I)V

    .line 1098
    .line 1099
    .line 1100
    array-length v4, v1

    .line 1101
    :goto_4
    if-ge v2, v4, :cond_29

    .line 1102
    .line 1103
    aget-object v5, v1, v2

    .line 1104
    .line 1105
    invoke-static {v5}, Lgk/m;->c(Ljava/lang/String;)Lgk/B;

    .line 1106
    .line 1107
    .line 1108
    move-result-object v5

    .line 1109
    invoke-virtual {v3, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 1110
    .line 1111
    .line 1112
    add-int/lit8 v2, v2, 0x1

    .line 1113
    .line 1114
    goto :goto_4

    .line 1115
    :cond_29
    new-instance v1, Lgk/d;

    .line 1116
    .line 1117
    invoke-direct {v1, v3}, Lgk/d;-><init>(Ljava/util/List;)V

    .line 1118
    .line 1119
    .line 1120
    const-string v2, "formerIds"

    .line 1121
    .line 1122
    invoke-virtual {v0, v1, v2}, Lgk/z;->b(Lgk/l;Ljava/lang/String;)Lgk/l;

    .line 1123
    .line 1124
    .line 1125
    :cond_2a
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->isPreOrder()Z

    .line 1126
    .line 1127
    .line 1128
    move-result v1

    .line 1129
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 1130
    .line 1131
    .line 1132
    move-result-object v1

    .line 1133
    const-string v2, "preOrder"

    .line 1134
    .line 1135
    invoke-static {v0, v2, v1}, LE1/M;->p(Lgk/z;Ljava/lang/String;Ljava/lang/Boolean;)V

    .line 1136
    .line 1137
    .line 1138
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getCollectionId()Ljava/lang/String;

    .line 1139
    .line 1140
    .line 1141
    move-result-object v1

    .line 1142
    if-eqz v1, :cond_2b

    .line 1143
    .line 1144
    const-string v2, "collectionId"

    .line 1145
    .line 1146
    invoke-static {v0, v2, v1}, LE1/M;->q(Lgk/z;Ljava/lang/String;Ljava/lang/String;)V

    .line 1147
    .line 1148
    .line 1149
    :cond_2b
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getArtworkToken()Ljava/lang/String;

    .line 1150
    .line 1151
    .line 1152
    move-result-object v1

    .line 1153
    if-eqz v1, :cond_2c

    .line 1154
    .line 1155
    const-string v2, "artworkToken"

    .line 1156
    .line 1157
    invoke-static {v0, v2, v1}, LE1/M;->q(Lgk/z;Ljava/lang/String;Ljava/lang/String;)V

    .line 1158
    .line 1159
    .line 1160
    :cond_2c
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->isPlaying()Z

    .line 1161
    .line 1162
    .line 1163
    move-result v1

    .line 1164
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 1165
    .line 1166
    .line 1167
    move-result-object v1

    .line 1168
    const-string v2, "playing"

    .line 1169
    .line 1170
    invoke-static {v0, v2, v1}, LE1/M;->p(Lgk/z;Ljava/lang/String;Ljava/lang/Boolean;)V

    .line 1171
    .line 1172
    .line 1173
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getHasExtraBackgroundColor()Z

    .line 1174
    .line 1175
    .line 1176
    move-result v1

    .line 1177
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 1178
    .line 1179
    .line 1180
    move-result-object v1

    .line 1181
    const-string v2, "hasExtraBackgroundColor"

    .line 1182
    .line 1183
    invoke-static {v0, v2, v1}, LE1/M;->p(Lgk/z;Ljava/lang/String;Ljava/lang/Boolean;)V

    .line 1184
    .line 1185
    .line 1186
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getNameRaw()Ljava/lang/String;

    .line 1187
    .line 1188
    .line 1189
    move-result-object v1

    .line 1190
    if-eqz v1, :cond_2d

    .line 1191
    .line 1192
    const-string v2, "nameRaw"

    .line 1193
    .line 1194
    invoke-static {v0, v2, v1}, LE1/M;->q(Lgk/z;Ljava/lang/String;Ljava/lang/String;)V

    .line 1195
    .line 1196
    .line 1197
    :cond_2d
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getSearchWeight()I

    .line 1198
    .line 1199
    .line 1200
    move-result v1

    .line 1201
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1202
    .line 1203
    .line 1204
    move-result-object v1

    .line 1205
    invoke-static {v1}, Lgk/m;->b(Ljava/lang/Number;)Lgk/B;

    .line 1206
    .line 1207
    .line 1208
    move-result-object v1

    .line 1209
    const-string v2, "searchWeight"

    .line 1210
    .line 1211
    invoke-virtual {v0, v1, v2}, Lgk/z;->b(Lgk/l;Ljava/lang/String;)Lgk/l;

    .line 1212
    .line 1213
    .line 1214
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getAudioTraits()I

    .line 1215
    .line 1216
    .line 1217
    move-result v1

    .line 1218
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1219
    .line 1220
    .line 1221
    move-result-object v1

    .line 1222
    invoke-static {v1}, Lgk/m;->b(Ljava/lang/Number;)Lgk/B;

    .line 1223
    .line 1224
    .line 1225
    move-result-object v1

    .line 1226
    const-string v2, "audioTraits"

    .line 1227
    .line 1228
    invoke-virtual {v0, v1, v2}, Lgk/z;->b(Lgk/l;Ljava/lang/String;)Lgk/l;

    .line 1229
    .line 1230
    .line 1231
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getIsMediaKindVideo()Z

    .line 1232
    .line 1233
    .line 1234
    move-result v1

    .line 1235
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 1236
    .line 1237
    .line 1238
    move-result-object v1

    .line 1239
    const-string v2, "mediaKindVideo"

    .line 1240
    .line 1241
    invoke-static {v0, v2, v1}, LE1/M;->p(Lgk/z;Ljava/lang/String;Ljava/lang/Boolean;)V

    .line 1242
    .line 1243
    .line 1244
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getIsMasteredForItunes()Z

    .line 1245
    .line 1246
    .line 1247
    move-result v1

    .line 1248
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 1249
    .line 1250
    .line 1251
    move-result-object v1

    .line 1252
    const-string v2, "masteredForItunes"

    .line 1253
    .line 1254
    invoke-static {v0, v2, v1}, LE1/M;->p(Lgk/z;Ljava/lang/String;Ljava/lang/Boolean;)V

    .line 1255
    .line 1256
    .line 1257
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getReportingAdamId()J

    .line 1258
    .line 1259
    .line 1260
    move-result-wide v1

    .line 1261
    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 1262
    .line 1263
    .line 1264
    move-result-object v1

    .line 1265
    invoke-static {v1}, Lgk/m;->b(Ljava/lang/Number;)Lgk/B;

    .line 1266
    .line 1267
    .line 1268
    move-result-object v1

    .line 1269
    const-string v2, "reportingAdamId"

    .line 1270
    .line 1271
    invoke-virtual {v0, v1, v2}, Lgk/z;->b(Lgk/l;Ljava/lang/String;)Lgk/l;

    .line 1272
    .line 1273
    .line 1274
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getCachedAudioTraits()I

    .line 1275
    .line 1276
    .line 1277
    move-result v1

    .line 1278
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1279
    .line 1280
    .line 1281
    move-result-object v1

    .line 1282
    invoke-static {v1}, Lgk/m;->b(Ljava/lang/Number;)Lgk/B;

    .line 1283
    .line 1284
    .line 1285
    move-result-object v1

    .line 1286
    const-string v2, "cachedAudioTraits"

    .line 1287
    .line 1288
    invoke-virtual {v0, v1, v2}, Lgk/z;->b(Lgk/l;Ljava/lang/String;)Lgk/l;

    .line 1289
    .line 1290
    .line 1291
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getDownloadedAudioTrait()I

    .line 1292
    .line 1293
    .line 1294
    move-result v1

    .line 1295
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1296
    .line 1297
    .line 1298
    move-result-object v1

    .line 1299
    invoke-static {v1}, Lgk/m;->b(Ljava/lang/Number;)Lgk/B;

    .line 1300
    .line 1301
    .line 1302
    move-result-object v1

    .line 1303
    const-string v2, "downloadedAudioTrait"

    .line 1304
    .line 1305
    invoke-virtual {v0, v1, v2}, Lgk/z;->b(Lgk/l;Ljava/lang/String;)Lgk/l;

    .line 1306
    .line 1307
    .line 1308
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->isArtistUploadedContent()Z

    .line 1309
    .line 1310
    .line 1311
    move-result v1

    .line 1312
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 1313
    .line 1314
    .line 1315
    move-result-object v1

    .line 1316
    const-string v2, "artistUploadedContent"

    .line 1317
    .line 1318
    invoke-static {v0, v2, v1}, LE1/M;->p(Lgk/z;Ljava/lang/String;Ljava/lang/Boolean;)V

    .line 1319
    .line 1320
    .line 1321
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->isFromCollaborativeContainer()Z

    .line 1322
    .line 1323
    .line 1324
    move-result v1

    .line 1325
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 1326
    .line 1327
    .line 1328
    move-result-object v1

    .line 1329
    const-string v2, "fromCollaborativeContainer"

    .line 1330
    .line 1331
    invoke-static {v0, v2, v1}, LE1/M;->p(Lgk/z;Ljava/lang/String;Ljava/lang/Boolean;)V

    .line 1332
    .line 1333
    .line 1334
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->containerCollaboratorStatus()I

    .line 1335
    .line 1336
    .line 1337
    move-result v1

    .line 1338
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1339
    .line 1340
    .line 1341
    move-result-object v1

    .line 1342
    invoke-static {v1}, Lgk/m;->b(Ljava/lang/Number;)Lgk/B;

    .line 1343
    .line 1344
    .line 1345
    move-result-object v1

    .line 1346
    const-string v2, "containerCollaboratorStatus"

    .line 1347
    .line 1348
    invoke-virtual {v0, v1, v2}, Lgk/z;->b(Lgk/l;Ljava/lang/String;)Lgk/l;

    .line 1349
    .line 1350
    .line 1351
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->reactionCount()J

    .line 1352
    .line 1353
    .line 1354
    move-result-wide v1

    .line 1355
    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 1356
    .line 1357
    .line 1358
    move-result-object v1

    .line 1359
    invoke-static {v1}, Lgk/m;->b(Ljava/lang/Number;)Lgk/B;

    .line 1360
    .line 1361
    .line 1362
    move-result-object v1

    .line 1363
    const-string v2, "reactionCount"

    .line 1364
    .line 1365
    invoke-virtual {v0, v1, v2}, Lgk/z;->b(Lgk/l;Ljava/lang/String;)Lgk/l;

    .line 1366
    .line 1367
    .line 1368
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getAssetAdamId()J

    .line 1369
    .line 1370
    .line 1371
    move-result-wide v1

    .line 1372
    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 1373
    .line 1374
    .line 1375
    move-result-object p0

    .line 1376
    invoke-static {p0}, Lgk/m;->b(Ljava/lang/Number;)Lgk/B;

    .line 1377
    .line 1378
    .line 1379
    move-result-object p0

    .line 1380
    const-string v1, "assetAdamId"

    .line 1381
    .line 1382
    invoke-virtual {v0, p0, v1}, Lgk/z;->b(Lgk/l;Ljava/lang/String;)Lgk/l;

    .line 1383
    .line 1384
    .line 1385
    invoke-virtual {v0}, Lgk/z;->a()Lgk/y;

    .line 1386
    .line 1387
    .line 1388
    move-result-object p0

    .line 1389
    invoke-virtual {p0}, Lgk/y;->toString()Ljava/lang/String;

    .line 1390
    .line 1391
    .line 1392
    move-result-object p0

    .line 1393
    return-object p0
.end method

.method public static final b(Ljava/lang/String;)Lcom/apple/android/music/model/Contact;
    .locals 13

    .line 1
    const-string v0, "profileImage"

    .line 2
    .line 3
    const-string v1, "name"

    .line 4
    .line 5
    const-string v2, "isVerified"

    .line 6
    .line 7
    const-string v3, "isPrivate"

    .line 8
    .line 9
    const-string v4, "weight"

    .line 10
    .line 11
    const-string v5, "isOnBoarded"

    .line 12
    .line 13
    const-string v6, "socialProfileId"

    .line 14
    .line 15
    const-string v7, "payload"

    .line 16
    .line 17
    const-string v8, "contactId"

    .line 18
    .line 19
    const/4 v9, 0x0

    .line 20
    :try_start_0
    sget-object v10, Lgk/c;->d:Lgk/c$a;

    .line 21
    .line 22
    invoke-virtual {v10, p0}, Lgk/c;->e(Ljava/lang/String;)Lgk/l;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    instance-of v10, p0, Lgk/y;

    .line 27
    .line 28
    if-nez v10, :cond_0

    .line 29
    .line 30
    goto/16 :goto_5

    .line 31
    .line 32
    :cond_0
    new-instance v10, Lcom/apple/android/music/model/Contact;

    .line 33
    .line 34
    invoke-direct {v10}, Lcom/apple/android/music/model/Contact;-><init>()V

    .line 35
    .line 36
    .line 37
    move-object v11, p0

    .line 38
    check-cast v11, Lgk/y;

    .line 39
    .line 40
    invoke-virtual {v11, v8}, Lgk/y;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object v11

    .line 44
    check-cast v11, Lgk/l;

    .line 45
    .line 46
    if-eqz v11, :cond_2

    .line 47
    .line 48
    invoke-static {v11}, Lgk/m;->l(Lgk/l;)Lgk/B;

    .line 49
    .line 50
    .line 51
    move-result-object v11

    .line 52
    instance-of v12, v11, Lgk/w;

    .line 53
    .line 54
    if-eqz v12, :cond_1

    .line 55
    .line 56
    move-object v11, v9

    .line 57
    goto :goto_0

    .line 58
    :cond_1
    invoke-virtual {v11}, Lgk/B;->d()Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object v11

    .line 62
    :goto_0
    if-eqz v11, :cond_2

    .line 63
    .line 64
    invoke-static {v10, v8, v11}, Lcom/apple/android/music/utils/B0;->c(Lcom/apple/android/music/model/Contact;Ljava/lang/String;Ljava/lang/Object;)V

    .line 65
    .line 66
    .line 67
    :cond_2
    move-object v8, p0

    .line 68
    check-cast v8, Lgk/y;

    .line 69
    .line 70
    invoke-virtual {v8, v7}, Lgk/y;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 71
    .line 72
    .line 73
    move-result-object v8

    .line 74
    check-cast v8, Lgk/l;

    .line 75
    .line 76
    if-eqz v8, :cond_4

    .line 77
    .line 78
    invoke-static {v8}, Lgk/m;->l(Lgk/l;)Lgk/B;

    .line 79
    .line 80
    .line 81
    move-result-object v8

    .line 82
    instance-of v11, v8, Lgk/w;

    .line 83
    .line 84
    if-eqz v11, :cond_3

    .line 85
    .line 86
    move-object v8, v9

    .line 87
    goto :goto_1

    .line 88
    :cond_3
    invoke-virtual {v8}, Lgk/B;->d()Ljava/lang/String;

    .line 89
    .line 90
    .line 91
    move-result-object v8

    .line 92
    :goto_1
    if-eqz v8, :cond_4

    .line 93
    .line 94
    invoke-static {v10, v7, v8}, Lcom/apple/android/music/utils/B0;->c(Lcom/apple/android/music/model/Contact;Ljava/lang/String;Ljava/lang/Object;)V

    .line 95
    .line 96
    .line 97
    :cond_4
    move-object v7, p0

    .line 98
    check-cast v7, Lgk/y;

    .line 99
    .line 100
    invoke-virtual {v7, v6}, Lgk/y;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 101
    .line 102
    .line 103
    move-result-object v7

    .line 104
    check-cast v7, Lgk/l;

    .line 105
    .line 106
    if-eqz v7, :cond_6

    .line 107
    .line 108
    invoke-static {v7}, Lgk/m;->l(Lgk/l;)Lgk/B;

    .line 109
    .line 110
    .line 111
    move-result-object v7

    .line 112
    instance-of v8, v7, Lgk/w;

    .line 113
    .line 114
    if-eqz v8, :cond_5

    .line 115
    .line 116
    move-object v7, v9

    .line 117
    goto :goto_2

    .line 118
    :cond_5
    invoke-virtual {v7}, Lgk/B;->d()Ljava/lang/String;

    .line 119
    .line 120
    .line 121
    move-result-object v7

    .line 122
    :goto_2
    if-eqz v7, :cond_6

    .line 123
    .line 124
    invoke-static {v10, v6, v7}, Lcom/apple/android/music/utils/B0;->c(Lcom/apple/android/music/model/Contact;Ljava/lang/String;Ljava/lang/Object;)V

    .line 125
    .line 126
    .line 127
    :cond_6
    move-object v6, p0

    .line 128
    check-cast v6, Lgk/y;

    .line 129
    .line 130
    invoke-virtual {v6, v5}, Lgk/y;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 131
    .line 132
    .line 133
    move-result-object v6

    .line 134
    check-cast v6, Lgk/l;

    .line 135
    .line 136
    if-eqz v6, :cond_7

    .line 137
    .line 138
    invoke-static {v6}, Lgk/m;->l(Lgk/l;)Lgk/B;

    .line 139
    .line 140
    .line 141
    move-result-object v6

    .line 142
    invoke-static {v6}, Lgk/m;->f(Lgk/B;)Ljava/lang/Boolean;

    .line 143
    .line 144
    .line 145
    move-result-object v6

    .line 146
    if-eqz v6, :cond_7

    .line 147
    .line 148
    invoke-static {v10, v5, v6}, Lcom/apple/android/music/utils/B0;->c(Lcom/apple/android/music/model/Contact;Ljava/lang/String;Ljava/lang/Object;)V

    .line 149
    .line 150
    .line 151
    :cond_7
    move-object v5, p0

    .line 152
    check-cast v5, Lgk/y;

    .line 153
    .line 154
    invoke-virtual {v5, v4}, Lgk/y;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 155
    .line 156
    .line 157
    move-result-object v5

    .line 158
    check-cast v5, Lgk/l;

    .line 159
    .line 160
    if-eqz v5, :cond_8

    .line 161
    .line 162
    invoke-static {v5}, Lgk/m;->l(Lgk/l;)Lgk/B;

    .line 163
    .line 164
    .line 165
    move-result-object v5

    .line 166
    invoke-virtual {v5}, Lgk/B;->d()Ljava/lang/String;

    .line 167
    .line 168
    .line 169
    move-result-object v5

    .line 170
    invoke-static {v5}, LGj/v;->p(Ljava/lang/String;)Ljava/lang/Float;

    .line 171
    .line 172
    .line 173
    move-result-object v5

    .line 174
    if-eqz v5, :cond_8

    .line 175
    .line 176
    invoke-virtual {v5}, Ljava/lang/Number;->floatValue()F

    .line 177
    .line 178
    .line 179
    move-result v5

    .line 180
    invoke-static {v5}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 181
    .line 182
    .line 183
    move-result-object v5

    .line 184
    invoke-static {v10, v4, v5}, Lcom/apple/android/music/utils/B0;->c(Lcom/apple/android/music/model/Contact;Ljava/lang/String;Ljava/lang/Object;)V

    .line 185
    .line 186
    .line 187
    :cond_8
    move-object v4, p0

    .line 188
    check-cast v4, Lgk/y;

    .line 189
    .line 190
    invoke-virtual {v4, v3}, Lgk/y;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 191
    .line 192
    .line 193
    move-result-object v4

    .line 194
    check-cast v4, Lgk/l;

    .line 195
    .line 196
    if-eqz v4, :cond_9

    .line 197
    .line 198
    invoke-static {v4}, Lgk/m;->l(Lgk/l;)Lgk/B;

    .line 199
    .line 200
    .line 201
    move-result-object v4

    .line 202
    invoke-static {v4}, Lgk/m;->f(Lgk/B;)Ljava/lang/Boolean;

    .line 203
    .line 204
    .line 205
    move-result-object v4

    .line 206
    if-eqz v4, :cond_9

    .line 207
    .line 208
    invoke-static {v10, v3, v4}, Lcom/apple/android/music/utils/B0;->c(Lcom/apple/android/music/model/Contact;Ljava/lang/String;Ljava/lang/Object;)V

    .line 209
    .line 210
    .line 211
    :cond_9
    move-object v3, p0

    .line 212
    check-cast v3, Lgk/y;

    .line 213
    .line 214
    invoke-virtual {v3, v2}, Lgk/y;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 215
    .line 216
    .line 217
    move-result-object v3

    .line 218
    check-cast v3, Lgk/l;

    .line 219
    .line 220
    if-eqz v3, :cond_a

    .line 221
    .line 222
    invoke-static {v3}, Lgk/m;->l(Lgk/l;)Lgk/B;

    .line 223
    .line 224
    .line 225
    move-result-object v3

    .line 226
    invoke-static {v3}, Lgk/m;->f(Lgk/B;)Ljava/lang/Boolean;

    .line 227
    .line 228
    .line 229
    move-result-object v3

    .line 230
    if-eqz v3, :cond_a

    .line 231
    .line 232
    invoke-static {v10, v2, v3}, Lcom/apple/android/music/utils/B0;->c(Lcom/apple/android/music/model/Contact;Ljava/lang/String;Ljava/lang/Object;)V

    .line 233
    .line 234
    .line 235
    :cond_a
    move-object v2, p0

    .line 236
    check-cast v2, Lgk/y;

    .line 237
    .line 238
    invoke-virtual {v2, v1}, Lgk/y;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 239
    .line 240
    .line 241
    move-result-object v2

    .line 242
    check-cast v2, Lgk/l;

    .line 243
    .line 244
    if-eqz v2, :cond_c

    .line 245
    .line 246
    invoke-static {v2}, Lgk/m;->l(Lgk/l;)Lgk/B;

    .line 247
    .line 248
    .line 249
    move-result-object v2

    .line 250
    instance-of v3, v2, Lgk/w;

    .line 251
    .line 252
    if-eqz v3, :cond_b

    .line 253
    .line 254
    move-object v2, v9

    .line 255
    goto :goto_3

    .line 256
    :cond_b
    invoke-virtual {v2}, Lgk/B;->d()Ljava/lang/String;

    .line 257
    .line 258
    .line 259
    move-result-object v2

    .line 260
    :goto_3
    if-eqz v2, :cond_c

    .line 261
    .line 262
    invoke-static {v10, v1, v2}, Lcom/apple/android/music/utils/B0;->c(Lcom/apple/android/music/model/Contact;Ljava/lang/String;Ljava/lang/Object;)V

    .line 263
    .line 264
    .line 265
    :cond_c
    move-object v1, p0

    .line 266
    check-cast v1, Lgk/y;

    .line 267
    .line 268
    const-string v2, "reason"

    .line 269
    .line 270
    invoke-virtual {v1, v2}, Lgk/y;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 271
    .line 272
    .line 273
    move-result-object v1

    .line 274
    check-cast v1, Lgk/l;

    .line 275
    .line 276
    if-eqz v1, :cond_e

    .line 277
    .line 278
    instance-of v2, v1, Lgk/y;

    .line 279
    .line 280
    if-eqz v2, :cond_e

    .line 281
    .line 282
    check-cast v1, Lgk/y;

    .line 283
    .line 284
    iget-object v1, v1, Lgk/y;->a:Ljava/util/Map;

    .line 285
    .line 286
    invoke-interface {v1}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 287
    .line 288
    .line 289
    move-result-object v1

    .line 290
    invoke-interface {v1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 291
    .line 292
    .line 293
    move-result-object v1

    .line 294
    :cond_d
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 295
    .line 296
    .line 297
    move-result v2

    .line 298
    if-eqz v2, :cond_e

    .line 299
    .line 300
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 301
    .line 302
    .line 303
    move-result-object v2

    .line 304
    check-cast v2, Ljava/util/Map$Entry;

    .line 305
    .line 306
    invoke-interface {v2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 307
    .line 308
    .line 309
    move-result-object v2

    .line 310
    check-cast v2, Lgk/l;

    .line 311
    .line 312
    instance-of v3, v2, Lgk/B;

    .line 313
    .line 314
    if-eqz v3, :cond_d

    .line 315
    .line 316
    move-object v3, v2

    .line 317
    check-cast v3, Lgk/B;

    .line 318
    .line 319
    invoke-virtual {v3}, Lgk/B;->f()Z

    .line 320
    .line 321
    .line 322
    move-result v3

    .line 323
    if-eqz v3, :cond_d

    .line 324
    .line 325
    const-string v1, "stringForDisplay"

    .line 326
    .line 327
    check-cast v2, Lgk/B;

    .line 328
    .line 329
    invoke-virtual {v2}, Lgk/B;->d()Ljava/lang/String;

    .line 330
    .line 331
    .line 332
    move-result-object v2

    .line 333
    invoke-static {v10, v1, v2}, Lcom/apple/android/music/utils/B0;->c(Lcom/apple/android/music/model/Contact;Ljava/lang/String;Ljava/lang/Object;)V

    .line 334
    .line 335
    .line 336
    :cond_e
    check-cast p0, Lgk/y;

    .line 337
    .line 338
    invoke-virtual {p0, v0}, Lgk/y;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 339
    .line 340
    .line 341
    move-result-object p0

    .line 342
    check-cast p0, Lgk/l;

    .line 343
    .line 344
    if-eqz p0, :cond_10

    .line 345
    .line 346
    instance-of v1, p0, Lgk/y;

    .line 347
    .line 348
    if-eqz v1, :cond_10

    .line 349
    .line 350
    check-cast p0, Lgk/y;

    .line 351
    .line 352
    const-string v1, "url"

    .line 353
    .line 354
    invoke-virtual {p0, v1}, Lgk/y;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 355
    .line 356
    .line 357
    move-result-object p0

    .line 358
    check-cast p0, Lgk/l;

    .line 359
    .line 360
    if-eqz p0, :cond_10

    .line 361
    .line 362
    invoke-static {p0}, Lgk/m;->l(Lgk/l;)Lgk/B;

    .line 363
    .line 364
    .line 365
    move-result-object p0

    .line 366
    instance-of v1, p0, Lgk/w;

    .line 367
    .line 368
    if-eqz v1, :cond_f

    .line 369
    .line 370
    move-object p0, v9

    .line 371
    goto :goto_4

    .line 372
    :cond_f
    invoke-virtual {p0}, Lgk/B;->d()Ljava/lang/String;

    .line 373
    .line 374
    .line 375
    move-result-object p0

    .line 376
    :goto_4
    if-eqz p0, :cond_10

    .line 377
    .line 378
    invoke-static {v10, v0, p0}, Lcom/apple/android/music/utils/B0;->c(Lcom/apple/android/music/model/Contact;Ljava/lang/String;Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 379
    .line 380
    .line 381
    :cond_10
    return-object v10

    .line 382
    :catch_0
    :goto_5
    return-object v9
.end method

.method public static final c(Lcom/apple/android/music/model/Contact;Ljava/lang/String;Ljava/lang/Object;)V
    .locals 1

    .line 1
    const-class v0, Lcom/apple/android/music/model/Contact;

    .line 2
    .line 3
    :try_start_0
    invoke-virtual {v0, p1}, Ljava/lang/Class;->getDeclaredField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    const/4 v0, 0x1

    .line 8
    invoke-virtual {p1, v0}, Ljava/lang/reflect/AccessibleObject;->setAccessible(Z)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p1, p0, p2}, Ljava/lang/reflect/Field;->set(Ljava/lang/Object;Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 12
    .line 13
    .line 14
    :catch_0
    return-void
.end method

.method public static d(Lgk/l;)Ljava/io/Serializable;
    .locals 4

    .line 1
    instance-of v0, p0, Lgk/w;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    return-object v1

    .line 7
    :cond_0
    instance-of v0, p0, Lgk/B;

    .line 8
    .line 9
    if-eqz v0, :cond_7

    .line 10
    .line 11
    check-cast p0, Lgk/B;

    .line 12
    .line 13
    invoke-virtual {p0}, Lgk/B;->f()Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-eqz v0, :cond_1

    .line 18
    .line 19
    invoke-virtual {p0}, Lgk/B;->d()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    return-object p0

    .line 24
    :cond_1
    invoke-static {p0}, Lgk/m;->f(Lgk/B;)Ljava/lang/Boolean;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    if-eqz v0, :cond_2

    .line 29
    .line 30
    invoke-static {p0}, Lgk/m;->e(Lgk/B;)Z

    .line 31
    .line 32
    .line 33
    move-result p0

    .line 34
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    return-object p0

    .line 39
    :cond_2
    invoke-static {p0}, Lgk/m;->i(Lgk/B;)Ljava/lang/Integer;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    if-eqz v0, :cond_3

    .line 44
    .line 45
    invoke-static {p0}, Lgk/m;->h(Lgk/B;)I

    .line 46
    .line 47
    .line 48
    move-result p0

    .line 49
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 50
    .line 51
    .line 52
    move-result-object p0

    .line 53
    return-object p0

    .line 54
    :cond_3
    invoke-static {p0}, Lgk/m;->n(Lgk/B;)Ljava/lang/Long;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    if-eqz v0, :cond_4

    .line 59
    .line 60
    invoke-static {p0}, Lgk/m;->m(Lgk/B;)J

    .line 61
    .line 62
    .line 63
    move-result-wide v0

    .line 64
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 65
    .line 66
    .line 67
    move-result-object p0

    .line 68
    return-object p0

    .line 69
    :cond_4
    invoke-virtual {p0}, Lgk/B;->d()Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object v0

    .line 73
    const-string v2, "<this>"

    .line 74
    .line 75
    invoke-static {v0, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 76
    .line 77
    .line 78
    :try_start_0
    invoke-static {v0}, LGj/v;->n(Ljava/lang/String;)Z

    .line 79
    .line 80
    .line 81
    move-result v2

    .line 82
    if-eqz v2, :cond_5

    .line 83
    .line 84
    invoke-static {v0}, Ljava/lang/Double;->parseDouble(Ljava/lang/String;)D

    .line 85
    .line 86
    .line 87
    move-result-wide v2

    .line 88
    invoke-static {v2, v3}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 89
    .line 90
    .line 91
    move-result-object v1
    :try_end_0
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_0

    .line 92
    :catch_0
    :cond_5
    if-eqz v1, :cond_6

    .line 93
    .line 94
    invoke-virtual {p0}, Lgk/B;->d()Ljava/lang/String;

    .line 95
    .line 96
    .line 97
    move-result-object p0

    .line 98
    invoke-static {p0}, Ljava/lang/Double;->parseDouble(Ljava/lang/String;)D

    .line 99
    .line 100
    .line 101
    move-result-wide v0

    .line 102
    invoke-static {v0, v1}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 103
    .line 104
    .line 105
    move-result-object p0

    .line 106
    return-object p0

    .line 107
    :cond_6
    invoke-virtual {p0}, Lgk/B;->toString()Ljava/lang/String;

    .line 108
    .line 109
    .line 110
    move-result-object p0

    .line 111
    return-object p0

    .line 112
    :cond_7
    instance-of v0, p0, Lgk/d;

    .line 113
    .line 114
    if-eqz v0, :cond_9

    .line 115
    .line 116
    check-cast p0, Ljava/lang/Iterable;

    .line 117
    .line 118
    new-instance v0, Ljava/util/ArrayList;

    .line 119
    .line 120
    const/16 v1, 0xa

    .line 121
    .line 122
    invoke-static {p0, v1}, Lbi/p;->A(Ljava/lang/Iterable;I)I

    .line 123
    .line 124
    .line 125
    move-result v1

    .line 126
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 127
    .line 128
    .line 129
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 130
    .line 131
    .line 132
    move-result-object p0

    .line 133
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 134
    .line 135
    .line 136
    move-result v1

    .line 137
    if-eqz v1, :cond_8

    .line 138
    .line 139
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 140
    .line 141
    .line 142
    move-result-object v1

    .line 143
    check-cast v1, Lgk/l;

    .line 144
    .line 145
    invoke-static {v1}, Lcom/apple/android/music/utils/B0;->d(Lgk/l;)Ljava/io/Serializable;

    .line 146
    .line 147
    .line 148
    move-result-object v1

    .line 149
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 150
    .line 151
    .line 152
    goto :goto_0

    .line 153
    :cond_8
    return-object v0

    .line 154
    :cond_9
    instance-of v0, p0, Lgk/y;

    .line 155
    .line 156
    if-eqz v0, :cond_b

    .line 157
    .line 158
    new-instance v0, Ljava/util/LinkedHashMap;

    .line 159
    .line 160
    invoke-direct {v0}, Ljava/util/LinkedHashMap;-><init>()V

    .line 161
    .line 162
    .line 163
    check-cast p0, Lgk/y;

    .line 164
    .line 165
    iget-object p0, p0, Lgk/y;->a:Ljava/util/Map;

    .line 166
    .line 167
    invoke-interface {p0}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 168
    .line 169
    .line 170
    move-result-object p0

    .line 171
    invoke-interface {p0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 172
    .line 173
    .line 174
    move-result-object p0

    .line 175
    :goto_1
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 176
    .line 177
    .line 178
    move-result v1

    .line 179
    if-eqz v1, :cond_a

    .line 180
    .line 181
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 182
    .line 183
    .line 184
    move-result-object v1

    .line 185
    check-cast v1, Ljava/util/Map$Entry;

    .line 186
    .line 187
    invoke-interface {v1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 188
    .line 189
    .line 190
    move-result-object v2

    .line 191
    check-cast v2, Ljava/lang/String;

    .line 192
    .line 193
    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 194
    .line 195
    .line 196
    move-result-object v1

    .line 197
    check-cast v1, Lgk/l;

    .line 198
    .line 199
    invoke-static {v1}, Lcom/apple/android/music/utils/B0;->d(Lgk/l;)Ljava/io/Serializable;

    .line 200
    .line 201
    .line 202
    move-result-object v1

    .line 203
    invoke-interface {v0, v2, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 204
    .line 205
    .line 206
    goto :goto_1

    .line 207
    :cond_a
    return-object v0

    .line 208
    :cond_b
    new-instance p0, Lai/n;

    .line 209
    .line 210
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 211
    .line 212
    .line 213
    throw p0
.end method

.method public static e(Ljava/lang/Object;)Lgk/l;
    .locals 3

    .line 1
    instance-of v0, p0, Ljava/lang/String;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    check-cast p0, Ljava/lang/String;

    .line 6
    .line 7
    invoke-static {p0}, Lgk/m;->c(Ljava/lang/String;)Lgk/B;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0

    .line 12
    :cond_0
    instance-of v0, p0, Ljava/lang/Number;

    .line 13
    .line 14
    if-eqz v0, :cond_1

    .line 15
    .line 16
    check-cast p0, Ljava/lang/Number;

    .line 17
    .line 18
    invoke-static {p0}, Lgk/m;->b(Ljava/lang/Number;)Lgk/B;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    return-object p0

    .line 23
    :cond_1
    instance-of v0, p0, Ljava/lang/Boolean;

    .line 24
    .line 25
    if-eqz v0, :cond_2

    .line 26
    .line 27
    check-cast p0, Ljava/lang/Boolean;

    .line 28
    .line 29
    invoke-static {p0}, Lgk/m;->a(Ljava/lang/Boolean;)Lgk/B;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    return-object p0

    .line 34
    :cond_2
    instance-of v0, p0, Lcom/apple/android/music/mediaapi/models/internals/Artwork;

    .line 35
    .line 36
    sget-object v1, Lcom/apple/android/music/utils/B0;->a:Lgk/r;

    .line 37
    .line 38
    if-eqz v0, :cond_3

    .line 39
    .line 40
    sget-object v0, Lcom/apple/android/music/mediaapi/models/internals/ArtworkSerializer;->INSTANCE:Lcom/apple/android/music/mediaapi/models/internals/ArtworkSerializer;

    .line 41
    .line 42
    invoke-virtual {v1, v0, p0}, Lgk/c;->c(Lbk/c;Ljava/lang/Object;)Lgk/l;

    .line 43
    .line 44
    .line 45
    move-result-object p0

    .line 46
    return-object p0

    .line 47
    :cond_3
    instance-of v0, p0, Lcom/apple/android/music/mediaapi/models/internals/Gradient;

    .line 48
    .line 49
    if-eqz v0, :cond_4

    .line 50
    .line 51
    sget-object v0, Lcom/apple/android/music/mediaapi/models/internals/Gradient;->Companion:Lcom/apple/android/music/mediaapi/models/internals/Gradient$Companion;

    .line 52
    .line 53
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/Gradient$Companion;->serializer()Lbk/c;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    invoke-virtual {v1, v0, p0}, Lgk/c;->c(Lbk/c;Ljava/lang/Object;)Lgk/l;

    .line 58
    .line 59
    .line 60
    move-result-object p0

    .line 61
    return-object p0

    .line 62
    :cond_4
    instance-of v0, p0, Ljava/util/Map;

    .line 63
    .line 64
    if-eqz v0, :cond_7

    .line 65
    .line 66
    new-instance v0, Lgk/z;

    .line 67
    .line 68
    invoke-direct {v0}, Lgk/z;-><init>()V

    .line 69
    .line 70
    .line 71
    check-cast p0, Ljava/util/Map;

    .line 72
    .line 73
    invoke-interface {p0}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 74
    .line 75
    .line 76
    move-result-object p0

    .line 77
    check-cast p0, Ljava/lang/Iterable;

    .line 78
    .line 79
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 80
    .line 81
    .line 82
    move-result-object p0

    .line 83
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 84
    .line 85
    .line 86
    move-result v1

    .line 87
    if-eqz v1, :cond_6

    .line 88
    .line 89
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 90
    .line 91
    .line 92
    move-result-object v1

    .line 93
    check-cast v1, Ljava/util/Map$Entry;

    .line 94
    .line 95
    invoke-interface {v1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 96
    .line 97
    .line 98
    move-result-object v2

    .line 99
    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 100
    .line 101
    .line 102
    move-result-object v1

    .line 103
    invoke-static {v2}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 104
    .line 105
    .line 106
    move-result-object v2

    .line 107
    if-eqz v1, :cond_5

    .line 108
    .line 109
    invoke-static {v1}, Lcom/apple/android/music/utils/B0;->e(Ljava/lang/Object;)Lgk/l;

    .line 110
    .line 111
    .line 112
    move-result-object v1

    .line 113
    invoke-virtual {v0, v1, v2}, Lgk/z;->b(Lgk/l;Ljava/lang/String;)Lgk/l;

    .line 114
    .line 115
    .line 116
    goto :goto_0

    .line 117
    :cond_5
    sget-object v1, Lgk/w;->INSTANCE:Lgk/w;

    .line 118
    .line 119
    invoke-virtual {v0, v1, v2}, Lgk/z;->b(Lgk/l;Ljava/lang/String;)Lgk/l;

    .line 120
    .line 121
    .line 122
    goto :goto_0

    .line 123
    :cond_6
    invoke-virtual {v0}, Lgk/z;->a()Lgk/y;

    .line 124
    .line 125
    .line 126
    move-result-object p0

    .line 127
    return-object p0

    .line 128
    :cond_7
    instance-of v0, p0, Ljava/util/List;

    .line 129
    .line 130
    if-eqz v0, :cond_a

    .line 131
    .line 132
    new-instance v0, Lgk/e;

    .line 133
    .line 134
    invoke-direct {v0}, Lgk/e;-><init>()V

    .line 135
    .line 136
    .line 137
    check-cast p0, Ljava/lang/Iterable;

    .line 138
    .line 139
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 140
    .line 141
    .line 142
    move-result-object p0

    .line 143
    :goto_1
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 144
    .line 145
    .line 146
    move-result v1

    .line 147
    if-eqz v1, :cond_9

    .line 148
    .line 149
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 150
    .line 151
    .line 152
    move-result-object v1

    .line 153
    if-eqz v1, :cond_8

    .line 154
    .line 155
    invoke-static {v1}, Lcom/apple/android/music/utils/B0;->e(Ljava/lang/Object;)Lgk/l;

    .line 156
    .line 157
    .line 158
    move-result-object v1

    .line 159
    invoke-virtual {v0, v1}, Lgk/e;->a(Lgk/l;)V

    .line 160
    .line 161
    .line 162
    goto :goto_1

    .line 163
    :cond_8
    sget-object v1, Lgk/w;->INSTANCE:Lgk/w;

    .line 164
    .line 165
    invoke-virtual {v0, v1}, Lgk/e;->a(Lgk/l;)V

    .line 166
    .line 167
    .line 168
    goto :goto_1

    .line 169
    :cond_9
    invoke-virtual {v0}, Lgk/e;->b()Lgk/d;

    .line 170
    .line 171
    .line 172
    move-result-object p0

    .line 173
    return-object p0

    .line 174
    :cond_a
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 175
    .line 176
    .line 177
    move-result-object p0

    .line 178
    invoke-static {p0}, Lgk/m;->c(Ljava/lang/String;)Lgk/B;

    .line 179
    .line 180
    .line 181
    move-result-object p0

    .line 182
    return-object p0
.end method

.method public static f(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    .line 1
    if-nez p0, :cond_0

    .line 2
    .line 3
    const/4 p0, 0x0

    .line 4
    return-object p0

    .line 5
    :cond_0
    instance-of v0, p0, Ljava/util/Map;

    .line 6
    .line 7
    const/16 v1, 0xa

    .line 8
    .line 9
    if-eqz v0, :cond_3

    .line 10
    .line 11
    check-cast p0, Ljava/util/Map;

    .line 12
    .line 13
    invoke-interface {p0}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    check-cast p0, Ljava/lang/Iterable;

    .line 18
    .line 19
    invoke-static {p0, v1}, Lbi/p;->A(Ljava/lang/Iterable;I)I

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    invoke-static {v0}, Lbi/G;->n(I)I

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    const/16 v1, 0x10

    .line 28
    .line 29
    if-ge v0, v1, :cond_1

    .line 30
    .line 31
    move v0, v1

    .line 32
    :cond_1
    new-instance v1, Ljava/util/LinkedHashMap;

    .line 33
    .line 34
    invoke-direct {v1, v0}, Ljava/util/LinkedHashMap;-><init>(I)V

    .line 35
    .line 36
    .line 37
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 42
    .line 43
    .line 44
    move-result v0

    .line 45
    if-eqz v0, :cond_2

    .line 46
    .line 47
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    check-cast v0, Ljava/util/Map$Entry;

    .line 52
    .line 53
    invoke-interface {v0}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    move-result-object v2

    .line 57
    invoke-static {v2}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object v2

    .line 61
    invoke-interface {v0}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    invoke-static {v0}, Lcom/apple/android/music/utils/B0;->f(Ljava/lang/Object;)Ljava/lang/Object;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    new-instance v3, Lkotlin/Pair;

    .line 70
    .line 71
    invoke-direct {v3, v2, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 72
    .line 73
    .line 74
    invoke-virtual {v3}, Lkotlin/Pair;->getFirst()Ljava/lang/Object;

    .line 75
    .line 76
    .line 77
    move-result-object v0

    .line 78
    invoke-virtual {v3}, Lkotlin/Pair;->getSecond()Ljava/lang/Object;

    .line 79
    .line 80
    .line 81
    move-result-object v2

    .line 82
    invoke-interface {v1, v0, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 83
    .line 84
    .line 85
    goto :goto_0

    .line 86
    :cond_2
    return-object v1

    .line 87
    :cond_3
    instance-of v0, p0, Ljava/util/List;

    .line 88
    .line 89
    if-eqz v0, :cond_5

    .line 90
    .line 91
    check-cast p0, Ljava/lang/Iterable;

    .line 92
    .line 93
    new-instance v0, Ljava/util/ArrayList;

    .line 94
    .line 95
    invoke-static {p0, v1}, Lbi/p;->A(Ljava/lang/Iterable;I)I

    .line 96
    .line 97
    .line 98
    move-result v1

    .line 99
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 100
    .line 101
    .line 102
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 103
    .line 104
    .line 105
    move-result-object p0

    .line 106
    :goto_1
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 107
    .line 108
    .line 109
    move-result v1

    .line 110
    if-eqz v1, :cond_4

    .line 111
    .line 112
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 113
    .line 114
    .line 115
    move-result-object v1

    .line 116
    invoke-static {v1}, Lcom/apple/android/music/utils/B0;->f(Ljava/lang/Object;)Ljava/lang/Object;

    .line 117
    .line 118
    .line 119
    move-result-object v1

    .line 120
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 121
    .line 122
    .line 123
    goto :goto_1

    .line 124
    :cond_4
    return-object v0

    .line 125
    :cond_5
    instance-of v0, p0, Ljava/lang/Number;

    .line 126
    .line 127
    if-nez v0, :cond_7

    .line 128
    .line 129
    instance-of v0, p0, Ljava/lang/Boolean;

    .line 130
    .line 131
    if-nez v0, :cond_7

    .line 132
    .line 133
    instance-of v0, p0, Ljava/lang/String;

    .line 134
    .line 135
    if-eqz v0, :cond_6

    .line 136
    .line 137
    return-object p0

    .line 138
    :cond_6
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 139
    .line 140
    .line 141
    move-result-object p0

    .line 142
    :cond_7
    return-object p0
.end method

.method public static final g(Ljava/lang/String;)Lcom/apple/android/music/playback/model/MediaPlayerException;
    .locals 4

    .line 1
    const-string v0, "jsonString"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    :try_start_0
    sget-object v0, Lgk/c;->d:Lgk/c$a;

    .line 7
    .line 8
    invoke-virtual {v0, p0}, Lgk/c;->e(Ljava/lang/String;)Lgk/l;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    invoke-static {p0}, Lgk/m;->k(Lgk/l;)Lgk/y;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    const-string v0, "type"

    .line 17
    .line 18
    invoke-virtual {p0, v0}, Lgk/y;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    check-cast v0, Lgk/l;

    .line 23
    .line 24
    if-eqz v0, :cond_0

    .line 25
    .line 26
    invoke-static {v0}, Lgk/m;->l(Lgk/l;)Lgk/B;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    invoke-static {v0}, Lgk/m;->i(Lgk/B;)Ljava/lang/Integer;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    if-eqz v0, :cond_0

    .line 35
    .line 36
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 37
    .line 38
    .line 39
    move-result v0

    .line 40
    goto :goto_0

    .line 41
    :cond_0
    const/4 v0, 0x0

    .line 42
    :goto_0
    new-instance v1, Lcom/apple/android/music/playback/model/MediaPlayerException;

    .line 43
    .line 44
    const/4 v2, 0x0

    .line 45
    invoke-direct {v1, v0, v2}, Lcom/apple/android/music/playback/model/MediaPlayerException;-><init>(ILjava/lang/Throwable;)V

    .line 46
    .line 47
    .line 48
    const-string v0, "canSuppressSequential"

    .line 49
    .line 50
    invoke-virtual {p0, v0}, Lgk/y;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    check-cast v0, Lgk/l;

    .line 55
    .line 56
    if-eqz v0, :cond_1

    .line 57
    .line 58
    invoke-static {v0}, Lgk/m;->l(Lgk/l;)Lgk/B;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    invoke-static {v0}, Lgk/m;->f(Lgk/B;)Ljava/lang/Boolean;

    .line 63
    .line 64
    .line 65
    move-result-object v0

    .line 66
    if-eqz v0, :cond_1

    .line 67
    .line 68
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 69
    .line 70
    .line 71
    move-result v0

    .line 72
    invoke-virtual {v1, v0}, Lcom/apple/android/music/playback/model/MediaPlayerException;->setCanSuppressSequential(Z)V

    .line 73
    .line 74
    .line 75
    :cond_1
    const-string v0, "extraParams"

    .line 76
    .line 77
    invoke-virtual {p0, v0}, Lgk/y;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 78
    .line 79
    .line 80
    move-result-object p0

    .line 81
    check-cast p0, Lgk/l;

    .line 82
    .line 83
    instance-of v0, p0, Lgk/y;

    .line 84
    .line 85
    if-eqz v0, :cond_3

    .line 86
    .line 87
    check-cast p0, Lgk/y;

    .line 88
    .line 89
    iget-object p0, p0, Lgk/y;->a:Ljava/util/Map;

    .line 90
    .line 91
    invoke-interface {p0}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 92
    .line 93
    .line 94
    move-result-object p0

    .line 95
    invoke-interface {p0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 96
    .line 97
    .line 98
    move-result-object p0

    .line 99
    :cond_2
    :goto_1
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 100
    .line 101
    .line 102
    move-result v0

    .line 103
    if-eqz v0, :cond_3

    .line 104
    .line 105
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 106
    .line 107
    .line 108
    move-result-object v0

    .line 109
    check-cast v0, Ljava/util/Map$Entry;

    .line 110
    .line 111
    invoke-interface {v0}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 112
    .line 113
    .line 114
    move-result-object v2

    .line 115
    check-cast v2, Ljava/lang/String;

    .line 116
    .line 117
    invoke-interface {v0}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 118
    .line 119
    .line 120
    move-result-object v0

    .line 121
    check-cast v0, Lgk/l;

    .line 122
    .line 123
    instance-of v3, v0, Lgk/B;

    .line 124
    .line 125
    if-eqz v3, :cond_2

    .line 126
    .line 127
    move-object v3, v0

    .line 128
    check-cast v3, Lgk/B;

    .line 129
    .line 130
    invoke-virtual {v3}, Lgk/B;->f()Z

    .line 131
    .line 132
    .line 133
    move-result v3

    .line 134
    if-eqz v3, :cond_2

    .line 135
    .line 136
    check-cast v0, Lgk/B;

    .line 137
    .line 138
    invoke-virtual {v0}, Lgk/B;->d()Ljava/lang/String;

    .line 139
    .line 140
    .line 141
    move-result-object v0

    .line 142
    invoke-virtual {v1, v2, v0}, Lcom/apple/android/music/playback/model/MediaPlayerException;->setParams(Ljava/lang/String;Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 143
    .line 144
    .line 145
    goto :goto_1

    .line 146
    :cond_3
    return-object v1

    .line 147
    :catch_0
    new-instance p0, Lcom/apple/android/music/playback/model/MediaPlayerException;

    .line 148
    .line 149
    invoke-direct {p0}, Lcom/apple/android/music/playback/model/MediaPlayerException;-><init>()V

    .line 150
    .line 151
    .line 152
    return-object p0
.end method

.method public static final h(Ljava/lang/String;)Lcom/apple/android/music/pushnotifications/PendingDialog;
    .locals 2

    .line 1
    if-eqz p0, :cond_1

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    :try_start_0
    sget-object v0, Lcom/apple/android/music/utils/B0;->c:Lgk/r;

    .line 11
    .line 12
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 13
    .line 14
    .line 15
    sget-object v1, Lcom/apple/android/music/pushnotifications/PendingDialog;->Companion:Lcom/apple/android/music/pushnotifications/PendingDialog$Companion;

    .line 16
    .line 17
    invoke-virtual {v1}, Lcom/apple/android/music/pushnotifications/PendingDialog$Companion;->serializer()Lbk/c;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    invoke-virtual {v0, v1, p0}, Lgk/c;->b(Lbk/c;Ljava/lang/String;)Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    check-cast p0, Lcom/apple/android/music/pushnotifications/PendingDialog;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 26
    .line 27
    return-object p0

    .line 28
    :catch_0
    :cond_1
    :goto_0
    const/4 p0, 0x0

    .line 29
    return-object p0
.end method

.method public static final i(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Exception;
    .locals 2

    .line 1
    const-string v0, "jsonString"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "className"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    :try_start_0
    sget-object v1, Lgk/c;->d:Lgk/c$a;

    .line 13
    .line 14
    invoke-virtual {v1, p0}, Lgk/c;->e(Ljava/lang/String;)Lgk/l;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    invoke-static {p0}, Lgk/m;->k(Lgk/l;)Lgk/y;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    const-string v1, "message"

    .line 23
    .line 24
    invoke-virtual {p0, v1}, Lgk/y;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    check-cast p0, Lgk/l;

    .line 29
    .line 30
    if-eqz p0, :cond_1

    .line 31
    .line 32
    invoke-static {p0}, Lgk/m;->l(Lgk/l;)Lgk/B;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    instance-of v1, p0, Lgk/w;

    .line 37
    .line 38
    if-eqz v1, :cond_0

    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_0
    invoke-virtual {p0}, Lgk/B;->d()Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object p0

    .line 45
    goto :goto_1

    .line 46
    :cond_1
    :goto_0
    move-object p0, v0

    .line 47
    :goto_1
    const-string v1, "java.io.IOException"

    .line 48
    .line 49
    invoke-virtual {p1, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 50
    .line 51
    .line 52
    move-result v1

    .line 53
    if-eqz v1, :cond_2

    .line 54
    .line 55
    new-instance p1, Ljava/io/IOException;

    .line 56
    .line 57
    invoke-direct {p1, p0}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 58
    .line 59
    .line 60
    return-object p1

    .line 61
    :cond_2
    const-string v1, "java.lang.IllegalStateException"

    .line 62
    .line 63
    invoke-virtual {p1, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 64
    .line 65
    .line 66
    move-result p1

    .line 67
    if-eqz p1, :cond_3

    .line 68
    .line 69
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 70
    .line 71
    invoke-direct {p1, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 72
    .line 73
    .line 74
    return-object p1

    .line 75
    :cond_3
    new-instance p1, Ljava/lang/Exception;

    .line 76
    .line 77
    invoke-direct {p1, p0}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 78
    .line 79
    .line 80
    return-object p1

    .line 81
    :catch_0
    return-object v0
.end method

.method public static final j(Lgk/l;)Ljava/lang/Integer;
    .locals 2

    .line 1
    instance-of v0, p0, Lgk/B;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    check-cast p0, Lgk/B;

    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_0
    move-object p0, v1

    .line 10
    :goto_0
    if-eqz p0, :cond_1

    .line 11
    .line 12
    invoke-static {p0}, Lgk/m;->i(Lgk/B;)Ljava/lang/Integer;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    return-object p0

    .line 17
    :cond_1
    return-object v1
.end method

.method public static final k(Ljava/lang/String;)Lcom/apple/android/music/model/SocialProfile;
    .locals 5

    .line 1
    const/4 v0, 0x0

    .line 2
    :try_start_0
    sget-object v1, Lgk/c;->d:Lgk/c$a;

    .line 3
    .line 4
    invoke-virtual {v1, p0}, Lgk/c;->e(Ljava/lang/String;)Lgk/l;

    .line 5
    .line 6
    .line 7
    move-result-object p0

    .line 8
    instance-of v1, p0, Lgk/y;

    .line 9
    .line 10
    if-nez v1, :cond_0

    .line 11
    .line 12
    goto/16 :goto_8

    .line 13
    .line 14
    :cond_0
    new-instance v1, Lcom/apple/android/music/model/SocialProfile;

    .line 15
    .line 16
    invoke-direct {v1}, Lcom/apple/android/music/model/SocialProfile;-><init>()V

    .line 17
    .line 18
    .line 19
    move-object v2, p0

    .line 20
    check-cast v2, Lgk/y;

    .line 21
    .line 22
    const-string v3, "handle"

    .line 23
    .line 24
    invoke-virtual {v2, v3}, Lgk/y;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object v2

    .line 28
    check-cast v2, Lgk/l;

    .line 29
    .line 30
    if-eqz v2, :cond_2

    .line 31
    .line 32
    invoke-static {v2}, Lgk/m;->l(Lgk/l;)Lgk/B;

    .line 33
    .line 34
    .line 35
    move-result-object v2

    .line 36
    instance-of v3, v2, Lgk/w;

    .line 37
    .line 38
    if-eqz v3, :cond_1

    .line 39
    .line 40
    move-object v2, v0

    .line 41
    goto :goto_0

    .line 42
    :cond_1
    invoke-virtual {v2}, Lgk/B;->d()Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v2

    .line 46
    :goto_0
    if-eqz v2, :cond_2

    .line 47
    .line 48
    invoke-virtual {v1, v2}, Lcom/apple/android/music/model/SocialProfile;->setHandle(Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    :cond_2
    move-object v2, p0

    .line 52
    check-cast v2, Lgk/y;

    .line 53
    .line 54
    const-string v3, "name"

    .line 55
    .line 56
    invoke-virtual {v2, v3}, Lgk/y;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 57
    .line 58
    .line 59
    move-result-object v2

    .line 60
    check-cast v2, Lgk/l;

    .line 61
    .line 62
    if-eqz v2, :cond_4

    .line 63
    .line 64
    invoke-static {v2}, Lgk/m;->l(Lgk/l;)Lgk/B;

    .line 65
    .line 66
    .line 67
    move-result-object v2

    .line 68
    instance-of v3, v2, Lgk/w;

    .line 69
    .line 70
    if-eqz v3, :cond_3

    .line 71
    .line 72
    move-object v2, v0

    .line 73
    goto :goto_1

    .line 74
    :cond_3
    invoke-virtual {v2}, Lgk/B;->d()Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object v2

    .line 78
    :goto_1
    if-eqz v2, :cond_4

    .line 79
    .line 80
    invoke-virtual {v1, v2}, Lcom/apple/android/music/model/SocialProfile;->setName(Ljava/lang/String;)V

    .line 81
    .line 82
    .line 83
    :cond_4
    move-object v2, p0

    .line 84
    check-cast v2, Lgk/y;

    .line 85
    .line 86
    const-string v3, "socialProfileId"

    .line 87
    .line 88
    invoke-virtual {v2, v3}, Lgk/y;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 89
    .line 90
    .line 91
    move-result-object v2

    .line 92
    check-cast v2, Lgk/l;

    .line 93
    .line 94
    if-eqz v2, :cond_6

    .line 95
    .line 96
    invoke-static {v2}, Lgk/m;->l(Lgk/l;)Lgk/B;

    .line 97
    .line 98
    .line 99
    move-result-object v2

    .line 100
    instance-of v3, v2, Lgk/w;

    .line 101
    .line 102
    if-eqz v3, :cond_5

    .line 103
    .line 104
    move-object v2, v0

    .line 105
    goto :goto_2

    .line 106
    :cond_5
    invoke-virtual {v2}, Lgk/B;->d()Ljava/lang/String;

    .line 107
    .line 108
    .line 109
    move-result-object v2

    .line 110
    :goto_2
    if-eqz v2, :cond_6

    .line 111
    .line 112
    iput-object v2, v1, Lcom/apple/android/music/model/SocialProfile;->socialProfileId:Ljava/lang/String;

    .line 113
    .line 114
    :cond_6
    move-object v2, p0

    .line 115
    check-cast v2, Lgk/y;

    .line 116
    .line 117
    const-string v3, "isPrivate"

    .line 118
    .line 119
    invoke-virtual {v2, v3}, Lgk/y;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 120
    .line 121
    .line 122
    move-result-object v2

    .line 123
    check-cast v2, Lgk/l;

    .line 124
    .line 125
    if-eqz v2, :cond_7

    .line 126
    .line 127
    invoke-static {v2}, Lgk/m;->l(Lgk/l;)Lgk/B;

    .line 128
    .line 129
    .line 130
    move-result-object v2

    .line 131
    invoke-static {v2}, Lgk/m;->f(Lgk/B;)Ljava/lang/Boolean;

    .line 132
    .line 133
    .line 134
    move-result-object v2

    .line 135
    if-eqz v2, :cond_7

    .line 136
    .line 137
    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 138
    .line 139
    .line 140
    move-result v2

    .line 141
    iput-boolean v2, v1, Lcom/apple/android/music/model/SocialProfile;->isPrivate:Z

    .line 142
    .line 143
    :cond_7
    move-object v2, p0

    .line 144
    check-cast v2, Lgk/y;

    .line 145
    .line 146
    const-string v3, "shortUrl"

    .line 147
    .line 148
    invoke-virtual {v2, v3}, Lgk/y;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 149
    .line 150
    .line 151
    move-result-object v2

    .line 152
    check-cast v2, Lgk/l;

    .line 153
    .line 154
    if-eqz v2, :cond_9

    .line 155
    .line 156
    invoke-static {v2}, Lgk/m;->l(Lgk/l;)Lgk/B;

    .line 157
    .line 158
    .line 159
    move-result-object v2

    .line 160
    instance-of v3, v2, Lgk/w;

    .line 161
    .line 162
    if-eqz v3, :cond_8

    .line 163
    .line 164
    move-object v2, v0

    .line 165
    goto :goto_3

    .line 166
    :cond_8
    invoke-virtual {v2}, Lgk/B;->d()Ljava/lang/String;

    .line 167
    .line 168
    .line 169
    move-result-object v2

    .line 170
    :goto_3
    if-eqz v2, :cond_9

    .line 171
    .line 172
    invoke-virtual {v1, v2}, Lcom/apple/android/music/model/SocialProfile;->setShortUrl(Ljava/lang/String;)V

    .line 173
    .line 174
    .line 175
    :cond_9
    move-object v2, p0

    .line 176
    check-cast v2, Lgk/y;

    .line 177
    .line 178
    const-string v3, "networkBadgeUrl"

    .line 179
    .line 180
    invoke-virtual {v2, v3}, Lgk/y;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 181
    .line 182
    .line 183
    move-result-object v2

    .line 184
    check-cast v2, Lgk/l;

    .line 185
    .line 186
    if-eqz v2, :cond_b

    .line 187
    .line 188
    invoke-static {v2}, Lgk/m;->l(Lgk/l;)Lgk/B;

    .line 189
    .line 190
    .line 191
    move-result-object v2

    .line 192
    instance-of v3, v2, Lgk/w;

    .line 193
    .line 194
    if-eqz v3, :cond_a

    .line 195
    .line 196
    move-object v2, v0

    .line 197
    goto :goto_4

    .line 198
    :cond_a
    invoke-virtual {v2}, Lgk/B;->d()Ljava/lang/String;

    .line 199
    .line 200
    .line 201
    move-result-object v2

    .line 202
    :goto_4
    if-eqz v2, :cond_b

    .line 203
    .line 204
    invoke-virtual {v1, v2}, Lcom/apple/android/music/model/SocialProfile;->setNetworkBadgeUrl(Ljava/lang/String;)V

    .line 205
    .line 206
    .line 207
    :cond_b
    move-object v2, p0

    .line 208
    check-cast v2, Lgk/y;

    .line 209
    .line 210
    const-string v3, "isVerified"

    .line 211
    .line 212
    invoke-virtual {v2, v3}, Lgk/y;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 213
    .line 214
    .line 215
    move-result-object v2

    .line 216
    check-cast v2, Lgk/l;

    .line 217
    .line 218
    if-eqz v2, :cond_c

    .line 219
    .line 220
    invoke-static {v2}, Lgk/m;->l(Lgk/l;)Lgk/B;

    .line 221
    .line 222
    .line 223
    move-result-object v2

    .line 224
    invoke-static {v2}, Lgk/m;->f(Lgk/B;)Ljava/lang/Boolean;

    .line 225
    .line 226
    .line 227
    move-result-object v2

    .line 228
    if-eqz v2, :cond_c

    .line 229
    .line 230
    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 231
    .line 232
    .line 233
    move-result v2

    .line 234
    iput-boolean v2, v1, Lcom/apple/android/music/model/SocialProfile;->isVerified:Z

    .line 235
    .line 236
    :cond_c
    move-object v2, p0

    .line 237
    check-cast v2, Lgk/y;

    .line 238
    .line 239
    const-string v3, "followState"

    .line 240
    .line 241
    invoke-virtual {v2, v3}, Lgk/y;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 242
    .line 243
    .line 244
    move-result-object v2

    .line 245
    check-cast v2, Lgk/l;

    .line 246
    .line 247
    if-eqz v2, :cond_e

    .line 248
    .line 249
    invoke-static {v2}, Lgk/m;->l(Lgk/l;)Lgk/B;

    .line 250
    .line 251
    .line 252
    move-result-object v2

    .line 253
    instance-of v3, v2, Lgk/w;

    .line 254
    .line 255
    if-eqz v3, :cond_d

    .line 256
    .line 257
    move-object v2, v0

    .line 258
    goto :goto_5

    .line 259
    :cond_d
    invoke-virtual {v2}, Lgk/B;->d()Ljava/lang/String;

    .line 260
    .line 261
    .line 262
    move-result-object v2
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_1

    .line 263
    :goto_5
    if-eqz v2, :cond_e

    .line 264
    .line 265
    :try_start_1
    invoke-static {v2}, Lcom/apple/android/music/model/SocialProfileStatus;->valueOf(Ljava/lang/String;)Lcom/apple/android/music/model/SocialProfileStatus;

    .line 266
    .line 267
    .line 268
    move-result-object v2

    .line 269
    invoke-virtual {v1, v2}, Lcom/apple/android/music/model/SocialProfile;->setSocialProfileFollowStatus(Lcom/apple/android/music/model/SocialProfileStatus;)V

    .line 270
    .line 271
    .line 272
    sget-object v2, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 273
    .line 274
    :catch_0
    :cond_e
    :try_start_2
    check-cast p0, Lgk/y;

    .line 275
    .line 276
    const-string v2, "topGenres"

    .line 277
    .line 278
    invoke-virtual {p0, v2}, Lgk/y;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 279
    .line 280
    .line 281
    move-result-object p0

    .line 282
    check-cast p0, Lgk/l;

    .line 283
    .line 284
    if-eqz p0, :cond_12

    .line 285
    .line 286
    invoke-static {p0}, Lgk/m;->j(Lgk/l;)Lgk/d;

    .line 287
    .line 288
    .line 289
    move-result-object p0

    .line 290
    new-instance v2, Ljava/util/ArrayList;

    .line 291
    .line 292
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 293
    .line 294
    .line 295
    iget-object p0, p0, Lgk/d;->a:Ljava/util/List;

    .line 296
    .line 297
    invoke-interface {p0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 298
    .line 299
    .line 300
    move-result-object p0

    .line 301
    :cond_f
    :goto_6
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 302
    .line 303
    .line 304
    move-result v3

    .line 305
    if-eqz v3, :cond_11

    .line 306
    .line 307
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 308
    .line 309
    .line 310
    move-result-object v3

    .line 311
    check-cast v3, Lgk/l;

    .line 312
    .line 313
    invoke-static {v3}, Lgk/m;->l(Lgk/l;)Lgk/B;

    .line 314
    .line 315
    .line 316
    move-result-object v3

    .line 317
    instance-of v4, v3, Lgk/w;

    .line 318
    .line 319
    if-eqz v4, :cond_10

    .line 320
    .line 321
    move-object v3, v0

    .line 322
    goto :goto_7

    .line 323
    :cond_10
    invoke-virtual {v3}, Lgk/B;->d()Ljava/lang/String;

    .line 324
    .line 325
    .line 326
    move-result-object v3

    .line 327
    :goto_7
    if-eqz v3, :cond_f

    .line 328
    .line 329
    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 330
    .line 331
    .line 332
    goto :goto_6

    .line 333
    :cond_11
    iput-object v2, v1, Lcom/apple/android/music/model/SocialProfile;->genreExplanation:Ljava/util/List;
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_1

    .line 334
    .line 335
    :cond_12
    return-object v1

    .line 336
    :catch_1
    :goto_8
    return-object v0
.end method

.method public static final l(Ljava/util/Map;)Ljava/lang/String;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "**>;)",
            "Ljava/lang/String;"
        }
    .end annotation

    .line 1
    invoke-interface {p0}, Ljava/util/Map;->isEmpty()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    const-string p0, "{}"

    .line 8
    .line 9
    return-object p0

    .line 10
    :cond_0
    invoke-interface {p0}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    check-cast p0, Ljava/lang/Iterable;

    .line 15
    .line 16
    const/16 v0, 0xa

    .line 17
    .line 18
    invoke-static {p0, v0}, Lbi/p;->A(Ljava/lang/Iterable;I)I

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    invoke-static {v0}, Lbi/G;->n(I)I

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    const/16 v1, 0x10

    .line 27
    .line 28
    if-ge v0, v1, :cond_1

    .line 29
    .line 30
    move v0, v1

    .line 31
    :cond_1
    new-instance v1, Ljava/util/LinkedHashMap;

    .line 32
    .line 33
    invoke-direct {v1, v0}, Ljava/util/LinkedHashMap;-><init>(I)V

    .line 34
    .line 35
    .line 36
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 37
    .line 38
    .line 39
    move-result-object p0

    .line 40
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 41
    .line 42
    .line 43
    move-result v0

    .line 44
    if-eqz v0, :cond_2

    .line 45
    .line 46
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    check-cast v0, Ljava/util/Map$Entry;

    .line 51
    .line 52
    invoke-interface {v0}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 53
    .line 54
    .line 55
    move-result-object v2

    .line 56
    invoke-static {v2}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object v2

    .line 60
    invoke-interface {v0}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    invoke-static {v0}, Lcom/apple/android/music/utils/B0;->f(Ljava/lang/Object;)Ljava/lang/Object;

    .line 65
    .line 66
    .line 67
    move-result-object v0

    .line 68
    new-instance v3, Lkotlin/Pair;

    .line 69
    .line 70
    invoke-direct {v3, v2, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 71
    .line 72
    .line 73
    invoke-virtual {v3}, Lkotlin/Pair;->getFirst()Ljava/lang/Object;

    .line 74
    .line 75
    .line 76
    move-result-object v0

    .line 77
    invoke-virtual {v3}, Lkotlin/Pair;->getSecond()Ljava/lang/Object;

    .line 78
    .line 79
    .line 80
    move-result-object v2

    .line 81
    invoke-interface {v1, v0, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 82
    .line 83
    .line 84
    goto :goto_0

    .line 85
    :cond_2
    sget-object p0, Lcom/apple/android/music/utils/B0;->b:Lgk/r;

    .line 86
    .line 87
    iget-object v0, p0, Lgk/c;->b:Lik/c;

    .line 88
    .line 89
    new-instance v2, Lfk/L;

    .line 90
    .line 91
    sget-object v3, Lfk/o0;->a:Lfk/o0;

    .line 92
    .line 93
    sget-object v4, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 94
    .line 95
    const-class v5, Ljava/lang/Object;

    .line 96
    .line 97
    invoke-virtual {v4, v5}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 98
    .line 99
    .line 100
    move-result-object v4

    .line 101
    invoke-static {v0, v4}, LEg/b;->d(Lik/c;Lvi/d;)Lbk/c;

    .line 102
    .line 103
    .line 104
    move-result-object v0

    .line 105
    invoke-static {v0}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 106
    .line 107
    .line 108
    move-result-object v0

    .line 109
    invoke-direct {v2, v3, v0}, Lfk/L;-><init>(Lbk/c;Lbk/c;)V

    .line 110
    .line 111
    .line 112
    invoke-virtual {p0, v2, v1}, Lgk/c;->d(Lbk/c;Ljava/lang/Object;)Ljava/lang/String;

    .line 113
    .line 114
    .line 115
    move-result-object p0

    .line 116
    return-object p0
.end method

.method public static final m(Ljava/lang/String;)Lcom/apple/android/music/model/notifications/CommandPayload;
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p0, :cond_b

    .line 3
    .line 4
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 5
    .line 6
    .line 7
    move-result v1

    .line 8
    if-nez v1, :cond_0

    .line 9
    .line 10
    goto/16 :goto_2

    .line 11
    .line 12
    :cond_0
    :try_start_0
    sget-object v1, Lcom/apple/android/music/utils/B0;->a:Lgk/r;

    .line 13
    .line 14
    invoke-virtual {v1, p0}, Lgk/c;->e(Ljava/lang/String;)Lgk/l;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    instance-of v1, p0, Lgk/y;

    .line 19
    .line 20
    if-eqz v1, :cond_b

    .line 21
    .line 22
    new-instance v1, Lcom/apple/android/music/model/notifications/CommandPayload;

    .line 23
    .line 24
    invoke-direct {v1}, Lcom/apple/android/music/model/notifications/CommandPayload;-><init>()V

    .line 25
    .line 26
    .line 27
    move-object v2, p0

    .line 28
    check-cast v2, Lgk/y;

    .line 29
    .line 30
    const-string v3, "messageType"

    .line 31
    .line 32
    invoke-virtual {v2, v3}, Lgk/y;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object v2

    .line 36
    check-cast v2, Lgk/l;

    .line 37
    .line 38
    if-eqz v2, :cond_2

    .line 39
    .line 40
    invoke-static {v2}, Lgk/m;->l(Lgk/l;)Lgk/B;

    .line 41
    .line 42
    .line 43
    move-result-object v2

    .line 44
    instance-of v3, v2, Lgk/w;

    .line 45
    .line 46
    if-eqz v3, :cond_1

    .line 47
    .line 48
    move-object v2, v0

    .line 49
    goto :goto_0

    .line 50
    :cond_1
    invoke-virtual {v2}, Lgk/B;->d()Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object v2

    .line 54
    :goto_0
    if-eqz v2, :cond_2

    .line 55
    .line 56
    invoke-static {v2}, Lcom/apple/android/music/model/notifications/CommandPayload$InAppMessageType;->getEnum(Ljava/lang/String;)Lcom/apple/android/music/model/notifications/CommandPayload$InAppMessageType;

    .line 57
    .line 58
    .line 59
    move-result-object v2

    .line 60
    invoke-virtual {v1, v2}, Lcom/apple/android/music/model/notifications/CommandPayload;->setMessageType(Lcom/apple/android/music/model/notifications/CommandPayload$InAppMessageType;)V

    .line 61
    .line 62
    .line 63
    :cond_2
    move-object v2, p0

    .line 64
    check-cast v2, Lgk/y;

    .line 65
    .line 66
    const-string v3, "priority"

    .line 67
    .line 68
    invoke-virtual {v2, v3}, Lgk/y;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 69
    .line 70
    .line 71
    move-result-object v2

    .line 72
    check-cast v2, Lgk/l;

    .line 73
    .line 74
    if-eqz v2, :cond_3

    .line 75
    .line 76
    invoke-static {v2}, Lgk/m;->l(Lgk/l;)Lgk/B;

    .line 77
    .line 78
    .line 79
    move-result-object v2

    .line 80
    invoke-static {v2}, Lgk/m;->i(Lgk/B;)Ljava/lang/Integer;

    .line 81
    .line 82
    .line 83
    move-result-object v2

    .line 84
    if-eqz v2, :cond_3

    .line 85
    .line 86
    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    .line 87
    .line 88
    .line 89
    move-result v2

    .line 90
    invoke-virtual {v1, v2}, Lcom/apple/android/music/model/notifications/CommandPayload;->setPriority(I)V

    .line 91
    .line 92
    .line 93
    :cond_3
    move-object v2, p0

    .line 94
    check-cast v2, Lgk/y;

    .line 95
    .line 96
    const-string v3, "notBefore"

    .line 97
    .line 98
    invoke-virtual {v2, v3}, Lgk/y;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 99
    .line 100
    .line 101
    move-result-object v2

    .line 102
    check-cast v2, Lgk/l;

    .line 103
    .line 104
    if-eqz v2, :cond_4

    .line 105
    .line 106
    invoke-static {v2}, Lgk/m;->l(Lgk/l;)Lgk/B;

    .line 107
    .line 108
    .line 109
    move-result-object v2

    .line 110
    invoke-static {v2}, Lgk/m;->n(Lgk/B;)Ljava/lang/Long;

    .line 111
    .line 112
    .line 113
    move-result-object v2

    .line 114
    if-eqz v2, :cond_4

    .line 115
    .line 116
    invoke-virtual {v2}, Ljava/lang/Number;->longValue()J

    .line 117
    .line 118
    .line 119
    move-result-wide v2

    .line 120
    invoke-virtual {v1, v2, v3}, Lcom/apple/android/music/model/notifications/CommandPayload;->setNotBefore(J)V

    .line 121
    .line 122
    .line 123
    :cond_4
    move-object v2, p0

    .line 124
    check-cast v2, Lgk/y;

    .line 125
    .line 126
    const-string v3, "notAfter"

    .line 127
    .line 128
    invoke-virtual {v2, v3}, Lgk/y;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 129
    .line 130
    .line 131
    move-result-object v2

    .line 132
    check-cast v2, Lgk/l;

    .line 133
    .line 134
    if-eqz v2, :cond_5

    .line 135
    .line 136
    invoke-static {v2}, Lgk/m;->l(Lgk/l;)Lgk/B;

    .line 137
    .line 138
    .line 139
    move-result-object v2

    .line 140
    invoke-static {v2}, Lgk/m;->n(Lgk/B;)Ljava/lang/Long;

    .line 141
    .line 142
    .line 143
    move-result-object v2

    .line 144
    if-eqz v2, :cond_5

    .line 145
    .line 146
    invoke-virtual {v2}, Ljava/lang/Number;->longValue()J

    .line 147
    .line 148
    .line 149
    move-result-wide v2

    .line 150
    invoke-virtual {v1, v2, v3}, Lcom/apple/android/music/model/notifications/CommandPayload;->setNotAfter(J)V

    .line 151
    .line 152
    .line 153
    :cond_5
    move-object v2, p0

    .line 154
    check-cast v2, Lgk/y;

    .line 155
    .line 156
    const-string v3, "maxUsage"

    .line 157
    .line 158
    invoke-virtual {v2, v3}, Lgk/y;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 159
    .line 160
    .line 161
    move-result-object v2

    .line 162
    check-cast v2, Lgk/l;

    .line 163
    .line 164
    if-eqz v2, :cond_6

    .line 165
    .line 166
    invoke-static {v2}, Lgk/m;->l(Lgk/l;)Lgk/B;

    .line 167
    .line 168
    .line 169
    move-result-object v2

    .line 170
    invoke-static {v2}, Lgk/m;->i(Lgk/B;)Ljava/lang/Integer;

    .line 171
    .line 172
    .line 173
    move-result-object v2

    .line 174
    if-eqz v2, :cond_6

    .line 175
    .line 176
    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    .line 177
    .line 178
    .line 179
    move-result v2

    .line 180
    invoke-virtual {v1, v2}, Lcom/apple/android/music/model/notifications/CommandPayload;->setMaxUsage(I)V

    .line 181
    .line 182
    .line 183
    :cond_6
    move-object v2, p0

    .line 184
    check-cast v2, Lgk/y;

    .line 185
    .line 186
    const-string v3, "currentUsage"

    .line 187
    .line 188
    invoke-virtual {v2, v3}, Lgk/y;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 189
    .line 190
    .line 191
    move-result-object v2

    .line 192
    check-cast v2, Lgk/l;

    .line 193
    .line 194
    if-eqz v2, :cond_7

    .line 195
    .line 196
    invoke-static {v2}, Lgk/m;->l(Lgk/l;)Lgk/B;

    .line 197
    .line 198
    .line 199
    move-result-object v2

    .line 200
    invoke-static {v2}, Lgk/m;->i(Lgk/B;)Ljava/lang/Integer;

    .line 201
    .line 202
    .line 203
    move-result-object v2

    .line 204
    if-eqz v2, :cond_7

    .line 205
    .line 206
    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    .line 207
    .line 208
    .line 209
    move-result v2

    .line 210
    invoke-virtual {v1, v2}, Lcom/apple/android/music/model/notifications/CommandPayload;->setCurrentUsage(I)V

    .line 211
    .line 212
    .line 213
    :cond_7
    move-object v2, p0

    .line 214
    check-cast v2, Lgk/y;

    .line 215
    .line 216
    const-string v3, "parameters"

    .line 217
    .line 218
    invoke-virtual {v2, v3}, Lgk/y;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 219
    .line 220
    .line 221
    move-result-object v2

    .line 222
    check-cast v2, Lgk/l;

    .line 223
    .line 224
    if-eqz v2, :cond_8

    .line 225
    .line 226
    invoke-virtual {v2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 227
    .line 228
    .line 229
    move-result-object v2

    .line 230
    invoke-static {v2}, Lcom/apple/android/music/utils/B0;->r(Ljava/lang/String;)Lcom/apple/android/music/model/notifications/TemplateParameters;

    .line 231
    .line 232
    .line 233
    move-result-object v2

    .line 234
    if-eqz v2, :cond_8

    .line 235
    .line 236
    invoke-virtual {v1, v2}, Lcom/apple/android/music/model/notifications/CommandPayload;->setParameters(Lcom/apple/android/music/model/notifications/TemplateParameters;)V

    .line 237
    .line 238
    .line 239
    :cond_8
    check-cast p0, Lgk/y;

    .line 240
    .line 241
    const-string v2, "parameterString"

    .line 242
    .line 243
    invoke-virtual {p0, v2}, Lgk/y;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 244
    .line 245
    .line 246
    move-result-object p0

    .line 247
    check-cast p0, Lgk/l;

    .line 248
    .line 249
    if-eqz p0, :cond_a

    .line 250
    .line 251
    invoke-static {p0}, Lgk/m;->l(Lgk/l;)Lgk/B;

    .line 252
    .line 253
    .line 254
    move-result-object p0

    .line 255
    instance-of v2, p0, Lgk/w;

    .line 256
    .line 257
    if-eqz v2, :cond_9

    .line 258
    .line 259
    move-object p0, v0

    .line 260
    goto :goto_1

    .line 261
    :cond_9
    invoke-virtual {p0}, Lgk/B;->d()Ljava/lang/String;

    .line 262
    .line 263
    .line 264
    move-result-object p0

    .line 265
    :goto_1
    if-eqz p0, :cond_a

    .line 266
    .line 267
    invoke-virtual {v1, p0}, Lcom/apple/android/music/model/notifications/CommandPayload;->setParameterString(Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 268
    .line 269
    .line 270
    :cond_a
    return-object v1

    .line 271
    :catch_0
    :cond_b
    :goto_2
    return-object v0
.end method

.method public static final n(Ljava/lang/String;)Lcom/apple/android/music/model/notifications/InappPayload;
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p0, :cond_e

    .line 3
    .line 4
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 5
    .line 6
    .line 7
    move-result v1

    .line 8
    if-nez v1, :cond_0

    .line 9
    .line 10
    goto/16 :goto_5

    .line 11
    .line 12
    :cond_0
    :try_start_0
    sget-object v1, Lcom/apple/android/music/utils/B0;->a:Lgk/r;

    .line 13
    .line 14
    invoke-virtual {v1, p0}, Lgk/c;->e(Ljava/lang/String;)Lgk/l;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    instance-of v1, p0, Lgk/y;

    .line 19
    .line 20
    if-eqz v1, :cond_e

    .line 21
    .line 22
    new-instance v1, Lcom/apple/android/music/model/notifications/InappPayload;

    .line 23
    .line 24
    invoke-direct {v1}, Lcom/apple/android/music/model/notifications/InappPayload;-><init>()V

    .line 25
    .line 26
    .line 27
    move-object v2, p0

    .line 28
    check-cast v2, Lgk/y;

    .line 29
    .line 30
    const-string v3, "serialNumber"

    .line 31
    .line 32
    invoke-virtual {v2, v3}, Lgk/y;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object v2

    .line 36
    check-cast v2, Lgk/l;

    .line 37
    .line 38
    if-eqz v2, :cond_1

    .line 39
    .line 40
    invoke-static {v2}, Lgk/m;->l(Lgk/l;)Lgk/B;

    .line 41
    .line 42
    .line 43
    move-result-object v2

    .line 44
    invoke-static {v2}, Lgk/m;->n(Lgk/B;)Ljava/lang/Long;

    .line 45
    .line 46
    .line 47
    move-result-object v2

    .line 48
    if-eqz v2, :cond_1

    .line 49
    .line 50
    invoke-virtual {v2}, Ljava/lang/Number;->longValue()J

    .line 51
    .line 52
    .line 53
    move-result-wide v2

    .line 54
    invoke-virtual {v1, v2, v3}, Lcom/apple/android/music/model/notifications/InappPayload;->setSerialNumber(J)V

    .line 55
    .line 56
    .line 57
    :cond_1
    move-object v2, p0

    .line 58
    check-cast v2, Lgk/y;

    .line 59
    .line 60
    const-string v3, "commandType"

    .line 61
    .line 62
    invoke-virtual {v2, v3}, Lgk/y;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 63
    .line 64
    .line 65
    move-result-object v2

    .line 66
    check-cast v2, Lgk/l;

    .line 67
    .line 68
    if-eqz v2, :cond_3

    .line 69
    .line 70
    invoke-static {v2}, Lgk/m;->l(Lgk/l;)Lgk/B;

    .line 71
    .line 72
    .line 73
    move-result-object v2

    .line 74
    instance-of v3, v2, Lgk/w;

    .line 75
    .line 76
    if-eqz v3, :cond_2

    .line 77
    .line 78
    move-object v2, v0

    .line 79
    goto :goto_0

    .line 80
    :cond_2
    invoke-virtual {v2}, Lgk/B;->d()Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    move-result-object v2

    .line 84
    :goto_0
    if-eqz v2, :cond_3

    .line 85
    .line 86
    invoke-static {v2}, Lcom/apple/android/music/model/notifications/InappNotifcationCommandType;->valueOf(Ljava/lang/String;)Lcom/apple/android/music/model/notifications/InappNotifcationCommandType;

    .line 87
    .line 88
    .line 89
    move-result-object v2

    .line 90
    invoke-virtual {v1, v2}, Lcom/apple/android/music/model/notifications/InappPayload;->setCommandType(Lcom/apple/android/music/model/notifications/InappNotifcationCommandType;)V

    .line 91
    .line 92
    .line 93
    :cond_3
    move-object v2, p0

    .line 94
    check-cast v2, Lgk/y;

    .line 95
    .line 96
    const-string v3, "bundleId"

    .line 97
    .line 98
    invoke-virtual {v2, v3}, Lgk/y;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 99
    .line 100
    .line 101
    move-result-object v2

    .line 102
    check-cast v2, Lgk/l;

    .line 103
    .line 104
    if-eqz v2, :cond_5

    .line 105
    .line 106
    invoke-static {v2}, Lgk/m;->l(Lgk/l;)Lgk/B;

    .line 107
    .line 108
    .line 109
    move-result-object v2

    .line 110
    instance-of v3, v2, Lgk/w;

    .line 111
    .line 112
    if-eqz v3, :cond_4

    .line 113
    .line 114
    move-object v2, v0

    .line 115
    goto :goto_1

    .line 116
    :cond_4
    invoke-virtual {v2}, Lgk/B;->d()Ljava/lang/String;

    .line 117
    .line 118
    .line 119
    move-result-object v2

    .line 120
    :goto_1
    if-eqz v2, :cond_5

    .line 121
    .line 122
    invoke-virtual {v1, v2}, Lcom/apple/android/music/model/notifications/InappPayload;->setBundleId(Ljava/lang/String;)V

    .line 123
    .line 124
    .line 125
    :cond_5
    move-object v2, p0

    .line 126
    check-cast v2, Lgk/y;

    .line 127
    .line 128
    const-string v3, "bannerId"

    .line 129
    .line 130
    invoke-virtual {v2, v3}, Lgk/y;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 131
    .line 132
    .line 133
    move-result-object v2

    .line 134
    check-cast v2, Lgk/l;

    .line 135
    .line 136
    if-eqz v2, :cond_7

    .line 137
    .line 138
    invoke-static {v2}, Lgk/m;->l(Lgk/l;)Lgk/B;

    .line 139
    .line 140
    .line 141
    move-result-object v2

    .line 142
    instance-of v3, v2, Lgk/w;

    .line 143
    .line 144
    if-eqz v3, :cond_6

    .line 145
    .line 146
    move-object v2, v0

    .line 147
    goto :goto_2

    .line 148
    :cond_6
    invoke-virtual {v2}, Lgk/B;->d()Ljava/lang/String;

    .line 149
    .line 150
    .line 151
    move-result-object v2

    .line 152
    :goto_2
    if-eqz v2, :cond_7

    .line 153
    .line 154
    invoke-virtual {v1, v2}, Lcom/apple/android/music/model/notifications/InappPayload;->setBannerId(Ljava/lang/String;)V

    .line 155
    .line 156
    .line 157
    :cond_7
    move-object v2, p0

    .line 158
    check-cast v2, Lgk/y;

    .line 159
    .line 160
    const-string v3, "bannerSetId"

    .line 161
    .line 162
    invoke-virtual {v2, v3}, Lgk/y;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 163
    .line 164
    .line 165
    move-result-object v2

    .line 166
    check-cast v2, Lgk/l;

    .line 167
    .line 168
    if-eqz v2, :cond_9

    .line 169
    .line 170
    invoke-static {v2}, Lgk/m;->l(Lgk/l;)Lgk/B;

    .line 171
    .line 172
    .line 173
    move-result-object v2

    .line 174
    instance-of v3, v2, Lgk/w;

    .line 175
    .line 176
    if-eqz v3, :cond_8

    .line 177
    .line 178
    move-object v2, v0

    .line 179
    goto :goto_3

    .line 180
    :cond_8
    invoke-virtual {v2}, Lgk/B;->d()Ljava/lang/String;

    .line 181
    .line 182
    .line 183
    move-result-object v2

    .line 184
    :goto_3
    if-eqz v2, :cond_9

    .line 185
    .line 186
    invoke-virtual {v1, v2}, Lcom/apple/android/music/model/notifications/InappPayload;->setBannerSetId(Ljava/lang/String;)V

    .line 187
    .line 188
    .line 189
    :cond_9
    move-object v2, p0

    .line 190
    check-cast v2, Lgk/y;

    .line 191
    .line 192
    const-string v3, "bannerTarget"

    .line 193
    .line 194
    invoke-virtual {v2, v3}, Lgk/y;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 195
    .line 196
    .line 197
    move-result-object v2

    .line 198
    check-cast v2, Lgk/l;

    .line 199
    .line 200
    if-eqz v2, :cond_b

    .line 201
    .line 202
    invoke-static {v2}, Lgk/m;->l(Lgk/l;)Lgk/B;

    .line 203
    .line 204
    .line 205
    move-result-object v2

    .line 206
    instance-of v3, v2, Lgk/w;

    .line 207
    .line 208
    if-eqz v3, :cond_a

    .line 209
    .line 210
    move-object v2, v0

    .line 211
    goto :goto_4

    .line 212
    :cond_a
    invoke-virtual {v2}, Lgk/B;->d()Ljava/lang/String;

    .line 213
    .line 214
    .line 215
    move-result-object v2

    .line 216
    :goto_4
    if-eqz v2, :cond_b

    .line 217
    .line 218
    invoke-static {v2}, Lcom/apple/android/music/model/notifications/BannerTargetLocation;->getEnum(Ljava/lang/String;)Lcom/apple/android/music/model/notifications/BannerTargetLocation;

    .line 219
    .line 220
    .line 221
    move-result-object v2

    .line 222
    invoke-virtual {v1, v2}, Lcom/apple/android/music/model/notifications/InappPayload;->setBannerTarget(Lcom/apple/android/music/model/notifications/BannerTargetLocation;)V

    .line 223
    .line 224
    .line 225
    :cond_b
    move-object v2, p0

    .line 226
    check-cast v2, Lgk/y;

    .line 227
    .line 228
    const-string v3, "payload"

    .line 229
    .line 230
    invoke-virtual {v2, v3}, Lgk/y;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 231
    .line 232
    .line 233
    move-result-object v2

    .line 234
    check-cast v2, Lgk/l;

    .line 235
    .line 236
    if-nez v2, :cond_c

    .line 237
    .line 238
    check-cast p0, Lgk/y;

    .line 239
    .line 240
    const-string v2, "commandPayload"

    .line 241
    .line 242
    invoke-virtual {p0, v2}, Lgk/y;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 243
    .line 244
    .line 245
    move-result-object p0

    .line 246
    move-object v2, p0

    .line 247
    check-cast v2, Lgk/l;

    .line 248
    .line 249
    :cond_c
    if-eqz v2, :cond_d

    .line 250
    .line 251
    invoke-virtual {v2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 252
    .line 253
    .line 254
    move-result-object p0

    .line 255
    invoke-static {p0}, Lcom/apple/android/music/utils/B0;->m(Ljava/lang/String;)Lcom/apple/android/music/model/notifications/CommandPayload;

    .line 256
    .line 257
    .line 258
    move-result-object p0

    .line 259
    if-eqz p0, :cond_d

    .line 260
    .line 261
    invoke-virtual {v1, p0}, Lcom/apple/android/music/model/notifications/InappPayload;->setCommandPayload(Lcom/apple/android/music/model/notifications/CommandPayload;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 262
    .line 263
    .line 264
    :cond_d
    return-object v1

    .line 265
    :catch_0
    :cond_e
    :goto_5
    return-object v0
.end method

.method public static final o(Ljava/lang/String;)Lcom/apple/android/music/model/notifications/InappPayloadAps;
    .locals 7

    .line 1
    const-string v0, "payload"

    .line 2
    .line 3
    const-string v1, "payloadVersion"

    .line 4
    .line 5
    const-string v2, "payloadType"

    .line 6
    .line 7
    const/4 v3, 0x0

    .line 8
    if-eqz p0, :cond_5

    .line 9
    .line 10
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 11
    .line 12
    .line 13
    move-result v4

    .line 14
    if-nez v4, :cond_0

    .line 15
    .line 16
    goto/16 :goto_1

    .line 17
    .line 18
    :cond_0
    :try_start_0
    sget-object v4, Lcom/apple/android/music/utils/B0;->a:Lgk/r;

    .line 19
    .line 20
    invoke-virtual {v4, p0}, Lgk/c;->e(Ljava/lang/String;)Lgk/l;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    instance-of v4, p0, Lgk/y;

    .line 25
    .line 26
    if-eqz v4, :cond_5

    .line 27
    .line 28
    const-class v4, Lcom/apple/android/music/model/notifications/InappPayloadAps;

    .line 29
    .line 30
    const/4 v5, 0x0

    .line 31
    new-array v6, v5, [Ljava/lang/Class;

    .line 32
    .line 33
    invoke-virtual {v4, v6}, Ljava/lang/Class;->getDeclaredConstructor([Ljava/lang/Class;)Ljava/lang/reflect/Constructor;

    .line 34
    .line 35
    .line 36
    move-result-object v4

    .line 37
    const/4 v6, 0x1

    .line 38
    invoke-virtual {v4, v6}, Ljava/lang/reflect/AccessibleObject;->setAccessible(Z)V

    .line 39
    .line 40
    .line 41
    new-array v5, v5, [Ljava/lang/Object;

    .line 42
    .line 43
    invoke-virtual {v4, v5}, Ljava/lang/reflect/Constructor;->newInstance([Ljava/lang/Object;)Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    move-result-object v4

    .line 47
    check-cast v4, Lcom/apple/android/music/model/notifications/InappPayloadAps;

    .line 48
    .line 49
    move-object v5, p0

    .line 50
    check-cast v5, Lgk/y;

    .line 51
    .line 52
    invoke-virtual {v5, v2}, Lgk/y;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 53
    .line 54
    .line 55
    move-result-object v5

    .line 56
    check-cast v5, Lgk/l;

    .line 57
    .line 58
    if-eqz v5, :cond_2

    .line 59
    .line 60
    invoke-static {v5}, Lgk/m;->l(Lgk/l;)Lgk/B;

    .line 61
    .line 62
    .line 63
    move-result-object v5

    .line 64
    instance-of v6, v5, Lgk/w;

    .line 65
    .line 66
    if-eqz v6, :cond_1

    .line 67
    .line 68
    move-object v5, v3

    .line 69
    goto :goto_0

    .line 70
    :cond_1
    invoke-virtual {v5}, Lgk/B;->d()Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object v5

    .line 74
    :goto_0
    if-eqz v5, :cond_2

    .line 75
    .line 76
    invoke-static {v4}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 77
    .line 78
    .line 79
    invoke-static {v4, v2, v5}, Lcom/apple/android/music/utils/B0;->u(Ljava/lang/Object;Ljava/lang/String;Ljava/io/Serializable;)V

    .line 80
    .line 81
    .line 82
    :cond_2
    move-object v2, p0

    .line 83
    check-cast v2, Lgk/y;

    .line 84
    .line 85
    invoke-virtual {v2, v1}, Lgk/y;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 86
    .line 87
    .line 88
    move-result-object v2

    .line 89
    check-cast v2, Lgk/l;

    .line 90
    .line 91
    if-eqz v2, :cond_3

    .line 92
    .line 93
    invoke-static {v2}, Lgk/m;->l(Lgk/l;)Lgk/B;

    .line 94
    .line 95
    .line 96
    move-result-object v2

    .line 97
    invoke-static {v2}, Lgk/m;->i(Lgk/B;)Ljava/lang/Integer;

    .line 98
    .line 99
    .line 100
    move-result-object v2

    .line 101
    if-eqz v2, :cond_3

    .line 102
    .line 103
    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    .line 104
    .line 105
    .line 106
    move-result v2

    .line 107
    invoke-static {v4}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 108
    .line 109
    .line 110
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 111
    .line 112
    .line 113
    move-result-object v2

    .line 114
    invoke-static {v4, v1, v2}, Lcom/apple/android/music/utils/B0;->u(Ljava/lang/Object;Ljava/lang/String;Ljava/io/Serializable;)V

    .line 115
    .line 116
    .line 117
    :cond_3
    check-cast p0, Lgk/y;

    .line 118
    .line 119
    invoke-virtual {p0, v0}, Lgk/y;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 120
    .line 121
    .line 122
    move-result-object p0

    .line 123
    check-cast p0, Lgk/l;

    .line 124
    .line 125
    if-eqz p0, :cond_4

    .line 126
    .line 127
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 128
    .line 129
    .line 130
    move-result-object p0

    .line 131
    invoke-static {p0}, Lcom/apple/android/music/utils/B0;->n(Ljava/lang/String;)Lcom/apple/android/music/model/notifications/InappPayload;

    .line 132
    .line 133
    .line 134
    move-result-object p0

    .line 135
    if-eqz p0, :cond_4

    .line 136
    .line 137
    invoke-static {v4}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 138
    .line 139
    .line 140
    invoke-static {v4, v0, p0}, Lcom/apple/android/music/utils/B0;->u(Ljava/lang/Object;Ljava/lang/String;Ljava/io/Serializable;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 141
    .line 142
    .line 143
    :cond_4
    return-object v4

    .line 144
    :catch_0
    :cond_5
    :goto_1
    return-object v3
.end method

.method public static final p(Ljava/lang/String;)Lcom/apple/android/music/utils/StoreLoc;
    .locals 2

    .line 1
    if-eqz p0, :cond_0

    .line 2
    .line 3
    sget-object v0, Lcom/apple/android/music/utils/B0;->a:Lgk/r;

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    .line 7
    .line 8
    sget-object v1, Lcom/apple/android/music/utils/StoreLoc;->Companion:Lcom/apple/android/music/utils/StoreLoc$b;

    .line 9
    .line 10
    invoke-virtual {v1}, Lcom/apple/android/music/utils/StoreLoc$b;->serializer()Lbk/c;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    invoke-static {v1}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    invoke-virtual {v0, v1, p0}, Lgk/c;->b(Lbk/c;Ljava/lang/String;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    check-cast p0, Lcom/apple/android/music/utils/StoreLoc;

    .line 23
    .line 24
    return-object p0

    .line 25
    :cond_0
    const/4 p0, 0x0

    .line 26
    return-object p0
.end method

.method public static final q(Ljava/lang/String;)Ljava/util/LinkedHashMap;
    .locals 3

    .line 1
    if-nez p0, :cond_0

    .line 2
    .line 3
    goto :goto_1

    .line 4
    :cond_0
    :try_start_0
    sget-object v0, Lgk/c;->d:Lgk/c$a;

    .line 5
    .line 6
    invoke-virtual {v0, p0}, Lgk/c;->e(Ljava/lang/String;)Lgk/l;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    instance-of v0, p0, Lgk/y;

    .line 11
    .line 12
    if-eqz v0, :cond_2

    .line 13
    .line 14
    new-instance v0, Ljava/util/LinkedHashMap;

    .line 15
    .line 16
    invoke-direct {v0}, Ljava/util/LinkedHashMap;-><init>()V

    .line 17
    .line 18
    .line 19
    check-cast p0, Lgk/y;

    .line 20
    .line 21
    iget-object p0, p0, Lgk/y;->a:Ljava/util/Map;

    .line 22
    .line 23
    invoke-interface {p0}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    invoke-interface {p0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 32
    .line 33
    .line 34
    move-result v1

    .line 35
    if-eqz v1, :cond_1

    .line 36
    .line 37
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    check-cast v1, Ljava/util/Map$Entry;

    .line 42
    .line 43
    invoke-interface {v1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    move-result-object v2

    .line 47
    check-cast v2, Ljava/lang/String;

    .line 48
    .line 49
    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 50
    .line 51
    .line 52
    move-result-object v1

    .line 53
    check-cast v1, Lgk/l;

    .line 54
    .line 55
    invoke-static {v1}, Lcom/apple/android/music/utils/B0;->d(Lgk/l;)Ljava/io/Serializable;

    .line 56
    .line 57
    .line 58
    move-result-object v1

    .line 59
    invoke-interface {v0, v2, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 60
    .line 61
    .line 62
    goto :goto_0

    .line 63
    :cond_1
    return-object v0

    .line 64
    :catch_0
    :cond_2
    :goto_1
    const/4 p0, 0x0

    .line 65
    return-object p0
.end method

.method public static final r(Ljava/lang/String;)Lcom/apple/android/music/model/notifications/TemplateParameters;
    .locals 9

    .line 1
    const-string v0, "buttonCopy"

    .line 2
    .line 3
    const-string v1, "legalNoticeCopy"

    .line 4
    .line 5
    const-string v2, "bodyCopy"

    .line 6
    .line 7
    const-string v3, "titleCopy"

    .line 8
    .line 9
    const-string v4, "artworkUrl"

    .line 10
    .line 11
    const/4 v5, 0x0

    .line 12
    if-eqz p0, :cond_17

    .line 13
    .line 14
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 15
    .line 16
    .line 17
    move-result v6

    .line 18
    if-nez v6, :cond_0

    .line 19
    .line 20
    goto/16 :goto_b

    .line 21
    .line 22
    :cond_0
    :try_start_0
    sget-object v6, Lcom/apple/android/music/utils/B0;->a:Lgk/r;

    .line 23
    .line 24
    invoke-virtual {v6, p0}, Lgk/c;->e(Ljava/lang/String;)Lgk/l;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    instance-of v6, p0, Lgk/y;

    .line 29
    .line 30
    if-eqz v6, :cond_17

    .line 31
    .line 32
    new-instance v6, Lcom/apple/android/music/model/notifications/TemplateParameters;

    .line 33
    .line 34
    invoke-direct {v6}, Lcom/apple/android/music/model/notifications/TemplateParameters;-><init>()V

    .line 35
    .line 36
    .line 37
    move-object v7, p0

    .line 38
    check-cast v7, Lgk/y;

    .line 39
    .line 40
    invoke-virtual {v7, v4}, Lgk/y;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object v7

    .line 44
    check-cast v7, Lgk/l;

    .line 45
    .line 46
    if-eqz v7, :cond_2

    .line 47
    .line 48
    invoke-static {v7}, Lgk/m;->l(Lgk/l;)Lgk/B;

    .line 49
    .line 50
    .line 51
    move-result-object v7

    .line 52
    instance-of v8, v7, Lgk/w;

    .line 53
    .line 54
    if-eqz v8, :cond_1

    .line 55
    .line 56
    move-object v7, v5

    .line 57
    goto :goto_0

    .line 58
    :cond_1
    invoke-virtual {v7}, Lgk/B;->d()Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object v7

    .line 62
    :goto_0
    if-eqz v7, :cond_2

    .line 63
    .line 64
    invoke-static {v6, v4, v7}, Lcom/apple/android/music/utils/B0;->u(Ljava/lang/Object;Ljava/lang/String;Ljava/io/Serializable;)V

    .line 65
    .line 66
    .line 67
    :cond_2
    move-object v4, p0

    .line 68
    check-cast v4, Lgk/y;

    .line 69
    .line 70
    invoke-virtual {v4, v3}, Lgk/y;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 71
    .line 72
    .line 73
    move-result-object v4

    .line 74
    check-cast v4, Lgk/l;

    .line 75
    .line 76
    if-eqz v4, :cond_4

    .line 77
    .line 78
    invoke-static {v4}, Lgk/m;->l(Lgk/l;)Lgk/B;

    .line 79
    .line 80
    .line 81
    move-result-object v4

    .line 82
    instance-of v7, v4, Lgk/w;

    .line 83
    .line 84
    if-eqz v7, :cond_3

    .line 85
    .line 86
    move-object v4, v5

    .line 87
    goto :goto_1

    .line 88
    :cond_3
    invoke-virtual {v4}, Lgk/B;->d()Ljava/lang/String;

    .line 89
    .line 90
    .line 91
    move-result-object v4

    .line 92
    :goto_1
    if-eqz v4, :cond_4

    .line 93
    .line 94
    invoke-static {v6, v3, v4}, Lcom/apple/android/music/utils/B0;->u(Ljava/lang/Object;Ljava/lang/String;Ljava/io/Serializable;)V

    .line 95
    .line 96
    .line 97
    :cond_4
    move-object v3, p0

    .line 98
    check-cast v3, Lgk/y;

    .line 99
    .line 100
    invoke-virtual {v3, v2}, Lgk/y;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 101
    .line 102
    .line 103
    move-result-object v3

    .line 104
    check-cast v3, Lgk/l;

    .line 105
    .line 106
    if-eqz v3, :cond_6

    .line 107
    .line 108
    invoke-static {v3}, Lgk/m;->l(Lgk/l;)Lgk/B;

    .line 109
    .line 110
    .line 111
    move-result-object v3

    .line 112
    instance-of v4, v3, Lgk/w;

    .line 113
    .line 114
    if-eqz v4, :cond_5

    .line 115
    .line 116
    move-object v3, v5

    .line 117
    goto :goto_2

    .line 118
    :cond_5
    invoke-virtual {v3}, Lgk/B;->d()Ljava/lang/String;

    .line 119
    .line 120
    .line 121
    move-result-object v3

    .line 122
    :goto_2
    if-eqz v3, :cond_6

    .line 123
    .line 124
    invoke-static {v6, v2, v3}, Lcom/apple/android/music/utils/B0;->u(Ljava/lang/Object;Ljava/lang/String;Ljava/io/Serializable;)V

    .line 125
    .line 126
    .line 127
    :cond_6
    move-object v2, p0

    .line 128
    check-cast v2, Lgk/y;

    .line 129
    .line 130
    invoke-virtual {v2, v1}, Lgk/y;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 131
    .line 132
    .line 133
    move-result-object v2

    .line 134
    check-cast v2, Lgk/l;

    .line 135
    .line 136
    if-eqz v2, :cond_8

    .line 137
    .line 138
    invoke-static {v2}, Lgk/m;->l(Lgk/l;)Lgk/B;

    .line 139
    .line 140
    .line 141
    move-result-object v2

    .line 142
    instance-of v3, v2, Lgk/w;

    .line 143
    .line 144
    if-eqz v3, :cond_7

    .line 145
    .line 146
    move-object v2, v5

    .line 147
    goto :goto_3

    .line 148
    :cond_7
    invoke-virtual {v2}, Lgk/B;->d()Ljava/lang/String;

    .line 149
    .line 150
    .line 151
    move-result-object v2

    .line 152
    :goto_3
    if-eqz v2, :cond_8

    .line 153
    .line 154
    invoke-static {v6, v1, v2}, Lcom/apple/android/music/utils/B0;->u(Ljava/lang/Object;Ljava/lang/String;Ljava/io/Serializable;)V

    .line 155
    .line 156
    .line 157
    :cond_8
    move-object v1, p0

    .line 158
    check-cast v1, Lgk/y;

    .line 159
    .line 160
    invoke-virtual {v1, v0}, Lgk/y;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 161
    .line 162
    .line 163
    move-result-object v1

    .line 164
    check-cast v1, Lgk/l;

    .line 165
    .line 166
    if-eqz v1, :cond_a

    .line 167
    .line 168
    invoke-static {v1}, Lgk/m;->l(Lgk/l;)Lgk/B;

    .line 169
    .line 170
    .line 171
    move-result-object v1

    .line 172
    instance-of v2, v1, Lgk/w;

    .line 173
    .line 174
    if-eqz v2, :cond_9

    .line 175
    .line 176
    move-object v1, v5

    .line 177
    goto :goto_4

    .line 178
    :cond_9
    invoke-virtual {v1}, Lgk/B;->d()Ljava/lang/String;

    .line 179
    .line 180
    .line 181
    move-result-object v1

    .line 182
    :goto_4
    if-eqz v1, :cond_a

    .line 183
    .line 184
    invoke-static {v6, v0, v1}, Lcom/apple/android/music/utils/B0;->u(Ljava/lang/Object;Ljava/lang/String;Ljava/io/Serializable;)V

    .line 185
    .line 186
    .line 187
    :cond_a
    move-object v0, p0

    .line 188
    check-cast v0, Lgk/y;

    .line 189
    .line 190
    const-string v1, "actionType"

    .line 191
    .line 192
    invoke-virtual {v0, v1}, Lgk/y;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 193
    .line 194
    .line 195
    move-result-object v0

    .line 196
    check-cast v0, Lgk/l;

    .line 197
    .line 198
    if-eqz v0, :cond_c

    .line 199
    .line 200
    invoke-static {v0}, Lgk/m;->l(Lgk/l;)Lgk/B;

    .line 201
    .line 202
    .line 203
    move-result-object v0

    .line 204
    instance-of v1, v0, Lgk/w;

    .line 205
    .line 206
    if-eqz v1, :cond_b

    .line 207
    .line 208
    move-object v0, v5

    .line 209
    goto :goto_5

    .line 210
    :cond_b
    invoke-virtual {v0}, Lgk/B;->d()Ljava/lang/String;

    .line 211
    .line 212
    .line 213
    move-result-object v0

    .line 214
    :goto_5
    if-eqz v0, :cond_c

    .line 215
    .line 216
    invoke-virtual {v6, v0}, Lcom/apple/android/music/model/notifications/TemplateParameters;->setActionType(Ljava/lang/String;)V

    .line 217
    .line 218
    .line 219
    :cond_c
    move-object v0, p0

    .line 220
    check-cast v0, Lgk/y;

    .line 221
    .line 222
    const-string v1, "actionUrl"

    .line 223
    .line 224
    invoke-virtual {v0, v1}, Lgk/y;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 225
    .line 226
    .line 227
    move-result-object v0

    .line 228
    check-cast v0, Lgk/l;

    .line 229
    .line 230
    if-eqz v0, :cond_e

    .line 231
    .line 232
    invoke-static {v0}, Lgk/m;->l(Lgk/l;)Lgk/B;

    .line 233
    .line 234
    .line 235
    move-result-object v0

    .line 236
    instance-of v1, v0, Lgk/w;

    .line 237
    .line 238
    if-eqz v1, :cond_d

    .line 239
    .line 240
    move-object v0, v5

    .line 241
    goto :goto_6

    .line 242
    :cond_d
    invoke-virtual {v0}, Lgk/B;->d()Ljava/lang/String;

    .line 243
    .line 244
    .line 245
    move-result-object v0

    .line 246
    :goto_6
    if-eqz v0, :cond_e

    .line 247
    .line 248
    invoke-virtual {v6, v0}, Lcom/apple/android/music/model/notifications/TemplateParameters;->setActionUrl(Ljava/lang/String;)V

    .line 249
    .line 250
    .line 251
    :cond_e
    move-object v0, p0

    .line 252
    check-cast v0, Lgk/y;

    .line 253
    .line 254
    const-string v1, "style"

    .line 255
    .line 256
    invoke-virtual {v0, v1}, Lgk/y;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 257
    .line 258
    .line 259
    move-result-object v0

    .line 260
    check-cast v0, Lgk/l;

    .line 261
    .line 262
    if-eqz v0, :cond_10

    .line 263
    .line 264
    invoke-static {v0}, Lgk/m;->l(Lgk/l;)Lgk/B;

    .line 265
    .line 266
    .line 267
    move-result-object v0

    .line 268
    instance-of v1, v0, Lgk/w;

    .line 269
    .line 270
    if-eqz v1, :cond_f

    .line 271
    .line 272
    move-object v0, v5

    .line 273
    goto :goto_7

    .line 274
    :cond_f
    invoke-virtual {v0}, Lgk/B;->d()Ljava/lang/String;

    .line 275
    .line 276
    .line 277
    move-result-object v0

    .line 278
    :goto_7
    if-eqz v0, :cond_10

    .line 279
    .line 280
    invoke-static {v0}, Lcom/apple/android/music/model/notifications/TemplateParameters$DisplayStyle;->getEnum(Ljava/lang/String;)Lcom/apple/android/music/model/notifications/TemplateParameters$DisplayStyle;

    .line 281
    .line 282
    .line 283
    move-result-object v0

    .line 284
    invoke-virtual {v6, v0}, Lcom/apple/android/music/model/notifications/TemplateParameters;->setDisplayStyle(Lcom/apple/android/music/model/notifications/TemplateParameters$DisplayStyle;)V

    .line 285
    .line 286
    .line 287
    :cond_10
    move-object v0, p0

    .line 288
    check-cast v0, Lgk/y;

    .line 289
    .line 290
    const-string v1, "type"

    .line 291
    .line 292
    invoke-virtual {v0, v1}, Lgk/y;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 293
    .line 294
    .line 295
    move-result-object v0

    .line 296
    check-cast v0, Lgk/l;

    .line 297
    .line 298
    if-eqz v0, :cond_12

    .line 299
    .line 300
    invoke-static {v0}, Lgk/m;->l(Lgk/l;)Lgk/B;

    .line 301
    .line 302
    .line 303
    move-result-object v0

    .line 304
    instance-of v1, v0, Lgk/w;

    .line 305
    .line 306
    if-eqz v1, :cond_11

    .line 307
    .line 308
    move-object v0, v5

    .line 309
    goto :goto_8

    .line 310
    :cond_11
    invoke-virtual {v0}, Lgk/B;->d()Ljava/lang/String;

    .line 311
    .line 312
    .line 313
    move-result-object v0

    .line 314
    :goto_8
    if-eqz v0, :cond_12

    .line 315
    .line 316
    invoke-virtual {v6, v0}, Lcom/apple/android/music/model/notifications/TemplateParameters;->setType(Ljava/lang/String;)V

    .line 317
    .line 318
    .line 319
    :cond_12
    move-object v0, p0

    .line 320
    check-cast v0, Lgk/y;

    .line 321
    .line 322
    const-string v1, "text"

    .line 323
    .line 324
    invoke-virtual {v0, v1}, Lgk/y;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 325
    .line 326
    .line 327
    move-result-object v0

    .line 328
    check-cast v0, Lgk/l;

    .line 329
    .line 330
    if-eqz v0, :cond_14

    .line 331
    .line 332
    invoke-static {v0}, Lgk/m;->l(Lgk/l;)Lgk/B;

    .line 333
    .line 334
    .line 335
    move-result-object v0

    .line 336
    instance-of v1, v0, Lgk/w;

    .line 337
    .line 338
    if-eqz v1, :cond_13

    .line 339
    .line 340
    move-object v0, v5

    .line 341
    goto :goto_9

    .line 342
    :cond_13
    invoke-virtual {v0}, Lgk/B;->d()Ljava/lang/String;

    .line 343
    .line 344
    .line 345
    move-result-object v0

    .line 346
    :goto_9
    if-eqz v0, :cond_14

    .line 347
    .line 348
    invoke-virtual {v6, v0}, Lcom/apple/android/music/model/notifications/TemplateParameters;->setText(Ljava/lang/String;)V

    .line 349
    .line 350
    .line 351
    :cond_14
    check-cast p0, Lgk/y;

    .line 352
    .line 353
    const-string v0, "compactText"

    .line 354
    .line 355
    invoke-virtual {p0, v0}, Lgk/y;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 356
    .line 357
    .line 358
    move-result-object p0

    .line 359
    check-cast p0, Lgk/l;

    .line 360
    .line 361
    if-eqz p0, :cond_16

    .line 362
    .line 363
    invoke-static {p0}, Lgk/m;->l(Lgk/l;)Lgk/B;

    .line 364
    .line 365
    .line 366
    move-result-object p0

    .line 367
    instance-of v0, p0, Lgk/w;

    .line 368
    .line 369
    if-eqz v0, :cond_15

    .line 370
    .line 371
    move-object p0, v5

    .line 372
    goto :goto_a

    .line 373
    :cond_15
    invoke-virtual {p0}, Lgk/B;->d()Ljava/lang/String;

    .line 374
    .line 375
    .line 376
    move-result-object p0

    .line 377
    :goto_a
    if-eqz p0, :cond_16

    .line 378
    .line 379
    invoke-virtual {v6, p0}, Lcom/apple/android/music/model/notifications/TemplateParameters;->setCompactText(Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 380
    .line 381
    .line 382
    :cond_16
    return-object v6

    .line 383
    :catch_0
    :cond_17
    :goto_b
    return-object v5
.end method

.method public static final s(Ljava/lang/Throwable;)Ljava/lang/String;
    .locals 6

    .line 1
    const-string v0, "exception"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    new-instance v1, Lkotlin/Pair;

    .line 11
    .line 12
    const-string v2, "message"

    .line 13
    .line 14
    invoke-direct {v1, v2, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    invoke-virtual {v0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    new-instance v2, Lkotlin/Pair;

    .line 26
    .line 27
    const-string v3, "className"

    .line 28
    .line 29
    invoke-direct {v2, v3, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 30
    .line 31
    .line 32
    invoke-virtual {p0}, Ljava/lang/Throwable;->getStackTrace()[Ljava/lang/StackTraceElement;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    const-string v0, "getStackTrace(...)"

    .line 37
    .line 38
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    new-instance v0, Ljava/util/ArrayList;

    .line 42
    .line 43
    array-length v3, p0

    .line 44
    invoke-direct {v0, v3}, Ljava/util/ArrayList;-><init>(I)V

    .line 45
    .line 46
    .line 47
    array-length v3, p0

    .line 48
    const/4 v4, 0x0

    .line 49
    :goto_0
    if-ge v4, v3, :cond_0

    .line 50
    .line 51
    aget-object v5, p0, v4

    .line 52
    .line 53
    invoke-virtual {v5}, Ljava/lang/StackTraceElement;->toString()Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object v5

    .line 57
    invoke-interface {v0, v5}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 58
    .line 59
    .line 60
    add-int/lit8 v4, v4, 0x1

    .line 61
    .line 62
    goto :goto_0

    .line 63
    :cond_0
    new-instance p0, Lkotlin/Pair;

    .line 64
    .line 65
    const-string v3, "stackTrace"

    .line 66
    .line 67
    invoke-direct {p0, v3, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 68
    .line 69
    .line 70
    filled-new-array {v1, v2, p0}, [Lkotlin/Pair;

    .line 71
    .line 72
    .line 73
    move-result-object p0

    .line 74
    invoke-static {p0}, Lbi/H;->s([Lkotlin/Pair;)Ljava/util/Map;

    .line 75
    .line 76
    .line 77
    move-result-object p0

    .line 78
    invoke-static {p0}, Lcom/apple/android/music/utils/B0;->l(Ljava/util/Map;)Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object p0

    .line 82
    return-object p0
.end method

.method public static final t(Lcom/apple/android/music/playback/model/MediaPlayerException;)Ljava/lang/String;
    .locals 13

    .line 1
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Lkotlin/Pair;

    .line 6
    .line 7
    const-string v7, "message"

    .line 8
    .line 9
    invoke-direct {v1, v7, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 10
    .line 11
    .line 12
    const-class v0, Lcom/apple/android/music/playback/model/MediaPlayerException;

    .line 13
    .line 14
    invoke-virtual {v0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    new-instance v2, Lkotlin/Pair;

    .line 19
    .line 20
    const-string v8, "className"

    .line 21
    .line 22
    invoke-direct {v2, v8, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {p0}, Ljava/lang/Throwable;->getStackTrace()[Ljava/lang/StackTraceElement;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    const-string v9, "getStackTrace(...)"

    .line 30
    .line 31
    invoke-static {v0, v9}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    new-instance v3, Ljava/util/ArrayList;

    .line 35
    .line 36
    array-length v4, v0

    .line 37
    invoke-direct {v3, v4}, Ljava/util/ArrayList;-><init>(I)V

    .line 38
    .line 39
    .line 40
    array-length v4, v0

    .line 41
    const/4 v10, 0x0

    .line 42
    move v5, v10

    .line 43
    :goto_0
    if-ge v5, v4, :cond_0

    .line 44
    .line 45
    aget-object v6, v0, v5

    .line 46
    .line 47
    invoke-virtual {v6}, Ljava/lang/StackTraceElement;->toString()Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v6

    .line 51
    invoke-virtual {v3, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 52
    .line 53
    .line 54
    add-int/lit8 v5, v5, 0x1

    .line 55
    .line 56
    goto :goto_0

    .line 57
    :cond_0
    new-instance v0, Lkotlin/Pair;

    .line 58
    .line 59
    const-string v11, "stackTrace"

    .line 60
    .line 61
    invoke-direct {v0, v11, v3}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 62
    .line 63
    .line 64
    invoke-virtual {p0}, Lcom/apple/android/music/playback/model/MediaPlayerException;->getType()I

    .line 65
    .line 66
    .line 67
    move-result v3

    .line 68
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 69
    .line 70
    .line 71
    move-result-object v3

    .line 72
    new-instance v4, Lkotlin/Pair;

    .line 73
    .line 74
    const-string v5, "type"

    .line 75
    .line 76
    invoke-direct {v4, v5, v3}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 77
    .line 78
    .line 79
    invoke-virtual {p0}, Lcom/apple/android/music/playback/model/MediaPlayerException;->getCanSuppressSequential()Z

    .line 80
    .line 81
    .line 82
    move-result v3

    .line 83
    invoke-static {v3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 84
    .line 85
    .line 86
    move-result-object v3

    .line 87
    new-instance v5, Lkotlin/Pair;

    .line 88
    .line 89
    const-string v6, "canSuppressSequential"

    .line 90
    .line 91
    invoke-direct {v5, v6, v3}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 92
    .line 93
    .line 94
    invoke-virtual {p0}, Lcom/apple/android/music/playback/model/MediaPlayerException;->getExtraParams()Ljava/util/Map;

    .line 95
    .line 96
    .line 97
    move-result-object v3

    .line 98
    new-instance v6, Lkotlin/Pair;

    .line 99
    .line 100
    const-string v12, "extraParams"

    .line 101
    .line 102
    invoke-direct {v6, v12, v3}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 103
    .line 104
    .line 105
    move-object v3, v0

    .line 106
    filled-new-array/range {v1 .. v6}, [Lkotlin/Pair;

    .line 107
    .line 108
    .line 109
    move-result-object v0

    .line 110
    invoke-static {v0}, Lbi/H;->t([Lkotlin/Pair;)Ljava/util/LinkedHashMap;

    .line 111
    .line 112
    .line 113
    move-result-object v0

    .line 114
    invoke-virtual {p0}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 115
    .line 116
    .line 117
    move-result-object p0

    .line 118
    if-eqz p0, :cond_2

    .line 119
    .line 120
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 121
    .line 122
    .line 123
    move-result-object v1

    .line 124
    new-instance v2, Lkotlin/Pair;

    .line 125
    .line 126
    invoke-direct {v2, v7, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 127
    .line 128
    .line 129
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 130
    .line 131
    .line 132
    move-result-object v1

    .line 133
    invoke-virtual {v1}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 134
    .line 135
    .line 136
    move-result-object v1

    .line 137
    new-instance v3, Lkotlin/Pair;

    .line 138
    .line 139
    invoke-direct {v3, v8, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 140
    .line 141
    .line 142
    invoke-virtual {p0}, Ljava/lang/Throwable;->getStackTrace()[Ljava/lang/StackTraceElement;

    .line 143
    .line 144
    .line 145
    move-result-object p0

    .line 146
    invoke-static {p0, v9}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 147
    .line 148
    .line 149
    new-instance v1, Ljava/util/ArrayList;

    .line 150
    .line 151
    array-length v4, p0

    .line 152
    invoke-direct {v1, v4}, Ljava/util/ArrayList;-><init>(I)V

    .line 153
    .line 154
    .line 155
    array-length v4, p0

    .line 156
    :goto_1
    if-ge v10, v4, :cond_1

    .line 157
    .line 158
    aget-object v5, p0, v10

    .line 159
    .line 160
    invoke-virtual {v5}, Ljava/lang/StackTraceElement;->toString()Ljava/lang/String;

    .line 161
    .line 162
    .line 163
    move-result-object v5

    .line 164
    invoke-virtual {v1, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 165
    .line 166
    .line 167
    add-int/lit8 v10, v10, 0x1

    .line 168
    .line 169
    goto :goto_1

    .line 170
    :cond_1
    new-instance p0, Lkotlin/Pair;

    .line 171
    .line 172
    invoke-direct {p0, v11, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 173
    .line 174
    .line 175
    filled-new-array {v2, v3, p0}, [Lkotlin/Pair;

    .line 176
    .line 177
    .line 178
    move-result-object p0

    .line 179
    invoke-static {p0}, Lbi/H;->s([Lkotlin/Pair;)Ljava/util/Map;

    .line 180
    .line 181
    .line 182
    move-result-object p0

    .line 183
    const-string v1, "cause"

    .line 184
    .line 185
    invoke-interface {v0, v1, p0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 186
    .line 187
    .line 188
    :cond_2
    invoke-static {v0}, Lcom/apple/android/music/utils/B0;->l(Ljava/util/Map;)Ljava/lang/String;

    .line 189
    .line 190
    .line 191
    move-result-object p0

    .line 192
    return-object p0
.end method

.method public static u(Ljava/lang/Object;Ljava/lang/String;Ljava/io/Serializable;)V
    .locals 1

    .line 1
    :try_start_0
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    move-result-object v0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_1

    .line 5
    :goto_0
    if-eqz v0, :cond_0

    .line 6
    .line 7
    :try_start_1
    invoke-virtual {v0, p1}, Ljava/lang/Class;->getDeclaredField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    .line 8
    .line 9
    .line 10
    move-result-object p1
    :try_end_1
    .catch Ljava/lang/NoSuchFieldException; {:try_start_1 .. :try_end_1} :catch_0
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    .line 11
    goto :goto_1

    .line 12
    :catch_0
    :try_start_2
    invoke-virtual {v0}, Ljava/lang/Class;->getSuperclass()Ljava/lang/Class;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    const/4 p1, 0x0

    .line 18
    :goto_1
    if-eqz p1, :cond_1

    .line 19
    .line 20
    const/4 v0, 0x1

    .line 21
    invoke-virtual {p1, v0}, Ljava/lang/reflect/AccessibleObject;->setAccessible(Z)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {p1, p0, p2}, Ljava/lang/reflect/Field;->set(Ljava/lang/Object;Ljava/lang/Object;)V
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_1

    .line 25
    .line 26
    .line 27
    :catch_1
    :cond_1
    return-void
.end method

.method public static final v(Ljava/lang/Object;)Ljava/lang/String;
    .locals 4

    .line 1
    instance-of v0, p0, Lcom/apple/android/music/commerce/jsinterface/ITunes$CarrierWrapper;

    .line 2
    .line 3
    sget-object v1, Lcom/apple/android/music/utils/B0;->a:Lgk/r;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-object v0, v1, Lgk/c;->b:Lik/c;

    .line 8
    .line 9
    sget-object v2, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 10
    .line 11
    const-class v3, Lcom/apple/android/music/commerce/jsinterface/ITunes$CarrierWrapper;

    .line 12
    .line 13
    invoke-virtual {v2, v3}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    invoke-static {v0, v2}, LEg/b;->d(Lik/c;Lvi/d;)Lbk/c;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    invoke-virtual {v1, v0, p0}, Lgk/c;->d(Lbk/c;Ljava/lang/Object;)Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    return-object p0

    .line 26
    :cond_0
    instance-of v0, p0, Lcom/apple/android/music/model/AcknowledgementRequest;

    .line 27
    .line 28
    if-eqz v0, :cond_1

    .line 29
    .line 30
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 31
    .line 32
    .line 33
    sget-object v0, Lcom/apple/android/music/model/AcknowledgementRequest;->Companion:Lcom/apple/android/music/model/AcknowledgementRequest$Companion;

    .line 34
    .line 35
    invoke-virtual {v0}, Lcom/apple/android/music/model/AcknowledgementRequest$Companion;->serializer()Lbk/c;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    invoke-virtual {v1, v0, p0}, Lgk/c;->d(Lbk/c;Ljava/lang/Object;)Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    return-object p0

    .line 44
    :cond_1
    instance-of v0, p0, Lcom/apple/android/music/utils/StoreLoc;

    .line 45
    .line 46
    if-eqz v0, :cond_2

    .line 47
    .line 48
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 49
    .line 50
    .line 51
    sget-object v0, Lcom/apple/android/music/utils/StoreLoc;->Companion:Lcom/apple/android/music/utils/StoreLoc$b;

    .line 52
    .line 53
    invoke-virtual {v0}, Lcom/apple/android/music/utils/StoreLoc$b;->serializer()Lbk/c;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    invoke-virtual {v1, v0, p0}, Lgk/c;->d(Lbk/c;Ljava/lang/Object;)Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object p0

    .line 61
    return-object p0

    .line 62
    :cond_2
    instance-of v0, p0, Lcom/apple/android/music/model/CoverArtworkRecipe;

    .line 63
    .line 64
    if-eqz v0, :cond_3

    .line 65
    .line 66
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 67
    .line 68
    .line 69
    sget-object v0, Lcom/apple/android/music/model/CoverArtworkRecipe;->Companion:Lcom/apple/android/music/model/CoverArtworkRecipe$Companion;

    .line 70
    .line 71
    invoke-virtual {v0}, Lcom/apple/android/music/model/CoverArtworkRecipe$Companion;->serializer()Lbk/c;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    invoke-virtual {v1, v0, p0}, Lgk/c;->d(Lbk/c;Ljava/lang/Object;)Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object p0

    .line 79
    return-object p0

    .line 80
    :cond_3
    instance-of v0, p0, Lcom/apple/android/music/model/SocialProfileAdditionalSettings;

    .line 81
    .line 82
    if-eqz v0, :cond_4

    .line 83
    .line 84
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 85
    .line 86
    .line 87
    sget-object v0, Lcom/apple/android/music/model/SocialProfileAdditionalSettings;->Companion:Lcom/apple/android/music/model/SocialProfileAdditionalSettings$Companion;

    .line 88
    .line 89
    invoke-virtual {v0}, Lcom/apple/android/music/model/SocialProfileAdditionalSettings$Companion;->serializer()Lbk/c;

    .line 90
    .line 91
    .line 92
    move-result-object v0

    .line 93
    invoke-virtual {v1, v0, p0}, Lgk/c;->d(Lbk/c;Ljava/lang/Object;)Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    move-result-object p0

    .line 97
    return-object p0

    .line 98
    :cond_4
    instance-of v0, p0, Lcom/apple/android/music/model/AccountDataResponse;

    .line 99
    .line 100
    if-eqz v0, :cond_5

    .line 101
    .line 102
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 103
    .line 104
    .line 105
    sget-object v0, Lcom/apple/android/music/model/AccountDataResponse;->Companion:Lcom/apple/android/music/model/AccountDataResponse$Companion;

    .line 106
    .line 107
    invoke-virtual {v0}, Lcom/apple/android/music/model/AccountDataResponse$Companion;->serializer()Lbk/c;

    .line 108
    .line 109
    .line 110
    move-result-object v0

    .line 111
    invoke-virtual {v1, v0, p0}, Lgk/c;->d(Lbk/c;Ljava/lang/Object;)Ljava/lang/String;

    .line 112
    .line 113
    .line 114
    move-result-object p0

    .line 115
    return-object p0

    .line 116
    :cond_5
    instance-of v0, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount;

    .line 117
    .line 118
    if-eqz v0, :cond_6

    .line 119
    .line 120
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 121
    .line 122
    .line 123
    sget-object v0, Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount;->Companion:Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount$Companion;

    .line 124
    .line 125
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount$Companion;->serializer()Lbk/c;

    .line 126
    .line 127
    .line 128
    move-result-object v0

    .line 129
    invoke-virtual {v1, v0, p0}, Lgk/c;->d(Lbk/c;Ljava/lang/Object;)Ljava/lang/String;

    .line 130
    .line 131
    .line 132
    move-result-object p0

    .line 133
    return-object p0

    .line 134
    :cond_6
    instance-of v0, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/TosDataRequest;

    .line 135
    .line 136
    if-eqz v0, :cond_7

    .line 137
    .line 138
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 139
    .line 140
    .line 141
    sget-object v0, Lcom/apple/android/music/storeapi/model/responses/icloud/TosDataRequest;->Companion:Lcom/apple/android/music/storeapi/model/responses/icloud/TosDataRequest$Companion;

    .line 142
    .line 143
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/model/responses/icloud/TosDataRequest$Companion;->serializer()Lbk/c;

    .line 144
    .line 145
    .line 146
    move-result-object v0

    .line 147
    invoke-virtual {v1, v0, p0}, Lgk/c;->d(Lbk/c;Ljava/lang/Object;)Ljava/lang/String;

    .line 148
    .line 149
    .line 150
    move-result-object p0

    .line 151
    return-object p0

    .line 152
    :cond_7
    instance-of v0, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;

    .line 153
    .line 154
    if-eqz v0, :cond_8

    .line 155
    .line 156
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 157
    .line 158
    .line 159
    sget-object v0, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;->Companion:Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember$Companion;

    .line 160
    .line 161
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember$Companion;->serializer()Lbk/c;

    .line 162
    .line 163
    .line 164
    move-result-object v0

    .line 165
    invoke-virtual {v1, v0, p0}, Lgk/c;->d(Lbk/c;Ljava/lang/Object;)Ljava/lang/String;

    .line 166
    .line 167
    .line 168
    move-result-object p0

    .line 169
    return-object p0

    .line 170
    :cond_8
    instance-of v0, p0, Lva/c;

    .line 171
    .line 172
    if-eqz v0, :cond_9

    .line 173
    .line 174
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 175
    .line 176
    .line 177
    sget-object v0, Lva/c;->Companion:Lva/c$b;

    .line 178
    .line 179
    invoke-virtual {v0}, Lva/c$b;->serializer()Lbk/c;

    .line 180
    .line 181
    .line 182
    move-result-object v0

    .line 183
    invoke-virtual {v1, v0, p0}, Lgk/c;->d(Lbk/c;Ljava/lang/Object;)Ljava/lang/String;

    .line 184
    .line 185
    .line 186
    move-result-object p0

    .line 187
    return-object p0

    .line 188
    :cond_9
    instance-of v0, p0, Lcom/apple/android/music/model/notifications/Payload;

    .line 189
    .line 190
    sget-object v1, Lcom/apple/android/music/utils/B0;->c:Lgk/r;

    .line 191
    .line 192
    if-eqz v0, :cond_a

    .line 193
    .line 194
    new-instance v0, Lbk/f;

    .line 195
    .line 196
    sget-object v2, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 197
    .line 198
    const-class v3, Lcom/apple/android/music/model/notifications/Payload;

    .line 199
    .line 200
    invoke-virtual {v2, v3}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 201
    .line 202
    .line 203
    move-result-object v2

    .line 204
    invoke-direct {v0, v2}, Lbk/f;-><init>(Lvi/d;)V

    .line 205
    .line 206
    .line 207
    invoke-virtual {v1, v0, p0}, Lgk/c;->d(Lbk/c;Ljava/lang/Object;)Ljava/lang/String;

    .line 208
    .line 209
    .line 210
    move-result-object p0

    .line 211
    return-object p0

    .line 212
    :cond_a
    instance-of v0, p0, Lcom/apple/android/music/pushnotifications/PendingDialog;

    .line 213
    .line 214
    if-eqz v0, :cond_b

    .line 215
    .line 216
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 217
    .line 218
    .line 219
    sget-object v0, Lcom/apple/android/music/pushnotifications/PendingDialog;->Companion:Lcom/apple/android/music/pushnotifications/PendingDialog$Companion;

    .line 220
    .line 221
    invoke-virtual {v0}, Lcom/apple/android/music/pushnotifications/PendingDialog$Companion;->serializer()Lbk/c;

    .line 222
    .line 223
    .line 224
    move-result-object v0

    .line 225
    invoke-virtual {v1, v0, p0}, Lgk/c;->d(Lbk/c;Ljava/lang/Object;)Ljava/lang/String;

    .line 226
    .line 227
    .line 228
    move-result-object p0

    .line 229
    return-object p0

    .line 230
    :cond_b
    new-instance v0, Lbk/i;

    .line 231
    .line 232
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 233
    .line 234
    .line 235
    move-result-object p0

    .line 236
    invoke-virtual {p0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 237
    .line 238
    .line 239
    move-result-object p0

    .line 240
    const-string v1, "Serializer not found for class \'"

    .line 241
    .line 242
    const-string v2, "\'."

    .line 243
    .line 244
    invoke-static {v1, p0, v2}, LF9/j;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 245
    .line 246
    .line 247
    move-result-object p0

    .line 248
    invoke-direct {v0, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 249
    .line 250
    .line 251
    throw v0
.end method
