package Od;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class p implements Od.v.a {
    @Override // Od.v.a
    public final void a(android.database.sqlite.SQLiteDatabase r1) {
            r0 = this;
            java.lang.String r0 = "ALTER TABLE transport_contexts ADD COLUMN extras BLOB"
            r1.execSQL(r0)
            java.lang.String r0 = "CREATE UNIQUE INDEX contexts_backend_priority_extras on transport_contexts(backend_name, priority, extras)"
            r1.execSQL(r0)
            java.lang.String r0 = "DROP INDEX contexts_backend_priority"
            r1.execSQL(r0)
            return
    }
}
