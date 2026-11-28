package com.apple.android.music.playback.queue.persistence;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class QueueDatabaseHelper extends android.database.sqlite.SQLiteOpenHelper {
    private static final int DATABASE_VERSION = 13;
    private static final java.lang.String TAG = "QueueDatabaseHelper";

    public QueueDatabaseHelper(com.apple.android.music.playback.player.MediaPlayerContext r4) {
            r3 = this;
            android.content.Context r0 = r4.getApplicationContext()
            java.lang.String r4 = r4.getPlaybackQueueDatabaseName()
            r1 = 0
            r2 = 13
            r3.<init>(r0, r4, r1, r2)
            return
    }

    public void deleteProviderData() {
            r0 = this;
            android.database.sqlite.SQLiteDatabase r0 = r0.getWritableDatabase()
            com.apple.android.music.playback.queue.persistence.ProviderItemMapper.deleteData(r0)
            com.apple.android.music.playback.model.StoreMediaItemMapper.deleteData(r0)
            return
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(android.database.sqlite.SQLiteDatabase r1) {
            r0 = this;
            com.apple.android.music.playback.model.StoreMediaItemMapper.createTables(r1)
            com.apple.android.music.playback.queue.persistence.ProviderItemMapper.createTables(r1)
            return
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onDowngrade(android.database.sqlite.SQLiteDatabase r1, int r2, int r3) {
            r0 = this;
            r0.onUpgrade(r1, r2, r3)
            return
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onOpen(android.database.sqlite.SQLiteDatabase r1) {
            r0 = this;
            super.onOpen(r1)
            return
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(android.database.sqlite.SQLiteDatabase r1, int r2, int r3) {
            r0 = this;
            com.apple.android.music.playback.model.StoreMediaItemMapper.deleteTables(r1)
            com.apple.android.music.playback.queue.persistence.ProviderItemMapper.deleteTables(r1)
            r0.onCreate(r1)
            return
    }
}
