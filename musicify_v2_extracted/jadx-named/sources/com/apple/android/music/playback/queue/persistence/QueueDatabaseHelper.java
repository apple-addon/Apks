package com.apple.android.music.playback.queue.persistence;

import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.apple.android.music.playback.model.StoreMediaItemMapper;
import com.apple.android.music.playback.player.MediaPlayerContext;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class QueueDatabaseHelper extends SQLiteOpenHelper {
    private static final int DATABASE_VERSION = 13;
    private static final String TAG = "QueueDatabaseHelper";

    public QueueDatabaseHelper(MediaPlayerContext mediaPlayerContext) {
        super(mediaPlayerContext.getApplicationContext(), mediaPlayerContext.getPlaybackQueueDatabaseName(), (SQLiteDatabase.CursorFactory) null, 13);
    }

    public void deleteProviderData() {
        SQLiteDatabase writableDatabase = getWritableDatabase();
        ProviderItemMapper.deleteData(writableDatabase);
        StoreMediaItemMapper.deleteData(writableDatabase);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        StoreMediaItemMapper.createTables(sQLiteDatabase);
        ProviderItemMapper.createTables(sQLiteDatabase);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onDowngrade(SQLiteDatabase sQLiteDatabase, int i10, int i11) {
        onUpgrade(sQLiteDatabase, i10, i11);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onOpen(SQLiteDatabase sQLiteDatabase) {
        super.onOpen(sQLiteDatabase);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i10, int i11) {
        StoreMediaItemMapper.deleteTables(sQLiteDatabase);
        ProviderItemMapper.deleteTables(sQLiteDatabase);
        onCreate(sQLiteDatabase);
    }
}
