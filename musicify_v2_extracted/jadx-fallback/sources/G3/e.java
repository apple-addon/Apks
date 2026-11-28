package G3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final java.lang.String[] f4577c = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final E3.b f4578a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public java.lang.String f4579b;

    static {
            java.lang.String r0 = "length"
            java.lang.String r1 = "last_touch_timestamp"
            java.lang.String r2 = "name"
            java.lang.String[] r0 = new java.lang.String[]{r2, r0, r1}
            G3.e.f4577c = r0
            return
    }

    public e(E3.b r1) {
            r0 = this;
            r0.<init>()
            r0.f4578a = r1
            return
    }

    public final java.util.HashMap a() throws E3.a {
            r9 = this;
            java.lang.String r0 = r9.f4579b     // Catch: android.database.SQLException -> L55
            r0.getClass()     // Catch: android.database.SQLException -> L55
            E3.b r0 = r9.f4578a     // Catch: android.database.SQLException -> L55
            android.database.sqlite.SQLiteDatabase r1 = r0.getReadableDatabase()     // Catch: android.database.SQLException -> L55
            java.lang.String r2 = r9.f4579b     // Catch: android.database.SQLException -> L55
            java.lang.String[] r3 = G3.e.f4577c     // Catch: android.database.SQLException -> L55
            r8 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            android.database.Cursor r9 = r1.query(r2, r3, r4, r5, r6, r7, r8)     // Catch: android.database.SQLException -> L55
            java.util.HashMap r0 = new java.util.HashMap     // Catch: java.lang.Throwable -> L42
            int r1 = r9.getCount()     // Catch: java.lang.Throwable -> L42
            r0.<init>(r1)     // Catch: java.lang.Throwable -> L42
        L21:
            boolean r1 = r9.moveToNext()     // Catch: java.lang.Throwable -> L42
            if (r1 == 0) goto L45
            r1 = 0
            java.lang.String r1 = r9.getString(r1)     // Catch: java.lang.Throwable -> L42
            r1.getClass()     // Catch: java.lang.Throwable -> L42
            r2 = 1
            long r2 = r9.getLong(r2)     // Catch: java.lang.Throwable -> L42
            r4 = 2
            long r4 = r9.getLong(r4)     // Catch: java.lang.Throwable -> L42
            G3.d r6 = new G3.d     // Catch: java.lang.Throwable -> L42
            r6.<init>(r2, r4)     // Catch: java.lang.Throwable -> L42
            r0.put(r1, r6)     // Catch: java.lang.Throwable -> L42
            goto L21
        L42:
            r0 = move-exception
            r1 = r0
            goto L49
        L45:
            r9.close()     // Catch: android.database.SQLException -> L55
            return r0
        L49:
            if (r9 == 0) goto L54
            r9.close()     // Catch: java.lang.Throwable -> L4f
            goto L54
        L4f:
            r0 = move-exception
            r9 = r0
            r1.addSuppressed(r9)     // Catch: android.database.SQLException -> L55
        L54:
            throw r1     // Catch: android.database.SQLException -> L55
        L55:
            r0 = move-exception
            r9 = r0
            E3.a r0 = new E3.a
            r0.<init>(r9)
            throw r0
    }

    public final void b(long r6) throws E3.a {
            r5 = this;
            E3.b r0 = r5.f4578a
            java.lang.String r1 = " (name TEXT PRIMARY KEY NOT NULL,length INTEGER NOT NULL,last_touch_timestamp INTEGER NOT NULL)"
            java.lang.String r2 = "CREATE TABLE "
            java.lang.String r6 = java.lang.Long.toHexString(r6)     // Catch: android.database.SQLException -> L64
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch: android.database.SQLException -> L64
            java.lang.String r3 = "ExoPlayerCacheFileMetadata"
            r7.<init>(r3)     // Catch: android.database.SQLException -> L64
            r7.append(r6)     // Catch: android.database.SQLException -> L64
            java.lang.String r7 = r7.toString()     // Catch: android.database.SQLException -> L64
            r5.f4579b = r7     // Catch: android.database.SQLException -> L64
            android.database.sqlite.SQLiteDatabase r7 = r0.getReadableDatabase()     // Catch: android.database.SQLException -> L64
            r3 = 2
            int r7 = E3.c.a(r7, r3, r6)     // Catch: android.database.SQLException -> L64
            r4 = 1
            if (r7 == r4) goto L63
            android.database.sqlite.SQLiteDatabase r7 = r0.getWritableDatabase()     // Catch: android.database.SQLException -> L64
            r7.beginTransactionNonExclusive()     // Catch: android.database.SQLException -> L64
            E3.c.b(r7, r3, r6)     // Catch: java.lang.Throwable -> L5e
            java.lang.String r6 = r5.f4579b     // Catch: java.lang.Throwable -> L5e
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L5e
            java.lang.String r3 = "DROP TABLE IF EXISTS "
            r0.<init>(r3)     // Catch: java.lang.Throwable -> L5e
            r0.append(r6)     // Catch: java.lang.Throwable -> L5e
            java.lang.String r6 = r0.toString()     // Catch: java.lang.Throwable -> L5e
            r7.execSQL(r6)     // Catch: java.lang.Throwable -> L5e
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L5e
            r6.<init>(r2)     // Catch: java.lang.Throwable -> L5e
            java.lang.String r5 = r5.f4579b     // Catch: java.lang.Throwable -> L5e
            r6.append(r5)     // Catch: java.lang.Throwable -> L5e
            r6.append(r1)     // Catch: java.lang.Throwable -> L5e
            java.lang.String r5 = r6.toString()     // Catch: java.lang.Throwable -> L5e
            r7.execSQL(r5)     // Catch: java.lang.Throwable -> L5e
            r7.setTransactionSuccessful()     // Catch: java.lang.Throwable -> L5e
            r7.endTransaction()     // Catch: android.database.SQLException -> L64
            return
        L5e:
            r5 = move-exception
            r7.endTransaction()     // Catch: android.database.SQLException -> L64
            throw r5     // Catch: android.database.SQLException -> L64
        L63:
            return
        L64:
            r5 = move-exception
            E3.a r6 = new E3.a
            r6.<init>(r5)
            throw r6
    }

    public final void c(java.util.Set<java.lang.String> r5) throws E3.a {
            r4 = this;
            java.lang.String r0 = r4.f4579b
            r0.getClass()
            E3.b r0 = r4.f4578a     // Catch: android.database.SQLException -> L37
            android.database.sqlite.SQLiteDatabase r0 = r0.getWritableDatabase()     // Catch: android.database.SQLException -> L37
            r0.beginTransactionNonExclusive()     // Catch: android.database.SQLException -> L37
            java.util.Iterator r5 = r5.iterator()     // Catch: java.lang.Throwable -> L2a
        L12:
            boolean r1 = r5.hasNext()     // Catch: java.lang.Throwable -> L2a
            if (r1 == 0) goto L2c
            java.lang.Object r1 = r5.next()     // Catch: java.lang.Throwable -> L2a
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Throwable -> L2a
            java.lang.String r2 = r4.f4579b     // Catch: java.lang.Throwable -> L2a
            java.lang.String r3 = "name = ?"
            java.lang.String[] r1 = new java.lang.String[]{r1}     // Catch: java.lang.Throwable -> L2a
            r0.delete(r2, r3, r1)     // Catch: java.lang.Throwable -> L2a
            goto L12
        L2a:
            r4 = move-exception
            goto L33
        L2c:
            r0.setTransactionSuccessful()     // Catch: java.lang.Throwable -> L2a
            r0.endTransaction()     // Catch: android.database.SQLException -> L37
            return
        L33:
            r0.endTransaction()     // Catch: android.database.SQLException -> L37
            throw r4     // Catch: android.database.SQLException -> L37
        L37:
            r4 = move-exception
            E3.a r5 = new E3.a
            r5.<init>(r4)
            throw r5
    }

    public final void d(java.lang.String r4, long r5, long r7) throws E3.a {
            r3 = this;
            java.lang.String r0 = r3.f4579b
            r0.getClass()
            E3.b r0 = r3.f4578a     // Catch: android.database.SQLException -> L2e
            android.database.sqlite.SQLiteDatabase r0 = r0.getWritableDatabase()     // Catch: android.database.SQLException -> L2e
            android.content.ContentValues r1 = new android.content.ContentValues     // Catch: android.database.SQLException -> L2e
            r1.<init>()     // Catch: android.database.SQLException -> L2e
            java.lang.String r2 = "name"
            r1.put(r2, r4)     // Catch: android.database.SQLException -> L2e
            java.lang.String r4 = "length"
            java.lang.Long r5 = java.lang.Long.valueOf(r5)     // Catch: android.database.SQLException -> L2e
            r1.put(r4, r5)     // Catch: android.database.SQLException -> L2e
            java.lang.String r4 = "last_touch_timestamp"
            java.lang.Long r5 = java.lang.Long.valueOf(r7)     // Catch: android.database.SQLException -> L2e
            r1.put(r4, r5)     // Catch: android.database.SQLException -> L2e
            java.lang.String r3 = r3.f4579b     // Catch: android.database.SQLException -> L2e
            r4 = 0
            r0.replaceOrThrow(r3, r4, r1)     // Catch: android.database.SQLException -> L2e
            return
        L2e:
            r3 = move-exception
            E3.a r4 = new E3.a
            r4.<init>(r3)
            throw r4
    }
}
