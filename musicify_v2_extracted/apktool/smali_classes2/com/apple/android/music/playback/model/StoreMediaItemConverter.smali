.class public final Lcom/apple/android/music/playback/model/StoreMediaItemConverter;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static applyArtworkJoeColors(Lcom/apple/android/music/playback/model/StoreMediaItem;[Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->artworkJoeColors:[Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public static applyEditorialVideo(Lcom/apple/android/music/playback/model/LibraryMediaItem;Ljava/util/Map;)Lcom/apple/android/music/playback/model/LibraryMediaItem;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/playback/model/LibraryMediaItem;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;)",
            "Lcom/apple/android/music/playback/model/LibraryMediaItem;"
        }
    .end annotation

    .line 2
    iput-object p1, p0, Lcom/apple/android/music/playback/model/LibraryMediaItem;->editorialVideos:Ljava/util/Map;

    return-object p0
.end method

.method public static applyEditorialVideo(Lcom/apple/android/music/playback/model/StoreMediaItem;Ljava/util/Map;)Lcom/apple/android/music/playback/model/StoreMediaItem;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/playback/model/StoreMediaItem;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;)",
            "Lcom/apple/android/music/playback/model/StoreMediaItem;"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->editorialVideos:Ljava/util/Map;

    return-object p0
.end method

