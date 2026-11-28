package p133G3;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;
import p091E3.C0995a;
import p091E3.C0996b;
import p091E3.C0997c;

/* JADX INFO: renamed from: G3.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1490e {

    /* JADX INFO: renamed from: c */
    public static final String[] f4598c = {"name", "length", "last_touch_timestamp"};

    /* JADX INFO: renamed from: a */
    public final C0996b f4599a;

    /* JADX INFO: renamed from: b */
    public String f4600b;

    public C1490e(C0996b c0996b) {
        this.f4599a = c0996b;
    }

    /* JADX INFO: renamed from: a */
    public final HashMap m2556a() throws C0995a {
        try {
            this.f4600b.getClass();
            Cursor cursorQuery = this.f4599a.getReadableDatabase().query(this.f4600b, f4598c, null, null, null, null, null);
            try {
                HashMap map = new HashMap(cursorQuery.getCount());
                while (cursorQuery.moveToNext()) {
                    String string = cursorQuery.getString(0);
                    string.getClass();
                    map.put(string, new C1489d(cursorQuery.getLong(1), cursorQuery.getLong(2)));
                }
                cursorQuery.close();
                return map;
            } catch (Throwable th2) {
                if (cursorQuery == null) {
                    throw th2;
                }
                try {
                    cursorQuery.close();
                    throw th2;
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                    throw th2;
                }
            }
        } catch (SQLException e10) {
            throw new C0995a(e10);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m2557b(long j10) throws C0995a {
        C0996b c0996b = this.f4599a;
        try {
            String hexString = Long.toHexString(j10);
            this.f4600b = "ExoPlayerCacheFileMetadata" + hexString;
            if (C0997c.m1715a(c0996b.getReadableDatabase(), 2, hexString) != 1) {
                SQLiteDatabase writableDatabase = c0996b.getWritableDatabase();
                writableDatabase.beginTransactionNonExclusive();
                try {
                    C0997c.m1716b(writableDatabase, 2, hexString);
                    writableDatabase.execSQL("DROP TABLE IF EXISTS " + this.f4600b);
                    writableDatabase.execSQL("CREATE TABLE " + this.f4600b + " (name TEXT PRIMARY KEY NOT NULL,length INTEGER NOT NULL,last_touch_timestamp INTEGER NOT NULL)");
                    writableDatabase.setTransactionSuccessful();
                } finally {
                    writableDatabase.endTransaction();
                }
            }
        } catch (SQLException e10) {
            throw new C0995a(e10);
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m2558c(Set<String> set) throws C0995a {
        this.f4600b.getClass();
        try {
            SQLiteDatabase writableDatabase = this.f4599a.getWritableDatabase();
            writableDatabase.beginTransactionNonExclusive();
            try {
                Iterator<String> it = set.iterator();
                while (it.hasNext()) {
                    writableDatabase.delete(this.f4600b, "name = ?", new String[]{it.next()});
                }
                writableDatabase.setTransactionSuccessful();
            } finally {
                writableDatabase.endTransaction();
            }
        } catch (SQLException e10) {
            throw new C0995a(e10);
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m2559d(String str, long j10, long j11) throws C0995a {
        this.f4600b.getClass();
        try {
            SQLiteDatabase writableDatabase = this.f4599a.getWritableDatabase();
            ContentValues contentValues = new ContentValues();
            contentValues.put("name", str);
            contentValues.put("length", Long.valueOf(j10));
            contentValues.put("last_touch_timestamp", Long.valueOf(j11));
            writableDatabase.replaceOrThrow(this.f4600b, null, contentValues);
        } catch (SQLException e10) {
            throw new C0995a(e10);
        }
    }
}
