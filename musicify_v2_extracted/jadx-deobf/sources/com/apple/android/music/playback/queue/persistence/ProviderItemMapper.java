package com.apple.android.music.playback.queue.persistence;

import android.content.ContentValues;
import android.database.sqlite.SQLiteDatabase;
import com.apple.android.music.playback.model.StoreMediaItem;
import com.apple.android.music.playback.queue.PlaybackQueueItemProvider;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class ProviderItemMapper {
    static final String COLUMN_ITEM_ID = "media_item_id";
    static final String COLUMN_POSITION = "position";
    static final String COLUMN_PROVIDER_ID = "provider_id";
    private static final String INDEX_NAME = "provider_media_item_provider_id_position";
    public static final String TABLE_NAME = "provider_media_item";

    public static void createTables(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL("CREATE TABLE provider_media_item (provider_id INTEGER, position INTEGER, media_item_id TEXT, FOREIGN KEY (media_item_id) REFERENCES media_item(store_id));");
        sQLiteDatabase.execSQL("CREATE INDEX provider_media_item_provider_id_position ON provider_media_item (provider_id, position, media_item_id);");
    }

    public static void deleteData(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.delete(TABLE_NAME, null, null);
    }

    public static void deleteTables(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL("DROP INDEX IF EXISTS provider_media_item_provider_id_position;");
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS provider_media_item;");
    }

    public static ContentValues toContentValues(PlaybackQueueItemProvider playbackQueueItemProvider, StoreMediaItem storeMediaItem, int i10) {
        String playbackStoreId = storeMediaItem.getPlaybackStoreId();
        if (playbackStoreId == null || playbackStoreId.isEmpty()) {
            return null;
        }
        ContentValues contentValues = new ContentValues(3);
        contentValues.put(COLUMN_PROVIDER_ID, Integer.valueOf(playbackQueueItemProvider.getId()));
        contentValues.put(COLUMN_POSITION, Integer.valueOf(i10));
        contentValues.put(COLUMN_ITEM_ID, String.valueOf(storeMediaItem.getPlaybackStoreId()));
        return contentValues;
    }
}
