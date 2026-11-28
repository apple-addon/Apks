package p428U9;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.apple.android.music.figarometrics.events.CarPlaybackEvent;
import p108F.C1199a;

/* JADX INFO: renamed from: U9.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6672a extends SQLiteOpenHelper {

    /* JADX INFO: renamed from: a */
    public final String f22510a;

    /* JADX INFO: renamed from: b */
    public final String f22511b;

    /* JADX INFO: renamed from: c */
    public final String f22512c;

    public C6672a(Context context) {
        super(context, "bookkeeper.db", (SQLiteDatabase.CursorFactory) null, 1);
        this.f22510a = "SELECT * FROM bookkeeperskeyvalue";
        this.f22511b = "SELECT * FROM bookkeepers WHERE reported==0";
        this.f22512c = "SELECT * FROM bookkeepers WHERE adamid IN ";
    }

    /* JADX INFO: renamed from: a */
    public static C1199a m9033a(Cursor cursor) {
        C1199a c1199a = new C1199a();
        try {
            if (cursor.moveToFirst()) {
                do {
                    String string = cursor.getString(cursor.getColumnIndex("adamid"));
                    long j10 = cursor.getLong(cursor.getColumnIndex("bookmarkTime"));
                    boolean z10 = true;
                    if (cursor.getInt(cursor.getColumnIndex("hasBeenPlayed")) != 1) {
                        z10 = false;
                    }
                    long j11 = cursor.getLong(cursor.getColumnIndex(CarPlaybackEvent.KEY_PLAY_COUNT));
                    long j12 = cursor.getLong(cursor.getColumnIndex("timestamp"));
                    C6673b c6673b = new C6673b();
                    c6673b.f22513a = string;
                    c6673b.f22514b = j10;
                    c6673b.f22515c = z10;
                    c6673b.f22516d = j11;
                    c6673b.m9036a();
                    c6673b.f22517e = j12;
                    c1199a.put(string, c6673b);
                } while (cursor.moveToNext());
            }
            if (!cursor.isClosed()) {
                cursor.close();
                return c1199a;
            }
        } catch (Exception unused) {
            if (cursor != null && !cursor.isClosed()) {
                cursor.close();
            }
        } catch (Throwable th2) {
            if (cursor != null && !cursor.isClosed()) {
                cursor.close();
            }
            throw th2;
        }
        return c1199a;
    }

    /* JADX INFO: renamed from: b */
    public final long m9034b() {
        Cursor cursorRawQuery = getReadableDatabase().rawQuery(this.f22510a, null);
        String string = "0";
        try {
            try {
                if (cursorRawQuery.getCount() > 0 && cursorRawQuery.moveToFirst()) {
                    string = cursorRawQuery.getString(cursorRawQuery.getColumnIndex("value"));
                }
                if (!cursorRawQuery.isClosed()) {
                    cursorRawQuery.close();
                }
            } catch (Exception e10) {
                e10.toString();
                if (!cursorRawQuery.isClosed()) {
                }
            }
            return Long.valueOf(string).longValue();
        } catch (Throwable th2) {
            if (!cursorRawQuery.isClosed()) {
                cursorRawQuery.close();
            }
            throw th2;
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m9035c(C6673b c6673b) throws IllegalStateException {
        SQLiteDatabase writableDatabase = getWritableDatabase();
        String str = c6673b.f22513a;
        writableDatabase.beginTransaction();
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.put("adamid", c6673b.f22513a);
            contentValues.put("bookmarkTime", Long.valueOf(c6673b.f22514b));
            contentValues.put("hasBeenPlayed", Boolean.valueOf(c6673b.f22515c));
            contentValues.put(CarPlaybackEvent.KEY_PLAY_COUNT, Long.valueOf(c6673b.f22516d));
            contentValues.put("timestamp", Long.valueOf(c6673b.f22517e));
            contentValues.put("reported", (Integer) 1);
            writableDatabase.replace("bookkeepers", null, contentValues);
            writableDatabase.setTransactionSuccessful();
        } catch (Exception unused) {
        } finally {
            writableDatabase.endTransaction();
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onCreate(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS bookkeepers (adamid TEXT PRIMARY KEY, bookmarkTime INTEGER DEFAULT 0, hasBeenPlayed INTEGER DEFAULT 0, playCount INTEGER DEFAULT 0, timestamp INTEGER DEFAULT 0, reported INTEGER DEFAULT 0, created_at timestamp NOT NULL DEFAULT current_timestamp);");
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS bookkeeperskeyvalue (key TEXT PRIMARY KEY, value TEXT );");
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onUpgrade(SQLiteDatabase sQLiteDatabase, int i10, int i11) {
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS bookkeepers");
        onCreate(sQLiteDatabase);
    }
}
