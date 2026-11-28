package Od;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class o implements Od.v.a {
    @Override // Od.v.a
    public final void a(android.database.sqlite.SQLiteDatabase r1) {
            r0 = this;
            java.lang.String r0 = "CREATE TABLE events (_id INTEGER PRIMARY KEY, context_id INTEGER NOT NULL, transport_name TEXT NOT NULL, timestamp_ms INTEGER NOT NULL, uptime_ms INTEGER NOT NULL, payload BLOB NOT NULL, code INTEGER, num_attempts INTEGER NOT NULL,FOREIGN KEY (context_id) REFERENCES transport_contexts(_id) ON DELETE CASCADE)"
            r1.execSQL(r0)
            java.lang.String r0 = "CREATE TABLE event_metadata (_id INTEGER PRIMARY KEY, event_id INTEGER NOT NULL, name TEXT NOT NULL, value TEXT NOT NULL,FOREIGN KEY (event_id) REFERENCES events(_id) ON DELETE CASCADE)"
            r1.execSQL(r0)
            java.lang.String r0 = "CREATE TABLE transport_contexts (_id INTEGER PRIMARY KEY, backend_name TEXT NOT NULL, priority INTEGER NOT NULL, next_request_ms INTEGER NOT NULL)"
            r1.execSQL(r0)
            java.lang.String r0 = "CREATE INDEX events_backend_id on events(context_id)"
            r1.execSQL(r0)
            java.lang.String r0 = "CREATE UNIQUE INDEX contexts_backend_priority on transport_contexts(backend_name, priority)"
            r1.execSQL(r0)
            return
    }
}
