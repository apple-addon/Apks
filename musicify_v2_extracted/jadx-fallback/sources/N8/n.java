package N8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class n extends android.database.sqlite.SQLiteOpenHelper {
    public final void a(java.util.ArrayList r4) {
            r3 = this;
            android.database.sqlite.SQLiteDatabase r3 = r3.getWritableDatabase()
            r3.beginTransaction()
            java.util.Iterator r4 = r4.iterator()     // Catch: java.lang.Throwable -> L2b java.lang.Exception -> L38
        Lb:
            boolean r0 = r4.hasNext()     // Catch: java.lang.Throwable -> L2b java.lang.Exception -> L38
            if (r0 == 0) goto L2d
            java.lang.Object r0 = r4.next()     // Catch: java.lang.Throwable -> L2b java.lang.Exception -> L38
            java.lang.Integer r0 = (java.lang.Integer) r0     // Catch: java.lang.Throwable -> L2b java.lang.Exception -> L38
            int r0 = r0.intValue()     // Catch: java.lang.Throwable -> L2b java.lang.Exception -> L38
            java.lang.String r1 = "events"
            java.lang.String r2 = "_id=?"
            java.lang.String r0 = java.lang.String.valueOf(r0)     // Catch: java.lang.Throwable -> L2b java.lang.Exception -> L38
            java.lang.String[] r0 = new java.lang.String[]{r0}     // Catch: java.lang.Throwable -> L2b java.lang.Exception -> L38
            r3.delete(r1, r2, r0)     // Catch: java.lang.Throwable -> L2b java.lang.Exception -> L38
            goto Lb
        L2b:
            r4 = move-exception
            goto L34
        L2d:
            r3.setTransactionSuccessful()     // Catch: java.lang.Throwable -> L2b java.lang.Exception -> L38
            r3.endTransaction()
            return
        L34:
            r3.endTransaction()
            throw r4
        L38:
            r3.endTransaction()
            return
    }

    public final java.util.LinkedHashMap b() {
            r3 = this;
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            android.database.sqlite.SQLiteDatabase r3 = r3.getReadableDatabase()
            java.lang.String r1 = "SELECT _id, body FROM events WHERE reported==0 ORDER BY created_at ASC LIMIT 100"
            r2 = 0
            android.database.Cursor r3 = r3.rawQuery(r1, r2)
            boolean r1 = r3.moveToFirst()     // Catch: java.lang.Throwable -> L3c java.lang.Exception -> L54
            if (r1 == 0) goto L3e
        L16:
            java.lang.String r1 = "_id"
            int r1 = r3.getColumnIndex(r1)     // Catch: java.lang.Throwable -> L3c java.lang.Exception -> L54
            int r1 = r3.getInt(r1)     // Catch: java.lang.Throwable -> L3c java.lang.Exception -> L54
            java.lang.String r2 = "body"
            int r2 = r3.getColumnIndex(r2)     // Catch: java.lang.Throwable -> L3c java.lang.Exception -> L54
            java.lang.String r2 = r3.getString(r2)     // Catch: java.lang.Throwable -> L3c java.lang.Exception -> L54
            java.util.HashMap r2 = O8.b.c(r2)     // Catch: java.lang.Throwable -> L3c java.lang.Exception -> L54
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)     // Catch: java.lang.Throwable -> L3c java.lang.Exception -> L54
            r0.put(r1, r2)     // Catch: java.lang.Throwable -> L3c java.lang.Exception -> L54
            boolean r1 = r3.moveToNext()     // Catch: java.lang.Throwable -> L3c java.lang.Exception -> L54
            if (r1 != 0) goto L16
            goto L3e
        L3c:
            r0 = move-exception
            goto L48
        L3e:
            boolean r1 = r3.isClosed()
            if (r1 != 0) goto L5f
            r3.close()
            return r0
        L48:
            if (r3 == 0) goto L53
            boolean r1 = r3.isClosed()
            if (r1 != 0) goto L53
            r3.close()
        L53:
            throw r0
        L54:
            if (r3 == 0) goto L5f
            boolean r1 = r3.isClosed()
            if (r1 != 0) goto L5f
            r3.close()
        L5f:
            return r0
    }

    public final void c(com.apple.android.music.figarometrics.events.Event r3) throws java.lang.IllegalStateException {
            r2 = this;
            android.database.sqlite.SQLiteDatabase r2 = r2.getWritableDatabase()
            java.util.HashMap r3 = r3.getEventData()
            java.lang.String r3 = O8.b.d(r3)
            r2.beginTransaction()
            android.content.ContentValues r0 = new android.content.ContentValues     // Catch: java.lang.Throwable -> L26 java.lang.Exception -> L2b
            r0.<init>()     // Catch: java.lang.Throwable -> L26 java.lang.Exception -> L2b
            java.lang.String r1 = "body"
            r0.put(r1, r3)     // Catch: java.lang.Throwable -> L26 java.lang.Exception -> L2b
            java.lang.String r3 = "events"
            r1 = 0
            r2.insertOrThrow(r3, r1, r0)     // Catch: java.lang.Throwable -> L26 java.lang.Exception -> L2b
            r2.setTransactionSuccessful()     // Catch: java.lang.Throwable -> L26 java.lang.Exception -> L2b
            r2.endTransaction()
            return
        L26:
            r3 = move-exception
            r2.endTransaction()
            throw r3
        L2b:
            r2.endTransaction()
            return
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onCreate(android.database.sqlite.SQLiteDatabase r1) {
            r0 = this;
            java.lang.String r0 = "CREATE TABLE IF NOT EXISTS events (_id INTEGER PRIMARY KEY, body BLOB, reported INTEGER DEFAULT 0, created_at timestamp NOT NULL DEFAULT current_timestamp);"
            r1.execSQL(r0)
            return
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onUpgrade(android.database.sqlite.SQLiteDatabase r1, int r2, int r3) {
            r0 = this;
            java.lang.String r0 = "DROP TABLE IF EXISTS events"
            r1.execSQL(r0)
            java.lang.String r0 = "CREATE TABLE IF NOT EXISTS events (_id INTEGER PRIMARY KEY, body BLOB, reported INTEGER DEFAULT 0, created_at timestamp NOT NULL DEFAULT current_timestamp);"
            r1.execSQL(r0)
            return
    }
}
