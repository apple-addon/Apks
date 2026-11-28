package Od;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class r implements Od.v.a {
    @Override // Od.v.a
    public final void a(android.database.sqlite.SQLiteDatabase r1) {
            r0 = this;
            java.lang.String r0 = "ALTER TABLE events ADD COLUMN inline BOOLEAN NOT NULL DEFAULT 1"
            r1.execSQL(r0)
            java.lang.String r0 = "DROP TABLE IF EXISTS event_payloads"
            r1.execSQL(r0)
            java.lang.String r0 = "CREATE TABLE event_payloads (sequence_num INTEGER NOT NULL, event_id INTEGER NOT NULL, bytes BLOB NOT NULL,FOREIGN KEY (event_id) REFERENCES events(_id) ON DELETE CASCADE,PRIMARY KEY (sequence_num, event_id))"
            r1.execSQL(r0)
            return
    }
}
