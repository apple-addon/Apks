.class public final Lcom/apple/android/music/playback/model/StoreMediaItemMapper;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field private static final COLUMN_ALBUM_ARTIST_NAME:Ljava/lang/String; = "album_artist_name"

.field private static final COLUMN_ALBUM_DISC_COUNT:Ljava/lang/String; = "album_disc_count"

.field private static final COLUMN_ALBUM_DISC_NUMBER:Ljava/lang/String; = "album_disc_number"

.field private static final COLUMN_ALBUM_ID:Ljava/lang/String; = "album_id"

.field private static final COLUMN_ALBUM_TITLE:Ljava/lang/String; = "album_title"

.field private static final COLUMN_ALBUM_TRACK_COUNT:Ljava/lang/String; = "album_track_count"

.field private static final COLUMN_ALBUM_TRACK_NUMBER:Ljava/lang/String; = "album_track_number"

.field private static final COLUMN_ARTIST_ID:Ljava/lang/String; = "artist_id"

.field private static final COLUMN_ARTIST_NAME:Ljava/lang/String; = "artist_name"

.field private static final COLUMN_ARTWORK_JOE_COLORS:Ljava/lang/String; = "artwork_joe_colors"

.field private static final COLUMN_ARTWORK_URL:Ljava/lang/String; = "artwork_url"

.field private static final COLUMN_ASSET_ROOT_DIR:Ljava/lang/String; = "assetRootDir"

.field private static final COLUMN_ASSET_URL:Ljava/lang/String; = "asset_url"

.field private static final COLUMN_AUDIO_TRAITS:Ljava/lang/String; = "audio_traits"

.field private static final COLUMN_AVAILABLE:Ljava/lang/String; = "available"

.field private static final COLUMN_CLOUD_LIBRARY_UNIVERSAL_ID:Ljava/lang/String; = "cloud_library_universal_id"

.field private static final COLUMN_COMPOSER_NAME:Ljava/lang/String; = "composer_name"

.field private static final COLUMN_DURATION:Ljava/lang/String; = "duration"

.field private static final COLUMN_EDITORIAL_VIDEOS:Ljava/lang/String; = "editorial_videos"

.field private static final COLUMN_EXPLICIT_CONTENT_RATING:Ljava/lang/String; = "explicit_content_rating"

.field private static final COLUMN_GENRE_NAME:Ljava/lang/String; = "genre_name"

.field private static final COLUMN_IS_VOCAL_ATTENUATION_ALLOWED:Ljava/lang/String; = "is_vocal_attenuation_allowed"

.field private static final COLUMN_LYRICS_AVAILABLE:Ljava/lang/String; = "lyrics_available"

.field public static final COLUMN_PERSISTENT_ID:Ljava/lang/String; = "persistent_id"

.field private static final COLUMN_PLAYBACK_QUERY_PARAMS:Ljava/lang/String; = "playback_query_params"

.field private static final COLUMN_PLAYLIST_ID:Ljava/lang/String; = "playlist_id"

.field private static final COLUMN_RADIO_STATION_ID:Ljava/lang/String; = "radio_station_id"

.field private static final COLUMN_RELEASE_DATE:Ljava/lang/String; = "release_date"

.field private static final COLUMN_REPORTING_ADAM_ID:Ljava/lang/String; = "reporting_adam_id"

.field private static final COLUMN_SHOULD_BOOKMARK_PLAY_POSITION:Ljava/lang/String; = "media_should_bookmark_play_position"

.field public static final COLUMN_STORE_ID:Ljava/lang/String; = "store_id"

.field private static final COLUMN_SUBSCRIPTION_STORE_ID:Ljava/lang/String; = "subscription_store_id"

.field private static final COLUMN_TITLE:Ljava/lang/String; = "title"

.field private static final COLUMN_TYPE:Ljava/lang/String; = "type"

.field private static final COLUMN_URL:Ljava/lang/String; = "url"

.field private static final INDEX_AVAILABLE:Ljava/lang/String; = "media_item_available"

.field private static final INDEX_EXPLICIT_RATING:Ljava/lang/String; = "media_item_explicit_rating"

.field public static final TABLE_NAME:Ljava/lang/String; = "media_item"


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

