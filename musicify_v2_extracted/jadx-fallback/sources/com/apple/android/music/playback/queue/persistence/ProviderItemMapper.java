package com.apple.android.music.playback.queue.persistence;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class ProviderItemMapper {
    static final java.lang.String COLUMN_ITEM_ID = "media_item_id";
    static final java.lang.String COLUMN_POSITION = "position";
    static final java.lang.String COLUMN_PROVIDER_ID = "provider_id";
    private static final java.lang.String INDEX_NAME = "provider_media_item_provider_id_position";
    public static final java.lang.String TABLE_NAME = "provider_media_item";

    public ProviderItemMapper() {
            r0 = this;
            r0.<init>()
            return
    }

    public static void createTables(android.database.sqlite.SQLiteDatabase r1) {
            java.lang.String r0 = "CREATE TABLE provider_media_item (provider_id INTEGER, position INTEGER, media_item_id TEXT, FOREIGN KEY (media_item_id) REFERENCES media_item(store_id));"
            r1.execSQL(r0)
            java.lang.String r0 = "CREATE INDEX provider_media_item_provider_id_position ON provider_media_item (provider_id, position, media_item_id);"
            r1.execSQL(r0)
            return
    }

    public static void deleteData(android.database.sqlite.SQLiteDatabase r2) {
            java.lang.String r0 = "provider_media_item"
            r1 = 0
            r2.delete(r0, r1, r1)
            return
    }

    public static void deleteTables(android.database.sqlite.SQLiteDatabase r1) {
            java.lang.String r0 = "DROP INDEX IF EXISTS provider_media_item_provider_id_position;"
            r1.execSQL(r0)
            java.lang.String r0 = "DROP TABLE IF EXISTS provider_media_item;"
            r1.execSQL(r0)
            return
    }

    public static android.content.ContentValues toContentValues(com.apple.android.music.playback.queue.PlaybackQueueItemProvider r2, com.apple.android.music.playback.model.StoreMediaItem r3, int r4) {
            java.lang.String r0 = r3.getPlaybackStoreId()
            if (r0 == 0) goto L37
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto Ld
            goto L37
        Ld:
            android.content.ContentValues r0 = new android.content.ContentValues
            r1 = 3
            r0.<init>(r1)
            int r2 = r2.getId()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            java.lang.String r1 = "provider_id"
            r0.put(r1, r2)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r4)
            java.lang.String r4 = "position"
            r0.put(r4, r2)
            java.lang.String r2 = r3.getPlaybackStoreId()
            java.lang.String r2 = java.lang.String.valueOf(r2)
            java.lang.String r3 = "media_item_id"
            r0.put(r3, r2)
            return r0
        L37:
            r2 = 0
            return r2
    }
}
