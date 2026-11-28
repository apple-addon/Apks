package Od;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class u implements Od.v.a {
    @Override // Od.v.a
    public final void a(android.database.sqlite.SQLiteDatabase r1) {
            r0 = this;
            java.lang.String r0 = "ALTER TABLE events ADD COLUMN pseudonymous_id TEXT"
            r1.execSQL(r0)
            java.lang.String r0 = "ALTER TABLE events ADD COLUMN experiment_ids_clear_blob BLOB"
            r1.execSQL(r0)
            java.lang.String r0 = "ALTER TABLE events ADD COLUMN experiment_ids_encrypted_blob BLOB"
            r1.execSQL(r0)
            return
    }
}
