package E3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f3175a = 0;

    static {
            java.lang.String r0 = "media3.database"
            p509z3.x.a(r0)
            return
    }

    public static int a(android.database.sqlite.SQLiteDatabase r11, int r12, java.lang.String r13) throws E3.a {
            int r0 = C3.d0.f1720a     // Catch: android.database.SQLException -> L5b
            java.lang.String r0 = "ExoPlayerVersions"
            java.lang.String[] r0 = new java.lang.String[]{r0}     // Catch: android.database.SQLException -> L5b
            java.lang.String r1 = "sqlite_master"
            java.lang.String r2 = "tbl_name = ?"
            long r0 = android.database.DatabaseUtils.queryNumEntries(r11, r1, r2, r0)     // Catch: android.database.SQLException -> L5b
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            r1 = 0
            if (r0 <= 0) goto L19
            r0 = 1
            goto L1a
        L19:
            r0 = r1
        L1a:
            r2 = -1
            if (r0 != 0) goto L1e
            return r2
        L1e:
            java.lang.String r4 = "ExoPlayerVersions"
            java.lang.String r0 = "version"
            java.lang.String[] r5 = new java.lang.String[]{r0}     // Catch: android.database.SQLException -> L5b
            java.lang.String r6 = "feature = ? AND instance_uid = ?"
            java.lang.String r12 = java.lang.Integer.toString(r12)     // Catch: android.database.SQLException -> L5b
            java.lang.String[] r7 = new java.lang.String[]{r12, r13}     // Catch: android.database.SQLException -> L5b
            r10 = 0
            r8 = 0
            r9 = 0
            r3 = r11
            android.database.Cursor r11 = r3.query(r4, r5, r6, r7, r8, r9, r10)     // Catch: android.database.SQLException -> L5b
            int r12 = r11.getCount()     // Catch: java.lang.Throwable -> L4d
            if (r12 != 0) goto L42
            r11.close()     // Catch: android.database.SQLException -> L5b
            return r2
        L42:
            r11.moveToNext()     // Catch: java.lang.Throwable -> L4d
            int r12 = r11.getInt(r1)     // Catch: java.lang.Throwable -> L4d
            r11.close()     // Catch: android.database.SQLException -> L5b
            return r12
        L4d:
            r0 = move-exception
            r12 = r0
            if (r11 == 0) goto L5a
            r11.close()     // Catch: java.lang.Throwable -> L55
            goto L5a
        L55:
            r0 = move-exception
            r11 = r0
            r12.addSuppressed(r11)     // Catch: android.database.SQLException -> L5b
        L5a:
            throw r12     // Catch: android.database.SQLException -> L5b
        L5b:
            r0 = move-exception
            r11 = r0
            E3.a r12 = new E3.a
            r12.<init>(r11)
            throw r12
    }

    public static void b(android.database.sqlite.SQLiteDatabase r2, int r3, java.lang.String r4) throws E3.a {
            java.lang.String r0 = "CREATE TABLE IF NOT EXISTS ExoPlayerVersions (feature INTEGER NOT NULL,instance_uid TEXT NOT NULL,version INTEGER NOT NULL,PRIMARY KEY (feature, instance_uid))"
            r2.execSQL(r0)     // Catch: android.database.SQLException -> L29
            android.content.ContentValues r0 = new android.content.ContentValues     // Catch: android.database.SQLException -> L29
            r0.<init>()     // Catch: android.database.SQLException -> L29
            java.lang.String r1 = "feature"
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)     // Catch: android.database.SQLException -> L29
            r0.put(r1, r3)     // Catch: android.database.SQLException -> L29
            java.lang.String r3 = "instance_uid"
            r0.put(r3, r4)     // Catch: android.database.SQLException -> L29
            java.lang.String r3 = "version"
            r4 = 1
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)     // Catch: android.database.SQLException -> L29
            r0.put(r3, r4)     // Catch: android.database.SQLException -> L29
            java.lang.String r3 = "ExoPlayerVersions"
            r4 = 0
            r2.replaceOrThrow(r3, r4, r0)     // Catch: android.database.SQLException -> L29
            return
        L29:
            r2 = move-exception
            E3.a r3 = new E3.a
            r3.<init>(r2)
            throw r3
    }
}
