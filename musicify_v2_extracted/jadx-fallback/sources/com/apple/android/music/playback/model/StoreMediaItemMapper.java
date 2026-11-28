package com.apple.android.music.playback.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class StoreMediaItemMapper {
    private static final java.lang.String COLUMN_ALBUM_ARTIST_NAME = "album_artist_name";
    private static final java.lang.String COLUMN_ALBUM_DISC_COUNT = "album_disc_count";
    private static final java.lang.String COLUMN_ALBUM_DISC_NUMBER = "album_disc_number";
    private static final java.lang.String COLUMN_ALBUM_ID = "album_id";
    private static final java.lang.String COLUMN_ALBUM_TITLE = "album_title";
    private static final java.lang.String COLUMN_ALBUM_TRACK_COUNT = "album_track_count";
    private static final java.lang.String COLUMN_ALBUM_TRACK_NUMBER = "album_track_number";
    private static final java.lang.String COLUMN_ARTIST_ID = "artist_id";
    private static final java.lang.String COLUMN_ARTIST_NAME = "artist_name";
    private static final java.lang.String COLUMN_ARTWORK_JOE_COLORS = "artwork_joe_colors";
    private static final java.lang.String COLUMN_ARTWORK_URL = "artwork_url";
    private static final java.lang.String COLUMN_ASSET_ROOT_DIR = "assetRootDir";
    private static final java.lang.String COLUMN_ASSET_URL = "asset_url";
    private static final java.lang.String COLUMN_AUDIO_TRAITS = "audio_traits";
    private static final java.lang.String COLUMN_AVAILABLE = "available";
    private static final java.lang.String COLUMN_CLOUD_LIBRARY_UNIVERSAL_ID = "cloud_library_universal_id";
    private static final java.lang.String COLUMN_COMPOSER_NAME = "composer_name";
    private static final java.lang.String COLUMN_DURATION = "duration";
    private static final java.lang.String COLUMN_EDITORIAL_VIDEOS = "editorial_videos";
    private static final java.lang.String COLUMN_EXPLICIT_CONTENT_RATING = "explicit_content_rating";
    private static final java.lang.String COLUMN_GENRE_NAME = "genre_name";
    private static final java.lang.String COLUMN_IS_VOCAL_ATTENUATION_ALLOWED = "is_vocal_attenuation_allowed";
    private static final java.lang.String COLUMN_LYRICS_AVAILABLE = "lyrics_available";
    public static final java.lang.String COLUMN_PERSISTENT_ID = "persistent_id";
    private static final java.lang.String COLUMN_PLAYBACK_QUERY_PARAMS = "playback_query_params";
    private static final java.lang.String COLUMN_PLAYLIST_ID = "playlist_id";
    private static final java.lang.String COLUMN_RADIO_STATION_ID = "radio_station_id";
    private static final java.lang.String COLUMN_RELEASE_DATE = "release_date";
    private static final java.lang.String COLUMN_REPORTING_ADAM_ID = "reporting_adam_id";
    private static final java.lang.String COLUMN_SHOULD_BOOKMARK_PLAY_POSITION = "media_should_bookmark_play_position";
    public static final java.lang.String COLUMN_STORE_ID = "store_id";
    private static final java.lang.String COLUMN_SUBSCRIPTION_STORE_ID = "subscription_store_id";
    private static final java.lang.String COLUMN_TITLE = "title";
    private static final java.lang.String COLUMN_TYPE = "type";
    private static final java.lang.String COLUMN_URL = "url";
    private static final java.lang.String INDEX_AVAILABLE = "media_item_available";
    private static final java.lang.String INDEX_EXPLICIT_RATING = "media_item_explicit_rating";
    public static final java.lang.String TABLE_NAME = "media_item";

    public StoreMediaItemMapper() {
            r0 = this;
            r0.<init>()
            return
    }

    public static void createTables(android.database.sqlite.SQLiteDatabase r1) {
            java.lang.String r0 = "CREATE TABLE media_item (store_id TEXT PRIMARY KEY, persistent_id INTEGER, type INTEGER, title TEXT, album_id INTEGER, album_title TEXT, artist_id INTEGER, artist_name TEXT, album_artist_name TEXT, url TEXT, artwork_url TEXT, asset_url TEXT, genre_name TEXT, composer_name TEXT, duration INTEGER, available INTEGER, release_date INTEGER, album_track_number INTEGER, album_track_count INTEGER, album_disc_number INTEGER, album_disc_count INTEGER, explicit_content_rating INTEGER, lyrics_available INTEGER, is_vocal_attenuation_allowed INTEGER, media_should_bookmark_play_position INTEGER, audio_traits TEXT, assetRootDir TEXT, playback_query_params TEXT, cloud_library_universal_id TEXT, subscription_store_id INTEGER, reporting_adam_id INTEGER, playlist_id TEXT, editorial_videos TEXT, artwork_joe_colors TEXT, radio_station_id TEXT);"
            r1.execSQL(r0)
            java.lang.String r0 = "CREATE INDEX media_item_available ON media_item (available);"
            r1.execSQL(r0)
            java.lang.String r0 = "CREATE INDEX media_item_explicit_rating ON media_item (explicit_content_rating);"
            r1.execSQL(r0)
            return
    }

    public static void deleteData(android.database.sqlite.SQLiteDatabase r2) {
            java.lang.String r0 = "media_item"
            r1 = 0
            r2.delete(r0, r1, r1)
            return
    }

    public static void deleteTables(android.database.sqlite.SQLiteDatabase r1) {
            java.lang.String r0 = "DROP INDEX IF EXISTS media_item_available"
            r1.execSQL(r0)
            java.lang.String r0 = "DROP INDEX IF EXISTS media_item_explicit_rating"
            r1.execSQL(r0)
            java.lang.String r0 = "DROP TABLE IF EXISTS media_item;"
            r1.execSQL(r0)
            return
    }

    public static com.apple.android.music.playback.model.StoreMediaItem fromCursor(android.database.Cursor r7) {
            com.apple.android.music.playback.model.StoreMediaItem r0 = new com.apple.android.music.playback.model.StoreMediaItem
            r0.<init>()
            java.lang.String r1 = "store_id"
            int r2 = r7.getColumnIndex(r1)
            boolean r2 = r7.isNull(r2)
            if (r2 != 0) goto L1b
            int r1 = r7.getColumnIndex(r1)
            java.lang.String r1 = r7.getString(r1)
            r0.f45707id = r1
        L1b:
            java.lang.String r1 = "persistent_id"
            int r1 = r7.getColumnIndex(r1)
            long r1 = r7.getLong(r1)
            r0.persistentId = r1
            java.lang.String r1 = "type"
            int r1 = r7.getColumnIndex(r1)
            int r1 = r7.getInt(r1)
            r0.type = r1
            java.lang.String r1 = "title"
            int r1 = r7.getColumnIndex(r1)
            java.lang.String r1 = r7.getString(r1)
            r0.title = r1
            java.lang.String r1 = "album_id"
            int r2 = r7.getColumnIndex(r1)
            boolean r2 = r7.isNull(r2)
            if (r2 != 0) goto L59
            int r1 = r7.getColumnIndex(r1)
            long r1 = r7.getLong(r1)
            java.lang.String r1 = java.lang.Long.toString(r1)
            r0.albumId = r1
        L59:
            java.lang.String r1 = "album_title"
            int r1 = r7.getColumnIndex(r1)
            java.lang.String r1 = r7.getString(r1)
            r0.albumTitle = r1
            java.lang.String r1 = "artist_id"
            int r2 = r7.getColumnIndex(r1)
            boolean r2 = r7.isNull(r2)
            if (r2 != 0) goto L7f
            int r1 = r7.getColumnIndex(r1)
            long r1 = r7.getLong(r1)
            java.lang.String r1 = java.lang.Long.toString(r1)
            r0.artistId = r1
        L7f:
            java.lang.String r1 = "artist_name"
            int r1 = r7.getColumnIndex(r1)
            java.lang.String r1 = r7.getString(r1)
            r0.artistName = r1
            java.lang.String r1 = "album_artist_name"
            int r1 = r7.getColumnIndex(r1)
            java.lang.String r1 = r7.getString(r1)
            r0.albumArtistName = r1
            java.lang.String r1 = "url"
            int r1 = r7.getColumnIndex(r1)
            java.lang.String r1 = r7.getString(r1)
            r0.url = r1
            java.lang.String r1 = "artwork_url"
            int r1 = r7.getColumnIndex(r1)
            java.lang.String r1 = r7.getString(r1)
            r0.artworkUrl = r1
            java.lang.String r1 = "asset_url"
            int r1 = r7.getColumnIndex(r1)
            java.lang.String r1 = r7.getString(r1)
            r0.assetUrl = r1
            java.lang.String r1 = "genre_name"
            int r1 = r7.getColumnIndex(r1)
            java.lang.String r1 = r7.getString(r1)
            r0.genreName = r1
            java.lang.String r1 = "composer_name"
            int r1 = r7.getColumnIndex(r1)
            java.lang.String r1 = r7.getString(r1)
            r0.composerName = r1
            java.lang.String r1 = "duration"
            int r1 = r7.getColumnIndex(r1)
            long r1 = r7.getLong(r1)
            r0.duration = r1
            java.lang.String r1 = "available"
            int r1 = r7.getColumnIndex(r1)
            int r1 = r7.getInt(r1)
            r2 = 0
            r3 = 1
            if (r1 != r3) goto Lef
            r1 = r3
            goto Lf0
        Lef:
            r1 = r2
        Lf0:
            r0.available = r1
            java.lang.String r1 = "release_date"
            int r4 = r7.getColumnIndex(r1)
            boolean r4 = r7.isNull(r4)
            if (r4 != 0) goto L10d
            java.util.Date r4 = new java.util.Date
            int r1 = r7.getColumnIndex(r1)
            long r5 = r7.getLong(r1)
            r4.<init>(r5)
            r0.releaseDate = r4
        L10d:
            java.lang.String r1 = "album_track_number"
            int r1 = r7.getColumnIndex(r1)
            int r1 = r7.getInt(r1)
            r0.albumTrackNumber = r1
            java.lang.String r1 = "album_track_count"
            int r1 = r7.getColumnIndex(r1)
            int r1 = r7.getInt(r1)
            r0.albumTrackCount = r1
            java.lang.String r1 = "album_disc_number"
            int r1 = r7.getColumnIndex(r1)
            int r1 = r7.getInt(r1)
            r0.albumDiscNumber = r1
            java.lang.String r1 = "album_disc_count"
            int r1 = r7.getColumnIndex(r1)
            int r1 = r7.getInt(r1)
            r0.albumDiscCount = r1
            java.lang.String r1 = "explicit_content_rating"
            int r1 = r7.getColumnIndex(r1)
            int r1 = r7.getInt(r1)
            r0.explicitContentRating = r1
            java.lang.String r1 = "lyrics_available"
            int r1 = r7.getColumnIndex(r1)
            int r1 = r7.getInt(r1)
            if (r1 != r3) goto L157
            r1 = r3
            goto L158
        L157:
            r1 = r2
        L158:
            r0.lyricsAvailable = r1
            java.lang.String r1 = "is_vocal_attenuation_allowed"
            int r1 = r7.getColumnIndex(r1)
            int r1 = r7.getInt(r1)
            if (r1 != r3) goto L168
            r1 = r3
            goto L169
        L168:
            r1 = r2
        L169:
            r0.isVocalAttenuationAllowed = r1
            java.lang.String r1 = "media_should_bookmark_play_position"
            int r1 = r7.getColumnIndex(r1)
            int r1 = r7.getInt(r1)
            if (r1 != r3) goto L178
            r2 = r3
        L178:
            r0.shouldBookmarkPlayPosition = r2
            java.lang.String r1 = "audio_traits"
            int r1 = r7.getColumnIndex(r1)
            int r1 = r7.getInt(r1)
            r0.audioTraits = r1
            java.lang.String r1 = "assetRootDir"
            int r1 = r7.getColumnIndex(r1)
            java.lang.String r1 = r7.getString(r1)
            r0.assetsRootDir = r1
            java.lang.String r1 = "playback_query_params"
            int r2 = r7.getColumnIndex(r1)
            boolean r2 = r7.isNull(r2)
            if (r2 != 0) goto L1a8
            int r1 = r7.getColumnIndex(r1)
            java.lang.String r1 = r7.getString(r1)
            r0.playbackQueryParams = r1
        L1a8:
            java.lang.String r1 = "cloud_library_universal_id"
            int r2 = r7.getColumnIndex(r1)
            boolean r2 = r7.isNull(r2)
            if (r2 != 0) goto L1be
            int r1 = r7.getColumnIndex(r1)
            java.lang.String r1 = r7.getString(r1)
            r0.cloudLibraryUniversalId = r1
        L1be:
            java.lang.String r1 = "subscription_store_id"
            int r2 = r7.getColumnIndex(r1)
            boolean r2 = r7.isNull(r2)
            if (r2 != 0) goto L1d4
            int r1 = r7.getColumnIndex(r1)
            java.lang.String r1 = r7.getString(r1)
            r0.subscriptionStoreId = r1
        L1d4:
            java.lang.String r1 = "reporting_adam_id"
            int r2 = r7.getColumnIndex(r1)
            boolean r2 = r7.isNull(r2)
            if (r2 != 0) goto L1ea
            int r1 = r7.getColumnIndex(r1)
            long r1 = r7.getLong(r1)
            r0.reportingAdamId = r1
        L1ea:
            java.lang.String r1 = "editorial_videos"
            int r2 = r7.getColumnIndex(r1)
            boolean r2 = r7.isNull(r2)
            if (r2 != 0) goto L204
            int r1 = r7.getColumnIndex(r1)
            java.lang.String r1 = r7.getString(r1)
            java.util.Map r1 = com.apple.android.music.playback.util.SerializationUtils.deserializeStringObjectMap(r1)
            r0.editorialVideos = r1
        L204:
            java.lang.String r1 = "playlist_id"
            int r1 = r7.getColumnIndex(r1)
            java.lang.String r1 = r7.getString(r1)
            r0.playlistId = r1
            java.lang.String r1 = "artwork_joe_colors"
            int r2 = r7.getColumnIndex(r1)
            boolean r2 = r7.isNull(r2)
            if (r2 != 0) goto L22a
            int r1 = r7.getColumnIndex(r1)
            java.lang.String r1 = r7.getString(r1)
            java.lang.String[] r1 = com.apple.android.music.playback.util.SerializationUtils.deserializeArtworkJoeColors(r1)
            r0.artworkJoeColors = r1
        L22a:
            java.lang.String r1 = "radio_station_id"
            int r1 = r7.getColumnIndex(r1)
            java.lang.String r7 = r7.getString(r1)
            r0.radioStationId = r7
            return r0
    }

    private static void putValueAsLong(android.content.ContentValues r2, java.lang.String r3, java.lang.String r4) {
            long r0 = java.lang.Long.parseLong(r4)     // Catch: java.lang.NumberFormatException -> Lc
            java.lang.Long r4 = java.lang.Long.valueOf(r0)     // Catch: java.lang.NumberFormatException -> Lc
            r2.put(r3, r4)     // Catch: java.lang.NumberFormatException -> Lc
            return
        Lc:
            r2.putNull(r3)
            return
    }

    public static android.content.ContentValues toContentValues(com.apple.android.music.playback.model.StoreMediaItem r5) {
            java.lang.String r0 = r5.f45707id
            if (r0 == 0) goto L163
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto Lc
            goto L163
        Lc:
            android.content.ContentValues r0 = new android.content.ContentValues
            r1 = 25
            r0.<init>(r1)
            java.lang.String r1 = "store_id"
            java.lang.String r2 = r5.f45707id
            r0.put(r1, r2)
            long r1 = r5.persistentId
            java.lang.Long r1 = java.lang.Long.valueOf(r1)
            java.lang.String r2 = "persistent_id"
            r0.put(r2, r1)
            int r1 = r5.type
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.lang.String r2 = "type"
            r0.put(r2, r1)
            java.lang.String r1 = "title"
            java.lang.String r2 = r5.title
            r0.put(r1, r2)
            java.lang.String r1 = "album_id"
            java.lang.String r2 = r5.albumId
            putValueAsLong(r0, r1, r2)
            java.lang.String r1 = "album_title"
            java.lang.String r2 = r5.albumTitle
            r0.put(r1, r2)
            java.lang.String r1 = "artist_id"
            java.lang.String r2 = r5.artistId
            putValueAsLong(r0, r1, r2)
            java.lang.String r1 = "artist_name"
            java.lang.String r2 = r5.artistName
            r0.put(r1, r2)
            java.lang.String r1 = "album_artist_name"
            java.lang.String r2 = r5.albumArtistName
            r0.put(r1, r2)
            java.lang.String r1 = "url"
            java.lang.String r2 = r5.url
            r0.put(r1, r2)
            java.lang.String r1 = "artwork_url"
            java.lang.String r2 = r5.artworkUrl
            r0.put(r1, r2)
            java.lang.String r1 = "asset_url"
            java.lang.String r2 = r5.assetUrl
            r0.put(r1, r2)
            java.lang.String r1 = "genre_name"
            java.lang.String r2 = r5.genreName
            r0.put(r1, r2)
            java.lang.String r1 = "composer_name"
            java.lang.String r2 = r5.composerName
            r0.put(r1, r2)
            long r1 = r5.duration
            java.lang.Long r1 = java.lang.Long.valueOf(r1)
            java.lang.String r2 = "duration"
            r0.put(r2, r1)
            boolean r1 = r5.available
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            java.lang.String r2 = "available"
            r0.put(r2, r1)
            java.util.Date r1 = r5.getReleaseDate()
            java.lang.String r2 = "release_date"
            if (r1 == 0) goto La9
            java.util.Date r1 = r5.releaseDate
            long r3 = r1.getTime()
            java.lang.Long r1 = java.lang.Long.valueOf(r3)
            r0.put(r2, r1)
            goto Lac
        La9:
            r0.putNull(r2)
        Lac:
            int r1 = r5.albumTrackNumber
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.lang.String r2 = "album_track_number"
            r0.put(r2, r1)
            int r1 = r5.albumTrackCount
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.lang.String r2 = "album_track_count"
            r0.put(r2, r1)
            int r1 = r5.albumDiscNumber
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.lang.String r2 = "album_disc_number"
            r0.put(r2, r1)
            int r1 = r5.albumDiscCount
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.lang.String r2 = "album_disc_count"
            r0.put(r2, r1)
            int r1 = r5.explicitContentRating
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.lang.String r2 = "explicit_content_rating"
            r0.put(r2, r1)
            boolean r1 = r5.lyricsAvailable
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            java.lang.String r2 = "lyrics_available"
            r0.put(r2, r1)
            boolean r1 = r5.isVocalAttenuationAllowed
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            java.lang.String r2 = "is_vocal_attenuation_allowed"
            r0.put(r2, r1)
            boolean r1 = r5.shouldBookmarkPlayPosition
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            java.lang.String r2 = "media_should_bookmark_play_position"
            r0.put(r2, r1)
            int r1 = r5.getAudioTraits()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.lang.String r2 = "audio_traits"
            r0.put(r2, r1)
            java.lang.String r1 = "assetRootDir"
            java.lang.String r2 = r5.assetsRootDir
            r0.put(r1, r2)
            java.lang.String r1 = r5.playbackQueryParams
            java.lang.String r2 = "playback_query_params"
            if (r1 == 0) goto L122
            r0.put(r2, r1)
            goto L125
        L122:
            r0.putNull(r2)
        L125:
            java.lang.String r1 = "cloud_library_universal_id"
            java.lang.String r2 = r5.cloudLibraryUniversalId
            r0.put(r1, r2)
            java.lang.String r1 = "subscription_store_id"
            java.lang.String r2 = r5.subscriptionStoreId
            r0.put(r1, r2)
            long r1 = r5.reportingAdamId
            java.lang.Long r1 = java.lang.Long.valueOf(r1)
            java.lang.String r2 = "reporting_adam_id"
            r0.put(r2, r1)
            java.lang.String r1 = "playlist_id"
            java.lang.String r2 = r5.playlistId
            r0.put(r1, r2)
            java.util.Map<java.lang.String, java.lang.Object> r1 = r5.editorialVideos
            java.lang.String r1 = com.apple.android.music.playback.util.SerializationUtils.serializeStringObjectMap(r1)
            java.lang.String r2 = "editorial_videos"
            r0.put(r2, r1)
            java.lang.String[] r1 = r5.artworkJoeColors
            java.lang.String r1 = com.apple.android.music.playback.util.SerializationUtils.serializeArtworkJoeColors(r1)
            java.lang.String r2 = "artwork_joe_colors"
            r0.put(r2, r1)
            java.lang.String r1 = "radio_station_id"
            java.lang.String r5 = r5.radioStationId
            r0.put(r1, r5)
            return r0
        L163:
            r5 = 0
            return r5
    }
}
