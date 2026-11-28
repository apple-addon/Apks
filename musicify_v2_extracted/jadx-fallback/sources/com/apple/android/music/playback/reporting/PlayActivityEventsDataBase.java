package com.apple.android.music.playback.reporting;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class PlayActivityEventsDataBase extends android.database.sqlite.SQLiteOpenHelper {
    private static final int DB_VERSION = 18;
    private static final java.lang.String SQL_CREATE_EVENTS_TABLE = "CREATE TABLE IF NOT EXISTS pafevents (_id INTEGER PRIMARY KEY, containerType INTEGER NOT NULL, containerAdamId INTEGER NOT NULL, containerCloudAlbumId TEXT, playlistCloudId INTEGER NOT NULL, universalLibraryId TEXT, playlistGlobalId TEXT, playlistVersionHash TEXT, stationId TEXT, stationHash TEXT, itemType INTEGER NOT NULL, itemMediaType INTEGER NOT NULL, itemCloudId INTEGER NOT NULL, itemPurchaseId INTEGER NOT NULL, itemSubscriptionId INTEGER NOT NULL, itemLyricsId TEXT, itemDuration INTEGER NOT NULL, itemStartPosition INTEGER NOT NULL, itemEndPosition INTEGER NOT NULL, eventType INTEGER NOT NULL, eventEndReasonType INTEGER NOT NULL, eventReasonHintType INTEGER NOT NULL, offline INTEGER NOT NULL, subscriptionEnabled INTEGER NOT NULL, featureName TEXT, storeFrontId TEXT, persistentId INTEGER NOT NULL, universalId BLOB, timestamp INTEGER NOT NULL, timeZoneOffset INTEGER NOT NULL, privateEnabled INTEGER NOT NULL, recommendationId TEXT, timedMetadata BLOB, trackInfo BLOB, clientAppPackageName TEXT, clientAppVersion TEXT, displayType TEXT, lyricsLanguage TEXT, audioVariantIndex TEXT, playMode TEXT, audioQualityProvided TEXT, audioQualityTargeted TEXT, reportingAdamId INTEGER, debug TEXT, userPreferenceLyricsSyllable INTEGER, displayTransliteration INTEGER, displayTranslation INTEGER, attenuationAvailable INTEGER, vocalAttenuationDurationMs INTEGER, isCollaborative INTEGER );";
    private static final java.lang.String SQL_DROP_EVENTS_TABLE = "DROP TABLE IF EXISTS pafevents";
    private static final java.lang.String SQL_UNREPORTED_EVENTS_QUERY = "SELECT * FROM pafevents";
    public static final java.lang.String TAG = "PlayActivityEventsDataBase";

    /* JADX INFO: compiled from: MusicApp */
    public static class EventEntry implements android.provider.BaseColumns {
        private static final java.lang.String COLUMN_ATTENUATION_AVAILABLE = "attenuationAvailable";
        private static final java.lang.String COLUMN_AUDIO_QUALITY_PROVIDED = "audioQualityProvided";
        private static final java.lang.String COLUMN_AUDIO_QUALITY_TARGETED = "audioQualityTargeted";
        private static final java.lang.String COLUMN_AUDIO_VARIANT_INDEX = "audioVariantIndex";
        private static final java.lang.String COLUMN_CLIENT_APP_PACAKGE_NAME = "clientAppPackageName";
        private static final java.lang.String COLUMN_CLIENT_APP_VERSION = "clientAppVersion";
        private static final java.lang.String COLUMN_CONTAINER_ADAM_ID = "containerAdamId";
        private static final java.lang.String COLUMN_CONTAINER_CLOUD_ALBUM_ID = "containerCloudAlbumId";
        private static final java.lang.String COLUMN_CONTAINER_TYPE = "containerType";
        private static final java.lang.String COLUMN_DEBUG = "debug";
        private static final java.lang.String COLUMN_DISPLAY_TYPE = "displayType";
        private static final java.lang.String COLUMN_EVENT_END_REASON_TYPE = "eventEndReasonType";
        private static final java.lang.String COLUMN_EVENT_REASON_HINT_TYPE = "eventReasonHintType";
        private static final java.lang.String COLUMN_EVENT_TYPE = "eventType";
        private static final java.lang.String COLUMN_FEATURENAME = "featureName";
        private static final java.lang.String COLUMN_IS_COLLABORATIVE = "isCollaborative";
        private static final java.lang.String COLUMN_IS_TRANSLATION_DISPLAYED = "displayTranslation";
        private static final java.lang.String COLUMN_IS_TRANSLITERATION_DISPLAYED = "displayTransliteration";
        private static final java.lang.String COLUMN_ITEM_CLOUD_ID = "itemCloudId";
        private static final java.lang.String COLUMN_ITEM_DURATION = "itemDuration";
        private static final java.lang.String COLUMN_ITEM_END_POSITION = "itemEndPosition";
        private static final java.lang.String COLUMN_ITEM_LYRICS_ID = "itemLyricsId";
        private static final java.lang.String COLUMN_ITEM_MEDIA_TYPE = "itemMediaType";
        private static final java.lang.String COLUMN_ITEM_PURCHASE_ID = "itemPurchaseId";
        private static final java.lang.String COLUMN_ITEM_START_POSITION = "itemStartPosition";
        private static final java.lang.String COLUMN_ITEM_SUBSCRIPTION_ID = "itemSubscriptionId";
        private static final java.lang.String COLUMN_ITEM_TYPE = "itemType";
        private static final java.lang.String COLUMN_LYRICS_LANGUAGE = "lyricsLanguage";
        private static final java.lang.String COLUMN_OFFLINE = "offline";
        private static final java.lang.String COLUMN_PERSISTENT_ID = "persistentId";
        private static final java.lang.String COLUMN_PLAYLIST_CLOUD_ID = "playlistCloudId";
        private static final java.lang.String COLUMN_PLAYLIST_CLOUD_LIBRARY_UNIVERSAL_ID = "universalLibraryId";
        private static final java.lang.String COLUMN_PLAYLIST_GLOBAL_ID = "playlistGlobalId";
        private static final java.lang.String COLUMN_PLAYLIST_VERSION_HASH = "playlistVersionHash";
        private static final java.lang.String COLUMN_PLAY_MODE = "playMode";
        private static final java.lang.String COLUMN_PRIVATE_ENABLED = "privateEnabled";
        private static final java.lang.String COLUMN_RECOMMENDATION_ID = "recommendationId";
        private static final java.lang.String COLUMN_REPORTING_ADAM_ID = "reportingAdamId";
        private static final java.lang.String COLUMN_STATION_HASH = "stationHash";
        private static final java.lang.String COLUMN_STATION_ID = "stationId";
        private static final java.lang.String COLUMN_STOREFRONT_ID = "storeFrontId";
        private static final java.lang.String COLUMN_SUBSCRIPTION_ENABLED = "subscriptionEnabled";
        private static final java.lang.String COLUMN_TIMED_METADATA = "timedMetadata";
        private static final java.lang.String COLUMN_TIMESTAMP = "timestamp";
        private static final java.lang.String COLUMN_TIME_ZONE_OFFSET = "timeZoneOffset";
        private static final java.lang.String COLUMN_TRACK_INFO = "trackInfo";
        private static final java.lang.String COLUMN_UNIVERSAL_ID = "universalId";
        private static final java.lang.String COLUMN_USER_PREF_LYRICS_SYLLABLE = "userPreferenceLyricsSyllable";
        private static final java.lang.String COLUMN_VOCAL_ATTENUATION_DURATION_MS = "vocalAttenuationDurationMs";
        private static final java.lang.String TABLE_NAME = "pafevents";

        private EventEntry() {
                r0 = this;
                r0.<init>()
                return
        }
    }

    public PlayActivityEventsDataBase(com.apple.android.music.playback.player.MediaPlayerContext r4) {
            r3 = this;
            android.content.Context r0 = r4.getApplicationContext()
            java.lang.String r4 = r4.getPlayActivityDatabaseName()
            r1 = 0
            r2 = 18
            r3.<init>(r0, r4, r1, r2)
            return
    }

    private void runMigration17OrThrow(android.database.sqlite.SQLiteDatabase r3) throws android.database.SQLException {
            r2 = this;
            r2 = 1
            java.lang.String r0 = "ALTER TABLE pafevents ADD COLUMN \"universalLibraryId\" TEXT"
            r3.execSQL(r0)     // Catch: android.database.SQLException -> L8
            r0 = 0
            goto Ld
        L8:
            r0 = move-exception
            r0.getMessage()
            r0 = r2
        Ld:
            java.lang.String r1 = "ALTER TABLE pafevents ADD COLUMN \"isCollaborative\" INTEGER;"
            r3.execSQL(r1)     // Catch: android.database.SQLException -> L13
            goto L19
        L13:
            r3 = move-exception
            r3.getMessage()
            int r0 = r0 + 1
        L19:
            if (r0 > r2) goto L1c
            return
        L1c:
            android.database.SQLException r2 = new android.database.SQLException
            java.lang.String r3 = "could not upgrade columns for version 17"
            r2.<init>(r3)
            throw r2
    }

    private void upgradeColumns(android.database.sqlite.SQLiteDatabase r2, int r3) throws android.database.SQLException {
            r1 = this;
            r0 = 10
            if (r3 != r0) goto Lf
            java.lang.String r1 = "ALTER TABLE pafevents ADD COLUMN \"displayType\" INTEGER;"
            r2.execSQL(r1)
            java.lang.String r1 = "ALTER TABLE pafevents ADD COLUMN \"lyricsLanguage\" TEXT;"
            r2.execSQL(r1)
            return
        Lf:
            r0 = 11
            if (r3 != r0) goto L19
            java.lang.String r1 = "ALTER TABLE pafevents ADD COLUMN \"playMode\" INTEGER;"
            r2.execSQL(r1)
            return
        L19:
            r0 = 12
            if (r3 != r0) goto L32
            java.lang.String r1 = "ALTER TABLE pafevents ADD COLUMN \"audioQualityProvided\" TEXT;"
            r2.execSQL(r1)
            java.lang.String r1 = "ALTER TABLE pafevents ADD COLUMN \"audioQualityTargeted\" TEXT;"
            r2.execSQL(r1)
            java.lang.String r1 = "ALTER TABLE pafevents ADD COLUMN \"audioVariantIndex\" TEXT;"
            r2.execSQL(r1)
            java.lang.String r1 = "ALTER TABLE pafevents ADD COLUMN \"debug\" TEXT;"
            r2.execSQL(r1)
            return
        L32:
            r0 = 13
            if (r3 != r0) goto L3c
            java.lang.String r1 = "ALTER TABLE pafevents ADD COLUMN \"reportingAdamId\" INTEGER;"
            r2.execSQL(r1)
            return
        L3c:
            r0 = 14
            if (r3 != r0) goto L46
            java.lang.String r1 = "ALTER TABLE pafevents ADD COLUMN \"userPreferenceLyricsSyllable\" INTEGER;"
            r2.execSQL(r1)
            return
        L46:
            r0 = 15
            if (r3 != r0) goto L55
            java.lang.String r1 = "ALTER TABLE pafevents ADD COLUMN \"attenuationAvailable\" INTEGER;"
            r2.execSQL(r1)
            java.lang.String r1 = "ALTER TABLE pafevents ADD COLUMN \"vocalAttenuationDurationMs\" INTEGER;"
            r2.execSQL(r1)
            return
        L55:
            r0 = 16
            if (r3 != r0) goto L5a
            goto L70
        L5a:
            r0 = 17
            if (r3 != r0) goto L62
            r1.runMigration17OrThrow(r2)
            return
        L62:
            r1 = 18
            if (r3 != r1) goto L70
            java.lang.String r1 = "ALTER TABLE pafevents ADD COLUMN \"displayTransliteration\" INTEGER;"
            r2.execSQL(r1)
            java.lang.String r1 = "ALTER TABLE pafevents ADD COLUMN \"displayTranslation\" INTEGER;"
            r2.execSQL(r1)
        L70:
            return
    }

    private static java.util.UUID uuidFromByteArray(byte[] r5) {
            int r0 = r5.length
            r1 = 16
            if (r0 == r1) goto L7
            r5 = 0
            return r5
        L7:
            java.nio.ByteBuffer r5 = java.nio.ByteBuffer.wrap(r5)
            java.util.UUID r0 = new java.util.UUID
            long r1 = r5.getLong()
            long r3 = r5.getLong()
            r0.<init>(r1, r3)
            return r0
    }

    private static byte[] uuidToByteArray(java.util.UUID r3) {
            if (r3 != 0) goto L4
            r3 = 0
            return r3
        L4:
            r0 = 16
            byte[] r0 = new byte[r0]
            java.nio.ByteBuffer r0 = java.nio.ByteBuffer.wrap(r0)
            long r1 = r3.getMostSignificantBits()
            r0.putLong(r1)
            long r1 = r3.getLeastSignificantBits()
            r0.putLong(r1)
            byte[] r3 = r0.array()
            return r3
    }

    public void deleteAllEvents() {
            r2 = this;
            android.database.sqlite.SQLiteDatabase r2 = r2.getWritableDatabase()
            java.lang.String r0 = "pafevents"
            r1 = 0
            r2.delete(r0, r1, r1)
            return
    }

    public void deleteEventsWithPersistentIDs(java.util.Set<java.lang.Integer> r4) {
            r3 = this;
            android.database.sqlite.SQLiteDatabase r3 = r3.getWritableDatabase()
            java.util.Iterator r4 = r4.iterator()     // Catch: java.lang.Exception -> L28
        L8:
            boolean r0 = r4.hasNext()     // Catch: java.lang.Exception -> L28
            if (r0 == 0) goto L2c
            java.lang.Object r0 = r4.next()     // Catch: java.lang.Exception -> L28
            java.lang.Integer r0 = (java.lang.Integer) r0     // Catch: java.lang.Exception -> L28
            int r0 = r0.intValue()     // Catch: java.lang.Exception -> L28
            java.lang.String r1 = "pafevents"
            java.lang.String r2 = "_id=?"
            java.lang.String r0 = java.lang.String.valueOf(r0)     // Catch: java.lang.Exception -> L28
            java.lang.String[] r0 = new java.lang.String[]{r0}     // Catch: java.lang.Exception -> L28
            r3.delete(r1, r2, r0)     // Catch: java.lang.Exception -> L28
            goto L8
        L28:
            r3 = move-exception
            r3.toString()
        L2c:
            return
    }

    public java.util.List<com.apple.android.music.playback.reporting.PlayActivityEvent> getUnreportedEvents() {
            r7 = this;
            android.database.sqlite.SQLiteDatabase r7 = r7.getReadableDatabase()
            java.lang.String r0 = "SELECT * FROM pafevents"
            r1 = 0
            android.database.Cursor r7 = r7.rawQuery(r0, r1)
            java.util.ArrayList r0 = new java.util.ArrayList
            int r1 = r7.getCount()
            r0.<init>(r1)
            boolean r1 = r7.moveToFirst()     // Catch: java.lang.Throwable -> L255 java.lang.Exception -> L258
            if (r1 == 0) goto L318
        L1a:
            com.apple.android.music.playback.reporting.PlayActivityEventBuilder r1 = new com.apple.android.music.playback.reporting.PlayActivityEventBuilder     // Catch: java.lang.Throwable -> L255 java.lang.Exception -> L258
            r1.<init>()     // Catch: java.lang.Throwable -> L255 java.lang.Exception -> L258
            java.lang.String r2 = "containerType"
            int r2 = r7.getColumnIndex(r2)     // Catch: java.lang.Throwable -> L255 java.lang.Exception -> L258
            int r2 = r7.getInt(r2)     // Catch: java.lang.Throwable -> L255 java.lang.Exception -> L258
            r1.containerType(r2)     // Catch: java.lang.Throwable -> L255 java.lang.Exception -> L258
            java.lang.String r2 = "containerAdamId"
            int r2 = r7.getColumnIndex(r2)     // Catch: java.lang.Throwable -> L255 java.lang.Exception -> L258
            long r2 = r7.getLong(r2)     // Catch: java.lang.Throwable -> L255 java.lang.Exception -> L258
            r1.containerAdamId(r2)     // Catch: java.lang.Throwable -> L255 java.lang.Exception -> L258
            java.lang.String r2 = "containerCloudAlbumId"
            int r2 = r7.getColumnIndex(r2)     // Catch: java.lang.Throwable -> L255 java.lang.Exception -> L258
            java.lang.String r2 = r7.getString(r2)     // Catch: java.lang.Throwable -> L255 java.lang.Exception -> L258
            r1.containerCloudAlbumId(r2)     // Catch: java.lang.Throwable -> L255 java.lang.Exception -> L258
            java.lang.String r2 = "playlistCloudId"
            int r2 = r7.getColumnIndex(r2)     // Catch: java.lang.Throwable -> L255 java.lang.Exception -> L258
            long r2 = r7.getLong(r2)     // Catch: java.lang.Throwable -> L255 java.lang.Exception -> L258
            r1.playlistCloudId(r2)     // Catch: java.lang.Throwable -> L255 java.lang.Exception -> L258
            java.lang.String r2 = "universalLibraryId"
            int r2 = r7.getColumnIndex(r2)     // Catch: java.lang.Throwable -> L255 java.lang.Exception -> L258
            java.lang.String r2 = r7.getString(r2)     // Catch: java.lang.Throwable -> L255 java.lang.Exception -> L258
            r1.cloudLibraryUniversalId(r2)     // Catch: java.lang.Throwable -> L255 java.lang.Exception -> L258
            java.lang.String r2 = "playlistGlobalId"
            int r2 = r7.getColumnIndex(r2)     // Catch: java.lang.Throwable -> L255 java.lang.Exception -> L258
            java.lang.String r2 = r7.getString(r2)     // Catch: java.lang.Throwable -> L255 java.lang.Exception -> L258
            r1.playlistGlobalId(r2)     // Catch: java.lang.Throwable -> L255 java.lang.Exception -> L258
            java.lang.String r2 = "playlistVersionHash"
            int r2 = r7.getColumnIndex(r2)     // Catch: java.lang.Throwable -> L255 java.lang.Exception -> L258
            java.lang.String r2 = r7.getString(r2)     // Catch: java.lang.Throwable -> L255 java.lang.Exception -> L258
            r1.playlistVersionHash(r2)     // Catch: java.lang.Throwable -> L255 java.lang.Exception -> L258
            java.lang.String r2 = "stationId"
            int r2 = r7.getColumnIndex(r2)     // Catch: java.lang.Throwable -> L255 java.lang.Exception -> L258
            java.lang.String r2 = r7.getString(r2)     // Catch: java.lang.Throwable -> L255 java.lang.Exception -> L258
            r1.stationId(r2)     // Catch: java.lang.Throwable -> L255 java.lang.Exception -> L258
            java.lang.String r2 = "stationHash"
            int r2 = r7.getColumnIndex(r2)     // Catch: java.lang.Throwable -> L255 java.lang.Exception -> L258
            java.lang.String r2 = r7.getString(r2)     // Catch: java.lang.Throwable -> L255 java.lang.Exception -> L258
            r1.stationHash(r2)     // Catch: java.lang.Throwable -> L255 java.lang.Exception -> L258
            java.lang.String r2 = "itemType"
            int r2 = r7.getColumnIndex(r2)     // Catch: java.lang.Throwable -> L255 java.lang.Exception -> L258
            int r2 = r7.getInt(r2)     // Catch: java.lang.Throwable -> L255 java.lang.Exception -> L258
            r1.itemType(r2)     // Catch: java.lang.Throwable -> L255 java.lang.Exception -> L258
            java.lang.String r2 = "itemMediaType"
            int r2 = r7.getColumnIndex(r2)     // Catch: java.lang.Throwable -> L255 java.lang.Exception -> L258
            int r2 = r7.getInt(r2)     // Catch: java.lang.Throwable -> L255 java.lang.Exception -> L258
            r1.itemMediaType(r2)     // Catch: java.lang.Throwable -> L255 java.lang.Exception -> L258
            java.lang.String r2 = "itemCloudId"
            int r2 = r7.getColumnIndex(r2)     // Catch: java.lang.Throwable -> L255 java.lang.Exception -> L258
            long r2 = r7.getLong(r2)     // Catch: java.lang.Throwable -> L255 java.lang.Exception -> L258
            r1.itemCloudId(r2)     // Catch: java.lang.Throwable -> L255 java.lang.Exception -> L258
            java.lang.String r2 = "itemPurchaseId"
            int r2 = r7.getColumnIndex(r2)     // Catch: java.lang.Throwable -> L255 java.lang.Exception -> L258
            long r2 = r7.getLong(r2)     // Catch: java.lang.Throwable -> L255 java.lang.Exception -> L258
            r1.itemPurchaseId(r2)     // Catch: java.lang.Throwable -> L255 java.lang.Exception -> L258
            java.lang.String r2 = "itemSubscriptionId"
            int r2 = r7.getColumnIndex(r2)     // Catch: java.lang.Throwable -> L255 java.lang.Exception -> L258
            long r2 = r7.getLong(r2)     // Catch: java.lang.Throwable -> L255 java.lang.Exception -> L258
            r1.itemSubscriptionId(r2)     // Catch: java.lang.Throwable -> L255 java.lang.Exception -> L258
            java.lang.String r2 = "itemLyricsId"
            int r2 = r7.getColumnIndex(r2)     // Catch: java.lang.Throwable -> L255 java.lang.Exception -> L258
            java.lang.String r2 = r7.getString(r2)     // Catch: java.lang.Throwable -> L255 java.lang.Exception -> L258
            r1.itemLyricsId(r2)     // Catch: java.lang.Throwable -> L255 java.lang.Exception -> L258
            java.lang.String r2 = "itemDuration"
            int r2 = r7.getColumnIndex(r2)     // Catch: java.lang.Throwable -> L255 java.lang.Exception -> L258
            long r2 = r7.getLong(r2)     // Catch: java.lang.Throwable -> L255 java.lang.Exception -> L258
            r1.itemDuration(r2)     // Catch: java.lang.Throwable -> L255 java.lang.Exception -> L258
            java.lang.String r2 = "itemStartPosition"
            int r2 = r7.getColumnIndex(r2)     // Catch: java.lang.Throwable -> L255 java.lang.Exception -> L258
            long r2 = r7.getLong(r2)     // Catch: java.lang.Throwable -> L255 java.lang.Exception -> L258
            r1.itemStartPosition(r2)     // Catch: java.lang.Throwable -> L255 java.lang.Exception -> L258
            java.lang.String r2 = "itemEndPosition"
            int r2 = r7.getColumnIndex(r2)     // Catch: java.lang.Throwable -> L255 java.lang.Exception -> L258
            long r2 = r7.getLong(r2)     // Catch: java.lang.Throwable -> L255 java.lang.Exception -> L258
            r1.itemEndPosition(r2)     // Catch: java.lang.Throwable -> L255 java.lang.Exception -> L258
            java.lang.String r2 = "eventType"
            int r2 = r7.getColumnIndex(r2)     // Catch: java.lang.Throwable -> L255 java.lang.Exception -> L258
            int r2 = r7.getInt(r2)     // Catch: java.lang.Throwable -> L255 java.lang.Exception -> L258
            r1.eventType(r2)     // Catch: java.lang.Throwable -> L255 java.lang.Exception -> L258
            java.lang.String r2 = "eventEndReasonType"
            int r2 = r7.getColumnIndex(r2)     // Catch: java.lang.Throwable -> L255 java.lang.Exception -> L258
            int r2 = r7.getInt(r2)     // Catch: java.lang.Throwable -> L255 java.lang.Exception -> L258
            r1.eventEndReasonType(r2)     // Catch: java.lang.Throwable -> L255 java.lang.Exception -> L258
            java.lang.String r2 = "eventReasonHintType"
            int r2 = r7.getColumnIndex(r2)     // Catch: java.lang.Throwable -> L255 java.lang.Exception -> L258
            int r2 = r7.getInt(r2)     // Catch: java.lang.Throwable -> L255 java.lang.Exception -> L258
            r1.eventReasonHintType(r2)     // Catch: java.lang.Throwable -> L255 java.lang.Exception -> L258
            java.lang.String r2 = "offline"
            int r2 = r7.getColumnIndex(r2)     // Catch: java.lang.Throwable -> L255 java.lang.Exception -> L258
            int r2 = r7.getInt(r2)     // Catch: java.lang.Throwable -> L255 java.lang.Exception -> L258
            r3 = 0
            r4 = 1
            if (r2 <= 0) goto L140
            r2 = r4
            goto L141
        L140:
            r2 = r3
        L141:
            r1.offline(r2)     // Catch: java.lang.Throwable -> L255 java.lang.Exception -> L258
            java.lang.String r2 = "subscriptionEnabled"
            int r2 = r7.getColumnIndex(r2)     // Catch: java.lang.Throwable -> L255 java.lang.Exception -> L258
            int r2 = r7.getInt(r2)     // Catch: java.lang.Throwable -> L255 java.lang.Exception -> L258
            if (r2 <= 0) goto L152
            r2 = r4
            goto L153
        L152:
            r2 = r3
        L153:
            r1.subscriptionEnabled(r2)     // Catch: java.lang.Throwable -> L255 java.lang.Exception -> L258
            java.lang.String r2 = "featureName"
            int r2 = r7.getColumnIndex(r2)     // Catch: java.lang.Throwable -> L255 java.lang.Exception -> L258
            java.lang.String r2 = r7.getString(r2)     // Catch: java.lang.Throwable -> L255 java.lang.Exception -> L258
            r1.featureName(r2)     // Catch: java.lang.Throwable -> L255 java.lang.Exception -> L258
            java.lang.String r2 = "storeFrontId"
            int r2 = r7.getColumnIndex(r2)     // Catch: java.lang.Throwable -> L255 java.lang.Exception -> L258
            java.lang.String r2 = r7.getString(r2)     // Catch: java.lang.Throwable -> L255 java.lang.Exception -> L258
            r1.storeFrontId(r2)     // Catch: java.lang.Throwable -> L255 java.lang.Exception -> L258
            java.lang.String r2 = "persistentId"
            int r2 = r7.getColumnIndex(r2)     // Catch: java.lang.Throwable -> L255 java.lang.Exception -> L258
            long r5 = r7.getLong(r2)     // Catch: java.lang.Throwable -> L255 java.lang.Exception -> L258
            r1.persistentId(r5)     // Catch: java.lang.Throwable -> L255 java.lang.Exception -> L258
            java.lang.String r2 = "timestamp"
            int r2 = r7.getColumnIndex(r2)     // Catch: java.lang.Throwable -> L255 java.lang.Exception -> L258
            long r5 = r7.getLong(r2)     // Catch: java.lang.Throwable -> L255 java.lang.Exception -> L258
            r1.timestamp(r5)     // Catch: java.lang.Throwable -> L255 java.lang.Exception -> L258
            java.lang.String r2 = "timeZoneOffset"
            int r2 = r7.getColumnIndex(r2)     // Catch: java.lang.Throwable -> L255 java.lang.Exception -> L258
            int r2 = r7.getInt(r2)     // Catch: java.lang.Throwable -> L255 java.lang.Exception -> L258
            r1.timeZoneOffset(r2)     // Catch: java.lang.Throwable -> L255 java.lang.Exception -> L258
            java.lang.String r2 = "privateEnabled"
            int r2 = r7.getColumnIndex(r2)     // Catch: java.lang.Throwable -> L255 java.lang.Exception -> L258
            int r2 = r7.getInt(r2)     // Catch: java.lang.Throwable -> L255 java.lang.Exception -> L258
            if (r2 <= 0) goto L1a5
            r2 = r4
            goto L1a6
        L1a5:
            r2 = r3
        L1a6:
            r1.privateEnabled(r2)     // Catch: java.lang.Throwable -> L255 java.lang.Exception -> L258
            java.lang.String r2 = "recommendationId"
            int r2 = r7.getColumnIndex(r2)     // Catch: java.lang.Throwable -> L255 java.lang.Exception -> L258
            java.lang.String r2 = r7.getString(r2)     // Catch: java.lang.Throwable -> L255 java.lang.Exception -> L258
            r1.recommendationId(r2)     // Catch: java.lang.Throwable -> L255 java.lang.Exception -> L258
            java.lang.String r2 = "timedMetadata"
            int r2 = r7.getColumnIndex(r2)     // Catch: java.lang.Throwable -> L255 java.lang.Exception -> L258
            byte[] r2 = r7.getBlob(r2)     // Catch: java.lang.Throwable -> L255 java.lang.Exception -> L258
            r1.timeMetadata(r2)     // Catch: java.lang.Throwable -> L255 java.lang.Exception -> L258
            java.lang.String r2 = "displayType"
            int r2 = r7.getColumnIndex(r2)     // Catch: java.lang.Throwable -> L255 java.lang.Exception -> L258
            long r5 = r7.getLong(r2)     // Catch: java.lang.Throwable -> L255 java.lang.Exception -> L258
            r1.displayType(r5)     // Catch: java.lang.Throwable -> L255 java.lang.Exception -> L258
            java.lang.String r2 = "lyricsLanguage"
            int r2 = r7.getColumnIndex(r2)     // Catch: java.lang.Throwable -> L255 java.lang.Exception -> L258
            java.lang.String r2 = r7.getString(r2)     // Catch: java.lang.Throwable -> L255 java.lang.Exception -> L258
            r1.lyricsLanguage(r2)     // Catch: java.lang.Throwable -> L255 java.lang.Exception -> L258
            java.lang.String r2 = "audioVariantIndex"
            int r2 = r7.getColumnIndex(r2)     // Catch: java.lang.Throwable -> L255 java.lang.Exception -> L258
            int r2 = r7.getInt(r2)     // Catch: java.lang.Throwable -> L255 java.lang.Exception -> L258
            r1.audioVariantIndex(r2)     // Catch: java.lang.Throwable -> L255 java.lang.Exception -> L258
            java.lang.String r2 = "reportingAdamId"
            int r2 = r7.getColumnIndex(r2)     // Catch: java.lang.Throwable -> L255 java.lang.Exception -> L258
            long r5 = r7.getLong(r2)     // Catch: java.lang.Throwable -> L255 java.lang.Exception -> L258
            r1.reportingAdamId(r5)     // Catch: java.lang.Throwable -> L255 java.lang.Exception -> L258
            java.lang.String r2 = "userPreferenceLyricsSyllable"
            int r2 = r7.getColumnIndex(r2)     // Catch: java.lang.Throwable -> L255 java.lang.Exception -> L258
            int r2 = r7.getInt(r2)     // Catch: java.lang.Throwable -> L255 java.lang.Exception -> L258
            r1.userPreferenceLyricsSyllable(r2)     // Catch: java.lang.Throwable -> L255 java.lang.Exception -> L258
            java.lang.String r2 = "displayTransliteration"
            int r2 = r7.getColumnIndex(r2)     // Catch: java.lang.Throwable -> L255 java.lang.Exception -> L258
            int r2 = r7.getInt(r2)     // Catch: java.lang.Throwable -> L255 java.lang.Exception -> L258
            if (r2 <= 0) goto L212
            r2 = r4
            goto L213
        L212:
            r2 = r3
        L213:
            r1.displayTransliteration(r2)     // Catch: java.lang.Throwable -> L255 java.lang.Exception -> L258
            java.lang.String r2 = "displayTranslation"
            int r2 = r7.getColumnIndex(r2)     // Catch: java.lang.Throwable -> L255 java.lang.Exception -> L258
            int r2 = r7.getInt(r2)     // Catch: java.lang.Throwable -> L255 java.lang.Exception -> L258
            if (r2 <= 0) goto L224
            r2 = r4
            goto L225
        L224:
            r2 = r3
        L225:
            r1.displayTranslation(r2)     // Catch: java.lang.Throwable -> L255 java.lang.Exception -> L258
            java.lang.String r2 = "attenuationAvailable"
            int r2 = r7.getColumnIndex(r2)     // Catch: java.lang.Throwable -> L255 java.lang.Exception -> L258
            int r2 = r7.getInt(r2)     // Catch: java.lang.Throwable -> L255 java.lang.Exception -> L258
            r1.attenuationAvailable(r2)     // Catch: java.lang.Throwable -> L255 java.lang.Exception -> L258
            java.lang.String r2 = "vocalAttenuationDurationMs"
            int r2 = r7.getColumnIndex(r2)     // Catch: java.lang.Throwable -> L255 java.lang.Exception -> L258
            int r2 = r7.getInt(r2)     // Catch: java.lang.Throwable -> L255 java.lang.Exception -> L258
            r1.vocalAttenuationDurationMs(r2)     // Catch: java.lang.Throwable -> L255 java.lang.Exception -> L258
            java.lang.String r2 = "universalId"
            int r2 = r7.getColumnIndex(r2)     // Catch: java.lang.Throwable -> L255 java.lang.Exception -> L258
            byte[] r2 = r7.getBlob(r2)     // Catch: java.lang.Throwable -> L255 java.lang.Exception -> L258
            if (r2 == 0) goto L25b
            java.util.UUID r2 = uuidFromByteArray(r2)     // Catch: java.lang.Throwable -> L255 java.lang.Exception -> L258
            r1.universalId = r2     // Catch: java.lang.Throwable -> L255 java.lang.Exception -> L258
            goto L25b
        L255:
            r0 = move-exception
            goto L32f
        L258:
            r1 = move-exception
            goto L322
        L25b:
            java.lang.String r2 = "trackInfo"
            int r2 = r7.getColumnIndex(r2)     // Catch: java.lang.Throwable -> L255 java.lang.Exception -> L258
            byte[] r2 = r7.getBlob(r2)     // Catch: java.lang.Throwable -> L255 java.lang.Exception -> L258
            if (r2 == 0) goto L27a
            java.io.ObjectInputStream r5 = new java.io.ObjectInputStream     // Catch: java.lang.Throwable -> L255 java.lang.Exception -> L258
            java.io.ByteArrayInputStream r6 = new java.io.ByteArrayInputStream     // Catch: java.lang.Throwable -> L255 java.lang.Exception -> L258
            r6.<init>(r2)     // Catch: java.lang.Throwable -> L255 java.lang.Exception -> L258
            r5.<init>(r6)     // Catch: java.lang.Throwable -> L255 java.lang.Exception -> L258
            java.lang.Object r2 = r5.readObject()     // Catch: java.lang.Throwable -> L255 java.lang.Exception -> L258
            java.util.Map r2 = (java.util.Map) r2     // Catch: java.lang.Throwable -> L255 java.lang.Exception -> L258
            r1.trackInfo(r2)     // Catch: java.lang.Throwable -> L255 java.lang.Exception -> L258
        L27a:
            java.lang.String r2 = "clientAppPackageName"
            int r2 = r7.getColumnIndex(r2)     // Catch: java.lang.Throwable -> L255 java.lang.Exception -> L258
            java.lang.String r2 = r7.getString(r2)     // Catch: java.lang.Throwable -> L255 java.lang.Exception -> L258
            r1.clientAppPackageName(r2)     // Catch: java.lang.Throwable -> L255 java.lang.Exception -> L258
            java.lang.String r2 = "clientAppVersion"
            int r2 = r7.getColumnIndex(r2)     // Catch: java.lang.Throwable -> L255 java.lang.Exception -> L258
            java.lang.String r2 = r7.getString(r2)     // Catch: java.lang.Throwable -> L255 java.lang.Exception -> L258
            r1.clientAppVersion(r2)     // Catch: java.lang.Throwable -> L255 java.lang.Exception -> L258
            java.lang.String r2 = "playMode"
            int r2 = r7.getColumnIndex(r2)     // Catch: java.lang.Throwable -> L255 java.lang.Exception -> L258
            byte[] r2 = r7.getBlob(r2)     // Catch: java.lang.Throwable -> L255 java.lang.Exception -> L258
            if (r2 == 0) goto L2b2
            java.io.ObjectInputStream r5 = new java.io.ObjectInputStream     // Catch: java.lang.Throwable -> L255 java.lang.Exception -> L258
            java.io.ByteArrayInputStream r6 = new java.io.ByteArrayInputStream     // Catch: java.lang.Throwable -> L255 java.lang.Exception -> L258
            r6.<init>(r2)     // Catch: java.lang.Throwable -> L255 java.lang.Exception -> L258
            r5.<init>(r6)     // Catch: java.lang.Throwable -> L255 java.lang.Exception -> L258
            java.lang.Object r2 = r5.readObject()     // Catch: java.lang.Throwable -> L255 java.lang.Exception -> L258
            java.util.Map r2 = (java.util.Map) r2     // Catch: java.lang.Throwable -> L255 java.lang.Exception -> L258
            r1.playMode = r2     // Catch: java.lang.Throwable -> L255 java.lang.Exception -> L258
        L2b2:
            java.lang.String r2 = "audioQualityProvided"
            int r2 = r7.getColumnIndex(r2)     // Catch: java.lang.Throwable -> L255 java.lang.Exception -> L258
            byte[] r2 = r7.getBlob(r2)     // Catch: java.lang.Throwable -> L255 java.lang.Exception -> L258
            if (r2 == 0) goto L2d0
            java.io.ObjectInputStream r5 = new java.io.ObjectInputStream     // Catch: java.lang.Throwable -> L255 java.lang.Exception -> L258
            java.io.ByteArrayInputStream r6 = new java.io.ByteArrayInputStream     // Catch: java.lang.Throwable -> L255 java.lang.Exception -> L258
            r6.<init>(r2)     // Catch: java.lang.Throwable -> L255 java.lang.Exception -> L258
            r5.<init>(r6)     // Catch: java.lang.Throwable -> L255 java.lang.Exception -> L258
            java.lang.Object r5 = r5.readObject()     // Catch: java.lang.Throwable -> L255 java.lang.Exception -> L258
            java.util.Map r5 = (java.util.Map) r5     // Catch: java.lang.Throwable -> L255 java.lang.Exception -> L258
            r1.audioQualityProvided = r5     // Catch: java.lang.Throwable -> L255 java.lang.Exception -> L258
        L2d0:
            java.lang.String r5 = "audioQualityTargeted"
            int r5 = r7.getColumnIndex(r5)     // Catch: java.lang.Throwable -> L255 java.lang.Exception -> L258
            byte[] r5 = r7.getBlob(r5)     // Catch: java.lang.Throwable -> L255 java.lang.Exception -> L258
            if (r2 == 0) goto L2ee
            java.io.ObjectInputStream r2 = new java.io.ObjectInputStream     // Catch: java.lang.Throwable -> L255 java.lang.Exception -> L258
            java.io.ByteArrayInputStream r6 = new java.io.ByteArrayInputStream     // Catch: java.lang.Throwable -> L255 java.lang.Exception -> L258
            r6.<init>(r5)     // Catch: java.lang.Throwable -> L255 java.lang.Exception -> L258
            r2.<init>(r6)     // Catch: java.lang.Throwable -> L255 java.lang.Exception -> L258
            java.lang.Object r2 = r2.readObject()     // Catch: java.lang.Throwable -> L255 java.lang.Exception -> L258
            java.util.Map r2 = (java.util.Map) r2     // Catch: java.lang.Throwable -> L255 java.lang.Exception -> L258
            r1.audioQualityTargeted = r2     // Catch: java.lang.Throwable -> L255 java.lang.Exception -> L258
        L2ee:
            java.lang.String r2 = "debug"
            int r2 = r7.getColumnIndex(r2)     // Catch: java.lang.Throwable -> L255 java.lang.Exception -> L258
            java.lang.String r2 = r7.getString(r2)     // Catch: java.lang.Throwable -> L255 java.lang.Exception -> L258
            r1.debugInformation(r2)     // Catch: java.lang.Throwable -> L255 java.lang.Exception -> L258
            java.lang.String r2 = "isCollaborative"
            int r2 = r7.getColumnIndex(r2)     // Catch: java.lang.Throwable -> L255 java.lang.Exception -> L258
            int r2 = r7.getInt(r2)     // Catch: java.lang.Throwable -> L255 java.lang.Exception -> L258
            if (r2 <= 0) goto L308
            r3 = r4
        L308:
            r1.isCollaborative(r3)     // Catch: java.lang.Throwable -> L255 java.lang.Exception -> L258
            com.apple.android.music.playback.reporting.PlayActivityEvent r1 = r1.build()     // Catch: java.lang.Throwable -> L255 java.lang.Exception -> L258
            r0.add(r1)     // Catch: java.lang.Throwable -> L255 java.lang.Exception -> L258
            boolean r1 = r7.moveToNext()     // Catch: java.lang.Throwable -> L255 java.lang.Exception -> L258
            if (r1 != 0) goto L1a
        L318:
            boolean r1 = r7.isClosed()
            if (r1 != 0) goto L32e
            r7.close()
            return r0
        L322:
            r1.toString()     // Catch: java.lang.Throwable -> L255
            boolean r1 = r7.isClosed()
            if (r1 != 0) goto L32e
            r7.close()
        L32e:
            return r0
        L32f:
            boolean r1 = r7.isClosed()
            if (r1 != 0) goto L338
            r7.close()
        L338:
            throw r0
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(android.database.sqlite.SQLiteDatabase r1) {
            r0 = this;
            java.lang.String r0 = "CREATE TABLE IF NOT EXISTS pafevents (_id INTEGER PRIMARY KEY, containerType INTEGER NOT NULL, containerAdamId INTEGER NOT NULL, containerCloudAlbumId TEXT, playlistCloudId INTEGER NOT NULL, universalLibraryId TEXT, playlistGlobalId TEXT, playlistVersionHash TEXT, stationId TEXT, stationHash TEXT, itemType INTEGER NOT NULL, itemMediaType INTEGER NOT NULL, itemCloudId INTEGER NOT NULL, itemPurchaseId INTEGER NOT NULL, itemSubscriptionId INTEGER NOT NULL, itemLyricsId TEXT, itemDuration INTEGER NOT NULL, itemStartPosition INTEGER NOT NULL, itemEndPosition INTEGER NOT NULL, eventType INTEGER NOT NULL, eventEndReasonType INTEGER NOT NULL, eventReasonHintType INTEGER NOT NULL, offline INTEGER NOT NULL, subscriptionEnabled INTEGER NOT NULL, featureName TEXT, storeFrontId TEXT, persistentId INTEGER NOT NULL, universalId BLOB, timestamp INTEGER NOT NULL, timeZoneOffset INTEGER NOT NULL, privateEnabled INTEGER NOT NULL, recommendationId TEXT, timedMetadata BLOB, trackInfo BLOB, clientAppPackageName TEXT, clientAppVersion TEXT, displayType TEXT, lyricsLanguage TEXT, audioVariantIndex TEXT, playMode TEXT, audioQualityProvided TEXT, audioQualityTargeted TEXT, reportingAdamId INTEGER, debug TEXT, userPreferenceLyricsSyllable INTEGER, displayTransliteration INTEGER, displayTranslation INTEGER, attenuationAvailable INTEGER, vocalAttenuationDurationMs INTEGER, isCollaborative INTEGER );"
            r1.execSQL(r0)
            return
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(android.database.sqlite.SQLiteDatabase r1, int r2, int r3) {
            r0 = this;
            if (r2 < r3) goto L3
            goto L27
        L3:
            r1.beginTransaction()     // Catch: java.lang.Throwable -> Le android.database.SQLException -> L10
        L6:
            int r2 = r2 + 1
            if (r2 > r3) goto L12
            r0.upgradeColumns(r1, r2)     // Catch: java.lang.Throwable -> Le android.database.SQLException -> L10
            goto L6
        Le:
            r0 = move-exception
            goto L28
        L10:
            r2 = move-exception
            goto L19
        L12:
            r1.setTransactionSuccessful()     // Catch: java.lang.Throwable -> Le android.database.SQLException -> L10
            r1.endTransaction()
            return
        L19:
            r2.toString()     // Catch: java.lang.Throwable -> Le
            r1.endTransaction()
            java.lang.String r2 = "DROP TABLE IF EXISTS pafevents"
            r1.execSQL(r2)
            r0.onCreate(r1)
        L27:
            return
        L28:
            r1.endTransaction()
            throw r0
    }

    public void recordEvent(com.apple.android.music.playback.reporting.PlayActivityEvent r6) throws java.lang.IllegalStateException {
            r5 = this;
            android.database.sqlite.SQLiteDatabase r5 = r5.getWritableDatabase()
            android.content.ContentValues r0 = new android.content.ContentValues     // Catch: java.lang.Exception -> L249
            r0.<init>()     // Catch: java.lang.Exception -> L249
            java.lang.String r1 = "containerType"
            int r2 = r6.containerType     // Catch: java.lang.Exception -> L249
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch: java.lang.Exception -> L249
            r0.put(r1, r2)     // Catch: java.lang.Exception -> L249
            java.lang.String r1 = "containerAdamId"
            long r2 = r6.containerAdamId     // Catch: java.lang.Exception -> L249
            java.lang.Long r2 = java.lang.Long.valueOf(r2)     // Catch: java.lang.Exception -> L249
            r0.put(r1, r2)     // Catch: java.lang.Exception -> L249
            java.lang.String r1 = "containerCloudAlbumId"
            java.lang.String r2 = r6.containerCloudAlbumId     // Catch: java.lang.Exception -> L249
            r0.put(r1, r2)     // Catch: java.lang.Exception -> L249
            java.lang.String r1 = "playlistCloudId"
            long r2 = r6.playlistCloudId     // Catch: java.lang.Exception -> L249
            java.lang.Long r2 = java.lang.Long.valueOf(r2)     // Catch: java.lang.Exception -> L249
            r0.put(r1, r2)     // Catch: java.lang.Exception -> L249
            java.lang.String r1 = "universalLibraryId"
            java.lang.String r2 = r6.playlistCloudLibraryUniversalId     // Catch: java.lang.Exception -> L249
            r0.put(r1, r2)     // Catch: java.lang.Exception -> L249
            java.lang.String r1 = "playlistGlobalId"
            java.lang.String r2 = r6.playlistGlobalId     // Catch: java.lang.Exception -> L249
            r0.put(r1, r2)     // Catch: java.lang.Exception -> L249
            java.lang.String r1 = "playlistVersionHash"
            java.lang.String r2 = r6.playlistVersionHash     // Catch: java.lang.Exception -> L249
            r0.put(r1, r2)     // Catch: java.lang.Exception -> L249
            java.lang.String r1 = "stationId"
            java.lang.String r2 = r6.stationId     // Catch: java.lang.Exception -> L249
            r0.put(r1, r2)     // Catch: java.lang.Exception -> L249
            java.lang.String r1 = "stationHash"
            java.lang.String r2 = r6.stationHash     // Catch: java.lang.Exception -> L249
            r0.put(r1, r2)     // Catch: java.lang.Exception -> L249
            java.lang.String r1 = "itemType"
            int r2 = r6.itemType     // Catch: java.lang.Exception -> L249
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch: java.lang.Exception -> L249
            r0.put(r1, r2)     // Catch: java.lang.Exception -> L249
            java.lang.String r1 = "itemMediaType"
            int r2 = r6.itemMediaType     // Catch: java.lang.Exception -> L249
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch: java.lang.Exception -> L249
            r0.put(r1, r2)     // Catch: java.lang.Exception -> L249
            java.lang.String r1 = "itemCloudId"
            long r2 = r6.itemCloudId     // Catch: java.lang.Exception -> L249
            java.lang.Long r2 = java.lang.Long.valueOf(r2)     // Catch: java.lang.Exception -> L249
            r0.put(r1, r2)     // Catch: java.lang.Exception -> L249
            java.lang.String r1 = "itemPurchaseId"
            long r2 = r6.itemPurchaseId     // Catch: java.lang.Exception -> L249
            java.lang.Long r2 = java.lang.Long.valueOf(r2)     // Catch: java.lang.Exception -> L249
            r0.put(r1, r2)     // Catch: java.lang.Exception -> L249
            java.lang.String r1 = "itemSubscriptionId"
            long r2 = r6.itemSubscriptionId     // Catch: java.lang.Exception -> L249
            java.lang.Long r2 = java.lang.Long.valueOf(r2)     // Catch: java.lang.Exception -> L249
            r0.put(r1, r2)     // Catch: java.lang.Exception -> L249
            java.lang.String r1 = "itemLyricsId"
            java.lang.String r2 = r6.itemLyricsId     // Catch: java.lang.Exception -> L249
            r0.put(r1, r2)     // Catch: java.lang.Exception -> L249
            java.lang.String r1 = "itemDuration"
            long r2 = r6.itemDuration     // Catch: java.lang.Exception -> L249
            java.lang.Long r2 = java.lang.Long.valueOf(r2)     // Catch: java.lang.Exception -> L249
            r0.put(r1, r2)     // Catch: java.lang.Exception -> L249
            java.lang.String r1 = "itemStartPosition"
            long r2 = r6.itemStartPosition     // Catch: java.lang.Exception -> L249
            java.lang.Long r2 = java.lang.Long.valueOf(r2)     // Catch: java.lang.Exception -> L249
            r0.put(r1, r2)     // Catch: java.lang.Exception -> L249
            java.lang.String r1 = "itemEndPosition"
            long r2 = r6.itemEndPosition     // Catch: java.lang.Exception -> L249
            java.lang.Long r2 = java.lang.Long.valueOf(r2)     // Catch: java.lang.Exception -> L249
            r0.put(r1, r2)     // Catch: java.lang.Exception -> L249
            java.lang.String r1 = "eventType"
            int r2 = r6.eventType     // Catch: java.lang.Exception -> L249
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch: java.lang.Exception -> L249
            r0.put(r1, r2)     // Catch: java.lang.Exception -> L249
            java.lang.String r1 = "eventEndReasonType"
            int r2 = r6.eventEndReasonType     // Catch: java.lang.Exception -> L249
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch: java.lang.Exception -> L249
            r0.put(r1, r2)     // Catch: java.lang.Exception -> L249
            java.lang.String r1 = "eventReasonHintType"
            int r2 = r6.eventReasonHintType     // Catch: java.lang.Exception -> L249
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch: java.lang.Exception -> L249
            r0.put(r1, r2)     // Catch: java.lang.Exception -> L249
            java.lang.String r1 = "offline"
            boolean r2 = r6.offline     // Catch: java.lang.Exception -> L249
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)     // Catch: java.lang.Exception -> L249
            r0.put(r1, r2)     // Catch: java.lang.Exception -> L249
            java.lang.String r1 = "subscriptionEnabled"
            boolean r2 = r6.subscriptionEnabled     // Catch: java.lang.Exception -> L249
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)     // Catch: java.lang.Exception -> L249
            r0.put(r1, r2)     // Catch: java.lang.Exception -> L249
            java.lang.String r1 = "featureName"
            java.lang.String r2 = r6.featureName     // Catch: java.lang.Exception -> L249
            r0.put(r1, r2)     // Catch: java.lang.Exception -> L249
            java.lang.String r1 = "storeFrontId"
            java.lang.String r2 = r6.storeFrontId     // Catch: java.lang.Exception -> L249
            r0.put(r1, r2)     // Catch: java.lang.Exception -> L249
            java.lang.String r1 = "persistentId"
            long r2 = r6.persistentId     // Catch: java.lang.Exception -> L249
            java.lang.Long r2 = java.lang.Long.valueOf(r2)     // Catch: java.lang.Exception -> L249
            r0.put(r1, r2)     // Catch: java.lang.Exception -> L249
            java.lang.String r1 = "timestamp"
            long r2 = r6.timestamp     // Catch: java.lang.Exception -> L249
            java.lang.Long r2 = java.lang.Long.valueOf(r2)     // Catch: java.lang.Exception -> L249
            r0.put(r1, r2)     // Catch: java.lang.Exception -> L249
            java.lang.String r1 = "timeZoneOffset"
            int r2 = r6.timeZoneOffset     // Catch: java.lang.Exception -> L249
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch: java.lang.Exception -> L249
            r0.put(r1, r2)     // Catch: java.lang.Exception -> L249
            java.lang.String r1 = "privateEnabled"
            boolean r2 = r6.privateEnabled     // Catch: java.lang.Exception -> L249
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)     // Catch: java.lang.Exception -> L249
            r0.put(r1, r2)     // Catch: java.lang.Exception -> L249
            java.lang.String r1 = "recommendationId"
            java.lang.String r2 = r6.recommendationId     // Catch: java.lang.Exception -> L249
            r0.put(r1, r2)     // Catch: java.lang.Exception -> L249
            java.lang.String r1 = "timedMetadata"
            byte[] r2 = r6.timedMetadata     // Catch: java.lang.Exception -> L249
            r0.put(r1, r2)     // Catch: java.lang.Exception -> L249
            java.lang.String r1 = "displayType"
            long r2 = r6.displayType     // Catch: java.lang.Exception -> L249
            java.lang.Long r2 = java.lang.Long.valueOf(r2)     // Catch: java.lang.Exception -> L249
            r0.put(r1, r2)     // Catch: java.lang.Exception -> L249
            java.lang.String r1 = "lyricsLanguage"
            java.lang.String r2 = r6.lyricsLanguage     // Catch: java.lang.Exception -> L249
            r0.put(r1, r2)     // Catch: java.lang.Exception -> L249
            java.lang.String r1 = "audioVariantIndex"
            int r2 = r6.audioVariantIndex     // Catch: java.lang.Exception -> L249
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch: java.lang.Exception -> L249
            r0.put(r1, r2)     // Catch: java.lang.Exception -> L249
            java.lang.String r1 = "reportingAdamId"
            long r2 = r6.reportingAdamId     // Catch: java.lang.Exception -> L249
            java.lang.Long r2 = java.lang.Long.valueOf(r2)     // Catch: java.lang.Exception -> L249
            r0.put(r1, r2)     // Catch: java.lang.Exception -> L249
            java.lang.String r1 = "userPreferenceLyricsSyllable"
            int r2 = r6.userPreferenceLyricsSyllable     // Catch: java.lang.Exception -> L249
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch: java.lang.Exception -> L249
            r0.put(r1, r2)     // Catch: java.lang.Exception -> L249
            java.lang.String r1 = "displayTransliteration"
            boolean r2 = r6.displayTransliteration     // Catch: java.lang.Exception -> L249
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)     // Catch: java.lang.Exception -> L249
            r0.put(r1, r2)     // Catch: java.lang.Exception -> L249
            java.lang.String r1 = "displayTranslation"
            boolean r2 = r6.displayTranslation     // Catch: java.lang.Exception -> L249
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)     // Catch: java.lang.Exception -> L249
            r0.put(r1, r2)     // Catch: java.lang.Exception -> L249
            java.lang.String r1 = "attenuationAvailable"
            int r2 = r6.attenuationAvailable     // Catch: java.lang.Exception -> L249
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch: java.lang.Exception -> L249
            r0.put(r1, r2)     // Catch: java.lang.Exception -> L249
            java.lang.String r1 = "vocalAttenuationDurationMs"
            int r2 = r6.vocalAttenuationDurationMs     // Catch: java.lang.Exception -> L249
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch: java.lang.Exception -> L249
            r0.put(r1, r2)     // Catch: java.lang.Exception -> L249
            java.util.UUID r1 = r6.universalId     // Catch: java.lang.Exception -> L249
            java.lang.String r2 = "universalId"
            if (r1 != 0) goto L19b
            r0.putNull(r2)     // Catch: java.lang.Exception -> L249
            goto L1a2
        L19b:
            byte[] r1 = uuidToByteArray(r1)     // Catch: java.lang.Exception -> L249
            r0.put(r2, r1)     // Catch: java.lang.Exception -> L249
        L1a2:
            java.util.Map<?, ?> r1 = r6.trackInfo     // Catch: java.lang.Exception -> L249
            java.lang.String r2 = "trackInfo"
            if (r1 != 0) goto L1ac
            r0.putNull(r2)     // Catch: java.lang.Exception -> L249
            goto L1c2
        L1ac:
            java.io.ByteArrayOutputStream r1 = new java.io.ByteArrayOutputStream     // Catch: java.lang.Exception -> L249
            r1.<init>()     // Catch: java.lang.Exception -> L249
            java.io.ObjectOutputStream r3 = new java.io.ObjectOutputStream     // Catch: java.lang.Exception -> L249
            r3.<init>(r1)     // Catch: java.lang.Exception -> L249
            java.util.Map<?, ?> r4 = r6.trackInfo     // Catch: java.lang.Exception -> L249
            r3.writeObject(r4)     // Catch: java.lang.Exception -> L249
            byte[] r1 = r1.toByteArray()     // Catch: java.lang.Exception -> L249
            r0.put(r2, r1)     // Catch: java.lang.Exception -> L249
        L1c2:
            java.lang.String r1 = "clientAppPackageName"
            java.lang.String r2 = r6.clientAppPackageName     // Catch: java.lang.Exception -> L249
            r0.put(r1, r2)     // Catch: java.lang.Exception -> L249
            java.lang.String r1 = "clientAppVersion"
            java.lang.String r2 = r6.clientAppVersion     // Catch: java.lang.Exception -> L249
            r0.put(r1, r2)     // Catch: java.lang.Exception -> L249
            java.util.Map<java.lang.String, java.lang.Integer> r1 = r6.playMode     // Catch: java.lang.Exception -> L249
            java.lang.String r2 = "playMode"
            if (r1 != 0) goto L1da
            r0.putNull(r2)     // Catch: java.lang.Exception -> L249
            goto L1f0
        L1da:
            java.io.ByteArrayOutputStream r1 = new java.io.ByteArrayOutputStream     // Catch: java.lang.Exception -> L249
            r1.<init>()     // Catch: java.lang.Exception -> L249
            java.io.ObjectOutputStream r3 = new java.io.ObjectOutputStream     // Catch: java.lang.Exception -> L249
            r3.<init>(r1)     // Catch: java.lang.Exception -> L249
            java.util.Map<java.lang.String, java.lang.Integer> r4 = r6.playMode     // Catch: java.lang.Exception -> L249
            r3.writeObject(r4)     // Catch: java.lang.Exception -> L249
            byte[] r1 = r1.toByteArray()     // Catch: java.lang.Exception -> L249
            r0.put(r2, r1)     // Catch: java.lang.Exception -> L249
        L1f0:
            java.lang.String r1 = "debug"
            java.lang.String r2 = r6.debugInformation     // Catch: java.lang.Exception -> L249
            r0.put(r1, r2)     // Catch: java.lang.Exception -> L249
            java.util.Map<java.lang.String, java.lang.Object> r1 = r6.audioQualityProvided     // Catch: java.lang.Exception -> L249
            java.lang.String r2 = "audioQualityProvided"
            if (r1 != 0) goto L201
            r0.putNull(r2)     // Catch: java.lang.Exception -> L249
            goto L217
        L201:
            java.io.ByteArrayOutputStream r1 = new java.io.ByteArrayOutputStream     // Catch: java.lang.Exception -> L249
            r1.<init>()     // Catch: java.lang.Exception -> L249
            java.io.ObjectOutputStream r3 = new java.io.ObjectOutputStream     // Catch: java.lang.Exception -> L249
            r3.<init>(r1)     // Catch: java.lang.Exception -> L249
            java.util.Map<java.lang.String, java.lang.Object> r4 = r6.audioQualityProvided     // Catch: java.lang.Exception -> L249
            r3.writeObject(r4)     // Catch: java.lang.Exception -> L249
            byte[] r1 = r1.toByteArray()     // Catch: java.lang.Exception -> L249
            r0.put(r2, r1)     // Catch: java.lang.Exception -> L249
        L217:
            java.util.Map<java.lang.String, java.lang.Object> r1 = r6.audioQualityTargeted     // Catch: java.lang.Exception -> L249
            if (r1 != 0) goto L21f
            r0.putNull(r2)     // Catch: java.lang.Exception -> L249
            goto L237
        L21f:
            java.io.ByteArrayOutputStream r1 = new java.io.ByteArrayOutputStream     // Catch: java.lang.Exception -> L249
            r1.<init>()     // Catch: java.lang.Exception -> L249
            java.io.ObjectOutputStream r2 = new java.io.ObjectOutputStream     // Catch: java.lang.Exception -> L249
            r2.<init>(r1)     // Catch: java.lang.Exception -> L249
            java.util.Map<java.lang.String, java.lang.Object> r3 = r6.audioQualityTargeted     // Catch: java.lang.Exception -> L249
            r2.writeObject(r3)     // Catch: java.lang.Exception -> L249
            java.lang.String r2 = "audioQualityTargeted"
            byte[] r1 = r1.toByteArray()     // Catch: java.lang.Exception -> L249
            r0.put(r2, r1)     // Catch: java.lang.Exception -> L249
        L237:
            java.lang.String r1 = "isCollaborative"
            boolean r6 = r6.isCollaborative     // Catch: java.lang.Exception -> L249
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r6)     // Catch: java.lang.Exception -> L249
            r0.put(r1, r6)     // Catch: java.lang.Exception -> L249
            java.lang.String r6 = "pafevents"
            r1 = 0
            r5.insertOrThrow(r6, r1, r0)     // Catch: java.lang.Exception -> L249
            return
        L249:
            r5 = move-exception
            r5.toString()
            return
    }
}
