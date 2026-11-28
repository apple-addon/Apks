package p091E3;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.DatabaseUtils;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import p047C3.C0519d0;
import p987z3.C25745x;

/* JADX INFO: renamed from: E3.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C0997c {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int f3180a = 0;

    static {
        C25745x.m32169a("media3.database");
    }

    /* JADX INFO: renamed from: a */
    public static int m1715a(SQLiteDatabase sQLiteDatabase, int i10, String str) throws C0995a {
        try {
            int i11 = C0519d0.f1713a;
            if (!(DatabaseUtils.queryNumEntries(sQLiteDatabase, "sqlite_master", "tbl_name = ?", new String[]{"ExoPlayerVersions"}) > 0)) {
                return -1;
            }
            Cursor cursorQuery = sQLiteDatabase.query("ExoPlayerVersions", new String[]{"version"}, "feature = ? AND instance_uid = ?", new String[]{Integer.toString(i10), str}, null, null, null);
            try {
                if (cursorQuery.getCount() == 0) {
                    cursorQuery.close();
                    return -1;
                }
                cursorQuery.moveToNext();
                int i12 = cursorQuery.getInt(0);
                cursorQuery.close();
                return i12;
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
            throw new C0995a(e);
        } catch (SQLException e10) {
            throw new C0995a(e10);
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m1716b(SQLiteDatabase sQLiteDatabase, int i10, String str) throws C0995a {
        try {
            sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS ExoPlayerVersions (feature INTEGER NOT NULL,instance_uid TEXT NOT NULL,version INTEGER NOT NULL,PRIMARY KEY (feature, instance_uid))");
            ContentValues contentValues = new ContentValues();
            contentValues.put("feature", Integer.valueOf(i10));
            contentValues.put("instance_uid", str);
            contentValues.put("version", (Integer) 1);
            sQLiteDatabase.replaceOrThrow("ExoPlayerVersions", null, contentValues);
        } catch (SQLException e10) {
            throw new C0995a(e10);
        }
    }
}
