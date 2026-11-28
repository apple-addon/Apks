package com.apple.android.music.playback.model;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.apple.android.music.playback.util.SerializationUtils;
import java.util.Date;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class StoreMediaItemMapper {
    private static final String COLUMN_ALBUM_ARTIST_NAME = "album_artist_name";
    private static final String COLUMN_ALBUM_DISC_COUNT = "album_disc_count";
    private static final String COLUMN_ALBUM_DISC_NUMBER = "album_disc_number";
    private static final String COLUMN_ALBUM_ID = "album_id";
    private static final String COLUMN_ALBUM_TITLE = "album_title";
    private static final String COLUMN_ALBUM_TRACK_COUNT = "album_track_count";
    private static final String COLUMN_ALBUM_TRACK_NUMBER = "album_track_number";
    private static final String COLUMN_ARTIST_ID = "artist_id";
    private static final String COLUMN_ARTIST_NAME = "artist_name";
    private static final String COLUMN_ARTWORK_JOE_COLORS = "artwork_joe_colors";
    private static final String COLUMN_ARTWORK_URL = "artwork_url";
    private static final String COLUMN_ASSET_ROOT_DIR = "assetRootDir";
    private static final String COLUMN_ASSET_URL = "asset_url";
    private static final String COLUMN_AUDIO_TRAITS = "audio_traits";
    private static final String COLUMN_AVAILABLE = "available";
    private static final String COLUMN_CLOUD_LIBRARY_UNIVERSAL_ID = "cloud_library_universal_id";
    private static final String COLUMN_COMPOSER_NAME = "composer_name";
    private static final String COLUMN_DURATION = "duration";
    private static final String COLUMN_EDITORIAL_VIDEOS = "editorial_videos";
    private static final String COLUMN_EXPLICIT_CONTENT_RATING = "explicit_content_rating";
    private static final String COLUMN_GENRE_NAME = "genre_name";
    private static final String COLUMN_IS_VOCAL_ATTENUATION_ALLOWED = "is_vocal_attenuation_allowed";
    private static final String COLUMN_LYRICS_AVAILABLE = "lyrics_available";
    public static final String COLUMN_PERSISTENT_ID = "persistent_id";
    private static final String COLUMN_PLAYBACK_QUERY_PARAMS = "playback_query_params";
    private static final String COLUMN_PLAYLIST_ID = "playlist_id";
    private static final String COLUMN_RADIO_STATION_ID = "radio_station_id";
    private static final String COLUMN_RELEASE_DATE = "release_date";
    private static final String COLUMN_REPORTING_ADAM_ID = "reporting_adam_id";
    private static final String COLUMN_SHOULD_BOOKMARK_PLAY_POSITION = "media_should_bookmark_play_position";
    public static final String COLUMN_STORE_ID = "store_id";
    private static final String COLUMN_SUBSCRIPTION_STORE_ID = "subscription_store_id";
    private static final String COLUMN_TITLE = "title";
    private static final String COLUMN_TYPE = "type";
    private static final String COLUMN_URL = "url";
    private static final String INDEX_AVAILABLE = "media_item_available";
    private static final String INDEX_EXPLICIT_RATING = "media_item_explicit_rating";
    public static final String TABLE_NAME = "media_item";

    public static void createTables(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL("CREATE TABLE media_item (store_id TEXT PRIMARY KEY, persistent_id INTEGER, type INTEGER, title TEXT, album_id INTEGER, album_title TEXT, artist_id INTEGER, artist_name TEXT, album_artist_name TEXT, url TEXT, artwork_url TEXT, asset_url TEXT, genre_name TEXT, composer_name TEXT, duration INTEGER, available INTEGER, release_date INTEGER, album_track_number INTEGER, album_track_count INTEGER, album_disc_number INTEGER, album_disc_count INTEGER, explicit_content_rating INTEGER, lyrics_available INTEGER, is_vocal_attenuation_allowed INTEGER, media_should_bookmark_play_position INTEGER, audio_traits TEXT, assetRootDir TEXT, playback_query_params TEXT, cloud_library_universal_id TEXT, subscription_store_id INTEGER, reporting_adam_id INTEGER, playlist_id TEXT, editorial_videos TEXT, artwork_joe_colors TEXT, radio_station_id TEXT);");
        sQLiteDatabase.execSQL("CREATE INDEX media_item_available ON media_item (available);");
        sQLiteDatabase.execSQL("CREATE INDEX media_item_explicit_rating ON media_item (explicit_content_rating);");
    }

    public static void deleteData(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.delete(TABLE_NAME, null, null);
    }

    public static void deleteTables(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL("DROP INDEX IF EXISTS media_item_available");
        sQLiteDatabase.execSQL("DROP INDEX IF EXISTS media_item_explicit_rating");
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS media_item;");
    }

    public static StoreMediaItem fromCursor(Cursor cursor) {
        StoreMediaItem storeMediaItem = new StoreMediaItem();
        if (!cursor.isNull(cursor.getColumnIndex(COLUMN_STORE_ID))) {
            storeMediaItem.f46961id = cursor.getString(cursor.getColumnIndex(COLUMN_STORE_ID));
        }
        storeMediaItem.persistentId = cursor.getLong(cursor.getColumnIndex(COLUMN_PERSISTENT_ID));
        storeMediaItem.type = cursor.getInt(cursor.getColumnIndex(COLUMN_TYPE));
        storeMediaItem.title = cursor.getString(cursor.getColumnIndex(COLUMN_TITLE));
        if (!cursor.isNull(cursor.getColumnIndex(COLUMN_ALBUM_ID))) {
            storeMediaItem.albumId = Long.toString(cursor.getLong(cursor.getColumnIndex(COLUMN_ALBUM_ID)));
        }
        storeMediaItem.albumTitle = cursor.getString(cursor.getColumnIndex(COLUMN_ALBUM_TITLE));
        if (!cursor.isNull(cursor.getColumnIndex(COLUMN_ARTIST_ID))) {
            storeMediaItem.artistId = Long.toString(cursor.getLong(cursor.getColumnIndex(COLUMN_ARTIST_ID)));
        }
        storeMediaItem.artistName = cursor.getString(cursor.getColumnIndex(COLUMN_ARTIST_NAME));
        storeMediaItem.albumArtistName = cursor.getString(cursor.getColumnIndex(COLUMN_ALBUM_ARTIST_NAME));
        storeMediaItem.url = cursor.getString(cursor.getColumnIndex("url"));
        storeMediaItem.artworkUrl = cursor.getString(cursor.getColumnIndex(COLUMN_ARTWORK_URL));
        storeMediaItem.assetUrl = cursor.getString(cursor.getColumnIndex(COLUMN_ASSET_URL));
        storeMediaItem.genreName = cursor.getString(cursor.getColumnIndex(COLUMN_GENRE_NAME));
        storeMediaItem.composerName = cursor.getString(cursor.getColumnIndex(COLUMN_COMPOSER_NAME));
        storeMediaItem.duration = cursor.getLong(cursor.getColumnIndex(COLUMN_DURATION));
        storeMediaItem.available = cursor.getInt(cursor.getColumnIndex(COLUMN_AVAILABLE)) == 1;
        if (!cursor.isNull(cursor.getColumnIndex(COLUMN_RELEASE_DATE))) {
            storeMediaItem.releaseDate = new Date(cursor.getLong(cursor.getColumnIndex(COLUMN_RELEASE_DATE)));
        }
        storeMediaItem.albumTrackNumber = cursor.getInt(cursor.getColumnIndex(COLUMN_ALBUM_TRACK_NUMBER));
        storeMediaItem.albumTrackCount = cursor.getInt(cursor.getColumnIndex(COLUMN_ALBUM_TRACK_COUNT));
        storeMediaItem.albumDiscNumber = cursor.getInt(cursor.getColumnIndex(COLUMN_ALBUM_DISC_NUMBER));
        storeMediaItem.albumDiscCount = cursor.getInt(cursor.getColumnIndex(COLUMN_ALBUM_DISC_COUNT));
        storeMediaItem.explicitContentRating = cursor.getInt(cursor.getColumnIndex(COLUMN_EXPLICIT_CONTENT_RATING));
        storeMediaItem.lyricsAvailable = cursor.getInt(cursor.getColumnIndex(COLUMN_LYRICS_AVAILABLE)) == 1;
        storeMediaItem.isVocalAttenuationAllowed = cursor.getInt(cursor.getColumnIndex(COLUMN_IS_VOCAL_ATTENUATION_ALLOWED)) == 1;
        storeMediaItem.shouldBookmarkPlayPosition = cursor.getInt(cursor.getColumnIndex(COLUMN_SHOULD_BOOKMARK_PLAY_POSITION)) == 1;
        storeMediaItem.audioTraits = cursor.getInt(cursor.getColumnIndex(COLUMN_AUDIO_TRAITS));
        storeMediaItem.assetsRootDir = cursor.getString(cursor.getColumnIndex(COLUMN_ASSET_ROOT_DIR));
        if (!cursor.isNull(cursor.getColumnIndex(COLUMN_PLAYBACK_QUERY_PARAMS))) {
            storeMediaItem.playbackQueryParams = cursor.getString(cursor.getColumnIndex(COLUMN_PLAYBACK_QUERY_PARAMS));
        }
        if (!cursor.isNull(cursor.getColumnIndex(COLUMN_CLOUD_LIBRARY_UNIVERSAL_ID))) {
            storeMediaItem.cloudLibraryUniversalId = cursor.getString(cursor.getColumnIndex(COLUMN_CLOUD_LIBRARY_UNIVERSAL_ID));
        }
        if (!cursor.isNull(cursor.getColumnIndex(COLUMN_SUBSCRIPTION_STORE_ID))) {
            storeMediaItem.subscriptionStoreId = cursor.getString(cursor.getColumnIndex(COLUMN_SUBSCRIPTION_STORE_ID));
        }
        if (!cursor.isNull(cursor.getColumnIndex(COLUMN_REPORTING_ADAM_ID))) {
            storeMediaItem.reportingAdamId = cursor.getLong(cursor.getColumnIndex(COLUMN_REPORTING_ADAM_ID));
        }
        if (!cursor.isNull(cursor.getColumnIndex(COLUMN_EDITORIAL_VIDEOS))) {
            storeMediaItem.editorialVideos = SerializationUtils.deserializeStringObjectMap(cursor.getString(cursor.getColumnIndex(COLUMN_EDITORIAL_VIDEOS)));
        }
        storeMediaItem.playlistId = cursor.getString(cursor.getColumnIndex(COLUMN_PLAYLIST_ID));
        if (!cursor.isNull(cursor.getColumnIndex(COLUMN_ARTWORK_JOE_COLORS))) {
            storeMediaItem.artworkJoeColors = SerializationUtils.deserializeArtworkJoeColors(cursor.getString(cursor.getColumnIndex(COLUMN_ARTWORK_JOE_COLORS)));
        }
        storeMediaItem.radioStationId = cursor.getString(cursor.getColumnIndex(COLUMN_RADIO_STATION_ID));
        return storeMediaItem;
    }

    private static void putValueAsLong(ContentValues contentValues, String str, String str2) {
        try {
            contentValues.put(str, Long.valueOf(Long.parseLong(str2)));
        } catch (NumberFormatException unused) {
            contentValues.putNull(str);
        }
    }

    public static ContentValues toContentValues(StoreMediaItem storeMediaItem) {
        String str = storeMediaItem.f46961id;
        if (str == null || str.isEmpty()) {
            return null;
        }
        ContentValues contentValues = new ContentValues(25);
        contentValues.put(COLUMN_STORE_ID, storeMediaItem.f46961id);
        contentValues.put(COLUMN_PERSISTENT_ID, Long.valueOf(storeMediaItem.persistentId));
        contentValues.put(COLUMN_TYPE, Integer.valueOf(storeMediaItem.type));
        contentValues.put(COLUMN_TITLE, storeMediaItem.title);
        putValueAsLong(contentValues, COLUMN_ALBUM_ID, storeMediaItem.albumId);
        contentValues.put(COLUMN_ALBUM_TITLE, storeMediaItem.albumTitle);
        putValueAsLong(contentValues, COLUMN_ARTIST_ID, storeMediaItem.artistId);
        contentValues.put(COLUMN_ARTIST_NAME, storeMediaItem.artistName);
        contentValues.put(COLUMN_ALBUM_ARTIST_NAME, storeMediaItem.albumArtistName);
        contentValues.put("url", storeMediaItem.url);
        contentValues.put(COLUMN_ARTWORK_URL, storeMediaItem.artworkUrl);
        contentValues.put(COLUMN_ASSET_URL, storeMediaItem.assetUrl);
        contentValues.put(COLUMN_GENRE_NAME, storeMediaItem.genreName);
        contentValues.put(COLUMN_COMPOSER_NAME, storeMediaItem.composerName);
        contentValues.put(COLUMN_DURATION, Long.valueOf(storeMediaItem.duration));
        contentValues.put(COLUMN_AVAILABLE, Boolean.valueOf(storeMediaItem.available));
        if (storeMediaItem.getReleaseDate() != null) {
            contentValues.put(COLUMN_RELEASE_DATE, Long.valueOf(storeMediaItem.releaseDate.getTime()));
        } else {
            contentValues.putNull(COLUMN_RELEASE_DATE);
        }
        contentValues.put(COLUMN_ALBUM_TRACK_NUMBER, Integer.valueOf(storeMediaItem.albumTrackNumber));
        contentValues.put(COLUMN_ALBUM_TRACK_COUNT, Integer.valueOf(storeMediaItem.albumTrackCount));
        contentValues.put(COLUMN_ALBUM_DISC_NUMBER, Integer.valueOf(storeMediaItem.albumDiscNumber));
        contentValues.put(COLUMN_ALBUM_DISC_COUNT, Integer.valueOf(storeMediaItem.albumDiscCount));
        contentValues.put(COLUMN_EXPLICIT_CONTENT_RATING, Integer.valueOf(storeMediaItem.explicitContentRating));
        contentValues.put(COLUMN_LYRICS_AVAILABLE, Boolean.valueOf(storeMediaItem.lyricsAvailable));
        contentValues.put(COLUMN_IS_VOCAL_ATTENUATION_ALLOWED, Boolean.valueOf(storeMediaItem.isVocalAttenuationAllowed));
        contentValues.put(COLUMN_SHOULD_BOOKMARK_PLAY_POSITION, Boolean.valueOf(storeMediaItem.shouldBookmarkPlayPosition));
        contentValues.put(COLUMN_AUDIO_TRAITS, Integer.valueOf(storeMediaItem.getAudioTraits()));
        contentValues.put(COLUMN_ASSET_ROOT_DIR, storeMediaItem.assetsRootDir);
        String str2 = storeMediaItem.playbackQueryParams;
        if (str2 != null) {
            contentValues.put(COLUMN_PLAYBACK_QUERY_PARAMS, str2);
        } else {
            contentValues.putNull(COLUMN_PLAYBACK_QUERY_PARAMS);
        }
        contentValues.put(COLUMN_CLOUD_LIBRARY_UNIVERSAL_ID, storeMediaItem.cloudLibraryUniversalId);
        contentValues.put(COLUMN_SUBSCRIPTION_STORE_ID, storeMediaItem.subscriptionStoreId);
        contentValues.put(COLUMN_REPORTING_ADAM_ID, Long.valueOf(storeMediaItem.reportingAdamId));
        contentValues.put(COLUMN_PLAYLIST_ID, storeMediaItem.playlistId);
        contentValues.put(COLUMN_EDITORIAL_VIDEOS, SerializationUtils.serializeStringObjectMap(storeMediaItem.editorialVideos));
        contentValues.put(COLUMN_ARTWORK_JOE_COLORS, SerializationUtils.serializeArtworkJoeColors(storeMediaItem.artworkJoeColors));
        contentValues.put(COLUMN_RADIO_STATION_ID, storeMediaItem.radioStationId);
        return contentValues;
    }
}
