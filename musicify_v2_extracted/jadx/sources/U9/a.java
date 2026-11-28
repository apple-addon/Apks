package U9;

import F.C1093a;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.apple.android.music.figarometrics.events.CarPlaybackEvent;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class a extends SQLiteOpenHelper {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f22224a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f22225b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f22226c;

    public a(Context context) {
        super(context, "bookkeeper.db", (SQLiteDatabase.CursorFactory) null, 1);
        this.f22224a = "SELECT * FROM bookkeeperskeyvalue";
        this.f22225b = "SELECT * FROM bookkeepers WHERE reported==0";
        this.f22226c = "SELECT * FROM bookkeepers WHERE adamid IN ";
    }

    public static C1093a a(Cursor cursor) {
        C1093a c1093a = new C1093a();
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
                    b bVar = new b();
                    bVar.f22227a = string;
                    bVar.f22228b = j10;
                    bVar.f22229c = z10;
                    bVar.f22230d = j11;
                    bVar.a();
                    bVar.f22231e = j12;
                    c1093a.put(string, bVar);
                } while (cursor.moveToNext());
            }
            if (!cursor.isClosed()) {
                cursor.close();
                return c1093a;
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
        return c1093a;
    }

    public final long b() {
        Cursor cursorRawQuery = getReadableDatabase().rawQuery(this.f22224a, null);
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

    public final void c(b bVar) throws IllegalStateException {
        SQLiteDatabase writableDatabase = getWritableDatabase();
        String str = bVar.f22227a;
        writableDatabase.beginTransaction();
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.put("adamid", bVar.f22227a);
            contentValues.put("bookmarkTime", Long.valueOf(bVar.f22228b));
            contentValues.put("hasBeenPlayed", Boolean.valueOf(bVar.f22229c));
            contentValues.put(CarPlaybackEvent.KEY_PLAY_COUNT, Long.valueOf(bVar.f22230d));
            contentValues.put("timestamp", Long.valueOf(bVar.f22231e));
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
