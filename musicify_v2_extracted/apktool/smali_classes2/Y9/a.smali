.class public final LY9/a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LZ6/f;


# instance fields
.field public final a:LY9/f$a;


# direct methods
.method public constructor <init>(LY9/f$a;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LY9/a;->a:LY9/f$a;

    .line 5
    .line 6
    iget-object p0, p1, LY9/f$a;->a:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;

    .line 7
    .line 8
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;->getContentItemCount()I

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;->getContentItemList()Ljava/util/List;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    const-string p1, "getContentItemList(...)"

    .line 16
    .line 17
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    check-cast p0, Ljava/lang/Iterable;

    .line 21
    .line 22
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 27
    .line 28
    .line 29
    move-result p1

    .line 30
    if-eqz p1, :cond_0

    .line 31
    .line 32
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    check-cast p1, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;

    .line 37
    .line 38
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;->getIdentifier()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;->getMetadata()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getTitle()Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;->getMetadata()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getSubtitle()Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    goto :goto_0

    .line 56
    :cond_0
    return-void
.end method


# virtual methods
.method public final addObserver(LZ6/f$a;)V
    .locals 0

    .line 1
    return-void
.end method

.method public final clone()Lcom/apple/android/music/model/CollectionItemView;
    .locals 1

    .line 2
    new-instance p0, Lai/o;

    const-string v0, "An operation is not implemented: Not implemented"

    invoke-direct {p0, v0}, Lai/o;-><init>(Ljava/lang/String;)V

    throw p0
.end method

.method public final bridge synthetic clone()Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0}, LY9/a;->clone()Lcom/apple/android/music/model/CollectionItemView;

    const/4 p0, 0x0

    throw p0
.end method

.method public final getGroupedCollectionItemAtIndex(I)Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)",
            "Ljava/util/List<",
            "Lcom/apple/android/music/model/CollectionItemView;",
            ">;"
        }
    .end annotation

    .line 1
    const/4 p0, 0x0

    .line 2
    return-object p0
.end method

