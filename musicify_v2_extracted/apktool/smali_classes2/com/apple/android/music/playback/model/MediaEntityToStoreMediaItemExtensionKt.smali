.class public final Lcom/apple/android/music/playback/model/MediaEntityToStoreMediaItemExtensionKt;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0016\n\u0000\n\u0002\u0010\u0008\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002\u001a\n\u0010\u0003\u001a\u00020\u0004*\u00020\u0005\u00a8\u0006\u0006"
    }
    d2 = {
        "toStoreMediaItemType",
        "",
        "",
        "toStoreMediaItem",
        "Lcom/apple/android/music/playback/model/StoreMediaItem;",
        "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
        "SV_MediaPlayback_fuseRelease"
    }
    k = 0x2
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# direct methods
.method public static final toStoreMediaItem(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Lcom/apple/android/music/playback/model/StoreMediaItem;
    .locals 4

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lcom/apple/android/music/playback/model/StoreMediaItem;

    .line 7
    .line 8
    invoke-direct {v0}, Lcom/apple/android/music/playback/model/StoreMediaItem;-><init>()V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    iput-object v1, v0, Lcom/apple/android/music/playback/model/StoreMediaItem;->id:Ljava/lang/String;

    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    const/4 v2, 0x0

    .line 22
    if-eqz v1, :cond_0

    .line 23
    .line 24
    const-string v3, "albums"

    .line 25
    .line 26
    invoke-interface {v1, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    check-cast v1, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 31
    .line 32
    if-eqz v1, :cond_0

    .line 33
    .line 34
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    if-eqz v1, :cond_0

    .line 39
    .line 40
    invoke-static {v1}, Lbi/n;->Q([Ljava/lang/Object;)Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object v1

    .line 44
    check-cast v1, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 45
    .line 46
    if-eqz v1, :cond_0

    .line 47
    .line 48
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object v1

    .line 52
    goto :goto_0

    .line 53
    :cond_0
    move-object v1, v2

    .line 54
    :goto_0
    iput-object v1, v0, Lcom/apple/android/music/playback/model/StoreMediaItem;->albumId:Ljava/lang/String;

    .line 55
    .line 56
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->isExplicit()Z

    .line 57
    .line 58
    .line 59
    move-result v1

    .line 60
    if-eqz v1, :cond_1

    .line 61
    .line 62
    const/16 v1, 0x1f4

    .line 63
    .line 64
    goto :goto_1

    .line 65
    :cond_1
    const/16 v1, 0x64

    .line 66
    .line 67
    :goto_1
    iput v1, v0, Lcom/apple/android/music/playback/model/StoreMediaItem;->explicitContentRating:I

    .line 68
    .line 69
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getKind()Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object v1

    .line 73
    if-nez v1, :cond_2

    .line 74
    .line 75
    const-string v1, ""

    .line 76
    .line 77
    :cond_2
    invoke-static {v1}, Lcom/apple/android/music/playback/model/MediaEntityToStoreMediaItemExtensionKt;->toStoreMediaItemType(Ljava/lang/String;)I

    .line 78
    .line 79
    .line 80
    move-result v1

    .line 81
    iput v1, v0, Lcom/apple/android/music/playback/model/StoreMediaItem;->type:I

    .line 82
    .line 83
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move-result-object v1

    .line 87
    iput-object v1, v0, Lcom/apple/android/music/playback/model/StoreMediaItem;->title:Ljava/lang/String;

    .line 88
    .line 89
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 90
    .line 91
    .line 92
    move-result-object v1

    .line 93
    if-eqz v1, :cond_3

    .line 94
    .line 95
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getAlbumName()Ljava/lang/String;

    .line 96
    .line 97
    .line 98
    move-result-object v1

    .line 99
    goto :goto_2

    .line 100
    :cond_3
    move-object v1, v2

    .line 101
    :goto_2
    iput-object v1, v0, Lcom/apple/android/music/playback/model/StoreMediaItem;->albumTitle:Ljava/lang/String;

    .line 102
    .line 103
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 104
    .line 105
    .line 106
    move-result-object v1

    .line 107
    if-eqz v1, :cond_4

    .line 108
    .line 109
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getArtistName()Ljava/lang/String;

    .line 110
    .line 111
    .line 112
    move-result-object v1

    .line 113
    goto :goto_3

    .line 114
    :cond_4
    move-object v1, v2

    .line 115
    :goto_3
    iput-object v1, v0, Lcom/apple/android/music/playback/model/StoreMediaItem;->artistName:Ljava/lang/String;

    .line 116
    .line 117
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getUrl()Ljava/lang/String;

    .line 118
    .line 119
    .line 120
    move-result-object v1

    .line 121
    iput-object v1, v0, Lcom/apple/android/music/playback/model/StoreMediaItem;->url:Ljava/lang/String;

    .line 122
    .line 123
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 124
    .line 125
    .line 126
    move-result-object v1

    .line 127
    if-eqz v1, :cond_5

    .line 128
    .line 129
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getArtwork()Lcom/apple/android/music/mediaapi/models/internals/Artwork;

    .line 130
    .line 131
    .line 132
    move-result-object v1

    .line 133
    if-eqz v1, :cond_5

    .line 134
    .line 135
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->getUrl()Ljava/lang/String;

    .line 136
    .line 137
    .line 138
    move-result-object v1

    .line 139
    goto :goto_4

    .line 140
    :cond_5
    move-object v1, v2

    .line 141
    :goto_4
    iput-object v1, v0, Lcom/apple/android/music/playback/model/StoreMediaItem;->artworkUrl:Ljava/lang/String;

    .line 142
    .line 143
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 144
    .line 145
    .line 146
    move-result-object v1

    .line 147
    if-eqz v1, :cond_6

    .line 148
    .line 149
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getReleaseDate()Ljava/util/Date;

    .line 150
    .line 151
    .line 152
    move-result-object v2

    .line 153
    :cond_6
    iput-object v2, v0, Lcom/apple/android/music/playback/model/StoreMediaItem;->releaseDate:Ljava/util/Date;

    .line 154
    .line 155
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 156
    .line 157
    .line 158
    move-result-object v1

    .line 159
    const/4 v2, 0x0

    .line 160
    if-eqz v1, :cond_7

    .line 161
    .line 162
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->isVocalAttenuationAllowed()Ljava/lang/Boolean;

    .line 163
    .line 164
    .line 165
    move-result-object v1

    .line 166
    if-eqz v1, :cond_7

    .line 167
    .line 168
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 169
    .line 170
    .line 171
    move-result v1

    .line 172
    goto :goto_5

    .line 173
    :cond_7
    move v1, v2

    .line 174
    :goto_5
    iput-boolean v1, v0, Lcom/apple/android/music/playback/model/StoreMediaItem;->isVocalAttenuationAllowed:Z

    .line 175
    .line 176
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->isAvailable()Z

    .line 177
    .line 178
    .line 179
    move-result v1

    .line 180
    iput-boolean v1, v0, Lcom/apple/android/music/playback/model/StoreMediaItem;->available:Z

    .line 181
    .line 182
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 183
    .line 184
    .line 185
    move-result-object v1

    .line 186
    if-eqz v1, :cond_8

    .line 187
    .line 188
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getHasLyrics()Ljava/lang/Boolean;

    .line 189
    .line 190
    .line 191
    move-result-object v1

    .line 192
    if-eqz v1, :cond_8

    .line 193
    .line 194
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 195
    .line 196
    .line 197
    move-result v2

    .line 198
    :cond_8
    iput-boolean v2, v0, Lcom/apple/android/music/playback/model/StoreMediaItem;->lyricsAvailable:Z

    .line 199
    .line 200
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getEditorialVideos()Ljava/util/Map;

    .line 201
    .line 202
    .line 203
    move-result-object v1

    .line 204
    iput-object v1, v0, Lcom/apple/android/music/playback/model/StoreMediaItem;->editorialVideos:Ljava/util/Map;

    .line 205
    .line 206
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 207
    .line 208
    .line 209
    move-result-object v1

    .line 210
    if-eqz v1, :cond_9

    .line 211
    .line 212
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getDurationInMillis()Ljava/lang/Long;

    .line 213
    .line 214
    .line 215
    move-result-object v1

    .line 216
    if-eqz v1, :cond_9

    .line 217
    .line 218
    invoke-virtual {v1}, Ljava/lang/Long;->longValue()J

    .line 219
    .line 220
    .line 221
    move-result-wide v1

    .line 222
    goto :goto_6

    .line 223
    :cond_9
    const-wide/16 v1, -0x1

    .line 224
    .line 225
    :goto_6
    iput-wide v1, v0, Lcom/apple/android/music/playback/model/StoreMediaItem;->duration:J

    .line 226
    .line 227
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getArtworkJoeColors()[Ljava/lang/String;

    .line 228
    .line 229
    .line 230
    move-result-object p0

    .line 231
    iput-object p0, v0, Lcom/apple/android/music/playback/model/StoreMediaItem;->artworkJoeColors:[Ljava/lang/String;

    .line 232
    .line 233
    return-object v0
.end method

.method public static final toStoreMediaItemType(Ljava/lang/String;)I
    .locals 1

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "song"

    .line 7
    .line 8
    invoke-virtual {p0, v0}, Ljava/lang/String;->compareTo(Ljava/lang/String;)I

    .line 9
    .line 10
    .line 11
    move-result p0

    .line 12
    if-nez p0, :cond_0

    .line 13
    .line 14
    const/4 p0, 0x1

    .line 15
    return p0

    .line 16
    :cond_0
    const/4 p0, 0x0

    .line 17
    return p0
.end method
