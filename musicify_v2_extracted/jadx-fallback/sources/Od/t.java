package Od;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class t implements Od.v.a {
    @Override // Od.v.a
    public final void a(android.database.sqlite.SQLiteDatabase r1) {
            r0 = this;
            java.lang.String r0 = "ALTER TABLE events ADD COLUMN product_id INTEGER"
            r1.execSQL(r0)
            return
    }
}
