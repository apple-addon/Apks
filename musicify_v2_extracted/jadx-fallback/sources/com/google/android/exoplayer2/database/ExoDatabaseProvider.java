package com.google.android.exoplayer2.database;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class ExoDatabaseProvider extends android.database.sqlite.SQLiteOpenHelper implements com.google.android.exoplayer2.database.DatabaseProvider {
    public static final java.lang.String DATABASE_NAME = "exoplayer_internal.db";
    private static final java.lang.String TAG = "ExoDatabaseProvider";
    private static final int VERSION = 1;

    public ExoDatabaseProvider(android.content.Context r4) {
            r3 = this;
            android.content.Context r4 = r4.getApplicationContext()
            r0 = 0
            r1 = 1
            java.lang.String r2 = "exoplayer_internal.db"
            r3.<init>(r4, r2, r0, r1)
            return
    }

    private static void wipeDatabase(android.database.sqlite.SQLiteDatabase r10) {
            java.lang.String r0 = "type"
            java.lang.String r1 = "name"
            java.lang.String[] r4 = new java.lang.String[]{r0, r1}
            r8 = 0
            r9 = 0
            java.lang.String r3 = "sqlite_master"
            r5 = 0
            r6 = 0
            r7 = 0
            r2 = r10
            android.database.Cursor r10 = r2.query(r3, r4, r5, r6, r7, r8, r9)
        L14:
            boolean r0 = r10.moveToNext()     // Catch: java.lang.Throwable -> L49
            if (r0 == 0) goto L64
            r0 = 0
            java.lang.String r0 = r10.getString(r0)     // Catch: java.lang.Throwable -> L49
            r1 = 1
            java.lang.String r1 = r10.getString(r1)     // Catch: java.lang.Throwable -> L49
            java.lang.String r3 = "sqlite_sequence"
            boolean r3 = r3.equals(r1)     // Catch: java.lang.Throwable -> L49
            if (r3 != 0) goto L14
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L49
            r3.<init>()     // Catch: java.lang.Throwable -> L49
            java.lang.String r4 = "DROP "
            r3.append(r4)     // Catch: java.lang.Throwable -> L49
            r3.append(r0)     // Catch: java.lang.Throwable -> L49
            java.lang.String r0 = " IF EXISTS "
            r3.append(r0)     // Catch: java.lang.Throwable -> L49
            r3.append(r1)     // Catch: java.lang.Throwable -> L49
            java.lang.String r1 = r3.toString()     // Catch: java.lang.Throwable -> L49
            r2.execSQL(r1)     // Catch: java.lang.Throwable -> L49 android.database.SQLException -> L4c
            goto L14
        L49:
            r0 = move-exception
            r1 = r0
            goto L68
        L4c:
            r0 = move-exception
            java.lang.String r3 = "ExoDatabaseProvider"
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L49
            r4.<init>()     // Catch: java.lang.Throwable -> L49
            java.lang.String r5 = "Error executing "
            r4.append(r5)     // Catch: java.lang.Throwable -> L49
            r4.append(r1)     // Catch: java.lang.Throwable -> L49
            java.lang.String r1 = r4.toString()     // Catch: java.lang.Throwable -> L49
            com.google.android.exoplayer2.util.Log.e(r3, r1, r0)     // Catch: java.lang.Throwable -> L49
            goto L14
        L64:
            r10.close()
            return
        L68:
            if (r10 == 0) goto L73
            r10.close()     // Catch: java.lang.Throwable -> L6e
            goto L73
        L6e:
            r0 = move-exception
            r10 = r0
            r1.addSuppressed(r10)
        L73:
            throw r1
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(android.database.sqlite.SQLiteDatabase r1) {
            r0 = this;
            return
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onDowngrade(android.database.sqlite.SQLiteDatabase r1, int r2, int r3) {
            r0 = this;
            wipeDatabase(r1)
            return
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(android.database.sqlite.SQLiteDatabase r1, int r2, int r3) {
            r0 = this;
            return
    }
}
