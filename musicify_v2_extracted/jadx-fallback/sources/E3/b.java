package E3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b extends android.database.sqlite.SQLiteOpenHelper {
    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onCreate(android.database.sqlite.SQLiteDatabase r1) {
            r0 = this;
            return
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onDowngrade(android.database.sqlite.SQLiteDatabase r10, int r11, int r12) {
            r9 = this;
            java.lang.String r9 = "type"
            java.lang.String r11 = "name"
            java.lang.String[] r3 = new java.lang.String[]{r9, r11}
            r7 = 0
            r8 = 0
            java.lang.String r2 = "sqlite_master"
            r4 = 0
            r5 = 0
            r6 = 0
            r1 = r10
            android.database.Cursor r9 = r1.query(r2, r3, r4, r5, r6, r7, r8)
        L14:
            boolean r10 = r9.moveToNext()     // Catch: java.lang.Throwable -> L49
            if (r10 == 0) goto L63
            r10 = 0
            java.lang.String r10 = r9.getString(r10)     // Catch: java.lang.Throwable -> L49
            r11 = 1
            java.lang.String r11 = r9.getString(r11)     // Catch: java.lang.Throwable -> L49
            java.lang.String r12 = "sqlite_sequence"
            boolean r12 = r12.equals(r11)     // Catch: java.lang.Throwable -> L49
            if (r12 != 0) goto L14
            java.lang.StringBuilder r12 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L49
            r12.<init>()     // Catch: java.lang.Throwable -> L49
            java.lang.String r0 = "DROP "
            r12.append(r0)     // Catch: java.lang.Throwable -> L49
            r12.append(r10)     // Catch: java.lang.Throwable -> L49
            java.lang.String r10 = " IF EXISTS "
            r12.append(r10)     // Catch: java.lang.Throwable -> L49
            r12.append(r11)     // Catch: java.lang.Throwable -> L49
            java.lang.String r10 = r12.toString()     // Catch: java.lang.Throwable -> L49
            r1.execSQL(r10)     // Catch: java.lang.Throwable -> L49 android.database.SQLException -> L4c
            goto L14
        L49:
            r0 = move-exception
            r10 = r0
            goto L67
        L4c:
            r0 = move-exception
            r11 = r0
            java.lang.StringBuilder r12 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L49
            r12.<init>()     // Catch: java.lang.Throwable -> L49
            java.lang.String r0 = "Error executing "
            r12.append(r0)     // Catch: java.lang.Throwable -> L49
            r12.append(r10)     // Catch: java.lang.Throwable -> L49
            java.lang.String r10 = r12.toString()     // Catch: java.lang.Throwable -> L49
            C3.C1005x.e(r10, r11)     // Catch: java.lang.Throwable -> L49
            goto L14
        L63:
            r9.close()
            return
        L67:
            if (r9 == 0) goto L72
            r9.close()     // Catch: java.lang.Throwable -> L6d
            goto L72
        L6d:
            r0 = move-exception
            r9 = r0
            r10.addSuppressed(r9)
        L72:
            throw r10
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onUpgrade(android.database.sqlite.SQLiteDatabase r1, int r2, int r3) {
            r0 = this;
            return
    }
}