.method public final getItemAtIndex(I)Lcom/apple/android/music/model/CollectionItemView;
    .locals 9

    .line 1
    iget-object p0, p0, LY9/a;->a:LY9/f$a;

    .line 2
    .line 3
    iget-object v0, p0, LY9/f$a;->a:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;->getContentItemCount()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    const/4 v2, 0x0

    .line 10
    if-ge p1, v1, :cond_1f

    .line 11
    .line 12
    invoke-virtual {v0, p1}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;->getContentItem(I)Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    invoke-static {p1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;->getMetadata()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    const-string v1, "getMetadata(...)"

    .line 24
    .line 25
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    invoke-static {v0}, Lba/a;->a(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;)I

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;->getMetadata()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;

    .line 33
    .line 34
    .line 35
    move-result-object v3

    .line 36
    invoke-static {v3, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    :try_start_0
    invoke-virtual {v3}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getCollectionInfoData()Lcom/google/protobuf/h;

    .line 40
    .line 41
    .line 42
    move-result-object v3

    .line 43
    invoke-static {}, Ljava/nio/charset/Charset;->defaultCharset()Ljava/nio/charset/Charset;

    .line 44
    .line 45
    .line 46
    move-result-object v4

    .line 47
    invoke-virtual {v3, v4}, Lcom/google/protobuf/h;->B(Ljava/nio/charset/Charset;)Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v3

    .line 51
    invoke-static {v3}, Lcom/apple/android/music/utils/B0;->q(Ljava/lang/String;)Ljava/util/LinkedHashMap;

    .line 52
    .line 53
    .line 54
    move-result-object v3

    .line 55
    if-eqz v3, :cond_0

    .line 56
    .line 57
    const-string v4, "kMRMediaRemoteNowPlayingCollectionInfoKeyIdentifiers"

    .line 58
    .line 59
    invoke-virtual {v3, v4}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    move-result-object v3

    .line 63
    goto :goto_0

    .line 64
    :cond_0
    move-object v3, v2

    .line 65
    :goto_0
    instance-of v4, v3, Ljava/util/Map;

    .line 66
    .line 67
    if-eqz v4, :cond_1

    .line 68
    .line 69
    check-cast v3, Ljava/util/Map;

    .line 70
    .line 71
    goto :goto_1

    .line 72
    :cond_1
    move-object v3, v2

    .line 73
    :goto_1
    if-eqz v3, :cond_2

    .line 74
    .line 75
    const-string v4, "kMRMediaRemoteNowPlayingInfoRadioStationStringIdentifier"

    .line 76
    .line 77
    invoke-interface {v3, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 78
    .line 79
    .line 80
    move-result-object v3

    .line 81
    goto :goto_2

    .line 82
    :cond_2
    move-object v3, v2

    .line 83
    :goto_2
    instance-of v4, v3, Ljava/lang/String;

    .line 84
    .line 85
    if-eqz v4, :cond_3

    .line 86
    .line 87
    check-cast v3, Ljava/lang/String;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 88
    .line 89
    goto :goto_3

    .line 90
    :catch_0
    :cond_3
    move-object v3, v2

    .line 91
    :goto_3
    const/16 v4, 0x9

    .line 92
    .line 93
    if-ne v0, v4, :cond_4

    .line 94
    .line 95
    const/4 v0, 0x1

    .line 96
    :cond_4
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;->getMetadata()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;

    .line 97
    .line 98
    .line 99
    move-result-object v4

    .line 100
    invoke-virtual {v4}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getMediaType()I

    .line 101
    .line 102
    .line 103
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;->getMetadata()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;

    .line 104
    .line 105
    .line 106
    move-result-object v4

    .line 107
    invoke-virtual {v4}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getIsAlwaysLive()Z

    .line 108
    .line 109
    .line 110
    new-instance v4, Lcom/apple/android/music/model/Song;

    .line 111
    .line 112
    invoke-direct {v4, v0}, Lcom/apple/android/music/model/Song;-><init>(I)V

    .line 113
    .line 114
    .line 115
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;->hasMetadata()Z

    .line 116
    .line 117
    .line 118
    move-result v0

    .line 119
    if-eqz v0, :cond_11

    .line 120
    .line 121
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;->getMetadata()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;

    .line 122
    .line 123
    .line 124
    move-result-object v0

    .line 125
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 126
    .line 127
    .line 128
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getITunesStoreIdentifier()J

    .line 129
    .line 130
    .line 131
    move-result-wide v5

    .line 132
    invoke-static {v5, v6}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 133
    .line 134
    .line 135
    move-result-object v1

    .line 136
    invoke-virtual {v4, v1}, Lcom/apple/android/music/model/BaseContentItem;->setId(Ljava/lang/String;)V

    .line 137
    .line 138
    .line 139
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getTitle()Ljava/lang/String;

    .line 140
    .line 141
    .line 142
    move-result-object v1

    .line 143
    invoke-virtual {v4, v1}, Lcom/apple/android/music/model/BasePlaybackItem;->setTitle(Ljava/lang/String;)V

    .line 144
    .line 145
    .line 146
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getSubtitle()Ljava/lang/String;

    .line 147
    .line 148
    .line 149
    move-result-object v1

    .line 150
    invoke-virtual {v4, v1}, Lcom/apple/android/music/model/Song;->setSubTitle(Ljava/lang/String;)V

    .line 151
    .line 152
    .line 153
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getComposer()Ljava/lang/String;

    .line 154
    .line 155
    .line 156
    move-result-object v1

    .line 157
    invoke-virtual {v4, v1}, Lcom/apple/android/music/model/Song;->setDescription(Ljava/lang/String;)V

    .line 158
    .line 159
    .line 160
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getTrackArtistName()Ljava/lang/String;

    .line 161
    .line 162
    .line 163
    move-result-object v1

    .line 164
    invoke-virtual {v4, v1}, Lcom/apple/android/music/model/BaseContentItem;->setArtistName(Ljava/lang/String;)V

    .line 165
    .line 166
    .line 167
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getArtworkURL()Ljava/lang/String;

    .line 168
    .line 169
    .line 170
    move-result-object v1

    .line 171
    invoke-virtual {v4, v1}, Lcom/apple/android/music/model/BaseContentItem;->setArtworkToken(Ljava/lang/String;)V

    .line 172
    .line 173
    .line 174
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getDuration()D

    .line 175
    .line 176
    .line 177
    move-result-wide v5

    .line 178
    double-to-long v5, v5

    .line 179
    invoke-virtual {v4, v5, v6}, Lcom/apple/android/music/model/BasePlaybackItem;->setPlaybackDuration(J)V

    .line 180
    .line 181
    .line 182
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getContentIdentifier()Ljava/lang/String;

    .line 183
    .line 184
    .line 185
    move-result-object v1

    .line 186
    invoke-virtual {v4, v1}, Lcom/apple/android/music/model/BasePlaybackItem;->setContainerId(Ljava/lang/String;)V

    .line 187
    .line 188
    .line 189
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getArtworkIdentifier()Ljava/lang/String;

    .line 190
    .line 191
    .line 192
    move-result-object v1

    .line 193
    invoke-virtual {v4, v1}, Lcom/apple/android/music/model/BaseContentItem;->setImageUrl(Ljava/lang/String;)V

    .line 194
    .line 195
    .line 196
    new-instance v1, Lcom/apple/android/music/model/ContentRating;

    .line 197
    .line 198
    invoke-direct {v1}, Lcom/apple/android/music/model/ContentRating;-><init>()V

    .line 199
    .line 200
    .line 201
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getIsExplicitItem()Z

    .line 202
    .line 203
    .line 204
    move-result v5

    .line 205
    invoke-virtual {v1, v5}, Lcom/apple/android/music/model/ContentRating;->setExplicit(Z)V

    .line 206
    .line 207
    .line 208
    invoke-virtual {v4, v1}, Lcom/apple/android/music/model/BasePlaybackItem;->setContentRating(Lcom/apple/android/music/model/ContentRating;)V

    .line 209
    .line 210
    .line 211
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getRadioStationName()Ljava/lang/String;

    .line 212
    .line 213
    .line 214
    move-result-object v1

    .line 215
    invoke-virtual {v4, v1}, Lcom/apple/android/music/model/BasePlaybackItem;->setStationProviderName(Ljava/lang/String;)V

    .line 216
    .line 217
    .line 218
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getIsAlwaysLive()Z

    .line 219
    .line 220
    .line 221
    move-result v1

    .line 222
    invoke-virtual {v4, v1}, Lcom/apple/android/music/model/BasePlaybackItem;->setIsLiveRadio(Z)V

    .line 223
    .line 224
    .line 225
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getIsAlwaysLive()Z

    .line 226
    .line 227
    .line 228
    invoke-virtual {v4}, Lcom/apple/android/music/model/BaseContentItem;->getTitle()Ljava/lang/String;

    .line 229
    .line 230
    .line 231
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getRadioStationName()Ljava/lang/String;

    .line 232
    .line 233
    .line 234
    invoke-virtual {v4}, Lcom/apple/android/music/model/BaseContentItem;->getId()Ljava/lang/String;

    .line 235
    .line 236
    .line 237
    invoke-virtual {v4}, Lcom/apple/android/music/model/BasePlaybackItem;->getSubscriptionStoreId()Ljava/lang/String;

    .line 238
    .line 239
    .line 240
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getMediaType()I

    .line 241
    .line 242
    .line 243
    invoke-virtual {v4}, Lcom/apple/android/music/model/Song;->getContentType()I

    .line 244
    .line 245
    .line 246
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getLyricsAvailable()Z

    .line 247
    .line 248
    .line 249
    move-result v0

    .line 250
    invoke-virtual {v4, v0}, Lcom/apple/android/music/model/BasePlaybackItem;->setHasLyrics(Z)V

    .line 251
    .line 252
    .line 253
    invoke-virtual {v4}, Lcom/apple/android/music/model/BasePlaybackItem;->isLiveRadio()Z

    .line 254
    .line 255
    .line 256
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;->getRemoteArtworksList()Ljava/util/List;

    .line 257
    .line 258
    .line 259
    move-result-object v0

    .line 260
    const-string v1, "getRemoteArtworksList(...)"

    .line 261
    .line 262
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 263
    .line 264
    .line 265
    invoke-static {v0}, Lbi/v;->d0(Ljava/util/List;)Ljava/lang/Object;

    .line 266
    .line 267
    .line 268
    move-result-object v0

    .line 269
    check-cast v0, Lcom/apple/android/music/remoteclient/generated/RemoteArtworkProtobuf;

    .line 270
    .line 271
    if-eqz v0, :cond_5

    .line 272
    .line 273
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/RemoteArtworkProtobuf;->getArtworkURLTemplateData()Lcom/google/protobuf/h;

    .line 274
    .line 275
    .line 276
    move-result-object v0

    .line 277
    if-eqz v0, :cond_5

    .line 278
    .line 279
    invoke-static {}, Ljava/nio/charset/Charset;->defaultCharset()Ljava/nio/charset/Charset;

    .line 280
    .line 281
    .line 282
    move-result-object v1

    .line 283
    invoke-virtual {v0, v1}, Lcom/google/protobuf/h;->B(Ljava/nio/charset/Charset;)Ljava/lang/String;

    .line 284
    .line 285
    .line 286
    move-result-object v0

    .line 287
    invoke-static {v0}, Lcom/apple/android/music/utils/B0;->q(Ljava/lang/String;)Ljava/util/LinkedHashMap;

    .line 288
    .line 289
    .line 290
    move-result-object v0

    .line 291
    goto :goto_4

    .line 292
    :cond_5
    move-object v0, v2

    .line 293
    :goto_4
    if-eqz v0, :cond_10

    .line 294
    .line 295
    new-instance v1, Lcom/apple/android/music/model/Artwork;

    .line 296
    .line 297
    invoke-direct {v1}, Lcom/apple/android/music/model/Artwork;-><init>()V

    .line 298
    .line 299
    .line 300
    const-string v5, "url"

    .line 301
    .line 302
    invoke-interface {v0, v5, v2}, Ljava/util/Map;->getOrDefault(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 303
    .line 304
    .line 305
    move-result-object v5

    .line 306
    instance-of v6, v5, Ljava/lang/String;

    .line 307
    .line 308
    if-eqz v6, :cond_6

    .line 309
    .line 310
    check-cast v5, Ljava/lang/String;

    .line 311
    .line 312
    goto :goto_5

    .line 313
    :cond_6
    move-object v5, v2

    .line 314
    :goto_5
    iput-object v5, v1, Lcom/apple/android/music/model/Artwork;->url:Ljava/lang/String;

    .line 315
    .line 316
    const-string v5, "width"

    .line 317
    .line 318
    invoke-interface {v0, v5}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 319
    .line 320
    .line 321
    move-result-object v5

    .line 322
    const/4 v6, 0x0

    .line 323
    if-nez v5, :cond_7

    .line 324
    .line 325
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 326
    .line 327
    .line 328
    move-result-object v5

    .line 329
    :cond_7
    instance-of v7, v5, Ljava/lang/Double;

    .line 330
    .line 331
    if-eqz v7, :cond_8

    .line 332
    .line 333
    check-cast v5, Ljava/lang/Double;

    .line 334
    .line 335
    goto :goto_6

    .line 336
    :cond_8
    move-object v5, v2

    .line 337
    :goto_6
    if-eqz v5, :cond_9

    .line 338
    .line 339
    invoke-virtual {v5}, Ljava/lang/Double;->doubleValue()D

    .line 340
    .line 341
    .line 342
    move-result-wide v7

    .line 343
    double-to-int v5, v7

    .line 344
    goto :goto_7

    .line 345
    :cond_9
    move v5, v6

    .line 346
    :goto_7
    iput v5, v1, Lcom/apple/android/music/model/Artwork;->width:I

    .line 347
    .line 348
    const-string v5, "height"

    .line 349
    .line 350
    invoke-interface {v0, v5}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 351
    .line 352
    .line 353
    move-result-object v5

    .line 354
    if-nez v5, :cond_a

    .line 355
    .line 356
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 357
    .line 358
    .line 359
    move-result-object v5

    .line 360
    :cond_a
    instance-of v7, v5, Ljava/lang/Double;

    .line 361
    .line 362
    if-eqz v7, :cond_b

    .line 363
    .line 364
    check-cast v5, Ljava/lang/Double;

    .line 365
    .line 366
    goto :goto_8

    .line 367
    :cond_b
    move-object v5, v2

    .line 368
    :goto_8
    if-eqz v5, :cond_c

    .line 369
    .line 370
    invoke-virtual {v5}, Ljava/lang/Double;->doubleValue()D

    .line 371
    .line 372
    .line 373
    move-result-wide v5

    .line 374
    double-to-int v6, v5

    .line 375
    :cond_c
    iput v6, v1, Lcom/apple/android/music/model/Artwork;->height:I

    .line 376
    .line 377
    const-string v5, "bgColor"

    .line 378
    .line 379
    invoke-interface {v0, v5}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 380
    .line 381
    .line 382
    move-result-object v0

    .line 383
    const-string v5, ""

    .line 384
    .line 385
    if-nez v0, :cond_d

    .line 386
    .line 387
    move-object v0, v5

    .line 388
    :cond_d
    instance-of v6, v0, Ljava/lang/String;

    .line 389
    .line 390
    if-eqz v6, :cond_e

    .line 391
    .line 392
    check-cast v0, Ljava/lang/String;

    .line 393
    .line 394
    goto :goto_9

    .line 395
    :cond_e
    move-object v0, v2

    .line 396
    :goto_9
    if-nez v0, :cond_f

    .line 397
    .line 398
    goto :goto_a

    .line 399
    :cond_f
    move-object v5, v0

    .line 400
    :goto_a
    iput-object v5, v1, Lcom/apple/android/music/model/Artwork;->bgColor:Ljava/lang/String;

    .line 401
    .line 402
    iput-object v1, v4, Lcom/apple/android/music/model/BaseContentItem;->artwork:Lcom/apple/android/music/model/Artwork;

    .line 403
    .line 404
    invoke-virtual {v4}, Lcom/apple/android/music/model/Song;->toString()Ljava/lang/String;

    .line 405
    .line 406
    .line 407
    :cond_10
    new-instance v0, Lcom/apple/android/music/model/SocialProfile;

    .line 408
    .line 409
    invoke-direct {v0}, Lcom/apple/android/music/model/SocialProfile;-><init>()V

    .line 410
    .line 411
    .line 412
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;->getMetadata()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;

    .line 413
    .line 414
    .line 415
    move-result-object v1

    .line 416
    invoke-virtual {v1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getParticipantName()Ljava/lang/String;

    .line 417
    .line 418
    .line 419
    move-result-object v1

    .line 420
    invoke-virtual {v0, v1}, Lcom/apple/android/music/model/SocialProfile;->setHandle(Ljava/lang/String;)V

    .line 421
    .line 422
    .line 423
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;->getMetadata()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;

    .line 424
    .line 425
    .line 426
    move-result-object v1

    .line 427
    invoke-virtual {v1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getParticipantName()Ljava/lang/String;

    .line 428
    .line 429
    .line 430
    move-result-object v1

    .line 431
    invoke-virtual {v0, v1}, Lcom/apple/android/music/model/BaseContentItem;->setTitle(Ljava/lang/String;)V

    .line 432
    .line 433
    .line 434
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;->getAssociatedParticipantIdentifier()Ljava/lang/String;

    .line 435
    .line 436
    .line 437
    move-result-object p1

    .line 438
    iput-object p1, v0, Lcom/apple/android/music/model/SocialProfile;->socialProfileId:Ljava/lang/String;

    .line 439
    .line 440
    invoke-virtual {v4, v0}, Lcom/apple/android/music/model/BaseContentItem;->addSocialProfile(Lcom/apple/android/music/model/CollectionItemView;)V

    .line 441
    .line 442
    .line 443
    if-eqz v3, :cond_11

    .line 444
    .line 445
    invoke-virtual {v4, v3}, Lcom/apple/android/music/model/BaseContentItem;->setRadioStationId(Ljava/lang/String;)V

    .line 446
    .line 447
    .line 448
    :cond_11
    invoke-virtual {v4}, Lcom/apple/android/music/model/BaseContentItem;->getSocialProfiles()Ljava/util/Collection;

    .line 449
    .line 450
    .line 451
    move-result-object p1

    .line 452
    const-string v0, "getSocialProfiles(...)"

    .line 453
    .line 454
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 455
    .line 456
    .line 457
    check-cast p1, Ljava/lang/Iterable;

    .line 458
    .line 459
    invoke-static {p1}, Lbi/v;->a0(Ljava/lang/Iterable;)Ljava/lang/Object;

    .line 460
    .line 461
    .line 462
    move-result-object p1

    .line 463
    check-cast p1, Lcom/apple/android/music/model/CollectionItemView;

    .line 464
    .line 465
    if-eqz p1, :cond_16

    .line 466
    .line 467
    invoke-virtual {v4}, Lcom/apple/android/music/model/BaseContentItem;->getSocialProfiles()Ljava/util/Collection;

    .line 468
    .line 469
    .line 470
    move-result-object v1

    .line 471
    invoke-static {v1, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 472
    .line 473
    .line 474
    check-cast v1, Ljava/lang/Iterable;

    .line 475
    .line 476
    invoke-static {v1}, Lbi/v;->a0(Ljava/lang/Iterable;)Ljava/lang/Object;

    .line 477
    .line 478
    .line 479
    move-result-object v0

    .line 480
    instance-of v1, v0, Lcom/apple/android/music/model/SocialProfile;

    .line 481
    .line 482
    if-eqz v1, :cond_12

    .line 483
    .line 484
    check-cast v0, Lcom/apple/android/music/model/SocialProfile;

    .line 485
    .line 486
    goto :goto_b

    .line 487
    :cond_12
    move-object v0, v2

    .line 488
    :goto_b
    iget-object v1, p0, LY9/f$a;->d:Ljava/lang/Object;

    .line 489
    .line 490
    if-eqz v0, :cond_13

    .line 491
    .line 492
    iget-object v3, v0, Lcom/apple/android/music/model/SocialProfile;->socialProfileId:Ljava/lang/String;

    .line 493
    .line 494
    goto :goto_c

    .line 495
    :cond_13
    move-object v3, v2

    .line 496
    :goto_c
    invoke-interface {v1, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 497
    .line 498
    .line 499
    move-result-object v1

    .line 500
    check-cast v1, Ljava/lang/String;

    .line 501
    .line 502
    if-eqz v1, :cond_14

    .line 503
    .line 504
    if-eqz v0, :cond_14

    .line 505
    .line 506
    iput-object v1, v0, Lcom/apple/android/music/model/SocialProfile;->socialProfileId:Ljava/lang/String;

    .line 507
    .line 508
    :cond_14
    if-eqz v0, :cond_15

    .line 509
    .line 510
    iget-object v0, v0, Lcom/apple/android/music/model/SocialProfile;->socialProfileId:Ljava/lang/String;

    .line 511
    .line 512
    if-eqz v0, :cond_15

    .line 513
    .line 514
    iget-object v1, p0, LY9/f$a;->b:Ljava/util/Map;

    .line 515
    .line 516
    invoke-interface {v1, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 517
    .line 518
    .line 519
    move-result-object v0

    .line 520
    check-cast v0, Lcom/apple/android/music/mediaapi/models/internals/Artwork;

    .line 521
    .line 522
    if-eqz v0, :cond_15

    .line 523
    .line 524
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->getUrl()Ljava/lang/String;

    .line 525
    .line 526
    .line 527
    move-result-object v2

    .line 528
    :cond_15
    invoke-interface {p1, v2}, Lcom/apple/android/music/model/CollectionItemView;->setImageUrl(Ljava/lang/String;)V

    .line 529
    .line 530
    .line 531
    :cond_16
    iget-object p0, p0, LY9/f$a;->c:Ljava/util/LinkedHashMap;

    .line 532
    .line 533
    invoke-virtual {v4}, Lcom/apple/android/music/model/BaseContentItem;->getId()Ljava/lang/String;

    .line 534
    .line 535
    .line 536
    move-result-object p1

    .line 537
    invoke-virtual {p0, p1}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 538
    .line 539
    .line 540
    move-result-object p0

    .line 541
    check-cast p0, Lcom/apple/android/music/mediaapi/models/internals/Artwork;

    .line 542
    .line 543
    if-eqz p0, :cond_1e

    .line 544
    .line 545
    invoke-virtual {v4}, Lcom/apple/android/music/model/BaseContentItem;->getId()Ljava/lang/String;

    .line 546
    .line 547
    .line 548
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->getUrl()Ljava/lang/String;

    .line 549
    .line 550
    .line 551
    iget-object p1, v4, Lcom/apple/android/music/model/BaseContentItem;->artwork:Lcom/apple/android/music/model/Artwork;

    .line 552
    .line 553
    if-eqz p1, :cond_17

    .line 554
    .line 555
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->getBgColor()Ljava/lang/String;

    .line 556
    .line 557
    .line 558
    move-result-object v0

    .line 559
    iput-object v0, p1, Lcom/apple/android/music/model/Artwork;->bgColor:Ljava/lang/String;

    .line 560
    .line 561
    :cond_17
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->getHeight()Ljava/lang/Integer;

    .line 562
    .line 563
    .line 564
    move-result-object p1

    .line 565
    if-eqz p1, :cond_18

    .line 566
    .line 567
    invoke-virtual {p1}, Ljava/lang/Number;->intValue()I

    .line 568
    .line 569
    .line 570
    move-result p1

    .line 571
    iget-object v0, v4, Lcom/apple/android/music/model/BaseContentItem;->artwork:Lcom/apple/android/music/model/Artwork;

    .line 572
    .line 573
    if-eqz v0, :cond_18

    .line 574
    .line 575
    iput p1, v0, Lcom/apple/android/music/model/Artwork;->height:I

    .line 576
    .line 577
    :cond_18
    iget-object p1, v4, Lcom/apple/android/music/model/BaseContentItem;->artwork:Lcom/apple/android/music/model/Artwork;

    .line 578
    .line 579
    if-eqz p1, :cond_19

    .line 580
    .line 581
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->getUrl()Ljava/lang/String;

    .line 582
    .line 583
    .line 584
    move-result-object v0

    .line 585
    iput-object v0, p1, Lcom/apple/android/music/model/Artwork;->url:Ljava/lang/String;

    .line 586
    .line 587
    :cond_19
    iget-object p1, v4, Lcom/apple/android/music/model/BaseContentItem;->artwork:Lcom/apple/android/music/model/Artwork;

    .line 588
    .line 589
    if-eqz p1, :cond_1a

    .line 590
    .line 591
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->getTextColor1()Ljava/lang/String;

    .line 592
    .line 593
    .line 594
    move-result-object v0

    .line 595
    iput-object v0, p1, Lcom/apple/android/music/model/Artwork;->textColor1:Ljava/lang/String;

    .line 596
    .line 597
    :cond_1a
    iget-object p1, v4, Lcom/apple/android/music/model/BaseContentItem;->artwork:Lcom/apple/android/music/model/Artwork;

    .line 598
    .line 599
    if-eqz p1, :cond_1b

    .line 600
    .line 601
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->getTextColor2()Ljava/lang/String;

    .line 602
    .line 603
    .line 604
    move-result-object v0

    .line 605
    iput-object v0, p1, Lcom/apple/android/music/model/Artwork;->textColor2:Ljava/lang/String;

    .line 606
    .line 607
    :cond_1b
    iget-object p1, v4, Lcom/apple/android/music/model/BaseContentItem;->artwork:Lcom/apple/android/music/model/Artwork;

    .line 608
    .line 609
    if-eqz p1, :cond_1c

    .line 610
    .line 611
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->getTextColor3()Ljava/lang/String;

    .line 612
    .line 613
    .line 614
    move-result-object v0

    .line 615
    iput-object v0, p1, Lcom/apple/android/music/model/Artwork;->textColor3:Ljava/lang/String;

    .line 616
    .line 617
    :cond_1c
    iget-object p1, v4, Lcom/apple/android/music/model/BaseContentItem;->artwork:Lcom/apple/android/music/model/Artwork;

    .line 618
    .line 619
    if-eqz p1, :cond_1d

    .line 620
    .line 621
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->getTextColor4()Ljava/lang/String;

    .line 622
    .line 623
    .line 624
    move-result-object v0

    .line 625
    iput-object v0, p1, Lcom/apple/android/music/model/Artwork;->textColor4:Ljava/lang/String;

    .line 626
    .line 627
    :cond_1d
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->getWidth()Ljava/lang/Integer;

    .line 628
    .line 629
    .line 630
    move-result-object p0

    .line 631
    if-eqz p0, :cond_1e

    .line 632
    .line 633
    invoke-virtual {p0}, Ljava/lang/Number;->intValue()I

    .line 634
    .line 635
    .line 636
    move-result p0

    .line 637
    iget-object p1, v4, Lcom/apple/android/music/model/BaseContentItem;->artwork:Lcom/apple/android/music/model/Artwork;

    .line 638
    .line 639
    if-eqz p1, :cond_1e

    .line 640
    .line 641
    iput p0, p1, Lcom/apple/android/music/model/Artwork;->width:I

    .line 642
    .line 643
    :cond_1e
    return-object v4

    .line 644
    :cond_1f
    return-object v2
.end method

.method public final getItemCount()I
    .locals 0

    .line 1
    iget-object p0, p0, LY9/a;->a:LY9/f$a;

    .line 2
    .line 3
    iget-object p0, p0, LY9/f$a;->a:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;->getContentItemCount()I

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0
.end method

.method public final getItemPosition(Lcom/apple/android/music/model/CollectionItemView;)I
    .locals 5

    .line 1
    const-string v0, "item"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, LY9/a;->a:LY9/f$a;

    .line 7
    .line 8
    iget-object p0, p0, LY9/f$a;->a:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;->getContentItemCount()I

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    const/4 v1, 0x0

    .line 15
    :goto_0
    if-ge v1, v0, :cond_1

    .line 16
    .line 17
    invoke-virtual {p0, v1}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;->getContentItem(I)Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    invoke-virtual {v2}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;->getIdentifier()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    const-string v3, "getIdentifier(...)"

    .line 26
    .line 27
    invoke-static {v2, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v3

    .line 34
    const-string v4, "getId(...)"

    .line 35
    .line 36
    invoke-static {v3, v4}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    invoke-static {v2, v3}, LGj/w;->t(Ljava/lang/String;Ljava/lang/String;)I

    .line 40
    .line 41
    .line 42
    move-result v2

    .line 43
    if-nez v2, :cond_0

    .line 44
    .line 45
    return v1

    .line 46
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 47
    .line 48
    goto :goto_0

    .line 49
    :cond_1
    const/4 p0, -0x1

    .line 50
    return p0
.end method

.method public final isGroupedCollectionItemDataSource()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public final removeItemAt(I)V
    .locals 0

    .line 1
    return-void
.end method

.method public final removeObserver(LZ6/f$a;)V
    .locals 0

    .line 1
    return-void
.end method
