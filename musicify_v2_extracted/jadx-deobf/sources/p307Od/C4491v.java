package p307Od;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import java.util.Arrays;
import java.util.List;
import javax.inject.Inject;
import javax.inject.Named;
import p000A.C0004e;

/* JADX INFO: renamed from: Od.v */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C4491v extends SQLiteOpenHelper {

    /* JADX INFO: renamed from: c */
    public static final String f15236c = "INSERT INTO global_log_event_state VALUES (" + System.currentTimeMillis() + ")";

    /* JADX INFO: renamed from: d */
    public static final int f15237d = 7;

    /* JADX INFO: renamed from: e */
    public static final List<a> f15238e = Arrays.asList(new C4484o(), new C4485p(), new C4486q(), new C4487r(), new C4488s(), new C4489t(), new C4490u());

    /* JADX INFO: renamed from: a */
    public final int f15239a;

    /* JADX INFO: renamed from: b */
    public boolean f15240b;

    /* JADX INFO: renamed from: Od.v$a */
    /* JADX INFO: compiled from: MusicApp */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo6823a(SQLiteDatabase sQLiteDatabase);
    }

    @Inject
    public C4491v(@Named int i10, Context context, @Named String str) {
        super(context, str, (SQLiteDatabase.CursorFactory) null, i10);
        this.f15240b = false;
        this.f15239a = i10;
    }

    /* JADX INFO: renamed from: a */
    public static void m6824a(SQLiteDatabase sQLiteDatabase, int i10, int i11) {
        List<a> list = f15238e;
        if (i11 <= list.size()) {
            while (i10 < i11) {
                list.get(i10).mo6823a(sQLiteDatabase);
                i10++;
            }
        } else {
            StringBuilder sbM31d = C0004e.m31d("Migration from ", i10, " to ", i11, " was requested, but cannot be performed. Only ");
            sbM31d.append(list.size());
            sbM31d.append(" migrations are provided");
            throw new IllegalArgumentException(sbM31d.toString());
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onConfigure(SQLiteDatabase sQLiteDatabase) {
        this.f15240b = true;
        sQLiteDatabase.rawQuery("PRAGMA busy_timeout=0;", new String[0]).close();
        sQLiteDatabase.setForeignKeyConstraintsEnabled(true);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onCreate(SQLiteDatabase sQLiteDatabase) {
        if (!this.f15240b) {
            onConfigure(sQLiteDatabase);
        }
        m6824a(sQLiteDatabase, 0, this.f15239a);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onDowngrade(SQLiteDatabase sQLiteDatabase, int i10, int i11) {
        sQLiteDatabase.execSQL("DROP TABLE events");
        sQLiteDatabase.execSQL("DROP TABLE event_metadata");
        sQLiteDatabase.execSQL("DROP TABLE transport_contexts");
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS event_payloads");
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS log_event_dropped");
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS global_log_event_state");
        if (!this.f15240b) {
            onConfigure(sQLiteDatabase);
        }
        m6824a(sQLiteDatabase, 0, i11);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onOpen(SQLiteDatabase sQLiteDatabase) {
        if (this.f15240b) {
            return;
        }
        onConfigure(sQLiteDatabase);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onUpgrade(SQLiteDatabase sQLiteDatabase, int i10, int i11) {
        if (!this.f15240b) {
            onConfigure(sQLiteDatabase);
        }
        m6824a(sQLiteDatabase, i10, i11);
    }
}
