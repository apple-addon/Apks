.class public final Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel$d;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LQj/h;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->loadDataFromRepo(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "LQj/h;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel$d;->a:Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 9

    .line 1
    const/4 p2, 0x1

    .line 2
    check-cast p1, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 3
    .line 4
    invoke-static {}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->access$getTAG$cp()Ljava/lang/String;

    .line 5
    .line 6
    .line 7
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel$d;->a:Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;

    .line 11
    .line 12
    if-eqz p1, :cond_0

    .line 13
    .line 14
    invoke-virtual {p0, p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->setPageResponse(Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;)V

    .line 15
    .line 16
    .line 17
    :cond_0
    const/4 v0, 0x0

    .line 18
    if-eqz p1, :cond_1

    .line 19
    .line 20
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    goto :goto_0

    .line 25
    :cond_1
    move-object v1, v0

    .line 26
    :goto_0
    if-eqz v1, :cond_1b

    .line 27
    .line 28
    array-length v2, v1

    .line 29
    if-nez v2, :cond_2

    .line 30
    .line 31
    goto/16 :goto_10

    .line 32
    .line 33
    :cond_2
    invoke-static {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->access$getMetricsPageRenderEvent$p(Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;)Lcom/apple/android/music/figarometrics/events/PageRenderEvent;

    .line 34
    .line 35
    .line 36
    move-result-object v2

    .line 37
    const/4 v3, 0x0

    .line 38
    if-eqz v2, :cond_4

    .line 39
    .line 40
    if-eqz p1, :cond_3

    .line 41
    .line 42
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getFromCache()Ljava/lang/Boolean;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    if-eqz p1, :cond_3

    .line 47
    .line 48
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 49
    .line 50
    .line 51
    move-result p1

    .line 52
    goto :goto_1

    .line 53
    :cond_3
    move p1, v3

    .line 54
    :goto_1
    invoke-virtual {v2, p1}, Lcom/apple/android/music/figarometrics/events/PageRenderEvent;->setPrimaryDataResponseCached(Z)V

    .line 55
    .line 56
    .line 57
    :cond_4
    aget-object p1, v1, v3

    .line 58
    .line 59
    instance-of v2, p1, Lcom/apple/android/music/mediaapi/models/Album;

    .line 60
    .line 61
    if-eqz v2, :cond_5

    .line 62
    .line 63
    check-cast p1, Lcom/apple/android/music/mediaapi/models/Album;

    .line 64
    .line 65
    goto :goto_2

    .line 66
    :cond_5
    move-object p1, v0

    .line 67
    :goto_2
    invoke-virtual {p0, p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->setData(Lcom/apple/android/music/mediaapi/models/Album;)V

    .line 68
    .line 69
    .line 70
    aget-object p1, v1, v3

    .line 71
    .line 72
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 73
    .line 74
    .line 75
    move-result-object p1

    .line 76
    if-eqz p1, :cond_6

    .line 77
    .line 78
    const-string v1, "tracks"

    .line 79
    .line 80
    invoke-interface {p1, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 81
    .line 82
    .line 83
    move-result-object p1

    .line 84
    check-cast p1, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 85
    .line 86
    if-eqz p1, :cond_6

    .line 87
    .line 88
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getIdsToIndex()Ljava/util/Map;

    .line 89
    .line 90
    .line 91
    move-result-object p1

    .line 92
    goto :goto_3

    .line 93
    :cond_6
    move-object p1, v0

    .line 94
    :goto_3
    invoke-virtual {p0, p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->setIdsToIndex(Ljava/util/Map;)V

    .line 95
    .line 96
    .line 97
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->getUrl()Ljava/lang/String;

    .line 98
    .line 99
    .line 100
    move-result-object p1

    .line 101
    if-nez p1, :cond_8

    .line 102
    .line 103
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->getData()Lcom/apple/android/music/mediaapi/models/Album;

    .line 104
    .line 105
    .line 106
    move-result-object p1

    .line 107
    if-eqz p1, :cond_7

    .line 108
    .line 109
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getUrl()Ljava/lang/String;

    .line 110
    .line 111
    .line 112
    move-result-object p1

    .line 113
    goto :goto_4

    .line 114
    :cond_7
    move-object p1, v0

    .line 115
    :goto_4
    invoke-virtual {p0, p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->setUrl(Ljava/lang/String;)V

    .line 116
    .line 117
    .line 118
    :cond_8
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->getData()Lcom/apple/android/music/mediaapi/models/Album;

    .line 119
    .line 120
    .line 121
    move-result-object p1

    .line 122
    if-eqz p1, :cond_15

    .line 123
    .line 124
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 125
    .line 126
    .line 127
    move-result-object p1

    .line 128
    if-eqz p1, :cond_15

    .line 129
    .line 130
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->getInMyLibrary()Z

    .line 131
    .line 132
    .line 133
    move-result p1

    .line 134
    if-ne p1, p2, :cond_15

    .line 135
    .line 136
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->getData()Lcom/apple/android/music/mediaapi/models/Album;

    .line 137
    .line 138
    .line 139
    move-result-object p1

    .line 140
    if-eqz p1, :cond_14

    .line 141
    .line 142
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/Album;->getTrackEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 143
    .line 144
    .line 145
    move-result-object p1

    .line 146
    if-eqz p1, :cond_14

    .line 147
    .line 148
    new-instance v1, Ljava/util/ArrayList;

    .line 149
    .line 150
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 151
    .line 152
    .line 153
    array-length v2, p1

    .line 154
    move v4, v3

    .line 155
    :goto_5
    if-ge v4, v2, :cond_16

    .line 156
    .line 157
    aget-object v5, p1, v4

    .line 158
    .line 159
    const-string v6, "<this>"

    .line 160
    .line 161
    invoke-static {v5, v6}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 162
    .line 163
    .line 164
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 165
    .line 166
    .line 167
    move-result-object v6

    .line 168
    if-eqz v6, :cond_9

    .line 169
    .line 170
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getOffers()Ljava/util/Map;

    .line 171
    .line 172
    .line 173
    move-result-object v6

    .line 174
    goto :goto_6

    .line 175
    :cond_9
    move-object v6, v0

    .line 176
    :goto_6
    if-nez v6, :cond_b

    .line 177
    .line 178
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 179
    .line 180
    .line 181
    move-result-object v6

    .line 182
    if-eqz v6, :cond_a

    .line 183
    .line 184
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getPlayParams()Lcom/apple/android/music/mediaapi/models/internals/PlayParams;

    .line 185
    .line 186
    .line 187
    move-result-object v6

    .line 188
    goto :goto_7

    .line 189
    :cond_a
    move-object v6, v0

    .line 190
    :goto_7
    if-nez v6, :cond_b

    .line 191
    .line 192
    goto :goto_d

    .line 193
    :cond_b
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 194
    .line 195
    .line 196
    move-result-object v6

    .line 197
    instance-of v7, v6, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;

    .line 198
    .line 199
    if-eqz v7, :cond_c

    .line 200
    .line 201
    check-cast v6, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;

    .line 202
    .line 203
    goto :goto_8

    .line 204
    :cond_c
    move-object v6, v0

    .line 205
    :goto_8
    if-eqz v6, :cond_d

    .line 206
    .line 207
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;->isAvailable()Z

    .line 208
    .line 209
    .line 210
    move-result v6

    .line 211
    goto :goto_9

    .line 212
    :cond_d
    move v6, v3

    .line 213
    :goto_9
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 214
    .line 215
    .line 216
    move-result-object v7

    .line 217
    if-eqz v7, :cond_e

    .line 218
    .line 219
    invoke-virtual {v7}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getOffers()Ljava/util/Map;

    .line 220
    .line 221
    .line 222
    move-result-object v7

    .line 223
    if-eqz v7, :cond_e

    .line 224
    .line 225
    const-string v8, "subscription"

    .line 226
    .line 227
    invoke-interface {v7, v8}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 228
    .line 229
    .line 230
    move-result v7

    .line 231
    goto :goto_a

    .line 232
    :cond_e
    move v7, v3

    .line 233
    :goto_a
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 234
    .line 235
    .line 236
    move-result-object v8

    .line 237
    if-eqz v8, :cond_f

    .line 238
    .line 239
    invoke-virtual {v8}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getPlayParams()Lcom/apple/android/music/mediaapi/models/internals/PlayParams;

    .line 240
    .line 241
    .line 242
    move-result-object v8

    .line 243
    goto :goto_b

    .line 244
    :cond_f
    move-object v8, v0

    .line 245
    :goto_b
    if-eqz v8, :cond_10

    .line 246
    .line 247
    move v8, p2

    .line 248
    goto :goto_c

    .line 249
    :cond_10
    move v8, v3

    .line 250
    :goto_c
    if-nez v7, :cond_11

    .line 251
    .line 252
    if-eqz v8, :cond_12

    .line 253
    .line 254
    :cond_11
    if-nez v6, :cond_12

    .line 255
    .line 256
    goto :goto_e

    .line 257
    :cond_12
    :goto_d
    move-object v5, v0

    .line 258
    :goto_e
    if-eqz v5, :cond_13

    .line 259
    .line 260
    invoke-virtual {v1, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 261
    .line 262
    .line 263
    :cond_13
    add-int/2addr v4, p2

    .line 264
    goto :goto_5

    .line 265
    :cond_14
    move-object v1, v0

    .line 266
    goto :goto_f

    .line 267
    :cond_15
    sget-object v1, Lbi/x;->a:Lbi/x;

    .line 268
    .line 269
    :cond_16
    :goto_f
    if-eqz v1, :cond_17

    .line 270
    .line 271
    move-object p1, v1

    .line 272
    check-cast p1, Ljava/util/Collection;

    .line 273
    .line 274
    invoke-interface {p1}, Ljava/util/Collection;->isEmpty()Z

    .line 275
    .line 276
    .line 277
    move-result p1

    .line 278
    xor-int/2addr p1, p2

    .line 279
    if-ne p1, p2, :cond_17

    .line 280
    .line 281
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 282
    .line 283
    .line 284
    move-result-object p1

    .line 285
    if-eqz p1, :cond_17

    .line 286
    .line 287
    check-cast p1, Lcom/apple/android/medialibrary/library/a;

    .line 288
    .line 289
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/library/a;->isReady()Z

    .line 290
    .line 291
    .line 292
    move-result p1

    .line 293
    if-ne p1, p2, :cond_17

    .line 294
    .line 295
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 296
    .line 297
    .line 298
    move-result-object p1

    .line 299
    new-instance p2, Lcom/apple/android/music/collection/mediaapi/viewmodel/e;

    .line 300
    .line 301
    invoke-direct {p2, v1, p0, v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/e;-><init>(Ljava/util/List;Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;Lkotlin/coroutines/Continuation;)V

    .line 302
    .line 303
    .line 304
    const/4 v1, 0x3

    .line 305
    invoke-static {p1, v0, v0, p2, v1}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 306
    .line 307
    .line 308
    :cond_17
    invoke-static {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->access$getMetricsPageRenderEvent$p(Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;)Lcom/apple/android/music/figarometrics/events/PageRenderEvent;

    .line 309
    .line 310
    .line 311
    move-result-object p1

    .line 312
    if-eqz p1, :cond_18

    .line 313
    .line 314
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 315
    .line 316
    .line 317
    move-result-wide v0

    .line 318
    invoke-virtual {p1, v0, v1}, Lcom/apple/android/music/figarometrics/events/PageRenderEvent;->setPrimaryDataParseEndTime(J)V

    .line 319
    .line 320
    .line 321
    :cond_18
    invoke-static {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->access$onPageDataSourceInitiated(Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;)V

    .line 322
    .line 323
    .line 324
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->getData()Lcom/apple/android/music/mediaapi/models/Album;

    .line 325
    .line 326
    .line 327
    move-result-object p1

    .line 328
    if-eqz p1, :cond_19

    .line 329
    .line 330
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 331
    .line 332
    .line 333
    move-result-object p1

    .line 334
    if-eqz p1, :cond_19

    .line 335
    .line 336
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getHasExtendedUrls()Ljava/lang/Boolean;

    .line 337
    .line 338
    .line 339
    move-result-object p1

    .line 340
    if-eqz p1, :cond_19

    .line 341
    .line 342
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 343
    .line 344
    .line 345
    move-result v3

    .line 346
    :cond_19
    if-eqz v3, :cond_1a

    .line 347
    .line 348
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->getData()Lcom/apple/android/music/mediaapi/models/Album;

    .line 349
    .line 350
    .line 351
    move-result-object p1

    .line 352
    if-eqz p1, :cond_1a

    .line 353
    .line 354
    sget-object p1, LW9/b;->a:Lcom/apple/android/music/playback/player/fastplayback/FastPlaybackCache;

    .line 355
    .line 356
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 357
    .line 358
    .line 359
    move-result-object p1

    .line 360
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->getData()Lcom/apple/android/music/mediaapi/models/Album;

    .line 361
    .line 362
    .line 363
    move-result-object p2

    .line 364
    invoke-static {p2}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 365
    .line 366
    .line 367
    invoke-static {p1, p2}, LW9/b;->b(LNj/G;Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 368
    .line 369
    .line 370
    :cond_1a
    invoke-static {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->access$submitResponse(Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;)V

    .line 371
    .line 372
    .line 373
    goto :goto_12

    .line 374
    :cond_1b
    :goto_10
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->getData()Lcom/apple/android/music/mediaapi/models/Album;

    .line 375
    .line 376
    .line 377
    move-result-object p1

    .line 378
    if-nez p1, :cond_1c

    .line 379
    .line 380
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->getErrorLiveData()Landroidx/lifecycle/MutableLiveData;

    .line 381
    .line 382
    .line 383
    move-result-object p1

    .line 384
    new-instance p2, Lcom/apple/android/music/collection/mediaapi/viewmodel/i;

    .line 385
    .line 386
    sget-object v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/h;->GENERIC_ERROR_WITH_RETRY:Lcom/apple/android/music/collection/mediaapi/viewmodel/h;

    .line 387
    .line 388
    invoke-direct {p2, v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/i;-><init>(Lcom/apple/android/music/collection/mediaapi/viewmodel/h;)V

    .line 389
    .line 390
    .line 391
    invoke-virtual {p1, p2}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 392
    .line 393
    .line 394
    new-instance p1, Lcom/apple/android/music/mediaapi/models/Album;

    .line 395
    .line 396
    invoke-direct {p1}, Lcom/apple/android/music/mediaapi/models/Album;-><init>()V

    .line 397
    .line 398
    .line 399
    invoke-virtual {p0, p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->setData(Lcom/apple/android/music/mediaapi/models/Album;)V

    .line 400
    .line 401
    .line 402
    goto :goto_11

    .line 403
    :cond_1c
    invoke-static {}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->access$getTAG$cp()Ljava/lang/String;

    .line 404
    .line 405
    .line 406
    move-result-object p1

    .line 407
    new-instance p2, Ljava/lang/Throwable;

    .line 408
    .line 409
    invoke-direct {p2}, Ljava/lang/Throwable;-><init>()V

    .line 410
    .line 411
    .line 412
    invoke-virtual {p2}, Ljava/lang/Throwable;->fillInStackTrace()Ljava/lang/Throwable;

    .line 413
    .line 414
    .line 415
    move-result-object p2

    .line 416
    const-string v0, "MediaApi response is null or empty. Displaying previously cached album data instead."

    .line 417
    .line 418
    invoke-static {p1, v0, p2}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 419
    .line 420
    .line 421
    move-result p1

    .line 422
    invoke-static {p1}, LNj/K;->c(I)V

    .line 423
    .line 424
    .line 425
    :goto_11
    invoke-static {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->access$submitResponse(Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;)V

    .line 426
    .line 427
    .line 428
    :goto_12
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 429
    .line 430
    return-object p0
.end method