.method public static createTables(Landroid/database/sqlite/SQLiteDatabase;)V
    .locals 1

    .line 1
    const-string v0, "CREATE TABLE media_item (store_id TEXT PRIMARY KEY, persistent_id INTEGER, type INTEGER, title TEXT, album_id INTEGER, album_title TEXT, artist_id INTEGER, artist_name TEXT, album_artist_name TEXT, url TEXT, artwork_url TEXT, asset_url TEXT, genre_name TEXT, composer_name TEXT, duration INTEGER, available INTEGER, release_date INTEGER, album_track_number INTEGER, album_track_count INTEGER, album_disc_number INTEGER, album_disc_count INTEGER, explicit_content_rating INTEGER, lyrics_available INTEGER, is_vocal_attenuation_allowed INTEGER, media_should_bookmark_play_position INTEGER, audio_traits TEXT, assetRootDir TEXT, playback_query_params TEXT, cloud_library_universal_id TEXT, subscription_store_id INTEGER, reporting_adam_id INTEGER, playlist_id TEXT, editorial_videos TEXT, artwork_joe_colors TEXT, radio_station_id TEXT);"

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "CREATE INDEX media_item_available ON media_item (available);"

    .line 7
    .line 8
    invoke-virtual {p0, v0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "CREATE INDEX media_item_explicit_rating ON media_item (explicit_content_rating);"

    .line 12
    .line 13
    invoke-virtual {p0, v0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public static deleteData(Landroid/database/sqlite/SQLiteDatabase;)V
    .locals 2

    .line 1
    const-string v0, "media_item"

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {p0, v0, v1, v1}, Landroid/database/sqlite/SQLiteDatabase;->delete(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)I

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public static deleteTables(Landroid/database/sqlite/SQLiteDatabase;)V
    .locals 1

    .line 1
    const-string v0, "DROP INDEX IF EXISTS media_item_available"

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "DROP INDEX IF EXISTS media_item_explicit_rating"

    .line 7
    .line 8
    invoke-virtual {p0, v0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "DROP TABLE IF EXISTS media_item;"

    .line 12
    .line 13
    invoke-virtual {p0, v0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public static fromCursor(Landroid/database/Cursor;)Lcom/apple/android/music/playback/model/StoreMediaItem;
    .locals 7

    .line 1
    new-instance v0, Lcom/apple/android/music/playback/model/StoreMediaItem;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/apple/android/music/playback/model/StoreMediaItem;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "store_id"

    .line 7
    .line 8
    invoke-interface {p0, v1}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 9
    .line 10
    .line 11
    move-result v2

    .line 12
    invoke-interface {p0, v2}, Landroid/database/Cursor;->isNull(I)Z

    .line 13
    .line 14
    .line 15
    move-result v2

    .line 16
    if-nez v2, :cond_0

    .line 17
    .line 18
    invoke-interface {p0, v1}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    invoke-interface {p0, v1}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    iput-object v1, v0, Lcom/apple/android/music/playback/model/StoreMediaItem;->id:Ljava/lang/String;

    .line 27
    .line 28
    :cond_0
    const-string v1, "persistent_id"

    .line 29
    .line 30
    invoke-interface {p0, v1}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 31
    .line 32
    .line 33
    move-result v1

    .line 34
    invoke-interface {p0, v1}, Landroid/database/Cursor;->getLong(I)J

    .line 35
    .line 36
    .line 37
    move-result-wide v1

    .line 38
    iput-wide v1, v0, Lcom/apple/android/music/playback/model/StoreMediaItem;->persistentId:J

    .line 39
    .line 40
    const-string v1, "type"

    .line 41
    .line 42
    invoke-interface {p0, v1}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 43
    .line 44
    .line 45
    move-result v1

    .line 46
    invoke-interface {p0, v1}, Landroid/database/Cursor;->getInt(I)I

    .line 47
    .line 48
    .line 49
    move-result v1

    .line 50
    iput v1, v0, Lcom/apple/android/music/playback/model/StoreMediaItem;->type:I

    .line 51
    .line 52
    const-string v1, "title"

    .line 53
    .line 54
    invoke-interface {p0, v1}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 55
    .line 56
    .line 57
    move-result v1

    .line 58
    invoke-interface {p0, v1}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object v1

    .line 62
    iput-object v1, v0, Lcom/apple/android/music/playback/model/StoreMediaItem;->title:Ljava/lang/String;

    .line 63
    .line 64
    const-string v1, "album_id"

    .line 65
    .line 66
    invoke-interface {p0, v1}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 67
    .line 68
    .line 69
    move-result v2

    .line 70
    invoke-interface {p0, v2}, Landroid/database/Cursor;->isNull(I)Z

    .line 71
    .line 72
    .line 73
    move-result v2

    .line 74
    if-nez v2, :cond_1

    .line 75
    .line 76
    invoke-interface {p0, v1}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 77
    .line 78
    .line 79
    move-result v1

    .line 80
    invoke-interface {p0, v1}, Landroid/database/Cursor;->getLong(I)J

    .line 81
    .line 82
    .line 83
    move-result-wide v1

    .line 84
    invoke-static {v1, v2}, Ljava/lang/Long;->toString(J)Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    move-result-object v1

    .line 88
    iput-object v1, v0, Lcom/apple/android/music/playback/model/StoreMediaItem;->albumId:Ljava/lang/String;

    .line 89
    .line 90
    :cond_1
    const-string v1, "album_title"

    .line 91
    .line 92
    invoke-interface {p0, v1}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 93
    .line 94
    .line 95
    move-result v1

    .line 96
    invoke-interface {p0, v1}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 97
    .line 98
    .line 99
    move-result-object v1

    .line 100
    iput-object v1, v0, Lcom/apple/android/music/playback/model/StoreMediaItem;->albumTitle:Ljava/lang/String;

    .line 101
    .line 102
    const-string v1, "artist_id"

    .line 103
    .line 104
    invoke-interface {p0, v1}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 105
    .line 106
    .line 107
    move-result v2

    .line 108
    invoke-interface {p0, v2}, Landroid/database/Cursor;->isNull(I)Z

    .line 109
    .line 110
    .line 111
    move-result v2

    .line 112
    if-nez v2, :cond_2

    .line 113
    .line 114
    invoke-interface {p0, v1}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 115
    .line 116
    .line 117
    move-result v1

    .line 118
    invoke-interface {p0, v1}, Landroid/database/Cursor;->getLong(I)J

    .line 119
    .line 120
    .line 121
    move-result-wide v1

    .line 122
    invoke-static {v1, v2}, Ljava/lang/Long;->toString(J)Ljava/lang/String;

    .line 123
    .line 124
    .line 125
    move-result-object v1

    .line 126
    iput-object v1, v0, Lcom/apple/android/music/playback/model/StoreMediaItem;->artistId:Ljava/lang/String;

    .line 127
    .line 128
    :cond_2
    const-string v1, "artist_name"

    .line 129
    .line 130
    invoke-interface {p0, v1}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 131
    .line 132
    .line 133
    move-result v1

    .line 134
    invoke-interface {p0, v1}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 135
    .line 136
    .line 137
    move-result-object v1

    .line 138
    iput-object v1, v0, Lcom/apple/android/music/playback/model/StoreMediaItem;->artistName:Ljava/lang/String;

    .line 139
    .line 140
    const-string v1, "album_artist_name"

    .line 141
    .line 142
    invoke-interface {p0, v1}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 143
    .line 144
    .line 145
    move-result v1

    .line 146
    invoke-interface {p0, v1}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 147
    .line 148
    .line 149
    move-result-object v1

    .line 150
    iput-object v1, v0, Lcom/apple/android/music/playback/model/StoreMediaItem;->albumArtistName:Ljava/lang/String;

    .line 151
    .line 152
    const-string v1, "url"

    .line 153
    .line 154
    invoke-interface {p0, v1}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 155
    .line 156
    .line 157
    move-result v1

    .line 158
    invoke-interface {p0, v1}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 159
    .line 160
    .line 161
    move-result-object v1

    .line 162
    iput-object v1, v0, Lcom/apple/android/music/playback/model/StoreMediaItem;->url:Ljava/lang/String;

    .line 163
    .line 164
    const-string v1, "artwork_url"

    .line 165
    .line 166
    invoke-interface {p0, v1}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 167
    .line 168
    .line 169
    move-result v1

    .line 170
    invoke-interface {p0, v1}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 171
    .line 172
    .line 173
    move-result-object v1

    .line 174
    iput-object v1, v0, Lcom/apple/android/music/playback/model/StoreMediaItem;->artworkUrl:Ljava/lang/String;

    .line 175
    .line 176
    const-string v1, "asset_url"

    .line 177
    .line 178
    invoke-interface {p0, v1}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 179
    .line 180
    .line 181
    move-result v1

    .line 182
    invoke-interface {p0, v1}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 183
    .line 184
    .line 185
    move-result-object v1

    .line 186
    iput-object v1, v0, Lcom/apple/android/music/playback/model/StoreMediaItem;->assetUrl:Ljava/lang/String;

    .line 187
    .line 188
    const-string v1, "genre_name"

    .line 189
    .line 190
    invoke-interface {p0, v1}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 191
    .line 192
    .line 193
    move-result v1

    .line 194
    invoke-interface {p0, v1}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 195
    .line 196
    .line 197
    move-result-object v1

    .line 198
    iput-object v1, v0, Lcom/apple/android/music/playback/model/StoreMediaItem;->genreName:Ljava/lang/String;

    .line 199
    .line 200
    const-string v1, "composer_name"

    .line 201
    .line 202
    invoke-interface {p0, v1}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 203
    .line 204
    .line 205
    move-result v1

    .line 206
    invoke-interface {p0, v1}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 207
    .line 208
    .line 209
    move-result-object v1

    .line 210
    iput-object v1, v0, Lcom/apple/android/music/playback/model/StoreMediaItem;->composerName:Ljava/lang/String;

    .line 211
    .line 212
    const-string v1, "duration"

    .line 213
    .line 214
    invoke-interface {p0, v1}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 215
    .line 216
    .line 217
    move-result v1

    .line 218
    invoke-interface {p0, v1}, Landroid/database/Cursor;->getLong(I)J

    .line 219
    .line 220
    .line 221
    move-result-wide v1

    .line 222
    iput-wide v1, v0, Lcom/apple/android/music/playback/model/StoreMediaItem;->duration:J

    .line 223
    .line 224
    const-string v1, "available"

    .line 225
    .line 226
    invoke-interface {p0, v1}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 227
    .line 228
    .line 229
    move-result v1

    .line 230
    invoke-interface {p0, v1}, Landroid/database/Cursor;->getInt(I)I

    .line 231
    .line 232
    .line 233
    move-result v1

    .line 234
    const/4 v2, 0x0

    .line 235
    const/4 v3, 0x1

    .line 236
    if-ne v1, v3, :cond_3

    .line 237
    .line 238
    move v1, v3

    .line 239
    goto :goto_0

    .line 240
    :cond_3
    move v1, v2

    .line 241
    :goto_0
    iput-boolean v1, v0, Lcom/apple/android/music/playback/model/StoreMediaItem;->available:Z

    .line 242
    .line 243
    const-string v1, "release_date"

    .line 244
    .line 245
    invoke-interface {p0, v1}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 246
    .line 247
    .line 248
    move-result v4

    .line 249
    invoke-interface {p0, v4}, Landroid/database/Cursor;->isNull(I)Z

    .line 250
    .line 251
    .line 252
    move-result v4

    .line 253
    if-nez v4, :cond_4

    .line 254
    .line 255
    new-instance v4, Ljava/util/Date;

    .line 256
    .line 257
    invoke-interface {p0, v1}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 258
    .line 259
    .line 260
    move-result v1

    .line 261
    invoke-interface {p0, v1}, Landroid/database/Cursor;->getLong(I)J

    .line 262
    .line 263
    .line 264
    move-result-wide v5

    .line 265
    invoke-direct {v4, v5, v6}, Ljava/util/Date;-><init>(J)V

    .line 266
    .line 267
    .line 268
    iput-object v4, v0, Lcom/apple/android/music/playback/model/StoreMediaItem;->releaseDate:Ljava/util/Date;

    .line 269
    .line 270
    :cond_4
    const-string v1, "album_track_number"

    .line 271
    .line 272
    invoke-interface {p0, v1}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 273
    .line 274
    .line 275
    move-result v1

    .line 276
    invoke-interface {p0, v1}, Landroid/database/Cursor;->getInt(I)I

    .line 277
    .line 278
    .line 279
    move-result v1

    .line 280
    iput v1, v0, Lcom/apple/android/music/playback/model/StoreMediaItem;->albumTrackNumber:I

    .line 281
    .line 282
    const-string v1, "album_track_count"

    .line 283
    .line 284
    invoke-interface {p0, v1}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 285
    .line 286
    .line 287
    move-result v1

    .line 288
    invoke-interface {p0, v1}, Landroid/database/Cursor;->getInt(I)I

    .line 289
    .line 290
    .line 291
    move-result v1

    .line 292
    iput v1, v0, Lcom/apple/android/music/playback/model/StoreMediaItem;->albumTrackCount:I

    .line 293
    .line 294
    const-string v1, "album_disc_number"

    .line 295
    .line 296
    invoke-interface {p0, v1}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 297
    .line 298
    .line 299
    move-result v1

    .line 300
    invoke-interface {p0, v1}, Landroid/database/Cursor;->getInt(I)I

    .line 301
    .line 302
    .line 303
    move-result v1

    .line 304
    iput v1, v0, Lcom/apple/android/music/playback/model/StoreMediaItem;->albumDiscNumber:I

    .line 305
    .line 306
    const-string v1, "album_disc_count"

    .line 307
    .line 308
    invoke-interface {p0, v1}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 309
    .line 310
    .line 311
    move-result v1

    .line 312
    invoke-interface {p0, v1}, Landroid/database/Cursor;->getInt(I)I

    .line 313
    .line 314
    .line 315
    move-result v1

    .line 316
    iput v1, v0, Lcom/apple/android/music/playback/model/StoreMediaItem;->albumDiscCount:I

    .line 317
    .line 318
    const-string v1, "explicit_content_rating"

    .line 319
    .line 320
    invoke-interface {p0, v1}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 321
    .line 322
    .line 323
    move-result v1

    .line 324
    invoke-interface {p0, v1}, Landroid/database/Cursor;->getInt(I)I

    .line 325
    .line 326
    .line 327
    move-result v1

    .line 328
    iput v1, v0, Lcom/apple/android/music/playback/model/StoreMediaItem;->explicitContentRating:I

    .line 329
    .line 330
    const-string v1, "lyrics_available"

    .line 331
    .line 332
    invoke-interface {p0, v1}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 333
    .line 334
    .line 335
    move-result v1

    .line 336
    invoke-interface {p0, v1}, Landroid/database/Cursor;->getInt(I)I

    .line 337
    .line 338
    .line 339
    move-result v1

    .line 340
    if-ne v1, v3, :cond_5

    .line 341
    .line 342
    move v1, v3

    .line 343
    goto :goto_1

    .line 344
    :cond_5
    move v1, v2

    .line 345
    :goto_1
    iput-boolean v1, v0, Lcom/apple/android/music/playback/model/StoreMediaItem;->lyricsAvailable:Z

    .line 346
    .line 347
    const-string v1, "is_vocal_attenuation_allowed"

    .line 348
    .line 349
    invoke-interface {p0, v1}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 350
    .line 351
    .line 352
    move-result v1

    .line 353
    invoke-interface {p0, v1}, Landroid/database/Cursor;->getInt(I)I

    .line 354
    .line 355
    .line 356
    move-result v1

    .line 357
    if-ne v1, v3, :cond_6

    .line 358
    .line 359
    move v1, v3

    .line 360
    goto :goto_2

    .line 361
    :cond_6
    move v1, v2

    .line 362
    :goto_2
    iput-boolean v1, v0, Lcom/apple/android/music/playback/model/StoreMediaItem;->isVocalAttenuationAllowed:Z

    .line 363
    .line 364
    const-string v1, "media_should_bookmark_play_position"

    .line 365
    .line 366
    invoke-interface {p0, v1}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 367
    .line 368
    .line 369
    move-result v1

    .line 370
    invoke-interface {p0, v1}, Landroid/database/Cursor;->getInt(I)I

    .line 371
    .line 372
    .line 373
    move-result v1

    .line 374
    if-ne v1, v3, :cond_7

    .line 375
    .line 376
    move v2, v3

    .line 377
    :cond_7
    iput-boolean v2, v0, Lcom/apple/android/music/playback/model/StoreMediaItem;->shouldBookmarkPlayPosition:Z

    .line 378
    .line 379
    const-string v1, "audio_traits"

    .line 380
    .line 381
    invoke-interface {p0, v1}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 382
    .line 383
    .line 384
    move-result v1

    .line 385
    invoke-interface {p0, v1}, Landroid/database/Cursor;->getInt(I)I

    .line 386
    .line 387
    .line 388
    move-result v1

    .line 389
    iput v1, v0, Lcom/apple/android/music/playback/model/StoreMediaItem;->audioTraits:I

    .line 390
    .line 391
    const-string v1, "assetRootDir"

    .line 392
    .line 393
    invoke-interface {p0, v1}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 394
    .line 395
    .line 396
    move-result v1

    .line 397
    invoke-interface {p0, v1}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 398
    .line 399
    .line 400
    move-result-object v1

    .line 401
    iput-object v1, v0, Lcom/apple/android/music/playback/model/StoreMediaItem;->assetsRootDir:Ljava/lang/String;

    .line 402
    .line 403
    const-string v1, "playback_query_params"

    .line 404
    .line 405
    invoke-interface {p0, v1}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 406
    .line 407
    .line 408
    move-result v2

    .line 409
    invoke-interface {p0, v2}, Landroid/database/Cursor;->isNull(I)Z

    .line 410
    .line 411
    .line 412
    move-result v2

    .line 413
    if-nez v2, :cond_8

    .line 414
    .line 415
    invoke-interface {p0, v1}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 416
    .line 417
    .line 418
    move-result v1

    .line 419
    invoke-interface {p0, v1}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 420
    .line 421
    .line 422
    move-result-object v1

    .line 423
    iput-object v1, v0, Lcom/apple/android/music/playback/model/StoreMediaItem;->playbackQueryParams:Ljava/lang/String;

    .line 424
    .line 425
    :cond_8
    const-string v1, "cloud_library_universal_id"

    .line 426
    .line 427
    invoke-interface {p0, v1}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 428
    .line 429
    .line 430
    move-result v2

    .line 431
    invoke-interface {p0, v2}, Landroid/database/Cursor;->isNull(I)Z

    .line 432
    .line 433
    .line 434
    move-result v2

    .line 435
    if-nez v2, :cond_9

    .line 436
    .line 437
    invoke-interface {p0, v1}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 438
    .line 439
    .line 440
    move-result v1

    .line 441
    invoke-interface {p0, v1}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 442
    .line 443
    .line 444
    move-result-object v1

    .line 445
    iput-object v1, v0, Lcom/apple/android/music/playback/model/StoreMediaItem;->cloudLibraryUniversalId:Ljava/lang/String;

    .line 446
    .line 447
    :cond_9
    const-string v1, "subscription_store_id"

    .line 448
    .line 449
    invoke-interface {p0, v1}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 450
    .line 451
    .line 452
    move-result v2

    .line 453
    invoke-interface {p0, v2}, Landroid/database/Cursor;->isNull(I)Z

    .line 454
    .line 455
    .line 456
    move-result v2

    .line 457
    if-nez v2, :cond_a

    .line 458
    .line 459
    invoke-interface {p0, v1}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 460
    .line 461
    .line 462
    move-result v1

    .line 463
    invoke-interface {p0, v1}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 464
    .line 465
    .line 466
    move-result-object v1

    .line 467
    iput-object v1, v0, Lcom/apple/android/music/playback/model/StoreMediaItem;->subscriptionStoreId:Ljava/lang/String;

    .line 468
    .line 469
    :cond_a
    const-string v1, "reporting_adam_id"

    .line 470
    .line 471
    invoke-interface {p0, v1}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 472
    .line 473
    .line 474
    move-result v2

    .line 475
    invoke-interface {p0, v2}, Landroid/database/Cursor;->isNull(I)Z

    .line 476
    .line 477
    .line 478
    move-result v2

    .line 479
    if-nez v2, :cond_b

    .line 480
    .line 481
    invoke-interface {p0, v1}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 482
    .line 483
    .line 484
    move-result v1

    .line 485
    invoke-interface {p0, v1}, Landroid/database/Cursor;->getLong(I)J

    .line 486
    .line 487
    .line 488
    move-result-wide v1

    .line 489
    iput-wide v1, v0, Lcom/apple/android/music/playback/model/StoreMediaItem;->reportingAdamId:J

    .line 490
    .line 491
    :cond_b
    const-string v1, "editorial_videos"

    .line 492
    .line 493
    invoke-interface {p0, v1}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 494
    .line 495
    .line 496
    move-result v2

    .line 497
    invoke-interface {p0, v2}, Landroid/database/Cursor;->isNull(I)Z

    .line 498
    .line 499
    .line 500
    move-result v2

    .line 501
    if-nez v2, :cond_c

    .line 502
    .line 503
    invoke-interface {p0, v1}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 504
    .line 505
    .line 506
    move-result v1

    .line 507
    invoke-interface {p0, v1}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 508
    .line 509
    .line 510
    move-result-object v1

    .line 511
    invoke-static {v1}, Lcom/apple/android/music/playback/util/SerializationUtils;->deserializeStringObjectMap(Ljava/lang/String;)Ljava/util/Map;

    .line 512
    .line 513
    .line 514
    move-result-object v1

    .line 515
    iput-object v1, v0, Lcom/apple/android/music/playback/model/StoreMediaItem;->editorialVideos:Ljava/util/Map;

    .line 516
    .line 517
    :cond_c
    const-string v1, "playlist_id"

    .line 518
    .line 519
    invoke-interface {p0, v1}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 520
    .line 521
    .line 522
    move-result v1

    .line 523
    invoke-interface {p0, v1}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 524
    .line 525
    .line 526
    move-result-object v1

    .line 527
    iput-object v1, v0, Lcom/apple/android/music/playback/model/StoreMediaItem;->playlistId:Ljava/lang/String;

    .line 528
    .line 529
    const-string v1, "artwork_joe_colors"

    .line 530
    .line 531
    invoke-interface {p0, v1}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 532
    .line 533
    .line 534
    move-result v2

    .line 535
    invoke-interface {p0, v2}, Landroid/database/Cursor;->isNull(I)Z

    .line 536
    .line 537
    .line 538
    move-result v2

    .line 539
    if-nez v2, :cond_d

    .line 540
    .line 541
    invoke-interface {p0, v1}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 542
    .line 543
    .line 544
    move-result v1

    .line 545
    invoke-interface {p0, v1}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 546
    .line 547
    .line 548
    move-result-object v1

    .line 549
    invoke-static {v1}, Lcom/apple/android/music/playback/util/SerializationUtils;->deserializeArtworkJoeColors(Ljava/lang/String;)[Ljava/lang/String;

    .line 550
    .line 551
    .line 552
    move-result-object v1

    .line 553
    iput-object v1, v0, Lcom/apple/android/music/playback/model/StoreMediaItem;->artworkJoeColors:[Ljava/lang/String;

    .line 554
    .line 555
    :cond_d
    const-string v1, "radio_station_id"

    .line 556
    .line 557
    invoke-interface {p0, v1}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 558
    .line 559
    .line 560
    move-result v1

    .line 561
    invoke-interface {p0, v1}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 562
    .line 563
    .line 564
    move-result-object p0

    .line 565
    iput-object p0, v0, Lcom/apple/android/music/playback/model/StoreMediaItem;->radioStationId:Ljava/lang/String;

    .line 566
    .line 567
    return-object v0
.end method

.method private static putValueAsLong(Landroid/content/ContentValues;Ljava/lang/String;Ljava/lang/String;)V
    .locals 2

    .line 1
    :try_start_0
    invoke-static {p2}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 6
    .line 7
    .line 8
    move-result-object p2

    .line 9
    invoke-virtual {p0, p1, p2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Long;)V
    :try_end_0
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_0

    .line 10
    .line 11
    .line 12
    return-void

    .line 13
    :catch_0
    invoke-virtual {p0, p1}, Landroid/content/ContentValues;->putNull(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public static toContentValues(Lcom/apple/android/music/playback/model/StoreMediaItem;)Landroid/content/ContentValues;
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->id:Ljava/lang/String;

    .line 2
    .line 3
    if-eqz v0, :cond_3

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/lang/String;->isEmpty()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    goto/16 :goto_2

    .line 12
    .line 13
    :cond_0
    new-instance v0, Landroid/content/ContentValues;

    .line 14
    .line 15
    const/16 v1, 0x19

    .line 16
    .line 17
    invoke-direct {v0, v1}, Landroid/content/ContentValues;-><init>(I)V

    .line 18
    .line 19
    .line 20
    const-string v1, "store_id"

    .line 21
    .line 22
    iget-object v2, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->id:Ljava/lang/String;

    .line 23
    .line 24
    invoke-virtual {v0, v1, v2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    iget-wide v1, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->persistentId:J

    .line 28
    .line 29
    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    const-string v2, "persistent_id"

    .line 34
    .line 35
    invoke-virtual {v0, v2, v1}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Long;)V

    .line 36
    .line 37
    .line 38
    iget v1, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->type:I

    .line 39
    .line 40
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 41
    .line 42
    .line 43
    move-result-object v1

    .line 44
    const-string v2, "type"

    .line 45
    .line 46
    invoke-virtual {v0, v2, v1}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 47
    .line 48
    .line 49
    const-string v1, "title"

    .line 50
    .line 51
    iget-object v2, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->title:Ljava/lang/String;

    .line 52
    .line 53
    invoke-virtual {v0, v1, v2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    const-string v1, "album_id"

    .line 57
    .line 58
    iget-object v2, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->albumId:Ljava/lang/String;

    .line 59
    .line 60
    invoke-static {v0, v1, v2}, Lcom/apple/android/music/playback/model/StoreMediaItemMapper;->putValueAsLong(Landroid/content/ContentValues;Ljava/lang/String;Ljava/lang/String;)V

    .line 61
    .line 62
    .line 63
    const-string v1, "album_title"

    .line 64
    .line 65
    iget-object v2, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->albumTitle:Ljava/lang/String;

    .line 66
    .line 67
    invoke-virtual {v0, v1, v2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 68
    .line 69
    .line 70
    const-string v1, "artist_id"

    .line 71
    .line 72
    iget-object v2, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->artistId:Ljava/lang/String;

    .line 73
    .line 74
    invoke-static {v0, v1, v2}, Lcom/apple/android/music/playback/model/StoreMediaItemMapper;->putValueAsLong(Landroid/content/ContentValues;Ljava/lang/String;Ljava/lang/String;)V

    .line 75
    .line 76
    .line 77
    const-string v1, "artist_name"

    .line 78
    .line 79
    iget-object v2, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->artistName:Ljava/lang/String;

    .line 80
    .line 81
    invoke-virtual {v0, v1, v2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 82
    .line 83
    .line 84
    const-string v1, "album_artist_name"

    .line 85
    .line 86
    iget-object v2, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->albumArtistName:Ljava/lang/String;

    .line 87
    .line 88
    invoke-virtual {v0, v1, v2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 89
    .line 90
    .line 91
    const-string v1, "url"

    .line 92
    .line 93
    iget-object v2, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->url:Ljava/lang/String;

    .line 94
    .line 95
    invoke-virtual {v0, v1, v2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 96
    .line 97
    .line 98
    const-string v1, "artwork_url"

    .line 99
    .line 100
    iget-object v2, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->artworkUrl:Ljava/lang/String;

    .line 101
    .line 102
    invoke-virtual {v0, v1, v2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 103
    .line 104
    .line 105
    const-string v1, "asset_url"

    .line 106
    .line 107
    iget-object v2, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->assetUrl:Ljava/lang/String;

    .line 108
    .line 109
    invoke-virtual {v0, v1, v2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 110
    .line 111
    .line 112
    const-string v1, "genre_name"

    .line 113
    .line 114
    iget-object v2, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->genreName:Ljava/lang/String;

    .line 115
    .line 116
    invoke-virtual {v0, v1, v2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 117
    .line 118
    .line 119
    const-string v1, "composer_name"

    .line 120
    .line 121
    iget-object v2, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->composerName:Ljava/lang/String;

    .line 122
    .line 123
    invoke-virtual {v0, v1, v2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 124
    .line 125
    .line 126
    iget-wide v1, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->duration:J

    .line 127
    .line 128
    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 129
    .line 130
    .line 131
    move-result-object v1

    .line 132
    const-string v2, "duration"

    .line 133
    .line 134
    invoke-virtual {v0, v2, v1}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Long;)V

    .line 135
    .line 136
    .line 137
    iget-boolean v1, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->available:Z

    .line 138
    .line 139
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 140
    .line 141
    .line 142
    move-result-object v1

    .line 143
    const-string v2, "available"

    .line 144
    .line 145
    invoke-virtual {v0, v2, v1}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Boolean;)V

    .line 146
    .line 147
    .line 148
    invoke-virtual {p0}, Lcom/apple/android/music/playback/model/StoreMediaItem;->getReleaseDate()Ljava/util/Date;

    .line 149
    .line 150
    .line 151
    move-result-object v1

    .line 152
    const-string v2, "release_date"

    .line 153
    .line 154
    if-eqz v1, :cond_1

    .line 155
    .line 156
    iget-object v1, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->releaseDate:Ljava/util/Date;

    .line 157
    .line 158
    invoke-virtual {v1}, Ljava/util/Date;->getTime()J

    .line 159
    .line 160
    .line 161
    move-result-wide v3

    .line 162
    invoke-static {v3, v4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 163
    .line 164
    .line 165
    move-result-object v1

    .line 166
    invoke-virtual {v0, v2, v1}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Long;)V

    .line 167
    .line 168
    .line 169
    goto :goto_0

    .line 170
    :cond_1
    invoke-virtual {v0, v2}, Landroid/content/ContentValues;->putNull(Ljava/lang/String;)V

    .line 171
    .line 172
    .line 173
    :goto_0
    iget v1, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->albumTrackNumber:I

    .line 174
    .line 175
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 176
    .line 177
    .line 178
    move-result-object v1

    .line 179
    const-string v2, "album_track_number"

    .line 180
    .line 181
    invoke-virtual {v0, v2, v1}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 182
    .line 183
    .line 184
    iget v1, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->albumTrackCount:I

    .line 185
    .line 186
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 187
    .line 188
    .line 189
    move-result-object v1

    .line 190
    const-string v2, "album_track_count"

    .line 191
    .line 192
    invoke-virtual {v0, v2, v1}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 193
    .line 194
    .line 195
    iget v1, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->albumDiscNumber:I

    .line 196
    .line 197
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 198
    .line 199
    .line 200
    move-result-object v1

    .line 201
    const-string v2, "album_disc_number"

    .line 202
    .line 203
    invoke-virtual {v0, v2, v1}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 204
    .line 205
    .line 206
    iget v1, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->albumDiscCount:I

    .line 207
    .line 208
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 209
    .line 210
    .line 211
    move-result-object v1

    .line 212
    const-string v2, "album_disc_count"

    .line 213
    .line 214
    invoke-virtual {v0, v2, v1}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 215
    .line 216
    .line 217
    iget v1, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->explicitContentRating:I

    .line 218
    .line 219
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 220
    .line 221
    .line 222
    move-result-object v1

    .line 223
    const-string v2, "explicit_content_rating"

    .line 224
    .line 225
    invoke-virtual {v0, v2, v1}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 226
    .line 227
    .line 228
    iget-boolean v1, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->lyricsAvailable:Z

    .line 229
    .line 230
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 231
    .line 232
    .line 233
    move-result-object v1

    .line 234
    const-string v2, "lyrics_available"

    .line 235
    .line 236
    invoke-virtual {v0, v2, v1}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Boolean;)V

    .line 237
    .line 238
    .line 239
    iget-boolean v1, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->isVocalAttenuationAllowed:Z

    .line 240
    .line 241
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 242
    .line 243
    .line 244
    move-result-object v1

    .line 245
    const-string v2, "is_vocal_attenuation_allowed"

    .line 246
    .line 247
    invoke-virtual {v0, v2, v1}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Boolean;)V

    .line 248
    .line 249
    .line 250
    iget-boolean v1, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->shouldBookmarkPlayPosition:Z

    .line 251
    .line 252
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 253
    .line 254
    .line 255
    move-result-object v1

    .line 256
    const-string v2, "media_should_bookmark_play_position"

    .line 257
    .line 258
    invoke-virtual {v0, v2, v1}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Boolean;)V

    .line 259
    .line 260
    .line 261
    invoke-virtual {p0}, Lcom/apple/android/music/playback/model/StoreMediaItem;->getAudioTraits()I

    .line 262
    .line 263
    .line 264
    move-result v1

    .line 265
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 266
    .line 267
    .line 268
    move-result-object v1

    .line 269
    const-string v2, "audio_traits"

    .line 270
    .line 271
    invoke-virtual {v0, v2, v1}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 272
    .line 273
    .line 274
    const-string v1, "assetRootDir"

    .line 275
    .line 276
    iget-object v2, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->assetsRootDir:Ljava/lang/String;

    .line 277
    .line 278
    invoke-virtual {v0, v1, v2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 279
    .line 280
    .line 281
    iget-object v1, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->playbackQueryParams:Ljava/lang/String;

    .line 282
    .line 283
    const-string v2, "playback_query_params"

    .line 284
    .line 285
    if-eqz v1, :cond_2

    .line 286
    .line 287
    invoke-virtual {v0, v2, v1}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 288
    .line 289
    .line 290
    goto :goto_1

    .line 291
    :cond_2
    invoke-virtual {v0, v2}, Landroid/content/ContentValues;->putNull(Ljava/lang/String;)V

    .line 292
    .line 293
    .line 294
    :goto_1
    const-string v1, "cloud_library_universal_id"

    .line 295
    .line 296
    iget-object v2, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->cloudLibraryUniversalId:Ljava/lang/String;

    .line 297
    .line 298
    invoke-virtual {v0, v1, v2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 299
    .line 300
    .line 301
    const-string v1, "subscription_store_id"

    .line 302
    .line 303
    iget-object v2, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->subscriptionStoreId:Ljava/lang/String;

    .line 304
    .line 305
    invoke-virtual {v0, v1, v2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 306
    .line 307
    .line 308
    iget-wide v1, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->reportingAdamId:J

    .line 309
    .line 310
    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 311
    .line 312
    .line 313
    move-result-object v1

    .line 314
    const-string v2, "reporting_adam_id"

    .line 315
    .line 316
    invoke-virtual {v0, v2, v1}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Long;)V

    .line 317
    .line 318
    .line 319
    const-string v1, "playlist_id"

    .line 320
    .line 321
    iget-object v2, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->playlistId:Ljava/lang/String;

    .line 322
    .line 323
    invoke-virtual {v0, v1, v2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 324
    .line 325
    .line 326
    iget-object v1, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->editorialVideos:Ljava/util/Map;

    .line 327
    .line 328
    invoke-static {v1}, Lcom/apple/android/music/playback/util/SerializationUtils;->serializeStringObjectMap(Ljava/util/Map;)Ljava/lang/String;

    .line 329
    .line 330
    .line 331
    move-result-object v1

    .line 332
    const-string v2, "editorial_videos"

    .line 333
    .line 334
    invoke-virtual {v0, v2, v1}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 335
    .line 336
    .line 337
    iget-object v1, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->artworkJoeColors:[Ljava/lang/String;

    .line 338
    .line 339
    invoke-static {v1}, Lcom/apple/android/music/playback/util/SerializationUtils;->serializeArtworkJoeColors([Ljava/lang/String;)Ljava/lang/String;

    .line 340
    .line 341
    .line 342
    move-result-object v1

    .line 343
    const-string v2, "artwork_joe_colors"

    .line 344
    .line 345
    invoke-virtual {v0, v2, v1}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 346
    .line 347
    .line 348
    const-string v1, "radio_station_id"

    .line 349
    .line 350
    iget-object p0, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->radioStationId:Ljava/lang/String;

    .line 351
    .line 352
    invoke-virtual {v0, v1, p0}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 353
    .line 354
    .line 355
    return-object v0

    .line 356
    :cond_3
    :goto_2
    const/4 p0, 0x0

    .line 357
    return-object p0
.end method
