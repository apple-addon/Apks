package p282N8;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.apple.android.music.figarometrics.events.Event;
import com.apple.android.music.mediaapi.models.RadioStation;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import p302O8.C4408b;

/* JADX INFO: renamed from: N8.n */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3942n extends SQLiteOpenHelper {
    /* JADX INFO: renamed from: a */
    public final void m6048a(ArrayList arrayList) {
        SQLiteDatabase writableDatabase = getWritableDatabase();
        writableDatabase.beginTransaction();
        try {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                writableDatabase.delete(RadioStation.Relationship.EVENTS, "_id=?", new String[]{String.valueOf(((Integer) it.next()).intValue())});
            }
            writableDatabase.setTransactionSuccessful();
        } catch (Exception unused) {
        } finally {
            writableDatabase.endTransaction();
        }
    }

    /* JADX INFO: renamed from: b */
    public final LinkedHashMap m6049b() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Cursor cursorRawQuery = getReadableDatabase().rawQuery("SELECT _id, body FROM events WHERE reported==0 ORDER BY created_at ASC LIMIT 100", null);
        try {
            if (cursorRawQuery.moveToFirst()) {
                do {
                    int i10 = cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("_id"));
                    linkedHashMap.put(Integer.valueOf(i10), C4408b.m6744c(cursorRawQuery.getString(cursorRawQuery.getColumnIndex(TtmlNode.TAG_BODY))));
                } while (cursorRawQuery.moveToNext());
            }
            if (!cursorRawQuery.isClosed()) {
                cursorRawQuery.close();
                return linkedHashMap;
            }
        } catch (Exception unused) {
            if (cursorRawQuery != null && !cursorRawQuery.isClosed()) {
                cursorRawQuery.close();
            }
        } catch (Throwable th2) {
            if (cursorRawQuery != null && !cursorRawQuery.isClosed()) {
                cursorRawQuery.close();
            }
            throw th2;
        }
        return linkedHashMap;
    }

    /* JADX INFO: renamed from: c */
    public final void m6050c(Event event) throws IllegalStateException {
        SQLiteDatabase writableDatabase = getWritableDatabase();
        String strM6745d = C4408b.m6745d(event.getEventData());
        writableDatabase.beginTransaction();
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.put(TtmlNode.TAG_BODY, strM6745d);
            writableDatabase.insertOrThrow(RadioStation.Relationship.EVENTS, null, contentValues);
            writableDatabase.setTransactionSuccessful();
        } catch (Exception unused) {
        } finally {
            writableDatabase.endTransaction();
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onCreate(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS events (_id INTEGER PRIMARY KEY, body BLOB, reported INTEGER DEFAULT 0, created_at timestamp NOT NULL DEFAULT current_timestamp);");
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onUpgrade(SQLiteDatabase sQLiteDatabase, int i10, int i11) {
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS events");
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS events (_id INTEGER PRIMARY KEY, body BLOB, reported INTEGER DEFAULT 0, created_at timestamp NOT NULL DEFAULT current_timestamp);");
    }
}
