package Od;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class s implements Od.v.a {
    @Override // Od.v.a
    public final void a(android.database.sqlite.SQLiteDatabase r1) {
            r0 = this;
            java.lang.String r0 = "DROP TABLE IF EXISTS log_event_dropped"
            r1.execSQL(r0)
            java.lang.String r0 = "DROP TABLE IF EXISTS global_log_event_state"
            r1.execSQL(r0)
            java.lang.String r0 = "CREATE TABLE log_event_dropped (log_source VARCHAR(45) NOT NULL,reason INTEGER NOT NULL,events_dropped_count BIGINT NOT NULL,PRIMARY KEY(log_source, reason))"
            r1.execSQL(r0)
            java.lang.String r0 = "CREATE TABLE global_log_event_state (last_metrics_upload_ms BIGINT PRIMARY KEY)"
            r1.execSQL(r0)
            java.lang.String r0 = Od.v.f15047c
            r1.execSQL(r0)
            return
    }
}
