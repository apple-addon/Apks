package com.google.android.exoplayer2.database;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public interface DatabaseProvider {
    public static final java.lang.String TABLE_PREFIX = "ExoPlayer";

    android.database.sqlite.SQLiteDatabase getReadableDatabase();

    android.database.sqlite.SQLiteDatabase getWritableDatabase();
}
