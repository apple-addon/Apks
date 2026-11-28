package Re;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.text.TextUtils;
import com.google.android.gms.internal.measurement.AbstractC4574c0;
import java.io.File;
import java.util.Collections;
import java.util.HashSet;

/* JADX INFO: renamed from: Re.x, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C2000x {
    public static HashSet a(SQLiteDatabase sQLiteDatabase, String str) {
        HashSet hashSet = new HashSet();
        Cursor cursorRawQuery = sQLiteDatabase.rawQuery("SELECT * FROM " + str + " LIMIT 0", null);
        try {
            Collections.addAll(hashSet, cursorRawQuery.getColumnNames());
            return hashSet;
        } finally {
            cursorRawQuery.close();
        }
    }

    public static void b(C1947m0 c1947m0, SQLiteDatabase sQLiteDatabase) {
        String path = sQLiteDatabase.getPath();
        int i10 = AbstractC4574c0.f53697a;
        File file = new File(path);
        boolean readable = file.setReadable(false, false);
        C1957o0 c1957o0 = c1947m0.f17994j;
        if (!readable) {
            c1957o0.b("Failed to turn off database read permission");
        }
        if (!file.setWritable(false, false)) {
            c1957o0.b("Failed to turn off database write permission");
        }
        if (!file.setReadable(true, true)) {
            c1957o0.b("Failed to turn on database read permission for owner");
        }
        if (file.setWritable(true, true)) {
            return;
        }
        c1957o0.b("Failed to turn on database write permission for owner");
    }

    public static void c(C1947m0 c1947m0, SQLiteDatabase sQLiteDatabase, String str, String str2, String str3, String[] strArr) throws SQLiteException {
        boolean zMoveToFirst;
        C1957o0 c1957o0 = c1947m0.f17994j;
        Cursor cursorQuery = null;
        try {
            try {
                cursorQuery = sQLiteDatabase.query("SQLITE_MASTER", new String[]{"name"}, "name=?", new String[]{str}, null, null, null);
                zMoveToFirst = cursorQuery.moveToFirst();
                cursorQuery.close();
            } catch (SQLiteException e10) {
                c1957o0.c("Error querying for table", str, e10);
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                zMoveToFirst = false;
            }
            if (!zMoveToFirst) {
                sQLiteDatabase.execSQL(str2);
            }
            try {
                HashSet hashSetA = a(sQLiteDatabase, str);
                for (String str4 : str3.split(",")) {
                    if (!hashSetA.remove(str4)) {
                        throw new SQLiteException("Table " + str + " is missing required column: " + str4);
                    }
                }
                if (strArr != null) {
                    for (int i10 = 0; i10 < strArr.length; i10 += 2) {
                        if (!hashSetA.remove(strArr[i10])) {
                            sQLiteDatabase.execSQL(strArr[i10 + 1]);
                        }
                    }
                }
                if (hashSetA.isEmpty()) {
                    return;
                }
                c1957o0.c("Table has extra columns. table, columns", str, TextUtils.join(", ", hashSetA));
            } catch (SQLiteException e11) {
                c1947m0.f17991f.a(str, "Failed to verify columns on table that was just created");
                throw e11;
            }
        } catch (Throwable th2) {
            if (cursorQuery == null) {
                throw th2;
            }
            cursorQuery.close();
            throw th2;
        }
    }
}
