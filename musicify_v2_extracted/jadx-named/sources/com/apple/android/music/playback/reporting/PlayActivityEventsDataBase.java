package com.apple.android.music.playback.reporting;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.provider.BaseColumns;
import com.apple.android.music.figarometrics.events.Event;
import com.apple.android.music.playback.player.MediaPlayerContext;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class PlayActivityEventsDataBase extends SQLiteOpenHelper {
    private static final int DB_VERSION = 18;
    private static final String SQL_CREATE_EVENTS_TABLE = "CREATE TABLE IF NOT EXISTS pafevents (_id INTEGER PRIMARY KEY, containerType INTEGER NOT NULL, containerAdamId INTEGER NOT NULL, containerCloudAlbumId TEXT, playlistCloudId INTEGER NOT NULL, universalLibraryId TEXT, playlistGlobalId TEXT, playlistVersionHash TEXT, stationId TEXT, stationHash TEXT, itemType INTEGER NOT NULL, itemMediaType INTEGER NOT NULL, itemCloudId INTEGER NOT NULL, itemPurchaseId INTEGER NOT NULL, itemSubscriptionId INTEGER NOT NULL, itemLyricsId TEXT, itemDuration INTEGER NOT NULL, itemStartPosition INTEGER NOT NULL, itemEndPosition INTEGER NOT NULL, eventType INTEGER NOT NULL, eventEndReasonType INTEGER NOT NULL, eventReasonHintType INTEGER NOT NULL, offline INTEGER NOT NULL, subscriptionEnabled INTEGER NOT NULL, featureName TEXT, storeFrontId TEXT, persistentId INTEGER NOT NULL, universalId BLOB, timestamp INTEGER NOT NULL, timeZoneOffset INTEGER NOT NULL, privateEnabled INTEGER NOT NULL, recommendationId TEXT, timedMetadata BLOB, trackInfo BLOB, clientAppPackageName TEXT, clientAppVersion TEXT, displayType TEXT, lyricsLanguage TEXT, audioVariantIndex TEXT, playMode TEXT, audioQualityProvided TEXT, audioQualityTargeted TEXT, reportingAdamId INTEGER, debug TEXT, userPreferenceLyricsSyllable INTEGER, displayTransliteration INTEGER, displayTranslation INTEGER, attenuationAvailable INTEGER, vocalAttenuationDurationMs INTEGER, isCollaborative INTEGER );";
    private static final String SQL_DROP_EVENTS_TABLE = "DROP TABLE IF EXISTS pafevents";
    private static final String SQL_UNREPORTED_EVENTS_QUERY = "SELECT * FROM pafevents";
    public static final String TAG = "PlayActivityEventsDataBase";

    /* JADX INFO: compiled from: MusicApp */
    public static class EventEntry implements BaseColumns {
        private static final String COLUMN_ATTENUATION_AVAILABLE = "attenuationAvailable";
        private static final String COLUMN_AUDIO_QUALITY_PROVIDED = "audioQualityProvided";
        private static final String COLUMN_AUDIO_QUALITY_TARGETED = "audioQualityTargeted";
        private static final String COLUMN_AUDIO_VARIANT_INDEX = "audioVariantIndex";
        private static final String COLUMN_CLIENT_APP_PACAKGE_NAME = "clientAppPackageName";
        private static final String COLUMN_CLIENT_APP_VERSION = "clientAppVersion";
        private static final String COLUMN_CONTAINER_ADAM_ID = "containerAdamId";
        private static final String COLUMN_CONTAINER_CLOUD_ALBUM_ID = "containerCloudAlbumId";
        private static final String COLUMN_CONTAINER_TYPE = "containerType";
        private static final String COLUMN_DEBUG = "debug";
        private static final String COLUMN_DISPLAY_TYPE = "displayType";
        private static final String COLUMN_EVENT_END_REASON_TYPE = "eventEndReasonType";
        private static final String COLUMN_EVENT_REASON_HINT_TYPE = "eventReasonHintType";
        private static final String COLUMN_EVENT_TYPE = "eventType";
        private static final String COLUMN_FEATURENAME = "featureName";
        private static final String COLUMN_IS_COLLABORATIVE = "isCollaborative";
        private static final String COLUMN_IS_TRANSLATION_DISPLAYED = "displayTranslation";
        private static final String COLUMN_IS_TRANSLITERATION_DISPLAYED = "displayTransliteration";
        private static final String COLUMN_ITEM_CLOUD_ID = "itemCloudId";
        private static final String COLUMN_ITEM_DURATION = "itemDuration";
        private static final String COLUMN_ITEM_END_POSITION = "itemEndPosition";
        private static final String COLUMN_ITEM_LYRICS_ID = "itemLyricsId";
        private static final String COLUMN_ITEM_MEDIA_TYPE = "itemMediaType";
        private static final String COLUMN_ITEM_PURCHASE_ID = "itemPurchaseId";
        private static final String COLUMN_ITEM_START_POSITION = "itemStartPosition";
        private static final String COLUMN_ITEM_SUBSCRIPTION_ID = "itemSubscriptionId";
        private static final String COLUMN_ITEM_TYPE = "itemType";
        private static final String COLUMN_LYRICS_LANGUAGE = "lyricsLanguage";
        private static final String COLUMN_OFFLINE = "offline";
        private static final String COLUMN_PERSISTENT_ID = "persistentId";
        private static final String COLUMN_PLAYLIST_CLOUD_ID = "playlistCloudId";
        private static final String COLUMN_PLAYLIST_CLOUD_LIBRARY_UNIVERSAL_ID = "universalLibraryId";
        private static final String COLUMN_PLAYLIST_GLOBAL_ID = "playlistGlobalId";
        private static final String COLUMN_PLAYLIST_VERSION_HASH = "playlistVersionHash";
        private static final String COLUMN_PLAY_MODE = "playMode";
        private static final String COLUMN_PRIVATE_ENABLED = "privateEnabled";
        private static final String COLUMN_RECOMMENDATION_ID = "recommendationId";
        private static final String COLUMN_REPORTING_ADAM_ID = "reportingAdamId";
        private static final String COLUMN_STATION_HASH = "stationHash";
        private static final String COLUMN_STATION_ID = "stationId";
        private static final String COLUMN_STOREFRONT_ID = "storeFrontId";
        private static final String COLUMN_SUBSCRIPTION_ENABLED = "subscriptionEnabled";
        private static final String COLUMN_TIMED_METADATA = "timedMetadata";
        private static final String COLUMN_TIMESTAMP = "timestamp";
        private static final String COLUMN_TIME_ZONE_OFFSET = "timeZoneOffset";
        private static final String COLUMN_TRACK_INFO = "trackInfo";
        private static final String COLUMN_UNIVERSAL_ID = "universalId";
        private static final String COLUMN_USER_PREF_LYRICS_SYLLABLE = "userPreferenceLyricsSyllable";
        private static final String COLUMN_VOCAL_ATTENUATION_DURATION_MS = "vocalAttenuationDurationMs";
        private static final String TABLE_NAME = "pafevents";

        private EventEntry() {
        }
    }

    public PlayActivityEventsDataBase(MediaPlayerContext mediaPlayerContext) {
        super(mediaPlayerContext.getApplicationContext(), mediaPlayerContext.getPlayActivityDatabaseName(), (SQLiteDatabase.CursorFactory) null, 18);
    }

    private void runMigration17OrThrow(SQLiteDatabase sQLiteDatabase) throws SQLException {
        int i10;
        try {
            sQLiteDatabase.execSQL("ALTER TABLE pafevents ADD COLUMN \"universalLibraryId\" TEXT");
            i10 = 0;
        } catch (SQLException e10) {
            e10.getMessage();
            i10 = 1;
        }
        try {
            sQLiteDatabase.execSQL("ALTER TABLE pafevents ADD COLUMN \"isCollaborative\" INTEGER;");
        } catch (SQLException e11) {
            e11.getMessage();
            i10++;
        }
        if (i10 > 1) {
            throw new SQLException("could not upgrade columns for version 17");
        }
    }

    private void upgradeColumns(SQLiteDatabase sQLiteDatabase, int i10) throws SQLException {
        if (i10 == 10) {
            sQLiteDatabase.execSQL("ALTER TABLE pafevents ADD COLUMN \"displayType\" INTEGER;");
            sQLiteDatabase.execSQL("ALTER TABLE pafevents ADD COLUMN \"lyricsLanguage\" TEXT;");
            return;
        }
        if (i10 == 11) {
            sQLiteDatabase.execSQL("ALTER TABLE pafevents ADD COLUMN \"playMode\" INTEGER;");
            return;
        }
        if (i10 == 12) {
            sQLiteDatabase.execSQL("ALTER TABLE pafevents ADD COLUMN \"audioQualityProvided\" TEXT;");
            sQLiteDatabase.execSQL("ALTER TABLE pafevents ADD COLUMN \"audioQualityTargeted\" TEXT;");
            sQLiteDatabase.execSQL("ALTER TABLE pafevents ADD COLUMN \"audioVariantIndex\" TEXT;");
            sQLiteDatabase.execSQL("ALTER TABLE pafevents ADD COLUMN \"debug\" TEXT;");
            return;
        }
        if (i10 == 13) {
            sQLiteDatabase.execSQL("ALTER TABLE pafevents ADD COLUMN \"reportingAdamId\" INTEGER;");
            return;
        }
        if (i10 == 14) {
            sQLiteDatabase.execSQL("ALTER TABLE pafevents ADD COLUMN \"userPreferenceLyricsSyllable\" INTEGER;");
            return;
        }
        if (i10 == 15) {
            sQLiteDatabase.execSQL("ALTER TABLE pafevents ADD COLUMN \"attenuationAvailable\" INTEGER;");
            sQLiteDatabase.execSQL("ALTER TABLE pafevents ADD COLUMN \"vocalAttenuationDurationMs\" INTEGER;");
        } else {
            if (i10 == 16) {
                return;
            }
            if (i10 == 17) {
                runMigration17OrThrow(sQLiteDatabase);
            } else if (i10 == 18) {
                sQLiteDatabase.execSQL("ALTER TABLE pafevents ADD COLUMN \"displayTransliteration\" INTEGER;");
                sQLiteDatabase.execSQL("ALTER TABLE pafevents ADD COLUMN \"displayTranslation\" INTEGER;");
            }
        }
    }

    private static UUID uuidFromByteArray(byte[] bArr) {
        if (bArr.length != 16) {
            return null;
        }
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        return new UUID(byteBufferWrap.getLong(), byteBufferWrap.getLong());
    }

    private static byte[] uuidToByteArray(UUID uuid) {
        if (uuid == null) {
            return null;
        }
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[16]);
        byteBufferWrap.putLong(uuid.getMostSignificantBits());
        byteBufferWrap.putLong(uuid.getLeastSignificantBits());
        return byteBufferWrap.array();
    }

    public void deleteAllEvents() {
        getWritableDatabase().delete("pafevents", null, null);
    }

    public void deleteEventsWithPersistentIDs(Set<Integer> set) {
        SQLiteDatabase writableDatabase = getWritableDatabase();
        try {
            Iterator<Integer> it = set.iterator();
            while (it.hasNext()) {
                writableDatabase.delete("pafevents", "_id=?", new String[]{String.valueOf(it.next().intValue())});
            }
        } catch (Exception e10) {
            e10.toString();
        }
    }

    public List<PlayActivityEvent> getUnreportedEvents() {
        boolean zIsClosed;
        Cursor cursorRawQuery = getReadableDatabase().rawQuery(SQL_UNREPORTED_EVENTS_QUERY, null);
        ArrayList arrayList = new ArrayList(cursorRawQuery.getCount());
        try {
            try {
                if (cursorRawQuery.moveToFirst()) {
                    do {
                        PlayActivityEventBuilder playActivityEventBuilder = new PlayActivityEventBuilder();
                        playActivityEventBuilder.containerType(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("containerType")));
                        playActivityEventBuilder.containerAdamId(cursorRawQuery.getLong(cursorRawQuery.getColumnIndex("containerAdamId")));
                        playActivityEventBuilder.containerCloudAlbumId(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("containerCloudAlbumId")));
                        playActivityEventBuilder.playlistCloudId(cursorRawQuery.getLong(cursorRawQuery.getColumnIndex("playlistCloudId")));
                        playActivityEventBuilder.cloudLibraryUniversalId(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("universalLibraryId")));
                        playActivityEventBuilder.playlistGlobalId(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("playlistGlobalId")));
                        playActivityEventBuilder.playlistVersionHash(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("playlistVersionHash")));
                        playActivityEventBuilder.stationId(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("stationId")));
                        playActivityEventBuilder.stationHash(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("stationHash")));
                        playActivityEventBuilder.itemType(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("itemType")));
                        playActivityEventBuilder.itemMediaType(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("itemMediaType")));
                        playActivityEventBuilder.itemCloudId(cursorRawQuery.getLong(cursorRawQuery.getColumnIndex("itemCloudId")));
                        playActivityEventBuilder.itemPurchaseId(cursorRawQuery.getLong(cursorRawQuery.getColumnIndex("itemPurchaseId")));
                        playActivityEventBuilder.itemSubscriptionId(cursorRawQuery.getLong(cursorRawQuery.getColumnIndex("itemSubscriptionId")));
                        playActivityEventBuilder.itemLyricsId(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("itemLyricsId")));
                        playActivityEventBuilder.itemDuration(cursorRawQuery.getLong(cursorRawQuery.getColumnIndex("itemDuration")));
                        playActivityEventBuilder.itemStartPosition(cursorRawQuery.getLong(cursorRawQuery.getColumnIndex("itemStartPosition")));
                        playActivityEventBuilder.itemEndPosition(cursorRawQuery.getLong(cursorRawQuery.getColumnIndex("itemEndPosition")));
                        playActivityEventBuilder.eventType(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex(Event.EVENT_TYPE)));
                        playActivityEventBuilder.eventEndReasonType(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("eventEndReasonType")));
                        playActivityEventBuilder.eventReasonHintType(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("eventReasonHintType")));
                        playActivityEventBuilder.offline(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("offline")) > 0);
                        playActivityEventBuilder.subscriptionEnabled(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("subscriptionEnabled")) > 0);
                        playActivityEventBuilder.featureName(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("featureName")));
                        playActivityEventBuilder.storeFrontId(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("storeFrontId")));
                        playActivityEventBuilder.persistentId(cursorRawQuery.getLong(cursorRawQuery.getColumnIndex("persistentId")));
                        playActivityEventBuilder.timestamp(cursorRawQuery.getLong(cursorRawQuery.getColumnIndex("timestamp")));
                        playActivityEventBuilder.timeZoneOffset(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("timeZoneOffset")));
                        playActivityEventBuilder.privateEnabled(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("privateEnabled")) > 0);
                        playActivityEventBuilder.recommendationId(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("recommendationId")));
                        playActivityEventBuilder.timeMetadata(cursorRawQuery.getBlob(cursorRawQuery.getColumnIndex("timedMetadata")));
                        playActivityEventBuilder.displayType(cursorRawQuery.getLong(cursorRawQuery.getColumnIndex("displayType")));
                        playActivityEventBuilder.lyricsLanguage(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("lyricsLanguage")));
                        playActivityEventBuilder.audioVariantIndex(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("audioVariantIndex")));
                        playActivityEventBuilder.reportingAdamId(cursorRawQuery.getLong(cursorRawQuery.getColumnIndex("reportingAdamId")));
                        playActivityEventBuilder.userPreferenceLyricsSyllable(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("userPreferenceLyricsSyllable")));
                        playActivityEventBuilder.displayTransliteration(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("displayTransliteration")) > 0);
                        playActivityEventBuilder.displayTranslation(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("displayTranslation")) > 0);
                        playActivityEventBuilder.attenuationAvailable(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("attenuationAvailable")));
                        playActivityEventBuilder.vocalAttenuationDurationMs(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("vocalAttenuationDurationMs")));
                        byte[] blob = cursorRawQuery.getBlob(cursorRawQuery.getColumnIndex("universalId"));
                        if (blob != null) {
                            playActivityEventBuilder.universalId = uuidFromByteArray(blob);
                        }
                        byte[] blob2 = cursorRawQuery.getBlob(cursorRawQuery.getColumnIndex("trackInfo"));
                        if (blob2 != null) {
                            playActivityEventBuilder.trackInfo((Map) new ObjectInputStream(new ByteArrayInputStream(blob2)).readObject());
                        }
                        playActivityEventBuilder.clientAppPackageName(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("clientAppPackageName")));
                        playActivityEventBuilder.clientAppVersion(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("clientAppVersion")));
                        byte[] blob3 = cursorRawQuery.getBlob(cursorRawQuery.getColumnIndex("playMode"));
                        if (blob3 != null) {
                            playActivityEventBuilder.playMode = (Map) new ObjectInputStream(new ByteArrayInputStream(blob3)).readObject();
                        }
                        byte[] blob4 = cursorRawQuery.getBlob(cursorRawQuery.getColumnIndex("audioQualityProvided"));
                        if (blob4 != null) {
                            playActivityEventBuilder.audioQualityProvided = (Map) new ObjectInputStream(new ByteArrayInputStream(blob4)).readObject();
                        }
                        byte[] blob5 = cursorRawQuery.getBlob(cursorRawQuery.getColumnIndex("audioQualityTargeted"));
                        if (blob4 != null) {
                            playActivityEventBuilder.audioQualityTargeted = (Map) new ObjectInputStream(new ByteArrayInputStream(blob5)).readObject();
                        }
                        playActivityEventBuilder.debugInformation(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("debug")));
                        playActivityEventBuilder.isCollaborative(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("isCollaborative")) > 0);
                        arrayList.add(playActivityEventBuilder.build());
                    } while (cursorRawQuery.moveToNext());
                }
                if (!zIsClosed) {
                    return arrayList;
                }
            } catch (Exception e10) {
                e10.toString();
            }
            return arrayList;
        } finally {
            if (!cursorRawQuery.isClosed()) {
                cursorRawQuery.close();
            }
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL(SQL_CREATE_EVENTS_TABLE);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i10, int i11) {
        if (i10 >= i11) {
            return;
        }
        try {
            try {
                sQLiteDatabase.beginTransaction();
                while (true) {
                    i10++;
                    if (i10 > i11) {
                        sQLiteDatabase.setTransactionSuccessful();
                        sQLiteDatabase.endTransaction();
                        return;
                    }
                    upgradeColumns(sQLiteDatabase, i10);
                    sQLiteDatabase.endTransaction();
                    throw th;
                }
            } catch (SQLException e10) {
                e10.toString();
                sQLiteDatabase.endTransaction();
                sQLiteDatabase.execSQL(SQL_DROP_EVENTS_TABLE);
                onCreate(sQLiteDatabase);
            }
        } catch (Throwable th2) {
            sQLiteDatabase.endTransaction();
            throw th2;
        }
    }

    public void recordEvent(PlayActivityEvent playActivityEvent) throws IllegalStateException {
        SQLiteDatabase writableDatabase = getWritableDatabase();
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.put("containerType", Integer.valueOf(playActivityEvent.containerType));
            contentValues.put("containerAdamId", Long.valueOf(playActivityEvent.containerAdamId));
            contentValues.put("containerCloudAlbumId", playActivityEvent.containerCloudAlbumId);
            contentValues.put("playlistCloudId", Long.valueOf(playActivityEvent.playlistCloudId));
            contentValues.put("universalLibraryId", playActivityEvent.playlistCloudLibraryUniversalId);
            contentValues.put("playlistGlobalId", playActivityEvent.playlistGlobalId);
            contentValues.put("playlistVersionHash", playActivityEvent.playlistVersionHash);
            contentValues.put("stationId", playActivityEvent.stationId);
            contentValues.put("stationHash", playActivityEvent.stationHash);
            contentValues.put("itemType", Integer.valueOf(playActivityEvent.itemType));
            contentValues.put("itemMediaType", Integer.valueOf(playActivityEvent.itemMediaType));
            contentValues.put("itemCloudId", Long.valueOf(playActivityEvent.itemCloudId));
            contentValues.put("itemPurchaseId", Long.valueOf(playActivityEvent.itemPurchaseId));
            contentValues.put("itemSubscriptionId", Long.valueOf(playActivityEvent.itemSubscriptionId));
            contentValues.put("itemLyricsId", playActivityEvent.itemLyricsId);
            contentValues.put("itemDuration", Long.valueOf(playActivityEvent.itemDuration));
            contentValues.put("itemStartPosition", Long.valueOf(playActivityEvent.itemStartPosition));
            contentValues.put("itemEndPosition", Long.valueOf(playActivityEvent.itemEndPosition));
            contentValues.put(Event.EVENT_TYPE, Integer.valueOf(playActivityEvent.eventType));
            contentValues.put("eventEndReasonType", Integer.valueOf(playActivityEvent.eventEndReasonType));
            contentValues.put("eventReasonHintType", Integer.valueOf(playActivityEvent.eventReasonHintType));
            contentValues.put("offline", Boolean.valueOf(playActivityEvent.offline));
            contentValues.put("subscriptionEnabled", Boolean.valueOf(playActivityEvent.subscriptionEnabled));
            contentValues.put("featureName", playActivityEvent.featureName);
            contentValues.put("storeFrontId", playActivityEvent.storeFrontId);
            contentValues.put("persistentId", Long.valueOf(playActivityEvent.persistentId));
            contentValues.put("timestamp", Long.valueOf(playActivityEvent.timestamp));
            contentValues.put("timeZoneOffset", Integer.valueOf(playActivityEvent.timeZoneOffset));
            contentValues.put("privateEnabled", Boolean.valueOf(playActivityEvent.privateEnabled));
            contentValues.put("recommendationId", playActivityEvent.recommendationId);
            contentValues.put("timedMetadata", playActivityEvent.timedMetadata);
            contentValues.put("displayType", Long.valueOf(playActivityEvent.displayType));
            contentValues.put("lyricsLanguage", playActivityEvent.lyricsLanguage);
            contentValues.put("audioVariantIndex", Integer.valueOf(playActivityEvent.audioVariantIndex));
            contentValues.put("reportingAdamId", Long.valueOf(playActivityEvent.reportingAdamId));
            contentValues.put("userPreferenceLyricsSyllable", Integer.valueOf(playActivityEvent.userPreferenceLyricsSyllable));
            contentValues.put("displayTransliteration", Boolean.valueOf(playActivityEvent.displayTransliteration));
            contentValues.put("displayTranslation", Boolean.valueOf(playActivityEvent.displayTranslation));
            contentValues.put("attenuationAvailable", Integer.valueOf(playActivityEvent.attenuationAvailable));
            contentValues.put("vocalAttenuationDurationMs", Integer.valueOf(playActivityEvent.vocalAttenuationDurationMs));
            UUID uuid = playActivityEvent.universalId;
            if (uuid == null) {
                contentValues.putNull("universalId");
            } else {
                contentValues.put("universalId", uuidToByteArray(uuid));
            }
            if (playActivityEvent.trackInfo == null) {
                contentValues.putNull("trackInfo");
            } else {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                new ObjectOutputStream(byteArrayOutputStream).writeObject(playActivityEvent.trackInfo);
                contentValues.put("trackInfo", byteArrayOutputStream.toByteArray());
            }
            contentValues.put("clientAppPackageName", playActivityEvent.clientAppPackageName);
            contentValues.put("clientAppVersion", playActivityEvent.clientAppVersion);
            if (playActivityEvent.playMode == null) {
                contentValues.putNull("playMode");
            } else {
                ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                new ObjectOutputStream(byteArrayOutputStream2).writeObject(playActivityEvent.playMode);
                contentValues.put("playMode", byteArrayOutputStream2.toByteArray());
            }
            contentValues.put("debug", playActivityEvent.debugInformation);
            if (playActivityEvent.audioQualityProvided == null) {
                contentValues.putNull("audioQualityProvided");
            } else {
                ByteArrayOutputStream byteArrayOutputStream3 = new ByteArrayOutputStream();
                new ObjectOutputStream(byteArrayOutputStream3).writeObject(playActivityEvent.audioQualityProvided);
                contentValues.put("audioQualityProvided", byteArrayOutputStream3.toByteArray());
            }
            if (playActivityEvent.audioQualityTargeted == null) {
                contentValues.putNull("audioQualityProvided");
            } else {
                ByteArrayOutputStream byteArrayOutputStream4 = new ByteArrayOutputStream();
                new ObjectOutputStream(byteArrayOutputStream4).writeObject(playActivityEvent.audioQualityTargeted);
                contentValues.put("audioQualityTargeted", byteArrayOutputStream4.toByteArray());
            }
            contentValues.put("isCollaborative", Boolean.valueOf(playActivityEvent.isCollaborative));
            writableDatabase.insertOrThrow("pafevents", null, contentValues);
        } catch (Exception e10) {
            e10.toString();
        }
    }
}
