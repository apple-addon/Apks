.class public final Lcom/apple/android/music/playback/model/StoreMediaItemParser;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field private static final RELEASE_DATE_FORMAT:Ljava/text/DateFormat;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Ljava/text/SimpleDateFormat;

    .line 2
    .line 3
    const-string v1, "yyyy-MM-dd"

    .line 4
    .line 5
    sget-object v2, Ljava/util/Locale;->US:Ljava/util/Locale;

    .line 6
    .line 7
    invoke-direct {v0, v1, v2}, Ljava/text/SimpleDateFormat;-><init>(Ljava/lang/String;Ljava/util/Locale;)V

    .line 8
    .line 9
    .line 10
    sput-object v0, Lcom/apple/android/music/playback/model/StoreMediaItemParser;->RELEASE_DATE_FORMAT:Ljava/text/DateFormat;

    .line 11
    .line 12
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static deserializeFromJson(Landroid/util/JsonReader;)Lcom/apple/android/music/playback/model/StoreMediaItemContainer;
    .locals 12
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Landroid/util/JsonReader;->peek()Landroid/util/JsonToken;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Landroid/util/JsonToken;->BEGIN_OBJECT:Landroid/util/JsonToken;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    const/4 v3, 0x0

    .line 9
    if-eq v0, v1, :cond_0

    .line 10
    .line 11
    new-instance p0, Lcom/apple/android/music/playback/model/StoreMediaItemContainer;

    .line 12
    .line 13
    sget-object v0, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 14
    .line 15
    invoke-direct {p0, v3, v2, v0}, Lcom/apple/android/music/playback/model/StoreMediaItemContainer;-><init>(ILjava/lang/String;Ljava/util/List;)V

    .line 16
    .line 17
    .line 18
    return-object p0

    .line 19
    :cond_0
    new-instance v0, Lcom/apple/android/music/playback/model/StoreMediaItem;

    .line 20
    .line 21
    invoke-direct {v0}, Lcom/apple/android/music/playback/model/StoreMediaItem;-><init>()V

    .line 22
    .line 23
    .line 24
    sget-object v1, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 25
    .line 26
    sget-object v4, Ljava/util/Collections;->EMPTY_MAP:Ljava/util/Map;

    .line 27
    .line 28
    invoke-virtual {p0}, Landroid/util/JsonReader;->beginObject()V

    .line 29
    .line 30
    .line 31
    move v5, v3

    .line 32
    :cond_1
    :goto_0
    invoke-virtual {p0}, Landroid/util/JsonReader;->hasNext()Z

    .line 33
    .line 34
    .line 35
    move-result v6

    .line 36
    if-eqz v6, :cond_1b

    .line 37
    .line 38
    invoke-virtual {p0}, Landroid/util/JsonReader;->nextName()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v6

    .line 42
    const-string v7, "id"

    .line 43
    .line 44
    invoke-virtual {v7, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 45
    .line 46
    .line 47
    move-result v7

    .line 48
    if-eqz v7, :cond_2

    .line 49
    .line 50
    invoke-static {p0}, Lcom/apple/android/music/playback/model/StoreMediaItemParser;->nextString(Landroid/util/JsonReader;)Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object v6

    .line 54
    iput-object v6, v0, Lcom/apple/android/music/playback/model/StoreMediaItem;->id:Ljava/lang/String;

    .line 55
    .line 56
    goto :goto_0

    .line 57
    :cond_2
    const-string v7, "kind"

    .line 58
    .line 59
    invoke-virtual {v7, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 60
    .line 61
    .line 62
    move-result v7

    .line 63
    if-eqz v7, :cond_3

    .line 64
    .line 65
    invoke-static {p0}, Lcom/apple/android/music/playback/model/StoreMediaItemParser;->nextString(Landroid/util/JsonReader;)Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object v5

    .line 69
    invoke-static {v5}, Lcom/apple/android/music/playback/model/StoreMediaItemParser;->parseKind(Ljava/lang/String;)I

    .line 70
    .line 71
    .line 72
    move-result v6

    .line 73
    iput v6, v0, Lcom/apple/android/music/playback/model/StoreMediaItem;->type:I

    .line 74
    .line 75
    invoke-static {v5}, Lcom/apple/android/music/playback/model/StoreMediaItemParser;->parseContainerKind(Ljava/lang/String;)I

    .line 76
    .line 77
    .line 78
    move-result v5

    .line 79
    goto :goto_0

    .line 80
    :cond_3
    const-string v7, "name"

    .line 81
    .line 82
    invoke-virtual {v7, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 83
    .line 84
    .line 85
    move-result v7

    .line 86
    if-eqz v7, :cond_4

    .line 87
    .line 88
    invoke-static {p0}, Lcom/apple/android/music/playback/model/StoreMediaItemParser;->nextString(Landroid/util/JsonReader;)Ljava/lang/String;

    .line 89
    .line 90
    .line 91
    move-result-object v6

    .line 92
    iput-object v6, v0, Lcom/apple/android/music/playback/model/StoreMediaItem;->title:Ljava/lang/String;

    .line 93
    .line 94
    goto :goto_0

    .line 95
    :cond_4
    const-string v7, "collectionId"

    .line 96
    .line 97
    invoke-virtual {v7, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 98
    .line 99
    .line 100
    move-result v7

    .line 101
    if-eqz v7, :cond_5

    .line 102
    .line 103
    invoke-static {p0}, Lcom/apple/android/music/playback/model/StoreMediaItemParser;->nextString(Landroid/util/JsonReader;)Ljava/lang/String;

    .line 104
    .line 105
    .line 106
    move-result-object v6

    .line 107
    iput-object v6, v0, Lcom/apple/android/music/playback/model/StoreMediaItem;->albumId:Ljava/lang/String;

    .line 108
    .line 109
    goto :goto_0

    .line 110
    :cond_5
    const-string v7, "collectionName"

    .line 111
    .line 112
    invoke-virtual {v7, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 113
    .line 114
    .line 115
    move-result v7

    .line 116
    if-eqz v7, :cond_6

    .line 117
    .line 118
    invoke-static {p0}, Lcom/apple/android/music/playback/model/StoreMediaItemParser;->nextString(Landroid/util/JsonReader;)Ljava/lang/String;

    .line 119
    .line 120
    .line 121
    move-result-object v6

    .line 122
    iput-object v6, v0, Lcom/apple/android/music/playback/model/StoreMediaItem;->albumTitle:Ljava/lang/String;

    .line 123
    .line 124
    goto :goto_0

    .line 125
    :cond_6
    const-string v7, "artistId"

    .line 126
    .line 127
    invoke-virtual {v7, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 128
    .line 129
    .line 130
    move-result v7

    .line 131
    if-eqz v7, :cond_7

    .line 132
    .line 133
    invoke-static {p0}, Lcom/apple/android/music/playback/model/StoreMediaItemParser;->nextString(Landroid/util/JsonReader;)Ljava/lang/String;

    .line 134
    .line 135
    .line 136
    move-result-object v6

    .line 137
    iput-object v6, v0, Lcom/apple/android/music/playback/model/StoreMediaItem;->artistId:Ljava/lang/String;

    .line 138
    .line 139
    goto :goto_0

    .line 140
    :cond_7
    const-string v7, "artistName"

    .line 141
    .line 142
    invoke-virtual {v7, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 143
    .line 144
    .line 145
    move-result v7

    .line 146
    if-eqz v7, :cond_8

    .line 147
    .line 148
    invoke-static {p0}, Lcom/apple/android/music/playback/model/StoreMediaItemParser;->nextString(Landroid/util/JsonReader;)Ljava/lang/String;

    .line 149
    .line 150
    .line 151
    move-result-object v6

    .line 152
    iput-object v6, v0, Lcom/apple/android/music/playback/model/StoreMediaItem;->artistName:Ljava/lang/String;

    .line 153
    .line 154
    goto :goto_0

    .line 155
    :cond_8
    const-string v7, "url"

    .line 156
    .line 157
    invoke-virtual {v7, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 158
    .line 159
    .line 160
    move-result v7

    .line 161
    if-eqz v7, :cond_9

    .line 162
    .line 163
    invoke-static {p0}, Lcom/apple/android/music/playback/model/StoreMediaItemParser;->nextString(Landroid/util/JsonReader;)Ljava/lang/String;

    .line 164
    .line 165
    .line 166
    move-result-object v6

    .line 167
    iput-object v6, v0, Lcom/apple/android/music/playback/model/StoreMediaItem;->url:Ljava/lang/String;

    .line 168
    .line 169
    goto/16 :goto_0

    .line 170
    .line 171
    :cond_9
    const-string v7, "artwork"

    .line 172
    .line 173
    invoke-virtual {v7, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 174
    .line 175
    .line 176
    move-result v7

    .line 177
    if-eqz v7, :cond_a

    .line 178
    .line 179
    invoke-static {p0}, Lcom/apple/android/music/playback/model/StoreMediaItemParser;->parseArtwork(Landroid/util/JsonReader;)Lcom/apple/android/music/playback/model/ArtworkParse;

    .line 180
    .line 181
    .line 182
    move-result-object v6

    .line 183
    if-eqz v6, :cond_1

    .line 184
    .line 185
    iget-object v7, v6, Lcom/apple/android/music/playback/model/ArtworkParse;->artworkURL:Ljava/lang/String;

    .line 186
    .line 187
    iput-object v7, v0, Lcom/apple/android/music/playback/model/StoreMediaItem;->artworkUrl:Ljava/lang/String;

    .line 188
    .line 189
    iget v6, v6, Lcom/apple/android/music/playback/model/ArtworkParse;->artworkBGColor:I

    .line 190
    .line 191
    iput v6, v0, Lcom/apple/android/music/playback/model/StoreMediaItem;->artworkBgColor:I

    .line 192
    .line 193
    goto/16 :goto_0

    .line 194
    .line 195
    :cond_a
    const-string v7, "genreNames"

    .line 196
    .line 197
    invoke-virtual {v7, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 198
    .line 199
    .line 200
    move-result v7

    .line 201
    if-eqz v7, :cond_b

    .line 202
    .line 203
    invoke-static {p0}, Lcom/apple/android/music/playback/model/StoreMediaItemParser;->parseGenreNames(Landroid/util/JsonReader;)Ljava/lang/String;

    .line 204
    .line 205
    .line 206
    move-result-object v6

    .line 207
    iput-object v6, v0, Lcom/apple/android/music/playback/model/StoreMediaItem;->genreName:Ljava/lang/String;

    .line 208
    .line 209
    goto/16 :goto_0

    .line 210
    .line 211
    :cond_b
    const-string v7, "genres"

    .line 212
    .line 213
    invoke-virtual {v7, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 214
    .line 215
    .line 216
    move-result v7

    .line 217
    if-eqz v7, :cond_c

    .line 218
    .line 219
    invoke-static {p0}, Lcom/apple/android/music/playback/model/StoreMediaItemParser;->parseGenres(Landroid/util/JsonReader;)Ljava/lang/String;

    .line 220
    .line 221
    .line 222
    move-result-object v6

    .line 223
    iput-object v6, v0, Lcom/apple/android/music/playback/model/StoreMediaItem;->genreName:Ljava/lang/String;

    .line 224
    .line 225
    goto/16 :goto_0

    .line 226
    .line 227
    :cond_c
    const-string v7, "composer"

    .line 228
    .line 229
    invoke-virtual {v7, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 230
    .line 231
    .line 232
    move-result v7

    .line 233
    if-eqz v7, :cond_d

    .line 234
    .line 235
    invoke-static {p0}, Lcom/apple/android/music/playback/model/StoreMediaItemParser;->parseComposer(Landroid/util/JsonReader;)Ljava/lang/String;

    .line 236
    .line 237
    .line 238
    move-result-object v6

    .line 239
    iput-object v6, v0, Lcom/apple/android/music/playback/model/StoreMediaItem;->composerName:Ljava/lang/String;

    .line 240
    .line 241
    goto/16 :goto_0

    .line 242
    .line 243
    :cond_d
    const-string v7, "offers"

    .line 244
    .line 245
    invoke-virtual {v7, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 246
    .line 247
    .line 248
    move-result v7

    .line 249
    if-eqz v7, :cond_e

    .line 250
    .line 251
    invoke-static {p0, v0}, Lcom/apple/android/music/playback/model/StoreMediaItemParser;->parseOffers(Landroid/util/JsonReader;Lcom/apple/android/music/playback/model/StoreMediaItem;)V

    .line 252
    .line 253
    .line 254
    goto/16 :goto_0

    .line 255
    .line 256
    :cond_e
    const-string v7, "releaseDate"

    .line 257
    .line 258
    invoke-virtual {v7, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 259
    .line 260
    .line 261
    move-result v7

    .line 262
    if-eqz v7, :cond_f

    .line 263
    .line 264
    invoke-static {p0}, Lcom/apple/android/music/playback/model/StoreMediaItemParser;->parseReleaseDate(Landroid/util/JsonReader;)Ljava/util/Date;

    .line 265
    .line 266
    .line 267
    move-result-object v6

    .line 268
    iput-object v6, v0, Lcom/apple/android/music/playback/model/StoreMediaItem;->releaseDate:Ljava/util/Date;

    .line 269
    .line 270
    goto/16 :goto_0

    .line 271
    .line 272
    :cond_f
    const-string v7, "trackNumber"

    .line 273
    .line 274
    invoke-virtual {v7, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 275
    .line 276
    .line 277
    move-result v7

    .line 278
    if-eqz v7, :cond_10

    .line 279
    .line 280
    invoke-static {p0, v3}, Lcom/apple/android/music/playback/model/StoreMediaItemParser;->nextInt(Landroid/util/JsonReader;I)I

    .line 281
    .line 282
    .line 283
    move-result v6

    .line 284
    iput v6, v0, Lcom/apple/android/music/playback/model/StoreMediaItem;->albumTrackNumber:I

    .line 285
    .line 286
    goto/16 :goto_0

    .line 287
    .line 288
    :cond_10
    const-string v7, "trackCount"

    .line 289
    .line 290
    invoke-virtual {v7, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 291
    .line 292
    .line 293
    move-result v7

    .line 294
    if-eqz v7, :cond_11

    .line 295
    .line 296
    invoke-static {p0, v3}, Lcom/apple/android/music/playback/model/StoreMediaItemParser;->nextInt(Landroid/util/JsonReader;I)I

    .line 297
    .line 298
    .line 299
    move-result v6

    .line 300
    iput v6, v0, Lcom/apple/android/music/playback/model/StoreMediaItem;->albumTrackCount:I

    .line 301
    .line 302
    goto/16 :goto_0

    .line 303
    .line 304
    :cond_11
    const-string v7, "discNumber"

    .line 305
    .line 306
    invoke-virtual {v7, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 307
    .line 308
    .line 309
    move-result v7

    .line 310
    if-eqz v7, :cond_12

    .line 311
    .line 312
    invoke-static {p0, v3}, Lcom/apple/android/music/playback/model/StoreMediaItemParser;->nextInt(Landroid/util/JsonReader;I)I

    .line 313
    .line 314
    .line 315
    move-result v6

    .line 316
    iput v6, v0, Lcom/apple/android/music/playback/model/StoreMediaItem;->albumDiscNumber:I

    .line 317
    .line 318
    goto/16 :goto_0

    .line 319
    .line 320
    :cond_12
    const-string v7, "hasLyrics"

    .line 321
    .line 322
    invoke-virtual {v7, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 323
    .line 324
    .line 325
    move-result v7

    .line 326
    if-eqz v7, :cond_13

    .line 327
    .line 328
    invoke-static {p0, v3}, Lcom/apple/android/music/playback/model/StoreMediaItemParser;->nextBoolean(Landroid/util/JsonReader;Z)Z

    .line 329
    .line 330
    .line 331
    move-result v6

    .line 332
    iput-boolean v6, v0, Lcom/apple/android/music/playback/model/StoreMediaItem;->lyricsAvailable:Z

    .line 333
    .line 334
    goto/16 :goto_0

    .line 335
    .line 336
    :cond_13
    const-string v7, "contentRatingsBySystem"

    .line 337
    .line 338
    invoke-virtual {v7, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 339
    .line 340
    .line 341
    move-result v7

    .line 342
    if-eqz v7, :cond_14

    .line 343
    .line 344
    invoke-static {p0}, Lcom/apple/android/music/playback/model/StoreMediaItemParser;->parseContentRatings(Landroid/util/JsonReader;)I

    .line 345
    .line 346
    .line 347
    move-result v6

    .line 348
    iput v6, v0, Lcom/apple/android/music/playback/model/StoreMediaItem;->explicitContentRating:I

    .line 349
    .line 350
    goto/16 :goto_0

    .line 351
    .line 352
    :cond_14
    const-string v7, "duration"

    .line 353
    .line 354
    invoke-virtual {v7, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 355
    .line 356
    .line 357
    move-result v7

    .line 358
    if-eqz v7, :cond_16

    .line 359
    .line 360
    const-wide/16 v6, -0x1

    .line 361
    .line 362
    invoke-static {p0, v6, v7}, Lcom/apple/android/music/playback/model/StoreMediaItemParser;->nextLong(Landroid/util/JsonReader;J)J

    .line 363
    .line 364
    .line 365
    move-result-wide v8

    .line 366
    const-wide/16 v10, 0x0

    .line 367
    .line 368
    cmp-long v10, v8, v10

    .line 369
    .line 370
    if-lez v10, :cond_15

    .line 371
    .line 372
    const-wide/16 v6, 0x3e8

    .line 373
    .line 374
    mul-long/2addr v8, v6

    .line 375
    iput-wide v8, v0, Lcom/apple/android/music/playback/model/StoreMediaItem;->duration:J

    .line 376
    .line 377
    goto/16 :goto_0

    .line 378
    .line 379
    :cond_15
    iput-wide v6, v0, Lcom/apple/android/music/playback/model/StoreMediaItem;->duration:J

    .line 380
    .line 381
    goto/16 :goto_0

    .line 382
    .line 383
    :cond_16
    const-string v7, "childrenIds"

    .line 384
    .line 385
    invoke-virtual {v7, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 386
    .line 387
    .line 388
    move-result v7

    .line 389
    if-eqz v7, :cond_17

    .line 390
    .line 391
    invoke-static {p0}, Lcom/apple/android/music/playback/model/StoreMediaItemParser;->parseChildrenIds(Landroid/util/JsonReader;)Ljava/util/List;

    .line 392
    .line 393
    .line 394
    move-result-object v1

    .line 395
    goto/16 :goto_0

    .line 396
    .line 397
    :cond_17
    const-string v7, "children"

    .line 398
    .line 399
    invoke-virtual {v7, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 400
    .line 401
    .line 402
    move-result v7

    .line 403
    if-eqz v7, :cond_18

    .line 404
    .line 405
    invoke-static {p0}, Lcom/apple/android/music/playback/model/StoreMediaItemParser;->parseChildren(Landroid/util/JsonReader;)Ljava/util/Map;

    .line 406
    .line 407
    .line 408
    move-result-object v4

    .line 409
    goto/16 :goto_0

    .line 410
    .line 411
    :cond_18
    const-string v7, "shouldBookmarkPlayPosition"

    .line 412
    .line 413
    invoke-virtual {v7, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 414
    .line 415
    .line 416
    move-result v7

    .line 417
    if-eqz v7, :cond_19

    .line 418
    .line 419
    invoke-static {p0, v3}, Lcom/apple/android/music/playback/model/StoreMediaItemParser;->nextBoolean(Landroid/util/JsonReader;Z)Z

    .line 420
    .line 421
    .line 422
    move-result v6

    .line 423
    iput-boolean v6, v0, Lcom/apple/android/music/playback/model/StoreMediaItem;->shouldBookmarkPlayPosition:Z

    .line 424
    .line 425
    goto/16 :goto_0

    .line 426
    .line 427
    :cond_19
    const-string v7, "showComposer"

    .line 428
    .line 429
    invoke-virtual {v7, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 430
    .line 431
    .line 432
    move-result v6

    .line 433
    if-eqz v6, :cond_1a

    .line 434
    .line 435
    invoke-static {p0, v3}, Lcom/apple/android/music/playback/model/StoreMediaItemParser;->nextBoolean(Landroid/util/JsonReader;Z)Z

    .line 436
    .line 437
    .line 438
    move-result v6

    .line 439
    iput-boolean v6, v0, Lcom/apple/android/music/playback/model/StoreMediaItem;->shouldShowComposerAsArtist:Z

    .line 440
    .line 441
    goto/16 :goto_0

    .line 442
    .line 443
    :cond_1a
    invoke-virtual {p0}, Landroid/util/JsonReader;->skipValue()V

    .line 444
    .line 445
    .line 446
    goto/16 :goto_0

    .line 447
    .line 448
    :cond_1b
    invoke-virtual {p0}, Landroid/util/JsonReader;->endObject()V

    .line 449
    .line 450
    .line 451
    if-nez v5, :cond_1c

    .line 452
    .line 453
    new-instance p0, Lcom/apple/android/music/playback/model/StoreMediaItemContainer;

    .line 454
    .line 455
    invoke-static {v0}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    .line 456
    .line 457
    .line 458
    move-result-object v0

    .line 459
    invoke-direct {p0, v3, v2, v0}, Lcom/apple/android/music/playback/model/StoreMediaItemContainer;-><init>(ILjava/lang/String;Ljava/util/List;)V

    .line 460
    .line 461
    .line 462
    return-object p0

    .line 463
    :cond_1c
    new-instance p0, Ljava/util/ArrayList;

    .line 464
    .line 465
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 466
    .line 467
    .line 468
    move-result v2

    .line 469
    invoke-direct {p0, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 470
    .line 471
    .line 472
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 473
    .line 474
    .line 475
    move-result-object v1

    .line 476
    :cond_1d
    :goto_1
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 477
    .line 478
    .line 479
    move-result v2

    .line 480
    if-eqz v2, :cond_22

    .line 481
    .line 482
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 483
    .line 484
    .line 485
    move-result-object v2

    .line 486
    check-cast v2, Ljava/lang/String;

    .line 487
    .line 488
    invoke-interface {v4, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 489
    .line 490
    .line 491
    move-result-object v2

    .line 492
    check-cast v2, Lcom/apple/android/music/playback/model/StoreMediaItem;

    .line 493
    .line 494
    if-eqz v2, :cond_1d

    .line 495
    .line 496
    iget-object v3, v2, Lcom/apple/android/music/playback/model/StoreMediaItem;->artworkUrl:Ljava/lang/String;

    .line 497
    .line 498
    if-nez v3, :cond_1e

    .line 499
    .line 500
    iget-object v3, v0, Lcom/apple/android/music/playback/model/StoreMediaItem;->artworkUrl:Ljava/lang/String;

    .line 501
    .line 502
    iput-object v3, v2, Lcom/apple/android/music/playback/model/StoreMediaItem;->artworkUrl:Ljava/lang/String;

    .line 503
    .line 504
    :cond_1e
    iget-object v3, v0, Lcom/apple/android/music/playback/model/StoreMediaItem;->artistName:Ljava/lang/String;

    .line 505
    .line 506
    if-eqz v3, :cond_1f

    .line 507
    .line 508
    iput-object v3, v2, Lcom/apple/android/music/playback/model/StoreMediaItem;->albumArtistName:Ljava/lang/String;

    .line 509
    .line 510
    :cond_1f
    iget v3, v0, Lcom/apple/android/music/playback/model/StoreMediaItem;->albumTrackCount:I

    .line 511
    .line 512
    if-eqz v3, :cond_20

    .line 513
    .line 514
    iput v3, v2, Lcom/apple/android/music/playback/model/StoreMediaItem;->albumTrackCount:I

    .line 515
    .line 516
    :cond_20
    iget v3, v2, Lcom/apple/android/music/playback/model/StoreMediaItem;->artworkBgColor:I

    .line 517
    .line 518
    const/4 v6, -0x1

    .line 519
    if-ne v3, v6, :cond_21

    .line 520
    .line 521
    iget v3, v0, Lcom/apple/android/music/playback/model/StoreMediaItem;->artworkBgColor:I

    .line 522
    .line 523
    iput v3, v2, Lcom/apple/android/music/playback/model/StoreMediaItem;->artworkBgColor:I

    .line 524
    .line 525
    :cond_21
    invoke-virtual {p0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 526
    .line 527
    .line 528
    goto :goto_1

    .line 529
    :cond_22
    new-instance v1, Lcom/apple/android/music/playback/model/StoreMediaItemContainer;

    .line 530
    .line 531
    iget-object v0, v0, Lcom/apple/android/music/playback/model/StoreMediaItem;->id:Ljava/lang/String;

    .line 532
    .line 533
    invoke-direct {v1, v5, v0, p0}, Lcom/apple/android/music/playback/model/StoreMediaItemContainer;-><init>(ILjava/lang/String;Ljava/util/List;)V

    .line 534
    .line 535
    .line 536
    return-object v1
.end method

.method private static nextBoolean(Landroid/util/JsonReader;Z)Z
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Landroid/util/JsonReader;->peek()Landroid/util/JsonToken;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Landroid/util/JsonToken;->NULL:Landroid/util/JsonToken;

    .line 6
    .line 7
    if-ne v0, v1, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, Landroid/util/JsonReader;->nextNull()V

    .line 10
    .line 11
    .line 12
    return p1

    .line 13
    :cond_0
    invoke-virtual {p0}, Landroid/util/JsonReader;->nextBoolean()Z

    .line 14
    .line 15
    .line 16
    move-result p0

    .line 17
    return p0
.end method

.method private static nextInt(Landroid/util/JsonReader;I)I
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Landroid/util/JsonReader;->peek()Landroid/util/JsonToken;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Landroid/util/JsonToken;->NULL:Landroid/util/JsonToken;

    .line 6
    .line 7
    if-ne v0, v1, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, Landroid/util/JsonReader;->nextNull()V

    .line 10
    .line 11
    .line 12
    return p1

    .line 13
    :cond_0
    invoke-virtual {p0}, Landroid/util/JsonReader;->nextInt()I

    .line 14
    .line 15
    .line 16
    move-result p0

    .line 17
    return p0
.end method

.method private static nextLong(Landroid/util/JsonReader;J)J
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Landroid/util/JsonReader;->peek()Landroid/util/JsonToken;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Landroid/util/JsonToken;->NULL:Landroid/util/JsonToken;

    .line 6
    .line 7
    if-ne v0, v1, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, Landroid/util/JsonReader;->nextNull()V

    .line 10
    .line 11
    .line 12
    return-wide p1

    .line 13
    :cond_0
    invoke-virtual {p0}, Landroid/util/JsonReader;->nextLong()J

    .line 14
    .line 15
    .line 16
    move-result-wide p0

    .line 17
    return-wide p0
.end method

.method private static nextString(Landroid/util/JsonReader;)Ljava/lang/String;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Landroid/util/JsonReader;->peek()Landroid/util/JsonToken;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Landroid/util/JsonToken;->NULL:Landroid/util/JsonToken;

    .line 6
    .line 7
    if-ne v0, v1, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, Landroid/util/JsonReader;->nextNull()V

    .line 10
    .line 11
    .line 12
    const/4 p0, 0x0

    .line 13
    return-object p0

    .line 14
    :cond_0
    invoke-virtual {p0}, Landroid/util/JsonReader;->nextString()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    return-object p0
.end method

.method private static parseArtBGColor(Ljava/lang/String;)I
    .locals 2

    .line 1
    if-nez p0, :cond_0

    .line 2
    .line 3
    const/4 p0, -0x1

    .line 4
    return p0

    .line 5
    :cond_0
    const/4 v0, 0x0

    .line 6
    invoke-virtual {p0, v0}, Ljava/lang/String;->charAt(I)C

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    const/16 v1, 0x23

    .line 11
    .line 12
    if-ne v0, v1, :cond_1

    .line 13
    .line 14
    invoke-static {p0}, Lcom/google/android/exoplayer2/util/ColorParser;->parseCssColor(Ljava/lang/String;)I

    .line 15
    .line 16
    .line 17
    move-result p0

    .line 18
    return p0

    .line 19
    :cond_1
    const-string v0, "#"

    .line 20
    .line 21
    invoke-virtual {v0, p0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    invoke-static {p0}, Lcom/google/android/exoplayer2/util/ColorParser;->parseCssColor(Ljava/lang/String;)I

    .line 26
    .line 27
    .line 28
    move-result p0

    .line 29
    return p0
.end method

.method private static parseArtwork(Landroid/util/JsonReader;)Lcom/apple/android/music/playback/model/ArtworkParse;
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/apple/android/music/playback/model/ArtworkParse;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/apple/android/music/playback/model/ArtworkParse;-><init>()V

    .line 4
    .line 5
    .line 6
    const/4 v1, -0x1

    .line 7
    iput v1, v0, Lcom/apple/android/music/playback/model/ArtworkParse;->artworkBGColor:I

    .line 8
    .line 9
    invoke-virtual {p0}, Landroid/util/JsonReader;->peek()Landroid/util/JsonToken;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    sget-object v2, Landroid/util/JsonToken;->NULL:Landroid/util/JsonToken;

    .line 14
    .line 15
    if-ne v1, v2, :cond_0

    .line 16
    .line 17
    return-object v0

    .line 18
    :cond_0
    invoke-virtual {p0}, Landroid/util/JsonReader;->beginObject()V

    .line 19
    .line 20
    .line 21
    const/4 v1, 0x0

    .line 22
    move-object v2, v1

    .line 23
    :goto_0
    invoke-virtual {p0}, Landroid/util/JsonReader;->hasNext()Z

    .line 24
    .line 25
    .line 26
    move-result v3

    .line 27
    if-eqz v3, :cond_3

    .line 28
    .line 29
    invoke-virtual {p0}, Landroid/util/JsonReader;->nextName()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v3

    .line 33
    const-string v4, "url"

    .line 34
    .line 35
    invoke-virtual {v4, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 36
    .line 37
    .line 38
    move-result v4

    .line 39
    if-eqz v4, :cond_1

    .line 40
    .line 41
    invoke-static {p0}, Lcom/apple/android/music/playback/model/StoreMediaItemParser;->nextString(Landroid/util/JsonReader;)Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v2

    .line 45
    goto :goto_0

    .line 46
    :cond_1
    const-string v4, "bgColor"

    .line 47
    .line 48
    invoke-virtual {v4, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 49
    .line 50
    .line 51
    move-result v3

    .line 52
    if-eqz v3, :cond_2

    .line 53
    .line 54
    invoke-static {p0}, Lcom/apple/android/music/playback/model/StoreMediaItemParser;->nextString(Landroid/util/JsonReader;)Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object v1

    .line 58
    goto :goto_0

    .line 59
    :cond_2
    invoke-virtual {p0}, Landroid/util/JsonReader;->skipValue()V

    .line 60
    .line 61
    .line 62
    goto :goto_0

    .line 63
    :cond_3
    invoke-virtual {p0}, Landroid/util/JsonReader;->endObject()V

    .line 64
    .line 65
    .line 66
    if-eqz v1, :cond_4

    .line 67
    .line 68
    invoke-virtual {v1}, Ljava/lang/String;->isEmpty()Z

    .line 69
    .line 70
    .line 71
    move-result p0

    .line 72
    if-nez p0, :cond_4

    .line 73
    .line 74
    :try_start_0
    invoke-static {v1}, Lcom/apple/android/music/playback/model/StoreMediaItemParser;->parseArtBGColor(Ljava/lang/String;)I

    .line 75
    .line 76
    .line 77
    move-result p0

    .line 78
    iput p0, v0, Lcom/apple/android/music/playback/model/ArtworkParse;->artworkBGColor:I
    :try_end_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_0

    .line 79
    .line 80
    goto :goto_1

    .line 81
    :catch_0
    move-exception p0

    .line 82
    invoke-virtual {p0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 83
    .line 84
    .line 85
    :cond_4
    :goto_1
    iput-object v2, v0, Lcom/apple/android/music/playback/model/ArtworkParse;->artworkURL:Ljava/lang/String;

    .line 86
    .line 87
    return-object v0
.end method

.method private static parseChildren(Landroid/util/JsonReader;)Ljava/util/Map;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/util/JsonReader;",
            ")",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lcom/apple/android/music/playback/model/StoreMediaItem;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Landroid/util/JsonReader;->peek()Landroid/util/JsonToken;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Landroid/util/JsonToken;->NULL:Landroid/util/JsonToken;

    .line 6
    .line 7
    if-ne v0, v1, :cond_0

    .line 8
    .line 9
    sget-object p0, Ljava/util/Collections;->EMPTY_MAP:Ljava/util/Map;

    .line 10
    .line 11
    return-object p0

    .line 12
    :cond_0
    new-instance v0, LF/a;

    .line 13
    .line 14
    invoke-direct {v0}, LF/a;-><init>()V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p0}, Landroid/util/JsonReader;->beginObject()V

    .line 18
    .line 19
    .line 20
    :cond_1
    :goto_0
    invoke-virtual {p0}, Landroid/util/JsonReader;->hasNext()Z

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    if-eqz v1, :cond_2

    .line 25
    .line 26
    invoke-virtual {p0}, Landroid/util/JsonReader;->nextName()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    invoke-static {p0}, Lcom/apple/android/music/playback/model/StoreMediaItemParser;->deserializeFromJson(Landroid/util/JsonReader;)Lcom/apple/android/music/playback/model/StoreMediaItemContainer;

    .line 31
    .line 32
    .line 33
    move-result-object v2

    .line 34
    iget-object v3, v2, Lcom/apple/android/music/playback/model/StoreMediaItemContainer;->items:Ljava/util/List;

    .line 35
    .line 36
    invoke-interface {v3}, Ljava/util/List;->isEmpty()Z

    .line 37
    .line 38
    .line 39
    move-result v3

    .line 40
    if-nez v3, :cond_1

    .line 41
    .line 42
    iget-object v2, v2, Lcom/apple/android/music/playback/model/StoreMediaItemContainer;->items:Ljava/util/List;

    .line 43
    .line 44
    const/4 v3, 0x0

    .line 45
    invoke-interface {v2, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    move-result-object v2

    .line 49
    check-cast v2, Lcom/apple/android/music/playback/model/StoreMediaItem;

    .line 50
    .line 51
    invoke-virtual {v0, v1, v2}, LF/b0;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 52
    .line 53
    .line 54
    goto :goto_0

    .line 55
    :cond_2
    invoke-virtual {p0}, Landroid/util/JsonReader;->endObject()V

    .line 56
    .line 57
    .line 58
    return-object v0
.end method

.method private static parseChildrenIds(Landroid/util/JsonReader;)Ljava/util/List;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/util/JsonReader;",
            ")",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Landroid/util/JsonReader;->peek()Landroid/util/JsonToken;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Landroid/util/JsonToken;->NULL:Landroid/util/JsonToken;

    .line 6
    .line 7
    if-ne v0, v1, :cond_0

    .line 8
    .line 9
    sget-object p0, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 10
    .line 11
    return-object p0

    .line 12
    :cond_0
    new-instance v0, Ljava/util/ArrayList;

    .line 13
    .line 14
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p0}, Landroid/util/JsonReader;->beginArray()V

    .line 18
    .line 19
    .line 20
    :cond_1
    :goto_0
    invoke-virtual {p0}, Landroid/util/JsonReader;->hasNext()Z

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    if-eqz v1, :cond_2

    .line 25
    .line 26
    invoke-static {p0}, Lcom/apple/android/music/playback/model/StoreMediaItemParser;->nextString(Landroid/util/JsonReader;)Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    if-eqz v1, :cond_1

    .line 31
    .line 32
    invoke-virtual {v1}, Ljava/lang/String;->isEmpty()Z

    .line 33
    .line 34
    .line 35
    move-result v2

    .line 36
    if-nez v2, :cond_1

    .line 37
    .line 38
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 39
    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_2
    invoke-virtual {p0}, Landroid/util/JsonReader;->endArray()V

    .line 43
    .line 44
    .line 45
    return-object v0
.end method

.method private static parseComposer(Landroid/util/JsonReader;)Ljava/lang/String;
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Landroid/util/JsonReader;->peek()Landroid/util/JsonToken;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Landroid/util/JsonToken;->NULL:Landroid/util/JsonToken;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    if-ne v0, v1, :cond_0

    .line 9
    .line 10
    return-object v2

    .line 11
    :cond_0
    invoke-virtual {p0}, Landroid/util/JsonReader;->beginObject()V

    .line 12
    .line 13
    .line 14
    :goto_0
    invoke-virtual {p0}, Landroid/util/JsonReader;->hasNext()Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    if-eqz v0, :cond_2

    .line 19
    .line 20
    invoke-virtual {p0}, Landroid/util/JsonReader;->nextName()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    const-string v1, "name"

    .line 25
    .line 26
    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    if-eqz v0, :cond_1

    .line 31
    .line 32
    invoke-static {p0}, Lcom/apple/android/music/playback/model/StoreMediaItemParser;->nextString(Landroid/util/JsonReader;)Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    move-object v2, v0

    .line 37
    goto :goto_0

    .line 38
    :cond_1
    invoke-virtual {p0}, Landroid/util/JsonReader;->skipValue()V

    .line 39
    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_2
    invoke-virtual {p0}, Landroid/util/JsonReader;->endObject()V

    .line 43
    .line 44
    .line 45
    return-object v2
.end method

.method private static parseContainerKind(Ljava/lang/String;)I
    .locals 1

    .line 1
    const-string v0, "album"

    .line 2
    .line 3
    invoke-virtual {v0, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    const/4 p0, 0x1

    .line 10
    return p0

    .line 11
    :cond_0
    const-string v0, "playlist"

    .line 12
    .line 13
    invoke-virtual {v0, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    move-result p0

    .line 17
    if-eqz p0, :cond_1

    .line 18
    .line 19
    const/4 p0, 0x2

    .line 20
    return p0

    .line 21
    :cond_1
    const/4 p0, 0x0

    .line 22
    return p0
.end method

.method private static parseContentRatings(Landroid/util/JsonReader;)I
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Landroid/util/JsonReader;->beginObject()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    move v1, v0

    .line 6
    :goto_0
    invoke-virtual {p0}, Landroid/util/JsonReader;->hasNext()Z

    .line 7
    .line 8
    .line 9
    move-result v2

    .line 10
    if-eqz v2, :cond_2

    .line 11
    .line 12
    invoke-virtual {p0}, Landroid/util/JsonReader;->nextName()Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    invoke-virtual {p0}, Landroid/util/JsonReader;->beginObject()V

    .line 16
    .line 17
    .line 18
    :goto_1
    invoke-virtual {p0}, Landroid/util/JsonReader;->hasNext()Z

    .line 19
    .line 20
    .line 21
    move-result v2

    .line 22
    if-eqz v2, :cond_1

    .line 23
    .line 24
    invoke-virtual {p0}, Landroid/util/JsonReader;->nextName()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v2

    .line 28
    const-string v3, "value"

    .line 29
    .line 30
    invoke-virtual {v3, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 31
    .line 32
    .line 33
    move-result v2

    .line 34
    if-eqz v2, :cond_0

    .line 35
    .line 36
    if-nez v1, :cond_0

    .line 37
    .line 38
    invoke-static {p0, v0}, Lcom/apple/android/music/playback/model/StoreMediaItemParser;->nextInt(Landroid/util/JsonReader;I)I

    .line 39
    .line 40
    .line 41
    move-result v1

    .line 42
    goto :goto_1

    .line 43
    :cond_0
    invoke-virtual {p0}, Landroid/util/JsonReader;->skipValue()V

    .line 44
    .line 45
    .line 46
    goto :goto_1

    .line 47
    :cond_1
    invoke-virtual {p0}, Landroid/util/JsonReader;->endObject()V

    .line 48
    .line 49
    .line 50
    goto :goto_0

    .line 51
    :cond_2
    invoke-virtual {p0}, Landroid/util/JsonReader;->endObject()V

    .line 52
    .line 53
    .line 54
    return v1
.end method

.method private static parseGenreNames(Landroid/util/JsonReader;)Ljava/lang/String;
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Landroid/util/JsonReader;->peek()Landroid/util/JsonToken;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Landroid/util/JsonToken;->NULL:Landroid/util/JsonToken;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    if-ne v0, v1, :cond_0

    .line 9
    .line 10
    return-object v2

    .line 11
    :cond_0
    invoke-virtual {p0}, Landroid/util/JsonReader;->beginArray()V

    .line 12
    .line 13
    .line 14
    :goto_0
    invoke-virtual {p0}, Landroid/util/JsonReader;->hasNext()Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    if-eqz v0, :cond_3

    .line 19
    .line 20
    if-eqz v2, :cond_2

    .line 21
    .line 22
    invoke-virtual {v2}, Ljava/lang/String;->isEmpty()Z

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    if-eqz v0, :cond_1

    .line 27
    .line 28
    goto :goto_1

    .line 29
    :cond_1
    invoke-virtual {p0}, Landroid/util/JsonReader;->skipValue()V

    .line 30
    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_2
    :goto_1
    invoke-static {p0}, Lcom/apple/android/music/playback/model/StoreMediaItemParser;->nextString(Landroid/util/JsonReader;)Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v2

    .line 37
    goto :goto_0

    .line 38
    :cond_3
    invoke-virtual {p0}, Landroid/util/JsonReader;->endArray()V

    .line 39
    .line 40
    .line 41
    return-object v2
.end method

.method private static parseGenres(Landroid/util/JsonReader;)Ljava/lang/String;
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Landroid/util/JsonReader;->peek()Landroid/util/JsonToken;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Landroid/util/JsonToken;->NULL:Landroid/util/JsonToken;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    if-ne v0, v1, :cond_0

    .line 9
    .line 10
    return-object v2

    .line 11
    :cond_0
    invoke-virtual {p0}, Landroid/util/JsonReader;->beginArray()V

    .line 12
    .line 13
    .line 14
    :goto_0
    invoke-virtual {p0}, Landroid/util/JsonReader;->hasNext()Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    if-eqz v0, :cond_4

    .line 19
    .line 20
    invoke-virtual {p0}, Landroid/util/JsonReader;->beginObject()V

    .line 21
    .line 22
    .line 23
    :goto_1
    invoke-virtual {p0}, Landroid/util/JsonReader;->hasNext()Z

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    if-eqz v0, :cond_3

    .line 28
    .line 29
    invoke-virtual {p0}, Landroid/util/JsonReader;->nextName()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    if-eqz v2, :cond_1

    .line 34
    .line 35
    invoke-virtual {v2}, Ljava/lang/String;->isEmpty()Z

    .line 36
    .line 37
    .line 38
    move-result v1

    .line 39
    if-eqz v1, :cond_2

    .line 40
    .line 41
    :cond_1
    const-string v1, "name"

    .line 42
    .line 43
    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 44
    .line 45
    .line 46
    move-result v0

    .line 47
    if-eqz v0, :cond_2

    .line 48
    .line 49
    invoke-static {p0}, Lcom/apple/android/music/playback/model/StoreMediaItemParser;->nextString(Landroid/util/JsonReader;)Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v2

    .line 53
    goto :goto_1

    .line 54
    :cond_2
    invoke-virtual {p0}, Landroid/util/JsonReader;->skipValue()V

    .line 55
    .line 56
    .line 57
    goto :goto_1

    .line 58
    :cond_3
    invoke-virtual {p0}, Landroid/util/JsonReader;->endObject()V

    .line 59
    .line 60
    .line 61
    goto :goto_0

    .line 62
    :cond_4
    invoke-virtual {p0}, Landroid/util/JsonReader;->endArray()V

    .line 63
    .line 64
    .line 65
    return-object v2
.end method

.method private static parseKind(Ljava/lang/String;)I
    .locals 1

    .line 1
    const-string v0, "song"

    .line 2
    .line 3
    invoke-virtual {v0, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    const/4 p0, 0x1

    .line 10
    return p0

    .line 11
    :cond_0
    const-string v0, "musicVideo"

    .line 12
    .line 13
    invoke-virtual {v0, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-eqz v0, :cond_1

    .line 18
    .line 19
    const/4 p0, 0x2

    .line 20
    return p0

    .line 21
    :cond_1
    const-string v0, "movie"

    .line 22
    .line 23
    invoke-virtual {v0, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    if-eqz v0, :cond_2

    .line 28
    .line 29
    const/4 p0, 0x3

    .line 30
    return p0

    .line 31
    :cond_2
    const-string v0, "tvEpisode"

    .line 32
    .line 33
    invoke-virtual {v0, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 34
    .line 35
    .line 36
    move-result v0

    .line 37
    if-eqz v0, :cond_3

    .line 38
    .line 39
    const/4 p0, 0x4

    .line 40
    return p0

    .line 41
    :cond_3
    const-string v0, "uploadedAudio"

    .line 42
    .line 43
    invoke-virtual {v0, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 44
    .line 45
    .line 46
    move-result v0

    .line 47
    if-eqz v0, :cond_4

    .line 48
    .line 49
    const/4 p0, 0x5

    .line 50
    return p0

    .line 51
    :cond_4
    const-string v0, "uploadedVideo"

    .line 52
    .line 53
    invoke-virtual {v0, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 54
    .line 55
    .line 56
    move-result p0

    .line 57
    if-eqz p0, :cond_5

    .line 58
    .line 59
    const/4 p0, 0x6

    .line 60
    return p0

    .line 61
    :cond_5
    const/4 p0, 0x0

    .line 62
    return p0
.end method

.method private static parseOfferAssets(Landroid/util/JsonReader;)J
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Landroid/util/JsonReader;->beginArray()V

    .line 2
    .line 3
    .line 4
    const-wide/16 v0, -0x1

    .line 5
    .line 6
    move-wide v2, v0

    .line 7
    :goto_0
    invoke-virtual {p0}, Landroid/util/JsonReader;->hasNext()Z

    .line 8
    .line 9
    .line 10
    move-result v4

    .line 11
    if-eqz v4, :cond_3

    .line 12
    .line 13
    invoke-virtual {p0}, Landroid/util/JsonReader;->beginObject()V

    .line 14
    .line 15
    .line 16
    :cond_0
    :goto_1
    invoke-virtual {p0}, Landroid/util/JsonReader;->hasNext()Z

    .line 17
    .line 18
    .line 19
    move-result v4

    .line 20
    if-eqz v4, :cond_2

    .line 21
    .line 22
    invoke-virtual {p0}, Landroid/util/JsonReader;->nextName()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v4

    .line 26
    const-string v5, "duration"

    .line 27
    .line 28
    invoke-virtual {v5, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    move-result v4

    .line 32
    if-eqz v4, :cond_1

    .line 33
    .line 34
    cmp-long v4, v2, v0

    .line 35
    .line 36
    if-nez v4, :cond_1

    .line 37
    .line 38
    invoke-static {p0, v0, v1}, Lcom/apple/android/music/playback/model/StoreMediaItemParser;->nextLong(Landroid/util/JsonReader;J)J

    .line 39
    .line 40
    .line 41
    move-result-wide v2

    .line 42
    const-wide/16 v4, 0x0

    .line 43
    .line 44
    cmp-long v4, v2, v4

    .line 45
    .line 46
    if-lez v4, :cond_0

    .line 47
    .line 48
    const-wide/16 v4, 0x3e8

    .line 49
    .line 50
    mul-long/2addr v2, v4

    .line 51
    goto :goto_1

    .line 52
    :cond_1
    invoke-virtual {p0}, Landroid/util/JsonReader;->skipValue()V

    .line 53
    .line 54
    .line 55
    goto :goto_1

    .line 56
    :cond_2
    invoke-virtual {p0}, Landroid/util/JsonReader;->endObject()V

    .line 57
    .line 58
    .line 59
    goto :goto_0

    .line 60
    :cond_3
    invoke-virtual {p0}, Landroid/util/JsonReader;->endArray()V

    .line 61
    .line 62
    .line 63
    return-wide v2
.end method

.method private static parseOffers(Landroid/util/JsonReader;Lcom/apple/android/music/playback/model/StoreMediaItem;)V
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Landroid/util/JsonReader;->peek()Landroid/util/JsonToken;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Landroid/util/JsonToken;->NULL:Landroid/util/JsonToken;

    .line 6
    .line 7
    if-ne v0, v1, :cond_0

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    invoke-virtual {p0}, Landroid/util/JsonReader;->beginArray()V

    .line 11
    .line 12
    .line 13
    :cond_1
    :goto_0
    invoke-virtual {p0}, Landroid/util/JsonReader;->hasNext()Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-eqz v0, :cond_5

    .line 18
    .line 19
    invoke-virtual {p0}, Landroid/util/JsonReader;->beginObject()V

    .line 20
    .line 21
    .line 22
    const/4 v0, 0x0

    .line 23
    const-wide/16 v1, -0x1

    .line 24
    .line 25
    :goto_1
    invoke-virtual {p0}, Landroid/util/JsonReader;->hasNext()Z

    .line 26
    .line 27
    .line 28
    move-result v3

    .line 29
    if-eqz v3, :cond_4

    .line 30
    .line 31
    invoke-virtual {p0}, Landroid/util/JsonReader;->nextName()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v3

    .line 35
    const-string v4, "type"

    .line 36
    .line 37
    invoke-virtual {v4, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 38
    .line 39
    .line 40
    move-result v4

    .line 41
    if-eqz v4, :cond_2

    .line 42
    .line 43
    invoke-static {p0}, Lcom/apple/android/music/playback/model/StoreMediaItemParser;->nextString(Landroid/util/JsonReader;)Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    goto :goto_1

    .line 48
    :cond_2
    const-string v4, "assets"

    .line 49
    .line 50
    invoke-virtual {v4, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 51
    .line 52
    .line 53
    move-result v3

    .line 54
    if-eqz v3, :cond_3

    .line 55
    .line 56
    invoke-static {p0}, Lcom/apple/android/music/playback/model/StoreMediaItemParser;->parseOfferAssets(Landroid/util/JsonReader;)J

    .line 57
    .line 58
    .line 59
    move-result-wide v1

    .line 60
    goto :goto_1

    .line 61
    :cond_3
    invoke-virtual {p0}, Landroid/util/JsonReader;->skipValue()V

    .line 62
    .line 63
    .line 64
    goto :goto_1

    .line 65
    :cond_4
    invoke-virtual {p0}, Landroid/util/JsonReader;->endObject()V

    .line 66
    .line 67
    .line 68
    const-string v3, "subscription"

    .line 69
    .line 70
    invoke-virtual {v3, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 71
    .line 72
    .line 73
    move-result v0

    .line 74
    if-eqz v0, :cond_1

    .line 75
    .line 76
    const/4 v0, 0x1

    .line 77
    iput-boolean v0, p1, Lcom/apple/android/music/playback/model/StoreMediaItem;->available:Z

    .line 78
    .line 79
    iput-wide v1, p1, Lcom/apple/android/music/playback/model/StoreMediaItem;->duration:J

    .line 80
    .line 81
    goto :goto_0

    .line 82
    :cond_5
    invoke-virtual {p0}, Landroid/util/JsonReader;->endArray()V

    .line 83
    .line 84
    .line 85
    return-void
.end method

.method private static parseReleaseDate(Landroid/util/JsonReader;)Ljava/util/Date;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-static {p0}, Lcom/apple/android/music/playback/model/StoreMediaItemParser;->nextString(Landroid/util/JsonReader;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    const/4 v0, 0x0

    .line 6
    if-eqz p0, :cond_1

    .line 7
    .line 8
    invoke-virtual {p0}, Ljava/lang/String;->isEmpty()Z

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    if-eqz v1, :cond_0

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    :try_start_0
    sget-object v1, Lcom/apple/android/music/playback/model/StoreMediaItemParser;->RELEASE_DATE_FORMAT:Ljava/text/DateFormat;

    .line 16
    .line 17
    invoke-virtual {v1, p0}, Ljava/text/DateFormat;->parse(Ljava/lang/String;)Ljava/util/Date;

    .line 18
    .line 19
    .line 20
    move-result-object p0
    :try_end_0
    .catch Ljava/text/ParseException; {:try_start_0 .. :try_end_0} :catch_0

    .line 21
    return-object p0

    .line 22
    :catch_0
    :cond_1
    :goto_0
    return-object v0
.end method
