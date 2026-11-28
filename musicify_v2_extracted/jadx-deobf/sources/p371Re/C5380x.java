package p371Re;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.text.TextUtils;
import com.google.android.gms.internal.measurement.AbstractC17128c0;
import java.io.File;
import java.util.Collections;
import java.util.HashSet;

/* JADX INFO: renamed from: Re.x */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5380x {
    /* JADX INFO: renamed from: a */
    public static HashSet m7982a(SQLiteDatabase sQLiteDatabase, String str) {
        HashSet hashSet = new HashSet();
        Cursor cursorRawQuery = sQLiteDatabase.rawQuery("SELECT * FROM " + str + " LIMIT 0", null);
        try {
            Collections.addAll(hashSet, cursorRawQuery.getColumnNames());
            return hashSet;
        } finally {
            cursorRawQuery.close();
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m7983b(C5315m0 c5315m0, SQLiteDatabase sQLiteDatabase) {
        String path = sQLiteDatabase.getPath();
        int i10 = AbstractC17128c0.f55141a;
        File file = new File(path);
        boolean readable = file.setReadable(false, false);
        C5327o0 c5327o0 = c5315m0.f18227j;
        if (!readable) {
            c5327o0.m7868b("Failed to turn off database read permission");
        }
        if (!file.setWritable(false, false)) {
            c5327o0.m7868b("Failed to turn off database write permission");
        }
        if (!file.setReadable(true, true)) {
            c5327o0.m7868b("Failed to turn on database read permission for owner");
        }
        if (file.setWritable(true, true)) {
            return;
        }
        c5327o0.m7868b("Failed to turn on database write permission for owner");
    }

    /* JADX INFO: renamed from: c */
    public static void m7984c(C5315m0 c5315m0, SQLiteDatabase sQLiteDatabase, String str, String str2, String str3, String[] strArr) throws SQLiteException {
        boolean zMoveToFirst;
        C5327o0 c5327o0 = c5315m0.f18227j;
        Cursor cursorQuery = null;
        try {
            try {
                cursorQuery = sQLiteDatabase.query("SQLITE_MASTER", new String[]{"name"}, "name=?", new String[]{str}, null, null, null);
                zMoveToFirst = cursorQuery.moveToFirst();
                cursorQuery.close();
            } catch (SQLiteException e10) {
                c5327o0.m7869c("Error querying for table", str, e10);
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                zMoveToFirst = false;
            }
            if (!zMoveToFirst) {
                sQLiteDatabase.execSQL(str2);
            }
            try {
                HashSet hashSetM7982a = m7982a(sQLiteDatabase, str);
                for (String str4 : str3.split(",")) {
                    if (!hashSetM7982a.remove(str4)) {
                        throw new SQLiteException("Table " + str + " is missing required column: " + str4);
                    }
                }
                if (strArr != null) {
                    for (int i10 = 0; i10 < strArr.length; i10 += 2) {
                        if (!hashSetM7982a.remove(strArr[i10])) {
                            sQLiteDatabase.execSQL(strArr[i10 + 1]);
                        }
                    }
                }
                if (hashSetM7982a.isEmpty()) {
                    return;
                }
                c5327o0.m7869c("Table has extra columns. table, columns", str, TextUtils.join(", ", hashSetM7982a));
            } catch (SQLiteException e11) {
                c5315m0.f18224f.m7867a(str, "Failed to verify columns on table that was just created");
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
