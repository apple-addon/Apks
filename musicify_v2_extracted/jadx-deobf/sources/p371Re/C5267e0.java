package p371Re;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteFullException;
import android.os.SystemClock;

/* JADX INFO: renamed from: Re.e0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5267e0 extends AbstractC5297j0 {

    /* JADX INFO: renamed from: e */
    public static final String[] f18039e = {"app_version", "ALTER TABLE messages ADD COLUMN app_version TEXT;", "app_version_int", "ALTER TABLE messages ADD COLUMN app_version_int INTEGER;"};

    /* JADX INFO: renamed from: c */
    public final C5261d0 f18040c;

    /* JADX INFO: renamed from: d */
    public boolean f18041d;

    public C5267e0(C5198R0 c5198r0) {
        super(c5198r0);
        this.f18040c = new C5261d0(this, this.f18376a.f17811a);
    }

    /* JADX INFO: renamed from: p */
    public static long m7724p(SQLiteDatabase sQLiteDatabase) {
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

    @Override // p371Re.AbstractC5297j0
    /* JADX INFO: renamed from: m */
    public final boolean mo7418m() {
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
    /* JADX INFO: renamed from: q */
    public final boolean m7725q(int i10, byte[] bArr) {
        SQLiteDatabase sQLiteDatabaseM7728t;
        boolean z10;
        boolean z11;
        Cursor cursorRawQuery;
        long j10;
        long j11;
        long jDelete;
        mo7517g();
        boolean z12 = false;
        z12 = false;
        if (!this.f18041d) {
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
                    sQLiteDatabaseM7728t = m7728t();
                    if (sQLiteDatabaseM7728t == null) {
                        try {
                            try {
                                try {
                                    this.f18041d = true;
                                    if (sQLiteDatabaseM7728t != null) {
                                        sQLiteDatabaseM7728t.close();
                                    }
                                } catch (SQLiteFullException e10) {
                                    e = e10;
                                    z10 = z12 ? 1 : 0;
                                    mo7589j().f18224f.m7867a(e, "Error writing entry; local database full");
                                    this.f18041d = true;
                                    if (cursor3 != null) {
                                        cursor3.close();
                                    }
                                    if (sQLiteDatabaseM7728t != null) {
                                        sQLiteDatabaseM7728t.close();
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
                            if (sQLiteDatabaseM7728t != null) {
                                sQLiteDatabaseM7728t.close();
                            }
                            i11++;
                            z12 = z10;
                        } catch (SQLiteException e11) {
                            e = e11;
                            z10 = z12 ? 1 : 0;
                            z11 = true;
                            cursorRawQuery = null;
                            sQLiteDatabase = sQLiteDatabaseM7728t;
                            if (sQLiteDatabase != null) {
                                try {
                                    if (sQLiteDatabase.inTransaction()) {
                                        sQLiteDatabase.endTransaction();
                                    }
                                } catch (Throwable th3) {
                                    th = th3;
                                    sQLiteDatabaseM7728t = sQLiteDatabase;
                                    cursor = cursorRawQuery;
                                    if (cursor != null) {
                                        cursor.close();
                                    }
                                    if (sQLiteDatabaseM7728t != null) {
                                        sQLiteDatabaseM7728t.close();
                                    }
                                    throw th;
                                }
                            }
                            mo7589j().f18224f.m7867a(e, "Error writing entry to local database");
                            this.f18041d = z11;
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
                            sQLiteDatabaseM7728t.beginTransaction();
                            cursorRawQuery = sQLiteDatabaseM7728t.rawQuery("select count(1) from messages", null);
                            if (cursorRawQuery == null) {
                                j10 = 0;
                                if (j10 >= 100000) {
                                    mo7589j().f18224f.m7868b("Data loss, local db full");
                                    j11 = 100001 - j10;
                                    jDelete = sQLiteDatabaseM7728t.delete("messages", "rowid in (select rowid from messages order by rowid asc limit ?)", new String[]{Long.toString(j11)});
                                    if (jDelete != j11) {
                                        C5327o0 c5327o0 = mo7589j().f18224f;
                                        z10 = z12 ? 1 : 0;
                                        z11 = true;
                                        c5327o0.m7870d("Different delete count than expected in local db. expected, received, difference", Long.valueOf(j11), Long.valueOf(jDelete), Long.valueOf(j11 - jDelete));
                                    } else {
                                        z10 = z12 ? 1 : 0;
                                        z11 = true;
                                    }
                                } else {
                                    z10 = z12 ? 1 : 0;
                                    z11 = true;
                                }
                                sQLiteDatabaseM7728t.insertOrThrow("messages", null, contentValues);
                                sQLiteDatabaseM7728t.setTransactionSuccessful();
                                sQLiteDatabaseM7728t.endTransaction();
                                if (cursorRawQuery != null) {
                                    cursorRawQuery.close();
                                }
                                sQLiteDatabaseM7728t.close();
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
                                                        mo7589j().f18224f.m7868b("Data loss, local db full");
                                                        j11 = 100001 - j10;
                                                        jDelete = sQLiteDatabaseM7728t.delete("messages", "rowid in (select rowid from messages order by rowid asc limit ?)", new String[]{Long.toString(j11)});
                                                        if (jDelete != j11) {
                                                            C5327o0 c5327o1 = mo7589j().f18224f;
                                                            z10 = z12 ? 1 : 0;
                                                            try {
                                                                try {
                                                                    z11 = true;
                                                                    try {
                                                                        c5327o1.m7870d("Different delete count than expected in local db. expected, received, difference", Long.valueOf(j11), Long.valueOf(jDelete), Long.valueOf(j11 - jDelete));
                                                                    } catch (SQLiteFullException e12) {
                                                                        e = e12;
                                                                        cursor3 = cursorRawQuery;
                                                                        mo7589j().f18224f.m7867a(e, "Error writing entry; local database full");
                                                                        this.f18041d = true;
                                                                        if (cursor3 != null) {
                                                                            cursor3.close();
                                                                        }
                                                                        if (sQLiteDatabaseM7728t != null) {
                                                                            sQLiteDatabaseM7728t.close();
                                                                        }
                                                                        i11++;
                                                                        z12 = z10;
                                                                    } catch (SQLiteException e13) {
                                                                        e = e13;
                                                                        sQLiteDatabase = sQLiteDatabaseM7728t;
                                                                        if (sQLiteDatabase != null) {
                                                                            if (sQLiteDatabase.inTransaction()) {
                                                                                sQLiteDatabase.endTransaction();
                                                                            }
                                                                        }
                                                                        mo7589j().f18224f.m7867a(e, "Error writing entry to local database");
                                                                        this.f18041d = z11;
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
                                                                    if (sQLiteDatabaseM7728t != null) {
                                                                        sQLiteDatabaseM7728t.close();
                                                                    }
                                                                    i11++;
                                                                    z12 = z10;
                                                                }
                                                            } catch (SQLiteFullException e14) {
                                                                e = e14;
                                                                cursor3 = cursorRawQuery;
                                                                mo7589j().f18224f.m7867a(e, "Error writing entry; local database full");
                                                                this.f18041d = true;
                                                                if (cursor3 != null) {
                                                                    cursor3.close();
                                                                }
                                                                if (sQLiteDatabaseM7728t != null) {
                                                                    sQLiteDatabaseM7728t.close();
                                                                }
                                                                i11++;
                                                                z12 = z10;
                                                            } catch (SQLiteException e15) {
                                                                e = e15;
                                                                z11 = true;
                                                                sQLiteDatabase = sQLiteDatabaseM7728t;
                                                                if (sQLiteDatabase != null) {
                                                                    if (sQLiteDatabase.inTransaction()) {
                                                                        sQLiteDatabase.endTransaction();
                                                                    }
                                                                }
                                                                mo7589j().f18224f.m7867a(e, "Error writing entry to local database");
                                                                this.f18041d = z11;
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
                                            sQLiteDatabaseM7728t.insertOrThrow("messages", null, contentValues);
                                            sQLiteDatabaseM7728t.setTransactionSuccessful();
                                            sQLiteDatabaseM7728t.endTransaction();
                                            if (cursorRawQuery != null) {
                                                cursorRawQuery.close();
                                            }
                                            sQLiteDatabaseM7728t.close();
                                            return z11;
                                        } catch (Throwable th4) {
                                            th = th4;
                                            cursor = cursorRawQuery;
                                            if (cursor != null) {
                                                cursor.close();
                                            }
                                            if (sQLiteDatabaseM7728t != null) {
                                                sQLiteDatabaseM7728t.close();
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
                                        if (sQLiteDatabaseM7728t != null) {
                                            sQLiteDatabaseM7728t.close();
                                        }
                                        i11++;
                                        z12 = z10;
                                    }
                                } catch (SQLiteFullException e19) {
                                    e = e19;
                                    z10 = z12 ? 1 : 0;
                                    cursor3 = cursorRawQuery;
                                    mo7589j().f18224f.m7867a(e, "Error writing entry; local database full");
                                    this.f18041d = true;
                                    if (cursor3 != null) {
                                        cursor3.close();
                                    }
                                    if (sQLiteDatabaseM7728t != null) {
                                        sQLiteDatabaseM7728t.close();
                                    }
                                    i11++;
                                    z12 = z10;
                                }
                            } catch (SQLiteException e20) {
                                e = e20;
                                z10 = z12 ? 1 : 0;
                                z11 = true;
                                sQLiteDatabase = sQLiteDatabaseM7728t;
                                if (sQLiteDatabase != null) {
                                    if (sQLiteDatabase.inTransaction()) {
                                        sQLiteDatabase.endTransaction();
                                    }
                                }
                                mo7589j().f18224f.m7867a(e, "Error writing entry to local database");
                                this.f18041d = z11;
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
                    sQLiteDatabaseM7728t = null;
                } catch (SQLiteFullException e22) {
                    e = e22;
                    z10 = z12 ? 1 : 0;
                    sQLiteDatabaseM7728t = null;
                } catch (SQLiteException e23) {
                    e = e23;
                    z10 = z12 ? 1 : 0;
                    z11 = true;
                    cursorRawQuery = null;
                } catch (Throwable th5) {
                    th = th5;
                    sQLiteDatabaseM7728t = null;
                }
                if (cursor != null) {
                    cursor.close();
                }
                if (sQLiteDatabaseM7728t != null) {
                    sQLiteDatabaseM7728t.close();
                }
                throw th;
            }
            boolean z13 = z12 ? 1 : 0;
            mo7589j().f18220H.m7868b("Failed to write entry to local database");
            return z13;
        }
        return z12;
    }

    /* JADX INFO: renamed from: r */
    public final void m7726r() {
        int iDelete;
        mo7517g();
        try {
            SQLiteDatabase sQLiteDatabaseM7728t = m7728t();
            if (sQLiteDatabaseM7728t == null || (iDelete = sQLiteDatabaseM7728t.delete("messages", null, null)) <= 0) {
                return;
            }
            mo7589j().f18220H.m7867a(Integer.valueOf(iDelete), "Reset local analytics data. records");
        } catch (SQLiteException e10) {
            mo7589j().f18224f.m7867a(e10, "Error resetting local analytics data. error");
        }
    }

    /* JADX INFO: renamed from: s */
    public final boolean m7727s() {
        mo7517g();
        if (!this.f18041d && this.f18376a.f17811a.getDatabasePath("google_app_measurement_local.db").exists()) {
            int i10 = 5;
            for (int i11 = 0; i11 < 5; i11++) {
                SQLiteDatabase sQLiteDatabase = null;
                try {
                    try {
                        try {
                            SQLiteDatabase sQLiteDatabaseM7728t = m7728t();
                            if (sQLiteDatabaseM7728t != null) {
                                sQLiteDatabaseM7728t.beginTransaction();
                                sQLiteDatabaseM7728t.delete("messages", "type == ?", new String[]{Integer.toString(3)});
                                sQLiteDatabaseM7728t.setTransactionSuccessful();
                                sQLiteDatabaseM7728t.endTransaction();
                                sQLiteDatabaseM7728t.close();
                                return true;
                            }
                            this.f18041d = true;
                            if (sQLiteDatabaseM7728t != null) {
                                sQLiteDatabaseM7728t.close();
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
                            mo7589j().f18224f.m7867a(e10, "Error deleting app launch break from local database");
                            this.f18041d = true;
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
                    mo7589j().f18224f.m7867a(e11, "Error deleting app launch break from local database");
                    this.f18041d = true;
                    if (0 != 0) {
                        sQLiteDatabase.close();
                    }
                }
            }
            mo7589j().f18227j.m7868b("Error deleting app launch break from local database in reasonable time");
            return false;
        }
        return false;
    }

    /* JADX INFO: renamed from: t */
    public final SQLiteDatabase m7728t() throws SQLiteException {
        if (this.f18041d) {
            return null;
        }
        SQLiteDatabase writableDatabase = this.f18040c.getWritableDatabase();
        if (writableDatabase != null) {
            return writableDatabase;
        }
        this.f18041d = true;
        return null;
    }
}
