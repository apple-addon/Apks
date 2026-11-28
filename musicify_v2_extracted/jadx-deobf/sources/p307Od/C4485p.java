package p307Od;

import android.database.sqlite.SQLiteDatabase;

/* JADX INFO: renamed from: Od.p */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C4485p implements C4491v.a {
    @Override // p307Od.C4491v.a
    /* JADX INFO: renamed from: a */
    public final void mo6823a(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL("ALTER TABLE transport_contexts ADD COLUMN extras BLOB");
        sQLiteDatabase.execSQL("CREATE UNIQUE INDEX contexts_backend_priority_extras on transport_contexts(backend_name, priority, extras)");
        sQLiteDatabase.execSQL("DROP INDEX contexts_backend_priority");
    }
}
