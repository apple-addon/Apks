package Re;

/* JADX INFO: renamed from: Re.e0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1907e0 extends Re.AbstractC1932j0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final java.lang.String[] f17808e = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Re.C1902d0 f17809c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f17810d;

    static {
            java.lang.String r0 = "app_version_int"
            java.lang.String r1 = "ALTER TABLE messages ADD COLUMN app_version_int INTEGER;"
            java.lang.String r2 = "app_version"
            java.lang.String r3 = "ALTER TABLE messages ADD COLUMN app_version TEXT;"
            java.lang.String[] r0 = new java.lang.String[]{r2, r3, r0, r1}
            Re.C1907e0.f17808e = r0
            return
    }

    public C1907e0(Re.R0 r2) {
            r1 = this;
            r1.<init>(r2)
            Re.d0 r2 = new Re.d0
            Re.R0 r0 = r1.f18141a
            android.content.Context r0 = r0.f17583a
            r2.<init>(r1, r0)
            r1.f17809c = r2
            return
    }

    public static long p(android.database.sqlite.SQLiteDatabase r11) {
            r1 = 0
            java.lang.String r3 = "messages"
            java.lang.String r0 = "rowid"
            java.lang.String[] r4 = new java.lang.String[]{r0}     // Catch: java.lang.Throwable -> L2b
            java.lang.String r5 = "type=?"
            java.lang.String r0 = "3"
            java.lang.String[] r6 = new java.lang.String[]{r0}     // Catch: java.lang.Throwable -> L2b
            java.lang.String r9 = "rowid desc"
            java.lang.String r10 = "1"
            r7 = 0
            r8 = 0
            r2 = r11
            android.database.Cursor r1 = r2.query(r3, r4, r5, r6, r7, r8, r9, r10)     // Catch: java.lang.Throwable -> L2b
            boolean r11 = r1.moveToFirst()     // Catch: java.lang.Throwable -> L2b
            if (r11 == 0) goto L2e
            r11 = 0
            long r2 = r1.getLong(r11)     // Catch: java.lang.Throwable -> L2b
            r1.close()
            return r2
        L2b:
            r0 = move-exception
            r11 = r0
            goto L34
        L2e:
            r1.close()
            r0 = -1
            return r0
        L34:
            if (r1 == 0) goto L39
            r1.close()
        L39:
            throw r11
    }

    @Override // Re.AbstractC1932j0
    public final boolean m() {
            r0 = this;
            r0 = 0
            return r0
    }

    public final boolean q(int r18, byte[] r19) {
            r17 = this;
            r1 = r17
            r1.g()
            boolean r0 = r1.f17810d
            r2 = 0
            if (r0 == 0) goto Lb
            goto L34
        Lb:
            android.content.ContentValues r3 = new android.content.ContentValues
            r3.<init>()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r18)
            java.lang.String r4 = "type"
            r3.put(r4, r0)
            java.lang.String r0 = "entry"
            r4 = r19
            r3.put(r0, r4)
            r4 = 5
            r5 = r2
            r6 = r4
        L23:
            if (r5 >= r4) goto L169
            r7 = 1
            r8 = 0
            android.database.sqlite.SQLiteDatabase r9 = r1.t()     // Catch: java.lang.Throwable -> Lf3 android.database.sqlite.SQLiteException -> Lf7 android.database.sqlite.SQLiteDatabaseLockedException -> L127 android.database.sqlite.SQLiteFullException -> L13b
            if (r9 != 0) goto L4a
            r1.f17810d = r7     // Catch: java.lang.Throwable -> L35 android.database.sqlite.SQLiteException -> L38 android.database.sqlite.SQLiteDatabaseLockedException -> L41 android.database.sqlite.SQLiteFullException -> L45
            if (r9 == 0) goto L34
            r9.close()
        L34:
            return r2
        L35:
            r0 = move-exception
            goto L15e
        L38:
            r0 = move-exception
            r16 = r2
            r19 = r7
            r10 = r8
        L3e:
            r8 = r9
            goto Lfd
        L41:
            r16 = r2
            goto L12a
        L45:
            r0 = move-exception
            r16 = r2
            goto L13f
        L4a:
            r9.beginTransaction()     // Catch: java.lang.Throwable -> L35 android.database.sqlite.SQLiteException -> L38 android.database.sqlite.SQLiteDatabaseLockedException -> L41 android.database.sqlite.SQLiteFullException -> Led
            java.lang.String r0 = "select count(1) from messages"
            android.database.Cursor r10 = r9.rawQuery(r0, r8)     // Catch: java.lang.Throwable -> L35 android.database.sqlite.SQLiteException -> L38 android.database.sqlite.SQLiteDatabaseLockedException -> L41 android.database.sqlite.SQLiteFullException -> Led
            if (r10 == 0) goto L74
            boolean r0 = r10.moveToFirst()     // Catch: java.lang.Throwable -> L60 android.database.sqlite.SQLiteException -> L64 android.database.sqlite.SQLiteDatabaseLockedException -> L6a android.database.sqlite.SQLiteFullException -> L6e
            if (r0 == 0) goto L74
            long r11 = r10.getLong(r2)     // Catch: java.lang.Throwable -> L60 android.database.sqlite.SQLiteException -> L64 android.database.sqlite.SQLiteDatabaseLockedException -> L6a android.database.sqlite.SQLiteFullException -> L6e
            goto L76
        L60:
            r0 = move-exception
        L61:
            r8 = r10
            goto L15e
        L64:
            r0 = move-exception
            r16 = r2
        L67:
            r19 = r7
            goto L3e
        L6a:
            r16 = r2
            goto Leb
        L6e:
            r0 = move-exception
            r16 = r2
        L71:
            r8 = r10
            goto L13f
        L74:
            r11 = 0
        L76:
            r13 = 100000(0x186a0, double:4.94066E-319)
            int r0 = (r11 > r13 ? 1 : (r11 == r13 ? 0 : -1))
            java.lang.String r13 = "messages"
            if (r0 < 0) goto Ld5
            Re.m0 r0 = r1.j()     // Catch: java.lang.Throwable -> L60 android.database.sqlite.SQLiteException -> L64 android.database.sqlite.SQLiteDatabaseLockedException -> L6a android.database.sqlite.SQLiteFullException -> Ld1
            Re.o0 r0 = r0.f17991f     // Catch: java.lang.Throwable -> L60 android.database.sqlite.SQLiteDatabaseLockedException -> L6a android.database.sqlite.SQLiteException -> Lc9 android.database.sqlite.SQLiteFullException -> Lcd
            java.lang.String r14 = "Data loss, local db full"
            r0.b(r14)     // Catch: java.lang.Throwable -> L60 android.database.sqlite.SQLiteException -> L64 android.database.sqlite.SQLiteDatabaseLockedException -> L6a android.database.sqlite.SQLiteFullException -> Ld1
            r14 = 100001(0x186a1, double:4.9407E-319)
            long r14 = r14 - r11
            java.lang.String r0 = "rowid in (select rowid from messages order by rowid asc limit ?)"
            java.lang.String r11 = java.lang.Long.toString(r14)     // Catch: java.lang.Throwable -> L60 android.database.sqlite.SQLiteException -> L64 android.database.sqlite.SQLiteDatabaseLockedException -> L6a android.database.sqlite.SQLiteFullException -> Ld1
            java.lang.String[] r11 = new java.lang.String[]{r11}     // Catch: java.lang.Throwable -> L60 android.database.sqlite.SQLiteException -> L64 android.database.sqlite.SQLiteDatabaseLockedException -> L6a android.database.sqlite.SQLiteFullException -> Ld1
            int r0 = r9.delete(r13, r0, r11)     // Catch: java.lang.Throwable -> L60 android.database.sqlite.SQLiteException -> L64 android.database.sqlite.SQLiteDatabaseLockedException -> L6a android.database.sqlite.SQLiteFullException -> Ld1
            long r11 = (long) r0     // Catch: java.lang.Throwable -> L60 android.database.sqlite.SQLiteException -> L64 android.database.sqlite.SQLiteDatabaseLockedException -> L6a android.database.sqlite.SQLiteFullException -> Ld1
            int r0 = (r11 > r14 ? 1 : (r11 == r14 ? 0 : -1))
            if (r0 == 0) goto Ld5
            Re.m0 r0 = r1.j()     // Catch: java.lang.Throwable -> L60 android.database.sqlite.SQLiteException -> L64 android.database.sqlite.SQLiteDatabaseLockedException -> L6a android.database.sqlite.SQLiteFullException -> Ld1
            Re.o0 r0 = r0.f17991f     // Catch: java.lang.Throwable -> L60 android.database.sqlite.SQLiteDatabaseLockedException -> L6a android.database.sqlite.SQLiteException -> Lc9 android.database.sqlite.SQLiteFullException -> Lcd
            r16 = r2
            java.lang.String r2 = "Different delete count than expected in local db. expected, received, difference"
            java.lang.Long r4 = java.lang.Long.valueOf(r14)     // Catch: java.lang.Throwable -> L60 android.database.sqlite.SQLiteException -> Lc3 android.database.sqlite.SQLiteFullException -> Lc5 android.database.sqlite.SQLiteDatabaseLockedException -> Leb
            r19 = r7
            java.lang.Long r7 = java.lang.Long.valueOf(r11)     // Catch: java.lang.Throwable -> L60 android.database.sqlite.SQLiteException -> Lbe android.database.sqlite.SQLiteFullException -> Lc1 android.database.sqlite.SQLiteDatabaseLockedException -> Leb
            long r14 = r14 - r11
            java.lang.Long r11 = java.lang.Long.valueOf(r14)     // Catch: java.lang.Throwable -> L60 android.database.sqlite.SQLiteException -> Lbe android.database.sqlite.SQLiteFullException -> Lc1 android.database.sqlite.SQLiteDatabaseLockedException -> Leb
            r0.d(r2, r4, r7, r11)     // Catch: java.lang.Throwable -> L60 android.database.sqlite.SQLiteException -> Lbe android.database.sqlite.SQLiteFullException -> Lc1 android.database.sqlite.SQLiteDatabaseLockedException -> Leb
            goto Ld9
        Lbe:
            r0 = move-exception
            goto L3e
        Lc1:
            r0 = move-exception
            goto L71
        Lc3:
            r0 = move-exception
            goto L67
        Lc5:
            r0 = move-exception
        Lc6:
            r19 = r7
            goto L71
        Lc9:
            r0 = move-exception
            r16 = r2
            goto L67
        Lcd:
            r0 = move-exception
            r16 = r2
            goto Lc6
        Ld1:
            r0 = move-exception
            r16 = r2
            goto Lc6
        Ld5:
            r16 = r2
            r19 = r7
        Ld9:
            r9.insertOrThrow(r13, r8, r3)     // Catch: java.lang.Throwable -> L60 android.database.sqlite.SQLiteException -> Lbe android.database.sqlite.SQLiteFullException -> Lc1 android.database.sqlite.SQLiteDatabaseLockedException -> Leb
            r9.setTransactionSuccessful()     // Catch: java.lang.Throwable -> L60 android.database.sqlite.SQLiteException -> Lbe android.database.sqlite.SQLiteFullException -> Lc1 android.database.sqlite.SQLiteDatabaseLockedException -> Leb
            r9.endTransaction()     // Catch: java.lang.Throwable -> L60 android.database.sqlite.SQLiteException -> Lbe android.database.sqlite.SQLiteFullException -> Lc1 android.database.sqlite.SQLiteDatabaseLockedException -> Leb
            if (r10 == 0) goto Le7
            r10.close()
        Le7:
            r9.close()
            return r19
        Leb:
            r8 = r10
            goto L12a
        Led:
            r0 = move-exception
            r16 = r2
            r19 = r7
            goto L13f
        Lf3:
            r0 = move-exception
            r9 = r8
            goto L15e
        Lf7:
            r0 = move-exception
            r16 = r2
            r19 = r7
            r10 = r8
        Lfd:
            if (r8 == 0) goto L10d
            boolean r2 = r8.inTransaction()     // Catch: java.lang.Throwable -> L109
            if (r2 == 0) goto L10d
            r8.endTransaction()     // Catch: java.lang.Throwable -> L109
            goto L10d
        L109:
            r0 = move-exception
            r9 = r8
            goto L61
        L10d:
            Re.m0 r2 = r1.j()     // Catch: java.lang.Throwable -> L109
            Re.o0 r2 = r2.f17991f     // Catch: java.lang.Throwable -> L109
            java.lang.String r4 = "Error writing entry to local database"
            r2.a(r0, r4)     // Catch: java.lang.Throwable -> L109
            r2 = r19
            r1.f17810d = r2     // Catch: java.lang.Throwable -> L109
            if (r10 == 0) goto L121
            r10.close()
        L121:
            if (r8 == 0) goto L157
            r8.close()
            goto L157
        L127:
            r16 = r2
            r9 = r8
        L12a:
            long r10 = (long) r6
            android.os.SystemClock.sleep(r10)     // Catch: java.lang.Throwable -> L35
            int r6 = r6 + 20
            if (r8 == 0) goto L135
            r8.close()
        L135:
            if (r9 == 0) goto L157
            r9.close()
            goto L157
        L13b:
            r0 = move-exception
            r16 = r2
            r9 = r8
        L13f:
            Re.m0 r2 = r1.j()     // Catch: java.lang.Throwable -> L35
            Re.o0 r2 = r2.f17991f     // Catch: java.lang.Throwable -> L35
            java.lang.String r4 = "Error writing entry; local database full"
            r2.a(r0, r4)     // Catch: java.lang.Throwable -> L35
            r2 = 1
            r1.f17810d = r2     // Catch: java.lang.Throwable -> L35
            if (r8 == 0) goto L152
            r8.close()
        L152:
            if (r9 == 0) goto L157
            r9.close()
        L157:
            int r5 = r5 + 1
            r2 = r16
            r4 = 5
            goto L23
        L15e:
            if (r8 == 0) goto L163
            r8.close()
        L163:
            if (r9 == 0) goto L168
            r9.close()
        L168:
            throw r0
        L169:
            r16 = r2
            Re.m0 r0 = r1.j()
            java.lang.String r1 = "Failed to write entry to local database"
            Re.o0 r0 = r0.f17987H
            r0.b(r1)
            return r16
    }

    public final void r() {
            r3 = this;
            r3.g()
            android.database.sqlite.SQLiteDatabase r0 = r3.t()     // Catch: android.database.sqlite.SQLiteException -> L22
            if (r0 == 0) goto L24
            java.lang.String r1 = "messages"
            r2 = 0
            int r0 = r0.delete(r1, r2, r2)     // Catch: android.database.sqlite.SQLiteException -> L22
            if (r0 <= 0) goto L24
            Re.m0 r1 = r3.j()     // Catch: android.database.sqlite.SQLiteException -> L22
            Re.o0 r1 = r1.f17987H     // Catch: android.database.sqlite.SQLiteException -> L22
            java.lang.String r2 = "Reset local analytics data. records"
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)     // Catch: android.database.sqlite.SQLiteException -> L22
            r1.a(r0, r2)     // Catch: android.database.sqlite.SQLiteException -> L22
            return
        L22:
            r0 = move-exception
            goto L25
        L24:
            return
        L25:
            Re.m0 r3 = r3.j()
            java.lang.String r1 = "Error resetting local analytics data. error"
            Re.o0 r3 = r3.f17991f
            r3.a(r0, r1)
            return
    }

    public final boolean s() {
            r10 = this;
            java.lang.String r0 = "Error deleting app launch break from local database"
            r10.g()
            boolean r1 = r10.f17810d
            r2 = 0
            if (r1 == 0) goto Lb
            goto L30
        Lb:
            Re.R0 r1 = r10.f18141a
            android.content.Context r1 = r1.f17583a
            java.lang.String r3 = "google_app_measurement_local.db"
            java.io.File r1 = r1.getDatabasePath(r3)
            boolean r1 = r1.exists()
            if (r1 != 0) goto L1c
            goto L30
        L1c:
            r1 = 5
            r4 = r1
            r3 = r2
        L1f:
            if (r3 >= r1) goto L95
            r5 = 1
            r6 = 0
            android.database.sqlite.SQLiteDatabase r6 = r10.t()     // Catch: java.lang.Throwable -> L31 android.database.sqlite.SQLiteException -> L33 android.database.sqlite.SQLiteFullException -> L35 android.database.sqlite.SQLiteDatabaseLockedException -> L70
            if (r6 != 0) goto L37
            r10.f17810d = r5     // Catch: java.lang.Throwable -> L31 android.database.sqlite.SQLiteException -> L33 android.database.sqlite.SQLiteFullException -> L35 android.database.sqlite.SQLiteDatabaseLockedException -> L70
            if (r6 == 0) goto L30
            r6.close()
        L30:
            return r2
        L31:
            r10 = move-exception
            goto L8f
        L33:
            r7 = move-exception
            goto L54
        L35:
            r7 = move-exception
            goto L7c
        L37:
            r6.beginTransaction()     // Catch: java.lang.Throwable -> L31 android.database.sqlite.SQLiteException -> L33 android.database.sqlite.SQLiteFullException -> L35 android.database.sqlite.SQLiteDatabaseLockedException -> L70
            java.lang.String r7 = "messages"
            java.lang.String r8 = "type == ?"
            r9 = 3
            java.lang.String r9 = java.lang.Integer.toString(r9)     // Catch: java.lang.Throwable -> L31 android.database.sqlite.SQLiteException -> L33 android.database.sqlite.SQLiteFullException -> L35 android.database.sqlite.SQLiteDatabaseLockedException -> L70
            java.lang.String[] r9 = new java.lang.String[]{r9}     // Catch: java.lang.Throwable -> L31 android.database.sqlite.SQLiteException -> L33 android.database.sqlite.SQLiteFullException -> L35 android.database.sqlite.SQLiteDatabaseLockedException -> L70
            r6.delete(r7, r8, r9)     // Catch: java.lang.Throwable -> L31 android.database.sqlite.SQLiteException -> L33 android.database.sqlite.SQLiteFullException -> L35 android.database.sqlite.SQLiteDatabaseLockedException -> L70
            r6.setTransactionSuccessful()     // Catch: java.lang.Throwable -> L31 android.database.sqlite.SQLiteException -> L33 android.database.sqlite.SQLiteFullException -> L35 android.database.sqlite.SQLiteDatabaseLockedException -> L70
            r6.endTransaction()     // Catch: java.lang.Throwable -> L31 android.database.sqlite.SQLiteException -> L33 android.database.sqlite.SQLiteFullException -> L35 android.database.sqlite.SQLiteDatabaseLockedException -> L70
            r6.close()
            return r5
        L54:
            if (r6 == 0) goto L5f
            boolean r8 = r6.inTransaction()     // Catch: java.lang.Throwable -> L31
            if (r8 == 0) goto L5f
            r6.endTransaction()     // Catch: java.lang.Throwable -> L31
        L5f:
            Re.m0 r8 = r10.j()     // Catch: java.lang.Throwable -> L31
            Re.o0 r8 = r8.f17991f     // Catch: java.lang.Throwable -> L31
            r8.a(r7, r0)     // Catch: java.lang.Throwable -> L31
            r10.f17810d = r5     // Catch: java.lang.Throwable -> L31
            if (r6 == 0) goto L8c
            r6.close()
            goto L8c
        L70:
            long r7 = (long) r4
            android.os.SystemClock.sleep(r7)     // Catch: java.lang.Throwable -> L31
            int r4 = r4 + 20
            if (r6 == 0) goto L8c
            r6.close()
            goto L8c
        L7c:
            Re.m0 r8 = r10.j()     // Catch: java.lang.Throwable -> L31
            Re.o0 r8 = r8.f17991f     // Catch: java.lang.Throwable -> L31
            r8.a(r7, r0)     // Catch: java.lang.Throwable -> L31
            r10.f17810d = r5     // Catch: java.lang.Throwable -> L31
            if (r6 == 0) goto L8c
            r6.close()
        L8c:
            int r3 = r3 + 1
            goto L1f
        L8f:
            if (r6 == 0) goto L94
            r6.close()
        L94:
            throw r10
        L95:
            Re.m0 r10 = r10.j()
            java.lang.String r0 = "Error deleting app launch break from local database in reasonable time"
            Re.o0 r10 = r10.f17994j
            r10.b(r0)
            return r2
    }

    public final android.database.sqlite.SQLiteDatabase t() throws android.database.sqlite.SQLiteException {
            r2 = this;
            boolean r0 = r2.f17810d
            r1 = 0
            if (r0 == 0) goto L6
            return r1
        L6:
            Re.d0 r0 = r2.f17809c
            android.database.sqlite.SQLiteDatabase r0 = r0.getWritableDatabase()
            if (r0 != 0) goto L12
            r0 = 1
            r2.f17810d = r0
            return r1
        L12:
            return r0
    }
}
