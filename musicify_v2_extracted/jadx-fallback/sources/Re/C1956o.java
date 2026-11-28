package Re;

/* JADX INFO: renamed from: Re.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1956o extends Re.Y3 {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public static final java.lang.String[] f18017H = null;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public static final java.lang.String[] f18018L = null;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public static final java.lang.String[] f18019M = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final java.lang.String[] f18020f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final java.lang.String[] f18021g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final java.lang.String[] f18022h = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final java.lang.String[] f18023j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final java.lang.String[] f18024k = null;
    public static final java.lang.String[] l = null;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final java.lang.String[] f18025x = null;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final java.lang.String[] f18026y = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Re.C1985u f18027d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Re.L3 f18028e;

    static {
            java.lang.String r10 = "current_session_count"
            java.lang.String r11 = "ALTER TABLE events ADD COLUMN current_session_count INTEGER;"
            java.lang.String r0 = "last_bundled_timestamp"
            java.lang.String r1 = "ALTER TABLE events ADD COLUMN last_bundled_timestamp INTEGER;"
            java.lang.String r2 = "last_bundled_day"
            java.lang.String r3 = "ALTER TABLE events ADD COLUMN last_bundled_day INTEGER;"
            java.lang.String r4 = "last_sampled_complex_event_id"
            java.lang.String r5 = "ALTER TABLE events ADD COLUMN last_sampled_complex_event_id INTEGER;"
            java.lang.String r6 = "last_sampling_rate"
            java.lang.String r7 = "ALTER TABLE events ADD COLUMN last_sampling_rate INTEGER;"
            java.lang.String r8 = "last_exempt_from_sampling"
            java.lang.String r9 = "ALTER TABLE events ADD COLUMN last_exempt_from_sampling INTEGER;"
            java.lang.String[] r0 = new java.lang.String[]{r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11}
            Re.C1956o.f18020f = r0
            java.lang.String r0 = "last_upload_timestamp"
            java.lang.String r1 = "ALTER TABLE upload_queue ADD COLUMN last_upload_timestamp INTEGER;"
            java.lang.String r2 = "associated_row_id"
            java.lang.String r3 = "ALTER TABLE upload_queue ADD COLUMN associated_row_id INTEGER;"
            java.lang.String[] r0 = new java.lang.String[]{r2, r3, r0, r1}
            Re.C1956o.f18021g = r0
            java.lang.String r0 = "origin"
            java.lang.String r1 = "ALTER TABLE user_attributes ADD COLUMN origin TEXT;"
            java.lang.String[] r0 = new java.lang.String[]{r0, r1}
            Re.C1956o.f18022h = r0
            java.lang.String r91 = "client_upload_eligibility"
            java.lang.String r92 = "ALTER TABLE apps ADD COLUMN client_upload_eligibility INTEGER;"
            java.lang.String r1 = "app_version"
            java.lang.String r2 = "ALTER TABLE apps ADD COLUMN app_version TEXT;"
            java.lang.String r3 = "app_store"
            java.lang.String r4 = "ALTER TABLE apps ADD COLUMN app_store TEXT;"
            java.lang.String r5 = "gmp_version"
            java.lang.String r6 = "ALTER TABLE apps ADD COLUMN gmp_version INTEGER;"
            java.lang.String r7 = "dev_cert_hash"
            java.lang.String r8 = "ALTER TABLE apps ADD COLUMN dev_cert_hash INTEGER;"
            java.lang.String r9 = "measurement_enabled"
            java.lang.String r10 = "ALTER TABLE apps ADD COLUMN measurement_enabled INTEGER;"
            java.lang.String r11 = "last_bundle_start_timestamp"
            java.lang.String r12 = "ALTER TABLE apps ADD COLUMN last_bundle_start_timestamp INTEGER;"
            java.lang.String r13 = "day"
            java.lang.String r14 = "ALTER TABLE apps ADD COLUMN day INTEGER;"
            java.lang.String r15 = "daily_public_events_count"
            java.lang.String r16 = "ALTER TABLE apps ADD COLUMN daily_public_events_count INTEGER;"
            java.lang.String r17 = "daily_events_count"
            java.lang.String r18 = "ALTER TABLE apps ADD COLUMN daily_events_count INTEGER;"
            java.lang.String r19 = "daily_conversions_count"
            java.lang.String r20 = "ALTER TABLE apps ADD COLUMN daily_conversions_count INTEGER;"
            java.lang.String r21 = "remote_config"
            java.lang.String r22 = "ALTER TABLE apps ADD COLUMN remote_config BLOB;"
            java.lang.String r23 = "config_fetched_time"
            java.lang.String r24 = "ALTER TABLE apps ADD COLUMN config_fetched_time INTEGER;"
            java.lang.String r25 = "failed_config_fetch_time"
            java.lang.String r26 = "ALTER TABLE apps ADD COLUMN failed_config_fetch_time INTEGER;"
            java.lang.String r27 = "app_version_int"
            java.lang.String r28 = "ALTER TABLE apps ADD COLUMN app_version_int INTEGER;"
            java.lang.String r29 = "firebase_instance_id"
            java.lang.String r30 = "ALTER TABLE apps ADD COLUMN firebase_instance_id TEXT;"
            java.lang.String r31 = "daily_error_events_count"
            java.lang.String r32 = "ALTER TABLE apps ADD COLUMN daily_error_events_count INTEGER;"
            java.lang.String r33 = "daily_realtime_events_count"
            java.lang.String r34 = "ALTER TABLE apps ADD COLUMN daily_realtime_events_count INTEGER;"
            java.lang.String r35 = "health_monitor_sample"
            java.lang.String r36 = "ALTER TABLE apps ADD COLUMN health_monitor_sample TEXT;"
            java.lang.String r37 = "android_id"
            java.lang.String r38 = "ALTER TABLE apps ADD COLUMN android_id INTEGER;"
            java.lang.String r39 = "adid_reporting_enabled"
            java.lang.String r40 = "ALTER TABLE apps ADD COLUMN adid_reporting_enabled INTEGER;"
            java.lang.String r41 = "ssaid_reporting_enabled"
            java.lang.String r42 = "ALTER TABLE apps ADD COLUMN ssaid_reporting_enabled INTEGER;"
            java.lang.String r43 = "admob_app_id"
            java.lang.String r44 = "ALTER TABLE apps ADD COLUMN admob_app_id TEXT;"
            java.lang.String r45 = "linked_admob_app_id"
            java.lang.String r46 = "ALTER TABLE apps ADD COLUMN linked_admob_app_id TEXT;"
            java.lang.String r47 = "dynamite_version"
            java.lang.String r48 = "ALTER TABLE apps ADD COLUMN dynamite_version INTEGER;"
            java.lang.String r49 = "safelisted_events"
            java.lang.String r50 = "ALTER TABLE apps ADD COLUMN safelisted_events TEXT;"
            java.lang.String r51 = "ga_app_id"
            java.lang.String r52 = "ALTER TABLE apps ADD COLUMN ga_app_id TEXT;"
            java.lang.String r53 = "config_last_modified_time"
            java.lang.String r54 = "ALTER TABLE apps ADD COLUMN config_last_modified_time TEXT;"
            java.lang.String r55 = "e_tag"
            java.lang.String r56 = "ALTER TABLE apps ADD COLUMN e_tag TEXT;"
            java.lang.String r57 = "session_stitching_token"
            java.lang.String r58 = "ALTER TABLE apps ADD COLUMN session_stitching_token TEXT;"
            java.lang.String r59 = "sgtm_upload_enabled"
            java.lang.String r60 = "ALTER TABLE apps ADD COLUMN sgtm_upload_enabled INTEGER;"
            java.lang.String r61 = "target_os_version"
            java.lang.String r62 = "ALTER TABLE apps ADD COLUMN target_os_version INTEGER;"
            java.lang.String r63 = "session_stitching_token_hash"
            java.lang.String r64 = "ALTER TABLE apps ADD COLUMN session_stitching_token_hash INTEGER;"
            java.lang.String r65 = "ad_services_version"
            java.lang.String r66 = "ALTER TABLE apps ADD COLUMN ad_services_version INTEGER;"
            java.lang.String r67 = "unmatched_first_open_without_ad_id"
            java.lang.String r68 = "ALTER TABLE apps ADD COLUMN unmatched_first_open_without_ad_id INTEGER;"
            java.lang.String r69 = "npa_metadata_value"
            java.lang.String r70 = "ALTER TABLE apps ADD COLUMN npa_metadata_value INTEGER;"
            java.lang.String r71 = "attribution_eligibility_status"
            java.lang.String r72 = "ALTER TABLE apps ADD COLUMN attribution_eligibility_status INTEGER;"
            java.lang.String r73 = "sgtm_preview_key"
            java.lang.String r74 = "ALTER TABLE apps ADD COLUMN sgtm_preview_key TEXT;"
            java.lang.String r75 = "dma_consent_state"
            java.lang.String r76 = "ALTER TABLE apps ADD COLUMN dma_consent_state INTEGER;"
            java.lang.String r77 = "daily_realtime_dcu_count"
            java.lang.String r78 = "ALTER TABLE apps ADD COLUMN daily_realtime_dcu_count INTEGER;"
            java.lang.String r79 = "bundle_delivery_index"
            java.lang.String r80 = "ALTER TABLE apps ADD COLUMN bundle_delivery_index INTEGER;"
            java.lang.String r81 = "serialized_npa_metadata"
            java.lang.String r82 = "ALTER TABLE apps ADD COLUMN serialized_npa_metadata TEXT;"
            java.lang.String r83 = "unmatched_pfo"
            java.lang.String r84 = "ALTER TABLE apps ADD COLUMN unmatched_pfo INTEGER;"
            java.lang.String r85 = "unmatched_uwa"
            java.lang.String r86 = "ALTER TABLE apps ADD COLUMN unmatched_uwa INTEGER;"
            java.lang.String r87 = "ad_campaign_info"
            java.lang.String r88 = "ALTER TABLE apps ADD COLUMN ad_campaign_info BLOB;"
            java.lang.String r89 = "daily_registered_triggers_count"
            java.lang.String r90 = "ALTER TABLE apps ADD COLUMN daily_registered_triggers_count INTEGER;"
            java.lang.String[] r0 = new java.lang.String[]{r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36, r37, r38, r39, r40, r41, r42, r43, r44, r45, r46, r47, r48, r49, r50, r51, r52, r53, r54, r55, r56, r57, r58, r59, r60, r61, r62, r63, r64, r65, r66, r67, r68, r69, r70, r71, r72, r73, r74, r75, r76, r77, r78, r79, r80, r81, r82, r83, r84, r85, r86, r87, r88, r89, r90, r91, r92}
            Re.C1956o.f18023j = r0
            java.lang.String r0 = "realtime"
            java.lang.String r1 = "ALTER TABLE raw_events ADD COLUMN realtime INTEGER;"
            java.lang.String[] r0 = new java.lang.String[]{r0, r1}
            Re.C1956o.f18024k = r0
            java.lang.String r0 = "retry_count"
            java.lang.String r1 = "ALTER TABLE queue ADD COLUMN retry_count INTEGER;"
            java.lang.String r2 = "has_realtime"
            java.lang.String r3 = "ALTER TABLE queue ADD COLUMN has_realtime INTEGER;"
            java.lang.String[] r0 = new java.lang.String[]{r2, r3, r0, r1}
            Re.C1956o.l = r0
            java.lang.String r0 = "ALTER TABLE event_filters ADD COLUMN session_scoped BOOLEAN;"
            java.lang.String r1 = "session_scoped"
            java.lang.String[] r0 = new java.lang.String[]{r1, r0}
            Re.C1956o.f18025x = r0
            java.lang.String r0 = "ALTER TABLE property_filters ADD COLUMN session_scoped BOOLEAN;"
            java.lang.String[] r0 = new java.lang.String[]{r1, r0}
            Re.C1956o.f18026y = r0
            java.lang.String r0 = "previous_install_count"
            java.lang.String r1 = "ALTER TABLE app2 ADD COLUMN previous_install_count INTEGER;"
            java.lang.String[] r0 = new java.lang.String[]{r0, r1}
            Re.C1956o.f18017H = r0
            java.lang.String r5 = "storage_consent_at_bundling"
            java.lang.String r6 = "ALTER TABLE consent_settings ADD COLUMN storage_consent_at_bundling TEXT;"
            java.lang.String r1 = "consent_source"
            java.lang.String r2 = "ALTER TABLE consent_settings ADD COLUMN consent_source INTEGER;"
            java.lang.String r3 = "dma_consent_settings"
            java.lang.String r4 = "ALTER TABLE consent_settings ADD COLUMN dma_consent_settings TEXT;"
            java.lang.String[] r0 = new java.lang.String[]{r1, r2, r3, r4, r5, r6}
            Re.C1956o.f18018L = r0
            java.lang.String r0 = "idempotent"
            java.lang.String r1 = "CREATE INDEX IF NOT EXISTS trigger_uris_index ON trigger_uris (app_id);"
            java.lang.String[] r0 = new java.lang.String[]{r0, r1}
            Re.C1956o.f18019M = r0
            return
    }

    public C1956o(Re.c4 r2) {
            r1 = this;
            r1.<init>(r2)
            Re.L3 r2 = new Re.L3
            Re.R0 r0 = r1.f18141a
            se.a r0 = r0.f17572H
            r2.<init>(r0)
            r1.f18028e = r2
            Re.u r2 = new Re.u
            Re.R0 r0 = r1.f18141a
            android.content.Context r0 = r0.f17583a
            r2.<init>(r1, r0)
            r1.f18027d = r2
            return
    }

    public static void F(android.content.ContentValues r2, java.lang.Object r3) {
            java.lang.String r0 = "value"
            p283ne.C5538m.e(r0)
            p283ne.C5538m.h(r3)
            boolean r1 = r3 instanceof java.lang.String
            if (r1 == 0) goto L12
            java.lang.String r3 = (java.lang.String) r3
            r2.put(r0, r3)
            return
        L12:
            boolean r1 = r3 instanceof java.lang.Long
            if (r1 == 0) goto L1c
            java.lang.Long r3 = (java.lang.Long) r3
            r2.put(r0, r3)
            return
        L1c:
            boolean r1 = r3 instanceof java.lang.Double
            if (r1 == 0) goto L26
            java.lang.Double r3 = (java.lang.Double) r3
            r2.put(r0, r3)
            return
        L26:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r3 = "Invalid value type"
            r2.<init>(r3)
            throw r2
    }

    public static java.lang.String Z(java.util.ArrayList r2) {
            boolean r0 = r2.isEmpty()
            if (r0 == 0) goto L9
            java.lang.String r2 = ""
            return r2
        L9:
            java.lang.String r0 = ", "
            java.lang.String r2 = android.text.TextUtils.join(r0, r2)
            java.lang.String r0 = " AND (upload_type IN ("
            java.lang.String r1 = "))"
            java.lang.String r2 = F9.j.c(r0, r2, r1)
            return r2
    }

    public final java.util.List<Re.h4> A(java.lang.String r17, Re.U3 r18, int r19) {
            r16 = this;
            r1 = r16
            Re.R0 r0 = r1.f18141a
            Re.j r0 = r0.f17595g
            Re.S<java.lang.Boolean> r2 = Re.I.f17325O0
            r3 = 0
            boolean r0 = r0.r(r3, r2)
            if (r0 != 0) goto L12
            java.util.List r0 = java.util.Collections.EMPTY_LIST
            return r0
        L12:
            p283ne.C5538m.e(r17)
            r1.g()
            r1.m()
            android.database.sqlite.SQLiteDatabase r4 = r1.p()     // Catch: java.lang.Throwable -> L69 android.database.sqlite.SQLiteException -> L6c
            java.lang.String r5 = "upload_queue"
            java.lang.String r6 = "rowId"
            java.lang.String r7 = "app_id"
            java.lang.String r8 = "measurement_batch"
            java.lang.String r9 = "upload_uri"
            java.lang.String r10 = "upload_headers"
            java.lang.String r11 = "upload_type"
            java.lang.String r12 = "retry_count"
            java.lang.String r13 = "creation_timestamp"
            java.lang.String r14 = "associated_row_id"
            java.lang.String r15 = "last_upload_timestamp"
            java.lang.String[] r6 = new java.lang.String[]{r6, r7, r8, r9, r10, r11, r12, r13, r14, r15}     // Catch: java.lang.Throwable -> L69 android.database.sqlite.SQLiteException -> L6c
            r0 = r18
            java.util.ArrayList r0 = r0.f17653a     // Catch: java.lang.Throwable -> L69 android.database.sqlite.SQLiteException -> L6c
            java.lang.String r0 = Z(r0)     // Catch: java.lang.Throwable -> L69 android.database.sqlite.SQLiteException -> L6c
            java.lang.String r2 = r1.V()     // Catch: java.lang.Throwable -> L69 android.database.sqlite.SQLiteException -> L6c
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L69 android.database.sqlite.SQLiteException -> L6c
            java.lang.String r8 = "app_id=?"
            r7.<init>(r8)     // Catch: java.lang.Throwable -> L69 android.database.sqlite.SQLiteException -> L6c
            r7.append(r0)     // Catch: java.lang.Throwable -> L69 android.database.sqlite.SQLiteException -> L6c
            java.lang.String r0 = " AND NOT "
            r7.append(r0)     // Catch: java.lang.Throwable -> L69 android.database.sqlite.SQLiteException -> L6c
            r7.append(r2)     // Catch: java.lang.Throwable -> L69 android.database.sqlite.SQLiteException -> L6c
            java.lang.String r7 = r7.toString()     // Catch: java.lang.Throwable -> L69 android.database.sqlite.SQLiteException -> L6c
            java.lang.String[] r8 = new java.lang.String[]{r17}     // Catch: java.lang.Throwable -> L69 android.database.sqlite.SQLiteException -> L6c
            java.lang.String r11 = "creation_timestamp ASC"
            if (r19 <= 0) goto L6e
            java.lang.String r0 = java.lang.String.valueOf(r19)     // Catch: java.lang.Throwable -> L69 android.database.sqlite.SQLiteException -> L6c
            r12 = r0
            goto L6f
        L69:
            r0 = move-exception
            goto Ldc
        L6c:
            r0 = move-exception
            goto Lc7
        L6e:
            r12 = r3
        L6f:
            r9 = 0
            r10 = 0
            android.database.Cursor r14 = r4.query(r5, r6, r7, r8, r9, r10, r11, r12)     // Catch: java.lang.Throwable -> L69 android.database.sqlite.SQLiteException -> L6c
            java.util.ArrayList r0 = new java.util.ArrayList     // Catch: java.lang.Throwable -> Lba android.database.sqlite.SQLiteException -> Lbd
            r0.<init>()     // Catch: java.lang.Throwable -> Lba android.database.sqlite.SQLiteException -> Lbd
        L7a:
            boolean r2 = r14.moveToNext()     // Catch: java.lang.Throwable -> Lba android.database.sqlite.SQLiteException -> Lbd
            if (r2 == 0) goto Lc3
            r2 = 0
            long r3 = r14.getLong(r2)     // Catch: java.lang.Throwable -> Lba android.database.sqlite.SQLiteException -> Lbd
            r2 = 2
            byte[] r5 = r14.getBlob(r2)     // Catch: java.lang.Throwable -> Lba android.database.sqlite.SQLiteException -> Lbd
            r2 = 3
            java.lang.String r6 = r14.getString(r2)     // Catch: java.lang.Throwable -> Lba android.database.sqlite.SQLiteException -> Lbd
            r2 = 4
            java.lang.String r7 = r14.getString(r2)     // Catch: java.lang.Throwable -> Lba android.database.sqlite.SQLiteException -> Lbd
            r2 = 5
            int r8 = r14.getInt(r2)     // Catch: java.lang.Throwable -> Lba android.database.sqlite.SQLiteException -> Lbd
            r2 = 6
            int r9 = r14.getInt(r2)     // Catch: java.lang.Throwable -> Lba android.database.sqlite.SQLiteException -> Lbd
            r2 = 7
            r14.getLong(r2)     // Catch: java.lang.Throwable -> Lba android.database.sqlite.SQLiteException -> Lbd
            r2 = 8
            long r10 = r14.getLong(r2)     // Catch: java.lang.Throwable -> Lba android.database.sqlite.SQLiteException -> Lbd
            r2 = 9
            long r12 = r14.getLong(r2)     // Catch: java.lang.Throwable -> Lba android.database.sqlite.SQLiteException -> Lbd
            r2 = r17
            Re.h4 r3 = r1.x(r2, r3, r5, r6, r7, r8, r9, r10, r12)     // Catch: java.lang.Throwable -> Lba android.database.sqlite.SQLiteException -> Lbd
            if (r3 == 0) goto Lc0
            r0.add(r3)     // Catch: java.lang.Throwable -> Lba android.database.sqlite.SQLiteException -> Lbd
            goto Lc0
        Lba:
            r0 = move-exception
            r3 = r14
            goto Ldc
        Lbd:
            r0 = move-exception
            r3 = r14
            goto Lc7
        Lc0:
            r1 = r16
            goto L7a
        Lc3:
            r14.close()
            return r0
        Lc7:
            Re.m0 r1 = r16.j()     // Catch: java.lang.Throwable -> L69
            Re.o0 r1 = r1.f17991f     // Catch: java.lang.Throwable -> L69
            java.lang.String r2 = "Error to querying MeasurementBatch from upload_queue. appId"
            r4 = r17
            r1.c(r2, r4, r0)     // Catch: java.lang.Throwable -> L69
            java.util.List r0 = java.util.Collections.EMPTY_LIST     // Catch: java.lang.Throwable -> L69
            if (r3 == 0) goto Ldb
            r3.close()
        Ldb:
            return r0
        Ldc:
            if (r3 == 0) goto Le1
            r3.close()
        Le1:
            throw r0
    }

    public final java.util.List<Re.C1926i> B(java.lang.String r3, java.lang.String r4, java.lang.String r5) {
            r2 = this;
            p283ne.C5538m.e(r3)
            r2.g()
            r2.m()
            java.util.ArrayList r0 = new java.util.ArrayList
            r1 = 3
            r0.<init>(r1)
            r0.add(r3)
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r1 = "app_id=?"
            r3.<init>(r1)
            boolean r1 = android.text.TextUtils.isEmpty(r4)
            if (r1 != 0) goto L27
            r0.add(r4)
            java.lang.String r4 = " and origin=?"
            r3.append(r4)
        L27:
            boolean r4 = android.text.TextUtils.isEmpty(r5)
            if (r4 != 0) goto L46
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            r4.append(r5)
            java.lang.String r5 = "*"
            r4.append(r5)
            java.lang.String r4 = r4.toString()
            r0.add(r4)
            java.lang.String r4 = " and name glob ?"
            r3.append(r4)
        L46:
            int r4 = r0.size()
            java.lang.String[] r4 = new java.lang.String[r4]
            java.lang.Object[] r4 = r0.toArray(r4)
            java.lang.String[] r4 = (java.lang.String[]) r4
            java.lang.String r3 = r3.toString()
            java.util.List r2 = r2.C(r3, r4)
            return r2
    }

    public final java.util.List<Re.C1926i> C(java.lang.String r21, java.lang.String[] r22) {
            r20 = this;
            r20.g()
            r20.m()
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1 = 0
            android.database.sqlite.SQLiteDatabase r2 = r20.p()     // Catch: java.lang.Throwable -> L61 android.database.sqlite.SQLiteException -> L64
            java.lang.String r3 = "conditional_properties"
            java.lang.String r4 = "app_id"
            java.lang.String r5 = "origin"
            java.lang.String r6 = "name"
            java.lang.String r7 = "value"
            java.lang.String r8 = "active"
            java.lang.String r9 = "trigger_event_name"
            java.lang.String r10 = "trigger_timeout"
            java.lang.String r11 = "timed_out_event"
            java.lang.String r12 = "creation_timestamp"
            java.lang.String r13 = "triggered_event"
            java.lang.String r14 = "triggered_timestamp"
            java.lang.String r15 = "time_to_live"
            java.lang.String r16 = "expired_event"
            java.lang.String[] r4 = new java.lang.String[]{r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16}     // Catch: java.lang.Throwable -> L61 android.database.sqlite.SQLiteException -> L64
            java.lang.String r9 = "rowid"
            java.lang.String r10 = "1001"
            r7 = 0
            r8 = 0
            r5 = r21
            r6 = r22
            android.database.Cursor r1 = r2.query(r3, r4, r5, r6, r7, r8, r9, r10)     // Catch: java.lang.Throwable -> L61 android.database.sqlite.SQLiteException -> L64
            boolean r2 = r1.moveToFirst()     // Catch: java.lang.Throwable -> L61 android.database.sqlite.SQLiteException -> L64
            if (r2 != 0) goto L48
            r1.close()
            return r0
        L48:
            int r2 = r0.size()     // Catch: java.lang.Throwable -> L61 android.database.sqlite.SQLiteException -> L64
            r3 = 1000(0x3e8, float:1.401E-42)
            if (r2 < r3) goto L67
            Re.m0 r2 = r20.j()     // Catch: java.lang.Throwable -> L61 android.database.sqlite.SQLiteException -> L64
            Re.o0 r2 = r2.f17991f     // Catch: java.lang.Throwable -> L61 android.database.sqlite.SQLiteException -> L64
            java.lang.String r4 = "Read more than the max allowed conditional properties, ignoring extra"
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)     // Catch: java.lang.Throwable -> L61 android.database.sqlite.SQLiteException -> L64
            r2.a(r3, r4)     // Catch: java.lang.Throwable -> L61 android.database.sqlite.SQLiteException -> L64
            goto Lfb
        L61:
            r0 = move-exception
            goto L112
        L64:
            r0 = move-exception
            goto Lff
        L67:
            r2 = 0
            java.lang.String r4 = r1.getString(r2)     // Catch: java.lang.Throwable -> L61 android.database.sqlite.SQLiteException -> L64
            r3 = 1
            java.lang.String r5 = r1.getString(r3)     // Catch: java.lang.Throwable -> L61 android.database.sqlite.SQLiteException -> L64
            r6 = 2
            java.lang.String r9 = r1.getString(r6)     // Catch: java.lang.Throwable -> L61 android.database.sqlite.SQLiteException -> L64
            r6 = 3
            r11 = r20
            java.lang.Object r8 = r11.y(r1, r6)     // Catch: java.lang.Throwable -> L61 android.database.sqlite.SQLiteException -> L64
            r6 = 4
            int r6 = r1.getInt(r6)     // Catch: java.lang.Throwable -> L61 android.database.sqlite.SQLiteException -> L64
            if (r6 == 0) goto L85
            r2 = r3
        L85:
            r3 = 5
            java.lang.String r3 = r1.getString(r3)     // Catch: java.lang.Throwable -> L61 android.database.sqlite.SQLiteException -> L64
            r6 = 6
            long r12 = r1.getLong(r6)     // Catch: java.lang.Throwable -> L61 android.database.sqlite.SQLiteException -> L64
            Re.j4 r6 = r11.h()     // Catch: java.lang.Throwable -> L61 android.database.sqlite.SQLiteException -> L64
            r7 = 7
            byte[] r7 = r1.getBlob(r7)     // Catch: java.lang.Throwable -> L61 android.database.sqlite.SQLiteException -> L64
            android.os.Parcelable$Creator<Re.G> r10 = Re.G.CREATOR     // Catch: java.lang.Throwable -> L61 android.database.sqlite.SQLiteException -> L64
            android.os.Parcelable r6 = r6.v(r7, r10)     // Catch: java.lang.Throwable -> L61 android.database.sqlite.SQLiteException -> L64
            r14 = r6
            Re.G r14 = (Re.G) r14     // Catch: java.lang.Throwable -> L61 android.database.sqlite.SQLiteException -> L64
            r6 = 8
            long r15 = r1.getLong(r6)     // Catch: java.lang.Throwable -> L61 android.database.sqlite.SQLiteException -> L64
            Re.j4 r6 = r11.h()     // Catch: java.lang.Throwable -> L61 android.database.sqlite.SQLiteException -> L64
            r7 = 9
            byte[] r7 = r1.getBlob(r7)     // Catch: java.lang.Throwable -> L61 android.database.sqlite.SQLiteException -> L64
            android.os.Parcelable r6 = r6.v(r7, r10)     // Catch: java.lang.Throwable -> L61 android.database.sqlite.SQLiteException -> L64
            r17 = r6
            Re.G r17 = (Re.G) r17     // Catch: java.lang.Throwable -> L61 android.database.sqlite.SQLiteException -> L64
            r6 = 10
            long r6 = r1.getLong(r6)     // Catch: java.lang.Throwable -> L61 android.database.sqlite.SQLiteException -> L64
            r21 = r2
            r2 = 11
            long r18 = r1.getLong(r2)     // Catch: java.lang.Throwable -> L61 android.database.sqlite.SQLiteException -> L64
            Re.j4 r2 = r11.h()     // Catch: java.lang.Throwable -> L61 android.database.sqlite.SQLiteException -> L64
            r22 = r3
            r3 = 12
            byte[] r3 = r1.getBlob(r3)     // Catch: java.lang.Throwable -> L61 android.database.sqlite.SQLiteException -> L64
            android.os.Parcelable r2 = r2.v(r3, r10)     // Catch: java.lang.Throwable -> L61 android.database.sqlite.SQLiteException -> L64
            Re.G r2 = (Re.G) r2     // Catch: java.lang.Throwable -> L61 android.database.sqlite.SQLiteException -> L64
            r10 = r5
            Re.i4 r5 = new Re.i4     // Catch: java.lang.Throwable -> L61 android.database.sqlite.SQLiteException -> L64
            r5.<init>(r6, r8, r9, r10)     // Catch: java.lang.Throwable -> L61 android.database.sqlite.SQLiteException -> L64
            Re.i r3 = new Re.i     // Catch: java.lang.Throwable -> L61 android.database.sqlite.SQLiteException -> L64
            r9 = r21
            r6 = r5
            r5 = r10
            r11 = r14
            r7 = r15
            r14 = r17
            r15 = r18
            r10 = r22
            r17 = r2
            r3.<init>(r4, r5, r6, r7, r9, r10, r11, r12, r14, r15, r17)     // Catch: java.lang.Throwable -> L61 android.database.sqlite.SQLiteException -> L64
            r0.add(r3)     // Catch: java.lang.Throwable -> L61 android.database.sqlite.SQLiteException -> L64
            boolean r2 = r1.moveToNext()     // Catch: java.lang.Throwable -> L61 android.database.sqlite.SQLiteException -> L64
            if (r2 != 0) goto L48
        Lfb:
            r1.close()
            return r0
        Lff:
            Re.m0 r2 = r20.j()     // Catch: java.lang.Throwable -> L61
            Re.o0 r2 = r2.f17991f     // Catch: java.lang.Throwable -> L61
            java.lang.String r3 = "Error querying conditional user property value"
            r2.a(r0, r3)     // Catch: java.lang.Throwable -> L61
            java.util.List r0 = java.util.Collections.EMPTY_LIST     // Catch: java.lang.Throwable -> L61
            if (r1 == 0) goto L111
            r1.close()
        L111:
            return r0
        L112:
            if (r1 == 0) goto L117
            r1.close()
        L117:
            throw r0
    }

    public final void D(Re.P r11, boolean r12) {
            r10 = this;
            java.lang.String r0 = "apps"
            r10.g()
            r10.m()
            java.lang.String r1 = r11.f()
            p283ne.C5538m.h(r1)
            android.content.ContentValues r2 = new android.content.ContentValues
            r2.<init>()
            java.lang.String r3 = "app_id"
            r2.put(r3, r1)
            java.lang.String r3 = "app_instance_id"
            Re.c4 r4 = r10.f17645b
            r5 = 0
            if (r12 == 0) goto L24
            r2.put(r3, r5)
            goto L37
        L24:
            Re.y1 r12 = r4.M(r1)
            Re.y1$a r6 = Re.C2007y1.a.zzb
            boolean r12 = r12.i(r6)
            if (r12 == 0) goto L37
            java.lang.String r12 = r11.g()
            r2.put(r3, r12)
        L37:
            java.lang.String r12 = "gmp_app_id"
            java.lang.String r3 = r11.j()
            r2.put(r12, r3)
            Re.y1 r12 = r4.M(r1)
            Re.y1$a r3 = Re.C2007y1.a.zza
            boolean r12 = r12.i(r3)
            Re.R0 r3 = r11.f17527a
            if (r12 == 0) goto L5d
            Re.O0 r12 = r3.f17601k
            Re.R0.h(r12)
            r12.g()
            java.lang.String r12 = r11.f17531e
            java.lang.String r6 = "resettable_device_id_hash"
            r2.put(r6, r12)
        L5d:
            Re.O0 r12 = r3.f17601k
            Re.R0.h(r12)
            r12.g()
            long r6 = r11.f17533g
            java.lang.Long r12 = java.lang.Long.valueOf(r6)
            java.lang.String r6 = "last_bundle_index"
            r2.put(r6, r12)
            Re.O0 r12 = r3.f17601k
            Re.R0.h(r12)
            r12.g()
            long r6 = r11.f17534h
            java.lang.Long r12 = java.lang.Long.valueOf(r6)
            java.lang.String r6 = "last_bundle_start_timestamp"
            r2.put(r6, r12)
            Re.O0 r12 = r3.f17601k
            Re.R0.h(r12)
            r12.g()
            long r6 = r11.f17535i
            java.lang.Long r12 = java.lang.Long.valueOf(r6)
            java.lang.String r6 = "last_bundle_end_timestamp"
            r2.put(r6, r12)
            java.lang.String r12 = "app_version"
            java.lang.String r6 = r11.h()
            r2.put(r12, r6)
            Re.O0 r12 = r3.f17601k
            Re.R0.h(r12)
            r12.g()
            java.lang.String r12 = r11.l
            java.lang.String r6 = "app_store"
            r2.put(r6, r12)
            Re.O0 r12 = r3.f17601k
            Re.R0.h(r12)
            r12.g()
            long r6 = r11.f17538m
            java.lang.Long r12 = java.lang.Long.valueOf(r6)
            java.lang.String r6 = "gmp_version"
            r2.put(r6, r12)
            Re.O0 r12 = r3.f17601k
            Re.R0.h(r12)
            r12.g()
            long r6 = r11.f17539n
            java.lang.Long r12 = java.lang.Long.valueOf(r6)
            java.lang.String r6 = "dev_cert_hash"
            r2.put(r6, r12)
            Re.O0 r12 = r3.f17601k
            Re.R0.h(r12)
            r12.g()
            boolean r12 = r11.f17540o
            java.lang.Boolean r12 = java.lang.Boolean.valueOf(r12)
            java.lang.String r6 = "measurement_enabled"
            r2.put(r6, r12)
            Re.O0 r12 = r3.f17601k
            Re.R0.h(r12)
            r12.g()
            long r6 = r11.f17517K
            java.lang.Long r12 = java.lang.Long.valueOf(r6)
            java.lang.String r6 = "day"
            r2.put(r6, r12)
            Re.O0 r12 = r3.f17601k
            Re.R0.h(r12)
            r12.g()
            long r6 = r11.f17518L
            java.lang.Long r6 = java.lang.Long.valueOf(r6)
            java.lang.String r7 = "daily_public_events_count"
            r2.put(r7, r6)
            Re.R0.h(r12)
            r12.g()
            long r6 = r11.f17519M
            java.lang.Long r6 = java.lang.Long.valueOf(r6)
            java.lang.String r7 = "daily_events_count"
            r2.put(r7, r6)
            Re.R0.h(r12)
            r12.g()
            long r6 = r11.f17520N
            java.lang.Long r6 = java.lang.Long.valueOf(r6)
            java.lang.String r7 = "daily_conversions_count"
            r2.put(r7, r6)
            Re.O0 r6 = r3.f17601k
            Re.R0.h(r6)
            r6.g()
            long r6 = r11.f17525S
            java.lang.Long r6 = java.lang.Long.valueOf(r6)
            java.lang.String r7 = "config_fetched_time"
            r2.put(r7, r6)
            Re.O0 r6 = r3.f17601k
            Re.R0.h(r6)
            r6.g()
            long r6 = r11.f17526T
            java.lang.Long r6 = java.lang.Long.valueOf(r6)
            java.lang.String r7 = "failed_config_fetch_time"
            r2.put(r7, r6)
            long r6 = r11.y()
            java.lang.Long r6 = java.lang.Long.valueOf(r6)
            java.lang.String r7 = "app_version_int"
            r2.put(r7, r6)
            java.lang.String r6 = "firebase_instance_id"
            java.lang.String r7 = r11.i()
            r2.put(r6, r7)
            Re.R0.h(r12)
            r12.g()
            long r6 = r11.f17521O
            java.lang.Long r6 = java.lang.Long.valueOf(r6)
            java.lang.String r7 = "daily_error_events_count"
            r2.put(r7, r6)
            Re.R0.h(r12)
            r12.g()
            long r6 = r11.f17522P
            java.lang.Long r6 = java.lang.Long.valueOf(r6)
            java.lang.String r7 = "daily_realtime_events_count"
            r2.put(r7, r6)
            Re.R0.h(r12)
            r12.g()
            java.lang.String r6 = r11.f17523Q
            java.lang.String r7 = "health_monitor_sample"
            r2.put(r7, r6)
            r6 = 0
            java.lang.Long r8 = java.lang.Long.valueOf(r6)
            java.lang.String r9 = "android_id"
            r2.put(r9, r8)
            Re.O0 r8 = r3.f17601k
            Re.R0.h(r8)
            r8.g()
            boolean r8 = r11.f17541p
            java.lang.Boolean r8 = java.lang.Boolean.valueOf(r8)
            java.lang.String r9 = "adid_reporting_enabled"
            r2.put(r9, r8)
            java.lang.String r8 = "admob_app_id"
            java.lang.String r9 = r11.d()
            r2.put(r8, r9)
            long r8 = r11.N()
            java.lang.Long r8 = java.lang.Long.valueOf(r8)
            java.lang.String r9 = "dynamite_version"
            r2.put(r9, r8)
            Re.y1 r4 = r4.M(r1)
            Re.y1$a r8 = Re.C2007y1.a.zzb
            boolean r4 = r4.i(r8)
            if (r4 == 0) goto L1e9
            Re.O0 r4 = r3.f17601k
            Re.R0.h(r4)
            r4.g()
            java.lang.String r4 = r11.f17546u
            java.lang.String r8 = "session_stitching_token"
            r2.put(r8, r4)
        L1e9:
            boolean r4 = r11.n()
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r4)
            java.lang.String r8 = "sgtm_upload_enabled"
            r2.put(r8, r4)
            Re.O0 r4 = r3.f17601k
            Re.R0.h(r4)
            r4.g()
            long r8 = r11.w
            java.lang.Long r4 = java.lang.Long.valueOf(r8)
            java.lang.String r8 = "target_os_version"
            r2.put(r8, r4)
            Re.O0 r4 = r3.f17601k
            Re.R0.h(r4)
            r4.g()
            long r8 = r11.f17548x
            java.lang.Long r4 = java.lang.Long.valueOf(r8)
            java.lang.String r8 = "session_stitching_token_hash"
            r2.put(r8, r4)
            com.google.android.gms.internal.measurement.C4697t5.a()
            Re.R0 r4 = r10.f18141a
            Re.j r8 = r4.f17595g
            Re.S<java.lang.Boolean> r9 = Re.I.f17337U0
            boolean r8 = r8.r(r1, r9)
            if (r8 == 0) goto L251
            Re.O0 r8 = r3.f17601k
            Re.R0.h(r8)
            r8.g()
            int r8 = r11.f17549y
            java.lang.Integer r8 = java.lang.Integer.valueOf(r8)
            java.lang.String r9 = "ad_services_version"
            r2.put(r9, r8)
            Re.O0 r8 = r3.f17601k
            Re.R0.h(r8)
            r8.g()
            long r8 = r11.f17509C
            java.lang.Long r8 = java.lang.Long.valueOf(r8)
            java.lang.String r9 = "attribution_eligibility_status"
            r2.put(r9, r8)
        L251:
            Re.O0 r8 = r3.f17601k
            Re.R0.h(r8)
            r8.g()
            boolean r8 = r11.f17550z
            java.lang.Boolean r8 = java.lang.Boolean.valueOf(r8)
            java.lang.String r9 = "unmatched_first_open_without_ad_id"
            r2.put(r9, r8)
            java.lang.String r8 = "npa_metadata_value"
            java.lang.Boolean r9 = r11.U()
            r2.put(r8, r9)
            Re.O0 r8 = r3.f17601k
            Re.R0.h(r8)
            r8.g()
            long r8 = r11.f17513G
            java.lang.Long r8 = java.lang.Long.valueOf(r8)
            java.lang.String r9 = "bundle_delivery_index"
            r2.put(r9, r8)
            java.lang.String r8 = "sgtm_preview_key"
            java.lang.String r9 = r11.l()
            r2.put(r8, r9)
            Re.R0.h(r12)
            r12.g()
            int r8 = r11.f17511E
            java.lang.Integer r8 = java.lang.Integer.valueOf(r8)
            java.lang.String r9 = "dma_consent_state"
            r2.put(r9, r8)
            Re.R0.h(r12)
            r12.g()
            int r12 = r11.f17512F
            java.lang.Integer r12 = java.lang.Integer.valueOf(r12)
            java.lang.String r8 = "daily_realtime_dcu_count"
            r2.put(r8, r12)
            java.lang.String r12 = "serialized_npa_metadata"
            java.lang.String r8 = r11.k()
            r2.put(r12, r8)
            Re.j r12 = r4.f17595g
            Re.S<java.lang.Boolean> r8 = Re.I.f17325O0
            boolean r12 = r12.r(r1, r8)
            if (r12 == 0) goto L2cb
            int r12 = r11.o()
            java.lang.Integer r12 = java.lang.Integer.valueOf(r12)
            java.lang.String r8 = "client_upload_eligibility"
            r2.put(r8, r12)
        L2cb:
            Re.O0 r12 = r3.f17601k
            Re.R0.h(r12)
            r12.g()
            java.util.ArrayList r12 = r11.f17545t
            java.lang.String r8 = "safelisted_events"
            if (r12 == 0) goto L2f4
            boolean r9 = r12.isEmpty()
            if (r9 == 0) goto L2eb
            Re.m0 r12 = r10.j()
            java.lang.String r9 = "Safelisted events should not be an empty list. appId"
            Re.o0 r12 = r12.f17994j
            r12.a(r1, r9)
            goto L2f4
        L2eb:
            java.lang.String r9 = ","
            java.lang.String r12 = android.text.TextUtils.join(r9, r12)
            r2.put(r8, r12)
        L2f4:
            com.google.android.gms.internal.measurement.U4 r12 = com.google.android.gms.internal.measurement.U4.f53616b
            r12.get()
            Re.S<java.lang.Boolean> r12 = Re.I.f17313I0
            Re.j r4 = r4.f17595g
            boolean r12 = r4.r(r5, r12)
            if (r12 == 0) goto L30c
            boolean r12 = r2.containsKey(r8)
            if (r12 != 0) goto L30c
            r2.put(r8, r5)
        L30c:
            Re.O0 r12 = r3.f17601k
            Re.R0.h(r12)
            r12.g()
            java.lang.Long r12 = r11.f17507A
            java.lang.String r4 = "unmatched_pfo"
            r2.put(r4, r12)
            Re.O0 r12 = r3.f17601k
            Re.R0.h(r12)
            r12.g()
            java.lang.Long r12 = r11.f17508B
            java.lang.String r4 = "unmatched_uwa"
            r2.put(r4, r12)
            Re.O0 r12 = r3.f17601k
            Re.R0.h(r12)
            r12.g()
            byte[] r11 = r11.f17515I
            java.lang.String r12 = "ad_campaign_info"
            r2.put(r12, r11)
            android.database.sqlite.SQLiteDatabase r11 = r10.p()     // Catch: android.database.sqlite.SQLiteException -> L367
            java.lang.String r12 = "app_id = ?"
            java.lang.String[] r3 = new java.lang.String[]{r1}     // Catch: android.database.sqlite.SQLiteException -> L367
            int r12 = r11.update(r0, r2, r12, r3)     // Catch: android.database.sqlite.SQLiteException -> L367
            long r3 = (long) r12     // Catch: android.database.sqlite.SQLiteException -> L367
            int r12 = (r3 > r6 ? 1 : (r3 == r6 ? 0 : -1))
            if (r12 != 0) goto L369
            r12 = 5
            long r11 = r11.insertWithOnConflict(r0, r5, r2, r12)     // Catch: android.database.sqlite.SQLiteException -> L367
            r2 = -1
            int r11 = (r11 > r2 ? 1 : (r11 == r2 ? 0 : -1))
            if (r11 != 0) goto L369
            Re.m0 r11 = r10.j()     // Catch: android.database.sqlite.SQLiteException -> L367
            Re.o0 r11 = r11.f17991f     // Catch: android.database.sqlite.SQLiteException -> L367
            java.lang.String r12 = "Failed to insert/update app (got -1). appId"
            Re.n0 r0 = Re.C1947m0.m(r1)     // Catch: android.database.sqlite.SQLiteException -> L367
            r11.a(r0, r12)     // Catch: android.database.sqlite.SQLiteException -> L367
            return
        L367:
            r11 = move-exception
            goto L36a
        L369:
            return
        L36a:
            Re.m0 r10 = r10.j()
            Re.n0 r12 = Re.C1947m0.m(r1)
            Re.o0 r10 = r10.f17991f
            java.lang.String r0 = "Error storing app. appId"
            r10.c(r0, r12, r11)
            return
    }

    public final void E(android.content.ContentValues r8) {
            r7 = this;
            java.lang.String r0 = "consent_settings"
            java.lang.String r1 = "app_id"
            android.database.sqlite.SQLiteDatabase r2 = r7.p()     // Catch: android.database.sqlite.SQLiteException -> L1e
            java.lang.String r3 = r8.getAsString(r1)     // Catch: android.database.sqlite.SQLiteException -> L1e
            if (r3 != 0) goto L20
            Re.m0 r8 = r7.j()     // Catch: android.database.sqlite.SQLiteException -> L1e
            Re.o0 r8 = r8.f17993h     // Catch: android.database.sqlite.SQLiteException -> L1e
            java.lang.String r2 = "Value of the primary key is not set."
            Re.n0 r3 = Re.C1947m0.m(r1)     // Catch: android.database.sqlite.SQLiteException -> L1e
            r8.a(r3, r2)     // Catch: android.database.sqlite.SQLiteException -> L1e
            return
        L1e:
            r8 = move-exception
            goto L51
        L20:
            java.lang.String r4 = "app_id = ?"
            java.lang.String[] r3 = new java.lang.String[]{r3}     // Catch: android.database.sqlite.SQLiteException -> L1e
            int r3 = r2.update(r0, r8, r4, r3)     // Catch: android.database.sqlite.SQLiteException -> L1e
            long r3 = (long) r3     // Catch: android.database.sqlite.SQLiteException -> L1e
            r5 = 0
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r3 != 0) goto L50
            r3 = 0
            r4 = 5
            long r2 = r2.insertWithOnConflict(r0, r3, r8, r4)     // Catch: android.database.sqlite.SQLiteException -> L1e
            r4 = -1
            int r8 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r8 != 0) goto L50
            Re.m0 r8 = r7.j()     // Catch: android.database.sqlite.SQLiteException -> L1e
            Re.o0 r8 = r8.f17991f     // Catch: android.database.sqlite.SQLiteException -> L1e
            java.lang.String r2 = "Failed to insert/update table (got -1). key"
            Re.n0 r3 = Re.C1947m0.m(r0)     // Catch: android.database.sqlite.SQLiteException -> L1e
            Re.n0 r4 = Re.C1947m0.m(r1)     // Catch: android.database.sqlite.SQLiteException -> L1e
            r8.c(r2, r3, r4)     // Catch: android.database.sqlite.SQLiteException -> L1e
        L50:
            return
        L51:
            Re.m0 r7 = r7.j()
            Re.n0 r0 = Re.C1947m0.m(r0)
            Re.n0 r1 = Re.C1947m0.m(r1)
            Re.o0 r7 = r7.f17991f
            java.lang.String r2 = "Error storing into table. key"
            r7.d(r2, r0, r1, r8)
            return
    }

    public final void G(com.google.android.gms.internal.measurement.O1 r9, boolean r10) {
            r8 = this;
            r8.g()
            r8.m()
            java.lang.String r0 = r9.J()
            p283ne.C5538m.e(r0)
            boolean r0 = r9.C0()
            if (r0 == 0) goto L112
            r8.y0()
            Re.R0 r0 = r8.f18141a
            se.a r0 = r0.f17572H
            r0.getClass()
            long r0 = java.lang.System.currentTimeMillis()
            long r2 = r9.X1()
            Re.S<java.lang.Long> r4 = Re.I.f17328Q
            r5 = 0
            java.lang.Object r6 = r4.a(r5)
            java.lang.Long r6 = (java.lang.Long) r6
            long r6 = r6.longValue()
            long r6 = r0 - r6
            int r2 = (r2 > r6 ? 1 : (r2 == r6 ? 0 : -1))
            if (r2 < 0) goto L4b
            long r2 = r9.X1()
            java.lang.Object r4 = r4.a(r5)
            java.lang.Long r4 = (java.lang.Long) r4
            long r6 = r4.longValue()
            long r6 = r6 + r0
            int r2 = (r2 > r6 ? 1 : (r2 == r6 ? 0 : -1))
            if (r2 <= 0) goto L6a
        L4b:
            Re.m0 r2 = r8.j()
            java.lang.String r3 = r9.J()
            Re.n0 r3 = Re.C1947m0.m(r3)
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            long r6 = r9.X1()
            java.lang.Long r1 = java.lang.Long.valueOf(r6)
            Re.o0 r2 = r2.f17994j
            java.lang.String r4 = "Storing bundle outside of the max uploading time span. appId, now, timestamp"
            r2.d(r4, r3, r0, r1)
        L6a:
            byte[] r0 = r9.j()
            Re.j4 r1 = r8.h()     // Catch: java.io.IOException -> Lfd
            byte[] r0 = r1.T(r0)     // Catch: java.io.IOException -> Lfd
            Re.m0 r1 = r8.j()
            int r2 = r0.length
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            Re.o0 r1 = r1.f17987H
            java.lang.String r3 = "Saving bundle, size"
            r1.a(r2, r3)
            android.content.ContentValues r1 = new android.content.ContentValues
            r1.<init>()
            java.lang.String r2 = "app_id"
            java.lang.String r3 = r9.J()
            r1.put(r2, r3)
            long r2 = r9.X1()
            java.lang.Long r2 = java.lang.Long.valueOf(r2)
            java.lang.String r3 = "bundle_end_timestamp"
            r1.put(r3, r2)
            java.lang.String r2 = "data"
            r1.put(r2, r0)
            java.lang.Integer r10 = java.lang.Integer.valueOf(r10)
            java.lang.String r0 = "has_realtime"
            r1.put(r0, r10)
            boolean r10 = r9.J0()
            if (r10 == 0) goto Lc2
            int r10 = r9.s1()
            java.lang.Integer r10 = java.lang.Integer.valueOf(r10)
            java.lang.String r0 = "retry_count"
            r1.put(r0, r10)
        Lc2:
            android.database.sqlite.SQLiteDatabase r10 = r8.p()     // Catch: android.database.sqlite.SQLiteException -> Le6
            java.lang.String r0 = "queue"
            long r0 = r10.insert(r0, r5, r1)     // Catch: android.database.sqlite.SQLiteException -> Le6
            r2 = -1
            int r10 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r10 != 0) goto Le8
            Re.m0 r10 = r8.j()     // Catch: android.database.sqlite.SQLiteException -> Le6
            Re.o0 r10 = r10.f17991f     // Catch: android.database.sqlite.SQLiteException -> Le6
            java.lang.String r0 = "Failed to insert bundle (got -1). appId"
            java.lang.String r1 = r9.J()     // Catch: android.database.sqlite.SQLiteException -> Le6
            Re.n0 r1 = Re.C1947m0.m(r1)     // Catch: android.database.sqlite.SQLiteException -> Le6
            r10.a(r1, r0)     // Catch: android.database.sqlite.SQLiteException -> Le6
            return
        Le6:
            r10 = move-exception
            goto Le9
        Le8:
            return
        Le9:
            Re.m0 r8 = r8.j()
            java.lang.String r9 = r9.J()
            Re.n0 r9 = Re.C1947m0.m(r9)
            Re.o0 r8 = r8.f17991f
            java.lang.String r0 = "Error storing bundle. appId"
            r8.c(r0, r9, r10)
            return
        Lfd:
            r10 = move-exception
            Re.m0 r8 = r8.j()
            java.lang.String r9 = r9.J()
            Re.n0 r9 = Re.C1947m0.m(r9)
            Re.o0 r8 = r8.f17991f
            java.lang.String r0 = "Data loss. Failed to serialize bundle. appId"
            r8.c(r0, r9, r10)
            return
        L112:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            r8.<init>()
            throw r8
    }

    public final void H(java.lang.Long r4) {
            r3 = this;
            r3.g()
            r3.m()
            Re.R0 r0 = r3.f18141a
            Re.j r0 = r0.f17595g
            Re.S<java.lang.Boolean> r1 = Re.I.f17319L0
            r2 = 0
            boolean r0 = r0.r(r2, r1)
            if (r0 != 0) goto L14
            goto L39
        L14:
            android.database.sqlite.SQLiteDatabase r0 = r3.p()
            java.lang.String r4 = java.lang.String.valueOf(r4)
            java.lang.String[] r4 = new java.lang.String[]{r4}
            java.lang.String r1 = "upload_queue"
            java.lang.String r2 = "rowid=?"
            int r4 = r0.delete(r1, r2, r4)     // Catch: android.database.sqlite.SQLiteException -> L37
            r0 = 1
            if (r4 == r0) goto L39
            Re.m0 r4 = r3.j()     // Catch: android.database.sqlite.SQLiteException -> L37
            Re.o0 r4 = r4.f17994j     // Catch: android.database.sqlite.SQLiteException -> L37
            java.lang.String r0 = "Deleted fewer rows from upload_queue than expected"
            r4.b(r0)     // Catch: android.database.sqlite.SQLiteException -> L37
            return
        L37:
            r4 = move-exception
            goto L3a
        L39:
            return
        L3a:
            Re.m0 r3 = r3.j()
            java.lang.String r0 = "Failed to delete a MeasurementBatch in a upload_queue table"
            Re.o0 r3 = r3.f17991f
            r3.a(r4, r0)
            throw r4
    }

    public final void I(java.lang.String r6, Re.C r7) {
            r5 = this;
            p283ne.C5538m.h(r7)
            r5.g()
            r5.m()
            android.content.ContentValues r0 = new android.content.ContentValues
            r0.<init>()
            java.lang.String r1 = "app_id"
            java.lang.String r2 = r7.f17195a
            r0.put(r1, r2)
            java.lang.String r1 = "name"
            java.lang.String r3 = r7.f17196b
            r0.put(r1, r3)
            long r3 = r7.f17197c
            java.lang.Long r1 = java.lang.Long.valueOf(r3)
            java.lang.String r3 = "lifetime_count"
            r0.put(r3, r1)
            long r3 = r7.f17198d
            java.lang.Long r1 = java.lang.Long.valueOf(r3)
            java.lang.String r3 = "current_bundle_count"
            r0.put(r3, r1)
            long r3 = r7.f17200f
            java.lang.Long r1 = java.lang.Long.valueOf(r3)
            java.lang.String r3 = "last_fire_timestamp"
            r0.put(r3, r1)
            long r3 = r7.f17201g
            java.lang.Long r1 = java.lang.Long.valueOf(r3)
            java.lang.String r3 = "last_bundled_timestamp"
            r0.put(r3, r1)
            java.lang.String r1 = "last_bundled_day"
            java.lang.Long r3 = r7.f17202h
            r0.put(r1, r3)
            java.lang.String r1 = "last_sampled_complex_event_id"
            java.lang.Long r3 = r7.f17203i
            r0.put(r1, r3)
            java.lang.String r1 = "last_sampling_rate"
            java.lang.Long r3 = r7.f17204j
            r0.put(r1, r3)
            long r3 = r7.f17199e
            java.lang.Long r1 = java.lang.Long.valueOf(r3)
            java.lang.String r3 = "current_session_count"
            r0.put(r3, r1)
            r1 = 0
            java.lang.Boolean r7 = r7.f17205k
            if (r7 == 0) goto L7a
            boolean r7 = r7.booleanValue()
            if (r7 == 0) goto L7a
            r3 = 1
            java.lang.Long r7 = java.lang.Long.valueOf(r3)
            goto L7b
        L7a:
            r7 = r1
        L7b:
            java.lang.String r3 = "last_exempt_from_sampling"
            r0.put(r3, r7)
            android.database.sqlite.SQLiteDatabase r7 = r5.p()     // Catch: android.database.sqlite.SQLiteException -> L9f
            r3 = 5
            long r6 = r7.insertWithOnConflict(r6, r1, r0, r3)     // Catch: android.database.sqlite.SQLiteException -> L9f
            r0 = -1
            int r6 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
            if (r6 != 0) goto La1
            Re.m0 r6 = r5.j()     // Catch: android.database.sqlite.SQLiteException -> L9f
            Re.o0 r6 = r6.f17991f     // Catch: android.database.sqlite.SQLiteException -> L9f
            java.lang.String r7 = "Failed to insert/update event aggregates (got -1). appId"
            Re.n0 r0 = Re.C1947m0.m(r2)     // Catch: android.database.sqlite.SQLiteException -> L9f
            r6.a(r0, r7)     // Catch: android.database.sqlite.SQLiteException -> L9f
            return
        L9f:
            r6 = move-exception
            goto La2
        La1:
            return
        La2:
            Re.m0 r5 = r5.j()
            Re.n0 r7 = Re.C1947m0.m(r2)
            Re.o0 r5 = r5.f17991f
            java.lang.String r0 = "Error storing event aggregates. appId"
            r5.c(r0, r7, r6)
            return
    }

    public final void J(java.lang.String r3, Re.C2007y1 r4) {
            r2 = this;
            p283ne.C5538m.h(r3)
            r2.g()
            r2.m()
            Re.y1 r0 = r2.n0(r3)
            r2.c0(r3, r0)
            android.content.ContentValues r0 = new android.content.ContentValues
            r0.<init>()
            java.lang.String r1 = "app_id"
            r0.put(r1, r3)
            java.lang.String r3 = "storage_consent_at_bundling"
            java.lang.String r4 = r4.l()
            r0.put(r3, r4)
            r2.E(r0)
            return
    }

    public final void K(java.lang.String r9, Re.O3 r10) {
            r8 = this;
            r8.g()
            r8.m()
            p283ne.C5538m.e(r9)
            Re.R0 r0 = r8.f18141a
            se.a r0 = r0.f17572H
            r0.getClass()
            long r0 = java.lang.System.currentTimeMillis()
            Re.S<java.lang.Long> r2 = Re.I.f17401t0
            r3 = 0
            java.lang.Object r4 = r2.a(r3)
            java.lang.Long r4 = (java.lang.Long) r4
            long r4 = r4.longValue()
            long r4 = r0 - r4
            long r6 = r10.f17505b
            int r4 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            if (r4 < 0) goto L38
            java.lang.Object r2 = r2.a(r3)
            java.lang.Long r2 = (java.lang.Long) r2
            long r4 = r2.longValue()
            long r4 = r4 + r0
            int r2 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            if (r2 <= 0) goto L4f
        L38:
            Re.m0 r2 = r8.j()
            Re.n0 r4 = Re.C1947m0.m(r9)
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            java.lang.Long r1 = java.lang.Long.valueOf(r6)
            Re.o0 r2 = r2.f17994j
            java.lang.String r5 = "Storing trigger URI outside of the max retention time span. appId, now, timestamp"
            r2.d(r5, r4, r0, r1)
        L4f:
            Re.m0 r0 = r8.j()
            java.lang.String r1 = "Saving trigger URI"
            Re.o0 r0 = r0.f17987H
            r0.b(r1)
            android.content.ContentValues r0 = new android.content.ContentValues
            r0.<init>()
            java.lang.String r1 = "app_id"
            r0.put(r1, r9)
            java.lang.String r1 = "trigger_uri"
            java.lang.String r2 = r10.f17504a
            r0.put(r1, r2)
            int r10 = r10.f17506c
            java.lang.Integer r10 = java.lang.Integer.valueOf(r10)
            java.lang.String r1 = "source"
            r0.put(r1, r10)
            java.lang.Long r10 = java.lang.Long.valueOf(r6)
            java.lang.String r1 = "timestamp_millis"
            r0.put(r1, r10)
            android.database.sqlite.SQLiteDatabase r10 = r8.p()     // Catch: android.database.sqlite.SQLiteException -> L9f
            java.lang.String r1 = "trigger_uris"
            long r0 = r10.insert(r1, r3, r0)     // Catch: android.database.sqlite.SQLiteException -> L9f
            r2 = -1
            int r10 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r10 != 0) goto La1
            Re.m0 r10 = r8.j()     // Catch: android.database.sqlite.SQLiteException -> L9f
            Re.o0 r10 = r10.f17991f     // Catch: android.database.sqlite.SQLiteException -> L9f
            java.lang.String r0 = "Failed to insert trigger URI (got -1). appId"
            Re.n0 r1 = Re.C1947m0.m(r9)     // Catch: android.database.sqlite.SQLiteException -> L9f
            r10.a(r1, r0)     // Catch: android.database.sqlite.SQLiteException -> L9f
            return
        L9f:
            r10 = move-exception
            goto La2
        La1:
            return
        La2:
            Re.m0 r8 = r8.j()
            Re.n0 r9 = Re.C1947m0.m(r9)
            Re.o0 r8 = r8.f17991f
            java.lang.String r0 = "Error storing trigger URI. appId"
            r8.c(r0, r9, r10)
            return
    }

    public final void L(java.lang.String r5, java.lang.Long r6, long r7, com.google.android.gms.internal.measurement.J1 r9) {
            r4 = this;
            r4.g()
            r4.m()
            p283ne.C5538m.h(r9)
            p283ne.C5538m.e(r5)
            byte[] r9 = r9.j()
            Re.m0 r0 = r4.j()
            Re.R0 r1 = r4.f18141a
            Re.f0 r1 = r1.f17603y
            java.lang.String r1 = r1.c(r5)
            int r2 = r9.length
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            Re.o0 r0 = r0.f17987H
            java.lang.String r3 = "Saving complex main event, appId, data size"
            r0.c(r3, r1, r2)
            android.content.ContentValues r0 = new android.content.ContentValues
            r0.<init>()
            java.lang.String r1 = "app_id"
            r0.put(r1, r5)
            java.lang.String r1 = "event_id"
            r0.put(r1, r6)
            java.lang.Long r6 = java.lang.Long.valueOf(r7)
            java.lang.String r7 = "children_to_process"
            r0.put(r7, r6)
            java.lang.String r6 = "main_event"
            r0.put(r6, r9)
            android.database.sqlite.SQLiteDatabase r6 = r4.p()     // Catch: android.database.sqlite.SQLiteException -> L67
            java.lang.String r7 = "main_event_params"
            r8 = 0
            r9 = 5
            long r6 = r6.insertWithOnConflict(r7, r8, r0, r9)     // Catch: android.database.sqlite.SQLiteException -> L67
            r8 = -1
            int r6 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r6 != 0) goto L69
            Re.m0 r6 = r4.j()     // Catch: android.database.sqlite.SQLiteException -> L67
            Re.o0 r6 = r6.f17991f     // Catch: android.database.sqlite.SQLiteException -> L67
            java.lang.String r7 = "Failed to insert complex main event (got -1). appId"
            Re.n0 r8 = Re.C1947m0.m(r5)     // Catch: android.database.sqlite.SQLiteException -> L67
            r6.a(r8, r7)     // Catch: android.database.sqlite.SQLiteException -> L67
            return
        L67:
            r6 = move-exception
            goto L6a
        L69:
            return
        L6a:
            Re.m0 r4 = r4.j()
            Re.n0 r5 = Re.C1947m0.m(r5)
            Re.o0 r4 = r4.f17991f
            java.lang.String r7 = "Error storing complex main event. appId"
            r4.c(r7, r5, r6)
            return
    }

    public final void M(java.lang.String r26, java.lang.Long r27, java.lang.String r28, android.os.Bundle r29) {
            r25 = this;
            r1 = r25
            r5 = r26
            p283ne.C5538m.h(r29)
            r1.g()
            r1.m()
            Re.R0 r0 = r1.f18141a
            Re.j r0 = r0.f17595g
            Re.S<java.lang.Boolean> r2 = Re.I.f17362e1
            r12 = 0
            boolean r0 = r0.r(r12, r2)
            if (r0 == 0) goto L27
            if (r27 == 0) goto L27
            Re.t r0 = new Re.t
            long r2 = r27.longValue()
            r0.<init>(r1, r5, r2)
        L25:
            r13 = r0
            goto L2d
        L27:
            Re.t r0 = new Re.t
            r0.<init>(r1, r5)
            goto L25
        L2d:
            java.util.List r0 = r13.a()
        L31:
            boolean r2 = r0.isEmpty()
            if (r2 != 0) goto L278
            java.util.Iterator r14 = r0.iterator()
        L3b:
            boolean r0 = r14.hasNext()
            if (r0 == 0) goto L270
            java.lang.Object r0 = r14.next()
            r15 = r0
            Re.r r15 = (Re.r) r15
            boolean r0 = android.text.TextUtils.isEmpty(r28)
            if (r0 != 0) goto L120
            long r2 = r15.f18076b
            android.database.sqlite.SQLiteDatabase r16 = r1.p()     // Catch: java.lang.Throwable -> Ldd android.database.sqlite.SQLiteException -> Ldf
            java.lang.String r17 = "raw_events_metadata"
            java.lang.String r0 = "metadata"
            java.lang.String[] r18 = new java.lang.String[]{r0}     // Catch: java.lang.Throwable -> Ldd android.database.sqlite.SQLiteException -> Ldf
            java.lang.String r19 = "app_id = ? and metadata_fingerprint = ?"
            java.lang.String r0 = java.lang.Long.toString(r2)     // Catch: java.lang.Throwable -> Ldd android.database.sqlite.SQLiteException -> Ldf
            java.lang.String[] r20 = new java.lang.String[]{r5, r0}     // Catch: java.lang.Throwable -> Ldd android.database.sqlite.SQLiteException -> Ldf
            java.lang.String r23 = "rowid"
            java.lang.String r24 = "2"
            r21 = 0
            r22 = 0
            android.database.Cursor r2 = r16.query(r17, r18, r19, r20, r21, r22, r23, r24)     // Catch: java.lang.Throwable -> Ldd android.database.sqlite.SQLiteException -> Ldf
            boolean r0 = r2.moveToFirst()     // Catch: java.lang.Throwable -> L8d android.database.sqlite.SQLiteException -> L91
            if (r0 != 0) goto L94
            Re.m0 r0 = r1.j()     // Catch: java.lang.Throwable -> L8d android.database.sqlite.SQLiteException -> L91
            Re.o0 r0 = r0.f17991f     // Catch: java.lang.Throwable -> L8d android.database.sqlite.SQLiteException -> L91
            java.lang.String r3 = "Raw event metadata record is missing. appId"
            Re.n0 r4 = Re.C1947m0.m(r5)     // Catch: java.lang.Throwable -> L8d android.database.sqlite.SQLiteException -> L91
            r0.a(r4, r3)     // Catch: java.lang.Throwable -> L8d android.database.sqlite.SQLiteException -> L91
            r2.close()
        L8a:
            r3 = r12
            goto Lf6
        L8d:
            r0 = move-exception
            r12 = r2
            goto L11a
        L91:
            r0 = move-exception
            r3 = r12
            goto Le2
        L94:
            r0 = 0
            byte[] r0 = r2.getBlob(r0)     // Catch: java.lang.Throwable -> L8d android.database.sqlite.SQLiteException -> L91
            com.google.android.gms.internal.measurement.O1$a r3 = com.google.android.gms.internal.measurement.O1.p2()     // Catch: java.lang.Throwable -> L8d android.database.sqlite.SQLiteException -> L91 java.io.IOException -> Lc9
            com.google.android.gms.internal.measurement.t3$b r0 = Re.j4.y(r3, r0)     // Catch: java.lang.Throwable -> L8d android.database.sqlite.SQLiteException -> L91 java.io.IOException -> Lc9
            com.google.android.gms.internal.measurement.O1$a r0 = (com.google.android.gms.internal.measurement.O1.a) r0     // Catch: java.lang.Throwable -> L8d android.database.sqlite.SQLiteException -> L91 java.io.IOException -> Lc9
            com.google.android.gms.internal.measurement.t3 r0 = r0.i()     // Catch: java.lang.Throwable -> L8d android.database.sqlite.SQLiteException -> L91 java.io.IOException -> Lc9
            r3 = r0
            com.google.android.gms.internal.measurement.O1 r3 = (com.google.android.gms.internal.measurement.O1) r3     // Catch: java.lang.Throwable -> L8d android.database.sqlite.SQLiteException -> L91 java.io.IOException -> Lc9
            boolean r0 = r2.moveToNext()     // Catch: java.lang.Throwable -> L8d android.database.sqlite.SQLiteException -> Lc0
            if (r0 == 0) goto Lc2
            Re.m0 r0 = r1.j()     // Catch: java.lang.Throwable -> L8d android.database.sqlite.SQLiteException -> Lc0
            Re.o0 r0 = r0.f17994j     // Catch: java.lang.Throwable -> L8d android.database.sqlite.SQLiteException -> Lc0
            java.lang.String r4 = "Get multiple raw event metadata records, expected one. appId"
            Re.n0 r6 = Re.C1947m0.m(r5)     // Catch: java.lang.Throwable -> L8d android.database.sqlite.SQLiteException -> Lc0
            r0.a(r6, r4)     // Catch: java.lang.Throwable -> L8d android.database.sqlite.SQLiteException -> Lc0
            goto Lc2
        Lc0:
            r0 = move-exception
            goto Le2
        Lc2:
            r2.close()     // Catch: java.lang.Throwable -> L8d android.database.sqlite.SQLiteException -> Lc0
            r2.close()
            goto Lf6
        Lc9:
            r0 = move-exception
            Re.m0 r3 = r1.j()     // Catch: java.lang.Throwable -> L8d android.database.sqlite.SQLiteException -> L91
            Re.o0 r3 = r3.f17991f     // Catch: java.lang.Throwable -> L8d android.database.sqlite.SQLiteException -> L91
            java.lang.String r4 = "Data loss. Failed to merge raw event metadata. appId"
            Re.n0 r6 = Re.C1947m0.m(r5)     // Catch: java.lang.Throwable -> L8d android.database.sqlite.SQLiteException -> L91
            r3.c(r4, r6, r0)     // Catch: java.lang.Throwable -> L8d android.database.sqlite.SQLiteException -> L91
            r2.close()
            goto L8a
        Ldd:
            r0 = move-exception
            goto L11a
        Ldf:
            r0 = move-exception
            r2 = r12
            r3 = r2
        Le2:
            Re.m0 r4 = r1.j()     // Catch: java.lang.Throwable -> L8d
            Re.o0 r4 = r4.f17991f     // Catch: java.lang.Throwable -> L8d
            java.lang.String r6 = "Data loss. Error selecting raw event. appId"
            Re.n0 r7 = Re.C1947m0.m(r5)     // Catch: java.lang.Throwable -> L8d
            r4.c(r6, r7, r0)     // Catch: java.lang.Throwable -> L8d
            if (r2 == 0) goto Lf6
            r2.close()
        Lf6:
            if (r3 == 0) goto L120
            com.google.android.gms.internal.measurement.C3 r0 = r3.c0()
            java.util.Iterator r0 = r0.iterator()
        L100:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L120
            java.lang.Object r2 = r0.next()
            com.google.android.gms.internal.measurement.T1 r2 = (com.google.android.gms.internal.measurement.T1) r2
            java.lang.String r2 = r2.H()
            r3 = r28
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto L100
            goto L3b
        L11a:
            if (r12 == 0) goto L11f
            r12.close()
        L11f:
            throw r0
        L120:
            r3 = r28
            Re.j4 r0 = r1.h()
            com.google.android.gms.internal.measurement.J1 r2 = r15.f18078d
            android.os.Bundle r11 = new android.os.Bundle
            r11.<init>()
            com.google.android.gms.internal.measurement.C3 r2 = r2.J()
            java.util.Iterator r2 = r2.iterator()
        L135:
            boolean r4 = r2.hasNext()
            if (r4 == 0) goto L1b1
            java.lang.Object r4 = r2.next()
            com.google.android.gms.internal.measurement.L1 r4 = (com.google.android.gms.internal.measurement.L1) r4
            boolean r6 = r4.M()
            if (r6 == 0) goto L153
            java.lang.String r6 = r4.J()
            double r7 = r4.t()
            r11.putDouble(r6, r7)
            goto L135
        L153:
            boolean r6 = r4.N()
            if (r6 == 0) goto L165
            java.lang.String r6 = r4.J()
            float r4 = r4.A()
            r11.putFloat(r6, r4)
            goto L135
        L165:
            boolean r6 = r4.O()
            if (r6 == 0) goto L177
            java.lang.String r6 = r4.J()
            long r7 = r4.F()
            r11.putLong(r6, r7)
            goto L135
        L177:
            boolean r6 = r4.Q()
            if (r6 == 0) goto L189
            java.lang.String r6 = r4.J()
            java.lang.String r4 = r4.K()
            r11.putString(r6, r4)
            goto L135
        L189:
            java.util.List r6 = r4.L()
            boolean r6 = r6.isEmpty()
            if (r6 != 0) goto L1a5
            java.lang.String r6 = r4.J()
            java.util.List r4 = r4.L()
            com.google.android.gms.internal.measurement.C3 r4 = (com.google.android.gms.internal.measurement.C3) r4
            android.os.Bundle[] r4 = Re.j4.U(r4)
            r11.putParcelableArray(r6, r4)
            goto L135
        L1a5:
            Re.m0 r6 = r0.j()
            java.lang.String r7 = "Unexpected parameter type for parameter"
            Re.o0 r6 = r6.f17991f
            r6.a(r4, r7)
            goto L135
        L1b1:
            java.lang.String r0 = "_o"
            java.lang.String r2 = r11.getString(r0)
            r11.remove(r0)
            if (r2 != 0) goto L1be
            java.lang.String r2 = ""
        L1be:
            r4 = r2
            Re.o4 r0 = r1.e()
            r2 = r29
            r0.D(r11, r2)
            Re.D r2 = new Re.D
            com.google.android.gms.internal.measurement.J1 r0 = r15.f18078d
            java.lang.String r6 = r0.I()
            long r7 = r0.F()
            long r9 = r0.E()
            Re.R0 r3 = r1.f18141a
            r2.<init>(r3, r4, r5, r6, r7, r9, r11)
            long r3 = r15.f18075a
            r1.g()
            r1.m()
            java.lang.String r5 = r2.f17212a
            p283ne.C5538m.e(r5)
            Re.j4 r0 = r1.h()
            com.google.android.gms.internal.measurement.J1 r0 = r0.w(r2)
            byte[] r0 = r0.j()
            android.content.ContentValues r6 = new android.content.ContentValues
            r6.<init>()
            java.lang.String r7 = "app_id"
            r6.put(r7, r5)
            java.lang.String r7 = "name"
            java.lang.String r8 = r2.f17213b
            r6.put(r7, r8)
            long r7 = r2.f17215d
            java.lang.Long r2 = java.lang.Long.valueOf(r7)
            java.lang.String r7 = "timestamp"
            r6.put(r7, r2)
            long r7 = r15.f18076b
            java.lang.Long r2 = java.lang.Long.valueOf(r7)
            java.lang.String r7 = "metadata_fingerprint"
            r6.put(r7, r2)
            java.lang.String r2 = "data"
            r6.put(r2, r0)
            boolean r0 = r15.f18077c
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.String r2 = "realtime"
            r6.put(r2, r0)
            android.database.sqlite.SQLiteDatabase r0 = r1.p()     // Catch: android.database.sqlite.SQLiteException -> L25c
            java.lang.String r2 = "raw_events"
            java.lang.String r7 = "rowid = ?"
            java.lang.String r3 = java.lang.String.valueOf(r3)     // Catch: android.database.sqlite.SQLiteException -> L25c
            java.lang.String[] r3 = new java.lang.String[]{r3}     // Catch: android.database.sqlite.SQLiteException -> L25c
            int r0 = r0.update(r2, r6, r7, r3)     // Catch: android.database.sqlite.SQLiteException -> L25c
            long r2 = (long) r0     // Catch: android.database.sqlite.SQLiteException -> L25c
            r6 = 1
            int r0 = (r2 > r6 ? 1 : (r2 == r6 ? 0 : -1))
            if (r0 == 0) goto L26c
            Re.m0 r0 = r1.j()     // Catch: android.database.sqlite.SQLiteException -> L25c
            Re.o0 r0 = r0.f17991f     // Catch: android.database.sqlite.SQLiteException -> L25c
            java.lang.String r4 = "Failed to update raw event. appId, updatedRows"
            Re.n0 r6 = Re.C1947m0.m(r5)     // Catch: android.database.sqlite.SQLiteException -> L25c
            java.lang.Long r2 = java.lang.Long.valueOf(r2)     // Catch: android.database.sqlite.SQLiteException -> L25c
            r0.c(r4, r6, r2)     // Catch: android.database.sqlite.SQLiteException -> L25c
            goto L26c
        L25c:
            r0 = move-exception
            Re.m0 r2 = r1.j()
            Re.n0 r3 = Re.C1947m0.m(r5)
            Re.o0 r2 = r2.f17991f
            java.lang.String r4 = "Error updating raw event. appId"
            r2.c(r4, r3, r0)
        L26c:
            r5 = r26
            goto L3b
        L270:
            java.util.List r0 = r13.a()
            r5 = r26
            goto L31
        L278:
            return
    }

    public final void N(java.lang.String r5, java.lang.String r6) {
            r4 = this;
            p283ne.C5538m.e(r5)
            p283ne.C5538m.e(r6)
            r4.g()
            r4.m()
            android.database.sqlite.SQLiteDatabase r0 = r4.p()     // Catch: android.database.sqlite.SQLiteException -> L1c
            java.lang.String r1 = "conditional_properties"
            java.lang.String r2 = "app_id=? and name=?"
            java.lang.String[] r3 = new java.lang.String[]{r5, r6}     // Catch: android.database.sqlite.SQLiteException -> L1c
            r0.delete(r1, r2, r3)     // Catch: android.database.sqlite.SQLiteException -> L1c
            return
        L1c:
            r0 = move-exception
            Re.m0 r1 = r4.j()
            Re.n0 r5 = Re.C1947m0.m(r5)
            Re.R0 r4 = r4.f18141a
            Re.f0 r4 = r4.f17603y
            java.lang.String r4 = r4.g(r6)
            Re.o0 r6 = r1.f17991f
            java.lang.String r1 = "Error deleting conditional property"
            r6.d(r1, r5, r4, r0)
            return
    }

    public final void O(java.util.ArrayList r5) {
            r4 = this;
            r4.g()
            r4.m()
            p283ne.C5538m.h(r5)
            int r0 = r5.size()
            if (r0 == 0) goto L75
            boolean r0 = r4.U()
            if (r0 != 0) goto L16
            return
        L16:
            java.lang.String r0 = ","
            java.lang.String r5 = android.text.TextUtils.join(r0, r5)
            java.lang.String r0 = "("
            java.lang.String r1 = ")"
            java.lang.String r5 = F9.j.c(r0, r5, r1)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "SELECT COUNT(1) FROM queue WHERE rowid IN "
            r0.<init>(r1)
            r0.append(r5)
            java.lang.String r1 = " AND retry_count =  2147483647 LIMIT 1"
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            r1 = 0
            long r0 = r4.X(r0, r1)
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 <= 0) goto L4d
            Re.m0 r0 = r4.j()
            java.lang.String r1 = "The number of upload retries exceeds the limit. Will remain unchanged."
            Re.o0 r0 = r0.f17994j
            r0.b(r1)
        L4d:
            android.database.sqlite.SQLiteDatabase r0 = r4.p()     // Catch: android.database.sqlite.SQLiteException -> L68
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: android.database.sqlite.SQLiteException -> L68
            java.lang.String r2 = "UPDATE queue SET retry_count = IFNULL(retry_count, 0) + 1 WHERE rowid IN "
            r1.<init>(r2)     // Catch: android.database.sqlite.SQLiteException -> L68
            r1.append(r5)     // Catch: android.database.sqlite.SQLiteException -> L68
            java.lang.String r5 = " AND (retry_count IS NULL OR retry_count < 2147483647)"
            r1.append(r5)     // Catch: android.database.sqlite.SQLiteException -> L68
            java.lang.String r5 = r1.toString()     // Catch: android.database.sqlite.SQLiteException -> L68
            r0.execSQL(r5)     // Catch: android.database.sqlite.SQLiteException -> L68
            return
        L68:
            r5 = move-exception
            Re.m0 r4 = r4.j()
            java.lang.String r0 = "Error incrementing retry count. error"
            Re.o0 r4 = r4.f17991f
            r4.a(r5, r0)
            return
        L75:
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
            java.lang.String r5 = "Given Integer is zero"
            r4.<init>(r5)
            throw r4
    }

    public final boolean P(Re.C1926i r6) {
            r5 = this;
            r5.g()
            r5.m()
            java.lang.String r0 = r6.f17866a
            p283ne.C5538m.h(r0)
            Re.i4 r1 = r6.f17868c
            java.lang.String r1 = r1.f17890b
            Re.l4 r1 = r5.j0(r0, r1)
            if (r1 != 0) goto L27
            java.lang.String r1 = "SELECT COUNT(1) FROM conditional_properties WHERE app_id=?"
            java.lang.String[] r2 = new java.lang.String[]{r0}
            long r1 = r5.X(r1, r2)
            r3 = 1000(0x3e8, double:4.94E-321)
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 < 0) goto L27
            r5 = 0
            return r5
        L27:
            android.content.ContentValues r1 = new android.content.ContentValues
            r1.<init>()
            java.lang.String r2 = "app_id"
            r1.put(r2, r0)
            java.lang.String r2 = "origin"
            java.lang.String r3 = r6.f17867b
            r1.put(r2, r3)
            Re.i4 r2 = r6.f17868c
            java.lang.String r2 = r2.f17890b
            java.lang.String r3 = "name"
            r1.put(r3, r2)
            Re.i4 r2 = r6.f17868c
            java.lang.Object r2 = r2.a()
            p283ne.C5538m.h(r2)
            F(r1, r2)
            boolean r2 = r6.f17870e
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            java.lang.String r3 = "active"
            r1.put(r3, r2)
            java.lang.String r2 = "trigger_event_name"
            java.lang.String r3 = r6.f17871f
            r1.put(r2, r3)
            long r2 = r6.f17873h
            java.lang.Long r2 = java.lang.Long.valueOf(r2)
            java.lang.String r3 = "trigger_timeout"
            r1.put(r3, r2)
            r5.e()
            Re.G r2 = r6.f17872g
            byte[] r2 = Re.o4.Y(r2)
            java.lang.String r3 = "timed_out_event"
            r1.put(r3, r2)
            long r2 = r6.f17869d
            java.lang.Long r2 = java.lang.Long.valueOf(r2)
            java.lang.String r3 = "creation_timestamp"
            r1.put(r3, r2)
            r5.e()
            Re.G r2 = r6.f17874j
            byte[] r2 = Re.o4.Y(r2)
            java.lang.String r3 = "triggered_event"
            r1.put(r3, r2)
            Re.i4 r2 = r6.f17868c
            long r2 = r2.f17891c
            java.lang.Long r2 = java.lang.Long.valueOf(r2)
            java.lang.String r3 = "triggered_timestamp"
            r1.put(r3, r2)
            long r2 = r6.f17875k
            java.lang.Long r2 = java.lang.Long.valueOf(r2)
            java.lang.String r3 = "time_to_live"
            r1.put(r3, r2)
            r5.e()
            Re.G r6 = r6.l
            byte[] r6 = Re.o4.Y(r6)
            java.lang.String r2 = "expired_event"
            r1.put(r2, r6)
            android.database.sqlite.SQLiteDatabase r6 = r5.p()     // Catch: android.database.sqlite.SQLiteException -> Ld9
            java.lang.String r2 = "conditional_properties"
            r3 = 0
            r4 = 5
            long r1 = r6.insertWithOnConflict(r2, r3, r1, r4)     // Catch: android.database.sqlite.SQLiteException -> Ld9
            r3 = -1
            int r6 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r6 != 0) goto Le9
            Re.m0 r6 = r5.j()     // Catch: android.database.sqlite.SQLiteException -> Ld9
            Re.o0 r6 = r6.f17991f     // Catch: android.database.sqlite.SQLiteException -> Ld9
            java.lang.String r1 = "Failed to insert/update conditional user property (got -1)"
            Re.n0 r2 = Re.C1947m0.m(r0)     // Catch: android.database.sqlite.SQLiteException -> Ld9
            r6.a(r2, r1)     // Catch: android.database.sqlite.SQLiteException -> Ld9
            goto Le9
        Ld9:
            r6 = move-exception
            Re.m0 r5 = r5.j()
            Re.n0 r0 = Re.C1947m0.m(r0)
            Re.o0 r5 = r5.f17991f
            java.lang.String r1 = "Error storing conditional user property"
            r5.c(r1, r0, r6)
        Le9:
            r5 = 1
            return r5
    }

    public final boolean Q(Re.D r6, long r7, boolean r9) {
            r5 = this;
            r5.g()
            r5.m()
            java.lang.String r0 = r6.f17212a
            p283ne.C5538m.e(r0)
            Re.j4 r1 = r5.h()
            com.google.android.gms.internal.measurement.J1 r1 = r1.w(r6)
            byte[] r1 = r1.j()
            android.content.ContentValues r2 = new android.content.ContentValues
            r2.<init>()
            java.lang.String r3 = "app_id"
            r2.put(r3, r0)
            java.lang.String r3 = "name"
            java.lang.String r4 = r6.f17213b
            r2.put(r3, r4)
            long r3 = r6.f17215d
            java.lang.Long r6 = java.lang.Long.valueOf(r3)
            java.lang.String r3 = "timestamp"
            r2.put(r3, r6)
            java.lang.Long r6 = java.lang.Long.valueOf(r7)
            java.lang.String r7 = "metadata_fingerprint"
            r2.put(r7, r6)
            java.lang.String r6 = "data"
            r2.put(r6, r1)
            java.lang.Integer r6 = java.lang.Integer.valueOf(r9)
            java.lang.String r7 = "realtime"
            r2.put(r7, r6)
            r6 = 0
            android.database.sqlite.SQLiteDatabase r7 = r5.p()     // Catch: android.database.sqlite.SQLiteException -> L6c
            java.lang.String r8 = "raw_events"
            r9 = 0
            long r7 = r7.insert(r8, r9, r2)     // Catch: android.database.sqlite.SQLiteException -> L6c
            r1 = -1
            int r7 = (r7 > r1 ? 1 : (r7 == r1 ? 0 : -1))
            if (r7 != 0) goto L6e
            Re.m0 r7 = r5.j()     // Catch: android.database.sqlite.SQLiteException -> L6c
            Re.o0 r7 = r7.f17991f     // Catch: android.database.sqlite.SQLiteException -> L6c
            java.lang.String r8 = "Failed to insert raw event (got -1). appId"
            Re.n0 r9 = Re.C1947m0.m(r0)     // Catch: android.database.sqlite.SQLiteException -> L6c
            r7.a(r9, r8)     // Catch: android.database.sqlite.SQLiteException -> L6c
            return r6
        L6c:
            r7 = move-exception
            goto L70
        L6e:
            r5 = 1
            return r5
        L70:
            Re.m0 r5 = r5.j()
            Re.n0 r8 = Re.C1947m0.m(r0)
            Re.o0 r5 = r5.f17991f
            java.lang.String r9 = "Error storing raw event. appId"
            r5.c(r9, r8, r7)
            return r6
    }

    public final boolean R(Re.l4 r9) {
            r8 = this;
            r8.g()
            r8.m()
            java.lang.String r0 = r9.f17981a
            java.lang.String r1 = r9.f17983c
            Re.l4 r2 = r8.j0(r0, r1)
            java.lang.String r3 = r9.f17982b
            if (r2 != 0) goto L58
            boolean r2 = Re.o4.o0(r1)
            if (r2 == 0) goto L3e
            java.lang.String r2 = "select count(1) from user_attributes where app_id=? and name not like '!_%' escape '!'"
            java.lang.String[] r4 = new java.lang.String[]{r0}
            long r4 = r8.X(r2, r4)
            Re.R0 r2 = r8.f18141a
            Re.j r2 = r2.f17595g
            Re.S<java.lang.Integer> r6 = Re.I.f17336U
            int r2 = r2.m(r0, r6)
            r6 = 100
            int r2 = java.lang.Math.min(r2, r6)
            r6 = 25
            int r2 = java.lang.Math.max(r2, r6)
            long r6 = (long) r2
            int r2 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r2 < 0) goto L58
            goto L56
        L3e:
            java.lang.String r2 = "_npa"
            boolean r2 = r2.equals(r1)
            if (r2 != 0) goto L58
            java.lang.String r2 = "select count(1) from user_attributes where app_id=? and origin=? AND name like '!_%' escape '!'"
            java.lang.String[] r4 = new java.lang.String[]{r0, r3}
            long r4 = r8.X(r2, r4)
            r6 = 25
            int r2 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r2 < 0) goto L58
        L56:
            r8 = 0
            return r8
        L58:
            android.content.ContentValues r2 = new android.content.ContentValues
            r2.<init>()
            java.lang.String r4 = "app_id"
            r2.put(r4, r0)
            java.lang.String r4 = "origin"
            r2.put(r4, r3)
            java.lang.String r3 = "name"
            r2.put(r3, r1)
            long r3 = r9.f17984d
            java.lang.Long r1 = java.lang.Long.valueOf(r3)
            java.lang.String r3 = "set_timestamp"
            r2.put(r3, r1)
            java.lang.Object r9 = r9.f17985e
            F(r2, r9)
            android.database.sqlite.SQLiteDatabase r9 = r8.p()     // Catch: android.database.sqlite.SQLiteException -> L9e
            java.lang.String r1 = "user_attributes"
            r3 = 0
            r4 = 5
            long r1 = r9.insertWithOnConflict(r1, r3, r2, r4)     // Catch: android.database.sqlite.SQLiteException -> L9e
            r3 = -1
            int r9 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r9 != 0) goto Lae
            Re.m0 r9 = r8.j()     // Catch: android.database.sqlite.SQLiteException -> L9e
            Re.o0 r9 = r9.f17991f     // Catch: android.database.sqlite.SQLiteException -> L9e
            java.lang.String r1 = "Failed to insert/update user property (got -1). appId"
            Re.n0 r2 = Re.C1947m0.m(r0)     // Catch: android.database.sqlite.SQLiteException -> L9e
            r9.a(r2, r1)     // Catch: android.database.sqlite.SQLiteException -> L9e
            goto Lae
        L9e:
            r9 = move-exception
            Re.m0 r8 = r8.j()
            Re.n0 r0 = Re.C1947m0.m(r0)
            Re.o0 r8 = r8.f17991f
            java.lang.String r1 = "Error storing user property. appId"
            r8.c(r1, r0, r9)
        Lae:
            r8 = 1
            return r8
    }

    public final boolean S(java.lang.String r6, int r7, com.google.android.gms.internal.measurement.C4624j1 r8) {
            r5 = this;
            r5.m()
            r5.g()
            p283ne.C5538m.e(r6)
            p283ne.C5538m.h(r8)
            java.lang.String r0 = r8.B()
            boolean r0 = r0.isEmpty()
            r1 = 0
            r2 = 0
            if (r0 == 0) goto L3e
            Re.m0 r5 = r5.j()
            Re.n0 r6 = Re.C1947m0.m(r6)
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            boolean r0 = r8.H()
            if (r0 == 0) goto L32
            int r8 = r8.x()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r8)
        L32:
            java.lang.String r8 = java.lang.String.valueOf(r2)
            Re.o0 r5 = r5.f17994j
            java.lang.String r0 = "Event filter had no event name. Audience definition ignored. appId, audienceId, filterId"
            r5.d(r0, r6, r7, r8)
            return r1
        L3e:
            byte[] r0 = r8.j()
            android.content.ContentValues r3 = new android.content.ContentValues
            r3.<init>()
            java.lang.String r4 = "app_id"
            r3.put(r4, r6)
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            java.lang.String r4 = "audience_id"
            r3.put(r4, r7)
            boolean r7 = r8.H()
            if (r7 == 0) goto L64
            int r7 = r8.x()
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            goto L65
        L64:
            r7 = r2
        L65:
            java.lang.String r4 = "filter_id"
            r3.put(r4, r7)
            java.lang.String r7 = "event_name"
            java.lang.String r4 = r8.B()
            r3.put(r7, r4)
            boolean r7 = r8.I()
            if (r7 == 0) goto L82
            boolean r7 = r8.F()
            java.lang.Boolean r7 = java.lang.Boolean.valueOf(r7)
            goto L83
        L82:
            r7 = r2
        L83:
            java.lang.String r8 = "session_scoped"
            r3.put(r8, r7)
            java.lang.String r7 = "data"
            r3.put(r7, r0)
            android.database.sqlite.SQLiteDatabase r7 = r5.p()     // Catch: android.database.sqlite.SQLiteException -> Lae
            java.lang.String r8 = "event_filters"
            r0 = 5
            long r7 = r7.insertWithOnConflict(r8, r2, r3, r0)     // Catch: android.database.sqlite.SQLiteException -> Lae
            r2 = -1
            int r7 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
            if (r7 != 0) goto Lb0
            Re.m0 r7 = r5.j()     // Catch: android.database.sqlite.SQLiteException -> Lae
            Re.o0 r7 = r7.f17991f     // Catch: android.database.sqlite.SQLiteException -> Lae
            java.lang.String r8 = "Failed to insert event filter (got -1). appId"
            Re.n0 r0 = Re.C1947m0.m(r6)     // Catch: android.database.sqlite.SQLiteException -> Lae
            r7.a(r0, r8)     // Catch: android.database.sqlite.SQLiteException -> Lae
            goto Lb0
        Lae:
            r7 = move-exception
            goto Lb2
        Lb0:
            r5 = 1
            return r5
        Lb2:
            Re.m0 r5 = r5.j()
            Re.n0 r6 = Re.C1947m0.m(r6)
            Re.o0 r5 = r5.f17991f
            java.lang.String r8 = "Error storing event filter. appId"
            r5.c(r8, r6, r7)
            return r1
    }

    public final boolean T(java.lang.String r6, int r7, com.google.android.gms.internal.measurement.C4645m1 r8) {
            r5 = this;
            r5.m()
            r5.g()
            p283ne.C5538m.e(r6)
            p283ne.C5538m.h(r8)
            java.lang.String r0 = r8.y()
            boolean r0 = r0.isEmpty()
            r1 = 0
            r2 = 0
            if (r0 == 0) goto L3e
            Re.m0 r5 = r5.j()
            Re.n0 r6 = Re.C1947m0.m(r6)
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            boolean r0 = r8.C()
            if (r0 == 0) goto L32
            int r8 = r8.t()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r8)
        L32:
            java.lang.String r8 = java.lang.String.valueOf(r2)
            Re.o0 r5 = r5.f17994j
            java.lang.String r0 = "Property filter had no property name. Audience definition ignored. appId, audienceId, filterId"
            r5.d(r0, r6, r7, r8)
            return r1
        L3e:
            byte[] r0 = r8.j()
            android.content.ContentValues r3 = new android.content.ContentValues
            r3.<init>()
            java.lang.String r4 = "app_id"
            r3.put(r4, r6)
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            java.lang.String r4 = "audience_id"
            r3.put(r4, r7)
            boolean r7 = r8.C()
            if (r7 == 0) goto L64
            int r7 = r8.t()
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            goto L65
        L64:
            r7 = r2
        L65:
            java.lang.String r4 = "filter_id"
            r3.put(r4, r7)
            java.lang.String r7 = "property_name"
            java.lang.String r4 = r8.y()
            r3.put(r7, r4)
            boolean r7 = r8.D()
            if (r7 == 0) goto L82
            boolean r7 = r8.B()
            java.lang.Boolean r7 = java.lang.Boolean.valueOf(r7)
            goto L83
        L82:
            r7 = r2
        L83:
            java.lang.String r8 = "session_scoped"
            r3.put(r8, r7)
            java.lang.String r7 = "data"
            r3.put(r7, r0)
            android.database.sqlite.SQLiteDatabase r7 = r5.p()     // Catch: android.database.sqlite.SQLiteException -> Lae
            java.lang.String r8 = "property_filters"
            r0 = 5
            long r7 = r7.insertWithOnConflict(r8, r2, r3, r0)     // Catch: android.database.sqlite.SQLiteException -> Lae
            r2 = -1
            int r7 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
            if (r7 != 0) goto Lb0
            Re.m0 r7 = r5.j()     // Catch: android.database.sqlite.SQLiteException -> Lae
            Re.o0 r7 = r7.f17991f     // Catch: android.database.sqlite.SQLiteException -> Lae
            java.lang.String r8 = "Failed to insert property filter (got -1). appId"
            Re.n0 r0 = Re.C1947m0.m(r6)     // Catch: android.database.sqlite.SQLiteException -> Lae
            r7.a(r0, r8)     // Catch: android.database.sqlite.SQLiteException -> Lae
            return r1
        Lae:
            r7 = move-exception
            goto Lb2
        Lb0:
            r5 = 1
            return r5
        Lb2:
            Re.m0 r5 = r5.j()
            Re.n0 r6 = Re.C1947m0.m(r6)
            Re.o0 r5 = r5.f17991f
            java.lang.String r8 = "Error storing property filter. appId"
            r5.c(r8, r6, r7)
            return r1
    }

    public final boolean U() {
            r1 = this;
            Re.R0 r1 = r1.f18141a
            android.content.Context r1 = r1.f17583a
            java.lang.String r0 = "google_app_measurement.db"
            java.io.File r1 = r1.getDatabasePath(r0)
            boolean r1 = r1.exists()
            return r1
    }

    public final java.lang.String V() {
            r10 = this;
            Re.R0 r10 = r10.f18141a
            se.a r10 = r10.f17572H
            r10.getClass()
            long r0 = java.lang.System.currentTimeMillis()
            java.util.Locale r10 = java.util.Locale.US
            Re.B2 r10 = Re.B2.zzb
            int r2 = r10.a()
            Re.S<java.lang.Long> r3 = Re.I.f17330R
            r4 = 0
            java.lang.Object r3 = r3.a(r4)
            java.lang.Long r3 = (java.lang.Long) r3
            r3.getClass()
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r6 = "(upload_type = "
            r5.<init>(r6)
            r5.append(r2)
            java.lang.String r2 = " AND ABS(creation_timestamp - "
            r5.append(r2)
            r5.append(r0)
            java.lang.String r6 = ") > "
            r5.append(r6)
            r5.append(r3)
            java.lang.String r3 = ")"
            r5.append(r3)
            java.lang.String r5 = r5.toString()
            int r10 = r10.a()
            Re.S<java.lang.Long> r7 = Re.I.f17328Q
            java.lang.Object r4 = r7.a(r4)
            java.lang.Long r4 = (java.lang.Long) r4
            long r7 = r4.longValue()
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r9 = "(upload_type != "
            r4.<init>(r9)
            r4.append(r10)
            r4.append(r2)
            r4.append(r0)
            r4.append(r6)
            r4.append(r7)
            r4.append(r3)
            java.lang.String r10 = r4.toString()
            java.lang.String r0 = "("
            java.lang.String r1 = " OR "
            java.lang.String r10 = J3.C1344j.e(r0, r5, r1, r10, r3)
            return r10
    }

    public final long W(java.lang.String r15) {
            r14 = this;
            p283ne.C5538m.e(r15)
            java.lang.String r0 = "first_open_count"
            p283ne.C5538m.e(r0)
            r14.g()
            r14.m()
            android.database.sqlite.SQLiteDatabase r1 = r14.p()
            r1.beginTransaction()
            r2 = 0
            java.lang.String r4 = "select first_open_count from app2 where app_id=?"
            java.lang.String[] r5 = new java.lang.String[]{r15}     // Catch: java.lang.Throwable -> L61 android.database.sqlite.SQLiteException -> L63
            r6 = -1
            long r4 = r14.r(r6, r4, r5)     // Catch: java.lang.Throwable -> L61 android.database.sqlite.SQLiteException -> L63
            int r8 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            java.lang.String r9 = "app2"
            java.lang.String r10 = "app_id"
            if (r8 != 0) goto L66
            android.content.ContentValues r4 = new android.content.ContentValues     // Catch: java.lang.Throwable -> L61 android.database.sqlite.SQLiteException -> L63
            r4.<init>()     // Catch: java.lang.Throwable -> L61 android.database.sqlite.SQLiteException -> L63
            r4.put(r10, r15)     // Catch: java.lang.Throwable -> L61 android.database.sqlite.SQLiteException -> L63
            r5 = 0
            java.lang.Integer r8 = java.lang.Integer.valueOf(r5)     // Catch: java.lang.Throwable -> L61 android.database.sqlite.SQLiteException -> L63
            r4.put(r0, r8)     // Catch: java.lang.Throwable -> L61 android.database.sqlite.SQLiteException -> L63
            java.lang.String r8 = "previous_install_count"
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)     // Catch: java.lang.Throwable -> L61 android.database.sqlite.SQLiteException -> L63
            r4.put(r8, r5)     // Catch: java.lang.Throwable -> L61 android.database.sqlite.SQLiteException -> L63
            r5 = 0
            r8 = 5
            long r4 = r1.insertWithOnConflict(r9, r5, r4, r8)     // Catch: java.lang.Throwable -> L61 android.database.sqlite.SQLiteException -> L63
            int r4 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r4 != 0) goto L65
            Re.m0 r4 = r14.j()     // Catch: java.lang.Throwable -> L61 android.database.sqlite.SQLiteException -> L63
            Re.o0 r4 = r4.f17991f     // Catch: java.lang.Throwable -> L61 android.database.sqlite.SQLiteException -> L63
            java.lang.String r5 = "Failed to insert column (got -1). appId"
            Re.n0 r8 = Re.C1947m0.m(r15)     // Catch: java.lang.Throwable -> L61 android.database.sqlite.SQLiteException -> L63
            r4.c(r5, r8, r0)     // Catch: java.lang.Throwable -> L61 android.database.sqlite.SQLiteException -> L63
            r1.endTransaction()
            return r6
        L61:
            r14 = move-exception
            goto Lb9
        L63:
            r4 = move-exception
            goto La6
        L65:
            r4 = r2
        L66:
            android.content.ContentValues r8 = new android.content.ContentValues     // Catch: java.lang.Throwable -> L61 android.database.sqlite.SQLiteException -> L9a
            r8.<init>()     // Catch: java.lang.Throwable -> L61 android.database.sqlite.SQLiteException -> L9a
            r8.put(r10, r15)     // Catch: java.lang.Throwable -> L61 android.database.sqlite.SQLiteException -> L9a
            r10 = 1
            long r10 = r10 + r4
            java.lang.Long r10 = java.lang.Long.valueOf(r10)     // Catch: java.lang.Throwable -> L61 android.database.sqlite.SQLiteException -> L9a
            r8.put(r0, r10)     // Catch: java.lang.Throwable -> L61 android.database.sqlite.SQLiteException -> L9a
            java.lang.String r10 = "app_id = ?"
            java.lang.String[] r11 = new java.lang.String[]{r15}     // Catch: java.lang.Throwable -> L61 android.database.sqlite.SQLiteException -> L9a
            int r8 = r1.update(r9, r8, r10, r11)     // Catch: java.lang.Throwable -> L61 android.database.sqlite.SQLiteException -> L9a
            long r8 = (long) r8     // Catch: java.lang.Throwable -> L61 android.database.sqlite.SQLiteException -> L9a
            int r2 = (r8 > r2 ? 1 : (r8 == r2 ? 0 : -1))
            if (r2 != 0) goto L9f
            Re.m0 r2 = r14.j()     // Catch: java.lang.Throwable -> L61 android.database.sqlite.SQLiteException -> L9a
            Re.o0 r2 = r2.f17991f     // Catch: java.lang.Throwable -> L61 android.database.sqlite.SQLiteException -> L9a
            java.lang.String r3 = "Failed to update column (got 0). appId"
            Re.n0 r8 = Re.C1947m0.m(r15)     // Catch: java.lang.Throwable -> L61 android.database.sqlite.SQLiteException -> L9a
            r2.c(r3, r8, r0)     // Catch: java.lang.Throwable -> L61 android.database.sqlite.SQLiteException -> L9a
            r1.endTransaction()
            return r6
        L9a:
            r2 = move-exception
            r12 = r4
            r4 = r2
            r2 = r12
            goto La6
        L9f:
            r1.setTransactionSuccessful()     // Catch: java.lang.Throwable -> L61 android.database.sqlite.SQLiteException -> L9a
            r1.endTransaction()
            return r4
        La6:
            Re.m0 r14 = r14.j()     // Catch: java.lang.Throwable -> L61
            Re.o0 r14 = r14.f17991f     // Catch: java.lang.Throwable -> L61
            java.lang.String r5 = "Error inserting column. appId"
            Re.n0 r15 = Re.C1947m0.m(r15)     // Catch: java.lang.Throwable -> L61
            r14.d(r5, r15, r0, r4)     // Catch: java.lang.Throwable -> L61
            r1.endTransaction()
            return r2
        Lb9:
            r1.endTransaction()
            throw r14
    }

    public final long X(java.lang.String r3, java.lang.String[] r4) {
            r2 = this;
            android.database.sqlite.SQLiteDatabase r0 = r2.p()
            r1 = 0
            android.database.Cursor r1 = r0.rawQuery(r3, r4)     // Catch: java.lang.Throwable -> L18 android.database.sqlite.SQLiteException -> L1a
            boolean r4 = r1.moveToFirst()     // Catch: java.lang.Throwable -> L18 android.database.sqlite.SQLiteException -> L1a
            if (r4 == 0) goto L1c
            r4 = 0
            long r2 = r1.getLong(r4)     // Catch: java.lang.Throwable -> L18 android.database.sqlite.SQLiteException -> L1a
            r1.close()
            return r2
        L18:
            r2 = move-exception
            goto L30
        L1a:
            r4 = move-exception
            goto L24
        L1c:
            android.database.sqlite.SQLiteException r4 = new android.database.sqlite.SQLiteException     // Catch: java.lang.Throwable -> L18 android.database.sqlite.SQLiteException -> L1a
            java.lang.String r0 = "Database returned empty set"
            r4.<init>(r0)     // Catch: java.lang.Throwable -> L18 android.database.sqlite.SQLiteException -> L1a
            throw r4     // Catch: java.lang.Throwable -> L18 android.database.sqlite.SQLiteException -> L1a
        L24:
            Re.m0 r2 = r2.j()     // Catch: java.lang.Throwable -> L18
            Re.o0 r2 = r2.f17991f     // Catch: java.lang.Throwable -> L18
            java.lang.String r0 = "Database error"
            r2.c(r0, r3, r4)     // Catch: java.lang.Throwable -> L18
            throw r4     // Catch: java.lang.Throwable -> L18
        L30:
            if (r1 == 0) goto L35
            r1.close()
        L35:
            throw r2
    }

    public final java.lang.String Y(long r4) {
            r3 = this;
            r3.g()
            r3.m()
            r0 = 0
            android.database.sqlite.SQLiteDatabase r1 = r3.p()     // Catch: java.lang.Throwable -> L3c android.database.sqlite.SQLiteException -> L3e
            java.lang.String r2 = "select app_id from apps where app_id in (select distinct app_id from raw_events) and config_fetched_time < ? order by failed_config_fetch_time limit 1;"
            java.lang.String r4 = java.lang.String.valueOf(r4)     // Catch: java.lang.Throwable -> L3c android.database.sqlite.SQLiteException -> L3e
            java.lang.String[] r4 = new java.lang.String[]{r4}     // Catch: java.lang.Throwable -> L3c android.database.sqlite.SQLiteException -> L3e
            android.database.Cursor r4 = r1.rawQuery(r2, r4)     // Catch: java.lang.Throwable -> L3c android.database.sqlite.SQLiteException -> L3e
            boolean r5 = r4.moveToFirst()     // Catch: java.lang.Throwable -> L2e android.database.sqlite.SQLiteException -> L31
            if (r5 != 0) goto L33
            Re.m0 r5 = r3.j()     // Catch: java.lang.Throwable -> L2e android.database.sqlite.SQLiteException -> L31
            Re.o0 r5 = r5.f17987H     // Catch: java.lang.Throwable -> L2e android.database.sqlite.SQLiteException -> L31
            java.lang.String r1 = "No expired configs for apps with pending events"
            r5.b(r1)     // Catch: java.lang.Throwable -> L2e android.database.sqlite.SQLiteException -> L31
            r4.close()
            return r0
        L2e:
            r3 = move-exception
            r0 = r4
            goto L51
        L31:
            r5 = move-exception
            goto L40
        L33:
            r5 = 0
            java.lang.String r3 = r4.getString(r5)     // Catch: java.lang.Throwable -> L2e android.database.sqlite.SQLiteException -> L31
            r4.close()
            return r3
        L3c:
            r3 = move-exception
            goto L51
        L3e:
            r5 = move-exception
            r4 = r0
        L40:
            Re.m0 r3 = r3.j()     // Catch: java.lang.Throwable -> L2e
            Re.o0 r3 = r3.f17991f     // Catch: java.lang.Throwable -> L2e
            java.lang.String r1 = "Error selecting expired configs"
            r3.a(r5, r1)     // Catch: java.lang.Throwable -> L2e
            if (r4 == 0) goto L50
            r4.close()
        L50:
            return r0
        L51:
            if (r0 == 0) goto L56
            r0.close()
        L56:
            throw r3
    }

    public final java.util.List<Re.l4> a0(java.lang.String r18, java.lang.String r19, java.lang.String r20) {
            r17 = this;
            r0 = r20
            p283ne.C5538m.e(r18)
            r17.g()
            r17.m()
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r2 = 0
            java.util.ArrayList r3 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L34 android.database.sqlite.SQLiteException -> Lea
            r4 = 3
            r3.<init>(r4)     // Catch: java.lang.Throwable -> L34 android.database.sqlite.SQLiteException -> Lea
            r6 = r18
            r3.add(r6)     // Catch: java.lang.Throwable -> L34 android.database.sqlite.SQLiteException -> Lea
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L34 android.database.sqlite.SQLiteException -> Lea
            java.lang.String r7 = "app_id=?"
            r5.<init>(r7)     // Catch: java.lang.Throwable -> L34 android.database.sqlite.SQLiteException -> Lea
            boolean r7 = android.text.TextUtils.isEmpty(r19)     // Catch: java.lang.Throwable -> L34 android.database.sqlite.SQLiteException -> Lea
            if (r7 != 0) goto L3c
            r7 = r19
            r3.add(r7)     // Catch: java.lang.Throwable -> L34 android.database.sqlite.SQLiteException -> L37
            java.lang.String r8 = " and origin=?"
            r5.append(r8)     // Catch: java.lang.Throwable -> L34 android.database.sqlite.SQLiteException -> L37
            goto L3e
        L34:
            r0 = move-exception
            goto L106
        L37:
            r0 = move-exception
            r12 = r17
            goto Lef
        L3c:
            r7 = r19
        L3e:
            boolean r8 = android.text.TextUtils.isEmpty(r0)     // Catch: java.lang.Throwable -> L34 android.database.sqlite.SQLiteException -> L37
            if (r8 != 0) goto L5d
            java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L34 android.database.sqlite.SQLiteException -> L37
            r8.<init>()     // Catch: java.lang.Throwable -> L34 android.database.sqlite.SQLiteException -> L37
            r8.append(r0)     // Catch: java.lang.Throwable -> L34 android.database.sqlite.SQLiteException -> L37
            java.lang.String r9 = "*"
            r8.append(r9)     // Catch: java.lang.Throwable -> L34 android.database.sqlite.SQLiteException -> L37
            java.lang.String r8 = r8.toString()     // Catch: java.lang.Throwable -> L34 android.database.sqlite.SQLiteException -> L37
            r3.add(r8)     // Catch: java.lang.Throwable -> L34 android.database.sqlite.SQLiteException -> L37
            java.lang.String r8 = " and name glob ?"
            r5.append(r8)     // Catch: java.lang.Throwable -> L34 android.database.sqlite.SQLiteException -> L37
        L5d:
            int r8 = r3.size()     // Catch: java.lang.Throwable -> L34 android.database.sqlite.SQLiteException -> L37
            java.lang.String[] r8 = new java.lang.String[r8]     // Catch: java.lang.Throwable -> L34 android.database.sqlite.SQLiteException -> L37
            java.lang.Object[] r3 = r3.toArray(r8)     // Catch: java.lang.Throwable -> L34 android.database.sqlite.SQLiteException -> L37
            r12 = r3
            java.lang.String[] r12 = (java.lang.String[]) r12     // Catch: java.lang.Throwable -> L34 android.database.sqlite.SQLiteException -> L37
            android.database.sqlite.SQLiteDatabase r8 = r17.p()     // Catch: java.lang.Throwable -> L34 android.database.sqlite.SQLiteException -> L37
            java.lang.String r9 = "user_attributes"
            java.lang.String r3 = "name"
            java.lang.String r10 = "set_timestamp"
            java.lang.String r11 = "value"
            java.lang.String r13 = "origin"
            java.lang.String[] r10 = new java.lang.String[]{r3, r10, r11, r13}     // Catch: java.lang.Throwable -> L34 android.database.sqlite.SQLiteException -> L37
            java.lang.String r11 = r5.toString()     // Catch: java.lang.Throwable -> L34 android.database.sqlite.SQLiteException -> L37
            java.lang.String r15 = "rowid"
            java.lang.String r16 = "1001"
            r13 = 0
            r14 = 0
            android.database.Cursor r2 = r8.query(r9, r10, r11, r12, r13, r14, r15, r16)     // Catch: java.lang.Throwable -> L34 android.database.sqlite.SQLiteException -> L37
            boolean r3 = r2.moveToFirst()     // Catch: java.lang.Throwable -> L34 android.database.sqlite.SQLiteException -> L37
            if (r3 != 0) goto L94
            r2.close()
            return r1
        L94:
            int r3 = r1.size()     // Catch: java.lang.Throwable -> L34 android.database.sqlite.SQLiteException -> L37
            r5 = 1000(0x3e8, float:1.401E-42)
            if (r3 < r5) goto Lac
            Re.m0 r0 = r17.j()     // Catch: java.lang.Throwable -> L34 android.database.sqlite.SQLiteException -> L37
            Re.o0 r0 = r0.f17991f     // Catch: java.lang.Throwable -> L34 android.database.sqlite.SQLiteException -> L37
            java.lang.String r3 = "Read more than the max allowed user properties, ignoring excess"
            java.lang.Integer r4 = java.lang.Integer.valueOf(r5)     // Catch: java.lang.Throwable -> L34 android.database.sqlite.SQLiteException -> L37
            r0.a(r4, r3)     // Catch: java.lang.Throwable -> L34 android.database.sqlite.SQLiteException -> L37
            goto Le3
        Lac:
            r3 = 0
            java.lang.String r8 = r2.getString(r3)     // Catch: java.lang.Throwable -> L34 android.database.sqlite.SQLiteException -> L37
            r3 = 1
            long r9 = r2.getLong(r3)     // Catch: java.lang.Throwable -> L34 android.database.sqlite.SQLiteException -> L37
            r3 = 2
            r12 = r17
            java.lang.Object r11 = r12.y(r2, r3)     // Catch: java.lang.Throwable -> L34 android.database.sqlite.SQLiteException -> Ld3
            java.lang.String r7 = r2.getString(r4)     // Catch: java.lang.Throwable -> L34 android.database.sqlite.SQLiteException -> Ld3
            if (r11 != 0) goto Ld5
            Re.m0 r3 = r12.j()     // Catch: java.lang.Throwable -> L34 android.database.sqlite.SQLiteException -> Ld3
            Re.o0 r3 = r3.f17991f     // Catch: java.lang.Throwable -> L34 android.database.sqlite.SQLiteException -> Ld3
            java.lang.String r5 = "(2)Read invalid user property value, ignoring it"
            Re.n0 r8 = Re.C1947m0.m(r6)     // Catch: java.lang.Throwable -> L34 android.database.sqlite.SQLiteException -> Ld3
            r3.d(r5, r8, r7, r0)     // Catch: java.lang.Throwable -> L34 android.database.sqlite.SQLiteException -> Ld3
            goto Ldd
        Ld3:
            r0 = move-exception
            goto Lef
        Ld5:
            Re.l4 r5 = new Re.l4     // Catch: java.lang.Throwable -> L34 android.database.sqlite.SQLiteException -> Ld3
            r5.<init>(r6, r7, r8, r9, r11)     // Catch: java.lang.Throwable -> L34 android.database.sqlite.SQLiteException -> Ld3
            r1.add(r5)     // Catch: java.lang.Throwable -> L34 android.database.sqlite.SQLiteException -> Ld3
        Ldd:
            boolean r3 = r2.moveToNext()     // Catch: java.lang.Throwable -> L34 android.database.sqlite.SQLiteException -> Ld3
            if (r3 != 0) goto Le7
        Le3:
            r2.close()
            return r1
        Le7:
            r6 = r18
            goto L94
        Lea:
            r0 = move-exception
            r12 = r17
            r7 = r19
        Lef:
            Re.m0 r1 = r12.j()     // Catch: java.lang.Throwable -> L34
            Re.o0 r1 = r1.f17991f     // Catch: java.lang.Throwable -> L34
            java.lang.String r3 = "(2)Error querying user properties"
            Re.n0 r4 = Re.C1947m0.m(r18)     // Catch: java.lang.Throwable -> L34
            r1.d(r3, r4, r7, r0)     // Catch: java.lang.Throwable -> L34
            java.util.List r0 = java.util.Collections.EMPTY_LIST     // Catch: java.lang.Throwable -> L34
            if (r2 == 0) goto L105
            r2.close()
        L105:
            return r0
        L106:
            if (r2 == 0) goto L10b
            r2.close()
        L10b:
            throw r0
    }

    public final void b0(java.lang.Long r7) {
            r6 = this;
            r6.g()
            r6.m()
            Re.R0 r0 = r6.f18141a
            Re.j r1 = r0.f17595g
            Re.S<java.lang.Boolean> r2 = Re.I.f17319L0
            r3 = 0
            boolean r1 = r1.r(r3, r2)
            if (r1 != 0) goto L14
            goto L1a
        L14:
            boolean r1 = r6.U()
            if (r1 != 0) goto L1b
        L1a:
            return
        L1b:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "SELECT COUNT(1) FROM upload_queue WHERE rowid = "
            r1.<init>(r2)
            r1.append(r7)
            java.lang.String r2 = " AND retry_count =  2147483647 LIMIT 1"
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            long r1 = r6.X(r1, r3)
            r4 = 0
            int r1 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
            if (r1 <= 0) goto L43
            Re.m0 r1 = r6.j()
            java.lang.String r2 = "The number of upload retries exceeds the limit. Will remain unchanged."
            Re.o0 r1 = r1.f17994j
            r1.b(r2)
        L43:
            android.database.sqlite.SQLiteDatabase r1 = r6.p()     // Catch: android.database.sqlite.SQLiteException -> L69
            Re.j r2 = r0.f17595g     // Catch: android.database.sqlite.SQLiteException -> L69
            Re.S<java.lang.Boolean> r4 = Re.I.f17325O0     // Catch: android.database.sqlite.SQLiteException -> L69
            boolean r2 = r2.r(r3, r4)     // Catch: android.database.sqlite.SQLiteException -> L69
            if (r2 == 0) goto L6b
            se.a r0 = r0.f17572H     // Catch: android.database.sqlite.SQLiteException -> L69
            r0.getClass()     // Catch: android.database.sqlite.SQLiteException -> L69
            long r2 = java.lang.System.currentTimeMillis()     // Catch: android.database.sqlite.SQLiteException -> L69
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: android.database.sqlite.SQLiteException -> L69
            java.lang.String r4 = " SET retry_count = retry_count + 1, last_upload_timestamp = "
            r0.<init>(r4)     // Catch: android.database.sqlite.SQLiteException -> L69
            r0.append(r2)     // Catch: android.database.sqlite.SQLiteException -> L69
            java.lang.String r0 = r0.toString()     // Catch: android.database.sqlite.SQLiteException -> L69
            goto L6d
        L69:
            r7 = move-exception
            goto L8c
        L6b:
            java.lang.String r0 = " SET retry_count = retry_count + 1 "
        L6d:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: android.database.sqlite.SQLiteException -> L69
            java.lang.String r3 = "UPDATE upload_queue"
            r2.<init>(r3)     // Catch: android.database.sqlite.SQLiteException -> L69
            r2.append(r0)     // Catch: android.database.sqlite.SQLiteException -> L69
            java.lang.String r0 = " WHERE rowid = "
            r2.append(r0)     // Catch: android.database.sqlite.SQLiteException -> L69
            r2.append(r7)     // Catch: android.database.sqlite.SQLiteException -> L69
            java.lang.String r7 = " AND retry_count < 2147483647"
            r2.append(r7)     // Catch: android.database.sqlite.SQLiteException -> L69
            java.lang.String r7 = r2.toString()     // Catch: android.database.sqlite.SQLiteException -> L69
            r1.execSQL(r7)     // Catch: android.database.sqlite.SQLiteException -> L69
            return
        L8c:
            Re.m0 r6 = r6.j()
            java.lang.String r0 = "Error incrementing retry count. error"
            Re.o0 r6 = r6.f17991f
            r6.a(r7, r0)
            return
    }

    public final void c0(java.lang.String r3, Re.C2007y1 r4) {
            r2 = this;
            p283ne.C5538m.h(r3)
            p283ne.C5538m.h(r4)
            r2.g()
            r2.m()
            android.content.ContentValues r0 = new android.content.ContentValues
            r0.<init>()
            java.lang.String r1 = "app_id"
            r0.put(r1, r3)
            java.lang.String r3 = "consent_state"
            java.lang.String r1 = r4.l()
            r0.put(r3, r1)
            int r3 = r4.f18230b
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            java.lang.String r4 = "consent_source"
            r0.put(r4, r3)
            r2.E(r0)
            return
    }

    public final void d0(java.lang.String r7, java.util.ArrayList r8) {
            r6 = this;
            p283ne.C5538m.e(r7)
            r6.m()
            r6.g()
            android.database.sqlite.SQLiteDatabase r0 = r6.p()
            java.lang.String r1 = "select count(1) from audience_filter_values where app_id=?"
            java.lang.String[] r2 = new java.lang.String[]{r7}     // Catch: android.database.sqlite.SQLiteException -> L78
            long r1 = r6.X(r1, r2)     // Catch: android.database.sqlite.SQLiteException -> L78
            Re.R0 r6 = r6.f18141a
            Re.j r6 = r6.f17595g
            Re.S<java.lang.Integer> r3 = Re.I.f17334T
            int r6 = r6.m(r7, r3)
            r3 = 2000(0x7d0, float:2.803E-42)
            int r6 = java.lang.Math.min(r3, r6)
            r3 = 0
            int r6 = java.lang.Math.max(r3, r6)
            long r4 = (long) r6
            int r1 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
            if (r1 > 0) goto L32
            goto L45
        L32:
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
        L37:
            int r2 = r8.size()
            if (r3 >= r2) goto L54
            java.lang.Object r2 = r8.get(r3)
            java.lang.Integer r2 = (java.lang.Integer) r2
            if (r2 != 0) goto L46
        L45:
            return
        L46:
            int r2 = r2.intValue()
            java.lang.String r2 = java.lang.Integer.toString(r2)
            r1.add(r2)
            int r3 = r3 + 1
            goto L37
        L54:
            java.lang.String r8 = ","
            java.lang.String r8 = android.text.TextUtils.join(r8, r1)
            java.lang.String r1 = "("
            java.lang.String r2 = ")"
            java.lang.String r8 = F9.j.c(r1, r8, r2)
            java.lang.String r1 = "audience_id in (select audience_id from audience_filter_values where app_id=? and audience_id not in "
            java.lang.String r2 = " order by rowid desc limit -1 offset ?)"
            java.lang.String r8 = F9.j.c(r1, r8, r2)
            java.lang.String r6 = java.lang.Integer.toString(r6)
            java.lang.String[] r6 = new java.lang.String[]{r7, r6}
            java.lang.String r7 = "audience_filter_values"
            r0.delete(r7, r8, r6)
            return
        L78:
            r8 = move-exception
            Re.m0 r6 = r6.j()
            Re.n0 r7 = Re.C1947m0.m(r7)
            Re.o0 r6 = r6.f17991f
            java.lang.String r0 = "Database error querying filters. appId"
            r6.c(r0, r7, r8)
            return
    }

    public final long e0(java.lang.String r4) {
            r3 = this;
            p283ne.C5538m.e(r4)
            java.lang.String[] r4 = new java.lang.String[]{r4}
            r0 = 0
            java.lang.String r2 = "select count(1) from events where app_id=? and name not like '!_%' escape '!'"
            long r3 = r3.r(r0, r2, r4)
            return r3
    }

    public final Re.C1926i f0(java.lang.String r27, java.lang.String r28) {
            r26 = this;
            r1 = r26
            Re.R0 r8 = r1.f18141a
            p283ne.C5538m.e(r27)
            p283ne.C5538m.e(r28)
            r1.g()
            r1.m()
            r9 = 0
            android.database.sqlite.SQLiteDatabase r10 = r1.p()     // Catch: java.lang.Throwable -> Lf5 android.database.sqlite.SQLiteException -> Lf7
            java.lang.String r11 = "conditional_properties"
            java.lang.String r12 = "origin"
            java.lang.String r13 = "value"
            java.lang.String r14 = "active"
            java.lang.String r15 = "trigger_event_name"
            java.lang.String r16 = "trigger_timeout"
            java.lang.String r17 = "timed_out_event"
            java.lang.String r18 = "creation_timestamp"
            java.lang.String r19 = "triggered_event"
            java.lang.String r20 = "triggered_timestamp"
            java.lang.String r21 = "time_to_live"
            java.lang.String r22 = "expired_event"
            java.lang.String[] r12 = new java.lang.String[]{r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22}     // Catch: java.lang.Throwable -> Lf5 android.database.sqlite.SQLiteException -> Lf7
            java.lang.String r13 = "app_id=? and name=?"
            java.lang.String[] r14 = new java.lang.String[]{r27, r28}     // Catch: java.lang.Throwable -> Lf5 android.database.sqlite.SQLiteException -> Lf7
            r17 = 0
            r15 = 0
            r16 = 0
            android.database.Cursor r10 = r10.query(r11, r12, r13, r14, r15, r16, r17)     // Catch: java.lang.Throwable -> Lf5 android.database.sqlite.SQLiteException -> Lf7
            boolean r0 = r10.moveToFirst()     // Catch: java.lang.Throwable -> L55 android.database.sqlite.SQLiteException -> L59
            if (r0 != 0) goto L4a
            r10.close()
            return r9
        L4a:
            r0 = 0
            java.lang.String r2 = r10.getString(r0)     // Catch: java.lang.Throwable -> L55 android.database.sqlite.SQLiteException -> L59
            if (r2 != 0) goto L53
            java.lang.String r2 = ""
        L53:
            r13 = r2
            goto L5e
        L55:
            r0 = move-exception
            r9 = r10
            goto L116
        L59:
            r0 = move-exception
            r6 = r28
            goto Lfb
        L5e:
            r2 = 1
            java.lang.Object r5 = r1.y(r10, r2)     // Catch: java.lang.Throwable -> L55 android.database.sqlite.SQLiteException -> L59
            r3 = 2
            int r3 = r10.getInt(r3)     // Catch: java.lang.Throwable -> L55 android.database.sqlite.SQLiteException -> L59
            if (r3 == 0) goto L6d
            r17 = r2
            goto L6f
        L6d:
            r17 = r0
        L6f:
            r0 = 3
            java.lang.String r18 = r10.getString(r0)     // Catch: java.lang.Throwable -> L55 android.database.sqlite.SQLiteException -> L59
            r0 = 4
            long r20 = r10.getLong(r0)     // Catch: java.lang.Throwable -> L55 android.database.sqlite.SQLiteException -> L59
            Re.j4 r0 = r1.h()     // Catch: java.lang.Throwable -> L55 android.database.sqlite.SQLiteException -> L59
            r2 = 5
            byte[] r2 = r10.getBlob(r2)     // Catch: java.lang.Throwable -> L55 android.database.sqlite.SQLiteException -> L59
            android.os.Parcelable$Creator<Re.G> r3 = Re.G.CREATOR     // Catch: java.lang.Throwable -> L55 android.database.sqlite.SQLiteException -> L59
            android.os.Parcelable r0 = r0.v(r2, r3)     // Catch: java.lang.Throwable -> L55 android.database.sqlite.SQLiteException -> L59
            r19 = r0
            Re.G r19 = (Re.G) r19     // Catch: java.lang.Throwable -> L55 android.database.sqlite.SQLiteException -> L59
            r0 = 6
            long r15 = r10.getLong(r0)     // Catch: java.lang.Throwable -> L55 android.database.sqlite.SQLiteException -> L59
            Re.j4 r0 = r1.h()     // Catch: java.lang.Throwable -> L55 android.database.sqlite.SQLiteException -> L59
            r2 = 7
            byte[] r2 = r10.getBlob(r2)     // Catch: java.lang.Throwable -> L55 android.database.sqlite.SQLiteException -> L59
            android.os.Parcelable r0 = r0.v(r2, r3)     // Catch: java.lang.Throwable -> L55 android.database.sqlite.SQLiteException -> L59
            r22 = r0
            Re.G r22 = (Re.G) r22     // Catch: java.lang.Throwable -> L55 android.database.sqlite.SQLiteException -> L59
            r0 = 8
            long r6 = r10.getLong(r0)     // Catch: java.lang.Throwable -> L55 android.database.sqlite.SQLiteException -> L59
            r0 = 9
            long r23 = r10.getLong(r0)     // Catch: java.lang.Throwable -> L55 android.database.sqlite.SQLiteException -> L59
            Re.j4 r0 = r1.h()     // Catch: java.lang.Throwable -> L55 android.database.sqlite.SQLiteException -> L59
            r2 = 10
            byte[] r2 = r10.getBlob(r2)     // Catch: java.lang.Throwable -> L55 android.database.sqlite.SQLiteException -> L59
            android.os.Parcelable r0 = r0.v(r2, r3)     // Catch: java.lang.Throwable -> L55 android.database.sqlite.SQLiteException -> L59
            r25 = r0
            Re.G r25 = (Re.G) r25     // Catch: java.lang.Throwable -> L55 android.database.sqlite.SQLiteException -> L59
            Re.i4 r14 = new Re.i4     // Catch: java.lang.Throwable -> L55 android.database.sqlite.SQLiteException -> L59
            r3 = r6
            r7 = r13
            r2 = r14
            r6 = r28
            r2.<init>(r3, r5, r6, r7)     // Catch: java.lang.Throwable -> L55 android.database.sqlite.SQLiteException -> Lef
            r14 = r2
            r13 = r7
            Re.i r11 = new Re.i     // Catch: java.lang.Throwable -> L55 android.database.sqlite.SQLiteException -> Lef
            r12 = r27
            r11.<init>(r12, r13, r14, r15, r17, r18, r19, r20, r22, r23, r25)     // Catch: java.lang.Throwable -> L55 android.database.sqlite.SQLiteException -> Lef
            boolean r0 = r10.moveToNext()     // Catch: java.lang.Throwable -> L55 android.database.sqlite.SQLiteException -> Lef
            if (r0 == 0) goto Lf1
            Re.m0 r0 = r1.j()     // Catch: java.lang.Throwable -> L55 android.database.sqlite.SQLiteException -> Lef
            Re.o0 r0 = r0.f17991f     // Catch: java.lang.Throwable -> L55 android.database.sqlite.SQLiteException -> Lef
            java.lang.String r2 = "Got multiple records for conditional property, expected one"
            Re.n0 r3 = Re.C1947m0.m(r27)     // Catch: java.lang.Throwable -> L55 android.database.sqlite.SQLiteException -> Lef
            Re.f0 r4 = r8.f17603y     // Catch: java.lang.Throwable -> L55 android.database.sqlite.SQLiteException -> Lef
            java.lang.String r4 = r4.g(r6)     // Catch: java.lang.Throwable -> L55 android.database.sqlite.SQLiteException -> Lef
            r0.c(r2, r3, r4)     // Catch: java.lang.Throwable -> L55 android.database.sqlite.SQLiteException -> Lef
            goto Lf1
        Lef:
            r0 = move-exception
            goto Lfb
        Lf1:
            r10.close()
            return r11
        Lf5:
            r0 = move-exception
            goto L116
        Lf7:
            r0 = move-exception
            r6 = r28
            r10 = r9
        Lfb:
            Re.m0 r1 = r1.j()     // Catch: java.lang.Throwable -> L55
            Re.o0 r1 = r1.f17991f     // Catch: java.lang.Throwable -> L55
            java.lang.String r2 = "Error querying conditional property"
            Re.n0 r3 = Re.C1947m0.m(r27)     // Catch: java.lang.Throwable -> L55
            Re.f0 r4 = r8.f17603y     // Catch: java.lang.Throwable -> L55
            java.lang.String r4 = r4.g(r6)     // Catch: java.lang.Throwable -> L55
            r1.d(r2, r3, r4, r0)     // Catch: java.lang.Throwable -> L55
            if (r10 == 0) goto L115
            r10.close()
        L115:
            return r9
        L116:
            if (r9 == 0) goto L11b
            r9.close()
        L11b:
            throw r0
    }

    public final Re.C g0(java.lang.String r29, java.lang.String r30, java.lang.String r31) {
            r28 = this;
            p283ne.C5538m.e(r30)
            p283ne.C5538m.e(r31)
            r28.g()
            r28.m()
            java.util.ArrayList r0 = new java.util.ArrayList
            java.lang.String r6 = "last_sampled_complex_event_id"
            java.lang.String r7 = "last_sampling_rate"
            java.lang.String r1 = "lifetime_count"
            java.lang.String r2 = "current_bundle_count"
            java.lang.String r3 = "last_fire_timestamp"
            java.lang.String r4 = "last_bundled_timestamp"
            java.lang.String r5 = "last_bundled_day"
            java.lang.String r8 = "last_exempt_from_sampling"
            java.lang.String r9 = "current_session_count"
            java.lang.String[] r1 = new java.lang.String[]{r1, r2, r3, r4, r5, r6, r7, r8, r9}
            java.util.List r1 = java.util.Arrays.asList(r1)
            r0.<init>(r1)
            r1 = 0
            android.database.sqlite.SQLiteDatabase r2 = r28.p()     // Catch: java.lang.Throwable -> L101 android.database.sqlite.SQLiteException -> L103
            r10 = 0
            java.lang.String[] r3 = new java.lang.String[r10]     // Catch: java.lang.Throwable -> L101 android.database.sqlite.SQLiteException -> L103
            java.lang.Object[] r0 = r0.toArray(r3)     // Catch: java.lang.Throwable -> L101 android.database.sqlite.SQLiteException -> L103
            r4 = r0
            java.lang.String[] r4 = (java.lang.String[]) r4     // Catch: java.lang.Throwable -> L101 android.database.sqlite.SQLiteException -> L103
            java.lang.String r5 = "app_id=? and name=?"
            java.lang.String[] r6 = new java.lang.String[]{r30, r31}     // Catch: java.lang.Throwable -> L101 android.database.sqlite.SQLiteException -> L103
            r9 = 0
            r7 = 0
            r8 = 0
            r3 = r29
            android.database.Cursor r2 = r2.query(r3, r4, r5, r6, r7, r8, r9)     // Catch: java.lang.Throwable -> L101 android.database.sqlite.SQLiteException -> L103
            boolean r0 = r2.moveToFirst()     // Catch: java.lang.Throwable -> Lc8 android.database.sqlite.SQLiteException -> Lcb
            if (r0 != 0) goto L53
            r2.close()
            return r1
        L53:
            long r14 = r2.getLong(r10)     // Catch: java.lang.Throwable -> Lc8 android.database.sqlite.SQLiteException -> Lcb
            r0 = 1
            long r16 = r2.getLong(r0)     // Catch: java.lang.Throwable -> Lc8 android.database.sqlite.SQLiteException -> Lcb
            r3 = 2
            long r20 = r2.getLong(r3)     // Catch: java.lang.Throwable -> Lc8 android.database.sqlite.SQLiteException -> Lcb
            r3 = 3
            boolean r4 = r2.isNull(r3)     // Catch: java.lang.Throwable -> Lc8 android.database.sqlite.SQLiteException -> Lcb
            r5 = 0
            if (r4 == 0) goto L6d
            r22 = r5
            goto L73
        L6d:
            long r3 = r2.getLong(r3)     // Catch: java.lang.Throwable -> Lc8 android.database.sqlite.SQLiteException -> Lcb
            r22 = r3
        L73:
            r3 = 4
            boolean r4 = r2.isNull(r3)     // Catch: java.lang.Throwable -> Lc8 android.database.sqlite.SQLiteException -> Lcb
            if (r4 == 0) goto L7d
            r24 = r1
            goto L87
        L7d:
            long r3 = r2.getLong(r3)     // Catch: java.lang.Throwable -> Lc8 android.database.sqlite.SQLiteException -> Lcb
            java.lang.Long r3 = java.lang.Long.valueOf(r3)     // Catch: java.lang.Throwable -> Lc8 android.database.sqlite.SQLiteException -> Lcb
            r24 = r3
        L87:
            r3 = 5
            boolean r4 = r2.isNull(r3)     // Catch: java.lang.Throwable -> Lc8 android.database.sqlite.SQLiteException -> Lcb
            if (r4 == 0) goto L91
            r25 = r1
            goto L9b
        L91:
            long r3 = r2.getLong(r3)     // Catch: java.lang.Throwable -> Lc8 android.database.sqlite.SQLiteException -> Lcb
            java.lang.Long r3 = java.lang.Long.valueOf(r3)     // Catch: java.lang.Throwable -> Lc8 android.database.sqlite.SQLiteException -> Lcb
            r25 = r3
        L9b:
            r3 = 6
            boolean r4 = r2.isNull(r3)     // Catch: java.lang.Throwable -> Lc8 android.database.sqlite.SQLiteException -> Lcb
            if (r4 == 0) goto La5
            r26 = r1
            goto Laf
        La5:
            long r3 = r2.getLong(r3)     // Catch: java.lang.Throwable -> Lc8 android.database.sqlite.SQLiteException -> Lcb
            java.lang.Long r3 = java.lang.Long.valueOf(r3)     // Catch: java.lang.Throwable -> Lc8 android.database.sqlite.SQLiteException -> Lcb
            r26 = r3
        Laf:
            r3 = 7
            boolean r4 = r2.isNull(r3)     // Catch: java.lang.Throwable -> Lc8 android.database.sqlite.SQLiteException -> Lcb
            if (r4 != 0) goto Lcd
            long r3 = r2.getLong(r3)     // Catch: java.lang.Throwable -> Lc8 android.database.sqlite.SQLiteException -> Lcb
            r7 = 1
            int r3 = (r3 > r7 ? 1 : (r3 == r7 ? 0 : -1))
            if (r3 != 0) goto Lc1
            r10 = r0
        Lc1:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r10)     // Catch: java.lang.Throwable -> Lc8 android.database.sqlite.SQLiteException -> Lcb
            r27 = r0
            goto Lcf
        Lc8:
            r0 = move-exception
            r1 = r2
            goto L126
        Lcb:
            r0 = move-exception
            goto L105
        Lcd:
            r27 = r1
        Lcf:
            r0 = 8
            boolean r3 = r2.isNull(r0)     // Catch: java.lang.Throwable -> Lc8 android.database.sqlite.SQLiteException -> Lcb
            if (r3 == 0) goto Lda
        Ld7:
            r18 = r5
            goto Ldf
        Lda:
            long r5 = r2.getLong(r0)     // Catch: java.lang.Throwable -> Lc8 android.database.sqlite.SQLiteException -> Lcb
            goto Ld7
        Ldf:
            Re.C r11 = new Re.C     // Catch: java.lang.Throwable -> Lc8 android.database.sqlite.SQLiteException -> Lcb
            r12 = r30
            r13 = r31
            r11.<init>(r12, r13, r14, r16, r18, r20, r22, r24, r25, r26, r27)     // Catch: java.lang.Throwable -> Lc8 android.database.sqlite.SQLiteException -> Lcb
            boolean r0 = r2.moveToNext()     // Catch: java.lang.Throwable -> Lc8 android.database.sqlite.SQLiteException -> Lcb
            if (r0 == 0) goto Lfd
            Re.m0 r0 = r28.j()     // Catch: java.lang.Throwable -> Lc8 android.database.sqlite.SQLiteException -> Lcb
            Re.o0 r0 = r0.f17991f     // Catch: java.lang.Throwable -> Lc8 android.database.sqlite.SQLiteException -> Lcb
            java.lang.String r3 = "Got multiple records for event aggregates, expected one. appId"
            Re.n0 r4 = Re.C1947m0.m(r30)     // Catch: java.lang.Throwable -> Lc8 android.database.sqlite.SQLiteException -> Lcb
            r0.a(r4, r3)     // Catch: java.lang.Throwable -> Lc8 android.database.sqlite.SQLiteException -> Lcb
        Lfd:
            r2.close()
            return r11
        L101:
            r0 = move-exception
            goto L126
        L103:
            r0 = move-exception
            r2 = r1
        L105:
            Re.m0 r3 = r28.j()     // Catch: java.lang.Throwable -> Lc8
            Re.o0 r3 = r3.f17991f     // Catch: java.lang.Throwable -> Lc8
            java.lang.String r4 = "Error querying events. appId"
            Re.n0 r5 = Re.C1947m0.m(r30)     // Catch: java.lang.Throwable -> Lc8
            r6 = r28
            Re.R0 r6 = r6.f18141a     // Catch: java.lang.Throwable -> Lc8
            Re.f0 r6 = r6.f17603y     // Catch: java.lang.Throwable -> Lc8
            r13 = r31
            java.lang.String r6 = r6.c(r13)     // Catch: java.lang.Throwable -> Lc8
            r3.d(r4, r5, r6, r0)     // Catch: java.lang.Throwable -> Lc8
            if (r2 == 0) goto L125
            r2.close()
        L125:
            return r1
        L126:
            if (r1 == 0) goto L12b
            r1.close()
        L12b:
            throw r0
    }

    public final Re.P h0(java.lang.String r52) {
            r51 = this;
            r1 = r51
            r2 = r52
            Re.c4 r0 = r1.f17645b
            p283ne.C5538m.e(r2)
            r1.g()
            r1.m()
            r3 = 0
            android.database.sqlite.SQLiteDatabase r4 = r1.p()     // Catch: java.lang.Throwable -> L3e2 android.database.sqlite.SQLiteException -> L3e4
            java.lang.String r5 = "apps"
            java.lang.String r6 = "app_instance_id"
            java.lang.String r7 = "gmp_app_id"
            java.lang.String r8 = "resettable_device_id_hash"
            java.lang.String r9 = "last_bundle_index"
            java.lang.String r10 = "last_bundle_start_timestamp"
            java.lang.String r11 = "last_bundle_end_timestamp"
            java.lang.String r12 = "app_version"
            java.lang.String r13 = "app_store"
            java.lang.String r14 = "gmp_version"
            java.lang.String r15 = "dev_cert_hash"
            java.lang.String r16 = "measurement_enabled"
            java.lang.String r17 = "day"
            java.lang.String r18 = "daily_public_events_count"
            java.lang.String r19 = "daily_events_count"
            java.lang.String r20 = "daily_conversions_count"
            java.lang.String r21 = "config_fetched_time"
            java.lang.String r22 = "failed_config_fetch_time"
            java.lang.String r23 = "app_version_int"
            java.lang.String r24 = "firebase_instance_id"
            java.lang.String r25 = "daily_error_events_count"
            java.lang.String r26 = "daily_realtime_events_count"
            java.lang.String r27 = "health_monitor_sample"
            java.lang.String r28 = "android_id"
            java.lang.String r29 = "adid_reporting_enabled"
            java.lang.String r30 = "admob_app_id"
            java.lang.String r31 = "dynamite_version"
            java.lang.String r32 = "safelisted_events"
            java.lang.String r33 = "ga_app_id"
            java.lang.String r34 = "session_stitching_token"
            java.lang.String r35 = "sgtm_upload_enabled"
            java.lang.String r36 = "target_os_version"
            java.lang.String r37 = "session_stitching_token_hash"
            java.lang.String r38 = "ad_services_version"
            java.lang.String r39 = "unmatched_first_open_without_ad_id"
            java.lang.String r40 = "npa_metadata_value"
            java.lang.String r41 = "attribution_eligibility_status"
            java.lang.String r42 = "sgtm_preview_key"
            java.lang.String r43 = "dma_consent_state"
            java.lang.String r44 = "daily_realtime_dcu_count"
            java.lang.String r45 = "bundle_delivery_index"
            java.lang.String r46 = "serialized_npa_metadata"
            java.lang.String r47 = "unmatched_pfo"
            java.lang.String r48 = "unmatched_uwa"
            java.lang.String r49 = "ad_campaign_info"
            java.lang.String r50 = "client_upload_eligibility"
            java.lang.String[] r6 = new java.lang.String[]{r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36, r37, r38, r39, r40, r41, r42, r43, r44, r45, r46, r47, r48, r49, r50}     // Catch: java.lang.Throwable -> L3e2 android.database.sqlite.SQLiteException -> L3e4
            java.lang.String r7 = "app_id=?"
            java.lang.String[] r8 = new java.lang.String[]{r2}     // Catch: java.lang.Throwable -> L3e2 android.database.sqlite.SQLiteException -> L3e4
            r11 = 0
            r9 = 0
            r10 = 0
            android.database.Cursor r4 = r4.query(r5, r6, r7, r8, r9, r10, r11)     // Catch: java.lang.Throwable -> L3e2 android.database.sqlite.SQLiteException -> L3e4
            boolean r5 = r4.moveToFirst()     // Catch: java.lang.Throwable -> La9 android.database.sqlite.SQLiteException -> Lad
            if (r5 != 0) goto L8b
            r4.close()
            return r3
        L8b:
            Re.P r5 = new Re.P     // Catch: java.lang.Throwable -> La9 android.database.sqlite.SQLiteException -> Lad
            Re.R0 r6 = r0.f17778x     // Catch: java.lang.Throwable -> La9 android.database.sqlite.SQLiteException -> Lad
            r5.<init>(r6, r2)     // Catch: java.lang.Throwable -> La9 android.database.sqlite.SQLiteException -> Lad
            Re.R0 r6 = r5.f17527a     // Catch: java.lang.Throwable -> La9 android.database.sqlite.SQLiteException -> Lad
            Re.y1 r7 = r0.M(r2)     // Catch: java.lang.Throwable -> La9 android.database.sqlite.SQLiteException -> Lad
            Re.y1$a r8 = Re.C2007y1.a.zzb     // Catch: java.lang.Throwable -> La9 android.database.sqlite.SQLiteException -> Lad
            boolean r7 = r7.i(r8)     // Catch: java.lang.Throwable -> La9 android.database.sqlite.SQLiteException -> Lad
            r9 = 0
            if (r7 == 0) goto Lb0
            java.lang.String r7 = r4.getString(r9)     // Catch: java.lang.Throwable -> La9 android.database.sqlite.SQLiteException -> Lad
            r5.q(r7)     // Catch: java.lang.Throwable -> La9 android.database.sqlite.SQLiteException -> Lad
            goto Lb0
        La9:
            r0 = move-exception
            r3 = r4
            goto L3fb
        Lad:
            r0 = move-exception
            goto L3e6
        Lb0:
            r7 = 1
            java.lang.String r10 = r4.getString(r7)     // Catch: java.lang.Throwable -> La9 android.database.sqlite.SQLiteException -> Lad
            r5.C(r10)     // Catch: java.lang.Throwable -> La9 android.database.sqlite.SQLiteException -> Lad
            Re.y1 r10 = r0.M(r2)     // Catch: java.lang.Throwable -> La9 android.database.sqlite.SQLiteException -> Lad
            Re.y1$a r11 = Re.C2007y1.a.zza     // Catch: java.lang.Throwable -> La9 android.database.sqlite.SQLiteException -> Lad
            boolean r10 = r10.i(r11)     // Catch: java.lang.Throwable -> La9 android.database.sqlite.SQLiteException -> Lad
            if (r10 == 0) goto Lcc
            r10 = 2
            java.lang.String r10 = r4.getString(r10)     // Catch: java.lang.Throwable -> La9 android.database.sqlite.SQLiteException -> Lad
            r5.G(r10)     // Catch: java.lang.Throwable -> La9 android.database.sqlite.SQLiteException -> Lad
        Lcc:
            r10 = 3
            long r10 = r4.getLong(r10)     // Catch: java.lang.Throwable -> La9 android.database.sqlite.SQLiteException -> Lad
            r5.Q(r10)     // Catch: java.lang.Throwable -> La9 android.database.sqlite.SQLiteException -> Lad
            r10 = 4
            long r10 = r4.getLong(r10)     // Catch: java.lang.Throwable -> La9 android.database.sqlite.SQLiteException -> Lad
            r5.R(r10)     // Catch: java.lang.Throwable -> La9 android.database.sqlite.SQLiteException -> Lad
            r10 = 5
            long r10 = r4.getLong(r10)     // Catch: java.lang.Throwable -> La9 android.database.sqlite.SQLiteException -> Lad
            r5.P(r10)     // Catch: java.lang.Throwable -> La9 android.database.sqlite.SQLiteException -> Lad
            r10 = 6
            java.lang.String r10 = r4.getString(r10)     // Catch: java.lang.Throwable -> La9 android.database.sqlite.SQLiteException -> Lad
            r5.x(r10)     // Catch: java.lang.Throwable -> La9 android.database.sqlite.SQLiteException -> Lad
            r10 = 7
            java.lang.String r10 = r4.getString(r10)     // Catch: java.lang.Throwable -> La9 android.database.sqlite.SQLiteException -> Lad
            r5.u(r10)     // Catch: java.lang.Throwable -> La9 android.database.sqlite.SQLiteException -> Lad
            r10 = 8
            long r10 = r4.getLong(r10)     // Catch: java.lang.Throwable -> La9 android.database.sqlite.SQLiteException -> Lad
            r5.M(r10)     // Catch: java.lang.Throwable -> La9 android.database.sqlite.SQLiteException -> Lad
            r10 = 9
            long r10 = r4.getLong(r10)     // Catch: java.lang.Throwable -> La9 android.database.sqlite.SQLiteException -> Lad
            r5.J(r10)     // Catch: java.lang.Throwable -> La9 android.database.sqlite.SQLiteException -> Lad
            r10 = 10
            boolean r11 = r4.isNull(r10)     // Catch: java.lang.Throwable -> La9 android.database.sqlite.SQLiteException -> Lad
            if (r11 != 0) goto L117
            int r10 = r4.getInt(r10)     // Catch: java.lang.Throwable -> La9 android.database.sqlite.SQLiteException -> Lad
            if (r10 == 0) goto L115
            goto L117
        L115:
            r10 = r9
            goto L118
        L117:
            r10 = r7
        L118:
            r5.r(r10)     // Catch: java.lang.Throwable -> La9 android.database.sqlite.SQLiteException -> Lad
            r10 = 11
            long r10 = r4.getLong(r10)     // Catch: java.lang.Throwable -> La9 android.database.sqlite.SQLiteException -> Lad
            r5.I(r10)     // Catch: java.lang.Throwable -> La9 android.database.sqlite.SQLiteException -> Lad
            r10 = 12
            long r10 = r4.getLong(r10)     // Catch: java.lang.Throwable -> La9 android.database.sqlite.SQLiteException -> Lad
            r5.F(r10)     // Catch: java.lang.Throwable -> La9 android.database.sqlite.SQLiteException -> Lad
            r10 = 13
            long r10 = r4.getLong(r10)     // Catch: java.lang.Throwable -> La9 android.database.sqlite.SQLiteException -> Lad
            r5.D(r10)     // Catch: java.lang.Throwable -> La9 android.database.sqlite.SQLiteException -> Lad
            r10 = 14
            long r10 = r4.getLong(r10)     // Catch: java.lang.Throwable -> La9 android.database.sqlite.SQLiteException -> Lad
            r5.z(r10)     // Catch: java.lang.Throwable -> La9 android.database.sqlite.SQLiteException -> Lad
            r10 = 15
            long r10 = r4.getLong(r10)     // Catch: java.lang.Throwable -> La9 android.database.sqlite.SQLiteException -> Lad
            r5.w(r10)     // Catch: java.lang.Throwable -> La9 android.database.sqlite.SQLiteException -> Lad
            r10 = 16
            long r10 = r4.getLong(r10)     // Catch: java.lang.Throwable -> La9 android.database.sqlite.SQLiteException -> Lad
            r5.L(r10)     // Catch: java.lang.Throwable -> La9 android.database.sqlite.SQLiteException -> Lad
            r10 = 17
            boolean r11 = r4.isNull(r10)     // Catch: java.lang.Throwable -> La9 android.database.sqlite.SQLiteException -> Lad
            if (r11 == 0) goto L15d
            r10 = -2147483648(0xffffffff80000000, double:NaN)
            goto L162
        L15d:
            int r10 = r4.getInt(r10)     // Catch: java.lang.Throwable -> La9 android.database.sqlite.SQLiteException -> Lad
            long r10 = (long) r10     // Catch: java.lang.Throwable -> La9 android.database.sqlite.SQLiteException -> Lad
        L162:
            r5.p(r10)     // Catch: java.lang.Throwable -> La9 android.database.sqlite.SQLiteException -> Lad
            r10 = 18
            java.lang.String r10 = r4.getString(r10)     // Catch: java.lang.Throwable -> La9 android.database.sqlite.SQLiteException -> Lad
            r5.A(r10)     // Catch: java.lang.Throwable -> La9 android.database.sqlite.SQLiteException -> Lad
            r10 = 19
            long r10 = r4.getLong(r10)     // Catch: java.lang.Throwable -> La9 android.database.sqlite.SQLiteException -> Lad
            r5.B(r10)     // Catch: java.lang.Throwable -> La9 android.database.sqlite.SQLiteException -> Lad
            r10 = 20
            long r10 = r4.getLong(r10)     // Catch: java.lang.Throwable -> La9 android.database.sqlite.SQLiteException -> Lad
            r5.H(r10)     // Catch: java.lang.Throwable -> La9 android.database.sqlite.SQLiteException -> Lad
            r10 = 21
            java.lang.String r10 = r4.getString(r10)     // Catch: java.lang.Throwable -> La9 android.database.sqlite.SQLiteException -> Lad
            r5.E(r10)     // Catch: java.lang.Throwable -> La9 android.database.sqlite.SQLiteException -> Lad
            r10 = 23
            boolean r11 = r4.isNull(r10)     // Catch: java.lang.Throwable -> La9 android.database.sqlite.SQLiteException -> Lad
            if (r11 != 0) goto L19a
            int r10 = r4.getInt(r10)     // Catch: java.lang.Throwable -> La9 android.database.sqlite.SQLiteException -> Lad
            if (r10 == 0) goto L198
            goto L19a
        L198:
            r10 = r9
            goto L19b
        L19a:
            r10 = r7
        L19b:
            Re.O0 r11 = r6.f17601k     // Catch: java.lang.Throwable -> La9 android.database.sqlite.SQLiteException -> Lad
            Re.R0.h(r11)     // Catch: java.lang.Throwable -> La9 android.database.sqlite.SQLiteException -> Lad
            r11.g()     // Catch: java.lang.Throwable -> La9 android.database.sqlite.SQLiteException -> Lad
            boolean r11 = r5.f17524R     // Catch: java.lang.Throwable -> La9 android.database.sqlite.SQLiteException -> Lad
            boolean r12 = r5.f17541p     // Catch: java.lang.Throwable -> La9 android.database.sqlite.SQLiteException -> Lad
            if (r12 == r10) goto L1ab
            r12 = r7
            goto L1ac
        L1ab:
            r12 = r9
        L1ac:
            r11 = r11 | r12
            r5.f17524R = r11     // Catch: java.lang.Throwable -> La9 android.database.sqlite.SQLiteException -> Lad
            r5.f17541p = r10     // Catch: java.lang.Throwable -> La9 android.database.sqlite.SQLiteException -> Lad
            r10 = 24
            java.lang.String r10 = r4.getString(r10)     // Catch: java.lang.Throwable -> La9 android.database.sqlite.SQLiteException -> Lad
            r5.b(r10)     // Catch: java.lang.Throwable -> La9 android.database.sqlite.SQLiteException -> Lad
            r10 = 25
            boolean r11 = r4.isNull(r10)     // Catch: java.lang.Throwable -> La9 android.database.sqlite.SQLiteException -> Lad
            if (r11 == 0) goto L1c5
            r10 = 0
            goto L1c9
        L1c5:
            long r10 = r4.getLong(r10)     // Catch: java.lang.Throwable -> La9 android.database.sqlite.SQLiteException -> Lad
        L1c9:
            r5.K(r10)     // Catch: java.lang.Throwable -> La9 android.database.sqlite.SQLiteException -> Lad
            r10 = 26
            boolean r11 = r4.isNull(r10)     // Catch: java.lang.Throwable -> La9 android.database.sqlite.SQLiteException -> Lad
            if (r11 != 0) goto L1e6
            java.lang.String r10 = r4.getString(r10)     // Catch: java.lang.Throwable -> La9 android.database.sqlite.SQLiteException -> Lad
            java.lang.String r11 = ","
            r12 = -1
            java.lang.String[] r10 = r10.split(r11, r12)     // Catch: java.lang.Throwable -> La9 android.database.sqlite.SQLiteException -> Lad
            java.util.List r10 = java.util.Arrays.asList(r10)     // Catch: java.lang.Throwable -> La9 android.database.sqlite.SQLiteException -> Lad
            r5.c(r10)     // Catch: java.lang.Throwable -> La9 android.database.sqlite.SQLiteException -> Lad
        L1e6:
            Re.y1 r0 = r0.M(r2)     // Catch: java.lang.Throwable -> La9 android.database.sqlite.SQLiteException -> Lad
            boolean r0 = r0.i(r8)     // Catch: java.lang.Throwable -> La9 android.database.sqlite.SQLiteException -> Lad
            if (r0 == 0) goto L20c
            r0 = 28
            java.lang.String r0 = r4.getString(r0)     // Catch: java.lang.Throwable -> La9 android.database.sqlite.SQLiteException -> Lad
            Re.O0 r8 = r6.f17601k     // Catch: java.lang.Throwable -> La9 android.database.sqlite.SQLiteException -> Lad
            Re.R0.h(r8)     // Catch: java.lang.Throwable -> La9 android.database.sqlite.SQLiteException -> Lad
            r8.g()     // Catch: java.lang.Throwable -> La9 android.database.sqlite.SQLiteException -> Lad
            boolean r8 = r5.f17524R     // Catch: java.lang.Throwable -> La9 android.database.sqlite.SQLiteException -> Lad
            java.lang.String r10 = r5.f17546u     // Catch: java.lang.Throwable -> La9 android.database.sqlite.SQLiteException -> Lad
            boolean r10 = java.util.Objects.equals(r10, r0)     // Catch: java.lang.Throwable -> La9 android.database.sqlite.SQLiteException -> Lad
            r10 = r10 ^ r7
            r8 = r8 | r10
            r5.f17524R = r8     // Catch: java.lang.Throwable -> La9 android.database.sqlite.SQLiteException -> Lad
            r5.f17546u = r0     // Catch: java.lang.Throwable -> La9 android.database.sqlite.SQLiteException -> Lad
        L20c:
            r0 = 29
            boolean r8 = r4.isNull(r0)     // Catch: java.lang.Throwable -> La9 android.database.sqlite.SQLiteException -> Lad
            if (r8 != 0) goto L21c
            int r0 = r4.getInt(r0)     // Catch: java.lang.Throwable -> La9 android.database.sqlite.SQLiteException -> Lad
            if (r0 == 0) goto L21c
            r0 = r7
            goto L21d
        L21c:
            r0 = r9
        L21d:
            Re.O0 r8 = r6.f17601k     // Catch: java.lang.Throwable -> La9 android.database.sqlite.SQLiteException -> Lad
            Re.R0.h(r8)     // Catch: java.lang.Throwable -> La9 android.database.sqlite.SQLiteException -> Lad
            r8.g()     // Catch: java.lang.Throwable -> La9 android.database.sqlite.SQLiteException -> Lad
            boolean r8 = r5.f17524R     // Catch: java.lang.Throwable -> La9 android.database.sqlite.SQLiteException -> Lad
            boolean r10 = r5.f17547v     // Catch: java.lang.Throwable -> La9 android.database.sqlite.SQLiteException -> Lad
            if (r10 == r0) goto L22d
            r10 = r7
            goto L22e
        L22d:
            r10 = r9
        L22e:
            r8 = r8 | r10
            r5.f17524R = r8     // Catch: java.lang.Throwable -> La9 android.database.sqlite.SQLiteException -> Lad
            r5.f17547v = r0     // Catch: java.lang.Throwable -> La9 android.database.sqlite.SQLiteException -> Lad
            r0 = 39
            long r10 = r4.getLong(r0)     // Catch: java.lang.Throwable -> La9 android.database.sqlite.SQLiteException -> Lad
            r5.O(r10)     // Catch: java.lang.Throwable -> La9 android.database.sqlite.SQLiteException -> Lad
            r0 = 36
            java.lang.String r0 = r4.getString(r0)     // Catch: java.lang.Throwable -> La9 android.database.sqlite.SQLiteException -> Lad
            Re.O0 r8 = r6.f17601k     // Catch: java.lang.Throwable -> La9 android.database.sqlite.SQLiteException -> Lad
            Re.R0.h(r8)     // Catch: java.lang.Throwable -> La9 android.database.sqlite.SQLiteException -> Lad
            r8.g()     // Catch: java.lang.Throwable -> La9 android.database.sqlite.SQLiteException -> Lad
            boolean r8 = r5.f17524R     // Catch: java.lang.Throwable -> La9 android.database.sqlite.SQLiteException -> Lad
            java.lang.String r10 = r5.f17510D     // Catch: java.lang.Throwable -> La9 android.database.sqlite.SQLiteException -> Lad
            if (r10 == r0) goto L252
            r10 = r7
            goto L253
        L252:
            r10 = r9
        L253:
            r8 = r8 | r10
            r5.f17524R = r8     // Catch: java.lang.Throwable -> La9 android.database.sqlite.SQLiteException -> Lad
            r5.f17510D = r0     // Catch: java.lang.Throwable -> La9 android.database.sqlite.SQLiteException -> Lad
            r0 = 30
            long r10 = r4.getLong(r0)     // Catch: java.lang.Throwable -> La9 android.database.sqlite.SQLiteException -> Lad
            r5.T(r10)     // Catch: java.lang.Throwable -> La9 android.database.sqlite.SQLiteException -> Lad
            r0 = 31
            long r10 = r4.getLong(r0)     // Catch: java.lang.Throwable -> La9 android.database.sqlite.SQLiteException -> Lad
            r5.S(r10)     // Catch: java.lang.Throwable -> La9 android.database.sqlite.SQLiteException -> Lad
            com.google.android.gms.internal.measurement.C4697t5.a()     // Catch: java.lang.Throwable -> La9 android.database.sqlite.SQLiteException -> Lad
            Re.R0 r0 = r1.f18141a
            Re.j r8 = r0.f17595g     // Catch: java.lang.Throwable -> La9 android.database.sqlite.SQLiteException -> Lad
            Re.S<java.lang.Boolean> r10 = Re.I.f17337U0     // Catch: java.lang.Throwable -> La9 android.database.sqlite.SQLiteException -> Lad
            boolean r8 = r8.r(r2, r10)     // Catch: java.lang.Throwable -> La9 android.database.sqlite.SQLiteException -> Lad
            if (r8 == 0) goto L29e
            r8 = 32
            int r8 = r4.getInt(r8)     // Catch: java.lang.Throwable -> La9 android.database.sqlite.SQLiteException -> Lad
            Re.O0 r10 = r6.f17601k     // Catch: java.lang.Throwable -> La9 android.database.sqlite.SQLiteException -> Lad
            Re.R0.h(r10)     // Catch: java.lang.Throwable -> La9 android.database.sqlite.SQLiteException -> Lad
            r10.g()     // Catch: java.lang.Throwable -> La9 android.database.sqlite.SQLiteException -> Lad
            boolean r10 = r5.f17524R     // Catch: java.lang.Throwable -> La9 android.database.sqlite.SQLiteException -> Lad
            int r11 = r5.f17549y     // Catch: java.lang.Throwable -> La9 android.database.sqlite.SQLiteException -> Lad
            if (r11 == r8) goto L28f
            r11 = r7
            goto L290
        L28f:
            r11 = r9
        L290:
            r10 = r10 | r11
            r5.f17524R = r10     // Catch: java.lang.Throwable -> La9 android.database.sqlite.SQLiteException -> Lad
            r5.f17549y = r8     // Catch: java.lang.Throwable -> La9 android.database.sqlite.SQLiteException -> Lad
            r8 = 35
            long r10 = r4.getLong(r8)     // Catch: java.lang.Throwable -> La9 android.database.sqlite.SQLiteException -> Lad
            r5.t(r10)     // Catch: java.lang.Throwable -> La9 android.database.sqlite.SQLiteException -> Lad
        L29e:
            r8 = 33
            boolean r10 = r4.isNull(r8)     // Catch: java.lang.Throwable -> La9 android.database.sqlite.SQLiteException -> Lad
            if (r10 != 0) goto L2ae
            int r8 = r4.getInt(r8)     // Catch: java.lang.Throwable -> La9 android.database.sqlite.SQLiteException -> Lad
            if (r8 == 0) goto L2ae
            r8 = r7
            goto L2af
        L2ae:
            r8 = r9
        L2af:
            Re.O0 r10 = r6.f17601k     // Catch: java.lang.Throwable -> La9 android.database.sqlite.SQLiteException -> Lad
            Re.R0.h(r10)     // Catch: java.lang.Throwable -> La9 android.database.sqlite.SQLiteException -> Lad
            r10.g()     // Catch: java.lang.Throwable -> La9 android.database.sqlite.SQLiteException -> Lad
            boolean r10 = r5.f17524R     // Catch: java.lang.Throwable -> La9 android.database.sqlite.SQLiteException -> Lad
            boolean r11 = r5.f17550z     // Catch: java.lang.Throwable -> La9 android.database.sqlite.SQLiteException -> Lad
            if (r11 == r8) goto L2bf
            r11 = r7
            goto L2c0
        L2bf:
            r11 = r9
        L2c0:
            r10 = r10 | r11
            r5.f17524R = r10     // Catch: java.lang.Throwable -> La9 android.database.sqlite.SQLiteException -> Lad
            r5.f17550z = r8     // Catch: java.lang.Throwable -> La9 android.database.sqlite.SQLiteException -> Lad
            r8 = 34
            boolean r10 = r4.isNull(r8)     // Catch: java.lang.Throwable -> La9 android.database.sqlite.SQLiteException -> Lad
            if (r10 == 0) goto L2cf
            r8 = r3
            goto L2dc
        L2cf:
            int r8 = r4.getInt(r8)     // Catch: java.lang.Throwable -> La9 android.database.sqlite.SQLiteException -> Lad
            if (r8 == 0) goto L2d7
            r8 = r7
            goto L2d8
        L2d7:
            r8 = r9
        L2d8:
            java.lang.Boolean r8 = java.lang.Boolean.valueOf(r8)     // Catch: java.lang.Throwable -> La9 android.database.sqlite.SQLiteException -> Lad
        L2dc:
            Re.O0 r10 = r6.f17601k     // Catch: java.lang.Throwable -> La9 android.database.sqlite.SQLiteException -> Lad
            Re.R0.h(r10)     // Catch: java.lang.Throwable -> La9 android.database.sqlite.SQLiteException -> Lad
            r10.g()     // Catch: java.lang.Throwable -> La9 android.database.sqlite.SQLiteException -> Lad
            boolean r10 = r5.f17524R     // Catch: java.lang.Throwable -> La9 android.database.sqlite.SQLiteException -> Lad
            java.lang.Boolean r11 = r5.f17543r     // Catch: java.lang.Throwable -> La9 android.database.sqlite.SQLiteException -> Lad
            boolean r11 = java.util.Objects.equals(r11, r8)     // Catch: java.lang.Throwable -> La9 android.database.sqlite.SQLiteException -> Lad
            r11 = r11 ^ r7
            r10 = r10 | r11
            r5.f17524R = r10     // Catch: java.lang.Throwable -> La9 android.database.sqlite.SQLiteException -> Lad
            r5.f17543r = r8     // Catch: java.lang.Throwable -> La9 android.database.sqlite.SQLiteException -> Lad
            r8 = 37
            int r8 = r4.getInt(r8)     // Catch: java.lang.Throwable -> La9 android.database.sqlite.SQLiteException -> Lad
            r5.v(r8)     // Catch: java.lang.Throwable -> La9 android.database.sqlite.SQLiteException -> Lad
            r8 = 38
            int r8 = r4.getInt(r8)     // Catch: java.lang.Throwable -> La9 android.database.sqlite.SQLiteException -> Lad
            r5.s(r8)     // Catch: java.lang.Throwable -> La9 android.database.sqlite.SQLiteException -> Lad
            r8 = 40
            boolean r10 = r4.isNull(r8)     // Catch: java.lang.Throwable -> La9 android.database.sqlite.SQLiteException -> Lad
            if (r10 == 0) goto L30f
            java.lang.String r8 = ""
            goto L316
        L30f:
            java.lang.String r8 = r4.getString(r8)     // Catch: java.lang.Throwable -> La9 android.database.sqlite.SQLiteException -> Lad
            p283ne.C5538m.h(r8)     // Catch: java.lang.Throwable -> La9 android.database.sqlite.SQLiteException -> Lad
        L316:
            Re.O0 r10 = r6.f17601k     // Catch: java.lang.Throwable -> La9 android.database.sqlite.SQLiteException -> Lad
            Re.R0.h(r10)     // Catch: java.lang.Throwable -> La9 android.database.sqlite.SQLiteException -> Lad
            r10.g()     // Catch: java.lang.Throwable -> La9 android.database.sqlite.SQLiteException -> Lad
            boolean r10 = r5.f17524R     // Catch: java.lang.Throwable -> La9 android.database.sqlite.SQLiteException -> Lad
            java.lang.String r11 = r5.f17514H     // Catch: java.lang.Throwable -> La9 android.database.sqlite.SQLiteException -> Lad
            if (r11 == r8) goto L326
            r11 = r7
            goto L327
        L326:
            r11 = r9
        L327:
            r10 = r10 | r11
            r5.f17524R = r10     // Catch: java.lang.Throwable -> La9 android.database.sqlite.SQLiteException -> Lad
            r5.f17514H = r8     // Catch: java.lang.Throwable -> La9 android.database.sqlite.SQLiteException -> Lad
            r8 = 41
            boolean r10 = r4.isNull(r8)     // Catch: java.lang.Throwable -> La9 android.database.sqlite.SQLiteException -> Lad
            if (r10 != 0) goto L352
            long r10 = r4.getLong(r8)     // Catch: java.lang.Throwable -> La9 android.database.sqlite.SQLiteException -> Lad
            java.lang.Long r8 = java.lang.Long.valueOf(r10)     // Catch: java.lang.Throwable -> La9 android.database.sqlite.SQLiteException -> Lad
            Re.O0 r10 = r6.f17601k     // Catch: java.lang.Throwable -> La9 android.database.sqlite.SQLiteException -> Lad
            Re.R0.h(r10)     // Catch: java.lang.Throwable -> La9 android.database.sqlite.SQLiteException -> Lad
            r10.g()     // Catch: java.lang.Throwable -> La9 android.database.sqlite.SQLiteException -> Lad
            boolean r10 = r5.f17524R     // Catch: java.lang.Throwable -> La9 android.database.sqlite.SQLiteException -> Lad
            java.lang.Long r11 = r5.f17507A     // Catch: java.lang.Throwable -> La9 android.database.sqlite.SQLiteException -> Lad
            boolean r11 = java.util.Objects.equals(r11, r8)     // Catch: java.lang.Throwable -> La9 android.database.sqlite.SQLiteException -> Lad
            r11 = r11 ^ r7
            r10 = r10 | r11
            r5.f17524R = r10     // Catch: java.lang.Throwable -> La9 android.database.sqlite.SQLiteException -> Lad
            r5.f17507A = r8     // Catch: java.lang.Throwable -> La9 android.database.sqlite.SQLiteException -> Lad
        L352:
            r8 = 42
            boolean r10 = r4.isNull(r8)     // Catch: java.lang.Throwable -> La9 android.database.sqlite.SQLiteException -> Lad
            if (r10 != 0) goto L378
            long r10 = r4.getLong(r8)     // Catch: java.lang.Throwable -> La9 android.database.sqlite.SQLiteException -> Lad
            java.lang.Long r8 = java.lang.Long.valueOf(r10)     // Catch: java.lang.Throwable -> La9 android.database.sqlite.SQLiteException -> Lad
            Re.O0 r10 = r6.f17601k     // Catch: java.lang.Throwable -> La9 android.database.sqlite.SQLiteException -> Lad
            Re.R0.h(r10)     // Catch: java.lang.Throwable -> La9 android.database.sqlite.SQLiteException -> Lad
            r10.g()     // Catch: java.lang.Throwable -> La9 android.database.sqlite.SQLiteException -> Lad
            boolean r10 = r5.f17524R     // Catch: java.lang.Throwable -> La9 android.database.sqlite.SQLiteException -> Lad
            java.lang.Long r11 = r5.f17508B     // Catch: java.lang.Throwable -> La9 android.database.sqlite.SQLiteException -> Lad
            boolean r11 = java.util.Objects.equals(r11, r8)     // Catch: java.lang.Throwable -> La9 android.database.sqlite.SQLiteException -> Lad
            r11 = r11 ^ r7
            r10 = r10 | r11
            r5.f17524R = r10     // Catch: java.lang.Throwable -> La9 android.database.sqlite.SQLiteException -> Lad
            r5.f17508B = r8     // Catch: java.lang.Throwable -> La9 android.database.sqlite.SQLiteException -> Lad
        L378:
            r8 = 43
            byte[] r8 = r4.getBlob(r8)     // Catch: java.lang.Throwable -> La9 android.database.sqlite.SQLiteException -> Lad
            Re.O0 r10 = r6.f17601k     // Catch: java.lang.Throwable -> La9 android.database.sqlite.SQLiteException -> Lad
            Re.R0.h(r10)     // Catch: java.lang.Throwable -> La9 android.database.sqlite.SQLiteException -> Lad
            r10.g()     // Catch: java.lang.Throwable -> La9 android.database.sqlite.SQLiteException -> Lad
            boolean r10 = r5.f17524R     // Catch: java.lang.Throwable -> La9 android.database.sqlite.SQLiteException -> Lad
            byte[] r11 = r5.f17515I     // Catch: java.lang.Throwable -> La9 android.database.sqlite.SQLiteException -> Lad
            if (r11 == r8) goto L38e
            r11 = r7
            goto L38f
        L38e:
            r11 = r9
        L38f:
            r10 = r10 | r11
            r5.f17524R = r10     // Catch: java.lang.Throwable -> La9 android.database.sqlite.SQLiteException -> Lad
            r5.f17515I = r8     // Catch: java.lang.Throwable -> La9 android.database.sqlite.SQLiteException -> Lad
            Re.j r0 = r0.f17595g     // Catch: java.lang.Throwable -> La9 android.database.sqlite.SQLiteException -> Lad
            Re.S<java.lang.Boolean> r8 = Re.I.f17325O0     // Catch: java.lang.Throwable -> La9 android.database.sqlite.SQLiteException -> Lad
            boolean r0 = r0.r(r2, r8)     // Catch: java.lang.Throwable -> La9 android.database.sqlite.SQLiteException -> Lad
            if (r0 == 0) goto L3bf
            r0 = 44
            boolean r8 = r4.isNull(r0)     // Catch: java.lang.Throwable -> La9 android.database.sqlite.SQLiteException -> Lad
            if (r8 != 0) goto L3bf
            int r0 = r4.getInt(r0)     // Catch: java.lang.Throwable -> La9 android.database.sqlite.SQLiteException -> Lad
            Re.O0 r8 = r6.f17601k     // Catch: java.lang.Throwable -> La9 android.database.sqlite.SQLiteException -> Lad
            Re.R0.h(r8)     // Catch: java.lang.Throwable -> La9 android.database.sqlite.SQLiteException -> Lad
            r8.g()     // Catch: java.lang.Throwable -> La9 android.database.sqlite.SQLiteException -> Lad
            boolean r8 = r5.f17524R     // Catch: java.lang.Throwable -> La9 android.database.sqlite.SQLiteException -> Lad
            int r10 = r5.f17516J     // Catch: java.lang.Throwable -> La9 android.database.sqlite.SQLiteException -> Lad
            if (r10 == r0) goto L3b9
            goto L3ba
        L3b9:
            r7 = r9
        L3ba:
            r7 = r7 | r8
            r5.f17524R = r7     // Catch: java.lang.Throwable -> La9 android.database.sqlite.SQLiteException -> Lad
            r5.f17516J = r0     // Catch: java.lang.Throwable -> La9 android.database.sqlite.SQLiteException -> Lad
        L3bf:
            Re.O0 r0 = r6.f17601k     // Catch: java.lang.Throwable -> La9 android.database.sqlite.SQLiteException -> Lad
            Re.R0.h(r0)     // Catch: java.lang.Throwable -> La9 android.database.sqlite.SQLiteException -> Lad
            r0.g()     // Catch: java.lang.Throwable -> La9 android.database.sqlite.SQLiteException -> Lad
            r5.f17524R = r9     // Catch: java.lang.Throwable -> La9 android.database.sqlite.SQLiteException -> Lad
            boolean r0 = r4.moveToNext()     // Catch: java.lang.Throwable -> La9 android.database.sqlite.SQLiteException -> Lad
            if (r0 == 0) goto L3de
            Re.m0 r0 = r1.j()     // Catch: java.lang.Throwable -> La9 android.database.sqlite.SQLiteException -> Lad
            Re.o0 r0 = r0.f17991f     // Catch: java.lang.Throwable -> La9 android.database.sqlite.SQLiteException -> Lad
            java.lang.String r6 = "Got multiple records for app, expected one. appId"
            Re.n0 r7 = Re.C1947m0.m(r2)     // Catch: java.lang.Throwable -> La9 android.database.sqlite.SQLiteException -> Lad
            r0.a(r7, r6)     // Catch: java.lang.Throwable -> La9 android.database.sqlite.SQLiteException -> Lad
        L3de:
            r4.close()
            return r5
        L3e2:
            r0 = move-exception
            goto L3fb
        L3e4:
            r0 = move-exception
            r4 = r3
        L3e6:
            Re.m0 r1 = r1.j()     // Catch: java.lang.Throwable -> La9
            Re.o0 r1 = r1.f17991f     // Catch: java.lang.Throwable -> La9
            java.lang.String r5 = "Error querying app. appId"
            Re.n0 r2 = Re.C1947m0.m(r2)     // Catch: java.lang.Throwable -> La9
            r1.c(r5, r2, r0)     // Catch: java.lang.Throwable -> La9
            if (r4 == 0) goto L3fa
            r4.close()
        L3fa:
            return r3
        L3fb:
            if (r3 == 0) goto L400
            r3.close()
        L400:
            throw r0
    }

    public final Re.C1966q i0(java.lang.String r11) {
            r10 = this;
            p283ne.C5538m.e(r11)
            r10.g()
            r10.m()
            r1 = 0
            android.database.sqlite.SQLiteDatabase r2 = r10.p()     // Catch: java.lang.Throwable -> L6b android.database.sqlite.SQLiteException -> L6e
            java.lang.String r3 = "apps"
            java.lang.String r0 = "remote_config"
            java.lang.String r4 = "config_last_modified_time"
            java.lang.String r5 = "e_tag"
            java.lang.String[] r4 = new java.lang.String[]{r0, r4, r5}     // Catch: java.lang.Throwable -> L6b android.database.sqlite.SQLiteException -> L6e
            java.lang.String r5 = "app_id=?"
            java.lang.String[] r6 = new java.lang.String[]{r11}     // Catch: java.lang.Throwable -> L6b android.database.sqlite.SQLiteException -> L6e
            r9 = 0
            r7 = 0
            r8 = 0
            android.database.Cursor r2 = r2.query(r3, r4, r5, r6, r7, r8, r9)     // Catch: java.lang.Throwable -> L6b android.database.sqlite.SQLiteException -> L6e
            boolean r0 = r2.moveToFirst()     // Catch: java.lang.Throwable -> L56 android.database.sqlite.SQLiteException -> L5a
            if (r0 != 0) goto L31
            r2.close()
            return r1
        L31:
            r0 = 0
            byte[] r0 = r2.getBlob(r0)     // Catch: java.lang.Throwable -> L56 android.database.sqlite.SQLiteException -> L5a
            r3 = 1
            java.lang.String r3 = r2.getString(r3)     // Catch: java.lang.Throwable -> L56 android.database.sqlite.SQLiteException -> L5a
            r4 = 2
            java.lang.String r4 = r2.getString(r4)     // Catch: java.lang.Throwable -> L56 android.database.sqlite.SQLiteException -> L5a
            boolean r5 = r2.moveToNext()     // Catch: java.lang.Throwable -> L56 android.database.sqlite.SQLiteException -> L5a
            if (r5 == 0) goto L5c
            Re.m0 r5 = r10.j()     // Catch: java.lang.Throwable -> L56 android.database.sqlite.SQLiteException -> L5a
            Re.o0 r5 = r5.f17991f     // Catch: java.lang.Throwable -> L56 android.database.sqlite.SQLiteException -> L5a
            java.lang.String r6 = "Got multiple records for app config, expected one. appId"
            Re.n0 r7 = Re.C1947m0.m(r11)     // Catch: java.lang.Throwable -> L56 android.database.sqlite.SQLiteException -> L5a
            r5.a(r7, r6)     // Catch: java.lang.Throwable -> L56 android.database.sqlite.SQLiteException -> L5a
            goto L5c
        L56:
            r0 = move-exception
            r10 = r0
            r1 = r2
            goto L85
        L5a:
            r0 = move-exception
            goto L70
        L5c:
            if (r0 != 0) goto L62
            r2.close()
            return r1
        L62:
            Re.q r5 = new Re.q     // Catch: java.lang.Throwable -> L56 android.database.sqlite.SQLiteException -> L5a
            r5.<init>(r0, r3, r4)     // Catch: java.lang.Throwable -> L56 android.database.sqlite.SQLiteException -> L5a
            r2.close()
            return r5
        L6b:
            r0 = move-exception
            r10 = r0
            goto L85
        L6e:
            r0 = move-exception
            r2 = r1
        L70:
            Re.m0 r10 = r10.j()     // Catch: java.lang.Throwable -> L56
            Re.o0 r10 = r10.f17991f     // Catch: java.lang.Throwable -> L56
            java.lang.String r3 = "Error querying remote config. appId"
            Re.n0 r11 = Re.C1947m0.m(r11)     // Catch: java.lang.Throwable -> L56
            r10.c(r3, r11, r0)     // Catch: java.lang.Throwable -> L56
            if (r2 == 0) goto L84
            r2.close()
        L84:
            return r1
        L85:
            if (r1 == 0) goto L8a
            r1.close()
        L8a:
            throw r10
    }

    public final Re.l4 j0(java.lang.String r11, java.lang.String r12) {
            r10 = this;
            p283ne.C5538m.e(r11)
            p283ne.C5538m.e(r12)
            r10.g()
            r10.m()
            r1 = 0
            android.database.sqlite.SQLiteDatabase r2 = r10.p()     // Catch: java.lang.Throwable -> L75 android.database.sqlite.SQLiteException -> L78
            java.lang.String r3 = "user_attributes"
            java.lang.String r0 = "set_timestamp"
            java.lang.String r4 = "value"
            java.lang.String r5 = "origin"
            java.lang.String[] r4 = new java.lang.String[]{r0, r4, r5}     // Catch: java.lang.Throwable -> L75 android.database.sqlite.SQLiteException -> L78
            java.lang.String r5 = "app_id=? and name=?"
            java.lang.String[] r6 = new java.lang.String[]{r11, r12}     // Catch: java.lang.Throwable -> L75 android.database.sqlite.SQLiteException -> L78
            r9 = 0
            r7 = 0
            r8 = 0
            android.database.Cursor r2 = r2.query(r3, r4, r5, r6, r7, r8, r9)     // Catch: java.lang.Throwable -> L75 android.database.sqlite.SQLiteException -> L78
            boolean r0 = r2.moveToFirst()     // Catch: java.lang.Throwable -> L66 android.database.sqlite.SQLiteException -> L71
            if (r0 != 0) goto L34
            r2.close()
            return r1
        L34:
            r0 = 0
            long r7 = r2.getLong(r0)     // Catch: java.lang.Throwable -> L66 android.database.sqlite.SQLiteException -> L71
            r0 = 1
            java.lang.Object r9 = r10.y(r2, r0)     // Catch: java.lang.Throwable -> L66 android.database.sqlite.SQLiteException -> L71
            if (r9 != 0) goto L44
            r2.close()
            return r1
        L44:
            r0 = 2
            java.lang.String r5 = r2.getString(r0)     // Catch: java.lang.Throwable -> L66 android.database.sqlite.SQLiteException -> L71
            Re.l4 r3 = new Re.l4     // Catch: java.lang.Throwable -> L66 android.database.sqlite.SQLiteException -> L71
            r4 = r11
            r6 = r12
            r3.<init>(r4, r5, r6, r7, r9)     // Catch: java.lang.Throwable -> L66 android.database.sqlite.SQLiteException -> L6a
            boolean r11 = r2.moveToNext()     // Catch: java.lang.Throwable -> L66 android.database.sqlite.SQLiteException -> L6a
            if (r11 == 0) goto L6d
            Re.m0 r11 = r10.j()     // Catch: java.lang.Throwable -> L66 android.database.sqlite.SQLiteException -> L6a
            Re.o0 r11 = r11.f17991f     // Catch: java.lang.Throwable -> L66 android.database.sqlite.SQLiteException -> L6a
            java.lang.String r12 = "Got multiple records for user property, expected one. appId"
            Re.n0 r0 = Re.C1947m0.m(r4)     // Catch: java.lang.Throwable -> L66 android.database.sqlite.SQLiteException -> L6a
            r11.a(r0, r12)     // Catch: java.lang.Throwable -> L66 android.database.sqlite.SQLiteException -> L6a
            goto L6d
        L66:
            r0 = move-exception
            r10 = r0
            r1 = r2
            goto L9a
        L6a:
            r0 = move-exception
        L6b:
            r11 = r0
            goto L7d
        L6d:
            r2.close()
            return r3
        L71:
            r0 = move-exception
            r4 = r11
            r6 = r12
            goto L6b
        L75:
            r0 = move-exception
            r10 = r0
            goto L9a
        L78:
            r0 = move-exception
            r4 = r11
            r6 = r12
            r11 = r0
            r2 = r1
        L7d:
            Re.m0 r12 = r10.j()     // Catch: java.lang.Throwable -> L66
            Re.o0 r12 = r12.f17991f     // Catch: java.lang.Throwable -> L66
            java.lang.String r0 = "Error querying user property. appId"
            Re.n0 r3 = Re.C1947m0.m(r4)     // Catch: java.lang.Throwable -> L66
            Re.R0 r10 = r10.f18141a     // Catch: java.lang.Throwable -> L66
            Re.f0 r10 = r10.f17603y     // Catch: java.lang.Throwable -> L66
            java.lang.String r10 = r10.g(r6)     // Catch: java.lang.Throwable -> L66
            r12.d(r0, r3, r10, r11)     // Catch: java.lang.Throwable -> L66
            if (r2 == 0) goto L99
            r2.close()
        L99:
            return r1
        L9a:
            if (r1 == 0) goto L9f
            r1.close()
        L9f:
            throw r10
    }

    public final java.util.Map<java.lang.Integer, java.util.List<com.google.android.gms.internal.measurement.C4624j1>> k0(java.lang.String r12, java.lang.String r13) {
            r11 = this;
            r11.m()
            r11.g()
            p283ne.C5538m.e(r12)
            p283ne.C5538m.e(r13)
            F.a r1 = new F.a
            r1.<init>()
            android.database.sqlite.SQLiteDatabase r2 = r11.p()
            r10 = 0
            java.lang.String r3 = "event_filters"
            java.lang.String r0 = "audience_id"
            java.lang.String r4 = "data"
            java.lang.String[] r4 = new java.lang.String[]{r0, r4}     // Catch: java.lang.Throwable -> L39 android.database.sqlite.SQLiteException -> L3c
            java.lang.String r5 = "app_id=? AND event_name=?"
            java.lang.String[] r6 = new java.lang.String[]{r12, r13}     // Catch: java.lang.Throwable -> L39 android.database.sqlite.SQLiteException -> L3c
            r9 = 0
            r7 = 0
            r8 = 0
            android.database.Cursor r10 = r2.query(r3, r4, r5, r6, r7, r8, r9)     // Catch: java.lang.Throwable -> L39 android.database.sqlite.SQLiteException -> L3c
            boolean r13 = r10.moveToFirst()     // Catch: java.lang.Throwable -> L39 android.database.sqlite.SQLiteException -> L3c
            if (r13 != 0) goto L3f
            java.util.Map r11 = java.util.Collections.EMPTY_MAP     // Catch: java.lang.Throwable -> L39 android.database.sqlite.SQLiteException -> L3c
            r10.close()
            return r11
        L39:
            r0 = move-exception
            r11 = r0
            goto La7
        L3c:
            r0 = move-exception
            r13 = r0
            goto L90
        L3f:
            r13 = 1
            byte[] r13 = r10.getBlob(r13)     // Catch: java.lang.Throwable -> L39 android.database.sqlite.SQLiteException -> L3c
            com.google.android.gms.internal.measurement.j1$a r0 = com.google.android.gms.internal.measurement.C4624j1.y()     // Catch: java.lang.Throwable -> L39 android.database.sqlite.SQLiteException -> L3c java.io.IOException -> L75
            com.google.android.gms.internal.measurement.t3$b r13 = Re.j4.y(r0, r13)     // Catch: java.lang.Throwable -> L39 android.database.sqlite.SQLiteException -> L3c java.io.IOException -> L75
            com.google.android.gms.internal.measurement.j1$a r13 = (com.google.android.gms.internal.measurement.C4624j1.a) r13     // Catch: java.lang.Throwable -> L39 android.database.sqlite.SQLiteException -> L3c java.io.IOException -> L75
            com.google.android.gms.internal.measurement.t3 r13 = r13.i()     // Catch: java.lang.Throwable -> L39 android.database.sqlite.SQLiteException -> L3c java.io.IOException -> L75
            com.google.android.gms.internal.measurement.j1 r13 = (com.google.android.gms.internal.measurement.C4624j1) r13     // Catch: java.lang.Throwable -> L39 android.database.sqlite.SQLiteException -> L3c java.io.IOException -> L75
            r0 = 0
            int r0 = r10.getInt(r0)     // Catch: java.lang.Throwable -> L39 android.database.sqlite.SQLiteException -> L3c
            java.lang.Integer r2 = java.lang.Integer.valueOf(r0)     // Catch: java.lang.Throwable -> L39 android.database.sqlite.SQLiteException -> L3c
            java.lang.Object r2 = r1.get(r2)     // Catch: java.lang.Throwable -> L39 android.database.sqlite.SQLiteException -> L3c
            java.util.List r2 = (java.util.List) r2     // Catch: java.lang.Throwable -> L39 android.database.sqlite.SQLiteException -> L3c
            if (r2 != 0) goto L71
            java.util.ArrayList r2 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L39 android.database.sqlite.SQLiteException -> L3c
            r2.<init>()     // Catch: java.lang.Throwable -> L39 android.database.sqlite.SQLiteException -> L3c
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)     // Catch: java.lang.Throwable -> L39 android.database.sqlite.SQLiteException -> L3c
            r1.put(r0, r2)     // Catch: java.lang.Throwable -> L39 android.database.sqlite.SQLiteException -> L3c
        L71:
            r2.add(r13)     // Catch: java.lang.Throwable -> L39 android.database.sqlite.SQLiteException -> L3c
            goto L86
        L75:
            r0 = move-exception
            r13 = r0
            Re.m0 r0 = r11.j()     // Catch: java.lang.Throwable -> L39 android.database.sqlite.SQLiteException -> L3c
            Re.o0 r0 = r0.f17991f     // Catch: java.lang.Throwable -> L39 android.database.sqlite.SQLiteException -> L3c
            java.lang.String r2 = "Failed to merge filter. appId"
            Re.n0 r3 = Re.C1947m0.m(r12)     // Catch: java.lang.Throwable -> L39 android.database.sqlite.SQLiteException -> L3c
            r0.c(r2, r3, r13)     // Catch: java.lang.Throwable -> L39 android.database.sqlite.SQLiteException -> L3c
        L86:
            boolean r13 = r10.moveToNext()     // Catch: java.lang.Throwable -> L39 android.database.sqlite.SQLiteException -> L3c
            if (r13 != 0) goto L3f
            r10.close()
            return r1
        L90:
            Re.m0 r11 = r11.j()     // Catch: java.lang.Throwable -> L39
            Re.o0 r11 = r11.f17991f     // Catch: java.lang.Throwable -> L39
            java.lang.String r0 = "Database error querying filters. appId"
            Re.n0 r12 = Re.C1947m0.m(r12)     // Catch: java.lang.Throwable -> L39
            r11.c(r0, r12, r13)     // Catch: java.lang.Throwable -> L39
            java.util.Map r11 = java.util.Collections.EMPTY_MAP     // Catch: java.lang.Throwable -> L39
            if (r10 == 0) goto La6
            r10.close()
        La6:
            return r11
        La7:
            if (r10 == 0) goto Lac
            r10.close()
        Lac:
            throw r11
    }

    public final Re.C2007y1 l0(java.lang.String r2) {
            r1 = this;
            p283ne.C5538m.h(r2)
            r1.g()
            r1.m()
            java.lang.String[] r2 = new java.lang.String[]{r2}
            java.lang.String r0 = "select storage_consent_at_bundling from consent_settings where app_id=? limit 1;"
            java.lang.String r1 = r1.z(r0, r2)
            r2 = 100
            Re.y1 r1 = Re.C2007y1.c(r2, r1)
            return r1
    }

    public final java.util.Map<java.lang.Integer, java.util.List<com.google.android.gms.internal.measurement.C4645m1>> m0(java.lang.String r12, java.lang.String r13) {
            r11 = this;
            r11.m()
            r11.g()
            p283ne.C5538m.e(r12)
            p283ne.C5538m.e(r13)
            F.a r1 = new F.a
            r1.<init>()
            android.database.sqlite.SQLiteDatabase r2 = r11.p()
            r10 = 0
            java.lang.String r3 = "property_filters"
            java.lang.String r0 = "audience_id"
            java.lang.String r4 = "data"
            java.lang.String[] r4 = new java.lang.String[]{r0, r4}     // Catch: java.lang.Throwable -> L39 android.database.sqlite.SQLiteException -> L3c
            java.lang.String r5 = "app_id=? AND property_name=?"
            java.lang.String[] r6 = new java.lang.String[]{r12, r13}     // Catch: java.lang.Throwable -> L39 android.database.sqlite.SQLiteException -> L3c
            r9 = 0
            r7 = 0
            r8 = 0
            android.database.Cursor r10 = r2.query(r3, r4, r5, r6, r7, r8, r9)     // Catch: java.lang.Throwable -> L39 android.database.sqlite.SQLiteException -> L3c
            boolean r13 = r10.moveToFirst()     // Catch: java.lang.Throwable -> L39 android.database.sqlite.SQLiteException -> L3c
            if (r13 != 0) goto L3f
            java.util.Map r11 = java.util.Collections.EMPTY_MAP     // Catch: java.lang.Throwable -> L39 android.database.sqlite.SQLiteException -> L3c
            r10.close()
            return r11
        L39:
            r0 = move-exception
            r11 = r0
            goto La7
        L3c:
            r0 = move-exception
            r13 = r0
            goto L90
        L3f:
            r13 = 1
            byte[] r13 = r10.getBlob(r13)     // Catch: java.lang.Throwable -> L39 android.database.sqlite.SQLiteException -> L3c
            com.google.android.gms.internal.measurement.m1$a r0 = com.google.android.gms.internal.measurement.C4645m1.w()     // Catch: java.lang.Throwable -> L39 android.database.sqlite.SQLiteException -> L3c java.io.IOException -> L75
            com.google.android.gms.internal.measurement.t3$b r13 = Re.j4.y(r0, r13)     // Catch: java.lang.Throwable -> L39 android.database.sqlite.SQLiteException -> L3c java.io.IOException -> L75
            com.google.android.gms.internal.measurement.m1$a r13 = (com.google.android.gms.internal.measurement.C4645m1.a) r13     // Catch: java.lang.Throwable -> L39 android.database.sqlite.SQLiteException -> L3c java.io.IOException -> L75
            com.google.android.gms.internal.measurement.t3 r13 = r13.i()     // Catch: java.lang.Throwable -> L39 android.database.sqlite.SQLiteException -> L3c java.io.IOException -> L75
            com.google.android.gms.internal.measurement.m1 r13 = (com.google.android.gms.internal.measurement.C4645m1) r13     // Catch: java.lang.Throwable -> L39 android.database.sqlite.SQLiteException -> L3c java.io.IOException -> L75
            r0 = 0
            int r0 = r10.getInt(r0)     // Catch: java.lang.Throwable -> L39 android.database.sqlite.SQLiteException -> L3c
            java.lang.Integer r2 = java.lang.Integer.valueOf(r0)     // Catch: java.lang.Throwable -> L39 android.database.sqlite.SQLiteException -> L3c
            java.lang.Object r2 = r1.get(r2)     // Catch: java.lang.Throwable -> L39 android.database.sqlite.SQLiteException -> L3c
            java.util.List r2 = (java.util.List) r2     // Catch: java.lang.Throwable -> L39 android.database.sqlite.SQLiteException -> L3c
            if (r2 != 0) goto L71
            java.util.ArrayList r2 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L39 android.database.sqlite.SQLiteException -> L3c
            r2.<init>()     // Catch: java.lang.Throwable -> L39 android.database.sqlite.SQLiteException -> L3c
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)     // Catch: java.lang.Throwable -> L39 android.database.sqlite.SQLiteException -> L3c
            r1.put(r0, r2)     // Catch: java.lang.Throwable -> L39 android.database.sqlite.SQLiteException -> L3c
        L71:
            r2.add(r13)     // Catch: java.lang.Throwable -> L39 android.database.sqlite.SQLiteException -> L3c
            goto L86
        L75:
            r0 = move-exception
            r13 = r0
            Re.m0 r0 = r11.j()     // Catch: java.lang.Throwable -> L39 android.database.sqlite.SQLiteException -> L3c
            Re.o0 r0 = r0.f17991f     // Catch: java.lang.Throwable -> L39 android.database.sqlite.SQLiteException -> L3c
            java.lang.String r2 = "Failed to merge filter"
            Re.n0 r3 = Re.C1947m0.m(r12)     // Catch: java.lang.Throwable -> L39 android.database.sqlite.SQLiteException -> L3c
            r0.c(r2, r3, r13)     // Catch: java.lang.Throwable -> L39 android.database.sqlite.SQLiteException -> L3c
        L86:
            boolean r13 = r10.moveToNext()     // Catch: java.lang.Throwable -> L39 android.database.sqlite.SQLiteException -> L3c
            if (r13 != 0) goto L3f
            r10.close()
            return r1
        L90:
            Re.m0 r11 = r11.j()     // Catch: java.lang.Throwable -> L39
            Re.o0 r11 = r11.f17991f     // Catch: java.lang.Throwable -> L39
            java.lang.String r0 = "Database error querying filters. appId"
            Re.n0 r12 = Re.C1947m0.m(r12)     // Catch: java.lang.Throwable -> L39
            r11.c(r0, r12, r13)     // Catch: java.lang.Throwable -> L39
            java.util.Map r11 = java.util.Collections.EMPTY_MAP     // Catch: java.lang.Throwable -> L39
            if (r10 == 0) goto La6
            r10.close()
        La6:
            return r11
        La7:
            if (r10 == 0) goto Lac
            r10.close()
        Lac:
            throw r11
    }

    public final Re.C2007y1 n0(java.lang.String r4) {
            r3 = this;
            p283ne.C5538m.h(r4)
            r3.g()
            r3.m()
            java.lang.String r0 = "select consent_state, consent_source from consent_settings where app_id=? limit 1;"
            java.lang.String[] r4 = new java.lang.String[]{r4}
            r1 = 0
            android.database.sqlite.SQLiteDatabase r2 = r3.p()     // Catch: java.lang.Throwable -> L44 android.database.sqlite.SQLiteException -> L46
            android.database.Cursor r4 = r2.rawQuery(r0, r4)     // Catch: java.lang.Throwable -> L44 android.database.sqlite.SQLiteException -> L46
            boolean r0 = r4.moveToFirst()     // Catch: java.lang.Throwable -> L2d android.database.sqlite.SQLiteException -> L30
            if (r0 != 0) goto L32
            Re.m0 r0 = r3.j()     // Catch: java.lang.Throwable -> L2d android.database.sqlite.SQLiteException -> L30
            Re.o0 r0 = r0.f17987H     // Catch: java.lang.Throwable -> L2d android.database.sqlite.SQLiteException -> L30
            java.lang.String r2 = "No data found"
            r0.b(r2)     // Catch: java.lang.Throwable -> L2d android.database.sqlite.SQLiteException -> L30
            r4.close()
            goto L58
        L2d:
            r3 = move-exception
            r1 = r4
            goto L5e
        L30:
            r0 = move-exception
            goto L48
        L32:
            r0 = 0
            java.lang.String r0 = r4.getString(r0)     // Catch: java.lang.Throwable -> L2d android.database.sqlite.SQLiteException -> L30
            r2 = 1
            int r2 = r4.getInt(r2)     // Catch: java.lang.Throwable -> L2d android.database.sqlite.SQLiteException -> L30
            Re.y1 r1 = Re.C2007y1.c(r2, r0)     // Catch: java.lang.Throwable -> L2d android.database.sqlite.SQLiteException -> L30
            r4.close()
            goto L58
        L44:
            r3 = move-exception
            goto L5e
        L46:
            r0 = move-exception
            r4 = r1
        L48:
            Re.m0 r3 = r3.j()     // Catch: java.lang.Throwable -> L2d
            Re.o0 r3 = r3.f17991f     // Catch: java.lang.Throwable -> L2d
            java.lang.String r2 = "Error querying database."
            r3.a(r0, r2)     // Catch: java.lang.Throwable -> L2d
            if (r4 == 0) goto L58
            r4.close()
        L58:
            if (r1 != 0) goto L5d
            Re.y1 r3 = Re.C2007y1.f18228c
            return r3
        L5d:
            return r1
        L5e:
            if (r1 == 0) goto L63
            r1.close()
        L63:
            throw r3
    }

    @Override // Re.Y3
    public final boolean o() {
            r0 = this;
            r0 = 0
            return r0
    }

    public final void o0(java.lang.String r5, java.lang.String r6) {
            r4 = this;
            p283ne.C5538m.e(r5)
            p283ne.C5538m.e(r6)
            r4.g()
            r4.m()
            android.database.sqlite.SQLiteDatabase r0 = r4.p()     // Catch: android.database.sqlite.SQLiteException -> L1c
            java.lang.String r1 = "user_attributes"
            java.lang.String r2 = "app_id=? and name=?"
            java.lang.String[] r3 = new java.lang.String[]{r5, r6}     // Catch: android.database.sqlite.SQLiteException -> L1c
            r0.delete(r1, r2, r3)     // Catch: android.database.sqlite.SQLiteException -> L1c
            return
        L1c:
            r0 = move-exception
            Re.m0 r1 = r4.j()
            Re.n0 r5 = Re.C1947m0.m(r5)
            Re.R0 r4 = r4.f18141a
            Re.f0 r4 = r4.f17603y
            java.lang.String r4 = r4.g(r6)
            Re.o0 r6 = r1.f17991f
            java.lang.String r1 = "Error deleting user property. appId"
            r6.d(r1, r5, r4, r0)
            return
    }

    public final android.database.sqlite.SQLiteDatabase p() {
            r2 = this;
            r2.g()
            Re.u r0 = r2.f18027d     // Catch: android.database.sqlite.SQLiteException -> La
            android.database.sqlite.SQLiteDatabase r2 = r0.getWritableDatabase()     // Catch: android.database.sqlite.SQLiteException -> La
            return r2
        La:
            r0 = move-exception
            Re.m0 r2 = r2.j()
            java.lang.String r1 = "Error opening database"
            Re.o0 r2 = r2.f17994j
            r2.a(r0, r1)
            throw r0
    }

    public final Re.h4 p0(java.lang.String r26) {
            r25 = this;
            r1 = r25
            r2 = r26
            p283ne.C5538m.e(r2)
            r1.g()
            r1.m()
            Re.R0 r0 = r1.f18141a
            Re.j r3 = r0.f17595g
            Re.S<java.lang.Boolean> r4 = Re.I.f17319L0
            r14 = 0
            boolean r3 = r3.r(r14, r4)
            if (r3 != 0) goto L1c
            goto Ldb
        L1c:
            Re.S<java.lang.Boolean> r3 = Re.I.f17325O0
            Re.j r0 = r0.f17595g
            boolean r0 = r0.r(r14, r3)
            r3 = 0
            if (r0 == 0) goto L45
            Re.B2 r0 = Re.B2.zzb
            Re.B2[] r0 = new Re.B2[]{r0}
            Re.U3 r0 = Re.U3.a0(r0)
            r4 = 1
            java.util.List r0 = r1.A(r2, r0, r4)
            boolean r1 = r0.isEmpty()
            if (r1 == 0) goto L3e
            goto Ldb
        L3e:
            java.lang.Object r0 = r0.get(r3)
            Re.h4 r0 = (Re.h4) r0
            return r0
        L45:
            android.database.sqlite.SQLiteDatabase r4 = r1.p()     // Catch: java.lang.Throwable -> Lc7 android.database.sqlite.SQLiteException -> Lc9
            java.lang.String r5 = "upload_queue"
            java.lang.String r15 = "rowId"
            java.lang.String r16 = "app_id"
            java.lang.String r17 = "measurement_batch"
            java.lang.String r18 = "upload_uri"
            java.lang.String r19 = "upload_headers"
            java.lang.String r20 = "upload_type"
            java.lang.String r21 = "retry_count"
            java.lang.String r22 = "creation_timestamp"
            java.lang.String r23 = "associated_row_id"
            java.lang.String r24 = "last_upload_timestamp"
            java.lang.String[] r6 = new java.lang.String[]{r15, r16, r17, r18, r19, r20, r21, r22, r23, r24}     // Catch: java.lang.Throwable -> Lc7 android.database.sqlite.SQLiteException -> Lc9
            java.lang.String r0 = r1.V()     // Catch: java.lang.Throwable -> Lc7 android.database.sqlite.SQLiteException -> Lc9
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Lc7 android.database.sqlite.SQLiteException -> Lc9
            java.lang.String r8 = "app_id=? AND NOT "
            r7.<init>(r8)     // Catch: java.lang.Throwable -> Lc7 android.database.sqlite.SQLiteException -> Lc9
            r7.append(r0)     // Catch: java.lang.Throwable -> Lc7 android.database.sqlite.SQLiteException -> Lc9
            java.lang.String r7 = r7.toString()     // Catch: java.lang.Throwable -> Lc7 android.database.sqlite.SQLiteException -> Lc9
            java.lang.String[] r8 = new java.lang.String[]{r2}     // Catch: java.lang.Throwable -> Lc7 android.database.sqlite.SQLiteException -> Lc9
            java.lang.String r11 = "creation_timestamp ASC"
            java.lang.String r12 = "1"
            r9 = 0
            r10 = 0
            android.database.Cursor r15 = r4.query(r5, r6, r7, r8, r9, r10, r11, r12)     // Catch: java.lang.Throwable -> Lc7 android.database.sqlite.SQLiteException -> Lc9
            boolean r0 = r15.moveToFirst()     // Catch: java.lang.Throwable -> Lc2 android.database.sqlite.SQLiteException -> Lc5
            if (r0 != 0) goto L8d
            r15.close()
            return r14
        L8d:
            long r3 = r15.getLong(r3)     // Catch: java.lang.Throwable -> Lc2 android.database.sqlite.SQLiteException -> Lc5
            r0 = 2
            byte[] r5 = r15.getBlob(r0)     // Catch: java.lang.Throwable -> Lc2 android.database.sqlite.SQLiteException -> Lc5
            r0 = 3
            java.lang.String r6 = r15.getString(r0)     // Catch: java.lang.Throwable -> Lc2 android.database.sqlite.SQLiteException -> Lc5
            r0 = 4
            java.lang.String r7 = r15.getString(r0)     // Catch: java.lang.Throwable -> Lc2 android.database.sqlite.SQLiteException -> Lc5
            r0 = 5
            int r8 = r15.getInt(r0)     // Catch: java.lang.Throwable -> Lc2 android.database.sqlite.SQLiteException -> Lc5
            r0 = 6
            int r9 = r15.getInt(r0)     // Catch: java.lang.Throwable -> Lc2 android.database.sqlite.SQLiteException -> Lc5
            r0 = 7
            r15.getLong(r0)     // Catch: java.lang.Throwable -> Lc2 android.database.sqlite.SQLiteException -> Lc5
            r0 = 8
            long r10 = r15.getLong(r0)     // Catch: java.lang.Throwable -> Lc2 android.database.sqlite.SQLiteException -> Lc5
            r0 = 9
            long r12 = r15.getLong(r0)     // Catch: java.lang.Throwable -> Lc2 android.database.sqlite.SQLiteException -> Lc5
            Re.h4 r0 = r1.x(r2, r3, r5, r6, r7, r8, r9, r10, r12)     // Catch: java.lang.Throwable -> Lc2 android.database.sqlite.SQLiteException -> Lc5
            r15.close()
            return r0
        Lc2:
            r0 = move-exception
            r14 = r15
            goto Ldc
        Lc5:
            r0 = move-exception
            goto Lcb
        Lc7:
            r0 = move-exception
            goto Ldc
        Lc9:
            r0 = move-exception
            r15 = r14
        Lcb:
            Re.m0 r1 = r25.j()     // Catch: java.lang.Throwable -> Lc2
            Re.o0 r1 = r1.f17991f     // Catch: java.lang.Throwable -> Lc2
            java.lang.String r3 = "Error to querying MeasurementBatch from upload_queue. appId"
            r1.c(r3, r2, r0)     // Catch: java.lang.Throwable -> Lc2
            if (r15 == 0) goto Ldb
            r15.close()
        Ldb:
            return r14
        Ldc:
            if (r14 == 0) goto Le1
            r14.close()
        Le1:
            throw r0
    }

    public final java.lang.String q() {
            r4 = this;
            android.database.sqlite.SQLiteDatabase r0 = r4.p()
            r1 = 0
            java.lang.String r2 = "select app_id from queue order by has_realtime desc, rowid asc limit 1;"
            android.database.Cursor r0 = r0.rawQuery(r2, r1)     // Catch: java.lang.Throwable -> L23 android.database.sqlite.SQLiteException -> L25
            boolean r2 = r0.moveToFirst()     // Catch: java.lang.Throwable -> L1a android.database.sqlite.SQLiteException -> L1d
            if (r2 == 0) goto L1f
            r2 = 0
            java.lang.String r4 = r0.getString(r2)     // Catch: java.lang.Throwable -> L1a android.database.sqlite.SQLiteException -> L1d
            r0.close()
            return r4
        L1a:
            r4 = move-exception
            r1 = r0
            goto L38
        L1d:
            r2 = move-exception
            goto L27
        L1f:
            r0.close()
            return r1
        L23:
            r4 = move-exception
            goto L38
        L25:
            r2 = move-exception
            r0 = r1
        L27:
            Re.m0 r4 = r4.j()     // Catch: java.lang.Throwable -> L1a
            Re.o0 r4 = r4.f17991f     // Catch: java.lang.Throwable -> L1a
            java.lang.String r3 = "Database error getting next bundle app id"
            r4.a(r2, r3)     // Catch: java.lang.Throwable -> L1a
            if (r0 == 0) goto L37
            r0.close()
        L37:
            return r1
        L38:
            if (r1 == 0) goto L3d
            r1.close()
        L3d:
            throw r4
    }

    public final boolean q0(java.lang.String r3, java.lang.String r4) {
            r2 = this;
            java.lang.String r0 = "select count(1) from raw_events where app_id = ? and name = ?"
            java.lang.String[] r3 = new java.lang.String[]{r3, r4}
            long r2 = r2.X(r0, r3)
            r0 = 0
            int r2 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r2 <= 0) goto L12
            r2 = 1
            return r2
        L12:
            r2 = 0
            return r2
    }

    public final long r(long r3, java.lang.String r5, java.lang.String[] r6) {
            r2 = this;
            android.database.sqlite.SQLiteDatabase r0 = r2.p()
            r1 = 0
            android.database.Cursor r1 = r0.rawQuery(r5, r6)     // Catch: java.lang.Throwable -> L18 android.database.sqlite.SQLiteException -> L1a
            boolean r6 = r1.moveToFirst()     // Catch: java.lang.Throwable -> L18 android.database.sqlite.SQLiteException -> L1a
            if (r6 == 0) goto L1c
            r3 = 0
            long r2 = r1.getLong(r3)     // Catch: java.lang.Throwable -> L18 android.database.sqlite.SQLiteException -> L1a
            r1.close()
            return r2
        L18:
            r2 = move-exception
            goto L2c
        L1a:
            r3 = move-exception
            goto L20
        L1c:
            r1.close()
            return r3
        L20:
            Re.m0 r2 = r2.j()     // Catch: java.lang.Throwable -> L18
            Re.o0 r2 = r2.f17991f     // Catch: java.lang.Throwable -> L18
            java.lang.String r4 = "Database error"
            r2.c(r4, r5, r3)     // Catch: java.lang.Throwable -> L18
            throw r3     // Catch: java.lang.Throwable -> L18
        L2c:
            if (r1 == 0) goto L31
            r1.close()
        L31:
            throw r2
    }

    public final void r0(java.lang.String r4, java.lang.String r5) {
            r3 = this;
            p283ne.C5538m.e(r5)
            r3.g()
            r3.m()
            android.database.sqlite.SQLiteDatabase r0 = r3.p()     // Catch: android.database.sqlite.SQLiteException -> L17
            java.lang.String r1 = "app_id=?"
            java.lang.String[] r2 = new java.lang.String[]{r5}     // Catch: android.database.sqlite.SQLiteException -> L17
            r0.delete(r4, r1, r2)     // Catch: android.database.sqlite.SQLiteException -> L17
            return
        L17:
            r4 = move-exception
            Re.m0 r3 = r3.j()
            Re.n0 r5 = Re.C1947m0.m(r5)
            Re.o0 r3 = r3.f17991f
            java.lang.String r0 = "Error deleting snapshot. appId"
            r3.c(r0, r5, r4)
            return
    }

    public final long s(com.google.android.gms.internal.measurement.O1 r8) throws java.io.IOException {
            r7 = this;
            r7.g()
            r7.m()
            java.lang.String r0 = r8.J()
            p283ne.C5538m.e(r0)
            byte[] r0 = r8.j()
            Re.j4 r1 = r7.h()
            long r1 = r1.q(r0)
            android.content.ContentValues r3 = new android.content.ContentValues
            r3.<init>()
            java.lang.String r4 = "app_id"
            java.lang.String r5 = r8.J()
            r3.put(r4, r5)
            java.lang.Long r4 = java.lang.Long.valueOf(r1)
            java.lang.String r5 = "metadata_fingerprint"
            r3.put(r5, r4)
            java.lang.String r4 = "metadata"
            r3.put(r4, r0)
            android.database.sqlite.SQLiteDatabase r0 = r7.p()     // Catch: android.database.sqlite.SQLiteException -> L41
            java.lang.String r4 = "raw_events_metadata"
            r5 = 0
            r6 = 4
            r0.insertWithOnConflict(r4, r5, r3, r6)     // Catch: android.database.sqlite.SQLiteException -> L41
            return r1
        L41:
            r0 = move-exception
            Re.m0 r7 = r7.j()
            java.lang.String r8 = r8.J()
            Re.n0 r8 = Re.C1947m0.m(r8)
            Re.o0 r7 = r7.f17991f
            java.lang.String r1 = "Error storing raw event metadata. appId"
            r7.c(r1, r8, r0)
            throw r0
    }

    public final java.util.List<Re.l4> s0(java.lang.String r12) {
            r11 = this;
            p283ne.C5538m.e(r12)
            r11.g()
            r11.m()
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1 = 0
            android.database.sqlite.SQLiteDatabase r2 = r11.p()     // Catch: java.lang.Throwable -> L4b android.database.sqlite.SQLiteException -> L4e
            java.lang.String r3 = "user_attributes"
            java.lang.String r4 = "name"
            java.lang.String r5 = "origin"
            java.lang.String r6 = "set_timestamp"
            java.lang.String r7 = "value"
            java.lang.String[] r4 = new java.lang.String[]{r4, r5, r6, r7}     // Catch: java.lang.Throwable -> L4b android.database.sqlite.SQLiteException -> L4e
            java.lang.String r5 = "app_id=?"
            java.lang.String[] r6 = new java.lang.String[]{r12}     // Catch: java.lang.Throwable -> L4b android.database.sqlite.SQLiteException -> L4e
            java.lang.String r9 = "rowid"
            java.lang.String r10 = "1000"
            r7 = 0
            r8 = 0
            android.database.Cursor r1 = r2.query(r3, r4, r5, r6, r7, r8, r9, r10)     // Catch: java.lang.Throwable -> L4b android.database.sqlite.SQLiteException -> L4e
            boolean r2 = r1.moveToFirst()     // Catch: java.lang.Throwable -> L4b android.database.sqlite.SQLiteException -> L4e
            if (r2 != 0) goto L3b
            r1.close()
            return r0
        L3b:
            r2 = 0
            java.lang.String r6 = r1.getString(r2)     // Catch: java.lang.Throwable -> L4b android.database.sqlite.SQLiteException -> L4e
            r2 = 1
            java.lang.String r2 = r1.getString(r2)     // Catch: java.lang.Throwable -> L4b android.database.sqlite.SQLiteException -> L4e
            if (r2 != 0) goto L49
            java.lang.String r2 = ""
        L49:
            r5 = r2
            goto L51
        L4b:
            r0 = move-exception
            r11 = r0
            goto L9b
        L4e:
            r0 = move-exception
            r4 = r12
            goto L84
        L51:
            r2 = 2
            long r7 = r1.getLong(r2)     // Catch: java.lang.Throwable -> L4b android.database.sqlite.SQLiteException -> L4e
            r2 = 3
            java.lang.Object r9 = r11.y(r1, r2)     // Catch: java.lang.Throwable -> L4b android.database.sqlite.SQLiteException -> L4e
            if (r9 != 0) goto L6e
            Re.m0 r2 = r11.j()     // Catch: java.lang.Throwable -> L4b android.database.sqlite.SQLiteException -> L4e
            Re.o0 r2 = r2.f17991f     // Catch: java.lang.Throwable -> L4b android.database.sqlite.SQLiteException -> L4e
            java.lang.String r3 = "Read invalid user property value, ignoring it. appId"
            Re.n0 r4 = Re.C1947m0.m(r12)     // Catch: java.lang.Throwable -> L4b android.database.sqlite.SQLiteException -> L4e
            r2.a(r4, r3)     // Catch: java.lang.Throwable -> L4b android.database.sqlite.SQLiteException -> L4e
            r4 = r12
            goto L77
        L6e:
            Re.l4 r3 = new Re.l4     // Catch: java.lang.Throwable -> L4b android.database.sqlite.SQLiteException -> L4e
            r4 = r12
            r3.<init>(r4, r5, r6, r7, r9)     // Catch: java.lang.Throwable -> L4b android.database.sqlite.SQLiteException -> L83
            r0.add(r3)     // Catch: java.lang.Throwable -> L4b android.database.sqlite.SQLiteException -> L83
        L77:
            boolean r12 = r1.moveToNext()     // Catch: java.lang.Throwable -> L4b android.database.sqlite.SQLiteException -> L83
            if (r12 != 0) goto L81
            r1.close()
            return r0
        L81:
            r12 = r4
            goto L3b
        L83:
            r0 = move-exception
        L84:
            Re.m0 r11 = r11.j()     // Catch: java.lang.Throwable -> L4b
            Re.o0 r11 = r11.f17991f     // Catch: java.lang.Throwable -> L4b
            java.lang.String r12 = "Error querying user properties. appId"
            Re.n0 r2 = Re.C1947m0.m(r4)     // Catch: java.lang.Throwable -> L4b
            r11.c(r12, r2, r0)     // Catch: java.lang.Throwable -> L4b
            java.util.List r11 = java.util.Collections.EMPTY_LIST     // Catch: java.lang.Throwable -> L4b
            if (r1 == 0) goto L9a
            r1.close()
        L9a:
            return r11
        L9b:
            if (r1 == 0) goto La0
            r1.close()
        La0:
            throw r11
    }

    public final long t(java.lang.String r5) {
            r4 = this;
            p283ne.C5538m.e(r5)
            r4.g()
            r4.m()
            android.database.sqlite.SQLiteDatabase r0 = r4.p()     // Catch: android.database.sqlite.SQLiteException -> L35
            Re.R0 r1 = r4.f18141a     // Catch: android.database.sqlite.SQLiteException -> L35
            Re.j r1 = r1.f17595g     // Catch: android.database.sqlite.SQLiteException -> L35
            Re.S<java.lang.Integer> r2 = Re.I.f17394q     // Catch: android.database.sqlite.SQLiteException -> L35
            int r1 = r1.m(r5, r2)     // Catch: android.database.sqlite.SQLiteException -> L35
            r2 = 1000000(0xf4240, float:1.401298E-39)
            int r1 = java.lang.Math.min(r2, r1)     // Catch: android.database.sqlite.SQLiteException -> L35
            r2 = 0
            int r1 = java.lang.Math.max(r2, r1)     // Catch: android.database.sqlite.SQLiteException -> L35
            java.lang.String r1 = java.lang.String.valueOf(r1)     // Catch: android.database.sqlite.SQLiteException -> L35
            java.lang.String r2 = "raw_events"
            java.lang.String r3 = "rowid in (select rowid from raw_events where app_id=? order by rowid desc limit -1 offset ?)"
            java.lang.String[] r1 = new java.lang.String[]{r5, r1}     // Catch: android.database.sqlite.SQLiteException -> L35
            int r4 = r0.delete(r2, r3, r1)     // Catch: android.database.sqlite.SQLiteException -> L35
            long r4 = (long) r4
            return r4
        L35:
            r0 = move-exception
            Re.m0 r4 = r4.j()
            Re.n0 r5 = Re.C1947m0.m(r5)
            Re.o0 r4 = r4.f17991f
            java.lang.String r1 = "Error deleting over the limit events. appId"
            r4.c(r1, r5, r0)
            r4 = 0
            return r4
    }

    public final void t0(java.lang.String r13) {
            r12 = this;
            java.lang.String r0 = "events_snapshot"
            r12.r0(r0, r13)
            java.lang.String r1 = "name"
            java.util.List r1 = java.util.Collections.singletonList(r1)
            r2 = 0
            android.database.sqlite.SQLiteDatabase r3 = r12.p()     // Catch: java.lang.Throwable -> L45 android.database.sqlite.SQLiteException -> L48
            java.lang.String r4 = "events"
            r11 = 0
            java.lang.String[] r5 = new java.lang.String[r11]     // Catch: java.lang.Throwable -> L45 android.database.sqlite.SQLiteException -> L48
            java.lang.Object[] r1 = r1.toArray(r5)     // Catch: java.lang.Throwable -> L45 android.database.sqlite.SQLiteException -> L48
            r5 = r1
            java.lang.String[] r5 = (java.lang.String[]) r5     // Catch: java.lang.Throwable -> L45 android.database.sqlite.SQLiteException -> L48
            java.lang.String r6 = "app_id=?"
            java.lang.String[] r7 = new java.lang.String[]{r13}     // Catch: java.lang.Throwable -> L45 android.database.sqlite.SQLiteException -> L48
            r10 = 0
            r8 = 0
            r9 = 0
            android.database.Cursor r2 = r3.query(r4, r5, r6, r7, r8, r9, r10)     // Catch: java.lang.Throwable -> L45 android.database.sqlite.SQLiteException -> L48
            boolean r1 = r2.moveToFirst()     // Catch: java.lang.Throwable -> L45 android.database.sqlite.SQLiteException -> L48
            if (r1 != 0) goto L33
            r2.close()
            return
        L33:
            java.lang.String r1 = r2.getString(r11)     // Catch: java.lang.Throwable -> L45 android.database.sqlite.SQLiteException -> L48
            if (r1 == 0) goto L4a
            java.lang.String r3 = "events"
            Re.C r1 = r12.g0(r3, r13, r1)     // Catch: java.lang.Throwable -> L45 android.database.sqlite.SQLiteException -> L48
            if (r1 == 0) goto L4a
            r12.I(r0, r1)     // Catch: java.lang.Throwable -> L45 android.database.sqlite.SQLiteException -> L48
            goto L4a
        L45:
            r0 = move-exception
            r12 = r0
            goto L69
        L48:
            r0 = move-exception
            goto L54
        L4a:
            boolean r1 = r2.moveToNext()     // Catch: java.lang.Throwable -> L45 android.database.sqlite.SQLiteException -> L48
            if (r1 != 0) goto L33
            r2.close()
            return
        L54:
            Re.m0 r12 = r12.j()     // Catch: java.lang.Throwable -> L45
            Re.o0 r12 = r12.f17991f     // Catch: java.lang.Throwable -> L45
            java.lang.String r1 = "Error creating snapshot. appId"
            Re.n0 r13 = Re.C1947m0.m(r13)     // Catch: java.lang.Throwable -> L45
            r12.c(r1, r13, r0)     // Catch: java.lang.Throwable -> L45
            if (r2 == 0) goto L68
            r2.close()
        L68:
            return
        L69:
            if (r2 == 0) goto L6e
            r2.close()
        L6e:
            throw r12
    }

    public final long u(java.lang.String r18, com.google.android.gms.internal.measurement.N1 r19, java.lang.String r20, java.util.Map<java.lang.String, java.lang.String> r21, Re.B2 r22, java.lang.Long r23) {
            r17 = this;
            r1 = r17
            r2 = r18
            r3 = r23
            r1.g()
            r1.m()
            p283ne.C5538m.h(r19)
            p283ne.C5538m.e(r2)
            Re.R0 r0 = r1.f18141a
            Re.j r4 = r0.f17595g
            Re.S<java.lang.Boolean> r5 = Re.I.f17319L0
            r6 = 0
            boolean r4 = r4.r(r6, r5)
            r7 = -1
            if (r4 != 0) goto L22
            return r7
        L22:
            r1.g()
            r1.m()
            boolean r4 = r1.U()
            se.a r5 = r0.f17572H
            r9 = 0
            java.lang.String r10 = "upload_queue"
            if (r4 == 0) goto Lca
            Re.c4 r4 = r1.f17645b
            Re.t3 r11 = r4.f17773j
            Re.y0 r11 = r11.f18132f
            long r11 = r11.a()
            r5.getClass()
            long r13 = android.os.SystemClock.elapsedRealtime()
            long r11 = r13 - r11
            long r11 = java.lang.Math.abs(r11)
            Re.S<java.lang.Long> r15 = Re.I.f17318L
            java.lang.Object r15 = r15.a(r6)
            java.lang.Long r15 = (java.lang.Long) r15
            long r15 = r15.longValue()
            int r11 = (r11 > r15 ? 1 : (r11 == r15 ? 0 : -1))
            if (r11 <= 0) goto Lca
            Re.t3 r4 = r4.f17773j
            Re.y0 r4 = r4.f18132f
            r4.b(r13)
            r1.g()
            r1.m()
            boolean r4 = r1.U()
            if (r4 == 0) goto L8c
            android.database.sqlite.SQLiteDatabase r4 = r1.p()
            java.lang.String r11 = r1.V()
            java.lang.String[] r12 = new java.lang.String[r9]
            int r4 = r4.delete(r10, r11, r12)
            if (r4 <= 0) goto L8c
            Re.m0 r11 = r1.j()
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            Re.o0 r11 = r11.f17987H
            java.lang.String r12 = "Deleted stale MeasurementBatch rows from upload_queue. rowsDeleted"
            r11.a(r4, r12)
        L8c:
            Re.S<java.lang.Boolean> r4 = Re.I.f17325O0
            Re.j r0 = r0.f17595g
            boolean r4 = r0.r(r6, r4)
            if (r4 == 0) goto Lca
            p283ne.C5538m.e(r2)
            r1.g()
            r1.m()
            Re.S<java.lang.Integer> r4 = Re.I.f17296A     // Catch: android.database.sqlite.SQLiteException -> Lba
            int r0 = r0.m(r2, r4)     // Catch: android.database.sqlite.SQLiteException -> Lba
            if (r0 > 0) goto La8
            goto Lca
        La8:
            android.database.sqlite.SQLiteDatabase r4 = r1.p()     // Catch: android.database.sqlite.SQLiteException -> Lba
            java.lang.String r11 = "rowid in (SELECT rowid FROM upload_queue WHERE app_id=? ORDER BY rowid DESC LIMIT -1 OFFSET ?)"
            java.lang.String r0 = java.lang.String.valueOf(r0)     // Catch: android.database.sqlite.SQLiteException -> Lba
            java.lang.String[] r0 = new java.lang.String[]{r2, r0}     // Catch: android.database.sqlite.SQLiteException -> Lba
            r4.delete(r10, r11, r0)     // Catch: android.database.sqlite.SQLiteException -> Lba
            goto Lca
        Lba:
            r0 = move-exception
            Re.m0 r4 = r1.j()
            Re.n0 r11 = Re.C1947m0.m(r2)
            Re.o0 r4 = r4.f17991f
            java.lang.String r12 = "Error deleting over the limit queued batches. appId"
            r4.c(r12, r11, r0)
        Lca:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.Set r4 = r21.entrySet()
            java.util.Iterator r4 = r4.iterator()
        Ld7:
            boolean r11 = r4.hasNext()
            if (r11 == 0) goto L107
            java.lang.Object r11 = r4.next()
            java.util.Map$Entry r11 = (java.util.Map.Entry) r11
            java.lang.Object r12 = r11.getKey()
            java.lang.String r12 = (java.lang.String) r12
            java.lang.Object r11 = r11.getValue()
            java.lang.String r11 = (java.lang.String) r11
            java.lang.StringBuilder r13 = new java.lang.StringBuilder
            r13.<init>()
            r13.append(r12)
            java.lang.String r12 = "="
            r13.append(r12)
            r13.append(r11)
            java.lang.String r11 = r13.toString()
            r0.add(r11)
            goto Ld7
        L107:
            byte[] r4 = r19.j()
            android.content.ContentValues r11 = new android.content.ContentValues
            r11.<init>()
            java.lang.String r12 = "app_id"
            r11.put(r12, r2)
            java.lang.String r12 = "measurement_batch"
            r11.put(r12, r4)
            java.lang.String r4 = "upload_uri"
            r12 = r20
            r11.put(r4, r12)
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            int r12 = r0.size()
            if (r12 <= 0) goto L149
            java.lang.Object r13 = r0.get(r9)
            java.lang.CharSequence r13 = (java.lang.CharSequence) r13
            r4.append(r13)
            r13 = 1
        L136:
            if (r13 >= r12) goto L149
            java.lang.String r14 = "\r\n"
            r4.append(r14)
            java.lang.Object r14 = r0.get(r13)
            int r13 = r13 + 1
            java.lang.CharSequence r14 = (java.lang.CharSequence) r14
            r4.append(r14)
            goto L136
        L149:
            java.lang.String r0 = r4.toString()
            java.lang.String r4 = "upload_headers"
            r11.put(r4, r0)
            int r0 = r22.a()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.String r4 = "upload_type"
            r11.put(r4, r0)
            r5.getClass()
            long r4 = java.lang.System.currentTimeMillis()
            java.lang.Long r0 = java.lang.Long.valueOf(r4)
            java.lang.String r4 = "creation_timestamp"
            r11.put(r4, r0)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r9)
            java.lang.String r4 = "retry_count"
            r11.put(r4, r0)
            if (r3 == 0) goto L17f
            java.lang.String r0 = "associated_row_id"
            r11.put(r0, r3)
        L17f:
            android.database.sqlite.SQLiteDatabase r0 = r1.p()     // Catch: android.database.sqlite.SQLiteException -> L197
            long r3 = r0.insert(r10, r6, r11)     // Catch: android.database.sqlite.SQLiteException -> L197
            int r0 = (r3 > r7 ? 1 : (r3 == r7 ? 0 : -1))
            if (r0 != 0) goto L199
            Re.m0 r0 = r1.j()     // Catch: android.database.sqlite.SQLiteException -> L197
            Re.o0 r0 = r0.f17991f     // Catch: android.database.sqlite.SQLiteException -> L197
            java.lang.String r5 = "Failed to insert MeasurementBatch (got -1) to upload_queue. appId"
            r0.a(r2, r5)     // Catch: android.database.sqlite.SQLiteException -> L197
            goto L199
        L197:
            r0 = move-exception
            goto L19a
        L199:
            return r3
        L19a:
            Re.m0 r1 = r1.j()
            java.lang.String r3 = "Error storing MeasurementBatch to upload_queue. appId"
            Re.o0 r1 = r1.f17991f
            r1.c(r3, r2, r0)
            return r7
    }

    public final void u0(java.lang.String r20) {
            r19 = this;
            r1 = r19
            r2 = r20
            java.lang.String r3 = "events_snapshot"
            java.util.ArrayList r0 = new java.util.ArrayList
            java.lang.String r4 = "name"
            java.lang.String r5 = "lifetime_count"
            java.lang.String[] r4 = new java.lang.String[]{r4, r5}
            java.util.List r4 = java.util.Arrays.asList(r4)
            r0.<init>(r4)
            java.lang.String r4 = "events"
            java.lang.String r5 = "_f"
            Re.C r6 = r1.g0(r4, r2, r5)
            java.lang.String r7 = "_v"
            Re.C r8 = r1.g0(r4, r2, r7)
            r1.r0(r4, r2)
            r9 = 0
            r10 = 0
            android.database.sqlite.SQLiteDatabase r11 = r1.p()     // Catch: java.lang.Throwable -> Laf android.database.sqlite.SQLiteException -> Lb2
            java.lang.String r12 = "events_snapshot"
            java.lang.String[] r13 = new java.lang.String[r9]     // Catch: java.lang.Throwable -> Laf android.database.sqlite.SQLiteException -> Lb2
            java.lang.Object[] r0 = r0.toArray(r13)     // Catch: java.lang.Throwable -> Laf android.database.sqlite.SQLiteException -> Lb2
            r13 = r0
            java.lang.String[] r13 = (java.lang.String[]) r13     // Catch: java.lang.Throwable -> Laf android.database.sqlite.SQLiteException -> Lb2
            java.lang.String r14 = "app_id=?"
            java.lang.String[] r15 = new java.lang.String[]{r2}     // Catch: java.lang.Throwable -> Laf android.database.sqlite.SQLiteException -> Lb2
            r18 = 0
            r16 = 0
            r17 = 0
            android.database.Cursor r10 = r11.query(r12, r13, r14, r15, r16, r17, r18)     // Catch: java.lang.Throwable -> Laf android.database.sqlite.SQLiteException -> Lb2
            boolean r0 = r10.moveToFirst()     // Catch: java.lang.Throwable -> Laf android.database.sqlite.SQLiteException -> Lb2
            if (r0 != 0) goto L61
            r10.close()
            if (r6 == 0) goto L58
            r1.I(r4, r6)
            goto L5d
        L58:
            if (r8 == 0) goto L5d
            r1.I(r4, r8)
        L5d:
            r1.r0(r3, r2)
            return
        L61:
            r11 = r9
            r12 = r11
        L63:
            java.lang.String r0 = r10.getString(r9)     // Catch: java.lang.Throwable -> L82 android.database.sqlite.SQLiteException -> L85
            r13 = 1
            long r14 = r10.getLong(r13)     // Catch: java.lang.Throwable -> L82 android.database.sqlite.SQLiteException -> L85
            r16 = 1
            int r14 = (r14 > r16 ? 1 : (r14 == r16 ? 0 : -1))
            if (r14 < 0) goto L88
            boolean r14 = r5.equals(r0)     // Catch: java.lang.Throwable -> L82 android.database.sqlite.SQLiteException -> L85
            if (r14 == 0) goto L7a
            r11 = r13
            goto L88
        L7a:
            boolean r14 = r7.equals(r0)     // Catch: java.lang.Throwable -> L82 android.database.sqlite.SQLiteException -> L85
            if (r14 == 0) goto L88
            r12 = r13
            goto L88
        L82:
            r0 = move-exception
            r9 = r11
            goto Ldc
        L85:
            r0 = move-exception
            r9 = r11
            goto Lb4
        L88:
            if (r0 == 0) goto L93
            Re.C r0 = r1.g0(r3, r2, r0)     // Catch: java.lang.Throwable -> L82 android.database.sqlite.SQLiteException -> L85
            if (r0 == 0) goto L93
            r1.I(r4, r0)     // Catch: java.lang.Throwable -> L82 android.database.sqlite.SQLiteException -> L85
        L93:
            boolean r0 = r10.moveToNext()     // Catch: java.lang.Throwable -> L82 android.database.sqlite.SQLiteException -> L85
            if (r0 != 0) goto L63
            r10.close()
            if (r11 != 0) goto La4
            if (r6 == 0) goto La4
            r1.I(r4, r6)
            goto Lab
        La4:
            if (r12 != 0) goto Lab
            if (r8 == 0) goto Lab
            r1.I(r4, r8)
        Lab:
            r1.r0(r3, r2)
            return
        Laf:
            r0 = move-exception
            r12 = r9
            goto Ldc
        Lb2:
            r0 = move-exception
            r12 = r9
        Lb4:
            Re.m0 r5 = r1.j()     // Catch: java.lang.Throwable -> Ldb
            Re.o0 r5 = r5.f17991f     // Catch: java.lang.Throwable -> Ldb
            java.lang.String r7 = "Error querying snapshot. appId"
            Re.n0 r11 = Re.C1947m0.m(r2)     // Catch: java.lang.Throwable -> Ldb
            r5.c(r7, r11, r0)     // Catch: java.lang.Throwable -> Ldb
            if (r10 == 0) goto Lc8
            r10.close()
        Lc8:
            if (r9 != 0) goto Ld0
            if (r6 == 0) goto Ld0
            r1.I(r4, r6)
            goto Ld7
        Ld0:
            if (r12 != 0) goto Ld7
            if (r8 == 0) goto Ld7
            r1.I(r4, r8)
        Ld7:
            r1.r0(r3, r2)
            return
        Ldb:
            r0 = move-exception
        Ldc:
            if (r10 == 0) goto Le1
            r10.close()
        Le1:
            if (r9 != 0) goto Lea
            if (r6 != 0) goto Le6
            goto Lea
        Le6:
            r1.I(r4, r6)
            goto Lf1
        Lea:
            if (r12 != 0) goto Lf1
            if (r8 == 0) goto Lf1
            r1.I(r4, r8)
        Lf1:
            r1.r0(r3, r2)
            throw r0
    }

    public final Re.C1975s v(long r14, java.lang.String r16, long r17, boolean r19, boolean r20, boolean r21, boolean r22, boolean r23, boolean r24, boolean r25) {
            r13 = this;
            p283ne.C5538m.e(r16)
            r13.g()
            r13.m()
            java.lang.String[] r0 = new java.lang.String[]{r16}
            Re.s r1 = new Re.s
            r1.<init>()
            r2 = 0
            android.database.sqlite.SQLiteDatabase r3 = r13.p()     // Catch: java.lang.Throwable -> L53 android.database.sqlite.SQLiteException -> L57
            java.lang.String r4 = "apps"
            java.lang.String r5 = "day"
            java.lang.String r6 = "daily_events_count"
            java.lang.String r7 = "daily_public_events_count"
            java.lang.String r8 = "daily_conversions_count"
            java.lang.String r9 = "daily_error_events_count"
            java.lang.String r10 = "daily_realtime_events_count"
            java.lang.String r11 = "daily_realtime_dcu_count"
            java.lang.String r12 = "daily_registered_triggers_count"
            java.lang.String[] r5 = new java.lang.String[]{r5, r6, r7, r8, r9, r10, r11, r12}     // Catch: java.lang.Throwable -> L53 android.database.sqlite.SQLiteException -> L57
            java.lang.String r6 = "app_id=?"
            java.lang.String[] r7 = new java.lang.String[]{r16}     // Catch: java.lang.Throwable -> L53 android.database.sqlite.SQLiteException -> L57
            r10 = 0
            r8 = 0
            r9 = 0
            android.database.Cursor r2 = r3.query(r4, r5, r6, r7, r8, r9, r10)     // Catch: java.lang.Throwable -> L53 android.database.sqlite.SQLiteException -> L57
            boolean r4 = r2.moveToFirst()     // Catch: java.lang.Throwable -> L53 android.database.sqlite.SQLiteException -> L57
            if (r4 != 0) goto L5b
            Re.m0 r14 = r13.j()     // Catch: java.lang.Throwable -> L53 android.database.sqlite.SQLiteException -> L57
            Re.o0 r14 = r14.f17994j     // Catch: java.lang.Throwable -> L53 android.database.sqlite.SQLiteException -> L57
            java.lang.String r15 = "Not updating daily counts, app is not known. appId"
            Re.n0 r0 = Re.C1947m0.m(r16)     // Catch: java.lang.Throwable -> L53 android.database.sqlite.SQLiteException -> L57
            r14.a(r0, r15)     // Catch: java.lang.Throwable -> L53 android.database.sqlite.SQLiteException -> L57
            r2.close()
            return r1
        L53:
            r0 = move-exception
            r13 = r0
            goto L148
        L57:
            r0 = move-exception
            r14 = r0
            goto L133
        L5b:
            r4 = 0
            long r4 = r2.getLong(r4)     // Catch: java.lang.Throwable -> L53 android.database.sqlite.SQLiteException -> L57
            int r4 = (r4 > r14 ? 1 : (r4 == r14 ? 0 : -1))
            if (r4 != 0) goto L95
            r4 = 1
            long r4 = r2.getLong(r4)     // Catch: java.lang.Throwable -> L53 android.database.sqlite.SQLiteException -> L57
            r1.f18095b = r4     // Catch: java.lang.Throwable -> L53 android.database.sqlite.SQLiteException -> L57
            r4 = 2
            long r4 = r2.getLong(r4)     // Catch: java.lang.Throwable -> L53 android.database.sqlite.SQLiteException -> L57
            r1.f18094a = r4     // Catch: java.lang.Throwable -> L53 android.database.sqlite.SQLiteException -> L57
            r4 = 3
            long r4 = r2.getLong(r4)     // Catch: java.lang.Throwable -> L53 android.database.sqlite.SQLiteException -> L57
            r1.f18096c = r4     // Catch: java.lang.Throwable -> L53 android.database.sqlite.SQLiteException -> L57
            r4 = 4
            long r4 = r2.getLong(r4)     // Catch: java.lang.Throwable -> L53 android.database.sqlite.SQLiteException -> L57
            r1.f18097d = r4     // Catch: java.lang.Throwable -> L53 android.database.sqlite.SQLiteException -> L57
            r4 = 5
            long r4 = r2.getLong(r4)     // Catch: java.lang.Throwable -> L53 android.database.sqlite.SQLiteException -> L57
            r1.f18098e = r4     // Catch: java.lang.Throwable -> L53 android.database.sqlite.SQLiteException -> L57
            r4 = 6
            long r4 = r2.getLong(r4)     // Catch: java.lang.Throwable -> L53 android.database.sqlite.SQLiteException -> L57
            r1.f18099f = r4     // Catch: java.lang.Throwable -> L53 android.database.sqlite.SQLiteException -> L57
            r4 = 7
            long r4 = r2.getLong(r4)     // Catch: java.lang.Throwable -> L53 android.database.sqlite.SQLiteException -> L57
            r1.f18100g = r4     // Catch: java.lang.Throwable -> L53 android.database.sqlite.SQLiteException -> L57
        L95:
            if (r19 == 0) goto L9d
            long r4 = r1.f18095b     // Catch: java.lang.Throwable -> L53 android.database.sqlite.SQLiteException -> L57
            long r4 = r4 + r17
            r1.f18095b = r4     // Catch: java.lang.Throwable -> L53 android.database.sqlite.SQLiteException -> L57
        L9d:
            if (r20 == 0) goto La5
            long r4 = r1.f18094a     // Catch: java.lang.Throwable -> L53 android.database.sqlite.SQLiteException -> L57
            long r4 = r4 + r17
            r1.f18094a = r4     // Catch: java.lang.Throwable -> L53 android.database.sqlite.SQLiteException -> L57
        La5:
            if (r21 == 0) goto Lad
            long r4 = r1.f18096c     // Catch: java.lang.Throwable -> L53 android.database.sqlite.SQLiteException -> L57
            long r4 = r4 + r17
            r1.f18096c = r4     // Catch: java.lang.Throwable -> L53 android.database.sqlite.SQLiteException -> L57
        Lad:
            if (r22 == 0) goto Lb5
            long r4 = r1.f18097d     // Catch: java.lang.Throwable -> L53 android.database.sqlite.SQLiteException -> L57
            long r4 = r4 + r17
            r1.f18097d = r4     // Catch: java.lang.Throwable -> L53 android.database.sqlite.SQLiteException -> L57
        Lb5:
            if (r23 == 0) goto Lbd
            long r4 = r1.f18098e     // Catch: java.lang.Throwable -> L53 android.database.sqlite.SQLiteException -> L57
            long r4 = r4 + r17
            r1.f18098e = r4     // Catch: java.lang.Throwable -> L53 android.database.sqlite.SQLiteException -> L57
        Lbd:
            if (r24 == 0) goto Lc5
            long r4 = r1.f18099f     // Catch: java.lang.Throwable -> L53 android.database.sqlite.SQLiteException -> L57
            long r4 = r4 + r17
            r1.f18099f = r4     // Catch: java.lang.Throwable -> L53 android.database.sqlite.SQLiteException -> L57
        Lc5:
            if (r25 == 0) goto Lcd
            long r4 = r1.f18100g     // Catch: java.lang.Throwable -> L53 android.database.sqlite.SQLiteException -> L57
            long r4 = r4 + r17
            r1.f18100g = r4     // Catch: java.lang.Throwable -> L53 android.database.sqlite.SQLiteException -> L57
        Lcd:
            android.content.ContentValues r4 = new android.content.ContentValues     // Catch: java.lang.Throwable -> L53 android.database.sqlite.SQLiteException -> L57
            r4.<init>()     // Catch: java.lang.Throwable -> L53 android.database.sqlite.SQLiteException -> L57
            java.lang.String r5 = "day"
            java.lang.Long r14 = java.lang.Long.valueOf(r14)     // Catch: java.lang.Throwable -> L53 android.database.sqlite.SQLiteException -> L57
            r4.put(r5, r14)     // Catch: java.lang.Throwable -> L53 android.database.sqlite.SQLiteException -> L57
            java.lang.String r14 = "daily_public_events_count"
            long r5 = r1.f18094a     // Catch: java.lang.Throwable -> L53 android.database.sqlite.SQLiteException -> L57
            java.lang.Long r15 = java.lang.Long.valueOf(r5)     // Catch: java.lang.Throwable -> L53 android.database.sqlite.SQLiteException -> L57
            r4.put(r14, r15)     // Catch: java.lang.Throwable -> L53 android.database.sqlite.SQLiteException -> L57
            java.lang.String r14 = "daily_events_count"
            long r5 = r1.f18095b     // Catch: java.lang.Throwable -> L53 android.database.sqlite.SQLiteException -> L57
            java.lang.Long r15 = java.lang.Long.valueOf(r5)     // Catch: java.lang.Throwable -> L53 android.database.sqlite.SQLiteException -> L57
            r4.put(r14, r15)     // Catch: java.lang.Throwable -> L53 android.database.sqlite.SQLiteException -> L57
            java.lang.String r14 = "daily_conversions_count"
            long r5 = r1.f18096c     // Catch: java.lang.Throwable -> L53 android.database.sqlite.SQLiteException -> L57
            java.lang.Long r15 = java.lang.Long.valueOf(r5)     // Catch: java.lang.Throwable -> L53 android.database.sqlite.SQLiteException -> L57
            r4.put(r14, r15)     // Catch: java.lang.Throwable -> L53 android.database.sqlite.SQLiteException -> L57
            java.lang.String r14 = "daily_error_events_count"
            long r5 = r1.f18097d     // Catch: java.lang.Throwable -> L53 android.database.sqlite.SQLiteException -> L57
            java.lang.Long r15 = java.lang.Long.valueOf(r5)     // Catch: java.lang.Throwable -> L53 android.database.sqlite.SQLiteException -> L57
            r4.put(r14, r15)     // Catch: java.lang.Throwable -> L53 android.database.sqlite.SQLiteException -> L57
            java.lang.String r14 = "daily_realtime_events_count"
            long r5 = r1.f18098e     // Catch: java.lang.Throwable -> L53 android.database.sqlite.SQLiteException -> L57
            java.lang.Long r15 = java.lang.Long.valueOf(r5)     // Catch: java.lang.Throwable -> L53 android.database.sqlite.SQLiteException -> L57
            r4.put(r14, r15)     // Catch: java.lang.Throwable -> L53 android.database.sqlite.SQLiteException -> L57
            java.lang.String r14 = "daily_realtime_dcu_count"
            long r5 = r1.f18099f     // Catch: java.lang.Throwable -> L53 android.database.sqlite.SQLiteException -> L57
            java.lang.Long r15 = java.lang.Long.valueOf(r5)     // Catch: java.lang.Throwable -> L53 android.database.sqlite.SQLiteException -> L57
            r4.put(r14, r15)     // Catch: java.lang.Throwable -> L53 android.database.sqlite.SQLiteException -> L57
            java.lang.String r14 = "daily_registered_triggers_count"
            long r5 = r1.f18100g     // Catch: java.lang.Throwable -> L53 android.database.sqlite.SQLiteException -> L57
            java.lang.Long r15 = java.lang.Long.valueOf(r5)     // Catch: java.lang.Throwable -> L53 android.database.sqlite.SQLiteException -> L57
            r4.put(r14, r15)     // Catch: java.lang.Throwable -> L53 android.database.sqlite.SQLiteException -> L57
            java.lang.String r14 = "apps"
            java.lang.String r15 = "app_id=?"
            r3.update(r14, r4, r15, r0)     // Catch: java.lang.Throwable -> L53 android.database.sqlite.SQLiteException -> L57
            r2.close()
            return r1
        L133:
            Re.m0 r13 = r13.j()     // Catch: java.lang.Throwable -> L53
            Re.o0 r13 = r13.f17991f     // Catch: java.lang.Throwable -> L53
            java.lang.String r15 = "Error updating daily counts. appId"
            Re.n0 r0 = Re.C1947m0.m(r16)     // Catch: java.lang.Throwable -> L53
            r13.c(r15, r0, r14)     // Catch: java.lang.Throwable -> L53
            if (r2 == 0) goto L147
            r2.close()
        L147:
            return r1
        L148:
            if (r2 == 0) goto L14d
            r2.close()
        L14d:
            throw r13
    }

    public final void v0() {
            r0 = this;
            r0.m()
            android.database.sqlite.SQLiteDatabase r0 = r0.p()
            r0.beginTransaction()
            return
    }

    public final Re.C1975s w(long r14, java.lang.String r16, boolean r17, boolean r18, boolean r19, boolean r20) {
            r13 = this;
            r4 = 1
            r6 = 0
            r7 = 0
            r9 = 0
            r0 = r13
            r1 = r14
            r3 = r16
            r8 = r17
            r10 = r18
            r11 = r19
            r12 = r20
            Re.s r13 = r0.v(r1, r3, r4, r6, r7, r8, r9, r10, r11, r12)
            return r13
    }

    public final boolean w0(java.lang.String r9) {
            r8 = this;
            Re.R0 r0 = r8.f18141a
            Re.j r1 = r0.f17595g
            Re.S<java.lang.Boolean> r2 = Re.I.f17319L0
            r3 = 0
            boolean r1 = r1.r(r3, r2)
            r2 = 0
            if (r1 != 0) goto Lf
            goto L6e
        Lf:
            Re.S<java.lang.Boolean> r1 = Re.I.f17325O0
            Re.j r0 = r0.f17595g
            boolean r0 = r0.r(r3, r1)
            r1 = 1
            r3 = 0
            if (r0 == 0) goto L57
            Re.B2 r0 = Re.B2.zzb
            Re.B2[] r0 = new Re.B2[]{r0}
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>(r1)
            r6 = r2
        L28:
            if (r6 > 0) goto L3a
            r7 = r0[r2]
            int r7 = r7.a()
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            r5.add(r7)
            int r6 = r6 + 1
            goto L28
        L3a:
            java.lang.String r0 = Z(r5)
            java.lang.String r5 = r8.V()
            java.lang.String r6 = "SELECT COUNT(1) > 0 FROM upload_queue WHERE app_id=?"
            java.lang.String r7 = " AND NOT "
            java.lang.String r0 = J4.C1480w1.d(r6, r0, r7, r5)
            java.lang.String[] r9 = new java.lang.String[]{r9}
            long r8 = r8.X(r0, r9)
            int r8 = (r8 > r3 ? 1 : (r8 == r3 ? 0 : -1))
            if (r8 == 0) goto L6e
            goto L6d
        L57:
            java.lang.String r0 = r8.V()
            java.lang.String r5 = "SELECT COUNT(1) > 0 FROM upload_queue WHERE app_id=? AND NOT "
            java.lang.String r0 = A.b.e(r5, r0)
            java.lang.String[] r9 = new java.lang.String[]{r9}
            long r8 = r8.X(r0, r9)
            int r8 = (r8 > r3 ? 1 : (r8 == r3 ? 0 : -1))
            if (r8 == 0) goto L6e
        L6d:
            return r1
        L6e:
            return r2
    }

    public final Re.h4 x(java.lang.String r14, long r15, byte[] r17, java.lang.String r18, java.lang.String r19, int r20, int r21, long r22, long r24) {
            r13 = this;
            r0 = r19
            r1 = r21
            boolean r2 = android.text.TextUtils.isEmpty(r18)
            r3 = 0
            if (r2 == 0) goto L17
            Re.m0 r13 = r13.j()
            java.lang.String r14 = "Upload uri is null or empty. Destination is unknown. Dropping batch. "
            Re.o0 r13 = r13.f17997y
            r13.b(r14)
            return r3
        L17:
            com.google.android.gms.internal.measurement.N1$a r2 = com.google.android.gms.internal.measurement.N1.C()     // Catch: java.io.IOException -> L3a
            r4 = r17
            com.google.android.gms.internal.measurement.t3$b r2 = Re.j4.y(r2, r4)     // Catch: java.io.IOException -> L3a
            com.google.android.gms.internal.measurement.N1$a r2 = (com.google.android.gms.internal.measurement.N1.a) r2     // Catch: java.io.IOException -> L3a
            Re.B2[] r4 = Re.B2.values()     // Catch: java.io.IOException -> L3a
            int r5 = r4.length     // Catch: java.io.IOException -> L3a
            r6 = 0
            r7 = r6
        L2a:
            if (r7 >= r5) goto L3d
            r8 = r4[r7]     // Catch: java.io.IOException -> L3a
            int r9 = r8.a()     // Catch: java.io.IOException -> L3a
            r10 = r20
            if (r9 != r10) goto L37
            goto L3f
        L37:
            int r7 = r7 + 1
            goto L2a
        L3a:
            r0 = move-exception
            goto Lf5
        L3d:
            Re.B2 r8 = Re.B2.zzf     // Catch: java.io.IOException -> L3a
        L3f:
            Re.B2 r4 = Re.B2.zzb     // Catch: java.io.IOException -> L3a
            if (r8 == r4) goto L98
            Re.B2 r4 = Re.B2.zze     // Catch: java.io.IOException -> L3a
            if (r8 == r4) goto L98
            if (r1 <= 0) goto L98
            java.util.ArrayList r4 = new java.util.ArrayList     // Catch: java.io.IOException -> L3a
            r4.<init>()     // Catch: java.io.IOException -> L3a
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r5 = r2.f53885b     // Catch: java.io.IOException -> L3a
            com.google.android.gms.internal.measurement.N1 r5 = (com.google.android.gms.internal.measurement.N1) r5     // Catch: java.io.IOException -> L3a
            java.util.List r5 = r5.G()     // Catch: java.io.IOException -> L3a
            java.util.List r5 = java.util.Collections.unmodifiableList(r5)     // Catch: java.io.IOException -> L3a
            java.util.Iterator r5 = r5.iterator()     // Catch: java.io.IOException -> L3a
        L5e:
            boolean r7 = r5.hasNext()     // Catch: java.io.IOException -> L3a
            if (r7 == 0) goto L84
            java.lang.Object r7 = r5.next()     // Catch: java.io.IOException -> L3a
            com.google.android.gms.internal.measurement.O1 r7 = (com.google.android.gms.internal.measurement.O1) r7     // Catch: java.io.IOException -> L3a
            com.google.android.gms.internal.measurement.t3$b r7 = r7.p()     // Catch: java.io.IOException -> L3a
            com.google.android.gms.internal.measurement.O1$a r7 = (com.google.android.gms.internal.measurement.O1.a) r7     // Catch: java.io.IOException -> L3a
            r7.k()     // Catch: java.io.IOException -> L3a
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r9 = r7.f53885b     // Catch: java.io.IOException -> L3a
            com.google.android.gms.internal.measurement.O1 r9 = (com.google.android.gms.internal.measurement.O1) r9     // Catch: java.io.IOException -> L3a
            com.google.android.gms.internal.measurement.O1.z1(r9, r1)     // Catch: java.io.IOException -> L3a
            com.google.android.gms.internal.measurement.t3 r7 = r7.i()     // Catch: java.io.IOException -> L3a
            com.google.android.gms.internal.measurement.O1 r7 = (com.google.android.gms.internal.measurement.O1) r7     // Catch: java.io.IOException -> L3a
            r4.add(r7)     // Catch: java.io.IOException -> L3a
            goto L5e
        L84:
            r2.k()     // Catch: java.io.IOException -> L3a
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r5 = r2.f53885b     // Catch: java.io.IOException -> L3a
            com.google.android.gms.internal.measurement.N1 r5 = (com.google.android.gms.internal.measurement.N1) r5     // Catch: java.io.IOException -> L3a
            com.google.android.gms.internal.measurement.N1.A(r5)     // Catch: java.io.IOException -> L3a
            r2.k()     // Catch: java.io.IOException -> L3a
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r5 = r2.f53885b     // Catch: java.io.IOException -> L3a
            com.google.android.gms.internal.measurement.N1 r5 = (com.google.android.gms.internal.measurement.N1) r5     // Catch: java.io.IOException -> L3a
            com.google.android.gms.internal.measurement.N1.z(r5, r4)     // Catch: java.io.IOException -> L3a
        L98:
            java.util.HashMap r4 = new java.util.HashMap     // Catch: java.io.IOException -> L3a
            r4.<init>()     // Catch: java.io.IOException -> L3a
            if (r0 == 0) goto Ld2
            java.lang.String r5 = "\r\n"
            java.lang.String[] r0 = r0.split(r5)     // Catch: java.io.IOException -> L3a
            int r5 = r0.length     // Catch: java.io.IOException -> L3a
            r7 = r6
        La7:
            if (r7 >= r5) goto Ld2
            r9 = r0[r7]     // Catch: java.io.IOException -> L3a
            boolean r10 = r9.isEmpty()     // Catch: java.io.IOException -> L3a
            if (r10 != 0) goto Ld2
            java.lang.String r10 = "="
            r11 = 2
            java.lang.String[] r10 = r9.split(r10, r11)     // Catch: java.io.IOException -> L3a
            int r12 = r10.length     // Catch: java.io.IOException -> L3a
            if (r12 == r11) goto Lc7
            Re.m0 r0 = r13.j()     // Catch: java.io.IOException -> L3a
            Re.o0 r0 = r0.f17991f     // Catch: java.io.IOException -> L3a
            java.lang.String r5 = "Invalid upload header: "
            r0.a(r9, r5)     // Catch: java.io.IOException -> L3a
            goto Ld2
        Lc7:
            r9 = r10[r6]     // Catch: java.io.IOException -> L3a
            r11 = 1
            r10 = r10[r11]     // Catch: java.io.IOException -> L3a
            r4.put(r9, r10)     // Catch: java.io.IOException -> L3a
            int r7 = r7 + 1
            goto La7
        Ld2:
            com.google.android.gms.internal.measurement.t3 r0 = r2.i()     // Catch: java.io.IOException -> L3a
            com.google.android.gms.internal.measurement.N1 r0 = (com.google.android.gms.internal.measurement.N1) r0     // Catch: java.io.IOException -> L3a
            Re.h4 r2 = new Re.h4     // Catch: java.io.IOException -> L3a
            r2.<init>()     // Catch: java.io.IOException -> L3a
            r5 = r15
            r2.f17858a = r5     // Catch: java.io.IOException -> L3a
            r2.f17859b = r0     // Catch: java.io.IOException -> L3a
            r0 = r18
            r2.f17860c = r0     // Catch: java.io.IOException -> L3a
            r2.f17861d = r4     // Catch: java.io.IOException -> L3a
            r2.f17862e = r8     // Catch: java.io.IOException -> L3a
            r4 = r22
            r2.f17863f = r4     // Catch: java.io.IOException -> L3a
            r4 = r24
            r2.f17864g = r4     // Catch: java.io.IOException -> L3a
            r2.f17865h = r1     // Catch: java.io.IOException -> L3a
            return r2
        Lf5:
            Re.m0 r13 = r13.j()
            java.lang.String r1 = "Failed to queued MeasurementBatch from upload_queue. appId"
            Re.o0 r13 = r13.f17991f
            r13.c(r1, r14, r0)
            return r3
    }

    public final void x0() {
            r0 = this;
            r0.m()
            android.database.sqlite.SQLiteDatabase r0 = r0.p()
            r0.endTransaction()
            return
    }

    public final java.lang.Object y(android.database.Cursor r4, int r5) {
            r3 = this;
            int r0 = r4.getType(r5)
            r1 = 0
            if (r0 == 0) goto L46
            r2 = 1
            if (r0 == r2) goto L3d
            r2 = 2
            if (r0 == r2) goto L34
            r2 = 3
            if (r0 == r2) goto L2f
            r4 = 4
            if (r0 == r4) goto L23
            Re.m0 r3 = r3.j()
            java.lang.Integer r4 = java.lang.Integer.valueOf(r0)
            Re.o0 r3 = r3.f17991f
            java.lang.String r5 = "Loaded invalid unknown value type, ignoring it"
            r3.a(r4, r5)
            return r1
        L23:
            Re.m0 r3 = r3.j()
            java.lang.String r4 = "Loaded invalid blob type value, ignoring it"
            Re.o0 r3 = r3.f17991f
            r3.b(r4)
            return r1
        L2f:
            java.lang.String r3 = r4.getString(r5)
            return r3
        L34:
            double r3 = r4.getDouble(r5)
            java.lang.Double r3 = java.lang.Double.valueOf(r3)
            return r3
        L3d:
            long r3 = r4.getLong(r5)
            java.lang.Long r3 = java.lang.Long.valueOf(r3)
            return r3
        L46:
            Re.m0 r3 = r3.j()
            java.lang.String r4 = "Loaded invalid null value from database"
            Re.o0 r3 = r3.f17991f
            r3.b(r4)
            return r1
    }

    public final void y0() {
            r10 = this;
            r10.g()
            r10.m()
            boolean r0 = r10.U()
            if (r0 != 0) goto Le
            goto L8b
        Le:
            Re.c4 r0 = r10.f17645b
            Re.t3 r1 = r0.f17773j
            Re.y0 r1 = r1.f18131e
            long r1 = r1.a()
            Re.R0 r3 = r10.f18141a
            se.a r4 = r3.f17572H
            r4.getClass()
            long r4 = android.os.SystemClock.elapsedRealtime()
            long r1 = r4 - r1
            long r1 = java.lang.Math.abs(r1)
            Re.S<java.lang.Long> r6 = Re.I.f17318L
            r7 = 0
            java.lang.Object r6 = r6.a(r7)
            java.lang.Long r6 = (java.lang.Long) r6
            long r8 = r6.longValue()
            int r1 = (r1 > r8 ? 1 : (r1 == r8 ? 0 : -1))
            if (r1 <= 0) goto L8b
            Re.t3 r0 = r0.f17773j
            Re.y0 r0 = r0.f18131e
            r0.b(r4)
            r10.g()
            r10.m()
            boolean r0 = r10.U()
            if (r0 == 0) goto L8b
            android.database.sqlite.SQLiteDatabase r0 = r10.p()
            se.a r1 = r3.f17572H
            r1.getClass()
            long r1 = java.lang.System.currentTimeMillis()
            java.lang.String r1 = java.lang.String.valueOf(r1)
            Re.S<java.lang.Long> r2 = Re.I.f17328Q
            java.lang.Object r2 = r2.a(r7)
            java.lang.Long r2 = (java.lang.Long) r2
            long r2 = r2.longValue()
            java.lang.String r2 = java.lang.String.valueOf(r2)
            java.lang.String[] r1 = new java.lang.String[]{r1, r2}
            java.lang.String r2 = "queue"
            java.lang.String r3 = "abs(bundle_end_timestamp - ?) > cast(? as integer)"
            int r0 = r0.delete(r2, r3, r1)
            if (r0 <= 0) goto L8b
            Re.m0 r10 = r10.j()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            Re.o0 r10 = r10.f17987H
            java.lang.String r1 = "Deleted stale rows. rowsDeleted"
            r10.a(r0, r1)
        L8b:
            return
    }

    public final java.lang.String z(java.lang.String r3, java.lang.String[] r4) {
            r2 = this;
            android.database.sqlite.SQLiteDatabase r0 = r2.p()
            r1 = 0
            android.database.Cursor r1 = r0.rawQuery(r3, r4)     // Catch: java.lang.Throwable -> L18 android.database.sqlite.SQLiteException -> L1a
            boolean r4 = r1.moveToFirst()     // Catch: java.lang.Throwable -> L18 android.database.sqlite.SQLiteException -> L1a
            if (r4 == 0) goto L1c
            r4 = 0
            java.lang.String r2 = r1.getString(r4)     // Catch: java.lang.Throwable -> L18 android.database.sqlite.SQLiteException -> L1a
            r1.close()
            return r2
        L18:
            r2 = move-exception
            goto L2e
        L1a:
            r4 = move-exception
            goto L22
        L1c:
            r1.close()
            java.lang.String r2 = ""
            return r2
        L22:
            Re.m0 r2 = r2.j()     // Catch: java.lang.Throwable -> L18
            Re.o0 r2 = r2.f17991f     // Catch: java.lang.Throwable -> L18
            java.lang.String r0 = "Database error"
            r2.c(r0, r3, r4)     // Catch: java.lang.Throwable -> L18
            throw r4     // Catch: java.lang.Throwable -> L18
        L2e:
            if (r1 == 0) goto L33
            r1.close()
        L33:
            throw r2
    }

    public final void z0() {
            r0 = this;
            r0.m()
            android.database.sqlite.SQLiteDatabase r0 = r0.p()
            r0.setTransactionSuccessful()
            return
    }
}