.method public static applyEditorialVideo(Lcom/apple/android/music/model/Song;Ljava/util/Map;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/model/Song;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    .line 3
    invoke-virtual {p0, p1}, Lcom/apple/android/music/model/Song;->setEditorialVideos(Ljava/util/Map;)V

    return-void
.end method

.method private static convertContentRating(Lcom/apple/android/music/model/PlaybackItem;)I
    .locals 3

    .line 1
    instance-of v0, p0, Lcom/apple/android/music/model/BasePlaybackItem;

    .line 2
    .line 3
    const/16 v1, 0x64

    .line 4
    .line 5
    const/16 v2, 0x1f4

    .line 6
    .line 7
    if-eqz v0, :cond_3

    .line 8
    .line 9
    check-cast p0, Lcom/apple/android/music/model/BasePlaybackItem;

    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/apple/android/music/model/BasePlaybackItem;->getContentRating()Lcom/apple/android/music/model/ContentRating;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    if-nez p0, :cond_0

    .line 16
    .line 17
    const/4 p0, 0x0

    .line 18
    return p0

    .line 19
    :cond_0
    invoke-virtual {p0}, Lcom/apple/android/music/model/ContentRating;->getValue()Ljava/lang/Integer;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    if-eqz v0, :cond_1

    .line 24
    .line 25
    invoke-virtual {p0}, Lcom/apple/android/music/model/ContentRating;->getValue()Ljava/lang/Integer;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    invoke-virtual {p0}, Ljava/lang/Integer;->intValue()I

    .line 30
    .line 31
    .line 32
    move-result p0

    .line 33
    return p0

    .line 34
    :cond_1
    invoke-virtual {p0}, Lcom/apple/android/music/model/ContentRating;->isExplicit()Z

    .line 35
    .line 36
    .line 37
    move-result p0

    .line 38
    if-eqz p0, :cond_2

    .line 39
    .line 40
    return v2

    .line 41
    :cond_2
    return v1

    .line 42
    :cond_3
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->isExplicit()Z

    .line 43
    .line 44
    .line 45
    move-result p0

    .line 46
    if-eqz p0, :cond_4

    .line 47
    .line 48
    return v2

    .line 49
    :cond_4
    return v1
.end method

.method private static convertType(I)I
    .locals 2

    .line 1
    const/4 v0, 0x1

    .line 2
    if-eq p0, v0, :cond_6

    .line 3
    .line 4
    const/4 v1, 0x2

    .line 5
    if-eq p0, v1, :cond_5

    .line 6
    .line 7
    const/16 v1, 0xe

    .line 8
    .line 9
    if-eq p0, v1, :cond_4

    .line 10
    .line 11
    const/16 v1, 0x1b

    .line 12
    .line 13
    if-eq p0, v1, :cond_3

    .line 14
    .line 15
    const/16 v1, 0x24

    .line 16
    .line 17
    if-eq p0, v1, :cond_6

    .line 18
    .line 19
    const/16 v0, 0x2a

    .line 20
    .line 21
    if-eq p0, v0, :cond_2

    .line 22
    .line 23
    const/16 v0, 0x1e

    .line 24
    .line 25
    if-eq p0, v0, :cond_1

    .line 26
    .line 27
    const/16 v0, 0x1f

    .line 28
    .line 29
    if-eq p0, v0, :cond_0

    .line 30
    .line 31
    const/4 p0, 0x0

    .line 32
    return p0

    .line 33
    :cond_0
    const/4 p0, 0x7

    .line 34
    return p0

    .line 35
    :cond_1
    const/4 p0, 0x3

    .line 36
    return p0

    .line 37
    :cond_2
    const/4 p0, 0x5

    .line 38
    return p0

    .line 39
    :cond_3
    const/4 p0, 0x4

    .line 40
    return p0

    .line 41
    :cond_4
    const/4 p0, 0x6

    .line 42
    return p0

    .line 43
    :cond_5
    return v1

    .line 44
    :cond_6
    return v0
.end method

.method public static fromPlaybackItem(Lcom/apple/android/music/model/PlaybackItem;)Lcom/apple/android/music/playback/model/StoreMediaItem;
    .locals 8

    .line 1
    invoke-interface {p0}, Lcom/apple/android/music/model/PlaybackItem;->getSubscriptionStoreId()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    const-string v1, "0"

    .line 8
    .line 9
    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    if-eqz v1, :cond_1

    .line 14
    .line 15
    :cond_0
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    :cond_1
    new-instance v1, Lcom/apple/android/music/playback/model/StoreMediaItem;

    .line 20
    .line 21
    invoke-direct {v1}, Lcom/apple/android/music/playback/model/StoreMediaItem;-><init>()V

    .line 22
    .line 23
    .line 24
    iput-object v0, v1, Lcom/apple/android/music/playback/model/StoreMediaItem;->id:Ljava/lang/String;

    .line 25
    .line 26
    invoke-interface {p0}, Lcom/apple/android/music/model/PlaybackItem;->getPersistentId()J

    .line 27
    .line 28
    .line 29
    move-result-wide v2

    .line 30
    iput-wide v2, v1, Lcom/apple/android/music/playback/model/StoreMediaItem;->persistentId:J

    .line 31
    .line 32
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 33
    .line 34
    .line 35
    move-result v0

    .line 36
    invoke-static {v0}, Lcom/apple/android/music/playback/model/StoreMediaItemConverter;->convertType(I)I

    .line 37
    .line 38
    .line 39
    move-result v0

    .line 40
    iput v0, v1, Lcom/apple/android/music/playback/model/StoreMediaItem;->type:I

    .line 41
    .line 42
    invoke-interface {p0}, Lcom/apple/android/music/model/PlaybackItem;->getPlaybackEndpointType()I

    .line 43
    .line 44
    .line 45
    move-result v0

    .line 46
    iput v0, v1, Lcom/apple/android/music/playback/model/StoreMediaItem;->playbackEndpointType:I

    .line 47
    .line 48
    invoke-interface {p0}, Lcom/apple/android/music/model/PlaybackItem;->getDownloadParams()Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    iput-object v0, v1, Lcom/apple/android/music/playback/model/StoreMediaItem;->downloadParams:Ljava/lang/String;

    .line 53
    .line 54
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getTitle()Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    iput-object v0, v1, Lcom/apple/android/music/playback/model/StoreMediaItem;->title:Ljava/lang/String;

    .line 59
    .line 60
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getCollectionId()Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    iput-object v0, v1, Lcom/apple/android/music/playback/model/StoreMediaItem;->albumId:Ljava/lang/String;

    .line 65
    .line 66
    invoke-interface {p0}, Lcom/apple/android/music/model/PlaybackItem;->getCollectionName()Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object v0

    .line 70
    iput-object v0, v1, Lcom/apple/android/music/playback/model/StoreMediaItem;->albumTitle:Ljava/lang/String;

    .line 71
    .line 72
    invoke-interface {p0}, Lcom/apple/android/music/model/PlaybackItem;->getArtistName()Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    move-result-object v0

    .line 76
    iput-object v0, v1, Lcom/apple/android/music/playback/model/StoreMediaItem;->artistName:Ljava/lang/String;

    .line 77
    .line 78
    invoke-interface {p0}, Lcom/apple/android/music/model/PlaybackItem;->getArtistName()Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object v0

    .line 82
    iput-object v0, v1, Lcom/apple/android/music/playback/model/StoreMediaItem;->albumArtistName:Ljava/lang/String;

    .line 83
    .line 84
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getUrl()Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    move-result-object v0

    .line 88
    iput-object v0, v1, Lcom/apple/android/music/playback/model/StoreMediaItem;->url:Ljava/lang/String;

    .line 89
    .line 90
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getImageUrl()Ljava/lang/String;

    .line 91
    .line 92
    .line 93
    move-result-object v0

    .line 94
    iput-object v0, v1, Lcom/apple/android/music/playback/model/StoreMediaItem;->artworkUrl:Ljava/lang/String;

    .line 95
    .line 96
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getArtworkBGColor()Ljava/lang/String;

    .line 97
    .line 98
    .line 99
    move-result-object v0

    .line 100
    invoke-static {v0}, Lcom/apple/android/music/utils/F;->o(Ljava/lang/String;)I

    .line 101
    .line 102
    .line 103
    move-result v0

    .line 104
    iput v0, v1, Lcom/apple/android/music/playback/model/StoreMediaItem;->artworkBgColor:I

    .line 105
    .line 106
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getArtworkJoeColors()[Ljava/lang/String;

    .line 107
    .line 108
    .line 109
    move-result-object v0

    .line 110
    iput-object v0, v1, Lcom/apple/android/music/playback/model/StoreMediaItem;->artworkJoeColors:[Ljava/lang/String;

    .line 111
    .line 112
    const/4 v0, 0x0

    .line 113
    iput-object v0, v1, Lcom/apple/android/music/playback/model/StoreMediaItem;->genreName:Ljava/lang/String;

    .line 114
    .line 115
    invoke-static {p0}, Lcom/apple/android/music/playback/model/StoreMediaItemConverter;->getComposerName(Lcom/apple/android/music/model/PlaybackItem;)Ljava/lang/String;

    .line 116
    .line 117
    .line 118
    move-result-object v2

    .line 119
    iput-object v2, v1, Lcom/apple/android/music/playback/model/StoreMediaItem;->composerName:Ljava/lang/String;

    .line 120
    .line 121
    invoke-interface {p0}, Lcom/apple/android/music/model/PlaybackItem;->isAvailable()Z

    .line 122
    .line 123
    .line 124
    move-result v2

    .line 125
    iput-boolean v2, v1, Lcom/apple/android/music/playback/model/StoreMediaItem;->available:Z

    .line 126
    .line 127
    invoke-interface {p0}, Lcom/apple/android/music/model/PlaybackItem;->getPlaybackDuration()J

    .line 128
    .line 129
    .line 130
    move-result-wide v2

    .line 131
    iput-wide v2, v1, Lcom/apple/android/music/playback/model/StoreMediaItem;->duration:J

    .line 132
    .line 133
    invoke-static {p0}, Lcom/apple/android/music/playback/model/StoreMediaItemConverter;->getAttribution(Lcom/apple/android/music/model/PlaybackItem;)Ljava/lang/String;

    .line 134
    .line 135
    .line 136
    move-result-object v2

    .line 137
    iput-object v2, v1, Lcom/apple/android/music/playback/model/StoreMediaItem;->attribution:Ljava/lang/String;

    .line 138
    .line 139
    invoke-interface {p0}, Lcom/apple/android/music/model/PlaybackItem;->isVocalAttenuationAllowed()Z

    .line 140
    .line 141
    .line 142
    move-result v2

    .line 143
    iput-boolean v2, v1, Lcom/apple/android/music/playback/model/StoreMediaItem;->isVocalAttenuationAllowed:Z

    .line 144
    .line 145
    instance-of v2, p0, Lcom/apple/android/music/model/BasePlaybackItem;

    .line 146
    .line 147
    const/4 v3, 0x0

    .line 148
    if-eqz v2, :cond_2

    .line 149
    .line 150
    move-object v2, p0

    .line 151
    check-cast v2, Lcom/apple/android/music/model/BasePlaybackItem;

    .line 152
    .line 153
    invoke-virtual {v2}, Lcom/apple/android/music/model/BaseContentItem;->getArtistId()Ljava/lang/String;

    .line 154
    .line 155
    .line 156
    move-result-object v4

    .line 157
    iput-object v4, v1, Lcom/apple/android/music/playback/model/StoreMediaItem;->artistId:Ljava/lang/String;

    .line 158
    .line 159
    invoke-virtual {v2}, Lcom/apple/android/music/model/BaseContentItem;->isStrictLibraryInstance()Z

    .line 160
    .line 161
    .line 162
    move-result v2

    .line 163
    goto :goto_0

    .line 164
    :cond_2
    move v2, v3

    .line 165
    :goto_0
    const-wide/16 v4, 0x3e8

    .line 166
    .line 167
    if-eqz v2, :cond_3

    .line 168
    .line 169
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 170
    .line 171
    .line 172
    move-result v2

    .line 173
    const/16 v6, 0x1b

    .line 174
    .line 175
    if-eq v2, v6, :cond_4

    .line 176
    .line 177
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 178
    .line 179
    .line 180
    move-result v2

    .line 181
    const/16 v6, 0x1e

    .line 182
    .line 183
    if-eq v2, v6, :cond_4

    .line 184
    .line 185
    iget-wide v6, v1, Lcom/apple/android/music/playback/model/StoreMediaItem;->duration:J

    .line 186
    .line 187
    mul-long/2addr v6, v4

    .line 188
    iput-wide v6, v1, Lcom/apple/android/music/playback/model/StoreMediaItem;->duration:J

    .line 189
    .line 190
    goto :goto_1

    .line 191
    :cond_3
    iget-wide v6, v1, Lcom/apple/android/music/playback/model/StoreMediaItem;->duration:J

    .line 192
    .line 193
    mul-long/2addr v6, v4

    .line 194
    iput-wide v6, v1, Lcom/apple/android/music/playback/model/StoreMediaItem;->duration:J

    .line 195
    .line 196
    :cond_4
    :goto_1
    iget-wide v4, v1, Lcom/apple/android/music/playback/model/StoreMediaItem;->duration:J

    .line 197
    .line 198
    const-wide/16 v6, 0x0

    .line 199
    .line 200
    cmp-long v2, v4, v6

    .line 201
    .line 202
    if-gtz v2, :cond_5

    .line 203
    .line 204
    const-wide/16 v4, -0x1

    .line 205
    .line 206
    iput-wide v4, v1, Lcom/apple/android/music/playback/model/StoreMediaItem;->duration:J

    .line 207
    .line 208
    :cond_5
    iput-object v0, v1, Lcom/apple/android/music/playback/model/StoreMediaItem;->releaseDate:Ljava/util/Date;

    .line 209
    .line 210
    invoke-interface {p0}, Lcom/apple/android/music/model/PlaybackItem;->getTrackNumber()I

    .line 211
    .line 212
    .line 213
    move-result v0

    .line 214
    iput v0, v1, Lcom/apple/android/music/playback/model/StoreMediaItem;->albumTrackNumber:I

    .line 215
    .line 216
    invoke-interface {p0}, Lcom/apple/android/music/model/PlaybackItem;->getAlbumDiscNumber()I

    .line 217
    .line 218
    .line 219
    move-result v0

    .line 220
    iput v0, v1, Lcom/apple/android/music/playback/model/StoreMediaItem;->albumDiscNumber:I

    .line 221
    .line 222
    iput v3, v1, Lcom/apple/android/music/playback/model/StoreMediaItem;->albumDiscCount:I

    .line 223
    .line 224
    invoke-static {p0}, Lcom/apple/android/music/playback/model/StoreMediaItemConverter;->convertContentRating(Lcom/apple/android/music/model/PlaybackItem;)I

    .line 225
    .line 226
    .line 227
    move-result v0

    .line 228
    iput v0, v1, Lcom/apple/android/music/playback/model/StoreMediaItem;->explicitContentRating:I

    .line 229
    .line 230
    invoke-interface {p0}, Lcom/apple/android/music/model/PlaybackItem;->hasLyrics()Z

    .line 231
    .line 232
    .line 233
    move-result v0

    .line 234
    iput-boolean v0, v1, Lcom/apple/android/music/playback/model/StoreMediaItem;->lyricsAvailable:Z

    .line 235
    .line 236
    invoke-interface {p0}, Lcom/apple/android/music/model/PlaybackItem;->getDownloadLocation()Ljava/lang/String;

    .line 237
    .line 238
    .line 239
    move-result-object v0

    .line 240
    if-eqz v0, :cond_6

    .line 241
    .line 242
    new-instance v2, Ljava/io/File;

    .line 243
    .line 244
    sget-object v4, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 245
    .line 246
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 247
    .line 248
    .line 249
    move-result-object v4

    .line 250
    invoke-static {v4}, Lcom/apple/android/music/download/a;->b(Landroid/content/Context;)Ljava/io/File;

    .line 251
    .line 252
    .line 253
    move-result-object v4

    .line 254
    invoke-direct {v2, v4, v0}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 255
    .line 256
    .line 257
    invoke-static {v2}, Landroid/net/Uri;->fromFile(Ljava/io/File;)Landroid/net/Uri;

    .line 258
    .line 259
    .line 260
    move-result-object v0

    .line 261
    invoke-virtual {v0}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 262
    .line 263
    .line 264
    move-result-object v0

    .line 265
    iput-object v0, v1, Lcom/apple/android/music/playback/model/StoreMediaItem;->assetUrl:Ljava/lang/String;

    .line 266
    .line 267
    goto :goto_2

    .line 268
    :cond_6
    invoke-interface {p0}, Lcom/apple/android/music/model/PlaybackItem;->getAssetUrl()Ljava/lang/String;

    .line 269
    .line 270
    .line 271
    move-result-object v0

    .line 272
    iput-object v0, v1, Lcom/apple/android/music/playback/model/StoreMediaItem;->assetUrl:Ljava/lang/String;

    .line 273
    .line 274
    :goto_2
    invoke-interface {p0}, Lcom/apple/android/music/model/PlaybackItem;->shouldBookmarkPlayPosition()Z

    .line 275
    .line 276
    .line 277
    move-result v0

    .line 278
    iput-boolean v0, v1, Lcom/apple/android/music/playback/model/StoreMediaItem;->shouldBookmarkPlayPosition:Z

    .line 279
    .line 280
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 281
    .line 282
    .line 283
    move-result v0

    .line 284
    const/4 v2, 0x1

    .line 285
    if-eq v0, v2, :cond_7

    .line 286
    .line 287
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 288
    .line 289
    .line 290
    move-result v0

    .line 291
    const/16 v2, 0x24

    .line 292
    .line 293
    if-eq v0, v2, :cond_7

    .line 294
    .line 295
    goto :goto_3

    .line 296
    :cond_7
    move-object v0, p0

    .line 297
    check-cast v0, Lcom/apple/android/music/model/Song;

    .line 298
    .line 299
    invoke-virtual {v0}, Lcom/apple/android/music/model/Song;->isShowComposer()Z

    .line 300
    .line 301
    .line 302
    move-result v3

    .line 303
    :goto_3
    iput-boolean v3, v1, Lcom/apple/android/music/playback/model/StoreMediaItem;->shouldShowComposerAsArtist:Z

    .line 304
    .line 305
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getAudioTraits()I

    .line 306
    .line 307
    .line 308
    move-result v0

    .line 309
    iput v0, v1, Lcom/apple/android/music/playback/model/StoreMediaItem;->audioTraits:I

    .line 310
    .line 311
    invoke-interface {p0}, Lcom/apple/android/music/model/PlaybackItem;->getAssetRootDir()Ljava/lang/String;

    .line 312
    .line 313
    .line 314
    move-result-object v0

    .line 315
    iput-object v0, v1, Lcom/apple/android/music/playback/model/StoreMediaItem;->assetsRootDir:Ljava/lang/String;

    .line 316
    .line 317
    invoke-interface {p0}, Lcom/apple/android/music/model/PlaybackItem;->isContinuousPlayback()Z

    .line 318
    .line 319
    .line 320
    move-result v0

    .line 321
    iput-boolean v0, v1, Lcom/apple/android/music/playback/model/StoreMediaItem;->isFromContinuousPlayback:Z

    .line 322
    .line 323
    instance-of v0, p0, Lcom/apple/android/music/model/Song;

    .line 324
    .line 325
    if-eqz v0, :cond_8

    .line 326
    .line 327
    move-object v0, p0

    .line 328
    check-cast v0, Lcom/apple/android/music/model/Song;

    .line 329
    .line 330
    invoke-virtual {v0}, Lcom/apple/android/music/model/Song;->getEditorialVideos()Ljava/util/Map;

    .line 331
    .line 332
    .line 333
    move-result-object v0

    .line 334
    iput-object v0, v1, Lcom/apple/android/music/playback/model/StoreMediaItem;->editorialVideos:Ljava/util/Map;

    .line 335
    .line 336
    :cond_8
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getSocialProfiles()Ljava/util/Collection;

    .line 337
    .line 338
    .line 339
    move-result-object v0

    .line 340
    if-eqz v0, :cond_9

    .line 341
    .line 342
    invoke-interface {v0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 343
    .line 344
    .line 345
    move-result-object v0

    .line 346
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 347
    .line 348
    .line 349
    move-result v2

    .line 350
    if-eqz v2, :cond_9

    .line 351
    .line 352
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 353
    .line 354
    .line 355
    move-result-object v0

    .line 356
    check-cast v0, Lcom/apple/android/music/model/CollectionItemView;

    .line 357
    .line 358
    check-cast v0, Lcom/apple/android/music/model/SocialProfile;

    .line 359
    .line 360
    iput-object v0, v1, Lcom/apple/android/music/playback/model/StoreMediaItem;->socialProfile:Lcom/apple/android/music/model/SocialProfile;

    .line 361
    .line 362
    :cond_9
    invoke-interface {p0}, Lcom/apple/android/music/model/PlaybackItem;->getRadioStationId()Ljava/lang/String;

    .line 363
    .line 364
    .line 365
    move-result-object p0

    .line 366
    iput-object p0, v1, Lcom/apple/android/music/playback/model/StoreMediaItem;->radioStationId:Ljava/lang/String;

    .line 367
    .line 368
    return-object v1
.end method

.method private static getAttribution(Lcom/apple/android/music/model/PlaybackItem;)Ljava/lang/String;
    .locals 1

    .line 1
    instance-of v0, p0, Lcom/apple/android/music/model/Song;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    check-cast p0, Lcom/apple/android/music/model/Song;

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/apple/android/music/model/Song;->getAttribution()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0

    .line 12
    :cond_0
    const/4 p0, 0x0

    .line 13
    return-object p0
.end method

.method private static getComposerName(Lcom/apple/android/music/model/PlaybackItem;)Ljava/lang/String;
    .locals 1

    .line 1
    instance-of v0, p0, Lcom/apple/android/music/model/Song;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    check-cast p0, Lcom/apple/android/music/model/Song;

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/apple/android/music/model/Song;->getComposerName()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0

    .line 12
    :cond_0
    const/4 p0, 0x0

    .line 13
    return-object p0
.end method
