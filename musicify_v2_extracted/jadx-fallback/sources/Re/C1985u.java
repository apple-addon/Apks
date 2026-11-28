package Re;

/* JADX INFO: renamed from: Re.u, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1985u extends com.google.android.gms.internal.measurement.AbstractC4567b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Re.C1956o f18138a;

    public C1985u(Re.C1956o r1, android.content.Context r2) {
            r0 = this;
            r0.f18138a = r1
            java.lang.String r1 = "google_app_measurement.db"
            r0.<init>(r2, r1)
            return
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final android.database.sqlite.SQLiteDatabase getWritableDatabase() {
            r8 = this;
            Re.o r0 = r8.f18138a
            Re.L3 r1 = r0.f18028e
            long r2 = r1.f17475b
            r4 = 0
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 != 0) goto Ld
            goto L20
        Ld:
            se.a r2 = r1.f17474a
            r2.getClass()
            long r2 = android.os.SystemClock.elapsedRealtime()
            long r6 = r1.f17475b
            long r2 = r2 - r6
            r6 = 3600000(0x36ee80, double:1.7786363E-317)
            int r1 = (r2 > r6 ? 1 : (r2 == r6 ? 0 : -1))
            if (r1 < 0) goto L6c
        L20:
            android.database.sqlite.SQLiteDatabase r8 = super.getWritableDatabase()     // Catch: android.database.sqlite.SQLiteException -> L25
            return r8
        L25:
            Re.L3 r1 = r0.f18028e
            se.a r2 = r1.f17474a
            r2.getClass()
            long r2 = android.os.SystemClock.elapsedRealtime()
            r1.f17475b = r2
            Re.m0 r2 = r0.j()
            java.lang.String r3 = "Opening the database failed, dropping and recreating it"
            Re.o0 r2 = r2.f17991f
            r2.b(r3)
            Re.R0 r2 = r0.f18141a
            android.content.Context r2 = r2.f17583a
            java.lang.String r3 = "google_app_measurement.db"
            java.io.File r2 = r2.getDatabasePath(r3)
            boolean r2 = r2.delete()
            if (r2 != 0) goto L58
            Re.m0 r2 = r0.j()
            java.lang.String r6 = "Failed to delete corrupted db file"
            Re.o0 r2 = r2.f17991f
            r2.a(r3, r6)
        L58:
            android.database.sqlite.SQLiteDatabase r8 = super.getWritableDatabase()     // Catch: android.database.sqlite.SQLiteException -> L5f
            r1.f17475b = r4     // Catch: android.database.sqlite.SQLiteException -> L5f
            return r8
        L5f:
            r8 = move-exception
            Re.m0 r0 = r0.j()
            java.lang.String r1 = "Failed to open freshly created database"
            Re.o0 r0 = r0.f17991f
            r0.a(r8, r1)
            throw r8
        L6c:
            android.database.sqlite.SQLiteException r8 = new android.database.sqlite.SQLiteException
            java.lang.String r0 = "Database open failed"
            r8.<init>(r0)
            throw r8
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onCreate(android.database.sqlite.SQLiteDatabase r1) {
            r0 = this;
            Re.o r0 = r0.f18138a
            Re.m0 r0 = r0.j()
            Re.C2000x.b(r0, r1)
            return
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onDowngrade(android.database.sqlite.SQLiteDatabase r1, int r2, int r3) {
            r0 = this;
            return
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onOpen(android.database.sqlite.SQLiteDatabase r13) {
            r12 = this;
            Re.o r12 = r12.f18138a
            Re.m0 r0 = r12.j()
            java.lang.String[] r5 = Re.C1956o.f18020f
            java.lang.String r3 = "CREATE TABLE IF NOT EXISTS events ( app_id TEXT NOT NULL, name TEXT NOT NULL, lifetime_count INTEGER NOT NULL, current_bundle_count INTEGER NOT NULL, last_fire_timestamp INTEGER NOT NULL, PRIMARY KEY (app_id, name)) ;"
            java.lang.String r4 = "app_id,name,lifetime_count,current_bundle_count,last_fire_timestamp"
            java.lang.String r2 = "events"
            r1 = r13
            Re.C2000x.c(r0, r1, r2, r3, r4, r5)
            r7 = r1
            Re.m0 r6 = r12.j()
            java.lang.String r8 = "events_snapshot"
            java.lang.String r9 = "CREATE TABLE IF NOT EXISTS events_snapshot ( app_id TEXT NOT NULL, name TEXT NOT NULL, lifetime_count INTEGER NOT NULL, current_bundle_count INTEGER NOT NULL, last_fire_timestamp INTEGER NOT NULL, last_bundled_timestamp INTEGER, last_bundled_day INTEGER, last_sampled_complex_event_id INTEGER, last_sampling_rate INTEGER, last_exempt_from_sampling INTEGER, current_session_count INTEGER, PRIMARY KEY (app_id, name)) ;"
            java.lang.String r10 = "app_id,name,lifetime_count,current_bundle_count,last_fire_timestamp,last_bundled_timestamp,last_bundled_day,last_sampled_complex_event_id,last_sampling_rate,last_exempt_from_sampling,current_session_count"
            r11 = 0
            Re.C2000x.c(r6, r7, r8, r9, r10, r11)
            Re.m0 r6 = r12.j()
            java.lang.String r8 = "conditional_properties"
            java.lang.String r9 = "CREATE TABLE IF NOT EXISTS conditional_properties ( app_id TEXT NOT NULL, origin TEXT NOT NULL, name TEXT NOT NULL, value BLOB NOT NULL, creation_timestamp INTEGER NOT NULL, active INTEGER NOT NULL, trigger_event_name TEXT, trigger_timeout INTEGER NOT NULL, timed_out_event BLOB,triggered_event BLOB, triggered_timestamp INTEGER NOT NULL, time_to_live INTEGER NOT NULL, expired_event BLOB, PRIMARY KEY (app_id, name)) ;"
            java.lang.String r10 = "app_id,origin,name,value,active,trigger_event_name,trigger_timeout,creation_timestamp,timed_out_event,triggered_event,triggered_timestamp,time_to_live,expired_event"
            Re.C2000x.c(r6, r7, r8, r9, r10, r11)
            Re.m0 r6 = r12.j()
            java.lang.String[] r11 = Re.C1956o.f18022h
            java.lang.String r9 = "CREATE TABLE IF NOT EXISTS user_attributes ( app_id TEXT NOT NULL, name TEXT NOT NULL, set_timestamp INTEGER NOT NULL, value BLOB NOT NULL, PRIMARY KEY (app_id, name)) ;"
            java.lang.String r10 = "app_id,name,set_timestamp,value"
            java.lang.String r8 = "user_attributes"
            Re.C2000x.c(r6, r7, r8, r9, r10, r11)
            Re.m0 r6 = r12.j()
            java.lang.String[] r11 = Re.C1956o.f18023j
            java.lang.String r9 = "CREATE TABLE IF NOT EXISTS apps ( app_id TEXT NOT NULL, app_instance_id TEXT, gmp_app_id TEXT, resettable_device_id_hash TEXT, last_bundle_index INTEGER NOT NULL, last_bundle_end_timestamp INTEGER NOT NULL, PRIMARY KEY (app_id)) ;"
            java.lang.String r10 = "app_id,app_instance_id,gmp_app_id,resettable_device_id_hash,last_bundle_index,last_bundle_end_timestamp"
            java.lang.String r8 = "apps"
            Re.C2000x.c(r6, r7, r8, r9, r10, r11)
            Re.m0 r6 = r12.j()
            java.lang.String[] r11 = Re.C1956o.l
            java.lang.String r9 = "CREATE TABLE IF NOT EXISTS queue ( app_id TEXT NOT NULL, bundle_end_timestamp INTEGER NOT NULL, data BLOB NOT NULL);"
            java.lang.String r10 = "app_id,bundle_end_timestamp,data"
            java.lang.String r8 = "queue"
            Re.C2000x.c(r6, r7, r8, r9, r10, r11)
            Re.m0 r6 = r12.j()
            java.lang.String r8 = "raw_events_metadata"
            java.lang.String r9 = "CREATE TABLE IF NOT EXISTS raw_events_metadata ( app_id TEXT NOT NULL, metadata_fingerprint INTEGER NOT NULL, metadata BLOB NOT NULL, PRIMARY KEY (app_id, metadata_fingerprint));"
            java.lang.String r10 = "app_id,metadata_fingerprint,metadata"
            r11 = 0
            Re.C2000x.c(r6, r7, r8, r9, r10, r11)
            Re.m0 r6 = r12.j()
            java.lang.String[] r11 = Re.C1956o.f18024k
            java.lang.String r9 = "CREATE TABLE IF NOT EXISTS raw_events ( app_id TEXT NOT NULL, name TEXT NOT NULL, timestamp INTEGER NOT NULL, metadata_fingerprint INTEGER NOT NULL, data BLOB NOT NULL);"
            java.lang.String r10 = "app_id,name,timestamp,metadata_fingerprint,data"
            java.lang.String r8 = "raw_events"
            Re.C2000x.c(r6, r7, r8, r9, r10, r11)
            Re.m0 r6 = r12.j()
            java.lang.String[] r11 = Re.C1956o.f18025x
            java.lang.String r9 = "CREATE TABLE IF NOT EXISTS event_filters ( app_id TEXT NOT NULL, audience_id INTEGER NOT NULL, filter_id INTEGER NOT NULL, event_name TEXT NOT NULL, data BLOB NOT NULL, PRIMARY KEY (app_id, event_name, audience_id, filter_id));"
            java.lang.String r10 = "app_id,audience_id,filter_id,event_name,data"
            java.lang.String r8 = "event_filters"
            Re.C2000x.c(r6, r7, r8, r9, r10, r11)
            Re.m0 r6 = r12.j()
            java.lang.String[] r11 = Re.C1956o.f18026y
            java.lang.String r9 = "CREATE TABLE IF NOT EXISTS property_filters ( app_id TEXT NOT NULL, audience_id INTEGER NOT NULL, filter_id INTEGER NOT NULL, property_name TEXT NOT NULL, data BLOB NOT NULL, PRIMARY KEY (app_id, property_name, audience_id, filter_id));"
            java.lang.String r10 = "app_id,audience_id,filter_id,property_name,data"
            java.lang.String r8 = "property_filters"
            Re.C2000x.c(r6, r7, r8, r9, r10, r11)
            Re.m0 r6 = r12.j()
            java.lang.String r8 = "audience_filter_values"
            java.lang.String r9 = "CREATE TABLE IF NOT EXISTS audience_filter_values ( app_id TEXT NOT NULL, audience_id INTEGER NOT NULL, current_results BLOB, PRIMARY KEY (app_id, audience_id));"
            java.lang.String r10 = "app_id,audience_id,current_results"
            r11 = 0
            Re.C2000x.c(r6, r7, r8, r9, r10, r11)
            Re.m0 r6 = r12.j()
            java.lang.String[] r11 = Re.C1956o.f18017H
            java.lang.String r9 = "CREATE TABLE IF NOT EXISTS app2 ( app_id TEXT NOT NULL, first_open_count INTEGER NOT NULL, PRIMARY KEY (app_id));"
            java.lang.String r10 = "app_id,first_open_count"
            java.lang.String r8 = "app2"
            Re.C2000x.c(r6, r7, r8, r9, r10, r11)
            Re.m0 r6 = r12.j()
            java.lang.String r8 = "main_event_params"
            java.lang.String r9 = "CREATE TABLE IF NOT EXISTS main_event_params ( app_id TEXT NOT NULL, event_id TEXT NOT NULL, children_to_process INTEGER NOT NULL, main_event BLOB NOT NULL, PRIMARY KEY (app_id));"
            java.lang.String r10 = "app_id,event_id,children_to_process,main_event"
            r11 = 0
            Re.C2000x.c(r6, r7, r8, r9, r10, r11)
            Re.m0 r6 = r12.j()
            java.lang.String r8 = "default_event_params"
            java.lang.String r9 = "CREATE TABLE IF NOT EXISTS default_event_params ( app_id TEXT NOT NULL, parameters BLOB NOT NULL, PRIMARY KEY (app_id));"
            java.lang.String r10 = "app_id,parameters"
            Re.C2000x.c(r6, r7, r8, r9, r10, r11)
            Re.m0 r6 = r12.j()
            java.lang.String[] r11 = Re.C1956o.f18018L
            java.lang.String r9 = "CREATE TABLE IF NOT EXISTS consent_settings ( app_id TEXT NOT NULL, consent_state TEXT NOT NULL, PRIMARY KEY (app_id));"
            java.lang.String r10 = "app_id,consent_state"
            java.lang.String r8 = "consent_settings"
            Re.C2000x.c(r6, r7, r8, r9, r10, r11)
            com.google.android.gms.internal.measurement.C4697t5.a()
            Re.m0 r6 = r12.j()
            java.lang.String[] r11 = Re.C1956o.f18019M
            java.lang.String r9 = "CREATE TABLE IF NOT EXISTS trigger_uris ( app_id TEXT NOT NULL, trigger_uri TEXT NOT NULL, timestamp_millis INTEGER NOT NULL, source INTEGER NOT NULL);"
            java.lang.String r10 = "app_id,trigger_uri,source,timestamp_millis"
            java.lang.String r8 = "trigger_uris"
            Re.C2000x.c(r6, r7, r8, r9, r10, r11)
            Re.m0 r6 = r12.j()
            java.lang.String[] r11 = Re.C1956o.f18021g
            java.lang.String r9 = "CREATE TABLE IF NOT EXISTS upload_queue ( app_id TEXT NOT NULL, upload_uri TEXT NOT NULL, upload_headers TEXT NOT NULL, upload_type INTEGER NOT NULL, measurement_batch BLOB NOT NULL, retry_count INTEGER NOT NULL, creation_timestamp INTEGER NOT NULL );"
            java.lang.String r10 = "app_id,upload_uri,upload_headers,upload_type,measurement_batch,retry_count,creation_timestamp"
            java.lang.String r8 = "upload_queue"
            Re.C2000x.c(r6, r7, r8, r9, r10, r11)
            return
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onUpgrade(android.database.sqlite.SQLiteDatabase r1, int r2, int r3) {
            r0 = this;
            return
    }
}
