package Re;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteFullException;
import android.os.SystemClock;

/* JADX INFO: renamed from: Re.e0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1907e0 extends AbstractC1932j0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String[] f17808e = {"app_version", "ALTER TABLE messages ADD COLUMN app_version TEXT;", "app_version_int", "ALTER TABLE messages ADD COLUMN app_version_int INTEGER;"};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C1902d0 f17809c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f17810d;

    public C1907e0(R0 r10) {
        super(r10);
        this.f17809c = new C1902d0(this, this.f18141a.f17583a);
    }

    public static long p(SQLiteDatabase sQLiteDatabase) {
        Cursor cursorQuery = null;
        try {
            cursorQuery = sQLiteDatabase.query("messages", new String[]{"rowid"}, "type=?", new String[]{"3"}, null, null, "rowid desc", "1");
            if (!cursorQuery.moveToFirst()) {
                cursorQuery.close();
                return -1L;
            }
            long j10 = cursorQuery.getLong(0);
            cursorQuery.close();
            return j10;
        } catch (Throwable th2) {
            if (cursorQuery == null) {
                throw th2;
            }
            cursorQuery.close();
            throw th2;
        }
    }

    @Override // Re.AbstractC1932j0
    public final boolean m() {
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x014f  */
    /* JADX WARN: Code duplicated, block: B:102:0x0154  */
    /* JADX WARN: Code duplicated, block: B:105:0x0160  */
    /* JADX WARN: Code duplicated, block: B:107:0x0165  */
    /* JADX WARN: Code duplicated, block: B:115:0x007f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:121:0x00ff A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:136:0x0157 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:138:0x0157 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:140:0x0157 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:37:0x0074  */
    /* JADX WARN: Code duplicated, block: B:44:0x00a1 A[Catch: all -> 0x0060, SQLiteException -> 0x0064, SQLiteDatabaseLockedException -> 0x006a, SQLiteFullException -> 0x00d1, TRY_LEAVE, TryCatch #0 {all -> 0x0060, blocks: (B:24:0x0055, B:26:0x005b, B:40:0x007f, B:41:0x0083, B:42:0x0085, B:44:0x00a1, B:45:0x00a5, B:47:0x00a9, B:49:0x00b1, B:65:0x00d9), top: B:112:0x0055 }] */
    /* JADX WARN: Code duplicated, block: B:64:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:67:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:80:0x0105 A[Catch: all -> 0x0109, TryCatch #10 {all -> 0x0109, blocks: (B:78:0x00ff, B:80:0x0105, B:83:0x010d), top: B:121:0x00ff }] */
    /* JADX WARN: Code duplicated, block: B:85:0x011e  */
    /* JADX WARN: Code duplicated, block: B:87:0x0123  */
    /* JADX WARN: Code duplicated, block: B:93:0x0132  */
    /* JADX WARN: Code duplicated, block: B:95:0x0137  */
    public final boolean q(int i10, byte[] bArr) {
        SQLiteDatabase sQLiteDatabaseT;
        boolean z10;
        boolean z11;
        Cursor cursorRawQuery;
        long j10;
        long j11;
        long jDelete;
        g();
        boolean z12 = false;
        z12 = false;
        if (!this.f17810d) {
            ContentValues contentValues = new ContentValues();
            contentValues.put("type", Integer.valueOf(i10));
            contentValues.put("entry", bArr);
            int i11 = 0;
            int i12 = 5;
            for (int i13 = 5; i11 < i13; i13 = 5) {
                Cursor cursor = null;
                cursor = null;
                cursor = null;
                cursor = null;
                cursor = null;
                Cursor cursor2 = null;
                Cursor cursor3 = null;
                SQLiteDatabase sQLiteDatabase = null;
                try {
                    sQLiteDatabaseT = t();
                    if (sQLiteDatabaseT == null) {
                        try {
                            try {
                                try {
                                    this.f17810d = true;
                                    if (sQLiteDatabaseT != null) {
                                        sQLiteDatabaseT.close();
                                    }
                                } catch (SQLiteFullException e10) {
                                    e = e10;
                                    z10 = z12 ? 1 : 0;
                                    j().f17991f.a(e, "Error writing entry; local database full");
                                    this.f17810d = true;
                                    if (cursor3 != null) {
                                        cursor3.close();
                                    }
                                    if (sQLiteDatabaseT != null) {
                                        sQLiteDatabaseT.close();
                                    }
                                    i11++;
                                    z12 = z10;
                                }
                            } catch (Throwable th2) {
                                th = th2;
                            }
                        } catch (SQLiteDatabaseLockedException unused) {
                            z10 = z12 ? 1 : 0;
                            SystemClock.sleep(i12);
                            i12 += 20;
                            if (cursor2 != null) {
                                cursor2.close();
                            }
                            if (sQLiteDatabaseT != null) {
                                sQLiteDatabaseT.close();
                            }
                            i11++;
                            z12 = z10;
                        } catch (SQLiteException e11) {
                            e = e11;
                            z10 = z12 ? 1 : 0;
                            z11 = true;
                            cursorRawQuery = null;
                            sQLiteDatabase = sQLiteDatabaseT;
                            if (sQLiteDatabase != null) {
                                try {
                                    if (sQLiteDatabase.inTransaction()) {
                                        sQLiteDatabase.endTransaction();
                                    }
                                } catch (Throwable th3) {
                                    th = th3;
                                    sQLiteDatabaseT = sQLiteDatabase;
                                    cursor = cursorRawQuery;
                                    if (cursor != null) {
                                        cursor.close();
                                    }
                                    if (sQLiteDatabaseT != null) {
                                        sQLiteDatabaseT.close();
                                    }
                                    throw th;
                                }
                            }
                            j().f17991f.a(e, "Error writing entry to local database");
                            this.f17810d = z11;
                            if (cursorRawQuery != null) {
                                cursorRawQuery.close();
                            }
                            if (sQLiteDatabase != null) {
                                sQLiteDatabase.close();
                            }
                            i11++;
                            z12 = z10;
                        }
                    } else {
                        try {
                            sQLiteDatabaseT.beginTransaction();
                            cursorRawQuery = sQLiteDatabaseT.rawQuery("select count(1) from messages", null);
                            if (cursorRawQuery == null) {
                                j10 = 0;
                                if (j10 >= 100000) {
                                    j().f17991f.b("Data loss, local db full");
                                    j11 = 100001 - j10;
                                    jDelete = sQLiteDatabaseT.delete("messages", "rowid in (select rowid from messages order by rowid asc limit ?)", new String[]{Long.toString(j11)});
                                    if (jDelete != j11) {
                                        C1957o0 c1957o0 = j().f17991f;
                                        z10 = z12 ? 1 : 0;
                                        z11 = true;
                                        c1957o0.d("Different delete count than expected in local db. expected, received, difference", Long.valueOf(j11), Long.valueOf(jDelete), Long.valueOf(j11 - jDelete));
                                    } else {
                                        z10 = z12 ? 1 : 0;
                                        z11 = true;
                                    }
                                } else {
                                    z10 = z12 ? 1 : 0;
                                    z11 = true;
                                }
                                sQLiteDatabaseT.insertOrThrow("messages", null, contentValues);
                                sQLiteDatabaseT.setTransactionSuccessful();
                                sQLiteDatabaseT.endTransaction();
                                if (cursorRawQuery != null) {
                                    cursorRawQuery.close();
                                }
                                sQLiteDatabaseT.close();
                                return z11;
                            }
                            try {
                                try {
                                    try {
                                        try {
                                            if (cursorRawQuery.moveToFirst()) {
                                                j10 = cursorRawQuery.getLong(z12 ? 1 : 0);
                                            } else {
                                                j10 = 0;
                                            }
                                            if (j10 >= 100000) {
                                                try {
                                                    try {
                                                        j().f17991f.b("Data loss, local db full");
                                                        j11 = 100001 - j10;
                                                        jDelete = sQLiteDatabaseT.delete("messages", "rowid in (select rowid from messages order by rowid asc limit ?)", new String[]{Long.toString(j11)});
                                                        if (jDelete != j11) {
                                                            C1957o0 c1957o1 = j().f17991f;
                                                            z10 = z12 ? 1 : 0;
                                                            try {
                                                                try {
                                                                    z11 = true;
                                                                    try {
                                                                        c1957o1.d("Different delete count than expected in local db. expected, received, difference", Long.valueOf(j11), Long.valueOf(jDelete), Long.valueOf(j11 - jDelete));
                                                                    } catch (SQLiteFullException e12) {
                                                                        e = e12;
                                                                        cursor3 = cursorRawQuery;
                                                                        j().f17991f.a(e, "Error writing entry; local database full");
                                                                        this.f17810d = true;
                                                                        if (cursor3 != null) {
                                                                            cursor3.close();
                                                                        }
                                                                        if (sQLiteDatabaseT != null) {
                                                                            sQLiteDatabaseT.close();
                                                                        }
                                                                        i11++;
                                                                        z12 = z10;
                                                                    } catch (SQLiteException e13) {
                                                                        e = e13;
                                                                        sQLiteDatabase = sQLiteDatabaseT;
                                                                        if (sQLiteDatabase != null) {
                                                                            if (sQLiteDatabase.inTransaction()) {
                                                                                sQLiteDatabase.endTransaction();
                                                                            }
                                                                        }
                                                                        j().f17991f.a(e, "Error writing entry to local database");
                                                                        this.f17810d = z11;
                                                                        if (cursorRawQuery != null) {
                                                                            cursorRawQuery.close();
                                                                        }
                                                                        if (sQLiteDatabase != null) {
                                                                            sQLiteDatabase.close();
                                                                        }
                                                                        i11++;
                                                                        z12 = z10;
                                                                    }
                                                                } catch (SQLiteDatabaseLockedException unused2) {
                                                                    cursor2 = cursorRawQuery;
                                                                    SystemClock.sleep(i12);
                                                                    i12 += 20;
                                                                    if (cursor2 != null) {
                                                                        cursor2.close();
                                                                    }
                                                                    if (sQLiteDatabaseT != null) {
                                                                        sQLiteDatabaseT.close();
                                                                    }
                                                                    i11++;
                                                                    z12 = z10;
                                                                }
                                                            } catch (SQLiteFullException e14) {
                                                                e = e14;
                                                                cursor3 = cursorRawQuery;
                                                                j().f17991f.a(e, "Error writing entry; local database full");
                                                                this.f17810d = true;
                                                                if (cursor3 != null) {
                                                                    cursor3.close();
                                                                }
                                                                if (sQLiteDatabaseT != null) {
                                                                    sQLiteDatabaseT.close();
                                                                }
                                                                i11++;
                                                                z12 = z10;
                                                            } catch (SQLiteException e15) {
                                                                e = e15;
                                                                z11 = true;
                                                                sQLiteDatabase = sQLiteDatabaseT;
                                                                if (sQLiteDatabase != null) {
                                                                    if (sQLiteDatabase.inTransaction()) {
                                                                        sQLiteDatabase.endTransaction();
                                                                    }
                                                                }
                                                                j().f17991f.a(e, "Error writing entry to local database");
                                                                this.f17810d = z11;
                                                                if (cursorRawQuery != null) {
                                                                    cursorRawQuery.close();
                                                                }
                                                                if (sQLiteDatabase != null) {
                                                                    sQLiteDatabase.close();
                                                                }
                                                                i11++;
                                                                z12 = z10;
                                                            }
                                                        } else {
                                                            z10 = z12 ? 1 : 0;
                                                            z11 = true;
                                                        }
                                                    } catch (SQLiteFullException e16) {
                                                        e = e16;
                                                        z10 = z12 ? 1 : 0;
                                                    } catch (SQLiteException e17) {
                                                        e = e17;
                                                        z10 = z12 ? 1 : 0;
                                                    }
                                                } catch (SQLiteFullException e18) {
                                                    e = e18;
                                                    z10 = z12 ? 1 : 0;
                                                }
                                            } else {
                                                z10 = z12 ? 1 : 0;
                                                z11 = true;
                                            }
                                            sQLiteDatabaseT.insertOrThrow("messages", null, contentValues);
                                            sQLiteDatabaseT.setTransactionSuccessful();
                                            sQLiteDatabaseT.endTransaction();
                                            if (cursorRawQuery != null) {
                                                cursorRawQuery.close();
                                            }
                                            sQLiteDatabaseT.close();
                                            return z11;
                                        } catch (Throwable th4) {
                                            th = th4;
                                            cursor = cursorRawQuery;
                                            if (cursor != null) {
                                                cursor.close();
                                            }
                                            if (sQLiteDatabaseT != null) {
                                                sQLiteDatabaseT.close();
                                            }
                                            throw th;
                                        }
                                    } catch (SQLiteDatabaseLockedException unused3) {
                                        z10 = z12 ? 1 : 0;
                                        cursor2 = cursorRawQuery;
                                        SystemClock.sleep(i12);
                                        i12 += 20;
                                        if (cursor2 != null) {
                                            cursor2.close();
                                        }
                                        if (sQLiteDatabaseT != null) {
                                            sQLiteDatabaseT.close();
                                        }
                                        i11++;
                                        z12 = z10;
                                    }
                                } catch (SQLiteFullException e19) {
                                    e = e19;
                                    z10 = z12 ? 1 : 0;
                                    cursor3 = cursorRawQuery;
                                    j().f17991f.a(e, "Error writing entry; local database full");
                                    this.f17810d = true;
                                    if (cursor3 != null) {
                                        cursor3.close();
                                    }
                                    if (sQLiteDatabaseT != null) {
                                        sQLiteDatabaseT.close();
                                    }
                                    i11++;
                                    z12 = z10;
                                }
                            } catch (SQLiteException e20) {
                                e = e20;
                                z10 = z12 ? 1 : 0;
                                z11 = true;
                                sQLiteDatabase = sQLiteDatabaseT;
                                if (sQLiteDatabase != null) {
                                    if (sQLiteDatabase.inTransaction()) {
                                        sQLiteDatabase.endTransaction();
                                    }
                                }
                                j().f17991f.a(e, "Error writing entry to local database");
                                this.f17810d = z11;
                                if (cursorRawQuery != null) {
                                    cursorRawQuery.close();
                                }
                                if (sQLiteDatabase != null) {
                                    sQLiteDatabase.close();
                                }
                                i11++;
                                z12 = z10;
                            }
                        } catch (SQLiteFullException e21) {
                            e = e21;
                            z10 = z12 ? 1 : 0;
                        }
                    }
                } catch (SQLiteDatabaseLockedException unused4) {
                    z10 = z12 ? 1 : 0;
                    sQLiteDatabaseT = null;
                } catch (SQLiteFullException e22) {
                    e = e22;
                    z10 = z12 ? 1 : 0;
                    sQLiteDatabaseT = null;
                } catch (SQLiteException e23) {
                    e = e23;
                    z10 = z12 ? 1 : 0;
                    z11 = true;
                    cursorRawQuery = null;
                } catch (Throwable th5) {
                    th = th5;
                    sQLiteDatabaseT = null;
                }
                if (cursor != null) {
                    cursor.close();
                }
                if (sQLiteDatabaseT != null) {
                    sQLiteDatabaseT.close();
                }
                throw th;
            }
            boolean z13 = z12 ? 1 : 0;
            j().f17987H.b("Failed to write entry to local database");
            return z13;
        }
        return z12;
    }

    public final void r() {
        int iDelete;
        g();
        try {
            SQLiteDatabase sQLiteDatabaseT = t();
            if (sQLiteDatabaseT == null || (iDelete = sQLiteDatabaseT.delete("messages", null, null)) <= 0) {
                return;
            }
            j().f17987H.a(Integer.valueOf(iDelete), "Reset local analytics data. records");
        } catch (SQLiteException e10) {
            j().f17991f.a(e10, "Error resetting local analytics data. error");
        }
    }

    public final boolean s() {
        g();
        if (!this.f17810d && this.f18141a.f17583a.getDatabasePath("google_app_measurement_local.db").exists()) {
            int i10 = 5;
            for (int i11 = 0; i11 < 5; i11++) {
                SQLiteDatabase sQLiteDatabase = null;
                try {
                    try {
                        try {
                            SQLiteDatabase sQLiteDatabaseT = t();
                            if (sQLiteDatabaseT != null) {
                                sQLiteDatabaseT.beginTransaction();
                                sQLiteDatabaseT.delete("messages", "type == ?", new String[]{Integer.toString(3)});
                                sQLiteDatabaseT.setTransactionSuccessful();
                                sQLiteDatabaseT.endTransaction();
                                sQLiteDatabaseT.close();
                                return true;
                            }
                            this.f17810d = true;
                            if (sQLiteDatabaseT != null) {
                                sQLiteDatabaseT.close();
                            }
                        } catch (SQLiteException e10) {
                            if (0 != 0) {
                                try {
                                    if (sQLiteDatabase.inTransaction()) {
                                        sQLiteDatabase.endTransaction();
                                    }
                                } catch (Throwable th2) {
                                    if (0 != 0) {
                                        sQLiteDatabase.close();
                                    }
                                    throw th2;
                                }
                            }
                            j().f17991f.a(e10, "Error deleting app launch break from local database");
                            this.f17810d = true;
                            if (0 != 0) {
                                sQLiteDatabase.close();
                            }
                        }
                    } catch (SQLiteDatabaseLockedException unused) {
                        SystemClock.sleep(i10);
                        i10 += 20;
                        if (0 != 0) {
                            sQLiteDatabase.close();
                        }
                    }
                } catch (SQLiteFullException e11) {
                    j().f17991f.a(e11, "Error deleting app launch break from local database");
                    this.f17810d = true;
                    if (0 != 0) {
                        sQLiteDatabase.close();
                    }
                }
            }
            j().f17994j.b("Error deleting app launch break from local database in reasonable time");
            return false;
        }
        return false;
    }

    public final SQLiteDatabase t() throws SQLiteException {
        if (this.f17810d) {
            return null;
        }
        SQLiteDatabase writableDatabase = this.f17809c.getWritableDatabase();
        if (writableDatabase != null) {
            return writableDatabase;
        }
        this.f17810d = true;
        return null;
    }
}
