package p371Re;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.database.sqlite.SQLiteException;
import com.google.android.gms.internal.measurement.AbstractC17120b0;

/* JADX INFO: renamed from: Re.d0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5261d0 extends AbstractC17120b0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C5267e0 f18027a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5261d0(C5267e0 c5267e0, Context context) {
        super(context, "google_app_measurement_local.db");
        this.f18027a = c5267e0;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final SQLiteDatabase getWritableDatabase() throws SQLiteException {
        try {
            return super.getWritableDatabase();
        } catch (SQLiteDatabaseLockedException e10) {
            throw e10;
        } catch (SQLiteException unused) {
            C5267e0 c5267e0 = this.f18027a;
            c5267e0.mo7589j().f18224f.m7868b("Opening the local database failed, dropping and recreating it");
            if (!c5267e0.f18376a.f17811a.getDatabasePath("google_app_measurement_local.db").delete()) {
                c5267e0.mo7589j().f18224f.m7867a("google_app_measurement_local.db", "Failed to delete corrupted local db file");
            }
            try {
                return super.getWritableDatabase();
            } catch (SQLiteException e11) {
                c5267e0.mo7589j().f18224f.m7867a(e11, "Failed to open local database. Events will bypass local storage");
                return null;
            }
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onCreate(SQLiteDatabase sQLiteDatabase) {
        C5380x.m7983b(this.f18027a.mo7589j(), sQLiteDatabase);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onOpen(SQLiteDatabase sQLiteDatabase) {
        C5380x.m7984c(this.f18027a.mo7589j(), sQLiteDatabase, "messages", "create table if not exists messages ( type INTEGER NOT NULL, entry BLOB NOT NULL)", "type,entry", C5267e0.f18039e);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onDowngrade(SQLiteDatabase sQLiteDatabase, int i10, int i11) {
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onUpgrade(SQLiteDatabase sQLiteDatabase, int i10, int i11) {
    }
}
