package G3;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String[] f4577c = {"name", "length", "last_touch_timestamp"};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final E3.b f4578a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f4579b;

    public e(E3.b bVar) {
        this.f4578a = bVar;
    }

    public final HashMap a() throws E3.a {
        try {
            this.f4579b.getClass();
            Cursor cursorQuery = this.f4578a.getReadableDatabase().query(this.f4579b, f4577c, null, null, null, null, null);
            try {
                HashMap map = new HashMap(cursorQuery.getCount());
                while (cursorQuery.moveToNext()) {
                    String string = cursorQuery.getString(0);
                    string.getClass();
                    map.put(string, new d(cursorQuery.getLong(1), cursorQuery.getLong(2)));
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
            throw new E3.a(e10);
        }
    }

    public final void b(long j10) throws E3.a {
        E3.b bVar = this.f4578a;
        try {
            String hexString = Long.toHexString(j10);
            this.f4579b = "ExoPlayerCacheFileMetadata" + hexString;
            if (E3.c.a(bVar.getReadableDatabase(), 2, hexString) != 1) {
                SQLiteDatabase writableDatabase = bVar.getWritableDatabase();
                writableDatabase.beginTransactionNonExclusive();
                try {
                    E3.c.b(writableDatabase, 2, hexString);
                    writableDatabase.execSQL("DROP TABLE IF EXISTS " + this.f4579b);
                    writableDatabase.execSQL("CREATE TABLE " + this.f4579b + " (name TEXT PRIMARY KEY NOT NULL,length INTEGER NOT NULL,last_touch_timestamp INTEGER NOT NULL)");
                    writableDatabase.setTransactionSuccessful();
                } finally {
                    writableDatabase.endTransaction();
                }
            }
        } catch (SQLException e10) {
            throw new E3.a(e10);
        }
    }

    public final void c(Set<String> set) throws E3.a {
        this.f4579b.getClass();
        try {
            SQLiteDatabase writableDatabase = this.f4578a.getWritableDatabase();
            writableDatabase.beginTransactionNonExclusive();
            try {
                Iterator<String> it = set.iterator();
                while (it.hasNext()) {
                    writableDatabase.delete(this.f4579b, "name = ?", new String[]{it.next()});
                }
                writableDatabase.setTransactionSuccessful();
            } finally {
                writableDatabase.endTransaction();
            }
        } catch (SQLException e10) {
            throw new E3.a(e10);
        }
    }

    public final void d(String str, long j10, long j11) throws E3.a {
        this.f4579b.getClass();
        try {
            SQLiteDatabase writableDatabase = this.f4578a.getWritableDatabase();
            ContentValues contentValues = new ContentValues();
            contentValues.put("name", str);
            contentValues.put("length", Long.valueOf(j10));
            contentValues.put("last_touch_timestamp", Long.valueOf(j11));
            writableDatabase.replaceOrThrow(this.f4579b, null, contentValues);
        } catch (SQLException e10) {
            throw new E3.a(e10);
        }
    }
}
