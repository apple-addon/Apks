package p307Od;

import android.database.sqlite.SQLiteDatabase;

/* JADX INFO: renamed from: Od.t */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C4489t implements C4491v.a {
    @Override // p307Od.C4491v.a
    /* JADX INFO: renamed from: a */
    public final void mo6823a(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL("ALTER TABLE events ADD COLUMN product_id INTEGER");
    }
}
