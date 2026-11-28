package U9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class a extends android.database.sqlite.SQLiteOpenHelper {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f22224a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.String f22225b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.String f22226c;

    public a(android.content.Context r4) {
            r3 = this;
            r0 = 0
            r1 = 1
            java.lang.String r2 = "bookkeeper.db"
            r3.<init>(r4, r2, r0, r1)
            java.lang.String r4 = "SELECT * FROM bookkeeperskeyvalue"
            r3.f22224a = r4
            java.lang.String r4 = "SELECT * FROM bookkeepers WHERE reported==0"
            r3.f22225b = r4
            java.lang.String r4 = "SELECT * FROM bookkeepers WHERE adamid IN "
            r3.f22226c = r4
            return
    }

    public static F.C1093a a(android.database.Cursor r10) {
            F.a r0 = new F.a
            r0.<init>()
            boolean r1 = r10.moveToFirst()     // Catch: java.lang.Throwable -> L5e java.lang.Exception -> L76
            if (r1 == 0) goto L60
        Lb:
            java.lang.String r1 = "adamid"
            int r1 = r10.getColumnIndex(r1)     // Catch: java.lang.Throwable -> L5e java.lang.Exception -> L76
            java.lang.String r1 = r10.getString(r1)     // Catch: java.lang.Throwable -> L5e java.lang.Exception -> L76
            java.lang.String r2 = "bookmarkTime"
            int r2 = r10.getColumnIndex(r2)     // Catch: java.lang.Throwable -> L5e java.lang.Exception -> L76
            long r2 = r10.getLong(r2)     // Catch: java.lang.Throwable -> L5e java.lang.Exception -> L76
            java.lang.String r4 = "hasBeenPlayed"
            int r4 = r10.getColumnIndex(r4)     // Catch: java.lang.Throwable -> L5e java.lang.Exception -> L76
            int r4 = r10.getInt(r4)     // Catch: java.lang.Throwable -> L5e java.lang.Exception -> L76
            r5 = 1
            if (r4 != r5) goto L2d
            goto L2e
        L2d:
            r5 = 0
        L2e:
            java.lang.String r4 = "playCount"
            int r4 = r10.getColumnIndex(r4)     // Catch: java.lang.Throwable -> L5e java.lang.Exception -> L76
            long r6 = r10.getLong(r4)     // Catch: java.lang.Throwable -> L5e java.lang.Exception -> L76
            java.lang.String r4 = "timestamp"
            int r4 = r10.getColumnIndex(r4)     // Catch: java.lang.Throwable -> L5e java.lang.Exception -> L76
            long r8 = r10.getLong(r4)     // Catch: java.lang.Throwable -> L5e java.lang.Exception -> L76
            U9.b r4 = new U9.b     // Catch: java.lang.Throwable -> L5e java.lang.Exception -> L76
            r4.<init>()     // Catch: java.lang.Throwable -> L5e java.lang.Exception -> L76
            r4.f22227a = r1     // Catch: java.lang.Throwable -> L5e java.lang.Exception -> L76
            r4.f22228b = r2     // Catch: java.lang.Throwable -> L5e java.lang.Exception -> L76
            r4.f22229c = r5     // Catch: java.lang.Throwable -> L5e java.lang.Exception -> L76
            r4.f22230d = r6     // Catch: java.lang.Throwable -> L5e java.lang.Exception -> L76
            r4.a()     // Catch: java.lang.Throwable -> L5e java.lang.Exception -> L76
            r4.f22231e = r8     // Catch: java.lang.Throwable -> L5e java.lang.Exception -> L76
            r0.put(r1, r4)     // Catch: java.lang.Throwable -> L5e java.lang.Exception -> L76
            boolean r1 = r10.moveToNext()     // Catch: java.lang.Throwable -> L5e java.lang.Exception -> L76
            if (r1 != 0) goto Lb
            goto L60
        L5e:
            r0 = move-exception
            goto L6a
        L60:
            boolean r1 = r10.isClosed()
            if (r1 != 0) goto L81
            r10.close()
            return r0
        L6a:
            if (r10 == 0) goto L75
            boolean r1 = r10.isClosed()
            if (r1 != 0) goto L75
            r10.close()
        L75:
            throw r0
        L76:
            if (r10 == 0) goto L81
            boolean r1 = r10.isClosed()
            if (r1 != 0) goto L81
            r10.close()
        L81:
            return r0
    }

    public final long b() {
            r2 = this;
            android.database.sqlite.SQLiteDatabase r0 = r2.getReadableDatabase()
            java.lang.String r2 = r2.f22224a
            r1 = 0
            android.database.Cursor r2 = r0.rawQuery(r2, r1)
            java.lang.String r0 = "0"
            int r1 = r2.getCount()     // Catch: java.lang.Throwable -> L24 java.lang.Exception -> L26
            if (r1 <= 0) goto L28
            boolean r1 = r2.moveToFirst()     // Catch: java.lang.Throwable -> L24 java.lang.Exception -> L26
            if (r1 == 0) goto L28
            java.lang.String r1 = "value"
            int r1 = r2.getColumnIndex(r1)     // Catch: java.lang.Throwable -> L24 java.lang.Exception -> L26
            java.lang.String r0 = r2.getString(r1)     // Catch: java.lang.Throwable -> L24 java.lang.Exception -> L26
            goto L28
        L24:
            r0 = move-exception
            goto L45
        L26:
            r1 = move-exception
            goto L32
        L28:
            boolean r1 = r2.isClosed()
            if (r1 != 0) goto L3c
        L2e:
            r2.close()
            goto L3c
        L32:
            r1.toString()     // Catch: java.lang.Throwable -> L24
            boolean r1 = r2.isClosed()
            if (r1 != 0) goto L3c
            goto L2e
        L3c:
            java.lang.Long r2 = java.lang.Long.valueOf(r0)
            long r0 = r2.longValue()
            return r0
        L45:
            boolean r1 = r2.isClosed()
            if (r1 != 0) goto L4e
            r2.close()
        L4e:
            throw r0
    }

    public final void c(U9.b r6) throws java.lang.IllegalStateException {
            r5 = this;
            android.database.sqlite.SQLiteDatabase r5 = r5.getWritableDatabase()
            java.lang.String r0 = r6.f22227a
            java.lang.String r0 = "bookkeepers"
            r5.beginTransaction()
            android.content.ContentValues r1 = new android.content.ContentValues     // Catch: java.lang.Throwable -> L58 java.lang.Exception -> L5d
            r1.<init>()     // Catch: java.lang.Throwable -> L58 java.lang.Exception -> L5d
            java.lang.String r2 = "adamid"
            java.lang.String r3 = r6.f22227a     // Catch: java.lang.Throwable -> L58 java.lang.Exception -> L5d
            r1.put(r2, r3)     // Catch: java.lang.Throwable -> L58 java.lang.Exception -> L5d
            java.lang.String r2 = "bookmarkTime"
            long r3 = r6.f22228b     // Catch: java.lang.Throwable -> L58 java.lang.Exception -> L5d
            java.lang.Long r3 = java.lang.Long.valueOf(r3)     // Catch: java.lang.Throwable -> L58 java.lang.Exception -> L5d
            r1.put(r2, r3)     // Catch: java.lang.Throwable -> L58 java.lang.Exception -> L5d
            java.lang.String r2 = "hasBeenPlayed"
            boolean r3 = r6.f22229c     // Catch: java.lang.Throwable -> L58 java.lang.Exception -> L5d
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)     // Catch: java.lang.Throwable -> L58 java.lang.Exception -> L5d
            r1.put(r2, r3)     // Catch: java.lang.Throwable -> L58 java.lang.Exception -> L5d
            java.lang.String r2 = "playCount"
            long r3 = r6.f22230d     // Catch: java.lang.Throwable -> L58 java.lang.Exception -> L5d
            java.lang.Long r3 = java.lang.Long.valueOf(r3)     // Catch: java.lang.Throwable -> L58 java.lang.Exception -> L5d
            r1.put(r2, r3)     // Catch: java.lang.Throwable -> L58 java.lang.Exception -> L5d
            java.lang.String r2 = "timestamp"
            long r3 = r6.f22231e     // Catch: java.lang.Throwable -> L58 java.lang.Exception -> L5d
            java.lang.Long r6 = java.lang.Long.valueOf(r3)     // Catch: java.lang.Throwable -> L58 java.lang.Exception -> L5d
            r1.put(r2, r6)     // Catch: java.lang.Throwable -> L58 java.lang.Exception -> L5d
            java.lang.String r6 = "reported"
            r2 = 1
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch: java.lang.Throwable -> L58 java.lang.Exception -> L5d
            r1.put(r6, r2)     // Catch: java.lang.Throwable -> L58 java.lang.Exception -> L5d
            r6 = 0
            r5.replace(r0, r6, r1)     // Catch: java.lang.Throwable -> L58 java.lang.Exception -> L5d
            r5.setTransactionSuccessful()     // Catch: java.lang.Throwable -> L58 java.lang.Exception -> L5d
            r5.endTransaction()
            return
        L58:
            r6 = move-exception
            r5.endTransaction()
            throw r6
        L5d:
            r5.endTransaction()
            return
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onCreate(android.database.sqlite.SQLiteDatabase r1) {
            r0 = this;
            java.lang.String r0 = "CREATE TABLE IF NOT EXISTS bookkeepers (adamid TEXT PRIMARY KEY, bookmarkTime INTEGER DEFAULT 0, hasBeenPlayed INTEGER DEFAULT 0, playCount INTEGER DEFAULT 0, timestamp INTEGER DEFAULT 0, reported INTEGER DEFAULT 0, created_at timestamp NOT NULL DEFAULT current_timestamp);"
            r1.execSQL(r0)
            java.lang.String r0 = "CREATE TABLE IF NOT EXISTS bookkeeperskeyvalue (key TEXT PRIMARY KEY, value TEXT );"
            r1.execSQL(r0)
            return
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onUpgrade(android.database.sqlite.SQLiteDatabase r1, int r2, int r3) {
            r0 = this;
            java.lang.String r2 = "DROP TABLE IF EXISTS bookkeepers"
            r1.execSQL(r2)
            r0.onCreate(r1)
            return
    }
}
